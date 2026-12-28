
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXTRA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MKK_DESTRUCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_APPROVE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REF_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_CHOOSE;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.UNKNOWNSHARE_BP12_MAX_ROW_COUNT;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.UNKNOWNSHARE_BP12_PAGESIZE;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.UNKNOWNSHARE_BP12_SELECT_ALL_ALLOWED;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Fizikselden Kaydiye Geçiş" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP12AU extends AuroraScreenUI {

	private static final String EXCEPTION_KEY_ANY_RECORD_MUST_BE_CHOOSE = "Herhangi bir kayıt seçilmiş olmalıdır.";
	private static final String EXCEPTION_KEY_YOU_DID_NOT_ANY_RECORD = "Herhangi bir kayıt seçmediniz.";
	private static final String NOTIF_KEY_ORDER_RECORDED_SUCCESFULLY = "Emir sisteme başarı ile kaydedilmiştir.";
	private static final String MSG_KEY_YOUR_MSG = "Mesajınız ";
	private static final String MSG_KEY_REF_NO_KEY = "AND SDE.DEMAT_REF_NO IN (";

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP12_DETAIL_KO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP12_DETAIL_KO)
	public static final CSBag getBP12DetailForKO(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		// IS_MKK_DESTRUCTION......................0 Fizikselden kaydiye geçiş
		// IS_MKK_DESTRUCTION......................1 MKK-imha
		try {

			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;
			StringBuilder where = new StringBuilder();

			boolean kontrol = inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION);

			if (kontrol) {
				if (inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1")) {
					StringBuilder queryBuilder = new StringBuilder();
					queryBuilder.append("SELECT im.mic.mic, ");
					queryBuilder.append("       im.isin.isin, ");
					queryBuilder.append("       sad.addDefCode, ");
					queryBuilder.append("       mb.mbrId, ");
					queryBuilder.append("       acc.mbrAccNo,");
					queryBuilder.append("       sc.refNo, ");
					queryBuilder.append("       sc.updateDate, ");
					queryBuilder.append("       sc.approvalDate, ");
					queryBuilder.append("       SUM(sc.amount) ");
					queryBuilder.append(" FROM  PhysicVirtueEntrance as sc, ");
					queryBuilder.append("       SecAdditionalDef     as sad, ");
					queryBuilder.append("       AccsInMbr            as acc, ");
					queryBuilder.append("       Member               as mb, ");
					queryBuilder.append("       IsinsMic             as im, ");
					queryBuilder.append("       Denomination         as dem ");
					queryBuilder.append("WHERE  sc.addDefOid=sad.objid ");
					queryBuilder.append("  AND  acc.account.objid=sc.invAccNoOid ");
					queryBuilder.append("  AND  sc.mbrIdOid=mb.objid ");
					queryBuilder.append("  AND  sc.isinMicOid=im.objid ");
					queryBuilder.append("  AND  sc.opStat=:opStat ");
					queryBuilder.append("  AND  sc.orderName = dem.series ");
					queryBuilder.append("  AND  nvl(sc.orderGroup, 'X') = nvl(dem.seriesGroup, 'X') ");
					queryBuilder.append("  AND  sc.shareName = dem.kupur ");
					queryBuilder.append("  AND 	sc.toBearerOrToName = dem.nomineeBearer ");
					queryBuilder.append("  AND 	sc.addDefOid = dem.secAdditionalDef ");
					queryBuilder.append("  AND  sc.currencyOid = dem.currCode ");
					queryBuilder.append("  AND  sc.startSrNo = dem.startSerialno ");
					queryBuilder.append("  AND  sc.endSrNo = dem.endSerialno ");
					queryBuilder.append("  AND  dem.destructionStat <> 'Y' ");

					if (!inBag.get(PARAM_KEY_ADD_DEF_CODE).toString().equals(""))
						queryBuilder.append("AND sad.addDefCode like :addDefCode ");
					
					if (!inBag.get(PARAM_KEY_ACC_NO).toString().equals(""))
						queryBuilder.append("AND acc.mbrAccNo like :accNo ");
					
					if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
						queryBuilder.append("AND mb.mbrId like :mbrCode ");
					
					if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
						queryBuilder.append("AND im.isin.isin like :isin ");
					
					if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
						queryBuilder.append("AND sc.refNo = :refNo ");
					
					if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
					        && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
						queryBuilder.append("AND sc.updateDate = to_date(:approveDate, 'YYYYMMDD') ");
					else if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
					        && !inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
						queryBuilder.append("AND sc.approvalDate = to_date(:approveDate, 'YYYYMMDD') ");

					queryBuilder.append("GROUP BY ");
					queryBuilder.append("im.mic.mic,");
					queryBuilder.append("im.isin.isin,");
					queryBuilder.append("sad.addDefCode,");
					queryBuilder.append("mb.mbrId,");
					queryBuilder.append("acc.mbrAccNo,");
					queryBuilder.append("sc.refNo,");
					queryBuilder.append("sc.updateDate,");
					queryBuilder.append("sc.approvalDate ");

					session = HibernateUtil.getSession();

					String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode(UNKNOWNSHARE_BP12_MAX_ROW_COUNT, "").getKeyValue();
					if (StringUtils.isNotBlank(maxRowCountStr))
						maxRowCount = Integer.parseInt(maxRowCountStr);

					Query<Object[]> query = session.createQuery(queryBuilder.toString());
					query.setMaxResults(maxRowCount);

					query.setParameter(QUERY_PARAM_OP_STAT, inBag.get(PARAM_KEY_OP_STAT).toString());
					if (!inBag.get(PARAM_KEY_ADD_DEF_CODE).toString().equals(""))
						query.setParameter(QUERY_PARAM_ADD_DEF_CODE, inBag.get(PARAM_KEY_ADD_DEF_CODE).toString());
					
					if (!inBag.get(PARAM_KEY_ACC_NO).toString().equals(""))
						query.setParameter(QUERY_PARAM_ACC_NO, inBag.get(PARAM_KEY_ACC_NO).toString());
					
					if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
						query.setParameter(QUERY_PARAM_MBR_CODE, inBag.get(PARAM_KEY_MBR_CODE).toString());
					
					if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
						query.setParameter(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
					
					if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
						query.setParameter(QUERY_PARAM_REF_NO, inBag.get(PARAM_KEY_REF_NO).toBigDecimal());
					
					if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals(""))
						query.setParameter(QUERY_PARAM_APPROVE_DATE, inBag.get(PARAM_KEY_APPROVE_DATE).toString());

					List<Object[]> list = query.list();
					for (int i = 0; i < list.size(); i++) {
						Object[] record = list.get(i);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MIC, (String) record[0]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ISIN, (String) record[1]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ADD_DEF, (String) record[2]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MBR_ID, (String) record[3]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_INV_ACC_NO, (String) record[4]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_REF_NO, ((BigDecimal) record[5]).toString());
						if (inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION) && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
							outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_APPROVE_DATE, record[6] == null ? "" : record[6].toString());
						else
							outBag.put(PARAM_KEY_OTABLE, i, KSPParameterConstants.PARAM_KEY_APPROVE_DATE, record[7] == null ? "" : record[7].toString());
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_TOTAL_AMOUNT, ((BigDecimal) record[8]).toString());
					}

					setPaginationParams(outBag, UNKNOWNSHARE_BP12_PAGESIZE, UNKNOWNSHARE_BP12_MAX_ROW_COUNT, UNKNOWNSHARE_BP12_SELECT_ALL_ALLOWED);

				}
				else {

					where.append("select im.mic.mic,im.isin.isin,sad.addDefCode,mb.mbrId,acc.mbrAccNo,sc.refNo, sc.updateDate, sc.approvalDate, SUM(sc.amount) ");
					where.append("  from PhysicVirtueEntrance as sc, SecAdditionalDef as sad, AccsInMbr as acc, Member as mb, IsinsMic as im ");
					where.append(" where sc.addDefOid=sad.objid and acc.account.objid=sc.invAccNoOid and sc.mbrIdOid=mb.objid ");
					where.append("   and sc.isinMicOid=im.objid and sc.opStat=:opStat ");

					if (!inBag.get(PARAM_KEY_ADD_DEF_CODE).toString().equals(""))
						where.append("and sad.addDefCode like :addDefCode ");
					
					if (!inBag.get(PARAM_KEY_ACC_NO).toString().equals(""))
						where.append( "and acc.mbrAccNo like :accNo ");
					
					if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
						where.append( "and mb.mbrId like :mbrCode ");
					
					if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
						where.append("and im.isin.isin like :isin ");
					
					if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
						where.append("and sc.refNo = :refNo ");
					
					if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
					        && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
						where.append("and sc.updateDate = to_date(:approveDate, 'YYYYMMDD') ");
					else if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
					        && !inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
						where.append("and sc.approvalDate = to_date(:approveDate, 'YYYYMMDD') ");

					where.append("group by im.mic.mic,im.isin.isin,sad.addDefCode,mb.mbrId,acc.mbrAccNo,sc.refNo,sc.updateDate,sc.approvalDate ");

					String maxRowCountStr = CacheUtil.getGeneralParamValue(UNKNOWNSHARE_BP12_MAX_ROW_COUNT, "");
					if (StringUtils.isNotBlank(maxRowCountStr))
						maxRowCount = Integer.parseInt(maxRowCountStr);

					session = HibernateUtil.getSession();
					Query<Object[]> query = session.createQuery(where.toString());
					query.setMaxResults(maxRowCount);

					query.setParameter(QUERY_PARAM_OP_STAT, inBag.get(PARAM_KEY_OP_STAT).toString());
					if (!inBag.get(PARAM_KEY_ADD_DEF_CODE).toString().equals(""))
						query.setParameter(QUERY_PARAM_ADD_DEF_CODE, inBag.get(PARAM_KEY_ADD_DEF_CODE).toString());
					
					if (!inBag.get(PARAM_KEY_ACC_NO).toString().equals(""))
						query.setParameter(QUERY_PARAM_ACC_NO, inBag.get(PARAM_KEY_ACC_NO).toString());
					
					if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
						query.setParameter(QUERY_PARAM_MBR_CODE, inBag.get(PARAM_KEY_MBR_CODE).toString());
					
					if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
						query.setParameter(QUERY_PARAM_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
					
					if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
						query.setParameter(QUERY_PARAM_REF_NO, inBag.get(PARAM_KEY_REF_NO).toBigDecimal());
					
					if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals(""))
						query.setParameter(QUERY_PARAM_APPROVE_DATE, inBag.get(PARAM_KEY_APPROVE_DATE).toString());

					List<Object[]> list = query.list();
					for (int i = 0; i < list.size(); i++) {
						Object[] record = list.get(i);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MIC, (String) record[0]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ISIN, (String) record[1]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ADD_DEF, (String) record[2]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MBR_ID, (String) record[3]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_INV_ACC_NO, (String) record[4]);
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_REF_NO, ((BigDecimal) record[5]).toString());
						if (inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION) && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
							outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_APPROVE_DATE, record[6] == null ? "" : record[6].toString());
						else
							outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_APPROVE_DATE, record[7] == null ? "" : record[7].toString());
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_TOTAL_AMOUNT, ((BigDecimal) record[8]).toString());
					}

					setPaginationParams(outBag, UNKNOWNSHARE_BP12_PAGESIZE, UNKNOWNSHARE_BP12_MAX_ROW_COUNT, UNKNOWNSHARE_BP12_SELECT_ALL_ALLOWED);
				}
			}

			else {

				where.append("select im.mic.mic,im.isin.isin,sad.addDefCode,mb.mbrId,acc.mbrAccNo,sc.refNo, sc.updateDate, sc.approvalDate, SUM(sc.amount) ");
				where.append("  from PhysicVirtueEntrance as sc, SecAdditionalDef as sad, AccsInMbr as acc, Member as mb, IsinsMic as im ");
				where.append(" where sc.addDefOid=sad.objid and acc.account.objid=sc.invAccNoOid and sc.mbrIdOid=mb.objid ");
				where.append("   and sc.isinMicOid=im.objid and sc.opStat=:opStat ");

				if (!inBag.get(PARAM_KEY_ADD_DEF_CODE).toString().equals(""))
					where.append("and sad.addDefCode like :addDefCode ");
				
				if (!inBag.get(PARAM_KEY_ACC_NO).toString().equals(""))
					where.append("and acc.mbrAccNo like :accNo ");
				
				if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
					where.append("and mb.mbrId like :mbrCode ");
				
				if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
					where.append("and im.isin.isin like :isin ");
				
				if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
					where.append("and sc.refNo = :refNo ");
				
				if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
				        && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
					where.append("and sc.updateDate = to_date(:approveDate, 'YYYYMMDD') ");
				else if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
				        && !inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
					where.append("and sc.approvalDate = to_date(:approveDate, 'YYYYMMDD') ");

				where.append("group by im.mic.mic,im.isin.isin,sad.addDefCode,mb.mbrId,acc.mbrAccNo,sc.refNo,sc.updateDate,sc.approvalDate ");

				String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode(UNKNOWNSHARE_BP12_MAX_ROW_COUNT, "").getKeyValue();
				if (StringUtils.isNotBlank(maxRowCountStr))
					maxRowCount = Integer.parseInt(maxRowCountStr);

				session = HibernateUtil.getSession();
				Query<Object[]> query = session.createQuery(where.toString());
				query.setMaxResults(maxRowCount);

				query.setParameter(QUERY_PARAM_OP_STAT, inBag.get(PARAM_KEY_OP_STAT).toString());
				if (!inBag.get(PARAM_KEY_ADD_DEF_CODE).toString().equals(""))
					query.setParameter(QUERY_PARAM_ADD_DEF_CODE, inBag.get(PARAM_KEY_ADD_DEF_CODE).toString());
				
				if (!inBag.get(PARAM_KEY_ACC_NO).toString().equals(""))
					query.setParameter(QUERY_PARAM_ACC_NO, inBag.get(PARAM_KEY_ACC_NO).toString());
				
				if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
					query.setParameter(QUERY_PARAM_MBR_CODE, inBag.get(PARAM_KEY_MBR_CODE).toString());
				
				if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
					query.setParameter(QUERY_PARAM_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
				
				if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
					query.setParameter(QUERY_PARAM_REF_NO, inBag.get(PARAM_KEY_REF_NO).toBigDecimal());
				
				if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals(""))
					query.setParameter(QUERY_PARAM_APPROVE_DATE, inBag.get(PARAM_KEY_APPROVE_DATE).toString());

				List<Object[]> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					Object[] record = list.get(i);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MIC, (String) record[0]);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ISIN, (String) record[1]);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ADD_DEF, (String) record[2]);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MBR_ID, (String) record[3]);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_INV_ACC_NO, (String) record[4]);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_REF_NO, ((BigDecimal) record[5]).toString());
					if (inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION) && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_APPROVE_DATE, record[6] == null ? "" : record[6].toString());
					else
						outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_APPROVE_DATE, record[7] == null ? "" : record[7].toString());
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_TOTAL_AMOUNT, ((BigDecimal) record[8]).toString());
				}

				setPaginationParams(outBag, UNKNOWNSHARE_BP12_PAGESIZE, UNKNOWNSHARE_BP12_MAX_ROW_COUNT, UNKNOWNSHARE_BP12_SELECT_ALL_ALLOWED);

			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Fizikselden Kaydiye Geçiş bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan girilmiş olan Fizikselden Kaydiye Geçiş bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Sisteme kaydedilecek olan kaydın kaydedilme durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP12_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		if (typeCount == 0)
			ExceptionHandler.throwCSException("Kayıt Girmiş olmalısınız.");

		CSBag outBag = new CSBag();
		SP spin = new SP();
		String msg = "";
		String error = ErrorConstants._0000_errorCode;
		String refNo = "";
		SP spGV = new SP();
		int order = 0;

		try {
			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP12,
			        CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			BigDecimal refNbr = new BigDecimal(UnknownShareUtil.getRefNo("SEQ_UNKNOWN_REF_NO"));

			spin.put(PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_MBR_ID).toString());
			spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
			spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC).toString());
			spin.put(PARAM_KEY_ADD_DEF, inBag.get(PARAM_KEY_ADD_DEF).toString());
			spin.put(PARAM_KEY_INV_ACC_NO, inBag.get(PARAM_KEY_INV_ACC_NO).toString());

			String kupurDoviz = inBag.get("DOVIZ_KUPUR").toString();
			BigDecimal totalAmount = new BigDecimal(inBag.get(PARAM_KEY_TOTAL_AMOUNT).toString());
			BigDecimal totalAmountReel = new BigDecimal(0);

			for (int i = 0; i < typeCount; i++) {
				BigDecimal bigdecimalBir = new BigDecimal(1);
				BigDecimal strSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 0).toString());
				BigDecimal endSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 1).toString());
				BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(bigdecimalBir);
				BigDecimal kupur = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 5).toString());

				BigDecimal temp = intStrEndSeriNo.multiply(kupur);

				if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL)) {
					String errorMsg = "Adet sıfırdan sonra 4 hane olmalıdır.";
					temp = numberControl(temp, 4, RoundingMode.UNNECESSARY, ErrorConstants.TM427_errorCode, errorMsg);
				}
				totalAmountReel = totalAmountReel.add(temp);
			}

			if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL)) {
				String errorMsg = "Toplam adet sıfırdan sonra 3 hane olmalıdır.";
				totalAmountReel = numberControl(totalAmountReel, 3, RoundingMode.UNNECESSARY, ErrorConstants.TM425_errorCode, errorMsg);
			}

			if ((totalAmountReel).subtract(totalAmount).signum() != 0) {
				if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL))
					throw new KSPException(ErrorConstants.B058_errorCode, "Toplam tutar yanlış");

				else if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRY))
					throw new KSPException(ErrorConstants.B057_errorCode, "Toplam tutar yanlış");
			}

			int totalCertCount = 0;
			BigDecimal bigdecimalBir = new BigDecimal(1);

			/* Tevdiat Sertifika adedi kontrolünde kullanılacaktır. */
			for (int i = 0; i < typeCount; i++) {
				BigDecimal strSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 0).toString());
				BigDecimal endSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 1).toString());
				BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(bigdecimalBir);
				totalCertCount += intStrEndSeriNo.intValue();
			}

			int maxCertCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("BP12_CSV_TEVDIAT_SERTIFIKA_COUNT", "0").getKeyValue());

			if (totalCertCount > maxCertCount)
				throw new KSPException(ErrorConstants.X009_errorCode,
				        "Tevdiat sertifika adedi toplami limiti asmaktadir, tevdiat kayitlarini tekrar gönderiniz.");

			for (int i = 0; i < typeCount; i++) {
				order = i + 1;
				spin.put("STR_SERI_NO",      inBag.get(PARAM_KEY_ITABLE, i, 0).toString());
				spin.put("END_SERI_NO",      inBag.get(PARAM_KEY_ITABLE, i, 1).toString());
				spin.put("AMOUNT",           inBag.get(PARAM_KEY_ITABLE, i, 2).toString());
				spin.put("TERTIP",           inBag.get(PARAM_KEY_ITABLE, i, 3).toString());
				spin.put("TERTIP_GRUBU",     inBag.get(PARAM_KEY_ITABLE, i, 4).toString());
				spin.put("KUPUR",            inBag.get(PARAM_KEY_ITABLE, i, 5).toString());
				spin.put("DOVIZ_KUPUR",      kupurDoviz);
				spin.put("HAMILINE_NAMA",    inBag.get(PARAM_KEY_ITABLE, i, 6).toString());
				spin.put("TEMETTU_KUPON_NO", inBag.get(PARAM_KEY_ITABLE, i, 7).toString());
				spin.put("RUCHAN_KUPON_NO",  inBag.get(PARAM_KEY_ITABLE, i, 8).toString());
				spin.put(PARAM_KEY_ORDER_INDEX, new BigDecimal("1"));
				spin.put(PARAM_KEY_REF_NO, refNbr.toString());

				spin.setServiceName(MksServiceEnum.BP12_NEW);
				spGV = serviceExecuterBP12New(spin, order);

			}

			makeNotification(spGV, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.", "1", true);

			boolean hasPrivilege = hasPrivilege(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_APPROVE_BP12, spin.getAsString(PARAM_KEY_SENDER_MEMBER),
			        spin.getAsString(PARAM_KEY_SENDER), true);

			if (hasPrivilege) {
				spin.remove("MSG_FUNCTION_OID");
				spin.put("PURPOSE", UnknownShareConstants.PURPOSE_APPROVE_BP12);
				spin.setServiceName(MksServiceEnum.BP12_APPROVE);
				spGV = ServiceExecuter.execute(spin);

				refNo = spGV.getAsString(PARAM_KEY_REF_NO);
			}

			msg = MSG_KEY_YOUR_MSG + spin.getAsString(PARAM_KEY_MESSAGE_ID) + " mesaj ve " + spGV.getAsString(PARAM_KEY_REF_NO)
			        + " referans numarası ve ile sistemimize kaydedilmiştir." + "\n";
	
			String refNoStr = MSG_KEY_REF_NO_KEY + refNo + ")";

			outBag.put(PARAM_KEY_ERROR_CODE, error);
			outBag.put(PARAM_KEY_REF_NO, refNo);
			outBag.put(PARAM_KEY_EXTRA, refNoStr);

			createSuccessScreenMessage(outBag, spin.getAsString(PARAM_KEY_MESSAGE_ID), msg);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	private static SP serviceExecuterBP12New(SP spin, int order) throws CSException, KSPException {
		SP serviceSP = new SP();
		try {
			serviceSP = ServiceExecuter.execute(spin);
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(order + ". SATIR HATALI\n" + e1.getCode() + ": " + e1.getMessage());
		}
		return serviceSP;
	}

	public static BigDecimal numberControl(BigDecimal number, int scale, RoundingMode roundingMode, String errorConstCode, String errorMsg) throws KSPException {

		try {
			number = number.divide(new BigDecimal(1000000), scale, roundingMode);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(errorConstCode, errorMsg);
		}
		return number;
	}

	public static boolean hasPrivilege(CSBag inBag, String msgType, String msgFunction, String mbrID, String userCode, boolean throwPrivilageError) throws KSPException {
		boolean hasPrivilege = false;
		try {
			askForPrivilage(inBag, msgType, msgFunction, mbrID, userCode, throwPrivilageError);
			hasPrivilege = true;
		}
		catch (Exception e2) {
			MkkLogger.log(MkkLevel.ERROR, "save is failed !!", e2);
		}

		return hasPrivilege;
	}

	/**
	 * Fizikselden Kaydiye Geçiş bilgileri onay/iptal emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden onay/iptal işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/iptal durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP12_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		boolean selected = false;
		for (int i = 0; i < typeCount; i++) {
			if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
				selected = true;
				break;
			}
		}
		if (!selected)
			ExceptionHandler.throwCSException(EXCEPTION_KEY_ANY_RECORD_MUST_BE_CHOOSE);

		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();
		int orderIndex = 1;

		try {
			String button = inBag.get("button").toString();

			if (StringUtils.isEmpty(button))
				ExceptionHandler.throwCSException("ORDER Tipi tanımsız");

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("ONAY") ? UnknownShareConstants.PURPOSE_APPROVE_BP12 : UnknownShareConstants.PURPOSE_CANCEL_BP12,
			        CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			if (button.equals("ONAY")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						serviceExecuterBP12Operations(spin, orderIndex, MksServiceEnum.BP12_APPROVE, orderResult, false);
						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_ANY_RECORD);
				}
			}
			else if (button.equals("IPTAL")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						serviceExecuterBP12Operations(spin, orderIndex, MksServiceEnum.BP12_CANCEL, orderResult, false);
						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_ANY_RECORD);
				}
			}
			else {
				ExceptionHandler.throwCSException("Basılmış olan button algılanamadı");
			}

			outBag = UnknownShareUtil.putSuccessScreenMessageAndRefNo(outBag, orderResult, spin);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP12_PROCESS_KO_IPTAL)
	public static CSBag processKOIptal(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		boolean selected = false;
		for (int i = 0; i < typeCount; i++) {
			if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
				selected = true;
				break;
			}
		}
		if (!selected)
			ExceptionHandler.throwCSException(EXCEPTION_KEY_ANY_RECORD_MUST_BE_CHOOSE);

		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		SP spin = new SP();
		int orderIndex = 1;

		try {
			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_CANCEL_ACCEPT_BP12,
			        CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			for (int i = 0; i < typeCount; i++) {
				if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
					spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
					orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
					serviceExecuterBP12Operations(spin, orderIndex, MksServiceEnum.BP12_CANCEL_ACCEPT, orderResult, false);
					orderIndex++;
				}
			}

			outBag = UnknownShareUtil.putSuccessScreenMessageAndRefNo(outBag, orderResult, spin);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP12_PROCESS_KO)
	public static CSBag processKO(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		boolean selected = false;
		boolean isMKKDestruction = false;
		for (int i = 0; i < typeCount; i++) {
			if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
				selected = true;
				break;
			}
		}
		if (!selected)
			ExceptionHandler.throwCSException(EXCEPTION_KEY_ANY_RECORD_MUST_BE_CHOOSE);

		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();
		int orderIndex = 1;

		try {

			if (inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION) && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
				isMKKDestruction = true;

			String button = inBag.get("button").toString();
			String mkkDestructionStr = (isMKKDestruction ? UnknownShareConstants.PURPOSE_DESTRUCTION_BP12 : UnknownShareConstants.PURPOSE_ACCEPT_BP12);
			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("ONAY")
			        ? mkkDestructionStr
			        : UnknownShareConstants.PURPOSE_REFUSE_BP12, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			if (button.equals("ONAY")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						MksServiceEnum serviceName = isMKKDestruction ? MksServiceEnum.BP12_DESTRUCTION : MksServiceEnum.BP12_ACCEPT;
						serviceExecuterBP12Operations(spin, orderIndex, serviceName, orderResult, true);
						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_ANY_RECORD);
				}
			}
			else if (button.equals("IPTAL")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(KSPParameterConstants.PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						serviceExecuterBP12Operations(spin, orderIndex, MksServiceEnum.BP12_REFUSE, orderResult, false);
						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_ANY_RECORD);
				}
			}
			else {
				ExceptionHandler.throwCSException("Basılmış olan button algılanamadı");
			}

			outBag = UnknownShareUtil.putSuccessScreenMessageAndRefNo(outBag, orderResult, spin);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static SP serviceExecuterBP12Operations(SP spin, int orderIndex, MksServiceEnum serviceNameEnum, SP orderResult, boolean isRefNo) throws KSPException {
		SP serviceSP = new SP();
		try {
			spin.put(PARAM_KEY_ORDER_INDEX, orderIndex);
			spin.setServiceName(serviceNameEnum);
			serviceSP = ServiceExecuter.executeInNewTx(spin);
			if (isRefNo)
				spin.put(PARAM_KEY_REF_NO, serviceSP.getAsString(PARAM_KEY_REF_NO));

			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, NOTIF_KEY_ORDER_RECORDED_SUCCESFULLY);
			if (!serviceNameEnum.equals(MksServiceEnum.BP12_CANCEL))
				orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_REF_NO, serviceSP.getAsString(PARAM_KEY_REF_NO));
		}
		catch (KSPException e) {
			makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, e.getCode());
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, e.getMessage());
		}
		return serviceSP;
	}
}
