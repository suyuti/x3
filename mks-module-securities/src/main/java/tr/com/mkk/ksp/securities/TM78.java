package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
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
import tr.com.mkk.ksp.securities.orm.DenominationDestructInfo;

@Component(name = MksComponent.Securities)
public class TM78 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_ADD_DENOMINATION_DESTRUCTION, queueName = "SECURITIES_QUEUE")
	public SP processNew(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		String userCode = spin.getAsString("SENDER");
		String msgFunction = spin.getAsString("PURPOSE");
		String msgType = spin.getAsString("TYPE");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String senderType = spin.getAsString("SENDER_TYPE");
		String messageIdOid = spin.getAsString("MSG_ID_OID");
		String messageSeqNo = spin.getAsString("MSQ_SEQ_NO");
		String isin = spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("SEC_ADD_DEF_CODE");
		String currencyCode = spin.getAsString("CURRENCY_CODE");
		String series = spin.getAsString("SERIES");
		String seriesGroup = spin.getAsString("SERIES_GROUP");
		BigDecimal kupur = spin.get("KUPUR").toBigDecimal();
		BigDecimal startSerialNo = spin.get("START_SERIAL_NO").toBigDecimal();
		BigDecimal endSerialNo = spin.get("END_SERIAL_NO").toBigDecimal();
		String nomBearer = spin.getAsString("NOMINEE_BEARER");
		String amount = spin.getAsString("AMOUNT");

		SP privilage = new SP();
		privilage.put("USER_CODE", userCode);
		privilage.put("MSG_TYPE", msgType);
		privilage.put("MSG_PURPOSE", msgFunction);
		privilage.put("MBR_ID", senderMember);
		SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

		try {
			session = HibernateUtil.getSession();

			// Üye kontrolü yapılır.(bk. OR44 ÜYE GEÇERLİLİK KONTROLÜ Use
			// Case’I)
			SP mbrSP = new SP();
			mbrSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			mbrSP.put("MEMBER_ID", senderMember);
			mbrSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			mbrSP.put("USER_TYPE", senderType);
			mbrSP.put("MSG_TYPE", msgType);
			mbrSP.put("MSG_FUNCTION", msgFunction);
			String mbrIdOid = ServiceExecuter.execute(mbrSP).getAsString("MBR_OID");

			// Kıymet Kontrolü yapılır.(bk. OR40 ISIN-MIC GEÇERLİLİK KONTROLÜ
			// Use Case’I)
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", KSPConstants.MICS_XIST);
			securitySP.put("USER_TYPE", senderType);
			securitySP.put("MSG_TYPE", msgType);
			securitySP.put("MSG_FUNCTION", msgFunction);
			ServiceExecuter.execute(securitySP);

			// Ek Tanim Kontrolu yapilir.(bk. OR42 EK_TANIM GEÇERLİLİK KONTROLÜ
			// Use Case’I)
			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", addDefCode);
			addDefCodeSP.put("USER_TYPE", senderType);
			addDefCodeSP.put("MSG_TYPE", msgType);
			addDefCodeSP.put("MSG_FUNCTION", msgFunction);
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", senderMember);
			String addDefCodeOid = ServiceExecuter.execute(addDefCodeSP).getAsString("ADD_DEF_CODE_OID");

			// H022
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", isin);
			isinSP = ServiceExecuter.execute(isinSP);
			if (!isinSP.getAsString("MBR_ID_OID").equals(mbrIdOid))
				throw new KSPException(ErrorConstants.H022_errorCode, "MIC + ISIN kodu ihraçcı üye koduna ait olmalıdır.");
			String isinOid = isinSP.getAsString("ISIN_OID");

			//
			if (startSerialNo.compareTo(endSerialNo) == 1)
				throw new KSPException(ErrorConstants.F062_errorCode, "Başlangıç seri numarası, bitiş seri numarasından büyük olamaz.");

			// H051

			String currCodeOid = SecuritiesUtil.getCurrencyOid(currencyCode);

			SP denominationSP = new SP();
			denominationSP.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
			denominationSP.put("ISIN_OID", isinOid);
			denominationSP.put("SERIES", series);
			denominationSP.put("SERIES_GROUP", seriesGroup);
			denominationSP.put("KUPUR", kupur.setScale(3));
			denominationSP.put("NOMINEE_BEARER", nomBearer);
			denominationSP.put("START_SERIAL_NO", startSerialNo);
			denominationSP.put("END_SERIAL_NO", endSerialNo);
			denominationSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
			denominationSP.put("CURR_CODE_OID", currCodeOid);

			SP denominationOutSP = ServiceExecuter.execute(denominationSP);
			if (denominationOutSP.isEmpty()) {
				throw new KSPException(ErrorConstants.H051_errorCode,
						"Kıymet + Döviz kodu + Başlangıç Seri no + Bitiş seri no+Tertibi+Tertib grubu+küpür+adet+ Nevi bazında Küpür Bilgileri (DENOMINATIONS) listesinde kayıt olmalıdır.");
			}

			Query<?> query = session.createQuery("select denDestInfo from DenominationDestructInfo as denDestInfo " +
					"where denDestInfo.isinOid = :isinOid " +
					"and denDestInfo.secAddDefOid = :addDefCodeOid " +
					// "and denDestInfo.startSerialNo = :startSerialNo "+
					// "and denDestInfo.endSerialNo = :endSerialNo "+
					"and ((denDestInfo.startSerialNo <= :startSerialNo  and denDestInfo.endSerialNo >= :startSerialNo) " +
					"or (denDestInfo.startSerialNo <= :endSerialNo  and denDestInfo.endSerialNo >= :endSerialNo) " +
					"or (denDestInfo.startSerialNo >= :startSerialNo and denDestInfo.endSerialNo <= :endSerialNo) " +
					"or (denDestInfo.startSerialNo <= :startSerialNo and denDestInfo.endSerialNo >= :endSerialNo)) " +
					"and denDestInfo.series = :series " +
					"and denDestInfo.seriesGroup = :seriesGroup " +
					"and denDestInfo.kupur = :kupur " +
					"and denDestInfo.nomineeBearer = :nomineeBearer " +
					"and denDestInfo.currCodeOid = :currCodeOid " +
					"and denDestInfo.opStat = :opStat " +
					"and denDestInfo.apFlag = :apFlag ");
			query.setParameter("isinOid", isinOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("startSerialNo", startSerialNo);
			query.setParameter("endSerialNo", endSerialNo);
			query.setParameter("series", series);
			query.setParameter("seriesGroup", seriesGroup);
			query.setParameter("kupur", kupur);
			query.setParameter("nomineeBearer", nomBearer);
			query.setParameter("currCodeOid", currCodeOid);
			query.setParameter("opStat", SecuritiesConstants.DENOMINATION_DESTRUCTION_OP_STAT_ENTRY);
			query.setParameter("apFlag", SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE);

			List<?> list = query.list();

			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.TM638_errorCode,
						"Kıymet + Ek Tanım+ Döviz kodu +Başlangıç seri no+ Bitiş seri no+Tertibi+Tertib grubu+küpür+adet+ Nevi bazında Küpür İmha Bilgileri (DENOMINATIONS_DESTRUCT_INFO) listesinde GR durumunda aktif kayıt  (AP_FLAG = A)olmamalıdır.");

			for (int i = 0; i < denominationOutSP.getSize("LIST"); i++) {
				if (!denominationOutSP.getAsString("LIST", i, "DESTRUCTION_STAT").equals(SecuritiesConstants.DESTRUCTION_STAT_NO)
						|| !denominationOutSP.getAsString("LIST", i, "DEMATERIALIZATION_STAT").equals(SecuritiesConstants.DEMATERIALIZATION_STAT_NO)
						|| !denominationOutSP.getAsString("LIST", i, "PAYMENT_BAN_STAT").equals(SecuritiesConstants.PAYMENT_BAN_STAT_CANCEL))

					throw new KSPException(ErrorConstants.TM637_errorCode,
							"MIC, ISIN, Ek tanım, Döviz Kodu, Tertip, Tertip Grubu, Nevi, Küpür, Başlangıç Seri No, Bitiş Seri No sahaları bazında Küpür Bilgileri (DENOMINATIONS) listesinde İmha Durumu :”Hayır (DESTRUCTION_STAT = N) “, Kaydileşme Durumu: “Hayır (DEMATERIALIZATION_STAT= N)” ve Kıymet Durumu = “Kıymet birleşim nedeniyle iptal” (PAYMENT_BAN_STAT= I) olan kayıt olmalıdır.");
			}

			DenominationDestructInfo denDestInfo = new DenominationDestructInfo();
			denDestInfo.setIsinOid(isinOid);
			denDestInfo.setStartSerialNo(startSerialNo);
			denDestInfo.setEndSerialNo(endSerialNo);
			denDestInfo.setAmount(new BigDecimal(amount));
			denDestInfo.setKupur(kupur.setScale(3));
			denDestInfo.setCurrCodeOid(currCodeOid);
			denDestInfo.setSecAddDefOid(addDefCodeOid);
			denDestInfo.setSeries(series);
			denDestInfo.setSeriesGroup(seriesGroup);
			denDestInfo.setNomineeBearer(nomBearer);
			denDestInfo.setMsgIdOid(messageIdOid);

			denDestInfo.setMsgSeqNo(messageSeqNo);
			denDestInfo.setApFlag(SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE);
			denDestInfo.setOpStat(SecuritiesConstants.DENOMINATION_DESTRUCTION_OP_STAT_ENTRY);

			session.save(denDestInfo);
			session.flush();

			//// CSV log
			if (spin.existsKey("CSV_ROW"))
				MessageDetailUtil.createMessageDetailWithNewTrx(messageIdOid, messageSeqNo, spin.getAsString("CSV_ROW"), null);

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			if (spin.existsKey("CSV_ROW")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(messageIdOid, messageSeqNo.toString(), spin.getAsString("CSV_ROW"), e);
				SecuritiesUtil.call_NOTIFICATION(spin, messageSeqNo, new KSPException(e).getCode(), new KSPException(e).getMessage());
			}
			else
				ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
}