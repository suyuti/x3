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
import tr.com.mkk.ksp.management.MKKSmsSender;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.ControlSmsProcessType;
import tr.com.mkk.ksp.management.orm.ControlTemplateInfoRels;
import tr.com.mkk.ksp.management.orm.ControlUserInfo;

public class MKKSmsSenderAU extends AuroraScreenUI {

	/**
	 * MKK_MANAGEMENT_MKKSMS_SENDER
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_MKKSMS_SEND)
 public static CSBag processMKKSmsSender(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		try {
			SP spIn = new SP();
			spIn.impose(inbag.expose());

			SP messageSP = createMessage(inbag, KSPConstants.MANAGE, ManagementConstants.SENDER_PURPOSE);

			spIn.put("ORDER_INDEX", 0);
			spIn.put("MESSAGE_ID", messageSP.getAsString("MESSAGE_ID"));
			spIn.put("MESSAGE_OID", messageSP.getAsString("MESSAGE_OID"));

			SP result;
			if (processType.equals("FREE_TMP_SMS")) {
				if (!(inbag.existsBagKey("SMS_TEXT") && !inbag.get("SMS_TEXT").toString().trim().equals("")))
					ExceptionHandler.throwCSException("Gönderilecek SMS mesajı dolu olmalıdır.");

				result = MKKSmsSender.processFreeMKKSmsSend(spIn);
				outbag.put("RESULT_MESSAGE", result.getAsString("RESULT_MESSAGE"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_MKKSMS_SENDER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_MKKSMS_SENDER)
 public static CSBag getMKKSmsList(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		Session session = null;
		String processType = inbag.get("PROCESS_TYPE").toString();
		try {
			session = HibernateUtil.getSession();
			if (processType.equals("FREE_LOAD")) {
				String sql = "select cui from ControlUserInfo cui order by cui.userInfo asc ";

				Query<ControlUserInfo> query = session.createQuery(sql);
				List<ControlUserInfo> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					ControlUserInfo cui = list.get(i);
					outbag.put("UI_TBL", i, "INFO", cui.getUserInfo());
				}
			}
			else if (processType.equals("PT_LOAD")) {
				Query<ControlSmsProcessType> query = session.createQuery("select cspt from ControlSmsProcessType cspt order by cspt.procTypeCode asc ");
				List<ControlSmsProcessType> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					ControlSmsProcessType cspt = list.get(i);
					outbag.put("PT_LIST", i, 0, cspt.getProcTypeCode());
					outbag.put("PT_LIST", i, 1, cspt.getProcTypeDesc());
				}
			}
			else if (processType.equals("CTIR_LOAD")) {
				String procTypeCode = inbag.get("PROC_TYPE_CODE").toString();
				Query<ControlTemplateInfoRels> query = session.createQuery("select ctir from ControlTemplateInfoRels ctir " +
						"where ctir.processType.procTypeCode = :procTypeCode " +
						"order by ctir.processName asc ");
				query.setParameter("procTypeCode", procTypeCode);
				List<ControlTemplateInfoRels> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					ControlTemplateInfoRels ctir = list.get(i);
					outbag.put("REL_COMBO", i, 0, ctir.getObjid());
					outbag.put("REL_COMBO", i, 1, ctir.getProcessName() + " - " + ctir.getRelationDesc());
				}
			}
			else if (processType.equals("CTIR_SEL")) {
				String sql = "";
				StringBuilder sb = new StringBuilder();
				if (!inbag.get("REL_OBJID").toString().equals("")) {
					Query<ControlTemplateInfoRels> query = session.createQuery("select ctir from ControlTemplateInfoRels ctir where ctir.objid = :objid ");
					query.setParameter("objid", inbag.get("REL_OBJID").toString());
					List<ControlTemplateInfoRels> list = query.list();
					if (list.size() > 0) {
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
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}
}