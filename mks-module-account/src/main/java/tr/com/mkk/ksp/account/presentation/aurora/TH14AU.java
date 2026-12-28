/*
 * Created on 25.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.TH14;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH14AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : MKK_TM30_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM30_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			SP messageSP = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_NEW_MATCHING);

			SP spForCSBag = SPUtil.copyCSBagToSP(inBag);
			spForCSBag.putAll(messageSP);
			spForCSBag.setServiceName(MksServiceEnum.TH14_SAVE);
			ServiceExecuter.execute(spForCSBag);

			createScreenMessage(outBag, "Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (KSPException e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * SERVICE : MKK_TM30_DELETE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM30_DELETE)
	public static CSBag delete(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_DELETE_MATCHING);

			spIn.put("MBR_ID", inBag.get("MBR_ID").toString());
			spIn.put("ACC_NO", inBag.get("ACC_NO").toString());

			spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_MATCHING);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TM30_GET_PARTNER_PCT Yatımcının hesaptaki oranını verir(AccountIdentities tablosunda)
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM30_GET_PARTNER_PCT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM30_GET_PARTNER_PCT)
	public static CSBag getPartnerPct(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		
		try {
			String partnerPct = "";
			String mbrId = inBag.get("MEMBER_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();
			String criRegisterNumber = inBag.get("CRI_REG_NO").toString();

			Account account = AccountUtil.getAccount(mbrId, accNo, true);
			if (account != null) {
				Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber);
				
				if (StringUtils.equals(account.getJointAcc(), TEKIL_HESAP))
					partnerPct = "100";
				else if (StringUtils.equals(account.getJointAcc(), MUSTEREK_HESAP) && StringUtils.equals(account.getAccPartnershipType(), ORTAKLIK_TIPI_MUTESELSIL))
					partnerPct = "100";
				else if (investor != null) 
					partnerPct = AccountUtil.getPartnerPct(account.getObjid(), investor.getObjid());	
			}

			oBag.put("PARTNER_PCT", partnerPct);
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return oBag;
	}

	/**
	 * SERVICE : MKK_TM30_GET_ADDRESS
	 * 
	 */
	@SuppressWarnings("rawtypes")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM30_GET_ADDRESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM30_GET_ADDRESS)
	public static CSBag getAddress(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		
		try {
			String criRegisterNumber = inBag.get("CRI_REG_NO").toString();
			Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber);

			if (investor != null) {
				Iterator addList = investor.getAddress().iterator();
				
				while (addList.hasNext()) {
					Address address = (Address) addList.next();
					City city = CacheHelper.getCacheByOid(address.getCityIdOId(), City.class);
					String cityCode = city != null ? city.getCityCode() : "";
					
					if (address.getAddressClass().equals("I")) {
						oBag.put("ADRES_TIP", "I");
						oBag.put("ADRES_IRTIBAT_ADRES_TURU", address.getAddressType());
						oBag.put("ADRES_IRTIBAT_ULKE", address.getCountryCode());
						oBag.put("ADRES_IRTIBAT_ADRES1", address.getAddress1());
						oBag.put("ADRES_IRTIBAT_ADRES2", address.getAddress2());
						oBag.put("ADRES_IRTIBAT_ADRES3", address.getAddress3());
						oBag.put("ADRES_IRTIBAT_SEMT", address.getDistrict());
						oBag.put("ADRES_IRTIBAT_MAHALLE", address.getWard());
						oBag.put("ADRES_IRTIBAT_POSTA_KODU", address.getPostalCode());
						oBag.put("ADRES_IRTIBAT_IL", cityCode);
						oBag.put("ADRES_IRTIBAT_ILCE", address.getTownship());
						oBag.put("ADRES_IRTIBAT_YABANCI_IL", address.getCityName());
						oBag.put("ADRES_IRTIBAT_YABANCI_BOLGE", address.getState());
						oBag.put("ADRES_IRTIBAT_CEP_NO", address.getMobile());
						oBag.put("ADRES_IRTIBAT_EMAIL1", address.getEmail1());
					}
				}

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return oBag;
	}

	/**
	 * SERVICE : MKK_TM30_GET_INVESTORS_AND_ADDRESS
	 * 
	 * @param 	inBag
	 * @return 	oBag (Investors in table)
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM30_GET_INVESTORS_AND_ADDRESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM30_GET_INVESTORS_AND_ADDRESS)
	public static CSBag getInvestorsAndAddress(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP outSP = new SP();
		SP serviceSP = new SP();
		
		try {
			serviceSP.put(PARAM_KEY_MEMBER_ID, inBag.get(PARAM_KEY_MEMBER_ID).toString());
			serviceSP.put(PARAM_KEY_ACC_NO, inBag.get(PARAM_KEY_ACC_NO).toString());
			serviceSP.setServiceName(MksServiceEnum.TH14_GET_INVESTORS_AND_ADDRESS);
			outSP = ServiceExecuter.execute(serviceSP);
			outBag = SPUtil.copySPIntoCSBag(outSP);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TM30_VALIDATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM30_VALIDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM30_VALIDATE)
	public static CSBag validate(CSBag inBag) throws CSException {
		try {
			SP spin = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spin);
			TH14.validate(spin);
		}
		catch (KSPException e) {
			handleException(e);
		}
		
		return new CSBag();
	}

	/**
	 * MKK_TH14_GET_ACC_REGNO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH14_GET_ACC_REGNO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH14_GET_ACC_REGNO)
	public static CSBag getAccRegNo(CSBag inBag) throws CSException {
		SP tempSP = new SP();
		CSBag outBag = new CSBag();
		
		try {
			SPUtil.copyCSBagIntoSP(inBag, tempSP);
			if (inBag.existsBagKey("HAS_REGISTRY")) {
				AccsInMbr aim = AccountUtil.getAccsInMbr(tempSP.getAsString("MEMBER_ID"), tempSP.getAsString("ACC_NO"));
				SP spStatus = AccountUtil.hasRegistry(aim.getAccount().getObjid());
				outBag.put("STATUS", spStatus.getAsString("STATUS"));
			}
			else {
				tempSP = AccountUtil.getRegNoByAcc(tempSP);
				outBag.put("REG_NO", tempSP.getAsString("REG_NO"));
				outBag.put("TITLE", tempSP.getAsString("TITLE"));
			}
		}
		catch (KSPException e) {
			handleException(e);
		}
		
		return outBag;
	}

}
