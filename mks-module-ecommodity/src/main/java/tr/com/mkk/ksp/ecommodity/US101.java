package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO_LIST;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_FIRST_ISSUE_DATE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_LAST_DEPOSIT_DATE;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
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

@Component(name = MksComponent.Ecommodity)
public class US101 {
	
	@MksService(serviceName = MksServiceEnum.US101_EC_TURIB_NOTIFY_FIRST_DATE_OF_ISSUE)
	public SP createEcTuribNotifyFirstDateOfIssueCSV(SP spIn) throws KSPException {
		try {
			String fileName  = Services.GET_EC_TURIB_NOTIFY_FIRST_DATE_OF_ISSUE.getFilePrefix() + "_" + new MKKDateTime(true).toDateString() + KSPConstants.FILE_EXTENSION_XML;
			SP serviceResult = getEcTuribNotifyFirstDateOfIssue("");
			String xmlResult = serviceResult.convert2ServiceXml(SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO_LIST, "", true);

			FileUtil.writeTextToFile(fileName, xmlResult, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TURIB_SERVICE_RESULTS_PATH, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP getEcTuribNotifyFirstDateOfIssue(String isin) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select eid.isinMic.isin.isin,                     ");
			queryBuilder.append("          eid.lastDepositDate,                       ");
			queryBuilder.append("          min(eoe.instDate)                          ");
			queryBuilder.append("     from ECIsinDetail eid,                          ");
			queryBuilder.append("          ECOperationEntry eoe                       ");
			queryBuilder.append("    where eid.isinMic = eoe.isinMic                  ");
			queryBuilder.append("      and eoe.opType = 'E'                           ");
			queryBuilder.append("      and eid.lastDepositDate >= trunc(sysdate)      ");
		
			if (StringUtils.isNotBlank(isin)) 
				queryBuilder.append("  and eid.isinMic.isin.isin = :isin              ");
		
			queryBuilder.append(" group by eid.isinMic.isin.isin, eid.lastDepositDate ");
			queryBuilder.append(" order by eid.isinMic.isin.isin                      ");

			Query<Object[]> ecTuribNotifyFirstDateOfIssueQuery = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.isNotBlank(isin)) 
				ecTuribNotifyFirstDateOfIssueQuery.setParameter(QUERY_PARAM_ISIN, isin);

			List<Object[]> ecTuribNotifyFirstDateOfIssueList = ecTuribNotifyFirstDateOfIssueQuery.list();

			int index = 0;

			for (Object[] rowData : ecTuribNotifyFirstDateOfIssueList) {
				
				spOut.putTableCell(SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO, index, SERVICE_PARAM_ISIN, 			  String.valueOf(rowData[0])); // KIYMET KODU
				spOut.putTableCell(SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO, index, SERVICE_PARAM_LAST_DEPOSIT_DATE, MKKDateTimeUtil.formatAsMKKDate((Date) rowData[1])); // SON DEPOLAMA TARIHI
				spOut.putTableCell(SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO, index, SERVICE_PARAM_FIRST_ISSUE_DATE,  MKKDateTimeUtil.formatAsMKKDate((Date) rowData[2])); // ILK IHRAC TARIHI

				index++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
