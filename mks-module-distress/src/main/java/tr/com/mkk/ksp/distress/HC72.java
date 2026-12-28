package tr.com.mkk.ksp.distress;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;

import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.management.orm.QueryDef;

@Component(name = MksComponent.Distress)
public class HC72 {
	@SuppressWarnings("unchecked")
    @MksService(serviceName = MksServiceEnum.DISTRESS_HC72_BATCH_PROCESS)
    public SP processHcControl(SP spin) throws KSPException {
           SP spOut = new SP();
           try {
                  Session session = HibernateUtil.getSession();
                  
                  List<QueryDef> hcQueryDfList = session.createQuery("select qf from QueryDef qf where opStat = 'ON' and sqlStat = 'A' and sqlRef = 'HC_001'").list();
                  
                  if(!hcQueryDfList.isEmpty()) {
						boolean isSendNotification = false;
                        
                        QueryDef hcQueryDef = hcQueryDfList.get(0);
                        String hcQueryStr   = HibernateUtil.clobToString(hcQueryDef.getSqlQuery());
                        
                        // Execute hc001 query
                        List<Object[]> recordCountList = session.createNativeQuery(hcQueryStr).list();
                        
                        SP notificationSP = new SP();
                        notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE,    KSPConstants.BATCH_MSG_TYPE);
                        notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, "NOTIFY_HC_KONTROL_QUERY_RESULTS");

                        if (recordCountList.isEmpty()) {
                               notificationSP.put("IS_NO_RECORD", KSPConstants.EVET);
                        }
                        else {
                               int index = 0;
                               for (Object[] row : recordCountList) {
									String totalRecordsNumber     = String.valueOf(row[1]);
									String processedRecordsNumber = String.valueOf(row[2]);
                            	   	  
									index++;
									if (!totalRecordsNumber.equals(processedRecordsNumber)) {
										notificationSP.put(PARAM_KEY_LIST, index, "IS_NO_RECORD", KSPConstants.HAYIR);
										notificationSP.put(PARAM_KEY_LIST, index, KSPParameterConstants.PARAM_KEY_ENGINE_NAME, String.valueOf(row[0]));
										notificationSP.put(PARAM_KEY_LIST, index, "TOTAL_RECORDS_NUMBER",     totalRecordsNumber);
										notificationSP.put(PARAM_KEY_LIST, index, "PROCESSED_RECORDS_NUMBER", processedRecordsNumber);
										
										isSendNotification = true;
									}
                               }
                        }
                        
                        if(isSendNotification)
                        	DistressUtil.call_NOTIFICATION(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);
                  }
           }
           catch (Exception e) {
                  ExceptionHandler.throwException(e);
           }
           
           return spOut;
    }


}
