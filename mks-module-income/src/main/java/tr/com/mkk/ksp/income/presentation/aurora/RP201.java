package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.Arrays;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;

public class RP201 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		String gelirTuru = "";
		if (!bagIn.get("GE").toString().equals(""))
			gelirTuru = bagIn.get("GE").toString();


		String ge160NotFuncCodes = CacheUtil.getGeneralParamValue(IncomeConstants.GE160_NOT_FUNC_CODE, "").replace(",", "','");

		float incomeKdv  = Float.parseFloat(CacheUtil.getGeneralParamValue(IncomeConstants.INCOME_KDV, "1.2"));
		float incomeBsmv = Float.parseFloat(CacheUtil.getGeneralParamValue(IncomeConstants.INCOME_BSMV, "1.05"));
		
		StringBuilder sqlBuffer = new StringBuilder();
		sqlBuffer.append(" /* RP201 Gelir Özet Raporu */ ")
				.append(" SELECT ")
				.append(" CONCAT(CONCAT(DECODE(TO_CHAR(TO_DATE(MKD.VALOR_TAR,'DD.MM.YYYY'), 'MM'),'01', 'OCAK', ")
				.append(" '02', 'ŞUBAT', ")
				.append(" '03', 'MART', ")
				.append(" '04', 'NİSAN', ")
				.append(" '05', 'MAYIS', ")
				.append(" '06', 'HAZİRAN', ")
				.append(" '07', 'TEMMUZ', ")
				.append(" '08', 'AĞUSTOS', ")
				.append(" '09', 'EYLÜL', ")
				.append(" '10', 'EKİM', ")
				.append(" '11', 'KASIM', ")
				.append(" '12', 'ARALIK'), '-'),TO_CHAR (TO_DATE (mkd.valor_tar, 'DD.MM.YYYY'), 'YYYY')) DONEM, ")
				.append(" MBR.MBR_ID UYE_KODU, ")
				.append(" IT.INC_TYPE_CODE || '-' || IT.INC_TYPE_DESC KOMISYON_TURU, ")
				.append(" MKD.TITLE ACIKLAMA, ")
				.append(" ROUND(MKD.MATRAH, 3)  MATRAH, ")
				.append(" CASE ")
				.append("  WHEN INC_TYPE_CODE IN ('" + ge160NotFuncCodes +"' ) " )
				.append("  THEN ROUND(REPLACE(MKD.ALACAK, ',', '.') * " + incomeKdv + ", 2)  ")
				.append("  ELSE ROUND(REPLACE(MKD.ALACAK, ',', '.') * " + incomeBsmv + ", 2) ")
				.append(" END AS KOMISYON ")
				.append(" FROM MKK_KURUM_DEVIR MKD, MEMBERS MBR, INCOME_TYPES IT ")
				.append(" WHERE mkd.RECORD_STATUS = 'A' ")
				.append(" AND MBR.RECORD_STATUS = 'A' ")
				.append(" AND IT.RECORD_STATUS = 'A' ")
				.append(" AND MKD.ACCNO1 = '6000' ")
				.append(" AND MKD.DEPTNO = MBR.ALO_MKK_CODE ")
				.append(" AND MKD.FUNC_CODE = IT.INC_TYPE_CODE ");

		if (!gelirTuru.equals(""))
			sqlBuffer.append(" AND MKD.FUNC_CODE = ? ");

		if (!gelirTuru.equals(""))
			sqlSp.put("PARAMS", index++, "-1", gelirTuru);

		SP user = ServiceExecuter.executeInNewTx(new SP()
				.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
				.put("USER_CODE", bagIn.get("REPORT_USER").toString()));
		if (!user.getAsString("USER_TYPE").equals("1"))
			sqlBuffer.append(" AND MKD.FUNC_FLAG = 'F' ");

		if (bagIn.existsBagKey("UYE") && !bagIn.get("UYE").toString().equals("")) {
			sqlBuffer.append(" AND MBR.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE").toString());
			index++;
		}
		if (bagIn.existsBagKey("KOM_DONEMI") && !bagIn.get("KOM_DONEMI").toString().equals("")) {
			sqlBuffer.append(" AND TO_CHAR(TO_DATE(MKD.VALOR_TAR,'DD.MM.YYYY'), 'YYYYMM') = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KOM_DONEMI").toString());
			index++;
		}

		sqlBuffer.append(" ORDER BY MBR.MBR_ID, MKD.FUNC_CODE ");
		sqlSp.put("SQL_STR", sqlBuffer.toString());
		return sqlSp;
	}

	// MKK_GET_ALL_INCOME_TYPES
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ALL_INCOME_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_ALL_INCOME_TYPES)
 public static CSBag getAllIncomeTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String str = "";
		try {
			session = HibernateUtil.getSession();
			if (inBag.existsBagKey("COMM_TYPE"))
				str = inBag.get("COMM_TYPE").toString().trim();
			Query<?> query = session.createQuery(
					"select it.incomeTypeCode, it.incomeTypeDesc from IncomeType it where it.commType like :commType order by it.incomeTypeCode ");
			query.setParameter("commType", str + "%");
			List list = query.list();

			Object[] row = null;

			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, row[0] != null ? row[0].toString() : "");
				outBag.put("LIST", i, 1, (row[0] != null ? row[0].toString() : "") + "-" + (row[1] != null ? row[1].toString() : ""));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}
}
