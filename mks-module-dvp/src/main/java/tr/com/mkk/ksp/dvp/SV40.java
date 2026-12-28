/*
 * Created on 16.Mar.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;

/**
 * 
 * @author osenkal
 * 
 *         Preferences - Java - Code Style - Code Templates
 */
public class SV40 {

	/**
	 * SV40 - GERÇEKLEŞTİRDİ DURUM KODUYLA TALİMAT ÜRETİLMESİ
	 * 
	 * @param talimatId
	 * @param seqNo
	 * @param valorDate
	 * @param fromMemberOid
	 * @param toMemberOid
	 * @param fromAccountOid
	 * @param toAccountOid
	 * @param fromSubAccOid
	 * @param toSubAccOid
	 * @param secAddDefOid
	 * @param isinMicOid
	 * @param amount
	 * @param msgIdOid
	 * @param msgSeqNo
	 * @param instructionCode
	 * @param insStat
	 * @throws KSPException
	 */
	public static String createInstruction(String talimatId, int seqNo,
			String valorDate, String fromMemberOid, String toMemberOid,
			String fromAccountOid, String toAccountOid, String fromSubAccOid,
			String toSubAccOid, String secAddDefOid, String isinMicOid,
			BigDecimal amount, String msgIdOid, String msgSeqNo,
			String instructionCode, String insStat) throws KSPException {
		String instOid = "0";
		try {
			String insCodeOid = DVPUtil.findInstructionCodeOid(instructionCode);

			// PRT-14080, SV24 kullanilmadigi icin degisiklik burada yapildi.
			String startDate = valorDate;
			String endDate = valorDate;

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(valorDate), new MKKDateTime(true))) {
				startDate = new MKKDateTime(true).toDateString();
				endDate = new MKKDateTime(true).toDateString();
			}

			String priority = "50";

			if (StringUtils.equals(insCodeOid, DVPUtil.findInstructionCodeOid(KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU)))
				priority = "40";

			MKKDateTime systime = new MKKDateTime(false);

			SP spIns = new SP();
			spIns.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			spIns.put("MKK_INST_ID", talimatId);
			spIns.put("MKK_INST_SEQ_NO", seqNo);
			spIns.put("MKK_INST_CODE_OID", insCodeOid);

			spIns.put("MKK_INST_DATE", valorDate.toString());
			spIns.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
			spIns.put("MKK_INST_STATUS", insStat);
			spIns.put("MKK_INST_TIME", systime.toString());
			spIns.put("MKK_INST_AMOUNT", amount);
			spIns.put("MKK_INST_REMAINDER", amount);
			spIns.put("MKK_INST_START_DATE", startDate);
			spIns.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			spIns.put("MKK_INST_END_DATE", endDate);
			spIns.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			spIns.put("MKK_INST_PIECED", "Y");
			spIns.put("MKK_INST_PRIORITY", priority);
			spIns.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
			spIns.put("MKK_INST_TO_MEMBER_OID", toMemberOid);
			spIns.put("MKK_INST_FROM_ACC_OID", fromAccountOid);
			spIns.put("MKK_INST_TO_ACC_OID", toAccountOid);
			spIns.put("MKK_INST_ISINMIC_OID", isinMicOid);
			spIns.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
			spIns.put("MKK_INST_TO_SUB_OID", toSubAccOid);
			spIns.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
			spIns.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
			spIns.put("MKK_INST_MSG_ID_OID", msgIdOid);

			instOid = ServiceExecuter.execute(spIns).getAsString(
					"MKK_INST_OID");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return instOid;
	}

}