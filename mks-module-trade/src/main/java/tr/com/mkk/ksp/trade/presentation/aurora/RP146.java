package tr.com.mkk.ksp.trade.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP146 extends AbstractReport {

	/**
	 * <parameters>
	 * <p prefix="" suffix="%">
	 * SETTLEMENT_DATE
	 * </p>
	 * <p prefix="" suffix="%">
	 * MBR_ID
	 * </p>
	 * <p prefix="" suffix="%">
	 * ISIN
	 * </p>
	 * <p prefix="" suffix="%">
	 * DC_FLAG
	 * </p>
	 * <p prefix="" suffix="">
	 * HEPSIMI
	 * </p>
	 * <p prefix="" suffix="">
	 * HEPSIMI
	 * </p>
	 * </parameters>
	 */
	public SP generateSQLString(CSBag bagIn) throws CSException {

		StringBuilder sqlStrBuffer = new StringBuilder("");
		SP spOut = new SP();
		int index = 0;
		String takasTipi = bagIn.get("TAKAS_TIPI").toString().length() > 0 ? bagIn.get("TAKAS_TIPI").toString() : "";

		sqlStrBuffer.append("select /* RP146 */ TO_CHAR(TAKAS_TARIHI,'DD/MM/YYYY') TAKAS_TARIHI ");
		sqlStrBuffer.append(" , UYE, TAKAS_TIPI ,ISIN,EKTANIM, sum(GunBasi) GUNBASI, Sum(KALAN) KALAN");
		sqlStrBuffer.append(",DC_FLAG BORC_ALACAK  from ( ");
		sqlStrBuffer.append(" select trunc(itbrck.SETTLEMENT_DATE) TAKAS_TARIHI, ");
		sqlStrBuffer.append("  mbr_id UYE, itbrck.settlement_type TAKAS_TIPI, isin ISIN, sad.ADD_DEF_CODE EKTANIM, ");
		sqlStrBuffer.append(" SUM(itbrck.First_Amount) GunBasi, SUM(DECODE(DC_flag,'C',itbrck.net_amount,itbrck.first_amount)) Kalan , ");
		sqlStrBuffer.append(" Decode (DC_Flag,'C','A','B') DC_FLAG   ");
		sqlStrBuffer.append(" from ii_settlement_dc itbrck, members m, isins_mics im, isins, ");
		sqlStrBuffer.append(" sec_additional_defs sad  ");
		sqlStrBuffer.append(" where itbrck.record_status='A' ");
		sqlStrBuffer.append(" and itbrck.ISIN_MIC_OID =  im.objid ");
		sqlStrBuffer.append(" and im.ISIN_OID = isins.objid ");
		sqlStrBuffer.append(" and itbrck.ADD_DEF_CODE_OID = sad.objid ");
		sqlStrBuffer.append(" and itbrck.mbr_id_Oid = m.objid ");
		if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
			sqlStrBuffer.append(" AND SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", bagIn.get("SETTLEMENT_DATE").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sqlStrBuffer.append(" AND ISIN = ? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.get("MBR_ID").toString().length() > 0) {
			sqlStrBuffer.append(" AND MBR_ID = ?");
			spOut.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.get("DC_FLAG").toString().length() > 0) {
			sqlStrBuffer.append(" AND DC_FLAG = ?");
			spOut.put("PARAMS", index, "-1", bagIn.get("DC_FLAG").toString());
			index++;
		}
		if (StringUtils.isNotEmpty(takasTipi)) {
			sqlStrBuffer.append(" AND itbrck.settlement_type = ?");
			spOut.put("PARAMS", index++, "-1", takasTipi);
		}
		else {
			sqlStrBuffer.append(" AND itbrck.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "'");
		}
		sqlStrBuffer.append(" group by m.mbr_id, isins.isin,sad.ADD_DEF_CODE, trunc(itbrck.SETTLEMENT_DATE), ");
		sqlStrBuffer.append(" DC_Flag, itbrck.settlement_type ");
		sqlStrBuffer.append(" Union ALL");
		sqlStrBuffer.append(" select trunc(itbrck.process_date) TAKAS_TARIHI, ");
		sqlStrBuffer.append(" mbr_id UYE, ");
		sqlStrBuffer.append(
				" decode(ictbrck.INST_CODE,'" + KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'" + KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'TBRCI','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'" + KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "'," +
						"'" + KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "'," +
						"'" + KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "'," +
						"'" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "'," +
						"'OSBHI','" + KSPConstants.SETTLEMENT_TYPE_REPO + "'," +
						"'TBRBI','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "') TAKAS_TIPI, ");
		sqlStrBuffer.append(" isin ISIN, sad.ADD_DEF_CODE EKTANIM, ");
		sqlStrBuffer.append(" 0  GunBasi, ");
		sqlStrBuffer.append(" SUM(DECODE(INST_CODE,'TBRCI', itbrck.amount,'OSBHI', itbrck.amount, 'TBRBI', itbrck.amount, -itbrck.amount)) Kalan, 'B' Durum ");
		sqlStrBuffer.append(" from transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins, ");
		sqlStrBuffer.append(" sec_additional_defs sad  ");
		sqlStrBuffer.append(" where itbrck.record_status='A' ");
		sqlStrBuffer.append(" and itbrck.INST_CODE_OID = ictbrck.objid ");
		sqlStrBuffer.append(" and itbrck.ISIN_MIC_OID =  im.objid ");
		sqlStrBuffer.append(" and im.ISIN_OID = isins.objid ");
		sqlStrBuffer.append(" and itbrck.ADD_DEF_CODE_OID = sad.objid ");

		if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET)) {
			sqlStrBuffer.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU
					+ "', '" + KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA + "', '" + KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA
					+ "') ) ");
			sqlStrBuffer.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.TAKAS_BORC_KAPATMA_IPTALI + "' ) )");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
			sqlStrBuffer.append(
					" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU + "') ) ");
			sqlStrBuffer
					.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.BRUT_TAKAS_BORC_KAPATMA_IPTALI + "' ) )");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO)) {
			sqlStrBuffer.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU
					+ "', '" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "') ) ");
			sqlStrBuffer.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE = '" + KSPConstants.TAKAS_BORC_KAPATMA_IPTALI + "' ) )");
		}
		else {
			sqlStrBuffer.append(" AND ((itbrck.from_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU
					+ "', '" + KSPConstants.SARTLI_VIRMAN_NEDENIYLE_TAKAS_BORC_KAPATMA + "', '" + KSPConstants.REPO_ARACI_KURUM_MAHSUP_BORC_KAPATMA
					+ "','" + KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU + "', '" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','"
					+ KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU + "') ) ");
			sqlStrBuffer.append(" OR (itbrck.To_mbr_id_Oid = m.objid AND ictbrck.INST_CODE in ('" + KSPConstants.TAKAS_BORC_KAPATMA_IPTALI + "', '"
					+ KSPConstants.OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI + "','" + KSPConstants.BRUT_TAKAS_BORC_KAPATMA_IPTALI + "') ) )");
		}

		if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
			sqlStrBuffer.append(" AND itbrck.process_date  = TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", bagIn.get("SETTLEMENT_DATE").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sqlStrBuffer.append(" AND ISIN =?");
			spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.get("MBR_ID").toString().length() > 0) {
			sqlStrBuffer.append(" AND MBR_ID = ? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.get("DC_FLAG").toString().length() > 0) {
			sqlStrBuffer.append(" AND 'D' = ? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("DC_FLAG").toString());
			index++;
		}
		sqlStrBuffer.append(" group by m.mbr_id, isins.isin,sad.ADD_DEF_CODE, itbrck.process_date, ictbrck.INST_CODE ");
		sqlStrBuffer.append(" Union ALL");
		sqlStrBuffer.append(" select trunc(itbrck.process_date) TAKAS_TARIHI, ");
		sqlStrBuffer.append(" mbr_id UYE, ");
		sqlStrBuffer.append(
				" decode(ictbrck.INST_CODE,'" + KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI + "','" + KSPConstants.SETTLEMENT_TYPE_NET
						+ "','" + KSPConstants.SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "') TAKAS_TIPI, ");
		sqlStrBuffer.append(" isin ISIN, sad.ADD_DEF_CODE EKTANIM, ");
		sqlStrBuffer.append(" 0  GunBasi, ");
		sqlStrBuffer.append("  -SUM(itbrck.AMOUNT) Kalan, 'A' Durum ");
		sqlStrBuffer.append(" from transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins, ");
		sqlStrBuffer.append(" sec_additional_defs sad  ");
		sqlStrBuffer.append(" where itbrck.record_status='A' ");
		sqlStrBuffer.append(" and itbrck.INST_CODE_OID = ictbrck.objid ");
		sqlStrBuffer.append(" and itbrck.ISIN_MIC_OID =  im.objid ");
		sqlStrBuffer.append(" and im.ISIN_OID = isins.objid ");
		sqlStrBuffer.append(" and itbrck.ADD_DEF_CODE_OID = sad.objid ");
		sqlStrBuffer.append(" AND itbrck.to_mbr_id_Oid = m.objid ");

		if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET)) {
			sqlStrBuffer.append(" AND ictbrck.INST_CODE in ('" + KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI + "','"
					+ KSPConstants.SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI + "') ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
			sqlStrBuffer.append(" AND ictbrck.INST_CODE = 'XXXX' ");
		}
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO)) {
			sqlStrBuffer.append(" AND ictbrck.INST_CODE = 'XXXX' ");
		}
		else {
			sqlStrBuffer.append(" AND ictbrck.INST_CODE in ('" + KSPConstants.SARTLI_VIRMAN_GERCEKLESTIRME_ALACAK_DAGITIMI + "','"
					+ KSPConstants.SARTLI_VIRMAN_TAKAS_ALACAK_DAGITIMI + "') ");
		}

		sqlStrBuffer.append(" and itbrck.to_mbr_id_Oid = m.objid ");
		if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
			sqlStrBuffer.append(" AND itbrck.process_date = TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", bagIn.get("SETTLEMENT_DATE").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sqlStrBuffer.append(" AND ISIN =?");
			spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.get("MBR_ID").toString().length() > 0) {
			sqlStrBuffer.append(" AND MBR_ID = ? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.get("DC_FLAG").toString().length() > 0) {
			sqlStrBuffer.append(" AND 'C' = ? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("DC_FLAG").toString());
			index++;
		}
		sqlStrBuffer.append(" group by m.mbr_id, isins.isin,sad.ADD_DEF_CODE, itbrck.process_date, ictbrck.INST_CODE ");
		sqlStrBuffer.append(" ) ");
		sqlStrBuffer.append(" group by TAKAS_TARIHI, UYE, ISIN,EKTANIM, DC_FLAG, TAKAS_TIPI ");
		sqlStrBuffer.append(" HAVING SUM(GunBasi)  > 0 ");
		if (bagIn.get("HEPSIMI").toBoolean())
			sqlStrBuffer.append(" and  sum(Kalan) > 0  ");

		sqlStrBuffer.append(" ORDER BY TAKAS_TARIHI, UYE, ISIN,EKTANIM, DC_FLAG ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;

	}

}
