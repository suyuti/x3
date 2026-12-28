package tr.com.mkk.ksp.collateral.internal;

import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.collateral.orm.PlBatch;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * 
 * @author memek
 *
 */
public class RT1020ValidateUtil implements ErrorConstants {

	private HashMap<String, String> memberCache = new HashMap<String, String>();
	private HashMap<String, String> subAccAuthCache = new HashMap<String, String>();
	private HashMap<String, String> investorCache = new HashMap<String, String>();
	private HashMap<String, String> subAccCache = new HashMap<String, String>();
	private HashMap<String, String> accCache = new HashMap<String, String>();

	public SP validatePlBatchEntity(PlBatch rtItem) throws KSPException {
		SP validatorSP = new SP();

		try {
			String fromMemberCode = rtItem.getFromMbrCode();
			String toMemberCode = rtItem.getToMbrCode();
			String toSubAccNo = rtItem.getToSubAcc();
			String fromSubAccNo = rtItem.getFromSubAcc();
			String msgFuncOid = rtItem.getMsgFuncOid();
			String sender = rtItem.getSender();
			String opType = rtItem.getOpType();
			String userType = rtItem.getUserType();
			String valorDate = rtItem.getValorDate();
			String plSendAccNo = rtItem.getFromAcc();
			String toAccNo = rtItem.getToAcc();

			String plCustodyAccNo;
			String fromSubAccOid;
			String toSubAccOid;
			String memberResult;
			String[] memberResultList;

			// Gönderen alt hesap kontrolu
			fromSubAccOid = validateSubAccountWtCache(fromSubAccNo);
			validatorSP.put("FROM_SUB_ACC_OID", fromSubAccOid);

			// Saklamacı alt hesap kontrolu
			toSubAccOid = validateSubAccountWtCache(toSubAccNo);
			validatorSP.put("TO_SUB_ACC_OID", toSubAccOid);

			String iOrO = (fromMemberCode.equals(toMemberCode) ? "I" : "O");

			// Alt hesap yetki kontrolü
			validateSubAccAuthWtCache(msgFuncOid, fromSubAccOid, toSubAccOid, iOrO);

			// Gönderen Üye Kontrolü
			memberResult = validateMemberWtCache(userType, opType, fromMemberCode, KSPConstants.SENDER);
			memberResultList = memberResult.split(",");
			if (memberResultList.length == 2) {
				validatorSP.put("FROM_MBR_OID", memberResultList[0]);
				validatorSP.put("FROM_MBR_TYPE", memberResultList[1]);
			}

			// Saklamacı Üye kontrolü
			memberResult = validateMemberWtCache(userType, opType, toMemberCode, KSPConstants.RECEIVER);
			memberResultList = memberResult.split(",");
			if (memberResultList.length == 2) {
				validatorSP.put("TO_MBR_OID", memberResultList[0]);
				validatorSP.put("TO_MBR_TYPE", memberResultList[1]);
			}

			// İşlem yapabilme yetkisi kontrol ediliyor.
			checkAccessControlWtCache(sender, fromMemberCode, opType);

			plCustodyAccNo = "";
			if (toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				plCustodyAccNo = toAccNo;
			else if (toSubAccNo.equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
				plCustodyAccNo = plSendAccNo;

			// Gönderen hesap kontrolleri (fromMemberCode, plSendAccNo)
			validatorSP.put("MKK_RT_FROM_ACC_OID",
					validateAccountWtCache(userType, opType, fromMemberCode, plSendAccNo, opType.equals(CollateralConstants.RT_CIKIS)));

			// Alan hesap kontrolleri (toMemberCode, plCustodyAccNo)
			validatorSP.put("MKK_RT_TO_ACC_OID",
					validateAccountWtCache(userType, opType, toMemberCode, plCustodyAccNo, opType.equals(CollateralConstants.RT_GIRIS)));
			validatorSP.put("MKK_RT_TO_ACCOUNT", plCustodyAccNo);

			// Alan Hesabı Kontrol İşlemleri (toMemberCode, toAccNo)
			validatorSP.put("MKK_RT_PL_RCV_ACC_OID", validateAccountWtCache(userType, CollateralConstants.RT_GIRIS, toMemberCode, toAccNo, true));
			validatorSP.put("MKK_RT_PL_RCV_ACCOUNT", toAccNo);

			// Alan hesap yatırımcı kontrolu
			if (!validateInvestorWtCache(toMemberCode, plCustodyAccNo))
				throw new KSPException(Y134_errorCode, "Saklama Hesabının MKK Sicil Numarası Olmalıdır.!");

			// Gönderen hesap yatırımcı kontrolu
			if (!validateInvestorWtCache(fromMemberCode, plSendAccNo))
				throw new KSPException(Y133_errorCode, "Saklama Hesabının MKK Sicil Numarası Olmalıdır.!");

			// Alan hesap yatırımcı kontrolu
			if (!validateInvestorWtCache(toMemberCode, toAccNo))
				throw new KSPException(Y133_errorCode, "Alan Yatırımcı Hesabının MKK Sicil Numarası Olmalıdır!.");

			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır!.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return validatorSP;
	}

	// Validators with cache
	private String validateAccountWtCache(String userType, String opType, String memberID, String accNo, boolean isReceiver) throws KSPException {
		String searchStr = userType + opType + memberID + accNo + isReceiver;
		String accOid;
		if (accCache.containsKey(searchStr)) {
			String[] accountResult = accCache.get(searchStr).toString().split(",");
			if (accountResult[0].equalsIgnoreCase("notOK")) {
				throw new KSPException(accountResult[1]);
			}
			else {
				return accountResult[1];
			}
		}
		else {
			try {
				accOid = validateAccount(userType, opType, memberID, accNo, isReceiver);
				accCache.put(searchStr, "OK" + "," + accOid);
				return accOid;
			}
			catch (KSPException e) {
				accCache.put(searchStr, "notOK" + "," + e.getCode());
				throw e;
			}
		}
	}

	private boolean validateInvestorWtCache(String memberID, String accNo) throws KSPException {
		String strToSearch = memberID + "+" + accNo;
		if (investorCache.containsKey(strToSearch)) {
			String[] correspondingStr = investorCache.get(strToSearch).toString().split(",");
			if (correspondingStr[0].equals("notOK")) {
				throw new KSPException(correspondingStr[1]);
			}
			else
				return StringUtils.equals(correspondingStr[0], "EXISTS");
		}
		else {
			try {
				boolean isInvestorExists = validateInvestor(memberID, accNo);
				investorCache.put(strToSearch, (isInvestorExists ? "EXISTS" : "NOT_EXISTS"));
				return isInvestorExists;
			}
			catch (KSPException e) {
				investorCache.put(strToSearch, "notOK" + "," + e.getCode());
				throw e;
			}
		}
	}

	private String validateSubAccountWtCache(String subAccNo) throws KSPException {
		String subAccOid;
		if (subAccCache.containsKey(subAccNo)) {
			String[] subAccResult = subAccCache.get(subAccNo).toString().split(",");
			if (subAccResult[0].equalsIgnoreCase("notOK")) {
				throw new KSPException(subAccResult[1]);
			}
			else {
				return subAccResult[1];
			}
		}
		else {
			try {
				subAccOid = validateSubAccount(subAccNo);
				subAccCache.put(subAccNo, "OK" + "," + subAccOid);
				return subAccOid;
			}
			catch (KSPException e) {
				subAccCache.put(subAccNo, "notOK" + "," + e.getCode());
				throw e;
			}
		}
	}

	private String validateMemberWtCache(String userType, String opType, String memberID, String sendOrReceive) throws KSPException {
		if (memberCache.containsKey(memberID)) {
			String[] memberResult = memberCache.get(memberID).toString().split(",");
			if (memberResult[0].equalsIgnoreCase("notOK")) {
				throw new KSPException(memberResult[1]);
			}
			else {
				return memberResult[1] + "," + memberResult[2];
			}
		}
		else {
			try {
				SP memberResutlSp = validateMember(userType, opType, memberID, sendOrReceive);
				memberCache.put(memberID, "OK" + "," + memberResutlSp.getAsString("MBR_OID") + "," + memberResutlSp.getAsString("MBR_CLASS_CODE"));
				return memberResutlSp.getAsString("MBR_OID") + "," + memberResutlSp.getAsString("MBR_CLASS_CODE");

			}
			catch (KSPException e) {
				memberCache.put(memberID, "notOK" + "," + e.getCode());
				throw e;
			}
		}
	}

	private void validateSubAccAuthWtCache(String msgFuncOid, String fromSubAccOid, String toSubAccOid, String iOrO) throws KSPException {
		String strToSearch = msgFuncOid + "+" + fromSubAccOid + "+" + toSubAccOid + "+" + iOrO;
		if (subAccAuthCache.containsKey(strToSearch)) {
			String[] correspondingStr = subAccAuthCache.get(strToSearch).toString().split(",");
			if (correspondingStr[0].equalsIgnoreCase("notOK")) {
				throw new KSPException(correspondingStr[1]);
			}
		}
		else {
			try {
				validateSubAccAuth(msgFuncOid, fromSubAccOid, toSubAccOid, iOrO);
				subAccAuthCache.put(strToSearch, "OK");
			}
			catch (KSPException e) {
				subAccAuthCache.put(strToSearch, "notOK" + "," + e.getCode());
				throw e;
			}
		}
	}

	private void checkAccessControlWtCache(String userCode, String memberID, String opType) throws KSPException {
		String strToSearch = userCode + "+" + memberID + "+" + opType;
		if (investorCache.containsKey(strToSearch)) {
			String[] correspondingStr = investorCache.get(strToSearch).toString().split(",");
			if (correspondingStr[0].equals("notOK")) {
				throw new KSPException(correspondingStr[1]);
			}
		}
		else {
			try {
				checkAccessControl(userCode, memberID, opType);
				investorCache.put(strToSearch, "OK");
			}
			catch (KSPException e) {
				investorCache.put(strToSearch, "notOK" + "," + e.getCode());
				throw e;
			}
		}
	}

	// Validators
	private static String validateAccount(String userType, String opType, String memberID, String accNo, boolean isReceiver) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		tempSp.put("USER_TYPE", userType);
		tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);

		if (opType.equals(CollateralConstants.RT_GIRIS))
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
		else
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);

		if (isReceiver)
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
		else
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

		tempSp.put("MEMBER_ID", memberID);
		tempSp.put("ACC_NO", accNo);
		tempSp = ServiceExecuter.execute(tempSp);

		return tempSp.getAsString("ACC_OID");
	}

	private boolean validateInvestor(String memberID, String accNo) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		tempSp.put("MEMBER_ID", memberID);
		tempSp.put("ACC_NO", accNo);
		tempSp = ServiceExecuter.execute(tempSp);

		return !tempSp.isEmpty();
	}

	private static String validateSubAccount(String subAccNo) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		tempSp.put("subAccCode", subAccNo);
		tempSp = ServiceExecuter.execute(tempSp);

		return tempSp.getAsString("subAccOid");
	}

	private static SP validateMember(String userType, String opType, String memberID, String sendOrReceive) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		tempSp.put("USER_TYPE", userType);
		tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);

		if (opType.equals(CollateralConstants.RT_GIRIS))
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
		else
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);

		tempSp.put("SEND_OR_RECEIVE", sendOrReceive);
		tempSp.put("MEMBER_ID", memberID);

		return ServiceExecuter.execute(tempSp);
	}

	private void validateSubAccAuth(String msgFuncOid, String fromSubAccOid, String toSubAccOid, String iOrO) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_IS_SUB_ACC_AUTH_DEFINED);
		tempSp.put("MSG_FUNC_OID", msgFuncOid);
		tempSp.put("SEND_SUB_ACC_OID", fromSubAccOid);
		tempSp.put("RCV_SUB_ACC_OID", toSubAccOid);
		tempSp.put("IN_OUT_FLAG", iOrO);

		ServiceExecuter.execute(tempSp);
	}

	private void checkAccessControl(String userCode, String memberID, String opType) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		tempSp.put("USER_CODE", userCode);
		tempSp.put("MBR_ID", memberID);
		tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
		if (opType.equals(CollateralConstants.RT_GIRIS))
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
		else
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);

		tempSp = ServiceExecuter.execute(tempSp);

		if (tempSp.isEmpty())
			throw new KSPException(MY04_errorCode);
	}
}