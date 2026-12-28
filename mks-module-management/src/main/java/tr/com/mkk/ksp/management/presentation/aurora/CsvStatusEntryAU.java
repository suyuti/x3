package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSVF_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSVT_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FUNC_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_OLD;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.management.CsvStatusEntry;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CsvStatusEntryAU extends AuroraScreenUI implements KSPConstants {

	/**
	 * 
	 * @param inBag input: - serviceName: MKK_MANAGEMENT_CSV_STATUS_ENTRY
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_CSV_STATUS_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MKK_MANAGEMENT_CSV_STATUS_ENTRY)
	public static CSBag processCsvStatusEntry(CSBag inBag) throws CSException {
	
		CSBag outBag = new CSBag();
		String type = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
		try {
			Session session  = HibernateUtil.getSession();

			if (type.equals(PARAM_KEY_LOAD)) {

				StringBuilder queryStr = new StringBuilder();
				queryStr.append("SELECT ");
				queryStr.append("   MSG.OBJID MSG_OBJID, ");
				queryStr.append("   CSVF.OBJID CSVF_OBJID, ");
				queryStr.append("   CSVT.OBJID CSVT_OBJID, ");
				queryStr.append("   MT.MSG_TYPE MSG_TYPE, ");
				queryStr.append("   MSG.FUNC_DESC FUNC_DESC, ");
				queryStr.append("   CSVT.MAX_ROWS_PARAM MAX_ROWS_PARAM, ");
				queryStr.append("   DECODE(CSVF.STATUS, 'P', 'PASIF', 'AKTIF') STATUS ");
				queryStr.append("FROM ");
				queryStr.append("   CSV_MSG_FUNCTIONS CSVF, ");
				queryStr.append("   CSV_TEMPLATES CSVT, ");
				queryStr.append("   MSG_FUNCTIONS MSG, ");
				queryStr.append("   MSG_TYPES MT ");
				queryStr.append("WHERE ");
				queryStr.append("   CSVF.OBJID = CSVT.CSV_MSG_FUNCTION_OID ");
				queryStr.append("   AND CSVF.MSG_FUNCTION_OID = MSG.OBJID ");
				queryStr.append("   AND MSG.MSG_TYPE_OID = MT.OBJID ");
				queryStr.append("   AND CSVT.RECORD_STATUS = 'A' ");
				queryStr.append("   AND CSVF.RECORD_STATUS = 'A' ");
				queryStr.append("   AND MSG.RECORD_STATUS = 'A' ");
				queryStr.append("   AND MT.RECORD_STATUS = 'A' ");
				queryStr.append("ORDER BY ");
				queryStr.append("  MSG.FUNC_DESC ASC ");

				Query<Object[]> query = session.createSQLQuery(queryStr.toString());

				List<Object[]> list = query.list();
				Object[] row;
				for (int i = 0; i < list.size(); i++) {
					row = list.get(i);
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_MSG_OBJID,      Tools.defaultEmptyIfNull(row[0]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSVF_OBJID,     Tools.defaultEmptyIfNull(row[1]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSVT_OBJID,     Tools.defaultEmptyIfNull(row[2]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_MSG_TYPE,       Tools.defaultEmptyIfNull(row[3]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_FUNC_DESC,      Tools.defaultEmptyIfNull(row[4]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_MAX_ROWS_PARAM, Tools.defaultEmptyIfNull(row[5]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_STATUS,         Tools.defaultEmptyIfNull(row[6]));
				}
			}
			else if (type.equals(PARAM_KEY_SAVE)) {

				SP spIn = new SP();
				spIn.impose(inBag.expose());
				SP spout = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.CSV_MSG_FUNC_STATUS_ENTRY);
				spIn.putAll(spout);

				String statusOld = spIn.getAsString(PARAM_KEY_STATUS_OLD);
				String statusNew = spIn.getAsString(PARAM_KEY_STATUS_NEW);
				statusNew = statusNew.equals(EBML_TRUE) ? ACTIVE : PASSIVE;
				statusOld = statusOld.equals(PURPOSE_AKTIF) ? ACTIVE : PASSIVE;
				spIn.put(PARAM_KEY_STATUS_OLD, statusOld);
				spIn.put(PARAM_KEY_STATUS_NEW, statusNew);

				if (!StringUtils.equals(spIn.getAsString(PARAM_KEY_MAX_ROWS_OLD), spIn.getAsString(PARAM_KEY_MAX_ROWS_NEW)) || !StringUtils.equals(statusOld, statusNew)) {
					CsvStatusEntry.processAddCsvMsgFuncStatus(spIn);
					createScreenMessage(outBag, "CSV Fonksiyon Durum Onay ekranına düşmüştür.");
				}
				else
					ExceptionHandler.throwCSException("Secilen Mesaj Fonksiyonunda Değişiklik Yoktur.");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return outBag;
	}
}
