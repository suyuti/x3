package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_PROCESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUNCELLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;

import java.util.Collections;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH207 {

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH207_PROCESS_PARTIAL_MISMATCH_ERROR)
	public SP processPartialMismatchError(SP spIn) throws KSPException {
		SP spOut = new SP();
			
		List<TempAccsInMbr> tempAccsInMbrList = getPartialMismatchErrorList();
		
		if (tempAccsInMbrList.isEmpty()) {
			MkkLogger.log(MkkLevel.INFO, "processPartialMismatchError >> No record found !!");
			return new SP();
		}
		
		SP serviceSP = new SP(createMessage());
		
		serviceSP.put(PARAM_KEY_PROCESS_TYPE, PARAM_KEY_GUNCELLE);
		serviceSP.put(PARAM_KEY_SENDER, KSPConstants.MKK_BATCH_USER);
		serviceSP.put(PARAM_KEY_BATCH_PROCESS, true);
		serviceSP.setServiceName(MksServiceEnum.TH207_REMATCHING_PARTIAL_MISMATCH_ERROR);
		
		int errorCount = 0;
		int totalCount = 0;
		for (TempAccsInMbr tempAccsInMbr : tempAccsInMbrList) {
			try {
				serviceSP.put(PARAM_KEY_MEMBER_ID, tempAccsInMbr.getMbrId());
				serviceSP.put(PARAM_KEY_ACC_NO, tempAccsInMbr.getMbrAccNo());
				
				ServiceExecuter.executeInNewTx(serviceSP);
				totalCount++;
			}
			catch (Exception e) {
				errorCount++;
				MkkLogger.log(MkkLevel.WARN, "Error occured while processing record with objid : " + tempAccsInMbr.getObjid(), e);
				AccountUtil.makeNotification(serviceSP, "1", e, true);
			}
		}
		
		spIn.put(JOB_QUERY_SIZE, totalCount);

		if (errorCount > 0)
			spOut.put(PARAM_KEY_RUN_DESC, "İşlem tamamlanmış olup, [ "+ errorCount + " ] kayıt hata almıştır !");

		return spOut;
	}
	
	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH207_REMATCHING_PARTIAL_MISMATCH_ERROR)
	public SP reMatchingPartialMismatchError(SP spIn) throws KSPException {
		try {
			SP serviceSP = new SP(spIn);
			serviceSP.setServiceName(MksServiceEnum.TH14_GET_INVESTORS_AND_ADDRESS);
			SP investorAndAdressSP = ServiceExecuter.execute(serviceSP);
			
			serviceSP.putAll(investorAndAdressSP);
			
			serviceSP.setServiceName(MksServiceEnum.TH14_SAVE);
			ServiceExecuter.execute(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	/**
	 * 
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private List<TempAccsInMbr> getPartialMismatchErrorList() throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select taim                                                        ");
			queryBuilder.append("     from TempAccsInMbr taim, TempInvestor ti, Investor i             ");
			queryBuilder.append("    where ti.accMbr.objid = taim.objid                                ");
			queryBuilder.append("      and to_char(i.birthDate,'YYYY') = to_char(ti.birthDate, 'YYYY') ");
			queryBuilder.append("      and i.mernis = ti.mernis                                        ");
			queryBuilder.append("      and i.firstName = ti.firstName                                  ");
			queryBuilder.append("      and i.lastName = ti.lastName                                    ");
			queryBuilder.append("      and i.foreignFlg = 'D'                                          ");
			queryBuilder.append("      and i.gercekTuzel = 'R'                                         ");
			queryBuilder.append("      and ti.foreignFlg='D'                                           ");
			queryBuilder.append("      and ti.gercekTuzel='R'                                          ");
			queryBuilder.append("      and ti.mernisStatReason like 'TH16 - Kısmi Uyuşma%'             ");
			queryBuilder.append("      and trunc(ti.matchDate) >= :date                                ");
			
			Query<TempAccsInMbr> query = session.createQuery(queryBuilder.toString());
			
			int numberOfDays = Integer.parseInt(CacheUtil.getGeneralParamValue("TH207_NUMBER_OF_DAYS_PARAM", "0"));
			query.setParameter(QUERY_PARAM_DATE, MKKDateTimeUtil.addDays(-numberOfDays).getTime());
				
	        return query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
	
	private static SP createMessage() throws KSPException {
		SP message = new SP();

		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			
			message.put(PARAM_KEY_RECEIVER, 		KSPConstants.MKK_CODE);
			message.put(PARAM_KEY_SENDER, 			KSPConstants.MKK_BATCH_USER);
			message.put(PARAM_KEY_SENDER_MEMBER, 	KSPConstants.MKK_CODE);
			message.put(PARAM_KEY_PREPARATION_DATE, new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_RECEIVED_DATE, 	new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_SENDER_REFERENCE, "");
			message.put(PARAM_KEY_PURPOSE, 			AccountConstants.PURPOSE_NEW_MATCHING);
			message.put(PARAM_KEY_VERSION, 			KSPConstants.VERSION);
			message.put(PARAM_KEY_TYPE, 			KSPConstants.HESAP);
			message.put(PARAM_KEY_MSG_CHANNEL, 		String.valueOf(BaseConstants.CHANNEL_INTERNAL));
			message.put(PARAM_KEY_XML, 				"No SmartCard is present");
			message.put(PARAM_KEY_SIGN, 			"");

			SP spout = ServiceExecuter.executeInNewTx(message);
			
			message.put(PARAM_KEY_MESSAGE_ID, 		spout.getAsString(PARAM_KEY_MESSAGE_ID));
			message.put(PARAM_KEY_MESSAGE_OID, 		spout.getAsString(PARAM_KEY_MESSAGE_OID));
			message.put(PARAM_KEY_SENDER_TYPE, 		spout.getAsString(PARAM_KEY_SENDER_TYPE));
			message.put(PARAM_KEY_MSG_FUNCTION_OID, spout.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return message;
	}
	
}