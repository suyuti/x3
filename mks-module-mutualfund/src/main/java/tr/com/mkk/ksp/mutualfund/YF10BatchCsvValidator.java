package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;

/**
 * 
 * @author otortop
 *
 */
public class YF10BatchCsvValidator extends PreCsvValidator {

	public YF10BatchCsvValidator() {
		super();
	}

	/**
	 * YF10BATCHCSV csvsinin ortak yapıda dosya yüklenmesi ve regular expression
	 * validasyonu sonrasında çalışacak olan validasyon metodu.
	 */
	public void validateCSV(SP csvSP) throws KSPException {
		String fileNameSplitChar = "_";// Character to get variables from
										// filename by spliting
		String[] variables = null;
		Session session = null;
		CsvReader csv = null;
		try {
			// Ortak CSV yapısında oluşturulan mesaj bilgileri spIn den alınır
			String fileName = csvSP.existsKey("FILE_NAME") ? csvSP.getAsString("FILE_NAME") : "";
			String senderMbrId = csvSP.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String msgDate = csvSP.getAsString(MutualFundConstants.LBL_RECEIVED_DATE);
			String headerString = csvSP.getAsString("CSV_HEADER_ROWS");// CSV
																		// dosyası
																		// alındı
			csv = CsvReader.parse(headerString);// CSV parse işlemi yapıldı
			csv.readRecord();
			String mic = "XXXX";
			String addDefCode = "A";
			if (csv.getValues().length != 3)
				throw new KSPException(ErrorConstants.YF47_errorCode, "");
			String paramDate = csv.get(0);
			String paramIsin = csv.get(1);
			String paramMbrId = csv.get(2);
			String paramMbrOid = MutualFundUtil.getMemberById(paramMbrId).getAsString(MutualFundConstants.LBL_MBR_OID);
			// Controlling file attributes physicaly
			if (fileName.equals(""))
				throw new KSPException(ErrorConstants.CSV02_errorCode, "");
			variables = fileName.split(fileNameSplitChar);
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
			SP serviceSP = new SP();
			try { // Tarih formatı düzgün olmalı
				new MKKDateTime(fileDate);
			}
			catch (KSPException ex) {
				throw new KSPException(ErrorConstants.YF31_errorCode, "");
			}
			if (!fileMemberId.equals(senderMbrId)) // Dosya ismindeki mbrid ile
													// mesajı yollayan üye aynı
													// mı
				throw new KSPException(ErrorConstants.YF32_errorCode, "");
			if (!fileDate.equals(msgDate)) // Dosya ismindeki tarih ile mesajin
											// yollandigi tarih ayni mi
				throw new KSPException(ErrorConstants.YF33_errorCode, "");
			if (!paramIsin.equals(fileIsin)) // Dosya ismindeki isin ile
												// dosyanin ilk satirindan gelen
												// isin ayni mi
				throw new KSPException(ErrorConstants.YF30_errorCode, "");
			serviceSP.put("ISIN", fileIsin);
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			SP isinSP = ServiceExecuter.execute(serviceSP);
			String isinMbrIdOid = MutualFundUtil.getMemberById(csvSP.getAsString(MutualFundConstants.LBL_SENDER_MEMBER))
					.getAsString(MutualFundConstants.LBL_MBR_OID);
			serviceSP.clear();
			String fileMbrOid = MutualFundUtil.getMemberById(fileMemberId).getAsString(MutualFundConstants.LBL_MBR_OID);
			if (!fileMbrOid.equals(isinMbrIdOid)) // dosya ismindeki isin kodu
													// ile ihraçcısı farklı
													// olmamalıdır
				throw new KSPException(ErrorConstants.YF37_errorCode, "");
			try { // Tarih formatı düzgün olmalı
				new MKKDateTime(paramDate);
			}
			catch (KSPException ex) {
				throw new KSPException(ErrorConstants.YF38_errorCode, "");
			}
			MKKDateTime paramFileDate = new MKKDateTime(paramDate);
			if (!MKKDateTimeUtil.isLessThanOrEqualToDate(paramFileDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.YF39_errorCode, "");

			// Gönderen üye kontrolü
			serviceSP.put(MutualFundConstants.LBL_USER_TYPE, csvSP.getAsString("SENDER_TYPE"));
			serviceSP.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			serviceSP.put(MutualFundConstants.LBL_MSG_FUNCTION, KSPConstants.PURPOSE_BATCH_MF);
			serviceSP.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG); // S
																								// sender,
																								// R
																								// receiver
			serviceSP.put(MutualFundConstants.LBL_MIC_CODE, mic);
			serviceSP.put(MutualFundConstants.LBL_MEMBER_ID, senderMbrId);
			// Gönderen üye ihraçcı olmalıdır.
			SP senderMemberSP = MutualFundUtil.validateMember(serviceSP);
			if (!KSPConstants.IHRACCI.equals(senderMemberSP.getAsString("MBR_CLASS_CODE")))
				throw new KSPException(ErrorConstants.U027_errorCode, "Üyenin türü ihraccı olmalıdır.");
			// Alıcı üye kontrolü
			serviceSP.clear();
			serviceSP.put(MutualFundConstants.LBL_USER_TYPE, csvSP.getAsString("SENDER_TYPE"));// mbrType2);//YFConstants.BLANK);
			serviceSP.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			serviceSP.put(MutualFundConstants.LBL_MSG_FUNCTION, KSPConstants.PURPOSE_BATCH_MF);
			serviceSP.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.S_FLAG);
			serviceSP.put(MutualFundConstants.LBL_MIC_CODE, mic);
			serviceSP.put(MutualFundConstants.LBL_MEMBER_ID, paramMbrId);
			MutualFundUtil.validateMember(serviceSP);
			// İhraçcı üye için hesap kontrolü
			String frmAccOid = MutualFundUtil.getAccountByClass(senderMbrId, KSPConstants.IHRACCI_STLBLR_PYLR_HSB)
					.getAsString(MutualFundConstants.LBL_ACC_OID);
			serviceSP.clear();
			serviceSP.put(MutualFundConstants.LBL_USER_TYPE, csvSP.getAsString("SENDER_TYPE"));// mbrType);//YFConstants.BLANK);
			serviceSP.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			serviceSP.put(MutualFundConstants.LBL_MSG_FUNCTION, KSPConstants.PURPOSE_BATCH_MF);
			serviceSP.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, MutualFundConstants.BLANK);
			serviceSP.put(MutualFundConstants.LBL_ACC_OID, frmAccOid);
			MutualFundUtil.validateAccount(serviceSP);
			// ISIN geçerlilik kontrolü
			MutualFundUtil.validateISIN(paramIsin, mic, MutualFundConstants.BLANK, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_NEW_MF);
			// ISIN KODU Yatırım Fonu olmalıdır.
			serviceSP.clear();
			serviceSP.put(MutualFundConstants.LBL_ISIN, paramIsin);
			serviceSP = MutualFundUtil.isIsinFonDefined(serviceSP);
			if (serviceSP.getAsString("EXIST").equals("false"))
				throw new KSPException(ErrorConstants.H025_errorCode, "");
			String investorMemberOid = MutualFundUtil.getSecIsin(paramIsin).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			String investorMember = MutualFundUtil.getMemberByOid(investorMemberOid).getAsString(MutualFundConstants.LBL_MBR_ID);
			if (!investorMember.equals(senderMbrId)) {
				throw new KSPException(ErrorConstants.H022_errorCode);
			}

			SP invAccNoSP = MutualFundUtil.getAccountByOid(frmAccOid);
			if (StringUtils.equals(invAccNoSP.getAsString("ACC_CLASS"), KSPConstants.FON_DEPO_HESABI)
					&& !StringUtils.equals(isinSP.getAsString("DET_CLASS_CODE"), MutualFundConstants.LIKIT_FON)) {
				throw new KSPException(ErrorConstants.YF35_errorCode);
			}

			// Ek Tanım kontrolü
			serviceSP.clear();
			serviceSP.put(MutualFundConstants.LBL_ADD_DEF_CODE, addDefCode);
			serviceSP.put(MutualFundConstants.LBL_USER_TYPE, csvSP.getAsString("SENDER_TYPE"));// mbrType);//YFConstants.BLANK);
			serviceSP.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			serviceSP.put(MutualFundConstants.LBL_MSG_FUNCTION, KSPConstants.PURPOSE_BATCH_MF);
			serviceSP.put(MutualFundConstants.LBL_MBR_ID, senderMbrId);
			serviceSP.put(MutualFundConstants.LBL_SENDER_RECEIVER, MutualFundConstants.S_FLAG);
			MutualFundUtil.validateAddDefCode(serviceSP);
			// İşlem yapan üye ihraçcı tarafından yetkilendirildi mi ?
			if (!senderMbrId.equals(paramMbrId)) {
				String isinMicOid = MutualFundUtil.getSecurityByIsinMic(paramIsin, mic).getAsString(MutualFundConstants.LBL_ISIN_MIC_OID);
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select mf from MfundMbrParams as mf where mf.mbrIdOid=:mbrIdOid and mf.isinMicOid=:isinMicOid");
				query.setParameter("mbrIdOid", paramMbrOid);
				query.setParameter("isinMicOid", isinMicOid);
				List resultList = query.list();
				if (resultList.size() != 1)
					throw new KSPException(ErrorConstants.YF03_errorCode, "");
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

}
