/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP040 report.
 *
 */
public class RP042 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		if (!(bagIn.existsBagKey("Uye") && !bagIn.get("Uye").toString().equals("")))
			ExceptionHandler.throwCSException("Rapor sorgulaması için Üye parametresinin girilmesi zorunludur.");
		if (!(bagIn.existsBagKey("Tarih") && !bagIn.get("Tarih").toString().equals("")))
			ExceptionHandler.throwCSException("Rapor sorgulaması için Tarih parametresinin girilmesi zorunludur.");

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += "	SELECT /*RP042*/ ";
		sqlStr += "	  MBRS1.MBR_ID UYE, ";
		sqlStr += "	  AIM.MBR_ACC_NO HESAP_NO, ";
		sqlStr += "	  AIM.TITLE AD_SOYAD_UNVAN, ";
		sqlStr += "	  MCS.MIC MIC, ";
		sqlStr += "	  SAD.ADD_DEF_CODE EK_TANIM, ";
		sqlStr += "	  ISNS.ISIN ISIN, ";
		sqlStr += "	  ISNS.ISIN_DESC ISIN_TANIM, ";
		sqlStr += "	  DECODE(MBL.BS_FLAG, 'B', 'Alış', 'S', 'Satış') ALIS_SATIS, ";
		sqlStr += "	  MBL.AMOUNT ADET, ";
		sqlStr += "	  TO_CHAR(MBL.VALOR_DATE,'DD/MM/YYYY') TARIH, ";
		sqlStr += "   TO_CHAR(MBL.MBR_PROC_DATE,'DD/MM/YYYY') KURUM_ISLEM_TARIHI, ";
		sqlStr += "	  DECODE(MBL.ORDER_TYPE,'N','Yatırım Fonu Emirleri', ";
		sqlStr += "	  DECODE(MBL.ORDER_TYPE,'C','İptal Emirleri')) EMIR_TIPI, ";
		sqlStr += "	  DECODE(MBL.OP_STAT,'GR','Onay Bekleyenler', ";
		sqlStr += "	  DECODE(MBL.OP_STAT,'ON','İlk Kabul / İlk Red Bekleyenler', ";
		sqlStr += "	  DECODE(MBL.OP_STAT,'KG','Kabul Bekleyenler', ";
		sqlStr += "	  DECODE(MBL.OP_STAT,'KO','Kabul Onay', ";
		sqlStr += "	  DECODE(MBL.OP_STAT,'RG','Red Bekleyenler', ";
		sqlStr += "	  DECODE(MBL.OP_STAT,'IP','İptal', ";
		sqlStr += "	  DECODE(MBL.OP_STAT,'IG','İptal Emirleri Onay Bekleyenler'))))))) EMIR_DURUMU ";
		sqlStr += "	FROM ";
		sqlStr += "	  MFUND_BS_LIST MBL, ";
		sqlStr += "	  MEMBERS MBRS1, ";
		sqlStr += "	  MEMBERS MBRS2, ";
		sqlStr += "	  ISINS_MICS IM, ";
		sqlStr += "	  ISINS ISNS, ";
		sqlStr += "	  MICS MCS, ";
		sqlStr += "	  SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr += "	  ACCS_IN_MBRS AIM, ";
		sqlStr += "	  MEMBERS MBRS3, ";
		sqlStr += "	  MFUND_MBR_PARAMS PARAMS ";
		sqlStr += "	WHERE  ";
		sqlStr += "	  MBL.RECORD_STATUS='A' ";
		sqlStr += "	  AND MBRS1.RECORD_STATUS='A' ";
		sqlStr += "	  AND MBRS2.RECORD_STATUS='A' ";
		sqlStr += "	  AND IM.RECORD_STATUS='A' ";
		sqlStr += "	  AND ISNS.RECORD_STATUS='A' ";
		sqlStr += "	  AND MCS.RECORD_STATUS='A' ";
		sqlStr += "	  AND SAD.RECORD_STATUS='A' ";
		sqlStr += "	  AND AIM.RECORD_STATUS='A' ";
		sqlStr += "	  AND MBRS3.RECORD_STATUS='A' ";
		sqlStr += "	  AND MBL.II_MBR_ID_OID=MBRS1.OBJID ";
		sqlStr += "	  AND MBL.ISIN_MIC_OID=IM.OBJID ";
		sqlStr += "	  AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr += "	  AND ISNS.MBR_ID_OID=MBRS2.OBJID ";
		sqlStr += "	  AND IM.MIC_OID=MCS.OBJID ";
		sqlStr += "	  AND MBL.ADD_DEF_CODE_OID=SAD.OBJID ";
		sqlStr += "	  AND MBL.INV_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
		sqlStr += "	  AND AIM.MBR_ID_OID=MBRS3.OBJID ";
		sqlStr += "	  AND PARAMS.RECORD_STATUS = 'A' ";
		sqlStr += "	  AND PARAMS.ISIN_MIC_OID = IM.OBJID ";
		sqlStr += "	  AND PARAMS.MBR_ID_OID = MBRS1.OBJID ";
		sqlStr += "	  AND ISNS.OBJID = IM.ISIN_OID ";
		sqlStr += "	  AND MBL.OP_STAT = 'KO' ";

		if (bagIn.existsBagKey("Kurucu") && !bagIn.get("Kurucu").toString().equals("")) {
			sqlStr += "	  AND MBRS2.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Kurucu").toString());
			index++;
		}
		if (bagIn.existsBagKey("Uye") && !bagIn.get("Uye").toString().equals("")) {
			sqlStr += "	  AND MBRS1.MBR_ID LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Uye").toString());
			index++;
		}
		if (bagIn.existsBagKey("Alis_Satis") && !bagIn.get("Alis_Satis").toString().equals("")) {
			sqlStr += "	  AND MBL.BS_FLAG LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Alis_Satis").toString());
			index++;
		}
		if (bagIn.existsBagKey("Tarih") && !bagIn.get("Tarih").toString().equals("")) {
			sqlStr += "	  AND MBL.VALOR_DATE = TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Tarih").toString());
			index++;
		}
		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr += "	  AND MCS.MIC LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr += "	  AND ISNS.ISIN LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.existsBagKey("Ek_Tanim") && !bagIn.get("Ek_Tanim").toString().equals("")) {
			sqlStr += "	  AND SAD.ADD_DEF_CODE LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Ek_Tanim").toString());
			index++;
		}
		if (bagIn.existsBagKey("Hesap_No") && !bagIn.get("Hesap_No").toString().equals("")) {
			sqlStr += "	  AND AIM.MBR_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Hesap_No").toString());
			index++;
		}

		if (bagIn.existsBagKey("MBR_PROC_DATE") && !bagIn.get("MBR_PROC_DATE").toString().equals("")) {
			sqlStr += "AND MBL.MBR_PROC_DATE = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_PROC_DATE").toString());
			index++;
		}

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}
