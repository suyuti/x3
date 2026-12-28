package tr.com.mkk.ksp.exchangeban;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VL_END_DATE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * @author aaytar
 * 
 */
@Component(name = MksComponent.ExchangeBan)
public class IY20 implements ExchangeBanConstants, KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.IY20_BATCH_PROCESS)
	public SP process(SP spIn) throws KSPException {

		try {
			String today = new MKKDateTime(true).toDateString();
			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

			if (spIn.existsAndNotBlank(PARAM_KEY_RUN_DATE))
				today = new MKKDateTime(spIn.getAsString(PARAM_KEY_RUN_DATE)).toDateString();

			String sysDateFirstBefore = SettlementCalendarUtil.getSettlementDateFirstBefore(today, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			String sysDateAfter       = SettlementCalendarUtil.getSettlementDateFirstAfterNotEqual(today, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			
			MkkLogger.log(MkkLevel.INFO, String.format("IY20 : sysDateFirstBefore: %s  today: %s   sysDateAfter: %s", sysDateFirstBefore, today, sysDateAfter));

			List<ExchangeBan> banList = getExchBanRecords(sysDateFirstBefore, today);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, banList.size());

			ArrayList<ExchangeBan> returnList = new ArrayList<>();
			
			HashMap<String, String> map = new HashMap<>();
			
			for (ExchangeBan excBan : banList) {
				String key = excBan.getIsinMicOid() + excBan.getRegNoOid();
				if (!map.containsKey(key)) {
					returnList.add(excBan);
					map.put(key, excBan.getObjid());
				}
			}

			if(returnList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "IY20 : No records found for processing");
				return new SP();
			}
			
			// Used for notifyUpdatedInstrByEmail
			SP message = new SP();
			message.put(PARAM_KEY_MESSAGE_OID	, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			message.put(PARAM_KEY_SENDER_MEMBER	, spIn.getAsString(PARAM_KEY_SENDER_MEMBER));
			message.put(PARAM_KEY_SENDER		, spIn.getAsString(PARAM_KEY_SENDER));
			
			// Tanımlı kıymet sınıfları alınır.
			SP banSecClasses    = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_SUM_OF_BANNABLE_SEC_CLASS_CODES", "3"); 		// yasaklanabilecek kıymet sınıfları
			SP nonBanSecClasses = ExchangeBanUtil.getDefinedSecClassSP("EXCH_BAN_SUM_OF_NON_BAN_RELATED_SEC_CLASS_CODES", "1"); // suça konu olmayan ek tanım dönüşümü yapılabilir kiymet sınıfları
			
			for (ExchangeBan excBan : returnList) {
				MkkLogger.log(MkkLevel.INFO, "IY20 : exchangeBanOid = " + excBan.getObjid() + " is processing");
				
				String regNo = (null != excBan.getRegNoOid()) ? ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(excBan.getRegNoOid()).getAsString(PARAM_KEY_REG_NO) : "";

				SP spBanRelIsins = new SP();
				
				if (null != excBan.getIsinMicOid()) {
					SP isinMic  = ExchangeBanUtil.getIsinMicSP(excBan.getIsinMicOid(), "", "");
					String mic  = isinMic.getAsString(PARAM_KEY_MIC);
					String isin = isinMic.getAsString(PARAM_KEY_ISIN);

					if (StringUtils.isNotEmpty(isin) && StringUtils.isNotEmpty(mic))
						spBanRelIsins = ExchangeBanUtil.getBanRelatedIsins(banSecClasses, "", mic, isin);
				}

				String regNoOid 	= excBan.getRegNoOid();
				String banTypeCode	= excBan.getBanType().getBanTypeCode();
				String exchBanOid 	= excBan.getObjid();
				String banRefNo 	= ExchangeBanUtil.getRegNoByExcBan(excBan.getObjid());
				String msgIdOid 	= messageOid;
				String vlEndDate	= sysDateAfter;

				SP spExecute = new SP();
				spExecute.put(PARAM_KEY_REG_NO_OID				, regNoOid);
				spExecute.put(PARAM_KEY_BAN_TYPE_CODE			, banTypeCode);
				spExecute.put(PARAM_KEY_BAN_REF_NO				, banRefNo);
				spExecute.put(PARAM_KEY_EXCH_BAN_OID			, exchBanOid);
				spExecute.put(PARAM_KEY_MSG_ID_OID				, msgIdOid);
				spExecute.put(PARAM_KEY_VL_END_DATE				, vlEndDate);
				spExecute.put(PARAM_KEY_SP_BAN_REL_ISINS		, spBanRelIsins);
				spExecute.put(PARAM_KEY_SP_BAN_SEC_CLASSES		, banSecClasses);
				spExecute.put(PARAM_KEY_SP_NON_BAN_SEC_CLASSES	, nonBanSecClasses);

				SP inputEmail = IY11.convertInstrAddDefCode(spExecute);
				
				SP spEmail = new SP();
				spEmail.put(PARAM_KEY_REG_NO		, regNo);
				spEmail.put(PARAM_KEY_CMB_BAN_ADJ_NO, excBan.getCmbBanAdjNo());
				spEmail.put(PARAM_KEY_SP_NOTIF_INSTR, inputEmail);

				IY11.notifyUpdatedInstrByEmail(spEmail, message);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	public static List<ExchangeBan> getExchBanRecords(String sysDateFirstBefore, String sysDate) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select eb from ExchangeBan eb  						");
			queryBuilder.append(" where eb.opStat    = :opStat 							");
			queryBuilder.append("   and eb.banOpStat = :banOpStat 						");
			queryBuilder.append("   and eb.regNoOid is not null  						");
			queryBuilder.append("   and eb.banType.banTypeCode in (:banTypeCodeList) 	");
			queryBuilder.append("   and ( eb.banStartDate = to_date(:today,'yyyymmdd') or eb.banStartDate = to_date(:preSysdate,'yyyymmdd') ) ");
			queryBuilder.append("order by eb.regNoOid, eb.isinMicOid, eb.banStartDate desc 	");
			
			Query<ExchangeBan> query = session.createQuery(queryBuilder.toString());
			query.setParameter("preSysdate"	, sysDateFirstBefore);
			query.setParameter("opStat"		, ONAY);
			query.setParameter("banOpStat"	, EVET);
			query.setParameter("today"		, sysDate);
			query.setParameterList("banTypeCodeList", new String[] { BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP, BAN_TYPE_CODE_YASAGA_KONU_BAKIYEYE_ISLEM_YAP, BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP });

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}
}