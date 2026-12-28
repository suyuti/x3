/*
 * Created on 11.May.2005
 *
 */
package tr.com.mkk.ksp.instruction.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class BR10WS {

	/**
	 * 
	 */
	public BR10WS() {
	}

	/*
	 * Tarih ve Üye bilgilerine göre hesap bakiyelerini getirir. CSV formatında geri dönüş sistemine iletir.
	 * 
	 * 
	 */
	public static SP process(SP spIn) throws KSPException {

		SP spOut = null;
		try {
			String msgXml = spIn.getAsString("XML");

			tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction msg = null;
			try {
				msg = ((InstructionDocument) Tools.unmarshal(msgXml)).getInstruction();
			}
			catch (Exception e1) {
				MkkLogger.log(MkkLevel.WARN, null, e1);
				throw new KSPException(ErrorConstants.X001_errorCode, "XML format hatası");

			}

			tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody ops = msg
					.getInstructionBody();
			tr.com.mkk.ksp.instruction.message.instruction.v0001.InstructionDocument.Instruction.InstructionBody.BalanceRequest targetObj = ops
					.getBalanceRequest();

			spIn.put("BALANCE_DATE", targetObj.getBalanceDate().toString());
			spIn.put("MEMBER_CODE", targetObj.getMemberCode().toString());
			spIn.put("ACCOUNT_ID", targetObj.getInvestorAccountNo().toString());

			if (targetObj.isSetSubAccount()) {
				spIn.put("SUB_ACC_CODE", targetObj.getSubAccount());
			}

			if (targetObj.isSetMIC()) {
				spIn.put("MIC", targetObj.getMIC());
			}

			if (targetObj.isSetISIN()) {
				spIn.put("ISIN", targetObj.getISIN());
			}

			if (targetObj.isSetSecAddDef()) {
				spIn.put("ADD_DEF_CODE", targetObj.getSecAddDef());
			}

			spIn.setServiceName(MksServiceEnum.INSTRUCTION_BR10_BALANCE_REQUEST);
			spOut = ServiceExecuter.execute(spIn);

			InstructionUtil.call_NOTIFICATION(spOut, "1", ErrorConstants._0000_errorCode, "HATASIZ", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

}
