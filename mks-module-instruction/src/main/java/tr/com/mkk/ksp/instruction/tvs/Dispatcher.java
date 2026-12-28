/*
 * Created on 24.May.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.tvs;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

/**
 * @author abaser Creation Date: 24.May.2005 / 13:54:48
 */
@Component(name = MksComponent.Instruction)
public class Dispatcher {

	public static final String INST_BALANCE_REQUEST_AS_CSV = "BALANCE_REQUEST";

	/**
	 * 
	 */
	public Dispatcher() {
	}

	@MksService(serviceName = MksServiceEnum.INS_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {
		String messagePurpose = spIn.getAsString("PURPOSE");

		if (INST_BALANCE_REQUEST_AS_CSV.equals(messagePurpose))
			BR10WS.process(spIn);
		return null;
	}
}