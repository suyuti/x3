/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.tvs;

import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument;
import tr.com.mkk.ksp.common.csv.CsvReader;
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
 * @author fseyhan, msurav
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH10CSVWS implements KSPConstants, ErrorConstants {

	public static SP openAccountCSV(SP spIn) throws KSPException {

		try {
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();
			// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
			if (!mess.getAccountBody().isSetCSVContent()) {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
			}
			String csvString = mess.getAccountBody().getCSVContent().toString();
			// make the actual CSV processing
			spIn.put("CSV", csvString);
			spIn.put("SENDER", mess.getRootMsg().getSender().toString());
			spIn.put("FROM_XML", "true");
			spIn.setServiceName(MksServiceEnum.ACCOUNT_OPEN_ACCOUNT_CSV);
			return ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	public static SP updateAccountCSV(SP spIn) throws KSPException {
		try {

			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();
			// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
			if (!mess.getAccountBody().isSetCSVContent()) {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
			}

			String csvString = mess.getAccountBody().getCSVContent().toString();

			// make the actual CSV processing
			spIn.put("CSV", csvString);
			spIn.put("SENDER", mess.getRootMsg().getSender().toString());
			spIn.put("FROM_XML", "true");
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACCOUNT_CSV);

			return ServiceExecuter.execute(spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * updateAccountCSV icinde islem durumu alanina "D" yazildigi takdirde hesap silme islemi yapilmaktadir.
	 * 
	 */
	public static SP deleteAccountCSV(SP spIn) throws KSPException {
		CsvReader csv = null;
		try {
			// PARSE THE MESSAGE
			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();
			// CHECK IF THE PURPOSE IN THE MESSAGE HEADER IS REAL.
			if (!mess.getAccountBody().isSetCSVContent()) {
				throw new KSPException(ErrorConstants.MH_F_errorCode, "Purpose in Message Header does not match to purpose in Message XML.");
			}

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			String msgOID = spIn.getAsString("MESSAGE_OID");
			String sender = spIn.getAsString("SENDER");
			String sendRef = spIn.getAsString("SENDER_REFERENCE");
			String sendMember = spIn.getAsString("SENDER_MEMBER");
			String purpose = spIn.getAsString("PURPOSE");

			// PARSE CSV
			String csvString = mess.getAccountBody().getCSVContent().toString();
			csv = CsvReader.parse(csvString);

			// PROCESS ORDERS.
			spIn.put("SENDER", mess.getRootMsg().getSender().toString());
			while (csv.readRecord()) {
				// EKN,12345710,R,N,I,,10,BUM,,BMO,,A
				String mbrId = csv.get(0);// Hesap açan üye kodu
				String accNo = csv.get(1);// Açılacak Hesap Numarası

				spIn.put("MEMBER_ID", mbrId);
				spIn.put("ACC_NO", accNo);
				spIn.put("SENDER", sender);
				try {
					spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_ACC);
					ServiceExecuter.executeInNewTx(spIn);
				}
				catch (KSPException ke) {
					MkkLogger.log(MkkLevel.WARN, null, ke);
					AccountUtil.makeNotification(ke.getCode(), "0", msgOID, purpose, sendRef, sendMember, null, false);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return new SP();
	}

}
