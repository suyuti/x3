package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_KABUL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_RED;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_NO;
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
 * Çekilmiş RT Bilgisinin Onay/İptal/Güncelleme Yapılması İşlemi için yazılmış sınıf.
 * 
 * @author memek
 * @ex-author vdogan
 * @ex-author gerdogdu
 * @param inSp
 * @return SP
 * @throws KSPException
 * 
 */
@Component(name = MksComponent.Collateral)
public final class RT24 implements ErrorConstants {

	/**
	 * MKK_RT_EXIT_PL_FIRST_ACCEPT
	 * 
	 * Çıkış Talimatı Onaylanmış Olan Kayıtların İlk Kabulunu Gerçekleştirmek İçin Yazılmış Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_FIRST_ACCEPT)
	public SP processOrderExitPlFirstAccept(SP inSp) throws KSPException {
		SP tempSp = new SP();
		try {
			String relatedMsgId       = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String firstAcceptOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderUserCode     = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember       = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);

			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, firstAcceptOrderNo);
			
			// ELUS icin zorunlu ve tekil olmali!
			CollateralUtil.checkContractNo(plEntry, RT_CIKIS);

			// Saklamacı Uye Kodunu alalim
			String rcvMbrId = CollateralUtil.getMbrCodeFromOid(plEntry.getMemberByRcvMbrIdOid());

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, rcvMbrId, CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT);

			// Making common validations for RT22/24/26
			CollateralUtil.makeCommonValidationsForExitApprove(plEntry, senderUserCode, senderMember, CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT);
			
			EntityUtil.lockObjectWithNoWait(plEntry);
			
			// Emir Sıra Durumu Onay veya Düzeltme Olmalıdır
			if (!(plEntry.getOpStat().equals(ONAY) || plEntry.getOpStat().equals(KABUL_DUZELTME)))
				throw new KSPException(M028_errorCode, "Emir Sıra Durumu Onay veya Düzeltme Olmalıdır");

			String plListOid = CollateralUtil.findPlList(plEntry);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

			if (!StringUtils.isEmpty(plEntry.getDistListOid())) {
				DistressBalance db = CollateralUtil.getDefinedDistressBalance(plEntry.getDistListOid(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());
				if (plEntry.getAmount().compareTo(db.getAmount()) > 0)
					throw new KSPException(B020_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır ");

				tempSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT24_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT24_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT24_DISTRESS_MAIL_PURPOSE));
			}
			else {
				tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				if (plBalance != null) {

					if (CollateralUtil.isPlExitFlagY(plBalance.getObjid()))
						throw new KSPException(RT26_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");

					if (plBalance.getPlBalance().compareTo(plEntry.getAmount()) < 0)
						throw new KSPException(B020_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
				}
				else
					throw new KSPException(B020_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
			}
			
			plEntry.setOpStat(ILK_KABUL);
			
			Session session = HibernateUtil.getSession();
			session.update(plEntry);
			session.flush();
			
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, firstAcceptOrderNo);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = CollateralUtil.askForPrivilage(senderUserCode, senderMember, CollateralConstants.RT26_PURPOSE_ACCEPT);
			
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, senderUserCode);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, firstAcceptOrderNo);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT26_PURPOSE_ACCEPT));
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT26_PURPOSE_ACCEPT);

				ServiceExecuter.execute(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * MKK_RT_EXIT_PL_FIRST_REFUSE
	 * 
	 * İlk Onayı Alınmış Olan Çıkış Kayıtlarının İlk Red Yapılması İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_FIRST_REFUSE)
	public SP processOrderExitPlFirstRefuse(SP inSp) throws KSPException {
		try {
			String relatedMsgId       = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String firstRefuseOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String firstRefusedExp    = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);
			String senderUserCode     = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember       = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);

			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, firstRefuseOrderNo);

			// Saklamacı Uye Kodunu alalim
			String rcvMbrId = CollateralUtil.getMbrCodeFromOid(plEntry.getMemberByRcvMbrIdOid());

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, rcvMbrId, CollateralConstants.RT24_PURPOSE_FIRST_REFUSE);
						
			EntityUtil.lockObjectWithNoWait(plEntry);

			if (!plEntry.getOpStat().equals(ONAY) && !plEntry.getOpStat().equals(KABUL_DUZELTME))
				throw new KSPException(M028_errorCode, "Emir Sıra Numaralarının Durumu Onay veya Düzeltme Olmalıdır");

			plEntry.setOpStat(ILK_RED);
			plEntry.setPlComment(firstRefusedExp);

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
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, firstRefuseOrderNo);
			tempSp.put(PARAM_KEY_CANCEL_EXP, firstRefusedExp);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			
			if (StringUtils.isEmpty(plEntry.getDistListOid())) {
				tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			}
			else {
				tempSp.clear();
				tempSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT24_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT24_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT24_DISTRESS_MAIL_PURPOSE));
			}
			
			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = CollateralUtil.askForPrivilage(senderUserCode, senderMember, CollateralConstants.RT26_PURPOSE_REFUSE);
			
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_REFUSE);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, senderUserCode);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, firstRefuseOrderNo);
				tempSp.put(PARAM_KEY_MKK_RT_EXP, "Otomatik Red Onay");
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT26_PURPOSE_REFUSE));
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT26_PURPOSE_REFUSE);

				ServiceExecuter.execute(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}