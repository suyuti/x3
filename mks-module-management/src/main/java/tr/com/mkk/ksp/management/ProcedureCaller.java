package tr.com.mkk.ksp.management;

import java.util.ArrayList;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

@Component(name = MksComponent.Management)
public class ProcedureCaller {

	private static final String PARAMETER_PREFIX = "PARAMETER_";

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_CALL_PROCEDURE)
	public SP callProcedure(SP spin) throws KSPException {

		if (!spin.existsAndNotBlank("PROCEDURE_NAME"))
			throw new KSPException("PROCEDURE_NAME parametresi boş olamaz");

		String procedureName = spin.getAsString("PROCEDURE_NAME");
		String dataSource = spin.existsAndNotBlank("DATASOURCE") ? spin.getAsString("DATASOURCE") : null;

		ArrayList<String> parameterList = new ArrayList<String>();
		String parameterKey;
		int index = 1;
		parameterKey = PARAMETER_PREFIX.concat(String.valueOf(index));
		while (spin.existsKey(parameterKey)) {
			parameterList.add(spin.getAsString(parameterKey));
			parameterKey = PARAMETER_PREFIX.concat(String.valueOf(++index));
		}

		return JdbcUtil.callProcedure(procedureName, parameterList, dataSource);
	}
}