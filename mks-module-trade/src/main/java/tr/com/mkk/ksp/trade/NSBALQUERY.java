package tr.com.mkk.ksp.trade;

import java.io.UnsupportedEncodingException;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechAccBalanceInfos;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

@Component(name = MksComponent.Trade)
public class NSBALQUERY {

	/**
	 * AS_NSDQ04_NASDAQ_BALANCE_QUERY
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 * @throws UnsupportedEncodingException
	 */
	@MksService(serviceName = MksServiceEnum.AS_NSDQ04_BISTECH_BALANCE_QUERY)
	public SP processBistechBalanceQuery(SP spin) throws KSPException {

		try {

			Session session = HibernateUtil.getSession();
			String accNo = "";
			for (int i = 0; i < spin.getSize("TABLE"); i++) {

				String isinMicOid = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(spin.getAsString("TABLE", i, "ISIN"), KSPConstants.MICS_XIST,
				        TradeUtil.getDefinedUser("SENDER", "").getAsStringNotFound("USER_TYPE"), spin.getAsString("TYPE"),
						spin.getAsString("PURPOSE")).getAsString("ISIN_MIC_OID");

				BistechAccBalanceInfos bistechBalQry = new BistechAccBalanceInfos();
				String mbrIdOid = TradeUtil.getMbrIdOidFromMbrBicCode(spin.getAsString("TABLE", i, "MBR_BIC_CODE"), KSPConstants.BIC_CODE_BRANCH);
				bistechBalQry.setMbrIdOid(mbrIdOid);
				accNo = spin.getAsString("TABLE", i, "ACC_NO");
				bistechBalQry.setAccNo(accNo);
				bistechBalQry.setIsinMicOid(isinMicOid);
				bistechBalQry.setAmount(spin.get("TABLE", i, "ADET").toBigDecimal());
				bistechBalQry.setBalanceDate(MKKDateTimeUtil.parseMKKDateTimeTWithTimeZoneFormattedString(spin.get("TABLE", i, "BAL_TARIH").toString()));
				bistechBalQry.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				spin.put("TABLE", i, "ISIN_MIC_OID", isinMicOid);
				EntityUtil.saveOrUpdateEntity(bistechBalQry);

			}
			TradeUtil.executeBalanceControlSQL(spin.getAsString("MESSAGE_OID"), spin, accNo);
			session.flush();

			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spin);

		}
		catch (Exception e) {
			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(((KSPException) e).getCode(), spin);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}