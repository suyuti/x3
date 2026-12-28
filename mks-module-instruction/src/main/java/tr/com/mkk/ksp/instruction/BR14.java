/*
 * Created on 11.May.2005
 *
 */
package tr.com.mkk.ksp.instruction;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Br12Control;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class BR14 implements KSPConstants, ErrorConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_BR14_MERGE_BALANCE)
	public static SP process(SP spIn) throws KSPException, IOException {

		Session session = null;
		Br12Control br12Control = null;
		String fileName = "";
		BufferedReader in = null;
		BufferedReader inControl = null;
		String str = "";
		BigDecimal fileTotalAmount = new BigDecimal(0);
		BigDecimal controlTotalAmount = new BigDecimal(0);
		Date date = new MKKDateTime(true).getTime();
		try {
			session = HibernateUtil.getSession();

			fileName = MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).toString() + "TB" + InstructionConstants.BR12_FILE_EXTENSION;
			String[] data;
			
			File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MKK, fileName, null);
			in = new BufferedReader(new InputStreamReader(new FileInputStream(file), KSPConstants.ENCODING_UTF8));
			StringBuilder buf = new StringBuilder();
			while ((str = in.readLine()) != null) {
				buf.append(str + KSPConstants.CSV_LINE_SEPARATOR);
				data = str.split(",");
				fileTotalAmount = fileTotalAmount.add(new BigDecimal(data[6]));
			}
			
			Query<Br12Control> query = session.createQuery("select control from Br12Control control where trunc(control.batchStartDate) = :today order by control.totalAmount desc ");
			query.setParameter("today", date);

			List<Br12Control> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			if (!list.isEmpty())
				br12Control = list.get(0);
			else
				throw new KSPException(ErrorConstants.BR003_errorCode, "Kontrol değerleri henüz oluşmamıştır, lütfen daha sonra tekrar deneyiniz.");

			if (br12Control.getTotalAmount().compareTo(fileTotalAmount) == 0) {
				String ftpParamTakasSite = CacheUtil.getFtpParam(FtpParams.FTP_HOST_TAKASBANK_SITE_BR14_PATH).getFtpParam();

				FileUtil.writeTextToFile(fileName, buf.toString(), null);
				FtpUtil.copyTempFileToFTP(FtpParams.valueOf(ftpParamTakasSite), fileName);

				// Takas'a kopyalanan dosya hatasız kopyalandı kontrolü
				FTPParam fpControl = CacheUtil.getFtpParam(FtpParams.FTP_HOST_TAKASBANK_SITE_BR14_PATH);
				File fileControl = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_TAKASBANK_SITE_BR14_PATH, fileName, fpControl.getDirectory());

				inControl = new BufferedReader(new InputStreamReader(new FileInputStream(fileControl), KSPConstants.ENCODING_UTF8));
				
				String controlString = "";
				while ((controlString = inControl.readLine()) != null) {
					data = controlString.split(",");
					controlTotalAmount = controlTotalAmount.add(new BigDecimal(data[6]));
				}
				
				spIn.remove("MSG_FUNCTION_OID");
				spIn.remove("PURPOSE");
				spIn.remove("TYPE");
				spIn.put("TYPE", KSPConstants.MANAGE);
				spIn.put("CONTROL_AMOUNT", controlTotalAmount);
				spIn.put("FILE_TOTAL_AMOUNT", fileTotalAmount);
				if (controlTotalAmount.compareTo(fileTotalAmount) == 0) {
					spIn.put("PURPOSE", InstructionConstants.BR14_TVS_RECONCILIATION);
					InstructionUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "HATASIZ", false);
				}
				else {
					spIn.put("PURPOSE", InstructionConstants.BR14_TVS_RECONCILIATION_ERROR);
					throw new KSPException(ErrorConstants.BR002_errorCode);
				}
			}
			else {
				spIn.remove("MSG_FUNCTION_OID");
				spIn.remove("PURPOSE");
				spIn.remove("TYPE");
				spIn.put("TYPE", KSPConstants.MANAGE);
				spIn.put("CONTROL_AMOUNT", br12Control.getTotalAmount());
				spIn.put("FILE_TOTAL_AMOUNT", fileTotalAmount);
				spIn.put("PURPOSE", InstructionConstants.BR14_TVS_RECONCILIATION_ERROR);
				throw new KSPException(ErrorConstants.BR001_errorCode);
			}

			MkkLogger.log(MkkLevel.INFO, "BR14 Batch Bitti");
		}
		catch (Exception e) {
			String errorCode = new KSPException(e).getCode();
			if (StringUtils.equals(errorCode, ErrorConstants.BR002_errorCode))
				InstructionUtil.call_NOTIFICATION(spIn, "1", ErrorConstants.BR002_errorCode, "Dosya içeriği FTP'ye kopyalanırken hata oluştu.", true);
			else if (StringUtils.equals(errorCode, ErrorConstants.BR001_errorCode))
				InstructionUtil.call_NOTIFICATION(spIn, "1", ErrorConstants.BR001_errorCode, "TVS Mutabakat Hatalı", true);
			else if (StringUtils.equals(errorCode, ErrorConstants.BR003_errorCode))
				InstructionUtil.call_NOTIFICATION(spIn, "1", ErrorConstants.BR003_errorCode, "Kontrol değerleri henüz oluşmamıştır, lütfen daha sonra tekrar deneyiniz.", true);

			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if (in != null)
					in.close();
			}
			catch (IOException e1) {
				MkkLogger.log(MkkLevel.WARN, "Error occured when closing in. Error : " + e1.getMessage());
			}
			
			try {
				if (inControl != null)
					inControl.close();
			}
			catch (IOException e2) {
				MkkLogger.log(MkkLevel.WARN, "Error occured when closing inControl. Error : " + e2.getMessage());
			}
		}
		return spIn;

	}

}