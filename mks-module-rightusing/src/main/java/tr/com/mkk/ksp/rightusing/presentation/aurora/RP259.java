/*
 * Created on 07.Tem.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author ManoWaR
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP259 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String ihrMbrId = bagIn.get("IHR_MBR_ID").toString();
		String akMbrId = bagIn.get("AK_MBR_ID").toString();
		String accStart = bagIn.get("ACC_START").toString();
		String accEnd = bagIn.get("ACC_END").toString();
		String isinStart = bagIn.get("ISIN_START").toString();
		String isinEnd = bagIn.get("ISIN_END").toString();
		String startDate = bagIn.get("AK_TALEP_TARIHI_START").toString();
		String endDate = bagIn.get("AK_TALEP_TARIHI_END").toString();
		String addDefCode = bagIn.get("ADD_DEF_CODE").toString();
		String hkRefNo = bagIn.get("HK_REF_NO").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT /* RP259 Brüt Net Temettü Fark Talepleri Raporu */ ");
		strSql.append("TO_CHAR(SRI.CAP_INC_DATE, 'DD/MM/YYYY') as HK_KAYIT_TARIHI, ");
		strSql.append("TO_CHAR(RUDIST.COMISSION_DATE,'DD/MM/YYYY') as AK_TALEP_TARIHI, ");
		strSql.append("SRI.RU_REFNO as HK_REF_NO, ");
		strSql.append("ISIN.ISIN AS ISIN, ");
		strSql.append("ISIN.ISIN_DESC AS ISIN_ACIKLAMA,  ");
		strSql.append("AKMBR.MBR_ID as UYE, ");
		strSql.append("AIM.MBR_ACC_NO AS HESAP, ");
		strSql.append(" SAD.ADD_DEF_CODE AS EK_TANIM, ");
		strSql.append(" DIVDIST.TITLE AS UNVAN, ");
		strSql.append(" DIVDIST.TAX_NO AS VERGI_NO, ");
		strSql.append(" DIVDIST.TAX_DEPT AS VERGI_DAIRESI, ");
		strSql.append(" DIVDIST.REASON_EXPLANATION AS REASON_EXPLANATION, ");
		strSql.append(" REPLACE (divdist.adress, CHR(13) || CHR (10) , ' ') AS ADRES, ");
		strSql.append(" COU.COUNTRY_DESC AS MUKIM_OLUNAN_ULKE, ");
		strSql.append(" DIVDIST.PERM_AGENT_TITLE AS KANUNI_TEMSILCI, ");
		strSql.append(" RUNET.AMOUNT AS TAHSIL_EDILEN_NET_TEMETTU, ");
		strSql.append(" RUDIST.AMOUNT AS TALEP_EDILEN_TEMETTU_FARK, ");
		strSql.append(" DIVDIST.OP_STAT AS TALEP_DURUMU, ");
		strSql.append(" DECODE(DIVDIST.REQUEST_REASON, 'A', 'BRÜT TEMETTÜ TALEBİNİN İLETİLMEMİŞ OLMASI'," +
				"									   'B', 'YATIRIMCIYA AiT KİMLİK TİPİNİN TÜZEL OLMAMASI'," +
				"									   'C', 'HESABIN MÜŞTEREK OLMASI'," +
				"									   'D', 'YABANCI DAR MüKELLEF FONA İKTİSAP EDİLMİŞ KIYMETLER'," +
				"									   'E', 'ÇİFTE VERGİYİ ÖNLEME ANLAŞMASI' )AS FARK_TALEP_NEDENI ");
		strSql.append(" FROM SEC_RIGHT_USERS RUDIST, ");
		strSql.append(" SEC_RIGHT_USERS RUNET, ");
		strSql.append(" DIV_DISTINCTION_REQ_INVS DIVDIST, ");
		strSql.append(" ACCS_IN_MBRS AIM, ");
		strSql.append(" MEMBERS AKMBR, ");
		strSql.append(" MEMBERS IHRMBR, ");
		strSql.append(" ISINS ISIN, ");
		strSql.append(" ISINS_MICS IM, ");
		strSql.append(" SUB_ACCOUNTS SUBACC, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append(" COUNTRIES COU, ");
		strSql.append(" SEC_RU_INFOS SRI ");
		strSql.append(" WHERE RUDIST.RECORD_STATUS = 'A' ");
		strSql.append(" AND RUNET.RECORD_STATUS = 'A' ");
		strSql.append(" AND DIVDIST.RECORD_STATUS = 'A' ");
		strSql.append(" AND AIM.RECORD_STATUS = 'A' ");
		strSql.append(" AND AKMBR.RECORD_STATUS = 'A' ");
		strSql.append(" AND IHRMBR.RECORD_STATUS = 'A' ");
		strSql.append(" AND ISIN.RECORD_STATUS = 'A' ");
		strSql.append(" AND IM.RECORD_STATUS = 'A' ");
		strSql.append(" AND SUBACC.RECORD_STATUS = 'A' ");
		strSql.append(" AND SAD.RECORD_STATUS = 'A' ");
		strSql.append(" AND COU.RECORD_STATUS(+) = 'A' ");
		strSql.append(" AND SRI.RECORD_STATUS = 'A' ");
		strSql.append(" AND IHRMBR.OBJID = ISIN.MBR_ID_OID ");
		strSql.append(" AND DIVDIST.COUNTRY_CODE_OID = COU.OBJID(+) ");
		strSql.append(" AND rudist.RU_INFOS_OID = sri.OBJID ");
		strSql.append(" AND ((RUDIST.OBJID = DIVDIST.DIST_SEC_RIGHT_USERS_OID) ");
		strSql.append(" AND (RUNET.OBJID = DIVDIST.NET_SEC_RIGHT_USERS_OID) ");
		strSql.append(" AND (RUNET.SUB_ACC_CODE_OID = SUBACC.OBJID) ");
		strSql.append(" AND (IM.ISIN_OID = ISIN.OBJID) ");
		strSql.append(" AND (RUNET.ISIN_MIC_OID = IM.OBJID) ");
		strSql.append(" AND (RUNET.MBR_ID_OID = AKMBR.OBJID) ");
		strSql.append(" AND (RUNET.ACC_ID_OID = AIM.CSD_ACC_ID_OID) ");
		strSql.append(" AND (RUNET.ADD_DEF_CODE_OID = SAD.OBJID) ");
		strSql.append(" AND (AIM.MBR_ID_OID = AKMBR.OBJID) ");
		strSql.append(" AND (DIVDIST.AP_FLAG = 'A')) ");
		// strSql.append(" AND (SRI.CAP_INC_DATE BETWEEN TO_DATE(NVL(?,
		// '00010101'),'YYYYMMDD') and TO_DATE(NVL(?, '29990101'),'YYYYMMDD')
		// ");
		// strSql.append(" OR SRI.TRANS_DATE BETWEEN TO_DATE(NVL(?,
		// '00010101'),'YYYYMMDD') and TO_DATE(NVL(?, '29990101'),'YYYYMMDD'))
		// ");
		if (null != ihrMbrId && !"".equals(ihrMbrId)) {
			strSql.append(" AND (IHRMBR.MBR_ID = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ihrMbrId);
		}

		if (null != akMbrId && !"".equals(akMbrId)) {
			strSql.append(" AND (AKMBR.MBR_ID = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", akMbrId);
		}

		if (null != addDefCode && !"".equals(addDefCode)) {
			strSql.append(" AND (SAD.ADD_DEF_CODE = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
		}

		if (null != accStart && !"".equals(accStart)) {
			strSql.append(" AND (AIM.MBR_ACC_NO >= ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accStart);
		}

		if (null != accEnd && !"".equals(accEnd)) {
			strSql.append(" AND (AIM.MBR_ACC_NO <= ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accEnd);
		}

		if (null != isinStart && !"".equals(isinStart)) {
			strSql.append(" AND (ISIN.ISIN >= ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isinStart);
		}

		if (null != isinEnd && !"".equals(isinEnd)) {
			strSql.append(" AND (ISIN.ISIN <= ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isinEnd);
		}

		if (null != startDate && !"".equals(startDate)) {
			strSql.append(" AND (RUDIST.COMISSION_DATE >= TO_DATE(?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", startDate);
		}
		if (null != endDate && !"".equals(endDate)) {
			strSql.append(" AND (RUDIST.COMISSION_DATE <= TO_DATE(?, 'YYYYMMDD')) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", endDate);
		}

		if (!StringUtils.isEmpty(hkRefNo)) {
			strSql.append(" AND (SRI.RU_REFNO = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", hkRefNo);
		}
		// strSql.append(" ORDER BY AIM.MBR_ACC_NO ASC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
