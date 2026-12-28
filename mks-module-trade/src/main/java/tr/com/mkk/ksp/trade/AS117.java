package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

/**
 * @author vdogan
 *
 *         ALIM-SATIM DÜZELTME İPTALİ AS12"de tümü iptal için çağrılıyor
 */

@Component(name = MksComponent.Trade)
public class AS117 implements KSPConstants {

	/**
	 * AS12"den Talimat iptali için çağrılır.
	 * 
	 * @param spin
	 * @param MKK_INST_CANCEL_OID instructions.objid
	 * @param MSG_ID_OID messages.objid
	 * @param SETTLEMENT_DATE inv_settlement.Settelemen_Date
	 * @return SP empty
	 * @throws Exception Service Name : AS_AS17_CANCELINSTRUCTION
	 */
	@MksService(serviceName = MksServiceEnum.AS_AS17_CANCELINSTRUCTION)
	public SP AS12CancelInstruction(SP spin) throws Exception {

		try {
			String instructionOid = spin.getAsString("MKK_INST_CANCEL_OID");
			String messageOid = spin.getAsString("MSG_ID_OID");
			String settlementType = spin.getAsString("SETTLEMENT_TYPE");
			SP spNotif = new SP();

			SP spInstruction = new SP();
			spInstruction.put("MKK_INST_OID", instructionOid);
			spInstruction.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_BY_OID);
			spInstruction = ServiceExecuter.execute(spInstruction);

			String instCode = TradeUtil.findInstructionCodeByOid(spInstruction.getAsString("INST_CODE_OID"));

			if (instCode.equals(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI) ||
					instCode.equals(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)) {
			}

			spNotif.putAll(spInstruction);
			BigDecimal amount = new BigDecimal(spInstruction.getAsString("AMOUNT"));
			BigDecimal remainder = new BigDecimal(spInstruction.getAsString("REMAINDER"));
			BigDecimal gerceklesen = amount.subtract(remainder);

			if (amount.compareTo(remainder) == 0) {
				// Talimatın durumu IT olarak güncellenir.
				spInstruction.put("MKK_INST_OID", instructionOid);
				spInstruction.put("MKK_INST_STAT", KSPConstants.TUMU_IPTAL);
				spInstruction.put("PROCESS_MESSAGE_OID", messageOid);
				spInstruction.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
				spInstruction = ServiceExecuter.execute(spInstruction);
			} // 1.a
			else if (amount.compareTo(remainder) == 1) {
				// Alt hesapta ilgili kıymet için bakiye sorgulanır
				SP spBalance = new SP();
				spBalance.put("ACCOUNT_OID", spInstruction.getAsString("RCV_ACC_OID"));
				spBalance.put("SUBACCOUNT_OID", spInstruction.getAsString("RCV_SUBACC_OID"));
				spBalance.put("ISIN_MIC_OID", spInstruction.getAsString("ISIN_MIC_OID"));
				spBalance.put("ADD_DEF_CODE_OID", spInstruction.getAsString("ADD_DEF_CODE_OID"));
				spBalance.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				spBalance = ServiceExecuter.execute(spBalance);
				BigDecimal balance = new BigDecimal(spBalance.getAsString("BALANCE"));

				if (balance.compareTo(gerceklesen) == -1) {
					// bakiye < Gerçekleşen
					spInstruction.put("MKK_INST_OID", instructionOid);
					spInstruction.put("MKK_INST_STAT", KSPConstants.KALAN_IPTAL);
					spInstruction.put("PROCESS_MESSAGE_OID", messageOid);
					spInstruction.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
					spInstruction = ServiceExecuter.execute(spInstruction);
				}
				else {
					try {
						SP spInstCode = new SP();

						if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_NET))
							spInstCode = TradeUtil.call_MKK_INST_FIND_INST_CODE(TAKAS_AMACLI_VIRMAN_BLOKAJ_IPTALI);
						else if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_BRUT))
							spInstCode = TradeUtil.call_MKK_INST_FIND_INST_CODE(BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_IPTALI);

						String instCodeOid = spInstCode.getAsString("MKK_INST_CODE_OID");

						String instId = TradeUtil.getTalimatID();
						String instSeqNo = "1";
						String instCodeOID = instCodeOid;
						String instDate = new MKKDateTime(true).toDateString();
						String instTime = new MKKDateTime(false).toTimeString();
						String instStatus = ANLIK;
						BigDecimal instAmount = gerceklesen.abs();
						BigDecimal instRemainder = gerceklesen.abs();
						String pieced = EVET;
						BigDecimal priority = new BigDecimal(50);
						String startDate = new MKKDateTime(true).toDateString();
						String endDate = new MKKDateTime(true).toDateString();
						String startTime = new MKKDateTime(false).toTimeString();
						String endTime = KSPConstants.DEFAULT_INST_END_TIME;
						String addDefCode = spInstruction.getAsString("ADD_DEF_CODE_OID");
						String isinMic = spInstruction.getAsString("ISIN_MIC_OID");
						String fromMember = spInstruction.getAsString("RCV_MBR_OID");
						String toMember = spInstruction.getAsString("FROM_MBR_OID");
						String fromAccount = spInstruction.getAsString("RCV_ACC_OID");
						String toAccount = spInstruction.getAsString("FROM_ACC_OID");
						String fromSubAcc = spInstruction.getAsString("RCV_SUBACC_OID");
						String toSubAcc = spInstruction.getAsString("FROM_SUBACC_OID");
						BigDecimal csdPriority = new BigDecimal(1);
						BigDecimal msgSeq = new BigDecimal("0");
						String msgId = messageOid;
						TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
								instAmount, instRemainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember,
								fromAccount, toAccount, isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);

						spInstruction.put("MKK_INST_OID", instructionOid);
						spInstruction.put("MKK_INST_STAT", KSPConstants.KALAN_IPTAL);
						spInstruction.put("PROCESS_MESSAGE_OID", messageOid);
						spInstruction.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
						spInstruction = ServiceExecuter.execute(spInstruction);
					}
					catch (Exception e) {
						spInstruction.put("MKK_INST_OID", instructionOid);
						spInstruction.put("MKK_INST_STAT", KSPConstants.KALAN_IPTAL);
						spInstruction.put("PROCESS_MESSAGE_OID", messageOid);
						spInstruction.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
						spInstruction = ServiceExecuter.execute(spInstruction);
					}
				}

			} // 1.b

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}// end class