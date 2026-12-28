package tr.com.mkk.ksp.common.mdb;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_RUN_DETAIL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_RUN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUSINESS_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_RC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ERROR_ROWS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_HEADER_ROWS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEFERRED_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE_FOR_DEAD_QUEUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC_FOR_DEAD_QUEUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PROCESSED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_JMS_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_JMS_REDELIVERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_QUEUE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TID;

import javax.annotation.Resource;
import javax.ejb.EJBException;
import javax.ejb.MessageDrivenContext;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;
import javax.jms.Queue;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.orm.CsvContent;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.core.annotations.JMSXDelivery;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksRedeliveryParam;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@JMSXDelivery
public class DefaultMDB implements MessageListener {

	/**
	 * Gelen SP mesajini yeni transaction'da ServiceExecuter'la çalıştırır. Bir cok kuyruk bu sekilde calistigi icin; bu sinif, farkli bir calisma mantigi olmayan kuyruklarda kullanilmak uzere yazildi.
	 * 
	 * @author memek
	 * @ex-author iaydemir
	 */
	@Resource
	MessageDrivenContext context = null;

	/**
	 * Kuyruga dusen SP mesajlarini isler
	 * 
	 * @param message : SP mesaji
	 */
	@Override
	public void onMessage(Message message) {
		Exception ex = null;
		SP messageSP = new SP();
		String logPrefix = "";
		try {
			if (!controlJmsXDelivery(message))
				return;

			long startTime = System.currentTimeMillis();
			
			String queueName = "";
			if (message.getJMSDestination() instanceof Queue)
				queueName = ((Queue) message.getJMSDestination()).getQueueName();
			else
				MkkLogger.log(MkkLevel.WARN, "Destination must be queue!! ");
			
			if(queueName.contains("!"))
				queueName = queueName.substring(queueName.indexOf("!") + 1);
			
			if (message instanceof ObjectMessage) {
				// mesaji alinir
				ObjectMessage objectMessage = (ObjectMessage) message;
				String tid = objectMessage.getStringProperty(PARAM_KEY_TID) == null ? "" : objectMessage.getStringProperty(PARAM_KEY_TID);
				
				messageSP = (SP) objectMessage.getObject();
				messageSP.put(PARAM_KEY_JMS_REDELIVERY_COUNT, message.getIntProperty(JMSConstants.JMS_XDELIVERY_COUNT));
				messageSP.put(PARAM_KEY_JMS_MESSAGE_ID      , objectMessage.getJMSMessageID());

				// Generate logPrefix
				logPrefix = generateLogPrefix(messageSP, tid, queueName);
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "mesaj işlenmeye başlıyor...");

				boolean willBeExecuted = beforeServiceExecution(logPrefix, message, messageSP, queueName);
				// yeni transaction icinde calistilir
				if (willBeExecuted) {
					if (messageSP.existsAndNotBlank(PARAM_KEY_PROCESS_PACKAGE_OID)) {
						SP responseSP = PackageUtil.updatePackageStatusInNewTx(messageSP.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID), KSPConstants.STATUS_CODE_WORKING);
						if (responseSP.existsKey(PARAM_KEY_IS_PROCESSED)) {
							MkkLogger.log(MkkLevel.FATAL, logPrefix + "Paketlenen data daha once islendigi icin yeniden isletilmedi. PROCESS_PACKAGE_OID: " + messageSP.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID));
							return;
						}

						// If Package content is SP
						Object packageObj = PackageUtil.getPackageContent(messageSP.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID));
						if (packageObj instanceof SP)
							messageSP.putAll((SP) packageObj);
					}

					SP spOut;
					if (messageSP.existsAndNotBlank(KSPConstants.EXECUTE_WITH_BATCH))
						spOut = ServiceExecuter.executeBatchInNewTx(messageSP);
					else if (messageSP.existsAndNotBlank(KSPConstants.EXECUTE_WITH_TVS))
						spOut = ServiceExecuter.executeTVSInNewTx(messageSP);
					else if (messageSP.existsAndNotBlank(KSPConstants.EXECUTE_WITH_REPORT))
						spOut = ServiceExecuter.executeReportInNewTx(messageSP);
					else if (messageSP.existsAndNotBlank(KSPConstants.EXECUTE_WITH_LONG))
						spOut = ServiceExecuter.executeLongInNewTx(messageSP);
					else
						spOut = ServiceExecuter.executeInNewTx(messageSP);

					if (messageSP.existsAndNotBlank(PARAM_KEY_PROCESS_PACKAGE_OID)) {
						String statusCode = KSPConstants.STATUS_CODE_SUCCESS;
						String errorCode = ErrorConstants._0000_errorCode;
						if (spOut.existsAndNotBlank(PARAM_KEY_PACKAGE_STATUS))
							statusCode = spOut.getAsString(PARAM_KEY_PACKAGE_STATUS);

						if (spOut.existsAndNotBlank(PARAM_KEY_ERROR_CODE))
							errorCode = spOut.getAsString(PARAM_KEY_ERROR_CODE);

						PackageUtil.updatePackageStatusInNewTx(messageSP.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID), statusCode, errorCode);
					}

					if (spOut != null && spOut.existsAndNotBlank(PARAM_KEY_RUN_DETAIL))
						messageSP.put(PARAM_KEY_RUN_DETAIL, spOut.get(PARAM_KEY_RUN_DETAIL));
				}
				else
					MkkLogger.log(MkkLevel.WARN, logPrefix + "beforeServiceExecution koşulu nedeniyle çalıştırılmadı !!");

				afterServiceExecution(message, messageSP, queueName);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "mesaj başarıyla işlendi. Toplam süre: " + (System.currentTimeMillis() - startTime) + " msn");
			}
			else
				MkkLogger.log(MkkLevel.ERROR, logPrefix + "Message is not an ObjectMessage !!");
		}
		catch (KSPException e) {
			ex = e;
			handleKSPException(logPrefix, message, messageSP, e);
		}
		catch (JMSException e) {
			ex = e;
			handleJMSException(logPrefix, messageSP, e);
		}
		catch (RuntimeException e) {
			ex = e;
			handleRuntimeException(logPrefix, messageSP, e);
		}
		finally {
			if (ex != null) {
				try {
					if (messageSP.existsAndNotBlank(PARAM_KEY_PROCESS_PACKAGE_OID)) {
						String errorCode = KSPException.getErrorCodeForCause(ex);
						
						PackageUtil.updatePackageStatusInNewTx(messageSP.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID), !message.getJMSRedelivered() ? KSPConstants.STATUS_CODE_ERROR : KSPConstants.STATUS_CODE_REDELIVERY, errorCode);
					}
					
					if (messageSP.existsKey(PARAM_KEY_BATCH_RUN_DETAIL_OID) || messageSP.existsKey(PARAM_KEY_BATCH_RUN_OID)) {
						SP runDetailSP = updateBatchExecutionHistory(messageSP.getAsStringNotFound(PARAM_KEY_BATCH_RUN_OID), 
								messageSP.getAsStringNotFound(PARAM_KEY_BATCH_RUN_DETAIL_OID), 
								getRunDetailStr(messageSP, ex), 
								"0", 
								messageSP.getAsStringNotFound(PARAM_KEY_JMS_MESSAGE_ID));
						
						messageSP.putAll(runDetailSP);
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "Package operations failed !!", e);
				}
			}
		}
	}

	/**
	 * onMessage metodunda SP serviste islendikten sonra calisir. Bu metodun calisabilmesi icin Servis'ten hata alinmamis olmasi gerekir. Hatalar handle.. metodlarina düser Default olarak bosdur.
	 * 
	 * @param message
	 * @param spin
	 * @param queueName
	 * @throws JMSException
	 */
	public void afterServiceExecution(Message message, SP spin, String queueName) throws KSPException {
		logForBatchServiceExecution(spin, "2");
	}

	/**
	 * onMessage metodunda SP servise gonderilmeden once calisir. Default olarak bosdur.
	 * @param spin
	 * @throws JMSException
	 */
	protected void logForBatchServiceExecution(SP spin, String status) throws KSPException {
		if (spin.existsKey(PARAM_KEY_BATCH_RUN_OID)) {
			SP runDetailSP = updateBatchExecutionHistory(spin.getAsString(PARAM_KEY_BATCH_RUN_OID), "", getRunDetailStr(spin, null), status, spin.getAsString(PARAM_KEY_JMS_MESSAGE_ID));
			spin.putAll(runDetailSP);
		}
	}

	/**
	 * onMessage metodunda SP servise gonderilmeden once calisir. Default olarak bosdur.
	 * @param message
	 * @param spin
	 * 
	 * @throws JMSException
	 */
	protected boolean beforeServiceExecution(String logPrefix, Message message, SP spin, String queueName) throws KSPException {
		logForBatchServiceExecution(spin, "1");
		setCSVContent(logPrefix, spin);
		
		return checkQueueIsDeferred(message, spin);
	}

	public boolean controlJmsXDelivery(Message message) throws JMSException {
		boolean control = true;
		try {
			int jmsXDeliveryCount = message.getIntProperty(JMSConstants.JMS_XDELIVERY_COUNT);
			JMSXDelivery defaultJMSXDelivery = DefaultMDB.class.getAnnotation(JMSXDelivery.class);
			boolean check = defaultJMSXDelivery.check();
			MksRedeliveryParam redeliveryParam = defaultJMSXDelivery.redeliveryParam();
			GeneralParam gp = CacheUtil.getGeneralParamByKeyCode(redeliveryParam.name() + JMSConstants.REDELIVERY_LIMIT);
			int jmsXDeliveryLimit = gp == null ? defaultJMSXDelivery.limit() : Integer.parseInt(gp.getKeyValue());
			JMSXDelivery customJMSXDelivery = getClass().getAnnotation(JMSXDelivery.class);
			if (customJMSXDelivery != null) {
				check = customJMSXDelivery.check();
				redeliveryParam = customJMSXDelivery.redeliveryParam();
				gp = CacheUtil.getGeneralParamByKeyCode(redeliveryParam.name() + JMSConstants.REDELIVERY_LIMIT);
				jmsXDeliveryLimit = gp == null ? customJMSXDelivery.limit() : Integer.parseInt(gp.getKeyValue());
			}

			if (check) {
				if (jmsXDeliveryCount <= jmsXDeliveryLimit) {
					control = true;
				}
				else {
					if (message instanceof ObjectMessage) {
						ObjectMessage objectMessage = (ObjectMessage) message;
						String tid = objectMessage.getStringProperty(PARAM_KEY_TID);
						SP spin = (SP) objectMessage.getObject();
						spin.put(PARAM_KEY_JMS_MESSAGE_ID, objectMessage.getJMSMessageID());
						spin.put(PARAM_KEY_JMS_REDELIVERY_COUNT, message.getIntProperty(JMSConstants.JMS_XDELIVERY_COUNT));
						if (spin.getFaultServiceNameEnum() != null) {
							spin.setServiceName(spin.getFaultServiceNameEnum());
							ServiceExecuter.execute(spin);
							if (tid != null) {
								MkkLogger.log(MkkLevel.INFO, "<s>" + spin.getFaultServiceNameEnum() + "</s><tid>" + tid + "</tid> mesaj islenerek sonlaniyor..");
							}
						}
						else {
							spin.put("DEAD_MESSAGE_JMS_MESSAGE_ID", message.getJMSMessageID());
							spin.put("OLD_SERVICE_NAME", spin.getServiceName());
							spin.setServiceName(MksServiceEnum.SERVICE_EXECUTE_DEAD_QUEUE_MESSAGE);
							SP deadQueueOutSP = ServiceExecuter.executeInNewTx(spin);
							if (tid != null) {
								String msgIdOid = "";
								if (spin.existsKey("MESSAGE_OID"))
									msgIdOid = spin.getAsString("MESSAGE_OID");

								MkkLogger.log(MkkLevel.INFO, "DefaultMDB >> JMSXDeliveryCount: " + jmsXDeliveryCount + " DEAD_QUEUE_MESSAGE_OID: "
										+ (deadQueueOutSP.existsKey("DEAD_QUEUE_MESSAGE_OID") ? deadQueueOutSP.getAsString("DEAD_QUEUE_MESSAGE_OID") : ""));

								if (spin.getAsString("OLD_SERVICE_NAME").equals(MksServiceEnum.INST_ADD_BALANCE_LOG.toString())) {
									MkkLogger.log(MkkLevel.FATAL,
											"INST_ADD_BALANCE_LOG servisi log olusturamadi !! \n\n " + "<tid>" + tid + "</tid> JMS_MESSAGE_ID_ERR..: " + spin.getAsString(PARAM_KEY_JMS_MESSAGE_ID)
													+ " messageOid..: " + msgIdOid + "\n\n SP icerigi: \n" + XmlUtil.formatXMLContent(spin.convertSPToXml()) + " \n\n " +  " Ek bilgi; purpose: " + spin.getAsStringNotFound(PARAM_KEY_PURPOSE) + " sender_ref: " + spin.getAsStringNotFound("SENDER_REF") + " sender_reference: " + spin.getAsStringNotFound("SENDER_REFERENCE") );
								}
								else {
									MkkLogger.log(MkkLevel.FATAL,
											"<s>" + JMSConstants.WEBLOGIC_JMS_DEAD_QUEUE + "</s><tid>" + tid + "</tid> JMS_MESSAGE_ID_ERR..: " + spin.getAsString(PARAM_KEY_JMS_MESSAGE_ID)
													+ " messageOid..: " + msgIdOid + " mesaj islenerek sonlaniyor.. Ek bilgi; purpose: " + spin.getAsStringNotFound(PARAM_KEY_PURPOSE) + " sender_ref: " + spin.getAsStringNotFound("SENDER_REF") + " sender_reference: " + spin.getAsStringNotFound("SENDER_REFERENCE") );
								}
							}
						}
					}

					control = false;
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, this.getClass() + "@" + hashCode() + ": HATA ALINDI.", e);
		}
		
		return control;
	}

	/**
	 * onMessage metodunda RuntimeException alındığında bu metoda duser. WARN seviyesinde log atip, mesaji kuyruga tekrar koyar.
	 * 
	 * @param message
	 * @param spin
	 * @param queueName
	 * @param e
	 */
	protected void handleRuntimeException(String logPrefix, SP spin, RuntimeException e) {
		MkkLogger.log(MkkLevel.WARN, logPrefix + "(handleRuntimeException) mesaj işlenirken hata alındı !!", e);
		setErrorForDeadQueue(spin, e);
		// kuyruga tekrar konmasi icin EJBException atilir
		throw new EJBException(e);
	}

	protected void setErrorForDeadQueue(SP spin, Throwable t) {
		KSPException error = new KSPException(t);
		spin.put(PARAM_KEY_ERROR_CODE_FOR_DEAD_QUEUE, error.getCode());
		spin.put(PARAM_KEY_ERROR_DESC_FOR_DEAD_QUEUE, error.getMessage());	
	}

	/**
	 * onMessage metodunda JMSException alındığında bu metoda duser. WARN seviyesinde log atip, mesaji kuyruga tekrar koyar.
	 * 
	 * @param logPrefix
	 * @param spin
	 * @param e
	 */
	protected void handleJMSException(String logPrefix, SP spin, JMSException e) {
		MkkLogger.log(MkkLevel.WARN, logPrefix + "(handleJMSException) mesaj işlenirken hata alındı !!", e);
		setErrorForDeadQueue(spin, e);
		// kuyruga tekrar konmasi icin EJBException atilir
		throw new EJBException(e);
	}

	/**
	 * onMessage metodunda KSPException alındığında bu metoda duser. 
	 * Exception mustBeRecovered ise WARN seviyesinde loglama yapar, 
	 * eger ilk kez geliyorsa ERROR seviyesinde bir detayli loglama daha yapip, mesajı kuyruga tekrar koyar, yoksa WARN seviyesinde loglama yapar. yoksa WARN seviyesinde loglama yapar.
	 * 
	 * @param message
	 * @param spin
	 * @param queueName
	 * @param e
	 * @throws Exception
	 */
	protected void handleKSPException(String logPrefix, Message message, SP spin, KSPException e) {
		// mesajin tekrar islenmesi gerekiyorsa kuyruga tekrar konulur
		try {		
			if (e.mustBeRecovered()) {
				boolean isJMSRedelivered = false;
				try {
					isJMSRedelivered = message.getJMSRedelivered();
				}
				catch (Exception exc) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "getJMSRedelivered failed but ignored. Exception: " + exc.getMessage());
				}
				
				MkkLogger.log(MkkLevel.WARN, String.format("%s getJMSRedelivered:%s Alınan Hata: %s %n SP İçeriği:%n %s", logPrefix, (isJMSRedelivered ? "Yes" : "No"), e.getMessage(), spin.exposeAsXML()));
				setErrorForDeadQueue(spin,e);

				// kuyruga tekrar konmasi icin EJBException atilir
				throw new EJBException(); 
			}
			else {
				/**
				 * Mesajin tekrar islenmesi gerekmiyorsa sadece log atilir.
				 * Rollback icin Exception firlatmaya gerek yok, servis farkli transaction icinde calistirildigi icin buraya gelindiginde zaten rollback yapilmis olur.
				 */
				if (!MessageExecuter.isNotificationExists(spin, false)) {
					SP logSP = new SP(spin);
					logSP.remove(PARAM_KEY_CORE_SIGN);
					logSP.remove(PARAM_KEY_CORE_RC);

					MkkLogger.log(MkkLevel.WARN, logPrefix + "\n Ilgili islem icin bildirim bulunamamistir !! \n\n Alınan Hata: " + e.getMessage() + "\n\n SP icerigi: \n" + XmlUtil.formatXMLContent(logSP.convertSPToXml()));
				}

				MkkLogger.log(MkkLevel.WARN, logPrefix + "(handleKSPException) mesaj işlenirken hata alındı !!", e);
			}
		}
		catch (KSPException ex) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "HATA ALINDI.", ex);
		}
	}

	public boolean checkQueueIsDeferred(Message message, SP spin) throws KSPException {
		// From control screen, bypass control then execute messages
		if (spin.existsAndNotBlank(PARAM_KEY_DEFERRED_MESSAGE) && spin.get(PARAM_KEY_DEFERRED_MESSAGE).toBoolean())
			return true;

		String deferredQueueNames = CacheUtil.getGeneralParamByKeyCode("DEFERRED_QUEUE_NAMES", "").getKeyValue();
		if (spin.existsAndNotBlank(PARAM_KEY_SERVICE_QUEUE_NAME) && deferredQueueNames.contains(spin.getAsString(PARAM_KEY_SERVICE_QUEUE_NAME))) {
			try {
				spin.put(PARAM_KEY_BUSINESS_SERVICE_NAME, spin.getServiceName());
				try {
					spin.put(PARAM_KEY_TID, message.getStringProperty(PARAM_KEY_TID));
				}
				catch (JMSException e) {
					MkkLogger.log(MkkLevel.WARN, "TID bulunurken hata alindi.", e);
				}

				spin.setServiceName(MksServiceEnum.MANAGEMENT_SAVE_DEFERRED_QUEUE_MESSAGE);
				ServiceExecuter.executeInNewTx(spin);

				return false;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "Mesaj veritabanina yazilirken hata alinmistir !!!", e);
				ExceptionHandler.throwException(e);
			}
		}

		return true;
	}

	private static String getRunDetailStr(SP spin, Exception ex) throws KSPException {
		StringBuilder sb = new StringBuilder();
		if (spin.existsAndNotBlank(PARAM_KEY_RUN_DETAIL))
			sb.append(spin.getAsString(PARAM_KEY_RUN_DETAIL));
		else
			sb.append("Mesaj id: " + spin.getAsStringNotFound(PARAM_KEY_MESSAGE_ID));

		if (ex != null)
			sb.append(" Hata: " + ex.getMessage());

		return sb.toString();
	}

	public static boolean setCSVContent(String logPrefix, SP spin) throws KSPException {
		try {
			if (spin.existsAndNotBlank(KSPConstants.CSV_CONTENT_OID)) {
				String csvContentOid = spin.getAsString(KSPConstants.CSV_CONTENT_OID);

				CsvContent csvContent = null;
				int tryCount = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_CSV_CONTENT_TRY_COUNT, "10"));
				while (tryCount > 0) {
					csvContent = HibernateUtil.getSession().get(CsvContent.class, csvContentOid);
					if (csvContent != null)
						break;

					// Wait 1 sec and try again
					Thread.sleep(1000);
					tryCount--;

					MkkLogger.log(MkkLevel.INFO, logPrefix + "(setCSVContent) >> csvContent is null for [ " + csvContentOid + " ], remaining try count : " + tryCount);
				}

				if (csvContent == null) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "(setCSVContent) >> csvContent is null for [ " + csvContentOid + " ] throwing exception...");
					throw new KSPException(ErrorConstants.CSV9_errorCode, "CSV içeriğine ulaşılamamıştır.");
				}

				spin.put(PARAM_KEY_CSV            , HibernateUtil.clobToString(csvContent.getSuccessRows()));
				spin.put(PARAM_KEY_CSV_HEADER_ROWS, HibernateUtil.clobToString(csvContent.getHeaderRows()));
				spin.put(PARAM_KEY_CSV_ERROR_ROWS , HibernateUtil.clobToString(csvContent.getErrorRows()));
				spin.put(KSPConstants.EXECUTE_WITH_BATCH, true);
				spin.remove(KSPConstants.CSV_CONTENT_OID);
				MkkLogger.log(MkkLevel.INFO, "DefaultMDB >> Parameters set for CSV [ " + csvContentOid + " ]");
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return true;
	}
	
	private static SP updateBatchExecutionHistory(String runOid, String runDetailOid, String runDetail, String status, String jmsMessageId) throws KSPException {
		SP runDetailSP = new SP();
		runDetailSP.setServiceName(MksServiceEnum.SERVICE_BATCH_UPDATE_TO_BATCH_EXECUTION_HISTORY);
		runDetailSP.put(PARAM_KEY_BATCH_RUN_OID			, runOid);
		runDetailSP.put(PARAM_KEY_BATCH_RUN_DETAIL_OID	, runDetailOid);
		runDetailSP.put(PARAM_KEY_RUN_DETAIL			, runDetail);
		runDetailSP.put(PARAM_KEY_STATUS				, status);
		runDetailSP.put(PARAM_KEY_JMS_MESSAGE_ID		, jmsMessageId);
		
		return ServiceExecuter.executeInNewTx(runDetailSP);
	}
	
	private static String generateLogPrefix(SP messageSP, String tid, String queueName) {
		StringBuilder logBuilder = new StringBuilder();
		logBuilder.append("onMessage : ");
		logBuilder.append("tid[ " + tid + " ] ");
		logBuilder.append("queueName[ " + queueName + " ] ");
		
		String serviceName = messageSP.getServiceName();
		logBuilder.append("serviceName[ " + serviceName + " ] ");
		
		String purpose = messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_PURPOSE);
		if(StringUtils.isNotEmpty(purpose))
			logBuilder.append("purpose[ " + purpose + " ] ");
		
		String senderRef = messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
		if(StringUtils.isNotEmpty(senderRef))
			logBuilder.append("senderRef[ " + senderRef + " ] ");
		
		String messageOid = messageSP.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
		if(StringUtils.isNotEmpty(messageOid))
			logBuilder.append("messageOid[ " + messageOid + " ] ");
		
		return logBuilder.append(">> ").toString();
	}
}