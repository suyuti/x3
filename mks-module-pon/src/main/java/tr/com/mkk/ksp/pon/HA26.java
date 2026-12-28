package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionRequest;

/**
 * Promosyon talep giriş-silme onay/iptal işlemlerinin gerçekleştirildiği sınıftır.
 * 
 * @author merden
 */
@Component(name = MksComponent.Pon)
public class HA26 {
	/**
	 * <b>Servis adi: </b>CONFIRM_CANCEL_PROMO_REQUEST <br>
	 * <b>Amac: </b>Promosyon talep giriş-silme onay/iptal işlemlerini gerçekleştiren servis. <br>
	 * <b>Spec: </b>HA26 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=21725480 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CONFIRM_CANCEL_PROMO_REQUEST)
	public SP processOrder_CONFIRM_CANCEL_PROMO_REQUEST(SP orderSP) throws KSPException {
		Session session = null;

		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("PROMO_UYE"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			String senderUserType = orderSP.getAsString("SENDER_TYPE");
			String messageType = orderSP.getAsString("TYPE");
			String messagePurpose = orderSP.getAsString("PURPOSE");
			String reqMbrId = orderSP.getAsString("PROMO_UYE");
			String isin = orderSP.getAsString("PROMO_ISIN");

			String process = orderSP.getAsString("PROCESS");

			session = HibernateUtil.getSession(); // Get session
			PromotionRequest relPromoRequest = session.get(PromotionRequest.class, orderSP.getAsString("PROMO_REQ_OID"));

			if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW)) {
				// ---------------------------------
				// OR44 Üye geçerlilik kontrolleri
				// ---------------------------------
				PonUtil.call_ACCOUNT_VALIDATE_MEMBER(reqMbrId, senderUserType, messageType, messagePurpose, "S", KSPConstants.MICS_XIST);
				// ---------------------------------
				// OR40 Isin geçerlilik kontrolleri
				// ---------------------------------
				PonUtil.validateISIN(isin, KSPConstants.MICS_XIST, senderUserType, messageType, messagePurpose);
				// -------------------------------------------------------------------------------
				// HA01 Isın, üye, hesap, sicil, promosyon şekli, talep adedi
				// girilmiş olmalıdır.
				// -------------------------------------------------------------------------------
				if ("".equals(isin) || "".equals(reqMbrId) || "".equals(orderSP.getAsString("PROMO_HESAP"))
						|| "".equals(orderSP.getAsString("PROMO_SICIL")) || "".equals(orderSP.getAsString("PROMO_TYPE"))
						|| new BigDecimal(orderSP.getAsString("PROMO_TALEP")).compareTo(new BigDecimal(0)) <= 0) {
					throw new KSPException(ErrorConstants.HA01_errorCode);
				}

				// -------------------------------------------------------------------------------
				// HA02 Sicil,ilgili üye ve hesabın sicili olmalıdır.
				// -------------------------------------------------------------------------------
				SP accSP = new SP();
				accSP.put("MEMBER_ID", reqMbrId);
				accSP.put("ACC_NO", orderSP.getAsString("PROMO_HESAP"));
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
				accSP = ServiceExecuter.execute(accSP);
				boolean isRegNoExist = false;
				String invOid = "";
				for (int i = 0; i < accSP.getSize("LIST"); i++) {
					String tempRegNo = accSP.getAsString("LIST", i, "REG_NO");
					if (StringUtils.equals(orderSP.getAsString("PROMO_SICIL"), tempRegNo)) {
						invOid = accSP.getAsString("LIST", i, "INV_OID");
						isRegNoExist = true;
					}
				}
				if (!isRegNoExist)
					throw new KSPException(ErrorConstants.HA02_errorCode);

				// ----------------------------------------------------------------------------------------------------------------------
				// HA03 Hesap yasaklılık durumu normal veya geçici işlem yapamaz
				// olmalıdır. (accounts.acc_banned_stat=N veya M olmalıdır)
				// ----------------------------------------------------------------------------------------------------------------------
				accSP.clear();
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				accSP.put("MEMBER_ID", reqMbrId);
				accSP.put("ACC_NO", orderSP.getAsString("PROMO_HESAP"));
				accSP = ServiceExecuter.execute(accSP);

				if (!("N".equals(accSP.getAsString("ACC_BANN_STAT")) || "M".equals(accSP.getAsString("ACC_BANN_STAT"))))
					throw new KSPException(ErrorConstants.HA03_errorCode);

				// ---------------------------------------------------------------------------------------------------
				// HA04 Hesabın, AK işlem durumu normal işlem yapabilir
				// olmalıdır. (accounts.acc_op_stat=A olmalıdır)
				// ---------------------------------------------------------------------------------------------------
				if (!"A".equals(accSP.getAsString("ACC_OP_STAT")))
					throw new KSPException(ErrorConstants.HA04_errorCode);

				// İlgili referansa ait promosyon ayrıntısı
				SP promoDefSP = PonUtil.getPromotionDefs(orderSP.getAsString("PROMO_REF"), orderSP.getAsString("PROMO_TYPE"));

				// İlgili referansa ait promosyon kullanacak kişi ayrıntısı
				SP promoRuOwnerSP = PonUtil.getPromotionRuOwner(orderSP.getAsString("PROMO_REF"), invOid);

				// ---------------------------------------------------------------------------------------------------
				// HA05 Talep Adedi, Talep Edilebilir Toplam Adetten küçük eşit,
				// sıfırdan büyük olmalıdır.
				// ---------------------------------------------------------------------------------------------------
				if (new BigDecimal(orderSP.getAsString("PROMO_TALEP")).compareTo(promoRuOwnerSP.get("PROMO_MAX_TALEP").toBigDecimal()) > 0)
					throw new KSPException(ErrorConstants.HA05_errorCode);

				// ---------------------------------------------------------------------------------------------------------------------------------------------------
				// HA06 Güncel Tarih, promosyon bilgileri listesinde ilgili
				// promosyon ref bilgisine ait tanımlı olan kaydın talep toplama
				// tarih aralığında olmalıdır.
				// BONUS icin bu kontrolun yapilmamasi istenmistir (MKS3-117)
				// ---------------------------------------------------------------------------------------------------------------------------------------------------
				if (!orderSP.getAsString("PROMO_TYPE").equals(PonConstants.PROMOTION_TYPE_BONUS) && !promoDefSP.get("IS_DATE_INTERVAL").toBoolean())
					throw new KSPException(ErrorConstants.HA06_errorCode);

				// ---------------------------------------------------------------------------------------------------------------------------------
				// HA07 Talep edilen yatırımcıya ait kimlik tipi ilgili
				// promosyon ref bilgisine ait tanımlı olan kimlik tipleri
				// arasında olmalıdır.
				// ---------------------------------------------------------------------------------------------------------------------------------
				if (!StringUtils.contains(promoDefSP.getAsString("PROMOTION_INV_TYPES"), promoRuOwnerSP.getAsString("INV_TYPE")))
					throw new KSPException(ErrorConstants.HA07_errorCode);

				// ----------------------------------------------------------------------------------------
				// HA10 Promosyon talepleri listesinde normal tipindeki kaydın
				// durumu GR-Giriş olmalıdır.
				// ----------------------------------------------------------------------------------------
				if (!(PonConstants.OP_STAT_NEW.equals(relPromoRequest.getOpStat())
						&& PonConstants.PROMOTION_REQUEST_TYPE_NORMAL.equals(relPromoRequest.getRequestType())))
					throw new KSPException(ErrorConstants.HA10_errorCode);

				// -----------------------------------------------------------------------------------------------------
				// HA13 Talep edilen yatırımcının hak sahipleri listesinde talep
				// toplama flag bilgisi ewet olmalıdır.
				// -----------------------------------------------------------------------------------------------------
				if (!(PonConstants.PROMOTION_REQUEST_FLAG_TRUE.equals(promoRuOwnerSP.getAsString("REQUEST_FLAG"))))
					throw new KSPException(ErrorConstants.HA13_errorCode);

				relPromoRequest.setApprovalMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				relPromoRequest.setOpStat(PonConstants.OP_STAT_CONFIRM);
				relPromoRequest.getPromoRuOwner()
						.setRemainder(relPromoRequest.getPromoRuOwner().getRemainder().subtract(orderSP.get("PROMO_TALEP").toBigDecimal()));

				session.update(relPromoRequest);

			}
			else if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_DELETE)) {

				// İlgili referansa ait promosyon ayrıntısı
				SP promoDefSP = PonUtil.getPromotionDefs(orderSP.getAsString("PROMO_REF"), orderSP.getAsString("PROMO_TYPE"));
				// ---------------------------------------------------------------------------------------------------------------------------------------------------
				// HA06 Güncel Tarih, promosyon bilgileri listesinde ilgili
				// promosyon ref bilgisine ait tanımlı olan kaydın talep toplama
				// tarih aralığında olmalıdır.
				// BONUS icin bu kontrolun yapilmamasi istenmistir (MKS3-117)
				// ---------------------------------------------------------------------------------------------------------------------------------------------------
				if (!orderSP.getAsString("PROMO_TYPE").equals(PonConstants.PROMOTION_TYPE_BONUS) && !promoDefSP.get("IS_DATE_INTERVAL").toBoolean())
					throw new KSPException(ErrorConstants.HA06_errorCode);

				// ----------------------------------------------------------------------------------------
				// HA11 Promosyon talepleri listesinde silme tipindeki kaydın
				// durumu GR-Giriş olmalıdır.
				// ----------------------------------------------------------------------------------------
				if (!(PonConstants.OP_STAT_NEW.equals(relPromoRequest.getOpStat())
						&& PonConstants.PROMOTION_REQUEST_TYPE_DELETE.equals(relPromoRequest.getRequestType())))
					throw new KSPException(ErrorConstants.HA11_errorCode);

				relPromoRequest.setApprovalMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				relPromoRequest.setOpStat(PonConstants.OP_STAT_CONFIRM);
				relPromoRequest.getPromoRuOwner()
						.setRemainder(relPromoRequest.getPromoRuOwner().getRemainder().add(orderSP.get("PROMO_TALEP").toBigDecimal()));

				PromotionRequest relPromoRequestNormal = session.get(PromotionRequest.class,
						relPromoRequest.getRelatedPromoReqOid());
				relPromoRequestNormal.setOpStat(PonConstants.OP_STAT_DELETE);

				session.update(relPromoRequest);
				session.update(relPromoRequestNormal);

			}
			else if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CANCEL_NEW)
					|| StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CANCEL_DELETE)) {
				// ----------------------------------------------------------------------------------------
				// HA12 Promosyon talepleri listesinde kaydın durumu GR-Giriş
				// olmalıdır.
				// ----------------------------------------------------------------------------------------
				if (!PonConstants.OP_STAT_NEW.equals(relPromoRequest.getOpStat()))
					throw new KSPException(ErrorConstants.HA12_errorCode);

				// Cancel update
				relPromoRequest.setApprovalMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				relPromoRequest.setOpStat(PonConstants.OP_STAT_CANCEL);
				session.update(relPromoRequest);

			}

			session.flush();
			if (!orderSP.existsKey("CSV_NOTIF"))
				PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();

	}

}