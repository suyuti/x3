package tr.com.mkk.ksp.mevitas;

import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MemberFolder;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Mevitas)
public class MV28 {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_NEW_UNSOLICITED_REPORT_APPLICATON_ENTRY)
	public SP reportEntryProcess(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator<MemberFolder> it = null;
		String csvRow = spin.existsKey("CSV_ROW") ? spin.getAsString("CSV_ROW") : "";

		try {
			session = HibernateUtil.getSession();
			String dizin = spin.getAsString("DIZIN");
			String rpKonusu = spin.getAsString("RAPOR_KONUSU");
			String uyeKodu = spin.getAsString("UYE_KODU");

			if (StringUtils.equals(dizin, "") || StringUtils.equals(rpKonusu, "") || StringUtils.equals(uyeKodu, ""))
				throw new KSPException(ErrorConstants.MV36_errorCode, "");

			if (spin.existsKey("CSV_ROW")) {
				if (StringUtils.equals(csvRow, ""))
					throw new KSPException(ErrorConstants.MV37_errorCode, "");
			}
			if (spin.getSize("DSY_LIST") < 1)
				throw new KSPException(ErrorConstants.MV12_errorCode, "");

			if (null == MevitasUtil.getMemberFolderByName(dizin))
				throw new KSPException(ErrorConstants.MV41_errorCode, "");

			if (rpKonusu.length() > 200)
				throw new KSPException(ErrorConstants.MV42_errorCode, "");

			SP privilage = new SP();
			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", spin.getAsString("SENDER"));
			privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
			privilage = ServiceExecuter.executeInNewTx(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti giriş yetkisi olmalıdır.");
			}

			SP user = MevitasUtil.getDefinedUserByUserCode(spin.getAsString("SENDER"));
			SP tmpMbr = new SP();
			tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
			tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
			tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV28_PURPOSE);
			tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tmpMbr.put("MEMBER_ID", uyeKodu);
			SP mbrSp = MevitasUtil.validateMember(tmpMbr);

			MevitasUnsolicitedReport mur = new MevitasUnsolicitedReport();

			Query<MemberFolder> query = session.createQuery("select f from MemberFolder f where f.folderName = :name ");
			query.setParameter("name", dizin);
			it = query.iterate();
			MemberFolder folder = it.next();

			mur.setReportId(spin.getAsString("RAPOR_ILETIM_NO"));
			mur.setReportTitle(rpKonusu);
			mur.setFolder(folder);
			mur.setMbrIdOid(mbrSp.getAsString("MBR_OID"));
			mur.setApprovalUsercodeOid("");
			mur.setEntUsercodeOid(user.getAsString("USER_OID"));
			mur.setApprovalDate(null);
			mur.setEntranceDate(new MKKDateTime().getDateTime());
			mur.setOpStat(MevitasConstants.STATUS_GIRIS);
			session.save(mur);
			String dsy = "", fileName = "", ick = "";

			for (int i = 0; i < spin.getSize("DSY_LIST"); i++) {
				if (spin.existsKey("FROM_CSV")) {
					fileName = spin.getAsString("FILE_NAME");
					File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS_HERA, fileName, null, false);
					byte[] fileContent = FileUtil.convertFiletoByteArray(file);
					FileUtil.writeTextToFile(fileName, new String(fileContent, KSPConstants.ENCODING_ISO_8859_9), null);
					FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_MEVITAS, fileName);
				}
				else {
					dsy = spin.getAsString("DSY_LIST", i, "DSY");
					ick = spin.getAsString("ICK_LIST", i, "ICK");
					fileName = dsy.substring(dsy.lastIndexOf('\\') + 1);
					fileName = MevitasUtil.characterReplace(fileName);

					byte[] buf = Base64Util.getBase64Decoder(ick);
					FileUtil.writeTextToFile(fileName, new String(buf, KSPConstants.ENCODING_ISO_8859_9), null);
					FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_MEVITAS, fileName);
				}

				// request id üretilmekte
				String fileId = Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST")).toString();
				FTPParam fp = CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS);
				MevitasUnsolicitedReportFile mr = new MevitasUnsolicitedReportFile();
				mr.setUnsolicitedReport(mur);
				mr.setFileId(fileId);
				mr.setFileName(fileName);
				mr.setFileLocation(null != fp.getDirectory() ? fp.getDirectory() : "" + fileName);
				mr.setOpStat(MevitasConstants.STATUS_GIRIS);
				session.save(mr);

				session.flush();
				spout.put("OBJID", mur.getObjid());
				spout.put("DSY_NO", fileId);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.MEVITAS_UNSOLICITED_REPORT_CSV)
	public SP csvProcess(SP orderSP) throws KSPException {
		SP spout = new SP();
		int i = 0;
		CsvReader csv = null;
		try {
			SP order = new SP();
			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			String msg = orderSP.getAsString("MESSAGE_OID");
			String senderMember = orderSP.getAsString("SENDER_MEMBER");
			String userCode = orderSP.getAsString("SENDER");
			Set<String> recordSet = new HashSet<>();

			while (csv.readRecord()) {
				// Emir bilgisini bir String'e yazmak için
				order.putAll(orderSP);
				String siraNo = csv.get(0);
				String raporKonusu = csv.get(1);
				String uyeKodu = csv.get(2);
				String dizin = csv.get(3);
				String dosya = csv.get(4);
				// CSV Logging
				order.put("CSV_ROW", csv.getRawRecord());

				try {
					if (!recordSet.add(csv.get(0)))
						throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");

					// request id üretilmekte
					String requestId = HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST");

					SP temp = new SP();
					temp.putAll(orderSP);
					temp.setServiceName(MksServiceEnum.SERVICE_NEW_UNSOLICITED_REPORT_APPLICATON_ENTRY);
					temp.put("RAPOR_ILETIM_NO", requestId);
					temp.put("SIRA_NO", siraNo);
					temp.put("RAPOR_KONUSU", raporKonusu);
					temp.put("UYE_KODU", uyeKodu);
					temp.put("DIZIN", dizin);
					temp.put("FILE_NAME", dosya);
					temp.put("SENDER", userCode);
					temp.put("MESSAGE_OID", msg);
					temp.put("SENDER_MEMBER", senderMember);
					temp.put("DSY_LIST", i, "DSY", "");
					temp.put("FROM_CSV", true);
					temp.put("CSV_ROW", order.getAsString("CSV_ROW"));
					SP returnSP = ServiceExecuter.executeInNewTx(temp);
					temp.clear();
					if (returnSP.existsKey("OBJID")) {
						temp.putAll(orderSP);
						temp.setServiceName(MksServiceEnum.SERVICE_MEVITAS_UNSOLICITED_REPORT_APPLICATION_APPROVE);
						temp.put("SIRA_NO", siraNo);
						temp.put("OBJID", returnSP.getAsString("OBJID"));
						temp.put("UYE_KODU", uyeKodu);
						temp.put("SENDER", userCode);
						temp.put("MESSAGE_OID", msg);
						temp.put("SENDER_MEMBER", senderMember);
						temp.put("ONAY_LIST", i, "DOSYA_NO", returnSP.getAsString("DSY_NO"));
						temp.put("FROM_CSV", true);
						temp.put("CSV_ROW", order.getAsString("CSV_ROW"));
						ServiceExecuter.executeInNewTx(temp);
						
						MessageDetailUtil.createMessageDetailWithNewTrx(msg, siraNo, order.getAsString("CSV_ROW"), null);
					} 
					else
						MkkLogger.log(MkkLevel.WARN, "csvProcess >> msgOid [ " + msg + " ] + orderNo[ " + siraNo +  " ] icin kayıt onaylanmadı!");
						
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, "csvProcess >> msgOid [ " + msg + " ] + orderNo[ " + siraNo + " ] icin hata alindi", ex);
					MessageDetailUtil.createMessageDetailWithNewTrx(msg, siraNo, order.getAsString("CSV_ROW"), new KSPException(ex));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return spout;
	}
}