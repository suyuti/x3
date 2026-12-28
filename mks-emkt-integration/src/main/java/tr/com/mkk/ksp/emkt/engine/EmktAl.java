package tr.com.mkk.ksp.emkt.engine;

import org.apache.commons.lang3.ArrayUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTDetay;
import tr.com.mkk.ksp.emkt.orm.EMKTGelen;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class EmktAl {

	private static final String[] mesajKodlari = new String[] { EmktConstants.MesajKodu_EmktKiymetAktarimIslemi, EmktConstants.MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi, EmktConstants.MesajKodu_BildirimMKKEmktKiymetİslemiBildirimi, EmktConstants.MesajKodu_BildirimEmktKiymetİslemiBildirimi, EmktConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi, EmktConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi, EmktConstants.MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi, EmktConstants.MesajKodu_BildirimEmktFaizGeriOdemeBildirimi };

	/**
	 * EMKT 2.0 EmktAl Servisini çağıran motor yapısıdır
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKTAL_PROCESS_MESSAGES)
	public SP process(SP spIn) throws KSPException {
		long istemNo = 0;
		SP messageSP = new SP();
		String today = CacheUtil.getGeneralParamByKeyCode("EMKTAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue();
		boolean bekleyenMesaj = true;
		int countMessageRead = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("EMKTAL_ISTEMNO_OKUMA_SAYISI", "1").getKeyValue());
		int maxCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
		int index = 1;
		try {
			istemNo = EmktUtil.getMaxIstemNo(EmktConstants.SERVIS_ADI_EMKTAL, today);
			istemNo++;
			while (bekleyenMesaj) {
				try {
					messageSP.clear();
					messageSP.setServiceName(MksServiceEnum.KAS_EMKT_AL);
					messageSP.put("ISTEM_NO", String.valueOf(istemNo));
					messageSP.put("ISTENEN_MESAJ_SAYISI", String.valueOf(countMessageRead));
					MkkLogger.log(MkkLevel.INFO, "IstemNo : " + String.valueOf(istemNo) + " sorgulaniyor!");
					messageSP = ServiceExecuter.executeInNewTx(messageSP);
					MkkLogger.log(MkkLevel.INFO, "IstemNo : " + String.valueOf(istemNo) + " cevap geldi!");
					bekleyenMesaj = messageSP.getAsString("BEKLEYEN_MESAJ").equals("1") ? true : false;
					messageSP.put("ISTEM_NO", String.valueOf(istemNo));
					if (bekleyenMesaj)
						istemNo = Long.parseLong(messageSP.getAsString("BEKLENEN_ISTEM_NO"));
					messageSP.setServiceName(MksServiceEnum.EMKTAL_PROCESS_SINGLE_MESSAGE);
					ServiceExecuter.executeInNewTx(messageSP);
					index = index + countMessageRead;
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN,
							"IstemNo : " + String.valueOf(istemNo) + " islenirken alinan hata : " + Tools.stackTraceToString(ex));
					messageSP.put("ISTEM_NO", String.valueOf(istemNo));
					if (ex instanceof KSPException) {
						if (((KSPException) ex).getCode().equals(ErrorConstants.EMS01_errorCode)
								|| ((KSPException) ex).getCode().equals(ErrorConstants.SP002_errorCode)) {
							MkkLogger.log(MkkLevel.INFO,
									"IstemNo : " + String.valueOf(istemNo) + " islenirken sistem hatasi alindi motordan cikiliyor");
							EmktUtil.makeNotification(
									new SP().put("ISTEM_NO", String.valueOf(istemNo)).put("ERROR_CODE", ErrorConstants.EMS01_errorCode),
									ErrorConstants.EMS01_errorCode, String.valueOf(istemNo), "0", KSPConstants.TCMB_CODE,
									EmktConstants.EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR, KSPConstants.EMKT, "EMKTAL_" + String.valueOf(istemNo), true);
							break;
						}
						else {
							messageSP.put("ERROR_CODE", ((KSPException) ex).getCode());
							messageSP.put("ERROR_DESC", ((KSPException) ex).getMessage());
						}
					}
					else
						messageSP.put("ERROR_CODE", new KSPException(ex).getCode());
					messageSP.setServiceName(MksServiceEnum.EMKTAL_PROCESS_ERRONEOUS_MESSAGE);
					ServiceExecuter.executeInNewTx(messageSP);
					istemNo++;
					index++;
				}
				if (index > maxCount)
					break;
			}

			spIn.put(KSPConstants.JOB_QUERY_SIZE, index);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return null;
	}

	/**
	 * EMKT 2.0 ADUP EmktAl Servisi
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ADUP_EMKTAL_PROCESS_MESSAGES)
	public SP processAdup(SP spIn) throws KSPException {
		long istemNo = 0;
		SP messageSP = new SP();
		String today = CacheUtil.getGeneralParamByKeyCode("EMKTAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue();
		try {
			istemNo = EmktUtil.getMaxIstemNo(EmktConstants.SERVIS_ADI_EMKTAL, today);
			istemNo++;
			try {
				messageSP.setServiceName(MksServiceEnum.KAS_ADUP_EMKT_AL);
				messageSP = ServiceExecuter.executeInNewTx(messageSP);
				messageSP.put("ISTEM_NO", String.valueOf(istemNo));
				messageSP.setServiceName(MksServiceEnum.EMKTAL_PROCESS_SINGLE_MESSAGE);
				ServiceExecuter.executeInNewTx(messageSP);
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, "IstemNo : " + String.valueOf(istemNo) + " islenirken alinan hata : " + Tools.stackTraceToString(ex));
				messageSP.put("ISTEM_NO", String.valueOf(istemNo));
				if (ex instanceof KSPException) {
					if (((KSPException) ex).getCode().equals(ErrorConstants.EMS01_errorCode)
							|| ((KSPException) ex).getCode().equals(ErrorConstants.SP002_errorCode)) {
						MkkLogger.log(MkkLevel.INFO, "IstemNo : " + String.valueOf(istemNo) + " islenirken sistem hatasi alindi motordan cikiliyor");
						EmktUtil.makeNotification(new SP().put("ISTEM_NO", String.valueOf(istemNo)).put("ERROR_CODE", ErrorConstants.EMS01_errorCode),
								ErrorConstants.EMS01_errorCode, String.valueOf(istemNo), "0", KSPConstants.TCMB_CODE,
								EmktConstants.EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR, KSPConstants.EMKT, "EMKTAL_" + String.valueOf(istemNo), true);
					}
					else {
						messageSP.put("ERROR_CODE", ((KSPException) ex).getCode());
						messageSP.put("ERROR_DESC", ((KSPException) ex).getMessage());
					}
				}
				else
					messageSP.put("ERROR_CODE", new KSPException(ex).getCode());
				messageSP.setServiceName(MksServiceEnum.EMKTAL_PROCESS_ERRONEOUS_MESSAGE);
				ServiceExecuter.executeInNewTx(messageSP);
			}

		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return null;
	}

	/**
	 * EMKT 2.0 EmktAl Servisini belirli istemNo için çağırır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKTAL_PROCESS_REQUEST_NO)
	public SP processForRequestNo(SP spIn) throws KSPException {
		SP messageSP = new SP();
		String istemNo = spIn.getAsString("ISTEM_NO");
		String istenenMesajSayisi = spIn.existsAndNotBlank("ISTENEN_MESAJ_SAYISI") ? spIn.getAsString("ISTENEN_MESAJ_SAYISI") : "1";
		messageSP.setServiceName(MksServiceEnum.KAS_EMKT_AL);
		messageSP.put("ISTEM_NO", istemNo);
		messageSP.put("ISTENEN_MESAJ_SAYISI", istenenMesajSayisi);
		messageSP = ServiceExecuter.executeInNewTx(messageSP);
		messageSP.put("ISTEM_NO", String.valueOf(istemNo));
		messageSP.setServiceName(MksServiceEnum.EMKTAL_PROCESS_SINGLE_MESSAGE);
		ServiceExecuter.execute(messageSP);
		return messageSP;
	}

	/**
	 * EMKT 2.0 EmktAl mesaj içeriğini işleyen servis
	 * 
	 * @param messageSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKTAL_PROCESS_SINGLE_MESSAGE)
	public SP processSingleMessage(SP messageSP) throws KSPException {
		Session session = null;
		String messageStatus = EmktConstants.OP_STAT_NEW_ENTRY;
		try {
			session = HibernateUtil.getSession();
			SP bodySP = null;
			SP headerSP = null;

			for (int i = 0; i < messageSP.getSize("KAS_RESPONSE_LIST"); i++) {

				bodySP = new SP().imposeFromXML(messageSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP"));
				headerSP = new SP().imposeFromXML(messageSP.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP"));

				if (!EmktUtil.existsSorguNo(EmktConstants.SERVIS_ADI_EMKTAL,
						MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseDateSlashFormattedString(headerSP.getAsString("TARIH"))),
						bodySP.getAsString("SORGU_NUMARASI"), headerSP.getAsString("GONDEREN_KATILIMCI_KODU"))) {
					EMKTGelen gelen = new EMKTGelen();
					gelen.setAlanKatilimciKodu(headerSP.getAsString("ALAN_KATILIMCI_KODU"));
					gelen.setAlanSubeKodu(headerSP.getAsString("ALAN_SUBE_KODU"));
					gelen.setDurum(ArrayUtils.contains(mesajKodlari, messageSP.getAsString("KAS_RESPONSE_LIST", i, "MESAJ_KODU")) ? messageStatus
							: EmktConstants.OP_SERVICE_NOT_DEFINED);
					gelen.setGirisZamani(headerSP.getAsString("GIRIS_ZAMANI"));
					gelen.setGonderenKatilimciKodu(headerSP.getAsString("GONDEREN_KATILIMCI_KODU"));
					gelen.setGonderenSubeKodu(headerSP.getAsString("GONDEREN_SUBE_KODU"));
					gelen.setIslemZamani(headerSP.getAsString("ISLEM_ZAMANI"));
					gelen.setIstemNumarasi(Integer.parseInt(messageSP.getAsString("ISTEM_NO")));
					gelen.setMesajKodu(messageSP.getAsString("KAS_RESPONSE_LIST", i, "MESAJ_KODU"));
					gelen.setOncelik(headerSP.getAsString("ONCELIK"));
					gelen.setSorguNumarasi(bodySP.getAsString("SORGU_NUMARASI"));
					gelen.setServisAdi(EmktConstants.SERVIS_ADI_EMKTAL);
					gelen.setTarih(MKKDateTimeUtil.parseDateSlashFormattedString(headerSP.getAsString("TARIH")));
					gelen.setServisParametre(HibernateUtil.stringToClob(messageSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP")));
					session.save(gelen);
					session.flush();

					/**
					 * EMKTSorgu servisi çağırılacak EMKT_DETAY tablosu doldurulacaktır.
					 */
					if (messageSP.getAsString("KAS_RESPONSE_LIST", i, "MESAJ_KODU")
							.equals(EmktConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi)) {

						SP detaySP = new SP();
						String mesajKodu = "";
						detaySP.put("KIYMET_KODU", bodySP.getAsString("KIYMET_KODU"));
						if (bodySP.getAsString("GUNCELLENEN_VERI_TURU").equals(EmktConstants.VERI_GUNCELLEME_KIYMET)) {
							detaySP.setServiceName(MksServiceEnum.KAS_EMKT_KIYMET_BILGI_SORGU);
							mesajKodu = EmktConstants.MesajKodu_KiymetBilgisiSorgusu;
						}
						else if (bodySP.getAsString("GUNCELLENEN_VERI_TURU").equals(EmktConstants.VERI_GUNCELLEME_KUPON)) {
							detaySP.setServiceName(MksServiceEnum.KAS_EMKT_KUPON_BILGI_SORGU);
							mesajKodu = EmktConstants.MesajKodu_KuponBilgisiSorgusu;
						}
						else if (bodySP.getAsString("GUNCELLENEN_VERI_TURU").equals(EmktConstants.VERI_GUNCELLEME_RESMI_FIYAT)) {
							detaySP.setServiceName(MksServiceEnum.KAS_EMKT_KIYMET_RESMIFIYAT_BILGI_SORGU);
							mesajKodu = EmktConstants.MesajKodu_KiymetResmiFiyatBilgisiSorgusu;
						}
						else {
							MkkLogger.log(MkkLevel.INFO,
									"TARIH : "
											+ MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseDateSlashFormattedString(headerSP.getAsString("TARIH")))
											+ " SORGU_NO : " + bodySP.getAsString("SORGU_NUMARASI") + " KATILIMCI_KODU : "
											+ headerSP.getAsString("GONDEREN_KATILIMCI_KODU") + " DETAY KAYDI ILE ILGILENMIYORUZ!");
							continue;
						}

						SP returnSP = ServiceExecuter.execute(detaySP);

						EMKTDetay detay = new EMKTDetay();
						detay.setDurum(messageStatus);
						detay.setEmktGelenOid(gelen.getObjid());
						detay.setGuncellemeTuru(bodySP.getAsString("GUNCELLENEN_VERI_TURU"));
						detay.setKiymetKodu(bodySP.getAsString("KIYMET_KODU"));
						detay.setMesajKodu(mesajKodu);
						detay.setServisParametre(HibernateUtil.stringToClob(returnSP.exposeAsXML()));
						session.save(detay);
						session.flush();

					}
				}
				else {
					MkkLogger.log(MkkLevel.INFO, "TARIH : "
							+ MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseDateSlashFormattedString(headerSP.getAsString("TARIH")))
							+ " SORGU_NO : " + bodySP.getAsString("SORGU_NUMARASI") + " KATILIMCI_KODU : "
							+ headerSP.getAsString("GONDEREN_KATILIMCI_KODU") + " SISTEMDE KAYIT VAR !");
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return null;
	}

	/**
	 * EMKT 2.0 EmktAl hatalı mesaj içeriğini işleyen servis
	 * 
	 * @param messageSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKTAL_PROCESS_ERRONEOUS_MESSAGE)
	public SP processErroneousMessage(SP messageSP) throws KSPException {
		Session session = null;
		String messageStatus = EmktConstants.OP_STAT_EMKTAL_HATALI;
		SP notifSP = new SP();
		try {
			session = HibernateUtil.getSession();

			if (!EmktUtil.existsIstemNo(EmktConstants.SERVIS_ADI_EMKTAL,
					CacheUtil.getGeneralParamByKeyCode("EMKTAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue(),
					messageSP.getAsString("ISTEM_NO"))) {

				EMKTGelen gelen = new EMKTGelen();
				gelen.setDurum(messageStatus);
				gelen.setIstemNumarasi(Integer.parseInt(messageSP.getAsString("ISTEM_NO")));
				ErrorCode err = new ErrorCodeModel().findByErrorCode(messageSP.getAsString("ERROR_CODE"));
				gelen.setHata(err.getObjid());
				gelen.setHataAciklama(messageSP.existsAndNotBlank("ERROR_DESC") ? messageSP.getAsString("ERROR_DESC") : err.getErrorDesc());
				gelen.setServisAdi(EmktConstants.SERVIS_ADI_EMKTAL);
				gelen.setTarih(MKKDateTimeUtil.parseMKKDateFormattedString(CacheUtil.getGeneralParamByKeyCode("EMKTAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue()));
				session.save(gelen);
				session.flush();

				EmktUtil.makeNotification(
						notifSP.put("ISTEM_NO", messageSP.getAsString("ISTEM_NO")).put("ERROR_CODE", messageSP.getAsString("ERROR_CODE")),
						messageSP.getAsString("ERROR_CODE"), messageSP.getAsString("ISTEM_NO"), "0", KSPConstants.TCMB_CODE,
						EmktConstants.EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR, KSPConstants.EMKT, "EMKTAL_" + messageSP.getAsString("ISTEM_NO"), true);
			}

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return null;
	}
}