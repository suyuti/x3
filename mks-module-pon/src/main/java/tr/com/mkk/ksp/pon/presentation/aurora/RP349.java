
package tr.com.mkk.ksp.pon.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author merden
 */
public class RP349 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;
		StringBuilder sqlStrBuffer = new StringBuilder();
		sqlStrBuffer.append(" SELECT TO_CHAR(trunc(msg.received_date),'DD/MM/YYYY') ISLEM_TARIHI, ");
		sqlStrBuffer.append(" po.PROMOTION_REFERENCE REFERANS_NUMARASI, ");
		sqlStrBuffer.append(" inv.registry_no SICIL_NO, ");
		sqlStrBuffer.append(" mbr.mbr_id UYE_KODU, ");
		sqlStrBuffer.append(" aim.mbr_acc_no HESAP_NO, ");
		sqlStrBuffer.append(" i.isin ISIN, ");
		sqlStrBuffer.append(" DECODE(pr.promotion_type,'I','İADE','B','BONUS' )PROMOSYON_SEKLI, ");
		sqlStrBuffer.append(" pr.request_amount TALEP_ADEDI ");
		sqlStrBuffer.append(" FROM promotion_ru_owners po, ");
		sqlStrBuffer.append(" promotion_requests pr, ");
		sqlStrBuffer.append(" isins_mics im,isins i, ");
		sqlStrBuffer.append(" investors inv, ");
		sqlStrBuffer.append(" members mbr, ");
		sqlStrBuffer.append(" accs_in_mbrs aim, ");
		sqlStrBuffer.append(" messages msg ");
		sqlStrBuffer.append(" WHERE po.record_status ='A' ");
		sqlStrBuffer.append(" AND pr.record_status ='A' ");
		sqlStrBuffer.append(" AND im.record_status ='A' ");
		sqlStrBuffer.append(" AND i.record_status ='A' ");
		sqlStrBuffer.append(" AND i.record_status ='A' ");
		sqlStrBuffer.append(" AND inv.record_status ='A' ");
		sqlStrBuffer.append(" AND mbr.record_status ='A' ");
		sqlStrBuffer.append(" AND aim.record_status ='A' ");
		sqlStrBuffer.append(" AND pr.op_stat ='ON'");
		sqlStrBuffer.append(" AND pr.promo_ru_owner_oid = po.objid ");
		sqlStrBuffer.append(" AND pr.req_mbr_id_oid = mbr.objid ");
		sqlStrBuffer.append(" AND pr.req_csd_acc_id_oid = aim.csd_acc_id_oid ");
		sqlStrBuffer.append(" AND po.registry_no_oid = inv.objid ");
		sqlStrBuffer.append(" AND po.isin_mic_oid = im.objid ");
		sqlStrBuffer.append(" AND im.isin_oid = i.objid ");
		sqlStrBuffer.append(" AND pr.approval_msg_id_oid = msg.objid ");

		if (bagIn.get("REFERANS_NUMARASI").toString().length() > 0) {
			sqlStrBuffer.append("	and po.PROMOTION_REFERENCE = ? 	");
			spOut.put("PARAMS", index, "-1", bagIn.get("REFERANS_NUMARASI").toString());
			index++;
		}
		if (bagIn.get("UYE_KODU").toString().length() > 0) {
			sqlStrBuffer.append("	and mbr.mbr_id = ? 	");
			spOut.put("PARAMS", index, "-1", bagIn.get("UYE_KODU").toString());
			index++;
		}
		if (bagIn.get("HESAP_NO").toString().length() > 0) {
			sqlStrBuffer.append("	and aim.mbr_acc_no = ?	");
			spOut.put("PARAMS", index, "-1", bagIn.get("HESAP_NO").toString());
			index++;
		}
		if (bagIn.get("SICIL_NO").toString().length() > 0) {
			sqlStrBuffer.append("	and inv.registry_no = ?	");
			spOut.put("PARAMS", index, "-1", bagIn.get("SICIL_NO").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sqlStrBuffer.append(" and i.isin =? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.get("PROMOSYON_SEKLI").toString().length() > 0) {
			sqlStrBuffer.append(" and pr.promotion_type = ?  ");
			spOut.put("PARAMS", index, "-1", bagIn.get("PROMOSYON_SEKLI").toString());
			index++;
		}

		if (bagIn.get("ISLEM_TARIHI1").toString().length() > 0 && bagIn.get("ISLEM_TARIHI2").toString().length() > 0) {
			sqlStrBuffer.append("AND msg.received_date BETWEEN TO_DATE (? , 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI1").toString());
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI2").toString());
		}
		else if (bagIn.get("ISLEM_TARIHI1").toString().length() > 0) {
			sqlStrBuffer.append(" AND msg.received_date >= TO_DATE (? , 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI1").toString());
		}
		else if (bagIn.get("ISLEM_TARIHI2").toString().length() > 0) {
			sqlStrBuffer.append(" AND msg.received_date <= TO_DATE (? , 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI2").toString());
		}

		if (bagIn.get("TALEP_TIPI").toString().length() > 0) {
			sqlStrBuffer.append(" and pr.request_type = '" + bagIn.get("TALEP_TIPI").toString() + "'");
		}
		sqlStrBuffer.append(" order by msg.received_date,i.isin,pr.promotion_type,mbr.mbr_id,aim.mbr_acc_no");
		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;
	}
}
