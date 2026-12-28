package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

public class TM104AU extends AuroraScreenUI {

	/**
	 * @servicename MKK_TM104_GET_EMTIA
	 * @return @throws
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM104_GET_EMTIA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM104_GET_EMTIA)
 public static CSBag getEmtia(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			String str = " select emt.objid from Emtia emt " +
					" where emt.emtiaCode = :emtia";
			Query<?> query = session.createQuery(str);
			query.setParameter("emtia", inBag.get("EMTIA").toString());

			List<?> lstEmtia = query.list();
			if (lstEmtia.size() > 0) {
				outBag.put("HAS_RECORD", "1");
				outBag.put("OBJID", lstEmtia.get(0).toString());
			}
			else
				outBag.put("HAS_RECORD", "0");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * emtia giriş, güncelleme, silme Service: MKK_TM104_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM104_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String propose = "";
		try {
			String emtia = inBag.get("EMTIA").toString();
			String emtiaDesc = inBag.get("EMTIA_DESC").toString();
			String process = inBag.get("PROCESS").toString();
			String objid = inBag.get("OBJID").toString();
			SP spin = new SP();
			if (StringUtils.isEmpty(emtia) || StringUtils.isEmpty(emtiaDesc))
				ExceptionHandler.throwCSException("Emtia kodu ve Emtia açıklaması zorunlu alanlardır. ");
			if (StringUtils.equals(SecuritiesConstants.STAT_GIRIS, process)) {
				propose = SecuritiesConstants.PURPOSE_NEW_EMTIA_ENTRY;
				spin.setServiceName(MksServiceEnum.SECURITIES_NEW_EMTIA_ENTRY);
			}
			else if (StringUtils.equals(SecuritiesConstants.STAT_GUNCELLEME, process)) {
				propose = SecuritiesConstants.PURPOSE_UPDATE_EMTIA;
				spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_EMTIA_ENTRY);
			}
			else {
				propose = SecuritiesConstants.PURPOSE_DELETE_EMTIA;
				spin.setServiceName(MksServiceEnum.SECURITIES_DELETE_EMTIA_ENTRY);
			}
			SP spAccess = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, propose);
			spin.putAll(spAccess);
			spin.put("EMTIA", emtia);
			spin.put("EMTIA_DESC", emtiaDesc);
			spin.put("OBJID", objid);
			ServiceExecuter.execute(spin);
			createSuccessScreenMessage(outBag, spAccess.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}