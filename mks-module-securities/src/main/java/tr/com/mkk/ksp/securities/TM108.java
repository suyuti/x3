package tr.com.mkk.ksp.securities;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.VotingRightEntries;

@Component(name = MksComponent.Securities)
public class TM108 {

	/**
	 * <b>Servis adi: </b>TM108_SECNOMVALUE_OPERATION
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TM108_SECNOMVALUE_OPERATION)
	public SP secNomValueOperation(SP spIn) throws KSPException {

		Session session = null;
		SP spout = new SP();

		try {

			session = HibernateUtil.getSession();

			/**
			 * MY04 Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", spIn.getAsString("SENDER"));
			privNewTrans.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			privNewTrans.put("MSG_TYPE", spIn.getAsString("TYPE"));
			privNewTrans.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}


			// Üye kontrolü yapılır.(bk. OR44 ÜYE GEÇERLİLİK KONTROLÜ Use
			// Case’I)
			SP mbrSP = new SP();
			mbrSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			mbrSP.put("MEMBER_ID", spIn.getAsString("MEMBER_ID"));
			mbrSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			mbrSP.put("USER_TYPE", spIn.getAsString("SENDER_TYPE"));
			mbrSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			mbrSP.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			SP spMember = ServiceExecuter.execute(mbrSP);

			// H103
			SP securitySP = new SP();
			securitySP.put("ISIN", spIn.getAsString("ISIN"));
			securitySP.put("MIC", spIn.getAsString("MIC_KODU"));
			securitySP.put("USER_TYPE", spIn.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			securitySP.put("MSG_FUNCTION", spIn.getAsString("PURPOSE"));
			SecuritiesUtil.validateIsinMic(securitySP);

			// TM619
			SP isinSecClassSp = new SP();
			isinSecClassSp.put("ISIN", spIn.getAsString("ISIN"));
			isinSecClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			isinSecClassSp = ServiceExecuter.execute(isinSecClassSp);

			if (!isinSecClassSp.existsKey("SEC_CLASS_CODE")
					|| !isinSecClassSp.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_HS))
				throw new KSPException(ErrorConstants.TM619_errorCode, "Kıymet sınıfı HS(Hisse Senedi) olmalıdır.");

			Query<?> query = session.createQuery("select vt from VotingRightEntries vt where vt.isin=:isin and vt.opStat=:opstat ");

			query.setParameter("isin", spIn.getAsString("ISIN"));
			query.setParameter("opstat", spIn.getAsString("OP_STAT")); // GR veya
																	// GN
																	// olabilir.

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.TM998_errorCode, "İlgili ISIN'a ait aynı özelliklerde giriş durumunda kayıt olmamalıdır.");

			VotingRightEntries votingRight = new VotingRightEntries();

			if (spIn.getAsString("OP_STAT").equals(SecuritiesConstants.STAT_GIRIS)) {
				votingRight.setIsin(spIn.getAsString("ISIN"));
				votingRight.setMbrIdOid(spMember.getAsString("MBR_OID"));
				votingRight.setVotingRightValue(spIn.get("VOTING_RIGHT_VALUE").toBigDecimal());
				votingRight.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				votingRight.setOpStat(SecuritiesConstants.STAT_GIRIS);
				session.save(votingRight);
				session.flush();
			}
			else {
				votingRight.setIsin(spIn.getAsString("ISIN"));
				votingRight.setMbrIdOid(spMember.getAsString("MBR_OID"));
				votingRight.setVotingRightValue(spIn.get("VOTING_RIGHT_VALUE").toBigDecimal());
				votingRight.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				votingRight.setOpStat(SecuritiesConstants.STAT_GUNCELLEME);
				session.save(votingRight);
				session.flush();
			}

			SecuritiesUtil.call_NOTIFICATIONInNewTx(spIn, "1", ErrorConstants._0000_errorCode, "");

			spout.put("OBJID", votingRight.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}