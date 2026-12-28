package tr.com.mkk.ksp.redemption;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;

@Component(name = MksComponent.Redemption)
public class IK56 {

	/**
	 * Servis adi: IK56_EMKT_PROCESS Amac: IK56_EMKT RP204 raporu sorgulama batchi. Spec: IK56 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=32736469
	 * 
	 * @return spOut
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.IK56_EMKT_PROCESS)
	public SP process(SP spIn) throws KSPException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int orderSum = 0;
		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(generateSQLString());
			pstmt.setString(1, new MKKDateTime(true).toDateString());
			result = pstmt.executeQuery();
			int index = 0;

			SP servisParametreSp = new SP();
			String hesapNo = "";
			while (result.next()) {
				orderSum++;
				servisParametreSp.put("ITFA_BILGI_LIST", index, "TARIH", result.getString("MESAJ_TARIHI"));
				servisParametreSp.put("ITFA_BILGI_LIST", index, "KIYMET_KODU", result.getString("KIYMET_KODU"));
				servisParametreSp.put("ITFA_BILGI_LIST", index, "BILDIRIM_TURU", result.getString("ISLEM_TURU"));
				servisParametreSp.put("ITFA_BILGI_LIST", index, "VADE_TARIHI", result.getString("VADE_TARIHI"));
				servisParametreSp.put("ITFA_BILGI_LIST", index, "KATILIMCI_KODU", result.getString("BANKA_KODU"));
				servisParametreSp.put("ITFA_BILGI_LIST", index, "SUBE_KODU", result.getString("SUBE_KODU"));
				hesapNo = result.getString("IBAN");
				if (!StringUtils.equals(RedemptionConstants.IK56_EMKT_HESAP_NO_BOS, hesapNo))
					servisParametreSp.put("ITFA_BILGI_LIST", index, "HESAP_NUMARASI", hesapNo);
				servisParametreSp.put("ITFA_BILGI_LIST", index, "MIKTAR", result.getString("TOPLAM_NOMINAL"));
				index++;
			}

			if (index > 0) {
				SP emktGidenSp = new SP();
				emktGidenSp.setServiceName(MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN);
				emktGidenSp.put("GONDEREN_KATILIMCI_KODU", KSPConstants.MKK_BANK_CODE);
				emktGidenSp.put("ALAN_KATILIMCI_KODU", KSPConstants.TCMB_BANK_CODE);
				emktGidenSp.put("ALAN_SUBE_KODU", "");
				emktGidenSp.put("GONDEREN_SUBE_KODU", "");
				emktGidenSp.put("ONCELIK", RedemptionConstants.IK56_PRIORITY);
				emktGidenSp.put("MESAJ_KODU", KSPConstants.MesajKodu_ItfaBilgisi);
				emktGidenSp.put("MESAJ_OID", spIn.getAsString("MESSAGE_OID"));
				emktGidenSp.put("SV_SOZLESME_NO", "");
				emktGidenSp.put("SERVIS_PARAMETRE", servisParametreSp);
				ServiceExecuter.execute(emktGidenSp);
			}

			RedemptionUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return new SP();
	}

	public static String generateSQLString() throws Exception {
		StringBuilder strSql = new StringBuilder();
		strSql.append("SELECT a.MESAJ_TARIHI MESAJ_TARIHI, /* IK56Batch - TCMB İtfa/Kupon CSV  */ ");
		strSql.append("a.KIYMET_KODU KIYMET_KODU, ");
		strSql.append("a.ISLEM_TURU ISLEM_TURU, ");
		strSql.append("a.VADE_TARIHI VADE_TARIHI, ");
		strSql.append("(CASE ");
		strSql.append("WHEN LENGTH (a.BANKA_KODU) < 4 ");
		strSql.append("THEN ");
		strSql.append("LPAD ('0', 4 - LENGTH (a.BANKA_KODU), '0') || a.BANKA_KODU ");
		strSql.append("ELSE ");
		strSql.append("a.BANKA_KODU ");
		strSql.append("END) ");
		strSql.append("BANKA_KODU, ");
		strSql.append("(CASE ");
		strSql.append("WHEN LENGTH (a.SUBE_KODU) < 5 ");
		strSql.append("THEN ");
		strSql.append("LPAD ('0', 5 - LENGTH (a.SUBE_KODU), '0') || a.SUBE_KODU ");
		strSql.append("ELSE ");
		strSql.append("a.SUBE_KODU ");
		strSql.append("END) ");
		strSql.append("SUBE_KODU, ");
		strSql.append("TRIM (replace(a.IBAN,' ','')) ");
		strSql.append("IBAN, ");
		strSql.append("a.TOPLAM_NOMINAL ");
		strSql.append("TOPLAM_NOMINAL ");
		strSql.append("FROM (SELECT ");
		strSql.append("TO_CHAR (OYK.MESAJ_TARIHI, 'DD/MM/YYYY') MESAJ_TARIHI, ");
		strSql.append("I.ISIN KIYMET_KODU, ");
		strSql.append("TCMB.ISLEM_TURU ISLEM_TURU, ");
		strSql.append("TO_CHAR (TCMB.VADE_TARIHI, 'DD/MM/YYYY') VADE_TARIHI, ");
		strSql.append("B.BANK_CODE BANKA_KODU, ");
		strSql.append("BB.BRANCH_CODE SUBE_KODU, ");
		strSql.append("(CASE ");
		strSql.append("WHEN TCMB.HESAP_NO = '0' ");
		strSql.append("THEN ");
		strSql.append("LPAD ('0', 16, '0') ");
		strSql.append("ELSE ");
		strSql.append("(SELECT IBAN ");
		strSql.append("FROM CORRBANK_ACCOUNTS ");
		strSql.append("WHERE     ACCOUNT_NO = TCMB.HESAP_NO ");
		strSql.append("AND RECORD_STATUS = 'A') ");
		strSql.append("END) ");
		strSql.append("IBAN, ");
		strSql.append("TO_CHAR (TCMB.TOPLAM_NOMINAL) TOPLAM_NOMINAL ");
		strSql.append("FROM DIBS_TCMB_BILGILERI TCMB, ");
		strSql.append("DIBS_ODEME_YAPILACAK_KIYMET OYK, ");
		strSql.append("ISINS_MICS IM, ");
		strSql.append("ISINS I, ");
		strSql.append("BANKS B, ");
		strSql.append("BANK_BRANCHES BB ");
		strSql.append("WHERE     TCMB.ODEME_YAP_KIYMET_OID = OYK.OBJID ");
		strSql.append("AND TCMB.ISIN_MIC_OID = IM.OBJID ");
		strSql.append("AND IM.ISIN_OID = I.OBJID ");
		strSql.append("AND TCMB.BANK_CODE_OID = B.OBJID ");
		strSql.append("AND TCMB.BANK_BRANCH_OID = BB.OBJID ");
		strSql.append("AND TCMB.RECORD_STATUS = 'A' ");
		strSql.append("AND OYK.RECORD_STATUS = 'A' ");
		strSql.append("AND IM.RECORD_STATUS = 'A' ");
		strSql.append("AND I.RECORD_STATUS = 'A' ");
		strSql.append("AND B.RECORD_STATUS = 'A' ");
		strSql.append("AND BB.RECORD_STATUS = 'A' ");
		strSql.append("AND OYK.TCMB_RAPOR_FLAG = 'T' ");
		strSql.append("AND OYK.MESAJ_TARIHI = TO_DATE (?,'YYYYMMDD') ");
		strSql.append("AND (   (    TCMB.ISLEM_TURU = 'I' ");
		strSql.append("AND OYK.ISIN_MIC_OID NOT IN ");
		strSql.append("(SELECT OYK1.ISIN_MIC_OID ");
		strSql.append("FROM DIBS_ODEME_YAPILACAK_KIYMET OYK1 ");
		strSql.append("WHERE     OYK1.RECORD_STATUS = 'A' ");
		strSql.append("AND OYK1.TCMB_RAPOR_FLAG = 'F' ");
		strSql.append("AND OYK1.ISLEM_TURU = 'I')) ");
		strSql.append("OR (    TCMB.ISLEM_TURU = 'K' ");
		strSql.append("AND OYK.ISIN_MIC_OID NOT IN ");
		strSql.append("(SELECT OYK1.ISIN_MIC_OID ");
		strSql.append("FROM DIBS_ODEME_YAPILACAK_KIYMET OYK1 ");
		strSql.append("WHERE     OYK1.RECORD_STATUS = 'A' ");
		strSql.append("AND OYK1.TCMB_RAPOR_FLAG = 'F' ");
		strSql.append(" AND OYK1.ISLEM_TURU = 'K')) ");
		strSql.append(" OR (    TCMB.ISLEM_TURU = 'A' ");
		strSql.append(" AND OYK.ISIN_MIC_OID NOT IN ");
		strSql.append(" (SELECT OYK1.ISIN_MIC_OID ");
		strSql.append(" FROM DIBS_ODEME_YAPILACAK_KIYMET OYK1 ");
		strSql.append(" WHERE     OYK1.RECORD_STATUS = 'A' ");
		strSql.append(" AND OYK1.TCMB_RAPOR_FLAG = 'F' ");
		strSql.append(" AND OYK1.ISLEM_TURU = 'A')) ");
		strSql.append(" )) A     ");
		return strSql.toString();
	}
}