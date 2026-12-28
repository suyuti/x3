package tr.com.mkk.ksp.common.paging;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.StatelessSession;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.enums.OrderByEnum;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class ApiPage {

	/**
	 * 
	 * @param sqlString   : sorgu içindeki ilk alanın pageKey parametresindeki key olmalıdır. select ELUS_ISIN_DETAIL_ID
	 *                      gibi. performans açısından sorgu içinde order by kullanmayalım. order by değerlerini orderBy
	 *                      ile set edebiliriz.
	 * @param nativeQuery : doğrudan sql sorgusu ise true, hql veya jpql sorgusu ise false
	 * @param pageKey     : kolon adı ve apiden gelen pageKey değerini alır <"ELUS_ISIN_DETAIL_ID","MjM0NTY3"> gibi eğer
	 *                      ilk sayfa ise key değeri "" olur.
	 * @param parameters  : key value şeklinde sql içindeki parametere ve değerlerini alır.
	 * @param orderBy     : key value şeklinde değer alır <"CREATION_DATE",OrderByEnum.ASC> gibi
	 * @param pageSize    : sayfa kayıt sayısı
	 * @return ApiPageResult
	 * @throws KSPException 
	 * @throws DaoException 
	 */
	@SuppressWarnings("unchecked")
	public static ApiPageResult getApiPageResult(
					String sqlString,
					Boolean nativeQuery,
					Map.Entry<String, String> pageKey,
					Optional<HashMap<String,
					String>> parameters,
					Optional<HashMap<String, OrderByEnum>> orderBy,
					Integer pageSize
					) throws  KSPException, DaoException {

		StringBuilder sqlQuery = new StringBuilder();
		sqlQuery.append(" SELECT * FROM ( ");
		sqlQuery.append(" SELECT * FROM ( ");
		sqlQuery.append(sqlString);
		sqlQuery.append(" ) ");
		sqlQuery.append("WHERE ");
		sqlQuery.append(pageKey.getKey());
		sqlQuery.append(" > ");
		if (StringUtils.isNotBlank(pageKey.getValue())) {
			try { 
				Long.parseLong(new String(Base64Util.getBase64Decoder(pageKey.getValue()), StandardCharsets.UTF_8));
			} catch (Exception e) {
				throw new KSPException(ErrorConstants.OE003_errorCode,"Servis isteğinde gönderilen pageKey değeri geçersizdir.");
			}
			sqlQuery.append(new String(Base64Util.getBase64Decoder(pageKey.getValue()), StandardCharsets.UTF_8));

		} else
			sqlQuery.append(0);

		sqlQuery.append(" ORDER BY ");
		sqlQuery.append(pageKey.getKey());

		sqlQuery.append(" FETCH NEXT ");
		sqlQuery.append(pageSize + 1);
		sqlQuery.append(" ROWS ONLY ");
		sqlQuery.append(" ) ");

		orderBy.ifPresent(o -> {
			sqlQuery.append(" ORDER BY ");
			int index = 0;
			for (Map.Entry<String, OrderByEnum> entry : o.entrySet()) {
				sqlQuery.append(" ");
				sqlQuery.append(entry.getKey());
				sqlQuery.append(entry.getValue().toString());
				if (index != o.size() - 1)
					sqlQuery.append(" , ");
				index++;
			}
		});
		MkkLogger.log(MkkLevel.INFO, "sqlQuery => " + sqlQuery);
		StatelessSession session = HibernateUtil.getStatelessSession();
		Query<Object[]> query = Boolean.TRUE.equals(nativeQuery) ? session.createNativeQuery(sqlQuery.toString())
						: session.createQuery(sqlQuery.toString());

		parameters.ifPresent(p -> {
			for (Map.Entry<String, String> paramItem : p.entrySet()) {
				query.setParameter(paramItem.getKey(), paramItem.getValue());
			}
		});

		List<Object[]> list = query.list();

		ApiPageResult result = new ApiPageResult();

		result.setIsLastPage(list.size() <= pageSize);

		if (!list.isEmpty()) {

			if (list.size() == pageSize + 1) {
				list.remove(list.size() - 1);
			}
			result.setPageKey(Base64Util.getBase64Encoder(list.get(list.size() - 1)[0].toString().getBytes()));
			result.setResultset(list);
		}
		return result;
	}
}
