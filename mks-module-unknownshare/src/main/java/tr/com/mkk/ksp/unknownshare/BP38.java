package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BASLANGIC_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BITIS_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRY;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.Date;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntrance;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntranceUpdate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.UnknownShare)
public class BP38 {

	/**
	 * BP38AU EKRANINDAKİ İPTAL EDİLMESİ ve GÜNCELLENMESİ İSTENEN KAYITLARIN
	 * BİLGİLERİNİ SEC_DEMATERIAL_UPDATE_ENTRIES TABLOSUNA DOLDURAN AURORA
	 * SERVİSİ
	 * 
	 * @param inBag serviceName: BP38_SAVE_DEMATERIAL_UPDATE_ENTRIES
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP38_SAVE_DEMATERIAL_UPDATE_ENTRIES)
	public SP savePhysicVirtueEntranceUpdateRequest(SP inBag) throws KSPException {
		Session session = null;
		try {
			int cancelTableSize = inBag.getSize(PARAM_KEY_CTABLE);
			int newTableSize = inBag.getSize(PARAM_KEY_NTABLE);
			BigDecimal cancelAmount = new BigDecimal(0);
			BigDecimal newAmount = new BigDecimal(0);
			BigDecimal curRatio = new BigDecimal(0);
			BigDecimal tempAmount;
			session = HibernateUtil.getSession();

			boolean runOnce = true;
			for (int i = 0; i < cancelTableSize; i++) {
				if ("1".equals(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_SELECTED))) {
					if (runOnce) {
						if (inBag.getAsString(PARAM_KEY_CTABLE, 0, PARAM_KEY_DOVIZ).equals(PARAM_KEY_TRY)) {
							curRatio = new BigDecimal(1);
						}
						else if (inBag.getAsString(PARAM_KEY_CTABLE, 0, PARAM_KEY_DOVIZ).equals("TRL")) {
							curRatio = new BigDecimal(1000000);
						}
					}
					BigDecimal startSerialNo = new BigDecimal(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_BASLANGIC_SERI_NO));
					BigDecimal endSerialNo = new BigDecimal(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_BITIS_SERI_NO));
					BigDecimal kupur = new BigDecimal(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_KUPUR));
					tempAmount = endSerialNo.subtract(startSerialNo).add(new BigDecimal("1")).multiply(kupur).divide(curRatio, 6,
							RoundingMode.UP);
					cancelAmount = cancelAmount.add(tempAmount);

				}
			}

			for (int i = 0; i < newTableSize; i++) {
				if ("1".equals(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_SELECTED))) {

					BigDecimal startSerialNo = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_BASLANGIC_SERI_NO));
					BigDecimal endSerialNo = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_BITIS_SERI_NO));
					BigDecimal kupur = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_KUPUR));
					BigDecimal amount = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, "ADET"));
					tempAmount = endSerialNo.subtract(startSerialNo).add(new BigDecimal("1")).multiply(kupur).divide(curRatio, 6,
							RoundingMode.UP);
					newAmount = newAmount.add(tempAmount);

					if (startSerialNo.compareTo(endSerialNo) > 0)
						throw new KSPException(ErrorConstants.F062_errorCode, "");

					if (tempAmount.compareTo(amount) != 0)
						throw new KSPException(ErrorConstants.F063_errorCode, "");

					if (amount.compareTo(new BigDecimal(0)) < 1)
						throw new KSPException(ErrorConstants.TM369_errorCode, "");

					SP denom = UnknownShareUtil.getDenomination(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_TERTIP), inBag.getAsString(PARAM_KEY_NTABLE, i, "SERI"),
							inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_KUPUR), inBag.getAsString(PARAM_KEY_NTABLE, i, "HN"), inBag.getAsString(PARAM_KEY_NTABLE, i, "ISIN"),
							inBag.getAsString(PARAM_KEY_NTABLE, i, "EK_TANIM"), inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_DOVIZ_KODU),
							new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_BASLANGIC_SERI_NO)),
							new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_BITIS_SERI_NO)));
					if (!denom.isEmpty() && denom.getSize(PARAM_KEY_LIST) > 0) {
						for (int k = 0; k < denom.getSize(PARAM_KEY_LIST); k++) {
							if (!denom.getAsString(PARAM_KEY_LIST, k, KSPParameterConstants.PARAM_KEY_DESTRUCTION_STAT).equals("N"))
								throw new KSPException(ErrorConstants.H053_errorCode, "");
							if (denom.getAsString(PARAM_KEY_LIST, k, KSPParameterConstants.PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
								PhysicVirtueEntrance physicVirtueEntrance = session.get(PhysicVirtueEntrance.class,  inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_OBJID));
								if(physicVirtueEntrance!=null) {
									if (((startSerialNo.compareTo(physicVirtueEntrance.getStartSrNo()) > 0)
											|| (startSerialNo.compareTo(physicVirtueEntrance.getStartSrNo()) == 0))
											&& ((startSerialNo.compareTo(physicVirtueEntrance.getEndSrNo()) < 0)
													|| (startSerialNo.compareTo(physicVirtueEntrance.getEndSrNo()) == 0))) {
										if (((endSerialNo.compareTo(physicVirtueEntrance.getStartSrNo()) > 0)
												|| (endSerialNo.compareTo(physicVirtueEntrance.getStartSrNo()) == 0))
												&& ((endSerialNo.compareTo(physicVirtueEntrance.getEndSrNo()) < 0)
														|| (endSerialNo.compareTo(physicVirtueEntrance.getEndSrNo()) == 0))) {
											MkkLogger.log(MkkLevel.WARN, "BITIS SERI NO SEC_DEMETERIAL_ENTRIES OBJID : " + physicVirtueEntrance.getObjid()
											+ " kaydinin START SERIAL NO alanından buyuk veya esit ise ve BITIS SERI NO kaydin END SERIAL NO alanından kucuk ise veya esit ise kayıt islenmez.");
										}
										else
											throw new KSPException(ErrorConstants.H054_errorCode, "");
									}
									else
										throw new KSPException(ErrorConstants.H054_errorCode, "");	
								}
							}
							if (!denom.getAsString(PARAM_KEY_LIST, k, "PAYMENT_BAN_STAT").equals("N"))
								throw new KSPException(ErrorConstants.H056_errorCode, "");
						}
					}

				}
			}
			


			if (cancelAmount.compareTo(newAmount) != 0)
				throw new KSPException(ErrorConstants.BP007_errorCode, "");

			String addDefOid;
			BigDecimal amount;
			String currencyOid;
			BigDecimal dematRefNo;
			String divCouponNo;
			BigDecimal endSrNo;
			String entryMsgOid;
			String invAccNoOid;
			String isinMicOid;
			String mbrIdOid;
			String opStat;
			String orderName;
			String orderGroup;
			String priorCouponNo;
			Date processDate;
			String recordStatus;
			BigDecimal refNo;
			String secDematOid;
			BigDecimal shareName;
			BigDecimal startSrNo;
			String statusCode;
			String toBearerOrToName;

			refNo = new BigDecimal(HibernateUtil.sequenceGenerator("SEQ_DEMAT_UPDATE_REFNO"));
			for (int i = 0; i < cancelTableSize; i++) {
				if ("1".equals(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_SELECTED))) {
					addDefOid = inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ADD_DEF_CODE_OID);
					amount = new BigDecimal(inBag.getAsString(PARAM_KEY_CTABLE, i, "ADET"));
					currencyOid = inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_DOVIZ_KODU);
					dematRefNo = new BigDecimal(inBag.getAsString(PARAM_KEY_REFNO));
					divCouponNo = inBag.getAsString(PARAM_KEY_CTABLE, i, "TEMETTU");
					endSrNo = new BigDecimal(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_BITIS_SERI_NO));
					entryMsgOid = inBag.getAsString(PARAM_KEY_MESSAGE_OID);
					invAccNoOid = inBag.getAsString(PARAM_KEY_CTABLE, i, "INV_ACC_NO_OID");
					isinMicOid = inBag.getAsString(PARAM_KEY_CTABLE, i, "ISIN_MIC_OID");
					mbrIdOid = inBag.getAsString(PARAM_KEY_CTABLE, i, KSPParameterConstants.PARAM_KEY_MBR_ID_OID);
					opStat = KSPConstants.BP_ENTER;
					orderName = inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_TERTIP);
					orderGroup = inBag.getAsString(PARAM_KEY_CTABLE, i, "SERI");
					priorCouponNo = inBag.getAsString(PARAM_KEY_CTABLE, i, "YENI_PAY");
					processDate = Calendar.getInstance().getTime();
					recordStatus = KSPConstants.ACTIVE;
					secDematOid = inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_OBJID);
					shareName = new BigDecimal(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_KUPUR));
					startSrNo = new BigDecimal(inBag.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_BASLANGIC_SERI_NO));
					statusCode = KSPConstants.PASSIVE;
					toBearerOrToName = inBag.getAsString(PARAM_KEY_CTABLE, i, "HN");

					PhysicVirtueEntranceUpdate phyVirEntUpdate = new PhysicVirtueEntranceUpdate();
					phyVirEntUpdate.setAddDefOid(addDefOid);
					phyVirEntUpdate.setAmount(amount);
					phyVirEntUpdate.setCurrencyOid(currencyOid);
					phyVirEntUpdate.setDematRefNo(dematRefNo);
					phyVirEntUpdate.setDivCouponNo(divCouponNo);
					phyVirEntUpdate.setEndSrNo(endSrNo);
					phyVirEntUpdate.setEntryMsgOid(entryMsgOid);
					phyVirEntUpdate.setInvAccNoOid(invAccNoOid);
					phyVirEntUpdate.setIsinMicOid(isinMicOid);
					phyVirEntUpdate.setMbrIdOid(mbrIdOid);
					phyVirEntUpdate.setOpStat(opStat);
					phyVirEntUpdate.setOrderName(orderName);
					phyVirEntUpdate.setOrderGroup(orderGroup);
					phyVirEntUpdate.setPriorCouponNo(priorCouponNo);
					phyVirEntUpdate.setProcessDate(processDate);
					phyVirEntUpdate.setRecordStatus(recordStatus);
					phyVirEntUpdate.setRefNo(refNo);
					phyVirEntUpdate.setSecDematOid(secDematOid);
					phyVirEntUpdate.setShareName(shareName);
					phyVirEntUpdate.setStartSrNo(startSrNo);
					phyVirEntUpdate.setStatusCode(statusCode);
					phyVirEntUpdate.setToBearerOrToName(toBearerOrToName);
					EntityUtil.saveOrUpdateEntity(phyVirEntUpdate);
				}
			}

			for (int i = 0; i < newTableSize; i++) {
				if ("1".equals(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_SELECTED))) {
					addDefOid        = inBag.getAsString(PARAM_KEY_NTABLE, i, "ADD_DEF_CODE_OID");
					amount           = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, "ADET"));
					currencyOid      = inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_DOVIZ_KODU);
					dematRefNo       = new BigDecimal(inBag.getAsString(PARAM_KEY_REFNO));
					divCouponNo      = inBag.getAsString(PARAM_KEY_NTABLE, i, "TEMETTU");
					endSrNo          = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_BITIS_SERI_NO));
					entryMsgOid      = inBag.getAsString(PARAM_KEY_MESSAGE_OID);
					invAccNoOid      = inBag.getAsString(PARAM_KEY_NTABLE, i, "INV_ACC_NO_OID");
					isinMicOid       = inBag.getAsString(PARAM_KEY_NTABLE, i, "ISIN_MIC_OID");
					mbrIdOid         = inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_MBR_ID_OID);
					opStat           = KSPConstants.BP_ENTER;
					orderName        = inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_TERTIP);
					orderGroup       = inBag.getAsString(PARAM_KEY_NTABLE, i, "SERI");
					priorCouponNo    = inBag.getAsString(PARAM_KEY_NTABLE, i, "YENI_PAY");
					processDate      = Calendar.getInstance().getTime();
					recordStatus     = KSPConstants.ACTIVE;
					secDematOid      = inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_OBJID);
					shareName        = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_KUPUR));
					startSrNo        = new BigDecimal(inBag.getAsString(PARAM_KEY_NTABLE, i, PARAM_KEY_BASLANGIC_SERI_NO));
					statusCode       = KSPConstants.ACTIVE;
					toBearerOrToName = inBag.getAsString(PARAM_KEY_NTABLE, i, "HN");

					PhysicVirtueEntranceUpdate phyVirEntUpdate = new PhysicVirtueEntranceUpdate();
					phyVirEntUpdate.setAddDefOid(addDefOid);
					phyVirEntUpdate.setAmount(amount);
					phyVirEntUpdate.setCurrencyOid(currencyOid);
					phyVirEntUpdate.setDematRefNo(dematRefNo);
					phyVirEntUpdate.setDivCouponNo(divCouponNo);
					phyVirEntUpdate.setEndSrNo(endSrNo);
					phyVirEntUpdate.setEntryMsgOid(entryMsgOid);
					phyVirEntUpdate.setInvAccNoOid(invAccNoOid);
					phyVirEntUpdate.setIsinMicOid(isinMicOid);
					phyVirEntUpdate.setMbrIdOid(mbrIdOid);
					phyVirEntUpdate.setOpStat(opStat);
					phyVirEntUpdate.setOrderName(orderName);
					phyVirEntUpdate.setOrderGroup(orderGroup);
					phyVirEntUpdate.setPriorCouponNo(priorCouponNo);
					phyVirEntUpdate.setProcessDate(processDate);
					phyVirEntUpdate.setRecordStatus(recordStatus);
					phyVirEntUpdate.setRefNo(refNo);
					phyVirEntUpdate.setSecDematOid(secDematOid);
					phyVirEntUpdate.setShareName(shareName);
					phyVirEntUpdate.setStartSrNo(startSrNo);
					phyVirEntUpdate.setStatusCode(statusCode);
					phyVirEntUpdate.setToBearerOrToName(toBearerOrToName);
					EntityUtil.saveOrUpdateEntity(phyVirEntUpdate);
				}
			}

			session.flush();

			UnknownShareUtil.callNotificationInNewTx(inBag, inBag.getAsString(PARAM_KEY_ORDER_INDEX), ErrorConstants._0000_errorCode, "");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "savePhysicVirtueEntranceUpdateRequest is failed !!", e);	
			String errorCode = new KSPException(e).getCode();
			UnknownShareUtil.callNotificationInNewTx(inBag, inBag.getAsString(PARAM_KEY_ORDER_INDEX), errorCode, "");
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}