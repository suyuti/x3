/**
 * 
 */
package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.OverseasExpOp;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;

/**
 * @author mcopur
 *
 */
@Component(name = MksComponent.Pon)
public class HA40 {
	@MksService(serviceName = MksServiceEnum.SERVICE_HA40_NEW)
	public SP processOrder_NEW_PON(SP orderSP) throws NumberFormatException, Exception {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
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
			if (!orderSP.getAsString("MEMBER_CODE").equals(orderSP.getAsString("SENDER_MEMBER"))) {
				throw new KSPException(ErrorConstants.U018_errorCode, "İhraçcı Üye kodu, mesajı gönderen üye kodu ile aynı olmalıdır.");
			}
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", orderSP.getAsString("ISIN"));
			securitySP.put("MIC", KSPConstants.MICS_XIST);
			securitySP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			securitySP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			ServiceExecuter.execute(securitySP);

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString("ADDITIONAL_DEF_CODE"));
			addDefCodeSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", orderSP.getAsString("MEMBER_CODE"));
			ServiceExecuter.execute(addDefCodeSP);

			String mbrOid = PonUtil.getMemberSP(orderSP.getAsString("MEMBER_CODE"), "").getAsString("MBR_OID");
			String islemTipi = orderSP.getAsString("OP_TYPE");
			String isin = orderSP.getAsString("ISIN");

			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN", isin);
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN", isin);
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);

			if (spIsin.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			else if (!spIsin.getAsString("MBR_ID_OID").equals(mbrOid))
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu :" + isin
						+ " olan kıymetin ihraçcı üyesi belirtilen üyeden farklı olarak MKK sisteminde tanımlı");

			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));
			String isinCurrCode = CacheHelper.getCacheByOid(isinMic.getCurrCode(), Currency.class).getCurrencyCode();

			if (StringUtils.isEmpty(isinMic.getIsin().getSalePlace()) || StringUtils.isEmpty(isinMic.getIsin().getSatisSekli()))
				throw new KSPException(ErrorConstants.HA32_errorCode, "");

			if (!StringUtils.equals(isinMic.getIsin().getKaydiIhrac(), KSPConstants.HAYIR) || !StringUtils.equals(isinMic.getIsin().getSalePlace(), PonConstants.YURT_DISI)) {
				throw new KSPException(ErrorConstants.H305_errorCode, "");
			}
			String requestId = PonUtil.createNewReferenceNumber();
			spout.put("TALEP_ID", requestId);

			if (islemTipi.equals("I")) {
				String limitNo = orderSP.getAsString("LIMIT_NO");
				LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(limitNo, spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);
				if (lmtIssueLmt == null) {
					throw new KSPException(ErrorConstants.HA15_errorCode, "");
				}
				if (!(StringUtils.contains(lmtIssueLmt.getSaleType(), isinMic.getIsin().getSatisSekli()))) {
					throw new KSPException(ErrorConstants.HA17_errorCode, "");
				}
				String limitCurrCode = CacheHelper.getCacheByOid(lmtIssueLmt.getCurrCodeOid(), Currency.class).getCurrencyCode();
				if (!StringUtils.equals(lmtIssueLmt.getCurrCodeOid(), isinMic.getCurrCode())) {
					if (!limitCurrCode.equals(KSPConstants.CURR_CODE_TRY) && !isinCurrCode.equals(KSPConstants.CURR_CODE_TRY))
						if (islemTipi.equals("I") && StringUtils.isEmpty(orderSP.getAsString("KUR_TARIH")))
							throw new KSPException(ErrorConstants.H228_errorCode, "İhraç kur tarihi girilmelidir.");
				}
				MKKDateTime processDate = new MKKDateTime(orderSP.getAsString("PROCESS_DATE"));
				if (MKKDateTimeUtil.isBeforeDate(processDate, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.T065_errorCode,
							" İşlem tarihi :" + processDate.toString() + " güncel tarihten büyük yada eşit olmalıdır.");

				BigDecimal remainderLimit = lmtIssueLmt.getRemainder();
				BigDecimal amount = orderSP.get("USED_LIMIT").toBigDecimal();

				if (remainderLimit.compareTo(amount) < 0)
					throw new KSPException(ErrorConstants.HA31_errorCode, "");

				OverseasExpOp overSeasExpOp = new OverseasExpOp();
				overSeasExpOp.setIssueAmount(amount);
				overSeasExpOp.setIssueDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("IHRAC_TARIH")));
				overSeasExpOp.setIssueLimitNo(limitNo);
				overSeasExpOp.setNominal(orderSP.get("NOMINAL").toBigDecimal());
				overSeasExpOp.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				overSeasExpOp.setIsinMicOid(spIsinMic.getAsString("ISIN_MIC_OID"));
				overSeasExpOp.setOrderNo("1");
				overSeasExpOp.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROCESS_DATE")));
				overSeasExpOp.setCurrDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("KUR_TARIH")));
				overSeasExpOp.setReference(requestId);
				overSeasExpOp.setOpType("A");
				overSeasExpOp.setOpStat("GR");
				session.save(overSeasExpOp);
				session.flush();

			}
			else if (orderSP.getAsString("OP_TYPE").equals("KI")) {
				OverseasExpOp overSeasExpOp = new OverseasExpOp();
				overSeasExpOp.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				overSeasExpOp.setIsinMicOid(spIsinMic.getAsString("ISIN_MIC_OID"));
				overSeasExpOp.setOrderNo("1");
				overSeasExpOp.setOpType("K");
				overSeasExpOp.setOpStat("GR");
				overSeasExpOp.setItfaNominal(orderSP.get("ITFA_NOMINAL").toBigDecimal());
				overSeasExpOp.setNominal(orderSP.get("NOMINAL").toBigDecimal());
				overSeasExpOp.setRedemptionDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("ITFA_DATE")));
				overSeasExpOp.setReference(requestId);
				session.save(overSeasExpOp);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}
