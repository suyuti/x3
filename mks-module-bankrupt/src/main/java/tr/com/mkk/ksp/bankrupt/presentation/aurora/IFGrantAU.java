package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.IF10;
import tr.com.mkk.ksp.bankrupt.IF12;
import tr.com.mkk.ksp.bankrupt.IF14;
import tr.com.mkk.ksp.bankrupt.IF16;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.internal.BankruptUtil;
import tr.com.mkk.ksp.bankrupt.orm.Bankrupt;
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
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * İflas/İflas Kaldırma Onay EKRANI işlemlerini yapar.
 * 
 * @author hpekgoz
 */
public class IFGrantAU extends AuroraScreenUI {

	/**
	 * Ekranda listelenmek üzere onay bekleyen kayıtları döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws  
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF_GET_GRANT_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IF_GET_GRANT_VALUES)
	public static CSBag getGrantOperationValues(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String iflasTip = inBag.get("IFLAS_TIP").toString();
		String stat = null;
		
		if (iflasTip.equals("BANKRUPT")) { // yeni iflas girişi onayı
			stat = BankruptConstants.IF_STATUS_GIRIS;
		}
		else if (iflasTip.equals("REMOVE")) { // iflas kaldırma onay
			stat = BankruptConstants.IFLAS_KALDIRMA_KABUL_GIRIS;
		}
		else if (iflasTip.equals("CLOSE")) { // iflas kapama onay
			stat = BankruptConstants.IFLAS_KAPAMA_KABUL_GIRIS;
		}
		else if (iflasTip.equals("CANCEL_CLOSED")) { // iflas kapama onay
			stat = BankruptConstants.IFLAS_KAPAMA_IPTAL_GIRIS;
		}

		try {
			SP messageSp = createMessage(inBag, KSPConstants.IFLAS_TASFIYE, BankruptConstants.IF_GET_GRANT_VALUES);
			String userType     = messageSp.getAsString("SENDER_TYPE");
			String senderMember = messageSp.getAsString("SENDER_MEMBER");
			
			Session session = HibernateUtil.getSession();
			
			List<Bankrupt> bankrupts = BankruptUtil.getBankruptsByStat(stat);
			for (int i = 0; i < bankrupts.size(); ++i) {
				Bankrupt bankrupt = bankrupts.get(i);
				
				if(userType.equals(KSPConstants.MKK_KULLANICISI)) {
					setBankruptListForScreen(stat, outBag, bankrupt, i);	
				}else {
					Member member = session.get(Member.class, bankrupt.getMbrIdOid());
					if(senderMember.equals(member.getMbrId())) {
						setBankruptListForScreen(stat, outBag, bankrupt, i);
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
	 * @param stat
	 * @param oldBankrupt
	 * @param outBag
	 * @param bankrupt
	 * @param i
	 * @throws CSException
	 */
	private static void setBankruptListForScreen(String stat, CSBag outBag, Bankrupt bankrupt, int i) throws CSException{
		try {
			SP invSp = new SP();
			
			Session session = HibernateUtil.getSession();
			
			if (StringUtils.isNotBlank(stat)) {
				
				String invOid = null;
				
				if (stat.equals(BankruptConstants.IF_STATUS_GIRIS) || stat.equals(BankruptConstants.IFLAS_KAPAMA_IPTAL_GIRIS)) {
					invOid = bankrupt.getInvOid();
				}
				else if (stat.equals(BankruptConstants.IFLAS_KALDIRMA_KABUL_GIRIS) || stat.equals(BankruptConstants.IFLAS_KAPAMA_KABUL_GIRIS)) {
					Bankrupt oldBankrupt = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankrupt.getBankruptRemoveRefNo(), null, bankrupt.getMbrIdOid());
					invOid = oldBankrupt.getInvOid();
				}
				
				if (StringUtils.isNotEmpty(invOid)) {
					invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					invSp.put("OID", invOid);
					invSp.put("INV_STAT", "");
					invSp = ServiceExecuter.execute(invSp);
				}
			}
			
			outBag.put("BANKRUPT", i, "REF_NO", bankrupt.getBankruptRefNo().toString());
			
			String mbrId = "";
			if(StringUtils.isNotEmpty(bankrupt.getMbrIdOid()))
				mbrId = session.get(Member.class, bankrupt.getMbrIdOid()).getMbrId();
			
			outBag.put("BANKRUPT", i, "MBR_ID", mbrId);
			outBag.put("BANKRUPT", i, "INV_REG_NO", invSp.getAsString("REG_NO"));
			outBag.put("BANKRUPT", i, "NAME", invSp.getAsString("FIRST_NAME"));
			outBag.put("BANKRUPT", i, "SURNAME", invSp.getAsString("LAST_NAME"));
			outBag.put("BANKRUPT", i, "TITLE", invSp.getAsString("TITLE"));
			outBag.put("BANKRUPT", i, "NOTIF_DATE", StringUtils.defaultString(bankrupt.getNorDate()));
			outBag.put("BANKRUPT", i, "COURT_NAME", StringUtils.defaultString(bankrupt.getCourtName()));
			outBag.put("BANKRUPT", i, "SENTENCE_NO", StringUtils.defaultString(bankrupt.getSentenceNo()));
			outBag.put("BANKRUPT", i, "BANKRUPT_BURO", StringUtils.defaultString(bankrupt.getBankruptBureau()));
			outBag.put("BANKRUPT", i, "FILE_NAME", StringUtils.defaultString(bankrupt.getBankruptFileName()));
			outBag.put("BANKRUPT", i, "EXPLANATION", StringUtils.defaultString(bankrupt.getBankruptExp()));
			outBag.put("BANKRUPT", i, "EKLEYEN_KULLANICI", StringUtils.defaultString(bankrupt.getUserCreated()));
			outBag.put("BANKRUPT", i, "QUALIFIED_INSTITUTION_NO", StringUtils.defaultString(bankrupt.getQualifiedInstitutionNo()));
		}
		catch (Exception e) {
			handleException(e);
		}	
	}

	/**
	 * Onay/İptal butonu tıklandığında yapılması gereken işlemleri yapar. Hangi butonun tıklandığını bulup ilgili fonsiyonlara yönlendirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF_GRANT_OPERATION)
	public static CSBag grantOperation(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spin = null;

		boolean veriGeldi = false;
		for (int i = 0; i < inBag.getSize("BANKRUPT"); i++)
			if (inBag.get("BANKRUPT", i, "SELECTION").toBoolean()) {
				veriGeldi = true;
				break;
			}

		if (!veriGeldi)
			ExceptionHandler.throwCSException("Tablodan kayıt seçilmelidir.");

		String purpose = "";

		String iflasTip = inBag.get("IFLAS_TIP").toString();

		if (iflasTip.equals("BANKRUPT")) {
			if (inBag.get("PROCESS_TYPE").toString().equals("APPROVE")) {
				purpose = BankruptConstants.IF_GRANT_BANKRUPT;

			}
			else {
				purpose = BankruptConstants.IF_CANCEL_BANKRUPT;
			}
		}
		else if (iflasTip.equals("REMOVE")) {
			if (inBag.get("PROCESS_TYPE").toString().equals("APPROVE")) {
				purpose = BankruptConstants.GRANT_BANKRUPT_REMOVE;
			}
			else {
				purpose = BankruptConstants.CANCEL_BANKRUPT_REMOVE;
			}
		}
		else if (iflasTip.equals("CLOSE")) {
			if (inBag.get("PROCESS_TYPE").toString().equals("APPROVE")) {
				purpose = BankruptConstants.GRANT_BANKRUPT_CLOSE;
			}
			else {
				purpose = BankruptConstants.CANCEL_BANKRUPT_CLOSE;
			}
		}
		else if (iflasTip.equals("CANCEL_CLOSED")) {
			if (inBag.get("PROCESS_TYPE").toString().equals("APPROVE")) {
				purpose = BankruptConstants.GRANT_BANKRUPT_CANCEL_CLOSED;
			}
			else {
				purpose = BankruptConstants.CANCEL_BANKRUPT_CANCEL_CLOSED;
			}
		}

		try {
			Session session = HibernateUtil.getSession();
			spin = createMessage(inBag, KSPConstants.IFLAS_TASFIYE, purpose);
			spin.put("ISLEM_TIP", purpose);
			spin.put("NEW_TX", true);
			
			String senderMbr = spin.getAsString("SENDER_MEMBER");
			
			for (int i = 0; i < inBag.getSize("BANKRUPT"); ++i) {
				if (inBag.get("BANKRUPT", i, "SELECTION").toString().equals("1")) {
					try {
						String createdMbr = session.get(Member.class, new MbrUserModel().findMbrUserByMbrUsercode(inBag.get("BANKRUPT", i, "EKLEYEN_KULLANICI").toString()).getMbrIdOid()).getMbrId();
						
						if (!senderMbr.equals(KSPConstants.MKK_CODE) && createdMbr.equals(KSPConstants.MKK_CODE))
							throw new KSPException(ErrorConstants.F073_errorCode, "MKK kullanıcısı tarafından girişi yapılmış işlemi onaylama yetkiniz bulunmamaktadır. ");

						if (senderMbr.equals(KSPConstants.MKK_CODE) && !createdMbr.equals(KSPConstants.MKK_CODE))
							throw new KSPException(ErrorConstants.F074_errorCode, "MKK kullanıcısı tarafından girişi yapılmamış işlemi onaylama yetkiniz bulunmamaktadır. ");

						spin.put("MBR_ID", inBag.get("BANKRUPT", i, "MBR_ID").toString());
						spin.put("REF_NO", inBag.get("BANKRUPT", i, "REF_NO").toString());
						spin.put("ORDER_INDEX", i);

						if (iflasTip.equals("BANKRUPT"))
							IF10.bankruptProcess(spin);
						else if (iflasTip.equals("REMOVE"))
							IF12.bankruptRemoveProcess(spin);
						else if (iflasTip.equals("CLOSE"))
							IF14.bankruptCloseProcess(spin);
						else if (iflasTip.equals("CANCEL_CLOSED"))
							IF16.bankruptCancelClosedProcess(spin);
					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}
				}
			}
			createScreenMessage(outBag, "işleminiz " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile başarılı bir şekilde gerçekleştirilmiştir");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}