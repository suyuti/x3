package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_RC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENABLE_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAK_SAHIPLIGI_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_GERCEKLESEN_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERKEZI_SAKLAMACI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_YERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STRIP_UST_ISIN_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_IHRAC_LIMITI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DBA_DESC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ITFA_HAK_SAHIPLIGI_TARIHI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.REAL_HAK_SAHIPLIGI_TARIHI;

import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.TM126;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;
import tr.com.mkk.ksp.securities.orm.DBACouponDesc;
import tr.com.mkk.ksp.securities.orm.DBADesc;
import tr.com.mkk.ksp.securities.orm.DDBSCoupon;
import tr.com.mkk.ksp.securities.orm.DDBSDesc;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;


/**
 * @author abesler
 */

@SuppressWarnings("unchecked")
public class TM126AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.DBA_TM126_PROCESS)
	public static CSBag dbaProcess(CSBag inbag) throws CSException {
		CSBag bagOut = new CSBag();
		SP spOut     = new SP();
		
		try {
			String type         = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();
			String isin         = inbag.get(PARAM_KEY_ISIN).toString();
			String enableUpdate = "F";
			String kiymetSinifi = "";
			
			if (type.equals(SecuritiesConstants.DBA_LOAD)) {
				String isinOid = "";
				SP isinSp      =  new SP();
				
				try {
					isinSp       = SecuritiesUtil.getSecuritiesIsin(PARAM_KEY_ISIN, isin);
					isinOid      = isinSp.getAsString(PARAM_KEY_ISIN_OID);
					isinSp       = SecuritiesUtil.getSecClass(isinSp);
					kiymetSinifi = isinSp.getAsString(PARAM_KEY_SEC_CLASS_CODE);
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException("ISIN Kodu alımında hata!");
				}

				if (kiymetSinifi.equals(PARAM_KEY_DBA)) {
					getIsinDetails(isinOid).copyTo(bagOut);

					CSBag details = kiymetSinifi.equals(PARAM_KEY_DBA) ? getDbaDetails(isinOid) : new CSBag();

					if (details.getAllKeys().hasMoreElements()) // detay varsa update flagini cek
						enableUpdate = "T";

					details.copyTo(bagOut);
				}
				else
					bagOut.put(PARAM_KEY_ISIN, isin);

				bagOut.put(PARAM_KEY_ENABLE_UPDATE, enableUpdate);
			}
			else {
				int counter = 0;
				MKKDateTime itfaDate = null;
				
				if (inbag.existsBagKey(PARAM_KEY_ITFA_ODEME_TARIHI))
					itfaDate = new MKKDateTime(inbag.get(PARAM_KEY_ITFA_ODEME_TARIHI).toString());

				for (int i = 0; i < inbag.getSize(PARAM_KEY_COUPON_LIST); i++) {
					if (inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_SELECTED).toString().equals("1")) {
						if (inbag.get(PARAM_KEY_FAIZ_ORANI_TURU).toString().equals("S")) {
							if (inbag.existsBagKey(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI) && UsufructUtil.isAmountEqualsZero(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI).toString()))
								counter++;
						}
						
						if (itfaDate != null && inbag.existsBagKey(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI)
						        && StringUtils.isNotBlank(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI).toString())
						        && MKKDateTimeUtil.isAfterDate(new MKKDateTime(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI).toString()), itfaDate))
							ExceptionHandler.throwCSException("Girilen Faiz ödeme tarihi, kıymetin İtfa Ödeme tarihinden büyük olmamalıdır.");
					}
					
					if (counter > 0)
						ExceptionHandler.throwCSException("Faiz Getiri Oranı Türü Sabit Faiz/Getiri Olduğunda Kupon/Getiri Oranı Sıfırdan Büyük Olmalıdır.");
				}
				
				if (type.equals(SecuritiesConstants.DBA_NEW)) {
					String purpose = SecuritiesConstants.PURPOSE_NEW_DBA_INFO;
					SPUtil.copyCSBagIntoSP(inbag, spOut);

					if (inbag.existsBagKey(PARAM_KEY_CORE_RC)) {
						spOut.remove(PARAM_KEY_CORE_RC);
						spOut.remove(PARAM_KEY_CORE_SIGN);
					}

					spOut.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));
					
					TM126.processNew(spOut);

					createSuccessScreenMessage(bagOut, spOut.getAsString(PARAM_KEY_MESSAGE_ID));
				}
				else if (type.equals(SecuritiesConstants.DBA_UPDATE)) {
					SPUtil.copyCSBagIntoSP(inbag, spOut);
					String purpose = SecuritiesConstants.PURPOSE_UPDATE_DBA_INFO;
					
					spOut.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));
					
					TM126.processUpdate(spOut);

					createSuccessScreenMessage(bagOut, spOut.getAsString(PARAM_KEY_MESSAGE_ID));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagOut;
	}
 
	private static CSBag getDbaDetails(String isinOid) throws KSPException, DaoException {
		CSBag bagOut = new CSBag();
		
		Session session = HibernateUtil.getSession();

		Query<DDBSDesc> ddbsQuery = session.createQuery("select dd from DDBSDesc dd where dd.isinOid = :isinOid ");
		ddbsQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

		List<DDBSDesc> ddbsList = ddbsQuery.list();

		if (ddbsList.size() == 1) {
			DDBSDesc ddbsDesc = ddbsList.get(0);
			String dbaDescOid = ddbsDesc.getDbaDescOid();

			Query<Object[]> dbaQuery = session.createQuery("select dba,i from DBADesc dba,Isin i where dba.objid=:dbaDescOid and dba.isinOid=i.objid ");
			dbaQuery.setParameter(QUERY_PARAM_DBA_DESC_OID, dbaDescOid);

			List<Object[]> dbaDescList = dbaQuery.list();
			
			if (dbaDescList.size() == 1) {
				Object[] objectList = dbaDescList.get(0);
				DBADesc dbaDesc     = (DBADesc) objectList[0];
				Isin isin           = (Isin) objectList[1];

				if (StringUtils.isNotEmpty(dbaDesc.getStripUstIsinOid())) {
					SP stripIsinSp = SecuritiesUtil.getSecuritiesIsin(PARAM_KEY_ISIN_OID, dbaDesc.getStripUstIsinOid());
					bagOut.put(PARAM_KEY_STRIP_UST_ISIN_KODU, stripIsinSp.getAsString(PARAM_KEY_ISIN));
				}
				
				if (StringUtils.isNotEmpty(isin.getSatisSekli()))
					bagOut.put(PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());

				if (dbaDesc.getFaizOrani() != null)
					bagOut.put(PARAM_KEY_FAIZ_ORANI, dbaDesc.getFaizOrani().toString());

				if (StringUtils.isNotEmpty(dbaDesc.getFaizOraniTuru()))
					bagOut.put(PARAM_KEY_FAIZ_ORANI_TURU, dbaDesc.getFaizOraniTuru());

				if (StringUtils.isNotEmpty(dbaDesc.getAciklama()))
					bagOut.put(PARAM_KEY_ACIKLAMA, dbaDesc.getAciklama());

				if (StringUtils.isNotEmpty(dbaDesc.getKiymetNevi()))
					bagOut.put(PARAM_KEY_KIYMET_NEVI, dbaDesc.getKiymetNevi());

				if (StringUtils.isNotEmpty(dbaDesc.getIhracGerceklesenUlke())) {
					bagOut.put(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, dbaDesc.getIhracGerceklesenUlke());

					String[] ihracUlkeArray = dbaDesc.getIhracGerceklesenUlke().split(",");

					List<Country> countryList = getCountryList();
					int counter = 0;
					for (Country ctry : countryList) {
						bagOut.put(PARAM_KEY_TABLE, counter, PARAM_KEY_COUNTRY_CODE, ctry.getCountryCode());
						bagOut.put(PARAM_KEY_TABLE, counter, PARAM_KEY_COUNTRY_DESC, ctry.getCountryDesc());

						for (int j = 0; j < ihracUlkeArray.length; j++) {
							if (ihracUlkeArray[j].equals(ctry.getCountryCode()))
								bagOut.put(PARAM_KEY_TABLE, counter, PARAM_KEY_CHECK, true);
						}
						
						counter++;
					}
				}
				if (StringUtils.isNotEmpty(dbaDesc.getMerkeziSaklamaci()))
					bagOut.put(PARAM_KEY_MERKEZI_SAKLAMACI, dbaDesc.getMerkeziSaklamaci());

				if (StringUtils.isNotEmpty(dbaDesc.getBorsaIslemDurumu()))
					bagOut.put(PARAM_KEY_BORSA_ISLEM_DURUMU, dbaDesc.getBorsaIslemDurumu());

				if (dbaDesc.getItfaHakSahipligiTarihi() != null)
					bagOut.put(ITFA_HAK_SAHIPLIGI_TARIHI, MKKDateTimeUtil.formatAsMKKDate(dbaDesc.getItfaHakSahipligiTarihi()));

				if (dbaDesc.getItfaOdemeTarihi() != null)
					bagOut.put(PARAM_KEY_ITFA_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(dbaDesc.getItfaOdemeTarihi()));

				if (dbaDesc.getItfaKuru() != null)
					bagOut.put(PARAM_KEY_ITFA_KURU, dbaDesc.getItfaKuru().toString());

				Query<DDBSCoupon> ddbsCouponQuery = session.createQuery("select dcg from DDBSCoupon dcg where dcg.isinOid = :isinOid ");
				ddbsCouponQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

				List<DDBSCoupon> ddbsCouponList = ddbsCouponQuery.list();

				for (int i = 0; i < ddbsCouponList.size(); i++) {
					DDBSCoupon ddbsCoupon       = ddbsCouponList.get(i);
					DBACouponDesc dbaCouponDesc = session.get(DBACouponDesc.class, ddbsCoupon.getDbaCouponOid());

					if (dbaCouponDesc != null) {
						if (dbaCouponDesc.getFaizOdemeTarihi() != null) {
							bagOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI,      MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getFaizOdemeTarihi()));
							bagOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getFaizOdemeTarihi()));
						}

						if (dbaCouponDesc.getFaizOrani() != null) {
							bagOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI,      dbaCouponDesc.getFaizOrani().toString());
							bagOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ORANI, dbaCouponDesc.getFaizOrani().toString());
						}

						bagOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, dbaCouponDesc.getObjid());
						
						if (dbaCouponDesc.getHakSahipligiTarihi() != null) {
							bagOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_HAK_SAHIPLIGI_TARIHI, MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getHakSahipligiTarihi()));
							bagOut.put(PARAM_KEY_COUPON_LIST, i, REAL_HAK_SAHIPLIGI_TARIHI,      MKKDateTimeUtil.formatAsMKKDate(dbaCouponDesc.getHakSahipligiTarihi()));
						}
					}
				}
			}
		}
		
		return bagOut;
	}

	private static CSBag getIsinDetails(String isinOid) throws KSPException, DaoException {
		Session session  = HibernateUtil.getSession();
		
		CSBag bagOut     = new CSBag();
		Isin isin        = session.get(Isin.class, isinOid);
		IsinsMic isinMic = isin.getIsinsMics();

		if (isinMic != null)
			bagOut.put(PARAM_KEY_DOVIZ_KODU, SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode());

		bagOut.put(PARAM_KEY_ISIN, isin.getIsin());

		if (StringUtils.isNotEmpty(isin.getIsinDesc()))
			bagOut.put(PARAM_KEY_KIYMET_ADI, isin.getIsinDesc());

		SP secClassSp = new SP();
		secClassSp.put(PARAM_KEY_SEC_TYPE_CODE, isin.getDetClassCode());
		secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		secClassSp = ServiceExecuter.execute(secClassSp);

		if (StringUtils.isNotEmpty(secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE)))
			bagOut.put(PARAM_KEY_KIYMET_SINIFI, secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE));

		if (StringUtils.isNotEmpty(isin.getDetClassCode()))
			bagOut.put(PARAM_KEY_KIYMET_TIPI, isin.getDetClassCode());

		if (StringUtils.isNotEmpty(isin.getSatisSekli()))
			bagOut.put(PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());

		if (isin.getExportDate() != null)
			bagOut.put(PARAM_KEY_IHRAC_TARIHI, MKKDateTimeUtil.formatAsMKKDate(isin.getExportDate()));

		if (isin.getCapital() != null)
			bagOut.put(PARAM_KEY_UYE_IHRAC_LIMITI, isin.getCapital().toString());

		if (isin.getKuponSayisi() != null)
			bagOut.put(PARAM_KEY_KUPON_SAYISI, isin.getKuponSayisi().toString());

		if (StringUtils.isNotEmpty(isin.getOdemeTuru()))
			bagOut.put(PARAM_KEY_ODEME_TURU, isin.getOdemeTuru());

		if (StringUtils.isNotEmpty(isin.getMaturityStartDate()))
			bagOut.put(PARAM_KEY_VADE_BASLANGIC_TARIHI, isin.getMaturityStartDate());

		if (StringUtils.isNotEmpty(isin.getSalePlace()))
			bagOut.put(PARAM_KEY_SATIS_YERI, isin.getSalePlace());

		List<Country> countryList = getCountryList();

		int counter = 0;
		for (Country ctry : countryList) {
			bagOut.put(PARAM_KEY_TABLE, counter, PARAM_KEY_COUNTRY_CODE, ctry.getCountryCode());
			bagOut.put(PARAM_KEY_TABLE, counter, PARAM_KEY_COUNTRY_DESC, ctry.getCountryDesc());
			counter++;
		}
		
		SP memberSp = new SP();
		memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSp.put(PARAM_KEY_OID, isin.getMbrIdOid());
		memberSp = ServiceExecuter.execute(memberSp);

		bagOut.put(PARAM_KEY_IHRACCI_UYE, memberSp.getAsString(PARAM_KEY_MBR_ID));

		return bagOut;
	}

	private static List<Country> getCountryList() {
		List<Country> countryList = CacheHelper.getCacheAllListByCacheName(Country.class);
		Collections.sort(countryList, (country1, country2) -> StringUtils.compare(country1.getCountryDesc(), country2.getCountryDesc()));

		return countryList;
	}

}