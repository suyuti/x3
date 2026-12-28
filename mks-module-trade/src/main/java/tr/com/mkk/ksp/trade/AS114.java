package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.IiSettlementDc;

/**
 * @author vdogan
 * @ex-author mdemir
 *
 */

// AS14 AK Bazında NETLEŞTİRME
public class AS114 implements KSPConstants {

	// Takas amaçlı virman talimatlarının oluşturulması
	public static SP nettingByII(String intInstOID, String isinMicOID, String secAddDefOID, String settDate, String msgIdOID, SP spParam,
			SP spSubACC, SP spInst, String takasOid, String takasHvzOid, String settlementType, String ccpFlag, String bpFlag) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			SP srvOut;

			/*
			 * 1.Sistem, ilgili takas tarihi için aracı kuruma ait kıymet (Kıymet+Ek Tanım) için; a.Bekleyen Talimatları tüm koduyla iptal eder. (bk. OR12 Talimat İptali Use Case’i) b.AK TAKAS
			 * BORÇ-ALACAK Dosyasından siler.
			 */
			// II_SETTLEMENT_DC (Netleştirme_II) tablosundaki kaydı iptal et

			List<?> listII = TradeUtil.getIISettlementDcByOID(settDate, intInstOID, isinMicOID, secAddDefOID, "", settlementType, ccpFlag, bpFlag);
			for (int i = 0; i < listII.size(); i++) {
				IiSettlementDc iiSettlementDC = (IiSettlementDc) listII.get(i);
				srvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(iiSettlementDC.getInstId(), iiSettlementDC.getInstDate());
				
				for (int j = 0; j < srvOut.getSize("INST_TABLE"); j++) {
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(srvOut.getAsString("INST_TABLE", j, "INST_OID"), TUMU_IPTAL, msgIdOID);
				}
				
				iiSettlementDC.setRecordStatus(STATUS_DELETED);
				
				EntityUtil.saveOrUpdateEntity(iiSettlementDC);
			}
			
			session.flush();

			SP spIIState = TradeUtil.getStateByII(intInstOID, isinMicOID, secAddDefOID, settDate, msgIdOID, settlementType, ccpFlag, bpFlag);

			SP spState = new SP();
			if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType)  || KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
				BigDecimal netAmount = spIIState.get("DEBIT_TOTAL").toBigDecimal();
				int index = 0;

				if (netAmount.compareTo(new BigDecimal(0)) > 0) {
					spState.put("STATE_TABLE", index, "DC_FLAG", BORC);
					spState.put("STATE_TABLE", index, "NET_AMOUNT", netAmount);
					index++;
				}

				netAmount = spIIState.get("CREDIT_TOTAL").toBigDecimal();
				if (netAmount.compareTo(new BigDecimal(0)) > 0) {
					spState.put("STATE_TABLE", index, "DC_FLAG", ALACAK);
					spState.put("STATE_TABLE", index, "NET_AMOUNT", netAmount);
				}
			}
			else {
				BigDecimal netAmount = spIIState.get("DEBIT_TOTAL").toBigDecimal().subtract(spIIState.get("CREDIT_TOTAL").toBigDecimal());

				String dcFlag = "";
				int dcStatus = netAmount.compareTo(new BigDecimal(0));

				if (dcStatus == 1)
					dcFlag = BORC; // Satış toplamı > Alış toplamı ; AK,
									// Takasbanka kıymet borçlu
				else if (dcStatus == -1)
					dcFlag = ALACAK;

				if (dcStatus != 0) {
					spState.put("STATE_TABLE", 0, "DC_FLAG", dcFlag);
					spState.put("STATE_TABLE", 0, "NET_AMOUNT", netAmount.abs());
				}
			}

			String instructionId = TradeUtil.getTalimatID();
			int instructionSeqNo = 1;

			for (int i = 0; i < spState.getSize("STATE_TABLE"); i++) {
				BigDecimal netAmount = spState.get("STATE_TABLE", i, "NET_AMOUNT").toBigDecimal();
				String dcFlag = spState.getAsString("STATE_TABLE", i, "DC_FLAG");

				if (dcFlag.equals(BORC)) {
					// ARACI_KURUM_TAKAS_BANKA_BORCLU
					String instId = instructionId;
					String instSeqNo = instructionSeqNo + "";
					String instCodeOID = "";
					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
						instCodeOID = spInst.getAsString("instTBRCK");// ARACI_KURUM_TAKAS_BANKA_BORCLU
					else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType))
						instCodeOID = spInst.getAsString("instTBBRK");// BRUT_ARACI_KURUM_TAKAS_BANKA_BORCLU
					else if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType))
						instCodeOID = spInst.getAsString("instTRBRK");// REPO_ARACI_KURUM_TAKAS_BANKA_BORCLU
					else if (KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType))
						instCodeOID = spInst.getAsString("instOSBBK");// REPO_ARACI_KURUM_TAKAS_BANKA_BORCLU
					else if (KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType))
						instCodeOID = spInst.getAsString("instTTPBK");// SKP_TAKAS_BANKA_BORCLU
					else if (KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType))
						instCodeOID = spInst.getAsString("instTTOBK");// SKP_TAKAS_BANKA_BORCLU

					String instDate = settDate;
					String instTime = new MKKDateTime(false).toTimeString();
					String instStatus = BEKLEYEN;
					BigDecimal amount = netAmount;
					BigDecimal remainder = netAmount;
					String pieced = EVET;
					BigDecimal priority = new BigDecimal(40);

					String startDate = settDate;
					String endDate = settDate;
					if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType)) {
						startDate = new MKKDateTime(true).toDateString();
						endDate = new MKKDateTime(true).toDateString();
					}
					else {
						startDate = settDate;
						endDate = settDate;
					}

					String startTime = "";
					String endTime = "";
					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) 
							|| KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType)
							|| KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
						startTime = spParam.getAsString("TAKAS_BORCKPT_START_TIME");// genel parametrelerden borç kapatma başlangıç saati alınır.
						endTime = spParam.getAsString("TAKAS_BORCKPT_END_TIME");// genel parametrelerden borç kapatma son saati alınır.
					}
					else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
						startTime = spParam.getAsString("BRUT_TAKAS_BORCKPT_START_TIME");// genel parametrelerden borç kapatma başlangıç saati alınır.
						endTime = spParam.getAsString("BRUT_TAKAS_BORCKPT_END_TIME");// genel parametrelerden borç kapatma son saati alınır.
					}
					String addDefCode = secAddDefOID;
					String isinMic = isinMicOID;
					String fromMember = intInstOID;
					String toMember = takasOid;
					String fromAccount = spParam.getAsString("II_POOL_ACCOUNT");
					String toAccount = takasHvzOid;

					String fromSubAcc = "";
					String toSubAcc = "";
					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType)) {
						if(StringUtils.equals(bpFlag, TradeConstants.BLOCK))
							fromSubAcc = spSubACC.getAsString("subAccOidRpbl");
						else
							fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
						
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}else if (KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType)) {
						if(StringUtils.equals(bpFlag, TradeConstants.BLOCK))
							fromSubAcc = spSubACC.getAsString("subAccOidMrbl");
						else
							fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
						
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}
					else if (KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType)) {
						if(StringUtils.equals(bpFlag, TradeConstants.BLOCK))
							fromSubAcc = spSubACC.getAsString("subAccOidTpbl");
						else
							fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
						
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}
					else if (KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
						if(StringUtils.equals(bpFlag, TradeConstants.BLOCK))
							fromSubAcc = spSubACC.getAsString("subAccOidTkbl");
						else
							fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
						
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}
					else {
						fromSubAcc = spSubACC.getAsString("subAccOidBrut");
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}

					BigDecimal csdPriority = new BigDecimal(1);
					BigDecimal msgSeq = new BigDecimal("0");
					String msgId = msgIdOID;
					srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
							amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount,
							isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);

					if (srvOut.existsKey("MKK_INST_ID") && srvOut.existsKey("MKK_INST_DATE")) {
						spState.put("STATE_TABLE", i, "MKK_INST_ID", srvOut.getAsString("MKK_INST_ID"));
						spState.put("STATE_TABLE", i, "MKK_INST_DATE", srvOut.getAsString("MKK_INST_DATE"));
					}
				}
			}

			// II_SETTLEMENT_DC KAYIT YARAT
			for (int i = 0; i < spState.getSize("STATE_TABLE"); i++) {
				BigDecimal netAmount = spState.get("STATE_TABLE", i, "NET_AMOUNT").toBigDecimal();
				String dcFlag = spState.getAsString("STATE_TABLE", i, "DC_FLAG");

				if (spState.existsKey("STATE_TABLE", i, "MKK_INST_ID") && spState.existsKey("STATE_TABLE", i, "MKK_INST_DATE"))
					createIISettlementDC(intInstOID, isinMicOID, secAddDefOID, settDate, dcFlag, netAmount,
							Long.parseLong(spState.getAsString("STATE_TABLE", i, "MKK_INST_ID")),
							spState.getAsString("STATE_TABLE", i, "MKK_INST_DATE"), settlementType, ccpFlag, bpFlag);
				else
					createIISettlementDC(intInstOID, isinMicOID, secAddDefOID, settDate, dcFlag, netAmount, -1, null, settlementType, ccpFlag, bpFlag);
			}
			spOut.put("II_COUNT", spState.getSize("STATE_TABLE"));
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/*
	 * II_SETTLEMENT_DC KAYIT YARAT
	 */
	private static void createIISettlementDC(String intInstOID, String isinMicOID, String secAddDefOID, String settDate, String dcFlag,
			BigDecimal netAmount, long instId, String instDate, String settlementType, String ccpFlag, String bpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			IiSettlementDc iISettlementDc = new IiSettlementDc();

			iISettlementDc.setDcFlag(dcFlag);
			iISettlementDc.setNetAmount(netAmount);
			iISettlementDc.setFirstAmount(netAmount);
			iISettlementDc.setMbrIdOid(intInstOID);
			iISettlementDc.setIsinMicOid(isinMicOID);
			iISettlementDc.setAddDefCodeOid(secAddDefOID);
			iISettlementDc.setSettlementDate(settDate);
			iISettlementDc.setRecordStatus(STATUS_ACTIVE);
			iISettlementDc.setSettlementType(settlementType);
			iISettlementDc.setCcpFlag(ccpFlag);
			iISettlementDc.setBpFlag(bpFlag);
			
			if (instId != -1) {
				iISettlementDc.setInstId(instId);
			}
			if (instDate != null) {
				iISettlementDc.setInstDate(instDate);
			}
			
			EntityUtil.saveOrUpdateEntity(iISettlementDc);
			
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

}// end class
