
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP119 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		/* OP_TYPE in( 'TH120', 'TH27') olan kayitlar raporlanmayacaktir */
		final String unreportedOpTypes = "'" + AccountConstants.ACC_LOG_OP_TH120 + "','" + AccountConstants.ACC_LOG_OP_TH27 + "'";

		SP spOut = new SP();
		String sqlHint = "RP119SQLHint";
		String sqlHintReplaced = "";

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrAccNo = bagIn.get("MBR_ACC_NO").toString();
		String updateDate1 = bagIn.get("DATE_FROM").toString();
		String updateDate2 = bagIn.get("DATE_TO").toString();

		if ("".equals(updateDate2))
			updateDate2 = new MKKDateTime(true).toDateString();

		StringBuilder strSql = new StringBuilder();
		strSql.append("SELECT /* RP119 - Hesap Bilgileri Değişiklik Raporu */  ");
		strSql.append(" QIN.ACIKLAMA, ");
		strSql.append(" QIN.UYE, ");
		strSql.append(" QIN.UYE_HESAP_NO, ");
		strSql.append(" QIN.ESKI_HESAP_NO, ");
		strSql.append(" QIN.YENI_HESAP_NO, ");
		strSql.append(" QIN.ESKI_HESAP_YASAKLILIK_DURUMU, ");
		strSql.append(" QIN.YENI_HESAP_YASAKLILIK_DURUMU, ");
		strSql.append(" QIN.ESKI_HESAP_ISLEM_DURUMU, ");
		strSql.append(" QIN.YENI_HESAP_ISLEM_DURUMU, ");
		strSql.append(" QIN.ESKI_HESAP_SINIFI, ");
		strSql.append(" QIN.YENI_HESAP_SINIFI, ");
		strSql.append(" QIN.ESKI_HESAP_ACMA_NEDENI, ");
		strSql.append(" QIN.YENI_HESAP_ACMA_NEDENI, ");
		strSql.append(" QIN.ESKI_SICIL_NO, ");
		strSql.append(" QIN.YENI_SICIL_NO, ");
		strSql.append(" QIN.ESKI_SAKLAMACI_UYE, ");
		strSql.append(" QIN.YENI_SAKLAMACI_UYE, ");
		strSql.append(" QIN.ESKI_TAKAS_UYE_KODU, ");
		strSql.append(" QIN.YENI_TAKAS_UYE_KODU, ");
		strSql.append(" QIN.ESKI_HESAP_TURU, ");
		strSql.append(" QIN.YENI_HESAP_TURU, ");
		strSql.append(" QIN.ESKI_ORT_TURU, ");
		strSql.append(" QIN.YENI_ORT_TURU, ");
		strSql.append(" QIN.ESKI_ORAN, ");
		strSql.append(" QIN.YENI_ORAN, ");
		strSql.append(" QIN.ESKI_HESAP_SIFRESI, ");
		strSql.append(" QIN.YENI_HESAP_SIFRESI, ");
		strSql.append(" QIN.ESKI_IBAN, ");
		strSql.append(" QIN.YENI_IBAN, ");
		strSql.append(" QIN.ESKI_VOB ESKI_TUREV, ");
		strSql.append(" QIN.YENI_VOB YENI_TUREV, ");
		strSql.append(" QIN.ESKI_NCM, ");
		strSql.append(" QIN.YENI_NCM, ");
		strSql.append(" QIN.ESKI_YATIRIMCI_BLOKAJI, ");
		strSql.append(" QIN.YENI_YATIRIMCI_BLOKAJI, ");
		strSql.append(" QIN.AD_SOYAD_UNVAN, ");
		strSql.append(" decode (qin.op_type,'TH10',TO_CHAR(QIN.HESAP_ACIM_TARIHI,'DD/MM/YYYY') ||' '||TO_CHAR(QIN.HESAP_ACIM_TARIHI,'hh24:mi:ss') ,");
		strSql.append(" 'TH10CSV',TO_CHAR(QIN.HESAP_ACIM_TARIHI,'DD/MM/YYYY') ||' '||TO_CHAR(QIN.HESAP_ACIM_TARIHI,'hh24:mi:ss') , ");
		strSql.append(" TO_CHAR(QIN.ISLEM_TARIHI,'DD/MM/YYYY')||' '|| QIN.ISLEM_ZAMANI ) ISLEM_TARIHI , ");
		strSql.append(" QIN.KULLANICI ");
		strSql.append(" FROM ( ");
		strSql.append(" (SELECT /* RP119 - Hesap Bilgileri Değişiklik Raporu */ ");
		strSql.append(sqlHint);
		strSql.append(" OP.OP_DESC ACIKLAMA, ");
		strSql.append(" M.MBR_ID UYE, ");
		strSql.append(" AIM.MBR_ACC_NO UYE_HESAP_NO, ");
		strSql.append(" AU.OLD_MBR_ACC_NO ESKI_HESAP_NO, ");
		strSql.append(" AU.NEW_MBR_ACC_NO YENI_HESAP_NO, ");
		strSql.append(
				" DECODE(AU.OLD_ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','S','SPK İşlem Yasağı','K','Kimliksiz','Y','İşlem Yasaklı') ESKI_HESAP_YASAKLILIK_DURUMU, ");
		strSql.append(
				" DECODE(AU.NEW_ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','S','SPK İşlem Yasağı','K','Kimliksiz','Y','İşlem Yasaklı') YENI_HESAP_YASAKLILIK_DURUMU, ");
		strSql.append(
				" DECODE(AU.OLD_ACC_OP_STAT,'A','Normal İşlem Yapabilir','P','Kapalı','S','Üyede Geçici İşlem Yapamaz') ESKI_HESAP_ISLEM_DURUMU, ");
		strSql.append(
				" DECODE(AU.NEW_ACC_OP_STAT,'A','Normal İşlem Yapabilir','P','Kapalı','S','Üyede Geçici İşlem Yapamaz') YENI_HESAP_ISLEM_DURUMU, ");
		strSql.append(" OLD_AC.ACC_CLASS_DESC ESKI_HESAP_SINIFI, ");
		strSql.append(" NEW_AC.ACC_CLASS_DESC YENI_HESAP_SINIFI, ");
		strSql.append(" OLD_RC.REASON_DESC ESKI_HESAP_ACMA_NEDENI, ");
		strSql.append(" NEW_RC.REASON_DESC YENI_HESAP_ACMA_NEDENI, ");
		strSql.append(" OLD_INV.REGISTRY_NO ESKI_SICIL_NO, ");
		strSql.append(" NEW_INV.REGISTRY_NO YENI_SICIL_NO, ");
		strSql.append(" OLD_CMBR.MBR_ID ESKI_SAKLAMACI_UYE, ");
		strSql.append(" NEW_CMBR.MBR_ID YENI_SAKLAMACI_UYE, ");
		strSql.append(" AU.OLD_CH_MBR_CODE ESKI_TAKAS_UYE_KODU, ");
		strSql.append(" AU.NEW_CH_MBR_CODE YENI_TAKAS_UYE_KODU, ");
		strSql.append(" DECODE(AU.OLD_JOINT_ACC,'I','Tekil','J','Müşterek') ESKI_HESAP_TURU, ");
		strSql.append(" DECODE(AU.NEW_JOINT_ACC,'I','Tekil','J','Müşterek') YENI_HESAP_TURU, ");
		strSql.append(" DECODE(AU.OLD_ACC_PARTNERSHIP_TYPE ,'T','Müteselsil','O','Oransal') ESKI_ORT_TURU, ");
		strSql.append(" DECODE(AU.NEW_ACC_PARTNERSHIP_TYPE ,'T','Müteselsil','O','Oransal') YENI_ORT_TURU, ");
		strSql.append(" AU.OLD_PARTNER_PCT ESKI_ORAN, ");
		strSql.append(" AU.NEW_PARTNER_PCT YENI_ORAN, ");
		strSql.append(" AU.OLD_ALO_MKK_PASSWORD ESKI_HESAP_SIFRESI, ");
		strSql.append(" AU.NEW_ALO_MKK_PASSWORD YENI_HESAP_SIFRESI, ");
		strSql.append(" AU.OLD_IBAN ESKI_IBAN, ");
		strSql.append(" AU.NEW_IBAN YENI_IBAN, ");
		strSql.append(" AU.OLD_VOB ESKI_VOB, ");
		strSql.append(" AU.NEW_VOB YENI_VOB, ");
		strSql.append(" NEW_NC.NCM_CODE YENI_NCM, ");
		strSql.append(" OLD_NC.NCM_CODE ESKI_NCM, ");
		strSql.append(" AU.OLD_PORTFOLIO_BLK_PERM ESKI_YATIRIMCI_BLOKAJI, ");
		strSql.append(" AU.NEW_PORTFOLIO_BLK_PERM YENI_YATIRIMCI_BLOKAJI, ");
		strSql.append(" AIM.TITLE AD_SOYAD_UNVAN, ");
		strSql.append(" AU.UPDATE_DATE ISLEM_TARIHI, ");
		strSql.append(" AU.UPDATE_TIME ISLEM_ZAMANI, ");
		strSql.append(" AIM.OPENING_TIME HESAP_ACIM_TARIHI, ");
		strSql.append(" OP.OP_TYPE OP_TYPE, ");
		strSql.append(" MBU.MBR_USERCODE KULLANICI ");
		strSql.append(" FROM ");
		strSql.append(" ACCOUNTS_UPDATES AU, ");
		strSql.append(" NCM_CODES NEW_NC, ");
		strSql.append(" NCM_CODES OLD_NC, ");
		strSql.append(" ACCS_IN_MBRS AIM, ");
		strSql.append(" MEMBERS M, ");
		strSql.append(" ACCOUNT_LOG_OPS OP, ");
		strSql.append(" ACCOUNT_CLASSES OLD_AC, ");
		strSql.append(" ACCOUNT_CLASSES NEW_AC, ");
		strSql.append(" REASON_CODES OLD_RC, ");
		strSql.append(" REASON_CODES NEW_RC, ");
		strSql.append(" INVESTORS OLD_INV, ");
		strSql.append(" INVESTORS NEW_INV, ");
		strSql.append(" MBR_USERS MBU, ");
		strSql.append(" MEMBERS OLD_CMBR, ");
		strSql.append(" MEMBERS NEW_CMBR ");
		strSql.append(" WHERE ");
		strSql.append(" AU.ACC_IN_MBR_ID_OID = AIM.OBJID ");
		strSql.append(" AND AIM.MBR_ID_OID = M.OBJID ");
		strSql.append(" AND OP.OBJID(+) = AU.ACC_LOG_OP_OID ");
		strSql.append(" AND OLD_AC.OBJID(+) = AU.OLD_ACC_CLASS_OID ");
		strSql.append(" AND NEW_AC.OBJID(+) = AU.NEW_ACC_CLASS_OID ");
		strSql.append(" AND OLD_RC.OBJID(+) = AU.OLD_REASON_CODE_OID ");
		strSql.append(" AND NEW_RC.OBJID(+) = AU.NEW_REASON_CODE_OID ");
		strSql.append(" AND OLD_INV.OBJID(+) = AU.OLD_REGISTRY_NO_OID ");
		strSql.append(" AND NEW_INV.OBJID(+) = AU.NEW_REGISTRY_NO_OID ");
		strSql.append(" AND OLD_NC.OBJID(+) = AU.OLD_NCM_CODE_OID ");
		strSql.append(" AND NEW_NC.OBJID(+) = AU.NEW_NCM_CODE_OID ");
		strSql.append(" AND MBU.OBJID (+) = AU.MBR_USERCODE_OID ");
		strSql.append(" AND OLD_CMBR.OBJID(+) = AU.OLD_CUST_MBR_ID_OID ");
		strSql.append(" AND NEW_CMBR.OBJID(+) = AU.NEW_CUST_MBR_ID_OID ");
		strSql.append("AND OP.OP_TYPE NOT IN (" + unreportedOpTypes + ") ");
		strSql.append(" AND AU.RECORD_STATUS = 'A' ");
		strSql.append(" AND NEW_NC.RECORD_STATUS(+) = 'A' ");
		strSql.append(" AND OLD_NC.RECORD_STATUS(+) = 'A' ");

		if (!"".equals(mbrId)) {
			strSql.append(" AND M.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		if (!mbrAccNo.equals("")) {
			strSql.append(" AND AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo);
		}

		if (!updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND AU.UPDATE_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}
		else if (!updateDate1.equals("") && updateDate2.equals("")) {
			strSql.append("AND AU.UPDATE_DATE > TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
		}
		else if (updateDate1.equals("") && !updateDate2.equals("")) {
			strSql.append("AND AU.UPDATE_DATE <= TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
		}

		String opType = bagIn.get("OP_TYPE").toString();
		if (!"".equals(opType)) {
			strSql.append("AND OP.OP_TYPE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType);
		}

		strSql.append(" ) ");

		if (!mbrAccNo.equals("")) {
			strSql.append("UNION   ( SELECT /* RP119 - Hesap Bilgileri Değişiklik Raporu */ ");
			strSql.append(sqlHint);
			strSql.append(" OP.OP_DESC ACIKLAMA, ");
			strSql.append(" M.MBR_ID UYE, ");
			strSql.append(" AIM.MBR_ACC_NO UYE_HESAP_NO, ");
			strSql.append(" AU.OLD_MBR_ACC_NO ESKI_HESAP_NO, ");
			strSql.append(" AU.NEW_MBR_ACC_NO YENI_HESAP_NO, ");
			strSql.append(
					" DECODE(AU.OLD_ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','S','SPK İşlem Yasağı','K','Kimliksiz','Y','İşlem Yasaklı') ESKI_HESAP_YASAKLILIK_DURUMU, ");
			strSql.append(
					" DECODE(AU.NEW_ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','S','SPK İşlem Yasağı','K','Kimliksiz','Y','İşlem Yasaklı') YENI_HESAP_YASAKLILIK_DURUMU, ");
			strSql.append(
					" DECODE(AU.OLD_ACC_OP_STAT,'A','Normal İşlem Yapabilir','P','Kapalı','S','Üyede Geçici İşlem Yapamaz') ESKI_HESAP_ISLEM_DURUMU, ");
			strSql.append(
					" DECODE(AU.NEW_ACC_OP_STAT,'A','Normal İşlem Yapabilir','P','Kapalı','S','Üyede Geçici İşlem Yapamaz') YENI_HESAP_ISLEM_DURUMU, ");
			strSql.append(" OLD_AC.ACC_CLASS_DESC ESKI_HESAP_SINIFI, ");
			strSql.append(" NEW_AC.ACC_CLASS_DESC YENI_HESAP_SINIFI, ");
			strSql.append(" OLD_RC.REASON_DESC ESKI_HESAP_ACMA_NEDENI, ");
			strSql.append(" NEW_RC.REASON_DESC YENI_HESAP_ACMA_NEDENI, ");
			strSql.append(" OLD_INV.REGISTRY_NO ESKI_SICIL_NO, ");
			strSql.append(" NEW_INV.REGISTRY_NO YENI_SICIL_NO, ");
			strSql.append(" OLD_CMBR.MBR_ID ESKI_SAKLAMACI_UYE, ");
			strSql.append(" NEW_CMBR.MBR_ID YENI_SAKLAMACI_UYE, ");
			strSql.append(" AU.OLD_CH_MBR_CODE ESKI_TAKAS_UYE_KODU, ");
			strSql.append(" AU.NEW_CH_MBR_CODE YENI_TAKAS_UYE_KODU, ");
			strSql.append(" DECODE(AU.OLD_JOINT_ACC,'I','Tekil','J','Müşterek') ESKI_HESAP_TURU, ");
			strSql.append(" DECODE(AU.NEW_JOINT_ACC,'I','Tekil','J','Müşterek') YENI_HESAP_TURU, ");
			strSql.append(" DECODE(AU.OLD_ACC_PARTNERSHIP_TYPE ,'T','Müteselsil','O','Oransal') ESKI_ORT_TURU, ");
			strSql.append(" DECODE(AU.NEW_ACC_PARTNERSHIP_TYPE ,'T','Müteselsil','O','Oransal') YENI_ORT_TURU, ");
			strSql.append(" AU.OLD_PARTNER_PCT ESKI_ORAN, ");
			strSql.append(" AU.NEW_PARTNER_PCT YENI_ORAN, ");
			strSql.append(" AU.OLD_ALO_MKK_PASSWORD ESKI_HESAP_SIFRESI, ");
			strSql.append(" AU.NEW_ALO_MKK_PASSWORD YENI_HESAP_SIFRESI, ");
			strSql.append(" AU.OLD_IBAN ESKI_IBAN, ");
			strSql.append(" AU.NEW_IBAN YENI_IBAN, ");
			strSql.append(" AU.OLD_VOB ESKI_VOB, ");
			strSql.append(" AU.NEW_VOB YENI_VOB, ");
			strSql.append(" NEW_NC.NCM_CODE YENI_NCM, ");
			strSql.append(" OLD_NC.NCM_CODE ESKI_NCM, ");
			strSql.append(" AU.OLD_PORTFOLIO_BLK_PERM ESKI_YATIRIMCI_BLOKAJI, ");
			strSql.append(" AU.NEW_PORTFOLIO_BLK_PERM YENI_YATIRIMCI_BLOKAJI, ");
			strSql.append(" AIM.TITLE AD_SOYAD_UNVAN, ");
			strSql.append(" AU.UPDATE_DATE ISLEM_TARIHI, ");
			strSql.append(" AU.UPDATE_TIME ISLEM_ZAMANI, ");
			strSql.append(" AIM.OPENING_TIME HESAP_ACIM_TARIHI, ");
			strSql.append(" OP.OP_TYPE OP_TYPE, ");
			strSql.append(" MBU.MBR_USERCODE KULLANICI ");
			strSql.append(" FROM ");
			strSql.append(" ACCOUNTS_UPDATES AU, ");
			strSql.append(" NCM_CODES NEW_NC, ");
			strSql.append(" NCM_CODES OLD_NC, ");
			strSql.append(" ACCS_IN_MBRS AIM, ");
			strSql.append(" MEMBERS M, ");
			strSql.append(" ACCOUNT_LOG_OPS OP, ");
			strSql.append(" ACCOUNT_CLASSES OLD_AC, ");
			strSql.append(" ACCOUNT_CLASSES NEW_AC, ");
			strSql.append(" REASON_CODES OLD_RC, ");
			strSql.append(" REASON_CODES NEW_RC, ");
			strSql.append(" INVESTORS OLD_INV, ");
			strSql.append(" INVESTORS NEW_INV, ");
			strSql.append(" MBR_USERS MBU, ");
			strSql.append(" MEMBERS OLD_CMBR, ");
			strSql.append(" MEMBERS NEW_CMBR ");
			strSql.append(" WHERE ");
			strSql.append(" AU.ACC_IN_MBR_ID_OID = AIM.OBJID ");
			strSql.append(" AND AIM.MBR_ID_OID = M.OBJID ");
			strSql.append(" AND OP.OBJID(+) = AU.ACC_LOG_OP_OID ");
			strSql.append(" AND OLD_AC.OBJID(+) = AU.OLD_ACC_CLASS_OID ");
			strSql.append(" AND NEW_AC.OBJID(+) = AU.NEW_ACC_CLASS_OID ");
			strSql.append(" AND OLD_RC.OBJID(+) = AU.OLD_REASON_CODE_OID ");
			strSql.append(" AND NEW_RC.OBJID(+) = AU.NEW_REASON_CODE_OID ");
			strSql.append(" AND OLD_INV.OBJID(+) = AU.OLD_REGISTRY_NO_OID ");
			strSql.append(" AND NEW_INV.OBJID(+) = AU.NEW_REGISTRY_NO_OID ");
			strSql.append(" AND OLD_NC.OBJID(+) = AU.OLD_NCM_CODE_OID ");
			strSql.append(" AND NEW_NC.OBJID(+) = AU.NEW_NCM_CODE_OID ");
			strSql.append(" AND MBU.OBJID (+) = AU.MBR_USERCODE_OID ");
			strSql.append(" AND OLD_CMBR.OBJID(+) = AU.OLD_CUST_MBR_ID_OID ");
			strSql.append(" AND NEW_CMBR.OBJID(+) = AU.NEW_CUST_MBR_ID_OID ");
			strSql.append("AND OP.OP_TYPE NOT IN (" + unreportedOpTypes + ") ");
			strSql.append(" AND AU.RECORD_STATUS = 'A' ");
			strSql.append(" AND NEW_NC.RECORD_STATUS(+) = 'A' ");
			strSql.append(" AND OLD_NC.RECORD_STATUS(+) = 'A' ");

			if (!"".equals(mbrId)) {
				strSql.append(" AND M.MBR_ID = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
			}

			strSql.append(" AND (AU.OLD_MBR_ACC_NO = ? OR AU.NEW_MBR_ACC_NO = ? ) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrAccNo);

			if (!updateDate1.equals("") && !updateDate2.equals("")) {
				strSql.append("AND AU.UPDATE_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
			}
			else if (!updateDate1.equals("") && updateDate2.equals("")) {
				strSql.append("AND AU.UPDATE_DATE > TO_DATE ( ?, 'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate1);
			}
			else if (updateDate1.equals("") && !updateDate2.equals("")) {
				strSql.append("AND AU.UPDATE_DATE <= TO_DATE ( ?, 'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", updateDate2);
			}

			if (!"".equals(opType)) {
				strSql.append("AND OP.OP_TYPE = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opType);
			}

			strSql.append(" ) ");
		}

		strSql.append(") QIN  ORDER BY QIN.ISLEM_TARIHI desc ,QIN.ISLEM_ZAMANI desc,  uye, uye_hesap_no ");
		if ("".equals(mbrId)) {
			if (!updateDate1.equals("") && !updateDate2.equals("") && MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addDays((new MKKDateTime(updateDate2)), -365), new MKKDateTime(updateDate1)))
				sqlHintReplaced = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP119_MBR_NOT_SELECTED_AND_DATE_UNDER_ONE_HINT", "").getKeyValue();
			else {
				sqlHintReplaced = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP119_MBR_NOT_SELECTED_AND_DATE_GREAT_ONE_HINT", "").getKeyValue();
			}

		}
		else if (!mbrAccNo.equals(""))
			sqlHintReplaced = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP119_ACC_HINT", "").getKeyValue();
		else
			sqlHintReplaced = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP119_NO_ACC_HINT", "").getKeyValue();
		String sql = strSql.toString().replaceAll(sqlHint, sqlHintReplaced);

		spOut.put("SQL_STR", sql);
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MKK_RP119_GETACCLOGOPSASCOMBO_000
	 * </ul>
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RP119_GETACCLOGOPSASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RP119_GETACCLOGOPSASCOMBO_000)
 public static CSBag getAccLogOps(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<AccountLogOperation> query = session.createQuery("select op from AccountLogOperation as op " +
					"where op.parentOperation is null " +
					"order by op.opType ");

			int index = 0;
			List<AccountLogOperation> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				AccountLogOperation logOp = list.get(i);
				outBag.put("ACCLOGOPS", index, 0, logOp.getOpType());
				outBag.put("ACCLOGOPS", index, 1, logOp.getDescription());
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}

}
