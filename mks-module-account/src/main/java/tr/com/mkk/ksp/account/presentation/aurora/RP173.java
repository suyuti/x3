package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class RP173 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP sqlSp = new SP();
		int index = 0;

		String komisyonMiktari = "0";
		SP service = new SP();
		service.setServiceName(MksServiceEnum.SERVICE_INCOME_FIND_INCOME_SEGAMOUNT);
		service.put("INCOME_TYPE_OID", "40");
		try {
			komisyonMiktari = ServiceExecuter.executeInNewTx(service).getAsString("AMOUNT");
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		String commDate1 = "", commDate2 = "";

		String innerSqlHint = CacheUtil.getGeneralParamByKeyCode("RP173_INNER_SQL_HINT", "").getKeyValue();

		if (bagIn.existsBagKey("COMM_YEAR") && !bagIn.get("COMM_YEAR").toString().equals("")
				&& bagIn.existsBagKey("COMM_MONTH") && !bagIn.get("COMM_MONTH").toString().equals("")) {

			commDate1 = bagIn.get("COMM_YEAR").toString() + bagIn.get("COMM_MONTH").toString() + "01";
			commDate2 = bagIn.get("COMM_YEAR").toString() + bagIn.get("COMM_MONTH").toString()
					+ MKKDateTimeUtil.getMaxDayOfMonthValue(new MKKDateTime(bagIn.get("COMM_YEAR").toString(), bagIn.get("COMM_MONTH").toString(), "01"));
		}

		StringBuilder sqlStrBuffer = new StringBuilder("");
		sqlStrBuffer.append("SELECT /* RP173 - Sicil Şifre Ücret Bilgi Raporu */ ");
		sqlStrBuffer.append(" mbr.MBR_ID UYE,  ");
		sqlStrBuffer.append("inv.REGISTRY_NO SICIL_NO, ");
		sqlStrBuffer.append("(SELECT " + innerSqlHint + " ");
		sqlStrBuffer.append(" aim.MBR_ACC_NO FROM accs_in_mbrs aim, account_identities ai  ");
		sqlStrBuffer.append("WHERE aim.MBR_ID_OID = mbr.OBJID AND ai.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
		sqlStrBuffer.append("AND ai.CSD_ACC_ID_OID LIKE DECODE(ipr.CSD_ACC_ID_OID, null, '%', ipr.CSD_ACC_ID_OID) ");
		sqlStrBuffer.append("AND ai.REGISTRY_NO_OID = ipr.REGISTRY_NO_OID ");
		sqlStrBuffer.append("and ai.MBR_ID_OID = ipr.MBR_ID_OID ");
		sqlStrBuffer.append("AND ROWNUM < 2) HESAP_NO,  ");
		sqlStrBuffer.append("to_char(ipr.REQ_DATE, 'DD/MM/YYYY') KOMISYON_TARIHI,  ");
		sqlStrBuffer.append(komisyonMiktari + " KOMISYON_MIKTARI,  ");
		sqlStrBuffer.append("DECODE(ipr.CLASS_CODE, 'TLP', 'UYE TALEP', ipr.CLASS_CODE) ISLEM_TIPI, ");
		sqlStrBuffer.append("ipr.COMM_COLLECT_STAT KOMISYON_TAHAKKUK_DURUMU, ");
		sqlStrBuffer.append("to_char(ipr.COMM_COLLECT_DATE, 'DD/MM/YYYY') KOMISYON_TAHAKKUK_TARIHI ");
		sqlStrBuffer.append("FROM  ");
		sqlStrBuffer.append("inv_reg_passwd_req ipr,  ");
		sqlStrBuffer.append("members mbr, ");
		sqlStrBuffer.append("investors inv ");
		sqlStrBuffer.append("WHERE ");
		sqlStrBuffer.append("ipr.RECORD_STATUS = 'A' ");
		sqlStrBuffer.append("AND mbr.RECORD_STATUS = 'A' ");
		sqlStrBuffer.append("AND inv.RECORD_STATUS = 'A' ");
		sqlStrBuffer.append("AND ipr.MBR_ID_OID = mbr.OBJID ");
		sqlStrBuffer.append("AND inv.OBJID = ipr.REGISTRY_NO_OID ");
		sqlStrBuffer.append("AND (ipr.comm_collect_stat = 'E' OR ipr.comm_collect_stat = 'T') ");

		if (!commDate1.equals("") && !commDate2.equals("")) {
			sqlStrBuffer.append("AND ipr.PWD_PRINT_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index++, "-1", commDate1);
			sqlSp.put("PARAMS", index++, "-1", commDate2);
		}
		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlStrBuffer.append("AND mbr.MBR_ID = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("UYE").toString());
		}
		if (bagIn.existsBagKey("SICIL_NO") && !bagIn.get("SICIL_NO").toString().equals("")) {
			sqlStrBuffer.append("AND inv.REGISTRY_NO = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("SICIL_NO").toString());
		}
		if (bagIn.existsBagKey("ISLEM_TIPI") && !bagIn.get("ISLEM_TIPI").toString().equals("")) {
			sqlStrBuffer.append("AND ipr.CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TIPI").toString());
		}
		if (bagIn.existsBagKey("COMM_STAT") && !bagIn.get("COMM_STAT").toString().equals("")) {
			sqlStrBuffer.append("AND ipr.comm_collect_stat = ? ");
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("COMM_STAT").toString());
		}

		sqlStrBuffer.append("ORDER BY  ");
		sqlStrBuffer.append("mbr.MBR_ID,  ");
		sqlStrBuffer.append("inv.REGISTRY_NO,  ");
		sqlStrBuffer.append("ipr.REQ_DATE,  ");
		sqlStrBuffer.append("ipr.CLASS_CODE ");

		sqlSp.put("SQL_STR", sqlStrBuffer.toString());

		return sqlSp;
	}

}
