package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EVET;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HISSE_SENEDI_PIYASASI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MICS_XIST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NDAY_BEFORE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_ONAY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_TYPE_GIRIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BAN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETT_DATE_MINUS_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETT_DATE_MINUS_2;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;

public class BP74AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP74_EXCHANGE_BAN_BALANCE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP74_EXCHANGE_BAN_LIST)
	public static CSBag getExchangeBanBalanceList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String mbrID          = inBag.get(PARAM_KEY_MBR_ID).toString();
			String mbrAccNo       = inBag.get(PARAM_KEY_MBR_ACC_NO).toString();
			String isin           = inBag.get(PARAM_KEY_ISIN).toString();
			String settlementDate = inBag.get(PARAM_KEY_SETTLEMENT_DATE).toString();
			String settDateMinus1 = SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(settlementDate, MICS_XIST, HISSE_SENEDI_PIYASASI, NDAY_BEFORE, 1);
			String settDateMinus2 = SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(settlementDate, MICS_XIST, HISSE_SENEDI_PIYASASI, NDAY_BEFORE, 2);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT SA.SUB_ACC_CODE,                         ");
			queryBuilder.append("       SADOLD.ADD_DEF_CODE OLD_ADD_DEF_CODE,    ");
			queryBuilder.append("       SADNEW.ADD_DEF_CODE NEW_ADD_DEF_CODE,    ");
			queryBuilder.append("       EBB.BALANCE                              ");
			queryBuilder.append("  FROM EXCH_BAN_BALANCE_LOGS EBB,               ");
			queryBuilder.append("       EXCHANGE_BANS EB,                        ");
			queryBuilder.append("       MEMBERS M,                               ");
			queryBuilder.append("       ACCS_IN_MBRS AIM,                        ");
			queryBuilder.append("       ISINS I,                                 ");
			queryBuilder.append("       ISINS_MICS IM,                           ");
			queryBuilder.append("       SUB_ACCOUNTS SA,                         ");
			queryBuilder.append("       SEC_ADDITIONAL_DEFS SADOLD,              ");
			queryBuilder.append("       SEC_ADDITIONAL_DEFS SADNEW               ");
			queryBuilder.append(" WHERE EBB.EXCH_BAN_OID = EB.OBJID              ");
			queryBuilder.append("   AND EBB.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID  ");
			queryBuilder.append("   AND AIM.MBR_ID_OID = M.OBJID                 ");
			queryBuilder.append("   AND EBB.ISIN_MIC_OID = IM.OBJID              ");
			queryBuilder.append("   AND IM.ISIN_OID = I.OBJID                    ");
			queryBuilder.append("   AND EBB.SUB_ACC_CODE_OID = SA.OBJID          ");
			queryBuilder.append("   AND EBB.OLD_ADD_DEF_CODE_OID = SADOLD.OBJID  ");
			queryBuilder.append("   AND EBB.NEW_ADD_DEF_CODE_OID = SADNEW.OBJID  ");
			queryBuilder.append("   AND EBB.RECORD_STATUS    = 'A'               ");
			queryBuilder.append("   AND EB.RECORD_STATUS     = 'A'               ");
			queryBuilder.append("   AND M.RECORD_STATUS      = 'A'               ");
			queryBuilder.append("   AND AIM.RECORD_STATUS    = 'A'               ");
			queryBuilder.append("   AND I.RECORD_STATUS      = 'A'               ");
			queryBuilder.append("   AND IM.RECORD_STATUS     = 'A'               ");
			queryBuilder.append("   AND SA.RECORD_STATUS     = 'A'               ");
			queryBuilder.append("   AND SADOLD.RECORD_STATUS = 'A'               ");
			queryBuilder.append("   AND SADNEW.RECORD_STATUS = 'A'               ");
			queryBuilder.append("   AND EBB.OP_TYPE          = :opType           ");
			queryBuilder.append("   AND EB.OP_STAT           = :opStat           ");
			queryBuilder.append("   AND EB.BAN_OP_STAT       = :banStat          ");
			queryBuilder.append("   AND M.MBR_ID             = :mbrId            ");
			queryBuilder.append("   AND (EB.BAN_START_DATE = TO_DATE (:settDateMinus1, 'YYYYMMDD') OR  EB.BAN_START_DATE=TO_DATE (:settDateMinus2, 'YYYYMMDD') ) ");
		
			if(StringUtils.isNotBlank(mbrAccNo))
				queryBuilder.append(" AND AIM.MBR_ACC_NO = :mbrAccNo ");
			
			if(StringUtils.isNotBlank(isin))
				queryBuilder.append(" AND I.ISIN = :isin ");
			
			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT          , OP_STAT_ONAY);
			query.setParameter(QUERY_PARAM_BAN_STAT         , EVET);
			query.setParameter(QUERY_PARAM_OP_TYPE          , OP_TYPE_GIRIS);
			query.setParameter(QUERY_PARAM_MBR_ID           , mbrID);
			query.setParameter(QUERY_PARAM_SETT_DATE_MINUS_1, settDateMinus1);
			query.setParameter(QUERY_PARAM_SETT_DATE_MINUS_2, settDateMinus2);
			
			if(StringUtils.isNotBlank(mbrAccNo))
				query.setParameter(QUERY_PARAM_MBR_ACC_NO, mbrAccNo);
			
			if(StringUtils.isNotBlank(isin))
				query.setParameter(QUERY_PARAM_ISIN, isin);
			
			List<Object[]> resultList = query.list();
			
			int index = 0;
			for (Object[] rowValue : resultList) {
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_SUB_ACC_CODE     , Tools.defaultEmptyIfNull(rowValue[0]));
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_OLD_ADD_DEF_CODE , Tools.defaultEmptyIfNull(rowValue[1]));
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_NEW_ADD_DEF_CODE , Tools.defaultEmptyIfNull(rowValue[2]));
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_AMOUNT           , String.valueOf(rowValue[3]));
				
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP74_PROCESS_TRADE_TRANSFORM)
	public static CSBag processTradeTransform(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String purpose = "";
			MksServiceEnum mksService;
			
			switch (inBag.get(KSPParameterConstants.PARAM_KEY_OP_TYPE).toString()) {
			case KSPConstants.BP_FIRST_ACCEPT: // Kabul Giriş
				purpose = UnknownShareConstants.PURPOSE_BP74_TRADE_TRANSFORM_FIRST_ACCEPT;
				mksService = MksServiceEnum.BP74_TRADE_TRANSFORM_FIRST_ACCEPT;
				break;
			case KSPConstants.BP_ACCEPT:       // Kabul Onay
				purpose = UnknownShareConstants.PURPOSE_BP74_TRADE_TRANSFORM_ACCEPT;
				mksService = MksServiceEnum.BP74_TRADE_TRANSFORM_ACCEPT;
				break;
			case KSPConstants.BP_FIRST_REFUSE: // Red Giriş
				purpose = UnknownShareConstants.PURPOSE_BP74_TRADE_TRANSFORM_FIRST_REFUSE;
				mksService = MksServiceEnum.BP74_TRADE_TRANSFORM_FIRST_REFUSE;
				break;
			case KSPConstants.BP_REFUSE:       // Red Onay
				purpose = UnknownShareConstants.PURPOSE_BP74_TRADE_TRANSFORM_REFUSE;
				mksService = MksServiceEnum.BP74_TRADE_TRANSFORM_REFUSE;
				break;
			default:                           // İptal 
				purpose = UnknownShareConstants.PURPOSE_BP74_TRADE_TRANSFORM_CANCEL;
				mksService = MksServiceEnum.BP74_TRADE_TRANSFORM_CANCEL;
				break;
			}
			
			SP messageSP = createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, purpose);
			
			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(mksService);
			
			boolean isSelected = false;
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_LIST); i++) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_CHECK).toBoolean()) {
					serviceSP.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());
					errorBuilder.append(UnknownShareUtil.exeuteServiceInNewTxWithoutException(serviceSP, i));
					isSelected = true;
				}
			}

			if (!isSelected)
				ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen kayıt seçiniz.");

			if (!errorBuilder.toString().isEmpty())
				ExceptionHandler.throwCSException(errorBuilder.toString());

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}