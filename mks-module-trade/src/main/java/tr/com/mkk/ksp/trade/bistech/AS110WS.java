package tr.com.mkk.ksp.trade.bistech;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class AS110WS implements KSPConstants {

	public static SP createTradeCSV(SP spIn) throws KSPException, UnsupportedEncodingException {

		try {
			String settlementType = spIn.getAsString("SETTLEMENT_TYPE");
			String msgIdOID = spIn.getAsString("MESSAGE_OID");
			String micCode = KSPConstants.MICS_XIST;
			spIn.put("ORDER_INDEX", 0);

			String marketCode = "";
			if (settlementType.equals(SETTLEMENT_TYPE_NET) || settlementType.equals(SETTLEMENT_TYPE_BRUT))
				marketCode = HISSE_SENEDI_PIYASASI;
			else if (settlementType.equals(SETTLEMENT_TYPE_REPO) || settlementType.equals(SETTLEMENT_TYPE_MKTR) 
					|| settlementType.equals(SETTLEMENT_TYPE_SKP) || settlementType.equals(SETTLEMENT_TYPE_SKO))
				marketCode = TAHVIL_BONO_PIYASASI;

			String csvString = spIn.getAsString("XML");

			if ((settlementType.equals(SETTLEMENT_TYPE_BRUT) || settlementType.equals(SETTLEMENT_TYPE_REPO) || settlementType.equals(SETTLEMENT_TYPE_MKTR) 
					|| settlementType.equals(SETTLEMENT_TYPE_SKP) || settlementType.equals(SETTLEMENT_TYPE_SKO)) 
					&& StringUtils.isBlank(csvString)) {

				TradeUtil.makeSuccessNotification(spIn, "0", false);

				String msgType = ALIM_SATIM;
				String purpose = spIn.getAsString("PURPOSE");

				TradeUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "", "0", "", msgType, "", purpose, "", "", false, null);

				TradeUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOID, "0");

				return spIn;
			}

			String[][] csv = CsvReader.parseAsMatrix(csvString);

			String settDate;
			String totRecNumber;
			if (SETTLEMENT_TYPE_REPO.equals(settlementType) || SETTLEMENT_TYPE_MKTR.equals(settlementType) || settlementType.equals(SETTLEMENT_TYPE_SKP) || settlementType.equals(SETTLEMENT_TYPE_SKO)) {
				csv = (String[][]) ArrayUtils.remove(csv, 1); // Remove header (rowNumber,memberId,custodyMemberId,endInvestorId,ISIN,netQuantity,debitOrCredit,ccpOrNccp)
				settDate = csv[0][0];
				totRecNumber = csv[0][1];
			}
			else {
				settDate = csv[0][1];
				totRecNumber = csv[0][3];
			}

			csv = (String[][]) ArrayUtils.remove(csv, 0);

			int tradeNetTotRecNum = csv.length;

			TradeUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOID, String.valueOf(tradeNetTotRecNum));

			if (tradeNetTotRecNum != Integer.parseInt(totRecNumber)) {
				throw new KSPException(ErrorConstants.D002_errorCode, "ALIM-SATIM-NET listesindeki toplam kayıt sayısı, mesajda yer alan Toplam Kayıt Sayısı‘na eşit olmalıdır.");
			}

			boolean isSettlementDateExist = SettlementCalendarUtil.isSettlementDateDefined(settDate, micCode, marketCode);

			if ((!isSettlementDateExist || !MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(settDate), new MKKDateTime(true))) 
					&& !(SETTLEMENT_TYPE_REPO.equals(settlementType)) && !(SETTLEMENT_TYPE_MKTR.equals(settlementType)) 
					&& !(SETTLEMENT_TYPE_SKP.equals(settlementType)) && !(SETTLEMENT_TYPE_SKO.equals(settlementType))) {
				throw new KSPException(ErrorConstants.T016_errorCode, "Takas tarihi, güncel tarihten büyük eşit ve takas takvim listesinde işlem yapılabilecek tarih olmalıdır.");
			}
			else if ((!isSettlementDateExist || MKKDateTimeUtil.isAfterDate(new MKKDateTime(settDate), new MKKDateTime(true))) 
					&& (SETTLEMENT_TYPE_REPO.equals(settlementType) || SETTLEMENT_TYPE_MKTR.equals(settlementType)
							|| SETTLEMENT_TYPE_SKP.equals(settlementType) || SETTLEMENT_TYPE_SKO.equals(settlementType))) {
				throw new KSPException(ErrorConstants.T018_errorCode, "Takas tarihi, güncel tarihten büyük ise ve takas takvim listesinde işlem yapılabilecek tarih olmalıdır.");
			}

			String sExchangedate = TradeUtil.getAs10ExchangeDate(settDate, marketCode);

			SP spBag = new SP();
			spBag.setServiceName(MksServiceEnum.AS_AS110_PROCESS_TRADE_BLOCK);
			spBag.put("purpose", spIn.getAsString("PURPOSE"));
			spBag.put("settDate", settDate);
			spBag.put("exchDate", sExchangedate);
			spBag.put("micKod", micCode);
			spBag.put("msgId", spIn.getAsString("MESSAGE_ID"));
			spBag.put("msgIdOID", msgIdOID);
			spBag.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
			spBag.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));

			String userCode = spIn.getAsString("SENDER");
			String userType = TradeUtil.getDefinedUser(userCode, "").getAsStringNotFound("USER_TYPE");
			spBag.put("USER_TYPE", userType);
			spBag.put("USER_CODE", userCode); // OR50 ABS kontrolü parametreleri
			spBag.put("MSG_TYPE", spIn.getAsString("TYPE"));
			spBag.put("SETTLEMENT_TYPE", settlementType);// Alım/Satım Brüt-Net bilgisi
			spBag.put("spParam", TradeUtil.getTradeTransParam(new SP().put("SETTLEMENT_TYPE", settlementType))); // TALIMAT GENEL ZAMAN PARAMETRELERI

			// Takas Tipi BRÜT - NET için kullanılan Alt hesap kodları
			SP spSubACC = new SP();
			spSubACC.put("subAccOidSerbest", new SubAccountModel().findBySubAccCode(SERBEST).getObjid());
			spSubACC.put("subAccOidTav", new SubAccountModel().findBySubAccCode(TAV).getObjid());
			spSubACC.put("subAccOidRpbl", new SubAccountModel().findBySubAccCode(REPO_PAY_BLOKAJ_ALT_HESABI).getObjid());
			
			if (SETTLEMENT_TYPE_MKTR.equals(settlementType))
				spSubACC.put("subAccOidMrbl", new SubAccountModel().findBySubAccCode(REPO_TAKAS_BLOKE_ALT_HESAP).getObjid());
			
			// Takas Tipi BRÜT için kullanılan Alt hesap kodları
			if (SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				spSubACC.put("subAccOidBrut", new SubAccountModel().findBySubAccCode(BRUT).getObjid());
			}
			
			// Takas Tipi SKP için kullanılan Alt hesap kodları
			if (SETTLEMENT_TYPE_SKP.equals(settlementType)) {
				spSubACC.put("subAccOidTpbl", new SubAccountModel().findBySubAccCode(SKP_TAKAS_BLOKE_ALT_HESAP).getObjid());
			}
			
			// Takas Tipi SKO için kullanılan Alt hesap kodları
			if (SETTLEMENT_TYPE_SKO.equals(settlementType)) {
				spSubACC.put("subAccOidTkbl", new SubAccountModel().findBySubAccCode(SKO_TAKAS_BLOKE_ALT_HESAP).getObjid());
			}

			spBag.put("spSubACC", spSubACC);

			SP spInst = new SP();

			if (SETTLEMENT_TYPE_NET.equals(settlementType)) {
				// Takas Tipi NET için kullanılan Talimat kodları
				spInst.put("instYBSAB", new InstructionCodeModel().findByInstCode(TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI).getObjid());
				spInst.put("instYBSAC", new InstructionCodeModel().findByInstCode(TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instYBALC", new InstructionCodeModel().findByInstCode(YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
			}
			else if (SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				// Takas Tipi BRÜT için kullanılan Talimat kodları
				spInst.put("instBTSAB", new InstructionCodeModel().findByInstCode(BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI).getObjid());
				spInst.put("instBTSAC", new InstructionCodeModel().findByInstCode(BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instBTALC", new InstructionCodeModel().findByInstCode(BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
			}
			else if (SETTLEMENT_TYPE_REPO.equals(settlementType)) {
				// Takas Tipi REPO için kullanılan Talimat kodları
				spInst.put("instRPSAC", new InstructionCodeModel().findByInstCode(REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instRPALC", new InstructionCodeModel().findByInstCode(REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
			}else if (SETTLEMENT_TYPE_MKTR.equals(settlementType)) {
				// Takas Tipi MKTR için kullanılan Talimat kodları
				spInst.put("instMRSAC", new InstructionCodeModel().findByInstCode(MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instMRALC", new InstructionCodeModel().findByInstCode(MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
			}else if (SETTLEMENT_TYPE_SKP.equals(settlementType)) {
				// Takas Tipi SKP için kullanılan Talimat kodları
				spInst.put("instTPSAC", new InstructionCodeModel().findByInstCode(SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instTPALC", new InstructionCodeModel().findByInstCode(SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
			}else if (SETTLEMENT_TYPE_SKO.equals(settlementType)) {
				// Takas Tipi SKO için kullanılan Talimat kodları
				spInst.put("instTKSAC", new InstructionCodeModel().findByInstCode(SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instTKALC", new InstructionCodeModel().findByInstCode(SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
			}

			spBag.put("spInst", spInst);

			String takasOid = TradeUtil.getMemberOid(KSPConstants.TAKASBANK_CODE);

			spBag.put("takasOid", takasOid); // Takasbank
			spBag.put("errorCodeOid", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());

			Arrays.sort(csv, new Comparator<String[]>() {
				public int compare(String[] lineA, String[] lineB) {
					int instComp = lineA[1].compareTo(lineB[1]);

					if (instComp == 0)
						instComp = lineA[2].compareTo(lineB[2]);

					if (instComp == 0)
						instComp = lineA[3].compareTo(lineB[3]);

					if (instComp == 0)
						instComp = lineA[4].compareTo(lineB[4]);

					if (instComp == 0)
						instComp = lineA[6].compareTo(lineB[6]);

					if (instComp == 0) {
						String ccpFlagLineA = (lineA.length == 8 || lineA.length == 9)? (lineA[7].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;
						String ccpFlagLineB = (lineB.length == 8 || lineA.length == 9)? (lineB[7].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;
						instComp = ccpFlagLineA.compareTo(ccpFlagLineB);
						if (instComp < 0)
							instComp = 1;
						else if (instComp > 0)
							instComp = -1;
						else
							instComp = 0;
					}

					return instComp;
				}
			});

			String mbrId = "";
			String isinKod = "";
			int index = 0;
			SP tradeBlock = new SP();

			HashMap<String, String> setII = new HashMap<String, String>();// Aracı kurum vektoru
			HashMap<String, String> isinMicCache = new HashMap<String, String>();
			HashMap<String, String> cacheAKHavuz = new HashMap<>();
			HashMap<String, String> cacheAKNCHavuz = new HashMap<>();
			HashMap<String, String> cacheRPNCHavuz = new HashMap<>();
			HashMap<String, String> cacheMKTRHavuz = new HashMap<>();
			HashMap<String, String> cacheSKPHavuz = new HashMap<>();
			HashMap<String, String> cacheSKOHavuz = new HashMap<>();
			HashMap<String, String> cacheHatasizAK = TradeUtil.getHatasizAK();
			HashMap<String, String> cacheTavbPreferences = TradeUtil.getTAVBPreferences();

			if (SETTLEMENT_TYPE_NET.equals(settlementType) || SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				cacheAKHavuz = TradeUtil.getAKHavuz(AK_TAKAS_HAVUZ_HESABI);
				cacheAKNCHavuz = TradeUtil.getAKHavuz(AK_NCCP_TAKAS_HAVUZ_HESABI);
			}
			else if (SETTLEMENT_TYPE_REPO.equals(settlementType)) {
				cacheRPNCHavuz = TradeUtil.getAKHavuz(RP_NCCP_TAKAS_HAVUZ_HESABI);
				cacheAKHavuz = TradeUtil.getAKHavuz(REPO_AK_TAKAS_HAVUZ_HESABI);
			}
			else if (SETTLEMENT_TYPE_MKTR.equals(settlementType)) {
				cacheMKTRHavuz = TradeUtil.getAKHavuz(MKTR_NCCP_TAKAS_HAVUZ_HESABI);
				cacheAKHavuz = TradeUtil.getAKHavuz(MKTR_AK_TAKAS_HAVUZ_HESABI);
			}
			else if (SETTLEMENT_TYPE_SKP.equals(settlementType)) {
				cacheSKPHavuz = TradeUtil.getAKHavuz(SKP_NCCP_TAKAS_HAVUZ_HESABI);
				cacheAKHavuz = TradeUtil.getAKHavuz(SKP_AK_TAKAS_HAVUZ_HESABI);
			}
			else if (SETTLEMENT_TYPE_SKO.equals(settlementType)) {
				cacheSKOHavuz = TradeUtil.getAKHavuz(SKO_NCCP_TAKAS_HAVUZ_HESABI);
				cacheAKHavuz = TradeUtil.getAKHavuz(SKO_AK_TAKAS_HAVUZ_HESABI);
			}

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("AS_TRADE_PACKAGE_SIZE", "50").getKeyValue());

			int maxD010errorCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("AS_MAX_D010_ERROR_COUNT", "10").getKeyValue());

			String csvRow = "";
			List<SP> packageList = new ArrayList<SP>();
			SP tempSP;
			HashMap<String, String> mapForD010Error = new HashMap<String, String>();
			String keyD010, keyD010Tuble = "";
			int d010index = 0;
			String ccpFlag, ccpFlagTuble = "";
			StringBuilder msgSeqNoList = new StringBuilder("");
			
			for (int j = 0; j < csv.length; j++) {
				csvRow = StringUtils.join(csv[j], ","); // For MessageDetail
				
				boolean isRepoPay 	= (csv[j].length == 9);
				boolean isMktr 		= (csv[j].length == 10);
				boolean isSkp  		= (csv[j].length == 10);
				boolean isSko  		= (csv[j].length == 10);
				
				if(csv[j].length == 8 || isRepoPay || isMktr || isSkp || isSko) {
					if(!(csv[j][7].equals(TradeConstants.CCP_VALUE) || csv[j][7].equals(TradeConstants.NCCP_VALUE)))
						throw new KSPException(ErrorConstants.X002_errorCode, "CSV Format hatası!");
				}
				
				if(!(csv[j][6].equals(TradeConstants.DEBIT_VALUE) || csv[j][6].equals(TradeConstants.CREDIT_VALUE))) {
					throw new KSPException(ErrorConstants.X002_errorCode, "CSV Format hatası!");
				}

				mbrId = csv[j][1];
				isinKod = csv[j][4];

				ccpFlag = (csv[j].length == 8 || isRepoPay || isMktr || isSkp || isSko)  ? (csv[j][7].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;

				// ISIN + MIC validation
				if (!isinMicCache.containsKey(isinKod)) {
					try {
						SP spIsin = TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isinKod, MICS_XIST, userType, spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"));
						isinMicCache.put(isinKod + "_OID", spIsin.getAsString("ISIN_MIC_OID"));
						isinMicCache.put(isinKod, ErrorConstants._0000_errorCode);
					}
					catch (KSPException e) {
						isinMicCache.put(isinKod + "_OID", "");
						isinMicCache.put(isinKod, e.getCode());
					}
				}
				
				// Aracı kurumlar validate ediliyor
				if (!setII.containsKey(mbrId)) {
					try {
						SP spMbr = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(mbrId, userType, spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"), SENDER, MICS_XIST);
						// success verification
						setII.put(mbrId, ErrorConstants._0000_errorCode);
						setII.put(mbrId + "_OID", spMbr.getAsString("MBR_OID"));
					}
					catch (KSPException e) {
						setII.put(mbrId, e.getCode());
						setII.put(mbrId + "_OID", "");
					}
				}

				tradeBlock.put("LIST", index, "ISIN_MIC_VALIDATION_CODE", (String) isinMicCache.get(isinKod));
				tradeBlock.put("LIST", index, "ISIN_MIC_OID", (String) isinMicCache.get(isinKod + "_OID"));
				tradeBlock.put("LIST", index, "MEMBER_VALIDATION_CODE", (String) setII.get(mbrId));
				tradeBlock.put("LIST", index, "MEMBER_OID", (String) setII.get(mbrId + "_OID"));

				if (ccpFlag.equals(TradeConstants.CCP) || SETTLEMENT_TYPE_REPO.equals(settlementType) || SETTLEMENT_TYPE_MKTR.equals(settlementType) 
						|| SETTLEMENT_TYPE_SKP.equals(settlementType) || SETTLEMENT_TYPE_SKO.equals(settlementType)) {
					
					if(ccpFlag.equals(TradeConstants.NCCP) && isRepoPay) {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", cacheRPNCHavuz.getOrDefault(mbrId, ""));
					}
					else if(ccpFlag.equals(TradeConstants.NCCP) && isMktr && SETTLEMENT_TYPE_MKTR.equals(settlementType)) {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", cacheMKTRHavuz.getOrDefault(mbrId, ""));
					}
					else if(ccpFlag.equals(TradeConstants.NCCP) && isSkp && SETTLEMENT_TYPE_SKP.equals(settlementType)) {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", cacheSKPHavuz.getOrDefault(mbrId, ""));
					}
					else if(ccpFlag.equals(TradeConstants.NCCP) && isSko && SETTLEMENT_TYPE_SKO.equals(settlementType)) {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", cacheSKOHavuz.getOrDefault(mbrId, ""));
					}
					else {
						if (cacheAKHavuz.containsKey(mbrId)) {
							tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", cacheAKHavuz.get(mbrId));
						}
						else {
							tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", "");
						}						
					}
				}
				else {
					if (cacheAKNCHavuz.containsKey(mbrId)) {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", cacheAKNCHavuz.get(mbrId));
					}
					else {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", "");
					}
				}

				// AS306
				if (cacheHatasizAK.containsKey(mbrId)) {
					tradeBlock.put("LIST", index, "AK_PORTFOY", cacheHatasizAK.get(mbrId));
					tradeBlock.put("LIST", index, "AK_PORTFOY_STAT", true);
				}
				else {
					tradeBlock.put("LIST", index, "AK_PORTFOY", "");
					tradeBlock.put("LIST", index, "AK_PORTFOY_STAT", false);
				}

				if (cacheTavbPreferences.containsKey(mbrId)) {
					tradeBlock.put("LIST", index, "TAVB_PREF", cacheTavbPreferences.get(mbrId));
				}
				else {
					tradeBlock.put("LIST", index, "TAVB_PREF", TradeConstants.MBR_TAVB_PREFERENCE_1);
				}
				


				msgSeqNoList.append(csv[j][0] + ",");
				tradeBlock.put("LIST", index, "msgSeqNo", csv[j][0]);// kayıt no
				tradeBlock.put("LIST", index, "csdInstCode", csv[j][2]);// saklamacı kurum kodu
				
				if((isMktr || isSkp ||isSko) && StringUtils.isNotEmpty(csv[j][9])) {
					String accountNo = TradeUtil.getAccountByChMbrCodeAndMbrIdAndAccountClass(csv[j][9], csv[j][2], KSPConstants.YTRMC_FONU_ISLEMCI_SKLM_HSB);
					
					if (StringUtils.isEmpty(accountNo))
						accountNo = TradeUtil.getAccountByChMbrCodeAndMbrIdAndAccountClass(csv[j][9], csv[j][2], KSPConstants.YTRMC_ORTK_ISLEMCI_SKLM_HSB);

					if(StringUtils.isNotEmpty(accountNo))
						csv[j][3] = accountNo;
					else {
						if(StringUtils.isEmpty(csv[j][3])) {
							csv[j][3] = CacheUtil.getGeneralParamValue(TradeConstants.MKTR110_FUND_ACCOUNT, "FON HESABI");
						}
					}
						
				}
				
				tradeBlock.put("LIST", index, "invsAccNo", csv[j][3]);// yatırımcı hesap numarası,
				tradeBlock.put("LIST", index, "secAddDef", KSPConstants.ADD_DEF_CODE_A);// Ek Tanım
				tradeBlock.put("LIST", index, "amount", csv[j][5]);// Talimat adedi
				tradeBlock.put("LIST", index, "debitOrCredit", csv[j][6]);// Borç/Alacak
				tradeBlock.put("LIST", index, "ccpFlag", ccpFlag);// ccp/nccp
				tradeBlock.put("LIST", index, "intInstCode", mbrId);
				tradeBlock.put("LIST", index, "isinKod", isinKod);
				tradeBlock.put("LIST", index, "bpFlag", (isRepoPay || isMktr || isSkp || isSko) ? csv[j][8] : "");
				tradeBlock.put("LIST", index, "CSV_ROW", csvRow); // MessageDetail kaydi icin

				index++;

				if (index == packageSize) {
					keyD010 = csv[j][1] + "#" + csv[j][2] + "#" + csv[j][3] + "#" + csv[j][4] + "#" + csv[j][6] + "#" + ccpFlag + (isRepoPay ? "#".concat(csv[j][8]) : "");
					if (j + 1 < csv.length) {
						ccpFlagTuble = (csv[j + 1].length == 8 || csv[j + 1].length == 9) ? (csv[j + 1][7].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;
						keyD010Tuble = csv[j + 1][1] + "#" + csv[j + 1][2] + "#" + csv[j + 1][3] + "#" + csv[j + 1][4] + "#" + csv[j + 1][6] + "#" + ccpFlagTuble + (isRepoPay ? "#".concat(csv[j + 1][8]) : "");
					}
					if (keyD010.equals(keyD010Tuble) && !mapForD010Error.containsKey(keyD010)) {

						mapForD010Error.put(keyD010, "");
						packageSize++;
						d010index++;
					}
				}

				if (index == packageSize) {
					tradeBlock.put("msgSeqNoList", msgSeqNoList.toString());
					spBag.put("tradeBlock", tradeBlock);
					spBag.put("PACKAGE_SIZE", new BigDecimal(index));
					tempSP = new SP(spBag);
					packageList.add(tempSP);
					index = 0;
					msgSeqNoList = new StringBuilder("");
					tradeBlock = new SP();
					mapForD010Error = new HashMap<String, String>();
					packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("AS_TRADE_PACKAGE_SIZE", "50").getKeyValue());

				}
			}

			if (index != 0 && index < packageSize) {
				tradeBlock.put("msgSeqNoList", msgSeqNoList.toString());
				spBag.put("tradeBlock", tradeBlock);
				spBag.put("PACKAGE_SIZE", new BigDecimal(index));
				spBag.put("msgSeqNoList", msgSeqNoList.toString());
				tempSP = new SP(spBag);
				packageList.add(tempSP);
			}

			if (d010index > maxD010errorCount)
				MkkLogger.log(MkkLevel.FATAL, "AS110WS >> messageOid: " + msgIdOID + " D010 için kayıt çok fazla, d010 sayısı: " + d010index);

			for (SP packageSP : packageList) {
				TradeUtil.saveTradePackageII(msgIdOID, settDate, packageSP, packageSP.get("PACKAGE_SIZE").toBigDecimal());
			}

			TradeUtil.makeSuccessNotification(spIn, "", false);

			return new SP();
		}
		catch (Exception e) {
			TradeUtil.makeErrorNotification(spIn, "", true, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}// end class