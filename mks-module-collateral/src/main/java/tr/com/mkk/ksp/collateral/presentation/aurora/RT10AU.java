package tr.com.mkk.ksp.collateral.presentation.aurora;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_REQUEST_TYPE_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GERCEK_TUZEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GET_ALL_BALANCES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GORUNTU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_INSUFFICIENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_AD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_BAKIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MEMBER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_GERCEK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSGID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSJ_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_RCV_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REFERANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SOYAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.RT10;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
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
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * Rehin/Teminat Verme Talep Girişi İçin Yazılmış Bir Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT10AU extends AuroraScreenUI implements ErrorConstants, KSPConstants {

	/**
	 * Kaydetme işleminden önce yeterli balance olup olmadığını kontrol eden metod.
	 * 
	 * @author aguner
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT_IS_BALANCE_SUFFICIENT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT_IS_BALANCE_SUFFICIENT)
	public static CSBag isBalanceSufficient(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String isInsufficient = HAYIR;

		String senderMbrId = inBag.existsBagKey(PARAM_KEY_MKK_RT_FROM_MBR_CODE) ? inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_CODE).toString() : "";
		String rcvMbrId = inBag.existsBagKey(PARAM_KEY_MKK_RT_TO_MBR_CODE) ? inBag.get(PARAM_KEY_MKK_RT_TO_MBR_CODE).toString() : "";
		try {
			SP isMbrUpakSP = new SP();
			isMbrUpakSP.put(PARAM_KEY_SENDER_MEMBER, senderMbrId);
			isMbrUpakSP.put(PARAM_KEY_RECEIVER_MEMBER, rcvMbrId);
			isMbrUpakSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_IS_MBR_UPAK);
			isMbrUpakSP = ServiceExecuter.execute(isMbrUpakSP);
			boolean checkMic = isMbrUpakSP.get(PARAM_KEY_RESULT).toBoolean();

			// For CAST (Avoid direct or indirect remote calls inside a loop)
			SP inBagSP = SPUtil.copyCSBagToSP(inBag);
			
			for (int i = 0; i < inBagSP.getSize(PARAM_KEY_BALANCE_TABLE); i++) {
				if (inBagSP.get(PARAM_KEY_BALANCE_TABLE, i, PARAM_KEY_MKK_RT_ADET).toBigDecimal()
				        .compareTo(inBagSP.get(PARAM_KEY_BALANCE_TABLE, i, PARAM_KEY_MKK_RT_BAKIYE).toBigDecimal()) > 0) {

					isInsufficient = EVET;
					break;
				}

				if (inBagSP.get(PARAM_KEY_BALANCE_TABLE, i, PARAM_KEY_MKK_RT_ADET).toBigDecimal().compareTo(BigDecimal.ZERO) > 0 
						&& checkMic && !StringUtils.equals(KSPConstants.MICS_ELUS, inBagSP.get(PARAM_KEY_BALANCE_TABLE, i, PARAM_KEY_MKK_RT_MIC).toString()))
					throw new KSPException(ErrorConstants.RT73_errorCode, " Üye tipi ÜPAK ise işlem yapılacak kıymet ELÜS olmalıdır.");
			}
			
			outBag.put(PARAM_KEY_IS_INSUFFICIENT, isInsufficient);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	/**
	 * Ekran Üzerinden Kaydet Tuşunu Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT10_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP msgRelParam = new SP();
		SP orderRelParam = new SP();

		try {
			if (inBag.get(PARAM_KEY_MKK_RT_VALOR_DATE).toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Valör Tarihini Girerek Tekrar Deneyiniz.");

			if (inBag.get(PARAM_KEY_MKK_RT_PL_REASON).toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Rehin/Teminat Nedenini Girerek Tekrar Deneyiniz.");

			if (inBag.get(PARAM_KEY_MKK_RT_FROM_ACCOUNT).toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Gönderen Hesap Girerek Tekrar Deneyiniz.");

			if (inBag.get(PARAM_KEY_MKK_RT_TO_MBR_CODE).toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Üye Kodunu Girerek Tekrar Deneyiniz.");

			if (inBag.get(PARAM_KEY_MKK_RT_TO_ACCOUNT).toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Hesap Girerek Tekrar Deneyiniz.");

			if (inBag.get(PARAM_KEY_MKK_RT_TO_SUBACCOUNT).toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Alt Hesap Girerek Tekrar Deneyiniz.");

			int totalSize = inBag.getSize(PARAM_KEY_MKK_RT_TABLE);
			String request = inBag.get(PARAM_KEY_MKK_RT_REQUEST).toString();

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Rehin/Teminata Alıncak Kıymet Bilgilerini Girerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				// Adet Sıfırsa Almıyoruz
				if (!(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ADET).toString().equals("0") || inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ADET).toString().equals("0.000"))) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("Lütfen Kıymet Adeti Girerek Tekrar Deneyiniz");

			SP messageSP = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			String senderUserOid = messageSP.getAsString(MESSAGE_PARAM_SENDER_USER_OID);

			msgRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_CODE).toString());// Gönderen Üye Kodu
			msgRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, inBag.get(PARAM_KEY_MKK_RT_VALOR_DATE).toString());// Valör Tarihi
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, inBag.get(PARAM_KEY_MKK_RT_TO_MBR_CODE).toString());// Saklamacı Üye Kodu
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, inBag.get(PARAM_KEY_MKK_RT_TO_ACCOUNT).toString());// alacakli hesap
			msgRelParam.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, inBag.get(PARAM_KEY_MKK_RT_FROM_ACCOUNT).toString());// gonderen  hesap
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inBag.get(PARAM_KEY_MKK_RT_TO_SUBACCOUNT).toString());// Saklama Alt Hesabı
			msgRelParam.put(PARAM_KEY_MKK_RT_REF, inBag.get(PARAM_KEY_MKK_RT_REF).toString());// RT Referansı
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER, messageSP.getAsString(MESSAGE_PARAM_SENDER_USER));// Gönderen Kullanıcı
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, messageSP.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE));// Gönderen Üye

			SP tempSp = RT10.orderFreeCheck(msgRelParam);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_ENTRY);// Service
																			// Name
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, messageSP.getAsString(PARAM_KEY_SENDER_REFERENCE));
			orderRelParam.put(PARAM_KEY_MKK_RT_FROM_MEMBER_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_FROM_MEMBER_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MEMBER_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_TO_MEMBER_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_FROM_MEMBER_TYPE, tempSp.getAsString(PARAM_KEY_MKK_RT_FROM_MEMBER_TYPE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MEMBER_TYPE, tempSp.getAsString(PARAM_KEY_MKK_RT_TO_MEMBER_TYPE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACC_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_TO_ACC_OID)); // saklama hesap oid
			orderRelParam.put(PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO, tempSp.getAsString(PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO)); // saklama hesap
			orderRelParam.put(PARAM_KEY_MKK_RT_PL_RCV_ACC_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACC_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
			orderRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_REF, msgRelParam.getAsString(PARAM_KEY_MKK_RT_REF));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, messageSP.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, messageSP.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, messageSP.getAsString(MESSAGE_PARAM_SENDER_USER));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, messageSP.getAsString(PARAM_KEY_SENDER_MEMBER));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, messageSP.getAsString(PARAM_KEY_TYPE));
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, messageSP.getAsString(PARAM_KEY_PURPOSE));

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				// Adet Sıfırsa Almıyoruz
				if (!(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ADET).toString().equals("0")
						|| inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ADET).toString().equals("0.000"))) {

					orderRelParam.put(PARAM_KEY_MKK_RT_ORDER_NO, Integer.toString(i + 1));// Emir Sıra  NO
					orderRelParam.put(PARAM_KEY_MKK_RT_PL_REASON, inBag.get(PARAM_KEY_MKK_RT_PL_REASON).toString());// RT  Verme  Nedeni
					orderRelParam.put(PARAM_KEY_MKK_RT_MIC, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_MIC).toString());// Mic
					orderRelParam.put(PARAM_KEY_MKK_RT_ISIN, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ISIN).toString());// Isin
					orderRelParam.put(PARAM_KEY_MKK_RT_EK, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_EK).toString());// Ek Tanım
					orderRelParam.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, inBag.get(PARAM_KEY_MKK_RT_FROM_ACCOUNT).toString());// Gönderen Yatırımcı Hesap
					orderRelParam.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, inBag.get(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT).toString());// Gönderen Yatırımcı Alt Hesap
					orderRelParam.put(PARAM_KEY_MKK_RT_ADET, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ADET).toString());// Adet
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, inBag.get(PARAM_KEY_MKK_RT_EXP).toString());// Açıklama

					// Düzeltme Yapılmak İsteniyorsa
					if (request.equals(RT_REQUEST_TYPE_UPDATE)) {
						orderRelParam.put(PARAM_KEY_MKK_RT_MSGID, inBag.get(PARAM_KEY_MKK_RT_MSGID).toString());// Düzeltme Mesaj Id
						orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());// Düzeltme Emir Sıra No
					}
					
					// Check User and addDefCode Is KF then execute service in new transaction and get error desc if exists
					serviceResult = CollateralUtil.checkOrderParamExecuteServiceInNewTxWithoutException(orderRelParam, i);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile RT Giriş İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Ekran Tarafından Portföyü Aktarmak İçin Kullanılan Servistir.
	 * 
	 * @author vdogan
	 * @ex-author gerdogdu
	 * @param inBag
	 * @throws CSException
	 * @throws Exception
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT10_FIND_PORTFOY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT10_FIND_PORTFOY)
	public static CSBag findPortfoy(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tempSp = new SP();
		try {
			createRemoteCallLog(inBag);
			
			String mbrId = inBag.get(PARAM_KEY_MKK_RT_MBR_ID).toString();
			if (mbrId.equals("")) {
				ExceptionHandler.throwCSException("Lütfen Üye Kodunu Girerek Tekrar Deneyiniz.");
			}
			
			String accountNo = inBag.get(PARAM_KEY_MKK_RT_ACCOUNT).toString();
			if (accountNo.equals("")) {
				ExceptionHandler.throwCSException("Lütfen Hesap Numarasını Girerek Tekrar Deneyiniz.");
			}

			String subAccountCode = inBag.get(PARAM_KEY_MKK_RT_SUBACCOUNT).toString();
			if (subAccountCode.equals("")) {
				ExceptionHandler.throwCSException("Lütfen Alt Hesap Girerek Tekrar Deneyiniz.");
			}

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put(PARAM_KEY_MEMBER_ID, mbrId);
			tempSp.put(PARAM_KEY_ACC_NO, accountNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty()) {
				ExceptionHandler.throwCSException("Üyeye Ait Hesap Sistemde Bulunamadı.");
			}

			String accountOid = tempSp.getAsString(PARAM_KEY_ACC_OID);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, subAccountCode);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty()) {
				ExceptionHandler.throwCSException("Alt Hesap Sistemde Bulunamadı.");
			}

			String subAccountOid = tempSp.getAsString(QUERY_PARAM_SUB_ACC_OID);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put(PARAM_KEY_GET_ALL_BALANCES, "");
			tempSp.put(PARAM_KEY_ACCOUNT_OID, accountOid);
			tempSp.put(PARAM_KEY_SUBACCOUNT_OID, subAccountOid);
			tempSp = ServiceExecuter.execute(tempSp);
			int i = tempSp.getSize(PARAM_KEY_BALANCE);
			int row = 0;
			SP isinSp = new SP();
			for (int j = 0; j < i; j++) {
				if (!tempSp.get(PARAM_KEY_BALANCE, j, PARAM_KEY_BALANCE).toString().equals("0")) {
					isinSp.clear();
					isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					isinSp.put(PARAM_KEY_ISIN_MIC_OID, tempSp.get(PARAM_KEY_BALANCE, j, PARAM_KEY_ISIN_MIC_OID).toString());
					isinSp = ServiceExecuter.execute(isinSp);
					if (!isinSp.isEmpty()) {
						outBag.put(PARAM_KEY_MKK_RT_TABLE, row, PARAM_KEY_MKK_RT_MIC, isinSp.get(PARAM_KEY_MIC).toString());
						outBag.put(PARAM_KEY_MKK_RT_TABLE, row, PARAM_KEY_MKK_RT_ISIN, isinSp.get(PARAM_KEY_ISIN).toString());
					}
					else
						ExceptionHandler.throwCSException("Kıymet ve Ek Tanıma Ait Kayıt Sistemde Bulunamadı.");

					isinSp.clear();
					isinSp.put(PARAM_KEY_ADD_DEF_OID, tempSp.get(PARAM_KEY_BALANCE, j, PARAM_KEY_ADD_DEF_CODE_OID).toString());
					isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
					isinSp = ServiceExecuter.execute(isinSp);
					if (!isinSp.isEmpty())
						outBag.put(PARAM_KEY_MKK_RT_TABLE, row, PARAM_KEY_MKK_RT_EK, isinSp.get(PARAM_KEY_ADD_DEF_CODE).toString());
					else
						ExceptionHandler.throwCSException("Ek Tanım Koduna Ait Kayıt Sistemde Bulunamadı.");
					
					outBag.put(PARAM_KEY_MKK_RT_TABLE, row, PARAM_KEY_MKK_RT_BAKIYE, tempSp.get(PARAM_KEY_BALANCE, j, PARAM_KEY_BALANCE).toString());
					row++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	
		return outBag;
	}

	/**
	 * Onaylanacak veya İptal Edilecek Olan Emir Listesindeki Kayıtları Ekrana Getirir.
	 * 
	 * @author vdogan
	 * @ex-author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT10_SHOW_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT10_SHOW_DETAIL)
	public static CSBag showRtDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String plEntryOid = inBag.get(PARAM_KEY_MKK_RT_OID).toString();
			
			Query<PlEntry> query = session.createQuery("select pl from PlEntry pl where pl.objid =:objid and pl.altArtFlag is null ");
			query.setParameter("objid", plEntryOid);
			List<PlEntry> list = query.list();

			PlEntry plEntry;
			String valorTarihi = null;
			String mesajDate = null;
			String mesajNo = null;
			String emirSiraNo = null;
			String mic = null;
			String isin = null;
			String ekTanim = null;
			String fromMember = null;
			String fromAccount = null;
			String fromSub = null;
			String adet = null;
			String toMember = null;
			String toAccount = null;
			String toSub = null;
			String expl = null;
			String contractNo = null;
			String reason = null;
			String fromMemberName = null;
			String toMemberName = null;

			if (!list.isEmpty()) {
				plEntry = list.get(0);
				
				SP tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				tempSp.put(PARAM_KEY_MESSAGE_OID, plEntry.getMsgIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mesajDate = tempSp.get(KSPConstants.MESSAGE_PARAM_PREPARATION_DATE).toString();
					mesajNo = tempSp.get(KSPConstants.MESSAGE_PARAM_MESSAGE_ID).toString();
				}
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Mesaj Sistemde Bulunamadı.");

				// Valor Tarihi
				valorTarihi = plEntry.getValorDate();
				// Emir Sıra No
				emirSiraNo = String.valueOf(plEntry.getMsgSeqNo());

				// Mic,isin
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, plEntry.getIsinsMicOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mic = tempSp.get(PARAM_KEY_MIC).toString();
					isin = tempSp.get(PARAM_KEY_ISIN).toString();
				}
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Kıymet Sistemde Bulunamadı.");

				// Ek Tanim
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put(PARAM_KEY_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					ekTanim = tempSp.get(PARAM_KEY_ADD_DEF_CODE).toString();
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Ek Tanım Sistemde Bulunamadı.");

				// Gönderen Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(PARAM_KEY_OID, plEntry.getMemberBySdrMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromMember = tempSp.get(PARAM_KEY_MBR_ID).toString();
					fromMemberName = tempSp.get(PARAM_KEY_MBR_TITLE).toString();
				}
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Gönderen Üye Sistemde Bulunamadı.");

				// Gönderen Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromAccount = tempSp.get(PARAM_KEY_ACC_NO).toString();
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Gönderen Hesap Sistemde Bulunamadı.");

				// Gönderen Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getSdrSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromSub = tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString();
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Gönderen Alt Hesap Sistemde Bulunamadı.");

				// Adet Bilgisi
				adet = plEntry.getAmount().toString();

				// Alan Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(PARAM_KEY_OID, plEntry.getMemberByRcvMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toMember = tempSp.get(PARAM_KEY_MBR_ID).toString();
					toMemberName = tempSp.get(PARAM_KEY_MBR_TITLE).toString();
				}
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Saklamacı Üye Sistemde Bulunamadı.");

				// Alan Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plEntry.getAccountByPlRcvAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					toAccount = tempSp.get(PARAM_KEY_ACC_NO).toString();
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Saklama Hesabı Sistemde Bulunamadı.");

				// Alan Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getRcvSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					toSub = tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString();
				else
					ExceptionHandler.throwCSException("İlgili Kayıttaki Saklama Alt Hesabı Sistemde Bulunamadı.");

				// Açıklama
				expl = plEntry.getPlComment();
				// Referans
				contractNo = plEntry.getPlContractno();
				// Reason
				reason = plEntry.getPlReason();

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				tempSp.put(PARAM_KEY_ACCOUNT_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp.put(PARAM_KEY_SUBACCOUNT_OID, plEntry.getSdrSubaccNoOid());
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, plEntry.getIsinsMicOid());
				tempSp.put(PARAM_KEY_ADD_DEF_CODE_OID, plEntry.getSecAdditionalDefOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.get(PARAM_KEY_BALANCE_COUNT).toInteger() != 0)
					outBag.put(PARAM_KEY_MKK_RT_BAKIYE, tempSp.getAsString(PARAM_KEY_BALANCE));
				
				outBag.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, mesajNo);
				outBag.put(PARAM_KEY_MKK_RT_MSJ_DATE, mesajDate);
				outBag.put(PARAM_KEY_MKK_RT_VALOR_DATE, valorTarihi);
				outBag.put(PARAM_KEY_MKK_RT_REFERANS, contractNo);
				outBag.put(PARAM_KEY_MKK_RT_REASON, reason);
				outBag.put(PARAM_KEY_MKK_RT_SENDER, fromMember);
				outBag.put(PARAM_KEY_MKK_RT_SENDER_ACCOUNT, fromAccount);
				outBag.put(PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT, fromSub);
				outBag.put(PARAM_KEY_MKK_RT_RECEIVER, toMember);
				outBag.put(PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO, toAccount);
				outBag.put(PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, toSub);
				outBag.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, emirSiraNo);
				outBag.put(PARAM_KEY_MKK_RT_MIC, mic);
				outBag.put(PARAM_KEY_MKK_RT_ISIN, isin);
				outBag.put(PARAM_KEY_MKK_RT_EK_TANIM, ekTanim);
				outBag.put(PARAM_KEY_MKK_RT_AMOUNT, adet);
				outBag.put(PARAM_KEY_MKK_RT_ACIKLAMA, expl);
				outBag.put(PARAM_KEY_MKK_RT_TO_MEMBER_NAME, toMemberName);
				outBag.put(PARAM_KEY_MKK_RT_FROM_MEMBER_NAME, fromMemberName);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekranda Girilmiş Olan Hesap Bilgilerini Döner.
	 * 
	 * @author vdogan
	 * @ex-author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT_FIND_INV_BY_ACC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT_FIND_INV_BY_ACC)
	public static CSBag findInvestorByAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP tempSp = new SP();
			String mbrId = inBag.get(PARAM_KEY_MKK_RT_UYE_KODU).toString();
			String mbrAccNo = inBag.get(PARAM_KEY_MKK_RT_HESAP_NO).toString();
			String senderMember = inBag.get(PARAM_KEY_MKK_RT_SENDER).toString();

			if (mbrId.equals(""))
				ExceptionHandler.throwCSException("Lütfen Üye Kodunu Giriniz");

			if (mbrAccNo.equals(""))
				ExceptionHandler.throwCSException("Lütfen Hesap Numarasını Giriniz");

			tempSp.setServiceName(MksServiceEnum.KT_GET_MEMBER_TRANSFER_POLICY);
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_RECEIVER_MEMBER, mbrId);
			tempSp = ServiceExecuter.execute(tempSp);

			if (tempSp.getAsString("ISIM_GORUNTULENSIN_MI").equals("1")) {
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
				tempSp.put(PARAM_KEY_MEMBER_ID, mbrId);
				tempSp.put(PARAM_KEY_ACC_NO, mbrAccNo);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					if (tempSp.getSize(PARAM_KEY_LIST) == 1) {
						outBag.put(PARAM_KEY_MKK_RT_AD, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_FIRST_NAME));
						outBag.put(PARAM_KEY_MKK_RT_SOYAD, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_LAST_NAME));
						outBag.put(PARAM_KEY_MKK_RT_GERCEK, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_GERCEK_TUZEL));
						outBag.put(PARAM_KEY_MKK_RT_TITLE, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_TITLE));
						outBag.put(PARAM_KEY_MKK_RT_MUS, "TEKİL");
						outBag.put(PARAM_KEY_GORUNTU, 1);

					}
					else {
						outBag.put(PARAM_KEY_MKK_RT_AD, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_FIRST_NAME));
						outBag.put(PARAM_KEY_MKK_RT_SOYAD, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_LAST_NAME));
						outBag.put(PARAM_KEY_MKK_RT_GERCEK, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_GERCEK_TUZEL));
						outBag.put(PARAM_KEY_MKK_RT_TITLE, tempSp.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_TITLE));
						outBag.put(PARAM_KEY_MKK_RT_MUS, "MÜŞTEREK");
						outBag.put(PARAM_KEY_GORUNTU, 1);
					}
				}
				else
					ExceptionHandler.throwCSException("Bu Üyeye Ait Hesap Numarası Tanımlı Değil. Lütfen Hesap Numarasını Düzeltip Tekrar Deneyiniz");
			}
			else {
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
				tempSp.put(PARAM_KEY_MEMBER_ID, mbrId);
				tempSp.put(PARAM_KEY_ACC_NO, mbrAccNo);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					outBag.put(PARAM_KEY_GORUNTU, 0);
				}
				else
					ExceptionHandler.throwCSException("Bu Üyeye Ait Hesap Numarası Tanımlı Değil. Lütfen Hesap Numarasını Düzeltip Tekrar Deneyiniz");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}