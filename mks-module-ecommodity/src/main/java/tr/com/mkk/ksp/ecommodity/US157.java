package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;


@Component(name = MksComponent.Ecommodity)
public class US157 {
	
	private static final String UNION_ALL = "UNION ALL";
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US157_ORG_TRADE_BASED_INV)
	public SP rp422Report(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String settlementDate     = spin.getAsStringNotFound(PARAM_KEY_SETTLEMENT_DATE);
			String mbrId              = spin.getAsStringNotFound(PARAM_KEY_MBR_ID);
			String isin               = spin.getAsStringNotFound(PARAM_KEY_ISIN);
			String accNo              = spin.getAsStringNotFound(PARAM_KEY_ACC_NO);
			String dcFlag             = spin.getAsStringNotFound(PARAM_KEY_DC_FLAG);
			boolean getBalanceChecked = spin.getAsStringNotFound(PARAM_KEY_GET_BALANCE_CHECKED).equals("1");
				
			validateParameters(settlementDate, isin, dcFlag);
			
			dcFlag = StringUtils.isEmpty(dcFlag) ? ""
						   : (dcFlag.equals("C") ? "A" 
						   : (dcFlag.equals("D") ? "B" 
						   : dcFlag));
				
			StringBuilder stringBuilder = new StringBuilder();
			HashMap<String, String> paramMap=new  HashMap<>();
			
			stringBuilder.append(" /* RP422 Yatırımcı Bazında ELÜS Alım Satım Raporu */                                                           ");	
			stringBuilder.append(" SELECT  TO_CHAR (TAKAS_TARIHI,'DD/MM/YYYY')           TAKAS_TARIHI,                                            ");
			stringBuilder.append("         MBR_ID                                        UYE,                                                     "); 
			stringBuilder.append("         II_MBR_ACC_NO                                 HESAP_NO,                                                ");
			stringBuilder.append("         ISIN                                          ISIN,                                                    ");
			stringBuilder.append("         EK_TANIM                                      EK_TANIM,                                                ");
			stringBuilder.append("         SUM(GUN_BASI)                                 GUN_BASI,                                                ");
			stringBuilder.append("         SUM(KALAN)                                    KALAN,                                                   ");
			stringBuilder.append("         DC_FLAG                                       BORC_ALACAK                                              ");
			stringBuilder.append("   FROM                                                                                                         ");
			stringBuilder.append("      (                                                                                                         ");
			                                                                                                                                      
			stringBuilder.append("       SELECT  ETO.SETTLEMENT_DATE               TAKAS_TARIHI,                                                  ");
			stringBuilder.append("               M.MBR_ID                          MBR_ID,                                                        ");
			stringBuilder.append("              'UPHATAP'                          II_MBR_ACC_NO,                                                 ");
			stringBuilder.append("               I.ISIN                            ISIN,                                                          ");
			stringBuilder.append("               SAD.ADD_DEF_CODE                  EK_TANIM,                                                      ");
			stringBuilder.append("               SUM (ETO.AMOUNT)                  GUN_BASI,                                                      ");
			stringBuilder.append("               SUM (ETO.AMOUNT)                  KALAN,                                                         ");
			stringBuilder.append("               DECODE (DC_FLAG, 'C', 'A', 'B')   DC_FLAG                                                        ");
	                                                                                                                                           
			stringBuilder.append("         FROM  EC_TRADE_ORDERS  ETO, MEMBERS M, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ERROR_CODES EC, ISINS I ");
			                                                                                                                                     
			stringBuilder.append("        WHERE  ETO.RECORD_STATUS   = 'A'   AND   ETO.ISIN_MIC_OID     = IM.OBJID                                ");
			stringBuilder.append("          AND  M.RECORD_STATUS     = 'A'   AND   IM.ISIN_OID          = I.OBJID                                 ");
			stringBuilder.append("          AND  IM.RECORD_STATUS    = 'A'   AND   ETO.MBR_ID_OID       = M.OBJID                                 ");
			stringBuilder.append("          AND  I.RECORD_STATUS     = 'A'   AND   ETO.ADD_DEF_CODE_OID = SAD.OBJID                               ");
			stringBuilder.append("          AND  EC.RECORD_STATUS    = 'A'   AND   ETO.ERROR_CODE_OID   = EC.OBJID                                ");
			stringBuilder.append("          AND  DC_FLAG             = 'C'   AND   EC.ERROR_CODE IN ('Y099', 'Y179', 'Y183', 'Y019', 'Y011')      ");
			                                                                                                                                     
			if (StringUtils.isNotBlank(settlementDate)) {
				stringBuilder.append(" AND   ETO.SETTLEMENT_DATE = TO_DATE(:settlementDate,'YYYYMMDD') ");
				paramMap.put("settlementDate", settlementDate);
			}                                                                                               
			                                                                                                                                     
			stringBuilder.append("     GROUP BY M.MBR_ID, I.ISIN, SAD.ADD_DEF_CODE, 'UPHATAP', ETO.SETTLEMENT_DATE, DC_FLAG                       ");
			                                                                                                                                      
			stringBuilder.append("       HAVING SUM(ETO.AMOUNT) > 0                                                                               ");
			                                                                                                                                     
			stringBuilder.append( UNION_ALL );                                                                                              
			                                                                                                                                     
			stringBuilder.append("        SELECT ETO.SETTLEMENT_DATE               TAKAS_TARIHI,                                                  ");
			stringBuilder.append("               M.MBR_ID                          MBR_ID,                                                        ");
			stringBuilder.append("               ETO.MBR_ACC_NO                    II_MBR_ACC_NO,                                                 ");
			stringBuilder.append("               I.ISIN                            ISIN,                                                          ");
			stringBuilder.append("               SAD.ADD_DEF_CODE                  EK_TANIM,                                                      ");
			stringBuilder.append("               SUM (ETO.AMOUNT)                  GUN_BASI,                                                      ");
			stringBuilder.append("               SUM (ETO.AMOUNT)                  KALAN,                                                         ");
	 		stringBuilder.append("               DECODE (DC_FLAG, 'C', 'A', 'B')   DC_FLAG                                                        ");
	 		                                                                                                                                     
	 		stringBuilder.append("         FROM  EC_TRADE_ORDERS  ETO, MEMBERS M, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ERROR_CODES EC, ISINS I ");
	 		
	 		stringBuilder.append("        WHERE  ETO.RECORD_STATUS   = 'A'   AND   ETO.ISIN_MIC_OID     = IM.OBJID                                ");
			stringBuilder.append("          AND  M.RECORD_STATUS     = 'A'   AND   IM.ISIN_OID          = I.OBJID                                 ");
			stringBuilder.append("          AND  IM.RECORD_STATUS    = 'A'   AND   ETO.MBR_ID_OID       = M.OBJID                                 ");
			stringBuilder.append("          AND  I.RECORD_STATUS     = 'A'   AND   ETO.ADD_DEF_CODE_OID = SAD.OBJID                               ");
			stringBuilder.append("          AND  EC.RECORD_STATUS    = 'A'   AND   ETO.ERROR_CODE_OID   = EC.OBJID                                ");
			stringBuilder.append("          AND  (DC_FLAG            = 'D'   OR    EC.ERROR_CODE NOT IN ('Y099', 'Y179', 'Y183', 'Y019', 'Y011')) "); 
			
			if (StringUtils.isNotBlank(settlementDate)) {
				stringBuilder.append(" AND   ETO.SETTLEMENT_DATE = TO_DATE(:settlementDate,'YYYYMMDD') ");
			}
			
			stringBuilder.append("     GROUP BY M.MBR_ID, I.ISIN, SAD.ADD_DEF_CODE, ETO.MBR_ACC_NO, ETO.SETTLEMENT_DATE, DC_FLAG ");
	                                                                                                                             
			stringBuilder.append("       HAVING SUM(ETO.AMOUNT) > 0                                                              ");
			                                                                                                                     
			stringBuilder.append( UNION_ALL );                                                                            
			                                                                                                                     
			stringBuilder.append("       SELECT /*+ full(IM) full(I) */      ITBRCK.PROCESS_DATE      TAKAS_TARIHI,               ");
			stringBuilder.append("               MBR_ID                      MBR_ID,                                              ");
			stringBuilder.append("               AIM.MBR_ACC_NO              II_MBR_ACC_NO,                                       ");
			stringBuilder.append("               I.ISIN                      ISIN,                                                ");
			stringBuilder.append("               SAD.ADD_DEF_CODE            EK_TANIM,                                            ");
			stringBuilder.append("               0                           GUN_BASI,                                            ");
			stringBuilder.append("               -ITBRCK.AMOUNT              KALAN,                                               ");
			stringBuilder.append("               'B'                         DURUM                                                ");
			                                                                                                                      
			stringBuilder.append("         FROM  TRANSACTIONS ITBRCK, ACCS_IN_MBRS AIM, INST_CODES ICTBRCK, MEMBERS M,            ");
			stringBuilder.append("               ISINS_MICS IM, ISINS I, SEC_ADDITIONAL_DEFS SAD                                  ");
			                                                                                                                      
			stringBuilder.append("        WHERE  ITBRCK.RECORD_STATUS = 'A'             AND   ITBRCK.FROM_MBR_ID_OID  = M.OBJID   ");
			stringBuilder.append("          AND  M.RECORD_STATUS      = 'A'             AND   IM.ISIN_OID             = I.OBJID   ");
			stringBuilder.append("          AND  IM.RECORD_STATUS     = 'A'             AND   ITBRCK.ADD_DEF_CODE_OID = SAD.OBJID ");
			stringBuilder.append("          AND  I.RECORD_STATUS      = 'A'             AND   ICTBRCK.INST_CODE       = 'UPSAC'   ");
			stringBuilder.append("          AND  ITBRCK.INST_CODE_OID = ICTBRCK.OBJID   AND   ITBRCK.ISIN_MIC_OID     = IM.OBJID  ");
			stringBuilder.append("          AND  AIM.CSD_ACC_ID_OID   = ITBRCK.FROM_CSD_ACC_ID_OID                                ");
			
			if (StringUtils.isNotBlank(settlementDate)) {
				stringBuilder.append(" AND  ITBRCK.PROCESS_DATE  = TO_DATE(:settlementDate,'YYYYMMDD')                             ");
			}
			
			stringBuilder.append( UNION_ALL );
			                                                                                                                                   
			stringBuilder.append("       SELECT /*+ full(IM) full(I) */      ITBRCK.PROCESS_DATE      TAKAS_TARIHI,                     ");
			stringBuilder.append("               MBR_ID                      MBR_ID,                                                    ");
			stringBuilder.append("               AIM.MBR_ACC_NO              II_MBR_ACC_NO,                                             ");
			stringBuilder.append("               I.ISIN                      ISIN,                                                      ");
			stringBuilder.append("               SAD.ADD_DEF_CODE            EK_TANIM,                                                  ");
			stringBuilder.append("               0                           GUN_BASI,                                                  ");
			stringBuilder.append("               -ITBRCK.AMOUNT              KALAN,                                                     ");
			stringBuilder.append("               'A'                         DURUM                                                      ");
			                                                                                                                            
			stringBuilder.append("         FROM  TRANSACTIONS ITBRCK, ACCS_IN_MBRS AIM, INST_CODES ICTBRCK, MEMBERS M,                  ");
			stringBuilder.append("               ISINS_MICS IM, ISINS I, SEC_ADDITIONAL_DEFS SAD                                        ");
			                                                                                                                            
			stringBuilder.append("        WHERE  ITBRCK.RECORD_STATUS = 'A'         AND   ITBRCK.INST_CODE_OID     = ICTBRCK.OBJID      ");
			stringBuilder.append("          AND  M.RECORD_STATUS      = 'A'         AND   ITBRCK.ISIN_MIC_OID      = IM.OBJID           ");
			stringBuilder.append("          AND  IM.RECORD_STATUS     = 'A'         AND   ITBRCK.ADD_DEF_CODE_OID  = SAD.OBJID          ");
			stringBuilder.append("          AND  I.RECORD_STATUS      = 'A'         AND   ITBRCK.TO_CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
			stringBuilder.append("          AND  IM.ISIN_OID          =  I.OBJID    AND   ITBRCK.TO_MBR_ID_OID     = M.OBJID            ");
			stringBuilder.append("          AND  ICTBRCK.INST_CODE    = 'UPALC'                                                         ");
			
			if (StringUtils.isNotBlank(settlementDate)) {
				stringBuilder.append(" AND  ITBRCK.PROCESS_DATE  =  TO_DATE(:settlementDate,'YYYYMMDD')                                  ");
			}

			stringBuilder.append(" ) WHERE 1=1  ");

			if (StringUtils.isNotBlank(mbrId)) {
				stringBuilder.append(" AND MBR_ID =:mbrId ");
				paramMap.put("mbrId", mbrId);
			}

			if (StringUtils.isNotBlank(accNo)) {
				stringBuilder.append(" AND  II_MBR_ACC_NO =:accNo ");
				paramMap.put("accNo", accNo);
			}

			if (StringUtils.isNotBlank(isin)) {
				stringBuilder.append(" AND ISIN =:isin ");
				paramMap.put("isin", isin);
			}

			if (StringUtils.isNotBlank(dcFlag)) {
				stringBuilder.append(" AND  DC_FLAG =:dcFlag ");
				paramMap.put("dcFlag", dcFlag);		
			}

			stringBuilder.append(" GROUP BY  TAKAS_TARIHI, MBR_ID, ISIN, EK_TANIM, DC_FLAG, II_MBR_ACC_NO ");

			if (getBalanceChecked)
				stringBuilder.append(" HAVING SUM (KALAN) > 0 ");

			stringBuilder.append(" ORDER BY  TAKAS_TARIHI, MBR_ID, ISIN ASC ");
			
			Query<Object[]> query = session.createSQLQuery(stringBuilder.toString());			
			paramMap.forEach(query::setParameter);
			
			int maxRowSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RP422_OE_MAX_ROW", "10000").getKeyValue());
			List<Object[]> list = query.list();
			
			if (list.size() > maxRowSize)
				throw new KSPException(ErrorConstants.US322_errorCode,"Sonuç kümesi maximum dönebilecek kayıt sayısını aşmıştır");
			Object[] obj = null;
			for (int i = 0; i < list.size(); i++) {
				obj = list.get(i);
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SETTLEMENT_DATE,        Tools.defaultEmptyIfNull(obj[0]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID,                 Tools.defaultEmptyIfNull(obj[1]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO,                 Tools.defaultEmptyIfNull(obj[2]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN,                   Tools.defaultEmptyIfNull(obj[3]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE,           Tools.defaultEmptyIfNull(obj[4]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_STARTING_AMOUNT_OF_DAY, Tools.defaultEmptyIfNull(obj[5]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_REMAINDER_AMOUNT,       Tools.defaultEmptyIfNull(obj[6]));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_DC_FLAG,                Tools.defaultEmptyIfNull(obj[7]));										
			}		

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
		
	public static void validateParameters(String settlementDate,String isin,String dcFlag) throws KSPException {
	
			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(), -7);

			if (MKKDateTimeUtil.isAfterDate(compareDate, new MKKDateTime(settlementDate)))
				throw new KSPException(ErrorConstants.US324_errorCode, "Tarih en fazla 7 gün öncesi seçilebilir.");

			if (!isin.equals("")) {

				SP isinSP = ServiceExecuter.execute(new SP().put(PARAM_KEY_ISIN, isin).setServiceName(MksServiceEnum.SECURITIES_GET_ISIN));

				if (!isinSP.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
					throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
			}
			
			 if (!dcFlag.equals("") && !Arrays.asList("D", "C").contains(dcFlag))
				 throw new KSPException(ErrorConstants.US323_errorCode, "netDcFlag değeri 'D' veya 'C' olmalıdır.");
	}	
}
