/*
 * Created on 25.Ara.2006
 */
package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EVET;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HAYIR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_VDK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_SIRASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPITAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_ASET_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_MANAGER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_TALEP_BASL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_TALEP_SON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLOAT_RATE_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_KULLANICISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_KAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_GERCEKLESEN_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INSTALMENT_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_COLL_ASET_TYPE_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAYNAK_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUCU_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUL_KAYIT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERKEZI_SAKLAMACI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_CP_GUNC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STRIP_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ENTRY_OBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKILI_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_ENTRY_OID;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ANAPARA;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ITFA_TURU_ERKEN;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ITFA_TURU_TAKSITLI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.KUPON;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_STAT_APPROVE;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_STAT_ENTRY;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_A;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_DESC;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_UPDATE;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_APPROVE_OST_INFO;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TUM_KIYMET;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.OSTCouponDesc;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;
import tr.com.mkk.ksp.securities.orm.TaksitliItfaEntries;
import tr.com.mkk.ksp.securities.orm.VDMKCouponDesc;
import tr.com.mkk.ksp.securities.orm.VDMKDesc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author meroglu
 * @author yyilmaz
 * Last @author memek
 */
@Component(name = MksComponent.Securities)
public class TM66 {
	
	private TM66() {}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM66_PROCESS_NEW)
	public static SP processNew(SP spin) throws KSPException {
		
		// Calling common method
		createOrUpdateIsinDetails(spin, false);
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM66_PROCESS_UPDATE)
	public static SP processUpdate(SP spin) throws KSPException {

		// Calling common method
		createOrUpdateIsinDetails(spin, true);
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM66_SAVE_VDMK_COUPON_DESC)
	public static SP saveVDMKCouponDesc(SP spin) throws KSPException {
		SP spOut = new SP();
		
		try {
			String isinOid          = spin.getAsString(PARAM_KEY_ISIN_OID);
			String secEntryOid      = spin.getAsString(PARAM_KEY_SEC_ENTRY_OID);
			String faizOdemeTarihi  = spin.getAsStringNotFound(PARAM_KEY_FAIZ_ODEME_TARIHI);
			BigDecimal primOrani    = spin.get(PARAM_KEY_PRIM_ORANI).toBigDecimal();
			BigDecimal itfaKuru     = spin.get(PARAM_KEY_ITFA_KURU).toBigDecimal();
			String ekOdemeTarihi    = spin.getAsStringNotFound(PARAM_KEY_EK_ODEME_TARIH);
			BigDecimal ekOdemeOrani = spin.get(PARAM_KEY_EK_ODEME_ORAN).toBigDecimal();
			String messageOid       = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			boolean isUpdateProcess = spin.existsAndNotBlank(PARAM_KEY_UPDATE);
			boolean isFromKap       = spin.existsAndNotBlank(PARAM_KEY_FROM_KAP);
			String oldVdmkCouponOid = spin.getAsString(PARAM_KEY_CP_OBJID);
			
			VDMKCouponDesc vdkCouponDesc = new VDMKCouponDesc();
			vdkCouponDesc.setIsinOid(isinOid);
			vdkCouponDesc.setSecEntryOid(secEntryOid);
			vdkCouponDesc.setOpStat(isUpdateProcess ? OP_STAT_GUNCELLEME_GIRIS : OP_STAT_ENTRY);
			vdkCouponDesc.setOpType(OP_TYPE_A);
			vdkCouponDesc.setRecordStatus(STATUS_ACTIVE);
			vdkCouponDesc.setEntMsgIdOid(messageOid);
			vdkCouponDesc.setAppMsgIdOid("");
			vdkCouponDesc.setIsFromKap(isFromKap ? EVET : HAYIR);
			vdkCouponDesc.setFaizOrani(primOrani);
			vdkCouponDesc.setItfaKuru(itfaKuru);
			vdkCouponDesc.setEkOdemeOrani(ekOdemeOrani);
			vdkCouponDesc.setVdmkCouponDescOid(oldVdmkCouponOid);

			if (StringUtils.isNotBlank(faizOdemeTarihi)) {
				// Checking FAIZ_ODEME_TARIHI, EK_ODEME_TARIH fields
				checkDateValues(faizOdemeTarihi, ekOdemeTarihi);
				
				vdkCouponDesc.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(faizOdemeTarihi));
			}
			
			if (StringUtils.isNotBlank(ekOdemeTarihi))
				vdkCouponDesc.setEkOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(ekOdemeTarihi));
			
			Session session = HibernateUtil.getSession();
			session.save(vdkCouponDesc);
			session.flush();
			
			spOut.put(PARAM_KEY_OBJID, vdkCouponDesc.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM66_SAVE_TAKSITLI_ITFA_ENTRIES)
	public static SP saveTaksitliItfaEntries(SP spin) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			TaksitliItfaEntries taksitliItfaEntry = spin.getAsObject(PARAM_KEY_TAKSITLI_ITFA_ENTRY_OBJECT, TaksitliItfaEntries.class);
			session.save(taksitliItfaEntry);
			session.flush();
			
			spOut.put(PARAM_KEY_TAKSITLI_ITFA_OBJID, taksitliItfaEntry.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	public static SP createOrUpdateIsinDetails(SP spin, boolean isUpdateProcess) throws KSPException {

		SP spout = new SP();
		
		// From KAP
		String  secEntryOid = spin.getAsStringNotFound(PARAM_KEY_SEC_ENTRY_OID);

		String userCode     = spin.getAsString(MESSAGE_PARAM_SENDER_USER);
		String msgFunction  = spin.getAsString(MESSAGE_PARAM_PURPOSE);
		String msgType      = spin.getAsString(MESSAGE_PARAM_TYPE);
		String senderMember = spin.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE);

		String isinCode     = spin.getAsString(PARAM_KEY_ISIN);
		String kiymetNevi   = spin.getAsString(PARAM_KEY_KIYMET_NEVI);
		String stripIsin    = spin.getAsString(PARAM_KEY_STRIP_ISIN);
		String kiymetSinifi = spin.getAsString(PARAM_KEY_KIYMET_SINIFI);
		String ihracciUye   = spin.getAsString(PARAM_KEY_IHRACCI_UYE);
		int kuponSayisi     = StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_KUPON_SAYISI)) ? spin.get(PARAM_KEY_KUPON_SAYISI).toInteger() : 0;

		String itfaTuru = spin.getAsString(PARAM_KEY_ITFA_TURU);
		boolean isErkenItfa    = StringUtils.equals(itfaTuru, ITFA_TURU_ERKEN);
		boolean isTaksitliItfa = StringUtils.equals(itfaTuru, ITFA_TURU_TAKSITLI);

		String ihracGerceklesenUlke = "";
		StringBuilder sb = new StringBuilder();
		for (int j = 0; j < spin.getSize(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE); j++) {
			if (spin.get(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, j, PARAM_KEY_CHECK).toBoolean())
				sb.append(spin.get(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, j, PARAM_KEY_COUNTRY_CODE) + ",");
		}
		
		ihracGerceklesenUlke = sb.toString();

		/* Yetki kontroü yapılmaktadır. */
		checkPrivilage(userCode, msgType, msgFunction, senderMember);

		try {
			SP isinSp = new SP();
			isinSp.put(PARAM_KEY_ISIN, isinCode);
			isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSp = ServiceExecuter.execute(isinSp);

			if (!isinSp.existsKey(PARAM_KEY_ISIN_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "Isin kodu tanımlı olmalıdır.");

			String isinOid      = isinSp.getAsString(PARAM_KEY_ISIN_OID);
			BigDecimal capital  = isinSp.get(PARAM_KEY_CAPITAL).toBigDecimal();
			int instalmentCount = isinSp.get(PARAM_KEY_INSTALMENT_COUNT).toInteger();
			spin.put(PARAM_KEY_ISIN_OID, isinOid);
			
			// For screen
			if(!spin.existsAndNotBlank(PARAM_KEY_SEC_ENTRY_OID))
				spin.put(PARAM_KEY_SEC_ENTRY_OID, secEntryOid);

			SP stripIsinSp = new SP();
			if (!StringUtils.isEmpty(stripIsin)) {
				stripIsinSp.put(PARAM_KEY_ISIN, stripIsin);
				stripIsinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				stripIsinSp = ServiceExecuter.execute(stripIsinSp);
				if (!kiymetNevi.equals(TUM_KIYMET) && stripIsinSp.isEmpty())
					throw new KSPException(ErrorConstants.TM815_errorCode, "Strip Üst ISIN Kodu bulunmamaktadır.");
			}

			if (isTaksitliItfa && spin.getSize(PARAM_KEY_TAKSITLI_ITFA_LIST) != instalmentCount)
				throw new KSPException(ErrorConstants.TM006_errorCode, "Taksitli İtfa Ödeme Tarihleri tablosundaki kayıt sayısı ile kıymete ait taksit sayısı eşit olmalıdır");

			// Checking ihracciUye
			if (!SecuritiesUtil.getMember("", ihracciUye).existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.TM413_errorCode, "Üye kodu tanımlı olmalıdır.");

			int counter = 0;
			for (int i = 0; i < spin.getSize(PARAM_KEY_COUPON_LIST); i++) {
				if (spin.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI))
					counter++;
			}
			
			if ((0 != kuponSayisi && kuponSayisi != counter) || (0 == kuponSayisi && counter > 0))
				throw new KSPException(ErrorConstants.TM881_errorCode, "Kupon Sayısı kadar Kupon Faiz Ödeme Tarihi bilgisi girilmelidir.");
			
			if ((ANAPARA.equals(kiymetNevi) || KUPON.equals(kiymetNevi)) && StringUtils.isEmpty(stripIsin))
				throw new KSPException(ErrorConstants.MY44_errorCode, "Kıymet Nev-i ANAPARA veya KUPON olması durumunda STRIP UST ISIN kodu sahası boş geçilemez");
			
			// Checking table values
			String stripIsinOid = stripIsinSp.getAsStringNotFound(PARAM_KEY_ISIN_OID);
			
			if (kiymetSinifi.equals(SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
				// First checking tables like OSTDesc, OSTCouponDesc
				checkTableValuesForOST(isinOid, secEntryOid, stripIsinOid, isUpdateProcess);
				
				// Creating OSTDesc record
				String ostDescOid = createOSTDesc(spin, isinOid, capital, stripIsinOid, ihracGerceklesenUlke, isErkenItfa, isUpdateProcess);

				// Storing oid for approve process
				spin.put(PARAM_KEY_OST_OBJID, ostDescOid);

				// Creating OSTCouponDesc records
				for (int index = 0; index < spin.getSize(PARAM_KEY_COUPON_LIST); index++)
					createCouponDesc(spin, index, isUpdateProcess, true);
			}
				
			else if (kiymetSinifi.equals(SECURITY_CLASS_CODE_VDK)) {
				// First checking tables like VDMKDesc
				checkTableValuesForVDK(isinOid, secEntryOid, stripIsinOid, isUpdateProcess);
				
				// Creating VDMKDesc record
				String vdkDescOid = createVDMKDesc(spin, isinOid, capital, stripIsinOid, ihracGerceklesenUlke, isErkenItfa, isUpdateProcess);
				
				// Storing oid for approve process
				spin.put(PARAM_KEY_OST_OBJID, vdkDescOid);

				// Creating VDMKCouponDesc records
				for (int index = 0; index < spin.getSize(PARAM_KEY_COUPON_LIST); index++)
					createCouponDesc(spin, index, isUpdateProcess, false);
			}

			// Creating TaksitliItfa records 
			if (isTaksitliItfa)
				saveTaksitliItfaBilgileri(spin, isinOid, isUpdateProcess);

			// Making notification
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

			// Checking approve privilage, if exists then making approve
			if (checkHasPrivilage(userCode, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_APPROVE_OST_INFO, senderMember)) {
				spin.put(PARAM_KEY_PURPOSE, PURPOSE_APPROVE_OST_INFO);
				TM68.processTM68_APPROVE(spin);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	@SuppressWarnings("unchecked")
	private static void saveTaksitliItfaBilgileri(SP spin, String isinOid, boolean isUpdateProcess) throws KSPException, DaoException, ParseException {

		Session session = HibernateUtil.getSession();

		List<TaksitliItfa> taksitliItfaList = new ArrayList<>();
		
		if(StringUtils.isNotEmpty(isinOid)) {
			Query<TaksitliItfa> query = session.createQuery("select taksitliItfa from TaksitliItfa taksitliItfa where taksitliItfa.isinOid = :isinOid");
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
			taksitliItfaList = query.list();
			
			if(isUpdateProcess && !taksitliItfaList.isEmpty()) {
				Query<?> updateStmt = session.createQuery("update TaksitliItfaEntries set recordStatus = 'D' where isinOid = :isinOid and recordStatus = 'A'");
				updateStmt.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

				int updatedRecordCount = updateStmt.executeUpdate();
				MkkLogger.log(MkkLevel.INFO, "saveTaksitliItfaBilgileri >> " + updatedRecordCount + " TaksitliItfaEntries records updated");
			}
		}

		SP spOut;
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM66_SAVE_TAKSITLI_ITFA_ENTRIES);
			
		int index = 0;
		BigDecimal dovizKuru;
		BigDecimal odemeOrani;
		BigDecimal odemeMiktari;
		
		TaksitliItfaEntries taksitliItfaEntry;
		for (int i = 0; i < spin.getSize(PARAM_KEY_TAKSITLI_ITFA_LIST); i++) {
			taksitliItfaEntry = getTaksitliItfaEntry(taksitliItfaList, spin.getAsString(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_OBJID));
			taksitliItfaEntry.setIsinOid(isinOid);
			taksitliItfaEntry.setEntMsgIdOid(spin.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			taksitliItfaEntry.setOpStat(isUpdateProcess ? OP_STAT_GUNCELLEME_GIRIS : OP_STAT_ENTRY);
			taksitliItfaEntry.setSecEntryOid(spin.getAsString(PARAM_KEY_SEC_ENTRY_OID));
			taksitliItfaEntry.setIsFromKap(spin.existsAndNotBlank(PARAM_KEY_FROM_KAP) ? EVET : HAYIR);

			if (!isUpdateProcess || spin.get(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_SELECTED).toBoolean()) {
				odemeOrani   = getTaksitliItfaBigDecimalValue(spin, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI);
				dovizKuru    = getTaksitliItfaBigDecimalValue(spin, i, PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU);
				odemeMiktari = getTaksitliItfaBigDecimalValue(spin, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_MIKTARI);
				
				if ((odemeOrani.compareTo(BigDecimal.ZERO) > 0 || dovizKuru.compareTo(BigDecimal.ZERO) > 0)
				        && !spin.existsAndNotBlank(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI)) {
					throw new KSPException(ErrorConstants.TM907_errorCode, "Ödeme Oranı veya Ödeme Kurundan Biri Dolu Olduğunda Ödeme Tarihi Boş Olmamalıdır.");
				}

				taksitliItfaEntry.setOdemeOrani(odemeOrani);
				taksitliItfaEntry.setOdemeDovizKuru(dovizKuru);
				taksitliItfaEntry.setOdemeMiktari(odemeMiktari);

				if (spin.existsAndNotBlank(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI))
					taksitliItfaEntry.setOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI)));
			}

			serviceSP.putObject(PARAM_KEY_TAKSITLI_ITFA_ENTRY_OBJECT, taksitliItfaEntry);
			spOut = ServiceExecuter.execute(serviceSP);
			
			spin.put(PARAM_KEY_GUNCEL_TAKSITLI_ITFA_LIST, index++, PARAM_KEY_TAKSITLI_ITFA_OBJID, spOut.getAsString(PARAM_KEY_TAKSITLI_ITFA_OBJID));
		}
	}
	
	private static TaksitliItfaEntries getTaksitliItfaEntry(List<TaksitliItfa> taksitliItfaList, String objid) {
		TaksitliItfaEntries taksitliItfaEntry = new TaksitliItfaEntries();

		if (StringUtils.isNotBlank(objid)) {
			for (TaksitliItfa taksitliItfa : taksitliItfaList) {
				if (objid.equals(taksitliItfa.getObjid())) {
					taksitliItfaEntry.setIsinOid(taksitliItfa.getIsinOid());
					taksitliItfaEntry.setOdemeOrani(taksitliItfa.getOdemeOrani());
					taksitliItfaEntry.setOdemeDovizKuru(taksitliItfa.getOdemeDovizKuru());
					taksitliItfaEntry.setOdemeMiktari(taksitliItfa.getOdemeMiktari());
					taksitliItfaEntry.setOdemeTarihi(taksitliItfa.getOdemeTarihi());
					taksitliItfaEntry.setTaksitliItfaOid(taksitliItfa.getObjid());

					return taksitliItfaEntry;
				}
			}
		}

		return taksitliItfaEntry;
	}
	
	private static SP checkPrivilage(String userCode, String msgType, String msgFunction, String senderMember) throws KSPException {
		SP privilage = new SP();
		privilage.put(PARAM_KEY_USER_CODE   , userCode);
		privilage.put(PARAM_KEY_MSG_TYPE    , msgType);
		privilage.put(PARAM_KEY_MSG_PURPOSE , msgFunction);
		privilage.put(PARAM_KEY_MBR_ID      , senderMember);
	
		return SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
	}
	
	private static boolean checkHasPrivilage(String userCode, String msgType, String msgFunction, String senderMember) throws KSPException {
		try {
			return checkPrivilage(userCode, msgType, msgFunction, senderMember).existsKey(PARAM_KEY_AUTH_ID_OID);
		}
		catch (Exception e) {
			return false;
		}
	}
	
	private static void checkTableValuesForOST(String isinOid, String secEntryOid, String stripIsinOid, boolean isUpdateProcess) throws KSPException, DaoException {
		
		// Checking OSTDesc ---------------------------------------------------------------------------------------------------------------------
		checkOSTDesc(isinOid, secEntryOid, isUpdateProcess);
		
		// Checking OSTCouponDesc --------------------------------------------------------------------------------------------------------------------
		checkOSTCouponDesc(isinOid, secEntryOid, isUpdateProcess);
			
		// Checking DibsDesc --------------------------------------------------------------------------------------------------------------------
		if(!isUpdateProcess && StringUtils.isNotBlank(isinOid)) {
			SP dibsDescSP = new SP();
			try {
				dibsDescSP.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
				dibsDescSP.put(PARAM_KEY_ISIN_OID, isinOid);
				dibsDescSP = ServiceExecuter.execute(dibsDescSP);
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.INFO, "Exception occured but ignored while getting DIBS_DESC >> " + e.getMessage());
			}
			
			if (dibsDescSP.existsKey(PARAM_KEY_OBJID))
				throw new KSPException(ErrorConstants.TM606_errorCode, "İlgili ISIN Kodu için DIBS_DESC ve DIBS_COUPONS listesinde kayıt olmamalıdır.");
		}
		
		if (StringUtils.isNotEmpty(stripIsinOid)) {
			SP stripDibsDescSP = new SP();
			stripDibsDescSP.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
			stripDibsDescSP.put(PARAM_KEY_ISIN_OID, stripIsinOid);
			stripDibsDescSP = ServiceExecuter.execute(stripDibsDescSP);
			
			// STRIP UST ISIN kodu sahasına Kıymet Nev-i ANAPARA veya KUPON  olan bir kıymete ait ISIN kodu girilemez. Hata Kodu= "MY45".
			if (ANAPARA.equals(stripDibsDescSP.getAsString(PARAM_KEY_KIYMET_NEVI)) || KUPON.equals(stripDibsDescSP.getAsString(PARAM_KEY_KIYMET_NEVI)))
				throw new KSPException(ErrorConstants.MY45_errorCode, "STRIP UST ISIN kodu sahasına Kıymet Nev-i ANAPARA veya KUPON olan bir kıymete ait ISIN kodu girilemez.");
		}
	}
	
	private static void checkOSTDesc(String isinOid, String secEntryOid, boolean isUpdateProcess) throws KSPException, DaoException {

		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select ostDesc from OSTDesc ostDesc ");
		queryBuilder.append(" where ostDesc.opStat = :opStat     ");

		if (!isUpdateProcess)
			queryBuilder.append(" and ostDesc.opType = :opType ");

		if (StringUtils.isNotEmpty(isinOid))
			queryBuilder.append(" and ostDesc.isinOid = :isinOid ");
		else
			queryBuilder.append(" and ostDesc.secEntryOid = :secEntryOid ");

		Query<?> query = session.createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_OP_STAT, OP_STAT_ENTRY);

		if (!isUpdateProcess)
			query.setParameter(QUERY_PARAM_OP_TYPE, OP_TYPE_DESC);

		if (StringUtils.isNotEmpty(isinOid))
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
		else
			query.setParameter(QUERY_PARAM_SEC_ENTRY_OID, secEntryOid);

		if (!query.list().isEmpty()) {
			if (isUpdateProcess)
				throw new KSPException(ErrorConstants.TM608_errorCode, "OST_DESC ve OST_COUPON_DESC listelerinde ISIN kodu için durum kodu GR –Giriş- olan kayıt olmamalıdır.");
			else
				throw new KSPException(ErrorConstants.TM607_errorCode, "OST_DESC ve OST_COUPON_DESC tablolarında ISIN kodu için işlem türü T-Tanım ve durum kodu GR-Giriş olan kayıt olmamalıdır");
		}
	}
	
	private static void checkOSTCouponDesc(String isinOid, String secEntryOid, boolean isUpdateProcess) throws KSPException, DaoException {
		
		Session session = HibernateUtil.getSession();
		
		// Checking OSTCouponDesc --------------------------------------------------------------------------------------------------------------------
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select ostCouponDesc from OSTCouponDesc ostCouponDesc ");
		queryBuilder.append(" where ostCouponDesc.opStat = :opStat     ");
		
		if(!isUpdateProcess)
			queryBuilder.append(" and ostCouponDesc.opType = :opType ");	
		
		if(StringUtils.isNotEmpty(isinOid))
			queryBuilder.append(" and ostCouponDesc.isinOid = :isinOid ");
		else
			queryBuilder.append(" and ostCouponDesc.secEntryOid = :secEntryOid ");
		
		Query<?> query = session.createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_OP_STAT, OP_STAT_ENTRY);
		if(!isUpdateProcess)
			query.setParameter(QUERY_PARAM_OP_TYPE , OP_TYPE_DESC);
		
		if(StringUtils.isNotEmpty(isinOid))
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
		else
			query.setParameter(QUERY_PARAM_SEC_ENTRY_OID, secEntryOid);

		if (!query.list().isEmpty()) {
			if(isUpdateProcess)
				throw new KSPException(ErrorConstants.TM608_errorCode, "OST_DESC ve OST_COUPON_DESC listelerinde ISIN kodu için durum kodu GR –Giriş- olan kayıt olmamalıdır.");
			else
				throw new KSPException(ErrorConstants.TM607_errorCode, "OST_DESC ve OST_COUPON_DESC tablolarında ISIN kodu için işlem türü T-Tanım ve durum kodu GR-Giriş olan kayıt olmamalıdır");
		}
	}

	@SuppressWarnings("unchecked")
	private static void checkTableValuesForVDK(String isinOid, String secEntryOid, String stripIsinOid, boolean isUpdateProcess) throws KSPException, DaoException {

		Session session = HibernateUtil.getSession();

		// Checking VDMKDesc -------------------------------------------------------------------------------------------------------------------------------------------
		checkVDMKDesc(isinOid, secEntryOid, isUpdateProcess);
		
		// Checking VDMKDesc -------------------------------------------------------------------------------------------------------------------------------------------
		checkVDMKCouponDesc(stripIsinOid, secEntryOid, isUpdateProcess);

		if (StringUtils.isNotEmpty(stripIsinOid)) {
			Query<VDMKDesc> stripIsinIdControlQuery = session.createQuery("select vdkDesc from VDMKDesc vdkDesc where vdkDesc.isinOid =:isinOid and vdkDesc.opType = :opType and vdkDesc.opStat = :opStat");
			stripIsinIdControlQuery.setParameter(QUERY_PARAM_ISIN_OID, stripIsinOid);
			stripIsinIdControlQuery.setParameter(QUERY_PARAM_OP_TYPE, OP_TYPE_A);
			stripIsinIdControlQuery.setParameter(QUERY_PARAM_OP_STAT, OP_STAT_APPROVE);

			List<VDMKDesc> vdkDescList = stripIsinIdControlQuery.list();

			if (vdkDescList.isEmpty())
				throw new KSPException(ErrorConstants.TM815_errorCode, "Strip Üst ISIN Kodu bulunmamaktadır.");

			VDMKDesc vdkDescControl = vdkDescList.get(0);

			if (ANAPARA.equals(vdkDescControl.getKiymetNevi()) || KUPON.equals(vdkDescControl.getKiymetNevi()))
				throw new KSPException(ErrorConstants.MY45_errorCode, "STRIP UST ISIN kodu sahasına Kıymet Nev-i ANAPARA veya KUPON olan bir kıymete ait ISIN kodu girilemez.");
		}
	}

	private static void checkVDMKDesc(String isinOid, String secEntryOid,  boolean isUpdateProcess) throws KSPException, DaoException {

		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select vdkDesc from VDMKDesc vdkDesc");
		queryBuilder.append(" where vdkDesc.opType = :opType     ");
		queryBuilder.append("   and vdkDesc.opStat = :opStat     ");
		if (StringUtils.isNotEmpty(isinOid))
			queryBuilder.append("   and vdkDesc.isinOid = :isinOid ");
		else
			queryBuilder.append("   and vdkDesc.secEntryOid = :secEntryOid ");

		Query<?> query = session.createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_OP_TYPE, OP_TYPE_A);
		query.setParameter(QUERY_PARAM_OP_STAT, isUpdateProcess ? OP_STAT_GUNCELLEME_GIRIS : OP_STAT_ENTRY);
		if (StringUtils.isNotEmpty(isinOid))
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
		else
			query.setParameter(QUERY_PARAM_SEC_ENTRY_OID, secEntryOid);

		if (!query.list().isEmpty()) {
			if(isUpdateProcess)
				throw new KSPException(ErrorConstants.TM810_errorCode, "VDK_DESC ve VDK_COUPON_DESC tablolarında ISIN kodu için OP_STAT ='GN'-Güncelleme ve OP_TYPE='A-Aktif' olmamalıdır");
			else
				throw new KSPException(ErrorConstants.TM808_errorCode, "VDK_DESC ve VDK_COUPON_DESC tablolarında ISIN kodu için OP_STAT=GR ve OP_TYPE=A olan kayıt olmamalıdır");
		}
	}
	
	private static void checkVDMKCouponDesc(String isinOid, String secEntryOid, boolean isUpdateProcess) throws KSPException, DaoException {

		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select vdkCouponDesc from VDMKCouponDesc vdkCouponDesc ");
		queryBuilder.append(" where vdkCouponDesc.opType = :opType     ");
		queryBuilder.append("   and vdkCouponDesc.opStat = :opStat     ");
		if (StringUtils.isNotEmpty(isinOid))
			queryBuilder.append("   and vdkCouponDesc.isinOid = :isinOid ");
		else
			queryBuilder.append("   and vdkCouponDesc.secEntryOid = :secEntryOid ");

		Query<?> query = session.createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_OP_TYPE, OP_TYPE_A);
		query.setParameter(QUERY_PARAM_OP_STAT, isUpdateProcess ? OP_STAT_GUNCELLEME_GIRIS : OP_STAT_ENTRY);
		if (StringUtils.isNotEmpty(isinOid))
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
		else
			query.setParameter(QUERY_PARAM_SEC_ENTRY_OID, secEntryOid);

		if (!query.list().isEmpty()) {
			if(isUpdateProcess)
				throw new KSPException(ErrorConstants.TM810_errorCode, "VDK_DESC ve VDK_COUPON_DESC tablolarında ISIN kodu için OP_STAT ='GN'-Güncelleme ve OP_TYPE='A-Aktif' olmamalıdır");
			else
				throw new KSPException(ErrorConstants.TM808_errorCode, "VDK_DESC ve VDK_COUPON_DESC tablolarında ISIN kodu için OP_STAT=GR ve OP_TYPE=A olan kayıt olmamalıdır");
		}
	}
	
	private static void createCouponDesc(SP spin, int index, boolean isUpdateProcess, boolean isOst) throws KSPException {
		MksServiceEnum serviceName;
		if(isOst)
			serviceName = MksServiceEnum.SECURITIES_TM66_SAVE_OST_COUPON_DESC;
		else
			serviceName = MksServiceEnum.SECURITIES_TM66_SAVE_VDMK_COUPON_DESC;
		
		SP serviceSP = new SP();
		serviceSP.setServiceName(serviceName);
		serviceSP.putAll(spin, new String[] { MESSAGE_PARAM_MESSAGE_OID, PARAM_KEY_FROM_KAP, PARAM_KEY_ISIN_OID, PARAM_KEY_SEC_ENTRY_OID });
		if(isUpdateProcess)
			serviceSP.put(PARAM_KEY_UPDATE, true);

		serviceSP.put(PARAM_KEY_FAIZ_ODEME_TARIHI , spin.getAsString(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_FAIZ_ODEME_TARIHI));
		serviceSP.put(PARAM_KEY_PRIM_ORANI        , spin.getAsString(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_PRIM_ORANI));
		serviceSP.put(PARAM_KEY_ITFA_KURU         , spin.getAsString(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_ITFA_KURU));
		serviceSP.put(PARAM_KEY_EK_ODEME_TARIH    , spin.getAsString(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_EK_ODEME_TARIH));
		serviceSP.put(PARAM_KEY_EK_ODEME_ORAN     , spin.getAsString(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_EK_ODEME_ORAN));
		serviceSP.put(PARAM_KEY_CP_OBJID          , spin.getAsStringNotFound(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_CP_OBJID));
		
		String couponOid =  ServiceExecuter.execute(serviceSP).getAsString(PARAM_KEY_OBJID);
		String faizOdemeTarihi = spin.getAsStringNotFound(PARAM_KEY_COUPON_LIST, index, PARAM_KEY_FAIZ_ODEME_TARIHI);
		
		spin.put(PARAM_KEY_OST_CP_GUNC, index, PARAM_KEY_CP_OBJID, couponOid);
		spin.put(PARAM_KEY_OST_CP_GUNC, index, PARAM_KEY_FAIZ_ODEME_TARIHI, faizOdemeTarihi);
	}
	
	private static String createVDMKDesc(SP spin, String isinOid, BigDecimal capital, String stripIsinOid, String ihracGerceklesenUlke, boolean isErkenItfa, boolean isUpdateProcess) throws KSPException {
		try {
			String messageOid   = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String  secEntryOid = spin.getAsStringNotFound(PARAM_KEY_SEC_ENTRY_OID);
			boolean isFromKap   = spin.existsAndNotBlank(PARAM_KEY_FROM_KAP);
			boolean isCollAsetTypeValue = spin.existsAndNotBlank(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE);
			
			VDMKDesc vdkDesc = new VDMKDesc();
			vdkDesc.setIsinOid         (isinOid);
			vdkDesc.setSecEntryOid     (secEntryOid);
			vdkDesc.setEntMsgIdOid     (messageOid);
			vdkDesc.setAppMsgIdOid     ("");
			vdkDesc.setOpStat          (isUpdateProcess ? OP_STAT_GUNCELLEME_GIRIS : OP_STAT_ENTRY);
			vdkDesc.setOpType          (OP_TYPE_A);
			vdkDesc.setStripUstIsinOid (stripIsinOid);
			vdkDesc.setToplamIhracNominali(capital);
			vdkDesc.setIsFromKap(isFromKap ? EVET : HAYIR);
			
			// Optional fields
			vdkDesc.setGarantor        (spin.getAsStringNotFound(PARAM_KEY_GARANTOR));
			vdkDesc.setGarantorFlag    (spin.getAsStringNotFound(PARAM_KEY_GARANTOR_FLAG));
			vdkDesc.setKiymetNevi      (spin.getAsStringNotFound(PARAM_KEY_KIYMET_NEVI));
			vdkDesc.setAciklama        (spin.getAsStringNotFound(PARAM_KEY_ACIKLAMA));
			vdkDesc.setKaynakKurulus   (spin.getAsStringNotFound(PARAM_KEY_KAYNAK_KURULUS));
			vdkDesc.setKurucuKurulus   (spin.getAsStringNotFound(PARAM_KEY_KURUCU_KURULUS));
			vdkDesc.setYetkiliKurulus  (spin.getAsStringNotFound(PARAM_KEY_YETKILI_KURULUS));
			vdkDesc.setFonUnvani       (spin.getAsStringNotFound(PARAM_KEY_FON_UNVANI));
			vdkDesc.setFonKullanicisi  (spin.getAsStringNotFound(PARAM_KEY_FON_KULLANICISI));
			vdkDesc.setFaizDagitimOrani(spin.getAsStringNotFound(PARAM_KEY_FAIZ_ORANI));
			vdkDesc.setFaizOraniTuru   (spin.getAsStringNotFound(PARAM_KEY_FAIZ_ORANI_TURU));
			vdkDesc.setBorsaIslemSirasi(spin.getAsStringNotFound(PARAM_KEY_BORSA_ISLEM_SIRASI));
			vdkDesc.setMerkeziSaklamaci(spin.getAsStringNotFound(PARAM_KEY_MERKEZI_SAKLAMACI));
			vdkDesc.setCollManager	   (spin.getAsString(PARAM_KEY_COLL_MANAGER));
			vdkDesc.setCollAsetType	   (spin.getAsString(PARAM_KEY_COLL_ASET_TYPE));
			vdkDesc.setCollRate		   (spin.getAsString(PARAM_KEY_COLL_RATE));
			vdkDesc.setFloatRateRef	   (spin.getAsString(PARAM_KEY_FLOAT_RATE_REF));

			if(isCollAsetTypeValue) {
				String collAsetTypeValue = spin.getAsString(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE);
				vdkDesc.setIsCollAsetTypeValue(collAsetTypeValue);
			}
			
			if(spin.existsAndNotBlank(PARAM_KEY_KURUL_KAYIT_TARIHI))
				vdkDesc.setKurulKayitAlinmaTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_KURUL_KAYIT_TARIHI)));
			
			if (StringUtils.isNotEmpty(ihracGerceklesenUlke))
				vdkDesc.setIhracGerceklesenUlke(ihracGerceklesenUlke);
			
			if (spin.existsKey(PARAM_KEY_PRIM_ORANI))
				vdkDesc.setFaizOrani(spin.get(PARAM_KEY_PRIM_ORANI).toBigDecimal());
			
			if (spin.existsKey(PARAM_KEY_ITFA_KURU))
				vdkDesc.setItfaKuru(spin.get(PARAM_KEY_ITFA_KURU).toBigDecimal());
			else
				vdkDesc.setItfaKuru(BigDecimal.ZERO);

			if (isErkenItfa) {
				if (spin.existsAndNotBlank(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI))
					vdkDesc.setErkenItfaOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI)));
				
				if (spin.existsAndNotBlank(PARAM_KEY_ERKEN_ITFA_TALEP_BASL))
					vdkDesc.setErkenItfaTalepBas(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ERKEN_ITFA_TALEP_BASL)));
				
				if (spin.existsAndNotBlank(PARAM_KEY_ERKEN_ITFA_TALEP_SON))
					vdkDesc.setErkenItfaTalepSon(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ERKEN_ITFA_TALEP_SON)));
				
				if (spin.existsKey(PARAM_KEY_ERKEN_ITFA_ORANI))
					vdkDesc.setErkenItfaOrani(new BigDecimal(spin.getAsString(PARAM_KEY_ERKEN_ITFA_ORANI)));
			}

			Session session = HibernateUtil.getSession();
			session.save(vdkDesc);
			session.flush();
			
			return vdkDesc.getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	private static String createOSTDesc(SP spin, String isinOid, BigDecimal capital, String stripIsinOid, String ihracGerceklesenUlke, boolean isErkenItfa, boolean isUpdateProcess) throws KSPException {
		try {
			String kiymetNevi   		= spin.getAsString(PARAM_KEY_KIYMET_NEVI);
			String messageOid   		= spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String  secEntryOid 		= spin.getAsStringNotFound(PARAM_KEY_SEC_ENTRY_OID);
			boolean isFromKap   		= spin.existsAndNotBlank(PARAM_KEY_FROM_KAP);
			boolean isCollAsetTypeValue = spin.existsAndNotBlank(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE);
			
			OSTDesc ostDesc = new OSTDesc();
			ostDesc.setOpStat(OP_STAT_ENTRY);
			ostDesc.setOpType(isUpdateProcess ? OP_TYPE_UPDATE : OP_TYPE_DESC);
			ostDesc.setAciklama(spin.getAsStringNotFound(PARAM_KEY_ACIKLAMA));
			ostDesc.setFaizDagitimOrani(spin.getAsStringNotFound(PARAM_KEY_FAIZ_ORANI));
			ostDesc.setFaizOraniTuru(spin.getAsStringNotFound(PARAM_KEY_FAIZ_ORANI_TURU));
			ostDesc.setMerkeziSaklamaci(spin.getAsStringNotFound(PARAM_KEY_MERKEZI_SAKLAMACI));
			ostDesc.setBorsaIslemSirasi(spin.getAsStringNotFound(PARAM_KEY_BORSA_ISLEM_SIRASI));
			
			ostDesc.setIsinOid(isinOid);
			ostDesc.setSecEntryOid(secEntryOid);
			ostDesc.setStripUstIsinOid(stripIsinOid);
			ostDesc.setToplamIhracNominali(capital);
			ostDesc.setEntMsgIdOid(messageOid);
			ostDesc.setKiymetNevi(kiymetNevi);
			ostDesc.setOpDate(new MKKDateTime().getDateTime());
			ostDesc.setRecordStatus(STATUS_ACTIVE);
			ostDesc.setIsFromKap(isFromKap ? EVET : HAYIR);		
			ostDesc.setCollManager(spin.getAsString(PARAM_KEY_COLL_MANAGER));
			ostDesc.setCollAsetType(spin.getAsString(PARAM_KEY_COLL_ASET_TYPE));
			ostDesc.setCollRate(spin.getAsString(PARAM_KEY_COLL_RATE));
			ostDesc.setFloatRateRef(spin.getAsString(PARAM_KEY_FLOAT_RATE_REF));

			if(isCollAsetTypeValue) {
				String collAsetTypeValue = spin.getAsString(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE);
				ostDesc.setIsCollAsetTypeValue(collAsetTypeValue);
			}
			
			if(isUpdateProcess)
				ostDesc.setIhracTuru(spin.getAsString(PARAM_KEY_SATIS_SEKLI));

			if (spin.existsKey(PARAM_KEY_PRIM_ORANI))
				ostDesc.setFaizOrani(spin.get(PARAM_KEY_PRIM_ORANI).toBigDecimal());
			else
				ostDesc.setFaizOrani(BigDecimal.ZERO);
			
			if (StringUtils.isNotEmpty(ihracGerceklesenUlke))
				ostDesc.setIhracGerceklesenUlke(ihracGerceklesenUlke);
				
			if (spin.existsAndNotBlank(PARAM_KEY_ITFA_KURU))
				ostDesc.setItfaKuru(spin.get(PARAM_KEY_ITFA_KURU).toBigDecimal());
			else
				ostDesc.setItfaKuru(BigDecimal.ZERO);
			
			if(spin.existsAndNotBlank(PARAM_KEY_KURUL_KAYIT_TARIHI))
				ostDesc.setKurulKayitAlinmaTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_KURUL_KAYIT_TARIHI)));

			if (isErkenItfa) {
				if (spin.existsKey(PARAM_KEY_ERKEN_ITFA_ORANI))
					ostDesc.setErkenItfaOrani(new BigDecimal(spin.getAsString(PARAM_KEY_ERKEN_ITFA_ORANI)));
				
				if (spin.existsAndNotBlank(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI))
					ostDesc.setErkenItfaOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI)));
				
				if (spin.existsAndNotBlank(PARAM_KEY_ERKEN_ITFA_TALEP_BASL))
					ostDesc.setErkenItfaTalepBas(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ERKEN_ITFA_TALEP_BASL)));
				
				if (spin.existsAndNotBlank(PARAM_KEY_ERKEN_ITFA_TALEP_SON))
					ostDesc.setErkenItfaTalepSon(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ERKEN_ITFA_TALEP_SON)));
			}

			Session session = HibernateUtil.getSession();
			session.save(ostDesc);
			
			return ostDesc.getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM66_SAVE_OST_COUPON_DESC)
	public static SP createOSTCouponDesc(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String messageOid       = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			boolean isFromKap       = spin.existsAndNotBlank(PARAM_KEY_FROM_KAP);
			String isinOid          = spin.getAsString(PARAM_KEY_ISIN_OID);
			String secEntryOid      = spin.getAsString(PARAM_KEY_SEC_ENTRY_OID);
			boolean isUpdateProcess = spin.existsAndNotBlank(PARAM_KEY_UPDATE);
			String faizOdemeTarihi  = spin.getAsStringNotFound(PARAM_KEY_FAIZ_ODEME_TARIHI);
			BigDecimal primOrani    = spin.get(PARAM_KEY_PRIM_ORANI).toBigDecimal();
			BigDecimal itfaKuru     = spin.get(PARAM_KEY_ITFA_KURU).toBigDecimal();
			String ekOdemeTarihi    = spin.getAsStringNotFound(PARAM_KEY_EK_ODEME_TARIH);
			BigDecimal ekOdemeOrani = spin.get(PARAM_KEY_EK_ODEME_ORAN).toBigDecimal();
			String oldCouponDescOid = spin.getAsString(PARAM_KEY_CP_OBJID);
			
			OSTCouponDesc ostCp = new OSTCouponDesc();
			ostCp.setIsinOid(isinOid);
			ostCp.setSecEntryOid(secEntryOid);
			ostCp.setEntMsgIdOid(messageOid);
			ostCp.setOpStat(OP_STAT_ENTRY);
			ostCp.setOpType(isUpdateProcess ? OP_TYPE_UPDATE : OP_TYPE_DESC);
			ostCp.setRecordStatus(STATUS_ACTIVE);
			ostCp.setAppMsgIdOid("");
			ostCp.setIsFromKap(isFromKap ? EVET : HAYIR);
			ostCp.setOstCouponDescOid(oldCouponDescOid);
			
			if (StringUtils.isNotBlank(faizOdemeTarihi)) {
				// Checking FAIZ_ODEME_TARIHI, EK_ODEME_TARIH fields
				checkDateValues(faizOdemeTarihi, ekOdemeTarihi);

				ostCp.setFaizOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(faizOdemeTarihi));
				
				if(StringUtils.isNotBlank(ekOdemeTarihi))
					ostCp.setEkOdemeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(ekOdemeTarihi));
			}
			
			ostCp.setFaizOrani(primOrani);
			ostCp.setItfaKuru(itfaKuru);
			ostCp.setEkOdemeOrani(ekOdemeOrani);

			Session session = HibernateUtil.getSession();
			session.save(ostCp);
			session.flush();
			
			spOut.put(PARAM_KEY_OBJID, ostCp.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	private static void checkDateValues(String faizOdemeTarihi, String ekOdemeTarihi) throws KSPException {
		if (StringUtils.isNotBlank(ekOdemeTarihi) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(ekOdemeTarihi), new MKKDateTime(faizOdemeTarihi)))
			throw new KSPException(ErrorConstants.TM611_errorCode, "Ek ödeme tarihi faiz ödeme tarihinden küçük olmamalıdır.");
	}
	
	private static BigDecimal getTaksitliItfaBigDecimalValue(SP spin, int rowNum, String paramKey) {
		try {
			if(spin.existsAndNotBlank(PARAM_KEY_TAKSITLI_ITFA_LIST, rowNum, paramKey)
				&& !StringUtils.equalsIgnoreCase(spin.getAsString(PARAM_KEY_TAKSITLI_ITFA_LIST, rowNum, paramKey), "null"))
				return spin.get(PARAM_KEY_TAKSITLI_ITFA_LIST, rowNum, paramKey).toBigDecimal();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "getTaksitliItfaBigDecimalValue >> Value is not Bigdecimal. ErrorDesc: " + e.getMessage());
		}
		
		return BigDecimal.ZERO;
	}
	
}