package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP273 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String mbrId = bagIn.get("VAR_MBR").toString();
		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlBuffer = new StringBuilder();
		sqlBuffer.append(" SELECT ISN.ISIN ISIN, ISN.ISIN_DESC ISIN_DESC, SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlBuffer.append(" DUE.NOMINEE_BEARER NAMA_HAMILINE, ");
		sqlBuffer.append(" DUE.DIVIDENT_COUPONNO TEMETTU_KUPON_NO, ");
		sqlBuffer.append(" DUE.PREEMPTIVE_COUPONNO YENI_PAY_ALMA, ");
		sqlBuffer.append(" DECODE (DUE.DESTRUCTION_STAT, ");
		sqlBuffer.append(" 'Y', 'MKK - İmha', ");
		sqlBuffer.append(" 'N', 'HAYIR', ");
		sqlBuffer.append(" 'U', 'BİLİNMİYOR' ");
		sqlBuffer.append(" ) IMHA_DURUMU, ");
		sqlBuffer.append(" DECODE (DUE.DEMATERIALIZATION_STAT, ");
		sqlBuffer.append(" 'Y', 'EVET', ");
		sqlBuffer.append(" 'N', 'HAYIR', ");
		sqlBuffer.append(" 'U', 'BİLİNMİYOR' ");
		sqlBuffer.append(" ) KAYDILESME_DURUMU, ");
		sqlBuffer.append(" DECODE (DUE.CANCEL_STAT, ");
		sqlBuffer.append(" 'P', 'İPTAL SPK 2012 1188 10022', ");
		sqlBuffer.append(" 'C', 'İPTAL SPK 2006 151 9219', ");
		sqlBuffer.append(" 'U', 'BİLİNMİYOR' ");
		sqlBuffer.append(" ) IPTAL_DURUMU, ");
		sqlBuffer.append(" DECODE (DUE.CMB_REC_STAT, ");
		sqlBuffer.append(" 'Y', 'EVET', ");
		sqlBuffer.append(" 'N', 'HAYIR', ");
		sqlBuffer.append(" 'U', 'BİLİNMİYOR' ");
		sqlBuffer.append(" ) SPK_KAYIT_DURUMU, ");
		sqlBuffer.append(" DECODE (DUE.OP_STAT, ");
		sqlBuffer.append(" 'ON', 'Onay', ");
		sqlBuffer.append(" 'IP', 'İptal', ");
		sqlBuffer.append(" 'DZ', 'Düzeltme' ");
		sqlBuffer.append(" ) KAYIT_DURUMU, ");
		sqlBuffer.append(" MU.MBR_USERCODE ISLEMI_YAPAN, ");
		sqlBuffer.append(" TO_CHAR (DUE.ENTRY_DATE, 'DD/MM/YYYY HH24:MI:SS') ISLEM_TARIHI, ");
		sqlBuffer.append(" DUE.REF_NO REF_NO, ");
		sqlBuffer.append(" MU1.MBR_USERCODE ISLEMI_ONAYLAYAN, ");
		sqlBuffer.append(" TO_CHAR (DUE.LOG_DATE, 'DD/MM/YYYY HH24:MI:SS') ISLEM_ONAY_TARIHI ");
		sqlBuffer.append(" FROM DENOM_UPDATE_ENTRIES DUE, ");
		sqlBuffer.append(" ISINS ISN, ");
		sqlBuffer.append(" SEC_ADDITIONAL_DEFS SAD, ");
		sqlBuffer.append(" MBR_USERS MU, ");
		sqlBuffer.append(" MBR_USERS MU1 ");

		if (!mbrId.equals("")) {
			sqlBuffer.append(" ,MEMBERS mbr ");
		}

		sqlBuffer.append(" WHERE DUE.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND ISN.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND SAD.RECORD_STATUS(+) = 'A' ");
		sqlBuffer.append(" AND MU.RECORD_STATUS = 'A' ");
		sqlBuffer.append(" AND DUE.ISIN_OID = ISN.OBJID ");
		sqlBuffer.append(" AND DUE.ADD_DEF_CODE_OID = SAD.OBJID(+) ");
		sqlBuffer.append(" AND DUE.USERCODE_OID = MU.OBJID ");
		sqlBuffer.append(" AND DUE.APPROVE_USERCODE_OID = MU1.OBJID(+) ");
		sqlBuffer.append(" AND DUE.OP_STAT <> 'GR' ");

		if (!mbrId.equals("")) {
			sqlBuffer.append(" AND MBR.RECORD_STATUS='A' ");
			sqlBuffer.append(" AND ISN.MBR_ID_OID=MBR.OBJID ");
			sqlBuffer.append(" AND MBR.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", mbrId);
			index++;
		}

		if (bagIn.existsBagKey("ISIN1") && !bagIn.get("ISIN1").toString().equals("")) {
			sqlBuffer.append(" AND ISN.ISIN >= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN1").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN2") && !bagIn.get("ISIN2").toString().equals("")) {
			sqlBuffer.append(" AND ISN.ISIN <= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN2").toString());
			index++;
		}

		if (bagIn.existsBagKey("EK_TANIM") && !bagIn.get("EK_TANIM").toString().equals("")) {
			sqlBuffer.append(" AND SAD.ADD_DEF_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("EK_TANIM").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlBuffer.append(" AND DUE.LOG_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlBuffer.append(" AND DUE.LOG_DATE <= TO_DATE(?, 'YYYYMMDD') + .99999 ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}

		sqlBuffer.append(" ORDER BY ISN.ISIN, DUE.REF_NO, DUE.LOG_DATE ASC ");

		sqlSp.put("SQL_STR", sqlBuffer.toString());
		return sqlSp;
	}

}
