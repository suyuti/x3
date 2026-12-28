/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.Locale;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP242 extends AbstractReport {

	private static final int DAYS_IN_YEAR = 365;

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;
		Locale TR_LOCALE = new Locale("tr", "TR");
		String konu = "";

		sqlStr += "SELECT /*RP242*/  rcv_mc.mbr_class_desc gond_uye_turu, ";
		sqlStr += "rcv_mt.mbr_type_desc gond_uye_tipi, rcv_mbr.mbr_id gond_uye_kodu, ";
		sqlStr += "rcv_mbr.title gond_uye_unvani, rcv_user.mbr_usercode gond_kullanici, ";
		sqlStr += "TO_CHAR (im.approve_date, 'DD/MM/YYYY') mesaj_tarihi, ";
		sqlStr += "DECODE (im.msg_priority, '2', 'YÜKSEK', '1', 'NORMAL') oncelik, ";
		sqlStr += "im.msg_subject konu, ";
		sqlStr += "DECODE (im.announcement_type,'B', 'Sistem Duyurusu','E', 'MKS Ekran Duyurusu') duyuru_tipi ";
		sqlStr += "FROM info_messages im, member_classes rcv_mc,member_types rcv_mt,";
		sqlStr += "members rcv_mbr,mbr_users rcv_user  ";
		sqlStr += "WHERE im.record_status = 'A' ";
		sqlStr += "AND rcv_mc.record_status = 'A' ";
		sqlStr += "AND rcv_mt.record_status = 'A' ";
		sqlStr += "AND rcv_mbr.record_status = 'A' ";
		sqlStr += "AND rcv_user.record_status = 'A' ";
		sqlStr += "AND im.mbr_usercode_oid = rcv_user.objid ";
		sqlStr += "AND rcv_user.mbr_id_oid = rcv_mbr.objid ";
		sqlStr += "AND rcv_mbr.mbr_class_code_oid = rcv_mc.objid ";
		sqlStr += "AND rcv_mbr.mbr_type_code_oid = rcv_mt.objid ";
		sqlStr += "AND im.op_stat = 'ON' ";

		if (bagIn.existsBagKey("GOND_UYE_KODU") && StringUtils.isNotEmpty(bagIn.get("GOND_UYE_KODU").toString())) {
			sqlStr += " AND (rcv_mbr.mbr_id = ? ) ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GOND_UYE_KODU").toString());
			index++;

		}

		if (bagIn.existsBagKey("GOND_UYE_TURU") && StringUtils.isNotEmpty(bagIn.get("GOND_UYE_TURU").toString())) {
			sqlStr += " AND (rcv_mc.mbr_class_code = ? ) ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GOND_UYE_TURU").toString());
			index++;
		}

		if (bagIn.existsBagKey("GOND_UYE_TIPI") && StringUtils.isNotEmpty(bagIn.get("GOND_UYE_TIPI").toString())) {
			sqlStr += " AND (rcv_mt.mbr_type_code = ? ) ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("GOND_UYE_TIPI").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH1") && StringUtils.isNotEmpty(bagIn.get("TARIH1").toString())) {
			sqlStr += " AND IM.APPROVE_DATE >= TO_DATE(?, 'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH2") && StringUtils.isNotEmpty(bagIn.get("TARIH2").toString())) {
			sqlStr += " AND IM.APPROVE_DATE <= TO_DATE(?, 'YYYYMMDD') + .99999 ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}

		if (bagIn.existsBagKey("SECIM") && StringUtils.isNotEmpty(bagIn.get("SECIM").toString())) {
			if (bagIn.get("SECIM").toString().equals("0")) {
				sqlStr += " AND IM.READ_STAT = '0' ";
			}
			if (bagIn.get("SECIM").toString().equals("1")) {
				sqlStr += " AND IM.READ_STAT = '1' ";
			}
		}
		if (bagIn.existsBagKey("DUYURU_TIPI") && StringUtils.isNotEmpty(bagIn.get("DUYURU_TIPI").toString())) {
			if (bagIn.get("DUYURU_TIPI").toString().equals("E"))
				sqlStr += " AND IM.ANNOUNCEMENT_TYPE ='E' ";
			else
				sqlStr += " AND IM.ANNOUNCEMENT_TYPE ='B' ";
		}

		if (bagIn.existsBagKey("KONU") && StringUtils.isNotEmpty(bagIn.get("KONU").toString())) {
			konu = bagIn.get("KONU").toString();
			konu = konu.toLowerCase(TR_LOCALE);
			sqlStr += " AND LOWER(IM.MSG_SUBJECT) LIKE ? ";
			sqlSp.put("PARAMS", index, "-1", "%" + konu + "%");
			index++;
		}

		sqlStr += " ORDER BY MESAJ_TARIHI ";

		sqlSp.put("SQL_STR", sqlStr);
		return sqlSp;
	}

	/**
	 * MKK_INFO_MSG_REPORTS_DATE_CONTROL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INFO_MSG_REPORTS_DATE_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INFO_MSG_REPORTS_DATE_CONTROL)
 public static CSBag controlDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			MKKDateTime reportStartDate = new MKKDateTime(
					CacheUtil.getGeneralParamByKeyCode("MKS_REPORT_START_DATE", MKKDateTimeUtil.addDays(-DAYS_IN_YEAR).toString()).getKeyValue());
			MKKDateTime infoDate = new MKKDateTime(inBag.get("INFO_MSG_DATE").toString());
			if (MKKDateTimeUtil.isBeforeDate(infoDate, reportStartDate))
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
