package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP358 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String mbrId = bagIn.get("MBR_ID").toString();
		String capIncDate = bagIn.get("CAP_INC_DATE").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP358 Hak Kullanım İhraççı Bildirim Raporu */ " +
				"SELECT " +
				"'" + MKKDateTimeUtil.formatAsDateSlash() + "' OP_DATE,  " +
				"MEM.TITLE MBR_TITLE," +
				"TO_CHAR(SRI.CAP_INC_DATE, 'DD/MM/YYYY') CAP_INC_DATE, TO_CHAR(SRU.RU_CREATING_DATE, 'DD/MM/YYYY') RU_CREATING_DATE," +
				"ISIN.ISIN||' - '||DECODE (RU_TYPE, '15', 'BRUT', 'NET') ISIN, SUM (SRU.BAL_SUBJECT_TO_RU) BAL_SUBJECT_TO_RU," +
				"SUM (SRU.AMOUNT) AMOUNT, DECODE (RU_TYPE, '15', 'BRUT', 'NET') BRUT_NET," +
				"(ADDR.ADDRESS1" +
				"|| ' '" +
				"|| ADDR.ADDRESS2" +
				"|| ' '" +
				"|| ADDR.ADDRESS3" +
				"|| ' '" +
				"|| ADDR.POSTAL_CODE" +
				"|| ' '" +
				"|| ADDR.DISTRICT" +
				"|| ' '" +
				"|| COUNTY.COUNTY_DESC" +
				"|| '/'" +
				"|| CITY.CITY_DESC) MBR_ADDRESS " +
				"FROM SEC_RIGHT_USERS SRU," +
				"SEC_RU_INFOS SRI," +
				"MEMBERS MEM," +
				"ISINS_MICS IM," +
				"ISINS ISIN," +
				"ADDRESSES ADDR," +
				"COUNTIES COUNTY, " +
				"CITIES CITY " +
				"WHERE SRU.RECORD_STATUS = 'A' " +
				"AND SRI.RECORD_STATUS = 'A' " +
				"AND MEM.RECORD_STATUS = 'A' " +
				"AND IM.RECORD_STATUS = 'A' " +
				"AND ISIN.RECORD_STATUS = 'A' " +
				"AND ADDR.RECORD_STATUS = 'A' " +
				"AND COUNTY.RECORD_STATUS(+) = 'A' " +
				"AND CITY.RECORD_STATUS = 'A' " +
				"AND ADDR.TOWNSHIP = COUNTY.COUNTY_CODE(+) " +
				"AND ADDR.CITY_ID_OID = CITY.OBJID " +
				"AND SRI.MBR_ID_OID = MEM.OBJID " +
				"AND RU_TYPE IN ('15', '16') " +
				"AND SRU.RU_INFOS_OID = SRI.OBJID " +
				"AND SRI.CAP_INC_DATE = TO_DATE (?, 'YYYYMMDD') " +
				"AND MEM.MBR_ID = ? " +
				"AND IM.ISIN_OID = ISIN.OBJID " +
				"AND SRU.ISIN_MIC_OID = IM.OBJID " +
				"AND ADDR.MBR_ID_OID = MEM.OBJID " +
				"AND SRU.MBR_ID_OID <> SRI.MBR_ID_OID " +
				"AND SRU.OP_STAT <> 'OM' " +
				"GROUP BY   MEM.TITLE," +
				"SRI.CAP_INC_DATE," +
				"SRU.RU_INFOS_OID," +
				"SRU.RU_TYPE," +
				"ISIN.ISIN," +
				"SRU.RU_CREATING_DATE," +
				"ADDR.ADDRESS1," +
				"ADDR.ADDRESS2," +
				"ADDR.ADDRESS3," +
				"ADDR.POSTAL_CODE," +
				"ADDR.DISTRICT," +
				"ADDR.TOWNSHIP, " +
				"COUNTY.COUNTY_DESC," +
				"CITY.CITY_DESC " +
				"ORDER BY SRU.RU_CREATING_DATE, ISIN.ISIN, SRU.RU_TYPE");

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", capIncDate);
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
