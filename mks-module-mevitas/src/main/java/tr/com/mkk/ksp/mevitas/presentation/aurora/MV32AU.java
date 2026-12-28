/**
 * 
 */
package tr.com.mkk.ksp.mevitas.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasReportDefinitionsEnum;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.securities.orm.Isin;

/**
 * @author mcopur
 *
 */
public class MV32AU extends AuroraScreenUI implements ErrorConstants {

	private static Session session;

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV32AU_GET_INFORMATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MEVITAS_MV32AU_GET_INFORMATION)
 public static CSBag getMemberAdress(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		String address = "";

		SP spMemberAddress = new SP();
		spMemberAddress.put("MBR_ID_OID", new MemberModel().findByMbrId(inBag.get("UYE_KODU").toString()).getObjid());
		spMemberAddress.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_MEMBER);
		spMemberAddress = ServiceExecuter.execute(spMemberAddress);

		if (spMemberAddress.existsAndNotBlank("ADDRESS1")) {
			address += " " + spMemberAddress.getAsString("ADDRESS1");
		}

		if (spMemberAddress.existsAndNotBlank("ADDRESS2")) {
			address += " " + spMemberAddress.getAsString("ADDRESS2");
		}

		if (spMemberAddress.existsAndNotBlank("ADDRESS3")) {
			address += " " + spMemberAddress.getAsString("ADDRESS3");
		}

		outBag.put("ADRESS", address);
		outBag.put("TITLE", new MemberModel().findByMbrId(inBag.get("UYE_KODU").toString()).getTitle());

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV32AU_GET_ADDRESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		
		try {
			String reportType = inBag.existsBagKey("RAPOR_TURU") ? inBag.get("RAPOR_TURU").toString() : "";
			String mbrCode    = inBag.get("UYE_KODU").toString();
			
			if (reportType.equals(""))
				ExceptionHandler.throwCSException("Lütfen Rapor Turu Seçerek Tekrar Deneyiniz.");
	
			if (mbrCode.equals(""))
				ExceptionHandler.throwCSException("Lütfen Üye Kodu Girerek Tekrar Deneyiniz.");

			if (!reportType.equals("TEMETTU_DETAY_RAPOR") &&  (inBag.get("RAPOR_TARIH").toString().equals("")))
					ExceptionHandler.throwCSException("Lütfen Rapor Tarihi Girerek Tekrar Deneyiniz.");
			
			if (inBag.get("RAPOR_TARIH2").toString().equals("") && reportType.equals("BORSA_SATIS_ISIN"))
				ExceptionHandler.throwCSException("Lütfen Rapor Tarihlerini Girerek Tekrar Deneyiniz.");

			if (!reportType.equals("TEMETTU_DETAY_RAPOR") &&  (MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get("RAPOR_TARIH").toString()), new MKKDateTime(true))))
					ExceptionHandler.throwCSException("Rapor Tarihi İleri Tarihli Seçilemez.");
			
			if (inBag.get("GONDERIM_YER").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Raporun Gönderileceği Yer Bilgisini Girerek Tekrar Deneyiniz.");

			if (inBag.get("RAPOR_TESLIM_SEKIL").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Raporun Teslim Şeklini Girerek Tekrar Deneyiniz.");

			SP message = createMessage(inBag, KSPConstants.MEVITAS, MevitasConstants.MV32_EKLE_PURPOSE);

			SP temp = new SP();
			temp.putAll(message);
			temp.setServiceName(MksServiceEnum.SERVICE_MEVITAS_VERA_DEMAND_REPORTS);
			temp.put("RAPOR_TURU", inBag.get("RAPOR_TURU").toString());
			temp.put("UYE_KODU",   mbrCode);

			temp.put("SENDER", inBag.existsBagKey("SENDER") ? inBag.get("SENDER").toString() : CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());

			if (!reportType.equals("TEMETTU_DETAY_RAPOR"))
				temp.put("BAL_TARIH", inBag.get("RAPOR_TARIH").toString());

			if (inBag.get("GONDERIM_YER").toString().equals("UYE")) {
				temp.put("GONDER_YER", MevitasConstants.GONDERILEN_YER_UYE);
				temp.put("UYE_UNVAN", inBag.get("UYE_UNVAN").toString());
				temp.put("UYE_ADRES", inBag.get("UYE_ADRES").toString());
			}

			if (inBag.get("GONDERIM_YER").toString().equals("DENETIM_SIRKET")) {
				temp.put("GONDER_YER", MevitasConstants.GONDERILEN_YER_DENETIM_SIRKET);
				
				if (inBag.get("DENETIM_SIRKET_UNVAN").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Denetim Şirketi Ünvanını Girerek Tekrar Deneyiniz.");
				
				temp.put("DENETIM_SIRKET_UNVAN", inBag.get("DENETIM_SIRKET_UNVAN").toString());
				
				if (inBag.get("DENETIM_SIRKET_ADRES").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Denetim Şirketi Adresini Girerek Tekrar Deneyiniz.");
				
				temp.put("DENETIM_SIRKET_ADRES", inBag.get("DENETIM_SIRKET_ADRES").toString());
			}

			if (inBag.get("RAPOR_TESLIM_SEKIL").toString().equals("ADRESE_POSTA"))
				temp.put("RAPOR_TESLIM_SEKIL", MevitasConstants.RAPOR_TESLIM_SEKIL_ADRESE_POSTA);

			if (inBag.get("RAPOR_TESLIM_SEKIL").toString().equals("YETKILI_TARAFINDAN_ELDEN")) {
				if (inBag.get("TESLIM_ALACAK_KISI_AD_SOYADI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Teslim Alacak Kişinin Bilgilerini Girerek Tekrar Deneyiniz.");
				
				temp.put("RAPOR_TESLIM_SEKIL", MevitasConstants.RAPOR_TESLIM_SEKIL_YETKILI_TARAFINDAN_ELDEN);
				temp.put("TESLIM_ALACAK_KISI", inBag.get("TESLIM_ALACAK_KISI_AD_SOYADI").toString());
			}

			if (reportType.equals("FON_IHRAC_RAPOR")) {
				String fonIsin = MevitasUtil.splitText(inBag.get("FON_ISIN").toString());
				
				if (inBag.get("FON_BILGI").toString().equals("TUM_YATIRIM_FONU_KATILMA_BELGE"))
					temp.put("TUM_FON", MevitasConstants.TUM_YATIRIM_FONU_KATILMA_BELGELERI);
				
				if (inBag.get("FON_BILGI").toString().equals("FON_ISIN")) {					
					validateIsin(inBag.get("FON_ISIN").toString());
					
					temp.put("FON_ISIN", fonIsin);
				}
			}
			
			if (reportType.equals("BORSA_SATIS_RAPOR")) {
				String fonIsin = MevitasUtil.splitText(inBag.get("BORSA_SATIS_ISIN").toString());

				validateIsin(inBag.get("BORSA_SATIS_ISIN").toString());
				
				temp.put("FON_ISIN", fonIsin);

				if (inBag.get("RAPOR_TARIH2").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Rapor Tarihlerini Girerek Tekrar Deneyiniz.");
				
				temp.put("BAL2_TARIH", inBag.get("RAPOR_TARIH2").toString());
			}

			if (reportType.equals("UYE_ITFA_RAPOR")) {
				String fonIsin = MevitasUtil.splitText(inBag.get("UYE_ITFA_ISIN").toString());

				validateIsin(inBag.get("UYE_ITFA_ISIN").toString());
				
				temp.put("FON_ISIN", fonIsin);

			}
			if (reportType.equals("TEMETTU_DETAY_RAPOR")) {
				String fonIsin = MevitasUtil.splitText(inBag.get("TEMETTU_ISIN").toString());
				
				validateIsin(inBag.get("TEMETTU_ISIN").toString());
				
				temp.put("FON_ISIN", fonIsin);

				if (inBag.get("TEMETTU_KAYIT_TARIHI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Temettü Tarihi Girerek Tekrar Deneyiniz.");
				
				temp.put("TEM_TARIH", MevitasUtil.splitText(inBag.get("TEMETTU_KAYIT_TARIHI").toString()));

			}
			else if (reportType.equals("UYE_KIYMET_BAKIYE_RAPOR")) {
				String kıymetSınıf = MevitasUtil.splitText(inBag.get("KIYMET_SINIFLARI").toString());
				if (inBag.get("KIYMET_SINIF_SECIM").toString().equals("TUM"))
					temp.put("TUM_KIYMET_SINIF", MevitasConstants.TUM_KIYMET_SINIFLARI);
				
				if (inBag.get("KIYMET_SINIF_SECIM").toString().equals("SECIM")) {
					if (inBag.get("KIYMET_SINIFLARI").toString().equals(""))
						ExceptionHandler.throwCSException("Lütfen Kıymet Sınıflarını Girerek Tekrar Deneyiniz.");
					
					temp.put("KIYMET_SINIFI", kıymetSınıf);
				}
			}
			else if (reportType.equals("OSBA_SATIS_RAPOR")) {
				session = HibernateUtil.getSession();
				
				if(inBag.get("OSBA_ISIN").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen ISIN bilgisi girerek tekrar deneyiniz.");
				
				Query<Isin> querySql = session.createQuery("select i from Isin i where i.isin =:isin ");
				querySql.setParameter("isin", inBag.get("OSBA_ISIN").toString());
				
				Isin ihracciIsin = querySql.list().get(0);

				String ihracciUye = null;
				SP ihracciUyeSP   = MevitasUtil.call_ACCOUNT_GET_MEMBER("", ihracciIsin.getMbrIdOid());
				
				if (ihracciUyeSP.existsKey("MBR_OID"))
					ihracciUye = ihracciUyeSP.getAsString("MBR_ID");

				if (mbrCode.equals(ihracciUye) && inBag.get("IHRAC_YONTEMI").toString().equals("E"))
					temp.put("RAPOR_TIPI", 1);
				
				if (mbrCode.equals(ihracciUye) && inBag.get("IHRAC_YONTEMI").toString().equals("N"))
					temp.put("RAPOR_TIPI", 2);
				
				if (mbrCode.equals(ihracciUye) && inBag.get("IHRAC_YONTEMI").toString().equals("H"))
					temp.put("RAPOR_TIPI", 3);
				
				if (!mbrCode.equals(ihracciUye) && inBag.get("IHRAC_YONTEMI").toString().equals("E"))
					temp.put("RAPOR_TIPI", 4);
				
				if (!mbrCode.equals(ihracciUye) && inBag.get("IHRAC_YONTEMI").toString().equals("N"))
					temp.put("RAPOR_TIPI", 5);
				
				if (!mbrCode.equals(ihracciUye) && inBag.get("IHRAC_YONTEMI").toString().equals("H"))
					temp.put("RAPOR_TIPI", 6);
				
				validateIsin(inBag.get("OSBA_ISIN").toString());
				
				temp.put("OSBA_ISIN", inBag.get("OSBA_ISIN").toString());
				
				if (inBag.get("NOMINAL_ADET").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen İhraç Nominal Adedi Bilgisini Girerek Tekrar Deneyiniz.");
				
				temp.put("NOMINAL_ADET", inBag.get("NOMINAL_ADET").toString());
				
				if (inBag.get("IHRAC_YONTEMI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen İhraç Yöntemi Bilgisini Seçerek Tekrar Deneyiniz.");
				
				temp.put("IHRAC_YONTEMI", inBag.get("IHRAC_YONTEMI").toString());
			}
			else if (reportType.equals("UYE_HESAP_BAKIYE_RAPOR")) {
				if (inBag.get("HESAP_NO").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Hesap Numaralarını Girerek Tekrar Deneyiniz.");
				
				String hesapNo = MevitasUtil.splitText(inBag.get("HESAP_NO").toString());
				
				temp.put("HESAP_NO", hesapNo);
			}
			else if (reportType.equals("YYF_RAPOR")) {
				if (inBag.get("BELGE_VERILECEK_IL").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Belgenin Verileceği Valilik Bilgisini Girerek Tekrar Deneyiniz.");
				
				temp.put("BELGE_VERILECEK_IL", inBag.get("BELGE_VERILECEK_IL").toString());
				
				if (inBag.get("BELGE_NUSHA_SAYI").toString().equals(""))
					ExceptionHandler.throwCSException("Lütfen Belge Nüsha Sayısı Bilgisini Girerek Tekrar Deneyiniz.");
				
				temp.put("BELGE_NUSHA_SAYI", inBag.get("BELGE_NUSHA_SAYI").toString());
			}
			else if (reportType.equals("UYRUK_YATIRIMCI_RAPOR") || reportType.equals("YD_YATIRIMCI_RAPOR") || reportType.equals("IL_YATIRIMCI_RAPOR") || reportType.equals("PORTFOY_YATIRIMCI_RAPOR")) {

				String secClass           = !inBag.get("KIYMET_SINIFLARI").toString().isEmpty()   ? MevitasUtil.splitText(inBag.get("KIYMET_SINIFLARI").toString()) : "";
				String secClassSelected   = !inBag.get("KIYMET_SINIF_SECIM").toString().isEmpty() ? inBag.get("KIYMET_SINIF_SECIM").toString() : "";
				String addDefCodeSelected = !inBag.get("EK_TANIM_SECIM").toString().isEmpty()     ? inBag.get("EK_TANIM_SECIM").toString( )    : "";
				String addDefCode         = !inBag.get("EK_TANIM").toString().isEmpty()           ? inBag.get("EK_TANIM").toString()           : "";
				
				if (secClass.equals("") && secClassSelected.equals("") && addDefCodeSelected.equals("")  && addDefCode.equals(""))
					ExceptionHandler.throwCSException("Bir seçim yaparak tekrar deneyiniz.");

				validateDate(inBag.get("RAPOR_TARIH").toString(),inBag.get("RAPOR_TARIH2").toString());
				
				temp.put("BAL2_TARIH", inBag.get("RAPOR_TARIH2").toString());

				if (secClassSelected.equals("TUM"))
					temp.put("TUM_KIYMET_SINIF", MevitasConstants.TUM_KIYMET_SINIFLARI);

				if (secClassSelected.equals("SECIM")) {
					if (secClass.equals(""))
						ExceptionHandler.throwCSException("Lütfen Kıymet Sınıflarını Girerek Tekrar Deneyiniz.");
					
					temp.put("KIYMET_SINIFI", secClass);
				}

				if (addDefCodeSelected.equals("TUM"))
					temp.put("TUM_EK_TANIM", MevitasConstants.TUM_EK_TANIMLAR);

				if (addDefCodeSelected.equals("SECIM")) {
					if (addDefCode.equals(""))
						ExceptionHandler.throwCSException("Lütfen Ek Tanım Girerek Tekrar Deneyiniz.");
					
					temp.put("EK_TANIM", addDefCode);
				}
			}

			temp = ServiceExecuter.execute(temp);
			
			createScreenMessage(outBag, "Mesajınız başarılı olarak işlenmiştir." + temp.getAsString("TALEP_ID") + " numaralı talebiniz MV11 giriş listesinde onay işlemini beklemektedir." + " Mesaj No: "+ message.getAsString("MESSAGE_ID"));

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_MEVITAS_MV32AU_GET_REPORT_DEFS)
	public static CSBag getReportDefs(CSBag inBag) throws CSException {
		boolean mkkFlag    = inBag.get("ORGANIZATION").toString().equals("MKK");
		boolean issuerFlag = inBag.get("ORGANIZATION_CLASS").toString().equals("IH");
		
		CSBag outBag = new CSBag();
		int index = 0;
		
		for (MevitasReportDefinitionsEnum report : MevitasReportDefinitionsEnum.values()) {
			boolean case1 = (!mkkFlag && !issuerFlag && report.getIssuerFlag() == 1); // mkk değilse ve ihraççı değilse, aracı kurum veya diğerleri.
			
			if(mkkFlag || issuerFlag || case1) {
				outBag.put(PARAM_KEY_LIST, index, 0, report.name());
				outBag.put(PARAM_KEY_LIST, index, 1, report.getReportName());
				index++;
			}
		}
		
		return outBag;
	}
	
	private static void validateDate(String startDate, String finishDate) throws CSException {
		try {
			if (startDate.isEmpty()) 
				ExceptionHandler.throwCSException("Başlangıç tarihi boş bırakılamaz.");
			
			if (finishDate.isEmpty()) 
				ExceptionHandler.throwCSException("Bitiş tarihi boş bırakılamaz.");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(finishDate), new MKKDateTime(startDate))) 
				ExceptionHandler.throwCSException("Bitiş tarihi, başlangıç tarihinden küçük olamaz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
	
	private static void validateIsin(String isin) throws CSException
	{
		if (isin.equals(""))
			ExceptionHandler.throwCSException("Lütfen ISIN Bilgilerini Girerek Tekrar Deneyiniz.");
	}
}