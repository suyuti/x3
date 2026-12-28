package tr.com.mkk.ksp.collateral.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_BAKIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CUM_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORANSAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RCV_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RCV_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SATIS_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SEND_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_SUB_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_MBR_ID_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.RT40;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlList;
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

/**
 * Aurora Alt Yapısı İle Rehin/Teminat satış ile İlgili İşlemler İçin Yazılmış Bir Sınıftır.
 * 
 * @author memek
 * @ex-author vdogan
 * @ex-author gerdogdu
 */
public class RT40AU extends AuroraScreenUI implements ErrorConstants {
	
	/**
	 * Ekran Üzerinden Rehin/Teminat satış işlevini gerçekletirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT40_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			int totalSize = inBag.getSize(PARAM_KEY_MKK_RT_TABLE);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (!isAmountZero(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_SATIS_ADET).toString())) {
					check = true;
					break;
				}
			}

			if (check) {
				if (!isAmountZero(inBag.get(PARAM_KEY_MKK_RT_CUM_AMOUNT).toString()))
					ExceptionHandler.throwCSException("Kümüle Adet veya Detay Adetleri Aynı Anda Girilemez");
			}
			else if (isAmountZero(inBag.get(PARAM_KEY_MKK_RT_CUM_AMOUNT).toString()))
				ExceptionHandler.throwCSException("Kümüle Adet veya Detay Adet Giriniz");

			// Gönderen Uye Kontrolu ...
			if (StringUtils.isEmpty(CollateralUtil.getMemberOid(inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_CODE).toString())))
				ExceptionHandler.throwCSException("Gönderen Üyeye ait Üye Kodu Bulunamadı!.");

			// ISIN-MIC Kontrolu...
			if (StringUtils.isEmpty(CollateralUtil.getDefinedIsinMicOid(inBag.get(PARAM_KEY_MKK_RT_ISIN).toString(), inBag.get(PARAM_KEY_MKK_RT_MIC).toString())))
				ExceptionHandler.throwCSException("Kıymet Kodu Bulunamadı!.");
			
			// Ek Tanim Kontrolu...
			if (StringUtils.isEmpty(CollateralUtil.getAddDefCodeOid(inBag.get(PARAM_KEY_MKK_RT_EK).toString())))
				ExceptionHandler.throwCSException("Ek Tanım Bulunamadı!.");

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT40_PURPOSE_SELL_ENTRY);

			CollateralUtil.checkUserAndAddDefCodeIsKF(spOut.getAsString(PARAM_KEY_SENDER_USER_OID), inBag.get(PARAM_KEY_MKK_RT_EK).toString());

			BigDecimal cumAmount = BigDecimal.ZERO;
			if (isAmountZero(inBag.get(PARAM_KEY_MKK_RT_CUM_AMOUNT).toString())) {
				for (int i = 0; i < totalSize; i++)
					cumAmount = addAmount(cumAmount, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_SATIS_ADET).toString());					
			}
			else 
				cumAmount = new BigDecimal(inBag.get(PARAM_KEY_MKK_RT_CUM_AMOUNT).toString());

			SP msgRelParam = new SP();
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_CODE).toString());// Alacakli
			msgRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, inBag.get(PARAM_KEY_MKK_RT_VALOR_DATE).toString());// Valör
			msgRelParam.put(PARAM_KEY_MKK_RT_SEND_MBR_CODE, inBag.get(PARAM_KEY_MKK_RT_SEND_MBR_CODE).toString());// Gönderen
			msgRelParam.put(PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO, inBag.get(PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO).toString());// Portfoy
			msgRelParam.put(PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO, inBag.get(PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO).toString());// Portfoy
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, inBag.get(PARAM_KEY_MKK_RT_TO_ACCOUNT).toString());// Alacakli
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inBag.get(PARAM_KEY_MKK_RT_TO_SUBACCOUNT).toString());// Saklama
			msgRelParam.put(PARAM_KEY_MKK_RT_REF, inBag.get(PARAM_KEY_MKK_RT_REF).toString());// RT
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			msgRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.get(PARAM_KEY_MSG_FUNCTION_OID).toString());// Gönderen

			SP tempSp = RT40.orderFreeCheck(msgRelParam);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_ENTRY);
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SEND_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_SEND_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_REF, msgRelParam.getAsString(PARAM_KEY_MKK_RT_REF));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.get(PARAM_KEY_MESSAGE_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MEMBER_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_TO_MEMBER_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACC_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_TO_ACC_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID, tempSp.getAsString(PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_VALUE_DATE, msgRelParam.get(PARAM_KEY_MKK_RT_VALOR_DATE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_CUM_AMOUNT, cumAmount.toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MIC, inBag.get(PARAM_KEY_MKK_RT_MIC).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_ISIN, inBag.get(PARAM_KEY_MKK_RT_ISIN).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_EK, inBag.get(PARAM_KEY_MKK_RT_EK).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO, msgRelParam.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO));
			orderRelParam.put(PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO, msgRelParam.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT40_PURPOSE_SELL_ENTRY);

			// Get Order Related Information
			if (!isAmountZero(inBag.get(PARAM_KEY_MKK_RT_CUM_AMOUNT).toString())) {

				double oran = Double.parseDouble(inBag.get(PARAM_KEY_MKK_RT_CUM_AMOUNT).toString()) / Double.parseDouble(inBag.get("MKK_RT_TOTAL_AMOUNT").toString());

				for (int i = 0; i < totalSize; i++) {
					orderRelParam.put(PARAM_KEY_MKK_RT_ORANSAL, true);
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MSG_SEQ_NO, Integer.toString(i + 1));
					orderRelParam.put(PARAM_KEY_MKK_RT_CUM_AMOUNT, inBag.get(PARAM_KEY_MKK_RT_CUM_AMOUNT).toString());
					if (!inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_NEDEN).toString().equals(""))
						orderRelParam.put(PARAM_KEY_MKK_RT_NEDEN, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_NEDEN).toString());
					if (!inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO).toString().equals(""))
						orderRelParam.put(PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO).toString());

					orderRelParam.put(PARAM_KEY_MKK_RT_SATIS_ADET, Double.parseDouble(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, "MKK_RT_BAKIYE").toString()) * oran);
					
					spOut = ServiceExecuter.execute(orderRelParam);
				}
			}
			else {
				for (int i = 0; i < totalSize; i++) {
					if (!isAmountZero(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_SATIS_ADET).toString())) {
						orderRelParam.put(PARAM_KEY_MKK_RT_ORANSAL, false);
						orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
						orderRelParam.put(PARAM_KEY_MKK_RT_MSG_SEQ_NO, Integer.toString(i + 1));

						if (!inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_NEDEN).toString().equals(""))
							orderRelParam.put(PARAM_KEY_MKK_RT_NEDEN, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_NEDEN).toString());

						if (!inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO).toString().equals(""))
							orderRelParam.put(PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO).toString());

						if (!inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_SATIS_ADET).toString().equals("0"))
							orderRelParam.put(PARAM_KEY_MKK_RT_SATIS_ADET, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_SATIS_ADET).toString());
						
						if (orderRelParam.getAsString(PARAM_KEY_MKK_RT_MIC).equals(KSPConstants.MICS_ELUS)
						        && !(orderRelParam.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO).equals( inBag.get(PARAM_KEY_MKK_RT_TABLE, i, "MKK_RT_RCV_ACC_NO").toString())
						                && orderRelParam.getAsString(PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO).equals(KSPConstants.ALT_HESAP_SERBEST)))
							throw new KSPException(ErrorConstants.RT72_errorCode, "Kıymet ELÜS ise sadece Rehin Alacaklı Hesabın SERBEST hesabına aktarım yapılabilir.");
						
						spOut = ServiceExecuter.execute(orderRelParam);
					}
				}
			}

			if (!spOut.isEmpty() && spOut.existsKey(PARAM_KEY_ORDER_TABLE, 0, PARAM_KEY_MKK_RT_MKK_MSJ_NO)) {
				spOut.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_APPROVE);
				spOut.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
				spOut.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
				spOut.put(PARAM_KEY_MKK_RT_MSG_ID_OID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				spOut.put(PARAM_KEY_MKK_RT_MSG_ID, orderRelParam.get(PARAM_KEY_MKK_RT_MSG_ID).toString());
				spOut.put(PARAM_KEY_ORDER_INDEX, 1);
				spOut.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, spOut.get(PARAM_KEY_ORDER_TABLE, 0, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
				spOut.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				spOut.put(PARAM_KEY_SENDER_REFERENCE, orderRelParam.getAsString(PARAM_KEY_SENDER_REFERENCE));
				spOut.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				spOut.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT40_PURPOSE_SELL_ENTRY);

				ServiceExecuter.execute(spOut);
			}

			createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile RT Satış İşlemleriniz Gerçekleştirilmiştir");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	private static BigDecimal addAmount(BigDecimal total, String amount) {
		return total.add(new BigDecimal(amount));
	}

	/**
	 * Ekran Tarafından Portföyü Aktarmak İçin Kullanılan Servistir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT40_FIND_SELL_PORTFOY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT40_FIND_SELL_PORTFOY)
	public static CSBag findSellPortfoy(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			createRemoteCallLog(inBag);
			
			String rcvMbrId          = inBag.get(PARAM_KEY_MKK_RT_RCV_MBR_ID).toString();
			String fromMbrId         = inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_ID).toString();
			String rcvAccountNo      = inBag.get(PARAM_KEY_MKK_RT_RCV_ACCOUNT).toString();
			String rcvSubAccountCode = inBag.get(PARAM_KEY_MKK_RT_RCV_SUBACCOUNT).toString();
			String referance         = inBag.get(PARAM_KEY_MKK_RT_CONTRACT_NO).toString();
			String mic               = inBag.get(PARAM_KEY_MKK_RT_MIC).toString();
			String isin              = inBag.get(PARAM_KEY_MKK_RT_ISIN).toString();
			String addDefCode        = inBag.get(PARAM_KEY_MKK_RT_EK).toString();
			
			if (StringUtils.isEmpty(fromMbrId))
				ExceptionHandler.throwCSException("Lütfen Gönderen Üye Kodunu Girerek Tekrar Deneyiniz!.");
			
			if (StringUtils.isEmpty(rcvMbrId))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Üye Kodunu Girerek Tekrar Deneyiniz!.");

			if (StringUtils.isEmpty(rcvAccountNo))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Hesap Numarasını Girerek Tekrar Deneyiniz!.");
			
			if (StringUtils.isEmpty(rcvSubAccountCode))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Alt Hesabı Girerek Tekrar Deneyiniz!.");
			
			if (StringUtils.isEmpty(mic))
				ExceptionHandler.throwCSException("Lütfen Mic Kodu Girerek Tekrar Deneyiniz!.");
			
			if (StringUtils.isEmpty(isin))
				ExceptionHandler.throwCSException("Lütfen Isın Kodu Girerek Tekrar Deneyiniz!.");

			if (StringUtils.isEmpty(addDefCode))
				ExceptionHandler.throwCSException("Lütfen Ek Tanım Kodu Girerek Tekrar Deneyiniz!.");
			
			referance = referance.trim();
			if (StringUtils.isEmpty(referance))
				referance = " ";
			
			String rcvAccountOid = CollateralUtil.getAccountOid(rcvMbrId, rcvAccountNo);
			if (StringUtils.isEmpty(rcvAccountOid))
				ExceptionHandler.throwCSException("Saklamacı Üyeye Ait Hesap Bulunamadı!.");

			String rcvSubAccountOid = CollateralUtil.getSubAccountOid(rcvSubAccountCode);
			if (StringUtils.isEmpty(rcvSubAccountOid))
				ExceptionHandler.throwCSException("Böyle Bir Alt Hesap Bulunamadı!.");

			String isinMicOid = CollateralUtil.getDefinedIsinMicOid(isin, mic);
			if (StringUtils.isEmpty(isinMicOid))
				ExceptionHandler.throwCSException("Kıymet Kodu Bulunamadı!.");

			String secAddDefOid = CollateralUtil.getAddDefCodeOid(addDefCode);
			if (StringUtils.isEmpty(secAddDefOid))
				ExceptionHandler.throwCSException("Ek Tanım Bulunamadı!.");

			String toMemberOid = CollateralUtil.getMemberOid(rcvMbrId);
			if (StringUtils.isEmpty(toMemberOid))
				ExceptionHandler.throwCSException("Saklamacı Üyeye ait Üye Kodu Bulunamadı!.");

			String fromMemberOid = CollateralUtil.getMemberOid(fromMbrId);
			if (StringUtils.isEmpty(fromMemberOid))
				ExceptionHandler.throwCSException("Gönderen Üyeye ait Üye Kodu Bulunamadı!.");
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList, plBalance                               ");
			queryBuilder.append("  from PlList plList, PlBalance plBalance              ");
			queryBuilder.append(" where plBalance.plOid               = plList.objid    ");
			queryBuilder.append("   and plBalance.plBalance           > 0               ");
			queryBuilder.append("   and plBalance.isinsMicOid         = :isinMicOid     ");
			queryBuilder.append("   and plBalance.secAdditionalDefOid = :addDefCodeOid  ");
			queryBuilder.append("   and plList.plContractno           = :plContractNo   ");
			queryBuilder.append("   and plList.rcvSubaccNoOid         = :rcvSubAccNoOid ");
			queryBuilder.append("   and plList.memberBySdrMbrIdOid    = :sdrMbrIdOid    ");
			queryBuilder.append("   and plList.memberByRcvMbrIdOid    = :rcvMbrIdOid    ");
			queryBuilder.append("   and plList.accountByPlRcvAccIdOid = :rcvAccIdOid    ");
			
			if (inBag.get(PARAM_KEY_MKK_RT_RCV_SUBACCOUNT).toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				queryBuilder.append(" and plList.accountByRcvAccIdOid =:rcvAccIdOid ");

			Session session = HibernateUtil.getSession();
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PL_CONTRACT_NO     , referance);
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID , rcvSubAccountOid);
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID     , toMemberOid);
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID     , fromMemberOid);
			query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID     , rcvAccountOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID       , isinMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID   , secAddDefOid);

			List<Object[]> list = query.list();

			int i = 0;
			PlList plList;
			PlBalance plBalance;
			String memberId;
			String mbrAccNo;
			for (Object[] rowData : list) {
				plList    = (PlList)    rowData[0];
				plBalance = (PlBalance) rowData[1];
				
				memberId = CollateralUtil.getMbrCodeFromOid(plList.getMemberBySdrMbrIdOid());
				mbrAccNo = CollateralUtil.getAccFromMbrAccOid(memberId, plList.getAccountBySdrAccIdOid());
				
				outBag.put(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_NEDEN            , plList.getPlReason());
				outBag.put(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_FROM_MEMBER      , memberId);
				outBag.put(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO, mbrAccNo);
				outBag.put(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_BAKIYE           , plBalance.getPlBalance().toString());
				outBag.put(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_RCV_ACC_NO       , rcvAccountNo);

				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	private static boolean isAmountZero(String amount) {
		return amount.equals("0") || amount.equals("0.000");
	}
}