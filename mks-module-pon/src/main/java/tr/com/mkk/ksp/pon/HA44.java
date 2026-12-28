/**
 * 
 */
package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.exception.DaoException;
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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.OverseasExpOp;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtOperation;

/**
 * @author mcopur
 *
 * 
 */
@Component(name = MksComponent.Pon)
public class HA44 {
	/**
	 * @throws KSPException
	 * @throws DaoException
	 */
	@MksService(serviceName = MksServiceEnum.HA44_KABUL_GIRIS)
	public SP processOrder_FIRST_CONFIRM(SP orderSP) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();

		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString("SENDER_MEMBER"));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", KSPConstants.MICS_XIST);
			ServiceExecuter.execute(issuerMemberSP);

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString("ISIN"));
			securitySP.put("MIC", KSPConstants.MICS_XIST);
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			OverseasExpOp overSeas = PonUtil.getInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString("REFERENCE")));

			if (!overSeas.getOpStat().equals("ON")) {
				throw new KSPException(ErrorConstants.H306_errorCode, "Kabul Giriş Yapılacak Kaydın Durumu ON Olmalıdır.");
			}
			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}
			if (spIsin.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);

			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));

			if (!StringUtils.equals(isinMic.getIsin().getKaydiIhrac(), KSPConstants.HAYIR) || !StringUtils.equals(isinMic.getIsin().getSalePlace(), PonConstants.YURT_DISI)) {
				throw new KSPException(ErrorConstants.H305_errorCode, "");
			}
			if (StringUtils.isEmpty(isinMic.getIsin().getSalePlace()) || StringUtils.isEmpty(isinMic.getIsin().getSatisSekli()))
				throw new KSPException(ErrorConstants.HA32_errorCode, "");

			if (overSeas.getOpType().equals("A")) {
				LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(overSeas.getIssueLimitNo(), spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);
				BigDecimal remainderLimit = lmtIssueLmt.getRemainder();
				BigDecimal amount = overSeas.getIssueAmount();
				if (!(StringUtils.contains(lmtIssueLmt.getSaleType(), isinMic.getIsin().getSatisSekli()))) {
					throw new KSPException(ErrorConstants.HA17_errorCode, "");
				}
				if (overSeas.getOpType().equals("A")) {
					if (remainderLimit.compareTo(amount) < 0)
						throw new KSPException(ErrorConstants.HA31_errorCode, "");
				}
			}
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(overSeas);
				session.refresh(overSeas);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			overSeas.setOpStat(KSPConstants.ORDER_STATUE_FIRST_ACCEPT);
			session.update(overSeas);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * @throws KSPException
	 * @throws DaoException
	 */
	@MksService(serviceName = MksServiceEnum.HA44_KABUL_ONAY)
	public SP processOrder_CONFIRM(SP orderSP) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();
		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString("SENDER_MEMBER"));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", KSPConstants.MICS_XIST);
			ServiceExecuter.execute(issuerMemberSP);

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString("ISIN"));
			securitySP.put("MIC", KSPConstants.MICS_XIST);
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			OverseasExpOp overSeas = PonUtil.getInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString("REFERENCE")));
			if (!overSeas.getOpStat().equals("KG")) {
				throw new KSPException(ErrorConstants.H307_errorCode, "Kabul Onay Yapılmak İstenen Kaydın Durumu KG Olmalıdır.");
			}
			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}
			if (spIsin.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);
			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));
			if (!StringUtils.equals(isinMic.getIsin().getKaydiIhrac(), KSPConstants.HAYIR) || !StringUtils.equals(isinMic.getIsin().getSalePlace(), PonConstants.YURT_DISI)) {
				throw new KSPException(ErrorConstants.H305_errorCode, "");
			}
			if (StringUtils.isEmpty(isinMic.getIsin().getSalePlace()) || StringUtils.isEmpty(isinMic.getIsin().getSatisSekli()))
				throw new KSPException(ErrorConstants.HA32_errorCode, "");

			if (overSeas.getOpType().equals("A")) {
				LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(overSeas.getIssueLimitNo(), spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);
				BigDecimal remainderLimit = lmtIssueLmt.getRemainder();
				BigDecimal amount = overSeas.getIssueAmount();
				BigDecimal newAmount = null;
				if (!(StringUtils.contains(lmtIssueLmt.getSaleType(), isinMic.getIsin().getSatisSekli()))) {
					throw new KSPException(ErrorConstants.HA17_errorCode, "");
				}
				if (overSeas.getOpType().equals("A")) {
					if (remainderLimit.compareTo(amount) < 0)
						throw new KSPException(ErrorConstants.HA31_errorCode, "");
				}
				if (overSeas.getOpType().equals("A")) {
					newAmount = remainderLimit.subtract(amount);
					lmtIssueLmt.setRemainder(newAmount);
					session.update(lmtIssueLmt);
				}
				LmtOperation lmtOperation = new LmtOperation();
				lmtOperation.setIssueLimit(lmtIssueLmt);
				lmtOperation.setAmount(amount);
				lmtOperation.setIsinMicOid(overSeas.getIsinMicOid());
				lmtOperation.setOpDate(new MKKDateTime().getDateTime());
				lmtOperation.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				session.save(lmtOperation);
			}
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(overSeas);
				session.refresh(overSeas);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			overSeas.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
			session.update(overSeas);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.HA44_CANCEL)
	public SP processOrder_CANCEL(SP orderSP) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();
		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			OverseasExpOp overSeas = PonUtil.getInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString("REFERENCE")));
			if (overSeas.getOpType().equals("A") && !overSeas.getOpStat().equals("ON") && !overSeas.getOpStat().equals("KG")) {
				throw new KSPException(ErrorConstants.H306_errorCode, "İptal Edilmek İstenen Kaydın Durumu ON veya KO Olmalıdır.");
			}
			if (overSeas.getOpType().equals("I") && !overSeas.getOpStat().equals("IG")) {
				throw new KSPException(ErrorConstants.H309_errorCode, "Kaydın durumu IG: İptal Giriş olmalıdır.");
			}
			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);

			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));
			if (!StringUtils.equals(isinMic.getIsin().getKaydiIhrac(), KSPConstants.HAYIR) || !StringUtils.equals(isinMic.getIsin().getSalePlace(), PonConstants.YURT_DISI)) {
				throw new KSPException(ErrorConstants.H305_errorCode, "");
			}
			if (StringUtils.isEmpty(isinMic.getIsin().getSalePlace()) || StringUtils.isEmpty(isinMic.getIsin().getSatisSekli())) {
				throw new KSPException(ErrorConstants.HA32_errorCode, "");
			}
			if (overSeas.getOpType().equals("A") || overSeas.getOpType().equals("I")) {
				LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(overSeas.getIssueLimitNo(), spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);
				BigDecimal remainderLimit = lmtIssueLmt.getRemainder();
				BigDecimal amount = overSeas.getIssueAmount();
				if (overSeas.getOpType().equals("I")) {
					BigDecimal amountVal = lmtIssueLmt.getAmount().subtract(remainderLimit).subtract(lmtIssueLmt.getCanceledRemainder());
					if (amountVal.compareTo(amount) < 0)
						throw new KSPException(ErrorConstants.HA28_errorCode, "");
				}
			}
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(overSeas);
				session.refresh(overSeas);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			overSeas.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
			if (overSeas.getOpType().equals("I")) {
				OverseasExpOp overSeasExp = PonUtil.getInfoFromRefNo(new BigDecimal(overSeas.getRefNo()));
				overSeasExp.setCheck("Y");
				session.update(overSeasExp);
			}
			session.update(overSeas);
			session.flush();

			String mbrId = PonUtil.getMemberSP("", spIsin.getAsString("MBR_ID_OID")).getAsString("MBR_ID");
			orderSP.put("MBR_ID", mbrId);
			orderSP.put("REFERENCE", orderSP.getAsString("REFERENCE"));
			orderSP.put("OP_TYPE", orderSP.getAsString("OP_TYPE"));
			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * @throws KSPException
	 * @throws DaoException
	 */
	@MksService(serviceName = MksServiceEnum.HA44_IPTAL_GIRIS)
	public SP processOrder_CANCEL_ENTRY(SP orderSP) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();
		SP spOut = new SP();
		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString("SENDER_MEMBER"));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", KSPConstants.MICS_XIST);
			ServiceExecuter.execute(issuerMemberSP);

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString("ISIN"));
			securitySP.put("MIC", KSPConstants.MICS_XIST);
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			OverseasExpOp overSeas = PonUtil.getInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString("REFERENCE")));
			String requestId = PonUtil.createNewReferenceNumber();

			if (!overSeas.getOpStat().equals("KO")) {
				throw new KSPException(ErrorConstants.H308_errorCode, "İptal Giriş Yapılacak Kaydın Durumu KO Olmalıdır.");
			}
			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}
			if (spIsin.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);
			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));

			if (!StringUtils.equals(isinMic.getIsin().getKaydiIhrac(), KSPConstants.HAYIR) || !StringUtils.equals(isinMic.getIsin().getSalePlace(), PonConstants.YURT_DISI)) {
				throw new KSPException(ErrorConstants.H305_errorCode, "");
			}
			if (StringUtils.isEmpty(isinMic.getIsin().getSalePlace()) || StringUtils.isEmpty(isinMic.getIsin().getSatisSekli())) {
				throw new KSPException(ErrorConstants.HA32_errorCode, "");
			}
			LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(overSeas.getIssueLimitNo(), spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);
			BigDecimal remainderLimit = lmtIssueLmt.getRemainder();
			BigDecimal amount = overSeas.getIssueAmount();
			if (!(StringUtils.contains(lmtIssueLmt.getSaleType(), isinMic.getIsin().getSatisSekli()))) {
				throw new KSPException(ErrorConstants.HA17_errorCode, "");
			}
			BigDecimal amountVal = lmtIssueLmt.getAmount().subtract(remainderLimit).subtract(lmtIssueLmt.getCanceledRemainder());
			if (amountVal.compareTo(amount) < 0)
				throw new KSPException(ErrorConstants.HA28_errorCode, "");

			overSeas.setCheck("N");
			session.update(overSeas);

			OverseasExpOp overSeasExpOp = new OverseasExpOp();
			overSeasExpOp.setIssueAmount(amount);
			overSeasExpOp.setIssueDate(overSeas.getIssueDate());
			overSeasExpOp.setIssueLimitNo(overSeas.getIssueLimitNo());
			overSeasExpOp.setNominal(overSeas.getNominal());
			overSeasExpOp.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			overSeasExpOp.setIsinMicOid(overSeas.getIsinMicOid());
			overSeasExpOp.setOrderNo("1");
			overSeasExpOp.setOpDate(overSeas.getOpDate());
			overSeasExpOp.setCurrDate(overSeas.getCurrDate());
			overSeasExpOp.setReference(requestId);
			overSeasExpOp.setRefNo(overSeas.getReference());
			overSeasExpOp.setOpType("I");
			overSeasExpOp.setOpStat("IG");

			session.save(overSeasExpOp);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * @throws KSPException
	 * @throws DaoException
	 */
	@MksService(serviceName = MksServiceEnum.HA44_IPTAL_ONAY)
	public SP processOrder_CANCEL_CONFIRM(SP orderSP) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();
		try {
			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));
			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP issuerMemberSP = new SP();
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString("SENDER_MEMBER"));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSP.put("MIC_CODE", KSPConstants.MICS_XIST);
			ServiceExecuter.execute(issuerMemberSP);

			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString("ISIN"));
			securitySP.put("MIC", KSPConstants.MICS_XIST);
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			OverseasExpOp overSeas = PonUtil.getInfoFromRerenceNumber(new BigDecimal(orderSP.getAsString("REFERENCE")));
			if (!overSeas.getOpStat().equals("IG")) {
				throw new KSPException(ErrorConstants.H309_errorCode, "İptal Onay Yapılmak İstenen Kaydın Durumu IG Olmalıdır.");
			}
			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}
			if (spIsin.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN_MIC_OID", overSeas.getIsinMicOid());
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);
			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));
			if (!StringUtils.equals(isinMic.getIsin().getKaydiIhrac(), KSPConstants.HAYIR) || !StringUtils.equals(isinMic.getIsin().getSalePlace(), PonConstants.YURT_DISI)) {
				throw new KSPException(ErrorConstants.H305_errorCode, "");
			}
			if (StringUtils.isEmpty(isinMic.getIsin().getSalePlace()) || StringUtils.isEmpty(isinMic.getIsin().getSatisSekli())) {
				throw new KSPException(ErrorConstants.HA32_errorCode, "");
			}
			LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(overSeas.getIssueLimitNo(), spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);
			BigDecimal remainderLimit = lmtIssueLmt.getRemainder();
			BigDecimal amount = overSeas.getIssueAmount();
			BigDecimal newAmount = null;
			if (!(StringUtils.contains(lmtIssueLmt.getSaleType(), isinMic.getIsin().getSatisSekli()))) {
				throw new KSPException(ErrorConstants.HA17_errorCode, "");
			}
			BigDecimal amountVal = lmtIssueLmt.getAmount().subtract(remainderLimit).subtract(lmtIssueLmt.getCanceledRemainder());
			if (amountVal.compareTo(amount) < 0)
				throw new KSPException(ErrorConstants.HA28_errorCode, "");
			newAmount = remainderLimit.add(amount);
			lmtIssueLmt.setRemainder(newAmount);
			session.update(lmtIssueLmt);

			LmtOperation lmtOperation = new LmtOperation();
			lmtOperation.setIssueLimit(lmtIssueLmt);
			lmtOperation.setAmount(amount);
			lmtOperation.setIsinMicOid(overSeas.getIsinMicOid());
			lmtOperation.setOpDate(new MKKDateTime().getDateTime());
			lmtOperation.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			session.save(lmtOperation);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(overSeas);
				session.refresh(overSeas);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}
			overSeas.setOpStat("IO");
			session.update(overSeas);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}
