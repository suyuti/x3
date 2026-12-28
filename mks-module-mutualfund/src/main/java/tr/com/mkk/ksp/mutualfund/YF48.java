package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;
import java.util.HashMap;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsFile;

@Component(name = MksComponent.MutualFund)
public class YF48 extends PreCsvValidator {

	@MksService(serviceName = MksServiceEnum.YF_SAVE_MFUND_BS_FILE_CSV)
	public SP saveMfundBsFileCsv(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		CsvReader csv = null;
		String msgSeqNo = "1";
		String msgDetail = "";
		try {

			BigDecimal buyTotalAmount = new BigDecimal(0);
			BigDecimal sellTotalAmount = new BigDecimal(0);
			String msgOid = spIn.getAsString("MESSAGE_OID");
			String fileName = spIn.getAsString("FILE_NAME");
			String csvString = spIn.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			String headerString = spIn.getAsString("CSV_HEADER_ROWS");
			String[][] csvHeader = CsvReader.parseAsMatrix(headerString);
			int orderSize = CsvUtil.getCsvRowCount(csvString);
			String paramIsin = csvHeader[0][1];
			String paramMbrIdAK = csvHeader[0][2];
			String addDefCode = KSPConstants.ADD_DEF_CODE_A;
			if (csvHeader[0].length == 3)
				addDefCode = KSPConstants.ADD_DEF_CODE_A;
			else if (csvHeader[0].length == 4)
				addDefCode = (csvHeader[0][3].trim() != null && csvHeader[0][3].trim().length() != 0 ? csvHeader[0][3].trim() : null);

			String mbrIdIH = fileName.substring(0, fileName.indexOf("_"));
			SP isinMicSP = MutualFundUtil.getSecurityByIsin(paramIsin);
			String mic = StringUtils.equals(isinMicSP.getAsString("ISIN_MIC", 0, "DET_CLASS_CODE"), KSPConstants.DET_CLASS_CODE_GIRISIM_SERMAYESI_YATIRIM_FONU)
					|| StringUtils.equals(isinMicSP.getAsString("ISIN_MIC", 0, "DET_CLASS_CODE"), KSPConstants.DET_CLASS_CODE_GAYRIMENKUL_YATIRIM_FONU)
							? isinMicSP.getAsString("ISIN_MIC", 0, "MIC")
							: KSPConstants.MICS_XXXX;

			String addDefCodeOid = MutualFundUtil.getSecAddDefById(addDefCode).getAsString(MutualFundConstants.LBL_ADD_DEF_OID);
			session = HibernateUtil.getSession();

			HashMap<String,String> controlMap = new HashMap<String,String>();
			String controlKey = "";
			while (csv.readRecord()) {
				msgSeqNo = csv.get(0);
				msgDetail = csv.getRawRecord();
				controlKey = csv.get(1);
				if(controlMap.containsKey(controlKey)) {
					throw new KSPException(ErrorConstants.YF85_errorCode, "Aynı Hesap No bilgisi ile aynı dosya içerisinde ikinci bir emir olamaz, Mükerrer emir no: {0}", new String[] {msgSeqNo});
				}else {
					controlMap.put(controlKey, "");
				}

				if (csv.get(2).toString().trim().equals(MutualFundConstants.B_FLAG))
					buyTotalAmount = buyTotalAmount.add(new BigDecimal(csv.get(3).toString().trim()));
				else
					sellTotalAmount = sellTotalAmount.add(new BigDecimal(csv.get(3).toString().trim()));
			}

			MfundBsFile mfBsFile = new MfundBsFile();

			mfBsFile.setFileName(spIn.getAsString("FILE_NAME"));
			mfBsFile.setIsinMicOid(MutualFundUtil.getSecurityByIsinMic(paramIsin, mic).getAsString("ISIN_MIC_OID"));
			mfBsFile.setAkMbrIdOid(new MemberModel().findByMbrId(paramMbrIdAK).getObjid());
			mfBsFile.setIhMbrIdOid(new MemberModel().findByMbrId(mbrIdIH).getObjid());
			mfBsFile.setBuyTotalAmount(buyTotalAmount);
			mfBsFile.setSellTotalAmount(sellTotalAmount);
			mfBsFile.setPackageSize(orderSize);
			mfBsFile.setFileContentLob(HibernateUtil.stringToClob(headerString + "\n" + csvString));
			mfBsFile.setRecordDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
			mfBsFile.setOpStat(KSPConstants.OP_STAT_GIRIS);
			mfBsFile.setEntMsgIdOid(msgOid);
			mfBsFile.setAddDefCodeOid(addDefCodeOid);

			session.save(mfBsFile);

			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spIn.getAsString("SENDER"), spIn.getAsString("SENDER_MEMBER"),
					KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_YF50_APPROVE);

			if (!authBag.isEmpty()) {
				mfBsFile.setAppCanctMsgIdOid(msgOid);
				mfBsFile.setOpStat(KSPConstants.OP_STAT_ONAY);
				session.update(mfBsFile);
			}

			session.flush();

			HibernateUtil.evict(mfBsFile);

			MutualFundUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOid, String.valueOf(orderSize));
						
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString("MESSAGE_OID"), msgSeqNo, msgDetail, e);
			ExceptionHandler.throwException(e);
		}
		finally {

			if (csv != null) {
				csv.close();
			}
		}
		return spOut;
	}

	// YF48 csvsinin ortak yapıda dosya yüklenmesi ve regular expression
	// validasyonu sonrasında çalışacak olan validasyon metodu.

	public void validateCSV(SP csvSP) throws KSPException {

		String[] variables = null;
		CsvReader csv = null;

		try {

			String fileName = csvSP.existsKey("FILE_NAME") ? csvSP.getAsString("FILE_NAME") : "";
			String senderMbrId = csvSP.getAsString("SENDER_MEMBER");
			String msgDate = csvSP.getAsString("RECEIVED_DATE");
			String headerString = csvSP.getAsString("CSV_HEADER_ROWS");
			String[][] csvHeader = CsvReader.parseAsMatrix(headerString);

			csv = CsvReader.parse(headerString);
			csv.readRecord();

			if (csv.getValues().length != 3 && csv.getValues().length != 4)
				throw new KSPException(ErrorConstants.YF47_errorCode, "");

			String headerDate = csv.get(0);
			String headerIsin = csv.get(1);
			String headerMbrId = csv.get(2); // Aracı kruum
			String headerAddDefCode = null; // Ek Tanım
			if (csvHeader[0].length == 3)
				headerAddDefCode = KSPConstants.ADD_DEF_CODE_A;
			else if (csvHeader[0].length == 4)
				headerAddDefCode = (csvHeader[0][3].trim() != null && csvHeader[0][3].trim().length() != 0 ? csvHeader[0][3].trim() : null);

			SP secAddDefSP = new SP();
			secAddDefSP.put(MutualFundConstants.LBL_ADD_DEF_CODE, headerAddDefCode);
			secAddDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			ServiceExecuter.execute(secAddDefSP);
			SP secAddDefOutSP = ServiceExecuter.execute(secAddDefSP);
			if (secAddDefOutSP.isEmpty()) {
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { headerAddDefCode });
			}

			SP isinMicSP = MutualFundUtil.getSecurityByIsin(headerIsin);
			String mic = StringUtils.equals(isinMicSP.getAsString("ISIN_MIC", 0, "DET_CLASS_CODE"), KSPConstants.DET_CLASS_CODE_GIRISIM_SERMAYESI_YATIRIM_FONU)
					|| StringUtils.equals(isinMicSP.getAsString("ISIN_MIC", 0, "DET_CLASS_CODE"), KSPConstants.DET_CLASS_CODE_GAYRIMENKUL_YATIRIM_FONU)
							? isinMicSP.getAsString("ISIN_MIC", 0, "MIC") : KSPConstants.MICS_XXXX;

			if (fileName.equals(""))
				throw new KSPException(ErrorConstants.CSV02_errorCode, "");
			variables = fileName.split("_");

			if (variables.length != 4)
				throw new KSPException(ErrorConstants.CSV02_errorCode, "");

			String fileMemberId = variables[0];
			String fileIsin = variables[1];
			String fileDate = variables[2];
			String fileSeqNo = variables[3];
			try {
				new BigDecimal(fileSeqNo);
			}
			catch (NumberFormatException ex) {
				throw new KSPException(ErrorConstants.CSV02_errorCode, "");
			}

			try {
				new MKKDateTime(fileDate);
			}
			catch (KSPException ex) {
				throw new KSPException(ErrorConstants.YF31_errorCode, "Tarih formatı düzgün olmalı");
			}

			if (!headerMbrId.equals(senderMbrId))
				throw new KSPException(ErrorConstants.YF81_errorCode, "Mesajı ileten üye kodu ile dosya içeriğinde yer alan üye kodu aynı olmalıdır");
			if (!fileDate.equals(msgDate))
				throw new KSPException(ErrorConstants.YF33_errorCode, "Dosya ismindeki tarih ile mesajin yollandigi tarih ayni mi");
			if (!headerIsin.equals(fileIsin))
				throw new KSPException(ErrorConstants.YF30_errorCode, "Dosya ismindeki isin ile dosyanin ilk satirindan gelen isin ayni mi");

			try {
				new MKKDateTime(headerDate);
			}
			catch (KSPException ex) {
				throw new KSPException(ErrorConstants.YF38_errorCode, "Tarih formatı düzgün olmalı");
			}

			MKKDateTime paramFileDate = new MKKDateTime(headerDate);
			if (!MKKDateTimeUtil.isLessThanOrEqualToDate(paramFileDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF39_errorCode, "");

			SP serviceSP = new SP();
			serviceSP.put("USER_TYPE", csvSP.getAsString("SENDER_TYPE"));
			serviceSP.put("MSG_TYPE", KSPConstants.YATIRIM_FONU);
			serviceSP.put("MSG_FUNCTION", KSPConstants.PURPOSE_BATCH_MF);
			serviceSP.put("SEND_OR_RECEIVE", MutualFundConstants.S_FLAG);
			serviceSP.put("MIC_CODE", mic);
			serviceSP.put("MEMBER_ID", headerMbrId);

			MutualFundUtil.validateMember(serviceSP); // aracı kurum kontrolü

			serviceSP.clear();
			serviceSP.put("USER_TYPE", csvSP.getAsString("SENDER_TYPE"));
			serviceSP.put("MSG_TYPE", KSPConstants.YATIRIM_FONU);
			serviceSP.put("MSG_FUNCTION", KSPConstants.PURPOSE_BATCH_MF);
			serviceSP.put("SEND_OR_RECEIVE", MutualFundConstants.S_FLAG);
			serviceSP.put("MIC_CODE", mic);
			serviceSP.put("MEMBER_ID", fileMemberId);

			SP ihMbrSP = MutualFundUtil.validateMember(serviceSP); // ihraççı
																	// kurum
																	// kontrolü

			if (!KSPConstants.IHRACCI.equals(ihMbrSP.getAsString("MBR_CLASS_CODE")))
				throw new KSPException(ErrorConstants.U027_errorCode, "Üyenin türü ihraccı olmalıdır.");

			MutualFundUtil.validateISIN(headerIsin, mic, MutualFundConstants.BLANK, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_NEW_MF);

			serviceSP.clear();
			serviceSP.put("ISIN", headerIsin);
			serviceSP = MutualFundUtil.isIsinFonDefined(serviceSP);
			if (serviceSP.getAsString("EXIST").equals("false"))
				throw new KSPException(ErrorConstants.H025_errorCode, "");

			String isinMbrIdOid = MutualFundUtil.getSecIsin(headerIsin).getAsString("MBR_ID_OID");

			String isinMember = CacheHelper.getCacheByOid(isinMbrIdOid, Member.class).getMbrId();
			if (!isinMember.equals(fileMemberId)) {
				throw new KSPException(ErrorConstants.H022_errorCode);
			}

			if (!headerAddDefCode.isEmpty()) {
				String[] mfAddDefCodeList = CacheUtil.getGeneralParamValue(KSPConstants.GP_MF_ADD_DEF_CODE_LIST, "A,A1,A2").trim().split(",");
				if (!(ArrayUtils.contains(mfAddDefCodeList, headerAddDefCode)))
					throw new KSPException(ErrorConstants.H406_errorCode);

				serviceSP.clear();
				serviceSP.put("USER_TYPE", csvSP.getAsString("SENDER_TYPE"));
				serviceSP.put("MSG_TYPE", KSPConstants.YATIRIM_FONU);
				serviceSP.put("MSG_FUNCTION", MutualFundConstants.PURPOSE_YF48_YF_TRADE_CSV);
				serviceSP.put("SENDER_RECEIVER", MutualFundConstants.S_FLAG);
				serviceSP.put("MBR_ID", headerMbrId);
				serviceSP.put("ADD_DEF_CODE", headerAddDefCode);
				MutualFundUtil.validateAddDefCode(serviceSP);

			}

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

			if (csv != null) {
				csv.close();
			}
		}

	}

	@MksService(serviceName = MksServiceEnum.YF_YF48_SAVE_MFUND_BS_FILE)
	public SP saveMfundBsFile(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		try {
			String isin = spIn.getAsString("ISIN");
			String opDate = spIn.getAsString("OP_DATE");
			String mfType = spIn.getAsString("MF_TYPE");
			String secAddDef = spIn.getAsString("SEC_ADD_DEF");
			String sendInstCode = spIn.getAsString("SEND_INST_CODE");
			String sendAccNo = spIn.getAsString("SEND_INVS_ACC_NO");
			String rcvInstCode = spIn.getAsString("RCV_INST_CODE");
			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();
			BigDecimal orderSeqNo = spIn.get("ORDER_SEQ_NO").toBigDecimal();
			String mic = MutualFundUtil.getSecurityByIsin(isin).getAsString("ISIN_MIC", 0, "MIC");
			try {
				new MKKDateTime(opDate);
			}
			catch (KSPException ex) {
				throw new KSPException(ErrorConstants.YF38_errorCode);
			}

			MKKDateTime paramFileDate = new MKKDateTime(opDate);
			if (!MKKDateTimeUtil.isLessThanOrEqualToDate(paramFileDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF39_errorCode);

			SP serviceSP = new SP();
			serviceSP.put("USER_TYPE", spIn.getAsString("SENDER_TYPE"));
			serviceSP.put("MSG_TYPE", KSPConstants.YATIRIM_FONU);
			serviceSP.put("MSG_FUNCTION", MutualFundConstants.PURPOSE_YF48_YF_TRADE_CSV);
			serviceSP.put("SEND_OR_RECEIVE", MutualFundConstants.S_FLAG);
			serviceSP.put("MIC_CODE", mic);
			serviceSP.put("MEMBER_ID", sendInstCode);

			MutualFundUtil.validateMember(serviceSP); // aracı kurum

			serviceSP.clear();
			serviceSP.put("USER_TYPE", spIn.getAsString("SENDER_TYPE"));
			serviceSP.put("MSG_TYPE", KSPConstants.YATIRIM_FONU);
			serviceSP.put("MSG_FUNCTION", MutualFundConstants.PURPOSE_YF48_YF_TRADE_CSV);
			serviceSP.put("SEND_OR_RECEIVE", MutualFundConstants.R_FLAG);
			serviceSP.put("MIC_CODE", mic);
			serviceSP.put("MEMBER_ID", rcvInstCode);

			SP ihMbrSP = MutualFundUtil.validateMember(serviceSP); // ihraççı kurum

			if (!KSPConstants.IHRACCI.equals(ihMbrSP.getAsString("MBR_CLASS_CODE")))
				throw new KSPException(ErrorConstants.U027_errorCode, "Üyenin türü ihraccı olmalıdır.");

			MutualFundUtil.validateISIN(isin, mic, MutualFundConstants.BLANK, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_NEW_MF);
			serviceSP.clear();
			serviceSP.put("USER_TYPE", spIn.getAsString("SENDER_TYPE"));
			serviceSP.put("MSG_TYPE", KSPConstants.YATIRIM_FONU);
			serviceSP.put("MSG_FUNCTION", MutualFundConstants.PURPOSE_YF48_YF_TRADE_CSV);
			serviceSP.put("SENDER_RECEIVER", MutualFundConstants.S_FLAG);
			serviceSP.put("MBR_ID", rcvInstCode);
			serviceSP.put("ADD_DEF_CODE", secAddDef);
			MutualFundUtil.validateAddDefCode(serviceSP);

			String addDefCodeOid = MutualFundUtil.getSecAddDefById(secAddDef).getAsString(MutualFundConstants.LBL_ADD_DEF_OID);

			serviceSP.clear();
			serviceSP.put("ISIN", isin);
			serviceSP = MutualFundUtil.isIsinFonDefined(serviceSP);
			if (serviceSP.getAsString("EXIST").equals("false"))
				throw new KSPException(ErrorConstants.H025_errorCode, "");

			String isinMbrIdOid = MutualFundUtil.getSecIsin(isin).getAsString("MBR_ID_OID");

			String isinMember = CacheHelper.getCacheByOid(isinMbrIdOid, Member.class).getMbrId();
			if (!isinMember.equals(rcvInstCode)) {
				throw new KSPException(ErrorConstants.H022_errorCode);
			}

			session = HibernateUtil.getSession();
			MfundBsFile mfBsFile = new MfundBsFile();
			String msgOid = spIn.getAsString("MESSAGE_OID");
			String fileName = rcvInstCode + "_" + isin + "_" + sendInstCode + "_" + sendAccNo + "_" + new MKKDateTime(true) + "_" + orderSeqNo;
			mfBsFile.setFileName(fileName);
			mfBsFile.setIsinMicOid(MutualFundUtil.getSecurityByIsinMic(isin, mic).getAsString("ISIN_MIC_OID"));
			mfBsFile.setAkMbrIdOid(new MemberModel().findByMbrId(sendInstCode).getObjid());
			mfBsFile.setIhMbrIdOid(new MemberModel().findByMbrId(rcvInstCode).getObjid());
			if (StringUtils.equals(MutualFundConstants.B_FLAG, mfType))
				mfBsFile.setBuyTotalAmount(amount);
			else
				mfBsFile.setSellTotalAmount(amount);
			mfBsFile.setPackageSize(1);
			mfBsFile.setFileContentLob(HibernateUtil.stringToClob(new String(spIn.expose())));
			mfBsFile.setRecordDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
			mfBsFile.setOpStat(KSPConstants.OP_STAT_ONAY);
			mfBsFile.setEntMsgIdOid(msgOid);
			mfBsFile.setAddDefCodeOid(addDefCodeOid);

			session.save(mfBsFile);
			session.flush();

			HibernateUtil.evict(mfBsFile);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}
