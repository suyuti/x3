
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.GeneralParamModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class RP021 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		final int RADIO_ESLESMIS = 0;
		final int RADIO_ESLESMEMIS = 1;
		final int RADIO_HEPSI = 2;

		final String KIMLIKLI = "L";
		final String KIMLIKSIZ = "S";
		final String FALSE_CONDITION = "AND 1 = 0 ";

		// Sorgu ekran icin yapiliyorsa bosuna tum kayitlari getirmesin
		// Zip icin isteniyorsa tuım kayitlari getirmeli.
		SP spOut = new SP();

		// eslesmis = sqlSicilli + sqlHamiline
		String sqlSicilli = "";
		String sqlHamiline = "";
		String sqlEslesmemisKimlikli = "";
		String sqlEslesmemisKimliksiz = "";
		String sqlWhereSicilli = "";
		String sqlWhereHamiline = "";
		String sqlWhereEslesmemisKimlikli = "";
		String sqlWhereEslesmemisKimliksiz = "";

		SP spSicilliParams = new SP();
		SP spHamilineParams = new SP();
		SP spEslesmemisKimlikliParams = new SP();
		SP spEslesmemisKimliksizParams = new SP();

		int eslesmeTercih = Integer.parseInt(bagIn.get("SICILLI").toString());
		// Kimlikli veya Kimliksiz seçimi sadece Eşeleşmemişler için gelecektir
		String kimlikTercih = bagIn.existsBagKey("KIMLIK_DURUMU") ? bagIn.get("KIMLIK_DURUMU").toString() : "";

		String sqlHintHamiline = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_RP021_ESLESMIS_HAMILINE_HINT", "").getKeyValue();

		// Uye
		String mbrId = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "";
		
		//Turev
		List<Map.Entry<String, List<String>>> vOBMapList = new ArrayList<>(AccountUtil.getVOBListFromGeneralParam().entrySet());
		
		 StringBuilder sql = new StringBuilder("DECODE(" + "ACCS.VOB");

		    for (Map.Entry<String, List<String>> entry :vOBMapList) {
		        String key = entry.getKey();
		            sql.append(", '").append(key).append("' ,'").append(String.join("-", entry.getValue())).append("'");
		    }
		    sql.append(") TUREV,");
		    
		String vOBSQL = sql.toString();
		
		
		
		// Sicilli sql olusturuluyor.
		sqlSicilli = "--RP021 Hesap Raporu - eslesmis, sicilli \n";
		sqlSicilli += "SELECT ";
		sqlSicilli += " MC.MBR_CLASS_CODE UYE_TURU, ";
		sqlSicilli += "MBRS.TITLE UYE_UNVANI, MBRS.MBR_ID UYE,  ";
		sqlSicilli += "AIM.MBR_ACC_NO HESAP_NO, ";
		sqlSicilli += "AIM.IBAN IBAN, ";
		sqlSicilli += "INV.REGISTRY_NO YATIRIMCI_SICIL_NO, ";
		sqlSicilli += "INV.FIRST_NAME ADI, ";
		sqlSicilli += "INV.LAST_NAME SOYADI, ";
		sqlSicilli += "INV.TITLE UNVANI, ";
		sqlSicilli += "TO_CHAR(ACCS.OPENING_DATE,'DD/MM/YYYY') ACILIS_TARIHI, ";
		sqlSicilli += "RC.REASON_DESC ACILIS_NEDENI, ";
		sqlSicilli += "ACCSCLSS.ACC_CLASS_DESC HESAP_SINIFI, ";
		sqlSicilli += "DECODE( ACCS.JOINT_ACC,'I','Tekil','J','Müşterek' ) HESAP_TURU, ";
		sqlSicilli += "DECODE( ACCS.ACC_PARTNERSHIP_TYPE,'O','Oransal','T','Müteselsil') ORTAKLIK_TIPI, ";
		sqlSicilli += "AI.PARTNER_PCT ORAN, ";
		sqlSicilli += vOBSQL;
		sqlSicilli += "ACCS.ACC_OP_STAT ISLEM_DURUMU, ";
		sqlSicilli += "DECODE( ACCS.ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','Y','İşlem Yasaklı') YASAKLILIK_DURUMU, ";
		sqlSicilli += "NC.NCM_CODE NCM ";
		sqlSicilli += "FROM ";
		sqlSicilli += "MEMBERS MBRS, ";
		sqlSicilli += "ACCOUNTS ACCS, ";
		sqlSicilli += "ACCOUNT_CLASSES ACCSCLSS, ";
		sqlSicilli += "ACCS_IN_MBRS AIM, ";
		sqlSicilli += "INVESTORS INV, ";
		sqlSicilli += "MEMBER_CLASSES MC, ";
		sqlSicilli += "MEMBER_TYPES MT, ";
		sqlSicilli += "REASON_CODES RC, ";
		sqlSicilli += "NCM_CODES NC, ";
		sqlSicilli += "ACCOUNT_IDENTITIES AI ";
		sqlSicilli += "WHERE ";
		sqlSicilli += "MBRS.RECORD_STATUS='A' ";
		sqlSicilli += "AND ACCS.RECORD_STATUS='A' ";
		sqlSicilli += "AND ACCSCLSS.RECORD_STATUS='A' ";
		sqlSicilli += "AND AIM.RECORD_STATUS='A' ";
		sqlSicilli += "AND INV.RECORD_STATUS='A' ";
		sqlSicilli += "AND MC.RECORD_STATUS='A' ";
		sqlSicilli += "AND MT.RECORD_STATUS='A' ";
		sqlSicilli += "AND AI.RECORD_STATUS='A' ";
		sqlSicilli += "AND RC.RECORD_STATUS = 'A' ";
		sqlSicilli += "AND NC.RECORD_STATUS(+) = 'A' ";
		sqlSicilli += "AND ACCS.REASON_CODE_OID = RC.OBJID ";
		sqlSicilli += "AND AIM.MBR_ID_OID=MBRS.OBJID ";
		sqlSicilli += "AND AIM.CSD_ACC_ID_OID=ACCS.OBJID ";
		sqlSicilli += "AND AIM.CSD_ACC_ID_OID=AI.CSD_ACC_ID_OID ";
		sqlSicilli += "AND AI.REGISTRY_NO_OID=INV.OBJID ";
		sqlSicilli += "AND ACCS.ACC_CLASS_OID=ACCSCLSS.OBJID ";
		sqlSicilli += "AND MBRS.MBR_CLASS_CODE_OID=MC.OBJID ";
		sqlSicilli += "AND MBRS.MBR_TYPE_CODE_OID=MT.OBJID ";
		sqlSicilli += "AND accs.dormant_stat IN ('ES','EH') ";
		sqlSicilli += "AND ACCS.ACC_TYPE = '" + KSPConstants.HESAP_TIPI_NAMA + "' ";
		sqlSicilli += "AND ACCS.NCM_CODE_OID=NC.OBJID (+) ";

		// Hamiline sql olusturuluyor
		sqlHamiline = "--RP021 Hesap Raporu - eslesmis, hamiline \n";
		sqlHamiline += "SELECT ";
		sqlHamiline += sqlHintHamiline;
		sqlHamiline += " MC.MBR_CLASS_CODE UYE_TURU, ";
		sqlHamiline += "MBRS.TITLE UYE_UNVANI, MBRS.MBR_ID UYE,  ";
		sqlHamiline += "AIM.MBR_ACC_NO HESAP_NO, ";
		sqlHamiline += "AIM.IBAN IBAN, ";
		sqlHamiline += "NULL YATIRIMCI_SICIL_NO, ";
		sqlHamiline += "'' ADI, ";
		sqlHamiline += "'' SOYADI, ";
		sqlHamiline += "AIM.TITLE UNVANI, ";
		sqlHamiline += "TO_CHAR(ACCS.OPENING_DATE,'DD/MM/YYYY') ACILIS_TARIHI, ";
		sqlHamiline += "RC.REASON_DESC ACILIS_NEDENI, ";
		sqlHamiline += "ACCSCLSS.ACC_CLASS_DESC HESAP_SINIFI, ";
		sqlHamiline += "DECODE( ACCS.JOINT_ACC,'I','Tekil','J','Müşterek' ) HESAP_TURU, ";
		sqlHamiline += "DECODE( ACCS.ACC_PARTNERSHIP_TYPE,'O','Oransal','T','Müteselsil') ORTAKLIK_TIPI, ";
		sqlHamiline += "NULL ORAN, ";
		sqlHamiline +=  vOBSQL;
		sqlHamiline += "ACCS.ACC_OP_STAT ISLEM_DURUMU, ";
		sqlHamiline += "DECODE( ACCS.ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','Y','İşlem Yasaklı') YASAKLILIK_DURUMU, ";
		sqlHamiline += "NC.NCM_CODE NCM ";
		sqlHamiline += "FROM ";
		sqlHamiline += "MEMBERS MBRS, ";
		sqlHamiline += "ACCOUNTS ACCS, ";
		sqlHamiline += "NCM_CODES NC, ";
		sqlHamiline += "ACCOUNT_CLASSES ACCSCLSS, ";
		sqlHamiline += "ACCS_IN_MBRS AIM, ";
		sqlHamiline += "REASON_CODES RC, ";
		sqlHamiline += "MEMBER_CLASSES MC, ";
		sqlHamiline += "MEMBER_TYPES MT ";
		sqlHamiline += "WHERE ";
		sqlHamiline += "MBRS.RECORD_STATUS='A' ";
		sqlHamiline += "AND ACCS.RECORD_STATUS='A' ";
		sqlHamiline += "AND ACCSCLSS.RECORD_STATUS='A' ";
		sqlHamiline += "AND AIM.RECORD_STATUS='A' ";
		sqlHamiline += "AND MC.RECORD_STATUS='A' ";
		sqlHamiline += "AND MT.RECORD_STATUS='A' ";
		sqlHamiline += "AND RC.RECORD_STATUS='A' ";
		sqlHamiline += "AND NC.RECORD_STATUS(+) ='A' ";
		sqlHamiline += "AND ACCS.REASON_CODE_OID = RC.OBJID ";
		sqlHamiline += "AND AIM.MBR_ID_OID=MBRS.OBJID ";
		sqlHamiline += "AND AIM.CSD_ACC_ID_OID=ACCS.OBJID ";
		sqlHamiline += "AND ACCS.ACC_CLASS_OID=ACCSCLSS.OBJID ";
		sqlHamiline += "AND MBRS.MBR_CLASS_CODE_OID=MC.OBJID ";
		sqlHamiline += "AND MBRS.MBR_TYPE_CODE_OID=MT.OBJID ";
		sqlHamiline += "AND ACCS.NCM_CODE_OID=NC.OBJID(+) ";
		sqlHamiline += "AND accs.dormant_stat IN ('ES','EH') ";
		sqlHamiline += "AND ACCS.ACC_TYPE = '" + KSPConstants.HESAP_TIPI_HAMILINE + "' ";

		// EslesmemisKimlikli sql olusturuluyor
		sqlEslesmemisKimlikli = "--RP021 Hesap Raporu - eslesmemis, kimlikli \n";
		sqlEslesmemisKimlikli += "SELECT ";
		sqlEslesmemisKimlikli += " MC.MBR_CLASS_CODE UYE_TURU, ";
		sqlEslesmemisKimlikli += "MBRS.TITLE UYE_UNVANI, MBRS.MBR_ID UYE,  ";
		sqlEslesmemisKimlikli += "AIM.MBR_ACC_NO HESAP_NO, ";
		sqlEslesmemisKimlikli += "AIM.IBAN IBAN, ";
		sqlEslesmemisKimlikli += "INV.REGISTRY_NO YATIRIMCI_SICIL_NO, ";
		sqlEslesmemisKimlikli += "INV.FIRST_NAME ADI, ";
		sqlEslesmemisKimlikli += "INV.LAST_NAME SOYADI, ";
		sqlEslesmemisKimlikli += "INV.TITLE UNVANI, ";
		sqlEslesmemisKimlikli += "TO_CHAR(ACCS.OPENING_DATE,'DD/MM/YYYY') ACILIS_TARIHI, ";
		sqlEslesmemisKimlikli += "RC.REASON_DESC ACILIS_NEDENI, ";
		sqlEslesmemisKimlikli += "ACCSCLSS.ACC_CLASS_DESC HESAP_SINIFI, ";
		sqlEslesmemisKimlikli += "DECODE( ACCS.JOINT_ACC,'I','Tekil','J','Müşterek' ) HESAP_TURU, ";
		sqlEslesmemisKimlikli += "DECODE( ACCS.ACC_PARTNERSHIP_TYPE,'O','Oransal','T','Müteselsil') ORTAKLIK_TIPI, ";
		sqlEslesmemisKimlikli += "INV.PARTNER_PCT ORAN, ";
		sqlEslesmemisKimlikli +=  vOBSQL;
		sqlEslesmemisKimlikli += "ACCS.ACC_OP_STAT ISLEM_DURUMU, ";
		sqlEslesmemisKimlikli += "DECODE( ACCS.ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','Y','İşlem Yasaklı') YASAKLILIK_DURUMU, ";
		sqlEslesmemisKimlikli += "NC.NCM_CODE NCM ";
		sqlEslesmemisKimlikli += "FROM ";
		sqlEslesmemisKimlikli += "MEMBERS MBRS, ";
		sqlEslesmemisKimlikli += "ACCOUNTS ACCS, ";
		sqlEslesmemisKimlikli += "NCM_CODES NC, ";
		sqlEslesmemisKimlikli += "ACCOUNT_CLASSES ACCSCLSS, ";
		sqlEslesmemisKimlikli += "TEMP_ACCS_IN_MBRS TAIM, ";
		sqlEslesmemisKimlikli += "ACCS_IN_MBRS AIM, ";
		sqlEslesmemisKimlikli += "TEMP_INVESTORS INV, ";
		sqlEslesmemisKimlikli += "REASON_CODES RC, ";
		sqlEslesmemisKimlikli += "MEMBER_CLASSES MC, ";
		sqlEslesmemisKimlikli += "MEMBER_TYPES MT ";
		sqlEslesmemisKimlikli += "WHERE ";
		sqlEslesmemisKimlikli += "MBRS.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND ACCS.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND ACCSCLSS.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND TAIM.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND AIM.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND INV.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND MC.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND MT.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND RC.RECORD_STATUS='A' ";
		sqlEslesmemisKimlikli += "AND NC.RECORD_STATUS(+) ='A' ";
		sqlEslesmemisKimlikli += "AND ACCS.REASON_CODE_OID = RC.OBJID ";
		sqlEslesmemisKimlikli += "AND TAIM.MBR_ID=MBRS.MBR_ID ";
		sqlEslesmemisKimlikli += "AND TAIM.MBR_ACC_NO=AIM.MBR_ACC_NO ";
		sqlEslesmemisKimlikli += "AND MBRS.OBJID=AIM.MBR_ID_OID ";
		sqlEslesmemisKimlikli += "AND AIM.CSD_ACC_ID_OID=ACCS.OBJID ";
		sqlEslesmemisKimlikli += "AND ACCS.ACC_CLASS_OID=ACCSCLSS.OBJID ";
		sqlEslesmemisKimlikli += "AND MBRS.MBR_CLASS_CODE_OID=MC.OBJID ";
		sqlEslesmemisKimlikli += "AND MBRS.MBR_TYPE_CODE_OID=MT.OBJID ";
		sqlEslesmemisKimlikli += "AND TAIM.OBJID = INV.TEMP_ACC_ID_OID ";
		sqlEslesmemisKimlikli += "AND accs.dormant_stat IN ('ET','H')";
		sqlEslesmemisKimlikli += "AND ACCS.NCM_CODE_OID=NC.OBJID(+) ";

		// EslesmemisKimliksiz sql olusturuluyor
		sqlEslesmemisKimliksiz = "--RP021 Hesap Raporu - eslesmemis, kimliksiz \n";
		sqlEslesmemisKimliksiz += "SELECT ";
		sqlEslesmemisKimliksiz += " MC.MBR_CLASS_CODE UYE_TURU, ";
		sqlEslesmemisKimliksiz += "MBRS.TITLE UYE_UNVANI, MBRS.MBR_ID UYE,  ";
		sqlEslesmemisKimliksiz += "AIM.MBR_ACC_NO HESAP_NO, ";
		sqlEslesmemisKimliksiz += "AIM.IBAN IBAN, ";
		sqlEslesmemisKimliksiz += "NULL YATIRIMCI_SICIL_NO, ";
		sqlEslesmemisKimliksiz += "'' ADI, ";
		sqlEslesmemisKimliksiz += "'' SOYADI, ";
		sqlEslesmemisKimliksiz += "'' UNVANI, ";
		sqlEslesmemisKimliksiz += "TO_CHAR(ACCS.OPENING_DATE,'DD/MM/YYYY') ACILIS_TARIHI, ";
		sqlEslesmemisKimliksiz += "RC.REASON_DESC ACILIS_NEDENI, ";
		sqlEslesmemisKimliksiz += "ACCSCLSS.ACC_CLASS_DESC HESAP_SINIFI, ";
		sqlEslesmemisKimliksiz += "DECODE( ACCS.JOINT_ACC,'I','Tekil','J','Müşterek' ) HESAP_TURU, ";
		sqlEslesmemisKimliksiz += "DECODE( ACCS.ACC_PARTNERSHIP_TYPE,'O','Oransal','T','Müteselsil') ORTAKLIK_TIPI, ";
		sqlEslesmemisKimliksiz += "NULL ORAN, ";
		sqlEslesmemisKimliksiz +=  vOBSQL;
		sqlEslesmemisKimliksiz += "ACCS.ACC_OP_STAT ISLEM_DURUMU, ";
		sqlEslesmemisKimliksiz += "DECODE( ACCS.ACC_BANNED_STAT,'N','Normal İşlem Yapılabilir','M','Geçici İşlem Yapamaz','I','İflas','T','Tasfiye','K','Kimliksiz','Y','İşlem Yasaklı') YASAKLILIK_DURUMU, ";
		sqlEslesmemisKimliksiz += "NC.NCM_CODE NCM ";
		sqlEslesmemisKimliksiz += "FROM ";
		sqlEslesmemisKimliksiz += "MEMBERS MBRS, ";
		sqlEslesmemisKimliksiz += "ACCOUNTS ACCS, ";
		sqlEslesmemisKimliksiz += "NCM_CODES NC, ";
		sqlEslesmemisKimliksiz += "ACCOUNT_CLASSES ACCSCLSS, ";
		sqlEslesmemisKimliksiz += "ACCS_IN_MBRS AIM, ";
		sqlEslesmemisKimliksiz += "REASON_CODES RC, ";
		sqlEslesmemisKimliksiz += "MEMBER_CLASSES MC, ";
		sqlEslesmemisKimliksiz += "MEMBER_TYPES MT ";
		sqlEslesmemisKimliksiz += "WHERE ";
		sqlEslesmemisKimliksiz += "MBRS.RECORD_STATUS='A' ";
		sqlEslesmemisKimliksiz += "AND ACCS.RECORD_STATUS='A' ";
		sqlEslesmemisKimliksiz += "AND ACCSCLSS.RECORD_STATUS='A' ";
		sqlEslesmemisKimliksiz += "AND AIM.RECORD_STATUS='A' ";
		sqlEslesmemisKimliksiz += "AND MC.RECORD_STATUS='A' ";
		sqlEslesmemisKimliksiz += "AND MT.RECORD_STATUS='A' ";
		sqlEslesmemisKimliksiz += "AND RC.RECORD_STATUS='A' ";
		sqlEslesmemisKimliksiz += "AND NC.RECORD_STATUS(+)='A' ";
		sqlEslesmemisKimliksiz += "AND ACCS.REASON_CODE_OID = RC.OBJID ";
		sqlEslesmemisKimliksiz += "AND MBRS.OBJID=AIM.MBR_ID_OID ";
		sqlEslesmemisKimliksiz += "AND AIM.CSD_ACC_ID_OID=ACCS.OBJID ";
		sqlEslesmemisKimliksiz += "AND ACCS.ACC_CLASS_OID=ACCSCLSS.OBJID ";
		sqlEslesmemisKimliksiz += "AND MBRS.MBR_CLASS_CODE_OID=MC.OBJID ";
		sqlEslesmemisKimliksiz += "AND MBRS.MBR_TYPE_CODE_OID=MT.OBJID ";
		sqlEslesmemisKimliksiz += "AND ACCS.ACC_TYPE = '" + KSPConstants.HESAP_TIPI_NAMA + "' ";
		sqlEslesmemisKimliksiz += "AND accs.dormant_stat = 'HG' ";
		sqlEslesmemisKimliksiz += "AND AIM.CLOSING_DATE IS NULL ";
		sqlEslesmemisKimliksiz += "AND AIM.CLOSING_TIME IS NULL ";
		sqlEslesmemisKimliksiz += "AND ACCS.NCM_CODE_OID=NC.OBJID(+) ";

		String accClasses = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_CLASSES_RP021").getKeyValue();
		if (!accClasses.isEmpty()) {
			StringBuilder sb = new StringBuilder("");
			sb.append("AND ACCSCLSS.ACC_CLASS IN (");
			String[] classList = accClasses.split(",");
			for (int i = 0; i < classList.length; i++) {
				sb.append("?,");
				spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", classList[i]);
				spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", classList[i]);
				spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", classList[i]);
			}
			String tmp = StringUtils.removeEnd(sb.toString(), ",") + ") ";
			sqlWhereSicilli += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

		}
		
		// Uye Turu (MBR_CLASSES Tablosu ile eşleniyor
		String mbrClassCode = bagIn.existsBagKey("MBR_CLASS_CODE") ? bagIn.get("MBR_CLASS_CODE").toString() : "";
		if (!mbrClassCode.equals("")) {
			String tmp = " AND MC.MBR_CLASS_CODE = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", mbrClassCode);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", mbrClassCode);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", mbrClassCode);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", mbrClassCode);
		}

		String mbrTypeCode = bagIn.existsBagKey("MBR_TYPE_CODE") ? bagIn.get("MBR_TYPE_CODE").toString() : "";
		if (!mbrTypeCode.equals("")) {
			String tmp = " AND MT.MBR_TYPE_CODE = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", mbrTypeCode);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", mbrTypeCode);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", mbrTypeCode);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", mbrTypeCode);
		}

		if (!mbrId.equals("")) {
			String tmp = " AND MBRS.MBR_ID = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", mbrId);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", mbrId);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", mbrId);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", mbrId);
		}

		// Yatirimci Sicil No
		String regNo = bagIn.get("REGISTRY_NO").toString();
		if (!regNo.equals("")) {
			String tmp = " AND INV.REGISTRY_NO = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += FALSE_CONDITION;
			sqlWhereEslesmemisKimlikli += FALSE_CONDITION;
			sqlWhereEslesmemisKimliksiz += FALSE_CONDITION;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", regNo);
		}

		// Hesap No
		String chkSelect = bagIn.existsBagKey("CHK_SELECT") ? bagIn.get("CHK_SELECT").toString() : "";
		String accNo = bagIn.existsBagKey("MBR_ACC_NO") ? bagIn.get("MBR_ACC_NO").toString() : "";
		String accNo2 = bagIn.existsBagKey("MBR_ACC_NO2") ? bagIn.get("MBR_ACC_NO2").toString() : "";

		if (chkSelect.equals("1")) {
			accNo = "00";
			accNo2 = "ZZZZ";
		}
		if (!accNo.equals("")) {
			if (accNo2.equals(""))
				accNo2 = accNo;
			String tmp = "";
			if (accNo.equals(accNo2)) {
				tmp = " AND AIM.MBR_ACC_NO = ? ";

				spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", accNo);
				spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", accNo);
				spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", accNo);
				spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", accNo);
			}
			else {
				tmp = "AND AIM.MBR_ACC_NO BETWEEN NVL(?, '%') AND NVL(?, '%')";

				spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", accNo);
				spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", accNo2);
				spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", accNo);
				spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", accNo2);
				spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", accNo);
				spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", accNo2);
				spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", accNo);
				spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", accNo2);
			}
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;
		}

		// Ad
		String firstName = bagIn.existsBagKey("FIRST_NAME") ? bagIn.get("FIRST_NAME").toString() : "";
		if (!firstName.equals("")) {
			String tmp = " AND INV.FIRST_NAME = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += FALSE_CONDITION;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += FALSE_CONDITION;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", firstName);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", firstName);
		}

		// Soyad
		String lastName = bagIn.existsBagKey("LAST_NAME") ? bagIn.get("LAST_NAME").toString() : "";
		if (!lastName.equals("")) {
			String tmp = " AND INV.LAST_NAME = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += FALSE_CONDITION;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += FALSE_CONDITION;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", lastName);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", lastName);
		}

		// Unvan
		String title = bagIn.existsBagKey("UNVAN") ? bagIn.get("UNVAN").toString() : "";
		if (!title.equals("")) {
			String tmp = "AND INV.TITLE = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += FALSE_CONDITION;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += FALSE_CONDITION;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", title);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", title);
		}

		// Hesap Acma nedeni
		String accOpeningReason = bagIn.existsBagKey("ACC_OPENING_RSN") ? bagIn.get("ACC_OPENING_RSN").toString() : "";
		if (!accOpeningReason.equals("")) {
			String tmp = " AND ACCS.ACC_OPENING_RSN = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", accOpeningReason);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", accOpeningReason);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", accOpeningReason);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", accOpeningReason);
		}

		// Vob
		String vob = bagIn.existsBagKey("VOB") ? bagIn.get("VOB").toString() : "";
		if (!vob.equals("")) {
			String tmp = "AND ACCS.VOB = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", vob);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", vob);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", vob);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", vob);
		}

		// Hesap islem durumu
		String accOpStat = bagIn.existsBagKey("ACC_OP_STAT") ? bagIn.get("ACC_OP_STAT").toString() : "";
		if (!accOpStat.equals("")) {
			String tmp = " AND ACCS.ACC_OP_STAT = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", accOpStat);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", accOpStat);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", accOpStat);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", accOpStat);
		}

		// Hesap Turu
		String jointAcc = bagIn.existsBagKey("JOINT_ACC") ? bagIn.get("JOINT_ACC").toString() : "";
		if (!jointAcc.equals("")) {
			String tmp = " AND ACCS.JOINT_ACC = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", jointAcc);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", jointAcc);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", jointAcc);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", jointAcc);
		}

		// Ortaklik Tipi
		String accPartnerShipType = bagIn.existsBagKey("ACC_PARTNERSHIP_TYPE") ? bagIn.get("ACC_PARTNERSHIP_TYPE").toString() : "";
		if (!accPartnerShipType.equals("")) {
			String tmp = " AND ACCS.ACC_PARTNERSHIP_TYPE = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", accPartnerShipType);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", accPartnerShipType);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", accPartnerShipType);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", accPartnerShipType);
		}

		// Hesap sinifi
		String accClass = bagIn.existsBagKey("ACC_CLASS") ? bagIn.get("ACC_CLASS").toString() : "";
		if (!accClass.equals("")) {
			String tmp = " AND ACCSCLSS.ACC_CLASS = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", accClass);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", accClass);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", accClass);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", accClass);
		}

		{
			// Hesap acilis tarihi 1

			if (chkSelect.equals("0")) {
				String openingDate1 = bagIn.get("OPENING_DATE1").toString();
				// Hesap acilis tarihi 2
				String openingDate2 = bagIn.get("OPENING_DATE2").toString();
				// Hesap acilis tarihi zorunlu alan
				String tmp = " AND accs.opening_date between TO_DATE (?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') +.99999 ";
				sqlWhereSicilli += tmp;
				sqlWhereHamiline += tmp;
				sqlWhereEslesmemisKimlikli += tmp;
				sqlWhereEslesmemisKimliksiz += tmp;

				spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", openingDate1);
				spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", openingDate1);
				spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", openingDate1);
				spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", openingDate1);

				spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", openingDate2);
				spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", openingDate2);
				spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", openingDate2);
				spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", openingDate2);
			}
		}

		// Mukellef Turu
		String taxPayerType = bagIn.existsBagKey("MUKELLEF_TURU") ? bagIn.get("MUKELLEF_TURU").toString() : "";
		if (!taxPayerType.equals("")) {
			String tmp = " AND INV.TAXPAYER_TYPE = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += FALSE_CONDITION;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += FALSE_CONDITION;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", taxPayerType);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", taxPayerType);

			if (taxPayerType.equals(KSPConstants.DAR_MUKELLEF)) {
				sqlWhereHamiline += FALSE_CONDITION;
				sqlWhereEslesmemisKimliksiz += FALSE_CONDITION;
			}
		}

		// Yasaklilik Durumu
		String bannedStat = bagIn.existsBagKey("BANNED_STAT") ? bagIn.get("BANNED_STAT").toString() : "";
		if (!bannedStat.equals("")) {
			String tmp = " AND ACCS.ACC_BANNED_STAT = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", bannedStat);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", bannedStat);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", bannedStat);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", bannedStat);
		}

		// IBAN
		String iban = bagIn.existsBagKey("IBAN") ? bagIn.get("IBAN").toString() : "";
		if (!iban.equals("")) {
			String tmp = " AND AIM.IBAN = ? ";
			sqlWhereSicilli += tmp;
			sqlWhereHamiline += tmp;
			sqlWhereEslesmemisKimlikli += tmp;
			sqlWhereEslesmemisKimliksiz += tmp;

			spSicilliParams.put("PARAMS", spSicilliParams.getSize("PARAMS"), "-1", iban);
			spHamilineParams.put("PARAMS", spHamilineParams.getSize("PARAMS"), "-1", iban);
			spEslesmemisKimlikliParams.put("PARAMS", spEslesmemisKimlikliParams.getSize("PARAMS"), "-1", iban);
			spEslesmemisKimliksizParams.put("PARAMS", spEslesmemisKimliksizParams.getSize("PARAMS"), "-1", iban);
		}

		String sqlOrderBy = "";
		String sqlStr = "";

		sqlOrderBy += " ORDER BY ";
		sqlOrderBy += "UYE_TURU, ";
		sqlOrderBy += "UYE, ";
		sqlOrderBy += "HESAP_NO ";

		if (eslesmeTercih == RADIO_ESLESMIS) {
			sqlStr = sqlSicilli + sqlWhereSicilli + " UNION ALL" + sqlHamiline + sqlWhereHamiline;
			// order by düzenlemesi
			sqlOrderBy += ", YATIRIMCI_SICIL_NO ";
			spOut.putAll(spSicilliParams);
			for (int i = 0; i < spHamilineParams.getSize("PARAMS"); i++)
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", spHamilineParams.getAsString("PARAMS", i, "-1"));
		}
		else if (eslesmeTercih == RADIO_ESLESMEMIS) {
			if (kimlikTercih.equals(KIMLIKLI)) {
				sqlStr = sqlEslesmemisKimlikli + sqlWhereEslesmemisKimlikli;

				spOut.putAll(spEslesmemisKimlikliParams);
				sqlOrderBy += ", ADI, ";
				sqlOrderBy += "SOYADI, ";
				sqlOrderBy += "UNVANI ";
			}
			else if (kimlikTercih.equals(KIMLIKSIZ)) {
				sqlStr = sqlEslesmemisKimliksiz + sqlWhereEslesmemisKimliksiz;

				spOut.putAll(spEslesmemisKimliksizParams);
			}
		}
		else if (eslesmeTercih == RADIO_HEPSI) {
			sqlStr = sqlSicilli + sqlWhereSicilli +
					" UNION  " +
					sqlHamiline + sqlWhereHamiline +
					" UNION  " +
					sqlEslesmemisKimlikli + sqlWhereEslesmemisKimlikli +
					" UNION  " +
					sqlEslesmemisKimliksiz + sqlWhereEslesmemisKimliksiz;

			spOut.putAll(spSicilliParams);
			sqlOrderBy += ", YATIRIMCI_SICIL_NO, ";
			sqlOrderBy += "ADI, ";
			sqlOrderBy += "SOYADI, ";
			sqlOrderBy += "UNVANI ";

			for (int i = 0; i < spHamilineParams.getSize("PARAMS"); i++)
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", spHamilineParams.getAsString("PARAMS", i, "-1"));
			for (int i = 0; i < spEslesmemisKimlikliParams.getSize("PARAMS"); i++)
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", spEslesmemisKimlikliParams.getAsString("PARAMS", i, "-1"));
			for (int i = 0; i < spEslesmemisKimliksizParams.getSize("PARAMS"); i++)
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", spEslesmemisKimliksizParams.getAsString("PARAMS", i, "-1"));
		}

		sqlStr = "SELECT * FROM (" + sqlStr + ") " +
				sqlOrderBy;

		spOut.put("SQL_STR", sqlStr);

		return spOut;
	}

	/**
	 * Ekrandan girilen parametrelerin gecerliligini kontrol eder. Zorunlu alanlarin girilmesini saglar.
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	public static CSBag validate(CSBag bagIn) throws CSException {

		String openingDate1 = bagIn.get("OPENING_DATE1").toString();
		String openingDate2 = bagIn.get("OPENING_DATE2").toString();
		String accNo = bagIn.get("MBR_ACC_NO").toString();
		String accNo2 = bagIn.get("MBR_ACC_NO2").toString();

		if (accNo.equals("") || accNo2.equals(""))
			ExceptionHandler.throwCSException("Hesap Aralığı giriniz.");
		if (openingDate1.equals("") || openingDate2.equals(""))
			ExceptionHandler.throwCSException("Hesap Açılış Tarihi Aralığı giriniz.");

		return new CSBag();
	}

	@AuroraService(serviceName = AuroraServiceEnum.RP021_GET_MBR_CLASS_AND_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_RP021_GET_MBR_CLASS_AND_TYPE)
 public static CSBag getMbrClassType(CSBag inBag) throws CSException {
		CSBag csBag = new CSBag();
		try {
			String mbrId = inBag.get("MEMBER_ID").toString();
			SP tempSP = new SP();
			tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSP.put("MEMBER_ID", mbrId);
			tempSP = ServiceExecuter.execute(tempSP);
			csBag.put("MBR_CLASS_CODE", tempSP.getAsString("MBR_CLASS_CODE"));
			csBag.put("MBR_TYPE_CODE", tempSP.getAsString("MBR_TYPE_CODE"));
		}
		catch (Exception ex) {
			ExceptionHandler.throwCSException(ex);
		}
		return csBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.RP021_GET_ACC_CLASSES_FOR_MATCHED_ACCOUNTS, messagePurpose = AuroraPurposeEnum.PURPOSE_RP021_GET_ACC_CLASSES_FOR_MATCHED_ACCOUNTS)
 public static CSBag getAccClassesForMatchedAccs(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select accountClass " +
							"from AccountClass accountClass " +
							"order by to_number(accountClass.accClass)");
			List list = query.list();

			HashMap map = new HashMap();
			for (int i = 0; i < list.size(); ++i) {
				AccountClass accClass = (AccountClass) list.get(i);

				if (map.containsKey(accClass.getAccClass())) {
					continue;
				}

				map.put(accClass.getAccClass(), null);
				outBag.put("ACC_CLASS", i, 0, accClass.getAccClass());
				outBag.put("ACC_CLASS", i, 1, accClass.getAccClass() + " - " + accClass.getAccClassDesc());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}

		return outBag;
	}

	// CHECK_USER_VIA_GENERALPARAM_RP021
	@AuroraService(serviceName = AuroraServiceEnum.RP021_CHECK_USER_VIA_GENERALPARAM, messagePurpose = AuroraPurposeEnum.PURPOSE_RP021_CHECK_USER_VIA_GENERALPARAM)
 public static CSBag checkUserRP021(CSBag bagIn) throws CSException {

		String openingDate1 = bagIn.get("OPENING_DATE1").toString();
		String openingDate2 = bagIn.get("OPENING_DATE2").toString();
		String accNo = bagIn.get("MBR_ACC_NO").toString();
		String accNo2 = bagIn.get("MBR_ACC_NO2").toString();
		String tumu = bagIn.get("TUMU").toString();
		String sicilNo = bagIn.get("SICIL_NO").toString();
		String acilisNedeni = bagIn.get("ACILIS_NEDENI").toString();
		String islemDurumu = bagIn.get("ISLEM_DURUMU").toString();
		String hesapTuru = bagIn.get("HESAP_TURU").toString();
		String hesapSinifi = bagIn.get("HESAP_SINIFI").toString();
		String yasaklilikDurumu = bagIn.get("YASAKLILIK_DURUMU").toString();
		String vob = bagIn.get("VOB").toString();
		String selectedUser = bagIn.get("SELECTED_USER").toString();
		String eslesmis = bagIn.get("ESLESMIS").toString();
		try {

			// MKK kullanicisi sorguluyorsa, uye kodu zorunlulugu genel parametreye gore kontrol edilir
			if (KSPConstants.MKK_CODE.equals(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString())
					&& StringUtils.isEmpty(selectedUser)
					&& StringUtils.isEmpty(sicilNo)
					&& KSPConstants.EVET.equals(CacheUtil.getGeneralParamByKeyCode("RP021_IS_MEMBER_CODE_MANDATORY", KSPConstants.HAYIR).getKeyValue())) {

				ExceptionHandler.throwCSException("Üye veya sicil no bilgisi girerek tekrar deneyiniz");
			}

			if (!"".equals(selectedUser) && new GeneralParamModel().findByKeyCode("RP021_DEF_MEMBER").getKeyValue().contains(selectedUser) && "1".equals(eslesmis)) {
				StringBuilder errorMessage = new StringBuilder();
				if (StringUtils.isBlank(sicilNo)) {
					if ("N".equals(acilisNedeni)) {
						errorMessage.append("Sicilsiz Sorgulamalarda,Açılış Nedeni Normal Olanlar İçin ");
					}
					else if ("A".equals(islemDurumu)) {
						errorMessage.append("Sicilsiz Sorgulamalarda,İşlem Durumu Normal İşlem Yapabilir Olanlar İçin ");
					}
					else if ("I".equals(hesapTuru)) {
						errorMessage.append("Sicilsiz Sorgulamalarda,Hesap Türü Tekil Olanlar için ");
					}
					else if ("1".equals(hesapSinifi)) {
						errorMessage.append("Sicilsiz Sorgulamalarda,Hesap Sınıfı 1 Olanlar İçin ");
					}
					else if ("N".equals(yasaklilikDurumu)) {
						errorMessage.append("Sicilsiz Sorgulamalarda,Yasaklılık Durumu Normal İşlem Yapabilir Olanlar için ");
					}
					else if ("N".equals(vob)) {
						errorMessage.append("Sicilsiz Sorgulamalarda,TUREV Durumu Hayır Olanlar İçin ");
					}
				}

				if (StringUtils.isBlank(sicilNo) && (("N".equals(acilisNedeni) || "".equals(acilisNedeni)) && ("A".equals(islemDurumu) || "".equals(islemDurumu))
						&& ("I".equals(hesapTuru) || "".equals(hesapTuru)) && ("1".equals(hesapSinifi) || "".equals(hesapSinifi)) &&
						("N".equals(yasaklilikDurumu) || "".equals(yasaklilikDurumu))
						&& ("N".equals(vob) || "".equals(vob)))) {

					if (tumu.equals("1"))
						ExceptionHandler.throwCSException(errorMessage.toString() + "Tüm Hesaplar Sorgulanamaz,Herhangi Bir Kriter Girerek Tekrar Deneyiniz!");
					Date date1 = MKKDateTimeUtil.parseMKKDateFormattedString(openingDate1);
					Date date2 = MKKDateTimeUtil.parseMKKDateFormattedString(openingDate2);
					boolean date2Year = !"".equals(openingDate1) && (new MKKDateTime(date2).getYear() - 2 > new MKKDateTime(date1).getYear());

					if (!accNo.equals(accNo2) && date2Year)
						ExceptionHandler.throwCSException(errorMessage.toString() + "En fazla 2 takvim yılı geriye gidebilirsiniz!");

					else if (accNo.equals("") || accNo2.equals(""))
						ExceptionHandler.throwCSException("Hesap Numarası Girerek Tekrar Deneyiniz!");

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return new CSBag();
	}
}