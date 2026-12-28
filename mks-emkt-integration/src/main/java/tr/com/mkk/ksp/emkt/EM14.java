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
public class EM14 implements KSPConstants, EmktConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_EMKT_PROCESS_EMKT_DKAB_ENTRY)
	public SP processOrder_EMKT_DKAB_ENTRY(SP spin) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String purpose = spin.getAsString("PURPOSE");
			String objid = spin.getAsString("OBJID");
			String mbrId = spin.getAsString("MBR_ID");

			EmktUtil.isUserHasEnoughPrivilage(spin.getAsString("SENDER"), EMKT, purpose, spin.getAsString("SENDER_MEMBER_OID"));

			EmktDirectSecurityOps emktDirectsecOps = EmktUtil.getEmktDirectSecurityOps(objid);

			// Alan üye için üye geçerlilik kontrolü yapılır. (bk. OR44 Üye
			// Geçerlilik Kontrolü)
			SP receiverMemberSP = new SP();
			SP receiverMemberSPout;
			receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			receiverMemberSP.put("MEMBER_ID", mbrId);
			receiverMemberSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			receiverMemberSP.put("MSG_TYPE", EMKT);
			receiverMemberSP.put("MSG_FUNCTION", purpose);
			receiverMemberSP.put("SEND_OR_RECEIVE", RECEIVER);
			receiverMemberSPout = ServiceExecuter.execute(receiverMemberSP);
			receiverMemberSP.putAll(receiverMemberSPout);

			// Kıymet geçerlilik kontrolü yapılır. (bk. OR40 ISIN MIC Geçerlilik
			// kontrolü)
			SP securitySP = new SP();
			SP securitySPout;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", spin.getAsString("ISIN"));
			securitySP.put("MIC", DB_MIC_VALUE);
			securitySP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", EMKT);
			securitySP.put("MSG_FUNCTION", purpose);
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			// Emrin durum kodu IG-İlk Giriş olmalıdır
			if (purpose.equals("NEW_EMKT_DKAB_ENTRY"))
				if (!emktDirectsecOps.getOpCode().equals("IG"))
					throw new KSPException(M087_errorCode, "");

			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("MEMBER_ID", mbrId);
			accSP.put("ACC_NO", DIBS_ACC_DBDEPO);
			accSP = ServiceExecuter.execute(accSP);
			if (!accSP.existsKey("ACC_OID"))
				throw new KSPException(Y179_errorCode, "");

			if (accSP.existsKey("ACC_OP_STAT"))
				if (accSP.getAsString("ACC_OP_STAT").equals(KAPALI))
					throw new KSPException(Y077_errorCode, "");

			emktDirectsecOps.setMbrIdOid(receiverMemberSP.getAsString("MBR_OID"));
			emktDirectsecOps.setCsdAccIdOid(accSP.getAsString("ACC_OID"));
			emktDirectsecOps.setSubAccCodeOid(EmktUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
			emktDirectsecOps.setOpCode("GR");
			emktDirectsecOps.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			emktDirectsecOps.setMsgSeqNo(new BigDecimal(spin.getAsString("ORDER_INDEX")));
			emktDirectsecOps.setEntryUserCodeOid(EmktUtil.call_GET_DEFINED_USER(spin.getAsString("SENDER")));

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