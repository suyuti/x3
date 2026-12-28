package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPARTMENT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPARTMENT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPARTMENT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FUNC_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJMATRIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_ISLEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_MATRIX_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MY24_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PLUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.DeptMsgAut;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author skilic
 */
public class YT89AU extends AuroraScreenUI {
	/**
	 * @param inBag
	 * @return @throws CSException @throws
	 */

	@SuppressWarnings({ "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT89_GET_MSG_PURPOSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT89_GET_MSG_PURPOSES)
	public static CSBag getMsgPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String funcDesc = inBag.existsBagKey(PARAM_KEY_FUNC_DESC) ? inBag.get(PARAM_KEY_FUNC_DESC).toString() : "";

			StringBuilder queryStr = new StringBuilder();
			queryStr.append(" SELECT MF.OBJID, MT.MSG_TYPE, MF.MSG_FUNCTION, MF.FUNC_DESC");
			queryStr.append(" FROM  MSG_FUNCTIONS MF,  MSG_TYPES MT");
			queryStr.append(" WHERE MT.OBJID = MF.MSG_TYPE_OID");
			queryStr.append(" AND MT.RECORD_STATUS = 'A'");
			queryStr.append(" AND MF.RECORD_STATUS = 'A'");
			queryStr.append(" AND MT.msg_type IN ('XB','PG') ");
			queryStr.append(msgFunctionStatement(funcDesc));
			queryStr.append("UNION ALL  ");
			queryStr.append(" SELECT MF.OBJID, MT.MSG_TYPE, MF.MSG_FUNCTION, MF.FUNC_DESC");
			queryStr.append(" FROM  CSV_MSG_FUNCTIONS CMF,  MSG_FUNCTIONS MF,  MSG_TYPES MT");
			queryStr.append(" WHERE CMF.MSG_FUNCTION_OID = MF.OBJID");
			queryStr.append(" AND MT.OBJID = MF.MSG_TYPE_OID");
			queryStr.append(" AND CMF.RECORD_STATUS = 'A'");
			queryStr.append(" AND MF.RECORD_STATUS = 'A'");
			queryStr.append(" AND MT.RECORD_STATUS = 'A'");
			queryStr.append(msgFunctionStatement(funcDesc));
			
			Query<Object[]> query = session.createSQLQuery(queryStr.toString());

			List<Object[]> list = query.list();
			Object[] row = null;

			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				outBag.put(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_SELECTED,     0);
				outBag.put(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_OBJID,        Tools.defaultEmptyIfNull(row[0]));
				outBag.put(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MSG_TYPE,     Tools.defaultEmptyIfNull(row[1]));
				outBag.put(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MSG_FUNCTION, Tools.defaultEmptyIfNull(row[2]));
				outBag.put(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_FUNC_DESC,    Tools.defaultEmptyIfNull(row[3]));
			}		

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT89_GET_DEPARTMENT_YETKILER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT89_GET_DEPARTMENT_YETKILER)
	public static CSBag getAssignedMsgTypeAndFunctions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String departmanetOid = inBag.get(PARAM_KEY_DEPARTMENT_OID).toString();

			List<DeptMsgAut> auths = null;
			if (StringUtils.isNotBlank(departmanetOid))
				auths = getDeptMsgAut(departmanetOid);
			else
				ExceptionHandler.throwCSException("Departman kodu dolu olmalıdır.");

			if (auths != null) {
				DeptMsgAut auth;
				for (int index = 0; index < auths.size(); ++index) {
					auth = auths.get(index);
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_KODU, auth.getMsgFunction().getMsgType().getMsgType());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_ADI, auth.getMsgFunction().getMsgType().getMsgTypeDesc());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_ISLEVI, auth.getMsgFunction().getMsgFunction());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_OBJID, auth.getMsgFunction().getObjid());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_PURPOSE_DESC,
					        auth.getMsgFunction().getMsgFunction() != null && auth.getMsgFunction().getMsgFunction().startsWith(AccessControlConstants.PG_PREFIX)
					                && auth.getMsgFunction().getMsgType().getMsgType().equals(KSPConstants.PAGE)
					                        ? AccessControlConstants.MENU_PAGE + auth.getMsgFunction().getFunctionDesc()
					                        : auth.getMsgFunction().getFunctionDesc());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_OBJID, auth.getObjid());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_DEPARTMENT_CODE, StringUtils.trimToEmpty(auth.getDepartment().getDepartmentCode()));
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_DEPARTMENT_DESC, StringUtils.trimToEmpty(auth.getDepartment().getDepartmentDesc()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT89_CREATE_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT89_CREATE_000)
	public static CSBag create(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

			String departmentOid = inBag.get(PARAM_KEY_DEPARTMENT_OID).toString();
			if (!StringUtils.isNotBlank(departmentOid))
				ExceptionHandler.throwCSException("Departman kodu dolu olmalıdır.");

			StringBuilder errMsg = new StringBuilder();
			StringBuilder errMsgMY24 = new StringBuilder();

			int orderIndex = 1;
			try {
				if (inBag.get(PARAM_KEY_ISLEM_TIPI).toString().equals("G")) {
					SP spin = new SP();
					SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_YT89_DEPARTMENT_MSG_AUTH_NEW);
					spin.putAll(spout);

					boolean islemVarmi = false;
					String purposeDesc = "";
					String msgFuncObjId = "";

					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DEPARTMENT_AUTHORITY);
					spin.put(PARAM_KEY_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());

					for (int i = 0; i < inBag.getSize(PARAM_KEY_PURPOSE_LIST); ++i) {
						if (inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_SELECTED).toBoolean()) {

							purposeDesc = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_FUNC_DESC).toString();
							msgFuncObjId = inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_OBJID).toString();

							if (StringUtils.isBlank(msgFuncObjId))
								throw new KSPException(ErrorConstants.MF10_errorCode, "mesaj işlevi tanımlı olmalıdır");

							islemVarmi = true;
							spin.put(PARAM_KEY_DEPARTMENT_OID, departmentOid);
							spin.put(PARAM_KEY_MSG_FUNC_OBJID, msgFuncObjId);

							spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
							orderIndex++;
							try {
								ServiceExecuter.executeInNewTx(spin);
							}
							catch (KSPException e) {
								if (ErrorConstants.MY24_errorCode.equals(e.getCode()))
									errMsgMY24.append(purposeDesc + ": " + e.getMessage() + "\n");
								else
									errMsg.append("Tanımlı : " + purposeDesc + "\n " + e.getMessage() + "\n");
							}
						}
					}
					if (!islemVarmi)
						ExceptionHandler.throwCSException("En az bir mesaj işlevini işaretleyiniz.");
					if (errMsg.length() > 0)
						ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
					if (errMsgMY24.length() > 0)
						outBag.put(PARAM_KEY_MY24_MESSAGE, errMsgMY24.toString());
					else {
						outBag.put(PARAM_KEY_MY24_MESSAGE, "");
						createScreenMessage(outBag, " YT90 Departman (Servis) bazında yetki tanımlama onay ekranına onaya düşmüştür.");
					}
				}
				else {

					int length = inBag.getSize(PARAM_KEY_MESAJ_MATRIX_LIST);
					SP spin = new SP();
					SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_YT89_DEPARTMENT_MSG_AUTH_CANCEL);
					spin.putAll(spout);

					boolean islemVarmi = false;
					String purposeDesc = "";
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DEL_DEPT_PRIVILAGE);

					for (int i = 0; i < length; ++i) {
						if (inBag.get(PARAM_KEY_MESAJ_MATRIX_LIST, i, PARAM_KEY_PLUS).toString().equals("1")) {
							purposeDesc = inBag.get(PARAM_KEY_MESAJ_MATRIX_LIST, i, PARAM_KEY_PURPOSE_DESC).toString();
							if (inBag.get(PARAM_KEY_MESAJ_MATRIX_LIST, i, PARAM_KEY_MESAJ_KODU) == null || inBag.get(PARAM_KEY_MESAJ_MATRIX_LIST, i, PARAM_KEY_MESAJ_KODU).toString().equals(""))
								throw new KSPException(ErrorConstants.MF10_errorCode, "mesaj işlevi tanımlı olmalıdır");

							islemVarmi = true;

							spin.put(PARAM_KEY_MESAJ_OBJID, inBag.get(PARAM_KEY_MESAJ_MATRIX_LIST, i, PARAM_KEY_MESAJ_OBJID).toString());
							spin.put(PARAM_KEY_DEPARTMENT_OID, departmentOid);
							spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
							orderIndex++;

							try {
								ServiceExecuter.executeInNewTx(spin);
							}
							catch (KSPException e) {
								if (ErrorConstants.MY24_errorCode.equals(e.getCode()))
									errMsgMY24.append(purposeDesc + ": " + e.getLocalizedMessage() + "\n");
								else
									errMsg.append("Tanımlı : " + purposeDesc + "\n " + e.getLocalizedMessage() + "\n");
							}
						}
					}

					if (!islemVarmi)
						ExceptionHandler.throwCSException("En az bir mesaj işlevini işaretleyiniz.");
					if (errMsg.length() > 0)
						ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));

					if (errMsgMY24.length() > 0)
						outBag.put(PARAM_KEY_MY24_MESSAGE, errMsgMY24.toString());
					else {
						outBag.put(PARAM_KEY_MY24_MESSAGE, "");
						createScreenMessage(outBag, " YT90 Departman (Servis) bazında yetki tanımlama onay ekranına onaya düşmüştür.");
					}
				}
			}
			catch (Exception e) {
				handleException(e);
			}


		return outBag;
	}
	
	/**
	 * Verilen Kullanıcı Koduna göre DEPT_MSG_AUTH tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	userCode
	 * @return	 List
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static List<DeptMsgAut> getDeptMsgAut(String departmentOid) throws KSPException {
		List<DeptMsgAut> deptMsgAutList = null;
	
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder sqlStrBuf = new StringBuilder();
			sqlStrBuf.append("   select depAuth                                   ");
			sqlStrBuf.append("     from DeptMsgAut as depAuth                     ");
			sqlStrBuf.append("    where depAuth.department.objid =:departmanetOid ");
			sqlStrBuf.append(" order by depAuth.msgFunction.msgFunction           ");
			
			Query<DeptMsgAut> query = session.createQuery(sqlStrBuf.toString());
			query.setParameter("departmanetOid", departmentOid);
			deptMsgAutList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return deptMsgAutList;
	}

	private static String msgFunctionStatement(String funcDesc) {
		if (StringUtils.isNotBlank(funcDesc))
			return " AND MF.FUNC_DESC LIKE '%" + funcDesc + "%'";
		return "";
	}

}
