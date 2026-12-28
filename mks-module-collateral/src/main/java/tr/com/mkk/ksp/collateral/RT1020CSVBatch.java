package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_GIRIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DONT_CHANGE_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SEC_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_BATCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_ITEM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_OID;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.RT1020ValidateUtil;
import tr.com.mkk.ksp.collateral.orm.PlBatch;
import tr.com.mkk.ksp.collateral.orm.PlBatchPackage;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Collateral)
public class RT1020CSVBatch implements ErrorConstants {

	private static final String PACKAGE_PREFIX = "PKG";

	/**
	 * <b>Servis adi: </b>MKK_RT_PROCESS_RT1020_CSV_BATCH<br>
	 * 
	 * PL_BATCH tablosunda yer alan GR statüsündeki kayıtlar G/C ayrımlı olarak sorgulanır paketlenir. Paketlenen kayıtlar PL_BATCH_PACKAGE tablosuna ve RTBATCH_QUEUE JMS queue ya gönderilir.
	 * 
	 * @author memek
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_PROCESS_RT1020_CSV_BATCH)
	public SP processBatch(SP spIn) throws KSPException {
		try {
			int packageSize     = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RT_BATCH_PACKAGE_SIZE"    , "200").getKeyValue());
			int packageWidening = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RT_BATCH_PACKAGE_WIDENING", "50").getKeyValue());
			int maxResult       = Integer.parseInt(spIn.getAsString(KSPConstants.SP_PARAM_MAX_QUERY_COUNT));
			int size            = processAndSeperateToPackages(packageSize, packageWidening, maxResult);

			spIn.put(KSPConstants.JOB_QUERY_SIZE, size);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * <b>Servis adi: </b>MKK_RT_PROCESS_PACKAGE_FOR_CSV<br>
	 * 
	 * RT_QUEUE dan gelen PlBatch paket içeriğini işleyen servis
	 * 
	 * @author memek
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_PROCESS_PACKAGE_FOR_CSV)
	public SP processOrderForCSVBatch(SP inSp) throws KSPException {
		try {
			int size = 0;
			int countDown = 100;
			String packageOid = inSp.getAsString(PARAM_KEY_MKK_RT_PACKAGE_OID);

			MkkLogger.log(MkkLevel.DEBUG, "RT_Queue daki " + packageOid + " id li paket islenmeye baslamistir.");

			List<PlBatch> queryResultList = null;

			while (size == 0 && countDown > 0) {
				queryResultList = getPlBatchList(packageOid);
				size = queryResultList.size();
				if (size == 0)
					Thread.sleep(100);

				countDown--;
			}

			if (countDown < 99)
				MkkLogger.log(MkkLevel.DEBUG, "PlBatch tablosundan [" + packageOid + "] oid li paket için sorgulama yapıldı. countDown : " + countDown);

			if (size == 0) {
				throw new KSPException(ErrorConstants.MF40_errorCode, "");
			}

			MkkLogger.log(MkkLevel.INFO, "PlBatch tablosundan [" + packageOid + "] oid li paket için sorgulama yapildi, " + size + " islenmeye basladi");

			RT1020ValidateUtil validator = new RT1020ValidateUtil();
			for (PlBatch plBatch : queryResultList)
				executePlBatch(plBatch, validator);

			SP spUpdateStatus = new SP();
			spUpdateStatus.put(PARAM_KEY_PACKAGE_OID, packageOid);
			spUpdateStatus.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.RT_OK);
			spUpdateStatus.setServiceName(MksServiceEnum.MKK_RT_PROCESS_RT1020_CSV_BATCH_UPDATE_STATUS);
			ServiceExecuter.executeInNewTx(spUpdateStatus);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.MKK_RT_PROCESS_RT1020_CSV_SEND_PACKAGE)
	public static SP sendPackage(SP packageSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			PlBatchPackage plbPackage = new PlBatchPackage();
			plbPackage.setPackageName(packageSP.getAsString(PARAM_KEY_PACKAGE_NAME));
			plbPackage.setPackageSize(packageSP.getSize(PARAM_KEY_LIST));
			plbPackage.setStatusCode(KSPConstants.RT_GIRIS);
			plbPackage.setMsgIdOid(packageSP.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));

			session.save(plbPackage);
			session.flush();
			HibernateUtil.evict(plbPackage);

			Query<?> query = session.createQuery("update PlBatch plBatch set plBatch.packageOid = :packageOid where plBatch.objid in (:objidList) and plBatch.opStat =:opStat and plBatch.packageOid is null ");

			List<String> objidList = new ArrayList<>();
			for (int i = 0; i < packageSP.getSize(PARAM_KEY_LIST); i++)
				objidList.add(packageSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_RT_ITEM_OBJID));

			query.setParameter(QUERY_PARAM_PACKAGE_OID   , plbPackage.getObjid());
			query.setParameter(QUERY_PARAM_OP_STAT       , CollateralConstants.GIRIS);
			query.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);
			int executeUpdateResult = query.executeUpdate();
			session.flush();

			if (executeUpdateResult > 0) {
				// paketi queue'a gondermeden once pakete ait emirler için plbPckOid set edilir
				String plbPackageOid = plbPackage.getObjid();
				packageSP.put(PARAM_KEY_MKK_RT_PACKAGE_OID, plbPackageOid);
				packageSP.setServiceName(MksServiceEnum.MKK_RT_PROCESS_PACKAGE_FOR_CSV);

				ServiceExecuter.executeInQueue(packageSP, JMSConstants.WEBLOGIC_JMS_RTBATCH_QUEUE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@MksService(serviceName = MksServiceEnum.MKK_RT_PROCESS_RT1020_CSV_BATCH_UPDATE_STATUS)
	public SP updatePackageStatus(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String packageOid = spin.getAsString(PARAM_KEY_PACKAGE_OID);
			String packageStatus = spin.getAsString(PARAM_KEY_PACKAGE_STATUS);

			PlBatchPackage plBatchPackage = session.get(PlBatchPackage.class, packageOid);
			plBatchPackage.setStatusCode(packageStatus);
			session.update(plBatchPackage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}
	
	@SuppressWarnings("unchecked")
	private static int processAndSeperateToPackages(int packageSize, int packageWidening, int maxResult) throws KSPException {
		int listSize = 0;
		try {
			Session session = HibernateUtil.getSession();

			Query<Object[]> query = session.createQuery("select rtItem.objid, rtItem.secParam, rtItem.msgIdOid from PlBatch as rtItem where rtItem.opStat =:opStat and packageOid is null order by rtItem.secParam");
			query.setParameter(QUERY_PARAM_OP_STAT, CollateralConstants.GIRIS);
			query.setMaxResults(maxResult);

			List<Object[]> list = query.list();
			listSize = list.size();
			if (listSize == 0)
				return 0;

			int listIndex       = 0;
			int packedSize      = 0;
			int packageIndex    = 1;
			String secParam     = "";
			String objid        = "";
			String msgIdOid     = "";
			String lastSecParam = "";
			String packageName  = "";
			SP orderRelParamSP = new SP();
			boolean isSecParamChanged = false;
			boolean isPackageChangable = false;
			List<SP> packageList = new ArrayList<>();
			int maxPackageSize = packageSize + packageWidening;
			
			for (Object[] row : list) {
				objid = row[0].toString();
				secParam = row[1] != null ? row[1].toString() : null;
				msgIdOid = row[2] != null ? row[2].toString() : null;

				isSecParamChanged = StringUtils.isNotBlank(lastSecParam) && !StringUtils.equals(lastSecParam, secParam);
				isPackageChangable = isSecParamChanged && listIndex >= packageSize;

				if (!isPackageChangable)
					orderRelParamSP.put(PARAM_KEY_LIST, listIndex++, PARAM_KEY_RT_ITEM_OBJID, objid);

				// Paketleme yapıyoruz
				if ((listIndex == maxPackageSize) || isPackageChangable) {
					packageName = generatePackageName(packageIndex++);

					orderRelParamSP.put(PARAM_KEY_PACKAGE_NAME     , packageName);
					orderRelParamSP.put(PARAM_KEY_MKK_RT_SEC_PARAM , lastSecParam);
					orderRelParamSP.put(PARAM_KEY_MKK_RT_MSG_ID_OID, msgIdOid);

					listIndex = 0;
					packageList.add(new SP(orderRelParamSP));
					packedSize += orderRelParamSP.getSize(PARAM_KEY_LIST);
					orderRelParamSP.clear();

					if (isPackageChangable)
						orderRelParamSP.put(PARAM_KEY_LIST, listIndex++, PARAM_KEY_RT_ITEM_OBJID, objid);
				}

				lastSecParam = secParam;
			}

			// Paketlenmeyen son kayıtlar paketleniyor
			if (!orderRelParamSP.isEmpty() && orderRelParamSP.getSize(PARAM_KEY_LIST) > 0 && packedSize < listSize) {
				if (!orderRelParamSP.existsKey(PARAM_KEY_PACKAGE_NAME)) {
					packageName = generatePackageName(packageIndex);
					orderRelParamSP.put(PARAM_KEY_PACKAGE_NAME, packageName);
					orderRelParamSP.put(PARAM_KEY_MKK_RT_SEC_PARAM, lastSecParam);
					orderRelParamSP.put(PARAM_KEY_MKK_RT_MSG_ID_OID, msgIdOid);
				}

				packageList.add(orderRelParamSP);
			}

			// Paketlenen kayıtları DB ye yazip, queue ya gönderiyoruz.
			for (SP packageSP : packageList)
				sendPackageWithoutException(packageSP);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return listSize;
	}

	private static void createBatchExceptionLog(KSPException error, PlBatch plBatch) throws KSPException {
		SP notifSp = new SP();
		notifSp.setServiceName(MksServiceEnum.COLLATERAL_CREATE_BATCH_EXCEPTION_LOGS);
		notifSp.put(PARAM_KEY_ERROR_CODE, error.getCode());
		notifSp.put(PARAM_KEY_RT_ITEM_OBJID, plBatch.getObjid());
		notifSp.put(PARAM_KEY_MKK_RT_PACKAGE_OID, plBatch.getPackageOid());
		if (error.mustBeRecovered())
			notifSp.put(PARAM_KEY_DONT_CHANGE_STATE, true);

		if (plBatch.getOpType().equals(RT_GIRIS)) {
			notifSp.put(PARAM_KEY_PURPOSE, StringUtils.equals(plBatch.getToMbrCode(), KSPConstants.TAKASBANK_CODE) ? CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY_TVS : CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
		}
		else if (plBatch.getOpType().equals(RT_CIKIS)) {
			notifSp.put(PARAM_KEY_PURPOSE, StringUtils.equals(plBatch.getFromMbrCode(), KSPConstants.TAKASBANK_CODE) ? CollateralConstants.RT20_PURPOSE_EXIT_ENTRY_TVS : CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);
		}
		
		ServiceExecuter.executeInNewTx(notifSp);
	}
	
	private static String generatePackageName(int packageIndex) {
		return PACKAGE_PREFIX + "_" + System.nanoTime() + "_" + packageIndex;
	}
	
	@SuppressWarnings("unchecked")
	private static List<PlBatch> getPlBatchList(String packageOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PlBatch> query = session.createQuery("select plBatch from PlBatch plBatch where plBatch.packageOid = :packageOid and plBatch.opStat = :opStat");
			query.setParameter(QUERY_PARAM_OP_STAT    , CollateralConstants.GIRIS);
			query.setParameter(QUERY_PARAM_PACKAGE_OID, packageOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
	private static void executePlBatch(PlBatch plBatch, RT1020ValidateUtil validator) throws KSPException {
		try {
			SP spIn = validator.validatePlBatchEntity(plBatch);

			spIn.put(PARAM_KEY_PL_BATCH_OID, plBatch.getObjid());
			if (plBatch.getOpType().equals(RT_GIRIS))
				spIn.setServiceName(MksServiceEnum.RT1020_CSV_BATCH_NEW_PL_ENTRY);
			else if (plBatch.getOpType().equals(RT_CIKIS))
				spIn.setServiceName(MksServiceEnum.RT1020_CSV_BATCH_EXIT_PL_ENTRY);

			ServiceExecuter.executeInNewTx(spIn);
		}
		catch (KSPException e) {
			createBatchExceptionLog(e, plBatch);
		}
	}
	
	private static void sendPackageWithoutException(SP packageSP) throws KSPException {
		try {
			MkkLogger.log(MkkLevel.INFO, "PlBatch kayıtları için olusturulan paket gonderiliyor. PACKAGE_NAME:  " + packageSP.getAsString(PARAM_KEY_PACKAGE_NAME));
			packageSP.setServiceName(MksServiceEnum.MKK_RT_PROCESS_RT1020_CSV_SEND_PACKAGE);
			ServiceExecuter.executeInNewTx(packageSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "PlBatch tablosundan secilen pakete ait kayıtlar islenirken hata aldı. PACKAGE_NAME: " + packageSP.getAsString(PARAM_KEY_PACKAGE_NAME), e);
		}
	}
	
}