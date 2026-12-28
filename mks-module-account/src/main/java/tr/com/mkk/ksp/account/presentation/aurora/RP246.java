
package tr.com.mkk.ksp.account.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

@Component(name = MksComponent.Account)
public class RP246 extends AbstractReport {

	public static String[] getParameters(SP spIn) throws CSException, KSPException {
		String[] parameterArray = new String[spIn.getSize("PARAMS")];
		for (int i = 0; i < spIn.getSize("PARAMS"); i++)
			parameterArray[i] = spIn.getAsString("PARAMS", i, "-1").toString();

		return parameterArray;
	}

	private static PreparedStatement assignStatementValues(PreparedStatement pstmt, String[] parameters) throws KSPException {
		try {
			for (int i = 0; i < parameters.length; i++) {
				pstmt.setString(i + 1, parameters[i]);
			}
			return pstmt;
		}
		catch (SQLException e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static PreparedStatement prepareStatement(Connection conn, SP spIn) throws KSPException {
		PreparedStatement pstmt = null;

		String[] parameterArray;
		try {
			parameterArray = getParameters(spIn);

			String sqlStr = spIn.getAsString("SQL_STR");
			pstmt = conn.prepareStatement(sqlStr);
			pstmt = assignStatementValues(pstmt, parameterArray);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return pstmt;
	}

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		String mbrIdOid = "";
		String csdAccOid = "";
		String date1 = bagIn.get("UPDATE_DATE1").toString();
		String date2 = bagIn.get("UPDATE_DATE2").toString();

		if (StringUtils.isEmpty(bagIn.get("REGISTRY_NO").toString()) && StringUtils.isEmpty(bagIn.get("MBR_ACC_NO").toString())) {
			if (StringUtils.isNotEmpty(date1)) {
				if (StringUtils.isNotEmpty(date2)) {
					long duration = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(date1), new MKKDateTime(date2));
					if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(date1), new MKKDateTime(date2)))
						ExceptionHandler.throwCSException("Değişiklik başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
					if (StringUtils.isEmpty(bagIn.get("REGISTRY_NO").toString()) && StringUtils.isEmpty(bagIn.get("MBR_ACC_NO").toString()))
						if (duration > 31)
							ExceptionHandler.throwCSException("Tarih Aralığı 1 aydan fazla olmamalıdır.");
				}
				else {
					ExceptionHandler.throwCSException("Değişiklik bitiş tarihi girilmelidir.");
				}
			}
			else {
				ExceptionHandler.throwCSException("Değişiklik başlangıç tarihi girilmelidir.");
			}
		}
		else {
			if (StringUtils.isNotEmpty(date1) && StringUtils.isNotEmpty(date2))
				if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(date1), new MKKDateTime(date2)))
					ExceptionHandler.throwCSException("Değişiklik başlangıç tarihi bitiş tarihinden küçük olmalıdır.");

		}

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		if (!bagIn.get("MBR_ID").toString().equals("")) {
			SP sp = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("MEMBER_ID", bagIn.get("MBR_ID").toString());
			sp = ServiceExecuter.executeInNewTx(sp);
			if (sp.existsKey("MBR_OID")) {
				mbrIdOid = sp.getAsString("MBR_OID");
				if (!mbrIdOid.equals(""))
					bagIn.put("MBR_OID", mbrIdOid);
				else
					ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");
			}
			else
				ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");

		}

		if (!bagIn.get("MBR_ACC_NO").toString().equals("")) {
			if (bagIn.get("MBR_ID").toString().equals(""))
				ExceptionHandler.throwCSException("Hesap numarası girildi ise üye kodu bilgisi de dolu olmalıdır.");
			SP sp = new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT).put("MEMBER_ID", bagIn.get("MBR_ID").toString()).put("ACC_NO",
					bagIn.get("MBR_ACC_NO").toString());
			sp = ServiceExecuter.executeInNewTx(sp);
			if (sp.existsKey("ACC_OID")) {
				csdAccOid = sp.getAsString("ACC_OID");
				if (!csdAccOid.equals("")) {
					bagIn.put("CSD_ACC_OID", csdAccOid);
				}
				else
					ExceptionHandler.throwCSException("Uyenin boyle bir hesabi bulunmamaktadir!");
			}
			else
				ExceptionHandler.throwCSException("Uyenin boyle bir hesabi bulunmamaktadir!");

		}

		strSql.append("SELECT /* RP246 SİCİL BİLGİLERİ DEĞİŞİKLİK (ÜYE) RAPORU*/  ");
		strSql.append("DISTINCT  TO_CHAR(IL.UPDATE_DATE,'DD/MM/YYYY') || ' ' ||UPDATE_TIME UPDATE_DATE, ");
		strSql.append("M.MESSAGE_ID, ");
		strSql.append("INV.REGISTRY_NO, ");
		strSql.append("DECODE(INV.GERCEK_TUZEL,'R',INV.FIRST_NAME||' '||INV.LAST_NAME,INV.TITLE) AD_SOYAD_UNVAN, ");
		strSql.append("case  when OP.OP_TYPE = 'TH64' then OP.OP_DESC ");
		strSql.append("when OP.OP_TYPE <> 'TH64' then DECODE (mf.msg_function, ");
		strSql.append("'UPDATE_INVESTOR_CONFIRM', 'TH40- Sicil Degisiklik', ");
		strSql.append("'MKK_UPDATE_INVESTOR_CONFIRM', 'TH41 Sicil Degisiklik MKK Onay',  op.op_desc ) end description, ");
		strSql.append(
				"DECODE (mf.msg_function,'UPDATE_INVESTOR_CONFIRM', 'TH40- Sicil Degisiklik','MKK_UPDATE_INVESTOR_CONFIRM', 'TH41 Sicil Degisiklik MKK Onay', op.op_desc) description, ");
		strSql.append("FM.VALUE UPDATED_FIELD, ");
		strSql.append(
				"case FM.VALUE when 'Mavi Kart' then decode(NVL ((SELECT lu.KEY_VALUE FROM inv_log_field_lookups lu WHERE     lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID AND lu.KEY_CODE = il.old_value), il.OLD_VALUE),1,'Evet','Hayır')  ");
		strSql.append(
				"else nvl ((select lu.KEY_VALUE from inv_log_field_lookups lu where lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID and lu.KEY_CODE = il.old_value), il.OLD_VALUE) end OLD_VALUE,");
		strSql.append(
				"case FM.VALUE when 'Mavi Kart' then decode (NVL ((SELECT lu.KEY_VALUE FROM inv_log_field_lookups lu WHERE lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID AND lu.KEY_CODE = il.new_value and lu.key_code = ''), il.NEW_VALUE),1,'Evet','Hayır') ");
		strSql.append(
				"else nvl ((select lu.KEY_VALUE from inv_log_field_lookups lu where lu.INV_LOG_FIELD_MAPPING_OID = fm.OBJID and lu.KEY_CODE = il.new_value), il.NEW_VALUE) end NEW_VALUE, ");
		strSql.append("MU.MBR_USERCODE ILETEN_KULLANICI,'' MBR_ACC_LIST, ");
		strSql.append("FM.SORT_ORDER ");
		strSql.append("FROM ");
		strSql.append("MEMBERS MBR, INVESTOR_LOGS IL, INVESTORS INV, ");
		strSql.append("ACCOUNT_IDENTITIES AI, ACCS_IN_MBRS AIM, MESSAGES M, ");
		strSql.append("INV_LOG_OPS OP, MSG_FUNCTIONS MF , INV_LOG_FIELD_MAPPINGS FM , MBR_USERS MU ");
		strSql.append("WHERE ");
		strSql.append("INV.OBJID = IL.REGISTRY_NO_OID ");
		strSql.append("AND IL.UPDATED_FIELD_OID = FM.OBJID ");
		strSql.append("AND M.OBJID = IL.MSG_ID_OID ");
		strSql.append("AND M.MSG_FUNCTION_OID = MF.OBJID ");
		strSql.append("AND AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		strSql.append("AND AI.REGISTRY_NO_OID = INV.OBJID ");
		strSql.append("AND AIM.MBR_ID_OID = MBR.OBJID ");
		strSql.append("AND IL.INV_LOG_OP_OID = OP.OBJID ");
		strSql.append("AND OP.RECORD_STATUS = 'A' ");
		strSql.append("AND AI.RECORD_STATUS = 'A' ");
		strSql.append("AND IL.RECORD_STATUS = 'A' ");
		strSql.append("AND FM.RECORD_STATUS = 'A' ");
		strSql.append("AND M.RECORD_STATUS = 'A' ");
		strSql.append("AND AIM.RECORD_STATUS = 'A' ");
		strSql.append(" AND MBR.RECORD_STATUS = 'A' ");

		strSql.append(" AND IL.APP_MBR_USERCODE_OID = MU.OBJID ");

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!"".equals(mbrId)) {
			strSql.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
			spOut.put("MBR_ID_FILTER", mbrId);
		}

		String mbrAccNo = bagIn.get("MBR_ACC_NO").toString();
		if (!"".equals(mbrAccNo)) {
			strSql.append("AND AIM.MBR_ACC_NO = ? ");
			strSql.append("AND AIM.CSD_ACC_ID_OID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", csdAccOid);
		}

		String updateDate1 = bagIn.get("UPDATE_DATE1").toString();
		String updateDate2 = bagIn.get("UPDATE_DATE2").toString();
		if (!updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND IL.UPDATE_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}

		String opType = bagIn.get("OP_TYPE").toString();
		if (!"".equals(opType)) {
			if ("TH40".equals(opType)) {
				strSql.append("AND MF.MSG_FUNCTION = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "UPDATE_INVESTOR_CONFIRM");
			}
			else if ("TH41".equals(opType)) {
				strSql.append("AND MF.MSG_FUNCTION = ? AND OP.OP_TYPE<>'TH64' ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "MKK_UPDATE_INVESTOR_CONFIRM");
			}
			else {
				strSql.append("AND OP.OP_TYPE LIKE ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType + "%");
			}
		}
		String regNo = bagIn.get("REGISTRY_NO").toString();
		if (!"".equals(regNo)) {
			strSql.append("AND INV.REGISTRY_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
		}

		strSql.append("ORDER BY MESSAGE_ID, UPDATE_DATE, REGISTRY_NO, FM.SORT_ORDER DESC ");

		spOut.put("SQL_STR", strSql.toString());

		return spOut;
	}

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		// Bu degiskenler uye sahiplerini ve yuzdelerini bulan servis sadece uye degistiginde cagrilmasini sagliyor
		String lastRegistry = "";
		String registryNo = "";
		String mbrAccListStr = "";

		try {
			String mbrIdFilter = sqlSP.getAsStringNotFound("MBR_ID_FILTER");
			String reportName = sqlSP.get("REPORT_NAME").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			result = pstmt.executeQuery();
			int row = 0;
			while (result.next()) {
				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5)
					break;

				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					String fieldValue = getFieldValue(result, reportField.getFieldName());
					bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				// Sadece uye degistiginde servis cagriliyor, cunku raporda uyeye gore gruplama var
				registryNo = result.getString("REGISTRY_NO");
				if (!lastRegistry.equals(registryNo)) {
					mbrAccListStr = getRegistryAccountsForMember(registryNo, mbrIdFilter);
					lastRegistry = registryNo;
				}

				bagOut.put("CORE_DATA", row, "MBR_ACC_LIST", StringUtils.removeEnd(mbrAccListStr, ", "));

				if (!(StringUtils.equals(sqlSP.get("CORE_ORGANIZATION_ID").toString(), KSPConstants.MKK_CODE)
						|| StringUtils.equals(sqlSP.get("CORE_ORGANIZATION_ID").toString(), AccountConstants.MEMBER_CODE_SPK)))
					if (!getIsMemberUser(result.getString("ILETEN_KULLANICI"), mbrIdFilter))
						bagOut.put("CORE_DATA", row, "ILETEN_KULLANICI", "");
				row++;
			}

			bagOut.put("REPORT_COUNT", String.valueOf(row));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return bagOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_ACCOUNT_CREATE_RP246ZIP_REPORT)
	public SP call_CREATE_ZIP_FILES(SP spIn) throws KSPException {
		SP bagOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sqlStr = "";

		// Bu degiskenler uye sahiplerini ve yuzdelerini bulan servis sadece uye degistiginde cagrilmasini sagliyor
		String lastRegistry = "";
		String registryNo = "";
		String mbrAccListStr = "";

		try {
			String mbrIdFilter = spIn.getAsStringNotFound("MBR_ID_FILTER");
			String reportName = spIn.get("REPORT_NAME").toString();
			String dataSource = spIn.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			sqlStr = spIn.existsAndNotEmpty("SQL_STR") ? spIn.getAsString("SQL_STR") : "";
			pstmt = JdbcUtil.prepareStatement(conn, spIn);
			if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") && !spIn.existsKey("IS_ONLINE")
			        && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
				pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
			}
			result = pstmt.executeQuery();
			int row = 0;
			while (result.next()) {
				if (row > reportInfo.getReportDefinition().getMaxZipRows())
					break;

				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					String fieldValue = getFieldValue(result, reportField.getFieldName());
					bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				// Sadece uye degistiginde servis cagriliyor, cunku raporda uyeye gore gruplama var
				registryNo = result.getString("REGISTRY_NO");
				if (!lastRegistry.equals(registryNo)) {
					mbrAccListStr = getRegistryAccountsForMember(registryNo, mbrIdFilter);
					lastRegistry = registryNo;
				}

				bagOut.put("CORE_DATA", row, "MBR_ACC_LIST", StringUtils.removeEnd(mbrAccListStr, ", "));

				if (!(StringUtils.equals(spIn.get("CORE_ORGANIZATION_ID").toString(), KSPConstants.MKK_CODE)
						|| StringUtils.equals(spIn.get("CORE_ORGANIZATION_ID").toString(), AccountConstants.MEMBER_CODE_SPK)))
					if (!getIsMemberUser(result.getString("ILETEN_KULLANICI"), mbrIdFilter))
						bagOut.put("CORE_DATA", row, "ILETEN_KULLANICI", "");
				row++;
			}

			bagOut.put("REPORT_COUNT", String.valueOf(row));
			bagOut.put("SQL_STR", sqlStr);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return bagOut;
	}

	public final static boolean getIsMemberUser(String userCode, String mbrId) throws KSPException {
		Session session = null;
		boolean isMemberUser = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select user from MbrUser as user,Member m   where user.mbrUsercode =:mbrUsercode and user.mbrIdOid = m.objid and m.mbrId = :mbrId ");
			query.setParameter("mbrUsercode", userCode);
			query.setParameter("mbrId", mbrId);

			List list = query.list();
			if (list.size() == 1) {
				isMemberUser = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return isMemberUser;
	}

	private final static String getRegistryAccountsForMember(String regNo, String mbrID) throws KSPException {
		SP spAccMembers = new SP();
		spAccMembers.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
		spAccMembers.put("CRI_REG_NO", regNo);
		spAccMembers.put("MBR_ID", mbrID);
		spAccMembers.put("INV_STAT", KSPConstants.HEPSI);
		spAccMembers = ServiceExecuter.executeInNewTx(spAccMembers);
		StringBuilder mbrAccBuilder = new StringBuilder();
		for (int i = 0; i < spAccMembers.getSize("LIST"); i++) {
			mbrAccBuilder.append(spAccMembers.getAsString("LIST", i, "MBR_ID"));
			mbrAccBuilder.append("-");
			mbrAccBuilder.append(spAccMembers.getAsString("LIST", i, "MBR_ACC_NO") + ", ");
		}

		return mbrAccBuilder.toString();
	}
}