/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.ivr.proxy;

import java.util.TreeSet;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;

/**
 *  
 */
public class GetInvBalancesWs implements KSPConstants,
		ErrorConstants {

	/**
	 * #input: { [ ( REGISTRY_NO(1) && ACCOUNT_ID(0-1) && MEMBER_CODE(0-1) ) || ( MEMBER_CODE(1) && ACCOUNT_ID(1) ) ] && ( ISIN(0-1) && ISIN_TYPE(0-1){HS:Hisse Senedi, F:Yatırım Fonu} ) }
	 * 
	 * #output: BALANCE_TABLE tablosunda MIC, ISIN, ADD_DEF_CODE, BALANCE, MBR_ID, MBR_ACC_NO, SUB_ACC_CODE, DET_CLASS_CODE, SEC_TYPE_DESC alanları
	 */
	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");

		tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction msg = ((tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) Tools
				.unmarshal(msgXml)).getInstruction();

		try {
			tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances targetObj = ops.getGetInvBalances();

			if (targetObj.getKey().isSetRegistryNo())
				spIn.put("REGISTRY_NO", targetObj.getKey().getRegistryNo());
			else if (targetObj.getKey().isSetMemberAccountNo())
				spIn.put("ACCOUNT_ID", targetObj.getKey().getMemberAccountNo());

			if (targetObj.isSetMemberCode())
				spIn.put("MEMBER_CODE", targetObj.getMemberCode());

			if (targetObj.isSetSecurityType())
				spIn.put("ISIN_TYPE", targetObj.getSecurityType());

			if (targetObj.isSetISIN())
				spIn.put("ISIN", targetObj.getISIN());

			if (targetObj.isSetMemberAccountNo())
				spIn.put("ACCOUNT_ID", targetObj.getMemberAccountNo());

			if (targetObj.isSetSubAccount())
				spIn.put("SUB_ACC_CODE", targetObj.getSubAccount());

		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}

		spIn.setServiceName(MksServiceEnum.INSTRUCTION_WS_GET_INV_BALANCES);

		SP spOut = ServiceExecuter.execute(spIn);
		spOut.putAll(spIn);

		if (spOut.getSize("BALANCE_TABLE") > 0) {
			TreeSet<String> isinSet = new TreeSet<>();
			for (int j = 0; j < spOut.getSize("BALANCE_TABLE"); j++)
				isinSet.add(spOut.getAsString("BALANCE_TABLE", j, "ISIN"));

			SP spInput;
			int gkFaultListCount = 0;
			int ruFaultListCount = 0;

			for (String isin : isinSet) {
				spInput = new SP();
				spInput.put("ISIN", isin);

				try {
					// Genel Kurul Bilgileri cekiliyor.
					spInput.setServiceName(MksServiceEnum.SERVICE_GK_GET_GK_INFOS);
					spOut.putAll(ServiceExecuter.execute(spInput));
				}
				catch (KSPException e1) {
					spOut.put("GK_FAULT_LIST", gkFaultListCount, "FAULT_ISIN", isin);
					spOut.put("GK_FAULT_LIST", gkFaultListCount++, "FAULT_DESC", e1.getSimpleMessage());
				}

				try {
					// Hak Kullanim Bilgileri cekiliyor (Sermaye Azaltim, Bedelli, Bedelsiz, Temettü)
					spInput.setServiceName(MksServiceEnum.SERVICE_HK_GET_RU_INFO_FOR_IVR);
					spOut.putAll(ServiceExecuter.execute(spInput));
				}
				catch (KSPException e2) {
					spOut.put("RU_FAULT_LIST", ruFaultListCount, "FAULT_ISIN", isin);
					spOut.put("RU_FAULT_LIST", ruFaultListCount++, "FAULT_DESC", e2.getSimpleMessage());
				}
			}
		}

		return spOut;
	}
}