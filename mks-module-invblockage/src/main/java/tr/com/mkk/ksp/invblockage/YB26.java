/*
 * Created on 13.May.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.invblockage.internal.YBConstants;
import tr.com.mkk.ksp.invblockage.internal.YBUtil;
import tr.com.mkk.ksp.invblokage.orm.AutoBlockage;

/**
 * @author osenkal
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.InvBlockage)
public class YB26 {
	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>YB_CANCEL_OTO_BLOCKAGE_INSTRUCTION <br>
	 * <b>Amac: </b>Otomatik Blokaj talimatı iptal edilir. <br>
	 * <b>Spect: </b>YB26 OTOMATIK BLOKAJ TALİMATI IPTAL
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.YB_CANCEL_OTO_BLOCKAGE_INSTRUCTION, validatorMethod = "processOrder_validate")
	public SP processOrder(SP spIn) throws KSPException {
		SP tmpSP = new SP();
		Session session = null;
		AutoBlockage autoBlockage = null;
		String channel = spIn.getAsString("MSG_CHANNEL");
		if (StringUtils.isNotEmpty(channel) 
		        && (channel.equalsIgnoreCase(String.valueOf(BaseConstants.CHANNEL_PORTAL)) || channel.equalsIgnoreCase(String.valueOf(BaseConstants.CHANNEL_EYATIRIMCI)))) {
			spIn.put("REGISTRY_NO_OID", YBUtil.getInvestorByRegNo(spIn.getAsString("REGISTRY_NO")));
		}

		try {
			session = HibernateUtil.getSession();
			tmpSP.put("MESSAGE_ID", spIn.getAsString("MSG_ID"));
			tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);

			String messageOid = ServiceExecuter.execute(tmpSP).getAsString("MESSAGE_OID");

			String cancelMessageOid = spIn.getAsString("MESSAGE_OID");

			String sqlStr = "from AutoBlockage as autoBlk where autoBlk.msgOid =:msgOid ";

			if (spIn.existsKey("REGISTRY_NO_OID"))
				sqlStr += " and autoBlk.invOid =:invOid ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("msgOid", messageOid);

			if (spIn.existsKey("REGISTRY_NO_OID"))
				query.setParameter("invOid", spIn.getAsString("REGISTRY_NO_OID"));

			List iter = query.list();

			if (iter.size() > 0) {
				autoBlockage = (AutoBlockage) iter.get(0);
				autoBlockage.setCancelMsgOid(cancelMessageOid);
				autoBlockage.setStatus(KSPConstants.IPTAL);
				autoBlockage.setBlockageType(YBConstants.INVESTOR_BLOCKAGE_CANCEL);
				session.save(autoBlockage);
				session.flush();
				spIn.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			}
			else
				spIn.put("ERROR_CODE", ErrorConstants.IVR20_errorCode);

			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

}