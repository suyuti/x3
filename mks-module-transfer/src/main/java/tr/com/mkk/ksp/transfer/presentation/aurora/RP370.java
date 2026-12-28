package tr.com.mkk.ksp.transfer.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP370 extends AbstractReport {

	/*
	 * Kıymet transfer eşleştirme emirleri raporu. FOP_ORDERS, FOP_ORDER_ENTRIES
	 * 
	 */
	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String fromMbrId = bagIn.get("FROM_MBR_ID").toString();
		String fromAccNo = bagIn.get("FROM_ACC_NO").toString();
		String fromSubAccNo = bagIn.get("FROM_SUB_ACC_NO").toString();
		String toMbrId = bagIn.get("TO_MBR_ID").toString();
		String toAccNo = bagIn.get("TO_ACC_NO").toString();
		String toSubAccNo = bagIn.get("TO_SUB_ACC_NO").toString();
		String parcaliTransfer = bagIn.get("PARCALI_TRANSFER").toString();
		String islemRef = bagIn.get("ISLEM_REF").toString();
		String transferReason = bagIn.get("TRANSFER_REASON").toString();
		String orderStat = bagIn.get("ORDER_STAT").toString();
		String valorDate = bagIn.get("VALOR_DATE").toString();
		String valorDate2 = bagIn.get("VALOR_DATE2").toString();
		String isin = bagIn.get("ISIN").toString();
		String addDefCode = bagIn.get("ADD_DEF_CODE").toString();
		String msgType = bagIn.get("MSG_TYPE").toString();
		String ie_flag = bagIn.get("IE_FLAG").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("	  SELECT VALOR_DATE_FORMATSIZ,	  ");
		strSql.append("	         VALORTARIHI,	  ");
		strSql.append("	         ISLEMREFERANSI,	  ");
		strSql.append("	         TRANSFERNEDENI,	  ");
		strSql.append("	         ISLEM_TURU,	  ");
		strSql.append("	         PARCALI_TRANSFER,	  ");
		strSql.append("	         ONCELIK,	  ");
		strSql.append("	         GONDERENUYE,	  ");
		strSql.append("	         GONDERENYATIRIMCIHESAPNO,	  ");
		strSql.append("	         GONDERENYATIRIMCIALTHESAPNO,	  ");
		strSql.append("	         GONDERENYATIRIMCIREFERANSI,	  ");
		strSql.append("	         SDR_INVS_TAX_NO,	  ");
		strSql.append("	         ALANUYE,	  ");
		strSql.append("	         ALANYATIRIMCIHESAPNO,	  ");
		strSql.append("	         ALANYATIRIMCIALTHESAPNO,	  ");
		strSql.append("	         MIC,	  ");
		strSql.append("	         ISIN,	  ");
		strSql.append("	         EKTANIM,	  ");
		strSql.append("	         ADET,	  ");
		strSql.append("	         ISLEMTARIHI,	  ");
		strSql.append("	         SONGERCEKLESMETARIHI,	  ");
		strSql.append("	         PURCHASING_DATE,	  ");
		strSql.append("	         PURCHASING_COST,	  ");
		strSql.append("	         TAX_RATE,	  ");
		strSql.append("	         EMIR_DURUMU,	  ");
		strSql.append("	         GERCEKLESEN_ADET,	  ");
		strSql.append("	         ISLEM_YAPAN_KULLANICI_KODU	  ");
		strSql.append("	    FROM (	  ");

		// INTERNAL ISLEMLERI RAPORLAR
		if (KSPConstants.FOP_INTERNAL_FLAG.equals(ie_flag)) {
			if (orderStat.equals("U") || orderStat.equals("R")) {

				strSql.append(" /* RP370 */ ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append("  DECODE (  ");
				strSql.append("FOP.FOP_TYPE, ");
				strSql.append("'U', 'Eslesmemis', ");
				strSql.append(" 'C', 'Iptal', ");
				strSql.append(" 'R', 'Hatali') ");
				strSql.append(" EMIR_DURUMU, ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('U','R' )");
				if (!orderStat.equals("")) {
					strSql.append(" AND FOP.FOP_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", orderStat);
				}

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}

			}
			if (orderStat.equals("C")) {

				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Iptal' ");
				strSql.append(" EMIR_DURUMU, ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('C' )");
				strSql.append(" AND  NOT EXISTS (SELECT * FROM FOP_MATCHED_ORDERS FMO WHERE FMO.RECORD_STATUS = 'A' AND (FMO.MATCHED_FOP_ORDER_OID = FOP.OBJID OR FMO.FOP_ORDER_OID = FOP.OBJID)) ");

				if (!orderStat.equals("")) {
					strSql.append(" AND FOP.FOP_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", orderStat);
				}

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}

				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Iptal' ");
				strSql.append(" EMIR_DURUMU, ");
				strSql.append(" INST.AMOUNT - INST.REMAINDER GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU,INSTRUCTIONS INST ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('C' )");
				strSql.append(" AND FMO.INST_OID = INST.OBJID ");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND INST.AMOUNT - INST.REMAINDER >=0 ");
				if (!orderStat.equals("")) {
					strSql.append(" AND FOP.FOP_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", orderStat);
				}

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
			}

			if (orderStat.equals("O")) {
				strSql.append(" SELECT DISTINCT");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Gerçekleşti' EMIR_DURUMU, ");
				strSql.append(" INST.AMOUNT - INST.REMAINDER GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" TRANSACTIONS TRANS, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ,INSTRUCTIONS INST ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TRANS.RECORD_STATUS = 'A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE = 'M' ");
				strSql.append(" AND FMO.INST_OID = INST.OBJID ");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND INST.AMOUNT - INST.REMAINDER >=0 ");
				strSql.append(" AND INST.OBJID = TRANS.INST_OID ");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
			}


			if (orderStat.equals("M")) {

				strSql.append(" /* RP370 */ ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Eslesmis' EMIR_DURUMU , ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FMO.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('M' )");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND FMO.INST_OID IS NULL");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}

				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Eslesmis' EMIR_DURUMU , ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FMO.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('M' )");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND  NOT EXISTS (");

				strSql.append(" SELECT  *FROM ");
				strSql.append(" 	fop_matched_orders fmo2, ");
				strSql.append(" 	FOP_ORDERS FOP2, ");
				strSql.append(" 	TRANSACTIONS TR ");
				strSql.append(" WHERE ");
				strSql.append(" 	1 = 1 ");
				strSql.append(" 	AND (fop2.FOP_MSG_REF = FOP.FOP_MSG_REF) ");
				strSql.append(" 	AND ( FOP2.OBJID = FMO2.FOP_ORDER_OID ");
				strSql.append(" 	OR FOP2.OBJID = FMO2.MATCHED_FOP_ORDER_OID ) ");
				strSql.append(" 	AND TR.INST_OID = FMO2.INST_OID ");
				strSql.append(" 	AND TR.RECORD_STATUS = 'A' ");
				strSql.append(" 	AND FOP2.RECORD_STATUS = 'A' ");
				strSql.append(" 	AND FMO2.RECORD_STATUS = 'A' ");
				strSql.append("  )");

				strSql.append("  and FMO.INST_OID is not null ");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Eslesmis' EMIR_DURUMU , ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('M' )");
				strSql.append(" AND  NOT EXISTS (SELECT * FROM FOP_MATCHED_ORDERS FMO WHERE FMO.RECORD_STATUS = 'A' AND (FMO.FOP_ORDER_OID = FOP.OBJID OR FMO.MATCHED_FOP_ORDER_OID = FOP.OBJID)) ");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
			}

			if (orderStat.equals("G")) {

				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
						" DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 11,'Mevzuat Nedeniyle Aktarım') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Giriş' EMIR_DURUMU, ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDER_ENTRIES FOP, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_AIM.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A' ");
				strSql.append(" AND TO_MBRS.RECORD_STATUS='A' ");
				strSql.append(" AND TO_AIM.RECORD_STATUS='A' ");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = FOP.MSG_ID_OID ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.FOP_ORDER_OID is null ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");

				strSql.append(" AND FOP.OP_STAT =? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "GR");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
			}
			if (StringUtils.isEmpty(orderStat)) {

				strSql.append(" /* RP370 */ ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append("  DECODE (  ");
				strSql.append("FOP.FOP_TYPE, ");
				strSql.append(" 'U', 'Eslesmemis', ");
				strSql.append(" 'C', 'Iptal', ");
				strSql.append(" 'M', 'Eslesmis', ");
				strSql.append(" 'R', 'Hatali') ");
				strSql.append(" EMIR_DURUMU, ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND( FOP.FOP_TYPE IN ('U','R' )");
				strSql.append(" or  ");
				strSql.append(" ( fop.fop_type in ('C', 'M') AND NOT EXISTS ");
				strSql.append(" (SELECT * ");
				strSql.append(" FROM FOP_MATCHED_ORDERS FMO ");
				strSql.append(" WHERE FMO.RECORD_STATUS = 'A' ");
				strSql.append(" AND ( FMO.MATCHED_FOP_ORDER_OID =  FOP.OBJID  OR FMO.FOP_ORDER_OID = FOP.OBJID))");
				strSql.append(" ))");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
				// C-O
				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Iptal' ");
				strSql.append(" EMIR_DURUMU, ");
				strSql.append(" INST.AMOUNT - INST.REMAINDER GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU,INSTRUCTIONS INST ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('C')");
				strSql.append(" AND FMO.INST_OID = INST.OBJID ");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND INST.AMOUNT - INST.REMAINDER >=0 ");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}

				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Gerçekleşti' ");
				strSql.append(" EMIR_DURUMU, ");
				strSql.append(" INST.AMOUNT - INST.REMAINDER GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" TRANSACTIONS TRANS, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU,INSTRUCTIONS INST ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TRANS.RECORD_STATUS = 'A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('M' )");
				strSql.append(" AND FMO.INST_OID = INST.OBJID ");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND INST.AMOUNT - INST.REMAINDER >=0 ");
				strSql.append(" AND INST.OBJID = TRANS.INST_OID ");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
				// M
				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Eslesmis' EMIR_DURUMU , ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FMO.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('M' )");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND FMO.INST_OID IS NULL");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}

				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
				        " DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 9,'Teminat',10,'Teminat İade',11,'Mevzuat Nedeniyle Aktarım',12,'Ödünç İadesi','Tanımsız') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Eslesmis' EMIR_DURUMU , ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDERS FOP, ");
				strSql.append(" FOP_MATCHED_ORDERS FMO, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FMO.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_AIM.RECORD_STATUS (+)='A'");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A'");
				strSql.append(" AND TO_MBRS.RECORD_STATUS (+)='A'");
				strSql.append(" AND TO_AIM.RECORD_STATUS (+) ='A'");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID (+) ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID (+) ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");
				strSql.append(" AND FOP.FOP_TYPE IN ('M' )");
				strSql.append(" AND (FOP.OBJID = FMO.FOP_ORDER_OID OR FOP.OBJID = FMO.MATCHED_FOP_ORDER_OID) ");
				strSql.append(" AND  NOT EXISTS ( ");
				strSql.append(" SELECT  *FROM ");
				strSql.append(" 	fop_matched_orders fmo2, ");
				strSql.append(" 	FOP_ORDERS FOP2, ");
				strSql.append(" 	TRANSACTIONS TR ");
				strSql.append(" WHERE ");
				strSql.append(" 	1 = 1 ");
				strSql.append(" 	AND (fop2.FOP_MSG_REF = FOP.FOP_MSG_REF) ");
				strSql.append(" 	AND ( FOP2.OBJID = FMO2.FOP_ORDER_OID ");
				strSql.append(" 	OR FOP2.OBJID = FMO2.MATCHED_FOP_ORDER_OID ) ");
				strSql.append(" 	AND TR.INST_OID = FMO2.INST_OID ");
				strSql.append(" 	AND TR.RECORD_STATUS = 'A' ");
				strSql.append(" 	AND FOP2.RECORD_STATUS = 'A' ");
				strSql.append(" 	AND FMO2.RECORD_STATUS = 'A' ");
				strSql.append("  )");

				strSql.append("  and FMO.INST_OID is not null ");
				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
				// G
				strSql.append(" UNION ALL ");
				strSql.append(" SELECT ");
				strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
				strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
				strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
				strSql.append(
						" DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'BİST İşlemleri', 6,'Miras', 7,'Ödünç', 11,'Mevzuat Nedeniyle Aktarım') TRANSFERNEDENI, ");
				strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
				strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
				strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
				strSql.append(" FROM_MBRS.MBR_ID GONDERENUYE, ");
				strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO, ");
				strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
				strSql.append(" FOP.SDR_INV_REF GONDERENYATIRIMCIREFERANSI, ");
				strSql.append(" FOP.SDR_INV_TAX_NO SDR_INVS_TAX_NO, ");
				strSql.append(" TO_MBRS.MBR_ID ALANUYE, ");
				strSql.append(" TO_AIM.MBR_ACC_NO ALANYATIRIMCIHESAPNO, ");
				strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
				strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
				strSql.append(" FOP.TRANS_AMOUNT ADET, ");
				strSql.append(" TO_CHAR(FOP.TRADE_DATE, 'DD/MM/YYYY') ISLEMTARIHI, ");
				strSql.append(" TO_CHAR(FOP.EXPIRY_DATE, 'DD/MM/YYYY') SONGERCEKLESMETARIHI, ");
				strSql.append(" TO_CHAR(FOP.PURCHASING_DATE, 'DD/MM/YYYY') PURCHASING_DATE, ");
				strSql.append(" DECODE(FOP.PURCHASING_COST, null, '', PURCHASING_COST) PURCHASING_COST, ");
				strSql.append(" DECODE(FOP.TAX_RATE, null, '', TAX_RATE) TAX_RATE, ");
				strSql.append(" 'Giriş' EMIR_DURUMU, ");
				strSql.append(" 0 GERCEKLESEN_ADET, ");
				strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU ");
				strSql.append(" FROM ");
				strSql.append(" FOP_ORDER_ENTRIES FOP, ");
				strSql.append(" MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM, SUB_ACCOUNTS FROM_SA, ");
				strSql.append(" MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM, SUB_ACCOUNTS TO_SA, ");
				strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
				strSql.append(" MESSAGES MSGS, MBR_USERS MU ");
				strSql.append(" WHERE ");
				strSql.append(" FOP.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_MBRS.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_AIM.RECORD_STATUS='A' ");
				strSql.append(" AND FROM_SA.RECORD_STATUS='A' ");
				strSql.append(" AND TO_MBRS.RECORD_STATUS='A' ");
				strSql.append(" AND TO_AIM.RECORD_STATUS='A' ");
				strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
				strSql.append(" AND MCS.RECORD_STATUS='A' ");
				strSql.append(" AND ISNS.RECORD_STATUS='A' ");
				strSql.append(" AND IM.RECORD_STATUS='A' ");
				strSql.append(" AND SAD.RECORD_STATUS='A' ");
				strSql.append(" AND MSGS.RECORD_STATUS='A' ");
				strSql.append(" AND MU.RECORD_STATUS='A' ");
				strSql.append(" AND FOP.SDR_MBR_ID_OID=FROM_MBRS.OBJID ");
				strSql.append(" AND FOP.SDR_INV_ACC_OID=FROM_AIM.CSD_ACC_ID_OID ");
				strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
				strSql.append(" AND FOP.RCV_MBR_ID_OID=TO_MBRS.OBJID ");
				strSql.append(" AND FOP.RCV_INV_ACC_OID=TO_AIM.CSD_ACC_ID_OID ");
				strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
				strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
				strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
				strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
				strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
				strSql.append(" AND MSGS.OBJID = FOP.MSG_ID_OID ");
				strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
				strSql.append(" AND FOP.FOP_ORDER_OID is null ");
				strSql.append(" AND FOP.IE_FLAG = 'I' ");

				strSql.append(" AND FOP.OP_STAT =? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", "GR");

				if (!msgType.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
				}

				if (!islemRef.equals("")) {
					strSql.append(" AND FOP.FOP_MSG_REF =? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
				}

				if (!valorDate.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
				}

				if (!valorDate2.equals("")) {
					strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
				}

				if (!transferReason.equals("")) {
					strSql.append(" AND FOP.TRANS_REASON=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", transferReason);
				}

				if (!fromMbrId.equals("")) {
					strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
				}

				if (!fromAccNo.equals("")) {
					strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
				}

				if (!fromSubAccNo.equals("")) {
					strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
				}

				if (!toMbrId.equals("")) {
					strSql.append(" AND TO_MBRS.MBR_ID=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
				}

				if (!toAccNo.equals("")) {
					strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
				}

				if (!toSubAccNo.equals("")) {
					strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
				}

				if (!isin.equals("")) {
					strSql.append(" AND ISNS.ISIN=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				}

				if (!addDefCode.equals("")) {
					strSql.append(" AND SAD.ADD_DEF_CODE=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
				}

				if (!parcaliTransfer.equals("")) {
					strSql.append(" AND FOP.PIECE_TRANSFER=? ");
					spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", parcaliTransfer);
				}
			}
		}
		strSql.append(" ) ");
		strSql.append(" ORDER BY ");
		strSql.append(" VALOR_DATE_FORMATSIZ, ");

		if (msgType.equals("S")) { // mesaj tipi gönderim ise alan üyeye göre
			// sırala
			strSql.append(" ALANUYE, ");
			strSql.append(" GONDERENUYE, ");
		}
		else if (msgType.equals("B")) { // // mesaj tipi alım ise gönderen üyeye
			// göre sırala
			strSql.append(" GONDERENUYE, ");
			strSql.append(" ALANUYE, ");
		}
		strSql.append(" ISIN ");
		strSql.append(" ASC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	/**
	 * MKK_TRANSFER_VALOR_DATE_CONTROL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TRANSFER_VALOR_DATE_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TRANSFER_VALOR_DATE_CONTROL)
 public static CSBag controlValorDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			MKKDateTime valorDate = new MKKDateTime(inBag.get("VALOR_DATE").toString());
			MKKDateTime compareDateWeek = MKKDateTimeUtil.addDays(valorDate, 7);
			MKKDateTime compareDateMonth = MKKDateTimeUtil.addMonths(valorDate,1);
			MKKDateTime valorDate2 = new MKKDateTime(inBag.get("VALOR_DATE2").toString());		
			boolean isFromZip = inBag.existsBagKey("FROM_ZIP") ?  inBag.get("FROM_ZIP").toBoolean() : false;
			
			if (isFromZip && MKKDateTimeUtil.isBeforeDate(compareDateMonth, valorDate2)) {
				outBag.put("ACCESS_OK", false);
				ExceptionHandler.throwCSException("Tarih aralığı en fazla 1 ay olmalıdır.");
			}
			else if (!isFromZip && MKKDateTimeUtil.isBeforeDate(compareDateWeek, valorDate2)) {
				outBag.put("ACCESS_OK", false);
				ExceptionHandler.throwCSException("Tarih aralığı en fazla bir hafta olmalıdır.");
			}
			if (!"".equals(inBag.get("VALOR_DATE2").toString())) {
				if (MKKDateTimeUtil.isBeforeDate(valorDate2, valorDate)) {
					outBag.put("ACCESS_OK", false);
					ExceptionHandler.throwCSException("Valör bitiş tarihi, başlangıç tarihinden önce olamaz.");
				}
			}

			outBag.put("ACCESS_OK", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

}
