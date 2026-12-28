/*
 * Created on 14.Eyl.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.common;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Common)
public class GeneralParamUtil {

	/**
	 * searchs given searchCode inside the GeneralParam keycode which is devided
	 * by the delimiter represented by GENERAL_PARAM_DELIMITER If finds, it
	 * returns <code>true</code>; if not it returns <code>false</code>
	 * 
	 * @param searchCode search key which will be searched in given general
	 *            param keycode
	 * @param keyCode general param keycode in which the search will occur
	 * @return boolean
	 */
	public synchronized static final boolean hasKeyCodeInGeneralParam(String searchCode, String keyCode) {

		String[] keyArr = CacheUtil.getGeneralParamByKeyCode(keyCode, "").getKeyValue().split(KSPConstants.GENERAL_PARAM_DELIMITER);

		for (int j = 0; j < keyArr.length; j++) {
			if (searchCode.equals(keyArr[j]))
				return true;
		}

		return false;
	}
	
	@RemoteService
	@MksService(serviceName = MksServiceEnum.COMMON_GET_GENERAL_PARAM_VALUE)
	public SP getGeneralParamValue(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			spOut.put(PARAM_KEY_VALUE, CacheUtil.getGeneralParamValue(spIn.getAsString(PARAM_KEY_KEY), ""));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
}