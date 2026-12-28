package tr.com.mkk.ksp.trade;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.StatelessSession;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.MessageDetail;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.orm.NotifOperation;
import tr.com.mkk.ksp.notification.orm.Notification;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.TradePackages;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class TradePackage implements KSPConstants {
	/**
	 * Add new package to database TradePackages tablosuna tek bir kay?t atar.
	 * 
	 * @param spin
	 * @throws KSPException SERVICE AS_NEW_TRADEPACKAGE
	 */
	@MksService(serviceName = MksServiceEnum.AS_NEW_TRADEPACKAGE)
	public SP newTradePackage(SP spin) throws KSPException {
		StatelessSession session = null;
		Transaction transaction = null;
		SP spOut = new SP();
		try {
			SP spTradePackage = spin.get("SP_TRADE_PACKAGE").toSP();

			session = HibernateUtil.getStatelessSession();
			transaction = session.beginTransaction();
			TradePackages tradePackage = new TradePackages();
			tradePackage.setMessageOid(spin.getAsString("MSG_OID"));
			tradePackage.setSettlementDate(spin.getAsString("SETTLEMENT_DATE"));
			if (spin.existsAndNotEmpty("MBR_OID"))
				tradePackage.setMbrOid(spin.getAsString("MBR_OID"));
			if (spin.existsAndNotEmpty("ISINMIC_OID"))
				tradePackage.setIsinMicOid(spin.getAsString("ISINMIC_OID"));

			tradePackage.setOrderCount(spin.get("ORDER_COUNT").toBigDecimal());
			tradePackage.setIsProcessed("N");
			tradePackage.setContent(HibernateUtil.stringToClob(new StringBuilder("").append(spTradePackage.expose()).toString()));
			session.insert(tradePackage);
			transaction.commit();
			
			spTradePackage.put("TRADE_PACKAGE_OID", tradePackage.getObjid());

			// Eger otomatik islenmesi tercih edilirse Paketlerin elle
			// calistirilmasina gerek kalmadan calismaya devam edecktir eskisi
			// gibi Veri tabanında da paketler olusacaktir.
			String sTradePackagePreference = CacheUtil.getGeneralParamValue("TRADE_PACKAGE_AUTO_EXECUTE","Y");

			if (sTradePackagePreference.equals("Y")) {
				spTradePackage.put("OBJID", tradePackage.getObjid());
				spTradePackage.setServiceName(MksServiceEnum.AS_EXECUTE_ONE_TRADEPACKAGE);
				ServiceExecuter.execute(spTradePackage);
			}

			spOut.put("TRADE_PACKAGE_OID", tradePackage.getObjid());
		}
		catch (Exception e) {
			if(transaction != null)
				transaction.rollback();
			ExceptionHandler.throwException(e);
		}finally {
			HibernateUtil.closeStatelessSession(session);
		}
		
		return spOut;
	}

	/*
	 * Execute one package TradePackages tablosundaki ilgili kaydı işler. isler Lock koyar Kaydi isler. isProcecced='Y' yapar.
	 */
	@MksService(serviceName = MksServiceEnum.AS_EXECUTE_ONE_TRADEPACKAGE)
	public SP executeTradePackage(SP spin) throws KSPException {
		Session session = null;
		TradePackages tradePackage;
		try {
			session = HibernateUtil.getSession();
			if (spin.existsKey("OBJID"))
				tradePackage = session.get(TradePackages.class, spin.getAsString("OBJID"));
			else
				throw new KSPException(ErrorConstants.SYS0_errorCode, "ilgili Paket Bulunmadı. Objid:" + spin.getAsString("OBJID"));
			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(tradePackage);
			session.refresh(tradePackage);
			if (tradePackage.getIsProcessed().equals(KSPConstants.EVET))
				throw new KSPException(ErrorConstants.SYS0_errorCode, "ilgili Paket Zaten işlenmiştir. Objid:" + spin.getAsString("OBJID"));

			MkkLogger.log(MkkLevel.INFO, "TradePackage_executeTradePackage TRADE_PACKAGE_OID: " + spin.getAsString("OBJID") + " işlenecek...");

			SP spPackage = new SP();

			spPackage.impose(HibernateUtil.clobToString(tradePackage.getContent()).toCharArray());

			spPackage.put("TRADE_PACKAGE_OID", spin.getAsString("OBJID"));

			ServiceExecuter.executeInQueue(spPackage, JMSConstants.WEBLOGIC_JMS_TRADE_QUEUE);

			HibernateUtil.evict(tradePackage);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/*
	 * Update a package flag isProcessed field can be Y(Yes), E(Error) TradePackages tablosundaki kaydi islendi mi ya da hata mi aldi diye günceller. lock koyar ki tabloya baska kimse isleyemesin.
	 */
	@MksService(serviceName = MksServiceEnum.AS_TRADEPACKAGE_UPDATE)
	public SP updateTradePackage(SP spin) throws KSPException {
		Session session = null;
		TradePackages tradePackage;
		try {
			session = HibernateUtil.getSession();
			if (spin.existsKey("OBJID")) {
				Query<?> query = session.createQuery("select tp from TradePackages tp where tp.objid = :objid");
				query.setParameter("objid", spin.getAsString("OBJID"));
				List<?> lstTradePackage = query.list();
				if (lstTradePackage.isEmpty())
					throw new KSPException(ErrorConstants.SYS0_errorCode, "ilgili Paket Bulunmadı. Objid:" + spin.getAsString("OBJID"));
				else
					tradePackage = (TradePackages) lstTradePackage.get(0);
			}
			else
				throw new KSPException(ErrorConstants.SYS0_errorCode, "ilgili Paket Bulunmadı. Objid:" + spin.getAsString("OBJID"));

			if (tradePackage.getIsProcessed().equals(KSPConstants.EVET))
				throw new KSPException(ErrorConstants.SYS0_errorCode, "ilgili Paket Zaten işlenmiştir. Objid:" + spin.getAsString("OBJID"));

			tradePackage.setIsProcessed(spin.getAsString("IS_PROCESSED"));

			if (spin.existsKey("ERROR_DESC")) {
				String errorDesc = spin.getAsString("ERROR_DESC");
				if (errorDesc.length() > 1023)
					errorDesc = errorDesc.substring(0, 1023);
				
				tradePackage.setErrorDesc(errorDesc);
			} // Hata da kayit edilir.

			session.update(tradePackage);
			session.flush();

			if (spin.existsKey("MAKE_NOTIF") && spin.get("MAKE_NOTIF").toBoolean())
				TradeUtil.makeNotification(spin, spin.getAsString("ERROR_CODE"), spin.getAsString("ERROR_DESC"), "", spin.getAsString("MSG_ID_OID"), KSPConstants.ALIM_SATIM, "",
						TradeConstants.AS_TRADEPACKAGE_UPDATE_MSG_FUNCTION, "", "", false, null);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/*
	 * İlgili Paketin XS002,XS003,XS004 ve SYS0 bildirimlerini sistemden siler.
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.AS_TRADEPACKAGES_DELETE_NOTIFS_WITH_ERRORS)
	public SP deleteNotificationsWithErrors(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String senderReference = spin.getAsString("SENDER_REFERENCE");
			String msgSeqNo = spin.getAsString("MSG_SEQ_NO_LIST");
			String msgIdOid = spin.getAsString("MSG_ID_OID");

			StringBuilder notifQueryBuilder = new StringBuilder();
			notifQueryBuilder.append("select n from Notification n");
			notifQueryBuilder.append(" where n.senderReference =:senderReference");
			notifQueryBuilder.append("   and n.msgSeqNo in (:msgSeqNo)");
			notifQueryBuilder.append("   and n.msgIdOid =:msgIdOid");
			notifQueryBuilder.append("   and n.errorCodeOid in (select objid from ErrorCode e where e.errorCode in(:pErrorCodes))");
			Query<Notification> queryNotification = session.createQuery(notifQueryBuilder.toString());
			Query<NotifOperation> queryOperations = session.createQuery("select nop from NotifOperation nop where nop.notificationOid=:notifOid");

			// System Errors
			List<Notification> lstNotifications;
			List<NotifOperation> opList;

			List<String> errorCodes = TradeUtil.getSystemErrorCodes();

			String[] msgSeqNoList = msgSeqNo.split(",");
			int msgSeqNoSize = msgSeqNoList.length;
			String msgSeqNoPiece[] = null;
			String notificationOid = "";
			int index = 0;

			do {
				msgSeqNoPiece = Arrays.copyOfRange(msgSeqNoList, index * 500, msgSeqNoSize > ((index + 1) * 500) ? ((index + 1) * 500) : msgSeqNoSize);

				// Delete Notification records
				queryNotification.setParameter("senderReference", senderReference);
				queryNotification.setParameter("msgIdOid", msgIdOid);
				queryNotification.setParameterList("msgSeqNo", msgSeqNoPiece);
				queryNotification.setParameterList("pErrorCodes", errorCodes);
				lstNotifications = queryNotification.list();
				if (lstNotifications.isEmpty())
					MkkLogger.log(MkkLevel.INFO, "SenderReference: " + senderReference + " msgSeqNo: " + msgSeqNo + " msgIdOid: " + msgIdOid + " icin silinecek NOTIFICATIONS yok.");

				for (Notification notification : lstNotifications) {
					notification.setRecordStatus(KSPConstants.STATUS_DELETED);
					notificationOid = notification.getObjid();
					MkkLogger.log(MkkLevel.INFO,
							"SenderReference: " + senderReference + " msgSeqNo: " + msgSeqNo + " msgIdOid: " + msgIdOid + " icin silinecek NOTIFICATIONS objid: " + notificationOid);

					EntityUtil.saveOrUpdateEntity(notification);
					session.flush();
					HibernateUtil.evict(notification);

					// Delete NotifOperation records
					queryOperations.setParameter("notifOid", notificationOid);
					opList = queryOperations.list();
					for (NotifOperation nop : opList) {
						nop.setRecordStatus(KSPConstants.STATUS_DELETED);
						EntityUtil.saveOrUpdateEntity(nop);
						session.flush();
						HibernateUtil.evict(nop);
					}
				}


				session.flush();

				index++;
			}
			while ((index * 500) < msgSeqNoSize);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.AS_TRADEPACKAGES_DELETE_MSG_DETAILS_WITH_ERRORS)
	public SP deleteMsgDetailsWithErrors(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String msgSeqNo = spin.getAsString("MSG_SEQ_NO_LIST");
			String msgIdOid = spin.getAsString("MSG_ID_OID");

			StringBuilder msgDetailQueryBuilder = new StringBuilder();
			msgDetailQueryBuilder.append("select md from MessageDetail md");
			msgDetailQueryBuilder.append(" where md.msgSeqNo in (:msgSeqNo)");
			msgDetailQueryBuilder.append("   and md.msgIdOid = :msgIdOid");
			msgDetailQueryBuilder.append("   and md.errorCodeOid != (select objid from ErrorCode e where e.errorCode=:errorCode)");

			Query<MessageDetail> queryMsgDetails = session.createQuery(msgDetailQueryBuilder.toString());
			List<MessageDetail> msgDetailList;
			String[] msgSeqNoList = msgSeqNo.split(",");
			int msgSeqNoSize = msgSeqNoList.length;
			String msgSeqNoPiece[] = null;
			int index = 0;
			Long messageDetailMsgSeqNoList[] = null;

			do {
				msgSeqNoPiece = Arrays.copyOfRange(msgSeqNoList, index * 500, msgSeqNoSize > ((index + 1) * 500) ? ((index + 1) * 500) : msgSeqNoSize);

				// Delete MessageDetail records
				messageDetailMsgSeqNoList = new Long[msgSeqNoPiece.length];
				for (int i = 0; i < msgSeqNoPiece.length; i++) {
					try {
						messageDetailMsgSeqNoList[i] = Long.parseLong(msgSeqNoPiece[i]);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "TradePackage_deleteMsgDetailsWithErrors", e);
					}
				}

				queryMsgDetails.setParameter("errorCode", ErrorConstants._0000_errorCode);
				queryMsgDetails.setParameter("msgIdOid", msgIdOid);
				queryMsgDetails.setParameterList("msgSeqNo", messageDetailMsgSeqNoList);
				msgDetailList = queryMsgDetails.list();

				if (msgDetailList.isEmpty())
					MkkLogger.log(MkkLevel.INFO, " msgSeqNo: " + msgSeqNo + " msgIdOid: " + msgIdOid + " icin silinecek MESSAGE_DETAILS yok.");

				for (MessageDetail messageDetail : msgDetailList) {
					messageDetail.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(messageDetail);
				}

				session.flush();

				index++;
			}
			while ((index * 500) < msgSeqNoSize);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	
	/**
	 * @param spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS_VALIDATE_AND_EXECUTE_TRADEPACKAGE)
	public SP validateAndExecuteTradePackage(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String isinCode;
			String memberId;
			String memberValidationCode;
			String isinMicValidationCode;
			SP isinValidationSP;
			SP memberValidationSP;
			Set<String> memberSet = new HashSet<>();
			HashMap<String, String> memberCache = new HashMap<>();
			HashMap<String, String> isinMicCache = new HashMap<>();
			
			String packageOid = spin.getAsString("TRADE_PACKAGE_OID");
			TradePackages tradePackage = session.get(TradePackages.class, packageOid);
			
			// Get package content
			SP packageSP = new SP();
			packageSP.impose(HibernateUtil.clobToString(tradePackage.getContent()).toCharArray());
			
			// Set params from package content
			String msgType = packageSP.getAsString("MSG_TYPE");
			String purpose = packageSP.getAsString("purpose");
			String userType = packageSP.getAsString("USER_TYPE");
			
			SP tradeBlock = packageSP.get("tradeBlock").toSP();
			
			for (int i = 0; i < tradeBlock.getSize("LIST"); i++) {
				memberId = tradeBlock.getAsString("LIST", i, "intInstCode");
				memberValidationCode = tradeBlock.getAsString("LIST", i, "MEMBER_VALIDATION_CODE");
				isinCode = tradeBlock.getAsString("LIST", i, "isinKod");
				isinMicValidationCode = tradeBlock.getAsString("LIST", i, "ISIN_MIC_VALIDATION_CODE");

				// For finding AK Accounts 
				memberSet.add(memberId);
				
				// Only failed records validated again !
				if(!memberValidationCode.equals(ErrorConstants._0000_errorCode)) {
					if (!memberCache.containsKey(memberId)) {
						try {
							memberValidationSP = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(memberId, userType, msgType, purpose, SENDER, MICS_XIST);
							// success verification
							memberCache.put(memberId, ErrorConstants._0000_errorCode);
							memberCache.put(memberId + "_OID", memberValidationSP.getAsString("MBR_OID"));
						}
						catch (KSPException e) {
							memberCache.put(memberId, e.getCode());
							memberCache.put(memberId + "_OID", "");
						}
					}

					tradeBlock.put("LIST", i, "MEMBER_VALIDATION_CODE", memberCache.get(memberId));
					tradeBlock.put("LIST", i, "MEMBER_OID", memberCache.get(memberId + "_OID"));
				}
				
				// Only failed records validated again !
				if(!isinMicValidationCode.equals(ErrorConstants._0000_errorCode)) {
					if (!isinMicCache.containsKey(isinCode)) {
						try {
							isinValidationSP = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isinCode, MICS_XIST, userType, msgType, purpose);
							isinMicCache.put(isinCode, ErrorConstants._0000_errorCode);
							isinMicCache.put(isinCode + "_OID", isinValidationSP.getAsString("ISIN_MIC_OID"));
						}
						catch (KSPException e) {
							isinMicCache.put(isinCode, e.getCode());
							isinMicCache.put(isinCode + "_OID", "");
						}
					}

					tradeBlock.put("LIST", i, "ISIN_MIC_VALIDATION_CODE", isinMicCache.get(isinCode));
					tradeBlock.put("LIST", i, "ISIN_MIC_OID", isinMicCache.get(isinCode + "_OID"));
				}
			}
			
			// Loop againg for setting up-to-date AKHATAP values
			HashMap<String, String> cacheHatasizAK = TradeUtil.getHatasizAK(memberSet);
			
			for (int i = 0; i < tradeBlock.getSize("LIST"); i++) {
				memberId = tradeBlock.getAsString("LIST", i, "intInstCode");
				
				if (cacheHatasizAK.containsKey(memberId)) {
					tradeBlock.put("LIST", i, "AK_PORTFOY", cacheHatasizAK.get(memberId));
					tradeBlock.put("LIST", i, "AK_PORTFOY_STAT", true);
				}
				else {
					tradeBlock.put("LIST", i, "AK_PORTFOY", "");
					tradeBlock.put("LIST", i, "AK_PORTFOY_STAT", false);
				}
			}

			packageSP.put("tradeBlock", tradeBlock);
			
			// Delete message details for current package
			SP deleteMsgDetailsSP = new SP();
			deleteMsgDetailsSP.put("SENDER_REFERENCE", packageSP.getAsString("SENDER_REFERENCE"));
			deleteMsgDetailsSP.put("MSG_ID_OID", tradePackage.getMessageOid());
			deleteMsgDetailsSP.put("MSG_SEQ_NO_LIST", StringUtils.removeEnd(tradeBlock.getAsString("msgSeqNoList"), ","));
			deleteMsgDetailsSP.setServiceName(MksServiceEnum.AS_TRADEPACKAGES_DELETE_MSG_DETAILS_WITH_ERRORS);
			ServiceExecuter.execute(deleteMsgDetailsSP);
			MkkLogger.log(MkkLevel.INFO, "validateAndExecuteTradePackage >> TRADE_PACKAGE_OID: " + tradePackage.getObjid() + " : messageDetails deleted.");
			
			// Create new package and execute it
			SP spNewTradePackage = new SP();
			spNewTradePackage.setServiceName(MksServiceEnum.AS_NEW_TRADEPACKAGE);
			spNewTradePackage.put("MSG_OID", tradePackage.getMessageOid());
			spNewTradePackage.put("SETTLEMENT_DATE", tradePackage.getSettlementDate());
			spNewTradePackage.put("ORDER_COUNT", tradePackage.getOrderCount());
			spNewTradePackage.put("SP_TRADE_PACKAGE", packageSP);
			SP spOut = ServiceExecuter.execute(spNewTradePackage);
			
			MkkLogger.log(MkkLevel.INFO, "validateAndExecuteTradePackage >> New package has been created and executed. TRADE_PACKAGE_OID: " + spOut.getAsStringNotFound("TRADE_PACKAGE_OID"));
			
			// Delete old package
			tradePackage.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(tradePackage);
			session.flush();
			
			MkkLogger.log(MkkLevel.INFO, "validateAndExecuteTradePackage >> Old package has been deleted. TRADE_PACKAGE_OID: " + tradePackage.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

}