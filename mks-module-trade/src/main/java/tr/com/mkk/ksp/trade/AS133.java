package tr.com.mkk.ksp.trade;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.InvSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class AS133 implements KSPConstants

{

	/**
	 * @author merden
	 * @param spin
	 * @return
	 * @throws KSPException
	 * @throws UnsupportedEncodingException
	 */
	@MksService(serviceName = MksServiceEnum.AS_AS133_TRADE_CORRECTION_CSV)
	public SP tradeCorrectionCSV(SP spin) throws KSPException, UnsupportedEncodingException {
		String msgType = "", purpose = "";
		int orderSum = 0;
		try {
			List<String> setDateList = new ArrayList<String>();
			int listCount = 0;
			int tradeNetTotRecNum = 0;
			String sMsgIdOid = spin.getAsString("MESSAGE_OID");
			String settlement_type = spin.getAsString("SETTLEMENT_TYPE");
			msgType = KSPConstants.ALIM_SATIM;
			purpose = TradeConstants.PURPOSE_SEND_SETTL_INFO_CSV;
			String xMarketCode = HISSE_SENEDI_PIYASASI;

			String date = spin.getAsStringNotFound("DATE");

			String settDate = SettlementCalendarUtil.getSettlementDateFirstAfterNotEqual(date.equals("") ? new MKKDateTime(true).toDateString() : date, KSPConstants.MICS_XIST, xMarketCode);

			setDateList.add(listCount, settDate);

			for (int k = 0; k < setDateList.size(); k++) {
				settDate = setDateList.get(k).toString();

				List<InvSettlementDc> lstInvSettlementDc = getRelatedInvSettlementDc(settDate, settlement_type);
				spin.put("ORDER_INDEX", 0);

				tradeNetTotRecNum = lstInvSettlementDc.size();
				TradeUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(spin.getAsString("MESSAGE_OID"), String.valueOf(tradeNetTotRecNum));
				MkkLogger.log(MkkLevel.INFO, settDate + "gunu icin islenen kayit sayisi: " + tradeNetTotRecNum);

				String micCode = KSPConstants.MICS_XIST;
				boolean isSettlementDateDefined = SettlementCalendarUtil.isSettlementDateDefined(settDate, micCode, xMarketCode);

				if (!isSettlementDateDefined || !MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(settDate), date.equals("") ? new MKKDateTime(true) : new MKKDateTime(date))) {
					throw new KSPException(ErrorConstants.T016_errorCode,
							"Takas tarihi, güncel tarihten büyük eşit ve takas takvim listesinde işlem yapılabilecek tarih olmalıdır.");
				}

				SP spBag = new SP();
				spBag.setServiceName(MksServiceEnum.AS_AS110_PROCESS_TRADE_BLOCK);
				spBag.put("MSG_TYPE", msgType);
				spBag.put("settDate", settDate);
				spBag.put("exchDate", date.equals("") ? new MKKDateTime(true).toDateString() : date);
				spBag.put("micKod", micCode);
				spBag.put("msgId", spin.getAsString("MESSAGE_ID"));
				spBag.put("msgIdOID", spin.getAsString("MESSAGE_OID"));
				spBag.put("PURPOSE", spin.getAsString("PURPOSE"));
				spBag.put("SENDER_REFERENCE", "1");
				spBag.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
				String userType = TradeUtil.getDefinedUser("SENDER", "").getAsStringNotFound("USER_TYPE");
				spBag.put("USER_TYPE", userType);
				spBag.put("USER_CODE", "");

				spBag.put("SETTLEMENT_TYPE", settlement_type);

				SP spParam = TradeUtil.call_PARAMETER_GET_TRADE_TRANS_PARAM(settlement_type);
				spBag.put("spParam", spParam);

				SP spSubACC = new SP();
				SP srvSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST);
				spSubACC.put("subAccOidSerbest", srvSubAcc.getAsString("subAccOid"));
				srvSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(TAV);
				spSubACC.put("subAccOidTav", srvSubAcc.getAsString("subAccOid"));

				// ------------------------------------------------------------
				// Takas Tipi BRÜT için kullanılan Alt hesap kodları
				// ------------------------------------------------------------
				if (SETTLEMENT_TYPE_BRUT.equals(settlement_type)) {
					srvSubAcc = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(BRUT);
					spSubACC.put("subAccOidBrut", srvSubAcc.getAsString("subAccOid"));
				}
				spBag.put("spSubACC", spSubACC);

				SP spInst = new SP();
				SP instOut = new SP();

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlement_type)) {
					// ------------------------------------------------------------
					// Takas Tipi NET için kullanılan Talimat kodları
					// ------------------------------------------------------------
					instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);
					spInst.put("instYBSAB", instOut.getAsString("MKK_INST_CODE_OID"));
					instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
					spInst.put("instYBSAC", instOut.getAsString("MKK_INST_CODE_OID"));
					instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
					spInst.put("instYBALC", instOut.getAsString("MKK_INST_CODE_OID"));
					spBag.put("purpose", TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV);
				}
				else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlement_type)) {
					// ------------------------------------------------------------
					// Takas Tipi BRÜT için kullanılan Talimat kodları
					// ------------------------------------------------------------
					instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);
					spInst.put("instBTSAB", instOut.getAsString("MKK_INST_CODE_OID"));
					instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
					spInst.put("instBTSAC", instOut.getAsString("MKK_INST_CODE_OID"));
					instOut = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
					spInst.put("instBTALC", instOut.getAsString("MKK_INST_CODE_OID"));
					spBag.put("purpose", TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT);
				}

				spBag.put("spInst", spInst);

				String takasOid = TradeUtil.call_ACCOUNT_GET_MEMBER("", TAKAS).getAsString("MBR_OID");

				spBag.put("takasOid", takasOid);

				SP srvTakasHvz = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(takasOid, TAKASBANK_TAKAS_HAVUZ_HESABI);
				spBag.put("takasHvzOid", srvTakasHvz.getAsString("ACC_OID"));
				spBag.put("errorCodeOid", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());

				HashMap<String, String> setII = new HashMap<String, String>(301);// Aracı kurum vektoru

				for (int orderIndex = 0; orderIndex < lstInvSettlementDc.size(); orderIndex++) {
					InvSettlementDc inv = (InvSettlementDc) lstInvSettlementDc.get(orderIndex);
					setII.put(inv.getIiMbrIdOid(), null);
				}

				// Tüm kayıtlı üyeler için geçerlilik kontrolünü yapıyor...
				Object[] iiArray = setII.keySet().toArray();
				for (int i = 0; i < iiArray.length; i++) {
					String instOid = (String) iiArray[i];
					String instCode = TradeUtil.call_ACCOUNT_GET_MEMBER_ByOid(instOid).getAsString("MBR_ID");
					try {
						SP spMbr = TradeUtil.call_ACCOUNT_VALIDATE_MEMBER(instCode, userType, msgType, purpose, SENDER, KSPConstants.MICS_XIST);
						// success verification
						setII.put(instCode, ErrorConstants._0000_errorCode);
						setII.put(instCode + "_OID", spMbr.getAsString("MBR_OID"));
					}
					catch (KSPException e) {
						setII.put(instCode, e.getCode());
						setII.put(instCode + "_OID", "");
					}
				}

				String intInstCode = "";
				String isinKod = "";
				int index = 0;
				SP tradeBlock = new SP();

				HashMap<String, String> isinMicCache = new HashMap<String, String>(600);
				HashMap<String, String> addDefCache = new HashMap<String, String>();

				HashMap<String, String> cacheAKHavuz = TradeUtil.getAKHavuz(KSPConstants.AK_TAKAS_HAVUZ_HESABI);
				HashMap<String, String> cacheAKNCHavuz = TradeUtil.getAKHavuz(KSPConstants.AK_NCCP_TAKAS_HAVUZ_HESABI);
				HashMap<String, String> cacheAKPortfoy = TradeUtil.getHatasizAK();
				HashMap<String, String> cacheTavbPreferences = TradeUtil.getTAVBPreferences();

				int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("AS112_TRADE_PACKAGE_SIZE", "50").getKeyValue());

				List<SP> packageList = new ArrayList<SP>();
				SP tempSP;
				StringBuilder msgSeqNoList = new StringBuilder("");

				for (int j = 0; j < tradeNetTotRecNum; j++) {
					// Üye + kıymet bazında aynı olmayan kayıtlara bakılmalıdır.
					InvSettlementDc inv = (InvSettlementDc) lstInvSettlementDc.get(j);

					intInstCode = TradeUtil.call_ACCOUNT_GET_MEMBER_ByOid(inv.getIiMbrIdOid()).getAsString("MBR_ID");
					isinKod = inv.getIsinCode();

					String csvRow = TradeUtil.getcsvRowFromMessageDetails(inv.getMsgSeqNo(), inv.getMsgIdOid());

					MkkLogger.log(MkkLevel.INFO, "AS133 >> messageOid: " + sMsgIdOid + " islenen kayıt messageOid: " + inv.getMsgIdOid() + " msgSeqNo: " + inv.getMsgSeqNo() + " csvRow: " + csvRow);

					String ccpFlag = inv.getCcpFlag();

					// ISIN + MIC validation
					// Daha önce ilgili isin_mic kontrol edilmiş mi ?
					if (!isinMicCache.containsKey(isinKod)) {
						try {
							isinMicCache.put(isinKod + "_OID",
									TradeUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isinKod, KSPConstants.MICS_XIST, userType, msgType, purpose)
											.getAsString("ISIN_MIC_OID"));
							isinMicCache.put(isinKod, ErrorConstants._0000_errorCode);
						}
						catch (KSPException e) {
							isinMicCache.put(isinKod + "_OID", "");
							isinMicCache.put(isinKod, e.getCode());
						}
					}

					tradeBlock.put("LIST", index, "ISIN_MIC_VALIDATION_CODE", (String) isinMicCache.get(isinKod));
					tradeBlock.put("LIST", index, "ISIN_MIC_OID", (String) isinMicCache.get(isinKod + "_OID"));
					tradeBlock.put("LIST", index + 1, "ISIN_MIC_VALIDATION_CODE", (String) isinMicCache.get(isinKod));
					tradeBlock.put("LIST", index + 1, "ISIN_MIC_OID", (String) isinMicCache.get(isinKod + "_OID"));

					if (ccpFlag.equals(TradeConstants.CCP)) {
						if (cacheAKHavuz.containsKey(intInstCode)) {
							tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", (String) cacheAKHavuz.get(intInstCode));
							tradeBlock.put("LIST", index + 1, "II_POOL_ACCOUNT", (String) cacheAKHavuz.get(intInstCode));
						}
						else {
							tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", "");
							tradeBlock.put("LIST", index + 1, "II_POOL_ACCOUNT", "");
						}
					}
					else {
						if (cacheAKNCHavuz.containsKey(intInstCode)) {
							tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", (String) cacheAKNCHavuz.get(intInstCode));
							tradeBlock.put("LIST", index + 1, "II_POOL_ACCOUNT", (String) cacheAKNCHavuz.get(intInstCode));
						}
						else {
							tradeBlock.put("LIST", index, "II_POOL_ACCOUNT", "");
							tradeBlock.put("LIST", index + 1, "II_POOL_ACCOUNT", "");
						}
					}
					// AS306
					if (cacheAKPortfoy.containsKey(intInstCode)) {
						tradeBlock.put("LIST", index, "AK_PORTFOY", (String) cacheAKPortfoy.get(intInstCode));
						tradeBlock.put("LIST", index + 1, "AK_PORTFOY", (String) cacheAKPortfoy.get(intInstCode));

						tradeBlock.put("LIST", index, "AK_PORTFOY_STAT", true);
						tradeBlock.put("LIST", index + 1, "AK_PORTFOY_STAT", true);
					}
					else {
						tradeBlock.put("LIST", index, "AK_PORTFOY", "");
						tradeBlock.put("LIST", index, "AK_PORTFOY_STAT", false);
						tradeBlock.put("LIST", index + 1, "AK_PORTFOY", "");
						tradeBlock.put("LIST", index + 1, "AK_PORTFOY_STAT", false);
					}
					if (cacheTavbPreferences.containsKey(intInstCode)) {
						tradeBlock.put("LIST", index, "TAVB_PREF", (String) cacheTavbPreferences.get(intInstCode));
						tradeBlock.put("LIST", index + 1, "TAVB_PREF", (String) cacheTavbPreferences.get(intInstCode));
					}
					else {
						tradeBlock.put("LIST", index, "TAVB_PREF", TradeConstants.MBR_TAVB_PREFERENCE_1);
						tradeBlock.put("LIST", index + 1, "TAVB_PREF", TradeConstants.MBR_TAVB_PREFERENCE_1);
					}

					tradeBlock.put("LIST", index, "intInstCode", intInstCode);
					tradeBlock.put("LIST", index, "MEMBER_VALIDATION_CODE", (String) setII.get(intInstCode));
					tradeBlock.put("LIST", index, "MEMBER_OID", (String) setII.get(intInstCode + "_OID"));
					tradeBlock.put("LIST", index, "isinKod", isinKod);

					// son paket islenecektir.
					tradeBlock.put("LIST", index, "msgSeqNo", inv.getMsgSeqNo()); // kayıt no
					tradeBlock.put("LIST", index, "msgIdOid", sMsgIdOid); // msg id oid
					String csdinstInstCode = TradeUtil.call_ACCOUNT_GET_MEMBER_ByOid(inv.getCiMbrIdOid()).getAsString("MBR_ID");

					tradeBlock.put("LIST", index, "csdInstCode", csdinstInstCode); // saklamacı kurum kodu
					tradeBlock.put("LIST", index, "invsAccNo", inv.getIiMbrAccNo()); // yatırımcı hesap numarası,
					tradeBlock.put("LIST", index, "secAddDef", inv.getAddDefCodeOid()); // Ek Tanım
					tradeBlock.put("LIST", index, "debitOrCredit", inv.getDcFlag()); // Borç/Alacak
					tradeBlock.put("LIST", index, "amount", inv.getAmount()); // Talimat adedi
					tradeBlock.put("LIST", index, "ccpFlag", ccpFlag); // Talimat adedi
					tradeBlock.put("LIST", index, "type", TradeConstants.PRELIMINARY); // Silme/Düzeltme

					String addDefCodeOid = inv.getAddDefCodeOid();
					String addDefCode = TradeUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByOid(addDefCodeOid).getAsString("ADD_DEF_CODE");

					if (!addDefCache.containsKey(addDefCode)) {
						try {
							SP spAddDef = TradeUtil.call_SECURITIES_VALIDATE_SEC_ADDEF(addDefCode, userType, msgType, purpose, intInstCode,
									KSPConstants.SENDER);
							addDefCache.put(addDefCode + "_OID", spAddDef.getAsString("ADD_DEF_CODE_OID"));
							addDefCache.put(addDefCode, ErrorConstants._0000_errorCode);
						}
						catch (KSPException e) {
							addDefCache.put(addDefCode + "_OID", "");
							addDefCache.put(addDefCode, e.getCode());
						}
					}
					tradeBlock.put("LIST", index, "ADD_DEF_VALIDATION_CODE", (String) addDefCache.get(addDefCode));
					tradeBlock.put("LIST", index, "ADD_DEF_OID", (String) addDefCache.get(addDefCode + "_OID"));
					tradeBlock.put("LIST", index, "MESSAGE_DETAIL_CSVROW", csvRow);

					tradeBlock.put("LIST", index + 1, "intInstCode", intInstCode);
					tradeBlock.put("LIST", index + 1, "MEMBER_VALIDATION_CODE", (String) setII.get(intInstCode));
					tradeBlock.put("LIST", index + 1, "MEMBER_OID", (String) setII.get(intInstCode + "_OID"));
					tradeBlock.put("LIST", index + 1, "isinKod", isinKod);

					// Insert icin kayit giriliyor.
					tradeBlock.put("LIST", index + 1, "msgSeqNo", inv.getMsgSeqNo()); // kayıt no
					tradeBlock.put("LIST", index + 1, "msgIdOid", sMsgIdOid); // msg id oid
					tradeBlock.put("LIST", index + 1, "csdInstCode", csdinstInstCode); // saklamacı kurum kodu
					tradeBlock.put("LIST", index + 1, "invsAccNo", inv.getIiMbrAccNo()); // yatırımcı hesap numarası,
					tradeBlock.put("LIST", index + 1, "secAddDef", inv.getAddDefCodeOid()); // Ek Tanım
					tradeBlock.put("LIST", index + 1, "debitOrCredit", inv.getDcFlag()); // Borç/Alacak
					tradeBlock.put("LIST", index + 1, "amount", inv.getAmount()); // Talimat adedi
					tradeBlock.put("LIST", index + 1, "ccpFlag", ccpFlag); // Talimat adedi
					tradeBlock.put("LIST", index + 1, "type", TradeConstants.FINAL); // Silme/Düzeltme
					tradeBlock.put("LIST", index + 1, "ADD_DEF_VALIDATION_CODE", (String) addDefCache.get(addDefCode));
					tradeBlock.put("LIST", index + 1, "ADD_DEF_OID", (String) addDefCache.get(addDefCode + "_OID"));
					tradeBlock.put("LIST", index + 1, "MESSAGE_DETAIL_CSVROW", csvRow);

					// ----------------------------
					// OR50 ABS kontrolü parametreleri
					// ----------------------------
					SP spInvSettMsg = TradeUtil.call_ACCESS_CONTROL_GET_USER_CODE_BY_MSG(inv.getMsgIdOid());
					tradeBlock.put("LIST", index, "USER_CODE", spInvSettMsg.getAsString("USER_CODE"));
					tradeBlock.put("LIST", index + 1, "USER_CODE", spInvSettMsg.getAsString("USER_CODE"));

					msgSeqNoList.append(inv.getMsgSeqNo() + ",");

					index += 2; // Bir Delete ve Bir de Insert icin.

					if (index == 2 * packageSize) {
						tradeBlock.put("msgSeqNoList", msgSeqNoList.toString());
						spBag.put("tradeBlock", tradeBlock);
						spBag.put("PACKAGE_SIZE", new BigDecimal(index));
						tempSP = new SP(spBag);
						packageList.add(tempSP);
						index = 0;
						msgSeqNoList = new StringBuilder("");
						tradeBlock = new SP();
					}

				}

				if (index != 0 && index < 2 * packageSize) {
					tradeBlock.put("msgSeqNoList", msgSeqNoList.toString());
					spBag.put("tradeBlock", tradeBlock);
					spBag.put("PACKAGE_SIZE", new BigDecimal(index));
					tempSP = new SP(spBag);
					packageList.add(tempSP);
				}

				for (SP packageSP : packageList) {
					TradeUtil.saveTradePackageII(sMsgIdOid, settDate, packageSP, packageSP.get("PACKAGE_SIZE").toBigDecimal());
				}

				MkkLogger.log(MkkLevel.INFO, "AS133 >> Mesaji Alindi: " + sMsgIdOid + ", paketleme tamamlandi, isleme basladi. Toplam: " + index + " paket işlemeye başlayacaktir.");

				orderSum += index;
			}

			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

			TradeUtil.makeNotification(spin, ErrorConstants._0000_errorCode, "", "", "", msgType, "", "", "", "", false, null);
			return new SP();
		}
		catch (Exception e) {

			TradeUtil.makeNotification(spin, new KSPException(e).getCode(), "", "", "", msgType, "", "", "", "", true, null);
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * SERVICE : ilgili inv_Settlement_dc"leri doner.
	 * 
	 * @param sSettlementDate
	 * @return lstInvSettlementDc
	 * @throws KSPException Onemlidir mutlaka sirlai olmalidir.
	 */
	@SuppressWarnings("unchecked")
	public static List<InvSettlementDc> getRelatedInvSettlementDc(String sSettlementDate, String settType) throws KSPException {
		List<InvSettlementDc> lstInvSettlementDc = null;
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select inv from InvSettlementDc inv ");
			queryBuilder.append(" where inv.settlementDate = to_date( :pSettlementDate , 'YYYYMMDD')");
			queryBuilder.append("   and inv.opStat = :pActive and inv.settlementType like :settType");
			queryBuilder.append("   and ( inv.errorCode.errorCode = :pY001 ");
			queryBuilder.append("      or inv.errorCode.errorCode = :pH103 ");
			queryBuilder.append("      or inv.errorCode.errorCode = :pY004 ");
			queryBuilder.append("      or inv.errorCode.errorCode = :pY012 "); // controlInvestor
			queryBuilder.append("      or inv.errorCode.errorCode = :pY019 "); // controlInvestor
			queryBuilder.append("      or inv.errorCode.errorCode = :pY242 "); // controlInvestor
			queryBuilder.append("      or inv.errorCode.errorCode = :pY011 ");
			queryBuilder.append("       ) ");
			queryBuilder.append(" order by inv.iiMbrIdOid, inv.isinMicOid" );
			// mutlaka sirali olmalidir.

			Session session = HibernateUtil.getSession();
			
			Query<InvSettlementDc> query = session.createQuery(queryBuilder.toString());
			query.setParameter("pSettlementDate", sSettlementDate);
			query.setParameter("pActive", KSPConstants.ACTIVE);
			query.setParameter("pY001", ErrorConstants.Y001_errorCode);
			query.setParameter("pH103", ErrorConstants.H103_errorCode);
			query.setParameter("pY004", ErrorConstants.Y004_errorCode);
			query.setParameter("pY012", ErrorConstants.Y012_errorCode);
			query.setParameter("pY019", ErrorConstants.Y019_errorCode);
			query.setParameter("pY242", ErrorConstants.Y242_errorCode);
			query.setParameter("pY011", ErrorConstants.Y011_errorCode);
			query.setParameter("settType", settType + "%");
			lstInvSettlementDc = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return getHatasizInvSettlementDc(lstInvSettlementDc, sSettlementDate, settType);
	}

	/**
	 * SERVICE : ilgili inv_Settlement_dc"leri doner.
	 * 
	 * @param sSettlementDate
	 * @return lstInvSettlementDc
	 * @throws KSPException Onemlidir mutlaka sirlai olmalidir.
	 */
	public static List<InvSettlementDc> getHatasizInvSettlementDc(List<InvSettlementDc> lstInvSettlementDc, String sSettlementDate, String settType) throws KSPException {
		List<InvSettlementDc> lstCorrected = new ArrayList<>(); // Sadece hatasiz calisacak olan
		// Liste belirlenmelidir.
		String msgType = KSPConstants.ALIM_SATIM;
		for (InvSettlementDc inv : lstInvSettlementDc) {
			String sDebitOrCredit = inv.getDcFlag();
			String csdInstCode = TradeUtil.call_ACCOUNT_GET_MEMBER_ByOid(inv.getCiMbrIdOid()).getAsString("MBR_ID");
			String isinKod = inv.getIsinCode();
			String micKod = KSPConstants.MICS_XIST;
			String accNo = inv.getIiMbrAccNo();
			String amount = inv.getAmount().toString();
			String sHatasiz = ErrorConstants._0000_errorCode;
			String msgIdOid = inv.getMsgIdOid();
			String sResultErrorCode = sHatasiz; // ilk once hatasiz kabul
												// edilir.
			String invAccClass = "";
			// Y097
			try {
				SP spCSDMbr = TradeUtil.call_ACCOUNT_GET_MEMBER(csdInstCode, "");
				if (!spCSDMbr.existsKey("MBR_OID")) {
					sResultErrorCode = ErrorConstants.Y097_errorCode;
				}
			}
			catch (Exception e) {
				sResultErrorCode = ErrorConstants.Y097_errorCode;
			}

			if (sResultErrorCode.equals(sHatasiz)) {
				SP spAccount = TradeUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(csdInstCode, accNo);
				if (spAccount.isEmpty()) {
					sResultErrorCode = ErrorConstants.Y001_errorCode;
				}
				else if (spAccount.existsKey("ACC_CLASS")) {
					invAccClass = spAccount.getAsString("ACC_CLASS");
					
					// Y011
					if (!spAccount.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_ACC_BANN_STAT).equals(NORMAL_ISLEM_YAPABILIR))
						sResultErrorCode = ErrorConstants.Y011_errorCode;
				}
				else
					sResultErrorCode = ErrorConstants.Y099_errorCode;
			}

			if (sResultErrorCode.equals(sHatasiz)) {
				if (!(invAccClass.equals(YTRMC_SKLM_HSB) || invAccClass.equals(PRTFY_YNTM_ISLEMCI_SKLM_HSB) ||
						invAccClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB) || invAccClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) ||
						invAccClass.equals(PRTFY_YTRMC_SKLM_HSB) || invAccClass.equals(AK_PORTFOY_HESABI) ||
						invAccClass.equals(HALKA_ARZ))) {
					sResultErrorCode = ErrorConstants.Y099_errorCode;
				}
			}

			if (sResultErrorCode.equals(sHatasiz)) {
				MkkLogger.log(MkkLevel.INFO, "Yatirimci kontrolu yapiliyor...");
				SP spInvSettMsg = TradeUtil.call_ACCESS_CONTROL_GET_USER_CODE_BY_MSG(msgIdOid);
				String userCode = spInvSettMsg.getAsString("USER_CODE");
				sResultErrorCode = AS110.controlInvestor(csdInstCode, accNo, sDebitOrCredit, sSettlementDate, isinKod, micKod, amount, sHatasiz, userCode, msgType, msgIdOid, "MKK", "0", true, settType);
				MkkLogger.log(MkkLevel.INFO, "Yatirimci kontrolu yapildi.");
			}

			if (sResultErrorCode.equals(sHatasiz)) {
				lstCorrected.add(inv);
			}

		}

		return lstCorrected;
	}

}