package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.EmtiaEntry;

public class TM106AU extends AuroraScreenUI {

	/**
	 * @servicename MKK_TM106_GET_EMTIA_LIST
	 * @return @throws
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM106_GET_EMTIA_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM106_GET_EMTIA_LIST)
 public static CSBag getEmtiaList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			Query<EmtiaEntry> query = session.createQuery("select emt from EmtiaEntry emt where emt.opStat = :opstat");
			query.setParameter("opstat", inBag.get("SELECTION").toString());
			
			List<EmtiaEntry> emtiaEntryList = query.list();
			
			EmtiaEntry emt;
			for (int i = 0; i < emtiaEntryList.size(); i++) {
				emt = emtiaEntryList.get(i);
				outBag.put("TABLE", i, "EMTIA", emt.getEmtiaCode());
				outBag.put("TABLE", i, "EMTIA_DESC", emt.getEmtiaDesc());
				outBag.put("TABLE", i, "OBJID", emt.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * emtia giriş, güncelleme, silme Service: MKK_TM106_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM106_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String purpose = "";
		try {
			String process = inBag.get("PROCESS").toString();
			String selection = inBag.get("SELECTION").toString();
			SP spin = new SP();

			if (StringUtils.equals(SecuritiesConstants.STAT_ONAY, process)) {
				spin.setServiceName(MksServiceEnum.SECURITIES_APPROVE_EMTIA_ENTRY);
				purpose = SecuritiesConstants.PURPOSE_APPROVE_EMTIA;
			}
			else if (StringUtils.equals(SecuritiesConstants.STAT_IPTAL, process)) {
				spin.setServiceName(MksServiceEnum.SECURITIES_CANCEL_EMTIA_ENTRY);
				purpose = SecuritiesConstants.PURPOSE_CANCEL_EMTIA;
			}
			SP spAccess = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			spin.putAll(spAccess);
			spin.put("SELECTION", selection);
			if (inBag.existsBagKey("TABLE")) {
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "CHECK").toBoolean()) {
						spin.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
						ServiceExecuter.execute(spin);
					}
				}
			}

			createSuccessScreenMessage(outBag, spAccess.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
