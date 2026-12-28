package tr.com.mkk.ksp.notification.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * 
 * @author memek
 *
 */
public class RP412 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {
		SP spOut = new SP();

		String mernis = inBag.get("MERNIS").toString();
		String registryNo = inBag.get("REGISTRY_NO").toString();
		String startDate = inBag.get("START_DATE").toString();
		String endDate = inBag.get("END_DATE").toString();

		if (StringUtils.isBlank(mernis) && StringUtils.isBlank(registryNo) && StringUtils.isBlank(startDate) && StringUtils.isBlank(endDate))
			ExceptionHandler.throwCSException("Sicil No, TCKN veya Tarih kriterlerinden biri dolu olmalıdır");

		if (StringUtils.isNotBlank(mernis) && StringUtils.isNotBlank(registryNo))
			ExceptionHandler.throwCSException("Sicil No veya TCKN kriterlerinden sadece biri dolu olmalıdır");

		if (StringUtils.isNotBlank(startDate) && StringUtils.isBlank(endDate))
			ExceptionHandler.throwCSException("Başlangıç Tarihi alanı girildiyse Bitiş Tarihi zorunludur");

		if (StringUtils.isBlank(startDate) && StringUtils.isNotBlank(endDate))
			ExceptionHandler.throwCSException("Bitiş Tarihi alanı girildiyse Başlangıç Tarihi zorunludur");

		if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)
		        && MKKDateTimeUtil.isAfterDate(new MKKDateTime(startDate), new MKKDateTime(endDate)))
			ExceptionHandler.throwCSException("Başlangıç Tarihi, Bitiş Tarihinden küçük olmalıdır.");

		int paramIndex = 0;
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("/* RP412 - Yatırımcı Login Raporu */");
		queryBuilder.append("SELECT I.REGISTRY_NO REGISTRY_NO, ");
		queryBuilder.append("       L.MERNIS IDENTITY_NO, ");
		queryBuilder.append("       DECODE(MC.CHANNEL_NAME, 'EYAT', L.EYAT_CHANNEL, MC.CHANNEL_NAME) CHANNEL, ");
		queryBuilder.append("       TO_CHAR(L.LOGIN_DATE,'DD.MM.YYYY') LOGIN_DATE, ");
		queryBuilder.append("       TO_CHAR(L.LOGIN_DATE,'HH24:MI:SS') LOGIN_TIME, ");
		queryBuilder.append("       DECODE(L.KFS_LOGIN, '1','KFS', '0', DECODE(L.EDEVLET_LOGIN, '1', 'e-Devlet', '0','MKK Şifre')) LOGIN_TYPE, ");
		queryBuilder.append("       DECODE(L.LOGIN_STATUS, 'S','Başarılı', 'F', 'Hatalı', 'B', 'Bloke', 'I', 'Geçersiz Yatırımcı', '') LOGIN_STATUS, ");
		queryBuilder.append("       L.FAILED_LOGIN_TRIAL FAILED_LOGIN_COUNT, ");
		queryBuilder.append("       L.LOGIN_IP LOGIN_IP ");
		queryBuilder.append("  FROM INVESTOR_LOGIN_LOGS L, INVESTORS I, MESSAGES M, MESSAGE_CHANNELS MC	");
		queryBuilder.append(" WHERE L.MSG_ID_OID = M.OBJID ");
		queryBuilder.append("   AND M.MSG_CHANNEL = MC.OBJID ");
		queryBuilder.append("   AND I.OBJID (+) = L.REGISTRY_NO_OID	");
		queryBuilder.append("   AND L.RECORD_STATUS  	= 'A' ");
		queryBuilder.append("   AND I.RECORD_STATUS (+) = 'A' ");
		queryBuilder.append("   AND M.RECORD_STATUS  	= 'A' ");
		queryBuilder.append("   AND MC.RECORD_STATUS	= 'A' ");

		if (StringUtils.isNotBlank(startDate)) {
			queryBuilder.append(" AND TRUNC(L.LOGIN_DATE) BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD')");
			spOut.put("PARAMS", paramIndex++, "-1", startDate);
			spOut.put("PARAMS", paramIndex++, "-1", endDate);
		}

		if (StringUtils.isNotBlank(registryNo)) {
			queryBuilder.append(" AND I.REGISTRY_NO = ? ");
			spOut.put("PARAMS", paramIndex++, "-1", registryNo);
		}

		if (StringUtils.isNotBlank(mernis)) {
			queryBuilder.append(" AND L.MERNIS = ? ");
			spOut.put("PARAMS", paramIndex++, "-1", mernis);
		}

		queryBuilder.append("ORDER BY L.LOGIN_DATE DESC");

		spOut.put("SQL_STR", queryBuilder.toString());
		return spOut;
	}
}