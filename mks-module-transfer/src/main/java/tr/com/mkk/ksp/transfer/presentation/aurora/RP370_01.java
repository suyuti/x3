package tr.com.mkk.ksp.transfer.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP370_01 extends AbstractReport {

	/*
	 * Kıymet transfer eşleştirme emirleri raporu. FOP_ORDERS, FOP_ORDER_ENTRIES
	 * 
	 */
	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String islemRef = bagIn.get("ISLEM_REF").toString();
		String orderStat = bagIn.get("ORDER_STAT").toString();
		String valorDate = bagIn.get("VALOR_DATE").toString();
		String valorDate2 = bagIn.get("VALOR_DATE2").toString();
		String isin = bagIn.get("EXT_ISIN").toString();
		String addDefCode = bagIn.get("ADD_DEF_CODE").toString();
		String msgType = bagIn.get("MSG_TYPE").toString();
		String ie_flag = bagIn.get("IE_FLAG").toString();
		String extFromMbrId = bagIn.get("EXT_FROM_MBR").toString();
		String extFromAccNo = bagIn.get("EXT_FROM_ACC").toString();
		String extFromSubAcc = bagIn.get("EXT_FROM_SUB_ACC").toString();
		String extToMbrId = bagIn.get("EXT_TO_MBR").toString();
		String extToAccNo = bagIn.get("EXT_TO_ACC").toString();
		String extToSubAcc = bagIn.get("EXT_TO_SUB_ACC").toString();
		String fop97A = bagIn.get("FOP97A").toString();
		String fop95P = bagIn.get("FOP95P").toString();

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
		strSql.append("	         ALANUYE,	  ");
		strSql.append("	         ALANYATIRIMCIHESAPNO,	  ");
		strSql.append("	         ALANYATIRIMCIALTHESAPNO,	  ");
		strSql.append("	         MIC,	  ");
		strSql.append("	         ISIN,	  ");
		strSql.append("	         EKTANIM,	  ");
		strSql.append("	         ADET,	  ");
		strSql.append("	         EMIR_DURUMU,	  ");
		strSql.append("	         ISLEM_YAPAN_KULLANICI_KODU,  ");
		strSql.append("	         FOP97A,	  ");
		strSql.append("	         FOP95P	  ");
		strSql.append("	    FROM (	  ");

		if (KSPConstants.FOP_EXTERNAL_FLAG.equals(ie_flag)) {
			if (orderStat.equals("") || !orderStat.equals("G")) {
				if (msgType.equals(KSPConstants.FOP_MSG_TYPE_SELLER)) {
					strSql.append(" SELECT ");
					strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
					strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
					strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
					strSql.append(
							" DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'Tav-Takas Amaçlı Virman', 6,'Miras', 7,'Ödünç',9,'Teminat',10,'Teminat İade') TRANSFERNEDENI, ");
					strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
					strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
					strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
					strSql.append(" FROM_MBRS.MBR_ID  GONDERENUYE , ");
					strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO , ");
					strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
					strSql.append(" FEA.EXT_MBR_ID  ALANUYE , ");
					strSql.append(" FEA.FOP_EXT_ACC ALANYATIRIMCIHESAPNO , ");
					strSql.append(" '' ALANYATIRIMCIALTHESAPNO, ");
					strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
					strSql.append(" FOP.TRANS_AMOUNT ADET, ");
					strSql.append(
							" DECODE(FOP.FOP_TYPE, 'U', 'Eslesmemis', 'M', 'Eslesmis', 'C', 'İptal', 'R', 'Hatali', 'W', 'Bekleyen', 'Y', 'İptal YMSK', 'S', 'İptal Bekleyen', 'O', 'Gerceklesti', '') EMIR_DURUMU, ");
					strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU , FOP.FOP_97A FOP97A ,FOP.FOP_95P FOP95P ");
					strSql.append(" FROM ");
					strSql.append(" FOP_ORDERS FOP, ");
					strSql.append(" FOP_EXT_ACCS FEA, SUB_ACCOUNTS FROM_SA, ");
					strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
					strSql.append(" MESSAGES MSGS, MBR_USERS MU ,MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM");
					strSql.append(" WHERE ");
					strSql.append(" FOP.RECORD_STATUS='A' ");
					strSql.append(" AND FROM_SA.RECORD_STATUS='A' ");
					strSql.append(" AND FEA.RECORD_STATUS='A' ");
					strSql.append(" AND MCS.RECORD_STATUS='A' ");
					strSql.append(" AND ISNS.RECORD_STATUS='A' ");
					strSql.append(" AND IM.RECORD_STATUS='A' ");
					strSql.append(" AND SAD.RECORD_STATUS='A' ");
					strSql.append(" AND MSGS.RECORD_STATUS='A' ");
					strSql.append(" AND MU.RECORD_STATUS='A' ");
					strSql.append(" AND FROM_MBRS.RECORD_STATUS='A' ");
					strSql.append(" AND FROM_AIM.RECORD_STATUS='A' ");
					strSql.append(" AND FOP.SDR_MBR_ID_OID = FROM_MBRS.OBJID ");
					strSql.append(" AND FOP.SDR_INV_ACC_OID = FROM_AIM.CSD_ACC_ID_OID ");
					strSql.append(" AND FOP.ACC_EXT_ID_OID = FEA.OBJID ");
					strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID = FROM_SA.OBJID ");
					strSql.append(" AND FOP.ISIN_MIC_OID = IM.OBJID ");
					strSql.append(" AND IM.ISIN_OID = ISNS.OBJID ");
					strSql.append(" AND IM.MIC_OID = MCS.OBJID ");
					strSql.append(" AND FOP.ADD_DEF_CODE_OID = SAD.OBJID ");
					strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, 'Y', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
					strSql.append(" AND MSGS.SDR_USERCODE_OID = MU.OBJID ");
					strSql.append(" AND FOP.IE_FLAG = 'E' ");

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

					if (!extFromMbrId.equals("")) {
						strSql.append(" AND FROM_MBRS.MBR_ID = ?  ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromMbrId);
					}

					if (!extFromAccNo.equals("")) {
						strSql.append(" AND FROM_AIM.MBR_ACC_NO = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromAccNo);
					}

					if (!extFromSubAcc.equals("")) {
						strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromSubAcc);
					}

					if (!extToMbrId.equals("")) {
						strSql.append(" AND FEA.EXT_MBR_ID = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToMbrId);
					}

					if (!extToAccNo.equals("")) {
						strSql.append(" AND FEA.FOP_EXT_ACC = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToAccNo);
					}

					if (!isin.equals("")) {
						strSql.append(" AND ISNS.ISIN=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
					}

					if (!addDefCode.equals("")) {
						strSql.append(" AND SAD.ADD_DEF_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
					}
					if (!fop97A.equals("")) {
						strSql.append(" AND FOP.FOP_97A =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop97A);
					}
					if (!fop95P.equals("")) {
						strSql.append(" AND FOP.FOP_95P =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop95P);
					}

				}
				else if (msgType.equals(KSPConstants.FOP_MSG_TYPE_BUYER)) {

					strSql.append(" SELECT ");
					strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
					strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
					strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
					strSql.append(
							" DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'Tav-Takas Amaçlı Virman', 6,'Miras', 7,'Ödünç') TRANSFERNEDENI, ");
					strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
					strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
					strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
					strSql.append(" FEA.EXT_MBR_ID GONDERENUYE , ");
					strSql.append(" FEA.FOP_EXT_ACC GONDERENYATIRIMCIHESAPNO , ");
					strSql.append(" '' GONDERENYATIRIMCIALTHESAPNO, ");
					strSql.append(" TO_MBRS.MBR_ID  ALANUYE , ");
					strSql.append(" TO_AIM.MBR_ACC_NO  ALANYATIRIMCIHESAPNO , ");
					strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
					strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
					strSql.append(" FOP.TRANS_AMOUNT ADET, ");
					strSql.append(
							" DECODE(FOP.FOP_TYPE, 'U', 'Eslesmemis', 'M', 'Eslesmis', 'C', 'İptal', 'R', 'Hatali', 'W', 'Bekleyen', 'Y', 'İptal YMSK', 'S', 'İptal Bekleyen', 'O', 'Gerceklesti', '') EMIR_DURUMU, ");
					strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU  , FOP.FOP_97A FOP97A ,FOP.FOP_95P FOP95P ");
					strSql.append(" FROM ");
					strSql.append(" FOP_ORDERS FOP, ");
					strSql.append(" FOP_EXT_ACCS FEA, SUB_ACCOUNTS TO_SA, ");
					strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
					strSql.append(" MESSAGES MSGS, MBR_USERS MU ,MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM");
					strSql.append(" WHERE ");
					strSql.append(" FOP.RECORD_STATUS='A' ");
					strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
					strSql.append(" AND FEA.RECORD_STATUS='A' ");
					strSql.append(" AND MCS.RECORD_STATUS='A' ");
					strSql.append(" AND ISNS.RECORD_STATUS='A' ");
					strSql.append(" AND IM.RECORD_STATUS='A' ");
					strSql.append(" AND SAD.RECORD_STATUS='A' ");
					strSql.append(" AND MSGS.RECORD_STATUS='A' ");
					strSql.append(" AND MU.RECORD_STATUS='A' ");
					strSql.append(" AND TO_MBRS.RECORD_STATUS='A' ");
					strSql.append(" AND TO_AIM.RECORD_STATUS='A' ");
					strSql.append(" AND FOP.RCV_MBR_ID_OID = TO_MBRS.OBJID ");
					strSql.append(" AND FOP.RCV_INV_ACC_OID = TO_AIM.CSD_ACC_ID_OID ");
					strSql.append(" AND FOP.ACC_EXT_ID_OID = FEA.OBJID ");
					strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID = TO_SA.OBJID ");
					strSql.append(" AND FOP.ISIN_MIC_OID = IM.OBJID ");
					strSql.append(" AND IM.ISIN_OID = ISNS.OBJID ");
					strSql.append(" AND IM.MIC_OID = MCS.OBJID ");
					strSql.append(" AND FOP.ADD_DEF_CODE_OID = SAD.OBJID ");
					strSql.append(" AND MSGS.OBJID = DECODE(FOP.FOP_TYPE, 'C', FOP.CANC_MSG_ID_OID, 'Y', FOP.CANC_MSG_ID_OID, FOP.MSG_ID_OID) ");
					strSql.append(" AND MSGS.SDR_USERCODE_OID = MU.OBJID ");
					strSql.append(" AND FOP.IE_FLAG = 'E' ");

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

					if (!extFromMbrId.equals("")) {
						strSql.append(" AND FEA.EXT_MBR_ID = ?   ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromMbrId);
					}

					if (!extFromAccNo.equals("")) {
						strSql.append(" AND FEA.FOP_EXT_ACC = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromAccNo);
					}

					if (!extToSubAcc.equals("")) {
						strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToSubAcc);
					}

					if (!extToMbrId.equals("")) {
						strSql.append(" AND TO_MBRS.MBR_ID = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToMbrId);
					}

					if (!extToAccNo.equals("")) {
						strSql.append(" AND TO_AIM.MBR_ACC_NO = ?  ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToAccNo);
					}

					if (!isin.equals("")) {
						strSql.append(" AND ISNS.ISIN=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
					}

					if (!addDefCode.equals("")) {
						strSql.append(" AND SAD.ADD_DEF_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
					}
					if (!fop97A.equals("")) {
						strSql.append(" AND FOP.FOP_97A =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop97A);
					}
					if (!fop95P.equals("")) {
						strSql.append(" AND FOP.FOP_95P =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop95P);
					}
				}
			}

			if (orderStat.equals("") || orderStat.equals("G")) {

				if (orderStat.equals("")) {
					strSql.append(" UNION ALL ");
				}
				if (msgType.equals(KSPConstants.FOP_MSG_TYPE_SELLER)) {
					strSql.append(" SELECT ");
					strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
					strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
					strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
					strSql.append(
							" DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'Tav-Takas Amaçlı Virman', 6,'Miras', 7,'Ödünç') TRANSFERNEDENI, ");
					strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
					strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
					strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
					strSql.append(" FROM_MBRS.MBR_ID  GONDERENUYE , ");
					strSql.append(" FROM_AIM.MBR_ACC_NO GONDERENYATIRIMCIHESAPNO , ");
					strSql.append(" FROM_SA.SUB_ACC_CODE GONDERENYATIRIMCIALTHESAPNO, ");
					strSql.append(" FEA.EXT_MBR_ID  ALANUYE , ");
					strSql.append(" FEA.FOP_EXT_ACC ALANYATIRIMCIHESAPNO , ");
					strSql.append(" '' ALANYATIRIMCIALTHESAPNO, ");
					strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
					strSql.append(" FOP.TRANS_AMOUNT ADET, ");
					strSql.append(" 'Giriş' EMIR_DURUMU, ");
					strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU  , FOP.FOP_97A FOP97A ,FOP.FOP_95P FOP95P ");
					strSql.append(" FROM ");
					strSql.append(" FOP_ORDER_ENTRIES FOP, ");
					strSql.append(" FOP_EXT_ACCS FEA, SUB_ACCOUNTS FROM_SA, ");
					strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
					strSql.append(" MESSAGES MSGS, MBR_USERS MU ,MEMBERS FROM_MBRS, ACCS_IN_MBRS FROM_AIM  ");
					strSql.append(" WHERE ");
					strSql.append(" FOP.RECORD_STATUS='A' ");
					strSql.append(" AND FROM_SA.RECORD_STATUS='A' ");
					strSql.append(" AND FEA.RECORD_STATUS='A' ");
					strSql.append(" AND MCS.RECORD_STATUS='A' ");
					strSql.append(" AND ISNS.RECORD_STATUS='A' ");
					strSql.append(" AND IM.RECORD_STATUS='A' ");
					strSql.append(" AND SAD.RECORD_STATUS='A' ");
					strSql.append(" AND MSGS.RECORD_STATUS='A' ");
					strSql.append(" AND MU.RECORD_STATUS='A' ");
					strSql.append(" AND FROM_MBRS.RECORD_STATUS='A' ");
					strSql.append(" AND FROM_AIM.RECORD_STATUS='A' ");
					strSql.append(" AND FOP.SDR_MBR_ID_OID = FROM_MBRS.OBJID ");
					strSql.append(" AND FOP.SDR_INV_ACC_OID = FROM_AIM.CSD_ACC_ID_OID ");
					strSql.append(" AND FOP.ACC_EXT_ID_OID = FEA.OBJID ");
					strSql.append(" AND FOP.SDR_INV_SUB_ACC_OID=FROM_SA.OBJID ");
					strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
					strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
					strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
					strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
					strSql.append(" AND MSGS.OBJID = FOP.MSG_ID_OID ");
					strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
					strSql.append(" AND FOP.FOP_ORDER_OID is null ");
					strSql.append(" AND FOP.IE_FLAG = 'E' ");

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

					if (!extFromMbrId.equals("")) {
						strSql.append(" AND FROM_MBRS.MBR_ID = ?  ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromMbrId);
					}

					if (!extFromAccNo.equals("")) {
						strSql.append(" AND FROM_AIM.MBR_ACC_NO = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromAccNo);
					}

					if (!extFromSubAcc.equals("")) {
						strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromSubAcc);
					}

					if (!extToMbrId.equals("")) {
						strSql.append(" AND FEA.EXT_MBR_ID = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToMbrId);
					}

					if (!extToAccNo.equals("")) {
						strSql.append(" AND FEA.FOP_EXT_ACC = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToAccNo);
					}

					if (!isin.equals("")) {
						strSql.append(" AND ISNS.ISIN=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
					}

					if (!addDefCode.equals("")) {
						strSql.append(" AND SAD.ADD_DEF_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
					}
					if (!fop97A.equals("")) {
						strSql.append(" AND FOP.FOP_97A =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop97A);
					}
					if (!fop95P.equals("")) {
						strSql.append(" AND FOP.FOP_95P =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop95P);
					}
				}
				else if (msgType.equals(KSPConstants.FOP_MSG_TYPE_BUYER)) {

					strSql.append(" SELECT ");
					strSql.append(" FOP.VALOR_DATE VALOR_DATE_FORMATSIZ,");
					strSql.append(" TO_CHAR(FOP.VALOR_DATE,'DD/MM/YYYY') VALORTARIHI, ");
					strSql.append(" FOP.FOP_MSG_REF ISLEMREFERANSI, ");
					strSql.append(
							" DECODE(FOP.TRANS_REASON, 1,'Devir', 2,'Hibe', 3,'Tav-Takas Amaçlı Virman', 6,'Miras', 7,'Ödünç') TRANSFERNEDENI, ");
					strSql.append(" DECODE(FOP.FOP_MSG_TYPE, 'S','Gönderim', 'B','Alım') ISLEM_TURU, ");
					strSql.append(" FOP.PIECE_TRANSFER PARCALI_TRANSFER, ");
					strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
					strSql.append(" FEA.EXT_MBR_ID GONDERENUYE , ");
					strSql.append(" FEA.FOP_EXT_ACC GONDERENYATIRIMCIHESAPNO , ");
					strSql.append(" '' GONDERENYATIRIMCIALTHESAPNO, ");
					strSql.append(" TO_MBRS.MBR_ID  ALANUYE , ");
					strSql.append(" TO_AIM.MBR_ACC_NO  ALANYATIRIMCIHESAPNO , ");
					strSql.append(" TO_SA.SUB_ACC_CODE ALANYATIRIMCIALTHESAPNO, ");
					strSql.append(" MCS.MIC MIC, ISNS.ISIN ISIN, SAD.ADD_DEF_CODE EKTANIM, ");
					strSql.append(" FOP.TRANS_AMOUNT ADET, ");
					strSql.append(" 'Giriş' EMIR_DURUMU, ");
					strSql.append(" MU.MBR_USERCODE ISLEM_YAPAN_KULLANICI_KODU , FOP.FOP_97A FOP97A ,FOP.FOP_95P FOP95P ");
					strSql.append(" FROM ");
					strSql.append(" FOP_ORDER_ENTRIES FOP, ");
					strSql.append(" FOP_EXT_ACCS FEA, SUB_ACCOUNTS TO_SA, ");
					strSql.append(" MICS MCS, ISINS ISNS, ISINS_MICS IM, SEC_ADDITIONAL_DEFS SAD, ");
					strSql.append(" MESSAGES MSGS, MBR_USERS MU ,MEMBERS TO_MBRS, ACCS_IN_MBRS TO_AIM ");
					strSql.append(" WHERE ");
					strSql.append(" FOP.RECORD_STATUS='A' ");
					strSql.append(" AND TO_SA.RECORD_STATUS='A' ");
					strSql.append(" AND FEA.RECORD_STATUS='A' ");
					strSql.append(" AND MCS.RECORD_STATUS='A' ");
					strSql.append(" AND ISNS.RECORD_STATUS='A' ");
					strSql.append(" AND IM.RECORD_STATUS='A' ");
					strSql.append(" AND SAD.RECORD_STATUS='A' ");
					strSql.append(" AND MSGS.RECORD_STATUS='A' ");
					strSql.append(" AND MU.RECORD_STATUS='A' ");
					strSql.append(" AND TO_MBRS.RECORD_STATUS='A' ");
					strSql.append(" AND TO_AIM.RECORD_STATUS='A' ");
					strSql.append(" AND FOP.RCV_MBR_ID_OID = TO_MBRS.OBJID ");
					strSql.append(" AND FOP.RCV_INV_ACC_OID = TO_AIM.CSD_ACC_ID_OID ");
					strSql.append(" AND FOP.ACC_EXT_ID_OID = FEA.OBJID ");
					strSql.append(" AND FOP.RCV_INV_SUB_ACC_OID=TO_SA.OBJID ");
					strSql.append(" AND FOP.ISIN_MIC_OID=IM.OBJID ");
					strSql.append(" AND IM.ISIN_OID=ISNS.OBJID ");
					strSql.append(" AND IM.MIC_OID=MCS.OBJID ");
					strSql.append(" AND FOP.ADD_DEF_CODE_OID=SAD.OBJID ");
					strSql.append(" AND MSGS.OBJID = FOP.MSG_ID_OID ");
					strSql.append(" AND MSGS.SDR_USERCODE_OID=MU.OBJID ");
					strSql.append(" AND FOP.FOP_ORDER_OID is null ");
					strSql.append(" AND FOP.IE_FLAG = 'E' ");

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

					if (!extFromMbrId.equals("")) {
						strSql.append(" AND FEA.EXT_MBR_ID = ?   ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromMbrId);
					}

					if (!extFromAccNo.equals("")) {
						strSql.append(" AND FEA.FOP_EXT_ACC = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extFromAccNo);
					}

					if (!extToSubAcc.equals("")) {
						strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToSubAcc);
					}

					if (!extToMbrId.equals("")) {
						strSql.append(" AND TO_MBRS.MBR_ID = ? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToMbrId);
					}

					if (!extToAccNo.equals("")) {
						strSql.append(" AND TO_AIM.MBR_ACC_NO = ?  ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", extToAccNo);
					}

					if (!isin.equals("")) {
						strSql.append(" AND ISNS.ISIN=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
					}

					if (!addDefCode.equals("")) {
						strSql.append(" AND SAD.ADD_DEF_CODE=? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
					}
					if (!fop97A.equals("")) {
						strSql.append(" AND FOP.FOP_97A =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop97A);
					}
					if (!fop95P.equals("")) {
						strSql.append(" AND FOP.FOP_95P =? ");
						spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fop95P);
					}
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

}
