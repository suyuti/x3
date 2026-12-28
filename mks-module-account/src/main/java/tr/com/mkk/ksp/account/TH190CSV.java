package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.StatelessSession;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.EvedoIslem;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH190CSV {

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH190_CSV)
	public SP processOrder_CSV(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = "";
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP;
			String senderMember = spin.getAsString("SENDER_MEMBER");
			String msgIdOid = spin.getAsString("MESSAGE_OID");

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH190_PACKAGE_SIZE", "50").getKeyValue());

			String bildirimTarihi = MKKDateTimeUtil.formatAsDateDash();

			List<SP> packagedList = new ArrayList<SP>();
			int index = 0;

			while (csv.readRecord()) {
				orderSP = new SP();
				csvRow = csv.getRawRecord();
				orderSP.put("ORDER_INDEX", csv.get(0));
				orderSP.put("MUSTERININ_KIMLIK_KODU_TURU", csv.get(1));
				orderSP.put("MUSTERININ_KIMLIK_KODU", csv.get(2));
				orderSP.put("MUSTERI_ADI", csv.get(3));
				orderSP.put("SEKTOR_VE_OFF_SHORE_KODU", csv.get(4));
				orderSP.put("ISLEM_TUR_KODU", csv.get(5));
				orderSP.put("ULKE_KODU", csv.get(6));
				orderSP.put("PARA_KODU", csv.get(7));
				orderSP.put("ORJINAL_PARA_TUTARI", csv.get(8));
				orderSP.put("TL_KARSILIGI", csv.get(9));
				orderSP.put("REFERANS_FAIZ_ORANI", csv.get(10));
				orderSP.put("FAIZ_ORANI", csv.get(11));
				orderSP.put("ISLEM_TARIHI", csv.get(12));
				orderSP.put("VADE_TARIHI", csv.get(13));
				orderSP.put("KARSI_PARA_KODU", csv.get(14));
				orderSP.put("SPOT_KUR", csv.get(15));
				orderSP.put("FORWARD_KUR", csv.get(16));
				orderSP.put("DEPOZIT", csv.get(17));
				orderSP.put("REESKONT_TUTARI", csv.get(18));
				orderSP.put("CARI_PIYASA_DEGERI", csv.get(19));
				orderSP.put("DELTA", csv.get(20));
				orderSP.put("GAMA", csv.get(21));
				orderSP.put("ISLEM_AMACI", csv.get(22));
				orderSP.put("KARSI_TARAF_ISLEM_AMACI", csv.get(23));
				orderSP.put("ALT_TUR_KODU", csv.get(24));
				orderSP.put("OPSIYON_SARTI", csv.get(25));
				orderSP.put("ORJINAL_PARA_TUTARI_DEGISIMI", csv.get(26));
				orderSP.put("ISLEMIN_YAPILDIGI_PIYASA", csv.get(27));
				orderSP.put("ISLEM_NO", csv.get(28));
				orderSP.put("VALOR_TARIHI", csv.get(29));
				orderSP.put("ISLEM_YAPILIS_AMACI", csv.get(30));
				orderSP.put("TEMINAT_PORTFOYU_1", csv.get(31));
				orderSP.put("TEMINAT_PORTFOYU_2", csv.get(32));
				orderSP.put("TEMINAT_PORTFOYU_3", csv.get(33));
				orderSP.put("TOPLAM_TEMINAT_PORTFOYU", csv.get(34));
				orderSP.put("MUSTERI_LIMITI", csv.get(35));
				orderSP.put("BILDIREN_UYE", senderMember);
				orderSP.put("BILDIRIM_TARIHI", bildirimTarihi);
				orderSP.put("ISLEM_TIPI", csv.get(36));
				orderSP.put("MSG_ID_OID", msgIdOid);
				orderSP.put("MSG_SEQ_NO", csv.get(0));
				orderSP.put("CSV_ROW", csvRow);
				packagedList.add(index++, orderSP);
			}

			if (packagedList.size() > 0)
				PackageUtil.doPackaging(packagedList, packageSize, spin, spin.getAsString("MSG_FUNCTION_OID"), JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE, MksServiceEnum.TH190_PACKAGE_PROCESS, true);

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					"1",
					spin.getAsString("MESSAGE_OID"),
					spin.getAsString("PURPOSE"),
					spin.getAsString("SENDER_REFERENCE"),
					spin.getAsString("SENDER_MEMBER"),
					spin, true);

		}
		catch (Exception e) {
			AccountUtil.makeNotification(new KSPException(e).getCode(),
						"1",
						spin.getAsString("MESSAGE_OID"),
						spin.getAsString("PURPOSE"),
						spin.getAsString("SENDER_REFERENCE"),
						spin.getAsString("SENDER_MEMBER"),
						spin, true);
			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), "1", csvRow, e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.TH190_PACKAGE_PROCESS)
	public SP packageProcess(SP spin) throws KSPException {
		SP executeSP = null;
		SP outSP = new SP();
		String packageId = "";
		String logPrefix = "";
		try {

			List<SP> packageListSP;
			int totalCount = 0;
			packageId = spin.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "TH190 >> packageProcess >> MessageId: " + spin.getAsString("MESSAGE_OID") + " PackageId: " + packageId + " >> ";

			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return outSP;
			}

			for (SP packageSP : packageListSP) {
				executeSP = new SP();
				executeSP.putAll(packageSP);
				executeSP.putAll(spin);
				executeSP.setServiceName(MksServiceEnum.TH190_PROCESS);

				try {
					ServiceExecuter.executeInNewTx(executeSP);
					MessageDetailUtil.createMessageDetailWithNewTrx(executeSP.getAsString("MESSAGE_OID"), executeSP.getAsString("ORDER_INDEX"), executeSP.getAsString("CSV_ROW"), null);
				}
				catch (Exception e) {

					MkkLogger.log(MkkLevel.WARN,
							logPrefix + " hata aldı, order_index: " + executeSP.getAsString("ORDER_INDEX") + " csv_row: " + executeSP.getAsString("CSV_ROW") + " Hata: " + e.getMessage());
					MessageDetailUtil.createMessageDetailWithNewTrx(executeSP.getAsString("MESSAGE_OID"), executeSP.getAsString("ORDER_INDEX"), executeSP.getAsString("CSV_ROW"), e);

				}

				totalCount++;
			}

			outSP.put("RUN_DETAIL", logPrefix + "İşlenen paket sayısı: [" + packageListSP.size() + "] toplam kayıt sayısı: [" + totalCount + "]");

			MkkLogger.log(MkkLevel.INFO,
					logPrefix + " başarıyla bitti: " + new MKKDateTime(false).toTimeString(":") + " İşlenen paket sayısı: [" + packageListSP.size() + "] toplam kayıt sayısı: [" + totalCount + "]");

		}
		catch (Exception e) {
			outSP.put("RUN_DETAIL", logPrefix + " için işlem hata aldı. Hata : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TH190_PROCESS)
	public SP processOrder(SP orderSP) throws KSPException {
		StatelessSession session = null;
		Transaction tx = null;
		SP spOut = new SP();

		try {

			Query<EvedoIslem> query = null;

			session = HibernateUtil.getStatelessSession();
			tx = session.beginTransaction();

			EvedoIslem evedoIslem = new EvedoIslem();

			if (orderSP.getAsString("ISLEM_TIPI").equals("D")) {

				query = session.createQuery("select islem from EvedoIslem islem where islem.msgSeqNo = :msgSeqNo and islem.bildirenUye = :bildirenUye and islem.bildirimTarihi = :bildirimTarihi");
				query.setParameter("msgSeqNo", orderSP.get("ORDER_INDEX").toBigDecimal());
				query.setParameter("bildirenUye", orderSP.get("BILDIREN_UYE").toString());
				query.setParameter("bildirimTarihi", MKKDateTimeUtil.parseDateDashFormattedString(orderSP.getAsString("BILDIRIM_TARIHI")));

				List<EvedoIslem> list = query.list();
				
				if (list.size() > 0) {
					evedoIslem = (EvedoIslem) list.get(0);
				}
				else {
					throw new KSPException(ErrorConstants.VD108_errorCode, "Silme işleminde Raporlama Tarihi(BILDIRIM_TARIHI) +Bildiren üye+referans numarası bazında mevcut kayıt olmalıdır.");
				}
				evedoIslem.setRecordStatus(KSPConstants.STATUS_DELETED);
				evedoIslem.setMsgIdOid(orderSP.getAsString("MSG_ID_OID"));
				evedoIslem.setMsgSeqNo(orderSP.get("MSG_SEQ_NO").toBigDecimal());
				
				session.update(evedoIslem);
				tx.commit();
			}
			else {

				query = session.createQuery("select islem from EvedoIslem islem where islem.msgSeqNo = :msgSeqNo and islem.bildirenUye = :bildirenUye and islem.bildirimTarihi = :bildirimTarihi");
				query.setParameter("msgSeqNo", orderSP.get("ORDER_INDEX").toBigDecimal());
				query.setParameter("bildirenUye", orderSP.get("BILDIREN_UYE").toString());
				query.setParameter("bildirimTarihi", MKKDateTimeUtil.parseDateDashFormattedString(orderSP.getAsString("BILDIRIM_TARIHI")));

				@SuppressWarnings("unchecked")
				List<EvedoIslem> list = query.list();
				
				if (list.size() > 0) {
					throw new KSPException(ErrorConstants.VD107_errorCode, "Ekleme işleminde Raporlama Tarihi(BILDIRIM_TARIHI) +Bildiren üye+referans numarası bazında mevcut kayıt olmamalıdır.");
				}

				query = session.createSQLQuery("select * from EVEDO_MKS.SEKTOR_OFF_SHORE_KODU where KOD =:KOD and record_status='A'");
				query.setParameter("KOD", orderSP.getAsString("SEKTOR_VE_OFF_SHORE_KODU"));
				if (orderSP.existsAndNotEmpty("SEKTOR_VE_OFF_SHORE_KODU") && query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.VD100_errorCode, "Sektör /Off-shore Kodu bilgisi geçerli olmalıdır.");
				}

				query = session.createSQLQuery("select * from EVEDO_MKS.ISLEM_TURU  where KOD =:KOD and record_status='A'");
				query.setParameter("KOD", orderSP.getAsString("ISLEM_TUR_KODU"));
				if (orderSP.existsAndNotEmpty("ISLEM_TUR_KODU") && query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.VD101_errorCode, "İşlem Türü bilgisi geçerli olmalıdır.");
				}

				query = session.createSQLQuery("select * from EVEDO_MKS.ISLEM_AMACI where KOD =:KOD and record_status='A'");
				query.setParameter("KOD", orderSP.getAsString("ISLEM_AMACI"));
				if (orderSP.existsAndNotEmpty("ISLEM_AMACI") && query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.VD102_errorCode, "İşlem Amacı bilgisi geçerli olmalıdır.");
				}

				query = session.createSQLQuery("select * from EVEDO_MKS.ISLEMIN_YAPILDIGI_PIYASA where KOD =:KOD and record_status='A'");
				query.setParameter("KOD", orderSP.getAsString("ISLEMIN_YAPILDIGI_PIYASA"));
				if (orderSP.existsAndNotEmpty("ISLEMIN_YAPILDIGI_PIYASA") && query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.VD103_errorCode, "İşlemin Yapıldığı Piyasa bilgisi geçerli olmalıdır.");
				}

				query = session.createSQLQuery("select * from EVEDO_MKS.ISLEMIN_YAPILIS_AMACI	 where KOD =:KOD and record_status='A'");
				query.setParameter("KOD", orderSP.getAsString("ISLEM_YAPILIS_AMACI"));
				if (orderSP.existsAndNotEmpty("ISLEM_YAPILIS_AMACI") && query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.VD104_errorCode, "İşlemin Yapılış Amacı bilgisi geçerli olmalıdır.");
				}

				query = session.createSQLQuery("select * from EVEDO_MKS.ISLEM_AMACI where KOD =:KOD and record_status='A'");
				query.setParameter("KOD", orderSP.getAsString("KARSI_TARAF_ISLEM_AMACI"));
				if (orderSP.existsAndNotEmpty("KARSI_TARAF_ISLEM_AMACI") && query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.VD109_errorCode, "Karşı Tarafın İşlem Amacı bilgisi geçerli olmalıdır.");
				}

				query = session.createSQLQuery("select * from EVEDO_MKS.ALT_TUR_KODU where KOD =:KOD and record_status='A'");
				query.setParameter("KOD", orderSP.get("ALT_TUR_KODU").toString());
				if (orderSP.existsAndNotEmpty("ALT_TUR_KODU") && query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.VD113_errorCode, "Alt Tür Kodu bilgisi geçerli olmalıdır.");
				}

				if (orderSP.existsAndNotEmpty("ULKE_KODU") && new CountryModel().findByCountryCode(orderSP.get("ULKE_KODU").toString()) == null) {
					throw new KSPException(ErrorConstants.VD112_errorCode, "Ülke Kodu bilgisi geçerli olmalıdır");
				}

				if (orderSP.existsAndNotEmpty("PARA_KODU") && new CurrencyModel().findByCurrencyCode(orderSP.get("PARA_KODU").toString()) == null) {
					throw new KSPException(ErrorConstants.VD115_errorCode, "Para Kodu bilgisi geçerli olmalıdır.");
				}

				if (orderSP.existsAndNotEmpty("KARSI_PARA_KODU") && new CurrencyModel().findByCurrencyCode(orderSP.get("KARSI_PARA_KODU").toString()) == null) {
					throw new KSPException(ErrorConstants.VD116_errorCode, "Karşı Para Kodu bilgisi geçerli olmalıdır.");
				}

				if (!((orderSP.getAsString("MUSTERININ_KIMLIK_KODU_TURU").equals("TCKN") && orderSP.getAsString("MUSTERININ_KIMLIK_KODU").length() == 11) ||
						(orderSP.getAsString("MUSTERININ_KIMLIK_KODU_TURU").equals("VKN")
								&& (orderSP.getAsString("MUSTERININ_KIMLIK_KODU").length() == 10 || orderSP.getAsString("MUSTERININ_KIMLIK_KODU").length() == 11))
						||
						(orderSP.getAsString("MUSTERININ_KIMLIK_KODU_TURU").equals("BIC") && orderSP.getAsString("MUSTERININ_KIMLIK_KODU").length() == 11))) {

					throw new KSPException(ErrorConstants.VD105_errorCode, "TCKN nümerik 11 karakterden oluşmalı, Vergi No nümerik 10 veya 11 karakterden oluşmalı, BIC 11 karakterden oluşmalıdır.");
				}

				if (orderSP.existsAndNotEmpty("MUSTERININ_KIMLIK_KODU_TURU"))
					evedoIslem.setMusteriKimlikKoduTuru(orderSP.getAsString("MUSTERININ_KIMLIK_KODU_TURU"));
				if (orderSP.existsAndNotEmpty("MUSTERININ_KIMLIK_KODU"))
					evedoIslem.setMusteriKimlikKodu(orderSP.getAsString("MUSTERININ_KIMLIK_KODU"));
				if (orderSP.existsAndNotEmpty("MUSTERI_ADI"))
					evedoIslem.setMusteriAdi(orderSP.getAsString("MUSTERI_ADI"));
				if (orderSP.existsAndNotEmpty("SEKTOR_VE_OFF_SHORE_KODU"))
					evedoIslem.setSektorOffShoreKodu(orderSP.getAsString("SEKTOR_VE_OFF_SHORE_KODU"));
				if (orderSP.existsAndNotEmpty("ISLEM_TUR_KODU"))
					evedoIslem.setIslemTurKodu(orderSP.getAsString("ISLEM_TUR_KODU"));
				if (orderSP.existsAndNotEmpty("ULKE_KODU"))
					evedoIslem.setUlkeKodu(orderSP.getAsString("ULKE_KODU"));
				if (orderSP.existsAndNotEmpty("PARA_KODU"))
					evedoIslem.setParaKodu(orderSP.getAsString("PARA_KODU"));
				if (orderSP.existsAndNotEmpty("ORJINAL_PARA_TUTARI"))
					evedoIslem.setOrjParaTutari(orderSP.get("ORJINAL_PARA_TUTARI").toBigDecimal());
				if (orderSP.existsAndNotEmpty("TL_KARSILIGI"))
					evedoIslem.setTlKarsiligi(orderSP.get("TL_KARSILIGI").toBigDecimal());
				if (orderSP.existsAndNotEmpty("REFERANS_FAIZ_ORANI"))
					evedoIslem.setRefFaizOrani(orderSP.getAsString("REFERANS_FAIZ_ORANI"));
				if (orderSP.existsAndNotEmpty("FAIZ_ORANI"))
					evedoIslem.setFaizOrani(orderSP.get("FAIZ_ORANI").toBigDecimal());

				if (orderSP.existsAndNotEmpty("ISLEM_TARIHI")) {
					evedoIslem.setIslemTarihi(MKKDateTimeUtil.parseDateDashFormattedString(orderSP.getAsString("ISLEM_TARIHI")));

					if (evedoIslem.getIslemTarihi().compareTo(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString())) > 0)
						throw new KSPException(ErrorConstants.VD106_errorCode, "İşlem tarihi, güncel tarihten küçük eşit olmalıdır.");
				}

				if (orderSP.existsAndNotEmpty("VADE_TARIHI"))
					evedoIslem.setVadeTarihi(MKKDateTimeUtil.parseDateDashFormattedString(orderSP.getAsString("VADE_TARIHI")));
				if (orderSP.existsAndNotEmpty("KARSI_PARA_KODU"))
					evedoIslem.setKarsiParaKodu(orderSP.getAsString("KARSI_PARA_KODU"));

				if (orderSP.existsAndNotEmpty("SPOT_KUR"))
					evedoIslem.setSpotKur(orderSP.get("SPOT_KUR").toBigDecimal());
				if (orderSP.existsAndNotEmpty("FORWARD_KUR"))
					evedoIslem.setForwardKur(orderSP.get("FORWARD_KUR").toBigDecimal());
				if (orderSP.existsAndNotEmpty("DEPOZIT"))
					evedoIslem.setDepozit(orderSP.get("DEPOZIT").toBigDecimal());
				if (orderSP.existsAndNotEmpty("REESKONT_TUTARI"))
					evedoIslem.setReeskontTutari(orderSP.get("REESKONT_TUTARI").toBigDecimal());

				if (orderSP.existsAndNotEmpty("CARI_PIYASA_DEGERI"))
					evedoIslem.setCariPiyasaDegeri(orderSP.get("CARI_PIYASA_DEGERI").toBigDecimal());
				if (orderSP.existsAndNotEmpty("DELTA"))
					evedoIslem.setDelta(orderSP.getAsString("DELTA"));
				if (orderSP.existsAndNotEmpty("GAMA"))
					evedoIslem.setGama(orderSP.getAsString("GAMA"));
				if (orderSP.existsAndNotEmpty("ISLEM_AMACI"))
					evedoIslem.setIslemAmaci(orderSP.get("ISLEM_AMACI").toBigDecimal());
				if (orderSP.existsAndNotEmpty("KARSI_TARAF_ISLEM_AMACI"))
					evedoIslem.setKarsiTarafIslemAmaci(orderSP.get("KARSI_TARAF_ISLEM_AMACI").toBigDecimal());
				if (orderSP.existsAndNotEmpty("ALT_TUR_KODU"))
					evedoIslem.setAltTurKodu(orderSP.get("ALT_TUR_KODU").toString());
				if (orderSP.existsAndNotEmpty("OPSIYON_SARTI"))
					evedoIslem.setOpsiyonSarti(orderSP.getAsString("OPSIYON_SARTI"));
				if (orderSP.existsAndNotEmpty("ORJINAL_PARA_TUTARI_DEGISIMI"))
					evedoIslem.setOrjinalParaTutariDegisimi(orderSP.getAsString("ORJINAL_PARA_TUTARI_DEGISIMI"));
				if (orderSP.existsAndNotEmpty("ISLEMIN_YAPILDIGI_PIYASA"))
					evedoIslem.setYapildigiPiyasa(orderSP.get("ISLEMIN_YAPILDIGI_PIYASA").toBigDecimal());
				if (orderSP.existsAndNotEmpty("ISLEM_NO"))
					evedoIslem.setIslemNo(orderSP.getAsString("ISLEM_NO"));
				if (orderSP.existsAndNotEmpty("VALOR_TARIHI"))
					evedoIslem.setValorTarihi(MKKDateTimeUtil.parseDateDashFormattedString(orderSP.getAsString("VALOR_TARIHI")));
				if (orderSP.existsAndNotEmpty("ISLEM_YAPILIS_AMACI"))
					evedoIslem.setYapilisAmaci(orderSP.get("ISLEM_YAPILIS_AMACI").toBigDecimal());

				BigDecimal teminat1 = new BigDecimal(0);
				BigDecimal teminat2 = new BigDecimal(0);
				BigDecimal teminat3 = new BigDecimal(0);
				BigDecimal totalTeminat = new BigDecimal(0);

				if (orderSP.existsAndNotEmpty("TEMINAT_PORTFOYU_1")) {
					evedoIslem.setTeminatPortfoyu1(orderSP.get("TEMINAT_PORTFOYU_1").toBigDecimal());
					teminat1 = evedoIslem.getTeminatPortfoyu1();
				}
				if (orderSP.existsAndNotEmpty("TEMINAT_PORTFOYU_2")) {
					evedoIslem.setTeminatPortfoyu2(orderSP.get("TEMINAT_PORTFOYU_2").toBigDecimal());
					teminat2 = evedoIslem.getTeminatPortfoyu2();
				}
				if (orderSP.existsAndNotEmpty("TEMINAT_PORTFOYU_3")) {
					evedoIslem.setTeminatPortfoyu3(orderSP.get("TEMINAT_PORTFOYU_3").toBigDecimal());
					teminat3 = evedoIslem.getTeminatPortfoyu3();
				}
				if (orderSP.existsAndNotEmpty("TOPLAM_TEMINAT_PORTFOYU")) {
					evedoIslem.setToplamTeminatPortfoyu(orderSP.get("TOPLAM_TEMINAT_PORTFOYU").toBigDecimal());
					totalTeminat = evedoIslem.getToplamTeminatPortfoyu();
				}

				if (totalTeminat.compareTo(teminat1.add(teminat2).add(teminat3)) < 0) {
					throw new KSPException(ErrorConstants.VD114_errorCode,
							"Toplam teminat portföy değeri girildi ise: Toplam teminat portföy değeri, Teminat Portföyü1 + Teminat Portföyü2+ Teminat Portföyü3 değerlerinin toplamından büyük eşit olmalıdır.");
				}

				if (orderSP.existsAndNotEmpty("MUSTERI_LIMITI"))
					evedoIslem.setMusteriLimiti(orderSP.get("MUSTERI_LIMITI").toBigDecimal());
				if (orderSP.existsAndNotEmpty("BILDIREN_UYE"))
					evedoIslem.setBildirenUye(orderSP.getAsString("BILDIREN_UYE"));
				if (orderSP.existsAndNotEmpty("BILDIRIM_TARIHI"))
					evedoIslem.setBildirimTarihi(MKKDateTimeUtil.parseDateDashFormattedString(orderSP.getAsString("BILDIRIM_TARIHI")));
				evedoIslem.setMsgIdOid(orderSP.getAsString("MSG_ID_OID"));
				evedoIslem.setMsgSeqNo(orderSP.get("MSG_SEQ_NO").toBigDecimal());
				evedoIslem.setGerceklestirenBirim("10000");
				evedoIslem.setTurevIslemSinirlamasi(new BigDecimal(0));
				evedoIslem.setRiskGrubuKodu("BANKRG");
				
				session.insert(evedoIslem);
				tx.commit();			
			}
		}
		catch (Exception e) {
			if(tx !=null)
				tx.rollback();
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeStatelessSession(session);
		}
		return spOut;

	}

}