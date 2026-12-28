package tr.com.mkk.ksp.trade.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class RP148 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		// Sorgu ekran icin yapiliyorsa bosuna tum kayitlari getirmesin
		// Zip icin isteniyorsa tuım kayitlari getirmeli.

		SP spSql = new SP();
		int index = 0;

		String sMbrType = bagIn.get("MEMBER_TYPE").toString();

		String takasTipi = bagIn.get("TAKAS_TIPI").toString().length() > 0 ? bagIn.get("TAKAS_TIPI").toString() : "";

		String sSql = "SELECT  /* RP148 */ TAKAS_TARIHI, "
				+ " AK, SK,TAKAS_TIPI,ISIN, EKTANIM AS EK_TANIM, "
				+ " sum(gunbasi) GUNBASI, sum (kalan) KALAN,DC_FLAG "
				+ " from ( "
				+ " SELECT   TO_CHAR (icd.settlement_date, 'DD/MM/YYYY') takas_tarihi,	"
				+ "	         isin isin, sad.add_def_code ektanim,	"
				+ "	         instskakm1.mbr_id ak, instskakm2.mbr_id sk,	"
				+ "           icd.settlement_type TAKAS_TIPI, ";
		if (sMbrType.equals(KSPConstants.ARACI_KURUM))
			sSql += " DECODE (DC_Flag,'D','A','B') DC_FLAG , ";
		else
			sSql += " DECODE (DC_Flag,'C','A','B') DC_FLAG , ";
		sSql += "     SUM (icd.net_amount) gunbasi,	"
				+ "	         SUM(icd.net_amount) kalan	"
				+ "	    FROM ii_ci_settlement_dc icd,	"
				+ "	         members m,	"
				+ "	         isins_mics im,	"
				+ "	         isins,	"
				+ "	         sec_additional_defs sad,	"
				+ "	         members instskakm1,	"
				+ "	         members instskakm2	"
				+ "	   WHERE icd.record_status = 'A'	"
				+ "	     AND icd.isin_mic_oid = im.objid	"
				+ "	     AND im.isin_oid = isins.objid	"
				+ "	     AND icd.add_def_code_oid = sad.objid	"
				+ "	     AND (icd.mbr_id_oid = m.objid OR icd.custd_mbr_id_oid = m.objid)	"
				+ "	     AND icd.mbr_id_oid = instskakm1.objid	"
				+ "	     AND (   (    icd.custd_mbr_id_oid = instskakm2.objid	"
				+ "	              AND icd.custd_mbr_id_oid IS NOT NULL	"
				+ "	             )	"
				+ "	          OR (    icd.mbr_id_oid = instskakm2.objid	"
				+ "	              AND icd.custd_mbr_id_oid IS NULL	"
				+ "	             )	"
				+ "	         )	";
		if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
			sSql += " AND SETTLEMENT_DATE = TO_DATE( ? ,'YYYYMMDD') ";
			spSql.put("PARAMS", index, "-1", bagIn.get("SETTLEMENT_DATE").toString());
			index++;
		}
		if (bagIn.get("MBR_ID").toString().length() > 0) {
			sSql += " AND  m.mbr_id = ? ";
			spSql.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sSql += " AND ISIN = ? ";
			spSql.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (StringUtils.isNotEmpty(takasTipi)) {
			sSql += " AND icd.settlement_type = ? ";
			spSql.put("PARAMS", index, "-1", takasTipi);
			index++;
		}
		if (bagIn.get("DC_FLAG").toString().length() > 0) {
			if (sMbrType.equals(KSPConstants.ARACI_KURUM))
				sSql += " AND DC_FLAG <> ? ";
			else
				sSql += " AND DC_FLAG = ? ";
			spSql.put("PARAMS", index, "-1", bagIn.get("DC_FLAG").toString());
			index++;
		}
		sSql += "	GROUP BY m.mbr_id,	"
				+ "	         instskakm1.mbr_id,	"
				+ "	         instskakm2.mbr_id,	"
				+ "	         isins.isin,	"
				+ "	         sad.add_def_code,	"
				+ "	         icd.settlement_date,	"
				+ "	         dc_flag,	"
				+ "	         icd.isin_mic_oid,	"
				+ "	         icd.add_def_code_oid,	"
				+ "			 icd.settlement_type ";
		// ii_ci_settlement_dc AK-SK netlestirme tablosundan kayitlar alindi.

		sSql += " UNION "
				/* SKAKA ve SKAKB talimatlarina Bakar */
				+ "	SELECT  "
				+ "	         TO_CHAR (itbrck.process_date, 'DD/MM/YYYY') takas_tarihi,	"
				+ "	         isin isin, sad.add_def_code ektanim, instskakm1.mbr_id ak,	"
				+ "	         m.mbr_id sk, "
				+ "  		 decode(inst_code,'" + KSPConstants.SAKLAMACI_KURUM_ALACAKLI + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
				+ KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "','"
				+ KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_NET + "','"
				+ KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','" + KSPConstants.SETTLEMENT_TYPE_BRUT + "') TAKAS_TIPI, ";
		if (sMbrType.equals(KSPConstants.ARACI_KURUM))
			sSql += " DECODE (inst_code, '" + KSPConstants.SAKLAMACI_KURUM_ALACAKLI + "','B','" + KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI
					+ "','B','A') dc_flag,";
		else
			sSql += " DECODE (inst_code, '" + KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','B','"
					+ KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','B','A') dc_flag,";
		sSql += "     0 gunbasi,	"
				+ "	        - SUM (itbrck.amount) kalan	"
				+ "	    FROM members m,	"
				+ "	         isins_mics im,	"
				+ "	         isins,	"
				+ "	         sec_additional_defs sad,	"
				+ "	         transactions itbrck,	"
				+ "	         inst_codes ictbrck,	"
				+ "	         members instskakm1,	"
				+ "	         members instskakm2,	"
				+ "	         member_types	"
				+ "	   WHERE itbrck.record_status = 'A'	"
				+ "	     AND itbrck.isin_mic_oid = im.objid	"
				+ "	     AND im.isin_oid = isins.objid	"
				+ "	     AND itbrck.add_def_code_oid = sad.objid	"
				+ "	     AND itbrck.inst_code_oid = ictbrck.objid	";

		if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_NET))
			sSql = sSql + "  AND ictbrck.inst_code in ('" + KSPConstants.SAKLAMACI_KURUM_ALACAKLI + "','"
					+ KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "')	";
		else if (takasTipi.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
			sSql = sSql + "  AND ictbrck.inst_code in ('" + KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI + "','"
					+ KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "')	";
		else
			sSql = sSql + "  AND ictbrck.inst_code in ('" + KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI + "','" + KSPConstants.SAKLAMACI_KURUM_ALACAKLI
					+ "','" + KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','" + KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU
					+ "')	";
		// --talimatin fromMember ya da toMember alan?nda member baglanir.
		sSql = sSql + "	 AND (   (    itbrck.from_mbr_id_oid = instskakm1.objid	"
				+ "	              AND itbrck.to_mbr_id_oid = instskakm2.objid	"
				+ "	             )	"
				+ "	          OR (    itbrck.to_mbr_id_oid = instskakm1.objid	"
				+ "	              AND itbrck.from_mbr_id_oid = instskakm2.objid	"
				+ "	             )	"
				+ "	         )	"
				+ "	     AND instskakm1.mbr_type_code_oid = member_types.objid	"
				+ "	     AND instskakm2.mbr_id = m.mbr_id	"
				// ----talimatin from member'i mi yoksa to member'indan mi
				// baglanacagi talimat kodu ile belirlenir.
				+ "	     AND ((  (inst_code in ('" + KSPConstants.SAKLAMACI_KURUM_ALACAKLI + "','" + KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI
				+ "') AND mbr_type_code = '1'  )	"
				+ "	           OR (inst_code in ('" + KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','"
				+ KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "') AND mbr_type_code <> '1')	"
				+ "	           OR (inst_code in ('" + KSPConstants.SAKLAMACI_KURUM_ALACAKLI + "','" + KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI
				+ "') AND mbr_type_code <> '1')	"
				+ "	           OR (inst_code in ('" + KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','"
				+ KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "') AND mbr_type_code = '1')	"
				+ "	          )	"
				+ "	         )	";
		if (bagIn.get("SETTLEMENT_DATE").toString().length() > 0) {
			sSql += " AND itbrck.process_date = TO_DATE( ? ,'YYYYMMDD') ";
			spSql.put("PARAMS", index, "-1", bagIn.get("SETTLEMENT_DATE").toString());
			index++;
		}

		if (bagIn.get("MBR_ID").toString().length() > 0) {
			if (sMbrType.equals(KSPConstants.ARACI_KURUM))
				sSql += " AND instskakm1.mbr_id = ? ";
			else
				sSql += " AND  m.mbr_id = ? ";
			spSql.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sSql += " AND ISIN = ? ";
			spSql.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.get("DC_FLAG").toString().length() > 0) {
			if (sMbrType.equals(KSPConstants.ARACI_KURUM))
				sSql += " AND DECODE (inst_code, '" + KSPConstants.SAKLAMACI_KURUM_ALACAKLI + "', 'D','" + KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI
						+ "','D', 'C') = ? ";
			else
				sSql += " AND DECODE (inst_code, '" + KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "', 'D','"
						+ KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU + "','D', 'C') = ? ";
			spSql.put("PARAMS", index, "-1", bagIn.get("DC_FLAG").toString());
			index++;
		}

		sSql += " GROUP BY m.mbr_id,	"
				+ "	         instskakm1.mbr_id,	"
				+ "	         isins.isin,	"
				+ "	         add_def_code,	"
				+ "	         itbrck.process_date,	"
				+ "	         ictbrck.inst_code,	"
				+ "	         isin_mic_oid,	"
				+ "	         add_def_code_oid	";
		sSql += "	) ";
		sSql += " GROUP BY TAKAS_TARIHI, ISIN, EKTANIM, AK, SK,DC_FLAG, TAKAS_TIPI"
				+ " HAVING SUM (gunbasi) > 0 ";
		if (bagIn.get("HEPSIMI").toBoolean())
			sSql += " and SUM(kalan) > 0";
		sSql += " ORDER BY TAKAS_TARIHI, ISIN,EKTANIM, DC_FLAG ";

		spSql.put("SQL_STR", sSql);

		return spSql;
	}

	// RPT_MKK_REPORT_RP148_MBR_TYPE
	@AuroraService(serviceName = AuroraServiceEnum.RPT_MKK_REPORT_RP148_MBR_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_MKK_REPORT_RP148_MBR_TYPE)
	public static CSBag getMemberType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		outBag.put("MEMBER_TYPE", KSPConstants.ARACI_KURUM);
		
		try {
			if (inBag.existsBagKey("MBR_ID")) {
				
				SP spMember = TradeUtil.call_ACCOUNT_GET_MEMBER(inBag.get("MBR_ID").toString(), "");
				
				if (spMember.existsKey("MBR_TYPE_CODE"))
					outBag.put("MEMBER_TYPE", spMember.getAsString("MBR_TYPE_CODE"));
				
				else 
					outBag.put("MEMBER_TYPE", "");
				
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, "getMemberType >> Method failed but ignored: " + ex.getMessage());
		}
		
		return outBag;
	}

}
