package tr.com.mkk.ksp.management;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.ControlSmsProcessType;
import tr.com.mkk.ksp.management.orm.ControlTemplateInfoRels;
import tr.com.mkk.ksp.management.orm.ControlUserInfo;

public class MKKSmsControl {

	private MKKSmsControl() { }

	public static SP addUserInfo(SP inSP) throws KSPException {

		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlUserInfo newCui = new ControlUserInfo();
			Session session = HibernateUtil.getSession();
			String sqlStr = "select cui from ControlUserInfo cui where cui.userInfo = :userInfo ";

			@SuppressWarnings("unchecked")
			Query<ControlUserInfo> query = session.createQuery(sqlStr);
			query.setParameter("userInfo", inSP.getAsString("USER_INFO").trim());
			if (!query.getResultList().isEmpty()) {
				throw new KSPException(ErrorConstants.GK037_errorCode, "Aynı ad-soyad bilgisine sahip birden fazla kayıt olamaz.");
			}
			else {
				newCui.setUserInfo(inSP.getAsString("USER_INFO"));
				newCui.setSmsNo(inSP.getAsString("SMS_NO"));
				newCui.setEnabled(inSP.getAsString("ENABLED"));
				newCui.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newCui);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP updateUserInfo(SP inSP) throws KSPException {

		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlUserInfo updateCui;
			Session session = HibernateUtil.getSession();
			String sqlStr = "select cui from ControlUserInfo cui " +
					"where cui.objid = :objid ";

			Query<ControlUserInfo> query1 = session.createQuery(sqlStr);
			query1.setParameter("objid", inSP.getAsString("UI_OBJID"));
			if (query1.getSingleResult() == null) {
				throw new KSPException(ErrorConstants.M091_errorCode, "UserInfo kaydı daha önceden tanımlanmış olmalıdır.");
			}
			else {
				updateCui = query1.getSingleResult();
				if (!updateCui.getUserInfo().equals(inSP.getAsString("USER_INFO").trim())) {
					sqlStr = "select cui from ControlUserInfo cui " +
							"where cui.userInfo = :userInfo ";

					Query<ControlUserInfo> query2 = session.createQuery(sqlStr);
					query2.setParameter("userInfo", inSP.getAsString("USER_INFO").trim());
					if (!query2.getResultList().isEmpty()) {
						throw new KSPException(ErrorConstants.GK037_errorCode, "Aynı ad-soyad bilgisine sahip birden fazla kayıt olamaz.");
					}
				}

				updateCui.setUserInfo(inSP.getAsString("USER_INFO"));
				updateCui.setSmsNo(inSP.getAsString("SMS_NO"));
				updateCui.setEnabled(inSP.getAsString("ENABLED"));
				updateCui.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(updateCui);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP deleteUserInfo(SP inSP) throws KSPException {

		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Hesap Komisyon Çarpanı tanımlı olmamalıdır.
			ControlUserInfo deleteCui;
			Session session = HibernateUtil.getSession();
			String sqlStr = "select cui from ControlUserInfo cui " +
					"where cui.objid = :objid ";

			Query<ControlUserInfo> query = session.createQuery(sqlStr);
			query.setParameter("objid", inSP.getAsString("UI_OBJID"));

			if (query.getSingleResult() == null) {
				throw new KSPException(ErrorConstants.M091_errorCode, "UserInfo kaydı daha önceden tanımlanmış olmalıdır.");
			}
			else {
				deleteCui = query.getSingleResult();
				if (isUserInfoExistsInCtrlTempInfoRels(deleteCui.getObjid()))
					throw new KSPException(ErrorConstants.BS025_errorCode, "UserInfo kaydı şablona bağlanmamış olmalıdır.");
				deleteCui.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(deleteCui);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP addTemplateInfoRels(SP inSP) throws KSPException {

		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlTemplateInfoRels newCui = new ControlTemplateInfoRels();
			Session session = HibernateUtil.getSession();
			String sqlStr = "select cui from ControlTemplateInfoRels cui " +
					"where cui.processName = :processName ";

			Query<ControlTemplateInfoRels> query1 = session.createQuery(sqlStr);
			query1.setParameter("processName", inSP.getAsString("PROCESS_NAME").trim());

			if (!query1.getResultList().isEmpty()) {
				throw new KSPException(ErrorConstants.MN03_errorCode, "Aynı işlem adına sahip birden fazla kayıt olamaz.");
			}
			else {
				sqlStr = "select cui from ControlTemplateInfoRels cui " +
						"where cui.relationDesc = :relationDesc ";

				Query<ControlTemplateInfoRels> query2 = session.createQuery(sqlStr);
				query2.setParameter("relationDesc", inSP.getAsString("REL_DESC").trim());
				if (!query2.getResultList().isEmpty()) {
					throw new KSPException(ErrorConstants.MN03_errorCode, "Aynı işlem tanımına sahip birden fazla kayıt olamaz.");
				}

				newCui.setRelationDesc(inSP.getAsString("REL_DESC"));
				if (inSP.existsAndNotBlank("TEMPLATE_TEXT"))
					newCui.setTemplateText(inSP.getAsString("TEMPLATE_TEXT"));
				else
					newCui.setTemplateText("");
				newCui.setProcessName(inSP.getAsString("PROCESS_NAME"));
				ControlSmsProcessType cspt = ManagementUtil.getProcTypeByCode(inSP.getAsString("PROC_TYPE"));
				newCui.setProcessType(cspt);
				SP param = new SP();
				for (int i = 0; i < inSP.getSize("TBL"); i++)
					param.put("TBL", i, -1, ManagementUtil.getUserInfoByInfo(inSP.getAsString("TBL", i, "INFO")).getObjid());
				newCui.setUserParam(new String(param.expose()));
				newCui.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newCui);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP updateTemplateInfoRels(SP inSP) throws KSPException {
		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlTemplateInfoRels updateCui;
			Session session = HibernateUtil.getSession();
			String sqlStr = "select cui from ControlTemplateInfoRels cui " +
					"where cui.objid = :objid ";

			Query<ControlTemplateInfoRels> query1 = session.createQuery(sqlStr);
			query1.setParameter("objid", inSP.getAsString("REL_OBJID"));
			if (query1.getSingleResult() == null) {
				throw new KSPException(ErrorConstants.M092_errorCode, "TemplateInfoRel kaydı daha önceden tanımlanmış olmalıdır.");
			}
			else {
				updateCui = query1.getSingleResult();

				if (updateCui.getRelationDesc() != null && !updateCui.getRelationDesc().equals("") && !updateCui.getRelationDesc().equals(inSP.getAsString("REL_DESC").trim())) {
						sqlStr = "select cui from ControlTemplateInfoRels cui " +
								"where cui.relationDesc = :relationDesc ";

					Query<ControlTemplateInfoRels> query2 = session.createQuery(sqlStr);
					query2.setParameter("relationDesc", inSP.getAsString("REL_DESC").trim());
					if (!query2.getResultList().isEmpty()) {
						throw new KSPException(ErrorConstants.MN03_errorCode, "Aynı işlem tanımına sahip birden fazla kayıt olamaz.");
						}
				}

				if (inSP.existsAndNotBlank("TEMPLATE_TEXT"))
					updateCui.setTemplateText(inSP.getAsString("TEMPLATE_TEXT"));
				else
					updateCui.setTemplateText("");
				updateCui.setRelationDesc(inSP.getAsString("REL_DESC"));
				ControlSmsProcessType cspt = ManagementUtil.getProcTypeByCode(inSP.getAsString("PROC_TYPE"));
				updateCui.setProcessType(cspt);
				SP param = new SP();
				for (int i = 0; i < inSP.getSize("TBL"); i++)
					param.put("TBL", i, -1, ManagementUtil.getUserInfoByInfo(inSP.getAsString("TBL", i, "INFO")).getObjid());
				updateCui.setUserParam(new String(param.expose()));
				updateCui.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(updateCui);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP deleteTemplateInfoRels(SP inSP) throws KSPException {

		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			ControlTemplateInfoRels delCui;
			Session session = HibernateUtil.getSession();
			String sqlStr = "select cui from ControlTemplateInfoRels cui " +
					"where cui.objid = :objid ";

			Query<ControlTemplateInfoRels> query = session.createQuery(sqlStr);
			query.setParameter("objid", inSP.getAsString("REL_OBJID"));
			if (query.getSingleResult() == null) {
				throw new KSPException(ErrorConstants.M092_errorCode, "TemplateInfoRel kaydı daha önceden tanımlanmış olmalıdır.");
			}
			else {
				delCui = query.getSingleResult();
				delCui.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(delCui);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static boolean isUserInfoExistsInCtrlTempInfoRels(String userInfoOid) throws KSPException {

		boolean isExist = false;
		try {
			Session session = HibernateUtil.getSession();
			Query<ControlTemplateInfoRels> query = session.createQuery("select ctir from ControlTemplateInfoRels ctir ");
			SP userParam = new SP();
			while (query.getResultList().listIterator().hasNext()) {
				ControlTemplateInfoRels ctir = query.getResultList().listIterator().next();
				if (ctir.getUserParam() != null) {
					userParam.impose(ctir.getUserParam().toCharArray());
				}
				for (int k = 0; k < userParam.getSize("TBL"); k++) {
					if (userParam.getAsString("TBL", k, "-1").equals(userInfoOid)) {
						isExist = true;
						break;
					}
				}
				HibernateUtil.evict(ctir);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return isExist;
	}
}
