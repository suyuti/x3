package tr.com.mkk.ksp.rightusing;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;

public class HK28CsvValidator extends PreCsvValidator {

	private static final int HK28_HEADER_PARAMETER_COUNT = 4;

	public void validateCSV(SP csvSP) throws KSPException {
		/** Gelen CSV parse ediliyor */
		String csvHeaderString = csvSP.getAsString("CSV_HEADER_ROWS");
		String csvString = csvSP.getAsString("CSV");
		int newCsvRowNum = StringUtils.countMatches(csvString, KSPConstants.CSV_LINE_SEPARATOR) + 1;
		CsvReader header = CsvReader.parse(csvHeaderString);

		/**
		 * İşlem tipi dosya bazında tek olmalıdır kontrolu için, sütundan ilk
		 * gelen data hashset'e atılıyor.
		 */
		Query<?> query = null;
		Session session = null;
		List list = null;
		try {
			header.readRecord();
			String mbrId = header.get(0);
			String mic = header.get(1);
			String isin = header.get(2);
			if (header.getValues().length != HK28_HEADER_PARAMETER_COUNT)
				throw new KSPException(ErrorConstants.X002_errorCode, "Başlık " + HK28_HEADER_PARAMETER_COUNT + " parametreden oluşmalıdır");

			int csvOrderCount = 0;
			try {
				csvOrderCount = Integer.parseInt(header.get(3));
			}
			catch (NumberFormatException nfe) {
				throw new KSPException(ErrorConstants.X002_errorCode, "Emir sayısı parametresi nümerik olmalıdır.");
			}
			if (newCsvRowNum != csvOrderCount)
				throw new KSPException(ErrorConstants.HK28_errorCode, "CSV baslık satırında belirtilen adet kadar detay satırı girilmiş olmalıdır");

			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_USER_CODE_BY_MSG);
			userSP.put("MESSAGE_ID_OID", csvSP.getAsString("MESSAGE_OID"));
			userSP = ServiceExecuter.execute(userSP);

			/** İşlem yapılan üyede yetki kontrolü yapılıyor */
			if (!RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userSP.getAsString("USER_CODE"), mbrId, KSPConstants.HAK_KULLANIM,
					RightUsingConstants.PURPOSE_HK28_NEW_CSV)
					.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode,
						"Mesajı gönderenin ilgili kurumda yetkisi yok");
			}

			/**
			 * Üye Kontrolü yapılır.
			 */
			SP spSendParams = new SP();
			spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spSendParams.put("MSG_FUNCTION", RightUsingConstants.PURPOSE_HK28_NEW_CSV);
			spSendParams.put("MIC_CODE", mic);
			spSendParams.put("MEMBER_ID", mbrId);
			spSendParams.put("USER_TYPE", csvSP.getAsString("SENDER_TYPE"));
			spSendParams.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			spSendParams.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			ServiceExecuter.execute(spSendParams);

			/**
			 * ISIN-MIC kontrolü yapılır.
			 */
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", isin);
			securitySP.put("MIC", mic);
			securitySP.put("USER_TYPE", csvSP.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			securitySP.put("MSG_FUNCTION", RightUsingConstants.PURPOSE_HK28_NEW_CSV);
			ServiceExecuter.execute(securitySP);

			/**
			 * ISIN-MIC'e ait hak kullanım süresi dolmamış kayıt olmalıdır.
			 */
			session = HibernateUtil.getSession();

			StringBuilder hqlBuffer = new StringBuilder("select ruInfo.refNo ")
					.append("from RightUsingInfo ruInfo, RuInfoWithPrice ruWp ")
					.append("where ruInfo.objid = ruWp.ruRefOid ")
					.append("and ruInfo.opStat in (:opStat) ")
					.append("and ruWp.ruRuchanIsinMicOid=:isinMicOid ")
					.append("and (to_char(ruWp.ruLastDate, 'yyyymmdd') >=:today ")
					.append("	or (to_char(ruWp.ruLastDate, 'yyyymmdd') =:today and ruWp.ruLastTime>=:now)) ")
					.append("order by ruWp.ruLastDate desc");
			query = session.createQuery(hqlBuffer.toString());
			query.setParameter("isinMicOid", RightUsingUtil.getIsinMicOid(isin, mic));
			query.setParameterList("opStat",
					new String[] { RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI, RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI });
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("now", new MKKDateTime(false).toTimeString());

			list = query.list();
			if (list.size() < 1)
				throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Referans numarası sistemde tanımlı olmalıdır");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			header.close();
		}

	}
}
