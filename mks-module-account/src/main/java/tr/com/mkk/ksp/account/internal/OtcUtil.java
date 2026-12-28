package tr.com.mkk.ksp.account.internal;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.BorclanmaOtcIslem;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class OtcUtil {

	private static final Map<String, Integer> identityCodeLengthMap;
	static {
		identityCodeLengthMap = new HashMap<>();
		identityCodeLengthMap.put("MKK", 8);
		identityCodeLengthMap.put("LEI", 20);
		identityCodeLengthMap.put("VKN", 10);
		identityCodeLengthMap.put("YKN", 11);
		identityCodeLengthMap.put("CLC", 16);
		identityCodeLengthMap.put("TCKN", 11);
	}

	public static SP processCSV(SP spIn, String packageSizeParamKey, MksServiceEnum mksServiceName) throws KSPException {
		CsvReader csvReader = null;
		try {
			// Parse CSV for processing
			csvReader = CsvReader.parse(spIn.getAsString("CSV"));

			SP optionalSP = new SP();
			optionalSP.putAll(spIn, new String[] { KSPConstants.MESSAGE_PARAM_MESSAGE_OID, KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE });
			optionalSP.put("SENDER_MEMBER_TITLE", new MemberModel().findByMbrId(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE)).getTitle());

			String processType;
			List<SP> orderList = new ArrayList<>();
			while (csvReader.readRecord()) {
				processType = csvReader.get(OtcConstants.PROCESS_TYPE_ORDER_NO);

				orderList.add(generateOrderSP(csvReader, processType));
			}

			// Create ProcessPackages
			if (!orderList.isEmpty()) {
				int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(packageSizeParamKey, OtcConstants.DEFAULT_PACKAGE_SIZE));
				String msgFunctionOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				PackageUtil.doPackaging(orderList, packageSize, optionalSP, msgFunctionOid, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE, mksServiceName, true);
			}

			AccountUtil.makeNotification(spIn, "1", null, false);
		}
		catch (Exception e) {
			AccountUtil.makeNotification(spIn, "1", e, true);
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csvReader != null)
				csvReader.close();
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP processPackage(SP spIn, String processName, MksServiceEnum mksServiceName) throws KSPException {
		SP spOut = new SP();
		try {
			List<SP> packageListSP;
			String packageID = spIn.getAsString("PROCESS_PACKAGE_OID");
			String messageOID = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String senderMember = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);
			String senderMemberTitle = spIn.getAsString("SENDER_MEMBER_TITLE");
			String logPrefix = processName + " >> packageProcess >> MessageOID: " + messageOID + " PackageId: " + packageID + " >> ";

			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageID);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "paket verisi alinamadi !!", e);
				spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return spOut;
			}

			MkkLogger.log(MkkLevel.WARN, logPrefix + "kayıtlar işlenmeye başladı.");

			String orderIndex;
			SP executeSP = new SP();
			executeSP.setServiceName(mksServiceName);
			for (SP packageSP : packageListSP) {
				orderIndex = packageSP.getAsString("ORDER_INDEX");
				try {
					executeSP.putAll(packageSP);
					executeSP.put("MESAJ_OID", messageOID);
					executeSP.put("SENDER_MEMBER", senderMember);
					executeSP.put("SENDER_MEMBER_TITLE", senderMemberTitle);
					ServiceExecuter.executeInNewTx(executeSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + orderIndex + ". kayıt hata almıştır. Hata : " + e.getMessage());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static SP generateOrderSP(CsvReader csvReader, String processType) throws KSPException {
		SP orderSP = new SP();

		try {
			// Common parameters
			orderSP.put("CSV_ROW", csvReader.getRawRecord());
			orderSP.put("PROCESS_TYPE", processType);
			orderSP.put("ORDER_INDEX", csvReader.get(0));
			orderSP.put("BILDIREN_UYE", csvReader.get(1));
			orderSP.put("RAPORLAMA_TARIHI", csvReader.get(2));

			// Set the rest of the parameters if processType = New Record; otherwise, they aren't neccesary
			if (!OtcConstants.PROCESS_TYPE_DELETE.equals(processType)) {
				orderSP.put("MK_ALAN_KIMLIK_KODU_TURU", csvReader.get(3));
				orderSP.put("MK_ALAN_KIMLIK_KODU", csvReader.get(4));
				orderSP.put("MK_ALAN_UNVAN_AD", csvReader.get(5));
				orderSP.put("MK_ALAN_ULKE_KODU", csvReader.get(6));
				orderSP.put("MK_ALAN_NF_KIMLIK_KODU_TURU", csvReader.get(7));
				orderSP.put("MK_ALAN_NF_KIMLIK_KODU", csvReader.get(8));
				orderSP.put("MK_ALAN_NF_UNVAN_AD", csvReader.get(9));
				orderSP.put("MK_ALAN_NF_ULKE_KODU", csvReader.get(10));
				orderSP.put("MK_SATAN_KIMLIK_KODU_TURU", csvReader.get(11));
				orderSP.put("MK_SATAN_KIMLIK_KODU", csvReader.get(12));
				orderSP.put("MK_SATAN_UNVAN_AD", csvReader.get(13));
				orderSP.put("MK_SATAN_ULKE_KODU", csvReader.get(14));
				orderSP.put("MK_SATAN_NF_KIMLIK_KODU_TURU", csvReader.get(15));
				orderSP.put("MK_SATAN_NF_KIMLIK_KODU", csvReader.get(16));
				orderSP.put("MK_SATAN_NF_UNVAN_AD", csvReader.get(17));
				orderSP.put("MK_SATAN_NF_ULKE_KODU", csvReader.get(18));
				orderSP.put("MK_IHRAC_TUR_KODU", csvReader.get(19));
				orderSP.put("MK_ISIN_KODU", csvReader.get(20));
				orderSP.put("MK_IHRACCI_KIMLIK_KODU_TURU", csvReader.get(21));
				orderSP.put("MK_IHRACCI_KIMLIK_KODU", csvReader.get(22));
				orderSP.put("MK_IHRACCI_UNVANI", csvReader.get(23));
				orderSP.put("MK_MK_ITFA_TARIHI", csvReader.get(24));
				orderSP.put("MK_KIYMET_CINSI", csvReader.get(25));
				orderSP.put("KUPON_FAIZ_ORANI", csvReader.get(26));
				orderSP.put("SABIT_KUPONLU_REFERANS_FAIZ", csvReader.get(27));
				orderSP.put("DEGISKEN_KUPONLU_REFERANS_FAIZ", csvReader.get(28));
				orderSP.put("DEGISKEN_KUPONLU_EK_FAIZ_ORANI", csvReader.get(29));
				orderSP.put("KUPON_ODEME_SIKLIGI", csvReader.get(30));
				orderSP.put("MK_OPSIYON_KOSULU", csvReader.get(31));
				orderSP.put("MK_OPSIYON_TIPI", csvReader.get(32));
				orderSP.put("PARA_BIRIMI_KODU", csvReader.get(33));
				orderSP.put("ENDEKS", csvReader.get(34));
				orderSP.put("ISLEM_TARIHI", csvReader.get(35));
				orderSP.put("ISLEM_SAATI", csvReader.get(36));
				orderSP.put("ISLEM_VALOR_TARIHI", csvReader.get(37));
				orderSP.put("ISLEM_VADE_TARIHI", csvReader.get(38));
				orderSP.put("ISLEM_NOMINAL_DEGERI", csvReader.get(39));
				orderSP.put("ISLEM_NOMINAL_DEGERI_PARA_BRM", csvReader.get(40));
				orderSP.put("ISLEM_NOMINAL_DEGERI_TL", csvReader.get(41));
				orderSP.put("ISLEM_PIYASA_DEGERI", csvReader.get(42));
				orderSP.put("ISLEM_PIYASA_DEGERI_PARA_BRM", csvReader.get(43));
				orderSP.put("ISLEM_PIYASA_DEGERI_TL", csvReader.get(44));
				orderSP.put("BILANCO_ICI_DISI", csvReader.get(45));
				orderSP.put("ISLEM_PLATFORMU", csvReader.get(46));
				orderSP.put("ISLEM_PLATFORM_KODU", csvReader.get(47));
				orderSP.put("ISLEM_AMACI", csvReader.get(48));
				orderSP.put("REESKONT_FAIZ_ORANI", csvReader.get(49));
				orderSP.put("ISLEM_SONUCU_SAKLAMA_KURULUSU", csvReader.get(50));
				orderSP.put("MK_NIHAI_SAKLAMA_KURULUSU", csvReader.get(51));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return orderSP;
	}

	public static void checkIdentityCode(String identityCodeType, String identityCode, String errorCode) throws KSPException {
		if (identityCodeLengthMap.containsKey(identityCodeType) && identityCodeLengthMap.get(identityCodeType).intValue() != identityCode.length()) {
			String identityCodeLength = String.valueOf(identityCodeLengthMap.get(identityCodeType));
			throw new KSPException(errorCode,
			        "Kimlik Kodu Türü " + identityCodeType + " ise " + identityCodeLength + " karakter olmalıdır",
			        new String[] { identityCodeType, identityCodeLength });
		}
		else if ("BIC".equals(identityCodeType) && !(identityCode.length() == 8 || identityCode.length() == 11)) {
			throw new KSPException(errorCode,
			        "Kimlik Kodu Türü BIC ise 8 veya 11 karakter olmalıdır",
			        new String[] { identityCodeType, "8 veya 11" });
		}
	}

	public static void createBorclanmaOtcIslem(SP spIn) throws KSPException {
		try {
			long siraNo = spIn.get("ORDER_INDEX").toLong();
			String bildirenUye = spIn.getAsString("BILDIREN_UYE");
			Date raporlamaTarihi = MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("RAPORLAMA_TARIHI"));

			List<BorclanmaOtcIslem> islemList = getBorclanmaOtcIslem(bildirenUye, raporlamaTarihi, siraNo);
			if (islemList != null && islemList.size() > 0)
				throw new KSPException(ErrorConstants.VD107_errorCode, "Ekleme işleminde Raporlama Tarihi(BILDIRIM_TARIHI) +Bildiren üye+referans numarası bazında mevcut kayıt olmamalıdır.");

			BorclanmaOtcIslem borclanmaOtcIslem = new BorclanmaOtcIslem();
			borclanmaOtcIslem.setBildirenUye(bildirenUye);
			borclanmaOtcIslem.setSiraNo(siraNo);
			borclanmaOtcIslem.setRaporlamaTarihi(raporlamaTarihi);
			borclanmaOtcIslem.setMesajOid(spIn.getAsString("MESAJ_OID"));
			borclanmaOtcIslem.setIslemAmaci(spIn.getAsString("ISLEM_AMACI"));
			borclanmaOtcIslem.setIslemSaati(spIn.getAsString("ISLEM_SAATI"));
			borclanmaOtcIslem.setIslemPlatformu(spIn.getAsString("ISLEM_PLATFORMU"));
			borclanmaOtcIslem.setIslemPlatformKodu(spIn.getAsString("ISLEM_PLATFORM_KODU"));
			borclanmaOtcIslem.setIslemPiyasaDegeriParaBirimi(spIn.getAsString("ISLEM_PIYASA_DEGERI_PARA_BRM"));
			borclanmaOtcIslem.setIslemNominalDegeriParaBirimi(spIn.getAsString("ISLEM_NOMINAL_DEGERI_PARA_BRM"));
			borclanmaOtcIslem.setMkAlanKimlikKoduTuru(spIn.getAsString("MK_ALAN_KIMLIK_KODU_TURU"));
			borclanmaOtcIslem.setMkAlanKimlikKodu(spIn.getAsString("MK_ALAN_KIMLIK_KODU"));
			borclanmaOtcIslem.setMkAlanUnvanAd(spIn.getAsString("MK_ALAN_UNVAN_AD"));
			borclanmaOtcIslem.setMkAlanUlkeKodu(spIn.getAsString("MK_ALAN_ULKE_KODU"));
			borclanmaOtcIslem.setMkAlanNfKimlikKoduTuru(spIn.getAsString("MK_ALAN_NF_KIMLIK_KODU_TURU"));
			borclanmaOtcIslem.setMkAlanNfKimlikKodu(spIn.getAsString("MK_ALAN_NF_KIMLIK_KODU"));
			borclanmaOtcIslem.setMkAlanNfUnvanAd(spIn.getAsString("MK_ALAN_NF_UNVAN_AD"));
			borclanmaOtcIslem.setMkAlanNfUlkeKodu(spIn.getAsString("MK_ALAN_NF_ULKE_KODU"));
			borclanmaOtcIslem.setMkSatanKimlikKoduTuru(spIn.getAsString("MK_SATAN_KIMLIK_KODU_TURU"));
			borclanmaOtcIslem.setMkSatanKimlikKodu(spIn.getAsString("MK_SATAN_KIMLIK_KODU"));
			borclanmaOtcIslem.setMkSatanUnvanAd(spIn.getAsString("MK_SATAN_UNVAN_AD"));
			borclanmaOtcIslem.setMkSatanUlkeKodu(spIn.getAsString("MK_SATAN_ULKE_KODU"));
			borclanmaOtcIslem.setMkSatanNfKimlikKoduTuru(spIn.getAsString("MK_SATAN_NF_KIMLIK_KODU_TURU"));
			borclanmaOtcIslem.setMkSatanNfKimlikKodu(spIn.getAsString("MK_SATAN_NF_KIMLIK_KODU"));
			borclanmaOtcIslem.setMkSatanNfUnvanAd(spIn.getAsString("MK_SATAN_NF_UNVAN_AD"));
			borclanmaOtcIslem.setMkSatanNfUlkeKodu(spIn.getAsString("MK_SATAN_NF_ULKE_KODU"));
			borclanmaOtcIslem.setMkIhracTurKodu(spIn.getAsString("MK_IHRAC_TUR_KODU"));
			borclanmaOtcIslem.setMkIsinKodu(spIn.getAsString("MK_ISIN_KODU"));
			borclanmaOtcIslem.setEndeks(spIn.getAsString("ENDEKS"));
			borclanmaOtcIslem.setParaBirimiKodu(spIn.getAsString("PARA_BIRIMI_KODU"));
			borclanmaOtcIslem.setBilancoIciDisi(spIn.getAsString("BILANCO_ICI_DISI"));
			borclanmaOtcIslem.setMkIhracciKimlikKoduTuru(spIn.getAsString("MK_IHRACCI_KIMLIK_KODU_TURU"));
			borclanmaOtcIslem.setMkIhracciKimlikKodu(spIn.getAsString("MK_IHRACCI_KIMLIK_KODU"));
			borclanmaOtcIslem.setMkIhracciUnvani(spIn.getAsString("MK_IHRACCI_UNVANI"));
			borclanmaOtcIslem.setMkKiymetCinsi(spIn.getAsString("MK_KIYMET_CINSI"));
			borclanmaOtcIslem.setMkOpsiyonKosulu(spIn.getAsString("MK_OPSIYON_KOSULU"));
			borclanmaOtcIslem.setMkOpsiyonTipi(spIn.getAsString("MK_OPSIYON_TIPI"));
			borclanmaOtcIslem.setIslemSonucuSaklamaKurulusu(spIn.getAsString("ISLEM_SONUCU_SAKLAMA_KURULUSU"));
			borclanmaOtcIslem.setMkNihaiSaklamaKurulusu(spIn.getAsString("MK_NIHAI_SAKLAMA_KURULUSU"));
			borclanmaOtcIslem.setSabitKuponluReferansFaiz(spIn.getAsString("SABIT_KUPONLU_REFERANS_FAIZ"));
			borclanmaOtcIslem.setDegiskenKuponluReferansFaiz(spIn.getAsString("DEGISKEN_KUPONLU_REFERANS_FAIZ"));

			// Date fields...
			if (spIn.existsAndNotBlank("MK_MK_ITFA_TARIHI"))
				borclanmaOtcIslem.setMkItfaTarihi(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("MK_MK_ITFA_TARIHI")));

			if (spIn.existsAndNotBlank("ISLEM_TARIHI"))
				borclanmaOtcIslem.setIslemTarihi(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("ISLEM_TARIHI")));

			if (spIn.existsAndNotBlank("ISLEM_VALOR_TARIHI"))
				borclanmaOtcIslem.setIslemValorTarihi(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("ISLEM_VALOR_TARIHI")));

			if (spIn.existsAndNotBlank("ISLEM_VADE_TARIHI"))
				borclanmaOtcIslem.setIslemVadeTarihi(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("ISLEM_VADE_TARIHI")));

			// Bigdecimal fields...
			if (spIn.existsAndNotBlank("ISLEM_PIYASA_DEGERI"))
				borclanmaOtcIslem.setIslemPiyasaDegeri(spIn.get("ISLEM_PIYASA_DEGERI").toBigDecimal());

			if (spIn.existsAndNotBlank("ISLEM_PIYASA_DEGERI_TL"))
				borclanmaOtcIslem.setIslemPiyasaDegeriTL(spIn.get("ISLEM_PIYASA_DEGERI_TL").toBigDecimal());

			if (spIn.existsAndNotBlank("ISLEM_NOMINAL_DEGERI"))
				borclanmaOtcIslem.setIslemNominalDegeri(spIn.get("ISLEM_NOMINAL_DEGERI").toBigDecimal());

			if (spIn.existsAndNotBlank("ISLEM_NOMINAL_DEGERI_TL"))
				borclanmaOtcIslem.setIslemNominalDegeriTL(spIn.get("ISLEM_NOMINAL_DEGERI_TL").toBigDecimal());

			if (spIn.existsAndNotBlank("KUPON_FAIZ_ORANI"))
				borclanmaOtcIslem.setKuponFaizOrani(spIn.get("KUPON_FAIZ_ORANI").toBigDecimal());

			if (spIn.existsAndNotBlank("REESKONT_FAIZ_ORANI"))
				borclanmaOtcIslem.setReeskontFaizOrani(spIn.get("REESKONT_FAIZ_ORANI").toBigDecimal());

			if (spIn.existsAndNotBlank("DEGISKEN_KUPONLU_EK_FAIZ_ORANI"))
				borclanmaOtcIslem.setDegiskenKuponluEkFaizOrani(spIn.get("DEGISKEN_KUPONLU_EK_FAIZ_ORANI").toBigDecimal());

			// Int fields
			if (spIn.existsAndNotBlank("KUPON_ODEME_SIKLIGI"))
				borclanmaOtcIslem.setKuponOdemeYogunlugu(spIn.get("KUPON_ODEME_SIKLIGI").toInteger());

			Session session = HibernateUtil.getSession();
			session.save(borclanmaOtcIslem);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void deleteBorclanmaOtcIslem(SP spIn) throws KSPException {
		try {
			String mesajOid = spIn.getAsString("MESAJ_OID");
			long siraNo = spIn.get("ORDER_INDEX").toLong();
			String bildirenUye = spIn.getAsString("BILDIREN_UYE");
			Date raporlamaTarihi = MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("RAPORLAMA_TARIHI"));

			List<BorclanmaOtcIslem> islemList = getBorclanmaOtcIslem(bildirenUye, raporlamaTarihi, siraNo);
			if (islemList == null || islemList.size() == 0)
				throw new KSPException(ErrorConstants.VD108_errorCode, "Silme işleminde Raporlama Tarihi(BILDIRIM_TARIHI) +Bildiren üye+referans numarası bazında mevcut kayıt olmalıdır.");

			Session session = HibernateUtil.getSession();
			for (BorclanmaOtcIslem borclanmaOtcIslem : islemList) {
				borclanmaOtcIslem.setRecordStatus(KSPConstants.STATUS_DELETED);
				borclanmaOtcIslem.setSilenMesajOid(mesajOid);
				session.update(borclanmaOtcIslem);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public static List<BorclanmaOtcIslem> getBorclanmaOtcIslem(String bildirenUye, Date raporlamaTarihi, long siraNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<BorclanmaOtcIslem> query = session.createQuery("select boi from BorclanmaOtcIslem boi where bildirenUye = :bildirenUye and raporlamaTarihi = :raporlamaTarihi and siraNo = :siraNo");
			query.setParameter("bildirenUye", bildirenUye);
			query.setParameter("raporlamaTarihi", raporlamaTarihi);
			query.setParameter("siraNo", siraNo);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}
