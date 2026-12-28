package tr.com.mkk.ksp.income;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.GipIsin;
import tr.com.mkk.ksp.income.orm.GipIsinEntry;

@Component(name = MksComponent.Income)
public class GE80 {

	/**
	 * INCOME_NEW_GIP_ISIN
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_NEW_GIP_ISIN)
	public SP newGipIsin(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			if (ServiceExecuter.execute(
					SPUtil.copyValuesIntoSP(spIn, new SP(), new String[] { "ISIN" })
							.setServiceName(MksServiceEnum.INCOME_GET_GIP_ISINS))
					.getSize("GIP_ISINS") > 0) {
				throw new KSPException(ErrorConstants.GE054_errorCode, "Kıymete ait tanımlı kayıt olmamalıdır.");
			}

			GipIsinEntry gie = new GipIsinEntry();

			SP isinSp = ServiceExecuter.execute(
					SPUtil.copyValuesIntoSP(spIn, new SP(), new String[] { "ISIN" }).setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC));

			Date entryDate = MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("ENTRY_DATE"));
			Date cancelDate = MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("CANCEL_DATE"));

			MKKDateTimeUtil.validateDates(entryDate, cancelDate);
			validateEntry(isinSp.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"), KSPConstants.OP_STAT_GIRIS);

			gie.setIsinMicOid(isinSp.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));
			gie.setCommisionMultiplier(spIn.get("COMM_MULTIPLIER").toBigDecimal());
			gie.setEntryDate(entryDate);
			gie.setCancelDate(cancelDate);
			gie.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			gie.setOpStat(KSPConstants.OP_STAT_GIRIS);
			session.save(gie);
			session.flush();

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "işlem basarili bir sekilde tamamlanmistir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * INCOME_GET_GIP_ISINS
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_GET_GIP_ISINS)
	public SP getGipIsins(SP spIn) throws KSPException {

		Session session = null;
		SP spout = new SP();
		try {

			String isin = spIn.existsKey("ISIN") ? spIn.getAsString("ISIN") : "";

			String opStat = spIn.existsKey("OP_STAT") ? spIn.getAsString("OP_STAT") : "";

			session = HibernateUtil.getSession();

			Query q = null;
			if (!spIn.existsKey("ENTRY")) {
				String sqlStr = "select gi.objid, im.isin.isin, im.isin.isinDesc, gi.commisionMultiplier, gi.entryDate, gi.cancelDate " +
						"from GipIsin gi, IsinsMic im " +
						"where gi.isinMicOid = im.objid " +
						(StringUtils.isNotBlank(isin) ? "and im.isin.isin=:isn " : "");
				q = session.createQuery(sqlStr);
				if (StringUtils.isNotBlank(isin))
					q.setParameter("isn", isin);
			}
			else {
				String sqlStr = "select gie.objid, im.isin.isin, im.isin.isinDesc, gie.commisionMultiplier, gie.entryDate, gie.cancelDate " +
						"from GipIsinEntry gie, IsinsMic im " +
						"where gie.isinMicOid = im.objid and gie.opStat=:opStat " +
						(StringUtils.isNotBlank(isin) ? "and im.isin.isin=:isn " : "");
				q = session.createQuery(sqlStr);
				q.setParameter("opStat", opStat);
				if (StringUtils.isNotBlank(isin))
					q.setParameter("isn", isin);
			}

			List l = q.list();

			for (int i = 0; i < l.size(); i++) {
				Object[] row = (Object[]) l.get(i);
				spout.put("GIP_ISINS", i, "OBJID", (String) row[0]);
				spout.put("GIP_ISINS", i, "ISIN", (String) row[1]);
				spout.put("GIP_ISINS", i, "ISIN_DESC", (String) row[2]);
				spout.put("GIP_ISINS", i, "COMM_MULTIPLIER", (BigDecimal) row[3]);
				spout.put("GIP_ISINS", i, "ENTRY_DATE", (row[4] != null) ? MKKDateTimeUtil.formatAsMKKDate((Date) row[4]) : "");
				spout.put("GIP_ISINS", i, "CANCEL_DATE", (row[5] != null) ? MKKDateTimeUtil.formatAsMKKDate((Date) row[5]) : "");
			}
			spout.put("ROW_COUNT", l.size());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * INCOME_UPDATE_GIP_ISIN
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_UPDATE_GIP_ISIN)
	public SP updateGipIsin(SP spIn) throws KSPException {

		Session session = null;
		try {

			SP gipIsin = validateAndGetGipIsinRecord(spIn.getAsString("ISIN"));

			session = HibernateUtil.getSession();

			GipIsin gi = session.get(GipIsin.class, gipIsin.get("GIP_ISINS", 0, "OBJID").toString());

			BigDecimal commMult = spIn.get("COMM_MULTIPLIER").toBigDecimal();
			Date entryDate = MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("ENTRY_DATE"));
			Date cancelDate = MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("CANCEL_DATE"));

			MKKDateTimeUtil.validateDates(entryDate, cancelDate);
			validateEntry(gi.getIsinMicOid(), KSPConstants.OP_STAT_GUNCELLEME);

			GipIsinEntry gie = new GipIsinEntry();
			gie.setIsinMicOid(gi.getIsinMicOid());
			gie.setCommisionMultiplier(commMult);
			gie.setEntryDate(entryDate);
			gie.setCancelDate(cancelDate);
			gie.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			gie.setOpStat(KSPConstants.OP_STAT_GUNCELLEME);
			gie.setGipIsinOid(gi.getObjid());

			session.save(gie);
			session.flush();

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "işlem basarili bir sekilde tamamlanmistir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * INCOME_DELETE_GIP_ISIN
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_DELETE_GIP_ISIN)
	public SP deleteGipIsin(SP spIn) throws KSPException {

		Session session = null;
		try {
			SP gipIsin = validateAndGetGipIsinRecord(spIn.getAsString("ISIN"));
			session = HibernateUtil.getSession();

			GipIsin gi = session.get(GipIsin.class, gipIsin.get("GIP_ISINS", 0, "OBJID").toString());
			validateEntry(gi.getIsinMicOid(), KSPConstants.OP_STAT_SILME);
			GipIsinEntry gie = new GipIsinEntry();
			gie.setCancelDate(gi.getCancelDate());
			gie.setCommisionMultiplier(gi.getCommisionMultiplier());
			gie.setEntryDate(gi.getEntryDate());
			gie.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			gie.setIsinMicOid(gi.getIsinMicOid());
			gie.setOpStat(KSPConstants.OP_STAT_SILME);
			gie.setGipIsinOid(gi.getObjid());
			session.save(gie);
			session.flush();
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "işlem basarili bir sekilde tamamlanmistir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	private static SP validateAndGetGipIsinRecord(String isin) throws KSPException {

		SP gipIsin = ServiceExecuter.execute(new SP().put("ISIN", isin).setServiceName(MksServiceEnum.INCOME_GET_GIP_ISINS));

		if (gipIsin.getSize("GIP_ISINS") < 1) {
			throw new KSPException(ErrorConstants.GE056_errorCode, "Kıymete ait tanımlı kayıt olmalıdır.");
		}
		return gipIsin;
	}

	private static void validateEntry(String isinMicOid, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select gie from GipIsinEntry gie where gie.opStat in (:opStatGR"
					+ (opStat.equals(KSPConstants.OP_STAT_SILME) || opStat.equals(KSPConstants.OP_STAT_GUNCELLEME) ? ", :opStatGN, :opStatSG" : "")
					+ ") and gie.isinMicOid=:isinMicOid and gie.appCanMsgIdOid is null ");

			query.setParameter("opStatGR", KSPConstants.OP_STAT_GIRIS);
			if (opStat.equals(KSPConstants.OP_STAT_SILME) || opStat.equals(KSPConstants.OP_STAT_GUNCELLEME)) {
				query.setParameter("opStatGN", KSPConstants.OP_STAT_GUNCELLEME);
				query.setParameter("opStatSG", KSPConstants.OP_STAT_SILME);
			}
			query.setParameter("isinMicOid", isinMicOid);
			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.GE064_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}