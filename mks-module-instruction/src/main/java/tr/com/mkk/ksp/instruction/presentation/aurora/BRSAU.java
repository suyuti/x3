package tr.com.mkk.ksp.instruction.presentation.aurora;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Instruction;

/**
 * Raporlar menüsünde yer alan "Bakiye Sorgulama Ekranı" için gerekli verileri ekrana getiren class.
 * 
 * @author ocilingir
 * @version v1.0 28.09.2004
 */
public class BRSAU extends AuroraScreenUI {

	/**
	 * Ekrandan girilen zorunlu "Kurum Kodu", "Hesap No", "Alt Hesap No" bilgilerine uygun bakiyeleri ekrana yansıtan metot.
	 * 
	 * @param inBag Ekrandan girilen zorunlu "Kurum Kodu", "Hesap No", "Alt Hesap No" bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Ekrandan girilen zorunlu "Kurum Kodu", "Hesap No", "Alt Hesap No" bilgilerine uygun bakiye bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki
	 *         paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Kıymet ile ilgili işlemler için kullanılan class'ın, kıymet kontrolünü yapan ilgili metodu(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Üye ile ilgili işlemler için kullanılan class'ın, üye bilgilerini çeken ilgili metodu(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) Hesap ile ilgili işlemler için kullanılan class'ın, hesap bilgilerini çeken ilgili metodu(servis ismi :
	 *      ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP) Hesaba ait bakiyeler ile ilgili işlemler için kullanılan class'ın, hesaba ait bakiyeleri çeken ilgili
	 *      metodu(servis ismi : INSTRUCTION_GET_ACCOUNT_BALANCES)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccount(String) Alt hesap ile ilgili işlemler için kullanılan class'ın, Alt hesap bilgilerini çeken ilgili metodu
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Ek ranım ile ilgili işlemler için kullanılan class'ın, ek tanım bilgilerini çeken ilgili metodu(servis ismi :
	 *      SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.instruction.InstructionConstants Bakiye Sorgulama Ekranında kullanılan sabitler için ilgili class
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BRS_BALANCE_FOR_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BRS_BALANCE_FOR_TABLE)
 public static CSBag listBalanceForTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tempSP = new SP();
		SP temperSP = null;
		String memOid = InstructionConstants.BLANK;
		String accOid = InstructionConstants.BLANK;
		String subAccOid = InstructionConstants.BLANK;
		SP blnc = null;
		int blsze = 0;
		try {
			createRemoteCallLog(inBag);
			try {

				if ((inBag.existsBagKey(InstructionConstants.LBL_MIC_ID)
						&& !inBag.get(InstructionConstants.LBL_MIC_ID).toString().trim().equals(InstructionConstants.BLANK))) {
					tempSP.put(InstructionConstants.LBL_MIC, inBag.get(InstructionConstants.LBL_MIC_ID).toString());
				}
				if (inBag.existsBagKey(InstructionConstants.LBL_ISIN_ID)
						&& !inBag.get(InstructionConstants.LBL_ISIN_ID).toString().trim().equals(InstructionConstants.BLANK)) {
					tempSP.put(InstructionConstants.LBL_ISIN, inBag.get(InstructionConstants.LBL_ISIN_ID).toString());
				}
				if ((tempSP.existsKey(InstructionConstants.LBL_ISIN) && !tempSP.existsKey(InstructionConstants.LBL_MIC))
						|| (!tempSP.existsKey(InstructionConstants.LBL_ISIN) && tempSP.existsKey(InstructionConstants.LBL_MIC))) {
					ExceptionHandler.throwCSException(InstructionConstants.ERR_ISINMIC);
				}
				if (tempSP.existsKey(InstructionConstants.LBL_ISIN)) {
					String ismid = InstructionConstants.BLANK;
					tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					temperSP = ServiceExecuter.execute(tempSP);
					if (temperSP.existsKey(InstructionConstants.LBL_ISIN_MIC_OID)) {
						ismid = temperSP.getAsString(InstructionConstants.LBL_ISIN_MIC_OID);
					}
					else {
						ExceptionHandler.throwCSException(InstructionConstants.ERR_ISINMIC);
					}
					tempSP.clear();
					temperSP.clear();
					tempSP.put(InstructionConstants.LBL_ISINMIC_OID, ismid);
				}
			}
			catch (Exception e2) {
				ExceptionHandler.throwCSException(e2);
			}
			if (!inBag.get(InstructionConstants.LBL_SEC_CODE).toString().trim().equals(InstructionConstants.BLANK)) {
				tempSP.put(InstructionConstants.LBL_MEMBER_ID, inBag.get(InstructionConstants.LBL_SEC_CODE).toString());
				try {
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					memOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_MBR_OID);
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException(InstructionConstants.ERR_MBRID);
				}
				tempSP.put(InstructionConstants.LBL_MEMBER_OID, memOid);
				if (!inBag.get(InstructionConstants.LBL_ACC_NO).toString().trim().equals(InstructionConstants.BLANK)) {
					tempSP.put(InstructionConstants.LBL_ACC_NO, inBag.get(InstructionConstants.LBL_ACC_NO).toString());
					try {
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						accOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ACC_OID);
					}
					catch (Exception e) {
						ExceptionHandler.throwCSException(InstructionConstants.ERR_ACCNO);
					}
					tempSP.put(InstructionConstants.LBL_ACCOUNT_OID, accOid);
					if (!inBag.get(InstructionConstants.LBL_SUB_ACC_NO).toString().trim().equals(InstructionConstants.BLANK)) {
						SP subAccSP = new SP();
						subAccSP.put("subAccCode", inBag.get(InstructionConstants.LBL_SUB_ACC_NO).toString());
						subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
						subAccSP = ServiceExecuter.executeInNewTx(subAccSP);
						subAccOid = subAccSP.getAsString("subAccOid");

						tempSP.put(InstructionConstants.LBL_SUBACCOUNT_OID, subAccOid);
						tempSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
						tempSP.put("GET_ALL_BALANCES", "");
						blnc = ServiceExecuter.execute(tempSP);
						tempSP.clear();
						blsze = Integer.parseInt(blnc.getAsString(InstructionConstants.LBL_BALANCE_COUNT));
						if (blsze > 0) {
							int tblidnx = 0;
							for (int i = 0; i < blsze; i++) {
								if (!blnc.getAsString(InstructionConstants.LBL_BALANCE, i, InstructionConstants.LBL_BALANCE)
										.equals(InstructionConstants.VAL_ZERO_CONTROL)) {
									tempSP.put(InstructionConstants.LBL_ISIN_MIC_OID,
											blnc.getAsString(InstructionConstants.LBL_BALANCE, i, InstructionConstants.LBL_ISIN_MIC_OID));
									tempSP.put(InstructionConstants.LBL_ADD_DEF_OID,
											blnc.getAsString(InstructionConstants.LBL_BALANCE, i, InstructionConstants.LBL_ADD_DEF_CODE_OID));
									tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									SP ntmpSp = null;
									ntmpSp = ServiceExecuter.execute(tempSP);
									String oisin = ntmpSp.getAsString(InstructionConstants.LBL_ISIN);
									String omic = ntmpSp.getAsString(InstructionConstants.LBL_MIC);
									ntmpSp.clear();
									outBag.put(InstructionConstants.LBL_OTABLE, tblidnx, InstructionConstants.LBL_ISIN, oisin);
									outBag.put(InstructionConstants.LBL_OTABLE, tblidnx, InstructionConstants.LBL_MIC, omic);
									tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
									ntmpSp = ServiceExecuter.execute(tempSP);
									outBag.put(InstructionConstants.LBL_OTABLE, tblidnx, InstructionConstants.LBL_ADD_DEF,
											ntmpSp.getAsString(InstructionConstants.LBL_ADD_DEF_CODE));
									outBag.put(InstructionConstants.LBL_OTABLE, tblidnx, InstructionConstants.LBL_ACCOUNT,
											blnc.getAsString(InstructionConstants.LBL_BALANCE, i, InstructionConstants.LBL_BALANCE));
									tblidnx++;
								}
							}
						}
						else {
							throw new CSException(0, InstructionConstants.ERR_CONV_REC);
						}
					}
					else {
						throw new CSException(0, InstructionConstants.ERR_SUB_ACC);
					}
				}
				else {
					throw new CSException(0, InstructionConstants.ERR_ACC);
				}
			}
			else {
				throw new CSException(0, InstructionConstants.ERR_SEC_CODE);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Bakiye tablosunda bulunan kayıttaki bilgileri esas alan ve bu bilgilere göre talimat tablosundan o bakiyeye ait olan talimat bilgilerini çeken metot.
	 * 
	 * @param inBag Bakiye tablosunda bulunan, satırca seçilmiş bilgileri içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Bakiye tablosunda bulunan kayıttaki bilgileri esas alan ve bu bilgilere göre talimat tablosundan o bakiyeye ait olan talimat bilgilerini içeren
	 *         {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Kıymet ile ilgili işlemler için kullanılan class'ın, kıymet kontrolünü yapan ilgili metodu(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Kıymet ile ilgili işlemler için kullanılan class'ın, ek tanım kontrolünü yapan ilgili metodu(servis ismi :
	 *      SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Üye ile ilgili işlemler için kullanılan class'ın, üye bilgilerini çeken ilgili metodu(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) Hesap ile ilgili işlemler için kullanılan class'ın, hesap bilgilerini çeken ilgili metodu(servis ismi :
	 *      ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccount(String) Alt hesap ile ilgili işlemler için kullanılan class'ın, Alt hesap bilgilerini çeken ilgili metodu
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP) Hesaba ait bakiyeler ile ilgili işlemler için kullanılan class'ın, hesaba ait bakiyeleri çeken ilgili
	 *      metodu(servis ismi : INSTRUCTION_GET_ACCOUNT_BALANCES)
	 * @see tr.com.mkk.ksp.instruction.orm.Instruction Talimat bilgilerini çeken talimat class'ı
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Talimat ile ilgili işlemler için kullanılan class'ın, talimat kodunu çeken ilgili metodu
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromOid(SP) Alt hesap ile ilgili işlemler için kullanılan class'ın, Alt hesap bilgilerini objid vasıtası ile çeken
	 *      ilgili metodu
	 * @see tr.com.mkk.ksp.instruction.InstructionConstants Bakiye Sorgulama Ekranında kullanılan sabitler için ilgili class
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BRS_FROM_INSTRUCTION_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BRS_FROM_INSTRUCTION_LIST)
 public static CSBag fromInstructionList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tempSP = new SP();
		Iterator<?> iterator = null;
		String where = InstructionConstants.BLANK;
		String ismid = InstructionConstants.BLANK;
		String subAccOid = InstructionConstants.BLANK;
		String memOid = InstructionConstants.BLANK;
		String accOid = InstructionConstants.BLANK;
		String addDefCodeOid = InstructionConstants.BLANK;
		try {
			session = HibernateUtil.getSession();
			try {
				if ((inBag.existsBagKey(InstructionConstants.LBL_MIC_ID)
						&& !inBag.get(InstructionConstants.LBL_MIC_ID).toString().trim().equals(InstructionConstants.BLANK))
						|| (inBag.existsBagKey(InstructionConstants.LBL_ISIN_ID)
								&& !inBag.get(InstructionConstants.LBL_ISIN_ID).toString().trim().equals(InstructionConstants.BLANK))) {
					tempSP.put(InstructionConstants.LBL_ISIN, inBag.get(InstructionConstants.LBL_ISIN_ID).toString());
					tempSP.put(InstructionConstants.LBL_MIC, inBag.get(InstructionConstants.LBL_MIC_ID).toString());
					tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					ismid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ISIN_MIC_OID);
					tempSP.clear();
				}
			}
			catch (Exception e2) {
				ExceptionHandler.throwCSException(e2);
			}
			if (!inBag.get(InstructionConstants.LBL_ADD_DEF).toString().equals(InstructionConstants.BLANK)) {
				tempSP.put(InstructionConstants.LBL_ADD_DEF_CODE, inBag.get(InstructionConstants.LBL_ADD_DEF).toString());
				try {
					tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
					addDefCodeOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ADD_DEF_OID);
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException(inBag.get(InstructionConstants.LBL_ADD_DEF).toString() + InstructionConstants.ERR_EK_TANIM);
				}
				tempSP.clear();
			}
			if (!inBag.get(InstructionConstants.LBL_SEC_CODE).toString().trim().equals(InstructionConstants.BLANK)) {
				tempSP.put(InstructionConstants.LBL_MEMBER_ID, inBag.get(InstructionConstants.LBL_SEC_CODE).toString());
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_MBR_OID);
				if (!inBag.get(InstructionConstants.LBL_ACC_NO).toString().trim().equals(InstructionConstants.BLANK)) {
					tempSP.put(InstructionConstants.LBL_ACC_NO, inBag.get(InstructionConstants.LBL_ACC_NO).toString());
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					accOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ACC_OID);
					if (!inBag.get(InstructionConstants.LBL_SUB_ACC_NO).toString().trim().equals(InstructionConstants.BLANK)) {
						SP subAccSP = new SP();
						subAccSP.put("subAccCode", inBag.get(InstructionConstants.LBL_SUB_ACC_NO).toString());
						subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
						subAccSP = ServiceExecuter.executeInNewTx(subAccSP);
						subAccOid = subAccSP.getAsString("subAccOid");
					}
					else {
						throw new CSException(0, InstructionConstants.ERR_SUB_ACC);
					}
				}
				else {
					throw new CSException(0, InstructionConstants.ERR_ACC);
				}
			}
			else {
				throw new CSException(0, InstructionConstants.ERR_SEC_CODE);
			}
			tempSP.clear();
			if (!subAccOid.equals(InstructionConstants.BLANK) && !accOid.equals(InstructionConstants.BLANK)
					&& !memOid.equals(InstructionConstants.BLANK)) {
				Query<?> query = null;
				if (inBag.existsBagKey(InstructionConstants.LBL_OUT_RADIO)) {
					if (inBag.get(InstructionConstants.LBL_OUT_RADIO).toString().equals(KSPConstants.TUMU_IPTAL)) {
						where = " and ( ins.instStat=:instStatIT or ins.instStat=:instStatIK ) ";
					}
					else if (inBag.get(InstructionConstants.LBL_OUT_RADIO).toString().equals(KSPConstants.BEKLEYEN)) {
						where = " and ( ins.instStat=:instStatBK or ins.instStat=:instStatBH or ins.instStat=:instStatBB or ins.instStat=:instStatSB or ins.instStat=:instStatST or ins.instStat=:instStatTB) ";
					}
					else if (inBag.get(InstructionConstants.LBL_OUT_RADIO).toString().equals(KSPConstants.GERCEKLESTI)) {
						where = " and ins.instStat=:instStatOK ";
					}
					else {
						where = " and (ins.instStat=:instStatOK or ins.instStat=:instStatBK or ins.instStat=:instStatBH or ins.instStat=:instStatBB or ins.instStat=:instStatSB or ins.instStat=:instStatST or ins.instStat=:instStatIT or ins.instStat=:instStatIK or ins.instStat=:instStatTB )";
					}
				}
				where = where
						+ " and ins.subAccountByToSubAccCodeOid =:subAccountByToSubAccCodeOid and ins.accountByToCsdAccIdOid =:accountByToCsdAccIdOid and ins.memberByToMbrIdOid = :memberByToMbrIdOid ";
				where = ((ismid.equals(InstructionConstants.BLANK)) ? where : where + " and ins.isinsMicOid =:isinsMicOid ");
				where = ((addDefCodeOid.equals(InstructionConstants.BLANK)) ? where : where + " and ins.addDefCodeOid =:addDefCodeOid ");
				query = session.createQuery("select ins from Instruction ins where ins.recordStatus =:recordStatus " + where
						+ " and ins.vlEndDate >= to_date(:instDate,'YYYYMMDD')");
				query.setParameter("recordStatus", "A");
				query.setParameter("subAccountByToSubAccCodeOid", subAccOid);
				query.setParameter("accountByToCsdAccIdOid", accOid);
				query.setParameter("memberByToMbrIdOid", memOid);
				if (!ismid.equals(InstructionConstants.BLANK)) {
					query.setParameter("isinsMicOid", ismid);
				}
				if (!addDefCodeOid.equals(InstructionConstants.BLANK)) {
					query.setParameter("addDefCodeOid", addDefCodeOid);
				}
				query.setParameter("instDate", new MKKDateTime(true).toDateString());
				if (inBag.existsBagKey(InstructionConstants.LBL_OUT_RADIO)) {
					if (inBag.get(InstructionConstants.LBL_OUT_RADIO).toString().equals(KSPConstants.TUMU_IPTAL)) {
						query.setParameter("instStatIT", KSPConstants.TUMU_IPTAL);
						query.setParameter("instStatIK", KSPConstants.KALAN_IPTAL);
					}
					else if (inBag.get(InstructionConstants.LBL_OUT_RADIO).toString().equals(KSPConstants.BEKLEYEN)) {
						query.setParameter("instStatBK", KSPConstants.BEKLEYEN);
						query.setParameter("instStatBH", KSPConstants.BAKIYE_HAZIR);
						query.setParameter("instStatBB", KSPConstants.BAKIYE_BEKLEYEN);
						query.setParameter("instStatSB", KSPConstants.SARTLI_BLOKE);
						query.setParameter("instStatST", KSPConstants.SARTLI_TAKAS);
						query.setParameter("instStatTB", KSPConstants.TALIMAT_BLOKE);
					}
					else if (inBag.get(InstructionConstants.LBL_OUT_RADIO).toString().equals(KSPConstants.GERCEKLESTI)) {
						query.setParameter("instStatOK", KSPConstants.GERCEKLESTI);
					}
					else {
						query.setParameter("instStatOK", KSPConstants.GERCEKLESTI);
						query.setParameter("instStatBK", KSPConstants.BEKLEYEN);
						query.setParameter("instStatBH", KSPConstants.BAKIYE_HAZIR);
						query.setParameter("instStatBB", KSPConstants.BAKIYE_BEKLEYEN);
						query.setParameter("instStatSB", KSPConstants.SARTLI_BLOKE);
						query.setParameter("instStatST", KSPConstants.SARTLI_TAKAS);
						query.setParameter("instStatIT", KSPConstants.TUMU_IPTAL);
						query.setParameter("instStatIK", KSPConstants.KALAN_IPTAL);
						query.setParameter("instStatTB", KSPConstants.TALIMAT_BLOKE);
					}
				}
				iterator = query.iterate();
				int i = 0;
				while (iterator.hasNext()) {
					Instruction instruction = (Instruction) iterator.next();
					tempSP.put(InstructionConstants.LBL_ISIN_MIC_OID,
							instruction.getIsinsMicOid() != null ? instruction.getIsinsMicOid() : InstructionConstants.BLANK);
					tempSP.put(InstructionConstants.LBL_ADD_DEF_OID,
							instruction.getAddDefCodeOid() != null ? instruction.getAddDefCodeOid() : InstructionConstants.BLANK);
					tempSP.put(InstructionConstants.LBL_OID, instruction.getAccountByFromCsdAccIdOid() != null
							? instruction.getAccountByFromCsdAccIdOid() : InstructionConstants.BLANK);
					tempSP.put(InstructionConstants.LBL_SUBACCOID, instruction.getSubAccountByFromSubAccCodeOid() != null
							? instruction.getSubAccountByFromSubAccCodeOid() : InstructionConstants.BLANK);
					if (!tempSP.get(InstructionConstants.LBL_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_BALANCE,
								ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ACC_NO));
					}
					else {
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_BALANCE, InstructionConstants.BLANK);
					}
					if (!tempSP.get(InstructionConstants.LBL_ADD_DEF_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_ADD_DEF,
								ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ADD_DEF_CODE));
					}
					else {
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_ADD_DEF, InstructionConstants.BLANK);
					}
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_AMOUNT,
							instruction.getAmount() != null ? instruction.getAmount().toString() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_AMOUNT_END,
							instruction.getRemainder() != null ? instruction.getRemainder().toString() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INSTRUCTION_ORDER,
							Long.toString(instruction.getInstSeqNo()));
					String instCodeOid = instruction.getInstCodeOid() != null ? instruction.getInstCodeOid() : InstructionConstants.BLANK;
					SP newtmpSP = new SP();
					newtmpSP.put(InstructionConstants.LBL_MKK_INST_CODE_OID, instCodeOid);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INSTRUCTION_CODE,
							InstructionUtil.findInstructionCode(newtmpSP).getAsString(InstructionConstants.LBL_INST_CODE));
					newtmpSP.clear();
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INST_STRT_DATE,
							instruction.getVlStartDate() != null ? instruction.getVlStartDate() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INSTRUCTION_STATU,
							instruction.getInstStat() != null ? instruction.getInstStat() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INST_STRT_HOUR,
							instruction.getVlStartTime() != null ? instruction.getVlStartTime() : InstructionConstants.BLANK);
					if (!tempSP.get(InstructionConstants.LBL_SUBACCOID).toString().trim().equals(InstructionConstants.BLANK)) {
						SP subAccSP = new SP();
						subAccSP.put(InstructionConstants.LBL_SUBACCOID, tempSP.getAsString(InstructionConstants.LBL_SUBACCOID));
						subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
						subAccSP = ServiceExecuter.executeInNewTx(subAccSP);
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_SUB_BALANCE,
								subAccSP.getAsString(InstructionConstants.LBL_SUBACCCODE));
					}
					else {
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_SUB_BALANCE, InstructionConstants.BLANK);
					}
					if (!tempSP.get(InstructionConstants.LBL_ISIN_MIC_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						SP ismi = new SP();
						tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
						ismi = ServiceExecuter.execute(tempSP);
						String oisin = ismi.getAsString(InstructionConstants.LBL_MIC);
						String omic = ismi.getAsString(InstructionConstants.LBL_ISIN);
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_MIC, oisin);
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_ISIN, omic);
					}
					else {
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_MIC, InstructionConstants.BLANK);
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_ISIN, InstructionConstants.BLANK);
					}
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_OBJ_ID,
							instruction.getObjid() != null ? instruction.getObjid() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_PARCALI,
							instruction.getPieced() != null ? instruction.getPieced() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_ONCELIK,
							instruction.getPriority() != null ? instruction.getPriority().toString() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INST_FNSH_DATE,
							instruction.getVlEndDate() != null ? instruction.getVlEndDate() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INST_FNSH_HOUR,
							instruction.getVlEndTime() != null ? instruction.getVlEndTime() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_INSTRUCTION_ID, instruction.getInstId());
					tempSP.put(InstructionConstants.LBL_OID,
							instruction.getMemberByFromMbrIdOid() != null ? instruction.getMemberByFromMbrIdOid() : InstructionConstants.BLANK);
					if (!tempSP.get(InstructionConstants.LBL_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_MEMBER,
								ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_MBR_ID));
					}
					else {
						outBag.put(InstructionConstants.LBL_OUTABLE, i, InstructionConstants.LBL_MEMBER, InstructionConstants.BLANK);
					}
					tempSP.clear();
					i++;
					HibernateUtil.evict(instruction);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return outBag;
	}

	/**
	 * Bakiye tablosunda bulunan kayıttaki bilgileri esas alan ve bu bilgilere göre talimat tablosundan o bakiyeye ait ilgili üyenin hesabından yaratılmış olan talimat bilgilerini çeken metot.
	 * 
	 * @param inBag Bakiye tablosunda bulunan, satırca seçilmiş bilgileri içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Bakiye tablosunda bulunan kayıttaki bilgileri esas alan ve bu bilgilere göre talimat tablosundan o bakiyeye ait ilgili üyenin hesabından yaratılmış olan talimat bilgilerini
	 *         içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Kıymet ile ilgili işlemler için kullanılan class'ın, kıymet kontrolünü yapan ilgili metodu(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Kıymet ile ilgili işlemler için kullanılan class'ın, ek tanım kontrolünü yapan ilgili metodu(servis ismi :
	 *      SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Üye ile ilgili işlemler için kullanılan class'ın, üye bilgilerini çeken ilgili metodu(servis ismi : ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) Hesap ile ilgili işlemler için kullanılan class'ın, hesap bilgilerini çeken ilgili metodu(servis ismi :
	 *      ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccount(String) Alt hesap ile ilgili işlemler için kullanılan class'ın, Alt hesap bilgilerini çeken ilgili metodu
	 * @see tr.com.mkk.ksp.instruction.internal.BalanceUtil#getAccountBalances(SP) Hesaba ait bakiyeler ile ilgili işlemler için kullanılan class'ın, hesaba ait bakiyeleri çeken ilgili
	 *      metodu(servis ismi : INSTRUCTION_GET_ACCOUNT_BALANCES)
	 * @see tr.com.mkk.ksp.instruction.orm.Instruction Talimat bilgilerini çeken talimat class'ı
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Talimat ile ilgili işlemler için kullanılan class'ın, talimat kodunu çeken ilgili metodu
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromOid(SP) Alt hesap ile ilgili işlemler için kullanılan class'ın, Alt hesap bilgilerini objid vasıtası ile çeken
	 *      ilgili metodu
	 * @see tr.com.mkk.ksp.instruction.InstructionConstants Bakiye Sorgulama Ekranında kullanılan sabitler için ilgili class
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BRS_TO_INSTRUCTION_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BRS_TO_INSTRUCTION_LIST)
 public static CSBag toInstructionList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tempSP = new SP();
		Iterator iterator = null;
		String where = InstructionConstants.BLANK;
		String ismid = InstructionConstants.BLANK;
		String subAccOid = InstructionConstants.BLANK;
		String memOid = InstructionConstants.BLANK;
		String accOid = InstructionConstants.BLANK;
		String addDefCodeOid = InstructionConstants.BLANK;
		try {
			session = HibernateUtil.getSession();
			try {
				if ((inBag.existsBagKey(InstructionConstants.LBL_MIC_ID)
						&& !inBag.get(InstructionConstants.LBL_MIC_ID).toString().trim().equals(InstructionConstants.BLANK))
						|| (inBag.existsBagKey(InstructionConstants.LBL_ISIN_ID)
								&& !inBag.get(InstructionConstants.LBL_ISIN_ID).toString().trim().equals(InstructionConstants.BLANK))) {
					tempSP.put(InstructionConstants.LBL_ISIN, inBag.get(InstructionConstants.LBL_ISIN_ID).toString());
					tempSP.put(InstructionConstants.LBL_MIC, inBag.get(InstructionConstants.LBL_MIC_ID).toString());
					tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					ismid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ISIN_MIC_OID);
					tempSP.clear();
				}
			}
			catch (Exception e2) {
				ExceptionHandler.throwCSException(e2);
			}
			if (!inBag.get(InstructionConstants.LBL_ADD_DEF).toString().equals(InstructionConstants.BLANK)) {
				tempSP.put(InstructionConstants.LBL_ADD_DEF_CODE, inBag.get(InstructionConstants.LBL_ADD_DEF).toString());
				tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				addDefCodeOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ADD_DEF_OID);
				tempSP.clear();
			}
			if (!inBag.get(InstructionConstants.LBL_SEC_CODE).toString().trim().equals(InstructionConstants.BLANK)) {
				tempSP.put(InstructionConstants.LBL_MEMBER_ID, inBag.get(InstructionConstants.LBL_SEC_CODE).toString());
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_MBR_OID);
				if (!inBag.get(InstructionConstants.LBL_ACC_NO).toString().trim().equals(InstructionConstants.BLANK)) {
					tempSP.put(InstructionConstants.LBL_ACC_NO, inBag.get(InstructionConstants.LBL_ACC_NO).toString());
					tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					accOid = ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ACC_OID);
					if (!inBag.get(InstructionConstants.LBL_SUB_ACC_NO).toString().trim().equals(InstructionConstants.BLANK)) {
						SP subAccSP = new SP();
						subAccSP.put("subAccCode", inBag.get(InstructionConstants.LBL_SUB_ACC_NO).toString());
						subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
						subAccSP = ServiceExecuter.executeInNewTx(subAccSP);
						subAccOid = subAccSP.getAsString("subAccOid");
					}
					else {
						throw new CSException(0, InstructionConstants.ERR_SUB_ACC);
					}
				}
				else {
					throw new CSException(0, InstructionConstants.ERR_ACC);
				}
			}
			else {
				throw new CSException(0, InstructionConstants.ERR_SEC_CODE);
			}
			tempSP.clear();
			if (!subAccOid.equals(InstructionConstants.BLANK) && !accOid.equals(InstructionConstants.BLANK)
					&& !memOid.equals(InstructionConstants.BLANK)) {
				Query<?> query = null;
				if (inBag.existsBagKey(InstructionConstants.LBL_IN_RADIO)) {
					if (inBag.get(InstructionConstants.LBL_IN_RADIO).toString().equals(KSPConstants.TUMU_IPTAL)) {
						where = " and ( ins.instStat=:instStatIT or ins.instStat=:instStatIK ) ";
					}
					else if (inBag.get(InstructionConstants.LBL_IN_RADIO).toString().equals(KSPConstants.BEKLEYEN)) {
						where = " and ( ins.instStat=:instStatBK or ins.instStat=:instStatBH or ins.instStat=:instStatBB  or ins.instStat=:instStatSB or ins.instStat=:instStatST or ins.instStat=:instStatTB ) ";
					}
					else if (inBag.get(InstructionConstants.LBL_IN_RADIO).toString().equals(KSPConstants.GERCEKLESTI)) {
						where = " and ins.instStat=:instStatOK ";
					}
					else {
						where = " and (ins.instStat=:instStatOK or ins.instStat=:instStatBK or ins.instStat=:instStatBH or ins.instStat=:instStatBB  or ins.instStat=:instStatSB or ins.instStat=:instStatST or ins.instStat=:instStatIT or ins.instStat=:instStatIK or ins.instStat=:instStatTB )";
					}
				}
				where = where
						+ " and ins.subAccountByFromSubAccCodeOid =:subAccountByFromSubAccCodeOid and ins.accountByFromCsdAccIdOid =:accountByFromCsdAccIdOid and ins.memberByFromMbrIdOid = :memberByFromMbrIdOid ";
				where = ((ismid.equals(InstructionConstants.BLANK)) ? where : where + " and ins.isinsMicOid =:isinsMicOid ");
				where = ((addDefCodeOid.equals(InstructionConstants.BLANK)) ? where : where + " and ins.addDefCodeOid =:addDefCodeOid ");
				query = session.createQuery("select ins from Instruction ins where ins.recordStatus =:recordStatus " + where
						+ " and ins.vlEndDate >= to_date(:instDate,'YYYYMMDD')");
				query.setParameter("recordStatus", "A");
				query.setParameter("subAccountByFromSubAccCodeOid", subAccOid);
				query.setParameter("accountByFromCsdAccIdOid", accOid);
				query.setParameter("memberByFromMbrIdOid", memOid);
				if (!ismid.equals(InstructionConstants.BLANK)) {
					query.setParameter("isinsMicOid", ismid);
				}
				if (!addDefCodeOid.equals(InstructionConstants.BLANK)) {
					query.setParameter("addDefCodeOid", addDefCodeOid);
				}
				query.setParameter("instDate", new MKKDateTime(true).toDateString());
				if (inBag.existsBagKey(InstructionConstants.LBL_IN_RADIO)) {
					if (inBag.get(InstructionConstants.LBL_IN_RADIO).toString().equals(KSPConstants.TUMU_IPTAL)) {
						query.setParameter("instStatIT", KSPConstants.TUMU_IPTAL);
						query.setParameter("instStatIK", KSPConstants.KALAN_IPTAL);
					}
					else if (inBag.get(InstructionConstants.LBL_IN_RADIO).toString().equals(KSPConstants.BEKLEYEN)) {
						query.setParameter("instStatBK", KSPConstants.BEKLEYEN);
						query.setParameter("instStatBH", KSPConstants.BAKIYE_HAZIR);
						query.setParameter("instStatBB", KSPConstants.BAKIYE_BEKLEYEN);
						query.setParameter("instStatSB", KSPConstants.SARTLI_BLOKE);
						query.setParameter("instStatST", KSPConstants.SARTLI_TAKAS);
						query.setParameter("instStatTB", KSPConstants.TALIMAT_BLOKE);
					}
					else if (inBag.get(InstructionConstants.LBL_IN_RADIO).toString().equals(KSPConstants.GERCEKLESTI)) {
						query.setParameter("instStatOK", KSPConstants.GERCEKLESTI);
					}
					else {
						query.setParameter("instStatOK", KSPConstants.GERCEKLESTI);
						query.setParameter("instStatBK", KSPConstants.BEKLEYEN);
						query.setParameter("instStatBH", KSPConstants.BAKIYE_HAZIR);
						query.setParameter("instStatBB", KSPConstants.BAKIYE_BEKLEYEN);
						query.setParameter("instStatSB", KSPConstants.SARTLI_BLOKE);
						query.setParameter("instStatST", KSPConstants.SARTLI_TAKAS);
						query.setParameter("instStatIT", KSPConstants.TUMU_IPTAL);
						query.setParameter("instStatIK", KSPConstants.KALAN_IPTAL);
						query.setParameter("instStatTB", KSPConstants.TALIMAT_BLOKE);
					}
				}
				iterator = query.iterate();
				int i = 0;
				while (iterator.hasNext()) {
					Instruction instruction = (Instruction) iterator.next();
					tempSP.put(InstructionConstants.LBL_ISIN_MIC_OID,
							instruction.getIsinsMicOid() != null ? instruction.getIsinsMicOid() : InstructionConstants.BLANK);
					tempSP.put(InstructionConstants.LBL_ADD_DEF_OID,
							instruction.getAddDefCodeOid() != null ? instruction.getAddDefCodeOid() : InstructionConstants.BLANK);
					tempSP.put(InstructionConstants.LBL_OID,
							instruction.getAccountByToCsdAccIdOid() != null ? instruction.getAccountByToCsdAccIdOid() : InstructionConstants.BLANK);
					tempSP.put(InstructionConstants.LBL_SUBACCOID, instruction.getSubAccountByToSubAccCodeOid() != null
							? instruction.getSubAccountByToSubAccCodeOid() : InstructionConstants.BLANK);
					if (!tempSP.get(InstructionConstants.LBL_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_BALANCE,
								ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ACC_NO));
					}
					else {
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_BALANCE, InstructionConstants.BLANK);
					}
					if (!tempSP.get(InstructionConstants.LBL_ADD_DEF_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_ADD_DEF,
								ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_ADD_DEF_CODE));
					}
					else {
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_ADD_DEF, InstructionConstants.BLANK);
					}
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_AMOUNT,
							instruction.getAmount() != null ? instruction.getAmount().toString() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_AMOUNT_ENDED,
							instruction.getRemainder() != null ? instruction.getRemainder().toString() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INSTRUCTION_ORDER,
							Long.toString(instruction.getInstSeqNo()));
					String instCodeOid = instruction.getInstCodeOid() != null ? instruction.getInstCodeOid() : InstructionConstants.BLANK;
					SP newtmpSP = new SP();
					newtmpSP.put(InstructionConstants.LBL_MKK_INST_CODE_OID, instCodeOid);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INSTRUCTION_CODE,
							InstructionUtil.findInstructionCode(newtmpSP).getAsString(InstructionConstants.LBL_INST_CODE));
					newtmpSP.clear();
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INST_STRT_DATE,
							instruction.getVlStartDate() != null ? instruction.getVlStartDate() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INSTRUCTION_STATU,
							instruction.getInstStat() != null ? instruction.getInstStat() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INST_STRT_HOUR,
							instruction.getVlStartTime() != null ? instruction.getVlStartTime() : InstructionConstants.BLANK);
					if (!tempSP.get(InstructionConstants.LBL_ISIN_MIC_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						SP ismi = new SP();
						tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
						ismi = ServiceExecuter.execute(tempSP);
						String oisin = ismi.getAsString(InstructionConstants.LBL_MIC);
						String omic = ismi.getAsString(InstructionConstants.LBL_ISIN);
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_MIC, oisin);
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_ISIN, omic);
					}
					else {
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_MIC, InstructionConstants.BLANK);
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_ISIN, InstructionConstants.BLANK);
					}
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_OBJ_ID,
							instruction.getObjid() != null ? instruction.getObjid() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_PARCALI,
							instruction.getPieced() != null ? instruction.getPieced() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_ONCELIK,
							instruction.getPriority() != null ? instruction.getPriority().toString() : InstructionConstants.BLANK);
					if (!tempSP.get(InstructionConstants.LBL_SUBACCOID).toString().trim().equals(InstructionConstants.BLANK)) {
						SP subAccSP = new SP();
						subAccSP.put(InstructionConstants.LBL_SUBACCOID, tempSP.getAsString(InstructionConstants.LBL_SUBACCOID));
						subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
						subAccSP = ServiceExecuter.executeInNewTx(subAccSP);
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_SUB_BALANCE,
								subAccSP.getAsString(InstructionConstants.LBL_SUBACCCODE));
					}
					else {
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_SUB_BALANCE, InstructionConstants.BLANK);
					}
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INST_END_DATE,
							instruction.getVlEndDate() != null ? instruction.getVlEndDate() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INST_END_HOUR,
							instruction.getVlEndTime() != null ? instruction.getVlEndTime() : InstructionConstants.BLANK);
					outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_INSTRUCTION_ID, instruction.getInstId());
					tempSP.put(InstructionConstants.LBL_OID, instruction.getMemberByToMbrIdOid());
					if (!tempSP.get(InstructionConstants.LBL_OID).toString().trim().equals(InstructionConstants.BLANK)) {
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_MEMBER,
								ServiceExecuter.execute(tempSP).getAsString(InstructionConstants.LBL_MBR_ID));
					}
					else {
						outBag.put(InstructionConstants.LBL_ITABLE, i, InstructionConstants.LBL_MEMBER, InstructionConstants.BLANK);
					}
					tempSP.clear();
					i++;
					HibernateUtil.evict(instruction);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return outBag;
	}

	/**
	 * Talimat bilgileri tablosundaki talimat id'sini baz alarak talimat hareketleri tablosundan bu talimata ait hareketleri pop-up ekrana yansıtan metot.
	 * 
	 * @param inBag Seçilen ilgili satıra ailt talimat bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Talimat bilgileri tablosundaki talimat id'sini baz alarak talimat hareketleri tablosundan bu talimata ait hareket bilgilerini içeren
	 *         {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findAllTransactionOfAnInstruction(SP) Talimat ile ilgili işlemler için kullanılan class'ın, ilgili talimata ait bütün
	 *      hareketlerini çeken ilgili metodu
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BRS_INSTRUCTION_MOVE_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BRS_INSTRUCTION_MOVE_LIST)
 public static CSBag instructionMovementList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tempSP = new SP();
		SP tranx = null;
		int trnxSize = 0;
		try {
			tempSP.put(InstructionConstants.LBL_MKK_INST_OID, inBag.get(InstructionConstants.LBL_INST_ID).toString());
			tranx = (SP) InstructionUtil.findAllTransactionOfAnInstruction(tempSP);
			if (tranx.existsKey(InstructionConstants.LBL_TABLE, 0, InstructionConstants.LBL_MKK_INST_TRANS_ID)) {
				trnxSize = tranx.getSize(InstructionConstants.LBL_TABLE);
			}
			else {
				trnxSize = 0;
			}
			for (int k = 0; k < trnxSize; k++) {
				outBag.put(InstructionConstants.LBL_TTABLE, k, InstructionConstants.LBL_INSTRUCTION_ID,
						inBag.get(InstructionConstants.LBL_INST_IDN).toString());
				outBag.put(InstructionConstants.LBL_TTABLE, k, InstructionConstants.LBL_TRANSACTION_ID,
						tranx.getAsString(InstructionConstants.LBL_TABLE, k, InstructionConstants.LBL_MKK_INST_TRANS_ID));
				outBag.put(InstructionConstants.LBL_TTABLE, k, InstructionConstants.LBL_INS_DATE,
						tranx.getAsString(InstructionConstants.LBL_TABLE, k, InstructionConstants.LBL_MKK_INST_TRANS_DATE));
				outBag.put(InstructionConstants.LBL_TTABLE, k, InstructionConstants.LBL_INS_TIME,
						tranx.getAsString(InstructionConstants.LBL_TABLE, k, InstructionConstants.LBL_MKK_INST_TRANS_TIME));
				outBag.put(InstructionConstants.LBL_TTABLE, k, InstructionConstants.LBL_INS_AMOUNT,
						tranx.getAsString(InstructionConstants.LBL_TABLE, k, InstructionConstants.LBL_MKK_INST_AMOUNT));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}