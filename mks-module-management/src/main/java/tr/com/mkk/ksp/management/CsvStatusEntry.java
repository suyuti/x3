package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSVF_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ROWS_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_OLD;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CSVF_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunctionStatus;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Management)
public class CsvStatusEntry implements ErrorConstants, KSPConstants {
	
	@SuppressWarnings("unchecked")
	public static SP processAddCsvMsgFuncStatus(SP inSP) throws KSPException {
		Session session = null;
		try {

			String csvfObjId = inSP.getAsString(PARAM_KEY_CSVF_OBJID);
			String maxRowsParamNew = inSP.getAsString(PARAM_KEY_MAX_ROWS_NEW);
			String maxRowsParamOld = inSP.getAsString(PARAM_KEY_MAX_ROWS_OLD);
			String statusNew = inSP.getAsString(PARAM_KEY_STATUS_NEW);
			String statusOld = inSP.getAsString(PARAM_KEY_STATUS_OLD);
			String msgOid = inSP.getAsString(MESSAGE_PARAM_MESSAGE_OID);

			CsvMsgFunctionStatus csvMsgFuncStatus = new CsvMsgFunctionStatus();
			session = HibernateUtil.getSession();
			StringBuilder str = new StringBuilder();
			str.append("select csvms ");
			str.append("   from CsvMsgFunctionStatus csvms ");
			str.append(" where csvms.opStat= :opStat ");
			str.append("   and csvms.opType= :opType ");
			str.append("   and csvms.csvMsgFunctionOid= :csvfObjId ");
			Query<CsvMsgFunctionStatus> query = session.createQuery(str.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, DEGISIKLIK_GIRIS);
			query.setParameter(QUERY_PARAM_OP_TYPE, NORMAL);
			query.setParameter(QUERY_PARAM_CSVF_OBJID, csvfObjId);
			
			List<CsvMsgFunctionStatus> list = query.list();
			if (!list.isEmpty()) {
				throw new KSPException(ErrorConstants.YT109_errorCode, "Daha önceden giriş yapılmış 'GR' durumunda kayıt olmamalıdır.");
			}
			else {
				csvMsgFuncStatus.setCsvMsgFunctionOid(csvfObjId);
				csvMsgFuncStatus.setMsgIdOid(msgOid);
				csvMsgFuncStatus.setOpStat(DEGISIKLIK_GIRIS);
				csvMsgFuncStatus.setOpType(NORMAL);

				if (!StringUtils.isEmpty(maxRowsParamNew))
					csvMsgFuncStatus.setNewMaxRowNumberParam(new BigDecimal(maxRowsParamNew));
				else
					csvMsgFuncStatus.setNewMaxRowNumberParam(null);

				if (!StringUtils.isEmpty(maxRowsParamOld))
					csvMsgFuncStatus.setOldMaxRowNumberParam(new BigDecimal(maxRowsParamOld));
				else
					csvMsgFuncStatus.setOldMaxRowNumberParam(null);

				csvMsgFuncStatus.setNewStatus(statusNew);
				csvMsgFuncStatus.setOldStatus(statusOld);
				session.save(csvMsgFuncStatus);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}
