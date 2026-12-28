package tr.com.mkk.ksp.ecommodity.trade;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.enums.Services;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;

@Component(name = MksComponent.EcommodityTrade)
public class US260 extends TuribServiceParamConstants {

	@MksService(serviceName = MksServiceEnum.TURIB_GET_TRANSACTION_DETAILS_BATCH)
	public SP getTransactionDetailsBatch(SP spIn) throws KSPException {
		try {
			String opDate = spIn.existsAndNotBlank(KSPParameterConstants.PARAM_KEY_OP_DATE) ? spIn.getAsString(KSPParameterConstants.PARAM_KEY_OP_DATE) : new MKKDateTime(true).toDateString();
			String fileName = Services.GET_TRANSACTION_DETAILS.getFilePrefix() + "_" + opDate + KSPConstants.FILE_EXTENSION_XML;
			SP serviceResultSP = getTransactionDetails(null, null, opDate, null);
			String serviceXmlResult = serviceResultSP.convert2ServiceXml(SERVICE_PARAM_TRANSACTION_DETAIL_LIST, "", true);
			FileUtil.writeTextToFile(fileName, serviceXmlResult, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	public static SP getTransactionDetails(String plDetail,String lwMemberCode,String valueDate,String isin) throws KSPException {
		SP outSP = new SP();
		try {
			StringBuilder queryBuilder 	= new StringBuilder();
			Session session				= HibernateUtil.getSession();
			
			if(!StringUtils.equals(plDetail,TuribTradeConstants.PL_DETAIL_FINAL)) {
				queryBuilder.append("SELECT ");
				queryBuilder.append("    FM.MBR_ID GONDEREN_KURUM_KODU, ");
				queryBuilder.append("    FU.MBR_ACC_NO GONDEREN_HESAP_NO, ");
				queryBuilder.append("    SAF.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO, ");
				queryBuilder.append("    TM.MBR_ID ALAN_KURUM_KODU, ");
				queryBuilder.append("    TU.MBR_ACC_NO ALAN_HESAP_NO, ");
				queryBuilder.append("    SAU.SUB_ACC_CODE ALAN_ALT_HESAP_NO, ");
				queryBuilder.append("    SAD.ADD_DEF_CODE EK_TANIM, ");
				queryBuilder.append("    to_char(INST.AMOUNT) HAREKET_ADEDI, ");
				queryBuilder.append("    to_char(INST.INST_DATE,'DD/MM/YYYY') TALIMAT_TARIHI, ");
				queryBuilder.append("    I.ISIN KIYMET, ");
				queryBuilder.append("    INST.INST_TIME TALIMAT_ZAMANI, ");
				queryBuilder.append("    IC.INST_CODE TALIMAT_KODU, ");
				queryBuilder.append("    to_char(INST.INST_ID) TALIMAT_ID, ");
				queryBuilder.append("    INST.INST_STAT TALIMAT_DURUMU, ");
				queryBuilder.append("    to_char(INST.VL_END_DATE,'DD/MM/YYYY') VALOR_TARIHI, ");
				queryBuilder.append("    FM2.MBR_ID RT_VEREN_UYE, ");
				queryBuilder.append("    FU2.MBR_ACC_NO RT_VEREN_HESAP_NO, ");
				queryBuilder.append("    SAF2.SUB_ACC_CODE RT_VEREN_ALT_HESAP_NO, ");
				queryBuilder.append("    TM2.MBR_ID RT_ALAN_UYE, ");
				queryBuilder.append("    TU2.MBR_ACC_NO RT_ALAN_HESAP_NO, ");
				queryBuilder.append("    SAU2.SUB_ACC_CODE RT_ALAN_ALT_HESAP_NO, ");
				queryBuilder.append("    PE.PL_REASON REHIN_NEDENI, ");
				queryBuilder.append("    PE.PL_CONTRACTNO REHIN_REFERANSI, ");
				queryBuilder.append("    DECODE (PE.PL_TYPE,'G','REHİN GİRİŞ','C','REHİN ÇIKIŞ') ISLEM_TIPI ");
				queryBuilder.append("FROM ");
				queryBuilder.append("    ISINS_MICS IM, ");
				queryBuilder.append("    ISINS I, ");
				queryBuilder.append("    SEC_TYPES ST, ");
				queryBuilder.append("    SEC_CLASSES SC, ");
				queryBuilder.append("    INSTRUCTIONS INST, ");
				queryBuilder.append("    INST_CODES IC, ");
				queryBuilder.append("    PL_ENTRIES PE, ");				
				queryBuilder.append("    ACCS_IN_MBRS FU, ");
				queryBuilder.append("    ACCS_IN_MBRS TU, ");
				queryBuilder.append("    MEMBERS FM, ");
				queryBuilder.append("    MEMBERS TM, ");	
				queryBuilder.append("    SUB_ACCOUNTS SAU, ");
				queryBuilder.append("    SUB_ACCOUNTS SAF, ");
				queryBuilder.append("    ACCS_IN_MBRS FU2, ");
				queryBuilder.append("    ACCS_IN_MBRS TU2, ");
				queryBuilder.append("    MEMBERS FM2, ");
				queryBuilder.append("    MEMBERS TM2, ");	
				queryBuilder.append("    SUB_ACCOUNTS SAU2, ");
				queryBuilder.append("    SUB_ACCOUNTS SAF2, ");
				queryBuilder.append("    SEC_ADDITIONAL_DEFS SAD ");
				queryBuilder.append("WHERE ");
				queryBuilder.append("    IM.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND I.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND INST.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND IC.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND PE.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SC.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND ST.RECORD_STATUS = 'A' ");	
				queryBuilder.append("    AND FM.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TM.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND FU.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TU.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAU.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAF.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND FM2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TM2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND FU2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TU2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAU2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAF2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAD.RECORD_STATUS = 'A' ");				
				queryBuilder.append("    AND PE.INST_OID = INST.OBJID ");
				queryBuilder.append("    AND PE.ISIN_MIC_OID = IM.OBJID ");
				queryBuilder.append("    AND PE.ISIN_MIC_OID = INST.ISIN_MIC_OID ");
				queryBuilder.append("    AND IC.OBJID = INST.INST_CODE_OID ");
				queryBuilder.append("    AND IM.ISIN_OID = I.OBJID ");
				queryBuilder.append("    AND PE.INST_OID = INST.OBJID ");
				queryBuilder.append("    AND PE.OP_STAT = 'KO' ");
				queryBuilder.append("    AND SC.OBJID = ST.SEC_CLASS_CODE_OID ");
				queryBuilder.append("    AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
				queryBuilder.append("    AND SC.SEC_CLASS_CODE = 'EUS' ");
				queryBuilder.append("    AND FU.MBR_ID_OID = INST.FROM_MBR_ID_OID ");
				queryBuilder.append("    AND TU.MBR_ID_OID = INST.TO_MBR_ID_OID ");
				queryBuilder.append("    AND FM.OBJID = FU.MBR_ID_OID ");
				queryBuilder.append("    AND TM.OBJID = TU.MBR_ID_OID ");	
				queryBuilder.append("    AND FU.CSD_ACC_ID_OID = INST.FROM_CSD_ACC_ID_OID ");
				queryBuilder.append("    AND TU.CSD_ACC_ID_OID = INST.TO_CSD_ACC_ID_OID ");
				queryBuilder.append("    AND SAU.OBJID = INST.TO_SUB_ACC_CODE_OID ");
				queryBuilder.append("    AND SAF.OBJID = INST.FROM_SUB_ACC_CODE_OID ");
				queryBuilder.append("    AND FU2.MBR_ID_OID = PE.SDR_MBR_ID_OID ");
				queryBuilder.append("    AND TU2.MBR_ID_OID = PE.RCV_MBR_ID_OID ");
				queryBuilder.append("    AND FM2.OBJID = FU2.MBR_ID_OID ");
				queryBuilder.append("    AND TM2.OBJID = TU2.MBR_ID_OID ");	
				queryBuilder.append("    AND FU2.CSD_ACC_ID_OID = PE.SDR_ACC_ID_OID ");
				queryBuilder.append("    AND TU2.CSD_ACC_ID_OID = PE.PL_RCV_ACC_ID_OID ");
				queryBuilder.append("    AND SAU2.OBJID = PE.RCV_SUBACC_NO_OID ");
				queryBuilder.append("    AND SAF2.OBJID = PE.SDR_SUBACC_NO_OID ");
				queryBuilder.append("    AND SAD.OBJID = INST.ADD_DEF_CODE_OID ");
				
				
				if(StringUtils.isNotBlank(plDetail))
					queryBuilder.append("    AND PE.PL_TYPE = :plDetail ");
				if(StringUtils.isNotBlank(lwMemberCode))
					queryBuilder.append("    AND I.MBR_ID_OID = :lwMemberCodeOid ");
				if(StringUtils.isNotBlank(valueDate))
					queryBuilder.append("    AND INST.VL_END_DATE = TO_DATE(:valueDate, 'YYYYMMDD') ");
				if(StringUtils.isNotBlank(isin))
					queryBuilder.append("    AND I.ISIN = :isin ");	
			}
			
			if(StringUtils.isEmpty(plDetail))
				queryBuilder.append("UNION ALL ");
			
			if(StringUtils.isBlank(plDetail) || StringUtils.equals(plDetail,TuribTradeConstants.PL_DETAIL_FINAL)) {
				queryBuilder.append("SELECT ");
				queryBuilder.append("    FM.MBR_ID GONDEREN_KURUM_KODU, ");
				queryBuilder.append("    FU.MBR_ACC_NO GONDEREN_HESAP_NO, ");
				queryBuilder.append("    SAF.SUB_ACC_CODE GONDEREN_ALT_HESAP_NO, ");
				queryBuilder.append("    TM.MBR_ID ALAN_KURUM_KODU, ");
				queryBuilder.append("    TU.MBR_ACC_NO ALAN_HESAP_NO, ");
				queryBuilder.append("    SAU.SUB_ACC_CODE ALAN_ALT_HESAP_NO, ");
				queryBuilder.append("    SAD.ADD_DEF_CODE EK_TANIM, ");
				queryBuilder.append("    to_char(INST.AMOUNT) HAREKET_ADEDI, ");
				queryBuilder.append("    to_char(INST.INST_DATE,'DD/MM/YYYY') TALIMAT_TARIHI, ");
				queryBuilder.append("    I.ISIN KIYMET, ");
				queryBuilder.append("    INST.INST_TIME TALIMAT_ZAMANI, ");
				queryBuilder.append("    IC.INST_CODE TALIMAT_KODU, ");
				queryBuilder.append("    to_char(INST.INST_ID) TALIMAT_ID, ");
				queryBuilder.append("    INST.INST_STAT TALIMAT_DURUMU, ");
				queryBuilder.append("    to_char(INST.VL_END_DATE,'DD/MM/YYYY') VALOR_TARIHI, ");
				queryBuilder.append("    FM2.MBR_ID RT_VEREN_UYE, ");
				queryBuilder.append("    FU2.MBR_ACC_NO RT_VEREN_HESAP_NO, ");
				queryBuilder.append("    SAF2.SUB_ACC_CODE RT_VEREN_ALT_HESAP_NO, ");
				queryBuilder.append("    TM2.MBR_ID RT_ALAN_UYE, ");
				queryBuilder.append("    TU2.MBR_ACC_NO RT_ALAN_HESAP_NO, ");
				queryBuilder.append("    SAU2.SUB_ACC_CODE RT_ALAN_ALT_HESAP_NO, ");
				queryBuilder.append("    PL.PL_REASON REHIN_NEDENI, ");
				queryBuilder.append("    PL.PL_CONTRACTNO REHIN_REFERANSI, ");
				queryBuilder.append("    'REHİN_SONLANDIRMA' ISLEM_TIPI ");
				queryBuilder.append("FROM ");
				queryBuilder.append("    ISINS_MICS IM, ");
				queryBuilder.append("    ISINS I, ");
				queryBuilder.append("    SEC_TYPES ST, ");
				queryBuilder.append("    SEC_CLASSES SC, ");
				queryBuilder.append("    PL_SALES_TRANSACTIONS T, ");
				queryBuilder.append("    INSTRUCTIONS INST, ");
				queryBuilder.append("    INST_CODES IC, ");
				queryBuilder.append("    PL_LIST PL, ");
				queryBuilder.append("    MESSAGES M, ");
				queryBuilder.append("    ACCS_IN_MBRS FU, ");
				queryBuilder.append("    ACCS_IN_MBRS TU, ");
				queryBuilder.append("    MEMBERS FM, ");
				queryBuilder.append("    MEMBERS TM, ");	
				queryBuilder.append("    SUB_ACCOUNTS SAU, ");
				queryBuilder.append("    SUB_ACCOUNTS SAF, ");
				queryBuilder.append("    ACCS_IN_MBRS FU2, ");
				queryBuilder.append("    ACCS_IN_MBRS TU2, ");
				queryBuilder.append("    MEMBERS FM2, ");
				queryBuilder.append("    MEMBERS TM2, ");	
				queryBuilder.append("    SUB_ACCOUNTS SAU2, ");
				queryBuilder.append("    SUB_ACCOUNTS SAF2, ");
				queryBuilder.append("    SEC_ADDITIONAL_DEFS SAD ");
				queryBuilder.append("WHERE ");
				queryBuilder.append("    IM.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND I.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND IC.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND PL.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND T.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SC.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND ST.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND M.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND INST.RECORD_STATUS = 'A' ");				
				queryBuilder.append("    AND FM.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TM.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND FU.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TU.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAU.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAF.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND FM2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TM2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND FU2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND TU2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAU2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAF2.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND SAD.RECORD_STATUS = 'A' ");
				queryBuilder.append("    AND T.ISIN_MIC_OID = IM.OBJID ");
				queryBuilder.append("    AND IM.ISIN_OID = I.OBJID ");
				queryBuilder.append("    AND SC.OBJID = ST.SEC_CLASS_CODE_OID ");
				queryBuilder.append("    AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
				queryBuilder.append("    AND SC.SEC_CLASS_CODE = 'EUS' ");
				queryBuilder.append("    AND T.PL_LIST_OID = PL.OBJID ");
				queryBuilder.append("    AND M.OBJID = T.MSG_ID_OID ");
				queryBuilder.append("    AND IC.OBJID = INST.INST_CODE_OID ");
				queryBuilder.append("    AND INST.MSG_ID_OID = T.MSG_ID_OID ");
				queryBuilder.append("    AND INST.MSG_SEQ_NO = T.MSG_SEQ_NO ");
				queryBuilder.append("    AND FU.MBR_ID_OID = INST.FROM_MBR_ID_OID ");
				queryBuilder.append("    AND TU.MBR_ID_OID = INST.TO_MBR_ID_OID ");
				queryBuilder.append("    AND FM.OBJID = FU.MBR_ID_OID ");
				queryBuilder.append("    AND TM.OBJID = TU.MBR_ID_OID ");	
				queryBuilder.append("    AND FU.CSD_ACC_ID_OID = INST.FROM_CSD_ACC_ID_OID ");
				queryBuilder.append("    AND TU.CSD_ACC_ID_OID = INST.TO_CSD_ACC_ID_OID ");
				queryBuilder.append("    AND SAU.OBJID = INST.TO_SUB_ACC_CODE_OID ");
				queryBuilder.append("    AND SAF.OBJID = INST.FROM_SUB_ACC_CODE_OID ");
				queryBuilder.append("    AND FU2.MBR_ID_OID = PL.SDR_MBR_ID_OID ");
				queryBuilder.append("    AND TU2.MBR_ID_OID = PL.RCV_MBR_ID_OID ");
				queryBuilder.append("    AND FM2.OBJID = FU2.MBR_ID_OID ");
				queryBuilder.append("    AND TM2.OBJID = TU2.MBR_ID_OID ");	
				queryBuilder.append("    AND FU2.CSD_ACC_ID_OID = PL.SDR_ACC_ID_OID ");
				queryBuilder.append("    AND TU2.CSD_ACC_ID_OID = PL.PL_RCV_ACC_ID_OID ");
				queryBuilder.append("    AND SAU2.OBJID = PL.RCV_SUBACC_NO_OID ");
				queryBuilder.append("    AND SAF2.OBJID = PL.SDR_SUBACC_NO_OID ");
				queryBuilder.append("    AND SAD.OBJID = INST.ADD_DEF_CODE_OID ");
				
				if(StringUtils.isNotBlank(plDetail))
					queryBuilder.append("    AND '"+TuribTradeConstants.PL_DETAIL_FINAL+"' = :plDetail  ");
				if(StringUtils.isNotBlank(lwMemberCode))
					queryBuilder.append("    AND I.MBR_ID_OID = :lwMemberCodeOid ");
				if(StringUtils.isNotBlank(valueDate))
					queryBuilder.append("    AND M.RECEIVED_DATE = TO_DATE(:valueDate, 'YYYYMMDD') ");
				if(StringUtils.isNotBlank(isin))
					queryBuilder.append("    AND I.ISIN = :isin ");	
				
			}
			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			
			if(StringUtils.isNotBlank(plDetail))
				query.setParameter("plDetail", plDetail);
			if(StringUtils.isNotBlank(lwMemberCode))
				query.setParameter("lwMemberCodeOid", new MemberModel().findByMbrId(lwMemberCode).getObjid());
			if(StringUtils.isNotBlank(valueDate))
				query.setParameter("valueDate", valueDate);
			if(StringUtils.isNotBlank(isin))
				query.setParameter("isin", isin);
			
			List<Object[]> resultList = query.getResultList();
			int index = 0;
			SP instructionInfoSP = new SP();
			SP collateralInfoSP = new SP();
			SP infoSP = new SP();
			for(Object[] result : resultList) {
				instructionInfoSP.clear();
				collateralInfoSP.clear();
				
				instructionInfoSP.put(SERVICE_PARAM_SENDER_MEMBER, Tools.defaultEmptyIfNull(result[0]));
				instructionInfoSP.put(SERVICE_PARAM_SENDER_ACCOUNT_NO, Tools.defaultEmptyIfNull(result[1]));
				instructionInfoSP.put(SERVICE_PARAM_SEND_SUB_ACC_NO, Tools.defaultEmptyIfNull(result[2]));
				instructionInfoSP.put(SERVICE_PARAM_RCV_MEMBER_CODE, Tools.defaultEmptyIfNull(result[3]));
				instructionInfoSP.put(SERVICE_PARAM_RCV_ACC_NO, Tools.defaultEmptyIfNull(result[4]));
				instructionInfoSP.put(SERVICE_PARAM_RCV_SUB_ACC_NO, Tools.defaultEmptyIfNull(result[5]));
				instructionInfoSP.put(SERVICE_PARAM_ADD_DEF_CODE, Tools.defaultEmptyIfNull(result[6]));
				instructionInfoSP.put(SERVICE_PARAM_AMOUNT, Tools.defaultEmptyIfNull(result[7]));
				instructionInfoSP.put(SERVICE_PARAM_INSTRUCTION_DATE,Tools.defaultEmptyIfNull(result[8]));
				instructionInfoSP.put(SERVICE_PARAM_ISIN, Tools.defaultEmptyIfNull(result[9]));
				instructionInfoSP.put(SERVICE_PARAM_INSTRUCTION_TIME, Tools.defaultEmptyIfNull(result[10]));
				instructionInfoSP.put(SERVICE_PARAM_INSTRUCTION_CODE, Tools.defaultEmptyIfNull(result[11]));
				instructionInfoSP.put(SERVICE_PARAM_INSTRUCTION_ID, Tools.defaultEmptyIfNull(result[12]));
				instructionInfoSP.put(SERVICE_PARAM_INSTRUCTION_STAT, Tools.defaultEmptyIfNull(result[13]));
				instructionInfoSP.put(SERVICE_PARAM_VALUE_DATE, Tools.defaultEmptyIfNull(result[14]));
				
				collateralInfoSP.put(SERVICE_PARAM_PL_SEND_MEMBER_CODE, Tools.defaultEmptyIfNull(result[15]));
				collateralInfoSP.put(SERVICE_PARAM_PL_SEND_ACC_NO, Tools.defaultEmptyIfNull(result[16]));
				collateralInfoSP.put(SERVICE_PARAM_PL_SEND_SUB_ACC_NO, Tools.defaultEmptyIfNull(result[17]));
				collateralInfoSP.put(SERVICE_PARAM_PL_RCV_MEMBER_CODE, Tools.defaultEmptyIfNull(result[18]));
				collateralInfoSP.put(SERVICE_PARAM_PL_RCV_ACC_NO, Tools.defaultEmptyIfNull(result[19]));
				collateralInfoSP.put(SERVICE_PARAM_PL_RCV_SUB_ACC_NO, Tools.defaultEmptyIfNull(result[20]));
				collateralInfoSP.put(SERVICE_PARAM_PL_REASON, Tools.defaultEmptyIfNull(result[21]));
				collateralInfoSP.put(SERVICE_PARAM_PL_REF, Tools.defaultEmptyIfNull(result[22]));

				infoSP.clear();
				
				infoSP.putTableCell(SERVICE_PARAM_INSTRUCTION_INFO, 0, instructionInfoSP);
				infoSP.putTableCell(SERVICE_PARAM_COLLATERAL_INFO, 0, collateralInfoSP);
				
				outSP.putTableCell(SERVICE_PARAM_TRANSACTION_DETAIL, index, SERVICE_PARAM_TRANSACTION_DETAIL, infoSP);

				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

}