package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DibsASTradeBatch;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Dibs)
public class DibsAS10BATCHCSV implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_AS10_BATCH_CSV)
	public SP processMessage_BATCH_TRADE_CSV(SP orderSP) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		CsvReader csv = null;
		try {
			String msgOID = orderSP.getAsString(DIBSConstants.LBL_MESSAGE_OID);
			String sender = orderSP.getAsString(DIBSConstants.LBL_SENDER);
			String senderMember = orderSP.getAsString(DIBSConstants.LBL_SENDER_MEMBER);

			SP privilage = new SP();

			privilage.put("SENDER", sender);
			privilage.put("TYPE", KSPConstants.DIBS);
			privilage.put("PURPOSE", DIBSConstants.AS10_PURPOSE_BATCH_CSV);
			privilage.put("SENDER_MEMBER", senderMember);

			SP authBag = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Bu işlem için yetki yok");
			}

			SP msgFuncOut = DIBSUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(KSPConstants.DIBS, DIBSConstants.AS10_PURPOSE_BATCH_CSV);

			csv = CsvReader.parse(orderSP.getAsString(DIBSConstants.LBL_CSV));
			int csvOrderSize = CsvUtil.getCsvRowCount(orderSP.getAsString(DIBSConstants.LBL_CSV));

			String[][] csvError = CsvReader.parseAsMatrix(orderSP.getAsString(DIBSConstants.LBL_CSV_ERROR));
			int csvErrorOrderSize = csvError != null ? csvError.length : 0;

			DIBSUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvOrderSize + csvErrorOrderSize));
			session = HibernateUtil.getSession();
			SP tempSp = new SP();

			// Batch tablosuna kaydetme işlemleri
			while (csv.readRecord()) {

				String orderNo = csv.get(0).toString();
				String mbrId = csv.get(1).toString();
				String mbrAccNo = csv.get(2).toString();
				String invAccNo = csv.get(3).toString();
				String MIC = csv.get(4).toString();
				String ISIN = csv.get(5).toString();
				String addDefCode = csv.get(6).toString();
				String bsFlag = csv.get(7).toString();
				String opType = csv.get(8).toString();
				String amount = csv.get(9).toString();
				String description = csv.get(10).toString();

				DibsASTradeBatch dibsASTradeBatch = new DibsASTradeBatch();

				dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_GR);
				dibsASTradeBatch.setOrderNo(new BigDecimal(orderNo));
				dibsASTradeBatch.setMbrId(mbrId);

				if (!mbrId.equals(senderMember)) {
					dibsASTradeBatch.setErrorCode(DB045_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}

				

				if (DIBSUtil.call_ACCOUNT_GET_MEMBER("",mbrId,"").isEmpty()) {
					dibsASTradeBatch.setErrorCode(U001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setMbrIdOid(DIBSUtil.call_ACCOUNT_GET_MEMBER("",mbrId,"").getAsString("MBR_OID"));

				dibsASTradeBatch.setMbrAccNo(mbrAccNo);

				// CSD_ACC_ID_OID
				tempSp = new SP();
				tempSp = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
				String mbrAccOid = "";
				if (tempSp.isEmpty()) {
					if (bsFlag.equals(DIBSConstants.AS_FLAG_S))
						dibsASTradeBatch.setErrorCode(Y179_errorCode);
					else if (bsFlag.equals(DIBSConstants.AS_FLAG_B))
						dibsASTradeBatch.setErrorCode(Y001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else {
					dibsASTradeBatch.setCsdAccIdOid(tempSp.get("ACC_OID").toString());
					mbrAccOid = tempSp.getAsString("ACC_OID");
				}

				dibsASTradeBatch.setInvAccNo(invAccNo);

				// INV_ACC_ID_OID
				tempSp = new SP();
				tempSp = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, invAccNo);
				String invAccOid = "";
				if (tempSp.isEmpty()) {
					if (bsFlag.equals(DIBSConstants.AS_FLAG_B))
						dibsASTradeBatch.setErrorCode(Y179_errorCode);
					else if (bsFlag.equals(DIBSConstants.AS_FLAG_S))
						dibsASTradeBatch.setErrorCode(Y001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else {
					dibsASTradeBatch.setInvAccIdOid(tempSp.get("ACC_OID").toString());
					invAccOid = tempSp.getAsString("ACC_OID");
				}

				if (StringUtils.equals(mbrAccOid, invAccOid))
					dibsASTradeBatch.setErrorCode(DB056_errorCode);

				dibsASTradeBatch.setMic(MIC);
				dibsASTradeBatch.setIsin(ISIN);

				// ISIN_MIC_OID
				String isinMicOid = DIBSUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(ISIN, MIC);
				if (isinMicOid == null) {
					dibsASTradeBatch.setErrorCode(H001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setIsinMicOid(isinMicOid);

				dibsASTradeBatch.setAddDefCode(addDefCode);

				// ADD_DEF_CODE_OID
				String addDefCodeOid = DIBSUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(addDefCode);
				if (addDefCodeOid == null) {
					dibsASTradeBatch.setErrorCode(H013_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setAddDefCodeOid(addDefCodeOid);

				dibsASTradeBatch.setBsFlag(bsFlag);
				dibsASTradeBatch.setOpType(opType);
				dibsASTradeBatch.setAmount(new BigDecimal(amount));
				dibsASTradeBatch.setDesc(description);
				dibsASTradeBatch.setMsgIdOid(msgOID);
				dibsASTradeBatch.setOrderNo(new BigDecimal(orderNo.trim()));
				dibsASTradeBatch.setSdrMbrUserCode(sender);
				dibsASTradeBatch.setSenderMbrId(senderMember);
				dibsASTradeBatch.setMsgFunctionOid(msgFuncOut.getAsString("MSG_FUNC_OID"));

				String csvRow = "";
				try {
					csvRow = csv.getRawRecord();
					dibsASTradeBatch.setCsvRow(csvRow);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e);
				}

				if (!StringUtils.isBlank(dibsASTradeBatch.getErrorCode()))
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, orderNo, csvRow,
							new KSPException(dibsASTradeBatch.getErrorCode(), ""));
				else
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, orderNo, csvRow, null);

				session.save(dibsASTradeBatch);
				session.flush();
			}

			for (int orderIndex = 0; orderIndex < csvErrorOrderSize; orderIndex++) {

				String orderNo = csvError[orderIndex][0].toString();
				String mbrId = csvError[orderIndex][1].toString();
				String mbrAccNo = csvError[orderIndex][2].toString();
				String invAccNo = csvError[orderIndex][3].toString();
				String MIC = csvError[orderIndex][4].toString();
				String ISIN = csvError[orderIndex][5].toString();
				String addDefCode = csvError[orderIndex][6].toString();
				String bsFlag = csvError[orderIndex][7].toString();
				String opType = csvError[orderIndex][8].toString();
				String amount = csvError[orderIndex][9].toString();
				String description = csvError[orderIndex][10].toString();
				String errorCode = csvError[orderIndex][11].toString();

				DibsASTradeBatch dibsASTradeBatch = new DibsASTradeBatch();

				dibsASTradeBatch.setOrderNo(new BigDecimal(orderNo));
				dibsASTradeBatch.setMbrId(mbrId);

				if (DIBSUtil.call_ACCOUNT_GET_MEMBER("", mbrId, "").isEmpty()) {
					dibsASTradeBatch.setErrorCode(U001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setMbrIdOid(DIBSUtil.call_ACCOUNT_GET_MEMBER("", mbrId, "").getAsString("MBR_OID"));

				dibsASTradeBatch.setMbrAccNo(mbrAccNo);

				// CSD_ACC_ID_OID
				tempSp = new SP();
				tempSp = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
				if (tempSp.isEmpty()) {
					if (bsFlag.equals(DIBSConstants.AS_FLAG_S))
						dibsASTradeBatch.setErrorCode(Y179_errorCode);
					else if (bsFlag.equals(DIBSConstants.AS_FLAG_B))
						dibsASTradeBatch.setErrorCode(Y001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setCsdAccIdOid(tempSp.get("ACC_OID").toString());

				dibsASTradeBatch.setInvAccNo(invAccNo);

				// INV_ACC_ID_OID
				tempSp = new SP();
				tempSp = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, invAccNo);
				if (tempSp.isEmpty()) {
					if (bsFlag.equals(DIBSConstants.AS_FLAG_B))
						dibsASTradeBatch.setErrorCode(Y179_errorCode);
					else if (bsFlag.equals(DIBSConstants.AS_FLAG_S))
						dibsASTradeBatch.setErrorCode(Y001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setInvAccIdOid(tempSp.get("ACC_OID").toString());

				dibsASTradeBatch.setMic(MIC);
				dibsASTradeBatch.setIsin(ISIN);

				// ISIN_MIC_OID
				String isinMicOid = DIBSUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(ISIN, MIC);
				if (isinMicOid == null) {
					dibsASTradeBatch.setErrorCode(H001_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setIsinMicOid(isinMicOid);

				dibsASTradeBatch.setAddDefCode(addDefCode);

				// ADD_DEF_CODE_OID
				String addDefCodeOid = DIBSUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(addDefCode);
				if (addDefCodeOid == null) {
					dibsASTradeBatch.setErrorCode(H013_errorCode);
					dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);
				}
				else
					dibsASTradeBatch.setAddDefCodeOid(addDefCodeOid);

				dibsASTradeBatch.setBsFlag(bsFlag);
				dibsASTradeBatch.setOpType(opType);
				dibsASTradeBatch.setAmount(new BigDecimal(amount));
				dibsASTradeBatch.setDesc(description);
				dibsASTradeBatch.setMsgIdOid(msgOID);
				dibsASTradeBatch.setOrderNo(new BigDecimal(orderNo.trim()));
				dibsASTradeBatch.setSdrMbrUserCode(sender);
				dibsASTradeBatch.setSenderMbrId(senderMember);
				dibsASTradeBatch.setMsgFunctionOid(msgFuncOut.getAsString("MSG_FUNC_OID"));
				dibsASTradeBatch.setErrorCode(errorCode);
				dibsASTradeBatch.setStatusCode(DIBSConstants.DIBS_TRADE_BATCH_OK);

				// CSV Logging
				String csvRow = csv.get(0);
				dibsASTradeBatch.setCsvRow(csvRow);

				if (!StringUtils.isBlank(dibsASTradeBatch.getErrorCode()))
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, orderNo, csvRow,
							new KSPException(dibsASTradeBatch.getErrorCode(), ""));
				else
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, orderNo, csvRow, null);

				session.save(dibsASTradeBatch);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
}