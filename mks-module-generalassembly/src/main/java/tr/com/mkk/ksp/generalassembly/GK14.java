package tr.com.mkk.ksp.generalassembly;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS_IP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.generalassembly.orm.GkInfo;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.GeneralAssembly)
public class GK14 {

	/**
	 * <b>Servis adi: </b>GK_CANCEL_GK_INFOS <br>
	 * <b>Amac: </b>Son blokaj kaldırma süresi geçmiş Genel Kurul'ların iptalini
	 * yapar <br>
	 * <b>Spect: </b>-
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GK_CANCEL_GK_INFOS)
	public SP cancelGkInfos(SP spIn) throws KSPException {
		try {
			
			Session session = HibernateUtil.getSession();
			MKKDateTime today = new MKKDateTime(true);
			
			String sql = "update GkInfo gkInfo set gkInfo.status = :statusIP where gkInfo.status = :status and gkInfo.startDate < to_date(:today,'YYYYMMDD')";
			
			Query<GkInfo> query = session.createQuery(sql);
			query.setParameter(QUERY_PARAM_STATUS_IP, KSPConstants.IPTAL);
			query.setParameter(QUERY_PARAM_STATUS, KSPConstants.ONAY);
			query.setParameter(QUERY_PARAM_TODAY, today.toString());
			int updatedRecordCount = query.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, "GK_CANCEL_GK_INFOS adlı servisin Son blokaj kaldırma süresi geçmiş Genel Kurul'ların iptal adeti : " + updatedRecordCount + " message_oid: " + (spIn.existsKey("MSG_ID_OID") ? spIn.getAsString("MSG_ID_OID"):""));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}