package tr.com.mkk.ksp.rightusing.kap;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANGE_SP;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.enums.CudOperations;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class KAPHKWS {

	@MksService(serviceName = MksServiceEnum.KAP4_HK_WS_HANDLER)
	public SP dispatcher(SP spIn) throws KSPException {
		AtomicBoolean byPassExists = new AtomicBoolean(false); // For call by reference

		try {
			String[] purposes = spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES).split(KSPConstants.KAP_PURPOSE_SEPERATOR);
			String eventType = spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_TYPE);
			String kapEventId = spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID);
			String senderReference = spIn.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);

			boolean makeNotif = false;

			List<RightUsingInfo> rightUsingInfoList = null;
			if (spIn.existsAndNotEmpty(KSPConstants.KAP_GENERAL_FIELD_ISIN)) {
				rightUsingInfoList = KAPHKUtils.getRuInfoList(spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_ISIN), kapEventId);

				int notifCount = 0;
				if (rightUsingInfoList.size() > 0) {
					for (RightUsingInfo rightUsingInfo : rightUsingInfoList) {

						// OL,OK,IP durumundan olan Mevcut bir kayıt güncellenmek isteniyorsa MKK için bildirim atılır.
						if (rightUsingInfo.getOpStat().equals(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI)
								|| rightUsingInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI)) {

							String purpose = RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_GERCEKLESEN_KAYIT_GUNCELLEME_MKK;
							if (StringUtils.equals(spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_CANCEL_FLAG), KSPConstants.EVET))
								purpose = RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_GERCEKLESEN_KAYIT_IPTAL_MKK;

							SP paramSP = new SP(KAPHKMapper.mapSP("", spIn, 0));
							paramSP.put(RightUsingConstants.KAP4_HK_PARAM_CAP_INC_DATE, rightUsingInfo.getCapIncDate());
							paramSP.put(RightUsingConstants.KAP4_HK_PARAM_REF_NO, rightUsingInfo.getRefNo());
							KAPHKNotifUtils.makeNotification(paramSP, purpose);
							notifCount++;
						}
					}

					if (notifCount == rightUsingInfoList.size())
						return spIn;

					makeNotif = true;
				}
			}

			List<SP> notifSPList = null;

			// Iptal Süreci
			if (spIn.existsAndNotBlank(KSPConstants.KAP_IS_CANCEL_PROCESS) && spIn.get(KSPConstants.KAP_IS_CANCEL_PROCESS).toBoolean()) {
				KAPHKCancelProcessWS.cancelProcess(KAPHKMapper.mapSPForCancelProcess(spIn));
			}
			else {
				switch (eventType) {
				case KSPConstants.KAP_EVENT_TYPE_BIST_CAPITAL_INCREASE:
					makeNotif = true;
					notifSPList = performBISTCapitalIncreaseOperations(spIn, purposes[0], byPassExists);
					break;
				case KSPConstants.KAP_EVENT_TYPE_BIST_PROFIT_SHARE:
					notifSPList = performBISTDividentOperations(spIn, rightUsingInfoList, KSPConstants.KAP4_PURPOSE_BIST_DIVIDENT, byPassExists);
					break;
				case KSPConstants.KAP_EVENT_TYPE_BIST_PROFIT_SHARE_ADVANCE:
					notifSPList = performBISTDividentOperations(spIn, rightUsingInfoList, KSPConstants.KAP4_PURPOSE_BIST_PROFIT_SHARE_ADVANCE, byPassExists);
					break;
				case KSPConstants.KAP_EVENT_TYPE_PROFIT_SHARE:
					notifSPList = performDividendOperations(spIn, rightUsingInfoList, byPassExists, KSPConstants.KAP4_PURPOSE_DIVIDEND);
					break;
				case KSPConstants.KAP_EVENT_TYPE_PROFIT_SHARE_ADVANCE:
					notifSPList = performDividendOperations(spIn, rightUsingInfoList, byPassExists, KSPConstants.KAP4_PURPOSE_PROFIT_SHARE_ADVANCE);
					break;
				case KSPConstants.KAP_EVENT_TYPE_CAPITAL_INCREASE:
					notifSPList = performCapitalIncreaseOperations(spIn, purposes, rightUsingInfoList, kapEventId, byPassExists);
					break;
				case KSPConstants.KAP_EVENT_TYPE_REMOVAL_FROM_PARTNERSHIP:
					notifSPList = performRemoveFromPartnerShipOperations(spIn, rightUsingInfoList, kapEventId, byPassExists);
					break;
				default:
					MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : Uygun mesaj islevi bulunamadigi icin islem yapilamamistir !"));
					break;
				}
			}

			if (makeNotif && notifSPList != null) {
				for (SP notifSP : notifSPList) {
					if (notifSP == null)
						continue;

					if (notifSP.existsKey(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME))
						KAPHKNotifUtils.makeNotification(notifSP, RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME_MKK);
					else if (!notifSP.existsAndNotBlank(RightUsingConstants.KAP4_HK_PARAM_KAP_OBJECT_NOT_CHANGE))
						KAPHKNotifUtils.makeNotification(notifSP, RightUsingConstants.KAP4_NOTIF_PURPOSE_KAP_GUNCELLEME_MKK);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		SP spout = new SP();
		spout.put("BY_PASS_EXISTS", byPassExists.get());

		return spout;
	}

	private static List<SP> performBISTCapitalIncreaseOperations(SP spIn, String purpose, AtomicBoolean byPassExists) throws KSPException {
		List<RightUsingInfo> rightUsingInfoList = KAPHKUtils.getRuInfoList(spIn.getAsStringNotFound(KSPConstants.KAP_GENERAL_FIELD_ISIN), spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID));
		if (rightUsingInfoList == null)
			throw new KSPException(ErrorConstants.POR05_errorCode, "Güncellenecek kayıt sistemde bulunamamaktadır.");

		String senderReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
		if (!KAPHKValidator.chechMandatoryFieldsForBIST(purpose, spIn, 0)) {
			MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : performBISTCapitalIncreaseOperations : BYPASS"));
			byPassExists.set(true);
			return null;
		}

		List<SP> notifSPlist = new ArrayList<SP>();
		SP serviceSP = new SP(KAPHKMapper.mapSP(purpose, spIn, 0));

		for (RightUsingInfo ruInfo : rightUsingInfoList) {
			serviceSP.put(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID, ruInfo.getObjid());
			notifSPlist.add(KAPHKUpdateProcessWS.updateBistProcess(serviceSP));
		}

		return notifSPlist;
	}

	private static List<SP> performBISTDividentOperations(SP spIn, List<RightUsingInfo> rightUsingInfoList, String purpose, AtomicBoolean byPassExists) throws KSPException {
		if (rightUsingInfoList == null)
			throw new KSPException(ErrorConstants.POR05_errorCode, "Güncellenecek kayıt sistemde bulunamamaktadır.");

		int installmentCount = KAPHKUtils.getIsinInstallmentCount(spIn);
		int startIndex = 0;
		if (installmentCount > 1)
			startIndex = 1;

		SP serviceSP;
		RightUsingInfo ruInfo;
		List<SP> notifSPlist = new ArrayList<SP>();
		String senderReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);

		// Pesin icin 0. kayit olarak geliyor, ancak taksitlide taksitler 1 den basliyor
		for (int installmentNo = startIndex; installmentNo < installmentCount; installmentNo++) {
			if (!KAPHKValidator.chechMandatoryFieldsForBIST(purpose, spIn, installmentNo)) {
				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : performBISTDividentOperations : BYPASS"));
				byPassExists.set(true);
				continue;
			}

			serviceSP = new SP(KAPHKMapper.mapSP(purpose, spIn, installmentNo));
			ruInfo = getRuInfoByInstallmentNo(rightUsingInfoList, installmentNo);
			serviceSP.put(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID, ruInfo.getObjid());

			notifSPlist.add(KAPHKUpdateProcessWS.updateBistProcess(serviceSP));
		}

		return notifSPlist;
	}

	private static List<SP> performDividendOperations(SP spIn, List<RightUsingInfo> rightUsingInfoList, AtomicBoolean byPassExists, String purpose) throws KSPException {

		if (spIn.existsKey(KSPConstants.KAP_GENERAL_FIELD_TYPE_OF_CASH_DIVIDEND_PAYMENT) && spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_TYPE_OF_CASH_DIVIDEND_PAYMENT).equals("ODENMEYECEK"))
			return null;

		HashMap<Integer, CudOperations> dividentOperationsMap = validateAndDetermineDividentOperations(spIn, rightUsingInfoList);
		int tempInstallmentNo;

		String senderReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);

		RightUsingInfo tempRuInfo;
		List<SP> notifSPList = new ArrayList<SP>();
		for (Map.Entry<Integer, CudOperations> dividentOperation : dividentOperationsMap.entrySet()) {

			if (dividentOperation.getValue().equals(CudOperations.BYPASS)) {
				MkkLogger.log(MkkLevel.WARN,
						senderReference.concat(" : performDividentOperations_BYPASS PURPOSE >> Purpose : " + purpose + ", Isin : " + spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN)));
				byPassExists.set(true);
				continue;
			}

			tempInstallmentNo = dividentOperation.getKey();
			tempRuInfo = getRuInfoByInstallmentNo(rightUsingInfoList, tempInstallmentNo);

			SP paramSP = null;
			SP notifSP = null;
			if (!dividentOperation.getValue().equals(CudOperations.DELETE)) {
				paramSP = new SP(KAPHKMapper.mapSP(purpose, spIn, tempInstallmentNo));

				if (tempRuInfo != null) {
					paramSP.put(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID, tempRuInfo.getObjid());
					notifSP = KAPHKMapper.mapSecRuInfoForNotif(spIn, tempRuInfo);
				}
			}
			else {
				paramSP = KAPHKMapper.mapSPForCommonParams(spIn);
			}

			switch (dividentOperation.getValue()) {
			case CREATE:
				KAPHKAddProcessWS.addProcess(paramSP);
				break;
			case UPDATE:
				notifSPList.add(putUpdateSPForNotif(notifSP, KAPHKUpdateProcessWS.updateProcess(paramSP)));
				break;
			case DELETE:
				KAPHKCancelProcessWS.deleteProcessDetail(paramSP, tempRuInfo, purpose);
				break;
			default:
				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : tanimsiz islem turu !!"));
				break;
			}
		}

		return notifSPList;
	}

	private static List<SP> performCapitalIncreaseOperations(SP spIn, String[] purposes, List<RightUsingInfo> rightUsingInfoList, String kapEventId, AtomicBoolean byPassExists) throws KSPException {
		List<String> purposeList = Arrays.asList(purposes);

		List<SP> notifSPList = new ArrayList<SP>();

		RightUsingInfo rightUsingInfo = null;
		if (rightUsingInfoList != null && rightUsingInfoList.size() > 0)
			rightUsingInfo = rightUsingInfoList.get(0);

		HashMap<String, CudOperations> detailOperationMap = validateAndDetermineCapitalIncreaseOperations(spIn, rightUsingInfo, purposeList);

		String senderReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
		String purpose;
		SP tempNotifSP = null;
		SP notifSP = null;
		String isin;
		String ruInfoObjid = "";
		if (rightUsingInfo != null) {
			notifSP = KAPHKMapper.mapSecRuInfoForNotif(spIn, rightUsingInfo);
			ruInfoObjid = rightUsingInfo.getObjid();
		}

		for (Map.Entry<String, CudOperations> detailOperation : detailOperationMap.entrySet()) {
			purpose = detailOperation.getKey();
			isin = spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_ISIN);

			if (detailOperation.getValue().equals(CudOperations.BYPASS)) {
				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : performCapitalIncreaseOperations_BYPASS >> Purpose : " + purpose + ", Isin : " + isin));
				byPassExists.set(true);
				continue;
			}

			rightUsingInfo = KAPHKUtils.getRuInfo(isin, kapEventId);
			if (rightUsingInfo != null)
				ruInfoObjid = rightUsingInfo.getObjid();

			SP paramSP = null;
			if (!detailOperation.getValue().equals(CudOperations.DELETE)) {
				paramSP = new SP(KAPHKMapper.mapSP(purpose, spIn, 0));
				paramSP.put(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID, ruInfoObjid);
			}
			else {
				paramSP = KAPHKMapper.mapSPForCommonParams(spIn);
			}

			switch (detailOperation.getValue()) {
			case CREATE:
				KAPHKAddProcessWS.addProcess(paramSP);
				break;
			case UPDATE:
				tempNotifSP = KAPHKUpdateProcessWS.updateProcess(paramSP);
				putUpdateSPForNotif(notifSP, tempNotifSP);
				break;
			case DELETE:
				KAPHKCancelProcessWS.deleteProcessDetail(paramSP, rightUsingInfo, purpose);
				break;
			default:
				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : tanimsiz islem turu !!"));
				break;
			}
		}

		notifSPList.add(notifSP);

		return notifSPList;
	}

	private static List<SP> performRemoveFromPartnerShipOperations(SP spIn, List<RightUsingInfo> rightUsingInfoList, String kapEventId, AtomicBoolean byPassExists) throws KSPException {
		String senderReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
		String purpose = KSPConstants.KAP4_PURPOSE_REMOVAL_FROM_PARTNERSHIP;

		SP notifSP = null;
		RightUsingInfo rightUsingInfo = null;
		List<SP> notifSPList = new ArrayList<SP>();

		SP paramSP = new SP(KAPHKMapper.mapSP(purpose, spIn, 0));

		if (rightUsingInfoList != null && rightUsingInfoList.size() > 0)
			rightUsingInfo = rightUsingInfoList.get(0);

		if (rightUsingInfo != null && rightUsingInfo.hasSqueezeOut()) {
			notifSP = KAPHKMapper.mapSecRuInfoForNotif(spIn, rightUsingInfo);
			paramSP.put(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID, rightUsingInfo.getObjid());
			notifSPList.add(putUpdateSPForNotif(notifSP, KAPHKUpdateProcessWS.updateProcess(paramSP)));
		}
		else {
			if (KAPHKValidator.checkMandatoryFields(spIn, purpose)) {
				MkkLogger.log(MkkLevel.WARN, senderReference.concat(" : performRemoveFromPartnershipOperations : BYPASS >> Isin : " + spIn.getAsString(RightUsingConstants.KAP4_HK_PARAM_ISIN)));
				byPassExists.set(true);
			}
			else
				KAPHKAddProcessWS.addProcess(paramSP);
		}

		return notifSPList;

	}

	private static HashMap<String, CudOperations> validateAndDetermineCapitalIncreaseOperations(SP spIn, RightUsingInfo rightUsingInfo, List<String> purposeList) throws KSPException {
		HashMap<String, CudOperations> result = new HashMap<String, CudOperations>();

		if (rightUsingInfo != null) {
			if (rightUsingInfo.hasInfoWp() && !purposeList.contains(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE))
				result.put(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE, CudOperations.DELETE);

			if (rightUsingInfo.hasInfoWop() && !purposeList.contains(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT))
				result.put(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT, CudOperations.DELETE);

			if (rightUsingInfo.hasInfoWopII() && !purposeList.contains(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE))
				result.put(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE, CudOperations.DELETE);

			if (rightUsingInfo.hasCapDecrease() && !purposeList.contains(KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE))
				result.put(KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE, CudOperations.DELETE);
		}

		for (String purpose : purposeList) {
			if (purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITH_PRICE)) {
				if (rightUsingInfo == null || !rightUsingInfo.hasInfoWp()) {
					if (KAPHKValidator.checkMandatoryFields(spIn, purpose))
						result.put(purpose, CudOperations.BYPASS);
					else
						result.put(purpose, CudOperations.CREATE);
				}
				else {
					result.put(purpose, CudOperations.UPDATE);
				}
			}
			else if (purpose.equals(KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE)) {

				spIn.putAll(KAPHKUtils.getIsinProcessSP(spIn, 0));

				purpose = "";

				// 2 oranda gelmemis ise hem ic kaynak hem de temettu icin kayit olusturulur.
				boolean allWOP = false;
				if (!((spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_DIVIDEND_RATIO)
						&& spIn.get(RightUsingConstants.KAP4_HK_PARAM_DIVIDEND_RATIO).toBigDecimalByTR().compareTo(BigDecimal.ZERO) > 0)
						||
						(spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_OTHER_RATIO)
								&& spIn.get(RightUsingConstants.KAP4_HK_PARAM_OTHER_RATIO).toBigDecimalByTR().compareTo(BigDecimal.ZERO) > 0))) {

					allWOP = true;
				}

				if (allWOP || spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_DIVIDEND_RATIO)
						&& spIn.get(RightUsingConstants.KAP4_HK_PARAM_DIVIDEND_RATIO).toBigDecimalByTR().compareTo(BigDecimal.ZERO) > 0) {
					purpose = KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_DIVIDENT;

					if (rightUsingInfo == null || !(rightUsingInfo.hasInfoWop())) {
						if (KAPHKValidator.checkMandatoryFields(spIn, purpose))
							result.put(purpose, CudOperations.BYPASS);
						else
							result.put(purpose, CudOperations.CREATE);
					}
					else {
						result.put(purpose, CudOperations.UPDATE);
					}
				}

				if (allWOP || spIn.existsKey(RightUsingConstants.KAP4_HK_PARAM_OTHER_RATIO)
						&& spIn.get(RightUsingConstants.KAP4_HK_PARAM_OTHER_RATIO).toBigDecimalByTR().compareTo(BigDecimal.ZERO) > 0) {
					purpose = KSPConstants.KAP4_PURPOSE_CAPITAL_INCREASE_WITHOUT_PRICE_FROM_INTERNAL_RESOURCE;

					if (rightUsingInfo == null || !(rightUsingInfo.hasInfoWopII())) {
						if (KAPHKValidator.checkMandatoryFields(spIn, purpose))
							result.put(purpose, CudOperations.BYPASS);
						else
							result.put(purpose, CudOperations.CREATE);
					}
					else {
						result.put(purpose, CudOperations.UPDATE);
					}
				}

				if (StringUtils.isEmpty(purpose))
					throw new KSPException(ErrorConstants.HK180_errorCode, "İç kaynaklardan veya temettüden bedelsiz oranı girilmediği için hata alınmıştır.");
			}
			else {
				purpose = KSPConstants.KAP4_PURPOSE_CAPITAL_DECREASE;

				if (rightUsingInfo == null || !rightUsingInfo.hasCapDecrease()) {
					if (KAPHKValidator.checkMandatoryFields(spIn, purpose))
						result.put(purpose, CudOperations.BYPASS);
					else
						result.put(purpose, CudOperations.CREATE);
				}
				else {
					result.put(purpose, CudOperations.UPDATE);
				}
			}
		}

		return result;
	}

	private static HashMap<Integer, CudOperations> validateAndDetermineDividentOperations(SP spIn, List<RightUsingInfo> rightUsingInfoList) throws KSPException {
		HashMap<Integer, CudOperations> result = new HashMap<Integer, CudOperations>();

		int ruInfoInstallmentNo;
		for (RightUsingInfo temRightUsingInfo : rightUsingInfoList) {
			ruInfoInstallmentNo = temRightUsingInfo.getInstallmentNo();
			if (KAPHKUtils.getIsinProcessSP(spIn, ruInfoInstallmentNo) == null)
				result.put(ruInfoInstallmentNo, CudOperations.DELETE);
		}

		int installmentCount = KAPHKUtils.getIsinInstallmentCount(spIn);
		int startIndex = 0;
		if (installmentCount > 1)
			startIndex = 1;

		RightUsingInfo tempRuInfo;
		// Pesin icin 0. kayit olarak geliyor, ancak taksitlide taksitler 1 den basliyor
		for (int installmentNo = startIndex; installmentNo < installmentCount; installmentNo++) {
			tempRuInfo = getRuInfoByInstallmentNo(rightUsingInfoList, installmentNo);
			if (tempRuInfo == null || !tempRuInfo.hasInfoDivident()) {
				if (KAPHKValidator.checkMandatoryFields(spIn, KSPConstants.KAP4_PURPOSE_DIVIDEND, installmentNo))
					result.put(installmentNo, CudOperations.BYPASS);
				else
					result.put(installmentNo, CudOperations.CREATE);
			}
			else
				result.put(installmentNo, CudOperations.UPDATE);
		}

		return result;
	}

	private static RightUsingInfo getRuInfoByInstallmentNo(List<RightUsingInfo> rightUsingInfoList, int installmentNo) {
		if (rightUsingInfoList != null && rightUsingInfoList.size() > 0) {
			int tempInstallmentNo = 0;
			for (RightUsingInfo rightUsingInfo : rightUsingInfoList) {
				if (rightUsingInfo.getInstallmentNo() != null && rightUsingInfo.getInstallmentNo() > 0)
					tempInstallmentNo = rightUsingInfo.getInstallmentNo();

				if (installmentNo == tempInstallmentNo)
					return rightUsingInfo;
			}
		}

		return null;
	}

	private static SP putUpdateSPForNotif(SP notifSP, SP updateSP) throws KSPException {
		if (notifSP == null)
			return null;

		try {
			int index = 0;
			if (notifSP.getSize(PARAM_KEY_CHANGE_SP) > 0)
				index = notifSP.getSize(PARAM_KEY_CHANGE_SP);

			if (updateSP.existsAndNotEmpty(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME)) {
				notifSP.put(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME, updateSP.getAsString(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME));
				updateSP.remove(RightUsingConstants.KAP4_HK_PARAM_KAP_ZORUNLU_ALAN_BOSA_GUNCELLEME);
			}

			notifSP.putSP(PARAM_KEY_CHANGE_SP, index, updateSP.getAsString(RightUsingConstants.MESSAGE_PURPOSE), updateSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return notifSP;
	}
}