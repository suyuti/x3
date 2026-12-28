package tr.com.mkk.ksp.commonprocess.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP399 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spSql = new SP();
		StringBuilder sSql = new StringBuilder();
		int paramIndex = 0;

		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String mesajNo = bagIn.get("MESAJ_NO").toString();
		String opStat = bagIn.get("OP_STAT").toString();
		String baslangıcTarihi = bagIn.get("TARIH1").toString();
		String bitisTarihi = bagIn.get("TARIH2").toString();

		sSql.append("SELECT ");
		sSql.append("CPE.ORDER_NO SIRA_NO, ");
		sSql.append("MES.MESSAGE_ID MESAJ_NO, ");
		sSql.append("CSD.STEP_DESCRIPTION SUREC_ADIMI, ");
		sSql.append("DECODE (CPE.IS_ERROR_OCCURED, '0' , 'HATASIZ', '1', 'HATALI') HATA_DURUMU, ");
		sSql.append("ME.MBR_ID UYE, ");
		sSql.append("CPE.OP_STAT ISLEM_DURUMU,	 ");
		sSql.append("TO_CHAR(CPE.RECEIVED_DATE , 'dd/mm/yyyy') TARIH, ");
		sSql.append("DECODE (CPE.REQUEST_TYPE, 'S' ,'EKRAN', 'C' ,'CSV') ISLEM_KANALI ");
		sSql.append("FROM CP_PROCESS_ENTRIES CPE, ");
		sSql.append("CP_STEP_DEFINITIONS CSD, ");
		sSql.append("MESSAGES mes, ");
		sSql.append("MEMBERS ME ");
		sSql.append("WHERE ");
		sSql.append("CPE.STEP_DEF_OID = CSD.OBJID  ");
		sSql.append("AND CPE.MSG_ID_OID = MES.OBJID   ");
		sSql.append("AND CPE.MBR_ID_OID = ME.OBJID   ");
		sSql.append("AND CPE.RECORD_STATUS = 'A' ");
		sSql.append("AND CSD.RECORD_STATUS = 'A' ");
		sSql.append("AND mes.RECORD_STATUS = 'A' ");
		sSql.append("AND ME.RECORD_STATUS = 'A' ");

		if (StringUtils.isNotEmpty(uyeKodu)) {
			sSql.append("  AND  ME.MBR_ID = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", uyeKodu);
		}
		if (StringUtils.isNotEmpty(mesajNo)) {
			sSql.append("  AND  MES.MESSAGE_ID = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", mesajNo);
		}
		if (StringUtils.isNotEmpty(opStat)) {
			sSql.append("  AND  CPE.OP_STAT = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", opStat);
		}
		if (StringUtils.isNotEmpty(baslangıcTarihi)) {
			sSql.append("  AND  trunc(CPE.RECEIVED_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spSql.put("PARAMS", paramIndex++, "-1", baslangıcTarihi);
		}
		if (StringUtils.isNotEmpty(bitisTarihi)) {
			sSql.append("  AND  trunc(CPE.RECEIVED_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spSql.put("PARAMS", paramIndex++, "-1", bitisTarihi);
		}
		sSql.append(" ORDER BY TARIH, SUREC_ADIMI, MESAJ_NO, SIRA_NO  ");
		spSql.put("SQL_STR", sSql.toString());
		return spSql;
	}

}
