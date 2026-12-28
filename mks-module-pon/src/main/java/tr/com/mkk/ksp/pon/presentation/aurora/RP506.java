package tr.com.mkk.ksp.pon.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_CODE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;


public class RP506 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String startDate = bagIn.get(PARAM_KEY_START_DATE).toString(); 
		String endDate   = bagIn.get(PARAM_KEY_END_DATE).toString();

		controlDatesForOneWeek(startDate, endDate);
		
		SP sqlSp = new SP();
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append(" SELECT ptf.FILE_NAME DOSYA_ADI,                               ");
		queryBuilder.append("        TO_CHAR(ptf.PROCESS_DATE, 'dd/mm/yyyy') ISLEM_TARIHI,  ");
		queryBuilder.append("        m.MBR_ID UYE_KODU,                                     ");
		queryBuilder.append("        aim.MBR_ACC_NO GONDEREN_HESAP_NO,                      ");
		queryBuilder.append("        mic.MIC MIC,                                           ");
		queryBuilder.append("        i.ISIN ISIN,                                           ");
		queryBuilder.append("        sad.ADD_DEF_CODE EK_TANIM,                             "); 
		queryBuilder.append("        ptf.TOTAL_AMOUNT TOPLAM_ADET,                          ");
		queryBuilder.append("        ptf.PACKAGE_SIZE TOPLAM_EMIR_SAYISI,                   ");
		queryBuilder.append("        me.MESSAGE_ID GIRIS_MESAJ_ID,                          ");
		queryBuilder.append("        ma.MESSAGE_ID ONAY_IPTAL_MESAJ_ID,                     ");
		queryBuilder.append("        ptf.OP_STAT DOSYA_DURUMU,                              ");
		queryBuilder.append("        ptb.CSV_ROW CSV_SATIRI,                                ");
		queryBuilder.append("        ptb.OP_STAT EMIR_DURUMU,                               ");
		queryBuilder.append("        ec.ERROR_CODE HATA_KODU,                               ");
		queryBuilder.append("        ec.ERROR_DESC HATA_ACIKLAMASI,                         ");
		queryBuilder.append("        ins.inst_id TALIMAT_ID,                                ");
		queryBuilder.append("        ins.inst_stat TALIMAT_DURUMU                           ");
		queryBuilder.append("   FROM PUBOFF_TRANS_FILE ptf,                                 ");
		queryBuilder.append("        PUBOFF_TRANS_BATCH ptb,                                ");
		queryBuilder.append("        MEMBERS m,                                             ");
		queryBuilder.append("        ACCS_IN_MBRS aim,                                      ");
		queryBuilder.append("        ISINS i,                                               ");
		queryBuilder.append("        MICS mic,                                              ");
		queryBuilder.append("        ISINS_MICS im,                                         ");
		queryBuilder.append("        SEC_ADDITIONAL_DEFS sad,                               ");
		queryBuilder.append("        MESSAGES me,                                           ");
		queryBuilder.append("        MESSAGES ma,                                           ");
		queryBuilder.append("        ERROR_CODES ec,                                        ");
		queryBuilder.append("        INSTRUCTIONS ins                                       ");
		queryBuilder.append("  WHERE ptf.OBJID               = ptb.PUBOFF_TRANS_FILE_OID(+) ");
		queryBuilder.append("    AND ptf.MBR_ID_OID          = m.OBJID                      ");
		queryBuilder.append("    AND ptf.SDR_ACC_ID_OID      = aim.CSD_ACC_ID_OID           ");
		queryBuilder.append("    AND ptf.ISIN_MIC_OID        = im.OBJID                     ");
		queryBuilder.append("    AND im.ISIN_OID             = i.OBJID                      ");
		queryBuilder.append("    AND im.MIC_OID              = mic.OBJID                    ");
		queryBuilder.append("    AND ptf.ADD_DEF_CODE_OID    = sad.OBJID                    ");
		queryBuilder.append("    AND ptf.ENT_MSG_ID_OID      = me.OBJID                     ");
		queryBuilder.append("    AND ptf.APP_CANC_MSG_ID_OID = ma.OBJID(+)                  ");
		queryBuilder.append("    AND ptb.ERROR_CODE_OID      = ec.OBJID(+)                  ");
		queryBuilder.append("    AND ptb.INST_ID             = ins.INST_ID (+)              ");
		queryBuilder.append("    AND ptb.RECORD_STATUS(+)    = 'A'                          ");
		queryBuilder.append("    AND m.RECORD_STATUS         = 'A'                          ");
		queryBuilder.append("    AND aim.RECORD_STATUS       = 'A'                          ");
		queryBuilder.append("    AND i.RECORD_STATUS         = 'A'                          ");
		queryBuilder.append("    AND mic.RECORD_STATUS       = 'A'                          ");
		queryBuilder.append("    AND im.RECORD_STATUS        = 'A'                          ");
		queryBuilder.append("    AND sad.RECORD_STATUS       = 'A'                          ");
		queryBuilder.append("    AND me.RECORD_STATUS        = 'A'                          ");
		queryBuilder.append("    AND ma.RECORD_STATUS (+)    = 'A'                          ");
		queryBuilder.append("    AND ec.RECORD_STATUS (+)    = 'A'                          ");
		queryBuilder.append("    AND ins.RECORD_STATUS(+)    = 'A'                          ");
		queryBuilder.append("    AND ptf.RECORD_STATUS       = 'A'                          ");
		
		
		String mbrId = bagIn.existsBagKey(PARAM_KEY_MBR_ID) ? bagIn.get(PARAM_KEY_MBR_ID).toString() : "";

		if (StringUtils.isNotBlank(mbrId)) {
			queryBuilder.append(" AND m.MBR_ID = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", mbrId);
		}
		
		String mbrAccNo = bagIn.existsBagKey(PARAM_KEY_MBR_ACC_NO) ? bagIn.get(PARAM_KEY_MBR_ACC_NO).toString() : "";

		if (StringUtils.isNotBlank(mbrAccNo)) {
			queryBuilder.append(" AND aim.MBR_ACC_NO = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", mbrAccNo);
		}

		String rcvMbrAccNo = bagIn.existsBagKey(PARAM_KEY_RCV_MBR_ACC_NO) ? bagIn.get(PARAM_KEY_RCV_MBR_ACC_NO).toString() : "";

		if (StringUtils.isNotBlank(rcvMbrAccNo)) { 
			queryBuilder.append(" AND ptb.RCV_MBR_ACC_NO = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", rcvMbrAccNo);
		}

		String isin = bagIn.existsBagKey(PARAM_KEY_ISIN) ? bagIn.get(PARAM_KEY_ISIN).toString() : "";

		if (StringUtils.isNotBlank(isin)) {
			queryBuilder.append(" AND i.ISIN = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", isin);
		}

		String messageId = (bagIn.existsBagKey(PARAM_KEY_MESSAGE_ID) ? bagIn.get(PARAM_KEY_MESSAGE_ID).toString() : "");

		if (StringUtils.isNotBlank(messageId)) {
			queryBuilder.append(" AND me.MESSAGE_ID = ?");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", messageId);
		}
		
		if (bagIn.get(PonConstants.IS_HAPPENED_TRANSFER).toBoolean())
			queryBuilder.append(" AND ins.INST_STAT ='OK' AND ptb.OP_STAT = 'ON' ");
		
		else if (bagIn.get(PonConstants.IS_FAULTY).toBoolean())
			queryBuilder.append(" AND ptb.OP_STAT = 'HT' ");
		
		else {
			String instStat = (bagIn.existsBagKey(PARAM_KEY_INST_STAT) ? bagIn.get(PARAM_KEY_INST_STAT).toString() : "");

			if (StringUtils.isNotBlank(instStat)) {
				queryBuilder.append(" AND ins.INST_STAT = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", instStat);
			}
			
			String statusCode = (bagIn.existsBagKey(PARAM_KEY_STATUS_CODE) ? bagIn.get(PARAM_KEY_STATUS_CODE).toString() : "");

			if (StringUtils.isNotBlank(statusCode)) {
				queryBuilder.append(" AND ptf.OP_STAT = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", statusCode);
			}	
		}

		if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)) {
			queryBuilder.append(" AND ptf.PROCESS_DATE BETWEEN TO_DATE(?, 'YYYYMMDD') AND TO_DATE(?, 'YYYYMMDD')");
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", startDate);
			sqlSp.put(PARAM_KEY_PARAMS, sqlSp.getSize(PARAM_KEY_PARAMS), "-1", endDate);
		}

		sqlSp.put(PARAM_KEY_SQL_STR, queryBuilder.toString());

		return sqlSp;
	}

	public static void controlDatesForOneWeek(String startDate, String finishDate) throws CSException {
		try {
			if (startDate.isEmpty()) 
				ExceptionHandler.throwCSException("Başlangıç tarihi boş bırakılamaz.");
			
			if (finishDate.isEmpty()) 
				ExceptionHandler.throwCSException("Bitiş tarihi boş bırakılamaz.");
			
			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(startDate), 7);

			if (MKKDateTimeUtil.isBeforeDate(compareDate, new MKKDateTime(finishDate))) 
				ExceptionHandler.throwCSException("Tarih aralığı en fazla bir hafta olmalıdır.");		

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(finishDate), new MKKDateTime(startDate))) 
				ExceptionHandler.throwCSException("Bitiş tarihi, başlangıç tarihinden küçük olamaz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
}