package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionDef;
import tr.com.mkk.ksp.pon.orm.PromotionRequest;
import tr.com.mkk.ksp.pon.orm.PromotionRuOwner;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Promosyon talep giriş / silme işlemlerinin gerçekleştirildiği sınıftır.
 * 
 * @author merden
 */
@Component(name = MksComponent.Pon)
public class HA24 {
	/**
	 * <b>Servis adi: </b>NEW_PROMO_REQUEST <br>
	 * <b>Amac: </b>Promosyon talep giriş işlemini gerçekleştiren servis. <br>
	 * <b>Spec: </b>HA24 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=21725359 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NEW_PROMO_REQUEST)
	public SP processOrder_NEW_PROMO_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		boolean isRegNoExist = false;
		String invOid = "";
		MksServiceEnum serviceNameConfirm = MksServiceEnum.CONFIRM_CANCEL_PROMO_REQUEST;

		try {
			String senderUserType = orderSP.getAsString("SENDER_TYPE");
			String messageType = orderSP.getAsString("TYPE");
			String messagePurpose = orderSP.getAsString("PURPOSE");
			String reqMbrId = orderSP.getAsString("PROMO_UYE");
			String isin = orderSP.getAsString("PROMO_ISIN");
			
			// ---------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// ---------------------------------
			SP memberSP = PonUtil.call_ACCOUNT_VALIDATE_MEMBER(reqMbrId, senderUserType, messageType, messagePurpose, "S", KSPConstants.MICS_XIST);
			String reqMbrIdOid = memberSP.getAsString("MBR_OID");
			
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", messageType);
			privilage.put("MSG_PURPOSE", messagePurpose);
			privilage.put("MBR_ID", reqMbrId);

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			// -------------------------------------------------------------------------------
			// HA01 Isın, üye, hesap, sicil, promosyon şekli, talep adedi
			// girilmiş olmalıdır.
			// -------------------------------------------------------------------------------
			if ("".equals(isin) || "".equals(reqMbrId) || "".equals(orderSP.getAsString("PROMO_HESAP"))
					|| "".equals(orderSP.getAsString("PROMO_SICIL")) || "".equals(orderSP.getAsString("PROMO_TYPE"))
					|| new BigDecimal(orderSP.getAsString("PROMO_TALEP")).compareTo(new BigDecimal(0)) <= 0) {
				throw new KSPException(ErrorConstants.HA01_errorCode);
			}
			
			// ---------------------------------
			// OR40 Isin geçerlilik kontrolleri
			// ---------------------------------
			SP isinMicSP = PonUtil.validateISIN(isin, KSPConstants.MICS_XIST, senderUserType, messageType, messagePurpose);
			String isinMicOid = isinMicSP.getAsString("ISIN_MIC_OID");
			
			// -------------------------------------------------------------------------------
			// HA02 Sicil,ilgili üye ve hesabın sicili olmalıdır.
			// -------------------------------------------------------------------------------
			SP accSP = new SP();
			accSP.put("MEMBER_ID", reqMbrId);
			accSP.put("ACC_NO", orderSP.getAsString("PROMO_HESAP"));
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			accSP = ServiceExecuter.execute(accSP);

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

			String reqCsdAccIdOid = accSP.getAsString("ACC_OID");

			if (!("N".equals(accSP.getAsString("ACC_BANN_STAT")) || "M".equals(accSP.getAsString("ACC_BANN_STAT"))))
				throw new KSPException(ErrorConstants.HA03_errorCode);

			// ---------------------------------------------------------------------------------------------------
			// HA04 Hesabın, AK işlem durumu normal işlem yapabilir olmalıdır.
			// (accounts.acc_op_stat=A olmalıdır)
			// ---------------------------------------------------------------------------------------------------
			if (!"A".equals(accSP.getAsString("ACC_OP_STAT")))
				throw new KSPException(ErrorConstants.HA04_errorCode);

			// İlgili referansa ait promosyon kullanacak kişi ayrıntısı
			SP promoRuOwnerSP = PonUtil.getPromotionRuOwner(orderSP.getAsString("PROMO_REF"), invOid);

			// ---------------------------------------------------------------------------------------------------
			// HA05 Talep Adedi, Talep Edilebilir Toplam Adetten küçük eşit,
			// sıfırdan büyük olmalıdır.
			// ---------------------------------------------------------------------------------------------------
			if (orderSP.existsKey("FROM_CSV")) {
				if (new BigDecimal(orderSP.getAsString("PROMO_TALEP")).compareTo(new BigDecimal(promoRuOwnerSP.getAsString("PROMO_MAX_TALEP"))) > 0)
					throw new KSPException(ErrorConstants.HA05_errorCode);
			}
			else if (new BigDecimal(orderSP.getAsString("PROMO_TALEP")).compareTo(new BigDecimal(orderSP.getAsString("PROMO_MAX_TALEP"))) > 0)
				throw new KSPException(ErrorConstants.HA05_errorCode);

			// İlgili referansa ait promosyon ayrıntısı
			SP promoDefSP = PonUtil.getPromotionDefs(orderSP.getAsString("PROMO_REF"), orderSP.getAsString("PROMO_TYPE"));

			if(!isinMicOid.equals(promoDefSP.getAsString("ISIN_MIC_OID")))
				throw new KSPException(ErrorConstants.HA72_errorCode, "Promosyona ait kıymet olan ile işlem yapılmalıdır.");
			
			// ---------------------------------------------------------------------------------------------------------------------------------------------------
			// HA06 Güncel Tarih, promosyon bilgileri listesinde ilgili
			// promosyon ref bilgisine ait tanımlı olan kaydın talep toplama
			// tarih aralığında olmalıdır.
			// BONUS icin bu kontrolun yapilmamasi istenmistir (MKS3-117)
			// ---------------------------------------------------------------------------------------------------------------------------------------------------
			if (!orderSP.getAsString("PROMO_TYPE").equals(PonConstants.PROMOTION_TYPE_BONUS) && !promoDefSP.get("IS_DATE_INTERVAL").toBoolean())
				throw new KSPException(ErrorConstants.HA06_errorCode);

			// -----------------------------------------------------------------------------------------------------
			// HA13 Talep edilen yatırımcının hak sahipleri listesinde talep
			// toplama flag bilgisi ewet olmalıdır.
			// -----------------------------------------------------------------------------------------------------
			if (!(PonConstants.PROMOTION_REQUEST_FLAG_TRUE.equals(promoRuOwnerSP.getAsString("REQUEST_FLAG"))))
				throw new KSPException(ErrorConstants.HA13_errorCode);

			// ---------------------------------------------------------------------------------------------------------------------------------
			// HA07 Talep edilen yatırımcıya ait kimlik tipi ilgili promosyon
			// ref bilgisine ait tanımlı olan kimlik tipleri arasında olmalıdır.
			// ---------------------------------------------------------------------------------------------------------------------------------
			if (!StringUtils.contains(promoDefSP.getAsString("PROMOTION_INV_TYPES"), promoRuOwnerSP.getAsString("INV_TYPE")))
				throw new KSPException(ErrorConstants.HA07_errorCode);

			// İlgili referansa ait promosyon ayrıntısı
			PromotionDef promoDef = PonUtil.getPromotionDef(orderSP.getAsString("PROMO_REF"), PonConstants.OP_STAT_ACCEPT_CONFIRM);
			if (promoDef == null)
				throw new KSPException(ErrorConstants.HA64_errorCode);

			// Yeni promosyon kaydı olustur

			session = HibernateUtil.getSession();

			PromotionRequest promoRequest = new PromotionRequest();

			promoRequest.setEntryMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			promoRequest.setOpStat(PonConstants.OP_STAT_NEW);
			promoRequest.setPromoRuOwner(session.get(PromotionRuOwner.class, promoRuOwnerSP.getAsString("PROMO_OWNER_OID")));
			promoRequest.setPromotionType(orderSP.getAsString("PROMO_TYPE"));
			promoRequest.setReqCsdAccIdOid(reqCsdAccIdOid);
			promoRequest.setReqMbrIdOid(reqMbrIdOid);
			promoRequest.setRequestAmount(orderSP.get("PROMO_TALEP").toBigDecimal());
			promoRequest.setRequestType(PonConstants.PROMOTION_REQUEST_TYPE_NORMAL);

			session.save(promoRequest);
			session.flush();

			spOut.put("PROMO_REQ_OID", promoRequest.getObjid());

			SP promoSP = new SP();
			promoSP.putAll(orderSP);
			if (PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(orderSP.getAsString("SENDER"), orderSP.getAsString("TYPE"), PonConstants.PURPOSE_CONFIRM_NEW_PROMO_REQUEST,
					reqMbrId,
					reqMbrIdOid,
					false).existsKey("AUTH_ID_OID")) {
				try {
					promoSP.put("PROCESS", PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW);
					promoSP.put("PROMO_REQ_OID", promoRequest.getObjid());
					promoSP.put("CSV_NOTIF", "true");
					promoSP.setServiceName(serviceNameConfirm);
					ServiceExecuter.execute(promoSP);

					PonUtil.call_NOTIFICATION(orderSP, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.", true);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.FATAL, "CONFIRM_NEW_PROMO_REQUEST: Otomatik onay isleminde hata olustu. (Ekleme) \n SP : " + promoSP.convertSPToXml(), e);
				}
			}

			if (!promoSP.existsKey("CSV_NOTIF"))
				PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;

	}

	/**
	 * <b>Servis adi: </b>DELETE_PROMO_REQUEST <br>
	 * <b>Amac: </b>Promosyon talep silme işlemini gerçekleştiren servis. <br>
	 * <b>Spec: </b>HA24 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=21725359 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DELETE_PROMO_REQUEST)
	public SP processOrder_DELETE_PROMO_REQUEST(SP orderSP) throws KSPException {
		SP spOut = new SP();

		try {
			String userCode = orderSP.getAsString("SENDER");
			String senderUserType = orderSP.getAsString("SENDER_TYPE");
			String messageType = orderSP.getAsString("TYPE");
			String messagePurpose = orderSP.getAsString("PURPOSE");
			String reqMbrId = orderSP.getAsString("PROMO_UYE");
			String isin = orderSP.getAsString("PROMO_ISIN");
			boolean isFromCSV = orderSP.existsKey("FROM_CSV");
			
			// ---------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// ---------------------------------
			SP memberSP = PonUtil.call_ACCOUNT_VALIDATE_MEMBER(reqMbrId, senderUserType, messageType, messagePurpose, "S", KSPConstants.MICS_XIST);
			String reqMbrIdOid = memberSP.getAsString("MBR_OID");

			SP privilage = new SP();
			privilage.put("USER_CODE", userCode);
			privilage.put("MSG_TYPE", messageType);
			privilage.put("MSG_PURPOSE", messagePurpose);
			privilage.put("MBR_ID", reqMbrId);

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			
			// ---------------------------------
			// OR40 Isin geçerlilik kontrolleri
			// ---------------------------------
			SP isinMicSP = PonUtil.validateISIN(isin, KSPConstants.MICS_XIST, senderUserType, messageType, messagePurpose);
			String isinMicOid = isinMicSP.getAsString("ISIN_MIC_OID");

			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("MEMBER_ID", reqMbrId);
			accSP.put("ACC_NO", orderSP.getAsString("PROMO_HESAP"));
			accSP = ServiceExecuter.execute(accSP);

			String reqCsdAccIdOid = accSP.getAsString("ACC_OID");

			// İlgili referansa ait promosyon ayrıntısı
			SP promoDefSP = PonUtil.getPromotionDefs(orderSP.getAsString("PROMO_REF"), orderSP.getAsString("PROMO_TYPE"));
			if(!isinMicOid.equals(promoDefSP.getAsString("ISIN_MIC_OID")))
				throw new KSPException(ErrorConstants.HA72_errorCode, "Promosyona ait kıymet olan ile işlem yapılmalıdır.");
			
			Session session = HibernateUtil.getSession();

			PromotionRequest relPromoRequest;
			if (isFromCSV) {
				String invOid = "";
				SP invSP = new SP();
				invSP.put("MEMBER_ID", reqMbrId);
				invSP.put("ACC_NO", orderSP.getAsString("PROMO_HESAP"));
				invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
				invSP = ServiceExecuter.execute(invSP);
				
				boolean isRegNoExist = false;
				for (int i = 0; i < invSP.getSize("LIST"); i++) {
					String tempRegNo = invSP.getAsString("LIST", i, "REG_NO");
					if (StringUtils.equals(orderSP.getAsString("PROMO_SICIL"), tempRegNo)) {
						invOid = invSP.getAsString("LIST", i, "INV_OID");
						isRegNoExist = true;
					}
				}

				if (!isRegNoExist)
					throw new KSPException(ErrorConstants.HA02_errorCode);

				// İlgili referansa ait promosyon kullanacak kişi ayrıntısı
				SP promoRuOwnerSP = PonUtil.getPromotionRuOwner(orderSP.getAsString("PROMO_REF"), invOid);
				relPromoRequest = getPromotionRequest(orderSP.getAsString("PROMO_TYPE"), reqMbrIdOid, reqCsdAccIdOid, promoRuOwnerSP.getAsString("PROMO_OWNER_OID"));

				BigDecimal requestAmount = orderSP.get("PROMO_TALEP").toBigDecimal();
				if (requestAmount.compareTo(BigDecimal.ZERO) > 0 && relPromoRequest != null && requestAmount.compareTo(relPromoRequest.getRequestAmount()) != 0)
					throw new KSPException(ErrorConstants.HA68_errorCode, "Ekleme işlemindeki adet ile silme işlemindeki adetler eşit olmalıdır");
			}
			else
				relPromoRequest = session.get(PromotionRequest.class, orderSP.getAsString("PROMO_REQ_OID"));
			
			if (relPromoRequest == null)
				throw new KSPException(ErrorConstants.HA71_errorCode, "Girilen kriterlere ait promosyon talebi bulunamadı.");

			// ----------------------------------------------------------------------------------------------------------------------
			// HA08 Promosyon talepleri listesinde onaylı talep olmalıdır.
			// ----------------------------------------------------------------------------------------------------------------------
			if (!PonConstants.OP_STAT_CONFIRM.equals(relPromoRequest.getOpStat()))
				throw new KSPException(ErrorConstants.HA08_errorCode);

			// --------------------------------------------------------------------------------------------------------------------------------------------------
			// HA06 Güncel Tarih, promosyon bilgileri listesinde ilgili
			// promosyon ref bilgisine ait tanımlı olan kaydın talep toplama
			// tarih aralığında olmalıdır.
			// BONUS icin bu kontrolun yapilmamasi istenmistir (MKS3-117)
			// ---------------------------------------------------------------------------------------------------------------------------------------------------
			if (!orderSP.getAsString("PROMO_TYPE").equals(PonConstants.PROMOTION_TYPE_BONUS) && !promoDefSP.get("IS_DATE_INTERVAL").toBoolean())
				throw new KSPException(ErrorConstants.HA06_errorCode);

			// Yeni promosyon kaydı olustur
			PromotionRequest promoRequest = new PromotionRequest();
			promoRequest.setEntryMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			promoRequest.setOpStat(PonConstants.OP_STAT_NEW);
			promoRequest.setPromoRuOwner(relPromoRequest.getPromoRuOwner());
			promoRequest.setPromotionType(orderSP.getAsString("PROMO_TYPE"));
			promoRequest.setReqCsdAccIdOid(reqCsdAccIdOid);
			promoRequest.setReqMbrIdOid(reqMbrIdOid);
			promoRequest.setRequestAmount(orderSP.get("PROMO_TALEP").toBigDecimal());
			promoRequest.setRequestType(PonConstants.PROMOTION_REQUEST_TYPE_DELETE);
			promoRequest.setRelatedPromoReqOid(relPromoRequest.getObjid());

			session.save(promoRequest);
			session.flush();

			spOut.put("PROMO_REQ_OID", promoRequest.getObjid());
			
			boolean isSentNotif = false;
			if (isFromCSV && PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, messageType, PonConstants.PURPOSE_CONFIRM_DELETE_PROMO_REQUEST,
			        reqMbrId,
			        reqMbrIdOid,
			        false).existsKey("AUTH_ID_OID")) {

				SP confirmSP = new SP(orderSP);
				try {
					confirmSP.put("PROCESS", PonConstants.PROMO_AURORA_BUTTON_CONFIRM_DELETE);
					confirmSP.put("PROMO_REQ_OID", promoRequest.getObjid());
					confirmSP.put("CSV_NOTIF", "true");
					confirmSP.setServiceName(MksServiceEnum.CONFIRM_CANCEL_PROMO_REQUEST);
					ServiceExecuter.execute(confirmSP);

					PonUtil.call_NOTIFICATION(orderSP, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.", true);
					isSentNotif = true;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.FATAL, "CONFIRM_NEW_PROMO_REQUEST: Otomatik onay isleminde hata olustu. (Silme) \n SP : " + confirmSP.convertSPToXml(), e);
				}
			}

			if(!isSentNotif)
				PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	private static PromotionRequest getPromotionRequest(String promoType, String reqMbrIdOid, String reqCsdAccIdOid, String promoRuOwnerOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pr from PromotionRequest pr ");
			queryBuilder.append(" where pr.promotionType = :promoType ");
			queryBuilder.append("   and pr.reqMbrIdOid   = :reqMbrIdOid ");
			queryBuilder.append("   and pr.reqCsdAccIdOid= :reqCsdAccIdOid ");
			queryBuilder.append("   and pr.opStat 		 = :opStat ");
			queryBuilder.append("   and pr.requestType 	 = :requestType ");
			queryBuilder.append("   and pr.promoRuOwner.objid = :promoRuOwnerOid ");
				
			Query<PromotionRequest> query = session.createQuery(queryBuilder.toString());
			query.setParameter("promoType", promoType);
			query.setParameter("reqMbrIdOid", reqMbrIdOid);
			query.setParameter("reqCsdAccIdOid", reqCsdAccIdOid);
			query.setParameter("promoRuOwnerOid", promoRuOwnerOid);
			query.setParameter("opStat", PonConstants.OP_STAT_CONFIRM);
			query.setParameter("requestType", PonConstants.PROMOTION_REQUEST_TYPE_NORMAL);

			List<PromotionRequest> promotionRequestList = query.list();
			if (promotionRequestList.isEmpty())
				throw new KSPException(ErrorConstants.HA71_errorCode, "Girilen kriterlere ait promosyon talebi bulunamadı.");

			return promotionRequestList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

}