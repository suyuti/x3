/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Java class to produce the report SQL for RP189 report.
 * 
 * 
 */
public class RP189 extends AbstractReport {

	private static final String NO_ACCESS = "N";

	private static final String HAS_ACCESS = "Y";

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String amount = "";
		try {
			SP amoSp = new SP();
			amoSp
					.setServiceName(MksServiceEnum.SERVICE_INCOME_FIND_INCOME_SEGAMOUNT);
			amoSp.put("INCOME_TYPE_OID", "40");
			amoSp = ServiceExecuter.executeInNewTx(amoSp);
			amount = amoSp.getAsString("AMOUNT");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException("Birim Fiyat alınmasında hata oluştu.");
		}

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;

		sqlStr += " /* RP189 Hesap Açma Sicil Şifre Komisyon Raporu */ ";
		sqlStr += " SELECT M.MBR_ID UYE, COUNT(IRPR.OBJID) BASIM_ADEDI, ROUND((COUNT(IRPR.OBJID) * "
				+ amount + "),2) KOMISYON_TUTARI, ";
		sqlStr += " DECODE(IRPR.CLASS_CODE,'HS', 'Pay Senedi', ";
		sqlStr += " 'Fon','Yatırım Fonu', ";
		sqlStr += " 'O', 'Yatırım Ortaklığı', ";
		sqlStr += " 'HK', 'Haklar', ";
		sqlStr += " 'OP', 'Opsiyonlar', ";
		sqlStr += " 'DB', 'Tahvil ve Bono', ";
		sqlStr += " 'VP', 'Vadeli İşlemler', ";
		sqlStr += " 'O04','Diğer', ";
		sqlStr += " 'BYF','Borsa Yatırım Fonu', ";
		sqlStr += " 'TLP','Üye Talep') ISLEM_TIPI ";
		sqlStr += " FROM INV_REG_PASSWD_REQ IRPR, MEMBERS M ";
		sqlStr += " WHERE IRPR.RECORD_STATUS = 'A' ";
		sqlStr += " AND M.RECORD_STATUS = 'A' ";
		sqlStr += " AND IRPR.OP_STAT = 'A' ";
		sqlStr += " AND IRPR.COMM_COLLECT_STAT = 'T' ";
		sqlStr += " AND IRPR.MBR_ID_OID = M.OBJID ";

		if (bagIn.existsBagKey("UYE")
				&& !bagIn.get("UYE").toString().equals("")) {
			sqlStr += " AND M.MBR_ID = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISLEM_TIPI")
				&& !bagIn.get("ISLEM_TIPI").toString().equals("")) {
			sqlStr += " AND IRPR.CLASS_CODE = ? ";
			sqlSp
					.put("PARAMS", index, "-1", bagIn.get("ISLEM_TIPI")
							.toString());
			index++;
		}
		String tarih1 = bagIn.get("ILK_TARIH").toString();
		String tarih2 = bagIn.get("SON_TARIH").toString();
		if (!tarih1.equals("") && !tarih2.equals("")) {
			sqlStr += " AND IRPR.COMM_COLLECT_DATE BETWEEN TO_DATE( ? ,'yyyymmdd') AND TO_DATE( ? ,'yyyymmdd') ";
			sqlSp.put("PARAMS", index, "-1", tarih1);
			index++;
			sqlSp.put("PARAMS", index, "-1", tarih2);
			index++;
		}

		sqlStr += " GROUP BY M.MBR_ID, IRPR.CLASS_CODE ";
		sqlStr += " ORDER BY M.MBR_ID ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP189_CONTROL_MBR_ACCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP189_CONTROL_MBR_ACCESS)
 public static CSBag controlMbrAccess(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			String mbrId = inBag.get("MBR_ID").toString();
			String today = new MKKDateTime(true).toDateString();
			int currentPeriod = Integer.parseInt(today.substring(0, today
					.length() - 2));
			String firstDate = inBag.get("FIRST_PERIOD").toString();
			String lastDate = inBag.get("LAST_PERIOD").toString();
			int firstPeriod = 0, lastPeriod = 0;
			String mbrAccessParam = CacheUtil.getGeneralParamByKeyCode(
					"INCOME_REPORTS_MBR_ACCESS_PARAMETER", NO_ACCESS).getKeyValue();
			outBag.put("HAS_ACCESS", HAS_ACCESS);

			if (!KSPConstants.MKK_CODE.equals(mbrId)) {
				if (StringUtils.isEmpty(firstDate)
						&& StringUtils.isEmpty(lastDate)) {
					outBag.put("HAS_ACCESS", mbrAccessParam);
				}

				if (!StringUtils.isEmpty(firstDate)
						&& StringUtils.isEmpty(lastDate)) {
					firstPeriod = Integer.parseInt(firstDate.substring(0,
							firstDate.length() - 2));
					if (firstPeriod <= currentPeriod)
						outBag.put("HAS_ACCESS", mbrAccessParam);

				}

				if (StringUtils.isEmpty(firstDate)
						&& !StringUtils.isEmpty(lastDate)) {
					lastPeriod = Integer.parseInt(lastDate.substring(0,
							lastDate.length() - 2));
					if (lastPeriod >= currentPeriod)
						outBag.put("HAS_ACCESS", mbrAccessParam);
				}

				if (!StringUtils.isEmpty(firstDate)
						&& !StringUtils.isEmpty(lastDate)) {
					firstPeriod = Integer.parseInt(firstDate.substring(0,
							firstDate.length() - 2));
					lastPeriod = Integer.parseInt(lastDate.substring(0,
							lastDate.length() - 2));
					if (firstPeriod <= currentPeriod
							&& lastPeriod >= currentPeriod)
						outBag.put("HAS_ACCESS", mbrAccessParam);
				}
			}
			else {
				outBag.put("HAS_ACCESS", HAS_ACCESS);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;

	}
}