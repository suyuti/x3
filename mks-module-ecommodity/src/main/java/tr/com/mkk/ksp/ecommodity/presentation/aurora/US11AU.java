package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCHLOG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_AGENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_AUTH_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_AUTH_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_COUNTY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_COUNTY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_STOCK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_STOCK_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_TELNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEFINITION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAIL_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_SUB_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_MBR_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHORT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUSPENDED_DATE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TVS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchLog;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSuspendedDate;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchUserAuth;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;

public class US11AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US11_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US11_GET_LIST)
	public static CSBag getListBranch(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			String mbrOid = StringUtils.isNotBlank(mbrId) ? USUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "").getAsString(PARAM_KEY_MBR_OID) : "";

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select branchLog ");
			queryBuilder.append("  from ECBranchLog branchLog ");
			queryBuilder.append(" where branchLog.opStat = :opStat ");
			queryBuilder.append("   and branchLog.opType = :opType ");
			if (StringUtils.isNotEmpty(mbrOid))
				queryBuilder.append(" and branchLog.mbrIdOid = :mbrIdOid ");

			Query<ECBranchLog> query = session.createQuery(queryBuilder.toString());

			String opStat = "";
			String authUser = "";
			County county = null;
			ECBranchLog branchLog;

			if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType)) {
				opStat = KSPConstants.OP_STAT_GIRIS;
				query.setParameter(QUERY_PARAM_OP_STAT, USConstants.GIRIS);
				query.setParameter(QUERY_PARAM_OP_TYPE, USConstants.OP_TYPE_DEFINITION);
			}
			else {
				opStat = KSPConstants.OP_STAT_GUNCELLEME;
				query.setParameter(QUERY_PARAM_OP_STAT, USConstants.GIRIS);
				query.setParameter(QUERY_PARAM_OP_TYPE, USConstants.OP_TYPE_UPDATE);
			}

			if (StringUtils.isNotEmpty(mbrOid))
				query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrOid);

			List<ECBranchLog> list = query.list();

			for (int i = 0; i < list.size(); ++i) {
				branchLog = list.get(i);
				if (StringUtils.isNotBlank(branchLog.getBranchCountyCodeOid()))
					county = session.get(County.class, branchLog.getBranchCountyCodeOid());

				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_MBR_ID, USUtil.call_ACCOUNT_GET_MEMBER("", branchLog.getMbrIdOid(), "").getAsString(PARAM_KEY_MBR_ID));
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_COUNTY, null != county ? county.getCountyDesc() : "");
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_COUNTY_OID, branchLog.getBranchCountyCodeOid());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_CITY, null != county ? county.getCity().getCityDesc() : "");
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCHLOG_OID, branchLog.getObjid());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_CODE, branchLog.getBranchCode());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_NAME, branchLog.getBranchName());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_ADDRESS, branchLog.getBranchAddress());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_TELNO, branchLog.getBranchTelNo());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_EMAIL, branchLog.getBranchEmail());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_AGENT, branchLog.getBranchAgent());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_OP_STAT, branchLog.getBranchOpStat());
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_CAPACITY, null != branchLog.getBranchCapacity() ? branchLog.getBranchCapacity().toString() : "");
				outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_TVS_CODE       , Tools.defaultEmptyIfNull(branchLog.getTvsCode()));

				if (StringUtils.isNotEmpty(branchLog.getAuthMbrIdOid())) {
					outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_AUTH_MBR, USUtil.call_ACCOUNT_GET_MEMBER("", branchLog.getAuthMbrIdOid(), "").getAsString(PARAM_KEY_MBR_ID));
					outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_AUTH_MBR_OID, branchLog.getAuthMbrIdOid());
				}

				if (StringUtils.isNotEmpty(branchLog.getEcStockOid())) {
					outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_STOCK_OID, branchLog.getEcStockOid());
					ECStockExchange stock = USUtil.getEcBranchStockByOid(branchLog.getEcStockOid());
					outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_BRANCH_STOCK, stock.getStockCode() + " - " + stock.getStockName());
				}

				if (null != branchLog.getOpMbrUserOid())
					outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_OP_MBR_USER, USUtil.getDefinedUserByOid(branchLog.getOpMbrUserOid()).getAsString(PARAM_KEY_USERCODE));

				if (null != branchLog.getEcBranch()) {
					authUser = getBranchAuthUser(opStat, branchLog.getEcBranch().getObjid());
					outBag.put(PARAM_KEY_LIST_ADDRESS, i, PARAM_KEY_AUTH_USER, StringUtils.isEmpty(authUser) ? "" : authUser.substring(0, authUser.length() - 1));
				}
			}

			String opTypeParam = USConstants.OP_TYPE_BRANCH_NEW.equals(opType) ? KSPConstants.OP_STAT_GIRIS : KSPConstants.OP_STAT_GUNCELLEME;
			
			// MBR_ID, BRANCH_OID, BRANCH_NAME, SEC_TYPE_OID, SEC_TYPE_CODE, SEC_TYPE_DESC, CAPACITY_OID, CAPACITY, SEC_TYPE_COMM_UNIT
			List<Object[]> queryList = USUtil.getCapacityList(mbrId, "", opTypeParam, false);

			int index = 0;
			for (Object[] rowData : queryList) {
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_MBR_ID        , Tools.defaultEmptyIfNull(rowData[0]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_BRANCH_OID    , Tools.defaultEmptyIfNull(rowData[1]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_BRANCH_CODE   , Tools.defaultEmptyIfNull(rowData[2]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_SEC_TYPE_OID  , Tools.defaultEmptyIfNull(rowData[3]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_SEC_TYPE_CODE , Tools.defaultEmptyIfNull(rowData[4]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_SEC_TYPE_DESC , Tools.defaultEmptyIfNull(rowData[4]) + " - " + Tools.defaultEmptyIfNull(rowData[5]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_CAPACITY_OID  , Tools.defaultEmptyIfNull(rowData[6]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_CAPACITY      , Tools.defaultEmptyIfNull(rowData[7]));
				outBag.put(PARAM_KEY_LIST_CAPACITY, index, PARAM_KEY_COMM_UNIT     , Tools.defaultIfEmpty(rowData[8], USConstants.DEFAULT_COMM_UNIT));
				
				index++;
			}

			// sc.objid, sc.commodityType.commDesc, sc.commodityType.commUnit, sc.capacity, mbr.mbrId, sc.branchCapacity.branch.branchCode, st.secTypeCode, st.secTypeDesc
			List<Object[]> subCapacityList = getSubCapacityList(mbrId, opTypeParam);
			
			index = 0;
			for (Object[] subCpctyData : subCapacityList) {
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, index, PARAM_KEY_SUB_CAPACITY_OID , Tools.defaultEmptyIfNull(subCpctyData[0]));
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, index, PARAM_KEY_COMM_TYPE        , Tools.defaultEmptyIfNull(subCpctyData[1]));
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, index, PARAM_KEY_COMM_UNIT        , Tools.defaultEmptyIfNull(subCpctyData[2]));
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, index, PARAM_KEY_CAPACITY         , Tools.defaultEmptyIfNull(subCpctyData[3]));
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, index, PARAM_KEY_MBR_ID           , Tools.defaultEmptyIfNull(subCpctyData[4]));
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, index, PARAM_KEY_BRANCH_CODE      , Tools.defaultEmptyIfNull(subCpctyData[5]));
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, index, PARAM_KEY_SEC_TYPE_DESC    , Tools.defaultEmptyIfNull(subCpctyData[6]) + " - " + Tools.defaultEmptyIfNull(subCpctyData[7]));
				
				index++;
			}

			StringBuilder detailQueryBuilder = new StringBuilder();
			detailQueryBuilder.append("select ecd from ECLdwhDetail ecd ");
			detailQueryBuilder.append(" where ecd.opStat in(:opStat)");
			if (StringUtils.isNotEmpty(mbrId))
				detailQueryBuilder.append(" and ecd.mbrIdOid = :mbrIdOid ");

			Query<ECLdwhDetail> detailQuery = session.createQuery(detailQueryBuilder.toString());
			if (USConstants.OP_TYPE_BRANCH_NEW.equals(opType))
				detailQuery.setParameter(QUERY_PARAM_OP_STAT, USConstants.GIRIS);
			else
				detailQuery.setParameter(QUERY_PARAM_OP_STAT, USConstants.GUNCELLEME);

			if (StringUtils.isNotEmpty(mbrId))
				detailQuery.setParameter(QUERY_PARAM_MBR_ID_OID, USUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "").getAsString(PARAM_KEY_MBR_OID));

			List<ECLdwhDetail> detailList = detailQuery.list();
			ECLdwhDetail ldwhDetail;
			for (int i = 0; i < detailList.size(); ++i) {
				ldwhDetail = detailList.get(i);
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_MBR_ID, USUtil.call_ACCOUNT_GET_MEMBER("", ldwhDetail.getMbrIdOid(), "").getAsString(PARAM_KEY_MBR_ID));
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_CAPACITY, null != ldwhDetail.getCapacity() ? ldwhDetail.getCapacity().toString() : "");
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_SHORT_NAME, ldwhDetail.getShortName());
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_END_DATE, MKKDateTimeUtil.formatAsMKKDateSlash(ldwhDetail.getEndDate()));
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_START_DATE, MKKDateTimeUtil.formatAsMKKDateSlash(ldwhDetail.getStartDate()));
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_OP_DATE, MKKDateTimeUtil.formatAsMKKDateSlash(ldwhDetail.getOpDate()));
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_SEC_TYPE_CODES, ldwhDetail.getSecTypeCodes());
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_OBJID, ldwhDetail.getObjid());
				outBag.put(PARAM_KEY_DETAIL_LIST, i, PARAM_KEY_DEFINITION, ldwhDetail.getEcDefinition());
			}
			
			
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US11_APPROVE)
	public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		boolean isCheckedAny = false;
		int index = 0;
		try {
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.APPROVE_BRANCH);
			SP spin = new SP();
			spin.putAll(spMessage);

			String serviceResult;
			boolean islemVarmi = false;
			StringBuilder errorMessageBuilder = new StringBuilder();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE_ADDRESS); ++i) {
				if (inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 0).toBoolean()) {
					String mbrId = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 1).toString();
					String branchCode = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 2).toString();
					String branchName = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 3).toString();
					String branchAddress = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 4).toString();
					String branchCity = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 5).toString();
					String branchCounty = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 6).toString();
					String branchAgent = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 7).toString();
					String branchEmail = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 8).toString();
					String branchTelNo = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 9).toString();
					String branchOpStat = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 10).toString();
					String branchCountyOid = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 11).toString();
					String branchLogOid = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 12).toString();
					String branchAuthMbrIdOid = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 14).toString();
					String branchStockOid = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 16).toString();
					if (branchCode.equals(""))
						continue;

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_APPROVE_BRANCH);
					spin.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_OP_TYPE).toString());
					spin.put(PARAM_KEY_MBR_ID, mbrId);
					spin.put(PARAM_KEY_BRANCH_CODE, branchCode);
					spin.put(PARAM_KEY_BRANCH_NAME, branchName);
					spin.put(PARAM_KEY_BRANCH_ADDRESS, branchAddress);
					spin.put(PARAM_KEY_BRANCH_CITY, branchCity);
					spin.put(PARAM_KEY_BRANCH_COUNTY, branchCounty);
					spin.put(PARAM_KEY_BRANCH_AGENT, branchAgent);
					spin.put(PARAM_KEY_BRANCH_EMAIL, branchEmail);
					spin.put(PARAM_KEY_BRANCH_TELNO, branchTelNo);
					spin.put(PARAM_KEY_BRANCH_OP_STAT, branchOpStat);
					spin.put(PARAM_KEY_BRANCH_COUNTY_OID, branchCountyOid);
					spin.put(PARAM_KEY_BRANCH_AUTH_MBR_OID, branchAuthMbrIdOid);
					spin.put(PARAM_KEY_BRANCH_STOCK_OID, branchStockOid);
					spin.put(PARAM_KEY_SELECTION, USConstants.SELECTION_ADDRESS);
					spin.put(PARAM_KEY_BRANCHLOG_OID, branchLogOid);

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, i);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			// BRANCH CAPACITY
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE_CAPACITY); i++) {
				if (inBag.get(PARAM_KEY_TABLE_CAPACITY, i, PARAM_KEY_SELECTED).toBoolean()) {
					if (index > 0)
						ExceptionHandler.throwCSException("Birden fazla kayıt seçilemez.");

					index++;
					isCheckedAny = true;
				}
			}

			if (isCheckedAny) {
				for (int j = 0; j < inBag.getSize(PARAM_KEY_TABLE_CAPACITY); ++j) {
					if (inBag.get(PARAM_KEY_TABLE_CAPACITY, j, PARAM_KEY_SELECTED).toBoolean()) {
						if (StringUtils.isBlank(inBag.get(PARAM_KEY_TABLE_CAPACITY, j, PARAM_KEY_BRANCH_CODE).toString()))
							continue;
						
						islemVarmi = true;
						spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_APPROVE_BRANCH);
						spin.put(PARAM_KEY_OP_TYPE      , inBag.get(PARAM_KEY_OP_TYPE).toString());
						spin.put(PARAM_KEY_SELECTION    , USConstants.SELECTION_CAPACITY);
						spin.put(PARAM_KEY_MBR_ID       , inBag.get(PARAM_KEY_TABLE_CAPACITY, j, PARAM_KEY_MBR_ID).toString());
						spin.put(PARAM_KEY_CAPACITY_OID , inBag.get(PARAM_KEY_TABLE_CAPACITY, j, PARAM_KEY_CAPACITY_OID).toString());

						// Execute service in new transaction and get error desc if exists
						serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, j);
						if (StringUtils.isNotEmpty(serviceResult))
							errorMessageBuilder.append(serviceResult);
					}
				}
			}

			// BRANCH SUB CAPACITY
			for (int j = 0; j < inBag.getSize(PARAM_KEY_LIST_SUB_CAPACITY); ++j) {
				if (inBag.get(PARAM_KEY_LIST_SUB_CAPACITY, j, PARAM_KEY_SELECTED).toBoolean()) {
					if (StringUtils.isBlank(inBag.get(PARAM_KEY_LIST_SUB_CAPACITY, j, PARAM_KEY_SUB_CAPACITY_OID).toString()))
						continue;
					
					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_APPROVE_BRANCH_SUB_CAPACITY);
					spin.put(PARAM_KEY_SUB_CAPACITY_OID , inBag.get(PARAM_KEY_LIST_SUB_CAPACITY, j, PARAM_KEY_SUB_CAPACITY_OID).toString());

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, j);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}
			
			for (int j = 0; j < inBag.getSize(PARAM_KEY_TABLE_DETAIL); ++j) {
				if (inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_SELECTED).toBoolean()) {
					String mbrId = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_MBR_ID).toString();
					String secTypeCodes = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_SEC_TYPE_CODES).toString();
					String capacity = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_CAPACITY).toString();
					String shortName = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_SHORT_NAME).toString();
					String objid = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_OBJID).toString();

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_APPROVE_BRANCH);
					spin.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_OP_TYPE).toString());
					spin.put(PARAM_KEY_MBR_ID, mbrId);
					spin.put(PARAM_KEY_SEC_TYPE_CODES, secTypeCodes);
					spin.put(PARAM_KEY_CAPACITY, capacity);
					spin.put(PARAM_KEY_SHORT_NAME, shortName);
					spin.put(PARAM_KEY_SELECTION, USConstants.SELECTION_DETAIL);
					spin.put(PARAM_KEY_OBJID, objid);

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, j);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");

			if (errorMessageBuilder.length() > 0)
				ExceptionHandler.throwCSException("Alınan Hatalar: " + "\n" + errorMessageBuilder.toString());

			createScreenMessage(outBag, USConstants.SUCCESS);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US11_REFUSE)
	public static CSBag refuse(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.REFUSE_BRANCH);
			SP spin = new SP();
			spin.putAll(spMessage);

			String serviceResult;
			boolean islemVarmi = false;
			StringBuilder errorMessageBuilder = new StringBuilder();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE_ADDRESS); ++i) {
				if (inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 0).toBoolean()) {
					String mbrId = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 1).toString();
					String branchCode = inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 2).toString();
					if (branchCode.equals(""))
						continue;

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_REFUSE_BRANCH);
					spin.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_OP_TYPE).toString());
					spin.put(PARAM_KEY_MBR_ID, mbrId);
					spin.put(PARAM_KEY_BRANCH_CODE, branchCode);
					spin.put(PARAM_KEY_SELECTION, USConstants.SELECTION_ADDRESS);
					spin.put(PARAM_KEY_BRANCHLOG_OID, inBag.get(PARAM_KEY_TABLE_ADDRESS, i, 12).toString());

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, i);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE_CAPACITY); ++i) {
				if (inBag.get(PARAM_KEY_TABLE_CAPACITY, i, PARAM_KEY_SELECTED).toBoolean()) {
					if (StringUtils.isBlank(inBag.get(PARAM_KEY_TABLE_CAPACITY, i, PARAM_KEY_BRANCH_CODE).toString()))
						continue;

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_REFUSE_BRANCH);
					spin.put(PARAM_KEY_SELECTION    , USConstants.SELECTION_CAPACITY);
					spin.put(PARAM_KEY_OP_TYPE      , inBag.get(PARAM_KEY_OP_TYPE).toString());
					spin.put(PARAM_KEY_MBR_ID       , inBag.get(PARAM_KEY_TABLE_CAPACITY, i, PARAM_KEY_MBR_ID).toString());
					spin.put(PARAM_KEY_CAPACITY_OID , inBag.get(PARAM_KEY_TABLE_CAPACITY, i, PARAM_KEY_CAPACITY_OID).toString());

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, i);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}
			
			// BRANCH SUB CAPACITY
			for (int j = 0; j < inBag.getSize(PARAM_KEY_LIST_SUB_CAPACITY); ++j) {
				if (inBag.get(PARAM_KEY_LIST_SUB_CAPACITY, j, PARAM_KEY_SELECTED).toBoolean()) {
					if (StringUtils.isBlank(inBag.get(PARAM_KEY_LIST_SUB_CAPACITY, j, PARAM_KEY_SUB_CAPACITY_OID).toString()))
						continue;
					
					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_REFUSE_BRANCH_SUB_CAPACITY);
					spin.put(PARAM_KEY_SUB_CAPACITY_OID , inBag.get(PARAM_KEY_LIST_SUB_CAPACITY, j, PARAM_KEY_SUB_CAPACITY_OID).toString());

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, j);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			for (int j = 0; j < inBag.getSize(PARAM_KEY_TABLE_DETAIL); ++j) {
				if (inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_SELECTED).toBoolean()) {
					String mbrId = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_MBR_ID).toString();
					String secTypeCodes = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_SEC_TYPE_CODES).toString();
					String capacity = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_CAPACITY).toString();
					String shortName = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_SHORT_NAME).toString();
					String startDate = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_START_DATE).toString();
					String endDate = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_END_DATE).toString();
					String objid = inBag.get(PARAM_KEY_TABLE_DETAIL, j, PARAM_KEY_OBJID).toString();

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.SERVICE_US11_ELUS_REFUSE_BRANCH);
					spin.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_OP_TYPE).toString());
					spin.put(PARAM_KEY_MBR_ID, mbrId);
					spin.put(PARAM_KEY_SEC_TYPE_CODES, secTypeCodes);
					spin.put(PARAM_KEY_CAPACITY, capacity);
					spin.put(PARAM_KEY_SHORT_NAME, shortName);
					spin.put(PARAM_KEY_START_DATE, startDate);
					spin.put(PARAM_KEY_END_DATE, endDate);
					spin.put(PARAM_KEY_SELECTION, USConstants.SELECTION_DETAIL);
					spin.put(PARAM_KEY_OBJID, objid);

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, j);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");

			if (errorMessageBuilder.length() > 0)
				ExceptionHandler.throwCSException("Alınan Hatalar: " + "\n" + errorMessageBuilder.toString());

			createScreenMessage(outBag, USConstants.SUCCESS);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	private static String getBranchAuthUser(String opStat, String branchOid) throws CSException {
		try {
			Session session = HibernateUtil.getSession();

			Query<ECBranchUserAuth> query = session.createQuery("select ecmu from ECBranchUserAuth ecmu  where ecmu.opStat = :opStat and ecmu.ecBranch.objid = :objid");
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(QUERY_PARAM_OBJID, branchOid);
			List<ECBranchUserAuth> mbrUserAuthList = query.list();
			StringBuilder authUser = new StringBuilder();
			for (ECBranchUserAuth ecBranchUserAuth : mbrUserAuthList)
				authUser.append(ecBranchUserAuth.getMbrUser().getMbrUsercode()).append(",");

			return authUser.toString();
		}
		catch (Exception e) {
			handleException(e);
		}

		return "";
	}
	
	@SuppressWarnings("unchecked")
	private static List<Object[]> getSubCapacityList(String mbrId, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder subCapacityQueryBuilder = new StringBuilder();
			subCapacityQueryBuilder.append("select sc.objid, sc.commodityType.commDesc, sc.commodityType.commUnit, sc.capacity, mbr.mbrId, sc.branchCapacity.branch.branchCode, st.secTypeCode, st.secTypeDesc ");
			subCapacityQueryBuilder.append("  from ECBranchSubCapacity sc, Member mbr, SecType st ");
			subCapacityQueryBuilder.append(" where sc.branchCapacity.branch.mbrIdOid = mbr.objid  ");
			subCapacityQueryBuilder.append("   and st.objid  = sc.branchCapacity.secTypeOid       ");
			subCapacityQueryBuilder.append("   and sc.opStat = :opStat  ");
			
			if(StringUtils.isNotBlank(mbrId))
				subCapacityQueryBuilder.append(" and mbr.mbrId = :mbrId ");
			
			Query<Object[]> query = session.createQuery(subCapacityQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT , opStat);
			if(StringUtils.isNotBlank(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID  , mbrId);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US11_SUSPENDED_DATE_LIST)
	public static CSBag getSuspendedDateList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String branchLogOid = inBag.get(PARAM_KEY_BRANCHLOG_OID).toString();

			if (StringUtils.isNotEmpty(branchLogOid)) {
				
				Session session = HibernateUtil.getSession();
				ECBranchLog eCBranchLog = session.get(ECBranchLog.class, branchLogOid);

				List<ECBranchSuspendedDate> ecBranchSuspendedDateList = USUtil.getEcBranchSuspendedDateList(eCBranchLog.getEcBranch().getObjid(), KSPConstants.OP_STAT_GIRIS, KSPConstants.OP_STAT_SILME_GIRIS, KSPConstants.OP_STAT_GUNCELLEME);

				if (!ecBranchSuspendedDateList.isEmpty()) {
					int index = 0;
					for (ECBranchSuspendedDate ecBranchSuspendedDate : ecBranchSuspendedDateList) {

						outBag.put(PARAM_KEY_SUSPENDED_DATE_LIST, index, PARAM_KEY_OBJID, 		ecBranchSuspendedDate.getObjid());
						outBag.put(PARAM_KEY_SUSPENDED_DATE_LIST, index, PARAM_KEY_START_DATE, 	MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getStarDate()));
						outBag.put(PARAM_KEY_SUSPENDED_DATE_LIST, index, PARAM_KEY_END_DATE, 	MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getEndDate()));
						outBag.put(PARAM_KEY_SUSPENDED_DATE_LIST, index, PARAM_KEY_OP_STAT, 	getEcBranchSuspendedDateOpStat(ecBranchSuspendedDate.getOpStat()));
						
						index++;
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	private static String getEcBranchSuspendedDateOpStat(String opStat) {
		String ecBranchSuspendedDateOpStat = "";

		if (opStat.equals(KSPConstants.OP_STAT_GIRIS))
			ecBranchSuspendedDateOpStat = "GİRİŞ";
		else if (opStat.equals(KSPConstants.OP_STAT_GUNCELLEME))
			ecBranchSuspendedDateOpStat = "GÜNCELLEME";
		else if (opStat.equals(KSPConstants.OP_STAT_SILME_GIRIS))
			ecBranchSuspendedDateOpStat = "SİLME GİRİŞ";

		return ecBranchSuspendedDateOpStat;
	}
}