
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author yyilmaz
 *
 */
public class RP003 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String mbrId = bagIn.get("UYE_KODU").toString();
		if (mbrId.isEmpty())
			ExceptionHandler.throwCSException("Üye alanı boş geçilemez");
		String mbrUserCode = bagIn.get("KULLANICI_KODU").toString();

		String checkLast = bagIn.get("CHECK_BOX_VALUE").toString();
		
		String islemDurumu = bagIn.get("ISLEM_DURUMU").toString();
		String islemDurumuY = bagIn.get("ISLEM_DURUMU_Y").toString();
		
		
		String date1 = bagIn.get("TARIH1").toString();
		String date2 = bagIn.get("TARIH2").toString();
		if ((!date1.isEmpty() && !date2.isEmpty()) && MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(date2), new MKKDateTime(date1)))
			ExceptionHandler.throwCSException("Sertifika başlangıç tarihi bitiş tarihinden küçük yada eşit olamaz.");

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT ");
		strSql.append(" mem.mbr_id UYE_KODU, ");
		strSql.append(" mem.TITLE UYE_UNVANI, ");
		strSql.append(" usr.mbr_usercode KULLANICI_KODU, ");
		strSql.append(" typ.DESCRIPTION KULLANICI_TIPI, ");
		strSql.append(" agnt.AGENT_TYPE TEMSILCI_TURU, ");
		strSql.append(" usr.FIRST_NAME || ' ' || usr.LAST_NAME AD_SOYAD, ");
		strSql.append(" DECODE(USR.OP_STAT, 'Y', 'AKTİF', 'N', 'PASİF', 'X', 'İŞLEM YAPAMAZ', ' ') ISLEM_DURUMU, ");
		strSql.append(" DECODE(USR.OP_STAT_SUB_TYPE, 'IA', 'Temsilci İptali', 'SS', 'Süresi Dolan Sertifika', 'SB', 'Sertifikası Boşa Çıkarılmış', 'SI', 'Geçersiz Sertifika', 'SA', 'Sertifikası Askıda') ISLEM_YAPAMAMA_NEDENI, ");
		strSql.append(" cer.CERT_SUBJECT_ID KART_ID, ");
		strSql.append(" cer.CERT_SERIALNO SERI_NO, ");
		strSql.append(" CACER.CERT_ISSUER KURUM, ");
		strSql.append(" cer.CERT_LOAD_DATE YUKLEME_TARIHI, ");
		strSql.append(" cer.VALID_FROM GECERLILIK_BASLANGIC, ");
		strSql.append(" cer.VALID_TO GECERLILIK_BITIS, ");
		strSql.append(" DECODE(	muc.CERTIFICATE_STATUS,'Y','AKTİF','N','PASİF','') SERTIFIKA_DURUMU ");
		strSql.append(" FROM ");
		strSql.append(" mbr_users usr, ");
		strSql.append(" members mem, ");
		strSql.append(" mbr_user_certificates muc, ");
		strSql.append(" certificates cer, ");
		strSql.append(" mbr_user_types typ, ");
		strSql.append(" mbr_user_agent_types agnt, ");
		strSql.append(" CA_CERTIFICATES cacer ");
		strSql.append(" WHERE ");
		strSql.append(" usr.MBR_ID_OID = mem.OBJID ");
		strSql.append(" AND usr.OBJID = muc.MBR_USERCODE_OID ");
		strSql.append(" AND muc.CERT_ID_OID = cer.OBJID ");
		strSql.append(" AND typ.OBJID = usr.MBR_USER_TYPE ");
		strSql.append(" AND agnt.OBJID(+) = usr.AGENT_TYPE_OID ");
		strSql.append(" AND cer.CA_CERTIFICATES_OID = CACER.OBJID ");

		if (!checkLast.equals("1"))
			strSql.append(" AND muc.CERTIFICATE_STATUS = 'Y'  ");
		else
			strSql.append(" AND muc.CERTIFICATE_STATUS != 'Y'  ");

		strSql.append(" AND usr.record_status = 'A' ");
		strSql.append(" AND mem.record_status = 'A' ");
		strSql.append(" AND muc.record_status = 'A' ");
		strSql.append(" AND cer.record_status = 'A' ");
		strSql.append(" AND typ.record_status = 'A' ");
		strSql.append(" AND CACER.record_status = 'A' ");
		strSql.append(" AND agnt.record_status(+) = 'A' ");
		if (!StringUtils.isEmpty(mbrId)) {
			strSql.append(" AND mem.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!StringUtils.isEmpty(mbrUserCode)) {
			strSql.append(" AND usr.mbr_usercode = ? ");
			spOut.put("PARAMS", index++, "-1", mbrUserCode);
		}
		if (!StringUtils.isEmpty(date1)) {
			strSql.append(" AND TRUNC(cer.VALID_FROM) >= TO_DATE(?,'YYYYMMDD')  ");
			spOut.put("PARAMS", index++, "-1", date1);

		}
		if (!StringUtils.isEmpty(date2)) {
			strSql.append(" AND TRUNC(cer.VALID_TO) <= TO_DATE(?,'YYYYMMDD')  ");
			spOut.put("PARAMS", index++, "-1", date2);
		}

		if (!StringUtils.isEmpty(islemDurumu)) {
			strSql.append(" AND USR.OP_STAT = ?  ");
			spOut.put("PARAMS", index++, "-1", islemDurumu);
		}

		if (!StringUtils.isEmpty(islemDurumuY)) {
			strSql.append(" AND USR.OP_STAT_SUB_TYPE = ?  ");
			spOut.put("PARAMS", index++, "-1", islemDurumuY);
		}
		strSql.append(" ORDER BY USR.MBR_USERCODE, cer.VALID_TO  ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}
}
