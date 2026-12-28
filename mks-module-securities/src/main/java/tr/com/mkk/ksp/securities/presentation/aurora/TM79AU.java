package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.DenominationDestructInfo;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TM79AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM79_LIST_DEN_DEST_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM79_LIST_DEN_DEST_INFO)
 public static CSBag listDenDestInfo(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		Iterator it = null;

		inBag.put("LIST", "LIST"); // validationda kullanilacak

		validateBag(inBag);

		String isin = inBag.get("ISIN").toString();

		try {
			session = HibernateUtil.getSession();
			String queryStr = "select denDest, addDef.addDefCode, currency.currencyCode " +
					"from DenominationDestructInfo as denDest, Currency currency, SecAdditionalDef addDef, " +
					"Isin isin, Message message " +
					"where denDest.secAddDefOid = addDef.objid " +
					"and denDest.currCodeOid = currency.objid " +
					"and isin.isin = :isin " +
					"and denDest.isinOid = isin.objid " +
					"and denDest.apFlag = :apFlag " +
					"and denDest.opStat = :opStat " +
					"and denDest.msgIdOid = message.objid " +
					"order by message.messageId, denDest.msgSeqNo ";

			Query<?> query = session.createQuery(queryStr);

			query.setParameter("isin", isin);
			query.setParameter("apFlag", SecuritiesConstants.DENOMINATION_DESTRUCTION_AP_FLAG_ACTIVE);
			query.setParameter("opStat", SecuritiesConstants.DENOMINATION_DESTRUCTION_OP_STAT_ENTRY);

			it = query.iterate();

			int index = 0;
			while (it.hasNext()) {
				Object row[] = (Object[]) it.next();
				DenominationDestructInfo denDest = (DenominationDestructInfo) row[0];
				outBag.put("TABLE", index, "OBJID", denDest.getObjid());
				outBag.put("TABLE", index, "SERIES", denDest.getSeries());
				outBag.put("TABLE", index, "SERIES_GROUP", denDest.getSeriesGroup());
				outBag.put("TABLE", index, "NOMINEE_BEARER", denDest.getNomineeBearer());
				outBag.put("TABLE", index, "KUPUR", denDest.getKupur().toString());
				outBag.put("TABLE", index, "START_SERIAL_NO", denDest.getStartSerialNo().toString());
				outBag.put("TABLE", index, "END_SERIAL_NO", denDest.getEndSerialNo().toString());
				outBag.put("TABLE", index, "AMOUNT", denDest.getEndSerialNo().subtract(denDest.getStartSerialNo()).add(new BigDecimal(1)).toString());
				if (row[2].toString().equals(KSPConstants.CURR_CODE_TRY))
					outBag.put("TABLE", index, "NOMINAL", denDest.getEndSerialNo().subtract(denDest.getStartSerialNo()).add(new BigDecimal(1))
							.multiply(denDest.getKupur()).toString());
				else if (row[2].toString().equals(KSPConstants.CURR_CODE_TRL))
					outBag.put("TABLE", index, "NOMINAL",
							denDest.getEndSerialNo().subtract(denDest.getStartSerialNo()).add(new BigDecimal(1)).multiply(denDest.getKupur())
									.divide(new BigDecimal("1000000"), 6, BigDecimal.ROUND_HALF_UP).toString());
				outBag.put("TABLE", index, "SEC_ADD_DEF_CODE", row[1].toString());
				outBag.put("TABLE", index, "CURRENCY_CODE", row[2].toString());

				index++;
				HibernateUtil.evict(denDest);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM79_APPROVE_DEN_DEST_INFO)
 public static CSBag approveDenDestInfo(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP demDestSp = new SP();
		String errorMessage = "";

		validateBag(inBag);

		try {

			String purpose = SecuritiesConstants.PURPOSE_APPROVE_DENOMINATION_DESTRUCTION;
			SP messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			StringBuilder sb = new StringBuilder("");
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECKED").toString().equals("1")) {
					demDestSp.setServiceName(MksServiceEnum.SECURITIES_APPROVE_DENOMINATION_DESTRUCTION);
					demDestSp.put("ISIN", inBag.get("ISIN").toString());
					demDestSp.put("SEC_ADD_DEF_CODE", inBag.get("TABLE", i, "SEC_ADD_DEF_CODE").toString());
					demDestSp.put("CURRENCY_CODE", inBag.get("TABLE", i, "CURRENCY_CODE").toString());
					demDestSp.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
					demDestSp.put("TYPE", KSPConstants.KIYMET_TANIMLAMA);
					demDestSp.put("SENDER", messageSP.getAsString("SENDER"));
					demDestSp.put("SENDER_MEMBER", messageSP.getAsString("SENDER_MEMBER"));
					demDestSp.put("SENDER_TYPE", messageSP.getAsString("SENDER_TYPE"));
					demDestSp.put("PURPOSE", purpose);
					demDestSp.put("MSG_ID_OID", messageSP.getAsString("MESSAGE_OID"));
					demDestSp.put("MSG_FUNC_OID", messageSP.getAsString("MSG_FUNCTION_OID"));

					try {
						ServiceExecuter.executeInNewTx(demDestSp);
					}
					catch (KSPException e) {
						sb.append("Emir Sıra No : " + (i + 1) + ", Alınan Hata : " + e.getMessage() + "\n");
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
				}
			}
			errorMessage = sb.toString();
			if (errorMessage.equals("")) {
				createScreenMessage(outBag, "Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");

			}
			else {
				createScreenMessage(outBag, "Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\n" +
						"Hatalar Mesajları :\n" + errorMessage);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM79_CANCEL_DEN_DEST_INFO)
 public static CSBag cancelDenDestInfo(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP demDestSp = new SP();
		String errorMessage = "";

		validateBag(inBag);

		try {

			String purpose = SecuritiesConstants.PURPOSE_CANCEL_DENOMINATION_DESTRUCTION;
			SP messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);

			StringBuilder sb = new StringBuilder("");
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECKED").toString().equals("1")) {
					demDestSp.setServiceName(MksServiceEnum.SECURITIES_CANCEL_DENOMINATION_DESTRUCTION);
					demDestSp.put("ISIN", inBag.get("ISIN").toString());
					demDestSp.put("SEC_ADD_DEF_CODE", inBag.get("TABLE", i, "SEC_ADD_DEF_CODE").toString());
					demDestSp.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
					demDestSp.put("TYPE", KSPConstants.KIYMET_TANIMLAMA);
					demDestSp.put("SENDER", messageSP.getAsString("SENDER"));
					demDestSp.put("SENDER_MEMBER", messageSP.getAsString("SENDER_MEMBER"));
					demDestSp.put("SENDER_TYPE", messageSP.getAsString("SENDER_TYPE"));
					demDestSp.put("PURPOSE", purpose);
					demDestSp.put("MSG_ID_OID", messageSP.getAsString("MESSAGE_OID"));

					try {
						ServiceExecuter.executeInNewTx(demDestSp);
					}
					catch (KSPException e) {
						sb.append("Emir Sıra No : " + (i + 1) + ", Alınan Hata : " + e.getMessage() + "\n");
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
				}
			}

			errorMessage = sb.toString();
			if (errorMessage.equals("")) {
				createScreenMessage(outBag, "Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\n" +
						"Hatalar Mesajları :\n" + errorMessage);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static CSBag validateBag(CSBag inBag) throws CSException {

		boolean anyChecked = false;

		if (inBag.existsBagKey("LIST")) {
			if (inBag.existsBagKey("ISIN") && inBag.get("ISIN").toString().equals(""))
				ExceptionHandler.throwCSException("ISIN Bilgisi Dolu Olmalıdır");

			return new CSBag();
		}

		for (int i = 0; i < inBag.getSize("TABLE"); i++)
			if (inBag.get("TABLE", i, "CHECKED").toString().equals("1")) {
				anyChecked = true;
				break;
			}

		if (!anyChecked)
			ExceptionHandler.throwCSException("Tabloda Seçili Satır Olmalıdır.");

		return new CSBag();
	}

}
