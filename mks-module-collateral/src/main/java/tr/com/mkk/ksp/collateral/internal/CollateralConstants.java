package tr.com.mkk.ksp.collateral.internal;

/**
 * Rehin Teminat ile ilgili sabitleri tanımlar.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class CollateralConstants {
	
	private CollateralConstants() {}

	// CSV PURPOSE
	public static final String RT10_PURPOSE_NEW_ENTRY_CSV        = "NEW_PL_CSV";
	public static final String RT10_PURPOSE_PL_ENTRY_OR_EXIT_CSV = "NEW_PL_ENTRY_OR_EXIT_CSV";

	// RT10 PURPOSE
	public static final String RT10_PURPOSE_CREATE_NEW_ENTRY     = "NEW_PL";
	public static final String RT10_PURPOSE_CREATE_NEW_ENTRY_TVS = "NEW_PL_TVS";

	// RT11 PURPOSE
	public static final String RT11_PURPOSE_CANCEL = "CANCEL_PL_ACCEPTED";

	// RT12 PURPOSE GROUP
	public static final String RT12_PURPOSE_APPROVE     = "APPROVE_PL";
	public static final String RT12_PURPOSE_APPROVE_TVS = "APPROVE_PL_TVS";
	public static final String RT12_PURPOSE_CANCEL      = "CANCEL_PL";
	public static final String RT12_PURPOSE_CORRECTION  = "NEW_PL_FIRST_CORRECTION";

	// RT14 PURPOSE GROUP
	public static final String RT14_PURPOSE_FIRST_ACCEPT     = "FIRST_ACCEPT_PL";
	public static final String RT14_PURPOSE_FIRST_ACCEPT_TVS = "FIRST_ACCEPT_PL_TVS";
	public static final String RT14_PURPOSE_FIRST_REFUSE     = "FIRST_REFUSE_PL";

	// RT16 PURPOSE GROUP
	public static final String RT16_PURPOSE_ACCEPT     = "ACCEPT_PL";
	public static final String RT16_PURPOSE_ACCEPT_TVS = "ACCEPT_PL_TVS";
	public static final String RT16_PURPOSE_REFUSE     = "REFUSE_PL";
	public static final String RT16_PURPOSE_CORRECTION = "NEW_PL_FINAL_CORRECTION";

	// RT20 PURPOSE GROUP
	public static final String RT20_PURPOSE_EXIT_ENTRY     = "NEW_EXIT_PL_ENTRY";
	public static final String RT20_PURPOSE_EXIT_ENTRY_TVS = "NEW_EXIT_PL_ENTRY_TVS";


	// RT22 PURPOSE GROUP
	public static final String RT22_PURPOSE_APPROVE       = "APPROVE_EXIT_PL";
	public static final String RT22_PURPOSE_APPROVE_TVS   = "APPROVE_EXIT_PL_TVS";
	public static final String RT22_DISTRESS_MAIL_PURPOSE = "APPROVE_EXIT_PL_DISTRESS_NOTIF";
	public static final String RT22_PURPOSE_CANCEL        = "CANCEL_EXIT_PL";
	public static final String RT22_PURPOSE_CORRECTION    = "EXIT_PL_FIRST_CORRECTION";

	// RT24 PURPOSE GROUP
	public static final String RT24_DISTRESS_MAIL_PURPOSE    = "FIRST_ACCEPT_EXIT_PL_DISTRESS_NOTIF";
	public static final String RT24_PURPOSE_FIRST_ACCEPT     = "FIRST_ACCEPT_EXIT_PL";
	public static final String RT24_PURPOSE_FIRST_ACCEPT_TVS = "FIRST_ACCEPT_EXIT_PL_TVS";
	public static final String RT24_PURPOSE_FIRST_REFUSE     = "FIRST_REFUSE_EXIT_PL";

	// RT26 PURPOSE GROUP
	public static final String RT26_DISTRESS_MAIL_PURPOSE = "ACCEPT_EXIT_PL_DISTRESS_NOTIF";
	public static final String RT26_PURPOSE_ACCEPT        = "ACCEPT_EXIT_PL";
	public static final String RT26_PURPOSE_ACCEPT_TVS    = "ACCEPT_EXIT_PL_TVS";
	public static final String RT26_PURPOSE_REFUSE        = "REFUSE_EXIT_PL";
	public static final String RT26_PURPOSE_CORRECTION    = "EXIT_PL_FINAL_CORRECTION";

	// RT30 PURPOSE GROUP
	public static final String RT30_PURPOSE_EXIT_ENTRY = "NEW_EXIT_DISTRESS_PL_ENTRY";

	// RT40 PUPOSE GROUP
	public static final String RT40_PURPOSE_SELL_ENTRY = "NEW_SELL_PL";

	// RT42 PURPOSE GROUP
	public static final String RT42_PURPOSE_APPROVE = "APPROVE_SELL_PL";
	public static final String RT42_PURPOSE_CANCEL  = "CANCEL_SELL_PL";

	// RT44 PURPOSE GROUP
	public static final String RT44_PURPOSE_SOLD_CANCEL = "ENTRY_SOLD_CANCEL";

	// RT46 PURPOSE GROUP
	public static final String RT46_PURPOSE_ACCEPT = "ACCEPT_SOLD_CANCEL";
	public static final String RT46_PURPOSE_REFUSE = "REFUSE_SOLD_CANCEL";

	// RT48 purpose GROUP
	public static final String RT48_PURPOSE = "PL_TRANSFER_RESPONSE";
	public static final String RT50_PURPOSE = "PL_BACK_UP_TRANSFER_RESPONSE";
	public static final String RT48_INTERNAL_TRANSFER_OF_COLLATERAL = "REQUEST_INTERNAL_TRANSFER_OF_COLLATERAL";
	public static final String RT50_REQUEST_BACKUP_MBR_TRANSFER_OF_COLLATERAL = "REQUEST_BACKUP_MBR_TRANSFER_OF_COLLATERAL";
	public static final String PURPOSE_APPROVE_TYPE = "NewPlApprovedOrder";
	public static final String PURPOSE_CANCEL_TYPE = "NewPlCancelledOrder";
	public static final String PURPOSE_CORRECTION_TYPE = "NewPlCorrectionOrder";

	// RT72 PURPOSE
	public static final String RT72_PURPOSE_PROCESS_INV_APPROVEMENTS = "XB_RT72_PROCESS_INV_APPROVEMENTS";

	public static final int LOCK_RETRY_COUNT = 100;

	public static final int LOCK_RETRY_TIMEOUT = 100;

	public static final String LBL_MKK_INST_MSG_OID = "MKK_INST_MSG_OID";

	public static final String LBL_MKK_INST_SEQ_NO = "MKK_INST_SEQ_NO";

	public static final String LBL_MKK_INST_CANCEL_OID = "MKK_INST_CANCEL_OID";

	public static final String LBL_MKK_INST_CANCEL_TYPE = "MKK_INST_CANCEL_TYPE";

	public static final String LBL_MKK_INST_MSG_ID_OID = "MKK_INST_MSG_ID_OID";

	public static final String ERRDESC_TM260 = "Talimat kodu TALIMATLAR listesinde tanımlı olmalıdır";

	public static final String G_FLAG = "G";

	public static final String C_FLAG = "C";

	// ALT-ART REHIN
	public static final String PURPOSE_RT74_ALT_ART_REHIN_GIRIS             = "RT74_ALT_ART_REHIN_GIRIS";
	public static final String PURPOSE_RT76_ALT_ART_REHIN_ONAY              = "RT76_ALT_ART_REHIN_ONAY";
	public static final String PURPOSE_RT76_ALT_ART_REHIN_KABUL_GIRIS       = "RT76_ALT_ART_REHIN_KABUL_GIRIS";
	public static final String PURPOSE_RT76_ALT_ART_REHIN_KABUL_ONAY        = "RT76_ALT_ART_REHIN_KABUL_ONAY";
	public static final String PURPOSE_RT78_ALT_ART_REHIN_CIKIS             = "RT78_ALT_ART_REHIN_CIKIS";
	public static final String PURPOSE_RT80_ALT_ART_REHIN_CIKIS_ONAY        = "RT80_ALT_ART_REHIN_CIKIS_ONAY";
	public static final String PURPOSE_RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS = "RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS";
	public static final String PURPOSE_RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY  = "RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY";

	public static final String RT_GIRIS        = "G";
	public static final String RT_CIKIS        = "C";
	public static final String HACIZ_CIKIS     = "HC";
	public static final String REHIN_CIKIS     = "RH";
	public static final String GIRIS           = "GR";
	public static final String ONAY            = "ON";
	public static final String IPTAL           = "IP";
	public static final String ILK_KABUL       = "KG";
	public static final String ILK_RED         = "RG";
	public static final String KABUL_ONAY      = "KO";
	public static final String RED_ONAY        = "RO";
	public static final String ONAY_IPTAL      = "OI";
	public static final String ONAY_DUZELTME   = "DZ";
	public static final String KABUL_DUZELTME  = "DG";
	public static final String BAKIYE_BEKLEYEN = "BB";

	public static final String PL_EXIT_FLAG_Y = "Y";

	public static final String PL_DOR_ACC_GR = "GR";
	public static final String PL_DOR_ACC_IP = "IP";

	public static final String INV_APPR_OP_STAT_DECLINE = "YR";
	public static final String INV_APPR_OP_STAT_APPROVED = "ON";
	public static final String INV_APPR_OP_STAT_SUCCEED = "OK";
	public static final String INV_APPR_OP_STAT_DECLINE_SUCCEED = "RO";
	public static final String INV_APPR_OP_STAT_DECLINED = "RD";

	// TRANS REASON
	public static final String HACIZLI_RT_CIKIS = "HACIZLI RT CIKIS";
	// ALT ART REHIN FLAG
	public static final String ALT_FLAG = "L";
	public static final String ART_FLAG = "R";

	public static final String PL_TYPE_ALT_GIRIS = "LG";
	public static final String PL_TYPE_ALT_CIKIS = "LC";
	public static final String PL_TYPE_ART_GIRIS = "RG";
	public static final String PL_TYPE_ART_CIKIS = "RC";

	public static final String E_SGK_HACIZ_KARARI_DHA_KOD = "9";

	public static final String NEXT_PAGE  = "NEXT";
	public static final String PREV_PAGE  = "PREV";
	public static final String FIRST_PAGE = "FIRST";
	public static final String LAST_PAGE  = "LAST";
	
	public static final String TEMINAT_DEVIR        = "TEMINAT_DEVIR";
	public static final String MSG_REF_NO_SAVE 		= " Referans Numarası ile Kaydedilmiştir ";
	public static final String MSG_EXIST_ERROR 		= " Alınan Hatalar: ";
	public static final String MSG_ORDER 			= " Emir: ";
	public static final String MSG_MESSAGE 			= " Mesajınız: ";
	public static final String MSG_ERROR_REASON 	= " Error Reason: ";
	public static final String MSG_CHECK_RETRY		= "Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz";
	public static final String MSG_CHECK_ITEM		= "İşlem Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz";
	
	public static final String RT82_MAX_ROW_COUNT		= "RT82_MAX_ROW_COUNT";
	public static final String RT82_PAGE_SIZE			= "RT82_PAGE_SIZE";
	public static final String RT82_SELECT_ALL_ALLOWED	= "RT82_SELECT_ALL_ALLOWED";

	public static final String RT_REQUEST_TYPE_UPDATE = "Update";
}
