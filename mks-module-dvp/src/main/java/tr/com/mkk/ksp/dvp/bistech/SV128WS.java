/*
 * Created on 29.12.2014
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.bistech;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.SV128;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;

/**
 * 
 * @author memek
 * 
 */
public class SV128WS {

	/**
	 * 
	 * SV128WS SV NASDAQ TAKASA TANIMLILIK İPTALİ YAP
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessage(SP spIn) throws KSPException {
		try {
			SV128.processOrder_CLRD_DVP_CANCEL(spIn);

		}
		catch (KSPException e) {
			DVPUtil.makeNotificationNewTx(e.getCode(), spIn);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}