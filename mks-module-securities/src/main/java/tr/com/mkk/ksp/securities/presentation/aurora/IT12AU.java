/*
 * Created on 11.May.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OWNER_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OWNER_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_TABLOSU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USUFRUCT_CONTENT;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.UsufructConstants;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;

/**
 * İntifa iptal ekran sınıfı
 */
public class IT12AU extends AuroraScreenUI {

	/**
	 * İntifa iptalle ilgili erişim yetki kontrollerini yapan ve ilgili iptal servisini çağıran metod
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IT12_DELETE_USUFRUCT)
	public static CSBag deleteUsufruct(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		boolean recordSelected = false;

		validate(inBag);

		SP spMessageRegister = null;
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.INTIFA, UsufructConstants.PURPOSE_DELETE_USUFRUCT);
		}
		catch (Exception e1) {
			ExceptionHandler.throwCSException(e1);
		}

		// mesajın ms10 a gönderilmesi
		SP spin = new SP();

		// mesajın kaydından dönen bilgilerin kaydedilmesi
		spin.putAll(spMessageRegister);

		SP investorsSp = new SP();
		for (int k = 0; k < inBag.getSize(PARAM_KEY_SICIL_TABLOSU); ++k) {
			investorsSp.put(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_NAME   , inBag.get(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_NAME).toString());
			investorsSp.put(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_SURNAME, inBag.get(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_SURNAME).toString());
			investorsSp.put(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_TITLE  , inBag.get(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_TITLE).toString());
			investorsSp.put(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_REG_NO , inBag.get(PARAM_KEY_SICIL_TABLOSU, k, PARAM_KEY_REG_NO).toString());
		}

		StringBuilder errorMsgBuilder = new StringBuilder();
		int j = 0;
		boolean islem = false;
		for (int i = 0; i < inBag.getSize(PARAM_KEY_BALANCES); ++i) {

			try {

				if (UsufructUtil.isAmountEqualsZero(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString()))
					continue;

				if ((inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString().length() == 0) || (inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().length() == 0)) {
					errorMsgBuilder.append(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ISIN).toString() + " " + inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_MIC).toString() + " "
							+ inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADD_DEF_CODE).toString()
							+ " isin mic ek tanımlı kaydın adet ve/veya intifa bilgisi girilmelidir" + "\n");
					
					continue;
				}

				islem = true;

				if (inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_SEC).toString().equals("1")) {
					recordSelected = true;
					spin.put(PARAM_KEY_OWNER_ACC_ID, inBag.get(PARAM_KEY_OWNER_ACC_ID).toString());
					spin.put(PARAM_KEY_OWNER_MBR_ID, inBag.get(PARAM_KEY_OWNER_MBR_ID).toString());
					spin.put(PARAM_KEY_SICIL_TABLOSU, investorsSp);
					spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_MIC).toString());
					spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ISIN).toString());
					spin.put(PARAM_KEY_ADD_DEF_CODE, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADD_DEF_CODE).toString());
					spin.put(PARAM_KEY_ADET, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString());
					spin.put(PARAM_KEY_USUFRUCT_CONTENT, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString());
					spin.put(PARAM_KEY_SUB_ACCOUNT, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_SUB_ACCOUNT).toString());
					spin.put(PARAM_KEY_ORDER_INDEX, j);
					spin.setServiceName(MksServiceEnum.USUFRUCT_CANCEL_USUFRUCT);
					ServiceExecuter.execute(spin);
					++j;
				}

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, String.valueOf(j), true);
			}
			catch (Exception e) {
				handleException(e);
			}
		}

		if (!recordSelected) {
			createScreenMessage(outBag, "Silme işlevi için en az bir veri seçilmelidir.");
		}
		else if (islem) {
			if (errorMsgBuilder.length() == 0)
				createSuccessScreenMessage(outBag);
			else
				createScreenMessage(outBag, errorMsgBuilder.toString());
		}

		return outBag;
	}

	/**
	 * İntifa iptal ile ilgili ekrandan gelen değerlerin kontrollerinin yapıldığı metod
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validate(CSBag inBag) throws CSException {

		if (inBag.get(PARAM_KEY_OWNER_MBR_ID).toString().equals("")) {
			ExceptionHandler.throwCSException("Malik hesabın ait olduğu üye kodu bilgisi doldurulmalıdır.");
		}
		else if (inBag.get(PARAM_KEY_OWNER_ACC_ID).toString().equals("")) {
			ExceptionHandler.throwCSException("Malik hesap numarası doldurulmalıdır.");
		}
		else if (!inBag.existsBagKey(PARAM_KEY_SICIL_TABLOSU)) {
			ExceptionHandler.throwCSException("İntifa Hak Sahibine ait sicil bilgileri boş olmamalıdır.");
		}
		else if (!inBag.existsBagKey(PARAM_KEY_BALANCES)) {
			ExceptionHandler.throwCSException("İntifa verilen kiymet bilgileri boş olamaz");
		}

		boolean kayitVar = false;

		for (int i = 0; !kayitVar && i < inBag.getSize(PARAM_KEY_BALANCES); ++i) {
			if (!UsufructUtil.isAmountEqualsZero(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString()))
				kayitVar = true;
		}
		
		if (!kayitVar)
			ExceptionHandler.throwCSException("Kıymet Adedi Bilgisi Girilmelidir!");
		
		String subAccount = inBag.get(PARAM_KEY_ALT_HESAP).toString();

		for (int i = 0; (i < inBag.getSize(PARAM_KEY_BALANCES)); ++i) {
		
			BigDecimal adet   = new BigDecimal(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString());
			BigDecimal amount = new BigDecimal(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_BALANCE).toString());
			
			if(adet.compareTo(amount) > 0)
				ExceptionHandler.throwCSException("İntifa iptal edilecek adet bakiyeden büyük olamaz.");
			
			if(adet.compareTo(BigDecimal.ZERO) > 0  && subAccount.equals(KSPConstants.HACZ) && !inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.OY_HAKKI))
				ExceptionHandler.throwCSException("Haciz alt hesabı için sadece oy hakkı talebinde bulunulabilir.");
			
			if (!UsufructUtil.isAmountEqualsZero(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString())) {
				if (inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString().equals("") || UsufructUtil.isAmountEqualsZero(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString()))
					ExceptionHandler.throwCSException("Seçilmiş olan kıymet bilgilerinden intifa verilmesi gereken miktar bilgisi boş veya sıfır olamaz");

				if (inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals("")
						|| !(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.HEPSI)
								|| inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.TEMETTU_HAKKI)
								|| inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.OY_HAKKI)))
					ExceptionHandler.throwCSException("İntifa iptal  edilecek kıymete ilişkin İntifa Hakkı kapsamı seçili olmalıdır");

			}
		}
	}
}