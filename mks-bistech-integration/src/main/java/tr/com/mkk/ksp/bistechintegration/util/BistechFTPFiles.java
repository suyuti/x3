package tr.com.mkk.ksp.bistechintegration.util;

import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.FTP_FILE_DEFAULT_VERSION;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.FTP_FILE_EXTENSION;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.FTP_FILE_NAME_DELIMITER;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_NEW_SEC_DEFAULT_CONTRACT;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_MBR_SEC_DEFAULTS;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_MBR_SEC_DEFAULTS_REPO;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_BRUT;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_MKTR_110;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_MKTR_112;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_REPO;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_REPO_BLOCK_NEW;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_REPO_NEW;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_SKO_110;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_SKO_112;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_SKP_110;
import static tr.com.mkk.ksp.bistechintegration.constants.BistechConstants.PURPOSE_SEND_SETTL_INFO_CSV_SKP_112;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.bistechintegration.constants.BistechConstants;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;

public enum BistechFTPFiles {

	AS111("AS111", "FTP_HOST_TAKASBANK_SITE_BISTECH_AS10_PATH", "P_BI_N", PURPOSE_SEND_SETTL_INFO_CSV, 1),
	AS113("AS113", "FTP_HOST_TAKASBANK_SITE_BISTECH_AS12_PATH", "F_BI_N", PURPOSE_CORRECT_INVS_TRADE_INFO_CSV, 1),
	AS141("AS141", "FTP_HOST_TAKASBANK_SITE_BISTECH_AS40_PATH", "P_BI_G", PURPOSE_SEND_SETTL_INFO_CSV_BRUT, 1),
	AS143("AS143", "FTP_HOST_TAKASBANK_SITE_BISTECH_AS42_PATH", "F_BI_G", PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT, 1),
	TE100("TE100", "FTP_HOST_TAKASBANK_SITE_BISTECH_TE100_PATH", "D_BI", PURPOSE_SEND_MBR_SEC_DEFAULTS, 0),
	TE110("TE110", "FTP_HOST_TAKASBANK_SITE_BISTECH_TE110_PATH", "FI_D_BI", PURPOSE_SEND_MBR_SEC_DEFAULTS_REPO, 0),
	TE141("TE141", "FTP_HOST_TAKASBANK_SITE_BISTECH_TE140_PATH", "BS_BI", PURPOSE_NEW_SEC_DEFAULT_CONTRACT, 0),
	HTR110("HTR110", "FTP_HOST_TAKASBANK_SITE_BISTECH_HTR110_PATH", "FI_EQR_MKK", PURPOSE_SEND_SETTL_INFO_CSV_REPO, 0),
	HTR210("HTR210", "FTP_HOST_TAKASBANK_SITE_BISTECH_HTR210_PATH", "FI_EQR_MKK_NET", PURPOSE_SEND_SETTL_INFO_CSV_REPO_NEW, 0),
	HTR212("HTR212", "FTP_HOST_TAKASBANK_SITE_BISTECH_HTR212_PATH", "FI_EQR_MKK_FUND_BLOCK_NET", PURPOSE_SEND_SETTL_INFO_CSV_REPO_BLOCK_NEW, 0),
	MKTR110("MKTR110", "FTP_HOST_TAKASBANK_SITE_BISTECH_MKTR110_PATH", "FI_CRBD_MKK_NET", PURPOSE_SEND_SETTL_INFO_CSV_MKTR_110, 0),
	MKTR112("MKTR112", "FTP_HOST_TAKASBANK_SITE_BISTECH_MKTR112_PATH", "FI_CRBD_MKK_FUND_BLOCK_NET", PURPOSE_SEND_SETTL_INFO_CSV_MKTR_112, 0),
	SKP110("SKP110", "FTP_HOST_TAKASBANK_SITE_BISTECH_SKP110_PATH", "FI_SKK_EQ_MKK_GROSS", PURPOSE_SEND_SETTL_INFO_CSV_SKP_110, 0),
	SKP112("SKP112", "FTP_HOST_TAKASBANK_SITE_BISTECH_SKP112_PATH", "FI_SKK_EQ_MKK_FUND_BLOCK_GROSS", PURPOSE_SEND_SETTL_INFO_CSV_SKP_112, 0),
	SKO110("SKO110", "FTP_HOST_TAKASBANK_SITE_BISTECH_SKO110_PATH", "FI_SKK_PSC_MKK_GROSS", PURPOSE_SEND_SETTL_INFO_CSV_SKO_110, 0),
	SKO112("SKO112", "FTP_HOST_TAKASBANK_SITE_BISTECH_SKO112_PATH", "FI_SKK_PSC_MKK_FUND_BLOCK_GROSS", PURPOSE_SEND_SETTL_INFO_CSV_SKO_112, 0);


	private String processName;
	private String ftpParam;
	private String ftpFilePrefix;
	private String purpose;
	private int partial;

	private BistechFTPFiles(String processName, String ftpParam, String ftpFilePrefix, String purpose, int partial) {
		this.processName = processName;
		this.ftpParam = ftpParam;
		this.ftpFilePrefix = ftpFilePrefix;
		this.purpose = purpose;
		this.partial = partial;
	}

	public String getProcessName() {
		return processName;
	}

	public String getFtpFilePrefix() {
		return ftpFilePrefix;
	}

	public String getFtpParam() {
		return ftpParam;
	}

	public String getPurpose() {
		return purpose;
	}
	
	public boolean isPartial() {
		return partial == 1 ? StringUtils.equals(KSPConstants.EVET, CacheUtil.getGeneralParamValue(BistechConstants.GP_PARTIAL_FILE_READ, "N")) : false;
	}

	/**
	 * [FileNamePrefix]_yyyymmdd_[Version].CSV [FileNamePrefix] = ftpFilePrefix alani kullanilir.
	 * 
	 * [Version] = Default degeri 1 dir. Parametre olarak istenilen deger geçirilebilir.
	 * 
	 * 15/10/2014 tarihi için örnek dosya adi : P_BI_G_20151015_1.CSV
	 * 
	 * @param version
	 * @param date (optional)
	 * @return
	 * @throws KSPException
	 */
	public String getFtpFileName(String version, Date date) throws KSPException {
		return getFtpFileNameWithPart(version, 0, date);
	}
	
	

	/**
	 * [FileNamePrefix]_yyyymmdd_[Version]_[Part].CSV [FileNamePrefix] = ftpFilePrefix alani kullanilir.
	 * 
	 * [Version] = Default degeri 1 dir. Parametre olarak istenilen deger geçirilebilir.
	 * 
	 * 15/10/2014 tarihi için örnek dosya adi : P_BI_G_20151015_1_1.CSV
	 * 
	 * @param version
	 * @param date (optional)
	 * @return
	 * @throws KSPException
	 */
	public String getFtpFileNameWithPart(String version, int part, Date date) throws KSPException {
		String dateStr = "";
		
		if (date == null) {
			String todayStr = new MKKDateTime(true).toDateString();

			if (this.equals(BistechFTPFiles.AS111) || this.equals(BistechFTPFiles.AS141))
				dateStr = SettlementCalendarUtil.getSettlementDate(todayStr, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			else if (this.equals(BistechFTPFiles.AS113) || this.equals(BistechFTPFiles.AS143))
				dateStr = SettlementCalendarUtil.getSettlementDateDayBeforeByExchTranDate(todayStr, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI, 1);
			else
				dateStr = todayStr;
		}
		else
			dateStr = MKKDateTimeUtil.formatAsMKKDate(date);

		if (StringUtils.isEmpty(version))
			version = FTP_FILE_DEFAULT_VERSION;
		

		StringBuilder sb = new StringBuilder();
		sb.append(this.ftpFilePrefix);
		sb.append(FTP_FILE_NAME_DELIMITER);
		sb.append(dateStr);
		sb.append(FTP_FILE_NAME_DELIMITER);
		sb.append(version);
		if(part > 0) {
			sb.append(FTP_FILE_NAME_DELIMITER);
			sb.append(String.valueOf(part));
		}
		sb.append(FTP_FILE_EXTENSION);

		return sb.toString();
	}

	/**
	 * [FileNamePrefix]_yyyymmdd_[DealNo]_[Version].CSV [FileNamePrefix] = ftpFilePrefix alani kullanilir.
	 * 
	 * [DealNo] = Sozleşme numarasi, * kullanilir [Version] = Default degeri 1 dir. Parametre olarak istenilen deger gecirilebilir.
	 * 
	 * BS_BI_YYYYMMDD_1_1.CSV ( 15/10/2014 tarihi için örnek dosya adi : BS_BI_20141015_1_1.CSV)
	 * 
	 * @param version
	 * @param date
	 * @return
	 */
	public String getFtpFileNameFilterForSDD() {

		StringBuilder sb = new StringBuilder();
		sb.append(this.ftpFilePrefix);
		sb.append(FTP_FILE_NAME_DELIMITER);
		sb.append(MKKDateTimeUtil.formatAsMKKDate(new MKKDateTime().getDateTime()));
		sb.append(FTP_FILE_NAME_DELIMITER);
		sb.append("*");
		sb.append(FTP_FILE_NAME_DELIMITER);
		sb.append("*");		
		sb.append(FTP_FILE_EXTENSION);

		return sb.toString();
	}

	public static BistechFTPFiles getFTPFileFromProcessName(String processName) {
		if (!StringUtils.isEmpty(processName)) {
			for (BistechFTPFiles ftpFile : BistechFTPFiles.values()) {
				if (ftpFile.getProcessName().equals(processName))
					return ftpFile;
			}
		}

		return null;
	}
}