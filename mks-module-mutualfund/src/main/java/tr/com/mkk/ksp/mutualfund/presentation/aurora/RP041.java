/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP041 report.
 *
 */
public class RP041 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += "SELECT /*RP041*/ ";
		sqlStr += "IM.EXCH_CODE BORSA_TAKAS_KODU,";
		sqlStr += "MBRS.MBR_ID UYE_KODU,";
		sqlStr += "TO_CHAR(MCI.INC_DATE,'DD/MM/YYYY HH24:MI:SS') TARIH,";
		sqlStr += "MCS.MIC MIC,";
		sqlStr += "SAD.ADD_DEF_CODE EK_TANIM,";
		sqlStr += "ISNS.ISIN ISIN,";
		sqlStr += "ISNS.ISIN_DESC ISIN_ACIKLAMA,";
		sqlStr += "DECODE(MCI.BS_FLAG,'I','Artırım',DECODE(MCI.BS_FLAG,'D','Azaltım')) ISLEM_TIPI,";
		sqlStr += "NVL(MCI.MF_INC_AMOUNT,0) ISLEM_ADEDI,";
		sqlStr += "DECODE(MCI.OP_REASON, 'YFART','İhraç','YFBIR','Devir/Birleşim','YFAZL','İptal','YFTSY','Tasfiye','') ISLEM_NEDENI,";
		sqlStr += "NVL(MCI.MF_PREV_AMOUNT,0) ISLEMDEN_ONCEKI_PAY_ADEDI,";
		// sqlStr += "NVL(MCI.MF_INC_AMOUNT,0)+NVL(MCI.MF_PREV_AMOUNT,0)
		// ISLEMDEN_SONRAKI_PAY_ADEDI ";
		// Iptal olanlar icin "-" ihrac olanlar icin "+" olacak. asagidaki gibi
		// degistirildi.

		sqlStr += "TO_CHAR((NVL(MF_PREV_AMOUNT,0) +  DECODE(MCI.BS_FLAG,'I', NVL(MCI.MF_INC_AMOUNT,0),DECODE(MCI.BS_FLAG,'D',-1*NVL(MCI.MF_INC_AMOUNT,0) )))) ISLEMDEN_SONRAKI_PAY_ADEDI ";
		sqlStr += "FROM ";
		sqlStr += "MFUND_CPT_INCREASES MCI,";
		sqlStr += "ISINS_MICS IM,";
		sqlStr += "MICS MCS,";
		sqlStr += "ISINS ISNS,";
		sqlStr += "SEC_ADDITIONAL_DEFS SAD, ";

		// kullanıcının kurumu tarafından ihrac edilen fonlar raporlanmalı
		sqlStr += "MEMBERS MBRS ";
		sqlStr += "WHERE ";
		sqlStr += "    MCI.RECORD_STATUS='A' ";
		sqlStr += "AND IM.RECORD_STATUS='A' ";
		sqlStr += "AND MCS.RECORD_STATUS='A' ";
		sqlStr += "AND ISNS.RECORD_STATUS='A' ";
		sqlStr += "AND SAD.RECORD_STATUS='A' ";
		sqlStr += "AND MCI.OP_STAT = 'ON' ";
		sqlStr += "AND MCI.ISIN_MIC_OID=IM.OBJID ";
		sqlStr += "AND IM.MIC_OID=MCS.OBJID ";
		sqlStr += "AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr += "AND MCI.ADD_DEF_CODE_OID=SAD.OBJID ";

		// kullanıcının kurumu tarafından ihrac edilen fonlar raporlanmalı
		sqlStr += "AND ISNS.OBJID = IM.ISIN_OID ";
		sqlStr += "AND MBRS.RECORD_STATUS = 'A' ";
		sqlStr += "AND MBRS.OBJID = ISNS.MBR_ID_OID ";

		String uyeKodu = bagIn.get("UyeKodu").toString();
		if (!uyeKodu.equals("")) {
			sqlStr += "AND MBRS.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", uyeKodu);
			index++;
		}

		// FonKodu
		String borsaTakasKoduStart = bagIn.get("BorsaTakasKoduStart").toString();
		String borsaTakasKoduEnd = bagIn.get("BorsaTakasKoduEnd").toString();
		if (!borsaTakasKoduStart.equals("")) {
			sqlStr += "AND IM.EXCH_CODE >= ? ";
			sqlSp.put("PARAMS", index, "-1", borsaTakasKoduStart);
			index++;
		}
		if (!borsaTakasKoduEnd.equals("")) {
			sqlStr += "AND IM.EXCH_CODE <= ? ";
			sqlSp.put("PARAMS", index, "-1", borsaTakasKoduEnd);
			index++;
		}

		// Tarih
		String tarihStart = bagIn.get("TarihStart").toString();
		String tarihEnd = bagIn.get("TarihEnd").toString();
		if (!tarihStart.equals("")) {
			sqlStr += "AND TO_DATE(TO_CHAR(MCI.INC_DATE,'YYYYMMDD'),'YYYYMMDD')>=TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", tarihStart);
			index++;
		}
		if (!tarihEnd.equals("")) {
			sqlStr += "AND TO_DATE(TO_CHAR(MCI.INC_DATE,'YYYYMMDD'),'YYYYMMDD')<=TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", tarihEnd);
			index++;
		}

		// MIC
		String mic = bagIn.get("MIC").toString();
		if (!mic.equals("")) {
			sqlStr += "AND MCS.MIC = ? ";
			sqlSp.put("PARAMS", index, "-1", mic);
			index++;
		}

		// ISIN
		String isinStart = bagIn.get("ISINStart").toString();
		String isinEnd = bagIn.get("ISINEnd").toString();

		if (!isinStart.equals("")) {
			sqlStr += "AND ISNS.ISIN >= ? ";
			sqlSp.put("PARAMS", index, "-1", isinStart);
			index++;
		}
		if (!isinEnd.equals("")) {
			sqlStr += "AND ISNS.ISIN <= ? ";
			sqlSp.put("PARAMS", index, "-1", isinEnd);
			index++;
		}

		// AlısSatis
		String ihracIptal = bagIn.get("IhracIptal").toString();
		if (!ihracIptal.equals("")) {
			sqlStr += "AND MCI.BS_FLAG = ? ";
			sqlSp.put("PARAMS", index, "-1", ihracIptal);
			index++;
		}
		String addDefCode = bagIn.get("ADD_DEF_CODE").toString();
		if (StringUtils.isNotBlank(bagIn.get("ADD_DEF_CODE").toString())) {
			sqlStr += "AND SAD.ADD_DEF_CODE = ? ";
			sqlSp.put("PARAMS", index, "-1", addDefCode);
			index++;
		}

		sqlStr += " ORDER BY MCI.INC_DATE DESC";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}
}
