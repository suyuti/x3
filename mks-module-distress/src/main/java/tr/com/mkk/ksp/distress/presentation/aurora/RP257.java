/*
 * Created on 23.Haz.2006
 *
 */
package tr.com.mkk.ksp.distress.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP257 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder sqlBuffer = new StringBuilder();
		SP spOut = new SP();
		int paramIndex = 0;

		sqlBuffer.append(" SELECT /*RP257*/TO_CHAR (DAC.OP_DATE, 'dd/MM/YYYY') HAREKETSIZLESTIRME_TARIHI, ");
		sqlBuffer.append(" MU.MBR_USERCODE ISLEMI_YAPAN, ");
		sqlBuffer.append(" DECODE (DAC.OP_TYPE, ");
		sqlBuffer.append(" 'A', 'HACİZ', ");
		sqlBuffer.append(" 'P', 'İHTİYATİ TEDBİR(Kıymete Tedbir)', ");
		sqlBuffer.append(" 'H', 'İHTİYATİ TEDBİR(Hesaba Tedbir)', ");
		sqlBuffer.append(" 'C', 'İHTİYATİ HACİZ' ");
		sqlBuffer.append(" ) KARAR, ");
		sqlBuffer.append(" DAC.FILE_NO DOSYA_NO, DAC.SENDER BILDIREN_KURUM, ");
		sqlBuffer.append(" DAC.AMOUNT BORC_TUTARI, MBR.MBR_ID UYE, AIM.MBR_ACC_NO HESAP_NO, ");
		sqlBuffer.append(" INV.REGISTRY_NO SICIL, ");
		sqlBuffer.append(" INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' ");
		sqlBuffer.append(" || INV.TITLE AD_SOYAD_UNVAN, ");
		sqlBuffer.append(" INV.MERNIS MERNIS, ");
		sqlBuffer.append(" INV.TAX_NO TAX_NO, ");
		sqlBuffer.append(" DECODE (ACC.ACC_BANNED_STAT, ");
		sqlBuffer.append(" 'N', 'Normal İşlem Yapabilir', ");
		sqlBuffer.append(" 'M', 'MKK´da Geçici İşlem Yapamaz', ");
		sqlBuffer.append(" 'I', 'İflas', ");
		sqlBuffer.append(" 'Y', 'İşlem Yasaklı', ");
		sqlBuffer.append(" 'T', 'Tasfiye', ");
		sqlBuffer.append(" 'K', 'Kimliksiz' ");
		sqlBuffer.append(" ) HESAP_YASAKLILIK_DURUMU ");
		sqlBuffer.append(" FROM DORMANT_ACCOUNTS DAC, ");
		sqlBuffer.append(" ACCOUNTS ACC, ");
		sqlBuffer.append(" MESSAGES MSG, ");
		sqlBuffer.append(" MBR_USERS MU, ");
		sqlBuffer.append(" MEMBERS MBR, ");
		sqlBuffer.append(" ACCS_IN_MBRS AIM, ");
		sqlBuffer.append(" INVESTORS INV ");
		sqlBuffer.append(" WHERE DAC.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND ACC.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND MSG.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND MU.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND MBR.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND AIM.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND INV.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND DAC.CSD_ACC_ID_OID = ACC.OBJID ");
		sqlBuffer.append(" AND DAC.MSG_ID_OID = MSG.OBJID ");
		sqlBuffer.append(" AND MSG.SDR_USERCODE_OID = MU.OBJID ");
		sqlBuffer.append(" AND DAC.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		sqlBuffer.append(" AND AIM.MBR_ID_OID = MBR.OBJID ");
		sqlBuffer.append(" AND DAC.REGISTRY_NO_OID = INV.OBJID ");

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlBuffer.append("AND TRUNC(DAC.OP_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("TARIH1").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlBuffer.append("AND TRUNC(DAC.OP_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("TARIH2").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("KARAR") && !bagIn.get("KARAR").toString().equals("")) {
			sqlBuffer.append("AND DAC.OP_TYPE = ? ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("KARAR").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("DOSYA_NO") && !bagIn.get("DOSYA_NO").toString().equals("")) {
			sqlBuffer.append("AND DAC.FILE_NO = ? ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("DOSYA_NO").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("BILDIREN_KURUM") && !bagIn.get("BILDIREN_KURUM").toString().equals("")) {
			sqlBuffer.append("AND DAC.SENDER = ? ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("BILDIREN_KURUM").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlBuffer.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("UYE").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("HESAP_NO") && !bagIn.get("HESAP_NO").toString().equals("")) {
			sqlBuffer.append("AND AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("HESAP_NO").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("SICIL") && !bagIn.get("SICIL").toString().equals("")) {
			sqlBuffer.append("AND INV.REGISTRY_NO = ? ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("SICIL").toString());
			paramIndex++;
		}

		if (bagIn.existsBagKey("HESAP_YASAKLILIK_DURUMU") && !bagIn.get("HESAP_YASAKLILIK_DURUMU").toString().equals("")) {
			sqlBuffer.append("AND ACC.ACC_BANNED_STAT = ? ");
			spOut.put("PARAMS", paramIndex, "-1", bagIn.get("HESAP_YASAKLILIK_DURUMU").toString());
			paramIndex++;
		}

		spOut.put("SQL_STR", sqlBuffer.toString());
		return spOut;
	}

}
