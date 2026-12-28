package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.MbrTransmission;
import tr.com.mkk.ksp.rightusing.orm.MbrTransmissionLog;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.RightUsing)
public class HK73 {

	public static final String PT_NEW = "NEW", PT_UPDATE = "UPDATE", PT_LIST = "LIST", PT_CHANGE_STAT = "CHANGE_STAT", PT_GET_DETAILS = "GET_DETAILS";

	public static final String OS_GR = "GR", OS_TMO = "TMO";

	public static final String EKLE = "EKLE", GUNCELLE = "GUNCELLE",
			IPTAL = "IPTAL", ONAY = "ONAY", CALISILIYOR = "CALISILIYOR",
			IADE_GIRIS = "IADE_GIRIS", TAMAMLANDI_GIRIS = "TAMAMLANDI_GIRIS",
			CALISILIYORA_GONDER = "CALISILIYORA_GONDER",
			IADE_ONAY = "IADE_ONAY", TAMAMLANDI_ONAY = "TAMAMLANDI_ONAY",
			KAPATMA_GIRIS = "KAPATMA_GIRIS", KAPATMA_ONAY = "KAPATMA_ONAY",
			GERI_GONDER = "GERI_GONDER";

	@MksService(serviceName = MksServiceEnum.MKK_HK73_PROCESS)
	public SP saveOrUpdate(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {

			String hisseIsin = spin.getAsString("HISSE_ISIN");
			Date takasTarihi = "".equals(spin.getAsString("TAKAS_TARIHI")) ? null : MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("TAKAS_TARIHI"));
			BigDecimal islemTLTutari = spin.get("ISLEM_TL_TUTARI").toBigDecimal();
			BigDecimal talepMiktari = spin.get("TALEP_MIKTARI").toBigDecimal();
			String hesapNo1 = spin.getAsString("HESAP1");
			String uye1 = spin.getAsString("UYE1");
			String uye2 = spin.getAsString("UYE2");
			String talepNo = spin.getAsString("TALEP_NO");
			String taxId = spin.getAsString("TAX_ID");
			String musteriRef = spin.getAsString("MUSTERI_REF");
			String islemTipi = spin.getAsString("ISLEM_TIPI");
			String aciklama = spin.getAsString("ACIKLAMA");
			Date islemTarihi = "".equals(spin.getAsString("ISLEM_TARIHI")) ? null : MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("ISLEM_TARIHI"));
			BigDecimal islemMiktari = spin.get("ISLEM_MIKTARI").toBigDecimal();
			String musteriInfo = spin.getAsString("MUSTERI_INFO");
			String talepTuru = spin.getAsString("TALEP_TURU");
			String komut = spin.getAsString("KOMUT");

			if (islemMiktari.signum() < 1) {// HK130 İşlem Miktarı 0 dan büyük
											// olmalıdır.
				throw new KSPException(ErrorConstants.HK130_errorCode, "İşlem Miktarı 0 dan büyük olmalıdır.");
			}
			if (talepMiktari.signum() < 1) {// HK131 Talep Miktarı 0 dan büyük
											// olmalıdır.
				throw new KSPException(ErrorConstants.HK131_errorCode, "Talep Miktarı 0 dan büyük olmalıdır.");
			}

			if ("DIGER".equals(talepTuru) && "".equals(aciklama)) {
				throw new KSPException(ErrorConstants.HK132_errorCode, "Talep Türü 'Diğer' seçilmişse, Açıklama girmek zorunludur.");
			}
			session = HibernateUtil.getSession();

			MbrTransmission mt = null;

			if (EKLE.equals(komut)) {

				if (uye1.equals(uye2)) {//
					throw new KSPException(ErrorConstants.HK141_errorCode, "Talep Sahibi Üye, Talep Edilen Üyeden farklı olmalıdır");
				}

				mt = new MbrTransmission();

				mt.setRequestNo(HibernateUtil.sequenceGenerator("SEQ_MBR_TRANS_REQ_ID"));

				mt.setOpStat("GR");

			}
			else {// talepNoya gore mtyi bul
				Query q = session.createQuery("select mt from MbrTransmission mt where mt.requestNo=:reqNo");

				q.setParameter("reqNo", talepNo);
				List l = q.list();
				boolean invalid_mt = (l.size() < 1);
				String oldOpStat = "";
				if (!invalid_mt) {
					mt = (MbrTransmission) l.get(0);
					oldOpStat = mt.getOldOpStat();
					mt.setOldOpStat(mt.getOpStat());// op_stat-->old_op_stat
				}

				/// HATA KONTROLLERI VE YENI DURUM KODLARININ ATANMASI
				if (GUNCELLE.equals(komut)) {// GUNCELLE
					if (invalid_mt || !("IAO".equals(mt.getOpStat()) || "TMO".equals(mt.getOpStat()))) {
						throw new KSPException(ErrorConstants.HK133_errorCode, "");
					}
					mt.setOpStat("GR");
				}
				if (IPTAL.equals(komut)) {// IPTAL
					if (invalid_mt || !"GR".equals(mt.getOpStat())) {
						throw new KSPException(ErrorConstants.HK134_errorCode, "");
					}
					mt.setOpStat("IP");
				}
				if (ONAY.equals(komut)) {// ONAY
					if (invalid_mt || !"GR".equals(mt.getOpStat())) {
						throw new KSPException(ErrorConstants.HK134_errorCode, "");
					}
					mt.setOpStat("ON");
				}
				if (CALISILIYOR.equals(komut)) {
					if (invalid_mt || !"ON".equals(mt.getOpStat())) {
						throw new KSPException(ErrorConstants.HK135_errorCode, "");
					}
					mt.setOpStat("CL");
				}
				if (IADE_GIRIS.equals(komut)) {
					if (invalid_mt || !("ON".equals(mt.getOpStat()) || "CL".equals(mt.getOpStat()))) {
						throw new KSPException(ErrorConstants.HK136_errorCode, "");
					}
					mt.setOpStat("IAG");
				}
				if (TAMAMLANDI_GIRIS.equals(komut)) {
					if (invalid_mt || !("ON".equals(mt.getOpStat()) || "CL".equals(mt.getOpStat()))) {
						throw new KSPException(ErrorConstants.HK136_errorCode, "");
					}
					mt.setOpStat("TMG");
				}
				if (CALISILIYORA_GONDER.equals(komut)) {
					if (invalid_mt || !("IAG".equals(mt.getOpStat()) || "TMG".equals(mt.getOpStat()))) {
						throw new KSPException(ErrorConstants.HK140_errorCode, "");
					}
					mt.setOpStat("CL");
				}
				if (IADE_ONAY.equals(komut)) {
					if (invalid_mt || !"IAG".equals(mt.getOpStat())) {
						throw new KSPException(ErrorConstants.HK137_errorCode, "");
					}
					mt.setOpStat("IAO");
				}
				if (TAMAMLANDI_ONAY.equals(komut)) {
					if (invalid_mt || !"TMG".equals(mt.getOpStat())) {
						throw new KSPException(ErrorConstants.HK138_errorCode, "");
					}
					mt.setOpStat("TMO");
				}
				if (KAPATMA_GIRIS.equals(komut)) {//
					if (invalid_mt || !("IAO".equals(mt.getOpStat()) || "TMO".equals(mt.getOpStat()))) {
						throw new KSPException(ErrorConstants.HK133_errorCode, "");
					}
					mt.setOpStat("KPG");
				}
				if (KAPATMA_ONAY.equals(komut)) {
					if (invalid_mt || !"KPG".equals(mt.getOpStat())) {
						throw new KSPException(ErrorConstants.HK139_errorCode, "");
					}
					mt.setOpStat("KPO");
				}
				if (GERI_GONDER.equals(komut)) {
					if (invalid_mt || !"KPG".equals(mt.getOpStat())) {
						throw new KSPException(ErrorConstants.HK139_errorCode, "");
					}
					mt.setOpStat(oldOpStat);// ESKI OP_STATA GECER
				}
			}

			Member sdrMbr = session.get(Member.class, RightUsingUtil.call_ACCOUNT_GET_MEMBER(uye1, "", "").getAsString("MBR_OID"));
			mt.setSdrMbr(sdrMbr);

			Account sdrAcc = session.get(Account.class, RightUsingUtil.getAccountOid(uye1, hesapNo1));
			mt.setSdrAcc(sdrAcc);

			mt.setTaxId(taxId);
			mt.setTransType(islemTipi);

			mt.setTransDate(islemTarihi);
			mt.setExcDate(takasTarihi);

			IsinsMic isinMic = session.get(IsinsMic.class,
					RightUsingUtil.getIsinMicsFromIsin(hisseIsin).getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
			mt.setIsinMic(isinMic);

			mt.setTransAmount(islemMiktari);
			mt.setTransTLAmount(islemTLTutari);
			mt.setRequestType(talepTuru);
			mt.setRequestAmount(talepMiktari);

			Member rcvMbr = session.get(Member.class, RightUsingUtil.call_ACCOUNT_GET_MEMBER(uye2, "", "").getAsString("MBR_OID"));
			mt.setRcvMbr(rcvMbr);

			mt.setCustomerNo(musteriInfo);
			mt.setCustomerRef(musteriRef);
			mt.setNote(aciklama);

			mt.setGenDate(new MKKDateTime().getDateTime());
			mt.setGenTime(MKKDateTimeUtil.formatAsTime());

			mt.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.saveOrUpdate(mt);

			createMbrTransmissionLog(mt, spin.getAsString("MESSAGE_OID"));

			session.flush();
			spin.put("UYE_UNVAN1", mt.getSdrMbr().getTitle());
			spin.put("UYE_UNVAN2", mt.getRcvMbr().getTitle());
			spin.put("OLD_OP_STAT", mt.getOldOpStat());
			spin.put("NEW_OP_STAT", mt.getOpStat());
			spin.put("TALEP_NO", mt.getRequestNo());
			RightUsingUtil.makeNotification(
					spin, ErrorConstants._0000_errorCode,
					spin.getAsString("ORDER_INDEX"),
					spin.getAsString("MESSAGE_OID"),
					spin.getAsString("SENDER_MEMBER"),
					spin.getAsString("PURPOSE"),
					KSPConstants.HAK_KULLANIM, "", true);

			spout.put("TALEP_NO", mt.getRequestNo());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	private static void createMbrTransmissionLog(MbrTransmission mt, String msgOid) throws KSPException {

		try {

			Session session = HibernateUtil.getSession();

			MbrTransmissionLog mtl = new MbrTransmissionLog();
			mtl.setMbrTrans(mt);
			mtl.setCustomerNo(mt.getCustomerNo());
			mtl.setCustomerRef(mt.getCustomerRef());
			mtl.setExcDate(mt.getExcDate());
			mtl.setGenDate(mt.getGenDate());
			mtl.setGenTime(mt.getGenTime());
			mtl.setIsinMic(mt.getIsinMic());
			mtl.setNote(mt.getNote());
			mtl.setOpStat(mt.getOpStat());
			mtl.setRcvMbr(mt.getRcvMbr());
			mtl.setRequestAmount(mt.getRequestAmount());
			mtl.setRequestNo(mt.getRequestNo());
			mtl.setRequestType(mt.getRequestType());
			mtl.setSdrAcc(mt.getSdrAcc());
			mtl.setSdrMbr(mt.getSdrMbr());
			mtl.setTaxId(mt.getTaxId());
			mtl.setTransAmount(mt.getTransAmount());
			mtl.setTransDate(mt.getTransDate());
			mtl.setTransTLAmount(mt.getTransTLAmount());
			mtl.setTransType(mt.getTransType());

			mtl.setMsgOid(msgOid);

			session.save(mtl);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@MksService(serviceName = MksServiceEnum.MKK_HK73_LIST)
	public SP list(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String rbAction = spin.getAsString("RB_ACTION");
			String talepNo = spin.getAsString("TALEP_NO");
			String uye1 = spin.getAsString("UYE1");
			String uye2 = spin.getAsString("UYE2");

			boolean talepNoDolu = !"".equals(talepNo);
			boolean uye1Dolu = !"".equals(uye1);
			boolean uye2Dolu = !"".equals(uye2);

			StringBuilder sqlBuff = new StringBuilder("from MbrTransmission mt where 1=1 ");

			sqlBuff.append(" and mt.opStat in (:opStats)");

			if (talepNoDolu) {
				sqlBuff.append(" and mt.requestNo =:reqNo ");
			}
			if (uye1Dolu) {
				sqlBuff.append(" and mt.sdrMbr.mbrId =:mbrId1 ");
			}
			if (uye2Dolu) {
				sqlBuff.append(" and mt.rcvMbr.mbrId =:mbrId2 ");
			}

			Query q = session.createQuery(sqlBuff.toString());

			if (talepNoDolu)
				q.setParameter("reqNo", talepNo);
			if (uye1Dolu)
				q.setParameter("mbrId1", uye1);
			if (uye2Dolu)
				q.setParameter("mbrId2", uye2);

			List opStats = new ArrayList();

			if ("RB11".equals(rbAction)) {// Onaylanacaklar
				opStats.add("GR");
			}
			else if ("RB12".equals(rbAction)) {// Kapatma Girişe Gelenler
				opStats.add("TMO");
				opStats.add("IAO");
			}
			else if ("RB13".equals(rbAction)) {// Kapatma Onaya Gelenler
				opStats.add("KPG");
			}
			else if ("RB21".equals(rbAction)) {// Kabul Girişe Gelenler
				opStats.add("ON");
				opStats.add("CL");
			}
			else if ("RB22".equals(rbAction)) {// Kabul Onaya Gelenler
				opStats.add("TMG");
				opStats.add("IAG");
			}
			q.setParameterList("opStats", opStats);

			List l = q.list();
			for (int i = 0; i < l.size(); i++) {
				MbrTransmission mt = (MbrTransmission) l.get(i);

				AccsInMbr sdrAim = (AccsInMbr) mt.getSdrAcc().getAccsInMbrs();

				spout.put("TABLE", i, "TALEP_NO", mt.getRequestNo());
				spout.put("TABLE", i, "UYE1", mt.getSdrMbr().getMbrId());
				spout.put("TABLE", i, "UYE_UNVAN1", mt.getSdrMbr().getTitle());
				spout.put("TABLE", i, "ISLEM_TIPI", mt.getTransType());
				spout.put("TABLE", i, "TALEP_TURU", mt.getRequestType());
				spout.put("TABLE", i, "UYE2", mt.getRcvMbr().getMbrId());
				spout.put("TABLE", i, "UYE_UNVAN2", mt.getRcvMbr().getTitle());
				spout.put("TABLE", i, "ACIKLAMA", mt.getNote());
				spout.put("TABLE", i, "DURUM_KODU", mt.getOpStat());
				spout.put("TABLE", i, "HESAP1", sdrAim.getMbrAccNo());
				spout.put("TABLE", i, "TAX_ID", mt.getTaxId());
				spout.put("TABLE", i, "ISLEM_TARIHI", null == mt.getTransDate() ? "" : MKKDateTimeUtil.formatAsMKKDate(mt.getTransDate()));
				spout.put("TABLE", i, "TAKAS_TARIHI", null == mt.getExcDate() ? "" : MKKDateTimeUtil.formatAsMKKDate(mt.getExcDate()));
				spout.put("TABLE", i, "HISSE_ISIN", mt.getIsinMic().getIsin().getIsin());
				spout.put("TABLE", i, "ISLEM_MIKTARI", mt.getTransAmount());
				spout.put("TABLE", i, "ISLEM_TL_TUTARI", mt.getTransTLAmount());
				spout.put("TABLE", i, "TALEP_MIKTARI", mt.getRequestAmount());
				spout.put("TABLE", i, "MUSTERI_INFO", mt.getCustomerNo());
				spout.put("TABLE", i, "MUSTERI_REF", mt.getCustomerRef());

			}
			spout.put("ROW_COUNT", l.size());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.MKK_HK73_GET_DETAILS)
	public SP getDetails(SP sp) throws KSPException {

		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			String talepNo = sp.getAsString("TALEP_NO");
			Query q = session.createQuery("select mt from MbrTransmission mt where mt.requestNo=:reqNo");

			q.setParameter("reqNo", talepNo);

			List l = q.list();
			MbrTransmission mt = (MbrTransmission) l.get(0);

			AccsInMbr sdrAim = (AccsInMbr) mt.getSdrAcc().getAccsInMbrs();

			spout.put("UYE1", mt.getSdrMbr().getMbrId());
			spout.put("UYE_UNVAN1", mt.getSdrMbr().getTitle());
			spout.put("HESAP1", sdrAim.getMbrAccNo());
			spout.put("TAX_ID", mt.getTaxId());
			spout.put("ISLEM_TIPI", mt.getTransType());
			spout.put("ISLEM_TARIHI", null == mt.getTransDate() ? "" : MKKDateTimeUtil.formatAsMKKDate(mt.getTransDate()));
			spout.put("TAKAS_TARIHI", null == mt.getExcDate() ? "" : MKKDateTimeUtil.formatAsMKKDate(mt.getExcDate()));
			spout.put("HISSE_ISIN", mt.getIsinMic().getIsin().getIsin());
			spout.put("ISLEM_MIKTARI", mt.getTransAmount());
			spout.put("ISLEM_TL_TUTARI", mt.getTransTLAmount());
			spout.put("TALEP_TURU", mt.getRequestType());
			spout.put("TALEP_MIKTARI", mt.getRequestAmount());
			spout.put("UYE2", mt.getRcvMbr().getMbrId());
			spout.put("UYE_UNVAN2", mt.getRcvMbr().getTitle());
			spout.put("MUSTERI_INFO", mt.getCustomerNo());
			spout.put("MUSTERI_REF", mt.getCustomerRef());
			spout.put("ACIKLAMA", mt.getNote());

			spout.put("TALEP_NO", mt.getRequestNo());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}