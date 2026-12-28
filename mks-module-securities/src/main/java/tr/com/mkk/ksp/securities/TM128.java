/*
 * Created on 25.Ara.2006
 */
package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA_CP_GUNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_FIELD_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DBACouponDesc;
import tr.com.mkk.ksp.securities.orm.DBADesc;
import tr.com.mkk.ksp.securities.orm.DDBSCoupon;
import tr.com.mkk.ksp.securities.orm.DDBSDesc;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author meroglu
 */
public class TM128 {

	public static SP processTM128_APPROVE(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		Iterator it = null;
		DBADesc dbaDesc = null;
		ArrayList faizOdemeTarihiListesi = new ArrayList();

		String userCode = spin.getAsString(PARAM_KEY_SENDER);
		String msgFunction = spin.getAsString(PARAM_KEY_PURPOSE);
		String msgType = spin.getAsString(PARAM_KEY_TYPE);
		String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
		String messageIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String kiymetSinifi = spin.getAsString(PARAM_KEY_KIYMET_SINIFI);

		SP privilage = new SP();
		privilage.put(PARAM_KEY_USER_CODE, userCode);
		privilage.put(PARAM_KEY_MSG_TYPE, msgType);
		privilage.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
		privilage.put(PARAM_KEY_MBR_ID, senderMember);
		SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

		try {
			session = HibernateUtil.getSession();

			if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
				Query<?> query = session.createQuery("select dbaDesc from DBADesc dbaDesc " + "where dbaDesc.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_DBA_OBJID));

				it = query.iterate();

				dbaDesc = (DBADesc) it.next();
				Isin isin = session.get(Isin.class, dbaDesc.getIsinOid());
				if (!dbaDesc.getOpStat().equals(SecuritiesConstants.OP_STAT_ENTRY))
					throw new KSPException(ErrorConstants.TM971_errorCode, "DBA_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");

				for (int l = 0; l < spin.getSize(PARAM_KEY_DBA_CP_GUNC); l++) {

					if (isDbaCouponDescOpstatEntry(spin.getAsString(PARAM_KEY_DBA_CP_GUNC, l, PARAM_KEY_CP_OBJID))) {
						throw new KSPException(ErrorConstants.TM972_errorCode, "DBA_COUPON_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");
					}
				}

				if (dbaDesc.getOpType().equals(SecuritiesConstants.OP_TYPE_DESC)) {
					SP ddbsDescSP = new SP();
					try {
						ddbsDescSP.setServiceName(MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSDESC_BY_ISINOID);
						ddbsDescSP.put(PARAM_KEY_ISIN_OID, dbaDesc.getIsinOid());
						ddbsDescSP = ServiceExecuter.execute(ddbsDescSP);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.INFO,"DDBS_DESC kaydı sorgulanırken hata almıştır.");
					}
					if (ddbsDescSP.existsKey(PARAM_KEY_OBJID))
						throw new KSPException(ErrorConstants.TM969_errorCode,
								"İlgili ISIN Kodu için DDBS_DESC ve DDBS_COUPONS listesinde kayıt olmamalıdır.");
				}
				/**
				 * TM881 : Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.
				 */
				int counter = 0;
				for (int i = 0; i < spin.getSize(PARAM_KEY_DBA_CP_GUNC); i++) {
					if (spin.existsAndNotBlank(PARAM_KEY_DBA_CP_GUNC, i, PARAM_KEY_CP_OBJID))
						counter++;
				}
				int kuponSayisi = null != isin.getKuponSayisi() ? isin.getKuponSayisi().intValue() : 0;
				if (0 != kuponSayisi && kuponSayisi != counter)
					throw new KSPException(ErrorConstants.TM881_errorCode, "Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.");

				IsinsMic im = SecuritiesUtil._getDefinedOBj(SecuritiesUtil._getIsin("", dbaDesc.getIsinOid()).getIsin(), "");

				DDBSDesc ddbsDesc = null;

				if (dbaDesc.getOpType().equals(SecuritiesConstants.OP_TYPE_UPDATE)) {

					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSDESC_BY_ISINOID);
					tempSP.put(PARAM_KEY_ISIN_OID, isin.getObjid());
					tempSP = ServiceExecuter.execute(tempSP);

					SP ddbsDescSP = new SP();
					ddbsDescSP.setServiceName(MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSDESC_BY_ISINOID);
					ddbsDescSP.put(PARAM_KEY_ISIN_OID, dbaDesc.getIsinOid());
					ddbsDescSP = ServiceExecuter.execute(ddbsDescSP);
					String ddbsDescOid = ddbsDescSP.getAsString(PARAM_KEY_OBJID);
					ddbsDesc = session.get(DDBSDesc.class, ddbsDescOid);
				}
				else {
					compareLogDbaDesc(null, dbaDesc, messageIdOid, im != null ? im.getObjid() : "");
					ddbsDesc = new DDBSDesc();
				}

				ddbsDesc.setAciklama(dbaDesc.getAciklama());
				ddbsDesc.setDispSayGost(dbaDesc.getDispSayGost());
				ddbsDesc.setFaizOrani(dbaDesc.getFaizOrani());
				ddbsDesc.setFaizOraniDegismezi(dbaDesc.getFaizOraniDegismezi());
				ddbsDesc.setFaizOraniTuru(dbaDesc.getFaizOraniTuru());
				ddbsDesc.setFiyatlandirmaTabani(dbaDesc.getFiyatlandirmaTabani());
				ddbsDesc.setGecersizlikGost(dbaDesc.getGecersizlikGost());
				ddbsDesc.setIhaleBaslFiyati(dbaDesc.getIhaleBaslFiyati());
				ddbsDesc.setIhaleNo(dbaDesc.getIhaleNo());
				ddbsDesc.setIhaleTarihi(dbaDesc.getIhaleTarihi());
				ddbsDesc.setIhracTarihi(isin.getExportDate());
				ddbsDesc.setIhracTuru(dbaDesc.getIhracTuru());
				ddbsDesc.setIsinOid(dbaDesc.getIsinOid());
				ddbsDesc.setItfaKuru(dbaDesc.getItfaKuru());
				ddbsDesc.setKiymetAdi(isin.getIsinDesc());
				ddbsDesc.setKiymetNevi(dbaDesc.getKiymetNevi());
				ddbsDesc.setKuponSikligi(dbaDesc.getKuponSikligi());
				ddbsDesc.setSatilmazlikGost(dbaDesc.getSatilmazlikGost());
				ddbsDesc.setStripIsinOid(dbaDesc.getStripUstIsinOid());
				ddbsDesc.setVergiOrani(dbaDesc.getVergiOrani());
				ddbsDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				ddbsDesc.setDbaDescOid(dbaDesc.getObjid());
				EntityUtil.saveOrUpdateEntity(ddbsDesc);

				// DDBS_COUPON tablosundaki ilgili isin icin olan kayitlar
				// silinip, DBA_COUPON_DESC tablosundaki ilgili kayıtlar
				// bu tabloya kaydedilir.
				query = session.createQuery("select dcg from DDBSCoupon dcg " + "where dcg.isinOid = :isinOid ");
				query.setParameter("isinOid", dbaDesc.getIsinOid());
				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					DDBSCoupon dbCpn = (DDBSCoupon) list.get(i);
					dbCpn.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(dbCpn);
				}

				spin.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				spin.put(PARAM_KEY_ISIN, isin.getIsin());
				spin.removeAll(PARAM_KEY_FAIZ_ODEME_TARIHI);
				spin.removeAll(PARAM_KEY_FAIZ_ORANI);
				spin.removeAll(PARAM_KEY_PRIM_ORANI);
				spin.removeAll(PARAM_KEY_ITFA_KURU);

				for (int i = 0; i < spin.getSize(PARAM_KEY_DBA_CP_GUNC); i++) {
					faizOdemeTarihiListesi.add(spin.getAsString(PARAM_KEY_DBA_CP_GUNC, i, PARAM_KEY_FAIZ_ODEME_TARIHI));
				}
				Collections.sort(faizOdemeTarihiListesi);

				// DBA_COUPON_DESC --> DDBS_COUPON
				for (int l = 0; l < spin.getSize(PARAM_KEY_DBA_CP_GUNC); l++) {
					DBACouponDesc dbaCpDesc = session.get(DBACouponDesc.class, spin.getAsString(PARAM_KEY_DBA_CP_GUNC, l, PARAM_KEY_CP_OBJID));
					dbaCpDesc.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
					dbaCpDesc.setAppMsgIdOid(messageIdOid);
					EntityUtil.saveOrUpdateEntity(dbaCpDesc);

					DDBSCoupon ddbsCp = new DDBSCoupon();
					ddbsCp.setFaizOdemeTarihi(dbaCpDesc.getFaizOdemeTarihi());
					ddbsCp.setFaizOrani(dbaCpDesc.getFaizOrani());
					ddbsCp.setIsinOid(dbaCpDesc.getIsinOid());
					ddbsCp.setItfaKuru(dbaCpDesc.getItfaKuru());
					ddbsCp.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					ddbsCp.setDbaCouponOid(dbaCpDesc.getObjid());
					EntityUtil.saveOrUpdateEntity(ddbsCp);
				}

				// DBA_DESC tablosu guncellenir.
				dbaDesc.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
				dbaDesc.setAppMsgIdOid(messageIdOid);
				EntityUtil.saveOrUpdateEntity(dbaDesc);
				session.flush();

				// PRT-17478 "KIYMET_TIPI, IHRACCI_UYE, ISIN, KIYMET_ADI,
				// ISLEM_TIPI parametreleri gönderilir.
				spin.put(PARAM_KEY_KIYMET_TIPI, isin.getDetClassCode());

				Member mbr = session.get(Member.class, isin.getMbrIdOid());
				spin.put(PARAM_KEY_IHRACCI_UYE, mbr.getMbrId());

				spin.put(PARAM_KEY_ISIN, isin.getIsin());
				spin.put(PARAM_KEY_KIYMET_ADI, isin.getIsinDesc());
				spin.put(PARAM_KEY_ISLEM_TIPI, dbaDesc.getOpType());

				SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
			}

		} // end of main try
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	public static void compareLogDbaDesc(DBADesc oldDbaDesc, DBADesc newDesc, String msgIdOid, String isinMicOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
		try {
			if (oldDbaDesc != null) {
				if (oldDbaDesc.getItfaKuru() != null && newDesc.getItfaKuru() != null) {
					if (oldDbaDesc.getItfaKuru().compareTo(newDesc.getItfaKuru()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_KURU);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getItfaKuru());
						tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getItfaKuru());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldDbaDesc.getItfaKuru() != null || newDesc.getItfaKuru() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KULLANIM_FIYATI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getItfaKuru() != null ? oldDbaDesc.getItfaKuru().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getItfaKuru() != null ? newDesc.getItfaKuru().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldDbaDesc.getFaizOraniTuru(), newDesc.getFaizOraniTuru())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI_TURU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getFaizOraniTuru());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getFaizOraniTuru());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldDbaDesc.getIhracTuru(), newDesc.getIhracTuru())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IHRAC_TURU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getIhracTuru());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getIhracTuru());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldDbaDesc.getAciklama(), newDesc.getAciklama())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ACIKLAMA);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getAciklama());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getAciklama());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldDbaDesc.getIhracGerceklesenUlke(), newDesc.getIhracGerceklesenUlke())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IHRAC_GERCEKLESEN_ULKE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getIhracGerceklesenUlke());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getIhracGerceklesenUlke());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldDbaDesc.getMerkeziSaklamaci(), newDesc.getMerkeziSaklamaci())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MERKEZI_SAKLAMACI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getMerkeziSaklamaci());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getMerkeziSaklamaci());
					ServiceExecuter.execute(tempSP);
				}
				if (oldDbaDesc.getFaizOrani() != null && newDesc.getFaizOrani() != null) {
					if (oldDbaDesc.getFaizOrani().compareTo(newDesc.getFaizOrani()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getFaizOrani());
						tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getFaizOrani());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldDbaDesc.getFaizOrani() != null || newDesc.getFaizOrani() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getFaizOrani() != null ? oldDbaDesc.getFaizOrani().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getFaizOrani() != null ? newDesc.getFaizOrani().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldDbaDesc.getKiymetNevi(), newDesc.getKiymetNevi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KIYMET_NEVI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getKiymetNevi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getKiymetNevi());
					ServiceExecuter.execute(tempSP);
				}
				if (StringUtils.isNotEmpty(oldDbaDesc.getStripUstIsinOid()) && StringUtils.isNotEmpty(newDesc.getStripUstIsinOid())) {
					Isin oldStripIsin = SecuritiesUtil._getIsin("", oldDbaDesc.getStripUstIsinOid());
					Isin newStripIsin = SecuritiesUtil._getIsin("", newDesc.getStripUstIsinOid());
					if (!StringUtils.equals(oldStripIsin.getIsin(), newStripIsin.getIsin())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_STRIP_UST_ISIN);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldStripIsin.getIsin());
						tempSP.put(PARAM_KEY_NEW_VALUE, newStripIsin.getIsin());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (StringUtils.isNotEmpty(oldDbaDesc.getStripUstIsinOid()) || StringUtils.isNotEmpty(newDesc.getStripUstIsinOid())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_STRIP_UST_ISIN);
					tempSP.put(PARAM_KEY_OLD_VALUE, StringUtils.isNotEmpty(oldDbaDesc.getStripUstIsinOid())
							? SecuritiesUtil._getIsin("", oldDbaDesc.getStripUstIsinOid()).getIsin()
							: "");
					tempSP.put(PARAM_KEY_NEW_VALUE, StringUtils.isNotEmpty(newDesc.getStripUstIsinOid())
							? SecuritiesUtil._getIsin("", newDesc.getStripUstIsinOid()).getIsin() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldDbaDesc.getBorsaIslemDurumu(), newDesc.getBorsaIslemDurumu())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_BORSA_ISLEM_DURUMU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getBorsaIslemDurumu());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getBorsaIslemDurumu());
					ServiceExecuter.execute(tempSP);
				}
				if (oldDbaDesc.getItfaHakSahipligiTarihi() != null && newDesc.getItfaHakSahipligiTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldDbaDesc.getItfaHakSahipligiTarihi(), newDesc.getItfaHakSahipligiTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_HAK_SAHIPLIGI_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldDbaDesc.getItfaHakSahipligiTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newDesc.getItfaHakSahipligiTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldDbaDesc.getItfaHakSahipligiTarihi() != null || newDesc.getItfaHakSahipligiTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_HAK_SAHIPLIGI_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getItfaHakSahipligiTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldDbaDesc.getItfaHakSahipligiTarihi())
							: "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getItfaHakSahipligiTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(newDesc.getItfaHakSahipligiTarihi())
							: "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldDbaDesc.getToplamIhracNominali() != null && newDesc.getToplamIhracNominali() != null) {
					if (oldDbaDesc.getToplamIhracNominali().compareTo(newDesc.getToplamIhracNominali()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TOPLAM_IHRAC_NOMINALI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getToplamIhracNominali());
						tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getToplamIhracNominali());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldDbaDesc.getToplamIhracNominali() != null || newDesc.getToplamIhracNominali() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TOPLAM_IHRAC_NOMINALI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldDbaDesc.getToplamIhracNominali() != null ? oldDbaDesc.getToplamIhracNominali().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getToplamIhracNominali() != null ? newDesc.getToplamIhracNominali().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
			}
			else {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_RECORD_STATUS);
				tempSP.put(PARAM_KEY_OLD_VALUE, "");
				tempSP.put(PARAM_KEY_NEW_VALUE, "TANIMLANDI");
				ServiceExecuter.execute(tempSP);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	public static SP processCancel(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		Iterator it = null;
		DBADesc dbaDesc = null;

		String userCode = spin.getAsString(PARAM_KEY_SENDER);
		String msgFunction = spin.getAsString(PARAM_KEY_PURPOSE);
		String msgType = spin.getAsString(PARAM_KEY_TYPE);
		String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
		String kiymetSinifi = spin.getAsString(PARAM_KEY_KIYMET_SINIFI);
		String messageIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);

		SP privilage = new SP();
		privilage.put(PARAM_KEY_USER_CODE, userCode);
		privilage.put(PARAM_KEY_MSG_TYPE, msgType);
		privilage.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
		privilage.put(PARAM_KEY_MBR_ID, senderMember);
		SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

		try {
			session = HibernateUtil.getSession();

			if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
				Query<?> query = session.createQuery("select dbaDesc from DBADesc dbaDesc " + "where dbaDesc.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_DBA_OBJID));

				it = query.iterate();

				dbaDesc = (DBADesc) it.next();
				if (!dbaDesc.getOpStat().equals(SecuritiesConstants.OP_STAT_ENTRY))
					throw new KSPException(ErrorConstants.TM971_errorCode, "DBA_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");

				for (int l = 0; l < spin.getSize(PARAM_KEY_DBA_CP_GUNC); l++) {
					
					if (isDbaCouponDescOpstatEntry(spin.getAsString(PARAM_KEY_DBA_CP_GUNC, l, PARAM_KEY_CP_OBJID))) {
						throw new KSPException(ErrorConstants.TM972_errorCode, "DBA_COUPON_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");
					}
				}

				dbaDesc.setOpStat(SecuritiesConstants.OP_STAT_CANCEL);
				dbaDesc.setAppMsgIdOid(messageIdOid);
				EntityUtil.saveOrUpdateEntity(dbaDesc);
				session.flush();

				for (int l = 0; l < spin.getSize(PARAM_KEY_DBA_CP_GUNC); l++) {
					DBACouponDesc dbaCpDesc = session.get(DBACouponDesc.class, spin.getAsString(PARAM_KEY_DBA_CP_GUNC, l, PARAM_KEY_CP_OBJID));

					dbaCpDesc.setOpStat(SecuritiesConstants.OP_STAT_CANCEL);
					dbaCpDesc.setAppMsgIdOid(messageIdOid);
					EntityUtil.saveOrUpdateEntity(dbaCpDesc);
					session.flush();
				}
				SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return spout;
	}
	
	
	@SuppressWarnings("unchecked")
	private static boolean isDbaCouponDescOpstatEntry(String objid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<DBACouponDesc> query = session.createQuery("select dbaCouponDesc from DBACouponDesc dbaCouponDesc where dbaCouponDesc.objid = :objid ");
			query.setParameter(QUERY_PARAM_OBJID, objid);
			List<DBACouponDesc> list = query.list();
			DBACouponDesc dbaCouponDesc = null;
			if (!list.isEmpty()) {
				dbaCouponDesc = list.get(0);
				if (!SecuritiesConstants.OP_STAT_ENTRY.equals(dbaCouponDesc.getOpStat()))
					return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}
}