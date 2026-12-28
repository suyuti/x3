package tr.com.mkk.ksp.pon.presentation.aurora;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * HA10 İhraç Talebi Giriş İşleminin gerçekleştirildiği sınıf.
 * 
 * @author aaytar
 * @author merden
 */
public class HA10AU extends AuroraScreenUI {

	private static final String GP_HA10_PUBOFF_PON_TYPES_PREFIX = "HA10_PUBOFF_PON_TYPES_";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA10AU_GET_CANCEL_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA10AU_GET_CANCEL_LIST)
 public static CSBag getCancelList(CSBag inBag) throws CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pon.publicOfferReferenceNumber, mb.mbrId, im.isin.isin, im.mic.mic, sad.addDefCode, pon.publicOfferAmount, pon.processDate, pon.stateCode, ");
			queryBuilder.append("       pon.opType, pon.explanation, pon.boardPrice, pon.paidPrice, pon.currDate ");
			queryBuilder.append("  from PublicOfferNotification as pon,Member as mb,IsinsMic as im,SecAdditionalDef as sad ");
			queryBuilder.append(" where pon.issuerMbrCodeOid=mb.objid ");
			queryBuilder.append("   and mb.mbrId like :issuerMbrCode ");
			queryBuilder.append("   and pon.isinMicOid=im.objid ");
			queryBuilder.append("   and pon.addDefCodeOid=sad.objid ");
			queryBuilder.append("   and pon.stateCode = 'RG'");
			queryBuilder.append(" order by pon.publicOfferReferenceNumber");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("issuerMbrCode", inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString() + "%");

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				bag.put("LIST", i, PonConstants.PON_OFFER_REFERENCE_NUMBER, row[0].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE, row[1].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN, row[2].toString());
				bag.put("LIST", i, PonConstants.PON_MIC, row[3].toString());
				bag.put("LIST", i, PonConstants.PON_ADDITIONAL_DEF_CODE, row[4].toString());
				bag.put("LIST", i, PonConstants.PON_OFFER_AMOUNT, row[5].toString());
				bag.put("LIST", i, PonConstants.PON_PROCESS_DATE, row[6].toString());
				bag.put("LIST", i, PonConstants.PON_STATE_CODE, row[7].toString());

				if (row[8] == null)
					bag.put("LIST", i, PonConstants.PON_OP_TYPE, "");
				else
					bag.put("LIST", i, PonConstants.PON_OP_TYPE, row[8].toString());
				if (row[9] == null)
					bag.put("LIST", i, PonConstants.PON_EXPLANATION, "");
				else
					bag.put("LIST", i, PonConstants.PON_EXPLANATION, row[9].toString());
				if (row[10] != null)
					bag.put("LIST", i, PonConstants.PON_BOARD_PRICE, row[10].toString());
				else
					bag.put("LIST", i, PonConstants.PON_BOARD_PRICE, "0");
				if (row[11] != null)
					bag.put("LIST", i, PonConstants.PON_PAID_BOARD_PRICE, row[11].toString());
				else
					bag.put("LIST", i, PonConstants.PON_PAID_BOARD_PRICE, "0");

				if (row[12] != null)
					bag.put("LIST", i, PonConstants.PON_CURR_DATE, MKKDateTimeUtil.formatAsMKKDate((Date) (row[12])));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bag;
	}

	/**
	 * İhraçcı üye tarafından giriş işlevini karşılayan service İlk halka arz işlemi için kullanılıyor..
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA10AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		String orderNo = "1";
		SP secSp = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			if (inBag.existsBagKey("KURUL_UCRETI_HESAPLA")) {
				SP boardPrice = PonUtil.calculateBoardPrice(new SP().put(PonConstants.PON_ISIN, inBag.get(PonConstants.PON_ISIN).toString())
						.put(PonConstants.PON_OFFER_AMOUNT, inBag.get("GIRILEN_ADET").toBigDecimal()));

				if (boardPrice.existsKey("KURUL_UCRETI"))
					outBag.put("KURUL_UCRETI", boardPrice.getAsString("KURUL_UCRETI"));
				else
					outBag.put("KURUL_UCRETI", "0");

				return outBag;
			}

			String button = inBag.get(PonConstants.PON_AURORA_BUTTON).toString();
			String purpose = PonUtil.find_PURPOSE_FOR_PON(button);

			if (purpose.equals(PonConstants.PURPOSE_UPDATE_PON) || purpose.equals(PonConstants.PURPOSE_NEW_PON)) {
				String gpSecClasses = CacheUtil.getGeneralParamByKeyCode(PonConstants.GP_HA10_PUBOFF_SEC_CLASSES, "HS,VR,OST,VDK").getKeyValue();
				String secClassCodes[] = gpSecClasses.trim().split(",");
				String isin = inBag.get(PonConstants.PON_ISIN).toString();

				secSp = new SP();
				secSp.put("ISIN", isin);
				secSp = secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				String secClassCode = ServiceExecuter.execute(secSp).getAsString("SEC_CLASS_CODE");
				String ponType = "";
				boolean codeExist = false;
				SP isinSP = new SP();
				isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSP.put("ISIN", isin);
				isinSP = ServiceExecuter.execute(isinSP);
				Isin i = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
				if (PonUtil.existInSecTypes(i.getDetClassCode())
						&& inBag.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) == 0
						&& StringUtils.equals(PonConstants.YURT_ICI, i.getSalePlace())) {
					ExceptionHandler.throwCSException("H213: OST kıymet sınıfları için Kurul ücreti alanı dolu olmalıdır.");
				}
				for (int s = 0; s < secClassCodes.length; s++) {
					if (StringUtils.equals(secClassCode, secClassCodes[s])) {
						ponType = CacheUtil.getGeneralParamByKeyCode(GP_HA10_PUBOFF_PON_TYPES_PREFIX + secClassCodes[s], "").getKeyValue();
						if (!StringUtils.contains(ponType, inBag.get(PonConstants.PON_OP_TYPE).toString())
								|| (inBag.get(PonConstants.PON_OP_TYPE).toString()).equals("")) {
							String params[] = new String[] { "", "" };
							params[0] = secClassCode;

							if (PonConstants.PON_KAYDI_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_KAYDI_IHRAC_TEXT;
							else if (PonConstants.PON_TAHSISLI_KAYDI_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_TAHSISLI_KAYDI_IHRAC_TEXT;
							else if (PonConstants.PON_BIRLESME_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_BIRLESME_IHRAC_TEXT;
							else if (PonConstants.PON_BOLUNME_IHRAC.equals(ponType))
								params[1] = PonConstants.PON_BOLUNME_IHRAC_TEXT;

							throw new KSPException(ErrorConstants.HA14_errorCode, "Kıymet Sınıfı {0} ise İhraç Türü {1} seçilmelidir.", params);
						}
						codeExist = true;
					}
				}
				if (!codeExist) {
					ExceptionHandler.throwCSException("Uyarı: İşlem yapılan ISIN: " + inBag.get(PonConstants.PON_ISIN).toString() + " için kıymet sınıfları " + gpSecClasses + " olmalıdır!");
				}
			}

			if (purpose.equals(PonConstants.PURPOSE_CONFIRM_PON) || purpose.equals(PonConstants.PURPOSE_CANCEL_PON)) {
				if (inBag.existsBagKey(PonConstants.PON_AURORA_TABLE)) {
					boolean kayit_var_mi = false;
					String isinCode = "";
					for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
						isinCode = inBag.get(PonConstants.PON_AURORA_TABLE, i, 3).toString();
						if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")
								&& (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 6).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
							kayit_var_mi = true;
							SP isinSP = new SP();
							isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
							isinSP.put("ISIN", isinCode);
							isinSP = ServiceExecuter.execute(isinSP);
							Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
							if (PonUtil.existInSecTypes(isin.getDetClassCode())) {
								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 11).toBigDecimal().compareTo(new BigDecimal(0)) == 0
										&& StringUtils.equals(PonConstants.YURT_ICI, isin.getSalePlace()))
									throw new KSPException(ErrorConstants.H213_errorCode, "Kurul Ücreti değeri girilmelidir. ");
							}
							i = inBag.getSize(PonConstants.PON_AURORA_TABLE);
						}
					}
					if (!kayit_var_mi) {
						ExceptionHandler.throwCSException("Gönderilen tabloda kayıt seçilmemiştir. ");
					}
				}
				else {
					ExceptionHandler.throwCSException("Gönderilen tabloda kayıt yok");
				}
			}
			SP spout = new SP();
			int orderIndex = 1;

			if (purpose.equals(PonConstants.PURPOSE_UPDATE_PON)) {
				String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
				spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose, senderMember);
				spout.put("SENDER_MEMBER", senderMember);

				SP pon = new SP();
				pon.putAll(spout);
				pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
				pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
				pon.put(PonConstants.PON_ADDITIONAL_DEF_CODE, inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString());
				pon.put(PonConstants.PON_ISIN, inBag.get(PonConstants.PON_ISIN).toString());
				pon.put(PonConstants.PON_MIC, inBag.get(PonConstants.PON_MIC).toString());
				pon.put(PonConstants.PON_OFFER_AMOUNT, inBag.get(PonConstants.PON_OFFER_AMOUNT).toString());
				pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString());
				pon.put(PonConstants.PON_PROCESS_DATE, inBag.get(PonConstants.PON_PROCESS_DATE).toString());
				pon.put(PonConstants.PON_EXPLANATION, inBag.get(PonConstants.PON_EXPLANATION).toString());
				pon.put(PonConstants.PON_BOARD_PRICE, inBag.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
				pon.put(PonConstants.PON_CURR_DATE, inBag.get(PonConstants.PON_CURR_DATE).toString());
				pon.put(PonConstants.PON_OP_TYPE, inBag.get(PonConstants.PON_OP_TYPE).toString());
				pon.setServiceName(MksServiceEnum.PON_UPDATE);
				ServiceExecuter.execute(pon);

				orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "OFFER_REFERENCE_NUMBER", inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString());
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");

				SP privilage = new SP();
				privilage.put("USER_CODE", pon.getAsString("SENDER"));
				privilage.put("MSG_TYPE", pon.getAsString("TYPE"));
				privilage.put("MSG_PURPOSE", PonConstants.PURPOSE_CONFIRM_PON);

				if (spout.getAsString("SENDER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
					if (pon.getAsString("SENDER_MEMBER").equals(pon.getAsString("RECEIVER")))
						privilage.put("MBR_ID", pon.getAsString("RECEIVER"));
					else
						privilage.put("MBR_ID", pon.getAsString("SENDER_MEMBER"));
				}
				else
					privilage.put("MBR_ID", pon.getAsString("SENDER_MEMBER"));

				boolean hasPrivilege = false;
				try {
					PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
					hasPrivilege = true;
				}
				catch (Exception e2) {
					MkkLogger.log(MkkLevel.INFO, "Halka Arz islemini devam ettirmeye yetkisi yoktur!!!", e2);
				}

				if (hasPrivilege) {
					pon.remove("MSG_FUNCTION_OID");
					pon.put("PURPOSE", PonConstants.PURPOSE_CONFIRM_PON);
					PonUtil.call_SERVICE_PON_FOR_WS(pon,
							orderNo,
							inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString(),
							orderNo,
							"",
							MksServiceEnum.PON_CONFIRMATION,
							PonConstants.CHECK_FLAG_IS_FALSE);

					outBag.put("ERROR", "OK");
				}
			}

			if (purpose.equals(PonConstants.PURPOSE_DELETE_PON)) {
				spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
				String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
				spout.put("SENDER_MEMBER", senderMember);
				SP pon = new SP();
				try {
					pon.putAll(spout);
					pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
					pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
					pon.put(PonConstants.PON_MIC, inBag.get(PonConstants.PON_MIC).toString());
					pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString());
					pon.put(PonConstants.PON_EXPLANATION, inBag.get(PonConstants.PON_EXPLANATION).toString());
					pon.setServiceName(MksServiceEnum.PON_DELETE);
					ServiceExecuter.executeInNewTx(pon);

					orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
				}
				catch (KSPException e) {
					orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
					orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
					orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
					orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());

					makeNotification(pon, e, String.valueOf(orderIndex), true);
				}
			}
			else if (purpose.equals(PonConstants.PURPOSE_NEW_PON)) {
				spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
				String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
				spout.put("SENDER_MEMBER", senderMember);
				SP pon = new SP();
				pon.putAll(spout);
				String newReferenceNumber = PonUtil.createNewReferenceNumber();
				pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
				pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
				pon.put(PonConstants.PON_ADDITIONAL_DEF_CODE, inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString());
				pon.put(PonConstants.PON_ISIN, inBag.get(PonConstants.PON_ISIN).toString());
				pon.put(PonConstants.PON_MIC, inBag.get(PonConstants.PON_MIC).toString());
				pon.put(PonConstants.PON_OFFER_AMOUNT, inBag.get(PonConstants.PON_OFFER_AMOUNT).toString());
				pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, newReferenceNumber);
				pon.put(PonConstants.PON_PROCESS_DATE, inBag.get(PonConstants.PON_PROCESS_DATE).toString());
				pon.put(PonConstants.PON_BOARD_PRICE, inBag.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());
				pon.put(PonConstants.PON_CURR_DATE, inBag.get(PonConstants.PON_CURR_DATE).toString());
				pon.put(PonConstants.PON_OP_TYPE, inBag.get(PonConstants.PON_OP_TYPE).toString());
				pon.setServiceName(MksServiceEnum.PON_NEW_ENTRY);
				ServiceExecuter.execute(pon);

				orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "OFFER_REFERENCE_NUMBER", newReferenceNumber);
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
				SP privilage = new SP();
				privilage.put("USER_CODE", pon.getAsString("SENDER"));
				privilage.put("MSG_TYPE", pon.getAsString("TYPE"));
				privilage.put("MSG_PURPOSE", PonConstants.PURPOSE_CONFIRM_PON);
				if (spout.getAsString("SENDER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
					if (pon.getAsString("SENDER_MEMBER").equals(pon.getAsString("RECEIVER")))
						privilage.put("MBR_ID", pon.getAsString("RECEIVER"));
					else
						privilage.put("MBR_ID", pon.getAsString("SENDER_MEMBER"));
				}
				else
					privilage.put("MBR_ID", pon.getAsString("SENDER_MEMBER"));

				boolean hasPrivilege = false;
				try {
					PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
					hasPrivilege = true;
				}
				catch (Exception e2) {
					MkkLogger.log(MkkLevel.INFO, "Halka Arz islemini devam ettirmeye yetkisi yoktur!!!", e2);
				}

				if (hasPrivilege) {
					pon.remove("MSG_FUNCTION_OID");
					pon.put("PURPOSE", PonConstants.PURPOSE_CONFIRM_PON);
					PonUtil.call_SERVICE_PON_FOR_WS(pon,
							orderNo,
							newReferenceNumber,
							orderNo,
							"",
							MksServiceEnum.PON_CONFIRMATION,
							PonConstants.CHECK_FLAG_IS_FALSE);
					outBag.put("ERROR", "OK");
				}
			}

			if (purpose.equals(PonConstants.PURPOSE_CONFIRM_PON)) {
				int typeCount = inBag.getSize(PonConstants.PON_AURORA_TABLE);
				boolean selected = false;
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")) {
						selected = true;
						break;
					}
					else
						continue;
				}
				if (!selected)
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

				spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
				String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
				spout.put("SENDER_MEMBER", senderMember);

				for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")
							&& (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 6).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
						SP pon = new SP();
						try {
							pon.putAll(spout);
							pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
							pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_AURORA_TABLE, i, 1).toString());
							pon.put(PonConstants.PON_EXPLANATION, inBag.get(PonConstants.PON_AURORA_TABLE, i, 10).toString());
							pon.put(PonConstants.PON_BOARD_PRICE, inBag.get(PonConstants.PON_AURORA_TABLE, i, 11).toString());
							pon.put(PonConstants.PON_MIC, inBag.get(PonConstants.PON_AURORA_TABLE, i, 4).toString());
							pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
							pon.put(PonConstants.PON_ISIN, inBag.get(PonConstants.PON_AURORA_TABLE, i, 3).toString());
							pon.put(PonConstants.PON_OFFER_AMOUNT, inBag.get(PonConstants.PON_AURORA_TABLE, i, 6).toString());
							pon.put(PonConstants.PON_ADDITIONAL_DEF_CODE, inBag.get(PonConstants.PON_AURORA_TABLE, i, 5).toString());
							pon.put(PonConstants.PON_PROCESS_DATE, inBag.get(PonConstants.PON_AURORA_TABLE, i, 7).toString());
							pon.put(PonConstants.PON_CURR_DATE, inBag.get(PonConstants.PON_AURORA_TABLE, i, 12).toString());
							pon.setServiceName(MksServiceEnum.PON_CONFIRMATION);
							ServiceExecuter.executeInNewTx(pon);

							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
							orderIndex++;
						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
							orderIndex++;

							makeNotification(pon, e, String.valueOf(orderIndex), true);
						}
					}
				}
			}
			else if (purpose.equals(PonConstants.PURPOSE_CANCEL_PON)) {
				int typeCount = inBag.getSize(PonConstants.PON_AURORA_TABLE);
				boolean selected = false;
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")) {
						selected = true;
						break;
					}
					else
						continue;
				}
				if (!selected)
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

				spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
				String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
				spout.put("SENDER_MEMBER", senderMember);

				for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")
							&& (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 6).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
						SP pon = new SP();
						try {
							pon.putAll(spout);

							pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
							pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_AURORA_TABLE, i, 1).toString());
							pon.put(PonConstants.PON_EXPLANATION, inBag.get(PonConstants.PON_AURORA_TABLE, i, 10).toString());
							pon.put(PonConstants.PON_MIC, inBag.get(PonConstants.PON_AURORA_TABLE, i, 4).toString());
							pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
							pon.setServiceName(MksServiceEnum.PON_CANCEL);
							ServiceExecuter.executeInNewTx(pon);

							orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
							orderIndex++;
						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
							orderIndex++;

							makeNotification(pon, e, String.valueOf(orderIndex), true);
						}
					}
				}
			}

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID")));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}


	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA10AU_PROCESS_SPK)
 public static CSBag processSPK(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		SP pon = new SP();
		String purpose = "";
		MksServiceEnum serviceName = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String button = inBag.get(PonConstants.PON_AURORA_BUTTON).toString();
			String ponState = inBag.get("PON_STATE").toString();
			if (StringUtils.equals(button, PonConstants.PON_AURORA_BUTTON_STATE_ACCEPT)
					&& StringUtils.equals(ponState, KSPConstants.OP_STAT_IPTAL_ONAY)) {
				purpose = PonConstants.PURPOSE_SPK_FIRST_ACCEPT_PON;
				serviceName = MksServiceEnum.SPK_FIRST_ACCEPT_PON;
			}
			else if (StringUtils.equals(button, PonConstants.PON_AURORA_BUTTON_STATE_REFUSE)
					&& StringUtils.equals(ponState, KSPConstants.OP_STAT_IPTAL_ONAY)) {
				purpose = PonConstants.PURPOSE_SPK_FIRST_REFUSE_PON;
				serviceName = MksServiceEnum.SPK_FIRST_REFUSE_PON;
			}
			else if (StringUtils.equals(button, PonConstants.PON_AURORA_BUTTON_STATE_ACCEPT)
					&& StringUtils.equals(ponState, KSPConstants.ORDER_STATUE_SGK_FIRST_ACCEPT)) {
				purpose = PonConstants.PURPOSE_SPK_ACCEPT_PON;
				serviceName = MksServiceEnum.SPK_PON_ACCEPT;
			}
			else if (StringUtils.equals(button, PonConstants.PON_AURORA_BUTTON_STATE_REFUSE)
					&& StringUtils.equals(ponState, KSPConstants.ORDER_STATUE_SGK_FIRST_ACCEPT)) {
				purpose = PonConstants.PURPOSE_SPK_REFUSE_PON;
				serviceName = MksServiceEnum.SPK_PON_REFUSE;
			}
			int orderIndex = 1;
			SP spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
			String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
			spout.put("SENDER_MEMBER", senderMember);
			pon.putAll(spout);
			if (inBag.existsBagKey(PonConstants.PON_AURORA_TABLE)) {
				boolean kayit_var_mi = false;
				for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, "Choose").toString().equals("1") && (!(inBag
							.get(PonConstants.PON_AURORA_TABLE, i, "PON_OFFER_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
						kayit_var_mi = true;
						SP isinSP = new SP();
						isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
						isinSP.put("ISIN", inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_ISIN").toString());
						isinSP = ServiceExecuter.execute(isinSP);
						Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
						if (PonUtil.existInSecTypes(isin.getDetClassCode()) && StringUtils.equals(isin.getSalePlace(), PonConstants.YURT_ICI)) {
							if (purpose.equals(PonConstants.PURPOSE_ACCEPT_PON) || purpose.equals(PonConstants.PURPOSE_FIRST_ACCEPT_PON)) {
								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_BOARD_PRICE").toBigDecimal().compareTo(new BigDecimal(0)) == 0)
									throw new KSPException(ErrorConstants.H224_errorCode, "Kurul Ücreti değeri girilmelidir. ");
								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_PAID_BOARD_PRICE").toBigDecimal()
										.compareTo(inBag.get(PonConstants.PON_AURORA_TABLE, i, 11).toBigDecimal()) < 0)
									throw new KSPException(ErrorConstants.H224_errorCode, "Ödenen Kurul Ücreti>= Kurul Ücreti olmalıdır. ");
								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, "13").toBigDecimal().compareTo(new BigDecimal(0)) == 0
										&& null == inBag.get(PonConstants.PON_AURORA_TABLE, i, "14"))
									throw new KSPException(ErrorConstants.H227_errorCode,
											"OST kıymet sınıfı için Dekont Tarihi ve Dekont Tutarı dolu olmalı, değil ise boş bırakılmalıdır. ");
							}
						
						}
						if ((MksServiceEnum.SPK_FIRST_ACCEPT_PON.equals(serviceName)||MksServiceEnum.SPK_PON_ACCEPT.equals(serviceName)) && (inBag.get(PonConstants.PON_AURORA_TABLE, i, "LMT_ISSUE_LIMIT") == null || inBag.get(PonConstants.PON_AURORA_TABLE, i, "LMT_ISSUE_LIMIT").toString().isEmpty()))
							throw new KSPException(ErrorConstants.H407_errorCode, "İhraç Limit No alanı boş bırakılamaz.Geçerli bir limit seçin. ");
						
						try {
							pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
							pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_OFFER_REFERENCE_NUMBER").toString());
							pon.put(PonConstants.PON_EXPLANATION, inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_EXPLANATION").toString());
							pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
							pon.put(PonConstants.PON_BOARD_PRICE, inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_BOARD_PRICE").toBigDecimal());
							pon.put(PonConstants.PON_PAID_BOARD_PRICE, inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_PAID_BOARD_PRICE").toBigDecimal());
							pon.put("RECEIPT_AMOUNT", inBag.get(PonConstants.PON_AURORA_TABLE, i, "DEKONT_TUTARI").toBigDecimal());
							pon.put("RECEIPT_DATE", inBag.get(PonConstants.PON_AURORA_TABLE, i, "DEKONT_TARIHI").toString());
							pon.put(PonConstants.PON_CURR_DATE, inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_CURR_DATE").toString());
							pon.put("SELECTED_PON_ISSUER_MEMBER_CODE", inBag.get(PonConstants.PON_AURORA_TABLE, i, "PON_ISSUER_MEMBER_CODE").toString());
							pon.put(PonConstants.PON_LMT_ISSUE_LIMIT, inBag.get(PonConstants.PON_AURORA_TABLE, i, "LMT_ISSUE_LIMIT").toString());

							pon.setServiceName(serviceName);
							pon.put("PURPOSE", purpose);
							ServiceExecuter.executeInNewTx(pon);
							try {
								orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
								orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
								orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
								orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
								SP privilage = new SP();
								privilage.put("USER_CODE", pon.getAsString("SENDER"));
								privilage.put("MSG_TYPE", pon.getAsString("TYPE"));
								privilage.put("MSG_PURPOSE", PonConstants.PURPOSE_SPK_ACCEPT_PON);
								privilage.put("MBR_ID", pon.getAsString("SENDER_MEMBER"));
								PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
								pon.remove("MSG_FUNCTION_OID");
								pon.put("PURPOSE", PonConstants.PURPOSE_SPK_ACCEPT_PON);
								pon.setServiceName(MksServiceEnum.SPK_PON_ACCEPT);
								ServiceExecuter.execute(pon);

							}
							catch (KSPException e2) {
								MkkLogger.log(MkkLevel.INFO, "Halka Arz islemini devam ettirmeye yetkisi yoktur!!!", e2);
								orderResult.put("LIST", orderIndex, "ERROR_CODE", e2.getCode());
								orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e2.getMessage());
							}
							orderIndex++;
						}
						catch (KSPException e) {
							orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
							orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
							orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
							orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
							orderIndex++;

							makeNotification(pon, e, String.valueOf(orderIndex), true);
						}
					}
				}
				if (!kayit_var_mi)
					ExceptionHandler.throwCSException("Gönderilen tabloda kayıt seçilmemiştir. ");

			}
			else
				ExceptionHandler.throwCSException("Gönderilen tabloda kayıt yok");

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID")));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA10AU_PROCESS_MKK)
 public static CSBag processMkk(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String button = inBag.get(PonConstants.PON_AURORA_BUTTON).toString();
			String PURPOSE = PonUtil.find_PURPOSE_FOR_PON(button);
			if (inBag.existsBagKey(PonConstants.PON_AURORA_TABLE)) {
				boolean kayit_var_mi = false;
				for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")
							&& (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 6).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
						kayit_var_mi = true;
						SP isinSP = new SP();
						isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
						isinSP.put("ISIN", inBag.get(PonConstants.PON_AURORA_TABLE, i, 3).toString());
						isinSP = ServiceExecuter.execute(isinSP);
						Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
						if (PonUtil.existInSecTypes(isin.getDetClassCode()) && StringUtils.equals(isin.getSalePlace(), PonConstants.YURT_ICI)) {
							if (PURPOSE.equals(PonConstants.PURPOSE_FIRST_ACCEPT_PON)) {
								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 11).toBigDecimal().compareTo(new BigDecimal(0)) == 0)
									throw new KSPException(ErrorConstants.H224_errorCode, "Kurul Ücreti değeri girilmelidir. ");
							}

							if (PURPOSE.equals(PonConstants.PURPOSE_ACCEPT_PON)) {
								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 11).toBigDecimal().compareTo(new BigDecimal(0)) == 0)
									throw new KSPException(ErrorConstants.H224_errorCode, "Kurul Ücreti değeri girilmelidir. ");

								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 12).toBigDecimal()
										.compareTo(inBag.get(PonConstants.PON_AURORA_TABLE, i, 11).toBigDecimal()) < 0)
									throw new KSPException(ErrorConstants.H224_errorCode, "Ödenen Kurul Ücreti>= Kurul Ücreti olmalıdır. ");
								if (inBag.get(PonConstants.PON_AURORA_TABLE, i, "14").toBigDecimal().compareTo(new BigDecimal(0)) == 0
										|| null == inBag.get(PonConstants.PON_AURORA_TABLE, i, "13"))
									throw new KSPException(ErrorConstants.H227_errorCode,
											"OST kıymet sınıfı için Dekont Tarihi ve Dekont Tutarı dolu olmalı, değil ise boş bırakılmalıdır. ");
							}

						}
					}
				}
				if (!kayit_var_mi)
					ExceptionHandler.throwCSException("Gönderilen tabloda kayıt seçilmemiştir. ");
			}
			else
				ExceptionHandler.throwCSException("Gönderilen tabloda kayıt yok");

			SP spout = new SP();
			int orderIndex = 1;
			spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, PURPOSE);
			String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
			spout.put("SENDER_MEMBER", senderMember);
			for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
				if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")
						&& (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 6).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
					SP pon = new SP();
					try {
						pon.putAll(spout);

						pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
						pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_AURORA_TABLE, i, 1).toString());
						pon.put(PonConstants.PON_EXPLANATION, inBag.get(PonConstants.PON_AURORA_TABLE, i, 10).toString());
						pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
						pon.put(PonConstants.PON_BOARD_PRICE, inBag.get(PonConstants.PON_AURORA_TABLE, i, 11).toBigDecimal());
						pon.put(PonConstants.PON_PAID_BOARD_PRICE, inBag.get(PonConstants.PON_AURORA_TABLE, i, 12).toBigDecimal());
						pon.put("RECEIPT_AMOUNT", inBag.get(PonConstants.PON_AURORA_TABLE, i, 14).toBigDecimal());
						pon.put("RECEIPT_DATE", inBag.get(PonConstants.PON_AURORA_TABLE, i, 13).toString());
						pon.put(PonConstants.PON_CURR_DATE, inBag.get(PonConstants.PON_AURORA_TABLE, i, 15).toString());
						if (PURPOSE.equals(PonConstants.PURPOSE_FIRST_ACCEPT_PON))
							pon.setServiceName(MksServiceEnum.PON_CONFIRM);
						else if (PURPOSE.equals(PonConstants.PURPOSE_FIRST_REFUSE_PON))
							pon.setServiceName(MksServiceEnum.PON_CANCELLATION);
						else if (PURPOSE.equals(PonConstants.PURPOSE_ACCEPT_PON))
							pon.setServiceName(MksServiceEnum.PON_ACCEPT);
						else if (PURPOSE.equals(PonConstants.PURPOSE_REFUSE_PON))
							pon.setServiceName(MksServiceEnum.PON_REFUSE);
						ServiceExecuter.executeInNewTx(pon);
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
						orderIndex++;

					}
					catch (KSPException e) {
						orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
						orderIndex++;
						PonUtil.call_NOTIFICATION(pon, String.valueOf(orderIndex), e.getCode(), e.getMessage(), true);
					}
				}
			}

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID")));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA10AU_GET_OFFER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA10AU_GET_OFFER_LIST)
 public static CSBag getOfferList(CSBag inBag) throws CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean isBoardPriceExist = false;
			if (inBag.existsBagKey(PonConstants.PON_BOARD_PRICE)
					&& inBag.get(PonConstants.PON_BOARD_PRICE).toBigDecimal().compareTo(new BigDecimal(0)) > 0)
				isBoardPriceExist = true;

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pon.publicOfferReferenceNumber, mb.mbrId, im.isin.isin, im.mic.mic, sad.addDefCode, pon.publicOfferAmount, pon.processDate, pon.stateCode, ");
			queryBuilder.append("	   pon.opType, pon.explanation, pon.boardPrice, pon.paidPrice, pon.receiptDate, pon.receiptAmount, pon.currDate  ");
			queryBuilder.append("  from PublicOfferNotification as pon,Member as mb,IsinsMic as im,SecAdditionalDef as sad ");
			queryBuilder.append(" where pon.issuerMbrCodeOid=mb.objid ");
			queryBuilder.append("   and pon.isinMicOid=im.objid ");
			queryBuilder.append("   and pon.addDefCodeOid=sad.objid ");
			queryBuilder.append("   and pon.publicOfferReferenceNumber like :publicOfferReferenceNumber ");
			queryBuilder.append("   and mb.mbrId like :issuerMbrCode ");
			queryBuilder.append("   and im.isin.isin like :isin ");
			queryBuilder.append("   and im.mic.mic like :mic ");
			queryBuilder.append("   and sad.addDefCode like :addDefCode ");
			queryBuilder.append("   and pon.processDate between to_date(:startDate,'YYYYMMDD') and to_date(:endDate,'YYYYMMDD') ");
			queryBuilder.append("   and pon.publicOfferAmount between :startAmount and :endAmount ");
			queryBuilder.append((isBoardPriceExist ? "and pon.boardPrice =:boardPrice " : " "));
			queryBuilder.append("   and pon.stateCode like :state ");
			queryBuilder.append(" order by pon.publicOfferReferenceNumber");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("issuerMbrCode", inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString() + "%");
			query.setParameter("isin", inBag.get(PonConstants.PON_ISIN).toString() + "%");
			query.setParameter("mic", inBag.get(PonConstants.PON_MIC).toString() + "%");
			query.setParameter("addDefCode", inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString() + "%");
			if (isBoardPriceExist)
				query.setParameter("boardPrice", inBag.get(PonConstants.PON_BOARD_PRICE).toBigDecimal());

			query.setParameter("state", inBag.get(PonConstants.PON_STATE).toString() + "%");

			if (inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString().equals("")) {
				query.setParameter("publicOfferReferenceNumber", "" + "%");
			}
			else
				query.setParameter("publicOfferReferenceNumber", inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString() + "%");

			if (inBag.get(PonConstants.PON_PROCESS_DATE_BEGIN).toString().equals("")) {
				query.setParameter("startDate", new MKKDateTime(true).toDateString());
			}
			else
				query.setParameter("startDate", inBag.get(PonConstants.PON_PROCESS_DATE_BEGIN).toString());

			if (inBag.get(PonConstants.PON_PROCESS_DATE_END).toString().equals("")) {
				query.setParameter("endDate", new MKKDateTime(9999, 12, 31).toString());
			}
			else
				query.setParameter("endDate", inBag.get(PonConstants.PON_PROCESS_DATE_END).toString());

			if (inBag.get(PonConstants.PON_OFFER_AMOUNT_SMALL).toString().equals("")) {
				query.setParameter("startAmount", new BigDecimal(0).toString() + "%");
			}
			else
				query.setParameter("startAmount", inBag.get(PonConstants.PON_OFFER_AMOUNT_SMALL).toBigDecimal());

			if (inBag.get(PonConstants.PON_OFFER_AMOUNT_BIG).toString().equals("")) {
				query.setParameter("endAmount", new BigDecimal(0).toString() + "%");
			}
			else
				query.setParameter("endAmount", inBag.get(PonConstants.PON_OFFER_AMOUNT_BIG).toBigDecimal());

			if (inBag.get(PonConstants.PON_OFFER_AMOUNT_BIG).toBigDecimal()
					.compareTo(inBag.get(PonConstants.PON_OFFER_AMOUNT_SMALL).toBigDecimal()) <= 0)
				ExceptionHandler.throwCSException("Arz adedi aralığı giriniz");

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				bag.put("LIST", i, PonConstants.PON_OFFER_REFERENCE_NUMBER, row[0].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE, row[1].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN, row[2].toString());
				bag.put("LIST", i, PonConstants.PON_MIC, row[3].toString());
				bag.put("LIST", i, PonConstants.PON_ADDITIONAL_DEF_CODE, row[4].toString());
				bag.put("LIST", i, PonConstants.PON_OFFER_AMOUNT, row[5].toString());
				bag.put("LIST", i, PonConstants.PON_PROCESS_DATE, row[6].toString());
				bag.put("LIST", i, PonConstants.PON_STATE_CODE, row[7].toString());
				bag.put("LIST", i, PonConstants.PON_OP_TYPE, null == row[8] ? "" : row[8].toString());
				bag.put("LIST", i, PonConstants.PON_EXPLANATION, null == row[9] ? "" : row[9].toString());
				bag.put("LIST", i, PonConstants.PON_BOARD_PRICE, null != row[10] ? row[10].toString() : "0");
				bag.put("LIST", i, PonConstants.PON_PAID_BOARD_PRICE, null != row[11] ? row[11].toString() : "0");
				bag.put("LIST", i, "DEKONT_TARIHI", null != row[12] ? row[12].toString() : "");
				bag.put("LIST", i, "DEKONT_TUTARI", null != row[13] ? row[13].toString() : "0");
				if (row[14] != null)
					bag.put("LIST", i, PonConstants.PON_CURR_DATE, MKKDateTimeUtil.formatAsMKKDate((Date) (row[14])));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA10AU_GET_SPK_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA10AU_GET_SPK_LIST)
 public static CSBag getSPKList(CSBag inBag) throws CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pon.publicOfferReferenceNumber, mb.mbrId, im.isin.isin, im.mic.mic, sad.addDefCode, pon.publicOfferAmount, pon.issueLimit.objid, pon.processDate, pon.stateCode, ");
			queryBuilder.append("	   pon.opType, pon.explanation, pon.boardPrice, pon.paidPrice, pon.receiptDate, pon.receiptAmount, pon.currDate ");
			queryBuilder.append("  from PublicOfferNotification as pon,Member as mb,IsinsMic as im,SecAdditionalDef as sad ");
			queryBuilder.append(" where pon.issuerMbrCodeOid=mb.objid ");
			queryBuilder.append("   and pon.isinMicOid=im.objid ");
			queryBuilder.append("   and pon.addDefCodeOid=sad.objid ");
			queryBuilder.append("   and pon.stateCode like :state ");
			queryBuilder.append(" order by pon.publicOfferReferenceNumber");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("state", inBag.get(PonConstants.PON_STATE).toString() + "%");
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				bag.put("LIST", i, PonConstants.PON_OFFER_REFERENCE_NUMBER, row[0].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE, row[1].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN, row[2].toString());
				bag.put("LIST", i, PonConstants.PON_MIC, row[3].toString());
				bag.put("LIST", i, PonConstants.PON_ADDITIONAL_DEF_CODE, row[4].toString());
				bag.put("LIST", i, PonConstants.PON_OFFER_AMOUNT, row[5].toString());
				bag.put("LIST", i, PonConstants.PON_LMT_ISSUE_LIMIT, null == row[6] ? "" :(session.get(LmtIssueLimit.class, row[6].toString()).getIssueLimitNo()));
				bag.put("LIST", i, PonConstants.PON_PROCESS_DATE, row[7].toString());
				bag.put("LIST", i, PonConstants.PON_STATE_CODE, row[8].toString());
				bag.put("LIST", i, PonConstants.PON_OP_TYPE, null == row[9] ? "" : row[9].toString());
				bag.put("LIST", i, PonConstants.PON_EXPLANATION, null == row[10] ? "" : row[10].toString());
				bag.put("LIST", i, PonConstants.PON_BOARD_PRICE, null != row[11] ? row[11].toString() : "0");
				bag.put("LIST", i, PonConstants.PON_PAID_BOARD_PRICE, null != row[12] ? row[12].toString() : "0");
				bag.put("LIST", i, "DEKONT_TARIHI", null != row[13] ? row[13].toString() : "");
				bag.put("LIST", i, "DEKONT_TUTARI", null != row[14] ? row[14].toString() : "0");
				bag.put("LIST", i, "PON_CURR_DATE", null != row[15] ? MKKDateTimeUtil.formatAsMKKDate((Date) (row[15])) : "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.HA10_EXIST_IN_SEC_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_HA10_EXIST_IN_SEC_TYPES)
 public static CSBag existInSecTypes(CSBag inBag) throws CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean existInSecTypes = false;
			String isinCode = inBag.get("ISIN").toString();
			if (StringUtils.isNotBlank(isinCode)) {
				SP isinSP = new SP();
				isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSP.put("ISIN", isinCode);
				isinSP = ServiceExecuter.execute(isinSP);

				Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
				existInSecTypes = PonUtil.existInSecTypes(isin.getDetClassCode());
				bag.put("EXIST", existInSecTypes);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bag;
	}
}