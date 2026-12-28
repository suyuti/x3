package tr.com.mkk.ksp.instruction;

import java.util.HashSet;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.PrintMemberBalances;

/**
 * 
 * @author osari
 */
@Component(name = MksComponent.Instruction)
public class OR34 implements KSPConstants, ErrorConstants, InstructionConstants {

	/**
	 * INSTRUCTION_REFUSE_MEMBER_BALANCES
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_REFUSE_MEMBER_BALANCES)
	public SP refuseMemberBalances(SP spin) throws KSPException {

		SP spout = new SP();

		Session session = null;
		PrintMemberBalances pmb = null;

		String msgOID = spin.getAsString("MESSAGE_OID");

		String seqNo = spin.getAsString("ORDER_INDEX");
		String barcode = spin.getAsString("BARCODE");

		try {
			session = HibernateUtil.getSession();
			Query q = session.createQuery(" Select pmb from PrintMemberBalances pmb" +
					" where pmb.postalBarcode = :postalBarcode ");
			q.setParameter("postalBarcode", barcode.toUpperCase());
			try {
				pmb = (PrintMemberBalances) q.list().get(0);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.MI010_errorCode, "");
			}

			pmb.setRefusalDate(new MKKDateTime(true).toDateString());
			pmb.setRefusalTime(new MKKDateTime(false).toTimeString(":"));
			pmb.setRefusalMsgIdOid(msgOID);
			pmb.setRefusalStat(STAT_BULUNAMADI);
			session.update(pmb);
			session.flush();

			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);

		}
		catch (Exception e) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
				InstructionUtil.call_NOTIFICATION(spin, "-1", new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * INSTRUCTION_REFUSE_MEMBER_BALANCES_CSV
	 * 
	 * @param inSP
	 * @return SP
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_REFUSE_MEMBER_BALANCES_CSV)
	public SP refuseMemberBalancesCSV(SP spin) throws KSPException {
		String msgOID = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String csvString = spin.getAsString("CSV");
		String sender = spin.getAsString("SENDER");
		String type = spin.getAsString("TYPE");
		String receiver = spin.getAsString("RECEIVER");
		String senderType = spin.getAsString("SENDER_TYPE");
		CsvReader csv = CsvReader.parse(csvString);

		SP spService = new SP();
		spService.put("MESSAGE_OID", msgOID);
		spService.put("MESSAGE_ID", messageId);
		spService.put("SENDER", sender);
		spService.put("RECEIVER", receiver);
		spService.put("PURPOSE", purpose);
		spService.put("TYPE", type);
		spService.put("SENDER_TYPE", senderType);
		spService.put("SENDER_REFERENCE", sendRef);
		spService.put("SENDER_MEMBER", sendMember);

		HashSet barcodeSet = new HashSet();

		try {
			while (csv.readRecord()) {
				String seqNo = csv.get(0);
				String barcode = csv.get(1);

				// CSV Logging
				String csvRow = seqNo + "," + barcode;
				spService.put("CSV_ROW", csvRow);
				spService.put("ORDER_INDEX", seqNo);
				spService.put("BARCODE", barcode);

				if (barcodeSet.contains(barcode)) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow,
							new KSPException(ErrorConstants.MI012_errorCode, ""));
				}
				else {
					barcodeSet.add(barcode);
					spService.setServiceName(MksServiceEnum.INSTRUCTION_REFUSE_MEMBER_BALANCES);
					ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
				}
			}
		}
		catch (Exception e) {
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