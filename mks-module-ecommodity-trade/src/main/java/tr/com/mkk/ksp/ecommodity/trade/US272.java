package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISTIRAK_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYRUK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIMLIK_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILCE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IL_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ULKE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TELEFON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOGUM_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DERIVATIVE_TVP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.MBR_CODES_FOR_INVESTORINFOS;
import java.util.Arrays;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

@Component(name = MksComponent.EcommodityTrade)
public class US272 implements KSPConstants {

	/**
	 * Turib Yatırımcı Bilgileri Sorgulama
	 * 
	 * @author skilic
	 * @since 05-02-2024 DD-MM-YYYY
	 * @return spOut
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TURIB_MBR_CODES_FOR_INVESTORINFOS)
	public SP getInvestorInfos(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			// From incoming SP
			String memberCode = spIn.getAsString(PARAM_KEY_MEMBER_CODE);
			String mbrAccNo = spIn.getAsString(PARAM_KEY_ACCOUNT_NUMBER);

			String senderMember = spIn.getAsStringNotFound(PARAM_KEY_SENDER_MEMBER);
			String mbrCodesFromGp = CacheUtil.getGeneralParamByKeyCode(MBR_CODES_FOR_INVESTORINFOS, "").getKeyValue();
			boolean derivativeTvpFlag = (spIn.existsKey(PARAM_KEY_DERIVATIVE_TVP) && spIn.getAsString(PARAM_KEY_DERIVATIVE_TVP).equals("Y")) ? true : false;
			String derivativeTvpCodes = derivativeTvpFlag ? getParam() : "''";
			List<String> memberList = Arrays.asList(mbrCodesFromGp.trim().split(","));

			if (!memberList.contains(senderMember)) {
				throw new KSPException(ErrorConstants.Y350_errorCode, "Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("SELECT M.MBR_ID AS UYE, ");
			queryBuilder.append("       AIM.MBR_ACC_NO AS HESAP_NO, ");
			queryBuilder.append("       I.REGISTRY_NO  AS SICIL_NO, ");
			queryBuilder.append("       I.FIRST_NAME  AS AD, ");
			queryBuilder.append("       I.LAST_NAME  AS SOYAD, ");
			queryBuilder.append("       I.TITLE  AS UNVAN, ");
			queryBuilder.append("       AI.PARTNER_PCT AS ISTIRAK_ORANI, ");
			queryBuilder.append("       I.MERNIS AS TCKN, ");
			queryBuilder.append("       I.TAX_NO AS VKN, ");
			queryBuilder.append("       DECODE (I.FOREIGN_FLG, 'D', 'Yerli', 'R', 'Yabancı') AS UYRUK, ");
			queryBuilder.append("       DECODE (I.GERCEK_TUZEL, 'R', 'Gerçek', 'L', 'Tüzel', 'F', 'Fon', 'T', 'Yatırım Ortaklığı', 'O', 'Diğer') AS KIMLIK_TIPI, ");
			queryBuilder.append("       A.ADDRESS1 AS ADRES1, ");
			queryBuilder.append("       A.ADDRESS2 AS ADRES2, ");
			queryBuilder.append("       A.ADDRESS3 AS ADRES3, ");
			queryBuilder.append("       A.WARD AS BOLGE, ");
			queryBuilder.append("       A.DISTRICT AS ILCE, ");
			queryBuilder.append("       A.POSTAL_CODE AS POSTA_KODU, ");
			queryBuilder.append("       C.COUNTY_CODE AS ILCE_KODU, ");
			queryBuilder.append("       CI.CITY_CODE AS IL_KODU , ");
			queryBuilder.append("       CR.COUNTRY_CODE AS ULKE_KODU, ");
			queryBuilder.append("       A.MOBILE AS TELEFON, ");
			queryBuilder.append("       TO_CHAR (I.BIRTH_DATE,'DD/MM/YYYY') AS DOGUM_TARIHI ");
			queryBuilder.append("  FROM ACCS_IN_MBRS AIM, ");
			queryBuilder.append("       MEMBERS M, ");
			queryBuilder.append("       ACCOUNT_IDENTITIES AI, ");
			queryBuilder.append("       INVESTORS I, ");
			queryBuilder.append("       ADDRESSES A, ");
			queryBuilder.append("       COUNTIES C, ");
			queryBuilder.append("       CITIES CI, ");
			queryBuilder.append("       COUNTRIES CR ");
			queryBuilder.append(" WHERE AIM.MBR_ID_OID  = M.OBJID  ");
			queryBuilder.append("   AND AIM.CSD_ACC_ID_OID  = AI.CSD_ACC_ID_OID  ");
			queryBuilder.append("   AND AI.REGISTRY_NO_OID = I.OBJID ");
			queryBuilder.append("   AND A.REGISTRY_NO_OID = I.OBJID  ");
			queryBuilder.append("   AND A.CITY_ID_OID = CI.OBJID (+) ");
			queryBuilder.append("   AND A.TOWNSHIP    = C.COUNTY_CODE  (+) ");
			queryBuilder.append("   AND A.COUNTRY_CODE = CR.COUNTRY_CODE (+)  ");
			queryBuilder.append("   AND A.ADDRESS_CLASS = 'I' ");
			queryBuilder.append("   AND M.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND AIM.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND AI.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND I.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND A.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND C.RECORD_STATUS  (+) = 'A' ");
			queryBuilder.append("   AND CR.RECORD_STATUS (+) = 'A' ");
			queryBuilder.append("   AND CI.RECORD_STATUS (+) = 'A' ");
			
			if(derivativeTvpFlag) {
				queryBuilder.append("       AND M.MBR_ID = :memberCode ");
				queryBuilder.append("       AND AIM.MBR_ACC_NO = :mbrAccNo ");
			}
			
			queryBuilder.append("   AND I.OBJID  IN  (  ");
			queryBuilder.append("SELECT I.OBJID  ");
			queryBuilder.append("  FROM ACCS_IN_MBRS AIM, ");
			queryBuilder.append("       MEMBERS M, ");
			queryBuilder.append("       ACCOUNT_IDENTITIES AI, ");
			
			if(derivativeTvpFlag) {
				queryBuilder.append("       ACCOUNTS A2, ");
			}
			
			queryBuilder.append("       INVESTORS I ");
			queryBuilder.append(" WHERE AIM.MBR_ID_OID  = M.OBJID  ");
			queryBuilder.append("       AND AIM.CSD_ACC_ID_OID  = AI.CSD_ACC_ID_OID  ");
			queryBuilder.append("       AND AI.REGISTRY_NO_OID = I.OBJID  ");
			queryBuilder.append("       AND M.RECORD_STATUS = 'A' ");
			queryBuilder.append("       AND AIM.RECORD_STATUS = 'A' ");
			queryBuilder.append("       AND AI.RECORD_STATUS = 'A' ");
			queryBuilder.append("       AND I.RECORD_STATUS = 'A' ");
			queryBuilder.append("       AND M.MBR_ID = :memberCode ");
			queryBuilder.append("       AND AIM.MBR_ACC_NO = :mbrAccNo ");
			
			if(derivativeTvpFlag) {
				
				queryBuilder.append("       AND AIM.CSD_ACC_ID_OID = A2.OBJID ");
				queryBuilder.append("       AND A2.RECORD_STATUS = 'A' ");
				queryBuilder.append("       AND A2.VOB IN (");
				queryBuilder.append(derivativeTvpCodes);
				queryBuilder.append(")) ");
				
			} else {
				queryBuilder.append("      ) AND EXISTS ( ");
				queryBuilder.append(" SELECT 1 ");
				queryBuilder.append("  FROM BALANCES B, ");
				queryBuilder.append("       ISINS_MICS IM, ");
				queryBuilder.append("       ISINS ISIN, ");
				queryBuilder.append("       SEC_TYPES ST, ");
				queryBuilder.append("       SEC_CLASSES SC ");
				queryBuilder.append(" WHERE B.IS_LAST = 'E' ");
				queryBuilder.append("   AND B.BALANCE > 0 ");
				queryBuilder.append("   AND B.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
				queryBuilder.append("   AND B.ISIN_MIC_OID = IM.OBJID ");
				queryBuilder.append("   AND ISIN.OBJID = IM.ISIN_OID ");
				queryBuilder.append("   AND ISIN.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
				queryBuilder.append("   AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
				queryBuilder.append("   AND SC.SEC_CLASS_CODE = 'EUS' ");
				queryBuilder.append("   AND B.RECORD_STATUS = 'A' ");
				queryBuilder.append("   AND IM.RECORD_STATUS = 'A' ");
				queryBuilder.append("   AND ISIN.RECORD_STATUS = 'A' ");
				queryBuilder.append("   AND ST.RECORD_STATUS = 'A' ");
				queryBuilder.append("   AND SC.RECORD_STATUS = 'A') ");
			}
			
			queryBuilder.append("ORDER BY  MBR_ID, MBR_ACC_NO ");

			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MEMBER_CODE, memberCode);
			query.setParameter(QUERY_PARAM_MBR_ACC_NO, mbrAccNo);

			List<Object[]> objectList = query.list();

			if (objectList.isEmpty())
				throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");

			Object[] object;
			for (int i = 0; i < objectList.size(); i++) {
				object = objectList.get(i);
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_UYE, Tools.defaultEmptyIfNull(object[0]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_HESAP_NO, Tools.defaultEmptyIfNull(object[1]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_SICIL_NO, Tools.defaultEmptyIfNull(object[2]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_AD, Tools.defaultEmptyIfNull(object[3]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_SOYAD, Tools.defaultEmptyIfNull(object[4]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_UNVAN, Tools.defaultEmptyIfNull(object[5]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ISTIRAK_ORANI, Tools.defaultEmptyIfNull(object[6]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_TCKN, Tools.defaultEmptyIfNull(object[7]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_VKN, Tools.defaultEmptyIfNull(object[8]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_UYRUK, Tools.defaultEmptyIfNull(object[9]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_KIMLIK_TIPI, Tools.defaultEmptyIfNull(object[10]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ADRES1, Tools.defaultEmptyIfNull(object[11]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ADRES2, Tools.defaultEmptyIfNull(object[12]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ADRES3, Tools.defaultEmptyIfNull(object[13]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_BOLGE, Tools.defaultEmptyIfNull(object[14]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ILCE, Tools.defaultEmptyIfNull(object[15]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_POSTA_KODU, Tools.defaultEmptyIfNull(object[16]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ILCE_KODU, Tools.defaultEmptyIfNull(object[17]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_IL_KODU, Tools.defaultEmptyIfNull(object[18]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ULKE_KODU, Tools.defaultEmptyIfNull(object[19]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_TELEFON, Tools.defaultEmptyIfNull(object[20]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_DOGUM_TARIHI, Tools.defaultEmptyIfNull(object[21]));
			}
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private String getParam() throws KSPException {

		StringBuilder param = new StringBuilder();
		try {
			String vobList = CacheUtil.getGeneralParamByKeyCode("VOB_INVSBL_LIST_INVINFO", "R,V,M,L,G,F,A")
					.getKeyValue();

			for (String block : vobList.split(",")) {
				param.append("'" + block + "',");
			}
			if (param.length() > 0 && param.charAt(param.length() - 1) == ',') {
				param.deleteCharAt(param.length() - 1);
			}

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return param.toString();
	}
}