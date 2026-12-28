package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPConstants.KIYMET_BAKIYESININ_CIKIS_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KIYMET_BAKIYESININ_GIRIS_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_TM50_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_TM50_OLD_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_DATE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM142 {
	

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM142_KF_TO_KN)
	public SP updateSecurityEntryForIsKapCheck(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			String msgOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			
			SP failNotifSP 		= new SP();
			SP successNotifSP	= new SP();
			failNotifSP.put(PARAM_KEY_MESSAGE_OID, msgOid);

			int errorCount   			= 0;
			int orderIndex   			= 0;
			int successCount 			= 0;
			String knAddDefOid			= SecuritiesUtil.getAddDefOid(SecuritiesConstants.ADD_DEF_CODE_KN);
			String gpTM142EndDate		= CacheUtil.getGeneralParamByKeyCode(SecuritiesConstants.GP_TM142_RESTRICTION_END_DATE, "1095").getKeyValue();
			SP serviceSP 				= new SP();
			
			List<Object[]> balanceList 	= getBalanceList(gpTM142EndDate);
			for(Object[] object : balanceList) {
				orderIndex++;
				
				String isinMicOid 		= Tools.defaultEmptyIfNull(object[4]);
				String isin 			= SecuritiesUtil.getIsinByIsinMicOid(isinMicOid).getIsin();
				String mbrIdOid 		= Tools.defaultEmptyIfNull(object[9]);
				String balanceOid		= Tools.defaultEmptyIfNull(object[0]);
				String addDefCodeOid 	= Tools.defaultEmptyIfNull(object[3]);

				failNotifSP.put(PARAM_KEY_ISIN, 			isin);
				failNotifSP.put(PARAM_KEY_MBR_OID,			mbrIdOid);
				failNotifSP.put(PARAM_KEY_ISIN_MIC_OID, 	isinMicOid);
				failNotifSP.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);
				failNotifSP.put(PARAM_KEY_BALANCE_OID,		balanceOid);
				
				try {
					serviceSP.put(PARAM_KEY_AMOUNT, 				Tools.defaultEmptyIfNull(object[5])	);
					serviceSP.put(PARAM_KEY_MBR_OID, 				mbrIdOid							);
					serviceSP.put(PARAM_KEY_ACC_OID, 				Tools.defaultEmptyIfNull(object[1])	);
					serviceSP.put(PARAM_KEY_MSG_TYPE, 				KSPConstants.KIYMET_TANIMLAMA		);
					serviceSP.put(PARAM_KEY_BALANCE_OID, 			balanceOid							);
					serviceSP.put(PARAM_KEY_MESSAGE_OID, 			msgOid								);
					serviceSP.put(PARAM_KEY_ISIN_MIC_OID,			isinMicOid							); 
					serviceSP.put(PARAM_KEY_SUB_ACCOUNT_OID, 		Tools.defaultEmptyIfNull(object[2])	);
					serviceSP.put(PARAM_KEY_MKK_TM50_INST_CODE,     KIYMET_BAKIYESININ_GIRIS_TALIMATI 	);
					serviceSP.put(PARAM_KEY_OLD_ADD_DEF_CODE_OID, 	addDefCodeOid						);
					serviceSP.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID, 	knAddDefOid							);
					serviceSP.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID, 	knAddDefOid							);
					serviceSP.put(PARAM_KEY_MKK_TM50_OLD_INST_CODE, KIYMET_BAKIYESININ_CIKIS_TALIMATI 	);
					
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50_INSTANT);

					ServiceExecuter.executeInNewTx(serviceSP);	
					
					successCount++;
					
					successNotifSP.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ISIN, isin);
				
				}catch (Exception e) {
					errorCount++;
					
					MkkLogger.log(MkkLevel.WARN, "TM142 An error occured while processing record with balance objid : " + balanceOid, e);
					SecuritiesUtil.makeNotification(failNotifSP, SecuritiesConstants.PURPOSE_TM142_BALANCE_KF_TO_KN_FAIL, orderIndex, e, true);				
				}
			}
			
			if(successCount > 0)
				SecuritiesUtil.makeNotification(successNotifSP, SecuritiesConstants.PURPOSE_TM142_BALANCE_KF_TO_KN, 1, null, false);
			
			spOut.put(PARAM_KEY_RUN_DETAIL, String.format("TM142 >> Başarılı: %d, Hatalı: %d", successCount, errorCount));

			// ********************************
			
			orderIndex		= 0;
			successCount	= 0;
			successNotifSP.clear();
						
			List<String> isinList = getIsinList(gpTM142EndDate);
			for(String isin : isinList) {
				try {
					orderIndex++;
					successNotifSP.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ISIN, isin);
					successCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "TM142 An error occurred not converted isin : " + isin, e);
				}
			}
			
			if(successCount > 0)
				SecuritiesUtil.makeNotification(successNotifSP, SecuritiesConstants.PURPOSE_TM142_NOT_CONVERTED_ISIN, 1, null, false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * @param endDate
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private List<Object[]> getBalanceList(String endDate) throws KSPException {
		List<Object[]> objectList = null;
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append(" select *                                                                          			");
			queryBuilder.append("   from BALANCES b                                                                  			");
			queryBuilder.append("  where b.isin_mic_oid in       				                                        		");
			queryBuilder.append("                        ( 																		");
			queryBuilder.append("                          select OBJID       				                    				");
			queryBuilder.append("                            from																");
			queryBuilder.append("                            	  (																");
			queryBuilder.append("                            	  	  select pon.PUB_PROCESS_DATE, im.OBJID 					");
			queryBuilder.append("                            	  		from ISINS i, 											");
			queryBuilder.append("                                            PUBOFF_NOTIFIES pon, 								");
			queryBuilder.append("											 ISINS_MICS im										");
			queryBuilder.append("                                      where pon.ISIN_MIC_OID = im.OBJID 						");
			queryBuilder.append("                                        and i.OBJID = im.ISIN_OID 								");
			queryBuilder.append("                             			 and pon.OP_CODE IN ('KO', 'ON')						");
			queryBuilder.append("                             			 and pon.OP_TYPE = 'H' 									");
			queryBuilder.append("                             			 and i.PROJECT_START_DATE = TRUNC(SYSDATE-(:endDate))	");
			queryBuilder.append("                             			 and i.PROJECT_START_DATE IS NOT NULL 					");
			queryBuilder.append("                             			 and i.RECORD_STATUS = 'A' 								");
			queryBuilder.append("                             			 and pon.RECORD_STATUS = 'A' 							");
			queryBuilder.append("                             			 and im.RECORD_STATUS = 'A' 							");
			queryBuilder.append("                               	group by pon.PUB_PROCESS_DATE, im.OBJID 					");
			queryBuilder.append("                            	  )																");
			queryBuilder.append("                        group by OBJID															");
			queryBuilder.append("                          having count(*) = 1													");
			queryBuilder.append("                        ) 																		");
			queryBuilder.append("    and b.is_last = 'E'													            		");
			queryBuilder.append("    and b.balance >  0																			");
			queryBuilder.append("    and b.RECORD_STATUS = 'A'																	");
			queryBuilder.append("    and b.ADD_DEF_CODE_OID =  																	");
			queryBuilder.append("                          (   																	");
			queryBuilder.append("                          	 select objid  														");
			queryBuilder.append("                              from SEC_ADDITIONAL_DEFS sad 									");
			queryBuilder.append("                             where sad.add_def_code = 'KF'   									");
			queryBuilder.append("    							and sad.RECORD_STATUS = 'A'  									");
			queryBuilder.append("                          )   																	");

			
			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_END_DATE, endDate);
			objectList = query.list();	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return objectList;
	}
	
	/**
	 * @param endDate
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private List<String> getIsinList(String endDate) throws KSPException {
		List<String> isinList = null;
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select ISIN 	                                          				");
			queryBuilder.append("     from 																	");
			queryBuilder.append("     	   (																");
			queryBuilder.append("     	      select i.ISIN, pon.PUB_PROCESS_DATE							");
			queryBuilder.append("     	        from ISINS i, PUBOFF_NOTIFIES pon, ISINS_MICS im			");
			queryBuilder.append("    		   where pon.ISIN_MIC_OID = im.OBJID       				    	");
			queryBuilder.append("      			 and i.OBJID = im.ISIN_OID 									");
			queryBuilder.append("      			 and pon.OP_CODE IN ('KO', 'ON')							");
			queryBuilder.append("      			 and pon.OP_TYPE  = 'H' 									");
			queryBuilder.append("      			 and i.PROJECT_START_DATE = TRUNC(SYSDATE-(:endDate)) 		");
			queryBuilder.append("      			 and i.PROJECT_START_DATE IS NOT NULL 						");
			queryBuilder.append("                and i.RECORD_STATUS = 'A' 									");
			queryBuilder.append("                and pon.RECORD_STATUS = 'A' 								");
			queryBuilder.append("                and im.RECORD_STATUS = 'A' 								");
			queryBuilder.append("                and pon.ADD_DEF_CODE_OID =  								");
			queryBuilder.append("                          				 (   								");
			queryBuilder.append("                          	 			   select objid  					");
			queryBuilder.append("                              				 from SEC_ADDITIONAL_DEFS sad	");
			queryBuilder.append("                             				where sad.ADD_DEF_CODE='KF'   	");
			queryBuilder.append("    										  and sad.RECORD_STATUS = 'A'  	");
			queryBuilder.append("                          				 )   								");
			queryBuilder.append(" 			group by ISIN, PUB_PROCESS_DATE									");
			queryBuilder.append("          )																");
			queryBuilder.append(" group by ISIN																");
			queryBuilder.append("   having count(*) > 1														");
			
			Query<String> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_END_DATE, endDate);
			isinList = query.list();	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return isinList;
	}

}