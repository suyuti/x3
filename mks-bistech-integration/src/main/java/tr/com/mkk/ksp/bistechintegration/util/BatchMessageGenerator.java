package tr.com.mkk.ksp.bistechintegration.util;

import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Calendar;
import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import swiftNetBusinessEnvelope.RequestPayloadType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01;
import x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code;
import x05.x001.x023.isoStdIso20022TechXsdSese.MatchingStatus1Code;
import x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42;
import x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25;
import x05.x001.x023.isoStdIso20022TechXsdSese.ReceiveDelivery1Code;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14;
import x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11;
import x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9;

@Component(name = MksComponent.BistechIntegration)
public class BatchMessageGenerator {

	/**
	 * Sadece Test ortamlarında kullanılmalıdır !! <b>Servis adi: </b> GENERATE_MESSAGE_AS120_BATCH_FTP_FILE <br>
	 * <b>Amac: </b>Bistech yük testleri kapsamında, FTP'den okunan csv dosyanın her satırına karşılık veritabanına 1 kayıt yazar <br>
	 * <b>Spect: </b> - <br>
	 * <b>Input: </b> - <br>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return void
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GENERATE_MESSAGE_AS120_BATCH_FTP_FILE)
	public void processAS120BatchFile(SP spin) throws KSPException {
		String fileNameFilter = "AS120_BATCH.csv";

		HashMap<String, File> fileMap = FtpUtil.getFilesFromFTPWithFilter(FtpParams.FTP_HOST_MKK_SITE_GENERATE_MESSAGE_PATH, fileNameFilter, "CSV");
		if (fileMap != null && fileMap.keySet().size() > 0) {
			String fileName = String.valueOf((fileMap.keySet().toArray())[0]);
			File fileFromFTP = fileMap.get(fileName);
			String ftpContent = FileUtil.readTextFile(fileFromFTP, "ISO-8859-9");

			// Herbir csv satırına karşılık BISTECH_MESSAGES a 1 satır insert
			// eder.
			saveAS120FTPBatchMessage(ftpContent);
		}
	}

	private static void saveAS120FTPBatchMessage(String ftpContent) throws KSPException {
		if (StringUtils.isEmpty(ftpContent))
			return;

		try {
			String[][] csv = CsvReader.parseAsMatrix(ftpContent);
			String msg;
			int index = 0;
			for (String[] csvRow : csv) {
				try {
					msg = createSeSe23Message(csvRow[0], csvRow[1], csvRow[2], csvRow[3], csvRow[4], csvRow[5], csvRow[6], csvRow[7],
							csvRow[8], csvRow[9], csvRow[10], csvRow[11], csvRow[12]);
					SP serviceSP = new SP().setServiceName(MksServiceEnum.BISTECH_SAVE_MQ_MESSAGE);
					serviceSP.put("MESSAGE", msg);
					ServiceExecuter.execute(serviceSP);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, index + ". mesaj tabloya yazılırken hata alınmıştır!", null);
				}
				catch (ParseException e) {
					MkkLogger.log(MkkLevel.WARN, index + ". mesaj için settlementDate parse edilirken hata alınmıştır!", null);
				}

				index++;
			}
		}
		catch (IOException e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static String createSeSe23Message(String dpstryId, String bizMsgID, String txID, String fromBicfi, String toBicfi, String sttlmDate,
			String isin, String quantity, String accountOwnerBic, String sfkpgAccountID, String sctiesTxTpId, String sttlmBic, String sfkpgAccountId)
					throws ParseException, IOException {
		final String MSG_DEF_ID = "sese.023.001.05";
		Calendar settlementDate = Calendar.getInstance();
		settlementDate.setTime(MKKDateTimeUtil.parseMKKDateFormattedString(sttlmDate));
		Calendar today = Calendar.getInstance();

		RequestPayloadDocument messageDocument = RequestPayloadDocument.Factory.newInstance();
		RequestPayloadType messageRequestPayloadType = messageDocument.addNewRequestPayload();

		// Application Header
		BusinessApplicationHeaderV01 appHdr = messageRequestPayloadType.addNewAppHdr();
		appHdr.setBizMsgIdr(bizMsgID);
		appHdr.setMsgDefIdr(MSG_DEF_ID);
		appHdr.setCreDt(today);

		// Fr\FIId\FinInstnId\BICFI
		appHdr.addNewFr().addNewFIId().addNewFinInstnId().setBICFI(fromBicfi);

		// To\FIId\FinInstnId\BICFI
		appHdr.addNewTo().addNewFIId().addNewFinInstnId().setBICFI(toBicfi);

		SecuritiesSettlementTransactionInstructionV05 sctiesSttlmTxInstr = messageRequestPayloadType.addNewDocument().addNewSctiesSttlmTxInstr();
		sctiesSttlmTxInstr.setTxId(txID);

		// SttlmTpAndAddtlParams
		SettlementTypeAndAdditionalParameters9 sttlmTpAndAddtlParams = sctiesSttlmTxInstr.addNewSttlmTpAndAddtlParams();
		sttlmTpAndAddtlParams.setSctiesMvmntTp(ReceiveDelivery1Code.DELI);
		sttlmTpAndAddtlParams.setPmt(DeliveryReceiptType2Code.FREE);

		// SttlmTpAndAddtlParams\TradDtls
		SecuritiesTradeDetails33 tradDtls = sctiesSttlmTxInstr.addNewTradDtls();
		tradDtls.addNewSttlmDt().addNewDt().setDt(settlementDate);
		tradDtls.addNewMtchgSts().setCd(MatchingStatus1Code.MACH);

		// SttlmTpAndAddtlParams\FinInstrmId
		SecurityIdentification14 finInstrmId = sctiesSttlmTxInstr.addNewFinInstrmId();
		finInstrmId.setISIN(isin);

		// SttlmTpAndAddtlParams\SttlmQty\Qty\Unit
		QuantityAndAccount25 qtyAndAcctDtls = sctiesSttlmTxInstr.addNewQtyAndAcctDtls();
		qtyAndAcctDtls.addNewSttlmQty().addNewQty().setUnit(new BigDecimal(quantity));

		// SttlmTpAndAddtlParams\AcctOwnr\AnyBIC
		qtyAndAcctDtls.addNewAcctOwnr().setAnyBIC(accountOwnerBic);

		// SttlmTpAndAddtlParams\SfkpgAcct\Id
		qtyAndAcctDtls.addNewSfkpgAcct().setId(sfkpgAccountID);

		// SttlmParams
		sctiesSttlmTxInstr.addNewSttlmParams().addNewSctiesTxTp().addNewPrtry().setId(sctiesTxTpId);

		SettlementParties11 rcvgSttlmPties = sctiesSttlmTxInstr.addNewRcvgSttlmPties();
		rcvgSttlmPties.addNewDpstry().addNewId().setAnyBIC(dpstryId);
		PartyIdentificationAndAccount42 pty1 = rcvgSttlmPties.addNewPty1();
		pty1.addNewId().setAnyBIC(sttlmBic);
		pty1.addNewSfkpgAcct().setId(sfkpgAccountId);

		return getXMLStr(messageDocument);

	}

	private static String getXMLStr(XmlObject messageDocument) throws IOException {
		// Convert to String
		XmlOptions options = new XmlOptions();
		options.setSavePrettyPrint();
		options.setUseDefaultNamespace();
		StringWriter sw = new StringWriter();
		messageDocument.save(sw, options);

		return sw.toString();

	}

}