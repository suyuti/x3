package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LD_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BRANCH_STOCK;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BRANCH_STOCK_LIST;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_CREATION_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_CUSTODY_TYPE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_CLASS;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_GROUP;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_SUBGROUP;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_TYPE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ECOMMODITY_UNIT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_EXCHANGE_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_FIRST_ISSUE_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_HARVERST_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_HAS_BALANCE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DESCRIPTION;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DETAIL_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DETAIL_INFO_LIST;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LD_MEMBER_ID;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LICENCE_NUMBER;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_MINISTRY_BRANCH_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_NET_STOCK;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ORIGIN;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_STOCK;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;

@Component(name = MksComponent.Ecommodity)
public class US90 implements KSPConstants, USConstants {
	
	@MksService(serviceName = MksServiceEnum.US90_PREPARE_ELUS_ISIN_DETAILS)
	public SP prepareElusIsinDetailCSV(SP spIn) throws KSPException {
		try {
			String fileName  = Services.GET_ELUS_ISIN_DETAILS.getFilePrefix() + "_" + new MKKDateTime(true).toDateString() + KSPConstants.FILE_EXTENSION_XML;
			SP serviceResult = getElusIsinDetails("", "", "", false, "");
			String xmlResult = serviceResult.convert2ServiceXml(SERVICE_PARAM_ISIN_DETAIL_INFO_LIST, "", true);
			
			FileUtil.writeTextToFile(fileName, xmlResult, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP getElusIsinDetails(String ldMbrIdID, String secTypeCode, String creationDate, boolean onlyHasBalance, String licenceNumber) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("select isinDetail, mbr.mbrId, st.secTypeCode, ldwh.licenceNumber, ");
            queryBuilder.append("       (case when exists (select 1 from Balance balance where balance.isinMicOid = isinDetail.isinMic.objid and isLast = 'E' and balance.balance > 0) then 1 else null end) as hasBalance, ");
            
            queryBuilder.append(" (select min(eoe.instDate) as firstDateOfIssue "); 
            queryBuilder.append(" from ECOperationEntry eoe "); 
            queryBuilder.append(" where isinDetail.isinMic = eoe.isinMic "); 
            queryBuilder.append(" and eoe.opType = 'E' "); 
            queryBuilder.append(" and isinDetail.lastDepositDate >= trunc(sysdate)) ");             
            queryBuilder.append("  from ECIsinDetail isinDetail, Member mbr, SecType st, ECLdwhDetail ldwh");
            queryBuilder.append(" where isinDetail.branch.mbrIdOid = mbr.objid ");
            queryBuilder.append("   and st.objid = isinDetail.commType.secTypeCode ");
            queryBuilder.append("   and isinDetail.isinMic.secStat  = :opStat ");
            queryBuilder.append("   and isinDetail.lastDepositDate >= trunc(sysdate) ");
			queryBuilder.append("   and ldwh.mbrIdOid = mbr.objid ");
			queryBuilder.append("   and ldwh.opStat = 'ON' ");

			if(StringUtils.isNotEmpty(creationDate))
                  queryBuilder.append(" and trunc(isinDetail.creationDate) = :date ");
            
            if(StringUtils.isNotEmpty(ldMbrIdID))
                  queryBuilder.append(" and mbr.mbrId = :ldMemberId ");

            if(StringUtils.isNotEmpty(secTypeCode))
                  queryBuilder.append(" and st.secTypeCode = :secTypeCode ");

			if(StringUtils.isNotEmpty(licenceNumber))
				queryBuilder.append(" and ldwh.licenceNumber = :licenceNumber");

			Query<Object[]> isinDetailQuery = session.createQuery(queryBuilder.toString());
			isinDetailQuery.setParameter(QUERY_PARAM_OP_STAT , AKTIF);

			if(StringUtils.isNotEmpty(creationDate))
				isinDetailQuery.setParameter(QUERY_PARAM_DATE, new MKKDateTime(creationDate).getTime());
			
			if(StringUtils.isNotEmpty(ldMbrIdID))
				isinDetailQuery.setParameter(QUERY_PARAM_LD_MEMBER_ID, ldMbrIdID);

			if(StringUtils.isNotEmpty(secTypeCode))
				isinDetailQuery.setParameter(QUERY_PARAM_SEC_TYPE_CODE, secTypeCode);

			if(StringUtils.isNotEmpty(licenceNumber))
				isinDetailQuery.setParameter(QUERY_PARAM_LICENCE_NUMBER, licenceNumber);

			List<Object[]> isinDetailList = isinDetailQuery.list();
			
			int index = 0;
			String ldMbrId;
			String securityType;
			ECIsinDetail isinDetail;
			String licenceNo;
			boolean isBalanceExists;
			
			Map<String, SP> branchStockMap = getBranchStock(ldMbrIdID, secTypeCode);

			for (Object[] rowData : isinDetailList) {
				isinDetail      = (ECIsinDetail) rowData[0];
				ldMbrId         = String.valueOf(rowData[1]);
				securityType    = String.valueOf(rowData[2]);
				licenceNo	= String.valueOf(rowData[3]);
				isBalanceExists = StringUtils.isNotEmpty(Tools.defaultEmptyIfNull(rowData[4]));

				if(onlyHasBalance && !isBalanceExists)
					continue;

				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ISIN                   , isinDetail.getIsinMic().getIsin().getIsin());                                                 // KIYMET KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ISIN_DESCRIPTION       , isinDetail.getIsinMic().getIsin().getIsinDesc());                                             // KIYMET ADI
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_CREATION_DATE          , MKKDateTimeUtil.formatAsTuribDateTime(isinDetail.getIsinCreationDate()));                     // KIYMET OLUŞTURULMA TARİHİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_SEC_TYPE_CODE          , securityType);                                                                                // ÜRÜN TİPİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ECOMMODITY_CLASS       , isinDetail.getCommClass()    != null ? isinDetail.getCommClass().getClassDesc()       : "");  // SINIF
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ECOMMODITY_GROUP       , isinDetail.getCommGroup()    != null ? isinDetail.getCommGroup().getGroupDesc()       : "");  // GRUP
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ECOMMODITY_SUBGROUP    , isinDetail.getCommSubGroup() != null ? isinDetail.getCommSubGroup().getSubGroupDesc() : "");  // ALT GRUP
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_LAST_DEPOSIT_DATE      , MKKDateTimeUtil.formatAsMKKDate(isinDetail.getLastDepositDate()));                            // SON DEPOLAMA TARİHİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_HARVERST_DATE          , isinDetail.getHarvestDate());                                                                 // HASAT YILI
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_EXCHANGE_CODE          , isinDetail.getIsinMic().getExchCode());                                                       // BORSA KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ORIGIN                 , isinDetail.getOrigin());                                                                      // MENŞEİ
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_LD_MEMBER_ID           , ldMbrId);																						// LD KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_LICENCE_NUMBER         , licenceNo);																				// LICENCE NO

				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_BRANCH_CODE            , isinDetail.getBranch().getBranchCode());														// ŞUBE KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_MINISTRY_BRANCH_CODE   , isinDetail.getBranch().getMinistryBranchCode());                                              // BAKANLIK ŞUBE KODU
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_HAS_BALANCE            , isBalanceExists ? KSPConstants.EVET : KSPConstants.HAYIR);                                    // BAKİYE VAR\YOK
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_NET_STOCK              , "" /*isinDetail.getNetStockAmount()*/);// NET STOK
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, getBranchStock(branchStockMap, isinDetail.getIsinMic().getObjid()));																	// SUBE STOĞU
				if(isinDetail.getCommType() != null) {
					spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ECOMMODITY_TYPE    , Tools.defaultEmptyIfNull(isinDetail.getCommType().getCommDesc()));                            // TİP/CESİT/BOLGE
					spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ECOMMODITY_UNIT    , Tools.defaultEmptyIfNull(isinDetail.getCommType().getCommUnit()));                            // BIRIM
				}
				else {
					spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ECOMMODITY_TYPE    , "");
					spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_ECOMMODITY_UNIT    , "");
				}
				
				spOut.putTableCell(SERVICE_PARAM_ISIN_DETAIL_INFO, index, SERVICE_PARAM_FIRST_ISSUE_DATE       , Tools.defaultEmptyIfNull(MKKDateTimeUtil.formatAsMKKDate((Date) rowData[5])  )); //  TARIHI
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	private static Map<String, SP> getBranchStock(String ldMemberId, String secTypeCode) throws KSPException {
		Map<String, SP> isinStockMap = new HashMap<>();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT EBS.ISIN_MIC_OID, SAD.ADD_DEF_CODE, EBS.AMOUNT");
			queryBuilder.append("  FROM EC_ISIN_DETAIL EID, MEMBERS MBR, SEC_TYPES ST, EC_BRANCHES EB, EC_BRANCH_CPCITY EBC, EC_BRANCH_STOCK EBS, EC_COMMODITY_TYPES ET, SEC_ADDITIONAL_DEFS SAD");
			queryBuilder.append(" WHERE EID.RECORD_STATUS          = 'A'         ");
			queryBuilder.append("   AND MBR.RECORD_STATUS          = 'A'         ");
			queryBuilder.append("   AND ST.RECORD_STATUS           = 'A'         ");
			queryBuilder.append("   AND EB.RECORD_STATUS           = 'A'         ");
			queryBuilder.append("   AND EBC.RECORD_STATUS          = 'A'         ");
			queryBuilder.append("   AND EBS.RECORD_STATUS          = 'A'         ");
			queryBuilder.append("   AND ET.RECORD_STATUS           = 'A'         ");
			queryBuilder.append("   AND SAD.RECORD_STATUS          = 'A'         ");
			queryBuilder.append("   AND EID.BRANCH_OID             = EB.OBJID    ");
			queryBuilder.append("   AND EID.COMM_TYPE_OID          = ET.OBJID    ");
			queryBuilder.append("   AND EB.MBR_ID_OID              = MBR.OBJID   ");
			queryBuilder.append("   AND ET.SEC_TYPE_CODE_OID       = ST.OBJID    ");
			queryBuilder.append("   AND EBC.BRANCH_OID             = EB.OBJID    ");
			queryBuilder.append("   AND EBS.EC_BRANCH_CAPACITY_OID = EBC.OBJID   ");
			queryBuilder.append("   AND EBS.ADD_DEF_CODE_OID       = SAD.OBJID   ");
			queryBuilder.append("   AND EBS.ISIN_MIC_OID           = EID.ISIN_MIC_OID ");

			if(StringUtils.isNotBlank(ldMemberId))
				queryBuilder.append(" AND MBR.MBR_ID       = :ldMemberId         ");
			
			if(StringUtils.isNotBlank(secTypeCode))
				queryBuilder.append(" AND ST.SEC_TYPE_CODE = :secTypeCode        ");
			
			queryBuilder.append(" ORDER BY EBS.ISIN_MIC_OID ");
			
			NativeQuery<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			if(StringUtils.isNotBlank(ldMemberId))
				query.setParameter(QUERY_PARAM_LD_MEMBER_ID, ldMemberId);
			
			if(StringUtils.isNotBlank(secTypeCode))
				query.setParameter(QUERY_PARAM_SEC_TYPE_CODE, secTypeCode);
			
			List<Object[]> branchStockList = query.list();

			int index = 0;
			int totalCount = 0;
			SP branchIsinStockSP = new SP();
			String isinMicOid = "";
			String addDefCode = "";
			BigDecimal amount;
			String lastIsinMicOid = "";

			for (Object[] branchStock : branchStockList) {
				totalCount++;
				isinMicOid = Tools.defaultEmptyIfNull(branchStock[0]);
				addDefCode = Tools.defaultEmptyIfNull(branchStock[1]);
				amount     = branchStock[2] != null ? (BigDecimal)branchStock[2] : BigDecimal.ZERO;

				if(!lastIsinMicOid.equals(isinMicOid)) {
					// If not first record
					if (StringUtils.isNotEmpty(lastIsinMicOid)) {
						// Put stock on the basis of isin
						putBranchStock(isinStockMap, lastIsinMicOid, branchIsinStockSP);
						
						// Clear
						branchIsinStockSP = new SP();
						index = 0;
					}
					
					// Store isinMicOid as last
					lastIsinMicOid = isinMicOid;
				}
				
				branchIsinStockSP.putTableCell(SERVICE_PARAM_BRANCH_STOCK, index, SERVICE_PARAM_CUSTODY_TYPE , USUtil.getCustodyTypeFromAddDefCode(addDefCode));     // SAKLAMA TURU
				branchIsinStockSP.putTableCell(SERVICE_PARAM_BRANCH_STOCK, index, SERVICE_PARAM_STOCK        , amount);                                              // STOK

				index++;
				
				// Is last record?
				if(totalCount == branchStockList.size()) {
					// Put stock on the basis of isin
					putBranchStock(isinStockMap, lastIsinMicOid, branchIsinStockSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return isinStockMap;
	}
	
	private static void putBranchStock(Map<String, SP> branchStockMap, String isinMicOid, SP branchIsinStockSP) {
		SP isinStockMap = new SP();
		isinStockMap.putTableCell(SERVICE_PARAM_BRANCH_STOCK_LIST, 0, SERVICE_PARAM_STOCK, branchIsinStockSP);
		branchStockMap.put(isinMicOid, isinStockMap);
	}
	
	private static SP getBranchStock(Map<String, SP> branchStockMap, String isinMicOid) {
		if (branchStockMap.containsKey(isinMicOid))
			return branchStockMap.get(isinMicOid);

		SP branchStockSP = new SP();
		branchStockSP.putTableCell(SERVICE_PARAM_BRANCH_STOCK_LIST, 0, SERVICE_PARAM_STOCK, new SP());
		return branchStockSP;
	}
}