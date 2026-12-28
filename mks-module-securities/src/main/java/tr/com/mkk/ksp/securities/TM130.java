package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.TransferGuarantee;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Securities)
public class TM130 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM130_PROCESS_CSV)
	public SP processCSV(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Isin isn = null;
			SP privilage = new SP();
			privilage.put("USER_CODE", spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!KSPConstants.IHRACCI.equals(spin.getAsString("SENDER_MBR_CLASS_CODE")))
				throw new KSPException(ErrorConstants.IH06_errorCode, "Uye Turu ihraçcı olmalıdır.");
			if (StringUtils.isNotEmpty(spin.getAsString("ISIN"))) {
				isn = SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "");
				if (isn == null) {
					throw new KSPException(ErrorConstants.H049_errorCode, "Isin kodu tanımlı olmalıdır.");
				}
				else if (!isn.getMbrIdOid().equals(spin.getAsString("SENDER_MBR_OID")))
					throw new KSPException(ErrorConstants.YF60_errorCode, "Isin uyeye ait olmalıdır.");
			}

			TransferGuarantee guarantee = new TransferGuarantee();
			guarantee.setIsin(isn == null ? "" : isn.getObjid());
			guarantee.setInterestRate("".equals(spin.getAsString("INTEREST_RATE")) ? null : new BigDecimal(spin.getAsString("INTEREST_RATE")));
			guarantee.setInterestType(spin.getAsString("INTEREST_TYPE"));
			guarantee.setCreditReferance(
					"".equals(spin.getAsString("CREDIT_REFERANCE")) ? null : new BigDecimal(spin.getAsString("CREDIT_REFERANCE")));
			guarantee.setCreditBeginningDate(
					"".equals(spin.getAsString("CREDIT_BEGINNING_DATE")) ? null : new MKKDateTime(spin.getAsString("CREDIT_BEGINNING_DATE")).toString());
			guarantee.setCreditMaturityDate(
					"".equals(spin.getAsString("CREDIT_MATURITY_DATE")) ? null : new MKKDateTime(spin.getAsString("CREDIT_MATURITY_DATE")).toString());
			guarantee.setDebtor(spin.getAsString("DEBTOR"));
			guarantee.setDebtorIdentityNumber(
					"".equals(spin.getAsString("DEBTOR_IDENTITY_NUMBER")) ? null : new BigDecimal(spin.getAsString("DEBTOR_IDENTITY_NUMBER")));
			guarantee.setTotalCreditAmount(
					"".equals(spin.getAsString("TOTAL_CREDIT_AMOUNT")) ? null : new BigDecimal(spin.getAsString("TOTAL_CREDIT_AMOUNT")));
			guarantee.setLeftCreditAmount(
					"".equals(spin.getAsString("LEFT_CREDIT_AMOUNT")) ? null : new BigDecimal(spin.getAsString("LEFT_CREDIT_AMOUNT")));
			guarantee.setCurrency(spin.getAsString("CURRENCY_CODE"));
			guarantee.setExchangeInformation(
					"".equals(spin.getAsString("EXCHANGE_INFORMATION")) ? null : new BigDecimal(spin.getAsString("EXCHANGE_INFORMATION")));
			guarantee.setGuarenteesForCredit(spin.getAsString("GUARENTEES_FOR_CREDIT"));
			guarantee.setMbrIdOid(spin.getAsString("SENDER_MBR_OID"));
			guarantee.setExplanation(spin.getAsString("EXPLANATION"));

			session.save(guarantee);
			session.flush();

			if (spin.existsKey("CSV_ROW"))
				MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), spin.getAsString("MSQ_SEQ_NO"),
						spin.getAsString("CSV_ROW"), null);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), spin.getAsString("MSQ_SEQ_NO"),
					spin.getAsString("CSV_ROW"), new KSPException(e));
		}
		return null;

	}

	public static void defaultValidator(SP spIn) throws KSPException {

	}

}