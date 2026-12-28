package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP326 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();
		StringBuilder strSql = new StringBuilder();

		String mbrId = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : null;
		String isin = bagIn.existsBagKey("ISIN") ? bagIn.get("ISIN").toString() : null;
		String exchCode = bagIn.existsBagKey("EXCH_CODE") ? bagIn.get("EXCH_CODE").toString() : null;
		String dateStartMutualFund = bagIn.existsBagKey("DATE_START_MUTUAL_FUND") ? bagIn.get("DATE_START_MUTUAL_FUND").toString() : null;
		String dateEndMutualFund = bagIn.existsBagKey("DATE_END_MUTUAL_FUND") ? bagIn.get("DATE_END_MUTUAL_FUND").toString() : null;

		String dateStartIssuer = bagIn.existsBagKey("DATE_START_ISSUER") ? bagIn.get("DATE_START_ISSUER").toString() : null;
		String dateEndIssuer = bagIn.existsBagKey("DATE_END_ISSUER") ? bagIn.get("DATE_END_ISSUER").toString() : null;
		String dateStartRedemption = bagIn.existsBagKey("DATE_START_REDEMPTION") ? bagIn.get("DATE_START_REDEMPTION").toString() : null;
		String dateEndRedemption = bagIn.existsBagKey("DATE_END_REDEMPTION") ? bagIn.get("DATE_END_REDEMPTION").toString() : null;
		int index = 0;

		if (StringUtils.equals(dateStartRedemption, "") || StringUtils.equals(dateEndRedemption, "")) {
			strSql.append("select m.mbr_id ihracci_uye_kodu, ");
			strSql.append("m.title ihracci_unvan , ");
			strSql.append("i.isin, ");
			strSql.append("i.isin_desc isin_aciklama, ");
			strSql.append("i.det_class_code kiymet_turu, ");
			strSql.append("im.exch_code takas_kodu, ");
			strSql.append("to_char(i.exp_date,'DD/MM/YYYY') ihrac_tarihi, ");
			strSql.append("to_char(i.vadesi,'DD/MM/YYYY') yatirim_donemi_bitis_tarihi, ");
			strSql.append("i.reg_capital_ceiling fon_tutari , ");
			strSql.append("i.capital/i.reg_value toplam_pay , ");
			strSql.append("decode (im.sec_stat, 'Y', 'Aktif', 'N', 'Pasif', '') kiymet_durumu, ");
			strSql.append("'' itfa_odeme_tarihi ");
			strSql.append("from isins i, ");
			strSql.append("isins_mics im, ");
			strSql.append("members m, ");
			strSql.append("sec_classes sc, ");
			strSql.append("sec_types st ");
			strSql.append("where im.isin_oid = i.objid ");
			strSql.append("AND i.mbr_id_oid  = m.objid ");
			strSql.append("AND im.isin_oid = i.objid ");
			strSql.append("AND i.mbr_id_oid = m.objid ");
			strSql.append("AND i.det_class_code=st.sec_type_code ");
			strSql.append("AND ST.SEC_CLASS_CODE_OID=sc.objid ");
			strSql.append("AND sc.SEC_CLASS_CODE='Fon' ");
			strSql.append("AND sc.RECORD_STATUS = 'A' ");
			strSql.append("AND st.RECORD_STATUS = 'A'");
			strSql.append("AND i.RECORD_STATUS  = 'A' ");
			strSql.append("AND im.RECORD_STATUS = 'A' ");
			strSql.append("AND m.RECORD_STATUS  = 'A' ");

			if (isin != null && !isin.equals("")) {
				strSql.append(" AND i.isin = ?");
				spOut.put("PARAMS", index, "-1", isin);
				index++;
			}
			if (mbrId != null && !mbrId.equals("")) {
				strSql.append(" AND m.mbr_id = ?");
				spOut.put("PARAMS", index, "-1", mbrId);
				index++;
			}

			if (exchCode != null && !exchCode.equals("")) {
				strSql.append(" AND im.CH_SEC_CODE like  NVL(?, '%') ");
				spOut.put("PARAMS", index, "-1", exchCode);
				index++;
			}

			if (dateStartMutualFund != null && !dateStartMutualFund.equals("")) {
				strSql.append(" AND ");
				strSql.append(" i.vadesi >= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateStartMutualFund);
				index++;
			}

			if (dateEndMutualFund != null && !dateEndMutualFund.equals("")) {
				strSql.append(" AND i.vadesi <= TO_DATE (?, 'YYYYMMDD') ");
				spOut.put("PARAMS", index, "-1", dateEndMutualFund);
				index++;
			}

			if (dateStartIssuer != null && !dateStartIssuer.equals("")) {
				strSql.append(" AND ");
				strSql.append(" i.exp_date >= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateStartIssuer);
				index++;
			}
			if (dateEndIssuer != null && !dateEndIssuer.equals("")) {
				strSql.append(" AND i.exp_date <= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateEndIssuer);
				index++;
			}
			strSql.append("minus ( ");
			strSql.append("SELECT   M.MBR_ID IHRACCI_UYE_KODU, ");
			strSql.append("M.TITLE IHRACCI_UNVAN , ");
			strSql.append("I.ISIN, ");
			strSql.append("I.ISIN_DESC ISIN_ACIKLAMA, ");
			strSql.append("I.DET_CLASS_CODE KIYMET_TURU, ");
			strSql.append("IM.CH_SEC_CODE TAKAS_KODU, ");
			strSql.append("TO_CHAR(I.EXP_DATE,'DD/MM/YYYY') IHRAC_TARIHI, ");
			strSql.append("TO_CHAR(I.VADESI,'DD/MM/YYYY') YATIRIM_DONEMI_BITIS_TARIHI , ");
			strSql.append("I.REG_CAPITAL_CEILING FON_TUTARI , ");
			strSql.append("I.CAPITAL/I.REG_VALUE TOPLAM_PAY , ");
			strSql.append("DECODE (IM.SEC_STAT, 'Y', 'Aktif', 'N', 'Pasif', '') KIYMET_DURUMU , ");
			strSql.append("'' ITFA_ODEME_TARIHI ");
			strSql.append("FROM   ISINS i, ISINS_MICS im, members m, FON_DESC fd, sec_classes sc, sec_types st  ");
			strSql.append("WHERE       IM.ISIN_OID = I.OBJID ");
			strSql.append("AND I.MBR_ID_OID = M.OBJID ");
			strSql.append(" AND i.det_class_code=st.sec_type_code ");
			strSql.append("AND ST.SEC_CLASS_CODE_OID=sc.objid ");
			strSql.append("AND fd.ISIN_OID = I.OBJID ");
			strSql.append("AND fd.RECORD_STATUS = 'A' ");
			strSql.append("AND I.RECORD_STATUS = 'A' ");
			strSql.append("AND IM.RECORD_STATUS = 'A' ");
			strSql.append("AND M.RECORD_STATUS = 'A' ");
			strSql.append(" AND sc.SEC_CLASS_CODE='Fon' ");
			strSql.append(" AND sc.RECORD_STATUS = 'A' ");
			strSql.append(" AND st.RECORD_STATUS = 'A'");

			if (isin != null && !isin.equals("")) {
				strSql.append(" AND i.isin = ?");
				spOut.put("PARAMS", index, "-1", isin);
				index++;
			}
			if (mbrId != null && !mbrId.equals("")) {
				strSql.append(" AND m.mbr_id = ?");
				spOut.put("PARAMS", index, "-1", mbrId);
				index++;
			}

			if (exchCode != null && !exchCode.equals("")) {
				strSql.append(" AND im.CH_SEC_CODE like  NVL(?, '%') ");
				spOut.put("PARAMS", index, "-1", exchCode);
				index++;
			}

			if (dateStartMutualFund != null && !dateStartMutualFund.equals("")) {
				strSql.append(" AND ");
				strSql.append(" i.vadesi >= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateStartMutualFund);
				index++;
			}

			if (dateEndMutualFund != null && !dateEndMutualFund.equals("")) {
				strSql.append(" AND i.vadesi <= TO_DATE (?, 'YYYYMMDD') ");
				spOut.put("PARAMS", index, "-1", dateEndMutualFund);
				index++;
			}

			if (dateStartIssuer != null && !dateStartIssuer.equals("")) {
				strSql.append(" AND ");
				strSql.append(" i.exp_date >= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateStartIssuer);
				index++;
			}
			if (dateEndIssuer != null && !dateEndIssuer.equals("")) {
				strSql.append(" AND i.exp_date <= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateEndIssuer);
				index++;
			}
			if (dateStartRedemption != null && !dateStartRedemption.equals("")) {
				strSql.append(" AND ");
				strSql.append(" fd.RDMP_PAY_DATE >= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateStartRedemption);
				index++;
			}
			if (dateEndRedemption != null && !dateEndRedemption.equals("")) {
				strSql.append(" AND fd.RDMP_PAY_DATE <= TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", dateEndRedemption);
				index++;
			}
			strSql.append(" )");
			strSql.append("union all ");
		}
		strSql.append("SELECT   M.MBR_ID IHRACCI_UYE_KODU, ");
		strSql.append("M.TITLE IHRACCI_UNVAN , ");
		strSql.append("I.ISIN, ");
		strSql.append("I.ISIN_DESC ISIN_ACIKLAMA, ");
		strSql.append("I.DET_CLASS_CODE KIYMET_TURU, ");
		strSql.append("IM.CH_SEC_CODE TAKAS_KODU, ");
		strSql.append("TO_CHAR(I.EXP_DATE,'DD/MM/YYYY') IHRAC_TARIHI, ");
		strSql.append("TO_CHAR(I.VADESI,'DD/MM/YYYY') YATIRIM_DONEMI_BITIS_TARIHI , ");
		strSql.append("I.REG_CAPITAL_CEILING FON_TUTARI , ");
		strSql.append("I.CAPITAL/I.REG_VALUE TOPLAM_PAY , ");
		strSql.append("DECODE (IM.SEC_STAT, 'Y', 'Aktif', 'N', 'Pasif', '') KIYMET_DURUMU , ");
		strSql.append("TO_CHAR(fd.RDMP_PAY_DATE,'DD/MM/YYYY') ITFA_ODEME_TARIHI ");
		strSql.append("FROM   ISINS i, ISINS_MICS im, members m, FON_DESC fd, sec_classes sc, sec_types st ");
		strSql.append("WHERE       IM.ISIN_OID = I.OBJID ");
		strSql.append("AND I.MBR_ID_OID = M.OBJID ");
		strSql.append("AND im.isin_oid = i.objid ");
		strSql.append("AND i.mbr_id_oid = m.objid ");
		strSql.append("AND i.det_class_code=st.sec_type_code ");
		strSql.append("AND ST.SEC_CLASS_CODE_OID=sc.objid ");
		strSql.append("AND fd.ISIN_OID = I.OBJID ");
		strSql.append("AND sc.SEC_CLASS_CODE='Fon' ");
		strSql.append("AND sc.record_status = 'A' ");
		strSql.append("AND st.record_status = 'A'");
		strSql.append("AND fd.RECORD_STATUS = 'A' ");
		strSql.append("AND I.RECORD_STATUS = 'A' ");
		strSql.append("AND IM.RECORD_STATUS = 'A' ");
		strSql.append("AND M.RECORD_STATUS = 'A' ");

		if (isin != null && !isin.equals("")) {
			strSql.append(" AND i.isin = ?");
			spOut.put("PARAMS", index, "-1", isin);
			index++;
		}
		if (mbrId != null && !mbrId.equals("")) {
			strSql.append(" AND m.mbr_id = ?");
			spOut.put("PARAMS", index, "-1", mbrId);
			index++;
		}

		if (exchCode != null && !exchCode.equals("")) {
			strSql.append(" AND im.CH_SEC_CODE like  NVL(?, '%') ");
			spOut.put("PARAMS", index, "-1", exchCode);
			index++;
		}

		if (dateStartMutualFund != null && !dateStartMutualFund.equals("")) {
			strSql.append(" AND ");
			strSql.append(" i.vadesi >= TO_DATE (?, 'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", dateStartMutualFund);
			index++;
		}

		if (dateEndMutualFund != null && !dateEndMutualFund.equals("")) {
			strSql.append(" AND i.vadesi <= TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index, "-1", dateEndMutualFund);
			index++;
		}

		if (dateStartIssuer != null && !dateStartIssuer.equals("")) {
			strSql.append(" AND ");
			strSql.append(" i.exp_date >= TO_DATE (?, 'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", dateStartIssuer);
			index++;
		}
		if (dateEndIssuer != null && !dateEndIssuer.equals("")) {
			strSql.append(" AND i.exp_date <= TO_DATE (?, 'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", dateEndIssuer);
			index++;
		}
		if (dateStartRedemption != null && !dateStartRedemption.equals("")) {
			strSql.append(" AND ");
			strSql.append(" fd.RDMP_PAY_DATE >= TO_DATE (?, 'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", dateStartRedemption);
			index++;
		}
		if (dateEndRedemption != null && !dateEndRedemption.equals("")) {
			strSql.append(" AND fd.RDMP_PAY_DATE <= TO_DATE (?, 'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", dateEndRedemption);
			index++;
		}

		strSql.append(" ORDER BY IHRACCI_UYE_KODU, ISIN ASC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
