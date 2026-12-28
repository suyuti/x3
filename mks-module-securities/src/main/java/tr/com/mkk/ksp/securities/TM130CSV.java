package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.TransferGuarantee;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
// SERVICE_PROCESS_TM130CSV
@Component(name = MksComponent.Securities)
public class TM130CSV {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_PROCESS_TM130CSV)
	public SP processNewCSV(SP spin) throws KSPException {

		String msgOID       = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String messageId    = spin.getAsString("MESSAGE_ID");
		String sendRef      = spin.getAsString("SENDER_REFERENCE");
		String sendMember   = spin.getAsString("SENDER_MEMBER");
		String purpose      = spin.getAsString("PURPOSE");
		String sender       = spin.getAsString("SENDER");
		String type         = spin.getAsString("TYPE");
		String receiver     = spin.getAsString("RECEIVER");
		String senderType   = spin.getAsString("SENDER_TYPE");
		String seqNo        = "";
		String csvRow       = "";
		String senderMbrOid;

		String senderMbrClassCode;
		CsvReader csv = CsvReader.parse(spin.getAsString("CSV"));
		ArrayList<String> isinArray = new ArrayList<>();

		SP spService = new SP();
		spService.put("MSG_OID",             msgOID);
		spService.put(PARAM_KEY_MESSAGE_OID, msgOID);
		spService.put("MESSAGE_ID",          messageId);
		spService.put("SENDER",              sender);
		spService.put("RECEIVER",            receiver);
		spService.put("PURPOSE",             purpose);
		spService.put("TYPE",                type);
		spService.put("SENDER_TYPE",         senderType);
		spService.put("SENDER_REFERENCE",    sendRef);
		spService.put("SENDER_MEMBER",       sendMember);

		try {

			while (csv.readRecord()) {
				seqNo                        = csv.get(0);
				String isin                  = csv.get(1);
				String interestRate          = csv.get(2);
				String interestType          = csv.get(3);
				String creditReferance       = csv.get(4);
				String creditBeginningDate   = csv.get(5);
				String creditMaturityDate    = csv.get(6);
				String debtor                = csv.get(7);
				String debtorIdentityNumber  = csv.get(8);
				String totalCreditAmount     = csv.get(9);
				String leftCreditAmount      = csv.get(10);
				String currency              = csv.get(11);
				String exchangeInformation   = csv.get(12);
				String guarenteesForCredit   = csv.get(13);
				String explanation           = csv.get(14);

				csvRow = csv.getRawRecord();
				spService.put(PARAM_KEY_CSV_ROW, csvRow);
				SP mbrSp = SecuritiesUtil.getMember("", sendMember);
				senderMbrOid = mbrSp.getAsString("MBR_OID");
				senderMbrClassCode = mbrSp.getAsString("MBR_CLASS_CODE");

				if (!isinArray.contains(senderMbrOid))
					isinArray.add(senderMbrOid);
				
				spService.put("MSQ_SEQ_NO", seqNo);
				spService.put("ISIN", isin);
				spService.put("INTEREST_RATE", interestRate);
				spService.put("INTEREST_TYPE", interestType);
				spService.put("CREDIT_REFERANCE", creditReferance);
				spService.put("CREDIT_BEGINNING_DATE", creditBeginningDate);
				spService.put("CREDIT_MATURITY_DATE", creditMaturityDate);
				spService.put("DEBTOR", debtor);
				spService.put("DEBTOR_IDENTITY_NUMBER", debtorIdentityNumber);
				spService.put("TOTAL_CREDIT_AMOUNT", totalCreditAmount);
				spService.put("LEFT_CREDIT_AMOUNT", leftCreditAmount);
				spService.put("CURRENCY_CODE", currency);
				spService.put("EXCHANGE_INFORMATION", exchangeInformation);
				spService.put("GUARENTEES_FOR_CREDIT", guarenteesForCredit);
				spService.put("EXPLANATION", explanation);
				spService.put("SENDER_MBR_OID", senderMbrOid);
				spService.put("SENDER_MBR_CLASS_CODE", senderMbrClassCode);
				spService.put(PARAM_KEY_CSV_ROW, csvRow);
				spService.setServiceName(MksServiceEnum.SECURITIES_TM130_PROCESS_CSV);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE);
			}

			Session session = HibernateUtil.getSession();
			Query<TransferGuarantee> query = session.createQuery("update TransferGuarantee as tem set tem.recordStatus = :recordStatus where tem.mbrIdOid in (:mbrIdOid)");
			query.setParameterList("mbrIdOid", isinArray);
			query.setParameter("recordStatus", KSPConstants.STATUS_DELETED);
			int updateCount = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "TransferGuarantee has been updated. Number of updates is : " + updateCount);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			SecuritiesUtil.createCSVLog(spService.getAsString(PARAM_KEY_MESSAGE_OID), spService.getAsString("MSQ_SEQ_NO"), spService.getAsString(PARAM_KEY_CSV_ROW),
					new KSPException(e).getCode(), true);
		}
		finally {
			if (csv != null)
				csv.close();			
		}
		return new SP();
	}
	

}