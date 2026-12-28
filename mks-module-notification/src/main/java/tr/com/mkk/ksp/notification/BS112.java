package tr.com.mkk.ksp.notification;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationChannel;
import tr.com.mkk.ksp.notification.internal.constant.InvNotificationPeriod;
import tr.com.mkk.ksp.notification.internal.constant.InvProcType;
import tr.com.mkk.ksp.notification.orm.InvNotificationChoice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Notification)
public class BS112 {

	@RemoteService
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_INSERT_INV_NOTIF_CHOICE)
	public SP insertInvNotifChoiceForPortal(SP inSP) throws KSPException {
		try {

			inSP.setServiceName(MksServiceEnum.CREATE_INV_NOTIFICATION_CHOICE);
			inSP.put("LIMIT", inSP.getAsString("TRANSFER_LIMIT"));
			inSP.put("ECAS_TYPE", inSP.getAsString("NOTIF_TYPE"));
			inSP.put("PERIOD_CODE", InvNotificationPeriod.valueOf(inSP.getAsString("PERIOD_CODE")).getMapValue());
			inSP.put("CHANNEL_CODE", InvNotificationChannel.valueOf(inSP.getAsString("CHANNEL_CODE")).getMapValue());							
					
			if (StringUtils.equals(inSP.getAsString("NOTIF_TYPE"), BSConstants.IKAZ2) || StringUtils.equals(inSP.getAsString("NOTIF_TYPE"), BSConstants.IKAZ1)) {
				inSP.put("FROM_TO_FLAG", BSConstants.FROM_FLAG);
				ServiceExecuter.execute(inSP);
			}
			else if (InvNotificationPeriod.getByMapValue(inSP.getAsString("PERIOD_CODE")).equals(InvNotificationPeriod.MONTHLY)) {			
				inSP.put("ECAS_TYPE",  InvProcType.valueOf(inSP.getAsString("PROC_TYPE_CODE")).getMapValue());			
				inSP.put("FROM_TO_FLAG", BSConstants.FROM_FLAG);
				ServiceExecuter.execute(inSP);
			}
			else {
				throw new KSPException("Uygun notif type bilgisi bulunamadı.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_DELETE_INV_NOTIF_CHOICE)
	public SP deleteInvNotifChoiceForPortal(SP inSP) throws KSPException {
		try {				
			
			inSP.setServiceName(MksServiceEnum.DELETE_INV_NOTIFICATION_CHOICE);
			inSP.put("ECAS_TYPE", inSP.getAsString("NOTIF_TYPE"));
			
			
			inSP.put("CHANNEL_CODE", InvNotificationChannel.getByNotifChannelOid(inSP.getAsString("NOTIF_CHANNEL_OID")).getMapValue());								
			
			if(inSP.existsAndNotBlank("PERIOD_CODE"))
				inSP.put("PERIOD_CODE", InvNotificationPeriod.valueOf(inSP.getAsString("PERIOD_CODE")).getMapValue());
		
			
			if (StringUtils.equals(inSP.getAsString("NOTIF_TYPE"), BSConstants.IKAZ2) || StringUtils.equals(inSP.getAsString("NOTIF_TYPE"), BSConstants.IKAZ1) ) {
				inSP.put("FROM_TO_FLAG", BSConstants.FROM_FLAG);
				ServiceExecuter.execute(inSP);
			}								
			else {
				
				if(inSP.existsKey("PROC_TYPE_CODE"))
					inSP.put("ECAS_TYPE",  InvProcType.valueOf(inSP.getAsString("PROC_TYPE_CODE")).getMapValue());			
				inSP.put("FROM_TO_FLAG", BSConstants.FROM_FLAG);
				ServiceExecuter.execute(inSP);
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.CREATE_INV_NOTIFICATION_CHOICE)
	public SP createInvNotificationChoice(SP inSP) throws KSPException {

		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			String registryNo = inSP.getAsString("REGISTRY_NO");
			String ecasType = inSP.getAsString("ECAS_TYPE");
			
			
			if (InvNotificationPeriod.getByMapValue(inSP.getAsString("PERIOD_CODE")).equals(InvNotificationPeriod.MONTHLY)) {
				if(!inSP.existsKey("FROM_CSV"))
					ecasType = InvProcType.valueOf(inSP.getAsString("PROC_TYPE_CODE")).getMapValue();
			}			
			
			
			String language = inSP.getAsString("LANGUAGE_CODE");
			String period = inSP.getAsString("PERIOD_CODE");
			String channel = inSP.getAsString("CHANNEL_CODE");
			String fromToFlag = inSP.getAsString("FROM_TO_FLAG");					
			BigDecimal limit = new BigDecimal(inSP.getAsString("LIMIT"));

			if (StringUtils.isEmpty(registryNo) || StringUtils.isEmpty(ecasType) || StringUtils.isEmpty(language) || StringUtils.isEmpty(period) || StringUtils.isEmpty(channel)
					|| StringUtils.isEmpty(fromToFlag) || StringUtils.isEmpty(limit.toString()))
				throw new KSPException(ErrorConstants.BS112_errorCode, "İşlem Tipi Ekleme ise Sicil No, ECAS Tipi, Dil, Periyot, Kanal, Gönderen/Alan, Transfer Limiti alanları zorunludur.");

			if (StringUtils.equals(BSConstants.IKAZ2, ecasType) && !StringUtils.equals(BSConstants.FROM_FLAG, fromToFlag))
				throw new KSPException(ErrorConstants.BS116_errorCode, "ECAS Tipi ECAS2 ise Gönderen Alan bilgisi Gönderen olmalıdır.");

			SP spInv = new SP();
			spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			spInv.put("CRI_REG_NO", registryNo);
			spInv.put("INV_STAT", KSPConstants.HEPSI);
			spInv = ServiceExecuter.execute(spInv);
			if (spInv.isEmpty())
				throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");

			Query<?> query = session.createQuery("select inc from InvNotificationChoice inc " +
					"where inc.registryNoOid = :registryNoOid"
					+ " and inc.ecasType = :ecasType"
					+ " and inc.language = :language"
					+ " and inc.period = :period"
					+ " and inc.channel = :channel"
					+ " and inc.fromToFlag = :fromToFlag"
					+ " and inc.limit = :limit ");
			query.setParameter("registryNoOid", spInv.getAsString("INV_OID"));
			query.setParameter("ecasType", ecasType);
			query.setParameter("language", language);
			query.setParameter("period", period);
			query.setParameter("channel", channel);
			query.setParameter("fromToFlag", fromToFlag);
			query.setParameter("limit", limit);
			it = query.iterate();
			if (it.hasNext())
				MkkLogger.log(MkkLevel.INFO, "Aynı kriterlerde tercih bulunmaktadır, yeni tercih eklenmedi.");
			else {
				InvNotificationChoice inc = new InvNotificationChoice();
				inc.setRegistryNoOid(spInv.getAsString("INV_OID"));
				inc.setEcasType(ecasType);
				inc.setLanguage(language);
				inc.setPeriod(period);
				inc.setChannel(channel);
				inc.setFromToFlag(fromToFlag);
				inc.setLimit(limit);
				inc.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.save(inc);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.DELETE_INV_NOTIFICATION_CHOICE)
	public SP deleteInvNotificationChoice(SP inSP) throws KSPException {

		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			String registryNo = inSP.getAsString("REGISTRY_NO");
			String ecasType = inSP.getAsString("ECAS_TYPE");
			String channel = inSP.getAsString("CHANNEL_CODE");
			String fromToFlag = inSP.getAsString("FROM_TO_FLAG");
			String language = inSP.getAsStringNotFound("LANGUAGE_CODE");
			String period = inSP.getAsStringNotFound("PERIOD_CODE");


			if (StringUtils.isEmpty(registryNo))
				throw new KSPException(ErrorConstants.BS114_errorCode, "İşlem Tipi Silme ise Sicil No alanı zorunludur.");

			SP spInv = new SP();
			spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			spInv.put("CRI_REG_NO", registryNo);
			spInv.put("INV_STAT", KSPConstants.HEPSI);
			spInv = ServiceExecuter.execute(spInv);
			if (spInv.isEmpty())
				throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");

			String str = ("update InvNotificationChoice inc " +
					" set inc.cancelMsgIdOid = :cancelMsgIdOid, " +
					" inc.recordStatus = :recordStatus" +
					" where inc.registryNoOid = :registryNoOid ");
			if (StringUtils.isNotEmpty(ecasType))
				str += " and inc.ecasType = :ecasType ";
			if (StringUtils.isNotEmpty(language))
				str += " and inc.language = :language ";
			if (StringUtils.isNotEmpty(period))
				str += " and inc.period = :period ";
			if (StringUtils.isNotEmpty(channel))
				str += " and inc.channel = :channel ";
			if (StringUtils.isNotEmpty(fromToFlag))
				str += " and inc.fromToFlag = :fromToFlag ";

			Query<?> query = session.createQuery(str);

			query.setParameter("registryNoOid", spInv.getAsString("INV_OID"));
			query.setParameter("cancelMsgIdOid", inSP.getAsString("MESSAGE_OID"));
			query.setParameter("recordStatus", KSPConstants.STATUS_DELETED);

			if (StringUtils.isNotEmpty(ecasType))
				query.setParameter("ecasType", ecasType);
			if (StringUtils.isNotEmpty(language))
				query.setParameter("language", language);
			if (StringUtils.isNotEmpty(period))
				query.setParameter("period", period);
			if (StringUtils.isNotEmpty(channel))
				query.setParameter("channel", channel);
			if (StringUtils.isNotEmpty(fromToFlag))
				query.setParameter("fromToFlag", fromToFlag);

			query.executeUpdate();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return new SP();
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_UPDATE_INV_NOTIF_CHOICE)
	public SP updateInvNotifChoice(SP spIn) throws KSPException {
		Iterator<InvNotificationChoice> it = null;
		try {
			if (spIn.existsKey("PASSIVE_TO_ACTIVE")) {
				Session session = HibernateUtil.getSession();

				String newStat = spIn.existsKey("ECAS_NEW_STAT") ? spIn.getAsString("ECAS_NEW_STAT") : BSConstants.IKAZ_AKTIF;
				
				
				StringBuilder queryBuilder = new StringBuilder();
				
				queryBuilder.append("update InvNotificationChoice inv ");
				queryBuilder.append("  set inv.recordStatus = :recordStatus ");
				queryBuilder.append("where inv.registryNoOid = :regNoOid");
				queryBuilder.append("  and inv.ecasType = :ecasType");

				Query<?> query = session.createQuery(queryBuilder.toString());
				
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS, KSPConstants.STATUS_DELETED);
				query.setParameter("regNoOid", getInvRegNoOid(spIn));
				query.setParameter("ecasType", spIn.existsKey("ECAS_TYPE") ? spIn.getAsString("ECAS_TYPE") : BSConstants.IKAZ2);
				
				int result = query.executeUpdate();

				if (BSConstants.IKAZ_AKTIF.equals(newStat) && (result < 1)) {
					throw new KSPException(ErrorConstants.BS038_errorCode, "Yatırımcı bildirim tercihi bulunmamaktadır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.CREATE_DELETE_INV_NOTIFICATION_CHOICE_CSV)
	public SP processCSV(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = "";
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");
			SP orderSP = new SP();
			orderSP.putAll(spin);
			while (csv.readRecord()) {
				try {
					csvRow = csv.getRawRecord();
					orderSP.put("ORDER_INDEX", csv.get(0));
					orderSP.put("REGISTRY_NO", csv.get(1));
					orderSP.put("ECAS_TYPE", csv.get(2));
					orderSP.put("LANGUAGE_CODE", csv.get(3));
					orderSP.put("PERIOD_CODE", csv.get(4));
					orderSP.put("CHANNEL_CODE", csv.get(5));
					orderSP.put("FROM_TO_FLAG", csv.get(6));
					orderSP.put("LIMIT", csv.get(7));
					orderSP.put("FROM_CSV", true);

					if (StringUtils.equals(KSPConstants.STATUS_DELETED, csv.get(8)))
						orderSP.setServiceName(MksServiceEnum.DELETE_INV_NOTIFICATION_CHOICE);
					else
						orderSP.setServiceName(MksServiceEnum.CREATE_INV_NOTIFICATION_CHOICE);
					ServiceExecuter.execute(orderSP);
					MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), orderSP.getAsString("ORDER_INDEX"), csvRow, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e);
					MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), orderSP.getAsString("ORDER_INDEX"), csvRow, e);
				}
			}
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), "1", csvRow, e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

	private static String getInvRegNoOid(SP spIn) throws KSPException {
		if (!spIn.existsAndNotBlank("REGISTRY_NO_OID"))
			return BSUtil.getInvestorByRegNo(spIn.getAsString("REGISTRY_NO"));
		else
			return spIn.getAsString("REGISTRY_NO_OID");
	}
}