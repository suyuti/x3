package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.IPTAL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORRECT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.EntityUtil;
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
import tr.com.mkk.ksp.distress.orm.DistressBalance;

/**
 * Çekilmiş RT Bilgisinin Onay/İptal/Güncelleme Yapılması İşlemi için yazılmış sınıf
 * 
 * @eauthor memek
 * @ex-author gerdogdu
 * @param inSp
 * @return SP
 * @throws KSPException
 * 
 */
@Component(name = MksComponent.Collateral)
public final class RT22 implements ErrorConstants {

	public static final String PURPOSE_RT22_APPROVE    = "ExitPlApprove";
	public static final String PURPOSE_RT22_CANCEL     = "ExitPlCancel";
	public static final String PURPOSE_RT22_CORRECTION = "ExitPlCorrection";

	/**
	 * MKK_RT_EXIT_PL_APPROVE
	 * 
	 * Gelen Her Bir Kayıt İçin Onay İşlemlerini Yapmak İçin Yazılmış Bir
	 * Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_APPROVE)
	public SP processOrderExitPlApprove(SP inSp) throws KSPException {
		try {
			String relatedMsgId    = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String approvedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderUserCode  = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember    = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, senderMember, CollateralConstants.RT22_PURPOSE_APPROVE);

			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Onaylanacak Referans Numarası Sistemde Bulunamadı!.");
			
			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, approvedOrderNo);
			
			// ELUS icin zorunlu ve tekil olmali!
			CollateralUtil.checkContractNo(plEntry, RT_CIKIS);
			
			// Making common validations for RT22/24/26
			CollateralUtil.makeCommonValidationsForExitApprove(plEntry, senderUserCode, senderMember, CollateralConstants.RT22_PURPOSE_APPROVE);

			EntityUtil.lockObjectWithNoWait(plEntry);
			
			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!plEntry.getOpStat().equals(GIRIS))
				throw new KSPException(M027_errorCode, "Gönderilen Emirin Durumu Giriş Olmalıdır ");

			String toMemberOid    = plEntry.getMemberByRcvMbrIdOid();
			String isinMicOid     = plEntry.getIsinsMicOid();
			String secAddDefOid   = plEntry.getSecAdditionalDefOid();
			
			// Related PlList Record for these Informations
			String plListOid = CollateralUtil.findPlList(plEntry);

			// Related PLBalance Record with this PlList
			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, isinMicOid, secAddDefOid);

			SP tempSp = new SP();
			
			if (!StringUtils.isEmpty(plEntry.getDistListOid())) {
				DistressBalance db = CollateralUtil.getDefinedDistressBalance(plEntry.getDistListOid(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());
				if (plEntry.getAmount().compareTo(db.getAmount()) > 0)
					throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır ");

				tempSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT22_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT22_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT22_DISTRESS_MAIL_PURPOSE));
			}
			else {
				tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				if (plBalance != null) {
					if (CollateralUtil.isPlExitFlagY(plBalance.getObjid()))
						throw new KSPException(RT26_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");

					if (plBalance.getPlBalance().compareTo(plEntry.getAmount()) < 0)
						throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
				}
				else
					throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
			}
			
			plEntry.setOpStat(ONAY);

			Session session = HibernateUtil.getSession();
			session.update(plEntry);
			session.flush();

			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, approvedOrderNo);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			// Saklamacı Uye Kodunu alalim
			String rcvMbrId = CollateralUtil.getMbrCodeFromOid(toMemberOid);

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi Olmalıdır
			tempSp = CollateralUtil.askForPrivilage(senderUserCode, rcvMbrId, CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT);
			
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, senderUserCode);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, rcvMbrId);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, approvedOrderNo);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT));
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT);

				ServiceExecuter.execute(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * MKK_RT_EXIT_PL_CANCEL
	 * 
	 * Gelen Her Bir Kayıt İçin İptal İşlemlerini Yapmak İçin Yazılmış Bir
	 * Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_CANCEL)
	public SP processOrderExitPlCancel(SP inSp) throws KSPException {
		try {
			String relatedMsgId     = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String cancelledOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String cancelExp        = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);
			String senderMember     = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String senderUserCode   = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);

			String userType = CollateralUtil.getUserType(senderUserCode);

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, senderMember, CollateralConstants.RT22_PURPOSE_CANCEL);
			
			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");
			
			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, cancelledOrderNo);

			EntityUtil.lockObjectWithNoWait(plEntry);
			
			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!plEntry.getOpStat().equals(GIRIS))
				throw new KSPException(M007_errorCode, "Gönderilen Emirin Durumu Giriş Olmalıdır");

			// Gönderen Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, CollateralConstants.RT22_PURPOSE_CANCEL, KSPConstants.SENDER, senderMember);
			
			plEntry.setOpStat(IPTAL);
			plEntry.setPlComment(cancelExp);

			Session session = HibernateUtil.getSession();
			session.update(plEntry);
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, cancelledOrderNo);
			tempSp.put(PARAM_KEY_CANCEL_EXP, cancelExp);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			
			if (StringUtils.isEmpty(plEntry.getDistListOid())) {
				tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			}
			else {
				tempSp.clear();
				tempSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT22_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT22_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT22_DISTRESS_MAIL_PURPOSE));
			}
			
			CollateralUtil.makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * MKK_RT_EXIT_PL_FIRST_CORRECTION
	 * 
	 * Gelen Her Bir Güncelleme Emri İçin Gerekli Olan Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_FIRST_CORRECTION)
	public SP processOrderExitPlFirstCorrection(SP inSp) throws KSPException {
		try {
			String relatedMsgId     = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String correctedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderMember     = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String senderUserCode   = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String expl             = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);

			String userType = CollateralUtil.getUserType(senderUserCode);
			
			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, senderMember, CollateralConstants.RT22_PURPOSE_CORRECTION);
			
			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_MESSAGE_ID, relatedMsgId);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp = ServiceExecuter.execute(tempSp);
			
			String refMessageOid = "";
			String refMessageFunctionOid = "";
			if (!tempSp.isEmpty()) {
				refMessageOid = tempSp.getAsString(PARAM_KEY_MESSAGE_OID);
				refMessageFunctionOid = tempSp.getAsString(PARAM_KEY_MSG_FUNCTION_OID);
			}
			else
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Düzeltilecek Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, correctedOrderNo);
			
			EntityUtil.lockObjectWithNoWait(plEntry);

			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!plEntry.getOpStat().equals(GIRIS))
				throw new KSPException(M027_errorCode, "Gönderilen Emirin Durumu Giriş Olmalıdır");

			// Gönderen Üye Kontrol İşlemleri
			CollateralUtil.validateMember(userType, CollateralConstants.RT22_PURPOSE_CORRECTION, KSPConstants.SENDER, senderMember);
			
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
			tempSp.put(PARAM_KEY_MSG_FUNC_OID, refMessageFunctionOid);
			tempSp = ServiceExecuter.execute(tempSp);
			String refMessageFunction = "";
			if (!tempSp.isEmpty())
				refMessageFunction = tempSp.getAsString(PARAM_KEY_MSG_FUNC_CODE);
			else
				throw new KSPException(M061_errorCode, "Sistem Hatası. Mesaj Function Sistemde Tanımlı Değil!.");

			if (!refMessageFunction.equals(CollateralConstants.RT20_PURPOSE_EXIT_ENTRY) && !refMessageFunction.equals(CollateralConstants.RT10_PURPOSE_PL_ENTRY_OR_EXIT_CSV))
				throw new KSPException(M042_errorCode, "Düzeltilecek Mesaj RT20 Mesajı Olmalıdır");

			plEntry.setOpStat(ONAY_DUZELTME);
			plEntry.setPlComment(expl);

			Session session = HibernateUtil.getSession();
			session.update(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, correctedOrderNo);
			tempSp.put(PARAM_KEY_CORRECT_EXP, expl);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			
			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}