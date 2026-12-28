/*
 * Created on 02.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanType;

/**
 * @author mdemir Borsa İşlem Yasağı Girişi EBML kontrollerinin yapıldığı sınıf
 */
public class IY10AU extends AuroraScreenUI implements ExchangeBanConstants {
	/**
	 * Borsa işlem yasağı koyma giriş işlemini yapar.
	 * 
	 * @param inBag Ekrandan gelen bilgiler
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY10AU_CREATE)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();

		try {
			ExchangeBanUtil.validateExchangeBan(inBag);
			// Mesaj kayıt işlemleri
			SP spMessage;
			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString()) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString()))
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, ExchangeBanConstants.PURPOSE_NEW_SALE_BAN_ENTRY);
			else
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, PURPOSE_IY_NEW_BAN_ENTRY);
			spin.putAll(spMessage);
			spin.setServiceName(MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_ENTRY);

			spin.put(REGISTRY_NO, inBag.get(REGISTRY_NO).toString());
			spin.put(PARAM_KEY_CMB_BAN_ADJ_NO, inBag.get(PARAM_KEY_CMB_BAN_ADJ_NO).toString());
			spin.put(PARAM_KEY_BAN_TYPE_CODE, inBag.get(PARAM_KEY_BAN_TYPE_CODE).toString());
			spin.put(MIC, inBag.get(MIC).toString());
			spin.put(ISIN, inBag.get(ISIN).toString());
			spin.put(PARAM_KEY_BAN_START_DATE, inBag.get(PARAM_KEY_BAN_START_DATE).toString());
			spin.put(PARAM_KEY_BAN_END_DATE, inBag.get(PARAM_KEY_BAN_END_DATE).toString());
			spin.put(FIRST_NAME, inBag.get(FIRST_NAME).toString());
			spin.put(LAST_NAME, inBag.get(LAST_NAME).toString());
			spin.put(TITLE, inBag.get(TITLE).toString());
			spin.put(FATHER_NAME, inBag.get(FATHER_NAME).toString());
			spin.put(MOTHER_NAME, inBag.get(MOTHER_NAME).toString());
			spin.put(MERNIS, inBag.get(MERNIS).toString());
			spin.put(BIRTH_DATE, inBag.get(BIRTH_DATE).toString());
			spin.put(ORDER_INDEX, 0);
			spin.put(BAN_DESC, inBag.get(BAN_DESC).toString());
			spin.put("VKN_TUZEL", inBag.get("VKN_TUZEL").toString());
			spin.put("VKN_GERCEK", inBag.get("VKN_GERCEK").toString());

			ServiceExecuter.execute(spin);

			makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", true);

			createScreenMessage(outBag, "İşleminiz IY11 İşlem Yasağı ve Satış Kısıtı ekranında onaya düşmüştür.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * İşlem yasağı tipini döndüren AURORA servisi SERVICE_NAME:
	 * 
	 * @param inBag input bilgileri
	 * @return CSBag output bilgileri
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY10AU_GET_EXCHANGE_BAN_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY10AU_GET_EXCHANGE_BAN_TYPE)
 public static CSBag getExchangeBanType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<ExchangeBanType> query = session.createQuery("select ebt from ExchangeBanType ebt where ebt.exchangeBanTypeStat = :exchangeBanTypeStat order by ebt.banTypeCode ");
			query.setParameter("exchangeBanTypeStat", KSPConstants.AKTIF);
			List<ExchangeBanType> list = query.list();
		
			ExchangeBanType exchBanType;
			for (int i = 0; i < list.size(); i++) {
				exchBanType =  list.get(i);
				outBag.put("EXCH_BAN_TYPE_LIST", i, KSPConstants.EBML_COMBO_BOX_KEY, exchBanType.getBanTypeCode());
				outBag.put("EXCH_BAN_TYPE_LIST", i, KSPConstants.EBML_COMBO_BOX_VALUE, exchBanType.getBanDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * GENERAL_PARAMS tablosunda tanımlı kıymet sınıflarını döndüren AURORA servisi SERVICE_NAME: MKK_IY10AU_GET_SEC_CLASS_LIST
	 * 
	 * @param inBag input bilgileri
	 * @return CSBag output bilgileri
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY10AU_GET_SEC_CLASS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY10AU_GET_SEC_CLASS_LIST)
 public static CSBag getSecClassList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String[] secClassList = ExchangeBanUtil.getDefinedSecClassList("EXCH_BAN_SUM_OF_BANNABLE_SEC_CLASS_CODES", "3"); // yasaklanabilecek
																																// kıymet
																																// sınıfları
			StringBuilder secClassBuff = new StringBuilder();

			for (int i = 0; i < secClassList.length; i++) {
				if (i == 0)
					secClassBuff.append(String.valueOf(secClassList[i]));
				else
					secClassBuff.append("," + String.valueOf(secClassList[i]));
			}
			outBag.put("SEC_CLASS_STR", secClassBuff.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Yatırımcı Bilgilerini Döndürür
	 * 
	 * SERVICE_NAME: MKK_IY10_GET_INVESTOR_INFO
	 * 
	 * @param inBag input bilgileri
	 * @return CSBag output bilgileri
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY10_GET_INVESTOR_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY10_GET_INVESTOR_INFO)
 public static CSBag getInvestorInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Iterator<Investor> iterator;
		try {
			String registryNo = inBag.get("REGISTRY_NO").toString();
			String firstName = inBag.get("FIRST_NAME").toString();
			String lastName = inBag.get("LAST_NAME").toString();
			String title = inBag.get("TITLE").toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select investor from Investor as investor");
			queryBuilder.append(" where 1 = 1");
			if (StringUtils.isNotBlank(registryNo))
				queryBuilder.append(" and investor.registryNo =:registryNo");

			if (StringUtils.isNotBlank(firstName))
				queryBuilder.append(" and investor.firstName =:firstName");

			if (StringUtils.isNotBlank(lastName))
				queryBuilder.append(" and investor.lastName =:lastName");

			if (StringUtils.isNotBlank(title))
				queryBuilder.append(" and investor.title =:title");

			Query<Investor> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			if (StringUtils.isNotBlank(registryNo))
				query.setParameter("registryNo", Integer.parseInt(registryNo));

			if (StringUtils.isNotBlank(firstName))
				query.setParameter("firstName", firstName);

			if (StringUtils.isNotBlank(lastName))
				query.setParameter("lastName", lastName);

			if (StringUtils.isNotBlank(title))
				query.setParameter("title", title);

			iterator = query.iterate();
			if (iterator.hasNext()) {
				Investor investor = iterator.next();
				outBag.put("TITLE", investor.getTitle());
				outBag.put("FIRST_NAME", investor.getFirstName());
				outBag.put("LAST_NAME", investor.getLastName());
				outBag.put("TAX_NO", investor.getTaxNo());
				outBag.put("MERNIS", investor.getMernis() != null ? investor.getMernis().toString() : "");
				outBag.put("FATHER_NAME", investor.getFatherName());
				outBag.put("MOTHER_NAME", investor.getMotherName());
				outBag.put("BIRTH_DATE", investor.getBirthDate());
				outBag.put("BIRTH_PLACE", investor.getBirthPlace());
				outBag.put("OLD_TAX_NO", investor.getOldTaxNo());
				outBag.put("IDENTITY_TYPE", investor.getGercekTuzel());
				outBag.put("NATIONALITY", investor.getForeignFlg());
				outBag.put("TAX_DEPT", investor.getTaxDept());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_IYAU_CALL_PROCESS_MESSAGE
	public static final CSBag call_IYAU_PROCESS_MESSAGE(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, inBag.get("PURPOSE").toString());
			outBag.put("MESSAGE_OID", messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}