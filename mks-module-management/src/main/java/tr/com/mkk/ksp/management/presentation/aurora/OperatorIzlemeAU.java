package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class OperatorIzlemeAU extends AuroraScreenUI {


	/**
	 * ServiceName : MKK_MANAGEMENT_GET_RUN_OPERATION
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_RUN_OPERATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_RUN_OPERATION)
 public static CSBag getRunOperation(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String tarih = inBag.get("DATE").toString();
			String startTime = inBag.get("START_TIME").toString();
			String endTime = inBag.get("END_TIME").toString();

			if (StringUtils.isEmpty(tarih))
				ExceptionHandler.throwCSException("Tarih bilgisi dolu olmalıdır.");
			if (StringUtils.isNotEmpty(startTime) && StringUtils.isNotEmpty(endTime)) {
				if (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(endTime), new MKKDateTime(startTime)))
					ExceptionHandler.throwCSException("bitiş saati başlangıç saatinden büyük olmalıdır.");
			}

			session = HibernateUtil.getSession();
			StringBuilder query1 = new StringBuilder();
			query1.append(" SELECT BD.BATCH_NAME, BR.JOB_DESC, TO_CHAR (BR.RUN_DATE, 'HH24:MI:SS'), TO_CHAR (BR.END_DATE, 'HH24:MI:SS') ");
			query1.append(" FROM BATCH_DEFS BD, BATCH_RUNS BR ");
			query1.append("  WHERE BD.OBJID = BR.BATCH_DEF_OID  ");
			if(StringUtils.isNotBlank(tarih))
				query1.append(" AND BR.RUN_DATE >= :tarih ");
			if (StringUtils.isNotBlank(startTime))
				query1.append(" AND TO_CHAR (BR.RUN_DATE, 'HH24MISS') >= :startTime ");
			if (StringUtils.isNotBlank(endTime))
				query1.append("  AND TO_CHAR (BR.RUN_DATE, 'HH24MISS') <= :endTime  ");

			Query<?> querylist = session.createSQLQuery(query1.toString());

			if (StringUtils.isNotEmpty(tarih))
				querylist.setDate("tarih", new MKKDateTime(tarih).getTime());
			if (StringUtils.isNotEmpty(startTime))
				querylist.setParameter("startTime", startTime);
			if (StringUtils.isNotEmpty(endTime))
				querylist.setParameter("endTime", endTime);

			List list = querylist.list();
			Object[] rows = null;
			for (int i = 0; i < list.size(); i++) {
				rows = (Object[]) list.get(i);
				outBag.put("PERIYODIC", i, "BATCH_NAME", null != (String) rows[0] ? (String) rows[0] : "");
				outBag.put("PERIYODIC", i, "JOB_DESC", null != (String) rows[1] ? (String) rows[1] : "");
				outBag.put("PERIYODIC", i, "RUN_TIME", null != String.valueOf(rows[2]) ? String.valueOf(rows[2]) : "");
				outBag.put("PERIYODIC", i, "END_TIME", null != String.valueOf(rows[3]) ? String.valueOf(rows[3]) : "");

			}

			StringBuilder query2 = new StringBuilder();
			query2.append(" SELECT ED.ENGINE_NAME, COUNT(*) ");
			query2.append("   FROM ENGINE_DEFS ED, ENGINE_RUNS ER ");
			query2.append("   WHERE     ER.ENGINE_OID = ED.OBJID  ");
			if (StringUtils.isNotBlank(tarih))
				query2.append("   AND TRUNC(ER.ENGINE_START_DATE) = :tarih ");
			if (StringUtils.isNotBlank(startTime))
				query2.append("   AND TO_CHAR (ER.ENGINE_START_DATE, 'HH24MISS') >= :startTime ");
			if (StringUtils.isNotBlank(endTime))
				query2.append("  AND TO_CHAR (ER.ENGINE_END_DATE, 'HH24MISS') <= :endTime  ");
			query2.append("    GROUP BY ED.ENGINE_NAME  ");
			Query<?> querylistMotor = session.createSQLQuery(query2.toString());

			if (StringUtils.isNotEmpty(tarih))
				querylistMotor.setDate("tarih", new MKKDateTime(tarih).getTime());
			if (StringUtils.isNotEmpty(startTime))
				querylistMotor.setParameter("startTime", startTime);
			if (StringUtils.isNotEmpty(endTime))
				querylistMotor.setParameter("endTime", endTime);

			List listMotor = querylistMotor.list();
			Object[] rowsMotor = null;
			for (int i = 0; i < listMotor.size(); i++) {
				rowsMotor = (Object[]) listMotor.get(i);
				outBag.put("MOTOR", i, "MOTOR_NAME", null != (String) rowsMotor[0] ? (String) rowsMotor[0] : "");
				outBag.put("MOTOR", i, "COUNT", null != String.valueOf(rowsMotor[1]) ? String.valueOf(rowsMotor[1]) : "");

			}

			StringBuilder query3 = new StringBuilder();
			query3.append("  SELECT UPPER(MC.CHANNEL_NAME), COUNT (*), SUM (NVL (M.ORDER_COUNT, 1)) ");
			query3.append("   FROM MESSAGES M, MESSAGE_CHANNELS MC, MSG_FUNCTIONS MF, MEMBERS MBR ");
			query3.append("   WHERE M.MSG_CHANNEL = MC.CHANNEL_ID  ");
			query3.append("   AND M.MSG_FUNCTION_OID = MF.OBJID");
			query3.append("   AND MBR.OBJID = M.SDR_MBR_ID_OID");

			if (StringUtils.isNotBlank(tarih))
				query3.append("   AND M.RECEIVED_DATE = :tarih ");
			if (StringUtils.isNotBlank(startTime))
				query3.append("   AND TO_CHAR (M.CREATION_DATE, 'HH24MISS') >= :startTime ");
			if (StringUtils.isNotBlank(endTime))
				query3.append("  AND TO_CHAR (M.CREATION_DATE, 'HH24MISS') <= :endTime  ");
			query3.append("    GROUP BY  MC.CHANNEL_NAME  ");

			Query<?> querylistMesaj = session.createSQLQuery(query3.toString());

			if (StringUtils.isNotEmpty(tarih))
				querylistMesaj.setDate("tarih", new MKKDateTime(tarih).getTime());
			if (StringUtils.isNotEmpty(startTime))
				querylistMesaj.setParameter("startTime", startTime);
			if (StringUtils.isNotEmpty(endTime))
				querylistMesaj.setParameter("endTime", endTime);

			List listMesaj = querylistMesaj.list();
			Object[] rowsMesaj = null;
			for (int i = 0; i < listMesaj.size(); i++) {
				rowsMesaj = (Object[]) listMesaj.get(i);
				outBag.put("MESAJ", i, "KANAL", null != (String) rowsMesaj[0] ? (String) rowsMesaj[0] : "");
				outBag.put("MESAJ", i, "ISLEM_ADETI", null != String.valueOf(rowsMesaj[1]) ? String.valueOf(rowsMesaj[1]) : "");
				outBag.put("MESAJ", i, "EMIR_SAYISI", null != String.valueOf(rowsMesaj[2]) ? String.valueOf(rowsMesaj[2]) : "");

			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}


}