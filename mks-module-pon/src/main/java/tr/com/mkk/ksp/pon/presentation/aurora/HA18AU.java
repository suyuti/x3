package tr.com.mkk.ksp.pon.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Kaydi Bilinmeyen Ortak Hesabına Aktarım giriş, onay ve iptal işlemlerinin yapıldığı ekranlar
 * 
 * @author vdogan
 * @ex-author cparlak
 * @ex-author ergül
 * @ex-author merden
 */
public class HA18AU extends AuroraScreenUI {

	/**
	 * Kaydi Bilinmeyen Ortak Hesabına Aktarım GİRİŞ, ONAY ve İPTAL işlevlerini karşılayan servis.
	 * 
	 * AURORA Servis : MKK_HA18AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA18AU_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA18AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		String purpose;
		try {
			String button = inBag.get(PonConstants.PON_AURORA_BUTTON).toString();
			purpose = PonUtil.find_PURPOSE_FOR_UNKNOWN_PON_TRANSFER(button);
			SP spout = new SP();
			int orderIndex = 1;
			String orderNo = "1";

			if (purpose.equals(PonConstants.PURPOSE_NEW_UNKNOWN_TRANSFER)) {
				spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
				String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
				spout.put("SENDER_MEMBER", senderMember);
				SP pon = new SP();
				pon.putAll(spout);
				String newReferenceNumber = PonUtil.createNewReferenceNumber();

				pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
				pon.put(PonConstants.PON_ADDITIONAL_DEF_CODE, inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString());
				pon.put(PonConstants.PON_ISIN, inBag.get(PonConstants.PON_ISIN).toString());
				pon.put(PonConstants.PON_MIC, inBag.get(PonConstants.PON_MIC).toString());
				pon.put(PonConstants.PON_OFFER_AMOUNT, inBag.get(PonConstants.PON_OFFER_AMOUNT).toString());
				pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, newReferenceNumber);
				pon.setServiceName(MksServiceEnum.NEW_UNKNOWN_PON_TRANSFER);
				ServiceExecuter.execute(pon);

				orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "OFFER_REFERENCE_NUMBER", newReferenceNumber);
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");

				boolean hasPrivilege = false;
				String userType = PonUtil.getUserTypeByUserCode(pon.getAsString("SENDER"));
				String mbrID = "";
				if (userType.equals(KSPConstants.MKK_KULLANICISI))
					mbrID = KSPConstants.MKK_CODE;
				else
					mbrID = pon.getAsString("SENDER_MEMBER");

				try {
					askForPrivilage(inBag, pon.getAsString("TYPE"), PonConstants.PURPOSE_CONFIRM_UNKNOWN_TRANSFER, mbrID, pon.getAsString("SENDER"), true);
					hasPrivilege = true;
				}
				catch (Exception e2) {
					MkkLogger.log(MkkLevel.INFO, "Halka Arz islemini devam ettirmeye yetkisi yoktur!!!", e2);
				}

				if (hasPrivilege) {
					pon.remove("MSG_FUNCTION_OID");
					pon.put("PURPOSE", PonConstants.PURPOSE_CONFIRM_UNKNOWN_TRANSFER);
					PonUtil.call_SERVICE_PON_FOR_WS(pon,
							orderNo,
							newReferenceNumber,
							orderNo,
							"",
							MksServiceEnum.CONFIRM_UNKNOWN_PON_TRANSFER,
							PonConstants.CHECK_FLAG_IS_FALSE);
				}
			}
			else if (purpose.equals(PonConstants.PURPOSE_CONFIRM_UNKNOWN_TRANSFER)) {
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
							pon.setServiceName(MksServiceEnum.CONFIRM_UNKNOWN_PON_TRANSFER);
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
				}
			}
			else if (purpose.equals(PonConstants.PURPOSE_CANCEL_UNKNOWN_TRANSFER)) {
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
							pon.setServiceName(MksServiceEnum.CANCEL_UNKNOWN_PON_TRANSFER);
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
				}
			}

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID")));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekrandan belirtilen kriterlere uygun olarak ihraçcının havuz hesabındaki bakiyeyi getirir.
	 * 
	 * AURORA Servis : MKK_HA18AU_GET_POOL_BALANCE
	 * 
	 * @param inBag
	 * @return
	 * @throws Exception
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA18AU_GET_POOL_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA18AU_GET_POOL_BALANCE)
 public static CSBag getPoolBalance(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		String isinMicGroupCode = "";
		try {
			SP isinMicSP = new SP();
			isinMicSP.put("ISIN", inBag.get(PonConstants.PON_ISIN).toString());
			isinMicSP.put("MIC", inBag.get(PonConstants.PON_MIC).toString());
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicSP = ServiceExecuter.execute(isinMicSP);

			if (isinMicSP.isEmpty())
				ExceptionHandler.throwCSException("MIC ISIN tanımlı değil");

			isinMicGroupCode = isinMicSP.getAsString("GROUP_CODE");

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			addDefCodeSP.put("ADD_DEF_CODE", inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString());
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
			if (addDefCodeSP.isEmpty())
				ExceptionHandler.throwCSException("Ek tanım tanımlı değil");

			SP issuerMemberAccountSP = new SP();
			issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberAccountSP.put("MEMBER_ID", inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
			issuerMemberAccountSP.put("ACC_CLASS", (isinMicGroupCode.equals(KSPConstants.TAKAS_GRUP_KODU_FON) ? KSPConstants.IHRACCI_STLBLR_PYLR_HSB : KSPConstants.IHRACCI_HAVUZ_HESABI));
			issuerMemberAccountSP = ServiceExecuter.execute(issuerMemberAccountSP);
			if (issuerMemberAccountSP.isEmpty())
				ExceptionHandler.throwCSException(" İhraçcı üye havuz hesabı bulunmadı.");

			SP issuerMemberBalanceSP = new SP();
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
			issuerMemberBalanceSP.put("GET_ALL_BALANCES", "");
			issuerMemberBalanceSP = ServiceExecuter.execute(issuerMemberBalanceSP);

			if (issuerMemberBalanceSP.get("BALANCE_COUNT").toInteger() == 0)
				ExceptionHandler.throwCSException(" İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");

			BigDecimal issuerMemberAccountBalance = new BigDecimal(0);

			for (int j = 0; j < issuerMemberBalanceSP.getSize("BALANCE"); j++) {
				if (issuerMemberBalanceSP.getAsString("BALANCE", j, "ISIN_MIC_OID").equals(isinMicSP.getAsString("ISIN_MIC_OID")) &&
						issuerMemberBalanceSP.getAsString("BALANCE", j, "ADD_DEF_CODE_OID").equals(addDefCodeSP.getAsString("ADD_DEF_OID"))) {

					issuerMemberAccountBalance = issuerMemberAccountBalance.add(new BigDecimal(issuerMemberBalanceSP.getAsString("BALANCE", j, "BALANCE")));
				}
			}

			outBag.put("BALANCE", issuerMemberAccountBalance.toString());

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekrandan girilen kriterlere göre GİRİŞ durumundaki Bilinmeyen Hesabına Aktarım Virmanlarını listeler.
	 * 
	 * AURORA Servis : MKK_HA18AU_GET_OFFER_LIST
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws Exception
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA18AU_GET_OFFER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA18AU_GET_OFFER_LIST)
 public static CSBag getOfferList(CSBag inBag) throws Exception, CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pon.unknownTransferReferenceNumber,mb.mbrId,mic.mic,isin.isin,sad.addDefCode, pon.unknownTransferAmount,pon.stateCode ");
			queryBuilder.append("  from PublicOfferUnknownTransfer as pon,Member as mb,Mic as mic, Isin as isin,IsinsMic as isinMic,SecAdditionalDef as sad  ");
			queryBuilder.append(" where pon.issuerMbrCodeOid=mb.objid ");
			queryBuilder.append("   and pon.addDefCodeOid=sad.objid ");
			queryBuilder.append("   and pon.isinMicOid=isinMic.objid ");
			queryBuilder.append("   and isinMic.isin=isin.objid ");
			queryBuilder.append("   and isinMic.mic=mic.objid ");
			queryBuilder.append("   and pon.unknownTransferReferenceNumber like :publicOfferReferenceNumber ");
			queryBuilder.append("   and sad.addDefCode like :addDefCode ");
			queryBuilder.append("   and pon.stateCode like :stateCode ");
			queryBuilder.append("   and isin.isin like :isin ");
			queryBuilder.append("   and mic.mic like :mic ");
			queryBuilder.append("   and mb.mbrId like :issuerMbr ");
			queryBuilder.append(" order by pon.unknownTransferReferenceNumber");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("issuerMbr", inBag.get("ISSUER_MEMBER").toString() + "%");
			query.setParameter("isin", inBag.get(PonConstants.PON_ISIN).toString() + "%");
			query.setParameter("addDefCode", inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString() + "%");
			query.setParameter("stateCode", inBag.get(PonConstants.PON_STATE_CODE).toString() + "%");
			query.setParameter("mic", inBag.get(PonConstants.PON_MIC).toString() + "%");

			if (inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER) == null) {
				query.setParameter("publicOfferReferenceNumber", null);
			}
			else {
				query.setParameter("publicOfferReferenceNumber", inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString() + "%");
			}

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				bag.put("LIST", i, PonConstants.PON_OFFER_REFERENCE_NUMBER, row[0].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE, row[1].toString());
				bag.put("LIST", i, PonConstants.PON_MIC, row[2].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN, row[3].toString());
				bag.put("LIST", i, PonConstants.PON_ADDITIONAL_DEF_CODE, row[4].toString());
				bag.put("LIST", i, PonConstants.PON_OFFER_AMOUNT, row[5].toString());
				bag.put("LIST", i, PonConstants.PON_STATE_CODE, row[6].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return bag;
	}
}