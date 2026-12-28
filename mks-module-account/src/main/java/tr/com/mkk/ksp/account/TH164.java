package tr.com.mkk.ksp.account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.MessageFormat;
import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvPrintPwdFiles;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

@Component(name = MksComponent.Account)
public class TH164 {
	private static final String CSV_DELIMITER = "##";
	private static final String CSV_EXTENSION = ".txt";
	private static final String CSV_LINE_SEPARATOR = "\r\n";
	private static final String REPORT_CLASS = "TH164";
	private static final String MEKTUP_TIPI_SIFRE = "1";
	private static final String MEKTUP_TIPI_BIRLESTIRME = "2";
	private static final String MEKTUP_TIPI_UYE_BAKIYE = "3";
	private static final String MEKTUP_TIPI_BAKIYE = "4";

	/**
	 * <b>Servis adi: </b>TH164_PROCESS <br>
	 * <b>Amac: </b>TH164 MKK Gönderileri PTT Kurye Listesi Raporu <br>
	 * <b>Spec: </b>TH164 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25433621 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spIn ...
	 * @return ...
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCOUNT_PTT_KURYE_REPORT)
	public SP process(SP spIn) throws KSPException {
		String fileNamePrefix = "", tarih = "", fileName = "", musteriNo = "",
				agirlik = "", kargoTipi = "", ihtiraziKayit = "", gonAdi = "", gonAdresi = "", gonIl = "", gonIlce = "";
		Connection conn = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtCount = null;

		ResultSet result = null;
		ResultSet resultCount = null;

		String mektupTipi = "", empty = "";

		Session session = null;

		try {
			fileNamePrefix = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_FILENAME_PREFIX, "ptt_").getKeyValue();

			musteriNo = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_MUSTERI_NO, "123456").getKeyValue();
			agirlik = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_AGIRLIK, "20").getKeyValue();
			kargoTipi = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_KAGO_TIPI, "1").getKeyValue();
			ihtiraziKayit = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_IHTIRAZI_KAYIT, "0").getKeyValue();
			gonAdi = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_GON_ADI, "MERKEZİ KAYIT KURULUŞU A.Ş.").getKeyValue();
			gonAdresi = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_GON_ADRESI, "Reşitpaşa Mahallesi, Tuncay Artun Caddesi, Emirgan, Sarıyer 34467 İstanbul ")
					.getKeyValue();
			gonIl = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_GON_IL, "342").getKeyValue();
			gonIlce = CacheUtil.getGeneralParamByKeyCode(KSPConstants.TH164_GON_ILCE, "28").getKeyValue();

			tarih = MKKDateTimeUtil.formatAsMKKDateWithHourMinute();
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_SIFRE)) {
				pstmtCount = conn.prepareStatement(generateCountSQLString(MEKTUP_TIPI_SIFRE));
				pstmtCount.setString(1, "E");
				pstmtCount.setString(2, spIn.getAsString("BARKOD1"));
				pstmtCount.setString(3, spIn.getAsString("BARKOD2"));
			}
			else if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_BIRLESTIRME)) {
				pstmtCount = conn.prepareStatement(generateCountSQLString(MEKTUP_TIPI_BIRLESTIRME));
				pstmtCount.setString(1, "E");
				pstmtCount.setString(2, spIn.getAsString("BARKOD1"));
				pstmtCount.setString(3, spIn.getAsString("BARKOD2"));
			}
			else if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_UYE_BAKIYE)) {
				pstmtCount = conn.prepareStatement(generateCountSQLString(MEKTUP_TIPI_UYE_BAKIYE));
				pstmtCount.setString(1, spIn.getAsString("BARKOD1"));
				pstmtCount.setString(2, spIn.getAsString("BARKOD2"));
			}
			else if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_BAKIYE)) {
				pstmtCount = conn.prepareStatement(generateCountSQLString(MEKTUP_TIPI_BAKIYE));
				pstmtCount.setString(1, "Y");
				pstmtCount.setString(2, spIn.getAsString("BARKOD1"));
				pstmtCount.setString(3, spIn.getAsString("BARKOD2"));
			}
			else {
				throw new KSPException(ErrorConstants.TH972_errorCode, "Mektup tipi bulunamadı.");
			}

			resultCount = pstmtCount.executeQuery();

			int queryMaxResultCount = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(AccountConstants.TH164_COURIER_LIST_QUERY_MAX_RESULTCOUNT, "1000").getKeyValue());
			int queryResultCount = 0;

			while (resultCount.next()) {
				queryResultCount = resultCount.getInt(1);
			}

			if (queryResultCount > queryMaxResultCount) {
				throw new KSPException(ErrorConstants.TH971_errorCode, "Kayıt sayısı fazladır {0}",
						new String[] { Integer.toString(queryResultCount) });
			}

			if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_SIFRE)) {
				mektupTipi = "_SIFRE";
				pstmt = conn.prepareStatement(generateSQLString(MEKTUP_TIPI_SIFRE));
				pstmt.setString(1, "E");
				pstmt.setString(2, spIn.getAsString("BARKOD1"));
				pstmt.setString(3, spIn.getAsString("BARKOD2"));
			}
			else if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_BIRLESTIRME)) {
				mektupTipi = "_BIRLESTIRME";
				pstmt = conn.prepareStatement(generateSQLString(MEKTUP_TIPI_BIRLESTIRME));
				pstmt.setString(1, "E");
				pstmt.setString(2, spIn.getAsString("BARKOD1"));
				pstmt.setString(3, spIn.getAsString("BARKOD2"));
			}
			else if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_UYE_BAKIYE)) {
				mektupTipi = "_UYE_BAKIYE";
				pstmt = conn.prepareStatement(generateSQLString(MEKTUP_TIPI_UYE_BAKIYE));
				pstmt.setString(1, spIn.getAsString("BARKOD1"));
				pstmt.setString(2, spIn.getAsString("BARKOD2"));
			}
			else if (spIn.getAsString("MEKTUP_TIPI").equals(MEKTUP_TIPI_BAKIYE)) {
				mektupTipi = "_BAKIYE";
				pstmt = conn.prepareStatement(generateSQLString(MEKTUP_TIPI_BAKIYE));
				pstmt.setString(1, "Y");
				pstmt.setString(2, spIn.getAsString("BARKOD1"));
				pstmt.setString(3, spIn.getAsString("BARKOD2"));
			}
			else {
				throw new KSPException(ErrorConstants.TH972_errorCode, "Mektup tipi bulunamadı.");
			}

			result = pstmt.executeQuery();

			fileName = fileNamePrefix + tarih + mektupTipi + CSV_EXTENSION;
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(REPORT_CLASS);
			ArrayList reportFields = reportInfo.getReportFields();

			StringBuilder report = new StringBuilder();

			int columnSize = reportFields.size();
			int index = 0;
			int row = 1;
			while (result.next()) {
				index = 0;
				String column[] = new String[columnSize + 1];
				for (int j = 0; j < reportFields.size(); j++) {
					ReportField rf = (ReportField) reportFields.get(j);
					if ("MUSTERI_NO".equals(rf.getFieldName())) {
						column[index++] = musteriNo;
					}
					else if ("TARIH".equals(rf.getFieldName())) {
						column[index++] = tarih;
					}
					else if ("SIRA_NO".equals(rf.getFieldName())) {
						column[index++] = String.valueOf(row);
					}
					else if ("BARKOD_NUMARASI".equals(rf.getFieldName())) {
						if (result.getString(rf.getFieldName()) != null)
							column[index++] = createBarcode(result.getString(rf.getFieldName()));
						else
							column[index++] = "";
					}
					else if ("AGIRLIK".equals(rf.getFieldName())) {
						column[index++] = agirlik;
					}
					else if ("KARGO_TIPI".equals(rf.getFieldName())) {
						column[index++] = kargoTipi;
					}
					else if ("IHTIRAZI_KAYIT".equals(rf.getFieldName())) {
						column[index++] = ihtiraziKayit;
					}
					else if ("UCRET".equals(rf.getFieldName())) {
						column[index++] = empty;
					}
					else if ("EK_HIZMET".equals(rf.getFieldName())) {
						column[index++] = empty;
					}
					else if ("TEL_NO".equals(rf.getFieldName())) {
						column[index++] = empty;
					}
					else if ("DEGER".equals(rf.getFieldName())) {
						column[index++] = empty;
					}
					else if ("ODEMESART_DEGER".equals(rf.getFieldName())) {
						column[index++] = empty;
					}
					else if ("GONDERICI_ADI".equals(rf.getFieldName())) {
						column[index++] = gonAdi;
					}
					else if ("GON_ADRESI".equals(rf.getFieldName())) {
						column[index++] = gonAdresi;
					}
					else if ("GON_IL".equals(rf.getFieldName())) {
						column[index++] = gonIl;
					}
					else if ("GON_ILCE".equals(rf.getFieldName())) {
						column[index++] = gonIlce;
					}
					else if ("ALICI_ADI".equals(rf.getFieldName())) {
						if (result.getString(rf.getFieldName()) != null)
							column[index++] = result.getString(rf.getFieldName());
						else
							column[index++] = empty;
					}
					else if ("ALICI_ADRESI".equals(rf.getFieldName())) {
						if (result.getString(rf.getFieldName()) != null)
							column[index++] = result.getString(rf.getFieldName());
						else
							column[index++] = empty;
					}
					else if ("ALICI_IL".equals(rf.getFieldName())) {
						if (result.getString(rf.getFieldName()) != null)
							column[index++] = result.getString(rf.getFieldName());
						else
							column[index++] = empty;
					}
					else if ("ALICI_ILCE".equals(rf.getFieldName())) {
						if (result.getString(rf.getFieldName()) != null)
							column[index++] = result.getString(rf.getFieldName());
						else
							column[index++] = empty;
					}
					else if ("SMS_NUMARASI".equals(rf.getFieldName()) || "E_MAIL".equals(rf.getFieldName()) ||
							"ODEME_SEKLI".equals(rf.getFieldName()) || "UCRET_ODOME_MAKINESI_SIRA_NUMARASI".equals(rf.getFieldName()) ||
							"POSTA_CEKI".equals(rf.getFieldName()) || "EN".equals(rf.getFieldName()) || "BOY".equals(rf.getFieldName()) ||
							"YUKSEKLIK".equals(rf.getFieldName())) {
						column[index++] = empty;
					}
					else
						column[index++] = "";
				}

				column[index++] = "??";

				StringBuilder strFormat2 = new StringBuilder();

				if (column.length > 0)
					strFormat2.append("{0}");

				for (int iFormat = 1; iFormat < column.length; iFormat++) {
					strFormat2.append(CSV_DELIMITER);
					strFormat2.append("{" + iFormat + "}");
				}

				String strIcerik = MessageFormat.format(strFormat2.toString(), (Object[]) column);
				strIcerik += CSV_LINE_SEPARATOR;

				report.append(strIcerik);

				row++;
			}

			report.append("BITTI");
			
			FileUtil.writeTextToFile(fileName, report.toString(), null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName);

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mu from MbrUser mu where mu.mbrUsercode = :userCode");
			query.setParameter("userCode", spIn.getAsString("USER_CODE"));
			MbrUser mbrUser = (MbrUser) query.list().get(0);

			InvPrintPwdFiles invFile = new InvPrintPwdFiles();

			invFile.setFileName(fileName);

			invFile.setFileType("KURYE_LISTESI");
			invFile.setMbrUserCodeOid(mbrUser.getObjid());
			invFile.setPrintDate(new MKKDateTime(true).toDateString());
			session.save(invFile);
			session.flush();

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					spIn.getAsString("ORDER_INDEX"),
					spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("PURPOSE"),
					spIn.getAsString("SENDER_REFERENCE"),
					spIn.getAsString("SENDER_MEMBER"),
					spIn, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(resultCount);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(pstmtCount);
			JdbcUtil.close(conn);

		}
		return new SP();
	}

	public static String generateSQLString(String mektupTipi) throws Exception {
		StringBuilder strSql = new StringBuilder();

		if (mektupTipi.equals(MEKTUP_TIPI_SIFRE)) {
			strSql.append(" SELECT irpq.postal_barcode AS barkod_numarasi,");
			strSql.append(" DECODE (inv.first_name,");
			strSql.append(" NULL, NVL (inv.title, ''),");
			strSql.append(" inv.first_name || ' ' || inv.last_name)");
			strSql.append(" AS alici_adi,");
			strSql.append(" al.address1");
			strSql.append(" || ' '");
			strSql.append(" || al.address2");
			strSql.append(" || ' '");
			strSql.append(" || al.address3");
			strSql.append(" || ' '");
			strSql.append(" || al.ward");
			strSql.append(" || ' '");
			strSql.append(" || al.district");
			strSql.append(" || ' '");
			strSql.append(" || al.postal_code");
			strSql.append(" || ' '");
			strSql.append(" || c.county_desc");
			strSql.append(" || ' '");
			strSql.append(" || city.city_desc");
			strSql.append(" AS alici_adresi,");
			strSql.append(" SUBSTR (c.ptt_code, -2, 2) AS alici_ilce,");
			strSql.append(" SUBSTR (c.ptt_code, 1, LENGTH (c.ptt_code) - 2) AS alici_il");
			strSql.append(" FROM inv_reg_passwd_req irpq,");
			strSql.append(" investors inv,");
			strSql.append(" address_logs al,");
			strSql.append(" counties c,");
			strSql.append(" cities city");
			strSql.append(" WHERE     irpq.record_status = 'A'");
			strSql.append(" AND inv.record_status = 'A'");
			strSql.append(" AND al.record_status = 'A'");
			strSql.append(" AND c.record_status = 'A'");
			strSql.append(" AND city.record_status = 'A'");
			strSql.append(" AND irpq.registry_no_oid = inv.objid");
			strSql.append(" AND irpq.address_log_oid = al.objid");
			strSql.append(" AND al.country_code = 'TR'");
			strSql.append(" AND al.township = c.county_code");
			strSql.append(" AND city.objid = c.city_code_oid");
			strSql.append(" AND al.city_id_oid = city.objid");
			strSql.append(" and IRPQ.PWD_PRINT_STAT = ?");
			strSql.append(" and IRPQ.POSTAL_BARCODE between nvl(?, '0') and nvl(?,'9999999999999')");
			strSql.append(" order by 1 asc");
		}
		else if (mektupTipi.equals(MEKTUP_TIPI_BIRLESTIRME)) {
			strSql.append(" SELECT pmr.postal_barcode AS barkod_numarasi,");
			strSql.append(" DECODE (inv.first_name,");
			strSql.append(" NULL, NVL (inv.title, ''),");
			strSql.append(" inv.first_name || ' ' || inv.last_name)");
			strSql.append(" AS alici_adi,");
			strSql.append(" pmr.address AS alici_adresi,");
			strSql.append(" SUBSTR (c.ptt_code, -2, 2) AS alici_ilce,");
			strSql.append(" SUBSTR (c.ptt_code, 1, LENGTH (c.ptt_code) - 2) AS alici_il");
			strSql.append(" FROM print_merge_registry pmr, investors inv, counties c");
			strSql.append(" WHERE     pmr.record_status = 'A'");
			strSql.append(" AND inv.record_status = 'A'");
			strSql.append(" AND c.record_status = 'A'");
			strSql.append(" AND pmr.new_registry_no = inv.registry_no");
			strSql.append(" AND c.objid = pmr.county_code_oid");
			strSql.append(" and pmr.PRINT_STAT = ?");
			strSql.append(" and pmr.POSTAL_BARCODE between nvl(?, '0') and nvl(?, '9999999999999')");
			strSql.append(" order by 1 asc");
		}
		else if (mektupTipi.equals(MEKTUP_TIPI_UYE_BAKIYE)) {
			strSql.append(" SELECT pmb.postal_barcode AS barkod_numarasi,");
			strSql.append(" mbr.title AS alici_adi,");
			strSql.append(" pmb.address AS alici_adresi,");
			strSql.append(" SUBSTR (c.ptt_code, -2, 2) AS alici_ilce,");
			strSql.append(" SUBSTR (c.ptt_code, 1, LENGTH (c.ptt_code) - 2) AS alici_il");
			strSql.append(" FROM print_member_balances pmb, members mbr, counties c");
			strSql.append(" WHERE     pmb.record_status = 'A'");
			strSql.append(" AND mbr.record_status = 'A'");
			strSql.append(" AND c.record_status = 'A'");
			strSql.append(" AND pmb.mbr_id_oid = mbr.objid");
			strSql.append(" AND c.objid = pmb.county_code_oid");
			strSql.append(" and pmb.POSTAL_BARCODE between nvl(?, '0') and nvl(?, '9999999999999')");
			strSql.append(" order by 1 asc");
		}
		else if (mektupTipi.equals(MEKTUP_TIPI_BAKIYE)) {
			strSql.append(" SELECT asn.postal_barcode AS barkod_numarasi,");
			strSql.append(" DECODE (inv.first_name,");
			strSql.append(" NULL, NVL (inv.title, ''),");
			strSql.append(" inv.first_name || ' ' || inv.last_name)");
			strSql.append(" AS alici_adi,");
			strSql.append(" (SELECT    ias.address1");
			strSql.append(" || ' '");
			strSql.append(" || ias.address2");
			strSql.append(" || ' '");
			strSql.append(" || ias.address3");
			strSql.append(" || ' '");
			strSql.append(" || ias.ward");
			strSql.append(" || ' '");
			strSql.append(" || ias.district");
			strSql.append(" || ' '");
			strSql.append(" || ias.postal_code");
			strSql.append(" || ' '");
			strSql.append(" || ias.county_desc");
			strSql.append(" || ' '");
			strSql.append(" || ias.city_desc");
			strSql.append(" FROM inv_account_stat ias");
			strSql.append(" WHERE     ias.record_status = 'A'");
			strSql.append(" AND ias.inv_reg_oid = asn.registry_no_oid");
			strSql.append(" AND ias.postal_barcode = asn.postal_barcode");
			strSql.append(" AND ROWNUM = '1')");
			strSql.append(" AS alici_adresi,");
			strSql.append(" (SELECT SUBSTR (c.ptt_code, -2, 2)");
			strSql.append(" FROM inv_account_stat ias, counties c, cities city");
			strSql.append(" WHERE     ias.record_status = 'A'");
			strSql.append(" AND c.record_status = 'A'");
			strSql.append(" AND city.record_status = 'A'");
			strSql.append(" AND ias.inv_reg_oid = asn.registry_no_oid");
			strSql.append(" AND ias.postal_barcode = asn.postal_barcode");
			strSql.append(" AND ias.city_desc = city.city_desc");
			strSql.append(" AND ias.county_desc = c.county_desc");
			strSql.append(" AND c.city_code_oid = city.objid");
			strSql.append(" AND ROWNUM = '1')");
			strSql.append(" alici_ilce,");
			strSql.append(" (SELECT SUBSTR (c.ptt_code, 1, LENGTH (c.ptt_code) - 2)");
			strSql.append(" FROM inv_account_stat ias, counties c, cities city");
			strSql.append(" WHERE     ias.record_status = 'A'");
			strSql.append(" AND c.record_status = 'A'");
			strSql.append(" AND city.record_status = 'A'");
			strSql.append(" AND ias.inv_reg_oid = asn.registry_no_oid");
			strSql.append(" AND ias.postal_barcode = asn.postal_barcode");
			strSql.append(" AND ias.city_desc = city.city_desc");
			strSql.append(" AND ias.county_desc = c.county_desc");
			strSql.append(" AND c.city_code_oid = city.objid");
			strSql.append(" AND ROWNUM = '1')");
			strSql.append(" alici_il");
			strSql.append(" FROM acc_stat_notifs asn, investors inv");
			strSql.append(" WHERE     asn.record_status = 'A'");
			strSql.append(" AND inv.record_status = 'A'");
			strSql.append(" AND asn.registry_no_oid = inv.objid");
			strSql.append(" and asn.PRINT_STAT = ?");
			strSql.append(" and asn.POSTAL_BARCODE between nvl(?, '0') and nvl(?, '9999999999999')");
			strSql.append(" order by 1 asc");
		}
		return strSql.toString();
	}

	public static String generateCountSQLString(String mektupTipi) throws Exception {
		StringBuilder strSql = new StringBuilder();

		if (mektupTipi.equals(MEKTUP_TIPI_SIFRE)) {
			strSql.append(" SELECT count(*) ");
			strSql.append(" FROM inv_reg_passwd_req irpq,");
			strSql.append(" address_logs al");
			strSql.append(" WHERE     irpq.record_status = 'A'");
			strSql.append(" AND al.record_status = 'A'");
			strSql.append(" AND irpq.address_log_oid = al.objid");
			strSql.append(" AND al.country_code = 'TR'");
			strSql.append(" and IRPQ.PWD_PRINT_STAT = ?");
			strSql.append(" and IRPQ.POSTAL_BARCODE between nvl(?, '0') and nvl(?,'9999999999999')");
		}
		else if (mektupTipi.equals(MEKTUP_TIPI_BIRLESTIRME)) {
			strSql.append(" SELECT count(*) ");
			strSql.append(" FROM print_merge_registry pmr ");
			strSql.append(" WHERE pmr.record_status = 'A'");
			strSql.append(" and pmr.PRINT_STAT = ?");
			strSql.append(" and pmr.POSTAL_BARCODE between nvl(?, '0') and nvl(?, '9999999999999')");
		}
		else if (mektupTipi.equals(MEKTUP_TIPI_UYE_BAKIYE)) {
			strSql.append(" SELECT count(*) ");
			strSql.append(" FROM print_member_balances pmb");
			strSql.append(" WHERE pmb.record_status = 'A'");
			strSql.append(" and pmb.POSTAL_BARCODE between nvl(?, '0') and nvl(?, '9999999999999')");
		}
		else if (mektupTipi.equals(MEKTUP_TIPI_BAKIYE)) {
			strSql.append(" SELECT count(*) ");
			strSql.append(" FROM acc_stat_notifs asn ");
			strSql.append(" WHERE asn.record_status = 'A'");
			strSql.append(" and asn.PRINT_STAT = ?");
			strSql.append(" and asn.POSTAL_BARCODE between nvl(?, '0') and nvl(?, '9999999999999')");
		}
		return strSql.toString();
	}

	public static String createBarcode(String postalBarcode) throws Exception {
		char[] bc = postalBarcode.toCharArray();
		char[] newbc = new char[13];
		int toplam = 0;

		for (int i = 0; i < bc.length; i++) {
			if (i < 12) {
				if (i % 2 == 0) {
					toplam += Integer.parseInt(String.valueOf(bc[i]));
				}
				else {
					toplam += Integer.parseInt(String.valueOf(bc[i])) * 3;
				}
				newbc[i] = bc[i];
			}
		}

		if ((toplam % 10) == 0)
			toplam = 0;
		else
			toplam = 10 - (toplam % 10);
		newbc[12] = String.valueOf(toplam).charAt(0);
		return String.valueOf(newbc);
	}
}