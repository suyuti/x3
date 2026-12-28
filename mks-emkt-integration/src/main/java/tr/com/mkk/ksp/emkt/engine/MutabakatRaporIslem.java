package tr.com.mkk.ksp.emkt.engine;

import org.apache.commons.lang3.ArrayUtils;

import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class MutabakatRaporIslem {

	private static final String[] emktAlMesajKodlari = new String[] { EmktConstants.MesajKodu_EmktKiymetAktarimIslemi,
			EmktConstants.MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi, EmktConstants.MesajKodu_BildirimMKKEmktKiymetİslemiBildirimi,
			EmktConstants.MesajKodu_BildirimEmktKiymetİslemiBildirimi, EmktConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi,
			EmktConstants.MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi, EmktConstants.MesajKodu_BildirimEmktFaizGeriOdemeBildirimi };
	private static final String[] haberAlMesajKodlari = new String[] { EmktConstants.MesajKodu_HaberGenelAmacliBilgi,
			EmktConstants.MesajKodu_GunlukAkisBildirimi, EmktConstants.MesajKodu_GunSonuKiymetVarlikBildirimi };

	/**
	 * serviceName : EMKT_MUTABAKAT_RAPOR_ISLEM
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_MUTABAKAT_RAPOR_ISLEM)
	public SP emktMutabakatRaporIslem(SP spIn) throws Exception {

		long istemNoEmktAl = 0;
		long istemNoHaberAl = 0;
		int indexHaberAl = 0;
		int indexEmktAl = 0;
		SP messageSP = new SP();
		SP emktAlSP = new SP();
		SP haberAlSP = new SP();
		String mesajKodu = "";
		String today = CacheUtil.getGeneralParamByKeyCode("EMKTAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue();

		try {
			istemNoEmktAl = EmktUtil.getMaxIstemNo(EmktConstants.SERVIS_ADI_EMKTAL, today);
			istemNoEmktAl++;
			istemNoHaberAl = EmktUtil.getMaxIstemNo(EmktConstants.SERVIS_ADI_HABERAL, today);
			istemNoHaberAl++;
			messageSP.put("MUTABAKAT_RAPOR_TARIH",
					spIn.existsAndNotEmpty("MUTABAKAT_RAPOR_TARIH") ? spIn.getAsString("MUTABAKAT_RAPOR_TARIH") : new MKKDateTime(true).toDateString());
			messageSP.setServiceName(MksServiceEnum.KAS_MUTABAKAT_RAPOR_AL);
			messageSP = ServiceExecuter.executeInNewTx(messageSP);

			spIn.put(KSPConstants.JOB_QUERY_SIZE, messageSP.getSize("KAS_RESPONSE_LIST"));

			for (int k = 0; k < messageSP.getSize("KAS_RESPONSE_LIST"); k++) {

				mesajKodu = messageSP.get("KAS_RESPONSE_LIST", k, "MESAJ_KODU").toString();

				if (ArrayUtils.contains(haberAlMesajKodlari, mesajKodu)) {

					haberAlSP.put("KAS_RESPONSE_LIST", indexHaberAl, "MESAJ_KODU", mesajKodu);
					haberAlSP.put("KAS_RESPONSE_LIST", indexHaberAl, "HEADER_SP", messageSP.getAsString("KAS_RESPONSE_LIST", k, "HEADER_SP"));
					haberAlSP.put("KAS_RESPONSE_LIST", indexHaberAl, "BODY_SP", messageSP.getAsString("KAS_RESPONSE_LIST", k, "BODY_SP"));
					indexHaberAl++;
				}
				else if (ArrayUtils.contains(emktAlMesajKodlari, mesajKodu)) {

					emktAlSP.put("KAS_RESPONSE_LIST", indexEmktAl, "MESAJ_KODU", mesajKodu);
					emktAlSP.put("KAS_RESPONSE_LIST", indexEmktAl, "HEADER_SP", messageSP.getAsString("KAS_RESPONSE_LIST", k, "HEADER_SP"));
					emktAlSP.put("KAS_RESPONSE_LIST", indexEmktAl, "BODY_SP", messageSP.getAsString("KAS_RESPONSE_LIST", k, "BODY_SP"));
					indexEmktAl++;
				}
			}

			if (!haberAlSP.isEmpty()) {
				haberAlSP.put("ISTEM_NO", String.valueOf(istemNoHaberAl));
				haberAlSP.setServiceName(MksServiceEnum.KAS_PROCESS_SINGLE_MESSAGE);
				ServiceExecuter.executeInNewTx(haberAlSP);
			}

			if (!emktAlSP.isEmpty()) {
				emktAlSP.put("ISTEM_NO", String.valueOf(istemNoEmktAl));
				emktAlSP.setServiceName(MksServiceEnum.EMKTAL_PROCESS_SINGLE_MESSAGE);
				ServiceExecuter.executeInNewTx(emktAlSP);
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "EMKTAL ISLEM BULUNAMADI!");
			}

		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return null;
	}

}