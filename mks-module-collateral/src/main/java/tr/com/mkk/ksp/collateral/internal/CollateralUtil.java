package tr.com.mkk.ksp.collateral.internal;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.LOCK_RETRY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ANLIK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BAKIYE_BEKLEYEN;
import static tr.com.mkk.ksp.common.intface.KSPConstants.DEFAULT_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPConstants.DEFAULT_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EK_TANIM_KF;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HACZ;
import static tr.com.mkk.ksp.common.intface.KSPConstants.INST_CODE_TYPE_REALIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KALAN_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_ALINAN_KIYMETLER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_TEMINAT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_TEMINAT_TRANSFER_EDIL_KIYM_HESAB_AKT_TALIMATI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_VERILEN_KIYMETLER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SENDER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SERBEST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ALT_ART_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ALT_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ART_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CONTEXT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DIST_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DOR_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NEW_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_BALANCE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_OWNER_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_OWNER_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_OWNER_SUB_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_RCV_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_SUB_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECEIVER_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RELATED_PL_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RELATED_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SDR_SUB_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VALOR_DATE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.Session.LockRequest;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.collateral.orm.DorAccPlBalance;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlBatch;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.collateral.orm.PlSalesEntry;
import tr.com.mkk.ksp.collateral.orm.PlTransaction;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Rehin Teminat ile ilgili yardımcı bir sınıftır.
 * 
 * @author gerdogdu
 */

@Component(name = MksComponent.Collateral)
public final class CollateralUtil implements ErrorConstants {

 	/**
	 * Rehin/Teminat listesindeki verilen messageId ve emir sıra numarasına göre ilgili kayıtı verir
	 * 
	 * @param msgIdOid,orderSequence
	 * @return PlEntry
	 * @author gerdogdu
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static PlEntry findOrderStatus(String msgIdOid, String orderSequence) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PlEntry> query = session.createQuery("select plEntry from PlEntry plEntry where plEntry.msgIdOid = :msgIdOid and plEntry.msgSeqNo = :msgSeqNo");
			query.setParameter(QUERY_PARAM_MSG_ID_OID, msgIdOid);
			query.setParameter(QUERY_PARAM_MSG_SEQ_NO, Long.parseLong(orderSequence));

			List<PlEntry> entryList = query.list();
			if (!entryList.isEmpty())
				return entryList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;

	}

	/**
	 * MKK_RT_GET_PL_ENTRY_BY_MESSAGE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_GET_PL_ENTRY_BY_MESSAGE)
	public SP findPlEntryByMsgIdOid(SP inSP) throws KSPException {
		PlEntry plEntry = null;
		SP outSP = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PlEntry> query = session.createQuery("select plEntry from PlEntry plEntry where plEntry.msgIdOid = :msgIdOid and plEntry.msgSeqNo = :msgSeqNo");
			query.setParameter(QUERY_PARAM_MSG_ID_OID, inSP.getAsString(PARAM_KEY_MSG_ID_OID));
			query.setParameter(QUERY_PARAM_MSG_SEQ_NO, inSP.get(PARAM_KEY_MSG_SEQ_NO).toLong());
			List<PlEntry> entryList = query.list();
			if (!entryList.isEmpty())
				plEntry = entryList.get(0);
			else
				return outSP;
			
			outSP.put(PARAM_KEY_VALOR_DATE       , plEntry.getValorDate());
			outSP.put(PARAM_KEY_PL_TYPE          , plEntry.getPlType());
			outSP.put(PARAM_KEY_PL_CONTRACTNO    , plEntry.getPlContractno());
			outSP.put(PARAM_KEY_PL_REASON        , plEntry.getPlReason());
			outSP.put(PARAM_KEY_RCV_MBR_ID_OID   , plEntry.getMemberByRcvMbrIdOid());
			outSP.put(PARAM_KEY_PL_RCV_ACC_ID_OID, plEntry.getAccountByPlRcvAccIdOid());
			outSP.put(PARAM_KEY_RCV_ACC_ID_OID   , plEntry.getAccountByRcvAccIdOid());
			outSP.put(PARAM_KEY_RCV_SUCACC_NO_OID, plEntry.getRcvSubaccNoOid());
			outSP.put(PARAM_KEY_SDR_MBR_ID_OID   , plEntry.getMemberBySdrMbrIdOid());
			outSP.put(PARAM_KEY_SDR_ACC_ID_OID   , plEntry.getAccountBySdrAccIdOid());
			outSP.put(PARAM_KEY_SDR_SUBACC_ID_OID, plEntry.getSdrSubaccNoOid());
			outSP.put(PARAM_KEY_AMOUNT           , plEntry.getAmount());
			outSP.put(PARAM_KEY_OP_STAT          , plEntry.getOpStat());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}

	/**
	 * Rehin/Teminat satış listesindeki verilen messageId ile ilgili kayıtları verir
	 * 
	 * @param msgIdOid, ilgili mesaj
	 * @return List
	 * @author gerdogdu
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static List<PlSalesEntry> findPlSalesEntryByMsgId(String msgIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PlSalesEntry> query = session.createQuery("select plSalesEntry from PlSalesEntry plSalesEntry where plSalesEntry.msgIdOid = :msgIdOid");
			query.setParameter(QUERY_PARAM_MSG_ID_OID, msgIdOid);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_IS_ACCOUNT_IN_PL_ENTRY <br>
	 * <b>Amac: </b>Rehin/Teminat listesinde verilmiş olan hesabın gönderen hesap olarak yer alıp almadığını kontrol eder. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_RT_ACC_OID <br>
	 * <b>Output:</b>MKK_RT_RESULT
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_IS_ACCOUNT_IN_PL_ENTRY)
	public SP isAccountInPlEntry(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			boolean isReceiverAccount = inSp.existsKey(PARAM_KEY_MKK_RT_RCV_ACC_OID);
			String accountOid = isReceiverAccount ? inSp.getAsString(PARAM_KEY_MKK_RT_RCV_ACC_OID) : inSp.getAsString(PARAM_KEY_MKK_RT_ACC_OID);
			
			List<PlTransaction> altArtList = getPlTransactions(accountOid, isReceiverAccount);
			
			boolean isAltArt = false;
			if (!altArtList.isEmpty()) {
				PlTransaction pt = altArtList.get(0);
				if (pt.getAltArtFlag() != null && (pt.getAltArtFlag().equals(CollateralConstants.ALT_FLAG) || pt.getAltArtFlag().equals(CollateralConstants.ART_FLAG))) {
					isAltArt = true;
					outSp.put(PARAM_KEY_MKK_RT_RESULT, true);
				}
			}

			if (!isAltArt)
				outSp.put(PARAM_KEY_MKK_RT_RESULT, isPlListExists(accountOid, isReceiverAccount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * RT_APPROVE_NEW_PL_ENTRY_FROM_ABS
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT_APPROVE_NEW_PL_ENTRY)
	public SP approvePlEntryByInvestor(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			SP operationSp = inSp.get(PARAM_KEY_SERVICE_PARAM).toSP();

			PlEntry plEntry = session.get(PlEntry.class, operationSp.getAsString(PARAM_KEY_PL_ENTRY_OID));

			String talimatId = HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID);

			operationSp.put(PARAM_KEY_MKK_INST_SEQ_NO, "1");
			operationSp.put(PARAM_KEY_MKK_INST_ID, talimatId);
			operationSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			try {
				SP instructionSP = ServiceExecuter.execute(operationSp);
				
				plEntry.setOpStat(CollateralConstants.ONAY);
				plEntry.setInstOid(instructionSP.getAsString(PARAM_KEY_MKK_INST_OID));

				session.update(plEntry);
				session.flush();
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, e);
				ExceptionHandler.throwException(e);
			}

			String plListOid = findPlList(plEntry);
			if (plListOid == null) {
				PlList plList = new PlList();
				plList.setAccountByRcvAccIdOid(plEntry.getAccountByRcvAccIdOid());
				plList.setAccountBySdrAccIdOid(plEntry.getAccountBySdrAccIdOid());
				plList.setAccountByPlRcvAccIdOid(plEntry.getAccountByPlRcvAccIdOid());
				plList.setMemberByRcvMbrIdOid(plEntry.getMemberByRcvMbrIdOid());
				plList.setMemberBySdrMbrIdOid(plEntry.getMemberBySdrMbrIdOid());
				plList.setPlContractno(plEntry.getPlContractno());
				plList.setPlReason(plEntry.getPlReason());
				plList.setRcvSubaccNoOid(plEntry.getRcvSubaccNoOid());
				plList.setRecordStatus(STATUS_ACTIVE);
				plList.setSdrSubaccNoOid(plEntry.getSdrSubaccNoOid());

				session.save(plList);
				session.flush();
			}

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(PARAM_KEY_OID, plEntry.getMemberByRcvMbrIdOid());
			tempSp = ServiceExecuter.execute(tempSp);
			String rcvMemId = tempSp.getAsString(PARAM_KEY_MBR_ID);
			
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put(PARAM_KEY_USER_CODE  , operationSp.getAsString(MESSAGE_PARAM_SENDER_USER));
			tempSp.put(PARAM_KEY_MBR_ID     , rcvMemId);
			tempSp.put(PARAM_KEY_MSG_TYPE   , REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_PURPOSE, CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
			tempSp = ServiceExecuter.execute(tempSp);

			if (!tempSp.isEmpty() && operationSp.getAsString(PARAM_KEY_FROM_BATCH).equals("0")) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put(PARAM_KEY_MSG_FUNC_CODE, CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MSG_TYPE_CODE, REHIN_TEMINAT);
				String msgFuncOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER          , operationSp.getAsString(MESSAGE_PARAM_SENDER_USER));
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , rcvMemId);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO      , operationSp.getAsString(PARAM_KEY_MESAJ_NO));
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO    , operationSp.getAsString(PARAM_KEY_EMIR_SIRA_NO));
				tempSp.put(MESSAGE_PARAM_SENDER_REFERENCE   , operationSp.getAsString(MESSAGE_PARAM_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX            , operationSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , operationSp.getAsString(MESSAGE_PARAM_MESSAGE_OID));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_PL_ENTRY_OID           , operationSp.getAsString(PARAM_KEY_PL_ENTRY_OID));
				tempSp.put(PARAM_KEY_MKK_RT_TYPE            , REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE         , CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
				try {
					ServiceExecuter.execute(tempSp);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					if (!e.getCode().equals(RT01_errorCode))
						throw e;
				}
			}
			else if (!tempSp.isEmpty() && operationSp.getAsString(PARAM_KEY_FROM_BATCH).equals("1")) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put(PARAM_KEY_MSG_FUNC_CODE, CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MSG_TYPE_CODE, REHIN_TEMINAT);
				String msgFuncOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER          , operationSp.getAsString(MESSAGE_PARAM_SENDER_USER));
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , rcvMemId);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO      , operationSp.getAsString(PARAM_KEY_MESAJ_NO));
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO    , operationSp.getAsString(PARAM_KEY_EMIR_SIRA_NO));
				tempSp.put(MESSAGE_PARAM_SENDER_REFERENCE   , operationSp.getAsString(MESSAGE_PARAM_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX            , operationSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , operationSp.getAsString(MESSAGE_PARAM_MESSAGE_OID));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_MKK_RT_TYPE            , REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE         , CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE   , operationSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_MBR_CODE     , operationSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_ACCOUNT      , operationSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT  , operationSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT    , operationSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT   , operationSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT , operationSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_MIC             , operationSp.getAsString(PARAM_KEY_MKK_RT_MIC));
				tempSp.put(PARAM_KEY_MKK_RT_ISIN            , operationSp.getAsString(PARAM_KEY_MKK_RT_ISIN));
				tempSp.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE    , operationSp.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));
				tempSp.put(PARAM_KEY_TEKA_SUB_ACC_ID_OID    , operationSp.getAsString(PARAM_KEY_TEKA_SUB_ACC_ID_OID));
				tempSp.put(PARAM_KEY_PL_ENTRY_OID           , operationSp.getAsString(PARAM_KEY_PL_ENTRY_OID));

				tempSp.setServiceName(MksServiceEnum.RT_PL_ENTRY_APPROVE_FOR_CSV);

				try {
					ServiceExecuter.execute(tempSp);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					if (!e.getCode().equals(RT01_errorCode))
						throw e;
				}
			}

			// Bildirim Sistemine İletelim
			tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE          , ErrorConstants._0000_errorCode);
			tempSp.put(MESSAGE_PARAM_SENDER_REFERENCE, operationSp.getAsString(MESSAGE_PARAM_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX         , operationSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID         , operationSp.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID    , operationSp.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER       , operationSp.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE));
			tempSp.put(PARAM_KEY_MESAJ_NO            , operationSp.getAsString(PARAM_KEY_MESAJ_NO));
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO        , operationSp.getAsString(PARAM_KEY_EMIR_SIRA_NO));
			tempSp.put(PARAM_KEY_TYPE                , operationSp.getAsString(PARAM_KEY_TYPE));
			tempSp.put(MESSAGE_PARAM_PURPOSE         , operationSp.getAsString(MESSAGE_PARAM_PURPOSE));
			if (operationSp.getAsString(PARAM_KEY_FROM_BATCH).equals("1"))
				tempSp.put(PARAM_KEY_MSG_SEQ_NO, operationSp.getAsString(PARAM_KEY_EMIR_SIRA_NO));

			makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * Servis Adı:MKK_RT_GET_PLTRANS_RELATED_PL_LIST msg_is_oid ve msg_seq_no parametreleri ile pl_sales_transactions tablosundan ilgili rehin satış işleminin hareketlerini bulur bu hareketlere ait
	 * pl_list tablosundan gönderen hesap(lar) ve üye(leri) döner
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_GET_PLTRANS_RELATED_PL_LIST)
	public SP getPlSalesTransactionRelatedPlEntries(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList.accountBySdrAccIdOid, plList.memberBySdrMbrIdOid,plList.accountByPlRcvAccIdOid ");
			queryBuilder.append("  from PlList plList, PlSalesTransaction plTrans ");
			queryBuilder.append(" where plTrans.msgIdOid  = :msgIdOid ");
			queryBuilder.append("   and plTrans.msgSeqNo  = :msgSeqNo");
			queryBuilder.append("   and plTrans.plListOid = plList.objid");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MSG_ID_OID));
			query.setParameter(QUERY_PARAM_MSG_SEQ_NO, inSp.getAsString(PARAM_KEY_MSG_SEQ_NO));
			List<Object[]> list = query.list();
			
			for (int i = 0; i < list.size(); i++) {
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_CSD_ID_OID   , String.valueOf(list.get(i)[0]));
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID_OID   , String.valueOf(list.get(i)[1]));
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_CSD_ID_OID, String.valueOf(list.get(i)[2]));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * Rehin/Teminat ile ilgili kayıtın verilmiş olan isinMic ve ek tanıma ait bakiye bilgisini verir
	 * 
	 * @author gerdogdu
	 * @param plListOid,isinMicOid,secAddDefOid
	 * @return PlBalance
	 * @throws Exception
	 */
	public static PlBalance investorAccountListExist(String plListOid, String isinMicOid, String secAddDefOid) throws KSPException {
		if (StringUtils.isNotEmpty(plListOid)) {
			List<PlBalance> balanceList = getPLBalanceList(plListOid, isinMicOid, secAddDefOid, false, false);
			if (!balanceList.isEmpty())
				return balanceList.get(0);
		}

		return null;
	}

	/**
	 * İlgili Rehin/Teminat kayıtı ile ilgili Rehin/Teminat listesini verir
	 * 
	 * @author gerdogdu
	 * @param PlEntry
	 * @return PlBalance
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static String findPlList(PlEntry plEntry) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList.objid from PlList plList ");
			if (plEntry.getPlContractno() == null)
				queryBuilder.append(" where plList.plContractno is null ");
			else
				queryBuilder.append(" where plList.plContractno = :plContractNo ");
			
			queryBuilder.append(" and plList.plReason              = :plReason       ");
			queryBuilder.append(" and plList.rcvSubaccNoOid        = :rcvSubAccNoOid ");
			queryBuilder.append(" and plList.memberBySdrMbrIdOid   = :sdrMbrIdOid    ");
			queryBuilder.append(" and plList.memberByRcvMbrIdOid   = :rcvMbrIdOid    ");
			queryBuilder.append(" and plList.accountBySdrAccIdOid  = :sdrAccIdOid    ");
			queryBuilder.append(" and plList.accountByRcvAccIdOid  = :rcvAccIdOid    ");
			queryBuilder.append(" and plList.accountByPlRcvAccIdOid= :plRcvAccIdOid  ");

			Query<String>  query = session.createQuery(queryBuilder.toString());
			if (plEntry.getPlContractno() != null)
				query.setParameter(QUERY_PARAM_PL_CONTRACT_NO, plEntry.getPlContractno());

			query.setParameter(QUERY_PARAM_PL_REASON         , plEntry.getPlReason());
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, plEntry.getRcvSubaccNoOid());
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID    , plEntry.getMemberBySdrMbrIdOid());
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID    , plEntry.getMemberByRcvMbrIdOid());
			query.setParameter(QUERY_PARAM_SDR_ACC_ID_OID    , plEntry.getAccountBySdrAccIdOid());
			query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID    , plEntry.getAccountByRcvAccIdOid());
			query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID , plEntry.getAccountByPlRcvAccIdOid());
			
			List<String> plListOidList = query.list();
			if (!plListOidList.isEmpty())
				return plListOidList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * Rehin/Teminat listesindeki ilgili özellikteki kayıtı verir
	 * 
	 * @author gerdogdu
	 * @param Rehin/Teminat bilgileri
	 * @return PlBalance
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static String findPlList(String plContractno, String plReason, String rcvSubaccNoOid, String memberBySdrMbrIdOid,
			String memberByRcvMbrIdOid, String accountBySdrAccIdOid, String accountByRcvAccIdOid, String accountByPlRcvAccIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList.objid from PlList plList ");
			queryBuilder.append(" where plList.plContractno          = :plContractNo   ");
			queryBuilder.append("   and plList.plReason              = :plReason       ");
			queryBuilder.append("   and plList.rcvSubaccNoOid        = :rcvSubAccNoOid ");
			queryBuilder.append("   and plList.memberBySdrMbrIdOid   = :sdrMbrIdOid    ");
			queryBuilder.append("   and plList.memberByRcvMbrIdOid   = :rcvMbrIdOid    ");
			queryBuilder.append("   and plList.accountBySdrAccIdOid  = :sdrAccIdOid    ");
			queryBuilder.append("   and plList.accountByRcvAccIdOid  = :rcvAccIdOid    ");
			queryBuilder.append("   and plList.accountByPlRcvAccIdOid= :plRcvAccIdOid  ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PL_CONTRACT_NO    , plContractno);
			query.setParameter(QUERY_PARAM_PL_REASON         , plReason);
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, rcvSubaccNoOid);
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID    , memberBySdrMbrIdOid);
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID    , memberByRcvMbrIdOid);
			query.setParameter(QUERY_PARAM_SDR_ACC_ID_OID    , accountBySdrAccIdOid);
			query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID    , accountByRcvAccIdOid);
			query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID , accountByPlRcvAccIdOid);

			List<String> plListOidList = query.list();
			if (!plListOidList.isEmpty())
				return plListOidList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * Rehin/Teminat ile ilgili hataların bildirim sistemine gönderilmesini sağlar
	 * 
	 * @param inSp
	 * @throws KSPException
	 */
	public static void makeCollateralNotification(SP inSp) throws KSPException {
		String errCode    = inSp.existsKey(PARAM_KEY_ERROR_CODE)    ? inSp.getAsString(PARAM_KEY_ERROR_CODE)    : ErrorConstants._0000_errorCode;
		String errDetails = inSp.existsKey(PARAM_KEY_ERROR_DETAILS) ? inSp.getAsString(PARAM_KEY_ERROR_DETAILS) : "Başarılı";

		inSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		inSp.put(PARAM_KEY_ERROR_CODE, errCode);
		inSp.put(PARAM_KEY_ERROR_DETAILS, errDetails);
		ServiceExecuter.executeInNewTx(inSp);
	}
	
	public static void makeCollateralNotificationInTx(SP inSp) throws KSPException {
		String errCode    = inSp.existsKey(PARAM_KEY_ERROR_CODE)    ? inSp.getAsString(PARAM_KEY_ERROR_CODE)    : ErrorConstants._0000_errorCode;
		String errDetails = inSp.existsKey(PARAM_KEY_ERROR_DETAILS) ? inSp.getAsString(PARAM_KEY_ERROR_DETAILS) : "Başarılı";

		inSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		inSp.put(PARAM_KEY_ERROR_CODE, errCode);
		inSp.put(PARAM_KEY_ERROR_DETAILS, errDetails);
		ServiceExecuter.execute(inSp);
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST <br>
	 * <b>Amac: </b>Verilmiş hesaba ilişkin Rehin/Teminat bakiye listesindeki ek tanımları vermek için yazılmış bir servistir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ACCOUNT_OID, ISIN_MIC_OID(seçimlik), ADD_DEF_OID(seçimlik) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>TABLE</b>: RCV_MEMBER, CONTRACT_NO, RCV_ACCOUNT, SENDER_MEMBER, SENDER_ACCOUNT, RCV_SUBACCOUNT, ISIN_MIC, ADD_DEF_OID, PL_LIST_OID, AMOUNT
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
	public SP findAccountRelatedPlList(SP inSp) throws KSPException {
		SP outSp = new SP();

		try {
			Session session = HibernateUtil.getSession();

			String accountOid = inSp.get(PARAM_KEY_ACCOUNT_OID).toString();

			Query<PlList> query = null;
			if (!inSp.existsKey(PARAM_KEY_TYPE))
				query = session.createQuery("select plList from PlList plList where plList.accountBySdrAccIdOid =:accountOid");
			else {
				String sql = "";
				if (inSp.getAsStringNotFound(PARAM_KEY_TYPE).equals("TM50"))
					sql = "from PlList plList where plList.accountByRcvAccIdOid =:accountOid and plList.rcvSubaccNoOid = :rcvSubAccNoOid ";
				else
					sql = "from PlList plList where plList.accountByRcvAccIdOid =:accountOid";
				
				query = session.createQuery(sql);
			}

			query.setParameter(QUERY_PARAM_ACCOUNT_OID, accountOid);
			if (inSp.getAsStringNotFound(PARAM_KEY_TYPE).equals("TM50"))
				query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, inSp.getAsString(PARAM_KEY_SUB_ACCOUNT_OID));
			
			List<PlList> list = query.list();

			int size = 0;
			if (!list.isEmpty()) {
				
				String plListOid  = null;
				String isinMicOid = null;
				String addDefOid  = null;
				boolean orderByIsinMicOid = false;
				
				if (!inSp.existsKey(PARAM_KEY_ISIN_MIC_OID) || !inSp.existsKey(PARAM_KEY_ADD_DEF_OID)) {
					orderByIsinMicOid = true;
				}
				else {
					isinMicOid = inSp.getAsString(PARAM_KEY_ISIN_MIC_OID);
					addDefOid  = inSp.getAsString(PARAM_KEY_ADD_DEF_OID);
				}
				
				for (PlList plList : list) {
					plListOid = plList.getObjid();

					List<PlBalance> listNext = getPLBalanceList(plListOid, isinMicOid, addDefOid, false, orderByIsinMicOid);

					if (!listNext.isEmpty()) {
						for (PlBalance plBalance : listNext) {
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_RCV_MEMBER, plList.getMemberByRcvMbrIdOid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_CONTRACT_NO, plList.getPlContractno());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_RCV_ACCOUNT, plList.getAccountByRcvAccIdOid());
							outSp.put(PARAM_KEY_TABLE, size, MESSAGE_PARAM_SENDER_MEMBER_CODE, plList.getMemberBySdrMbrIdOid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_SENDER_ACCOUNT, plList.getAccountBySdrAccIdOid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_RCV_SUBACCOUNT, plList.getRcvSubaccNoOid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_ISIN_MIC, plBalance.getIsinsMicOid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_ADD_DEF_OID, plBalance.getSecAdditionalDefOid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_PL_LIST_OID, plList.getObjid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_AMOUNT, plBalance .getPlBalance().toString());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_SENDER_SUBACCOUNT, plList.getSdrSubaccNoOid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_PL_BALANCE_OID,plBalance.getObjid());
							outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_PL_BALANCE, plBalance.getPlBalance());

							if (inSp.existsKey(PARAM_KEY_FROM_WEB)) {
								outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_ISIN, getIsinFromIsinMicOid(plBalance.getIsinsMicOid()));
								outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_SENDER_MBR_ID,getMbrCodeFromOid(plList.getMemberBySdrMbrIdOid()));
							}
							
							size++;
							HibernateUtil.evict(plBalance);
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_FIND_ISIN_RELATED_PL_LISTS <br>
	 * <b>Amac: </b>Verilen ISIN-MIC ve opsiyonel olarak Ek Tanım Bilgisine gore PL-LIST ve PL-BALANCE tablolarından istenilen datayı döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN_MIC_OID, ADD_DEF_CODE(seçimlik), <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>TABLE</b>: RCV_MEMBER, RCV_ACCOUNT, RCV_SUBACCOUNT, ISIN_MIC_OID, ADD_DEF_OID, PL_LIST_OID, AMOUNT, SDR_MEMBER, SDR_ACC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_FIND_ISIN_RELATED_PL_LISTS)
	public SP findIsinRelatedPlLists(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String isinsMicOid = inSp.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String secAdditionalDefOid = inSp.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);

			List<PlBalance> plBalanceList = getPLBalanceList(null, isinsMicOid, secAdditionalDefOid, true, false);
			
			int size = 0;
			PlList plList;
			for (PlBalance plBalance : plBalanceList) {
				plList = session.get(PlList.class, plBalance.getPlOid());

				if (plList != null) {
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_RCV_MEMBER, plList.getMemberByRcvMbrIdOid());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_RCV_ACCOUNT, plList.getAccountByRcvAccIdOid());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_RCV_SUBACCOUNT, plList.getRcvSubaccNoOid());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_ISIN_MIC_OID, plBalance.getIsinsMicOid());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_ADD_DEF_OID, plBalance.getSecAdditionalDefOid());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_PL_LIST_OID, plList.getObjid());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_AMOUNT, plBalance.getPlBalance().toString());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_SDR_MEMBER, plList.getMemberBySdrMbrIdOid());
						outSp.put(PARAM_KEY_TABLE, size, PARAM_KEY_SDR_ACC, plList.getAccountBySdrAccIdOid());

						size++;
						HibernateUtil.evict(plList);
				} 
				HibernateUtil.evict(plBalance);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;

	}

	/**
	 * <b>Servis adi: </b>MKK_FIND_ISIN_RELATED_PL_LISTS_FOR_WEB <br>
	 * <b>Amac: </b>Verilen ISIN-MIC ve opsiyonel olarak Ek Tanım Bilgisine gore PL-LIST ve PL-BALANCE tablolarından istenilen datayı döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN_MIC_OID, ADD_DEF_CODE(seçimlik), <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>TABLE</b>: RCV_MEMBER, RCV_ACCOUNT, RCV_SUBACCOUNT, ISIN_MIC_OID, ADD_DEF_OID, PL_LIST_OID, AMOUNT, SDR_MEMBER, SDR_ACC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.MKK_FIND_ISIN_RELATED_PL_LISTS_FOR_WEB)
	public SP findRelatedPlListforWeb(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select m.mbrId, m.title,im.exchCode,im.groupCode, i.isin,sc.secClassCode,sum(pb.plBalance)");
			queryBuilder.append("  from PlList pl,PlBalance pb, AccountIdentity ai, IsinsMic im,Isin i ,Member m, SecClasses sc , SecType st");
			queryBuilder.append(" where pb.plOid = pl.objid ");
			queryBuilder.append("   and pl.accountBySdrAccIdOid = ai.account.objid");
			queryBuilder.append("   and ai.investor.registryNo =:registryNo");
			queryBuilder.append("   and pb.isinsMicOid = im.objid");
			queryBuilder.append("   and im.isin.objid = i.objid");
			queryBuilder.append("   and i.detClassCode = st.secTypeCode");
			queryBuilder.append("   and st.secClassCodeOid = sc.objid");
			queryBuilder.append("   and pl.memberBySdrMbrIdOid = m.objid");
			queryBuilder.append("   and pb.plBalance > 0");
			queryBuilder.append("   group by m.mbrId, m.title,im.exchCode,im.groupCode,i.isin,sc.secClassCode");

			int regNo = inSp.get(PARAM_KEY_REGISTRY_NO).toInteger();

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REGISTRY_NO, regNo);

			List<Object[]> list = query.list();
			Object[] rowData;
			for (int i = 0; i < list.size(); i++) {
				rowData = list.get(i);
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID, rowData[0].toString());
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_TITLE, rowData[1].toString());
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_EXCH_CODE, (null != rowData[2]) ? rowData[2].toString() : "");
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_GROUP_CODE, rowData[3].toString());
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, rowData[4].toString());
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_CLASS_CODE, rowData[5].toString());
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_PL_BALANCE, rowData[6].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_FIND_RELATED_PL_LIST <br>
	 * <b>Amac: </b>Verilmiş Rehin/Teminat özelliklerine göre Rehin/Teminat bakiye bilgilerini verir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PL_LIST_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>TABLE</b>: RCV_MEMBER, RCV_ACCOUNT, SENDER_MEMBER, SENDER_ACCOUNT, RCV_SUBACCOUNT, ISIN_MIC, ADD_DEF_OID, PL_LIST_OID, AMOUNT
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_FIND_RELATED_PL_LIST)
	public SP findRelatedPlList(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String plListOid = inSp.get(PARAM_KEY_PL_LIST_OID).toString();
			
			PlList plList = session.get(PlList.class, plListOid);
			
			if (plList != null) {
				List<PlBalance> listNext = getPLBalanceList(plListOid, null, null, false, false);
				if (!listNext.isEmpty()) {
					for (int j = 0; j < listNext.size(); j++) {
						PlBalance plBalance = listNext.get(j);
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_RCV_MEMBER    , plList.getMemberByRcvMbrIdOid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_RCV_ACCOUNT   , plList.getAccountByRcvAccIdOid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_SENDER_MEMBER , plList.getMemberBySdrMbrIdOid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_SENDER_ACCOUNT, plList.getAccountBySdrAccIdOid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_RCV_SUBACCOUNT, plList.getRcvSubaccNoOid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_ISIN_MIC      , plBalance.getIsinsMicOid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_ADD_DEF_OID   , plBalance.getSecAdditionalDefOid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_PL_LIST_OID   , plList.getObjid());
						outSp.put(PARAM_KEY_TABLE, j, PARAM_KEY_AMOUNT        , plBalance.getPlBalance().toString());
					}
				} 
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * MKK_RT_FIND_LIST_INFORMATION_BY_OID
	 * 
	 * Rehin/Teminat ile ilgili özellikleri verir
	 * 
	 * @author gerdogdu
	 * @param inSp
	 * @return Sp
	 * @throws KSPException
	 */

	/**
	 * <b>Servis adi: </b>MKK_RT_FIND_LIST_INFORMATION_BY_OID <br>
	 * <b>Amac: </b>Rehin/Teminat ile ilgili özellikleri verir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PL_LIST_OID <br>
	 * <b>Output:</b>RCV_MEMBER, RCV_ACCOUNT, RCV_SUBACCOUNT, PL_RCV_ACCOUNT, SENDER_MEMBER, SENDER_ACCOUNT, SENDER_SUBACCOUNT, SENDER_PL_BENEF_ACCOUNT, CONTRACT_NO, REASON
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
	public SP findPlListInformationByOid(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String plListOid = inSp.get(PARAM_KEY_PL_LIST_OID).toString();
		
			PlList plList = session.get(PlList.class, plListOid);
			
			if (plList != null) {
				outSp.put(PARAM_KEY_RCV_MEMBER       , plList.getMemberByRcvMbrIdOid());
				outSp.put(PARAM_KEY_RCV_ACCOUNT      , plList.getAccountByRcvAccIdOid());
				outSp.put(PARAM_KEY_RCV_SUBACCOUNT   , plList.getRcvSubaccNoOid());
				outSp.put(PARAM_KEY_SENDER_MEMBER    , plList.getMemberBySdrMbrIdOid());
				outSp.put(PARAM_KEY_SENDER_ACCOUNT   , plList.getAccountBySdrAccIdOid());
				outSp.put(PARAM_KEY_SENDER_SUBACCOUNT, plList.getSdrSubaccNoOid());
				outSp.put(PARAM_KEY_CONTRACT_NO      , plList.getPlContractno());
				outSp.put(PARAM_KEY_REASON           , plList.getPlReason());
				outSp.put(PARAM_KEY_PL_RCV_ACCOUNT   , plList.getAccountByPlRcvAccIdOid());
			}
			else
				throw new KSPException(RT06_errorCode,"İstenilen PlList Bilgisi Sistemde Bulunamadı!.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_INSERT_NEW_ENTRY <br>
	 * <b>Amac: </b>Haciz,İflas,Genel Kurul iptali için Rehin/Teminat dosyasına kabul onay statusu ile kayıt yaratır <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PL_LIST_OID, REASON, MSG_ID_OID, SENDER, ISIN_MIC_OID, ADD_DEF_OID, AMOUNT <br>
	 * <b>Output:</b>
	 * <ul>
	 * RCV_MBR_OID, RCV_ACC_OID, RCV_SUBACC_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY)
	public SP insertNewEntry(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			PlEntry plExit = null;
			PlEntry plEntry = null;
			PlTransaction altArtTransaction = null;
			PlTransaction newTransaction = new PlTransaction();
			
			Session session = HibernateUtil.getSession();

			String plListOid = inSp.get(PARAM_KEY_PL_LIST_OID).toString();
			String reason = inSp.get(PARAM_KEY_REASON).toString();
			String msgIdOid = inSp.get(PARAM_KEY_MSG_ID_OID).toString();
			String isinMicOid = inSp.get(PARAM_KEY_ISIN_MIC_OID).toString();
			String addDefOid = inSp.get(PARAM_KEY_ADD_DEF_OID).toString();
			String amount = inSp.get(PARAM_KEY_AMOUNT).toString();
			String hckalInstOid = inSp.getAsStringNotFound(PARAM_KEY_HCKAL_INST_OID);
			String subAccCodeOid = null;
			long msgSeqNo = 1;
			if (inSp.existsKey(PARAM_KEY_MSG_SEQ_NO))
				msgSeqNo = inSp.get(PARAM_KEY_MSG_SEQ_NO).toLong();

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				subAccCodeOid = tempSp.getAsString(QUERY_PARAM_SUB_ACC_OID);

			PlList plList = session.get(PlList.class, plListOid);
			
			if (plList != null) {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select pt from PlTransaction pt ");
				queryBuilder.append(" where pt.plOwnerAccIdOid = :plOwnerAccIdOid ");
				queryBuilder.append("   and pt.plOwnerMbrIdOid = :plOwnerMbrIdOid ");
				queryBuilder.append("   and pt.plContractNo    = :plContractNo  ");
				queryBuilder.append("   and pt.opStat = :opStat ");
				queryBuilder.append("   and pt.plType = :plType");
				queryBuilder.append("   and ((pt.rcvSubAccNoOid =:rcvSubAccNoOid and pt.rcvMbrIdOid =:rcvMbrIdOid and pt.rcvAccIdOid =:rcvAccIdOid and pt.altArtFlag =:altFlag) ");
				queryBuilder.append("         or ");
				queryBuilder.append("        (pt.sdrSubAccNoOid =:sdrSubAccNoOid and pt.sdrMbrIdOid =:sdrMbrIdOid and pt.sdrAccIdOid =:sdrAccIdOid and pt.altArtFlag =:artFlag))");

				Query<PlTransaction> altArtQuery = session.createQuery(queryBuilder.toString());
				altArtQuery.setParameter(QUERY_PARAM_PL_OWNER_ACC_ID_OID, plList.getAccountBySdrAccIdOid());
				altArtQuery.setParameter(QUERY_PARAM_PL_OWNER_MBR_ID_OID, plList.getMemberBySdrMbrIdOid());
				altArtQuery.setParameter(QUERY_PARAM_PL_CONTRACT_NO, plList.getPlContractno());
				altArtQuery.setParameter(QUERY_PARAM_OP_STAT, CollateralConstants.KABUL_ONAY);
				altArtQuery.setParameter(QUERY_PARAM_ALT_FLAG, CollateralConstants.ALT_FLAG);
				altArtQuery.setParameter(QUERY_PARAM_ART_FLAG, CollateralConstants.ART_FLAG);
				altArtQuery.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, plList.getRcvSubaccNoOid());
				altArtQuery.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, plList.getMemberByRcvMbrIdOid());
				altArtQuery.setParameter(QUERY_PARAM_RCV_ACC_ID_OID, plList.getAccountByPlRcvAccIdOid());
				altArtQuery.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, plList.getRcvSubaccNoOid());
				altArtQuery.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, plList.getMemberByRcvMbrIdOid());
				altArtQuery.setParameter(QUERY_PARAM_SDR_ACC_ID_OID, plList.getAccountByPlRcvAccIdOid());
				altArtQuery.setParameter(QUERY_PARAM_PL_TYPE, CollateralConstants.RT_GIRIS);

				List<PlTransaction> altArtList = altArtQuery.list();
				if (!altArtList.isEmpty()) {

					altArtTransaction = altArtList.get(0);

					if (altArtTransaction.getAltArtFlag().equals(CollateralConstants.ALT_FLAG)) {

						plEntry = new PlEntry();
						plEntry.setMsgIdOid(msgIdOid);
						plEntry.setMsgSeqNo(msgSeqNo);
						plEntry.setValorDate(new MKKDateTime(true).toDateString());
						plEntry.setPlType(CollateralConstants.RT_GIRIS);
						plEntry.setPlContractno(altArtTransaction.getPlContractNo());
						plEntry.setPlReason(altArtTransaction.getPlReason());
						plEntry.setMemberBySdrMbrIdOid(altArtTransaction.getSdrMbrIdOid());
						plEntry.setAccountBySdrAccIdOid(altArtTransaction.getSdrAccIdOid());
						plEntry.setSdrSubaccNoOid(altArtTransaction.getSdrSubAccNoOid());
						plEntry.setMemberByRcvMbrIdOid(altArtTransaction.getRcvMbrIdOid());
						plEntry.setAccountByPlRcvAccIdOid(altArtTransaction.getRcvAccIdOid());
						plEntry.setAccountByRcvAccIdOid(altArtTransaction.getRcvAccIdOid());
						plEntry.setRcvSubaccNoOid(altArtTransaction.getRcvSubAccNoOid());
						plEntry.setAmount(new BigDecimal(amount));
						plEntry.setOpStat(CollateralConstants.KABUL_ONAY);
						plEntry.setPlComment(reason);
						plEntry.setAltArtFlag(CollateralConstants.PL_TYPE_ALT_GIRIS);
						plEntry.setIsinsMicOid(isinMicOid);
						plEntry.setSecAdditionalDefOid(addDefOid);
						plEntry.setRecordStatus(STATUS_ACTIVE);
						if (StringUtils.isNotBlank(hckalInstOid))
							plEntry.setInstOid(hckalInstOid);

						session.save(plEntry);
						session.flush();

						HibernateUtil.evict(plEntry);

						plExit = new PlEntry();
						plExit.setMsgIdOid(msgIdOid);
						plExit.setMsgSeqNo(msgSeqNo);
						plExit.setValorDate(new MKKDateTime(true).toDateString());
						plExit.setPlType(CollateralConstants.RT_CIKIS);
						plExit.setPlContractno(altArtTransaction.getRelatedPlContractNo());
						plExit.setPlReason(altArtTransaction.getRelatedPlReason());
						plExit.setMemberBySdrMbrIdOid(altArtTransaction.getPlOwnerMbrIdOid());
						plExit.setAccountBySdrAccIdOid(altArtTransaction.getPlOwnerAccIdOid());
						plExit.setSdrSubaccNoOid(altArtTransaction.getPlOwnerSubAccNoOid());
						plExit.setMemberByRcvMbrIdOid(altArtTransaction.getSdrMbrIdOid());
						plExit.setAccountByRcvAccIdOid(altArtTransaction.getSdrAccIdOid());
						plExit.setRcvSubaccNoOid(altArtTransaction.getRcvSubAccNoOid());
						plExit.setAccountByPlRcvAccIdOid(altArtTransaction.getSdrAccIdOid());
						plExit.setAmount(new BigDecimal(amount));
						plExit.setOpStat(CollateralConstants.KABUL_ONAY);
						plExit.setPlComment(reason);
						plExit.setAltArtFlag(CollateralConstants.PL_TYPE_ALT_GIRIS);
						plExit.setIsinsMicOid(isinMicOid);
						plExit.setSecAdditionalDefOid(addDefOid);
						plExit.setRecordStatus(STATUS_ACTIVE);
						session.save(plExit);
						session.flush();

						HibernateUtil.evict(plExit);

					}
					else {// art

						plEntry = new PlEntry();
						plEntry.setMsgIdOid(msgIdOid);
						plEntry.setMsgSeqNo(msgSeqNo);
						plEntry.setValorDate(new MKKDateTime(true).toDateString());
						plEntry.setPlType(CollateralConstants.RT_GIRIS);
						plEntry.setPlContractno(altArtTransaction.getPlContractNo());
						plEntry.setPlReason(altArtTransaction.getPlReason());
						plEntry.setMemberBySdrMbrIdOid(altArtTransaction.getPlOwnerMbrIdOid());
						plEntry.setAccountBySdrAccIdOid(altArtTransaction.getPlOwnerAccIdOid());
						plEntry.setSdrSubaccNoOid(altArtTransaction.getPlOwnerSubAccNoOid());
						plEntry.setMemberByRcvMbrIdOid(altArtTransaction.getRcvMbrIdOid());
						plEntry.setAccountByPlRcvAccIdOid(altArtTransaction.getRcvAccIdOid());

						if (altArtTransaction.getSdrSubAccNoOid().equals(REHIN_VERILEN_KIYMETLER)) {
							plEntry.setAccountByRcvAccIdOid(altArtTransaction.getPlOwnerAccIdOid());
						}
						else if (altArtTransaction.getSdrSubAccNoOid().equals(REHIN_ALINAN_KIYMETLER)) {
							plEntry.setAccountByRcvAccIdOid(altArtTransaction.getRcvAccIdOid());
						}
						plEntry.setRcvSubaccNoOid(altArtTransaction.getRcvSubAccNoOid());
						plEntry.setAmount(new BigDecimal(amount));
						plEntry.setOpStat(CollateralConstants.KABUL_ONAY);
						plEntry.setPlComment(reason);
						plEntry.setAltArtFlag(CollateralConstants.PL_TYPE_ART_GIRIS);
						plEntry.setIsinsMicOid(isinMicOid);
						plEntry.setSecAdditionalDefOid(addDefOid);
						plEntry.setRecordStatus(STATUS_ACTIVE);
						if (StringUtils.isNotBlank(hckalInstOid))
							plEntry.setInstOid(hckalInstOid);

						session.save(plEntry);
						session.flush();

						HibernateUtil.evict(plEntry);

						plExit = new PlEntry();
						plExit.setMsgIdOid(msgIdOid);
						plExit.setMsgSeqNo(msgSeqNo);
						plExit.setValorDate(new MKKDateTime(true).toDateString());
						plExit.setPlType(CollateralConstants.RT_CIKIS);
						plExit.setPlContractno(altArtTransaction.getRelatedPlContractNo());
						plExit.setPlReason(altArtTransaction.getRelatedPlReason());
						plExit.setMemberBySdrMbrIdOid(altArtTransaction.getPlOwnerMbrIdOid());
						plExit.setAccountBySdrAccIdOid(altArtTransaction.getPlOwnerAccIdOid());
						plExit.setSdrSubaccNoOid(altArtTransaction.getPlOwnerSubAccNoOid());
						plExit.setMemberByRcvMbrIdOid(altArtTransaction.getSdrMbrIdOid());
						plExit.setAccountByPlRcvAccIdOid(altArtTransaction.getSdrAccIdOid());

						if (altArtTransaction.getSdrSubAccNoOid().equals(REHIN_VERILEN_KIYMETLER)) {
							plExit.setAccountByRcvAccIdOid(altArtTransaction.getPlOwnerAccIdOid());
						}
						else if (altArtTransaction.getSdrSubAccNoOid().equals(REHIN_ALINAN_KIYMETLER)) {
							plExit.setAccountByRcvAccIdOid(altArtTransaction.getSdrAccIdOid());
						}
						plExit.setRcvSubaccNoOid(altArtTransaction.getSdrSubAccNoOid());
						plExit.setAmount(new BigDecimal(amount));
						plExit.setOpStat(CollateralConstants.KABUL_ONAY);
						plExit.setPlComment(reason);
						plExit.setAltArtFlag(CollateralConstants.PL_TYPE_ART_GIRIS);
						plExit.setIsinsMicOid(isinMicOid);
						plExit.setSecAdditionalDefOid(addDefOid);
						plExit.setRecordStatus(STATUS_ACTIVE);
						session.save(plExit);
						session.flush();

						HibernateUtil.evict(plExit);
					}

					newTransaction.setAltArtFlag(altArtTransaction.getAltArtFlag());
					newTransaction.setMsgIdOid(msgIdOid);
					newTransaction.setOpStat(CollateralConstants.KABUL_ONAY);
					newTransaction.setPlContractNo(altArtTransaction.getPlContractNo());
					newTransaction.setPlOwnerAccIdOid(altArtTransaction.getPlOwnerAccIdOid());
					newTransaction.setPlOwnerMbrIdOid(altArtTransaction.getPlOwnerMbrIdOid());
					newTransaction.setPlOwnerSubAccNoOid(altArtTransaction.getPlOwnerSubAccNoOid());
					newTransaction.setPlReason(altArtTransaction.getPlReason());
					newTransaction.setPlType(altArtTransaction.getPlType());
					newTransaction.setRcvAccIdOid(altArtTransaction.getRcvAccIdOid());
					newTransaction.setRcvMbrIdOid(altArtTransaction.getRcvMbrIdOid());
					newTransaction.setRcvSubAccNoOid(altArtTransaction.getRcvSubAccNoOid());
					newTransaction.setRelatedPlContractNo(altArtTransaction.getRelatedPlContractNo());
					newTransaction.setRelatedPlReason(altArtTransaction.getPlReason());
					newTransaction.setRelPlTransactionOid(altArtTransaction.getObjid());
					newTransaction.setSdrAccIdOid(altArtTransaction.getSdrAccIdOid());
					newTransaction.setSdrMbrIdOid(altArtTransaction.getSdrMbrIdOid());
					newTransaction.setSdrSubAccNoOid(altArtTransaction.getSdrSubAccNoOid());
					session.save(newTransaction);
					session.flush();

				}
				else {

					plEntry = new PlEntry();
					plEntry.setMsgIdOid(msgIdOid);
					plEntry.setMsgSeqNo(msgSeqNo);
					plEntry.setValorDate(new MKKDateTime(true).toDateString());
					plEntry.setPlType(CollateralConstants.RT_GIRIS);
					plEntry.setPlContractno(plList.getPlContractno());
					plEntry.setPlReason(plList.getPlReason());
					plEntry.setMemberBySdrMbrIdOid(plList.getMemberBySdrMbrIdOid());
					plEntry.setMemberByRcvMbrIdOid(plList.getMemberByRcvMbrIdOid());
					plEntry.setAccountByRcvAccIdOid(plList.getAccountByRcvAccIdOid());
					plEntry.setAccountBySdrAccIdOid(plList.getAccountBySdrAccIdOid());
					plEntry.setAccountByPlRcvAccIdOid(plList.getAccountByPlRcvAccIdOid());
					plEntry.setAmount(new BigDecimal(amount));
					if (StringUtils.isNotBlank(hckalInstOid))
						plEntry.setInstOid(hckalInstOid);

					if (reason.equals("IFLAS"))
						plEntry.setSdrSubaccNoOid(subAccCodeOid);
					else if (reason.equals("HACIZ"))
						plEntry.setSdrSubaccNoOid(getSubAccountOid(HACZ));
					else
						plEntry.setSdrSubaccNoOid(subAccCodeOid);

					plEntry.setRcvSubaccNoOid(plList.getRcvSubaccNoOid());
					plEntry.setOpStat(CollateralConstants.KABUL_ONAY);
					plEntry.setPlComment(reason);
					plEntry.setIsinsMicOid(isinMicOid);
					plEntry.setSecAdditionalDefOid(addDefOid);
					plEntry.setRecordStatus(STATUS_ACTIVE);
					session.save(plEntry);
					session.flush();

					HibernateUtil.evict(plEntry);
				}

				queryBuilder = new StringBuilder();
				queryBuilder.append("select plBalance from PlBalance plBalance ");
				queryBuilder.append(" where plBalance.plOid= :plListOid ");
				queryBuilder.append("   and plBalance.isinsMicOid= :isinMicOid ");
				queryBuilder.append("   and plBalance.secAdditionalDefOid= :addDefCodeOid ");
						
				Query<PlBalance> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_PL_LIST_OID     , plList.getObjid());
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID    , isinMicOid);
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefOid);

				List<PlBalance> listNext = query.list();

				if (!listNext.isEmpty()) {

					PlBalance plBalance = listNext.get(0);
					
					int retryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("PL_BALANCE_LOCK_RETRY_COUNT", "10"));
					EntityUtil.lockObjectWithRetry(plBalance, retryCount);

					plBalance.setPlBalance(plBalance.getPlBalance().add(new BigDecimal(amount)));
					session.update(plBalance);
					session.flush();

					if (altArtTransaction != null) {
						queryBuilder = new StringBuilder();
						queryBuilder.append("select pt from PlTransaction pt  ");
						queryBuilder.append(" where pt.plOwnerAccIdOid = :plOwnerAccIdOid ");
						queryBuilder.append("   and pt.plOwnerMbrIdOid = :plOwnerMbrIdOid ");
						queryBuilder.append("   and pt.plContractNo = :plContractNo ");
						queryBuilder.append("   and pt.opStat = :opStat");
						queryBuilder.append("   and pt.altArtFlag =:altFlag  ");
						queryBuilder.append("   and pt.rcvSubAccNoOid =:rcvSubAccNoOid ");
						queryBuilder.append("   and pt.rcvMbrIdOid =:rcvMbrIdOid ");
						queryBuilder.append("   and pt.rcvAccIdOid =:rcvAccIdOid ");
						queryBuilder.append("   and pt.sdrSubAccNoOid =:sdrSubAccNoOid ");
						queryBuilder.append("   and pt.sdrMbrIdOid =:sdrMbrIdOid ");
						queryBuilder.append("   and pt.sdrAccIdOid =:sdrAccIdOid ");
						queryBuilder.append("   and pt.plOwnerSubAccNoOid =:plOwnerSubAccOid");
						queryBuilder.append("   and pt.plType =:plType  ");
						queryBuilder.append("   and pt.plBalanceOid =:plBalanceOid");
						
						Query<PlTransaction> queryTransaction = session.createQuery(queryBuilder.toString());
						queryTransaction.setParameter(QUERY_PARAM_PL_OWNER_ACC_ID_OID, altArtTransaction.getPlOwnerAccIdOid());
						queryTransaction.setParameter(QUERY_PARAM_PL_OWNER_MBR_ID_OID, altArtTransaction.getPlOwnerMbrIdOid());
						queryTransaction.setParameter(QUERY_PARAM_PL_CONTRACT_NO, altArtTransaction.getPlContractNo());
						queryTransaction.setParameter(QUERY_PARAM_OP_STAT, altArtTransaction.getOpStat());
						queryTransaction.setParameter(QUERY_PARAM_ALT_FLAG, altArtTransaction.getAltArtFlag());
						queryTransaction.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, altArtTransaction.getRcvSubAccNoOid());
						queryTransaction.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, altArtTransaction.getRcvMbrIdOid());
						queryTransaction.setParameter(QUERY_PARAM_RCV_ACC_ID_OID, altArtTransaction.getRcvAccIdOid());
						queryTransaction.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, altArtTransaction.getSdrSubAccNoOid());
						queryTransaction.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, altArtTransaction.getSdrMbrIdOid());
						queryTransaction.setParameter(QUERY_PARAM_SDR_ACC_ID_OID, altArtTransaction.getSdrAccIdOid());
						queryTransaction.setParameter(QUERY_PARAM_PL_TYPE, altArtTransaction.getPlType());
						queryTransaction.setParameter(QUERY_PARAM_PL_BALANCE_OID, plBalance.getObjid());
						queryTransaction.setParameter("plOwnerSubAccOid", altArtTransaction.getPlOwnerSubAccNoOid());
						List<PlTransaction> listTrans = queryTransaction.list();
						if (!listTrans.isEmpty()) {
							PlTransaction plTrans = listTrans.get(0);
							plTrans.setOpStat(CollateralConstants.BAKIYE_BEKLEYEN);
							session.update(plTrans);
							session.flush();
						}

						newTransaction.setPlBalanceOid(plBalance.getObjid());
						session.update(newTransaction);
						session.flush();
					}
					
					HibernateUtil.evict(plBalance);
				}
				else {

					PlBalance plBalance = new PlBalance();
					plBalance.setBalDate(new MKKDateTime(true).toDateString());
					plBalance.setIsinsMicOid(isinMicOid);
					plBalance.setPlBalance(new BigDecimal(amount));
					plBalance.setRecordStatus(STATUS_ACTIVE);
					plBalance.setSecAdditionalDefOid(addDefOid);
					plBalance.setPlOid(plListOid);
					session.save(plBalance);
					session.flush();

					if (altArtTransaction != null) {

						plBalance.setAltArtFlag(altArtTransaction.getAltArtFlag());
						session.update(plBalance);
						session.flush();

						newTransaction.setPlBalanceOid(plBalance.getObjid());
						session.update(newTransaction);
						session.flush();

					}
					HibernateUtil.evict(plBalance);
				}

				outSp.put(PARAM_KEY_RCV_MBR_OID, plList.getMemberByRcvMbrIdOid());
				outSp.put(PARAM_KEY_RCV_ACC_OID, plList.getAccountByRcvAccIdOid());
				outSp.put(PARAM_KEY_RCV_SUBACC_OID, plList.getRcvSubaccNoOid());

				HibernateUtil.evict(altArtTransaction);
				HibernateUtil.evict(newTransaction);
				HibernateUtil.evict(plList);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID <br>
	 * <b>Amac: </b>Verilmiş olan Rehin/Teminat özelliği ile yeni bir Rehin/Teminat giriş kayıtı yaratılır <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PL_OID, REASON, MSG_ID_OID, SENDER, ISIN_MIC_OID, ADD_DEF_OID, AMOUNT, TOTAL_AMOUNT <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID)
	public SP insertNewExitEntryWithPlOid(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String plOid        = inSp.getAsString(PARAM_KEY_PL_OID);
			String reason       = inSp.getAsString(PARAM_KEY_REASON);
			String msgIdOid     = inSp.getAsString(PARAM_KEY_MSG_ID_OID);
			String isinMicOid   = inSp.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String addDefOid    = inSp.getAsString(PARAM_KEY_ADD_DEF_OID);
			String amount       = inSp.existsKey(PARAM_KEY_AMOUNT) ? inSp.get(PARAM_KEY_AMOUNT).toString() : null;
			String totalAmount  = inSp.existsKey(PARAM_KEY_TOTAL_AMOUNT) ? inSp.get(PARAM_KEY_TOTAL_AMOUNT).toString() : null;
			String hczkoInstOid = inSp.getAsStringNotFound(PARAM_KEY_HCZKO_INST_OID);
			long msgSeqNo = 1;
			if (inSp.existsKey(PARAM_KEY_MSG_SEQ_NO))
				msgSeqNo = inSp.get(PARAM_KEY_MSG_SEQ_NO).toLong();

			String subAccCodeOid = null;
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				subAccCodeOid = tempSp.getAsString(QUERY_PARAM_SUB_ACC_OID);

			PlList plList = session.get(PlList.class, plOid);
			
			if (plList != null) {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select plBalance from PlBalance plBalance ");
				queryBuilder.append(" where plBalance.plOid = :plListOid");
				queryBuilder.append("   and plBalance.isinsMicOid = :isinMicOid ");
				queryBuilder.append("   and plBalance.secAdditionalDefOid=:addDefCodeOid");
						
				Query<PlBalance> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_PL_LIST_OID, plOid);
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefOid);

				List<PlBalance> listNext = query.list();
				if (!listNext.isEmpty()) {
					PlEntry plExitEntry = null;
					PlBalance plBalance = listNext.get(0);
					
					CollateralUtil.lockObjectWithNoWait(plBalance);
					
					if (null != amount && plBalance.getPlBalance().compareTo(new BigDecimal(amount)) < 0)
						throw new KSPException(ErrorConstants.B077_errorCode, "Saklamacı hesaptaki rüçhan kıymeti rehin detay bakiyesi yeterli değildir.");

					if (StringUtils.equals(plBalance.getAltArtFlag(), CollateralConstants.ALT_FLAG)
							|| StringUtils.equals(plBalance.getAltArtFlag(), CollateralConstants.ART_FLAG)) {
						List<PlTransaction> transactions = getPlTransactions(plBalance.getObjid(), CollateralConstants.KABUL_ONAY, CollateralConstants.RT_GIRIS, plBalance.getAltArtFlag());
						if (!transactions.isEmpty()) {
							PlTransaction plTransaction = transactions.get(0);

							if (plBalance.getAltArtFlag().equals(CollateralConstants.ALT_FLAG)) {

								PlEntry entry = new PlEntry();
								entry.setPlType(CollateralConstants.RT_CIKIS);
								entry.setMsgIdOid(msgIdOid);
								entry.setMsgSeqNo(msgSeqNo);
								entry.setPlContractno(plTransaction.getPlContractNo());
								entry.setPlReason(plTransaction.getPlReason());
								entry.setMemberBySdrMbrIdOid(plTransaction.getSdrMbrIdOid());
								entry.setAccountBySdrAccIdOid(plTransaction.getSdrAccIdOid());
								entry.setSdrSubaccNoOid(plTransaction.getSdrSubAccNoOid());
								entry.setMemberByRcvMbrIdOid(plTransaction.getRcvMbrIdOid());
								entry.setAccountByPlRcvAccIdOid(plTransaction.getRcvAccIdOid());
								entry.setAccountByRcvAccIdOid(plTransaction.getRcvAccIdOid());
								entry.setRcvSubaccNoOid(plTransaction.getRcvSubAccNoOid());
								entry.setIsinsMicOid(plBalance.getIsinsMicOid());
								entry.setSecAdditionalDefOid(plBalance.getSecAdditionalDefOid());
								if (totalAmount != null)
									entry.setAmount(plBalance.getPlBalance());
								else
									entry.setAmount(new BigDecimal(amount));
								
								entry.setOpStat(CollateralConstants.KABUL_ONAY);
								entry.setPlComment(reason);
								entry.setValorDate(new MKKDateTime(true).toDateString());
								entry.setAltArtFlag(CollateralConstants.PL_TYPE_ALT_CIKIS);
								entry.setRecordStatus(STATUS_ACTIVE);
								if (StringUtils.isNotBlank(hczkoInstOid)) {
									entry.setInstOid(hczkoInstOid);
									plExitEntry = entry;
								}

								session.save(entry);
								session.flush();
								HibernateUtil.evict(entry);

								entry = new PlEntry();
								entry.setPlType(CollateralConstants.RT_GIRIS);
								entry.setMsgIdOid(msgIdOid);
								entry.setMsgSeqNo(msgSeqNo);
								entry.setValorDate(new MKKDateTime(true).toDateString());
								entry.setPlContractno(plTransaction.getRelatedPlContractNo());
								entry.setPlReason(plTransaction.getRelatedPlReason());
								entry.setMemberBySdrMbrIdOid(plTransaction.getPlOwnerMbrIdOid());
								entry.setAccountBySdrAccIdOid(plTransaction.getPlOwnerAccIdOid());
								entry.setSdrSubaccNoOid(plTransaction.getPlOwnerSubAccNoOid());
								entry.setMemberByRcvMbrIdOid(plTransaction.getSdrMbrIdOid());
								entry.setAccountByPlRcvAccIdOid(plTransaction.getSdrAccIdOid());
								entry.setAccountByRcvAccIdOid(plTransaction.getSdrAccIdOid());
								entry.setRcvSubaccNoOid(plTransaction.getRcvSubAccNoOid());
								entry.setIsinsMicOid(plBalance.getIsinsMicOid());
								entry.setSecAdditionalDefOid(plBalance.getSecAdditionalDefOid());
								if (totalAmount != null)
									entry.setAmount(plBalance.getPlBalance());
								else
									entry.setAmount(new BigDecimal(amount));
								
								entry.setOpStat(CollateralConstants.KABUL_ONAY);
								entry.setAltArtFlag(CollateralConstants.PL_TYPE_ALT_CIKIS);
								entry.setPlComment(reason);
								entry.setRecordStatus(STATUS_ACTIVE);
								session.save(entry);
								session.flush();
								HibernateUtil.evict(entry);

								if (totalAmount != null)
									plBalance.setPlBalance(new BigDecimal(0));
								else
									plBalance.setPlBalance(plBalance.getPlBalance().subtract(new BigDecimal(amount)));

								session.update(plBalance);
								session.flush();

							}
							else if (plBalance.getAltArtFlag().equals(CollateralConstants.ART_FLAG)) {

								PlEntry entry = new PlEntry();
								entry.setPlType(CollateralConstants.RT_CIKIS);
								entry.setMsgIdOid(msgIdOid);
								entry.setMsgSeqNo(msgSeqNo);
								entry.setPlContractno(plTransaction.getPlContractNo());
								entry.setPlReason(plTransaction.getRelatedPlReason());
								entry.setMemberBySdrMbrIdOid(plTransaction.getPlOwnerMbrIdOid());
								entry.setAccountBySdrAccIdOid(plTransaction.getPlOwnerAccIdOid());
								entry.setSdrSubaccNoOid(plTransaction.getPlOwnerSubAccNoOid());
								entry.setMemberByRcvMbrIdOid(plTransaction.getSdrMbrIdOid());
								entry.setAccountByRcvAccIdOid(getSubAccCodeFromOid(plTransaction.getSdrSubAccNoOid()).equals(REHIN_VERILEN_KIYMETLER) ? plTransaction.getPlOwnerAccIdOid() : plTransaction.getSdrAccIdOid());
								entry.setAccountByPlRcvAccIdOid(plTransaction.getSdrAccIdOid());
								entry.setRcvSubaccNoOid(plTransaction.getSdrSubAccNoOid());
								entry.setIsinsMicOid(plBalance.getIsinsMicOid());
								entry.setSecAdditionalDefOid(plBalance.getSecAdditionalDefOid());
								if (totalAmount != null)
									entry.setAmount(plBalance.getPlBalance());
								else
									entry.setAmount(new BigDecimal(amount));
								
								entry.setOpStat(CollateralConstants.KABUL_ONAY);
								entry.setPlComment(reason);
								entry.setValorDate(new MKKDateTime(true).toDateString());
								entry.setAltArtFlag(CollateralConstants.PL_TYPE_ART_CIKIS);
								if (StringUtils.isNotBlank(hczkoInstOid)) {
									entry.setInstOid(hczkoInstOid);
									plExitEntry = entry;
								}

								session.save(entry);
								session.flush();

								entry = new PlEntry();
								entry.setPlType(CollateralConstants.RT_GIRIS);
								entry.setMsgIdOid(msgIdOid);
								entry.setMsgSeqNo(msgSeqNo);
								entry.setValorDate(new MKKDateTime(true).toDateString());
								entry.setPlContractno(plTransaction.getPlContractNo());
								entry.setPlReason(plTransaction.getPlReason());
								entry.setMemberBySdrMbrIdOid(plTransaction.getPlOwnerMbrIdOid());
								entry.setAccountBySdrAccIdOid(plTransaction.getPlOwnerAccIdOid());
								entry.setSdrSubaccNoOid(plTransaction.getPlOwnerSubAccNoOid());
								entry.setMemberByRcvMbrIdOid(plTransaction.getRcvMbrIdOid());
								entry.setAccountByPlRcvAccIdOid(plTransaction.getRcvAccIdOid());
								entry.setAccountByRcvAccIdOid(getSubAccCodeFromOid(plTransaction.getSdrSubAccNoOid()).equals(REHIN_VERILEN_KIYMETLER) ? plTransaction.getPlOwnerAccIdOid() : plTransaction.getRcvAccIdOid());
								entry.setRcvSubaccNoOid(plTransaction.getRcvSubAccNoOid());
								entry.setIsinsMicOid(plBalance.getIsinsMicOid());
								entry.setSecAdditionalDefOid(plBalance.getSecAdditionalDefOid());
								if (totalAmount != null)
									entry.setAmount(plBalance.getPlBalance());
								else
									entry.setAmount(new BigDecimal(amount));
								
								entry.setOpStat(CollateralConstants.KABUL_ONAY);
								entry.setAltArtFlag(CollateralConstants.PL_TYPE_ART_CIKIS);
								entry.setPlComment(reason);
								entry.setRecordStatus(STATUS_ACTIVE);
								session.save(entry);
								session.flush();
								HibernateUtil.evict(entry);

								if (totalAmount != null)
									plBalance.setPlBalance(new BigDecimal(0));
								else
									plBalance.setPlBalance(plBalance.getPlBalance().subtract(new BigDecimal(amount)));

								session.update(plBalance);
								session.flush();
							}

							PlTransaction newTransaction = new PlTransaction();
							newTransaction.setAltArtFlag(plTransaction.getAltArtFlag());
							newTransaction.setMsgIdOid(msgIdOid);
							newTransaction.setOpStat(CollateralConstants.KABUL_ONAY);
							newTransaction.setPlContractNo(plTransaction.getPlContractNo());
							newTransaction.setPlOwnerAccIdOid(plTransaction.getPlOwnerAccIdOid());
							newTransaction.setPlOwnerMbrIdOid(plTransaction.getPlOwnerMbrIdOid());
							newTransaction.setPlOwnerSubAccNoOid(plTransaction.getPlOwnerSubAccNoOid());
							newTransaction.setPlReason(plTransaction.getPlReason());
							newTransaction.setPlType(CollateralConstants.RT_CIKIS);
							newTransaction.setRcvAccIdOid(plTransaction.getRcvAccIdOid());
							newTransaction.setRcvMbrIdOid(plTransaction.getRcvMbrIdOid());
							newTransaction.setRcvSubAccNoOid(plTransaction.getRcvSubAccNoOid());
							newTransaction.setRelatedPlContractNo(plTransaction.getRelatedPlContractNo());
							newTransaction.setRelatedPlReason(plTransaction.getPlReason());
							newTransaction.setRelPlTransactionOid(plTransaction.getObjid());
							newTransaction.setSdrAccIdOid(plTransaction.getSdrAccIdOid());
							newTransaction.setSdrMbrIdOid(plTransaction.getSdrMbrIdOid());
							newTransaction.setSdrSubAccNoOid(plTransaction.getSdrSubAccNoOid());
							newTransaction.setPlBalanceOid(plBalance.getObjid());
							session.save(newTransaction);
							session.flush();

							if (plBalance.getPlBalance().compareTo(BigDecimal.valueOf(0)) == 0) {
								plTransaction.setOpStat(CollateralConstants.BAKIYE_BEKLEYEN);
								session.update(plTransaction);
								session.flush();
							}
							HibernateUtil.evict(newTransaction);
							HibernateUtil.evict(plTransaction);
						}
						else {
							MkkLogger.log(MkkLevel.INFO, "PL_BALANCE objid: " + plBalance.getObjid() + " olan PL_TRANSACTIONS kaydı bulunamadi.");
							throw new KSPException(ErrorConstants.RT56_errorCode, "Art-Alt rehin hareket kaydı bulunamamıştır.");
						}
					}
					else {
						PlEntry plEntry = new PlEntry();
						plEntry.setMsgIdOid(msgIdOid);
						plEntry.setMsgSeqNo(msgSeqNo);
						plEntry.setValorDate(new MKKDateTime(true).toDateString());
						plEntry.setPlType(CollateralConstants.RT_CIKIS);
						plEntry.setPlContractno(plList.getPlContractno());
						plEntry.setPlReason(plList.getPlReason());
						plEntry.setMemberBySdrMbrIdOid(plList.getMemberBySdrMbrIdOid());
						plEntry.setMemberByRcvMbrIdOid(plList.getMemberByRcvMbrIdOid());
						plEntry.setAccountByRcvAccIdOid(plList.getAccountByRcvAccIdOid());
						plEntry.setAccountBySdrAccIdOid(plList.getAccountBySdrAccIdOid());
						plEntry.setAccountByPlRcvAccIdOid(plList.getAccountByPlRcvAccIdOid());

						if (reason.equals("IFLAS"))
							plEntry.setSdrSubaccNoOid(subAccCodeOid);
						else if (reason.equals("HACIZ"))
							plEntry.setSdrSubaccNoOid(getSubAccountOid(HACZ));
						else
							plEntry.setSdrSubaccNoOid(subAccCodeOid);

						plEntry.setRcvSubaccNoOid(plList.getRcvSubaccNoOid());
						plEntry.setOpStat(CollateralConstants.KABUL_ONAY);
						plEntry.setPlComment(reason);

						if (totalAmount != null)
							plEntry.setAmount(plBalance.getPlBalance());
						else
							plEntry.setAmount(new BigDecimal(amount));

						plEntry.setIsinsMicOid(plBalance.getIsinsMicOid());
						plEntry.setSecAdditionalDefOid(plBalance.getSecAdditionalDefOid());
						plEntry.setRecordStatus(STATUS_ACTIVE);
						if (StringUtils.isNotBlank(hczkoInstOid)) {
							plEntry.setInstOid(hczkoInstOid);
							plExitEntry = plEntry;
						}

						session.save(plEntry);
						session.flush();

						if (totalAmount != null)
							plBalance.setPlBalance(new BigDecimal(0));
						else
							plBalance.setPlBalance(plBalance.getPlBalance().subtract(new BigDecimal(amount)));

						session.update(plBalance);
						session.flush();
						HibernateUtil.evict(plEntry);
					}

					HibernateUtil.evict(plBalance);

					// Update elus isin balance entry record for DGS. (isRealize = true for HACIZ)
					if (plExitEntry != null && StringUtils.isNotBlank(hczkoInstOid))
						updateElusEntryRecord(plExitEntry, hczkoInstOid, reason.equals("HACIZ"));
						
				}
				else {
					outSp.put(PARAM_KEY_HAS_BALANCE_ENTRY, false);
				}

				HibernateUtil.evict(plList);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	/**
	 * Verilen Rehin/Teminat satış bilgisinin son satış olup olmadığını kontrol eder
	 * 
	 * @author gerdogdu
	 * @param İlgili satış mesajı
	 * @return boolean
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static boolean isLastPlSalesRecord(PlSalesEntry plSalesEntry, int reason) throws KSPException {
		boolean isLastSales = false;
		try {
			Session session = HibernateUtil.getSession();

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, plSalesEntry.getMsgIdOid());
			tempSp = ServiceExecuter.execute(tempSp);
			
			String msgId = tempSp.getAsString(MESSAGE_PARAM_MESSAGE_ID);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" from PlSalesEntry plSales  ");
			queryBuilder.append("where plSales.opStat=:opStat  ");
			queryBuilder.append("  and plSales.plSdrMbrIdOid=:plSdrMbrIdOid  ");
			queryBuilder.append("  and plSales.member=:memberCode  ");
			queryBuilder.append("  and plSales.plContractno=:plContractNo  ");
			queryBuilder.append("  and plSales.accountBySdrAccIdOid=:accountBySdrAccIdOid  ");
			queryBuilder.append("  and plSales.sdrSubaccNoOid=:sdrSubAccNoOid  ");
			queryBuilder.append("  and plSales.isinMicOid=:isinMicOid  ");
			queryBuilder.append("  and plSales.plRcvAccIdOid =:plRcvAccIdOid  ");
			queryBuilder.append("  and plSales.addDefCodeOid=:addDefCodeOid ");
			
			if (reason == 1)
				queryBuilder.append(" and plSales.retransferFlag=:retransferFlag");

			Query<PlSalesEntry> query = session.createQuery(queryBuilder.toString());
			if (reason == 1)
				query.setParameter("retransferFlag", "N");

			query.setParameter(QUERY_PARAM_OP_STAT              , CollateralConstants.ONAY);
			query.setParameter(QUERY_PARAM_PL_SDR_MBR_ID_OID    , plSalesEntry.getPlSdrMbrIdOid());
			query.setParameter(QUERY_PARAM_MEMBER_CODE          , plSalesEntry.getMember());
			query.setParameter(QUERY_PARAM_PL_CONTRACT_NO       , plSalesEntry.getPlContractno());
			query.setParameter(QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID, plSalesEntry.getAccountBySdrAccIdOid());
			query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID   , plSalesEntry.getSdrSubaccNoOid());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID         , plSalesEntry.getIsinMicOid());
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID     , plSalesEntry.getAddDefCodeOid());
			query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID    , plSalesEntry.getPlRcvAccIdOid());
		
			List<PlSalesEntry> list = query.list();
			if (!list.isEmpty()) {
				for (PlSalesEntry plSalesOther : list) {
					if (!plSalesOther.equals(plSalesEntry)) {
						String findMsgId = null;

						tempSp.clear();
						tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
						tempSp.put(MESSAGE_PARAM_MESSAGE_OID, plSalesOther.getMsgIdOid());
						tempSp = ServiceExecuter.execute(tempSp);
						findMsgId = tempSp.getAsString(MESSAGE_PARAM_MESSAGE_ID);

						if (Integer.parseInt(findMsgId) > Integer.parseInt(msgId))
							isLastSales = true;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return isLastSales;
	}

	/**
	 * <b>Servis adi: </b>MKK_INST_RTBALANCE_BY_REG_NO <br>
	 * <b>Amac: </b>Registry No su verilen yatırımcıya ait tüm Rehin / Teminat bilgilerinin detaylarını döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>BALANCE</b>: MIC, MIC_OBJID, ISIN_OBJID, ADD_DEF_CODE, ADD_DEF_CODE_OBJID,SUB_ACC_CODE, SUB_ACC_CODE_OBJID, RCV_MBR_ID, RCV_ACC_NO, RCV_MBR_OBJID, RCV_ACC_OBJID, ISIN_MIC_OBJID,
	 * PL_LIST_OID, BALANCE
	 * 
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_INST_RTBALANCE_BY_REG_NO)
	public SP getPLBalanceByRegNo(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select sec.mic.mic, sec.mic.objid, sec.isin.isin, sec.isin.objid, add.addDefCode, add.objid, sub.subAccCode, sub.objid,");
			queryBuilder.append("       aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, pll.memberByRcvMbrIdOid, pll.accountByRcvAccIdOid, sec.objid, pll.objid, sum(plb.plBalance) ");
			queryBuilder.append("  from AccsInMbr aim, PlBalance plb, PlList pll, SubAccount sub, SecAdditionalDef add, IsinsMic sec,  AccountIdentity acId ");
			queryBuilder.append(" where aim.account.objid=pll.accountByRcvAccIdOid ");
			queryBuilder.append("   and pll.rcvSubaccNoOid=sub.objid ");
			queryBuilder.append("   and plb.secAdditionalDefOid=add.objid ");
			queryBuilder.append("   and plb.isinsMicOid=sec.objid ");
			queryBuilder.append("   and acId.account.objid=pll.accountBySdrAccIdOid ");
			queryBuilder.append("   and pll.objid=plb.plOid ");
			queryBuilder.append("   and acId.investor.registryNo=:registryNo ");
			queryBuilder.append(" group by sec.mic.mic,sec.mic.objid, sec.isin.isin,sec.isin.objid, add.addDefCode,");
			queryBuilder.append("          add.objid,sub.subAccCode,sub.objid, aim.memberByMbrIdOid.mbrId,aim.mbrAccNo, pll.memberByRcvMbrIdOid,pll.accountByRcvAccIdOid,sec.objid,pll.objid ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REGISTRY_NO, spin.get(PARAM_KEY_REGISTRY_NO).toInteger());

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_MIC, row[0].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_MIC_OBJID, row[1].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN, row[2].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_OBJID, row[3].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE, row[4].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE_OBJID, row[5].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_SUB_ACC_CODE, row[6].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_SUB_ACC_CODE_OBJID, row[7].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_MBR_ID, row[8].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_ACC_NO, row[9].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_MBR_OBJID, row[10].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_ACC_OBJID, row[11].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_MIC_OBJID, row[12].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_PL_LIST_OID, row[13].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE, row[14].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_PLBALANCE_BY_ADD_DEF_CODE_OID <br>
	 * <b>Amac: </b>Verilen Ek tanıma ait bütün kayıt bilgilerini PL_BALANCE tablosundan döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SEC_ADD_DEF_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>BALANCE</b>: ISIN_MIC_OBJID, ADD_DEF_OID, PL_LIST_OID, PL_BALANCE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_PLBALANCE_BY_ADD_DEF_CODE_OID)
	public SP getPLBalanceByAddDefCodeOid(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pl, plb from PlBalance plb, PlList pl  ");
			queryBuilder.append(" where plb.secAdditionalDefOid = :addDefCodeOid");
			queryBuilder.append("   and plb.isinsMicOid = :isinMicOid");
			queryBuilder.append("   and plb.plBalance > 0");
			queryBuilder.append("   and plb.plOid = pl.objid ");
			queryBuilder.append("   and pl.accountByRcvAccIdOid = :accountOid ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			String secAddDefOid   = spin.getAsString(PARAM_KEY_SEC_ADD_DEF_OID);
			String isinMicOid     = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String rcvCsdAccIdOid = spin.getAsString(PARAM_KEY_RCV_CSD_ACC_ID_OID);

			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, secAddDefOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_ACCOUNT_OID, rcvCsdAccIdOid);

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row =  list.get(i);
				PlList pl = (PlList) row[0];
				PlBalance plb = (PlBalance) row[1];

				spout.put(PARAM_KEY_BALANCE, i, "PL_LIST_RCV_ACCOUNT_OID", pl.getAccountByRcvAccIdOid());
				spout.put(PARAM_KEY_BALANCE, i, "PL_LIST_RCV_SUBACCOUNT_OID", pl.getRcvSubaccNoOid());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_MIC_OBJID, plb.getIsinsMicOid());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_OID, plb.getSecAdditionalDefOid());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_PL_LIST_OID, plb.getPlOid());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_PL_BALANCE, plb.getPlBalance());
				HibernateUtil.evict(pl);
				HibernateUtil.evict(plb);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
	
	@SuppressWarnings("unchecked")
	public static List<PlBalance> getPLBalanceList(String plListOid, String isinMicOid, String addDefOid, boolean isBalanceGreaterThenZero, boolean orderByIsinMicOid) throws KSPException {
		try {
			if(StringUtils.isEmpty(plListOid) && StringUtils.isEmpty(isinMicOid) && StringUtils.isEmpty(addDefOid)) {
				MkkLogger.log(MkkLevel.WARN, "getPLBalanceList >> All parameters are empty !! Return empty list");
				return new ArrayList<>();
			}
			
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plBalance from PlBalance plBalance  ");
			queryBuilder.append(" where 1 = 1 ");
			if(StringUtils.isNotEmpty(plListOid))
				queryBuilder.append(" and plBalance.plOid = :plListOid ");
			
			if(StringUtils.isNotEmpty(isinMicOid))
				queryBuilder.append(" and plBalance.isinsMicOid = :isinMicOid ");
			
			if(StringUtils.isNotEmpty(addDefOid))
				queryBuilder.append(" and plBalance.secAdditionalDefOid = :addDefCodeOid ");
			
			if(isBalanceGreaterThenZero)
				queryBuilder.append(" and plBalance.plBalance > 0");
				
			if(orderByIsinMicOid)
				queryBuilder.append(" order by plBalance.isinsMicOid ");
			
			Query<PlBalance> query = session.createQuery(queryBuilder.toString());
			if(StringUtils.isNotEmpty(plListOid))
				query.setParameter(QUERY_PARAM_PL_LIST_OID , plListOid);
			if(StringUtils.isNotEmpty(isinMicOid))
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID , isinMicOid);
			if(StringUtils.isNotEmpty(addDefOid))
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID , addDefOid);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_FIND_PL_LIST_OID <br>
	 * <b>Amac: </b>PL_LIST tablosundan verilen PL_LIST recordu bilgilerine göre OID yi dönen bir metod <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CONTRACT_NO, PL_REASON, RCV_SUBACC_OID, SDR_MBR_ID_OID, RCV_MBR_ID_OID, BENEF_ACC_ID_OID, PL_RCV_ACC_ID_OID, SDR_ACC_ID_OID, RCV_ACC_ID_OID <br>
	 * <b>Output:</b>PL_LIST_OID
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_FIND_PL_LIST_OID)
	public SP findPlListOid(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();

			String plContractno = spin.getAsString(PARAM_KEY_CONTRACT_NO);
			if (StringUtils.isEmpty(plContractno))
				plContractno = " ";

			String plReason               = spin.getAsString(PARAM_KEY_PL_REASON);
			String rcvSubaccNoOid         = spin.getAsString(PARAM_KEY_RCV_SUBACC_OID);
			String memberBySdrMbrIdOid    = spin.getAsString(PARAM_KEY_SDR_MBR_ID_OID);
			String memberByRcvMbrIdOid    = spin.getAsString(PARAM_KEY_RCV_MBR_ID_OID);
			String accountBySdrAccIdOid   = spin.getAsString(PARAM_KEY_SDR_ACC_ID_OID);
			String accountByRcvAccIdOid   = spin.getAsString(PARAM_KEY_RCV_ACC_ID_OID);
			String accountByPlRcvAccIdOid = spin.getAsString(PARAM_KEY_PL_RCV_ACC_ID_OID);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList.objid from PlList plList ");
			queryBuilder.append(" where plList.plContractno           = :plContractNo   ");
			queryBuilder.append("   and plList.plReason               = :plReason       ");
			queryBuilder.append("   and plList.rcvSubaccNoOid         = :rcvSubAccNoOid ");
			queryBuilder.append("   and plList.memberBySdrMbrIdOid    = :sdrMbrIdOid    ");
			queryBuilder.append("   and plList.memberByRcvMbrIdOid    = :rcvMbrIdOid    ");
			queryBuilder.append("   and plList.accountBySdrAccIdOid   = :sdrAccIdOid    ");
			queryBuilder.append("   and plList.accountByRcvAccIdOid   = :rcvAccIdOid    ");
			queryBuilder.append("   and plList.accountByPlRcvAccIdOid = :plRcvAccIdOid  ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PL_CONTRACT_NO        , plContractno);
			query.setParameter(QUERY_PARAM_PL_REASON             , plReason);
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID    , rcvSubaccNoOid);
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID        , memberBySdrMbrIdOid);
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID        , memberByRcvMbrIdOid);
			query.setParameter(QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID , accountBySdrAccIdOid);
			query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID        , accountByRcvAccIdOid);
			query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID     , accountByPlRcvAccIdOid);
			
			List<String> list = query.list();

			if (!list.isEmpty())
				spout.put(PARAM_KEY_PL_LIST_OID, list.get(0));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>MKK_GET_PLBALANCE_BY_ISIN_MBR <br>
	 * <b>Amac: </b>Alacaklı Üye ve Kıymet bilgilerine göre PL_BALANCE ve PL_LIST tablolarından gerekli bilgileri dönen bir metod. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>RCV_MBR_OID, ISIN_MIC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>BALANCE</b>: RCV_SUB_ACC_OID, RCV_MBR_OID, RCV_ACC_OID, PL_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID, BALANCE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_GET_PLBALANCE_BY_ISIN_MBR)
	public SP getPLBalanceByIsinAndMbr(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList.rcvSubaccNoOid,");
			queryBuilder.append("       plList.memberByRcvMbrIdOid,");
			queryBuilder.append("       plList.accountByRcvAccIdOid, ");
			queryBuilder.append("       plList.objid, ");
			queryBuilder.append("       plBalance.isinsMicOid,");
			queryBuilder.append("       plBalance.secAdditionalDefOid,");
			queryBuilder.append("       plBalance.plBalance ");
			queryBuilder.append("  from PlList plList, PlBalance plBalance ");
			queryBuilder.append(" where plList.objid=plBalance.plOid ");
			queryBuilder.append("   and plList.memberByRcvMbrIdOid=:rcvMbrIdOid ");
			queryBuilder.append("   and plBalance.isinsMicOid=:isinMicOid ");
			queryBuilder.append("   and plBalance.plBalance > 0 ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, spin.getAsString(PARAM_KEY_RCV_MBR_OID));
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID  , spin.getAsString(PARAM_KEY_ISIN_MIC_OID));

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_SUB_ACC_OID , String.valueOf(row[0]));
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_MBR_OID     , String.valueOf(row[1]));
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_ACC_OID     , String.valueOf(row[2]));
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_PL_OID          , String.valueOf(row[3]));
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_MIC_OID    , String.valueOf(row[4]));
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE_OID, String.valueOf(row[5]));
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE         , String.valueOf(row[6]));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * MemberOid ye göre MemberCode u dönen bir metod.
	 * 
	 * @author aguner
	 * @param mbrOid
	 * @return
	 */
	public static String getMbrCodeFromOid(String mbrOid) {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		tempSp.put(PARAM_KEY_OID, mbrOid);
		try {
			return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_MBR_ID);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "getMbrCodeFromOid >> Error occured !!", e);
		}
		
		return "";
	}

	/**
	 * IsinMicOid ye göre ISIN kodunu dönen bir metod.
	 * 
	 * @author aguner
	 * @param isinMicOid
	 * @return
	 */
	public static String getIsinFromIsinMicOid(String isinMicOid) {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		try {
			return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_ISIN);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "getIsinFromIsinMicOid >> Error occured !!", e);
		}
		
		return "";
	}
	
	public static String getDefinedIsinMicOid(String isinCode, String micCode) throws KSPException {
		SP isinMicSP = new SP();
		isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		isinMicSP.put(PARAM_KEY_ISIN, isinCode);
		isinMicSP.put(PARAM_KEY_MIC , micCode);

		return ServiceExecuter.execute(isinMicSP).getAsStringNotFound(PARAM_KEY_ISIN_MIC_OID);
	}

	/**
	 * 
	 * IsinMicOid ye göre MIC kodunu dönen bir metod.
	 * 
	 * @author aguner
	 * @param isinMicOid
	 * @return
	 */
	public static String getMicFromIsinMicOid(String isinMicOid) {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		try {
			return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_MIC);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "getMicFromIsinMicOid >> Error occured !!", e);
		}
		
		return "";
	}

	/**
	 * AddDefCodeOid ye göre Ek tanım Kodunu dönen vir metod.
	 * 
	 * @author aguner
	 * @param addDefOid
	 * @return
	 */
	public static String getAddDefCodeFromOid(String addDefOid) {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		tempSp.put(PARAM_KEY_ADD_DEF_OID, addDefOid);
		try {
			return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "getAddDefCodeFromOid >> Error occured !!", e);
		}
		
		return "";
	}

	/**
	 * SubAccountOid ye göre SubAccount kodunu dönen bir metod.
	 * 
	 * @author aguner
	 * @param subAccOid
	 * @return
	 */
	public static String getSubAccCodeFromOid(String subAccOid) {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		tempSp.put(QUERY_PARAM_SUB_ACC_OID, subAccOid);
		try {
			return ServiceExecuter.execute(tempSp).getAsStringNotFound(QUERY_PARAM_SUB_ACC_CODE);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "getSubAccCodeFromOid >> Error occured !!", e);
		}
		
		return "";
	}

	/**
	 * MemberCode a ve AccountOid ye göre Account No yu dönen bir metod.
	 * 
	 * @author aguner
	 * @param mbrCode
	 * @param accOid
	 * @return
	 */
	public static String getAccFromMbrAccOid(String mbrCode, String accOid) {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		tempSp.put(PARAM_KEY_MEMBER_ID, mbrCode);
		tempSp.put(PARAM_KEY_ACC_OID, accOid);
		try {
			return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_ACC_NO);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, "getAccFromMbrAccOid >> Error occured !!", e);
		}
		
		return "";
	}
	
	public static String getMemberAccountNo(String accOid) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		tempSp.put(PARAM_KEY_ACC_OID, accOid);

		return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_ACC_NO);
	}
	
	public static String getAccountOid(String mbrCode, String accNo) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put(PARAM_KEY_ACC_NO, accNo);
		accountSP.put(PARAM_KEY_MEMBER_ID, mbrCode);
		
		return ServiceExecuter.execute(accountSP).getAsStringNotFound(PARAM_KEY_ACC_OID);
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_GET_PLDATA_FOR_WEB <br>
	 * <b>Amac: </b>Web Modülü için yazılımış bir servistir. Investor un RegisteryNo bilgisine göre veya MemberId bilgisine göre Rehin / Teminat detaylarını dönen bir servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(REGISTRY_NO, ISIN_TYPE(seçimlik), DATE(seçimlik)) veya (MBR_ID, ACC_NO(seçimlik), ISIN_TYPE(seçimlik), DATE(seçimlik)) <br>
	 * <b>Output:</b>(
	 * <ul>
	 * <li><b>GIVEN_RT</b>: SENDER_MBR_ID, RCV_MBR_ID, SENDER_MBR_ACC, RCV_MBR_ACC, ISIN, ADD_DEF_CODE, AMOUNT, BALANCE_DATE, EXPLANATION, PL_TYPE
	 * </ul>
	 * ) veya (
	 * <ul>
	 * <li><b>RECIEVED_RT</b>: SENDER_MBR_ID, RCV_MBR_ID, SENDER_MBR_ACC, RCV_MBR_ACC, ISIN, ADD_DEF_CODE, AMOUNT, BALANCE_DATE, EXPLANATION, PL_TYPE
	 * </ul>
	 * )
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.MKK_RT_GET_PLDATA_FOR_WEB)
	public SP getPLDataForWEB(SP spin) throws KSPException {
		SP outSP = new SP();
		try {
			if (spin.existsKey(PARAM_KEY_MBR_ID)) {
				String mbrId     = spin.get(PARAM_KEY_MBR_ID).toString(); // Member ID
				String accountNo = spin.getAsStringNotFound(PARAM_KEY_ACC_NO); // Account No
				String isinType  = spin.getAsStringNotFound(PARAM_KEY_ISIN_TYPE); // Kıymet Türü

				Session session = HibernateUtil.getSession();
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select distinct " );
				queryBuilder.append("       mbr1.mbrId, "); // Sender Member ID
				queryBuilder.append("       mbr2.mbrId, "); // Reciever Member ID
				queryBuilder.append("       aim1.mbrAccNo, "); // Sender Member AccountNo
				queryBuilder.append("       aim2.mbrAccNo, "); // Reciever Member AccountNo
				queryBuilder.append("       sub1.subAccCode, "); // Rcv Sub AccountNo
				queryBuilder.append("       sec.isin.isin, "); // Isin
				queryBuilder.append("       sec.mic.mic, "); // Mic
				queryBuilder.append("       secAddDef.addDefCode, "); // Ek Tanım
				queryBuilder.append("       plEntry.amount, "); // AdetL
				queryBuilder.append("       plEntry.valorDate, "); // Balance Date
				queryBuilder.append("       plEntry.plComment, "); // Aciklama
				queryBuilder.append("       plEntry.plReason, "); // Neden
				queryBuilder.append("       plEntry.plContractno, "); // RefNo
				queryBuilder.append("       plEntry.plType, "); // İslem Tipi
				queryBuilder.append("       plEntry.altArtFlag, "); // alt-art rehin  bilgisi
				queryBuilder.append("       sec.exchCode, "); // Borsa Kodu
				queryBuilder.append("       sec.groupCode,"); // Takas Grup Kodu
				queryBuilder.append("       sc.secClassCode, ");
				queryBuilder.append("       secAddDef.addDefDesc ");
				queryBuilder.append("  from IsinsMic sec, PlList pll, Member mbr1, Member mbr2, AccsInMbr aim1, AccsInMbr aim2,SubAccount sub1, SecAdditionalDef secAddDef, PlEntry plEntry,SecClasses sc , SecType st " );
				queryBuilder.append(" where aim1.mbrAccNo =:accountNo " );
				queryBuilder.append("   and mbr1.mbrId =:mbrId ");
				queryBuilder.append("   and aim1.account.objid=pll.accountBySdrAccIdOid ");
				queryBuilder.append("   and mbr1.objid=aim1.memberByMbrIdOid ");
				queryBuilder.append("   and pll.plContractno=plEntry.plContractno ");
				queryBuilder.append("   and pll.plReason=plEntry.plReason ");
				queryBuilder.append("   and pll.rcvSubaccNoOid=plEntry.rcvSubaccNoOid ");
				queryBuilder.append("   and pll.memberBySdrMbrIdOid=plEntry.memberBySdrMbrIdOid ");
				queryBuilder.append("   and pll.memberByRcvMbrIdOid=plEntry.memberByRcvMbrIdOid ");
				queryBuilder.append("   and pll.accountBySdrAccIdOid=plEntry.accountBySdrAccIdOid ");
				queryBuilder.append("   and pll.accountByRcvAccIdOid=plEntry.accountByRcvAccIdOid ");
				queryBuilder.append("   and pll.accountByPlRcvAccIdOid=plEntry.accountByPlRcvAccIdOid ");
				queryBuilder.append("   and plEntry.amount > 0 ");
				queryBuilder.append("   and sec.isin.detClassCode like :isinType ");
				queryBuilder.append("   and sec.objid=plEntry.isinsMicOid ");
				queryBuilder.append("   and mbr2.objid=plEntry.memberByRcvMbrIdOid ");
				queryBuilder.append("   and aim2.account.objid=plEntry.accountByPlRcvAccIdOid ");
				queryBuilder.append("   and sub1.objid = plEntry.rcvSubaccNoOid ");
				queryBuilder.append("   and plEntry.opStat =:opStat  ");
				queryBuilder.append("   and secAddDef.objid=plEntry.secAdditionalDefOid ");
				queryBuilder.append("   and sec.isin.detClassCode = st.secTypeCode");
				queryBuilder.append("   and st.secClassCodeOid = sc.objid ");

				// Query for Sender Member (Verilen R/T)
				Query<Object[]> query1 = session.createQuery(queryBuilder.toString());
				query1.setParameter(QUERY_PARAM_MBR_ID    , mbrId);
				query1.setParameter(QUERY_PARAM_ACCOUNT_NO, accountNo);
				query1.setParameter(QUERY_PARAM_OP_STAT   , KSPConstants.OP_STAT_KABUL_ONAY);
				query1.setParameter(QUERY_PARAM_ISIN_TYPE , isinType + "%");

				List<Object[]> list1 = query1.list();

				Object[] row;
				for (int i = 0; i < list1.size(); i++) {
					row = list1.get(i);

					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_SENDER_MBR_ID, row[0].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_RCV_MBR_ID, row[1].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_SENDER_MBR_ACC, row[2].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_RCV_MBR_ACC, row[3].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_RCV_SUB_ACC, row[4].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_ISIN, row[5].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_MIC, row[6].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_ADD_DEF_CODE, row[7].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_AMOUNT, row[8].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_BALANCE_DATE, row[9].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_EXPLANATION, (row[10] != null) ? row[10].toString() : "");
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_REASON, row[11].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_REF_NO, row[12].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_PL_TYPE, row[13].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_ALT_ART_FLAG, (row[14] != null) ? row[14].toString() : "");
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_EXCH_CODE, (row[15] != null) ? row[15].toString() : "");
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_GROUP_CODE, row[16].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_SEC_CLASS_CODE, row[17].toString());
					outSP.put(PARAM_KEY_GIVEN_RT, i, PARAM_KEY_ADD_DEF_DESC, row[18].toString());
				}

				// Query for Reciever Member (Alınan R/T)
				queryBuilder = new StringBuilder();
				queryBuilder.append("select distinct " );
				queryBuilder.append("       mbr1.mbrId, ");// Sender Member ID
				queryBuilder.append("       mbr2.mbrId, ");// Reciever Member ID
				queryBuilder.append("       aim1.mbrAccNo, "); // Sender Member AccountNo
				queryBuilder.append("       aim2.mbrAccNo, "); // Reciever Member AccountNo
				queryBuilder.append("       sub1.subAccCode, "); // Rcv Sub AccountNo
				queryBuilder.append("       sec.isin.isin, "); // Isin
				queryBuilder.append("       sec.mic.mic, "); // Mic
				queryBuilder.append("       secAddDef.addDefCode, "); // Ek Tanım
				queryBuilder.append("       plEntry.amount, "); // Adet
				queryBuilder.append("       plEntry.valorDate,"); // Balance Date
				queryBuilder.append("       plEntry.plComment, "); // Aciklama
				queryBuilder.append("       plEntry.plReason, "); // Neden
				queryBuilder.append("       plEntry.plContractno, "); // RefNo
				queryBuilder.append("       plEntry.plType, "); // İslem Tipi
				queryBuilder.append("       plEntry.altArtFlag, ");
				queryBuilder.append("       sec.exchCode, "); // Borsa Kodu
				queryBuilder.append("       sec.groupCode, "); // Takas Grup Kodu
				queryBuilder.append("       sc.secClassCode, ");
				queryBuilder.append("       secAddDef.addDefDesc ");
				queryBuilder.append("  from IsinsMic sec, PlList pll, Member mbr1, Member mbr2, AccsInMbr aim1, AccsInMbr aim2, SecAdditionalDef secAddDef, SubAccount sub1, PlEntry plEntry ,SecClasses sc , SecType st ");
				queryBuilder.append(" where aim1.mbrAccNo =:accountNo ");
				queryBuilder.append("   and mbr1.mbrId =:mbrId ");
				queryBuilder.append("   and aim1.account.objid=pll.accountByPlRcvAccIdOid ");
				queryBuilder.append("   and mbr1.objid=aim1.memberByMbrIdOid ");
				queryBuilder.append("   and pll.plContractno=plEntry.plContractno ");
				queryBuilder.append("   and pll.plReason=plEntry.plReason ");
				queryBuilder.append("   and pll.rcvSubaccNoOid=plEntry.rcvSubaccNoOid ");
				queryBuilder.append("   and pll.memberBySdrMbrIdOid=plEntry.memberBySdrMbrIdOid ");
				queryBuilder.append("   and pll.memberByRcvMbrIdOid=plEntry.memberByRcvMbrIdOid ");
				queryBuilder.append("   and pll.accountBySdrAccIdOid=plEntry.accountBySdrAccIdOid ");
				queryBuilder.append("   and pll.accountByRcvAccIdOid=plEntry.accountByRcvAccIdOid ");
				queryBuilder.append("   and pll.accountByPlRcvAccIdOid=plEntry.accountByPlRcvAccIdOid ");
				queryBuilder.append("   and plEntry.amount > 0 ");
				queryBuilder.append("   and sec.isin.detClassCode like :isinType ");
				queryBuilder.append("   and sec.objid=plEntry.isinsMicOid ");
				queryBuilder.append("   and mbr2.objid=plEntry.memberBySdrMbrIdOid ");
				queryBuilder.append("   and aim2.account.objid=plEntry.accountBySdrAccIdOid ");
				queryBuilder.append("   and sub1.objid = plEntry.rcvSubaccNoOid ");
				queryBuilder.append("   and plEntry.opStat =:opStat  ");
				queryBuilder.append("   and secAddDef.objid=plEntry.secAdditionalDefOid ");
				queryBuilder.append("   and sec.isin.detClassCode = st.secTypeCode");
				queryBuilder.append("   and st.secClassCodeOid = sc.objid ");
				
				Query<Object[]> query2 = session.createQuery(queryBuilder.toString());
				query2.setParameter(QUERY_PARAM_MBR_ID    , mbrId);
				query2.setParameter(QUERY_PARAM_ACCOUNT_NO, accountNo);
				query2.setParameter(QUERY_PARAM_OP_STAT   , KSPConstants.OP_STAT_KABUL_ONAY);
				query2.setParameter(QUERY_PARAM_ISIN_TYPE , isinType + "%");

				List<Object[]> list2 = query2.list();

				for (int i = 0; i < list2.size(); i++) {
					row = list2.get(i);

					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_RCV_MBR_ID, row[0].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_SENDER_MBR_ID, row[1].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_RCV_MBR_ACC, row[2].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_SENDER_MBR_ACC, row[3].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_RCV_SUB_ACC, row[4].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_ISIN, row[5].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_MIC, row[6].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_ADD_DEF_CODE, row[7].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_AMOUNT, row[8].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_BALANCE_DATE, row[9].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_EXPLANATION, (row[10] != null) ? row[10].toString() : "");
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_REASON, row[11].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_REF_NO, row[12].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_PL_TYPE, row[13].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_ALT_ART_FLAG, (row[14] != null) ? row[14].toString() : "");
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_EXCH_CODE, (row[15] != null) ? row[15].toString() : "");
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_GROUP_CODE, row[16].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_SEC_CLASS_CODE, row[17].toString());
					outSP.put(PARAM_KEY_RECIEVED_RT, i, PARAM_KEY_ADD_DEF_DESC, row[18].toString());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_CALCULATE_RTBLK_AMOUNT <br>
	 * <b>Amac: </b>RegisteryNo su verilen investor a ait RTBLK talimatı ile oluşturulmuş RT kayıtlarındaki toplam kıymet transfer miktarını hesaplayan bir metod. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SDR_ACC_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID <br>
	 * <b>Output:</b>TOTAL_AMOUNT
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_CALCULATE_RTBLK_AMOUNT)
	public SP calculateRTBLKAmount(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select sum(i.amount - i.remainder) ");
			queryBuilder.append("  from PlEntry p, Instruction i ");
			queryBuilder.append(" where p.accountBySdrAccIdOid =:accountBySdrAccIdOid ");
			queryBuilder.append("   and p.isinsMicOid =:isinMicOid ");
			queryBuilder.append("   and p.secAdditionalDefOid =:addDefCodeOid ");
			queryBuilder.append("   and p.plType = :plType ");
			queryBuilder.append("   and p.opStat in (:opStatList) ");
			queryBuilder.append("   and p.valorDate >= to_date(:date,'YYYYMMDD') ");
			queryBuilder.append("   and p.msgIdOid = i.msgIdOid ");
			queryBuilder.append("   and p.msgSeqNo = i.msgSeqNo ");
			queryBuilder.append("   and p.accountBySdrAccIdOid = i.accountByFromCsdAccIdOid ");
			queryBuilder.append("   and p.isinsMicOid = i.isinsMicOid ");
			queryBuilder.append("   and p.secAdditionalDefOid = i.addDefCodeOid ");
			queryBuilder.append("   and i.instCodeOid =  :instCodeOid ");
					
			Query<BigDecimal> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID, spin.getAsString(PARAM_KEY_SDR_ACC_OID));
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID         , spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID     , spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));
			query.setParameter(QUERY_PARAM_DATE                 , new MKKDateTime(true).toDateString());
			query.setParameter(QUERY_PARAM_PL_TYPE              , CollateralConstants.RT_GIRIS);
			query.setParameter(QUERY_PARAM_INST_CODE_OID		, findInstCodeOidByCode(KSPConstants.REHIN_TEMINAT_TRANSFER_EDIL_KIYM_HESAB_AKT_TALIMATI).getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID));
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST     , new String[] {CollateralConstants.ONAY, CollateralConstants.ILK_KABUL, CollateralConstants.ILK_RED});
			
			List<BigDecimal> totalAmountList = query.list();
			spout.put(PARAM_KEY_TOTAL_AMOUNT, totalAmountList.isEmpty() ? BigDecimal.ZERO : totalAmountList.get(0));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_CHANGE_PL_ENTRY_OPSTAT <br>
	 * <b>Amac: </b>Durum Kodu KABUL_ONAY veya IPTAL olmayan ve valor tarihi güncel tarihten küçük olan PL_ENTRIES recordlarının durum kodunu IPTAL e çeviren bir servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_CHANGE_PL_ENTRY_OPSTAT)
	public SP changePLEntryStatus(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ple from PlEntry ple ");
			queryBuilder.append(" where ple.opStat not in (:opStatList) ");
			queryBuilder.append("   and ple.valorDate = to_date(:date,'YYYYMMDD') ");

			Query<PlEntry> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DATE, MKKDateTimeUtil.addDays(-1).toString());
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST, new String[] { CollateralConstants.KABUL_ONAY, CollateralConstants.IPTAL });

			List<PlEntry> plEntryList = query.list();
			if(plEntryList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "changePLEntryStatus >> No record exists !");
				return spout;
			}
			
			List<String>  plEntryOidList = new ArrayList<>();
			String rtblkOid = findInstCodeOidByCode(REHIN_TEMINAT_TRANSFER_EDIL_KIYM_HESAB_AKT_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			SP spRelatedInst = null;
			for (PlEntry plEntry : plEntryList) {
				plEntryOidList.add(plEntry.getObjid());
				
				spRelatedInst = findInstByMsgOid(plEntry.getMsgIdOid(), Long.toString(plEntry.getMsgSeqNo()));
				
				for (int j = 0; j < spRelatedInst.getSize(PARAM_KEY_INST_TABLE); j++) {
					if (spRelatedInst.getAsString(PARAM_KEY_INST_TABLE, j, PARAM_KEY_INST_CODE_OID).equals(rtblkOid))
						cancelInstruction(spRelatedInst.getAsString(PARAM_KEY_INST_TABLE, j, PARAM_KEY_INST_OID), KALAN_IPTAL, plEntry.getMsgIdOid());
				}
			}
			
			queryBuilder = new StringBuilder();
			queryBuilder.append("update PlEntry  ");
			queryBuilder.append("   set opStat = :newOpStat ");
			queryBuilder.append(" where opStat not in (:opStatList) ");
			queryBuilder.append("   and valorDate = to_date(:date,'YYYYMMDD') ");
			
			Query<?> updateStmt = session.createQuery(queryBuilder.toString());
			updateStmt.setParameter(QUERY_PARAM_NEW_OP_STAT, CollateralConstants.IPTAL);
			updateStmt.setParameter(QUERY_PARAM_DATE, MKKDateTimeUtil.addDays(-1).toString());
			updateStmt.setParameterList(QUERY_PARAM_OP_STAT_LIST, new String[] { CollateralConstants.KABUL_ONAY, CollateralConstants.IPTAL });

			int updatedRecordCount = updateStmt.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "changePLEntryStatus >> " + updatedRecordCount + " PlEntry records updated");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_CHANGE_PL_SALE_ENTRY_OPSTAT <br>
	 * <b>Amac: </b>Durum Kodu KABUL_ONAY veya IPTAL olmayan ve valor tarihi güncel tarihten küçük olan PL_SALES_ENTRIES recordlarının durum kodunu IPTAL e çeviren bir servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_CHANGE_PL_SALE_ENTRY_OPSTAT)
	public SP changePLSaleEntryStatus(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update PlSalesEntry ");
			queryBuilder.append("   set opStat = :newOpStat ");
			queryBuilder.append(" where opStat not in (:opStatList) ");
			queryBuilder.append("   and valorDate < to_date(:date,'YYYYMMDD') ");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DATE, new MKKDateTime(true).toDateString());
			query.setParameter(QUERY_PARAM_NEW_OP_STAT, CollateralConstants.IPTAL);
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST, new String[] { CollateralConstants.ONAY, CollateralConstants.IPTAL });

			int updatedRecordCount = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "changePLSaleEntryStatus >> " + updatedRecordCount + " PlSalesEntry records updated");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot.
	 * 
	 * @param instCode Talimat kodu bilgisi.
	 * @return findInstructionOutSP İlgili talimat koduna ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionCode(SP) Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot(servis ismi :
	 *      MKK_INST_FIND_INST_CODE)
	 */
	public static SP findInstCodeOidByCode(String instCode) throws KSPException {
		SP findInstructionSP = new SP();
		findInstructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		findInstructionSP.put(PARAM_KEY_MKK_INST_CODE, instCode);
		SP findInstructionOutSP = ServiceExecuter.execute(findInstructionSP);
		if (findInstructionOutSP.isEmpty())
			throw new KSPException(ErrorConstants.TM260_errorCode, CollateralConstants.ERRDESC_TM260);

		return findInstructionOutSP;
	}

	/**
	 * TH104 RT hareketsizleştirme girişi MKK_RT_INSERT_DOR_ACC_PL_BALANCE
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_INSERT_DOR_ACC_PL_BALANCE)
	public SP insertNewPlDorAccBalance(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String dorAccOid = inSp.getAsString(PARAM_KEY_DOR_ACC_OID);
			String accOid    = inSp.getAsString(PARAM_KEY_ACC_OID);

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, KSPConstants.REHIN_ALINAN_KIYMETLER);
			tempSp = ServiceExecuter.execute(tempSp);
			
			String rhnaSubAccCodeOid = "";
			if (!tempSp.isEmpty())
				rhnaSubAccCodeOid = tempSp.getAsString(QUERY_PARAM_SUB_ACC_OID);

			SP plSpIn = new SP();
			plSpIn.put(PARAM_KEY_ACCOUNT_OID, accOid);
			SP plListSp = findAccountRelatedPlList(plSpIn);

			int index = 0;
			String plBalanceOid;
			SP serviceSP = new SP();
			List<String> plBalanceOidList = new ArrayList<>();
			for (int i = 0; i < plListSp.getSize(PARAM_KEY_TABLE); i++) {
				if (plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_RCV_SUBACCOUNT).equals(rhnaSubAccCodeOid)) {
					
					plBalanceOid  = plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_BALANCE_OID);
					PlBalance plb = session.get(PlBalance.class, plBalanceOid);
					
					if (plb != null && plb.getPlBalance().compareTo(BigDecimal.ZERO) > 0) {
						plBalanceOidList.add(plBalanceOid);

						serviceSP.setServiceName(MksServiceEnum.RT_CREATE_DOR_ACC_PL_BALANCE);
						serviceSP.put(PARAM_KEY_DOR_ACC_OID     , dorAccOid);
						serviceSP.put(PARAM_KEY_PL_BALANCE_OID  , plb.getObjid());
						serviceSP.put(PARAM_KEY_PL_BALANCE      , plb.getPlBalance());
						serviceSP.put(PARAM_KEY_RCV_SUB_ACC_OID , rhnaSubAccCodeOid);
						ServiceExecuter.execute(serviceSP);

						outSp.put(PARAM_KEY_TABLE, index, "PL_SENDER_MBR_ID_OID" , plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SENDER_MEMBER));
						outSp.put(PARAM_KEY_TABLE, index, "PL_RCV_MBR_ID_OID"    , plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_RCV_MEMBER));
						outSp.put(PARAM_KEY_TABLE, index, "PL_SENDER_ACC_ID_OID" , plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SENDER_ACCOUNT));
						outSp.put(PARAM_KEY_TABLE, index, "PL_SENDER_SUB_ACC_OID", plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SENDER_SUBACCOUNT));
						outSp.put(PARAM_KEY_TABLE, index, "PL_RCV_ACC_ID_OID"    , plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_RCV_ACCOUNT));
						outSp.put(PARAM_KEY_TABLE, index, "PL_ISIN_MIC_OID"      , plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN_MIC));
						outSp.put(PARAM_KEY_TABLE, index, "PL_ADD_DEF_OID"       , plListSp.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_OID));
						outSp.put(PARAM_KEY_TABLE, index, "PL_BALANCE"           , plb.getPlBalance());
						outSp.put(PARAM_KEY_TABLE, index, "PL_RCV_SUB_ACC_OID"   , rhnaSubAccCodeOid);

						index++;
					}
				}
			}
			
			if(!plBalanceOidList.isEmpty())
				updatePlBalanceExitFlag(plBalanceOidList, true);
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	/**
	 * TH104 RT hareketsizleştirme iptali MKK_RT_CANCEL_DOR_ACC_PL_BALANCE_WITH_PLBALANCE
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_CANCEL_DOR_ACC_PL_BALANCE_WITH_PLBALANCE)
	public SP cancelPlDorAccBalanceWithPlBalanceOid(SP inSp) throws KSPException {
		SP outSp = new SP();
		boolean updated = false;
		try {
			String plBalanceOid = inSp.getAsString(PARAM_KEY_PL_BALANCE_OID);
			String cancelMsgIdOid = inSp.getAsString(PARAM_KEY_CANCEL_MSG_ID_OID);
			
			List<String> plBalanceOidList = new ArrayList<>();
			plBalanceOidList.add(plBalanceOid);
			
			int updatePlBalanceCount = updatePlBalanceExitFlag(plBalanceOidList, false);
			int updateDorAccPlBalanceCount = cancelDorAccPlBalances(plBalanceOidList, cancelMsgIdOid);
			
			updated = (updatePlBalanceCount > 0) || (updateDorAccPlBalanceCount > 0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		outSp.put(PARAM_KEY_UPDATED, updated);
		return outSp;
	}

	/**
	 * TH104 RT hareketsizleştirme iptali MKK_RT_CANCEL_DOR_ACC_PL_BALANCE_WITH_ACCOUNT
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_CANCEL_DOR_ACC_PL_BALANCE_WITH_ACCOUNT)
	public SP cancelPlDorAccBalanceWithAccOid(SP inSp) throws KSPException {
		SP outSp = new SP();
		boolean updated = false;
		try {
			Session session = HibernateUtil.getSession();
			
			String accOid = inSp.getAsString(PARAM_KEY_ACC_OID);
			String cancelMsgIdOid = inSp.getAsString(PARAM_KEY_CANCEL_MSG_ID_OID);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plb.objid ");
			queryBuilder.append("  from PlBalance plb, PlList pl");
			queryBuilder.append(" where plb.plOid = pl.objid ");
			queryBuilder.append("   and pl.accountBySdrAccIdOid =:accountBySdrAccIdOid");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID, accOid);
			List<String> plBalanceOidList = query.list();
			
			if(!plBalanceOidList.isEmpty()) {
				int updatePlBalanceCount = updatePlBalanceExitFlag(plBalanceOidList, false);
				int updateDorAccPlBalanceCount = cancelDorAccPlBalances(plBalanceOidList, cancelMsgIdOid);
				
				updated = (updatePlBalanceCount > 0) || (updateDorAccPlBalanceCount > 0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		outSp.put(PARAM_KEY_UPDATED, updated);
		return outSp;
	}

	/**
	 * TH104 RT hareketsizleştirme listeleme servisi MKK_RT_LIST_DOR_ACC_PL_BALANCE
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_LIST_DOR_ACC_PL_BALANCE)
	public SP listPlDorAccBalance(SP inSp) throws KSPException {
		SP outSP = new SP();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pl.memberBySdrMbrIdOid,pl.accountBySdrAccIdOid, pl.sdrSubaccNoOid, ");
			queryBuilder.append("       pl.memberByRcvMbrIdOid, pl.accountByRcvAccIdOid, dPlb.plRcvSubAccOid, ");
			queryBuilder.append("       plb.isinsMicOid, plb.secAdditionalDefOid, dPlb.plBalance, plb.objid ");
			queryBuilder.append("  from DorAccPlBalance dPlb, PlBalance plb, PlList pl ");
			queryBuilder.append(" where dPlb.plBalanceOid = plb.objid ");
			queryBuilder.append("   and dPlb.dorAccOid = :dorAccOid ");
			queryBuilder.append("   and dPlb.opStat = :opStat ");
			queryBuilder.append("   and plb.plOid = pl.objid");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DOR_ACC_OID, inSp.getAsString(PARAM_KEY_ACC_OID));
			query.setParameter(QUERY_PARAM_OP_STAT    , CollateralConstants.PL_DOR_ACC_GR);

			List<Object[]> list = query.list();

			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_SDR_MBR_ID_OID  , String.valueOf(row[0]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_SDR_ACC_ID_OID  , String.valueOf(row[1]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_SDR_SUB_ACC_CODE_OID , String.valueOf(row[2]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_RCV_MBR_ID_OID  , String.valueOf(row[3]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_RCV_ACC_ID_OID  , String.valueOf(row[4]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_RCV_SUB_ACC_CODE_OID , String.valueOf(row[5]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN_MIC_OID    , String.valueOf(row[6]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE_OID, String.valueOf(row[7]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_PL_BALANCE      , String.valueOf(row[8]));
				outSP.put(PARAM_KEY_TABLE, i, PARAM_KEY_PL_BALANCE_OID  , String.valueOf(row[9]));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_IS_ACCOUNT_IN_PL <br>
	 * <b>Amac: </b>Rehin/Teminat listesinde verilmiş olan hesabın gönderen hesap olarak yer alıp almadığını kontrol eder. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ACCOUNT_OID <br>
	 * <b>Output:</b>MKK_RT_RESULT
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_IS_ACCOUNT_IN_PL)
	public SP isAccountInPlBalance(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String accountOid = inSp.getAsString(PARAM_KEY_ACCOUNT_OID);
			
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, KSPConstants.REHIN_ALINAN_KIYMETLER);
			tempSp = ServiceExecuter.execute(tempSp);
			
			String rhnaSubAccCodeOid = null;
			if (!tempSp.isEmpty())
				rhnaSubAccCodeOid = tempSp.getAsString(QUERY_PARAM_SUB_ACC_OID);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList.objid from PlList plList, PlBalance plBalance ");
			queryBuilder.append(" where plList.accountBySdrAccIdOid =:accountOid ");
			queryBuilder.append("   and plList.rcvSubaccNoOid =:rcvSubAccNoOid ");
			queryBuilder.append("   and plBalance.plOid = plList.objid ");
			queryBuilder.append("   and plBalance.plBalance > 0 ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ACCOUNT_OID, accountOid);
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, rhnaSubAccCodeOid);

			outSp.put(PARAM_KEY_MKK_RT_RESULT, !query.list().isEmpty());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_GET_UNIQUE_PLBALANCE <br>
	 * <b>Amac: </b>İlgili pl_balance kaydı dönülür tablolarından gerekli bilgileri dönen bir metod. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PL_LIST_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID <br>
	 * <b>Output:</b>PL_BALANCE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_GET_UNIQUE_PLBALANCE)
	public SP getUniquePLBalance(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plBalance ");
			queryBuilder.append(" from PlBalance as plBalance ");
			queryBuilder.append("where plBalance.plOid=:plListOid ");
			queryBuilder.append("  and plBalance.isinsMicOid=:isinMicOid ");
			queryBuilder.append("  and plBalance.secAdditionalDefOid=:addDefCodeOid ");
			
			Query<PlBalance> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PL_LIST_OID     , spin.getAsString(PARAM_KEY_PL_LIST_OID));
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID    , spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));

			List<PlBalance> list = query.list();
			if (!list.isEmpty()) {
				PlBalance plb = list.get(0);
				if (plb != null) {
					spout.put(PARAM_KEY_PL_BALANCE , plb.getPlBalance());
					spout.put(PARAM_KEY_PL_BAL_DATE, plb.getBalDate());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_IS_PL_EXIT_FLAG_Y <br>
	 * <b>Amac: </b>ilgili Rehin bakiyesinin bloke olup olmadıgını döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>DOR_ACC_ID_OID <br>
	 * <b>Output:</b>MKK_RESULT
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_IS_PL_EXIT_FLAG_Y)
	public SP plExitFlagIsY(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			String dorAccOid = inSp.getAsString(PARAM_KEY_DOR_ACC_ID_OID);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select dPlb ");
			queryBuilder.append("  from DorAccPlBalance dPlb, PlBalance plBalance ");
			queryBuilder.append(" where plBalance.objid=dPlb.plBalanceOid ");
			queryBuilder.append("   and dPlb.dorAccOid =:dorAccOid ");
			queryBuilder.append("   and plBalance.plExitFlag = 'Y' ");
			queryBuilder.append("   and dPlb.opStat !='IP'");
			
			Session session = HibernateUtil.getSession();
			
			Query<DorAccPlBalance> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DOR_ACC_OID, dorAccOid);

			List<DorAccPlBalance> list = query.list();
			outSp.put(PARAM_KEY_MKK_RT_RESULT, !list.isEmpty());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}
	
	public static void checkIsPlExitFlagY(String plBalanceOid) throws KSPException {
		if (isPlExitFlagY(plBalanceOid))
			throw new KSPException(RT27_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");
	}

	/**
	 * <br>
	 * <b>Amac: </b>ilgili Rehin bakiyesinin bloke olup olmadıgını döner <br>
	 * <b>Spect: </b>-
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static boolean isPlExitFlagY(String plBalanceOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<PlBalance> query = session.createQuery("Select plBalance from PlBalance plBalance where plBalance.objid=:plBalanceOid and plBalance.plExitFlag = 'Y'");
			query.setParameter(QUERY_PARAM_PL_BALANCE_OID, plBalanceOid);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_PL_ENTRY_EXPLANATION_BY_MBROID <br>
	 * <b>Amac: </b>Verilen MBROID ve tipine göre PlEntry kaydinin olup olmadigini belirlemek <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MBR_ID_OID, TYPE <br>
	 * <b>Output:</b>PL_ENTRY_EXIST
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_PL_ENTRY_EXPLANATION_BY_MBROID)
	public SP plEnrtyExplanationByMbrOid(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			String memberIdOid = inSp.getAsString(PARAM_KEY_MBR_ID_OID);
			String type        = inSp.getAsString(PARAM_KEY_TYPE);
			String valorDate   = new MKKDateTime(true).toDateString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct plEntry.isinsMicOid from PlEntry plEntry where ");
			if (type.equals(MESSAGE_PARAM_SENDER_USER))
				queryBuilder.append("plEntry.memberBySdrMbrIdOid = :mbrOid ");
			else
				queryBuilder.append("plEntry.memberByRcvMbrIdOid = :mbrOid ");

			queryBuilder.append(" and plEntry.opStat = 'KO' ");
			queryBuilder.append(" and plEntry.valorDate = to_date(:valorDate,'YYYYMMDD') - 1 ");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_MBR_OID, memberIdOid);
			query.setParameter(QUERY_PARAM_VALOR_DATE, valorDate);

			List<String> list = query.list();
			if (!list.isEmpty()) {
				String isinMicOid = list.get(0);

				SP isinSP = new SP();
				isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				isinSP = ServiceExecuter.execute(isinSP);

				String explanation = "RT/" + isinSP.getAsString(PARAM_KEY_ISIN) + "/";
				if (type.equalsIgnoreCase(MESSAGE_PARAM_SENDER_USER))
					explanation += "GONDEREN UYE";
				else
					explanation += "ALAN UYE";

				outSp.put(PARAM_KEY_EXPLANATION, explanation);
				outSp.put(PARAM_KEY_OP_DATE    , MKKDateTimeUtil.addDays(-1).toString());
				outSp.put(PARAM_KEY_AUTHORIZATION_TYPE , "MARGIN_TRADING_PERM");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	@SuppressWarnings("unchecked")
	public static DistressBalance getDefinedDistressBalance(String distListOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select db from DistressBalance db ");
			queryBuilder.append( "where db.distListOid  = :distListOid ");
			queryBuilder.append("   and db.isinsMicOid  = :isinMicOid ");
			queryBuilder.append("   and db.secAddDefOid = :addDefCodeOid ");
					
			Query<DistressBalance> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DIST_LIST_OID   , distListOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID    , isinMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefCodeOid);
			List<DistressBalance> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return null;
	}

	@SuppressWarnings("unchecked")
	public static DistressInfoRelation findRelatedRefNo(String distListOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select dir from DistressInfoRelation dir, DistressList dl ");
			queryBuilder.append(" where dir.referenceNo = dl.referenceNo ");
			queryBuilder.append("   and dl.objid = :distListOid ");
			queryBuilder.append(" order by dir.distInfo.refNo desc ");
					
			Query<DistressInfoRelation> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DIST_LIST_OID, distListOid);
			List<DistressInfoRelation> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	public static DistressList findRelatedDistList(DistressList dl, PlList pl) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String memberBySdrMbrIdOid  = pl.getMemberBySdrMbrIdOid();
			String accountBySdrAccIdOid = pl.getAccountBySdrAccIdOid();
			String sdrSubaccNoOid       = pl.getSdrSubaccNoOid();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select dl from DistressList dl ,PlList pl ");
			queryBuilder.append(" where dl.fromMbrIdOid =:sdrMbrIdOid ");
			queryBuilder.append("   and dl.fromCsdAccIdOid =:accountBySdrAccIdOid  ");
			queryBuilder.append("   and dl.fromSubAccIdOid =:sdrSubAccNoOid ");
			queryBuilder.append("   and dl.plListOid is null ");
			queryBuilder.append("   and dl.invRegNoOid =:registryNoOid ");
			queryBuilder.append("   and dl.referenceNo =:referenceNo ");
			queryBuilder.append("   and dl.objid <> :objid ");

			Query<DistressList> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, memberBySdrMbrIdOid);
			query.setParameter(QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID, accountBySdrAccIdOid);
			query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, StringUtils.isEmpty(dl.getRelatedDlOid()) ? sdrSubaccNoOid : dl.getFromSubAccIdOid());
			query.setParameter(QUERY_PARAM_REGISTRY_NO_OID, dl.getInvRegNoOid());
			query.setParameter(QUERY_PARAM_REFERENCE_NO, dl.getReferenceNo());
			query.setParameter(QUERY_PARAM_OBJID, dl.getObjid());
			
			List<DistressList> list = query.list();
			if (list.isEmpty()) {
				if (StringUtils.isEmpty(dl.getRelatedDlOid())) {
					DistressList distList = new DistressList();
					distList.setFromCsdAccIdOid(accountBySdrAccIdOid);
					distList.setFromMbrIdOid(memberBySdrMbrIdOid);
					distList.setFromSubAccIdOid(sdrSubaccNoOid);
					distList.setPlListOid("");
					distList.setInvRegNoOid(dl.getInvRegNoOid());
					distList.setReferenceNo(dl.getReferenceNo());
					distList.setRelatedDlOid("");
					session.save(distList);
					session.flush();
					
					return distList;
				}
				else {
					DistressList newDistList = new DistressList();
					newDistList.setFromCsdAccIdOid(dl.getFromCsdAccIdOid());
					newDistList.setFromMbrIdOid(dl.getFromMbrIdOid());
					newDistList.setFromSubAccIdOid(HACZ);
					newDistList.setInvRegNoOid(dl.getInvRegNoOid());
					newDistList.setReferenceNo(dl.getReferenceNo());
					newDistList.setPlListOid("");
					newDistList.setRelatedDlOid(dl.getObjid());
					session.save(newDistList);
					session.flush();
					recursiveFindNullRelatedDistList(dl, newDistList, pl);
					
					return newDistList;
				}
			}
			else {
				return list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE NOT : Yeni RT motoru için kullanılıyor. Mükerrer kayıt oluşturmamak için önceki
	 * kayıtlar silinip, yeni log kaydı oluşturulur
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLogForBatch(String msgOid, String msgSeqNo, String csvRow, String errorCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			// Onceki log kayitlarini sil
			Query<?> query = session.createQuery("update MessageDetail set recordStatus = 'D' where msgIdOid=:msgIdOid and msgSeqNo=:msgSeqNo");
			query.setParameter(QUERY_PARAM_MSG_ID_OID, msgOid);
			query.setParameter(QUERY_PARAM_MSG_SEQ_NO, Long.parseLong(msgSeqNo));
			query.executeUpdate();
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		createCSVLogForCSV(msgOid, msgSeqNo, csvRow, errorCode);
	}

	/**
	 * /** <b>Servis adi: </b>COLLATERAL_CREATE_BATCH_EXCEPTION_LOGS <br>
	 * <b>Amac: </b>Motorun herhangi bir paket icine koymadigi, is mantigi alan kayitlar icin cagiracagi servis <br>
	 * <b>Spect: </b>-
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COLLATERAL_CREATE_BATCH_EXCEPTION_LOGS)
	public SP createBatchExceptionLogs(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			PlBatch rtItem = session.get(PlBatch.class, spIn.getAsString(PARAM_KEY_RT_ITEM_OBJID));
			if (null == rtItem)
				return null;

			if (spIn.existsAndNotBlank(PARAM_KEY_DONT_CHANGE_STATE)) {
				createCSVLogForBatch(rtItem.getMsgIdOid(), rtItem.getRtOrderNo().toString(), rtItem.getCsvRow(), spIn.getAsString(PARAM_KEY_ERROR_CODE));
				rtItem.setPackageOid(null);
			}
			else {
				rtItem.setOpStat(CollateralConstants.ONAY);
				createCSVLogForCSV(rtItem.getMsgIdOid(), rtItem.getRtOrderNo().toString(), rtItem.getCsvRow(), spIn.getAsString(PARAM_KEY_ERROR_CODE));
				if (spIn.existsKey(PARAM_KEY_MKK_RT_PACKAGE_OID))
					rtItem.setPackageOid(spIn.getAsString(PARAM_KEY_MKK_RT_PACKAGE_OID));
			}

			SP notifSp = new SP();
			notifSp.put(PARAM_KEY_ERROR_CODE, spIn.getAsString(PARAM_KEY_ERROR_CODE));
			notifSp.put(PARAM_KEY_TYPE, REHIN_TEMINAT);
			notifSp.put(MESSAGE_PARAM_SENDER_REFERENCE, rtItem.getSenderRef());
			notifSp.put(PARAM_KEY_ORDER_INDEX, rtItem.getRtOrderNo());
			notifSp.put(MESSAGE_PARAM_MESSAGE_OID, rtItem.getMsgIdOid());
			notifSp.put(MESSAGE_PARAM_MESSAGE_ID, rtItem.getMsgId());
			notifSp.put(PARAM_KEY_SENDER_MEMBER, rtItem.getSenderMember());
			notifSp.put(MESSAGE_PARAM_PURPOSE, spIn.getAsString(MESSAGE_PARAM_PURPOSE));
			notifSp.put(PARAM_KEY_GONDEREN_UYE_KODU, rtItem.getFromMbrCode());
			notifSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, rtItem.getToMbrCode());
			notifSp.put(PARAM_KEY_VALOR_TARIHI, rtItem.getValorDate());
			if (rtItem.getToSubAcc().equals(REHIN_ALINAN_KIYMETLER))
				notifSp.put(PARAM_KEY_SAKLAMA_HESAP, rtItem.getToAcc());
			else if (rtItem.getToSubAcc().equals(REHIN_VERILEN_KIYMETLER))
				notifSp.put(PARAM_KEY_SAKLAMA_HESAP, rtItem.getFromAcc());
			
			notifSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, rtItem.getToSubAcc());
			notifSp.put(PARAM_KEY_ALAN_HESAP, rtItem.getToAcc());
			notifSp.put(PARAM_KEY_REFERANS, rtItem.getRtRef());
			notifSp.put(PARAM_KEY_NEDEN, rtItem.getPlReason());
			notifSp.put(PARAM_KEY_MIC, rtItem.getMic());
			notifSp.put(PARAM_KEY_ISIN, rtItem.getIsin());
			notifSp.put(PARAM_KEY_EK_TANIM, rtItem.getAddDefCode());
			notifSp.put(PARAM_KEY_GONDEREN_HESAP, rtItem.getFromAcc());
			notifSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, rtItem.getFromSubAcc());
			notifSp.put(PARAM_KEY_ADET, rtItem.getAmount().toString());
			notifSp.put(PARAM_KEY_ACIKLAMA, rtItem.getExplanation());
			notifSp.put(PARAM_KEY_MSG_SEQ_NO, rtItem.getRtOrderNo());

			makeCollateralNotificationInTx(notifSp);

			rtItem.setErrCode(spIn.getAsString(PARAM_KEY_ERROR_CODE));

			session.update(rtItem);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	/**
	 * Bakiyenin küsaratlı olup olmadığı bilgisini dönen metod
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static boolean isAmountHasKurush(String amount) throws KSPException {
		try {
			return new BigDecimal(amount).compareTo(new BigDecimal(StringUtils.substringBefore(amount, String.valueOf(BigDecimalFormatter.DEFAULT_DECIMAL_SEPARATOR)))) != 0;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_ART_ALT_PL_BALANCES)
	public SP getArtAltPLBalance(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			StringBuilder queryBuilder = new StringBuilder();
			
			String rtTipi = spin.getAsString("RT_TIPI");
			if (StringUtils.equals(rtTipi, CollateralConstants.ALT_FLAG)) {
				queryBuilder.append("select sec.mic.mic,");
				queryBuilder.append("       sec.mic.objid,");
				queryBuilder.append("       sec.isin.isin, ");
				queryBuilder.append("       sec.isin.objid, ");
				queryBuilder.append("       add.addDefCode,");
				queryBuilder.append("       add.objid,");
				queryBuilder.append("       sub.subAccCode,");
				queryBuilder.append("       sub.objid,");
				queryBuilder.append("       aim.memberByMbrIdOid.mbrId,");
				queryBuilder.append("       aim.mbrAccNo,");
				queryBuilder.append("       pll.memberByRcvMbrIdOid, ");
				queryBuilder.append("       pll.accountByRcvAccIdOid,");
				queryBuilder.append("       sec.objid, ");
				queryBuilder.append("       pll.objid,");
				queryBuilder.append("       plb.plBalance, ");
				queryBuilder.append("       pll.plContractno,");
				queryBuilder.append("       pll.plReason, ");
				queryBuilder.append("       plb.objid ");
				queryBuilder.append("       from AccsInMbr aim, ");
				queryBuilder.append("       PlBalance plb,");
				queryBuilder.append("       PlList pll,");
				queryBuilder.append("       SubAccount sub,");
				queryBuilder.append("       SecAdditionalDef add,");
				queryBuilder.append("       IsinsMic sec  ");
				queryBuilder.append(" where aim.account.objid=pll.accountByRcvAccIdOid ");
				queryBuilder.append("   and pll.rcvSubaccNoOid=sub.objid ");
				queryBuilder.append("   and plb.secAdditionalDefOid=add.objid ");
				queryBuilder.append("   and plb.isinsMicOid=sec.objid ");
				queryBuilder.append("   and pll.objid=plb.plOid ");
				queryBuilder.append("   and pll.accountByRcvAccIdOid = :accountOid ");
				queryBuilder.append("   and pll.memberByRcvMbrIdOid = :mbrOid ");
				queryBuilder.append("   and sub.subAccCode = :subAccOid");
				queryBuilder.append("   and plb.altArtFlag is null ");
			}
			else {
				queryBuilder.append("select sec.mic.mic,");
				queryBuilder.append("       sec.mic.objid,");
				queryBuilder.append("       sec.isin.isin, ");
				queryBuilder.append("       sec.isin.objid, ");
				queryBuilder.append("       add.addDefCode,");
				queryBuilder.append("       add.objid,");
				queryBuilder.append("       sub.subAccCode,");
				queryBuilder.append("       sub.objid,");
				queryBuilder.append("       aim.memberByMbrIdOid.mbrId,");
				queryBuilder.append("       aim.mbrAccNo,");
				queryBuilder.append("       pll.memberBySdrMbrIdOid, ");
				queryBuilder.append("       pll.accountBySdrAccIdOid,");
				queryBuilder.append("       sec.objid, ");
				queryBuilder.append("       pll.objid,");
				queryBuilder.append("       plb.plBalance, ");
				queryBuilder.append("       pll.plContractno,");
				queryBuilder.append("       pll.plReason, ");
				queryBuilder.append("       plb.objid ");
				queryBuilder.append("       from AccsInMbr aim, ");
				queryBuilder.append("       PlBalance plb,");
				queryBuilder.append("       PlList pll,");
				queryBuilder.append("       SubAccount sub,");
				queryBuilder.append("       SecAdditionalDef add,");
				queryBuilder.append("       IsinsMic sec ");
				queryBuilder.append(" where aim.account.objid = pll.accountBySdrAccIdOid ");
				queryBuilder.append("   and pll.rcvSubaccNoOid = sub.objid ");
				queryBuilder.append("   and plb.secAdditionalDefOid=add.objid ");
				queryBuilder.append("   and plb.isinsMicOid=sec.objid ");
				queryBuilder.append("   and pll.objid=plb.plOid ");
				queryBuilder.append("   and pll.accountBySdrAccIdOid = :accountOid ");
				queryBuilder.append("   and pll.memberBySdrMbrIdOid = :mbrOid ");
				queryBuilder.append("   and sub.subAccCode = :subAccOid");
				queryBuilder.append("   and plb.altArtFlag is null ");
			}
			
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(QUERY_PARAM_MBR_OID    , spin.getAsString(PARAM_KEY_MBR_OID));
			query.setParameter(QUERY_PARAM_ACCOUNT_OID, spin.getAsString(PARAM_KEY_ACCOUNT_OID));
			query.setParameter(QUERY_PARAM_SUB_ACC_OID, spin.getAsString(PARAM_KEY_SUBACCOUNT_OID));

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row =  list.get(i);
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_MIC, row[0].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_MIC_OBJID, row[1].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN, row[2].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_OBJID, row[3].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE, row[4].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE_OBJID, row[5].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_SUB_ACC_CODE, row[6].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_SUB_ACC_CODE_OBJID, row[7].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_MBR_ID, row[8].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_ACC_NO, row[9].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_MBR_OBJID, row[10].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RCV_ACC_OBJID, row[11].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_ISIN_MIC_OBJID, row[12].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_PL_LIST_OID, row[13].toString());
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_BALANCE, null != row[14] ? row[14].toString() : "");
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_REFERANS, null != row[15] ? row[15].toString() : "");
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_RT_NEDENI, null != row[16] ? row[16].toString() : "");
				spout.put(PARAM_KEY_BALANCE, i, PARAM_KEY_PL_BALANCE_OID, null != row[17] ? row[17].toString() : "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	public static PlList createNewPlList(String plContractno, String plReason, String memberByRcvMbrIdOid, String accountByPlRcvAccIdOid,
			String accountByRcvAccIdOid, String rcvSubaccNoOid, String memberBySdrMbrIdOid, String accountBySdrAccIdOid, String sdrSubaccNoOid) throws KSPException {
		try {
			PlList pll = new PlList();
			pll.setPlContractno(plContractno);
			pll.setPlReason(plReason);
			pll.setMemberByRcvMbrIdOid(memberByRcvMbrIdOid);
			pll.setAccountByPlRcvAccIdOid(accountByPlRcvAccIdOid);
			pll.setAccountByRcvAccIdOid(accountByRcvAccIdOid);
			pll.setRcvSubaccNoOid(rcvSubaccNoOid);
			pll.setMemberBySdrMbrIdOid(memberBySdrMbrIdOid);
			pll.setAccountBySdrAccIdOid(accountBySdrAccIdOid);
			pll.setSdrSubaccNoOid(sdrSubaccNoOid);
			
			Session session = HibernateUtil.getSession();
			session.save(pll);
			session.flush();
			
			return pll;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static PlEntry createNewPlEntry(String msgIdOid, String orderRowNo, String valorDate, String plType, String plRef, String plReason,
			String fromMemberOid, String fromAccOid, String fromSubOid, String toMemberOid, String toAccOid, String toSubOid, String amount,
			String isinMicOid, String addDefOid, String opStat, String explanation, String plRcvAccOid, String altArtFlag) throws KSPException {
		try {
			PlEntry plEntry = new PlEntry();
			plEntry.setMsgIdOid(msgIdOid);
			plEntry.setMsgSeqNo(Long.parseLong(orderRowNo));
			plEntry.setValorDate(valorDate);
			plEntry.setPlType(plType);
			plEntry.setPlContractno(plRef);
			plEntry.setPlReason(plReason);
			plEntry.setMemberBySdrMbrIdOid(fromMemberOid);
			plEntry.setMemberByRcvMbrIdOid(toMemberOid);
			plEntry.setAccountByRcvAccIdOid(toAccOid);
			plEntry.setAccountBySdrAccIdOid(fromAccOid);
			plEntry.setAmount(new BigDecimal(amount));
			plEntry.setIsinsMicOid(isinMicOid);
			plEntry.setSecAdditionalDefOid(addDefOid);
			plEntry.setSdrSubaccNoOid(fromSubOid);
			plEntry.setRcvSubaccNoOid(toSubOid);
			plEntry.setOpStat(opStat);
			plEntry.setPlComment(explanation);
			plEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);
			plEntry.setAltArtFlag(altArtFlag);
			
			Session session = HibernateUtil.getSession();
			session.save(plEntry);
			session.flush();
			
			return plEntry;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static PlTransaction createNewPlTransaction(String altArtFlag, String msgIdOid, String opStat, String plBalanceOid, String plContractNo,
			String plOwnerAccIdOid, String plOwnerMbrIdOid, String plOwnerSubAccNoOid, String plReason, String plType, String rcvAccIdOid,
			String rcvMbrIdOid, String rcvSubAccNoOid, String relatedPlContractNo, String relatedPlReason, String relPlTransactionOid,
			String sdrAccIdOid, String sdrMbrIdOid, String sdrSubAccNoOid) throws KSPException {
		try {
			PlTransaction plTransaction = new PlTransaction();
			plTransaction.setAltArtFlag(altArtFlag);
			plTransaction.setMsgIdOid(msgIdOid);
			plTransaction.setOpStat(opStat);
			plTransaction.setPlBalanceOid(plBalanceOid);
			plTransaction.setPlContractNo(plContractNo);
			plTransaction.setPlOwnerAccIdOid(plOwnerAccIdOid);
			plTransaction.setPlOwnerMbrIdOid(plOwnerMbrIdOid);
			plTransaction.setPlOwnerSubAccNoOid(plOwnerSubAccNoOid);
			plTransaction.setPlReason(plReason);
			plTransaction.setPlType(plType);
			plTransaction.setRcvAccIdOid(rcvAccIdOid);
			plTransaction.setRcvMbrIdOid(rcvMbrIdOid);
			plTransaction.setRcvSubAccNoOid(rcvSubAccNoOid);
			plTransaction.setRelatedPlContractNo(relatedPlContractNo);
			plTransaction.setRelatedPlReason(relatedPlReason);
			plTransaction.setRelPlTransactionOid(relPlTransactionOid);
			plTransaction.setSdrAccIdOid(sdrAccIdOid);
			plTransaction.setSdrMbrIdOid(sdrMbrIdOid);
			plTransaction.setSdrSubAccNoOid(sdrSubAccNoOid);

			Session session = HibernateUtil.getSession();
			session.save(plTransaction);
			session.flush();

			return plTransaction;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static PlBalance createNewPlBalance(String plOid, String isinsMicOid, String secAdditionalDefOid, BigDecimal amount, String balDate, String altArtFlag) throws KSPException {
		try {
			PlBalance plBalance = new PlBalance();
			plBalance.setPlOid(plOid);
			plBalance.setIsinsMicOid(isinsMicOid);
			plBalance.setSecAdditionalDefOid(secAdditionalDefOid);
			plBalance.setPlBalance(amount);
			plBalance.setBalDate(balDate);
			plBalance.setAltArtFlag(altArtFlag);

			Session session = HibernateUtil.getSession();
			session.save(plBalance);
			session.flush();
			
			return plBalance;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	public static void updatePlBalanceAmount(BigDecimal amount, String opflag, String plOwnerMbrIdOid, String plOwnerAccIdOid,
			String plOwnerSubAccIdOid, String sdrMbrIdOid, String sdrAccIdOid, String sdrSubAccIdOid, String relatedPlContractNo,
			String relatedPlReason, String isinMicOid, String addDefCodeOid) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plb from AccsInMbr ownerAim,AccsInMbr sdrAim, PlBalance plb, PlList pll, SubAccount ownerSub,SubAccount sdrSub, SecAdditionalDef add, IsinsMic sec  ");
			queryBuilder.append(" where ownerAim.account.objid = pll.accountBySdrAccIdOid ");
			queryBuilder.append(" and sdrAim.account.objid = pll.accountByRcvAccIdOid ");
			queryBuilder.append(" and pll.sdrSubaccNoOid = ownerSub.objid ");
			queryBuilder.append(" and pll.rcvSubaccNoOid = sdrSub.objid ");
			queryBuilder.append(" and plb.secAdditionalDefOid = add.objid ");
			queryBuilder.append(" and plb.isinsMicOid = sec.objid ");
			queryBuilder.append(" and pll.objid = plb.plOid ");
			queryBuilder.append(" and pll.accountBySdrAccIdOid = :plOwnerAccIdOid ");
			queryBuilder.append(" and pll.memberBySdrMbrIdOid= :plOwnerMbrIdOid ");
			queryBuilder.append(" and ownerSub.objid = :plOwnerSubAccNoOid");
			queryBuilder.append(" and pll.accountByPlRcvAccIdOid = :sdrAccIdOid ");
			queryBuilder.append(" and pll.memberByRcvMbrIdOid = :sdrMbrIdOid ");
			queryBuilder.append(" and sdrSub.objid = :sdrSubAccNoOid");
			queryBuilder.append(" and pll.plContractno = :relatedPlContractNo ");
			queryBuilder.append(" and pll.plReason = :relatedPlReason ");
			queryBuilder.append(" and plb.secAdditionalDefOid = :addDefCodeOid ");
			queryBuilder.append(" and plb.isinsMicOid = :isinMicOid ");
			
			Query<PlBalance> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PL_OWNER_ACC_ID_OID    , plOwnerAccIdOid);
			query.setParameter(QUERY_PARAM_PL_OWNER_MBR_ID_OID    , plOwnerMbrIdOid);
			query.setParameter(QUERY_PARAM_PL_OWNER_SUB_ACC_NO_OID, plOwnerSubAccIdOid);
			query.setParameter(QUERY_PARAM_SDR_ACC_ID_OID         , sdrAccIdOid);
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID         , sdrMbrIdOid);
			query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID     , sdrSubAccIdOid);
			query.setParameter(QUERY_PARAM_RELATED_PL_CONTRACT_NO , relatedPlContractNo);
			query.setParameter(QUERY_PARAM_RELATED_PL_REASON      , relatedPlReason);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID       , addDefCodeOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID           , isinMicOid);
			
			List<PlBalance> list = query.list();
			if (!list.isEmpty()) {
				PlBalance plb = list.get(0);

				if (StringUtils.equals(CollateralConstants.G_FLAG, opflag)) {
					if (amount.compareTo(plb.getPlBalance()) > 0) {
						MkkLogger.log(MkkLevel.INFO, "updatePlBalanceAmount >> PL_BALANCE Objid: " + plb.getObjid() + " Balance: " + plb.getPlBalance() + " Amount: " + amount);
						throw new KSPException(B020_errorCode, "Yatırımcının RT bakiyesi, işlem için yeterli değildir. ");
					}

					plb.setPlBalance(plb.getPlBalance().subtract(amount));
				}
				else
					plb.setPlBalance(plb.getPlBalance().add(amount));

				session.update(plb);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public static PlList getPlListByPlTransaction(PlTransaction plt, String altArtFlag) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			SubAccount subAccount = CacheHelper.getCacheByOid(plt.getSdrSubAccNoOid(), SubAccount.class);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pll from PlList pll ");
			queryBuilder.append(" where pll.memberBySdrMbrIdOid    = :sdrMbrIdOid ");
			queryBuilder.append("   and pll.accountBySdrAccIdOid   = :accountBySdrAccIdOid ");
			queryBuilder.append("   and pll.sdrSubaccNoOid         = :sdrSubAccNoOid ");
			queryBuilder.append("   and pll.memberByRcvMbrIdOid    = :rcvMbrIdOid ");
			queryBuilder.append("   and pll.accountByPlRcvAccIdOid = :plRcvAccIdOid ");
			queryBuilder.append("   and pll.accountByRcvAccIdOid   = :rcvAccIdOid");
			queryBuilder.append("   and pll.rcvSubaccNoOid         = :rcvSubAccNoOid ");
			queryBuilder.append("   and pll.plContractno           = :plContractNo ");
			queryBuilder.append("   and pll.plReason               = :plReason ");
			
			Query<PlList> query = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.equals(CollateralConstants.ALT_FLAG, altArtFlag)) {
				query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, plt.getPlOwnerMbrIdOid());
				query.setParameter(QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID, plt.getPlOwnerAccIdOid());
				query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, plt.getPlOwnerSubAccNoOid());
				query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, plt.getRcvMbrIdOid());
				query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID, plt.getRcvAccIdOid());
				query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID, subAccount.getSubAccCode().equals(REHIN_ALINAN_KIYMETLER) ? plt.getRcvAccIdOid() : plt.getPlOwnerAccIdOid());
				query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, plt.getRcvSubAccNoOid());
				query.setParameter(QUERY_PARAM_PL_CONTRACT_NO, plt.getPlContractNo());
				query.setParameter(QUERY_PARAM_PL_REASON, plt.getPlReason());

			}
			else if (StringUtils.equals(CollateralConstants.ART_FLAG, altArtFlag)) {
				query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, plt.getPlOwnerMbrIdOid());
				query.setParameter(QUERY_PARAM_ACC_BY_SDR_ACC_ID_OID, plt.getPlOwnerAccIdOid());
				query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, plt.getPlOwnerSubAccNoOid());
				query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, plt.getSdrMbrIdOid());
				query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID, plt.getSdrAccIdOid());
				query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID, subAccount.getSubAccCode().equals(REHIN_ALINAN_KIYMETLER) ? plt.getSdrAccIdOid() : plt.getPlOwnerAccIdOid());
				query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, plt.getSdrSubAccNoOid());
				query.setParameter(QUERY_PARAM_PL_CONTRACT_NO, plt.getPlContractNo());
				query.setParameter(QUERY_PARAM_PL_REASON, plt.getPlReason());
			}
			
			List<PlList> list = query.list();
			if (!list.isEmpty())
				return list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static void updateRelatedPlTransaction(PlTransaction plt) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update PlTransaction pt ");
			queryBuilder.append("   set pt.opStat = :opStat ");
			queryBuilder.append(" where pt.plType = :plType ");
			queryBuilder.append("   and pt.altArtFlag = :altArtFlag");
			queryBuilder.append("   and pt.plOwnerMbrIdOid =:plOwnerMbrIdOid");
			queryBuilder.append("   and pt.plOwnerAccIdOid = :plOwnerAccIdOid");
			queryBuilder.append("   and pt.plOwnerSubAccNoOid = :plOwnerSubAccNoOid");
			queryBuilder.append("   and pt.sdrMbrIdOid = :sdrMbrIdOid");
			queryBuilder.append("   and pt.sdrAccIdOid = :sdrAccIdOid");
			queryBuilder.append("   and pt.sdrSubAccNoOid = :sdrSubAccNoOid");
			queryBuilder.append("   and pt.rcvMbrIdOid =:rcvMbrIdOid ");
			queryBuilder.append("   and pt.rcvAccIdOid =:rcvAccIdOid  ");
			queryBuilder.append("   and pt.rcvSubAccNoOid = :rcvSubAccNoOid ");
			queryBuilder.append("   and pt.plContractNo =:plContractNo ");
			queryBuilder.append("   and pt.plReason =:plReason ");
			queryBuilder.append("   and pt.relatedPlContractNo =:relatedPlContractNo ");
			queryBuilder.append("   and pt.relatedPlReason = :relatedPlReason ");
			queryBuilder.append("   and pt.opStat =:opStat ");
			queryBuilder.append("   and pt.objid <>:objid ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, BAKIYE_BEKLEYEN);
			query.setParameter(QUERY_PARAM_PL_TYPE, plt.getPlType());
			query.setParameter(QUERY_PARAM_ALT_ART_FLAG, plt.getAltArtFlag());
			query.setParameter(QUERY_PARAM_PL_OWNER_MBR_ID_OID, plt.getPlOwnerMbrIdOid());
			query.setParameter(QUERY_PARAM_PL_OWNER_ACC_ID_OID, plt.getPlOwnerAccIdOid());
			query.setParameter(QUERY_PARAM_PL_OWNER_SUB_ACC_NO_OID, plt.getPlOwnerSubAccNoOid());
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, plt.getSdrMbrIdOid());
			query.setParameter(QUERY_PARAM_SDR_ACC_ID_OID, plt.getSdrAccIdOid());
			query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, plt.getSdrSubAccNoOid());
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, plt.getRcvMbrIdOid());
			query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID, plt.getRcvAccIdOid());
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, plt.getRcvSubAccNoOid());
			query.setParameter(QUERY_PARAM_PL_CONTRACT_NO, plt.getPlContractNo());
			query.setParameter(QUERY_PARAM_PL_REASON, plt.getPlReason());
			query.setParameter(QUERY_PARAM_RELATED_PL_CONTRACT_NO, plt.getRelatedPlContractNo());
			query.setParameter(QUERY_PARAM_RELATED_PL_REASON, plt.getRelatedPlReason());
			query.setParameter(QUERY_PARAM_OP_STAT, plt.getOpStat());
			query.setParameter(QUERY_PARAM_OBJID, plt.getObjid());
			
			int updateResult = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "updateRelatedPlTransaction >> PlTransaction updated: " + updateResult );
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public static boolean findRelatedPlTransaction(PlTransaction plt) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pt from PlTransaction pt ");
			queryBuilder.append(" where pt.altArtFlag = :altArtFlag");
			queryBuilder.append("   and pt.plOwnerMbrIdOid =:plOwnerMbrIdOid");
			queryBuilder.append("   and pt.plOwnerAccIdOid = :plOwnerAccIdOid");
			queryBuilder.append("   and pt.plOwnerSubAccNoOid = :plOwnerSubAccNoOid");
			queryBuilder.append("   and pt.sdrMbrIdOid = :sdrMbrIdOid");
			queryBuilder.append("   and pt.sdrAccIdOid = :sdrAccIdOid");
			queryBuilder.append("   and pt.sdrSubAccNoOid = :sdrSubAccNoOid");
			queryBuilder.append("   and pt.rcvMbrIdOid =:rcvMbrIdOid ");
			queryBuilder.append("   and pt.rcvAccIdOid =:rcvAccIdOid  ");
			queryBuilder.append("   and pt.rcvSubAccNoOid = :rcvSubAccNoOid ");
			queryBuilder.append("   and pt.plContractNo =:plContractNo ");
			queryBuilder.append("   and pt.plReason =:plReason ");
			queryBuilder.append("   and pt.relatedPlContractNo =:relatedPlContractNo ");
			queryBuilder.append("   and pt.relatedPlReason = :relatedPlReason ");
			queryBuilder.append("   and pt.opStat in ('ON','GR','KG') ");
			queryBuilder.append("   and pt.objid <>:objid ");
			
			Query<PlTransaction> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ALT_ART_FLAG, plt.getAltArtFlag());
			query.setParameter(QUERY_PARAM_PL_OWNER_MBR_ID_OID, plt.getPlOwnerMbrIdOid());
			query.setParameter(QUERY_PARAM_PL_OWNER_ACC_ID_OID, plt.getPlOwnerAccIdOid());
			query.setParameter(QUERY_PARAM_PL_OWNER_SUB_ACC_NO_OID, plt.getPlOwnerSubAccNoOid());
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, plt.getSdrMbrIdOid());
			query.setParameter(QUERY_PARAM_SDR_ACC_ID_OID, plt.getSdrAccIdOid());
			query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, plt.getSdrSubAccNoOid());
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, plt.getRcvMbrIdOid());
			query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID, plt.getRcvAccIdOid());
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, plt.getRcvSubAccNoOid());
			query.setParameter(QUERY_PARAM_PL_CONTRACT_NO, plt.getPlContractNo());
			query.setParameter(QUERY_PARAM_PL_REASON, plt.getPlReason());
			query.setParameter(QUERY_PARAM_RELATED_PL_CONTRACT_NO, plt.getRelatedPlContractNo());
			query.setParameter(QUERY_PARAM_RELATED_PL_REASON, plt.getRelatedPlReason());
			query.setParameter(QUERY_PARAM_OBJID, plt.getObjid());
			
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	public static SP createPlInstruction(String isinMicOid, String instCode,
			String addDefCodeOid, BigDecimal amount, String sdrMbrOid, String msgSeqNo,
			String sdrAccOid, String sdrSubAccOid, String rcvMbrOid,
			String rcvAccOid, String rcvSubAccOid, String date, String msgIdOid) throws KSPException {
		try {
			String talimatId = HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID);
			
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put(PARAM_KEY_MKK_INST_CODE, instCode);
			tempSp = ServiceExecuter.execute(tempSp);
			
			String instCodeOid = tempSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String instSeqNo   = "1";

			tempSp.clear();
			tempSp.put(PARAM_KEY_MKK_INST_ID, talimatId);
			tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO, instSeqNo);
			tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			tempSp.put(PARAM_KEY_MKK_INST_STATUS, ANLIK);
			tempSp.put(PARAM_KEY_MKK_INST_DATE, (new MKKDateTime(true)).toString());
			tempSp.put(PARAM_KEY_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
			tempSp.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
			tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
			tempSp.put(PARAM_KEY_MKK_INST_AMOUNT, amount);
			tempSp.put(PARAM_KEY_MKK_INST_REMAINDER, amount);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, sdrMbrOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, sdrAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, sdrSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, rcvMbrOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_ACC_OID, rcvAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_SUB_OID, rcvSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_START_DATE, new MKKDateTime(date).toString());
			tempSp.put(PARAM_KEY_MKK_INST_START_TIME, DEFAULT_INST_START_TIME);
			tempSp.put(PARAM_KEY_MKK_INST_END_DATE, new MKKDateTime(date).toString());
			tempSp.put(PARAM_KEY_MKK_INST_END_TIME, DEFAULT_INST_END_TIME);
			tempSp.put(PARAM_KEY_MKK_INST_PIECED, KSPConstants.HAYIR);
			tempSp.put(PARAM_KEY_MKK_INST_PRIORITY, KSPConstants.TALIMAT_ONCELIK_BES);
			tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
			tempSp.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, BigDecimal.ZERO);
			if (!msgSeqNo.equals(""))
				tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSeqNo);
			else
				tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, "1");
			
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			
			return ServiceExecuter.execute(tempSp);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return null;
	}

	public static SP validate(SP inSp) throws KSPException {
		SP tempSp = new SP();
		SP outSp = new SP();

		try {
			String sdrMbrCode = inSp.getAsString("PL_SDR_MBR_ID");
			String sdrAccNo = inSp.getAsString("PL_SDR_ACC_NO");
			String rcvMbrCode = inSp.getAsString("PL_RCV_MBR_ID");
			String rcvAccNo = inSp.getAsString("PL_RCV_ACC_NO");
			String plRcvSubAcc = inSp.getAsString("PL_RCV_SUB_ACC_NO");
			String sender = inSp.getAsString(MESSAGE_PARAM_SENDER_USER);
			String senderMember = inSp.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE);
			String addDefCode = inSp.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String isin = inSp.getAsString(PARAM_KEY_ISIN);
			String mic = inSp.getAsString(PARAM_KEY_MIC);
			String purpose = inSp.getAsString(MESSAGE_PARAM_PURPOSE);

			SP tmpSP = new SP();
			tmpSP.put(PARAM_KEY_USER_CODE, sender);
			tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			String userType = ServiceExecuter.execute(tmpSP).getAsString(PARAM_KEY_USER_TYPE);

			// yetki
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put(PARAM_KEY_USER_CODE, sender);
			tempSp.put(PARAM_KEY_MBR_ID, senderMember);
			tempSp.put(PARAM_KEY_MSG_TYPE, REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_PURPOSE, purpose);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının işlem yapma yetkisi yoktur.");

			// gonderen uye geçerlilik
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, purpose);
			tempSp.put(PARAM_KEY_SEND_OR_RECEIVE, SENDER);
			tempSp.put(PARAM_KEY_MEMBER_ID, sdrMbrCode);
			ServiceExecuter.execute(tempSp);

			// Alan Uye geçerlilik
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, purpose);
			tempSp.put(PARAM_KEY_SEND_OR_RECEIVE, RECEIVER);
			tempSp.put(PARAM_KEY_MEMBER_ID, rcvMbrCode);
			ServiceExecuter.execute(tempSp);

			// Gonderen Hesap geçerlilik
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, purpose);
			tempSp.put(PARAM_KEY_SEND_OR_RECEIVE, RECEIVER);
			tempSp.put(PARAM_KEY_MEMBER_ID, sdrMbrCode);
			tempSp.put(PARAM_KEY_ACC_NO, sdrAccNo);
			ServiceExecuter.execute(tempSp);

			// Alan Hesabı Kontrol İşlemleri
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, purpose);
			tempSp.put(PARAM_KEY_SEND_OR_RECEIVE, RECEIVER);
			tempSp.put(PARAM_KEY_MEMBER_ID, rcvMbrCode);
			tempSp.put(PARAM_KEY_ACC_NO, rcvAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACC_OID, tempSp.get(PARAM_KEY_ACC_OID).toString());

			// Alan Hesabının MKK Sicil Numarası Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			tempSp.put(PARAM_KEY_MEMBER_ID, rcvMbrCode);
			tempSp.put(PARAM_KEY_ACC_NO, rcvAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(RT44_errorCode, "");

			// Alan Alt Hesap
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, plRcvSubAcc);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(TM44_errorCode, "");

			// MIC+ISIN Kodu Tanımlı Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put(PARAM_KEY_ISIN, isin);
			tempSp.put(PARAM_KEY_MIC, mic);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, purpose);
			ServiceExecuter.execute(tempSp);

			// Ek Tanım Tanımlı Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, purpose);
			tempSp.put(PARAM_KEY_SENDER_RECEIVER, RECEIVER);
			tempSp.put(PARAM_KEY_MBR_ID, rcvMbrCode);
			ServiceExecuter.execute(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	@SuppressWarnings("unchecked")
	public static PlTransaction anyRelatedPlTransaction(String plType, String altArtFlag, String plOwnerMbrIdOid, String plOwnerAccIdOid,
			String plOwnerSubAccNoOid, String sdrMbrIdOid, String sdrAccIdOid, String sdrSubAccNoOid, String rcvMbrIdOid, String rcvAccIdOid,
			String rcvSubAccNoOid, String plContractNo, String plReason, String opStat) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pt from PlTransaction pt ");
			queryBuilder.append(" where pt.plType = :plType ");

			if (!StringUtils.isEmpty(altArtFlag))
				queryBuilder.append(" and pt.altArtFlag = :altArtFlag");
			if (!StringUtils.isEmpty(plOwnerMbrIdOid))
				queryBuilder.append(" and pt.plOwnerMbrIdOid =:plOwnerMbrIdOid");
			if (!StringUtils.isEmpty(plOwnerAccIdOid))
				queryBuilder.append(" and pt.plOwnerAccIdOid =:plOwnerAccIdOid");
			if (!StringUtils.isEmpty(plOwnerSubAccNoOid))
				queryBuilder.append(" and pt.plOwnerSubAccNoOid =:plOwnerSubAccNoOid ");
			if (!StringUtils.isEmpty(sdrMbrIdOid))
				queryBuilder.append(" and pt.sdrMbrIdOid = :sdrMbrIdOid");
			if (!StringUtils.isEmpty(sdrAccIdOid))
				queryBuilder.append(" and pt.sdrAccIdOid = :sdrAccIdOid");
			if (!StringUtils.isEmpty(sdrSubAccNoOid))
				queryBuilder.append(" and pt.sdrSubAccNoOid = :sdrSubAccNoOid");
			if (!StringUtils.isEmpty(rcvMbrIdOid))
				queryBuilder.append(" and pt.rcvMbrIdOid =:rcvMbrIdOid ");
			if (!StringUtils.isEmpty(rcvAccIdOid))
				queryBuilder.append(" and pt.rcvAccIdOid =:rcvAccIdOid  ");
			if (!StringUtils.isEmpty(rcvSubAccNoOid))
				queryBuilder.append(" and pt.rcvSubAccNoOid = :rcvSubAccNoOid ");
			if (!StringUtils.isEmpty(plContractNo))
				queryBuilder.append(" and pt.plContractNo =:plContractNo ");
			if (!StringUtils.isEmpty(plReason))
				queryBuilder.append(" and pt.plReason =:plReason  ");
			if (!StringUtils.isEmpty(opStat))
				queryBuilder.append(" and pt.opStat =:opStat  ");
			
			Query<PlTransaction> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PL_TYPE, plType);
			if (!StringUtils.isEmpty(altArtFlag))
				query.setParameter(QUERY_PARAM_ALT_ART_FLAG, altArtFlag);
			if (!StringUtils.isEmpty(plOwnerMbrIdOid))
				query.setParameter(QUERY_PARAM_PL_OWNER_MBR_ID_OID, plOwnerMbrIdOid);
			if (!StringUtils.isEmpty(sdrMbrIdOid))
				query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID, sdrMbrIdOid);
			if (!StringUtils.isEmpty(sdrAccIdOid))
				query.setParameter(QUERY_PARAM_SDR_ACC_ID_OID, sdrAccIdOid);
			if (!StringUtils.isEmpty(sdrSubAccNoOid))
				query.setParameter(QUERY_PARAM_SDR_SUB_ACC_NO_OID, sdrSubAccNoOid);
			if (!StringUtils.isEmpty(rcvMbrIdOid))
				query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID, rcvMbrIdOid);
			if (!StringUtils.isEmpty(rcvAccIdOid))
				query.setParameter(QUERY_PARAM_RCV_ACC_ID_OID, rcvAccIdOid);
			if (!StringUtils.isEmpty(rcvSubAccNoOid))
				query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID, rcvSubAccNoOid);
			if (!StringUtils.isEmpty(plContractNo))
				query.setParameter(QUERY_PARAM_PL_CONTRACT_NO, plContractNo);
			if (!StringUtils.isEmpty(plReason))
				query.setParameter(QUERY_PARAM_PL_REASON, plReason);
			if (!StringUtils.isEmpty(plOwnerAccIdOid))
				query.setParameter(QUERY_PARAM_PL_OWNER_ACC_ID_OID, plOwnerAccIdOid);
			if (!StringUtils.isEmpty(plOwnerSubAccNoOid))
				query.setParameter(QUERY_PARAM_PL_OWNER_SUB_ACC_NO_OID, plOwnerSubAccNoOid);
			if (!StringUtils.isEmpty(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			List<PlTransaction> trns = query.list();
			if (!trns.isEmpty())
				return trns.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	public static PlEntry getPlEntryByMsgIdOid(String msgIdOid, String objid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PlEntry> query = session.createQuery("select plEntry from PlEntry plEntry where plEntry.msgIdOid =:msgIdOid and plEntry.objid <>:objid ");
			query.setParameter(QUERY_PARAM_MSG_ID_OID, msgIdOid);
			query.setParameter(QUERY_PARAM_OBJID, objid);
			List<PlEntry> list = query.list();
			if(!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static boolean addDefContextExist(String context, String addDefCode) throws KSPException {
		boolean contextFlag = false;
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select addef.objid from SecAdditionalDef as addef where addef.addDefCode =:addDefCode and addef.context = :context");
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE, addDefCode);
			query.setParameter(QUERY_PARAM_CONTEXT, context);
			List<?> lst = query.list();
			if (!lst.isEmpty())
				contextFlag = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return contextFlag;
	}

	@SuppressWarnings("unchecked")
	public static List<AccountIdentity> isPartnershipAccount(String mbrAccNo, String memberByMbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder querybuBuilder = new StringBuilder();
			querybuBuilder.append("select accIdentity ");
			querybuBuilder.append("  from AccountIdentity accIdentity ");
			querybuBuilder.append(" where accIdentity.account.objid = (select aim.account.objid from AccsInMbr aim ");
			querybuBuilder.append("                                     where aim.mbrAccNo = :mbrAccNo  ");
			querybuBuilder.append("                                       and aim.memberByMbrIdOid.objid=:mbrIdOid) ");
			
			Query<AccountIdentity> query = session.createQuery(querybuBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ACC_NO, mbrAccNo);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, memberByMbrIdOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	public static SP getIsinMicOid(String isin, String mic) throws KSPException {
		SP tmp = new SP();
		tmp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tmp.put(PARAM_KEY_ISIN, isin);
		SP spOut = new SP();

		if (mic == null || "".equals(mic)) {
			tmp = ServiceExecuter.execute(tmp);
			if (!tmp.isEmpty()) {
				spOut.put(PARAM_KEY_ISIN_MIC_OID, tmp.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_ISIN_MIC_OID));
				spOut.put(PARAM_KEY_MIC, tmp.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_MIC));
				return spOut;
			}
		}
		else {
			tmp.put(PARAM_KEY_MIC, mic);
			tmp = ServiceExecuter.execute(tmp);
			return tmp.isEmpty() ? null : tmp;
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.RT_CREATE_DOR_ACC_PL_BALANCE)
	public SP createDorAccPlBalance(SP inSp) throws KSPException {
		try {
			DorAccPlBalance dorAccPlBalanceRHNA = new DorAccPlBalance();
			dorAccPlBalanceRHNA.setDorAccOid(inSp.getAsString(PARAM_KEY_DOR_ACC_OID));
			dorAccPlBalanceRHNA.setPlBalanceOid(inSp.getAsString(PARAM_KEY_PL_BALANCE));
			dorAccPlBalanceRHNA.setPlBalance(inSp.get(PARAM_KEY_PL_BALANCE).toBigDecimal());
			dorAccPlBalanceRHNA.setPlRcvSubAccOid(inSp.getAsString(PARAM_KEY_RCV_SUB_ACC_OID));
			dorAccPlBalanceRHNA.setOpStat(CollateralConstants.PL_DOR_ACC_GR);
			dorAccPlBalanceRHNA.setRecordStatus(STATUS_ACTIVE);

			Session session = HibernateUtil.getSession();
			session.save(dorAccPlBalanceRHNA);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static CSBag getRtExitOrderList(CSBag inBag, String[] opTypeList) throws CSException {
		CSBag outBag = new CSBag();

		Map<String, SP> accountMap = new HashMap<>();
		Map<String, String> subAccountMap = new HashMap<>();

		try {
			Session session = HibernateUtil.getSession();

			// Tablo Bilgileri
			String emirDurumu = "";
			String valorTarihi = "";
			String mesajDate = "";
			String mesajNo = "";
			String emirSiraNo = "";
			String mic = "";
			String isin = "";
			String ekTanim = "";
			String fromMember = "";
			String fromAccount = "";
			String fromSub = "";
			String adet = "0";
			String toMember = "";
			String toAccount = "";
			String toSub = "";
			String expl = "";
			String senderTitle = "";
			String receiverTitle = "";
			String refNo = "";
			String dlOid = "";
			String plReason = "";
			String senderMbrOid = "";
			String receiverMbrOid = "";
			String senderMbrId = "";
			String receiverMbrId = "";

			Member senderMember;
			Member receiverMember;
			SecAdditionalDef additionalDef;

			String rtSdrMbr = inBag.get(PARAM_KEY_RT_SDR_MBR).toString();
			String rtSdrAcc = inBag.get(PARAM_KEY_RT_SDR_ACC).toString();
			String rtRcvMbr = inBag.get(PARAM_KEY_RT_RCV_MBR).toString();
			String rtRcvAcc = inBag.get(PARAM_KEY_RT_RCV_ACC).toString();
			String rtIsin   = inBag.get(PARAM_KEY_RT_ISIN).toString();
			String cikisTipi= inBag.get(PARAM_KEY_CIKIS_TIPI).toString();

			if (StringUtils.isNotEmpty(rtSdrMbr)) {
				senderMember = new MemberModel().findByMbrId(rtSdrMbr);
				if (senderMember != null) {
					senderMbrOid = senderMember.getObjid();
					senderMbrId = senderMember.getMbrId();
				}
			}

			if (StringUtils.isNotEmpty(rtRcvMbr)) {
				receiverMember = new MemberModel().findByMbrId(rtRcvMbr);
				if (receiverMember != null) {
					receiverMbrOid = receiverMember.getObjid();
					receiverMbrId = receiverMember.getMbrId();
				}
			}

			StringBuilder queryBuilder = new StringBuilder();
			if (StringUtils.equals(CollateralConstants.REHIN_CIKIS, cikisTipi)) {
				queryBuilder.append("select pl, im.isin.isin, im.mic.mic, m.preparationDate, m.messageId from PlEntry pl, IsinsMic im, Message m");
				queryBuilder.append(" where pl.distListOid is null ");
			}
			else if (StringUtils.equals(CollateralConstants.HACIZ_CIKIS, cikisTipi)) {
				queryBuilder.append("select pl, im.isin.isin, im.mic.mic, m.preparationDate, m.messageId, dl.referenceNo, dl.objid from PlEntry pl, DistressList dl, IsinsMic im, Message m ");
				queryBuilder.append(" where pl.distListOid = dl.objid ");
				queryBuilder.append("   and pl.distListOid is not null ");
			}

			queryBuilder.append("   and m.objid = pl.msgIdOid ");
			queryBuilder.append("   and im.objid = pl.isinsMicOid ");
			queryBuilder.append("   and pl.altArtFlag is null ");
			queryBuilder.append("   and pl.opStat in (:opTypeList)");
			queryBuilder.append("   and pl.plType=:plType ");
			queryBuilder.append("   and pl.valorDate >= :valorDate ");

			if (StringUtils.isNotEmpty(senderMbrOid))
				queryBuilder.append("   and pl.memberBySdrMbrIdOid = :senderMbrOid ");

			if (StringUtils.isNotEmpty(receiverMbrOid))
				queryBuilder.append("   and pl.memberByRcvMbrIdOid = :receiverMbrOid ");

			if (StringUtils.isNotEmpty(rtIsin))
				queryBuilder.append("   and im.isin.isin = :isin ");

			queryBuilder.append("order by pl.msgSeqNo asc");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameterList(QUERY_PARAM_OP_TYPE_LIST, opTypeList);
			query.setParameter(QUERY_PARAM_PL_TYPE, CollateralConstants.RT_CIKIS);
			query.setParameter(QUERY_PARAM_VALOR_DATE, new MKKDateTime(true).getTime());

			if (StringUtils.isNotEmpty(senderMbrOid))
				query.setParameter(QUERY_PARAM_SENDER_MBR_OID, senderMbrOid);

			if (StringUtils.isNotEmpty(receiverMbrOid))

				query.setParameter(QUERY_PARAM_RECEIVER_MBR_OID, receiverMbrOid);
			if (StringUtils.isNotEmpty(rtIsin))
				query.setParameter(QUERY_PARAM_ISIN, rtIsin);

			List<Object[]> list = query.list();

			PlEntry plEntry;
			SP accountSP;
			int rowNum = 0;
			BigDecimal negative1 = new BigDecimal("-1");
			for (Object[] obj : list) {
				plEntry = (PlEntry) obj[0];
				isin = obj[1].toString();
				mic = obj[2].toString();
				mesajDate = obj[3].toString();
				mesajNo = obj[4].toString();

				if (StringUtils.equals(CollateralConstants.HACIZ_CIKIS, cikisTipi)) {
					refNo = obj[5].toString();
					dlOid = obj[6].toString();
				}

				if (plEntry.getPlReason() != null)
					plReason = plEntry.getPlReason();

				// Emir Durumu
				if (plEntry.getOpStat() != null)
					emirDurumu = plEntry.getOpStat();

				// Valor Tarihi
				if (plEntry.getValorDate() != null)
					valorTarihi = plEntry.getValorDate();

				// Emir Sıra No
				if (plEntry.getMsgSeqNo() != -1)
					emirSiraNo = String.valueOf(plEntry.getMsgSeqNo());

				// Adet Bilgisi
				if (plEntry.getAmount().compareTo(negative1) != 0)
					adet = plEntry.getAmount().toString();

				// Açıklama
				if (plEntry.getPlComment() != null)
					expl = plEntry.getPlComment();

				// Ek Tanim
				additionalDef = CacheHelper.getCacheByOid(plEntry.getSecAdditionalDefOid(), SecAdditionalDef.class);
				if (additionalDef != null)
					ekTanim = additionalDef.getAddDefCode();

				// Alan Üye
				if (StringUtils.isNotEmpty(senderMbrId)) {
					fromMember = senderMbrId;
				}
				else {
					senderMember = CacheHelper.getCacheByOid(plEntry.getMemberBySdrMbrIdOid(), Member.class);
					if (senderMember != null)
						fromMember = senderMember.getMbrId();
				}

				// Gönderen Hesap
				if (!accountMap.containsKey(plEntry.getAccountBySdrAccIdOid()))
					accountMap.put(plEntry.getAccountBySdrAccIdOid(), getAccountSP(plEntry.getAccountBySdrAccIdOid()));

				accountSP = accountMap.get(plEntry.getAccountBySdrAccIdOid());
				fromAccount = accountSP.getAsString(PARAM_KEY_ACC_NO);
				senderTitle = accountSP.getAsString(PARAM_KEY_TITLE);
				if (StringUtils.isNotBlank(rtSdrAcc) && !rtSdrAcc.equals(fromAccount))
					continue;

				// Gönderen Alt Hesap
				if (!subAccountMap.containsKey(plEntry.getSdrSubaccNoOid()))
					subAccountMap.put(plEntry.getSdrSubaccNoOid(), getSubAccCodeFromOid(plEntry.getSdrSubaccNoOid()));

				fromSub = subAccountMap.get(plEntry.getSdrSubaccNoOid());

				// Alan Üye
				if (StringUtils.isNotEmpty(receiverMbrId)) {
					toMember = receiverMbrId;
				}
				else {
					receiverMember = CacheHelper.getCacheByOid(plEntry.getMemberByRcvMbrIdOid(), Member.class);
					if (receiverMember != null)
						toMember = receiverMember.getMbrId();
				}

				// Alan Hesap
				if (!accountMap.containsKey(plEntry.getAccountByPlRcvAccIdOid()))
					accountMap.put(plEntry.getAccountByPlRcvAccIdOid(), getAccountSP(plEntry.getAccountByPlRcvAccIdOid()));

				accountSP = accountMap.get(plEntry.getAccountByPlRcvAccIdOid());
				toAccount = accountSP.getAsString(PARAM_KEY_ACC_NO);
				receiverTitle = accountSP.getAsString(PARAM_KEY_TITLE);
				if (!(StringUtils.isNotBlank(rtRcvAcc) && !rtRcvAcc.equals(toAccount))) {
					// Alan Alt Hesap
					if (!subAccountMap.containsKey(plEntry.getRcvSubaccNoOid()))
						subAccountMap.put(plEntry.getRcvSubaccNoOid(), getSubAccCodeFromOid(plEntry.getRcvSubaccNoOid()));

					toSub = subAccountMap.get(plEntry.getRcvSubaccNoOid());

					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_CHECK              , 0);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_EMIR_DURUMU        , emirDurumu);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_MSJ_DATE           , mesajDate);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_VALOR_DATE         , valorTarihi);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_MKK_MSJ_NO         , mesajNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_EMIR_SIRA_NO       , emirSiraNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_MIC                , mic);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_ISIN               , isin);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_EK_TANIM           , ekTanim);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_SENDER             , fromMember);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_SENDER_ACCOUNT     , fromAccount);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT , fromSub);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_SENDER_TITLE       , senderTitle);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_AMOUNT             , adet);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_RECEIVER           , toMember);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO , toAccount);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, toSub);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_ACIKLAMA           , expl);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_OID                , plEntry.getObjid());
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_RECEIVER_TITLE     , receiverTitle);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_HC_REFERENCE_NO           , refNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_DIST_LIST_OID             , dlOid);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_REASON             , plReason);
					outBag.put(PARAM_KEY_ORDER_TABLE, rowNum, PARAM_KEY_MKK_RT_CONTRACT_NO        , plEntry.getPlContractno());
					
					rowNum++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

	public static void makeExchangeBanControls(String fromMemberCode, String plSendAccNo, String toMemberCode, String toAccNo, String isinMicOid) throws KSPException {
		List<AccountIdentity> senderMemberRegNoList = isPartnershipAccount(plSendAccNo, new MemberModel().findByMbrId(fromMemberCode).getObjid());
		List<AccountIdentity> rcvMemberRegNoList    = isPartnershipAccount(toAccNo, new MemberModel().findByMbrId(toMemberCode).getObjid());
		if (((senderMemberRegNoList.size() > 1) || (rcvMemberRegNoList.size() > 1)))
			throw new KSPException(ErrorConstants.KT211_errorCode, "Satış kısıtlı Ek tanım için Alan veya gönderen hesap müşterek olamaz.");

		if (((senderMemberRegNoList.isEmpty()) || (rcvMemberRegNoList.isEmpty())))
			throw new KSPException(ErrorConstants.KT211_errorCode, "Satış kısıtlı Ek tanım için Alan veya gönderen hesap müşterek olamaz.");

		int senderMemberRegNo = senderMemberRegNoList.get(0).getInvestor().getRegistryNo();
		int rcvMemberRegNo = rcvMemberRegNoList.get(0).getInvestor().getRegistryNo();

		if (senderMemberRegNo != rcvMemberRegNo) {
			SP banServiceSP = new SP();
			banServiceSP.setServiceName(MksServiceEnum.EXCHANGEBAN_IS_EXCH_BAN_EXISTS);
			banServiceSP.put(PARAM_KEY_REGISTRY_NO, senderMemberRegNo);
			banServiceSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			banServiceSP.put(PARAM_KEY_BAN_TYPE_LIST, 0, "BAN_TYPE", "4");
			banServiceSP.put(PARAM_KEY_BAN_TYPE_LIST, 1, "BAN_TYPE", "6");

			SP spout = ServiceExecuter.execute(banServiceSP);
			if (spout.get(PARAM_KEY_EXISTS).toBoolean())
				throw new KSPException(ErrorConstants.KT209_errorCode, "Satış Kısıt Türü 'Pay Devirsiz Satış Kısıtı' olduğundan virman yapılamaz");
		}
	}

	@SuppressWarnings("unchecked")
	private static PlEntry findPLEntry(String contractNo, String isinsMicOid, String addDefCodeOid, String type) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PlEntry> query = session.createQuery("select pe from PlEntry pe where pe.plContractno = :contractNo and pe.plType = :type and pe.isinsMicOid = :isinMicOid and pe.secAdditionalDefOid = :addDefCodeOid and pe.opStat = 'KO' order by creationDate");
			query.setParameter(QUERY_PARAM_CONTRACT_NO, contractNo);
			query.setParameter(QUERY_PARAM_TYPE, type);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinsMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefCodeOid);
			List<PlEntry> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	private static List<PlEntry> findPLEntry(String contractNo, String sdrMbrIdOid, String sdrAccOid, String rcvMbrIdOid, String plRcvAccOid, String rcvSubAccNoOid, String isinMicOid, String addDefCodeOid, boolean isApproveProcess) throws KSPException {
		List<PlEntry> plEntryList = Collections.emptyList();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pe from PlEntry pe ");
			queryBuilder.append(" where pe.plContractno           = :contractNo ");
			queryBuilder.append("   and pe.memberBySdrMbrIdOid    = :sdrMbrIdOid ");
			queryBuilder.append("   and pe.accountBySdrAccIdOid   = :sdrAccOid ");
			queryBuilder.append("   and pe.memberByRcvMbrIdOid    = :rcvMbrIdOid ");
			queryBuilder.append("   and pe.accountByPlRcvAccIdOid = :plRcvAccIdOid ");
			queryBuilder.append("   and pe.rcvSubaccNoOid         = :rcvSubAccNoOid ");
			queryBuilder.append("   and pe.isinsMicOid            = :isinMicOid ");
			queryBuilder.append("   and pe.secAdditionalDefOid    = :addDefCodeOid ");
			queryBuilder.append("   and pe.plType                 = :type ");
			if(isApproveProcess)
				queryBuilder.append(" and pe.opStat               = 'KO' ");
			else
				queryBuilder.append(" and pe.opStat NOT IN ('IP','RO') ");
			
			queryBuilder.append(" order by creationDate");
			
			Query<PlEntry> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_CONTRACT_NO        , contractNo);
			query.setParameter(QUERY_PARAM_SDR_MBR_ID_OID     , sdrMbrIdOid);
			query.setParameter(QUERY_PARAM_SDR_ACC_OID        , sdrAccOid);
			query.setParameter(QUERY_PARAM_RCV_MBR_ID_OID     , rcvMbrIdOid);
			query.setParameter(QUERY_PARAM_PL_RCV_ACC_ID_OID  , plRcvAccOid);
			query.setParameter(QUERY_PARAM_RCV_SUB_ACC_NO_OID , rcvSubAccNoOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID       , isinMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID   , addDefCodeOid);
			query.setParameter(QUERY_PARAM_TYPE               , CollateralConstants.RT_GIRIS);
			
			long queryStartTime = System.currentTimeMillis();
			
			plEntryList = query.list();
			
			long queryElapsedTime = System.currentTimeMillis() - queryStartTime;
			
			StringBuilder logBuilder = new StringBuilder();
			logBuilder.append("findPLEntry called \n");
			logBuilder.append("****************** Parameters *********************\n");
			logBuilder.append("* contractNo:     ").append(contractNo).append("\n");
			logBuilder.append("* sdrMbrIdOid:    ").append(sdrMbrIdOid).append("\n");
			logBuilder.append("* sdrAccOid:      ").append(sdrAccOid).append("\n");
			logBuilder.append("* rcvMbrIdOid:    ").append(rcvMbrIdOid).append("\n");
			logBuilder.append("* plRcvAccOid:    ").append(plRcvAccOid).append("\n");
			logBuilder.append("* rcvSubAccNoOid: ").append(rcvSubAccNoOid).append("\n");
			logBuilder.append("* isinMicOid:     ").append(isinMicOid).append("\n");
			logBuilder.append("* addDefCodeOid:  ").append(addDefCodeOid).append("\n");
			logBuilder.append("* approveProcess: ").append(isApproveProcess).append("\n\n");
			
			logBuilder.append("****************** Result *************************\n");
			if (!plEntryList.isEmpty())
				logBuilder.append("Record Found >> Count: ").append(plEntryList.size());
			else
				logBuilder.append("No Record Found !!");
			
			logBuilder.append("\nQuery is finished in ").append(queryElapsedTime).append(" msn");
			
			MkkLogger.log(MkkLevel.INFO, logBuilder.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return plEntryList;
	}
	
	private static List<PlEntry> findPLEntry(PlEntry plEntry, boolean isApproveProcess) throws KSPException {
		return findPLEntry(plEntry.getPlContractno(),
				plEntry.getMemberBySdrMbrIdOid(),
				plEntry.getAccountBySdrAccIdOid(),
				plEntry.getMemberByRcvMbrIdOid(),
				plEntry.getAccountByPlRcvAccIdOid(),
				plEntry.getRcvSubaccNoOid(),
				plEntry.getIsinsMicOid(),
				plEntry.getSecAdditionalDefOid(),
				isApproveProcess);
	}
	
	private static List<PlEntry> findPLEntry(PlSalesEntry plSalesEntry, boolean isApproveProcess) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			PlList plList = session.get(PlList.class, plSalesEntry.getPlListOid());

			return findPLEntry(plList.getPlContractno(),
			        plList.getMemberBySdrMbrIdOid(),
			        plList.getAccountBySdrAccIdOid(),
			        plList.getMemberByRcvMbrIdOid(),
			        plList.getAccountByPlRcvAccIdOid(),
			        plList.getRcvSubaccNoOid(),
			        plSalesEntry.getIsinMicOid(),
			        plSalesEntry.getAddDefCodeOid(),
			        isApproveProcess);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}
	
	/**
	 * For RT Exit Operations
	 * 
	 * @param plEntry
	 * @param plType
	 * @throws KSPException
	 */
	public static void checkContractNo(PlEntry plEntry, String plType) throws KSPException {
		checkContractNo(plEntry, plType, true);
	}
	
	/**
	 * For RT Entry Operations
	 * 
	 * @param plEntry
	 * @param plType
	 * @param isApproveProcess
	 * @throws KSPException
	 */
	public static void checkContractNo(PlEntry plEntry, String plType, boolean isApproveProcess) throws KSPException {
		checkContractNo(plEntry, null, plEntry.getPlContractno(), plEntry.getIsinsMicOid(), plType, isApproveProcess);
	}
	
	/**
	 * For RT40/RT42 processes
	 * 
	 * @param plSalesEntry
	 * @param isApproveProcess
	 * @throws KSPException
	 */
	public static void checkContractNo(PlSalesEntry plSalesEntry, boolean isApproveProcess) throws KSPException {
		checkContractNo(null, plSalesEntry, plSalesEntry.getPlContractno(), plSalesEntry.getIsinMicOid(), CollateralConstants.RT_CIKIS, isApproveProcess);
	}
	
	/**
	 * Check unique record exists for Elus Balance operations
	 * 
	 * @param plEntry
	 * @param plSalesEntry
	 * @param plContractno
	 * @param isinCode
	 * @param plType
	 * @param isApproveProcess
	 * @throws KSPException
	 */
	private static void checkContractNo(PlEntry plEntry, PlSalesEntry plSalesEntry, String plContractno, String isinMicOid, String plType, boolean isApproveProcess) throws KSPException {
		try {
			if (CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_ELUS_PL_REFERENCE_REQUIRED, "0").equals("0"))
				return;
				
			String micCode = getMicFromIsinMicOid(isinMicOid);
			if (!micCode.equals(KSPConstants.MICS_ELUS))
				return;
			
			if (plType.equals(CollateralConstants.RT_GIRIS) && StringUtils.isBlank(plContractno))
				throw new KSPException(ErrorConstants.RT66_errorCode, "Elüs tipindeki kıymetler için Referans bilgisi zorunludur.");

			List<PlEntry> plEntryList = null;
			if (plEntry != null)
				plEntryList = findPLEntry(plEntry, isApproveProcess);
			else
				plEntryList = findPLEntry(plSalesEntry, isApproveProcess);

			boolean isContractNoExists = (plEntryList != null && !plEntryList.isEmpty());
			if (plType.equals(CollateralConstants.RT_GIRIS) && isContractNoExists)
				throw new KSPException(ErrorConstants.RT67_errorCode, "Elüs tipindeki kıymetler için Referans sistemde tanımlı olmamalıdır.");
			else if (plType.equals(CollateralConstants.RT_CIKIS) && !isContractNoExists)
				throw new KSPException(ErrorConstants.RT69_errorCode, "Elüs tipindeki kıymetler için Referans sistemde tanımlı olmalıdır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void checkUserAndAddDefCodeIsKF(String senderUserOid, String addDefCode) throws KSPException {
		try {// Kitle Fonlaması için MKS'de oluşturulacak KF ek tanımın üyeler tarafından rehin işlemine konu olmasının engellenmesi gerekmektedir.
			MbrUser senderUser = CacheHelper.getCacheByOid(senderUserOid, MbrUser.class);
			Member mbr = CacheHelper.getCacheByOid(senderUser.getMbrIdOid(), Member.class);

			if (!mbr.getMbrId().equals(MKK_CODE) && StringUtils.equals(addDefCode, EK_TANIM_KF))
				throw new KSPException(ErrorConstants.RT70_errorCode, "KF ek tanımlı paylar için rehin işlemi oluşturulamaz. İhraççı Şirket ile iletişime geçebilirsiniz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static String checkKFControlAndExecuteServiceInNewTxWithoutException(SP spIn, String senderUserOid, String addDefCode, int index) {	
		
		try {
			checkUserAndAddDefCodeIsKF(senderUserOid, addDefCode);
			
			ServiceExecuter.executeInNewTx(spIn);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "executeServiceInNewTxWithoutException >> Error occured !!", e);
			return String.format("Emir :%d, Hata Nedeni : %s%n", (index + 1), e.getLocalizedMessage());
		}

		return StringUtils.EMPTY;
	}
	
	public static String checkOrderParamExecuteServiceInNewTxWithoutException(SP spIn, int index) {
		
		try {
			ServiceExecuter.executeInNewTx(spIn);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "executeServiceInNewTxWithoutException >> Error occured !!", e);
			return String.format("Emir :%d, Hata Nedeni : %s%n", (index + 1), e.getLocalizedMessage());
		}

		return StringUtils.EMPTY;
	}
	
	public static String getErrorMessage(String rtMsgId, StringBuilder errorMessageBuilder) {
		return String.format("Mesajınız %s Referans Numarası ile Kaydedilmiştir %nAlınan Hatalar: %n%s", rtMsgId, errorMessageBuilder.toString());
	}
	
	public static String executeInNewTxWithNotification(SP orderRelParam, String purpose, String messageNo, String orderNo, String cancelExp, String correctExp, int index) {
		try {
			ServiceExecuter.executeInNewTx(orderRelParam);
		}
		catch (Exception e) {
			return makeNotificationForException(orderRelParam, purpose, messageNo, orderNo, cancelExp, correctExp, index, e);
		}

		return StringUtils.EMPTY;
	}
	
	public static String makeNotificationForException(SP orderRelParam, String purpose, String messageNo, String orderNo, String cancelExp, String correctExp, int index, Exception e) {

		try {
			SP notifSP = new SP();
			notifSP.put(PARAM_KEY_ERROR_CODE      , KSPException.getErrorCodeForCause(e));
			notifSP.put(PARAM_KEY_ERROR_DETAILS   , e.getMessage());
			notifSP.put(PARAM_KEY_TYPE            , REHIN_TEMINAT);
			notifSP.put(PARAM_KEY_PURPOSE         , (purpose != null ? purpose : orderRelParam.getAsString(PARAM_KEY_MKK_RT_PURPOSE)));
			notifSP.put(PARAM_KEY_SENDER_REFERENCE, orderRelParam.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE));
			notifSP.put(PARAM_KEY_ORDER_INDEX     , orderRelParam.getAsString(PARAM_KEY_ORDER_INDEX));
			notifSP.put(PARAM_KEY_MESSAGE_OID     , orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			notifSP.put(PARAM_KEY_SENDER_MEMBER   , orderRelParam.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER));
			notifSP.put(PARAM_KEY_MESAJ_ID        , messageNo);
			notifSP.put(PARAM_KEY_MESAJ_NO        , messageNo);
			notifSP.put(PARAM_KEY_EMIR_SIRA_NO    , orderNo);
			if(StringUtils.isNotEmpty(cancelExp))
				notifSP.put(PARAM_KEY_CANCEL_EXP  , cancelExp);
			
			if(StringUtils.isNotEmpty(correctExp))
				notifSP.put(PARAM_KEY_CORRECT_EXP , correctExp);
		
			makeCollateralNotification(notifSP);
		}
		catch (KSPException e1) {
			MkkLogger.log(MkkLevel.WARN, "executeInNewTxWithNotification >> Error occured while makeNotification", e1);
		}

		return String.format("Emir :%d, Hata Nedeni : %s%n", (index + 1), e.getLocalizedMessage() + "\n");
	}
	
	public static void executeOrderForWS(SP orderRelParam, String purpose, String relatedMsgId, String relatedOrderSeqNo, String msgFunctionOid, String cancelExp, String correctExp) throws KSPException {
		try {
			ServiceExecuter.execute(orderRelParam);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "executeOrderForWS: ", e );
			
			try {
				SP notifSP = new SP();
				notifSP.put(PARAM_KEY_ERROR_CODE      , KSPException.getErrorCodeForCause(e));
				notifSP.put(PARAM_KEY_ERROR_DETAILS   , e.getMessage());
				notifSP.put(PARAM_KEY_PURPOSE         , purpose);
				notifSP.put(PARAM_KEY_TYPE            , orderRelParam.getAsString(PARAM_KEY_MKK_RT_TYPE));
				notifSP.put(PARAM_KEY_SENDER_REFERENCE, orderRelParam.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE));
				notifSP.put(PARAM_KEY_ORDER_INDEX     , orderRelParam.getAsString(PARAM_KEY_ORDER_INDEX));
				notifSP.put(PARAM_KEY_MESSAGE_OID     , orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				notifSP.put(PARAM_KEY_MESSAGE_ID      , relatedMsgId);
				notifSP.put(PARAM_KEY_SENDER_MEMBER   , orderRelParam.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER));
				notifSP.put(PARAM_KEY_MESAJ_NO        , relatedMsgId);
				notifSP.put(PARAM_KEY_EMIR_SIRA_NO    , relatedOrderSeqNo);

				if(StringUtils.isNotEmpty(msgFunctionOid))
					notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				
				if(StringUtils.isNotEmpty(cancelExp))
					notifSP.put(PARAM_KEY_CANCEL_EXP, cancelExp);
				
				if(StringUtils.isNotEmpty(correctExp))
					notifSP.put(PARAM_KEY_CORRECT_EXP, correctExp);
			
				makeCollateralNotification(notifSP);
			}
			catch (KSPException e1) {
				MkkLogger.log(MkkLevel.INFO, e1);
			}
			
			ExceptionHandler.throwException(e);
		}
	}
	
	public static void validateTransfer2PortfolioForRT2030(CSBag inBag) throws CSException {
		
		if (inBag.get(PARAM_KEY_CUSTODIAN_MEMBER_CODE) == null || inBag.get(PARAM_KEY_CUSTODIAN_MEMBER_CODE).toString().trim().length() == 0)
			ExceptionHandler.throwCSException("Lütfen Saklama Üye Kodunu Giriniz!");
		
		if (inBag.get(PARAM_KEY_CUSTODIAN_ACCOUNT_NUMBER) == null || inBag.get(PARAM_KEY_CUSTODIAN_ACCOUNT_NUMBER).toString().trim().length() == 0)
			ExceptionHandler.throwCSException("Lütfen Saklama Hesap Nosunu Giriniz!");
		
		if (inBag.get(PARAM_KEY_CUSTODIAN_SUB_ACCOUNT_NUMBER) == null || inBag.get(PARAM_KEY_CUSTODIAN_SUB_ACCOUNT_NUMBER).toString().trim().length() == 0)
			ExceptionHandler.throwCSException("Lütfen Saklama Alt H. Nosunu Giriniz!");
		
		if (inBag.get(PARAM_KEY_MEMBER_CODE) == null || inBag.get(PARAM_KEY_MEMBER_CODE).toString().trim().length() == 0)
			ExceptionHandler.throwCSException("Lütfen Çeken Üye Kodunu Giriniz!");
		
		if (inBag.get(PARAM_KEY_RT_VEREN_HESAP) == null || inBag.get(PARAM_KEY_RT_VEREN_HESAP).toString().trim().length() == 0)
			ExceptionHandler.throwCSException("Lütfen Veren Hesap Nosunu Giriniz!");
	}

	public static void lockObjectWithNoWait(Object obj) throws KSPException {
		lockObject(obj, LockMode.UPGRADE_NOWAIT, 0);
	}
	
	public static void lockObject(Object obj) throws KSPException {
		lockObject(obj, LockMode.PESSIMISTIC_WRITE, LOCK_RETRY_COUNT);
	}
	
	public static void lockObject(Object obj, LockMode lockMode, int timeOut) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			LockRequest lockRequest = session.buildLockRequest(LockOptions.UPGRADE);
			lockRequest.setLockMode(lockMode);
			if(timeOut > 0)
				lockRequest.setTimeOut(timeOut);
			
			lockRequest.lock(obj);
			session.refresh(obj);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.M080_errorCode, "İşleminiz gerçekleştirilemedi, tekrar deneyiniz.");
		}
	}
	
	public static void validateIsinMic(String msgFunction, String isinMicOid, String userType) throws KSPException {
		validateIsinMic(msgFunction, isinMicOid, "", "", userType);
	}
	
	public static String validateIsinMic(String msgFunction, String mic, String isin, String userType) throws KSPException {
		return validateIsinMic(msgFunction, "", mic, isin, userType);
	}
	
	private static String validateIsinMic(String msgFunction, String isinMicOid, String mic, String isin, String userType) throws KSPException {
		try {
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			if(StringUtils.isNotEmpty(isinMicOid))
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			
			if(StringUtils.isNotEmpty(mic))
				tempSp.put(PARAM_KEY_MIC, mic);
			
			if(StringUtils.isNotEmpty(isin))
				tempSp.put(PARAM_KEY_ISIN, isin);
			
			tempSp.put(PARAM_KEY_USER_TYPE   , userType);
			tempSp.put(PARAM_KEY_MSG_TYPE    , KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
			return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_ISIN_MIC_OID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	public static void validateAddDefCodeByOid(String msgFunction, String addDefCodeOid, String mbrOid, String userType, String senderReceiver) throws KSPException {
		validateAddDefCode(msgFunction, addDefCodeOid, "", mbrOid, "", userType, senderReceiver);
	}
	
	public static String validateAddDefCode(String msgFunction, String addDefCode, String mbrId, String userType, String senderReceiver) throws KSPException {
		return validateAddDefCode(msgFunction, "", addDefCode, "", mbrId, userType, senderReceiver);
	}
	
	private static String validateAddDefCode(String msgFunction, String addDefCodeOid, String addDefCode, String mbrOid, String mbrId, String userType, String senderReceiver) throws KSPException {
		try {
			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put(PARAM_KEY_USER_TYPE      , userType);
			addDefCodeSP.put(PARAM_KEY_MSG_TYPE       , KSPConstants.REHIN_TEMINAT);
			addDefCodeSP.put(PARAM_KEY_MSG_FUNCTION   , msgFunction);
			addDefCodeSP.put(PARAM_KEY_SENDER_RECEIVER, senderReceiver);
			
			if(StringUtils.isNotEmpty(addDefCodeOid))
				addDefCodeSP.put(PARAM_KEY_ADD_DEF_OID, addDefCodeOid);
			
			if(StringUtils.isNotEmpty(addDefCode))
				addDefCodeSP.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
			
			if(StringUtils.isNotEmpty(mbrOid))
				addDefCodeSP.put(PARAM_KEY_MBR_OID, mbrOid);
			
			if(StringUtils.isNotEmpty(mbrId))
				addDefCodeSP.put(PARAM_KEY_MBR_ID, mbrId);
			
			return ServiceExecuter.execute(addDefCodeSP).getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE_OID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	public static void updateElusEntryRecord(PlEntry plEntry, String newInstOid, boolean isRealize) throws KSPException {
		updateElusEntryRecord(plEntry, null, plEntry.getIsinsMicOid(), newInstOid, isRealize);
	}

	public static void updateElusEntryRecord(PlSalesEntry plSalesEntry, String newInstOid, boolean isRealize) throws KSPException {
		updateElusEntryRecord(null, plSalesEntry, plSalesEntry.getIsinMicOid(), newInstOid, isRealize);
	}
	
	public static void updateElusEntryRecord(String contractNo, String newInstOid,  boolean isRealize) throws KSPException {
		try {
			String logPrefix =  String.format("updateElusEntryRecord : contractNo [ %s ] newInstOid [ %s ] >> ", contractNo, newInstOid);
					
			if (StringUtils.isBlank(contractNo)) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "contractNo is empty");
				return;
			}

			Instruction instruction = HibernateUtil.getSession().get(Instruction.class, newInstOid);
			if (instruction == null) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "instruction is null");
				return;
			}

			String addDefCodeOid  = instruction.getAddDefCodeOid();
			
			PlEntry plEntryRecord = findPLEntry(contractNo, instruction.getIsinsMicOid(), addDefCodeOid, CollateralConstants.RT_GIRIS);
			if (plEntryRecord == null) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "PLEntry is null");
				return;
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + plEntryRecord.getObjid() + " PLEntry record is using");

			String currentInstOid = plEntryRecord.getInstOid();
			if (StringUtils.isBlank(currentInstOid)) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + " instOid (plEntryRecord) is empty");
				return;
			}

			updateEntryWithNewInstOid(currentInstOid, newInstOid, isRealize);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void updateElusEntryRecord(PlEntry plEntry, PlSalesEntry plSalesEntry, String isinMicOid, String newInstOid, boolean isRealize) throws KSPException {
		// Update only ELUS Isin (MIC = ELUS)
		String micCode = getMicFromIsinMicOid(isinMicOid);
		if (!micCode.equals(KSPConstants.MICS_ELUS))
			return;

		String entryOid = "";
		List<PlEntry> plEntryList = null;

		if (plEntry != null) {
			entryOid = plEntry.getObjid();
			plEntryList = findPLEntry(plEntry, true);
		}
		else if (plSalesEntry != null) {
			entryOid = plSalesEntry.getObjid();
			plEntryList = findPLEntry(plSalesEntry, true);
		}

		String logPrefix = String.format("updateElusEntryRecord : oid [ %s ] ", entryOid);

		if (plEntryList == null || plEntryList.isEmpty())
			MkkLogger.log(MkkLevel.INFO, logPrefix + "couldn't find any PlEntry record");
		else {
			// Transformed to process multiple record
			for (PlEntry tempPlEntry : plEntryList) {
				MkkLogger.log(MkkLevel.INFO, String.format("%s enter plEntryOid [ %s ] has been found", logPrefix, tempPlEntry.getObjid()));

				String currentInstOid = tempPlEntry.getInstOid();
				if (StringUtils.isBlank(currentInstOid))
					MkkLogger.log(MkkLevel.INFO, logPrefix + " instOid (enterPlEntry) is empty");
				else
					updateEntryWithNewInstOid(currentInstOid, newInstOid, isRealize);
			}
		}
	}
	
	private static void updateEntryWithNewInstOid(String currentInstOid, String newInstOid, boolean isRealize) throws KSPException {
		// For MKS
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
		serviceSP.put(PARAM_KEY_INST_OID    , currentInstOid);
		serviceSP.put(PARAM_KEY_NEW_INST_OID, newInstOid);
		if (isRealize)
			serviceSP.put(PARAM_KEY_TYPE, INST_CODE_TYPE_REALIZE);

		ServiceExecuter.execute(serviceSP);
	}
	
	/**
	 * Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken metot.
	 * 
	 * @param msgOid Mesaj objid bilgisi.
	 * @param msgSeqNo Mesaj sıra numarası bilgisi.
	 * @return findInstructionOutSP İlgili bilgilere uygun talimat bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.instruction.internal.InstructionUtil#findInstructionByMsgOid(SP) Gönderilen mesaj objid ve emir sıra numarasına göre sistemde yer alan ilgili talimatı çeken
	 *      metot(servis ismi : MKK_INST_FIND_INSTRUCTION_BY_MSGOID)
	 */
	private static final SP findInstByMsgOid(String msgOid, String msgSeqNo) throws KSPException {
		SP findInstructionSP = new SP();
		findInstructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
		findInstructionSP.put(CollateralConstants.LBL_MKK_INST_MSG_OID, msgOid);
		findInstructionSP.put(CollateralConstants.LBL_MKK_INST_SEQ_NO, msgSeqNo);
		return ServiceExecuter.execute(findInstructionSP);
	}

	private static final SP cancelInstruction(String instCancelOid, String cancelType, String msgOid) throws KSPException {
		SP cancelInstructionSP = new SP();
		cancelInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
		cancelInstructionSP.put(CollateralConstants.LBL_MKK_INST_CANCEL_OID, instCancelOid);
		cancelInstructionSP.put(CollateralConstants.LBL_MKK_INST_CANCEL_TYPE, cancelType);
		cancelInstructionSP.put(CollateralConstants.LBL_MKK_INST_MSG_ID_OID, msgOid);
		return ServiceExecuter.execute(cancelInstructionSP);
	}

	private static int updatePlBalanceExitFlag(List<String> plBalanceOidList, boolean isPlExitFlagY) throws KSPException {
		int updateResult = 0;
		try {
			Session session = HibernateUtil.getSession();
			
			String updateStmt = "";
			if(isPlExitFlagY)
				updateStmt = "update PlBalance set plExitFlag = 'Y' where objid in (:objidList)";
			else
				updateStmt = "update PlBalance set plExitFlag = null where objid in (:objidList)";
			
			Query<?> query = session.createQuery(updateStmt);
			query.setParameterList(QUERY_PARAM_OBJID_LIST, plBalanceOidList);
			
			updateResult = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "updatePlBalanceExitFlag >> " + updateResult + " PlBalance records updated");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return updateResult;
	}
	
	private static int cancelDorAccPlBalances(List<String> plBalanceOidList, String cancelMsgIdOid) throws KSPException {
		int updateResult = 0;
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("update DorAccPlBalance set opStat = :newOpStat, cancelMsgOid = :msgIdOid where plBalanceOid in (:objidList) and opStat = :opStat");
			query.setParameter(QUERY_PARAM_NEW_OP_STAT    , CollateralConstants.PL_DOR_ACC_IP);
			query.setParameter(QUERY_PARAM_OP_STAT        , KSPConstants.OP_STAT_GIRIS);
			query.setParameter(QUERY_PARAM_MSG_ID_OID     , cancelMsgIdOid);
			query.setParameterList(QUERY_PARAM_OBJID_LIST , plBalanceOidList);
			
			updateResult = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "cancelDorAccPlBalances >> " + updateResult + " DorAccPlBalance records updated");
		}
		catch (Exception e) {                                                             
			ExceptionHandler.throwException(e);                                           
		}
		
		return updateResult;
	}
	
	/**
	 * Kodu verilen althesabın oid'sini getirir.
	 * 
	 * @param subAccCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountOid(String subAccCode) throws KSPException {
		SP subAccSP = new SP();
		subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccSP.put(QUERY_PARAM_SUB_ACC_CODE, subAccCode);
		SP spOut = ServiceExecuter.execute(subAccSP);
		if (spOut.existsKey(QUERY_PARAM_SUB_ACC_OID))
			return spOut.getAsString(QUERY_PARAM_SUB_ACC_OID);
		
		return null;
	}
	
	private static SP getAccountSP(String accIdOid) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		tempSp.put(PARAM_KEY_OID, accIdOid);
		return ServiceExecuter.execute(tempSp);
	}
	
	@SuppressWarnings("unchecked")
	private static DistressList recursiveFindNullRelatedDistList(DistressList distList, DistressList newListBefore, PlList pl) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<DistressList> query = session.createQuery("select dl from DistressList dl where dl.objid =:distListOid ");
			query.setParameter(QUERY_PARAM_DIST_LIST_OID, distList.getRelatedDlOid());
			List<DistressList> list = query.list();
			
			DistressList dl;
			if (!list.isEmpty())
				dl = list.get(0);
			else
				throw new IllegalArgumentException("DIST_LISTS has no item for this objid: " + distList.getRelatedDlOid());
		
			DistressList newDistList = new DistressList();
			newDistList.setFromCsdAccIdOid(dl.getFromCsdAccIdOid());
			newDistList.setFromMbrIdOid(dl.getFromMbrIdOid());
			newDistList.setFromSubAccIdOid(HACZ);
			newDistList.setInvRegNoOid(dl.getInvRegNoOid());
			newDistList.setReferenceNo(dl.getReferenceNo());
			newDistList.setPlListOid("");
			session.save(newDistList);
			newListBefore.setRelatedDlOid(newDistList.getObjid());
			session.update(newListBefore);
			session.flush();
			
			if (StringUtils.isEmpty(dl.getRelatedDlOid())) {
				newDistList.setFromCsdAccIdOid(pl.getAccountBySdrAccIdOid());
				newDistList.setFromMbrIdOid(pl.getMemberBySdrMbrIdOid());
				newDistList.setFromSubAccIdOid(pl.getSdrSubaccNoOid());
				session.update(newDistList);
				session.flush();
				return newDistList;
			}
			else
				recursiveFindNullRelatedDistList(dl, newDistList, pl);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	private static void createCSVLogForCSV(String msgOid, String msgSeqNo, String csvRow, String errorCode) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, false);
	}
	
	@SuppressWarnings("unchecked")
	private static List<PlTransaction> getPlTransactions(String plBalanceOid, String opStat, String plType, String flag) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pt from PlTransaction pt ");
			queryBuilder.append(" where pt.plBalanceOid = :plBalanceOid ");
			queryBuilder.append("   and pt.opStat = :opStat   ");
			queryBuilder.append("   and pt.plType = :plType   ");
			queryBuilder.append("   and pt.altArtFlag = :flag ");
			
			Query<PlTransaction> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_PL_BALANCE_OID, plBalanceOid);
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(QUERY_PARAM_PL_TYPE, plType);
			query.setParameter(QUERY_PARAM_FLAG   , flag);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	private static List<PlTransaction> getPlTransactions(String accountOid, boolean isReceiverAccount) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pt from PlList plList, PlBalance plBalance, PlTransaction pt ");
			queryBuilder.append(" where plBalance.objid = pt.plBalanceOid ");
			queryBuilder.append("   and plBalance.plOid = plList.objid ");
			queryBuilder.append("   and plBalance.plBalance > 0 ");
			queryBuilder.append("   and pt.opStat ='KO' ");
			if(isReceiverAccount)
				queryBuilder.append(" and pt.rcvAccIdOid =:accountOid ");
			else
				queryBuilder.append(" and pt.sdrAccIdOid =:accountOid ");
				
			Query<PlTransaction> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ACCOUNT_OID, accountOid);
			return query.list(); 
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	private static boolean isPlListExists(String accountOid, boolean isReceiverAccount) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plList from PlList plList, PlBalance plBalance");
			queryBuilder.append(" where plBalance.plOid = plList.objid");
			queryBuilder.append("   and plBalance.plBalance > 0");
			if(isReceiverAccount)
				queryBuilder.append(" and plList.accountByRcvAccIdOid =:accountOid ");
			else
				queryBuilder.append(" and plList.accountBySdrAccIdOid =:accountOid ");
				
			Query<PlList> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ACCOUNT_OID, accountOid);
			return !query.list().isEmpty(); 
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	public static void validateAccount(String userType, String purpose, String sendOrReceive, String accOid) throws KSPException {
		SP spin = new SP();
		spin.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		spin.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, purpose);
		spin.put(KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE, sendOrReceive);
		spin.put(KSPParameterConstants.PARAM_KEY_ACC_OID, accOid);
		ServiceExecuter.execute(spin);	
	}
	
	public static String validateAccount(String userType, String purpose, String sendOrReceive, String mbrId, String accNo) throws KSPException {
		SP spin = new SP();
		spin.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		spin.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, purpose);
		spin.put(KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE, sendOrReceive);
		spin.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, mbrId);
		spin.put(KSPParameterConstants.PARAM_KEY_ACC_NO, accNo);
		
		return ServiceExecuter.execute(spin).getAsStringNotFound(PARAM_KEY_ACC_OID);	
	}
	
	public static void validateMemberByOid(String userType, String purpose, String sendOrReceive, String mbrOid) throws KSPException {
		validateMember(userType, purpose, sendOrReceive, mbrOid, "");
	}
	
	public static String validateMember(String userType, String purpose, String sendOrReceive, String mbrId) throws KSPException {
		return validateMember(userType, purpose, sendOrReceive, "", mbrId);
	}
	
	private static String validateMember(String userType, String purpose, String sendOrReceive, String mbrOid, String mbrId) throws KSPException {
		SP spin = new SP();
		spin.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		spin.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, purpose);
		spin.put(KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE, sendOrReceive);
		spin.put(KSPParameterConstants.PARAM_KEY_MBR_OID, mbrOid);
		spin.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, mbrId);
		
		return ServiceExecuter.execute(spin).getAsString(KSPParameterConstants.PARAM_KEY_MBR_OID);	
	}
	
	public static SP askForPrivilage(String sender, String senderMember, String purpose) throws KSPException {
		SP spin = new SP();
		spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spin.put(KSPParameterConstants.PARAM_KEY_USER_CODE, sender);
		spin.put(KSPParameterConstants.PARAM_KEY_MBR_ID, senderMember);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
		spin.put(KSPParameterConstants.PARAM_KEY_MSG_PURPOSE, purpose);
		
		return ServiceExecuter.execute(spin);
	}
	
	public static void checkHasPrivilage(String senderUserCode, String senderMember, String purpose) throws KSPException {
		if (CollateralUtil.askForPrivilage(senderUserCode, senderMember, purpose).isEmpty())
			throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
	}

	public static void updatePlSalesTransactionOpStat(List<String> objidList, String opStat) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update PlSalesTransaction pst set pst.opStat = :opStat where pst.objid in (:objidList)");

		updateQuery.setParameter(QUERY_PARAM_OP_STAT, opStat);
		updateQuery.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updatePlSalesTransactionOpStat [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}

	public static String getSecClassCodeOfIsin(String isinCode) throws KSPException {
		SP isinSecClassSP = new SP();
		isinSecClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		isinSecClassSP.put(PARAM_KEY_ISIN, isinCode);
		
		return ServiceExecuter.execute(isinSecClassSP).getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE);
	}
	
	public static String getUserType(String userCode) throws KSPException {
		SP userSP = new SP();
		userSP.put(PARAM_KEY_USER_CODE, userCode);
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		
		return ServiceExecuter.execute(userSP).getAsString(PARAM_KEY_USER_TYPE);
	}
	
	public static String getMemberOid(String mbrId) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		tempSp.put(PARAM_KEY_MEMBER_ID, mbrId);
		
		return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_MBR_OID);
	}
	
	public static void isSubAccAuthDefined(String msgFuncOid, String senderSubAccOid, String recieverSubAccOid, String fromMemberCode, String toMemberCode) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCOUNT_IS_SUB_ACC_AUTH_DEFINED);
		tempSp.put(PARAM_KEY_MSG_FUNC_OID    , msgFuncOid);
		tempSp.put(PARAM_KEY_SEND_SUB_ACC_OID, senderSubAccOid);
		tempSp.put(PARAM_KEY_RCV_SUB_ACC_OID , recieverSubAccOid);
		if (fromMemberCode.equals(toMemberCode))
			tempSp.put(PARAM_KEY_IN_OUT_FLAG, "I");
		else
			tempSp.put(PARAM_KEY_IN_OUT_FLAG, "O");
		
		ServiceExecuter.execute(tempSp);
	}
	
	public static void checkAmountHasKurush(String isinCode, String amount) throws KSPException {
		String secClasses      = CacheUtil.getGeneralParamByKeyCode("KT131_SEC_CLASS_CODE", "").getKeyValue();
		String[] secClassCodes = secClasses.trim().split(",");
		String secClassCode    = CollateralUtil.getSecClassCodeOfIsin(isinCode);
		
		for (int s = 0; s < secClassCodes.length; s++) {
			if (StringUtils.equals(secClassCode, secClassCodes[s]) && isAmountHasKurush(amount))
				throw new KSPException(KT131_errorCode, "Rehin Teminat girilecek adet küsuratlı olamaz");
		}
	}
	
	public static String getMessageOid(String messageId) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		tempSp.put(PARAM_KEY_MESSAGE_ID, messageId);
		
		return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_MESSAGE_OID);
	}
	
	public static String getMsgFunctionOid(String msgFunction) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		tempSp.put(PARAM_KEY_MSG_FUNC_CODE, msgFunction);
		tempSp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.REHIN_TEMINAT);

		return ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);
	}
	
	public static String getAddDefCodeOid(String addDefCode) throws KSPException {
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE, addDefCode);
		
		return ServiceExecuter.execute(tempSp).getAsStringNotFound(PARAM_KEY_ADD_DEF_OID);
	}
	
	public static void makeCommonValidationsForExitApprove(PlEntry plEntry, String senderUser, String senderMember, String purpose) throws KSPException {
		String fromMemberOid  = plEntry.getMemberBySdrMbrIdOid();
		String toMemberOid    = plEntry.getMemberByRcvMbrIdOid();
		String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
		String toAccountOid   = plEntry.getAccountByRcvAccIdOid();
		String isinMicOid     = plEntry.getIsinsMicOid();
		String secAddDefOid   = plEntry.getSecAdditionalDefOid();
		
		String userType = getUserType(senderUser);
		
		// Valör Date is equal or after then today
		String valorDate = plEntry.getValorDate();
		if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
			throw new KSPException(T094_errorCode, "Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır");

		// Saklamacı Üye Kontrolü
		CollateralUtil.validateMemberByOid(userType, purpose, KSPConstants.RECEIVER, toMemberOid);

		// Gönderen Üye Kontrolü
		CollateralUtil.validateMemberByOid(userType, purpose, KSPConstants.SENDER, fromMemberOid);
		
		// Gönderen Hesap Kontrolü
		CollateralUtil.validateAccount(userType, purpose, KSPConstants.RECEIVER, fromAccountOid);

		// Saklama Hesap Kontrolü
		CollateralUtil.validateAccount(userType, purpose, KSPConstants.SENDER, toAccountOid);

		// ISIN-MIC Kontrolu
		CollateralUtil.validateIsinMic(purpose, isinMicOid, userType);

		// Ek Tanm Kontrolu
		SP tempSp = new SP();
		tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		tempSp.put(PARAM_KEY_ADD_DEF_OID    , secAddDefOid);
		tempSp.put(PARAM_KEY_USER_TYPE      , userType);
		tempSp.put(PARAM_KEY_MSG_TYPE       , KSPConstants.REHIN_TEMINAT);
		tempSp.put(PARAM_KEY_MSG_FUNCTION   , purpose);
		tempSp.put(PARAM_KEY_SENDER_RECEIVER, RECEIVER);
		tempSp.put(PARAM_KEY_MBR_ID         , senderMember);
		ServiceExecuter.execute(tempSp);
	}
	
}