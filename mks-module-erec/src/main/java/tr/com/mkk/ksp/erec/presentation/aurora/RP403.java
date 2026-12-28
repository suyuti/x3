package tr.com.mkk.ksp.erec.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP403 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder buffer = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		buffer.append("SELECT PROJE_KODU, "
				+ "       PROJE_ADI,"
				+ "       BLOK,"
				+ "       KAT_NO,"
				+ "       DAIRE_NO,"
				+ "       DURUMU,"
				+ "       OP_STAT,"
				+ "       IHRACCI_UYE,"
				+ "       RECORD_STATUS"
				+ "  FROM (SELECT A.PROJE_KODU,"
				+ "               A.PROJE_ADI,"
				+ "               B.BLOK,"
				+ "               B.KAT_NO,"
				+ "               B.DAIRE_NO,"
				+ "               CASE"
				+ "                 WHEN D.OP_STAT = 'GR'"
				+ "                 THEN 'Aracı Kurum Giriş'"
				+ "                 WHEN D.OP_STAT = 'ON'"
				+ "                 THEN 'Aracı Kurum Onay'"
				+ "                 WHEN D.OP_STAT = 'KG'"
				+ "                 THEN 'Asli Edim Giriş'"
				+ "                 WHEN D.OP_STAT = 'KO'"
				+ "                 THEN 'Asli Edim Onaylanan'"
				+ "               END DURUMU,"
				+ "               D.OP_STAT,"
				+ "               MBR.MBR_ID  IHRACCI_UYE,"
				+ "               A.RECORD_STATUS "
				+ "          FROM GMS_PROJECT_DESC A,"
				+ "               GMS_FLAT_DESC B,"
				+ "               GMS_PRIMARY_OBL_REQS D,"
				+ "               ISINS ISIN,"
				+ "               GMS_DESC DETAIL,"
				+ "               MEMBERS MBR"
				+ "            WHERE A.OBJID   = B.PROJE_OID"
				+ "              AND B.OBJID   = D.FLAT_DESC_OID"
				+ "              AND A.OBJID = DETAIL.PROJE_OID"
				+ "              AND DETAIL.ISIN_OID = ISIN.OBJID"
				+ "              AND ISIN.MBR_ID_OID = MBR.OBJID"
				+ "              AND DETAIL.RECORD_STATUS='A'"
				+ "              AND A.RECORD_STATUS = 'A'"
				+ "              AND B.RECORD_STATUS = 'A'"
				+ "              AND D.RECORD_STATUS = 'A'"
				+ "              AND D.OP_STAT      IN ('GR','ON','KG','KO')"
				+ "              AND DETAIL.OP_TYPE = 'A'"
				+ "        UNION"
				+ "       SELECT A.PROJE_KODU,"
				+ "              A.PROJE_ADI,"
				+ "              B.BLOK,"
				+ "              B.KAT_NO,"
				+ "              B.DAIRE_NO,"
				+ "              'Talep İletilmemiş' DURUMU,"
				+ "              NULL OP_STAT,"
				+ "              MBR.MBR_ID  IHRACCI_UYE,"
				+ "              A.RECORD_STATUS"
				+ "         FROM GMS_PROJECT_DESC A,"
				+ "              GMS_FLAT_DESC B,"
				+ "              ISINS ISIN,"
				+ "              GMS_DESC DETAIL,"
				+ "              MEMBERS MBR"
				+ "        WHERE A.OBJID   = B.PROJE_OID"
				+ "          AND A.RECORD_STATUS = 'A'"
				+ "          AND B.RECORD_STATUS = 'A'"
				+ "          AND A.OBJID = DETAIL.PROJE_OID"
				+ "          AND DETAIL.ISIN_OID = ISIN.OBJID"
				+ "          AND ISIN.MBR_ID_OID = MBR.OBJID"
				+ "          AND DETAIL.RECORD_STATUS='A'"
				+ "          AND DETAIL.OP_TYPE = 'A'"
				+ "          AND NOT EXISTS (SELECT 1 FROM GMS_PRIMARY_OBL_REQS C WHERE B.OBJID   = C.FLAT_DESC_OID) "
				+ "  ) "
				+ "  WHERE RECORD_STATUS = 'A' ");

		if (bagIn.existsBagKey("PROJE_KODU") && !bagIn.get("PROJE_KODU").toString().equals("")) {
			buffer.append("AND PROJE_KODU = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("PROJE_KODU").toString());
			index++;
		}

		if (bagIn.existsBagKey("BLOK") && !bagIn.get("BLOK").toString().equals("")) {
			buffer.append("AND BLOK = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("BLOK").toString());
			index++;
		}

		if (bagIn.existsBagKey("KAT_NO") && !bagIn.get("KAT_NO").toString().equals("")) {
			buffer.append("AND KAT_NO = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KAT_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("DAIRE_NO") && !bagIn.get("DAIRE_NO").toString().equals("")) {
			buffer.append("AND DAIRE_NO = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DAIRE_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("DURUMU") && !bagIn.get("DURUMU").toString().equals("")) {
			buffer.append("AND DURUMU = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DURUMU").toString());
			index++;
		}

		if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
			buffer.append("AND IHRACCI_UYE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
			index++;
		}

		sqlSp.put("SQL_STR", buffer.toString());

		return sqlSp;

	}

}
