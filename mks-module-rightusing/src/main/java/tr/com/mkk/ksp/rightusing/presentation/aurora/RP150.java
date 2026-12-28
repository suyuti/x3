/*
 * Created on 07.Tem.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP150 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		boolean reportTypeTemettu = Boolean.valueOf(bagIn.get("rbTemettu").toString().equals("1") ? true : false)
				? Boolean.valueOf(bagIn.get("rbTemettu").toString().equals("1") ? true : false) : Boolean.valueOf(bagIn.get("rbTemettu").toString());
		boolean reportTypeOrtaklik = Boolean.valueOf(bagIn.get("rbOrtaklik").toString().equals("1") ? true : false)
				? Boolean.valueOf(bagIn.get("rbOrtaklik").toString().equals("1") ? true : false)
				: Boolean.valueOf(bagIn.get("rbOrtaklik").toString());
		SP spOut = new SP();
		String opMembers = CacheUtil.getGeneralParamByKeyCode("RP150_TVS_OP_MBR_ID", "'TVS'").getKeyValue();
		StringBuilder strSql = new StringBuilder();
		strSql.append("/* RP150 Kapatılan Aracı Kurum Temettü raporu */ ");
		strSql.append("select ISLEM_TARIHI ISLEM_TARIHI,ODEME_TARIHI ODEME_TARIHI,ISIN ISIN, ");
		strSql.append("EK_TANIM EK_TANIM,IHR_UYE_KODU IHR_UYE_KODU,AK_UYE_KODU AK_UYE_KODU,HESAP_NO HESAP_NO,TEMETTU_TUTARI TEMETTU_TUTARI from ( ");
		strSql.append("SELECT ");
		strSql.append("TO_CHAR(SRI.TRANS_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, ");
		strSql.append("TO_CHAR(CAT.CORRBANK_TRANS_DATE, 'DD/MM/YYYY') AS ODEME_TARIHI, ");
		strSql.append("ISINS.ISIN AS ISIN, ");
		strSql.append("SAD.ADD_DEF_CODE AS EK_TANIM, ");
		strSql.append("MIHR.MBR_ID AS IHR_UYE_KODU, ");
		strSql.append("MAK.MBR_ID AS AK_UYE_KODU, ");
		strSql.append("AIM.MBR_ACC_NO AS HESAP_NO, ");
		strSql.append("SUM(SRU.AMOUNT) AS TEMETTU_TUTARI ");
		strSql.append("FROM ");
		strSql.append("SEC_RU_INFOS SRI, ");
		strSql.append("SEC_RIGHT_USERS SRU, ");
		strSql.append("ISINS_MICS IM, ");
		strSql.append("ISINS, ");
		strSql.append("SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append("MEMBERS MIHR, ");
		strSql.append("MEMBERS MAK, ");
		strSql.append("ACCS_IN_MBRS AIM, ");
		strSql.append("MEMBERS OPMBRS, ");
		strSql.append("CORRBANK_ACC_TRANSACTIONS CAT, ");
		strSql.append("SUB_ACCOUNTS SA ");
		strSql.append("WHERE ");
		strSql.append("SRI.RECORD_STATUS = 'A' ");
		strSql.append("AND	 SRU.RECORD_STATUS = 'A' ");
		strSql.append("AND	 IM.RECORD_STATUS = 'A' ");
		strSql.append("AND	 ISINS.RECORD_STATUS = 'A' ");
		strSql.append("AND	 SAD.RECORD_STATUS = 'A' ");
		strSql.append("AND	 MIHR.RECORD_STATUS = 'A' ");
		strSql.append("AND	 MAK.RECORD_STATUS = 'A' ");
		strSql.append("AND	 AIM.RECORD_STATUS = 'A' ");
		strSql.append("AND	 OPMBRS.RECORD_STATUS = 'A' ");
		strSql.append("AND (CAT.RECORD_STATUS(+) = 'A' ) ");
		strSql.append("AND SRU.CORR_BANK_TRANS_OID = CAT.OBJID(+) ");
		strSql.append("AND	 CAT.TRANS_DESC = '___' ");
		strSql.append("AND	 SRU.RU_INFOS_OID = SRI.OBJID ");
		strSql.append("AND	 SRI.ISIN_MIC_OID = IM.OBJID ");
		strSql.append("AND	 SRU.ISIN_MIC_OID = IM.OBJID ");
		strSql.append("AND	 ISINS.OBJID = IM.ISIN_OID ");
		strSql.append("AND	 SAD.OBJID = SRU.ADD_DEF_CODE_OID ");
		strSql.append("AND	 MIHR.OBJID = ISINS.MBR_ID_OID ");
		strSql.append("AND	 AIM.CSD_ACC_ID_OID = SRU.ACC_ID_OID ");
		strSql.append("AND	 MAK.OBJID = AIM.MBR_ID_OID ");
		strSql.append("AND	 OPMBRS.OBJID = MAK.OP_MBR_ID_OID ");
		strSql.append("AND	 SA.OBJID = SRU.SUB_ACC_CODE_OID ");
		strSql.append("AND	 SRU.AMOUNT > 0 ");
		strSql.append("AND	 SRU.OP_STAT = 'OK' ");
		strSql.append("AND	 OPMBRS.MBR_ID = ? ");

		if (reportTypeOrtaklik)
			strSql.append("AND	 SRU.RU_TYPE IN ('18' ) ");
		else if (reportTypeTemettu)
			strSql.append("AND	 SRU.RU_TYPE IN ('03', '15', '16') ");
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("opMbrId").toString());

		if (!"".equals(bagIn.get("ppIsin").toString())) {
			strSql.append("AND	 ISINS.ISIN = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin").toString());
		}
		if (!"".equals(bagIn.get("ppAkMbrId1").toString())) {
			strSql.append("AND MAK.MBR_ID >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAkMbrId1").toString());
		}
		if (!"".equals(bagIn.get("ppAkMbrId2").toString())) {
			strSql.append("AND MAK.MBR_ID <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAkMbrId2").toString());
		}
		if (!"".equals(bagIn.get("ppAccNo1").toString())) {
			strSql.append("AND AIM.MBR_ACC_NO >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAccNo1").toString());
		}
		if (!"".equals(bagIn.get("ppAccNo2").toString())) {
			strSql.append("AND AIM.MBR_ACC_NO <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAccNo2").toString());
		}
		if (!"".equals(bagIn.get("dtIslemTarihi1").toString())) {
			strSql.append("AND SRI.TRANS_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi1").toString());
		}
		if (!"".equals(bagIn.get("dtIslemTarihi2").toString())) {
			strSql.append("AND SRI.TRANS_DATE <= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi2").toString());
		}
		if (!"".equals(bagIn.get("dtOdemeTarihi1").toString())) {
			strSql.append("AND CAT.CORRBANK_TRANS_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtOdemeTarihi1").toString());
		}
		if (!"".equals(bagIn.get("dtOdemeTarihi2").toString())) {
			strSql.append("AND CAT.CORRBANK_TRANS_DATE <= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtOdemeTarihi2").toString());
		}
		strSql.append("AND  OPMBRS.OBJID != MAK.OBJID " +
				"GROUP BY SRI.TRANS_DATE, ISINS.ISIN, SAD.ADD_DEF_CODE, MIHR.MBR_ID, MAK.MBR_ID, AIM.MBR_ACC_NO, CAT.CORRBANK_TRANS_DATE ");
		strSql.append("UNION ALL");
		strSql.append(" SELECT  ");
		strSql.append(" TO_CHAR(SRI.TRANS_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI,  ");
		strSql.append(" TO_CHAR(CAT.CORRBANK_TRANS_DATE, 'DD/MM/YYYY') AS ODEME_TARIHI,  ");
		strSql.append(" ISINS.ISIN AS ISIN,  ");
		strSql.append(" SAD.ADD_DEF_CODE AS EK_TANIM,  ");
		strSql.append(" MIHR.MBR_ID AS IHR_UYE_KODU,  ");
		strSql.append(" MAK.MBR_ID AS AK_UYE_KODU,  ");
		strSql.append("	AIM.MBR_ACC_NO AS HESAP_NO,   ");
		strSql.append("	SUM(SRU.AMOUNT) AS TEMETTU_TUTARI   ");
		strSql.append("	FROM   ");
		strSql.append("	SEC_RU_INFOS SRI,   ");
		strSql.append("	SEC_RIGHT_USERS SRU,   ");
		strSql.append("	ISINS_MICS IM,   ");
		strSql.append("	ISINS,   ");
		strSql.append("	SEC_ADDITIONAL_DEFS SAD,   ");
		strSql.append("	MEMBERS MIHR,   ");
		strSql.append("	MEMBERS MAK,   ");
		strSql.append("	ACCS_IN_MBRS AIM,   ");
		strSql.append("	CORRBANK_ACC_TRANSACTIONS CAT,   ");
		strSql.append("	SUB_ACCOUNTS SA   ");
		strSql.append("	WHERE   ");
		strSql.append("	SRI.RECORD_STATUS = 'A'   ");
		strSql.append("    AND	 SRU.RECORD_STATUS = 'A'   ");
		strSql.append("	AND	 IM.RECORD_STATUS = 'A'   ");
		strSql.append("	AND	 ISINS.RECORD_STATUS = 'A'   ");
		strSql.append("	AND	 SAD.RECORD_STATUS = 'A'   ");
		strSql.append("    AND	 MIHR.RECORD_STATUS = 'A'   ");
		strSql.append("	AND	 MAK.RECORD_STATUS = 'A'   ");
		strSql.append("	AND	 AIM.RECORD_STATUS = 'A'   ");
		strSql.append("	AND (CAT.RECORD_STATUS(+) = 'A' )  ");
		strSql.append("	AND SRU.CORR_BANK_TRANS_OID = CAT.OBJID(+)   ");
		strSql.append("	AND	 CAT.TRANS_DESC = '___'   ");
		strSql.append("	AND	 SRU.RU_INFOS_OID = SRI.OBJID   ");
		strSql.append("	AND	 SRI.ISIN_MIC_OID = IM.OBJID   ");
		strSql.append("	AND	 SRU.ISIN_MIC_OID = IM.OBJID   ");
		strSql.append("	AND	 ISINS.OBJID = IM.ISIN_OID   ");
		strSql.append("	AND	 SAD.OBJID = SRU.ADD_DEF_CODE_OID   ");
		strSql.append("	AND	 MIHR.OBJID = ISINS.MBR_ID_OID   ");
		strSql.append("	AND	 AIM.CSD_ACC_ID_OID = SRU.ACC_ID_OID   ");
		strSql.append("	AND	 MAK.OBJID = AIM.MBR_ID_OID   ");
		strSql.append("	AND	 SA.OBJID = SRU.SUB_ACC_CODE_OID   ");
		strSql.append("	AND	 SRU.AMOUNT > 0   ");
		strSql.append("	AND	 SRU.OP_STAT = 'OK'   ");
		strSql.append("	AND	 MAK.MBR_ID IN(  ");
		strSql.append(opMembers);
		strSql.append(")");

		if (reportTypeOrtaklik)
			strSql.append("	AND	 SRU.RU_TYPE IN ('18' )  ");
		else if (reportTypeTemettu)
			strSql.append("	AND	 SRU.RU_TYPE IN ('03', '15', '16')  ");
		// spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("opMbrId").toString());

		if (!"".equals(bagIn.get("ppIsin").toString())) {
			strSql.append("	AND	 ISINS.ISIN = ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin").toString());
		}
		if (!"".equals(bagIn.get("ppAkMbrId1").toString())) {
			strSql.append("	AND MAK.MBR_ID >= ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAkMbrId1").toString());
		}
		if (!"".equals(bagIn.get("ppAkMbrId2").toString())) {
			strSql.append("	AND MAK.MBR_ID <= ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAkMbrId2").toString());
		}
		if (!"".equals(bagIn.get("ppAccNo1").toString())) {
			strSql.append("	AND AIM.MBR_ACC_NO >= ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAccNo1").toString());
		}
		if (!"".equals(bagIn.get("ppAccNo2").toString())) {
			strSql.append("	AND AIM.MBR_ACC_NO <= ?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAccNo2").toString());
		}
		if (!"".equals(bagIn.get("dtIslemTarihi1").toString())) {
			strSql.append("	AND SRI.TRANS_DATE >= TO_DATE(?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi1").toString());
		}
		if (!"".equals(bagIn.get("dtIslemTarihi2").toString())) {
			strSql.append("	AND SRI.TRANS_DATE <= TO_DATE(?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi2").toString());
		}
		if (!"".equals(bagIn.get("dtOdemeTarihi1").toString())) {
			strSql.append("	AND CAT.CORRBANK_TRANS_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtOdemeTarihi1").toString());
		}
		if (!"".equals(bagIn.get("dtOdemeTarihi2").toString())) {
			strSql.append("	AND CAT.CORRBANK_TRANS_DATE <= TO_DATE(?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtOdemeTarihi2").toString());
		}

		strSql.append("	GROUP BY SRI.TRANS_DATE, ISINS.ISIN, SAD.ADD_DEF_CODE, MIHR.MBR_ID, MAK.MBR_ID, AIM.MBR_ACC_NO, CAT.CORRBANK_TRANS_DATE  ");
		strSql.append(") order by ISLEM_TARIHI,ODEME_TARIHI,ISIN,EK_TANIM,IHR_UYE_KODU,AK_UYE_KODU,HESAP_NO,TEMETTU_TUTARI ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
