package tr.com.mkk.ksp.income;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Income)
public class GE83 {

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BATCH_GE83_INSERT_RECORDS_TO_INCEXP_ISINSMIC)
	public SP insertRecordToIncexpIsinmic(SP spIn) throws KSPException {
		
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   INSERT INTO   INCEXP_ISINMICS (OBJID, INCOME_DEF_OID, ISIN_MIC_OID,  OPEN_CLOSE_FLAG)   ");
			queryBuilder.append("        SELECT   SYS_GUID() ,                                 ");            
			queryBuilder.append("                 INC.OBJID ,                                  ");           
			queryBuilder.append("                 IM.OBJID ,                                   ");           
			queryBuilder.append("                 'H'                                          ");           
			queryBuilder.append("          FROM   ISINS I,                                     ");           
			queryBuilder.append("                 ISINS_MICS IM,                               ");           
			queryBuilder.append("                 SEC_CLASSES SC,                              ");           
			queryBuilder.append("                 SEC_TYPES ST,                                ");           
			queryBuilder.append("                 INCOME_DEFS INC                              ");           
			queryBuilder.append("         WHERE   I.OBJID = IM.ISIN_OID                        ");           
			queryBuilder.append("           AND   I.DET_CLASS_CODE = ST.SEC_TYPE_CODE          ");           
			queryBuilder.append("           AND   ST.SEC_CLASS_CODE_OID = SC.OBJID             ");           
			queryBuilder.append("           AND   SC.SEC_CLASS_CODE = 'EUS'                    ");           
			queryBuilder.append("           AND   TRUNC (IM.CREATION_DATE) = TRUNC (SYSDATE)   ");           
			queryBuilder.append("           AND   I.RECORD_STATUS = 'A'                        ");           
			queryBuilder.append("           AND   IM.RECORD_STATUS = 'A'                       ");           
			queryBuilder.append("           AND   SC.RECORD_STATUS = 'A'                       ");           
			queryBuilder.append("           AND   ST.RECORD_STATUS = 'A'                       ");           
			queryBuilder.append("           AND   INC.RECORD_STATUS = 'A'                      ");           
                                                                                                             
			
			int insertCount = session.createNativeQuery(queryBuilder.toString()).executeUpdate();	
			MkkLogger.log(MkkLevel.INFO, String.format("insertRecordToIncexpIsinmic >> %d record(s) inserted",  insertCount));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
}