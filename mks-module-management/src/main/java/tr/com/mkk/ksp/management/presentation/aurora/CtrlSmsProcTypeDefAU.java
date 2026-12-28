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
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.management.CtrlSmsProcTypeDef;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.ksp.management.orm.ControlSmsProcessType;

public class CtrlSmsProcTypeDefAU extends AuroraScreenUI {

	/**
	 * MKK_MANAGEMENT_CTRLSMS_PROCTYPE_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_CTRLSMS_PROCTYPE_PROCESS)
 public static CSBag ctrlSmsProcTypeDefProcess(CSBag inbag) throws CSException {
		Session session = null;
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		try {
			session = HibernateUtil.getSession();
			if (processType.equals("LOAD")) {
				Query<ControlSmsProcessType> query = session.createQuery("select cspt from ControlSmsProcessType cspt order by cspt.procTypeCode asc ");
				List<ControlSmsProcessType> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					ControlSmsProcessType cspt = list.get(i);
					outbag.put("PT_LIST", i, "OBJID", cspt.getObjid());
					outbag.put("PT_LIST", i, "PROC_TYPE_CODE", cspt.getProcTypeCode());
					outbag.put("PT_LIST", i, "PROC_TYPE_DESC", cspt.getProcTypeDesc());
				}
			}
			else {
				SP spIn = new SP();
				spIn.impose(inbag.expose());

				SP spMessOut = createMessage(inbag, KSPConstants.MANAGE, ManagementConstants.DEF_PURPOSE);
				spIn.putAll(spMessOut);

				if (processType.equals("SAVE")) {
					CtrlSmsProcTypeDef.addProcType(spIn);
				}
				else if (processType.equals("UPDATE")) {
					CtrlSmsProcTypeDef.updateProcType(spIn);
				}
				else if (processType.equals("DELETE")) {
					CtrlSmsProcTypeDef.deleteProcType(spIn);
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