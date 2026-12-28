
package tr.com.mkk.ksp.sdd.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP154 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();
		int index = 0;

		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT /* RP154 Vip Fiziki Teslimat Temerrüt Raporu */ ");
		strSql.append("mbr_id GONDEREN_UYE, ");
		strSql.append("mic MIC, ");
		strSql.append("isin ISIN, ");
		strSql.append("sad.ADD_DEF_CODE EK_TANIM, ");
		strSql.append("DECODE(SEC_DEFAULT_STAT,'C','A','B') ALACAK_BORC, ");
		strSql.append("first_amount ADET, ");
		strSql.append("TO_CHAR(i.SETTLEMENT_DATE,'DD/MM/YYYY') FIZIKI_TESLIMAT_TARIHI, ");
		strSql.append("TO_CHAR(i.SEC_DEFAULT_DATE ,'DD/MM/YYYY') TEMERRUTTARIHI ");
		strSql.append("FROM ");
		strSql.append("ii_sec_Defaults i , members m , isins_mics im ,isins, ");
		strSql.append("mics,accs_in_mbrs aim, sec_additional_Defs sad ");
		strSql.append("WHERE ");
		strSql.append("i.mbr_id_oid = m.objid ");
		strSql.append("AND i.RECORD_STATUS ='A' ");
		strSql.append("AND isin_mic_oid = im.objid ");
		strSql.append("AND isin_oid = isins.objid ");
		strSql.append("AND mic_oid = mics.objid ");
		strSql.append("AND aim.mbr_id_Oid= i.MBR_ID_OID ");
		strSql.append("AND aim.CSD_ACC_ID_OID = i.CDS_ACC_ID_OID ");
		strSql.append("AND sad.OBJID = i.ADD_DEF_CODE_OID ");

		if (bagIn.existsBagKey("TEMERRUT_TIPI") && !"".equals(bagIn.get("TEMERRUT_TIPI").toString())) {
			strSql.append("AND i.sec_default_type = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("TEMERRUT_TIPI").toString());
		}
		else
			strSql.append("AND i.sec_default_type = '" + KSPConstants.SEC_TYPE_OPSIYON + "' ");

		String isin = bagIn.get("ISIN").toString();
		if (!isin.equals("")) {
			strSql.append("AND ISINS.ISIN LIKE ? ");
			spOut.put("PARAMS", index++, "-1", isin + "%");
		}

		String mbrId = bagIn.get("AKKODU").toString();
		if (!mbrId.equals("")) {
			strSql.append("AND MBR_ID LIKE ? ");
			spOut.put("PARAMS", index++, "-1", mbrId + "%");
		}

		String mic = bagIn.get("MIC").toString();
		if (!mic.equals("")) {
			strSql.append("AND MIC LIKE ? ");
			spOut.put("PARAMS", index++, "-1", mic + "%");
		}

		String addDefCode = bagIn.get("EKTANIM").toString();
		if (!addDefCode.equals("")) {
			strSql.append("AND ADD_DEF_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", addDefCode + "%");
		}

		String secDefDateBegin = bagIn.get("TEMERRUTTARIHI").toString();
		if (!secDefDateBegin.equals("")) {
			strSql.append("AND i.SEC_DEFAULT_DATE  >= TO_DATE(? ,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", secDefDateBegin);
		}

		String secDefDateEnd = bagIn.get("TEMERRUTTARIHI2").toString();
		if (!secDefDateEnd.equals("")) {
			strSql.append("AND i.SEC_DEFAULT_DATE  <= TO_DATE(? ,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", secDefDateEnd);
		}

		String secDefStat = bagIn.get("BORCALACAK").toString();
		if (!secDefStat.equals("")) {
			strSql.append("AND DECODE(SEC_DEFAULT_STAT,'C','A','B') like ? ");
			spOut.put("PARAMS", index++, "-1", secDefStat + "%");
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
