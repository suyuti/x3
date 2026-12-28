package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_KABUL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.LOCK_RETRY_COUNT;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.hibernate.LockMode;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlBatch;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Rehin Teminat Giriş/Çıkış kapsamında yer alan "CSV yolu ile Rehin Teminat Giriş/Çıkış" ekranının fonksiyonlarını çalıştıran metotların classı.
 */

@Component(name = MksComponent.Collateral)
public class RT1020CSV implements ErrorConstants, KSPConstants {

	/**
	 * MKK_RT_PL_ENTRY_OR_EXIT_CSV
	 * 
	 * RT1020 CSV den gelen mesajı işleyen metod.
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_RT_PL_ENTRY_OR_EXIT_CSV)
	public SP processCSV(SP spIn) throws KSPException {
		CsvReader csvReader = null;
		
		try {
			csvReader = CsvReader.parse(spIn.getAsString(PARAM_KEY_CSV));
			spIn.remove(PARAM_KEY_CSV);
			
			SP serviceSP = new SP(spIn);
			serviceSP.setServiceName(MksServiceEnum.MKK_RT_CREATE_PL_BATCH);
			while (csvReader.readRecord()) {
		        serviceSP.put(PARAM_KEY_ORDER_NO              , csvReader.get(0));   // RtOrderNo
			    serviceSP.put(PARAM_KEY_OP_TYPE               , csvReader.get(1));   // OpType
				serviceSP.put(PARAM_KEY_MKK_RT_VALOR_DATE     , csvReader.get(2));   // ValorDate
				serviceSP.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE  , csvReader.get(3));   // FromMbrCode
				serviceSP.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT   , csvReader.get(4));   // FromAcc
				serviceSP.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, csvReader.get(5));   // FromSubAcc
				serviceSP.put(PARAM_KEY_MKK_RT_TO_MBR_CODE    , csvReader.get(6));   // ToMbrCode
				serviceSP.put(PARAM_KEY_MKK_RT_TO_ACCOUNT     , csvReader.get(7));   // ToAcc
				serviceSP.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT  , csvReader.get(8));   // ToSubAcc
				serviceSP.put(PARAM_KEY_MKK_RT_PL_REASON      , csvReader.get(9));   // PlReason
				serviceSP.put(PARAM_KEY_SENDER_REF            , csvReader.get(10));  // SenderRef
				serviceSP.put(PARAM_KEY_MKK_RT_MIC            , csvReader.get(11));  // Mic
				serviceSP.put(PARAM_KEY_MKK_RT_ISIN           , csvReader.get(12));  // Isin
				serviceSP.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE   , csvReader.get(13));  // AddDefCode
				serviceSP.put(PARAM_KEY_MKK_RT_AMOUNT         , csvReader.get(14));  // Amount
				serviceSP.put(PARAM_KEY_MKK_RT_EXP            , csvReader.get(15));  // Explanation
				serviceSP.put(PARAM_KEY_CSV_ROW               , csvReader.getRawRecord());      // Csv Row
				serviceSP.put(PARAM_KEY_ORDER_INDEX           , csvReader.getCurrentRecord());  // Csv Order Index
				
				ServiceExecuter.execute(serviceSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csvReader != null)
				csvReader.close();
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_RT_CREATE_PL_BATCH)
	public SP createPlBatch(SP spin) throws KSPException {
		try {
			// MessageParams
			String msgOID         = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String messageId      = spin.getAsString(MESSAGE_PARAM_MESSAGE_ID);
			String messageFuncOid = spin.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID);
			String senderMember   = spin.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE);
			String purpose        = spin.getAsString(MESSAGE_PARAM_PURPOSE);
			String sender         = spin.getAsString(MESSAGE_PARAM_SENDER_USER);
			String type           = spin.getAsString(MESSAGE_PARAM_TYPE);
			String senderType     = spin.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);
			
			// ServiceParams
			String fromMbrCode    = spin.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE);
			String fromAccount    = spin.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT);
			String isin           = spin.getAsString(PARAM_KEY_MKK_RT_ISIN);
			String toSubAccNo     = spin.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT);
			String toMbrCode      = spin.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);
			String toAccount      = spin.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT);
			
			PlBatch plBatch = new PlBatch();
			plBatch.setMsgIdOid(msgOID);
			plBatch.setMsgFuncOid(messageFuncOid);
			plBatch.setMsgId(new BigDecimal(messageId));
			plBatch.setSender(sender);
			plBatch.setSenderMember(senderMember);
			plBatch.setRtType(type);
			plBatch.setUserType(senderType);
			plBatch.setRtPurpose(purpose);
			plBatch.setIndex(spin.get(PARAM_KEY_ORDER_INDEX).toBigDecimal().add(BigDecimal.ONE));
			plBatch.setValorDate(spin.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
			plBatch.setFromMbrCode(spin.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			plBatch.setFromAcc(fromAccount);
			plBatch.setFromSubAcc(spin.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
			plBatch.setToMbrCode(toMbrCode);
			plBatch.setToAcc(toAccount);
			plBatch.setToSubAcc(toSubAccNo);
			plBatch.setSenderRef(spin.getAsString(PARAM_KEY_SENDER_REF).toUpperCase());
			plBatch.setRtRef(spin.getAsString(PARAM_KEY_SENDER_REF).toUpperCase());
			plBatch.setRtOrderNo(spin.get(PARAM_KEY_ORDER_NO).toBigDecimal());
			plBatch.setPlReason(spin.getAsString(PARAM_KEY_MKK_RT_PL_REASON));
			plBatch.setMic(spin.getAsString(PARAM_KEY_MKK_RT_MIC));
			plBatch.setIsin(isin);
			plBatch.setAddDefCode(spin.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));
			plBatch.setAmount(spin.get(PARAM_KEY_MKK_RT_AMOUNT).toBigDecimal());
			plBatch.setExplanation(spin.getAsString(PARAM_KEY_MKK_RT_EXP));
			plBatch.setCsvRow(spin.getAsString(PARAM_KEY_CSV_ROW));
			plBatch.setOpType(spin.getAsString(PARAM_KEY_OP_TYPE));
			plBatch.setOpStat(CollateralConstants.GIRIS);
			
			if (spin.getAsString(PARAM_KEY_OP_TYPE).equals(CollateralConstants.RT_GIRIS))
				plBatch.setSecParam(messageId + "-" + fromMbrCode + "-" + fromAccount + "-" + isin);
			else if (spin.getAsString(PARAM_KEY_OP_TYPE).equals(CollateralConstants.RT_CIKIS)) {
				if (toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
					plBatch.setSecParam(messageId + "-" + toMbrCode + "-" + toAccount + "-" + isin);
				else if (toSubAccNo.equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
					plBatch.setSecParam(messageId + "-" + fromMbrCode + "-" + fromAccount + "-" + isin);
			}
			
			Session session = HibernateUtil.getSession();
			session.save(plBatch);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * RT22 ye karşılık gelen metod (performance iyileştirmesinden dolayı ayrı bir metod olarak implement edilmiştir)
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param tempSp
	 * @throws KSPException
	 */
	private static void plExitApproveForRT22(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId    = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String approvedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String sender          = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember    = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String refMessageOid   = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, approvedOrderNo);

			// Lock the object
			CollateralUtil.lockObject(plEntry);

			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String secAddDefOid = plEntry.getSecAdditionalDefOid();

			if (!plEntry.getOpStat().equals(CollateralConstants.GIRIS))
				throw new KSPException(M027_errorCode, "Gönderilen Emirin Durumu Giriş Olmalıdır");

			// TM111
			checkRetransferFlag(fromMemberOid);
						
			String plListOid = CollateralUtil.findPlList(plEntry);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, isinMicOid, secAddDefOid);

			// RT26, B020, B022
			checkPlBalance(plBalance, plEntry.getAmount());
			
			plEntry.setOpStat(CollateralConstants.ONAY);

			session.update(plEntry);
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(MESSAGE_PARAM_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, approvedOrderNo);
			tempSp.put(MESSAGE_PARAM_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(MESSAGE_PARAM_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_MSG_SEQ_NO, approvedOrderNo);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			String rcvMemId = inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put(PARAM_KEY_USER_CODE, sender);
			tempSp.put(PARAM_KEY_MBR_ID, rcvMemId);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_PURPOSE, CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT);
			tempSp = ServiceExecuter.execute(tempSp);

			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put(PARAM_KEY_MSG_FUNC_CODE, CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.REHIN_TEMINAT);
				String msgFuncOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);

				tempSp = new SP();
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, refMessageOid);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, approvedOrderNo);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_MIC, inSp.getAsString(PARAM_KEY_MKK_RT_MIC));
				tempSp.put(PARAM_KEY_MKK_RT_ISIN, inSp.getAsString(PARAM_KEY_MKK_RT_ISIN));
				tempSp.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));

				plExitFirstAcceptForRT24(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * RT24 e karşılık gelen metod. (performance iyileştirmesinden dolayı ayrı bir metod olarak implement edilmiştir)
	 * 
	 * @author aguner
	 * @param tempSp
	 * @throws KSPException
	 */
	private static void plExitFirstAcceptForRT24(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String firstAcceptOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String sender = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String refMessageOid = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, firstAcceptOrderNo);

			// Lock the object
			CollateralUtil.lockObject(plEntry);
			
			if (!(plEntry.getOpStat().equals(CollateralConstants.ONAY) || plEntry.getOpStat().equals(KABUL_DUZELTME)))
				throw new KSPException(M028_errorCode, "Emir Sıra Durumu Onay veya Düzeltme Olmalıdır");

			// TM111
			checkRetransferFlag(plEntry.getMemberBySdrMbrIdOid());
			
			String plListOid = CollateralUtil.findPlList(plEntry);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

			// RT26, B020, B022
			checkPlBalance(plBalance, plEntry.getAmount());

			plEntry.setOpStat(ILK_KABUL);

			session.update(plEntry);
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(MESSAGE_PARAM_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, firstAcceptOrderNo);
			tempSp.put(MESSAGE_PARAM_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(MESSAGE_PARAM_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_MSG_SEQ_NO, firstAcceptOrderNo);
			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put(PARAM_KEY_USER_CODE, sender);
			tempSp.put(PARAM_KEY_MBR_ID, senderMember);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_PURPOSE, CollateralConstants.RT26_PURPOSE_ACCEPT);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put(PARAM_KEY_MSG_FUNC_CODE, CollateralConstants.RT26_PURPOSE_ACCEPT);
				tempSp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.REHIN_TEMINAT);
				String msgFuncOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);

				tempSp.clear();
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, refMessageOid);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, firstAcceptOrderNo);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT26_PURPOSE_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_MIC, inSp.getAsString(PARAM_KEY_MKK_RT_MIC));
				tempSp.put(PARAM_KEY_MKK_RT_ISIN, inSp.getAsString(PARAM_KEY_MKK_RT_ISIN));
				tempSp.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));

				plExitPurposeAcceptForRT26(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * RT26 ya karşılık gelen metod. (performance iyileştirmesinden dolayı ayrı bir metod olarak implement edilmiştir)
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param tempSp
	 * @throws KSPException
	 */
	private static void plExitPurposeAcceptForRT26(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String acceptedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String sender = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String refMessageOid = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, acceptedOrderNo);

			// Lock the object
			CollateralUtil.lockObject(plEntry);
			
			String msgIdOid = plEntry.getMsgIdOid();
			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String fromSubAccOid = plEntry.getSdrSubaccNoOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String isinMicOid = plEntry.getIsinsMicOid();

			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();

			String talimatId = HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID);

			if (!plEntry.getOpStat().equals(ILK_KABUL))
				throw new KSPException(M029_errorCode, "Emir Sıra Numaralarının Durumu KG Olmalıdır");

			String valorDate = plEntry.getValorDate();

			// TM111
			checkRetransferFlag(fromMemberOid);
						
			String plListOid = CollateralUtil.findPlList(plEntry);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

			// RT26, B020, B022
			checkPlBalance(plBalance, plEntry.getAmount());
			
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put(PARAM_KEY_MKK_INST_CODE, KSPConstants.REHIN_TEMINAT_CIKIS_TALIMATI);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(TM260_errorCode, "Sistem Hatası. Talimat Kodu Sistemde Bulunamadı!.");

			String instId = talimatId;
			String instSeqNo = Integer.toString(1);
			String instCodeOid = tempSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String instDate = new MKKDateTime(true).toDateString();
			String addDefCodeOid = plEntry.getSecAdditionalDefOid();
			String instStatus = KSPConstants.ANLIK;
			String instTime = new MKKDateTime(false).toTimeString();
			BigDecimal amount = plEntry.getAmount();
			String startDate = new MKKDateTime(valorDate).toString();
			String startTime = KSPConstants.DEFAULT_INST_START_TIME;
			String endDate = new MKKDateTime(valorDate).toString();
			String endTime = KSPConstants.DEFAULT_INST_END_TIME;
			String pieced = HAYIR;
			BigDecimal priority = new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES);
			BigDecimal csdType  = BigDecimal.ZERO;
			BigDecimal msgSequence = new BigDecimal(plEntry.getMsgSeqNo());

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put(PARAM_KEY_MKK_INST_ID, instId);
			tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO, instSeqNo);
			tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			tempSp.put(PARAM_KEY_MKK_INST_DATE, instDate);
			tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
			tempSp.put(PARAM_KEY_MKK_INST_STATUS, instStatus);
			tempSp.put(PARAM_KEY_MKK_INST_TIME, instTime);
			tempSp.put(PARAM_KEY_MKK_INST_AMOUNT, amount.toString());
			tempSp.put(PARAM_KEY_MKK_INST_REMAINDER, amount.toString());
			tempSp.put(PARAM_KEY_MKK_INST_START_DATE, startDate);
			tempSp.put(PARAM_KEY_MKK_INST_START_TIME, startTime);
			tempSp.put(PARAM_KEY_MKK_INST_END_DATE, endDate);
			tempSp.put(PARAM_KEY_MKK_INST_END_TIME, endTime);
			tempSp.put(PARAM_KEY_MKK_INST_PIECED, pieced);
			tempSp.put(PARAM_KEY_MKK_INST_PRIORITY, priority.toString());
			tempSp.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, toMemberOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, fromMemberOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, toAccountOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_ACC_OID, fromAccountOid);
			tempSp.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, toSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_SUB_OID, fromSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, csdType.toString());
			tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSequence);
			tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
			tempSp.put(PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG, true);

			// Yeni Talimat Oluştur.
			String instOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MKK_INST_OID);

			// Emirin Durumunu Onay Yapalım
			plEntry.setOpStat(KABUL_ONAY);
			plEntry.setInstOid(instOid);

			session.update(plEntry);
			session.flush();

			// Update elus balance log entry record
			CollateralUtil.updateElusEntryRecord(plEntry, instOid, false);

			// Manually adding Elus Isin Balance record after setting instOid
			tempSp.put(PARAM_KEY_MKK_INST_OID, instOid);
			tempSp.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
			ServiceExecuter.execute(tempSp);
			
			String oldBalance = plBalance.getPlBalance().toString();

			// Lock the object
			CollateralUtil.lockObject(plBalance, LockMode.PESSIMISTIC_WRITE, LOCK_RETRY_COUNT * 10);

			if (plBalance.getPlBalance().compareTo(plEntry.getAmount()) >= 0) {
				plBalance.setPlBalance(plBalance.getPlBalance().subtract(plEntry.getAmount()));
				session.update(plBalance);
				session.flush();
			}
			else if (plBalance.getPlBalance().compareTo(plEntry.getAmount()) < 0)
				throw new KSPException(B022_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			tempSp.put(PARAM_KEY_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				if (!((tempSp.getAsString(PARAM_KEY_ADD_DEF_CODE).length() >= 3 && tempSp.getAsString(PARAM_KEY_ADD_DEF_CODE).substring(2, 3).equals("T"))
						|| (tempSp.getAsString(PARAM_KEY_ADD_DEF_CODE).length() >= 3 && tempSp.getAsString(PARAM_KEY_ADD_DEF_CODE).substring(2, 3).equals("H")))) {
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.MKK_HK_UPDATE_RIGHT_USERS);
					tempSp.put(PARAM_KEY_HK_ISIN_MIC_OID, plEntry.getIsinsMicOid());
					tempSp.put(PARAM_KEY_HK_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
					tempSp.put(PARAM_KEY_HK_MBR_ID_OID, plEntry.getMemberByRcvMbrIdOid());
					tempSp.put(PARAM_KEY_HK_ACC_OID, plEntry.getAccountByRcvAccIdOid());
					tempSp.put(PARAM_KEY_HK_SUB_ACC_OID, plEntry.getRcvSubaccNoOid());
					tempSp.put(PARAM_KEY_HK_PL_LIST_OID, plListOid);
					tempSp.put(PARAM_KEY_RT_AMOUNT, plEntry.getAmount());
					tempSp.put(PARAM_KEY_HK_OLD_BALANCE, oldBalance);
					tempSp.put(PARAM_KEY_HK_NEW_BALANCE, plBalance.getPlBalance().toString());
					tempSp.put(MESSAGE_PARAM_SENDER_USER, sender);
					tempSp.put(PARAM_KEY_HK_NEW_MBR_OID, plEntry.getMemberBySdrMbrIdOid());
					tempSp.put(PARAM_KEY_HK_NEW_ACC_OID, plEntry.getAccountBySdrAccIdOid());
					tempSp.put(PARAM_KEY_HK_NEW_SUB_ACC_CODE_OID, plEntry.getSdrSubaccNoOid());

					tempSp = ServiceExecuter.execute(tempSp);
				}
			}
			else
				throw new KSPException(H013_errorCode, "Ek Tanım Sistemde Bulunamadı");

			tempSp.clear();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(MESSAGE_PARAM_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, acceptedOrderNo);
			tempSp.put(MESSAGE_PARAM_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(MESSAGE_PARAM_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			tempSp.put(PARAM_KEY_ALAN_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT));
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, inSp.getAsString(PARAM_KEY_MKK_RT_MIC));
			tempSp.put(PARAM_KEY_ISIN, inSp.getAsString(PARAM_KEY_MKK_RT_ISIN));
			tempSp.put(PARAM_KEY_EK_TANIM, inSp.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT));
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);
			tempSp.put(PARAM_KEY_MSG_SEQ_NO, acceptedOrderNo);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * RT10 orderFreeCheck metoduna karşılık gelen metod. (performance iyileştirmesinden dolayı ayrı bir metod olarak implement edilmiştir)
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param sp
	 * @return
	 * @throws KSPException
	 */
	private static void orderFreeCheckForPLEntry(SP inBag) throws KSPException {
		String fromMember   = inBag.getAsString("fromMember");
		String toMember     = inBag.getAsString("toMember");
		String senderMember = inBag.getAsString("senderMember");
		String fromMbrType  = inBag.getAsString("fromMbrType");
		String toMbrType    = inBag.getAsString("toMbrType");

		// Gönderen Üye ihraççıysa, saklamcı kendisi yada aracı kuruluş olmalıdır.
		if (fromMbrType.equals(KSPConstants.IHRACCI) && toMbrType.equals(KSPConstants.IHRACCI) && !fromMember.equals(toMember))
			throw new KSPException(RT09_errorCode, "Gönderen Üye ihraççıysa saklamacı üye kendisi yada aracı kuruluş olmalıdır.");

		if (toMember.equals(KSPConstants.TAKASBANK_CODE) && !senderMember.equals(KSPConstants.TAKASBANK_CODE))
				throw new KSPException(RT11_errorCode, "Mesajı gönderen üye TVS olmalıdır.");

		if (senderMember.equals(KSPConstants.TAKASBANK_CODE) && !toMember.equals(KSPConstants.TAKASBANK_CODE))
				throw new KSPException(RT12_errorCode, "Mesajı gönderen TVS ise, Saklamacı üye TVS olmalıdır.");

		if (!senderMember.equals(KSPConstants.TAKASBANK_CODE) && !senderMember.equals(KSPConstants.MKK_CODE) && !senderMember.equals(fromMember))
			throw new KSPException(MY04_errorCode, "Mesajı gönderen üye TVS değil ise, Mesajı gönderen üye kodu ile RT gönderen üye kodu aynı olmalıdır.");

	}

	/**
	 * RT12 ye karşılık gelen metod. (performance iyileştirmesinden dolayı ayrı bir metod olarak implement edilmiştir)
	 * 
	 * 
	 * @author aguner
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT12_APPROVE_PL)
	public SP approvePLForRT12(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			// Her Emir İçinde Yer Alan Bilgiler
			String relatedMsgId = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String refMessageOid = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);
			String approvedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String sender = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String fromSubOid = inSp.getAsString(PARAM_KEY_FROM_SUB_ACC_OID);

			// TEKA ALT HESABININ OID SI
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, KSPConstants.TRANSFER_EDILECEK_KIYMETLER);
			tempSp = ServiceExecuter.execute(tempSp);
			String toSubOid = tempSp.get(QUERY_PARAM_SUB_ACC_OID).toString();

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, approvedOrderNo);

			tempSp = new SP();
			tempSp.put(PARAM_KEY_USER_CODE, sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			String userType = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_USER_TYPE);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
			tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getRcvSubaccNoOid());
			ServiceExecuter.execute(tempSp);

			String msgIdOid = plEntry.getMsgIdOid();
			BigDecimal msgSequence = new BigDecimal(plEntry.getMsgSeqNo());
			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String isinMicOid = plEntry.getIsinsMicOid();

			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!(plEntry.getOpStat().equals(CollateralConstants.GIRIS) || plEntry.getOpStat().equals(ONAY_IPTAL)))
				throw new KSPException(M007_errorCode, "Gönderilen Emirin Durumu Giriş veya Onay İptal Olmalıdır");

			if (plEntry.getOpStat().equals(CollateralConstants.GIRIS)) {
				// Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır
				String valorDate = plEntry.getValorDate();
				if (!MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
					throw new KSPException(T086_errorCode, "Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır");

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
				tempSp.put(PARAM_KEY_MKK_INST_CODE, KSPConstants.REHIN_TEMINAT_TRANSFER_EDIL_KIYM_HESAB_AKT_TALIMATI);
				tempSp = ServiceExecuter.execute(tempSp);

				String instCode = tempSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);
				String instDate = new MKKDateTime(true).toDateString();
				String addDefCodeOid = plEntry.getSecAdditionalDefOid();
				String instStatus = KSPConstants.ANLIK;
				String instTime = new MKKDateTime(false).toTimeString();
				BigDecimal amount = plEntry.getAmount();
				String startDate = new MKKDateTime(valorDate).toString();
				String startTime = KSPConstants.DEFAULT_INST_START_TIME;
				String endDate = new MKKDateTime(valorDate).toString();
				String endTime = KSPConstants.DEFAULT_INST_END_TIME;
				String pieced = HAYIR;
				BigDecimal priority = new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES);
				BigDecimal csdType  = BigDecimal.ZERO;

				tempSp.clear();
				tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCode);
				tempSp.put(PARAM_KEY_MKK_INST_DATE, instDate);
				tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
				tempSp.put(PARAM_KEY_MKK_INST_STATUS, instStatus);
				tempSp.put(PARAM_KEY_MKK_INST_TIME, instTime);
				tempSp.put(PARAM_KEY_MKK_INST_AMOUNT, amount.toString());
				tempSp.put(PARAM_KEY_MKK_INST_REMAINDER, amount.toString());
				tempSp.put(PARAM_KEY_MKK_INST_START_DATE, startDate);
				tempSp.put(PARAM_KEY_MKK_INST_START_TIME, startTime);
				tempSp.put(PARAM_KEY_MKK_INST_END_DATE, endDate);
				tempSp.put(PARAM_KEY_MKK_INST_END_TIME, endTime);
				tempSp.put(PARAM_KEY_MKK_INST_PIECED, pieced);
				tempSp.put(PARAM_KEY_MKK_INST_PRIORITY, priority.toString());
				tempSp.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, fromMemberOid);
				tempSp.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, fromMemberOid);
				tempSp.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, fromAccountOid);
				tempSp.put(PARAM_KEY_MKK_INST_TO_ACC_OID, fromAccountOid);
				tempSp.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
				tempSp.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, fromSubOid);
				tempSp.put(PARAM_KEY_MKK_INST_TO_SUB_OID, toSubOid);
				tempSp.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, csdType.toString());
				tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSequence);
				tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

				tempSp.put(PARAM_KEY_PL_ENTRY_OID, plEntry.getObjid());
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(MESSAGE_PARAM_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
				tempSp.put(MESSAGE_PARAM_SENDER_USER, sender);
				tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_EMIR_SIRA_NO, approvedOrderNo);
				tempSp.put(MESSAGE_PARAM_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
				tempSp.put(MESSAGE_PARAM_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_USER_TYPE, userType);
				tempSp.put(PARAM_KEY_FROM_BATCH, "1");
				tempSp.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_MIC, inSp.getAsString(PARAM_KEY_MKK_RT_MIC));
				tempSp.put(PARAM_KEY_MKK_RT_ISIN, inSp.getAsString(PARAM_KEY_MKK_RT_ISIN));
				tempSp.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));
				tempSp.put(PARAM_KEY_TEKA_SUB_ACC_ID_OID, toSubOid);

				SP rtOperation = new SP();
				rtOperation.setServiceName(MksServiceEnum.RT_APPROVE_NEW_PL_ENTRY);
				rtOperation.put(PARAM_KEY_SERVICE_PARAM, tempSp);
				ServiceExecuter.execute(rtOperation);
			}
			// Onay İptal Onaylamak Demektir
			else {
				plEntry.setOpStat(CollateralConstants.IPTAL);
				session.update(plEntry);
				session.flush();

				// Talimat İptal İşlemleri
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
				tempSp.put(PARAM_KEY_MKK_INST_MSG_OID, refMessageOid);
				tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO, msgSequence.toString());
				tempSp = ServiceExecuter.execute(tempSp);
				
				SP cancelSp = new SP();
				for (int i = 0; i < tempSp.getSize(PARAM_KEY_INST_TABLE); i++) {
					cancelSp.clear();
					cancelSp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
					cancelSp.put(PARAM_KEY_MKK_INST_CANCEL_OID, tempSp.get(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_OID).toString());
					cancelSp.put(PARAM_KEY_MKK_INST_CANCEL_TYPE, KSPConstants.TUMU_IPTAL);
					cancelSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

					ServiceExecuter.execute(cancelSp);
				}

				tempSp = new SP();
				tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(MESSAGE_PARAM_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(MESSAGE_PARAM_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
				tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
				tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_EMIR_SIRA_NO, approvedOrderNo);
				tempSp.put(MESSAGE_PARAM_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
				tempSp.put(MESSAGE_PARAM_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_MSG_SEQ_NO, approvedOrderNo);
				CollateralUtil.makeCollateralNotification(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * RT14 e karşılık gelen metod. (performance iyileştirmesinden dolayı ayrı bir metod olarak implement edilmiştir)
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT_PL_ENTRY_APPROVE_FOR_CSV)
	public SP firstAcceptPLForRT14(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String refMessageOid = inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID);
			String firstAcceptOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String sender = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);

			// PlEntry plEntry =
			PlEntry plEntry = session.get(PlEntry.class, inSp.getAsString(PARAM_KEY_PL_ENTRY_OID));

			// Emir Durumu Onay veya Düzeltme Olmalıdır
			if (!plEntry.getOpStat().equals(CollateralConstants.ONAY) && !plEntry.getOpStat().equals(KABUL_DUZELTME))
				throw new KSPException(M028_errorCode, "Emir Sıra Durumu Onay veya Düzeltme Olmalıdır");

			// RTBLK Talimatınını Tamamı Gerçekleşmiş Olmalıdır
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
			tempSp.put(PARAM_KEY_MKK_INST_MSG_OID, refMessageOid);
			tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO, Long.toString(plEntry.getMsgSeqNo()));
			tempSp = ServiceExecuter.execute(tempSp);

			int i = tempSp.getSize(PARAM_KEY_INST_TABLE);

			for (int j = 0; j < i; j++) {
				if (!tempSp.get(PARAM_KEY_INST_TABLE, j, PARAM_KEY_INST_STAT).toString().equals("OK")) {
					throw new KSPException(RT01_errorCode, "RTBLK Talimatının Tamamı Gerçekleşmiş Olmalıdır");
				}
			}

			// Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır
			String valorDate = plEntry.getValorDate();
			if (!MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T086_errorCode, "Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır");

			// Emir Durumunu Güncelleyelim
			plEntry.setOpStat(ILK_KABUL);

			session.update(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(MESSAGE_PARAM_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, firstAcceptOrderNo);
			tempSp.put(MESSAGE_PARAM_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(MESSAGE_PARAM_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_MSG_SEQ_NO, firstAcceptOrderNo);
			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put(PARAM_KEY_USER_CODE, sender);
			tempSp.put(PARAM_KEY_MBR_ID, senderMember);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_PURPOSE, CollateralConstants.RT16_PURPOSE_ACCEPT);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put(PARAM_KEY_MSG_FUNC_CODE, CollateralConstants.RT16_PURPOSE_ACCEPT);
				tempSp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.REHIN_TEMINAT);
				String msgFuncOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);

				tempSp = new SP();
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, firstAcceptOrderNo);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT16_PURPOSE_ACCEPT);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
				tempSp.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
				tempSp.put(PARAM_KEY_MKK_RT_MIC, inSp.getAsString(PARAM_KEY_MKK_RT_MIC));
				tempSp.put(PARAM_KEY_MKK_RT_ISIN, inSp.getAsString(PARAM_KEY_MKK_RT_ISIN));
				tempSp.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE, inSp.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));
				tempSp.put(PARAM_KEY_TEKA_SUB_ACC_ID_OID, inSp.getAsString(PARAM_KEY_TEKA_SUB_ACC_ID_OID));
				tempSp.put(PARAM_KEY_PL_ENTRY_OID, inSp.getAsString(PARAM_KEY_PL_ENTRY_OID));

				acceptPLForRT16(tempSp);
			}
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();

	}

	/**
	 * RT16 ya karşılık gelen metod. (performance iyileştirmesinden dolayı ayrı bir metod olarak implement edilmiştir)
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	private static SP acceptPLForRT16(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String acceptedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderMember = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);

			String talimatId = HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_INSTRUCTION_ID);

			PlEntry plEntry = session.get(PlEntry.class, inSp.getAsString(PARAM_KEY_PL_ENTRY_OID));

			String msgIdOid = plEntry.getMsgIdOid();
			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();
			String addDefOid = plEntry.getSecAdditionalDefOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String fromSubAccOid = inSp.getAsString(PARAM_KEY_TEKA_SUB_ACC_ID_OID);

			// Valör Tarihi Güncel Tarihe Eşit veya Büyük Olmalıdır
			String valorDate = plEntry.getValorDate();
			if (!MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T086_errorCode, "Valör Tarihi Güncel Tarihe Eşit veya Büyük Olmalıdır");

			// Emir Durumu İlk Kabul Olmalıdır
			if (!plEntry.getOpStat().equals(ILK_KABUL))
				throw new KSPException(M030_errorCode, "Emir Durumu İlk Kabul Olmalıdır");

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put(PARAM_KEY_MKK_INST_CODE, KSPConstants.REHIN_TEMINAT_AKTARIM_TALIMATI);
			tempSp = ServiceExecuter.execute(tempSp);

			String instId = talimatId;
			String instSeqNo = Integer.toString(1);
			String instCodeOid = tempSp.getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String instDate = new MKKDateTime(true).toDateString();
			String instStatus = KSPConstants.ANLIK;
			String instTime = new MKKDateTime(false).toTimeString();
			BigDecimal amount = plEntry.getAmount();
			String startDate = new MKKDateTime(valorDate).toString();
			String startTime = KSPConstants.DEFAULT_INST_START_TIME;
			String endDate = new MKKDateTime(valorDate).toString();
			String endTime = KSPConstants.DEFAULT_INST_END_TIME;
			String pieced = HAYIR;
			BigDecimal priority = new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES);
			BigDecimal csdType  = BigDecimal.ZERO;
			BigDecimal msgSequence = new BigDecimal(plEntry.getMsgSeqNo());

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put(PARAM_KEY_MKK_INST_ID, instId);
			tempSp.put(PARAM_KEY_MKK_INST_SEQ_NO, instSeqNo);
			tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
			tempSp.put(PARAM_KEY_MKK_INST_DATE, instDate);
			tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefOid);
			tempSp.put(PARAM_KEY_MKK_INST_STATUS, instStatus);
			tempSp.put(PARAM_KEY_MKK_INST_TIME, instTime);
			tempSp.put(PARAM_KEY_MKK_INST_AMOUNT, amount.toString());
			tempSp.put(PARAM_KEY_MKK_INST_REMAINDER, amount.toString());
			tempSp.put(PARAM_KEY_MKK_INST_START_DATE, startDate);
			tempSp.put(PARAM_KEY_MKK_INST_START_TIME, startTime);
			tempSp.put(PARAM_KEY_MKK_INST_END_DATE, endDate);
			tempSp.put(PARAM_KEY_MKK_INST_END_TIME, endTime);
			tempSp.put(PARAM_KEY_MKK_INST_PIECED, pieced);
			tempSp.put(PARAM_KEY_MKK_INST_PRIORITY, priority.toString());
			tempSp.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, fromMemberOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, toMemberOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, fromAccountOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_ACC_OID, toAccountOid);
			tempSp.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
			tempSp.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, fromSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_TO_SUB_OID, toSubAccOid);
			tempSp.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, csdType.toString());
			tempSp.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSequence);
			tempSp.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);

			tempSp = ServiceExecuter.execute(tempSp);

			plEntry.setOpStat(KABUL_ONAY);
			plEntry.setInstOid(tempSp.getAsString(PARAM_KEY_MKK_INST_OID));

			session.update(plEntry);
			session.flush();

			String plListOid = CollateralUtil.findPlList(plEntry);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

			if (plBalance != null) {
				plBalance.setPlBalance(plEntry.getAmount().add(plBalance.getPlBalance()));
				session.update(plBalance);
				session.flush();
			}
			else {
				plBalance = new PlBalance();
				plBalance.setBalDate(new MKKDateTime(true).toDateString());
				plBalance.setIsinsMicOid(plEntry.getIsinsMicOid());
				plBalance.setPlBalance(plEntry.getAmount());
				plBalance.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				plBalance.setSecAdditionalDefOid(plEntry.getSecAdditionalDefOid());
				plBalance.setPlOid(plListOid);

				session.save(plBalance);
				session.flush();
			}

			tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(MESSAGE_PARAM_MESSAGE_ID, relatedMsgId);
			tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, acceptedOrderNo);
			tempSp.put(MESSAGE_PARAM_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(MESSAGE_PARAM_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, inSp.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			tempSp.put(PARAM_KEY_ALAN_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT));
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, inSp.getAsString(PARAM_KEY_MKK_RT_MIC));
			tempSp.put(PARAM_KEY_ISIN, inSp.getAsString(PARAM_KEY_MKK_RT_ISIN));
			tempSp.put(PARAM_KEY_EK_TANIM, inSp.getAsString(PARAM_KEY_MKK_RT_ADD_DEF_CODE));
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_ACCOUNT));
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, inSp.getAsString(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT));
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);
			tempSp.put(PARAM_KEY_MSG_SEQ_NO, acceptedOrderNo);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * processOrderForPLExit metodunun yeni batch yapısına uygun hale getirilmiş halidir. RT1020CSVBatch.processOrderForCSVBatch metodu kullanmaktadır.
	 * 
	 * @author memek
	 * @param plBatch, validationResult
	 */
	@MksService(serviceName = MksServiceEnum.RT1020_CSV_BATCH_EXIT_PL_ENTRY)
	public SP processOrderForPLExitCSV(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			PlBatch plBatch = session.get(PlBatch.class, spIn.getAsString(PARAM_KEY_PL_BATCH_OID));

			// From entity
			String valorDate = plBatch.getValorDate();
			String fromMemberCode = plBatch.getFromMbrCode();
			String toMemberCode = plBatch.getToMbrCode();
			String toAccNo = plBatch.getToAcc();
			String toSubAccNo = plBatch.getToSubAcc(); 
			String plRef = plBatch.getRtRef();
			// Bknz. RT1020Batch.processBatch()
			if (plRef == null)
				plRef = " ";

			String msgIdOid = plBatch.getMsgIdOid();
			BigDecimal msgId = plBatch.getMsgId();
			String msgFuncOid = plBatch.getMsgFuncOid();
			String sender = plBatch.getSender();
			String senderMember = plBatch.getSenderMember();
			BigDecimal orderRowNo = plBatch.getRtOrderNo();
			String plReason = plBatch.getPlReason();
			String micKodu = plBatch.getMic();
			String isinKodu = plBatch.getIsin();
			String addDefKodu = plBatch.getAddDefCode();
			String plSendAccNo = plBatch.getFromAcc();
			String plSendSubAccNo = plBatch.getFromSubAcc();
			BigDecimal amount = plBatch.getAmount();
			String explanation = plBatch.getExplanation();
			String userType = plBatch.getUserType();

			String rtType = plBatch.getRtType();
			String purpose = plBatch.getRtPurpose();
			String senderRef = plBatch.getSenderRef();
			String rtItemObjid = plBatch.getObjid();
			String csvRow = plBatch.getCsvRow();
			
			checkDifeneUser(sender);
			
			// From validationResult
			String fromMemberOid = spIn.getAsString(PARAM_KEY_FROM_MBR_OID);
			String toMemberOid = spIn.getAsString(PARAM_KEY_TO_MBR_OID);
			String toSubOid = spIn.getAsString(PARAM_KEY_TO_SUB_ACC_OID);
			String fromSubOid = spIn.getAsString(PARAM_KEY_FROM_SUB_ACC_OID);
			String plRcvAccNo = spIn.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT); // alan hesap csvde okutulan
			String toAccOid = spIn.getAsString(PARAM_KEY_MKK_RT_TO_ACC_OID); // saklama  hesap oid
			String fromAccOid = spIn.getAsString(PARAM_KEY_MKK_RT_FROM_ACC_OID);
			String plRcvAccOid = spIn.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACC_OID); // alan hesap oid, csvde okutulan


			String addDefOid = "";
			String isinMicOid = "";

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			tempSp.put(PARAM_KEY_MIC, micKodu);
			tempSp.put(PARAM_KEY_ISIN, isinKodu);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				isinMicOid = tempSp.get(PARAM_KEY_ISIN_MIC_OID).toString();
			else
				throw new KSPException(H010_errorCode, "Sistem Hatası. Kıymet Sistemde Tanımlı Değil!.");


			// RT Çeken alt hesap SERB veya TAVB olmalıdır
			if (!(plSendSubAccNo.equals(KSPConstants.SERBEST) || plSendSubAccNo.equals(KSPConstants.TAV)))
				throw new KSPException(ErrorConstants.M086_errorCode, "RT çeken alt hesap SERB veya TAVB olmalıdır!");

			CollateralUtil.validateIsinMic(CollateralConstants.RT20_PURPOSE_EXIT_ENTRY, isinMicOid, userType);

			addDefOid = CollateralUtil.validateAddDefCode(CollateralConstants.RT20_PURPOSE_EXIT_ENTRY, addDefKodu, fromMemberCode, userType, KSPConstants.RECEIVER);

			// KT143 hata kontrolu
			if (CollateralUtil.isAmountHasKurush(amount.toString())) {
				SP crossListingIsinSP = new SP();
				crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
				crossListingIsinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
				if (!crossListingIsinSP.isEmpty() && "0".equals(crossListingIsinSP.getAsString(PARAM_KEY_DIGIT))) {
					throw new KSPException(ErrorConstants.KT143_errorCode);
				}
			}

			String plListOid = CollateralUtil.findPlList(plRef, plReason, toSubOid, fromMemberOid, toMemberOid, fromAccOid, toAccOid, plRcvAccOid);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, isinMicOid, addDefOid);

			// RT26, B020, B022
			checkPlBalance(plBalance, amount);
			
			// Kıymet sınıfı DİBS veya OST ise, Rehin Teminat girilecek adet küsuratlı olamaz
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tempSp.put(PARAM_KEY_ISIN, isinKodu);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClasses = CacheUtil.getGeneralParamByKeyCode("KT131_SEC_CLASS_CODE", "").getKeyValue();
			String[] secClassCodes = secClasses.trim().split(",");

			if (ArrayUtils.contains(secClassCodes, tempSp.getAsString(PARAM_KEY_SEC_CLASS_CODE)) && CollateralUtil.isAmountHasKurush(amount.toString()))
				throw new KSPException(KT131_errorCode, "Rehin Teminat girilecek adet küsuratlı olamaz");

			PlEntry plEntry = new PlEntry();
			plEntry.setMsgIdOid(msgIdOid);
			plEntry.setMsgSeqNo(orderRowNo.longValue());
			plEntry.setValorDate(valorDate);
			plEntry.setPlType(CollateralConstants.RT_CIKIS);
			plEntry.setPlContractno(plRef);
			plEntry.setPlReason(plReason);
			plEntry.setMemberByRcvMbrIdOid(toMemberOid);
			plEntry.setAccountByRcvAccIdOid(toAccOid);
			plEntry.setRcvSubaccNoOid(toSubOid);
			plEntry.setIsinsMicOid(isinMicOid);
			plEntry.setSecAdditionalDefOid(addDefOid);
			plEntry.setMemberBySdrMbrIdOid(fromMemberOid);
			plEntry.setAccountBySdrAccIdOid(fromAccOid);
			plEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);
			plEntry.setSdrSubaccNoOid(fromSubOid);
			plEntry.setOpStat(CollateralConstants.GIRIS);
			plEntry.setPlContractno(plRef);
			plEntry.setAmount(amount);
			plEntry.setPlComment(explanation);
			plEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			// ELUS icin zorunlu ve tekil olmali!
			CollateralUtil.checkContractNo(plEntry, CollateralConstants.RT_CIKIS, true);
						
			session.save(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, senderRef);
			tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			tempSp.put(MESSAGE_PARAM_MESSAGE_ID, msgId);
			tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, msgFuncOid);
			tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, fromMemberCode);
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, toMemberCode);
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, toAccNo);
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, toSubAccNo);
			tempSp.put(PARAM_KEY_ALAN_HESAP, plRcvAccNo);
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, micKodu);
			tempSp.put(PARAM_KEY_ISIN, isinKodu);
			tempSp.put(PARAM_KEY_EK_TANIM, addDefKodu);
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, plSendAccNo);
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, plSendSubAccNo);
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);
			tempSp.put(MESSAGE_PARAM_TYPE, rtType);
			tempSp.put(MESSAGE_PARAM_PURPOSE, purpose);
			tempSp.put(PARAM_KEY_MSG_SEQ_NO, orderRowNo);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put(PARAM_KEY_USER_CODE, sender);
			tempSp.put(PARAM_KEY_MBR_ID, senderMember);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_PURPOSE, CollateralConstants.RT22_PURPOSE_APPROVE);
			tempSp = ServiceExecuter.execute(tempSp);

			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put(PARAM_KEY_MSG_FUNC_CODE, CollateralConstants.RT22_PURPOSE_APPROVE);
				tempSp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.REHIN_TEMINAT);
				msgFuncOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);
				tempSp = new SP();
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, msgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, orderRowNo);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, senderRef);
				tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, msgIdOid);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT22_PURPOSE_APPROVE);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, fromMemberCode);
				tempSp.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, toMemberCode);
				tempSp.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, toAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT, plRcvAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, plSendAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, toSubAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, plSendSubAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_MIC, micKodu);
				tempSp.put(PARAM_KEY_MKK_RT_ISIN, isinKodu);
				tempSp.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE, addDefKodu);

				plExitApproveForRT22(tempSp);
			}

			CollateralUtil.createCSVLogForBatch(msgIdOid, String.valueOf(orderRowNo), csvRow, _0000_errorCode);

			updatePlBatchStatus(rtItemObjid, _0000_errorCode, CollateralConstants.ONAY);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * processOrderForPLEntry metodunun yeni batch yapısına uygun hale getirilmiş halidir. RT1020CSVBatch.processOrderForCSVBatch metodu kullanmaktadır.
	 * 
	 * @author memek
	 * @param plBatch, validationResult
	 */
	@MksService(serviceName = MksServiceEnum.RT1020_CSV_BATCH_NEW_PL_ENTRY)
	public SP processOrderForPLEntryCSV(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			PlBatch plBatch = session.get(PlBatch.class, spIn.getAsString(PARAM_KEY_PL_BATCH_OID));

			// From entity
			String valorDate = plBatch.getValorDate();
			String fromMemberCode = plBatch.getFromMbrCode();
			String toMemberCode = plBatch.getToMbrCode();
			String toAccNo = plBatch.getToAcc(); //saklama hesap
			String toSubAccNo = plBatch.getToSubAcc(); 
			String plRef = plBatch.getRtRef();
			// Bknz. RT1020Batch.processBatch()
			if (plRef == null)
				plRef = " ";

			String msgIdOid = plBatch.getMsgIdOid();
			BigDecimal msgId = plBatch.getMsgId();
			String msgFuncOid = plBatch.getMsgFuncOid(); 
			String sender = plBatch.getSender(); 
			String senderMember = plBatch.getSenderMember();
			BigDecimal orderRowNo = plBatch.getRtOrderNo();
			String plReason = plBatch.getPlReason();
			String micKodu = plBatch.getMic();
			String isinKodu = plBatch.getIsin();
			String addDefKodu = plBatch.getAddDefCode();
			String plSendAccNo = plBatch.getFromAcc();
			String plSendSubAccNo = plBatch.getFromSubAcc();
			BigDecimal amount = plBatch.getAmount();
			String explanation = plBatch.getExplanation();
			String userType = plBatch.getUserType();
			String rtItemObjid = plBatch.getObjid();

			String rtType = plBatch.getRtType();
			String purpose = plBatch.getRtPurpose();
			String senderRef = plBatch.getSenderRef();
			String csvRow = plBatch.getCsvRow();

			// From validationResult
			String fromMemberOid = spIn.getAsString(PARAM_KEY_FROM_MBR_OID);
			String toMemberOid = spIn.getAsString(PARAM_KEY_TO_MBR_OID);
			String toSubOid = spIn.getAsString(PARAM_KEY_TO_SUB_ACC_OID);
			String fromSubOid = spIn.getAsString(PARAM_KEY_FROM_SUB_ACC_OID);
			String fromMemberType = spIn.getAsString(PARAM_KEY_FROM_MBR_TYPE);
			String toMemberType = spIn.getAsString(PARAM_KEY_TO_MBR_TYPE);
			String plRcvAccNo = spIn.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT); // alan  hesap csvde  okutulan
			String toAccOid = spIn.getAsString(PARAM_KEY_MKK_RT_TO_ACC_OID); // saklama hesap  oid
			String fromAccOid = spIn.getAsString(PARAM_KEY_MKK_RT_FROM_ACC_OID);
			String plRcvAccOid = spIn.getAsString(PARAM_KEY_MKK_RT_PL_RCV_ACC_OID); // alan  hesap oid,  csvde okutulan
			checkDifeneUser(sender);

			String addDefOid = "";
			String isinMicOid = "";

			SP plEntrySP = new SP();
			plEntrySP.put("fromMember"  , fromMemberCode);
			plEntrySP.put("toMember"    , toMemberCode);
			plEntrySP.put("senderMember", senderMember);
			plEntrySP.put("fromMbrType" , fromMemberType);
			plEntrySP.put("toMbrType"   , toMemberType);

			orderFreeCheckForPLEntry(plEntrySP);

			// MIC+ISIN Kodu Tanımlı Olmalıdır
			isinMicOid = CollateralUtil.validateIsinMic(CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY, micKodu, isinKodu, userType);

			SP tempSp = new SP();
			
			if (toMemberType.equals(KSPConstants.IHRACCI)) {
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				tempSp.put(PARAM_KEY_ISIN, isinKodu);
				tempSp = ServiceExecuter.execute(tempSp);

				if (!toMemberOid.equals(tempSp.get(PARAM_KEY_MBR_ID_OID).toString())) {
					throw new KSPException(RT07_errorCode, "Saklamacı üye türü İhraçcı ise ISIN o ihraçcı üye tarafından ihrac edilmiş olmalıdır!.");
				}
			}
			
			// Ek Tanım Tanımlı Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put(PARAM_KEY_ADD_DEF_CODE, addDefKodu);
			tempSp.put(PARAM_KEY_USER_TYPE, userType);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put(PARAM_KEY_SENDER_RECEIVER, KSPConstants.RECEIVER);
			tempSp.put(PARAM_KEY_MBR_ID, toMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			addDefOid = tempSp.get(PARAM_KEY_ADD_DEF_CODE_OID).toString();
			String isOpen = tempSp.get(PARAM_KEY_IS_OPEN).toString();

			/**
			 * RT için ABS kontrolü
			 */
			SP controlSP = new SP();
			controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
			controlSP.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			controlSP.put(PARAM_KEY_USER_CODE, sender);
			controlSP.put(PARAM_KEY_FROM_MBR_ID_OID, fromMemberOid);
			controlSP.put(PARAM_KEY_FROM_CSD_ACC_ID_OID, fromAccOid);
			controlSP.put(PARAM_KEY_TO_CSD_ACC_ID_OID, plRcvAccOid);
			controlSP.put(PARAM_KEY_TO_SUB_ACC_OID, toSubOid);
			controlSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			ServiceExecuter.execute(controlSP);

			if (addDefKodu.length() > 1 && 'Z' == addDefKodu.charAt(1) && "G".equals(plBatch.getOpType()))
				CollateralUtil.makeExchangeBanControls(fromMemberCode, plSendAccNo, toMemberCode, toAccNo, isinMicOid);

			// KT143 hata kontrolu
			if (CollateralUtil.isAmountHasKurush(amount.toString())) {
				SP crossListingIsinSP = new SP();
				crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
				crossListingIsinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
				if (!crossListingIsinSP.isEmpty() && "0".equals(crossListingIsinSP.getAsString(PARAM_KEY_DIGIT))) {
					throw new KSPException(ErrorConstants.KT143_errorCode);
				}
			}

			if ((toMemberType.equals(KSPConstants.IHRACCI) || fromMemberType.equals(KSPConstants.IHRACCI))  && !isOpen.equals(HAYIR))
				throw new KSPException(RT10_errorCode, "Ek Tanim Kapali olmalidir.");

			if (fromMemberCode.equals(toMemberCode) && plSendAccNo.equals(plRcvAccNo))
				throw new KSPException(RT39_errorCode, "Rehin gönderen uye+hesap ile rehin alan uye+hesap aynı olamaz.");

			if (!fromMemberCode.equals(toMemberCode)
					&& !toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				throw new KSPException(Y132_errorCode, "Gönderen Kurum ile Saklama Kurum aynı ise Saklama Alt Hesabı RHNV olmalıdır.");

			// Gönderen alt hesap SERB veya TAVB olmalıdır
			if (!(plSendSubAccNo.equals(KSPConstants.SERBEST) || plSendSubAccNo.equals(KSPConstants.TAV)))
				throw new KSPException(ErrorConstants.M085_errorCode, "RT Gönderen alt hesap SERB veya TAVB olmalıdır!");

			// TVS ise Bakiye kontrolü
			if (toMemberCode.equals("TVS")) {
				// Balanci alalim

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				tempSp.put(PARAM_KEY_ACCOUNT_OID, fromAccOid);
				tempSp.put(PARAM_KEY_SUBACCOUNT_OID, fromSubOid);
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				tempSp.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefOid);
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.get(PARAM_KEY_BALANCE_COUNT).toInteger() != 0) {
					String balance = tempSp.getAsString(PARAM_KEY_BALANCE);
					if (amount.compareTo(new BigDecimal(balance)) > 0) {
						throw new KSPException(ErrorConstants.B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
					}
				}
				else {
					throw new KSPException(ErrorConstants.B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
				}
			}

			// Kıymet sınıfı DİBS veya OST ise, Rehin Teminat girilecek adet
			// küsuratlı olamaz
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tempSp.put(PARAM_KEY_ISIN, isinKodu);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClasses = CacheUtil.getGeneralParamByKeyCode("KT131_SEC_CLASS_CODE", "").getKeyValue();
			String[] secClassCodes = secClasses.trim().split(",");

			if (ArrayUtils.contains(secClassCodes, tempSp.getAsString(PARAM_KEY_SEC_CLASS_CODE)) && CollateralUtil.isAmountHasKurush(amount.toString()))
				throw new KSPException(KT131_errorCode, "Rehin Teminat girilecek adet küsuratlı olamaz");

			PlEntry plEntry = new PlEntry();
			plEntry.setMsgIdOid(msgIdOid);
			plEntry.setMsgSeqNo(orderRowNo.longValue());
			plEntry.setValorDate(valorDate);
			plEntry.setPlType(CollateralConstants.RT_GIRIS);
			plEntry.setPlContractno(plRef);
			plEntry.setPlReason(plReason);
			plEntry.setMemberBySdrMbrIdOid(fromMemberOid);
			plEntry.setMemberByRcvMbrIdOid(toMemberOid);
			plEntry.setAccountByRcvAccIdOid(toAccOid);
			plEntry.setAccountBySdrAccIdOid(fromAccOid);
			plEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);
			plEntry.setAmount(amount);
			plEntry.setIsinsMicOid(isinMicOid);
			plEntry.setSecAdditionalDefOid(addDefOid);
			plEntry.setSdrSubaccNoOid(fromSubOid);
			plEntry.setRcvSubaccNoOid(toSubOid);
			plEntry.setOpStat(CollateralConstants.GIRIS);
			plEntry.setPlComment(explanation);
			plEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			
			// ELUS icin zorunlu ve tekil olmali!
			CollateralUtil.checkContractNo(plEntry, CollateralConstants.RT_GIRIS, false);
			
			session.save(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, senderRef);
			tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
			tempSp.put(MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			tempSp.put(MESSAGE_PARAM_MESSAGE_ID, msgId);
			tempSp.put(MESSAGE_PARAM_MSG_FUNCTION_OID, msgFuncOid);
			tempSp.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			tempSp.put(MESSAGE_PARAM_TYPE, rtType);
			tempSp.put(MESSAGE_PARAM_PURPOSE, purpose);
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, fromMemberCode);
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, toMemberCode);
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, toAccNo);
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, toSubAccNo);
			tempSp.put(PARAM_KEY_ALAN_HESAP, plRcvAccNo);
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, micKodu);
			tempSp.put(PARAM_KEY_ISIN, isinKodu);
			tempSp.put(PARAM_KEY_EK_TANIM, addDefKodu);
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, plSendAccNo);
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, plSendSubAccNo);
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);
			tempSp.put(PARAM_KEY_MSG_SEQ_NO, orderRowNo);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put(PARAM_KEY_USER_CODE, sender);
			tempSp.put(PARAM_KEY_MBR_ID, senderMember);
			tempSp.put(PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(PARAM_KEY_MSG_PURPOSE, CollateralConstants.RT12_PURPOSE_APPROVE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put(PARAM_KEY_MSG_FUNC_CODE, CollateralConstants.RT12_PURPOSE_APPROVE);
				tempSp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.REHIN_TEMINAT);
				msgFuncOid = ServiceExecuter.execute(tempSp).getAsString(PARAM_KEY_MSG_FUNC_OID);

				tempSp = new SP();
				tempSp.put(PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, msgId);
				tempSp.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, orderRowNo);
				tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
				tempSp.put(PARAM_KEY_SENDER_REFERENCE, senderRef);
				tempSp.put(PARAM_KEY_ORDER_INDEX, orderRowNo);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_ID_OID, msgIdOid);
				tempSp.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, msgFuncOid);
				tempSp.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				tempSp.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT12_PURPOSE_APPROVE);
				tempSp.put(PARAM_KEY_FROM_SUB_ACC_OID, fromSubOid);
				tempSp.put(PARAM_KEY_TO_SUB_ACC_OID, toSubOid);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, fromMemberCode);
				tempSp.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, toMemberCode);
				tempSp.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, toAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_PL_RCV_ACCOUNT, plRcvAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, plSendAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, toSubAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, plSendSubAccNo);
				tempSp.put(PARAM_KEY_MKK_RT_MIC, micKodu);
				tempSp.put(PARAM_KEY_MKK_RT_ISIN, isinKodu);
				tempSp.put(PARAM_KEY_MKK_RT_ADD_DEF_CODE, addDefKodu);

				tempSp.setServiceName(MksServiceEnum.MKK_RT12_APPROVE_PL);
				ServiceExecuter.execute(tempSp);
			}

			CollateralUtil.createCSVLogForBatch(msgIdOid, String.valueOf(orderRowNo), csvRow, _0000_errorCode);

			updatePlBatchStatus(rtItemObjid, _0000_errorCode, CollateralConstants.ONAY);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static void updatePlBatchStatus(String rtItemObjid, String errorCode, String opStat) throws DaoException {
		Session session = HibernateUtil.getSession();
		
		PlBatch rtItem = session.get(PlBatch.class, rtItemObjid);
		rtItem.setErrCode(errorCode);
		rtItem.setOpStat(opStat);
		session.update(rtItem);
		session.flush();
	}
	
	private static void checkDifeneUser(String sender) throws KSPException {
		try {
			SP senderUserSP = new SP();
			senderUserSP.put(PARAM_KEY_USER_CODE, sender);
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	@SuppressWarnings("unchecked")
	private static void checkRetransferFlag(String fromMemberOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<String> query = session.createQuery("select plSales.retransferFlag from PlSalesEntry plSales where plSales.opStat=:opStat and plSales.plSdrMbrIdOid=:plSdrMbrIdOid");
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.ONAY);
			query.setParameter(QUERY_PARAM_PL_SDR_MBR_ID_OID, fromMemberOid);

			List<String> flagList = query.list();
			for (String retransferFlag : flagList) {
				if (!retransferFlag.equals(KSPConstants.EVET))
					throw new KSPException(TM111_errorCode, "Oransal Satış Değişiklik Yapılmadan Çıkış İşlemi Yapılamaz!.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static void checkPlBalance(PlBalance plBalance, BigDecimal amount) throws KSPException {
		if (plBalance != null) {
			if (CollateralUtil.isPlExitFlagY(plBalance.getObjid()))
				throw new KSPException(RT26_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");

			if (plBalance.getPlBalance().compareTo(amount) < 0)
				throw new KSPException(B020_errorCode, "Yatırımcının RT bakiyesi, işlem için yeterli değildir.");
		}
		else
			throw new KSPException(B022_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
	}
}