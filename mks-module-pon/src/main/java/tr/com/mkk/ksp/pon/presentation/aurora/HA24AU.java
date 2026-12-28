package tr.com.mkk.ksp.pon.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionRuOwner;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Promosyon talep giriş / silme HA24 ekranını karşılayan sınıf.
 * 
 * @author merden
 */
public class HA24AU extends AuroraScreenUI {
	/**
	 * Ekran tarafından promosyon giriş ve silme işlevlerini karşılayan servis
	 * 
	 * AURORA Servis : MKK_HA24AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA24AU_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA24AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;
		MksServiceEnum serviceNameConfirm = MksServiceEnum.CONFIRM_CANCEL_PROMO_REQUEST;

		try {
			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_NEW)) {
				purpose = PonConstants.PURPOSE_NEW_PROMO_REQUEST;
				serviceName = MksServiceEnum.NEW_PROMO_REQUEST;
			}
			else if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_DELETE)) {
				purpose = PonConstants.PURPOSE_DELETE_PROMO_REQUEST;
				serviceName = MksServiceEnum.DELETE_PROMO_REQUEST;
			}

			SP spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
			SP promoSPOut;

			if (purpose.equals(PonConstants.PURPOSE_NEW_PROMO_REQUEST)) {
				SP promoSP = new SP();

				try {
					spout.put("PROMO_REF", inBag.get("PROMO_REF").toString());
					spout.put("PROMO_ISIN", inBag.get("PROMO_ISIN").toString());
					spout.put("PROMO_UYE", inBag.get("PROMO_UYE").toString());
					spout.put("PROMO_HESAP", inBag.get("PROMO_HESAP").toString());
					spout.put("PROMO_TYPE", inBag.get("PROMO_TYPE").toString());
					spout.put("PROMO_SICIL", inBag.get("PROMO_SICIL").toString());
					spout.put("PROMO_TALEP", inBag.get("PROMO_TALEP").toString());
					spout.put("PROMO_MAX_TALEP", inBag.get("PROMO_MAX_TALEP").toString());

					promoSP.putAll(spout);
					promoSP.put("ORDER_INDEX", orderIndex);
					promoSP.setServiceName(serviceName);
					promoSPOut = ServiceExecuter.execute(promoSP);

					// Auto confirm
					if (inBag.get("IS_AUTO_CONFIRM").toBoolean()) {
						try {
							promoSP.put("PROCESS", PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW);
							promoSP.put("PROMO_REQ_OID", promoSPOut.getAsString("PROMO_REQ_OID"));
							promoSP.setServiceName(serviceNameConfirm);
							ServiceExecuter.execute(promoSP);
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, "CONFIRM_NEW_PROMO_REQUEST: Otomatik onay isleminde hata olustu.");
						}
					}

					orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
				}
			}
			else if (purpose.equals(PonConstants.PURPOSE_DELETE_PROMO_REQUEST)) {
				int tableSize = inBag.getSize(PonConstants.PROMO_AURORA_TABLE);
				boolean selected = false;
				for (int i = 0; i < tableSize; i++) {
					if (inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "Check").toString().equals("1")) {
						selected = true;
						break;
					}
					else
						continue;
				}
				if (!selected)
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

				for (int i = 0; i < tableSize; i++) {
					if (inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "Check").toString().equals("1")) {
						SP promoSP = new SP();

						try {
							spout.put("PROMO_REF", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_REF").toString());
							spout.put("PROMO_ISIN", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_ISIN").toString());
							spout.put("PROMO_UYE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_UYE").toString());
							spout.put("PROMO_HESAP", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_HESAP").toString());
							spout.put("PROMO_TYPE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_TYPE").toString());
							spout.put("PROMO_SICIL", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_SICIL").toString());
							spout.put("PROMO_TALEP", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_TALEP").toString());
							spout.put("PROMO_REQ_OID", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_REQ_OID").toString());

							promoSP.putAll(spout);
							promoSP.put("ORDER_INDEX", orderIndex);
							promoSP.setServiceName(serviceName);
							promoSPOut = ServiceExecuter.execute(promoSP);

							// Auto confirm
							if (inBag.get("IS_AUTO_CONFIRM").toBoolean()) {
								try {
									promoSP.put("PROCESS", PonConstants.PROMO_AURORA_BUTTON_CONFIRM_DELETE);
									promoSP.put("PROMO_REQ_OID", promoSPOut.getAsString("PROMO_REQ_OID"));
									promoSP.setServiceName(serviceNameConfirm);
									ServiceExecuter.execute(promoSP);
								}
								catch (Exception e) {
									MkkLogger.log(MkkLevel.WARN, "CONFIRM_DELETE_PROMO_REQUEST: Otomatik onay isleminde hata olustu.");
								}
							}

							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
						}
						catch (KSPException e) {
							MkkLogger.log(MkkLevel.WARN, e);
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
						}
					}
				}
			}

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID"), true));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Verilen promasyon referansına göre ramainder, promasyon tipini döner
	 * 
	 * AURORA Servis : MKK_HA24AU_GET_PROMO_REMAINDER
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA24AU_GET_PROMO_REMAINDER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA24AU_GET_PROMO_REMAINDER)
 public static CSBag getPromoRemainder(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			if (StringUtils.isBlank(inBag.get("PROMO_REF").toString()) || StringUtils.isBlank(inBag.get("REG_NO").toString())) {
				outBag.put("PROMO_REMAINDER", "0");
				outBag.put("PROMO_AMOUNT", "0");
				return outBag;
			}

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select pro from PromotionRuOwner pro where pro.promotionReference =:promotionReference and pro.registryOid =:registryNoOid");
			query.setParameter("promotionReference", inBag.get("PROMO_REF").toString());
			query.setParameter("registryNoOid", PonUtil.getInvestorByRegNo(inBag.get("REG_NO").toString(), KSPConstants.HEPSI).getAsString("INV_OID"));

			if (query.iterate().hasNext()) {
				PromotionRuOwner proEntry = (PromotionRuOwner) query.iterate().next();
				outBag.put("PROMO_REMAINDER", proEntry.getRemainder().toString());
				outBag.put("PROMO_AMOUNT", proEntry.getAmount().toString());
			}
			else {
				outBag.put("PROMO_REMAINDER", "0");
				outBag.put("PROMO_AMOUNT", "0");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * PROMOTION_REQUESTS tablosundaki ilgili kayıtları liste halinde dönen servis
	 * 
	 * AURORA Servis : MKK_GET_PROMO_REQUEST_LIST
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_PROMO_REQUEST_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_PROMO_REQUEST_LIST)
 public static CSBag getPromoRequestList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP accSP = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select pr.promoRuOwner.promotionReference, im.isin.isin, aim.memberByMbrIdOid.mbrId, aim.mbrAccNo,");
			strBuffer.append("		 pr.promotionType,pr.requestAmount, pr.objid, pr.promoRuOwner.registryOid");
			strBuffer.append("  from PromotionRequest pr, IsinsMic im, AccsInMbr aim ");
			strBuffer.append(" where pr.requestType = :requestType ");
			strBuffer.append("   and pr.opStat = :opStat ");
			strBuffer.append("   and pr.promoRuOwner.isinMicOid = im.objid ");
			strBuffer.append("   and aim.memberByMbrIdOid.objid = pr.reqMbrIdOid ");
			strBuffer.append("   and aim.account.objid = pr.reqCsdAccIdOid ");

			if (inBag.existsBagKey("PROMO_REQ_MBR_ID") && !"".equals(inBag.get("PROMO_REQ_MBR_ID").toString())) {
				strBuffer.append("and aim.memberByMbrIdOid.mbrId = :reqMbrIdOid  ");
			}
			if (inBag.existsBagKey("PROMO_REQ_ACC_NO") && !"".equals(inBag.get("PROMO_REQ_ACC_NO").toString())) {
				strBuffer.append("and aim.mbrAccNo = :mbrAccNo ");
			}

			if (StringUtils.equals(PonConstants.OP_STAT_CONFIRM, inBag.get("OP_STAT").toString())) {
				strBuffer.append("and pr.approvalMsgIdOid is not null ");
				strBuffer.append("and not exists (from PromotionRequest relpr where relpr.relatedPromoReqOid = pr.objid) ");
			}

			Query<?> query = session.createQuery(strBuffer.toString());
			query.setParameter("requestType", inBag.get("REQUEST_TYPE").toString());
			query.setParameter("opStat", inBag.get("OP_STAT").toString());

			if (inBag.existsBagKey("PROMO_REQ_MBR_ID") && !"".equals(inBag.get("PROMO_REQ_MBR_ID").toString())) {
				query.setParameter("reqMbrIdOid", inBag.get("PROMO_REQ_MBR_ID").toString());
			}
			if (inBag.existsBagKey("PROMO_REQ_ACC_NO") && !"".equals(inBag.get("PROMO_REQ_ACC_NO").toString())) {
				query.setParameter("mbrAccNo", inBag.get("PROMO_REQ_ACC_NO").toString());
			}

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] prEntry = (Object[]) list.get(i);

				outBag.put("LIST", i, "PROMO_REF", prEntry[0].toString());
				outBag.put("LIST", i, "PROMO_ISIN", prEntry[1].toString());
				outBag.put("LIST", i, "PROMO_UYE", prEntry[2].toString());
				outBag.put("LIST", i, "PROMO_HESAP", prEntry[3].toString());
				outBag.put("LIST", i, "PROMO_TYPE", prEntry[4].toString());
				outBag.put("LIST", i, "PROMO_TALEP", prEntry[5].toString());

				accSP.put("OID", prEntry[7].toString());
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
				accSP = ServiceExecuter.execute(accSP);
				outBag.put("LIST", i, "PROMO_SICIL", accSP.getAsStringNotFound("REG_NO"));
				outBag.put("LIST", i, "PROMO_REQ_OID", prEntry[6].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}
}