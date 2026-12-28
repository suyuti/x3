package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP392 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		String uyeKodu = bagIn.existsBagKey("YK_UYE_KODU") ? bagIn.get("YK_UYE_KODU").toString() : "";
		String messageId = bagIn.existsBagKey("CSV_MESSAGE_ID") ? bagIn.get("CSV_MESSAGE_ID").toString() : "";
		String sendDateFrom = bagIn.existsBagKey("PROCESS_DATE_FROM") ? bagIn.get("PROCESS_DATE_FROM").toString() : "";
		String sendDateTo = bagIn.existsBagKey("PROCESS_DATE_TO") ? bagIn.get("PROCESS_DATE_TO").toString() : "";
		String isin = bagIn.existsBagKey("ISIN") ? bagIn.get("ISIN").toString() : "";
		String durumKodu = bagIn.existsBagKey("DURUM_KODU") ? bagIn.get("DURUM_KODU").toString() : "";
		String CSVDosyasi = bagIn.existsBagKey("CSV_DOSYA_ADI") ? bagIn.get("CSV_DOSYA_ADI").toString() : "";
		String fonIhraccisi = bagIn.existsBagKey("IHR_UYE_KODU") ? bagIn.get("IHR_UYE_KODU").toString() : "";
		String ekTAnım = bagIn.existsBagKey("EK_TANIM") ? bagIn.get("EK_TANIM").toString() : "";

		StringBuilder strSql = new StringBuilder();
		strSql.append(" SELECT distinct(bsfile.objid), MBR.TITLE MBR_TITLE, ");
		strSql.append(" BSFILE.FILE_NAME CSV_DOSYA_ADI, ");
		strSql.append(
				" DECODE(BSFILE.OP_STAT,'GR','Giriş','ON','Onay','IK','İlk Kabul','KO','Kabul Onay','MQ','Dosya Sisteme Aktarılıyor','IP','İptal','RO','Red Onay','IR','İlk Red') DURUM_KODU, ");
		strSql.append(" MSG.MESSAGE_ID CSV_MESAJ_ID, ");
		strSql.append(" ISIN.ISIN ISIN, ");
		strSql.append(" MBR.MBR_ID YK_UYE_KODU, ");
		strSql.append(" MBR2.MBR_ID IHR_UYE_KODU, ");
		strSql.append(" TO_CHAR (BSFILE.RECORD_DATE, 'DD/MM/YYYY') CSV_YUK_TARIHI, ");
		strSql.append(" BSFILE.BUY_TOTAL_AMOUNT ALIM_MIKTARI, ");
		strSql.append(" (SELECT SUM(BTCH2.AMOUNT) ");
		strSql.append(" FROM MFUND_BS_BATCH BTCH2 ");
		strSql.append(" WHERE BTCH2.BS_FLAG  ='B' ");
		strSql.append(" AND BTCH2.STATUS_CODE='OK' ");
		strSql.append(" AND BTCH2.ERROR_CODE ='0000' ");
		strSql.append(" AND BTCH2.MSG_ID_OID =BSFILE.ENT_MSG_ID_OID ");
		strSql.append(" ) GER_ALIM_MIKTARI, ");
		strSql.append(" BSFILE.SELL_TOTAL_AMOUNT SATIM_MIKTARI, ");
		strSql.append(" (SELECT SUM(BTCH3.AMOUNT) ");
		strSql.append(" FROM MFUND_BS_BATCH BTCH3 ");
		strSql.append(" WHERE BTCH3.BS_FLAG  ='S' ");
		strSql.append(" AND BTCH3.STATUS_CODE='OK' ");
		strSql.append(" AND BTCH3.ERROR_CODE ='0000' ");
		strSql.append(" AND BTCH3.MSG_ID_OID =BSFILE.ENT_MSG_ID_OID ");
		strSql.append(" ) GER_SATIM_MIKTARI, ");
		strSql.append(" BSFILE.PACKAGE_SIZE KAYIT_SAYISI, ");
		strSql.append(" (SELECT COUNT(*) ");
		strSql.append(" FROM MFUND_BS_BATCH BTCH4 ");
		strSql.append(" WHERE BTCH4.STATUS_CODE='OK' ");
		strSql.append(" AND BTCH4.MSG_ID_OID   =BSFILE.ENT_MSG_ID_OID ");
		strSql.append(" ) ISL_KAYIT_SAYISI, ");
		strSql.append(" (SELECT COUNT(*) ");
		strSql.append(" FROM MFUND_BS_BATCH BTCH4 ");
		strSql.append(" WHERE BTCH4.STATUS_CODE='OK' AND BTCH4.ERROR_CODE ='0000' ");
		strSql.append(" AND BTCH4.MSG_ID_OID   =BSFILE.ENT_MSG_ID_OID ");
		strSql.append(" ) GER_KAYIT_SAYISI, ");
		strSql.append(" SEC.ADD_DEF_CODE        EK_TANIM ");
		strSql.append(" FROM MFUND_BS_FILE BSFILE, ");
		strSql.append(" MESSAGES MSG, ");
		strSql.append(" ISINS ISIN, ");
		strSql.append(" ISINS_MICS MIC, ");
		strSql.append(" MFUND_BS_BATCH BTCH, ");
		strSql.append(" MEMBERS MBR, ");
		strSql.append(" MEMBERS MBR2, ");
		strSql.append(" SEC_ADDITIONAL_DEFS SEC ");
		strSql.append(" WHERE MSG.OBJID                 = BSFILE.ENT_MSG_ID_OID ");
		strSql.append(" AND MIC.ISIN_OID                = ISIN.OBJID ");
		strSql.append(" AND BSFILE.ISIN_MIC_OID         = MIC.OBJID (+) ");
		strSql.append(" AND BSFILE.ACPT_REFS_MSG_ID_OID = BTCH.MSG_ID_OID (+) ");
		strSql.append(" AND MBR2.OBJID                  = BSFILE.IH_MBR_ID_OID ");
		strSql.append(" AND MBR.OBJID                   = BSFILE.AK_MBR_ID_OID ");
		strSql.append(" AND BSFILE.ADD_DEF_CODE_OID 	= SEC.OBJID (+) ");
		strSql.append(" AND BSFILE.RECORD_STATUS        ='A' ");
		strSql.append(" AND MSG.RECORD_STATUS           ='A' ");
		strSql.append(" AND ISIN.RECORD_STATUS          ='A' ");
		strSql.append(" AND MIC.RECORD_STATUS  (+)         ='A' ");
		strSql.append(" AND BTCH.RECORD_STATUS  (+)         ='A' ");
		strSql.append(" AND MBR.RECORD_STATUS           ='A' ");
		strSql.append(" AND MBR2.RECORD_STATUS          ='A' ");

		if (StringUtils.isNotEmpty(fonIhraccisi)) {
			strSql.append(" AND MBR2.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fonIhraccisi);
		}

		if (StringUtils.isNotEmpty(uyeKodu)) {
			strSql.append(" AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uyeKodu);
		}

		if (StringUtils.isNotEmpty(messageId)) {
			strSql.append(" AND MSG.MESSAGE_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", messageId);
		}

		if (StringUtils.isNotEmpty(sendDateFrom)) {
			strSql.append(" AND TRUNC(BSFILE.RECORD_DATE) >= to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sendDateFrom);
		}
		if (StringUtils.isNotEmpty(sendDateTo)) {
			strSql.append(" AND TRUNC(BSFILE.RECORD_DATE) <= to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sendDateTo);
		}
		if (StringUtils.isNotEmpty(isin)) {
			strSql.append(" AND ISIN.ISIN = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
		}
		if (StringUtils.isNotEmpty(CSVDosyasi)) {
			strSql.append(" AND BSFILE.FILE_NAME = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", CSVDosyasi);
		}
		if (StringUtils.isNotEmpty(durumKodu)) {
			strSql.append(" AND BSFILE.OP_STAT = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", durumKodu);
		}
		// EK TANIM
		if (StringUtils.isNotEmpty(ekTAnım)) {
			strSql.append(" AND SEC.ADD_DEF_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ekTAnım);
		}

		spOut.put("SQL_STR", strSql.toString());

		return spOut;

	}

}
