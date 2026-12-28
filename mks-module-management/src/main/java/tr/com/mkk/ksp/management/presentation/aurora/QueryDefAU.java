package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.ksp.management.orm.QueryGroupDef;

public class QueryDefAU extends AuroraScreenUI {

	// MKK_MANAGEMENT_GET_MESSAGE_PURPOSES
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_MESSAGE_PURPOSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_MESSAGE_PURPOSES)
	public static CSBag listMsgFunctions(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
			temp.put("MSG_TYPE", inBag.get("MSG_TYPE").toString());
			temp = ServiceExecuter.execute(temp);

			SP func = new SP();
			if (temp.existsKey("MSG_TYPE_OID")) {
				func.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				func.put("MSG_TYPE_OID", temp.getAsString("MSG_TYPE_OID"));
				func = ServiceExecuter.execute(func);
			}
			if (func.getSize("MSG_FUNC_LIST") > 0) {
				for (int i = 0; i < func.getSize("MSG_FUNC_LIST"); i++) {
					outBag.put("FUNC_LIST", i, 0, func.getAsString("MSG_FUNC_LIST", i, "MSG_FUNC_CODE"));
					outBag.put("FUNC_LIST", i, 1, func.getAsString("MSG_FUNC_LIST", i, "MSG_FUNC_DESC"));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_MANAGEMENT_GET_QUERY_DEFINITION
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_DEFINITION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_QUERY_DEFINITION)
	public static CSBag getQueryDef(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			QueryDef qd = ManagementUtil.getQueryDefByRefNo(inBag.get("SQL_REF").toString());
			if (qd != null) {
				outBag.put("QUERY_DEF_OID", qd.getObjid());
				outBag.put("SQL_NAME", qd.getSqlName());
				outBag.put("SQL_EXPECTED_RESULT", qd.getSqlName());
				outBag.put("SQL_QUERY", HibernateUtil.clobToString(qd.getSqlQuery()));
				outBag.put("SQL_MSG_TYPE", ManagementUtil.getDefinedMsgTypeCode(qd.getMsgTypeOid()));
				outBag.put("SQL_MSG_FUNC", ManagementUtil.getDefinedMsgFuncCode(qd.getMsgFunctionOid()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_QUERY_DEF_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP message;
			String purpose = "";

			if (inBag.get("SQL_REF") == null || inBag.get("SQL_REF").toString().equals(""))
				ExceptionHandler.throwCSException("Sorgu Referansı boş olmamalıdır.");
			if (inBag.get("SQL_NAME") == null || inBag.get("SQL_NAME").toString().equals(""))
				ExceptionHandler.throwCSException("Sorgu Adı boş olmamalıdır.");
			if (inBag.get("SQL_EXPECTED_RESULT") == null || inBag.get("SQL_EXPECTED_RESULT").toString().equals(""))
				ExceptionHandler.throwCSException("Beklenen Sonuç boş olmamalıdır.");
			if (inBag.get("SQL_QUERY") == null || inBag.get("SQL_QUERY").toString().equals(""))
				ExceptionHandler.throwCSException("Sorgu İfadesi boş olmamalıdır.");

			if (inBag.get("PURPOSE").toString().equals("NEW"))
				purpose = ManagementConstants.QUERY_DEF_ENTRY_PURPOSE;
			else if (inBag.get("PURPOSE").toString().equals("UPDATE"))
				purpose = ManagementConstants.QUERY_DEF_UPDATE_PURPOSE;

			message = createMessage(inBag, KSPConstants.MANAGE, purpose);

			SP temp = new SP();
			temp.putAll(message);
			temp.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			if (inBag.existsBagKey("SQL_REF"))
				temp.put("SQL_REF", inBag.get("SQL_REF").toString());
			if (inBag.existsBagKey("SQL_NAME"))
				temp.put("SQL_NAME", inBag.get("SQL_NAME").toString());
			if (inBag.existsBagKey("SQL_EXPECTED_RESULT"))
				temp.put("SQL_EXPECTED_RESULT", inBag.get("SQL_EXPECTED_RESULT").toString());
			if (inBag.existsBagKey("SQL_MSG_TYPE"))
				temp.put("SQL_MSG_TYPE", inBag.get("SQL_MSG_TYPE").toString());
			if (inBag.existsBagKey("SQL_MSG_FUNC"))
				temp.put("SQL_MSG_FUNC", inBag.get("SQL_MSG_FUNC").toString());
			if (inBag.existsBagKey("SQL_QUERY"))
				temp.put("SQL_QUERY", inBag.get("SQL_QUERY").toString());

			if (inBag.get("PURPOSE").toString().equals("NEW")) {
				temp.setServiceName(MksServiceEnum.MANAGEMENT_QUERY_DEF_ENTRY);
				ServiceExecuter.execute(temp);
			}
			else if (inBag.get("PURPOSE").toString().equals("UPDATE")) {
				if (inBag.get("SQL_NAME").toString().equals(""))
					ExceptionHandler.throwCSException("Güncelleme için kayıt detay bilgisi olmalıdır.");
				else {
					temp.put("QUERY_DEF_OID", inBag.get("QUERY_DEF_OID").toString());
					temp.setServiceName(MksServiceEnum.MANAGEMENT_QUERY_DEF_UPDATE);
					ServiceExecuter.execute(temp);
				}
			}

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_QUERY_GROUP_DEF_PROCESS)
	public static CSBag processGroupDef(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP message = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.QUERY_GROUP_PROCESS);
			
			String opType = inBag.get("OP_TYPE").toString();
			
			SP serviceSP = new SP(message);
			
			if (opType.equals(KSPConstants.OP_TYPE_NEW)) {
				serviceSP.put("GROUP_NAME",inBag.get("GROUP_NAME").toString());
				serviceSP.put("GROUP_DESC",inBag.get("GROUP_DESC").toString());
				serviceSP.setServiceName(MksServiceEnum.MANAGEMENT_CREATE_QUERY_GROUP_DEF);
			}
			else if (opType.equals("NEW_CONTENT")) {
				serviceSP.put("GROUP_DEF_OID",inBag.get("GROUP_DEF_OID").toString());
				serviceSP.put("SQL_REF",inBag.get("SQL_REF").toString());
				serviceSP.setServiceName(MksServiceEnum.MANAGEMENT_ADD_QUERY_GROUP_CONTENT);				
			}
			else if (opType.equals("DELETE_CONTENT")) {
				serviceSP.put("GROUP_CONTENT_OID",inBag.get("GROUP_CONTENT_OID").toString());
				serviceSP.setServiceName(MksServiceEnum.MANAGEMENT_DELETE_QUERY_GROUP_CONTENT);
			}

			ServiceExecuter.execute(serviceSP);
			
			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_GROUP_NAME_COMBO_BOX_VALUES)
	public static CSBag getQueryGroupNameComboBoxValues(CSBag inBag) throws CSException{
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			Query<QueryGroupDef> groupQuery = session.createQuery("select qgd from QueryGroupDef qgd order by groupName");
			List<QueryGroupDef> queryDefList = groupQuery.list();
			
			int index = 0;
			for (QueryGroupDef queryGroupDef : queryDefList) {
				outBag.put("GROUP_LIST",index, 0, queryGroupDef.getObjid());
				outBag.put("GROUP_LIST",index, 1, queryGroupDef.getGroupName());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_GROUP_DEF_LIST)
	public static CSBag getQueryGroupDefList(CSBag inBag) throws CSException{
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			Query<QueryGroupDef> groupQuery = session.createQuery("select qgd from QueryGroupDef qgd order by groupName");
			List<QueryGroupDef> queryDefList = groupQuery.list();
			
			int index = 0;
			for (QueryGroupDef queryGroupDef : queryDefList) {
				outBag.put("GROUP_LIST",index, "GROUP_OID", queryGroupDef.getObjid());
				outBag.put("GROUP_LIST",index, "GROUP_NAME", queryGroupDef.getGroupName());
				outBag.put("GROUP_LIST",index, "GROUP_DESC", queryGroupDef.getGroupDesc());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_QUERY_GROUP_CONTENT_LIST)
	public static CSBag getQueryGroupContentList(CSBag inBag) throws CSException{
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			String groupDefOid= inBag.get("GROUP_DEF_OID").toString();
			
			if(StringUtils.isEmpty(groupDefOid))
				return outBag;
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select qgc.objid, qd.sqlRef, qd.sqlName from QueryGroupContent qgc, QueryDef qd");
			queryBuilder.append(" where qgc.sqlRef = qd.sqlRef");
			queryBuilder.append("   and qd.sqlStat = 'A'");
			queryBuilder.append("   and qd.opStat  = 'ON'");
			queryBuilder.append("   and qgc.queryGroupDefOid = :groupDefOid");
			queryBuilder.append(" order by qd.sqlRef");
			
			Query<Object[]> gropContentQuery = session.createQuery(queryBuilder.toString());
			gropContentQuery.setParameter("groupDefOid", groupDefOid);
			List<Object[]> groupContentList = gropContentQuery.list();
			
			int index = 0;
			for (Object[] queryContent : groupContentList) {
				outBag.put("GROUP_CONTENT_LIST",index, "GROUP_CONTENT_OID", String.valueOf(queryContent[0]));
				outBag.put("GROUP_CONTENT_LIST",index, "SQL_REF", String.valueOf(queryContent[1]));
				outBag.put("GROUP_CONTENT_LIST",index, "SQL_NAME", String.valueOf(queryContent[2]));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}