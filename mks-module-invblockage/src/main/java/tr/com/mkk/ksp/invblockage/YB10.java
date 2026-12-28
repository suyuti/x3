package tr.com.mkk.ksp.invblockage;

import java.math.BigDecimal;

import org.apache.commons.lang3.ArrayUtils;

import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.invblockage.internal.YBConstants;
import tr.com.mkk.ksp.invblockage.internal.YBUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osenkal
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.InvBlockage)
public class YB10 {
	private static int _hataYok = 1;
	private static int _hataVar = 0;
	private static int _YB01 = 2;

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_validate(SP spin) throws KSPException {
	}

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_validate_security(SP spin) throws KSPException {

	}

	public static void call_YB_OTO_BLOCKAGE_INSTRUCTION(SP spIn) throws KSPException {
		SP serviceSp = new SP();

		serviceSp.putAll(spIn);

		if (spIn.getAsString("BLOCKAGE_TYPE").equals(YBConstants.INVESTOR_BLOCKAGE_CREATE))
			serviceSp.put("BLOCKAGE_TYPE", YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE);
		else
			serviceSp.put("BLOCKAGE_TYPE", YBConstants.INVESTOR_BLOCKAGE_AUTO_CANCEL);

		serviceSp.put("BLK_START_DATE", new MKKDateTime(true).toDateString());
		serviceSp.put("BLK_END_DATE", new MKKDateTime(true).toDateString());

		serviceSp.setServiceName(MksServiceEnum.YB_OTO_BLOCKAGE_INSTRUCTION);
		ServiceExecuter.execute(serviceSp);
	}

	/**
	 * Kıymet türü ve saat kontrollerini yapan local servis
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP validateSecurityAndTimeParameters(String isin, String isinMicOid, String blockageType, String blockageClass, boolean isEyat)
			throws KSPException {
		int hataVarmi = _hataYok;
		SP resultSP = new SP();
		SP secClassSP;
		SP isinSP;
		String secClassCode = "";
		String secType = "";
		SP invBlockParam = YBUtil.getInvBlockParamTime(new SP());
		boolean blockageTypeIsCreate = blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE);
		String startTimeParam;
		String	endTimeParam;
		if(blockageTypeIsCreate) {
			startTimeParam = YBConstants.INV_BLK_CREATE_START_TIME_PARAM;
			endTimeParam = YBConstants.INV_BLK_CREATE_END_TIME_PARAM;
		}else {
			startTimeParam = YBConstants.INV_BLK_CANCEL_START_TIME_PARAM;
			endTimeParam = YBConstants.INV_BLK_CANCEL_END_TIME_PARAM;
		}
					
		MKKDateTime invBlkCreateStartTime = new MKKDateTime(invBlockParam.getAsString(startTimeParam));
		MKKDateTime invBlkCreateEndTime = new MKKDateTime(invBlockParam.getAsString(endTimeParam));
		MKKDateTime now = new MKKDateTime(false);
		MKKDateTime sysDate = new MKKDateTime(true);
		MKKDateTime sysDate2 = new MKKDateTime(true);
		String today = MKKDateTimeUtil.formatAsMKKDateTime();
		if (!isin.equals("")) {
			secClassSP = YBUtil.getSecClassByIsin(isin);
			secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");
			isinSP = YBUtil.getIsin(isin, "");
			secType = isinSP.getAsString("DET_CLASS_CODE");

		}
		else if (!isinMicOid.equals("")) {
			secClassSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
			secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");
			isinSP = YBUtil.getIsin("", isinMicOid);
			secType = isinSP.getAsString("DET_CLASS_CODE");
		}

		/**
		 * Eğer blokaj koyma start_time > end_time şuanki zaman < end_time ise bir gün önceki start_time ile bugünkü end_time değilse bugünkü start_time ile yarınki end_time karşılaştırılır.
		 * 
		 */
		if (MKKDateTimeUtil.isAfterTime(invBlkCreateStartTime, invBlkCreateEndTime)) {
			if (MKKDateTimeUtil.isBeforeTime(now, invBlkCreateEndTime)) {
				sysDate = MKKDateTimeUtil.addDays(sysDate, -1);
			}
			else {
				sysDate2 = MKKDateTimeUtil.addDays(sysDate2, 1);
			}
		}

		String dateTime1 = sysDate.toString() + invBlkCreateStartTime.toString();
		String dateTime2 = sysDate2.toString() + invBlkCreateEndTime.toString();

		// Kayıt varsa ve Güncel Saat>= Genel parametrelerde bulunan Blokaj
		// Koyma Başlangıç saati veya Güncel Saat <= Genel parametrelerde
		// bulunan Blokaj Koyma Bitiş saati değil ise YB01 hatası dönülür.
		if (SettlementCalendarUtil.isExchangeDateDefined(new MKKDateTime(true).toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI)) {
			if (!(dateTime1.compareTo(today) <= 0) || !(dateTime2.compareTo(today) >= 0)) {
				if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CANCEL)) {// iptalde
																				// hata
																				// atilacak.
					throw new KSPException(ErrorConstants.YB17_errorCode, "",
							new String[] { invBlkCreateStartTime.toTimeString(":"), invBlkCreateEndTime.toTimeString(":") });
				}

				hataVarmi = _YB01;
			}
		}

		// Kıymet Sınıfı Fon ise ve kıymet tipi LİKİT FON ise blokaj konulmaz.
		if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
			String secTypes = CacheUtil.getGeneralParamByKeyCode("YB10_SEC_TYPES", "").getKeyValue();
			String secTypeCodes[] = secTypes.trim().split(",");
			if (ArrayUtils.contains(secTypeCodes, secType)) {
				hataVarmi = _hataVar;
				throw new KSPException(ErrorConstants.YB16_errorCode, "Likit fon hatası");
			}

			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
				if (secType.equals("F19")) {
					hataVarmi = _hataVar;
					if (!(blockageClass.equals("1") || blockageClass.equals("3")))
						throw new KSPException(ErrorConstants.YB16_errorCode, "Likit fon hatası");
				}
			}
		}
		
		if(isEyat && blockageTypeIsCreate && hataVarmi != _YB01) {
			
			now = new MKKDateTime(false);
			sysDate = new MKKDateTime(true);
			sysDate2 = new MKKDateTime(true);
			
			MKKDateTime invBlkCreateStartTimeEyat = new MKKDateTime(invBlockParam.getAsString(YBConstants.INV_EYAT_AUTO_BLK_CREATE_START_PARAM));
			MKKDateTime invBlkCreateEndTimeEyat = new MKKDateTime(invBlockParam.getAsString(YBConstants.INV_EYAT_AUTO_BLK_CREATE_END_PARAM));
					     
			
			if (MKKDateTimeUtil.isAfterTime(invBlkCreateStartTimeEyat, invBlkCreateEndTimeEyat)) {
				if (MKKDateTimeUtil.isBeforeTime(now, invBlkCreateEndTimeEyat)) {
					sysDate = MKKDateTimeUtil.addDays(sysDate, -1);
				}
				else {
					sysDate2 = MKKDateTimeUtil.addDays(sysDate2, 1);
				}
			}
			dateTime1 = sysDate.toString() + invBlkCreateStartTimeEyat.toString();
			dateTime2 = sysDate2.toString() + invBlkCreateEndTimeEyat.toString();
			
			if (SettlementCalendarUtil.isExchangeDateDefined(new MKKDateTime(true).toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI)) {				
				if (!(dateTime1.compareTo(today) <= 0) || !(dateTime2.compareTo(today) >= 0)) {
					hataVarmi = _YB01;
					resultSP.put("ERROR_FROM_EYAT", isEyat);
				}
			}					
		}
		
		resultSP.put("ERROR", hataVarmi);
		
		return resultSP;
	}

	/**
	 * <b>Servis adi: </b>YB_SIM_INV_BLOCKAGE <br>
	 * <b>Amac: </b>YB10 ANLIK YATIRIMCI BLOKAJI KOYMA-ÇÖZME.IVR ve WEB tarafından çağrılır. <br>
	 * <b>Spec: </b>YB10 ANLIK YATIRIMCI BLOKAJI KOYMA-ÇÖZME <br>
	 * <b>Input: </b> SP(INV_REG_NO,BLOCKAGE_CLASS,SENDER_MEMBER_OID,MESSAGE_OID,PURPOSE, SECURITY_TYPE) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.YB_SIM_INV_BLOCKAGE, validatorMethod = "processOrder_validate")
	public SP processOrder(SP spIn) throws KSPException {
		boolean hasBalance = false;
		boolean hataVar = false;
		boolean autoBlokage = false;
		boolean kayitVar = false;
		SP spOut = new SP();
		SP spBalanceOut = new SP();
		int balanceIndex=0;
		try {
			SP timeResultSP = new SP();
			String messageOid = spIn.getAsString("MESSAGE_OID");
			boolean isEyat = Integer.parseInt(spIn.getAsString("MSG_CHANNEL")) == BaseConstants.CHANNEL_EYATIRIMCI;
			String orderIndex = spIn.getAsString("ORDER_INDEX");
			String senderMemberOid = spIn.getAsString("SENDER_MEMBER_OID");						

			String blockageClass = "";
			String blockageType = spIn.getAsString("BLOCKAGE_TYPE");
			String invRegNo = spIn.getAsString("INV_REG_NO");
			String accOid = "", mbrOid = "", isinMicOid = "", subAccOid = "", detClassCode = "", mbrId = "", addDefOid = "", secClassCode = "";
			SP secClassSP = new SP();
			boolean isFon = blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE) ? true : false;

			if (YBUtil.getInvestorByRegNo(invRegNo, KSPConstants.HEPSI) == null)
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı Sicil No Tanımlı Olmalıdır.");

			if (spIn.existsKey("BLOCKAGE_CLASS"))
				blockageClass = spIn.getAsString("BLOCKAGE_CLASS");
			else
				throw new KSPException(ErrorConstants.YB03_errorCode, "Blokaj Tür Kodu tanımlı olmalıdır.");

			// Kıymet ve blokaj zamanına ilişkin kontroller yapılır.
			if (!(blockageClass.equals("1") || blockageClass.equals("3"))) {
				secClassSP = YBUtil.getSecClassByIsin(spIn.getAsString("ISIN"));
				if (!(secClassSP.existsKey("SEC_CLASS_CODE")))
					throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { spIn.getAsString("ISIN") });
				secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");
				timeResultSP=validateSecurityAndTimeParameters(spIn.getAsString("ISIN"), "", blockageType, blockageClass, isEyat);
				int validationResult = timeResultSP.get("ERROR").toInteger();
				if (validationResult == _YB01) {
					autoBlokage = true;
					if(isEyat)
						spIn.put("AUTO_BLOKAGE_FROM_EYAT", true);
				}
			}

			spIn.put("REG_NO", spIn.getAsString("INV_REG_NO"));

			if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE))
				subAccOid = YBUtil.getSubAccFromCode(KSPConstants.SERBEST);
			else
				subAccOid = YBUtil.getSubAccFromCode(KSPConstants.YATIRIMCI_BLOKAJ);

			String msgType = spIn.getAsString("TYPE");
			String msgFunction = spIn.getAsString("PURPOSE");

			String userType = YBUtil.getDefinedUser(spIn.getAsString("SENDER"));

			if (blockageClass.equals("1")) {
				/**
				 * Yatırımcının hesaplarının bakiyeleri bulunur ve bakiyenin kıymet türü girilen kıymet türüne eşitse YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */
				detClassCode = spIn.getAsString("SECURITY_TYPE");

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, "", "");

				for (int i = 0; i < spAccsInMbr.getSize("LIST"); i++) {
					accOid = spAccsInMbr.get("LIST", i, "ACC_OID").toString();
					mbrOid = spAccsInMbr.get("LIST", i, "MBR_OID").toString();

					try {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						temp.put("OID", accOid);
						temp = ServiceExecuter.execute(temp);
						if (temp.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)
								&& temp.getAsString("BLOCKAGE_FLAG").equals(KSPConstants.HAYIR)
								&& blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
							throw new KSPException(ErrorConstants.YB12_errorCode,
									"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
						}
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
						hataVar = true;
						continue;
					}

					SP spBalance = YBUtil.getBalance(accOid, subAccOid, null, null);

					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						if (spBalance.get("BALANCE", n, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
							isinMicOid = spBalance.getAsString("BALANCE", n, "ISIN_MIC_OID");
							secClassSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
							secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");

							SP spIsinMic = YBUtil.getIsinMicFromOid(isinMicOid);
							String secType = spIsinMic.existsKey("DET_CLASS_CODE") ? spIsinMic.getAsString("DET_CLASS_CODE") : "";

							if (!(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) && secType.equals("F19")))
								isFon = false;

							if (!secType.equals("") && secType.startsWith("F")) {
								secType = "F";
							}

							spIn.put("ISIN", spIsinMic.getAsString("ISIN"));
							spIn.put("MIC", spIsinMic.getAsString("MIC"));
							spIn.put("DET_CLASS_CODE", detClassCode);
							spIn.put("ADD_DEF_CODE", YBUtil.getAddDefCode(spBalance.getAsString("BALANCE", n, "ADD_DEF_CODE_OID")));

							if (secType.equals(detClassCode) || detClassCode.equals("")) {
								hasBalance = true;								
								try {
									timeResultSP=validateSecurityAndTimeParameters("", isinMicOid, blockageType, blockageClass,isEyat);
									int validationResult = timeResultSP.get("ERROR").toInteger();									
									if (validationResult == _hataYok) {
										YBUtil.createOrCancelInvBlockage(isinMicOid,
												mbrOid,
												accOid,
												spBalance.getAsString("BALANCE", n, "ADD_DEF_CODE_OID"),
												spBalance.getAsString("BALANCE", n, "BALANCE"),
												messageOid,
												orderIndex,
												blockageType, userType, msgType, msgFunction, secClassCode);
												balanceIndex = YBUtil.spBalanceCollector(spBalanceOut, spBalance, n, balanceIndex);
									}
									else if (validationResult == _YB01 && !kayitVar) {
										spOut.put("AUTO_BLOCKAGE", true);
										if(isEyat)
											spIn.put("AUTO_BLOKAGE_FROM_EYAT", true);
										call_YB_OTO_BLOCKAGE_INSTRUCTION(spIn);
										kayitVar = true;
									}
								}
								catch (KSPException ke) {
									if (ErrorConstants.YB16_errorCode.equals(ke.getCode())) {
										MkkLogger.log(MkkLevel.WARN, "YB16 Error not throwing just log and continue", ke);
										continue;
									}
								}
							}
						}
					}
				}
				if (!hasBalance)
					throw new KSPException(ErrorConstants.YB04_errorCode, "Yatırımcının Hiçbir Hesabında Bakiye Yok.");
				if (isFon)
					throw new KSPException(ErrorConstants.YB16_errorCode, "");

			}
			else if (blockageClass.equals("2")) {
				/**
				 * Yatırımcının hesaplarının girilen kıymetten bakiyesi varsa YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */

				isinMicOid = YBUtil.validateIsinMic(spIn.getAsString("MIC"), spIn.getAsString("ISIN"), userType, msgType, msgFunction);

				addDefOid = YBUtil.validateAddDefCode(userType, msgType, msgFunction, spIn.getAsString("ADD_DEF_CODE"), KSPConstants.SENDER,
						senderMemberOid);

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, "", "");

				for (int i = 0; i < spAccsInMbr.getSize("LIST"); i++) {
					accOid = spAccsInMbr.get("LIST", i, "ACC_OID").toString();
					mbrOid = spAccsInMbr.get("LIST", i, "MBR_OID").toString();

					try {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						temp.put("OID", accOid);
						temp = ServiceExecuter.execute(temp);
						if (temp.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)
								&& temp.getAsString("BLOCKAGE_FLAG").equals(KSPConstants.HAYIR)
								&& blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
							throw new KSPException(ErrorConstants.YB12_errorCode,
									"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
						}
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
						hataVar = true;
						continue;
					}

					SP spBalance = YBUtil.getBalance(accOid, subAccOid, isinMicOid, addDefOid);

					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						if (spBalance.get("BALANCE", n, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
							hasBalance = true;
							if (autoBlokage && !kayitVar) {
								spOut.put("AUTO_BLOCKAGE", true);
								call_YB_OTO_BLOCKAGE_INSTRUCTION(spIn);
								kayitVar = true;
							}
							else {
								YBUtil.createOrCancelInvBlockage(isinMicOid, mbrOid, accOid, addDefOid,
										spBalance.get("BALANCE", n, "BALANCE").toString(), messageOid, orderIndex, blockageType,
										userType, msgType, msgFunction, secClassCode);
								balanceIndex = YBUtil.spBalanceCollector(spBalanceOut, spBalance, n, balanceIndex);
							}
						}
					}
				}
				if (!hasBalance)
					throw new KSPException(ErrorConstants.YB04_errorCode, "Yatırımcının Hiçbir Hesabında Bakiye Yok.");
			}
			else if (blockageClass.equals("3")) {
				/**
				 * Yatırımcının girilen üyedeki hesaplarının bakiyelerinin kıymer türü girilen kıymet türüne eşitse YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */
				detClassCode = spIn.getAsString("SECURITY_TYPE");
				mbrId = spIn.getAsString("MBR_ID");

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, mbrId, "");

				if (spAccsInMbr.getSize("LIST") <= 0)
					throw new KSPException(ErrorConstants.YB05_errorCode, "Yatırımcının Seçilen Üyede Hesabı Olmalıdır");

				for (int i = 0; i < spAccsInMbr.getSize("LIST"); i++) {
					accOid = spAccsInMbr.get("LIST", i, "ACC_OID").toString();
					mbrOid = spAccsInMbr.get("LIST", i, "MBR_OID").toString();

					try {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						temp.put("OID", accOid);
						temp = ServiceExecuter.execute(temp);
						if (temp.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)
								&& temp.getAsString("BLOCKAGE_FLAG").equals(KSPConstants.HAYIR)
								&& blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
							throw new KSPException(ErrorConstants.YB12_errorCode,
									"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
						}
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
						hataVar = true;
						continue;
					}

					SP spBalance = YBUtil.getBalance(accOid, subAccOid, null, null);
					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						if (spBalance.get("BALANCE", n, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
							isinMicOid = spBalance.getAsString("BALANCE", n, "ISIN_MIC_OID");
							secClassSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
							secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");

							SP spIsinMic = YBUtil.getIsinMicFromOid(isinMicOid);
							String secType = spIsinMic.existsKey("DET_CLASS_CODE") ? spIsinMic.getAsString("DET_CLASS_CODE") : "";

							if (!(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) && secType.equals("F19")))
								isFon = false;

							if (!secType.equals("") && secType.startsWith("F")) {
								secType = "F";
							}
							if (secType.equals(detClassCode) || detClassCode.equals("")) {
								hasBalance = true;
								timeResultSP=validateSecurityAndTimeParameters("", isinMicOid, blockageType, blockageClass,isEyat);
								int validationResult = timeResultSP.get("ERROR").toInteger();
								spIn.put("ISIN", spIsinMic.getAsString("ISIN"));
								spIn.put("MIC", spIsinMic.getAsString("MIC"));
								spIn.put("DET_CLASS_CODE", detClassCode);
								spIn.put("ADD_DEF_CODE", YBUtil.getAddDefCode(spBalance.getAsString("BALANCE", n, "ADD_DEF_CODE_OID")));

								if (validationResult == _hataYok) {
									YBUtil.createOrCancelInvBlockage(isinMicOid,
											mbrOid,
											accOid,
											spBalance.getAsString("BALANCE", n, "ADD_DEF_CODE_OID"),
											spBalance.getAsString("BALANCE", n, "BALANCE"),
											messageOid,
											orderIndex,
											blockageType, userType, msgType, msgFunction, secClassCode);
									balanceIndex = YBUtil.spBalanceCollector(spBalanceOut, spBalance, n, balanceIndex);
								}
								else if (validationResult == _YB01 && !kayitVar) {
									spOut.put("AUTO_BLOCKAGE", true);
									if(isEyat)
										spIn.put("AUTO_BLOKAGE_FROM_EYAT", true);
									call_YB_OTO_BLOCKAGE_INSTRUCTION(spIn);
									kayitVar = true;
								}
							}
						}
					}
				}
				if (!hasBalance)
					throw new KSPException(ErrorConstants.YB04_errorCode, "Yatırımcının Hiçbir Hesabında Bakiye Yok.");
				if (isFon && detClassCode.equals("F"))
					throw new KSPException(ErrorConstants.YB16_errorCode, "");

			}
			else if (blockageClass.equals("4")) {
				mbrId = spIn.getAsString("MBR_ID");
				/**
				 * Yatırımcının girilen üyedeki hesaplarının bakiyelerinin kıymet türü girilen kıymet türüne eşitse YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */
				isinMicOid = YBUtil.validateIsinMic(spIn.getAsString("MIC"), spIn.getAsString("ISIN"), userType, msgType, msgFunction);

				addDefOid = YBUtil.validateAddDefCode(userType, msgType, msgFunction, spIn.getAsString("ADD_DEF_CODE"), KSPConstants.SENDER,
						senderMemberOid);

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, mbrId, "");

				if (spAccsInMbr.getSize("LIST") <= 0)
					throw new KSPException(ErrorConstants.YB05_errorCode, "Yatırımcının Seçilen Üyede Hesabı Olmalıdır");

				for (int i = 0; i < spAccsInMbr.getSize("LIST"); i++) {
					accOid = spAccsInMbr.get("LIST", i, "ACC_OID").toString();
					mbrOid = spAccsInMbr.get("LIST", i, "MBR_OID").toString();

					try {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						temp.put("OID", accOid);
						temp = ServiceExecuter.execute(temp);
						if (temp.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)
								&& temp.getAsString("BLOCKAGE_FLAG").equals(KSPConstants.HAYIR)
								&& blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
							throw new KSPException(ErrorConstants.YB12_errorCode,
									"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
						}
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
						hataVar = true;
						continue;
					}

					SP spBalance = YBUtil.getBalance(accOid, subAccOid, isinMicOid, addDefOid);

					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						if (spBalance.get("BALANCE", n, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
							hasBalance = true;
							if (autoBlokage && !kayitVar) {
								spOut.put("AUTO_BLOCKAGE", true);
								call_YB_OTO_BLOCKAGE_INSTRUCTION(spIn);
								kayitVar = true;
							}
							else {
								YBUtil.createOrCancelInvBlockage(isinMicOid, mbrOid, accOid, addDefOid,
										spBalance.get("BALANCE", n, "BALANCE").toString(), messageOid, orderIndex, blockageType, userType, msgType,
										msgFunction, secClassCode);
								balanceIndex = YBUtil.spBalanceCollector(spBalanceOut, spBalance, n, balanceIndex);
							}
						}
					}
				}
				if (!hasBalance)
					throw new KSPException(ErrorConstants.YB04_errorCode, "Yatırımcının Hiçbir Hesabında Bakiye Yok.");
			}
			else if (blockageClass.equals("5")) {
				/**
				 * Yatırımcını girilen üyedeki hesabının bakiyesi girilen tutardan büyükse tutar kadar değilse bakiye kadar blokaja alınır yada iptal edilir.
				 */
				String amount = spIn.getAsString("AMOUNT");
				String accNo = spIn.getAsString("ACC_NO");

				mbrId = spIn.getAsString("MBR_ID");

				SP spAccsInMbr = YBUtil.validateAccount(mbrId, accNo, userType, msgType, msgFunction, KSPConstants.SENDER);

				// Yatirimci, uye, hesap iliskisi var mi?
				if (!YBUtil.validateAccountByRegNo(mbrId, accNo, invRegNo)) {
					throw new KSPException(ErrorConstants.YB05_errorCode, "Yatırımcı sicil numarası,"
							+ " üye kodu ve hesap numarası arasında bağlantı"
							+ " bulunamadı.");
				}

				isinMicOid = YBUtil.validateIsinMic(spIn.getAsString("MIC"), spIn.getAsString("ISIN"), userType, msgType, msgFunction);
				addDefOid = YBUtil.validateAddDefCode(userType, msgType, msgFunction, spIn.getAsString("ADD_DEF_CODE"), KSPConstants.SENDER,
						senderMemberOid);
				accOid = spAccsInMbr.get("ACC_OID").toString();
				mbrOid = null;
				SP mbrOidSP = YBUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");

				try {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					temp.put("OID", accOid);
					temp = ServiceExecuter.execute(temp);
					if (temp.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)
							&& temp.getAsString("BLOCKAGE_FLAG").equals(KSPConstants.HAYIR)
							&& blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
						throw new KSPException(ErrorConstants.YB12_errorCode,
								"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
					}
				}
				catch (KSPException e1) {
					MkkLogger.log(MkkLevel.WARN, null, e1);
					hataVar = true;
				}

				if (!hataVar) {
					SP spBalance = YBUtil.getBalance(accOid, subAccOid, isinMicOid, addDefOid);

					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						BigDecimal balance = spBalance.get("BALANCE", n, "BALANCE").toBigDecimal();

						if (balance.compareTo(new BigDecimal(0)) == 1 && new BigDecimal(amount).compareTo(balance) <= 0) {
							hasBalance = true;							
							if (autoBlokage) {
								spOut.put("AUTO_BLOCKAGE", true);
								call_YB_OTO_BLOCKAGE_INSTRUCTION(spIn);
							}
							else {
								YBUtil.createOrCancelInvBlockage(isinMicOid, mbrOid, accOid, addDefOid, amount, messageOid, orderIndex,
										blockageType, userType, msgType, msgFunction, secClassCode);
								balanceIndex = YBUtil.spBalanceCollector(spBalanceOut, spBalance, n, balanceIndex);
							}
						}
					}
				}
			}
			if (hataVar)
				if (blockageClass.equals("5"))
					throw new KSPException(ErrorConstants.YB13_errorCode,
							"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
				else
					throw new KSPException(ErrorConstants.YB12_errorCode,
							"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");

			if (!hasBalance)
				throw new KSPException(ErrorConstants.YB04_errorCode, "Yatırımcının Hiçbir Hesabında Bakiye Yok.");
			
			
			spOut.putAll(spBalanceOut);	
			if(isEyat && blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE))
			{
				boolean errorFromEyat = timeResultSP.existsKey("ERROR_FROM_EYAT") && timeResultSP.get("ERROR_FROM_EYAT").toBoolean();
				//MKS2-7294 çıktı gösterimi eyatırımcı kanalı için böyle yapılmıştır.
				if(spOut.existsKey("AUTO_BLOCKAGE") && spOut.get("AUTO_BLOCKAGE").toBoolean()) {
					if(errorFromEyat) {
						spOut.put("INV_BLK_PUT_END_TIME", CacheUtil.getGeneralParamByKeyCode("EYAT_INV_AUTO_BLK_START_TIME", "235900").getKeyValue());
						spOut.put("INV_BLK_PUT_START_TIME", CacheUtil.getGeneralParamByKeyCode("EYAT_INV_AUTO_BLK_END_TIME", "060000").getKeyValue());
					}else {
						spOut.put("INV_BLK_PUT_END_TIME", CacheUtil.getGeneralParamByKeyCode("INV_BLK_PUT_START_TIME", "230000").getKeyValue());
						spOut.put("INV_BLK_PUT_START_TIME", CacheUtil.getGeneralParamByKeyCode("INV_BLK_PUT_END_TIME", "080000").getKeyValue());
	
					}
				}
			}

		}
		catch (KSPException e) {
			if (e.getCode().equals(ErrorConstants.YB12_errorCode)) {
				spIn.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.executeInNewTx(spIn);
			}

			ExceptionHandler.throwException(e);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

}