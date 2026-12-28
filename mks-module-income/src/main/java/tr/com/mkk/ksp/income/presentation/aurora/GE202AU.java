package tr.com.mkk.ksp.income.presentation.aurora;


import static tr.com.mkk.ksp.income.internal.IncomeConstants.COMM_TYPE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.FUNCTION_CODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.PROCESS_APPROVE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.PROCESS_CANCEL;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.STORAGE_PERIOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.income.internal.IncomeConstants;


public class GE202AU extends AuroraScreenUI{

	/**
	 * ÜYE BAZINDA 	 -----> COMM_TYPE = U 
	 * HESAP BAZINDA -----> COMM_TYPE = H 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_LOAD_COMM_REP_ENTRIES)
	public static CSBag getIncomeCommRepEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.COMM_DIFF_ADJUSTMENT_APPROVE);
			
			String commType = inBag.get(COMM_TYPE).toString();
			outBag = getIncomeEntryCommReportList(KSPConstants.OP_STAT_GIRIS, commType);
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_UPDATE_COMM_REPORT)
	public static CSBag updateCommRepEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			
			SP spIn = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.COMM_DIFF_ADJUSTMENT_APPROVE);
			
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			
			String processType = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
			
			if (processType.equals(PROCESS_APPROVE))
				spIn.setServiceName(MksServiceEnum.INCOME_UPDATE_FUNC_TYPE_APPROVE);
			else if (processType.equals(PROCESS_CANCEL))
				spIn.setServiceName(MksServiceEnum.INCOME_UPDATE_FUNC_TYPE_CANCEL);
			
			ServiceExecuter.execute(spIn);
			
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID) + " Referans Numarası ile Kaydedilmiştir.");
		}
		
		catch (Exception e){
			handleException(e);
		}
		
		return outBag;
	}
	
	private static CSBag getIncomeEntryCommReportList(String opStat, String commType) throws CSException{
		CSBag outBag = new CSBag();
		
		try {
			
			StringBuilder queryBuilder = new StringBuilder();
			Session session = HibernateUtil.getSession();
			
			queryBuilder.append(" SELECT icre.funcCode, 								");
			queryBuilder.append(" 	CASE 												");
			queryBuilder.append("		WHEN :commType = 'H' THEN icre.storagePeriod 	"); 
			queryBuilder.append("		WHEN :commType = 'U' THEN icre.valorTar 		"); 
			queryBuilder.append("		ELSE NULL 										");
			queryBuilder.append("	END, 												");
			queryBuilder.append("	icre.objid 											");
			queryBuilder.append("  FROM IncomeCommReportEntry AS icre 					");
			queryBuilder.append("  WHERE icre.opStat = :opStat 							");
			queryBuilder.append("	AND icre.commType = :commType 						");

			@SuppressWarnings("unchecked")
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_COMM_TYPE, commType);
			
			List<Object[]> incomeReportEntriesList = query.list();
			
			for (int i = 0; i < incomeReportEntriesList.size(); i++) {
				
				Object[] obj = incomeReportEntriesList.get(i);
				
				outBag.put(PARAM_KEY_TABLE, i, FUNCTION_CODE, obj[0].toString());
				outBag.put(PARAM_KEY_TABLE, i, STORAGE_PERIOD, obj[1].toString());
				outBag.put(PARAM_KEY_TABLE, i, KSPParameterConstants.PARAM_KEY_OBJID, obj[2].toString());
			}
			
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
}
	
}