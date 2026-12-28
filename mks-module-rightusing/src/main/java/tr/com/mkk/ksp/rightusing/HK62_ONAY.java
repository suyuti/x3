package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.EarlyDivPayment;

/**
 * @owner ebitik
 */
@Component(name = MksComponent.RightUsing)
public class HK62_ONAY {
	/**
	 * @throws Exception HK62ONAY_ADD_DIV_PAYMENT Spect:
	 *             http://confluence.mkk.com.tr/pages/viewpage.action?pageId=
	 *             10715217
	 */
	@MksService(serviceName = MksServiceEnum.HK62ONAY_ADD_DIV_PAYMENT)
	public SP approveEarlyDivPayment(SP spin) throws Exception {

		Session session = null;
		/** Servise gelen değerler alınıyor. */
		String mbrId = spin.getAsString("UYE");
		String accCode = spin.getAsString("HESAP");
		String subAccCode = spin.getAsString("ALT_HESAP");
		String isin = spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("EK_TANIM");
		BigDecimal demandAmount = spin.get("TALEP_ADEDI").toBigDecimal();
		String refNo = spin.get("REF_NO").toString();
		String msgIdOid = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String edpObjid = spin.getAsString("EDPOBJID");
		try {
			/** Hibernate session'ı açılır. */
			session = HibernateUtil.getSession();
			/**
			 * servise gelen değerlere ilişkin objid değerleri bulunur.
			 */
			String mbrIdOid = null;
			SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			String accCodeOid = RightUsingUtil.getAccountOid(mbrId, accCode);
			String subAccCodeOid = RightUsingUtil.getSubAccountFromCode(subAccCode);
			String isinMicOid = RightUsingUtil.getIsinMicOid(isin, "XIST");
			String addDefCodeOid = RightUsingUtil.getAddDefOid(addDefCode);

			Member tempMem = session.get(Member.class, mbrIdOid);
			if (tempMem.getMemberClass().getMbrClassCode().equals(RightUsingConstants.IHRACCI))
				throw new KSPException(ErrorConstants.HK127_errorCode, "Üye türü ihraççı olmamalıdır.");

			/** Giriş durumunda kayıt var mı kontrolu yapılıyor */
			EarlyDivPayment edp = session.get(EarlyDivPayment.class, edpObjid);
			if (null == edp || "D".equals(edp.getRecordStatus()) || !"GR".equals(edp.getOpStat())) {
				throw new KSPException(ErrorConstants.HK95_errorCode,
						"Temettü Erken Tahsil Dönüşüm listesinde aynı bilgilere sahip Giriş durumunda Talep Giriş kaydı bulunmalıdır. ");
			}
			/**
			 * Ekrandan alınmayan pllistOid değeri edp den alınıyor.
			 */
			String plListOid = null != edp.getPlListOid() ? edp.getPlListOid() : "";
			BigDecimal bakiye = null;

			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)) {
				// PlList pll = session.get(PlList.class, objid);
				String balSql = "select plb.plBalance from PlList  pll, PlBalance plb where plb.secAdditionalDefOid =:secAdditionalDefOid and pll.objid = :pllObjid and plb.plOid = pll.objid and plb.isinsMicOid = :isinMicOid ";
				Query que = session.createQuery(balSql);
				que.setParameter("pllObjid", plListOid);
				que.setParameter("isinMicOid", isinMicOid);
				que.setParameter("secAdditionalDefOid", addDefCodeOid);
				List tempList = que.list();
				if (tempList.size() > 0)
					bakiye = (BigDecimal) tempList.get(0);
				else
					throw new KSPException(ErrorConstants.HK102_errorCode,
							"Talep adedi bakiyeden büyük olmamalıdır");
			}
			else {
				String balSql = "select bal.balance from Balance  bal where bal.isLast = 'E' and bal.accountOid=:accountOid and bal.subAccountOid = :subAccountOid "
						+
						" and bal.addDefCodeOid = :addDefCodeOid and bal.mbrIdOid =:mbrIdOid and bal.isinMicOid = :isinMicOid ";
				Query que = session.createQuery(balSql);
				que.setParameter("accountOid", accCodeOid);
				que.setParameter("subAccountOid", subAccCodeOid);
				que.setParameter("addDefCodeOid", addDefCodeOid);
				que.setParameter("mbrIdOid", mbrIdOid);
				que.setParameter("isinMicOid", isinMicOid);
				List tempList = que.list();
				if (tempList.size() > 0)
					bakiye = (BigDecimal) tempList.get(0);
				else
					throw new KSPException(ErrorConstants.HK102_errorCode,
							"Talep adedi bakiyeden büyük olmamalıdır");
			}
			if (demandAmount.compareTo(bakiye) == 1) {
				throw new KSPException(ErrorConstants.HK102_errorCode,
						"Talep adedi bakiyeden büyük olmamalıdır");
			}
			/*** talep adedi 0 dan büyük olmalı */
			if (demandAmount.compareTo(new BigDecimal(0)) <= 0) {
				throw new KSPException(ErrorConstants.HK100_errorCode,
						"Talep adedi 0 dan büyük olmalıdır");
			}

			/** Spectte istenilen ölçütlerde Yeni addDef Code oluşturuluyor. */
			String addDefCodewithK = addDefCode.substring(0, 1) + "K" + (addDefCode.length() > 1 ? addDefCode.substring(2) : "");
			/**
			 * Bu addDefCode değerine bağlı SecAdditionalDef tablosundaki objid
			 * değerini alıyoruz.(Bu koda uygun kayıt bulunamazsa yeni bir
			 * addefcode kaydı oluşturulacaktır.)
			 */
			String addDefCodewithKOid = RightUsingUtil.getAddDefOid(addDefCodewithK);
			/** Eğer yeni addefcode tanımlı değilse tanımlanır. */
			if (addDefCodewithKOid == null) {
				SP newAddDefSp = new SP();
				newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
				newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
				newAddDefSp.put("NEW_ADD_DEF_CODE", addDefCodewithK);
				newAddDefSp = ServiceExecuter.execute(newAddDefSp);
				addDefCodewithKOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
			}
			/** EarlyDividentPayment kaydımız update edilir. */
			edp.setNewAddDefOid(addDefCodewithKOid);
			edp.setAppMsgIdOid(msgIdOid);
			edp.setOpStat(RightUsingConstants.ONAY);
			edp.setOpDate(new MKKDateTime(true).toDateString());
			session.update(edp);
			session.flush();

			/**
			 * TETDC TEMETTÜ ERKEN TAHSİL EKTANIM DÖNÜŞÜM ÇIKIŞ TALİMATI
			 * oluşturulur.
			 */
			RightUsingUtil.createInstruction(new MKKDateTime(true).toDateString(),
					mbrIdOid, "", accCodeOid, "", subAccCodeOid,
					RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST), isinMicOid, addDefCodeOid, demandAmount,
					KSPConstants.TEMETTU_ERKEN_TAHSIL_GIRIS_ISLEMI_CIKIS_TALIMATI, msgIdOid,
					"1", KSPConstants.ANLIK, RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

			/**
			 * eğer rehin ise PL ÇIKIŞI YAPILIR
			 */
			if (("RHNA".equals(subAccCode) || "RHNV".equals(subAccCode)) && !"".equals(plListOid)) {
				RightUsingUtil.insertPlExitEntryWithPlOid(plListOid, "", msgIdOid,
						new BigDecimal(0), "", isinMicOid, addDefCodeOid, demandAmount);
			}

			/**
			 * TETDG TEMETTÜ ERKEN TAHSİL EKTANIM DÖNÜŞÜM GİRİŞ TALİMATI
			 * yaratılır:
			 */
			RightUsingUtil.createInstruction(new MKKDateTime(true).toDateString(),
					"", mbrIdOid, "", accCodeOid, RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					subAccCodeOid, isinMicOid, addDefCodewithKOid, demandAmount,
					KSPConstants.TEMETTU_ERKEN_TAHSIL_GIRIS_ISLEMI_GIRIS_TALIMATI, msgIdOid,
					"1", KSPConstants.ANLIK, RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
			/**
			 * eğer rehin ise PL Girişi YAPILIR
			 */
			if (("RHNA".equals(subAccCode) || "RHNV".equals(subAccCode)) && !"".equals(plListOid)) {
				RightUsingUtil.insertNewPlEntry(plListOid, "", msgIdOid,
						new BigDecimal(0), "", isinMicOid, addDefCodewithKOid, demandAmount);
			}

			/** Bildirim yapılır. */
			RightUsingUtil.makeNotification(refNo, RightUsingConstants.PURPOSE_HK62_ADD_APPROVE, msgIdOid,
					Integer.parseInt(orderIndex), senderMember, messageId, "", false, "", null);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}

	/**
	 * @throws Exception HK62IPTAL_ADD_DIV_PAYMENT Spect:
	 *             http://confluence.mkk.com.tr/pages/viewpage.action?pageId=
	 *             10715217
	 */
	@MksService(serviceName = MksServiceEnum.HK62IPTAL_ADD_DIV_PAYMENT)
	public SP refuseEarlyDivPayment(SP spin) throws Exception {

		Session session = null;
		/** Servise gelen değerler alınıyor. */
		String refNo = spin.get("REF_NO").toString();
		String msgIdOid = spin.getAsString("MESSAGE_OID");
		String purpose = spin.getAsString("PURPOSE");
		String messageId = spin.getAsString("MESSAGE_ID");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String edpObjid = spin.getAsString("EDPOBJID");
		try {
			/** Hibernate session'ı açılır. */
			session = HibernateUtil.getSession();

			/** Giriş durumunda kayıt var mı kontrolu yapılıyor */
			EarlyDivPayment edp = session.get(EarlyDivPayment.class, edpObjid);
			if (null == edp || "D".equals(edp.getRecordStatus()) || !"GR".equals(edp.getOpStat())) {
				throw new KSPException(ErrorConstants.HK95_errorCode,
						"Temettü Erken Tahsil Dönüşüm listesinde aynı bilgilere sahip Giriş durumunda Talep Giriş kaydı bulunmalıdır. ");
			}

			/** Kaydın iptal edildiğine ilişkin bilgiler giriliyor. */
			edp.setAppMsgIdOid(msgIdOid);
			edp.setOpStat(RightUsingConstants.IPTAL);
			edp.setOpDate(new MKKDateTime(true).toDateString());
			session.update(edp);
			session.flush();

			/** Bildirim yapılır. */
			RightUsingUtil.makeNotification(refNo, purpose, msgIdOid,
					Integer.parseInt(orderIndex), senderMember, messageId, "", false, "", null);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spin;
	}
}