
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;

public class RP020 extends AbstractReport {

	/**
	 * Service: MKK_REPORT_RP020
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		// Sorgu ekran icin yapiliyorsa bosuna tum kayitlari getirmesin
		// Zip icin isteniyorsa tuım kayitlari getirmeli.

		boolean sicilli = bagIn.get("SICILLI").toBoolean();
		boolean adrGuncel = bagIn.get("GUNCEL").toBoolean();

		String MBR_TYPE_CODE = bagIn.existsBagKey("MBR_TYPE_CODE") ? bagIn.get("MBR_TYPE_CODE").toString() : "";
		String MBR_ID = bagIn.existsBagKey("MBR_TYPE_CODE") ? bagIn.get("MBR_ID").toString() : "";
		String firstName = bagIn.existsBagKey("FIRST_NAME") ? bagIn.get("FIRST_NAME").toString() : "";
		String lastName = bagIn.existsBagKey("LAST_NAME") ? bagIn.get("LAST_NAME").toString() : "";
		String unvan = bagIn.existsBagKey("UNVANI") ? bagIn.get("UNVANI").toString() : "";
		Integer REGISTRY_NO = bagIn.get("REGISTRY_NO").toInteger();
		String countryCode = bagIn.existsBagKey("COUNTRY_CODE") ? bagIn.get("COUNTRY_CODE").toString() : "";
		String cityCode = bagIn.existsBagKey("CITY_CODE") ? bagIn.get("CITY_CODE").toString() : "";
		String countyCode = bagIn.existsBagKey("COUNTY_CODE") ? bagIn.get("COUNTY_CODE").toString() : "";
		String ward = bagIn.existsBagKey("WARD") ? bagIn.get("WARD").toString() : "";
		String postalCode = bagIn.existsBagKey("POSTAL_CODE") ? bagIn.get("POSTAL_CODE").toString() : "";
		String tel = bagIn.existsBagKey("TEL") ? bagIn.get("TEL").toString() : "";
		String memberUserId = bagIn.existsBagKey("MBR_ID_USER") ? bagIn.get("MBR_ID_USER").toString() : KSPConstants.MKK_CODE;

		String sqlStr = "";
		int index=0;
		if (sicilli) {
			if (adrGuncel) { // güncel seçeneği seçildiğinde
				sqlStr = sqlStr + "SELECT /* RP020 Kimlik Adres Raporu - sicilli */ DISTINCT ";
				sqlStr += "INV.REGISTRY_NO SICIL_NO, ";
				sqlStr += "TRIM(INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE) AD_SOYAD_UNVAN, ";
				// (CASE WHEN (INV.GERCEK_TUZEL = 'R' AND INV.FOREIGN_FLG = 'D') THEN NULL ELSE CNT.COUNTRY_DESC END) ULKE,

				if (StringUtils.equals(memberUserId, KSPConstants.MKK_CODE)) {

					sqlStr += "CNT.COUNTRY_DESC ULKE, ";

					sqlStr += "UPPER(ADRS.ADDRESS1)  ADRES_1, ";
					sqlStr += "UPPER(ADRS.ADDRESS2)  ADRES_2, ";
					sqlStr += "UPPER(ADRS.ADDRESS3)  ADRES_3, ";
					sqlStr += "UPPER(NVL(CTY.CITY_DESC,ADRS.CITY_NAME))  IL, ";
					sqlStr += "COUN.COUNTY_DESC  ILCE, ";
					sqlStr += "DECODE(ADRS.COUNTRY_CODE,'TR',UPPER(ADRS.WARD),UPPER(ADRS.STATE))  MAHALLE, ";
					sqlStr += "UPPER(ADRS.POSTAL_CODE) POSTA_KODU, ";
					// sqlStr += "ADRS.TEL TELEFON, ";
					sqlStr += "UPPER(ADRS.DISTRICT) SEMT, ";

				}
				else {
					// sqlStr += "(CASE WHEN (INV.GERCEK_TUZEL = 'R' AND INV.FOREIGN_FLG = 'D' AND ADRS.UPD_MBR_ID_OID!=MBRS.OBJID ) THEN NULL ELSE CNT.COUNTRY_DESC END ) ULKE, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE CNT.COUNTRY_DESC END) ULKE, ";

					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE  UPPER(ADRS.ADDRESS1) END ) ADRES_1, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE UPPER(ADRS.ADDRESS2) END ) ADRES_2, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE UPPER(ADRS.ADDRESS3) END ) ADRES_3, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE UPPER(NVL(CTY.CITY_DESC,ADRS.CITY_NAME)) END ) IL, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE COUN.COUNTY_DESC END ) ILCE, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE DECODE(ADRS.COUNTRY_CODE,'TR',UPPER(ADRS.WARD),UPPER(ADRS.STATE)) END ) MAHALLE, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE  UPPER(ADRS.POSTAL_CODE) END ) POSTA_KODU, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE UPPER(ADRS.DISTRICT) END ) SEMT, ";
				}
				sqlStr += "DECODE(ADRS.ADDRESS_TYPE , 'E', 'Ev', 'I', 'İş', 'A', 'ADNKS', 'D', 'Diğer' )  ADRES_TURU, ";
				if (!"".equals(MBR_ID)) {

					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE ADRS.EMAIL1 END) EMAIL, ";
					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE ADRS.MOBILE  END) CEP, ";

					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE (select mem.mbr_id from members mem where mem.objid=ADRS.UPD_MBR_ID_OID and mem.record_status='A') END) MEMBER_ID, ";
					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE MSGF.FUNC_DESC END ) MESAJ_FONKSIYON_ADI, ";
				}
				else {
					sqlStr += "ADRS.EMAIL1 EMAIL, ";
					sqlStr += "ADRS.MOBILE CEP, ";
					sqlStr += "(select mem.mbr_id from members mem where mem.objid=ADRS.UPD_MBR_ID_OID and mem.record_status='A') MEMBER_ID, ";
					sqlStr += "MSGF.FUNC_DESC MESAJ_FONKSIYON_ADI, ";
				}
				sqlStr += "to_char(ADRSL.OP_DATE,'DD/MM/YYYY HH24:mi') TARIH,  ADRSL.OP_DATE TARIH2 ";
				sqlStr += "FROM ";
				sqlStr += "ADDRESSES ADRS, ";
				sqlStr += "INVESTORS INV, ";
				sqlStr += "COUNTRIES CNT, ";
				sqlStr += "CITIES CTY, ";
				sqlStr += "COUNTIES COUN, ";
				sqlStr += "ADDRESS_LOGS   ADRSL, ";
				sqlStr += "MESSAGES       MSG, ";
				sqlStr += "MSG_FUNCTIONS  MSGF ";
				if (!"".equals(MBR_ID))
					sqlStr += ", MEMBERS MBRS ";
				if (!"".equals(MBR_TYPE_CODE))
					sqlStr += ", MEMBER_CLASSES MC ";

				sqlStr += "WHERE ";
				sqlStr += "INV.RECORD_STATUS='A' ";
				if (!"".equals(MBR_ID)) {
					sqlStr += "AND MBRS.RECORD_STATUS = 'A' ";
					sqlStr += "AND ADRS.UPD_MBR_ID_OID= MBRS.OBJID ";
				}
				sqlStr += "AND ADRS.RECORD_STATUS = 'A' ";
				if (!"".equals(MBR_TYPE_CODE))
					sqlStr += "AND MC.RECORD_STATUS='A' ";
				if (!"".equals(MBR_ID) && !"".equals(MBR_TYPE_CODE))
					sqlStr += "AND MBRS.MBR_CLASS_CODE_OID = MC.OBJID ";
				sqlStr += "AND CNT.RECORD_STATUS='A' ";
				sqlStr += "AND (CTY.RECORD_STATUS (+)= 'A') ";
				sqlStr += "AND (COUN.RECORD_STATUS (+)= 'A') ";
				sqlStr += "AND ADRS.REGISTRY_NO_OID=INV.OBJID ";
				sqlStr += "AND ADRS.COUNTRY_CODE = CNT.COUNTRY_CODE ";
				sqlStr += "AND ADRS.CITY_ID_OID = CTY.OBJID(+) ";
				sqlStr += "AND ADRS.TOWNSHIP = COUN.COUNTY_CODE(+) ";
				sqlStr += "AND ADRS.ADDRESS_CLASS not in ('W','D') ";
				sqlStr += "AND ADRSL.ENTRY_MSG_ID_OID = MSG.OBJID(+) ";
				sqlStr += "AND MSG.MSG_FUNCTION_OID = MSGF.OBJID(+) ";
				sqlStr += "AND ADRSL.ADDRESS_OID(+) = ADRS.OBJID ";
				sqlStr += "AND case when exists(select 1 from ADDRESS_LOGS where record_status = 'A' and ADDRESS_OID = ADRS.OBJID and ADDRESS_CLASS = ADRS.ADDRESS_CLASS) then ";
				sqlStr += "ADRSL.CREATION_DATE  else  trunc(sysdate) ";
				sqlStr += " end = (select nvl(MAX(CREATION_DATE),trunc(sysdate)) from ADDRESS_LOGS where record_status = 'A' and ADDRESS_OID = ADRS.OBJID and ADDRESS_CLASS = ADRS.ADDRESS_CLASS) ";
				sqlStr += "AND ADRSL.RECORD_STATUS(+) ='A' ";
				sqlStr += "AND MSG.RECORD_STATUS(+) ='A' ";
				sqlStr += "AND MSGF.RECORD_STATUS(+) ='A' ";

			}

			else

			{ // hepsi seçeneği seçildiğinde
				sqlStr = sqlStr + "SELECT /* RP020 Kimlik Adres Raporu - sicilli */ DISTINCT ";
				sqlStr += "INV.REGISTRY_NO SICIL_NO, ";
				sqlStr += "TRIM(INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE) AD_SOYAD_UNVAN, ";
				if (StringUtils.equals(memberUserId, KSPConstants.MKK_CODE)) {
					sqlStr += "CNT.COUNTRY_DESC  ULKE, ";
					sqlStr += "UPPER(ADRS.ADDRESS1) ADRES_1, ";
					sqlStr += "UPPER(ADRS.ADDRESS2) ADRES_2, ";
					sqlStr += "UPPER(ADRS.ADDRESS3) ADRES_3, ";
					sqlStr += "UPPER(NVL(CTY.CITY_DESC,ADRS.CITY_NAME)) IL, ";
					sqlStr += "COUN.COUNTY_DESC  ILCE, ";
					sqlStr += "DECODE(ADRS.COUNTRY_CODE,'TR',UPPER(ADRS.WARD),UPPER(ADRS.STATE)) MAHALLE, ";
					sqlStr += "UPPER(ADRS.POSTAL_CODE) POSTA_KODU, ";
					sqlStr += "UPPER(ADRS.DISTRICT) SEMT, ";
				}
				else {
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE CNT.COUNTRY_DESC END ) ULKE, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE  UPPER(ADRS.ADDRESS1) END ) ADRES_1, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE UPPER(ADRS.ADDRESS2) END ) ADRES_2, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE UPPER(ADRS.ADDRESS3) END ) ADRES_3, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE UPPER(NVL(CTY.CITY_DESC,ADRS.CITY_NAME)) END ) IL, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE COUN.COUNTY_DESC END  ) ILCE, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE DECODE(ADRS.COUNTRY_CODE,'TR',UPPER(ADRS.WARD),UPPER(ADRS.STATE)) END ) MAHALLE, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE  UPPER(ADRS.POSTAL_CODE) END ) POSTA_KODU, ";
					sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE UPPER(ADRS.DISTRICT) END ) SEMT, ";
				}
				sqlStr += "DECODE(ADRS.ADDRESS_TYPE , 'E', 'Ev', 'I', 'İş', 'A', 'ADNKS', 'D', 'Diğer' )  ADRES_TURU, ";
				if (!"".equals(MBR_ID)) {
					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE ADRS.EMAIL1 END) EMAIL, ";
					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE ADRS.MOBILE  END) CEP, ";

					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE (select mem.mbr_id from members mem where mem.objid=ADRS.UPD_MBR_ID_OID and mem.record_status='A') END) MEMBER_ID, ";
					sqlStr += "(CASE WHEN(ADRS.UPD_MBR_ID_OID!=MBRS.OBJID )THEN NULL ELSE MSGF.FUNC_DESC END ) MESAJ_FONKSIYON_ADI, ";
				}
				else {
					sqlStr += "ADRS.EMAIL1 EMAIL, ";
					sqlStr += "ADRS.MOBILE CEP, ";
					sqlStr += "(select mem.mbr_id from members mem where mem.objid=ADRS.UPD_MBR_ID_OID and mem.record_status='A') MEMBER_ID, ";
					sqlStr += "MSGF.FUNC_DESC MESAJ_FONKSIYON_ADI, ";
				}
				sqlStr += "to_char(ADRS.OP_DATE,'DD/MM/YYYY HH24:mi') TARIH, ADRS.OP_DATE TARIH2 ";
				sqlStr += "FROM ";
				sqlStr += "ADDRESS_LOGS ADRS, ";
				sqlStr += "INVESTORS INV, ";
				sqlStr += "COUNTRIES CNT, ";
				sqlStr += "CITIES CTY, ";
				sqlStr += "COUNTIES COUN, ";
				sqlStr += "MESSAGES       MSG, ";
				sqlStr += "MSG_FUNCTIONS  MSGF ";

				if (!"".equals(MBR_ID))
					sqlStr += ", MEMBERS MBRS ";
				if (!"".equals(MBR_TYPE_CODE))
					sqlStr += ", MEMBER_CLASSES MC ";

				sqlStr += "WHERE ";
				sqlStr += "INV.RECORD_STATUS='A' ";
				if (!"".equals(MBR_ID)) {
					sqlStr += "AND MBRS.RECORD_STATUS = 'A' ";
					sqlStr += "AND ADRS.UPD_MBR_ID_OID= MBRS.OBJID ";
				}
				sqlStr += "AND ADRS.RECORD_STATUS = 'A' ";
				if (!"".equals(MBR_TYPE_CODE))
					sqlStr += "AND MC.RECORD_STATUS='A' ";
				if (!"".equals(MBR_ID) && !"".equals(MBR_TYPE_CODE))
					sqlStr += "AND MBRS.MBR_CLASS_CODE_OID = MC.OBJID ";
				sqlStr += "AND CNT.RECORD_STATUS='A' ";
				sqlStr += "AND (CTY.RECORD_STATUS (+)= 'A') ";
				sqlStr += "AND (COUN.RECORD_STATUS (+)= 'A') ";
				sqlStr += "AND ADRS.REGISTRY_NO_OID=INV.OBJID ";
				sqlStr += "AND ADRS.COUNTRY_CODE = CNT.COUNTRY_CODE ";
				sqlStr += "AND ADRS.CITY_ID_OID = CTY.OBJID(+) ";
				sqlStr += "AND ADRS.TOWNSHIP = COUN.COUNTY_CODE(+) ";
				sqlStr += "AND ADRS.ADDRESS_CLASS not in ('W','D') ";
				sqlStr += "AND ADRS.ENTRY_MSG_ID_OID = MSG.OBJID(+) ";
				sqlStr += "AND MSG.MSG_FUNCTION_OID = MSGF.OBJID(+) ";
				sqlStr += "AND MSG.RECORD_STATUS(+)='A' ";
				sqlStr += "AND MSGF.RECORD_STATUS(+)='A' ";

			}

		}
		else {// sicilsiz

			String sqlHintSicilsiz = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP020_SICILSIZ_HINT", "").getKeyValue();
			sqlStr = sqlStr + "SELECT /* RP020 Kimlik Adres Raporu - sicilsiz */ " + sqlHintSicilsiz + " DISTINCT ";
			sqlStr += "INV.REGISTRY_NO SICIL_NO, ";
			sqlStr += "TRIM(INV.FIRST_NAME||' '||INV.LAST_NAME||' '||INV.TITLE) AD_SOYAD_UNVAN, ";

			if (StringUtils.equals(memberUserId, KSPConstants.MKK_CODE)) {
				sqlStr += "CNT.COUNTRY_DESC ULKE, ";

				sqlStr += "UPPER(ADRS.ADDRESS1) ADRES_1, ";
				sqlStr += "UPPER(ADRS.ADDRESS2) ADRES_2, ";
				sqlStr += "UPPER(ADRS.ADDRESS3) ADRES_3, ";
				sqlStr += "UPPER(NVL(CTY.CITY_DESC,ADRS.CITY_NAME))  IL, ";
				sqlStr += "COUN.COUNTY_DESC ILCE, ";
				sqlStr += "DECODE(ADRS.COUNTRY_CODE,'TR',UPPER(ADRS.WARD),UPPER(ADRS.STATE)) MAHALLE, ";
				sqlStr += "UPPER(ADRS.POSTAL_CODE) POSTA_KODU, ";
				sqlStr += "UPPER(ADRS.DISTRICT) SEMT, ";
			}
			else {
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE CNT.COUNTRY_DESC END ) ULKE, ";

				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE  UPPER(ADRS.ADDRESS1) END ) ADRES_1, ";
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE UPPER(ADRS.ADDRESS2) END ) ADRES_2, ";
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE UPPER(ADRS.ADDRESS3) END ) ADRES_3, ";
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE UPPER(NVL(CTY.CITY_DESC,ADRS.CITY_NAME)) END ) IL, ";
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE COUN.COUNTY_DESC END  ) ILCE, ";
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE DECODE(ADRS.COUNTRY_CODE,'TR',UPPER(ADRS.WARD),UPPER(ADRS.STATE)) END ) MAHALLE, ";
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A'  ) THEN NULL ELSE  UPPER(ADRS.POSTAL_CODE) END ) POSTA_KODU, ";
				sqlStr += "(CASE WHEN (ADRS.ADDRESS_TYPE= 'A' ) THEN NULL ELSE UPPER(ADRS.DISTRICT) END ) SEMT, ";
			}
			sqlStr += "DECODE(ADRS.ADDRESS_TYPE , 'E', 'Ev', 'I', 'İş', 'A', 'ADNKS', 'D', 'Diğer' )  ADRES_TURU, ";

			sqlStr += " ADRS.EMAIL1 EMAIL, ";
			sqlStr += " ADRS.MOBILE CEP, ";

			sqlStr += "to_char(ADRS.LAST_CHANGE_DATE,'DD/MM/YYYY HH24:mi') TARIH, ADRS.LAST_CHANGE_DATE TARIH2, ";
			sqlStr += "MBRS.MBR_ID as MEMBER_ID, ";
			sqlStr += "MSGF.FUNC_DESC MESAJ_FONKSIYON_ADI ";
			sqlStr += "FROM ";
			sqlStr += "TEMP_ADDRESSES ADRS, ";
			sqlStr += "TEMP_ACCS_IN_MBRS AIM, ";
			sqlStr += "MEMBERS MBRS, ";
			sqlStr += "TEMP_INVESTORS INV, ";
			sqlStr += "MEMBER_CLASSES MC, ";
			sqlStr += "COUNTRIES CNT, ";
			sqlStr += "CITIES CTY, ";
			sqlStr += "COUNTIES COUN, ";
			sqlStr += "MESSAGES       MSG, ";
			sqlStr += "MSG_FUNCTIONS  MSGF ";

			sqlStr += "WHERE ";
			sqlStr += "MBRS.RECORD_STATUS = 'A' ";
			if (adrGuncel)
				sqlStr += "AND ADRS.RECORD_STATUS = 'A' ";
			sqlStr += "AND MC.RECORD_STATUS='A' ";
			sqlStr += "AND CNT.RECORD_STATUS='A' ";
			sqlStr += "AND (CTY.RECORD_STATUS (+)='A') ";
			sqlStr += "AND (COUN.RECORD_STATUS (+)='A') ";
			sqlStr += "AND AIM.RECORD_STATUS='A' ";
			sqlStr += "AND AIM.MBR_ID=MBRS.MBR_ID ";
			sqlStr += "AND ADRS.TEMP_INVESTOR_OID=INV.OBJID ";
			sqlStr += "AND INV.TEMP_ACC_ID_OID=AIM.OBJID ";
			sqlStr += "AND MBRS.MBR_CLASS_CODE_OID = MC.OBJID ";
			sqlStr += "AND ADRS.COUNTRY_CODE = CNT.COUNTRY_CODE ";
			sqlStr += "AND ADRS.CITY_ID_OID = CTY.OBJID(+) ";
			sqlStr += "AND ADRS.TOWNSHIP = COUN.COUNTY_CODE(+) ";
			sqlStr += "AND ADRS.ADDRESS_CLASS not in ('W','D') ";
			sqlStr += "AND ADRS.ENTRY_MSG_ID_OID = MSG.OBJID ";
			sqlStr += "AND MSG.MSG_FUNCTION_OID = MSGF.OBJID ";
			sqlStr += "AND MSG.RECORD_STATUS='A' ";
			sqlStr += "AND MSGF.RECORD_STATUS='A' ";

		}

		// ÜYE_TÜRÜ
		if (!MBR_TYPE_CODE.equals("")) {
			sqlStr = sqlStr + " AND MC.MBR_CLASS_CODE= ? ";
			spOut.put("PARAMS", index++, "-1", MBR_TYPE_CODE);

		}

		// ÜYE
		if (!MBR_ID.equals("")) {
			sqlStr = sqlStr + " AND MBRS.MBR_ID= ? ";
			spOut.put("PARAMS", index++, "-1", MBR_ID );

		}

		// FIRST_NAME
		if (!firstName.equals("")) {
			sqlStr += " AND INV.FIRST_NAME= ? ";
			spOut.put("PARAMS", index++, "-1", firstName);

		}

		// LAST_NAME
		if (!lastName.equals("")) {
			sqlStr += " AND INV.LAST_NAME= ? ";
			spOut.put("PARAMS", index++, "-1", lastName);

		}

		// UNVAN
		if (!unvan.equals("")) {
			sqlStr += " AND INV.TITLE LIKE ? ";
			spOut.put("PARAMS", index++, "-1", unvan + "%");

		}

		// YATIRIMCI_SİCİL_NO
		if (REGISTRY_NO > 0) {
			sqlStr += " AND INV.REGISTRY_NO= ? ";
			spOut.put("PARAMS", index++, "-1", REGISTRY_NO );

		}

		// COUNTRY_CODE
		if (!countryCode.equals("")) {
			sqlStr += " AND CNT.COUNTRY_CODE= ? ";
			spOut.put("PARAMS", index++, "-1", countryCode);

		}

		// CITY_CODE
		if (!cityCode.equals("")) {
			sqlStr += " AND (CTY.CITY_CODE= ? ) ";
			spOut.put("PARAMS", index++, "-1", cityCode);

		}

		// COUNTY_CODE
		if (!countyCode.equals("")) {
			sqlStr += " AND (COUN.COUNTY_CODE = ?) ";
			spOut.put("PARAMS", index++, "-1", countyCode );

		}

		// WARD
		if (!ward.equals("")) {
			sqlStr += " AND ADRS.WARD LIKE ? ";
			spOut.put("PARAMS", index++, "-1", "%" + ward + "%");

		}

		// POSTAL_CODE
		if (!postalCode.equals("")) {
			sqlStr += " AND ADRS.POSTAL_CODE LIKE ? ";
			spOut.put("PARAMS", index++, "-1", "%" + postalCode + "%");

		}

		// TEL
		if (!tel.equals("")) {
			sqlStr += " AND ADRS.TEL LIKE ? ";
			spOut.put("PARAMS", index++, "-1", "%" + tel + "%");

		}
		
		if(adrGuncel)
			sqlStr += " ORDER BY AD_SOYAD_UNVAN, TARIH2 DESC ";
		else
			sqlStr += " ORDER BY TARIH2 DESC ";

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}
}
