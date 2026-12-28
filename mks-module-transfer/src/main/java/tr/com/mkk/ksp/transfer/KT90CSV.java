/*
 * Created on Jan 2, 2004
 *
 */
package tr.com.mkk.ksp.transfer;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 *
 */
@Component(name = MksComponent.Transfer)
public class KT90CSV {

	// KT90_UPDATE_TRANS_REASON_CSV
	@MksService(serviceName = MksServiceEnum.KT90_UPDATE_TRANS_REASON_CSV)
	public SP updateTransReason(SP orderSP) throws KSPException {
		SP spOut = new SP();
		CsvReader csv = null;
		try {

			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			String msgFuncOid = orderSP.getAsString("MSG_FUNCTION_OID");
			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");

			while (csv.readRecord()) {

				SP order = new SP();
				String orderDetail = csv.getRawRecord();
				order.put(TransferConstants.KT_MSG_CHANNEL, TransferConstants.KT_CSV_MSG_CHANNEL);
				order.put("CSV_ROW", orderDetail);

				order.put(TransferConstants.MESSAGE_MESSAGE_ID, orderSP.getAsString("MESSAGE_ID"));
				order.put(TransferConstants.MESSAGE_MESSAGE_OID, orderSP.getAsString("MESSAGE_OID"));
				order.put(TransferConstants.MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString("SENDER_MEMBER"));
				order.put(TransferConstants.MESSAGE_TYPE_CODE, orderSP.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
				order.put(TransferConstants.MESSAGE_SENDER_USER_TYPE, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
				order.put(TransferConstants.MESSAGE_SENDER_USER, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_USER));
				order.put(TransferConstants.MESSAGE_PURPOSE, orderSP.getAsString(TransferConstants.MESSAGE_PURPOSE));
				order.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFuncOid);
				order.put(TransferConstants.MESSAGE_SENDER_REFERENCE, orderSP.getAsString(TransferConstants.MESSAGE_SENDER_REFERENCE));
				order.put("ORDER_INDEX", csv.get(0));
				order.put("MBR_ID", csv.get(1));
				order.put("TRANS_ID", csv.get(2));
				order.put("TRANS_REASON", csv.get(3));
				order.setServiceName(MksServiceEnum.KT_UPDATE_TRANSFER_REASON);

				ServiceExecuter.executeInNewTx(order);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KT_UPDATE_TRANSFER_REASON)
	public SP process(SP orderSP) throws KSPException {
		String purpose = orderSP.getAsString("PURPOSE");
		String type = orderSP.getAsString("TYPE");
		String senderType = orderSP.getAsString("SENDER_TYPE");
		String msgIdOid = orderSP.getAsString("MESSAGE_OID");
		BigDecimal messageSequenceNumber = new BigDecimal(orderSP.getAsString("ORDER_INDEX"));
		String csvRow = orderSP.getAsString("CSV_ROW");
		String mbrId = orderSP.getAsString("MBR_ID");
		String transId = orderSP.getAsString("TRANS_ID");
		String transReason = orderSP.getAsString("TRANS_REASON");
		String isinMicOid = "";
		String addDefCodeOid = "";
		String addDefCode = "";
		try {
			Session session = HibernateUtil.getSession();
			
			MbrUser baglananUye = TransferUtil.getDefinedUser(orderSP.getAsString("SENDER"));
			if (!StringUtils.equals(mbrId, orderSP.getAsString("SENDER_MEMBER")) && !KSPConstants.MKK_KULLANICISI.equals(baglananUye.getMbrUserType().getUserMbrType()))
				throw new KSPException(ErrorConstants.KT208_errorCode);

			// VALIDATE_INST_ID
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.INST_FIND_TRANSACTION_BY_INST_ID);
			tempSp.put("INST_ID_FOPTR", KSPConstants.FOP_TRANSFER_TALIMATI);
			tempSp.put("INST_ID_KTTRN", KSPConstants.KIYMET_TRANSFER_TALIMATI);
			tempSp.put("TRANS_ID", transId);
			tempSp = ServiceExecuter.execute(tempSp);

			if (!tempSp.existsKey("EXIST"))
				throw new KSPException(ErrorConstants.B098_errorCode);
			else {
				isinMicOid = tempSp.getAsString("TABLE", 0, "ISIN_MIC_OID");
				addDefCodeOid = tempSp.getAsString("TABLE", 0, "ADD_DEF_CODE_OID");
			}

			SP secSP = new SP();
			secSP.put("ISIN_MIC_OID", isinMicOid);
			secSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			ServiceExecuter.execute(secSP).getAsString("SEC_CLASS_CODE");

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			addDefCodeSP.put("ADD_DEF_OID", addDefCodeOid);
			addDefCode = ServiceExecuter.execute(addDefCodeSP).getAsString("ADD_DEF_CODE");

			// ACCOUNT_VALIDATE_MEMBER
			SP rcvMbrValidSP = new SP();
			rcvMbrValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			rcvMbrValidSP.put("MEMBER_ID", mbrId);
			rcvMbrValidSP.put("USER_TYPE", senderType);
			rcvMbrValidSP.put("MSG_TYPE", type);
			rcvMbrValidSP.put("MSG_FUNCTION", purpose);
			rcvMbrValidSP.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			ServiceExecuter.execute(rcvMbrValidSP);

			if ((!StringUtils.equals(KSPConstants.EK_TANIM_ACIK, addDefCode)
					&& !StringUtils.equals(KSPConstants.ISLEM_YASAKLI, (addDefCode.length() > 3 ? addDefCode.substring(3, 4) : ""))))
				throw new KSPException(ErrorConstants.KT205_errorCode);

			if (!TransferUtil.isTransReasonOdunc(transReason)
					&& !StringUtils.equals(KSPConstants.TRANSFER_REASON_DEVIR, transReason)
			        && !StringUtils.equals(KSPConstants.TRANSFER_REASON_TAV, transReason))
				throw new KSPException(ErrorConstants.KT206_errorCode);

			String updateDayOfMounth = CacheUtil.getGeneralParamByKeyCode("KT90_CAU_TRANS_UPD_DATE", "03").getKeyValue();
			
			String sqlStr = "select ste from SecTransEntry as ste,Instruction as ins where ins.instId=:instId and ins.msgSeqNo=ste.msgSeqNo and ste.msgIdOid=ins.msgIdOid ";
			Query<SecTransEntry> query = session.createQuery(sqlStr);
			query.setParameter("instId", Long.parseLong(transId));
			Iterator<SecTransEntry> it = query.iterate();
			SecTransEntry ste = null;
			String finalUpdateDate;
			while (it.hasNext()) {
				ste = it.next();
				finalUpdateDate = MKKDateTimeUtil.addMonths(new MKKDateTime(ste.getTransDate()), 1).toString();
				finalUpdateDate = finalUpdateDate.substring(0, 6) + updateDayOfMounth;

				if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(true), new MKKDateTime(finalUpdateDate)) && !KSPConstants.MKK_KULLANICISI.equals(baglananUye.getMbrUserType().getUserMbrType()))
					throw new KSPException(ErrorConstants.KT207_errorCode);

				if ((!TransferUtil.isTransReasonOdunc(transReason)
				        && !StringUtils.equals(KSPConstants.TRANSFER_REASON_DEVIR, transReason))
						&& StringUtils.equals(KSPConstants.TRANSFER_REASON_TAV, ste.getTransReason()))
					throw new KSPException(ErrorConstants.KT204_errorCode);

				if ((TransferUtil.isTransReasonOdunc(ste.getTransReason())
				        || StringUtils.equals(KSPConstants.TRANSFER_REASON_DEVIR, ste.getTransReason()))
						&& !StringUtils.equals(KSPConstants.TRANSFER_REASON_TAV, transReason))
					throw new KSPException(ErrorConstants.KT203_errorCode);

				ste.setTransReason(transReason);
				session.update(ste);
				session.flush();
			}
			
			TransferUtil.call_NOTIFICATION(orderSP, messageSequenceNumber.toString(), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			TransferUtil.createCSVLog(msgIdOid, messageSequenceNumber.toString(), csvRow, ErrorConstants._0000_errorCode, true);
		}
		catch (Exception e) {
			if (orderSP.existsKey("CSV_ROW"))
				MessageDetailUtil.createMessageDetail(msgIdOid, messageSequenceNumber.toString(), csvRow, e, true);
			
			MkkLogger.log(MkkLevel.WARN, "Error occured for >> msgIdOid: " + msgIdOid + ", messageSequenceNo: " + messageSequenceNumber.toString(), e);
		}
		
		return new SP();
	}
}