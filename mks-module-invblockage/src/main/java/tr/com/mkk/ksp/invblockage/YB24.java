/*
 * Created on 12.May.2004
 *
 */
package tr.com.mkk.ksp.invblockage;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.invblockage.internal.YBConstants;
import tr.com.mkk.ksp.invblockage.internal.YBUtil;
import tr.com.mkk.ksp.invblokage.orm.AutoBlockage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osenkal
 * @author abaser
 */
@Component(name = MksComponent.InvBlockage)
public class YB24 {

	/**
	 * <b>Servis adi: </b>YB_CRE_OR_CNCL_AUTO_BLK_INS <br>
	 * <b>Amac: </b>YB24 OTOMATİK BLOKAJ TALİMAT GERÇEKLEŞTİRME <br>
	 * <b>Spect: </b>YB24 OTOMATİK BLOKAJ TALİMAT GERÇEKLEŞTİRME <br>
	 * Batch'den de çağırılır.
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YB_CRE_OR_CNCL_AUTO_BLK_INS)
	public static SP createOrCancelAutoBlkIns(SP spIn) throws KSPException {
		Session session = null;
		SP tmpSP = new SP();

		try {

			String messageOid = spIn.existsKey("MESSAGE_OID") ? spIn.get("MESSAGE_OID").toString() : "";
			String blockageType = spIn.existsKey("BLOCKAGE_TYPE") ? spIn.get("BLOCKAGE_TYPE").toString() : "";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select autoBlk from AutoBlockage as autoBlk where autoBlk.msgOid =:msgOid ");

			query.setParameter("msgOid", messageOid);

			List iter = query.list();
			for (int s = 0; s < iter.size(); s++) {
				AutoBlockage autoBlockage = (AutoBlockage) iter.get(s);
				tmpSP.setServiceName(MksServiceEnum.YB_CRE_ONE_AUTO_BLK_INS);
				tmpSP.put("AUTO_BLOCKAGE_OID", autoBlockage.getObjid());
				tmpSP.put("BLOCKAGE_TYPE", blockageType);

				tmpSP = ServiceExecuter.execute(tmpSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return tmpSP;
	}

	/**
	 * <b>Servis adi: </b>YB_CRE_ONE_AUTO_BLK_INS <br>
	 * <b>Amac: </b>Otomatik Blokaj koyma/çözme işlemlerini tek kayıt için
	 * yapar. <br>
	 * <b>Spect: </b>-
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YB_CRE_ONE_AUTO_BLK_INS, validatorMethod = "createOneAutoBlkIns_validate")
	public SP createOneAutoBlkIns(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();
		boolean hataVar = false;
		try {
			session = HibernateUtil.getSession();

			String subAccOid = "", detClassCode = "";
			String autoBlockageOid = spIn.getAsString("AUTO_BLOCKAGE_OID");

			AutoBlockage autoBlockage = session.get(AutoBlockage.class, autoBlockageOid);

			String blockageType = spIn.existsKey("BLOCKAGE_TYPE") ? spIn.getAsString("BLOCKAGE_TYPE") : autoBlockage.getBlockageType();
			String blockageClass = autoBlockage.getBlockageClass().toString();

			String messageOid = autoBlockage.getMsgOid().toString();
			String orderIndex = "1";

			String invRegNo = YBUtil.getInvestorByOid(autoBlockage.getInvOid());

			if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE) || blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))
				subAccOid = YBUtil.getSubAccFromCode(KSPConstants.SERBEST);
			else
				subAccOid = YBUtil.getSubAccFromCode(KSPConstants.YATIRIMCI_BLOKAJ);

			String msgType = KSPConstants.BATCH_MSG_TYPE;
			String msgFunction = YBConstants.purposeYBBatch;
			String userType = YBUtil.getDefinedUser(KSPConstants.MKK_BATCH_USER);

			if (blockageClass.equals("1")) {
				/**
				 * Yatırımcının hesalarının bakiyeleri bulunur ve bakiyenin
				 * kıymet türü girilen kıymet türüne eşitse
				 * YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */

				String accOid = "", mbrOid = "", isinMicOid = "";
				String secClassCode = "";
				SP secClassCodeSP = new SP();
				detClassCode = autoBlockage.getDetClassCode();
				detClassCode = detClassCode == null ? "" : detClassCode;

				SP spAccsInMbr = YBUtil.getAccByInvInvOid(autoBlockage.getInvOid());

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
								&& (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
										|| blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))) {
							throw new KSPException(ErrorConstants.YB12_errorCode,
									"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
						}
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
						hataVar = true;
						continue;
					}

					SP spBalance = YBUtil.getBalanceBySecType(accOid, subAccOid, detClassCode);

					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						if (spBalance.get("BALANCE", n, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
							isinMicOid = spBalance.getAsString("BALANCE", n, "ISIN_MIC_OID");

							YBUtil.getIsinMicFromOid(isinMicOid);

							secClassCodeSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
							secClassCode = secClassCodeSP.getAsString("SEC_CLASS_CODE");
							boolean kiymetHataYok = true;
							if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
									|| blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE)) {

								SP isinSP = YBUtil.getIsin("", isinMicOid);
								String secType = isinSP.getAsString("DET_CLASS_CODE");

								String secTypes = CacheUtil.getGeneralParamByKeyCode("YB10_SEC_TYPES", "").getKeyValue();
								String secTypeCodes[] = secTypes.trim().split(",");
								if (ArrayUtils.contains(secTypeCodes, secType)) {
									kiymetHataYok = false;
								}

								if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
									if (secType.equals("F19")) {
										kiymetHataYok = false;
									}

								}
							}
							if (kiymetHataYok) {
								YBUtil.createOrCancelInvBlockage(isinMicOid,
										mbrOid,
										accOid,
										spBalance.getAsString("BALANCE", n, "ADD_DEF_CODE_OID"),
										spBalance.getAsString("BALANCE", n, "BALANCE"),
										messageOid,
										orderIndex,
										blockageType, userType, msgType, msgFunction, secClassCode);
							}
						}
					}
				}
			}
			else if (blockageClass.equals("2")) {
				/**
				 * Yatırımcının hesaplarının girilen kıymetten bakiyesi varsa
				 * YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */

				String accOid = "", mbrOid = "", isinMicOid = "", addDefOid = "";
				String secClassCode = "";
				SP secClassCodeSP = new SP();

				SP spAccsInMbr = YBUtil.getAccByInvInvOid(autoBlockage.getInvOid());

				isinMicOid = autoBlockage.getIsinMicOid();

				secClassCodeSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
				secClassCode = secClassCodeSP.getAsString("SEC_CLASS_CODE");

				addDefOid = autoBlockage.getAddDefCodeOid();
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
								&& (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
										|| blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))) {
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
							YBUtil.createOrCancelInvBlockage(isinMicOid,
									mbrOid,
									accOid,
									addDefOid,
									spBalance.getAsString("BALANCE", n, "BALANCE"),
									messageOid,
									orderIndex,
									blockageType, userType, msgType, msgFunction, secClassCode);
						}
					}
				}
			}
			else if (blockageClass.equals("3")) {
				/**
				 * Yatırımcının girilen üyedeki hesaplarının bakiyelerinin
				 * kıymet türü girilen kıymet türüne eşitse
				 * YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */
				String accOid = "", mbrOid = "", isinMicOid = "";
				String secClassCode = "";
				detClassCode = autoBlockage.getDetClassCode();
				detClassCode = detClassCode == null ? "" : detClassCode;
				SP secClassCodeSP = new SP();
				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, "", autoBlockage.getMbrOid());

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
								&& (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
										|| blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))) {
							throw new KSPException(ErrorConstants.YB12_errorCode,
									"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
						}
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.WARN, null, e1);
						hataVar = true;
						continue;
					}

					SP spBalance = YBUtil.getBalanceBySecType(accOid, subAccOid, detClassCode);

					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						if (spBalance.get("BALANCE", n, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) == 1) {
							isinMicOid = spBalance.getAsString("BALANCE", n, "ISIN_MIC_OID");
							secClassCodeSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
							secClassCode = secClassCodeSP.getAsString("SEC_CLASS_CODE");

							boolean kiymetHataYok = true;
							if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
									|| blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE)) {
								SP isinSP = YBUtil.getIsin("", isinMicOid);
								String isinDetCode = isinSP.getAsString("DET_CLASS_CODE");

								String secTypes = CacheUtil.getGeneralParamByKeyCode("YB10_SEC_TYPES", "").getKeyValue();
								String secTypeCodes[] = secTypes.trim().split(",");
								if (ArrayUtils.contains(secTypeCodes, isinDetCode)) {
									kiymetHataYok = false;
								}

								if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
									if (isinDetCode.equals("F19")) {
										kiymetHataYok = false;
									}

								}
							}
							if (kiymetHataYok) {
								YBUtil.createOrCancelInvBlockage(isinMicOid,
										mbrOid,
										accOid,
										spBalance.getAsString("BALANCE", n, "ADD_DEF_CODE_OID"),
										spBalance.getAsString("BALANCE", n, "BALANCE"),
										messageOid,
										orderIndex,
										blockageType, userType, msgType, msgFunction, secClassCode);
							}

						}
					}
				}
			}
			else if (blockageClass.equals("4")) {
				/**
				 * Yatırımcının girilen üyedeki hesaplarının bakiyelerinin
				 * kıymet türü girilen kıymet türüne eşitse
				 * YBUtil.createOrCancelInvBlockage() metodu çağrılır.
				 */

				String accOid = "", mbrOid = "", isinMicOid = "", addDefOid = "";
				String secClassCode = "";
				SP secClassCodeSP = new SP();

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, "", autoBlockage.getMbrOid());

				isinMicOid = autoBlockage.getIsinMicOid();
				secClassCodeSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
				secClassCode = secClassCodeSP.getAsString("SEC_CLASS_CODE");
				addDefOid = autoBlockage.getAddDefCodeOid();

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
								&& (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
										|| blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))) {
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
							YBUtil.createOrCancelInvBlockage(isinMicOid,
									mbrOid,
									accOid,
									addDefOid,
									spBalance.getAsString("BALANCE", n, "BALANCE"),
									messageOid,
									orderIndex,
									blockageType, userType, msgType, msgFunction, secClassCode);
						}
					}
				}
			}
			else if (blockageClass.equals("5")) {
				BigDecimal amount = autoBlockage.getAmount();

				try {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					temp.put("OID", autoBlockage.getAccOid());
					temp = ServiceExecuter.execute(temp);
					if (temp.getAsString("ACC_CLASS").equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)
							&& temp.getAsString("BLOCKAGE_FLAG").equals(KSPConstants.HAYIR)
							&& (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
									|| blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))) {
						throw new KSPException(ErrorConstants.YB12_errorCode,
								"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
					}
				}
				catch (KSPException e1) {
					MkkLogger.log(MkkLevel.WARN, null, e1);
					hataVar = true;
				}

				if (!hataVar) {
					/**
					 * Yatırımcını girilen üyedeki hesabının bakiyesi girilen
					 * tutardan büyükse tutar kadar değilse bakiye kadar blokaja
					 * alınır yada iptal edilir.
					 */
					SP spBalance = YBUtil.getBalance(autoBlockage.getAccOid(), subAccOid, autoBlockage.getIsinMicOid(),
							autoBlockage.getAddDefCodeOid());
					String isinMicOid = autoBlockage.getIsinMicOid();
					SP secClassCodeSP = YBUtil.getSecClassByIsinMicOid(isinMicOid);
					String secClassCode = secClassCodeSP.getAsString("SEC_CLASS_CODE");

					for (int n = 0; n < spBalance.getSize("BALANCE"); n++) {
						BigDecimal balance = spBalance.get("BALANCE", n, "BALANCE").toBigDecimal();
						if (balance.compareTo(new BigDecimal(0)) == 1) {
							if (amount.compareTo(balance) == 1 || amount.compareTo(YBUtil.INFINITY_AMOUNT) == 0)
								amount = balance;

							YBUtil.createOrCancelInvBlockage(autoBlockage.getIsinMicOid(),
									autoBlockage.getMbrOid(),
									autoBlockage.getAccOid(),
									autoBlockage.getAddDefCodeOid(),
									amount.toString(),
									messageOid,
									orderIndex,
									blockageType, userType, msgType, msgFunction, secClassCode);
						}
					}
				}
			}

			if (hataVar)
				spout.put("ERROR", "TRUE");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	public static void createOneAutoBlkIns_validate(SP spin) throws KSPException {
	}
}