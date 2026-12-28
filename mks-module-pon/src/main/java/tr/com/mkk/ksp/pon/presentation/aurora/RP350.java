
package tr.com.mkk.ksp.pon.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author merden
 */
public class RP350 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;
		StringBuilder sqlStrBuffer = new StringBuilder();
		sqlStrBuffer.append("	SELECT TO_CHAR(trunc(msg.received_date),'DD/MM/YYYY') ISLEM_TARIHI, ");
		sqlStrBuffer.append("   po.PROMOTION_REFERENCE REFERANS_NUMARASI, ");
		sqlStrBuffer.append("	mbrIhrc.mbr_id IHRACCI_UYE_KODU, ");
		sqlStrBuffer.append("	mbr.mbr_id UYE_KODU, ");
		sqlStrBuffer.append("	i.isin ISIN, ");
		sqlStrBuffer.append("	DECODE(pr.promotion_type,'I','İADE','B','BONUS') PROMOSYON_SEKLI, ");
		sqlStrBuffer.append("	SUM(pr.request_amount) TALEP_ADEDI ");
		sqlStrBuffer.append("	FROM promotion_ru_owners po, ");
		sqlStrBuffer.append("	promotion_requests pr, ");
		sqlStrBuffer.append("	isins_mics im,isins i, ");
		sqlStrBuffer.append("	investors inv, ");
		sqlStrBuffer.append("	members mbr, ");
		sqlStrBuffer.append("	members mbrIhrc, ");
		sqlStrBuffer.append("	messages msg ");
		sqlStrBuffer.append("	WHERE po.record_status ='A' ");
		sqlStrBuffer.append("	AND pr.record_status ='A' ");
		sqlStrBuffer.append("	AND im.record_status ='A' ");
		sqlStrBuffer.append("	AND i.record_status ='A' ");
		sqlStrBuffer.append("	AND i.record_status ='A' ");
		sqlStrBuffer.append("	AND inv.record_status ='A' ");
		sqlStrBuffer.append("	AND mbr.record_status ='A' ");
		sqlStrBuffer.append("	AND mbrIhrc.record_status ='A' ");
		sqlStrBuffer.append("	AND pr.op_stat ='ON' ");
		sqlStrBuffer.append("	AND pr.request_type ='N' ");
		sqlStrBuffer.append("	AND pr.promo_ru_owner_oid = po.objid ");
		sqlStrBuffer.append("	AND pr.req_mbr_id_oid = mbr.objid ");
		sqlStrBuffer.append("	AND po.registry_no_oid = inv.objid ");
		sqlStrBuffer.append("	AND po.isin_mic_oid = im.objid ");
		sqlStrBuffer.append("	AND im.isin_oid = i.objid ");
		sqlStrBuffer.append("	AND pr.approval_msg_id_oid = msg.objid ");
		sqlStrBuffer.append("	AND mbrIhrc.objid = i.mbr_id_oid ");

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
		if (bagIn.get("IHRACCI_UYE_KODU").toString().length() > 0) {
			sqlStrBuffer.append("	and mbrIhrc.mbr_id = ? 	");
			spOut.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE_KODU").toString());
			index++;
		}
		if (bagIn.get("ISIN").toString().length() > 0) {
			sqlStrBuffer.append(" and i.isin =? ");
			spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.get("PROMOSYON_SEKLI").toString().length() > 0) {
			sqlStrBuffer.append(" and pr.promotion_type = ? ");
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

		sqlStrBuffer.append("	GROUP BY msg.received_date,mbrIhrc.mbr_id,mbr.mbr_id,i.isin,pr.promotion_type, po.PROMOTION_REFERENCE ");
		sqlStrBuffer.append(" ORDER BY msg.received_date,i.isin,pr.promotion_type,mbrihrc.mbr_id,mbr.mbr_id");
		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;
	}

}
