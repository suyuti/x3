package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.InvSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 * @ex-author mdemir
 *
 */

public class AS111 implements KSPConstants {

	public static void createTAVInstruction(
			String settlementDate,
			String msgIdOID,
			Object[] tradeView,
			String type,
			String purpose,
			SP spParam,
			SP spSubACC,
			SP spInst,
			String akTakasHvz,
			String skInvAccOid,
			String akAKPortfoy,
			boolean akAKPortfoyStat,
			String sTavbPref,
			String settlementType,
			String ccpFlag,
			String bpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String debitOrCredit = (String) tradeView[1];
			BigDecimal instrNumber = new BigDecimal(tradeView[2].toString());
			String intInstOID = (String) tradeView[8];
			String csdInstOID = (String) tradeView[9];
			String iICiAccIdOid = (String) tradeView[3];
			String secAddDefOID = (String) tradeView[4];
			String settDate = (String) tradeView[7];
			String isinMicOID = StringUtils.isBlank((String)tradeView[5]) ? TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode((String)tradeView[14], KSPConstants.MICS_XIST).getAsString("ISIN_MIC_OID") : (String)tradeView[5];
			String seqNo = tradeView[6].toString();

			SP srvOut = new SP();

			String talimatId = TradeUtil.getTalimatID();
			int talimatSeqNo = 1;

			// TALİMAT DEĞİŞKENLERİ
			String instId = "";
			String instSeqNo = "";
			String instCodeOID = "";
			String instDate = "";
			String instTime = "";
			String instStatus = "";
			BigDecimal amount = null;
			BigDecimal remainder = null;
			String pieced = "";
			BigDecimal priority = new BigDecimal(50);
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
			
			boolean isBpFlagBlock = StringUtils.equals(bpFlag, TradeConstants.BLOCK);

			if (debitOrCredit.equals(BORC)) {
				// a.Borçlu yatırımcılar için 1.talimat;
				// TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI
				instId = talimatId;
				instSeqNo = talimatSeqNo + "";

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
					instCodeOID = spInst.getAsString("instYBSAB");// TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType))
					instCodeOID = spInst.getAsString("instBTSAB");// BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI

				instDate = settlementDate; // talimatın tarihine borsa işlem
											// tarihi yerine takas tarihi
											// atılıyor.
				instTime = new MKKDateTime(false).toTimeString();
				instStatus = BEKLEYEN;
				amount = instrNumber.abs();
				remainder = instrNumber.abs();
				pieced = EVET;

				startDate = new MKKDateTime(true).toDateString();
				endDate = settDate;

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {									
					startTime = MKKDateTimeUtil.addMinutes(spParam.get("SATIS_BKJ_START_TIME_BY_MINUTE").toInteger()).toFormatedDateTimeString(MKKDateTimeFormat.Time);
					endTime = spParam.getAsString("SATIS_BKJ_END_TIME");
				}
				else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {					
					startTime = MKKDateTimeUtil.addMinutes(spParam.get("BRUT_SATIS_BKJ_START_TIME_BY_MINUTE").toInteger()).toFormatedDateTimeString(MKKDateTimeFormat.Time);
					endTime = spParam.getAsString("BRUT_SATIS_BKJ_END_TIME");				
				}
				addDefCode = secAddDefOID;
				isinMic = isinMicOID;
				if (!akAKPortfoyStat) { // AS306 1.a.Xi
					fromMember = intInstOID;
					toMember = intInstOID;
					fromAccount = akAKPortfoy;
					toAccount = akAKPortfoy;
				}
				else {
					fromMember = csdInstOID;
					toMember = csdInstOID;
					fromAccount = skInvAccOid;
					toAccount = skInvAccOid;
				} // AS306 1.a.Xi
				fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
				toSubAcc = spSubACC.getAsString("subAccOidTav");
				csdPriority = new BigDecimal(1);
				msgSeq = new BigDecimal(seqNo);
				msgId = msgIdOID;

				// Eğer emir hata almamamışsa YBSAB oluşturma tercihi saklamacı kurumun takas amaçlı virman tercihine göre belirlenir.
				// Eğer emir hata almışsa YBSAB oluşturma tercihi aracı kurumun(AK) takas amaçlı virman tercihine göre belirlenir.
				if (akAKPortfoyStat)
					sTavbPref = TradeUtil.getAS19MbrTAVBPref(csdInstOID);
				else
					sTavbPref = TradeUtil.getAS19MbrTAVBPref(intInstOID);

				if (sTavbPref == null || sTavbPref.equals("") || sTavbPref.length() <= 0)
					sTavbPref = TradeConstants.MBR_TAVB_PREFERENCE_1; // VARSAYILAN
																		// OARAK
																		// 1
																		// tercihi
																		// kabul
																		// edilir.
				if (sTavbPref.equals(TradeConstants.MBR_TAVB_PREFERENCE_2)) {
					endDate = new MKKDateTime(true).toDateString();
					if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
						endTime = CacheUtil.getGeneralParamByKeyCode("AS11_YBSAB_VL_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue();
					else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType))
						endTime = CacheUtil.getGeneralParamByKeyCode("AS41_BTSAB_VL_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue();
				}
				
				boolean isT1Active = CacheUtil.getGeneralParamValue(TradeConstants.GP_AS_T1, HAYIR).equals(EVET);

				if (!isT1Active && (sTavbPref.equals(TradeConstants.MBR_TAVB_PREFERENCE_1) || sTavbPref.equals(TradeConstants.MBR_TAVB_PREFERENCE_2))
						&& !settlementType.equals(SETTLEMENT_TYPE_REPO) && !settlementType.equals(SETTLEMENT_TYPE_MKTR) 
						&& !settlementType.equals(SETTLEMENT_TYPE_SKP) && !settlementType.equals(SETTLEMENT_TYPE_SKO)) {

					MkkLogger.log(MkkLevel.INFO, "AS111 >> call_MKK_INST_CREATE_INSTRUCTION 1 >> instId:" + instId + ", instSeqNo:" + instSeqNo + ", instCodeOID:" + instCodeOID + ", instDate:"
							+ instDate
							+ ", addDefCode:" + addDefCode
							+ ", instStatus:" + instStatus + ", instTime:" + instTime + ",\r\n" +
							"amount:" + amount + ", remainder:" + remainder + ", startDate:" + startDate + ", startTime:" + startTime + ", endDate:" + endDate + ", endTime:" + endTime + ", pieced:"
							+ pieced + ", priority:" + priority + ", fromMember:" + fromMember + ", toMember:" + toMember + ", fromAccount:" + fromAccount + ", toAccount:" + toAccount + ",\r\n" +
							"isinMic:" + isinMic + ", fromSubAcc:" + fromSubAcc + ", toSubAcc:" + toSubAcc + ", csdPriority:" + csdPriority + ", msgSeq:" + msgSeq + ", msgId:" + msgId + "");

					srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
							amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount,
							isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);
				}

				// b.Borçlu yatırımcılar için 2.talimat;
				// TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
				instId = talimatId;
				instSeqNo = ++talimatSeqNo + "";

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
					instCodeOID = spInst.getAsString("instYBSAC");// TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType))
					instCodeOID = spInst.getAsString("instBTSAC");// BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType))
					instCodeOID = spInst.getAsString("instRPSAC");// REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType))
					instCodeOID = spInst.getAsString("instMRSAC");// MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType))
					instCodeOID = spInst.getAsString("instTPSAC");// SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType))
					instCodeOID = spInst.getAsString("instTKSAC");// SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI
				
				instDate = settlementDate;
				instTime = new MKKDateTime(false).toTimeString();

				if (settlementType.equals(SETTLEMENT_TYPE_REPO) || KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType)
						|| KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
					if (TradeUtil.getMbrSettConfApproved(new SP().put("SETTLEMENT_DATE", settlementDate).put("CI_MBR_ID_OID", intInstOID)
							.put("XMARKET_OID", TradeUtil.getXMarketOid(TAHVIL_BONO_PIYASASI))).get("EXIST").toBoolean())
						instStatus = BEKLEYEN;
					else
						instStatus = ON_GIRIS;
				}
				else
					instStatus = ON_GIRIS;// AS 306 1.b.V

				amount = instrNumber.abs();
				remainder = instrNumber.abs();
				pieced = EVET;

				if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType))
					priority = new BigDecimal(40);
				else if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
					priority = new BigDecimal(30);
				else if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType) 
						|| KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType))
					priority = new BigDecimal(50);

				if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType) 
						|| KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
					startDate = new MKKDateTime(true).toDateString();
					endDate = new MKKDateTime(true).toDateString();
				}
				else {
					startDate = settDate;
					endDate = settDate;
				}

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) 
						|| KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
					startTime = spParam.getAsString("SATIS_BKJ_CZM_START_TIME");// genel
																				// parametrelerden
																				// borç
																				// kapatma
																				// başlangıç
																				// saati
																				// alınır.
					endTime = spParam.getAsString("SATIS_BKJ_CZM_END_TIME");// genel
																			// parametrelerden
																			// borç
																			// kapatma
																			// son
																			// saati
																			// alınır.
				}
				else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
					startTime = spParam.getAsString("BRUT_SATIS_BKJ_CZM_START_TIME");// genel
																						// parametrelerden
																						// borç
																						// kapatma
																						// başlangıç
																						// saati
																						// alınır.
					endTime = spParam.getAsString("BRUT_SATIS_BKJ_CZM_END_TIME");// genel
																					// parametrelerden
																					// borç
																					// kapatma
																					// son
																					// saati
																					// alınır.
				}

				addDefCode = secAddDefOID;
				isinMic = isinMicOID;
				if (!akAKPortfoyStat) {// As 306 1.c.xi
					fromMember = intInstOID;
					toMember = intInstOID;
					fromAccount = akAKPortfoy;
				}
				else {
					fromMember = csdInstOID;
					toMember = csdInstOID;
					fromAccount = skInvAccOid;
				}
				toAccount = "";
				// ---------------------------------------------------------------
				// OPSIYON ve REPO alım-satımında toAccount=akTakasHvz=OPTAH
				// veya RPTAH
				// ---------------------------------------------------------------
				if ( KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType)
						|| KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType))
					toAccount = akTakasHvz;
				else {
					if (intInstOID.equals(csdInstOID)) {
						toAccount = akTakasHvz;
					}
					else {// Saklamacı Kurum Kodu Aracı Kurum Kodundan farklı
							// ise
						if (!akAKPortfoyStat) {
							toAccount = akTakasHvz; // AS 306 1.c.XV.1.c.i
						}
						else {
							SP spin = new SP();
							spin.setServiceName(MksServiceEnum.ACCOUNT_GET_CUST_SETT_POOL_ACC);
							spin.put("MEMBER_OID", intInstOID);
							spin.put("CUST_MEMBER_OID", csdInstOID);
							spin.put("OPERATOR_ACC_OID", iICiAccIdOid);
							toAccount = ServiceExecuter.execute(spin).getAsString("ACC_OID");
						} // else
					}
				}

				if (settlementType.equals(SETTLEMENT_TYPE_REPO)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidRpbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");					
				}else if(settlementType.equals(SETTLEMENT_TYPE_MKTR)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidMrbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}else if(settlementType.equals(SETTLEMENT_TYPE_SKP)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidTpbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}
				else if(settlementType.equals(SETTLEMENT_TYPE_SKO)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidTkbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}
				else {
					if(isT1Active)					
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidTav");
				}

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType)) {
					if(isBpFlagBlock)
						toSubAcc = spSubACC.getAsString("subAccOidRpbl");
					else
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");		
				}else if(settlementType.equals(SETTLEMENT_TYPE_MKTR)) {
					if(isBpFlagBlock)
						toSubAcc = spSubACC.getAsString("subAccOidMrbl");
					else
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}else if(settlementType.equals(SETTLEMENT_TYPE_SKP)) {
					if(isBpFlagBlock)
						toSubAcc = spSubACC.getAsString("subAccOidTpbl");
					else
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}
				else if(settlementType.equals(SETTLEMENT_TYPE_SKO)) {
					if(isBpFlagBlock)
						toSubAcc = spSubACC.getAsString("subAccOidTkbl");
					else
						toSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}
				else
					toSubAcc = spSubACC.getAsString("subAccOidBrut");

				csdPriority = new BigDecimal(1);
				msgSeq = new BigDecimal(seqNo);
				msgId = msgIdOID;

				MkkLogger.log(MkkLevel.INFO, "AS111 >> call_MKK_INST_CREATE_INSTRUCTION 2 >> instId:" + instId + ", instSeqNo:" + instSeqNo + ", instCodeOID:" + instCodeOID + ", instDate:" + instDate
						+ ", addDefCode:" + addDefCode
						+ ", instStatus:" + instStatus + ", instTime:" + instTime + ",\r\n" +
						"amount:" + amount + ", remainder:" + remainder + ", startDate:" + startDate + ", startTime:" + startTime + ", endDate:" + endDate + ", endTime:" + endTime + ", pieced:"
						+ pieced + ", priority:" + priority + ", fromMember:" + fromMember + ", toMember:" + toMember + ", fromAccount:" + fromAccount + ", toAccount:" + toAccount + ",\r\n" +
						"isinMic:" + isinMic + ", fromSubAcc:" + fromSubAcc + ", toSubAcc:" + toSubAcc + ", csdPriority:" + csdPriority + ", msgSeq:" + msgSeq + ", msgId:" + msgId + "");

				srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
						amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount,
						isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);

			}
			else if (debitOrCredit.equals(ALACAK)) {
				// c.Alacaklı yatırımcılar için; Alacak Aktarım Talimatı

				instId = talimatId;
				instSeqNo = talimatSeqNo + "";

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType))
					instCodeOID = spInst.getAsString("instYBALC");// YATIRIMCI_ALACAK_AKTARIM_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType))
					instCodeOID = spInst.getAsString("instBTALC");// BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType))
					instCodeOID = spInst.getAsString("instRPALC");// REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType))
					instCodeOID = spInst.getAsString("instMRALC");// MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType))
					instCodeOID = spInst.getAsString("instTPALC");// SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI
				else if (KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType))
					instCodeOID = spInst.getAsString("instTKALC");// SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI

				instDate = settlementDate; // talimatın tarihine borsa işlem
											// tarihi yerine takas tarihi
											// atılıyor.
				instTime = new MKKDateTime(false).toTimeString();

				if (settlementType.equals(SETTLEMENT_TYPE_REPO) || settlementType.equals(SETTLEMENT_TYPE_MKTR) || settlementType.equals(SETTLEMENT_TYPE_SKP) || settlementType.equals(SETTLEMENT_TYPE_SKO)) {
					if (TradeUtil.getMbrSettConfApproved(new SP().put("SETTLEMENT_DATE", settlementDate).put("CI_MBR_ID_OID", intInstOID)
							.put("XMARKET_OID", TradeUtil.getXMarketOid(TAHVIL_BONO_PIYASASI))).get("EXIST").toBoolean())
						instStatus = BEKLEYEN;
					else
						instStatus = ON_GIRIS;
				}
				else
					instStatus = ON_GIRIS;

				amount = instrNumber.abs();
				remainder = instrNumber.abs();
				pieced = EVET;
				priority = new BigDecimal(50);

				if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType)
						|| KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
					startDate = new MKKDateTime(true).toDateString();
					endDate = new MKKDateTime(true).toDateString();
				}
				else {
					startDate = settDate;
					endDate = settDate;
				}

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType) 
						|| KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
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
				else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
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
				if (!akAKPortfoyStat) { // AS 306 1.c.xi
					fromMember = intInstOID;
					toMember = intInstOID;
				}
				else {
					fromMember = csdInstOID;
					toMember = csdInstOID;
				}
				fromAccount = "";
				// ---------------------------------------------------------------
				// REPO alım-satımında fromAccount=akTakasHvz=OPTAH
				// veya RPTAH seçilir.
				// ---------------------------------------------------------------
				if (KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) || settlementType.equals(SETTLEMENT_TYPE_MKTR) || settlementType.equals(SETTLEMENT_TYPE_SKP) 
						|| settlementType.equals(SETTLEMENT_TYPE_SKO))
					fromAccount = akTakasHvz;
				else {
					if (intInstOID.equals(csdInstOID)) {
						fromAccount = akTakasHvz;// srvOut.getAsString("ACC_OID");;
					}
					else {
						if (!akAKPortfoyStat) {
							fromAccount = akTakasHvz; // AS 306 1.c.xiii.1.c
						}
						else {
							SP spin = new SP();
							spin.setServiceName(MksServiceEnum.ACCOUNT_GET_CUST_SETT_POOL_ACC);
							spin.put("MEMBER_OID", intInstOID);
							spin.put("CUST_MEMBER_OID", csdInstOID);
							spin.put("OPERATOR_ACC_OID", iICiAccIdOid);
							// AS yenileme if(HataPortfoyKodu True ) fromAccount
							// = akTakasHvz else
							MkkLogger.log(MkkLevel.INFO,
									"AS111 >> ACCOUNT_GET_CUST_SETT_POOL_ACC >> MEMBER_OID: " + intInstOID + " CUST_MEMBER_OID: " + csdInstOID + " OPERATOR_ACC_OID: " + iICiAccIdOid);
							fromAccount = ServiceExecuter.execute(spin).getAsString("ACC_OID");
						} // else
					}
				}

				if (!akAKPortfoyStat) // AS 306 1.c.xv
					toAccount = akAKPortfoy;
				else
					toAccount = skInvAccOid;

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidRpbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");					
				}else if(KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidMrbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}else if(KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidTpbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}
				else if(KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
					if(isBpFlagBlock)
						fromSubAcc = spSubACC.getAsString("subAccOidTkbl");
					else
						fromSubAcc = spSubACC.getAsString("subAccOidSerbest");
				}
				else
					fromSubAcc = spSubACC.getAsString("subAccOidBrut");

				if(isBpFlagBlock) {
					if(KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType))	
						toSubAcc = spSubACC.getAsString("subAccOidMrbl");
					else if(KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType))
						toSubAcc = spSubACC.getAsString("subAccOidTpbl");
					else if(KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType))
						toSubAcc = spSubACC.getAsString("subAccOidTkbl");
					else
						toSubAcc = spSubACC.getAsString("subAccOidRpbl");
				}					
				else
					toSubAcc = spSubACC.getAsString("subAccOidSerbest");
				
				csdPriority = new BigDecimal(1);
				msgSeq = new BigDecimal(seqNo);
				msgId = msgIdOID;

				MkkLogger.log(MkkLevel.INFO, "AS111 >> call_MKK_INST_CREATE_INSTRUCTION 3 >> instId:" + instId + ", instSeqNo:" + instSeqNo + ", instCodeOID:" + instCodeOID + ", instDate:" + instDate
						+ ", addDefCode:" + addDefCode
						+ ", instStatus:" + instStatus + ", instTime:" + instTime + ",\r\n" +
						"amount:" + amount + ", remainder:" + remainder + ", startDate:" + startDate + ", startTime:" + startTime + ", endDate:" + endDate + ", endTime:" + endTime + ", pieced:"
						+ pieced + ", priority:" + priority + ", fromMember:" + fromMember + ", toMember:" + toMember + ", fromAccount:" + fromAccount + ", toAccount:" + toAccount + ",\r\n" +
						"isinMic:" + isinMic + ", fromSubAcc:" + fromSubAcc + ", toSubAcc:" + toSubAcc + ", csdPriority:" + csdPriority + ", msgSeq:" + msgSeq + ", msgId:" + msgId + "");

				srvOut = TradeUtil.call_MKK_INST_CREATE_INSTRUCTION(instId, instSeqNo, instCodeOID, instDate, addDefCode, instStatus, instTime,
						amount, remainder, startDate, startTime, endDate, endTime, pieced, priority, fromMember, toMember, fromAccount, toAccount,
						isinMic, fromSubAcc, toSubAcc, csdPriority, msgSeq, msgId);

			}

			if (!srvOut.isEmpty()) {
				InvSettlementDc invSettlementDc = session.get(InvSettlementDc.class, (String) tradeView[0]);
				invSettlementDc.setInstId(Long.parseLong(srvOut.getAsString("MKK_INST_ID")));
				invSettlementDc.setInstDate(srvOut.getAsString("MKK_INST_DATE"));
				session.update(invSettlementDc);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

	}
}
