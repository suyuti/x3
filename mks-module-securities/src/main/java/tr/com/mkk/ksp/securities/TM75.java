package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REG_NO_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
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

@Component(name = MksComponent.Securities)
public class TM75 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_NEW_INVESTOR_EXEMPT)
	public SP processNew(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			String userCode       = spIn.getAsString(PARAM_KEY_SENDER);
			String msgFunction    = spIn.getAsString(PARAM_KEY_PURPOSE);
			String msgType        = spIn.getAsString(PARAM_KEY_TYPE);
			String senderType     = spIn.getAsString(PARAM_KEY_SENDER_TYPE);
			String senderMember   = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String messageIdOid   = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			BigDecimal amount     = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
			String regNo          = spIn.getAsString(PARAM_KEY_REG_NO);

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_TABLE); i++) {

				if (spIn.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
					String isin       = spIn.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN);
					String endDate    = spIn.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_END_DATE);
					String isinMicOid = SecuritiesUtil.validateAndGetIsinMicOid(isin, KSPConstants.MICS_XIST, senderType, msgType, msgFunction);

					if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(true)))
						throw new KSPException(ErrorConstants.TM621_errorCode, "Son Tarih Güncel Tarihten Küçük Olamaz.");

					String paramKeyInvOid = checkY017(regNo);

					checkTM860(isinMicOid, endDate, paramKeyInvOid);

					checkTM861(isinMicOid, endDate);

					if (amount.compareTo(BigDecimal.ZERO) <= 0)
						throw new KSPException(ErrorConstants.TM369_errorCode, "Adet sıfırdan büyük olmalıdır.");

					ExemptInvestor exemptInv = new ExemptInvestor();
					exemptInv.setIsinMicOid(isinMicOid);
					exemptInv.setAmount(amount);
					exemptInv.setRemainder(amount);
					exemptInv.setRegNoOid(paramKeyInvOid);
					exemptInv.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
					exemptInv.setOpStat(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_ENTRY);
					exemptInv.setEntMsgIdOid(messageIdOid);

					EntityUtil.saveOrUpdateEntity(exemptInv);
				}
			}

			HibernateUtil.getSession().flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_DESC);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_APPROVE_INVESTOR_EXEMPT)
	public SP processApprove(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();	
			
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String msgFunction  = spIn.getAsString(PARAM_KEY_PURPOSE);
			String msgType      = spIn.getAsString(PARAM_KEY_TYPE);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String senderType   = spIn.getAsString(PARAM_KEY_SENDER_TYPE);
			String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			BigDecimal amount   = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
			String objid        = spIn.getAsString(PARAM_KEY_OBJID);
			String isin         = spIn.getAsString(PARAM_KEY_ISIN);
			String endDate      = spIn.getAsString(PARAM_KEY_END_DATE);
			String regNo        = spIn.getAsString(PARAM_KEY_REG_NO);

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);

			ExemptInvestor exemptInv = session.get(ExemptInvestor.class, objid);

			EntityUtil.lockObjectWithNoWait(exemptInv);

			String isinMicOid = SecuritiesUtil.validateAndGetIsinMicOid(isin, KSPConstants.MICS_XIST, senderType, msgType, msgFunction);

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.TM621_errorCode, "Son Tarih Güncel Tarihten Küçük Olamaz.");

			String paramKeyOid = checkY017(regNo);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select exInv                                            ");
			queryBuilder.append("   from ExemptInvestor exInv                             ");
			queryBuilder.append("  where exInv.isinMicOid = :isinMicOid                   ");
			queryBuilder.append("    and exInv.opStat     = :opStat                       ");
			queryBuilder.append("    and exInv.endDate    = to_date(:endDate, 'YYYYMMDD') ");
			queryBuilder.append("    and exInv.regNoOid   = :regNoOid                     ");
			
			Query<ExemptInvestor> exemptInvestorQuery = session.createQuery(queryBuilder.toString());
			exemptInvestorQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			exemptInvestorQuery.setParameter(QUERY_PARAM_OP_STAT,      SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_APPROVE);
			exemptInvestorQuery.setParameter(QUERY_PARAM_END_DATE,     endDate);
			exemptInvestorQuery.setParameter(QUERY_PARAM_REG_NO_OID,   paramKeyOid);
			
			List<ExemptInvestor> exemptInvestorList = exemptInvestorQuery.list();

			if (!exemptInvestorList.isEmpty() || !StringUtils.equals(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_ENTRY, exemptInv.getOpStat()))
				throw new KSPException(ErrorConstants.TM862_errorCode, "Dönüşüm Yapılmayacak Kıymet İstisna Yatırımcı tablosunda aynı ısın+son tarih+yatırımcıya ait kaydın durumu GR olmalı ve ON-ONAY durumunda kayıt olmamalıdır.");

			checkTM861(isinMicOid, endDate);

			if (amount.compareTo(BigDecimal.ZERO) <= 0)
				throw new KSPException(ErrorConstants.TM369_errorCode, "Adet sıfırdan büyük olmalıdır.");

			exemptInv.setOpStat(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_APPROVE);
			exemptInv.setAppMsgIdOid(messageIdOid);

			session.update(exemptInv);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_DESC);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_CANCEL_INVESTOR_EXEMPT)
	public SP processCancel(SP spIn) throws KSPException {
		SP spOut            = new SP();

		String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
		String msgType      = spIn.getAsString(PARAM_KEY_TYPE);
		String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
		String msgFunction  = spIn.getAsString(PARAM_KEY_PURPOSE);
		String messageIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		String objid        = spIn.getAsString(PARAM_KEY_OBJID);

		SecuritiesUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);

		try {
			Session session = HibernateUtil.getSession();

			ExemptInvestor exemptInv = session.get(ExemptInvestor.class, objid);
			EntityUtil.lockObjectWithNoWait(exemptInv);

			if (!exemptInv.getOpStat().equals(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_ENTRY)
			        && !exemptInv.getOpStat().equals(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_APPROVE))
				throw new KSPException(ErrorConstants.TM863_errorCode, "Dönüşüm Yapılmayacak Kıymet İstisna Yatırımcı tablosunda aynı ısın+son tarih+yatırımcıya ait GR veya ON durumunda kayıt olmalıdır.");

			exemptInv.setOpStat(SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_CANCEL);
			exemptInv.setCanMsgIdOid(messageIdOid);

			session.update(exemptInv);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_DESC);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	private static void checkTM861(String isinMicOid, String endDate) throws DaoException, KSPException {
		Session session = HibernateUtil.getSession();
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append(" select exSec, isinmic.isin.isin                         ");
		queryBuilder.append("   from ExemptSecTransfer as exSec, IsinsMic isinmic     ");
		queryBuilder.append("  where exSec.isinMicOid = :isinMicOid                   ");
		queryBuilder.append("    and exSec.endDate    = to_date(:endDate, 'YYYYMMDD') ");

		Query<Object[]> exemptSecTransferQuery = session.createQuery(queryBuilder.toString());
		exemptSecTransferQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
		exemptSecTransferQuery.setParameter(QUERY_PARAM_END_DATE,     endDate);

		if (exemptSecTransferQuery.list().isEmpty())
			throw new KSPException(ErrorConstants.TM861_errorCode, "Dönüşüm Yapılmayacak Kıymet Bilgileri (EXEMPT_SECURITY_TRANSFER) tablosunda ISIN+ son tarih için onay durumunda kayıt olmalıdır.");
	}
	
	private static String checkY017(String regNo) throws KSPException {
		SP spInv = new SP();
		spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		spInv.put(PARAM_KEY_CRI_REG_NO, regNo);
		spInv = ServiceExecuter.execute(spInv);

		if (spInv.isEmpty())
			throw new KSPException(ErrorConstants.Y017_errorCode, "Sicil tanımlı olmalıdır!");

		return spInv.getAsString(PARAM_KEY_INV_OID);
	}

	@SuppressWarnings("unchecked")
	private static void checkTM860(String isinMicOid, String endDate, String paramKeyInvOid) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append(" select exInv                                            ");
		queryBuilder.append("   from ExemptInvestor exInv                             ");
		queryBuilder.append("  where exInv.isinMicOid = :isinMicOid                   ");
		queryBuilder.append("    and exInv.opStat in (:opStat1, :opStat2)             ");
		queryBuilder.append("    and exInv.endDate    = to_date(:endDate, 'YYYYMMDD') ");
		queryBuilder.append("    and exInv.regNoOid   = :regNoOid                     ");

		Query<ExemptInvestor> exemptInvestorQuery = session.createQuery(queryBuilder.toString());
		exemptInvestorQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
		exemptInvestorQuery.setParameter(QUERY_PARAM_OP_STAT1,     SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_ENTRY);
		exemptInvestorQuery.setParameter(QUERY_PARAM_OP_STAT2,     SecuritiesConstants.SEC_TRANSFER_EXEMPT_OP_STAT_APPROVE);
		exemptInvestorQuery.setParameter(QUERY_PARAM_END_DATE,     endDate);
		exemptInvestorQuery.setParameter(QUERY_PARAM_REG_NO_OID,   paramKeyInvOid);
		
		List<ExemptInvestor> exemptInvestorList = exemptInvestorQuery.list();

		if (!exemptInvestorList.isEmpty())
			throw new KSPException(ErrorConstants.TM860_errorCode, "Dönüşüm Yapılmayacak Kıymet İstisna Yatırımcı tablosunda aynı ısın+son tarih+yatırımcıya ait GR veya ON durumunda kayıt olmamalıdır.");
	}
}