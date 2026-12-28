package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author hsenturk
 */

public class RP026 extends AbstractReport {

	/*
	 * Asagidaki constant degerler ekrandan secilen yetki turu combosuyla ayni duzende siralanmistir. Yetki turlerinin sirasinin degistirilmesi durumunda asagidaki siralamanin da degistirilmesi
	 * gerekir...
	 */
	final static int TUM_YETKILER = 0;
	String[] authorities = new String[] { "", "MBR.BEARER_ACC_OPENING_AUTH", "MBR.YABANCI_SAKLAMA_HIZMETI", "MBR.PORT_MNG_CUST_CUSTD_AUTH",
			"MMD.YATIRIM_DANISMANLIGI_YETKISI", "MBR.ACC_REP", "MMD.CUSTD_AUTH", "MMD.TRADE_AUTH", "MMD.OTC_TRADE_AUTH",
			"MMD.PUBLIC_OFFERING_AUTH", "MMD.MARGIN_TRADING_PERM", "MMD.PORTFOLIO_MNG_AUTH", "MMD.REPO_RVREPO_AUTH",
			"MMD.FUTURE_OPT_VOBAS_AUTH", "MMD.FUTURE_OPT_IAB_AUTH", "MMD.LEVERAGED_TRADE_AUTH" };

	public SP generateSQLString(CSBag bagIn) throws CSException {

		// MKK tum uyeleri sorgulayabilir, digerleri sadece kendi uyelerini
		checkReportMember(bagIn.get("MBR_ID").toString());

		StringBuilder sqlStrBuffer = new StringBuilder("");
		SP spOut = new SP();
		int index = 0;

		sqlStrBuffer.append(" SELECT /* RP026 - Uye Yetki Bilgileri Raporu */ ");
		sqlStrBuffer.append(" MBR.MBR_ID UYEKODU, ");
		sqlStrBuffer.append(" MBR.TITLE  UYEUNVAN, ");
		sqlStrBuffer.append(" MC.MBR_CLASS_DESC UYE_TURU, ");
		sqlStrBuffer.append(" MT.MBR_TYPE_DESC UYETIPI, ");
		sqlStrBuffer.append(" DECODE(MBR.YABANCI_SAKLAMA_HIZMETI,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') YABANCI_SAKLAMA_HIZMETI, ");
		sqlStrBuffer.append(" DECODE(MMD.YATIRIM_DANISMANLIGI_YETKISI,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') YATIRIM_DANISMANLIGI_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MMD.BAN_STAT,'Y','BORSA İŞLEM YASAĞI','N','NORMAL-YASAKSIZ') YETKIYASAKDURUMU, ");
		sqlStrBuffer.append(" DECODE(MMD.TRADE_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') ALIM_SATIM_ARACILIK_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MMD.OTC_TRADE_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') BORSA_DISI_ALIM_SATIM,                      ");
		sqlStrBuffer.append(" DECODE(MMD.PUBLIC_OFFERING_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') HALKA_ARZ_ARACILIK_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MMD.MARGIN_TRADING_PERM,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') KREDILI_ISLEMLER_IZIN_BELGESI, ");
		sqlStrBuffer.append(" DECODE(MMD.PORTFOLIO_MNG_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') PORTFOY_YONETICILIGI_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MMD.REPO_RVREPO_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') REPO_TERS_REPO_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MMD.FUTURE_OPT_VOBAS_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') TUREV_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MMD.FUTURE_OPT_IAB_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') TUREV_IAB_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MMD.LEVERAGED_TRADE_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') KALDIRACLI_ALIM_SATIM_YETKISI, ");
		sqlStrBuffer.append(" DECODE(MBR.PORT_MNG_CUST_CUSTD_AUTH,'Y','VAR','N','YOK','X','GEÇİCİ İPTAL') PORT_YON_MUS_SAK_YETKISI, ");
		sqlStrBuffer.append(" MS.MBR_STATUS_DESC UYE_STATUSU, ");
		sqlStrBuffer.append(
				" replace(replace(replace(replace(replace(replace(replace(custd_class,1,'Yabancı Saklama'),2,'Portföy Saklama'),3,'Genel Saklama'),4,'Diğer'),5,'Test'),6,'Sınırlı Saklama'),7,'Elüs Saklama') SAKLAMA_TURU ");
		sqlStrBuffer.append(" FROM ");
		sqlStrBuffer.append(" MEMBERS MBR, ");
		sqlStrBuffer.append(" MEMBER_CLASSES MC, ");
		sqlStrBuffer.append(" MEMBER_TYPES MT, ");
		sqlStrBuffer.append(" MICS MIC, ");
		sqlStrBuffer.append(" MBR_MIC_DEFS MMD, ");
		sqlStrBuffer.append(" MEMBER_STATUSES MS ");
		sqlStrBuffer.append(" WHERE ");
		sqlStrBuffer.append(" MBR.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND MS.OBJID (+)= MBR.MBR_STATUS_CODE_OID ");
		sqlStrBuffer.append(" AND MC.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND MT.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND MIC.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND MS.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND (MMD.RECORD_STATUS='A' OR MMD.OBJID IS NULL) ");
		sqlStrBuffer.append(" AND MBR.MBR_CLASS_CODE_OID=MC.OBJID ");
		sqlStrBuffer.append(" AND MBR.MBR_TYPE_CODE_OID=MT.OBJID ");
		sqlStrBuffer.append(" AND MBR.OBJID=MMD.MBR_ID_OID(+) ");
		sqlStrBuffer.append(" AND MMD.MIC_OID=MIC.OBJID ");

		if (!bagIn.get("MIC").toString().equals("")) {
			sqlStrBuffer.append(" AND MIC.MIC = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MIC").toString());
		}

		if (bagIn.get("MBR_ID").toString().equals("")) {
			sqlStrBuffer.append(" AND MBR.MBR_ID LIKE '%' ");
		}
		else {
			sqlStrBuffer.append(" AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}

		if (bagIn.get("MBR_CLASS_CODE").toString().equals("")) {
			sqlStrBuffer.append(" AND MC.MBR_CLASS_CODE LIKE '%' ");
		}
		else {
			sqlStrBuffer.append("AND MC.MBR_CLASS_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_CLASS_CODE").toString() + '%');
		}

		if (bagIn.get("MBR_TYPE_CODE").toString().equals("")) {
			sqlStrBuffer.append(" AND MT.MBR_TYPE_CODE LIKE '%' ");
		}
		else {
			sqlStrBuffer.append(" AND MT.MBR_TYPE_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_TYPE_CODE").toString() + '%');
		}

		if (bagIn.get("BAN_STAT").toString().equals("")) {
			sqlStrBuffer.append(" AND MMD.BAN_STAT LIKE '%'");
		}
		else {
			sqlStrBuffer.append(" AND (MMD.BAN_STAT LIKE ? OR MMD.OBJID IS NULL) ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("BAN_STAT").toString() + '%');
		}

		if (!"".equals(bagIn.get("MBR_STATUS").toString())) {
			sqlStrBuffer.append(" AND  MS.MBR_STATUS_CODE= ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_STATUS").toString());
		}
		else {
			sqlStrBuffer.append(" AND  MS.MBR_STATUS_CODE like '%' ");
		}

		if (!bagIn.get("SAKLAMA_TURU").toString().equals("")) {
			sqlStrBuffer.append(" AND MBR.CUSTD_CLASS = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("SAKLAMA_TURU").toString());
		}

		String selectedAuth = bagIn.existsBagKey("AUTH_TYPE") ? bagIn.get("AUTH_TYPE").toString() : "";

		if (!("".equals(selectedAuth) || Integer.toString(TUM_YETKILER).equalsIgnoreCase(selectedAuth))) {
			int selectedAuthority = bagIn.get("AUTH_TYPE").toInteger();
			sqlStrBuffer.append(" AND " + authorities[selectedAuthority] + "='Y'");
		}

		sqlStrBuffer.append(" ORDER BY MBR.MBR_ID ASC");
		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;
	}

}
