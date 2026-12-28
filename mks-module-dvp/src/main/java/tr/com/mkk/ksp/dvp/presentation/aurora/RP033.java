/*
 * , * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Java class to produce the report SQL for RP184 report.
 * 
 * 
 */
public class RP033 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;
		String reportName = bagIn.get("REPORT_NAME").toString();
		String islemTuru = StringUtils.equals(KSPConstants.SARTLI_VIRMAN, bagIn.get("ISLEM_TURU").toString()) ? "T"
				: StringUtils.equals(KSPConstants.SARTLI_VIRMAN_ESLESTIRME, bagIn.get("ISLEM_TURU").toString()) ? "S" : "";
		String instCode = StringUtils.equals(KSPConstants.SARTLI_VIRMAN, bagIn.get("ISLEM_TURU").toString()) ? "SVTRN"
				: StringUtils.equals(KSPConstants.SARTLI_VIRMAN_ESLESTIRME, bagIn.get("ISLEM_TURU").toString()) ? "ESTRN" : "";
		String sqlComment = "RP033 - Şartlı Virman Raporu";

		sqlStr += " SELECT /* " + sqlComment + " */ ";
		sqlStr += " TO_CHAR(T.TRANSACTION_DATE,'DD/MM/YYYY') ISLEM_TARIHI, ";
		sqlStr += " (substr(T.TRANSACTION_TIME,1,2)||':'||substr(T.TRANSACTION_TIME,3,2)||':'||substr(T.TRANSACTION_TIME,5,2)) SAAT,  ";
		sqlStr += " C.DVP_CONTRACTNO SOZLESME_NO, ";
		sqlStr += " SAK.MBR_ID GONDEREN_AK,";
		sqlStr += " SACC.MBR_ACC_NO GONDEREN_HESAP_NO,";
		sqlStr += " SAH.SUB_ACC_CODE GONDEREN_ALT_HESAP,";
		sqlStr += " RAK.MBR_ID ALAN_AK, ";
		sqlStr += " RACC.MBR_ACC_NO ALAN_HESAP_NO,";
		sqlStr += " RAH.SUB_ACC_CODE ALAN_ALT_HESAP,";
		sqlStr += " ISINS.ISIN ISIN,";
		sqlStr += " M.MIC MIC,";
		sqlStr += " SAD.ADD_DEF_CODE EK_TANIM,";
		// 033 icin
		if (reportName.equals("RP033"))
			sqlStr += " T.AMOUNT ADET";
		// 033All icin
		else
			sqlStr += " T.INST_AMOUNT ADET";

		sqlStr += " FROM ";
		sqlStr += " DVP_CONTRACTS C, ";
		sqlStr += " MEMBERS SAK, ";
		sqlStr += " MEMBERS RAK, ";
		sqlStr += " ACCS_IN_MBRS SACC,";
		sqlStr += " ACCS_IN_MBRS RACC, ";
		sqlStr += " SUB_ACCOUNTS SAH, ";
		sqlStr += " SUB_ACCOUNTS RAH, ";
		sqlStr += " ISINS_MICS IM,";
		sqlStr += " ISINS, ";
		sqlStr += " MICS M,";
		sqlStr += " SEC_ADDITIONAL_DEFS SAD,";
		sqlStr += " TRANSACTIONS T,";
		sqlStr += " INST_CODES IC, ";
		sqlStr += " INSTRUCTIONS INST  ";
		sqlStr += " WHERE C.SDR_MBR_ID_OID = SAK.OBJID ";
		sqlStr += " AND C.RCV_MBR_ID_OID = RAK.OBJID ";
		sqlStr += " AND C.SDR_ACC_ID_OID = SACC.CSD_ACC_ID_OID ";
		sqlStr += " AND C.RCV_ACC_ID_OID = RACC.CSD_ACC_ID_OID ";
		sqlStr += " AND C.SDR_SUBACC_NO_OID = SAH.OBJID ";
		sqlStr += " AND C.RCV_SUBACC_NO_OID = RAH.OBJID ";
		sqlStr += " AND SAK.OBJID = SACC.MBR_ID_OID ";
		sqlStr += " AND RAK.OBJID = RACC.MBR_ID_OID ";
		sqlStr += " AND C.ISIN_MIC_OID = IM.OBJID ";
		sqlStr += " AND IM.ISIN_OID = ISINS.OBJID ";
		sqlStr += " AND IM.MIC_OID = M.OBJID  ";
		sqlStr += " AND C.ADD_DEF_CODE_OID = SAD.OBJID ";
		sqlStr += " AND C.MSG_ID_OID = T.MSG_ID_OID ";
		sqlStr += " AND T.INST_CODE_OID = IC.OBJID ";
		sqlStr += " AND C.RECORD_STATUS = 'A' ";
		sqlStr += " AND SAK.RECORD_STATUS = 'A' ";
		sqlStr += " AND RAK.RECORD_STATUS = 'A' ";
		sqlStr += " AND SACC.RECORD_STATUS = 'A' ";
		sqlStr += " AND RACC.RECORD_STATUS = 'A' ";
		sqlStr += " AND SAH.RECORD_STATUS = 'A' ";
		sqlStr += " AND RAH.RECORD_STATUS = 'A' ";
		sqlStr += " AND IM.RECORD_STATUS = 'A' ";
		sqlStr += " AND ISINS.RECORD_STATUS = 'A' ";
		sqlStr += " AND M.RECORD_STATUS = 'A' ";
		sqlStr += " AND SAD.RECORD_STATUS = 'A' ";
		sqlStr += " AND INST.RECORD_STATUS = 'A' ";
		sqlStr += " AND T.FROM_MBR_ID_OID = SAK.OBJID ";
		sqlStr += " AND T.TO_MBR_ID_OID = RAK.OBJID ";
		sqlStr += " AND C.MSG_ID_OID = INST.MSG_ID_OID";
		sqlStr += " AND INST.OBJID = T.INST_OID";
		sqlStr += " AND C.VALOR_DATE between  to_date(?, 'yyyymmdd') and to_date(?, 'yyyymmdd')";

		sqlSp.put("PARAMS", index, "-1", MKKDateTimeUtil.addDays(-30).toDateString());
		index++;

		sqlSp.put("PARAMS", index, "-1", new MKKDateTime(true).toDateString());
		index++;

		if (bagIn.existsBagKey("TRANSACTION_DATE1") && !bagIn.get("TRANSACTION_DATE1").toString().equals("")) {
			sqlStr += " AND T.TRANSACTION_DATE >= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TRANSACTION_DATE1")
					.toString());
			index++;
		}
		if (bagIn.existsBagKey("TRANSACTION_DATE2") && !bagIn.get("TRANSACTION_DATE2").toString().equals("")) {
			sqlStr += " AND T.TRANSACTION_DATE <= TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TRANSACTION_DATE2")
					.toString());
			index++;
		}
		if (bagIn.existsBagKey("DVP_CONTRACTNO") && !bagIn.get("DVP_CONTRACTNO").toString().equals("")) {
			sqlStr += " AND C.DVP_CONTRACTNO = ?  ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DVP_CONTRACTNO")
					.toString());
			index++;
		}

		if (reportName.equals("RP033")) {
			if (bagIn.existsBagKey("SDR_MBR_ID") && !bagIn.get("SDR_MBR_ID").toString().equals("")) {
				sqlStr += " AND SAK.MBR_ID = ? ";
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SDR_MBR_ID")
						.toString());
				index++;
			}
			if (bagIn.existsBagKey("SDR_MBR_ACC_NO") && !bagIn.get("SDR_MBR_ACC_NO").toString().equals("")) {
				sqlStr += " AND SACC.MBR_ACC_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SDR_MBR_ACC_NO")
						.toString());
				index++;
			}
			if (bagIn.existsBagKey("RCV_MBR_ID")
					&& !bagIn.get("RCV_MBR_ID").toString().equals("")) {
				sqlStr += " AND RAK.MBR_ID = ? ";
				sqlSp.put("PARAMS", index, "-1", bagIn.get("RCV_MBR_ID")
						.toString());
				index++;
			}
			if (bagIn.existsBagKey("RCV_MBR_ACC_NO") && !bagIn.get("RCV_MBR_ACC_NO").toString().equals("")) {
				sqlStr += " AND RACC.MBR_ACC_NO = ? ";
				sqlSp.put("PARAMS", index, "-1", bagIn.get("RCV_MBR_ACC_NO")
						.toString());
				index++;
			}
			if (bagIn.existsBagKey("SDR_SUB_ACC_CODE") && !bagIn.get("SDR_SUB_ACC_CODE").toString().equals("")) {
				sqlStr += " AND SAH.SUB_ACC_CODE = ? ";
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SDR_SUB_ACC_CODE")
						.toString());
				index++;
			}
			if (bagIn.existsBagKey("RCV_SUB_ACC_CODE") && !bagIn.get("RCV_SUB_ACC_CODE").toString().equals("")) {
				sqlStr += " AND RAH.SUB_ACC_CODE = ? ";
				sqlSp.put("PARAMS", index, "-1", bagIn.get("RCV_SUB_ACC_CODE")
						.toString());
				index++;
			}
		}
		else {
			if ((bagIn.existsBagKey("SDR_MBR_ID") && !bagIn.get("SDR_MBR_ID").toString().equals(""))
					|| (bagIn.existsBagKey("SDR_MBR_ACC_NO") && !bagIn.get("SDR_MBR_ACC_NO").toString().equals(""))
					|| (bagIn.existsBagKey("SDR_SUB_ACC_CODE") && !bagIn.get("SDR_SUB_ACC_CODE").toString().equals(""))
					|| (bagIn.existsBagKey("RCV_MBR_ID") && !bagIn.get("RCV_MBR_ID").toString().equals(""))
					|| (bagIn.existsBagKey("RCV_MBR_ACC_NO") && !bagIn.get("RCV_MBR_ACC_NO").toString().equals(""))
					|| (bagIn.existsBagKey("RCV_MBR_ACC_NO") && !bagIn.get("RCV_MBR_ACC_NO").toString().equals(""))) {

				sqlStr += " AND ( (1=1";

				if ((bagIn.existsBagKey("SDR_MBR_ID") && !bagIn.get("SDR_MBR_ID").toString().equals(""))
						|| (bagIn.existsBagKey("SDR_MBR_ACC_NO") && !bagIn.get("SDR_MBR_ACC_NO").toString().equals(""))
						|| (bagIn.existsBagKey("SDR_SUB_ACC_CODE") && !bagIn.get("SDR_SUB_ACC_CODE").toString().equals(""))) {

					// sqlStr += " (1=1";

					if (bagIn.existsBagKey("SDR_MBR_ID") && !bagIn.get("SDR_MBR_ID").toString().equals("")) {
						sqlStr += " AND SAK.MBR_ID LIKE ?";
						sqlSp.put("PARAMS", index, "-1", bagIn.get("SDR_MBR_ID").toString());
						index++;
					}
					if (bagIn.existsBagKey("SDR_MBR_ACC_NO") && !bagIn.get("SDR_MBR_ACC_NO").toString().equals("")) {
						sqlStr += " AND SACC.MBR_ACC_NO LIKE ?";
						sqlSp.put("PARAMS", index, "-1", bagIn.get("SDR_MBR_ID").toString());
						index++;
					}
					if (bagIn.existsBagKey("SDR_SUB_ACC_CODE") && !bagIn.get("SDR_SUB_ACC_CODE").toString().equals("")) {
						sqlStr += " AND SAH.SUB_ACC_CODE LIKE ?";
						sqlSp.put("PARAMS", index, "-1", bagIn.get("SDR_SUB_ACC_CODE").toString());
						index++;
					}
				}

				sqlStr += "  )";

				if ((bagIn.existsBagKey("RCV_MBR_ID") && !bagIn.get("RCV_MBR_ID").toString().equals(""))
						|| (bagIn.existsBagKey("RCV_MBR_ACC_NO") && !bagIn.get("RCV_MBR_ACC_NO").toString().equals(""))
						|| (bagIn.existsBagKey("RCV_MBR_ACC_NO") && !bagIn.get("RCV_MBR_ACC_NO").toString().equals(""))) {

					sqlStr += "OR (1=1";

					if (bagIn.existsBagKey("RCV_MBR_ID") && !bagIn.get("RCV_MBR_ID").toString().equals("")) {
						sqlStr += " AND RAK.MBR_ID LIKE ? ";
						sqlSp.put("PARAMS", index, "-1", bagIn.get("RCV_MBR_ID").toString());
						index++;
					}
					if (bagIn.existsBagKey("RCV_MBR_ACC_NO") && !bagIn.get("RCV_MBR_ACC_NO").toString().equals("")) {
						sqlStr += " AND RACC.MBR_ACC_NO LIKE ?";
						sqlSp.put("PARAMS", index, "-1", bagIn.get("RCV_MBR_ACC_NO").toString());
						index++;
					}
					if (bagIn.existsBagKey("RCV_SUB_ACC_CODE") && !bagIn.get("RCV_SUB_ACC_CODE").toString().equals("")) {
						sqlStr += " AND RAH.SUB_ACC_CODE LIKE ?)";
						sqlSp.put("PARAMS", index, "-1", bagIn.get("RCV_SUB_ACC_CODE").toString());
						index++;
					}
					sqlStr += "  )";
				}
				sqlStr += "   ) ";
			}
		}
		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr += "  AND M.MIC = ?  ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN1") && !bagIn.get("ISIN1").toString().equals("")) {
			sqlStr += " AND  ISINS.ISIN >= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN1").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN2") && !bagIn.get("ISIN2").toString().equals("")) {
			sqlStr += " AND ISINS.ISIN <= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN2").toString());
			index++;
		}
		if (bagIn.existsBagKey("ADD_DEF_CODE1") && !bagIn.get("ADD_DEF_CODE1").toString().equals("")) {
			sqlStr += " AND  SAD.ADD_DEF_CODE >= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE1")
					.toString());
			index++;
		}
		if (bagIn.existsBagKey("ADD_DEF_CODE2") && !bagIn.get("ADD_DEF_CODE2").toString().equals("")) {
			sqlStr += " AND SAD.ADD_DEF_CODE <= ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE2")
					.toString());
			index++;
		}
		if (bagIn.existsBagKey("ISLEM_TURU") && !bagIn.get("ISLEM_TURU").toString().equals("")) {
			sqlStr += " AND C.DVP_SOURCE = ? ";
			sqlSp.put("PARAMS", index, "-1", islemTuru);
			index++;
		}
		else {
			sqlStr += " AND C.DVP_SOURCE in('S' ,'T')";
		}

		if (bagIn.existsBagKey("ISLEM_TURU") && !bagIn.get("ISLEM_TURU").toString().equals("")) {
			sqlStr += " AND IC.INST_CODE = ?	";
			sqlSp.put("PARAMS", index, "-1", instCode);
			index++;
		}
		else
			sqlStr += " AND IC.INST_CODE in('SVTRN','ESTRN')	";

		sqlStr += " ORDER BY  " + "ISLEM_TARIHI, " + "SAAT, " + "GONDEREN_AK, "
				+ "GONDEREN_HESAP_NO, " + "ISIN ";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

	/**
	 * A method for validating RP033 and RP033All Reports date criteria according to given criterias.
	 */

	@AuroraService(serviceName = AuroraServiceEnum.VALIDATE_RP033_DATE, messagePurpose = AuroraPurposeEnum.PURPOSE_VALIDATE_RP033_DATE)
 public static CSBag validateRp033Date(CSBag bagIn) throws CSException {
		String date1 = bagIn.get("TRANSACTION_DATE1").toString();
		String date2 = bagIn.get("TRANSACTION_DATE2").toString();

		int dayLimit = 30;

		String infoMsg = "Son "
				+ dayLimit
				+ " günlük rapor alınabilmektedir, tarih aralığını tekrar giriniz.";
		MKKDateTime mkkDate1 = null;
		MKKDateTime mkkDate2 = null;
		MKKDateTime today = new MKKDateTime(true);
		MKKDateTime limitDate = MKKDateTimeUtil.addDays(-dayLimit);

		try {
			if (!"".equals(date1))
				mkkDate1 = new MKKDateTime(date1);
			if (!"".equals(date2))
				mkkDate2 = new MKKDateTime(date2);
			// iki tarihte boş
			if (null == mkkDate1) {
				if (null == mkkDate2) {
					ExceptionHandler.throwCSException(
							"İlk Tarih değerinin girilmesi zorunludur.");
				}
			}
			// ilk tarih boş ikincisi değil
			if (null == mkkDate1) {
				if (null != mkkDate2) {
					ExceptionHandler.throwCSException(infoMsg);
				}
			}
			// iki tarih birden girildi limite göre kontrol yapılıyor
			if (null != mkkDate1) {
				if (null != mkkDate2) {
					if (!MKKDateTimeUtil.isBetweenOrEqualDate(mkkDate1, limitDate, today))
						ExceptionHandler.throwCSException(infoMsg);
					if (!MKKDateTimeUtil.isBetweenOrEqualDate(mkkDate2, limitDate, today))
						ExceptionHandler.throwCSException(infoMsg);
					if (MKKDateTimeUtil.isBeforeDate(mkkDate2, mkkDate1))
						ExceptionHandler.throwCSException(
								"İlk Tarih değeri İkinci Tarihten küçük olmalıdır.");
				}
			}
			// ilk tarih dolu ikincisi değil
			if (null != mkkDate1) {
				if (null == mkkDate2) {
					if (!MKKDateTimeUtil.isBetweenOrEqualDate(mkkDate1, limitDate, today))
						ExceptionHandler.throwCSException(infoMsg);
				}
			}

		}
		catch (KSPException parseEx) {
			ExceptionHandler.throwCSException("Lütfen geçerli bir tarih giriniz.");
		}
		CSBag outBag = new CSBag();
		return outBag;

	}

}