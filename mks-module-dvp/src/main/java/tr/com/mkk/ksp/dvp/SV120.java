package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.dvp.orm.DVPContract;

/**
 * @author aaytar
 *
 */

@Component(name = MksComponent.DVP)
public class SV120 {
	/**
	 * <b>Servis adi: </b>SV120_TRANSFER_TAKASBANK_INSERT_ORDER
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV120_TRANSFER_TAKASBANK_INSERT_ORDER)
	public SP processOrder_TRANSFER_TAKASBANK_INSERT(SP spIn) throws KSPException {

		String contractNo = spIn.getAsString("CONTRACT_NO");
		String isinCode = spIn.getAsString("ISIN");
		String micCode = spIn.getAsString("MIC");
		String rcvAccNo = spIn.getAsString("RCV_ACC_NO");
		String rcvSubAccNo = spIn.getAsString("RCV_SUB_ACC_NO");
		String rcvMbrId = spIn.getAsString("RCV_MBR_ID");
		String secAddDef = spIn.getAsString("MKK_INST_ADD_DEF_CODE");
		BigDecimal secUnit = spIn.get("SEC_UNIT").toBigDecimal();
		String sdrAccNo = spIn.getAsString("SDR_ACC_NO");
		String sdrSubAccNo = spIn.getAsString("SDR_SUB_ACC_NO");
		String sdrMbrId = spIn.getAsString("SDR_MBR_ID");
		String messageOid = spIn.getAsString("MESSAGE_OID");
		String msgType = spIn.getAsString("TYPE");
		String msgFunction = spIn.getAsString("PURPOSE");
		String sender = spIn.getAsString("SENDER");
		String senderMember = spIn.getAsString("SENDER_MEMBER");
		String isPieceBlockage = spIn.getAsString("IS_PIECE_BLOCKAGE");
		String senderBIC = spIn.getAsString("senderBIC");
		String rcvBIC = spIn.getAsString("rcvBIC");
		BigDecimal cashAmount = spIn.get("CASH_AMOUNT").toBigDecimal();
		String blockageTxId = spIn.getAsString("BLOCKAGE_TX_ID");
		String instructionStatus = spIn.getAsStringNotFound("INSTRUCTION_STATUS");

		String sdrMbrOid = "";
		String rcvMbrOid = "";
		SP spOut = new SP();
		Session session = null;
		SP tmpSP = new SP();
		try {

			session = HibernateUtil.getSession();
			String strValorDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spIn.getAsString("VALOR_DATE")));

			DVPContract dvpCon = DVPUtil.getDVPContractByContractNoWithoutSLStat(contractNo);
			if (dvpCon != null)
				throw new KSPException(ErrorConstants.SV44_errorCode, "Sözleşme numarası daha önce kullanılmamış olmalıdır");

			String userType = DVPUtil.getUserType(sender);

			if (StringUtils.isNotBlank(sdrMbrId)) {
				sdrMbrId = StringUtils.substring(sdrMbrId, sdrMbrId.length() - 3);
				sdrMbrOid = DVPUtil.validateMember(userType, sdrMbrId, msgType, msgFunction, micCode, KSPConstants.SENDER);
				tmpSP.put("SDR_MBR_ID", sdrMbrId);
			}
			else if (StringUtils.isNotEmpty(senderBIC)) {
				sdrMbrOid = DVPUtil.getMbrIdOidFromMbrBicCode(senderBIC, KSPConstants.BIC_CODE_BRANCH);

				SP tmpNewSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", sdrMbrOid, "");
				if (tmpNewSP.existsKey("MBR_ID"))
					sdrMbrId = tmpNewSP.getAsString("MBR_ID");
				else
					sdrMbrId = null;

				tmpSP.put("SDR_MBR_BIC_CODE", senderBIC);
			}

			if (StringUtils.isNotEmpty(rcvMbrId)) {
				rcvMbrId = StringUtils.substring(spIn.getAsString("RCV_MBR_ID"), spIn.getAsString("RCV_MBR_ID").length() - 3);
				rcvMbrOid = DVPUtil.validateMember(userType, rcvMbrId, msgType, msgFunction, micCode, KSPConstants.RECEIVER);
				tmpSP.put("RCV_MBR_ID", rcvMbrId);
			}
			else if (StringUtils.isNotEmpty(rcvBIC)) {
				rcvMbrOid = DVPUtil.getMbrIdOidFromMbrBicCode(rcvBIC, KSPConstants.BIC_CODE_BRANCH);
				SP tmpNewSP = DVPUtil.call_ACCOUNT_GET_MEMBER("", rcvMbrOid, "");
				if (tmpNewSP.existsKey("MBR_ID"))
					rcvMbrId = tmpNewSP.getAsString("MBR_ID");
				else
					rcvMbrId = null;
				tmpSP.put("RCV_MBR_BIC_CODE", senderBIC);
			}

			DVPUtil.isDvpCapable(sdrMbrId);
			DVPUtil.isDvpCapable(rcvMbrId);

			String sdrAcc[] = StringUtils.split(sdrAccNo, "-");
			String sdrAccountNo = sdrAcc.length == 1 ? sdrAcc[0] : (sdrAcc.length > 3 ? sdrAcc[1] + "-" + sdrAcc[2] : sdrAcc[1]);
			String sdrAccOid = DVPUtil.validateAccount(userType, msgType, msgFunction, sdrMbrId, sdrAccountNo, KSPConstants.SENDER);

			String rcvAcc[] = StringUtils.split(rcvAccNo, "-");
			String rcvAccountNo = rcvAcc.length == 1 ? rcvAcc[0] : (rcvAcc.length > 3 ? rcvAcc[1] + "-" + rcvAcc[2] : rcvAcc[1]);
			String rcvAccOid = DVPUtil.validateAccount(userType, msgType, msgFunction, rcvMbrId, rcvAccountNo, KSPConstants.RECEIVER);

			String sdrSubAccOid = DVPUtil.getSubAccountFromCode(sdrSubAccNo);
			String rcvSubAccOid = DVPUtil.getSubAccountFromCode(rcvSubAccNo);

			String msgFuncOid = DVPUtil.getDefinedMsgFunc(KSPConstants.SARTLI_VIRMAN, msgFunction);
			DVPUtil.isSubAccsAuthDefined(sdrSubAccOid, rcvSubAccOid, msgFuncOid, KSPConstants.INPUT);
			String isinMicOid = DVPUtil.validateIsinMic(userType, msgType, msgFunction, micCode, isinCode);
			String saDefOid = DVPUtil.validateAddDefCode(userType, msgType, msgFunction, secAddDef, KSPConstants.SENDER, sdrMbrOid);
			DVPUtil.controlSecurityProcessed(isinMicOid, saDefOid);
			
			
			SP omniBusSP = new SP();
			omniBusSP.setServiceName(MksServiceEnum.CONTROL_OMNIBUS_ACCOUNT);
			omniBusSP.put("SENDER", sender);
			omniBusSP.put("SENDER_ACC_OID", sdrAccOid);
			omniBusSP.put("RECEIVER_ACC_OID", rcvAccOid);
			omniBusSP.put("ISIN", isinCode);
			omniBusSP.put("IS_MKK", false);
			ServiceExecuter.execute(omniBusSP);
			

			/**
			 * OR50 ABS Kontrol Servisi
			 */
			SP controlSP = new SP();
			controlSP.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
			controlSP.put("MSG_TYPE", msgType);
			controlSP.put("USER_CODE", sender);
			controlSP.put("FROM_MBR_ID_OID", sdrMbrOid);
			controlSP.put("FROM_CSD_ACC_ID_OID", sdrAccOid);
			controlSP.put("TO_CSD_ACC_ID_OID", rcvAccOid);
			controlSP.put("ISIN_MIC_OID", isinMicOid);
			ServiceExecuter.execute(controlSP);

			dvpCon = new DVPContract();
			dvpCon.setSdrMbrIdOid(sdrMbrOid);
			dvpCon.setSdrAccIdOid(sdrAccOid);
			dvpCon.setSdrSubAccNoOid(sdrSubAccOid);
			dvpCon.setRcvMbrIdOid(rcvMbrOid);
			dvpCon.setRcvAccIdOid(rcvAccOid);
			dvpCon.setRcvSubAccNoOid(rcvSubAccOid);
			dvpCon.setIsinMicOid(isinMicOid);
			dvpCon.setAddDefCodeOid(saDefOid);
			dvpCon.setValorDate(strValorDate);
			dvpCon.setDvpContractNo(contractNo);
			dvpCon.setDvpAmount(secUnit);
			dvpCon.setDvpOpStat(KSPConstants.DVP_OPSTAT_KABULONAY);
			dvpCon.setDvpSource(KSPConstants.DVP_SOURCE_TAKASBANK);
			dvpCon.setAmount(new BigDecimal(0));
			dvpCon.setTransAmount(new BigDecimal(0));
			dvpCon.setIsPieceBlockage(StringUtils.equals(isPieceBlockage, DVPConstants.NOT_PIECE_BLOCKAGE) ? DVPConstants.PIECE_BLOCKAGE_NO
					: DVPConstants.PIECE_BLOCKAGE_YES);
			dvpCon.setMsgIdOid(messageOid);
			dvpCon.setMsgSeqNo(new BigDecimal(contractNo));
			dvpCon.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			dvpCon.setCashAmount(cashAmount);
			dvpCon.setBlockageTxId(blockageTxId);
			session.save(dvpCon);
			session.flush();

			if (StringUtils.isNotBlank(instructionStatus))
				tmpSP.put("STATUS", instructionStatus);
			else
				tmpSP.put("STATUS", KSPConstants.BEKLEYEN);
			String senderTypeCode = DVPUtil.call_ACCOUNT_GET_MEMBER(senderMember, "", "").getAsString("MBR_TYPE_CODE");
			tmpSP.put("DVP_CONTRACT_OID", dvpCon.getObjid());
			tmpSP.put("MBR_TYPE_CODE", senderTypeCode);
			tmpSP.put("IS_PIECE_BLOCKAGE", isPieceBlockage);
			tmpSP = SV18.createInstruction(tmpSP);
			tmpSP.put("MKK_BIC_CODE", DVPUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			tmpSP.put("BLOCKAGE_TX_ID", blockageTxId);
			tmpSP.put("CASH_AMOUNT", cashAmount);
			tmpSP.put("RCV_ACC_NO", rcvAccNo);
			tmpSP.put("SDR_ACC_NO", sdrAccNo);
			tmpSP.put("RCV_ACC_NO_2", rcvAccountNo);
			tmpSP.put("SDR_ACC_NO_2", sdrAccountNo);
			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			spOut.putAll(tmpSP);
		}
		catch (Exception e2) {
			ExceptionHandler.throwException(e2);
		}

		return spOut;
	}

}