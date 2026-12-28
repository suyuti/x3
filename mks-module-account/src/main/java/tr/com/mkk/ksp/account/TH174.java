package tr.com.mkk.ksp.account;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.NCMCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH174 implements KSPConstants {

	/**
	 * Servis adi: ACCOUNT_TH174_BATCH Verilen ftp adresinde bulunan dosyadaki bilgilerin NCM_CODES tablosunda olup olmadığını kontrol eder.
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH174_BATCH)
	public SP process(SP spIn) throws KSPException {

		SP notifSp = new SP();
		BufferedReader in = null;
		try {

			String fileName = AccountConstants.TH174_FILE_NAME_PREFIX + new MKKDateTime(true).toDateString() + ".csv";
			File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_NCM_DIRECTORY, fileName, null);
			notifSp.putAll(spIn);
			in = new BufferedReader(new InputStreamReader(new FileInputStream(file), KSPConstants.ENCODING_UTF8));
			String str;
			NCMCode ncm = null;
			int index = 0;
			while ((str = in.readLine()) != null) {

				index++;

				String[] bodyRow = str.split(",");
				String ncmCode = bodyRow[0];
				/**
				 * NCM_CODE un NCM_CODES tablosunda olup olmadığının kontrolü yapılır.
				 */
				ncm = AccountUtil.getNCMCode(ncmCode);
				SP serviceSP = new SP();
				if (ncm != null) {
					continue;
				}
				else {
					serviceSP.put("NCM_CODE", ncmCode);
					serviceSP.put("NCM_DESC", bodyRow[1]);
					createNcmCodes(serviceSP);
				}
			}
			spIn.put(KSPConstants.JOB_QUERY_SIZE, index);

			notifSp.put("DATE", new MKKDateTime(true).toDateString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if (in != null)
					in.close();
			}
			catch (Exception e2) {
				MkkLogger.log(MkkLevel.INFO, "Resource Leak : " + e2.getMessage());
			}
		}
		return notifSp;
	}

	private static void createNcmCodes(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			NCMCode ncm = new NCMCode();

			ncm.setNcmCode(spin.getAsString("NCM_CODE"));
			ncm.setNcmDesc(spin.getAsString("NCM_DESC"));
			session.save(ncm);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
}