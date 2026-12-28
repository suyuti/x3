/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CsvDailyLimitAU extends AuroraScreenUI {

	/**
	 * @param inBag input: - serviceName: MKK_COMMON_CSV_GET_DAILY_LIMITS
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_CSV_GET_DAILY_LIMITS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_CSV_GET_DAILY_LIMITS)
	public static CSBag getCsvDailyLimits(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		String mbrId = inBag.get("MBR_ID").toString();
		String msgFunction = inBag.get("MSG_FUNCTION").toString();
		String date = inBag.get("DATE").toString();
		String sqlStr = "";
		try {
			session = HibernateUtil.getSession();

			sqlStr = "select mbr.mbrId, cdl.csvMsgFunction.title, cdl.dailyLimit, cdl.processRow, cdl.objid " +
			        "from CSVDailyLimit cdl, Member mbr " +
			        "where cdl.mbrIdOid=mbr.objid " +
			        "and cdl.csvMsgFunction.objid=:msgFunction " +
			        "and cdl.processDate =to_date(:date,'YYYYMMDD') ";
			if (!mbrId.equals(""))
				sqlStr += "and mbr.mbrId=:mbrId ";
			sqlStr += "order by mbr.mbrId,cdl.csvMsgFunction.title ";

			Query<String[]> query = session.createQuery(sqlStr);
			query.setParameter("msgFunction", msgFunction);
			query.setParameter("date", date);
			if (StringUtils.isNotBlank(mbrId)) {
				query.setParameter("mbrId", mbrId);
			}
			List<String[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				outBag.put("OTABLE", i, "MBR_ID", row[0].toString());
				outBag.put("OTABLE", i, "MSG_FUNC_DESC", row[1].toString());
				outBag.put("OTABLE", i, "DAILY_LIMIT", row[2].toString());
				outBag.put("OTABLE", i, "PROCESS_ROW", row[3].toString());
				outBag.put("OTABLE", i, "LEFT_ROW", ((BigDecimal.valueOf(Double.parseDouble(row[2].toString()))).subtract(BigDecimal.valueOf(Double.parseDouble(row[3].toString())))).toString());
				outBag.put("OTABLE", i, "OBJID", row[4].toString());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;
	}

	/**
	 * @param inBag input: - serviceName: MKK_COMMON_CSV_GET_DAILY_LIMITS
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_CSV_UPDATE_DAILY_LIMITS)
	public static CSBag updateCsvDailyLimits(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			int typeCount = inBag.getSize("OTABLE");
			boolean selected = false;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("OTABLE", i, "FLAG").toString().equals("1")) {
					selected = true;
					break;
				}
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			SP spIn = new SP();
			spIn.impose(inBag.expose());

			// Oncelikle mesaj alinma islemi yapilir
			SP spMessOut = null;
			spMessOut = createMessage(inBag, KSPConstants.MANAGE, "CSV_DAILY_LIMIT_UPDATE", "MKK");
			spMessOut.put("ORDER_INDEX", 0);

			spIn.putAll(spMessOut);

			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("OTABLE", i, "FLAG").toString().equals("1")) {
					spIn.setServiceName(MksServiceEnum.MKK_COMMON_CSV_UPDATE_DAILY_LIMITS);
					spIn.put("OBJID", inBag.get("OTABLE", i, "OBJID").toString());
					spIn.put("INCREASE_ROW", inBag.get("OTABLE", i, "INCREASE_ROW").toString());
					ServiceExecuter.executeInNewTx(spIn);
				}
			}

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return outBag;
	}
}
