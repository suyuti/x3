package tr.com.mkk.ksp.emkt.engine;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTDetay;
import tr.com.mkk.ksp.emkt.orm.EMKTGelen;
import tr.com.mkk.ksp.emkt.orm.EMKTService;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksEmktIntegration)
public class EmktIslem implements EmktConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.EMKTISLEM_PROCESS_MESSAGES)
	public SP process(SP spin) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();

			Query<EMKTGelen> query = session.createQuery("select eg from EMKTGelen eg where eg.durum = :durum order by eg.girisZamani ");
			query.setParameter("durum", EmktConstants.OP_STAT_NEW_ENTRY);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));
			List<EMKTGelen> list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			EMKTGelen emktGelen;
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.EMKTISLEM_PROCESS_MESSAGE);
			int successCount = 0;
			int failCount = 0;
			for (int i = 0; i < list.size(); i++) {
				try {
					emktGelen = list.get(i);

					serviceSP.put("ORDER_INDEX", i);
					serviceSP.put("EMKT_GELEN_OID", emktGelen.getObjid());

					ServiceExecuter.executeInNewTx(serviceSP);
					successCount++;
				}
				catch (Exception e) {
					failCount++;
					MkkLogger.log(MkkLevel.WARN, "EmktIslem hata aldi bir sonraki kayda gecildi. Hata : " + e.getMessage());
				}
			}

			MkkLogger.log(MkkLevel.WARN, "EmktIslem tamamlandi. successCount=" + successCount + ", failCount= " + failCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.EMKTISLEM_PROCESS_MESSAGE)
	public SP processMessage(SP spin) throws KSPException {
		SP spOut = new SP();
		SP processSP = new SP();
		SP serviceParam = null;
		EMKTDetay emktDetay = null;
		EMKTService emktService = null;
		String logPrefix = "";

		String emktGelenOid = spin.getAsString("EMKT_GELEN_OID");
		String orderIndex = spin.getAsString("ORDER_INDEX");

		try {
			Session session = HibernateUtil.getSession();

			EMKTGelen emktGelen = session.get(EMKTGelen.class, emktGelenOid);

			logPrefix = "EmktIslem_ProcessMessage [ " + emktGelen.getObjid() + " ]";

			MkkLogger.log(MkkLevel.INFO, logPrefix + " islenmeye basladi.");

			if (emktGelen.getMesajKodu() != null && emktGelen.getMesajKodu().equals(EmktConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi)) {
				emktDetay = EmktUtil.getEmktDetay(emktGelen.getObjid());
				serviceParam = new SP().imposeFromXML(HibernateUtil.clobToString(emktDetay.getServisParametre()));
				emktService = EmktUtil.getEmktServiceByCode(emktDetay.getMesajKodu());
			}
			else {
				serviceParam = new SP().imposeFromXML(HibernateUtil.clobToString(emktGelen.getServisParametre()));
				emktService = EmktUtil.getEmktServiceByCode(emktGelen.getMesajKodu());
			}

			if (emktService == null) {
				MkkLogger.log(MkkLevel.INFO, emktGelen.getMesajKodu() + "icin EMKT Service bulunamadi");
				throw new KSPException(emktGelen.getMesajKodu() + "icin EMKT Service bulunamadi");
			}

			processSP.put("ORDER_INDEX", orderIndex);
			processSP.put("EMKT_GELEN_OBJID", emktGelen.getObjid());
			processSP.put("EMKT_GELEN_ALAN_KATILIMCI_KODU", emktGelen.getAlanKatilimciKodu());
			processSP.put("EMKT_GELEN_ALAN_SUBE_KODU", emktGelen.getAlanSubeKodu());
			processSP.put("EMKT_GELEN_DURUM", emktGelen.getDurum());
			processSP.put("EMKT_GELEN_GIRIS_ZAMANI", emktGelen.getGirisZamani());
			processSP.put("EMKT_GELEN_GONDEREN_KATILIMCI_KODU", emktGelen.getGonderenKatilimciKodu());
			processSP.put("EMKT_GELEN_GONDEREN_SUBE_KODU", emktGelen.getGonderenSubeKodu());
			processSP.put("EMKT_GELEN_HATA", emktGelen.getHata() != null ? CacheHelper.getCacheByOid(emktGelen.getHata(), ErrorCode.class).getErrorCode() : "");
			processSP.put("EMKT_GELEN_ISLEM_ZAMANI", emktGelen.getIslemZamani());
			processSP.put("EMKT_GELEN_ISTEM_NUMARASI", emktGelen.getIstemNumarasi());
			processSP.put("EMKT_GELEN_MESAJ_KODU", emktGelen.getMesajKodu());
			processSP.put("EMKT_GELEN_MESAJ_OID", emktGelen.getMesajOid());
			processSP.put("EMKT_GELEN_ONCELIK", emktGelen.getOncelik());
			processSP.put("EMKT_GELEN_SORGU_NUMARASI", emktGelen.getSorguNumarasi());
			processSP.put("EMKT_GELEN_TARIH", MKKDateTimeUtil.formatAsMKKDate(emktGelen.getTarih()));

			MsgFunction msgFunction = MsgFunctionUtil.getMsgFunctionByOid(emktService.getMsgFunctionOid());
			SP messageSP = EmktUtil.createMessage(spin, msgFunction.getMsgType().getMsgType(), msgFunction.getMsgFunction(),
			        KSPConstants.EMKT_USER, String.valueOf(BaseConstants.CHANNEL_INTERNAL), KSPConstants.MKK_CODE);

			processSP.putAll(messageSP);
			processSP.putAll(serviceParam);
			processSP.setServiceName(MksServiceEnum.valueOf(emktService.getMksService()));
			ServiceExecuter.execute(processSP);

			emktGelen.setDurum(OP_STAT_OK);
			emktGelen.setHata(null);
			emktGelen.setHataAciklama(null);
			if (emktDetay != null) {
				emktDetay.setDurum(OP_STAT_OK);
				session.update(emktDetay);
			}

			emktGelen.setMesajOid(messageSP.getAsString("MESSAGE_OID"));
			session.update(emktGelen);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, logPrefix + " basarili bir sekilde islendi.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " islenirken hata alindi !", e);

			String errorCode = new KSPException(e).getCode();
			String messageOid = processSP.existsKey("MESSAGE_OID") ? processSP.getAsString("MESSAGE_OID") : "0";

			// Update message status
			SP updateStatusSP = new SP();
			updateStatusSP.setServiceName(MksServiceEnum.EMKTISLEM_UPDATE_MESSAGE_STATUS);
			updateStatusSP.put("EMKT_GELEN_OID", spin.getAsString("EMKT_GELEN_OID"));
			updateStatusSP.put("ERROR_CODE", errorCode);
			updateStatusSP.put("MESSAGE_OID", messageOid);
			ServiceExecuter.executeInNewTx(updateStatusSP);

			processSP.put("EMKT_GELEN_HATA", errorCode);

			EmktUtil.makeNotification(processSP, errorCode, orderIndex, messageOid, KSPConstants.MKK_CODE, PURPOSE_EMKT_NOTIFY_MESSAGE_PROCESSING_ERROR, KSPConstants.EMKT, "", true);

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.EMKTISLEM_UPDATE_MESSAGE_STATUS)
	public SP updateMessageStatus(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
		
			String emktGelenOid = spin.getAsString("EMKT_GELEN_OID");
			String errorCode = spin.getAsString("ERROR_CODE");
			String messageOid = spin.getAsString("MESSAGE_OID");

			EMKTDetay emktDetay;
			EMKTGelen emktGelen = session.get(EMKTGelen.class, emktGelenOid);
			if (emktGelen.getMesajKodu().equals(EmktConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi)) {
				emktDetay = EmktUtil.getEmktDetay(emktGelen.getObjid());
				if (emktDetay != null) {
					emktDetay.setDurum(OP_STAT_GIRIS_HATALI);
					session.update(emktDetay);
				}
			}

			ErrorCode err = new ErrorCodeModel().findByErrorCode(errorCode);
			if (StringUtils.equals(ErrorConstants.DB001_errorCode, errorCode) || StringUtils.equals(ErrorConstants.DB017_errorCode, errorCode))
				emktGelen.setDurum(OP_STAT_SUBE_HATALI);
			else
				emktGelen.setDurum(OP_STAT_GIRIS_HATALI);

			emktGelen.setHata(err.getObjid());
			emktGelen.setHataAciklama(err.getErrorDesc());
			emktGelen.setMesajOid(messageOid);
			session.update(emktGelen);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}