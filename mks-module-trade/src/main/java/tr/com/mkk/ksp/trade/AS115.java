package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.IiCiSettlementDc;

/**
 * æ@author vdogan
 * 
 * @ex-author fseyhan
 *
 */

public class AS115 implements KSPConstants {

	public static SP nettingByIIdifferentCI(String intInstOID, String csdInstOID, String iICiAccIdOID, String isinMicOID, String secAddDefOID,
			String settDate, String msgIdOID, SP spParam, SP spSubACC, SP spInst, String settlementType, String ccpFlag) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			SP srvOut = new SP();

			srvOut = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByOid(iICiAccIdOID);
			String invAccClass = srvOut.getAsString("ACC_CLASS");

			/*
			 * 1.Sistem, ilgili takas tarihi için aracı kuruma ait kıymet
			 * (Kıymet+Ek Tanım) için; a.Bekleyen Talimatları tüm koduyla iptal
			 * eder. (bk. OR12 Talimat İptali Use Case’i) b.AK TAKAS BORÇ-ALACAK
			 * Dosyasından loglayarak siler.
			 */

			List listIICI = TradeUtil.getIICISettlementDcByOID(settDate, intInstOID, csdInstOID, iICiAccIdOID, isinMicOID, secAddDefOID, "",
					settlementType, ccpFlag);
			for (int i = 0; i < listIICI.size(); i++) {
				IiCiSettlementDc iiCiSettlementDc = (IiCiSettlementDc) listIICI.get(i);
				srvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(iiCiSettlementDc.getInstId(), iiCiSettlementDc.getInstDate());
				int size = srvOut.getSize("INST_TABLE");
				for (int j = 0; j < size; j++) {
					TradeUtil.call_MKK_INST_CANCEL_INSTRUCTION(srvOut.getAsString("INST_TABLE", j, "INST_OID"), TUMU_IPTAL, msgIdOID);
				}
				iiCiSettlementDc.setRecordStatus(STATUS_DELETED);
				session.update(iiCiSettlementDc);
			}
			session.flush();

			SP spIICIState = TradeUtil.getStateByIICI(intInstOID, csdInstOID, iICiAccIdOID, isinMicOID, secAddDefOID, settDate, msgIdOID,
					settlementType, ccpFlag);

			SP spState = new SP();
			if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				BigDecimal netAmount = spIICIState.get("DEBIT_TOTAL").toBigDecimal();
				int index = 0;

				if (netAmount.compareTo(new BigDecimal(0)) > 0) {
					spState.put("STATE_TABLE", index, "DC_FLAG", BORC);
					spState.put("STATE_TABLE", index, "NET_AMOUNT", netAmount);
					index++;
				}

				netAmount = spIICIState.get("CREDIT_TOTAL").toBigDecimal();
				if (netAmount.compareTo(new BigDecimal(0)) > 0) {
					spState.put("STATE_TABLE", index, "DC_FLAG", ALACAK);
					spState.put("STATE_TABLE", index, "NET_AMOUNT", netAmount);
				}
			}
			else {
				BigDecimal netAmount = spIICIState.get("DEBIT_TOTAL").toBigDecimal().subtract(spIICIState.get("CREDIT_TOTAL").toBigDecimal());

				String dcFlag = "";
				int dcStatus = netAmount.compareTo(new BigDecimal(0));
				if (dcStatus == 1)
					dcFlag = BORC; // Satış toplamı > Alış toplamı ; SK, AK'a
									// kıymet borçlu
				else if (dcStatus == -1)
					dcFlag = ALACAK; // Satış toplamı < Alış toplamı ; SK,
										// AK'dan kıymet alacaklı
				else{
					spOut.put("II_CI_COUNT", 0);
					return spOut;
				}

				spState.put("STATE_TABLE", 0, "DC_FLAG", dcFlag);
				spState.put("STATE_TABLE", 0, "NET_AMOUNT", netAmount.abs());
			}

			String instId = "";
			String instSeqNo = "";
			String instCodeOID = "";
			String instDate = "";
			String instTime = "";
			String instStatus = "";
			BigDecimal amount = null;
			BigDecimal remainder = null;
			String pieced = "";
			BigDecimal priority = null;
			String startDate = "";
			String startTime = "";
			String endDate = "";
			String endTime = "";
			String addDefCode = "";
			String isinMic = "";
			String fromMember = "";
			String toMember = "";
			String fromAccount = "";
			String toAccount = "";
			String fromSubAcc = "";
			String toSubAcc = "";
			BigDecimal csdPriority = null;
			BigDecimal msgSeq = null;
			String msgId = "";

			for (int i = 0; i < spState.getSize("STATE_TABLE"); i++) {
				BigDecimal netAmount = spState.get("STATE_TABLE", i, "NET_AMOUNT").toBigDecimal();
				String dcFlag = spState.getAsString("STATE_TABLE", i, "DC_FLAG");

				if (dcFlag.equals(BORC)) {
					String instructionId = TradeUtil.getTalimatID();
					int instructionSeqNo = 1;

					instId = instructionId;
					instSeqNo = instructionSeqNo + "";

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
						instCodeOID = spInst.getAsString("instSKAKB");// SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU
					else
						instCodeOID = spInst.getAsString("instSKABB");// BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU

					instDate = settDate;
					instTime = new MKKDateTime(false).toTimeString();

					srvOut = TradeUtil.call_ACCOUNT_GET_CUST_SETT_POOL_ACC(intInstOID, csdInstOID, iICiAccIdOID);
					fromAccount = srvOut.getAsString("ACC_OID");

					srvOut = TradeUtil.call_PARAMETER_HAS_AUTOMATIC_TRANSFER(csdInstOID, intInstOID, fromAccount);
					instStatus = srvOut.get("EXISTS").toBoolean() ? BEKLEYEN : ON_GIRIS;
					amount = netAmount.abs();
					remainder = netAmount.abs();
					pieced = EVET;
					priority = new BigDecimal(40);// AS 309
					startDate = settDate;
					endDate = settDate;

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
						startTime = spParam.getAsString("TAKAS_BORCKPT_START_TIME");
						endTime = spParam.getAsString("TAKAS_BORCKPT_END_TIME");
					}
					else {
						startTime = spParam.getAsString("BRUT_TAKAS_BORCKPT_START_TIME");
						endTime = spParam.getAsString("BRUT_TAKAS_BORCKPT_END_TIME");
					}

					addDefCode = secAddDefOID;
					isinMic = isinMicOID;
					fromMember = csdInstOID;
					toMember = intInstOID;
					toAccount = iICiAccIdOID;

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}
					else {
						fromSubAcc = spSubACC.getAsString("subAccOidBrut");
						toSubAcc = spSubACC.getAsString("subAccOidBrut");
					}

					csdPriority = new BigDecimal(1);
					msgSeq = new BigDecimal("0");
					msgId = msgIdOID;
					srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
							amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount,
							isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);

					if (srvOut.existsKey("MKK_INST_ID") && srvOut.existsKey("MKK_INST_DATE")) {
						spState.put("STATE_TABLE", i, "MKK_INST_ID", srvOut.getAsString("MKK_INST_ID"));
						spState.put("STATE_TABLE", i, "MKK_INST_DATE", srvOut.getAsString("MKK_INST_DATE"));
					}

					if (!invAccClass.equals(YTRMC_FONU_SKLM_HSB)) {
						instId = instructionId;
						instSeqNo = ++instructionSeqNo + "";

						if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
							instCodeOID = spInst.getAsString("instIHTHB");// AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU
							priority = new BigDecimal(50);
						}
						else {
							instCodeOID = spInst.getAsString("instIHTBB");// BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU
							priority = new BigDecimal(40);
						}

						instDate = settDate;
						instTime = new MKKDateTime(false).toTimeString();
						instStatus = BEKLEYEN; // AS 306 AS15.4.xxv.5"den eski
												// haline alindi.
						amount = netAmount;
						remainder = netAmount;
						pieced = EVET;
						startDate = settDate;
						endDate = settDate;

						if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
							startTime = spParam.getAsString("TAKAS_BORCKPT_START_TIME");// genel
																						// parametrelerden
																						// borç
																						// kapatma
																						// başlangıç
																						// saati
																						// alınır.
							endTime = spParam.getAsString("TAKAS_BORCKPT_END_TIME");// genel
																					// parametrelerden
																					// borç
																					// kapatma
																					// son
																					// saati
																					// alınır.
						}
						else {
							startTime = spParam.getAsString("BRUT_TAKAS_BORCKPT_START_TIME");// genel
																								// parametrelerden
																								// borç
																								// kapatma
																								// başlangıç
																								// saati
																								// alınır.
							endTime = spParam.getAsString("BRUT_TAKAS_BORCKPT_END_TIME");// genel
																							// parametrelerden
																							// borç
																							// kapatma
																							// son
																							// saati
																							// alınır.
						}
						addDefCode = secAddDefOID;
						isinMic = isinMicOID;
						fromMember = intInstOID;
						toMember = intInstOID;
						fromAccount = iICiAccIdOID;
						toAccount = spParam.getAsString("II_POOL_ACCOUNT");

						if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
							fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
							toSubAcc = spSubACC.getAsString("subAccOidSerbest");
						}
						else {
							fromSubAcc = spSubACC.getAsString("subAccOidBrut");
							toSubAcc = spSubACC.getAsString("subAccOidBrut");
						}

						csdPriority = new BigDecimal(0);
						msgSeq = new BigDecimal("0");
						msgId = msgIdOID;
						srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus,
								instTime, amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember,
								fromAccount, toAccount, isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);
					}

				}
				else if (dcFlag.equals(ALACAK)) {
					// AK_ISLEMCI_SAKLAMACI_ALACAKLI
					String instructionId = TradeUtil.getTalimatID();
					int instructionSeqNo = 1;

					instId = instructionId;
					instSeqNo = instructionSeqNo + "";

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
						instCodeOID = spInst.getAsString("instIHTHA");// AK_ISLEMCI_SAKLAMACI_ALACAKLI
					else
						instCodeOID = spInst.getAsString("instIHTBA");// BRUT_AK_ISLEMCI_SAKLAMACI_ALACAKLI

					instDate = settDate;
					instTime = new MKKDateTime(false).toTimeString();
					instStatus = BEKLEYEN;
					amount = netAmount;
					remainder = netAmount;
					pieced = EVET;
					priority = new BigDecimal(50);
					startDate = settDate;
					endDate = settDate;

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
						startTime = spParam.getAsString("TAKAS_BORCKPT_START_TIME");// genel
																					// parametrelerden
																					// borç
																					// kapatma
																					// başlangıç
																					// saati
																					// alınır.
						endTime = spParam.getAsString("TAKAS_BORCKPT_END_TIME");// genel
																				// parametrelerden
																				// borç
																				// kapatma
																				// son
																				// saati
																				// alınır.
					}
					else {
						startTime = spParam.getAsString("BRUT_ALACAK_DGTM_START_TIME");// genel
																						// parametrelerden
																						// borç
																						// kapatma
																						// başlangıç
																						// saati
																						// alınır.
						endTime = spParam.getAsString("BRUT_ALACAK_DGTM_END_TIME");// genel
																					// parametrelerden
																					// borç
																					// kapatma
																					// son
																					// saati
																					// alınır.
					}
					addDefCode = secAddDefOID;
					isinMic = isinMicOID;
					fromMember = intInstOID;
					toMember = intInstOID;
					fromAccount = spParam.getAsString("II_POOL_ACCOUNT");
					toAccount = iICiAccIdOID;

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}
					else {
						fromSubAcc = spSubACC.getAsString("subAccOidBrut");
						toSubAcc = spSubACC.getAsString("subAccOidBrut");
					}

					csdPriority = new BigDecimal(1);
					msgSeq = new BigDecimal("0");
					msgId = msgIdOID;
					srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
							amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount,
							isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);

					if (srvOut.existsKey("MKK_INST_ID") && srvOut.existsKey("MKK_INST_DATE")) {
						spState.put("STATE_TABLE", i, "MKK_INST_ID", srvOut.getAsString("MKK_INST_ID"));
						spState.put("STATE_TABLE", i, "MKK_INST_DATE", srvOut.getAsString("MKK_INST_DATE"));
					}

					// SAKLAMACI_KURUM_ALACAKLI
					instId = instructionId;
					instSeqNo = ++instructionSeqNo + "";

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
						instCodeOID = spInst.getAsString("instSKAKA");// SAKLAMACI_KURUM_ALACAKLI
					else
						instCodeOID = spInst.getAsString("instSKABA");// BRUT_SAKLAMACI_KURUM_ALACAKLI

					instDate = settDate;
					instTime = new MKKDateTime(false).toTimeString();
					srvOut = TradeUtil.call_PARAMETER_HAS_AUTOMATIC_TRANSFER(intInstOID, csdInstOID, iICiAccIdOID);
					instStatus = srvOut.get("EXISTS").toBoolean() ? BEKLEYEN : ON_GIRIS;
					amount = netAmount;
					remainder = netAmount;
					pieced = EVET;
					priority = new BigDecimal(50);
					startDate = settDate;
					endDate = settDate;

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
						startTime = spParam.getAsString("ALACAK_DGTM_START_TIME");// genel
																					// parametrelerden
																					// borç
																					// kapatma
																					// başlangıç
																					// saati
																					// alınır.
						endTime = spParam.getAsString("ALACAK_DGTM_END_TIME");// genel
																				// parametrelerden
																				// borç
																				// kapatma
																				// son
																				// saati
																				// alınır.
					}
					else {
						startTime = spParam.getAsString("BRUT_ALACAK_DGTM_START_TIME");// genel
																						// parametrelerden
																						// borç
																						// kapatma
																						// başlangıç
																						// saati
																						// alınır.
						endTime = spParam.getAsString("BRUT_ALACAK_DGTM_END_TIME");// genel
																					// parametrelerden
																					// borç
																					// kapatma
																					// son
																					// saati
																					// alınır.
					}
					addDefCode = secAddDefOID;
					isinMic = isinMicOID;
					fromMember = intInstOID;
					toMember = csdInstOID;
					fromAccount = iICiAccIdOID;
					srvOut = TradeUtil.call_ACCOUNT_GET_CUST_SETT_POOL_ACC(intInstOID, csdInstOID, iICiAccIdOID);
					toAccount = srvOut.getAsString("ACC_OID");

					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
					}
					else {
						fromSubAcc = spSubACC.getAsString("subAccOidBrut");
						toSubAcc = spSubACC.getAsString("subAccOidBrut");
					}
					csdPriority = new BigDecimal(1);
					msgSeq = new BigDecimal("0");
					msgId = msgIdOID;
					srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
							amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount,
							isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);
				}
			}

			// II_CI_SETTLEMENT_DC KAYIT YARAT
			for (int i = 0; i < spState.getSize("STATE_TABLE"); i++) {
				BigDecimal netAmount = spState.get("STATE_TABLE", i, "NET_AMOUNT").toBigDecimal();
				String dcFlag = spState.getAsString("STATE_TABLE", i, "DC_FLAG");

				if (spState.existsKey("STATE_TABLE", i, "MKK_INST_ID") && spState.existsKey("STATE_TABLE", i, "MKK_INST_DATE"))
					createIICISettlementDC(intInstOID, csdInstOID, iICiAccIdOID, isinMicOID, secAddDefOID, settDate, dcFlag, netAmount,
							Long.parseLong(spState.getAsString("STATE_TABLE", i, "MKK_INST_ID")),
							spState.getAsString("STATE_TABLE", i, "MKK_INST_DATE"), settlementType, ccpFlag);
				else
					createIICISettlementDC(intInstOID, csdInstOID, iICiAccIdOID, isinMicOID, secAddDefOID, settDate, dcFlag, netAmount, -1, null,
							settlementType, ccpFlag);
			}
			session.flush();
			spOut.put("II_CI_COUNT", spState.getSize("STATE_TABLE"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/*
	 * II_CI_SETTLEMENT_DC KAYIT YARAT
	 */
	private static void createIICISettlementDC(String intInstOID, String csdInstOID, String iICiAccIdOid, String isinMicOID, String secAddDefOID,
			String settDate, String dcFlag, BigDecimal netAmount, long instId, String instDate, String settlementType, String ccpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			IiCiSettlementDc iiCiSettlementDc = new IiCiSettlementDc();

			iiCiSettlementDc.setIsinMicOid(isinMicOID);
			iiCiSettlementDc.setMbrIdOid(intInstOID);
			iiCiSettlementDc.setCustMbrIdOid(csdInstOID);
			iiCiSettlementDc.setCsdAccIdOid(iICiAccIdOid);
			iiCiSettlementDc.setAddDefCodeOid(secAddDefOID);
			iiCiSettlementDc.setSettlementDate(settDate);
			iiCiSettlementDc.setDcFlag(dcFlag);
			iiCiSettlementDc.setNetAmount(netAmount);
			iiCiSettlementDc.setRecordStatus(STATUS_ACTIVE);
			iiCiSettlementDc.setSettlementType(settlementType);
			iiCiSettlementDc.setCcpFlag(ccpFlag);
			if (instId != -1) {
				iiCiSettlementDc.setInstId(instId);
			}
			if (instDate != null) {
				iiCiSettlementDc.setInstDate(instDate);
			}

			session.save(iiCiSettlementDc);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}
}
