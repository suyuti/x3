package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;

/**
 * Yatırım fonları işlemleri kapsamında yer alan "Yatırım Fonu Satılabilir Pay Artırım/Azaltım" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author buner
 * @version v1.0 29.09.2004, v1.1 27.10.2004
 */
public class YF22AU extends AuroraScreenUI {

	/**
	 * İhraçcının kendi satılabilir yatırım fonlarının pay artırımı için gerekli olan metot.
	 * 
	 * @param inBag Pay artırım bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Pay artırım işleminin gerçekleşme durum mesaj bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.YF22#processOrder_SHARE_INCREASE(SP) Pay artırım işlemi için gerekli kontrollerin yapıldığı ve artırım işleminin yapıldığı metot(servis ismi :
	 *      YF_INCREASE_SHARE)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION). MKK_YF22_SHARE_AMOUNT_CHANGE_ENTRY
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF22_SHARE_AMOUNT_CHANGE_ENTRY)
 public static CSBag processShareAmountChangeEntry(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();

		validator_SHARE_DEC_OR_INC(inBag);

		// Gelen işlem için hangi purpose istenmiş
		// Mesaj kayıt işlemi..
		SP spout = createMessage(inBag, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_SHARE_AMOUNT_CHANGE_ENTRY);
		SP spin = new SP();
		try {
			spin.putAll(spout);
			try {
				spin.put(MutualFundConstants.LBL_ORDER_INDEX, 1);
				spin.put(MutualFundConstants.LBL_ORDER_NO, 1);
				spin.put(MutualFundConstants.LBL_TARIH, inBag.get(MutualFundConstants.LBL_TARIH).toString());
				spin.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC).toString());
				spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN).toString());
				spin.put(MutualFundConstants.LBL_EKTANIM, inBag.get(MutualFundConstants.LBL_EKTANIM).toString());
				spin.put(MutualFundConstants.LBL_ADET, inBag.get(MutualFundConstants.LBL_ADET).toString());
				spin.put("ARTAZALNEDENI", inBag.get("ARTAZALNEDENI").toString());
				spin.put("ACIKLAMA", inBag.get("ACIKLAMA").toString());
				spin.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
				spin.put("IHRC_MEMBER", inBag.get("IHRC_MEMBER").toString());
				if (inBag.existsBagKey(MutualFundConstants.LBL_SAT_PAY))
					spin.put(MutualFundConstants.LBL_SAT_PAY, inBag.get(MutualFundConstants.LBL_SAT_PAY).toString());
				spin.put("ISLEM_TURU", inBag.get("ISLEM_TURU").toString());

				spin.setServiceName(MksServiceEnum.YF_SHARE_AMOUNT_CHANGE_ENTRY);
				ServiceExecuter.execute(spin);
				orderResult.put(MutualFundConstants.LBL_LIST, 1, MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
				orderResult.put(MutualFundConstants.LBL_LIST, 1, MutualFundConstants.LBL_MESSAGE_ID, spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
				orderResult.put(MutualFundConstants.LBL_LIST, 1, MutualFundConstants.LBL_ORDER_NO, 1);
			}
			catch (KSPException e) {
				orderResult.put(MutualFundConstants.LBL_LIST, 1, MutualFundConstants.LBL_ERROR_CODE, e.getCode());
				orderResult.put(MutualFundConstants.LBL_LIST, 1, MutualFundConstants.LBL_MESSAGE_ID, spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
				orderResult.put(MutualFundConstants.LBL_LIST, 1, MutualFundConstants.LBL_ORDER_NO, 1);
				spout.putAll(spin);
				spout.put(MutualFundConstants.LBL_ORDER_INDEX, 1);
				spout.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				spout.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
				spout.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
				ServiceExecuter.execute(spout);

				throw e;
			}

			StringBuilder msg = new StringBuilder();
			msg.append(" Mesajınız " + spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir.\n");
			for (int j = 1; j < orderResult.getSize(MutualFundConstants.LBL_LIST); j++) {
				msg.append(j + ". emrin sonucu:  " + orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_MESSAGE_ID) + "   "
						+ orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ORDER_NO) + "   "
						+ orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ERROR_CODE) + "   "
						+ ((!orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ERROR_CODE).toString().equals(ErrorConstants._0000_errorCode))
								? spout.getAsString(MutualFundConstants.LBL_ERROR_DETAILS) : "Mesajınız sisteme iletilmiştir.")
						+ "\n");
			}
			createScreenMessage(outBag, msg.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * İhraçcının artırım işleminde seçtiği yatırım fonuna ve seçilen ek tanıma ait "İhraçcı Satılabilir Paylar Hesabı"nın "Serbest Alt Hesabı"nda bulunan mevcut bakiyeyi çeken metot.
	 * 
	 * @param inBag Pay artırım bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Pay artırımının yapıldığı kıymet ile ilgili sermaye tavanı, satılabilir pay adedi, dolaşımdaki pay adedi, çıkartılmış pay adedi bilgilerini içeren
	 *         {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Ekrandan girilen kıymet bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Ekrandan girilen ek tanım bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) Ekrandan girilen ISIN bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Ekranı kullanmakta olan üyenin bilgilerini sistemden çeken metot(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getMbrAccByClass(SP) Üyenin İhraçcı Satılabilir Paylar Hesabı'nın hesap objid'sini çeken metot(servis ismi :
	 *      ACCOUNT_GET_MBRACC_BY_CLASS)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromCode(SP) Serbest Alt Hesabı'n objid'sini çeken metot(servis ismi : GET_SUBACCOUNT_FROM_CODE)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP) Üyenin ilgili hesabının ilgili althesabındaki, ilgili kıymete ve ektanıma bağlı olarak bakiyesini çeken
	 *      metot(servis ismi : INSTRUCTION_GET_ACCOUNT_BALANCES).
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF22_LOAD_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF22_LOAD_BALANCE)
 public static CSBag loadBalance(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		SP tempSp = new SP();
		try {

			String isinMicOid = MutualFundUtil.getSecurityByIsinMic(inBag.get(MutualFundConstants.LBL_ISIN).toString(), inBag.get(MutualFundConstants.LBL_MIC).toString())
					.getAsString(MutualFundConstants.LBL_ISIN_MIC_OID);
			String addDefCodeOid = MutualFundUtil.getSecAddDefById(inBag.get(MutualFundConstants.LBL_EKTANIM).toString()).getAsString(MutualFundConstants.LBL_ADD_DEF_OID);
			String exportMember = MutualFundUtil.getSecIsin(inBag.get(MutualFundConstants.LBL_ISIN).toString()).getAsString(MutualFundConstants.LBL_MBR_ID_OID).toString();
			String exportMbrId = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);
			String accOid = MutualFundUtil.getAccountByClass(exportMbrId, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString(MutualFundConstants.LBL_ACC_OID);
			String subAccOid = MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);

			SP isinSP = MutualFundUtil.getSecIsin(inBag.get(MutualFundConstants.LBL_ISIN).toString());
			outBag.put(MutualFundConstants.LBL_SERMAYETAV, isinSP.getAsString(MutualFundConstants.LBL_CAPITAL));
			outBag.put("SEMSIYEFON_LIMITI", MutualFundConstants.VAL_STR_0);
			BigDecimal sermayeTavan = new BigDecimal(isinSP.getAsString(MutualFundConstants.LBL_CAPITAL_CEILING))
			        .divide(new BigDecimal(isinSP.getAsString(MutualFundConstants.LBL_REG_VALUE)), BigDecimal.ROUND_UP);
			outBag.put("SERMAYETAVANI", sermayeTavan.toString());
			BigDecimal cikarilmisPay = null;

			try {
				BigDecimal balance2 = getPoolBalance(inBag.get(MutualFundConstants.LBL_ISIN).toString(), exportMember, isinMicOid);
				outBag.put(MutualFundConstants.LBL_SATILABILIR_PAY_ADET, ((balance2.toString().equals(MutualFundConstants.BLANK) || balance2.toString().equals(MutualFundConstants.VAL_STR_0))
						? MutualFundConstants.VAL_STR_3DGT_0 : balance2.toString()));
				cikarilmisPay = new BigDecimal(isinSP.getAsString(MutualFundConstants.LBL_CAPITAL))
						.divide(new BigDecimal(isinSP.getAsString(MutualFundConstants.LBL_REG_VALUE)), BigDecimal.ROUND_UP);

				outBag.put(MutualFundConstants.LBL_DOLASIMDAKI_PAY_ADET, cikarilmisPay.subtract(balance2).toString());
			}
			catch (Exception e1) {
				outBag.put(MutualFundConstants.LBL_SATILABILIR_PAY_ADET, MutualFundConstants.VAL_STR_0);
				outBag.put(MutualFundConstants.LBL_DOLASIMDAKI_PAY_ADET, MutualFundConstants.VAL_STR_0);
			}
			outBag.put(MutualFundConstants.LBL_CIKARTILMISPAYADET, cikarilmisPay == null ? "0" : cikarilmisPay.toString());
			outBag.put("MBR_ID", MutualFundUtil.getMemberByOid(isinSP.getAsString("MBR_ID_OID")).getAsString("MBR_ID"));
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put(MutualFundConstants.LBL_ISINMIC_OID, isinMicOid);
			tempSp.put(MutualFundConstants.LBL_ADD_DEF_CODE_OID, addDefCodeOid);
			tempSp.put(MutualFundConstants.LBL_ACCOUNT_OID, accOid);
			tempSp.put(MutualFundConstants.LBL_SUBACCOUNT_OID, subAccOid);
			tempSp.put("GET_ALL_BALANCES", "");
			tempSp = ServiceExecuter.execute(tempSp);
			BigDecimal balance = new BigDecimal(MutualFundConstants.VAL_STR_0);

			if (Integer.parseInt(tempSp.getAsString("BALANCE_COUNT")) > 0) {
				if (((new BigDecimal(tempSp.getAsString("BALANCE", 0, MutualFundConstants.LBL_BALANCE))).compareTo(new BigDecimal(0)) > 0)) {
					balance = new BigDecimal(tempSp.get(MutualFundConstants.LBL_BALANCE, 0, MutualFundConstants.LBL_BALANCE).toString());
				}
				else {
					balance = new BigDecimal(MutualFundConstants.VAL_STR_0);
				}
			}

			outBag.put(MutualFundConstants.LBL_SATPAY, MutualFundConstants.VAL_STR_0 + balance.toString());
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}

	// YF22_LOAD_ADD_DEF_CODES
	@AuroraService(serviceName = AuroraServiceEnum.YF22_LOAD_ADD_DEF_CODES, messagePurpose = AuroraPurposeEnum.PURPOSE_YF22_LOAD_ADD_DEF_CODES)
 public static CSBag loadAddDefCodeCombo(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		try {
			String addDefCodeStr = CacheUtil.getGeneralParamByKeyCode("YF22_ADD_DEF_CODES", "A").getKeyValue();
			String[] list = addDefCodeStr.split(",");
			for (int i = 0; i < list.length; i++) {
				outBag.put("ADD_DEF_LIST", i, 0, list[i]);
				outBag.put("ADD_DEF_LIST", i, 1, list[i]);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static String splitText(String text) throws KSPException {

		String concat = "";
		try {
			String[] fields = text.split(",");
			if (fields.length > 10)
				throw new KSPException(ErrorConstants.MV45_errorCode, "10 Adetten Fazla Değer Girilemez.");
			StringBuffer buf = new StringBuffer();
			for (int m = 0; m < fields.length; m++) {
				buf.append("'" + fields[m] + "',");
			}
			concat = buf.toString();
			concat = concat.substring(0, concat.length() - 1);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return concat;
	}

	/**
	 * İhraçcının artırım/azaltım işleminde referans bilgi olması amacı ile ihraçcının o an için sistemde mevcut olan bütün satılabilir pay adedini, dolaşımdaki pay adedini, çıkartılmış pay adedini ve
	 * fon tutarını ekrana getiren metot
	 * 
	 * @param isin ISIN bilgisi.
	 * @param memberOid Üye objid bilgisi.
	 * @param isinMicOid Kıymet objid bilgisi.
	 * @return issuerMemberAccountBalance Kıymetin ihraçcısının hesap bakiyesi bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getMbrAccByClass(SP) Üyenin İhraçcı Satılabilir Paylar Hesabı'nın hesap objid'sini çeken metot(servis ismi :
	 *      ACCOUNT_GET_MBRACC_BY_CLASS)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP) Üyenin ilgili hesabının ilgili althesabındaki, ilgili kıymete ve ektanıma bağlı olarak bakiyesini çeken
	 *      metot(servis ismi : INSTRUCTION_GET_ACCOUNT_BALANCES).
	 */
	public static BigDecimal getPoolBalance(String isin, String memberOid, String isinMicOid) throws CSException {

		BigDecimal issuerMemberAccountBalance = new BigDecimal(0);
		try {
			SP issuerMemberAccountSP = new SP();
			issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberAccountSP.put(MutualFundConstants.LBL_MEMBER_OID, memberOid);
			issuerMemberAccountSP.put(MutualFundConstants.LBL_ACC_CLASS, KSPConstants.IHRACCI_STLBLR_PYLR_HSB);
			SP issuerMemberAccountSPOut = ServiceExecuter.execute(issuerMemberAccountSP);
			if (issuerMemberAccountSPOut.isEmpty()) {
				ExceptionHandler.throwCSException(MutualFundConstants.IHRACCI_SATILABILIR_PAYLAR_HAVUZ_HESABI_BULUNAMADI);
			}
			issuerMemberAccountSP.putAll(issuerMemberAccountSPOut);
			SP issuerMemberBalanceSP = new SP();
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put(MutualFundConstants.LBL_ACCOUNT_OID, issuerMemberAccountSP.getAsString(MutualFundConstants.LBL_ACC_OID));
			issuerMemberBalanceSP.put("GET_ALL_BALANCES", "");
			SP issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
				ExceptionHandler.throwCSException(MutualFundConstants.IHRACCI_UYE_HAVUZ_HESABINDA_BAKIYE_BULUNAMADI);
			}
			issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);
			for (int j = 0; j < issuerMemberBalanceSP.getSize(MutualFundConstants.LBL_BALANCE); j++) {
				if (issuerMemberBalanceSP.getAsString(MutualFundConstants.LBL_BALANCE, j, MutualFundConstants.LBL_ISIN_MIC_OID).equals(isinMicOid)) {
					issuerMemberAccountBalance = issuerMemberAccountBalance
							.add(new BigDecimal(issuerMemberBalanceSP.getAsString(MutualFundConstants.LBL_BALANCE, j, MutualFundConstants.LBL_BALANCE)));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return issuerMemberAccountBalance;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Yatırım Fonu Satılabilir Pay Azaltım bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Yatırım Fonu Satılabilir Pay Azaltım bilgilerini
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_SHARE_DEC_OR_INC(CSBag inBag) throws CSException {
		if (inBag.get(MutualFundConstants.LBL_TARIH) == null
				|| inBag.get(MutualFundConstants.LBL_TARIH).toString().trim().equals(MutualFundConstants.BLANK)) {
			ExceptionHandler.throwCSException(MutualFundConstants.TARIH_DOLU_OLMALI);
		}
		if (inBag.get(MutualFundConstants.LBL_MIC) == null
				|| inBag.get(MutualFundConstants.LBL_MIC).toString().trim().equals(MutualFundConstants.BLANK)) {
			ExceptionHandler.throwCSException(MutualFundConstants.MIC_DOLU_OLMALI);
		}
		if (inBag.get(MutualFundConstants.LBL_ISIN) == null
				|| inBag.get(MutualFundConstants.LBL_ISIN).toString().trim().equals(MutualFundConstants.BLANK)) {
			ExceptionHandler.throwCSException(MutualFundConstants.ISIN_DOLU_OLMALI);
		}
		if (inBag.get(MutualFundConstants.LBL_EKTANIM) == null
				|| inBag.get(MutualFundConstants.LBL_EKTANIM).toString().trim().equals(MutualFundConstants.BLANK)) {
			ExceptionHandler.throwCSException(MutualFundConstants.EKTANIM_DOLU_OLMALI);
		}
		if (inBag.get(MutualFundConstants.LBL_ADET) == null
				|| inBag.get(MutualFundConstants.LBL_ADET).toString().trim().equals(MutualFundConstants.BLANK)) {
			ExceptionHandler.throwCSException(MutualFundConstants.ADET_DOLU_OLMALI);
		}
	}

}
