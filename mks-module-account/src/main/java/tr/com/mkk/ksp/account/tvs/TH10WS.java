/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.tvs;

import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH10WS implements KSPConstants, ErrorConstants {

	public static SP openAccount(SP spIn) throws KSPException {
		try {

			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();

			// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
			if (!mess.getAccountBody().isSetAccount()) {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
			}

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			String msgOID = spIn.getAsString("MESSAGE_OID");
			String sendRef = spIn.getAsString("SENDER_REFERENCE");
			String sendMember = spIn.getAsString("SENDER_MEMBER");
			String purpose = spIn.getAsString("PURPOSE");

			tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType openAccOrders[] = mess.getAccountBody().getAccount()
					.getOpenAccountArray();

			spIn.put("SENDER", mess.getRootMsg().getSender().toString());
			// PROCESS ORDERS.
			for (int orderIndex = 0; orderIndex < openAccOrders.length; ++orderIndex) {
				tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType order = openAccOrders[orderIndex];
				spIn.put("ORDER_INDEX", orderIndex);
				spIn.put("MEMBER_ID", order.getInstCode() != null ? order.getInstCode().toString() : "");
				spIn.put("ACC_NO", order.getInvsAccNo() != null ? order.getInvsAccNo().toString() : "");
				spIn.put("IBAN", order.getIBAN() != null ? order.getIBAN().toString() : "");
				spIn.put("ACC_OPEN_REASON_CODE", order.getOpenReasonCode() != null ? order.getOpenReasonCode().toString() : "");
				spIn.put("ACC_PROCESS_STATUS", order.getProcessStatus() != null ? order.getProcessStatus().toString() : "");
				spIn.put("ACC_BAN_STATUS", "");// default
				String accountClass = order.getAccClass().toString();
				spIn.put("ACC_CLASS", accountClass);
				spIn.put("VOB", order.getVOB() != null ? order.getVOB().toString() : "");
				spIn.put("NCM", "");
				if (accountClass.equals(ACENTE_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)
						|| accountClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					spIn.put("CUSTD_MEMBER_ID", order.getCsdInstCode().toString());
				}
				if (accountClass.equals(PRTFY_YTRMC_SKLM_HSB) || accountClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
					spIn.put("PORTFOLIO_CODE", order.getPortfolioCode().toString());
				}
				if (accountClass.equals(YTRMC_FONU_SKLM_HSB) || accountClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB)) {// 3,8
					spIn.put("INVESTMENT_FUND_MEMBER_CODE", order.getInvestmentFundCHMbrCode().toString());// yatırım
																											// fonu
				}
				if (accountClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRM_ORTK_SKLM_HSB)) {// 10,11
					spIn.put("TRUST_COMPANY_MEMBER_CODE", order.getTrustCompanyCHMbrCode().toString());// yatırım
																										// ortaklığı
				}

				if (accountClass.equals(PRTFY_YTRMC_SKLM_HSB)) {
					spIn.put("YATIRIMCI_BLOKAJ", order.getInvsBlockage().toString());
				}

				String registeredBearedAccount = order.getRegisteredBearedAccount().toString();
				spIn.put("REGISTERED_BEARED_ACC", registeredBearedAccount);
				String jointType = order.getAccountJointType().toString();
				spIn.put("ACC_JOINT_TYPE", jointType);

				try {
					spIn.setServiceName(MksServiceEnum.ACCOUNT_OPEN_ACC);
					ServiceExecuter.executeInNewTx(spIn);
				}
				catch (KSPException ke) {
					MkkLogger.log(MkkLevel.WARN, null, ke);
					AccountUtil.makeNotification(ke.getCode(), "1", msgOID, purpose, sendRef, sendMember, null, false);
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP updateAccount(SP spIn) throws KSPException {
		try {

			// PARSE THE MESSAGE
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();
			// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
			if (!mess.getAccountBody().isSetAccount()) {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
			}

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			String msgOID = spIn.getAsString("MESSAGE_OID");
			String sendRef = spIn.getAsString("SENDER_REFERENCE");
			String sendMember = spIn.getAsString("SENDER_MEMBER");
			String purpose = spIn.getAsString("PURPOSE");

			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount updateAccOrders[] = mess
					.getAccountBody().getAccount().getUpdateAccountArray();

			spIn.put("SENDER", mess.getRootMsg().getSender().toString());
			// PROCESS ORDERS.
			for (int orderIndex = 0; orderIndex < updateAccOrders.length; ++orderIndex) {
				tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount order = updateAccOrders[orderIndex];
				spIn.put("ORDER_INDEX", orderIndex);
				spIn.put("MEMBER_ID", order.getInstCode().toString());
				spIn.put("ACC_NO", order.getInvsAccNo().toString());
				spIn.put("IBAN", order.getIBAN().toString());
				spIn.put("ACC_PROCESS_STATUS", order.getProcessStatus().toString());

				if (order.isSetPortfolioCode()) {
					spIn.put("PORTFOLIO_CODE", order.getPortfolioCode().toString());
				}
				if (order.isSetInvestmentFundCHMbrCode()) {
					spIn.put("INVESTMENT_FUND_MEMBER_CODE", order.getInvestmentFundCHMbrCode().toString());
				}
				if (order.isSetTrustCompanyCHMbrCode()) {
					spIn.put("TRUST_COMPANY_MEMBER_CODE", order.getTrustCompanyCHMbrCode().toString());
				}

				try {
					spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACC);
					ServiceExecuter.executeInNewTx(spIn);
				}
				catch (KSPException ke) {
					MkkLogger.log(MkkLevel.WARN, null, ke);
					AccountUtil.makeNotification(ke.getCode(), "0", msgOID, purpose, sendRef, sendMember, null, false);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP update_VOB_TVS(SP spIn) throws KSPException {
		try {

			// PARSE THE MESSAGE
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();
			// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
			if (!mess.getAccountBody().isSetAccount()) {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
			}

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			String msgOID = spIn.getAsString("MESSAGE_OID");
			String sendRef = spIn.getAsString("SENDER_REFERENCE");
			String sendMember = spIn.getAsString("SENDER_MEMBER");
			String purpose = spIn.getAsString("PURPOSE");

			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate vobTVSUpdate = mess
					.getAccountBody().getAccount().getVOBTVSUpdate();

			spIn.put("SENDER", mess.getRootMsg().getSender().toString());
			spIn.put("MEMBER_ID", vobTVSUpdate.getInstCode().toString());
			spIn.put("ACC_NO", vobTVSUpdate.getInvsAccNo().toString());
			spIn.put("VOB", HAYIR);
			spIn.put("NCM", "");
			spIn.put("FROM_VOB_TVS", true);

			try {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACC);
				ServiceExecuter.executeInNewTx(spIn);
			}
			catch (KSPException ke) {
				MkkLogger.log(MkkLevel.WARN, null, ke);
				AccountUtil.makeNotification(ke.getCode(), "0", msgOID, purpose, sendRef, sendMember, spIn, false);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}