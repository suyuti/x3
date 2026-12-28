/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.ArrayList;
import java.util.Arrays;

import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.TH132;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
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
import tr.com.mkk.ksp.core.util.SPUtil;

public class TH132AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH132_GET_QUALIFY_INVS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH132_GET_QUALIFY_INVS)
	public static CSBag processOrder_GET_QUALIFY_INVS(CSBag inBag) throws CSException {
		CSBag outBag;
		SP spIn = new SP();
		try {
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			spIn.put("ACC_NO", inBag.get("ACC_NO").toString());
			spIn.put("STATUS_CODE", inBag.get("STATUS_CODE").toString());
			spIn.put("QUALIFICATION_STAT", inBag.get("QUALIFICATION_STAT").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			SP out = ServiceExecuter.execute(spIn);

			for (int i = 0; i < out.getSize("LIST"); i++) {
				if (out.getAsString("LIST", i, "GERCEK_TUZEL").equals(KIMLIK_GERCEK)) {
					out.put("LIST", i, "TITLE", out.getAsString("LIST", i, "FIRST_NAME") + " " + out.getAsString("LIST", i, "LAST_NAME"));
				}
				spIn.put("LIST", i, "INV_OID", out.getAsString("LIST", i, "INV_OID"));
			}

			outBag = SPUtil.copySPIntoCSBag(out);
			outBag.copyTo(inBag);

			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS_BY_ACC_NO);
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(spIn));
			outBag.copyTo(inBag);

		}
		catch (Exception e) {
			handleException(e);
		}
		return addMbrIdandAccNo(inBag);
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH132_ENTRY_QUALIFY_INVS)
	public static CSBag processOrder_ENTRY_QUALIFY_INVS(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String purpose = inBag.get("PURPOSE").toString();
			String userCode = inBag.get("SENDER").toString();
			String mbrID = inBag.get("MBR_ID").toString();

			/*
			 * MY04 Mesaj gönderen kullanıcının yetkisi mesaj bazında KULLANICI MESAJ YETKİ listesinden kontrol edilir.
			 */
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının bu işleme yetkisi olmalıdır.");
			}
			SP spIn = createMessage(inBag, KSPConstants.HESAP, purpose);
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			spIn.put("ACC_NO", inBag.get("ACC_NO").toString());
			validate_ENTRY_QUALIFY_INVS(spIn);

			SPUtil.copyCSBagIntoSP(inBag, spIn);
			for (int j = 0; j < spIn.getSize("TABLE"); j++) {
				if (spIn.get("TABLE", j, "SELECT").toBoolean()) {
					/*
					 * qualified_invs listesine üye, hesap, sicil, giriş mesaj id si ile birlikte nitelik durum kodu GR olan kayıt yaratılır.
					 */
					spIn.put("MBR_ID", spIn.getAsString("TABLE", j, "MBR_ID"));
					spIn.put("MBR_ACC_NO", spIn.existsKey("TABLE", j, "MBR_ACC_NO") ? spIn.getAsString("TABLE", j, "MBR_ACC_NO") : "");
					spIn.put("REG_NO", spIn.getAsString("TABLE", j, "REG_NO"));
					spIn.put("QUALIFICATION_STAT", spIn.getAsString("QUALIFICATION_STAT"));
					spIn.setServiceName(MksServiceEnum.ACCOUNT_ENTRY_QUALIFY_INVS);
					ServiceExecuter.execute(spIn);
				}
			}
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH132_DELETE_ENTRY_QUALIFY_INVS)
	public static CSBag processOrder_DELETE_ENTRY_QUALIFY_INVS(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String userCode = inBag.get("SENDER").toString();
			String mbrID = inBag.get("MBR_ID").toString();

			/*
			 * MY04 Mesaj gönderen kullanıcının yetkisi mesaj bazında KULLANICI MESAJ YETKİ listesinden kontrol edilir.
			 */
			SP spIn = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
			        AccountConstants.PURPOSE_NEW_DELETE_QUALIFY_INVS);
			if (spIn.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının bu işleme yetkisi olmalıdır.");
			}
			spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_NEW_DELETE_QUALIFY_INVS);
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			validate_DELETE_QUALIFY_INVS(spIn);

			/*
			 * qualified_invs listesine üye, hesap, sicil, silme giriş mesaj id si ile birlikte nitelik durum kodu SG olarak güncellenir.
			 */
			spIn.put("STATUS_CODE", QUALIFY_INVS_SILME_GIRIS);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_QUALIFY_INVS);
			SP spOut = ServiceExecuter.execute(spIn);

			/*
			 * Kullanıcının "Nitelikli Yatırımcı Silme Onay" (ACCEPT_DELETE_QUALIFY_INVS) yetkisi var ise kayıt onaylanmaya çalışılır.
			 */
			SP authApprove = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
			        AccountConstants.PURPOSE_ACCEPT_NEW_DELETE_QUALIFY_INVS);
			if (!authApprove.isEmpty()) {
				outBag = SPUtil.copySPIntoCSBag(spOut);
				TH134AU.processOrder_APPROVE_DELETE_QUALIFY_INVS(inBag);
			}
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static void validate_ENTRY_QUALIFY_INVS(SP spIn) throws CSException, KSPException, Exception {
		boolean anyRowSelected = false;
		for (int i = 0; i < spIn.getSize("TABLE"); i++) {

			if (spIn.get("TABLE", i, "SELECT").toBoolean())
				anyRowSelected = true;
		}

		if (!anyRowSelected)
			ExceptionHandler.throwCSException("Hesap - Yatırımcı Bilgileri tablosundan en az bir kayıt seçilmelidir.");

		if (spIn.get("QUALIFICATION_STAT").toString().isEmpty())
			ExceptionHandler.throwCSException("Ekleme yapılırken Nitelik Durumu Giriniz.");
		
		for (int i = 0; i < spIn.getSize("TABLE"); i++) {
			if (spIn.get("TABLE", i, "SELECT").toBoolean()) {
				if (TH132.checkHasInvestorQualificationStat(spIn.get("TABLE", i, "INV_OID").toString(), new ArrayList<>(Arrays.asList("Y", "G"))))
					throw new KSPException(TM742_errorCode, "Sicil niteliklidir, nitelikli sicil girişi yapılamaz.");
			}
		}

		for (int i = 0; i < spIn.getSize("TABLE"); i++) {
			if (spIn.get("TABLE", i, "SELECT").toBoolean()) {
				spIn.put("INV_OID", spIn.get("TABLE", i, "INV_OID").toString());
				spIn.put("MEMBER_ID", spIn.get("TABLE", i, "MBR_ID").toString());
				spIn.put("STATUS_CODE", QUALIFY_INVS_GIRIS);
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
				SP out = ServiceExecuter.execute(spIn);

				if (out.getSize("TABLE") > 0)
					throw new KSPException(TM741_errorCode,
					        "Giriş işlemi için Üye+Hesap+Sicil bazında nitelikli yatırımcı tablosunda GR durumunda kayıt olmamalıdır.");
			}
		}

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			for (int i = 0; i < spIn.getSize("TABLE"); i++) {
				if (spIn.get("TABLE", i, "SELECT").toBoolean()) {
					Investor investor = null;
					investor = session.get(Investor.class, spIn.get("TABLE", i, "INV_OID").toString());

					if (null == investor)
						throw new KSPException(Y123_errorCode, "	 Sicil Numarası INVESTORS Listesinde tanımlı olmalıdır.");

					if (investor.getInvStat().equals(PASIF))
						throw new KSPException(Y124_errorCode, "Sicil Numarasının Statusu P- Pasif olmamalıdır. ");
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
	}

	public static void validate_DELETE_QUALIFY_INVS(SP spIn) throws CSException, KSPException {
		boolean anyRowSelected = false;
		for (int i = 0; i < spIn.getSize("TABLE"); i++) {

			if (spIn.get("TABLE", i, "SELECT").toBoolean())
				anyRowSelected = true;
		}

		if (!anyRowSelected)
			ExceptionHandler.throwCSException("Nitelikli Yatırımcı-Hesap  Bilgileri tablosundan en az bir kayıt seçilmelidir.");

		for (int i = 0; i < spIn.getSize("TABLE"); i++) {
			if (spIn.get("TABLE", i, "SELECT").toBoolean()) {
				spIn.put("INV_OID", spIn.get("TABLE", i, "INV_OID").toString());
				spIn.put("MEMBER_ID", spIn.get("TABLE", i, "MBR_ID").toString());
				spIn.put("DELETE_MEMBER_ID_OID", spIn.get("SENDER_MEMBER_OID").toString());
				spIn.put("STATUS_CODE", QUALIFY_INVS_SILME_GIRIS);

				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
				SP out = ServiceExecuter.execute(spIn);

				if (out.getSize("TABLE") > 0)
					throw new KSPException(TM743_errorCode,
					        "Silme işlemi için Üye+Sicil bazında nitelikli yatırımcı tablosunda SG durumunda kayıt olmamalıdır.");
			}
		}

		for (int i = 0; i < spIn.getSize("TABLE"); i++) {
			if (spIn.get("TABLE", i, "SELECT").toBoolean()) {
				spIn.put("INV_OID", spIn.get("TABLE", i, "INV_OID").toString());
				spIn.put("MEMBER_ID", spIn.get("TABLE", i, "MBR_ID").toString());
				spIn.put("STATUS_CODE", QUALIFY_INVS_GIRIS_ONAY);
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
				SP out = ServiceExecuter.execute(spIn);

				if (out.getSize("TABLE") < 0)
					throw new KSPException(TM744_errorCode,
					        "Silme işlemi için Sicil bazında nitelikli yatırımcı tablosunda ON durumunda kayıt olmalıdır. ");
			}
		}
	}

	private static CSBag addMbrIdandAccNo(CSBag bag) throws CSException {

		for (int i = 0; i < bag.getSize("LIST"); i++) {
			bag.put("LIST", i, "MBR_ID", bag.get("MEMBER_ID").toString());
			bag.put("LIST", i, "MBR_ACC_NO", bag.get("ACC_NO").toString());
		}

		return bag;
	}
}