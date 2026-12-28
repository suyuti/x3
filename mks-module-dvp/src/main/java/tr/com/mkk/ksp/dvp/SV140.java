package tr.com.mkk.ksp.dvp;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CASH_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXRC_EXSC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INSTRUCTION_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PIECE_BLOCKAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
/**
 * @author memek
 *
 */
@Component(name = MksComponent.DVP)
public class SV140 implements KSPConstants {

	private static final String OUTPUT_FILE_POSTFIX = "_RESPONSE.csv";
	private static final String OUTPUT_HEADER       = "OrderSeqNo,Function,EndtoEndid,Settlementdate,Dbtr,Cdtr,DbtrAcc,CdtrAcc,Isin,Quantity,ErrorCode\n";

	@MksService(serviceName = MksServiceEnum.SV140_PROCESS_CSV)
	public SP processCSV(SP spIn) throws KSPException {
		CsvReader csvReader = null;
		try {
			// Parse CSV for processing
			csvReader = CsvReader.parse(spIn.getAsString(PARAM_KEY_CSV));

			String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String responseFileName = spIn.getAsString(PARAM_KEY_FILE_NAME).concat(OUTPUT_FILE_POSTFIX);

			String dbtr = "";
			String dbtrAcc = "";
			String isin = "";
			String mic = "";
			String csvRow = "";
			String orderSeqNo = "";
			String returnMessage = "";
			String function = "";
			String endtoEndid = "";
			String cdtr= "";
			String cdtrAcc= "";
			String quantity = "";
			KSPException throwedException;
			List<String> resultList = new ArrayList<>();

			SP orderSP = new SP(spIn);
			orderSP.remove(PARAM_KEY_CSV);

			while (csvReader.readRecord()) {
				try {
					csvRow = csvReader.getRawRecord();

					orderSeqNo = csvReader.get(0);
					function = csvReader.get(1);
					endtoEndid = csvReader.get(2);
					// 3.parametre olan settlementDate kullanilmiyor !
					dbtr = csvReader.get(4);
					cdtr = csvReader.get(5);
					dbtrAcc = csvReader.get(6);
					cdtrAcc = csvReader.get(7);
					isin = csvReader.get(8);
					quantity = csvReader.get(9);
					mic = DVPUtil.getMicByIsin(isin);
					throwedException = null;

					if (DVPConstants.TVS_SV_FUNCTION_EXRS.equals(function)) {
						orderSP.setServiceName(MksServiceEnum.SV120_TRANSFER_TAKASBANK_INSERT_ORDER);
						orderSP.put(PARAM_KEY_ORDER_INDEX, orderSeqNo);
						orderSP.put(PARAM_KEY_CONTRACT_NO, endtoEndid);
						orderSP.put(PARAM_KEY_ISIN, isin);
						orderSP.put(PARAM_KEY_MIC, mic);
						orderSP.put(PARAM_KEY_RCV_ACC_NO, cdtrAcc);
						orderSP.put(PARAM_KEY_RCV_SUB_ACC_NO, SERBEST);
						orderSP.put(PARAM_KEY_RCV_MBR_ID, cdtr);
						orderSP.put(PARAM_KEY_SEC_UNIT, quantity);
						orderSP.put(PARAM_KEY_SDR_ACC_NO, dbtrAcc);
						orderSP.put(PARAM_KEY_SDR_SUB_ACC_NO, SERBEST);
						orderSP.put(PARAM_KEY_SDR_MBR_ID, dbtr);
						orderSP.put(PARAM_KEY_VALOR_DATE, MKKDateTimeUtil.formatAsMKKDateDash());
						orderSP.put(PARAM_KEY_IS_PIECE_BLOCKAGE, EVET);
						orderSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE, EK_TANIM_ACIK);
						orderSP.put(PARAM_KEY_INSTRUCTION_STATUS, ANLIK_BAKIYE_KADAR);
						orderSP.put("senderBIC", "");
						orderSP.put("rcvBIC", "");
						orderSP.put(PARAM_KEY_CASH_AMOUNT, "0");
						orderSP.put(PARAM_KEY_BLOCKAGE_TX_ID, "");
					}
					else if (DVPConstants.TVS_SV_FUNCTION_EXRO.equals(function)) {
						orderSP.setServiceName(MksServiceEnum.SV121_DVP_UPDATE_BLOCAGE);
						orderSP.put(PARAM_KEY_ORDER_INDEX, orderSeqNo);
						orderSP.put(PARAM_KEY_CONTRACT_NO, endtoEndid);
						orderSP.put(PARAM_KEY_IS_PIECE_BLOCKAGE, EVET);
						orderSP.put(PARAM_KEY_SEC_UNIT, quantity);
					}
					else if (DVPConstants.TVS_SV_FUNCTION_EXST.equals(function)) {
						orderSP.setServiceName(MksServiceEnum.SV_WS_TAKASBANK_REALIZE_BISTECH);
						orderSP.put(PARAM_KEY_ORDER_INDEX, orderSeqNo);
						orderSP.put(PARAM_KEY_CONTRACT_NO, endtoEndid);
						orderSP.put(PARAM_KEY_ISIN, isin);
						orderSP.put(PARAM_KEY_MIC, mic);
						orderSP.put(PARAM_KEY_RCV_MBR_ID, cdtr);
						orderSP.put(PARAM_KEY_RCV_ACC_NO, cdtrAcc);
						orderSP.put(PARAM_KEY_SEC_UNIT, quantity);
						orderSP.put(PARAM_KEY_SDR_MBR_ID, dbtr);
						orderSP.put(PARAM_KEY_SDR_ACC_NO, dbtrAcc);
						orderSP.put(PARAM_KEY_IS_PIECE_BLOCKAGE, EVET);
						orderSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE, EK_TANIM_ACIK);
						orderSP.put(PARAM_KEY_SENDER_REF, spIn.get(PARAM_KEY_SENDER_REFERENCE));
						orderSP.put(PARAM_KEY_VALOR_DATE, MKKDateTimeUtil.formatAsMKKDateDash());
						orderSP.put(PARAM_KEY_TX_ID, "");
					}
					else if (DVPConstants.TVS_SV_FUNCTION_EXRC.equals(function)) {
						orderSP.setServiceName(MksServiceEnum.SV_SV136_CANCELCONTRACT_APPROVE_BISTECH);
						orderSP.put(PARAM_KEY_ORDER_INDEX, orderSeqNo);
						orderSP.put(PARAM_KEY_BLOCKAGE_TX_ID, endtoEndid);
						orderSP.put(PARAM_KEY_BY_CONTRACT_NO, true);
						orderSP.put(PARAM_KEY_CANCEL_TX_ID, "");
						orderSP.put(PARAM_KEY_EXRC_EXSC, "");
					}

					// Execute Service
					ServiceExecuter.executeInNewTx(orderSP);
				}
				catch (KSPException kspException) {
					throwedException = kspException;
				}

				returnMessage = generateReturnMessage(csvRow, dbtr, dbtrAcc, isin, mic, throwedException);

				// Create message detail record
				MessageDetailUtil.createMessageDetail(messageOid, orderSeqNo, csvRow, throwedException, true, returnMessage);

				// Add to list for output file
				resultList.add(returnMessage);
			}

			// Outputfile Content
			String outputFileContent = OUTPUT_HEADER + StringUtils.join(resultList, CSV_LINE_SEPARATOR);

			// Upload output file
			FileUtil.writeTextToFile(responseFileName, outputFileContent, null);
			FtpUtil.copyTempFileToFTP(FtpParams.SV_OFFLINE_URL, responseFileName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static String generateReturnMessage(String csvRow, String dbtr, String dbtrAcc, String isin, String mic, KSPException exception) throws KSPException {
		String[] incomingFields = csvRow.split(CSV_DELIMITER);
		String[] returnFields = Arrays.copyOf(incomingFields, incomingFields.length - 2);
		String returnMessage = StringUtils.join(returnFields, CSV_DELIMITER);

		BigDecimal balance = BigDecimal.ZERO;

		try {
			balance = DVPUtil.findBalance(dbtr, dbtrAcc, isin, mic, SARTLI_VIRMAN_BLOKAJ);
		}
		catch (KSPException e) {
			exception = e;
		}

		// TotalReservedQuantity
		StringBuilder messageBuilder = new StringBuilder(returnMessage);
		messageBuilder.append(CSV_DELIMITER);
		messageBuilder.append(balance.toString());

		// ErrorCode
		messageBuilder.append(CSV_DELIMITER);
		messageBuilder.append(exception == null ? ErrorConstants._0000_errorCode : exception.getCode());

		return messageBuilder.toString();
	}
}