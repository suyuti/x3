package tr.com.mkk.ksp.account;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Account)
public class TH189 implements KSPConstants {

	private static final int DEFAULT_DAY_COUNT = 7;

	/**
	 * IVR üzerinden alınan adress güncelleme talebi (ACCOUNT_UPDATE_INVESTOR_ADDRESS_FOR_IVR)
	 * 
	 * belirli bir süre içerisinde (Default 7 gün) onaylanmaz ise bu periyodik işlem ile temizlenecektir.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH189_BATCH_PROCESS)
	public SP batchProcess(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			int dayCount = spIn.existsAndNotBlank("DAY_COUNT") ? spIn.get("DAY_COUNT").toInteger() : DEFAULT_DAY_COUNT;

			StringBuilder updateQueryBuilder = new StringBuilder();
			updateQueryBuilder.append("UPDATE TEMP_ADDRESSES ");
			updateQueryBuilder.append("   SET RECORD_STATUS = 'D', ERROR_DESC= 'TH189-TempAddress Temizleme' ");
			updateQueryBuilder.append(" WHERE ADDRESS_CLASS = 'W' ");
			updateQueryBuilder.append("   AND RECORD_STATUS = 'A' ");
			updateQueryBuilder.append("   AND OP_STAT 		= 'GR' ");
			updateQueryBuilder.append("   AND ENTRY_DATE 	< :LAST_DATE ");
			updateQueryBuilder.append("   AND REGISTRY_NO_OID IS NOT NULL ");

			NativeQuery<?> updateStatement = session.createSQLQuery(updateQueryBuilder.toString());
			updateStatement.setParameter("LAST_DATE", MKKDateTimeUtil.addDays(-dayCount).getTime());
			int updatedRecordCount = updateStatement.executeUpdate();

			spOut.put("RUN_DESC", "İşlem başarıyla gerçekleşmiştir. Güncellenen kayıt sayısı : " + updatedRecordCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}