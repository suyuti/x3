package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPARTMENT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPARTMENT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPARTMENT_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJMATRIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_ISLEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.DeptMsgAuthEntries;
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

/**
 * @author skilic
 */
public class YT90AU extends AuroraScreenUI {

	/**
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("rawtypes")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT90_GET_PRIVILEGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT90_GET_PRIVILEGES)
	public static CSBag getPrivileges(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		List auths = null;
		try {
			auths = getDeptMsgAuthEntries(inBag.get(PARAM_KEY_OP_STAT).toString());
			if (auths != null) {
				int i = 0;
				int index = 0;
				DeptMsgAuthEntries deptAuth = null;
				while (i < auths.size()) {
					deptAuth = (DeptMsgAuthEntries) auths.get(i);

					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_KODU, deptAuth.getMsgFunction().getMsgType().getMsgType());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_ADI, deptAuth.getMsgFunction().getMsgFunction());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_ISLEVI, deptAuth.getMsgFunction().getFunctionDesc());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJ_OBJID, deptAuth.getMsgFunction().getObjid());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_DEPARTMENT_CODE, deptAuth.getDepartment().getDepartmentCode());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_DEPARTMENT_DESC, deptAuth.getDepartment().getDepartmentDesc());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_DEPARTMENT_OBJID, deptAuth.getDepartment().getObjid());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_OBJID, deptAuth.getObjid());
					i++;
					index++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT90_APRROVE)
	public static CSBag approve(CSBag inBag) throws CSException {
		int orderIndex = 1;
		CSBag outBag = new CSBag();
		try {
			SP spin = new SP();

			String msgPurpose = "";

			if (inBag.get(PARAM_KEY_SELECTION).toString().equals(AccessControlConstants.OP_ENTER))
				msgPurpose = AccessControlConstants.PURPOSE_YT90_DEPARTMENT_MSG_AUTH_APPROVE_NEW;
			else
				msgPurpose = AccessControlConstants.PURPOSE_YT90_DEPARTMENT_MSG_AUTH_APPROVE_CANCEL;

			// Mesajın işlenmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, msgPurpose);
			spin.putAll(spout);
			spin.put(PARAM_KEY_OP_STAT, inBag.get(PARAM_KEY_OP_STAT).toString());
			boolean islemVarmi = false;
			StringBuilder errMsg = new StringBuilder();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_PURPOSE_LIST); ++i) {
				if (inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_SELECT).toBoolean()) {
					islemVarmi = true;
					spin.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_MESAJ_OBJID, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_MESAJ_OBJID).toString());
					spin.put(PARAM_KEY_DEPARTMENT_OBJID, inBag.get(PARAM_KEY_PURPOSE_LIST, i, PARAM_KEY_DEPARTMENT_OBJID).toString());
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
					if (inBag.get(PARAM_KEY_SELECTION).toString().equals(AccessControlConstants.OP_ENTER))
						spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT90_APPROVE_GRANT_OR_REVOKE_PRIVILAGE);
					else
						spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT90_REFUSE_GRANT_OR_REVOKE_PRIVILAGE);
					orderIndex++;

					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getLocalizedMessage() + "\n");
					}
				}
			}

			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
			if (errMsg.length() > 0)
				ExceptionHandler.throwCSException(errMsg.toString());
			else
				createScreenMessage(outBag, "İşlem başarılı bir şekilde gerçekleşmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
	
	/**
	 * DEPT_MSG_AUTH_ENTRIES tablosunda OP_STAT GR olan ilgili kayıtları getirir.
	 * 
	 * @param	opStat
	 * @return 	deptMsgAuthEntriesList
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static List<DeptMsgAuthEntries> getDeptMsgAuthEntries(String opStat) throws KSPException {
		List<DeptMsgAuthEntries> deptMsgAuthEntriesList = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder sqlStrBuf = new StringBuilder();
			sqlStrBuf.append("   select deptAuth                                                             ");
			sqlStrBuf.append("     from DeptMsgAuthEntries as deptAuth                                       ");
			sqlStrBuf.append("    where deptAuth.opStat=:opStat                                              ");
			sqlStrBuf.append(" order by deptAuth.msgFunction.msgFunction, deptAuth.department.departmentCode ");

			Query<DeptMsgAuthEntries> query = session.createQuery(sqlStrBuf.toString());

			query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			deptMsgAuthEntriesList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return deptMsgAuthEntriesList;
	}

}