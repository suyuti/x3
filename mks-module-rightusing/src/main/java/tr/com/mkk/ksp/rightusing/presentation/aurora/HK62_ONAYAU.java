package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;

/**
 * @owner ebitik
 */
public class HK62_ONAYAU extends AuroraScreenUI {

	/**
	 * AURORA SERVICE NAME : MKK_HK62ONAY_GET_REQUEST_ENTRY_LIST
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK62ONAY_GET_REQUEST_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK62ONAY_GET_REQUEST_ENTRY_LIST)
 public static CSBag getDivDistRequestEntryList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		/** Bir sayfada olması gereken satır sayısı */
		int pagingPer = 100;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		try {
			/** Ekrandan ilgili parametreler alınır. */
			String mbrId = inBag.get("MBR_ID").toString();
			String accNo1 = inBag.get("ACCOUNT_NO1").toString();
			String accNo2 = inBag.get("ACCOUNT_NO2").toString();
			String subAccCode = inBag.get("SUB_ACCOUNT").toString();
			String isin = inBag.get("ISIN").toString();
			String mbrIdOid = null;
			SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (mbrIdOidSP.existsKey("MBR_OID"))
				mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();

			/** Hesap no ile subaccount arasındaki ilişki kontrolu */
			if (("".equals(subAccCode) && ("".equals(accNo1) || "".equals(accNo2)))) {
				ExceptionHandler.throwCSException(" AltHesap veya Hesap No aralığı değerleri girilmelidir.");
			}
			/** Hesap no ile subaccount arasındaki ilişki kontrolu */
			if ((!"".equals(subAccCode) && ("".equals(accNo1) || "".equals(accNo2)))) {
				accNo1 = "";
				accNo2 = "";
			}

			/** Giriş durumunda kayıt var mı kontrolu yapılıyor */
			StringBuilder sb = new StringBuilder();
			sb.append(" SELECT * FROM (SELECT INNER.*, ROWNUM as RECORDNUM FROM ( ");// paging
																						// için
																						// ilk
																						// satır
			sb.append("select m.MBR_ID, aim.MBR_ACC_NO, sa.SUB_ACC_CODE, isin.ISIN, sad.ADD_DEF_CODE, edp.AMOUNT, edp.OBJID ");
			sb.append("from SEC_RU_EARLY_DIVIDEND_PAYMENTS edp, ACCS_IN_MBRS aim, SUB_ACCOUNTS sa, ");
			sb.append("MEMBERS m, ISINS isin, ISINS_MICS im, SEC_ADDITIONAL_DEFS sad ");
			sb.append("where ");
			sb.append("sad.OBJID = edp.OLD_ADD_DEF_OID and ");
			sb.append("m.OBJID = edp.MBR_ID_OID and ");
			sb.append("edp.MBR_ID_OID = ");
			sb.append("? and ");
			sb.append("edp.ISIN_MIC_OID = im.OBJID and ");
			sb.append("im.ISIN_OID = isin.OBJID and ");
			sb.append("isin.ISIN = ");
			sb.append("? and ");
			sb.append("edp.OP_STAT = 'GR' and ");
			sb.append("edp.OP_TYPE = 'DE' and ");
			sb.append("edp.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID AND ");
			sb.append("edp.RECORD_STATUS = 'A' and ");
			sb.append("aim.RECORD_STATUS = 'A' and ");
			sb.append("sa.RECORD_STATUS = 'A' and ");
			sb.append("m.RECORD_STATUS = 'A' and ");
			sb.append("isin.RECORD_STATUS = 'A' and ");
			sb.append("im.RECORD_STATUS = 'A' and ");
			sb.append("sad.RECORD_STATUS = 'A' ");
			if (!"".equals(accNo1) && !"".equals(accNo2)) {
				sb.append("and aim.MBR_ACC_NO between ");
				sb.append("? and ");
				sb.append("? ");
			}
			sb.append(" and edp.SUB_ACC_OID = sa.OBJID ");
			if (!"".equals(subAccCode)) {
				sb.append("and sa.SUB_ACC_CODE = ");
				sb.append("? ");
			}
			/** Paging için son satır. */
			sb.append(" ) INNER ) WRAPPED WHERE WRAPPED.RECORDNUM BETWEEN (( ? - 1) * ? + 1) AND (( ? - 1 ) * ? + ? )");

			/** Veritabanı bağlantıları sağlanır. */
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sb.toString());
			int index = 0;
			stmt.setString(++index, mbrIdOid);
			stmt.setString(++index, isin);
			if (!"".equals(accNo1) && !"".equals(accNo2)) {
				stmt.setString(++index, accNo1);
				stmt.setString(++index, accNo2);
			}
			if (!"".equals(subAccCode))
				stmt.setString(++index, subAccCode);

			stmt.setInt(++index, pageNumber);
			stmt.setInt(++index, pagingPer);
			stmt.setInt(++index, pageNumber);
			stmt.setInt(++index, pagingPer);
			stmt.setInt(++index, pagingPer);
			result = stmt.executeQuery();
			int i = 0;
			while (result.next()) {
				i++;
				outBag.put("TABLE", i, "MBR_ID", result.getString(1));
				outBag.put("TABLE", i, "ACCOUNT", result.getString(2));
				outBag.put("TABLE", i, "SUB_ACC_CODE", result.getString(3));
				outBag.put("TABLE", i, "ISIN", result.getString(4));
				outBag.put("TABLE", i, "ADD_DEF_CODE", result.getString(5));
				outBag.put("TABLE", i, "BALANCE", result.getString(6));
				outBag.put("TABLE", i, "EDP_OBJID", result.getString(7));
			}
			/**
			 * Ekranda satır sayısı kontrolu yapabilmek için ROW_COUNT yollanır.
			 */
			outBag.put("ROW_COUNT", String.valueOf(i));

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return outBag;
	}

	/**
	 * AURORA SERVICE NAME : MKK_HK62ONAY_GET_REQUEST_ENTRY_LIST
	 * 
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK62ONAY_APPROVE_REQUEST_ENTRY_LIST)
 public static CSBag approveDivDistRequestEntry(CSBag inBag) throws CSException, KSPException {

		SP sp = new SP();
		CSBag outBag = new CSBag();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		String screenMessage = "";
		try {

			/** mesajlaşma yapılıyor. */
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK62_ADD_APPROVE);

			sp.putAll(spOut);

			/**
			 * HK62 giriş ekranındaki tablodan seçilmiş satır sayısınca dönülür.
			 */
			for (i = 0; i < inBag.getSize("TABLE"); ++i) {

				/** Geçerli satırlar için işlemler yapılıyor. */
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")
						&& Integer.parseInt(inBag.get("ROW_COUNT").toString()) > i) {
					acceptableRecord = true;
					try {
						/** Servise Gönderilecek parametreler set ediliyor. */
						sp.setServiceName(MksServiceEnum.HK62ONAY_ADD_DIV_PAYMENT);
						sp.put("REF_NO", inBag.get("REF_NO").toString());
						sp.put("UYE", inBag.get("TABLE", i, "MBR_ID").toString());
						sp.put("HESAP", inBag.get("TABLE", i, "ACCOUNT").toString());
						sp.put("ALT_HESAP", inBag.get("TABLE", i, "SUB_ACC_CODE").toString());
						sp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						sp.put("EK_TANIM", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
						sp.put("TALEP_ADEDI", inBag.get("TABLE", i, "BALANCE").toString());
						sp.put("EDPOBJID", inBag.get("TABLE", i, "EDP_OBJID").toString());
						sp.put("ORDER_INDEX", 0);
						ServiceExecuter.executeInNewTx(sp);
						/**
						 * İşlenmekte olan satır başarıyla tamamlanırsa ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n";
					}
					catch (Exception cse) {
						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satırda hata :" + cse.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}
			/** İşlenmiş en az bir kayıt bile varsa olumlu cevap dönülür */
			if (acceptableRecord) {
				screenMessage = "İşleminiz " + sp.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir."
						+ "\n"
						+ screenMessage;
			}
			/** Hiç Bir Kayıt işlenememişse */
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
		}
		catch (Exception cse) {
			/** Satırlardan kaynaklanmayan hatalar buradan fırlatılır. */
			ExceptionHandler.throwCSException(cse);
		}
		/** İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir. */
		if (!errorMessage) {
			/** Hiç hatalı mesaj yoksa info message popup çıkar. */
			createSuccessScreenMessage(outBag, sp.getAsString("MESSAGE_ID"), screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;
	}

	/**
	 * AURORA SERVICE NAME : MKK_HK62IPTAL_GET_REQUEST_ENTRY_LIST
	 * 
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK62IPTAL_GET_REQUEST_ENTRY_LIST)
 public static CSBag refuseDivDistRequestEntry(CSBag inBag) throws CSException, KSPException {

		SP sp = new SP();
		CSBag outBag = new CSBag();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		String screenMessage = "";
		try {

			/** mesajlaşma yapılıyor. */
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK62_ADD_CANCEL);

			sp.putAll(spOut);

			StringBuilder sb = new StringBuilder(screenMessage);
			/**
			 * HK62 giriş ekranındaki tablodan seçilmiş satır sayısınca dönülür.
			 */
			for (i = 0; i < inBag.getSize("TABLE"); ++i) {
				/** Geçerli satırlar için işlemler yapılıyor. */
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")
						&& Integer.parseInt(inBag.get("ROW_COUNT").toString()) > i) {
					acceptableRecord = true;
					try {
						/** Servise Gönderilecek parametreler set ediliyor. */
						sp.setServiceName(MksServiceEnum.HK62IPTAL_ADD_DIV_PAYMENT);
						sp.put("REF_NO", inBag.get("REF_NO").toString());
						sp.put("EDPOBJID", inBag.get("TABLE", i, "EDP_OBJID").toString());
						sp.put("ORDER_INDEX", 0);
						ServiceExecuter.executeInNewTx(sp);/**
															 * İşlenmekte olan satır başarıyla tamamlanırsa ekran mesajına append edilir.
															 */
						sb.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception cse) {
						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						sb.append(String.valueOf(i + 1) + ". satırda hata :" + cse.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}
			/** İşlenmiş en az bir kayıt bile varsa olumlu cevap dönülür */
			if (acceptableRecord) {
				screenMessage = "İşleminiz " + sp.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir."
						+ "\n"
						+ sb.toString();
			}
			/** Hiç Bir Kayıt işlenememişse */
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
		}
		catch (Exception cse) {
			/** Satırlardan kaynaklanmayan hatalar buradan fırlatılır. */
			ExceptionHandler.throwCSException(cse);
		}
		/** İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir. */
		if (!errorMessage) {
			/** Hiç hatalı mesaj yoksa info message popup çıkar. */
			createSuccessScreenMessage(outBag, sp.getAsString("MESSAGE_ID"), screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;
	}

}
