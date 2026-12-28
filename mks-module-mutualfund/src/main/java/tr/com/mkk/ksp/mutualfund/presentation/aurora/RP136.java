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
 * Java class to produce the report SQL for RP136 report.
 *
 */
public class RP136 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		if (!(bagIn.existsBagKey("Tarih") && !bagIn.get("Tarih").toString().equals("")))
			ExceptionHandler.throwCSException("Rapor sorgulaması için Tarih parametresinin girilmesi zorunludur.");

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " SELECT /*RP136*/ ";
		sqlStr += " MBRS1.MBR_ID UYE, ";
		sqlStr += " MC1.MBR_CLASS_DESC UYE_TURU, ";
		sqlStr += " AIM.TITLE AD_SOYAD_UNVAN, ";
		sqlStr += " AIM.MBR_ACC_NO HESAP_NO, ";
		sqlStr += " MBRS2.MBR_ID KURUCU, ";
		sqlStr += " MCS.MIC MIC, ";
		sqlStr += " SAD.ADD_DEF_CODE EK_TANIM, ";
		sqlStr += " ISNS.ISIN ISIN, ";
		sqlStr += " ISNS.ISIN_DESC ISIN_TANIM, ";
		sqlStr += " DECODE(MBL.BS_FLAG, 'B', 'Alış', 'S', 'Satış') ALIS_SATIS, ";
		sqlStr += " MBL.AMOUNT ADET, ";
		sqlStr += " TO_CHAR(MBL.VALOR_DATE,'DD/MM/YYYY') TARIH, ";
		sqlStr += " TO_CHAR(MBL.MBR_PROC_DATE,'DD/MM/YYYY') KURUM_ISLEM_TARIHI, ";
		sqlStr += " DECODE(MBL.ORDER_TYPE,'N','Yatırım Fonu Emirleri', ";
		sqlStr += " DECODE(MBL.ORDER_TYPE,'C','İptal Emirleri')) EMIR_TIPI, ";
		sqlStr += " DECODE(MBL.OP_STAT,'GR','Onay Bekleyenler', ";
		sqlStr += " DECODE(MBL.OP_STAT,'ON','İlk Kabul / İlk Red Bekleyenler', ";
		sqlStr += " DECODE(MBL.OP_STAT,'KG','Kabul Bekleyenler', ";
		sqlStr += " DECODE(MBL.OP_STAT,'KO','Kabul Onay', ";
		sqlStr += " DECODE(MBL.OP_STAT,'RG','Red Bekleyenler', ";
		sqlStr += " DECODE(MBL.OP_STAT,'IP','İptal', ";
		sqlStr += " DECODE(MBL.OP_STAT,'IG','İptal Emirleri Onay Bekleyenler', ";
		sqlStr += " DECODE(MBL.OP_STAT,'RO','Ret Onay', ";
		sqlStr += " DECODE(MBL.OP_STAT,'DG','Düzeltme'))))))))) EMIR_DURUMU ";
		sqlStr += " FROM ";
		sqlStr += " MFUND_BS_LIST MBL, ";
		sqlStr += " MEMBERS MBRS1, ";
		sqlStr += " MEMBER_CLASSES MC1, ";
		sqlStr += " MEMBERS MBRS2, ";
		sqlStr += " ISINS_MICS IM, ";
		sqlStr += " ISINS ISNS, ";
		sqlStr += " MICS MCS, ";
		sqlStr += " SEC_ADDITIONAL_DEFS SAD, ";
		sqlStr += " ACCS_IN_MBRS AIM, ";
		sqlStr += " MEMBERS MBRS3 ";
		sqlStr += " WHERE ";
		sqlStr += " MBL.RECORD_STATUS='A' ";
		sqlStr += " AND MBRS1.RECORD_STATUS='A' ";
		sqlStr += " AND MC1.RECORD_STATUS='A' ";
		sqlStr += " AND MBRS2.RECORD_STATUS='A' ";
		sqlStr += " AND IM.RECORD_STATUS='A' ";
		sqlStr += " AND ISNS.RECORD_STATUS='A' ";
		sqlStr += " AND MCS.RECORD_STATUS='A' ";
		sqlStr += " AND SAD.RECORD_STATUS='A' ";
		sqlStr += " AND AIM.RECORD_STATUS='A' ";
		sqlStr += " AND MBRS3.RECORD_STATUS='A' ";
		sqlStr += " AND MBL.II_MBR_ID_OID=MBRS1.OBJID ";
		sqlStr += " AND MBRS1.MBR_CLASS_CODE_OID=MC1.OBJID ";
		sqlStr += " AND MBL.ISIN_MIC_OID=IM.OBJID ";
		sqlStr += " AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr += " AND ISNS.MBR_ID_OID=MBRS2.OBJID ";
		sqlStr += " AND IM.MIC_OID=MCS.OBJID ";
		sqlStr += " AND MBL.ADD_DEF_CODE_OID=SAD.OBJID ";
		sqlStr += " AND MBL.INV_ACC_ID_OID=AIM.CSD_ACC_ID_OID ";
		sqlStr += " AND AIM.MBR_ID_OID=MBRS3.OBJID ";
		sqlStr += " AND MBL.OP_STAT NOT IN ('KO') ";

		if (bagIn.existsBagKey("Uye") && !bagIn.get("Uye").toString().equals("")) {
			sqlStr += " AND MBRS1.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Uye").toString());
			index++;
		}
		if (bagIn.existsBagKey("Tarih") && !bagIn.get("Tarih").toString().equals("")) {
			sqlStr += " AND MBL.VALOR_DATE = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Tarih").toString());
			index++;
		}
		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr += " AND MCS.MIC = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr += " AND ISNS.ISIN = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.existsBagKey("Ek_Tanim") && !bagIn.get("Ek_Tanim").toString().equals("")) {
			sqlStr += " AND SAD.ADD_DEF_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Ek_Tanim").toString());
			index++;
		}
		if (bagIn.existsBagKey("Hesap_No") && !bagIn.get("Hesap_No").toString().equals("")) {
			sqlStr += " AND AIM.MBR_ACC_NO = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Hesap_No").toString());
			index++;
		}
		if (bagIn.existsBagKey("EMIR_DURUMU") && !bagIn.get("EMIR_DURUMU").toString().equals("")) {
			sqlStr += " AND MBL.OP_STAT = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("EMIR_DURUMU").toString());
			index++;
		}
		if (bagIn.existsBagKey("Kurucu") && !bagIn.get("Kurucu").toString().equals("")) {
			sqlStr += " AND MBRS2.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("Kurucu").toString());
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
