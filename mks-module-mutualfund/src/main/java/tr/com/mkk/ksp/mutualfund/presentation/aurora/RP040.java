/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import java.time.DayOfWeek;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Java class to produce the report SQL for RP040 report.
 *
 */
public class RP040 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += "SELECT /*RP040*/ ";
		sqlStr += "IM.EXCH_CODE FON_KODU,";
		sqlStr += "AIM.MBR_ACC_NO HESAP_NO,";
		sqlStr += "AIM.TITLE AD_SOYAD_UNVAN, ";
		sqlStr += "MCS.MIC MIC,";
		sqlStr += "SAD.ADD_DEF_CODE EK_TANIM,";
		sqlStr += "ISNS.ISIN ISIN,";
		sqlStr += "DECODE(MBL.BS_FLAG, 'B', 'Alış', 'S', 'Satış') ALIS_SATIS,";
		sqlStr += "MBL.AMOUNT ADET, ";
		sqlStr += "TO_CHAR(MBL.VALOR_DATE,'DD/MM/YYYY') TARIH, ";
		sqlStr += "TO_CHAR(MBL.MBR_PROC_DATE,'DD/MM/YYYY') KURUM_ISLEM_TARIHI ";
		// sqlStr += "INVSTRS.REGISTRY_NO MKK_SICIL_NO,";
		sqlStr += "FROM ";
		sqlStr += "MFUND_BS_LIST MBL,";
		sqlStr += "ISINS_MICS IM,";
		sqlStr += "MICS MCS,";
		sqlStr += "ISINS ISNS,";
		sqlStr += "SEC_ADDITIONAL_DEFS SAD,";
		// sqlStr += "INVESTORS INVSTRS,";
		sqlStr += "ACCS_IN_MBRS AIM,";
		sqlStr += "ACCOUNTS ACCS,";
		// sqlStr += "ACCOUNT_IDENTITIES AI, ";
		sqlStr += "MEMBERS MBRS ";

		sqlStr += "WHERE ";
		sqlStr += "    MBL.RECORD_STATUS='A' ";
		sqlStr += "AND MBRS.RECORD_STATUS='A' ";
		sqlStr += "AND MBL.II_MBR_ID_OID = MBRS.OBJID ";
		sqlStr += "AND IM.RECORD_STATUS='A' ";
		sqlStr += "AND MCS.RECORD_STATUS='A' ";
		sqlStr += "AND ISNS.RECORD_STATUS='A' ";
		sqlStr += "AND SAD.RECORD_STATUS='A' ";
		// sqlStr += "AND INVSTRS.RECORD_STATUS='A' ";
		sqlStr += "AND AIM.RECORD_STATUS='A' ";
		sqlStr += "AND ACCS.RECORD_STATUS='A' ";
		// sqlStr += "AND AI.RECORD_STATUS='A' ";
		sqlStr += "AND MBL.ISIN_MIC_OID=IM.OBJID ";
		sqlStr += "AND IM.MIC_OID=MCS.OBJID ";
		sqlStr += "AND IM.ISIN_OID=ISNS.OBJID ";
		sqlStr += "AND MBL.ADD_DEF_CODE_OID=SAD.OBJID ";
		sqlStr += "AND MBL.INV_ACC_ID_OID=ACCS.OBJID ";
		// sqlStr += "AND ACCS.OBJID=AI.CSD_ACC_ID_OID ";
		// sqlStr += "AND AI.REGISTRY_NO_OID=INVSTRS.OBJID ";
		sqlStr += "AND AIM.CSD_ACC_ID_OID=MBL.INV_ACC_ID_OID ";
		sqlStr += "AND AIM.MBR_ID_OID=MBL.II_MBR_ID_OID ";
		sqlStr += "AND MBL.OP_STAT='KO' ";

		// Uye
		String uye = bagIn.get("UyeKodu").toString();
		if (!uye.equals("")) {
			sqlStr += "AND MBRS.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", uye);
			index++;
		}
		// else if (uye.equals(""))
		// sqlStr += "AND MBRS.MBR_ID LIKE '%' ";

		// FonKodu
		String fonKoduStart = bagIn.get("FonKoduStart").toString();
		String fonKoduEnd = bagIn.get("FonKoduEnd").toString();
		if (!fonKoduStart.equals("")) {
			sqlStr += "AND IM.EXCH_CODE >= ? ";
			sqlSp.put("PARAMS", index, "-1", fonKoduStart);
			index++;
		}
		if (!fonKoduEnd.equals("")) {
			sqlStr += "AND IM.EXCH_CODE <= ? ";
			sqlSp.put("PARAMS", index, "-1", fonKoduEnd);
			index++;
		}

		// Tarih
		String tarihStart = bagIn.get("TarihStart").toString();
		String tarihEnd = bagIn.get("TarihEnd").toString();
		if (!tarihStart.equals("")) {
			sqlStr += "AND MBL.VALOR_DATE >= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", tarihStart);
			index++;
		}
		if (!tarihEnd.equals("")) {
			sqlStr += "AND MBL.VALOR_DATE <= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", tarihEnd);
			index++;
		}

		// MIC
		String micStart = bagIn.get("MICStart").toString();
		String micEnd = bagIn.get("MICEnd").toString();
		if (!micStart.equals("")) {
			sqlStr += "AND MCS.MIC >= ? ";
			sqlSp.put("PARAMS", index, "-1", micStart);
			index++;
		}
		if (!micEnd.equals("")) {
			sqlStr += "AND MCS.MIC <= ? ";
			sqlSp.put("PARAMS", index, "-1", micEnd);
			index++;
		}

		// ISIN
		String isinStart = bagIn.get("ISINStart").toString();
		String isinEnd = bagIn.get("ISINEnd").toString();
		/* String isinDosya = bagIn.get("ISINDosya").toString(); */
		/*
		 * if (! isinDosya.equals("")) { sqlStr += "AND ISNS.ISIN IN (" +isinDosya+") "; } else
		 */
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

		// EkTanim
		String ekTanimStart = bagIn.get("EkTanimStart").toString();
		String ekTanimEnd = bagIn.get("EkTanimEnd").toString();
		if (!ekTanimStart.equals("")) {
			sqlStr += "AND SAD.ADD_DEF_CODE >= ? ";
			sqlSp.put("PARAMS", index, "-1", ekTanimStart);
			index++;
		}
		if (!ekTanimEnd.equals("")) {
			sqlStr += "AND SAD.ADD_DEF_CODE <= ? ";
			sqlSp.put("PARAMS", index, "-1", ekTanimEnd);
			index++;
		}

		// AlısSatis
		String alisSatis = bagIn.get("AlisSatis").toString();
		if (!alisSatis.equals("")) {
			sqlStr += "AND MBL.BS_FLAG = ? ";
			sqlSp.put("PARAMS", index, "-1", alisSatis);
			index++;
		}

		/*
		 * // SicilNo String mkkSicilNoStart = bagIn.get("MKKSicilNoStart").toString(); String mkkSicilNoEnd = bagIn.get("MKKSicilNoEnd").toString(); if (! mkkSicilNoStart.equals("")) { sqlStr +=
		 * "AND INVSTRS.REGISTRY_NO>='" +mkkSicilNoStart +"' "; } if (! mkkSicilNoEnd.equals("")) { sqlStr += "AND INVSTRS.REGISTRY_NO<='"+ mkkSicilNoEnd +"' "; }
		 */

		// HesapNo
		String hesapNoStart = bagIn.get("HesapNoStart").toString();
		String hesapNoEnd = bagIn.get("HesapNoEnd").toString();
		if (!hesapNoStart.equals("")) {
			sqlStr += "AND AIM.MBR_ACC_NO >= ? ";
			sqlSp.put("PARAMS", index, "-1", hesapNoStart);
			index++;
		}
		if (!hesapNoEnd.equals("")) {
			sqlStr += "AND AIM.MBR_ACC_NO <= ? ";
			sqlSp.put("PARAMS", index, "-1", hesapNoEnd);
			index++;
		}

		String mbrProcDate = bagIn.get("MBR_PROC_DATE").toString();
		if (!mbrProcDate.equals("")) {
			sqlStr += "AND MBL.MBR_PROC_DATE = TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", mbrProcDate);
			index++;
		}

		/*
		 * // Adi String adiStart = bagIn.get("AdiStart").toString(); String adiEnd = bagIn.get("AdiEnd").toString(); if (! adiStart.equals("")) { sqlStr += "AND INVSTRS.FIRST_NAME>='"+adiStart+"' ";
		 * } if (! adiEnd.equals("")) { sqlStr += "AND INVSTRS.FIRST_NAME<='"+ adiEnd + "' "; }
		 * 
		 * // Soyadi String soyadiStart = bagIn.get("SoyadiStart").toString(); String soyadiEnd = bagIn.get("SoyadiEnd").toString(); if (! soyadiStart.equals("")) { sqlStr +=
		 * "AND INVSTRS.LAST_NAME>='" +soyadiStart+"' "; } if (! soyadiEnd.equals("")) { sqlStr += "AND INVSTRS.LAST_NAME<='"+ soyadiEnd +"' "; }
		 * 
		 * // Unvan String unvanStart = bagIn.get("UnvanStart").toString(); String unvanEnd = bagIn.get("UnvanEnd").toString(); if (! unvanStart.equals("")) { sqlStr += "AND AIM.TITLE>='"+unvanStart +
		 * "' "; } if (! unvanEnd.equals("")) { sqlStr += "AND AIM.TITLE<='"+ unvanEnd +"' "; }
		 */

		sqlStr += "ORDER BY ";
		sqlStr += "IM.EXCH_CODE,";
		sqlStr += "MBL.VALOR_DATE,";
		sqlStr += "MCS.MIC,";
		sqlStr += "ISNS.ISIN,";
		sqlStr += "SAD.ADD_DEF_CODE,";
		sqlStr += "MBL.BS_FLAG,";
		// sqlStr += "INVSTRS.REGISTRY_NO,";
		sqlStr += "AIM.MBR_ACC_NO,";
		// sqlStr += "INVSTRS.FIRST_NAME,";
		// sqlStr += "INVSTRS.LAST_NAME,";
		sqlStr += "AIM.TITLE ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

	/**
	 * MKK_RP040_DATE_CONTROL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP040_DATE_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP040_DATE_CONTROL)
 public static CSBag controlDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			MKKDateTime now = new MKKDateTime(true);
			boolean firstMonday = true;
			for (int i = 0; i < 15; i++) {
				now = MKKDateTimeUtil.addDays(-i);
				if (now.getDayOfWeek() == DayOfWeek.MONDAY.getValue()) {
					if (firstMonday)
						firstMonday = false;
					else
						break;
				}
			}
			MKKDateTime date = new MKKDateTime(inBag.get("DATE").toString());
			if (MKKDateTimeUtil.isBeforeDate(date, now))
				outBag.put("ACCESS_OK", false);
			else
				outBag.put("ACCESS_OK", true);
			outBag.put("REPORT_START_DATE", now.toDateString("."));
			outBag.put("SCREEN_REPORT_START_DATE", now.toDateString());
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

}
