/*
 * Created on 25.Ara.2006
 */
package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI_ONCEKI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST;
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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_CP_GUNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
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
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.OSTCouponDesc;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;
import tr.com.mkk.ksp.securities.orm.TaksitliItfaEntries;
import tr.com.mkk.ksp.securities.orm.VDMKCouponDesc;
import tr.com.mkk.ksp.securities.orm.VDMKDesc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
 
public class TM68 {

	private static final String VDK_DESC_LIST_MUST_RECORD_A = "VDK_DESC listesindeki ilgili kayıt Giriş ve Aktif durumda olmalıdır.";
	private static final String MESSAGE_PROCESSED_SUCCESSFULLY = "Mesaj başarıyla işlenmiştir.";
	
	public static SP processTM68_APPROVE(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		Iterator it = null;
		OSTDesc ostDesc = null;
		VDMKDesc vdkDesc = null;
		VDMKCouponDesc vdmkCouponDesc = null;
		ArrayList faizOdemeTarihiListesi = new ArrayList();
		ArrayList couponList = new ArrayList();
		int couponIndexOldCouponList = 0;
		int dateIndexInSortList = 0;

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

			if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
				Query<?> query = session.createQuery("select ostDesc from OSTDesc ostDesc " + "where ostDesc.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OST_OBJID));

				it = query.iterate();

				ostDesc = (OSTDesc) it.next();
				Isin isin = session.get(Isin.class, ostDesc.getIsinOid());
				if (!ostDesc.getOpStat().equals(SecuritiesConstants.OP_STAT_ENTRY))
					throw new KSPException(ErrorConstants.TM609_errorCode, "OST_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");

				for (int l = 0; l < spin.getSize(PARAM_KEY_OST_CP_GUNC); l++) {

					OSTCouponDesc ostCouponDesc = getOstCouponDesc(spin.getAsString(PARAM_KEY_OST_CP_GUNC, l, PARAM_KEY_CP_OBJID));
					if (ostCouponDesc != null && !SecuritiesConstants.OP_STAT_ENTRY.equals(ostCouponDesc.getOpStat())) {
						throw new KSPException(ErrorConstants.TM609_errorCode, "OST_COUPON_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");
					}
				}

				if (ostDesc.getOpType().equals(SecuritiesConstants.OP_TYPE_DESC)) {
					SP dibsDescSP = new SP();
					try {
						dibsDescSP.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
						dibsDescSP.put(PARAM_KEY_ISIN_OID, ostDesc.getIsinOid());
						dibsDescSP = ServiceExecuter.execute(dibsDescSP);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.INFO,"DDBS_DESC kaydı sorgulanırken hata almıştır.");
					}
					if (dibsDescSP.existsKey(PARAM_KEY_OBJID))
						throw new KSPException(ErrorConstants.TM606_errorCode,
								"İlgili ISIN Kodu için DIBS_DESC ve DIBS_COUPONS listesinde kayıt olmamalıdır.");
				}
				/**
				 * TM881 : Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.
				 */
				int counter = 0;
				for (int i = 0; i < spin.getSize(PARAM_KEY_OST_CP_GUNC); i++) {
					if (spin.existsAndNotBlank(PARAM_KEY_OST_CP_GUNC, i, PARAM_KEY_CP_OBJID))
						counter++;
				}
				int kuponSayisi = null != isin.getKuponSayisi() ? isin.getKuponSayisi().intValue() : 0;
				if (0 != kuponSayisi && kuponSayisi != counter)
					throw new KSPException(ErrorConstants.TM881_errorCode, "Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.");

				IsinsMic im = SecuritiesUtil._getDefinedOBj(SecuritiesUtil._getIsin("", ostDesc.getIsinOid()).getIsin(), "");

				DIBSDesc dibsDesc = null;

				if (ostDesc.getOpType().equals(SecuritiesConstants.OP_TYPE_UPDATE)) {

					SP tempSP = new SP();
					tempSP.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
					tempSP.put(PARAM_KEY_ISIN_OID, isin.getObjid());
					tempSP = ServiceExecuter.execute(tempSP);

					OSTDesc oldOstDesc = session.get(OSTDesc.class, tempSP.getAsString("OST_DESC_OID"));
					compareLogOstDesc(oldOstDesc, ostDesc, messageIdOid, im != null ? im.getObjid() : "");
					SP dibsDescSP = new SP();
					dibsDescSP.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
					dibsDescSP.put(PARAM_KEY_ISIN_OID, ostDesc.getIsinOid());
					dibsDescSP = ServiceExecuter.execute(dibsDescSP);
					String dibsDescOid = dibsDescSP.getAsString(PARAM_KEY_OBJID);
					dibsDesc = session.get(DIBSDesc.class, dibsDescOid);
				}
				else {
					compareLogOstDesc(null, ostDesc, messageIdOid, im != null ? im.getObjid() : "");
					dibsDesc = new DIBSDesc();
				}

				dibsDesc.setAciklama(ostDesc.getAciklama());
				dibsDesc.setDispSayGost(ostDesc.getDispSayGost());
				dibsDesc.setFaizOrani(ostDesc.getFaizOrani());
				dibsDesc.setFaizOraniDegismezi(ostDesc.getFaizOraniDegismezi());
				dibsDesc.setFaizOraniTuru(ostDesc.getFaizOraniTuru());
				dibsDesc.setFiyatlandirmaTabani(ostDesc.getFiyatlandirmaTabani());
				dibsDesc.setGecersizlikGost(ostDesc.getGecersizlikGost());
				dibsDesc.setIhaleBaslFiyati(ostDesc.getIhaleBaslFiyati());
				dibsDesc.setIhaleNo(ostDesc.getIhaleNo());
				dibsDesc.setIhaleTarihi(ostDesc.getIhaleTarihi());
				dibsDesc.setIhracTarihi(isin.getExportDate());
				dibsDesc.setIhracTuru(ostDesc.getIhracTuru());
				dibsDesc.setIsinOid(ostDesc.getIsinOid());
				dibsDesc.setItfaKuru(ostDesc.getItfaKuru());
				dibsDesc.setKiymetAdi(isin.getIsinDesc());
				dibsDesc.setKiymetNevi(ostDesc.getKiymetNevi());
				dibsDesc.setKuponSikligi(ostDesc.getKuponSikligi());
				dibsDesc.setSatilmazlikGost(ostDesc.getSatilmazlikGost());
				dibsDesc.setStripIsinOid(ostDesc.getStripUstIsinOid());
				dibsDesc.setVergiOrani(ostDesc.getVergiOrani());
				dibsDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				dibsDesc.setOstDescOid(ostDesc.getObjid());
				dibsDesc.setCollManager(ostDesc.getCollManager());
				dibsDesc.setCollAsetType(ostDesc.getCollAsetType());
				dibsDesc.setCollRate(ostDesc.getCollRate());
				dibsDesc.setFloatRateRef(ostDesc.getFloatRateRef());
				dibsDesc.setIsCollAsetTypeValue(ostDesc.getIsCollAsetTypeValue());
				EntityUtil.saveOrUpdateEntity(dibsDesc);

				// DIBS_COUPON tablosundaki ilgili isin icin olan kayitlar
				// silinip, OST_COUPON_DESC tablosundaki ilgili kayıtlar
				// bu tabloya kaydedilir.
				query = session.createQuery("select dcg from DIBSCoupon dcg " + "where dcg.isinOid = :isinOid ");
				query.setParameter(QUERY_PARAM_ISIN_OID, ostDesc.getIsinOid());
				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					DIBSCoupon dbCpn = (DIBSCoupon) list.get(i);
					dbCpn.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(dbCpn);
					couponList.add(dbCpn.getOstCouponOid());
				}

				spin.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				spin.put(PARAM_KEY_ISIN, isin.getIsin());
				spin.removeAll(PARAM_KEY_FAIZ_ODEME_TARIHI);
				spin.removeAll(PARAM_KEY_FAIZ_ORANI);
				spin.removeAll(PARAM_KEY_PRIM_ORANI);
				spin.removeAll(PARAM_KEY_ITFA_KURU);

				for (int i = 0; i < spin.getSize(PARAM_KEY_OST_CP_GUNC); i++) {
					faizOdemeTarihiListesi.add(spin.getAsString(PARAM_KEY_OST_CP_GUNC, i, PARAM_KEY_FAIZ_ODEME_TARIHI));
				}
				Collections.sort(faizOdemeTarihiListesi);

				// OST_COUPON_DESC --> DIBS_COUPON
				SP tempSP = new SP();
				for (int l = 0; l < spin.getSize(PARAM_KEY_OST_CP_GUNC); l++) {
					OSTCouponDesc ostCpDesc = session.get(OSTCouponDesc.class, spin.getAsString(PARAM_KEY_OST_CP_GUNC, l, PARAM_KEY_CP_OBJID));
					ostCpDesc.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
					ostCpDesc.setAppMsgIdOid(messageIdOid);
					EntityUtil.saveOrUpdateEntity(ostCpDesc);

					dateIndexInSortList = faizOdemeTarihiListesi.indexOf(new MKKDateTime(ostCpDesc.getFaizOdemeTarihi()).toString());
					if(dateIndexInSortList == 0)
					spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI_ONCEKI, (isin.getExportDate() != null ? new MKKDateTime(isin.getExportDate().toString().substring(0, 10).replace("-", "")).toString() : ""));
					else
						spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI_ONCEKI, faizOdemeTarihiListesi.get(dateIndexInSortList - 1).toString());
					spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI,
							ostCpDesc.getFaizOdemeTarihi() != null ? new MKKDateTime(ostCpDesc.getFaizOdemeTarihi()).toDateStringAs("-") : "");
					spin.put(PARAM_KEY_PRIM_ORANI, ostCpDesc.getFaizOrani());
					spin.put(PARAM_KEY_FAIZ_ORANI, ostCpDesc.getFaizOrani());
					spin.put(PARAM_KEY_ITFA_KURU, ostCpDesc.getItfaKuru());
					spin.put(PARAM_KEY_EK_ODEME_ORAN, ostCpDesc.getEkOdemeOrani());
					spin.put(PARAM_KEY_EK_ODEME_TARIH, ostCpDesc.getEkOdemeTarihi() != null ? new MKKDateTime(ostCpDesc.getEkOdemeTarihi()).toDateStringAs("-") : "");

					couponIndexOldCouponList = couponList.indexOf(ostCpDesc.getOstCouponDescOid());
					if (couponIndexOldCouponList != -1) {
						couponList.remove(couponIndexOldCouponList);
					}

					spin.put("OST_COUPON_DESC_NEW_OID", ostCpDesc.getObjid());
					spin.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_GUNCELLEME);
				
					OSTCouponDesc ostCouponDescOld= getOstCouponDesc(ostCpDesc.getOstCouponDescOid());
					
					if (ostCouponDescOld !=null) {
						
						if ((null != ostCpDesc.getEkOdemeOrani() && null != ostCouponDescOld.getEkOdemeOrani()
								&& !ostCpDesc.getEkOdemeOrani().equals(ostCouponDescOld.getEkOdemeOrani()))

						|| (null != ostCpDesc.getEkOdemeTarihi() && null != ostCouponDescOld.getEkOdemeTarihi()
								&& !ostCpDesc.getEkOdemeTarihi().equals(ostCouponDescOld.getEkOdemeTarihi()))

						|| (null == ostCpDesc.getEkOdemeOrani() && null != ostCouponDescOld.getEkOdemeOrani())
								|| (null == ostCpDesc.getEkOdemeTarihi() && null != ostCouponDescOld.getEkOdemeTarihi())
								|| (null != ostCpDesc.getEkOdemeTarihi() && null == ostCouponDescOld.getEkOdemeTarihi())
								|| (null != ostCpDesc.getEkOdemeOrani() && null == ostCouponDescOld.getEkOdemeOrani())) {
							SecuritiesUtil.createItfaSwiftNotifForEkOdeme(spin);
						}
						else {
							tempSP.clear();
							tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
							tempSP.putAll(spin);
							ServiceExecuter.execute(tempSP);
						}
					}
					else {
						tempSP.clear();
						tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
						tempSP.putAll(spin);
						ServiceExecuter.execute(tempSP);
					}

					DIBSCoupon dibsCp = new DIBSCoupon();
					dibsCp.setFaizOdemeTarihi(ostCpDesc.getFaizOdemeTarihi());
					dibsCp.setFaizOrani(ostCpDesc.getFaizOrani());
					dibsCp.setIsinOid(ostCpDesc.getIsinOid());
					dibsCp.setItfaKuru(ostCpDesc.getItfaKuru());
					dibsCp.setEkOdemeTarihi(ostCpDesc.getEkOdemeTarihi());
					dibsCp.setEkOdemeOrani(ostCpDesc.getEkOdemeOrani());
					dibsCp.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					dibsCp.setOstCouponOid(ostCpDesc.getObjid());
					EntityUtil.saveOrUpdateEntity(dibsCp);
				}
				
				for (int k = 0; k < couponList.size(); k++) {
					OSTCouponDesc ostCpDesc = session.get(OSTCouponDesc.class, couponList.get(k).toString());

					spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI,
					        ostCpDesc.getFaizOdemeTarihi() != null ? new MKKDateTime(ostCpDesc.getFaizOdemeTarihi()).toDateStringAs("-") : "");
					spin.put(PARAM_KEY_PRIM_ORANI, ostCpDesc.getFaizOrani());
					spin.put(PARAM_KEY_FAIZ_ORANI, ostCpDesc.getFaizOrani());
					spin.put(PARAM_KEY_ITFA_KURU, ostCpDesc.getItfaKuru());

					spin.put("OST_COUPON_DESC_NEW_OID", ostCpDesc.getObjid());
					spin.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_SILME);
					
					tempSP.clear();
					tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
					tempSP.putAll(spin);
					ServiceExecuter.execute(tempSP);
				}

				// OST_DESC tablosu guncellenir.
				ostDesc.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
				ostDesc.setAppMsgIdOid(messageIdOid);
				EntityUtil.saveOrUpdateEntity(ostDesc);

				// Taksitli itfa bilgileri onaylanır.
				approveTaksitliItfaBilgileri(session, spin, messageIdOid, ostDesc.getIsinOid());

				session.flush();

				// PRT-17478 "KIYMET_TIPI, IHRACCI_UYE, ISIN, KIYMET_ADI,
				// ISLEM_TIPI parametreleri gönderilir.
				spin.put(PARAM_KEY_KIYMET_TIPI, isin.getDetClassCode());

				Member mbr = session.get(Member.class, isin.getMbrIdOid());
				spin.put(PARAM_KEY_IHRACCI_UYE, mbr.getMbrId());

				spin.put(PARAM_KEY_ISIN, isin.getIsin());
				spin.put(PARAM_KEY_KIYMET_ADI, isin.getIsinDesc());
				spin.put(PARAM_KEY_ISLEM_TIPI, ostDesc.getOpType());

				spin.removeAll("IHRAC_GERCEKLESEN_ULKE");
				spin.removeAll(PARAM_KEY_COUPON_LIST);
				spin.removeAll(PARAM_KEY_OST_CP_GUNC);
				SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, MESSAGE_PROCESSED_SUCCESSFULLY);
			} // if OST

			if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

				// Güncellenmek istenen vdkDesc kaydı alınıyor.
				StringBuilder stringQuery = new StringBuilder();
				stringQuery.append("select vdkDesc ");
				stringQuery.append("  from VDMKDesc vdkDesc");
				stringQuery.append(" where vdkDesc.objid = :objid ");
				Query<?> query = session.createQuery(stringQuery.toString());

				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OST_OBJID));

				it = query.iterate();
				vdkDesc = (VDMKDesc) it.next();
				Isin isin = session.get(Isin.class, vdkDesc.getIsinOid());

				String opStat = vdkDesc.getOpStat();
				String opType = vdkDesc.getOpType();
				String notifOpStat = opStat;

				if (opStat.equals(SecuritiesConstants.OP_STAT_APPROVE) && opType.equals(SecuritiesConstants.OP_TYPE_A)) {
					throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
				}

				if (opStat.equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
					throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
				}

				if (opStat.equals(SecuritiesConstants.OP_STAT_ENTRY) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
					throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
				}
				/**
				 * TM881 : Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.
				 */
				int counter = 0;
				for (int i = 0; i < spin.getSize(PARAM_KEY_OST_CP_GUNC); i++) {
					if (spin.existsAndNotEmpty(PARAM_KEY_OST_CP_GUNC, i, PARAM_KEY_CP_OBJID))
						counter++;
				}
				int kuponSayisi = null != isin.getKuponSayisi() ? isin.getKuponSayisi().intValue() : 0;
				if (0 != kuponSayisi && kuponSayisi != counter)
					throw new KSPException(ErrorConstants.TM881_errorCode, "Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.");

				IsinsMic im = SecuritiesUtil._getDefinedOBj(SecuritiesUtil._getIsin("", vdkDesc.getIsinOid()).getIsin(), "");

				String oldRecordIsinOid = vdkDesc.getIsinOid();
				Query oldQuery = session
						.createQuery("select vdkDesc from VDMKDesc vdkDesc " + "where vdkDesc.isinOid = :isinOid " + "and vdkDesc.opType=:opType "
								+ "and vdkDesc.opStat=:opStat ");

				oldQuery.setParameter(QUERY_PARAM_ISIN_OID, oldRecordIsinOid);
				oldQuery.setParameter("opType", SecuritiesConstants.OP_TYPE_A);
				oldQuery.setParameter("opStat", SecuritiesConstants.OP_STAT_APPROVE);

				it = oldQuery.iterate();

				// OP_STAT=ON OP_TYPE=A olan ilgili isinOid ye ait olan kayıt
				// pasife çekiliyor.
				if (it.hasNext()) {
					VDMKDesc oldVdmkRecord = (VDMKDesc) it.next();
					oldVdmkRecord.setOpType(SecuritiesConstants.OP_TYPE_P);
					if (opStat.equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS))
						compareLogVDMKDesc(oldVdmkRecord, vdkDesc, messageIdOid, im.getObjid());
				}

				if (opStat.equals(SecuritiesConstants.OP_STAT_ENTRY))
					compareLogVDMKDesc(null, vdkDesc, messageIdOid, im.getObjid());

				// OP_Stat=GN konumundaki VDK_DESC kaydı
				// guncellenir.(OP_TYPE='ON')
				vdkDesc.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
				vdkDesc.setAppMsgIdOid(messageIdOid);
				EntityUtil.saveOrUpdateEntity(vdkDesc);

				/**
				 * OP_STAT=ON ve OP_Type=A konumundaki VDK_COUPON_DESC kaydı OP_STAT=ON ve OP_TYPE=P olarak guncellenir.
				 */
				String oldRecord2IsinOid = vdkDesc.getIsinOid();

				Query oldQuery2 = session
						.createQuery("select vdkCouponDesc from VDMKCouponDesc vdkCouponDesc  where vdkCouponDesc.isinOid = :isinOid "
								+ "and vdkCouponDesc.opType=:opType " + "and vdkCouponDesc.opStat=:opStat ");

				oldQuery2.setParameter(QUERY_PARAM_ISIN_OID, oldRecord2IsinOid);
				oldQuery2.setParameter("opType", SecuritiesConstants.OP_TYPE_A);
				oldQuery2.setParameter("opStat", SecuritiesConstants.OP_STAT_APPROVE);

				List list = oldQuery2.list();
				for (Iterator iter = list.iterator(); iter.hasNext();) {
					VDMKCouponDesc oldVdmkCouponDescRecord = (VDMKCouponDesc) iter.next();
					oldVdmkCouponDescRecord.setOpType(SecuritiesConstants.OP_TYPE_P);
					EntityUtil.saveOrUpdateEntity(oldVdmkCouponDescRecord);
					couponList.add(oldVdmkCouponDescRecord.getObjid());
				}

				/**
				 * OP_STAT=GN ve OP_Type=A konumundaki VDK_COUPON_DESC kaydı OP_STAT=ON ve OP_TYPE=A olarak guncellenir.
				 */

				spin.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				spin.put(PARAM_KEY_ISIN, isin.getIsin());
				spin.removeAll(PARAM_KEY_FAIZ_ODEME_TARIHI);
				spin.removeAll(PARAM_KEY_FAIZ_ORANI);
				spin.removeAll(PARAM_KEY_PRIM_ORANI);
				spin.removeAll(PARAM_KEY_ITFA_KURU);

				for (int i = 0; i < spin.getSize(PARAM_KEY_OST_CP_GUNC); i++) {
					faizOdemeTarihiListesi.add(spin.getAsString(PARAM_KEY_OST_CP_GUNC, i, PARAM_KEY_FAIZ_ODEME_TARIHI));
				}
				Collections.sort(faizOdemeTarihiListesi);
				SP tempSP = new SP();
				for (int l = 0; l < spin.getSize(PARAM_KEY_OST_CP_GUNC); l++) {
					// Güncellenmek istenen VDMKDesc kaydı alınıyor
					 
					vdmkCouponDesc =  getVdmkCouponDesc(spin.getAsString(PARAM_KEY_OST_CP_GUNC, l, PARAM_KEY_CP_OBJID));

					opStat = vdmkCouponDesc.getOpStat();
					opType = vdmkCouponDesc.getOpType();

					if (opStat.equals(SecuritiesConstants.OP_STAT_APPROVE) && opType.equals(SecuritiesConstants.OP_TYPE_A)) {
						throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
					}

					if (opStat.equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
						throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
					}

					if (opStat.equals(SecuritiesConstants.OP_STAT_ENTRY) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
						throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
					}

					vdmkCouponDesc.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
					vdmkCouponDesc.setAppMsgIdOid(messageIdOid);
					EntityUtil.saveOrUpdateEntity(vdmkCouponDesc);

					dateIndexInSortList = faizOdemeTarihiListesi.indexOf(new MKKDateTime(vdmkCouponDesc.getFaizOdemeTarihi()).toString());
					
					if (dateIndexInSortList == 0)
						spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI_ONCEKI, (isin.getExportDate() != null
						        ? new MKKDateTime(isin.getExportDate().toString().substring(0, 10).replace("-", "")).toString() : ""));
					else
						spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI_ONCEKI, faizOdemeTarihiListesi.get(dateIndexInSortList - 1).toString());

					spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI,
							vdmkCouponDesc.getFaizOdemeTarihi() != null ? new MKKDateTime(vdmkCouponDesc.getFaizOdemeTarihi()).toDateStringAs("-") : "");
					spin.put(PARAM_KEY_PRIM_ORANI, vdmkCouponDesc.getFaizOrani());
					spin.put(PARAM_KEY_FAIZ_ORANI, vdmkCouponDesc.getFaizOrani());
					spin.put(PARAM_KEY_ITFA_KURU, vdmkCouponDesc.getItfaKuru());
					spin.put(PARAM_KEY_EK_ODEME_ORAN, vdmkCouponDesc.getEkOdemeOrani());
					spin.put(PARAM_KEY_EK_ODEME_TARIH, vdmkCouponDesc.getEkOdemeTarihi() != null ? new MKKDateTime(vdmkCouponDesc.getEkOdemeTarihi()).toDateStringAs("-") : "");
					couponIndexOldCouponList = couponList.indexOf(vdmkCouponDesc.getVdmkCouponDescOid());
					if (couponIndexOldCouponList != -1) {
						couponList.remove(couponIndexOldCouponList);
					}

					spin.put("VDMK_COUPON_DESC_NEW_OID", vdmkCouponDesc.getObjid());
					spin.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_GUNCELLEME);

					VDMKCouponDesc vdmkCouponDescOld = getVdmkCouponDesc(vdmkCouponDesc.getVdmkCouponDescOid());
				 
					if (vdmkCouponDescOld !=null) {
						 
						if ((null != vdmkCouponDesc.getEkOdemeOrani() && null != vdmkCouponDescOld.getEkOdemeOrani()
								&& !vdmkCouponDesc.getEkOdemeOrani().equals(vdmkCouponDescOld.getEkOdemeOrani()))

						|| (null != vdmkCouponDesc.getEkOdemeTarihi() && null != vdmkCouponDescOld.getEkOdemeTarihi()
								&& !vdmkCouponDesc.getEkOdemeTarihi().equals(vdmkCouponDescOld.getEkOdemeTarihi()))

						|| (null == vdmkCouponDesc.getEkOdemeOrani() && null != vdmkCouponDescOld.getEkOdemeOrani())
								|| (null == vdmkCouponDesc.getEkOdemeTarihi() && null != vdmkCouponDescOld.getEkOdemeTarihi())
								|| (null != vdmkCouponDesc.getEkOdemeTarihi() && null == vdmkCouponDescOld.getEkOdemeTarihi())
								|| (null != vdmkCouponDesc.getEkOdemeOrani() && null == vdmkCouponDescOld.getEkOdemeOrani())) {
							SecuritiesUtil.createItfaSwiftNotifForEkOdeme(spin);
						}
						else {
							tempSP.clear();
							tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
							tempSP.putAll(spin);
							ServiceExecuter.execute(tempSP);
						}
					}
					else {
						tempSP.clear();
						tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
						tempSP.putAll(spin);
						ServiceExecuter.execute(tempSP);
					}
				}

				for (int k = 0; k < couponList.size(); k++) {
					vdmkCouponDesc = session.get(VDMKCouponDesc.class, couponList.get(k).toString());

					spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI,
							vdmkCouponDesc.getFaizOdemeTarihi() != null ? new MKKDateTime(vdmkCouponDesc.getFaizOdemeTarihi()).toDateStringAs("-") : "");
					spin.put(PARAM_KEY_PRIM_ORANI, vdmkCouponDesc.getFaizOrani());
					spin.put(PARAM_KEY_FAIZ_ORANI, vdmkCouponDesc.getFaizOrani());
					spin.put(PARAM_KEY_ITFA_KURU, vdmkCouponDesc.getItfaKuru());

					spin.put("VDMK_COUPON_DESC_NEW_OID", vdmkCouponDesc.getObjid());
					spin.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_SILME);
					
					tempSP.clear();
					tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON);
					tempSP.putAll(spin);
					ServiceExecuter.execute(tempSP);
				}

				// Taksitli itfa bilgileri onaylanır.
				approveTaksitliItfaBilgileri(session, spin, messageIdOid, vdkDesc.getIsinOid());

				session.flush();

				// PRT-17478 "KIYMET_TIPI, IHRACCI_UYE, ISIN, KIYMET_ADI,
				// ISLEM_TIPI parametreleri gönderilir.

				spin.put(PARAM_KEY_KIYMET_TIPI, isin.getDetClassCode());

				Member mbr = session.get(Member.class, isin.getMbrIdOid());
				spin.put(PARAM_KEY_IHRACCI_UYE, mbr.getMbrId());

				spin.put(PARAM_KEY_ISIN, isin.getIsin());
				spin.put(PARAM_KEY_KIYMET_ADI, isin.getIsinDesc());
				spin.put(PARAM_KEY_ISLEM_TIPI, notifOpStat);

				spin.removeAll("IHRAC_GERCEKLESEN_ULKE");
				spin.removeAll(PARAM_KEY_COUPON_LIST);
				spin.removeAll(PARAM_KEY_OST_CP_GUNC);
				SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, MESSAGE_PROCESSED_SUCCESSFULLY);
			} // if VDK
		} // end of main try
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return spout;
	}
	
	public static void compareLogOstDesc(OSTDesc oldOstDesc, OSTDesc newDesc,
			String msgIdOid, String isinMicOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
		try {
			if (oldOstDesc != null) {
				if (oldOstDesc.getItfaKuru() != null && newDesc.getItfaKuru() != null) {
					if (oldOstDesc.getItfaKuru().compareTo(newDesc.getItfaKuru()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_KURU);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getItfaKuru());
						tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getItfaKuru());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getItfaKuru() != null || newDesc.getItfaKuru() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KULLANIM_FIYATI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getItfaKuru() != null ? oldOstDesc.getItfaKuru().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getItfaKuru() != null ? newDesc.getItfaKuru().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getFaizOraniTuru(), newDesc.getFaizOraniTuru())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI_TURU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getFaizOraniTuru());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getFaizOraniTuru());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getIhracTuru(), newDesc.getIhracTuru())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IHRAC_TURU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getIhracTuru());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getIhracTuru());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getAciklama(), newDesc.getAciklama())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ACIKLAMA);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getAciklama());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getAciklama());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getIhracGerceklesenUlke(), newDesc.getIhracGerceklesenUlke())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IHRAC_GERCEKLESEN_ULKE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getIhracGerceklesenUlke());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getIhracGerceklesenUlke());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getMerkeziSaklamaci(), newDesc.getMerkeziSaklamaci())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MERKEZI_SAKLAMACI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getMerkeziSaklamaci());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getMerkeziSaklamaci());
					ServiceExecuter.execute(tempSP);
				}
				if (oldOstDesc.getFaizOrani() != null && newDesc.getFaizOrani() != null) {
					if (oldOstDesc.getFaizOrani().compareTo(newDesc.getFaizOrani()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getFaizOrani());
						tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getFaizOrani());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getFaizOrani() != null || newDesc.getFaizOrani() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getFaizOrani() != null ? oldOstDesc.getFaizOrani().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getFaizOrani() != null ? newDesc.getFaizOrani().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getKiymetNevi(), newDesc.getKiymetNevi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KIYMET_NEVI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getKiymetNevi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getKiymetNevi());
					ServiceExecuter.execute(tempSP);
				}
				if (StringUtils.isNotEmpty(oldOstDesc.getStripUstIsinOid()) && StringUtils.isNotEmpty(newDesc.getStripUstIsinOid())) {
					Isin oldStripIsin = SecuritiesUtil._getIsin("", oldOstDesc.getStripUstIsinOid());
					Isin newStripIsin = SecuritiesUtil._getIsin("", newDesc.getStripUstIsinOid());
					if (!StringUtils.equals(oldStripIsin.getIsin(), newStripIsin.getIsin())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_STRIP_UST_ISIN);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldStripIsin.getIsin());
						tempSP.put(PARAM_KEY_NEW_VALUE, newStripIsin.getIsin());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (StringUtils.isNotEmpty(oldOstDesc.getStripUstIsinOid()) || StringUtils.isNotEmpty(newDesc.getStripUstIsinOid())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_STRIP_UST_ISIN);
					tempSP.put(PARAM_KEY_OLD_VALUE, StringUtils.isNotEmpty(oldOstDesc.getStripUstIsinOid())
							? SecuritiesUtil._getIsin("", oldOstDesc.getStripUstIsinOid()).getIsin() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, StringUtils.isNotEmpty(newDesc.getStripUstIsinOid())
							? SecuritiesUtil._getIsin("", newDesc.getStripUstIsinOid()).getIsin() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getBorsaIslemSirasi(), newDesc.getBorsaIslemSirasi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_BORSA_ISLEM_SIRASI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getBorsaIslemSirasi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getBorsaIslemSirasi());
					ServiceExecuter.execute(tempSP);
				}
				if (oldOstDesc.getKurulKayitAlinmaTarihi() != null && newDesc.getKurulKayitAlinmaTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldOstDesc.getKurulKayitAlinmaTarihi(), newDesc.getKurulKayitAlinmaTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KURUL_KAYIT_ALINMA_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getKurulKayitAlinmaTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newDesc.getKurulKayitAlinmaTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getKurulKayitAlinmaTarihi() != null || newDesc.getKurulKayitAlinmaTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KURUL_KAYIT_ALINMA_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getKurulKayitAlinmaTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getKurulKayitAlinmaTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getKurulKayitAlinmaTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(newDesc.getKurulKayitAlinmaTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldOstDesc.getToplamIhracNominali() != null && newDesc.getToplamIhracNominali() != null) {
					if (oldOstDesc.getToplamIhracNominali().compareTo(newDesc.getToplamIhracNominali()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TOPLAM_IHRAC_NOMINALI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getToplamIhracNominali());
						tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getToplamIhracNominali());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getToplamIhracNominali() != null || newDesc.getToplamIhracNominali() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TOPLAM_IHRAC_NOMINALI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getToplamIhracNominali() != null ? oldOstDesc.getToplamIhracNominali().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getToplamIhracNominali() != null ? newDesc.getToplamIhracNominali().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldOstDesc.getErkenItfaOdemeTarihi() != null && newDesc.getErkenItfaOdemeTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldOstDesc.getErkenItfaOdemeTarihi(), newDesc.getErkenItfaOdemeTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ODEME_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getErkenItfaOdemeTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newDesc.getErkenItfaOdemeTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getErkenItfaOdemeTarihi() != null || newDesc.getErkenItfaOdemeTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ODEME_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getErkenItfaOdemeTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getErkenItfaOdemeTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getErkenItfaOdemeTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(newDesc.getErkenItfaOdemeTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldOstDesc.getErkenItfaTalepBas() != null && newDesc.getErkenItfaTalepBas() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldOstDesc.getErkenItfaTalepBas(), newDesc.getErkenItfaTalepBas())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_BASL);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getErkenItfaTalepBas()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newDesc.getErkenItfaTalepBas()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getErkenItfaTalepBas() != null || newDesc.getErkenItfaTalepBas() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_BASL);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getErkenItfaTalepBas() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getErkenItfaTalepBas()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE,
							newDesc.getErkenItfaTalepBas() != null ? MKKDateTimeUtil.formatAsDateSlash(newDesc.getErkenItfaTalepBas()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldOstDesc.getErkenItfaTalepSon() != null && newDesc.getErkenItfaTalepSon() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldOstDesc.getErkenItfaTalepSon(), newDesc.getErkenItfaTalepSon())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_SON);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getErkenItfaTalepSon()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newDesc.getErkenItfaTalepSon()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getErkenItfaTalepSon() != null || newDesc.getErkenItfaTalepSon() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_SON);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getErkenItfaTalepSon() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldOstDesc.getErkenItfaTalepSon()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE,
							newDesc.getErkenItfaTalepSon() != null ? MKKDateTimeUtil.formatAsDateSlash(newDesc.getErkenItfaTalepSon()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldOstDesc.getErkenItfaOrani() != null && newDesc.getErkenItfaOrani() != null) {
					if (oldOstDesc.getErkenItfaOrani().compareTo(newDesc.getErkenItfaOrani()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ORANI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getErkenItfaOrani());
						tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getErkenItfaOrani());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldOstDesc.getErkenItfaOrani() != null || newDesc.getErkenItfaOrani() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ORANI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getErkenItfaOrani() != null ? oldOstDesc.getErkenItfaOrani().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getErkenItfaOrani() != null ? newDesc.getErkenItfaOrani().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getCollManager(), newDesc.getCollManager())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_COLL_MANAGER);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getCollManager());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getCollManager());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getCollRate(), newDesc.getCollRate())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_COLL_RATE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getCollRate());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getCollRate());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getCollAsetType(), newDesc.getCollAsetType())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_COLL_ASET_TYPE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getCollAsetType());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getCollAsetType());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getFloatRateRef(), newDesc.getFloatRateRef())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FLOAT_RATE_REF);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getFloatRateRef());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getFloatRateRef());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldOstDesc.getIsCollAsetTypeValue(), newDesc.getIsCollAsetTypeValue())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IS_COLL_ASET_TYPE_VALUE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldOstDesc.getIsCollAsetTypeValue());
					tempSP.put(PARAM_KEY_NEW_VALUE, newDesc.getIsCollAsetTypeValue());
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

	public static void compareLogVDMKDesc(VDMKDesc oldVdmkDesc, VDMKDesc newVdmkDesc, String msgIdOid, String isinMicOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
		try {
			if (oldVdmkDesc != null) {
				if (oldVdmkDesc.getItfaKuru() != null && newVdmkDesc.getItfaKuru() != null) {
					if (oldVdmkDesc.getItfaKuru().compareTo(newVdmkDesc.getItfaKuru()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_KURU);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getItfaKuru());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getItfaKuru());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getItfaKuru() != null || newVdmkDesc.getItfaKuru() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KULLANIM_FIYATI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getItfaKuru() != null ? oldVdmkDesc.getItfaKuru().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getItfaKuru() != null ? newVdmkDesc.getItfaKuru().toString() : "");
					ServiceExecuter.execute(tempSP);
				}

				if (!StringUtils.equals(oldVdmkDesc.getFaizOraniTuru(), newVdmkDesc.getFaizOraniTuru())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI_TURU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getFaizOraniTuru());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getFaizOraniTuru());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getAciklama(), newVdmkDesc.getAciklama())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ACIKLAMA);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getAciklama());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getAciklama());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getIhracGerceklesenUlke(), newVdmkDesc.getIhracGerceklesenUlke())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IHRAC_GERCEKLESEN_ULKE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getIhracGerceklesenUlke());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getIhracGerceklesenUlke());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getMerkeziSaklamaci(), newVdmkDesc.getMerkeziSaklamaci())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MERKEZI_SAKLAMACI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getMerkeziSaklamaci());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getMerkeziSaklamaci());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getKaynakKurulus(), newVdmkDesc.getKaynakKurulus())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KAYNAK_KURULUS);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getKaynakKurulus());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getKaynakKurulus());
					ServiceExecuter.execute(tempSP);
				}
				if (oldVdmkDesc.getFaizOrani() != null && newVdmkDesc.getFaizOrani() != null) {
					if (oldVdmkDesc.getFaizOrani().compareTo(newVdmkDesc.getFaizOrani()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getFaizOrani());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getFaizOrani());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getFaizOrani() != null || newVdmkDesc.getFaizOrani() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FAIZ_ORANI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getFaizOrani() != null ? oldVdmkDesc.getFaizOrani().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getFaizOrani() != null ? newVdmkDesc.getFaizOrani().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getIhracTuru(), newVdmkDesc.getIhracTuru())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IHRAC_TURU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getIhracTuru());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getIhracTuru());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getKiymetNevi(), newVdmkDesc.getKiymetNevi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KIYMET_NEVI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getKiymetNevi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getKiymetNevi());
					ServiceExecuter.execute(tempSP);
				}
				if (StringUtils.isNotEmpty(oldVdmkDesc.getStripUstIsinOid()) && StringUtils.isNotEmpty(newVdmkDesc.getStripUstIsinOid())) {
					Isin oldStripIsin = SecuritiesUtil._getIsin("", oldVdmkDesc.getStripUstIsinOid());
					Isin newStripIsin = SecuritiesUtil._getIsin("", newVdmkDesc.getStripUstIsinOid());
					if (!StringUtils.equals(oldStripIsin.getIsin(), newStripIsin.getIsin())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_STRIP_UST_ISIN);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldStripIsin.getIsin());
						tempSP.put(PARAM_KEY_NEW_VALUE, newStripIsin.getIsin());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (StringUtils.isNotEmpty(oldVdmkDesc.getStripUstIsinOid()) || StringUtils.isNotEmpty(newVdmkDesc.getStripUstIsinOid())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_STRIP_UST_ISIN);
					tempSP.put(PARAM_KEY_OLD_VALUE, StringUtils.isNotEmpty(oldVdmkDesc.getStripUstIsinOid())
							? SecuritiesUtil._getIsin("", oldVdmkDesc.getStripUstIsinOid()).getIsin() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, StringUtils.isNotEmpty(newVdmkDesc.getStripUstIsinOid())
							? SecuritiesUtil._getIsin("", newVdmkDesc.getStripUstIsinOid()).getIsin() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getBorsaIslemSirasi(), newVdmkDesc.getBorsaIslemSirasi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_BORSA_ISLEM_SIRASI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getBorsaIslemSirasi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getBorsaIslemSirasi());
					ServiceExecuter.execute(tempSP);
				}
				if (oldVdmkDesc.getKurulKayitAlinmaTarihi() != null && newVdmkDesc.getKurulKayitAlinmaTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVdmkDesc.getKurulKayitAlinmaTarihi(), newVdmkDesc.getKurulKayitAlinmaTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KURUL_KAYIT_ALINMA_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getKurulKayitAlinmaTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getKurulKayitAlinmaTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getKurulKayitAlinmaTarihi() != null || newVdmkDesc.getKurulKayitAlinmaTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KURUL_KAYIT_ALINMA_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getKurulKayitAlinmaTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getKurulKayitAlinmaTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getKurulKayitAlinmaTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getKurulKayitAlinmaTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldVdmkDesc.getToplamIhracNominali() != null && newVdmkDesc.getToplamIhracNominali() != null) {
					if (oldVdmkDesc.getToplamIhracNominali().compareTo(newVdmkDesc.getToplamIhracNominali()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TOPLAM_IHRAC_NOMINALI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getToplamIhracNominali());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getToplamIhracNominali());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getToplamIhracNominali() != null || newVdmkDesc.getToplamIhracNominali() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TOPLAM_IHRAC_NOMINALI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getToplamIhracNominali() != null ? oldVdmkDesc.getToplamIhracNominali().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getToplamIhracNominali() != null ? newVdmkDesc.getToplamIhracNominali().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldVdmkDesc.getErkenItfaOdemeTarihi() != null && newVdmkDesc.getErkenItfaOdemeTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVdmkDesc.getErkenItfaOdemeTarihi(), newVdmkDesc.getErkenItfaOdemeTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ODEME_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getErkenItfaOdemeTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getErkenItfaOdemeTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getErkenItfaOdemeTarihi() != null || newVdmkDesc.getErkenItfaOdemeTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ODEME_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getErkenItfaOdemeTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getErkenItfaOdemeTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getErkenItfaOdemeTarihi() != null
							? MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getErkenItfaOdemeTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldVdmkDesc.getErkenItfaTalepBas() != null && newVdmkDesc.getErkenItfaTalepBas() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVdmkDesc.getErkenItfaTalepBas(), newVdmkDesc.getErkenItfaTalepBas())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_BASL);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getErkenItfaTalepBas()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getErkenItfaTalepBas()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getErkenItfaTalepBas() != null || newVdmkDesc.getErkenItfaTalepBas() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_BASL);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getErkenItfaTalepBas() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getErkenItfaTalepBas()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getErkenItfaTalepBas() != null
							? MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getErkenItfaTalepBas()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldVdmkDesc.getErkenItfaTalepSon() != null && newVdmkDesc.getErkenItfaTalepSon() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVdmkDesc.getErkenItfaTalepSon(), newVdmkDesc.getErkenItfaTalepSon())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_SON);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getErkenItfaTalepSon()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getErkenItfaTalepSon()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getErkenItfaTalepSon() != null || newVdmkDesc.getErkenItfaTalepSon() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_TALEP_SON);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getErkenItfaTalepSon() != null
							? MKKDateTimeUtil.formatAsDateSlash(oldVdmkDesc.getErkenItfaTalepSon()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getErkenItfaTalepSon() != null
							? MKKDateTimeUtil.formatAsDateSlash(newVdmkDesc.getErkenItfaTalepSon()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldVdmkDesc.getErkenItfaOrani() != null && newVdmkDesc.getErkenItfaOrani() != null) {
					if (oldVdmkDesc.getErkenItfaOrani().compareTo(newVdmkDesc.getErkenItfaOrani()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ORANI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getErkenItfaOrani());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getErkenItfaOrani());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVdmkDesc.getErkenItfaOrani() != null || newVdmkDesc.getErkenItfaOrani() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ERKEN_ITFA_ORANI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getErkenItfaOrani() != null ? oldVdmkDesc.getErkenItfaOrani().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getErkenItfaOrani() != null ? newVdmkDesc.getErkenItfaOrani().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getFonUnvani(), newVdmkDesc.getFonUnvani())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FON_UNVANI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getFonUnvani());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getFonUnvani());
					ServiceExecuter.execute(tempSP);
				}				
				if (!StringUtils.equals(oldVdmkDesc.getCollManager(), newVdmkDesc.getCollManager())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_COLL_MANAGER);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getCollManager());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getCollManager());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getCollRate(), newVdmkDesc.getCollRate())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_COLL_RATE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getCollRate());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getCollRate());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getCollAsetType(), newVdmkDesc.getCollAsetType())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_COLL_ASET_TYPE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getCollAsetType());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getCollAsetType());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getFloatRateRef(), newVdmkDesc.getFloatRateRef())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_FLOAT_RATE_REF);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getFloatRateRef());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getFloatRateRef());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVdmkDesc.getIsCollAsetTypeValue(), newVdmkDesc.getIsCollAsetTypeValue())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IS_COLL_ASET_TYPE_VALUE);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVdmkDesc.getIsCollAsetTypeValue());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVdmkDesc.getIsCollAsetTypeValue());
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

	public static SP processTM68_CANCEL(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		Iterator it = null;
		OSTDesc ostDesc = null;
		VDMKDesc vdkDesc = null;
		VDMKCouponDesc vdmkCouponDesc = null;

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

			if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
				Query<?> query = session.createQuery("select ostDesc from OSTDesc ostDesc " + "where ostDesc.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OST_OBJID));

				it = query.iterate();

				ostDesc = (OSTDesc) it.next();
				if (!ostDesc.getOpStat().equals(SecuritiesConstants.OP_STAT_ENTRY))
					throw new KSPException(ErrorConstants.TM609_errorCode, "OST_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");

				for (int l = 0; l < spin.getSize(PARAM_KEY_OST_CP_GUNC); l++) {
					
					OSTCouponDesc ostCouponDesc = getOstCouponDesc(spin.getAsString(PARAM_KEY_OST_CP_GUNC, l, PARAM_KEY_CP_OBJID));
					
					if (ostCouponDesc != null && !SecuritiesConstants.OP_STAT_ENTRY.equals(ostCouponDesc.getOpStat())) {
						throw new KSPException(ErrorConstants.TM609_errorCode, "OST_COUPON_DESC listesindeki ilgili kaydın durum kodu GR olmalıdır.");
					}

				}

				ostDesc.setOpStat(SecuritiesConstants.OP_STAT_CANCEL);
				ostDesc.setAppMsgIdOid(messageIdOid);
				EntityUtil.saveOrUpdateEntity(ostDesc);
				session.flush();

				for (int l = 0; l < spin.getSize(PARAM_KEY_OST_CP_GUNC); l++) {
					OSTCouponDesc ostCpDesc = session.get(OSTCouponDesc.class, spin.getAsString(PARAM_KEY_OST_CP_GUNC, l, PARAM_KEY_CP_OBJID));

					ostCpDesc.setOpStat(SecuritiesConstants.OP_STAT_CANCEL);
					ostCpDesc.setAppMsgIdOid(messageIdOid);
					EntityUtil.saveOrUpdateEntity(ostCpDesc);
					session.flush();

				}

				// Taksilti Itfa Bilgileri İptal ediliyor.
				cancelTaksitliItfaBilgileri(session, spin, messageIdOid);

				SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, MESSAGE_PROCESSED_SUCCESSFULLY);
			}

			if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

				Query<?> query = session.createQuery("select vdkDesc from VDMKDesc vdkDesc " + "where vdkDesc.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OST_OBJID));

				it = query.iterate();

				vdkDesc = (VDMKDesc) it.next();

				String opStat = vdkDesc.getOpStat();
				String opType = vdkDesc.getOpType();

				if (opStat.equals(SecuritiesConstants.OP_STAT_APPROVE) && opType.equals(SecuritiesConstants.OP_TYPE_A)) {
					throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
				}

				if (opStat.equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
					throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
				}

				if (opStat.equals(SecuritiesConstants.OP_STAT_ENTRY) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
					throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
				}

				vdkDesc.setOpType(SecuritiesConstants.OP_TYPE_P);
				vdkDesc.setAppMsgIdOid(messageIdOid);

				for (int l = 0; l < spin.getSize(PARAM_KEY_OST_CP_GUNC); l++) {
					// Op_Type'ı pasife güncellenmek istenen VDMKDesc kaydı  alınıyor
				 
					vdmkCouponDesc= getVdmkCouponDesc(spin.getAsString(PARAM_KEY_OST_CP_GUNC, l, PARAM_KEY_CP_OBJID));
					
					opStat = vdmkCouponDesc.getOpStat();
					opType = vdmkCouponDesc.getOpType();

					if (opStat.equals(SecuritiesConstants.OP_STAT_APPROVE) && opType.equals(SecuritiesConstants.OP_TYPE_A)) {
						throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
					}

					if (opStat.equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
						throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
					}

					if (opStat.equals(SecuritiesConstants.OP_STAT_ENTRY) && opType.equals(SecuritiesConstants.OP_TYPE_P)) {
						throw new KSPException(ErrorConstants.TM809_errorCode, VDK_DESC_LIST_MUST_RECORD_A);
					}

					vdmkCouponDesc.setOpType(SecuritiesConstants.OP_TYPE_P);
					vdmkCouponDesc.setAppMsgIdOid(messageIdOid);
					EntityUtil.saveOrUpdateEntity(vdmkCouponDesc);
				}

				// Taksilti Itfa Bilgileri İptal ediliyor.
				cancelTaksitliItfaBilgileri(session, spin, messageIdOid);

				EntityUtil.saveOrUpdateEntity(vdkDesc);
				session.flush();

				SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, MESSAGE_PROCESSED_SUCCESSFULLY);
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
	private static void approveTaksitliItfaBilgileri(Session session, SP spIn, String messageIdOid, String isinOid) throws KSPException {

		String sqlStr = "select taksitliItfa from TaksitliItfa taksitliItfa where taksitliItfa.isinOid = :isinOid";
		Query<TaksitliItfa> query = session.createQuery(sqlStr);
		query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
		List<TaksitliItfa> list = query.list();
		for (int i = 0; i < list.size(); i++) {
			TaksitliItfa taksitliItfa = list.get(i);
			taksitliItfa.setRecordStatus(KSPConstants.STATUS_DELETED);
			EntityUtil.saveOrUpdateEntity(taksitliItfa);
			session.flush();
		}
		for (int i = 0; i < spIn.getSize(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST); i++) {
			String objid = spIn.getAsString(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, i, "TAKSITLI_ITFA_OBJID");
			TaksitliItfaEntries taksitliItfaEntry = session.get(TaksitliItfaEntries.class, objid);

			TaksitliItfa taksitliItfa = new TaksitliItfa();
			taksitliItfa.setIsinOid(taksitliItfaEntry.getIsinOid());
			taksitliItfa.setOdemeTarihi(taksitliItfaEntry.getOdemeTarihi());
			taksitliItfa.setOdemeOrani(taksitliItfaEntry.getOdemeOrani());
			taksitliItfa.setOdemeDovizKuru(taksitliItfaEntry.getOdemeDovizKuru());
			taksitliItfa.setOdemeMiktari(taksitliItfaEntry.getOdemeMiktari());
			EntityUtil.saveOrUpdateEntity(taksitliItfa);
			taksitliItfaEntry.setAppCanMsgIdOid(messageIdOid);
			taksitliItfaEntry.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
			EntityUtil.saveOrUpdateEntity(taksitliItfaEntry);
			
		}
		session.flush();
	}

	private static void cancelTaksitliItfaBilgileri(Session session, SP spIn, String messageIdOid) throws KSPException {
		for (int i = 0; i < spIn.getSize(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST); i++) {
			String objid = spIn.getAsString(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, i, "TAKSITLI_ITFA_OBJID");
			TaksitliItfaEntries taksitliItfaEntry = session.get(TaksitliItfaEntries.class, objid);
			taksitliItfaEntry.setAppCanMsgIdOid(messageIdOid);
			taksitliItfaEntry.setOpStat(SecuritiesConstants.OP_STAT_CANCEL);
			EntityUtil.saveOrUpdateEntity(taksitliItfaEntry);
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private static VDMKCouponDesc getVdmkCouponDesc(String vdkCouponDescObjid) throws KSPException {
		VDMKCouponDesc vdmkCouponDesc = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<VDMKCouponDesc>  query = session.createQuery("select vdkCouponDesc from VDMKCouponDesc vdkCouponDesc where vdkCouponDesc.objid = :objid ");
			query.setParameter(QUERY_PARAM_OBJID, vdkCouponDescObjid);
			List<VDMKCouponDesc> list = query.list();
			if (!list.isEmpty())
				vdmkCouponDesc = list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return vdmkCouponDesc;
	}
	
	@SuppressWarnings("unchecked")
	private static OSTCouponDesc getOstCouponDesc(String ostCouponDescOid) throws KSPException {
		OSTCouponDesc ostCouponDesc = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<OSTCouponDesc> query = session.createQuery("select ostCouponDesc from OSTCouponDesc ostCouponDesc where ostCouponDesc.objid = :ostCouponDescOid ");
			query.setParameter("ostCouponDescOid", ostCouponDescOid);
			List<OSTCouponDesc> list = query.list();
			if (!list.isEmpty())
				ostCouponDesc = list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return ostCouponDesc;
	}
	
	 
	
}