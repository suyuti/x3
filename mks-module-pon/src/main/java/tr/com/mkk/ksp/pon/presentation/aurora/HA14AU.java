package tr.com.mkk.ksp.pon.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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

/**
 * Dağıtım Talebi giriş, onay ve iptal işlemlerinin yapıldığı ekranlar
 * 
 * @author vdogan
 * @ex-author cparlak
 * @ex-author abaser
 * @ex-author merden
 */
public class HA14AU extends AuroraScreenUI {

	/**
	 * Hesap Numarası Seçilen Yatırımcının ad-soyad bilgilerini ekrana getirir.
	 * 
	 * AURORA Servis : MKK_HA14AU_GET_INVESTOR_NAME
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA14AU_GET_INVESTOR_NAME, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA14AU_GET_INVESTOR_NAME)
	public static CSBag getInvestorName(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		SP accSP = new SP();
		try {

			if (inBag.existsBagKey("MEMBER_ID")) {

				accSP.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
				accSP.put("ACC_NO", inBag.get("ACC_NO").toString());

				if (inBag.get("ACC_NO").toString().equals("IHRACH")) {
					accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					boolean isIhrach = !ServiceExecuter.execute(accSP).isEmpty();
					outBag.put("IS_IHRACH", isIhrach);
				}
				
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
				accSP = ServiceExecuter.execute(accSP);
				if (accSP.isEmpty()) {
					outBag.put("NAME", " ");
					outBag.put("REG_NO", "");
				}
				else {
					outBag.put("NAME", accSP.getAsString("LIST", 0, "FIRST_NAME") + " " + accSP.getAsString("LIST", 0, "LAST_NAME"));
					outBag.put("REG_NO", accSP.getAsString("LIST", 0, "REG_NO"));
				}
			}
			else {
				outBag.put("NAME", " ");
				outBag.put("REG_NO", "");
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Halka Arz virman ekranında işlem yapan üyenin türünü döndürür. İşlem yapan üyenin İhraçcı yada Aracı Kuruluş olmasına göre ekranda bazı alanlar değişmektedir.
	 * 
	 * AURORA Servis : MKK_HA14AU_GET_MEMBER_CLASS
	 * 
	 * @author cparlak
	 * @param inBag
	 * @return CSBag
	 * @throws Exception
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA14AU_GET_MEMBER_CLASS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA14AU_GET_MEMBER_CLASS)
	public static CSBag getMemberClass(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		SP memSP = new SP();
		try {
			memSP.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			memSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memSP = ServiceExecuter.execute(memSP);

			outBag.put("MEMBER_CLASS", memSP.getAsString("MBR_CLASS_CODE"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekrandan girilen kriterlere göre GİRİŞ durumundaki Halka Arz Virmanlarını listeler.
	 * 
	 * AURORA Servis : MKK_HA14AU_GET_OFFER_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws Exception
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA14AU_GET_OFFER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA14AU_GET_OFFER_LIST)
	public static CSBag getOfferList(CSBag inBag) throws Exception, CSException {
		CSBag bag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pon.publicOfferReferenceNumber,mb.mbrId,acc1.mbrAccNo,im.mic.mic,im.isin.isin,sad.addDefCode,");
			queryBuilder.append("	    pon.publicOfferAmount,pon.processDate,mbr1.mbrId,acc.mbrAccNo,pon.stateCode ,mb.title,im.isin.isinDesc,mbr1.title ");
			queryBuilder.append("  from PublicOfferTransfer as pon,Member as mb,Member as mbr1, IsinsMic as im,SecAdditionalDef as sad,AccsInMbr as acc,AccsInMbr as acc1  ");
			queryBuilder.append(" where pon.issuerMbrCodeOid=mb.objid ");
			queryBuilder.append("   and pon.memberCodeOid=mbr1.objid ");
			queryBuilder.append("   and pon.isinMicOid=im.objid ");
			queryBuilder.append("   and pon.addDefCodeOid=sad.objid ");
			queryBuilder.append("   and acc.account.objid=pon.investorAccountOid ");
			queryBuilder.append("   and acc1.account.objid=pon.issuerAccountOid ");
			queryBuilder.append("   and pon.transferFlag=:transferFlag ");
			queryBuilder.append("   and pon.publicOfferReferenceNumber like :publicOfferReferenceNumber ");
			queryBuilder.append("   and mb.mbrId like :issuerMbrCode ");
			queryBuilder.append("   and mbr1.mbrId like :mbrCode ");
			queryBuilder.append("   and im.isin.isin like :isin ");
			queryBuilder.append("   and im.mic.mic like :mic ");
			queryBuilder.append("   and sad.addDefCode like :addDefCode ");
			queryBuilder.append("   and acc.mbrAccNo like :accNo ");
			queryBuilder.append("   and acc1.mbrAccNo like :issuerAccNo ");
			queryBuilder.append("   and pon.stateCode like :stateCode ");
			queryBuilder.append("   and pon.processDate between to_date(:startDate,'YYYYMMDD') and to_date(:endDate,'YYYYMMDD') ");
			queryBuilder.append(" order by pon.publicOfferReferenceNumber");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("issuerMbrCode", inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString() + "%");
			query.setParameter("mbrCode", inBag.get(PonConstants.PON_ARACI_KURUM_KODU).toString() + "%");
			query.setParameter("isin", inBag.get(PonConstants.PON_ISIN).toString() + "%");
			query.setParameter("mic", inBag.get(PonConstants.PON_MIC).toString() + "%");
			query.setParameter("addDefCode", inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString() + "%");
			query.setParameter("stateCode", inBag.get(PonConstants.PON_STATE_CODE).toString() + "%");
			query.setParameter("accNo", inBag.get(PonConstants.PON_INVESTOR_ACCOUNT_NO).toString() + "%");
			query.setParameter("issuerAccNo", inBag.get(PonConstants.PON_ISSUER_ACCOUNT_NO).toString() + "%");

			if (inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString().equals("")) {
				query.setParameter("publicOfferReferenceNumber", "" + "%");
			}
			else {
				query.setParameter("publicOfferReferenceNumber", inBag.get(PonConstants.PON_OFFER_REFERENCE_NUMBER).toString());
			}
			if (inBag.get(PonConstants.PON_AURORA_HALKA_ARZ_TIPI).toString().equals(PonConstants.PON_TRANSFER_NEW)) {
				query.setParameter("transferFlag", PonConstants.PON_TRANSFER_NEW);
			}
			else {
				query.setParameter("transferFlag", PonConstants.PON_TRANSFER_CANCEL);
			}

			if (inBag.get(PonConstants.PON_PROCESS_DATE_BEGIN) == null) {
				query.setParameter("startDate", new MKKDateTime(true).toDateString());
			}
			else {
				query.setParameter("startDate", inBag.get(PonConstants.PON_PROCESS_DATE_BEGIN).toString());
			}

			if (inBag.get(PonConstants.PON_PROCESS_DATE_END) == null) {
				query.setParameter("endDate", new MKKDateTime(9999, 12, 31).toString());
			}
			else {
				query.setParameter("endDate", inBag.get(PonConstants.PON_PROCESS_DATE_END).toString());
			}

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				bag.put("LIST", i, PonConstants.PON_OFFER_REFERENCE_NUMBER, row[0].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE, row[1].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_ACCOUNT_NO, row[2].toString());
				bag.put("LIST", i, PonConstants.PON_MIC, row[3].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN, row[4].toString());
				bag.put("LIST", i, PonConstants.PON_ADDITIONAL_DEF_CODE, row[5].toString());
				bag.put("LIST", i, PonConstants.PON_OFFER_AMOUNT, row[6].toString());
				bag.put("LIST", i, PonConstants.PON_PROCESS_DATE, row[7].toString());
				bag.put("LIST", i, PonConstants.PON_ARACI_KURUM_KODU, row[8].toString());
				bag.put("LIST", i, PonConstants.PON_INVESTOR_ACCOUNT_NO, row[9].toString());
				bag.put("LIST", i, PonConstants.PON_STATE_CODE, row[10].toString());
				bag.put("LIST", i, PonConstants.PON_ISSUER_MEMBER_CODE_DESC, row[11].toString());
				bag.put("LIST", i, PonConstants.PON_ISIN_DESC, row[12].toString());
				bag.put("LIST", i, PonConstants.PON_ARACI_KURUM_KODU_ACIKLAMA, row[13].toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return bag;
	}

	/**
	 * Ekrandan belirtilen kriterlere uygun olarak yatırımcının yada ihraçcının havuz hesabındaki bakiyeyi getirir.
	 * 
	 * AURORA Servis : MKK_HA14AU_POOL_BALANCE
	 * 
	 * @param inBag
	 * @return
	 * @throws Exception
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA14AU_POOL_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA14AU_POOL_BALANCE)
	public static CSBag getPoolBalance(CSBag inBag) throws Exception, CSException {
		CSBag bag = new CSBag();
		try {
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			securitySP.put("ISIN", inBag.get(PonConstants.PON_ISIN).toString());
			securitySP.put("MIC", inBag.get(PonConstants.PON_MIC).toString());
			securitySP = ServiceExecuter.execute(securitySP);
			if (securitySP.isEmpty())
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.",
				        new String[] { inBag.get(PonConstants.PON_MIC).toString(), inBag.get(PonConstants.PON_ISIN).toString() });

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			addDefCodeSP.put("ADD_DEF_CODE", inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString());
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
			if (addDefCodeSP.isEmpty())
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString() });

			SP accountSP = new SP();
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accountSP.put("MEMBER_ID", inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
			accountSP.put("ACC_NO", inBag.get(PonConstants.PON_ISSUER_ACCOUNT_NO).toString());
			accountSP = ServiceExecuter.execute(accountSP);
			if (accountSP.isEmpty())
				throw new KSPException(ErrorConstants.Y001_errorCode, "Yatırımcı hesabı bulunmadı.");

			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP balanceSP = new SP();
			balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSP.put("ACCOUNT_OID", accountSP.getAsString("ACC_OID"));
			balanceSP.put("SUBACCOUNT_OID", serbestSubAccOid);
			balanceSP.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			balanceSP.put("ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_OID"));
			balanceSP = ServiceExecuter.execute(balanceSP);
			if (balanceSP.get("BALANCE_COUNT").toInteger() == 0)
				throw new KSPException(ErrorConstants.B055_errorCode, "Hesapta bakiye bulunamadı..");

			if (!balanceSP.existsKey("BALANCE"))
				throw new KSPException(ErrorConstants.B055_errorCode, "Hesapta bakiye bulunamadı..");

			if (!balanceSP.getAsString("BALANCE").equals("")) {
				bag.put("BALANCE", balanceSP.getAsString("BALANCE"));
			}
			else {
				bag.put("BALANCE", "0");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return bag;
	}

	/**
	 * Ekran tarafından GİRİŞ veya ONAY işlevini karşılayan service İlk halka arz işlemi için kullanılıyor..
	 * 
	 * AURORA Servis : MKK_HA14AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA14AU_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		String purpose;
		try {
			validate(inBag);
			String button = inBag.get(PonConstants.PON_AURORA_BUTTON).toString();
			String orderType = inBag.get(PonConstants.PON_AURORA_HALKA_ARZ_TIPI).toString();
			purpose = PonUtil.find_PURPOSE_FOR_PON_TRANSFER(button, orderType);
			int orderIndex = 1;
			SP spout = new SP();

			if (purpose.equals(PonConstants.PURPOSE_NEW_PON_TRANSFER) || purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY)) {
				spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
				String senderMember = inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString();
				spout.put("SENDER_MEMBER", senderMember);

				SP pon = new SP();
				outBag.put("ERROR", "Y");
				pon.putAll(spout);
				String newReferenceNumber = PonUtil.createNewReferenceNumber();

				pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
				pon.put(PonConstants.PON_ISSUER_MEMBER_CODE, inBag.get(PonConstants.PON_ISSUER_MEMBER_CODE).toString());
				pon.put(PonConstants.PON_ISSUER_ACCOUNT_NO, inBag.get(PonConstants.PON_ISSUER_ACCOUNT_NO).toString());
				pon.put(PonConstants.PON_ADDITIONAL_DEF_CODE, inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE).toString());
				pon.put(PonConstants.PON_ISIN, inBag.get(PonConstants.PON_ISIN).toString());
				pon.put(PonConstants.PON_MIC, inBag.get(PonConstants.PON_MIC).toString());
				pon.put(PonConstants.PON_OFFER_AMOUNT, inBag.get(PonConstants.PON_OFFER_AMOUNT).toString());
				pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, newReferenceNumber);
				pon.put(PonConstants.PON_INVESTOR_ACCOUNT_NO, inBag.get(PonConstants.PON_INVESTOR_ACCOUNT_NO).toString());
				pon.put(PonConstants.PON_ARACI_KURUM_KODU, inBag.get(PonConstants.PON_ARACI_KURUM_KODU).toString());

				if (orderType.equals(PonConstants.PON_TRANSFER_NEW))
					pon.setServiceName(MksServiceEnum.PON_NEW_TRANSFER_ENTRY);
				else
					pon.setServiceName(MksServiceEnum.PON_CANCEL_TRANSFER_ENTRY);

				ServiceExecuter.execute(pon);

				orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "OFFER_REFERENCE_NUMBER", newReferenceNumber);
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");

				outBag.put("ERROR", "N");

			}
			else if (purpose.equals(PonConstants.PURPOSE_CONFIRM_PON_TRANSFER) || purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CONFIRM)) {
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
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1") && (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 7).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
						SP pon = new SP();
						try {
							pon.putAll(spout);

							pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
							pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_AURORA_TABLE, i, 1).toString());
							pon.put("SENDER_MBR_CODE", senderMember);
							if (orderType.equals(PonConstants.PON_TRANSFER_NEW)) {
								pon.put("SENDER_MBR", inBag.get(PonConstants.PON_AURORA_TABLE, i, 12).toString());
								pon.put("SENDER_ACC_NO", inBag.get(PonConstants.PON_AURORA_TABLE, i, 3).toString());
								pon.put("ISIN", inBag.get(PonConstants.PON_AURORA_TABLE, i, 5).toString());
								pon.put("ISIN_DESC", inBag.get(PonConstants.PON_AURORA_TABLE, i, 13).toString());
								pon.put("ADD_DEF_CODE", inBag.get(PonConstants.PON_AURORA_TABLE, i, 6).toString());
								pon.put("AMOUNT", inBag.get(PonConstants.PON_AURORA_TABLE, i, 7).toString());
								pon.put("RECEIVER_MBR", inBag.get(PonConstants.PON_AURORA_TABLE, i, 14).toString());
								pon.put("RECEIVER_MBR_CODE", inBag.get(PonConstants.PON_AURORA_TABLE, i, 9).toString());
								pon.put("RECEIVER_ACC_NO", inBag.get(PonConstants.PON_AURORA_TABLE, i, 10).toString());
							}

							if (orderType.equals(PonConstants.PON_TRANSFER_NEW)) {
								pon.setServiceName(MksServiceEnum.PON_TRANSFER_CONFIRMATION);
							}
							else {
								pon.setServiceName(MksServiceEnum.CANCEL_TRANSFER_CONFIRMATION);
							}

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
			else if (purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER)
			        || purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CANCEL)) {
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
					        && (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 7).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
						SP pon = new SP();
						try {
							pon.putAll(spout);

							pon.put(PonConstants.PON_ORDER_INDEX, orderIndex);
							pon.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, inBag.get(PonConstants.PON_AURORA_TABLE, i, 1).toString());

							if (orderType.equals(PonConstants.PON_TRANSFER_NEW)) {
								pon.setServiceName(MksServiceEnum.PON_TRANSFER_CANCEL);
							}
							else {
								pon.setServiceName(MksServiceEnum.CANCEL_TRANSFER_CANCEL);
							}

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

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID"), true));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Halka Arz Virmanı için Validator
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	public static void validate(CSBag inBag) throws CSException {

		if (inBag.get(PonConstants.PON_AURORA_BUTTON) == null) {
			ExceptionHandler.throwCSException("Validation Error in PON14AU: Hangi butona basıldığı alınamadı.");
		}

		String buttonType = inBag.get(PonConstants.PON_AURORA_BUTTON).toString();
		if (!(buttonType.equals(PonConstants.PON_AURORA_BUTTON_STATE_CONFIRMATION) || buttonType.equals(PonConstants.PON_AURORA_BUTTON_STATE_CANCEL)
		        || buttonType.equals(PonConstants.PON_AURORA_BUTTON_STATE_NEW_ENTRY))) {

			ExceptionHandler.throwCSException("Validation Error in PON14AU: Basılan buton algılanamadı");
		}

		String button = inBag.get(PonConstants.PON_AURORA_BUTTON).toString();
		String orderType = inBag.get(PonConstants.PON_AURORA_HALKA_ARZ_TIPI).toString();

		String purpose = PonUtil.find_PURPOSE_FOR_PON_TRANSFER(button, orderType);

		if (purpose.equals(PonConstants.PURPOSE_NEW_PON_TRANSFER) || purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY)) {
			if (inBag.get(PonConstants.PON_ADDITIONAL_DEF_CODE) == null) {
				ExceptionHandler.throwCSException("Ek tanım kodu bulunamadı");
			}
			else if (inBag.get(PonConstants.PON_ISIN) == null) {
				ExceptionHandler.throwCSException("Kıymet ( ISIN ) bilgisi bulunamadı");
			}
			else if (inBag.get(PonConstants.PON_MIC) == null) {
				ExceptionHandler.throwCSException("MIC kodu bulunamadı");
			}
			else if (inBag.get(PonConstants.PON_INVESTOR_ACCOUNT_NO) == null) {
				ExceptionHandler.throwCSException("Yatırımcı hesap numarası bulunamadı");
			}
			else if (inBag.get(PonConstants.PON_ARACI_KURUM_KODU) == null) {
				ExceptionHandler.throwCSException("Aracı kurum kodu bulunamadı");
			}
			else if (!(new BigDecimal(inBag.get(PonConstants.PON_OFFER_AMOUNT).toString()).compareTo(new BigDecimal(0)) > 0)) {
				ExceptionHandler.throwCSException("Adet sıfırdan büyük olmalıdır.");
			}
		}
		else if (purpose.equals(PonConstants.PURPOSE_CONFIRM_PON_TRANSFER) || purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER)) {
			if (inBag.existsBagKey(PonConstants.PON_AURORA_TABLE)) {
				boolean kayit_var_mi = false;
				for (int i = 0; i < inBag.getSize(PonConstants.PON_AURORA_TABLE); i++) {
					if (inBag.get(PonConstants.PON_AURORA_TABLE, i, 0).toString().equals("1")
					        && (!(inBag.get(PonConstants.PON_AURORA_TABLE, i, 7).toBigDecimal().compareTo(new BigDecimal(0)) == 0))) {
						if ((inBag.get(PonConstants.PON_AURORA_TABLE, i, 1) == null)
						        || (inBag.get(PonConstants.PON_AURORA_TABLE, i, 1).toString().equals(""))) {
							ExceptionHandler.throwCSException("Gönderilen tabloda seçilmiş kayıtlardan reference numarası olmayanlar mevcut.");
						}

						kayit_var_mi = true;
						i = inBag.getSize(PonConstants.PON_AURORA_TABLE);
					}
				}
				if (!kayit_var_mi) {
					ExceptionHandler.throwCSException("Gönderilen tabloda seçilmiş kayıt yok");
				}
			}
		}
	}
}