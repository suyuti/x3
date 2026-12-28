package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.orm.InvSettlementDc;

public class RP147 extends AbstractReport {
	/**
	 * RP 147 A/S işlemlerinin genel durumunu veren rapordur UG3
	 */

	private static final int DAYS_IN_YEAR = 365;

	public SP generateSQLString(CSBag bagIn) throws Exception {
		// hesap numarası ile sorgulamalarda hesap numarasının birden fazla
		// üyede olma ihtimeli olduğundan
		// hesap numarası girildiğinde üye bilgisi de girilmesi zorunlu hale
		// getirilmiştir.
		if (!("".equals(bagIn.get("HESAPNO").toString())))
			if (("".equals(bagIn.get("MBR_ID").toString())))
				ExceptionHandler.throwCSException("Hesap numarası ile sorgularda üye bilgisi girilmelidir.");

		SP spSql = new SP();

		String takasTipi = bagIn.get("TAKAS_TIPI").toString().length() > 0 ? bagIn.get("TAKAS_TIPI").toString() : "";

		String sSql = " /*RP147*/ SELECT TO_CHAR(TAKAS_TARIHI,'DD/MM/YYYY') TAKAS_TARIHI, UYE, II_MBR_ACC_NO HESAPNO, "
				+ " TAKAS_TIPI, ISIN,EKTANIM,"
				+ " SUM(GunBasi) GUNBASI, SUM(KALAN) KALAN , DC_FLAG BORC_ALACAK "
				+ " FROM"
				+ " 	(SELECT itbrck.SETTLEMENT_DATE TAKAS_TARIHI, mbr_id UYE, "
				+ "  DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP') II_MBR_ACC_NO,"
				+ "  itbrck.settlement_type TAKAS_TIPI, "
				+ "  isin ISIN, 'A' EKTANIM,"
				+ " 	SUM(itbrck.Amount) GunBasi, "
				+ " 	SUM(itbrck.Amount) Kalan, "
				+ " 	DECODE (DC_Flag,'C','A','B') Dc_Flag "
				+ " 	FROM inv_settlement_dc itbrck, members m, isins_mics im, isins"
				+ " 	WHERE itbrck.record_status='A'"
				+ "  AND m.RECORD_STATUS='A' "
				+ "  AND im.RECORD_STATUS='A' "
				+ "  AND isins.RECORD_STATUS='A' "
				+ " 	AND itbrck.ISIN_MIC_OID =  im.objid"
				+ " 	AND im.ISIN_OID = isins.objid"
				+ " 	AND (itbrck.ci_mbr_id_Oid = m.objid AND itbrck.error_Code_Oid='0000')"
				+ "	AND itbrck.op_stat='A'";
		if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
			sSql += "	AND itbrck.SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD')";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("SETTLEMENT_DATE").toString());
		}
		if (bagIn.get("MBR_ID").toString().length() > 0) {
			sSql += "	AND mbr_id = ? ";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("MBR_ID").toString());
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sSql += "	AND ISIN = ?";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		}
		if (bagIn.get("HESAPNO").toString().length() > 0) {
			if (bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

				sSql += "	AND itbrck.error_Code_Oid <> '0000'  ";
			}
			else {
				sSql += "	AND II_MBR_ACC_NO_UPDATE = ?  ";
			}
			if (!bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("HESAPNO").toString());
		}
		if (bagIn.get("ALACAKBORC").toString().length() > 0) {
			if (bagIn.get("ALACAKBORC").toString().equals("A")) {
				sSql += " AND DC_Flag= ? ";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "C");
			}
			else if (bagIn.get("ALACAKBORC").toString().equals("B")) {
				sSql += " AND DC_Flag= ?";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "D");
			}
		}
		if (StringUtils.isNotEmpty(takasTipi)) {
			sSql += " AND itbrck.settlement_type = ?";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", takasTipi);
		}
		else {
			sSql += " AND itbrck.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "'";
		}

		sSql += "	GROUP BY m.mbr_id, isins.isin,DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP'),itbrck.SETTLEMENT_DATE,error_Code_oid,"
				+ "	DC_Flag, itbrck.settlement_type"
				+ "	HAVING SUM(itbrck.amount) > 0"
				+ "  UNION ALL"
				+ "  SELECT itbrck.SETTLEMENT_DATE TAKAS_TARIHI, mbr_id UYE, "
				+ " 	DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP') II_MBR_ACC_NO,"
				+ "  itbrck.settlement_type TAKAS_TIPI, "
				+ "  isin ISIN, 'A' EKTANIM,"
				+ " 	SUM(itbrck.Amount) GunBasi, "
				+ " 	SUM(itbrck.Amount) Kalan, "
				+ " 	DECODE (DC_Flag,'C','A','B') Dc_Flag"
				+ " 	FROM inv_settlement_dc itbrck, members m, isins_mics im, isins"
				+ " 	WHERE itbrck.record_status='A'"
				+ "  AND m.RECORD_STATUS='A' "
				+ "  AND im.RECORD_STATUS='A' "
				+ "  AND isins.RECORD_STATUS='A' "
				+ " 	AND itbrck.ISIN_MIC_OID =  im.objid"
				+ " 	AND im.ISIN_OID = isins.objid"
				+ "	AND (itbrck.ii_mbr_id_Oid = m.objid AND itbrck.error_Code_Oid<>'0000')"
				+ "	AND itbrck.op_stat='A'";
		if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
			sSql += "	AND itbrck.SETTLEMENT_DATE = TO_DATE(?,'YYYYMMDD')";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("SETTLEMENT_DATE").toString());
		}
		if (bagIn.get("MBR_ID").toString().length() > 0) {
			sSql += "	AND mbr_id  = ? ";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("MBR_ID").toString());
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sSql += "	AND ISIN = ?";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
		}
		if (bagIn.get("HESAPNO").toString().length() > 0) {
			if (bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

				sSql += "	AND itbrck.error_Code_Oid <> '0000'  ";
			}
			else {
				sSql += "	AND II_MBR_ACC_NO_UPDATE = ?  ";
			}
			if (!bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("HESAPNO").toString());
		}
		if (bagIn.get("ALACAKBORC").toString().length() > 0) {
			if (bagIn.get("ALACAKBORC").toString().equals("A")) {
				sSql += " AND DC_Flag= ? ";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "C");
			}
			else if (bagIn.get("ALACAKBORC").toString().equals("B")) {
				sSql += " AND DC_Flag= ?";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", "D");
			}
		}

		if (StringUtils.isNotEmpty(takasTipi)) {
			sSql += " AND itbrck.settlement_type = ?";
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", takasTipi);
		}
		else {
			sSql += " AND itbrck.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ";
		}

		sSql += "  GROUP BY m.mbr_id, isins.isin,DECODE(error_Code_oid,'0000', itbrck.II_MBR_ACC_NO_UPDATE,'AKHATAP'),itbrck.SETTLEMENT_DATE,error_Code_oid,"
				+ "	DC_Flag, itbrck.settlement_type"
				+ "	HAVING SUM(itbrck.amount) > 0";

		// her ikisi için ya da borclular icin
		if ((bagIn.get("ALACAKBORC").toString().length() <= 0) ||
				(bagIn.get("ALACAKBORC").toString().length() > 0 && bagIn.get("ALACAKBORC").toString().equals("B"))) {
			sSql += "	UNION ALL"
					+ " SELECT itbrck.process_date TAKAS_TARIHI, mbr_id UYE, "
					+ " (SELECT DISTINCT DECODE (isd.error_code_oid,'0000', isd.ii_mbr_acc_no_update,'AKHATAP')"
					+ " FROM inv_settlement_dc isd WHERE isd.ii_csd_acc_id_oid = itbrck.from_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date "
					+ " AND isd.isin_mic_oid = itbrck.isin_mic_oid ";
			if (StringUtils.isNotEmpty(takasTipi)) {
				sSql += " and isd.settlement_type = '" + takasTipi + "'";
			}
			else {
				sSql += " AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ";
			}

			sSql += " and isd.record_status = 'A' and isd.op_stat = 'A') ii_mbr_acc_no, "
					+ "  decode(ictbrck.inst_code,'" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET
					+ "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "','"
					+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "') TAKAS_TIPI, "
					+ " isin ISIN, 'A' EKTANIM,"
					+ " 0  GunBasi,"
					+ " -itbrck.amount Kalan,"
					+ " 'B' Durum "
					+ " FROM transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins"
					+ " WHERE itbrck.record_status='A'"
					+ " AND m.RECORD_STATUS='A' "
					+ " AND im.RECORD_STATUS='A' "
					+ " AND isins.RECORD_STATUS='A' "
					+ " AND itbrck.INST_CODE_OID = ictbrck.objid"
					+ " AND itbrck.ISIN_MIC_OID =  im.objid"
					+ " AND im.ISIN_OID = isins.objid"
					+ " AND itbrck.from_mbr_id_Oid = m.objid";

			if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
				sSql += " AND ictbrck.INST_CODE in( '" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "')";
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
				sSql += " AND ictbrck.INST_CODE = '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "'";
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
				sSql += " AND ictbrck.INST_CODE in( '" + KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "')";
			else
				sSql += " AND ictbrck.INST_CODE in( '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
						+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','"
						+ KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
						+ "')";

			sSql += " AND EXISTS ( SELECT 1 FROM inv_settlement_dc isd"
					+ " WHERE isd.ii_csd_acc_id_oid = itbrck.from_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date"
					+ " AND isd.isin_mic_oid = itbrck.isin_mic_oid and isd.record_status = 'A' ";
			if (StringUtils.isNotEmpty(takasTipi)) {
				sSql += " and isd.settlement_type = '" + takasTipi + "'";
			}
			else {
				sSql += " AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ";
			}
			if (bagIn.get("HESAPNO").toString().length() > 0) {
				if (bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

					sSql += "	AND isd.error_Code_Oid <> '0000')";
				}
				else {
					sSql += "	AND isd.II_MBR_ACC_NO_UPDATE = ? )";
				}
				if (!bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
					spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("HESAPNO").toString());
			}
			else {
				sSql += ")";
			}

			if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
				sSql += "	AND itbrck.process_date = TO_DATE(? ,'YYYYMMDD')";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("SETTLEMENT_DATE").toString());
			}
			if (bagIn.get("MBR_ID").toString().length() > 0) {
				sSql += "	AND m.mbr_id = ?  ";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("MBR_ID").toString());
			}
			if (bagIn.get("ISIN").toString().length() > 0) {
				sSql += "	AND ISIN = ? ";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
			}
			if (bagIn.get("ALACAKBORC").toString().length() > 0) {
				if (bagIn.get("ALACAKBORC").toString().equals("B")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sSql += " AND inst_code in( '" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "')";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sSql += " AND inst_code = '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sSql += " AND inst_code in( '" + KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "')";
					else
						sSql += " AND inst_code in ('" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI
								+ "','" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "') ";
				}
				else if (bagIn.get("ALACAKBORC").toString().equals("A")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sSql += " AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "') ";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sSql += " AND inst_code = '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sSql += " AND inst_code in ('" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "') ";
					else
						sSql += " AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "') ";
				}
			}
		} // if //her ikisi için ya da borclular icin

		// her ikisi için ya da Alacaklilar icin
		if ((bagIn.get("ALACAKBORC").toString().length() <= 0) ||
				(bagIn.get("ALACAKBORC").toString().length() > 0 && bagIn.get("ALACAKBORC").toString().equals("A"))) {
			sSql += " UNION ALL"
					+ " SELECT itbrck.process_date TAKAS_TARIHI, mbr_id UYE, "
					+ " (SELECT DISTINCT DECODE (isd.error_code_oid,'0000', isd.ii_mbr_acc_no_update,'AKHATAP')"
					+ " FROM inv_settlement_dc isd WHERE isd.ii_csd_acc_id_oid = itbrck.to_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date AND isd.isin_mic_oid = itbrck.isin_mic_oid ";
			if (StringUtils.isNotEmpty(takasTipi)) {
				sSql += " and isd.settlement_type = '" + takasTipi + "'";
			}
			else {
				sSql += " AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ";
			}
			sSql += "and isd.record_status = 'A' and isd.op_stat = 'A') ii_mbr_acc_no, "
					+ "  decode(ictbrck.inst_code,'" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET
					+ "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_REPO + "','"
					+ KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
					+ KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "','"
					+ KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "') TAKAS_TIPI, "
					+ " isin ISIN, 'A' EKTANIM,"
					+ "	0  GunBasi,"
					+ " -itbrck.amount Kalan,"
					+ " 'A' Durum "
					+ " FROM transactions itbrck, inst_Codes ictbrck, members m, isins_mics im, isins"
					+ " WHERE itbrck.record_status='A'"
					+ " AND m.RECORD_STATUS='A' "
					+ " AND im.RECORD_STATUS='A' "
					+ " AND isins.RECORD_STATUS='A' "
					+ " AND itbrck.INST_CODE_OID = ictbrck.objid"
					+ " AND itbrck.ISIN_MIC_OID =  im.objid"
					+ " AND im.ISIN_OID = isins.objid"
					+ " AND itbrck.to_mbr_id_Oid = m.objid";

			if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
				sSql += " AND ictbrck.INST_CODE in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
						+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "') ";
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
				sSql += " AND ictbrck.INST_CODE = '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "'";
			else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
				sSql += " AND ictbrck.INST_CODE in ('" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
						+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "') ";
			else
				sSql += " AND ictbrck.INST_CODE in( '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
						+ KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.MAHSUP_AKTARIM_TALIMATI + "','"
						+ KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "')";

			sSql += " AND EXISTS ( SELECT 1 FROM inv_settlement_dc isd"
					+ " WHERE isd.ii_csd_acc_id_oid = itbrck.to_csd_acc_id_oid"
					+ " AND isd.settlement_date = itbrck.process_date"
					+ " AND isd.isin_mic_oid = itbrck.isin_mic_oid and isd.record_status = 'A'";
			if (StringUtils.isNotEmpty(takasTipi)) {
				sSql += " and isd.settlement_type = '" + takasTipi + "'";
			}
			else {
				sSql += " AND isd.settlement_type <> '" + KSPConstants.SETTLEMENT_TYPE_OPSIYON + "' ";
			}
			if (bagIn.get("HESAPNO").toString().length() > 0) {
				if (bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP")) {

					sSql += "	AND isd.error_Code_Oid <> '0000')";
				}
				else {
					sSql += "	AND isd.II_MBR_ACC_NO_UPDATE = ? )";
				}
				if (!bagIn.get("HESAPNO").toString().equalsIgnoreCase("AKHATAP"))
					spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("HESAPNO").toString());
			}
			else {
				sSql += ")";
			}

			if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
				sSql += "	AND itbrck.process_date = TO_DATE(? ,'YYYYMMDD')";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("SETTLEMENT_DATE").toString());
			}
			if (bagIn.get("MBR_ID").toString().length() > 0) {
				sSql += "	AND m.mbr_id = ?  ";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("MBR_ID").toString());
			}
			if (bagIn.get("ISIN").toString().length() > 0) {
				sSql += "	AND ISIN = ? ";
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", bagIn.get("ISIN").toString());
			}
			if (bagIn.get("ALACAKBORC").toString().length() > 0) {
				if (bagIn.get("ALACAKBORC").toString().equals("B")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sSql += " AND inst_code in( '" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "')";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sSql += " AND inst_code = '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "' ";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sSql += " AND inst_code in( '" + KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI + "')";
					else
						sSql += " AND inst_code in ('" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','" + KSPConstants.MAHSUP_BORC_KAPAMA_TALIMATI
								+ "','" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "') ";
				}
				else if (bagIn.get("ALACAKBORC").toString().equals("A")) {

					if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
						sSql += " AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "') ";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
						sSql += " AND inst_code = '" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "' ";
					else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
						sSql += " AND inst_code in ('" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','"
								+ KSPConstants.MAHSUP_AKTARIM_TALIMATI + "') ";
					else
						sSql += " AND inst_code in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.MAHSUP_AKTARIM_TALIMATI
								+ "','" + KSPConstants.MAHSUP_ALACAK_AKTARIM_TALIMATI + "','" + KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI
								+ "','" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "') ";
				}
			}
		}

		sSql += " ) group by TAKAS_TARIHI, UYE, ISIN,EKTANIM, DC_FLAG,II_MBR_ACC_NO, TAKAS_TIPI";
		if (bagIn.get("HEPSIMI").toBoolean())
			sSql += " HAVING SUM(KALAN) > 0 ";
		sSql += " ORDER BY TAKAS_TARIHI,UYE,ISIN ASC";

		spSql.put("SQL_STR", sSql);
		return spSql;
	}

	@AuroraService(serviceName = AuroraServiceEnum.RP147_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_RP147_CONTROL)
 public static CSBag control(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();

			String hesapNo = inBag.get("HESAPNO").toString();
			String uye = inBag.get("UYE").toString();
			String takasTarihi = inBag.get("TAKASTARIHI").toString();
			outBag.put("HAS_ERROR", "0");

			if ((!("".equalsIgnoreCase(hesapNo))) && (!("AKHATAP".equalsIgnoreCase(hesapNo)))) {

				Query q = session.createQuery(
						"select inv from InvSettlementDc  inv , Member m where inv.iiMbrAccNoUpdate =:hesapNo  and inv.ciMbrIdOid=m.objid and m.mbrId =:mbrId and inv.settlementDate = to_date(:settDate,'yyyyMMdd') ");
				q.setParameter("hesapNo", hesapNo);
				q.setParameter("mbrId", uye);
				q.setParameter("settDate", takasTarihi);
				List list = q.list();

				if (list.isEmpty()) {
					outBag.put("HAS_ERROR", "1");
					outBag.put("ERROR_MSG", "Hesap numarasına ait AS kaydı bilgisi bulunamamıştır.");
				}
				else {

					for (int i = 0; i < list.size(); i++) {
						InvSettlementDc invstdc = (InvSettlementDc) list.get(i);
						String errorCode = ErrorConstants._0000_errorCode;
						if (!errorCode.equals(invstdc.getErrorCode().getErrorCode()) && invstdc.getOpStat().equals("A")) {
							outBag.put("HAS_ERROR", "1");
							outBag.put("ERROR_MSG", "Hesap numarasına ait AS işlemleri AKHATAP hesabı üzerinden takip edilebilir.");
						}
					}

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * MKK_TRADE_REPORTS_DATE_CONTROL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TRADE_REPORTS_DATE_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TRADE_REPORTS_DATE_CONTROL)
 public static CSBag controlDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			MKKDateTime reportStartDate = new MKKDateTime(
					CacheUtil.getGeneralParamByKeyCode("MKS_REPORT_START_DATE", MKKDateTimeUtil.addDays(-DAYS_IN_YEAR).toString()).getKeyValue());
			MKKDateTime takasDate = new MKKDateTime(inBag.get("TAKAS_DATE").toString());
			if (MKKDateTimeUtil.isBeforeDate(takasDate, reportStartDate))
				outBag.put("ACCESS_OK", false);
			else
				outBag.put("ACCESS_OK", true);
			outBag.put("REPORT_START_DATE", reportStartDate.toDateString("."));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

}