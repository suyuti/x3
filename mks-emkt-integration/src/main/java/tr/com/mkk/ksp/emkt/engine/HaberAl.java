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
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTGelen;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class HaberAl {

	private static final String[] mesajKodlari = new String[] { EmktConstants.MesajKodu_HaberGenelAmacliBilgi, EmktConstants.MesajKodu_GunlukAkisBildirimi, EmktConstants.MesajKodu_GunSonuKiymetVarlikBildirimi };

	/**
	 * EMKT 2.0 HaberAl Servisini çağıran motor yapısıdır
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAS_PROCESS_MESSAGES)
	public SP process(SP spIn) throws KSPException {
		long istemNo = 0;
		SP messageSP = new SP();
		String today = CacheUtil.getGeneralParamByKeyCode("HABERAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue();
		boolean bekleyenMesaj = true;
		int countMessageRead = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HABERAL_ISTEMNO_OKUMA_SAYISI", "1").getKeyValue());
		int maxCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
		int index = 1;
		try {
			istemNo = EmktUtil.getMaxIstemNo(EmktConstants.SERVIS_ADI_HABERAL, today);
			istemNo++;
			while (bekleyenMesaj) {
				try {
					messageSP.clear();
					messageSP.setServiceName(MksServiceEnum.KAS_HABER_AL);
					messageSP.put("ISTEM_NO", String.valueOf(istemNo));
					messageSP.put("ISTENEN_MESAJ_SAYISI", String.valueOf(countMessageRead));
					MkkLogger.log(MkkLevel.INFO, "IstemNo : " + String.valueOf(istemNo) + " sorgulaniyor!");
					messageSP = ServiceExecuter.executeInNewTx(messageSP);
					MkkLogger.log(MkkLevel.INFO, "IstemNo : " + String.valueOf(istemNo) + " cevap geldi!");
					bekleyenMesaj = messageSP.getAsString("BEKLEYEN_MESAJ").equals("1") ? true : false;
					messageSP.put("ISTEM_NO", String.valueOf(istemNo));
					if (bekleyenMesaj)
						istemNo = Long.parseLong(messageSP.getAsString("BEKLENEN_ISTEM_NO"));
					messageSP.setServiceName(MksServiceEnum.KAS_PROCESS_SINGLE_MESSAGE);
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
									EmktConstants.EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR, KSPConstants.EMKT, "HABERAL_" + String.valueOf(istemNo), true);
							break;
						}
						else {
							messageSP.put("ERROR_CODE", ((KSPException) ex).getCode());
							messageSP.put("ERROR_DESC", ((KSPException) ex).getMessage());
						}
					}
					else
						messageSP.put("ERROR_CODE", new KSPException(ex).getCode());
					messageSP.setServiceName(MksServiceEnum.KAS_PROCESS_ERRONEOUS_MESSAGE);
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
	 * EMKT 2.0 ADUP HaberAl Servisi
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ADUP_KAS_PROCESS_MESSAGES)
	public SP processAdup(SP spIn) throws KSPException {
		long istemNo = 0;
		SP messageSP = new SP();
		String today = CacheUtil.getGeneralParamByKeyCode("HABERAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue();
		try {
			istemNo = EmktUtil.getMaxIstemNo(EmktConstants.SERVIS_ADI_HABERAL, today);
			istemNo++;
			try {
				messageSP.setServiceName(MksServiceEnum.KAS_ADUP_HABER_AL);
				messageSP = ServiceExecuter.executeInNewTx(messageSP);
				messageSP.put("ISTEM_NO", String.valueOf(istemNo));
				messageSP.setServiceName(MksServiceEnum.KAS_PROCESS_SINGLE_MESSAGE);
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
								EmktConstants.EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR, KSPConstants.EMKT, "HABERAL_" + String.valueOf(istemNo), true);
					}
					else {
						messageSP.put("ERROR_CODE", ((KSPException) ex).getCode());
						messageSP.put("ERROR_DESC", ((KSPException) ex).getMessage());
					}
				}
				else
					messageSP.put("ERROR_CODE", new KSPException(ex).getCode());
				messageSP.setServiceName(MksServiceEnum.KAS_PROCESS_ERRONEOUS_MESSAGE);
				ServiceExecuter.executeInNewTx(messageSP);
			}

		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		return null;
	}

	/**
	 * EMKT 2.0 HaberAl Servisini belirli istemNo için çağırır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAS_PROCESS_REQUEST_NO)
	public SP processForRequestNo(SP spIn) throws KSPException {
		SP messageSP = new SP();
		String istemNo = spIn.getAsString("ISTEM_NO");
		String istenenMesajSayisi = spIn.existsAndNotBlank("ISTENEN_MESAJ_SAYISI") ? spIn.getAsString("ISTENEN_MESAJ_SAYISI") : "1";
		messageSP.setServiceName(MksServiceEnum.KAS_HABER_AL);
		messageSP.put("ISTEM_NO", istemNo);
		messageSP.put("ISTENEN_MESAJ_SAYISI", istenenMesajSayisi);
		messageSP = ServiceExecuter.executeInNewTx(messageSP);
		messageSP.put("ISTEM_NO", String.valueOf(istemNo));
		messageSP.setServiceName(MksServiceEnum.KAS_PROCESS_SINGLE_MESSAGE);
		ServiceExecuter.execute(messageSP);
		return messageSP;
	}

	/**
	 * EMKT 2.0 HaberAl mesaj içeriğini işleyen servis
	 * 
	 * @param messageSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAS_PROCESS_SINGLE_MESSAGE)
	public SP processSingleMessage(SP messageSP) throws KSPException {
		Session session = null;
		String messageStatus = EmktConstants.OP_STAT_NEW_ENTRY;
		SP notifSP = new SP();
		SP createMsgSp = new SP();
		try {
			session = HibernateUtil.getSession();
			SP bodySP = null;
			SP headerSP = null;

			for (int i = 0; i < messageSP.getSize("KAS_RESPONSE_LIST"); i++) {

				notifSP.clear();
				createMsgSp.clear();
				bodySP = new SP().imposeFromXML(messageSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP"));
				headerSP = new SP().imposeFromXML(messageSP.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP"));

				if (!EmktUtil.existsSorguNo(EmktConstants.SERVIS_ADI_HABERAL,
						MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseDateSlashFormattedString(headerSP.getAsString("TARIH"))),
						bodySP.getAsString("SORGU_NUMARASI"), headerSP.getAsString("GONDEREN_KATILIMCI_KODU"))) {

					if (messageSP.getAsString("KAS_RESPONSE_LIST", i, "MESAJ_KODU").equals(EmktConstants.MesajKodu_HaberGenelAmacliBilgi)) {
						createMsgSp = EmktUtil.createMessage(createMsgSp, KSPConstants.EMKT, EmktConstants.EM28_HABER_GENEL_AMACLI_BILGI,
								KSPConstants.EMKT_USER, String.valueOf(BaseConstants.CHANNEL_INTERNAL), KSPConstants.MKK_CODE);
						notifSP.putAll(createMsgSp);
						EmktUtil.makeNotification(notifSP.put("BILGI", bodySP.getAsString("BILGI")), ErrorConstants._0000_errorCode,
								messageSP.getAsString("ISTEM_NO"),
								createMsgSp.existsKey("MESSAGE_OID") ? createMsgSp.getAsString("MESSAGE_OID") : "0", KSPConstants.TCMB_CODE,
								EmktConstants.EM28_HABER_GENEL_AMACLI_BILGI, KSPConstants.EMKT, "HABERAL_" + messageSP.getAsString("ISTEM_NO"),
								false);
						messageStatus = EmktConstants.OP_STAT_OK;
					}
					else if (messageSP.getAsString("KAS_RESPONSE_LIST", i, "MESAJ_KODU").equals(EmktConstants.MesajKodu_GunlukAkisBildirimi)) {
						createMsgSp = EmktUtil.createMessage(createMsgSp, KSPConstants.EMKT, EmktConstants.EM28_GUNLUK_AKIS_BILDIRIMI,
								KSPConstants.EMKT_USER, String.valueOf(BaseConstants.CHANNEL_INTERNAL), KSPConstants.MKK_CODE);
						notifSP.putAll(createMsgSp);
						EmktUtil.makeNotification(
								notifSP.put("GECERLI_IS_GUNU", bodySP.getAsString("GECERLI_IS_GUNU")).put("SISTEM", bodySP.getAsString("SISTEM"))
										.put("GUN_SONU_ZAMANI", bodySP.getAsString("GUN_SONU_ZAMANI")),
								ErrorConstants._0000_errorCode, messageSP.getAsString("ISTEM_NO"),
								createMsgSp.existsKey("MESSAGE_OID") ? createMsgSp.getAsString("MESSAGE_OID") : "0", KSPConstants.TCMB_CODE,
								EmktConstants.EM28_GUNLUK_AKIS_BILDIRIMI, KSPConstants.EMKT, "HABERAL_" + messageSP.getAsString("ISTEM_NO"), false);
						messageStatus = EmktConstants.OP_STAT_OK;
					}
					else if (messageSP.getAsString("KAS_RESPONSE_LIST", i, "MESAJ_KODU")
							.equals(EmktConstants.MesajKodu_GunSonuKiymetVarlikBildirimi)) {
						messageStatus = EmktConstants.OP_STAT_NEW_ENTRY;
					}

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
					gelen.setMesajOid(createMsgSp.existsAndNotBlank("MESSAGE_OID") ? createMsgSp.getAsString("MESSAGE_OID") : "");
					gelen.setServisAdi(EmktConstants.SERVIS_ADI_HABERAL);
					gelen.setTarih(MKKDateTimeUtil.parseDateSlashFormattedString(headerSP.getAsString("TARIH")));
					gelen.setServisParametre(HibernateUtil.stringToClob(messageSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP")));
					session.save(gelen);
					session.flush();

				}
				else {
					MkkLogger.log(MkkLevel.WARN, "TARIH : "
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
	 * EMKT 2.0 HaberAl hatalı mesaj içeriğini işleyen servis
	 * 
	 * @param messageSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KAS_PROCESS_ERRONEOUS_MESSAGE)
	public SP processErroneousMessage(SP messageSP) throws KSPException {
		Session session = null;
		String messageStatus = EmktConstants.OP_STAT_EMKTAL_HATALI;
		SP notifSP = new SP();
		try {
			session = HibernateUtil.getSession();

			if (!EmktUtil.existsIstemNo(EmktConstants.SERVIS_ADI_HABERAL,
					CacheUtil.getGeneralParamByKeyCode("HABERAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue(),
					messageSP.getAsString("ISTEM_NO"))) {

				EMKTGelen gelen = new EMKTGelen();
				gelen.setDurum(messageStatus);
				gelen.setIstemNumarasi(Integer.parseInt(messageSP.getAsString("ISTEM_NO")));
				ErrorCode err = new ErrorCodeModel().findByErrorCode(messageSP.getAsString("ERROR_CODE"));
				gelen.setHata(err.getObjid());
				gelen.setHataAciklama(messageSP.existsAndNotBlank("ERROR_DESC") ? messageSP.getAsString("ERROR_DESC") : err.getErrorDesc());
				gelen.setServisAdi(EmktConstants.SERVIS_ADI_HABERAL);
				gelen.setTarih(
						MKKDateTimeUtil.parseMKKDateFormattedString(CacheUtil.getGeneralParamByKeyCode("HABERAL_OKUMA_TARIHI", new MKKDateTime(true).toDateString()).getKeyValue()));
				session.save(gelen);
				session.flush();

				EmktUtil.makeNotification(
						notifSP.put("ISTEM_NO", messageSP.getAsString("ISTEM_NO")).put("ERROR_CODE", messageSP.getAsString("ERROR_CODE")),
						messageSP.getAsString("ERROR_CODE"), messageSP.getAsString("ISTEM_NO"), "0", KSPConstants.TCMB_CODE,
						EmktConstants.EMKT_NOTIFY_RECEIVED_MESSAGE_ERROR, KSPConstants.EMKT, "HABERAL_" + messageSP.getAsString("ISTEM_NO"), true);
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