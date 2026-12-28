package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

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

public class HK62AU extends AuroraScreenUI {
	// MKK_HK62_GET_REQUEST_ENTRY_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK62_GET_REQUEST_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK62_GET_REQUEST_ENTRY_LIST)
 public static CSBag getDivDistRequestEntryList(CSBag inBag)
			throws CSException {

		CSBag outBag = null;
		try {
			/** Ekrandan gelen sayfa değeri parametresi alınır. */
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();

			/** Sql sorgumuz hazırlanır. */
			StringBuilder sqlBuf = prepareSQL(inBag);
			/** Ekrana sayfayı gönderelim. */
			outBag = getPage(sqlBuf, pageNumber, inBag);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK62_ADD_REQUEST_ENTRY)
 public static CSBag addDivDistRequestEntry(CSBag inBag) throws CSException, KSPException {

		SP sp = new SP();
		CSBag outBag = new CSBag();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		String screenMessage = "";
		try {

			/** mesajlaşma yapılıyor. */
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK62_ADD_ENTER);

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
						sp.setServiceName(MksServiceEnum.HK62_ADD_DIV_PAYMENT);
						sp.put("REF_NO", inBag.get("REF_NO").toString());
						sp.put("UYE", inBag.get("TABLE", i, "MBR_ID").toString());
						sp.put("HESAP", inBag.get("TABLE", i, "ACCOUNT").toString());
						sp.put("ALT_HESAP", inBag.get("TABLE", i, "SUB_ACC_CODE").toString());
						sp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						sp.put("EK_TANIM", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
						sp.put("ISIN_MIC_OID", inBag.get("TABLE", i, "ISIN_MIC_OID").toString());
						sp.put("CANCEL_AMOUNT", inBag.get("TABLE", i, "DEMAND_AMOUNT").toString());
						sp.put("LIST_OID", inBag.get("TABLE", i, "LIST_OID").toString());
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
		/**
		 * İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir.Eğer hiç hatalı mesaj yoksa info popup çıkar. bir hata bile varsa error message popup çıkar.
		 */
		if (!errorMessage) {
			createSuccessScreenMessage(outBag, sp.getAsString("MESSAGE_ID"), screenMessage);

		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;
	}

	/**
	 * SQL hazırlayan methodumuz.
	 */
	private static StringBuilder prepareSQL(CSBag inBag) throws CSException {

		StringBuilder sb = new StringBuilder();
		try {
			String accNo1 = inBag.get("ACCOUNT_NO1").toString();
			String accNo2 = inBag.get("ACCOUNT_NO2").toString();
			String subAccCode = inBag.get("SUB_ACCOUNT").toString();

			/** Hesap no ile subaccount arasındaki ilişki kontrolu */
			if (("".equals(subAccCode) && ("".equals(accNo1) || "".equals(accNo2)))) {
				ExceptionHandler.throwCSException(" AltHesap veya Hesap No aralığı değerleri girilmelidir.");
			}
			/** Hesap no ile subaccount arasındaki ilişki kontrolu */
			if ((!"".equals(subAccCode) && ("".equals(accNo1) || "".equals(accNo2)))) {
				accNo1 = "";
				accNo2 = "";
			}
			/**
			 * Hem hesap Aralığı hem de altHesap girilmişse Üç farklı althesap grubu için üç farklı sorgu hazırlanır.
			 */
			if ("SERB".equals(subAccCode) || "HAPS".equals(subAccCode)
					|| "YBLK".equals(subAccCode) || "".equals(subAccCode)) {

				sb.append("select m.MBR_ID, aim.MBR_ACC_NO, sa.SUB_ACC_CODE, isin.ISIN, sad.ADD_DEF_CODE, balance.BALANCE, ");
				sb.append("'', im.OBJID ");
				sb.append("from BALANCES balance, ISINS isin, ");
				sb.append("SEC_ADDITIONAL_DEFS sad, ACCS_IN_MBRS aim, SUB_ACCOUNTS sa, MEMBERS m, ");
				sb.append("ISINS_MICS im ");
				sb.append("where ");
				sb.append("balance.IS_LAST = 'E' and ");
				sb.append("balance.BALANCE > 0 and ");
				sb.append("balance.ADD_DEF_CODE_OID = sad.OBJID and ");
				sb.append(" (sad.ADD_DEF_CODE = 'A' or sad.ADD_DEF_CODE like 'AX%') and ");
				sb.append("balance.ISIN_MIC_OID = im.OBJID and ");
				sb.append("im.ISIN_OID = isin.OBJID and ");
				sb.append("isin.ISIN = ? and ");
				sb.append("balance.MBR_ID_OID = m.OBJID and ");
				sb.append("m.MBR_ID = ? and ");
				sb.append("balance.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID and ");
				sb.append("im.RECORD_STATUS = 'A' and ");
				sb.append("isin.RECORD_STATUS = 'A' and ");
				sb.append("sad.RECORD_STATUS = 'A' and ");
				sb.append("aim.RECORD_STATUS = 'A' and ");
				sb.append("sa.RECORD_STATUS = 'A' and ");
				sb.append("m.RECORD_STATUS = 'A' ");
				if (!"".equals(accNo1) && !"".equals(accNo2)) {
					sb.append("and aim.MBR_ACC_NO between ? and ? ");
				}
				sb.append(" and balance.SUB_ACC_CODE_OID = sa.OBJID ");
				if ("".equals(subAccCode)) {
					sb.append("and sa.SUB_ACC_CODE in ( 'SERB','YBLK','HAPS') ");
				}
				else {
					sb.append("and sa.SUB_ACC_CODE =  ? ");
				}
			}
			if ("".equals(subAccCode))
				sb.append(" UNION ALL ");

			if ("RHNA".equals(subAccCode) || "RHNV".equals(subAccCode)
					|| "".equals(subAccCode)) {
				sb.append("select m.MBR_ID, aim.MBR_ACC_NO, sa.SUB_ACC_CODE, isin.ISIN, sad.ADD_DEF_CODE, balance.PL_BALANCE, ");
				sb.append("balance.PL_OID, im.OBJID ");
				sb.append("from PL_BALANCE balance, ISINS_MICS im, ISINS isin, ");
				sb.append("SEC_ADDITIONAL_DEFS sad, ACCS_IN_MBRS aim, SUB_ACCOUNTS sa, MEMBERS m, PL_LIST pl ");
				sb.append("where ");
				sb.append("balance.ADD_DEF_CODE_OID = sad.OBJID and ");
				sb.append(" (sad.ADD_DEF_CODE = 'A' or sad.ADD_DEF_CODE like 'AX%') and ");
				sb.append("balance.ISIN_MIC_OID = im.OBJID and ");
				sb.append("im.ISIN_OID = isin.OBJID and ");
				sb.append("balance.PL_BALANCE > 0 and ");
				sb.append("isin.ISIN = ? and ");
				sb.append("balance.PL_OID = pl.OBJID and ");
				sb.append("pl.RCV_MBR_ID_OID = m.OBJID and ");
				sb.append("m.MBR_ID = ? and ");
				sb.append("pl.RCV_ACC_ID_OID = aim.CSD_ACC_ID_OID and ");
				sb.append("balance.RECORD_STATUS = 'A' and ");
				sb.append("im.RECORD_STATUS = 'A' and ");
				sb.append("isin.RECORD_STATUS = 'A' and ");
				sb.append("pl.RECORD_STATUS = 'A' and ");
				sb.append("sad.RECORD_STATUS = 'A' and ");
				sb.append("aim.RECORD_STATUS = 'A' and ");
				sb.append("sa.RECORD_STATUS = 'A' and ");
				sb.append("m.RECORD_STATUS = 'A' ");
				if (!"".equals(accNo1) && !"".equals(accNo2)) {
					sb.append("and aim.MBR_ACC_NO between ? and ?");
				}
				sb.append(" and pl.RCV_SUBACC_NO_OID = sa.OBJID ");
				if ("".equals(subAccCode)) {
					sb.append("and sa.SUB_ACC_CODE in ( 'RHNA','RHNV') ");
				}
				else {
					sb.append("and sa.SUB_ACC_CODE =  ? ");

				}
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}
		return sb;
	}

	/**
	 * Verilen query ve sayfa numarasına göre CSBage değerleri set edip döner
	 * 
	 * @throws KSPException
	 */
	private static CSBag getPage(StringBuilder sqlBuf, int pageNumber, CSBag inBag) throws KSPException {
		CSBag outBag = new CSBag();

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		StringBuilder buffer = new StringBuilder();

		int pagingPer = 100;
		int i = 0;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			buffer.append(" SELECT * FROM (SELECT INNER.*, ROWNUM as RECORDNUM FROM ( ");
			buffer.append(sqlBuf);
			buffer.append(" ) INNER ) WRAPPED WHERE WRAPPED.RECORDNUM BETWEEN ((" + pageNumber + "-1)*" + pagingPer + "+1) AND ((" + pageNumber
					+ "-1)*" + pagingPer + "+" + pagingPer + ")");
			stmt = conn.prepareStatement(buffer.toString());

			String accNo1 = inBag.get("ACCOUNT_NO1").toString();
			String accNo2 = inBag.get("ACCOUNT_NO2").toString();
			String subAccCode = inBag.get("SUB_ACCOUNT").toString();

			stmt.setString(1, inBag.get("ISIN").toString());
			stmt.setString(2, inBag.get("MBR_ID").toString());
			if (!"".equals(accNo1) && !"".equals(accNo2)) {
				stmt.setString(3, inBag.get("ACCOUNT_NO1").toString());
				stmt.setString(4, inBag.get("ACCOUNT_NO2").toString());
			}
			if (StringUtils.isNotBlank(subAccCode)) {
				stmt.setString(5, inBag.get("SUB_ACCOUNT").toString());
			}
			else {
				stmt.setString(5, inBag.get("ISIN").toString());
				stmt.setString(6, inBag.get("MBR_ID").toString());
				stmt.setString(7, inBag.get("ACCOUNT_NO1").toString());
				stmt.setString(8, inBag.get("ACCOUNT_NO2").toString());
			}
			result = stmt.executeQuery();

			while (result.next()) {
				i++;
				outBag.put("TABLE", i, "MBR_ID", result.getString(1));
				outBag.put("TABLE", i, "ACCOUNT", result.getString(2));
				outBag.put("TABLE", i, "SUB_ACC_CODE", result.getString(3));
				outBag.put("TABLE", i, "ISIN", result.getString(4));
				outBag.put("TABLE", i, "ADD_DEF_CODE", result.getString(5));
				outBag.put("TABLE", i, "BALANCE", result.getString(6));
				outBag.put("TABLE", i, "LIST_OID", result.getString(7));
				outBag.put("TABLE", i, "ISIN_MIC_OID", result.getString(8));
			}
			outBag.put("ROW_COUNT", String.valueOf(i));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return outBag;
	}

}
