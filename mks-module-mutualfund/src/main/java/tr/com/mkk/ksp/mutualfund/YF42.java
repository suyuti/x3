package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NEW_FLAG;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF42 {

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF42_PROCESS_ISIN_NOTIFY)
	public SP processIsinNotify(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String isin = spin.getAsString(PARAM_KEY_ISIN);
			String orderIndex = spin.getAsString(PARAM_KEY_ORDER_INDEX);

			if (StringUtils.equals("0", spin.getAsString(PARAM_KEY_INDEX))) {
				Query<?> updateStmt = session.createQuery("update FonDesc set tefasFlag = :newFlag where recordStatus = 'A' ");
				updateStmt.setParameter(QUERY_PARAM_NEW_FLAG, MutualFundConstants.N_FLAG);

				int updatedRecordCount = updateStmt.executeUpdate();
				MkkLogger.log(MkkLevel.INFO, "processIsinNotify >> " + updatedRecordCount + " record(s) updated");
			}

			SP notifSP = new SP();
			notifSP.putAll(spin);
			notifSP.put(PARAM_KEY_TYPE, KSPConstants.YATIRIM_FONU);
			notifSP.remove(PARAM_KEY_MSG_FUNCTION_OID);

			SP isinSp = MutualFundUtil.getIsin(isin);
			if (isinSp.isEmpty()) {
				notifSP.put(PARAM_KEY_PURPOSE, MutualFundConstants.PURPOSE_TEFAS_LACK_ISIN);
				MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, orderIndex, ErrorConstants.H049_errorCode,
				        new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[]
				        { isin }).getSimpleMessage());
			}
			else {
				Query<FonDesc> query = session.createQuery("select fd from FonDesc fd where fd.isin.isin = :isin ");
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISIN, isin);
				List<FonDesc> list = query.list();
				if (!list.isEmpty()) {
					FonDesc fd = list.get(0);
					if (fd.getTefasFlag().equals(MutualFundConstants.N_FLAG)) {
						fd.setTefasFlag(MutualFundConstants.Y_FLAG);
						session.update(fd);
						session.flush();
					}
				}
				else {
					notifSP.put(PARAM_KEY_PURPOSE, MutualFundConstants.PURPOSE_FONDESC_LACK_ISIN);
					MutualFundUtil.makeNotification(notifSP, orderIndex, ErrorConstants._0000_errorCode, "");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}