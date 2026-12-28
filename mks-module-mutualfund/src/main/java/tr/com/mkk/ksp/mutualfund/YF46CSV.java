package tr.com.mkk.ksp.mutualfund;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfPerfFeeDeclaration;

/**
 * YF46 TEFAS Fon Performans Ücreti Bildirim CSV
 * 
 * @author merden
 */
@Component(name = MksComponent.MutualFund)
public class YF46CSV {

	/**
	 * YF46_ENTRY_CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF46_ENTRY_CSV)
	public SP processCSV(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = null;
		CsvReader csv = null;
		String msgId = "";
		String orderIdx = "1";
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP = new SP();
			msgId = spin.getAsString("MESSAGE_OID");

			while (csv.readRecord()) {

				csvRow = csv.getRawRecord();

				orderIdx = csv.get(0);
				String fonKurucuKodu = csv.get(1);
				String baslangicTarihi = csv.get(2);
				String bitisTarihi = csv.get(3);
				String yatirimKurulusKod = csv.get(4);
				String isin = csv.get(5);
				String hesapNo = csv.get(6);
				String perfNedenKod = csv.get(7);
				String ucret = csv.get(8);

				orderSP.put("ORDER_INDEX", orderIdx);
				orderSP.put("FON_KURUCU_KODU", fonKurucuKodu);
				orderSP.put("BASLANGIC_TARIHI", baslangicTarihi);
				orderSP.put("BITIS_TARIHI", bitisTarihi);
				orderSP.put("YATIRIM_KURULUS_KOD", yatirimKurulusKod);
				orderSP.put("ISIN", isin);
				orderSP.put("HESAP_NO", hesapNo);
				orderSP.put("PERF_NEDEN_KOD", perfNedenKod);
				orderSP.put("UCRET", ucret);

				orderSP.put("FROM_CSV", "true");
				orderSP.put("CSV_ROW", csvRow);
				orderSP.putAll(spin);

				orderSP.setServiceName(MksServiceEnum.YF46_ENTRY_PROCESS);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
				orderSP.clear();
			}

		}
		catch (Exception e) {
			if (csvRow != null) {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgId, orderIdx, csvRow,
						new KSPException(e));
			}
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

	/**
	 * YF46_ENTRY_PROCESS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF46_ENTRY_PROCESS)
	public SP process(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = null;
		String msgId = "";
		String orderIdx = "";
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			csvRow = spin.getAsString("CSV_ROW");
			orderIdx = spin.getAsString("ORDER_INDEX");
			msgId = spin.getAsString("MESSAGE_OID");

			SP isinsMicSP = MutualFundUtil.getSecurityByIsinMic(spin.getAsString("ISIN"), KSPConstants.MICS_XXXX);

			validate(spin);

			MfPerfFeeDeclaration mfd = new MfPerfFeeDeclaration();

			mfd.setAccNo(spin.getAsString("HESAP_NO"));
			mfd.setEndDate(tr.com.mkk.ksp.common.date.MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("BITIS_TARIHI")));
			mfd.setIsinMicOid(isinsMicSP.getAsString("ISIN_MIC_OID"));
			mfd.setIssuerMbrOid(isinsMicSP.getAsString("ISSUER_MBR_OID"));
			mfd.setLoadDate(new MKKDateTime().getDateTime());
			mfd.setMbrIdOid(new MemberModel().findByMbrId(spin.getAsString("YATIRIM_KURULUS_KOD")).getObjid());
			mfd.setReasonCode(spin.getAsString("PERF_NEDEN_KOD"));
			mfd.setStartDate(tr.com.mkk.ksp.common.date.MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("BASLANGIC_TARIHI")));
			mfd.setFee(spin.get("UCRET").toBigDecimal());

			Query<?> query = session.createQuery("select mfd from MfPerfFeeDeclaration mfd where mfd.accNo = :accNo and mfd.endDate = :endDate "
					+ " and mfd.isinMicOid = :isinMicOid and mfd.issuerMbrOid = :issuerMbrOid and mfd.loadDate = :loadDate "
					+ " and mfd.mbrIdOid = :mbrIdOid and mfd.reasonCode = :reasonCode and mfd.startDate = :startDate and mfd.fee = :fee ");

			query.setParameter("accNo", mfd.getAccNo());
			query.setParameter("endDate", mfd.getEndDate());
			query.setParameter("isinMicOid", mfd.getIsinMicOid());
			query.setParameter("issuerMbrOid", mfd.getIssuerMbrOid());
			query.setParameter("loadDate", mfd.getLoadDate());
			query.setParameter("mbrIdOid", mfd.getMbrIdOid());
			query.setParameter("reasonCode", mfd.getReasonCode());
			query.setParameter("startDate", mfd.getStartDate());
			query.setParameter("fee", mfd.getFee());

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.YF80_errorCode, "Tabloda aynı olan geçerli başka kayıt olmamlıdır.");

			session.save(mfd);
			session.flush();

			MessageDetailUtil.createMessageDetailWithNewTrx(msgId, orderIdx, csvRow, null);

		}
		catch (Exception e) {

			if (csvRow != null) {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgId, orderIdx, csvRow,
						new KSPException(e));
			}

		}
		return outSP;
	}

	public static SP validate(SP spin) throws KSPException {
		SP spOut = new SP();
		try {

			// OR40
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", spin.getAsString("ISIN"));
			securitySP.put("MIC", KSPConstants.MICS_XXXX);
			securitySP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", spin.getAsString("TYPE"));
			securitySP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			try {
				ServiceExecuter.execute(securitySP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR40_errorCode, "", new String[] { e.getCode(), e.getMessage() });
			}

			// OR44
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
			memberSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			memberSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			memberSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			memberSP.put("SEND_OR_RECEIVE", "S");
			try {
				ServiceExecuter.execute(memberSP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR44_errorCode, "OR44");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}

}