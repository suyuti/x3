package tr.com.mkk.ksp.emkt;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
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
public class EM16 implements KSPConstants, EmktConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_EMKT_PROCESS_EMKT_DKBB_ENTRY)
	public SP processOrder_EMKT_DKBB_ENTRY(SP spin) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			EmktDirectSecurityOps emktDirectsecOps = new EmktDirectSecurityOps();

			String purpose = spin.getAsString("PURPOSE");
			String objid = spin.getAsString("DEBIT_OBJID");
			String mbrId = spin.getAsString("MBR_ID");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");
			String mic = spin.getAsString("MIC");
			String isin = spin.getAsString("ISIN");
			BigDecimal balance = new BigDecimal(spin.getAsString("BALANCE"));
			BigDecimal amount = new BigDecimal(spin.getAsString("AMOUNT"));

			EmktUtil.isUserHasEnoughPrivilage(spin.getAsString("SENDER"), EMKT, purpose, spin.getAsString("SENDER_MEMBER_OID"));

			if (purpose.equals("UPDATE_EMKT_DKBB_ENTRY"))
				emktDirectsecOps = EmktUtil.getEmktDirectSecurityOps(objid);

			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", mbrId);
			memberSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			memberSP.put("MSG_TYPE", EMKT);
			memberSP.put("MSG_FUNCTION", purpose);
			memberSP.put("SEND_OR_RECEIVE", SENDER);
			memberSP = ServiceExecuter.execute(memberSP);
			memberSP = memberSP.putAll(memberSP);

			// Hesap geçerlilik kontrolü yapılır:
			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("MEMBER_ID", mbrId);
			accSP.put("ACC_NO", DIBS_ACC_DBDEPO);
			accSP = ServiceExecuter.execute(accSP);
			if (!accSP.existsKey("ACC_OID"))
				throw new KSPException(Y001_errorCode, "");

			if (accSP.existsKey("ACC_OP_STAT"))
				if (!accSP.getAsString("ACC_OP_STAT").equals(NORMAL))
					throw new KSPException(Y051_errorCode, "");

			// Kıymet geçerlilik kontrolü yapılır. (bk. OR40 ISIN MIC Geçerlilik
			// kontrolü)
			SP securitySP = new SP();
			SP securitySPout;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", mic);
			securitySP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", EMKT);
			securitySP.put("MSG_FUNCTION", purpose);
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			// Kıymet ek tanım kodu “A” olmalıdır. Hata Kodu = “H090”
			if (!addDefCode.equals("A"))
				throw new KSPException(H090_errorCode, "");

			if (balance.compareTo(amount) < 0)
				throw new KSPException(B065_errorCode, "");

			if (amount.compareTo(new BigDecimal(0)) == 0)
				throw new KSPException(EM002_errorCode, "");

			emktDirectsecOps.setMbrIdOid(memberSP.getAsString("MBR_OID"));
			emktDirectsecOps.setCsdAccIdOid(accSP.getAsString("ACC_OID"));
			emktDirectsecOps.setSubAccCodeOid(EmktUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
			emktDirectsecOps.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
			emktDirectsecOps.setAddDefCodeOid(EmktUtil.call_GET_ADDITIONAL_DEF(addDefCode));
			emktDirectsecOps.setAmount(amount);
			emktDirectsecOps.setOpCode("GR");
			emktDirectsecOps.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			emktDirectsecOps.setMsgSeqNo(new BigDecimal(spin.getAsString("ORDER_INDEX")));
			emktDirectsecOps.setEntryUserCodeOid(EmktUtil.call_GET_DEFINED_USER(spin.getAsString("SENDER")));
			emktDirectsecOps.setDebitCreditFlag("D");

			session.saveOrUpdate(emktDirectsecOps);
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