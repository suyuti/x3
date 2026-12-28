package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.QueryDef;

public class QueryDefOnayIptalAU extends AuroraScreenUI {

	// MKK_MANAGEMENT_GET_QUERY_DEF_LIST
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_DEF_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_QUERY_DEF_LIST)
	public static CSBag getQueryDefList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String purpose = inBag.get("PURPOSE").toString();
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select qd from QueryDef qd " +
			        "where qd.sqlStat = 'A' ";
			if (purpose.equals("ONAY"))
				sql += "and qd.opStat in ('GR', 'GN') ";
			else if (purpose.equals("IPTAL"))
				sql += "and qd.opStat in ('GR', 'GN', 'ON') ";

			if (inBag.existsBagKey("SQL_REF") && !inBag.get("SQL_REF").toString().equals("")) {
				sql += "and qd.sqlRef = :sqlRef ";
			}

			if (inBag.existsBagKey("SQL_NAME") && !inBag.get("SQL_NAME").toString().equals("")) {
				sql += "and qd.sqlName = :sqlName ";
			}

			if (inBag.existsBagKey("SQL_MSG_TYPE") && !inBag.get("SQL_MSG_TYPE").toString().equals("")) {
				sql += "and qd.msgTypeOid = :msgTypeOid ";
			}

			if (inBag.existsBagKey("SQL_MSG_FUNC") && !inBag.get("SQL_MSG_FUNC").toString().equals("")) {
				sql += "and qd.msgFunctionOid = :msgFunctionOid ";
			}

			Query<QueryDef> query = session.createQuery(sql);
			if (inBag.existsBagKey("SQL_REF") && !inBag.get("SQL_REF").toString().equals("")) {
				query.setParameter("sqlRef", inBag.get("SQL_REF").toString());
			}

			if (inBag.existsBagKey("SQL_NAME") && !inBag.get("SQL_NAME").toString().equals("")) {
				query.setParameter("sqlName", inBag.get("SQL_NAME").toString());
			}

			if (inBag.existsBagKey("SQL_MSG_TYPE") && !inBag.get("SQL_MSG_TYPE").toString().equals("")) {
				String msgTypeOid = ManagementUtil.getDefinedMsgTypeOid(inBag.get("SQL_MSG_TYPE").toString());
				query.setParameter("msgTypeOid", msgTypeOid);
			}

			if (inBag.existsBagKey("SQL_MSG_FUNC") && !inBag.get("SQL_MSG_FUNC").toString().equals("")) {
				String msgFunctionOid = ManagementUtil.getDefinedMsgFuncOid(inBag.get("SQL_MSG_FUNC").toString());
				query.setParameter("msgFunctionOid", msgFunctionOid);
			}

			List<QueryDef> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				QueryDef qd = list.get(i);
				outBag.put("QD_LIST", i, "OID", qd.getObjid());
				outBag.put("QD_LIST", i, "SQL_REF", qd.getSqlRef());
				outBag.put("QD_LIST", i, "SQL_NAME", qd.getSqlName());
				outBag.put("QD_LIST", i, "OP_STAT", qd.getOpStat());
				outBag.put("QD_LIST", i, "EXPECTED_RESULT", qd.getExpectedResult());
				outBag.put("QD_LIST", i, "SQL_QUERY", HibernateUtil.clobToString(qd.getSqlQuery()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MANAGEMENT_QUERY_DEF_ONAY_IPTAL_PROCESS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_QUERY_DEF_ONAY_IPTAL_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP message;
			String purpose = "";

			if (inBag.get("PURPOSE").toString().equals("ONAY"))
				purpose = ManagementConstants.QUERY_DEF_APPROVE_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("IPTAL"))
				purpose = ManagementConstants.QUERY_DEF_CANCEL_PURPOSE;

			message = createMessage(inBag, KSPConstants.MANAGE, purpose);

			SP temp = new SP();
			temp.putAll(message);
			temp.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			SP order = new SP();
			order.putAll(temp);

			for (int i = 0; i < inBag.getSize("QD_LIST"); i++) {
				if (inBag.get("QD_LIST", i, "SELECTION").toString().equals("1")) {
					order.put("QUERY_DEF_OID", inBag.get("QD_LIST", i, "OID").toString());
					if (inBag.get("PURPOSE").toString().equals("ONAY")) {
						order.setServiceName(MksServiceEnum.MANAGEMENT_QUERY_DEF_APPROVE);
						ServiceExecuter.execute(order);
					}
					else if (inBag.get("PURPOSE").toString().equals("IPTAL")) {
						order.setServiceName(MksServiceEnum.MANAGEMENT_QUERY_DEF_CANCEL);
						ServiceExecuter.execute(order);
					}
				}
			}

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}