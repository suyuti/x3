package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_KABUL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_RED;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Girilmiş RT Bilgisinin İlk Onay/İlk Red Yapılması İşlemi için hazırlanmış
 * sınıf.
 * 
 * @author vdogan
 * @ex-author aguner
 * @param inSp
 * @return SP
 * @throws KSPException
 * @author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT14 implements ErrorConstants {

	public static String PURPOSE_FIRST_ACCEPT_TYPE_NEW_PL_FIRST_ACCEPT = "NewPlFirstAcceptedOrder";
	public static String PURPOSE_FIRST_REFUSE_TYPE_NEW_PL_FIRST_REFUSE = "NewPlFirstRefusedOrder";

	/**
	 * MKK_RT_NEW_PL_FIRST_ACCEPT
	 * 
	 * Process Each FirstAcceptOrder (RT girişi yapılan kayıtların saklamacı
	 * tarafından kabul işlemi için hazırlanmış metod)
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param inSp
	 * 
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_FIRST_ACCEPT)
	public SP processOrder_NEW_PL_FIRST_ACCEPT(SP inSp) throws KSPException {
		Session session = null;
		SP tempSp = new SP();

		try {
			session = HibernateUtil.getSession();

			// Information in the Order
			String relatedMsgId = inSp.getAsString("MKK_RT_MKK_MSJ_NO");
			String firstAcceptOrderNo = inSp.getAsString("MKK_RT_EMIR_SIRA_NO");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");
			String refMessageOid = "";

			// Mesaj REferansını Bulalım
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put("MESSAGE_ID", relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get("MESSAGE_OID").toString();

			tempSp = new SP();
			tempSp.put("USER_CODE", sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			String userType = ServiceExecuter.execute(tempSp).getAsString("USER_TYPE");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, firstAcceptOrderNo);

			// Saklamacı Uye Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", plEntry.getMemberByRcvMbrIdOid());
			tempSp = ServiceExecuter.execute(tempSp);
			String rcvMbrId = tempSp.get("MBR_ID").toString();

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi
			// Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", rcvMbrId);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			// Emir Durumu Onay veya Düzeltme Olmalıdır
			if (!plEntry.getOpStat().equals(ONAY) && !plEntry.getOpStat().equals(KABUL_DUZELTME)) {
				throw new KSPException(M028_errorCode, "Emir Sıra Durumu Onay veya Düzeltme Olmalıdır");
			}

			// RTBLK Talimatınını Tamamı Gerçekleşmiş Olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
			tempSp.put("MKK_INST_MSG_OID", refMessageOid);
			tempSp.put("MKK_INST_SEQ_NO", Long.toString(plEntry.getMsgSeqNo()));
			tempSp = ServiceExecuter.execute(tempSp);

			int i = tempSp.getSize("INST_TABLE");

			for (int j = 0; j < i; j++) {
				if (!tempSp.get("INST_TABLE", j, "INST_STAT").toString().equals("OK")) {
					throw new KSPException(RT01_errorCode, "RTBLK Talimatının Tamamı Gerçekleşmiş Olmalıdır");
				}
			} // end of while

			// Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır
			String valorDate = plEntry.getValorDate();
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihe Eşit Olmalıdır");

			// Gönderen Üye Kontrolü
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MBR_OID", plEntry.getMemberBySdrMbrIdOid());
			ServiceExecuter.execute(tempSp);

			// Gönderen Hesap Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("ACC_OID", plEntry.getAccountBySdrAccIdOid());
			tempSp = ServiceExecuter.execute(tempSp);

			// Saklama Hesap Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("ACC_OID", plEntry.getAccountByRcvAccIdOid());
			tempSp = ServiceExecuter.execute(tempSp);

			// MIC+ISIN Kodu Tanımlı Olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN_MIC_OID", plEntry.getIsinsMicOid());
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
			ServiceExecuter.execute(tempSp);

			// Ek Tanım Tanımlı Olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_OID", plEntry.getSecAdditionalDefOid());
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_OID", plEntry.getMemberByRcvMbrIdOid());
			ServiceExecuter.execute(tempSp);

			plEntry.setOpStat(ILK_KABUL);

			session.update(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("ORDER_INDEX", inSp.getAsString("ORDER_INDEX"));
			tempSp.put("MESSAGE_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
			tempSp.put("MESSAGE_ID", inSp.getAsString("MKK_RT_MKK_MSJ_NO"));
			tempSp.put("MSG_FUNCTION_OID", inSp.getAsString("MKK_RT_MSG_FUNCTION_OID"));
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("MESAJ_NO", relatedMsgId);
			tempSp.put("EMIR_SIRA_NO", firstAcceptOrderNo);
			tempSp.put("TYPE", inSp.getAsString("MKK_RT_TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("MKK_RT_PURPOSE"));
			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT16_PURPOSE_ACCEPT);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put("MSG_FUNC_CODE", CollateralConstants.RT16_PURPOSE_ACCEPT);
				tempSp.put("MSG_TYPE_CODE", KSPConstants.REHIN_TEMINAT);
				String msgFuncOid = ServiceExecuter.execute(tempSp).getAsString("MSG_FUNC_OID");
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_ACCEPT);
				tempSp.put("MKK_RT_SENDER", sender);
				tempSp.put("MKK_RT_SENDER_MEMBER", senderMember);
				tempSp.put("MKK_RT_MKK_MSJ_NO", relatedMsgId);
				tempSp.put("MKK_RT_EMIR_SIRA_NO", firstAcceptOrderNo);
				tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
				tempSp.put("ORDER_INDEX", inSp.getAsString("ORDER_INDEX"));
				tempSp.put("MKK_RT_MSG_ID_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
				tempSp.put("MKK_RT_MSG_FUNCTION_OID", msgFuncOid);
				tempSp.put("MKK_RT_TYPE", KSPConstants.REHIN_TEMINAT);
				tempSp.put("MKK_RT_PURPOSE", CollateralConstants.RT16_PURPOSE_ACCEPT);

				ServiceExecuter.execute(tempSp);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}// end of method processOrderFirstAccept

	/**
	 * MKK_RT_NEW_PL_FIRST_REFUSE
	 * 
	 * RT kayıtlarının saklamacı tarafından ilk Red Emirlerini İşlemeye Yönelik
	 * Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_PL_FIRST_REFUSE)
	public SP processOrder_NEW_PL_FIRST_REFUSE(SP inSp) throws KSPException {
		Session session = null;
		SP tempSp = new SP();

		try {
			session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString("MKK_RT_MKK_MSJ_NO");
			String firstRefuseOrderNo = inSp.getAsString("MKK_RT_EMIR_SIRA_NO");
			String firstRefusedExp = inSp.getAsString("MKK_RT_EXP");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");
			String refMessageOid = "";

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put("MESSAGE_ID", relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get("MESSAGE_OID").toString();

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, firstRefuseOrderNo);

			// Saklamacı Uye Kodunu alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("OID", plEntry.getMemberByRcvMbrIdOid());
			tempSp = ServiceExecuter.execute(tempSp);
			String rcvMbrId = tempSp.get("MBR_ID").toString();

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi
			// Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", rcvMbrId);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT14_PURPOSE_FIRST_REFUSE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			// PlEntry i lock layalim
			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			// Emir Sıra Numarasının Durumu Onay veya Düzeltme Olmalıdır
			if (!plEntry.getOpStat().equals(ONAY) && !plEntry.getOpStat().equals(KABUL_DUZELTME)) {
				throw new KSPException(M028_errorCode, "Emir Sıra Numarasınını Durumu Onay veya Düzeltme Olmalıdır!.");
			}

			// RTBLK Talimatınını Tamamı Gerçekleşmiş Olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
			tempSp.put("MKK_INST_MSG_OID", refMessageOid);
			tempSp.put("MKK_INST_SEQ_NO", Long.toString(plEntry.getMsgSeqNo()));
			tempSp = ServiceExecuter.execute(tempSp);

			int i = tempSp.getSize("INST_TABLE");
			for (int j = 0; j < i; j++) {
				if (!tempSp.get("INST_TABLE", j, "INST_STAT").toString().equals("OK"))
					throw new KSPException(RT01_errorCode, "RTBLK Talimatının Tamamı Gerçekleşmiş Olmalıdır");
			} // end of while

			plEntry.setOpStat(ILK_RED);
			plEntry.setPlComment(firstRefusedExp);

			session.update(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("ORDER_INDEX", inSp.getAsString("ORDER_INDEX"));
			tempSp.put("MESSAGE_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
			tempSp.put("MESSAGE_ID", inSp.getAsString("MKK_RT_MKK_MSJ_NO"));
			tempSp.put("MSG_FUNCTION_OID", inSp.getAsString("MKK_RT_MSG_FUNCTION_OID"));
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("MESAJ_NO", relatedMsgId);
			tempSp.put("EMIR_SIRA_NO", firstRefuseOrderNo);
			tempSp.put("CANCEL_EXP", firstRefusedExp);
			tempSp.put("TYPE", inSp.getAsString("MKK_RT_TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("MKK_RT_PURPOSE"));
			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT16_PURPOSE_REFUSE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put("MSG_FUNC_CODE", CollateralConstants.RT16_PURPOSE_REFUSE);
				tempSp.put("MSG_TYPE_CODE", KSPConstants.REHIN_TEMINAT);
				String msgFuncOid = ServiceExecuter.execute(tempSp).getAsString("MSG_FUNC_OID");
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_REFUSE);
				tempSp.put("MKK_RT_SENDER", sender);
				tempSp.put("MKK_RT_SENDER_MEMBER", senderMember);
				tempSp.put("MKK_RT_MSG_ID_OID", refMessageOid);
				tempSp.put("MKK_RT_MKK_MSJ_NO", relatedMsgId);
				tempSp.put("MKK_RT_EMIR_SIRA_NO", firstRefuseOrderNo);
				tempSp.put("MKK_RT_EXP", "Otomatik Red Onay");
				tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
				tempSp.put("ORDER_INDEX", inSp.getAsString("ORDER_INDEX"));
				tempSp.put("MKK_RT_MSG_ID_OID", inSp.getAsString("MKK_RT_MSG_ID_OID"));
				tempSp.put("MKK_RT_MSG_FUNCTION_OID", msgFuncOid);
				tempSp.put("MKK_RT_TYPE", KSPConstants.REHIN_TEMINAT);
				tempSp.put("MKK_RT_PURPOSE", CollateralConstants.RT16_PURPOSE_REFUSE);

				ServiceExecuter.execute(tempSp);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}// end of method processOrderFirstRefuse
}// end of class