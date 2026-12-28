package tr.com.mkk.ksp.trade.bistech;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class AS112WS {
	/**
	 * AS_AS112_MANUAL_TRADE_CORRECTION
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 **/
	public static SP tradeCorrectionCSV(SP spin) throws KSPException, UnsupportedEncodingException {
		try {
			SP spBag = new SP();
			spin.put("ORDER_INDEX", 0);


			String msgIdOID = spin.getAsString("MESSAGE_OID");
			String settlementType = StringUtils.equals(spin.getAsString("PURPOSE"), TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV)
					? KSPConstants.SETTLEMENT_TYPE_NET
					: KSPConstants.SETTLEMENT_TYPE_BRUT;
			String csvString = spin.getAsString("XML");
			if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
				if (StringUtils.isBlank(csvString)) {
					TradeUtil.makeNotification(spin, ErrorConstants._0000_errorCode, "", "", "", KSPConstants.ALIM_SATIM, "", "", "", "", false,
							null);
					SP ftpMsgNotifSp = new SP();
					ftpMsgNotifSp.putAll(spin);
					ftpMsgNotifSp.put("MSG_FUNCTION_OID", TradeUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(TradeConstants.PURPOSE_AS42FTP_NOTIFICATION_BRUT).getAsString("MSG_FUNC_OID"));
					TradeUtil.makeNotification(ftpMsgNotifSp, ErrorConstants._0000_errorCode, "", "0", "", KSPConstants.ALIM_SATIM, "", "", "", "",
							false, null);
					TradeUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOID, "0");
					return spin;
				}
			}
			String[][] csv = CsvReader.parseAsMatrix(csvString);

			int csvTotalRecordCount = csv.length - 1;
			int tradeNetTotRecNum = Integer.parseInt(csv[0][3]);
			String settDate = csv[0][1];
			TradeUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgIdOID, String.valueOf(tradeNetTotRecNum));

			if (tradeNetTotRecNum != csvTotalRecordCount)
				throw new KSPException(ErrorConstants.D002_errorCode, "ALIM-SATIM-NET listesindeki toplam kayıt sayısı, mesajda yer alan Toplam Kayıt Sayısı‘na eşit olmalıdır.");

			try {
				Set<String> s = new HashSet<String>();
				for (int orderIndex = 1; orderIndex < tradeNetTotRecNum + 1; orderIndex++) {
					if (!s.add(csv[orderIndex][0]))
						throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
				}
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

			spBag.setServiceName(MksServiceEnum.AS_AS110_PROCESS_TRADE_BLOCK);
			spBag.put("purpose", spin.getAsString("PURPOSE"));
			spBag.put("settDate", settDate);
			spBag.put("exchDate", TradeUtil.getAs12ExchangeDate(settDate, KSPConstants.HISSE_SENEDI_PIYASASI));
			spBag.put("msgId", spin.getAsString("MESSAGE_ID"));
			spBag.put("msgIdOID", spin.getAsString("MESSAGE_OID"));
			spBag.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
			spBag.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));

			String userCode = spin.getAsString("SENDER");
			String userType = TradeUtil.getDefinedUser(userCode, "").getAsStringNotFound("USER_TYPE");
			spBag.put("USER_TYPE", userType);

			// OR50 ABS kontrolü parametreleri
			spBag.put("USER_CODE", userCode);
			spBag.put("MSG_TYPE", spin.getAsString("TYPE"));

			// TALIMAT GENEL ZAMAN PARAMETRELERI
			SP spParam = TradeUtil.getTradeTransParam(new SP().put("SETTLEMENT_TYPE", settlementType));
			spBag.put("spParam", spParam);

			// KULLANILAN ALT HESAP KODLARI
			SP spSubACC = new SP();
			SP srvSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST);
			spSubACC.put("subAccOidSerbest", srvSubAcc.getAsString("subAccOid"));
			srvSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.TAV);
			spSubACC.put("subAccOidTav", srvSubAcc.getAsString("subAccOid"));

			// ------------------------------------------------------------
			// Takas Tipi BRÜT için kullanılan Alt hesap kodları
			// ------------------------------------------------------------
			if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				srvSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.BRUT);
				spSubACC.put("subAccOidBrut", srvSubAcc.getAsString("subAccOid"));
			}
			spBag.put("spSubACC", spSubACC);
			spBag.put("SETTLEMENT_TYPE", settlementType);

			// KULLANILAN TALİMAT KODLARI
			SP spInst = new SP();
			SP instOut = new SP();
			if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType)) {
				// ------------------------------------------------------------
				// Takas Tipi NET için kullanılan Talimat kodları
				// ------------------------------------------------------------
				instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);
				spInst.put("instYBSAB", instOut.getAsString("MKK_INST_CODE_OID"));
				instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
				spInst.put("instYBSAC", instOut.getAsString("MKK_INST_CODE_OID"));
				instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
				spInst.put("instYBALC", instOut.getAsString("MKK_INST_CODE_OID"));

			}
			else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				// ------------------------------------------------------------
				// Takas Tipi BRÜT için kullanılan Talimat kodları
				// ------------------------------------------------------------
				instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);
				spInst.put("instBTSAB", instOut.getAsString("MKK_INST_CODE_OID"));
				instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
				spInst.put("instBTSAC", instOut.getAsString("MKK_INST_CODE_OID"));
				instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
				spInst.put("instBTALC", instOut.getAsString("MKK_INST_CODE_OID"));

			}
			spBag.put("spInst", spInst);

			String takasOid = TradeUtil.getMemberOid(KSPConstants.TAKASBANK_CODE);

			spBag.put("takasOid", takasOid); // Takasbank
			spBag.put("errorCodeOid", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());

			// Tüm kayıtlı üyeler için geçerlilik kontrolünü yapıyor...
			HashMap<String, String> setII = new HashMap<String, String>();// Aracı kurum vektoru
			for (int orderIndex = 1; orderIndex < tradeNetTotRecNum + 1; orderIndex++) {
				setII.put(csv[orderIndex][1], null);
			}
			Object[] iiArray = setII.keySet().toArray();
			for (int i = 0; i < iiArray.length; i++) {
				String ii = (String) iiArray[i];
				try {
					SP spMbr = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(ii, userType, spin.getAsString("TYPE"), spin.getAsString("PURPOSE"),
							KSPConstants.SENDER, KSPConstants.MICS_XIST);
					// success verification
					setII.put(ii, ErrorConstants._0000_errorCode);
					setII.put(ii + "_OID", spMbr.getAsString("MBR_OID"));
				}
				catch (KSPException e) {
					setII.put(ii, e.getCode());
					setII.put(ii + "_OID", "");
				}
			}

			csv = (String[][]) ArrayUtils.remove(csv, 0);

			Arrays.sort(csv, new Comparator<Object>() { // member, isin, Delete/Insert ordering
				public int compare(Object a, Object b) {
					String[] lineA = (String[]) a;
					String[] lineB = (String[]) b;
					int instComp = lineA[1].compareTo(lineB[1]);

					if (instComp == 0)
						instComp = lineA[2].compareTo(lineB[2]);

					if (instComp == 0)
						instComp = lineA[3].compareTo(lineB[3]);

					if (instComp == 0)
						instComp = lineA[4].compareTo(lineB[4]);

					if (instComp == 0) {
						String ccpFlagLineA = lineA.length == 9 ? (lineA[8].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;
						String ccpFlagLineB = lineB.length == 9 ? (lineB[8].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;
						instComp = ccpFlagLineA.compareTo(ccpFlagLineB);
						if (instComp < 0)
							instComp = 1;
						else if (instComp > 0)
							instComp = -1;
						else
							instComp = 0;
					}
					
					if (instComp == 0)
						instComp = lineA[6].compareTo(lineB[6]);

					if (instComp == 0) {
						instComp = lineA[7].compareTo(lineB[7]);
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

			String intInstCode = "";
			String isinKod = "";
			int index = 0;
			SP tradeBlock = new SP();
			HashMap<String, String> cacheAKPortfoy = TradeUtil.getHatasizAK();
			HashMap<String, String> cacheTavbPreferences = TradeUtil.getTAVBPreferences();
			HashMap<String, String> isinMicCache = new HashMap<String, String>();
			HashMap<String, String> cacheAKHavuz;
			HashMap<String, String> cacheAKNCHavuz = new HashMap<>();
			if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				cacheAKHavuz = TradeUtil.getAKHavuz(KSPConstants.AK_TAKAS_HAVUZ_HESABI);
				cacheAKNCHavuz = TradeUtil.getAKHavuz(KSPConstants.AK_NCCP_TAKAS_HAVUZ_HESABI);
			}

			else
				cacheAKHavuz = TradeUtil.getAKHavuz(KSPConstants.OPSIYON_AK_TAKAS_HAVUZ_HESABI);

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("AS112_TRADE_PACKAGE_SIZE", "50").getKeyValue());

			int maxD010errorCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("AS_MAX_D010_ERROR_COUNT", "10").getKeyValue());

			String csvRow = "";
			List<SP> packageList = new ArrayList<SP>();
			SP tempSP;
			HashMap<String, String> mapForD010Error = new HashMap<String, String>();
			HashMap<String, String> cancelInstAllMap = new HashMap<String, String>();
			SP cancelInstSP = new SP();

			String keyCancelInst, keyD010, keyD010Tuble = "";
			int d010index = 0;
			StringBuilder msgSeqNoList = new StringBuilder("");
			String ccpFlag, ccpFlagTuble = "";
			for (int j = 0; j < csv.length; j++) {
				csvRow = StringUtils.join(csv[j], ",");

				
				if(csv[j].length == 9) {
					if(!(csv[j][8].equals(TradeConstants.CCP_VALUE) || csv[j][8].equals(TradeConstants.NCCP_VALUE)))
						throw new KSPException(ErrorConstants.X002_errorCode, "CSV Format hatası!");
				}				
				
				if(!(csv[j][6].equals(TradeConstants.DEBIT_VALUE) || csv[j][6].equals(TradeConstants.CREDIT_VALUE))) {
					throw new KSPException(ErrorConstants.X002_errorCode, "CSV Format hatası!");
				}
				
				if(!(csv[j][7].equals(TradeConstants.PRELIMINARY) || csv[j][7].equals(TradeConstants.FINAL))) {
					throw new KSPException(ErrorConstants.X002_errorCode, "CSV Format hatası!");
				}


				ccpFlag = csv[j].length == 9 ? (csv[j][8].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;
				

				intInstCode = csv[j][1];// Aracı kurum kodu
				isinKod = csv[j][4];// isin

				boolean isSettlementDateExist = SettlementCalendarUtil.isSettlementDateDefined(settDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

				if (!isSettlementDateExist || !MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(settDate), new MKKDateTime(true))) {
					throw new KSPException(ErrorConstants.T016_errorCode,
							"Takas tarihi, güncel tarihten büyük eşit ve takas takvim listesinde işlem yapılabilecek tarih olmalıdır.");
				}

				// ISIN + MIC validate edilmemişse validate edilir.
				if (!isinMicCache.containsKey(isinKod)) {
					try {
						isinMicCache.put(isinKod + "_OID", TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isinKod, KSPConstants.MICS_XIST,
								userType, spin.getAsString("TYPE"), spin.getAsString("PURPOSE")).getAsString("ISIN_MIC_OID"));
						isinMicCache.put(isinKod, ErrorConstants._0000_errorCode);
					}
					catch (KSPException e) {
						isinMicCache.put(isinKod + "_OID", "");
						isinMicCache.put(isinKod, e.getCode());
					}
				}

				tradeBlock.put("LIST", index, "ISIN_MIC_VALIDATION_CODE", (String) isinMicCache.get(isinKod));
				tradeBlock.put("LIST", index, "MEMBER_VALIDATION_CODE", (String) setII.get(intInstCode));
				tradeBlock.put("LIST", index, "ISIN_MIC_OID", (String) isinMicCache.get(isinKod + "_OID"));
				tradeBlock.put("LIST", index, "MEMBER_OID", (String) setII.get(intInstCode + "_OID"));

				if (ccpFlag.equals(TradeConstants.CCP)) {

					if (cacheAKHavuz.containsKey(intInstCode)) {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", (String) cacheAKHavuz.get(intInstCode));
					}
					else {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", "");
					}
				}
				else {
					if (cacheAKNCHavuz.containsKey(intInstCode)) {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", (String) cacheAKNCHavuz.get(intInstCode));
					}
					else {
						tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", "");
					}
				}
				// AS306
				if (cacheAKPortfoy.containsKey(intInstCode)) {
					tradeBlock.put("LIST", index, "AK_PORTFOY", (String) cacheAKPortfoy.get(intInstCode));
					tradeBlock.put("LIST", index, "AK_PORTFOY_STAT", true);
				}
				else {
					tradeBlock.put("LIST", index, "AK_PORTFOY", "");
					tradeBlock.put("LIST", index, "AK_PORTFOY_STAT", false);
				}
				if (cacheTavbPreferences.containsKey(intInstCode)) {
					tradeBlock.put("LIST", index, "TAVB_PREF", (String) cacheTavbPreferences.get(intInstCode));
				}
				else {
					tradeBlock.put("LIST", index, "TAVB_PREF", TradeConstants.MBR_TAVB_PREFERENCE_1);
				}

				msgSeqNoList.append(csv[j][0] + ",");
				tradeBlock.put("LIST", index, "msgSeqNo", csv[j][0]); // kayıt no
				tradeBlock.put("LIST", index, "csdInstCode", csv[j][2]); // saklamacı kurum kodu
				tradeBlock.put("LIST", index, "invsAccNo", csv[j][3]); // yatırımcı hesap numarası,
				tradeBlock.put("LIST", index, "amount", csv[j][5]); // Talimat adedi
				tradeBlock.put("LIST", index, "debitOrCredit", csv[j][6]); // Borç/Alacak
				tradeBlock.put("LIST", index, "type", csv[j][7]); // Silme/Düzeltme
				tradeBlock.put("LIST", index, "secAddDef", KSPConstants.ADD_DEF_CODE_A); // Ek Tanım
				tradeBlock.put("LIST", index, "ccpFlag", ccpFlag);// ccp/nccp
				tradeBlock.put("LIST", index, "intInstCode", intInstCode);
				tradeBlock.put("LIST", index, "isinKod", isinKod);
				tradeBlock.put("LIST", index, "CSV_ROW", csvRow); // MessageDetail kaydi icin

				index++;

				if (index == packageSize) {
					keyD010 = csv[j][1] + "#" + csv[j][2] + "#" + csv[j][3] + "#" + csv[j][4] + "#" + csv[j][6] + "#" + ccpFlag;
					if (j + 1 < csv.length) {
						ccpFlagTuble = csv[j + 1].length == 9 ? (csv[j + 1][8].equals(TradeConstants.CCP_VALUE) ? TradeConstants.CCP : TradeConstants.NCCP) : TradeConstants.CCP;
						keyD010Tuble = csv[j + 1][1] + "#" + csv[j + 1][2] + "#" + csv[j + 1][3] + "#" + csv[j + 1][4] + "#" + csv[j + 1][6] + "#" + ccpFlagTuble;
					}
					if (keyD010.equals(keyD010Tuble) && !mapForD010Error.containsKey(keyD010)) {
						mapForD010Error.put(keyD010, "");
						packageSize++;
						d010index++;
					}
				}

				if (csv[j][7].equals(TradeConstants.PRELIMINARY)) {
					if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_BRUT)) {
						keyCancelInst = tradeBlock.getAsString("LIST", index - 1, "MEMBER_OID") + "#" + tradeBlock.getAsString("LIST", index - 1, "isinKod") + "#" + csv[j][6] + "#" + ccpFlag;
					}
					else {
						keyCancelInst = tradeBlock.getAsString("LIST", index - 1, "MEMBER_OID") + "#" + tradeBlock.getAsString("LIST", index - 1, "isinKod") + "#" + ccpFlag;
					}
					if (!cancelInstAllMap.containsKey(keyCancelInst)) {
						cancelInstAllMap.put(keyCancelInst, "");
						if (!cancelInstSP.existsKey(keyCancelInst))
							cancelInstSP.put(keyCancelInst, "1");
					}
					else {
						if (!cancelInstSP.existsKey(keyCancelInst))
							cancelInstSP.put(keyCancelInst, "0");
					}
				}

				if (index == packageSize) {
					tradeBlock.put("cancelInstSP", cancelInstSP);
					tradeBlock.put("msgSeqNoList", msgSeqNoList.toString());
					spBag.put("tradeBlock", tradeBlock);
					spBag.put("PACKAGE_SIZE", new BigDecimal(index));
					tempSP = new SP(spBag);
					packageList.add(tempSP);
					index = 0;
					msgSeqNoList = new StringBuilder("");
					tradeBlock = new SP();
					cancelInstSP = new SP();
					mapForD010Error = new HashMap<String, String>();
					packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("AS112_TRADE_PACKAGE_SIZE", "50").getKeyValue());
				}
			}

			if (index != 0 && index < packageSize) {
				tradeBlock.put("cancelInstSP", cancelInstSP);
				tradeBlock.put("msgSeqNoList", msgSeqNoList.toString());
				spBag.put("tradeBlock", tradeBlock);
				spBag.put("PACKAGE_SIZE", new BigDecimal(index));
				tempSP = new SP(spBag);
				packageList.add(tempSP);
			}

			if (d010index > maxD010errorCount)
				MkkLogger.log(MkkLevel.FATAL, "AS112WS >> messageOid: " + msgIdOID + " D010 için kayıt çok fazla, d010 sayısı: " + d010index);

			for (SP packageSP : packageList) {
				TradeUtil.saveTradePackageII(msgIdOID, settDate, packageSP, packageSP.get("PACKAGE_SIZE").toBigDecimal());
			}

			TradeUtil.makeNotification(spin, ErrorConstants._0000_errorCode, "", "", "", "", "", "", "", "", false, null);
			return new SP();
		}
		catch (Exception e) {
			TradeUtil.makeNotification(spin, new KSPException(e).getCode(), new KSPException(e).getMessage(), "", "", "", "", "", "", "", true, null);
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}// class
