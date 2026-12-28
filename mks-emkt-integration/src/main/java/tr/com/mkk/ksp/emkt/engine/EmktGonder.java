package tr.com.mkk.ksp.emkt.engine;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class EmktGonder {
	/**
	 * EMKT 2.0 EmktGonder Servisini çağıran motor yapısıdır
	 * 
	 * @param spIn
	 * @return EMKTGONDER_PROCESS_MESSAGES
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKTGONDER_PROCESS_MESSAGES)
	public SP process(SP spIn) throws KSPException {
		SP messageSP = new SP();
		int maxCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
		Session session = null;
		EMKTGiden giden = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eg from EMKTGiden eg where eg.durum = :durum");
			query.setMaxResults(maxCount);
			query.setParameter("durum", EmktConstants.OP_STAT_NEW_ENTRY);
			List<?> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());
			for (int i = 0; i < list.size(); i++) {
				try {
					messageSP.clear();
					giden = (EMKTGiden) list.get(i);
					messageSP.setServiceName(MksServiceEnum.EMKTGONDER_PROCESS_SINGLE_MESSAGE);
					messageSP.put("OID", giden.getObjid());
					ServiceExecuter.executeInNewTx(messageSP);
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, null, ex);
					messageSP.put("OID", giden.getObjid());
					if (ex instanceof KSPException) {
						messageSP.put("ERROR_CODE", ((KSPException) ex).getCode());
						messageSP.put("ERROR_DESC", ((KSPException) ex).getMessage());
					}
					else
						messageSP.put("ERROR_CODE", new KSPException(ex).getCode());
					messageSP.setServiceName(MksServiceEnum.EMKTGONDER_PROCESS_ERRONEOUS_MESSAGE);
					ServiceExecuter.executeInNewTx(messageSP);
				}
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		finally {

		}
		return null;
	}

	/**
	 * EMKT 2.0 EmktGonder mesaj içeriğini işleyen servis
	 * 
	 * @param messageSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKTGONDER_PROCESS_SINGLE_MESSAGE)
	public SP processSingleMessage(SP gidenSP) throws KSPException {
		Session session = null;
		SP processSP = new SP();
		try {
			session = HibernateUtil.getSession();
			EMKTGiden giden = session.get(EMKTGiden.class, gidenSP.getAsString("OID"));

			String adupParam = CacheUtil.getGeneralParamByKeyCode("EMKT_SENDING_CHOICE", "E").getKeyValue();

			processSP.put("SORGU_NUMARASI", giden.getSorguNumarasi());
			processSP.put("TARIH", MKKDateTimeUtil.formatAsDateSlash(giden.getTarih()));
			processSP.put("GONDEREN_KATILIMCI_KODU", giden.getGonderenKatilimciKodu());
			processSP.put("GONDEREN_SUBE_KODU", giden.getGonderenSubeKodu());
			processSP.put("ALAN_KATILIMCI_KODU", giden.getAlanKatilimciKodu());
			processSP.put("ALAN_SUBE_KODU", giden.getAlanSubeKodu());
			processSP.put("ONCELIK", giden.getOncelik());
			processSP.put("GIRIS_ZAMANI", giden.getGirisZamani());
			processSP.put("ISLEM_ZAMANI", giden.getIslemZamani());
			processSP.put("MESAJ_SAYISI", "1");
			processSP.put("ADUP_PARAM", adupParam);

			SP bodySP = new SP().impose(HibernateUtil.clobToString(giden.getServisParametre()).toCharArray());

			processSP.putAll(bodySP);

			if (giden.getMesajKodu().equals(EmktConstants.MesajKodu_EmktMkkKiymetSatis)) {
				processSP.setServiceName(MksServiceEnum.KAS_EMKT_GONDER_MKK_KIYMET_SATIS);
			}
			else if (giden.getMesajKodu().equals(EmktConstants.MesajKodu_EmktKiymetSatisİptalİslemi)) {
				processSP.setServiceName(MksServiceEnum.KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI);
			}
			else if (giden.getMesajKodu().equals(EmktConstants.MesajKodu_EmktKiymetAktarimIslemiGiden)) {
				processSP.setServiceName(MksServiceEnum.KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI);
			}
			else if (giden.getMesajKodu().equals(EmktConstants.MesajKodu_MKKBildirimIstem)) {
				processSP.setServiceName(MksServiceEnum.KAS_EMKT_MKK_BILDIRIM);
			}

			ServiceExecuter.execute(processSP);

			if (giden.getMesajKodu().equals(EmktConstants.MesajKodu_MKKBildirimIstem))
				giden.setDurum(EmktConstants.OP_STAT_OK);
			else
				giden.setDurum(EmktConstants.OP_STAT_TCMB_BEKLENIYOR);

			giden.setHata("");
			giden.setHataAciklama("");
			session.update(giden);
			session.flush();

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return null;
	}

	/**
	 * EMKT 2.0 EmktGonder hatalı mesaj içeriğini işleyen servis
	 * 
	 * @param messageSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKTGONDER_PROCESS_ERRONEOUS_MESSAGE)
	public SP processErroneousMessage(SP gidenSP) throws KSPException {
		Session session = null;
		String messageStatus = EmktConstants.OP_STAT_EMKTGONDER_HATALI;
		SP notifSP = new SP();
		try {

			session = HibernateUtil.getSession();
			EMKTGiden giden = session.get(EMKTGiden.class, gidenSP.getAsString("OID"));
			giden.setDurum(messageStatus);
			if (gidenSP.existsAndNotBlank("ERROR_DESC"))
				if (StringUtils.contains(gidenSP.getAsString("ERROR_DESC"), EmktConstants.HATA_OI003))
					giden.setDurum(EmktConstants.OP_STAT_NEW_ENTRY);
			ErrorCode err = new ErrorCodeModel().findByErrorCode(gidenSP.getAsString("ERROR_CODE"));
			giden.setHata(err.getObjid());
			giden.setHataAciklama(gidenSP.existsAndNotBlank("ERROR_DESC") ? gidenSP.getAsString("ERROR_DESC") : err.getErrorDesc());
			session.save(giden);
			session.flush();

			EmktUtil.makeNotification(
					notifSP.put("MESAJ_KODU", giden.getMesajKodu()).put("SORGU_NUMARASI", giden.getSorguNumarasi()).put("ERROR_CODE",
							gidenSP.getAsString("ERROR_CODE")),
					gidenSP.getAsString("ERROR_CODE"), giden.getSorguNumarasi(), giden.getMesajOid(), KSPConstants.MKK_CODE,
					EmktConstants.EMKT_NOTIFY_SENT_MESSAGE_ERROR, KSPConstants.EMKT, "EMKT_HABERGONDER_" + giden.getSorguNumarasi(), true);

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return null;
	}
}