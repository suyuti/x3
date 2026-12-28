package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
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
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;

/**
 * @owner ebitik
 */
@Component(name = MksComponent.RightUsing)
public class HK62 {

	/**
	 * @throws Exception HK62_ADD_DIV_PAYMENT HK62 ekranından yapılan giriş
	 *             işlemini gerçekleştiren servis.
	 */
	@MksService(serviceName = MksServiceEnum.HK62_ADD_DIV_PAYMENT)
	public SP addEarlyDivPayment(SP spin) throws Exception {

		Session session = null;
		/** Servise gelen değerler alınıyor. */
		String mbrId = spin.getAsString("UYE");
		String accCode = spin.getAsString("HESAP");
		String subAccCode = spin.getAsString("ALT_HESAP");
		// String isin= spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("EK_TANIM");
		String isinMicOid = spin.getAsString("ISIN_MIC_OID");
		BigDecimal demandAmount = spin.get("CANCEL_AMOUNT").toBigDecimal();
		String refNo = spin.get("REF_NO").toString();
		String msgIdOid = spin.getAsString("MESSAGE_OID");
		String listOid = spin.existsKey("LIST_OID") ? spin.getAsString("LIST_OID") : "";
		String messageId = spin.getAsString("MESSAGE_ID");
		String orderIndex = spin.getAsString("ORDER_INDEX");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String sender = spin.getAsString("SENDER");
		boolean fromCsv = spin.existsKey("CSV_ROW");
		boolean fromXml = spin.existsKey("FROM_TEST_MESSAGE");
		EarlyDivPayment edp;
		BigDecimal bakiye;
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
			String addDefCodeOid = RightUsingUtil.getAddDefOid(addDefCode);

			Member tempMem = session.get(Member.class, mbrIdOid);
			if (tempMem.getMemberClass().getMbrClassCode().equals(RightUsingConstants.IHRACCI))
				throw new KSPException(ErrorConstants.HK127_errorCode, "Üye türü ihraççı olmamalıdır.");

			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)) {
				String balSql = "select plb.plBalance from PlList  pll, PlBalance plb where plb.secAdditionalDefOid =:secAdditionalDefOid and pll.objid = :pllObjid and plb.plOid = pll.objid and plb.isinsMicOid = :isinMicOid ";
				Query que = session.createQuery(balSql);
				que.setParameter("pllObjid", listOid);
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
						"Talep adedi 0 büyük olmalıdır");
			}
			/** RightUsingInfo kontrolu yapılıyor. */
			RightUsingInfo ruInfo = null;
			if (!"".equals(refNo)) {
				ruInfo = RightUsingUtil.getRUInfoByRefNo(refNo);
				if (null == ruInfo) {
					throw new KSPException(ErrorConstants.HK19_errorCode,
							"Hak Kullandirim Refno tanimli olmali.");
				}
			}

			/** Giriş durumunda kayıt var mı kontrolu yapılıyor */
			Query<?> query = session
					.createQuery("select edp from EarlyDivPayment edp where " +
							"edp.mbrIdOid = :mbrIdOid and " +
							"edp.accIdOid = :accCodeOid and " +
							"edp.subAccIdOid = :subAccCodeOid and " +
							"edp.isinMicOid = :isinMicOid and " +
							"edp.oldAddDefOid = :addDefCodeOid and " +
							"edp.opStat = 'GR' and " +
							"edp.opType = 'DE' ");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accCodeOid", accCodeOid);
			query.setParameter("subAccCodeOid", subAccCodeOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			if (!query.list().isEmpty()) {
				throw new KSPException(ErrorConstants.HK94_errorCode,
						"Temettü Erken Tahsil Dönüşüm listesinde aynı bilgilere sahip Giriş durumunda Talep Giriş kaydı bulunmamalıdır. ");
			}

			/**
			 * EarlyDivPayment tablosuna spectte belirtildiği üzre kayıt
			 * atılıyor.
			 */
			edp = new EarlyDivPayment();
			edp.setMbrIdOid(mbrIdOid);
			edp.setAccIdOid(accCodeOid);
			edp.setSubAccIdOid(subAccCodeOid);
			edp.setIsinMicOid(isinMicOid);
			edp.setOldAddDefOid(addDefCodeOid);
			edp.setAmount(demandAmount);
			if ("RHNA".equals(subAccCode) || "RHNV".equals(subAccCode)) {
				edp.setPlListOid(listOid);
			}
			edp.setOpStat(RightUsingConstants.GIRIS);
			edp.setOpType(RightUsingConstants.EARLY_DIV_PAYMENT_DEMAND_ENTRY);
			edp.setEntMsgIdOid(msgIdOid);
			edp.setRuInfosOid(ruInfo);
			session.save(edp);
			session.flush();

			spin.put("EDPOBJID", edp.getObjid());

			/** Bildirim yapılır. */
			RightUsingUtil.makeNotification(refNo, RightUsingConstants.PURPOSE_HK62_ADD_ENTER, msgIdOid,
					Integer.parseInt(orderIndex), senderMember, messageId, "", false, "", null);

			if (!fromXml) {
				SP authSp = RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(
						sender,
						senderMember,
						KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK62_ADD_APPROVE);
				/** Yetkisi varsa servis çağrılır. */
				if (authSp.existsKey("AUTH_ID_OID")) {
					spin.setServiceName(MksServiceEnum.HK62ONAY_ADD_DIV_PAYMENT);
					spin.put("EDPOBJID", edp.getObjid());
					spin.put("TALEP_ADEDI", demandAmount);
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

}