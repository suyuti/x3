package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_RUN_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LICENCE_NUMBER;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ACCOUNT_NO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BALANCE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BALANCE_DETAIL_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BALANCE_DETAIL_INFO_LIST;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DESCRIPTION;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_MEMBER_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_MEMBER_TITLE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_MERNIS;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_REGISTRY_NO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_SUB_ACC_DESC;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_TAX_NO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_MINISTRY_BRANCH_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LICENCE_NUMBER;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
public class US92 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.US92_BALANCE_DETAILS)
	public SP createBalanceDetailInfoCSV(SP spIn) throws KSPException {
		try {
			String fileName  = Services.GET_BALANCE_DETAILS.getFilePrefix() + "_" + new MKKDateTime(true).toDateString() + KSPConstants.FILE_EXTENSION_XML;
			SP serviceResult = getBalanceDetailInfoList(null, null, null, true, null);
			String xmlResult = serviceResult.convert2ServiceXml(SERVICE_PARAM_BALANCE_DETAIL_INFO_LIST, "", true);

			FileUtil.writeTextToFile(fileName, xmlResult, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP getBalanceDetailInfoList(String isin, String addDefCode, String subAccCode, boolean isCreateCsv, String licenceNumber) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select m.mbrId, m.title, i.isin, i.isinDesc, st.secTypeCode, aim.mbrAccNo, sa.subAccCode, sa.subAccDesc, sad.addDefCode, b.balance, inv.registryNo, inv.mernis, inv.taxNo, eb.ministryBranchCode, eld.licenceNumber");
			queryBuilder.append("  from Balance b, Member m, AccsInMbr aim, SubAccount sa, Isin i, IsinsMic im, SecType st, SecAdditionalDef sad, AccountIdentity ai, Investor inv, ECIsinDetail eci, ECBranch eb, ECLdwhDetail eld");
			queryBuilder.append(" where b.mbrIdOid = m.objid");
			queryBuilder.append("   and b.accountOid = aim.account.objid");
			queryBuilder.append("   and b.subAccountOid = sa.objid");
			queryBuilder.append("   and b.addDefCodeOid = sad.objid");
			queryBuilder.append("   and b.isinMicOid = im.objid");
			queryBuilder.append("   and im.isin.objid = i.objid");
			queryBuilder.append("   and i.detClassCode = st.secTypeCode");
			queryBuilder.append("   and ai.investor.objid = inv.objid");
			queryBuilder.append("   and ai.account.objid = aim.account.objid");
			queryBuilder.append("   and im.mic.mic =:mic");
			queryBuilder.append("   and eci.isinMic.objid = im.objid");
			queryBuilder.append("   and trunc(eci.lastDepositDate) >= to_date(:rundate, 'yyyymmdd')");
			queryBuilder.append("   and b.isLast = 'E'");
			queryBuilder.append("   and b.balance > 0");
			queryBuilder.append("	and eci.branch.objid = eb.objid ");
			queryBuilder.append("	and eb.mbrIdOid = eld.mbrIdOid ");
			queryBuilder.append("	and eld.opStat = 'ON'			");
			
			if (Boolean.FALSE.equals(isCreateCsv)) {
				queryBuilder.append("   and i.isin = :isin");
				if (StringUtils.isNotBlank(addDefCode)) {
					queryBuilder.append("   and sad.addDefCode = :addDefCode");
				}
				if (StringUtils.isNotBlank(subAccCode)) {
					queryBuilder.append("   and sa.subAccCode = :subAccCode");
				}
			}
			
			if (StringUtils.isNotBlank(licenceNumber)) {
				queryBuilder.append("   AND eld.licenceNumber = :licenceNumber ");
			}

			Query<Object[]> balanceDetailQuery = session.createQuery(queryBuilder.toString());
			balanceDetailQuery.setParameter(QUERY_PARAM_MIC, KSPConstants.MICS_ELUS);
			balanceDetailQuery.setParameter(QUERY_RUN_DATE, new MKKDateTime(true).toDateString());
			
			if (Boolean.FALSE.equals(isCreateCsv)) {
				balanceDetailQuery.setParameter(QUERY_PARAM_ISIN, isin);
				if (StringUtils.isNotBlank(addDefCode)) {
					balanceDetailQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE, addDefCode);
				}
				if (StringUtils.isNotBlank(subAccCode)) {
					balanceDetailQuery.setParameter(QUERY_PARAM_SUB_ACC_CODE, subAccCode);
				}
			}
			
			if (StringUtils.isNotBlank(licenceNumber)) {
				balanceDetailQuery.setParameter(QUERY_PARAM_LICENCE_NUMBER, licenceNumber);
			}

			List<Object[]> balanceDetailList = balanceDetailQuery.list();

			int index = 0;

			for (Object[] rowData : balanceDetailList) {
				
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_MEMBER_CODE, String.valueOf(rowData[0])); 		// ÜYE KODU
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_MEMBER_TITLE, String.valueOf(rowData[1])); 		// ÜYE ÜNVANI
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_ISIN, String.valueOf(rowData[2])); 				// KIYMET KODU
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_ISIN_DESCRIPTION, String.valueOf(rowData[3])); 	// KIYMET ADI
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_SEC_TYPE_CODE, String.valueOf(rowData[4])); 		// KIYMET TİPİ
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_ACCOUNT_NO, String.valueOf(rowData[5])); 		// HESAP NUMARASI
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_SUB_ACC_CODE, String.valueOf(rowData[6])); 		// ALT HESAP KODU
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_SUB_ACC_DESC, String.valueOf(rowData[7])); 		// ALT HESAP AÇIKLAMASI
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_ADD_DEF_CODE, String.valueOf(rowData[8])); 		// EK TANIM
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_BALANCE, rowData[9]); 							// BAKİYE
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_REGISTRY_NO, String.valueOf(rowData[10])); 		// SİCİL NUMARASI
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_MERNIS, Tools.defaultEmptyIfNull(rowData[11])); 	// TC KİMLİK NUMARASI
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_TAX_NO, Tools.defaultEmptyIfNull(rowData[12]));  // VERGİ KİMLİK NUMARASI
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_MINISTRY_BRANCH_CODE, Tools.defaultEmptyIfNull(rowData[13]));  // BAKANLIK SUBE KODU
				spOut.putTableCell(SERVICE_PARAM_BALANCE_DETAIL_INFO, index, SERVICE_PARAM_LICENCE_NUMBER      , Tools.defaultEmptyIfNull(rowData[14]));  // LISANS NUMARASI

				index++;

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.ELUS_TURIB_BALANCE_DETAILS)
	public SP getElusIsinDetailChanges(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			String addDefCode = spIn.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
			String subAccCode = spIn.getAsStringNotFound(PARAM_KEY_SUB_ACC_CODE);
			String licenceNumber = spIn.getAsStringNotFound(PARAM_KEY_LICENCE_NUMBER);

			spOut = getBalanceDetailInfoList(isin, addDefCode, subAccCode, false, licenceNumber);
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
