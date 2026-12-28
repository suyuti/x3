package tr.com.mkk.ksp.management;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.model.ComboBoxInfo;
import tr.com.mkk.ksp.common.model.ComboBoxItem;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ReferenceDataSQLConstants;

@Component(name = MksComponent.Management)
public class ReferenceDataExecuter {

	private ReferenceDataExecuter() {}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_AURORA_REFERENCE_DATA)
	public static SP getReferenceData(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String referenceDataName = spIn.getAsString(KSPParameterConstants.PARAM_KEY_REFERENCE_DATA_NAME);

			ComboBoxInfo comboBoxInfo = new ComboBoxInfo();

			StringBuilder referenceDataQueryBuilder = getReferenceDataSql(referenceDataName);
			if (referenceDataQueryBuilder != null) {
				List<ComboBoxItem> itemList = new ArrayList<>();

				NativeQuery<Object[]> referenceDataQuery = session.createNativeQuery(referenceDataQueryBuilder.toString());
				List<Object[]> referenceDataList = referenceDataQuery.list();
				
				for (Object[] referenceData : referenceDataList)
					itemList.add(new ComboBoxItem(String.valueOf(referenceData[0]), String.valueOf(referenceData[1])));

				comboBoxInfo.setComboBoxItems(itemList);
			}

			spOut.putObject(KSPParameterConstants.PARAM_KEY_COMBOBOX_DATA_OBJ, comboBoxInfo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static StringBuilder getReferenceDataSql(String referenceDataName) throws KSPException {
		try {
			Class<?> clazz = ReferenceDataSQLConstants.class;
			return (StringBuilder) clazz.getField(referenceDataName).get(StringBuilder.class);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}