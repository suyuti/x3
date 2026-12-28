package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTIVE_PASSIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSG_FUNCTION_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSG_FUNC_STATUS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_TEMPLATES_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;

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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CsvStatusApproveAU extends AuroraScreenUI {

	/**
	 * 
	 * @param inBag input: - serviceName: MKK_MANAGEMENT_CSV_STATUS_APPROVE
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_CSV_STATUS_APPROVE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_CSV_STATUS_APPROVE)
	public static CSBag processCsvStatusApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String type = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();

		try {
			Session session = HibernateUtil.getSession();

			if (type.equals(PARAM_KEY_LOAD)) {
				
				StringBuilder queryStr = new StringBuilder();
				queryStr.append("SELECT ");
				queryStr.append("   CMFS.OBJID  CSV_MSG_FUNC_STATUS_OID, ");
				queryStr.append("   CMF.OBJID  CSV_MSG_FUNCTION_OID, ");
				queryStr.append("   MSG.FUNC_DESC  CSV_MSG_FUNCTION, ");
				queryStr.append("   CT.OBJID  CSV_TEMPLATES_OID, ");
				queryStr.append("   CMFS.NEW_MAX_ROWS_PARAM MAX_ROWS_PARAM, ");
				queryStr.append("   DECODE (CMFS.NEW_STATUS , 'P', 'PASIF', 'AKTIF') ACTIVE_PASSIVE  ");
				queryStr.append("  FROM CSV_MSG_FUNC_STATUS CMFS, ");
				queryStr.append("   CSV_MSG_FUNCTIONS CMF, ");
				queryStr.append("   CSV_TEMPLATES CT, ");
				queryStr.append("   MSG_FUNCTIONS MSG ");
				queryStr.append("WHERE ");
				queryStr.append("   CMFS.CSV_MSG_FUNCTION_OID = CMF.OBJID ");
				queryStr.append("   AND CT.CSV_MSG_FUNCTION_OID = CMF.OBJID  ");
				queryStr.append("   AND CMF.MSG_FUNCTION_OID  = MSG.OBJID  ");
				queryStr.append("   AND CMFS.OP_STAT = 'GR' ");
				queryStr.append("   AND CMFS.OP_TYPE = 'A' ");
				queryStr.append("   AND CMFS .RECORD_STATUS = 'A' ");
				queryStr.append("   AND CMF.RECORD_STATUS = 'A' ");
				queryStr.append("   AND CT.RECORD_STATUS ='A' ");

				Query<Object[]> query = session.createSQLQuery(queryStr.toString());

				List<Object[]> list = query.list();
				Object[] row;
				for (int i = 0; i < list.size(); i++) {
					row = list.get(i);
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_MSG_FUNC_STATUS_OID, Tools.defaultEmptyIfNull(row[0]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_MSG_FUNCTION_OID,    Tools.defaultEmptyIfNull(row[1]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_MSG_FUNCTION_TITLE,  Tools.defaultEmptyIfNull(row[2]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_TEMPLATES_OID,       Tools.defaultEmptyIfNull(row[3]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_MAX_ROWS_PARAM,          Tools.defaultEmptyIfNull(row[4]));
					outBag.put(PARAM_KEY_CSV_LIST, i, PARAM_KEY_ACTIVE_PASSIVE,          Tools.defaultEmptyIfNull(row[5]));
				}
			}
			else if (type.equals("ADD_DEL_OPERATION")) {
				SP spIn = new SP();
				spIn.impose(inBag.expose());
				SP spout = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.CSV_MSG_FUNC_STATUS_APPROVE);
				spIn.putAll(spout);
			 
				boolean isProcess = false;
				for (int i = 0; i < inBag.getSize(PARAM_KEY_CSV_LIST); ++i) {

					if (Integer.parseInt(inBag.get(PARAM_KEY_CSV_LIST, i, PARAM_KEY_SELECTED).toString()) == 1
					        && StringUtils.isNotEmpty(inBag.get(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_MSG_FUNC_STATUS_OID).toString())) {
						isProcess = true;
						spIn.setServiceName(MksServiceEnum.MANAGEMENT_UPDATE_CSV_MSG_FUNC_STATUS);
						spIn.put(PARAM_KEY_CSV_MSG_FUNC_STATUS_OID, String.valueOf(inBag.get(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_MSG_FUNC_STATUS_OID)));
						spIn.put(PARAM_KEY_CSV_MSG_FUNCTION_OID,    String.valueOf(inBag.get(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_MSG_FUNCTION_OID)));
						spIn.put(PARAM_KEY_CSV_TEMPLATES_OID,       String.valueOf(inBag.get(PARAM_KEY_CSV_LIST, i, PARAM_KEY_CSV_TEMPLATES_OID)));
						spIn.put(PARAM_KEY_MAX_ROWS_PARAM,          String.valueOf(inBag.get(PARAM_KEY_CSV_LIST, i, PARAM_KEY_MAX_ROWS_PARAM)));
						spIn.put(PARAM_KEY_ACTIVE_PASSIVE,          String.valueOf(inBag.get(PARAM_KEY_CSV_LIST, i, PARAM_KEY_ACTIVE_PASSIVE)));
						ServiceExecuter.execute(spIn);
					}
				}			
				if (isProcess) {
					createScreenMessage(outBag, KSPConstants.PROCESS_SUCCESS_MSG);
				}else {
					createScreenMessage(outBag, KSPConstants.PROCESS_NOT_FIND);
				}	
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);		
		}
		return outBag;
	}
}
