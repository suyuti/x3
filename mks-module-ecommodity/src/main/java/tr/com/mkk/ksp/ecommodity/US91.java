package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANGE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LICENCE_NUMBER;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BRANCH_CAPACITY;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_CHANGE_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_CREATION_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_CLASS;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_GROUP;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_SUBGROUP;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_TYPE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_UNIT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_EXCHANGE_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_HARVERST_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DESCRIPTION;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO_LIST;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LD_MEMBER_ID;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ORIGIN;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_MINISTRY_BRANCH_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LICENCE_NUMBER;

import java.util.Date;
import java.util.List;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;

@Component(name = MksComponent.Ecommodity)
public class US91 implements KSPConstants, USConstants {
	
	@MksService(serviceName = MksServiceEnum.US91_PREPARE_ELUS_ISIN_DETAIL_CHANGES)
	public SP prepareElusIsinDetailCSV(SP spIn) throws KSPException {
		try {
			String fileName  = Services.GET_ELUS_ISIN_DETAIL_CHANGES.getFilePrefix() + "_" + new MKKDateTime(true).toDateString() + KSPConstants.FILE_EXTENSION_XML;
			SP serviceResult = getElusIsinDetailChanges(null, new MKKDateTime(true).getTime(), null);
			String xmlResult = serviceResult.convert2ServiceXml(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO_LIST, "", true);
			
			FileUtil.writeTextToFile(fileName, xmlResult, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP getElusIsinDetailChanges(String isin, Date opDate, String licenceNumber) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT I.ISIN,                                                                                  ");
			queryBuilder.append("       I.ISIN_DESC,                                                                             ");
			queryBuilder.append("       I.DET_CLASS_CODE,                                                                        ");
			queryBuilder.append("       TO_CHAR(NVL(EID.ISIN_CREATION_DATE, EID.CREATION_DATE),'YYYYMMDD HH24MISS'),             ");
			queryBuilder.append("       ECC.CLASS_DESC,                                                                          ");
			queryBuilder.append("       ECG.GROUP_DESC,                                                                          ");
			queryBuilder.append("       CSG.SUB_GROUP_DESC,                                                                      ");
			queryBuilder.append("       ECT.COMM_DESC,                                                                           ");
			queryBuilder.append("       ECT.COMM_UNIT,                                                                           ");
			queryBuilder.append("       TO_CHAR(EID.LAST_DEPOSIT_DATE, 'YYYYMMDD'),                                              ");
			queryBuilder.append("       EID.HARVEST_DATE,                                                                        ");
			queryBuilder.append("       IM.EXCH_CODE,                                                                            ");
			queryBuilder.append("       EID.ORIGIN,                                                                              ");
			queryBuilder.append("       M.MBR_ID,                                                                                ");
			queryBuilder.append("       EB.BRANCH_CODE,                                                                          ");
			queryBuilder.append("       EB.CAPACITY,                                                                             ");
			queryBuilder.append("       EB.MINISTRY_BRANCH_CODE,		                                                         ");
			queryBuilder.append("       ELD.LICENCE_NUMBER,       		                                                         ");
			queryBuilder.append("       TO_CHAR(MAX (IDL.OP_DATE), 'YYYYMMDD')                                                   ");
			queryBuilder.append("  FROM EC_ISIN_DETAIL_LOGS IDL,                                                                 ");
			queryBuilder.append("       ISINS I,                                                                                 ");
			queryBuilder.append("       ISINS_MICS IM,                                                                           ");
			queryBuilder.append("       EC_ISIN_DETAIL EID,                                                                      ");
			queryBuilder.append("       EC_COMM_CLASSES ECC,                                                                     ");
			queryBuilder.append("       EC_COMM_GROUPS ECG,                                                                      ");
			queryBuilder.append("       EC_COMM_SUB_GROUPS CSG,                                                                  ");
			queryBuilder.append("       EC_COMMODITY_TYPES ECT,                                                                  ");
			queryBuilder.append("       MEMBERS M,                                                                               ");
			queryBuilder.append("       EC_LDWH_DETAILS ELD,                                                                     ");
			queryBuilder.append("       EC_BRANCHES EB                                                                           ");
			queryBuilder.append(" WHERE IDL.ISIN_DETAIL_OID = EID.OBJID                                                          ");
			queryBuilder.append("   AND I.OBJID      = IM.ISIN_OID                                                               ");
			queryBuilder.append("   AND IM.OBJID     = EID.ISIN_MIC_OID                                                          ");
			queryBuilder.append("   AND ECC.OBJID(+) = EID.COMM_CLASS_OID                                                        ");
			queryBuilder.append("   AND ECG.OBJID(+) = EID.COMM_GROUP_OID                                                        ");
			queryBuilder.append("   AND CSG.OBJID(+) = EID.COMM_SUBGROUP_OID                                                     ");
			queryBuilder.append("   AND ECT.OBJID(+) = EID.COMM_TYPE_OID                                                         ");
			queryBuilder.append("   AND EID.BRANCH_OID = EB.OBJID                                                                ");
			queryBuilder.append("   AND EB.MBR_ID_OID  = M.OBJID                                                                 ");
			queryBuilder.append("   AND ELD.MBR_ID_OID = M.OBJID                                                                 ");
			queryBuilder.append("   AND IDL.OP_STAT    = :opStat                                                                 ");
			queryBuilder.append("	AND ELD.OP_STAT = 'ON'																		 ");
			queryBuilder.append("   AND TRUNC(IDL.OP_DATE) = :opDate                                                             ");
			queryBuilder.append("	AND ELD.RECORD_STATUS = 'A'														 			 ");
			if(StringUtils.isNotEmpty(isin))
				queryBuilder.append("   AND I.ISIN = :isin                                                                       ");
			
			if(StringUtils.isNotEmpty(licenceNumber))
				queryBuilder.append("   AND ELD.LICENCE_NUMBER = :licenceNumber                                                  ");
			
			queryBuilder.append("GROUP BY I.ISIN, I.ISIN_DESC, I.DET_CLASS_CODE, NVL(EID.ISIN_CREATION_DATE, EID.CREATION_DATE), ");
			queryBuilder.append("      ECC.CLASS_DESC, ECG.GROUP_DESC, CSG.SUB_GROUP_DESC, ECT.COMM_DESC, ECT.COMM_UNIT,  EID.LAST_DEPOSIT_DATE,");
			queryBuilder.append("      EID.HARVEST_DATE,IM.EXCH_CODE, EID.ORIGIN, M.MBR_ID, EB.BRANCH_CODE, EB.CAPACITY, EB.MINISTRY_BRANCH_CODE, ELD.LICENCE_NUMBER         ");
			 
			NativeQuery<Object[]> isinDetailQuery = session.createNativeQuery(queryBuilder.toString()); 
			isinDetailQuery.setParameter(QUERY_PARAM_OP_STAT , USConstants.ONAY);
			isinDetailQuery.setParameter(QUERY_PARAM_OP_DATE , opDate);
			if(StringUtils.isNotEmpty(licenceNumber))
				isinDetailQuery.setParameter(QUERY_PARAM_LICENCE_NUMBER, licenceNumber);
			
			if(StringUtils.isNotEmpty(isin))
				isinDetailQuery.setParameter(QUERY_PARAM_ISIN , isin);

			List<Object[]> isinDetailList = isinDetailQuery.list();
			
			int index = 0;
			for (Object[] rowData : isinDetailList) {
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ISIN                , Tools.defaultEmptyIfNull(rowData[0]));   // KIYMET KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ISIN_DESCRIPTION    , Tools.defaultEmptyIfNull(rowData[1]));   // KIYMET ADI
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_SEC_TYPE_CODE       , Tools.defaultEmptyIfNull(rowData[2]));   // KIYMET TİPİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_CREATION_DATE       , Tools.defaultEmptyIfNull(rowData[3]));   // KIYMET OLUŞTURULMA TARİHİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ECOMMODITY_CLASS    , Tools.defaultEmptyIfNull(rowData[4]));   // SINIF
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ECOMMODITY_GROUP    , Tools.defaultEmptyIfNull(rowData[5]));   // GRUP
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ECOMMODITY_SUBGROUP , Tools.defaultEmptyIfNull(rowData[6]));   // ALT GRUP
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ECOMMODITY_TYPE     , Tools.defaultEmptyIfNull(rowData[7]));   // TİP/CESİT/BOLGE
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ECOMMODITY_UNIT     , Tools.defaultEmptyIfNull(rowData[8]));   // BIRIM
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_LAST_DEPOSIT_DATE   , Tools.defaultEmptyIfNull(rowData[9]));   // SON DEPOLAMA TARİHİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_HARVERST_DATE       , Tools.defaultEmptyIfNull(rowData[10]));  // HASAT YILI
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_EXCHANGE_CODE       , Tools.defaultEmptyIfNull(rowData[11]));  // TAKAS KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_ORIGIN              , Tools.defaultEmptyIfNull(rowData[12]));  // MENŞEİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_LD_MEMBER_ID        , Tools.defaultEmptyIfNull(rowData[13]));  // LD KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_BRANCH_CODE         , Tools.defaultEmptyIfNull(rowData[14]));  // ŞUBE KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_BRANCH_CAPACITY     , Tools.defaultEmptyIfNull(rowData[15]));  // KAPASİTE
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_MINISTRY_BRANCH_CODE, Tools.defaultEmptyIfNull(rowData[16]));  // BAKANLIK SUBE KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_LICENCE_NUMBER      , Tools.defaultEmptyIfNull(rowData[17]));  // LISANS NUMARASI
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO, index, SERVICE_PARAM_CHANGE_DATE         , Tools.defaultEmptyIfNull(rowData[18]));  // SON DEĞİŞİM TARİHİ
				
				
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_TURIB_GET_ELUS_ISIN_DETAIL_CHANGES)
	public SP getElusIsinDetailChanges(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			String changeDate = spIn.getAsStringNotFound(PARAM_KEY_CHANGE_DATE);
			String licenceNumber = spIn.getAsStringNotFound(PARAM_KEY_LICENCE_NUMBER);

			spOut = getElusIsinDetailChanges(isin, new MKKDateTime(changeDate).getTime(), licenceNumber);

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}