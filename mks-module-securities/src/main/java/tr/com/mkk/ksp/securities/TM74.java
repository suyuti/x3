package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.securities.orm.ExemptInvestor;
import tr.com.mkk.ksp.securities.orm.ExemptSecTransfer;

@Component(name = MksComponent.Securities)
public class TM74 {
	 private static final String MESSAGE_SUCCESS = "Mesaj başarıyla işlenmiştir.";
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_ADD_SEC_TRANSFER_EXEMPT)
	public SP processNew(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		SP comingSp = spin.get(PARAM_KEY_SP).toSP();

		String userCode = comingSp.getAsString(PARAM_KEY_SENDER);
		String msgFunction = comingSp.getAsString(PARAM_KEY_PURPOSE);
		String msgType = comingSp.getAsString(PARAM_KEY_TYPE);
		String senderMember = comingSp.getAsString(PARAM_KEY_SENDER_MEMBER);
		String senderType = comingSp.getAsString(PARAM_KEY_SENDER_TYPE);
		String messageIdOid = comingSp.getAsString(PARAM_KEY_MESSAGE_OID);
		String isin = comingSp.getAsString(PARAM_KEY_ISIN);
		String description = comingSp.getAsString(PARAM_KEY_DESCRIPTION);
		String opStat = comingSp.getAsString(PARAM_KEY_OP_STAT);
		String endDate = comingSp.getAsString(PARAM_KEY_END_DATE);

		SP privilage = new SP();
		privilage.put(PARAM_KEY_USER_CODE, userCode);
		privilage.put(PARAM_KEY_MSG_TYPE, msgType);
		privilage.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
		privilage.put(PARAM_KEY_MBR_ID, senderMember);
		SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

		try {
			session = HibernateUtil.getSession();

			// Kıymet Kontrolü yapılır.(bk. OR40 ISIN-MIC GEÇERLİLİK KONTROLÜ
			// Use Case’I)
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put(PARAM_KEY_ISIN, isin);
			securitySP.put(PARAM_KEY_MIC, KSPConstants.MICS_XIST);
			securitySP.put(PARAM_KEY_USER_TYPE, senderType);
			securitySP.put(PARAM_KEY_MSG_TYPE, msgType);
			securitySP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
			String isinMicOid = ServiceExecuter.execute(securitySP).getAsString(PARAM_KEY_ISIN_MIC_OID);

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.TM621_errorCode, "Son Tarih Güncel Tarihten Küçük Olamaz.");

			if (opStat != null && !opStat.equals(""))
				throw new KSPException(ErrorConstants.TM622_errorCode, "Ekleme Yaparken Durum Kodu Boş Olmalıdır.");

			Query<?> query = session.createQuery("select exSec, isinmic.isin.isin from ExemptSecTransfer as exSec, IsinsMic isinmic " +
					"where exSec.isinMicOid = isinmic.objid " +
					"and isinmic.isin.isin = :isin " +
					"and isinmic.mic.mic = :mic " +
					"and exSec.opStat = :opStat ");

			query.setParameter("isin", isin);
			query.setParameter("mic", KSPConstants.MICS_XIST);
			query.setParameter("opStat", SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_ENTRY);

			List list = query.list();

			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.TM623_errorCode,
						"DÖNÜŞÜM YAPILMAYACAK KIYMET BİLGİLERİ (EXEMPT_SECURITY_TRANSFER) Tablosunda Aynı ISINa Ait GR-GİRİŞ durumunda kayıt olmamalıdır.");

			ExemptSecTransfer exSecTrans = new ExemptSecTransfer();

			exSecTrans.setIsinMicOid(isinMicOid);
			exSecTrans.setOpStat(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_ENTRY);
			exSecTrans.setEntMsgIdOid(messageIdOid);
			exSecTrans.setDescription(description);
			exSecTrans.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));

			session.save(exSecTrans);
			session.flush();

			// Mesaj BILDIRIM sistemine iletilir.
			SecuritiesUtil.call_NOTIFICATION(comingSp, "1", ErrorConstants._0000_errorCode, MESSAGE_SUCCESS);

			msgFunction = SecuritiesConstants.PURPOSE_APPROVE_SEC_TRANSFER_EXEMPT;

			privilage = new SP();
			privilage.put(PARAM_KEY_USER_CODE, userCode);
			privilage.put(PARAM_KEY_MSG_TYPE, msgType);
			privilage.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
			privilage.put(PARAM_KEY_MBR_ID, senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			comingSp.put(PARAM_KEY_PURPOSE, SecuritiesConstants.PURPOSE_APPROVE_SEC_TRANSFER_EXEMPT);
			comingSp.put(PARAM_KEY_OBJID, exSecTrans.getObjid());
			spin.put(PARAM_KEY_SP, comingSp);
			spin.setServiceName(MksServiceEnum.SECURITIES_APPROVE_SEC_TRANSFER_EXEMPT);
			ServiceExecuter.execute(spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_APPROVE_SEC_TRANSFER_EXEMPT)
	public SP processApprove(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		SP comingSp = spin.get(PARAM_KEY_SP).toSP();

		String userCode = comingSp.getAsString(PARAM_KEY_SENDER);
		String msgFunction = comingSp.getAsString(PARAM_KEY_PURPOSE);
		String msgType = comingSp.getAsString(PARAM_KEY_TYPE);
		String senderMember = comingSp.getAsString(PARAM_KEY_SENDER_MEMBER);
		String senderType = comingSp.getAsString(PARAM_KEY_SENDER_TYPE);
		String messageIdOid = comingSp.getAsString(PARAM_KEY_MESSAGE_OID);
		String objid = comingSp.getAsString(PARAM_KEY_OBJID);

		SP privilage = new SP();
		privilage.put(PARAM_KEY_USER_CODE, userCode);
		privilage.put(PARAM_KEY_MSG_TYPE, msgType);
		privilage.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
		privilage.put(PARAM_KEY_MBR_ID, senderMember);
		SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

		try {
			session = HibernateUtil.getSession();

			ExemptSecTransfer exSecTrans = session.get(ExemptSecTransfer.class, objid);

			// Kıymet Kontrolü yapılır.(bk. OR40 ISIN-MIC GEÇERLİLİK KONTROLÜ
			// Use Case’I)
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put(PARAM_KEY_USER_TYPE, senderType);
			securitySP.put(PARAM_KEY_MSG_TYPE, msgType);
			securitySP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
			securitySP.put(PARAM_KEY_ISIN_MIC_OID, exSecTrans.getIsinMicOid());
			ServiceExecuter.execute(securitySP).getAsString(PARAM_KEY_ISIN_MIC_OID);

			Query<?> query = session.createQuery("select exSec from ExemptSecTransfer as exSec " +
					"where exSec.isinMicOid = :isinMicOid " +
					"and exSec.opStat = :opStat ");

			query.setParameter("isinMicOid", exSecTrans.getIsinMicOid());
			query.setParameter("opStat", SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_APPROVE);

			List list = query.list();

			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.TM624_errorCode,
						"DÖNÜŞÜM YAPILMAYACAK KIYMET BİLGİLERİ (EXEMPT_SECURITY_TRANSFER) Tablosunda Aynı ISINa Ait ON-ONAY durumunda kayıt olmamalıdır.");
 
			EntityUtil.lockObjectWithNoWait(exSecTrans);

			exSecTrans.setOpStat(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_APPROVE);
			exSecTrans.setAppMsgIdOid(messageIdOid);

			EntityUtil.saveOrUpdateEntity(exSecTrans);
			session.flush();

			// Mesaj BILDIRIM sistemine iletilir.
			SecuritiesUtil.call_NOTIFICATION(comingSp, "1", ErrorConstants._0000_errorCode, MESSAGE_SUCCESS);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;

	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_CANCEL_SEC_TRANSFER_EXEMPT)
	public SP processCancel(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		SP comingSp = spin.get(PARAM_KEY_SP).toSP();

		String userCode = comingSp.getAsString(PARAM_KEY_SENDER);
		String msgFunction = comingSp.getAsString(PARAM_KEY_PURPOSE);
		String msgType = comingSp.getAsString(PARAM_KEY_TYPE);
		String senderMember = comingSp.getAsString(PARAM_KEY_SENDER_MEMBER);
		String messageIdOid = comingSp.getAsString(PARAM_KEY_MESSAGE_OID);
		String objid = comingSp.getAsString(PARAM_KEY_OBJID);

		SP privilage = new SP();
		privilage.put(PARAM_KEY_USER_CODE, userCode);
		privilage.put(PARAM_KEY_MSG_TYPE, msgType);
		privilage.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
		privilage.put(PARAM_KEY_MBR_ID, senderMember);
		SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

		try {
			session = HibernateUtil.getSession();

			ExemptSecTransfer exSecTrans = session.get(ExemptSecTransfer.class, objid);

			if (exSecTrans.getOpStat().equals(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_CANCEL))
				throw new KSPException(ErrorConstants.TM625_errorCode,
						"DÖNÜŞÜM YAPILMAYACAK KIYMET BİLGİLERİ (EXEMPT_SECURITY_TRANSFER) Tablosunda Aynı ISINa Ait GR-GİRİŞ veya ON-ONAY durumunda kayıt olmamalıdır.");
 
			EntityUtil.lockObjectWithNoWait(exSecTrans);

			/**
			 * ON durumundaki bir kayıt iptal ediliyorsa EXEMPT_INVESTORS
			 * tablosundaki kayıtlar da iptal edilir.
			 */
			if (StringUtils.equals(SecuritiesConstants.OP_STAT_APPROVE, exSecTrans.getOpStat())) {
				Query<?> query = session.createQuery("select exInv from ExemptInvestor exInv " +
						"where exInv.isinMicOid =:isinMicOid " +
						"and exInv.endDate = to_date(:endDate, 'YYYYMMDD') ");

				query.setParameter("isinMicOid", exSecTrans.getIsinMicOid());
				query.setParameter("endDate", new MKKDateTime(exSecTrans.getEndDate()).toString());

				List list = query.list();
				ExemptInvestor exInv = null;
				for (int i = 0; i < list.size(); i++) {
					exInv = (ExemptInvestor) list.get(i);
					exInv.setOpStat(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_CANCEL);
					EntityUtil.saveOrUpdateEntity(exInv);
				}
			}
			exSecTrans.setOpStat(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_CANCEL);
			exSecTrans.setAppMsgIdOid(messageIdOid);

			session.update(exSecTrans);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(comingSp, "1", ErrorConstants._0000_errorCode, MESSAGE_SUCCESS);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}
}