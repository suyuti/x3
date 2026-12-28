/*
 * Created on 29.July.2004
 *
 */

package tr.com.mkk.ksp.management;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CMF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_DAILY_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_MSGFUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INCREASE_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.csv.orm.CSVDailyLimit;
import tr.com.mkk.ksp.common.csv.orm.CSVDailyLimitLog;
import tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Management)
public class CsvDailyLimit implements ErrorConstants, KSPConstants {

	@MksService(serviceName = MksServiceEnum.MKK_COMMON_CSV_UPDATE_DAILY_LIMIT_BY_CMF)
	public SP updateCsvDailyLimitService(SP inSP) throws KSPException {
		try {

			CsvMsgFunction cmf = CsvUtil.getCsvMsgFunctionByOid(inSP.getAsString(PARAM_KEY_CSV_MSGFUNC_OID));

			BigDecimal limit = inSP.existsKey(PARAM_KEY_LIMIT) ? new BigDecimal(inSP.getAsString(PARAM_KEY_LIMIT))
			        : new BigDecimal(CacheUtil.getGeneralParamByKeyCode(PARAM_KEY_CSV_DAILY_LIMIT, "10000").getKeyValue());

			String date = new MKKDateTime(true).toDateString();
			CSVDailyLimit csvDailyLimit = new CSVDailyLimit();

			SP mbrSp = new SP();
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ALL_MEMBERS);
			mbrSp = ServiceExecuter.executeInNewTx(mbrSp);
			SP serviceSP = new SP();

			for (int i = 0; i < mbrSp.getSize(PARAM_KEY_LIST); i++) {
				String mbrIdOid = mbrSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MBR_OID);
				CSVDailyLimit csvDailyLimitData = CsvUtil.getCSVDailyLimit(mbrIdOid, cmf.getObjid());

				if (csvDailyLimitData != null) {
					serviceSP.putObject(PARAM_KEY_CSV_DAILY_LIMIT, csvDailyLimitData);
				}
				else {
					serviceSP.putObject(PARAM_KEY_CSV_DAILY_LIMIT, csvDailyLimit);
				}

				serviceSP.putObject(PARAM_KEY_CMF, cmf);
				serviceSP.put(PARAM_KEY_LIMIT, limit);
				serviceSP.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);
				serviceSP.put(PARAM_KEY_DATE, date);
				serviceSP.setServiceName(MksServiceEnum.CSV_DAILY_LIMIT_NEW_OR_UPDATE);
				ServiceExecuter.execute(serviceSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.CSV_DAILY_LIMIT_NEW_OR_UPDATE)
	public SP newOrUpdateCsvDailyLimit(SP inSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			CSVDailyLimit csvDailyLimit = (CSVDailyLimit) inSP.getAsObject(PARAM_KEY_CSV_DAILY_LIMIT);

			csvDailyLimit.setCsvMsgFunction((CsvMsgFunction) inSP.getAsObject(PARAM_KEY_CMF));
			csvDailyLimit.setDailyLimit(inSP.get(PARAM_KEY_LIMIT).toBigDecimal());
			csvDailyLimit.setMbrIdOid(inSP.getAsStringNotFound(PARAM_KEY_MBR_ID_OID));
			csvDailyLimit.setProcessDate(inSP.getAsStringNotFound(PARAM_KEY_DATE));
			csvDailyLimit.setProcessRow(BigDecimal.ZERO);
			csvDailyLimit.setRecordStatus(STATUS_ACTIVE);

			session.saveOrUpdate(csvDailyLimit);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * CSV Template ekleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */

	@SuppressWarnings({ "unchecked" })
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_CSV_UPDATE_DAILY_LIMITS)
	public SP updateCsvDailyLimit(SP inSP) throws KSPException {
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			String userCode = inSP.getAsString(PARAM_KEY_SENDER);
			String mbrId = inSP.getAsString(PARAM_KEY_SENDER_MEMBER);
			String msgType = inSP.getAsString(PARAM_KEY_TYPE);
			String msgPurpose = inSP.getAsString(PARAM_KEY_PURPOSE);

			SP privilage = CsvUtil.callAccessControlAskForPrivilage(userCode, mbrId, msgType, msgPurpose);
			if (privilage.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının giriş yetkisi olmalıdır.");
			}

			CSVDailyLimitLog csvDailyLimitLog = new CSVDailyLimitLog();

			Session session = HibernateUtil.getSession();

			Query<CSVDailyLimit> query = session.createQuery("select cdl from CSVDailyLimit cdl where cdl.objid = :objid ");
			query.setParameter(QUERY_PARAM_OBJID, inSP.getAsString(PARAM_KEY_OBJID));

			List<CSVDailyLimit> list = query.list();
			CSVDailyLimit csvDailyLimit = list.get(0);
			BigDecimal dailyLimit = csvDailyLimit.getDailyLimit().add(new BigDecimal(inSP.getAsString(PARAM_KEY_INCREASE_ROW)));
			csvDailyLimit.setDailyLimit(dailyLimit);

			session.update(csvDailyLimit);

			csvDailyLimitLog.setCsvMsgFunction(csvDailyLimit.getCsvMsgFunction());
			csvDailyLimitLog.setIncreaseRow(new BigDecimal(inSP.getAsString(PARAM_KEY_INCREASE_ROW)));
			csvDailyLimitLog.setMbrIdOid(csvDailyLimit.getMbrIdOid());
			csvDailyLimitLog.setMsgIdOid(inSP.getAsString(PARAM_KEY_MESSAGE_OID));
			csvDailyLimitLog.setUpdateDate(new MKKDateTime().getDateTime());
			csvDailyLimitLog.setUpdateTime(new MKKDateTime(false).toTimeString());

			session.save(csvDailyLimitLog);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}