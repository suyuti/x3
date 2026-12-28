package tr.com.mkk.ksp.dvp;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMMON_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMMON_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEF_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXC_CODE_DEFINED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NDEF_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OTHR_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POOL_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAFE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CHAIN_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DEF_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_POOL_ID;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.bistech.orm.BistechMsgDetails;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPChainedContract;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class SV100 {

	static SP errNsdDtlMap = new SP();

	/**
	 * @serviceName : SV_SV100_PROCESS_NASDAQ_CHAIN_MESSAGE Zincir yapısını işletmek için hazırlanan motor serivsi
	 * @param
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SV_SV100_PROCESS_BISTECH_CHAIN_MESSAGE)
	public SP processBistechChainMessage(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			SP messageSP 	= DVPUtil.createMessage(KSPConstants.SARTLI_VIRMAN, DVPConstants.PURPOSE_PROCESS_CHAIN_BISTECH, KSPConstants.TVS_USER_TVS991, String.valueOf(BaseConstants.CHANNEL_BISTECH));

			SP serviceSP 	= new SP();
			serviceSP.putAll(messageSP);
			
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("   SELECT BD.POOL_ID, BD.MSG_FUNCTION_OID, BD.DEF_MBR_ID										");
			queryBuilder.append("	  FROM BISTECH_MSG_DETAILS BD, MSG_FUNCTIONS MF												");
			queryBuilder.append("    WHERE BD.MSG_FUNCTION_OID = MF.OBJID														");
			queryBuilder.append("      AND BD.CHAIN_STATUS = :chainStatus														");
			queryBuilder.append(" GROUP BY BD.MSG_FUNCTION_OID, BD.POOL_ID, BD.DEF_MBR_ID, BD.DEBIT_TOTAL_NO					");
			queryBuilder.append("   HAVING COUNT(BD.POOL_ID) = BD.DEBIT_TOTAL_NO 												");

			Query<Object> query = session.createNativeQuery(queryBuilder.toString());			
			
			query.setParameter(QUERY_PARAM_CHAIN_STATUS, KSPConstants.OP_STAT_GIRIS);
			query.setMaxResults(Integer.parseInt(spIn.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));

			List<Object> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			String poolId = "";
			for (int i = 0; i < list.size(); i++) {
				try {
					Object[] row 			= (Object[]) list.get(i);
					poolId 					= row[0].toString();
					String defMemberId 		= row[2].toString();
					String msgFunctionOid 	= row[1].toString();

					serviceSP.put(PARAM_KEY_POOL_ID, poolId);
					serviceSP.put(PARAM_KEY_DEF_MEMBER_ID, defMemberId);
					serviceSP.put(PARAM_KEY_MSG_FUNCTION_OID, msgFunctionOid);					
					serviceSP.setServiceName(MksServiceEnum.SV_SV100_PROCESS_BISTECH_CHAIN);
					ServiceExecuter.executeInNewTx(serviceSP);
				}
				catch (Exception e) {
					SP errorSP = new SP(serviceSP);
					errorSP.putAll(errNsdDtlMap);
					errorSP.setServiceName(MksServiceEnum.SV_SV100_MAKE_BISTECH_ERROR_NOTIF);
					ServiceExecuter.executeInNewTx(errorSP);
					errNsdDtlMap.clear();

					MkkLogger.log(MkkLevel.INFO, "POOL_ID : " + poolId + " olan mesaj hata almıştır.\n" + e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * @serviceName : SV_SV100_PROCESS_NASDAQ_CHAIN Zincir yapısını işletmek için hazırlanan motor serivsi
	 * @param
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@MksService(serviceName = MksServiceEnum.SV_SV100_PROCESS_BISTECH_CHAIN)
	public SP processBistechChain(SP spIn) throws KSPException {

		int safeIndex 							= 0;
		int ndefIndex 							= 0;
		int othrIndex 							= 0;
		String msgFunction 						= "";
		String checkResultStatus 				= "";
		boolean createInstForCommMbrRlz 		= true;
		boolean createInstForCommMbrBlkj 		= true;

		try {

			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select bmd 								 ");
			queryBuilder.append("  from BistechMsgDetails bmd                ");
			queryBuilder.append(" where bmd.chainStatus = :chainStatus  	 ");
			queryBuilder.append("   and bmd.poolId = :poolId 				 ");
			queryBuilder.append("   and bmd.msgFunctionOid = :msgFunctionOid ");
			queryBuilder.append("   and bmd.defMemberId = :defMemberId		 ");

			Query query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_CHAIN_STATUS, KSPConstants.OP_STAT_GIRIS);
			query.setParameter(QUERY_PARAM_POOL_ID, spIn.getAsString(PARAM_KEY_POOL_ID));
			query.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, spIn.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			query.setParameter(QUERY_PARAM_DEF_MEMBER_ID, spIn.getAsString(PARAM_KEY_DEF_MEMBER_ID));

			List<BistechMsgDetails> bistechMsgDetails = query.list();

			msgFunction = CacheHelper.getCacheByOid((bistechMsgDetails.get(0)).getMsgFunctionOid(), MsgFunction.class).getMsgFunction();

			if (msgFunction.equals(DVPConstants.PURPOSE_MAKE_CHAIN_BISTECH) || msgFunction.equals(DVPConstants.PURPOSE_REALIZE_CHAIN_BISTECH)) { // blokaj

				HashMap<String, String> commonMap = findCommonMemberAndAccount(bistechMsgDetails);

				spIn.put(PARAM_KEY_COMMON_MEMBER, commonMap.get(PARAM_KEY_COMMON_MEMBER));
				spIn.put(PARAM_KEY_COMMON_ACCOUNT, commonMap.get(PARAM_KEY_COMMON_ACCOUNT));
				spIn.put(PARAM_KEY_SENDER_TOTAL_AMOUNT, commonMap.get(PARAM_KEY_SENDER_TOTAL_AMOUNT));
			}

			BistechMsgDetails bistechDtlMsg = null;

			for (int k = 0; k < bistechMsgDetails.size(); k++) {

				try {

					spIn.put(PARAM_KEY_ORDER_INDEX, k);

					bistechDtlMsg = bistechMsgDetails.get(k);

					if (msgFunction.equals(DVPConstants.PURPOSE_MAKE_CHAIN_BISTECH) || msgFunction.equals(DVPConstants.PURPOSE_REALIZE_CHAIN_BISTECH)) { // blokaj
						checkBistechMsgForOtherSafeControls(spIn, bistechDtlMsg);
					}

					if (msgFunction.equals(DVPConstants.PURPOSE_MAKE_CHAIN_BISTECH)) // blokaj
						createInstForCommMbrBlkj = makeChainBistech(spIn, bistechDtlMsg, createInstForCommMbrBlkj);
					else if (msgFunction.equals(DVPConstants.PURPOSE_REALIZE_CHAIN_BISTECH)) { // gerçekleştirme
				        createInstForCommMbrRlz = realizeChainBistech(spIn, bistechDtlMsg, createInstForCommMbrRlz);			
				    }
					else if (msgFunction.equals(DVPConstants.PURPOSE_CANCEL_CHAIN_BISTECH)) { // iptal
						cancelChainBistech(spIn, bistechDtlMsg);
						List<String> poolIdList = new ArrayList<>();
						poolIdList.add(bistechDtlMsg.getPoolId());
					}

					bistechDtlMsg.setChainStatus(KSPConstants.OP_STAT_ONAY);
					bistechDtlMsg.setErrorCodeOid(ErrorConstants._0000_errorCode);
					session.update(bistechDtlMsg);

				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "SV100 >> NasdaqMsgDetail: " + bistechDtlMsg.getObjid(), e);
					String excCode = (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode();
					SP spCheck = DVPUtil.checkSafeOtherCodes(excCode);
					checkResultStatus = spCheck.getAsString(PARAM_KEY_EXC_CODE_DEFINED);
					if (checkResultStatus.equals(KSPConstants.BISTECH_OTHR)) {
						for (int n = 0; n < bistechMsgDetails.size(); n++) {
							bistechDtlMsg = bistechMsgDetails.get(n);
							errNsdDtlMap.put(PARAM_KEY_OTHR_LIST, othrIndex, PARAM_KEY_OBJID, bistechDtlMsg.getObjid());
							errNsdDtlMap.put(PARAM_KEY_OTHR_LIST, othrIndex, PARAM_KEY_ERROR_CODE_OBJID, new ErrorCodeModel().findByErrorCode(excCode).getObjid());
							othrIndex++;
						}
						break; // othr hatasında döngüden çık
					}
					else if (checkResultStatus.equals(KSPConstants.BISTECH_SAFE)) {
						errNsdDtlMap.put(PARAM_KEY_SAFE_LIST, safeIndex, PARAM_KEY_OBJID, bistechDtlMsg.getObjid());
						errNsdDtlMap.put(PARAM_KEY_SAFE_LIST, safeIndex, PARAM_KEY_ERROR_CODE_OBJID, new ErrorCodeModel().findByErrorCode(excCode).getObjid());
						safeIndex++;
					}
					else {
						errNsdDtlMap.put(PARAM_KEY_NDEF_LIST, ndefIndex, PARAM_KEY_OBJID, bistechDtlMsg.getObjid());
						errNsdDtlMap.put(PARAM_KEY_NDEF_LIST, ndefIndex, PARAM_KEY_ERROR_CODE_OBJID, new ErrorCodeModel().findByErrorCode(excCode).getObjid());
						ndefIndex++;
					}
				}
				session.flush();
			}

			if (othrIndex > 0 || safeIndex > 0 || ndefIndex > 0)
				throw new KSPException(ErrorConstants.SV91_errorCode, "Zincir işleminde hata alındı.");

		}
		catch (Exception e) {

			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	/**
	 * @serviceName : SV_SV100_UPDATE_NASDAQ_CHAIN Zincir mesajını update eden servis
	 * @param
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.SV_SV100_MAKE_BISTECH_ERROR_NOTIF)
	public SP makeBistechErrorNotif(SP spIn) throws KSPException {

		Session session = null;
		BistechMsgDetails nsdMsgDtl = null;

		try {

			session = HibernateUtil.getSession();

			SP spNotif = new SP();
			spNotif.put("TYPE", KSPConstants.SARTLI_VIRMAN);
			spNotif.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spNotif.put("NOTIF_NSD_TIME", new MKKDateTime(false).toTimeString());
			spNotif.put("NOTIF_NSD_DATE", new MKKDateTime(true).toDateString());
			spNotif.put("MKK_BIC_CODE", DVPUtil.getMbrBicCode(KSPConstants.MKK_CODE));

			if (spIn.getSize("OTHR_LIST") > 0) {

				for (int k = 0; k < spIn.getSize("OTHR_LIST"); k++) {

					nsdMsgDtl = session.get(BistechMsgDetails.class, spIn.getAsString("OTHR_LIST", k, "OBJID"));

					if (CacheHelper.getCacheByOid(nsdMsgDtl.getMsgFunctionOid(), MsgFunction.class).getMsgFunction().equals(DVPConstants.PURPOSE_REALIZE_CHAIN_BISTECH)) {
						spIn.remove("PURPOSE");
						spIn.put("PURPOSE", DVPConstants.PURPOSE_CANCEL_CHAIN_BISTECH);
						cancelChainBistech(spIn, nsdMsgDtl);
					}

					nsdMsgDtl.setErrorCodeOid(spIn.getAsString("OTHR_LIST", k, "ERROR_CODE_OBJID"));
					nsdMsgDtl.setChainStatus(KSPConstants.OP_STAT_IPTAL);
					session.update(nsdMsgDtl);

					spNotif.put("OTHR", KSPConstants.BISTECH_OTHR);
					spNotif.put("PURPOSE", DVPConstants.PURPOSE_PROCESS_ERROR_CHAIN_BISTECH);
					spNotif.put("BLOCKAGE_TX_ID", nsdMsgDtl.getTxId());
					spNotif.put("MKK_INST_SENDER_REF", nsdMsgDtl.getSenderRef());
					spNotif.put("MKK_INST_ADD_DEF_CODE", nsdMsgDtl.getAddDefCode());
					DVPUtil.makeNotification(CacheUtil.getErrorCodeByOid(nsdMsgDtl.getErrorCodeOid()).getErrorCode(), spNotif);
				}

			}
			else {

				for (int k = 0; k < spIn.getSize("SAFE_LIST"); k++) {

					nsdMsgDtl = session.get(BistechMsgDetails.class, spIn.getAsString("SAFE_LIST", k, "OBJID"));

					nsdMsgDtl.setErrorCodeOid(spIn.getAsString("SAFE_LIST", k, "ERROR_CODE_OBJID"));
					nsdMsgDtl.setChainStatus(KSPConstants.OP_STAT_IPTAL);
					session.update(nsdMsgDtl);

					spNotif.put("SAFE", KSPConstants.BISTECH_SAFE);
					spNotif.put("PURPOSE", DVPConstants.PURPOSE_PROCESS_ERROR_CHAIN_BISTECH);
					spNotif.put("BLOCKAGE_TX_ID", nsdMsgDtl.getTxId());
					spNotif.put("MKK_INST_SENDER_REF", nsdMsgDtl.getSenderRef());
					spNotif.put("MKK_INST_ADD_DEF_CODE", nsdMsgDtl.getAddDefCode());
					DVPUtil.makeNotification(CacheUtil.getErrorCodeByOid(nsdMsgDtl.getErrorCodeOid()).getErrorCode(), spNotif);
				}

				for (int k = 0; k < spIn.getSize("NDEF_LIST"); k++) {

					nsdMsgDtl = session.get(BistechMsgDetails.class, spIn.getAsString("NDEF_LIST", k, "OBJID"));

					nsdMsgDtl.setErrorCodeOid(spIn.getAsString("NDEF_LIST", k, "ERROR_CODE_OBJID"));
					nsdMsgDtl.setChainStatus(KSPConstants.OP_STAT_SILME_IPTAL);
					session.update(nsdMsgDtl);

					spNotif.put("NDEF", KSPConstants.BISTECH_NOTDEFINED);
					spNotif.put("PURPOSE", DVPConstants.PURPOSE_PROCESS_ERROR_CHAIN_BISTECH_NDEF);
					spNotif.put("BLOCKAGE_TX_ID", nsdMsgDtl.getTxId());
					spNotif.put("MKK_INST_SENDER_REF", nsdMsgDtl.getSenderRef());
					spNotif.put("MKK_INST_ADD_DEF_CODE", nsdMsgDtl.getAddDefCode());
					DVPUtil.makeNotification(CacheUtil.getErrorCodeByOid(nsdMsgDtl.getErrorCodeOid()).getErrorCode(), spNotif);
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		session.flush();

		return new SP();
	}

	private static boolean makeChainBistech(SP spIn, BistechMsgDetails bistechDtlMsg, boolean createInstForCommMbrBlkj) throws KSPException {

		Session session = null;

		try {

			session = HibernateUtil.getSession();

			DVPContract dvpCon = new DVPContract();
			dvpCon.setSdrMbrIdOid(new MemberModel().findByMbrId(bistechDtlMsg.getSdrMbr()).getObjid());
			dvpCon.setSdrAccIdOid(DVPUtil.getAccountOid(bistechDtlMsg.getSdrMbr(), bistechDtlMsg.getSdrAcc()));
			dvpCon.setSdrSubAccNoOid(DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST));
			dvpCon.setRcvMbrIdOid(new MemberModel().findByMbrId(bistechDtlMsg.getRcvMbr()).getObjid());
			dvpCon.setRcvAccIdOid(DVPUtil.getAccountOid(bistechDtlMsg.getRcvMbr(), bistechDtlMsg.getRcvAcc()));
			dvpCon.setRcvSubAccNoOid(DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST));
			dvpCon.setIsinMicOid(DVPUtil.getIsinMicOid(bistechDtlMsg.getIsin(), ""));
			dvpCon.setAddDefCodeOid(new SecAdditionalDefModel()
					.findByAddDefCode(bistechDtlMsg.getAddDefCode() != null ? bistechDtlMsg.getAddDefCode() : KSPConstants.ADD_DEF_CODE_A).getObjid());
			dvpCon.setValorDate(MKKDateTimeUtil.formatAsMKKDate(bistechDtlMsg.getValorDate()));
			dvpCon.setDvpContractNo(bistechDtlMsg.getDvpContractno());
			dvpCon.setDvpAmount(bistechDtlMsg.getDvpAmount());
			dvpCon.setDvpOpStat(KSPConstants.DVP_OPSTAT_KABULONAY);
			dvpCon.setDvpSource(KSPConstants.DVP_SOURCE_TAKASBANK);
			dvpCon.setAmount(new BigDecimal(0));
			dvpCon.setTransAmount(new BigDecimal(0));
			dvpCon.setCashAmount(bistechDtlMsg.getCashAmount());
			dvpCon.setIsPieceBlockage(bistechDtlMsg.getPartial());
			dvpCon.setBlockageTxId(bistechDtlMsg.getTxId());
			dvpCon.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			dvpCon.setMsgSeqNo(new BigDecimal(bistechDtlMsg.getDvpContractno()));
			session.save(dvpCon);

			DVPChainedContract dvpcc = new DVPChainedContract();
			dvpcc.setChainNo(bistechDtlMsg.getPoolId());
			dvpcc.setDvpContractNoOid(dvpCon.getObjid());
			dvpcc.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			dvpcc.setMsgSeqNo(new BigDecimal(spIn.getAsString("ORDER_INDEX")));
			dvpcc.setOpStat((bistechDtlMsg.getChainNetAmount().compareTo(new BigDecimal(0)) < 0
					&& bistechDtlMsg.getDefMemberId().equals(bistechDtlMsg.getSdrMbr())) ? KSPConstants.DVP_OPSTAT_GIRIS
							: KSPConstants.DVP_OPSTAT_KABULONAY);
			dvpcc.setValorDate(MKKDateTimeUtil.formatAsMKKDate(bistechDtlMsg.getValorDate()));
			dvpcc.setChDebitAmount(bistechDtlMsg.getDvpAmount());
			dvpcc.setDefMbrIdOid(new MemberModel().findByMbrId(bistechDtlMsg.getDefMemberId()) != null ? new MemberModel().findByMbrId(bistechDtlMsg.getDefMemberId()).getObjid() : "");
			dvpcc.setDefAccNoOid(DVPUtil.getAccountOid(bistechDtlMsg.getDefMemberId(), spIn.getAsString("COMMON_ACCOUNT")));
			dvpcc.setNetAmount(bistechDtlMsg.getChainNetAmount());
			session.save(dvpcc);
			session.flush();

			if (bistechDtlMsg.getDefMemberId().equals(bistechDtlMsg.getSdrMbr())) { // ortak
																					// üye

				if (dvpcc.getNetAmount().compareTo(new BigDecimal(0)) < 0 && createInstForCommMbrBlkj) { // amount
																											// eksi

					createInstForCommMbrBlkj = false;

					DVPUtil.createInstruction(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID").toString(),
							Integer.parseInt(dvpCon.getMsgSeqNo().toString()),
							new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_ZINCIR_SOZLESME).getObjid(),
							dvpcc.getNetAmount().multiply(new BigDecimal("-1")),
							dvpCon.getValorDate(),
							((MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(dvpCon.getValorDate()))) ? "090000" : new MKKDateTime(false).toTimeString()),
							dvpCon.getValorDate(),
							dvpCon.getSdrMbrIdOid(),
							dvpCon.getSdrMbrIdOid(),
							dvpCon.getSdrAccIdOid(),
							dvpCon.getSdrAccIdOid(),
							DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST),
							DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ),
							dvpCon.getIsinMicOid(),
							dvpCon.getAddDefCodeOid(),
							dvpCon.getMsgIdOid(),
							dvpCon.getDvpContractNo(),
							KSPConstants.ILK_GIRIS, dvpCon.getIsPieceBlockage());
				}
				else if (dvpcc.getNetAmount().compareTo(new BigDecimal(0)) >= 0) { // amount
																					// sıfır
																					// ve
																					// artı

					SP spNotif = new SP();
					spNotif.putAll(spIn);
					spNotif.put("TYPE", KSPConstants.SARTLI_VIRMAN);
					spNotif.put("MSG_FUNCTION", KSPConstants.PURPOSE_SVZBL_DEF_NOTIF);
					spNotif.put("PURPOSE", KSPConstants.PURPOSE_SVZBL_DEF_NOTIF);
					spNotif.put("NOTIF_NSD_TIME", new MKKDateTime(false).toTimeString());
					spNotif.put("NOTIF_NSD_DATE", new MKKDateTime(true).toDateString());
					spNotif.put("CREATION_TIME", new MKKDateTime(false).toTimeString());
					spNotif.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
					spNotif.put("MKK_BIC_CODE", DVPUtil.getMbrBicCode(KSPConstants.MKK_CODE));
					spNotif.put("BLOCKAGE_TX_ID", dvpCon.getBlockageTxId());
					spNotif.put("CANCEL_TX_ID", dvpCon.getCancelTxId());
					spNotif.put("MKK_INST_SENDER_REF", bistechDtlMsg.getSenderRef());
					spNotif.put("MKK_INST_ADD_DEF_CODE", bistechDtlMsg.getAddDefCode());
					spNotif.put("PARTIAL", KSPConstants.HAYIR);
					spNotif.put("ORDER_INDEX", spIn.getAsString("ORDER_INDEX"));
					spNotif.put("MKK_INST_TRANSFER_AMOUNT", dvpcc.getNetAmount().multiply(new BigDecimal("-1")));
					spNotif.put("MKK_INST_ISIN", DVPUtil.getIsinMicFromOid(dvpCon.getIsinMicOid()).getAsString("ISIN"));
					spNotif.put("DVP_AMOUNT", dvpCon.getDvpAmount());
					spNotif.put("ERROR_CODE", ErrorConstants._0000_errorCode);
					spNotif.remove("MSG_FUNCTION_OID");

					DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spNotif);
				}
			}
			else { // ortak üye değil

				DVPUtil.createInstruction(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID").toString(),
						Integer.parseInt(dvpCon.getMsgSeqNo().toString()),
						new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI).getObjid(),
						dvpCon.getDvpAmount(),
						dvpCon.getValorDate(),
						((MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(dvpCon.getValorDate()))) ? "090000" : new MKKDateTime(false).toTimeString()),
						dvpCon.getValorDate(),
						dvpCon.getSdrMbrIdOid(),
						dvpCon.getSdrMbrIdOid(),
						dvpCon.getSdrAccIdOid(),
						dvpCon.getSdrAccIdOid(),
						DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST),
						DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ),
						dvpCon.getIsinMicOid(),
						dvpCon.getAddDefCodeOid(),
						dvpCon.getMsgIdOid(),
						dvpCon.getDvpContractNo(),
						KSPConstants.ILK_GIRIS, dvpCon.getIsPieceBlockage());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return createInstForCommMbrBlkj;
	}

	private static boolean realizeChainBistech(SP spIn, BistechMsgDetails bistechDtlMsg, boolean createInstForCommMbrRlz) throws KSPException {
		String logPrefix = "realizeChainBistech >> bistechDtlMsgOid: " + bistechDtlMsg.getObjid() + ", DvpContractno: " + bistechDtlMsg.getDvpContractno();
		try {
			Session session = HibernateUtil.getSession();
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + " işlenmeye başlamıştır.");

			DVPContract dvpCon = DVPUtil.getDVPContractByContractNoWithoutSLStat(bistechDtlMsg.getDvpContractno());
			BigDecimal dvpAmount = dvpCon.getDvpAmount();

			dvpCon.setRealizeTxId(bistechDtlMsg.getTxId());
			dvpCon.setDvpOpStat(KSPConstants.ORDER_STATUE_ACCEPT_COMPLETED);
			session.update(dvpCon);

			DVPChainedContract dvpcc = DVPUtil.getDVPChainedContractsByContractOid(dvpCon.getObjid());
			
			dvpcc.setOpStat(KSPConstants.ORDER_STATUE_ACCEPT_COMPLETED);
			session.update(dvpcc);
			session.flush();

			BigDecimal commAmount;
			if (dvpcc.getNetAmount().compareTo(new BigDecimal(0)) < 0)
				commAmount = new BigDecimal(spIn.getAsString("SENDER_TOTAL_AMOUNT")).subtract(dvpcc.getNetAmount().multiply(new BigDecimal("-1")));
			else
				commAmount = new BigDecimal(spIn.getAsString("SENDER_TOTAL_AMOUNT"));

			if (bistechDtlMsg.getDefMemberId().equals(bistechDtlMsg.getSdrMbr()) && createInstForCommMbrRlz) { // ortak üye
				createInstForCommMbrRlz = false;

				MkkLogger.log(MkkLevel.INFO, logPrefix + " ortak üye için talimat olusturuluyor >> senderMemberOid:" + dvpCon.getSdrMbrIdOid() + ", senderAccIdOid:" + dvpCon.getSdrAccIdOid()
				        + ", isinMicOid: " + dvpCon.getIsinMicOid() + ", amount: " + commAmount);
				
				DVPUtil.createInstruction(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"),
						Integer.parseInt(dvpCon.getMsgSeqNo().toString()),
						new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI).getObjid(),
						commAmount,
						commAmount,
						dvpCon.getValorDate(),
						((MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(dvpCon.getValorDate()))) ? "090000" : new MKKDateTime(false).toTimeString()),
						dvpCon.getValorDate(),
						dvpCon.getSdrMbrIdOid(),
						dvpCon.getSdrMbrIdOid(),
						dvpCon.getSdrAccIdOid(),
						dvpCon.getSdrAccIdOid(),
						DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST),
						DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ),
						dvpCon.getIsinMicOid(),
						dvpCon.getAddDefCodeOid(),
						dvpCon.getMsgIdOid(),
						dvpCon.getDvpContractNo(),
						KSPConstants.ANLIK, dvpCon.getIsPieceBlockage());
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + " için talimat olusturuluyor >> senderMemberOid:" + dvpCon.getSdrMbrIdOid() + ", receiverMemberOid:" + dvpCon.getRcvMbrIdOid()
			        + ", senderAccIdOid:" + dvpCon.getSdrAccIdOid() + ", receiverAccIdOid: " + dvpCon.getRcvAccIdOid() + ", isinMicOid: " + dvpCon.getIsinMicOid() + ", amount: " + dvpAmount);

			DVPUtil.createInstruction(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"),
					Integer.parseInt(dvpCon.getMsgSeqNo().toString()),
					new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI).getObjid(),
					dvpAmount,
					dvpCon.getValorDate(),
					((MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(dvpCon.getValorDate()))) ? "090000" : new MKKDateTime(false).toTimeString()),
					dvpCon.getValorDate(),
					dvpCon.getSdrMbrIdOid(),
					dvpCon.getRcvMbrIdOid(),
					dvpCon.getSdrAccIdOid(),
					dvpCon.getRcvAccIdOid(),
					DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ),
					DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					dvpCon.getIsinMicOid(),
					dvpCon.getAddDefCodeOid(),
					dvpCon.getMsgIdOid(),
					dvpCon.getDvpContractNo(),
					KSPConstants.ANLIK, dvpCon.getIsPieceBlockage());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " için hata alınmıştır !!", e);
			ExceptionHandler.throwException(e);
		}

		return createInstForCommMbrRlz;
		
	}

	private static void cancelChainBistech(SP spIn, BistechMsgDetails bistechDtlMsg) throws KSPException {
		BigDecimal amount = null;
		String instCodeOid = "";
		String logPrefix = "cancelChainBistech >> bistechDtlMsgOid: " + bistechDtlMsg.getObjid() + ", RelTxId: " + bistechDtlMsg.getRelTxId();
		try {

			Session session = HibernateUtil.getSession();

			MkkLogger.log(MkkLevel.INFO, logPrefix + " işlenmeye başlamıştır.");					
					
			DVPContract dvpCon = DVPUtil.getDVPContractByBlokageTxId(bistechDtlMsg.getRelTxId(), "");
			dvpCon.setCancelTxId(bistechDtlMsg.getTxId());
			dvpCon.setDvpOpStat(KSPConstants.DVP_OPSTAT_SILINDI);
			session.update(dvpCon);

			DVPChainedContract dvpcc = DVPUtil.getDVPChainedContractsByContractOid(dvpCon.getObjid());
			dvpcc.setOpStat(KSPConstants.ORDER_STATUE_CANCEL);
			session.update(dvpcc);
			session.flush();

			List<String> instList = DVPUtil.findInstructionByMsgOidAndSeqNo(dvpcc.getMsgIdOid(), dvpCon.getDvpContractNo().toString());

			if (instList.size() > 0) {

				Instruction inst = session.get(Instruction.class, (String) instList.get(0));
				DVPUtil.cancelInstruction(inst.getObjid(), KSPConstants.KALAN_IPTAL, dvpCon.getMsgIdOid());
				amount = inst.getAmount().subtract(inst.getRemainder()); // Geri
																			// alınacak
																			// miktar
																			// hesaplanır.
																			// Sözleşme
																			// miktarı-Gerçekleşen
																			// sözleşme
																			// miktarı

				if (CacheHelper.getCacheByOid(inst.getInstCodeOid(), InstructionCode.class).getInstCode().equals(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI)) {
					instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ_IPTAL_TALIMATI).getObjid();
				}
				else {
					instCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_ZINCIR_IPTAL_TALIMATI).getObjid();
				}

				if (amount.compareTo(new BigDecimal(0)) == 1) {

					SP sblkBalanceSP = DVPUtil.findBalance(dvpCon.getSdrAccIdOid(), DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ), dvpCon.getIsinMicOid(),
							dvpCon.getAddDefCodeOid());

					if (sblkBalanceSP.existsKey("OID")) {
						BigDecimal sblkBalance = sblkBalanceSP.get("BALANCE").toBigDecimal();

						if (sblkBalance.compareTo(amount) == -1)
							amount = sblkBalance;

						MkkLogger.log(MkkLevel.INFO, logPrefix + " talimat olusturuluyor >> senderMemberOid:" + dvpCon.getSdrMbrIdOid() + ", senderAccIdOid:" + dvpCon.getSdrAccIdOid()
						        + ", isinMicOid: " + dvpCon.getIsinMicOid() + ", amount: " + amount);
						
						DVPUtil.createInstruction(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID").toString(),
								Integer.parseInt(dvpCon.getMsgSeqNo().toString()),
								instCodeOid,
								amount,
								new MKKDateTime(true).toDateString(),
								((MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(dvpCon.getValorDate()))) ? "090000" : new MKKDateTime(false).toTimeString()),
								new MKKDateTime(true).toDateString(),
								dvpCon.getSdrMbrIdOid(),
								dvpCon.getSdrMbrIdOid(),
								dvpCon.getSdrAccIdOid(),
								dvpCon.getSdrAccIdOid(),
								DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ),
								DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST),
								dvpCon.getIsinMicOid(),
								dvpCon.getAddDefCodeOid(),
								dvpCon.getMsgIdOid(),
								dvpCon.getDvpContractNo(),
								KSPConstants.ANLIK, KSPConstants.INST_NOT_PIECED);
						
						
					}
				}
			}
			
			

			SP spNotif = new SP();
			spNotif.putAll(spIn);
			spNotif.put("TYPE", KSPConstants.SARTLI_VIRMAN);
			spNotif.put("PURPOSE", DVPConstants.PURPOSE_CANCEL_CHAIN_BISTECH);
			spNotif.put("NOTIF_NSD_TIME", new MKKDateTime(false).toTimeString());
			spNotif.put("NOTIF_NSD_DATE", new MKKDateTime(true).toDateString());
			spNotif.put("CREATION_TIME", new MKKDateTime(false).toTimeString());
			spNotif.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			spNotif.put("MKK_BIC_CODE", DVPUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			spNotif.put("BLOCKAGE_TX_ID", dvpCon.getBlockageTxId());
			spNotif.put("CANCEL_TX_ID", dvpCon.getCancelTxId());
			spNotif.put("MKK_INST_SENDER_REF", bistechDtlMsg.getSenderRef());
			spNotif.put("MKK_INST_ADD_DEF_CODE", bistechDtlMsg.getAddDefCode());
			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spNotif);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " için hata alınmıştır !!", e);
			ExceptionHandler.throwException(e);
		}
	}

	private static HashMap<String, String> findCommonMemberAndAccount(List<?> nsdDtlListPrcs) {

		BigDecimal senderTotalAmount = new BigDecimal("0");
		BistechMsgDetails nsdqDtlMsg = null;
		HashMap<String, String> commonMap = new HashMap<String, String>();

		for (int i = 0; i < nsdDtlListPrcs.size(); i++) {
			nsdqDtlMsg = (BistechMsgDetails) nsdDtlListPrcs.get(i);

			if (nsdqDtlMsg.getDefMemberId().equals(nsdqDtlMsg.getSdrMbr())) {
				commonMap.put("COMMON_MEMBER", nsdqDtlMsg.getSdrMbr());
				commonMap.put("COMMON_ACCOUNT", nsdqDtlMsg.getSdrAcc());
				senderTotalAmount = senderTotalAmount.add(nsdqDtlMsg.getDvpAmount());
			}
		}

		commonMap.put("SENDER_TOTAL_AMOUNT", senderTotalAmount.toString());

		return commonMap;
	}

	private static void checkBistechMsgForOtherSafeControls(SP spIn, BistechMsgDetails nsdqDtlMsg) throws KSPException {

		try {

			Session session = HibernateUtil.getSession();

			String userType = DVPUtil.getUserType(spIn.getAsString("SENDER"));

			DVPUtil.validateIsinMic(userType, KSPConstants.SARTLI_VIRMAN, CacheHelper.getCacheByOid(nsdqDtlMsg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction(), "", nsdqDtlMsg.getIsin());
			DVPUtil.accountIsDortmant(nsdqDtlMsg.getRcvMbr(), nsdqDtlMsg.getRcvAcc(), ""); // Y004
			DVPUtil.accountIsDortmant(nsdqDtlMsg.getSdrMbr(), nsdqDtlMsg.getSdrAcc(), ""); // Y004 = Y183
			DVPUtil.validateMember(userType, nsdqDtlMsg.getSdrMbr(), KSPConstants.SARTLI_VIRMAN, CacheHelper.getCacheByOid(nsdqDtlMsg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction(), "", KSPConstants.SENDER);
			DVPUtil.validateMember(userType, nsdqDtlMsg.getRcvMbr(), KSPConstants.SARTLI_VIRMAN, CacheHelper.getCacheByOid(nsdqDtlMsg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction(), "", KSPConstants.RECEIVER);

			if (StringUtils.equals(new MemberModel().findByMbrId(nsdqDtlMsg.getSdrMbr()).getDvpCapable(), KSPConstants.EVET))
				throw new KSPException(ErrorConstants.SV01_errorCode, nsdqDtlMsg.getSdrMbr() + " kodlu üye şartlı virman yapamaz.");

			if (StringUtils.equals(new MemberModel().findByMbrId(nsdqDtlMsg.getRcvMbr()).getDvpCapable(), KSPConstants.EVET))
				throw new KSPException(ErrorConstants.SV01_errorCode, nsdqDtlMsg.getRcvMbr() + " kodlu üye şartlı virman yapamaz.");

			if (new SecAdditionalDefModel().findByAddDefCode(nsdqDtlMsg.getAddDefCode()) == null)
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { nsdqDtlMsg.getAddDefCode() });

			ArrayList<DVPChainedContract> dvpccList = DVPUtil.getDVPChainedContractsByRefNo(new MKKDateTime(nsdqDtlMsg.getValorDate()).toString(),String.valueOf(nsdqDtlMsg.getPoolId()), KSPConstants.ORDER_STATUE_CANCEL, spIn.getAsString("ORDER_INDEX"));	
			if (!dvpccList.isEmpty() && CacheHelper.getCacheByOid(nsdqDtlMsg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction().equals(DVPConstants.PURPOSE_MAKE_CHAIN_BISTECH))
				throw new KSPException(ErrorConstants.SV41_errorCode, "Valör tarihi+zincir referans numarası unique olmalıdır.");

			if ((nsdqDtlMsg.getSdrMbr().equals(nsdqDtlMsg.getRcvMbr()) && nsdqDtlMsg.getSdrAcc().equals(nsdqDtlMsg.getRcvAcc())) || nsdqDtlMsg.getSdrMbr().equals(nsdqDtlMsg.getRcvMbr()))
				throw new KSPException(ErrorConstants.SV58_errorCode, "Zincire konu olan sözleşmede gönderen ve alan üye aynı olmamalıdır");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(nsdqDtlMsg.getValorDate()), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T094_errorCode, "Valör Tarihi Güncel Tarih olmalıdır.");

			if (nsdqDtlMsg.getDvpContractno() == null || nsdqDtlMsg.getPoolId() == null || nsdqDtlMsg.getDvpAmount() == null || nsdqDtlMsg.getChainNetAmount() == null)
				throw new KSPException(ErrorConstants.SV80_errorCode, "DvpContractno, PoolId, DvpAmount ve ChainNetAmount alanları boş olmamalıdır.");

			if (DVPUtil.getDVPContractByContractNoWithoutSLStat(nsdqDtlMsg.getDvpContractno()) == null
					&& CacheHelper.getCacheByOid(nsdqDtlMsg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction().equals(DVPConstants.PURPOSE_REALIZE_CHAIN_BISTECH))
				throw new KSPException(ErrorConstants.SV37_errorCode, "Girilen sözleşme numarası sistemde tanımlı olmalıdır");

			if (CacheHelper.getCacheByOid(nsdqDtlMsg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction().equals(DVPConstants.PURPOSE_MAKE_CHAIN_BISTECH)
					&& DVPUtil.getDVPContractByContractNoWithoutSLStat(nsdqDtlMsg.getDvpContractno()) != null)
				throw new KSPException(ErrorConstants.SV44_errorCode, "Sözleşme numarası daha önce kullanılmamış olmalıdır");

			if (CacheHelper.getCacheByOid(nsdqDtlMsg.getMsgFunctionOid(), MsgFunction.class).getMsgFunction().equals(DVPConstants.PURPOSE_MAKE_CHAIN_BISTECH)
					&& !nsdqDtlMsg.getRcvMbr().equals(nsdqDtlMsg.getDefMemberId()) && !nsdqDtlMsg.getSdrMbr().equals(nsdqDtlMsg.getDefMemberId()))
				throw new KSPException(ErrorConstants.SV28_errorCode, "Zincir kuran üye kodu, şartlı virman sözleşme numaralarında yer alan kıymet gönderen veya kıymet alan üye kodundan biri olmalıdır");

			MsgFunction mf = session.get(MsgFunction.class, nsdqDtlMsg.getMsgFunctionOid());
			
			if (StringUtils.equals(DVPConstants.PURPOSE_REALIZE_CHAIN_BISTECH, mf.getMsgFunction())) {
				DVPUtil.validateAccountY078(userType, KSPConstants.SARTLI_VIRMAN, "", nsdqDtlMsg.getSdrMbr(), nsdqDtlMsg.getSdrAcc(), KSPConstants.SENDER, ErrorConstants.Y078_errorCode);
				DVPUtil.validateAccountY078(userType, KSPConstants.SARTLI_VIRMAN, "", nsdqDtlMsg.getRcvMbr(), nsdqDtlMsg.getRcvAcc(), KSPConstants.RECEIVER, ErrorConstants.Y180_errorCode);
			}
			else {
				DVPUtil.validateAccount(userType, KSPConstants.SARTLI_VIRMAN, "", nsdqDtlMsg.getSdrMbr(), nsdqDtlMsg.getSdrAcc(), KSPConstants.SENDER);
				DVPUtil.validateAccount(userType, KSPConstants.SARTLI_VIRMAN, "", nsdqDtlMsg.getRcvMbr(), nsdqDtlMsg.getRcvAcc(), KSPConstants.RECEIVER);
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}