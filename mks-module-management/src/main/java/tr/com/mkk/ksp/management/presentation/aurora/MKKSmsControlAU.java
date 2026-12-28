package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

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
import tr.com.mkk.ksp.management.MKKSmsControl;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.ControlSmsProcessType;
import tr.com.mkk.ksp.management.orm.ControlTemplateInfoRels;
import tr.com.mkk.ksp.management.orm.ControlUserInfo;

public class MKKSmsControlAU extends AuroraScreenUI {

	/**
	 * MKK_MANAGEMENT_MKKSMS_CONTROL_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_MKKSMS_CONTROL_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_MKKSMS_CONTROL_PROCESS)
 public static CSBag mkkSmsControlProcess(CSBag inbag) throws CSException {
		Session session = null;
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		try {
			session = HibernateUtil.getSession();
			if (processType.equals("PT_COMBO")) {
				Query<ControlSmsProcessType> query = session.createQuery("select cspt from ControlSmsProcessType cspt order by cspt.procTypeCode asc ");
				List<ControlSmsProcessType> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					ControlSmsProcessType cspt = list.get(i);
					outbag.put("PT_LIST", i, 0, cspt.getProcTypeCode());
					outbag.put("PT_LIST", i, 1, cspt.getProcTypeDesc());
				}
			}
			if (processType.equals("UI_LOAD") || processType.equals("LOAD")) {
				Query<ControlUserInfo> query = session.createQuery("select cui from ControlUserInfo cui order by cui.userInfo asc ");
				List<ControlUserInfo> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					ControlUserInfo cui = list.get(i);
					outbag.put("UI_LIST", i, "OBJID", cui.getObjid());
					outbag.put("UI_LIST", i, "USER_INFO", cui.getUserInfo());
					outbag.put("UI_LIST", i, "SMS_NO", cui.getSmsNo());
					outbag.put("UI_LIST", i, "ENABLED", cui.getEnabled());
				}
			}
			if (processType.equals("REL_LOAD") || processType.equals("LOAD")) {
				Query<ControlTemplateInfoRels> query = session.createQuery("select ctir from ControlTemplateInfoRels ctir order by ctir.processType.procTypeDesc, ctir.processName asc ");
				List<ControlTemplateInfoRels> list = query.list();
				SP userParam = new SP();
				StringBuilder sb = new StringBuilder();

				for (int i = 0; i < list.size(); i++) {
					ControlTemplateInfoRels ctir = list.get(i);
					outbag.put("REL_LIST", i, "OBJID", ctir.getObjid());
					outbag.put("REL_LIST", i, "RELATION_DESC", ctir.getRelationDesc());
					outbag.put("REL_LIST", i, "TEMPLATE_TEXT", ctir.getTemplateText());
					if (ctir.getUserParam() != null) {
						userParam.impose(ctir.getUserParam().toCharArray());
					}

					sb.setLength(0);

					for (int k = 0; k < userParam.getSize("TBL"); k++) {
						sb.append(ManagementUtil.getUserInfoByOid(userParam.getAsString("TBL", k, "-1")).getUserInfo()).append(";");
					}

					if (sb.length() > 0)
						outbag.put("REL_LIST", i, "USER_INFO", sb.toString().substring(0, sb.length() - 1));
					outbag.put("REL_LIST", i, "PROC_NAME", ctir.getProcessName());
					outbag.put("REL_LIST", i, "PROC_TYPE", ctir.getProcessType().getProcTypeDesc());
				}
			}
			if (processType.equals("REL_DETAIL")) {
				String sql = "";
				StringBuilder sb = new StringBuilder();
				if (!inbag.get("REL_OBJID").toString().equals("")) {
					Query<ControlTemplateInfoRels> query = session.createQuery("select ctir from ControlTemplateInfoRels ctir where ctir.objid = :objid ");
					query.setParameter("objid", inbag.get("REL_OBJID").toString());
					List<ControlTemplateInfoRels> list = query.list();
					if (!list.isEmpty()) {
						ControlTemplateInfoRels ctir = list.get(0);
						outbag.put("REL_OBJID", ctir.getObjid());
						outbag.put("RELATION_DESC", ctir.getRelationDesc());
						outbag.put("TEMPLATE_TEXT", ctir.getTemplateText());
						SP userParam = new SP();
						if (ctir.getUserParam() != null) {
							userParam.impose(ctir.getUserParam().toCharArray());
						}
						for (int k = 0; k < userParam.getSize("TBL"); k++) {
							sb.append("'").append(userParam.getAsString("TBL", k, "-1")).append("',");
							outbag.put("USR_LIST", k, "INFO", ManagementUtil.getUserInfoByOid(userParam.getAsString("TBL", k, "-1")).getUserInfo());
						}

						outbag.put("PROC_NAME", ctir.getProcessName());
						outbag.put("PROC_TYPE", ctir.getProcessType().getProcTypeCode());
					}
				}
				sql = "select cui from ControlUserInfo cui ";
				if (sb.length() > 0) {
					sql += "where cui.objid not in (" + sb.toString().substring(0, sb.length() - 1) + ") ";
				}
				sql += "order by cui.userInfo asc ";

				Query<ControlUserInfo> query = session.createQuery(sql);
				List<ControlUserInfo> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					ControlUserInfo cui = list.get(i);
					outbag.put("UI_TBL", i, "INFO", cui.getUserInfo());
				}
			}
			if (processType.equals("SAVE") || processType.equals("UPDATE") || processType.equals("DELETE")) {
				String type = inbag.get("TYPE").toString();

				SP spIn = new SP();
				spIn.impose(inbag.expose());
				String purpose = "";
				if (type.equals("UI_DEF"))
					purpose = ManagementConstants.USER_DEF_PURPOSE;
				else if (type.equals("REL_DEF"))
					purpose = ManagementConstants.REL_PURPOSE;

				SP messageSP = createMessage(inbag, KSPConstants.MANAGE, purpose);

				spIn.put("ORDER_INDEX", 0);
				spIn.putAll(messageSP);

				if (type.equals("UI_DEF")) {
					if (processType.equals("SAVE")) {
						if (!(inbag.existsBagKey("USER_INFO") && !inbag.get("USER_INFO").toString().equals("")))
							ExceptionHandler.throwCSException("Kullanıcı Bilgisi girilmesi zorunludur.");
						if (!(inbag.existsBagKey("SMS_NO") && !inbag.get("SMS_NO").toString().equals("")))
							ExceptionHandler.throwCSException("SmsNo Bilgisi girilmesi zorunludur.");

						MKKSmsControl.addUserInfo(spIn);
					}
					else if (processType.equals("UPDATE")) {
						if (!(inbag.existsBagKey("USER_INFO") && !inbag.get("USER_INFO").toString().equals("")))
							ExceptionHandler.throwCSException("Kullanıcı Bilgisi girilmesi zorunludur.");
						if (!(inbag.existsBagKey("SMS_NO") && !inbag.get("SMS_NO").toString().equals("")))
							ExceptionHandler.throwCSException("Kullanıcı Bilgisi girilmesi zorunludur.");

						MKKSmsControl.updateUserInfo(spIn);
					}
					else if (processType.equals("DELETE")) {
						MKKSmsControl.deleteUserInfo(spIn);
					}
				}
				else if (type.equals("REL_DEF")) {
					if (processType.equals("SAVE")) {
						if (!(inbag.existsBagKey("PROCESS_NAME") && !inbag.get("PROCESS_NAME").toString().equals("")))
							ExceptionHandler.throwCSException("İşlem Adı girilmesi zorunludur.");
						if (!(inbag.existsBagKey("PROC_TYPE") && !inbag.get("PROC_TYPE").toString().equals("")))
							ExceptionHandler.throwCSException("İşlem Tipi girilmesi zorunludur.");
						MKKSmsControl.addTemplateInfoRels(spIn);
					}
					else if (processType.equals("UPDATE")) {
						if (!(inbag.existsBagKey("PROCESS_NAME") && !inbag.get("PROCESS_NAME").toString().equals("")))
							ExceptionHandler.throwCSException("İşlem Adı girilmesi zorunludur.");
						if (!(inbag.existsBagKey("PROC_TYPE") && !inbag.get("PROC_TYPE").toString().equals("")))
							ExceptionHandler.throwCSException("İşlem Tipi girilmesi zorunludur.");
						MKKSmsControl.updateTemplateInfoRels(spIn);
					}
					else if (processType.equals("DELETE")) {
						MKKSmsControl.deleteTemplateInfoRels(spIn);
					}
				}

				createSuccessScreenMessage(outbag, spIn.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}
}