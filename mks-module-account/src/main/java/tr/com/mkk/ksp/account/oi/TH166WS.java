package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_INVESTOR_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_NOTIFY_AGENCY;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_PORTFOLIO_VALUE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_SEC_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_TAX_IDENTITY_NO;

import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH166WS {
	
	// Service tag names
	private static final String SERVICE_NAMESPACE_PREFIX    = "ibl";
	private static final String TAG_NAME_INV_BALANCE_LIST	= "investorBalanceList";
	private static final String TAG_NAME_INV_BALANCE_DETAIL	= "investorBalanceDetail";

	
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_SGK_BALANCE_QUERY)
	public SP getInvestorBalanceListForSGK(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String mernis = spIn.getAsStringNotFound(PARAM_KEY_MERNIS);
			String taxNo  = spIn.getAsStringNotFound(PARAM_KEY_TAX_NO);
			
			if (StringUtils.isEmpty(mernis) && StringUtils.isEmpty(taxNo))
				throw new KSPException(ErrorConstants.US170_errorCode, "TCKN ya da VKN değerinden biri girilmiş olmalıdır.");

			SP invSP = new SP();
			invSP.put(PARAM_KEY_MERNIS, mernis);
			invSP.put(PARAM_KEY_TAX_NO, taxNo);
			invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_INFO);
			invSP = ServiceExecuter.execute(invSP);
			if (invSP.isEmpty())
				throw new KSPException(ErrorConstants.TM926_errorCode, "Bu TCKN/YKN veya VKN'ya ait yatırımcı bulunmamaktadır.");

			int th166DateParam = Integer.parseInt(CacheUtil.getGeneralParamValue("TH166_ISLEM_YAPILAN_GUN", "-1"));
			int veraDate = Integer.parseInt(MKKDateTimeUtil.addDays(th166DateParam).toString());

			SP invBalanceListSP = getInvestorBalanceList(veraDate, invSP);
			if (invBalanceListSP.isEmpty())
				throw new KSPException(ErrorConstants.TM758_errorCode, "İşlem yapılacak yatırımcıya ait hesap bilgisi bulunamamıştır. ");

			if (spIn.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE))
				return invBalanceListSP;
			
			String serviceXmlResult = invBalanceListSP.convert2ServiceXml(TAG_NAME_INV_BALANCE_LIST, SERVICE_NAMESPACE_PREFIX);
			spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public SP getInvestorBalanceList(int veraDate, SP invSP) throws KSPException {
		PreparedStatement prepareStatement = null;
		Connection connection = null;
		ResultSet resultSet = null;
		SP spOut = new SP();
		try {
			connection = JdbcUtil.getConnection(KSPConstants.VERADS);
			
			String invOid = invSP.getAsString(PARAM_KEY_INV_OID);
			String tckn   = invSP.getAsString(PARAM_KEY_MERNIS);
			String taxNo  = invSP.getAsString(PARAM_KEY_TAX_NO);
			String nameSurnameTitle = (invSP.getAsString(PARAM_KEY_FIRST_NAME) + ' ' + invSP.getAsString(PARAM_KEY_LAST_NAME) + ' ' + invSP.getAsString(PARAM_KEY_TITLE)).trim();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT M.MBR_ID, M.MBR_TITLE, ACC_BALANCE.MBR_ACC_NO, ACC_BALANCE.SEC_CLASS_CODE, ACC_BALANCE.SEC_CLASS_DESC, ACC_BALANCE.PORTFOLIO_VALUE ");
			queryBuilder.append("  FROM VERA.MEMBERS M,                                                                                        ");
			
			// Accounts with balance
			queryBuilder.append("    (SELECT /*+INDEX(B LI_BLNCS_ACC_02) LEADING(AI)*/                                                         ");
			queryBuilder.append("            AI.MBR_ACC_NO, AI.MBR_OID, SC.SEC_CLASS_CODE,  SC.SEC_CLASS_DESC,                                 ");
			queryBuilder.append("            SUM(BALANCE_ACC_OWNER * ACC_PARTNER_PCT * HK_CLOSING_PRICE_S2 / 100) PORTFOLIO_VALUE              ");
			queryBuilder.append("       FROM VERA.BALANCES_ACC B, VERA.ACCOUNT_IDENTITIES AI, VERA.SECURITY_PRICES SP, VERA.SEC_CLASSES SC     ");  
			queryBuilder.append("      WHERE B.DATE_OID       = SP.DATE_OID                                                                    ");
			queryBuilder.append("        AND B.ISIN_MIC_OID   = SP.ISIN_MIC_OID                                                                ");
			queryBuilder.append("        AND B.ACC_OID        = AI.ACC_OID                                                                     ");
			queryBuilder.append("        AND B.SEC_CLASS_OID  = SC.SEC_CLASS_OID                                                               ");
			queryBuilder.append("        AND AI.RECORD_STATUS = 'A'                                                                            ");
			queryBuilder.append("        AND B.DATE_OID       = ?                                                                              ");
			queryBuilder.append("        AND AI.INV_OID       = ?                                                                              ");
			queryBuilder.append("      GROUP BY AI.MBR_ACC_NO, AI.MBR_OID, AI.MBR_ACC_NO, SC.SEC_CLASS_CODE, SC.SEC_CLASS_DESC                 ");
			queryBuilder.append("     UNION ALL                                                                                                ");
			
			// Accounts without balance
			queryBuilder.append("     SELECT AI.MBR_ACC_NO, AI.MBR_OID, '' SEC_CLASS_CODE, '' SEC_CLASS_DESC, 0 PORTFOLIO_VALUE                ");
			queryBuilder.append("       FROM VERA.ACCOUNT_IDENTITIES AI                                                                        ");
			queryBuilder.append("      WHERE NOT EXISTS (SELECT /*+INDEX(B LI_BLNCS_ACC_02) LEADING(AI)*/ 1                                    ");
			queryBuilder.append("                          FROM VERA.BALANCES_ACC B                                                            ");
			queryBuilder.append("                         WHERE B.ACC_OID  = AI.ACC_OID                                                        ");
			queryBuilder.append("                           AND B.DATE_OID = ?)                                                                ");
			queryBuilder.append("        AND AI.RECORD_STATUS = 'A'                                                                            ");
			queryBuilder.append("        AND AI.INV_OID       = ? ) ACC_BALANCE                                                                ");

			// Main sql criteria
			queryBuilder.append(" WHERE ACC_BALANCE.MBR_OID = M.MBR_OID                                                                        ");
			queryBuilder.append(" ORDER BY MBR_ID, MBR_ACC_NO                                                                                  ");
			
			prepareStatement = connection.prepareStatement(queryBuilder.toString());
			prepareStatement.setInt(1, veraDate);
			prepareStatement.setString(2, invOid);
			prepareStatement.setInt(3, veraDate);
			prepareStatement.setString(4, invOid);
			resultSet = prepareStatement.executeQuery();
			
			int index = 0;
			while (resultSet.next()) {
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_IDENTITY_NUMBER    , tckn);
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_TAX_IDENTITY_NO    , taxNo);
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_INVESTOR_NAME_TITLE, nameSurnameTitle);
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_MEMBER_CODE        , resultSet.getString(1));
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_MEMBER_TITLE       , resultSet.getString(2));
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_NOTIFY_AGENCY      , resultSet.getString(2));
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_ACCOUNT_NO         , resultSet.getString(3));
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_SEC_CLASS_CODE     , resultSet.getString(4));
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_SEC_CLASS_DESC     , resultSet.getString(5));
				spOut.putTableCell(TAG_NAME_INV_BALANCE_DETAIL, index, SERVICE_KEY_PORTFOLIO_VALUE    , resultSet.getBigDecimal(6).setScale(2, RoundingMode.HALF_UP));
				
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(connection, prepareStatement, resultSet);
		}

		return spOut;
	}
}