
package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_REQUEST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_REQUEST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_CODE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP416 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder strSql = new StringBuilder();
		int index = 0;
		SP spOut = new SP();

		String startRequestDate = bagIn.get(PARAM_KEY_START_REQUEST_DATE).toString();
		String endRequestDate = bagIn.get(PARAM_KEY_END_REQUEST_DATE).toString();
		String memberCode = bagIn.get(PARAM_KEY_MEMBER_CODE).toString();
		String accNo = bagIn.get(PARAM_KEY_ACC_NO).toString();
		String secType = bagIn.get(PARAM_KEY_SEC_TYPE).toString();
		String isin = bagIn.get(PARAM_KEY_ISIN).toString();
		String orderNo = bagIn.get(PARAM_KEY_ORDER_NO).toString();
		String statusCode = bagIn.get(PARAM_KEY_STATUS_CODE).toString();

		strSql.append(" /* RP416 Kıymet Raporu */ ");
		strSql.append("SELECT ET.REQUEST_DATE TALEP_TARIHI, ");
		strSql.append("       ET.ORDER_ID SIPARIS_NO, ");
		strSql.append("       MBR.MBR_ID UYE_KODU, ");
		strSql.append("       AIM.MBR_ACC_NO HESAP_NO, ");
		strSql.append("       ST.SEC_TYPE_DESC KIYMET_TIPI, ");
		strSql.append("       M.MIC MIC, ");
		strSql.append("       I.ISIN ISIN, ");
		strSql.append("       SAD.ADD_DEF_CODE EK_TANIM, ");
		strSql.append("       ET.REQUEST_AMOUNT SERIFIKA_ADEDI, ");
		strSql.append("       ET.FIRST_NAME AD, ");
		strSql.append("       ET.LAST_NAME SOYAD, ");
		strSql.append("       ET.TITLE UNVAN, ");
		strSql.append("       ET.ID_NO TCKN_YKN_VKN_KIMLIKSERINO, ");
		strSql.append("       DECODE(ET.DELIVERY_METHOD, 'D', 'Darphaneden Teslim', 'A', 'PTT Şube Teslim') FIZIKI_TESLIMAT_YONTEMI, ");
		strSql.append("       ET.COMMENTARY ACIKLAMA, ");
		strSql.append(
		        "       DECODE(ET.OP_STAT, 'GR', 'Giriş', 'ON', 'Onay', 'IG', 'İptal Giriş', 'IO', 'İptal Onay', 'OK', 'Darphane Teslim', 'PI', 'Periyodik İptal', 'IP', 'İptal', 'MI', 'MKK İptal', 'BY', 'Bakiye Yetersiz') DURUM_KODU ");
		strSql.append("  FROM EMTIA_TRANSFORMS ET, ");
		strSql.append("       MEMBERS MBR, ");
		strSql.append("       ACCS_IN_MBRS AIM, ");
		strSql.append("       MICS M, ");
		strSql.append("       ISINS I, ");
		strSql.append("       ISINS_MICS IM, ");
		strSql.append("       SEC_TYPES ST, ");
		strSql.append("       SEC_ADDITIONAL_DEFS SAD ");
		strSql.append(" WHERE ET.MBR_ID_OID = MBR.OBJID ");
		strSql.append("   AND ET.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		strSql.append("   AND IM.MIC_OID = M.OBJID ");
		strSql.append("   AND ET.ISIN_MIC_OID = IM.OBJID ");
		strSql.append("   AND IM.ISIN_OID = I.OBJID ");
		strSql.append("   AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
		strSql.append("   AND ET.ADD_DEF_CODE_OID = SAD.OBJID ");
		strSql.append("   AND ET.RECORD_STATUS = 'A' ");
		strSql.append("   AND MBR.RECORD_STATUS = 'A' ");
		strSql.append("   AND AIM.RECORD_STATUS = 'A' ");
		strSql.append("   AND M.RECORD_STATUS = 'A' ");
		strSql.append("   AND I.RECORD_STATUS = 'A' ");
		strSql.append("   AND IM.RECORD_STATUS = 'A' ");

		if (StringUtils.isBlank(startRequestDate) && StringUtils.isNotBlank(endRequestDate)) {
			throw new KSPException(ErrorConstants.US211_errorCode, "Bitiş tarihi girilmiş ise başlangıç tarihi girilmelidir.");
		}
		else if (StringUtils.isBlank(endRequestDate) && StringUtils.isNotBlank(startRequestDate)) {
			strSql.append("AND TRUNC(ET.REQUEST_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", startRequestDate);
		}

		if (StringUtils.isNotBlank(startRequestDate) && StringUtils.isNotBlank(endRequestDate)) {

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(startRequestDate), new MKKDateTime(endRequestDate)))
				throw new KSPException(ErrorConstants.US62_errorCode, "Bitiş tarihi, başlangıç tarihinden büyük olmalıdır.");

			if (MKKDateTimeUtil.isEqualsDate(new MKKDateTime(startRequestDate), new MKKDateTime(endRequestDate))) {
				strSql.append("AND TRUNC(ET.REQUEST_DATE) = TO_DATE(?,'YYYYMMDD') ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", startRequestDate);
			}
			else {
				strSql.append(" AND TRUNC(ET.REQUEST_DATE) BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", startRequestDate);
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", endRequestDate);
			}
		}

		if (StringUtils.isNotEmpty(memberCode)) {
			strSql.append(" AND MBR.MBR_ID = ? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", memberCode);
		}

		if (StringUtils.isNotEmpty(accNo)) {
			strSql.append(" AND AIM.MBR_ACC_NO = ? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", accNo);
		}
		if (StringUtils.isNotEmpty(isin)) {
			strSql.append(" AND I.ISIN = ? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", isin);
		}
		if (StringUtils.isNotEmpty(statusCode)) {
			strSql.append(" AND ET.OP_STAT = ? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", statusCode);
		}

		if (StringUtils.isNotEmpty(orderNo)) {
			strSql.append(" AND ET.ORDER_ID = ? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", orderNo);
		}

		if (StringUtils.isNotEmpty(secType)) {
			strSql.append(" AND I.DET_CLASS_CODE = ? ");
			spOut.put(PARAM_KEY_PARAMS, index, "-1", secType);
		}
		strSql.append(" ORDER BY TALEP_TARIHI,UYE_KODU,HESAP_NO,ISIN,SIPARIS_NO ");
		
		spOut.put(PARAM_KEY_SQL_STR, strSql.toString());

		return spOut;
	}
}
