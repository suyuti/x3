package tr.com.mkk.ksp.income.presentation.aurora;

import static tr.com.mkk.ksp.income.internal.IncomeConstants.COMM_TYPE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.COMM_TYPE_MEMBER;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.FUNCTION_CODE;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.MOUNTH;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.STORAGE_PERIOD;
import static tr.com.mkk.ksp.income.internal.IncomeConstants.YEAR;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;

public class GE200AU extends AuroraScreenUI {

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_COMM_REPORT_ENTRY)
	public static CSBag getCommReportInformation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			SP spIn = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.COMM_DIFF_ADJUSTMENT_ENTRY);
			
			String commType 	 = 	inBag.get(COMM_TYPE).toString();
			String funcCode 	 =	inBag.get(FUNCTION_CODE).toString();
			String storagePeriod = 	inBag.get(STORAGE_PERIOD).toString();
			String mounth 		 =  inBag.get(MOUNTH).toString();
			String year 		 =  inBag.get(YEAR).toString();
			String date 		 =  "";
			
			if (commType.equals(COMM_TYPE_MEMBER)) {
				date = year + mounth;
				int day = (MKKDateTimeUtil.getMaxDayOfMonthValue(new MKKDateTime(date + "01")));
				storagePeriod = Integer.toString(day) + "." + mounth + "." + year; 
			}
			
			validate(storagePeriod, funcCode, commType); 
			
			spIn.put(STORAGE_PERIOD, storagePeriod);
			spIn.put(FUNCTION_CODE,  inBag.get(FUNCTION_CODE).toString());
			spIn.put(COMM_TYPE, 	 inBag.get(COMM_TYPE).toString());
			spIn.put(MOUNTH, 		 inBag.get(MOUNTH).toString());
			spIn.put(YEAR, 			 inBag.get(YEAR).toString());
			spIn.setServiceName(MksServiceEnum.INCOME_SAVE_COMM_REPORT_ENTRY);
			ServiceExecuter.execute(spIn);
			
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID) + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e){
			handleException(e);
		}
		
		return outBag;
	}
	
	private static void validate(String storagePeriod, String funcCode, String commType) throws KSPException {
		
		try {
			StringBuilder queryBuilder = new StringBuilder();
			Session session = HibernateUtil.getSession();
			String dateType = "";
			
			if (commType.equals(IncomeConstants.COMM_TYPE_ACCOUNT))
				dateType = "storagePeriod";
			else if (commType.equals(COMM_TYPE_MEMBER)) 
				dateType = "valorTar";
			
			queryBuilder.append(" SELECT 1 							      	  		");
			queryBuilder.append("   FROM IncomeCommReportEntry AS icre    	  		");
			queryBuilder.append("  WHERE icre.opStat   = :opStat 		  	  		");
			queryBuilder.append("    AND icre.funcCode = :funcCode		  	 	 	");
			queryBuilder.append("    AND icre.commType = :commType			  		");
			queryBuilder.append("    AND icre." + dateType + " = :storagePeriod   	");
			queryBuilder.append("    AND icre.recordStatus = :recordStatus	  		");
			
			@SuppressWarnings("unchecked")
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, IncomeConstants.OP_STAT_GR);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_FUNC_CODE, funcCode);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_COMM_TYPE, commType);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_STORAGE_PERIOD, storagePeriod);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS, KSPConstants.STATUS_ACTIVE);

			List<Object[]> incomeCommList = query.list();
			
			if (!incomeCommList.isEmpty())
				throw new KSPException(ErrorConstants.GE068_errorCode, "GR Durumunda Kayıt Olamaz.");

			if (StringUtils.isBlank(storagePeriod) || StringUtils.isBlank(commType) || StringUtils.isBlank(funcCode)) 
				throw new KSPException(ErrorConstants.GE069_errorCode, "Boş alan bırakılamaz.");
		} 
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}