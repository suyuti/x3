package tr.com.mkk.ksp.exchangeban;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EVET_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HAYIR_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HISSE_SENEDI_PIYASASI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MICS_XIST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NOTIFY_SUCCESS_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.PROCESS_TYPE_NO_OR_NULL_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAN_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELSIZ;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELSIZ2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAP_IN_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INSTRUCTION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORTAKLIKTAN_CIKMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECORD_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERMAYE_AZALTIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMETTU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_END_DATE;
import static tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants.PURPOSE_IY30_BATCH_BAN_INVESTOR_NOTIF;

import java.util.Collections;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.ExchangeBan)
public class IY30 {

	@MksService(serviceName = MksServiceEnum.IY30_BATCH_BAN_INVESTOR_NOTIF)
	public SP sendNotif(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String todayStr = new MKKDateTime(true).toDateString();
			if(!SettlementCalendarUtil.isExchangeDateDefined(todayStr, MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI)) {
				MkkLogger.log(MkkLevel.INFO, "MIC: " + MICS_XIST + " - XMARKET: " + HISSE_SENEDI_PIYASASI + " icin " + todayStr + " tarihi resmi isgunu degildir. Islem yapilmayacak. ");
				return spOut;
			}
						
			List<Object[]> banList = getBanInvestorByDate();
			if(!banList.isEmpty()) {
				SP notifSP = new SP();
				notifSP.put("MSG_FUNCTION_OID",	ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(PURPOSE_IY30_BATCH_BAN_INVESTOR_NOTIF).getAsString("MSG_FUNC_OID"));
				
				int index = 0;
				for(Object[] banRecord : banList) {
					notifSP.put(PARAM_KEY_REGISTER_NO      , banRecord[0].toString());
					notifSP.put(PARAM_KEY_BAN_START_DATE   , banRecord[1].toString());
					notifSP.put(PARAM_KEY_CAP_IN_DATE      , banRecord[2].toString());
					notifSP.put(PARAM_KEY_REF_NO           , banRecord[3].toString());				
					notifSP.put(PARAM_KEY_VALOR_END_DATE   , banRecord[4].toString());				
					notifSP.put(PARAM_KEY_INSTRUCTION_ID   , banRecord[5].toString());				
					notifSP.put(PARAM_KEY_MBR_ID           , banRecord[6].toString());				
					notifSP.put(PARAM_KEY_MBR_ACC_NO       , banRecord[7].toString());				
					notifSP.put(PARAM_KEY_MIC              , banRecord[8].toString());				
					notifSP.put(PARAM_KEY_ISIN             , banRecord[9].toString());	
					notifSP.put(PARAM_KEY_ADD_DEF_CODE     , banRecord[10].toString());				
					notifSP.put(PARAM_KEY_AMOUNT           , banRecord[11].toString());					
					notifSP.put(PARAM_KEY_SUB_ACC_CODE     , banRecord[12].toString());			
					notifSP.put(PARAM_KEY_RECORD_DATE      , banRecord[13].toString());	
					notifSP.put(PARAM_KEY_PROCESS_DATE     , banRecord[14].toString());							
					notifSP.put(PARAM_KEY_BEDELLI          , setProcessTypeYesOrNo(banRecord[15]));				
					notifSP.put(PARAM_KEY_BEDELSIZ         , setProcessTypeYesOrNo(banRecord[16]));					
					notifSP.put(PARAM_KEY_BEDELSIZ2        , setProcessTypeYesOrNo(banRecord[17]));			
					notifSP.put(PARAM_KEY_TEMETTU          , setProcessTypeYesOrNo(banRecord[18]));	
					notifSP.put(PARAM_KEY_SERMAYE_AZALTIM  , setProcessTypeYesOrNo(banRecord[19]));	
					notifSP.put(PARAM_KEY_ORTAKLIKTAN_CIKMA, setProcessTypeYesOrNo(banRecord[20]));	
					
					ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, Integer.toString(index), ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
					index++;
				}
			}			
			
		}catch (Exception e) {
			ExceptionHandler.throwException(e);			
		}
		
		return spOut;
	}
	
	private String setProcessTypeYesOrNo(Object object) throws KSPException{
		
		try {
			 return Tools.defaultIfEmpty(object, PROCESS_TYPE_NO_OR_NULL_STATUS).equals(PROCESS_TYPE_NO_OR_NULL_STATUS) ? HAYIR_TEXT : EVET_TEXT;
		}catch (Exception e) {
			ExceptionHandler.throwException(e);	
		}
		
		return null;
	}
	
	@SuppressWarnings({ "unchecked" })
	private List<Object[]> getBanInvestorByDate() throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("        SELECT   inv.registryNo ,                             ");
			queryBuilder.append("                 eb.banStartDate ,                            ");
			queryBuilder.append("                 sri.capIncDate ,                             ");
			queryBuilder.append("                 sri.refNo ,                                  ");
			queryBuilder.append("                 ins.vlEndDate ,                              ");
			queryBuilder.append("                 ins.instId ,                                 ");
			queryBuilder.append("                 m.mbrId ,                                    ");
			queryBuilder.append("                 aim.mbrAccNo ,                               ");
			queryBuilder.append("                 mic.mic ,                                    ");
			queryBuilder.append("                 i.isin ,                                     ");
			queryBuilder.append("                 sad.addDefCode ,                             ");
			queryBuilder.append("                 ins.amount ,                                 ");
			queryBuilder.append("                 sa.subAccCode ,                              ");
			queryBuilder.append("                 sri.capIncDate ,                             ");
			queryBuilder.append("                 sri.transDate  ,                             ");
			queryBuilder.append("                 sri.hasInfoWp ,                              ");
			queryBuilder.append("                 sri.hasInfoWop ,                             ");
			queryBuilder.append("                 sri.hasInfoWopII ,                           ");
			queryBuilder.append("                 sri.hasInfoDivident ,                        ");
			queryBuilder.append("                 sri.hasCapDecrease ,                         ");
			queryBuilder.append("                 sri.hasSqueezeOut                            ");
			queryBuilder.append("          FROM   RightUsingInfo sri,                          "); 
			queryBuilder.append("                 ExchangeBan eb,                              "); 
			queryBuilder.append("                 Instruction ins,                             "); 
			queryBuilder.append("                 Investor inv,                                "); 
			queryBuilder.append("                 Member m,                                    "); 
			queryBuilder.append("                 AccsInMbr aim,                               "); 
			queryBuilder.append("                 AccountIdentity ai,                          "); 
			queryBuilder.append("                 Isin i,                                      "); 
			queryBuilder.append("                 IsinsMic im,                                 "); 
			queryBuilder.append("                 Mic mic,                                     "); 
			queryBuilder.append("                 SecAdditionalDef sad,                        "); 
			queryBuilder.append("                 InstructionCode ic,                          ");
			queryBuilder.append("                 SubAccount sa                                ");
			queryBuilder.append("         WHERE   sri.isinMicOid = ins.isinsMicOid             ");
			queryBuilder.append("           AND   sa.objid=ins.subAccountByToSubAccCodeOid     ");
			queryBuilder.append("           AND   im.objid = ins.isinsMicOid                   "); 
			queryBuilder.append("           AND   im.isin = i.objid                            "); 
			queryBuilder.append("           AND   eb.regNoOid = inv.objid                      "); 
			queryBuilder.append("           AND   inv.objid = ai.investor                      "); 
			queryBuilder.append("           AND   ai.account = ins.accountByToCsdAccIdOid      "); 
			queryBuilder.append("           AND   aim.account = ai.account                     "); 
			queryBuilder.append("           AND   aim.memberByMbrIdOid = m.objid               "); 
			queryBuilder.append("           AND   sad.objid = ins.addDefCodeOid                "); 
			queryBuilder.append("           AND   ins.instCodeOid = ic.objid                   "); 
			queryBuilder.append("           AND   mic.objid = im.mic                           "); 
			queryBuilder.append("           AND   ic.instCode in ('YBALC', 'BTALC')            "); 
			queryBuilder.append("           AND   eb.opStat = 'ON'                             "); 
			queryBuilder.append("           AND   ( sri.opStat = 'ON' OR sri.opStat = 'OL' OR sri.opStat = 'OK')  ");
			queryBuilder.append("           AND   ( sri.capIncDate    =  :capDateBefore        ");
			queryBuilder.append("                 OR  sri.capIncDate  =  :date                 ");
			queryBuilder.append("                 OR  sri.capIncDate  =  :capDateNext         )");
			queryBuilder.append("           AND   ( ins.vlEndDate     =  :date                 ");
			queryBuilder.append("                 OR   ins.vlEndDate  =  :vlEndDateNext       )");
			queryBuilder.append("           AND   eb.banStartDate     =  :banStartDateBefore   ");
		
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			

			String todayStr = new MKKDateTime(true).toDateString();
			
			query.setParameter("date",               new MKKDateTime(true).toDateString());
			query.setParameter("capDateNext",        SettlementCalendarUtil.getSettlementDateFirstAfterNotEqual(todayStr, MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI));
			query.setParameter("banStartDateBefore", SettlementCalendarUtil.getSettlementDateFirstBefore(todayStr, MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI));
			query.setParameter("vlEndDateNext",      SettlementCalendarUtil.getSettlementDateFirstAfterNotEqual(todayStr, MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI));
			query.setParameter("capDateBefore",      SettlementCalendarUtil.getSettlementDateFirstBefore(todayStr, MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI));
			
			
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
}