/*
 * Created on 16.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.bistech.orm.BistechMsgDetails;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ElusInstCodeRelationModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.dvp.SV128;
import tr.com.mkk.ksp.dvp.orm.DVPChainedContract;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.dvp.orm.FailedDVPContracts;
import tr.com.mkk.ksp.instruction.orm.ElusInstCodeRelation;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.Transaction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;

/**
 * 
 * @author osenkal
 *
 */
@Component(name = MksComponent.DVP)
public final class DVPUtil {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void returnDVPContractListByCurrCodeOid_validate(SP spIn) throws KSPException {

	}

	@MksService(serviceName = MksServiceEnum.SV_RETURN_DVPC_BY_CURRCODE, validatorMethod = "returnDVPContractListByCurrCodeOid_validate")
	public SP returnDVPContractListByCurrCodeOid(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		try {

			String sqlStr = "select dvpc " +
					"from DVPContract as dvpc, Currency curr " +
					"where dvpc.currCodeOid=curr.objid " +
					"and curr.currencyCode=:currCode";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("currCode", spIn.getAsString("CURR_CODE"));

			Iterator<?> it = query.iterate();
			int row = 0;
			while (it.hasNext()) {
				DVPContract dvpc = (DVPContract) it.next();
				spOut.put("CORE_DATA", row, "CURR_CODE_OID", dvpc.getCurrCodeOid());
				row++;
			}
			HibernateUtil.closeIterator(it);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SV_IS_ACCOUNT_IN_DVP_CONTRACT <br>
	 * <b>Amac: </b>Şartlı virman listesinde verilmiş olan hesabın hem gönderen hem de alacaklı hesap olarak yer alıp almadığını kontrol eder. <br>
	 * <b>Input: </b> CSD_ACC_ID_OID hesap objidsi <br>
	 * <b>Output:</b> EXISTS sonuç (<code>true</code> ya da <code>false</code>)
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV_IS_ACCOUNT_IN_DVP_CONTRACT)
	public SP isAccountInDvpContract(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String accountOid = inSp.getAsString("CSD_ACC_ID_OID");

			query = session.createQuery("select dvp.objid from DVPContract dvp " +
					"where dvp.sdrAccIdOid =:accountOid or dvp.rcvAccIdOid =:accountOid ");

			query.setParameter("accountOid", accountOid);

			List<?> list = query.list();
			if (!list.isEmpty())
				outSp.put("EXISTS", true);
			else
				outSp.put("EXISTS", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}

	/**
	 * 
	 * @param subAccOid
	 * @throws KSPException
	 */
	public static SP getSubAccountBalances(String subAccOid) throws KSPException {
		return getSubAccountBalances(subAccOid, MKKDateTimeUtil.addDays(-1).toString());
	}

	/**
	 * 
	 * @param subAccOid
	 * @throws KSPException
	 */
	public static SP getSubAccountBalances(String subAccOid, String validFrom) throws KSPException {
		SP spIn = new SP();
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.setServiceName(MksServiceEnum.BALANCE_GET_SUBACCOUNT_BALANCES);
		spIn.put("VALID_FROM", validFrom);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Bildirim sistemine kayıt atan servisi çağırır.
	 * 
	 * @param errorCode
	 * @param spIn
	 * @throws KSPException
	 */
	public static void makeNotificationNewTx(String errorCode, SP spIn) throws KSPException {
		spIn.put("ERROR_CODE", errorCode);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.executeInNewTx(spIn);
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_FUNC servisini çağırır.
	 * 
	 * @param msgFuncOid
	 * @return
	 * @throws KSPException
	 */
	private static final String getDefinedMsgFuncCode(String msgFuncOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_OID", msgFuncOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_FUNC_CODE"))
			return spOut.getAsString("MSG_FUNC_CODE");
		return null;
	}

	/**
	 * Bildirim sistemine kayıt atan servisi çağırır.
	 * 
	 * @param errorCode
	 * @param spIn
	 * @throws KSPException
	 */
	public static void makeNotification(String errorCode, SP spIn) throws KSPException {
		String notes = "";
		try {
			String purpose = "";
			if (spIn.existsKey("PURPOSE")) {
				purpose = spIn.getAsString("PURPOSE");
			}
			else if (spIn.existsKey("MSG_FUNCTION_OID")) {
				purpose = getDefinedMsgFuncCode(spIn.getAsString("MSG_FUNCTION_OID"));
			}

			notes = KSPConstants.SARTLI_VIRMAN + " " + purpose + " işlemi başarılı olarak gerçekleştirildi";

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeNotification >> error but ignored: " + e.getMessage());
		}

		spIn.put("NOTES", notes);

		spIn.put("ERROR_CODE", errorCode);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * @param instOid
	 * @param amount
	 * @throws KSPException
	 */
	public static void createTransaction(String instOid, BigDecimal amount) throws KSPException {
		SP spIn = new SP();
		spIn.put("INST_OID", instOid);
		spIn.put("AMOUNT", amount);
		spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_TRANSACTION);
		ServiceExecuter.execute(spIn);
	}


	/**
	 * 
	 * MKK_INST_CREATE_INSTRUCTION servisini çağırır.
	 * 
	 * @param talimatId
	 * @param seqNo
	 * @param insCodeOid
	 * @param secAddDefOid
	 * @param amount
	 * @param startDate
	 * @param startTime
	 * @param fromMbrOid
	 * @param toMbrOid
	 * @param fromAccOid
	 * @param toAccOid
	 * @param isinMicOid
	 * @param fromSubAccOid
	 * @param toSubAccOid
	 * @param msgSeqNo
	 * @param msgOid
	 * @return
	 * @throws KSPException
	 */
	public static String createInstruction(String talimatId, int seqNo, String insCodeOid, BigDecimal amount,
			String startDate, String startTime, String endDate, String fromMbrOid,
			String toMbrOid, String fromAccOid, String toAccOid,
			String fromSubAccOid, String toSubAccOid,
			String isinMicOid, String secAddDefOid,
			String msgOid, String msgSeqNo, String status, String pieced) throws KSPException {
		String instOid = null;

		try {
			String priority = "50";

			if (insCodeOid.equals(DVPUtil.findInstructionCodeOid(KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU)))
				priority = "40";

			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime systime = new MKKDateTime(false);

			SP spIns = new SP();
			spIns.clear();
			spIns.put("MKK_INST_ID", talimatId);
			spIns.put("MKK_INST_SEQ_NO", seqNo);
			spIns.put("MKK_INST_CODE_OID", insCodeOid);

			spIns.put("MKK_INST_DATE", today.toString());
			spIns.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
			spIns.put("MKK_INST_STATUS", status);
			spIns.put("MKK_INST_TIME", systime.toString());
			spIns.put("MKK_INST_AMOUNT", amount);
			spIns.put("MKK_INST_REMAINDER", amount);
			spIns.put("MKK_INST_START_DATE", startDate);
			spIns.put("MKK_INST_START_TIME", startTime);
			spIns.put("MKK_INST_END_DATE", endDate);
			spIns.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			spIns.put("MKK_INST_PIECED", pieced);
			spIns.put("MKK_INST_PRIORITY", priority);
			spIns.put("MKK_INST_FROM_MEMBER_OID", fromMbrOid);
			spIns.put("MKK_INST_TO_MEMBER_OID", toMbrOid);
			spIns.put("MKK_INST_FROM_ACC_OID", fromAccOid);
			spIns.put("MKK_INST_TO_ACC_OID", toAccOid);
			spIns.put("MKK_INST_ISINMIC_OID", isinMicOid);
			spIns.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
			spIns.put("MKK_INST_TO_SUB_OID", toSubAccOid);
			spIns.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
			spIns.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
			spIns.put("MKK_INST_MSG_ID_OID", msgOid);


			spIns.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			instOid = ServiceExecuter.execute(spIns).getAsString("MKK_INST_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return instOid;
	}
	
	public static String createInstructionWithDGS(DVPContract dvpc, String instCode, String fromSubAcc, String toSubAcc, String instDate, String startDateStr, String sysTimeStr, String status,
			  String pieced, String msgIdOid, String msgSeqNo, BigDecimal amount, List<String> relatedInstOidList) throws KSPException {
		
		Instruction instruction = new Instruction();
		instruction.setMemberByFromMbrIdOid(dvpc.getSdrMbrIdOid());
		instruction.setMemberByToMbrIdOid(dvpc.getSdrMbrIdOid());
		instruction.setAccountByFromCsdAccIdOid(dvpc.getSdrAccIdOid());
		instruction.setAccountByToCsdAccIdOid(dvpc.getSdrAccIdOid());
		instruction.setSubAccountByFromSubAccCodeOid(DVPUtil.getSubAccountFromCode(fromSubAcc));
		instruction.setSubAccountByToSubAccCodeOid(DVPUtil.getSubAccountFromCode(toSubAcc));
		instruction.setIsinsMicOid(dvpc.getIsinMicOid());
		instruction.setAddDefCodeOid(dvpc.getAddDefCodeOid());
		
		return createInstructionWithDGS(instruction, instCode, instDate, startDateStr, sysTimeStr, status, pieced, msgIdOid, msgSeqNo, amount, relatedInstOidList);
	}
	
	public static String createInstructionWithDGS(Instruction inst, String instCode, String instDate, String startDateStr, String sysTimeStr, String status,
												  String pieced, String msgIdOid, String msgSeqNo, BigDecimal amount, List<String> relatedInstOidList) throws KSPException {
		
		String instructionOid = "";
		
		try {
			String talimatId   = DVPUtil.getTalimatID();
			String instCodeOid = DVPUtil.findInstructionCodeOid(instCode);
			
			SP instructionSP = new SP();
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instructionSP.put(PARAM_KEY_MKK_INST_ID					, talimatId);
			instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO				, 1);
			instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID			, instCodeOid);
			instructionSP.put(PARAM_KEY_MKK_INST_DATE				, instDate);
			instructionSP.put(PARAM_KEY_MKK_INST_STATUS				, status);
			instructionSP.put(PARAM_KEY_MKK_INST_TIME				, sysTimeStr);
			instructionSP.put(PARAM_KEY_MKK_INST_START_DATE			, startDateStr);
			instructionSP.put(PARAM_KEY_MKK_INST_START_TIME			, sysTimeStr);
			instructionSP.put(PARAM_KEY_MKK_INST_END_DATE			, startDateStr);
			instructionSP.put(PARAM_KEY_MKK_INST_END_TIME			, KSPConstants.DEFAULT_INST_END_TIME);
			instructionSP.put(PARAM_KEY_MKK_INST_PIECED				, pieced);
			instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY			, KSPConstants.TALIMAT_ONCELIK_BES);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID	, inst.getMemberByFromMbrIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID		, inst.getMemberByToMbrIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID		, inst.getAccountByFromCsdAccIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID			, inst.getAccountByToCsdAccIdOid());
			instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID		, inst.getIsinsMicOid());
			instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID	, inst.getAddDefCodeOid());
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID		, inst.getSubAccountByFromSubAccCodeOid());
			instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID			, inst.getSubAccountByToSubAccCodeOid());
			instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY		, BigDecimal.ZERO);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO			, msgSeqNo);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID			, msgIdOid);
			instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT	  			, amount);
			instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER			, amount);
			instructionSP.put(PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG, true);

			instructionOid = ServiceExecuter.execute(instructionSP).getAsString(PARAM_KEY_MKK_INST_OID);
			
			String secClassCode = DVPUtil.getSecClassCodeByIsinMicOid(inst.getIsinsMicOid()).getAsString(PARAM_KEY_SEC_CLASS_CODE);
			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS)) {
				instructionSP.put(PARAM_KEY_MKK_INST_OID, instructionOid);
				ElusInstCodeRelation instCodeRelation = new ElusInstCodeRelationModel().findByInstCodeOid(instCodeOid);
				DVPUtil.addElusIsinBalanceByInstruction(instructionSP, relatedInstOidList, instCodeRelation.getInstCodeType());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return instructionOid;
	}

	public static String createInstruction(String talimatId, int seqNo, String insCodeOid, BigDecimal amount, BigDecimal remainder,
			String startDate, String startTime, String endDate, String fromMbrOid,
			String toMbrOid, String fromAccOid, String toAccOid,
			String fromSubAccOid, String toSubAccOid,
			String isinMicOid, String secAddDefOid,
			String msgOid, String msgSeqNo, String status, String pieced) throws KSPException {
		String instOid = null;

		try {
			String priority = "50";

			if (insCodeOid.equals(DVPUtil.findInstructionCodeOid(KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU)))
				priority = "40";

			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime systime = new MKKDateTime(false);

			SP spIns = new SP();
			spIns.clear();
			spIns.put("MKK_INST_ID", talimatId);
			spIns.put("MKK_INST_SEQ_NO", seqNo);
			spIns.put("MKK_INST_CODE_OID", insCodeOid);

			spIns.put("MKK_INST_DATE", today.toString());
			spIns.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
			spIns.put("MKK_INST_STATUS", status);
			spIns.put("MKK_INST_TIME", systime.toString());
			spIns.put("MKK_INST_AMOUNT", amount);
			spIns.put("MKK_INST_REMAINDER", remainder);
			spIns.put("MKK_INST_START_DATE", startDate);
			spIns.put("MKK_INST_START_TIME", startTime);
			spIns.put("MKK_INST_END_DATE", endDate);
			spIns.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			spIns.put("MKK_INST_PIECED", pieced);
			spIns.put("MKK_INST_PRIORITY", priority);
			spIns.put("MKK_INST_FROM_MEMBER_OID", fromMbrOid);
			spIns.put("MKK_INST_TO_MEMBER_OID", toMbrOid);
			spIns.put("MKK_INST_FROM_ACC_OID", fromAccOid);
			spIns.put("MKK_INST_TO_ACC_OID", toAccOid);
			spIns.put("MKK_INST_ISINMIC_OID", isinMicOid);
			spIns.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
			spIns.put("MKK_INST_TO_SUB_OID", toSubAccOid);
			spIns.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
			spIns.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
			spIns.put("MKK_INST_MSG_ID_OID", msgOid);

			// if (!endDate.equals(""))
			// spIns.put("MKK_INST_END_DATE",endDate);

			// if (!endTime.equals(""))
			// spIns.put("MKK_INST_END_TIME",endTime);

			spIns.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			instOid = ServiceExecuter.execute(spIns).getAsString("MKK_INST_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return instOid;
	}

	public static Transaction createTransaction(String instOid, BigDecimal transferAmount, String today, String now) throws Exception {
		Transaction transaction = new Transaction();

		try {

			Session session = HibernateUtil.getSession();
			Instruction instruction = session.get(Instruction.class, instOid);
			// Talimat Hareket Dosyasına Kayıt Atılır
			transaction.setTransactionId(new BigDecimal(HibernateUtil.sequenceGenerator("SEQ_TRANSACTION_ID")));
			transaction.setTransactionDate(today);
			transaction.setTransactionTime(now);
			transaction.setProcessDate(instruction.getInstDate());
			transaction.setVlTime(instruction.getVlStartTime());
			transaction.setAmount(transferAmount);
			transaction.setInstAmount(instruction.getAmount());
			transaction.setAccountByCdsAccIdOid(instruction.getAccountByFromCsdAccIdOid());
			transaction.setAccountByToCsdAccOid(instruction.getAccountByToCsdAccIdOid());
			transaction.setAddDefCodeOid(instruction.getAddDefCodeOid());
			transaction.setInstCodeOid(instruction.getInstCodeOid());
			transaction.setIsinsMicOid(instruction.getIsinsMicOid());
			transaction.setMemberByFromMbrIdOid(instruction.getMemberByFromMbrIdOid());
			transaction.setMemberByToMbrIdOid(instruction.getMemberByToMbrIdOid());
			transaction.setSubAccountByFromSubAccCodeOid(instruction.getSubAccountByFromSubAccCodeOid());
			transaction.setSubAccountByToSubAccCodeOid(instruction.getSubAccountByToSubAccCodeOid());
			transaction.setMsgIdOid(instruction.getMsgIdOid());
			transaction.setMsgSeqNo(instruction.getMsgSeqNo());
			transaction.setInstruction(instruction);
			transaction.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(transaction);
			session.flush();

			HibernateUtil.evict(transaction);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return transaction;
	}

	/**
	 * 
	 * SV22'de hata alınan mesaj bilgileri tekrar denenmek üzere FAILED_DVP_CONTRACTS tablosuna atar.
	 * 
	 * @param spIn
	 * @throws KSPException
	 */
	public static void insertFailedDVPContracts(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			FailedDVPContracts fdvpc = new FailedDVPContracts();

			fdvpc.setStartDate(new MKKDateTime(true).toDateString());
			fdvpc.setEndDate(new MKKDateTime(true).toDateString());
			fdvpc.setDvpContractSp(HibernateUtil.stringToClob(new String(spIn.expose())));
			fdvpc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(fdvpc);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 *
	 * SECURITIES_VALIDATE_SEC_ADDEF servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param addDefCode Ek Tanım Kodu
	 * @return
	 * @throws KSPException
	 */
	public static String validateAddDefCode(String userType, String msgType, String msgFunction, String addDefCode, String senderReceiver,
			String mbrOid) throws KSPException {
		SP tmpSP = new SP();

		// Ektanım kontrolleri
		tmpSP.put("ADD_DEF_CODE", addDefCode);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		tmpSP.put("SENDER_RECEIVER", senderReceiver);
		tmpSP.put("MBR_OID", mbrOid);

		return ServiceExecuter.execute(tmpSP).getAsString("ADD_DEF_CODE_OID");

	}

	/**
	 *
	 * SECURITIES_VALIDATE_SEC_ADDEF servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param addDefOid Ek Tanım OBJID'si
	 * @return
	 * @throws KSPException
	 */
	public static String validateAddDefOid(String userType, String msgType, String msgFunction, String addDefOid, String senderReceiver,
			String mbrOid) throws KSPException {
		SP tmpSP = new SP();

		// Ektanım kontrolleri
		tmpSP.put("ADD_DEF_OID", addDefOid);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.put("SENDER_RECEIVER", senderReceiver);
		tmpSP.put("MBR_OID", mbrOid);
		tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);

		return ServiceExecuter.execute(tmpSP).getAsString("ADD_DEF_CODE_OID");

	}

	/**
	 * ACCESS_CONTROL_GET_DEFINED_USER servisini çağırır.
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	public static String getUserType(String userCode) throws KSPException {
		SP tmpSP = new SP();

		tmpSP.put("USER_CODE", userCode);
		tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

		return ServiceExecuter.execute(tmpSP).getAsString("USER_TYPE");
	}

	/**
	 *
	 * ACCOUNT_VALIDATE_ACCOUNT servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param memberID
	 * @param accNo
	 * @param sendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateAccount(String userType, String msgType, String msgFunction, String memberID, String accNo, String sendReceive)
			throws KSPException {
		SP tmpSP = new SP();

		// Ektanım kontrolleri
		tmpSP.put("MEMBER_ID", memberID);
		tmpSP.put("ACC_NO", accNo);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("SEND_OR_RECEIVE", sendReceive);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(tmpSP).getAsString("ACC_OID");
	}

	/**
	 *
	 * ACCOUNT_VALIDATE_ACCOUNT servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param accOid
	 * @param sendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateAccountByAccOid(String userType, String msgType, String msgFunction, String accOid, String sendReceive)
			throws KSPException {
		SP tmpSP = new SP();

		tmpSP.put("ACC_OID", accOid);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("SEND_OR_RECEIVE", sendReceive);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(tmpSP).getAsString("ACC_OID");

	}

	/**
	 *
	 * SERVICE_ACCOUNT_VALIDATE_MEMBER servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param accOid
	 * @param sendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateMember(String mbrOid, String senderType, String msgType, String msgFunction, String sendOrReceive)
			throws KSPException {
		SP spMbr = new SP();
		spMbr.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);// Üye
																	// geçerlilik
																	// kontrolü
																	// yapılır
		spMbr.put("MBR_OID", mbrOid);
		spMbr.put("USER_TYPE", senderType);
		spMbr.put("MSG_TYPE", msgType);
		spMbr.put("MSG_FUNCTION", msgFunction);
		spMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

		return ServiceExecuter.execute(spMbr).getAsString("MBR_ID");
	}

	public static SP accountIsDortmant(String mbrId, String accNo, String settDate) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_IS_DORMANT);
		spIn.put("ACC_NO", accNo);
		spIn.put("MBR_ID", mbrId);
		spIn.put("DATE", settDate);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Hesap numarası ve üye kodu bilgisi ile sistemde yer alan yatırımcıları çeken metot.
	 * 
	 * @param investorAccNo Hesap numarası bilgisi.
	 * @param memId Üye kodu bilgisi.
	 * @return getSubAccOutSP İlgili hesaba ait yatırımcı bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.account.internal.InvestorUtil#getInvestorsByMbrAccNo(SP) İlgili hesaba ait yat?r?mc?lar? çeken metot(servis ismi : ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO).
	 */
	public static SP getInvestorFromMemAccOid(String investorAccNo, String memId) throws KSPException {
		SP getSubAccSP = new SP();
		getSubAccSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
		getSubAccSP.put("ACC_NO", investorAccNo);
		getSubAccSP.put("MEMBER_ID", memId);
		SP getSubAccOutSP = ServiceExecuter.execute(getSubAccSP);

		if (getSubAccOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y180_errorCode, "Hesap numarası eşleşmemiş ya da tanımlı değil.");
		}

		return getSubAccOutSP;
	}

	/**
	 *
	 * Bir üyenin şartlı virman yapıp yapamıyacağını kontrol eder.
	 * 
	 * @param mbrId Üye kodu
	 * @throws KSPException
	 */
	public static void isDvpCapable(String mbrId) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		tmpSP.put("MEMBER_ID", mbrId);

		SP spOut = ServiceExecuter.execute(tmpSP);
		try {
			try {
				if (spOut.existsAndNotBlank("MBR_DVP_CAPABLE"))
					if (spOut.getAsString("MBR_DVP_CAPABLE").equals(KSPConstants.EVET))
						throw new KSPException(ErrorConstants.SV01_errorCode, mbrId + " kodlu üye şartlı virman yapamaz.");
			}
			catch (NullPointerException e) {
				MkkLogger.log(MkkLevel.WARN, "isDvpCapable >> error but ignored: " + e.getMessage());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void isDvpCapableByOid(String mbrOid) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		tmpSP.put("OID", mbrOid);

		SP spOut = ServiceExecuter.execute(tmpSP);

		try {
			try {
				if (spOut.getAsString("MBR_DVP_CAPABLE").equals(KSPConstants.EVET))
					throw new KSPException(ErrorConstants.SV01_errorCode, "Üye şartlı virman yapamaz.");
			}
			catch (NullPointerException e) {
				MkkLogger.log(MkkLevel.WARN, "isDvpCapableByOid >> error but ignored: " + e.getMessage());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * ACCOUNT_IS_SUB_ACC_AUTH_DEFINED servisini çağırır
	 * 
	 * @param sdrSubAccOid
	 * @param rcvSubAccOid
	 * @param msgFunction
	 * @param inOut
	 * @throws KSPException
	 */
	public static void isSubAccsAuthDefined(String sdrSubAccOid, String rcvSubAccOid, String msgFunction, String inOut) throws KSPException {
		SP tmpSP = new SP();

		// Alt Hesap Yetki Kontrolü
		tmpSP.put("SEND_SUB_ACC_OID", sdrSubAccOid);
		tmpSP.put("RCV_SUB_ACC_OID", rcvSubAccOid);
		tmpSP.put("MSG_FUNC_OID", msgFunction);
		tmpSP.put("IN_OUT_FLAG", inOut);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_IS_SUB_ACC_AUTH_DEFINED);

		ServiceExecuter.execute(tmpSP);
	}

	/**
	 *
	 * SECURITIES_VALIDATE_ISIN_MIC servisini çağırır.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param micCode
	 * @param isinCode
	 * @return
	 * @throws KSPException
	 */
	public static String validateIsinMic(String userType, String msgType, String msgFunction, String micCode, String isinCode) throws KSPException {
		SP tmpSP = new SP();

		// ISIN-MIC kontrolleri
		tmpSP.put("MIC", micCode);
		tmpSP.put("ISIN", isinCode);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);

		return ServiceExecuter.execute(tmpSP).getAsString("ISIN_MIC_OID");

	}

	/**
	 *
	 * ACCOUNT_VALIDATE_MEMBER servisini çağırır
	 * 
	 * @param userType
	 * @param memberID Üye Kodu
	 * @param msgType
	 * @param msgFunction
	 * @param micCode
	 * @param sendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateMember(String userType, String memberID, String msgType, String msgFunction, String micCode, String sendReceive)
			throws KSPException {
		SP tmpSP = new SP();

		// Üye Geçerlilik kontrolleri
		tmpSP.put("MEMBER_ID", memberID);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.put("SEND_OR_RECEIVE", sendReceive);
		tmpSP.put("MIC_CODE", micCode);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

		return ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

	}

	/**
	 *
	 * ACCOUNT_VALIDATE_MEMBER servisini çağırır.
	 * 
	 * @param userType
	 * @param mbrOid Üye OBJID'si
	 * @param msgType
	 * @param msgFunction
	 * @param micCode
	 * @param sendReceive
	 * @throws KSPException
	 */
	public static void validateMemberByOid(String userType, String mbrOid, String msgType, String msgFunction, String micCode, String sendReceive)
			throws KSPException {
		SP tmpSP = new SP();

		// Üye Geçerlilik kontrolleri
		tmpSP.put("MBR_OID", mbrOid);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.put("SEND_OR_RECEIVE", sendReceive);
		tmpSP.put("MIC_CODE", micCode);
		tmpSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

		ServiceExecuter.execute(tmpSP);

	}

	/**
	 *
	 * MKK_INST_CANCEL_INSTRUCTION servisini çağırır.
	 * 
	 * @param instOid
	 * @param cancelType
	 * @param msgOid
	 * @throws KSPException
	 */
	public static void cancelInstruction(String instOid, String cancelType, String msgOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("MKK_INST_CANCEL_OID", instOid);
		spIn.put("MKK_INST_CANCEL_TYPE", cancelType);
		spIn.put("MKK_INST_MSG_ID_OID", msgOid);
		spIn.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
		ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCOUNT_GET_MBRACC_BY_CLASS servisini çağırır.
	 * 
	 * @param mbrOid
	 * @param accClass
	 * @return
	 * @throws KSPException
	 */
	public static String getMbrAccByClass(String mbrOid, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		spIn.put("MEMBER_OID", mbrOid);
		spIn.put("ACC_CLASS", accClass);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");
		return null;
	}

	/**
	 *
	 * ACCESS_CONTROL_GET_MESSAGE servisini çağırır.
	 * 
	 * @param msgId
	 * @return
	 * @throws KSPException
	 */
	private static final String getMsgOidFromId(String msgId) throws KSPException {
		SP spIn = new SP();
		spIn.put("MESSAGE_ID", msgId);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MESSAGE_OID"))
			return spOut.getAsString("MESSAGE_OID");
		return null;
	}

	/**
	 *
	 * ACCESS_CONTROL_GET_DEFINED_MSG_FUNC servisini çağırır.
	 * 
	 * @param msgFunction
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedMsgFunc(String msgTypeCode, String msgFunction) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_TYPE_CODE", msgTypeCode);
		spIn.put("MSG_FUNC_CODE", msgFunction);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MSG_FUNC_OID"))
			return spOut.getAsString("MSG_FUNC_OID");
		return null;
	}

	/**
	 * Yeni Talimat ID'si döndürür.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getTalimatID() throws KSPException {
		return SequenceGenerator.getNextStringValue(KSPConstants.SEQ_INSTRUCTION_ID);
	}

	/**
	 *
	 * MKK_INST_FIND_INSTRUCTION_WITH_STAT servisini çağırır.
	 * 
	 * @param valorDate
	 * @param mbrOid
	 * @param isinMicOid
	 * @param instCodeOid
	 * @param addDefCodeOid
	 * @param accOid
	 * @param instStat
	 * @return
	 * @throws KSPException
	 */
	public static List<String> findInstruction(String valorDate, String mbrOid, String isinMicOid, String instCodeOid, String addDefCodeOid,
			String accOid, String instStat) throws KSPException {
		List<String> resultList = new ArrayList<String>();
		SP spIn = new SP();
		spIn.put("MKK_INST_DATE", valorDate);
		spIn.put("MKK_INST_MBR_ID_OID", mbrOid);
		spIn.put("MKK_INST_ISIN_MIC_OID", isinMicOid);
		spIn.put("MKK_INST_CODE_OID", instCodeOid);
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
		spIn.put("MKK_INST_ACC_OID", accOid);
		spIn.put("MKK_INST_STAT", instStat);

		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_WITH_STAT);
		SP spOut = ServiceExecuter.execute(spIn);
		int count = spOut.getSize("INST_TABLE");
		for (int i = 0; i < count; i++)
			resultList.add(spOut.getAsString("INST_TABLE", i, "INST_OID"));
		return resultList;
	}

	/**
	 * MKK_INST_FIND_INSTRUCTION_WITH_STAT servisini çağırır.
	 * 
	 * @param valorDate
	 * @param mbrOid
	 * @param accOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @param instStat
	 * @return
	 * @throws KSPException
	 */
	public static ArrayList<String> findInstruction(String valorDate, String mbrOid, String accOid, String isinMicOid, String addDefCodeOid,
			String instStat) throws KSPException {
		ArrayList<String> resultList = new ArrayList<String>();
		SP spIn = new SP();
		spIn.put("MKK_INST_DATE", valorDate);
		spIn.put("MKK_INST_MBR_ID_OID", mbrOid);
		spIn.put("MKK_INST_ISIN_MIC_OID", isinMicOid);
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
		spIn.put("MKK_INST_ACC_OID", accOid);
		spIn.put("MKK_INST_STAT", instStat);
		spIn.put("TRANSACTION_TYPE", "FROM");

		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_WITH_STAT);
		SP spOut = ServiceExecuter.execute(spIn);
		int count = spOut.getSize("INST_TABLE");
		for (int i = 0; i < count; i++)
			resultList.add(spOut.getAsString("INST_TABLE", i, "INST_OID"));
		return resultList;
	}

	/**
	 *
	 * Aracı kurum yasaklılık durumu kontrolü yapar.
	 * 
	 * @param mbrId
	 * @return
	 * @throws KSPException
	 */
	public static boolean isMemberActive(String mbrId) throws KSPException {
		SP sp = DVPUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
		if (sp.existsKey("MBR_OP_STAT")) {
			String opStat = sp.getAsString("MBR_OP_STAT");
			return opStat != null && opStat.equals("N");
		}
		return false;
	}

	/**
	 *
	 * MKK_INST_FIND_INSTRUCTION_BY_MSGOID servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @return
	 * @throws KSPException
	 */
	public static List<String> findInstructionByMsgOidAndSeqNo(String msgOid, String msgSeqNo) throws KSPException {
		List<String> resultList = new ArrayList<String>();
		SP spIn = new SP();
		spIn.put("MKK_INST_MSG_OID", msgOid);
		spIn.put("MKK_INST_SEQ_NO", msgSeqNo);

		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
		SP spOut = ServiceExecuter.execute(spIn);
		int count = spOut.getSize("INST_TABLE");
		for (int i = 0; i < count; i++)
			resultList.add(spOut.getAsString("INST_TABLE", i, "INST_OID"));
		return resultList;
	}

	/**
	 *
	 * @param msgOid
	 * @param instCodeOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<Instruction> findInstructions(String msgOid, String instCodeOid) throws KSPException {
		try {
			Query<Instruction> query = HibernateUtil.getSession().createQuery("select ins from Instruction ins where ins.msgIdOid =:msgIdOid and ins.instCodeOid=:instCodeOid");
			query.setParameter("msgIdOid", msgOid);
			query.setParameter("instCodeOid", instCodeOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 *
	 * MKK_INST_FIND_INSTRUCTION_BY_MSG_AND_INSTCODE servisini çağırır.
	 * 
	 * @param msgOid
	 * @param instCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static List<String> findInstructionByMsgOidAndInstCode(String msgOid, String instCodeOid) throws KSPException {
		List<String> resultList = new ArrayList<String>();
		SP spIn = new SP();
		spIn.put("MKK_INST_MSG_ID_OID", msgOid);
		spIn.put("MKK_INST_CODE_OID", instCodeOid);

		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSG_AND_INSTCODE);
		SP spOut = ServiceExecuter.execute(spIn);
		int count = spOut.getSize("INST_TABLE");
		for (int i = 0; i < count; i++)
			resultList.add(spOut.getAsString("INST_TABLE", i, "INST_OID"));
		return resultList;
	}

	/**
	 * 
	 * MKK_INST_FIND_INSTRUCTION_BY_MSGOID servisini çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @return
	 * @throws KSPException
	 */
	public static SP findInstructionByMsgOid(String msgOid, BigDecimal msgSeqNo) throws KSPException {

		SP spIn = new SP();
		spIn.put("MKK_INST_MSG_OID", msgOid);
		spIn.put("MKK_INST_SEQ_NO", msgSeqNo);

		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * MKK_INST_FIND_INSTRUCTION servisini çağırır.
	 * 
	 * @param valorDate
	 * @param mbrOid
	 * @param isinMicOid
	 * @param instCode
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static List<String> findInstruction(String valorDate, String mbrOid, String isinMicOid, String instCode, String addDefCodeOid)
			throws KSPException {
		List<String> resultList = new ArrayList<String>();
		SP spIn = new SP();
		spIn.put("MKK_INST_DATE", valorDate);
		spIn.put("MKK_INST_MBR_ID_OID", mbrOid);
		spIn.put("MKK_INST_ISIN_MIC_OID", isinMicOid);
		spIn.put("MKK_RT_INST_CODE", instCode);
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);

		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION);
		SP spOut = ServiceExecuter.execute(spIn);
		int count = spOut.getSize("INST_TABLE");
		for (int i = 0; i < count; i++)
			resultList.add(spOut.getAsString("INST_TABLE", i, "INST_OID"));
		return resultList;
	}

	/**
	 * 
	 * MKK_INST_FIND_INST_BY_OID servisini çağırır.
	 * 
	 * @param instOid
	 * @return
	 * @throws KSPException
	 */
	public static SP findInstructionByOid(String instOid) throws KSPException {
		SP spIn = new SP();

		spIn.put("MKK_INST_OID", instOid);
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_BY_OID);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * Takas Bank takas havuz hesabını döndürür.
	 * 
	 * @param takasBankMBR_OID
	 * @return
	 * @throws KSPException
	 */
	public static String getTakasAccount(String takasBankMBR_OID) throws KSPException {
		SP tmpSP = new SP();

		try {
			tmpSP.put("MEMBER_OID", takasBankMBR_OID);
			tmpSP.put("ACC_CLASS", KSPConstants.TAKASBANK_TAKAS_HAVUZ_HESABI);// Takasbank
																				// takas
																				// havuzu
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			return ServiceExecuter.execute(tmpSP).get("ACC_OID").toString();
		}
		catch (Exception e) {
			return null;
		}
	}



	/**
	 * 
	 * MKK_INST_FIND_INST_CODE servisini çağırır.
	 * 
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	public static String findInstructionCodeOid(String instCode) throws KSPException {
		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE", instCode);
		instSp = ServiceExecuter.execute(instSp);
		if (instSp.existsKey("MKK_INST_CODE_OID"))
			return instSp.getAsString("MKK_INST_CODE_OID");
		return null;
	}

	/**
	 * 
	 * Mesaj Id'ye bağlı Takasa tanımlılık sözleşmesini döndürür.
	 * 
	 * @param msgId
	 * @return
	 * @throws Exception
	 */
	public static DVPClearingDefinedContracts getClrdDVPByMsgId(String msgId) throws KSPException {
		String msgOid = getMsgOidFromId(msgId);
		if (msgOid == null)
			return null;

		Session session = null;
		Iterator<?> it = null;
		DVPClearingDefinedContracts contract = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dvpcc from DVPClearingDefinedContracts as dvpcc where dvpcc.msgIdOid=:msgIdOid");
			query.setParameter("msgIdOid", msgOid);
			it = query.iterate();
			if (it.hasNext())
				contract = (DVPClearingDefinedContracts) it.next();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return contract;
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid, String mbrTypeCode) throws KSPException {
		SP outSp = null;

		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrId))
				temp.put("MEMBER_ID", mbrId);
			if (StringUtils.isNotEmpty(mbrOid))
				temp.put("OID", mbrOid);
			if (StringUtils.isNotEmpty(mbrTypeCode))
				temp.put("MBR_TYPE_CODE", mbrTypeCode);
			outSp = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	public static String getTakasBankOid() throws KSPException {
		SP tmpSP = new SP();

		try {
			// Takasbank
			tmpSP.put("MBR_TYPE_CODE", KSPConstants.TAKAS);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			return ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, "TakasBank Tanımsız");
			return null;
		}
	}

	/**
	 * 
	 * Şartlı Virman sözleşme numarası ile ilgili Takasa Tanımlılık sözleşmelerini döndürür.
	 * 
	 * @param dvpContractNo
	 * @return
	 * @throws Exception
	 */
	public static DVPClearingDefinedContracts getClrdDVPByContractNo(String dvpContractNo) throws KSPException {
		DVPContract dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(dvpContractNo);
		if (dvpc == null)
			return null;

		Session session = null;
		Iterator<?> it = null;
		DVPClearingDefinedContracts contract = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dvpcc from DVPClearingDefinedContracts as dvpcc "
					+ " where dvpcc.dvpContractNoOid=:dvpContractNoOid");
			query.setParameter("dvpContractNoOid", dvpc.getObjid());
			it = query.iterate();
			if (it.hasNext())
				contract = (DVPClearingDefinedContracts) it.next();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return contract;
	}

	/**
	 * 
	 * CASH_GET_DVP_CASH_LIST servisini çağırır.
	 * 
	 * @param valorDate
	 * @param dvpContractOid
	 * @param opStat
	 * @return
	 * @throws KSPException
	 */
	public static SP getDVPCashList(String valorDate, String dvpContractOid, String opStat) throws KSPException {

		SP tmpSP = new SP();
		tmpSP.put("VALOR_DATE", valorDate);
		tmpSP.put("DVP_CONTRACT_OID", dvpContractOid);
		tmpSP.put("OP_STAT", opStat);
		tmpSP.setServiceName(MksServiceEnum.CASH_GET_DVP_CASH_LIST);
		return ServiceExecuter.execute(tmpSP);
	}

	/**
	 * 
	 * ACCOUNT_GET_ACCOUNT servisini çağırır.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return Hesap OBJID'sini döndürür.
	 * @throws KSPException
	 */
	public static String getAccountOid(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");
		else
			return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_ACCOUNT servisini çağırır.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return Hesap bilgilerini döndürür.
	 * @throws KSPException
	 */
	public static SP getAccount(String mbrId, String accNo, boolean withError) throws KSPException {

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		SP accSP = ServiceExecuter.execute(spIn);

		if (withError && !accSP.existsKey("ACC_OID"))
			throw new KSPException(ErrorConstants.Y001_errorCode, "");

		return accSP;

	}

	/**
	 * ACCOUNT_GET_ACCOUNT servisini çağırır.
	 * 
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccount(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("OID", accOid);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * ACCOUNT_GET_ACCOUNT servisini çağırır.
	 * 
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	public static String getAccountNoFromOid(String accOid) throws KSPException {
		if (accOid == null)
			return null;
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("OID", accOid);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_NO"))
			return spOut.getAsString("ACC_NO");
		return null;
	}

	/**
	 * 
	 * SECURITIES_GET_ADDITIONAL_DEF servisini çağırır.
	 * 
	 * @param addDefCode
	 * @return
	 * @throws KSPException
	 */
	public static String getAddDefOid(String addDefCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_CODE", addDefCode);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("ADD_DEF_OID"))
			return spOut.getAsString("ADD_DEF_OID");
		return null;
	}

	/**
	 * 
	 * MKK_INST_UPDATE_BALANCE servisini çağırır.Bakiye artırma ve azaltma işlemleri yapılır.
	 * 
	 * @param balanceOid
	 * @param amount
	 * @param increase
	 * @throws KSPException
	 */
	public static SP updateBalance(String accountOid, String subAccountOid, String isinMicOid, String addDefCodeOid, String mbrIdOid,
	        BigDecimal amount, boolean increase, String instCodeOid, String instOid) throws KSPException {

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);

		spIn.put("MKK_INST_ACC_OID", accountOid);
		spIn.put("MKK_INST_SUB_ACC_OID", subAccountOid);
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
		spIn.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
		spIn.put("MKK_INST_MBR_ID_OID", mbrIdOid);
		spIn.put("MKK_INST_OID", instOid);

		if (instCodeOid != null)
			spIn.put("MKK_INST_CODE_OID", instCodeOid);

		spIn.put("MKK_INST_BALANCE", amount.toString());

		if (increase)
			spIn.put("MKK_INST_INCREASE", "1");
		else
			spIn.put("MKK_INST_DECREASE", "1");

		return ServiceExecuter.execute(spIn);	
	}

	/**
	 * 
	 * MKK_INST_UPDATE_BALANCE servisini çağırır.
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param addDefOid
	 * @param isinMicOid
	 * @param balance
	 * @throws KSPException
	 */
	public static SP insertBalance(String accOid, String subAccOid, String addDefOid, String isinMicOid, BigDecimal balance, String instCodeOid, String instOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
		spIn.put("MKK_INST_ACC_OID", accOid);
		spIn.put("MKK_INST_SUB_ACC_OID", subAccOid);
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
		spIn.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
		spIn.put("MKK_INST_BALANCE", balance.toString());
		spIn.put("MKK_INST_SET_BALANCE", "1");
		spIn.put("MKK_INST_OID", instOid);
		if (instCodeOid != null)
			spIn.put("MKK_INST_CODE_OID", instCodeOid);
		
		String mbrIdOid = getAccount(accOid).getAsString("MEMBER_ID_OID");
		spIn.put("MKK_INST_MBR_ID_OID", mbrIdOid);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * CASH_INSERT_CORRBANK_CASH_ENTRY servisini çağırır.
	 * 
	 * @param amount
	 * @param currCodeOid
	 * @param dvpContractOid
	 * @param opType
	 * @param reasonCodeOid
	 * @param valorDate
	 * @param mbrRefNo
	 * @param msgOid
	 * @param mbrOid
	 * @throws KSPException
	 */
	public static void insertCorrbankCashEntry(BigDecimal amount, String currCodeOid, String dvpContractOid,
			String opType, String reasonCode, String valorDate,
			String mbrRefNo, String msgOid, String mbrOid) throws KSPException {

		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.CASH_NEW_CORRBANK_CASH_ENTRY);
			spIn.put("MESSAGE_OID", msgOid);
			spIn.put("AMOUNT", amount);
			DVPContract contract = getDVPContractByOid(dvpContractOid);
			spIn.put("CONTRACT_NO", contract.getDvpContractNo());
			spIn.put("CURR_CODE", getCurrCodeFromOid(currCodeOid));
			spIn.put("PROCESS_TYPE", opType);
			spIn.put("RCV_MBR_ID", call_ACCOUNT_GET_MEMBER("", contract.getRcvMbrIdOid(), "").getAsString("MBR_ID"));
			spIn.put("REASON_CODE", reasonCode);
			spIn.put("INST_REF_NO", mbrRefNo);
			spIn.put("VALOR_DATE", valorDate);
			spIn.put("TRANSFER_DATE", new MKKDateTime(true).toDateString());
			spIn.put("TRANSFER_TIME", new MKKDateTime(false).toTimeString());
			ServiceExecuter.execute(spIn);

		}
		catch (KSPException e) {
			throw e;
		}
	}

	/**
	 * 
	 * SECURITIES_GET_DEFINED_ISIN_MIC servisini çağırır.
	 * 
	 * @param isinMicOid
	 * @return ISIN-MIC bilgilerini döndürür.
	 * @throws KSPException
	 */
	public static SP getIsinMicFromOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * SECURITIES_GET_DEFINED_ISIN_MIC servisini çağırır.
	 * 
	 * @param isin
	 * @param mic
	 * @return ISIN_MIC_OID döndürür.
	 * @throws KSPException
	 */
	public static String getIsinMicOid(String isin, String mic) throws KSPException {

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN", isin);

		if (!mic.equals(""))
			spIn.put("MIC", mic);

		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_MIC_OID"))
			return spOut.getAsString("ISIN_MIC_OID");

		if (spOut.existsKey("ISIN_MIC", 0, "ISIN_MIC_OID"))
			return spOut.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");

		return null;
	}

	/**
	 * 
	 * GET_SUBACCOUNT_FROM_CODE servisini çağırır.
	 * 
	 * @param subAccCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountFromCode(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}

	/**
	 * 
	 * INSTRUCTION_GET_BALANCE servisini çağırır.
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static String getBalance(String accOid, String subAccOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefCodeOid);

		SP spOut = ServiceExecuter.execute(spIn);

		if (spOut.existsKey("OID"))
			return spOut.getAsString("OID");
		else
			return null;
	}

	/**
	 * 
	 * INSTRUCTION_GET_BALANCE servisini çağırır.
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static SP findBalance(String accOid, String subAccOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefCodeOid);

		return ServiceExecuter.execute(spIn);
	}

	public static BigDecimal findBalance(String mbrID, String mbrAccNo, String isin, String mic, String subAccNo) throws KSPException {
		// accOid
		String tempAccountNo[] = StringUtils.split(mbrAccNo, "-");
		String accountNo = tempAccountNo.length == 1 ? tempAccountNo[0] : (tempAccountNo.length > 3 ? tempAccountNo[1] + "-" + tempAccountNo[2] : tempAccountNo[1]);
		String accOid = DVPUtil.getAccount(mbrID, accountNo, true).getAsString("ACC_OID");

		// isinMicOid
		String isinMicOid = DVPUtil.getIsinMicOid(isin, mic);

		// subAccOid
		String subAccOid = DVPUtil.getSubAccountFromCode(subAccNo);

		// addDefCodeOid
		String addDefCodeOid = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.EK_TANIM_ACIK).getObjid();

		SP balanceSP = new SP();
		balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		balanceSP.put("ACCOUNT_OID", accOid);
		balanceSP.put("SUBACCOUNT_OID", subAccOid);
		balanceSP.put("ISIN_MIC_OID", isinMicOid);
		balanceSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
		balanceSP = ServiceExecuter.executeInNewTx(balanceSP); // For avoid hibernate caching

		return (balanceSP.existsAndNotBlank("BALANCE")) ? balanceSP.get("BALANCE").toBigDecimal() : BigDecimal.ZERO;
	}

	/**
	 * 
	 * COMMON_GET_CURRENCY servisini çağırır.
	 * 
	 * @param currOid
	 * @return
	 * @throws KSPException
	 */
	private static final String getCurrCodeFromOid(String currOid) throws KSPException {

		Currency curr = (Currency) CacheHelper.getCacheByOid(currOid, Currency.class);

		if (curr != null)
			return curr.getCurrencyCode();
		return null;
	}

	/**
	 * 
	 * Şartlı Virman SÖzleşme numarası ile bilgileri döndürür.
	 * 
	 * @param dvpContractNo
	 * @return
	 * @throws KSPException
	 */
	public static DVPContract getDVPContractByContractNo(String dvpContractNo, String msgIdOid) throws KSPException {

		Iterator<?> it = null;
		DVPContract contract = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			if (StringUtils.isEmpty(msgIdOid)) {
				query = session.createQuery("select dvpc from DVPContract as dvpc where dvpc.dvpContractNo=:dvpContractNo");
				query.setParameter("dvpContractNo", dvpContractNo);

			}
			else {
				query = session.createQuery("select dvpc from DVPContract as dvpc where dvpc.msgIdOid =:msgIdOid");
				query.setParameter("msgIdOid", msgIdOid);
			}
			it = query.iterate();
			if (it.hasNext())
				contract = (DVPContract) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return contract;
	}

	@MksService(serviceName = MksServiceEnum.SV_GET_DVP_CONTRACT_BY_CONTRACT_NO)
	public SP getDvpContract(SP inSP) throws KSPException {
		SP outSP = new SP();
		try {
			DVPContract contract = getDVPContractByContractNo(inSP.getAsString("CONTRACT_NO"), "");
			outSP.put("RCV_MBR_OID", contract.getRcvMbrIdOid());
			outSP.put("DVP_CONTRACT_OID", contract.getObjid());
			outSP.put("DVP_CONTRACT_STAT", contract.getDvpOpStat());
			outSP.put("VALOR_DATE", contract.getValorDate());
			outSP.put("RCV_ACC_OID", contract.getRcvAccIdOid());
			outSP.put("SDR_ACC_OID", contract.getSdrAccIdOid());
			outSP.put("SDR_MBR_OID", contract.getSdrMbrIdOid());
			outSP.put("RCV_SUB_ACC_OID", contract.getRcvSubAccNoOid());
			outSP.put("SDR_SUB_ACC_OID", contract.getSdrSubAccNoOid());
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		return outSP;
	}

	/**
	 * 
	 * Şartlı Virman SÖzleşme numarası ile bilgileri döndürür.
	 * 
	 * @param dvpcOid
	 * @return
	 * @throws KSPException
	 */
	public static DVPContract getDVPContractByOid(String dvpcOid) throws KSPException {

		Session session = null;
		DVPContract dvpc = null;
		try {
			session = HibernateUtil.getSession();

			dvpc = session.get(DVPContract.class, dvpcOid);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return dvpc;
	}

	/**
	 * 
	 * Valör Tarihi+zincir referans numarasına ait Şartlı Virman Zincir Sözleşmesi bilgilerini döndürür.
	 * 
	 * @param valorDate
	 * @param dvpChainRefNo
	 * @return
	 * @throws Exception
	 */
	public static ArrayList<DVPChainedContract> getDVPChainedContractsByRefNo(String valorDate, String dvpChainRefNo, String opStat, String msgSeqNo)
			throws KSPException {

		Session session = null;
		Iterator<?> it = null;
		ArrayList<DVPChainedContract> resultList = new ArrayList<DVPChainedContract>();
		String strSql = "";

		try {
			session = HibernateUtil.getSession();

			strSql = "select dvpcc from DVPChainedContract as dvpcc where dvpcc.valorDate=to_date(:valorDate,'YYYYMMDD') and dvpcc.chainNo=:chainNo ";
			if (!opStat.equals(""))
				strSql = strSql + " and dvpcc.opStat <>:opStat ";
			if (!opStat.equals(""))
				strSql = strSql + " and dvpcc.msgSeqNo =:msgSeqNo ";

			Query<?> query = session.createQuery(strSql);

			query.setParameter("valorDate", valorDate);
			query.setParameter("chainNo", dvpChainRefNo);

			if (!opStat.equals(""))
				query.setParameter("opStat", opStat);
			if (!msgSeqNo.equals(""))
				query.setParameter("msgSeqNo", new BigDecimal(msgSeqNo));

			it = query.iterate();

			while (it.hasNext()) {
				resultList.add((DVPChainedContract) it.next());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return resultList;
	}

	/**
	 * 
	 * Şartlı Virman Sözleşmesine ait Zincir Sözleşmesi bilgilerini döndürür.
	 * 
	 * @param dvpContractNoOid
	 * @return
	 * @throws Exception
	 */
	public static DVPChainedContract getDVPChainedContractsByContractOid(String dvpContractNoOid) throws KSPException {
		Session session = null;
		Iterator<?> it = null;
		DVPChainedContract dvpcc = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dvpcc from DVPChainedContract as dvpcc "
					+ " where dvpcc.dvpContractNoOid=:dvpContractNoOid");
			query.setParameter("dvpContractNoOid", dvpContractNoOid);

			it = query.iterate();
			if (it.hasNext()) {
				dvpcc = (DVPChainedContract) it.next();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return dvpcc;
	}

	/**
	 * 
	 * MKK_INST_UPDATE_INST_STAT servisini çağırır(Yeni transaction).
	 * 
	 * @param instOid
	 * @param instStat
	 * @param relMsgOid
	 * @throws KSPException
	 */
	public static void updateInstStatInNewTx(String messageOid, String instOid, String instStat, String relMsgOid) throws KSPException {

		SP spIn = new SP();
		spIn.put("MKK_INST_OID", instOid);
		spIn.put("MKK_INST_STAT", instStat);
		if (relMsgOid != null && !relMsgOid.equals(""))
			spIn.put("MKK_INST_REL_MSG_ID_OID", relMsgOid);
		spIn.put("PROCESS_MESSAGE_OID", messageOid);
		spIn.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
		ServiceExecuter.executeInNewTx(spIn);
	}

	/**
	 * 
	 * MKK_INST_UPDATE_INST_STAT servisini çağırır.
	 * 
	 * @param instOid
	 * @param instStat
	 * @param relMsgOid
	 * @throws KSPException
	 */
	public static void updateInstStat(String messageOid, String instOid, String instStat, String relMsgOid) throws KSPException {

		SP spIn = new SP();
		spIn.put("MKK_INST_OID", instOid);
		spIn.put("MKK_INST_STAT", instStat);
		if (relMsgOid != null && !relMsgOid.equals(""))
			spIn.put("MKK_INST_REL_MSG_ID_OID", relMsgOid);
		spIn.put("PROCESS_MESSAGE_OID", messageOid);
		spIn.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
		ServiceExecuter.execute(spIn);

	}

	/**
	 * 
	 * ACCESS_CONTROL_ASK_FOR_PRIVILAGE servisini çağırır.
	 * 
	 * @param userCode
	 * @param msgType
	 * @param msgFunction
	 * @param mbrOid
	 * @return
	 * @throws KSPException
	 */
	public static boolean isUserHasEnoughPrivilage(String userCode, String msgType, String msgFunction, String mbrOid) throws KSPException {
		SP message = new SP();
		boolean exist = false;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", userCode);
			message.put("MSG_TYPE", msgType);
			message.put("MSG_PURPOSE", msgFunction);
			message.put("MBR_ID_OID", mbrOid);
			if (ServiceExecuter.execute(message).existsKey("AUTH_ID_OID"))
				exist = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exist;
	}

	/**
	 * 
	 * İlgili kıymetin şartlı virman sözleşmesine konu olup olamıyacağı kontrolünü yapar.
	 * 
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @throws KSPException
	 */
	public static void controlSecurityProcessed(String isinMicOid, String addDefCodeOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query q = session.createQuery("select dvpNon from DVPNonDefSecs as dvpNon "
					+ " where dvpNon.isinMicOid = :isinMicOid"
					+ "   and dvpNon.addDefCodeOid = :addDefCodeOid");
			q.setParameter("isinMicOid", isinMicOid);
			q.setParameter("addDefCodeOid", addDefCodeOid);
			Iterator<?> it = q.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.SV02_errorCode,
						"MIC+ISIN+Ek tanım kodu, şartlı virman işlemi yapılabilecek kıymet kodları arasında yer almalıdır");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	public static String getMbrIdOidFromMbrBicCode(String bicCode, String cbFlag) throws KSPException {
		String mbrIdOid = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.mbrIdOid from MbrBicCode bic where bic.bicCode = :bicCode ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List<?> list = query.list();
			if (list.size() > 0)
				mbrIdOid = (String) list.get(0);
			else
				throw new KSPException(ErrorConstants.AS018_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrIdOid;
	}


	public static SP call_ACCOUNT_GET_MBRACC_BY_CLASS(String mbrOid, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		spIn.put("MEMBER_OID", mbrOid);
		spIn.put("ACC_CLASS", accClass);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_ACCOUNT_ByMbrOidAccNo(String mbrOid, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_OID", mbrOid);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.executeInNewTx(spIn);
	}

	public static String getMicByIsin(String isin) throws KSPException {

		Session session = null;
		String mic = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im.mic.mic from IsinsMic im " +
					"where im.isin.isin = :isin ");
			query.setParameter("isin", isin);
			List<?> list = query.list();
			if (list.size() > 0)
				mic = list.get(0).toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return mic;
	}

	public static SP createMessage(String type, String purpose, String user, String channel) throws KSPException, CSException {

		SP message = new SP();
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", user);
		message.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", "");
		message.put("PURPOSE", purpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", type);
		message.put("MSG_CHANNEL", channel);
		message.put("XML", "No SmartCard is present");
		message.put("SIGN", "");

		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		return message.putAll(ServiceExecuter.executeInNewTx(message));

	}

	public static String getMbrBicCode(String mbrId) throws KSPException {
		String bicCode = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic, Member m  where bic.mbrIdOid = m.objid and m.mbrId = :mbrId ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrId", mbrId);
			List<?> list = query.list();
			if (!list.isEmpty())
				bicCode = (String) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bicCode;
	}

	public static String getMbrBicCodeFromMbrOid(String mbrIdOid) throws KSPException {
		String bicCode = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid =:mbrIdOid and bic.cbFlag = 'B' ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			List<?> list = query.list();
			if (!list.isEmpty())
				bicCode = (String) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bicCode;
	}

	public static String getMbrIDFromBic(String bicCode) throws KSPException {
		
		String mbrOID = getMbrIdOidFromMbrBicCode(bicCode, "B");

		if (!StringUtils.isEmpty(mbrOID)) {
			Member mbr = CacheHelper.getCacheByOid(mbrOID, Member.class);
			if (mbr != null)
				return mbr.getMbrId();
		}

		return "";
	}

	// NASDAQ_PREP_NOTIF_PARAMS
	@MksService(serviceName = MksServiceEnum.BISTECH_PREP_NOTIF_PARAMS)
	public SP bistechPrepNotifParams(SP spIn) throws KSPException {

		DVPChainedContract dvpcc = null;
		DVPContract contract = null;

		try {

			String msgIdOid = spIn.existsKey("MSG_ID_OID") ? spIn.getAsString("MSG_ID_OID") : "";
			String instCode = spIn.existsKey("MKK_INST_CODE") ? spIn.getAsString("MKK_INST_CODE") : "";
			BigDecimal msgSeqNo = spIn.existsKey("MSG_SEQ_NO") ? spIn.get("MSG_SEQ_NO").toBigDecimal() : new BigDecimal("0");
			String mkkInstsenderRef = spIn.existsKey("MKK_INST_SENDER_REF") ? spIn.getAsString("MKK_INST_SENDER_REF") : "";

			spIn.put("MSG_FUNC_OID", spIn.getAsString("MSG_FUNCTION_OID"));
			if (spIn.existsKey("MKK_INST_DATE"))
				spIn.put("NOTIF_NSD_DATE", spIn.getAsString("MKK_INST_DATE"));
			if (spIn.existsKey("MKK_INST_TIME"))
				spIn.put("NOTIF_NSD_TIME", spIn.getAsString("MKK_INST_TIME"));

			if (!(StringUtils.equals(instCode, KSPConstants.TAKAS_ALACAK_DAGITIMI)
					|| StringUtils.equals(instCode, KSPConstants.TAKAS_HESAPLARI_ALACAK_DAGITIMI)
					|| StringUtils.equals(instCode, KSPConstants.BRUT_TAKAS_ALACAK_DAGITIMI)))
				contract = getDvpContractByMsgOidAndMsgSeqNo(msgIdOid, msgSeqNo);

			spIn.put("MKK_BIC_CODE", DVPUtil.getMbrBicCode(KSPConstants.MKK_CODE));

			if (contract != null)
				spIn.put("PARTIAL", contract.getIsPieceBlockage());

			if (StringUtils.equals(instCode, KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI)) {

				spIn.put("MKK_INST_SENDER_REF ", mkkInstsenderRef);
				spIn.put("REALIZE_TX_ID", contract.getRealizeTxId());
				spIn.put("DVP_CONTRACTNO", contract.getDvpContractNo());
				spIn.put("CASH_AMOUNT", contract.getCashAmount());
				spIn.put("REMAIN_AMOUNT", contract.getDvpAmount().subtract(contract.getTransAmount()));
				spIn.put("TO_BIC_CODE", DVPUtil.getMbrBicCodeFromMbrOid(contract.getRcvMbrIdOid()));
				spIn.put("FROM_BIC_CODE", DVPUtil.getMbrBicCodeFromMbrOid(contract.getSdrMbrIdOid()));
				spIn.put("PARAM1_SVTRN_DSC", KSPConstants.EVET);

				DVPClearingDefinedContracts dvpClrCnt = getClrdDVPByContractNo(contract.getObjid());

				if (dvpClrCnt != null && dvpClrCnt.getClrdMbrIdOid().equals(contract.getSdrMbrIdOid())) {
					spIn.put("PARAM2_SVTRN_DSC", KSPConstants.HAYIR);
				}
				else {
					spIn.put("PARAM2_SVTRN_DSC", KSPConstants.EVET);
				}

				BistechMsgDetails nmd = getBistechMsgDetailsByDvpContractNo(contract.getDvpContractNo());
				if (nmd != null) {
					spIn.put("NMD_TX_ID", nmd.getTxId());
					spIn.put("POOL_ID", nmd.getPoolId());
				}

			}
			else if (StringUtils.equals(instCode, KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI)) {
				dvpcc = getDVPChainedContractsByContractOid(contract.getObjid());
				if (null != dvpcc) {// Zincir var
					BistechMsgDetails nmd = getBistechMsgDetailsByTxId(contract.getBlockageTxId().toString());
					spIn.put("MKK_INST_SENDER_REF", nmd.getSenderRef());
				}
				spIn.put("BLOCKAGE_TX_ID", contract.getBlockageTxId());
			}
			else if (StringUtils.equals(instCode, KSPConstants.SARTLI_VIRMAN_ZINCIR_SOZLESME)) {
				BistechMsgDetails nmd = getBistechMsgDetailsByTxId(contract.getBlockageTxId().toString());
				spIn.put("MKK_INST_SENDER_REF", nmd.getSenderRef());
				spIn.put("BLOCKAGE_TX_ID", contract.getBlockageTxId());
				spIn.put("DVP_AMOUNT", contract.getDvpAmount());
			}
			else if (StringUtils.equals(instCode, KSPConstants.SARTLI_VIRMAN_ZINCIR_IPTAL_TALIMATI)) {
				spIn.put("CANCEL_TX_ID", contract.getCancelTxId());
			}
			else if (StringUtils.equals(instCode, KSPConstants.SARTLI_VIRMAN_BLOKAJ_IPTAL_TALIMATI)) {
				spIn.put("CANCEL_TX_ID", contract.getCancelTxId());
				spIn.put("BLOCKAGE_TX_ID", contract.getBlockageTxId());
			}
			else if (StringUtils.equals(instCode, KSPConstants.TAKAS_ALACAK_DAGITIMI)
					|| StringUtils.equals(instCode, KSPConstants.TAKAS_HESAPLARI_ALACAK_DAGITIMI)
					|| StringUtils.equals(instCode, KSPConstants.BRUT_TAKAS_ALACAK_DAGITIMI)
					|| StringUtils.equals(instCode, KSPConstants.TAKAS_BORC_KAPATMA_IPTALI)
					|| StringUtils.equals(instCode, KSPConstants.BRUT_TAKAS_BORC_KAPATMA_IPTALI)
					|| StringUtils.equals(instCode, KSPConstants.OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI)
					|| StringUtils.equals(instCode, KSPConstants.OZEL_SEKTOR_TAKAS_ALACAK_DAGITIM_TALIMATI)
					|| StringUtils.equals(instCode, KSPConstants.OZEL_SEKTOR_BORC_IADE_TALIMATI)
					|| StringUtils.equals(instCode, KSPConstants.OSBA_HISSE_TERCIHLI_REPO_DONUS_TALIMATI)
					|| StringUtils.equals(instCode, KSPConstants.OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI)
					|| StringUtils.equals(instCode, KSPConstants.SUKUK_PAY_ALACAK_DAGITIM_TALIMATI)
					|| StringUtils.equals(instCode, KSPConstants.SUKUK_OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI)
					|| StringUtils.equals(instCode, KSPConstants.SUKUK_PAY_ALACAK_DAGITIM_TALIMATI_XTK)
					|| StringUtils.equals(instCode, KSPConstants.SUKUK_PAY_ALACAK_DAGITIM_TALIMATI_NCCP)
					|| StringUtils.equals(instCode, KSPConstants.SUKUK_OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI_NCCP)) {

				BistechMessages bistechMessage = getBistechMessageBySenderRef(mkkInstsenderRef);
				if (bistechMessage != null) {
					spIn.put("TX_ID", bistechMessage.getTxId());
					spIn.put("ID_TYPE", XmlUtil.getFieldValueByXpath(XmlUtil.getXMLNode(HibernateUtil.clobToString(bistechMessage.getMsgLob())), null,
							"//*[local-name() = 'SttlmParams']/*[local-name() ='SctiesTxTp']/*[local-name() ='Prtry']/*[local-name() ='Id']"));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	private static DVPContract getDvpContractByMsgOidAndMsgSeqNo(String msgIdOid, BigDecimal instMsgSeqNo) throws KSPException {

		DVPContract dvpContract = null;

		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select dvpc from DVPContract as dvpc where dvpc.msgIdOid =:msgIdOid and dvpc.msgSeqNo =:msgSeqNo ");
			query.setParameter("msgIdOid", msgIdOid);
			query.setParameter("msgSeqNo", instMsgSeqNo);

			List<?> dvpList = query.list();
			if (dvpList.size() > 0) {
				dvpContract = (DVPContract) dvpList.get(0);
			}
			else {

				query = session.createQuery("select dvpc from DVPContract as dvpc where dvpc.msgIdOid =:msgIdOid ");
				query.setParameter("msgIdOid", msgIdOid);

				dvpList = query.list();
				if (dvpList.size() > 0)
					dvpContract = (DVPContract) dvpList.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return dvpContract;
	}

	/**
	 * 
	 * Şartlı Virman SÖzleşme numarası ile bilgileri döndürür.
	 * 
	 * @param dvpContractNo
	 * @return
	 * @throws KSPException
	 */
	public static DVPContract getDVPContractByBlokageTxId(String txId, String exrcExsc) throws KSPException {

		Iterator<?> it = null;
		DVPContract contract = null;
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			String sql = "select dvpc from DVPContract as dvpc where ";

			if (exrcExsc.equals("EXSC"))
				sql = sql + " dvpc.exstTxId=:txId";
			else
				sql = sql + " dvpc.blockageTxId=:txId";

			Query<?> query = session.createQuery(sql);
			query.setParameter("txId", txId);

			it = query.iterate();
			if (it.hasNext())
				contract = (DVPContract) it.next();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return contract;
	}

	public static BistechMsgDetails getBistechMsgDetailsByDvpContractNo(String dvpContractno) throws KSPException {

		Iterator<?> it = null;
		BistechMsgDetails bmd = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
			        .createQuery("select bmd from BistechMsgDetails  bmd where bmd.dvpContractno =:dvpContractno order by bmd.senderRef desc");
			query.setParameter("dvpContractno", dvpContractno);
			it = query.iterate();
			if (it.hasNext())
				bmd = (BistechMsgDetails) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return bmd;
	}

	public static BistechMsgDetails getBistechMsgDetailsByTxId(String txId) throws KSPException {

		Iterator<?> it = null;
		BistechMsgDetails bmd = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select bmd from BistechMsgDetails  bmd where bmd.txId =:txId");
			query.setParameter("txId", txId);
			it = query.iterate();
			if (it.hasNext())
				bmd = (BistechMsgDetails) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return bmd;
	}

	public static BistechMsgDetails getBistechMsgDetailsBySenderRef(String senderRef) throws KSPException {

		Iterator<?> it = null;
		BistechMsgDetails bmd = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select bmd from BistechMsgDetails  bmd where bmd.senderRef =:senderRef");
			query.setParameter("senderRef", senderRef);
			it = query.iterate();
			if (it.hasNext())
				bmd = (BistechMsgDetails) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return bmd;
	}

	@SuppressWarnings("unchecked")
	public static BistechMessages getBistechMessageBySenderRef(String senderRef) throws KSPException {
		Iterator<BistechMessages> iterator = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<BistechMessages> query = session.createQuery("select msg from BistechMessages msg where msg.senderReference =:senderRef");
			query.setParameter("senderRef", senderRef);
			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}

	public static void validateSVMessage(SecuritiesSettlementTransactionInstructionV05 msg) throws KSPException {
		if (StringUtils.isEmpty(msg.getSttlmTpAndAddtlParams().getCmonId()))
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek tanım kodu tanımlı olmalıdır");

		if (msg.getSttlmParams().getPrtlSttlmInd() == null || StringUtils.isEmpty(msg.getSttlmParams().getPrtlSttlmInd().toString()))
			throw new KSPException(ErrorConstants.SV84_errorCode, "Parçalılık bilgisi tanımlı olmalıdır");
	}

	public static DVPClearingDefinedContracts getDVPClearingDefinedContractByBlokagaeTxId(String txId, String exrcExsc) throws KSPException {

		DVPClearingDefinedContracts dvpcc = null;
		Iterator<?> it = null;
		Session session = null;

		try {

			session = HibernateUtil.getSession();
			String sql = "select dvpcc from DVPContract as dvpc, DVPClearingDefinedContracts as dvpcc where dvpcc.dvpContractNoOid = dvpc.objid and ";
			Query<?> query = null;

			if (exrcExsc.equals("EXSC"))
				sql = sql + " dvpc.exstTxId=:txId";
			else
				sql = sql + " dvpc.blockageTxId=:txId";

			query = session.createQuery(sql);
			query.setParameter("txId", txId);

			it = query.iterate();
			if (it.hasNext())
				dvpcc = (DVPClearingDefinedContracts) it.next();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return dvpcc;
	}

	public static DVPClearingDefinedContracts getDVPClearingDefinedContractByObjId(String objid) throws KSPException {
		DVPClearingDefinedContracts dvpcc = null;
		Iterator<?> it = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			query = session.createQuery("select dvpcc from DVPClearingDefinedContracts as dvpcc where dvpcc.objid = :objid");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (it.hasNext())
				dvpcc = (DVPClearingDefinedContracts) it.next();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return dvpcc;
	}

	public static DVPContract getDVPContractByContractNoWithoutSLStat(String dvpContractNo) throws KSPException {
		Iterator<?> it = null;
		DVPContract contract = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			query = session.createQuery("select dvpc from DVPContract as dvpc where dvpc.dvpContractNo=:dvpContractNo and dvpOpStat <> 'SL'");
			query.setParameter("dvpContractNo", dvpContractNo);
			query.setMaxResults(1);
			contract = (DVPContract) query.uniqueResult();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return contract;
	}

	public static void cancelInstruction(String excCode, SP spIn) throws KSPException {
		try {
			SP spSV136 = new SP();
			spSV136.putAll(spIn);
			DVPContract dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(spIn.getAsString("CONTRACT_NO"));
			spSV136.put("BLOCKAGE_TX_ID", dvpc.getBlockageTxId());
			String otherErrorCodes = CacheUtil.getGeneralParamByKeyCode(DVPConstants.PARAM_OTHER_ERROR_CODES).getKeyValue();
			if (StringUtils.isNotEmpty(otherErrorCodes)) {
				String[] otherList = otherErrorCodes.split(",");
				for (int i = 0; i < otherList.length; i++) {
					if (StringUtils.equals(excCode, otherList[i])) {
						spSV136.setServiceName(MksServiceEnum.SV_SV136_CANCELCONTRACT_APPROVE_BISTECH);
						ServiceExecuter.executeInNewTx(spSV136);
						break;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
	}

	public static void isUniqueTbOrderSeq(String isinMicOid, String valorDate, String tbOrderSeq) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			query = session.createQuery("select dvpc from DVPContract dvpc "
					+ "where dvpc.isinMicOid =:isinMicOid "
					+ "and dvpc.valorDate =TO_DATE(:valorDate,'YYYYMMDD') "
					+ "and dvpc.tbOrderSeq =:tbOrderSeq "
					+ "and dvpOpStat <> 'SL' ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("valorDate", valorDate);
			query.setParameter("tbOrderSeq", tbOrderSeq);
			List<?> list = query.list();
			if (list.size() > 0)
				throw new KSPException(ErrorConstants.SV92_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	public static void cancelInstructionTTSV(String excCode, SP spIn) throws KSPException {
		try {
			DVPContract dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(spIn.getAsString("CONTRACT_NO"));
			DVPClearingDefinedContracts dvpcc = DVPUtil.getClrdDVPByContractNo(dvpc.getDvpContractNo());
			spIn.put("TEMP_MESSAGE_OID", dvpc.getMsgIdOid());
			spIn.put("DVPCC_OBJID", dvpcc.getObjid());
			SP spSV128 = new SP();
			spSV128.putAll(spIn);
			spSV128.remove("BLOCKAGE_TX_ID");
			spSV128.put("BLOCKAGE_TX_ID", dvpc.getBlockageTxId());
			spSV128.put("CANCEL_TX_ID", spIn.getAsString("RELIAZE_TX_ID"));
			SV128.processOrder_CLRD_DVP_CANCEL(spSV128);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
	}

	public static SP checkSafeOtherCodes(String excCode) throws KSPException {
		SP spOut = new SP();
		String excCodeDefined = "";

		String safeErrorCodes = CacheUtil.getGeneralParamByKeyCode(DVPConstants.PARAM_SAFE_ERROR_CODES).getKeyValue();
		String otherErrorCodes = CacheUtil.getGeneralParamByKeyCode(DVPConstants.PARAM_OTHER_ERROR_CODES).getKeyValue();

		if (StringUtils.isNotEmpty(safeErrorCodes)) {
			String[] safeList = safeErrorCodes.split(",");
			for (int i = 0; i < safeList.length; i++) {
				if (StringUtils.equals(excCode, safeList[i])) {
					excCodeDefined = KSPConstants.BISTECH_SAFE;
					spOut.put("SAFE", true);
					break;
				}
			}
		}
		if (excCodeDefined.equals("")) {
			if (StringUtils.isNotEmpty(otherErrorCodes)) {
				String[] otherList = otherErrorCodes.split(",");
				for (int i = 0; i < otherList.length; i++) {
					if (StringUtils.equals(excCode, otherList[i])) {
						excCodeDefined = KSPConstants.BISTECH_OTHR;
						spOut.put("OTHR", true);
						break;
					}
				}
			}
		}

		if (excCodeDefined.equals("")) {
			excCodeDefined = KSPConstants.BISTECH_NOTDEFINED;
		}
		spOut.put("EXC_CODE_DEFINED", excCodeDefined);

		return spOut;
	}

	public static String validateAccountY078(String userType, String msgType, String msgFunction, String mbrId, String accNo, String sendReceive, String errorCode)
			throws KSPException, DaoException {
		String accOid = "";
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			accOid = DVPUtil.validateAccount(userType, msgType, msgFunction, mbrId, accNo, sendReceive);
		}
		catch (KSPException e) {
			if (StringUtils.equals(e.getCode(), errorCode)) {
				accOid = DVPUtil.getAccountOid(mbrId, accNo);
				Account account = session.get(Account.class, accOid);
				if (!(StringUtils.equals(account.getAccBannedStat(), KSPConstants.GECICI_ISLEM_YAPAMAZ)
						&& StringUtils.equals(account.getAccountClass().getAccClass(), KSPConstants.AK_PORTFOY_HESABI))) {
					ExceptionHandler.throwException(e);
				}
			}
			else
				ExceptionHandler.throwException(e);
		}
		return accOid;
	}

	public static SP getSecClassCodeByIsinMicOid(String isinMicOid) throws KSPException {

		SP secTypeSP = new SP();
		secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
		secTypeSP.put("SEC_CODE", DVPUtil.getIsinMicFromOid(isinMicOid).getAsString("DET_CLASS_CODE"));
		SP secClassSP = new SP();
		secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		secClassSP.put("SEC_CLASS_OID", ServiceExecuter.execute(secTypeSP).getAsString("SEC_CLASS_OID"));
		return ServiceExecuter.execute(secClassSP);
	}

	@SuppressWarnings("unchecked")
	public static BigDecimal createSVBIP(String dvpContractNo, String msgIdOid) throws KSPException {
		BigDecimal amount = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select dvpc, inst											   ");
			queryBuilder.append("  from DVPContract dvpc, Instruction inst, InstructionCode ic ");
			queryBuilder.append(" where dvpc.dvpContractNo = :dvpContractNo 			   	   ");
			queryBuilder.append("   and dvpc.msgIdOid      = inst.msgIdOid 					   ");
			queryBuilder.append("   and inst.instCodeOid   = ic.objid 						   ");
			queryBuilder.append("   and ic.instCode        = :instCode						   ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("dvpContractNo", dvpContractNo);
			query.setParameter("instCode", KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);
			query.setMaxResults(1);
			
			List<Object[]> resultList = query.list();
			
			if (!resultList.isEmpty()) {
				Object[] object  = resultList.get(0);
				
				DVPContract dvp  = (DVPContract) object[0];
				Instruction inst = (Instruction) object[1];
				amount = inst.getAmount().subtract(inst.getRemainder()).subtract(dvp.getTransAmount());
				
				List<String> relatedInstOidList = Arrays.asList(inst.getObjid());
				String startDateStr = new MKKDateTime(true).toDateString();
				String instDate     = new MKKDateTime(true).toString();
				String sysTimeStr   = new MKKDateTime(false).toTimeString();
				
				DVPUtil.createInstructionWithDGS(inst, KSPConstants.SARTLI_VIRMAN_BLOKAJ_IPTAL_TALIMATI, instDate, startDateStr, sysTimeStr, KSPConstants.ANLIK, KSPConstants.EVET, msgIdOid, "0", amount, relatedInstOidList);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return amount;
	}
	
	public static String addElusIsinBalanceByInstruction(SP instructionSP, List<String> relatedInstOidList, String type) throws KSPException {
		String instOid = instructionSP.getAsString(PARAM_KEY_MKK_INST_OID);

		// Update elus balance entry record for relation
		if (!relatedInstOidList.isEmpty()) {
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
			serviceSP.put(PARAM_KEY_NEW_INST_OID, instOid);
			serviceSP.put(PARAM_KEY_TYPE        , type); 

			for (String relationalInstOid : relatedInstOidList) {
				serviceSP.put(PARAM_KEY_INST_OID, relationalInstOid);
				ServiceExecuter.execute(serviceSP);
			}
		}

		// Manually adding Elus Isin Balance record after setting instOid
		instructionSP.put(PARAM_KEY_MKK_INST_OID, instOid);
		instructionSP.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
		ServiceExecuter.execute(instructionSP);

		return instOid;
	}
}