/*
 * Created on 03.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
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
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.InstructionAuth;

/**
 * @author bsavurur, msurav, cparlak
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class KT82AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT82_LOAD_TRANSFER_PRIVILAGES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT82_LOAD_TRANSFER_PRIVILAGES)
 public static CSBag loadTransferPrivilages(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			String uyeKodu = inBag.get("GONDEREN_UYE") != null ? inBag.get("GONDEREN_UYE").toString() : "";
			List list = TransferUtil.getInstructionAuths(inBag.get("USER_CODE").toString(), uyeKodu);
			Iterator iter = list.iterator();
			int index = 0;
			while (iter.hasNext()) {
				InstructionAuth tmp = (InstructionAuth) iter.next();

				SP rcvSp = new SP();
				SP sdrSP = new SP();
				sdrSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				sdrSP.put("OID", tmp.getSdrMemberIdOid());
				sdrSP = ServiceExecuter.execute(sdrSP);
				outBag.put("YETKILER", index, "SENDERMEMBER", sdrSP.getAsString("MBR_ID"));
				outBag.put("YETKILER", index, "SENDERMEMBERNAME", sdrSP.getAsString("MBR_TITLE"));

				rcvSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				rcvSp.put("OID", tmp.getRcvMemberIdOid());
				rcvSp = ServiceExecuter.execute(rcvSp);
				if (rcvSp.existsKey("MBR_ID")) {
					outBag.put("YETKILER", index, "RECEIVERMEMBER", rcvSp.getAsString("MBR_ID"));
					outBag.put("YETKILER", index, "RECEIVERMEMBERNAME", rcvSp.getAsString("MBR_TITLE"));
				}
				++index;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT82_REVOKE_TRANSFER_PRIVILAGE)
 public static CSBag revokeTransferPrivilage(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		transferPrivilageValidattion(inBag);
		try {
			SP spin = new SP();
			spin.putAll(createMessage(inBag, KSPConstants.KIYMET_TRANSFER, TransferConstants.PURPOSE_REVOKE_TRANSFER_PRIVILAGE));

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")) {

					if (inBag.get("TABLE", i, "SENDERMEMBER") == null || inBag.get("TABLE", i, "SENDERMEMBER").toString().equals("")) {
						ExceptionHandler.throwCSException("Seçilen satır geçerli bir satır olmalıdır.");
					}
					spin.setServiceName(MksServiceEnum.TRANSFER_REVOKE_TRANSFER_PRIVILAGE);
					spin.put("KULLANICIADI", inBag.get("KULLANICI_KODU").toString());
					spin.put("GONDERENUYE", inBag.get("TABLE", i, "SENDERMEMBER").toString());
					spin.put("ALANUYE", inBag.get("TABLE", i, "RECEIVERMEMBER").toString());
					spin.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
					spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
					spin.put("ORDER_INDEX", i + 1);
					ServiceExecuter.execute(spin);
				}
			}

		}
		catch (KSPException e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT82_GRANT_TRANSFER_PRIVILAGE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT82_GRANT_TRANSFER_PRIVILAGE)
 public static CSBag grantTransferPrivilage(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		transferPrivilageValidattion(inBag);

		SP spin = new SP();
		StringBuilder errMsg = new StringBuilder();

		try {

			SP userCodeSP = new SP();
			userCodeSP.put("USER_CODE", inBag.get("KULLANICI_KODU").toString());
			userCodeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userCodeSP = ServiceExecuter.execute(userCodeSP);

			SP senderUserSP = new SP();
			senderUserSP.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);

			if (!userCodeSP.existsKey("USER_OID")) {
				throw new KSPException(ErrorConstants.MY12_errorCode, "kullanıcı kodu tanımlı olmalıdır");
			}

			if (!senderUserSP.existsKey("USER_OID")) {
				throw new KSPException(ErrorConstants.MY12_errorCode, "Gönderen kullanıcı kodu tanımlı olmalıdır");
			}
			if (!senderUserSP.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
				SP privilage = new SP();
				privilage.put("USER_CODE", inBag.get("KULLANICI_KODU").toString());
				privilage.put("MBR_ID", inBag.get("GONDEREN_UYE").toString());
				privilage.put("MSG_TYPE", KSPConstants.KIYMET_TRANSFER);
				privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER);
				privilage = ServiceExecuter.execute(privilage);

				if (!privilage.get("HAS_AUTH").toBoolean()) {
					throw new KSPException(ErrorConstants.MY28_errorCode, "kullanıcı aynı üyede olmalı");
				}

			}
			SP senderSp = new SP();
			senderSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			senderSp.put("MEMBER_ID", inBag.get("GONDEREN_UYE").toString());
			senderSp = ServiceExecuter.execute(senderSp);
			if (!senderSp.existsKey("MBR_OID")) {
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen üye kodu tanımlı olmalıdır");
			}

			SP msgType = new SP();
			msgType.put("MSG_TYPE", KSPConstants.KIYMET_TRANSFER);
			msgType.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
			msgType = ServiceExecuter.execute(msgType);

			if (!msgType.existsKey("MSG_TYPE_OID")) {
				throw new KSPException(ErrorConstants.MF09_errorCode, "", new String[] { KSPConstants.KIYMET_TRANSFER });
			}
			spin.put("MSG_TYPE_OID", msgType.getAsString("MSG_TYPE_OID"));
			spin.put("MBR_OID", senderSp.getAsString("MBR_OID"));
			spin.put("USER_OID", userCodeSP.getAsString("USER_OID"));

		}
		catch (KSPException e) {
			handleException(e);
		}
		spin.putAll(createMessage(inBag, KSPConstants.KIYMET_TRANSFER, TransferConstants.PURPOSE_GRANT_TRANSFER_PRIVILAGE));

		if (inBag.get("IS_ALL_SELECTED").toString().equals("1")) {
			SP allMemSP = new SP();
			allMemSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ALL_MEMBERS);

			try {
				allMemSP = ServiceExecuter.execute(allMemSP);

			}
			catch (KSPException e) {
				handleException(e);
			}
			String alanUye = "";
			for (int i = 0; i < allMemSP.getSize("LIST"); i++) {
				try {
					spin.setServiceName(MksServiceEnum.TRANSFER_GRANT_TRANSFER_PRIVILAGE);
					spin.put("ORDER_INDEX", i + 1);
					spin.put("KULLANICIADI", inBag.get("KULLANICI_KODU").toString());
					spin.put("GONDERENUYE", inBag.get("GONDEREN_UYE").toString());
					spin.put("ALANUYE", allMemSP.getAsString("LIST", i, "MBR_ID"));
					alanUye = allMemSP.getAsString("LIST", i, "MBR_ID");
					spin.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
					spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

					ServiceExecuter.executeInNewTx(spin);
				}
				catch (KSPException e) {
					TransferUtil.call_NOTIFICATION(spin, spin.getAsString("ORDER_INDEX"),
							e.getCode(),
							e.getMessage());
					errMsg.append(alanUye + " ");
					errMsg.append(e.getLocalizedMessage() + "\n");
				}

			}
		}
		else {
			spin.setServiceName(MksServiceEnum.TRANSFER_GRANT_TRANSFER_PRIVILAGE);
			spin.put("ORDER_INDEX", "1");
			spin.put("KULLANICIADI", inBag.get("KULLANICI_KODU").toString());
			spin.put("GONDERENUYE", inBag.get("GONDEREN_UYE").toString());
			spin.put("ALANUYE", inBag.get("ALAN_UYE").toString());
			spin.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spin.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			try {
				ServiceExecuter.execute(spin);
			}
			catch (KSPException e) {
				handleException(e);
			}
		}

		if (errMsg.length() > 0) {
			outBag.put("CORE_MESSAGE", errMsg.toString());
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}

		return outBag;
	}

	public static void transferPrivilageValidattion(CSBag inBag) throws CSException {
		if (inBag.get("KULLANICI_KODU") == null || inBag.get("KULLANICI_KODU").toString().equals(""))
			ExceptionHandler.throwCSException("Kullanıcı kodu boş olamaz.");

		if (inBag.get("GONDEREN_UYE") == null || inBag.get("GONDEREN_UYE").toString().equals(""))
			ExceptionHandler.throwCSException("Kullanıcı kodu boş olamaz.");

	}
}
