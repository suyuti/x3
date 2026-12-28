package tr.com.mkk.ksp.securities.kap;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAYDI_IHRAC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMETDURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class KAPTMServices {
	
	@MksService(serviceName = MksServiceEnum.KAP4_SECURITIES_SAVE_OR_UPDATE_ISIN)
	public SP createOrUpdateIsinAndDetailsByKap(SP spIn) throws KSPException {
		// Check mandatory fields before MKS service mapping
		KAPTMValidator.checkMandatoryFields(spIn, KSPConstants.KAP4_PURPOSE_CAPITAL_MARKET_INSTRUMENT);
		
		// ---------------------------------------- TM10 Service Call ----------------------------------------------
		SP tm10ServiceSP = KAPTMMapper.mapForTM10(spIn);
		
		Isin isin = SecuritiesUtil._getIsin(tm10ServiceSP.getAsString(PARAM_KEY_ISIN), "");
		boolean isUpdate = isin != null;

		String logPrefix = String.format("createOrUpdateIsinAndDetailsByKap [ %s ] [ %s ] >> ", spIn.getAsStringNotFound(MESSAGE_PARAM_SENDER_REFERENCE), (isUpdate ? KSPConstants.OP_TYPE_UPDATE : KSPConstants.OP_TYPE_NEW));
		
		KAPTMValidator.validateForTM12(tm10ServiceSP, isUpdate);
		
		MkkLogger.log(MkkLevel.INFO, logPrefix.concat("TM12 service parameters mapped and validated"));
		if(isUpdate)
			tm10ServiceSP.put(PARAM_KEY_KIYMETDURUMU, isin.getIsinsMics().getSecStat());
		
		tm10ServiceSP.setServiceName(isUpdate ?  MksServiceEnum.SECURITIES_UPDATE_ISIN : MksServiceEnum.SECURITIES_SAVE_ISIN);
		ServiceExecuter.execute(tm10ServiceSP);
		
		String secEntryOid = tm10ServiceSP.getAsString(PARAM_KEY_SEC_ENTRY_OID);
		
		// ---------------------------------------- TM11 Service Call ----------------------------------------------
		String processType  = (isUpdate ? SecuritiesConstants.STAT_GUNCELLEME : SecuritiesConstants.STAT_GIRIS);
		String secClassCode = tm10ServiceSP.getAsString(PARAM_KEY_KIYMET_SINIFI);
		
		String isinOid = approveIsin(tm10ServiceSP, processType, secEntryOid, secClassCode);
		
		// ---------------------------------------- TM66 Service Call ----------------------------------------------
		SP tm66ServiceSP = KAPTMMapper.mapForTM66(spIn, isinOid, secClassCode);
		tm66ServiceSP.put(PARAM_KEY_SEC_ENTRY_OID, secEntryOid);
		tm66ServiceSP.put(PARAM_KEY_KIYMET_SINIFI, secClassCode);
		tm66ServiceSP.put(PARAM_KEY_KIYMET_TIPI  , tm10ServiceSP.getAsString(PARAM_KEY_KIYMET_TIPI));
		tm66ServiceSP.put(PARAM_KEY_SEC_TYPE_DESC, tm10ServiceSP.getAsString(PARAM_KEY_SEC_TYPE_DESC));
		tm66ServiceSP.put(PARAM_KEY_SATIS_SEKLI  , tm10ServiceSP.getAsString(PARAM_KEY_SATIS_SEKLI));
		tm66ServiceSP.put(PARAM_KEY_KAYDI_IHRAC  , tm10ServiceSP.getAsString(PARAM_KEY_KAYDI_IHRAC));
		
		KAPTMValidator.validateForTM66(tm66ServiceSP);
		
		MkkLogger.log(MkkLevel.INFO, logPrefix.concat("TM66 service parameters mapped and validated"));
		
		tm66ServiceSP.setServiceName(isUpdate ? MksServiceEnum.SECURITIES_TM66_PROCESS_UPDATE : MksServiceEnum.SECURITIES_TM66_PROCESS_NEW);
		ServiceExecuter.execute(tm66ServiceSP);
		
		MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Security Entry created : " + secEntryOid));
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.KAP4_SECURITIES_CANCEL_ISIN)
	public SP cancelIsinAndDetailsByKap(SP spIn) throws KSPException {
		SP cancelServiceSP = KAPTMMapper.mapForCancel(spIn); 
		Isin isin = SecuritiesUtil._getIsin(cancelServiceSP.getAsString(PARAM_KEY_ISIN), "");
		if (isin == null)
			throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
		
		cancelServiceSP.setServiceName(MksServiceEnum.SECURITIES_TM10_DELETE_ALL_RECORDS_RELATIONAL_TO_KAP);
		ServiceExecuter.execute(cancelServiceSP);
		
		return new SP();
	}
	
	private static String approveIsin(SP tm10ServiceSP, String processType, String secEntryOid, String secClassCode) throws KSPException {
		SP tm11ServiceSP = KAPTMMapper.mapForTM11(tm10ServiceSP, processType, secEntryOid, secClassCode); 
		
		tm11ServiceSP.setServiceName(MksServiceEnum.SERVICE_SECURITIES_ISIN_MIC_APPROVE);
		ServiceExecuter.execute(tm11ServiceSP);
		
		return tm11ServiceSP.getAsString(PARAM_KEY_ISIN_OID);
	}

}