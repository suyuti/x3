package tr.com.mkk.ksp.trade.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP133 extends AbstractReport {
	/**
	 * <csv> <csvField name="ARACI_KURUM" header="ARACI_KURUM"/> <csvField name=
	 * "SAKLAMACI_KURUM" header="SAKLAMACI_KURUM"/> <csvField name="ISIN" header
	 * ="ISIN"/> <csvField name="EK_TANIM" header="EK_TANIM"/> <csvField name=
	 * "HESAP" header="HESAP"/> <csvField name="MIKTAR" header="MIKTAR"/>
	 * <csvField name="ISLEM" header="ISLEM"/> <csvField name="HATA_KODU" header
	 * ="HATA_KODU"/> <csvField name="HATA_TANIMI" header="HATA_TANIMI"/>
	 * <csvField name="TAKAS_TARIHI" header="TAKAS_TARIHI"/> </csv>
	 */
	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;
		StringBuilder sqlStrBuffer = new StringBuilder();
		sqlStrBuffer.append(
				"   select /* RP133 UYE */ AK.mbr_id ARACI_KURUM,SK.mbr_id SAKLAMACI_KURUM, Decode(inv_settlement_dc.settlement_type,'M','Menkul Kıymet Repo', 'N','Net','B','Brüt','R', 'Pay Tercihli Repo','') TAKAS_TIPI, isins.isin ISIN,");
		sqlStrBuffer.append("	sec_additional_defs.ADD_DEF_CODE EK_TANIM, ii_mbr_acc_no HESAP, amount MIKTAR,  	");
		sqlStrBuffer.append("	case DC_FLAG	");
		sqlStrBuffer.append("	  when 'C' then 'A'	");
		sqlStrBuffer.append("	  When 'D' then 'S'	");
		sqlStrBuffer.append("	else ''	");
		sqlStrBuffer.append("	END ISLEM, ");
		sqlStrBuffer.append("	TO_CHAR(inv_Settlement_dc.settlement_date,'DD/MM/YYYY') TAKAS_TARIHI,	");
		sqlStrBuffer.append(" error_Code HATA_KODU,error_desc HATA_TANIMI	");
		sqlStrBuffer.append("	from inv_Settlement_dc, members  AK, members SK, isins_mics,isins, sec_additional_defs, error_codes	");
		sqlStrBuffer.append("	where ii_mbr_id_oid=AK.objid	");
		sqlStrBuffer.append("	and ci_mbr_id_oid=SK.objid(+)	");
		sqlStrBuffer.append("	and isin_mic_oid = isins_mics.objid	");
		sqlStrBuffer.append("	and isin_oid = isins.objid	");
		sqlStrBuffer.append("	and add_def_code_oid=sec_additional_defs.objid	");
		sqlStrBuffer.append("	and inv_settlement_dc.error_code_oid=error_codes.objid	");
		sqlStrBuffer.append("	and inv_settlement_dc.op_stat='A'	");
		sqlStrBuffer.append("	and error_codes.error_code <> '0000'	");
		sqlStrBuffer.append("	and inv_Settlement_dc.record_status='A'	");

		if (bagIn.get("ISLEM_TARIHI").toString().length() > 0) {
			sqlStrBuffer.append("	and inv_Settlement_Dc.Settlement_Date = TO_DATE(?,'YYYYMMDD')	");
			spOut.put("PARAMS", index, "-1", bagIn.get("ISLEM_TARIHI").toString());
			index++;
		}
		if (bagIn.get("AK").toString().length() > 0) {
			sqlStrBuffer.append("	and (AK.mbr_id = ? OR SK.mbr_id = ?)	");
			spOut.put("PARAMS", index, "-1", bagIn.get("AK").toString());
			index++;
			spOut.put("PARAMS", index, "-1", bagIn.get("AK").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sqlStrBuffer.append(" and isins.isin =? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.get("TAKAS_TIPI").toString().length() > 0) {
			sqlStrBuffer.append(" and inv_settlement_dc.settlement_type =? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("TAKAS_TIPI").toString());
			index++;
		}
		else {
			sqlStrBuffer.append(" and inv_settlement_dc.settlement_type <> ? ");
			spOut.put("PARAMS", index, "-1", KSPConstants.SETTLEMENT_TYPE_OPSIYON);
			index++;
		}
		if (bagIn.get("DC_FLAG").toString().length() > 0) {
			sqlStrBuffer.append(" and dc_flag = ? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("DC_FLAG").toString());
			index++;
		}

		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;
	}

}