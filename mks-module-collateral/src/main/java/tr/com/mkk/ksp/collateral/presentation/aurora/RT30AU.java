package tr.com.mkk.ksp.collateral.presentation.aurora;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_REQUEST_TYPE_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_ART_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODIAN_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODIAN_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODIAN_SUB_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_BAKIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CEKILECEK_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CHOICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSGID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_VEREN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_RCV_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_SUB_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressBalance;

/**
 * REhin/Teminat çıkış işlemleri için yazılmış bir sınıftır
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT30AU extends AuroraScreenUI implements ErrorConstants, KSPConstants {

	/**
	 * Ekran üzerinden Rehin/Teminat çıkış işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT30_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			int totalSize = inBag.getSize(PARAM_KEY_MKK_RT_TABLE);
			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Çekilecek Kıymet Detayını Girerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (!(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0")
						|| inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0.000"))) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlemi Gerçekleştirmek İçin Kıymet Detayına Adet Giriniz");

			SP messageSP = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);

			SP msgRelParam = new SP();
			msgRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_CODE).toString());// Gönderen
			msgRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, inBag.get(PARAM_KEY_MKK_RT_VALOR_DATE).toString());// Valör
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, inBag.get(PARAM_KEY_MKK_RT_TO_MBR_CODE).toString());// Saklamacı
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, inBag.get(PARAM_KEY_MKK_RT_TO_ACCOUNT).toString());// Alacakli
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inBag.get(PARAM_KEY_MKK_RT_TO_SUBACCOUNT).toString());// Saklama
			msgRelParam.put(PARAM_KEY_MKK_RT_REF, inBag.get(PARAM_KEY_MKK_RT_REF).toString());// RT
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			String mbrCode    = inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_CODE).toString();// Gönderen
			String valueDate  = inBag.get(PARAM_KEY_MKK_RT_VALOR_DATE).toString();// Valör
			String csdMbrCode = inBag.get(PARAM_KEY_MKK_RT_TO_MBR_CODE).toString();// Saklamacı
			String toAccNo    = inBag.get(PARAM_KEY_MKK_RT_TO_ACCOUNT).toString();// SAKLAMA

			String senderUserOid = messageSP.getAsString(MESSAGE_PARAM_SENDER_USER_OID);
			String userType      = messageSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);

			askForPrivilage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT30_PURPOSE_EXIT_ENTRY, true);

			// Gönderen Üye Kontrol İşlemleri
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);
			tempSp.put(PARAM_KEY_MEMBER_ID, mbrCode);
			ServiceExecuter.execute(tempSp);

			// Saklamacı Üye Kontrol İşlemleri
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.RECEIVER);
			tempSp.put(PARAM_KEY_MEMBER_ID, csdMbrCode);
			ServiceExecuter.execute(tempSp);

			// Valor Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valueDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihe Eşit Olmalıdır");

			// Saklama Hesabı Kontrol İşlemleri
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.RECEIVER);
			tempSp.put(PARAM_KEY_MEMBER_ID, csdMbrCode);
			tempSp.put(PARAM_KEY_ACC_NO, toAccNo);
			ServiceExecuter.execute(tempSp);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_DISTRESS_PL_ENTRY);
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
			orderRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_REF, msgRelParam.getAsString(PARAM_KEY_MKK_RT_REF));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, messageSP.get(PARAM_KEY_MSG_FUNCTION_OID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);

			String request = inBag.get(PARAM_KEY_MKK_RT_REQUEST).toString();// Update or New
			
			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (!(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0")
						|| inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0.000"))) {
					
					orderRelParam.put(PARAM_KEY_MKK_RT_ORDER_NO, Integer.toString(i + 1));// Emir Sıra Numarası
					orderRelParam.put(PARAM_KEY_MKK_RT_NEDEN, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_NEDEN).toString());// RT Verme  Nedeni
					orderRelParam.put(PARAM_KEY_MKK_RT_MIC, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_MIC).toString());// MIC
					orderRelParam.put(PARAM_KEY_MKK_RT_ISIN, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ISIN).toString());// ISIN
					orderRelParam.put(PARAM_KEY_MKK_RT_EK_TANIM, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_EK_TANIM).toString());// Ek Tanım
					orderRelParam.put(PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO).toString());// Gönderen Yatırımcı  Hesabı
					orderRelParam.put(PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO).toString());// Gönderen Yatırımcı Alt Hesap
					orderRelParam.put(PARAM_KEY_MKK_RT_CEKILECEK_ADET, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString());// Adet
					orderRelParam.put(PARAM_KEY_DIST_LIST_OID, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_DIST_LIST_OID).toString());// Adet
					orderRelParam.put(PARAM_KEY_ALT_ART_FLAG, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_ALT_ART_FLAG).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, inBag.get(PARAM_KEY_MKK_RT_EXP).toString());// Açıklama

					if (request.equals(RT_REQUEST_TYPE_UPDATE)) {
						orderRelParam.put(PARAM_KEY_MKK_RT_MSGID, inBag.get(PARAM_KEY_MKK_RT_MSGID).toString());
						orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					}
					
					// Check User and addDefCode Is KF then execute service in new transaction and get error desc if exists
					serviceResult = CollateralUtil.checkKFControlAndExecuteServiceInNewTxWithoutException(orderRelParam, senderUserOid, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_EK_TANIM).toString(), i);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile RT Çıkış İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
	
		return outBag;
	}

	/**
	 * MKK_RT30_TRANSFER_LIST Hacizli Kıymet Rehin Teminat kayıtlarını ekrana getiren servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws Exception
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT30_TRANSFER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT30_TRANSFER_LIST)
	public static CSBag transferList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		CollateralUtil.validateTransfer2PortfolioForRT2030(inBag);

		try {
			SP tempSp = new SP();
			
			Session session = HibernateUtil.getSession();

			createRemoteCallLog(inBag);
			
			// Get Related Information from The Bag
			String csdMemberCode = inBag.get(PARAM_KEY_CUSTODIAN_MEMBER_CODE).toString().trim();
			String csdAccountNumber = inBag.get(PARAM_KEY_CUSTODIAN_ACCOUNT_NUMBER).toString().trim();
			String csdSubAccountNumber = inBag.get(PARAM_KEY_CUSTODIAN_SUB_ACCOUNT_NUMBER).toString().trim();
			String memberCode = inBag.get(PARAM_KEY_MEMBER_CODE).toString().trim();
			String plContractNo = inBag.get(PARAM_KEY_REFERENCE).toString().trim();
			String sndAccNo = inBag.get(PARAM_KEY_RT_VEREN_HESAP).toString().trim();

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put(PARAM_KEY_ACC_NO, csdAccountNumber);
			tempSp.put(PARAM_KEY_MEMBER_ID, csdMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String plRcvAccIdOid = "";
			if (!tempSp.isEmpty())
				plRcvAccIdOid = tempSp.get(PARAM_KEY_ACC_OID).toString();
			else
				ExceptionHandler.throwCSException("Saklama Hesabı bulunamadı!");

			String rcvSubAccNoOid = "";
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, csdSubAccountNumber);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty()) {
				ExceptionHandler.throwCSException("Saklama Alt Hesabı bulunamadı!");
			}
			else
				rcvSubAccNoOid = tempSp.get(QUERY_PARAM_SUB_ACC_OID).toString();

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(PARAM_KEY_MEMBER_ID, csdMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String rcvMbrIdOid = "";
			if (tempSp.isEmpty())
				ExceptionHandler.throwCSException("Saklamacı Üye Bulunamadı");
			else
				rcvMbrIdOid = tempSp.get(PARAM_KEY_MBR_OID).toString();

			String senderMbrOid = "";
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(PARAM_KEY_MEMBER_ID, memberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				ExceptionHandler.throwCSException("Gönderen Üye Bulunamadı");
			else
				senderMbrOid = tempSp.get(PARAM_KEY_MBR_OID).toString();

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put(PARAM_KEY_ACC_NO, sndAccNo);
			tempSp.put(PARAM_KEY_MEMBER_ID, memberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String sdrAccIdOid = "";
			if (!tempSp.isEmpty())
				sdrAccIdOid = tempSp.get(PARAM_KEY_ACC_OID).toString();
			else
				ExceptionHandler.throwCSException("RT Veren Hesabı bulunamadı!");

			if (plContractNo.trim().equals(""))
				plContractNo = " ";
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select dl.referenceNo, dl.objid , ple,db, plb.altArtFlag from PlList ple,PlBalance plb, DistressBalance db,DistressList dl ");
			queryBuilder.append(" where ple.memberByRcvMbrIdOid=:rcvMbrIdOid  ");
			queryBuilder.append("   and plb.plOid                  = ple.objid  ");
			queryBuilder.append("   and plb.isinsMicOid            = db.isinsMicOid  ");
			queryBuilder.append("   and plb.secAdditionalDefOid    = db.secAddDefOid  ");
			queryBuilder.append("   and db.distListOid             = dl.objid  ");
			queryBuilder.append("   and dl.plListOid               = ple.objid  ");
			queryBuilder.append("   and ple.accountBySdrAccIdOid   = :sdrAccIdOid  ");
			queryBuilder.append("   and ple.accountByPlRcvAccIdOid = :plRcvAccIdOid  ");
			queryBuilder.append("   and ple.rcvSubaccNoOid         = :rcvSubAccNoOid  ");
			queryBuilder.append("   and ple.memberBySdrMbrIdOid    = :senderMbrOid  ");
			queryBuilder.append("   and ple.plContractno           = :plContractNo  ");
			queryBuilder.append("   and db.amount > 0 ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID    , rcvMbrIdOid);
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, rcvSubAccNoOid);
			query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID , plRcvAccIdOid);
			query.setParameter(QUERY_PARAM_SDR_ACC_ID_OID    , sdrAccIdOid);
			query.setParameter(QUERY_PARAM_SENDER_MBR_OID    , senderMbrOid);
			query.setParameter(QUERY_PARAM_PL_CONTRACT_NO    , plContractNo);
			List<Object[]> resultList = query.list();

			int index = 0;
			for (Object[] obj : resultList) {
				String refNo = obj[0].toString();
				String dlOid = obj[1].toString();
				PlList plList = (PlList) obj[2];
				DistressBalance db = (DistressBalance) obj[3];
				String altArtFlag = null != obj[4] ? obj[4].toString() : "";
				
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plList.getAccountBySdrAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				String senderAccountNo = "";
				if (!tempSp.isEmpty())
					senderAccountNo = tempSp.get(PARAM_KEY_ACC_NO).toString();

				String senderMbrId = tempSp.get(PARAM_KEY_MEMBER_ID).toString();

				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_CHOICE, 0);
				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO, senderAccountNo);
				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_NEDEN, plList.getPlReason());
				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_HC_REFERENCE_NO, refNo);
				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_DIST_LIST_OID, dlOid);
				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_ALT_ART_FLAG, altArtFlag);

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_MEMBER_ID, senderMbrId);
				tempSp.put(PARAM_KEY_ACC_NO, senderAccountNo);
				tempSp = ServiceExecuter.execute(tempSp);
				String senderTitle = "";
				if (!tempSp.isEmpty())
					senderTitle = tempSp.getAsString(PARAM_KEY_TITLE);

				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_SENDER_TITLE, senderTitle);

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, db.getIsinsMicOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.isEmpty()) {
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_MIC, "");
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_ISIN, "");
				}
				else {
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_MIC, tempSp.get(PARAM_KEY_MIC).toString());
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_ISIN, tempSp.get(PARAM_KEY_ISIN).toString());
				}

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put(PARAM_KEY_ADD_DEF_OID, db.getSecAddDefOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.isEmpty())
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_EK_TANIM, "");
				else
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_EK_TANIM, tempSp.get(PARAM_KEY_ADD_DEF_CODE).toString());

				outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_BAKIYE, db.getAmount().toString());

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plList.getSdrSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.isEmpty())
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, "");
				else
					outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString());

				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}