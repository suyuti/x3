package tr.com.mkk.ksp.securities.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_BANN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_GREATER_THAN_ZERO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO_OID;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class DarphaneUtil implements KSPConstants, ErrorConstants{

	private DarphaneUtil() {}
	
	public static SP getAccountInvestors(String accOid) throws KSPException{
		SP investorSP = new SP();
		investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		investorSP.put(PARAM_KEY_ACC_OID, accOid);
		return ServiceExecuter.execute(investorSP);
	}
	
	public static String getIdentityNo(String mernis, String taxNo, String idSerialNo){
		return Tools.defaultIfEmpty(mernis, Tools.defaultIfEmpty(taxNo, idSerialNo));	
	}
	
	public static SP getInvestorAddress(String invOid) throws KSPException{
		try {
			SP addressSP = new SP();
			addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
			addressSP.put(PARAM_KEY_INV_OID      , invOid);
			addressSP.put(PARAM_KEY_ADDRESS_TYPE, KSPConstants.ADRES_IRTIBAT);
			return ServiceExecuter.execute(addressSP);	
		}
		catch (KSPException e) {
			if(e.getCode().equals(ErrorConstants.YT105_errorCode))
				return new SP();
			
			throw e;
		}
	}
	
	public static String getMemberOid(String mbrId) throws KSPException {
		SP memberSP = SecuritiesUtil.getMember("", mbrId);
		if (memberSP == null || !(memberSP.existsKey(PARAM_KEY_MBR_OID)))
			throw new KSPException(U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { mbrId });

		return memberSP.getAsString(PARAM_KEY_MBR_OID);
	}

	public static String getAccountOid(String mbrId, String mbrAccNo) throws KSPException {
		SP accountSP = new SP();
		accountSP.put(PARAM_KEY_MEMBER_ID, mbrId);
		accountSP.put(PARAM_KEY_ACC_NO   , mbrAccNo);
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP = ServiceExecuter.execute(accountSP);
		if (!(accountSP.existsKey(PARAM_KEY_ACC_OID)))
			throw new KSPException(Y208_errorCode, "Yatırımcı Hesabı tanımlı olmalıdır.");

		if (!accountSP.getAsString(PARAM_KEY_ACC_BANN_STAT).equals(NORMAL_ISLEM_YAPABILIR))
			throw new KSPException(Y011_errorCode, "Aracı kurum Hesap Yasaklılık durumu 'Normal İşlem Yapabilir' olmalıdır.");
		
		if (!accountSP.getAsString(PARAM_KEY_ACC_OP_STAT).equals(HESAP_ISLEM_DURUM_NORMAL))
			throw new KSPException(DS013_errorCode, "Hesabın İşlem Durumu \"Normal İşlem Yapabilir\" olmalıdır.");

		return accountSP.getAsString(PARAM_KEY_ACC_OID);
	}
	
	public static String getAddDefCodeOid(String addDefCode) throws KSPException{
		SecAdditionalDef secAdditionalDef = new SecAdditionalDefModel().findByAddDefCode(addDefCode);
		if (secAdditionalDef == null)
			throw new KSPException(H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });
		
		return secAdditionalDef.getObjid();
	}
	
	public static BigDecimal getBalance(String accountOid, String isinMicOid, String subAccOid, String addDefCodeOid) throws KSPException{
		SP balanceSP = new SP();
		balanceSP.put(PARAM_KEY_ACCOUNT_OID      , accountOid);
		balanceSP.put(PARAM_KEY_ISINMIC_OID      , isinMicOid);
		balanceSP.put(PARAM_KEY_SUBACCOUNT_OID   , subAccOid);
		balanceSP.put(PARAM_KEY_ADD_DEF_CODE_OID , addDefCodeOid);
		balanceSP.put(PARAM_KEY_BALANCE_GREATER_THAN_ZERO , true);
		balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		balanceSP = ServiceExecuter.execute(balanceSP);
		
		return balanceSP.existsKey(PARAM_KEY_TOTAL_BALANCE) ? balanceSP.get(PARAM_KEY_TOTAL_BALANCE).toBigDecimal() : BigDecimal.ZERO;
	}
	
	@SuppressWarnings("unchecked")
	public static BigDecimal getInvestorTotalTransformAmount(String registryNoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select sum(requestAmount)            ");
			queryBuilder.append("  from EmtiaTransform et             ");
			queryBuilder.append(" where registryNoOid = :registryNoOid");
			queryBuilder.append("   and trunc(requestDate) = :date    ");
			queryBuilder.append("   and opStat in (:opStatList)       ");
			
			Query<BigDecimal> amountQuery = session.createQuery(queryBuilder.toString());
			amountQuery.setParameter(QUERY_PARAM_REGISTRY_NO_OID , registryNoOid);
			amountQuery.setParameter(QUERY_PARAM_DATE            , new MKKDateTime(true).getTime());
			amountQuery.setParameterList(QUERY_PARAM_OP_STAT_LIST, new String[] {OP_STAT_ONAY, OP_STAT_GUNCELLEME_IPTAL});
			BigDecimal amount = amountQuery.getSingleResult();
			if (amount != null)
				return amount;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return BigDecimal.ZERO;
	}
	
	public static List<String> getDarphaneSecTypeList(){
		String secTypeListStr = CacheUtil.getGeneralParamValue(DarphaneConstants.GP_DARPHANE_SEC_TYPES, "");
		return Arrays.asList(secTypeListStr.split(KSPConstants.GENERAL_PARAM_DELIMITER));
	}
	
	public static void checkTransformDailyLimit(String registryNoOid, String secTypeCode, BigDecimal certAmount) throws KSPException {
		String emtiaDailyLimit = getEmtiaDailyLimit(secTypeCode);
		if (StringUtils.isNotBlank(emtiaDailyLimit)) {
			BigDecimal dailyLimit = new BigDecimal(emtiaDailyLimit);
			BigDecimal totalTransformAmount = DarphaneUtil.getInvestorTotalTransformAmount(registryNoOid);
			if ((totalTransformAmount.add(certAmount)).compareTo(dailyLimit) > 0)
				throw new KSPException(DS003_errorCode, "İlgili Sicil için Günlük limit " + dailyLimit + " aşılmıştır.", new String[] { emtiaDailyLimit });
		}
	}
	
	public static void checkTransformCoefficientAndLimits(String secTypeCode, BigDecimal certAmount) throws KSPException {
		String[] generalLimits = getEmtiaCoefficientAndLimits(secTypeCode);
		if (generalLimits.length > 0) {
			BigDecimal minAmount   = new BigDecimal(generalLimits[1]);
			BigDecimal coefficient = new BigDecimal(generalLimits[2]);

			if (certAmount.compareTo(minAmount) < 0 || !(certAmount.remainder(coefficient).compareTo(BigDecimal.ZERO) == 0)  )
				throw new KSPException(DS004_errorCode, String.format("Sertifika Adedi En az: %s ve %s katları şeklinde olmalıdır.", minAmount, coefficient),
				        new String[] { String.valueOf(minAmount), String.valueOf(coefficient) });
		}
	}	
	
	public static void checkEmtiaTransformLastTime() throws KSPException{
		String gpLastTime = CacheUtil.getGeneralParamValue(DarphaneConstants.GP_EMTIA_TRANSFORM_LAST_TIME, "1600");
		
		MKKDateTime now      = new MKKDateTime();
		MKKDateTime lastTime = new MKKDateTime(gpLastTime); // HHmm 
		if(!MKKDateTimeUtil.isBeforeTime(now, lastTime)) {
			MkkLogger.log(MkkLevel.INFO, String.format("checkEmtiaTransformLastTime : Time is up !! >> now : %s, lastTime : %s", 
					now.toFormatedDateTimeString(MKKDateTimeFormat.DateWithHourMin_Dot), 
					gpLastTime));
			
			throw new KSPException(DS005_errorCode, "Talep İletim Son Saati (" + gpLastTime + " ) geçtiği için işlem yapılamaz", new String[] { gpLastTime });
		}
	}	
	
	public static String[] getEmtiaCoefficientAndLimits(String secTypeCode) {
		String gpEmtiaCoefficient = CacheUtil.getGeneralParamValue(DarphaneConstants.GP_DARPHANE_EMTIA_COEFFICIENT, "");
		
		if(StringUtils.isNotBlank(gpEmtiaCoefficient)) {
			// Example : DSA,50,10;DSG,100,20
			String[] emtiaCoefficients =  gpEmtiaCoefficient.split(CSV_DELIMITER_SEMICOLON);
			for (String emtiaCoefficient : emtiaCoefficients) {
				String[] limits = emtiaCoefficient.split(CSV_DELIMITER);
				if(limits[0].equals(secTypeCode))
					return limits;
			}
		}
		
		return new String[0];
	}
	
	public static String getEmtiaDailyLimit(String secTypeCode) {
		String gpEmtiaDailyLimit = CacheUtil.getGeneralParamValue(DarphaneConstants.GP_DARPHANE_EMTIA_DAILY_LIMIT, "");
		
		if(StringUtils.isNotBlank(gpEmtiaDailyLimit)) {
			// Example : DSA,100000;DSG,200000
			String[] emtiaCoefficients =  gpEmtiaDailyLimit.split(CSV_DELIMITER_SEMICOLON);
			for (String emtiaCoefficient : emtiaCoefficients) {
				String[] limits = emtiaCoefficient.split(CSV_DELIMITER);
				if(limits[0].equals(secTypeCode))
					return limits[1];
			}
		}
		
		return "";
	}
}