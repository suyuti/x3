package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP060 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		String sqlStr = " /* RP060 Oppose Raporu */ ";
		sqlStr = sqlStr + "SELECT ";
		sqlStr = sqlStr + "OPP.OPPOSE_REFNO, ";
		sqlStr = sqlStr + "OPP.OPPOSE_STAT DURUM_KODU, ";
		sqlStr = sqlStr + "TO_CHAR(OPP.NOTIF_DATE,'DD/MM/YYYY') OPPOSE_KARAR_TARIHI, ";
		sqlStr = sqlStr + "OPP.COURT_NAME MAHKEME, OPP.FILE_NO DOSYA_NO,";
		sqlStr = sqlStr + "MBRS1.MBR_ID KURUM_KODU, AIM.MBR_ACC_NO YATIRIMCI_HESAP, ";
		sqlStr = sqlStr + "ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, OPP.DEN_KUPUR KUPUR, ";
		sqlStr = sqlStr + "OPP.DEN_SERIES TERTIP, OPP.DEN_SERIES_GROUP TERTIP_GRUBU,  ";
		sqlStr = sqlStr + "OPP.DEN_NOMINEE_BEARER NAMA_HAMILINE, OPP.DEN_START_SERIALNO BASLANGIC_SERI_NO, ";
		sqlStr = sqlStr + "OPP.DEN_END_SERIALNO  BITIS_SERI_NO, ";
		sqlStr = sqlStr + "MBRU.MBR_USERCODE ISLEMI_YAPAN_KULLANICI, ";
		sqlStr = sqlStr + "DECODE(OPP.SEC_STAT, 'N', 'Normal', 'O', 'Oppose', 'X', 'İptal', '') KIYMET_DURUMU ";
		sqlStr = sqlStr + "FROM OPPOSES OPP, MEMBERS MBRS1, MEMBERS MBRS2, MBR_USERS MBRU, ";
		sqlStr = sqlStr + "MESSAGES MSG, ACCS_IN_MBRS AIM, ISINS ISNS, SEC_ADDITIONAL_DEFS SAD ";
		sqlStr = sqlStr + "WHERE OPP.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND (MBRS1.RECORD_STATUS='A' or MBRS1.OBJID is null)  ";
		sqlStr = sqlStr + "AND MBRS2.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND (MBRU.RECORD_STATUS='A' or MBRU.OBJID is null) ";
		sqlStr = sqlStr + "AND (MSG.RECORD_STATUS='A' or MSG.OBJID is null) ";
		sqlStr = sqlStr + "AND (AIM.RECORD_STATUS='A' or AIM.OBJID is null) ";
		sqlStr = sqlStr + "AND ISNS.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND SAD.RECORD_STATUS='A' ";
		sqlStr = sqlStr + "AND OPP.MBR_ID_OID=MBRS1.OBJID(+) ";
		sqlStr = sqlStr + "AND OPP.MSG_ID_OID=MSG.OBJID(+) ";
		sqlStr = sqlStr + "AND MBRU.OBJID(+) = MSG.SDR_USERCODE_OID ";
		sqlStr = sqlStr + "AND ISNS.MBR_ID_OID=MBRS2.OBJID ";
		sqlStr = sqlStr + "AND OPP.INV_ACC_ID_OID=AIM.CSD_ACC_ID_OID(+) ";
		sqlStr = sqlStr + "AND OPP.ISIN_OID=ISNS.OBJID ";
		sqlStr = sqlStr + "AND OPP.ADD_DEF_CODE_OID=SAD.OBJID ";
		// sqlStr =sqlStr +"AND OPP.INV_ACC_ID_OID=AIM.CSD_ACC_ID_OID(+) ";

		// parametreler
		String IHRACCI_KURUM_KODU = bagIn.get("IHRACCI_KURUM_KODU").toString();
		String ISIN = bagIn.get("ISIN").toString();
		String EK_TANIM = bagIn.get("EK_TANIM").toString();
		String OPPOSE_KARAR_TARIHI1 = bagIn.get("OPPOSE_KARAR_TARIHI1").toString();
		String OPPOSE_KARAR_TARIHI2 = bagIn.get("OPPOSE_KARAR_TARIHI2").toString();
		String MAHKEME_DOSYA_ADI = bagIn.get("MAHKEME_DOSYA_ADI").toString();
		String DOSYA_NO = bagIn.get("DOSYA_NO").toString();
		String KURUM_KODU = bagIn.get("KURUM_KODU").toString();
		String YATIRIMCI_HESAP_NUMARASI = bagIn.get("YATIRIMCI_HESAP_NUMARASI").toString();
		String DURUMU = bagIn.get("DURUMU").toString();
		String KIYMET_DURUMU = bagIn.get("SEC_STAT").toString();

		if (!IHRACCI_KURUM_KODU.equals("")) {
			sqlStr = sqlStr + "AND MBRS2.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", IHRACCI_KURUM_KODU);
			index++;
		}
		if (!ISIN.equals("")) {
			sqlStr = sqlStr + "AND ISNS.ISIN = ? ";
			sqlSp.put("PARAMS", index, "-1", ISIN);
			index++;
		}
		if (!EK_TANIM.equals("")) {
			sqlStr = sqlStr + "AND SAD.ADD_DEF_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", EK_TANIM);
			index++;
		}
		if (!OPPOSE_KARAR_TARIHI1.equals("") || !OPPOSE_KARAR_TARIHI2.equals("")) {
			sqlStr = sqlStr + "AND TO_CHAR(OPP.NOTIF_DATE,'YYYYMMDD') BETWEEN NVL( ? ,'00010101') AND NVL( ?,'99991231')";
			sqlSp.put("PARAMS", index, "-1", OPPOSE_KARAR_TARIHI1);
			index++;
			sqlSp.put("PARAMS", index, "-1", OPPOSE_KARAR_TARIHI2);
			index++;
		}
		if (!MAHKEME_DOSYA_ADI.equals("")) {
			sqlStr = sqlStr + "AND OPP.COURT_NAME = ? ";
			sqlSp.put("PARAMS", index, "-1", MAHKEME_DOSYA_ADI);
			index++;
		}
		if (!DOSYA_NO.equals("")) {
			sqlStr = sqlStr + "AND OPP.FILE_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", DOSYA_NO);
			index++;
		}
		if (!KURUM_KODU.equals("")) {
			sqlStr = sqlStr + "AND MBRS1.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", KURUM_KODU);
			index++;
		}
		if (!YATIRIMCI_HESAP_NUMARASI.equals("")) {
			sqlStr = sqlStr + "AND AIM.MBR_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", YATIRIMCI_HESAP_NUMARASI);
			index++;
		}
		if (!DURUMU.equals("")) {
			sqlStr = sqlStr + "AND OPP.OPPOSE_STAT = ? ";
			sqlSp.put("PARAMS", index, "-1", DURUMU);
			index++;
		}
		if (!"".equals(KIYMET_DURUMU)) {
			sqlStr = sqlStr + "AND OPP.SEC_STAT = ? ";
			sqlSp.put("PARAMS", index, "-1", KIYMET_DURUMU);
			index++;
		}

		sqlStr = sqlStr + " order by OPP.NOTIF_DATE desc ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;

	}
}