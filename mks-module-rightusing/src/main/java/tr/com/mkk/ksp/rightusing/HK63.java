package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.EarlyDivPayment;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;

/**
 * @author fyesiltas
 *
 */
@Component(name = MksComponent.RightUsing)
public class HK63 {
	/**
	 * <b>Servis adi: </b>SERVICE_HK63_IPTAL_GIRIS <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK63_IPTAL_GIRIS)
	public SP process_AddCancelEnter(SP spin) throws KSPException {
		String sender = spin.getAsString("SENDER");
		boolean fromCsv = spin.existsKey("CSV_ROW");
		boolean fromXml = spin.existsKey("FROM_TEST_MESSAGE");

		try {
			Session session = HibernateUtil.getSession();
			String objid = spin.existsKey("LIST_OID") ? spin.getAsString("LIST_OID") : "";
			String mbrId = spin.get("UYE").toString();
			String account = spin.get("HESAP").toString();
			String subAccCode = spin.get("ALT_HESAP").toString();
			String addDef = spin.get("EK_TANIM").toString();
			BigDecimal talepAdedi = spin.get("CANCEL_AMOUNT").toBigDecimal();
			String refNo = spin.get("REF_NO").toString();
			String isinMicOid = spin.get("ISIN_MIC_OID").toString();
			String messageId = spin.getAsString("MESSAGE_ID");
			String msgIdOid = spin.getAsString("MESSAGE_OID");
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String senderMember = spin.getAsString("SENDER_MEMBER");

			String mbrIdOid = null;
			SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String accIdOid = RightUsingUtil.getAccountOid(mbrId, account);
			String subAccIdOId = RightUsingUtil.getSubAccountFromCode(subAccCode);
			String AddDdefCodeOid = RightUsingUtil.getAddDefOid(addDef);
			BigDecimal bakiye;

			if (talepAdedi.compareTo(new BigDecimal(0)) <= 0) {
				throw new KSPException(ErrorConstants.HK107_errorCode, "Talep adedi bilgisi girilmiş olmalı ve sıfırdan büyük olmalıdır.");
			}

			String ruiSql = "select rui.objid from RightUsingInfo as rui where rui.refNo = :refNo ";
			Query ruiQuery = session.createQuery(ruiSql);
			ruiQuery.setParameter("refNo", refNo);
			List result = ruiQuery.list();
			String ruiObjid = result.get(0).toString();
			RightUsingInfo ruiObject = session.get(RightUsingInfo.class, ruiObjid);

			// HK96 Kontrolü. Temettü Erken Tahsil Dönüşüm listesinde aynı
			// bilgilere sahip Giriş durumunda Talep İptal kaydı bulunmamalıdır.
			String sql = "select edp from EarlyDivPayment as edp where edp.ruInfosOid.objid = :ruiObje and edp.opStat = :opStat and edp.opType = :opType  "
					+
					" and edp.mbrIdOid = :mbrIdOid and edp.accIdOid = :accIdOid and edp.subAccIdOid = :subAccIdOId and edp.oldAddDefOid = :oldAddDdef ";
			Query<?> query = session.createQuery(sql);
			query.setParameter("ruiObje", ruiObject.getObjid());
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accIdOid", accIdOid);
			query.setParameter("subAccIdOId", subAccIdOId);
			query.setParameter("oldAddDdef", AddDdefCodeOid);
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			query.setParameter("opType", RightUsingConstants.talep_iptal);

			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.HK96_errorCode,
						"Temettü Erken Tahsil Dönüşüm listesinde aynı bilgilere sahip Giriş durumunda Talep İptal kaydı bulunmamalıdır.");
			}

			// HK101 Kontrolü. İptal adedi bakiyeden büyük olamaz.
			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)) {
				String balSql = "select plb.plBalance from PlList as pll, PlBalance as plb where plb.secAdditionalDefOid =:secAdditionalDefOid and pll.objid = :pllObjid and plb.plOid = pll.objid and plb.isinsMicOid = :isinMicOid ";
				Query que = session.createQuery(balSql);
				que.setParameter("pllObjid", objid);
				que.setParameter("isinMicOid", isinMicOid);
				que.setParameter("secAdditionalDefOid", AddDdefCodeOid);
				List tempList = que.list();
				if (tempList.size() > 0)
					bakiye = (BigDecimal) tempList.get(0);
				else
					throw new KSPException(ErrorConstants.HK102_errorCode,
							"Talep adedi bakiyeden büyük olmamalıdır");

			}
			else if (KSPConstants.HACZ.equals(subAccCode)) {
				String balSql = "select disb.amount from DistressList as disl, DistressBalance as disb where disb.secAddDefOid =:secAdditionalDefOid and disl.objid = :dislObjid and disb.distListOid = disl.objid and disb.isinsMicOid = :isinMicOid ";
				Query que = session.createQuery(balSql);
				que.setParameter("dislObjid", objid);
				que.setParameter("isinMicOid", isinMicOid);
				que.setParameter("secAdditionalDefOid", AddDdefCodeOid);
				List tempList = que.list();
				if (tempList.size() > 0)
					bakiye = (BigDecimal) tempList.get(0);
				else
					throw new KSPException(ErrorConstants.HK102_errorCode,
							"Talep adedi bakiyeden büyük olmamalıdır");
			}
			else {
				String balSql = "select bal.balance from Balance as bal where bal.accountOid=:accountOid and bal.subAccountOid = :subAccountOid " +
						" and bal.addDefCodeOid = :addDefCodeOid and bal.mbrIdOid =:mbrIdOid and bal.isinMicOid = :isinMicOid and bal.isLast='E' ";
				Query que = session.createQuery(balSql);
				que.setParameter("accountOid", accIdOid);
				que.setParameter("subAccountOid", subAccIdOId);
				que.setParameter("addDefCodeOid", AddDdefCodeOid);
				que.setParameter("mbrIdOid", mbrIdOid);
				que.setParameter("isinMicOid", isinMicOid);
				List tempList = que.list();
				if (tempList.size() > 0)
					bakiye = (BigDecimal) tempList.get(0);
				else
					throw new KSPException(ErrorConstants.HK102_errorCode,
							"Talep adedi bakiyeden büyük olmamalıdır");
			}

			if (talepAdedi.compareTo(bakiye) == 1) {
				throw new KSPException(ErrorConstants.HK101_errorCode, "İptal adedi bakiyeden büyük olamaz.");
			}

			// Iptal Giriş Kaydı Eklenir
			EarlyDivPayment edp = new EarlyDivPayment();
			edp.setRuInfosOid(ruiObject);
			edp.setMbrIdOid(mbrIdOid);
			edp.setAccIdOid(accIdOid);
			edp.setSubAccIdOid(subAccIdOId);
			edp.setOldAddDefOid(AddDdefCodeOid);
			edp.setIsinMicOid(isinMicOid);
			edp.setEntMsgIdOid(msgIdOid);
			edp.setOpStat(RightUsingConstants.GIRIS);
			edp.setOpType(RightUsingConstants.talep_iptal);
			edp.setOpDate(new MKKDateTime(true).toDateString());
			edp.setAmount(talepAdedi);

			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)) {
				edp.setPlListOid(objid);
			}
			if (KSPConstants.HACZ.equals(subAccCode)) {
				edp.setDistListOid(objid);
			}
			session.save(edp);
			session.flush();

			spin.put("EDPOBJID", edp.getObjid());

			/** Bildirim yapılır. */
			RightUsingUtil.makeNotification(refNo, RightUsingConstants.PURPOSE_HK63_ADD_CANCEL_ENTER, msgIdOid, Integer.parseInt(orderIndex),
					senderMember, messageId, "", false, "", null);

			if (!fromXml) {
				SP authSp = RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember,
						KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK63_ADD_CANCEL_APPROVE);
				/** Yetkisi varsa servis çağrılır. */
				if (authSp.existsKey("AUTH_ID_OID")) {
					spin.setServiceName(MksServiceEnum.SERVICE_HK63_IPTAL_ONAY);
					spin.put("EDPOBJID", edp.getObjid());
					ServiceExecuter.execute(spin);

					/** Eğer CSV den geliyorsa */
					if (fromCsv) {
						/** csv logu atılır. */
						RightUsingUtil.createCSVLog(spin.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), spin.getAsString("ORDER_INDEX"),
								spin.getAsString("CSV_ROW"), ErrorConstants._0000_errorCode, false);
					}
				}
			}
		}
		catch (Exception e) {
			if (fromCsv) {
				/** Onay servis çağrısında hata alınırsa csv logu atılır. */
				RightUsingUtil.createCSVLog(spin.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), spin.getAsString("ORDER_INDEX"),
						spin.getAsString("CSV_ROW"), new KSPException(e).getCode(), true);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK63_IPTAL_ONAY <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK63_IPTAL_ONAY)
	public SP process_AddCancelApprove(SP spin) throws KSPException {
		Session session = null;

		try {

			session = HibernateUtil.getSession();
			String edpObjid = spin.getAsString("EDPOBJID");
			String mbrId = spin.get("UYE").toString();
			String account = spin.get("HESAP").toString();
			String subAcoount = spin.get("ALT_HESAP").toString();
			String addDef = spin.get("EK_TANIM").toString();
			BigDecimal talepAdedi = spin.get("CANCEL_AMOUNT").toBigDecimal();
			String isinMicOid = spin.get("ISIN_MIC_OID").toString();
			String refNo = spin.get("REF_NO").toString();
			String messageId = spin.getAsString("MESSAGE_ID");
			String msgIdOid = spin.getAsString("MESSAGE_OID");
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String senderMember = spin.getAsString("SENDER_MEMBER");

			String mbrIdOid = null;
			SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String accIdOid = RightUsingUtil.getAccountOid(mbrId, account);
			String subAccIdOId = RightUsingUtil.getSubAccountFromCode(subAcoount);
			String AddDdefCodeOid = RightUsingUtil.getAddDefOid(addDef);
			BigDecimal anlikBakiye = null;
			String allObjid = null;

			EarlyDivPayment edp = session.get(EarlyDivPayment.class, edpObjid);

			// HK97 Temettü Erken Tahsil Dönüşüm listesindeki Talep İptal
			// kaydının durumu GR olmalıdır.
			if (!edp.getOpStat().equals(RightUsingConstants.GIRIS)) {
				throw new KSPException(ErrorConstants.HK97_errorCode,
						"Temettü Erken Tahsil Dönüşüm listesindeki Talep İptal kaydının durumu GR olmalıdır.");
			}

			// B001 Onay işlemi için hesapta iptal adedini karşılayacak kadar
			// bakiye olup olmadığı kontrol edilir.
			// Bakiye yeterli değil ise hata verilir. Bakiye anlık
			// gerçekleştirme için yetersiz, talimat iptal edildi.
			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAcoount) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAcoount)) {
				allObjid = edp.getPlListOid();
				PlList pll = session.get(PlList.class, allObjid);
				String balSql = "select plb.plBalance from PlList as pll, PlBalance as plb where plb.secAdditionalDefOid =:secAdditionalDefOid and pll.objid = :pllObjid and plb.plOid = pll.objid and plb.isinsMicOid = :isinMicOid ";
				Query que = session.createQuery(balSql);
				que.setParameter("pllObjid", pll.getObjid());
				que.setParameter("isinMicOid", isinMicOid);
				que.setParameter("secAdditionalDefOid", AddDdefCodeOid);
				List list = que.list();
				anlikBakiye = (BigDecimal) list.get(0);

			}
			else if (KSPConstants.HACZ.equals(subAcoount)) {
				allObjid = edp.getDistListOid();
				DistressList disl = session.get(DistressList.class, allObjid);
				String balSql = "select disb.amount from DistressList as disl, DistressBalance as disb where disb.secAddDefOid =:secAdditionalDefOid and disl.objid = :dislObjid and disb.distListOid = disl.objid and disb.isinsMicOid = :isinMicOid ";
				Query que = session.createQuery(balSql);
				que.setParameter("dislObjid", disl.getObjid());
				que.setParameter("isinMicOid", isinMicOid);
				que.setParameter("secAdditionalDefOid", AddDdefCodeOid);
				List list = que.list();
				anlikBakiye = (BigDecimal) list.get(0);
			}
			else {
				String balSql = "select bal.balance from Balance as bal where bal.accountOid=:accountOid and bal.subAccountOid = :subAccountOid " +
						" and bal.addDefCodeOid = :addDefCodeOid and bal.mbrIdOid =:mbrIdOid and bal.isinMicOid = :isinMicOid and bal.isLast='E' ";
				Query que = session.createQuery(balSql);
				que.setParameter("accountOid", accIdOid);
				que.setParameter("subAccountOid", subAccIdOId);
				que.setParameter("addDefCodeOid", AddDdefCodeOid);
				que.setParameter("mbrIdOid", mbrIdOid);
				que.setParameter("isinMicOid", isinMicOid);
				List list = que.list();
				anlikBakiye = (BigDecimal) list.get(0);
			}

			if (talepAdedi.compareTo(anlikBakiye) == 1) {
				throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye anlık gerçekleştirme için yetersiz, talimat iptal edildi.");
			}

			String addDefCodewithoutK = "";

			if (addDef.length() == 2) {
				addDefCodewithoutK = addDef.substring(0, 1);
			}
			else {
				addDefCodewithoutK = addDef.substring(0, 1) + "X" + addDef.substring(2);
			}

			String addDefCodewithoutKOid = RightUsingUtil.getAddDefOid(addDefCodewithoutK);

			/** Eğer yeni addefcode tanımlı değeilsde tanımlanır. */
			if (addDefCodewithoutKOid == null) {
				SP newAddDefSp = new SP();
				newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
				newAddDefSp.put("OLD_ADD_DEF_CODE", addDef);
				newAddDefSp.put("NEW_ADD_DEF_CODE", addDefCodewithoutK);
				newAddDefSp = ServiceExecuter.execute(newAddDefSp);
				addDefCodewithoutKOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
			}

			/**
			 * TETIC TEMETTÜ ERKEN TAHSİL EKTANIM DÖNÜŞÜM ÇIKIŞ TALİMATI
			 * oluşturulur.
			 */
			SP instSP = RightUsingUtil.createInstruction(new MKKDateTime(true).toDateString(),
					mbrIdOid, "", accIdOid, "", subAccIdOId,
					subAccIdOId, isinMicOid, AddDdefCodeOid, talepAdedi,
					KSPConstants.TEMETTU_ERKEN_TAHSIL_DONUSUM_IPTAL_CIKIS_TALIMATI, msgIdOid,
					"1", KSPConstants.ANLIK, RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			/**
			 * eğer rehin ise PL ÇIKIŞI YAPILIR
			 */
			if ((KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAcoount) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAcoount))) {
				RightUsingUtil.insertPlExitEntryWithPlOid(edp.getPlListOid(), "", msgIdOid,
						new BigDecimal(0), "", isinMicOid, AddDdefCodeOid, talepAdedi);
			}

			/**
			 * eğer HACZ ise HC ÇIKIŞI YAPILIR
			 */
			if (KSPConstants.HACZ.equals(subAcoount)) {
				RightUsingUtil.exitHcTransaction(edp.getDistListOid(), isinMicOid, AddDdefCodeOid, talepAdedi, "",
						instSP.getAsString("MKK_INST_OID"));
			}

			/**
			 * TETIG TEMETTÜ ERKEN TAHSİL EKTANIM DÖNÜŞÜM GİRİŞ TALİMATI
			 * yaratılır:
			 */
			instSP = RightUsingUtil.createInstruction(new MKKDateTime(true).toDateString(),
					"", mbrIdOid, "", accIdOid, subAccIdOId,
					subAccIdOId, isinMicOid, addDefCodewithoutKOid, talepAdedi,
					KSPConstants.TEMETTU_ERKEN_TAHSIL_DONUSUM_IPTAL_GIRIS_TALIMATI, msgIdOid,
					"1", KSPConstants.ANLIK, RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
			/**
			 * eğer rehin ise PL Girişi YAPILIR
			 */
			if ((KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAcoount) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAcoount))) {
				RightUsingUtil.insertNewPlEntry(edp.getPlListOid(), "", msgIdOid,
						new BigDecimal(0), "", isinMicOid, addDefCodewithoutKOid, talepAdedi);
			}
			/**
			 * eğer HACZ ise HACZ Girişi YAPILIR
			 */
			if (KSPConstants.HACZ.equals(subAcoount)) {
				RightUsingUtil.insertNewHcTransaction(edp.getDistListOid(), isinMicOid, addDefCodewithoutKOid, "", talepAdedi, "",
						instSP.getAsString("MKK_INST_OID"));
			}

			edp.setOpStat(RightUsingConstants.ONAY);
			edp.setNewAddDefOid(addDefCodewithoutKOid);
			edp.setAppMsgIdOid(msgIdOid);
			edp.setOpDate(new MKKDateTime(true).toDateString());
			session.update(edp);
			session.flush();

			/** Bildirim yapılır. */
			RightUsingUtil.makeNotification(refNo, RightUsingConstants.PURPOSE_HK63_ADD_CANCEL_APPROVE, msgIdOid,
					Integer.parseInt(orderIndex), senderMember, messageId, "", false, "", null);

			spin.put("EDPOBJID", edp.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK63_IPTAL_IPTAL <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK63_IPTAL_IPTAL)
	public SP process_AddCancelCancel(SP spin) throws KSPException {
		Session session = null;

		try {

			session = HibernateUtil.getSession();
			String edpObjid = spin.getAsString("EDPOBJID");
			String refNo = spin.get("REF_NO").toString();
			String purpose = spin.get("PURPOSE").toString();
			String messageId = spin.getAsString("MESSAGE_ID");
			String msgIdOid = spin.getAsString("MESSAGE_OID");
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String senderMember = spin.getAsString("SENDER_MEMBER");

			EarlyDivPayment edp = session.get(EarlyDivPayment.class, edpObjid);

			// HK97 Temettü Erken Tahsil Dönüşüm listesindeki Talep İptal
			// kaydının durumu GR olmalıdır.
			if (!edp.getOpStat().equals(RightUsingConstants.GIRIS)) {
				throw new KSPException(ErrorConstants.HK97_errorCode,
						"Temettü Erken Tahsil Dönüşüm listesindeki Talep İptal kaydının durumu GR olmalıdır.");
			}

			edp.setOpStat(RightUsingConstants.IPTAL);
			edp.setOpDate(new MKKDateTime(true).toDateString());
			edp.setAppMsgIdOid(msgIdOid);
			session.update(edp);
			session.flush();

			/** Bildirim yapılır. */
			RightUsingUtil.makeNotification(refNo, purpose, msgIdOid, Integer.parseInt(orderIndex), senderMember, messageId, "", false, "", null);

			spin.put("EDPOBJID", edp.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

}