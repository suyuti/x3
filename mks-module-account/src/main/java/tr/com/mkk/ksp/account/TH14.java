package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_PROCESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hesap ile kimlik eşleştirme, güncelleme ve iptal işlemleri yapılır.
 */
@Component(name = MksComponent.Account)
public class TH14 implements KSPConstants, ErrorConstants {
	private static final int MAXADDRESSLENGTH = 100;
	private static final int MAX_PHONE_LENGTH = 15;
	
	
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@MksService(serviceName = MksServiceEnum.TH14_GET_INVESTORS_AND_ADDRESS)
	public SP getInvestorsAndAddress(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			String mbrId = spIn.get(PARAM_KEY_MEMBER_ID).toString();
			String accNo = spIn.get(PARAM_KEY_ACC_NO).toString();
			
			boolean isAccWithOutRegistry = false;
			
			Account account = AccountUtil.getAccount(mbrId, accNo, true);
			if(account!=null) {
				String[] accClassList = CacheUtil.getGeneralParamValue(AccountConstants.GP_ACC_CLASS_LIST_WITHOUT_REGISTRY, "5,7,9").split(",");
				
				if(accClassList != null) {
					String accClass = account.getAccountClass().getAccClass();
					for(String accClassValue : accClassList)
						if(StringUtils.equals(accClass, accClassValue)) {
							isAccWithOutRegistry = true;
							break;
						}
				}
			}
			
			List<TempInvestor> tempInvestorList = AccountUtil.getTempInvestorsNotON(mbrId, accNo);

			int index = 0;
			for (TempInvestor tempInvestor : tempInvestorList) {
				
				if(isAccWithOutRegistry) {
					TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
					
					if(tempAccsInMbr == null || StringUtils.equals(tempAccsInMbr.getRecordStatus(),KSPConstants.STATUS_DELETED))
						continue;
				}
				
				spOut.put("TABLE", index, "MERNIS", 			tempInvestor.getInvStat()																		);
				spOut.put("TABLE", index, "MALIYE", 			tempInvestor.getMaliyeStat()																	);
				spOut.put("TABLE", index, "DOGUM_TARIHI", 		tempInvestor.getBirthDate()																		);
				spOut.put("TABLE", index, "DOGUM_YERI", 		tempInvestor.getBirthPlace()																	);
				spOut.put("TABLE", index, "ULKE", 				tempInvestor.getCountry()  != null ? tempInvestor.getCountry().getCountryCode() : ""			);
				spOut.put("TABLE", index, "BABA_ADI", 			tempInvestor.getFatherName()																	);
				spOut.put("TABLE", index, "ADI", 				tempInvestor.getFirstName()																		);
				spOut.put("TABLE", index, "UYRUK", 				tempInvestor.getForeignFlg()																	);
				spOut.put("TABLE", index, "CINSIYETI",			tempInvestor.getGender()																		);
				spOut.put("TABLE", index, "KIMLIK_TIPI", 		tempInvestor.getGercekTuzel()																	);
				spOut.put("TABLE", index, "KIMLIK_SERI_NO", 	tempInvestor.getIdSerialNo()																	);
				spOut.put("TABLE", index, "SOYADI", 			tempInvestor.getLastName()																		);
				spOut.put("TABLE", index, "ANNE_ADI", 			tempInvestor.getMotherName()																	);
				spOut.put("TABLE", index, "MKK_SICIL_NO",		tempInvestor.getRegistryNo() == 0 ? "" : tempInvestor.getRegistryNo() + ""						);
				spOut.put("TABLE", index, "SEKTOR", 			tempInvestor.getSector()    != null ? tempInvestor.getSector().getSectorCode() : ""				);
				spOut.put("TABLE", index, "ALT_SEKTOR", 		tempInvestor.getSubSector() != null ? tempInvestor.getSubSector().getSubSectorCode() + "" : ""	);
				spOut.put("TABLE", index, "SEKTOR_DESC", 		tempInvestor.getSector()    != null ? tempInvestor.getSector().getSectorDesc() : ""				);
				spOut.put("TABLE", index, "ALT_SEKTOR_DESC", 	tempInvestor.getSubSector() != null ? tempInvestor.getSubSector().getSubSectorDesc() + "" : ""	);
				spOut.put("TABLE", index, "SWIFT_KODU", 		tempInvestor.getLei()																			);
				spOut.put("TABLE", index, "VERGI_KIMLIK_NO", 	tempInvestor.getTaxNo()																			);
				spOut.put("TABLE", index, "VERGI_DAIRESI", 		tempInvestor.getTaxDept()																		);
				spOut.put("TABLE", index, "MUKELLEF_TURU", 		tempInvestor.getTaxpayerType()																	);
				spOut.put("TABLE", index, "UNVANI", 			tempInvestor.getTitle()																			);
				spOut.put("TABLE", index, "ORTAKLIK_ORANI", 	tempInvestor.getPartnerPct() != null ? tempInvestor.getPartnerPct().toString() : ""				);
				spOut.put("TABLE", index, "MK_FLAG", 			tempInvestor.getMkFlag() != null ? tempInvestor.getMkFlag() : "0"								);
				
				if (tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK) && tempInvestor.getForeignFlg().equals(UYRUK_TIPI_YABANCI))
					spOut.put("TABLE", index, "YABANCI_KIMLIK_NO", tempInvestor.getMernis() != null ? tempInvestor.getMernis().toString() : ""					);
				else
					spOut.put("TABLE", index, "TC_KIMLIK_NO", tempInvestor.getMernis() != null ? tempInvestor.getMernis().toString() : ""						);
					
				List<TempAddress> tempAddressList = AddressUtil.getAddresses(tempInvestor);
				for (TempAddress tempAddress : tempAddressList) {
					
					City city = CacheHelper.getCacheByOid(tempAddress.getCityIdOId(), City.class);
					String cityCode = city != null ? city.getCityCode() : "";					
					String addressType = tempAddress.getAddressClass();
					
					if (addressType.equals("I")) {
						spOut.put("TABLE", index, "ADRES_TIPI", 					addressType					);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_ADRES_TURU", 		tempAddress.getAddressType());
						spOut.put("TABLE", index, "ADRES_IRTIBAT_ULKE", 			tempAddress.getCountryCode());
						spOut.put("TABLE", index, "ADRES_IRTIBAT_ADRES1", 			tempAddress.getAddress1()	);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_ADRES2", 			tempAddress.getAddress2()	);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_ADRES3", 			tempAddress.getAddress3()	);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_SEMT", 			tempAddress.getDistrict()	);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_MAHALLE", 			tempAddress.getWard()		);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_POSTA_KODU", 		tempAddress.getPostalCode()	);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_IL", 				cityCode					);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_ILCE", 			tempAddress.getTownship()	);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_YABANCI_IL", 		tempAddress.getCityName()	);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_YABANCI_BOLGE", 	tempAddress.getState()		);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_CEP", 				tempAddress.getMobile()		);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_EMAIL1", 			tempAddress.getEmail1()		);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_EMAIL2", 			tempAddress.getEmail2()		);
						spOut.put("TABLE", index, "ADRES_IRTIBAT_EMAIL3", 			tempAddress.getEmail3()		);
					}
				}
				
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.TH14_SAVE)
	public SP save(SP spIn) throws KSPException {
		SP authBag = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			validate(spIn);

			String processType 	= spIn.get("PROCESS_TYPE").toString(); // GIRIS,GUNCELLE
			String mbrID 		= spIn.get("MEMBER_ID").toString();
			String accNo 		= spIn.get("ACC_NO").toString();
			String userCode 	= spIn.get("SENDER").toString();
			String oldMsgIdOid  = "";
			BigDecimal oldMsgSeqNo = null;

			Member member = AccountUtil.getMember(mbrID);
			if (member == null) 
				throw new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrID });
			
			Account account = AccountUtil.getAccount(mbrID, accNo, true);
			if (account == null || AccountUtil.hasAccInvestors(mbrID, accNo))													
				throw new KSPException(TM91_errorCode,"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");

			if (account.getAccType().equals(KSPConstants.HESAP_TIPI_HAMILINE))
				throw new KSPException(Y129_errorCode, "Eşleştirilecek hesap hamiline olmamalıdır");

			if (processType.equals("GIRIS") && AccountUtil.getTempAccInMbr(mbrID, accNo, "") != null)
					throw new KSPException(TM92_errorCode, "EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait bir kayıt olmamalıdır.");
			else if (processType.equals("GUNCELLE")) {
				TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbrNotON(mbrID, accNo);
				
				if (tempAccsInMbr != null) {
					List<TempInvestor> tempInvestorList = AccountUtil.getTempInvestors(tempAccsInMbr);
					
					for (TempInvestor tempInvestor : tempInvestorList) {
						
						List<TempAddress> tempAddressList = AddressUtil.getAddresses(tempInvestor);
						
						for (TempAddress tempAddress : tempAddressList) {
							tempAddress.setRecordStatus(STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(tempAddress);
						}
						
						oldMsgSeqNo = tempInvestor.getMsgSeqNo();
						
						tempInvestor.setRecordStatus(STATUS_DELETED);
						EntityUtil.saveOrUpdateEntity(tempInvestor);
					}
					
					if(spIn.existsKey(PARAM_KEY_BATCH_PROCESS))
						oldMsgIdOid = tempAccsInMbr.getMsgIdOid();
					
					
					tempAccsInMbr.setRecordStatus(STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(tempAccsInMbr);
					session.flush();
				}
			}

			int rowCount = spIn.getSize("TABLE");// yatırımcı tablosu
			if (account.getJointAcc().equals(TEKIL_HESAP) && rowCount > 1)
				throw new KSPException(Y187_errorCode, "Tekil hesaplar ile birden fazla kimlik eşleştirilemez.");

			if (account.getJointAcc().equals(MUSTEREK_HESAP) && rowCount < 2)
				throw new KSPException(TM99_errorCode, "Müşterek hesaplar için birden fazla kimlik olmalı");

			if (account.getJointAcc().equals(MUSTEREK_HESAP)) {
				BigDecimal sumPartnerPct = new BigDecimal(0);
				
				for (int i = 0; i < rowCount; i++) {
					BigDecimal partnerPct = spIn.get("TABLE", i, "ORTAKLIK_ORANI").toString().equals("") ? new BigDecimal(0) : spIn.get("TABLE", i, "ORTAKLIK_ORANI").toBigDecimal();
					sumPartnerPct = sumPartnerPct.add(partnerPct);
				}
				
				if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_ORANSAL) && (sumPartnerPct.compareTo(new BigDecimal(100)) != 0))
					throw new KSPException(TM96_errorCode, "Ortaklık payı toplamları 100 olmalıdır");
				
				if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_MUTESELSIL) && (sumPartnerPct.compareTo(new BigDecimal(100).multiply(new BigDecimal(rowCount))) != 0))
					throw new KSPException(TM96_errorCode, "Ortaklık payları müşterek müteselsil hesaplar için 100 olmalıdır.");
			}

			ArrayList<String> arrEqual = new ArrayList<>();
			for (int i = 0; i < rowCount; i++) {
				
				String firstName = spIn.get("TABLE", i, "ADI").toString().trim();
				String lastName  = spIn.get("TABLE", i, "SOYADI").toString().trim();
				String birthDate = spIn.get("TABLE", i, "DOGUM_TARIHI").toString().trim();
				
				if (!"".equals(birthDate))
					birthDate = birthDate.substring(0, 4);
				
				String taxNo = spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim();
				String title = StringUtils.isNotBlank(spIn.get("TABLE", i, "UNVANI").toString())?spIn.get("TABLE", i, "UNVANI").toString().trim():"";
				String regNo = spIn.get("TABLE", i, "MKK_SICIL_NO").toString().trim();
				String matchString = firstName + lastName + regNo + birthDate + taxNo + title;
				
				if (arrEqual.contains(matchString)) 
					throw new KSPException(Y159_errorCode, "Hesap Müşterek ise eşleştirilen kimlikler birbirinden farklı olmalıdır.");
				else
					arrEqual.add(matchString);
			}

			spIn.put("MEMBER_ID", 		 mbrID);
			spIn.put("ACC_NO", 			 accNo);
			spIn.put("ACC_CLASS", 		 account.getAccountClass().getAccClass());
			spIn.put("ACC_TYPE", 		 account.getAccType());
			spIn.put("JOINT_ACC", 		 account.getJointAcc());
			spIn.put("PARTNERSHIP_TYPE", account.getAccPartnershipType());
			spIn.put("PROCESS_TYPE", 	 processType);

			SP serviceSP = new SP();

			for (int i = 0; i < rowCount; i++) {
				serviceSP.clear();
				
				if(spIn.existsKey(PARAM_KEY_BATCH_PROCESS))
					serviceSP.put("OLD_MSG_ID_OID", oldMsgIdOid);
				
				serviceSP.putAll(spIn);

				if(spIn.existsKey(PARAM_KEY_BATCH_PROCESS))
					serviceSP.put("ORDER_INDEX", oldMsgSeqNo);
				else
					serviceSP.put("ORDER_INDEX", i);
				
				String domReal 		= spIn.get("TABLE", i, "UYRUK").toString();
				String real 		= spIn.get("TABLE", i, "KIMLIK_TIPI").toString();
				String partnerPct 	= spIn.get("TABLE", i, "ORTAKLIK_ORANI").toString();
				String taxPayerType = spIn.get("TABLE", i, "MUKELLEF_TURU").toString();
				
				serviceSP.put("UYRUK", 			domReal);
				serviceSP.put("KIMLIK_TIPI", 	real);
				serviceSP.put("ORTAKLIK_ORANI", partnerPct);
				serviceSP.put("MUKELLEF_TURU", 	taxPayerType);
				serviceSP.put("MKK_SICIL_NO", 	spIn.get("TABLE", i, "MKK_SICIL_NO").toString());
				
				if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
					serviceSP.put("ADI", 			 	spIn.get("TABLE", i, "ADI").toString().trim());
					serviceSP.put("SOYADI", 		 	spIn.get("TABLE", i, "SOYADI").toString().trim());
					serviceSP.put("TC_KIMLIK_NO", 	 	spIn.get("TABLE", i, "TC_KIMLIK_NO").toString().trim());
					serviceSP.put("DOGUM_TARIHI", 	 	spIn.get("TABLE", i, "DOGUM_TARIHI").toString().trim());
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
					serviceSP.put("UNVANI", 		 	spIn.get("TABLE", i, "UNVANI").toString().trim());
					serviceSP.put("VERGI_KIMLIK_NO", 	spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					serviceSP.put("VERGI_DAIRESI", 	 	spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
					serviceSP.put("SWIFT_KODU", 	 	spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
					serviceSP.put("UNVANI", 		 	spIn.get("TABLE", i, "UNVANI").toString().trim());
					serviceSP.put("VERGI_KIMLIK_NO", 	spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					serviceSP.put("SWIFT_KODU", 	 	spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					serviceSP.put("VERGI_DAIRESI", 	 	spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
					serviceSP.put("UNVANI", 		 	spIn.get("TABLE", i, "UNVANI").toString().trim());
					serviceSP.put("SWIFT_KODU", 	 	spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					serviceSP.put("VERGI_KIMLIK_NO", 	spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					serviceSP.put("VERGI_DAIRESI",   	spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
					serviceSP.put("ADI", 			 	spIn.get("TABLE", i, "ADI").toString().trim());
					serviceSP.put("SOYADI", 		 	spIn.get("TABLE", i, "SOYADI").toString().trim());
					serviceSP.put("KIMLIK_SERI_NO",  	spIn.get("TABLE", i, "KIMLIK_SERI_NO").toString().trim());
					serviceSP.put("BABA_ADI", 		 	spIn.get("TABLE", i, "BABA_ADI").toString().trim());
					serviceSP.put("ANNE_ADI", 		 	spIn.get("TABLE", i, "ANNE_ADI").toString().trim());
					serviceSP.put("ULKE", 			 	spIn.get("TABLE", i, "ULKE").toString().trim());
					serviceSP.put("DOGUM_YERI", 	 	spIn.get("TABLE", i, "DOGUM_YERI").toString().trim());
					serviceSP.put("DOGUM_TARIHI", 	 	spIn.get("TABLE", i, "DOGUM_TARIHI").toString().trim());
					serviceSP.put("CINSIYETI", 		 	spIn.get("TABLE", i, "CINSIYETI").toString().trim());
					serviceSP.put("VERGI_KIMLIK_NO", 	spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					serviceSP.put("YABANCI_KIMLIK_NO",  spIn.get("TABLE", i, "YABANCI_KIMLIK_NO").toString().trim());
					serviceSP.put("MK_FLAG", spIn.get("TABLE", i, "MK_FLAG").toString());
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
					serviceSP.put("UNVANI", 			spIn.get("TABLE", i, "UNVANI").toString().trim());
					serviceSP.put("SWIFT_KODU", 		spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					serviceSP.put("VERGI_KIMLIK_NO", 	spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					serviceSP.put("ULKE", 				spIn.get("TABLE", i, "ULKE").toString().trim());
					serviceSP.put("VERGI_DAIRESI", 		spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
					serviceSP.put("SEKTOR", 			spIn.get("TABLE", i, "SEKTOR").toString().trim());
					serviceSP.put("ALT_SEKTOR", 		spIn.get("TABLE", i, "ALT_SEKTOR").toString().trim());

				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
					serviceSP.put("UNVANI", 			spIn.get("TABLE", i, "UNVANI").toString().trim());
					serviceSP.put("SWIFT_KODU", 		spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					serviceSP.put("VERGI_KIMLIK_NO", 	spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					serviceSP.put("ULKE", 				spIn.get("TABLE", i, "ULKE").toString().trim());
					serviceSP.put("VERGI_DAIRESI", 		spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
				}
				else if (real.equals(KIMLIK_DIGER)) {
					serviceSP.put("UNVANI", 			spIn.get("TABLE", i, "UNVANI").toString().trim());
					serviceSP.put("VERGI_KIMLIK_NO", 	spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					serviceSP.put("VERGI_DAIRESI", 		spIn.get("TABLE", i, "VERGI_DAIRESI").toString());
					serviceSP.put("ULKE", 				spIn.get("TABLE", i, "ULKE").toString().trim());
					serviceSP.put("SWIFT_KODU", 		spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
				}

				String contactAdresType = spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES_TURU") != null ? spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES_TURU").toString() : "";

				if (!contactAdresType.equals("")) {
					serviceSP.put("ADRES_IRTIBAT_ADRES_TURU", contactAdresType);
					String contactCountry = spIn.get("TABLE", i, "ADRES_IRTIBAT_ULKE").toString();
					serviceSP.put("ADRES_IRTIBAT_ULKE", contactCountry);
					serviceSP.put("ADRES_IRTIBAT_ADRES1",     spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES1").toString());
					serviceSP.put("ADRES_IRTIBAT_ADRES2",     spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES2").toString());
					serviceSP.put("ADRES_IRTIBAT_ADRES3",     spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES3").toString());
					serviceSP.put("ADRES_IRTIBAT_SEMT",       spIn.get("TABLE", i, "ADRES_IRTIBAT_SEMT").toString());
					serviceSP.put("ADRES_IRTIBAT_POSTA_KODU", spIn.get("TABLE", i, "ADRES_IRTIBAT_POSTA_KODU").toString());

					if (contactCountry.equals(TURKIYE)) {
						serviceSP.put("ADRES_IRTIBAT_IL", 		spIn.get("TABLE", i, "ADRES_IRTIBAT_IL").toString());
						serviceSP.put("ADRES_IRTIBAT_MAHALLE", 	spIn.get("TABLE", i, "ADRES_IRTIBAT_MAHALLE").toString());						
					}
					else {
						serviceSP.put("ADRES_IRTIBAT_YABANCI_IL", 	 spIn.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_IL").toString());
						serviceSP.put("ADRES_IRTIBAT_YABANCI_BOLGE", spIn.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_BOLGE").toString());						
					}
					
					serviceSP.put("ADRES_IRTIBAT_ILCE",   spIn.get("TABLE", i, "ADRES_IRTIBAT_ILCE").toString());
					serviceSP.put("ADRES_IRTIBAT_CEP", 	  spIn.get("TABLE", i, "ADRES_IRTIBAT_CEP").toString());
					serviceSP.put("ADRES_IRTIBAT_EMAIL1", spIn.get("TABLE", i, "ADRES_IRTIBAT_EMAIL1").toString());
					serviceSP.put("ADRES_IRTIBAT_EMAIL2", spIn.get("TABLE", i, "ADRES_IRTIBAT_EMAIL2").toString());
					serviceSP.put("ADRES_IRTIBAT_EMAIL3", spIn.get("TABLE", i, "ADRES_IRTIBAT_EMAIL3").toString());
				}

				serviceSP.setServiceName(MksServiceEnum.ACCOUNT_NEW_MATCHING);
				ServiceExecuter.execute(serviceSP);
			}
			
			boolean isBatch = spIn.existsKey(PARAM_KEY_BATCH_PROCESS);
			
			if(!isBatch)
				authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP, AccountConstants.PURPOSE_MATCHING_CONFIRM);				
			
			
			if (isBatch || !authBag.isEmpty()) {
				TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrID, accNo, ESLESME_GIRIS, ESLESME_GUNCELLE);
				if (tempAccsInMbr != null) {
					SP confirmBag = new SP();
					confirmBag.putAll(serviceSP);
					confirmBag.put("MEMBER_ID", mbrID);
					confirmBag.put("ACC_NO", 	accNo);
					
					try {
						TH16.processOrder_MATCHING_CONFIRM(confirmBag);
					}
					catch (KSPException e) {
						tempAccsInMbr.setOpStat(ESLESME_GIRIS);
						EntityUtil.saveOrUpdateEntity(tempAccsInMbr);
						session.flush();
						ExceptionHandler.throwException(e);
					}
				}
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	

	/**
	 * Hesap-kimlik eşleştirme giriş geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void newMatchingValidator(SP spin) throws KSPException {
	}

	/**
	 * Hesap-kimlik eşleştirme iptal geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void deleteMatchingValidator(SP spin) throws KSPException {
	}

	/**
	 * Zorunlu alan ve uzunluklarının kontrolleri
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void controlEmail(String email) throws KSPException {

		try {
			if (!email.equals("")) {
				Pattern p = Pattern.compile(EMAIL_REG_EX);
				Matcher m = p.matcher(email);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
	}

	public static SP validate(SP spin) throws KSPException {
		try {
			int rowCount = spin.getSize("TABLE");
			final int mernisNoLength = 11;
			final int postaKodTRLength = 5;
			final int postaKodYBLength = 10;
			final int adSoyadLength = 50;
			final int birthPlaceLength = 50;
			final int titleLength = 100;
			final int districtLength = 20;
			final int mahKoyLength = 50;
			final int wardLength = 50;
			final int emailLength = 100;
			String adres1 = "";
			String adres2 = "";
			String adres3 = "";
			String semt = "";
			String il = "";
			String ilce = "";
			String yabanciIl = "";
			String email = "";
			String cepTel = "";
			String postaKodu = "";
			String contactCountry = "";
			String mahKoy = "";

			for (int i = 0; i < rowCount; i++) {

				if ((spin.existsKey("TABLE", i, "ADI")    && AccountUtil.iscontainComma(spin.getAsString("TABLE", i, "ADI"))) ||
					(spin.existsKey("TABLE", i, "SOYADI") && AccountUtil.iscontainComma(spin.getAsString("TABLE", i, "SOYADI"))) ||
					(spin.existsKey("TABLE", i, "UNVANI") && AccountUtil.iscontainComma(spin.getAsString("TABLE", i, "UNVANI"))))
					throw new KSPException(ErrorConstants.TH050_errorCode, "Ad, Soyad ve Ünvan bilgilerinde Virgül olamaz. kontrolü sağlanmalıdır.");

				if (spin.existsKey("TABLE", i, "UNVANI") && spin.getAsString("TABLE", i, "UNVANI").length() > titleLength) {
					throw new KSPException(TM543_errorCode, "Unvan sahasinin uzunlugu max.100 karakter olmalidir.");
				}

				if ((spin.existsKey("TABLE", i, "UNVANI") && spin.getAsString("TABLE", i, "UNVANI").indexOf("&") > -1)
						|| (spin.existsKey("TABLE", i, "ADI") && spin.getAsString("TABLE", i, "ADI").indexOf("&") > -1) ||
						(spin.existsKey("TABLE", i, "SOYADI") && spin.getAsString("TABLE", i, "SOYADI").indexOf("&") > -1)) {
					throw new KSPException(TM559_errorCode, "Ad, soyad, unvan bilgisi & karekteri içermemelidir");
				}

				String domReal = spin.get("TABLE", i, "UYRUK").toString();// Uyruk
				// :
				// Yerli/yabancı
				if (!domReal.equals(UYRUK_YERLI) && !domReal.equals(UYRUK_YABANCI)) {
					throw new KSPException(TM93_errorCode, "Uyruğu Yerli veya Yabancı olmalıdır");
				}
				String real = spin.get("TABLE", i, "KIMLIK_TIPI").toString();// Kimlik
				// tipi
				// :
				// Gerçek,Tüzel,Fon,YatOrtk,Diğer
				if (!real.equals(KIMLIK_DIGER) && !real.equals(KIMLIK_FON) && !real.equals(KIMLIK_GERCEK) && !real.equals(KIMLIK_TUZEL)
						&& !real.equals(KIMLIK_YATORTK)) {
					throw new KSPException(TM94_errorCode, "Kimlik Tipi Gerçek, Tüzel, Fon,Yatırım ortaklığı veya diğer olmalıdır");
				}

				if (!spin.get("TABLE", i, "MKK_SICIL_NO").toString().equals("")) {
					if (spin.get("TABLE", i, "KIMLIK_TIPI").toString().equals(KIMLIK_GERCEK)) {

						if (spin.get("TABLE", i, "ADI").toString().equals(""))
							throw new KSPException(TM300_errorCode, "Yerli gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
						if (spin.get("TABLE", i, "SOYADI").toString().equals(""))
							throw new KSPException(TM301_errorCode, "Yerli gerçek yatırımcı için 'SoyAd' bilgisi zorunludur.");

					}
					else {
						if (spin.get("TABLE", i, "UNVANI").toString().equals(""))
							throw new KSPException(TM303_errorCode, "'Ünvan' bilgisi zorunludur.");

					}
				}
				else {
					// TM93, TM94 buradaydi, yukari alindi
					if ((!(real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)))
							&& !(spin.get("TABLE", i, "MUKELLEF_TURU").toString().equals(TAM_MUKELLEF)
									|| spin.get("TABLE", i, "MUKELLEF_TURU").toString().equals(DAR_MUKELLEF))))
						throw new KSPException(TM95_errorCode, "Kimlik tipi diğer değil ise Mükellef Türü Dar Mükellef veya Tam Mükellef olmalıdır");

					if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
						if (spin.get("TABLE", i, "ADI").toString().equals("")) {
							throw new KSPException(TM300_errorCode, "Yerli gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
						}
						if (spin.get("TABLE", i, "SOYADI").toString().equals("")) {
							throw new KSPException(TM301_errorCode, "Yerli gerçek yatırımcı için 'Soyad' bilgisi zorunludur.");
						}
						String mernisNo = spin.get("TABLE", i, "TC_KIMLIK_NO").toString();
						if (mernisNo.equals("")) {
							throw new KSPException(TM298_errorCode, "Yerli gerçek yatırımcı için 'Tc Kimlik No' billgisi zorunludur.");
						}
						else if (mernisNo.length() != mernisNoLength) {
							throw new KSPException(TM299_errorCode, "'TC Kimlik No' alanın uzunluğu 11 olmalıdır.");
						}
						else if (mernisNo.startsWith("0")) {
							throw new KSPException(TM649_errorCode, "Yabancı Kimlik/T.C Kimlik No alanına girilen ilk değer '0' olamaz.");
						}
						if (spin.get("TABLE", i, "DOGUM_TARIHI").toString().equals("")) {
							throw new KSPException(TM302_errorCode, "Yerli gerçek yatırımcı için 'Dogum Tarihi' bilgisi zorunludur.");
						}

					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
						if (spin.get("TABLE", i, "UNVANI").toString().equals("")) {
							throw new KSPException(TM303_errorCode, "'Ünvan' bilgisi zorunludur.");
						}

						if (spin.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							throw new KSPException(TM305_errorCode, "Yerli tüzel yatırımcı için 'Vergi Dairesi' bilgisi zorunludur.");
						}
						String taxNo = spin.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi
						// No
						if (taxNo.equals("")) {
							throw new KSPException(TM296_errorCode, "Yerli tüzel yatırımcı için 'Vergi No' bilgisi zorunludur.");
						}
						else if (!InvestorUtil.checkTaxNo(taxNo)) {
							throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
						}

					}
					else if (real.equals(KIMLIK_YATORTK)) {
						if (!domReal.equals(UYRUK_YERLI)) {
							throw new KSPException(TM435_errorCode, "Kimlik tipi yatırım ortaklığı ise, uyrugu yerli olmalıdır.");
						}
						if (spin.get("TABLE", i, "UNVANI").toString().equals("")) {
							throw new KSPException(TM303_errorCode, "'Ünvan' bilgisi zorunludur.");
						}

						if (spin.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							throw new KSPException(TM305_errorCode, "Yerli tüzel yatırımcı için 'Vergi Dairesi' bilgisi zorunludur.");
						}
						String taxNo = spin.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi
						// No
						if (taxNo.equals("")) {
							throw new KSPException(TM296_errorCode, "Yerli tüzel yatırımcı için 'Vergi No' bilgisi zorunludur.");
						}
						else if (!InvestorUtil.checkTaxNo(taxNo)) {
							throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
						}

					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
						if (spin.get("TABLE", i, "UNVANI").toString().equals("")) {
							throw new KSPException(TM303_errorCode, "Yerli fon için 'Ünvan' bilgisi zorunludur.");
						}
						if (spin.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							throw new KSPException(TM305_errorCode, "Yerli fon için 'Vergi Dairesi' bilgisi zorunludur.");
						}
						String taxNo = spin.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi
						// No
						if (taxNo.equals("") && spin.get("TABLE", i, "MUKELLEF_TURU").toString().equals(TAM_MUKELLEF)) {
							throw new KSPException(TM296_errorCode, "Yerli fon için 'Vergi No' bilgisi zorunludur.");
						}
						else if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
							throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {

						boolean vergiNoSelected = spin.get("TABLE", i, "RD_VERGI_NO_SELECTED").toBoolean();
						boolean yabanciKimlikNoSelected = spin.get("TABLE", i, "RD_YABANCI_KMLK_NO_SELECTED").toBoolean();
						boolean maviKartSelected = spin.existsKey("TABLE", i, "MK_FLAG") ? spin.get("TABLE", i, "MK_FLAG").toBoolean() : false;

						if (vergiNoSelected && yabanciKimlikNoSelected)
							throw new KSPException(TH508_errorCode, "Yabancı Kimlik no/Vergi No bilgilerinden yalnızca biri girilmelidir.");

						if (spin.get("TABLE", i, "ADI").toString().equals("")) {
							throw new KSPException(TM300_errorCode, "Yabancı gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
						}
						if (spin.get("TABLE", i, "SOYADI").toString().equals("")) {
							throw new KSPException(TM301_errorCode, "Yabancı gerçek yatırımcı için 'Soyad' bilgisi zorunludur.");
						}

						if (vergiNoSelected) {
							if (spin.get("TABLE", i, "KIMLIK_SERI_NO").toString().equals("")) {
								throw new KSPException(TM819_errorCode, "Yabancı Gerçek yatırımcı için 'Kimlik Seri No' bilgisi zorunludur.");
							}

							if (spin.get("TABLE", i, "BABA_ADI").toString().equals("")) {
								throw new KSPException(TM306_errorCode, "Yabancı gerçek yatırımcı için 'Baba Adı' billgisi zorunludur.");
							}

							if (spin.get("TABLE", i, "ANNE_ADI").toString().equals("")) {
								throw new KSPException(TM307_errorCode, "Yabancı gerçek yatırımcı için 'Anne Adı' bilgisi zorunludur.");
							}

							if (spin.getAsString("TABLE", i, "BABA_ADI").length() > adSoyadLength) {
								throw new KSPException(TM468_errorCode, "Ad uzunlugu 50 karakterden fazla olmamalidir.");
							}

							if (spin.getAsString("TABLE", i, "ANNE_ADI").length() > adSoyadLength) {
								throw new KSPException(TM468_errorCode, "Ad uzunlugu 50 karakterden fazla olmamalidir.");
							}

							if (spin.get("TABLE", i, "ULKE").toString().equals("")) {
								throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
							}

							if (spin.get("TABLE", i, "DOGUM_YERI").toString().equals("")) {
								throw new KSPException(TM309_errorCode, "Yabancı gerçek yatırımcı için 'Doğum Yeri' billgisi zorunludur.");
							}

							if (spin.getAsString("TABLE", i, "DOGUM_YERI").length() > birthPlaceLength) {
								throw new KSPException(TM32_errorCode, "Yabancı gerçek yatırımcı için 'Doğum Yeri' billgisi zorunludur.");
							}

							if (spin.get("TABLE", i, "DOGUM_TARIHI").toString().equals("")) {
								throw new KSPException(TM302_errorCode, "Yabancı gerçek yatırımcı için 'Doğum Tarihi' bilgisi zorunludur.");
							}

							if (spin.get("TABLE", i, "CINSIYETI").toString().equals("")) {
								throw new KSPException(TM310_errorCode, "Yabancı gerçek yatırımcı için 'Cinsiyet' bilgisi zorunludur.");
							}
						}

						String taxPayerType = spin.get("TABLE", i, "MUKELLEF_TURU").toString();
						if (taxPayerType.equals(TAM_MUKELLEF)) {
							if (!spin.existsAndNotEmpty("TABLE", i, "KIMLIK_SERI_NO") && !spin.existsAndNotEmpty("TABLE", i, "YABANCI_KIMLIK_NO"))
								throw new KSPException(TH500_errorCode,
								        "Yabancı Gerçek yatırımcı tam mükellef girilmişse Kimlik Seri No veya Yabancı Kimlik No bilgilerinden biri zorunludur.");
						}

						String taxNo = spin.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi
						// No
						if (StringUtils.isNotEmpty(taxNo) && !(InvestorUtil.checkTaxNo(taxNo) || taxNo.length() == 0)
								&& !spin.existsAndNotEmpty("TABLE", i, "YABANCI_KIMLIK_NO")) {
							throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
						}

						if (taxPayerType.equals(DAR_MUKELLEF)) {
							boolean fromCSV = spin.existsKey("TABLE", i, "CSV_ORDER_NO");
							if (fromCSV) {
								if (!spin.existsAndNotEmpty("TABLE", i, "YABANCI_KIMLIK_NO")
										&& !spin.existsAndNotEmpty("TABLE", i, "VERGI_KIMLIK_NO")) {
									if (!spin.existsAndNotEmpty("TABLE", i, "ADI") ||
											!spin.existsAndNotEmpty("TABLE", i, "SOYADI") ||
											!spin.existsAndNotEmpty("TABLE", i, "DOGUM_TARIHI") ||
											!spin.existsAndNotEmpty("TABLE", i, "DOGUM_YERI") ||
											!spin.existsAndNotEmpty("TABLE", i, "KIMLIK_SERI_NO") ||
											!spin.existsAndNotEmpty("TABLE", i, "BABA_ADI") ||
											!spin.existsAndNotEmpty("TABLE", i, "ANNE_ADI") ||
											!spin.existsAndNotEmpty("TABLE", i, "ULKE") ||
											!spin.existsAndNotEmpty("TABLE", i, "CINSIYETI"))
										throw new KSPException(TH506_errorCode,
												"Yabancı Gerçek yatırımcı dar mükellef girilmişken Vergi No ve Yabancı Kimlik No boş ise Ad+Soyad+Doğum tarihi+Doğum Yeri+Kimlik Seri No+Baba Adı+Anne adı+Ülke+Cinsiyet bilgileri girilmelidir");
								}
							}
							else {
								if (yabanciKimlikNoSelected)
									if (!spin.existsAndNotEmpty("TABLE", i, "YABANCI_KIMLIK_NO"))
										throw new KSPException(TH501_errorCode,
												"Yabancı Gerçek yatırımcı dar mükellef girilmişken Yabancı Kimlik No seçilmiş ise Yabancı Kimlik no girilmelidir.");
							}
						}

						if (yabanciKimlikNoSelected) {
							if (!spin.existsAndNotEmpty("TABLE", i, "ADI"))
								throw new KSPException(TH502_errorCode,
										"Yabancı Gerçek yatırımcı tam mükellef girilmişse Vergi No veya Yabancı Kimlik No bilgilerinden biri zorunludur.");

							if (!spin.existsAndNotEmpty("TABLE", i, "SOYADI"))
								throw new KSPException(TH503_errorCode,
										"Yabancı Gerçek yatırımcı tam mükellef girilmişse Vergi No veya Yabancı Kimlik No bilgilerinden biri zorunludur.");

							if (!spin.existsAndNotEmpty("TABLE", i, "DOGUM_TARIHI"))
								throw new KSPException(TH505_errorCode,
										"Yabancı Gerçek yatırımcı için Yabancı Kimlik No girilmişse 'Dogum Tarihi' bilgisi zorunludur.");

							if (spin.getAsString("TABLE", i, "YABANCI_KIMLIK_NO").length() != 11)
								throw new KSPException(TH504_errorCode,
										"Yabancı Gerçek yatırımcı için Yabancı Kimlik No girilmişse 'Yabancı Kimlik No' alanın uzunluğu 11 olmalıdır..");

							if (spin.getAsString("TABLE", i, "YABANCI_KIMLIK_NO").startsWith("0"))
								throw new KSPException(TM649_errorCode, "Yabancı Kimlik/T.C Kimlik No alanına girilen ilk değer '0' olamaz.");

							if (maviKartSelected)
								if (StringUtils.isEmpty(spin.getAsString("TABLE", i, "YABANCI_KIMLIK_NO")))
									throw new KSPException(TH204_errorCode, "Mavi kart işaretlendi ise YKN bilgisi girilmelidir.");

						}

					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
						if (spin.get("TABLE", i, "UNVANI").toString().equals("")) {
							throw new KSPException(TM303_errorCode, "Yabancı tüzel yatırımcı için 'Ünvan' bilgisi zorunludur.");
						}
						String taxNo = spin.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi No
						if (!taxNo.equals("") && spin.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							throw new KSPException(TM305_errorCode, "Yabancı tüzel için vergi no girildiyse 'Vergi Dairesi' bilgisi zorunludur.");
						}
						if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
							throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
						}

						if (spin.get("TABLE", i, "ULKE").toString().equals("")) {
							throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
						if (spin.get("TABLE", i, "UNVANI").toString().equals("")) {
							throw new KSPException(TM303_errorCode, "Yabancı fon için 'Ünvan' bilgisi zorunludur.");
						}

						String taxNo = spin.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi No
						if (!taxNo.equals("") && spin.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							throw new KSPException(TM305_errorCode, "Yabancı fon için 'Vergi Dairesi' bilgisi zorunludur.");
						}

						if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
							throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
						}
						if (spin.get("TABLE", i, "ULKE").toString().equals("")) {
							throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
						}

					}
					else if (real.equals(KIMLIK_DIGER)) {
						if (spin.get("TABLE", i, "UNVANI").toString().equals("")) {
							throw new KSPException(TM303_errorCode, "Diğer yatırımcı için 'Ünvan' bilgisi zorunludur.");
						}
						String taxNo = spin.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi
						// No
						if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
							throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
						}

						if (spin.get("TABLE", i, "MUKELLEF_TURU").toString().equals(TAM_MUKELLEF)) {
							if (!domReal.equals(UYRUK_YABANCI) && taxNo.equals("")) {
								throw new KSPException(TM296_errorCode, "'Vergi No' bilgisi zorunludur.");
							}
						}
						if (!taxNo.equals("")) {
							if (spin.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
								throw new KSPException(TM305_errorCode, "'Vergi Dairesi' bilgisi zorunludur.");
							}
						}
						if (domReal.equals(UYRUK_YABANCI))
							if (spin.get("TABLE", i, "ULKE").toString().equals("")) {
								throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
							}

					}
				}
				String ward = spin.existsKey("TABLE", i, "ADRES_IRTIBAT_YABANCI_BOLGE") ? spin.getAsString("TABLE", i, "ADRES_IRTIBAT_YABANCI_BOLGE")
						: "";
				if (ward.length() > wardLength)
					throw new KSPException(TM42_errorCode, "Adresteki yabancı bölge sahası uzunluğu max.50 karakter olabilir.");
				mahKoy = spin.existsKey("TABLE", i, "ADRES_IRTIBAT_MAHALLE") ? spin.getAsString("TABLE", i, "ADRES_IRTIBAT_MAHALLE") : "";
				if (mahKoy.length() > mahKoyLength)
					throw new KSPException(TM40_errorCode, "Adresteki mahalle sahası uzunluğu max.50 karakter olabilir.");

				String contactAdresType = spin.existsKey("TABLE", i, "ADRES_IRTIBAT_ADRES_TURU")
						? spin.get("TABLE", i, "ADRES_IRTIBAT_ADRES_TURU").toString() : "";
				// csv formatında sadece iritbat adresi geliyor.
				if (contactAdresType.equals("")) {
					throw new KSPException(TM313_errorCode, "Adres türü bilgisi zorunludur.");
				}

				if (!contactAdresType.equals(ADRES_TURU_IS) && !contactAdresType.equals(ADRES_TURU_EV) && !contactAdresType.equals(ADRES_TURU_DIGER)
						&& !contactAdresType.equals(KSPConstants.ADRES_ADNKS))
					throw new KSPException(TM434_errorCode, "İrtibat adresindeki Adres türü alanı E, I, D değerlerini alabilir.");

				if (!contactAdresType.equals("")) {
					contactCountry = spin.get("TABLE", i, "ADRES_IRTIBAT_ULKE").toString();

					if (contactCountry.equals("")) {
						throw new KSPException(TM314_errorCode, "İrtibat adresindeki 'Ülke' bilgisi zorunludur.");
					}
					/*
					 * //Ülke kodu tanimli değilse TM218 verir Country country = AccountUtil.getCountry(contactCountry);
					 */
					if (contactCountry.equals(TURKIYE) && !contactAdresType.equals(KSPConstants.ADRES_ADNKS)) {
						il = spin.get("TABLE", i, "ADRES_IRTIBAT_IL").toString();
						if (il.equals("")) {
							throw new KSPException(TM315_errorCode, "İrtibat adresindeki 'İl' bilgisi zorunludur.");
						}
						ilce = spin.get("TABLE", i, "ADRES_IRTIBAT_ILCE").toString();

						if (ilce.equals("") && !contactAdresType.equals(KSPConstants.ADRES_ADNKS)) {
							throw new KSPException(TM316_errorCode, "İrtibat adresindeki 'İlçe' bilgisi zorunludur.");
						}
					}
					else if (!contactAdresType.equals(KSPConstants.ADRES_ADNKS)) {
						// Ülke kodu TR değil ise yabancı il ve yabanci bölge
						// zorunlu alan
						yabanciIl = spin.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_IL").toString();
						// KSP-8659 issue ile yabanci bolge zorunlulugu kalkti
						if (yabanciIl.equals(""))
							throw new KSPException(TM431_errorCode, "Ülke kodu TR değil ise yabancı il zorunlu alan.");

						String yabancıIl = spin.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_IL").toString();
						if (yabancıIl.length() < 3 || yabancıIl.length() > 50) {
							throw new KSPException(TH309_errorCode,
									"Yabancı İl alanına en az 3 en fazla 50 karakter girilebilir ve küçük harf kullanılmamalıdır.");
						}
					}

					
					cepTel = spin.existsKey("TABLE", i, "ADRES_IRTIBAT_CEP") ? spin.getAsString("TABLE", i, "ADRES_IRTIBAT_CEP") : "";
					
					if (StringUtils.isNotBlank(cepTel))
						// Check Phone Number >> TM439, TH035
						validatePhoneNumber(cepTel);
					else if (real.equals(KIMLIK_GERCEK) && domReal.equals(UYRUK_YERLI))
						throw new KSPException(TH210_errorCode, "Yerli Gerçek yatırımcılar için Cep Telefonu alanı zorunludur.");

					semt = spin.existsKey("TABLE", i, "ADRES_IRTIBAT_SEMT") ? spin.getAsString("TABLE", i, "ADRES_IRTIBAT_SEMT") : "";
					if (semt.length() > districtLength)
						throw new KSPException(TM317_errorCode, "Semt alanının uzunluğu 20 karakteri geçmemelidir.");
					// online kanaldan ADRES_IRTIBAT_EMAIL geldiği için aşağıdaki şekilde kod blogu yazılmıştır.
					email = spin.existsKey("TABLE", i, "ADRES_IRTIBAT_EMAIL") ? spin.getAsString("TABLE", i, "ADRES_IRTIBAT_EMAIL")
					        : (spin.existsKey("TABLE", i, "ADRES_IRTIBAT_EMAIL1") ? spin.getAsString("TABLE", i, "ADRES_IRTIBAT_EMAIL1") : "");

					if (email.length() > emailLength)
						throw new KSPException(TM38_errorCode, "Adresteki email sahası uzunluğu max.100 karakter olabilir.");
					if (domReal.equals(UYRUK_YERLI) && !real.equals(KIMLIK_GERCEK)) {
						if (StringUtils.isBlank(email))
							throw new KSPException(TH211_errorCode,
							        " Yerli Tüzel/Fon/Yatırım Ortaklığı/Diğer kimlik tiplerindeki yatırımcılar için E-Mail alanı zorunludur ve mail formatına uygun olmalıdır. ");
					}
					if (!email.equals("")) {
						Pattern p = Pattern.compile(EMAIL_REG_EX);
						Matcher m = p.matcher(email);
						if (!m.matches())
							throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
					}

					/**
					 * KSP-8085 no lu issue geregi telefon format ve zorunluluk kontrolleri kaldirilmistir.
					 */

					postaKodu = spin.get("TABLE", i, "ADRES_IRTIBAT_POSTA_KODU").toString();
					if (contactCountry.equals(TURKIYE)) {
						if (!postaKodu.equals("") && postaKodu.length() != postaKodTRLength) {
							throw new KSPException(TM324_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu 5 olmalıdır.");
						}
					}
					else {
						if (!postaKodu.equals("") && postaKodu.length() > postaKodYBLength) {
							throw new KSPException(TM325_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu max 10 olmalıdır.");
						}
					}

				}
				else {
					throw new KSPException(TM326_errorCode, "İrtibat adresi zorunludur.");
				}

				if (spin.get("TABLE", i, "ADRES_IRTIBAT_ADRES1").toString().indexOf("\"") > -1
						|| spin.get("TABLE", i, "ADRES_IRTIBAT_ADRES2").toString().indexOf("\"") > -1
						|| spin.get("TABLE", i, "ADRES_IRTIBAT_ADRES3").toString().indexOf("\"") > -1
						|| semt.indexOf("\"") > -1 || mahKoy.indexOf("\"") > -1
						|| il.indexOf("\"") > -1 || yabanciIl.indexOf("\"") > -1 || postaKodu.indexOf("\"") > -1
						|| ward.indexOf("\"") > -1 || cepTel.indexOf("\"") > -1
						|| email.indexOf("\"") > -1)
					throw new KSPException(ErrorConstants.TM645_errorCode, "Adres bilgileri içinde tırnak işareti (\") bulunmamalıdır.");

				if (spin.existsKey("TABLE", i, "ADI") && spin.getAsString("TABLE", i, "ADI").length() > adSoyadLength) {
					throw new KSPException(TM468_errorCode, "Ad uzunlugu 50 karakterden fazla olmamalidir.");
				}

				if (spin.existsKey("TABLE", i, "SOYADI") && spin.getAsString("TABLE", i, "SOYADI").length() > adSoyadLength) {
					throw new KSPException(TM469_errorCode, "Soyad uzunlugu 50 karakterden fazla olmamalidir.");
				}
				adres1 = spin.get("TABLE", i, "ADRES_IRTIBAT_ADRES1").toString();
				adres2 = spin.get("TABLE", i, "ADRES_IRTIBAT_ADRES2").toString();
				adres3 = spin.get("TABLE", i, "ADRES_IRTIBAT_ADRES3").toString();
				if (!StringUtils.equals(KSPConstants.ADRES_ADNKS, contactAdresType) && adres1.length() < 3) {
					throw new KSPException(TH979_errorCode, "Adres Türü ADNKS değilse irtibat adresindeki 'Adres1' bilgisi zorunludur ve minimum 3 karakter olmalıdır.");
				}
				if (!(domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) && StringUtils.equals(KSPConstants.ADRES_ADNKS, contactAdresType)) {
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNKS girilebilir.");
				}
				if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) && !StringUtils.equals(KSPConstants.ADRES_ADNKS, contactAdresType)) {
					throw new KSPException(TH980_errorCode, "Kimlik Tipi Yerli Gerçek ise Adres Türü bilgisi ADNKS olmalıdır.");
				}
			} // for
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	private static final int ADDRESS_START = 58;

	/**
	 * TH14_PROCESS_CSV
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH14_PROCESS_CSV)
	public SP processCsvFromScreen(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		String msgOID = spIn.getAsString("MESSAGE_OID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String purpose = spIn.getAsString("PURPOSE");
		String sender = spIn.getAsString("SENDER");

		CsvReader csv = null;
		try {
			session = HibernateUtil.getSession();
			csv = CsvReader.parse(spIn.getAsString("CSV"));
			HashMap mbrAccMap = new HashMap();
			int orderIndex = 0;
			String csvRow = "";
			while (csv.readRecord()) {
				csvRow = csv.getRawRecord();
				String mbrIdAccNo = csv.get(1) + csv.get(2);
				SP orderBag = new SP();

				if (mbrAccMap.containsKey(mbrIdAccNo)) {
					orderBag = (SP) mbrAccMap.get(mbrIdAccNo);
					orderIndex = orderBag.getSize("TABLE");
				}
				else {
					orderIndex = 0;
				}
				orderBag.put("TABLE", orderIndex, "CSV_ROW", csvRow);
				orderBag.put("TABLE", orderIndex, "CSV_ORDER_NO", "" + csv.getCurrentRecord());
				orderBag.put("TABLE", orderIndex, "SEQ_NO", csv.get(0));
				orderBag.put("TABLE", orderIndex, "MEMBER_ID", csv.get(1).toUpperCase());
				orderBag.put("TABLE", orderIndex, "ACC_NO", csv.get(2));
				String domReal = csv.get(3);
				String real = csv.get(4);
				String taxPayerType = csv.get(5);
				String partnerPct = csv.get(6);
				String criRegisterNumber = csv.get(7);
				String mernis = csv.get(11);
				orderBag.put("TABLE", orderIndex, "UYRUK", domReal);
				orderBag.put("TABLE", orderIndex, "KIMLIK_TIPI", real);
				orderBag.put("TABLE", orderIndex, "ORTAKLIK_ORANI", partnerPct);
				orderBag.put("TABLE", orderIndex, "MUKELLEF_TURU", taxPayerType);
				orderBag.put("TABLE", orderIndex, "MKK_SICIL_NO", criRegisterNumber);

				boolean hasRegistryNumber = !criRegisterNumber.equals("");
				boolean hasAdditionalInfo = false;

				if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
					orderBag.put("TABLE", orderIndex, "ADI", csv.get(8).toUpperCase());
					orderBag.put("TABLE", orderIndex, "SOYADI", csv.get(9).toUpperCase());
					orderBag.put("TABLE", orderIndex, "DOGUM_TARIHI", csv.get(10));
					orderBag.put("TABLE", orderIndex, "TC_KIMLIK_NO", csv.get(11));
					orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(12));

					// check for additional information
					for (int j = 13; j < ADDRESS_START - 4; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}

					if (hasRegistryNumber) {
						for (int j = 10; j < 13; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
					}
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
					orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(13).toUpperCase());

					orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(14));
					orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(15).toUpperCase());
					orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(16));

					for (int j = 8; j < 13; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					for (int j = 20; j < ADDRESS_START - 4; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					if (hasRegistryNumber) {
						for (int j = 14; j < 20; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
					}
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {

					orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(17).toUpperCase());
					orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(18));
					orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(19));
					orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(20).toUpperCase());

					for (int j = 8; j < 17; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					for (int j = 21; j < ADDRESS_START - 4; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					if (hasRegistryNumber) {
						for (int j = 18; j < 21; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
					}
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {

					orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(21).toUpperCase());
					orderBag.put("TABLE", orderIndex, "SEKTOR", csv.get(23));
					orderBag.put("TABLE", orderIndex, "ALT_SEKTOR", csv.get(24));
					orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(25));
					orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(26));
					orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(28).toUpperCase());
					orderBag.put("TABLE", orderIndex, "ULKE", csv.get(29));

					for (int j = 8; j < 21; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					for (int j = 30; j < ADDRESS_START - 2; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					if (hasRegistryNumber) {
						for (int j = 22; j < 30; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
					}
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {

					String vergiNo = csv.get(50);
					if (StringUtils.isEmpty(mernis)) {
						orderBag.put("TABLE", orderIndex, "ADI", csv.get(30).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SOYADI", csv.get(31).toUpperCase());
						orderBag.put("TABLE", orderIndex, "KIMLIK_SERI_NO", csv.get(32));
						orderBag.put("TABLE", orderIndex, "BABA_ADI", csv.get(33).toUpperCase());
						orderBag.put("TABLE", orderIndex, "ANNE_ADI", csv.get(34).toUpperCase());
						orderBag.put("TABLE", orderIndex, "ULKE", csv.get(35));
						orderBag.put("TABLE", orderIndex, "DOGUM_YERI", csv.get(36));
						orderBag.put("TABLE", orderIndex, "DOGUM_TARIHI", csv.get(37));
						orderBag.put("TABLE", orderIndex, "CINSIYETI", csv.get(38));
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(39));
						orderBag.put("TABLE", orderIndex, "YABANCI_KIMLIK_NO", "");
						orderBag.put("TABLE", orderIndex, "RD_YABANCI_KMLK_NO_SELECTED", "0");
						for (int j = 8; j < 30; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 40; j < ADDRESS_START - 2; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						if (hasRegistryNumber) {
							for (int j = 32; j < 40; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}
					else {
						orderBag.put("TABLE", orderIndex, "ADI", csv.get(30).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SOYADI", csv.get(31).toUpperCase());
						orderBag.put("TABLE", orderIndex, "DOGUM_TARIHI", csv.get(37));
						orderBag.put("TABLE", orderIndex, "YABANCI_KIMLIK_NO", csv.get(11));
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(39));
						orderBag.put("TABLE", orderIndex, "RD_YABANCI_KMLK_NO_SELECTED", "1");
						orderBag.put("TABLE", orderIndex, "MK_FLAG", StringUtils.isBlank(csv.get(81)) ? "0" : csv.get(81).equals("Y") ? "1" : "0");
					}
					if (StringUtils.isNotEmpty(vergiNo))
						orderBag.put("TABLE", orderIndex, "RD_VERGI_NO_SELECTED", "1");
					else
						orderBag.put("TABLE", orderIndex, "RD_VERGI_NO_SELECTED", "0");

				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {

					orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(40).toUpperCase());
					orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(41));
					orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(42));
					orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(43).toUpperCase());

					for (int j = 8; j < 40; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					for (int j = 44; j < ADDRESS_START - 2; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}

					if (hasRegistryNumber) {
						for (int j = 41; j < 44; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
					}
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {

					orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(44).toUpperCase());
					orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(45));
					orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(46));
					orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(48).toUpperCase());
					orderBag.put("TABLE", orderIndex, "ULKE", csv.get(50));

					for (int j = 8; j < 44; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					for (int j = 51; j < ADDRESS_START - 2; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}
					if (hasRegistryNumber) {
						for (int j = 45; j < 51; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
					}
				}
				else if (real.equals(KIMLIK_DIGER)) {

					orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(51).toUpperCase());
					orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(52));
					orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(53).toUpperCase());
					orderBag.put("TABLE", orderIndex, "ULKE", csv.get(54));
					orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(55));
					for (int j = 8; j < 51; j++) {
						if (csv.get(j).length() > 0) {
							hasAdditionalInfo = true;
							break;
						}
					}

					if (hasRegistryNumber) {
						for (int j = 52; j < ADDRESS_START - 2; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
					}
				}

				if (hasAdditionalInfo) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, csv.get(0), csvRow, new KSPException(X003_errorCode));
				}

				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES_TURU", csv.get(56));
				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES1", csv.get(57));
				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES2", csv.get(58));
				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES3", csv.get(59));
				String contactCountry = csv.get(66);
				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ULKE", contactCountry);
				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_SEMT", csv.get(60));
				if (contactCountry.equals(TURKIYE)) {
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_MAHALLE", csv.get(61));
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ILCE", csv.get(62));
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_IL", csv.get(63));
				}
				else {
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_YABANCI_BOLGE", csv.get(65));
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_YABANCI_IL", csv.get(64));
				}

				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_POSTA_KODU", csv.get(67));
				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_CEP", csv.get(68));
				orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_EMAIL1", csv.get(69));

				if (!hasAdditionalInfo)
					mbrAccMap.put(mbrIdAccNo, orderBag);
			}

			Iterator iter = mbrAccMap.entrySet().iterator();

			AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csv.getCurrentRecord() + 1));

			while (iter.hasNext()) {
				Map.Entry entry = (Map.Entry) iter.next();
				SP orderSP = (SP) entry.getValue();

				int invCount = orderSP.getSize("TABLE");

				String mbrID = "";
				String seqNo = "";
				Member member = null;
				if (invCount > 0) {
					try {
						TH14.validate(orderSP);
					}
					catch (KSPException e) {
						for (int i = 0; i < invCount; i++) {
							csvRow = orderSP.getAsString("TABLE", i, "CSV_ROW");
							seqNo = orderSP.getAsString("TABLE", i, "SEQ_NO");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
						}
						AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, orderSP, false);
						continue;
					}
					mbrID = orderSP.get("TABLE", 0, "MEMBER_ID").toString();
					member = AccountUtil.getMember(mbrID);
					if (member == null) {

						for (int i = 0; i < invCount; i++) {
							csvRow = orderSP.getAsString("TABLE", i, "CSV_ROW");
							seqNo = orderSP.getAsString("TABLE", i, "SEQ_NO");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow,
							        new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrID }));
						}
						AccountUtil.makeNotification(U001_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, orderSP, false);
						continue;
					}
					seqNo = orderSP.get("TABLE", 0, "SEQ_NO").toString();

					orderSP.put("TABLE", 0, "MESSAGE_OID", msgOID);
					orderSP.put("TABLE", 0, "SENDER_REFERENCE", sendRef);
					orderSP.put("TABLE", 0, "SENDER_MEMBER", sendMember);
					orderSP.put("TABLE", 0, "PURPOSE", purpose);
					orderSP.put("TABLE", 0, "SENDER", sender);

					HashMap hmEqual = new HashMap();
					boolean duplicateInvestor = false;
					for (int j = 0; j < invCount; j++) {
						String firstName = orderSP.existsKey("TABLE", j, "ADI") ? orderSP.get("TABLE", j, "ADI").toString() : "";
						String lastName = orderSP.existsKey("TABLE", j, "SOYADI") ? orderSP.get("TABLE", j, "SOYADI").toString() : "";
						String birthDate = orderSP.existsKey("TABLE", j, "DOGUM_TARIHI") ? orderSP.get("TABLE", j, "DOGUM_TARIHI").toString() : "";
						if (!"".equals(birthDate)) {
							birthDate = birthDate.substring(0, 4);
						}
						String taxNo = orderSP.existsKey("TABLE", j, "VERGI_KIMLIK_NO") ? orderSP.get("TABLE", j, "VERGI_KIMLIK_NO").toString() : "";
						String title = orderSP.existsKey("TABLE", j, "UNVANI") ? orderSP.get("TABLE", j, "UNVANI").toString() : "";
						String regNo = orderSP.existsKey("TABLE", j, "MKK_SICIL_NO") ? orderSP.get("TABLE", j, "MKK_SICIL_NO").toString() : "";
						String matchString = firstName + lastName + regNo + birthDate + taxNo + title;

						if (hmEqual.containsKey(matchString)) {
							duplicateInvestor = true;
							break;
						}
						else {
							hmEqual.put(matchString, "1");
						}
					}
					if (duplicateInvestor) {
						for (int i = 0; i < invCount; i++) {
							csvRow = orderSP.getAsString("TABLE", i, "CSV_ROW");
							seqNo = orderSP.getAsString("TABLE", i, "SEQ_NO");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(Y159_errorCode, ""));
						}
						AccountUtil.makeNotification(Y159_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, orderSP, false);
						continue;
					}
				}

				orderSP.put("TABLE", 0, "FROM_CSV", "true");

				orderSP.setServiceName(MksServiceEnum.ACCOUNT_NEW_MATCHING_ACC_BASED);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			if (csv != null) {
				csv.close();
			}
		}

		return spout;
	}

	/**
	 * ACCOUNT_NEW_MATCHING_ACC_BASED CSV den gelen kimlikleri hesap bazinda transaction yapabilmesi icin
	 * 
	 * @param inBag
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_MATCHING_ACC_BASED)
	public SP processOrder_ACC_BASED_NEW_MATCHING(SP inBag) throws KSPException {

		Session session = null;
		String msgOID = inBag.getAsString("TABLE", 0, "MESSAGE_OID");
		String sendRef = inBag.getAsString("TABLE", 0, "SENDER_REFERENCE");
		String sendMember = inBag.getAsString("TABLE", 0, "SENDER_MEMBER");
		String purpose = inBag.getAsString("TABLE", 0, "PURPOSE");
		String sender = inBag.getAsString("TABLE", 0, "SENDER");
		String fromCSV = inBag.getAsString("TABLE", 0, "FROM_CSV");
		String csvRow = "";

		SP spout = new SP();
		String seqNo = "";
		int invCount = 0;
		try {
			session = HibernateUtil.getSession();
			invCount = inBag.getSize("TABLE");// yatırımcı sayısı
			// Hesap bazinda kimlikler alinacak.
			// Ortak degerler :
			String mbrID = inBag.get("TABLE", 0, "MEMBER_ID").toString();
			String accNo = inBag.get("TABLE", 0, "ACC_NO").toString();

			/*
			 * Ekranda Güncelle ye basildiginda ilgili kimlikler ve adresleri TH14AU icinde siliniyor. Bu durumda KSP-7538 issue su dogmaktadir. Bunun icin TH14AU da temp kimlikleri silen kisim bu
			 * tarafa da eklenmistir.
			 */
			if (!fromCSV.equals("")) {
				TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbrNotON(mbrID, accNo);
				if (tempAccsInMbr != null) {
					List lstTmpInvestors = AccountUtil.getTempInvestors(tempAccsInMbr);
					if (lstTmpInvestors != null) {
						Iterator iterInv = lstTmpInvestors.iterator();
						while (iterInv.hasNext()) {
							TempInvestor tempInvestor = (TempInvestor) iterInv.next();
							Iterator iterAdd = AddressUtil.getAddresses(tempInvestor).iterator();
							while (iterAdd.hasNext()) {// MAX 2
								TempAddress tempAddress = (TempAddress) iterAdd.next();
								// temp adres kayıtlarını sil
								tempAddress.setRecordStatus(STATUS_DELETED);
								session.update(tempAddress);
							}
							// temp kimlik kayıtlarını sil
							tempInvestor.setRecordStatus(STATUS_DELETED);
							session.update(tempInvestor);
						}
						// temp üye hesap kaydını sil
						tempAccsInMbr.setRecordStatus(STATUS_DELETED);
						session.update(tempAccsInMbr);
						session.flush();
					}
				}
			}

			/*
			 * Önceden bildirilmis kimlikler silindi. (CSV ler icin)
			 */

			Account account = AccountUtil.getAccount(mbrID, accNo, true);

			inBag.put("MESSAGE_OID", msgOID);
			inBag.put("SENDER_REFERENCE", sendRef);
			inBag.put("SENDER_MEMBER", sendMember);
			inBag.put("PURPOSE", purpose);
			inBag.put("SENDER", sender);
			inBag.put("MEMBER_ID", mbrID);
			inBag.put("ACC_NO", accNo);
			inBag.put("ACC_CLASS", account != null ? account.getAccountClass().getAccClass() : "");
			inBag.put("ACC_TYPE", account != null ? account.getAccType() : "");
			inBag.put("JOINT_ACC", account != null ? account.getJointAcc() : "");
			inBag.put("PARTNERSHIP_TYPE", account != null ? account.getAccPartnershipType() : "");
			inBag.put("PROCESS_TYPE", "GIRIS");

			if (account != null && account.getAccType().equals(KSPConstants.HESAP_TIPI_HAMILINE)) {// hesap
				// tekil
				AccountUtil.makeNotification(Y129_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
				throw new KSPException(Y129_errorCode, "Eşleştirilecek hesap hamiline olmamalıdır.");
			}

			if (account != null && account.getJointAcc().equals(TEKIL_HESAP) && invCount > 1) {
				AccountUtil.makeNotification(Y187_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
				throw new KSPException(Y187_errorCode, "Tekil hesaplar ile birden fazla kimlik eşleştirilemez.");
				// Tekil hesaplar ile birden fazla kimlik eşleştirilemez.
			}

			if (account != null && account.getJointAcc().equals(MUSTEREK_HESAP) && invCount < 2) {
				AccountUtil.makeNotification(TM99_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
				throw new KSPException(TM99_errorCode, "Müşterek hesaplar için birden fazla kimlik olmalı.");
				// Müşterek hesaplar için birden fazla kimlik olmalı.
			}

			int throwedEx = 0; // recovery calismasi adi altinda eklendi.
			// onay yetkisi olanlar icin sicil veriliyor. Bu durumda yapilan
			// yapiya gore TM98, 99 hatasi firlatiliyor.
			// musterek hesaplar icin birden fazla kimlik iletilmeli ve oransal
			// ise oran toplami 100 olmali hatasi vermesi gerekiyor.
			// bunun icin en son gonderilen exception onemli cunku su anki
			// yapiya gore her birini veritabanina yazip exception throw
			// ediyor(th16 ve 26 da)
			// eger son kayitta bu exception gelmisse recovery icin firlatmak
			// gerekiyor, digerlerinde ise devam etmeli
			for (int i = 0; i < invCount; i++) {
				seqNo = inBag.get("TABLE", i, "SEQ_NO").toString();
				boolean controlled = false;

				if (inBag.existsKey("MK_FLAG")) {
					inBag.remove("MK_FLAG");
				}

				if (!controlled && account != null && account.getJointAcc().equals(MUSTEREK_HESAP)) {
					controlled = true;
					BigDecimal sumPartnerPct = new BigDecimal(0);
					BigDecimal HUNDRED_PERCENT = new BigDecimal(100);
					for (int j = 0; j < invCount; j++) {
						String ortaklikOrani = inBag.get("TABLE", j, "ORTAKLIK_ORANI").toString();
						if (StringUtils.isBlank(ortaklikOrani)) {
							AccountUtil.makeNotification(TM96_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
							throw new KSPException(TM96_errorCode, "Ortaklık payı null olmamalidir.");
						}
						sumPartnerPct = sumPartnerPct.add(new BigDecimal(ortaklikOrani));
					}
					if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_ORANSAL) && (sumPartnerPct.compareTo(HUNDRED_PERCENT) != 0)) {
						AccountUtil.makeNotification(TM96_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
						throw new KSPException(TM96_errorCode, "Ortaklık payı toplamları 100 olmalıdır.");
						// Ortaklık payı toplamları 100 olmalıdır.
					}
					if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_MUTESELSIL)
							&& (sumPartnerPct.compareTo(HUNDRED_PERCENT.multiply(new BigDecimal(invCount))) != 0)) {
						AccountUtil.makeNotification(TM96_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
						throw new KSPException(TM96_errorCode, "Ortaklık payları müşterek müteselsil hesaplar için 100 olmalıdır.");
						// Ortaklık payları müşterek müteselsil hesaplar için
						// 100 olmalıdır
					}

				}

				inBag.put("ORDER_INDEX", seqNo);
				String domReal = inBag.get("TABLE", i, "UYRUK").toString(); // Uyruk
				// :
				// Yerli/yabancı
				String real = inBag.get("TABLE", i, "KIMLIK_TIPI").toString(); // Kimlik
				// tipi
				// :
				// Gerçek,Tüzel,Fon,YatOrtk,Diğer
				String partnerPct = inBag.get("TABLE", i, "ORTAKLIK_ORANI").toString();
				String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();
				String foreignMernisNo = inBag.existsKey("TABLE", i, "YABANCI_KIMLIK_NO") ? inBag.getAsString("TABLE", i, "YABANCI_KIMLIK_NO") : "";

				if (!fromCSV.equals(""))
					csvRow = inBag.getAsString("TABLE", i, "CSV_ROW");

				inBag.put("UYRUK", domReal);
				inBag.put("KIMLIK_TIPI", real);
				inBag.put("ORTAKLIK_ORANI", partnerPct);
				inBag.put("MUKELLEF_TURU", taxPayerType);

				inBag.put("MKK_SICIL_NO", inBag.get("TABLE", i, "MKK_SICIL_NO").toString());
				if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
					inBag.put("ADI", inBag.get("TABLE", i, "ADI").toString());
					inBag.put("SOYADI", inBag.get("TABLE", i, "SOYADI").toString());
					inBag.put("TC_KIMLIK_NO", inBag.get("TABLE", i, "TC_KIMLIK_NO").toString());
					inBag.put("DOGUM_TARIHI", inBag.get("TABLE", i, "DOGUM_TARIHI").toString());
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
					inBag.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
					inBag.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					inBag.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
					inBag.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
					inBag.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
					inBag.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					inBag.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
					inBag.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
					inBag.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
					inBag.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
					inBag.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					inBag.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
					inBag.put("YABANCI_KIMLIK_NO", inBag.get("TABLE", i, "YABANCI_KIMLIK_NO").toString());
					if (StringUtils.isNotBlank(foreignMernisNo)) {
						inBag.put("ADI", inBag.get("TABLE", i, "ADI").toString());
						inBag.put("SOYADI", inBag.get("TABLE", i, "SOYADI").toString());
						inBag.put("DOGUM_TARIHI", inBag.get("TABLE", i, "DOGUM_TARIHI").toString());
					}
					else {
						inBag.put("ADI", inBag.get("TABLE", i, "ADI").toString());
						inBag.put("SOYADI", inBag.get("TABLE", i, "SOYADI").toString());
						inBag.put("KIMLIK_SERI_NO", inBag.get("TABLE", i, "KIMLIK_SERI_NO").toString());
						inBag.put("BABA_ADI", inBag.get("TABLE", i, "BABA_ADI").toString());
						inBag.put("ANNE_ADI", inBag.get("TABLE", i, "ANNE_ADI").toString());
						inBag.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
						inBag.put("DOGUM_YERI", inBag.get("TABLE", i, "DOGUM_YERI").toString());
						inBag.put("DOGUM_TARIHI", inBag.get("TABLE", i, "DOGUM_TARIHI").toString());
						inBag.put("CINSIYETI", inBag.get("TABLE", i, "CINSIYETI").toString());
						inBag.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					}
					if (inBag.existsAndNotEmpty("TABLE", i, "MK_FLAG")) {
						inBag.put("MK_FLAG", inBag.get("TABLE", i, "MK_FLAG").toString());
					}
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
					inBag.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
					inBag.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
					inBag.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					inBag.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
					inBag.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
					inBag.put("SEKTOR", inBag.get("TABLE", i, "SEKTOR").toString());
					inBag.put("ALT_SEKTOR", inBag.get("TABLE", i, "ALT_SEKTOR").toString());
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
					inBag.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
					inBag.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
					inBag.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					inBag.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
					inBag.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
				}
				else if (real.equals(KIMLIK_DIGER)) {
					inBag.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
					inBag.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					inBag.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
					inBag.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
					inBag.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
				}

				String contactAdresType = inBag.get("TABLE", i, "ADRES_IRTIBAT_ADRES_TURU").toString();
				if (!contactAdresType.equals("")) {
					
					inBag.put("ADRES_IRTIBAT_ADRES_TURU", contactAdresType);
					inBag.put("ADRES_IRTIBAT_CEP", inBag.get("TABLE", i, "ADRES_IRTIBAT_CEP").toString());
					inBag.put("ADRES_IRTIBAT_EMAIL1", inBag.get("TABLE", i, "ADRES_IRTIBAT_EMAIL1").toString());
					String contactCountry = inBag.get("TABLE", i, "ADRES_IRTIBAT_ULKE").toString();
					inBag.put("ADRES_IRTIBAT_ULKE", contactCountry);
					inBag.put("ADRES_IRTIBAT_POSTA_KODU", inBag.get("TABLE", i, "ADRES_IRTIBAT_POSTA_KODU")
							.toString());
					inBag.put("ADRES_IRTIBAT_SEMT", inBag.get("TABLE", i, "ADRES_IRTIBAT_SEMT").toString());
					if (contactCountry.equals(TURKIYE)) {
						inBag.put("ADRES_IRTIBAT_MAHALLE", inBag.get("TABLE", i, "ADRES_IRTIBAT_MAHALLE").toString());
						inBag.put("ADRES_IRTIBAT_ILCE", inBag.get("TABLE", i, "ADRES_IRTIBAT_ILCE").toString());
						inBag.put("ADRES_IRTIBAT_IL", inBag.get("TABLE", i, "ADRES_IRTIBAT_IL").toString());						
					}
					else {
						inBag.put("ADRES_IRTIBAT_YABANCI_BOLGE", inBag.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_BOLGE").toString());
						inBag.put("ADRES_IRTIBAT_YABANCI_IL", inBag.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_IL").toString());
					}

					inBag.put("ADRES_IRTIBAT_ADRES1", inBag.get("TABLE", i, "ADRES_IRTIBAT_ADRES1").toString());
					inBag.put("ADRES_IRTIBAT_ADRES2", inBag.get("TABLE", i, "ADRES_IRTIBAT_ADRES2").toString());
					inBag.put("ADRES_IRTIBAT_ADRES3", inBag.get("TABLE", i, "ADRES_IRTIBAT_ADRES3").toString());
					String il = inBag.existsKey("ADRES_IRTIBAT_IL") ? inBag.getAsString("ADRES_IRTIBAT_IL") : "";
					String ilce = inBag.existsKey("ADRES_IRTIBAT_ILCE") ? inBag.getAsString("ADRES_IRTIBAT_ILCE") : "";
					String mahalle = inBag.existsKey("ADRES_IRTIBAT_MAHALLE") ? inBag.getAsString("ADRES_IRTIBAT_MAHALLE") : "";
					String yabanciIl = inBag.existsKey("ADRES_IRTIBAT_YABANCI_IL") ? inBag.getAsString("ADRES_IRTIBAT_YABANCI_IL") : "";
					String yabanciBolge = inBag.existsKey("ADRES_IRTIBAT_YABANCI_BOLGE") ? inBag.getAsString("ADRES_IRTIBAT_YABANCI_BOLGE") : "";
					if (StringUtils.equals(KSPConstants.ADRES_ADNKS, contactAdresType)
					        && (StringUtils.isNotEmpty(il) || StringUtils.isNotEmpty(ilce)
					                || StringUtils.isNotEmpty(inBag.getAsString("ADRES_IRTIBAT_SEMT"))
					                || StringUtils.isNotEmpty(mahalle)
					                || StringUtils.isNotEmpty(inBag.getAsString("ADRES_IRTIBAT_POSTA_KODU"))
					                || StringUtils.isNotEmpty(inBag.getAsString("ADRES_IRTIBAT_ADRES1"))
					                || StringUtils.isNotEmpty(inBag.getAsString("ADRES_IRTIBAT_ADRES2"))
					                || StringUtils.isNotEmpty(inBag.getAsString("ADRES_IRTIBAT_ADRES3"))
					                || StringUtils.isNotEmpty(yabanciIl)
					                || StringUtils.isNotEmpty(yabanciBolge))) {
						throw new KSPException(TH978_errorCode,
						        "Adres Türü ADNKS girildiyse, Adres1, Adres2, Adres3, İl, İlçe, Semt, Mahalle/Köy ve Posta Kodu alanlarına bilgi girişi yapılamaz.");
					}

				}

				inBag.put("FROM_CSV", fromCSV);
				inBag.put("SEQ_NO", seqNo);
				inBag.put("CSV_ROW", inBag.existsKey("TABLE", i, "CSV_ROW") ? inBag.get("TABLE", i, "CSV_ROW").toString() : "");

				inBag.setServiceName(MksServiceEnum.ACCOUNT_NEW_MATCHING);
				ServiceExecuter.execute(inBag);

				// Kullanıcının Eşleştirme Onay yetkisi var ise kayıt
				// onaylanmaya çalışılır.
				SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, mbrID, KSPConstants.HESAP,
						AccountConstants.PURPOSE_MATCHING_CONFIRM);
				if (!authBag.isEmpty()) {
					TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrID, accNo, ESLESME_GIRIS,
							ESLESME_GUNCELLE);
					if (tempAccsInMbr != null) {
						SP confirmBag = new SP();
						confirmBag.putAll(inBag);
						confirmBag.put("MEMBER_ID", mbrID);
						confirmBag.put("ACC_NO", accNo);
						try {
							TH16.processOrder_MATCHING_CONFIRM(confirmBag);
						}
						catch (KSPException e) {
							try {
								tempAccsInMbr.setOpStat(ESLESME_GIRIS);
								session.update(tempAccsInMbr);
								session.flush();
								// TM98 veya TM99 hatalari geldiginde recovery
								// islemi icin
								if (e.getCode() != TM98_errorCode && e.getCode() != TM99_errorCode)
									throw e;
								else {
									throwedEx++;
									if (throwedEx == invCount)
										throw e;
								}
							}
							catch (Exception ex) {
								ExceptionHandler.throwException(e);
							}
						}
					}
				}
				if (!fromCSV.equals("")) {
					AccountUtil.createCSVLog(msgOID, seqNo, csvRow, ErrorConstants._0000_errorCode, false);
				}
			}
			session.flush();
		}
		catch (KSPException e) {
			if (!fromCSV.equals("")) {
				// Müşterek hesap için tüm yatirimcilarda ayni hata görünsün.
				for (int i = 0; i < invCount; i++) {
					seqNo = inBag.get("TABLE", i, "SEQ_NO").toString();
					csvRow = inBag.getAsString("TABLE", i, "CSV_ROW");
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				}
			}
			AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, inBag, true);
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * Hesap-kimlik eşleştirme bilgilerini kaydeder. Onay yetkisi varsa işlem onaylanır ve gerçek eşleştirme bilgileri kaydedilir.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_MATCHING, validatorMethod = "newMatchingValidator")
	public SP processOrder_NEW_MATCHING(SP spin) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		String outMessage = "";
		String msgOID = "";
		String lei = "";
		boolean adresTuruAdnks = StringUtils.equals(KSPConstants.ADRES_ADNKS, spin.get("ADRES_IRTIBAT_ADRES_TURU").toString()) ? true : false;
		try {
			session = HibernateUtil.getSession();
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String processType = spin.getAsString("PROCESS_TYPE");
			String mbrID = spin.getAsString("MEMBER_ID");
			String accNo = spin.getAsString("ACC_NO");
			String accClass = spin.getAsString("ACC_CLASS");
			String accType = spin.getAsString("ACC_TYPE");
			String jointAcc = spin.getAsString("JOINT_ACC");
			String partnerShipType = spin.getAsString("PARTNERSHIP_TYPE");
			String mkFlag = spin.existsKey("MK_FLAG") ? (spin.getAsString("MK_FLAG")) : "0";

			String domReal = spin.getAsString("UYRUK"); // Uyruk : Yerli/yabancı
			String real = spin.getAsString("KIMLIK_TIPI"); // Kimlik tipi :
			// Gerçek,Tüzel,Fon,YatOrtk,Diğer
			String criRegisterNumber = spin.existsKey("MKK_SICIL_NO") ? spin.getAsString("MKK_SICIL_NO") : "";// MKK
			// Sicil
			// No
			String taxPayerType = spin.getAsString("MUKELLEF_TURU");// mükellef
			// türü

			if (spin.existsKey("ADRES_IRTIBAT_ULKE") && spin.getAsString("ADRES_IRTIBAT_ULKE").equals("XX")) {
				throw new KSPException(TM705_errorCode, "Tanımsız ülke kodu iletilmemelidir.");
			}

			String undefinedCounties = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_UNDEFINED_COUNTIES, "").getKeyValue();
			String undefinedCountyCodes[] = undefinedCounties.trim().split(",");

			if (spin.existsKey("ADRES_IRTIBAT_ILCE") && ArrayUtils.contains(undefinedCountyCodes, spin.getAsString("ADRES_IRTIBAT_ILCE"))) {
				throw new KSPException(TM706_errorCode, "Tanımsız ilce kodu iletilmemelidir.");
			}
			
			if (spin.existsAndNotBlank("DOGUM_TARIHI")) {
				if (!MKKDateTimeUtil.validateDate(spin.getAsString("DOGUM_TARIHI"), MKKDateTimeFormat.MKKDate)) {
					throw new KSPException(F011_errorCode, "Doğum tarihi tarih formatına uygun olmalıdır.");
				}

				// PRT-13494
				MKKDateTime dogumTarihi = new MKKDateTime(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("DOGUM_TARIHI")));
				if (MKKDateTimeUtil.isAfterDate(dogumTarihi, new MKKDateTime(true)))
					throw new KSPException(F011_errorCode, "Doğum tarihi güncel tarihten küçük olmalıdır.");
			}
			
			

			if ("1".equals(mkFlag) || "Y".equals(mkFlag)) {
				if (spin.existsAndNotBlank("YABANCI_KIMLIK_NO")) {
					if (spin.existsKey("VERGI_KIMLIK_NO") && !"".equals(spin.getAsString("VERGI_KIMLIK_NO")))
						throw new KSPException(TH600_errorCode, "VKN bilgisi girldiği durumlarda Mavi Kart bilgisi girilemez.");
					else {
						try {
							MernisUtil.getBlueMernisPerson(new BigDecimal(spin.getAsString("YABANCI_KIMLIK_NO")),
											spin.getAsString("DOGUM_TARIHI"), KSPConstants.MKK_CODE, null);
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, e.toString());
							throw new KSPException(TH601_errorCode, "Kimlik Mavi Kartlı Değildir.");
						}

					}
				}
				else if ("".equals(spin.getAsString("YABANCI_KIMLIK_NO"))) {
					throw new KSPException(TH601_errorCode, "Kimlik Mavi Kartlı Değildir.");
				}
				else if (spin.existsAndNotBlank("VERGI_KIMLIK_NO"))
					throw new KSPException(TH600_errorCode, "VKN bilgisi girldiği durumlarda Mavi Kart bilgisi girilemez.");

			}

			BigDecimal partnershipRatio = null;

			Account account = AccountUtil.getAccount(mbrID, accNo, true);
			if (account == null) {// kayıt yok veya var ama eşleşmiş
				throw new KSPException(TM91_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no'ya ait durumu \"Eşleşmemiş\" olan bir kayıt olmalıdır.");
			}

			List regNoList = AccountUtil.getAccInvestors(mbrID, accNo);

			if (!regNoList.isEmpty()) {// kayıt yok veya var ama eşleşmiş
				throw new KSPException(TM991_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no'ya ait durumu \"Eşleşmemiş\" olan bir kayıt olmalıdır. Sicil No: {0}",
						new String[] { (String) regNoList.get(0) });
			}

			if (account.getAccountClass().getAccClass().equals(AccountUtil.YTRMC_FONU_ISLEMCI_SKLM_HSB)
					|| account.getAccountClass().getAccClass().equals(AccountUtil.YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
				if (StringUtils.isEmpty(criRegisterNumber)) {
					throw new KSPException(TM716_errorCode, "Hesap sınıfı 8 veya 11 ise sicil no bildirilmelidir.");
				}
				else {
					SP tempSP = new SP();
					tempSP.put("MEMBER_ID", mbrID);
					tempSP.put("ACC_CLASS", account.getAccountClass().getAccClass());
					tempSP.put("ACC_NO", accNo);
					tempSP = AccountUtil.getRegNoByAcc(tempSP);
					String regNo2 = tempSP.getAsString("REG_NO");
					if (!regNo2.equals(criRegisterNumber) && account.getAccountClass().getAccClass().equals(AccountUtil.YTRMC_FONU_ISLEMCI_SKLM_HSB))
						throw new KSPException(TM714_errorCode,
								"Hesap sınıfı 8 için, TVS üyesinin altında aynı yatırım fonu takas üye koduna sahip 3 hesap sınıfında açılmış bulunan hesabın sicili ile eşleştirilmelidir.");
					if (!regNo2.equals(criRegisterNumber) && account.getAccountClass().getAccClass().equals(AccountUtil.YTRMC_ORTK_ISLEMCI_SKLM_HSB))
						throw new KSPException(TM715_errorCode,
								"Hesap sınıfı 11 için, TVS üyesinin altında aynı yatırım ortaklığı takas üye koduna sahip 10 hesap sınıfında açılmış bulunan hesabın sicili ile eşleştirilmelidir.");
				}
			}

			try {
				partnershipRatio = spin.get("ORTAKLIK_ORANI").toBigDecimal();// ortaklık
				// payı
			}
			catch (KSPException e) {
				// Number Format Exception
				throw new KSPException(TM96_errorCode,
						"Ortaklık payı hatalı, Tekil hesaplar için 100, Müşterek müteselsil hesaplar için 100, Müşterek Oransal hesaplar için 0 ile 100 (sıfırdan büyük, yüzden küçük) arasında olmalı ve kimlik toplamları 100 olmalıdır.");
			}

			msgOID = spin.getAsString("MESSAGE_OID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String gender = (spin.existsKey("CINSIYETI") ? spin.getAsString("CINSIYETI") : "");

			String tcKimlikNo = "";
			if (spin.existsKey("TC_KIMLIK_NO"))
				tcKimlikNo = spin.getAsString("TC_KIMLIK_NO");
			Investor invPasifKontrol = null;
			if (!tcKimlikNo.equals(""))
				invPasifKontrol = AccountUtil.getInvByMernis(new BigDecimal(tcKimlikNo));
			if (invPasifKontrol != null && invPasifKontrol.getInvStat() == PASIF)
				throw new KSPException(ErrorConstants.Y124_errorCode, "Sicil Numarasının Statusu P Pasif- olmamalıdır");

			if (!gender.equals("") && !(gender.equals(GENDER_FEMALE) || gender.equals(GENDER_MALE)))
				throw new KSPException(F058_errorCode, "Cinsiyet bilgisi girilmişse Kadın veya Erkek olmalıdır");

			if (!domReal.equals(UYRUK_YERLI) && !domReal.equals(UYRUK_YABANCI)) {
				throw new KSPException(TM93_errorCode, "Uyruğu Yerli veya Yabancı olmalıdır");
			}
			if (domReal.equals(UYRUK_YERLI)
					&& !(real.equals(KIMLIK_GERCEK) || real.equals(KIMLIK_DIGER) || real.equals(KIMLIK_TUZEL))
					&& !taxPayerType.equals(TAM_MUKELLEF)) {
				throw new KSPException(TM168_errorCode, "Uyruğu Yerli ise Mükellef türü tam olmalıdır.");
			}
			if (domReal.equals(UYRUK_YABANCI)) {
				if (!spin.existsAndNotBlank("YABANCI_KIMLIK_NO") && spin.getAsString("ULKE").equals(TURKIYE)
						&& !spin.getAsString("ULKE").equals("")) {
					throw new KSPException(TM817_errorCode, "Uyruk Yabancı seçildi ise Ülke bilgisi Türkiye seçilemez.");
				}
			}
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_DIGER)) {
				if (!spin.getAsString("ULKE").equals(TURKIYE) && !spin.getAsString("ULKE").equals("")) {
					throw new KSPException(TM818_errorCode, "Uyruk Yerli seçildi ise Ülke bilgisi Türkiye'den başka bir ülke seçilemez.");
				}
			}
			if (!real.equals(KIMLIK_DIGER) && !real.equals(KIMLIK_FON) && !real.equals(KIMLIK_GERCEK) && !real.equals(KIMLIK_TUZEL)
					&& !real.equals(KIMLIK_YATORTK)) {
				throw new KSPException(TM94_errorCode, "Kimlik Tipi Gerçek, Tüzel, Fon,Yatırım ortaklığı veya diğer olmalıdır");
			}
			if (criRegisterNumber.equals("") && !(real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)))
					&& !taxPayerType.equals(DAR_MUKELLEF) && !taxPayerType.equals(TAM_MUKELLEF)) {
				throw new KSPException(TM95_errorCode, "Kimlik tipi diğer değil ise Mükellef Türü Dar Mükellef veya Tam Mükellef olmalıdır");
			}

			if ((real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL))) && !taxPayerType.equals(DAR_MUKELLEF)
					&& !taxPayerType.equals(TAM_MUKELLEF) && !taxPayerType.equals("")) {
				throw new KSPException(TM391_errorCode, "Mükellef Türü Dar, Tam ve boş olmalıdır");
			}

			if (spin.existsKey("SICIL_KAYIT_NO") && spin.getAsString("SICIL_KAYIT_NO").length() > AccountConstants.MAX_TIC_SICIL_KAYIT_NO)
				throw new KSPException(Y020_errorCode, "Ticaret sicil numarası maximum 20 karakter olmalıdır.");

			if (jointAcc.equals(TEKIL_HESAP)) {
				if (partnershipRatio.compareTo(new BigDecimal(100)) != 0) {
					throw new KSPException(TM96_errorCode, "Ortaklık payı, hesap ortaklık türü tekil için 100 olmalıdır");
				}
			}
			else if (jointAcc.equals(MUSTEREK_HESAP)) {
				if (partnerShipType.equals(ORTAKLIK_TIPI_MUTESELSIL)) {
					if (partnershipRatio.compareTo(new BigDecimal(100)) != 0) {
						throw new KSPException(TM96_errorCode, "Ortaklık payı, hesap ortaklık türü müteselsil için 100 olmalıdır");
					}
				}
				else if (!(partnershipRatio.compareTo(new BigDecimal(0)) > 0
						&& partnershipRatio.compareTo(new BigDecimal(100)) < 0)) {
					throw new KSPException(TM96_errorCode,
							"Ortaklık payı, hesap ortaklık türü müşterek için 0 ile 100 (yüzden küçük) arasında olmalıdır");
				}
			}
			if (accClass.equals(YTRMC_FONU_SKLM_HSB) && !real.equals(KIMLIK_FON)) {
				throw new KSPException(Y126_errorCode, "Eşleştrilecek Hesabın sınıfı 3 ise kimlik tipi “Fon” olmalıdır");
			}
			if (accClass.equals(YTRM_ORTK_SKLM_HSB) && !real.equals(KIMLIK_YATORTK)) {
				throw new KSPException(Y127_errorCode, "Eşleştrilecek Hesabın sınıfı 10 ise kimlik tipi “Yatırım ortaklığı” olmalıdır.");
			}
			if (domReal.equals(UYRUK_YABANCI) && !(accClass.equals(YTRMC_SKLM_HSB) || accClass.equals(PRTFY_YTRMC_SKLM_HSB)
					|| accClass.equals(IHRACCI_ORTAK_HESABI) || accClass.equals(YMSK_GLOBAL_HESAP))) {
				throw new KSPException(Y128_errorCode, "Eşleştrilecek kimliğin uyruğu yabancı ise, hesabın sınıfı 1,2 veya 6 olmalıdır.");
			}
			if (accType.equals(HESAP_TIPI_HAMILINE)) {
				throw new KSPException(Y129_errorCode, "Eşleştirilecek hesap Hamiline olmamalıdır");
			}
			if ((accClass.equals(AK_PORTFOY_HESABI) || accClass.equals(HALKA_ARZ) || accClass.equals(ACENTE_ISLEMCI_SKLM_HSB)
					|| accClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB))
					&& !(real.equals(KIMLIK_TUZEL) || real.equals(KIMLIK_YATORTK))) {
				throw new KSPException(Y190_errorCode, "Eşleştrilen hesabın sınıfı 4, 5, 7 veya 9 ise kimlik tipi tüzel olmalıdır.");
			}

		

			Member member = AccountUtil.getMember(mbrID);

			if (accClass.equals(AK_PORTFOY_HESABI)) {
				if (!member.getTitle().equals(spin.getAsString("UNVANI"))) {
					throw new KSPException(Y189_errorCode,
							"Eşleştrilen hesabın sınıfı 4 (AK Portföy hesabı) veya 5 (Halka arz hesabı) ise kimliğin unvanı ile hesabın açıldığı üyenin unvanı aynı olmalıdır.");
				}
			}

			if (jointAcc.equals(MUSTEREK_HESAP)) {
				// ADI + SOYADI + DOGUM_TARIHI + VERGI_KIMLIK_NO + UNVANI
				String sql = "from TempInvestor ti where ti.accMbr.mbrAccNo = :accNo and";

				if (spin.existsKey("MEMBER_ID")) {
					sql += " ti.accMbr.mbrId= :mbrId and";
				}
				if (spin.existsKey("ADI")) {
					sql += " ti.firstName = :firstName and";
				}
				if (spin.existsKey("SOYADI")) {
					sql += " ti.lastName = :lastName and";
				}
				if (spin.existsKey("MKK_SICIL_NO") && !"".equals(spin.getAsString("MKK_SICIL_NO"))) {
					sql += " ti.registryNo = :regNo and";
				}
				if (spin.existsKey("UNVANI")) {
					sql += " ti.title = :title and";
				}
				if (spin.existsKey("VERGI_KIMLIK_NO")) {
					sql += " ti.taxNo = :taxNo and";
				}
				if (spin.existsAndNotBlank("DOGUM_TARIHI")) {
					sql += " to_char(ti.birthDate,'yyyy') = :birthDate and";
				}
				Query<?> query = session.createQuery(sql.substring(0, sql.length() - 4));
				query.setParameter("accNo", accNo);
				if (spin.existsKey("MEMBER_ID")) {
					query.setParameter("mbrId", spin.getAsString("MEMBER_ID"));
				}
				if (spin.existsKey("ADI")) {
					query.setParameter("firstName", spin.getAsString("ADI"));
				}
				if (spin.existsKey("SOYADI")) {
					query.setParameter("lastName", spin.getAsString("SOYADI"));
				}
				if (spin.existsKey("MKK_SICIL_NO") && !"".equals(spin.getAsString("MKK_SICIL_NO"))) {
					query.setParameter("regNo", Integer.parseInt(spin.getAsString("MKK_SICIL_NO")));
				}
				if (spin.existsKey("UNVANI")) {
					query.setParameter("title", spin.getAsString("UNVANI"));
				}
				if (spin.existsKey("VERGI_KIMLIK_NO")) {
					query.setParameter("taxNo", spin.getAsString("VERGI_KIMLIK_NO"));
				}
				if (spin.existsAndNotBlank("DOGUM_TARIHI")) {
					query.setParameter("birthDate", spin.getAsString("DOGUM_TARIHI").substring(0, 4));
				}
				query.setMaxResults(1);
				List list = query.list();
				if (list.size() > 0) {
					throw new KSPException(Y159_errorCode, "Hesap Müşterek ise eşleştirilen kimlikler birbirinden farklı olmalıdır.");
				}
			}

			TempInvestor tempInvestor = new TempInvestor();
			tempInvestor.setForeignFlg(domReal);
			tempInvestor.setGercekTuzel(real);
			tempInvestor.setTaxpayerType(taxPayerType);
			tempInvestor.setPartnerPct(partnershipRatio);
			tempInvestor.setMatchDate(new MKKDateTime().getDateTime());

			if (!criRegisterNumber.equals("")) {
				tempInvestor.setRegistryNo(Integer.parseInt(criRegisterNumber));
			}

			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				tempInvestor.setFirstName(spin.getAsString("ADI"));
				tempInvestor.setLastName(spin.getAsString("SOYADI"));
				if (spin.getAsString("TC_KIMLIK_NO").equals("")) {
					tempInvestor.setMernis(new BigDecimal(0));
				}
				else {
					tempInvestor.setMernis(new BigDecimal(spin.getAsString("TC_KIMLIK_NO")));
				}
				if (spin.getAsString("DOGUM_TARIHI").equals("")) {
					tempInvestor.setBirthDate(null);
				}
				else {
					tempInvestor.setBirthDate(spin.getAsString("DOGUM_TARIHI"));
				}
				tempInvestor.setTaxNo(spin.getAsString("TC_KIMLIK_NO"));
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
				tempInvestor.setTitle(spin.getAsString("UNVANI"));
				lei = AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), spin.getAsString("VERGI_KIMLIK_NO"), spin.getAsString("UNVANI"), "");
				AccountUtil.validateLei(lei);
				tempInvestor.setLei(lei);

				tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvestor.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
				tempInvestor.setTitle(spin.getAsString("UNVANI"));

				tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvestor.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				lei = AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), spin.getAsString("VERGI_KIMLIK_NO"), spin.getAsString("UNVANI"), "");
				AccountUtil.validateLei(lei);
				tempInvestor.setLei(lei);
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
				tempInvestor.setTitle(spin.getAsString("UNVANI"));
				tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvestor.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				lei = AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), spin.getAsString("VERGI_KIMLIK_NO"), spin.getAsString("UNVANI"), "");
				AccountUtil.validateLei(lei);
				tempInvestor.setLei(lei);
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && !spin.existsAndNotEmpty("YABANCI_KIMLIK_NO")) {
				tempInvestor.setFirstName(spin.getAsString("ADI"));
				tempInvestor.setLastName(spin.getAsString("SOYADI"));
				tempInvestor.setIdSerialNo(spin.getAsString("KIMLIK_SERI_NO"));
				tempInvestor.setFatherName(spin.getAsString("BABA_ADI"));
				tempInvestor.setMotherName(spin.getAsString("ANNE_ADI"));
				if (!spin.getAsString("ULKE").equals(""))
					tempInvestor.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));
				tempInvestor.setBirthPlace(spin.getAsString("DOGUM_YERI"));
				if (spin.getAsString("DOGUM_TARIHI").equals("")) {
					tempInvestor.setBirthDate(null);
				}
				else {

					if (!MKKDateTimeUtil.validateDate(spin.getAsString("DOGUM_TARIHI"), MKKDateTimeFormat.MKKDate)) {
						throw new KSPException(F011_errorCode, "Doğum tarihi tarih formatına uygun olmalıdır.");
					}

					// PRT-15467
					// MKKDate sınıfında doğum tarihi kısıtı olduğundan dolayı
					// Calender cullanılmıştır

					MKKDateTime dogumTarihi = new MKKDateTime(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("DOGUM_TARIHI")));
					if (MKKDateTimeUtil.isAfterDate(dogumTarihi, new MKKDateTime(true)))
						throw new KSPException(F011_errorCode, "Doğum tarihi güncel tarihten küçük olmalıdır.");

					tempInvestor.setBirthDate(spin.getAsString("DOGUM_TARIHI").toString());
				}

				tempInvestor.setGender(spin.getAsString("CINSIYETI"));
				tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && spin.existsAndNotEmpty("YABANCI_KIMLIK_NO")) {
				tempInvestor.setFirstName(spin.getAsString("ADI"));
				tempInvestor.setLastName(spin.getAsString("SOYADI"));
				if (spin.getAsString("YABANCI_KIMLIK_NO").equals("")) {
					tempInvestor.setMernis(new BigDecimal(0));
				}
				else {
					tempInvestor.setMernis(new BigDecimal(spin.getAsString("YABANCI_KIMLIK_NO")));
				}
				if (spin.getAsString("DOGUM_TARIHI").equals("")) {
					tempInvestor.setBirthDate(null);
				}
				else {
					tempInvestor.setBirthDate(spin.getAsString("DOGUM_TARIHI"));
				}
				tempInvestor.setTaxNo(spin.getAsString("YABANCI_KIMLIK_NO"));
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
				String title = spin.getAsString("UNVANI");
				lei = AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), spin.getAsString("VERGI_KIMLIK_NO"), spin.getAsString("UNVANI"), "");
				AccountUtil.validateLei(lei);
				tempInvestor.setLei(lei);
				// PRT-11441 ile çıkarıldı.
				if (taxPayerType.equals(TAM_MUKELLEF)) {
					tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				}
				else if (spin.existsKey("VERGI_KIMLIK_NO")) {
					tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				}

				tempInvestor.setTitle(title);
				tempInvestor.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				if (!spin.getAsString("ULKE").equals(""))
					tempInvestor.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));

				// yabancı & tuzel Sektor ve Altsektor bilgisi alınır
				String sectorCode = spin.existsKey("SEKTOR") ? spin.getAsString("SEKTOR") : "";
				String subSectorCode = spin.existsKey("ALT_SEKTOR") ? spin.getAsString("ALT_SEKTOR") : "";

				if ((StringUtils.isNotBlank(sectorCode) && StringUtils.isBlank(subSectorCode)) || (StringUtils.isBlank(sectorCode) && StringUtils.isNotBlank(subSectorCode))) {
					throw new KSPException(TH416_errorCode, "Sektör kodu girildiğinde alt sektör kodu dolu olmalıdır.");
				}

				if (sectorCode != null && !sectorCode.equals("")) {
					Sector sector = AccountUtil.getSector(sectorCode);
					if (sector == null) {
						throw new KSPException(TM211_errorCode, "Sektör kodu tanımlı olmalıdır.");
					}
					tempInvestor.setSector(sector);

					if (subSectorCode != null && !subSectorCode.equals("")) {
						SubSector subSector = AccountUtil.getSubSector(sectorCode, subSectorCode);
						if (subSector == null) {
							throw new KSPException(TM215_errorCode, "Alt sektör kodu tanımlı olmalıdır");
						}
						tempInvestor.setSubSector(subSector);
					}
				}

			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
				// PRT-11441 ile çıkarıldı
				tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvestor.setTitle(spin.getAsString("UNVANI"));
				lei = AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), spin.getAsString("VERGI_KIMLIK_NO"), spin.getAsString("UNVANI"), "");
				AccountUtil.validateLei(lei);
				tempInvestor.setLei(lei);
				tempInvestor.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				if (!spin.getAsString("ULKE").equals(""))
					tempInvestor.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));
			}
			else if (real.equals(KIMLIK_DIGER)) {
				tempInvestor.setTitle(spin.getAsString("UNVANI"));
				tempInvestor.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvestor.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				lei = AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), spin.getAsString("VERGI_KIMLIK_NO"), spin.getAsString("UNVANI"), "");
				AccountUtil.validateLei(lei);
				tempInvestor.setLei(lei);
				if (!spin.getAsString("ULKE").equals(""))
					tempInvestor.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));
			}

			TempAccsInMbr taim = AccountUtil.getTempAccInMbr(mbrID, accNo, "");
			if (taim != null) {
				if (taim.getOpStat().equals(ESLESME_DUZELTILECEK)) {
					Iterator iterInv = AccountUtil.getTempInvestors(taim).iterator();
					while (iterInv.hasNext()) {
						TempInvestor ti = (TempInvestor) iterInv.next();
						Iterator iterAdd = AddressUtil.getAddresses(ti).iterator();
						while (iterAdd.hasNext()) {// MAX
							// 2
							TempAddress tempAddress = (TempAddress) iterAdd.next();
							// temp adres kayıtlarını sil
							tempAddress.setRecordStatus(STATUS_DELETED);
							session.update(tempAddress);
						}
						// temp kimlik kayıtlarını sil
						ti.setRecordStatus(STATUS_DELETED);
						session.update(ti);
					}
					// temp üye hesap kaydını sil
					taim.setRecordStatus(STATUS_DELETED);
					session.update(taim);
					session.flush();
				}
				else if (taim.getOpStat().equals(ESLESME_ONAY)
						|| (account.getJointAcc().equals(TEKIL_HESAP) && taim.getOpStat().equals(
								ESLESME_GIRIS))) {
					throw new KSPException(TM92_errorCode, "EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no'ya ait bir kayıt olmamalıdır.");
				}
			}

			Investor investor = null;
			if (!criRegisterNumber.equals("")) {
				investor = AccountUtil.getInvestorByRegNo(criRegisterNumber);

				if (investor == null) {
					throw new KSPException(Y123_errorCode, "Sicil Numarası INVESTORS listesinde tanımlı olmalıdır");
				}
				else {
					if (investor.getInvStat().equals(PASIF)) {
						throw new KSPException(Y124_errorCode, "Sicil Numarasının Statusu “P–Pasif” olmamalıdır.");
					}

					if (real.equals(KIMLIK_GERCEK)) {
						if (!(investor.getFirstName() != null && investor.getFirstName().equals(tempInvestor.getFirstName()))
								|| !(investor.getLastName() != null && investor.getLastName().equals(tempInvestor.getLastName()))) {
							throw new KSPException(Y125_errorCode,
									"Sicil Numarasına ait bilgiler ile mesajda bildirilen bilgilerin tümü birebir uyumlu olmalıdır");
						}
					}
					else {
						if (!(investor.getTitle() != null && investor.getTitle().equals(tempInvestor.getTitle()))) {
							throw new KSPException(Y125_errorCode,
									"Sicil Numarasına ait bilgiler ile mesajda bildirilen bilgilerin tümü birebir uyumlu olmalıdır");
						}
					}
					if (!StringUtils.equals(investor.getGercekTuzel(), real) || !StringUtils.equals(investor.getForeignFlg(), domReal))
						throw new KSPException(ErrorConstants.TH039_errorCode);
				}
			}

			/*
			 * TEMP_ACCS_IN_MBRS, TEMP_INVESTORS ve TEMP_ADDRESSES tablolarında kayıtlar oluşturulur
			 */
			// create TempAccInMbr (TEMP_ACCS_IN_MBRS) mesaj başına sadece bir
			// kayıt oluşturuluyor
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrID, accNo, "");
			if (tempAccsInMbr == null) {
				tempAccsInMbr = new TempAccsInMbr();
				tempAccsInMbr.setMbrId(mbrID);
				tempAccsInMbr.setMbrAccNo(accNo);
				
				// TH207 Batch geliyorsa
				if(spin.existsAndNotBlank("OLD_MSG_ID_OID"))
					tempAccsInMbr.setMsgIdOid(spin.getAsString("OLD_MSG_ID_OID"));
				else
					tempAccsInMbr.setMsgIdOid(msgOID);

				if (processType.equals("GIRIS")) {
					tempAccsInMbr.setOpStat(ESLESME_GIRIS);
				}
				else if (processType.equals("GUNCELLE")) {
					tempAccsInMbr.setOpStat(ESLESME_GUNCELLE);
				}
				tempAccsInMbr.setRecordStatus(STATUS_ACTIVE);
				tempAccsInMbr.setMsgDate(new MKKDateTime(true).toDateString());
				session.save(tempAccsInMbr);
				session.flush();
			}
			else {
				if (jointAcc.equals(TEKIL_HESAP)) {
					throw new KSPException(TM92_errorCode, "Tekil hesap için eşleşme bekeyen kayıt olmamalıdır.");
				}
			}

			// create TempInvestor (TEMP_INVESTORS)
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				tempInvestor.setOnlineCheck(HAYIR);// henüz online control
				// edilmedi
			}
			else {
				tempInvestor.setOnlineCheck(EVET);
			}
			tempInvestor.setInvStat(ESLESME_GIRIS);
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				tempInvestor.setMaliyeStat(MALIYE_KABUL);
			}
			else {
				tempInvestor.setMaliyeStat(ESLESME_GIRIS);
			}

			tempInvestor.setAccMbr(tempAccsInMbr);
			tempInvestor.setMsgSeqNo(new BigDecimal(orderIndex));
			tempInvestor.setRecordStatus(STATUS_ACTIVE);
			tempInvestor.setMkFlag(mkFlag);
			session.save(tempInvestor);
			session.flush();

			// ADDRESS1, ADDRESS2, ADDRESS3 alanları en fazla 40 karakter
			// olmalıdır.
			String address1 = spin.existsKey("ADRES_IRTIBAT_ADRES1") ? spin.get("ADRES_IRTIBAT_ADRES1").toString() : "";
			String address2 = spin.existsKey("ADRES_IRTIBAT_ADRES2") ? spin.get("ADRES_IRTIBAT_ADRES2").toString() : "";
			String address3 = spin.existsKey("ADRES_IRTIBAT_ADRES3") ? spin.get("ADRES_IRTIBAT_ADRES3").toString() : "";

			// --------------------------------------------------------------------------------------
			// email alanları ekrandan email1,email2,email3 olarak csvden email1
			// olarak gelmektedir
			// --------------------------------------------------------------------------------------
			String email1 = spin.get("ADRES_IRTIBAT_EMAIL1").toString();

			if (domReal.equals(UYRUK_YERLI) && !real.equals(KIMLIK_GERCEK)) {
				if (StringUtils.isBlank(email1))
					throw new KSPException(TH210_errorCode, " yerli tüzel/fon/yatırım ortaklığı/diğer yatırımcılar için Email alanı zorunludur.");
			}
			if (!email1.equals("")) {
				Pattern p = Pattern.compile(EMAIL_REG_EX);
				Matcher m = p.matcher(email1);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}

			String email2 = spin.existsKey("ADRES_IRTIBAT_EMAIL2") ? spin.get("ADRES_IRTIBAT_EMAIL2").toString() : "";
			String email3 = spin.existsKey("ADRES_IRTIBAT_EMAIL3") ? spin.get("ADRES_IRTIBAT_EMAIL3").toString() : "";

			if (address1.length() > MAXADDRESSLENGTH || address2.length() > MAXADDRESSLENGTH || address3.length() > MAXADDRESSLENGTH)
				throw new KSPException(TM447_errorCode, "Adres alanı en fazla 40 karakter olmalıdır");

			if (spin.existsKey("ADRES_IRTIBAT_ADRES_TURU")) {
				String countryCode = spin.get("ADRES_IRTIBAT_ULKE").toString();
				String cityCode = countryCode.equals(TURKIYE) ? spin.getAsString("ADRES_IRTIBAT_IL") : spin.getAsString("ADRES_IRTIBAT_YABANCI_IL");

				TempAddress tempAddress = new TempAddress();
				tempAddress.setTempInvestor(tempInvestor);
				tempAddress.setAddressClass(ADRES_IRTIBAT);
				tempAddress.setAddressType(spin.get("ADRES_IRTIBAT_ADRES_TURU").toString());
				tempAddress.setAdnksCheck(StringUtils.equals(KSPConstants.ADRES_ADNKS, spin.get("ADRES_IRTIBAT_ADRES_TURU").toString())?ADRESS_ADNKS_YES:ADRESS_ADNKS_NO);
				
				if (tempAddress.getAdnksCheck().equals(ADRESS_ADNKS_YES) && investor != null) {
					MkkLogger.log(MkkLevel.INFO, " [ " + investor.getObjid() + " ] yatirimci bilgisi var, adres bilgisi kontrol ediliyor.");
					if (AccountUtil.isAdnksTempAddressExists(investor) || AccountUtil.isOlderAddressExists(investor))
						tempAddress.setAdnksCheck(ADRESS_ADNKS_NO);
				}

				String adresIrtibatCep = spin.get("ADRES_IRTIBAT_CEP").toString();
				tempAddress.setMobile(adresIrtibatCep);
				tempAddress.setEmail1(email1);
				tempAddress.setEmail2(email2);
				tempAddress.setEmail3(email3);

				tempAddress.setDistrict(spin.get("ADRES_IRTIBAT_SEMT").toString());
				tempAddress.setPostalCode(spin.get("ADRES_IRTIBAT_POSTA_KODU").toString());
				if (countryCode.equals(TURKIYE))
					tempAddress.setWard(spin.get("ADRES_IRTIBAT_MAHALLE").toString());
				else
					tempAddress.setState(spin.get("ADRES_IRTIBAT_YABANCI_BOLGE").toString());
				tempAddress.setAddress1(spin.get("ADRES_IRTIBAT_ADRES1").toString());
				tempAddress.setAddress2(spin.get("ADRES_IRTIBAT_ADRES2").toString());
				tempAddress.setAddress3(spin.get("ADRES_IRTIBAT_ADRES3").toString());


				// Ülke kodu tanimli değilse TM218 verir
				AccountUtil.getCountry(countryCode);
				if (countryCode.equals(TURKIYE)) {
					if (!adresTuruAdnks) {
						City city = AccountUtil.getCityByCode(cityCode);
						if (city == null) {
							throw new KSPException(TM227_errorCode, "İrtibat adresindeki 'İl' bilgisi sistemde tanımlı olmalıdır.");
						}
						tempAddress.setCityIdOId(city.getObjid());

						County ilce = AccountUtil.getCountyByCode(city.getCityCode(), spin.get("ADRES_IRTIBAT_ILCE").toString());
						if (ilce == null) {
							throw new KSPException(TM230_errorCode, "İrtibat adresindeki 'İlçe' bilgisi sistemde tanımlı olmalıdır.", new String[] { spin.get("ADRES_IRTIBAT_ILCE").toString() });
						}
						if (!ilce.getCity().equals(city)) {
							throw new KSPException(TM55_errorCode, "İl ve ilçe uyumlu olmalıdır.");
						}

						tempAddress.setTownship(spin.get("ADRES_IRTIBAT_ILCE").toString());
					}
				}
				else {
					tempAddress.setCityName(cityCode);
				}

				tempAddress.setCountryCode(countryCode);
				tempAddress.setEntryMsgIdOid(msgOID);
				tempAddress.setEntryMsgSeqNo(new BigDecimal(orderIndex));
				tempAddress.setEntryDate(new MKKDateTime(true).getTime());
				// tempAddress.setOpStat(ADRES_GIRIS);
				tempAddress.setRecordStatus(STATUS_ACTIVE);
				session.save(tempAddress);
				session.flush();
			}
			else {
				throw new KSPException(TM226_errorCode, "İrtibat adresi zorunludur.");
			}

			Investor inv = null;

			if (domReal.equals(UYRUK_YERLI)) {
				if (StringUtils.isNotEmpty(tcKimlikNo) || spin.existsAndNotBlank("VERGI_KIMLIK_NO"))
					inv = AccountUtil.getInvestorByMernis(StringUtils.isNotEmpty(tcKimlikNo) ? new BigDecimal(tcKimlikNo) : new BigDecimal(spin.getAsString("VERGI_KIMLIK_NO")));
			}
			else if (domReal.equals(UYRUK_YABANCI)) {
				if (spin.existsAndNotBlank("YABANCI_KIMLIK_NO"))
					inv = AccountUtil.getInvestorByMernis(new BigDecimal(spin.getAsString("YABANCI_KIMLIK_NO")));
				else if (spin.existsAndNotBlank("VERGI_KIMLIK_NO"))
					inv = AccountUtil.getInvestorByTaxNo(spin.getAsString("VERGI_KIMLIK_NO"), null);
			}
			if (inv != null && (!inv.getForeignFlg().equals(domReal) || !inv.getGercekTuzel().equals(real)))
				throw new KSPException(TH975_errorCode, "Bilgilerde tutarsızlık var.");
			spOut.put("INFO_MESSAGE", outMessage);
			AccountUtil.makeNotification(_0000_errorCode, "" + orderIndex, msgOID, purpose, sendRef, sendMember, spin, false);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Giriş veya düzeltilecek durumunda olan eşleştirme bilgilerini iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_MATCHING, validatorMethod = "deleteMatchingValidator")
	public SP processOrder_DELETE_MATCHING(SP spBag) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = spBag.getAsString("MBR_ID");
			String accNo = spBag.getAsString("ACC_NO");
			String msgOID = spBag.getAsString("MESSAGE_OID");
			String sendRef = spBag.getAsString("SENDER_REFERENCE");
			String sendMember = spBag.getAsString("SENDER_MEMBER");
			String purpose = spBag.getAsString("PURPOSE");

			Account account = AccountUtil.getAccount(mbrId, accNo, false);
			if (account == null || AccountUtil.hasAccInvestors(mbrId, accNo)) {// kayıt yok veya var ama eşleşmiş
				throw new KSPException(TM91_errorCode, "ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}
			
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbrNotON(mbrId, accNo);
				
			if (tempAccsInMbr != null && (tempAccsInMbr.getOpStat().equals(ESLESME_DUZELTILECEK) || tempAccsInMbr.getOpStat().equals(ESLESME_GUNCELLE))) {
				TH13.controlAccDependency(account.getObjid(), account.getOpeningDate(), mbrId, accNo);
			}

			if (NORMAL_ISLEM_YAPABILIR.equals(account.getAccBannedStat())) {
				AccsInMbr aim = account.getAccsInMbrs();
				AccountUtil.createAccBanStatUpdateLog(msgOID, aim, account.getAccBannedStat(), KIMLIKSIZ, AccountConstants.ACC_LOG_OP_TH14);
				// Hesap yasaklılık durumu “K : Kimliksiz” olarak güncellenir
				account.setAccBannedStat(KIMLIKSIZ);
				account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
				session.update(account);
			}

			List<TempInvestor> tempInvestorList;

			// kimlik ve adresleri sil
			if (tempAccsInMbr != null) {
				tempInvestorList = AccountUtil.getTempInvestors(tempAccsInMbr);

				// üye hesap kaydını sil
				tempAccsInMbr.setRecordStatus(STATUS_DELETED);
				session.update(tempAccsInMbr);
			}
			else {
				tempInvestorList = AccountUtil.getTempInvestorsNotON(mbrId, accNo);
			}

			for (TempInvestor tempInvestor : tempInvestorList) {
				Iterator iterAdd = AddressUtil.getAddresses(tempInvestor).iterator();
				while (iterAdd.hasNext()) {// MAX 2
					TempAddress tempAddress = (TempAddress) iterAdd.next();
					tempAddress.setRecordStatus(STATUS_DELETED);
					session.update(tempAddress);
				}
				tempInvestor.setRecordStatus(STATUS_DELETED);
				session.update(tempInvestor);
			}

			AccountUtil.makeNotification(_0000_errorCode, "0", msgOID, purpose, sendRef, sendMember, spBag, false);
			session.flush();
			return new SP();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static SP putError(SP spout, int orderIndex, String seqNo, String errorCode, String errDesc, String csvRowText) {
		spout.put("LIST", orderIndex, "ORDER_NO", seqNo);
		spout.put("LIST", orderIndex, "ERROR_CODE", errorCode);
		spout.put("LIST", orderIndex, "ERROR_DETAILS", new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc());
		spout.put("LIST", orderIndex, "ERROR_CSV_LINE", csvRowText);

		return spout;
	}

	private static SP putError(SP spout, String errorCode, int length, int maxCsvRow) {
		spout.put("LIST", 0, "ORDER_NO", 0);
		spout.put("LIST", 0, "ERROR_CODE", errorCode);
		spout.put("LIST", 0, "ERROR_DETAILS", new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc()
				+ "\n" + "Max. emir sayısı : " + maxCsvRow
				+ ", Gönderilen emir sayısı : " + length);
		spout.put("LIST", 0, "ERROR_CSV_LINE", "");
		return spout;
	}

	public static boolean isNumeric(String str) {
		Pattern pattern = Pattern.compile("^(([0-9]*)|(([0-9]*).([0-9]*)))$");
		Matcher matcher = pattern.matcher(str);
		if (matcher.matches())
			return true;
		return false;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_MATCHING_CSV, validatorMethod = "newMatchingValidator")
	public SP processOrder_NEW_MATCHING_CSV(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
		String msgOID = spIn.getAsString("MESSAGE_OID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String purpose = spIn.getAsString("PURPOSE");
		String sender = spIn.getAsString("SENDER");
		// PARSE CSV
		CsvReader csv = null;
		try {
			session = HibernateUtil.getSession();
			csv = CsvReader.parse(spIn.getAsString("CSV"));
			int csvRowCount = CsvUtil.getCsvRowCount(spIn.getAsString("CSV"));

			/*
			 * csv dosyasindan gelen kayitlarin hepsi mbrAccMap map'inde toplanir. Bu map'in key value : mbrId + accNo Oncelikle gelen kayit icin map'te var mi kontrolu yapilir. Eger map'te varsa
			 * Map'ten bu hali alinir, ve kayit eklendikten sonra Map'e geri konur. Eger Map'te yoksa kayit map'e yeni bir key olarak eklenir. Daha sonra recovery calismalari altinda Map'ten tum
			 * entry'ler hesap bazinda alinmis olur ve rollback hesap bazinda yapilmis olur.
			 */
			// COLLECT CSV DATA IN MAP DATA STRUCTURE
			HashMap mbrAccMap = new HashMap();
			int orderIndex = 0;
			int csvIndex = 0;

			boolean csvError = false;

			try {
				HashSet set = new HashSet(csvRowCount * 3 / 2);

				int maxCsvRow = Integer.parseInt(DEFAULT_CSV_MAX_ROW_COUNT);
				try {
					maxCsvRow = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(AccountConstants.ACCOUNT_TH14_CSV_MAX_ROW_COUNT).getKeyValue());
				}
				catch (Exception e) {
					// GENERAL_PARAMS tablosunda bu kayıt bulunamadı veya
					// sayısal bir deger degil.
					MkkLogger.log(MkkLevel.INFO, e.toString());
				}

				// csv max emir sayısı kontrolü
				if (csvRowCount > maxCsvRow) {
					putError(spout, X006_errorCode, csvRowCount, maxCsvRow);
					return spout;
				}

				int lineNo;
				String strLineNo;
				String csvRow;
				while (csv.readRecord()) {
					lineNo = (int) csv.getCurrentRecord();
					strLineNo = String.valueOf(lineNo);
					csvRow = csv.getRawRecord();
					if (csv.getValues().length != 84) {
						if (spIn.existsKey("FROM_XML"))
							throw new KSPException(X002_errorCode, "CSV Format Hatası");
						putError(spout, lineNo, strLineNo, X002_errorCode, "CSV Format Hatası", csvRow);
						return spout;
						// throw new KSPException(X002_errorCode, "CSV Format
						// Hatası");
					}

					String seqNo = csv.get(0);// Order Index
					if (!AccountUtil.isNumeric(seqNo)) {
						if (spIn.existsKey("FROM_XML"))
							throw new KSPException(M082_errorCode, "Emir sıra no sayısal değerler içermelidir.");
						putError(spout, lineNo, strLineNo, M082_errorCode,
								"Emir sıra no sayısal değerler içermeli ve 17 karakterden uzun olmamalıdır.", csvRow);
						return spout;
					}
					if (set.contains(seqNo)) {
						if (spIn.existsKey("FROM_XML"))
							throw new KSPException(M068_errorCode,
									"Mesaj içerisinde aynı mesaj  ve emir numarasına sahip başka bir emir olmamalıdır.");
						putError(spout, lineNo, strLineNo, M068_errorCode,
								"Mesaj içerisinde aynı mesaj  ve emir numarasına sahip başka bir emir olmamalıdır.", csvRow);
						return spout;
						// throw new KSPException(X002_errorCode, "CSV Format
						// Hatası");
					}
					set.add(seqNo);
				}
				set = null;

				csv = CsvReader.parse(spIn.getAsString("CSV"));
				while (csv.readRecord()) {
					String mbrIdAccNo = csv.get(1) + csv.get(2);// KEY =
					// MBRID+ACCNO
					SP orderBag = new SP();
					/*
					 * Eger map'te varsa Map'ten bu hali alinir, ve kayit eklendikten sonra Map'e geri konur. Eger Map'te yoksa kayit map'e yeni bir key olarak eklenir., Amac : uye + hesap no ayni
					 * olan satirlar tek map altinda tutulur. orderBag : Map'te tutulan SP
					 * 
					 */
					if (mbrAccMap.containsKey(mbrIdAccNo)) {
						orderBag = (SP) mbrAccMap.get(mbrIdAccNo);
						orderIndex = orderBag.getSize("TABLE");
					}
					else {
						orderIndex = 0;
					}

					orderBag.put("TABLE", orderIndex, "CSV_ROW", csv.getRawRecord());
					orderBag.put("TABLE", orderIndex, "CSV_ORDER_NO", "" + csv.getCurrentRecord());
					orderBag.put("TABLE", orderIndex, "SEQ_NO", csv.get(0));
					orderBag.put("TABLE", orderIndex, "MEMBER_ID", csv.get(1).toUpperCase());
					orderBag.put("TABLE", orderIndex, "ACC_NO", csv.get(2));
					String domReal = csv.get(3);// Uyruk : Yerli/yabancı
					String real = csv.get(4);// Kimlik tipi :
					// Gerçek,Tüzel,Fon,YatOrtk,Diğer
					String taxPayerType = csv.get(5);
					String partnerPct = csv.get(6);
					String criRegisterNumber = csv.get(7);// MKKSicil No
					String mernis = csv.get(11); // Mernis No
					orderBag.put("TABLE", orderIndex, "UYRUK", domReal);
					orderBag.put("TABLE", orderIndex, "KIMLIK_TIPI", real);
					orderBag.put("TABLE", orderIndex, "ORTAKLIK_ORANI", partnerPct);
					orderBag.put("TABLE", orderIndex, "MUKELLEF_TURU", taxPayerType);
					orderBag.put("TABLE", orderIndex, "MKK_SICIL_NO", criRegisterNumber);

					boolean hasRegistryNumber = !criRegisterNumber.equals("");
					boolean hasAdditionalInfo = false;

					if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
						orderBag.put("TABLE", orderIndex, "ADI", csv.get(8).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SOYADI", csv.get(9).toUpperCase());
						orderBag.put("TABLE", orderIndex, "DOGUM_TARIHI", csv.get(10));
						orderBag.put("TABLE", orderIndex, "TC_KIMLIK_NO", csv.get(11));
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(12));

						// check for additional information
						for (int j = 13; j < ADDRESS_START; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						// KSP-5382 için eklenen kontroller
						if (hasRegistryNumber) {
							// check for additional information
							for (int j = 10; j < 13; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
						orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(13).toUpperCase());
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(14));
						orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(15).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(16));

						// check for additional information
						for (int j = 8; j < 13; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 16; j < ADDRESS_START - 4; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						// KSP-5382 için eklenen kontroller
						if (hasRegistryNumber) {
							// check for additional information
							for (int j = 13; j < 16; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
						orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(17).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(18));
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(19));
						orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(20).toUpperCase());

						// check for additional information
						for (int j = 7; j < 17; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 20; j < ADDRESS_START - 4; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						// KSP-5382 için eklenen kontroller
						if (hasRegistryNumber) {
							// check for additional information
							for (int j = 17; j < 21; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
						orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(21).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SEKTOR", csv.get(23));
						orderBag.put("TABLE", orderIndex, "ALT_SEKTOR", csv.get(24));
						orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(25)); //
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(26));
						orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(28).toUpperCase());
						orderBag.put("TABLE", orderIndex, "ULKE", csv.get(29));

						// check for additional information
						for (int j = 7; j < 21; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 30; j < ADDRESS_START - 2; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						// KSP-5382 için eklenen kontroller
						if (hasRegistryNumber) {
							// check for additional information
							for (int j = 21; j < 30; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
						String vergiNo = csv.get(50);
						if (StringUtils.isEmpty(mernis)) {
							orderBag.put("TABLE", orderIndex, "ADI", csv.get(30).toUpperCase());
							orderBag.put("TABLE", orderIndex, "SOYADI", csv.get(31).toUpperCase());
							orderBag.put("TABLE", orderIndex, "KIMLIK_SERI_NO", csv.get(32));
							orderBag.put("TABLE", orderIndex, "BABA_ADI", csv.get(33).toUpperCase());
							orderBag.put("TABLE", orderIndex, "ANNE_ADI", csv.get(34).toUpperCase());
							orderBag.put("TABLE", orderIndex, "ULKE", csv.get(35));
							orderBag.put("TABLE", orderIndex, "DOGUM_YERI", csv.get(36));
							orderBag.put("TABLE", orderIndex, "DOGUM_TARIHI", csv.get(37));
							orderBag.put("TABLE", orderIndex, "CINSIYETI", csv.get(38));
							orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(39));
							orderBag.put("TABLE", orderIndex, "YABANCI_KIMLIK_NO", "");
							orderBag.put("TABLE", orderIndex, "RD_YABANCI_KMLK_NO_SELECTED", "0");
							// check for additional information
							for (int j = 7; j < 30; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
							for (int j = 40; j < ADDRESS_START - 2; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
							// KSP-5382 için eklenen kontroller
							if (hasRegistryNumber) {
								// check for additional information
								for (int j = 30; j < 40; j++) {
									if (csv.get(j).length() > 0) {
										hasAdditionalInfo = true;
										break;
									}
								}
							}
						}
						else {
							orderBag.put("TABLE", orderIndex, "ADI", csv.get(30).toUpperCase());
							orderBag.put("TABLE", orderIndex, "SOYADI", csv.get(31).toUpperCase());
							orderBag.put("TABLE", orderIndex, "DOGUM_TARIHI", csv.get(37));
							orderBag.put("TABLE", orderIndex, "YABANCI_KIMLIK_NO", csv.get(11));
							orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(39));
							orderBag.put("TABLE", orderIndex, "RD_YABANCI_KMLK_NO_SELECTED", "1");
						}
						if (StringUtils.isNotEmpty(vergiNo))
							orderBag.put("TABLE", orderIndex, "RD_VERGI_NO_SELECTED", "1");
						else
							orderBag.put("TABLE", orderIndex, "RD_VERGI_NO_SELECTED", "0");

						orderBag.put("TABLE", orderIndex, "MK_FLAG", StringUtils.isBlank(csv.get(73)) ? "0" : csv.get(81).equals("Y") ? "1" : "0");

					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
						orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(40).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(41));
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(42));
						orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(43).toUpperCase());

						// check for additional information
						for (int j = 7; j < 40; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 44; j < ADDRESS_START - 2; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						// KSP-5382 için eklenen kontroller
						if (hasRegistryNumber) {
							// check for additional information
							for (int j = 40; j < 44; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
						orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(44).toUpperCase());
						orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(45));
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(46));
						orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(48).toUpperCase());
						orderBag.put("TABLE", orderIndex, "ULKE", csv.get(50));

						// check for additional information
						for (int j = 7; j < 44; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 51; j < ADDRESS_START - 2; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						// KSP-5382 için eklenen kontroller
						if (hasRegistryNumber) {
							// check for additional information
							for (int j = 44; j < 51; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}
					else if (real.equals(KIMLIK_DIGER)) {
						orderBag.put("TABLE", orderIndex, "UNVANI", csv.get(51).toUpperCase());
						orderBag.put("TABLE", orderIndex, "VERGI_KIMLIK_NO", csv.get(52));
						orderBag.put("TABLE", orderIndex, "VERGI_DAIRESI", csv.get(53).toUpperCase());
						orderBag.put("TABLE", orderIndex, "ULKE", csv.get(54));
						orderBag.put("TABLE", orderIndex, "SWIFT_KODU", csv.get(55));
						// check for additional information
						for (int j = 7; j < 51; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}

						// KSP-5382 için eklenen kontroller
						if (hasRegistryNumber) {
							// check for additional information
							for (int j = 51; j < ADDRESS_START - 2; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
						}
					}

					if (hasAdditionalInfo) {
						spout.put("LIST", csvIndex, "ORDER_NO", csv.get(0));
						spout.put("LIST", csvIndex, "ERROR_CODE", X003_errorCode);
						spout.put("LIST", csvIndex, "ERROR_DETAILS", "CSV'den Girilmemesi gereken alanlarla karşılaşıldı.");
						spout.put("LIST", csvIndex, "ERROR_CSV_LINE", csv.get(0) + ',');
						csvIndex++;
						if (spIn.existsKey("FROM_XML"))
							throw new KSPException(X003_errorCode, "CSV'den Girilmemesi gereken alanlarla karşılaşıldı.");
					}


					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES_TURU", csv.get(56));
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES1", csv.get(57));
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES2", csv.get(58));
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ADRES3", csv.get(59));
					String contactCountry = csv.get(75);
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ULKE", contactCountry);
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_SEMT", csv.get(60));
					if (contactCountry.equals(TURKIYE)) {
						orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_MAHALLE", csv.get(61));
						orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_ILCE", csv.get(62));
						orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_IL", csv.get(63));
					}
					else {
						orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_YABANCI_BOLGE", csv.get(65));
						orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_YABANCI_IL", csv.get(64));
					}

					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_POSTA_KODU", csv.get(67));

					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_CEP", csv.get(68));
					orderBag.put("TABLE", orderIndex, "ADRES_IRTIBAT_EMAIL1", csv.get(69));

					/*
					 * Map' e mbrId + accNo key value olarak hesap bazinda eslesmeler atildi. Ornegin EKN908 icin bu hesaba ait tum hesaplar Map'te tutulmaktadir.
					 */
					if (!hasAdditionalInfo)
						mbrAccMap.put(mbrIdAccNo, orderBag);// key-value
					else
						csvError = true;
				}
			}
			catch (ArrayIndexOutOfBoundsException e) {
				spout.put("LIST", 0, "ORDER_NO", "0");
				spout.put("LIST", 0, "ERROR_CODE", X002_errorCode);
				spout.put("LIST", 0, "ERROR_DETAILS", "CSV Format Hatası");

				spout.put("LIST", 0, "ERROR_CSV_LINE", "");

				return spout;
			}

			// PROCESS ORDERS
			Iterator iter = mbrAccMap.entrySet().iterator();

			/*
			 * Map'te hesap bazinda tum eslesmeler tutulmaktadir. Artik (hesap bazinda) eslesmeler; tek tek gonderilecek ve rollback hesap bazinda yapilacak.
			 */
			String csvRow;
			if (!csvError) {

				AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));

				while (iter.hasNext()) {
					Map.Entry entry = (Map.Entry) iter.next();
					SP inBag = (SP) entry.getValue();

					int invCount = inBag.getSize("TABLE");// yatırımcı sayısı

					String mbrID = "";
					String seqNo = "";
					Member member = null;
					if (invCount > 0) {
						try {
							TH14.validate(inBag);
						}
						catch (KSPException e) {
							for (int i = 0; i < invCount; i++) {
								csvRow = inBag.getAsString("TABLE", i, "CSV_ROW");
								seqNo = inBag.getAsString("TABLE", i, "SEQ_NO");
								MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);

							}
							AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
							continue;
						}
						mbrID = inBag.get("TABLE", 0, "MEMBER_ID").toString();
						member = AccountUtil.getMember(mbrID);
						if (member == null) {

							for (int i = 0; i < invCount; i++) {
								csvRow = inBag.getAsString("TABLE", i, "CSV_ROW");
								seqNo = inBag.getAsString("TABLE", i, "SEQ_NO");
								MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow,
								        new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrID }));
							}
							AccountUtil.makeNotification(U001_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
							continue; // Üye tanımlı olmalıdır.
						}
						seqNo = inBag.get("TABLE", 0, "SEQ_NO").toString();

						inBag.put("TABLE", 0, "MESSAGE_OID", msgOID);
						inBag.put("TABLE", 0, "SENDER_REFERENCE", sendRef);
						inBag.put("TABLE", 0, "SENDER_MEMBER", sendMember);
						inBag.put("TABLE", 0, "PURPOSE", purpose);
						inBag.put("TABLE", 0, "SENDER", sender);

						HashMap hmEqual = new HashMap();
						boolean duplicateInvestor = false;
						for (int j = 0; j < invCount; j++) {
							String firstName = inBag.existsKey("TABLE", j, "ADI") ? inBag.get("TABLE", j, "ADI").toString() : "";
							String lastName = inBag.existsKey("TABLE", j, "SOYADI") ? inBag.get("TABLE", j, "SOYADI").toString() : "";
							String birthDate = inBag.existsKey("TABLE", j, "DOGUM_TARIHI") ? inBag.get("TABLE", j, "DOGUM_TARIHI").toString() : "";
							if (!"".equals(birthDate)) {
								birthDate = birthDate.substring(0, 4);
							}
							String taxNo = inBag.existsKey("TABLE", j, "VERGI_KIMLIK_NO") ? inBag.get("TABLE", j, "VERGI_KIMLIK_NO").toString() : "";
							String title = inBag.existsKey("TABLE", j, "UNVANI") ? inBag.get("TABLE", j, "UNVANI").toString() : "";
							String regNo = inBag.existsKey("TABLE", j, "MKK_SICIL_NO") ? inBag.get("TABLE", j, "MKK_SICIL_NO").toString() : "";
							String matchString = firstName + lastName + regNo + birthDate + taxNo + title;

							if (hmEqual.containsKey(matchString)) {
								duplicateInvestor = true;
								break;
							}
							else {
								hmEqual.put(matchString, "1");
							}
						}
						if (duplicateInvestor) {
							for (int i = 0; i < invCount; i++) {
								seqNo = inBag.get("TABLE", i, "SEQ_NO").toString();
								csvRow = inBag.getAsString("TABLE", i, "CSV_ROW");
								seqNo = inBag.getAsString("TABLE", i, "SEQ_NO");
								MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(Y159_errorCode, ""));
							}
							AccountUtil.makeNotification(Y159_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, inBag, false);
							continue;
							// Hesap Müşterek ise eşleştirilen kimlikler
							// birbirinden farklı olmalıdır.
						}
					}

					// Burada hesap bazli esleme servisi cagrilacak
					// CSV Logging
					inBag.put("TABLE", 0, "FROM_CSV", "true");

					inBag.setServiceName(MksServiceEnum.ACCOUNT_NEW_MATCHING_ACC_BASED);
					ServiceExecuter.executeInQueue(inBag, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			if (csv != null) {
				csv.close();
			}
		}

		return spout;
	}
	
	private static void validatePhoneNumber(String phoneNumber) throws KSPException {
		if (phoneNumber.length() > MAX_PHONE_LENGTH)
			throw new KSPException(TM439_errorCode, "Cep telefon no alanının uzunluğu 15 karakteri geçmemelidir.");

		Pattern p = Pattern.compile(KSPConstants.MOBIL_REG_EX);
		Matcher m = p.matcher(phoneNumber);
		if (!m.matches())
			throw new KSPException(TH035_errorCode, "Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır. Örnek1: 5357654321 Örnek2: 05357654321 Örnek3: 00905357654321");
	}

}