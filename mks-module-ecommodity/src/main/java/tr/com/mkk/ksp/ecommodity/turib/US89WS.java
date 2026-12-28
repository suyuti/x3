package tr.com.mkk.ksp.ecommodity.turib;

import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

@Component(name = MksComponent.Ecommodity)
public class US89WS {

	/**
	 * Uçtan uca erişim problemi olup olmadığının anlaşılması için hazırlanmıştır
	 * 
	 * @param spIn
	 * @return
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_DUMMY_SERVICE)
	public SP process(SP spIn)  {
		return new SP();
	}
}