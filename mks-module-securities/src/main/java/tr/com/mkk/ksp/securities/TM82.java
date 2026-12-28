package tr.com.mkk.ksp.securities;

import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.SecOpState;

/**
 * TM82-Kıymet İşlem Durumu Tanımlama,Güncelleme ve Silme Onay/İptal Servisleri
 * 
 * @date 20.03.2008
 * @author yyilmaz
 */
@Component(name = MksComponent.Securities)
public class TM82 {

	/**
	 * <b>Servis adi: </b>SECURITIES_TM82_GET_SEC_OP_STATE_BY_OP_STATE <br>
	 * <b>Amac: </b> TM82'deki tabloyu doldurur. <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM82_GET_SEC_OP_STATE_BY_OP_STATE)
	public SP getSecOpStateByOpStateAndIsin(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			String isin = inSp.getAsString("ISIN");
			String mic = inSp.getAsString("MIC");
			String isinMicOid = null;

			if (!StringUtils.isEmpty(isin) && !StringUtils.isEmpty(mic)) {
				SP temp = new SP();
				temp.put("ISIN", inSp.getAsString("ISIN"));
				temp.put("MIC", inSp.getAsString("MIC"));
				temp
						.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				temp = ServiceExecuter.execute(temp);
				isinMicOid = temp.getAsString("ISIN_MIC_OID");
			}
			String opStat = inSp.getAsString("OP_STAT");

			StringBuilder strSql = new StringBuilder();

			strSql
					.append("select sop.objid,sop.isinMicOid,i.isin,sop.exchangeState,sop.ofExchangeState,sop.legalState ");
			strSql.append("from SecOpState sop,IsinsMic im,Isin i ");
			strSql.append("Where ");
			strSql.append("im.objid=sop.isinMicOid ");
			strSql.append("and im.isin=i.objid ");
			strSql.append("and sop.opStat=:opStat ");
			strSql.append("and sop.state='A' ");
			strSql.append("and sop.recordStatus='A' ");
			strSql.append("and im.recordStatus='A' ");
			strSql.append("and i.recordStatus='A' ");

			if (!StringUtils.isEmpty(isinMicOid)) {
				strSql.append("and sop.isinMicOid=:isinMicOid ");
			}

			Query<?> query = session.createQuery(strSql.toString());
			query.setParameter("opStat", opStat);

			if (!StringUtils.isEmpty(isinMicOid)) {
				query.setParameter("isinMicOid", isinMicOid);
			}

			/*
			 * Database'de kayıtlı olan verilerin TM82 tabloda daha anlamlı çıkması sağlanmaktadır.
			 */
			HashMap hashMap = new HashMap();
			hashMap.put("1", "Geçici İşlem Görmekten Men");
			hashMap.put("2", "Borsa Pazarlarından Sürekli İhraç");
			hashMap.put("E", "Evet");
			hashMap.put("I", "İflas");
			hashMap.put("T", "Tasfiye");

			List secOpStatList = query.list();
			if (secOpStatList.size() > 0) {
				for (int i = 0; i < secOpStatList.size(); i++) {
					Object[] bagList = (Object[]) secOpStatList.get(i);

					outSp.put("LIST", i, "OBJID", null == bagList[0] ? "" : bagList[0].toString());
					outSp.put("LIST", i, "ISIN_MIC_OID", null == bagList[1] ? "" : bagList[1].toString());
					outSp.put("LIST", i, "ISIN", null == bagList[2] ? "" : bagList[2].toString());

					if (null == bagList[3])
						outSp.put("LIST", i, "EXCHANGE_STATE", " ");
					else if (bagList[3].equals("1"))
						outSp.put("LIST", i, "EXCHANGE_STATE", hashMap.get("1").toString());
					else if (bagList[3].equals("2"))
						outSp.put("LIST", i, "EXCHANGE_STATE", hashMap.get("2").toString());

					if (null == bagList[4])
						outSp.put("LIST", i, "OF_EXCHANGE_STATE", " ");
					else if (bagList[4].equals("E"))
						outSp.put("LIST", i, "OF_EXCHANGE_STATE", hashMap.get("E").toString());

					if (null == bagList[5])
						outSp.put("LIST", i, "LEGAL_STATE", " ");
					else if (bagList[5].equals("T"))
						outSp.put("LIST", i, "LEGAL_STATE", hashMap.get("T").toString());
					else if (bagList[5].equals("I"))
						outSp.put("LIST", i, "LEGAL_STATE", hashMap.get("I").toString());

				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM82_APPROVE_NEW_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM82 Tanımlama Giriş durumundaki kayıtları onaylama işlemi <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM82_APPROVE_NEW_SEC_OP_STATE)
	public SP approveCreateSP(SP inSp) throws KSPException {

		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();

			String isinMicOid = inSp.getAsString("ISIN_MIC_OID");

			// TM802 Kontrolü
			/**
			 * İlgili kıymete ait OP_STAT:GR durumunda bekleyen STATE:"A" kayıt olmalıdır
			 */
			List secOpStateList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_GIRIS, KSPConstants.ACTIVE, isinMicOid);

			if (secOpStateList.size() == 0) {
				throw new KSPException(ErrorConstants.TM802_errorCode,
						"İlgili kıymetin Giriş durumunda kaydı bulunmamaktadır.");
			}

			/** Tablodan seçilen kayıt için giriş onay işlemi yapılıyor */

			SecOpState ob = session.get(SecOpState.class, inSp
					.getAsString("OBJID"));

			/*
			 * Seçilen OP_STAT=GR, STATE=A ve REC_STAT=A olan kaydın STATE=P olarak güncellenir
			 */
			ob.setState("P");
			session.update(ob);
			session.flush();

			/* Giriş onay durumunda yeni bir kayıt atılır. */
			SecOpState newSop = new SecOpState();
			newSop.setIsinMicOid(ob.getIsinMicOid());
			newSop.setOpStat("ON");
			newSop.setState("A");
			newSop.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			newSop.setExchangeState(ob.getExchangeState());
			newSop.setOfExchangeState(ob.getOfExchangeState());
			newSop.setLegalState(ob.getLegalState());

			session.save(newSop);
			session.flush();

			// yapılan işlemi BİLDİRİM sistemine iletilir
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1),
					ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM82_CANCEL_NEW_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM82 Tanımlama Giriş durumundaki kayıtları iptal etme işlemi <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM82_CANCEL_NEW_SEC_OP_STATE)
	public SP cancelCreateSP(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();

			String isinMicOid = inSp.getAsString("ISIN_MIC_OID");

			// TM802 Kontrolü
			/**
			 * İlgili kıymete ait OP_STAT:GR durumunda bekleyen STATE:"A" kayıt olmalıdır
			 */
			List secOpStateList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_GIRIS, KSPConstants.ACTIVE, isinMicOid);
			if (secOpStateList.size() == 0) {
				throw new KSPException(ErrorConstants.TM802_errorCode,
						"İlgili kıymetin Giriş durumunda kaydı bulunmamaktadır.");
			}

			/** Tablodan seçilen kayıt için giriş iptal işlemi yapılıyor. */
			SecOpState ob = session.get(SecOpState.class, inSp
					.getAsString("OBJID"));

			/*
			 * Seçilen OP_STAT=GR, STATE=A ve REC_STAT=A olan kaydın STATE=P ve REC_STAT=D olarak güncellenir
			 */
			ob.setState("P");
			ob.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(ob);
			session.flush();

			// yapılan işlemi BİLDİRİM sistemine iletilir
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1),
					ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM82_APPROVE_UPDATE_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM82 Güncelleme Giriş durumundaki kayıtları onaylama işlemi <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM82_APPROVE_UPDATE_SEC_OP_STATE)
	public SP approveUpdateSP(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();

			String isinMicOid = inSp.getAsString("ISIN_MIC_OID");

			// TM803 Kontrolü
			/**
			 * İlgili kıymete ait OP_STAT:GN durumunda bekleyen STATE:"A" kayıt olmalıdır
			 */
			List secOpStateList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_GUNCELLEME, KSPConstants.ACTIVE, isinMicOid);

			if (secOpStateList.size() == 0) {
				throw new KSPException(ErrorConstants.TM803_errorCode,
						"İlgili kıymetin Güncelleme Giriş durumunda kaydı bulunmamaktadır.");
			}

			/** Tablodan seçilen kayıt için güncelleme onay işlemi yapılıyor */

			SecOpState ob = session.get(SecOpState.class, inSp
					.getAsString("OBJID"));

			/*
			 * Kıymet İşlem Durum Listesinde OP_STAT=ON, STATE=P ve REC_STAT=A olan kaydın REC_STAT=D olarak güncellenir
			 */
			List oldList = SecuritiesUtil.secOpStateList(KSPConstants.ONAY , KSPConstants.PASSIVE, isinMicOid);

			SecOpState oldSop = (SecOpState) oldList.get(0);
			oldSop.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(oldSop);
			session.flush();

			/*
			 * Seçilen OP_STAT=GN, STATE=A ve REC_STAT=A olan kaydın STATE=P olarak güncellenir
			 */
			ob.setState("P");
			session.update(ob);
			session.flush();

			/*
			 * İletilen bilgiler OP_STAT : "ON" durum kodu, STATE : "A" Aktif, RECORD_STATUS : "A" olacak şekilde kaydedilir.
			 */
			/* Güncelleme onay durumunda yeni bir kayıt atılır. */
			SecOpState newSop = new SecOpState();
			newSop.setIsinMicOid(ob.getIsinMicOid());
			newSop.setOpStat("ON");
			newSop.setState("A");
			newSop.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			newSop.setExchangeState(ob.getExchangeState());
			newSop.setOfExchangeState(ob.getOfExchangeState());
			newSop.setLegalState(ob.getLegalState());

			session.save(newSop);
			session.flush();

			// yapılan işlemi BİLDİRİM sistemine iletilir
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1),
					ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM82_CANCEL_UPDATE_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM82 Güncelleme Giriş durumundaki kayıtları iptal etme işlemi <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM82_CANCEL_UPDATE_SEC_OP_STATE)
	public SP cancelUpdateSP(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			String isinMicOid = inSp.getAsString("ISIN_MIC_OID");

			// TM803 Kontrolü
			/**
			 * İlgili kıymete ait OP_STAT:GN durumunda bekleyen STATE:"A" kayıt olmalıdır
			 */
			List secOpStateList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_GUNCELLEME, KSPConstants.ACTIVE, isinMicOid);

			if (secOpStateList.size() == 0) {
				throw new KSPException(ErrorConstants.TM803_errorCode,
						"İlgili kıymetin Güncelleme Giriş durumunda kaydı bulunmamaktadır.");
			}

			/**
			 * Tablodan seçilen kayıt için güncelleme iptal işlemi yapılıyor.
			 */
			SecOpState ob = session.get(SecOpState.class, inSp
					.getAsString("OBJID"));

			/*
			 * Seçilen OP_STAT=GN, STATE=A ve REC_STAT=A olan kaydın STATE=P ve REC_STAT=D olarak güncellenir
			 */
			ob.setState("P");
			ob.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(ob);

			/*
			 * OP_STAT : "ON", durum kodu STATE : "P" REC_STAT : "A" olan kayıt STATE : "A" Aktif olarak güncellenir.
			 */
			List oldList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_ONAY, KSPConstants.PASSIVE, isinMicOid);
			SecOpState oldSop = (SecOpState) oldList.get(0);
			oldSop.setState("A");
			session.update(oldSop);

			session.flush();

			// yapılan işlemi BİLDİRİM sistemine iletilir
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1),
					ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM82_APPROVE_DELETE_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM82 Silme Giriş durumundaki kayıtları Onaylama işlemi <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM82_APPROVE_DELETE_SEC_OP_STATE)
	public SP approveDeleteSP(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();

			String isinMicOid = inSp.getAsString("ISIN_MIC_OID");

			// TM804 Kontrolü
			/**
			 * İlgili kıymete ait OP_STAT:SG durumunda bekleyen STATE:"A" kayıt olmalıdır
			 */
			List secOpStateList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_SILME, KSPConstants.ACTIVE, isinMicOid);

			if (secOpStateList.size() == 0) {
				throw new KSPException(ErrorConstants.TM804_errorCode,
						"İlgili kıymetin Silme Giriş durumunda kaydı bulunmamaktadır.");
			}

			/** Tablodan seçilen kayıt için silme onay işlemi yapılıyor */

			/*
			 * Kıymet İşlem Durum Listesinde OP_STAT=SG State=A Rec_Stat=A olan kaydın State=P yapılıyor.
			 */
			SecOpState validRecord = (SecOpState) secOpStateList.get(0);
			validRecord.setState("P");
			session.update(validRecord);
			session.flush();

			SecOpState ob = session.get(SecOpState.class, inSp
					.getAsString("OBJID"));

			/*
			 * Kıymet İşlem Durum Listesinde OP_STAT=ON, STATE=P ve REC_STAT=A olan kaydın REC_STAT=D olarak güncellenir
			 */
			List oldList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_ONAY, KSPConstants.PASSIVE, isinMicOid);
			SecOpState oldSop = (SecOpState) oldList.get(0);
			oldSop.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(oldSop);
			session.flush();

			/*
			 * İletilen bilgiler OP_STAT : "SO" durum kodu, STATE : "A" Aktif, RECORD_STATUS : "A" olacak şekilde kaydedilir.
			 */
			/* Güncelleme onay durumunda yeni bir kayıt atılır. */
			SecOpState newSop = new SecOpState();
			newSop.setIsinMicOid(ob.getIsinMicOid());
			newSop.setOpStat("SO");
			newSop.setState("A");
			newSop.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			newSop.setExchangeState(ob.getExchangeState());
			newSop.setOfExchangeState(ob.getOfExchangeState());
			newSop.setLegalState(ob.getLegalState());

			session.save(newSop);
			session.flush();

			// yapılan işlemi BİLDİRİM sistemine iletilir
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1),
					ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM82_CANCEL_DELETE_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM82 Silme Giriş durumundaki kayıtları iptal etme işlemi <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM82_CANCEL_DELETE_SEC_OP_STATE)
	public SP cancelDeleteSP(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			String isinMicOid = inSp.getAsString("ISIN_MIC_OID");

			// TM804 Kontrolü
			/**
			 * İlgili kıymete ait OP_STAT:GR durumunda bekleyen STATE:"A" kayıt olmalıdır
			 */
			List secOpStateList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_SILME, KSPConstants.ACTIVE, isinMicOid);

			if (secOpStateList.size() == 0) {
				throw new KSPException(ErrorConstants.TM804_errorCode,
						"İlgili kıymetin Silme Giriş durumunda kaydı bulunmamaktadır.");
			}

			/** Tablodan seçilen kayıt için silme iptal işlemi yapılıyor. */
			SecOpState ob = session.get(SecOpState.class, inSp
					.getAsString("OBJID"));

			/*
			 * Seçilen OP_STAT=SG, STATE=A ve REC_STAT=A olan kaydın STATE=P ve REC_STAT=D olarak güncellenir
			 */
			ob.setState("P");
			ob.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(ob);

			/*
			 * OP_STAT : "ON", durum kodu STATE : "P" REC_STAT : "A" olan kayıt STATE : "A" Aktif olarak güncellenir.
			 */
			List oldList = SecuritiesUtil.secOpStateList(KSPConstants.OP_STAT_ONAY, KSPConstants.PASSIVE, isinMicOid);
			SecOpState oldSop = (SecOpState) oldList.get(0);
			oldSop.setState("A");
			session.update(oldSop);

			session.flush();

			// yapılan işlemi BİLDİRİM sistemine iletilir
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1),
					ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

}