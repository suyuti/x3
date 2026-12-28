package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RUNDATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_BATCH_NAME;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_BATCH_PARAM_KEY;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_BATCH_PARAM_LIST;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_BATCH_PARAM_VALUE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_BATCH_RUN_DETAIL_LIST;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_COUNT;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_QUERY_BATCH_RESULT_INFO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_RESULT;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_RUN_END_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_RUN_START_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_STATUS;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

@Component(name = MksComponent.Management)
public class QueryBatchResult {

	private QueryBatchResult() {}

	@SuppressWarnings("unchecked")
	public static SP getQueryBatchResults(String duration) throws KSPException {

		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select br.batchDef.batchName, br.runDate, br.endDate, br.description, br.parameters, br.objid");
			queryBuilder.append("  from BatchRun br");
			queryBuilder.append(" where br.runDate >= :runDate");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_RUNDATE, MKKDateTimeUtil.addMinutes(-(Integer.parseInt(duration))).getDateTime());

			List<Object[]> batchResultsList = query.list();

			int index = 0;
			for (Object[] batchResult : batchResultsList) {
				String batchName = String.valueOf(batchResult[0]);
				Date runStartDate = (Date) batchResult[1];
				Date runEndDate = (Date) batchResult[2];
				String description = String.valueOf(batchResult[3]);
				String batchRunOid = String.valueOf(batchResult[5]);

				spOut.putTableCell(SERVICE_PARAM_QUERY_BATCH_RESULT_INFO, index, SERVICE_PARAM_BATCH_NAME, batchName);
				spOut.putTableCell(SERVICE_PARAM_QUERY_BATCH_RESULT_INFO, index, SERVICE_PARAM_RUN_START_DATE, MKKDateTimeUtil.formatAsTuribDateTime(runStartDate));
				spOut.putTableCell(SERVICE_PARAM_QUERY_BATCH_RESULT_INFO, index, SERVICE_PARAM_RUN_END_DATE, MKKDateTimeUtil.formatAsTuribDateTime(runEndDate));
				spOut.putTableCell(SERVICE_PARAM_QUERY_BATCH_RESULT_INFO, index, SERVICE_PARAM_RESULT, description);

				String parameters = Tools.defaultEmptyIfNull(batchResult[4]);
				if (StringUtils.isNotBlank(parameters)) {
					SP parametersSP = new SP();
					parametersSP.convertXmlToSP(fixSpTagErrors(parameters));
					if (parametersSP.getSize(PARAM_KEY_BATCH_PARAMS) > 0) {
						addBatchRunDetailsParameters(parametersSP, spOut, index);
					}
				}

				addBatchRunDetailStatusAndCountParams(batchRunOid, spOut, index);

				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	private static void addBatchRunDetailsParameters(SP parametersSp, SP spIn, int externalIndex) throws KSPException {
		try {
			int index = 0;
			SP spOut = new SP();

			for (int i = 0; i < parametersSp.getSize(PARAM_KEY_BATCH_PARAMS); i++) {
				if (parametersSp.existsAndNotBlank(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_KEY) && parametersSp.existsAndNotBlank(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_VALUE)) {
					spOut.putTableCell(SERVICE_PARAM_BATCH_PARAM_LIST, index, SERVICE_PARAM_BATCH_PARAM_KEY, parametersSp.getAsString(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_KEY));
					spOut.putTableCell(SERVICE_PARAM_BATCH_PARAM_LIST, index, SERVICE_PARAM_BATCH_PARAM_VALUE, parametersSp.getAsString(PARAM_KEY_BATCH_PARAMS, i, PARAM_KEY_VALUE));
					index++;
				}
			}
			spIn.putTableCell(SERVICE_PARAM_QUERY_BATCH_RESULT_INFO, externalIndex, spOut);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static void addBatchRunDetailStatusAndCountParams(String batchRunOid, SP spIn, int externalIndex) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(KSPConstants.QuartzDS);

			String queryStr = "select brd.status, count(*) from BatchRunDetail brd where brd.batchRun.objid=:objid group by brd.status";
			Query<Object[]> query = session.createQuery(queryStr);
			query.setParameter(QUERY_PARAM_OBJID, batchRunOid);
			List<Object[]> list = query.list();

			int index = 0;
			SP spOut = new SP();

			for (Object[] resultInfo : list) {

				String status = String.valueOf(resultInfo[0]);
				String count = String.valueOf(resultInfo[1]);

				spOut.putTableCell(SERVICE_PARAM_BATCH_RUN_DETAIL_LIST, index, SERVICE_PARAM_STATUS, status);
				spOut.putTableCell(SERVICE_PARAM_BATCH_RUN_DETAIL_LIST, index, SERVICE_PARAM_COUNT, count);

				index++;
			}

			spIn.putTableCell(SERVICE_PARAM_QUERY_BATCH_RESULT_INFO, externalIndex, spOut);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static String fixSpTagErrors(String spStr) throws KSPException {
		try {
			spStr = StringUtils.replace(spStr, "<0>", "<OBJID>");
			spStr = StringUtils.replace(spStr, "</0>", "</OBJID>");
			spStr = StringUtils.replace(spStr, "<1>", "<KEY>");
			spStr = StringUtils.replace(spStr, "</1>", "</KEY>");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spStr;
	}

}
