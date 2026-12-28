/*
 * Created on 11.May.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_JOINT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTORS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OWNER_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OWNER_ACC_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_TABLOSU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USUFRUCT_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USUFRUCT_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USUFRUCT_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADESI;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructConstants;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;
import tr.com.mkk.ksp.securities.orm.Usufruct;

/**
 * İntifa giriş ekranı ile ilgili metodların bulunduğu ausınıfı
 */
public class IT10AU extends AuroraScreenUI {

	/**
	 * ekrandan gelen bilgilere göre ilgili intifa bilgileri set edilir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IT10_SET_USUFRCUT_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IT10_SET_USUFRCUT_VALUES)
	public static CSBag setUsufructValues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String addDefCode = inBag.get(PARAM_KEY_ADD_DEF_CODE).toString();
			
			if (addDefCode.length() > 4) {
				String refNo = addDefCode.substring(4, addDefCode.length());
				String usufructContent = addDefCode.substring(2, 3);

				if (usufructContent.equals(UsufructConstants.OY_HAKKI) || usufructContent.equals(UsufructConstants.TEMETTU_HAKKI)) {
					List<Usufruct> usufructList = UsufructUtil.getUsufructsByRefNoContent(refNo, usufructContent);
					for (int i = 0; i < usufructList.size(); ++i)
						implementAccinfo(outBag, usufructList, i, 0);

				}
				else if (usufructContent.equals(UsufructConstants.HEPSI)) {
					int index = 0;

					List<Usufruct> usufructList = UsufructUtil.getUsufructsByRefNoContent(refNo, UsufructConstants.HEPSI);
					if (!usufructList.isEmpty()) {
						for (int i = 0; i < usufructList.size(); ++i) {
							implementAccinfo(outBag, usufructList, i, index);
							index += usufructList.size();
						}

						if (index > 1)
							ExceptionHandler.throwCSException("Hepsi intifa tipinde birden fazla kayıt olamaz");
					}
					else {
						usufructList = UsufructUtil.getUsufructsByRefNoContent(refNo, UsufructConstants.OY_HAKKI);
						if (!usufructList.isEmpty()) {
							if (usufructList.size() > 1)
								ExceptionHandler.throwCSException("Birden fazla OY HAKKI olamaz");

							SP invSp = UsufructUtil.getInvestorByAccOid(((Usufruct) usufructList.get(0)).getUsufructAccNoOid());
							
							for (int i = 0; i < usufructList.size(); ++i) {
								implementAccinfo(outBag, usufructList, i, index);
								index += invSp.getSize(PARAM_KEY_LIST);
							}
						}

						usufructList = UsufructUtil.getUsufructsByRefNoContent(refNo, UsufructConstants.TEMETTU_HAKKI);
						if (!usufructList.isEmpty()) {
							if (usufructList.size() > 1)
								ExceptionHandler.throwCSException("Birden fazla TEMETTÜ HAKKI olamaz");

							SP invSp = UsufructUtil.getInvestorByAccOid(((Usufruct) usufructList.get(0)).getUsufructAccNoOid());
							
							for (int i = 0; i < usufructList.size(); ++i) {
								implementAccinfo(outBag, usufructList, i, index);
								index += invSp.getSize(PARAM_KEY_LIST);
							}
						}
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * 
	 * @param outBag
	 * @param usufructList
	 * @param i
	 * @param index
	 * @throws KSPException
	 */
	private static void implementAccinfo(CSBag outBag, List<Usufruct> usufructList, int i, int index) throws KSPException {
		Usufruct usufruct = usufructList.get(i);

		SP accSp = new SP();
		accSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accSp.put(PARAM_KEY_OID, usufruct.getUsufructAccNoOid());
		accSp = ServiceExecuter.execute(accSp);

		SP invSp = UsufructUtil.getInvestorByAccOid(usufruct.getUsufructAccNoOid());

		for (int j = 0; j < invSp.getSize(PARAM_KEY_LIST); ++j) {
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_NAME, invSp.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_FIRST_NAME));
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_SURNAME, invSp.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_LAST_NAME));
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_TITLE, invSp.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TITLE));
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_REG_NO, invSp.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_REG_NO));
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_USUFRUCT_MBR_ID, accSp.getAsString(PARAM_KEY_MEMBER_ID));
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_USUFRUCT_ACC_ID, accSp.getAsString(PARAM_KEY_ACC_NO));
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_USUFRUCT_CONTENT, usufruct.getUsufructContent());
			outBag.put(PARAM_KEY_REG_NO_TABLE, index + i + j, PARAM_KEY_DUE_DATE, usufruct.getDueDate());
		}
	}

	/**
	 * 
	 * Accid ye göre Investor bilgileri getirilir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IT10_GET_INVESTOR_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IT10_GET_INVESTOR_VALUES)
	public static CSBag getInvestorValues(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String usufructAccId = inBag.get(PARAM_KEY_USUFRUCT_ACC_ID).toString();
		String usufructMbrId = inBag.get(PARAM_KEY_USUFRUCT_MBR_ID).toString();

		try {
			if (usufructMbrId.equals(""))
				ExceptionHandler.throwCSException("Üye Kodu Boş Olamaz!!!");

			// ilgili yatırımcılar kayıtlardan çekilir ve ekrandaki taboya yazılır
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			invSp.put(PARAM_KEY_MEMBER_ID, usufructMbrId);
			invSp.put(PARAM_KEY_ACC_NO, usufructAccId);
			invSp = ServiceExecuter.execute(invSp);

			for (int i = 0; i < invSp.getSize(PARAM_KEY_LIST); ++i) {
				outBag.put(PARAM_KEY_INVESTORS, i, PARAM_KEY_NAME   , invSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME));
				outBag.put(PARAM_KEY_INVESTORS, i, PARAM_KEY_SURNAME, invSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_LAST_NAME));
				outBag.put(PARAM_KEY_INVESTORS, i, PARAM_KEY_TITLE  , invSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_TITLE));
				outBag.put(PARAM_KEY_INVESTORS, i, PARAM_KEY_REG_NO , invSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REG_NO));
			}
		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Bakiye bilgileri getirilir, giriş ve iptal mi ? kontrolü yapılır iptal ekranı ise sadece intifa eklenmiş bakiyeler getirilir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IT10_GET_BALANCE_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IT10_GET_BALANCE_VALUES)
	public static CSBag getBalanceValues(CSBag inBag) throws CSException {
		SP balanceIn   = new SP();
		SP balanceOut  = null;
		SP accJointIn  = new SP();
		SP accJointOut = null;

		CSBag outBag = new CSBag();

		// ilgili bakiyeleri çekmek için gerekeli datalar ekrandan alınıyor
		String ownerAccId = inBag.get(PARAM_KEY_OWNER_ACC_ID).toString();
		String subAccId   = inBag.get(PARAM_KEY_SUB_ACC_ID).toString();
		String mbrId      = inBag.get(PARAM_KEY_MBR_ID).toString();
		String purpose    = inBag.get(PARAM_KEY_PURPOSE).toString();

		try {
			if (mbrId.equals(""))
				ExceptionHandler.throwCSException("Üye Kodu Boş Olamaz!!!");

			accJointIn.put(PARAM_KEY_MEMBER_ID, mbrId);
			accJointIn.put(PARAM_KEY_ACC_NO, ownerAccId);
			accJointIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);

			accJointOut = ServiceExecuter.execute(accJointIn);

			String accjoint = accJointOut.getAsString(PARAM_KEY_ACC_JOINT);
			if (accjoint.equals("J"))
				outBag.put(PARAM_KEY_ACC_JOINT, "1");
			else
				outBag.put(PARAM_KEY_ACC_JOINT, "0");
			
			if (purpose.equals("New")) {
				balanceIn.put(PARAM_KEY_MEMBER_CODE, mbrId);
				balanceIn.put(PARAM_KEY_ACCOUNT_ID, ownerAccId);
				balanceIn.put(PARAM_KEY_SUBACCOUNT_ID, subAccId);
				balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE);
			}
			else if (purpose.equals("Cancel")) {
				balanceIn.put(PARAM_KEY_MEMBER_CODE, mbrId);
				balanceIn.put(PARAM_KEY_ACCOUNT_ID, ownerAccId);
				balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE_SUB);
			}

			balanceOut = ServiceExecuter.execute(balanceIn);

			String degerVar = "N";

			int index = 0;
			for (int i = 0; i < balanceOut.getSize(PARAM_KEY_BALANCE); i++) {
				if (new BigDecimal(balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE)).compareTo(new BigDecimal("0")) > 0) {
					if (purpose.equals("Cancel") && (balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE).length() > 2)) {
						String subAccount = balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_SUB_ACCOUNT);
						if (subAccount.equals(KSPConstants.SERBEST) || subAccount.equals(KSPConstants.HACZ)) {
							if (balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE).substring(2, 3).equals("O") ||
									balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE).substring(2, 3).equals("T") ||
									balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE).substring(2, 3).equals("H")) {
								outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_MIC, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_MIC));
								outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_ISIN, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN));
								outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_ADD_DEF_CODE, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE));
								outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_SUB_ACCOUNT, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_SUB_ACCOUNT));
								outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_BALANCE, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE));
								index++;
								degerVar = "Y";
							}
						}
					}
					else if (purpose.equals("New")) {
						String secClassCode = SecuritiesUtil.getSecClass(new SP()
								.put(PARAM_KEY_ISIN, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN)))
								.getAsString(PARAM_KEY_SEC_CLASS_CODE);
						
						if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) && !secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
							outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_MIC, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_MIC));
							outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_ISIN, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN));
							outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_ADD_DEF_CODE, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE));
							outBag.put(PARAM_KEY_BALANCES, index, PARAM_KEY_BALANCE, balanceOut.getAsString(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE));
							index++;
							degerVar = "Y";
						}
					}
				}
			}
			
			if (degerVar.equals("N") && (purpose.equals("New")))
				ExceptionHandler.throwCSException("Seçilen Hesap ve Alt hesap için bakiye bilgisi bulunamadı...");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekrandan gelen değerler ile ilgili kontroller yapılır
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validate(CSBag inBag) throws CSException {

		try {
			if (inBag.get(PARAM_KEY_OWNER_ACC_MBR).toString().equals("")) {
				ExceptionHandler.throwCSException("Malik hesabın ait olduğu üye kodu bilgisi doldurulmalıdır.");
			}
			else if (inBag.get(PARAM_KEY_OWNER_ACC_ID).toString().equals("")) {
				ExceptionHandler.throwCSException("Malik hesap numarası doldurulmalıdır.");
			}
			else if (inBag.get(PARAM_KEY_USUFRUCT_MBR_ID).toString().equals("")) {
				ExceptionHandler.throwCSException("İntifa Hak Sahibi Üye Kodu doldurulmalıdır.");
			}
			else if (inBag.get(PARAM_KEY_USUFRUCT_ACC_ID).toString().equals("")) {
				ExceptionHandler.throwCSException("İntifa Hak Sahibi Hesap Numarası doldurulmalıdır.");
			}
			else if (!inBag.existsBagKey(PARAM_KEY_SICIL_TABLOSU)) {
				ExceptionHandler.throwCSException(
						"İntifa Hak Sahibine ait sicil bilgileri boş olmamalıdır. Sözkonusu bilgileri tamamlamak için İntifa Hak Sahibi Hesap Numarası bilgisi girildikten sonra ENTER tuşuna basılması gerekmektedir.");
			}
			else if (!inBag.existsBagKey(PARAM_KEY_BALANCES)) {
				ExceptionHandler.throwCSException("İntifa verilen kiymet bilgileri boş olamaz");
			}
			
			if (inBag.get("MKK_UYE_KODU").toString().equals(""))
				ExceptionHandler.throwCSException("Üye Kodu boş olamaz");

			boolean kayitVar = false;

			for (int i = 0; !kayitVar && i < inBag.getSize(PARAM_KEY_BALANCES); ++i) {
				if (!UsufructUtil.isAmountEqualsZero(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString()))
					kayitVar = true;
			}
				
			if (!kayitVar)
				ExceptionHandler.throwCSException("İntifa verilecek adet alanı seçili olmalıdır.");
			
			String subAccount = inBag.get(PARAM_KEY_ALT_HESAP).toString();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_BALANCES); ++i) {
				
				BigDecimal adet   = new BigDecimal(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString());
				BigDecimal amount = new BigDecimal(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_BALANCE).toString());
				
				if(adet.compareTo(amount) > 0)
					ExceptionHandler.throwCSException("İntifa verilecek adet bakiyeden büyük olamaz.");
				
				if(adet.compareTo(BigDecimal.ZERO) > 0  && subAccount.equals(KSPConstants.HACZ) && !inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.OY_HAKKI))
					ExceptionHandler.throwCSException("Haciz alt hesabı için sadece oy hakkı talebinde bulunulabilir.");
				
				if (!UsufructUtil.isAmountEqualsZero(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString())) {
					if (inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals("")
							|| !(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.HEPSI)
									|| inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.TEMETTU_HAKKI)
									|| inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString().equals(UsufructConstants.OY_HAKKI)))
						ExceptionHandler.throwCSException("İntifa tesis edilecek kıymete ilişkin İntifa Hakkı kapsamı seçili olmalıdır");
					
					if (StringUtils.isNotEmpty(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_DUE_DATE).toString())
					        && !MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_DUE_DATE).toString()), new MKKDateTime(true)))
						ExceptionHandler.throwCSException("Seçilmiş olan kıymet bilgilerinden intifa vadesi güncel tarihten büyük olmalıdır");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	/**
	 * İntifa eklemede erişim kontrolllerini yapan ve intifa ekleme servisini çağıracak olan metod Yeni bir intifa tanımı yapılmak istendiğinde
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IT10_NEW_USUFRUCT)
	public static CSBag newUsufruct(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			// Mesaj kayıt işlemi..
			SP spMessageRegister = createMessage(inBag, KSPConstants.INTIFA, UsufructConstants.PURPOSE_NEW_USUFRUCT);

			validate(inBag);
			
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

			String errorMsg = "";
			int j = 0;
			boolean islem = false;
			String subAccount = inBag.get(PARAM_KEY_ALT_HESAP).toString();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_BALANCES); ++i) {
				if (!UsufructUtil.isAmountEqualsZero(inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString())) {
					islem = true;
					try {
						spin.setServiceName(MksServiceEnum.USUFRUCT_NEW_USUFRUCT);
						spin.put(PARAM_KEY_OWNER_ACC_ID, inBag.get(PARAM_KEY_OWNER_ACC_ID).toString());
						spin.put(PARAM_KEY_OWNER_ACC_MBR, inBag.get(PARAM_KEY_OWNER_ACC_MBR).toString());
						spin.put(PARAM_KEY_USUFRUCT_MBR_ID, inBag.get(PARAM_KEY_USUFRUCT_MBR_ID).toString());
						spin.put(PARAM_KEY_USUFRUCT_ACC_ID, inBag.get(PARAM_KEY_USUFRUCT_ACC_ID).toString());
						spin.put(PARAM_KEY_VADESI, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_DUE_DATE).toString());
						spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_MIC).toString());
						spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ISIN).toString());
						spin.put(PARAM_KEY_ADD_DEF_CODE, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADD_DEF_CODE).toString());
						spin.put(PARAM_KEY_ADET, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_ADET).toString());
						spin.put(PARAM_KEY_USUFRUCT_CONTENT, inBag.get(PARAM_KEY_BALANCES, i, PARAM_KEY_USUFRUCT_CONTENT).toString());
						spin.put(PARAM_KEY_ALT_HESAP, subAccount);
						spin.putAll(investorsSp);
						spin.put(PARAM_KEY_ORDER_INDEX, j);

						ServiceExecuter.execute(spin);

						makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, String.valueOf(j), true);
					}
					catch (Exception e) {
						handleException(e);
					}
					
					++j;
				}
			}

			if (islem) {
				if (errorMsg.length() == 0)
					createSuccessScreenMessage(outBag);
				else
					createScreenMessage(outBag, errorMsg);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}