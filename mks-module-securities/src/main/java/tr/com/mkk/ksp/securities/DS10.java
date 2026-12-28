package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELIVERY_METHOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DISTRICT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ID_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MOBILE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTAL_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOWNSHIP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_WARD;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.DarphaneConstants;
import tr.com.mkk.ksp.securities.internal.DarphaneUtil;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;
import tr.com.mkk.ksp.securities.orm.EmtiaTransformLog;

@Component(name = MksComponent.Securities)
public class DS10 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS10_SAVE_EMTIA_TRANSFORM)
	public SP saveEmtiaTransform(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			// DS005
			DarphaneUtil.checkEmtiaTransformLastTime();
			
			// Incoming parameters
			String msgIdOid       = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String mbrId          = spIn.getAsString(PARAM_KEY_MBR_ID);
			String mbrAccNo       = spIn.getAsString(PARAM_KEY_MBR_ACC_NO);
			String mic            = spIn.getAsString(PARAM_KEY_MIC);
			String isin           = spIn.getAsString(PARAM_KEY_ISIN);
			String addDefCode     = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String deliveryMethod = spIn.getAsString(PARAM_KEY_DELIVERY_METHOD);
			String description    = spIn.getAsString(PARAM_KEY_DESCRIPTION);
			BigDecimal certAmount = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
			
			// Validations and finding parameters
			SP isinMicSP          = validateIsinMicAndGetSP(mic, isin);
			String isinMicOid     = isinMicSP.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String secTypeCode    = isinMicSP.getAsString(PARAM_KEY_DET_CLASS_CODE);
			String mbrOid         = DarphaneUtil.getMemberOid(mbrId);
			String csdIdOid       = DarphaneUtil.getAccountOid(mbrId, mbrAccNo);
			String addDefCodeOid  = DarphaneUtil.getAddDefCodeOid(addDefCode);
			String subAccOid      = new SubAccountModel().findBySubAccCode(SERBEST).getObjid();
			SP investorSP         = DarphaneUtil.getAccountInvestors(csdIdOid);
			String registryNoOid  = investorSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_INV_OID);
			SP addressSP          = DarphaneUtil.getInvestorAddress(registryNoOid);
			
			// DS003
			DarphaneUtil.checkTransformDailyLimit(registryNoOid, secTypeCode, certAmount);
			
			// DS004
			DarphaneUtil.checkTransformCoefficientAndLimits(secTypeCode, certAmount);
			
			// DS011
			int investorCount = investorSP.getSize(PARAM_KEY_LIST);
			if(investorCount == 0)
				throw new KSPException(ErrorConstants.DS011_errorCode, "Teslimata Konu Hesaba ait Sicil bulunamadı.");
			
			// DS007	
			if(investorCount > 1)
				throw new KSPException(ErrorConstants.DS007_errorCode, "Fiziki teslim talebi yapılan hesap Tekil olmalıdır.");
			
			// DS006
			if (deliveryMethod.equals(DarphaneConstants.DELIVERY_METHOD_ADDRESS)
			        && !addressSP.getAsStringNotFound(PARAM_KEY_COUNTRY_CODE).equals(TURKIYE))
				throw new KSPException(DS006_errorCode, "Fiziki Teslimat Yöntemi \"Adrese Teslimat\" ise Fiziki teslim talebi yapılan yatırımcıya ait sistemde adres tanımlı olmalı ve adresin Ülke bilgisi \"TÜRKİYE CUMHURİYETİ\" olmalıdır.");
			
			// DS008
			if(!addressSP.existsAndNotBlank(PARAM_KEY_MOBILE))
				throw new KSPException(DS008_errorCode, "Fiziki teslim talebi yapılan yatırımcıya ait sistemde Cep Telefonu bilgisi sitemde tanımlı olmalıdır");
				
			// DS009
			BigDecimal currentBalance = DarphaneUtil.getBalance(csdIdOid, isinMicOid, subAccOid, addDefCodeOid);
			if(certAmount.compareTo(currentBalance) > 0)
				throw new KSPException(DS009_errorCode, "Teslimata Konu Sertifika Adedi Mevcut Bakiyeden büyük olamaz.");
			
			// Investor Infos
			String firstName   = investorSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_FIRST_NAME);
			String lastName    = investorSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_LAST_NAME);
			String title       = investorSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_TITLE);
			String mernis      = investorSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_MERNIS);
			String taxNo       = investorSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_TAX_NO);
			String idSerialNo  = investorSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_ID_SERIAL_NO);
			String identityNo  = DarphaneUtil.getIdentityNo(mernis, taxNo, idSerialNo);
						
			// Address Infos
			String mobile      = addressSP.getAsString(PARAM_KEY_MOBILE);  
			String email       = addressSP.getAsString(PARAM_KEY_EMAIL1);
			String countyCode  = addressSP.getAsString(PARAM_KEY_TOWNSHIP);
			String cityCodeOid = addressSP.getAsString(PARAM_KEY_CITY_ID_OID);
			String countryCode = addressSP.getAsString(PARAM_KEY_COUNTRY_CODE);
			String openAddress = getInvestorOpenAddress(addressSP);
			County county      = new CountyModel().findCountyByCode(countyCode);
			Country country    = new CountryModel().findByCountryCode(countryCode);

			EmtiaTransform newTranform = new EmtiaTransform();
			newTranform.setOrderId(HibernateUtil.getSequenceValue(DarphaneConstants.SEQ_DARPHANE_ORDER_ID));
			newTranform.setRequestDate(new MKKDateTime().getDateTime());
			newTranform.setMbrIdOid(mbrOid);
			newTranform.setCsdAccIdOid(csdIdOid);
			newTranform.setSubAccCodeOid(new SubAccountModel().findBySubAccCode(SERBEST).getObjid());
			newTranform.setIsinMicOid(isinMicOid);
			newTranform.setAddDefCodeOid(addDefCodeOid);
			newTranform.setRequestAmount(certAmount);
			newTranform.setDeliveryMethod(deliveryMethod);
			newTranform.setCommentary(description);
			newTranform.setOpStat(OP_STAT_GIRIS);
			newTranform.setRegistryNoOid(registryNoOid);
			newTranform.setFirstName(firstName);
			newTranform.setLastName(lastName);
			newTranform.setTitle(title);
			newTranform.setIdNo(identityNo);
			newTranform.setMobile(mobile);
			newTranform.setEmail(email);
			newTranform.setAddress(openAddress);
			newTranform.setCityCodeOid(cityCodeOid);
			newTranform.setCountyCodeOid(county   != null ? county.getObjid()  : "");
			newTranform.setCountryCodeOid(country != null ? country.getObjid() : "");
			
			Session session = HibernateUtil.getSession();
			session.save(newTranform);
			
			EmtiaTransformLog newTranformLog = new EmtiaTransformLog();
			newTranformLog.setEmtiaTransform(newTranform);
			newTranformLog.setMsgIdOid(msgIdOid);
			newTranformLog.setNewOpStat(OP_STAT_GIRIS);
			session.save(newTranformLog);
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	private static SP validateIsinMicAndGetSP(String mic, String isin) throws KSPException{
		SP isinsMicSP = new SP();
		isinsMicSP.put(PARAM_KEY_MIC , mic);
		isinsMicSP.put(PARAM_KEY_ISIN, isin);
		isinsMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		isinsMicSP = ServiceExecuter.execute(isinsMicSP);
		if (!(isinsMicSP.existsKey(PARAM_KEY_ISIN_MIC_OID)))
			throw new KSPException(H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });
		
		// DS010
		List<String> darphaneSecTypeList = DarphaneUtil.getDarphaneSecTypeList();
		if(!darphaneSecTypeList.contains(isinsMicSP.getAsString(PARAM_KEY_DET_CLASS_CODE))) {
			String darphaneSecTypes = String.join(KSPConstants.GENERAL_PARAM_DELIMITER, darphaneSecTypeList);
			throw new KSPException(DS010_errorCode, "Teslimata Konu ISIN ın kıymet tipi " + darphaneSecTypes + " den biri olmalıdır.", new String[] { darphaneSecTypes });
		}
	
		return isinsMicSP;
	}
	
	private static String getInvestorOpenAddress(SP addressSP) throws KSPException{
		String address1    = addressSP.getAsString(PARAM_KEY_ADDRESS1);
		String address2    = addressSP.getAsString(PARAM_KEY_ADDRESS2);
		String address3    = addressSP.getAsString(PARAM_KEY_ADDRESS3);
		String ward        = addressSP.getAsString(PARAM_KEY_WARD);
		String district    = addressSP.getAsString(PARAM_KEY_DISTRICT);
		String postalCode  = addressSP.getAsString(PARAM_KEY_POSTAL_CODE);
		
		StringBuilder addressBuilder = new StringBuilder();
		addressBuilder.append(Tools.defaultEmptyIfNull(address1));
		addressBuilder.append(" ");
		addressBuilder.append(Tools.defaultEmptyIfNull(address2));
		addressBuilder.append(" ");
		addressBuilder.append(Tools.defaultEmptyIfNull(address3));
		addressBuilder.append(" ");
		addressBuilder.append(Tools.defaultEmptyIfNull(ward));
		addressBuilder.append(" ");
		addressBuilder.append(Tools.defaultEmptyIfNull(district));
		addressBuilder.append(" ");
		addressBuilder.append(Tools.defaultEmptyIfNull(postalCode));
		
		return addressBuilder.toString();
	}
}