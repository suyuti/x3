package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_FOREIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_YONETICISI;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.Isin;


@Component(name = MksComponent.Account)
public class TH210 {
	
	@MksService(serviceName = MksServiceEnum.IS_FOREIGN_RESIDENT_INVESTOR)
	public SP isForeignResidentInvestor(SP spin) throws KSPException {
		Session session=null;
		SP spout=new SP();
		try {
			
			session = HibernateUtil.getSession();
			StringBuilder sqlStr = new StringBuilder();
			String registryNo = spin.getAsStringNotFound(PARAM_KEY_INVESTOR_REGISTRY_NO);

			sqlStr.append(" SELECT                                            ");
			sqlStr.append("        CNT.COUNTRY_CODE ULKEKODU                  ");
			sqlStr.append(" FROM                                              ");
			sqlStr.append("        ADDRESSES ADRS,                            ");
			sqlStr.append("        INVESTORS INV,                             ");
			sqlStr.append("        COUNTRIES CNT                              ");
			sqlStr.append(" WHERE                                             ");
			sqlStr.append("        INV.RECORD_STATUS = 'A'                    ");
			sqlStr.append("        AND ADRS.RECORD_STATUS = 'A'               ");
			sqlStr.append("        AND CNT.RECORD_STATUS = 'A'                ");
			sqlStr.append("        AND ADRS.REGISTRY_NO_OID = INV.OBJID       ");
			sqlStr.append("        AND ADRS.COUNTRY_CODE = CNT.COUNTRY_CODE   ");
			sqlStr.append("        AND ADRS.ADDRESS_CLASS = 'I'               ");
			sqlStr.append("        AND INV.REGISTRY_NO =:registryNo           ");
			sqlStr.append("        AND ROWNUM <= 1                            ");

			@SuppressWarnings("unchecked")
			Query<Object> queryList = session.createSQLQuery(sqlStr.toString());

			queryList.setParameter("registryNo", registryNo);
			List<Object> list = queryList.list();

			if (list.isEmpty())
				throw new KSPException(ErrorConstants.TM994_errorCode, "Sicil Bulunamadı.");

			String countryCode = Tools.defaultEmptyIfNull(list.get(0));

			spout.put(PARAM_KEY_IS_FOREIGN, StringUtils.equals(countryCode, PARAM_KEY_TR) ? Boolean.FALSE.toString() : Boolean.TRUE.toString());

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return spout;
	}
	
	@MksService(serviceName = MksServiceEnum.FOREIGN_RESIDENT_INVESTOR_BALANCE)
	public SP foreignResidentInvestorBalance(SP spin) throws KSPException {

		PreparedStatement prepareStatement = null;
		Connection connection = null;
		ResultSet resultSet = null;
		Session session = null;
		SP spout = new SP();
		try {
			MKKDateTime processDate = new MKKDateTime(spin.getAsString(PARAM_KEY_PROCESS_DATE));
			String memberCode = spin.getAsString(PARAM_KEY_MEMBER_CODE);
			String isin = spin.getAsString(PARAM_KEY_ISIN);
			String addDefCode = spin.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
			String balSecTypes = CacheUtil.getGeneralParamByKeyCode("OPER_ABR_BAL_SEC_TYPES", "'F53','F55'").getKeyValue();
			String sqlHint = CacheUtil.getGeneralParamByKeyCode("TH210_BALANCES_HINT", "").getKeyValue();
			MKKDateTime today = new MKKDateTime(true);
			Boolean currentBalance = false;
			Boolean lastSevenDayBalance = false;
			Boolean veraBalance = false;

			if (MKKDateTimeUtil.isAfterDate(processDate, today))
				throw new KSPException(ErrorConstants.TM05_errorCode,"processDate alanı günün tarihinden daha büyük olamaz");

			if (MKKDateTimeUtil.isEqualsDate(processDate, today))
				currentBalance = true;
			else if (MKKDateTimeUtil.getTotalDaysBetweenTwoDate(processDate, today) <= 7)
				lastSevenDayBalance = true;
			else
				veraBalance = true;

			if (StringUtils.isNotBlank(addDefCode) && new SecAdditionalDefModel().findByAddDefCode(addDefCode) == null)
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.");

			Member memberItem = new MemberModel().findByMbrId(memberCode);
			if (memberItem == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");

			AccountUtil.accessControlAskForPrivilage(
							spin.getAsString(PARAM_KEY_SENDER),
							memberCode,
							spin.getAsString(PARAM_KEY_TYPE),
							spin.getAsString(PARAM_KEY_PURPOSE));

			SP isinSP = ServiceExecuter.execute(
							new SP().put(PARAM_KEY_ISIN, isin).setServiceName(MksServiceEnum.SECURITIES_GET_ISIN));

			if (!isinSP.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");

			session = HibernateUtil.getSession();
			StringBuilder sqlStr = new StringBuilder();

			if (!StringUtils.equals(isinSP.getAsStringNotFound(PARAM_KEY_KIYMET_YONETICISI), memberCode))
				throw new KSPException(ErrorConstants.Y353_errorCode,
								"memberCode alanında gönderilen değer; kıymetin (isin) portföy saklamacı kurum kodu olmalıdır");

			connection = JdbcUtil.getConnection(Boolean.TRUE.equals(veraBalance) ? KSPConstants.VERADS : KSPConstants.RAPORDS);

			if(Boolean.FALSE.equals(veraBalance))
			{
				sqlStr.append("SELECT " + sqlHint);
				sqlStr.append("    M.MIC MIC,                               ");
				sqlStr.append("    SAD.ADD_DEF_CODE ,                       ");
				sqlStr.append("    SUM (B.BALANCE)                          ");
				sqlStr.append(" FROM                                        ");
				sqlStr.append("    ADDRESSES ADRS,                          ");
				sqlStr.append("    INVESTORS INV,                           ");
				sqlStr.append("    ACCOUNT_IDENTITIES AI ,                  ");
				sqlStr.append("    BALANCES B ,                             ");
				sqlStr.append("    ISINS_MICS IM,                           ");
				sqlStr.append("    ISINS I ,                                ");
				sqlStr.append("    MICS M ,                                 ");
				sqlStr.append("    SEC_ADDITIONAL_DEFS SAD                  ");
				sqlStr.append(" WHERE                                       ");
				sqlStr.append("    INV.RECORD_STATUS = 'A'                  ");
				sqlStr.append("    AND ADRS.RECORD_STATUS = 'A'             ");
				sqlStr.append("    AND AI.RECORD_STATUS = 'A'               ");
				sqlStr.append("    AND B.RECORD_STATUS = 'A'                ");
				sqlStr.append("    AND IM.RECORD_STATUS = 'A'               ");
				sqlStr.append("    AND I.RECORD_STATUS = 'A'                ");
				sqlStr.append("    AND M.RECORD_STATUS = 'A'                ");
				sqlStr.append("    AND SAD.RECORD_STATUS = 'A'              ");
				sqlStr.append("    AND ADRS.REGISTRY_NO_OID = INV.OBJID     ");
				sqlStr.append("    AND INV.OBJID = AI.REGISTRY_NO_OID       ");
				sqlStr.append("    AND AI.CSD_ACC_ID_OID = B.CSD_ACC_ID_OID ");
				sqlStr.append("    AND B.ISIN_MIC_OID = IM.OBJID            ");
				sqlStr.append("    AND IM.ISIN_OID = I.OBJID                ");
				sqlStr.append("    AND IM.MIC_OID = M.OBJID                 ");
				sqlStr.append("    AND B.ADD_DEF_CODE_OID = SAD.OBJID       ");
				sqlStr.append("    AND I.ISIN = ?                           ");
				sqlStr.append("    AND I.KIYMET_YONETICISI = ?              ");
				sqlStr.append("    AND ADRS.ADDRESS_CLASS = 'I'             ");
				sqlStr.append("    AND I.DET_CLASS_CODE IN (");
				sqlStr.append(balSecTypes);
				sqlStr.append("    )                                        ");
				sqlStr.append("    AND ADRS.COUNTRY_CODE != 'TR'            ");

				if (!StringUtils.equals(addDefCode, ""))
					sqlStr.append("    AND SAD.ADD_DEF_CODE =?              ");

				if (Boolean.TRUE.equals(lastSevenDayBalance)) {
					sqlStr.append(" AND B.BAL_TARIH<=TO_DATE(?,'YYYYMMDD') ");
					sqlStr.append(" AND VALID_UNTIL>TO_DATE(?,'YYYYMMDD')  ");
				}
				if (Boolean.TRUE.equals(currentBalance))
					sqlStr.append(" AND B.IS_LAST='E'                       ");
				else
					sqlStr.append(" AND B.IS_LAST IN ('E','H')              ");

				sqlStr.append("GROUP BY                                     ");
				sqlStr.append("    M.MIC ,                                  ");
				sqlStr.append("    SAD.ADD_DEF_CODE                         ");
				
			}
			else {
				sqlStr.append(" SELECT IM.MIC,                       ");
				sqlStr.append("        ADD_DEF_CODE,                 ");
				sqlStr.append("        SUM (BALANCE_INV) BALANCE_INV ");
				sqlStr.append("  FROM VERA.AGG_INVESTORS_06 A,       ");
				sqlStr.append("       VERA.ISINS_MICS IM             ");
				sqlStr.append(" WHERE IM.ISIN = ?                    ");
				sqlStr.append("   AND IM.KIYMET_YONETICISI = ?       ");
				
				if (!StringUtils.equals(addDefCode, ""))
					sqlStr.append(" AND A.ADD_DEF_CODE = ? ");

				sqlStr.append(" AND DATE_OID = ? ");
				sqlStr.append(" AND A.ISIN_MIC_OID = IM.ISIN_MIC_OID ");
				sqlStr.append(" AND SEC_TYPE_CODE IN ( ");
				sqlStr.append(balSecTypes);
			    sqlStr.append(")                                     ");
				sqlStr.append(" AND ADRS_COUNTRY_OID != 'TR' ");
				sqlStr.append(" GROUP BY ");
				sqlStr.append(" IM.MIC, ");
				sqlStr.append(" ADD_DEF_CODE ");				
			}
			
			prepareStatement = connection.prepareStatement(sqlStr.toString());

			int paramIndex = 1; 
			
			prepareStatement.setString(paramIndex++, isin);
			prepareStatement.setString(paramIndex++, memberCode);

			if (!StringUtils.equals(addDefCode, ""))
				prepareStatement.setString(paramIndex++, addDefCode);

			if (Boolean.TRUE.equals(lastSevenDayBalance)) {
				
				prepareStatement.setString(paramIndex++, processDate.toDateString());
				prepareStatement.setString(paramIndex++, processDate.toDateString());
			}
			
			if (Boolean.TRUE.equals(veraBalance)) {		
				prepareStatement.setString(paramIndex++, processDate.toDateString());
			}

			resultSet = prepareStatement.executeQuery();
			int index = 0;
			if (!resultSet.isBeforeFirst())
				throw new KSPException(ErrorConstants.BS040_errorCode, " Kayıt bulunamamıştır.");

			while (resultSet.next()) {
				spout.put(PARAM_KEY_TABLE, index, PARAM_KEY_MIC, resultSet.getString(1));
				spout.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADD_DEF_CODE, resultSet.getString(2));
				spout.put(PARAM_KEY_TABLE, index, PARAM_KEY_AMOUNT, resultSet.getString(3));
				index++;
			}

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return spout;
	}
}
