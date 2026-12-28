package tr.com.mkk.ksp.dvpe.internal;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.fop.orm.FopOrderLog;
import tr.com.mkk.ksp.instruction.orm.Instruction;

public class DVPEUtil {

	public static FopOrder getFopMatchItem(FopOrder fopOrder) throws KSPException {
		FopOrder matchFo = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			        "select fo from FopOrder fo where fo.sdrMbrIdOid = :sdrMbrIdOid and fo.isinMicOid = :isinMicOid and fo.addDefCodeOid = :addDefCodeOid and fo.currCodeOid = :currCodeOid "
			                +
			                " and ((fo.transferAmount = :transferAmount and fo.cashAmount = :cashAmount ) or (fo.transferAmount = :transferAmount and ABS(fo.cashAmount - :cashAmount) <= 10 and fo.tlrnFlag ='E' and 'E' = :tlrnFlag ) ) and fo.rcvMbrIdOid = :rcvMbrIdOid and fo.rcvInvAccOid = :rcvInvAccOid "
			                +
			                " and fo.valorDate = :valorDate and ((fo.sdrInvAccOid is not null and fo.sdrInvAccOid = :sdrInvAccOid and :sdrInvAccOid is not null) "
			                +
			                " or fo.sdrInvAccOid is null or :sdrInvAccOid is  null) and fo.fopMsgType in ('B','S') and fo.fopMsgType != :fopMsgType  and fo.fopType = :fopType and trunc(fo.valorDate) >= :today ");

			query.setParameter("sdrMbrIdOid", fopOrder.getSdrMbrIdOid());
			query.setParameter("isinMicOid", fopOrder.getIsinMicOid());
			query.setParameter("addDefCodeOid", fopOrder.getAddDefCodeOid());
			query.setParameter("currCodeOid", fopOrder.getCurrCodeOid());
			query.setParameter("transferAmount", fopOrder.getTransferAmount());
			query.setParameter("cashAmount", fopOrder.getCashAmount());
			query.setParameter("tlrnFlag", fopOrder.getTlrnFlag());
			query.setParameter("rcvMbrIdOid", fopOrder.getRcvMbrIdOid());
			query.setParameter("rcvInvAccOid", fopOrder.getRcvInvAccOid());
			query.setParameter("valorDate", fopOrder.getValorDate());
			query.setParameter("sdrInvAccOid", fopOrder.getSdrInvAccOid());
			query.setParameter("fopMsgType", fopOrder.getFopMsgType());
			query.setParameter("fopType", KSPConstants.FOP_TYPE_UNMATCH);
			query.setParameter("today", new MKKDateTime(true).getTime());

			List list = query.list();

			if (!list.isEmpty()) {
				matchFo = (FopOrder) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return matchFo;
	}

	public static void insertLog(String msgIdOid, FopOrder fopOrder, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			FopOrderLog fLog = new FopOrderLog();
			fLog.setAcceptMsgIdOid(fopOrder.getMsgIdOid());
			fLog.setAddDefCodeOid(fopOrder.getAddDefCodeOid());
			fLog.setErrorCodeOid(fopOrder.getErrorCodeOid());
			fLog.setFopMsgType(fopOrder.getFopMsgType());
			fLog.setIsinMicOid(fopOrder.getIsinMicOid());
			fLog.setLatestExpiryDate(fopOrder.getLatestExpiryDate());
			fLog.setMemberPriority(fopOrder.getMemberPriority());
			fLog.setMsgIdOid(msgIdOid);
			fLog.setOpStat(opStat);
			fLog.setOrderSeqNo(fopOrder.getOrderSeqNo());
			fLog.setPieceTransfer(fopOrder.getPieceTransfer());
			fLog.setPurchasingCost(fopOrder.getPurchasingCost());
			fLog.setPurchasingDate(fopOrder.getPurchasingDate());
			fLog.setRcvInvAccOid(fopOrder.getRcvInvAccOid());
			fLog.setRcvInvSubAccOid(fopOrder.getRcvInvSubAccOid());
			fLog.setRcvMbrIdOid(fopOrder.getRcvMbrIdOid());
			fLog.setSdrInvAccOid(fopOrder.getSdrInvAccOid());
			fLog.setSdrInvRef(fopOrder.getSdrInvRef());
			fLog.setSdrInvSubAccOid(fopOrder.getSdrInvSubAccOid());
			fLog.setSdrInvTaxNo(fopOrder.getSdrInvTaxNo());
			fLog.setSdrMbrIdOid(fopOrder.getSdrMbrIdOid());
			fLog.setValorDate(fopOrder.getValorDate());
			fLog.setTaxRate(fopOrder.getTaxRate());
			fLog.setTradeDate(fopOrder.getTradeDate());
			fLog.setTransferAmount(fopOrder.getTransferAmount());
			fLog.setFopMsgRef(fopOrder.getFopMsgRef());
			fLog.setAcceptMsgIdOid(" ");
			fLog.setPlaceOfSettlExt(fopOrder.getPlaceOfSettlExt());
			fLog.setFop95P(fopOrder.getFop95P());
			fLog.setFop97A(fopOrder.getFop97A());
			fLog.setIntExtFlag(fopOrder.getIntExtFlag());
			fLog.setCashAmount(fopOrder.getCashAmount());
			fLog.setTlrnFlag(fopOrder.getTlrnFlag());
			fLog.setCurrCodeOid(fopOrder.getCurrCodeOid());
			fLog.setExpl(fopOrder.getExpl());
			fLog.setSveDtlOid(fopOrder.getSveDtlOid());
			fLog.setFopType(fopOrder.getFopType());
			session.save(fLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static FopNotifParam findFopNotifParam(String mbrIdOid) throws KSPException {
		FopNotifParam fnp = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fnp from FopNotifParam fnp where fnp.mbrIdOid=:mbrIdOid ");
			query.setParameter("mbrIdOid", mbrIdOid);
			List list = query.list();
			if (!list.isEmpty())
				fnp = (FopNotifParam) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fnp;
	}

	public static String getMbrBicCode(String mbrIdOid, String cbFlag) throws KSPException {
		String bicCode = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List list = query.list();
			if (!list.isEmpty())
				bicCode = (String) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return bicCode;
	}

	public static FopMatchedOrder getFopMatchedOrderWithFopOrderOid(String fopOrderOid) throws KSPException {
		FopMatchedOrder fmo = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fmo from FopMatchedOrder fmo " +
			        "where fmo.fopOrderOid=:fopOrderOid and fmo.opType =:opType");

			query.setParameter("fopOrderOid", fopOrderOid);
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);
			List list = query.list();

			if (list.size() > 0) {
				fmo = (FopMatchedOrder) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fmo;
	}

	public static SP createMessage(SP inSP, String type, String purpose, String user, String channel, String senderMember)
	        throws KSPException, CSException {

		SP message = new SP();
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", user);
		message.put("SENDER_MEMBER", senderMember);
		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", "");
		message.put("PURPOSE", purpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", type);
		message.put("MSG_CHANNEL", channel);

		if (inSP.existsAndNotBlank("CORE_RC")) { // SmartCard present
			message.put("XML", inSP.get("CORE_RC").toString());
			message.put("SIGN", inSP.get("CORE_SIGN").toString());
		}
		else {
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
		}

		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		return message.putAll(ServiceExecuter.executeInNewTx(message));

	}

	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP orderSP) throws KSPException {
		SP message = new SP();
		SP spout = null;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", orderSP.getAsString("USER_CODE"));
			message.put("MSG_TYPE", orderSP.getAsString("MSG_TYPE"));
			message.put("MSG_PURPOSE", orderSP.getAsString("MSG_PURPOSE"));
			// check the SmartCard ....
			if (orderSP.existsKey("MBR_ID_OID")) {
				message.put("MBR_ID_OID", orderSP.getAsString("MBR_ID_OID"));
			}
			else if (orderSP.existsKey("MBR_ID")) {
				message.put("MBR_ID", orderSP.getAsString("MBR_ID"));
			}
			spout = ServiceExecuter.execute(message);
			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan kıymet transfer etmeye yetkisi yok");
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static String getNewRef(String sequenceName) throws KSPException {
		String newRef = "";
		try {
			newRef = HibernateUtil.sequenceGenerator(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return newRef;
	}

	/**
	 * Bildirim sistemini çağırır.
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void call_NOTIFICATION(SP spin,
	        String orderIndex,
	        String errorCode,
	        String errorDescription) throws KSPException {

		SP spNotification = new SP();
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);
		spNotification.put("LOG_RELATED_MSG_ID", spin.getAsString("MESSAGE_ID"));
		spNotification.put("LOG_RELATED_MSG_SEQ_NO", orderIndex);
		try {
			if (errorCode.equals(ErrorConstants._0000_errorCode))
				ServiceExecuter.execute(spNotification);
			else
				ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static String getAddDefOid(String addDefCode) throws KSPException {
		SP senderMemberSP = new SP();
		SP secAddDefOutSP = null;
		senderMemberSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		senderMemberSP.put("ADD_DEF_CODE", addDefCode);

		secAddDefOutSP = ServiceExecuter.execute(senderMemberSP);

		if (secAddDefOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });
		}
		return secAddDefOutSP.getAsString("ADD_DEF_OID");
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP outSp = null;

		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrId))
				temp.put("MEMBER_ID", mbrId);
			else if (StringUtils.isNotEmpty(mbrOid))
				temp.put("OID", mbrOid);
			outSp = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
	

	public static String call_ACCOUNT_GET_MBRID_ACCNO(String mbrId, String accNo) throws KSPException {
		String accNoOid = "";
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_NO", accNo);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		accNoOid = mbrAccNoSp.isEmpty() ? "" : mbrAccNoSp.getAsString("ACC_OID");
		return accNoOid;
	}

	public static SP getIsinMicOid(String isin, String mic) throws KSPException {

		SP tmp = new SP();
		tmp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tmp.put("ISIN", isin);
		SP spOut = new SP();

		if (mic == null || "".equals(mic)) {
			tmp = ServiceExecuter.execute(tmp);
			if (!tmp.isEmpty()) {
				spOut.put("ISIN_MIC_OID", tmp.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
				spOut.put("MIC", tmp.getAsString("ISIN_MIC", 0, "MIC"));
				return spOut;
			}
		}
		else {
			tmp.put("MIC", mic);
			tmp = ServiceExecuter.execute(tmp);
			return tmp.isEmpty() ? null : tmp;
		}
		return spOut;
	}

	public static boolean isRefUsed(String islemReferansi) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session
			        .createQuery("select fo from FopOrder fo where fo.fopMsgRef=:ref and fo.fopType not in (:fopTypeCancelled, :fopTypeRejected) ");
			query.setParameter("ref", islemReferansi);
			query.setParameter("fopTypeCancelled", KSPConstants.FOP_TYPE_CANCEL);
			query.setParameter("fopTypeRejected", KSPConstants.FOP_TYPE_REJECTED);
			if (query.list().size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * Althesap kodunu bulmak için kullanılan servis.
	 * 
	 * @param subAccountCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_CODE(String subAccountCode) throws KSPException {
		SP subAccountSP = new SP();
		SP subAccountOutSP = null;
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccountCode);

		subAccountOutSP = ServiceExecuter.execute(subAccountSP);

		if (subAccountOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.Y001_errorCode, subAccountCode + " kodu ile tanımlı alt hesap türü bulunamadı.");
		}
		return subAccountOutSP;
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	public static String call_ACCOUNT_GET_MBR_ACCNO(String mbrId, String accOid) throws KSPException {
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_OID", accOid);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		return mbrAccNoSp.getAsString("ACC_NO");
	}





	public static SP call_GET_BANK(String bankCode, String bankCodeOid) throws KSPException {
		SP sdrBankSp = new SP();
		try {
			if (StringUtils.isNotBlank(bankCode))
				sdrBankSp.put("EFT_CODE", bankCode);
			else
				sdrBankSp.put("EFT_OID", bankCodeOid);
			sdrBankSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK);
			sdrBankSp = ServiceExecuter.execute(sdrBankSp);
			if (sdrBankSp.isEmpty())
				throw new KSPException(ErrorConstants.DB016_errorCode, "", new String[] { bankCode });
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sdrBankSp;
	}

	public static String call_GET_BANK_BRANCH_OID(String bankBranchCodeOid) throws KSPException {
		SP sdrBankBranchSp = new SP();
		sdrBankBranchSp.put("BANK_BRANCH_OID", bankBranchCodeOid);
		sdrBankBranchSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
		sdrBankBranchSp = ServiceExecuter.execute(sdrBankBranchSp);
		return sdrBankBranchSp.getAsString("BANK_BRANCH_CODE");
	}
	
	
	public static String call_GET_BANK_BRANCH(String bankCode, String bankBranchCode) throws KSPException {
		SP sdrBankBranchSp = new SP();
		sdrBankBranchSp.put("EFT_CODE", bankCode);
		sdrBankBranchSp.put("BRANCH_CODE", bankBranchCode);
		sdrBankBranchSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
		sdrBankBranchSp = ServiceExecuter.execute(sdrBankBranchSp);
		if (sdrBankBranchSp.isEmpty())
			throw new KSPException(ErrorConstants.DB017_errorCode, "");
		return sdrBankBranchSp.getAsString("BANK_BRANCH_OID");
	}

	public static SP getExecutedAmountOfInst(String fopOrderOid, String insCode) throws KSPException {

		SP spOut = new SP();
		String strSql = "";

		try {
			Session session = HibernateUtil.getSession();
			strSql = "select inst from FopMatchedOrder fmo, DVPContract dvp, Instruction inst, InstructionCode instCd " +
			        " where fmo.dvpContractOid = dvp.objid and inst.msgIdOid = dvp.msgIdOid and (fmo.fopOrderOid = :fopOrderOid1 or fmo.fopMatchedOrderOid = :fopOrderOid2 )"
			        +
			        " and instCd.objid = inst.instCodeOid and instCd.instCode =:instCode  ";

			Query<?> queryInst = session.createQuery(strSql);

			queryInst.setParameter("fopOrderOid1", fopOrderOid);
			queryInst.setParameter("fopOrderOid2", fopOrderOid);
			queryInst.setParameter("instCode", insCode);

			List listInst = queryInst.list();

			if (listInst.size() > 0) {
				Instruction inst = (Instruction) listInst.get(0);
				if (inst.getRemainder().compareTo(new BigDecimal("0")) == 0)
					spOut.put("EXECUTED", "ALL");
				else if (inst.getAmount().compareTo(inst.getRemainder()) == 0)
					spOut.put("EXECUTED", "NONE");
				else
					spOut.put("EXECUTED", "PARTIAL");
				spOut.put("INST_OID", inst.getObjid());
				spOut.put("EXECUTED_AMOUNT", inst.getAmount().subtract(inst.getRemainder()));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static boolean isBicCodeConsistentWithMbrId(String mbrIdOid, String bicCode) throws KSPException {
		boolean consistent = false;
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid " +
			        "and bic.bicCode=:bicCode";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("bicCode", bicCode);
			List list = query.list();
			if (!list.isEmpty())
				consistent = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return consistent;
	}

	public static FopNotifParam getFopNotifParamForMember(String mbrIdOid) throws KSPException {
		FopNotifParam fnp = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fnp from FopNotifParam fnp " +
			        "where fnp.mbrIdOid=:mbrIdOid ");
			query.setParameter("mbrIdOid", mbrIdOid);
			List list = query.list();
			if (list.size() > 0) {
				fnp = (FopNotifParam) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fnp;
	}

	public static FopMatchedOrder getFopMatchedOrder(String fopOrderOid) throws KSPException {

		FopMatchedOrder fmo = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fmo from FopMatchedOrder fmo " +
			        "where (fmo.fopOrderOid=:fopOrderOid1 or fmo.fopMatchedOrderOid=:fopOrderOid2) and fmo.opType = :opType");

			query.setParameter("fopOrderOid1", fopOrderOid);
			query.setParameter("fopOrderOid2", fopOrderOid);
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);

			List list = query.list();

			if (list.size() > 0) {
				fmo = (FopMatchedOrder) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return fmo;
	}

	public static String formatDate(String rawDate) throws KSPException {
		String ddmmyyyyDate = "";
		try {
			ddmmyyyyDate = rawDate.substring(0, 4) + rawDate.substring(5, 7) + rawDate.substring(8);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return ddmmyyyyDate;
	}

	public static boolean isBicCodeExists(String bicCode, String mbrIdOid) throws KSPException {
		boolean exist = false;
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.mbrIdOid from MbrBicCode bic where bic.bicCode = :bicCode and bic.mbrIdOid=:mbrIdOid";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			List list = query.list();
			if (!list.isEmpty())
				exist = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exist;
	}

	public static String getMbrIdByBicCode(String bicCode, String cbFlag) throws KSPException {
		String mbrId = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.mbrIdOid from MbrBicCode bic where bic.bicCode = :bicCode ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List list = query.list();
			if (!list.isEmpty())
				mbrId = DVPEUtil.call_ACCOUNT_GET_MEMBER("", list.get(0).toString()).getAsString("MBR_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrId;
	}

	public static String getCurrencyObjid(String curCode) throws KSPException {

		Currency curr = new CurrencyModel().findByCurrencyCode(curCode);

		if (curr == null)
			throw new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil");

		return curr.getObjid();
	}

	public static String call_GET_DEFINED_USER(String userCode) throws KSPException {
		SP senderUserSp = new SP();
		senderUserSp.put("USER_CODE", userCode);
		senderUserSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		senderUserSp = ServiceExecuter.execute(senderUserSp);
		return senderUserSp.getAsString("USER_OID");
	}

	public static String createInstruction(String mkkInstCode, String messageOid, FopOrder fop, String fromSubAcc, String toSubAcc, SP swiftMsgSP)
	        throws KSPException {

		try {
			String fromSubAccOid = "";
			String toSubAccOid = "";

			// Talimat Oid sini alalim
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put("MKK_INST_CODE", mkkInstCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			// FPBL Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", fromSubAcc);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				fromSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(ErrorConstants.TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// SERB Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", toSubAcc);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				toSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(ErrorConstants.TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			SP instruction = new SP();
			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			instruction.put("MKK_INST_MSG_ID_OID", messageOid);
			instruction.put("MKK_INST_MSG_SEQ_NO", new BigDecimal(swiftMsgSP.getAsString("ORDER_INDEX")));
			instruction.put("MKK_INST_ID", talimatId);
			instruction.put("MKK_INST_SEQ_NO", "1");
			instruction.put("MKK_INST_CODE_OID", instCodeOid);
			instruction.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_ISINMIC_OID", fop.getIsinMicOid());
			instruction.put("MKK_INST_ADD_DEF_CODE_OID", fop.getAddDefCodeOid());
			instruction.put("MKK_INST_AMOUNT", fop.getTransferAmount());
			instruction.put("MKK_INST_REMAINDER", fop.getTransferAmount());
			instruction.put("MKK_INST_FROM_MEMBER_OID",
			        mkkInstCode.equals(KSPConstants.DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI) ? fop.getRcvMbrIdOid() : fop.getSdrMbrIdOid());
			instruction.put("MKK_INST_TO_MEMBER_OID", mkkInstCode.equals(KSPConstants.EMKT_SARTLI_VIRMAN_BLOKAJ_IPTAL) ? fop.getSdrMbrIdOid()
			        : mkkInstCode.equals(KSPConstants.DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI) ? "" : fop.getRcvMbrIdOid());
			instruction.put("MKK_INST_FROM_ACC_OID",
			        mkkInstCode.equals(KSPConstants.DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI) ? fop.getRcvInvAccOid() : fop.getSdrInvAccOid());
			instruction.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
			instruction.put("MKK_INST_TO_ACC_OID", mkkInstCode.equals(KSPConstants.EMKT_SARTLI_VIRMAN_BLOKAJ_IPTAL) ? fop.getSdrInvAccOid()
			        : mkkInstCode.equals(KSPConstants.DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI) ? "" : fop.getRcvInvAccOid());
			instruction.put("MKK_INST_TO_SUB_OID", toSubAccOid);
			instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_PIECED", KSPConstants.HAYIR);
			instruction.put("MKK_INST_PRIORITY", KSPConstants.TALIMAT_ONCELIK_BES);
			instruction.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
			return ServiceExecuter.execute(instruction).getAsString("MKK_INST_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return "";

	}

	/**
	 * Yeni Talimat ID'si döndürür.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getTalimatID() throws KSPException {
		String talimatId = null;
		try {
			// Take Talimat Id'si
			talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return talimatId;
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

}
