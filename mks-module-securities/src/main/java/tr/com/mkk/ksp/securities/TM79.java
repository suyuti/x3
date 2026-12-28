package tr.com.mkk.ksp.securities;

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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DenominationDestructInfo;

@Component(name = MksComponent.Securities)
public class TM79 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_APPROVE_DENOMINATION_DESTRUCTION)
	public SP processApprove(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		DenominationDestructInfo denDestInfo = null;

		String user_code = spin.getAsString("SENDER");
		String msgFunction = spin.getAsString("PURPOSE");
		String msgFuncOid = spin.getAsString("MSG_FUNC_OID");
		String msgType = spin.getAsString("TYPE");
		String messageIdOid = spin.getAsString("MSG_ID_OID");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String senderType = spin.getAsString("SENDER_TYPE");
		String isin = spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("SEC_ADD_DEF_CODE");
		String currencyCode = spin.getAsString("CURRENCY_CODE");
		String denDestOid = spin.getAsString("OBJID");

		SP privilage = new SP();
		privilage.put("USER_CODE", user_code);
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
			String addDefcodeoid = ServiceExecuter.execute(addDefCodeSP).getAsString("ADD_DEF_CODE_OID");

			// H022
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", isin);
			isinSP = ServiceExecuter.execute(isinSP);
			if (!isinSP.getAsString("MBR_ID_OID").equals(mbrIdOid))
				throw new KSPException(ErrorConstants.H022_errorCode, "MIC + ISIN kodu ihraçcı üye koduna ait olmalıdır.");

			denDestInfo = session.get(DenominationDestructInfo.class, denDestOid);

			if (denDestInfo == null)
				throw new KSPException("Silinmek istenen küpür imha kaydı bulunamadi.");

			if (!denDestInfo.getApFlag().equals(SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE)
					|| !denDestInfo.getOpStat().equals(SecuritiesConstants.DENOMINATION_DESTRUCTION_OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM636_errorCode,
						"Küpür İmha Bilgileri listesinde onaylanmak istenen kayıt giriş durumunda ve aktif olmalıdır.");

			String currCodeOid = SecuritiesUtil.getCurrencyOid(currencyCode);

			SP denominationSP = new SP();
			denominationSP.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
			denominationSP.put("ISIN_OID", denDestInfo.getIsinOid());
			denominationSP.put("SERIES", denDestInfo.getSeries());
			if (denDestInfo.getSeriesGroup() != null)
				denominationSP.put("SERIES_GROUP", denDestInfo.getSeriesGroup());
			else
				denominationSP.put("SERIES_GROUP", "");
			denominationSP.put("KUPUR", denDestInfo.getKupur());
			if (denDestInfo.getNomineeBearer() != null)
				denominationSP.put("NOMINEE_BEARER", denDestInfo.getNomineeBearer());
			else
				denominationSP.put("NOMINEE_BEARER", "");
			denominationSP.put("START_SERIAL_NO", denDestInfo.getStartSerialNo());
			denominationSP.put("END_SERIAL_NO", denDestInfo.getEndSerialNo());
			denominationSP.put("ADD_DEF_CODE_OID", addDefcodeoid);
			denominationSP.put("CURR_CODE_OID", currCodeOid);

			SP denominationOutSP = ServiceExecuter.execute(denominationSP);

			for (int i = 0; i < denominationOutSP.getSize("LIST"); i++) {
				if (!denominationOutSP.getAsString("LIST", i, "DESTRUCTION_STAT").equals(SecuritiesConstants.DESTRUCTION_STAT_NO)
						|| !denominationOutSP.getAsString("LIST", i, "DEMATERIALIZATION_STAT").equals(SecuritiesConstants.DEMATERIALIZATION_STAT_NO)
						|| !denominationOutSP.getAsString("LIST", i, "PAYMENT_BAN_STAT").equals(SecuritiesConstants.PAYMENT_BAN_STAT_CANCEL))

					throw new KSPException(ErrorConstants.TM637_errorCode,
							"MIC, ISIN, Ek tanım, Döviz Kodu, Tertip, Tertip Grubu, Nevi, Küpür, Başlangıç Seri No, Bitiş Seri No sahaları bazında Küpür Bilgileri (DENOMINATIONS) listesinde İmha Durumu :”Hayır (DESTRUCTION_STAT = N) “, Kaydileşme Durumu: “Hayır (DEMATERIALIZATION_STAT= N)” ve Kıymet Durumu = “Kıymet birleşim nedeniyle iptal” (PAYMENT_BAN_STAT= I) olan kayıt olmalıdır.");
			}

			SP divideDenSp = new SP();

			divideDenSp.setServiceName(MksServiceEnum.SECURITIES_UPDATE_DENOMINATION_US);

			divideDenSp.put("NOT_SET_DESTRUCTION_STAT", true);

			divideDenSp.put("ISIN_OID", denDestInfo.getIsinOid());
			divideDenSp.put("START_SERIAL_NO", denDestInfo.getStartSerialNo());
			divideDenSp.put("END_SERIAL_NO", denDestInfo.getEndSerialNo());
			divideDenSp.put("ADD_DEF_CODE_OID", addDefcodeoid);
			divideDenSp.put("CURR_CODE_OID", currCodeOid);
			divideDenSp.put("ISIN", isin);
			divideDenSp.put("ADD_DEF_CODE", addDefCode);
			divideDenSp.put("ILKSERINO", denDestInfo.getStartSerialNo().toString());
			divideDenSp.put("SONSERINO", denDestInfo.getEndSerialNo().toString());
			divideDenSp.put("SERIES", denDestInfo.getSeries());
			if (denDestInfo.getSeriesGroup() != null)
				divideDenSp.put("SERIES_GROUP", denDestInfo.getSeriesGroup());
			else
				divideDenSp.put("SERIES_GROUP", "");
			divideDenSp.put("KUPUR", denDestInfo.getKupur().toString());
			divideDenSp.put("ADET", denDestInfo.getEndSerialNo().subtract(denDestInfo.getStartSerialNo()).add(new BigDecimal(1)).toString());
			if (denDestInfo.getNomineeBearer() != null)
				divideDenSp.put("NOMINEE_BEARER", denDestInfo.getNomineeBearer());
			else
				divideDenSp.put("NOMINEE_BEARER", "");
			divideDenSp.put("IMHADURUMU", SecuritiesConstants.DESTRUCTION_STAT_YES);
			divideDenSp.put("CURR_CODE_OID", currCodeOid);
			divideDenSp.put("PARABIRIMI", currencyCode);
			divideDenSp.put("KIYMETDURUMUACIKLAMA", "KUPUR IMHA"); // log icin
																	// gerekli
																	// alan
			divideDenSp.put("ORDER_INDEX", 0);
			divideDenSp.put("SENDER", senderMember);
			divideDenSp.put("MESSAGE_OID", messageIdOid);
			divideDenSp.put("MSG_FUNCTION_OID", msgFuncOid);
			divideDenSp.put("DENO_DESTRUCT_INFO", "TRUE");

			ServiceExecuter.execute(divideDenSp);

			denDestInfo.setApFlag(SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_PASSIVE);
			session.update(denDestInfo);

			DenominationDestructInfo newDenDestructInfo = new DenominationDestructInfo();

			newDenDestructInfo.setAmount(denDestInfo.getAmount());
			newDenDestructInfo.setApFlag(SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE);
			newDenDestructInfo.setCurrCodeOid(denDestInfo.getCurrCodeOid());
			newDenDestructInfo.setStartSerialNo(denDestInfo.getStartSerialNo());
			newDenDestructInfo.setEndSerialNo(denDestInfo.getEndSerialNo());
			newDenDestructInfo.setIsinOid(denDestInfo.getIsinOid());
			newDenDestructInfo.setKupur(denDestInfo.getKupur());
			newDenDestructInfo.setMsgIdOid(messageIdOid);
			newDenDestructInfo.setMsgSeqNo(denDestInfo.getMsgSeqNo());
			newDenDestructInfo.setNomineeBearer(denDestInfo.getNomineeBearer());
			newDenDestructInfo.setOpStat(SecuritiesConstants.DENOMINATION_DESTRUCTION_OP_STAT_APPROVE);
			newDenDestructInfo.setSecAddDefOid(denDestInfo.getSecAddDefOid());
			newDenDestructInfo.setSeries(denDestInfo.getSeries());
			newDenDestructInfo.setSeriesGroup(denDestInfo.getSeriesGroup());

			session.save(newDenDestructInfo);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_CANCEL_DENOMINATION_DESTRUCTION)
	public SP processCancel(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		DenominationDestructInfo denDestInfo = null;

		String user_code = spin.getAsString("SENDER");
		String msgFunction = spin.getAsString("PURPOSE");
		String msgType = spin.getAsString("TYPE");
		String messageIdOid = spin.getAsString("MSG_ID_OID");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String senderType = spin.getAsString("SENDER_TYPE");
		String isin = spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("SEC_ADD_DEF_CODE");
		String denDestOid = spin.getAsString("OBJID");

		SP privilage = new SP();
		privilage.put("USER_CODE", user_code);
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
			ServiceExecuter.execute(addDefCodeSP).getAsString("ADD_DEF_CODE_OID");

			// H022
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN", isin);
			isinSP = ServiceExecuter.execute(isinSP);
			if (!isinSP.getAsString("MBR_ID_OID").equals(mbrIdOid))
				throw new KSPException(ErrorConstants.H022_errorCode, "MIC + ISIN kodu ihraçcı üye koduna ait olmalıdır.");

			denDestInfo = session.get(DenominationDestructInfo.class, denDestOid);

			if (denDestInfo == null)
				throw new KSPException("Silinmek istenen küpür imha kaydı bulunamadi.");

			if (!denDestInfo.getApFlag().equals(SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE)
					|| !denDestInfo.getOpStat().equals(SecuritiesConstants.DENOMINATION_DESTRUCTION_OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM636_errorCode,
						"Küpür İmha Bilgileri listesinde onaylanmak istenen kayıt giriş durumunda ve aktif olmalıdır.");

			denDestInfo.setApFlag(SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_PASSIVE);
			session.update(denDestInfo);

			DenominationDestructInfo newDenDestructInfo = new DenominationDestructInfo();

			newDenDestructInfo.setAmount(denDestInfo.getAmount());
			newDenDestructInfo.setApFlag(SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE);
			newDenDestructInfo.setCurrCodeOid(denDestInfo.getCurrCodeOid());
			newDenDestructInfo.setStartSerialNo(denDestInfo.getStartSerialNo());
			newDenDestructInfo.setEndSerialNo(denDestInfo.getEndSerialNo());
			newDenDestructInfo.setIsinOid(denDestInfo.getIsinOid());
			newDenDestructInfo.setKupur(denDestInfo.getKupur());
			newDenDestructInfo.setMsgIdOid(messageIdOid);
			newDenDestructInfo.setMsgSeqNo(denDestInfo.getMsgSeqNo());
			newDenDestructInfo.setNomineeBearer(denDestInfo.getNomineeBearer());
			newDenDestructInfo.setOpStat(SecuritiesConstants.DENOMINATION_DESTRUCTION_OP_STAT_CANCEL);
			newDenDestructInfo.setSecAddDefOid(denDestInfo.getSecAddDefOid());
			newDenDestructInfo.setSeries(denDestInfo.getSeries());
			newDenDestructInfo.setSeriesGroup(denDestInfo.getSeriesGroup());

			session.save(newDenDestructInfo);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}