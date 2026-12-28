package tr.com.mkk.ksp.management;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.tvsintegration.orm.SonicJmsMessages;

@Component(name = MksComponent.Management)
public class BistechMessagesControl {

	@MksService(serviceName = MksServiceEnum.SERVICE_MANAGEMENT_UPDATE_MQ_BISTECH_MESSAGES)
	public SP processUpdateSonicBistechMessages(SP inSP) throws KSPException {
		try {
			String sendref = inSP.get("SENDER_REF").toString();
			String objid = inSP.get("OBJID").toString();
			String durum = inSP.get("DURUM").toString();
			String mesajTipi = inSP.get("MESAJ_TIPI").toString();

			Session session = HibernateUtil.getSession();
			
			if (StringUtils.equals(mesajTipi, "BISTECH")) {
				BistechMessages bistechMessage = session.get(BistechMessages.class, objid);

				if (StringUtils.equals(durum, "T")) {
					bistechMessage.setPackageId(null);	
					bistechMessage.setMsgState(KSPConstants.STATUS_T);
					
					if(!inSP.existsAndNotBlank("FILE_NAME")) {											
						bistechMessage.setMsgFuncOid(null);
						bistechMessage.setTxId(null);
					}
				}
				else if (StringUtils.equals(durum, "F"))
					bistechMessage.setMsgState(KSPConstants.STATUS_F);
				else if (StringUtils.equals(durum, "D"))
					bistechMessage.setRecordStatus(KSPConstants.STATUS_DELETED);

				session.update(bistechMessage);
				session.flush();
			}
			else if (StringUtils.equals(mesajTipi, "SONIC")) {
				SonicJmsMessages sonicMessage = session.get(SonicJmsMessages.class, objid);

				if (StringUtils.equals(durum, "T")) {
					sonicMessage.setJmsFlag(KSPConstants.STATUS_T);
					sonicMessage.setPackageId(null);
				}
				else if (StringUtils.equals(durum, "F"))
					sonicMessage.setJmsFlag(KSPConstants.STATUS_F);
				else if (StringUtils.equals(durum, "D"))
					sonicMessage.setRecordStatus(KSPConstants.STATUS_DELETED);

				session.update(sonicMessage);
				session.flush();
			}

			if (!StringUtils.equals(durum, "F") && StringUtils.isNotEmpty(sendref)) {
				// Delete all related notif operations
				ManagementUtil.deleteNotifOperations(sendref);

				// Delete all related notifications
				ManagementUtil.deleteNotifications(sendref);

				// Delete related messages
				ManagementUtil.deleteMessages(sendref);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}