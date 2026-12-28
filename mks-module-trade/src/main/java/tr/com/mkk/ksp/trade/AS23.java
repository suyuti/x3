package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

public class AS23 implements KSPConstants {

	/**
	 * Tek bir Talimat yaratır.
	 * 
	 * @param OBJID
	 * @param FLAG
	 * @param MSG_ID_OID
	 * @throws KSPException
	 */
	public static void createInstForAS23(SP spIn) throws KSPException {
		String instId = spIn.getAsString("MKK_INST_ID");
		String instSeqNo = spIn.getAsString("MKK_INST_SEQ_NO");
		String instCodeOID = spIn.getAsString("MKK_INST_CODE_OID");
		String instDate = spIn.getAsString("MKK_INST_DATE");
		String instTime = spIn.getAsString("MKK_INST_TIME");
		String instStatus = spIn.getAsString("MKK_INST_STATUS");
		BigDecimal amount = new BigDecimal(spIn.getAsString("MKK_INST_AMOUNT"));
		BigDecimal remainder = new BigDecimal(spIn.getAsString("MKK_INST_REMAINDER"));
		String pieced = spIn.getAsString("MKK_INST_PIECED");
		BigDecimal priority = new BigDecimal(spIn.getAsString("MKK_INST_PRIORITY"));
		String startDate = spIn.getAsString("MKK_INST_START_DATE");
		String endDate = spIn.getAsString("MKK_INST_END_DATE");
		String startTime = spIn.getAsString("MKK_START_TIME");
		String endTime = spIn.getAsString("MKK_END_TIME");
		String addDefCode = spIn.getAsString("MKK_INST_ADD_DEF_CODE_OID");
		String isinMic = spIn.getAsString("MKK_INST_ISINMIC_OID");
		String fromMember = spIn.getAsString("MKK_INST_FROM_MEMBER_OID");
		String toMember = spIn.getAsString("MKK_INST_TO_MEMBER_OID");
		String fromAccount = spIn.getAsString("MKK_INST_FROM_ACC_OID");
		String toAccount = spIn.getAsString("MKK_INST_TO_ACC_OID");
		String fromSubAcc = spIn.getAsString("MKK_INST_FROM_SUB_OID");
		String toSubAcc = spIn.getAsString("MKK_INST_TO_SUB_OID");
		BigDecimal csdPriority = new BigDecimal(spIn.getAsString("MKK_INST_CSD_PRIORITY"));
		BigDecimal msgSeq = new BigDecimal(spIn.getAsString("MKK_INST_MSG_SEQ_NO"));
		String msgId = spIn.getAsString("MKK_INST_MSG_ID_OID");
		TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime, amount, remainder,
				startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount, isinMic, fromSubAcc, toSubAcc,
				csdPriority, msgSeq, msgId);
	}// createInstForAS23

}// class AS23
