package tr.com.mkk.ksp.collateral.tvs;

import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author merden
 * @ex-author gerdogdu
 */
public class RT10CSVWS implements ErrorConstants {
	/**
	 * CSV ile ilgili işlemleri gerçekleştirir
	 * 
	 * @author gerdogdu
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMesssage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");

		tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = null;

		try {
			pledgeLienor = ((PledgeeLienorDocument) Tools.unmarshal(xmlMessage)).getPledgeeLienor();
		}
		catch (Exception e) {
			throw new KSPException(X001_errorCode, "");
		}

		String purpose = spIn.getAsString("PURPOSE");
		if (purpose.equals(CollateralConstants.RT10_PURPOSE_NEW_ENTRY_CSV)) {
			String csvString = pledgeLienor.getPledgeeLienorBody().getCSVContent();

			SP orderSP = new SP();

			orderSP.putAll(spIn);

			orderSP.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_ENTRY);
			orderSP.put("CSV", csvString);

			try {
				ServiceExecuter.execute(orderSP);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}
		return new SP();
	}

}
