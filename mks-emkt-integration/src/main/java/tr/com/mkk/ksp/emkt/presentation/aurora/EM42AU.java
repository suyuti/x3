package tr.com.mkk.ksp.emkt.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTDetay;
import tr.com.mkk.ksp.emkt.orm.EMKTGelen;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;
import tr.com.mkk.ksp.emkt.orm.EMKTService;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class EM42AU extends AuroraScreenUI {

	public static final String GELEN = "GE";
	public static final String GIDEN = "GI";
	public static final String HEPSI = "HE";

	/**
	 * EMK42_EMKT_PROCESS
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.EMK42_EMKT_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP messageSP = new SP();
		SP spIn = new SP();
		Session session = null;
		String message = "";

		try {
			session = HibernateUtil.getSession();

			SPUtil.copyCSBagIntoSP(inBag, spIn);
			String processType = inBag.get("PROCESS_TYPE").toString();

			if (StringUtils.equals(processType, "SP")) {
				if (spIn.getAsString("MESAJ_YONU").equals(GELEN)) {
					EMKTGelen eg = (EMKTGelen) session.get(EMKTGelen.class, spIn.get("OBJID").toString());
					SP serviceParam = new SP();
					if (eg.getServisParametre() != null) {
						serviceParam.impose(HibernateUtil.clobToString(eg.getServisParametre()).toCharArray());
						outBag.put("SP_MESSAGE", serviceParam.toString());
					}
					else {
						outBag.put("SP_MESSAGE", "");
					}
				}
				else {
					EMKTGiden eg = (EMKTGiden) session.get(EMKTGiden.class, spIn.get("OBJID").toString());
					SP serviceParam = new SP();
					if (eg.getServisParametre() != null) {
						serviceParam.impose(HibernateUtil.clobToString(eg.getServisParametre()).toCharArray());
						outBag.put("SP_MESSAGE", serviceParam.toString());
					}
					else {
						outBag.put("SP_MESSAGE", "");
					}
				}

				return outBag;
			}
			else if (StringUtils.equals(processType, "GELEN")) {
				messageSP = createMessage(inBag, KSPConstants.EMKT, EmktConstants.PURPOSE_EM42_REPROCESS_RECEIVED_EMKT_MESSAGE);
				spIn.putAll(messageSP);

				EMKTGelen eGelen;
				for (int i = 0; i < spIn.getSize("LIST"); i++) {
					if (spIn.get("LIST", i, "CHECK").toString().equals("1")) {
						eGelen = (EMKTGelen) session.get(EMKTGelen.class, spIn.get("LIST", i, "OBJID").toString());
						eGelen.setDurum(EmktConstants.OP_STAT_NEW_ENTRY);
						eGelen.setHata(null);
						session.update(eGelen);
						session.flush();

						if (eGelen.getMesajKodu().equals(EmktConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi)) {
							EMKTDetay emktDetay = EmktUtil.getEmktDetay(eGelen.getObjid());
							emktDetay.setDurum(EmktConstants.OP_STAT_NEW_ENTRY);
							session.update(emktDetay);
						}
					}
				}

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else if (StringUtils.equals(processType, "GIDEN")) {
				messageSP = createMessage(inBag, KSPConstants.EMKT, EmktConstants.PURPOSE_EM42_REPROCESS_SENT_EMKT_MESSAGE);
				spIn.putAll(messageSP);

				EMKTGiden eGiden;
				for (int i = 0; i < spIn.getSize("LIST"); i++) {
					if (spIn.get("LIST", i, "CHECK").toString().equals("1")) {
						eGiden = (EMKTGiden) session.get(EMKTGiden.class, spIn.get("LIST", i, "OBJID").toString());
						eGiden.setDurum(EmktConstants.OP_STAT_NEW_ENTRY);
						eGiden.setHata(null);
						session.update(eGiden);
						session.flush();
					}
				}

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else if (StringUtils.equals(processType, "TCMB")) {
				messageSP = createMessage(inBag, KSPConstants.EMKT, EmktConstants.PURPOSE_EM42_REQUEST_EMKT_MESSAGE);
				spIn.putAll(messageSP);

				Query<EMKTGelen> query = session.createQuery(
				        "select eg from EMKTGelen eg where eg.durum = :durum1 and trunc(eg.tarih) = to_date(:tarih,'YYYYMMDD') and eg.servisAdi in (:emktAl,:haberAl) order by eg.istemNumarasi asc");
				query.setParameter("durum1", EmktConstants.OP_STAT_EMKTAL_HATALI);
				query.setParameter("tarih", CacheUtil.getGeneralParamByKeyCode(EmktConstants.EM44_MESSAGE_DATE, new MKKDateTime(true).toDateString()).getKeyValue());
				query.setParameter("emktAl", EmktConstants.SERVIS_ADI_EMKTAL);
				query.setParameter("haberAl", EmktConstants.SERVIS_ADI_HABERAL);

				List<EMKTGelen> list = query.list();

				for (EMKTGelen emktGelen : list) {
					emktGelen.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(emktGelen);
					session.flush();

					if (emktGelen.getServisAdi().equals(EmktConstants.SERVIS_ADI_EMKTAL)) {
						spIn.setServiceName(MksServiceEnum.EMKTAL_PROCESS_REQUEST_NO);
					}
					else
						spIn.setServiceName(MksServiceEnum.KAS_PROCESS_REQUEST_NO);

					spIn.put("ISTEM_NO", emktGelen.getIstemNumarasi());
					ServiceExecuter.execute(spIn);
				}

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else if (StringUtils.equals(processType, "SIL")) {
				messageSP = createMessage(inBag, KSPConstants.EMKT, EmktConstants.EM42_DELETE_EMKT_MESSAGE);
				spIn.putAll(messageSP);

				EMKTGelen eGelen;
				for (int i = 0; i < spIn.getSize("LIST"); i++) {
					if (spIn.get("LIST", i, "CHECK").toString().equals("1")) {
						if (spIn.get("LIST", i, "MESAJ_YONU").toString().equals(GELEN)) {
							eGelen = (EMKTGelen) session.get(EMKTGelen.class, spIn.get("LIST", i, "OBJID").toString());
							if (eGelen != null && eGelen.getDurum() != null &&
									eGelen.getDurum().equals(EmktConstants.OP_STAT_EMKTAL_HATALI)) {
								eGelen.setRecordStatus(KSPConstants.STATUS_DELETED);
								session.update(eGelen);
								session.flush();
							}
						}
					}
				}

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
			else {
				String strGelen = "";
				String strGiden = "";
				String strSorgu = "";
				EMKTService emktService;
				String serviceName = "";
				int index = 0;

				if ((inBag.get("MESAJ_YONU").toString().equals(GELEN) || inBag.get("MESAJ_YONU").toString().equals(HEPSI) || inBag.get("MESAJ_YONU").toString().equals(""))
						&& !inBag.get("SERVIS_ADI").toString().equals("G")) {

					strGelen = "select eg from EMKTGelen eg where 1=1 ";

					if (StringUtils.isNotBlank(inBag.get("MESAJ_TARIHI").toString())) {
						strGelen += " and trunc(eg.tarih) = to_date(:mesajTarihi,'YYYYMMDD')";
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_KODU").toString())) {
						strGelen += " and eg.mesajKodu = :mesajKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("SORGULAMA_NO").toString())) {
						strGelen += " and eg.sorguNumarasi = :sorgulamaNo";
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_BANKA_KODU").toString())) {
						strGelen += " and eg.gonderenKatilimciKodu = :gonderenBankaKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_SUBE_KODU").toString())) {
						strGelen += " and eg.gonderenSubeKodu = :gonderenSubeKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_BANKA_KODU").toString())) {
						strGelen += " and eg.alanKatilimciKodu = :alanBankaKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_SUBE_KODU").toString())) {
						strGelen += " and eg.alanSubeKodu = :alanSubeKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_DURUMU").toString())) {
						strGelen += " and eg.durum = :durum";
					}
					if (StringUtils.isNotBlank(inBag.get("SERVIS_ADI").toString())) {
						strGelen += " and eg.servisAdi = :servisAdi";
					}

					strSorgu = strGelen;
					Query<EMKTGelen> query = session.createQuery(strSorgu);

					if (StringUtils.isNotBlank(inBag.get("MESAJ_TARIHI").toString())) {
						query.setParameter("mesajTarihi", inBag.get("MESAJ_TARIHI").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_KODU").toString())) {
						query.setParameter("mesajKodu", inBag.get("MESAJ_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("SORGULAMA_NO").toString())) {
						query.setParameter("sorgulamaNo", inBag.get("SORGULAMA_NO").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_BANKA_KODU").toString())) {
						query.setParameter("gonderenBankaKodu", inBag.get("GONDEREN_BANKA_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_SUBE_KODU").toString())) {
						query.setParameter("gonderenSubeKodu", inBag.get("GONDEREN_SUBE_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_BANKA_KODU").toString())) {
						query.setParameter("alanBankaKodu", inBag.get("ALAN_BANKA_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_SUBE_KODU").toString())) {
						query.setParameter("alanSubeKodu", inBag.get("ALAN_SUBE_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_DURUMU").toString())) {
						query.setParameter("durum", inBag.get("MESAJ_DURUMU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("SERVIS_ADI").toString())) {
						query.setParameter("servisAdi", inBag.get("SERVIS_ADI").toString());
					}

					List<EMKTGelen> list = query.list();
					for (EMKTGelen emktGelen : list) {
						emktService = EmktUtil.getEmktServiceByCode(emktGelen.getMesajKodu());
						if (emktGelen.getMesajKodu() != null) {
							if (emktService != null)
								serviceName = emktService.getMksService();
						}

						outBag.put("LIST", index, "OBJID", emktGelen.getObjid());
						outBag.put("LIST", index, "SORGU_NUMARASI", emktGelen.getSorguNumarasi());
						outBag.put("LIST", index, "ISTEM_NO", emktGelen.getIstemNumarasi());
						outBag.put("LIST", index, "SERVIS_ADI", serviceName);
						outBag.put("LIST", index, "MESAJ_KODU", emktGelen.getMesajKodu());
						outBag.put("LIST", index, "MESAJ_TARIHI", MKKDateTimeUtil.formatAsMKKDate(emktGelen.getTarih()));
						outBag.put("LIST", index, "MESAJ_YONU", GELEN);
						outBag.put("LIST", index, "DURUM_KODU", emktGelen.getDurum());
						outBag.put("LIST", index, "HATA_KODU", emktGelen.getHata() != null ? CacheHelper.getCacheByOid(emktGelen.getHata(), ErrorCode.class).getErrorCode() : "");
						outBag.put("LIST", index, "HATA_ACIKLAMA", emktGelen.getHataAciklama() != null ? emktGelen.getHataAciklama() : "");
						outBag.put("LIST", index, "GONDEREN_BANKA_KODU", emktGelen.getGonderenKatilimciKodu());
						outBag.put("LIST", index, "GONDEREN_SUBE_KODU", emktGelen.getGonderenSubeKodu());
						outBag.put("LIST", index, "ALAN_BANKA_KODU", emktGelen.getAlanKatilimciKodu());
						outBag.put("LIST", index, "ALAN_SUBE_KODU", emktGelen.getAlanSubeKodu());
						outBag.put("LIST", index, "GIRIS_SAATI", emktGelen.getGirisZamani());
						outBag.put("LIST", index, "SERVIS_ADI", emktGelen.getServisAdi());
						outBag.put("LIST", index, "VERI", "*");
						outBag.put("LIST", index, "MESAJ_ID", emktGelen.getMesajOid() != null ? ((Message) session.get(Message.class, emktGelen.getMesajOid())).getMessageId() : "");
						index++;
					}
				}

				if ((inBag.get("MESAJ_YONU").toString().equals(GIDEN) || inBag.get("MESAJ_YONU").toString().equals(HEPSI)
						|| inBag.get("MESAJ_YONU").toString().equals(""))
						&& (!(inBag.get("SERVIS_ADI").toString().equals("E") || inBag.get("SERVIS_ADI").toString().equals("H")))) {

					strGiden = "select eg from EMKTGiden eg where 1=1 ";

					if (StringUtils.isNotBlank(inBag.get("MESAJ_TARIHI").toString())) {
						strGiden += " and trunc(eg.tarih) = to_date(:mesajTarihi,'YYYYMMDD')";
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_KODU").toString())) {
						strGiden += " and eg.mesajKodu = :mesajKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("SORGULAMA_NO").toString())) {
						strGiden += " and eg.sorguNumarasi = :sorgulamaNo";
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_BANKA_KODU").toString())) {
						strGiden += " and eg.gonderenKatilimciKodu = :gonderenBankaKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_SUBE_KODU").toString())) {
						strGiden += " and eg.gonderenSubeKodu = :gonderenSubeKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_BANKA_KODU").toString())) {
						strGiden += " and eg.alanKatilimciKodu = :alanBankaKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_SUBE_KODU").toString())) {
						strGiden += " and eg.alanSubeKodu = :alanSubeKodu";
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_DURUMU").toString())) {
						strGiden += " and eg.durum = :durum";
					}

					strSorgu = strGiden;

					Query<EMKTGiden> query = session.createQuery(strSorgu);

					if (StringUtils.isNotBlank(inBag.get("MESAJ_TARIHI").toString())) {
						query.setParameter("mesajTarihi", inBag.get("MESAJ_TARIHI").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_KODU").toString())) {
						query.setParameter("mesajKodu", inBag.get("MESAJ_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("SORGULAMA_NO").toString())) {
						query.setParameter("sorgulamaNo", inBag.get("SORGULAMA_NO").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_BANKA_KODU").toString())) {
						query.setParameter("gonderenBankaKodu", inBag.get("GONDEREN_BANKA_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("GONDEREN_SUBE_KODU").toString())) {
						query.setParameter("gonderenSubeKodu", inBag.get("GONDEREN_SUBE_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_BANKA_KODU").toString())) {
						query.setParameter("alanBankaKodu", inBag.get("ALAN_BANKA_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("ALAN_SUBE_KODU").toString())) {
						query.setParameter("alanSubeKodu", inBag.get("ALAN_SUBE_KODU").toString());
					}
					if (StringUtils.isNotBlank(inBag.get("MESAJ_DURUMU").toString())) {
						query.setParameter("durum", inBag.get("MESAJ_DURUMU").toString());
					}

					List<EMKTGiden> list = query.list();

					for (EMKTGiden emktGiden : list) {
						emktService = EmktUtil.getEmktServiceByCode(emktGiden.getMesajKodu());
						if (emktGiden.getMesajKodu() != null) {
							if (emktService != null)
								serviceName = emktService.getMksService();
						}

						outBag.put("LIST", index, "OBJID", emktGiden.getObjid());
						outBag.put("LIST", index, "SORGU_NUMARASI", emktGiden.getSorguNumarasi());
						outBag.put("LIST", index, "SERVIS_ADI", serviceName);
						outBag.put("LIST", index, "MESAJ_KODU", emktGiden.getMesajKodu());
						outBag.put("LIST", index, "MESAJ_TARIHI", MKKDateTimeUtil.formatAsMKKDate(emktGiden.getTarih()));
						outBag.put("LIST", index, "MESAJ_YONU", GIDEN);
						outBag.put("LIST", index, "DURUM_KODU", emktGiden.getDurum());
						outBag.put("LIST", index, "HATA_KODU", emktGiden.getHata() != null ? CacheHelper.getCacheByOid(emktGiden.getHata(), ErrorCode.class).getErrorCode() : "");
						outBag.put("LIST", index, "HATA_ACIKLAMA", emktGiden.getHataAciklama() != null ? emktGiden.getHataAciklama() : "");
						outBag.put("LIST", index, "GONDEREN_BANKA_KODU", emktGiden.getGonderenKatilimciKodu());
						outBag.put("LIST", index, "GONDEREN_SUBE_KODU", emktGiden.getGonderenSubeKodu());
						outBag.put("LIST", index, "ALAN_BANKA_KODU", emktGiden.getAlanKatilimciKodu());
						outBag.put("LIST", index, "ALAN_SUBE_KODU", emktGiden.getAlanSubeKodu());
						outBag.put("LIST", index, "GIRIS_SAATI", emktGiden.getGirisZamani());
						outBag.put("LIST", index, "SERVIS_ADI", "G");
						outBag.put("LIST", index, "VERI", "*");
						outBag.put("LIST", index, "MESAJ_ID", emktGiden.getMesajOid() != null ? ((Message) session.get(Message.class, emktGiden.getMesajOid())).getMessageId() : "");

						index++;
					}
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız  hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}

		return outBag;
	}
}