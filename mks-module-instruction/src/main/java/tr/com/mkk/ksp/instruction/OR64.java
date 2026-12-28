package tr.com.mkk.ksp.instruction;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class OR64 {

	@MksService(serviceName = MksServiceEnum.MKK_INST_TIME_RESTRICTED_BATCH)
	public static SP processBatch(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String today = new MKKDateTime(true).toDateString();
			boolean isSettlementDefined = SettlementCalendarUtil.isSettlementDateDefined(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);

			if (!isSettlementDefined) {
				spOut.put("RUN_DESC", "Çalışma zamanı (" + new MKKDateTime(today).toDateString("/") + ") nakit piyasası tarihi olmadığı için görev çalıştırılmadı! ");
				return spOut;
			}

			String[] instCodeList = CacheUtil.getGeneralParamValue("TIME_RESTRICTED_INST_CODES", "").trim().split(",");

			if (isSettlementDefined) {
				Query<?> query = null;
				if (isSettlementDefined) {
					if (spin.existsAndNotEmpty("AP_FLAG") && StringUtils.equals(spin.getAsString("AP_FLAG"), KSPConstants.ACTIVE)) {
						query = session.createSQLQuery(
								"UPDATE INSTRUCTIONS SET INST_STAT = :stat, PROCESS_PACKAGE_OID = null WHERE INST_STAT =:statPasif and VL_END_DATE >= trunc(sysdate) AND INST_CODE_OID  in ( SELECT objid FROM INST_CODES WHERE INST_CODE in (:instCodeList) AND RECORD_STATUS = 'A') and RECORD_STATUS = 'A'");
						query.setParameter("stat", KSPConstants.BEKLEYEN);
						query.setParameter("statPasif", InstructionConstants.TALIMAT_PASIF);
						query.setParameterList("instCodeList", instCodeList);
					}

					else {
						query = session.createSQLQuery(
								"UPDATE INSTRUCTIONS SET INST_STAT = :stat WHERE INST_STAT in ('BB','BH','BK') and VL_END_DATE >= trunc(sysdate)  AND INST_CODE_OID  in ( SELECT objid FROM INST_CODES WHERE INST_CODE in (:instCodeList) AND RECORD_STATUS = 'A') and RECORD_STATUS = 'A'");
						query.setParameter("stat", InstructionConstants.TALIMAT_PASIF);
						query.setParameterList("instCodeList", instCodeList);
					}
				}

				int result = 0;
				for (int tryCount = 0; tryCount < 10; tryCount++) {
					Exception ex = null;
					try {
						query.setTimeout(60);
						result = query.executeUpdate();
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "OR64 update failed. try: " + (tryCount + 1), e);
						ex = e;
					}
					if (result == 0 || ex != null) {
						ex = null;
						Thread.sleep(1000);
						continue;
					}
					else {
						MkkLogger.log(MkkLevel.INFO, "OR64 update success. Total: " + result);
						break;
					}
				}

			}

			String time = new MKKDateTime(false).toTimeString();

			spin.put(KSPConstants.JOB_QUERY_SIZE, 1);

			spOut.put("RUN_DESC", "Görev başarıyla sonuçlandı! Bitiş zamanı: " + time);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

}
