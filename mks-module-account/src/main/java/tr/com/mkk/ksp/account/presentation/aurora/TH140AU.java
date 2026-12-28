/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author tyildirim
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH140AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE : MKK_TH140_LIST_JOINT_DECLARATION_ENTRIES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH140_LIST_JOINT_DECL_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH140_LIST_JOINT_DECL_ENTRY)
 public static CSBag processOrder_LIST_JOINT_DECL_ENTRY(CSBag inBag) throws CSException {
		CSBag outBag;
		SP spIn = new SP();
		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_LIST_JOINT_ENTRIES);
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(spIn));
			outBag.copyTo(inBag);

		}
		catch (Exception e) {
			handleException(e);
		}
		return inBag;
	}

	/**
	 * SERVICE : MKK_TH140_APPROVE_REMOVE_JOINT_DECL_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH140_APPROVE_REMOVE_JOINT_DECL_ENTRY)
 public static CSBag processOrder_APPROVE_REMOVE_JOINT_DECL_ENTRY(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			/** Yetki kontrolü yapılıyor */
			if (!AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP,
					AccountConstants.PURPOSE_APPROVE_REMOVE_JOINT_DECL_ENTRY)
					.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode,
						"Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_APPROVE_REMOVE_JOINT_DECL_ENTRY);
			validate_JOINT_DECL_ENTRY(inBag);
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_REMOVE_JOINT_DECLARATION_ENTRIES);
			ServiceExecuter.execute(spIn);
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH140_CANCEL_REMOVE_JOINT_DECL_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH140_CANCEL_REMOVE_JOINT_DECL_ENTRY)
 public static CSBag processOrder_CANCEL_REMOVE_JOINT_DECL_ENTRY(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			/** Yetki kontrolü yapılıyor */
			if (!AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_REMOVE_JOINT_DECL_ENTRY)
					.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode,
						"Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_REMOVE_JOINT_DECL_ENTRY);
			validate_JOINT_DECL_ENTRY(inBag);

			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_REMOVE_JOINT_DECLARATION_ENTRIES);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH140_APPROVE_JOINT_DECL_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH140_APPROVE_JOINT_DECL_ENTRY)
 public static CSBag processOrder_APPROVE_JOINT_DECL_ENTRY(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();

		String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
		String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

		SP spOut = null;
		try {
			// mesajın ms128 a gönderilmesi
			if (inBag.existsBagKey("TH138")) {
				/** Yetki kontrolü yapılıyor */
				if (!AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP,
						AccountConstants.PURPOSE_TH138_ADD_GRCA_JOINT_DECL_ENTRY)
						.existsKey("AUTH_ID_OID")) {
					throw new KSPException(ErrorConstants.MY04_errorCode,
							"Mesajı gönderenin ilgili kurumdan yetkisi yok");
				}
				spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH138_ADD_GRCA_JOINT_DECL_ENTRY);
			}
			else {
				if (!AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP,
						AccountConstants.PURPOSE_APPROVE_JOINT_DECL_ENTRY)
						.existsKey("AUTH_ID_OID")) {
					throw new KSPException(ErrorConstants.MY04_errorCode,
							"Mesajı gönderenin ilgili kurumdan yetkisi yok");
				}
				spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_APPROVE_JOINT_DECL_ENTRY);
			}
			validate_JOINT_DECL_ENTRY(inBag);

			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_JOINT_DECLARATION_ENTRIES);
			spOut = ServiceExecuter.execute(spIn);
			if (inBag.existsBagKey("TH138")) {
				String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
				String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
				SP authApprove = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP,
						AccountConstants.PURPOSE_APPROVE_REMOVE_JOINT_DECL_ENTRY);
				if (!authApprove.isEmpty()) {
					try {
						spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_APPROVE_REMOVE_JOINT_DECL_ENTRY);
						spIn.putAll(spOut);
						spIn.put("SORGU_TIPI", "SICIL_NO");
						spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
						spIn.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_REMOVE_JOINT_DECLARATION_ENTRIES);
						ServiceExecuter.execute(spIn);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
				}
			}
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH140_CANCEL_JOINT_DECL_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH140_CANCEL_JOINT_DECL_ENTRIES)
 public static CSBag processOrder_CANCEL_JOINT_DECL_ENTRY(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			/** Yetki kontrolü yapılıyor */
			if (!AccountUtil
					.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_JOINT_DECL_ENTRY)
					.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode,
						"Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}
			// mesajın ms128 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_JOINT_DECL_ENTRY);
			validate_JOINT_DECL_ENTRY(inBag);

			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_JOINT_DECLARATION_ENTRIES);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static void validate_JOINT_DECL_ENTRY(CSBag csBag) throws CSException, KSPException {
		boolean anyRowSelected = false;
		for (int i = 0; i < csBag.getSize("TABLE"); i++) {

			if (csBag.get("TABLE", i, "CHK").toBoolean())
				anyRowSelected = true;
		}

		if (!anyRowSelected)
			ExceptionHandler.throwCSException("Tablodan en az bir kayıt seçilmelidir.");
	}
}
