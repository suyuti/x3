package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.FON_SEC_TYPE_CODES;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_FON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMMISSION_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEFAULT_VALUE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EN_AZ_ISLEM_ADEDI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IVR_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAYDI_IHRAC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMETDURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUM_KODU_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORGANIZATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PIYASA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTERED_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECURITY_DEFINITION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKAS_GRUP_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YASAKLILIK_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE_LIST;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;

public class TM12AU extends AuroraScreenUI {

	/**
	 * <b>Servis adi: </b> MKK_TM12_GET_SEC_TYPE_CODE <br>
	 * <b>Amac: </b>Tanımlı olan tüm kıymet türlerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: SEC_TYPE_CODE - SEC_TYPE_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM12_GET_SEC_TYPE_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM12_GET_SEC_TYPE_CODE)
	public static CSBag getSecTypeCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();
			String[] fonSecTypeCodeList = CacheUtil.getGeneralParamValue(FON_SEC_TYPE_CODES, "").split(",");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select st.secTypeCode, st.secTypeDesc, sc.secClassCode   ");
			queryBuilder.append("  from SecType st, SecClasses sc                         ");
			queryBuilder.append(" where st.secClassCodeOid = sc.objid                     ");
			queryBuilder.append(" and  (sc.secClassCode != : secClassCode                 ");
			queryBuilder.append("       or (st.secTypeCode in (:secTypeCodeList)))        ");
			queryBuilder.append(" order by st.secTypeCode                                 ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_SEC_CLASS_CODE, SECURITY_CLASS_CODE_FON);
			query.setParameterList(QUERY_PARAM_SEC_TYPE_CODE_LIST, fonSecTypeCodeList);

			List<Object[]> secTypeAndClassList = query.list();
			Object[] secTypeAndClass;
			for (int i = 0; i < secTypeAndClassList.size(); i++) {
				secTypeAndClass = secTypeAndClassList.get(i);
				outBag.put("LIST", i, 0, secTypeAndClass[0].toString());
				outBag.put("LIST", i, 1, secTypeAndClass[1].toString());

				outBag.put("LIST2", i, 0, secTypeAndClass[0].toString());
				outBag.put("LIST2", i, 1, secTypeAndClass[2].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b> MKK_GET_PARAM_DEFAULT_VALUES <br>
	 * <b>Amac: </b>Kıymet türüne göre parametrelerin default degerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_PARAM_DEFAULT_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_PARAM_DEFAULT_VALUES)
	public static CSBag getParametersDefaultValues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String secTypeCode = inBag.get(PARAM_KEY_SEC_TYPE_CODE).toString();
			if (StringUtils.isBlank(secTypeCode))
				return outBag;

			String isin                 = inBag.get(PARAM_KEY_ISIN).toString();
			String dueDate              = inBag.get(PARAM_KEY_DUE_DATE).toString();
			String organization         = inBag.get(PARAM_KEY_ORGANIZATION).toString();
			String organizationCodeDesc = inBag.get(PARAM_KEY_KURUM_KODU_ACIKLAMA).toString();
			String organizationTitle    = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_TITLE).toString();
			
			SP defaultValuesSP = SecuritiesUtil.getSecuritiesDefaultValues(secTypeCode, dueDate, organization, organizationTitle, organizationCodeDesc, isin);
			
			// Default Values
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_MIC               , defaultValuesSP.getAsString(PARAM_KEY_MIC));
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_YASAKLILIK_DURUMU , defaultValuesSP.getAsString(PARAM_KEY_YASAKLILIK_DURUMU));
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_KIYMETDURUMU      , defaultValuesSP.getAsString(PARAM_KEY_KIYMETDURUMU));
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_DOVIZKODU         , defaultValuesSP.getAsString(PARAM_KEY_DOVIZKODU));
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_EN_AZ_ISLEM_ADEDI , defaultValuesSP.getAsString(PARAM_KEY_EN_AZ_ISLEM_ADEDI));
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_COMMISSION_STATE  , defaultValuesSP.getAsString(PARAM_KEY_COMMISSION_STATE));
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_TAKAS_GRUP_KODU   , defaultValuesSP.getAsString(PARAM_KEY_TAKAS_GRUP_KODU));
			outBag.put(PARAM_KEY_DEFAULT_VALUE_LIST, 0, PARAM_KEY_PIYASA            , defaultValuesSP.getAsString(PARAM_KEY_PIYASA));

			outBag.put(PARAM_KEY_SECURITY_DEFINITION , defaultValuesSP.getAsString(PARAM_KEY_SECURITY_DEFINITION));
			outBag.put(PARAM_KEY_REGISTERED_VALUE    , defaultValuesSP.getAsString(PARAM_KEY_REGISTERED_VALUE));
			outBag.put(PARAM_KEY_KAYDI_IHRAC         , defaultValuesSP.getAsString(PARAM_KEY_KAYDI_IHRAC));
			outBag.put(PARAM_KEY_ODEME_TURU          , defaultValuesSP.getAsString(PARAM_KEY_ODEME_TURU));
			outBag.put(PARAM_KEY_CFI                 , defaultValuesSP.getAsString(PARAM_KEY_CFI));
			outBag.put(PARAM_KEY_IVR_CODE            , defaultValuesSP.getAsString(PARAM_KEY_IVR_KODU));

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b> MKK_TM12_GENERATE_IVR_CODE <br>
	 * <b>Amac: </b>IVR Code Olusturur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SECURITY_DEFINITION <br>
	 * <b>Output:</b>IVR_CODE <br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM12_GENERATE_IVR_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM12_GENERATE_IVR_CODE)
	public static CSBag generateIVRCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			outBag.put(PARAM_KEY_IVR_CODE, SecuritiesUtil.generateIVRCode(inBag.get(PARAM_KEY_SECURITY_DEFINITION).toString()));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}