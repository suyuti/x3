package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_INSTRUCTION_ID;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class InstFromNwCsv extends PreCsvValidator implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.MKK_INST_CREATE_INST_FROM_NW)
	public SP createInstFromNw(SP csvSP) throws KSPException {
		String csvRow = null;
		CsvReader reader = null;
		Member fromMember;
		Member toMember;
		SP accountResultSP;
		IsinsMic isinMic;
		String instCodeOid = "";
		String fromMbrOid = "";
		String fromAccOid = "";
		String fromSubAccOid = "";
		String toMbrOid = "";
		String toAccOid = "";
		String toSubAccOid = "";
		String isinMicoid = "";
		String addDefCodeOid = "";
		String orderIndex;
		String inst_code;
		String from_mbr;
		String from_acc_no;
		String from_sub_acc;
		String to_mbr;
		String to_acc_no;
		String to_sub_acc;
		String mic;
		String isin;
		String add_def;
		String inst_stat;
		String amount;
		String remainder;
		String pieced;
		String priority;
		String vl_start_date;
		String vl_start_time;
		String vl_end_date;
		String vl_end_time;
		BigDecimal msgSeqNo = BigDecimal.ZERO;
		BigDecimal csdPriority = BigDecimal.ONE;

		String[] instCodeByPass = CacheUtil.getGeneralParamByKeyCode(InstructionConstants.INSTRUCTION_CSV_CODE, "").getKeyValue().split(",");
		String createInstSerial = CacheUtil.getGeneralParamByKeyCode("CREATE_INST_FROM_CSV_PARALEL", "N").getKeyValue();
		try {
			String csvReaderString = csvSP.getAsString("CSV");
			reader = CsvReader.parse(csvReaderString);
			while (reader.readRecord()) {
				instCodeOid = "";
				fromMbrOid = "";
				fromAccOid = "";
				fromSubAccOid = "";
				toMbrOid = "";
				toAccOid = "";
				toSubAccOid = "";
				isinMicoid = "";
				addDefCodeOid = "";

				csvRow = reader.getRawRecord();
				orderIndex = reader.get(0);
				inst_code = reader.get(1);
				from_mbr = reader.get(2);
				from_acc_no = reader.get(3);
				from_sub_acc = reader.get(4);
				to_mbr = reader.get(5);
				to_acc_no = reader.get(6);
				to_sub_acc = reader.get(7);
				mic = reader.get(8);
				isin = reader.get(9);
				add_def = reader.get(10);
				inst_stat = reader.get(11);
				amount = reader.get(12);
				remainder = reader.get(13);
				pieced = reader.get(14);
				priority = reader.get(15);
				vl_start_date = reader.get(16);
				vl_start_time = reader.get(17);
				vl_end_date = reader.get(18);
				vl_end_time = reader.get(19);

				try {
					if (!ArrayUtils.contains(instCodeByPass, inst_code))
						throw new KSPException(ErrorConstants.TM028_errorCode, "");

					instCodeOid = new InstructionCodeModel().findByInstCode(inst_code).getObjid();
					fromSubAccOid = new SubAccountModel().findBySubAccCode(from_sub_acc).getObjid();
					toSubAccOid = new SubAccountModel().findBySubAccCode(to_sub_acc).getObjid();
					addDefCodeOid = new SecAdditionalDefModel().findByAddDefCode(add_def).getObjid();

					// isinMicoid
					isinMic = InstructionUtil.getDefinedIsinsMic(isin, mic);
					if (isinMic == null)
						throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });

					isinMicoid = isinMic.getObjid().toString();

					// fromMbrOid
					if (StringUtils.isNotBlank(from_mbr)) {
						fromMember = new MemberModel().findByMbrId(from_mbr);
						if (fromMember == null)
							throw new KSPException(ErrorConstants.U001_errorCode, "Üye tanımlı olmalıdır");

						fromMbrOid = fromMember.getObjid();

						// fromAccOid
						if (StringUtils.isNotBlank(from_acc_no)) {
							accountResultSP = getMemberAcountOid(from_mbr, from_acc_no);
							if (accountResultSP.existsKey("ACC_OID"))
								fromAccOid = accountResultSP.getAsString("ACC_OID");
							else
								throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı olmalıdır.");
						}
					}

					// toMbrOid
					if (StringUtils.isNotBlank(to_mbr)) {
						toMember = new MemberModel().findByMbrId(to_mbr);
						if (toMember == null)
							throw new KSPException(ErrorConstants.U052_errorCode, "Üye tanımlı olmalıdır");

						toMbrOid = toMember.getObjid();

						// toAccOid
						if (StringUtils.isNotBlank(to_acc_no)) {
							accountResultSP = getMemberAcountOid(to_mbr, to_acc_no);
							if (accountResultSP.existsKey("ACC_OID"))
								toAccOid = accountResultSP.getAsString("ACC_OID");
							else
								throw new KSPException(ErrorConstants.Y179_errorCode, "Hesap tanımlı olmalıdır.");
						}
					}

					String talimatId = SequenceGenerator.getNextStringValue(PARAM_KEY_SEQ_INSTRUCTION_ID);

					SP spIn = new SP();
					spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					spIn.put("MKK_INST_ID", talimatId);
					spIn.put("MKK_INST_SEQ_NO", orderIndex);
					spIn.put("MKK_INST_CODE_OID", instCodeOid);
					spIn.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
					spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					spIn.put("MKK_INST_STATUS", inst_stat);
					spIn.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
					spIn.put("MKK_INST_AMOUNT", amount);
					spIn.put("MKK_INST_REMAINDER", remainder);
					spIn.put("MKK_INST_START_DATE", new MKKDateTime(vl_start_date).toString());
					spIn.put("MKK_INST_START_TIME", new MKKDateTime(vl_start_time).toTimeString());
					spIn.put("MKK_INST_END_DATE", new MKKDateTime(vl_end_date).toString());
					spIn.put("MKK_INST_END_TIME", new MKKDateTime(vl_end_time).toTimeString());
					spIn.put("MKK_INST_PIECED", pieced);
					spIn.put("MKK_INST_PRIORITY", priority);
					spIn.put("MKK_INST_FROM_MEMBER_OID", fromMbrOid);
					spIn.put("MKK_INST_TO_MEMBER_OID", toMbrOid);
					spIn.put("MKK_INST_FROM_ACC_OID", fromAccOid);
					spIn.put("MKK_INST_TO_ACC_OID", toAccOid);
					spIn.put("MKK_INST_ISINMIC_OID", isinMicoid);
					spIn.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
					spIn.put("MKK_INST_TO_SUB_OID", toSubAccOid);
					spIn.put("MKK_INST_CSD_PRIORITY", csdPriority);
					spIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
					spIn.put("MKK_INST_MSG_ID_OID", csvSP.getAsString("MESSAGE_OID"));

					if (createInstSerial.equals(KSPConstants.EVET))
						ServiceExecuter.executeInQueueNewTx(spIn, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
					else
						ServiceExecuter.executeInNewTx(spIn);

					MessageDetailUtil.createMessageDetailWithNewTrx(csvSP.getAsString("MESSAGE_OID"), orderIndex, csvRow, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "TalimatOlusturmaCSV hata olustu !! orderIndex: " + orderIndex + " >> ", e);
					MessageDetailUtil.createMessageDetailWithNewTrx(csvSP.getAsString("MESSAGE_OID"), orderIndex, csvRow, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (reader != null) {
				reader.close();
			}
		}

		return null;
	}

	public static SP getMemberAcountOid(String member, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", member);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.execute(spIn);
	}

	@SuppressWarnings("unchecked")
	public static void checkIsTestMember(String senderMember) throws KSPException {
		Session session = null;
		Iterator<String> memberTest = null;
		try {
			session = HibernateUtil.getSession();

			Query<String> query = session.createQuery(" select mbr_ic.test from Member m, MbrIssueClass mbr_ic " +
					"where mbr_ic.member = m.objid " +
					"and m.mbrId = :mbr_id ");
			query.setParameter("mbr_id", senderMember);

			memberTest = query.iterate();

			if (memberTest.hasNext())
				if (StringUtils.equals(memberTest.next(), InstructionConstants.YES))
					throw new KSPException(ErrorConstants.TU029_errorCode, "");

			int intIndex = senderMember.indexOf("TEST");

			if (!(intIndex == -1))
				throw new KSPException(ErrorConstants.TU029_errorCode, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(memberTest);
		}
	}

	@Override
	public void validateCSV(SP csvSP) throws KSPException {
		// TODO Auto-generated method stub
		String senderMember = csvSP.getAsString("SENDER_MEMBER");
		checkIsTestMember(senderMember);
	}
}
