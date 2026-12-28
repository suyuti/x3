/*
 * Created on 08.09.2005
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * Java class to produce the report SQL for RP165 report.
 */
public class RP165 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String sqlStr = "";
		SP spOut = new SP();
		int index = 0;

		String TARIH = bagIn.get("TARIH").toString();
		String BAL_TARIH = TARIH.substring(6, 8) + "/" + TARIH.substring(4, 6) + "/" + TARIH.substring(0, 4);

		sqlStr = "/* RP165 */" +
				"SELECT  ? BAKIYE_TARIHI, MBR.MBR_ID UYE, MBR.TITLE UNVANI, " +
				"SC.SEC_CLASS_CODE KIYMET_SINIFI, I.DET_CLASS_CODE KIYMET_TURU, " +
				"M.MIC MIC, I.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, " +
				"ROUND (SUM (B.BALANCE), 3) BAKIYE " +
				"FROM BALANCES B, SEC_TYPES ST, SEC_CLASSES SC, " +
				"ISINS I,ISINS_MICS IM,MICS M,MEMBERS MBR,SEC_ADDITIONAL_DEFS SAD " +
				"WHERE ST.RECORD_STATUS = 'A' " +
				"AND SC.RECORD_STATUS = 'A' " +
				"AND I.RECORD_STATUS='A' " +
				"AND IM.RECORD_STATUS='A' " +
				"AND M.RECORD_STATUS='A' " +
				"AND MBR.RECORD_STATUS='A' " +
				"AND SAD.RECORD_STATUS='A' " +
				"AND SAD.OBJID=B.ADD_DEF_CODE_OID " +
				"AND MBR.OBJID=B.MBR_ID_OID " +
				"AND IM.MIC_OID=M.OBJID " +
				"AND IM.ISIN_OID=I.OBJID " +
				"AND IM.OBJID=B.ISIN_MIC_OID " +
				"AND ST.SEC_CLASS_CODE_OID=SC.OBJID " +
				"AND ST.SEC_TYPE_CODE=I.DET_CLASS_CODE " +
				"AND B.BALANCE!=0 " +
				"AND B.IS_LAST IN ('E','H') ";

		spOut.put("PARAMS", index++, "-1", BAL_TARIH);
		// TARIH
		if (!TARIH.equals("")) {
			sqlStr = sqlStr + "AND B.BAL_TARIH<=TO_DATE(?,'YYYYMMDD') ";
			sqlStr = sqlStr + "AND B.VALID_UNTIL>TO_DATE(?,'YYYYMMDD') ";
			spOut.put("PARAMS", index++, "-1", TARIH);
			spOut.put("PARAMS", index++, "-1", TARIH);
		}

		// UYE
		String MBR_ID = bagIn.get("MBR_ID").toString();
		String MBR_ID_OID = "";
		if (!MBR_ID.equals("")) {

			MBR_ID_OID = ServiceExecuter.executeInNewTx(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", MBR_ID))
					.getAsString("MBR_OID");

			sqlStr = sqlStr + "AND MBR.MBR_ID =? ";
			sqlStr = sqlStr + "AND B.MBR_ID_OID=? ";
			spOut.put("PARAMS", index++, "-1", MBR_ID);
			spOut.put("PARAMS", index++, "-1", MBR_ID_OID);
		}

		// MIC
		String MIC = bagIn.get("MIC").toString();
		if (!MIC.equals("")) {
			sqlStr = sqlStr + "AND M.MIC=? ";
			spOut.put("PARAMS", index++, "-1", MIC);
		}

		// KIYMET TURU
		String DET_CLASS_CODE = bagIn.get("DET_CLASS_CODE").toString();
		if (!DET_CLASS_CODE.equals("")) {
			sqlStr = sqlStr + "AND I.DET_CLASS_CODE=? ";
			spOut.put("PARAMS", index++, "-1", DET_CLASS_CODE);
		}

		String SEC_CLASS_CODE = bagIn.get("SEC_CLASS_CODE").toString();
		if (!SEC_CLASS_CODE.equals("")) {
			sqlStr = sqlStr + "AND SC.SEC_CLASS_CODE=? ";
			spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
		}

		// ISIN
		String ISIN = bagIn.get("ISIN").toString();

		if (!ISIN.equals("")) {
			sqlStr = sqlStr + "AND I.ISIN=? ";
			spOut.put("PARAMS", index++, "-1", ISIN);
		}

		// EK TANIM

		String ADD_DEF_CODE = bagIn.get("ADD_DEF_CODE").toString();

		if (!ADD_DEF_CODE.equals("")) {
			sqlStr = sqlStr + "AND SAD.ADD_DEF_CODE=? ";
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE);
		}

		sqlStr = sqlStr + "GROUP BY " +
				"MBR.MBR_ID, " +
				"MBR.TITLE, " +
				"I.ISIN, " +
				"SC.SEC_CLASS_CODE, " +
				"I.DET_CLASS_CODE, " +
				"M.MIC, " +
				"SAD.ADD_DEF_CODE ";

		// BALANCE
		float BALANCE = bagIn.get("BALANCE").toSimpleFloat();
		float BALANCE2 = bagIn.get("BALANCE2").toSimpleFloat();
		String BALANCE_STR = bagIn.get("BALANCE").toString();
		String BALANCE2_STR = bagIn.get("BALANCE2").toString();
		sqlStr = sqlStr + "HAVING SUM(B.BALANCE) !=0 ";
		if (!BALANCE_STR.equals("")) {
			sqlStr = sqlStr + "AND SUM(B.BALANCE)>=? ";
			spOut.put("PARAMS", index++, "-1", BALANCE);
		}
		if (!BALANCE2_STR.equals("")) {
			sqlStr = sqlStr + "AND SUM(B.BALANCE)<=? ";
			spOut.put("PARAMS", index++, "-1", BALANCE2);
		}
		sqlStr = sqlStr + "ORDER BY ";
		sqlStr = sqlStr + "MBR.MBR_ID, ";
		sqlStr = sqlStr + "MBR.TITLE, ";
		sqlStr = sqlStr + "I.ISIN, ";
		sqlStr = sqlStr + "SC.SEC_CLASS_CODE, ";
		sqlStr = sqlStr + "I.DET_CLASS_CODE, ";
		sqlStr = sqlStr + "M.MIC, ";
		sqlStr = sqlStr + "SAD.ADD_DEF_CODE ";

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spOut = new SP();
		int index = 0;

		String TARIH = bagIn.get("TARIH").toString();

		StringBuilder strSql = new StringBuilder();
		strSql.append("/*RP166 VeraDS*/ SELECT TO_CHAR(TO_DATE (b.date_oid, 'YYYYMMDD'),'DD/MM/YYYY') bakiye_tarihi, mbr.mbr_id uye, ");
		strSql.append("mbr.mbr_title unvani, im.sec_class_code kiymet_sinifi, ");
		strSql.append("im.sec_type_code kiymet_turu, im.mic mic, im.isin isin, ");
		strSql.append("b.add_def_code ek_tanim, ROUND (SUM (balance_acc), 3) bakiye ");
		strSql.append("FROM vera.agg_member_isin_balance_01 b, vera.isins_mics im, vera.members mbr ");
		strSql.append("WHERE im.record_status = 'A' ");
		strSql.append("AND mbr.record_status = 'A' ");
		strSql.append("AND im.isin_mic_oid = b.isin_mic_oid ");
		strSql.append("AND mbr.mbr_oid = b.mbr_oid ");
		strSql.append("AND b.balance_acc != 0 ");

		// Bakiye Tarihi
		if (!TARIH.equals("")) {
			strSql.append("AND B.DATE_OID=? ");
			spOut.put("PARAMS", index++, "-1", TARIH);
		}

		// Üye
		String mbr_id = bagIn.get("MBR_ID").toString();

		if (!mbr_id.equals("")) {
			strSql.append("AND mbr.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", mbr_id);
		}

		// MIC
		String MIC = bagIn.get("MIC").toString();
		if (!MIC.equals("")) {
			strSql.append("AND im.mic = ? ");
			spOut.put("PARAMS", index++, "-1", MIC);
		}

		// KIYMET TURU
		String DET_CLASS_CODE = bagIn.get("DET_CLASS_CODE").toString();
		if (!DET_CLASS_CODE.equals("")) {
			strSql.append("AND im.sec_type_code = ? ");
			spOut.put("PARAMS", index++, "-1", DET_CLASS_CODE);
		}

		String SEC_CLASS_CODE = bagIn.get("SEC_CLASS_CODE").toString();
		if (!SEC_CLASS_CODE.equals("")) {
			strSql.append("AND im.sec_class_code = ? ");
			spOut.put("PARAMS", index++, "-1", SEC_CLASS_CODE);
		}

		// ISIN
		String ISIN = bagIn.get("ISIN").toString();

		if (!ISIN.equals("")) {
			strSql.append("AND im.isin = ? ");
			spOut.put("PARAMS", index++, "-1", ISIN);
		}

		// EK TANIM
		String ADD_DEF_CODE = bagIn.get("ADD_DEF_CODE").toString();

		if (!ADD_DEF_CODE.equals("")) {
			strSql.append("AND b.add_def_code = ? ");
			spOut.put("PARAMS", index++, "-1", ADD_DEF_CODE);
		}

		strSql.append("GROUP BY TO_DATE (b.date_oid, 'YYYYMMDD'), ");
		strSql.append("mbr.mbr_id,mbr.mbr_title,im.isin,im.sec_class_code,im.sec_type_code,im.mic,b.add_def_code ");

		// BALANCE
		float BALANCE = bagIn.get("BALANCE").toSimpleFloat();
		float BALANCE2 = bagIn.get("BALANCE2").toSimpleFloat();
		String BALANCE_STR = bagIn.get("BALANCE").toString();
		String BALANCE2_STR = bagIn.get("BALANCE2").toString();
		strSql.append("HAVING SUM(b.balance_acc) !=0 ");

		if (!BALANCE_STR.equals("")) {
			strSql.append("AND SUM(b.balance_acc)>=? ");
			spOut.put("PARAMS", index++, "-1", BALANCE);
		}
		if (!BALANCE2_STR.equals("")) {
			strSql.append("AND SUM(b.balance_acc)<=? ");
			spOut.put("PARAMS", index++, "-1", BALANCE2);
		}

		strSql.append("ORDER BY mbr.mbr_id, ");
		strSql.append("mbr.mbr_title, ");
		strSql.append("im.isin, ");
		strSql.append("im.sec_class_code, ");
		strSql.append("im.sec_type_code, ");
		strSql.append("im.mic, ");
		strSql.append("b.add_def_code ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}

}