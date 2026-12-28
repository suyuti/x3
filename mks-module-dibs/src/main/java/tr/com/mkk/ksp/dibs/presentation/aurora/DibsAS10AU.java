/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;

/**
 * @author kgungor
 * 
 */
public class DibsAS10AU extends AuroraScreenUI {

	/**
	 * SERVICE : DIBS_AS_AS10_GET_UYEHESAPLARI Uyenin hesap s?n?f? 4 olan ve DBDepo hesaplar?n? döner.
	 * 
	 * @param MBR_ID_OID
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_AS_AS10_GET_UYEHESAPLARI, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_AS_AS10_GET_UYEHESAPLARI)
 public static CSBag getUyeHEsaplari(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrId = inBag.get("MBR_ID").toString();
			SP spDortHesapSiniflilar = DIBSUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS_withMbrID(mbrId, KSPConstants.AK_PORTFOY_HESABI);
			SP spDBDEPO = DIBSUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS_withMbrID(mbrId, KSPConstants.DIBS_DEPO_HESABI);
			for (int i = 0; i < spDortHesapSiniflilar.getSize("LIST"); i++) {
				spDBDEPO.put("LIST", spDBDEPO.getSize("LIST"), "ACC_OID", spDortHesapSiniflilar.getAsString("LIST", i, "ACC_OID"));
			} // spDortHesapSiniflilar hepsini spDbDepo"ya kopyalar.
			for (int accountCounter = 0; accountCounter < spDBDEPO.getSize("LIST"); accountCounter++) {
				String accOid = spDBDEPO.getAsString("LIST", accountCounter, "ACC_OID");
				String accNo = DIBSUtil.call_ACCOUNT_GET_MBR_ACCNO(mbrId, accOid).getAsString("ACC_NO");
				outBag.put("ACCOUNT_TABLE", accountCounter, 0, accNo);
				outBag.put("ACCOUNT_TABLE", accountCounter, 1, accNo);
			}
		} // end of try
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}// getDibsAS10Entries

	/**
	 * SERVICE : DIBS_AS_AS10_GET_BALANCE Uyenin hesap s?n?f? 4 olan ve DBDepo hesaplar?n? döner.
	 * 
	 * @param ACCOUNT_OID, ISIN_MIC_CODE, --SUBACCOUNT_CODE='SERB olarak dusunulur.
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_AS_AS10_GET_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_AS_AS10_GET_BALANCE)
 public static CSBag getBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		outBag.put("BALANCE", " ");
		try {
			String accOid = "";
			if (inBag.existsBagKey("ACCOUNT_OID") && inBag.get("ACCOUNT_OID").toString().length() > 0)
				accOid = inBag.get("ACCOUNT_OID").toString();
			else {
				String accId = "";
				if (!inBag.existsBagKey("ACCOUNT_ID") || inBag.get("ACCOUNT_ID").toString().length() == 0)
					return outBag;

				accId = inBag.get("ACCOUNT_ID").toString();
				String mbrId = inBag.get("MBR_ID").toString();
				SP accountSP = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, accId);
				if (accountSP.existsAndNotBlank("ACC_OID"))
					accOid = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, accId).getAsString("ACC_OID");
				else
					throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı olmalıdır.");
			}

			if (!inBag.existsBagKey("MIC_CODE") || inBag.get("MIC_CODE").toString().length() == 0)
				return outBag;
			if (!inBag.existsBagKey("ADD_DEF_CODE") || inBag.get("ADD_DEF_CODE").toString().length() == 0)
				return outBag;
			if (!inBag.existsBagKey("ISIN_CODE") || inBag.get("ISIN_CODE").toString().length() == 0)
				return outBag;
			String addDefCodeOid = DIBSUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(inBag.get("ADD_DEF_CODE").toString());
			String subAccCodeOid = DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST);
			String isinMicOid = DIBSUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(inBag.get("ISIN_CODE").toString(),
					inBag.get("MIC_CODE").toString());
			BigDecimal balance = DIBSUtil.call_INSTRUCTION_GET_BALANCE(accOid, subAccCodeOid, isinMicOid, addDefCodeOid);
			outBag.put("BALANCE", balance.toString());
		} // end of try
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}// getBalance

	/**
	 * SERVICE : DIBS_AS_AS10_CREATE_TRADE secili kayitlari veritaban?na aktarirken, digerlerini aynen ekrana yans?t?r.
	 * 
	 * @param IS_SELECTED
	 * @param OPER_DATE
	 * @param MBR_ID
	 * @param MBR_ACC_NO
	 * @param INV_ACC_NO
	 * @param MIC_CODE
	 * @param ISIN_CODE
	 * @param ADD_DEF_CODE
	 * @param OPER_TYPE
	 * @param AMOUNT
	 * @param DESC
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_AS_AS10_CREATE_TRADE)
 public static CSBag createTrade(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		inBag.copyTo(outBag);
		try {
			int totalSize = inBag.getSize("DIBS_AS_TABLE");

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Bir Kayit Secerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get("DIBS_AS_TABLE", i, "IS_SELECTED").toString().equals("1")
						&& !inBag.get("DIBS_AS_TABLE", i, "INV_ACC_NO")
								.toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("islem Gerceklestirmek icin Lütfen Bir Kayit Seciniz");

			SP spIn = createMessage(inBag, KSPConstants.DIBS, DIBSConstants.MSG_FUNCTION_AS10_FORM);
			int nOutBagCounter = 0;
			for (int i = 0; i < inBag.getSize("DIBS_AS_TABLE"); i++) {
				if (inBag.get("DIBS_AS_TABLE", i, "IS_SELECTED").toString().equals("1")) {
					SP spProcessOneItem = new SP();
					spProcessOneItem.putAll(spIn);
					spProcessOneItem.setServiceName(MksServiceEnum.DIBS_AS10_PROCESS_ONEITEM);
					spProcessOneItem.put("ORDER_INDEX", i);
					spProcessOneItem.put("MBR_ID", inBag.get("MBR_ID").toString());
					spProcessOneItem.put("MBR_ACC_NO", inBag.get("MBR_ACC_NO").toString());
					spProcessOneItem.put("OPER_TYPE", inBag.get("OPER_TYPE").toString());
					spProcessOneItem.put("INV_ACC_NO", inBag.get("DIBS_AS_TABLE", i, "INV_ACC_NO").toString());
					spProcessOneItem.put("MIC_CODE", inBag.get("DIBS_AS_TABLE", i, "MIC_CODE").toString());
					spProcessOneItem.put("ISIN_CODE", inBag.get("DIBS_AS_TABLE", i, "ISIN_CODE").toString());
					spProcessOneItem.put("ADD_DEF_CODE", inBag.get("DIBS_AS_TABLE", i, "ADD_DEF_CODE").toString());
					spProcessOneItem.put("AS_FLAG", inBag.get("DIBS_AS_TABLE", i, "AS_FLAG").toString());
					spProcessOneItem.put("AMOUNT", inBag.get("DIBS_AS_TABLE", i, "AMOUNT").toString());
					spProcessOneItem.put("DESC", inBag.get("DIBS_AS_TABLE", i, "DESC").toString());
					ServiceExecuter.execute(spProcessOneItem);
					outBag.remove("DIBS_AS_TABLE", nOutBagCounter);
					nOutBagCounter--;
				} // if
				nOutBagCounter++;
			} // for

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarasi ile AS kaydiniz sisteme eklenmistir.");

		} // end of try
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}// getBalance

}// class AS30AU
