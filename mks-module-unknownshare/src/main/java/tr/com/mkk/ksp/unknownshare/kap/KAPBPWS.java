package tr.com.mkk.ksp.unknownshare.kap;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;

@Component(name = MksComponent.UnknownShare)
public class KAPBPWS {

	@MksService(serviceName = MksServiceEnum.KAP4_BP_WS_HANDLER)
	public SP dispatcher(SP spin) throws KSPException {
		try {
			String purpose = spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES).split(KSPConstants.KAP_PURPOSE_SEPERATOR)[0];

			KAPBPUtils.checkMandatoryFields(spin, purpose);

			// Iptal Süreci
			if (StringUtils.equals(spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_CANCEL_FLAG), KSPConstants.EVET)) {
				KAPBPCancelProcessWS.cancelProcess(KAPBPMapper.mapSPForCancelProcess(KAPBPMapper.mapSPForCancelProcess(spin)));
				return spin;
			}

			Query<?> query = HibernateUtil.getSession()
					.createQuery(
							"select a.objid from AddDefCodeTrans a, IsinsMic im where a.kapEventId = :eventId and a.oldIsinMicOid = im.objid and im.isin.isin=:isin and a.opStat in (:opStats)");

			query.setParameter("eventId", spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID));
			query.setParameter("isin", spin.getAsString(KSPConstants.KAP_GENERAL_FIELD_ISIN));
			query.setParameterList("opStats", new String[] { KSPConstants.OP_STAT_GIRIS, KSPConstants.OP_STAT_ONAY });

			SP mapSP = KAPBPMapper.mapSP(purpose, spin);

			List<?> list = query.list();
			if (list.isEmpty()) {
				KAPBPAddProcessWS.addProcess(mapSP);
			}
			else {
				String adcObjid = (String) list.get(0);
				mapSP.put(UnknownShareConstants.KAP4_BP_PARAM_ADD_DEF_CODE_TRANS_OID, adcObjid);
				KAPBPUpdateProcessWS.updateProcess(mapSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}