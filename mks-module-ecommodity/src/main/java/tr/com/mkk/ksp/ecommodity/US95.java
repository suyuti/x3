package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYING_IDENTITY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMPENSTATE_FUND;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_BUYING_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_BUYING_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_BUYING_OPERATION_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_SELLING_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_SELLING_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_SELLING_OPERATION_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LW_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LW_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NET_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUANTITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRATION_FEE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLING_IDENTIY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNIT_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_WAREHOUSE_FEE;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ElusTradeDocument;

@Component(name = MksComponent.Ecommodity)
public class US95 implements KSPConstants, USConstants {

	private US95() {}

	public static SP createElusTradeDocument(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER); 						// Gönderen Üye Referansı
			String senderReference = spIn.getAsString(PARAM_KEY_SENDER_REFERENCE);					// Gönderen Üye
			String processDate = spIn.getAsString(PARAM_KEY_PROCESS_DATE); 							// İşlem Tarihi (YYYYMMDD)
			String memberCode = spIn.getAsString(PARAM_KEY_MEMBER_CODE); 							// Aracı Kurum Kodu
			String invSellingOperationNo = spIn.getAsString(PARAM_KEY_INV_SELLING_OPERATION_NO);	// Yatırımcı Satış İşlem No
			String invSellingAccNo = spIn.getAsString(PARAM_KEY_INV_SELLING_ACC_NO); 				// Yatırımcı Satış Hesap No
			String invBuyingOperationNo = spIn.getAsString(PARAM_KEY_INV_BUYING_OPERATION_NO);		// Yatırımcı Alış İşlem No
			String invBuyingAccNo = spIn.getAsString(PARAM_KEY_INV_BUYING_ACC_NO);					// Yatırımcı Alış Hesap No
			String buyingIdentityNo = spIn.getAsString(PARAM_KEY_BUYING_IDENTITY_NO);				// Alıcı TCKN/VKN
			String sellingIdentityNo = spIn.getAsString(PARAM_KEY_SELLING_IDENTIY_NO);				// Satıcı TCKN/VKN
			String isin = spIn.getAsString(PARAM_KEY_ISIN);											// Kıymet Kodu
			String lwMemberCode = spIn.getAsString(PARAM_KEY_LW_MEMBER_CODE);						// LD Üye Kodu
			String lwBranchCode = spIn.getAsString(PARAM_KEY_LW_BRANCH_CODE);						// LD Şube Kodu
			String contractNo = spIn.getAsString(PARAM_KEY_CONTRACT_NO);							// Sözleşme Numarası
			String quantity = spIn.getAsString(PARAM_KEY_QUANTITY);									// İşlem Adedi
			BigDecimal unitPrice = new BigDecimal(spIn.getAsString(PARAM_KEY_UNIT_PRICE)); 			// Birim Fiyatı
			BigDecimal amount = new BigDecimal(spIn.getAsString(PARAM_KEY_AMOUNT)); 				// İşlem Tutarı
			String registrationFee = spIn.getAsString(PARAM_KEY_REGISTRATION_FEE);					// Tescil Ücreti
			String compensateFund = spIn.getAsString(PARAM_KEY_COMPENSTATE_FUND);					// Tazmin Fonu
			String warehouseFee = spIn.getAsString(PARAM_KEY_WAREHOUSE_FEE);						// Depo Ücreti
			BigDecimal netAmount = new BigDecimal(spIn.getAsString(PARAM_KEY_NET_AMOUNT));			// Kesintiler Sonrası Net Tutar
			String invSellingMbrId = spIn.getAsString(PARAM_KEY_INV_SELLING_MBR_ID);				// Satıcı Üye Kodu
			String invBuyingMbrId = spIn.getAsString(PARAM_KEY_INV_BUYING_MBR_ID);					// Alıcı Üye Kodu

			/**
			 * Satıcı geçerlilik kontrolü yapılır. (OR44)
			 */
			USUtil.validateMember(KSPConstants.TURIB_KULLANICISI, invSellingMbrId, ELUS, PURPOSE_US95_ELUS_TRADE_DOCUMENT_CREATE, MICS_ELUS, SENDER);

			/**
			 * Alıcı geçerlilik kontrolü yapılır. (OR44)
			 */
			USUtil.validateMember(KSPConstants.TURIB_KULLANICISI, invBuyingMbrId, ELUS, PURPOSE_US95_ELUS_TRADE_DOCUMENT_CREATE, MICS_ELUS, RECEIVER);

			/**
			 * Satıcı için hesap geçerlilik kontrolü yapılır. (OR46)
			 */
			USUtil.validateAccount(KSPConstants.TURIB_KULLANICISI, ELUS, PURPOSE_US95_ELUS_TRADE_DOCUMENT_CREATE, invSellingMbrId, invSellingAccNo, SENDER);

			/**
			 * Alıcı için hesap geçerlilik kontrolü yapılır. (OR46)
			 */
			USUtil.validateAccount(KSPConstants.TURIB_KULLANICISI, ELUS, PURPOSE_US95_ELUS_TRADE_DOCUMENT_CREATE, invBuyingMbrId, invBuyingAccNo, RECEIVER);

			SP serviceSP = new SP();

			/**
			 * Satıcı için mernis geçerlilik kontrolü yapılır. (OR46)
			 */
			serviceSP.put(KSPParameterConstants.PARAM_KEY_MERNIS, sellingIdentityNo);
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
			String sellingInvestorOid = ServiceExecuter.executeInNewTx(serviceSP).getAsStringNotFound(KSPParameterConstants.PARAM_KEY_INV_OID);
			if (StringUtils.isEmpty(sellingInvestorOid)) {
				throw new KSPException(ErrorConstants.TM926_errorCode, "Satıcıya ait TC/VKN numarası sistemde tanımlı değil.");
			}

			serviceSP.clear();

			/**
			 * Alıcı için mernis geçerlilik kontrolü yapılır. (OR46)
			 */

			serviceSP.put(KSPParameterConstants.PARAM_KEY_MERNIS, buyingIdentityNo);
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
			String buyingInvestorOid = ServiceExecuter.executeInNewTx(serviceSP).getAsStringNotFound(KSPParameterConstants.PARAM_KEY_INV_OID);
			if (StringUtils.isEmpty(buyingInvestorOid)) {
				throw new KSPException(ErrorConstants.TM926_errorCode, "Alıcıya ait TC/VKN numarası sistemde tanımlı değil.");
			}

			/**
			 * ISIN Geçerlilik kontrolü yapılır. (OR40)
			 */
			USUtil.validateISIN(isin, MICS_ELUS, KSPConstants.TURIB_KULLANICISI, ELUS, PURPOSE_US95_ELUS_TRADE_DOCUMENT_CREATE);
			
			/**
			 * Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır. Hata Kodu : US38
			 */
			SP elusIsinSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);
			if (!elusIsinSP.existsKey(PARAM_KEY_ISIN_MIC_OID)) {
				throw new KSPException(ErrorConstants.US38_errorCode, "Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır.");
			}

			String comType = elusIsinSP.getAsStringNotFound(PARAM_KEY_COMM_TYPE);
			String branchCode = elusIsinSP.getAsStringNotFound(PARAM_KEY_BRANCH_CODE);
			String branchName = elusIsinSP.getAsStringNotFound(PARAM_KEY_BRANCH_NAME);
			String commClass = elusIsinSP.getAsStringNotFound(PARAM_KEY_COMM_CLASS);
			String commGroup = elusIsinSP.getAsStringNotFound(PARAM_KEY_COMM_GROUP);
			String commSubGroup = elusIsinSP.getAsStringNotFound(PARAM_KEY_COMM_SUBGROUP);
			String harvestDate = elusIsinSP.getAsStringNotFound(PARAM_KEY_HARVERST_DATE);
			
			SP requestSP = new SP();

			requestSP.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			requestSP.put(PARAM_KEY_SENDER_REFERENCE, senderReference);
			requestSP.put(PARAM_KEY_PROCESS_DATE, processDate);
			requestSP.put(PARAM_KEY_MEMBER_CODE, memberCode);
			requestSP.put(PARAM_KEY_INV_SELLING_OPERATION_NO, invSellingOperationNo);
			requestSP.put(PARAM_KEY_INV_SELLING_ACC_NO, invSellingAccNo);
			requestSP.put(PARAM_KEY_INV_BUYING_OPERATION_NO, invBuyingOperationNo);
			requestSP.put(PARAM_KEY_INV_BUYING_ACC_NO, invBuyingAccNo);
			requestSP.put(PARAM_KEY_BUYING_IDENTITY_NO, buyingIdentityNo);
			requestSP.put(PARAM_KEY_SELLING_IDENTIY_NO, sellingIdentityNo);
			requestSP.put(PARAM_KEY_ISIN, isin);
			requestSP.put(PARAM_KEY_LW_MEMBER_CODE, lwMemberCode);
			requestSP.put(PARAM_KEY_LW_BRANCH_CODE, lwBranchCode);
			requestSP.put(PARAM_KEY_CONTRACT_NO, contractNo);
			requestSP.put(PARAM_KEY_QUANTITY, quantity);
			requestSP.put(PARAM_KEY_UNIT_PRICE, unitPrice);
			requestSP.put(PARAM_KEY_AMOUNT, amount);
			requestSP.put(PARAM_KEY_REGISTRATION_FEE, registrationFee);
			requestSP.put(PARAM_KEY_COMPENSTATE_FUND, compensateFund);
			requestSP.put(PARAM_KEY_WAREHOUSE_FEE, warehouseFee);
			requestSP.put(PARAM_KEY_NET_AMOUNT, netAmount);
			requestSP.put(PARAM_KEY_INV_SELLING_MBR_ID, invSellingMbrId);
			requestSP.put(PARAM_KEY_INV_BUYING_MBR_ID, invBuyingMbrId);
			requestSP.put(PARAM_KEY_COMM_TYPE, comType);
			requestSP.put(PARAM_KEY_BRANCH_CODE, branchCode);
			requestSP.put(PARAM_KEY_BRANCH_NAME, branchName);
			requestSP.put(PARAM_KEY_COMM_CLASS, commClass);
			requestSP.put(PARAM_KEY_COMM_GROUP, commGroup);
			requestSP.put(PARAM_KEY_COMM_SUBGROUP, commSubGroup);
			requestSP.put(PARAM_KEY_HARVERST_DATE, harvestDate);

			String requestXml = requestSP.convertSPToXml();

			ElusTradeDocument elusTradeDocument = new ElusTradeDocument();

			elusTradeDocument.setSenderMember(senderMember);
			elusTradeDocument.setSenderReference(senderReference);
			elusTradeDocument.setProcessDate(processDate);
			elusTradeDocument.setMemberCode(memberCode);
			elusTradeDocument.setInvSellingOperationNo(invSellingOperationNo);
			elusTradeDocument.setInvSellingAccNo(invSellingAccNo);
			elusTradeDocument.setInvBuyingOperationNo(invBuyingOperationNo);
			elusTradeDocument.setInvBuyingAccNo(invBuyingAccNo);
			elusTradeDocument.setBuyingIdentityNo(buyingIdentityNo);
			elusTradeDocument.setSellingidentityNo(sellingIdentityNo);
			elusTradeDocument.setIsin(isin);
			elusTradeDocument.setLwMemberCode(lwMemberCode);
			elusTradeDocument.setLwBranchCode(lwBranchCode);
			elusTradeDocument.setContractNo(contractNo);
			elusTradeDocument.setQuantity(quantity);
			elusTradeDocument.setUnitPrice(unitPrice);
			elusTradeDocument.setAmount(amount);
			elusTradeDocument.setRegistrationFee(registrationFee);
			elusTradeDocument.setCompensateFund(compensateFund);
			elusTradeDocument.setWarehouseFee(warehouseFee);
			elusTradeDocument.setNetAmount(netAmount);
			elusTradeDocument.setSellingInvestorOid(sellingInvestorOid);
			elusTradeDocument.setBuyingInvestorOid(buyingInvestorOid);
			elusTradeDocument.setInvSellingMbrId(invSellingMbrId);
			elusTradeDocument.setInvBuyingMbrId(invBuyingMbrId);
			elusTradeDocument.setRequestXml(HibernateUtil.stringToClob(XmlUtil.formatXMLContent(requestXml)));
			elusTradeDocument.setIsDocumentCreate(false);
			elusTradeDocument.setOpStat(KSPConstants.ELUS_TRADE_DOC_REQUEST_INSERT);
			elusTradeDocument.setOpDate(new MKKDateTime().getDateTime());

			Session session = HibernateUtil.getSession();
			session.save(elusTradeDocument);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}