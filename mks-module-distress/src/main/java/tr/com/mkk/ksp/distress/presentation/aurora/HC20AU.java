package tr.com.mkk.ksp.distress.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO_OID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.distress.internal.DistressConstants;

@Component(name = MksComponent.Distress)
public class HC20AU extends AuroraScreenUI implements KSPConstants, ErrorConstants  {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC20_GET_DIST_BALANCE_LIST)
	public static CSBag getDistBalanceList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String registryNo = inBag.get(PARAM_KEY_REGISTRY_NO).toString();
			if(StringUtils.isBlank(registryNo))
				ExceptionHandler.throwCSException("Sicil bilgisi zorunludur.");
			
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			invSp.put(PARAM_KEY_CRI_REG_NO, registryNo);
			invSp = ServiceExecuter.execute(invSp);
			if (invSp.isEmpty())
				throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");
						
			String registryNoOid = invSp.getAsString(PARAM_KEY_INV_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT DL.REFERENCE_NO, INV.REGISTRY_NO, M.MBR_ID, AIM.MBR_ACC_NO, SA.SUB_ACC_CODE, MIC.MIC, I.ISIN, SAD.ADD_DEF_DESC, DB.AMOUNT");
			queryBuilder.append("  FROM DIST_LISTS DL, DIST_BALANCES DB, INVESTORS INV, ACCS_IN_MBRS AIM, MEMBERS M,                                             ");
			queryBuilder.append("       SUB_ACCOUNTS SA, ISINS_MICS IM, ISINS I, MICS MIC, SEC_ADDITIONAL_DEFS SAD,                                              ");
			queryBuilder.append("      (SELECT INV_REG_NO_OID, DB.DIST_LIST_OID, DB.ISIN_MIC_OID, DB.ADD_DEF_CODE_OID, COUNT(*)                                  ");
			queryBuilder.append("         FROM DIST_LISTS DL, DIST_BALANCES DB                                                                                   ");
			queryBuilder.append("        WHERE DB.DIST_LIST_OID = DL.OBJID                                                                                       ");
			queryBuilder.append("          AND DL.RECORD_STATUS = 'A'                                                                                            ");
			queryBuilder.append("          AND DB.RECORD_STATUS = 'A'                                                                                            ");
			queryBuilder.append("     GROUP BY INV_REG_NO_OID, DB.DIST_LIST_OID, DB.ISIN_MIC_OID, DB.ADD_DEF_CODE_OID                                            ");
			queryBuilder.append("       HAVING COUNT(*) > 1) BL                                                                                                  ");
			queryBuilder.append(" WHERE BL.DIST_LIST_OID       = DL.OBJID                                                                                        ");
			queryBuilder.append("   AND BL.ADD_DEF_CODE_OID    = SAD.OBJID                                                                                       ");
			queryBuilder.append("   AND BL.ISIN_MIC_OID        = IM.OBJID                                                                                        ");
			queryBuilder.append("   AND BL.INV_REG_NO_OID      = INV.OBJID                                                                                       ");
			queryBuilder.append("   AND DB.DIST_LIST_OID       = DL.OBJID                                                                                        ");
			queryBuilder.append("   AND DB.ISIN_MIC_OID        = BL.ISIN_MIC_OID                                                                                 ");
			queryBuilder.append("   AND IM.ISIN_OID            = I.OBJID                                                                                         ");
			queryBuilder.append("   AND IM.MIC_OID             = MIC.OBJID                                                                                       ");
			queryBuilder.append("   AND DL.FROM_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID                                                                              ");
			queryBuilder.append("   AND DL.FROM_MBR_ID_OID     = M.OBJID                                                                                         ");
			queryBuilder.append("   AND DL.FROM_SUB_ACC_ID_OID = SA.OBJID                                                                                        ");
			queryBuilder.append("   AND INV.RECORD_STATUS      = 'A'                                                                                             ");			
			queryBuilder.append("   AND AIM.RECORD_STATUS      = 'A'                                                                                             ");
			queryBuilder.append("   AND SA.RECORD_STATUS       = 'A'                                                                                             ");
			queryBuilder.append("   AND IM.RECORD_STATUS       = 'A'                                                                                             ");
			queryBuilder.append("   AND I.RECORD_STATUS        = 'A'                                                                                             ");
			queryBuilder.append("   AND MIC.RECORD_STATUS      = 'A'                                                                                             ");
			queryBuilder.append("   AND M.RECORD_STATUS        = 'A'                                                                                             ");
			queryBuilder.append("   AND INV.OBJID              = :registryNoOid                                                                                  ");
			queryBuilder.append(" ORDER BY 1                                                                                                                     ");
			
			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REGISTRY_NO_OID, registryNoOid);
			
			List<Object[]> resultList = query.list();

			// Sorunlu bakiye yok
			if(resultList.isEmpty()) {
				createScreenMessage(outBag, "İlgili sicile ait sorunlu haciz alt bakiyesi bulunmamaktadır.");
				return outBag;
			}
			
			int index = 0;
			for (Object[] rowValue : resultList) {
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_REFERENCE    , Tools.defaultEmptyIfNull(rowValue[0]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_REGISTRY_NO  , Tools.defaultEmptyIfNull(rowValue[1]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MBR_ID       , Tools.defaultEmptyIfNull(rowValue[2]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MBR_ACC_NO   , Tools.defaultEmptyIfNull(rowValue[3]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_SUB_ACC_CODE , Tools.defaultEmptyIfNull(rowValue[4]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_MIC          , Tools.defaultEmptyIfNull(rowValue[5]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_ISIN         , Tools.defaultEmptyIfNull(rowValue[6]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_ADD_DEF_CODE , Tools.defaultEmptyIfNull(rowValue[7]));
				outBag.put(PARAM_KEY_BALANCE_LIST, index, PARAM_KEY_BALANCE      , Tools.defaultEmptyIfNull(rowValue[8]));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC20_FIX_DIST_BALANCES)
	public static CSBag fixDistBalances(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP messageSP  = createMessage(inBag, HACIZ_ISLEMLERI, DistressConstants.HC20_PURPOSE);
			
			SP serviceSP  = new SP();
			serviceSP.put(PARAM_KEY_REGISTRY_NO    , inBag.get(PARAM_KEY_REGISTRY_NO).toString());
			serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			serviceSP.setServiceName(MksServiceEnum.MKK_HC20_FIX_INV_DIST_BALANCES);
			ServiceExecuter.execute(serviceSP);
			
			createSuccessScreenMessage(outBag, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}