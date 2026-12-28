package tr.com.mkk.ksp.account;

import java.text.ParseException;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.account.internal.OtcConstants;
import tr.com.mkk.ksp.account.internal.OtcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.model.CurrencyModel;

/**
 * 
 * @author memek
 * 
 */
@Component(name = MksComponent.Account)
public class TH195CSV {

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH195_PROCESS_CSV)
	public SP processCSV(SP spIn) throws KSPException {
		return OtcUtil.processCSV(spIn, OtcConstants.TH195_PACKAGE_SIZE_PARAM, MksServiceEnum.ACCOUNT_TH195_PROCESS_PACKAGE);
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH195_PROCESS_PACKAGE)
	public SP processPackage(SP spIn) throws KSPException {
		return OtcUtil.processPackage(spIn, "TH195CSV", MksServiceEnum.ACCOUNT_TH195_PROCESS_ROW);
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH195_PROCESS_ROW)
	public SP processOneRow(SP spIn) throws KSPException {
		String csvRow = null;
		String orderIndex = null;
		String messageOID = null;
		try {
			orderIndex = spIn.getAsString("ORDER_INDEX");
			csvRow = spIn.getAsString("CSV_ROW");
			messageOID = spIn.getAsString("MESAJ_OID");

			if (OtcConstants.PROCESS_TYPE_DELETE.equals(spIn.getAsString("PROCESS_TYPE")))
				OtcUtil.deleteBorclanmaOtcIslem(spIn);
			else {
				// Validate SP for insert
				valideRow(spIn);

				// Create new record
				OtcUtil.createBorclanmaOtcIslem(spIn);
			}

			MessageDetailUtil.createMessageDetailWithTx(messageOID, orderIndex, csvRow, null);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithTx(messageOID, orderIndex, csvRow, e);
		}

		return null;
	}

	private static void valideRow(SP spIn) throws KSPException, ParseException {
		// ---------------------------------------------------- KIMLIK ----------------------------------------------------------------
		OtcUtil.checkIdentityCode(spIn.getAsString("MK_ALAN_KIMLIK_KODU_TURU"), spIn.getAsString("MK_ALAN_KIMLIK_KODU"), ErrorConstants.VD136_errorCode);
		OtcUtil.checkIdentityCode(spIn.getAsString("MK_ALAN_NF_KIMLIK_KODU_TURU"), spIn.getAsString("MK_ALAN_NF_KIMLIK_KODU"), ErrorConstants.VD139_errorCode);
		OtcUtil.checkIdentityCode(spIn.getAsString("MK_SATAN_KIMLIK_KODU_TURU"), spIn.getAsString("MK_SATAN_KIMLIK_KODU"), ErrorConstants.VD142_errorCode);
		OtcUtil.checkIdentityCode(spIn.getAsString("MK_SATAN_NF_KIMLIK_KODU_TURU"), spIn.getAsString("MK_SATAN_NF_KIMLIK_KODU"), ErrorConstants.VD145_errorCode);
		OtcUtil.checkIdentityCode(spIn.getAsString("MK_IHRACCI_KIMLIK_KODU_TURU"), spIn.getAsString("MK_IHRACCI_KIMLIK_KODU"), ErrorConstants.VD149_errorCode);

		String senderMemberTitle = spIn.getAsString("SENDER_MEMBER_TITLE");
		if (spIn.getAsString("MK_ALAN_UNVAN_AD").equals(senderMemberTitle) && !spIn.existsAndNotBlank("MK_ALAN_NF_KIMLIK_KODU_TURU"))
			throw new KSPException(ErrorConstants.VD138_errorCode,
			        "Alıcı Unvanı ile Raporlayan Üye Unvanı aynı ise Alıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi zorunldur ve geçerli olmalıdır");

		if (spIn.existsAndNotBlank("MK_ALAN_NF_KIMLIK_KODU_TURU")) {
			if (!spIn.existsAndNotBlank("MK_ALAN_NF_KIMLIK_KODU"))
				throw new KSPException(ErrorConstants.VD167_errorCode,
				        "Alıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi dolu ise Alıcının Nihai Faydalanıcısının Kimlik Kodu bilgisi zorunludur ve geçerli olmalıdır.");

			if (!spIn.existsAndNotBlank("MK_ALAN_NF_UNVAN_AD"))
				throw new KSPException(ErrorConstants.VD140_errorCode,
				        "Alıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi dolu ise Alıcı Nihai Faydalanıcısı Ad-Soyad-Unvan bilgisi zorunludur ve geçerli olmalıdır.");

			if (!spIn.existsAndNotBlank("MK_ALAN_NF_ULKE_KODU"))
				throw new KSPException(ErrorConstants.VD176_errorCode,
				        "Alıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi dolu ise Alıcının Nihai Faydalanıcısının Ülke Kodu bilgisi zorunludur ve geçerli olmalıdır.");
		}

		if (spIn.getAsString("MK_SATAN_UNVAN_AD").equals(senderMemberTitle) && !spIn.existsAndNotBlank("MK_SATAN_NF_KIMLIK_KODU_TURU"))
			throw new KSPException(ErrorConstants.VD144_errorCode,
			        "Satıcı Unvanı ile Raporlayan Üye Unvanı aynı ise Satıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi zorunldur ve geçerli olmalıdır.");

		if (spIn.existsAndNotBlank("MK_SATAN_NF_KIMLIK_KODU_TURU")) {
			if (!spIn.existsAndNotBlank("MK_SATAN_KIMLIK_KODU"))
				throw new KSPException(ErrorConstants.VD168_errorCode,
				        "Satıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi dolu ise Satıcının Kimlik Kodu bilgisi zorunludur ve geçerli olmalıdır.");

			if (!spIn.existsAndNotBlank("MK_SATAN_NF_KIMLIK_KODU"))
				throw new KSPException(ErrorConstants.VD169_errorCode,
				        "Satıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi dolu ise Satıcının Nihai Faydalanıcısının Kimlik Kodu bilgisi zorunludur ve geçerli olmalıdır.");

			if (!spIn.existsAndNotBlank("MK_SATAN_NF_UNVAN_AD"))
				throw new KSPException(ErrorConstants.VD146_errorCode,
				        "Satıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi dolu ise Satıcı Nihai Faydalanıcısı Ad-Soyad-Unvan bilgisi zorunludur ve geçerli olmalıdır.");

			if (!spIn.existsAndNotBlank("MK_SATAN_NF_ULKE_KODU"))
				throw new KSPException(ErrorConstants.VD178_errorCode,
				        "Satıcının Nihai Faydalanıcısı Kimlik Kodu Türü bilgisi dolu ise Satıcının Nihai Faydalanıcısının Ülke Kodu bilgisi zorunludur ve geçerli olmalıdır.");
		}

		if (spIn.getAsString("ISLEM_PLATFORMU").equals("OE") && !spIn.existsAndNotBlank("ISLEM_PLATFORM_KODU"))
			throw new KSPException(ErrorConstants.VD190_errorCode, "İşlemin Gerçekleştiği Platform 'OE' ise İşlemin Gerçekleştiği Platform Kodu bilgisi zorunludur ve geçerli olmalıdır.");

		if (!spIn.getAsString("BILDIREN_UYE").equals(spIn.getAsString("SENDER_MEMBER")))
			throw new KSPException(ErrorConstants.VD200_errorCode, "Raporlayan Üye bilgisi Raporlayan kullanıcının kurumu ile aynı olmalıdır.");

		if (StringUtils.equals(spIn.getAsString("MK_OPSIYON_KOSULU"), KSPConstants.STAT_EVET) && StringUtils.isEmpty(spIn.getAsString("MK_OPSIYON_TIPI")))
			throw new KSPException(ErrorConstants.VD158_errorCode, "Kıymetin Opsiyon Koşulu 'E' girilmiş ise Kıymetin Opsiyon Tipi bilgisi zorunludur ve geçerli olmalıdır.");

		// ---------------------------------------------------- PARA BIRIMI ----------------------------------------------------------------
		if (spIn.existsAndNotEmpty("PARA_BIRIMI_KODU") && new CurrencyModel().findByCurrencyCode(spIn.getAsString("PARA_BIRIMI_KODU")) == null)
			throw new KSPException(ErrorConstants.VD184_errorCode, "Para Birimi Kodu bilgisi zorunludur ve geçerli olmalıdır.");
		
		if (spIn.getAsString("ENDEKS").equals(KSPConstants.STAT_EVET) && spIn.getAsString("PARA_BIRIMI_KODU").equals(OtcConstants.PARA_BIRIMI_TRY))
			throw new KSPException(ErrorConstants.VD206_errorCode, "Endeks Durumu 'E' ise Para Birimi Kodu 'TRY' olamaz.");

		if (spIn.existsAndNotEmpty("ISLEM_PIYASA_DEGERI_PARA_BRM")
		        && new CurrencyModel().findByCurrencyCode(spIn.getAsString("ISLEM_PIYASA_DEGERI_PARA_BRM")) == null)
			throw new KSPException(ErrorConstants.VD172_errorCode, "İşlemin Piyasa Değerinin Para Birimi geçerli bir para birimi olmalıdır");

		if (spIn.existsAndNotEmpty("ISLEM_NOMINAL_DEGERI_PARA_BRM")
		        && new CurrencyModel().findByCurrencyCode(spIn.getAsString("ISLEM_NOMINAL_DEGERI_PARA_BRM")) == null)
			throw new KSPException(ErrorConstants.VD173_errorCode, "İşlemin Nominal Değerinin Para Birimi geçerli bir para birimi olmalıdır.");

		// ---------------------------------------------------- IHRAC_TUR_KODU ------------------------------------------------------------------
		String ihracTuru = spIn.getAsString("MK_IHRAC_TUR_KODU");
		if (ihracTuru.equals(OtcConstants.IHRAC_TURU_1)
		        && !(spIn.getAsString("MK_ISIN_KODU").startsWith("TRT") || spIn.getAsString("MK_ISIN_KODU").startsWith("TRB") || spIn.getAsString("MK_ISIN_KODU").startsWith("TRD")))
			throw new KSPException(ErrorConstants.VD193_errorCode, "Menkul Kıymetin İhraç Tür Kodu '1' ise ISIN bilgisi 'TRT','TRB' veya 'TRD' ile başlamalıdır.");

		if (ihracTuru.equals(OtcConstants.IHRAC_TURU_1) || ihracTuru.equals(OtcConstants.IHRAC_TURU_2)) {

			if(!spIn.getAsString("MK_IHRACCI_KIMLIK_KODU_TURU").equals("VKN"))
				throw new KSPException(ErrorConstants.VD194_errorCode, "Menkul Kıymetin İhraç Tür Kodu '1' veya '2' ise İhraççı Kimlik Kodu Türü VKN olmalıdır.");
				
			if (!spIn.getAsString("MK_IHRACCI_KIMLIK_KODU").equals(OtcConstants.VKN_BAKANLIK))
				throw new KSPException(ErrorConstants.VD201_errorCode, "Menkul Kıymetin İhraç Tür Kodu '1' veya '2' ise İhraççı Kimlik Kodu T.C. Hazine ve Maliye Bakanlığı’nın VKN’si '8150085900' olmalıdır.");
			
			if ((ihracTuru.equals(OtcConstants.IHRAC_TURU_1) && !spIn.getAsString("MK_IHRACCI_UNVANI").equals(OtcConstants.UNVAN_HAZINE))
			        || (ihracTuru.equals(OtcConstants.IHRAC_TURU_2) && !spIn.getAsString("MK_IHRACCI_UNVANI").equals(OtcConstants.UNVAN_REPUBLIC_OF_TURKEY)))
				throw new KSPException(ErrorConstants.VD202_errorCode,
				        "İhraç Tür Kodu 1 olan menkul kıymetler için İhraççı Unvanı 'T.C. HAZİNE', İhraç Tür Kodu 2 olan menkul kıymetler için İhraççı Unvanı 'REPUBLIC OF TURKEY' olmalıdır.");
		}

		// ------------------------------------------------------- DATES ----------------------------------------------------------------------------
		MKKDateTime raporlamaTarihi = new MKKDateTime(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("RAPORLAMA_TARIHI")));
		MKKDateTime valorTarihi = new MKKDateTime(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("ISLEM_VALOR_TARIHI")));		
		MKKDateTime islemTarihi = new MKKDateTime(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("ISLEM_TARIHI")));
		MKKDateTime vadeTarihi = spIn.existsAndNotBlank("ISLEM_VADE_TARIHI") ? new MKKDateTime(MKKDateTimeUtil.parseDateDashFormattedString(spIn.getAsString("ISLEM_VADE_TARIHI"))) : null;
		
		if (!MKKDateTimeUtil.isEqualsDate(raporlamaTarihi, islemTarihi))
			throw new KSPException(ErrorConstants.VD205_errorCode, "İşlem Tarihi ve Raporlama Tarihi aynı olmalıdır.");

		if(MKKDateTimeUtil.isBeforeDate(valorTarihi,islemTarihi) 
				|| (vadeTarihi != null && (MKKDateTimeUtil.isBeforeDate(vadeTarihi,valorTarihi) || MKKDateTimeUtil.isBeforeDate(vadeTarihi,islemTarihi) )))
			throw new KSPException(ErrorConstants.VD195_errorCode, "Vade Tarihi >= Valör Tarihi >= İşlem Tarihi olmalıdır.");

		// ------------------------------------------------------- ISLEM_AMACI -------------------------------------------------------------------
		String islemAmaci = spIn.getAsString("ISLEM_AMACI");
		if ((StringUtils.equals(islemAmaci, OtcConstants.ISLEM_AMACI_REPO) || StringUtils.equals(islemAmaci, OtcConstants.ISLEM_AMACI_ITFA))
		        && StringUtils.isEmpty(spIn.getAsString("ISLEM_VADE_TARIHI")))
			throw new KSPException(ErrorConstants.VD171_errorCode, "İşlemin Amacı REPO ve ITFA ise Vade Tarihi bilgisi zorunludur ve DD-MM-YYYY formatında olmalıdır.");

		if ((StringUtils.equals(islemAmaci, OtcConstants.ISLEM_AMACI_KESIN_ALIM_SATIM) || StringUtils.equals(islemAmaci, OtcConstants.ISLEM_AMACI_REPO))
		        && !spIn.existsAndNotBlank("REESKONT_FAIZ_ORANI"))
			throw new KSPException(ErrorConstants.VD191_errorCode, "İşlemin Amacı 'KESN' veya 'REPO' ise Reeskont Faiz Oranı bilgisi zorunludur");

		if (StringUtils.equals(islemAmaci, OtcConstants.ISLEM_AMACI_ITFA) && !spIn.getAsString("MK_ALAN_UNVAN_AD").equals(spIn.getAsString("MK_IHRACCI_UNVANI")))
				throw new KSPException(ErrorConstants.VD199_errorCode, "İşlemin Amacı ITFA ise Alıcı bilgileri ile İhraççı bilgileri aynı olmalıdır.");

		if ((StringUtils.equals(islemAmaci, OtcConstants.ISLEM_AMACI_ITFA) || StringUtils.equals(islemAmaci, OtcConstants.ISLEM_AMACI_BRCALM))
		        && !spIn.getAsString("ISLEM_PLATFORMU").equals("OTC"))
			throw new KSPException(ErrorConstants.VD198_errorCode, "İşlemin Amacı ITFA veya BRCALM ise İşlemin Gerçekleştirildiği Platform OTC olmalıdır.");
		
		// ------------------------------------------------------- KIYMET_CINSI -------------------------------------------------------------------
		String kiymetCinsi = spIn.getAsString("MK_KIYMET_CINSI");
		
		if ((kiymetCinsi.equals(OtcConstants.KIYMET_CINSI_SABIT) || kiymetCinsi.equals(OtcConstants.KIYMET_CINSI_DEGISKEN)) && !spIn.existsAndNotBlank("KUPON_FAIZ_ORANI"))
			throw new KSPException(ErrorConstants.VD153_errorCode, "Menkul Kıymet Tipi 'S' veya 'D' ise Kupon Faiz Oranı Bilgisi zorunludur ve geçerli olmalıdır.");

		if (kiymetCinsi.equals(OtcConstants.KIYMET_CINSI_SABIT)) {
			if (!(spIn.existsAndNotBlank("KUPON_FAIZ_ORANI") && spIn.existsAndNotBlank("SABIT_KUPONLU_REFERANS_FAIZ")))
				throw new KSPException(ErrorConstants.VD209_errorCode, "Menkul kıymetin cinsi “S=Sabit Kuponlu” ise Kupon faiz oranı, Sabit Kuponlu Referans Faiz alanları dolu olmalıdır.");

			if ((ihracTuru.equals(OtcConstants.IHRAC_TURU_1) || ihracTuru.equals(OtcConstants.IHRAC_TURU_2))
			        && !spIn.getAsString("SABIT_KUPONLU_REFERANS_FAIZ").equals(OtcConstants.REFERANS_FAIZ_SKFDT))
				throw new KSPException(ErrorConstants.VD203_errorCode,
				        "Menkul Kiymetin İhraç Tür Kodu 1 ya da 2 ise ve Menkul Kıymetin Cinsi 'S' ise Sabit Kuponlu Referans Faiz alanı SKFDT olmalıdır.");

			if ((ihracTuru.equals(OtcConstants.IHRAC_TURU_3) || ihracTuru.equals(OtcConstants.IHRAC_TURU_4))
			        && !spIn.getAsString("SABIT_KUPONLU_REFERANS_FAIZ").equals(OtcConstants.REFERANS_FAIZ_SKFBS))
				throw new KSPException(ErrorConstants.VD204_errorCode,
				        "Menkul Kiymetin İhraç Tür Kodu 3 ya da 4 ise ve Menkul Kıymetin Cinsi 'S' ise Sabit Kuponlu Referans Faiz alanı SKFBS olmalıdır.");

			if (spIn.existsAndNotBlank("DEGISKEN_KUPONLU_REFERANS_FAIZ") || spIn.existsAndNotBlank("DEGISKEN_KUPONLU_EK_FAIZ_ORANI"))
				throw new KSPException(ErrorConstants.VD223_errorCode, "Menkul Kıymet Cinsi = S ise  Değişken Kuponlu Referans Faiz ve Değişken Referans Ek Faiz Oranı alanları boş olmalıdır.");
		}
		else if (kiymetCinsi.equals(OtcConstants.KIYMET_CINSI_DEGISKEN)) {
			if (!(spIn.existsAndNotBlank("KUPON_FAIZ_ORANI") && spIn.existsAndNotBlank("DEGISKEN_KUPONLU_REFERANS_FAIZ") && spIn.existsAndNotBlank("DEGISKEN_KUPONLU_EK_FAIZ_ORANI")))
				throw new KSPException(ErrorConstants.VD210_errorCode,
				        "Menkul kıymetin cinsi “D=Değişken Kuponlu” ise Kupon faiz oranı, Değişken  Kuponlu Referans Faiz ve Değişken Referans Ek Faiz Oranı dolu olmalıdır.");

			if ((spIn.getAsString("DEGISKEN_KUPONLU_REFERANS_FAIZ").equals(OtcConstants.REFERANS_FAIZ_SKFBS)
			        || spIn.getAsString("DEGISKEN_KUPONLU_REFERANS_FAIZ").equals(OtcConstants.REFERANS_FAIZ_SKFDT)))
				throw new KSPException(ErrorConstants.VD211_errorCode, "Menkul Kıymetin Cinsi D ise Değişken Kuponlu Referans Faiz alanı 'SKFBS' ya da 'SKFDT' olmamalıdır.");

			if (spIn.existsAndNotBlank("SABIT_KUPONLU_REFERANS_FAIZ"))
				throw new KSPException(ErrorConstants.VD222_errorCode, "Menkul Kıymet Cinsi = D ise Sabit Kuponlu Referans Faiz alanı boş olmalıdır.");
		}
		else if (kiymetCinsi.equals(OtcConstants.KIYMET_CINSI_KUPONSUZ)) {
			if ((spIn.existsAndNotBlank("KUPON_FAIZ_ORANI") || spIn.existsAndNotBlank("SABIT_KUPONLU_REFERANS_FAIZ")
			        || spIn.existsAndNotBlank("DEGISKEN_KUPONLU_REFERANS_FAIZ") || spIn.existsAndNotBlank("DEGISKEN_KUPONLU_EK_FAIZ_ORANI")))
				throw new KSPException(ErrorConstants.VD207_errorCode,
				        "Menkul kıymetin cinsi “K=Kuponsuz” ise Kupon faiz oranı, Sabit Kuponlu Referans Faiz, Değişken  Kuponlu Referans Faiz ve Değişken Referans Ek Faiz Oranı alanları boş olmalıdır.");

			if (!spIn.getAsString("KUPON_ODEME_SIKLIGI").equals("0"))
				throw new KSPException(ErrorConstants.VD208_errorCode, "Menkul Kıymetin Cinsi “K=Kuponsuz” ise Kupon Ödeme Sıklığı alanı '0' olmalıdır.");
		}
	}
}