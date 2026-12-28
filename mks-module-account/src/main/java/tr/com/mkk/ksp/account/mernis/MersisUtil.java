package tr.com.mkk.ksp.account.mernis;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.orm.Mersis;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Mersis işlemlerinde kullanılan fonksiyonları içerir.
 * 
 * @author merden
 */
@Component(name = MksComponent.Account)
public class MersisUtil implements KSPConstants {

	private static int ERR_SUCCESS = 0;
	private static int ERR_SYSTEM = 9999;
	private static int SORGU_TIPI_MERSIS = 2;

	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MEMBER_MERSIS_INFO)
	public static SP getMemberMersisInfo(SP spIn) throws KSPException {
		try {
			String taxNo = spIn.existsAndNotBlank("TAX_NO") ? spIn.getAsString("TAX_NO") : null;
			String mersisNo = spIn.existsAndNotBlank("MERSIS_NO") ? spIn.getAsString("MERSIS_NO") : null;
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String senderMemberId = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE);

			SP mersisInfoList = MersisUtil.mersisFirmaAramaSorguDP(senderMemberId, messageOid, mersisNo, taxNo);

			// Log mersis data
			MersisUtil.insertMersisInfoList(mersisInfoList);

			// Select suitable record
			return getSuitableMemberMersisInfo(mersisInfoList);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MEMBER_MERSIS_INFO_FROM_MERSIS_TABLE)
	public static SP getMemberMersisInfoFromTable(SP spIn) throws KSPException {
		try {
			String mersisNo = spIn.existsAndNotBlank("MERSIS_NO") ? spIn.getAsString("MERSIS_NO") : null;

			Mersis mersis = null;
			if (mersisNo != null)
				mersis = getMersisObjByNo(mersisNo);

			if (mersis != null) {
				SP mersisSP = new SP();
				mersisSP.put("MERSIS_NO", mersis.getMersisNo());
				mersisSP.put("UNVANI", mersis.getUnvani());
				return mersisSP;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static String getMersisByNo(String mersisNo) throws KSPException {
		Session session;
		try {
			session = HibernateUtil.getSession();
			Query<String> query = session.createQuery("select m.objid from Mersis m where m.mersisNo = :mersisNo ");
			query.setParameter("mersisNo", mersisNo);
			@SuppressWarnings("unchecked")
			List<String> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static Mersis getMersisObjByNo(String mersisNo) throws KSPException {
		Session session;
		try {
			session = HibernateUtil.getSession();
			Query<Mersis> query = session.createQuery("select m.objid from Mersis m where m.mersisNo = :mersisNo ");
			query.setParameter("mersisNo", mersisNo);
			@SuppressWarnings("unchecked")
			List<Mersis> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static void insertOrUpdateMersis(String mersisOid, SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Mersis mersis = null;

			Mersis mersisOld = null;

			if (mersisOid != null) {
				mersis = session.get(Mersis.class, mersisOid);
				mersisOld = mersis;
			}
			else
				mersis = new Mersis();

			if (spIn.existsKey("ADRES"))
				mersis.setAdres(spIn.getAsString("ADRES"));

			if (spIn.existsKey("ADRES_IL"))
				mersis.setAdresIl(spIn.getAsString("ADRES_IL"));

			if (spIn.existsKey("ADRES_ILCE"))
				mersis.setAdresIlce(spIn.getAsString("ADRES_ILCE"));

			if (spIn.existsKey("DURUMU"))
				mersis.setDurumu(spIn.getAsString("DURUMU"));

			if (spIn.existsKey("ESKI_MERSIS_NO"))
				mersis.setEskiMersisNo(spIn.getAsString("ESKI_MERSIS_NO"));

			if (spIn.existsKey("FIRMA_NEVI_GRUP"))
				mersis.setFirmaNeviGrup(spIn.getAsString("FIRMA_NEVI_GRUP"));

			if (spIn.existsKey("KAPANIS_TARIHI"))
				mersis.setKapanisTarihi(spIn.getAsString("KAPANIS_TARIHI"));

			if (spIn.existsKey("MERKEZ_MI_SUBE_MI"))
				mersis.setMerkezMiSubeMi(spIn.getAsString("MERKEZ_MI_SUBE_MI"));

			if (spIn.existsKey("MERSIS_NO"))
				mersis.setMersisNo(spIn.getAsString("MERSIS_NO"));

			if (spIn.existsKey("SICIL_NO"))
				mersis.setSicilNo(spIn.getAsString("SICIL_NO"));

			if (spIn.existsKey("TESCIL_TARIHI"))
				mersis.setTescilTarihi(spIn.getAsString("TESCIL_TARIHI"));

			if (spIn.existsKey("TSM"))
				mersis.setTsm(spIn.getAsString("TSM"));

			if (spIn.existsKey("UNVANI"))
				mersis.setUnvani(spIn.getAsString("UNVANI"));

			if (spIn.existsKey("VERGI_DAIRESI"))
				mersis.setVergiDairesi(spIn.getAsString("VERGI_DAIRESI"));

			if (spIn.existsKey("VERGI_DAIRESI_KODU"))
				mersis.setVergiDairesiKodu(spIn.getAsString("VERGI_DAIRESI_KODU"));

			if (spIn.existsKey("VERGI_NO"))
				mersis.setVergiNo(spIn.getAsString("VERGI_NO"));

			if (mersis.getMersisNo() == null)
				mersis.setMersisStat(KSPConstants.MERSIS_SORGU_MERSIS_NO_NULL);
			else {
				if (mersisOid != null && !mersisOld.equals(mersis))
					mersis.setMersisStat(KSPConstants.MERSIS_SORGU_GUNCELLEME);
				else
					mersis.setMersisStat(KSPConstants.MERSIS_SORGU_GIRIS);
			}

			session.saveOrUpdate(mersis);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public static void insertMersisInfoList(SP mersisListInfo) throws KSPException {
		try {
			for (int i = 0; i < mersisListInfo.getSize("LIST"); i++) {
				SP mersisSP = new SP().putAll(mersisListInfo.getRow("LIST", i));
				MersisUtil.insertOrUpdateMersis(getMersisByNo(mersisSP.getAsString("MERSIS_NO")), mersisSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/*
	 * Ek bilgi:
	 * 
	 * aranacakYer 1 Mersis No 2 Vergi No 3 Sicil No 4 Firma Unvanı
	 * 
	 * aramaSekli 1 VE ile arama 2 VEYA ile arama
	 * 
	 * merkezSubeTumu 0 Tümü 1 Merkez 2 Şube
	 */
	public static SP mersisFirmaAramaSorguDP(String mbrId, String msgIdOid, String mersisNo, String vknNo) throws KSPException {
		SP reqSP = new SP();
		String response = "";
		try {

			if (mersisNo != null) {
				reqSP.put("ARANAN_KELIME", mersisNo);
				reqSP.put("ARANACAK_YER", "1");
				vknNo = "0";

			}
			else if (vknNo != null) {
				reqSP.put("ARANAN_KELIME", vknNo);
				reqSP.put("ARANACAK_YER", "2");
				mersisNo = "0";
			}
			else {
				throw new KSPException(ErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { "ARANAN_KELIME" });
			}
			reqSP.put("ARAMA_SEKLI", "1");
			reqSP.put("IL_KODU", "0");
			reqSP.put("ILCE_KODU", "0");
			reqSP.put("FIRMA_TURU", "0");
			reqSP.put("FIRMA_DURUMU", "0");
			reqSP.put("MERKEZ_SUBE_TUMU", "0");
			reqSP.put("SAYFA_BOYUTU", "50");
			reqSP.put("SAYFA_NO", "1");

			reqSP.setServiceName(MksServiceEnum.OI_MERSIS_FIRMA_ARAMA_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.mersis.FirmaAramaResponse firmaAramaResponse = XmlUtil.unmarshallerForMersis(tr.com.mkk.mersis.FirmaAramaResponse.class, response);
			JsonArray jsonArray = new JsonParser().parse(firmaAramaResponse.getJSONString().getValue()).getAsJsonArray();
			int i = 0;
			SP resultSP = new SP();
			for (JsonElement jsonElement : jsonArray) {
				JsonObject json = jsonElement.getAsJsonObject();
				resultSP.put("LIST", i, "UNVANI", json.get("Unvani").getAsString().trim());
				resultSP.put("LIST", i, "FIRMA_NEVI_GRUP", json.get("FirmaNeviGrup").getAsString().trim());
				resultSP.put("LIST", i, "MERSIS_NO", json.get("MersisNo").getAsString().trim());
				resultSP.put("LIST", i, "ESKI_MERSIS_NO", json.get("EskiMersisNo").getAsString().trim());
				resultSP.put("LIST", i, "SICIL_NO", json.get("SicilNo").getAsString().trim());
				resultSP.put("LIST", i, "VERGI_NO", json.get("VergiNo").getAsString().trim());
				resultSP.put("LIST", i, "DURUMU", json.get("Durumu").getAsString().trim());
				resultSP.put("LIST", i, "MERKEZ_MI_SUBE_MI", json.get("MerkezMiSubeMi").getAsString().trim());
				resultSP.put("LIST", i, "TESCIL_TARIHI", json.get("TescilTarihi").getAsString().trim());
				resultSP.put("LIST", i, "KAPANIS_TARIHI", json.get("KapanisTarihi").getAsString().trim());
				resultSP.put("LIST", i, "VERGI_DAIRESI", json.get("VergiDairesi").getAsString().trim());
				resultSP.put("LIST", i, "VERGI_DAIRESI_KODU", json.get("VergiDairesiKodu").getAsString().trim());
				resultSP.put("LIST", i, "TSM", json.get("TSM").getAsString().trim());
				resultSP.put("LIST", i, "ADRES", json.get("Adres").getAsString().trim());
				resultSP.put("LIST", i, "ADRES_IL", json.get("AdresIl").getAsString().trim());
				resultSP.put("LIST", i, "ADRES_ILCE", json.get("AdresIlce").getAsString().trim());
				i++;
			}
			callMersisLog(vknNo, mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SUCCESS), null);
			return resultSP;

		}
		catch (Exception e) {
			callMersisLog(vknNo, mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SYSTEM), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP mersisFirmaSermayeBilgisiSorguDP(String mbrId, String msgIdOid, String mersisNo) throws KSPException {
		SP reqSP = new SP();
		String response = "";
		try {

			reqSP.put("MERSIS_NO", mersisNo);
			reqSP.setServiceName(MksServiceEnum.OI_MERSIS_FIRMA_SERMAYE_BILGISI_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.mersis.FirmaSermayeBilgisiResponse firmaSermayeBilgisiResponse = XmlUtil.unmarshallerForMersis(tr.com.mkk.mersis.FirmaSermayeBilgisiResponse.class, response);

			JsonArray jsonArray = new JsonParser().parse(firmaSermayeBilgisiResponse.getJSONString().getValue()).getAsJsonArray();
			int i = 0;
			SP resultSP = new SP();
			for (JsonElement jsonElement : jsonArray) {
				JsonObject json = jsonElement.getAsJsonObject();
				resultSP.put("LIST", i, "ORTAK_ADI", json.get("OrtakAdi").getAsString().trim());
				resultSP.put("LIST", i, "ORTAKLIK_TURU", json.get("OrtaklikTuru").getAsString().trim());
				resultSP.put("LIST", i, "KIMLIK_NO", json.get("KimlikNo").getAsString().trim());
				resultSP.put("LIST", i, "VERGI_NO", json.get("VergiNo").getAsString().trim());
				resultSP.put("LIST", i, "ORTAGIN_TOPLAM_SERMAYESI", json.get("OrtaginToplamSermayesi").getAsString().trim());
				resultSP.put("LIST", i, "NAMA_YAZILI_HISSE_SENEDI", json.get("NamaYaziliHisseAdedi").getAsString().trim());
				i++;
			}
			callMersisLog(mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SUCCESS), null);
			return resultSP;

		}
		catch (Exception e) {
			callMersisLog(mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SYSTEM), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP mersisFirmaOrtakBilgisiSorguDP(String mbrId, String msgIdOid, String mersisNo) throws KSPException {
		SP reqSP = new SP();
		String response = "";
		try {

			reqSP.put("MERSIS_NO", mersisNo);
			reqSP.setServiceName(MksServiceEnum.OI_MERSIS_FIRMA_ORTAK_BILGISI_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.mersis.FirmaOrtakBilgisiResponse firmaOrtakBilgisiResponse = XmlUtil.unmarshallerForMersis(tr.com.mkk.mersis.FirmaOrtakBilgisiResponse.class, response);
			JsonArray jsonArray = new JsonParser().parse(firmaOrtakBilgisiResponse.getJSONString().getValue()).getAsJsonArray();
			int i = 0;
			SP resultSP = new SP();
			for (JsonElement jsonElement : jsonArray) {
				JsonObject json = jsonElement.getAsJsonObject();
				resultSP.put("LIST", i, "ADI_SOYADI", json.get("AdiSoyadi").getAsString().trim());
				resultSP.put("LIST", i, "ORTAKLIK_TIPI", json.get("OrtaklikTipi").getAsString().trim());
				resultSP.put("LIST", i, "UYRUGU", json.get("Uyrugu").getAsString().trim());
				resultSP.put("LIST", i, "TCKIMLIK_NO_MERSIS_NO", json.get("TCKimlikNoMersisNo").getAsString().trim());
				resultSP.put("LIST", i, "PASAPORT_NO", json.get("PasaportNo").getAsString().trim());
				resultSP.put("LIST", i, "VERGI_NUMARASI", json.get("VergiNumarasi").getAsString().trim());
				resultSP.put("LIST", i, "BASLANGIC_TARIHI", json.get("BaslangicTarihi").getAsString().trim());
				resultSP.put("LIST", i, "BITIS_TARIHI", json.get("BitisTarihi").getAsString().trim());
				i++;
			}
			callMersisLog(mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SUCCESS), null);
			return resultSP;

		}
		catch (Exception e) {
			callMersisLog(mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SYSTEM), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP mersisTemsilciBilgisiSorguDP(String mbrId, String msgIdOid, String mersisNo) throws KSPException {
		SP reqSP = new SP();
		String response = "";
		try {
			reqSP.put("MERSIS_NO", mersisNo);
			reqSP.setServiceName(MksServiceEnum.OI_MERSIS_FIRMA_TEMSILCI_BILGISI_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.mersis.FirmaTemsilciBilgisiResponse firmaTemsilciBilgisiResponse = XmlUtil.unmarshallerForMersis(tr.com.mkk.mersis.FirmaTemsilciBilgisiResponse.class, response);
			JsonArray jsonArray = new JsonParser().parse(firmaTemsilciBilgisiResponse.getJSONString().getValue()).getAsJsonArray();
			int i = 0;
			SP resultSP = new SP();
			for (JsonElement jsonElement : jsonArray) {
				JsonObject json = jsonElement.getAsJsonObject();
				resultSP.put("LIST", i, "ADI_SOYAD_UNVAN", json.get("AdSoyadUnvan").getAsString().trim());
				resultSP.put("LIST", i, "KIMLIK_NO", json.get("KimlikNo").getAsString().trim());
				resultSP.put("LIST", i, "PASAPORT_NO", json.get("PasaportNo").getAsString().trim());
				resultSP.put("LIST", i, "KISI_TIPI", json.get("KisiTipi").getAsString().trim());
				resultSP.put("LIST", i, "ADINA_HARAKET_EDEN_KISI", json.get("AdinaHareketEdenKisi").getAsString().trim());
				resultSP.put("LIST", i, "ADINA_HARAKET_EDEN_KISI_KIMLIK_NO", json.get("AdinaHareketEdenKisiKimlikNo").getAsString().trim());
				resultSP.put("LIST", i, "ADINA_HARAKET_EDEN_KISI_PASAPORT_NO", json.get("AdinaHareketEdenKisiPasaportNo").getAsString().trim());
				resultSP.put("LIST", i, "UYRUGU", json.get("Uyrugu").getAsString().trim());
				resultSP.put("LIST", i, "YETKI_SURESI_GUN", json.get("YetkiSuresiGun").getAsString().trim());
				resultSP.put("LIST", i, "YETKI_SURESI_AY", json.get("YetkiSuresiAy").getAsString().trim());
				resultSP.put("LIST", i, "YETKI_SURESI_YIL", json.get("YetkiSuresiYil").getAsString().trim());
				resultSP.put("LIST", i, "SINIRSIZ_MI", json.get("SinirsizMi").getAsString().trim());
				resultSP.put("LIST", i, "TEMSIL_YETKI_SEKLI", json.get("TemsilYetkiSekli").getAsString().trim());
				resultSP.put("LIST", i, "BASLANGIC_TARIHI", json.get("BaslangicTarihi").getAsString().trim());
				resultSP.put("LIST", i, "BITIS_TARIHI", json.get("BitisTarihi").getAsString().trim());
				resultSP.put("LIST", i, "AKTIF_PASIF", json.get("AktifPasif").getAsString().trim());
				i++;
			}
			callMersisLog(mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SUCCESS), null);
			return resultSP;

		}
		catch (Exception e) {
			callMersisLog(mersisNo, 1, mbrId, msgIdOid, response, String.valueOf(ERR_SYSTEM), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static void callMersisLog(String mersisNo, int orderCount, String mbrId, String msgOid, String response, String result, String errorReason) {

		callMersisLog("0", mersisNo, orderCount, mbrId, msgOid, response, result, errorReason);
	}

	public static void callMersisLog(String vkn, String mersisNo, int orderCount, String mbrId, String msgOid, String response, String result, String errorReason) {

		try {
			SP spin = new SP();
			spin.put("TAX_NO", vkn);
			spin.put("MERSIS_NO", mersisNo);
			spin.put("MBR_ID", mbrId);
			spin.put("MSG_ID_OID", msgOid);
			spin.put("OP_STAT", result);
			spin.put("ORDER_COUNT", orderCount);
			spin.put("QUERY_RESPONSE", response);
			spin.put("QUERY_TYPE", SORGU_TIPI_MERSIS);
			spin.put("ERROR_REASON", String.valueOf(errorReason == null ? "" : errorReason));
			spin.setServiceName(MksServiceEnum.ACCOUNT_CREATE_MALIYE_INQUIRY_LOG);
			ServiceExecuter.executeInQueueNewTx(spin, JMSConstants.WEBLOGIC_JMS_MERNIS_MALIYE_LOG_QUEUE);
		}
		catch (KSPException kspe) {
			MkkLogger.log(MkkLevel.WARN, null, kspe);
		}
	}

	@SuppressWarnings("unchecked")
	private static SP getSuitableMemberMersisInfo(SP mersisInfoList) throws KSPException {
		int mersisIndex = 0;
		for (int i = 0; i < mersisInfoList.getSize("LIST"); i++) {
			if (mersisInfoList.getAsString("LIST", i, "MERKEZ_MI_SUBE_MI").equals(MersisConstants.CENTER) 
					&& mersisInfoList.getAsString("LIST", i, "DURUMU").equals(MersisConstants.ACTIVE)) {
				mersisIndex = i;
				break;
			}
		}

		SP spOut = new SP();
		spOut.putAll(mersisInfoList.getRow("LIST", mersisIndex));

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.UPDATE_INVESTOR_BY_MERSIS_ONLINE_ENGINE)
	public static SP updateInvestorMersisEngine(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<Investor> query = session
					.createQuery("select inv from Investor inv where inv.foreignFlg = :foreignFlg and inv.gercekTuzel = :gercekTuzel and inv.taxNo is not null and inv.mersis is null and inv.mersisStat is null ");
			query.setParameter("foreignFlg", KSPConstants.UYRUK_YERLI);
			query.setParameter("gercekTuzel", KSPConstants.KIMLIK_TUZEL);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			@SuppressWarnings("unchecked")
			List<Investor> list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			SP mersisSP = new SP();
			mersisSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER_MERSIS_INFO);
			mersisSP.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, KSPConstants.MKK_CODE);
			mersisSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, "0");
			String taxNo = "";
			for (Investor investor : list) {
				try {
					taxNo = investor.getTaxNo();
					mersisSP.put("TAX_NO", taxNo);
					SP updateSP = new SP(ServiceExecuter.executeInNewTx(mersisSP));
					updateSP.put("OBJID", investor.getObjid());
					updateSP.setServiceName(MksServiceEnum.UPDATE_INVESTOR_BY_MERSIS_ONLINE);
					ServiceExecuter.executeInNewTx(updateSP);
					investor.setMersisStat(KSPConstants.MERSIS_SORGULANDI);
					session.update(investor);
				}
				catch (Exception e) {
					investor.setMersisStat(KSPConstants.MERSIS_SORGU_HATALI);
					session.update(investor);
					MkkLogger.log(MkkLevel.WARN, "MersisUtil >> updateInvestorMersisEngine >> UPDATE_INVESTOR_BY_MERSIS_ONLINE_ENGINE sorgulama hata aldi, VKN: " + taxNo, e);
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@MksService(serviceName = MksServiceEnum.UPDATE_INVESTOR_BY_MERSIS_ONLINE)
	public static SP updateInvestorMersis(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Investor investor = session.get(Investor.class, spin.getAsString("OBJID"));
			if (spin.existsAndNotBlank("MERSIS_NO")) {
				String entryMsgOid = "0";

				String mersisOld = investor.getMersis();
				String mersisTitleOld = investor.getMersisTitle();

				investor.setMersis(spin.getAsString("MERSIS_NO"));
				investor.setMersisTitle(spin.getAsString("UNVANI"));
				session.update(investor);
				session.flush();

				InvestorUpdate investorUpdate = new InvestorUpdate();
				investorUpdate.setForeignFlg(investor.getForeignFlg());
				investorUpdate.setGercekTuzel(investor.getGercekTuzel());
				investorUpdate.setMbrIdOid(new MemberModel().findByMbrId(KSPConstants.MKK_CODE));
				investorUpdate.setMernis(investor.getMernis());
				investorUpdate.setMsgIdOid(entryMsgOid);

				investorUpdate.setNewMersis(investor.getMersis());
				investorUpdate.setNewMersisTitle(investor.getMersisTitle());

				investorUpdate.setOldMersis(mersisOld);
				investorUpdate.setOldMersisTitle(mersisTitleOld);

				investorUpdate.setRegNoOid(investor);
				investorUpdate.setStatusCode(KSPConstants.DEGISIKLIK_TAMAM);
				session.save(investorUpdate);
				session.flush();

				InvLogOperation logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_UPDATE_INVESTOR_ENGINE);
				MbrUser logMbrUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);
				if (AccountUtil.isValueChanged(mersisOld, investor.getMersis())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERSIS);
					AccountUtil.createInvLog(entryMsgOid, logMbrUser.getObjid(), logMbrUser.getObjid(), investor, null, updatedFieldRegNo, mersisOld,
							investor.getMersis(), logOp);
				}
				if (AccountUtil.isValueChanged(mersisTitleOld, investor.getMersisTitle())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERSIS_TITLE);
					AccountUtil.createInvLog(entryMsgOid, logMbrUser.getObjid(), logMbrUser.getObjid(), investor, null, updatedFieldRegNo, mersisTitleOld,
							investor.getMersisTitle(), logOp);
				}
			}
			else {
				investor.setMersisStat(KSPConstants.MERSIS_SORGU_MERSIS_NO_NULL);
				session.update(investor);
				session.flush();
				MkkLogger.log(MkkLevel.WARN, "MersisUtil >> updateInvestorMersis >> OBJID: " + spin.getAsString("OBJID") + " icin mersis bilgisi alinamadi!");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

}