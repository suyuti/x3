package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;

public class RP379 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();
		StringBuilder strSql = new StringBuilder();

		String dateStart = bagIn.existsBagKey("DATE_START") ? bagIn.get("DATE_START").toString() : null;
		String dateEnd = bagIn.existsBagKey("DATE_END") ? bagIn.get("DATE_END").toString() : null;
		String portSaklUye = bagIn.existsBagKey("PORTFOY_SAKLAYICISI_UYE") ? bagIn.get("PORTFOY_SAKLAYICISI_UYE").toString() : null;
		String fonSaklUye = bagIn.existsBagKey("FON_KURUCUSU_UYE") ? bagIn.get("FON_KURUCUSU_UYE").toString() : null;
		String isin = bagIn.existsBagKey("ISIN") ? bagIn.get("ISIN").toString() : null;
		String fonKodu = bagIn.existsBagKey("EXCH_CODE") ? bagIn.get("EXCH_CODE").toString() : null;
		Member member = new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE);
		String memberObjId = member.getObjid();
		int index = 0;

		strSql.append(" /*RP379*/  ");
		strSql.append(" 	SELECT TARIH,	  ");
		strSql.append(" 	       IHR_MBR_ID AS FON_KURUCUSU_UYE,	  ");
		strSql.append(" 	       KIYMET_YONETICISI AS PORTFOY_SAKLAYICISI_UYE,	  ");
		strSql.append(" 	       ISIN,	  ");
		strSql.append(" 	       ISIN_DESC AS ISIN_ACIKLAMA,	  ");
		strSql.append(" 	       BALANCE_IHRACSAT AS IHRACSAT_PAY_ADEDI,	  ");
		strSql.append(" 	       DOLASIM AS DOLASIMDAKI_PAY_ADEDI,	  ");
		strSql.append(" 	       PAY_ARTTIRIM AS TOPLAM_PAY_ARTIRIMI,	  ");
		strSql.append(" 	       PAY_AZALTIM AS TOPLAM_PAY_AZALTIMI,	  ");
		strSql.append(" 	       ALIS AS TOPLAM_ALIS,	  ");
		strSql.append(" 	       SATIS AS TOPLAM_SATIS,	  ");
		strSql.append(" 	       ADD_DEF_CODE AS EK_TANIM	  ");
		strSql.append(" 	  FROM (SELECT NVL (A.TARIH, B.TARIH) TARIH,	  ");
		strSql.append(" 	               NVL (A.IHR_MBR_ID, B.IHR_MBR_ID) IHR_MBR_ID,	  ");
		strSql.append(" 	               NVL (A.KIYMET_YONETICISI, B.KIYMET_YONETICISI)	  ");
		strSql.append(" 	                  KIYMET_YONETICISI,	  ");
		strSql.append(" 	               NVL (A.ISIN, B.ISIN) ISIN,	  ");
		strSql.append(" 	               NVL (A.ISIN_DESC, B.ISIN_DESC) ISIN_DESC,	  ");
		strSql.append(" 	               NVL (BALANCE_IHRACSAT, 0) BALANCE_IHRACSAT,	  ");
		strSql.append(" 	               NVL (DOLASIM, 0) DOLASIM,	  ");
		strSql.append(" 	               NVL (PAY_ARTTIRIM, 0) PAY_ARTTIRIM,	  ");
		strSql.append(" 	               NVL (PAY_AZALTIM, 0) PAY_AZALTIM,	  ");
		strSql.append(" 	               NVL (ALIS, 0) ALIS,	  ");
		strSql.append(" 	               NVL (SATIS, 0) SATIS,	  ");
		strSql.append(" 				   NVL (B.ADD_DEF_CODE, A.ADD_DEF_CODE) ADD_DEF_CODE   ");
		strSql.append(" 	          FROM    (  SELECT TO_CHAR (TO_DATE (T.DATE_OID, 'YYYYMMDD'),	  ");
		strSql.append(" 	                                     'DD/MM/YYYY')	  ");
		strSql.append(" 	                               TARIH,	  ");
		strSql.append(" 	                            IM.IHR_MBR_ID,	  ");
		strSql.append(" 	                            IM.KIYMET_YONETICISI,	  ");
		strSql.append(" 	                            IM.ISIN,	  ");
		strSql.append(" 	                            IM.ISIN_DESC,	  ");
		strSql.append(" 								ADD_DEF_CODE, ");
		strSql.append(" 	                            TRUNC (	  ");
		strSql.append(" 	                               NVL (	  ");
		strSql.append(" 	                                  SUM (	  ");
		strSql.append(" 	                                     DECODE (IC.INST_CODE,	  ");
		strSql.append(" 	                                             'YFART', TRANS_AMOUNT,	  ");
		strSql.append(" 	                                             'YFBIR', TRANS_AMOUNT)),	  ");
		strSql.append(" 	                                  0),	  ");
		strSql.append(" 	                               3)	  ");
		strSql.append(" 	                               PAY_ARTTIRIM,	  ");
		strSql.append(" 	                            TRUNC (	  ");
		strSql.append(" 	                               NVL (	  ");
		strSql.append(" 	                                  SUM (	  ");
		strSql.append(" 	                                     DECODE (IC.INST_CODE,	  ");
		strSql.append(" 	                                             'YFAZL', TRANS_AMOUNT,	  ");
		strSql.append(" 	                                             'YFTSY', TRANS_AMOUNT)),	  ");
		strSql.append(" 	                                  0),	  ");
		strSql.append(" 	                               3)	  ");
		strSql.append(" 	                               PAY_AZALTIM,	  ");
		strSql.append(" 	                              TRUNC (	  ");
		strSql.append(" 	                                 NVL (	  ");
		strSql.append(" 	                                    SUM (	  ");
		strSql.append(" 	                                       DECODE (IC.INST_CODE,	  ");
		strSql.append(" 	                                               'YFALS', TRANS_AMOUNT)),	  ");
		strSql.append(" 	                                    0),	  ");
		strSql.append(" 	                                 3)	  ");
		strSql.append(" 	                            + TRUNC (	  ");
		strSql.append(" 	                                 NVL (	  ");
		strSql.append(" 	                                    SUM (	  ");
		strSql.append(" 	                                       DECODE (	  ");
		strSql.append(" 	                                          IC.INST_CODE,	  ");
		strSql.append(" 	                                          'FATRN', DECODE (ACC_CLASS_OID,	  ");
		strSql.append(" 	                                                           '6', TRANS_AMOUNT,'8a8ae4611f0f7731011f1e155ce82096',TRANS_AMOUNT))),	  ");
		strSql.append(" 	                                    0),	  ");
		strSql.append(" 	                                 3)	  ");
		strSql.append(" 	                               ALIS,	  ");
		strSql.append(" 	                              TRUNC (	  ");
		strSql.append(" 	                                 NVL (	  ");
		strSql.append(" 	                                    SUM (	  ");
		strSql.append(" 	                                       DECODE (IC.INST_CODE,	  ");
		strSql.append(" 	                                               'YFSAT', TRANS_AMOUNT)),	  ");
		strSql.append(" 	                                    0),	  ");
		strSql.append(" 	                                 3)	  ");
		strSql.append(" 	                            + TRUNC (	  ");
		strSql.append(" 	                                 NVL (	  ");
		strSql.append(" 	                                    SUM (	  ");
		strSql.append(" 	                                       DECODE (	  ");
		strSql.append(" 	                                          IC.INST_CODE,	  ");
		strSql.append(" 	                                          'FSTRN', DECODE (ACC_CLASS_OID,	  ");
		strSql.append(" 	                                                           '6', TRANS_AMOUNT))),	  ");
		strSql.append(" 	                                    0),	  ");
		strSql.append(" 	                                 3)	  ");
		strSql.append(" 	                               SATIS	  ");
		strSql.append(" 	                       FROM VERA.ISINS_MICS IM,	  ");
		strSql.append(" 	                            VERA.AGG_TRANSACTION_ACCOUNT_01 T,	  ");
		strSql.append(" 	                            VERA.INST_CODES IC	  ");
		strSql.append(" 	                      WHERE     T.ISIN_MIC_OID = IM.ISIN_MIC_OID	  ");
		strSql.append(" 	                            AND T.INST_CODE_OID = IC.INST_CODE_OID	  ");
		strSql.append(" 	                            AND (   (    IC.INST_CODE IN	  ");
		strSql.append(" 	                                            ('YFART',	  ");
		strSql.append(" 	                                             'YFBIR',	  ");
		strSql.append(" 	                                             'YFAZL',	  ");
		strSql.append(" 	                                             'YFTSY',	  ");
		strSql.append(" 	                                             'YFSAT',	  ");
		strSql.append(" 	                                             'YFALS',	  ");
		strSql.append(" 	                                             'FSTRN')	  ");
		strSql.append(" 	                                     AND TRANS_DIRECTION = 1)	  ");
		strSql.append(" 	                                 OR (    IC.INST_CODE IN ('FATRN')	  ");
		strSql.append(" 	                                     AND TRANS_DIRECTION = -1))	  ");
		strSql.append(" 	                            AND IM.SEC_CLASS_CODE = 'Fon'	  ");

		if (dateStart != null && !dateStart.equals("") && dateEnd != null && !dateEnd.equals("")) {
			strSql.append(" AND T.DATE_OID BETWEEN ? AND ? ");
			spOut.put("PARAMS", index++, "-1", dateStart);
			spOut.put("PARAMS", index++, "-1", dateEnd);
		}
		if (fonKodu != null && !fonKodu.equals("")) {
			strSql.append(" AND IM.EXCH_CODE= ? ");
			spOut.put("PARAMS", index++, "-1", fonKodu);
		}
		if (portSaklUye != null && !portSaklUye.equals("")) {
			strSql.append(" AND IM.KIYMET_YONETICISI = ? ");
			spOut.put("PARAMS", index++, "-1", portSaklUye);
		}

		if (fonSaklUye != null && !fonSaklUye.equals("")) {
			strSql.append(" AND IM.IHR_MBR_ID= ? ");
			spOut.put("PARAMS", index++, "-1", fonSaklUye);
		}

		if (isin != null && !isin.equals("")) {
			strSql.append(" AND IM.ISIN= ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}
		strSql.append(" 	                   GROUP BY TO_CHAR (TO_DATE (T.DATE_OID, 'YYYYMMDD'),	  ");
		strSql.append(" 	                                     'DD/MM/YYYY'),	  ");
		strSql.append(" 	                            IM.IHR_MBR_ID,	  ");
		strSql.append(" 	                            IM.KIYMET_YONETICISI,	  ");
		strSql.append(" 	                            IM.ISIN,	  ");
		strSql.append(" 	                            IM.ISIN_DESC, ADD_DEF_CODE ) A	  ");
		strSql.append(" 	               FULL OUTER JOIN	  ");
		strSql.append(" 	                  (  SELECT TO_CHAR (TO_DATE (A.DATE_OID, 'YYYYMMDD'),	  ");
		strSql.append(" 	                                     'DD/MM/YYYY')	  ");
		strSql.append(" 	                               TARIH,	  ");
		strSql.append(" 	                            IM.IHR_MBR_ID,	  ");
		strSql.append(" 	                            IM.KIYMET_YONETICISI,	  ");
		strSql.append(" 	                            IM.ISIN,	  ");
		strSql.append(" 	                            IM.ISIN_DESC,	  ");
		strSql.append("  ADD_DEF_CODE, ");
		strSql.append(" SUM(   TRUNC (NVL (CASE WHEN A.SEC_CLASS_CODE = 'BYF' ");

		if (memberObjId != null && !memberObjId.equals("")) {
			strSql.append(" AND MBR_OID= ? ");
			spOut.put("PARAMS", index++, "-1", memberObjId);
		}

		strSql.append(" AND ACC_CLASS_CODE='5' THEN BALANCE_ACC ELSE    CASE WHEN ACC_CLASS_CODE='18' THEN BALANCE_ACC ELSE 0 END        END, 0), 3)     )    BALANCE_IHRACSAT, ");

		strSql.append(" SUM(   TRUNC (NVL (BALANCE_ACC - ( TRUNC (NVL (CASE WHEN A.SEC_CLASS_CODE = 'BYF' ");

		if (memberObjId != null && !memberObjId.equals("")) {
			strSql.append(" AND MBR_OID= ? ");
			spOut.put("PARAMS", index++, "-1", memberObjId);
		}

		strSql.append(" AND ACC_CLASS_CODE='5' THEN BALANCE_ACC ELSE    CASE WHEN ACC_CLASS_CODE='18' THEN BALANCE_ACC ELSE 0 END      END, 0), 3)     ), 0), 3)) DOLASIM ");

		strSql.append(" FROM VERA.ISINS_MICS IM, VERA.AGG_MEMBER_ISIN_BALANCE_01 A,VERA.ACCOUNT_CLASSES AC ");

		strSql.append(" 	                      WHERE     IM.ISIN_MIC_OID = A.ISIN_MIC_OID	  ");
		strSql.append(" 	                            AND IM.SEC_CLASS_CODE = 'Fon'	  ");
		strSql.append(" 								AND A.ACC_CLASS_OID = AC.ACC_CLASS_OID ");

		if (dateStart != null && !dateStart.equals("") && dateEnd != null && !dateEnd.equals("")) {
			strSql.append(" AND A.DATE_OID BETWEEN ? AND ? ");
			spOut.put("PARAMS", index++, "-1", dateStart);
			spOut.put("PARAMS", index++, "-1", dateEnd);
		}
		if (fonKodu != null && !fonKodu.equals("")) {
			strSql.append(" AND IM.EXCH_CODE= ? ");
			spOut.put("PARAMS", index++, "-1", fonKodu);
		}
		if (portSaklUye != null && !portSaklUye.equals("")) {
			strSql.append(" AND IM.KIYMET_YONETICISI = ? ");
			spOut.put("PARAMS", index++, "-1", portSaklUye);
		}

		if (fonSaklUye != null && !fonSaklUye.equals("")) {
			strSql.append(" AND IM.IHR_MBR_ID= ? ");
			spOut.put("PARAMS", index++, "-1", fonSaklUye);
		}

		if (isin != null && !isin.equals("")) {
			strSql.append(" AND IM.ISIN= ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}
		strSql.append(" 	                   GROUP BY TO_CHAR (TO_DATE (A.DATE_OID, 'YYYYMMDD'),	  ");
		strSql.append(" 	                                     'DD/MM/YYYY'),	  ");
		strSql.append(" 	                            IM.IHR_MBR_ID,	  ");
		strSql.append(" 	                            IM.KIYMET_YONETICISI,	  ");
		strSql.append(" 	                            IM.ISIN,	  ");
		strSql.append(" 	                            IM.ISIN_DESC,	  ");
		strSql.append(" 	                            ADD_DEF_CODE ) B	  ");
		strSql.append(" 	               ON     A.TARIH = B.TARIH	  ");
		strSql.append(" 	                  AND A.IHR_MBR_ID = B.IHR_MBR_ID	  ");
		strSql.append(" 	                  AND NVL (A.KIYMET_YONETICISI, 'X') =	  ");
		strSql.append(" 	                         NVL (B.KIYMET_YONETICISI, 'X')	  ");
		strSql.append(" 	                  AND A.ISIN = B.ISIN	  ");
		strSql.append(" 	                  AND A.ADD_DEF_CODE = B.ADD_DEF_CODE	  ");
		strSql.append(" 	                  AND A.ISIN_DESC = B.ISIN_DESC)	  ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}