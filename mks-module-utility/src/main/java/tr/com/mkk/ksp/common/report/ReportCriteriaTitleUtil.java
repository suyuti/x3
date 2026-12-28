
package tr.com.mkk.ksp.common.report;

import java.util.Iterator;

import tr.com.mkk.ksp.common.report.orm.RepCriteriaTitle;
import tr.com.mkk.ksp.common.report.orm.RepCriteriaTitleMapping;
import tr.com.mkk.ksp.core.cache.CacheHelper;

/**
 * @author okayan
 *
 */
public class ReportCriteriaTitleUtil {

	/**
	 * gets RepFieldTitle by given keyCode
	 * 
	 * @param keyCode
	 * @return RepFieldTitle
	 */
	public synchronized static final RepCriteriaTitle getReportCriteriaTitleMapping(String keyCode) {
		if (keyCode == null)
			throw new IllegalArgumentException("Parameter cannot be null");

		Object[] arr = CacheHelper.getCacheAllByCacheName(RepCriteriaTitle.class);
		RepCriteriaTitle reportFieldTitle = null;
		for (int i = 0; i < arr.length; i++) {
			reportFieldTitle = (RepCriteriaTitle) arr[i];
			if (keyCode.equals(reportFieldTitle.getCriteriaName()))
				return reportFieldTitle;
			else {
				Iterator iterator = reportFieldTitle.getRepCriteriaTitleMapping().iterator();
				while (iterator.hasNext()) {
					RepCriteriaTitleMapping repFieldTitleMapping = (RepCriteriaTitleMapping) iterator.next();
					if (keyCode.equals(repFieldTitleMapping.getMappingName())) {
						return reportFieldTitle;
					}
				}
			}
		}
		return null;
	}
}
