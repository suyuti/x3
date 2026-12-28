package tr.com.mkk.ksp.account.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OWNER_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;

@Component(name = MksComponent.Account)
public class TH99WS {
		
	@MksService(serviceName = MksServiceEnum.GET_MEMBERS_BALANCE_LIST_FOR_EDEVLET)
	public SP getMembersForBalanceListWS(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			if(spIn.existsAndNotBlank(PARAM_KEY_QUERY_TYPE)){
				NotificationSimpleTemplate nt = new NotificationTemplateModel().findNotificationTemplateByTemplateCode("EDEVLET_TYPE_" + spIn.getAsString(PARAM_KEY_QUERY_TYPE));
				String text  = nt != null ? nt.getTemplate() : "";
				spOut.put(PARAM_KEY_TEXT, text);
			}
			else {
				String mernis = spIn.getAsString(PARAM_KEY_ACCOUNT_OWNER_MERNIS);
				return getMembersForAccountList(mernis);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public static SP getMembersForAccountList(String mernis) throws KSPException {
		PreparedStatement prepareStatement = null;
		Connection connection = null;
		ResultSet resultSet = null;
		SP spOut = new SP();
		try {
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			StringBuilder queryBuilder = new StringBuilder();
			
		
			queryBuilder.append("SELECT                                        ");                                     
			queryBuilder.append("  distinct                                    ");                                   
			queryBuilder.append("  m.MBR_ID,                                   ");                                 
			queryBuilder.append("  m.TITLE                                     ");                                   
			queryBuilder.append("FROM                                          ");                                     
			queryBuilder.append("  ACCOUNT_IDENTITIES ai,                      ");         
			queryBuilder.append("  ACCS_IN_MBRS aim,                           ");                  
			queryBuilder.append("  MEMBERS m,                                  ");                     
			queryBuilder.append("  INVESTORS i                                 ");                     
			queryBuilder.append("WHERE                                         ");                                       
			queryBuilder.append("  ai.RECORD_STATUS = 'A'                      ");                    
			queryBuilder.append("  AND m.RECORD_STATUS = 'A'                   ");                
			queryBuilder.append("  AND i.RECORD_STATUS = 'A'                   ");
			queryBuilder.append("  AND aim.RECORD_STATUS = 'A'                 ");                 
			queryBuilder.append("  AND ai.REGISTRY_NO_OID = i.OBJID            ");        
			queryBuilder.append("  AND m.OBJID = aim.MBR_ID_OID                ");              
			queryBuilder.append("  AND ai.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID  ");  
			queryBuilder.append("  AND i.MERNIS = ?                            ");                 
			queryBuilder.append("ORDER BY m.TITLE ASC , m.MBR_ID asc           ");
			
			
			prepareStatement = connection.prepareStatement(queryBuilder.toString());
			prepareStatement.setString(1, mernis);
			resultSet = prepareStatement.executeQuery();
			
			int index = 0;
			while (resultSet.next()) {
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_ID    , Tools.defaultEmptyIfNull(resultSet.getString(1)));
				spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TITLE    , Tools.defaultEmptyIfNull(resultSet.getString(2)));
				index++;
			}
			
			if(index == 0)
				throw new KSPException(ErrorConstants.TH101_errorCode, "Yatırım Hesabı Bulunmamaktadır.");	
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