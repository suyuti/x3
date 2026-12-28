package tr.com.mkk.ksp.edistress.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.edistress.internal.enums.RequestStatusCode;

/**
 * 
 * @author memek
 *
 */
public class EDistressConstants implements KSPConstants {
	
	private EDistressConstants() {
	}
	
	public static final String DELIMITER = "#";
	
	public static final String MSG_CHANNEL_EDISTRESS = "E";
	
	public static final String DEFAULT_TIME = "000000";
	
	// General Parameters
	public static final String GENERAL_PARAM_EHACIZ_VERSIYON           = "EHACIZ_VERSIYON";
	public static final String GENERAL_PARAM_HC58_NOTIF_ERROR_SUBJECT  = "HC58_NOTIF_ERROR_SUBJECT";
	public static final String GENERAL_PARAM_HC158_NOTIF_ERROR_SUBJECT = "HC158_NOTIF_ERROR_SUBJECT";
	
	public static final String SENDER_HC50  = "HC50";
	public static final String SENDER_HC48  = "HC48";
	public static final String SENDER_HC60  = "HC60";
	public static final String SENDER_HC10  = "HC10";
	public static final String SENDER_HC148 = "HC148";
	public static final String SENDER_HC150 = "HC150";
	public static final String SENDER_HC160 = "HC160";
	
	public static final String HACIZ_ACIKLAMA_E_HACIZ     = "E-HACIZ";
	public static final String HACIZ_ACIKLAMA_E_SGK_HACIZ = "E_SGK_HACIZ";
	
	public static final String INSTITUTION_NAME_GIB        = "GIB";
	public static final String INSTITUTION_NAME_SGK        = "SGK";

	public static final String EHACIZ_KIYMET_TUR_DIGER     = "_AD";
	public static final String EHACIZ_KIYMET_TIPI_FON_TUR1 = "3300";
	public static final String EHACIZ_KIYMET_TIPI_FON_TUR2 = "3400";
	public static final String EHACIZ_KIYMET_TIPI_FON_TUR3 = "5500";

	public static final String EHACIZ_KIYMET_SINIFI_FON    = "3400";
	public static final String EHACIZ_KIYMET_SINIFI_HS     = "7000";
	public static final String EHACIZ_KIYMET_SINIFI_OST    = "3100";
	public static final String EHACIZ_KIYMET_SINIFI_DIGER  = "8000";

	public static final String EHACIZ_TEKRAR = "1";
	public static final String EHACIZ_DEFAULT_BRANCH_CODE = "00000";
	
	public static final String OP_TYPE_G = "G";
	public static final String OP_TYPE_C = "C";
	
	public static final int EHACIZ_CEVAP_HESAP_YOK_DIGER = 1;
	public static final int EHACIZ_CEVAP_HESAP_YOK_IPTAL = 2;
	
	public static final String PURPOSE_HC_CANCEL_NOTIFY     = "HC_CANCEL_NOTIFY";
	public static final String PURPOSE_HC_CANCEL_NOTIFY_MKK = "HC_CANCEL_NOTIFY_MKK";
	public static final String PURPOSE_HC_DUPLICATE_DIST_BALANCE_NOTIFY_MKK = "HC_DUPLICATE_DIST_BALANCE_NOTIFY_MKK";
	public static final String PURPOSE_HC_PASSIVE_ISIN_NOTIFY_MKK = "HC_PASSIVE_ISIN_NOTIFY_MKK";

	public static final String HC64_PURPOSE               = "XB_HC64_BATCH_PROCESS";
	public static final String HC164_PURPOSE              = "XB_HC164_BATCH_PROCESS";
	public static final String HC48_PURPOSE_EHACIZ_ISTEK  = "MKK_HC48_EHACIZ_ISTEK";
	public static final String HC148_PURPOSE_EHACIZ_ISTEK = "MKK_HC148_EHACIZ_ISTEK";
	public static final String HC50_PURPOSE_EHACIZ_TESIS  = "EHACIZ_TESIS";
	public static final String HC150_PURPOSE_EHACIZ_TESIS = "EHACIZ_TESIS_SGK";
	public static final String HC60_PURPOSE_EHACIZ_IPTAL  = "XB_HC60_BATCH";
	public static final String HC160_PURPOSE_EHACIZ_IPTAL = "XB_HC160_BATCH";
	public static final String HC58_PURPOSE_PREPARE_DIST_REMOVAL_FOR_BLOKAGE      = "XB_HC58_PREPARE_DIST_REMOVAL_FOR_BLOKAGE";
	public static final String HC158_PURPOSE_PREPARE_SGK_DIST_REMOVAL_FOR_BLOKAGE = "XB_HC158_PREPARE_SGK_DIST_REMOVAL_FOR_BLOKAGE";
	public static final String PURPOSE_DISTRESS_PROCESS_UNKNOWN_ACCOUNT_NOTIF     = "DISTRESS_PROCESS_UNKNOWN_ACCOUNT_NOTIF";
	
	public static final String STAT_HC_ONLINE_CONFORM             = "MT";
	public static final String STAT_HC_ONLINE_CONFORM_YES_ENTER   = "MG";
	public static final String STAT_HC_ONLINE_CONFORM_YES_APPROVE = "OG";
	public static final String STAT_HC_ONLINE_CONFORM_NO_ENTER    = "MR";
	public static final String STAT_HC_ONLINE_CONFORM_NO_APPROVE  = "OR";
	public static final String STAT_HC_ONLINE_CONFORM_HC10        = "HC";

	public static final String SP_PARAM_IS_SGK                 = "IS_SGK";
	public static final String SP_PARAM_ERROR_LIST             = "ERROR_LIST";
	public static final String SP_PARAM_LIST                   = "LIST";
	public static final String SP_PARAM_TABLE                  = "TABLE";
	public static final String SP_PARAM_BAL_TABLE              = "BAL_TABLE";
	public static final String SP_PARAM_NOTIF_TABLE            = "NOTIF_TABLE";
	public static final String SP_PARAM_SOURCE                 = "SOURCE";
	public static final String SP_PARAM_EHACIZ                 = "EHACIZ";
	public static final String SP_PARAM_PACKAGE_ID             = "PACKAGE_ID";
	public static final String SP_PARAM_HBN                    = "HBN";
	public static final String SP_PARAM_HBNO                   = "HBNO";
	public static final String SP_PARAM_FILE_NO                = "FILE_NO";
	public static final String SP_PARAM_TCKN                   = "TCKN";
	public static final String SP_PARAM_VKN                    = "VKN";
	public static final String SP_PARAM_VDKOD                  = "VDKOD";
	public static final String SP_PARAM_BLOKE_TUTAR            = "BLOKE_TUTAR";
	public static final String SP_PARAM_INV_OID                = "INV_OID";
	public static final String SP_PARAM_UYE                    = "UYE";
	public static final String SP_PARAM_MBR_ID                 = "MBR_ID";
	public static final String SP_PARAM_MEMBER_ID              = "MEMBER_ID";
	public static final String SP_PARAM_MBR_TITLE              = "MBR_TITLE";
	public static final String SP_PARAM_MBR_OID                = "MBR_OID";
	public static final String SP_PARAM_MBR_ID_OID             = "MBR_ID_OID";
	public static final String SP_PARAM_MEMBER_ID_OID          = "MEMBER_ID_OID";
	public static final String SP_PARAM_MBR_ACC_NO             = "MBR_ACC_NO";
	public static final String SP_PARAM_HESAP_NO               = "HESAP_NO";
	public static final String SP_PARAM_ACC_OID                = "ACC_OID";
	public static final String SP_PARAM_ACC_NO                 = "ACC_NO";
	public static final String SP_PARAM_ACCOUNT_OID            = "ACCOUNT_OID";
	public static final String SP_PARAM_ACCOUNT_NO             = "ACCOUNT_NO";
	public static final String SP_PARAM_ACC_JOINT	           = "ACC_JOINT";
	public static final String SP_PARAM_ACC_BAN_STAT           = "ACC_BAN_STAT";
	public static final String SP_PARAM_ACC_BANN_STAT          = "ACC_BANN_STAT";
	public static final String SP_PARAM_JOINT_ACC              = "JOINT_ACC";
	public static final String SP_PARAM_PARTNER_PCT            = "PARTNER_PCT";
	public static final String SP_PARAM_H_CHK                  = "H_CHK";
	public static final String SP_PARAM_R_CHK                  = "R_CHK";
	public static final String SP_PARAM_RT_CHECK               = "RT_CHECK";
	public static final String SP_PARAM_REGNO                  = "REGNO";
	public static final String SP_PARAM_REG_NO                 = "REG_NO";
	public static final String SP_PARAM_MKK_SICIL              = "MKK_SICIL";
	public static final String SP_PARAM_INV_STAT               = "INV_STAT";
	public static final String SP_PARAM_EHACIZ_ISTEK_OID       = "EHACIZ_ISTEK_OID";
	public static final String SP_PARAM_DIST_REQUEST_OID       = "DIST_REQUEST_OID";
	public static final String SP_PARAM_DIST_PROCESS_OID       = "DIST_PROCESS_OID";
	public static final String SP_PARAM_DIST_CANCEL_OID        = "DIST_CANCEL_OID";
	public static final String SP_PARAM_DIST_RESPONSE_OID      = "DIST_RESPONSE_OID";
	public static final String SP_PARAM_DIST_EXCEPTION_OID     = "DIST_EXCEPTION_OID";
	public static final String SP_PARAM_DIST_RMV_TYPE          = "DIST_RMV_TYPE";
	public static final String SP_PARAM_DIST_TYPE              = "DIST_TYPE";
	public static final String SP_PARAM_OP_STAT                = "OP_STAT";
	public static final String SP_PARAM_OP_TYPE                = "OP_TYPE";
	public static final String SP_PARAM_MSG_ID_OID             = "MSG_ID_OID";
	public static final String SP_PARAM_REPLY_FLAG             = "REPLY_FLAG";
	public static final String SP_PARAM_REPEAT_FLAG            = "REPEAT_FLAG";
	public static final String SP_PARAM_READ_FLAG              = "READ_FLAG";
	public static final String SP_PARAM_DORMANT_STATUS         = "DORMANT_STATUS";
	public static final String SP_PARAM_TAX_OFFICE		       = "TAX_OFFICE";
	public static final String SP_PARAM_MERNIS			       = "MERNIS";
	public static final String SP_PARAM_TAX_NO			       = "TAX_NO";
	public static final String SP_PARAM_AD				       = "AD";
	public static final String SP_PARAM_SOYAD                  = "SOYAD";
	public static final String SP_PARAM_BABA_ADI               = "BABA_ADI";
	public static final String SP_PARAM_DURUM                  = "DURUM";
	public static final String SP_PARAM_DOGUM_TARIHI           = "DOGUM_TARIHI";
	public static final String SP_PARAM_GERCEK_TUZEL           = "GERCEK_TUZEL";
	public static final String SP_PARAM_FOREIGN_FLAG           = "FOREIGN_FLAG";
	public static final String SP_PARAM_TITLE                  = "TITLE";
	public static final String SP_PARAM_FIRST_NAME             = "FIRST_NAME";
	public static final String SP_PARAM_LAST_NAME              = "LAST_NAME";
	public static final String SP_PARAM_FATHER_NAME            = "FATHER_NAME";
	public static final String SP_PARAM_BIRTH_DATE             = "BIRTH_DATE";
	public static final String SP_PARAM_BALANCE                = "BALANCE";
	public static final String SP_PARAM_AMOUNT                 = "AMOUNT";
	public static final String SP_PARAM_IS_SHORT_RESPONSE      = "IS_SHORT_RESPONSE";
	public static final String SP_PARAM_SUB_ACC_OID            = "subAccOid";
	public static final String SP_PARAM_SUB_ACC_CODE           = "subAccCode";
	public static final String SP_PARAM_ISIN                   = "ISIN";
	public static final String SP_PARAM_ISIN_MIC_OID           = "ISIN_MIC_OID";
	public static final String SP_PARAM_DET_CLASS_CODE         = "DET_CLASS_CODE";
	public static final String SP_PARAM_SECURITY_PRICE         = "SECURITY_PRICE";
	public static final String SP_PARAM_PRICE                  = "PRICE";
	public static final String SP_PARAM_SEC_CLASS_CODE         = "SEC_CLASS_CODE";
	public static final String SP_PARAM_ADD_DEF_CODE           = "ADD_DEF_CODE";
	public static final String SP_PARAM_ADD_DEF_OID            = "ADD_DEF_OID";
	public static final String SP_PARAM_ADD_DEF_CODE_OID       = "ADD_DEF_CODE_OID";
	public static final String SP_PARAM_CSD_ACC_ID_OID         = "CSD_ACC_ID_OID";
	public static final String SP_PARAM_BALANCE_OID            = "BALANCE_OID";
	public static final String SP_PARAM_BALANCE_COUNT          = "BALANCE_COUNT";
	public static final String SP_PARAM_GET_ALL_BALANCES       = "GET_ALL_BALANCES";
	public static final String SP_PARAM_SUBACCOUNT_OID         = "SUBACCOUNT_OID";
	public static final String SP_PARAM_SUB_ACC_ID_OID         = "SUB_ACC_ID_OID";
	public static final String SP_PARAM_AMOUNT_TRL             = "AMOUNT_TRL";
	public static final String SP_PARAM_GK                     = "GK";
	public static final String SP_PARAM_USER_CODE              = "USER_CODE";
	public static final String SP_PARAM_USER_OID               = "USER_OID";
	public static final String SP_PARAM_ORDER_INDEX            = "ORDER_INDEX";
	public static final String SP_PARAM_ERROR_CODE             = "ERROR_CODE";
	public static final String SP_PARAM_ERROR_DESC             = "ERROR_DESC";
	public static final String SP_PARAM_ERROR_DETAILS          = "ERROR_DETAILS";
	public static final String SP_PARAM_ERROR_PAKET_ID         = "ERROR_PAKET_ID";
	public static final String SP_PARAM_ORDER_COUNT            = "ORDER_COUNT";
	public static final String SP_PARAM_OID                    = "OID";
	public static final String SP_PARAM_ISLEM_TURU             = "ISLEM_TURU";
	public static final String SP_PARAM_TUTAR                  = "TUTAR";
	public static final String SP_PARAM_MKK_RT_RESULT          = "MKK_RT_RESULT";
	public static final String SP_PARAM_PL_LIST_OID            = "PL_LIST_OID";
	public static final String SP_PARAM_PL_BAL_DATE            = "PL_BAL_DATE";
	public static final String SP_PARAM_TOTAL_AMOUNT           = "TOTAL_AMOUNT";
	public static final String SP_PARAM_TOTAL_TRL_AMOUNT       = "TOTAL_TRL_AMOUNT";
	public static final String SP_PARAM_SUBJECT_PARAM          = "SUBJECT_PARAM";
	public static final String SP_PARAM_PROCESS_TYPE           = "PROCESS_TYPE"; 
	public static final String SP_PARAM_PROCESS_MEMBER         = "PROCESS_MEMBER";
	public static final String SP_PARAM_PROCESS_ACCOUNT        = "PROCESS_ACCOUNT";
	public static final String SP_PARAM_PROCESS_ISIN           = "PROCESS_ISIN";
	public static final String SP_PARAM_PROCESS_ADDDEF         = "PROCESS_ADDDEF";
	public static final String SP_PARAM_PROCESS_AMOUNT         = "PROCESS_AMOUNT";
	public static final String SP_PARAM_BILDIREN_KURUM         = "BILDIREN_KURUM";
	public static final String SP_PARAM_SECPRICE_ORIGINAL_DATE = "SECPRICE_ORIGINAL_DATE";
	public static final String SP_PARAM_PROCESS_ACCOUNT_EXIST  = "PROCESS_ACCOUNT_EXIST";
	public static final String SP_PARAM_SECURITY_MEMBER_CODE   = "SECURITY_MEMBER_CODE";
	public static final String SP_PARAM_GONDEREN               = "GONDEREN";	
	public static final String SP_PARAM_EMAIL_NOTIF            = "EMAIL_NOTIF";
	public static final String SP_PARAM_CHECK_CONTROL          = "CHECK_CONTROL";
	public static final String SP_PARAM_BAKIYE_VAR             = "BAKIYE_VAR";
	public static final String SP_PARAM_DIST_INFO_OID          = "DIST_INFO_OID";
	public static final String SP_PARAM_REF_NO                 = "REF_NO";
	public static final String SP_PARAM_NOTICE_DATE            = "NOTICE_DATE";
	public static final String SP_PARAM_EXECUTIVE_OFFICE       = "EXECUTIVE_OFFICE";
	public static final String SP_PARAM_RESPONSE_ACC_OID       = "RESPONSE_ACC_OID";
	
	public static final String SP_PARAM_MKK_HC_SENDER_MEMBER         = "MKK_HC_SENDER_MEMBER";
	public static final String SP_PARAM_MKK_HC_SENDER                = "MKK_HC_SENDER";
	public static final String SP_PARAM_MKK_HC_BILDIRIM_TARIHI       = "MKK_HC_BILDIRIM_TARIHI";
	public static final String SP_PARAM_MKK_HC_ICRA_DAIRESI          = "MKK_HC_ICRA_DAIRESI";
	public static final String SP_PARAM_MKK_HC_VERGI_DAIRESI         = "MKK_HC_VERGI_DAIRESI";
	public static final String SP_PARAM_MKK_HC_ALACAK_PARA_BIRIMI    = "MKK_HC_ALACAK_PARA_BIRIMI";
	public static final String SP_PARAM_MKK_HC_ALACAK_MIKTARI        = "MKK_HC_ALACAK_MIKTARI";
	public static final String SP_PARAM_MKK_HC_BEKLENEN_ALACAK       = "MKK_HC_BEKLENEN_ALACAK";
	public static final String SP_PARAM_MKK_HC_FERILERI_ICER         = "MKK_HC_FERILERI_ICER";
	public static final String SP_PARAM_MKK_HC_KARAR                 = "MKK_HC_KARAR";
	public static final String SP_PARAM_MKK_HC_OTOMATIK_HACIZ        = "MKK_HC_OTOMATIK_HACIZ";
	public static final String SP_PARAM_MKK_HC_ACIKLAMA              = "MKK_HC_ACIKLAMA";
	public static final String SP_PARAM_MKK_HC_INV_REG_NO_TABLE      = "MKK_HC_INV_REG_NO_TABLE";
	public static final String SP_PARAM_MKK_HC_YATIRIMCI_SICIL       = "MKK_HC_YATIRIMCI_SICIL";
	public static final String SP_PARAM_MKK_HC_MSG_OID               = "MKK_HC_MSG_OID";
	public static final String SP_PARAM_MKK_RT_MSG_ID                = "MKK_RT_MSG_ID";
	public static final String SP_PARAM_MKK_HC_SOURCE                = "MKK_HC_SOURCE";
	public static final String SP_PARAM_MKK_HC_EDISTRESS_REQ_OID     = "MKK_HC_EDISTRESS_REQ_OID";
	public static final String SP_PARAM_MKK_HC_INV_FIRST_NAME        = "MKK_HC_INV_FIRST_NAME";
	public static final String SP_PARAM_MKK_HC_INV_LAST_NAME         = "MKK_HC_INV_LAST_NAME";
	public static final String SP_PARAM_MKK_BORCLU_TCKN_VKN          = "MKK_BORCLU_TCKN_VKN";
	public static final String SP_PARAM_MKK_HC_DOSYA_NUMARASI        = "MKK_HC_DOSYA_NUMARASI";
	public static final String SP_PARAM_MKK_HC_TEKRAR_ALACAK_MIKTARI = "MKK_HC_TEKRAR_ALACAK_MIKTARI";
	
	public static final String GP_MAX_PARTICIPATION_COUNT = "MAX_PARTICIPATION_COUNT";
	public static final String GP_MIN_SEC_AMOUNT          = "MIN_SEC_AMOUNT";
	
	public static final String QUERY_PARAM_OP_STAT         = "opStat";
	public static final String QUERY_PARAM_OP_STATS        = "opStats";
	public static final String QUERY_PARAM_DORMANT_OP_STAT = "dormantOpStat";
	public static final String QUERY_PARAM_DORMANT_OP_STATS= "dormantOpStats";
	public static final String QUERY_PARAM_REC_STAT        = "recStat";
	public static final String QUERY_PARAM_READ_FLAG       = "readFlag";
	public static final String QUERY_PARAM_REPLY_FLAG      = "replyFlag";
	public static final String QUERY_PARAM_PACKAGE_ID      = "packageId";
	public static final String QUERY_PARAM_PACKAGE_TYPE    = "packageType";
	public static final String QUERY_PARAM_FILE_NO         = "fileNo";
	public static final String QUERY_PARAM_TAX_OFFICE      = "taxOffice";
	public static final String QUERY_PARAM_TAX_OFFICE_CODE = "taxOfficeCode";
	public static final String QUERY_PARAM_DIST_TYPE       = "distType";
	public static final String QUERY_PARAM_REQUEST_OID     = "requestOid";
	public static final String QUERY_PARAM_REQUEST_OID_LIST= "requestOidList";
	public static final String QUERY_PARAM_SOURCE          = "source";
	public static final String QUERY_PARAM_REFERENCE       = "reference";
	public static final String QUERY_PARAM_MEMBER_OID      = "memberoid";
	public static final String QUERY_PARAM_DIST_LIST_OID   = "distListOid";
	public static final String QUERY_PARAM_PROCESS_OID     = "processOid";
	public static final String QUERY_PARAM_PROCESS_TYPE    = "processType";
	public static final String QUERY_PARAM_MBR_ID          = "mbrId";
	public static final String QUERY_PARAM_MBR_ACC_NO      = "mbrAccNo";
	public static final String QUERY_PARAM_ISIN            = "isin";
	public static final String QUERY_PARAM_ADD_DEF_CODE    = "addDefCode";
	public static final String QUERY_PARAM_RESPONSE_OID    = "responseOid";
	public static final String QUERY_PARAM_FAILED_OID_LIST = "failedOidList";
	public static final String QUERY_PARAM_DOC_OP_STAT     = "docOpStat";
	
	public static final String QUERY_STATEMENT_FROM        = " from ";
	public static final String QUERY_STATEMENT_DELETE      = "delete from ";
	
	public static final List<String> CANCEL_DEAD_STATE_LIST = Collections.unmodifiableList(Arrays.asList(
	        RequestStatusCode.KAYIT_YARATILMA_ASAMASINDA.getDbValue(),
	        RequestStatusCode.YATIRIMCI_YOK.getDbValue(),
	        RequestStatusCode.HESAP_YOK.getDbValue(),
	        RequestStatusCode.BAKIYE_YOK.getDbValue(),
	        RequestStatusCode.MUTABAKAT_SONRASI_BAKIYE_YOK.getDbValue(),
	        RequestStatusCode.CEVAP_HAZIRLARKEN_BAKIYE_YOK.getDbValue()));
	
}