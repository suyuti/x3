/*
 * Created on Jan 2, 2004
 *
 */
package tr.com.mkk.ksp.transfer;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author msurav
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Transfer)
public class KT10CSV {

	@MksService(serviceName = MksServiceEnum.KT_NEW_TRANSFER_CSV)
	public SP processMessage_NEW_TRANSFER_CSV(SP orderSP) throws KSPException {
		SP spOut = new SP();
		CsvReader csv = null;
		try {

			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			String msgFuncOid = orderSP.getAsString("MSG_FUNCTION_OID");

			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");

			boolean executeSerial = CacheUtil.getGeneralParamValue(TransferConstants.GENERAL_PARAM_KT10CSV_EXECUTE_SERIAL, KSPConstants.HAYIR).equals(KSPConstants.EVET);

			while (csv.readRecord()) {
				try {

					SP order = new SP();

					// Emir bilgisini bir String'e yazmak için
					String orderDetail = csv.getRawRecord();

					// CSV loglarını tutabilmek için ilgili emrin detayı içeri
					// gönderilir
					order.put(TransferConstants.KT_MSG_CHANNEL, TransferConstants.KT_CSV_MSG_CHANNEL);
					order.put("CSV_ROW", orderDetail);

					// Mesaja ilişkin bilgiler
					order.put(TransferConstants.MESSAGE_MESSAGE_ID, orderSP.getAsString("MESSAGE_ID"));
					order.put(TransferConstants.MESSAGE_MESSAGE_OID, orderSP.getAsString("MESSAGE_OID"));
					order.put(TransferConstants.MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString("SENDER_MEMBER"));
					order.put(TransferConstants.MESSAGE_TYPE_CODE, orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
					order.put(TransferConstants.MESSAGE_SENDER_USER_TYPE, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
					order.put(TransferConstants.MESSAGE_SENDER_USER, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
					order.put(TransferConstants.MESSAGE_PURPOSE, orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
					order.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFuncOid);
					order.put(TransferConstants.MESSAGE_SENDER_REFERENCE, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_REFERENCE));

					order.put("ORDER_NO", csv.get(0));
					order.put(TransferConstants.KT_TRANSFER_TYPE, csv.get(1));
					order.put(TransferConstants.KT_TRANSFER_DATE, csv.get(2)); // Transfer
					                                                           // günü
					                                                           // günün
					                                                           // tarihi
					order.put(TransferConstants.KT_VALOR_DATE, csv.get(3));
					order.put(TransferConstants.KT_SECURITY_SENDER_MEMBER, csv.get(4));
					order.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER, csv.get(5));
					order.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER, csv.get(6));
					order.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE, csv.get(7));
					order.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_KEY, csv.get(8));
					order.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION, csv.get(9));
					order.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_DESCRIPTION, csv.get(10));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID, csv.get(11));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REFERENCE, csv.get(12));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO, csv.get(13));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO, csv.get(14));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME, csv.get(15));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME, csv.get(16));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE, csv.get(17));
					order.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER, csv.get(18));

					order.put(TransferConstants.KT_SECURITY_MIC_CODE, csv.get(19));
					order.put(TransferConstants.KT_SECURITY_ISIN_CODE, csv.get(20));
					order.put(TransferConstants.KT_SECURITY_ADD_DEF_CODE, csv.get(21));
					order.put(TransferConstants.KT_TRANSFER_AMOUNT, csv.get(22));

					order.put(TransferConstants.KT_TRANSFER_REASON, csv.get(23));
					order.put(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE, csv.get(24));

					if (csv.get(25).toString().equals(KSPConstants.TRANSFER_IS_PARTIAL_BLOCKAGE)) {
						order.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, KSPConstants.TRANSFER_IS_PARTIAL_BLOCKAGE);
					}
					else {
						order.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
					}

					if (csv.get(26).toString().equals("")) {
						order.put(TransferConstants.KT_FIRST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_START_TIME);
					}
					else {
						order.put(TransferConstants.KT_FIRST_EXECUTION_TIME, csv.get(26).toString());
					}

					order.put(TransferConstants.KT_TRANSFER_EXPIRY_DATE, csv.get(27));

					if (csv.get(28).toString().equals("")) {
						order.put(TransferConstants.KT_LAST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_END_TIME);
					}
					else {
						order.put(TransferConstants.KT_LAST_EXECUTION_TIME, csv.get(28).toString());
					}

					order.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, csv.get(29).toString());

					if (csv.get(30).toString().equals(KSPConstants.TRANSFER_IS_GUARANTEED)) {
						order.put(TransferConstants.KT_GUARANTEE_TRANSFER, KSPConstants.TRANSFER_IS_GUARANTEED);
					}
					else {
						order.put(TransferConstants.KT_GUARANTEE_TRANSFER, KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
					}

					order.put(TransferConstants.KT_IMMEDIATE_TRANSFER, csv.get(31).toString());

					if (csv.get(32).toString().equals("")) {
						order.put(TransferConstants.KT_PRIORITY, "50");
					}
					else {
						order.put(TransferConstants.KT_PRIORITY, csv.get(32).toString());
					}
					if (!StringUtils.isEmpty(csv.get(33)))
						order.put(TransferConstants.KT_SENDER_INV_TAX_NO, csv.get(33));
					if (!StringUtils.isEmpty(csv.get(34)))
						order.put(TransferConstants.KT_PURCHASING_DATE, csv.get(34).toString());
					if (!StringUtils.isEmpty(csv.get(35)))
						order.put(TransferConstants.KT_PURCHASING_COST, csv.get(35).toString());
					if (!StringUtils.isEmpty(csv.get(36)))
						order.put(TransferConstants.KT_TAX_RATE, csv.get(36).toString());

					order.put("ORDER_INDEX", csv.get(0));
					order.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE);
					order.put(TransferConstants.KT_MSG_CHANNEL, TransferConstants.KT_CSV_MSG_CHANNEL);

					order.setServiceName(MksServiceEnum.KT_NEW_TRANSFER);

					if (executeSerial)
						ServiceExecuter.executeInNewTx(order);
					else
						ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);
				}
				catch (Exception e) {
					if (executeSerial)
						MkkLogger.log(MkkLevel.WARN, "Error occured. executeSerial : " + executeSerial, e);
					else
						ExceptionHandler.throwException(e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		return spOut;
	}
}