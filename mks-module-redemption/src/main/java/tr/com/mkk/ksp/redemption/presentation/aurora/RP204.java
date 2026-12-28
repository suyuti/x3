
package tr.com.mkk.ksp.redemption.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;

public class RP204 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		validate(bagIn);

		String sqlStr = "";
		sqlStr += " SELECT /* RP204 - TCMB İtfa/Kupon Raporu */ " +
				" TO_CHAR(OYK.MESAJ_TARIHI,'DD/MM/YYYY') MESAJ_TARIHI,  " +
				" I.ISIN KIYMET_KODU, " +
				" TCMB.ISLEM_TURU ISLEM_TURU, " + // "DECODE(TCMB.ISLEM_TURU,'I','İtfa','K','Kupon
													// Ödeme','') ISLEM_TURU, ";
				" TO_CHAR(TCMB.VADE_TARIHI,'DDMMYY') VADE_TARIHI, " +
				" B.BANK_CODE BANKA_KODU, " +
				" BB.BRANCH_CODE SUBE_KODU, " +
				" CASE " +
				" WHEN TCMB.HESAP_NO = '0' THEN LPAD ('0', 16, '0') " +
				" ELSE (SELECT  IBAN FROM CORRBANK_ACCOUNTS WHERE ACCOUNT_NO=TCMB.HESAP_NO AND RECORD_STATUS = 'A') " +
				" END IBAN, " +
				" TCMB.TOPLAM_NOMINAL  TOPLAM_NOMINAL " +
				"FROM " +
				" DIBS_TCMB_BILGILERI TCMB, " +
				" DIBS_ODEME_YAPILACAK_KIYMET OYK, " +
				" ISINS_MICS IM, ISINS I, " +
				" BANKS B, BANK_BRANCHES BB " +
				"WHERE " +
				" TCMB.ODEME_YAP_KIYMET_OID = OYK.OBJID " +
				" AND TCMB.ISIN_MIC_OID = IM.OBJID " +
				" AND IM.ISIN_OID = I.OBJID " +
				" AND TCMB.BANK_CODE_OID = B.OBJID " +
				" AND TCMB.BANK_BRANCH_OID = BB.OBJID " +
				" AND TCMB.RECORD_STATUS='A' " +
				" AND OYK.RECORD_STATUS='A' " +
				" AND IM.RECORD_STATUS='A' " +
				" AND I.RECORD_STATUS='A' " +
				" AND B.RECORD_STATUS='A' " +
				" AND BB.RECORD_STATUS='A' " +
				" AND OYK.TCMB_RAPOR_FLAG = ? ";

		spOut.put("PARAMS", index++, "-1", RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);

		// ÖDEME TARİHİ zorunlu
		String odemeTarihi = bagIn.get("ODEME_TARIHI").toString();
		String odemeTarihi2 = bagIn.get("ODEME_TARIHI2").toString();
		sqlStr += " AND TCMB.VADE_TARIHI BETWEEN TO_DATE(?,'yyyymmdd') AND TO_DATE(?,'yyyymmdd') ";
		spOut.put("PARAMS", index++, "-1", odemeTarihi);
		spOut.put("PARAMS", index++, "-1", odemeTarihi2);

		// MESAJ_TARIHI
		String mesajTarihi = bagIn.get("MESAJ_TARIHI").toString();
		if (!mesajTarihi.equals("")) {
			sqlStr += " AND OYK.MESAJ_TARIHI = TO_DATE(?,'yyyymmdd') ";
			spOut.put("PARAMS", index++, "-1", mesajTarihi);
		}

		// ISLEM TURU ZORUNLU degil
		String islemTuru = bagIn.get("ISLEM_TURU").toString();
		if (!islemTuru.equals("")) {
			sqlStr += " AND TCMB.ISLEM_TURU = ? ";
			spOut.put("PARAMS", index++, "-1", islemTuru);
		}

		// ISIN
		String isin = bagIn.get("ISIN").toString();
		if (!isin.equals("")) {
			sqlStr += " AND I.ISIN = ? ";
			spOut.put("PARAMS", index++, "-1", isin);
		}
		else {
			sqlStr += " AND OYK.ISIN_MIC_OID NOT IN (SELECT OYK1.ISIN_MIC_OID FROM DIBS_ODEME_YAPILACAK_KIYMET OYK1 " +
					" WHERE OYK1.RECORD_STATUS = 'A'" +
					" AND OYK1.TCMB_RAPOR_FLAG = ? ";
			spOut.put("PARAMS", index++, "-1", RedemptionConstants.TCMB_RAPOR_FLAG_FALSE);

			if (!islemTuru.equals("")) {
				sqlStr += " AND OYK1.ISLEM_TURU = ? ";
				spOut.put("PARAMS", index++, "-1", islemTuru);
				sqlStr += " ) ";
			}
			else {
				sqlStr += " AND OYK1.ISLEM_TURU IN('I','K','A') )";
			}

		}

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}

	public CSBag validate(CSBag bagIn) throws CSException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		SP sqlSP = new SP();
		int index = 0;
		try {
			String sqlStr = "";
			if (!"".equals(bagIn.get("ISIN").toString())) {
				sqlStr = "SELECT " +
						" OYK.OBJID FROM DIBS_ODEME_YAPILACAK_KIYMET OYK, ISINS_MICS IM, ISINS I " +
						" WHERE " +
						" IM.ISIN_OID = I.OBJID " +
						" AND IM.OBJID = OYK.ISIN_MIC_OID " +
						" AND I.ISIN = ? " +
						" AND OYK.VADE_TARIHI BETWEEN TO_DATE(?,'yyyymmdd') AND TO_DATE(?,'yyyymmdd') " +
						" AND OYK.TCMB_RAPOR_FLAG = ? " +
						" AND OYK.RECORD_STATUS='A' " +
						" AND I.RECORD_STATUS = 'A' " +
						" AND IM.RECORD_STATUS = 'A' ";

				sqlSP.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
			}
			else {
				// ISIN girilmemişse kontrol yapılmayacak
				return new CSBag();
				/*
				 * sqlStr = "SELECT " +
				 * 
				 * "OYK.OBJID FROM DIBS_ODEME_YAPILACAK_KIYMET OYK " + "WHERE " + "OYK.VADE_TARIHI BETWEEN TO_DATE(?,'yyyymmdd') AND TO_DATE(?,'yyyymmdd') " + "AND OYK.ISLEM_TURU = ? " +
				 * "AND OYK.TCMB_RAPOR_FLAG = ?" + "AND OYK.RECORD_STATUS='A' " ;
				 */
			}

			String odemeTarihi = bagIn.get("ODEME_TARIHI").toString();
			String odemeTarihi2 = bagIn.get("ODEME_TARIHI2").toString();

			sqlSP.put("PARAMS", index++, "-1", odemeTarihi);
			sqlSP.put("PARAMS", index++, "-1", odemeTarihi2);
			sqlSP.put("PARAMS", index++, "-1", RedemptionConstants.TCMB_RAPOR_FLAG_FALSE);

			String islemTuru = bagIn.get("ISLEM_TURU").toString();
			if (!islemTuru.equals("")) {
				sqlStr += " AND OYK.ISLEM_TURU = ? ";
				sqlSP.put("PARAMS", index++, "-1", islemTuru);
			}

			String mesajTarihi = bagIn.get("MESAJ_TARIHI").toString();
			if (!mesajTarihi.equals("")) {
				sqlStr += " AND OYK.MESAJ_TARIHI = TO_DATE(?,'yyyymmdd') ";
				sqlSP.put("PARAMS", index++, "-1", mesajTarihi);
			}

			sqlSP.put("SQL_STR", sqlStr);
			conn = JdbcUtil.getConnection(KSPConstants.RAPORDS);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			result = pstmt.executeQuery();

			if (result.next()) {
				throw new KSPException(ErrorConstants.IK05_errorCode, "");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return new CSBag();
	}

}
