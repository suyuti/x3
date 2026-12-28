package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;

public class RP400 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {
		SP querySP = new SP();
		AtomicInteger paramNum = new AtomicInteger(-1);

		StringBuilder queryBuilder = new StringBuilder();
		String processType = bagIn.get("PROCESS_TYPE").toString();
		
		TuribUtil.checkTradeDateBeforeTuribProdDate(bagIn.get("DATE_1").toString(), bagIn.get("DATE_2").toString());

		if (StringUtils.isNotEmpty(processType)) {
			queryBuilder.append(getQueryByProcessType(querySP, bagIn, processType, paramNum));
		}
		else {
			queryBuilder.append(getQueryByProcessType(querySP, bagIn, "A", paramNum));
			queryBuilder.append(" UNION ALL ");
			queryBuilder.append(getQueryByProcessType(querySP, bagIn, "S", paramNum));
		}

		querySP.put("SQL_STR", queryBuilder.toString());

		return querySP;
	}

	public static String getQueryByProcessType(SP querySP, CSBag bagIn, String processType, AtomicInteger paramNum) throws CSException {
		StringBuilder queryBuilder = new StringBuilder();

		queryBuilder.append("SELECT DISTINCT ");
		queryBuilder.append("       M.MBR_ID UYE_KODU, ");
		queryBuilder.append("       MBR_ACC_NO HESAP_NO, ");
		queryBuilder.append("       REPLACE ( REPLACE ( TRIM (B.FIRST_NAME || ' ' || B.LAST_NAME || ' ' || B.INV_TITLE), ';', ' '), '\"', ' ') AD_SOYAD_UNVAN, ");
		queryBuilder.append("       TO_CHAR(TO_DATE(DATE_OID,'YYYYMMDD'),'DD/MM/YYYY') TARIH, ");
		queryBuilder.append("       ISIN, ");
		queryBuilder.append("       ISIN_DESC ISIN_ACIKLAMA, ");
		if ("A".equals(processType))
			queryBuilder.append("       'Alım' ISLEM_TIPI , ");
		else
			queryBuilder.append("       'Satım' ISLEM_TIPI , ");

		queryBuilder.append("       AL_SAT_BELGE_NO AS_BELGE_NO, ");
		queryBuilder.append("       A.DATE_OID || '_ELUSAS_' || A.INST_ID || '.pdf' AS_BELGESI_DOSYA_ADI  ");
		queryBuilder.append("  FROM VERA.ELUS_AS_INV A, ");
		queryBuilder.append("       VERA.INVESTORS B, ");
		queryBuilder.append("       VERA.ACCOUNTS S, ");
		queryBuilder.append("       VERA.MEMBERS M, ");
		queryBuilder.append("       VERA.ISINS_MICS IM ");
		queryBuilder.append(" WHERE A.ISIN_MIC_OID = IM.ISIN_MIC_OID ");

		if ("A".equals(processType)) {
			queryBuilder.append("       AND A.TO_INV_OID  = B.INV_OID ");
			queryBuilder.append("       AND A.TO_ACC_OID = S.ACC_OID ");
			queryBuilder.append("       AND A.TO_MBR_OID = M.MBR_OID ");
		}
		else if ("S".equals(processType)) {
			queryBuilder.append("       AND A.FROM_INV_OID  = B.INV_OID ");
			queryBuilder.append("       AND A.FROM_ACC_OID = S.ACC_OID ");
			queryBuilder.append("       AND A.FROM_MBR_OID = M.MBR_OID ");
		}

		queryBuilder.append("       AND A.RECORD_STATUS = 'A' ");
		queryBuilder.append("       AND B.RECORD_STATUS = 'A' ");
		queryBuilder.append("       AND S.RECORD_STATUS = 'A' ");
		queryBuilder.append("       AND M.RECORD_STATUS = 'A' ");
		queryBuilder.append("       AND IM.RECORD_STATUS = 'A' ");

		if (StringUtils.isNotEmpty(bagIn.get("MEMBER_CODE").toString())) {
			queryBuilder.append("AND M.MBR_ID = ? ");
			querySP.put("PARAMS", paramNum.incrementAndGet(), "-1", bagIn.get("MEMBER_CODE").toString());
		}

		if (StringUtils.isNotEmpty(bagIn.get("DATE_1").toString())) {
			queryBuilder.append("AND DATE_OID >= TO_NUMBER(?) ");
			querySP.put("PARAMS", paramNum.incrementAndGet(), "-1", bagIn.get("DATE_1").toString());
		}

		if (StringUtils.isNotEmpty(bagIn.get("DATE_2").toString())) {
			queryBuilder.append("AND DATE_OID <= TO_NUMBER(?) ");
			querySP.put("PARAMS", paramNum.incrementAndGet(), "-1", bagIn.get("DATE_2").toString());
		}

		if (StringUtils.isNotEmpty(bagIn.get("ACC_NO_1").toString())) {
			queryBuilder.append("AND MBR_ACC_NO >= ? ");
			querySP.put("PARAMS", paramNum.incrementAndGet(), "-1", bagIn.get("ACC_NO_1").toString());
		}

		if (StringUtils.isNotEmpty(bagIn.get("ACC_NO_2").toString())) {
			queryBuilder.append("AND MBR_ACC_NO <= ? ");
			querySP.put("PARAMS", paramNum.incrementAndGet(), "-1", bagIn.get("ACC_NO_2").toString());
		}

		if (StringUtils.isNotEmpty(bagIn.get("ISIN_1").toString())) {
			queryBuilder.append("AND ISIN >= ? ");
			querySP.put("PARAMS", paramNum.incrementAndGet(), "-1", bagIn.get("ISIN_1").toString());
		}

		if (StringUtils.isNotEmpty(bagIn.get("ISIN_2").toString())) {
			queryBuilder.append("AND ISIN <= ? ");
			querySP.put("PARAMS", paramNum.incrementAndGet(), "-1", bagIn.get("ISIN_2").toString());
		}

		return queryBuilder.toString();
	}
	
}