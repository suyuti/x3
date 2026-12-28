package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;

public class YF10CsvValidator extends PreCsvValidator {

	public void validateCSV(SP csvSP) throws KSPException {
		String fileNameSplitChar = "_";// Character to get variables from
										// filename by spliting
		String[] variables = null;

		try {
			// Ortak CSV yapısında oluşturulan mesaj bilgileri spIn den alınır
			String fileName = csvSP.existsKey("FILE_NAME") ? csvSP.getAsString("FILE_NAME") : "";
			String senderMbrId = csvSP.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String msgDate = csvSP.getAsString(MutualFundConstants.LBL_RECEIVED_DATE);

			if (fileName.equals(""))
				throw new KSPException(ErrorConstants.CSV02_errorCode);
			variables = fileName.split(fileNameSplitChar);
			if (variables.length != 3)
				throw new KSPException(ErrorConstants.CSV5_errorCode, " İletilen CSV dosyasının ismi TARIH_UYEKODU_SIRANO şeklinde olmalıdır.");
			String tarih = variables[0];
			String uyeKodu = variables[1];
			String siraNo = variables[2];

			try {
				new BigDecimal(siraNo);
			}
			catch (NumberFormatException ex) {
				throw new KSPException(ErrorConstants.CSV5_errorCode, " İletilen CSV dosyasının ismi TARIH_UYEKODU_SIRANO şeklinde olmalıdır.");
			}

			if (!variables[0].toString().equals(new MKKDateTime(true).toDateString()))
				throw new KSPException(ErrorConstants.YF33_errorCode, " Mesajın iletildiği tarih ile dosya isminde yer alan tarih aynı olmalıdır.");

			try { // Tarih formatı düzgün olmalı
				new MKKDateTime(tarih);
			}
			catch (KSPException ex) {
				throw new KSPException(ErrorConstants.YF31_errorCode, "");
			}
			if (!uyeKodu.equals(senderMbrId)) // Dosya ismindeki mbrid ile
												// mesajı yollayan üye aynı mı
				throw new KSPException(ErrorConstants.YF32_errorCode, "");
			if (!tarih.equals(msgDate)) // Dosya ismindeki tarih ile mesajin
										// yollandigi tarih ayni mi
				throw new KSPException(ErrorConstants.YF33_errorCode, "");

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

	}

}
