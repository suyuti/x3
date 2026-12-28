package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEMATERIALIZATION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REF_NO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntrance;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntranceUpdate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.UnknownShare)
public class BP40 {

	/**
	 * BP40AU EKRANINDAKİ ONAYLANMASI İSTENEN KAYITLARI GÜNCELLEYEN SERVİS
	 * 
	 * @param inBag serviceName: BP40_APPROVE_DEMATERIAL_UPDATE_ENTRIES
	 * @return outBag
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BP40_APPROVE_DEMATERIAL_UPDATE_ENTRIES)
	public SP approveDematEntryUpdates(SP inBag) throws KSPException {
		 
		BigDecimal refNo;
		SP securitySP;
		Query<PhysicVirtueEntranceUpdate> query;
		BigDecimal curRatio = null;
		BigDecimal tempAmount = null;
		try {
			int dematTableSize = inBag.getSize(PARAM_KEY_TABLE);
			String isinCode = "";
			String addDefCode = "";
			StringBuilder queryString =  new StringBuilder();
			queryString.append("   SELECT  entry ");
			queryString.append("     FROM  PhysicVirtueEntranceUpdate entry ");
			queryString.append("    WHERE  entry.refNo=:refNo   " );
			queryString.append(" ORDER BY  entry.statusCode desc ");
			
			Session session = HibernateUtil.getSession();
			query = session.createQuery(queryString.toString());
			List<PhysicVirtueEntranceUpdate> physicVirtueEntranceUpdateList = null;
			for (int i = 0; i < dematTableSize; i++) {
				if ("1".equals(inBag.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED))) {
					refNo = new BigDecimal(inBag.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO));
				
					query.setParameter(QUERY_PARAM_REF_NO, refNo);

					physicVirtueEntranceUpdateList = query.list();
					boolean runOnce = true;

					if (!physicVirtueEntranceUpdateList.isEmpty()) {
						for (PhysicVirtueEntranceUpdate pyPhysicVirtueEntranceUpdate : physicVirtueEntranceUpdateList) {
							if (runOnce) {

								Currency curr = CacheHelper.getCacheByOid(pyPhysicVirtueEntranceUpdate.getCurrencyOid(), Currency.class);

								if (curr == null)
									throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

								if (curr.getCurrencyCode().equals("TRY")) 
									curRatio = new BigDecimal("1");								
								else if (curr.getCurrencyCode().equals("TRL")) 
									curRatio = new BigDecimal("1000000");
								
								isinCode = UnknownShareUtil.getIsinFromIsinMicOid(pyPhysicVirtueEntranceUpdate.getIsinMicOid());
								securitySP = new SP();
								securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
								securitySP.put("ADD_DEF_OID", pyPhysicVirtueEntranceUpdate.getAddDefOid());
								securitySP = ServiceExecuter.execute(securitySP);
								addDefCode = securitySP.getAsString(PARAM_KEY_ADD_DEF_CODE);
								runOnce = false;
							}
							if (!KSPConstants.BP_ENTER.equals(pyPhysicVirtueEntranceUpdate.getOpStat()))
								throw new KSPException(ErrorConstants.BP009_errorCode, "");

							if (KSPConstants.PASSIVE.equals(pyPhysicVirtueEntranceUpdate.getStatusCode())) 
								MkkLogger.log(MkkLevel.INFO, "SEC_DEMATERIAL_UPDATE_ENTRIES " + pyPhysicVirtueEntranceUpdate.getRefNo() + " kaydi pasif oldugundan islenmemistir.");
							else {
								tempAmount = pyPhysicVirtueEntranceUpdate.getEndSrNo().subtract(pyPhysicVirtueEntranceUpdate.getStartSrNo()).add(new BigDecimal("1"))
								        .multiply(pyPhysicVirtueEntranceUpdate.getShareName()).divide(curRatio, 6, RoundingMode.UP);
								
								if (tempAmount.compareTo(pyPhysicVirtueEntranceUpdate.getAmount()) != 0)
									throw new KSPException(ErrorConstants.F063_errorCode, "");
								
								if (tempAmount.compareTo(new BigDecimal("0")) < 1)
									throw new KSPException(ErrorConstants.TM369_errorCode, "");

								SP denom = UnknownShareUtil.getDenomination(pyPhysicVirtueEntranceUpdate.getOrderName(),
								        (null == pyPhysicVirtueEntranceUpdate.getOrderGroup()) ? "" : pyPhysicVirtueEntranceUpdate.getOrderGroup(),
								        pyPhysicVirtueEntranceUpdate.getShareName().toString(), pyPhysicVirtueEntranceUpdate.getToBearerOrToName(), isinCode, addDefCode,
								        pyPhysicVirtueEntranceUpdate.getCurrencyOid(), pyPhysicVirtueEntranceUpdate.getStartSrNo(), pyPhysicVirtueEntranceUpdate.getEndSrNo());
								if (!denom.isEmpty() && denom.getSize(PARAM_KEY_LIST) > 0) {
									for (int k = 0; k < denom.getSize(PARAM_KEY_LIST); k++) {
										if (!denom.getAsString(PARAM_KEY_LIST, k, "DESTRUCTION_STAT").equals("N"))
											throw new KSPException(ErrorConstants.H053_errorCode, "");

										if (denom.getAsString(PARAM_KEY_LIST, k, PARAM_KEY_DEMATERIALIZATION_STAT).equals("Y")) {
											PhysicVirtueEntrance physicVirtueEntrance = session.get(PhysicVirtueEntrance.class, pyPhysicVirtueEntranceUpdate.getSecDematOid());
											if (physicVirtueEntrance != null) {
												if (pyPhysicVirtueEntranceUpdate.getStartSrNo().intValue() >= physicVirtueEntrance.getStartSrNo().intValue()
												        && pyPhysicVirtueEntranceUpdate.getStartSrNo().intValue() <= physicVirtueEntrance.getEndSrNo().intValue()) {
													if (pyPhysicVirtueEntranceUpdate.getEndSrNo().intValue() <= physicVirtueEntrance.getEndSrNo().intValue()
													        && pyPhysicVirtueEntranceUpdate.getEndSrNo().intValue() >= physicVirtueEntrance.getStartSrNo().intValue()) {
														MkkLogger.log(MkkLevel.INFO, "SEC_DEMATERIAL_UPDATE_ENTRIES OBJID : " + physicVirtueEntrance.getObjid()
														        + " END_SERIALNO degeri, SEC_DEMATERIAL_ENTRIES OBJID :" + physicVirtueEntrance.getObjid()
														        + " END_SERIAL_NO degerinden kucuk ve esit.SEC_DEMATERIAL_UPDATE_ENTRIES END_SERIAL_NO degeri SEC_DEMATERIAL_ENTRIES START_SERIAL_NO degerinden buyuk.");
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
							HibernateUtil.evict(pyPhysicVirtueEntranceUpdate);
						}
					}					
				}
			}

			securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
			securitySP.put("MSG_FUNC_CODE", UnknownShareConstants.PURPOSE_BP40_UPDATE_APPROVE);
			securitySP = ServiceExecuter.execute(securitySP);
			String msgFunctionOid = securitySP.getAsString("MSG_FUNC_OID");
			query = session.createQuery(queryString.toString());
			for (int i = 0; i < dematTableSize; i++) {
				if ("1".equals(inBag.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED))) {
					refNo = new BigDecimal(inBag.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO));
					
					query.setParameter(QUERY_PARAM_REF_NO, refNo);
					physicVirtueEntranceUpdateList = query.list();
					boolean runOnce = true;
					String isin = "";
					String currCode = "";
					if (!physicVirtueEntranceUpdateList.isEmpty()) {
						for (PhysicVirtueEntranceUpdate pyPhysicVirtueEntranceUpdate : physicVirtueEntranceUpdateList) {
							if (runOnce) {
								securitySP = new SP();
								securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
								securitySP.put("ISIN_MIC_OID", pyPhysicVirtueEntranceUpdate.getIsinMicOid());
								securitySP = ServiceExecuter.execute(securitySP);
								isin = securitySP.getAsString("ISIN");

								Currency curr = CacheHelper.getCacheByOid(pyPhysicVirtueEntranceUpdate.getCurrencyOid(), Currency.class);

								if (curr == null)
									throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

								currCode = curr.getCurrencyCode();
								runOnce = false;
							}

							if (KSPConstants.PASSIVE.equals(pyPhysicVirtueEntranceUpdate.getStatusCode())) {
								securitySP = new SP();
								securitySP.setServiceName(MksServiceEnum.UPDATE_DENOMINATION_DEMATERIALIZATION_STAT);
								securitySP.put("CALLER",           "BP40");
								securitySP.put("ISIN",             isin);
								securitySP.put("START_SERIAL_NO",  pyPhysicVirtueEntranceUpdate.getStartSrNo().toString());
								securitySP.put("END_SERIAL_NO",    pyPhysicVirtueEntranceUpdate.getEndSrNo().toString());
								securitySP.put("SERIES",           pyPhysicVirtueEntranceUpdate.getOrderName());
								if (null != pyPhysicVirtueEntranceUpdate.getOrderGroup())
									securitySP.put("SERIES_GROUP", pyPhysicVirtueEntranceUpdate.getOrderGroup());
								
								securitySP.put("KUPUR",            pyPhysicVirtueEntranceUpdate.getShareName().toString());
								securitySP.put("CURRCODE",         currCode);
								securitySP.put(PARAM_KEY_DEMATERIALIZATION_STAT, KSPConstants.HAYIR);
								securitySP.put("OP_STAT", "KD");
								securitySP.put("STATUS_CODE", KSPConstants.PASSIVE);
								securitySP.put(PARAM_KEY_SENDER_MEMBER, inBag.getAsString(PARAM_KEY_SENDER_MEMBER));
								securitySP.put(PARAM_KEY_MESSAGE_OID, inBag.getAsString(PARAM_KEY_MESSAGE_OID));
								securitySP.put("MSG_FUNCTION_OID", msgFunctionOid);
								SecAdditionalDef secAdd = session.get(SecAdditionalDef.class, pyPhysicVirtueEntranceUpdate.getAddDefOid());
								securitySP.put(PARAM_KEY_ADD_DEF_CODE, secAdd.getAddDefCode());

								ServiceExecuter.executeInNewTx(securitySP);

								PhysicVirtueEntrance phyVirEntryOld = session.get(PhysicVirtueEntrance.class, pyPhysicVirtueEntranceUpdate.getSecDematOid());

								phyVirEntryOld.setOpStat(KSPConstants.BP_CORRECTED);
								EntityUtil.saveOrUpdateEntity(phyVirEntryOld);

								pyPhysicVirtueEntranceUpdate.setOpStat(KSPConstants.BP_APPROVE);
								pyPhysicVirtueEntranceUpdate.setApproveCancelMsgOid(inBag.getAsString(PARAM_KEY_MESSAGE_OID));
								EntityUtil.saveOrUpdateEntity(pyPhysicVirtueEntranceUpdate);
							}
							else if (KSPConstants.ACTIVE.equals(pyPhysicVirtueEntranceUpdate.getStatusCode())) {
								securitySP = new SP();
								securitySP.setServiceName(MksServiceEnum.UPDATE_DENOMINATION_DEMATERIALIZATION_STAT);
								securitySP.put("ISIN", isin);
								securitySP.put("START_SERIAL_NO",   pyPhysicVirtueEntranceUpdate.getStartSrNo().toString());
								securitySP.put("END_SERIAL_NO",     pyPhysicVirtueEntranceUpdate.getEndSrNo().toString());
								securitySP.put("SERIES",            pyPhysicVirtueEntranceUpdate.getOrderName());
								if (null != pyPhysicVirtueEntranceUpdate.getOrderGroup())
									securitySP.put("SERIES_GROUP",  pyPhysicVirtueEntranceUpdate.getOrderGroup());
								
								securitySP.put("KUPUR",             pyPhysicVirtueEntranceUpdate.getShareName().toString());
								securitySP.put("CURRCODE",          currCode);
								securitySP.put(PARAM_KEY_DEMATERIALIZATION_STAT, KSPConstants.EVET);
								securitySP.put("OP_STAT", "KD");
								securitySP.put("STATUS_CODE", KSPConstants.ACTIVE);
								securitySP.put(PARAM_KEY_SENDER_MEMBER, inBag.getAsString(PARAM_KEY_SENDER_MEMBER));
								securitySP.put(PARAM_KEY_MESSAGE_OID, inBag.getAsString(PARAM_KEY_MESSAGE_OID));
								securitySP.put("MSG_FUNCTION_OID",  msgFunctionOid);
								SecAdditionalDef secAdd = session.get(SecAdditionalDef.class, pyPhysicVirtueEntranceUpdate.getAddDefOid());
								securitySP.put(PARAM_KEY_ADD_DEF_CODE, secAdd.getAddDefCode());

								ServiceExecuter.executeInNewTx(securitySP);

								PhysicVirtueEntrance phyVirEntryOld = session.get(PhysicVirtueEntrance.class, pyPhysicVirtueEntranceUpdate.getSecDematOid());
								
								PhysicVirtueEntrance phyVirEntry = new PhysicVirtueEntrance();
								phyVirEntry.setRefNo(               pyPhysicVirtueEntranceUpdate.getDematRefNo());
								phyVirEntry.setMbrIdOid(            pyPhysicVirtueEntranceUpdate.getMbrIdOid());
								phyVirEntry.setInvAccNoOid(         pyPhysicVirtueEntranceUpdate.getInvAccNoOid());
								phyVirEntry.setInvSubAccIdOid(      UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"));
								phyVirEntry.setIsinMicOid(          pyPhysicVirtueEntranceUpdate.getIsinMicOid());
								phyVirEntry.setAddDefOid(           pyPhysicVirtueEntranceUpdate.getAddDefOid());
								phyVirEntry.setOrderName(           pyPhysicVirtueEntranceUpdate.getOrderName());
								phyVirEntry.setOrderGroup(          pyPhysicVirtueEntranceUpdate.getOrderGroup());
								phyVirEntry.setToBearerOrToName(    pyPhysicVirtueEntranceUpdate.getToBearerOrToName());
								phyVirEntry.setDivCouponNo(         pyPhysicVirtueEntranceUpdate.getDivCouponNo());
								phyVirEntry.setPriorCouponNo(       pyPhysicVirtueEntranceUpdate.getPriorCouponNo());
								phyVirEntry.setShareName(           pyPhysicVirtueEntranceUpdate.getShareName());
								phyVirEntry.setCurrencyOid(         pyPhysicVirtueEntranceUpdate.getCurrencyOid());
								phyVirEntry.setStartSrNo(           pyPhysicVirtueEntranceUpdate.getStartSrNo());
								phyVirEntry.setEndSrNo(             pyPhysicVirtueEntranceUpdate.getEndSrNo());
								phyVirEntry.setAmount(              pyPhysicVirtueEntranceUpdate.getAmount());
								phyVirEntry.setOpStat(              KSPConstants.BP_ACCEPT);
								phyVirEntry.setApprovalDate((       phyVirEntryOld).getApprovalDate());
								phyVirEntry.setIssuerMbrOid(        UnknownShareUtil.getMbrIdOidByIsinMicOid(pyPhysicVirtueEntranceUpdate.getIsinMicOid()));
								phyVirEntry.setMsgSeqNo((           phyVirEntryOld).getMsgSeqNo());
								phyVirEntry.setMsgIdOid((           phyVirEntryOld).getMsgIdOid());
								phyVirEntry.setUpdateDate((         phyVirEntryOld).getUpdateDate());
								phyVirEntry.setEntryDate((          phyVirEntryOld).getEntryDate());

								phyVirEntry.setOrderCount(0);
								EntityUtil.saveOrUpdateEntity(phyVirEntry);

								pyPhysicVirtueEntranceUpdate.setOpStat(KSPConstants.BP_APPROVE);
								pyPhysicVirtueEntranceUpdate.setApproveCancelMsgOid(inBag.getAsString(PARAM_KEY_MESSAGE_OID));
								EntityUtil.saveOrUpdateEntity(pyPhysicVirtueEntranceUpdate);
							}
						}
					}
				}
			}

			session.flush();

			UnknownShareUtil.callNotificationInNewTx(inBag, inBag.getAsString(PARAM_KEY_ORDER_INDEX), ErrorConstants._0000_errorCode, "");
		}
		catch (KSPException e) {
			UnknownShareUtil.callNotificationInNewTx(inBag, inBag.getAsString(PARAM_KEY_ORDER_INDEX), e.getCode(), "");
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * BP40AU EKRANINDAKİ İPTAL EDİLMESİ İSTENEN KAYITLARI İPTAL EDEN SERVİS
	 * 
	 * @param inBag serviceName: BP40_CANCEL_DEMATERIAL_UPDATE_ENTRIES
	 * @return outBag
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BP40_CANCEL_DEMATERIAL_UPDATE_ENTRIES)
	public SP cancelDematEntryUpdates(SP inBag) throws KSPException {
	
		Query<PhysicVirtueEntranceUpdate> query;
		try {
			int dematTableSize = inBag.getSize(PARAM_KEY_TABLE);
			StringBuilder queryString = new StringBuilder();
			queryString.append("SELECT   entry ");
			queryString.append("  FROM   PhysicVirtueEntranceUpdate entry ");
			queryString.append(" WHERE   entry.refNo=:refNo ");
			
			Session session = HibernateUtil.getSession();
			List<PhysicVirtueEntranceUpdate> physicVirtueEntranceUpdateList = null;
			query = session.createQuery(queryString.toString());
			for (int i = 0; i < dematTableSize; i++) {
				if ("1".equals(inBag.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED))) {
					BigDecimal refNo = new BigDecimal(inBag.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO));
					
					query.setParameter(QUERY_PARAM_REF_NO, refNo);

					physicVirtueEntranceUpdateList = query.list();
					if (!physicVirtueEntranceUpdateList.isEmpty()) {
						for (PhysicVirtueEntranceUpdate pyPhysicVirtueEntranceUpdate : physicVirtueEntranceUpdateList) {							
							if (!KSPConstants.BP_ENTER.equals(pyPhysicVirtueEntranceUpdate.getOpStat()))
								throw new KSPException(ErrorConstants.BP010_errorCode, "");
							
							pyPhysicVirtueEntranceUpdate.setOpStat(KSPConstants.BP_CANCEL);
							pyPhysicVirtueEntranceUpdate.setApproveCancelMsgOid(inBag.getAsString(PARAM_KEY_MESSAGE_OID));
							EntityUtil.saveOrUpdateEntity(pyPhysicVirtueEntranceUpdate);
						}
					}
				}
			}

			session.flush();

			UnknownShareUtil.callNotificationInNewTx(inBag, inBag.getAsString(PARAM_KEY_ORDER_INDEX), ErrorConstants._0000_errorCode, "");
		}
		catch (KSPException e) {
			UnknownShareUtil.callNotificationInNewTx(inBag, inBag.getAsString(PARAM_KEY_ORDER_INDEX), e.getCode(), "");
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
}