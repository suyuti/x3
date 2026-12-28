package tr.com.mkk.ksp.ivr.proxy;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument;

public class GetGkInfoWs implements KSPConstants, ErrorConstants {

	public static SP process(SP spIn) throws KSPException {
		SP spOut = new SP();
		String msgXml = spIn.getAsString("XML");

		tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly msg = ((GeneralAssemblyDocument) Tools.unmarshal(msgXml)).getGeneralAssembly();

		try {
			tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.generalassembly.message.webservice.v0001.GeneralAssemblyDocument.GeneralAssembly.Operations.GetInfo targetObj = ops.getGetInfo();

			spIn.setServiceName(MksServiceEnum.SERVICE_GK_GET_GK_INFOS);
			spIn.put("ISIN", targetObj.getISIN());
			spOut = ServiceExecuter.execute(spIn);

			spOut.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spOut.put("EXPLANATION", "Genel Kurul bilgileri başarıyla döndürüldü");
		}
		catch (KSPException e) {
			spOut.put("ERROR_CODE", e.getCode());
			spOut.put("EXPLANATION", e.getMessage());
		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "MH_F, Incorrect message body received.");
		}

		return spOut;
	}
}