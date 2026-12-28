package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.enums.Services;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSubCapacity;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Ecommodity)
public class US93 extends TuribServiceParamConstants implements KSPConstants, USConstants, ErrorConstants {
	
	@MksService(serviceName = MksServiceEnum.US93_PREPARE_WAREHOUSE_BRANCH_INFO)
	public SP prepareMemberDetailCSV(SP spIn) throws KSPException {
		try {
			String fileName  = Services.GET_WARE_HOUSE_DETAILS.getFilePrefix() + "_" + new MKKDateTime(true).toDateString() + KSPConstants.FILE_EXTENSION_XML;
			SP serviceResult = getWarehouseBranchInfo("", "", "");
			String xmlResult = serviceResult.convert2ServiceXml(SERVICE_PARAM_WAREHOUSE_INFO_LIST, "", true);
			
			FileUtil.writeTextToFile(fileName, xmlResult, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}	
		return new SP();
	}	
	
	
	@SuppressWarnings("unchecked")
	public static SP getWarehouseBranchInfo(String memberCode, String mrbTypeCode, String licenceNumber) throws KSPException {
		SP outSP = new SP();
		try {
			StringBuilder queryLicensedWarehouse = new StringBuilder();
			StringBuilder queryYs = new StringBuilder();
			StringBuilder queryUpak = new StringBuilder();
			StringBuilder queryBuilder = new StringBuilder();

			// For shotcut
			if(StringUtils.isNotBlank(memberCode)) {
				Member mbr = new MemberModel().findByMbrId(memberCode);
				if(mbr != null && StringUtils.isEmpty(mrbTypeCode))
					mrbTypeCode = mbr.getMemberType().getMbrTypeCode();
			}

			queryLicensedWarehouse.append("SELECT M.MBR_ID UYE_KODU, ");
			queryLicensedWarehouse.append("       M.TITLE UYE_UNVAN, ");
			queryLicensedWarehouse.append("       MT.MBR_TYPE_CODE UYE_TIPI, ");
			queryLicensedWarehouse.append("       MS.MBR_STATUS_CODE UYE_DURUMU, ");
			queryLicensedWarehouse.append("       TO_CHAR(ELD.LICENCE_START_DATE,'yyyyMMdd') LISANS_BASLANGIC_DURUMU, ");
			queryLicensedWarehouse.append("       TO_CHAR(ELD.LICENCE_END_DATE,'yyyyMMdd') LISANS_BITIS_TARIHI, ");
			queryLicensedWarehouse.append("       ELD.SEC_TYPE_CODES LISANS_KIYMET_TIPI, ");
			queryLicensedWarehouse.append("       ELD.WAREHOUSE_CAPACITY TOPLA_KAPASITE, ");
			queryLicensedWarehouse.append("       ELD.LICENCE_NUMBER LISANS_NO, ");
			queryLicensedWarehouse.append("       EB.BRANCH_CODE SUBE_KODU, ");
			queryLicensedWarehouse.append("       EB.MINISTRY_BRANCH_CODE BAKANLIK_SUBE_KODU, ");
			queryLicensedWarehouse.append("       EB.BRANCH_NAME SUBE_UNVAN, ");
			queryLicensedWarehouse.append("       CASE EB.BRANCH_OP_STAT WHEN 'A' THEN 'A' WHEN 'P' THEN 'P' ELSE 'S' END AS  SUBE_DURUMU, ");
			queryLicensedWarehouse.append("       M2.MBR_ID SUBE_SINIFLANDIRICI, ");
			queryLicensedWarehouse.append("       (SELECT CI.CITY_CODE  FROM COUNTIES C, CITIES CI WHERE C.OBJID= EB.BRANCH_COUNTY_CODE_OID AND CI.OBJID = C.CITY_CODE_OID AND C.RECORD_STATUS= 'A' AND CI.RECORD_STATUS= 'A') IL_KODU, ");
			queryLicensedWarehouse.append("       (SELECT C.COUNTY_CODE FROM COUNTIES C WHERE C.OBJID= EB.BRANCH_COUNTY_CODE_OID AND C.RECORD_STATUS= 'A') ILCE_KODU,  ");		
			queryLicensedWarehouse.append("       EB.EMAIL EMAIL, ");
			queryLicensedWarehouse.append("       EB.BRANCH_TELNO TELEFON, ");
			queryLicensedWarehouse.append("       EB.OBJID BRANCH_OID, ");
			queryLicensedWarehouse.append("       (SELECT LISTAGG(DISTINCT MU.MBR_USERCODE, ',' on overflow truncate) WITHIN GROUP (ORDER BY MU.MBR_USERCODE) FROM EC_BRANCH_USER_AUTH EBUA, MBR_USERS MU, MBR_USER_TYPES MUT ");
			queryLicensedWarehouse.append("         WHERE MU.OBJID = EBUA.MBR_USER_OID AND MU.RECORD_STATUS = 'A' AND EBUA.OP_STAT = 'ON' AND EBUA.RECORD_STATUS = 'A' AND EBUA.BRANCH_OID = EB.OBJID ");
			queryLicensedWarehouse.append("           AND MUT.OBJID = MU.MBR_USER_TYPE AND MUT.USER_MBR_TYPE <> '1'), ");
			queryLicensedWarehouse.append("       EB.BRANCH_ADDRESS BRANCH_ADDRESS, ");
			queryLicensedWarehouse.append("       A.TEL  UYE_PHONE, ");
			queryLicensedWarehouse.append("       A.EMAIL1 UYE_EMAIL, ");	
			queryLicensedWarehouse.append("       CI.CITY_CODE UYE_IL, ");
			queryLicensedWarehouse.append("       A.TOWNSHIP  UYE_ILCE, ");
			queryLicensedWarehouse.append("       A.ADDRESS1 ||' '|| A.ADDRESS2 ||' '|| A.ADDRESS3 UYE_ADRES, ");
			queryLicensedWarehouse.append("       M2.TITLE SUBE_SINIFLANDIRICI_UNVAN, ");
			queryLicensedWarehouse.append("       EB.TVS_CODE TVS_CODE, ");
			queryLicensedWarehouse.append("       EB.CAPACITY CAPACITY,");
			queryLicensedWarehouse.append("       (SELECT");
			queryLicensedWarehouse.append("          LISTAGG(MAC.EMAIL, ';' on overflow truncate)");
			queryLicensedWarehouse.append("        FROM");
			queryLicensedWarehouse.append("          MBR_AUTH_CONTACTS MAC");
			queryLicensedWarehouse.append("        WHERE");
			queryLicensedWarehouse.append("          MAC.MBR_ID_OID = M.OBJID");
			queryLicensedWarehouse.append("          AND MAC.OP_STAT = 'ON'");
			queryLicensedWarehouse.append("          AND MAC.COMMUNICATION_TYPE IN ('TY', 'IY')");
			queryLicensedWarehouse.append("          AND MAC.RECORD_STATUS = 'A')");
			queryLicensedWarehouse.append("  FROM MEMBERS M, ");
			queryLicensedWarehouse.append("       EC_LDWH_DETAILS ELD, ");
			queryLicensedWarehouse.append("       EC_BRANCHES EB, ");
			queryLicensedWarehouse.append("       MEMBER_TYPES MT, ");
			queryLicensedWarehouse.append("       MEMBER_STATUSES MS, ");
			queryLicensedWarehouse.append("       MEMBERS M2, ");
			queryLicensedWarehouse.append("       CITIES CI, ");
			queryLicensedWarehouse.append("       ADDRESSES A ");
			queryLicensedWarehouse.append(" WHERE M.OBJID = ELD.MBR_ID_OID ");
			queryLicensedWarehouse.append("   AND EB.MBR_ID_OID = M.OBJID ");
			queryLicensedWarehouse.append("   AND M.MBR_TYPE_CODE_OID = MT.OBJID ");
			queryLicensedWarehouse.append("   AND MS.OBJID = M.MBR_STATUS_CODE_OID ");
			queryLicensedWarehouse.append("   AND EB.AUTH_MBR_ID_OID = M2.OBJID(+) ");
			queryLicensedWarehouse.append("   AND A.MBR_ID_OID = M.OBJID ");
			queryLicensedWarehouse.append("   AND CI.OBJID  = A.CITY_ID_OID ");
			queryLicensedWarehouse.append("   AND CI.RECORD_STATUS = 'A' ");
			queryLicensedWarehouse.append("   AND M2.RECORD_STATUS(+) = 'A' ");
			queryLicensedWarehouse.append("   AND M.RECORD_STATUS = 'A' ");
			queryLicensedWarehouse.append("   AND ELD.RECORD_STATUS = 'A' ");
			queryLicensedWarehouse.append("   AND EB.RECORD_STATUS = 'A' ");
			queryLicensedWarehouse.append("   AND MT.RECORD_STATUS = 'A' ");
			queryLicensedWarehouse.append("   AND MS.RECORD_STATUS = 'A' ");
			queryLicensedWarehouse.append("   AND A.RECORD_STATUS ='A' ");
			queryLicensedWarehouse.append("   AND ELD.OP_STAT = 'ON' ");
			queryLicensedWarehouse.append("   AND MT.MBR_TYPE_CODE = '" + KSPConstants.LISANSLI_DEPO_ISLETMESI + "'");
			if(StringUtils.isNotBlank(memberCode))
				queryLicensedWarehouse.append(" AND M.MBR_ID = :memberCode ");
			if(StringUtils.isNotBlank(licenceNumber))
				queryLicensedWarehouse.append(" AND ELD.LICENCE_NUMBER = :licenceNumber ");


			queryYs.append("SELECT M.MBR_ID UYE_KODU, ");
			queryYs.append("       M.TITLE UYE_UNVAN, ");
			queryYs.append("       MT.MBR_TYPE_CODE UYE_TIPI, ");
			queryYs.append("       MS.MBR_STATUS_CODE UYE_DURUMU, ");
			queryYs.append("       TO_CHAR(ELD.LICENCE_START_DATE, 'yyyyMMdd') LISANS_BASLANGIC_DURUMU, ");
			queryYs.append("       TO_CHAR(ELD.LICENCE_END_DATE, 'yyyyMMdd') LISANS_BITIS_TARIHI, ");
			queryYs.append("       NULL LISANS_KIYMET_TIPI, ");
			queryYs.append("       NULL TOPLA_KAPASITE, ");
			queryYs.append("       NULL LISANS_NO, ");
			queryYs.append("       NULL SUBE_KODU, ");
			queryYs.append("       NULL BAKANLIK_SUBE_KODU, ");
			queryYs.append("       NULL SUBE_UNVAN, ");
			queryYs.append("       NULL SUBE_DURUMU, ");
			queryYs.append("       NULL SUBE_SINIFLANDIRICI, ");
			queryYs.append("       NULL IL_KODU, ");
			queryYs.append("       NULL ILCE_KODU, ");
			queryYs.append("       NULL EMAIL, ");
			queryYs.append("       NULL TELEFON, ");
			queryYs.append("       NULL BRANCH_OID, ");
			queryYs.append("       NULL , ");
			queryYs.append("       NULL BRANCH_ADDRESS, ");
			queryYs.append("       A.TEL  UYE_PHONE, ");
			queryYs.append("       A.EMAIL1 UYE_EMAIL, ");	
			queryYs.append("       CI.CITY_CODE UYE_IL, ");
			queryYs.append("       A.TOWNSHIP  UYE_ILCE, ");
			queryYs.append("       A.ADDRESS1 ||' '|| A.ADDRESS2 ||' '|| A.ADDRESS3   UYE_ADRES, ");
			queryYs.append("       NULL SUBE_SINIFLANDIRICI_UNVAN, ");
			queryYs.append("       NULL TVS_CODE, ");
			queryYs.append("       NULL CAPACITY,");
			queryYs.append("       (SELECT");
			queryYs.append("          LISTAGG(MAC.EMAIL, ';' on overflow truncate)");
			queryYs.append("        FROM");
			queryYs.append("          MBR_AUTH_CONTACTS MAC");
			queryYs.append("        WHERE");
			queryYs.append("          MAC.MBR_ID_OID = M.OBJID");
			queryYs.append("          AND MAC.OP_STAT = 'ON'");
			queryYs.append("          AND MAC.COMMUNICATION_TYPE IN ('TY', 'IY')");
			queryYs.append("          AND MAC.RECORD_STATUS = 'A')");
			queryYs.append("  FROM MEMBERS M, ");
			queryYs.append("       MEMBER_TYPES MT, ");
			queryYs.append("       EC_LDWH_DETAILS ELD, ");
			queryYs.append("       MEMBER_STATUSES MS, ");
			queryYs.append("       CITIES CI, ");
			queryYs.append("       ADDRESSES A ");
			queryYs.append(" WHERE M.MBR_TYPE_CODE_OID = MT.OBJID ");
			queryYs.append("   AND M.OBJID = ELD.MBR_ID_OID ");
			queryYs.append("   AND MS.OBJID = M.MBR_STATUS_CODE_OID ");
			queryYs.append("   AND A.MBR_ID_OID = M.OBJID ");
			queryYs.append("   AND CI.OBJID  = A.CITY_ID_OID ");
			queryYs.append("   AND CI.RECORD_STATUS = 'A' ");
			queryYs.append("   AND M.RECORD_STATUS = 'A' ");
			queryYs.append("   AND MT.RECORD_STATUS = 'A' ");
			queryYs.append("   AND MS.RECORD_STATUS = 'A' ");
			queryYs.append("   AND ELD.RECORD_STATUS = 'A' ");
			queryYs.append("   AND A.RECORD_STATUS ='A' ");
			queryYs.append("   AND ELD.OP_STAT = 'ON' ");
			queryYs.append("   AND MT.MBR_TYPE_CODE = '" + KSPConstants.YETKILI_SINFLANDIRICI + "'");
			if(StringUtils.isNotBlank(memberCode))
				queryYs.append(" AND M.MBR_ID = :memberCode ");


			queryUpak.append("SELECT M.MBR_ID UYE_KODU, ");
			queryUpak.append("       M.TITLE UYE_UNVAN, ");
			queryUpak.append("       MT.MBR_TYPE_CODE UYE_TIPI, ");
			queryUpak.append("       MS.MBR_STATUS_CODE UYE_DURUMU, ");
			queryUpak.append("       NULL LISANS_BASLANGIC_DURUMU, ");
			queryUpak.append("       NULL LISANS_BITIS_TARIHI, ");
			queryUpak.append("       NULL LISANS_KIYMET_TIPI, ");
			queryUpak.append("       NULL TOPLA_KAPASITE, ");
			queryUpak.append("       NULL LISANS_NO, ");
			queryUpak.append("       NULL SUBE_KODU, ");
			queryUpak.append("       NULL BAKANLIK_SUBE_KODU, ");
			queryUpak.append("       NULL SUBE_UNVAN, ");
			queryUpak.append("       NULL SUBE_DURUMU, ");
			queryUpak.append("       NULL SUBE_SINIFLANDIRICI, ");
			queryUpak.append("       NULL IL_KODU, ");
			queryUpak.append("       NULL ILCE_KODU, ");
			queryUpak.append("       NULL EMAIL, ");
			queryUpak.append("       NULL TELEFON, ");
			queryUpak.append("       NULL BRANCH_OID, ");
			queryUpak.append("       NULL , ");
			queryUpak.append("       NULL BRANCH_ADDRESS, ");
			queryUpak.append("       A.TEL  UYE_PHONE, ");
			queryUpak.append("       A.EMAIL1 UYE_EMAIL, ");	
			queryUpak.append("       CI.CITY_CODE UYE_IL, ");
			queryUpak.append("       A.TOWNSHIP  UYE_ILCE, ");
			queryUpak.append("       A.ADDRESS1 ||' '|| A.ADDRESS2 ||' '|| A.ADDRESS3 AS UYE_ADRES, ");
			queryUpak.append("       NULL SUBE_SINIFLANDIRICI_UNVAN, ");
			queryUpak.append("       NULL TVS_CODE, ");
			queryUpak.append("       NULL CAPACITY,");
			queryUpak.append("       (SELECT");
			queryUpak.append("          LISTAGG(MAC.EMAIL, ';' on overflow truncate)");
			queryUpak.append("        FROM");
			queryUpak.append("          MBR_AUTH_CONTACTS MAC");
			queryUpak.append("        WHERE");
			queryUpak.append("          MAC.MBR_ID_OID = M.OBJID");
			queryUpak.append("          AND MAC.OP_STAT = 'ON'");
			queryUpak.append("          AND MAC.COMMUNICATION_TYPE IN ('TY', 'IY')");
			queryUpak.append("          AND MAC.RECORD_STATUS = 'A')");
			queryUpak.append("  FROM MEMBERS M, ");
			queryUpak.append("       MEMBER_TYPES MT, ");
			queryUpak.append("       MEMBER_STATUSES MS, ");
			queryUpak.append("       CITIES CI, ");
			queryUpak.append("       ADDRESSES A ");
			queryUpak.append(" WHERE M.MBR_TYPE_CODE_OID = MT.OBJID ");
			queryUpak.append("   AND MS.OBJID = M.MBR_STATUS_CODE_OID ");
			queryUpak.append("   AND A.MBR_ID_OID = M.OBJID ");
			queryUpak.append("   AND CI.OBJID  = A.CITY_ID_OID ");
			queryUpak.append("   AND CI.RECORD_STATUS = 'A' ");
			queryUpak.append("   AND M.RECORD_STATUS = 'A' ");
			queryUpak.append("   AND MT.RECORD_STATUS = 'A' ");
			queryUpak.append("   AND MS.RECORD_STATUS = 'A' ");
			queryUpak.append("   AND A.RECORD_STATUS ='A' ");
			queryUpak.append("   AND MT.MBR_TYPE_CODE = '" + KSPConstants.UPAK + "'");
			if(StringUtils.isNotBlank(memberCode))
				queryUpak.append(" AND M.MBR_ID = :memberCode ");

			if (StringUtils.equals(mrbTypeCode, KSPConstants.YETKILI_SINFLANDIRICI))
				queryBuilder.append(queryYs);
			else if (StringUtils.equals(mrbTypeCode, KSPConstants.UPAK))
				queryBuilder.append(queryUpak);
			else if (StringUtils.equals(mrbTypeCode, KSPConstants.LISANSLI_DEPO_ISLETMESI))
				queryBuilder.append(queryLicensedWarehouse);
			else {
				queryBuilder.append(queryLicensedWarehouse);
				queryBuilder.append(" UNION ALL ");
				queryBuilder.append(queryYs);
				queryBuilder.append(" UNION ALL ");
				queryBuilder.append(queryUpak);
			}

			Session session = HibernateUtil.getSession();
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			if(StringUtils.isNotBlank(memberCode))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE, memberCode);

			if(StringUtils.equals(mrbTypeCode, KSPConstants.LISANSLI_DEPO_ISLETMESI) && StringUtils.isNotBlank(licenceNumber))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_LICENCE_NUMBER, licenceNumber);

			List<Object[]> resultList = query.getResultList();
			SP addressInfoSP = new SP();
			SP contactInfoSP = new SP();

			Map<String, SP> memberInfoMap = new HashMap<>();
			Map<String, List<SP>> memberBranchListMap = new HashMap<>();

			Map<String, List<SP>> branchCapacityMap = getBranchCapacity(memberCode, mrbTypeCode);

			String mbrCode;
			String branchOid;
			int capacityIndex = 0;
			int subCapacityIndex = 0;
			SP branchCapacityListSP;
			SP branchCapacityListInfoSP;
			SP memberInfoSP;
			SP licenceInfoSP;
			SP branchInfoSP;
			SP subCapacityListSP;
			SP branchCapacityInfoSP;
			SP memberAddressInfoSP;
			SP memberContactInfoSP;
					
			List<ECBranchSubCapacity> subCapacityList = null;
			
			for (Object[] result : resultList) {
				addressInfoSP.clear();
				contactInfoSP.clear();
								
				mbrCode = Tools.defaultEmptyIfNull(result[0]);
								
				branchOid = String.valueOf(result[18]);

				if (!memberInfoMap.containsKey(mbrCode)) {
					memberInfoSP = new SP();
					memberInfoSP.put(SERVICE_PARAM_MEMBER_CODE, Tools.defaultEmptyIfNull(result[0]));
					memberInfoSP.put(SERVICE_PARAM_MEMBER_TITLE, Tools.defaultEmptyIfNull(result[1]));
					memberInfoSP.put(SERVICE_PARAM_MEMBER_TYPE, Tools.defaultEmptyIfNull(result[2]));
					memberInfoSP.put(SERVICE_PARAM_MEMBER_STATUS, Tools.defaultEmptyIfNull(result[3]));
										
					//member contactinfo
					memberContactInfoSP = new SP();	
					memberContactInfoSP.put(SERVICE_PARAM_MEMBER_PHONE,         Tools.defaultEmptyIfNull(result[21]));
					memberContactInfoSP.put(SERVICE_PARAM_MEMBER_EMAIL,         Tools.defaultEmptyIfNull(result[29]));
			 
					//member address info
					memberAddressInfoSP = new SP();	
					memberAddressInfoSP.put(SERVICE_PARAM_MEMBER_ADDRESS_CITY, Tools.defaultEmptyIfNull(result[23]));
					memberAddressInfoSP.put(SERVICE_PARAM_MEMBER_ADDRESS_DISTRICT, Tools.defaultEmptyIfNull(result[24]));
					memberAddressInfoSP.put(SERVICE_PARAM_MEMBER_ADDRESS,         Tools.defaultEmptyIfNull(result[25]));
					
					// Lisans Bilgileri
					licenceInfoSP = new SP();
					licenceInfoSP.put(SERVICE_PARAM_LICENCE_START_DATE, Tools.defaultEmptyIfNull(result[4]));
					licenceInfoSP.put(SERVICE_PARAM_LICENCE_END_DATE, Tools.defaultEmptyIfNull(result[5]));
					licenceInfoSP.put(SERVICE_PARAM_SECURITY_TYPE_CODE, Tools.defaultEmptyIfNull(result[6]));
					licenceInfoSP.put(SERVICE_PARAM_TOTAL_CAPACITY, Tools.defaultEmptyIfNull(result[7]));
					licenceInfoSP.put(SERVICE_PARAM_LICENCE_NUMBER, Tools.defaultEmptyIfNull(result[8]));

					memberInfoSP.putTableCell(SERVICE_PARAM_LICENCE_INFO,        0, licenceInfoSP);
					memberInfoSP.putTableCell(SERVICE_PARAM_MEMBER_ADDRESS_INFO, 0, memberAddressInfoSP);
					memberInfoSP.putTableCell(SERVICE_PARAM_MEMBER_CONTACT_INFO, 0, memberContactInfoSP);
					
					memberInfoMap.put(mbrCode, memberInfoSP);
				}
				// -----------------------------------------------------------------------------------------------------

				// Şube Bilgileri
				branchInfoSP = new SP();
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_BRANCH_CODE, Tools.defaultEmptyIfNull(result[9]));
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_MINISTRY_BRANCH_CODE, Tools.defaultEmptyIfNull(result[10]));
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_BRANCH_TITLE, Tools.defaultEmptyIfNull(result[11]));
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_BRANCH_STATUS, Tools.defaultEmptyIfNull(result[12]));
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_BRANCH_INSPECTOR, Tools.defaultEmptyIfNull(result[13]));
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_BRANCH_INSPECTOR_TITLE, Tools.defaultEmptyIfNull(result[26]));
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_BRANCH_AUTH_USER, Tools.defaultEmptyIfNull(result[19]));
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_TVS_CODE, Tools.defaultEmptyIfNull(result[27]));
			    branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, SERVICE_PARAM_BRANCH_CAPACITY, Tools.defaultEmptyIfNull(result[28]));
	
				
				// Adres Bilgileri
				addressInfoSP.putTableCell(SERVICE_PARAM_ADDRESS_INFO, 0, SERVICE_PARAM_CITY_CODE, Tools.defaultEmptyIfNull(result[14]));
				addressInfoSP.putTableCell(SERVICE_PARAM_ADDRESS_INFO, 0, SERVICE_PARAM_COUNTRY_CODE, Tools.defaultEmptyIfNull(result[15]));
				addressInfoSP.putTableCell(SERVICE_PARAM_ADDRESS_INFO, 0, SERVICE_PARAM_ADDRESS, Tools.defaultEmptyIfNull(result[20]));

				
				
				// İletişim Bilgileri
				contactInfoSP.putTableCell(SERVICE_PARAM_CONTACT_INFO, 0, SERVICE_PARAM_EMAIL, Tools.defaultEmptyIfNull(result[16]));
				contactInfoSP.putTableCell(SERVICE_PARAM_CONTACT_INFO, 0, SERVICE_PARAM_PHONE, Tools.defaultEmptyIfNull(result[17]));

				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, addressInfoSP);
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, contactInfoSP);

				List<SP> branchCapacityList = branchCapacityMap.get(branchOid);

				branchCapacityListSP = new SP();
				branchCapacityListInfoSP = new SP();
				if (branchCapacityList != null && !branchCapacityList.isEmpty()) {
					capacityIndex = 0;
					for (SP branchCapacitySP : branchCapacityList) {
						branchCapacityInfoSP = new SP();
						branchCapacityInfoSP.put(SERVICE_PARAM_SECURITY_TYPE_CODE, branchCapacitySP.get(SERVICE_PARAM_SECURITY_TYPE_CODE));
						branchCapacityInfoSP.put(SERVICE_PARAM_SECURITY_TYPE_DESC, branchCapacitySP.get(SERVICE_PARAM_SECURITY_TYPE_DESC));
						branchCapacityInfoSP.put(SERVICE_PARAM_BRANCH_SECURITY_CAPACITY, branchCapacitySP.get(SERVICE_PARAM_BRANCH_SECURITY_CAPACITY));

						if (branchCapacitySP.get(SERVICE_PARAM_IS_SUB_CPCTY_EXISTS).toBoolean()) {
							subCapacityList = USUtil.getSubCapacityList(branchCapacitySP.getAsString(SERVICE_PARAM_CAPACITY_OID), "", KSPConstants.OP_STAT_ONAY);

							subCapacityListSP = new SP();
							if (subCapacityList != null && !subCapacityList.isEmpty()) {
								subCapacityIndex = 0;
								for (ECBranchSubCapacity branchSubCapacity : subCapacityList) {
									subCapacityListSP.putTableCell(SERVICE_PARAM_BRANCH_SUB_CAPACITY_INFO, subCapacityIndex, SERVICE_PARAM_ECOMMODITY_TYPE,
									        branchSubCapacity.getCommodityType().getCommDesc());
									subCapacityListSP.putTableCell(SERVICE_PARAM_BRANCH_SUB_CAPACITY_INFO, subCapacityIndex, SERVICE_PARAM_CAPACITY, String.valueOf(branchSubCapacity.getCapacity()));
									subCapacityListSP.putTableCell(SERVICE_PARAM_BRANCH_SUB_CAPACITY_INFO, subCapacityIndex, SERVICE_PARAM_ECOMMODITY_UNIT,
									        branchSubCapacity.getCommodityType().getCommUnit());
									subCapacityIndex++;
								}
							}

							branchCapacityInfoSP.putTableCell(SERVICE_PARAM_BRANCH_SUB_CAPACITY_LIST, 0, subCapacityListSP);
						}
						else
							branchCapacityInfoSP.putTableCell(SERVICE_PARAM_BRANCH_SUB_CAPACITY_LIST, 0, new SP());

						branchCapacityListSP.putTableCell(SERVICE_PARAM_BRANCH_CAPACITY_INFO, capacityIndex++, branchCapacityInfoSP);
					}
				}

				branchCapacityListInfoSP.putTableCell(SERVICE_PARAM_BRANCH_CAPACITY_LIST, 0, branchCapacityListSP);
				branchInfoSP.putTableCell(SERVICE_PARAM_BRANCH_INFO, 0, branchCapacityListInfoSP);
				memberBranchListMap.computeIfAbsent(mbrCode, k -> new ArrayList<SP>()).add(branchInfoSP);
			}

			int memberIndex = 0;
			for (Entry<String, SP> memberEntry : memberInfoMap.entrySet()) {
				SP memberInfo = memberEntry.getValue();

				List<SP> branchList = memberBranchListMap.get(memberEntry.getKey());

				int branchIndex = 0;
				SP branchInfoListSP = new SP();
				for (SP branchInfSP : branchList)
					branchInfoListSP.putTableCell(branchIndex++, branchInfSP);
				
				memberInfo.putTableCell(SERVICE_PARAM_BRANCH_INFO_LIST, 0, branchInfoListSP);

				outSP.putTableCell(SERVICE_PARAM_WAREHOUSE_INFO, memberIndex++, memberInfo);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	@SuppressWarnings("unchecked")
	private static Map<String, List<SP>> getBranchCapacity(String memberCode, String mrbTypeCode) throws KSPException {
		Map<String, List<SP>> branchCapacityMap = new HashMap<>();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ");
			queryBuilder.append("   EB.OBJID BRANCH_OID, ");
			queryBuilder.append("   ST.SEC_TYPE_CODE KIYMET_TIPI_KODU, ");
			queryBuilder.append("   ST.SEC_TYPE_DESC KIYMET_TIPI_ACIKLAMA, ");
			queryBuilder.append("   EBC.CAPACITY SUBE_KAPASITE, ");
			queryBuilder.append("   EBC.OBJID CAPACITY_OID, ");
			queryBuilder.append("   (SELECT 1 FROM EC_BRANCH_SUB_CAPACITY WHERE BRANCH_CAPACITY_OID = EBC.OBJID AND RECORD_STATUS = 'A' AND OP_STAT = 'ON' AND ROWNUM = 1) IS_SUB_CPCTY_EXISTS ");
			queryBuilder.append("FROM ");
			queryBuilder.append("   MEMBERS M, ");
			queryBuilder.append("   EC_BRANCHES EB, ");
			queryBuilder.append("   MEMBER_TYPES MT, ");
			queryBuilder.append("   EC_BRANCH_CPCITY EBC, ");
			queryBuilder.append("   SEC_TYPES ST ");
			queryBuilder.append("WHERE  EB.MBR_ID_OID = M.OBJID ");
			queryBuilder.append("   AND M.MBR_TYPE_CODE_OID = MT.OBJID ");
			queryBuilder.append("   AND EBC.BRANCH_OID = EB.OBJID ");
			queryBuilder.append("   AND EBC.SEC_TYPE_OID = ST.OBJID ");
			queryBuilder.append("   AND M.RECORD_STATUS   = 'A' ");
			queryBuilder.append("   AND EB.RECORD_STATUS  = 'A' ");
			queryBuilder.append("   AND MT.RECORD_STATUS  = 'A' ");
			queryBuilder.append("   AND EBC.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND ST.RECORD_STATUS  = 'A' ");
			queryBuilder.append("   AND EBC.OP_STAT = 'ON' ");

			if (StringUtils.isNotBlank(memberCode))
				queryBuilder.append("   AND M.MBR_ID = :memberCode ");

			if (StringUtils.isNotBlank(mrbTypeCode))
				queryBuilder.append("   AND MT.MBR_TYPE_CODE = :mbrTypeCode ");

			queryBuilder.append("ORDER BY EB.OBJID ");

			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			if (StringUtils.isNotBlank(memberCode))
				query.setParameter(QUERY_PARAM_MEMBER_CODE, memberCode);

			if (StringUtils.isNotBlank(mrbTypeCode))
				query.setParameter(QUERY_PARAM_MBR_TYPE_CODE, mrbTypeCode);

			List<Object[]> resultList = query.getResultList();

			String branchOid;
			for (Object[] result : resultList) {
				branchOid = Tools.defaultEmptyIfNull(result[0]);

				SP branchCapacityInfoSP = new SP();
				branchCapacityInfoSP.put(SERVICE_PARAM_SECURITY_TYPE_CODE, Tools.defaultEmptyIfNull(result[1]));
				branchCapacityInfoSP.put(SERVICE_PARAM_SECURITY_TYPE_DESC, Tools.defaultEmptyIfNull(result[2]));
				branchCapacityInfoSP.put(SERVICE_PARAM_BRANCH_SECURITY_CAPACITY, Tools.defaultEmptyIfNull(result[3]));
				branchCapacityInfoSP.put(SERVICE_PARAM_CAPACITY_OID, Tools.defaultEmptyIfNull(result[4]));
				branchCapacityInfoSP.put(SERVICE_PARAM_IS_SUB_CPCTY_EXISTS, Tools.defaultEmptyIfNull(result[5]));

				branchCapacityMap.computeIfAbsent(branchOid, k -> new ArrayList<SP>()).add(branchCapacityInfoSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return branchCapacityMap;
	}
}