package tr.com.mkk.ksp.emkt;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EmktDirectSecurityOps;

@Component(name = MksComponent.MksEmktIntegration)
public class EM20 implements KSPConstants, EmktConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_EMKT_PROCESS_CONFIRM_EMKT_DKBB_ENTRY)
	public SP processOrder_CONFIRM_EMKT_DKBB_ENTRY(SP spin) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String purpose = spin.getAsString("PURPOSE");
			String objid = spin.getAsString("OBJID");
			EmktUtil.isUserHasEnoughPrivilage(spin.getAsString("SENDER"), EMKT, purpose, spin.getAsString("SENDER_MEMBER_OID"));

			EmktDirectSecurityOps emktDirectsecOps = EmktUtil.getEmktDirectSecurityOps(objid);

			// Alan üye için üye geçerlilik kontrolü yapılır. (bk. OR44 Üye
			// Geçerlilik Kontrolü)
			SP receiverMemberSP = new SP();
			SP receiverMemberSPout;
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberSP.put("MBR_OID", emktDirectsecOps.getMbrIdOid());
			receiverMemberSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			receiverMemberSP.put("MSG_TYPE", EMKT);
			receiverMemberSP.put("MSG_FUNCTION", purpose);
			receiverMemberSP.put("SEND_OR_RECEIVE", SENDER);
			receiverMemberSPout = ServiceExecuter.execute(receiverMemberSP);
			receiverMemberSP.putAll(receiverMemberSPout);

			// Kıymet geçerlilik kontrolü yapılır. (bk. OR40 ISIN MIC Geçerlilik
			// kontrolü)
			SP securitySP = new SP();
			SP securitySPout;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", emktDirectsecOps.getIsinMicOid());
			securitySP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", EMKT);
			securitySP.put("MSG_FUNCTION", purpose);
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			// Bakiye kontrolü yapılır.
			SP balanceSp = new SP();
			balanceSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSp.put("ACCOUNT_OID", emktDirectsecOps.getCsdAccIdOid());
			balanceSp.put("SUBACCOUNT_OID", EmktUtil.call_GET_SUBACCOUNT_FROM_CODE("SERB"));
			balanceSp.put("ISINMIC_OID", emktDirectsecOps.getIsinMicOid());
			balanceSp.put("ADD_DEF_CODE_OID", emktDirectsecOps.getAddDefCodeOid());
			balanceSp.put("GET_ALL_BALANCES", "");
			balanceSp = ServiceExecuter.execute(balanceSp);

			if (!balanceSp.getAsString("BALANCE_COUNT").equals("0"))
				if (new BigDecimal(balanceSp.getAsString("BALANCE", 0, "BALANCE")).compareTo(emktDirectsecOps.getAmount()) < 0)
					throw new KSPException(B065_errorCode, "");

			// Hesap geçerlilik kontrolü yapılır:
			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("OID", emktDirectsecOps.getCsdAccIdOid());
			accSP = ServiceExecuter.execute(accSP);
			if (!accSP.existsKey("ACC_NO"))
				throw new KSPException(Y001_errorCode, "");

			if (accSP.existsKey("ACC_OP_STAT"))
				if (!accSP.getAsString("ACC_OP_STAT").equals(NORMAL))
					throw new KSPException(Y051_errorCode, "");

			if (purpose.equals("CONFIRM_EMKT_DKBB_ENTRY")) {
				// talimatları yarat
				SP instruction = new SP();

				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				instruction.put("MKK_INST_MSG_SEQ_NO", spin.getAsString("ORDER_INDEX"));
				instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_CODE_OID",
						(EmktUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.EMKT_DOGURADAN_KIYMET_BORCLANDIRMA))
								.getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_STATUS", ANLIK);
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", emktDirectsecOps.getAddDefCodeOid());
				instruction.put("MKK_INST_AMOUNT", emktDirectsecOps.getAmount());
				instruction.put("MKK_INST_REMAINDER", emktDirectsecOps.getAmount());
				instruction.put("MKK_INST_TO_MEMBER_OID", "");
				instruction.put("MKK_INST_FROM_MEMBER_OID", emktDirectsecOps.getMbrIdOid());
				instruction.put("MKK_INST_TO_ACC_OID", "");
				instruction.put("MKK_INST_FROM_SUB_OID", EmktUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_FROM_ACC_OID", EmktUtil.call_GET_ACCOUNT(receiverMemberSP.getAsString("MBR_ID"), DIBS_ACC_DBDEPO));
				instruction.put("MKK_INST_TO_SUB_OID", EmktUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_PIECED", HAYIR);
				instruction.put("MKK_INST_PRIORITY", "50");
				instruction.put("MKK_INST_CSD_PRIORITY", "0");
				ServiceExecuter.execute(instruction);

				emktDirectsecOps.setConfirmMsgIdOid(spin.getAsString("MESSAGE_OID"));
				emktDirectsecOps.setConfirmUserCodeOid(EmktUtil.call_GET_DEFINED_USER(spin.getAsString("SENDER")));
				emktDirectsecOps.setOpCode("ON");
			}
			else if (purpose.equals("SEND_EMKT_DKBB_TO_UPDATE")) {
				emktDirectsecOps.setEntryUserCodeOid(EmktUtil.call_GET_DEFINED_USER(spin.getAsString("SENDER")));
				emktDirectsecOps.setOpCode("DZ");
			}
			else if (purpose.equals("CANCEL_EMKT_DKBB_ENTRY")) {
				emktDirectsecOps.setEntryUserCodeOid(EmktUtil.call_GET_DEFINED_USER(spin.getAsString("SENDER")));
				emktDirectsecOps.setOpCode("IP");
			}
			session.update(emktDirectsecOps);
			session.flush();

			EmktUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
					ErrorConstants._0000_errorCode,
					NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			EmktUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
					e.getCode(),
					e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}