/*
 * Created on 08.Eyl.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.cash.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP145 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();

		String valorDateStart = bagIn.get("VALOR_DATE_START").toString();
		String valorDateEnd = bagIn.get("VALOR_DATE_END").toString();
		String bankCode = bagIn.get("BANK_CODE").toString();
		String bankBranchCode = bagIn.get("BANK_BRANCH_CODE").toString();
		String accountNo = bagIn.get("ACCOUNT_NO").toString();
		String paymentRefnoStart = bagIn.get("PAYMENT_REFNO_START").toString();
		String paymentRefnoEnd = bagIn.get("PAYMENT_REFNO_END").toString();
		String corrBankTransNoStart = bagIn.get("CORRBANK_TRANS_NO_START").toString();
		String corrBankTransNoEnd = bagIn.get("CORRBANK_TRANS_NO_END").toString();
		String ruRefnoStart = bagIn.get("RU_REFNO_START").toString();
		String ruRefnoEnd = bagIn.get("RU_REFNO_END").toString();
		String issuerMbrStart = bagIn.get("ISSUER_MBR_START").toString();
		String issuerMbrEnd = bagIn.get("ISSUER_MBR_END").toString();
		String mbrStart = bagIn.get("MBR_START").toString();
		String mbrEnd = bagIn.get("MBR_END").toString();
		String transType = bagIn.get("TRANS_TYPE").toString();
		String opType = bagIn.get("OP_TYPE").toString();
		String opStat = bagIn.get("OP_STAT").toString();
		String errorCode = bagIn.get("ERROR_CODE").toString();

		StringBuilder strSql = new StringBuilder();
		strSql.append("/* RP145 */");
		strSql.append(" SELECT ");
		strSql.append(" TO_CHAR(CAT.VALOR_DATE,'DD/MM/YYYY') VALOR_DATE, ");
		strSql.append(" CA.ACCOUNT_NO, ");
		strSql.append(" IHR.MBR_ID IHRACCI, ");
		strSql.append(" AK.MBR_ID ARACI_KURUM, ");
		strSql.append(" RU.RU_REFNO, ");
		strSql.append(" CAT.PAYMENT_REFNO, ");
		strSql.append(" CAT.CORRBANK_TRANS_NO, ");
		strSql.append(" TO_CHAR(CAT.CORRBANK_TRANS_DATE,'DD/MM/YYYY') CORRBANK_TRANS_DATE, ");
		strSql.append(" AMOUNT, ");
		strSql.append(" CAT.TRANS_DESC, ");// PRT-12089
		strSql.append(
				" DECODE(TRANS_TYPE||OP_TYPE,'1O','TEMETTÜ','1I','NAKİT TAHSİL','2O','BEDELLİ','2I','BEDELLİ','3O','KULLLANILMAYAN NAKİT ÇIKIŞI','3I','KULLLANILMAYAN NAKİT ÇIKIŞI','4O','ITFA/KUPON ÖDEME','4I','ITFA/KUPON ÖDEME','18O','ORTAKLIKTAN ÇIKARMA','18I','ORTAKLIKTAN ÇIKARMA') HAREKET_TIPI, ");
		strSql.append(" DECODE(OP_TYPE,'I','GİRİŞ','O','ÇIKIŞ') ISLEM_TIPI, ");
		strSql.append(" DECODE(CAT.OP_STAT,'IP','İPTAL','ON','ONAY','GR','GİRİŞ','IA','İADE') ISLEM_DURUMU, ");
		strSql.append(" EC.ERROR_CODE, ");
		strSql.append(" NVL(TO_CHAR(TO_DATE(CAT.PROCESS_TIME, 'HH24:MI:SS'), 'HH24:MI:SS'), '') HAREKET_SAATI ");
		strSql.append(" FROM CORRBANK_ACC_TRANSACTIONS CAT,CORRBANK_ACCOUNTS CA,BANK_BRANCHES CBB,BANKS CB, ");
		strSql.append(" MEMBERS IHR,MEMBERS AK,SEC_RU_INFOS RU,ERROR_CODES EC ");
		strSql.append(" WHERE CAT.RECORD_STATUS = 'A' ");
		strSql.append(" AND CA.RECORD_STATUS = 'A' ");
		strSql.append(" AND CBB.RECORD_STATUS = 'A' ");
		strSql.append(" AND CB.RECORD_STATUS = 'A' ");
		strSql.append(" AND NVL(IHR.RECORD_STATUS,'A') = 'A' ");
		strSql.append(" AND NVL(AK.RECORD_STATUS,'A') = 'A' ");
		strSql.append(" AND NVL(RU.RECORD_STATUS,'A') = 'A' ");
		strSql.append(" AND EC.RECORD_STATUS = 'A' ");
		strSql.append(" AND CAT.CORRBANK_ACC_OID = CA.OBJID ");
		strSql.append(" AND CBB.OBJID = CA.BANK_BRANCH_OID ");
		strSql.append(" AND CB.OBJID = CBB.BANK_CODE_OID ");
		strSql.append(" AND CAT.ISSUER_MBR_ID_OID = IHR.OBJID(+) ");
		strSql.append(" AND CAT.MBR_ID_OID = AK.OBJID(+) ");
		strSql.append(" AND CAT.RU_INFOS_OID = RU.OBJID(+) ");
		strSql.append(" AND CAT.ERROR_CODE_OID = EC.OBJID ");

		if (!(valorDateStart.equals("") && valorDateEnd.equals(""))) {
			strSql.append(" AND CAT.VALOR_DATE BETWEEN TO_DATE(NVL(?,'19000101'),'YYYYMMDD') AND TO_DATE(NVL(?,'21591231'),'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDateStart);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDateEnd);
		}

		if (!bankCode.equals("")) {
			strSql.append(" AND CB.BANK_CODE LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bankCode);
		}

		if (!bankBranchCode.equals("")) {
			strSql.append(" AND CBB.BRANCH_CODE LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bankBranchCode);
		}

		if (!accountNo.equals("")) {
			strSql.append(" AND CA.ACCOUNT_NO LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accountNo);
		}

		if (!(paymentRefnoStart.equals("") || paymentRefnoEnd.equals(""))) {
			strSql.append(" AND NVL(CAT.PAYMENT_REFNO,999999999) BETWEEN NVL(?,-1) AND NVL(?,999999999) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", paymentRefnoStart);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", paymentRefnoEnd);
		}

		if (!(corrBankTransNoStart.equals("") || corrBankTransNoEnd.equals(""))) {
			strSql.append(" AND NVL(CAT.CORRBANK_TRANS_NO,9999999999) BETWEEN NVL(?,-1) AND NVL(?,9999999999) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", corrBankTransNoStart);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", corrBankTransNoEnd);
		}

		if (!(ruRefnoStart.equals("") || ruRefnoEnd.equals(""))) {
			strSql.append(" AND NVL(RU.RU_REFNO,999999999) BETWEEN NVL(?,-1) AND NVL(?,999999999) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ruRefnoStart);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ruRefnoEnd);
		}

		if (!(issuerMbrStart.equals("") || issuerMbrEnd.equals(""))) {
			strSql.append(" AND NVL(IHR.MBR_ID,'ZZZZZZZZ') BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZ') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", issuerMbrStart);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", issuerMbrEnd);
		}

		if (!(mbrStart.equals("") || mbrEnd.equals(""))) {
			strSql.append(" AND NVL(AK.MBR_ID,'ZZZZZZZZ') BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZ')   ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStart);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrEnd);
		}

		if (!transType.equals("")) {

			if (transType.equals("1I")) {

				strSql.append(" AND CAT.TRANS_TYPE LIKE ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "1");

				strSql.append(" AND CAT.OP_TYPE LIKE ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "I");

			}
			else if (transType.equals("1O")) {

				strSql.append(" AND CAT.TRANS_TYPE LIKE ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "1");

				strSql.append(" AND CAT.OP_TYPE LIKE ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "O");

			}
			else {
				strSql.append(" AND CAT.TRANS_TYPE LIKE ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transType);
			}
		}

		if (!opType.equals("")) {
			strSql.append(" AND CAT.OP_TYPE LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType);
		}

		if (!opStat.equals("")) {
			strSql.append(" AND CAT.OP_STAT LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opStat);
		}

		if (!errorCode.equals("")) {
			strSql.append(" AND EC.ERROR_CODE LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", errorCode);
		}

		strSql.append(" ORDER BY CAT.VALOR_DATE,IHR.MBR_ID,AK.MBR_ID,CAT.PAYMENT_REFNO, TRUNC(CAT.CORRBANK_TRANS_DATE), CAT.PROCESS_TIME ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
