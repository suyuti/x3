package tr.com.mkk.ksp.account.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author osari
 * 
 */
public class TH112AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_LOAD_PRINT_MERGE_REGISTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_LOAD_PRINT_MERGE_REGISTRY)
 public static CSBag load(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;

			String siraNo = inBag.get("SIRA_NO").toString();
			String basimDurumu = inBag.get("BASIM_DURUMU").toString();
			String sicilNo = inBag.get("SICIL_NO").toString();
			String talepTarih1 = inBag.get("TALEP_TARIH1").toString();
			String talepTarih2 = inBag.get("TALEP_TARIH2").toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pmr.orderNo, pmr.oldRegNo, pmr.newRegNo, pmr.reqDate, pmr.reqTime, mu.mbrUsercode, pmr.printStat, pmr.printDate, ");
			queryBuilder.append("		pmr.printTime, pmr.arrivalStat, pmr.arrivalDate, pmr.arrivalTime, pmr.postalBarcode, pmr.address, pmr.objid  ");
			queryBuilder.append("  from PrintMergeRegistry as pmr, MbrUser as mu ");
			queryBuilder.append(" where pmr.mbrUserCodeOid = mu.objid ");

			if (StringUtils.isNotEmpty(siraNo))
				queryBuilder.append("and pmr.orderNo>=:siraNo ");

			if (StringUtils.isNotEmpty(basimDurumu))
				queryBuilder.append("and pmr.printStat=:printStat ");

			if (StringUtils.isNotEmpty(sicilNo))
				queryBuilder.append("and pmr.newRegNo=:newRegNo ");

			if (StringUtils.isNotEmpty(talepTarih1))
				queryBuilder.append("and pmr.reqDate>=to_date(:talepTarih1,'YYYYMMDD') ");

			if (StringUtils.isNotEmpty(talepTarih2))
				queryBuilder.append("and pmr.reqDate<=to_date(:talepTarih2,'YYYYMMDD') ");

			queryBuilder.append(" order by pmr.orderNo ");

			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode("TH112_MAX_ROW_COUNT", "").getKeyValue();
			if (StringUtils.isNotBlank(maxRowCountStr))
				maxRowCount = Integer.parseInt(maxRowCountStr);

			Query<Object[]> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setMaxResults(maxRowCount);

			if (StringUtils.isNotEmpty(siraNo))
				query.setParameter("siraNo", new BigDecimal(inBag.get("SIRA_NO").toString()));

			if (StringUtils.isNotEmpty(basimDurumu))
				query.setParameter("printStat", inBag.get("BASIM_DURUMU").toString());

			if (StringUtils.isNotEmpty(sicilNo))
				query.setParameter("newRegNo", new BigDecimal(inBag.get("SICIL_NO").toString()));

			if (StringUtils.isNotEmpty(talepTarih1))
				query.setParameter("talepTarih1", inBag.get("TALEP_TARIH1").toString());

			if (StringUtils.isNotEmpty(talepTarih2))
				query.setParameter("talepTarih2", inBag.get("TALEP_TARIH2").toString());

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] record = list.get(i);
				outBag.put("LIST", i, "ORDER_NO", record[0].toString());
				outBag.put("LIST", i, "OLD_REG_NO", record[1].toString());
				outBag.put("LIST", i, "NEW_REG_NO", record[2].toString());
				outBag.put("LIST", i, "REQUEST_DATE", new MKKDateTime(record[3].toString()).toDateString("/") + " " + record[4].toString());
				outBag.put("LIST", i, "USER_CODE", record[5].toString());
				outBag.put("LIST", i, "PRINT_STAT", record[6].toString());
				outBag.put("LIST", i, "PRINT_DATE", (null == record[7]) ? "" : new MKKDateTime(record[7].toString()).toDateString("/") + " " + record[8].toString());
				outBag.put("LIST", i, "ARRIVAL_STAT", record[9].toString());
				outBag.put("LIST", i, "ARRIVAL_DATE", ((null == record[10]) ? "" : new MKKDateTime(record[10].toString()).toDateString("/")) + (null == record[11] ? "" : " " + record[11].toString()));
				outBag.put("LIST", i, "POSTAL_BARCODE", (null == record[12]) ? "" : record[12].toString());
				outBag.put("LIST", i, "ADDRESS", (null == record[13]) ? "" : record[13].toString());
				outBag.put("LIST", i, "OBJID", record[14].toString());
			}

			// Pagination parameters
			setPaginationParams(outBag, "TH112_PAGE_SIZE", "TH112_MAX_ROW_COUNT", "TH112_SELECT_ALL_ALLOWED");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_UPDATE_PRINT_MERGE_REGISTRY)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spin = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_PRINT_MERGE_REGISTRY);
			boolean selected = false;

			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				boolean choose = inBag.get("LIST", i, "CHOOSE").toBoolean();

				if (choose) {
					selected = true;

					spin.put("OBJID", inBag.get("LIST", i, "OBJID").toString());
					spin.put("PRINT_STAT", inBag.get("LIST", i, "PRINT_STAT").toString());
					spin.put("ARRIVAL_STAT", inBag.get("LIST", i, "ARRIVAL_STAT").toString());
					spin.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_PRINT_MERGE_REGISTRY);
					ServiceExecuter.execute(spin);
				}
			}

			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}