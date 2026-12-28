package tr.com.mkk.ksp.edistress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SP_PARAM_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.GENERAL_PARAM_EHACIZ_VERSIYON;

import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.edistress.internal.EDistressConstants;
import tr.com.mkk.ksp.edistress.internal.EDistressUtil;
import tr.com.mkk.ksp.edistress.internal.enums.PackageReadFlag;
import tr.com.mkk.ksp.edistress.internal.enums.PackageStatus;
import tr.com.mkk.ksp.edistress.internal.enums.PackageType;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressResponse;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressResponsePackage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EDistress)
public class HC162 {
	
	// Important Flag !!
	private static final boolean IS_FOR_SGK = true;
		
	/**
	 * SERVICE NAME:MKK_HC162_CREATE_EDISTRESS_RESPONSES_PACKAGE Haciz cevap
	 * paketini oluşturan ve haciz cevap bilgilerinin statuslerini GR den ON ye
	 * dönüştüren ve haciz cevap paket id ile güncelleyip haciz istek paketini
	 * OK ya çeken motor servisi.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC162_CREATE_EDISTRESS_RESPONSES_PACKAGE)
	public SP process(SP spIn) throws KSPException {
		int orderCount = 0;
		try {
			int maxQueryCount = Integer.parseInt(spIn.getAsString(SP_PARAM_MAX_QUERY_COUNT));

			SP serviceSP = new SP();

			// Get request package
			List<EDistressPackageInf> packageList = EDistressUtil.getEDistressPackageForPreparingResponsePackage(PackageType.HACIZ_ISTEK, maxQueryCount, IS_FOR_SGK);
			for (EDistressPackageInf distressPackage : packageList) {
				try {
					serviceSP.clear();
					serviceSP.setServiceName(MksServiceEnum.MKK_HC162_CREATE_EDISTRESS_RESPONSE_PACKAGE);
					serviceSP.put(EDistressConstants.QUERY_PARAM_PACKAGE_ID, distressPackage.getPackageId());
					ServiceExecuter.executeInNewTx(serviceSP);

					orderCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC162 Engine !! PackageId: " + distressPackage.getPackageId(), e);
				}
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC162 Engine !!", ex);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderCount);
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC162_CREATE_EDISTRESS_RESPONSE_PACKAGE)
	public SP createPackage(SP spIn) throws KSPException {
		try {
			String packageId = spIn.getAsString(EDistressConstants.QUERY_PARAM_PACKAGE_ID);

			EDistressPackageInf distressPackage = EDistressUtil.getEDistressPackage(packageId, IS_FOR_SGK);

			boolean isResponseCreated = createESGKDistressResponsePackage(packageId, distressPackage.getRecordCount());
			if (isResponseCreated) {
				// Update packages to OK
				EDistressUtil.updateDistressPackageFlags(packageId, PackageStatus.ISTEK_GONDERILDI, null, IS_FOR_SGK);
			}
			else
				MkkLogger.log(MkkLevel.INFO, packageId + " nolu haciz isteği için tüm cevaplar hazırlanmamış, cevap paketi oluşturulmadı.");

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return new SP();
	}
	
	private boolean createESGKDistressResponsePackage (String packageId, int packageRecordCount) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			// Get responseList for processing
			List<ESGKDistressResponse> responseList = EDistressUtil.getEDistressResponseList(ESGKDistressResponse.class, packageId);
			
			if (responseList.size() == packageRecordCount) {
				MkkLogger.log(MkkLevel.INFO, packageId + " nolu haciz isteği için tüm cevaplar hazırlandı cevap paketi oluşturuluyor.");
				
				ESGKDistressResponsePackage responsePackage = new ESGKDistressResponsePackage();
				responsePackage.setPackageId(packageId);
				responsePackage.setRequestPackageId(packageId);
				responsePackage.setRecordCount(0);
				responsePackage.setPackageType(PackageType.HACIZ_CEVAP.getDbValue());
				responsePackage.setReadFlag(PackageReadFlag.OKUNMADI.getDbValue());
				responsePackage.setAdditionTime(MKKDateTimeUtil.formatAsMKKDateTime());   // YYYYMMDDhhmmss 
				responsePackage.setPackageContentDate(MKKDateTimeUtil.formatAsMKKDateTime()); // YYYYMMDDhhmmss 
				responsePackage.setRecordCount(packageRecordCount);
				responsePackage.setVersion(Integer.parseInt(CacheUtil.getGeneralParamValue(GENERAL_PARAM_EHACIZ_VERSIYON, "1")));
				session.save(responsePackage);

				for (ESGKDistressResponse distressResponse : responseList)
					EDistressUtil.updateEDistressResponse(distressResponse.getObjid(), responsePackage.getPackageId(), PackageStatus.CEVAPLAR_HAZIRLANDI, IS_FOR_SGK);
				
				session.flush();
				
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
}