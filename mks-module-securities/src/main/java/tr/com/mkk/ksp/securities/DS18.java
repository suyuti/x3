package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPConstants.CSV_DELIMITER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CSV_LINE_SEPARATOR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_TAMAM;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REQUEST_DATE;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Securities)
public class DS18 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS18_PREPARE_APPROVED_LIST_BATCH_PROCESS)
	public SP prepareApprovedList(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			StringJoiner csvBuilder = new StringJoiner(CSV_LINE_SEPARATOR);
			
			List<EmtiaTransform> transformList = getEmtiaTransformList();

			if (transformList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "prepareApprovedList >> No record found!");
			}
			else {

				Session session = HibernateUtil.getSession();

				Isin isin;
				StringJoiner rowJoiner;

				for (EmtiaTransform emtiaTransform : transformList) {

					isin = session.get(IsinsMic.class, emtiaTransform.getIsinMicOid()).getIsin();

					rowJoiner = new StringJoiner(CSV_DELIMITER);
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getOrderId()));
					rowJoiner.add("OK");
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getIdNo()));
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getFirstName()));
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getLastName()));
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getTitle()));
					rowJoiner.add(emtiaTransform.getDeliveryMethod());
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getAddress()));
					rowJoiner.add(emtiaTransform.getCountyCodeOid()  != null ? CacheHelper.getCacheByOid(emtiaTransform.getCountyCodeOid() , County.class).getCountyCode()   : "");
					rowJoiner.add(emtiaTransform.getCityCodeOid()    != null ? CacheHelper.getCacheByOid(emtiaTransform.getCityCodeOid()   , City.class).getCityCode()       : "");
					rowJoiner.add(emtiaTransform.getCountryCodeOid() != null ? CacheHelper.getCacheByOid(emtiaTransform.getCountryCodeOid(), Country.class).getCountryCode() : "");
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getMobile()));
					rowJoiner.add(Tools.defaultEmptyIfNull(emtiaTransform.getEmail()));
					rowJoiner.add(isin.getIsin());
					rowJoiner.add(Tools.defaultEmptyIfNull(isin.getIsinDesc()));
					rowJoiner.add(emtiaTransform.getRequestAmount().toString());

					csvBuilder.add(rowJoiner.toString());
				}
			}
			
			// Upload csv file
			String fileName   = String.format("MUTABAKAT_%s.csv", MKKDateTimeUtil.formatAsMKKDate());
			String csvContent = csvBuilder.toString();
			
			FileUtil.writeTextToFile(fileName, csvContent, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_DS18_BATCH, fileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	private List<EmtiaTransform> getEmtiaTransformList() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<EmtiaTransform> query = session.createQuery("select ef from EmtiaTransform ef where trunc(ef.requestDate) = :requestDate and ef.opStat = :opStat");
			query.setParameter(QUERY_PARAM_REQUEST_DATE, new MKKDateTime(true).getTime());
			query.setParameter(QUERY_PARAM_OP_STAT     , OP_STAT_TAMAM);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
}