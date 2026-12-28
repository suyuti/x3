/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTIVE_PASSIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELETE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MF_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MF_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MODUL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MODULS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MODUL_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MT_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONLINE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUEUE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_LOAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALIDATOR_CLASS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XSL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ZIP_FLAG;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.management.CSV_DEF;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CsvDefAU extends AuroraScreenUI {

	private static final String MSG_PURPOSE = "CSV_MSG_FUNC_DEFINITIONS";

	/**
	 * 
	 * @param inBag input: - serviceName: MKK_COMMON_PROCESS_CSV_MSG_FUNCTIONS
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PROCESS_CSV_MSG_FUNCTIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_PROCESS_CSV_MSG_FUNCTIONS)
	public static CSBag processCsvMsgFunc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		String type = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
		try {
			session = HibernateUtil.getSession();
			if (type.equals(PARAM_KEY_MT_LOAD)) {
				Query<MsgType> query = session.createQuery("select mt from MsgType mt order by mt.msgType ");
				List<MsgType> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					MsgType mt = list.get(i);
					outBag.put(PARAM_KEY_MT_LIST, i, 0, mt.getObjid());
					outBag.put(PARAM_KEY_MT_LIST, i, 0, mt.getMsgType() + " - " + mt.getMsgTypeDesc());
				}
			}
			else if (type.equals(PARAM_KEY_MF_LOAD)) {
				Query<MsgFunction> query = session.createQuery("select mf from MsgFunction mf where mf.msgType.objid = :msgTypeOid order by mf.msgFunction ");
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE_OID, inBag.get(PARAM_KEY_MSG_TYPE_OID).toString());
				List<MsgFunction> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					MsgFunction mf = list.get(i);
					outBag.put(PARAM_KEY_MF_LIST, i, 0, mf.getObjid());
					outBag.put(PARAM_KEY_MF_LIST, i, 0, mf.getMsgFunction());
				}
			}
			else if (type.equals(PARAM_KEY_MODUL_LOAD)) {
				int i = 0;
				Iterator<?> modul = KSPConstants.modulNames.iterator();
				while (modul.hasNext()) {
					String modulName = modul.next().toString();
					outBag.put(PARAM_KEY_MODULS, i, 0, modulName);
					outBag.put(PARAM_KEY_MODULS, i, 1, modulName);
					i++;
				}
			}
			else if (type.equals(PARAM_KEY_SERVICE_LOAD)) {
				String modul = inBag.get(PARAM_KEY_MODUL).toString();
				SP sp = MksServiceRepository.listModulCacheServices(modul);

				for (int i = 0; i < sp.getSize(PARAM_KEY_SERVICES); i++) {
					outBag.put(PARAM_KEY_SERVICES, i, 0, sp.getAsString(PARAM_KEY_SERVICES, i, PARAM_KEY_SERVICE_NAME));
					outBag.put(PARAM_KEY_SERVICES, i, 1, sp.getAsString(PARAM_KEY_SERVICES, i, PARAM_KEY_SERVICE_NAME));
				}
			}
			else if (type.equals(PARAM_KEY_LOAD)) {
				Query<CsvMsgFunction> query = session.createQuery("select cmf from CsvMsgFunction cmf order by cmf.title ");

				int index = 0;
				SP temp = new SP();

				List<CsvMsgFunction> list = query.getResultList();

				if (!list.isEmpty()) {
					for (CsvMsgFunction cmf : list) {
						temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
						temp.put(PARAM_KEY_MSG_FUNC_OID, cmf.getMsgFunctionOid());
						temp = ServiceExecuter.execute(temp);
						if (temp.existsKey(PARAM_KEY_MSG_FUNC_CODE)) {
							outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_MSG_FUNC_CODE, temp.getAsString(PARAM_KEY_MSG_FUNC_CODE));
							outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_MSG_TYPE, temp.getAsString(PARAM_KEY_MSG_TYPE));
						}
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_OBJID, cmf.getObjid());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_MSG_FUNCTION_OID, cmf.getMsgFunctionOid());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_TITLE, cmf.getTitle());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_SERVICE_NAME, cmf.getMksService());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_SERVICE_OID, cmf.getMksService());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_ZIP_FLAG, cmf.getZipFlag());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_VALIDATOR_CLASS_NAME, cmf.getValidatorClassName());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_QUEUE_NAME, cmf.getQueueName());
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_ACTIVE_PASSIVE, ((cmf.getStatus().equals("A")) ? "1" : "0"));
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_ONLINE, StringUtils.equals(cmf.getOnline(), KSPConstants.EVET) ? "1" : "0");
						outBag.put(PARAM_KEY_CSV_LIST, index, PARAM_KEY_XSL, cmf.getXslStyle() != null ? HibernateUtil.clobToString(cmf.getXslStyle()) : "");
						index++;
					}
				}
			}
			else {
				SP spIn = new SP();
				spIn.impose(inBag.expose());

				// Oncelikle mesaj alinma islemi yapilir
				SP spMessOut = null;

				spMessOut = createMessage(inBag, KSPConstants.MANAGE, MSG_PURPOSE);
				spMessOut.put(PARAM_KEY_ORDER_INDEX, 0);

				spIn.putAll(spMessOut);
				if (inBag.existsBagKey(PARAM_KEY_MSG_FUNCTION_OID))
					spIn.put(PARAM_KEY_MSG_FUNCTION_OID, inBag.get(PARAM_KEY_MSG_FUNCTION_OID).toString());

				if (type.equals(PARAM_KEY_SAVE)) {
					CSV_DEF.addCsvMsgFunc(spIn);
				}
				else if (type.equals(PARAM_KEY_DELETE)) {
					CSV_DEF.deleteCsvMsgFunc(spIn);
				}
				else if (type.equals(PARAM_KEY_UPDATE)) {
					CSV_DEF.updateCsvMsgFunc(spIn);
				}

				createSuccessScreenMessage(outBag, spIn.getAsString(PARAM_KEY_MESSAGE_ID));
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;
	}
}
