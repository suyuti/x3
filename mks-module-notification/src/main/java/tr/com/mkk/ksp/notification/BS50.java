package tr.com.mkk.ksp.notification;

import java.util.HashSet;
import java.util.List;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.GeneralParamUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.internal.BSConstants;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.notification.orm.Ecas2TransactionDateControl;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Notification)
public class BS50 {

	/**
	 * OR50 Anlık Bildirim Sistemi(ABS) geçerlilik kontrolünün yapıldığı metot. (Yeni) <br>
	 * 
	 * SERVICE_NAME: NOTIFICATION_CONTROL_OR50_FOR_ABS
	 * 
	 * <p>
	 * Servis aşağıdaki şekilde çağrılmaktadır;<br>
	 * <br>
	 * FROM_MBR_ID_OID: Gönderen üye<br>
	 * FROM_CSD_ACC_ID_OID: Gönderen hesap<br>
	 * TO_CSD_ACC_ID_OID: Alan hesap<br>
	 * ISIN_MIC_OID: Kıymet<br>
	 * MSG_TYPE: Mesaj tipi <br>
	 * USER_CODE: Kullanıcı kodu <br>
	 * <br>
	 * 
	 * <p>
	 * Yapılan kontroller sonucu hata aldığı zaman Y242 hatası atılmaktadır. Hata alınmadığı zaman normal işleyişine devam etmektedir.
	 * 
	 * @param spin
	 * @return null
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS)
	public SP controlForABS(SP spin) throws KSPException {
		try {
			String fromMbrIdOid = spin.getAsString("FROM_MBR_ID_OID"); // gönderen üye
			String fromCsdAccIdOid = spin.getAsString("FROM_CSD_ACC_ID_OID"); // gönderen hesap
			String toCsdAccIdOid = spin.existsKey("TO_CSD_ACC_ID_OID") ? spin.getAsString("TO_CSD_ACC_ID_OID") : ""; // alan hesap
			String toSubAccOid = spin.existsKey("TO_SUB_ACC_OID") ? spin.getAsString("TO_SUB_ACC_OID") : ""; // alan alt hesap
			String isinMicOid = spin.getAsString("ISIN_MIC_OID"); // kıymet
			String msgType = spin.getAsString("MSG_TYPE"); // mesaj tipi
			String userCode = spin.getAsString("USER_CODE"); // kullanıcı kodu

			String uniqueTrxId = UUID.randomUUID().toString();
			
			MkkLogger.log(MkkLevel.INFO, "controlForABS : uniqueTrxId [ " + uniqueTrxId + " ] >> ABS Kontroller basliyor..."
			        + " \n FROM_MBR_ID_OID: " + fromMbrIdOid
			        + " \n FROM_CSD_ACC_ID_OID: " + fromCsdAccIdOid
			        + " \n TO_CSD_ACC_ID_OID: " + toCsdAccIdOid
			        + " \n ISIN_MIC_OID: " + isinMicOid
			        + " \n MSG_TYPE: " + msgType
			        + " \n USER_CODE: " + userCode);

			String logPrefix = "controlForABS [ " + uniqueTrxId + " ] >> ";
			// ------------------------------------------------------------------------------------
			// ABS_SOFT kontrolü aktifse(Y) diğer kontroller yapılır. Aktif değilse bypass edilir
			// ------------------------------------------------------------------------------------
			if (isABSActive()) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "ABS_CONTROL_SOFT aktif.");

				// ------------------------------------------------------------------------------------------------------------------------------
				// Mesaj tipi kontrolü yapılır. Mesaj tipi ABS_MSG_TYPE parametresinde tanımlı olan mesaj tipleri arasında değilse bypass edilir
				// ------------------------------------------------------------------------------------------------------------------------------
				if (GeneralParamUtil.hasKeyCodeInGeneralParam(msgType, BSConstants.GENERAL_PARAM_ABS_MSG_TYPE)) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "MESAJ TIPI: " + msgType + " genel parametrede tanimli.");

					// --------------------------------------------------------------------------------
					// Kullanıcı kodu kontrolü yapılır. Kullanıcı MKK kullanıcısı ise bypass edilir.
					// --------------------------------------------------------------------------------
					if (!isMKKUser(userCode)) {
						MkkLogger.log(MkkLevel.INFO, logPrefix + "KULLANICI KODU: " + userCode + " MKK kullanicisi degil.");

						// -----------------------------------------------------------------------------------------------------------------------------------------------------------
						// Üye Statüsü ve üye tipi kontrolü yapılır. Üye statüsü aktif ve üye tipi ABS_MBR_TYPE parametresinde tanımlı olan üye tipleri arasında değilse bypass edilir
						// -----------------------------------------------------------------------------------------------------------------------------------------------------------
						if (checkMemberForABS(fromMbrIdOid)) {
							MkkLogger.log(MkkLevel.INFO, logPrefix + "Üye tipi genel parametrede tanimli.");

							// ----------------------------------------------------------------------------------------------------------------------------------------
							// Hesap sınıfı kontrolü yapılır. Hesap sınıfı ABS_ACCOUNT_CLASS parametresinde tanımlı olan hesap sınıfları arasında değilse bypass edilir
							// ----------------------------------------------------------------------------------------------------------------------------------------
							if (StringUtils.isEmpty(fromCsdAccIdOid)) {
								MkkLogger.log(MkkLevel.INFO, logPrefix + "From hesap [ " + fromCsdAccIdOid + " ] bos oldugundan ABS kontrolu atlanir.");
								return null;
							}

							if (isABSAccountClass(fromCsdAccIdOid)) {
								MkkLogger.log(MkkLevel.INFO, logPrefix + "Hesap Sınıfı genel parametrede tanimli.");

								// ----------------------------------------------------------------------------------------------------------------------------------------
								// Kıymet sınıfı kontrolü yapılır. Kıymet sınıfı ABS_ISIN_CLASS parametresinde tanımlı olan kıymet sınıfları arasında değilse bypass edilir
								// ----------------------------------------------------------------------------------------------------------------------------------------
								if (isABSIsinClass(isinMicOid)) {
									MkkLogger.log(MkkLevel.INFO, logPrefix + "Kıymet Sınıfı genel parametrede tanimli.");

									SP spFromInv = new SP();
									spFromInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
									spFromInv.put("ACC_OID", fromCsdAccIdOid);
									spFromInv = ServiceExecuter.execute(spFromInv);

									// -------- Sicil Log Başlangıç --------- //
									StringBuilder invLogBuff = new StringBuilder();
									invLogBuff.append("Gonderen hesaba bagli siciller: ");
									String inv;
									for (int i = 0; i < spFromInv.getSize("LIST"); i++) {
										inv = spFromInv.getAsString("LIST", i, "REG_NO");
										if (i != spFromInv.getSize("LIST") - 1)
											invLogBuff.append(inv + " / ");
										else
											invLogBuff.append(inv);
									}
									MkkLogger.log(MkkLevel.INFO, logPrefix + invLogBuff.toString());
									// -------- Sicil Log Bitiş --------- //

									String fromInvOid;
									String fromRegNo;
									String natType; // uyruk
									String idType; // kimlik tipi
									boolean allInvsMuaf = true;
									for (int i = 0; i < spFromInv.getSize("LIST"); i++) {
										fromInvOid = spFromInv.getAsString("LIST", i, "INV_OID");
										fromRegNo = spFromInv.getAsString("LIST", i, "REG_NO");
										natType = spFromInv.getAsString("LIST", i, "FOREIGN_FLAG");
										idType = spFromInv.getAsString("LIST", i, "GERCEK_TUZEL");

										/**
										 * Gönderen siciller için işlem muafiyeti olup olmadığı kontrol edilir. Eğer tüm sicillerin muafiyeti var ise işlem bypass edilir.
										 */
										boolean hasInvOpDateExemption = isHasInvOpDateExemption(fromInvOid);

										/**
										 * Gönderen siciller için ECAS2 tanımının olup olmadığına bakılır.
										 */
										boolean hasInvChoiceForEcas2 = isMobileNotifChoiceExist(fromInvOid);

										/**
										 * Gönderen siciller için uyruk+kimlik tipi kontrolü yapılır.
										 */
										boolean hasInvIdentityExempt = isHasInvIdentityExempt(natType, idType);

										/**
										 * Gönderen sicil için ABS muafiyet tanımının olup olmadığına bakılır.
										 */
										boolean hasInvNotifExemptforAbs = isHasInvNotifExemption(fromMbrIdOid, fromInvOid);

										if (!hasInvOpDateExemption && !hasInvChoiceForEcas2 && !hasInvIdentityExempt && !hasInvNotifExemptforAbs) {
											if (!hasInvOpDateExemption)
												MkkLogger.log(MkkLevel.INFO, logPrefix + fromRegNo + " no'lu sicilin işlem tarihi muafiyeti yok.");

											if (!hasInvChoiceForEcas2)
												MkkLogger.log(MkkLevel.INFO, logPrefix + fromRegNo + " no'lu sicilin ECAS2 tanimi yok.");

											if (!hasInvIdentityExempt)
												MkkLogger.log(MkkLevel.INFO, logPrefix + fromRegNo + " no'lu sicilin uyruk+kimlik tipi gecerliligi yok.");

											if (!hasInvNotifExemptforAbs)
												MkkLogger.log(MkkLevel.INFO, logPrefix + fromRegNo + " no'lu sicilin abs muafiyeti yok.");

											allInvsMuaf = false;
											break;
										}
									}

									if (allInvsMuaf) {
										MkkLogger.log(MkkLevel.INFO, logPrefix + "Tüm sicillerin muafiyeti var. ABS kontrolunden bypass edildi...");
										return null;
									}

									// -----------------------------------------------------------------------------------------------------------------------------------------------
									// Rehin işlemi dışındaki işlemler için gönderen ve alan hesaplara ait sicillerin birebir eşit olup olmadığı kontrol edilir. Eşitse bypass edilir.
									// -----------------------------------------------------------------------------------------------------------------------------------------------
									if (!(KSPConstants.REHIN_TEMINAT.equals(msgType))) {

										// Mesaj Tipi KT, KTE
										if (msgType.equals(KSPConstants.KIYMET_TRANSFER_ESLESTIRME) || msgType.equals(KSPConstants.KIYMET_TRANSFER)) {
											if (spin.existsAndNotBlank("TRANSFER_REASON")
											        && !GeneralParamUtil.hasKeyCodeInGeneralParam(spin.getAsString("TRANSFER_REASON"), BSConstants.GENERAL_PARAM_ABS_TRANS_REASON_TYPE))
												return null;
										}

										MkkLogger.log(MkkLevel.INFO, logPrefix + "Gönderen-alan sicillerin eşitliği kontrol ediliyor.");

										if (!StringUtils.isEmpty(toCsdAccIdOid)) {
											SP spToInv = new SP();
											spToInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
											spToInv.put("ACC_OID", toCsdAccIdOid);
											spToInv = ServiceExecuter.execute(spToInv);

											// -------- Sicil Log Başlangıç --------- //
											invLogBuff.delete(0, invLogBuff.length());
											invLogBuff.append("Alan hesaba bagli siciller: ");
											for (int i = 0; i < spToInv.getSize("LIST"); i++) {
												inv = spToInv.getAsString("LIST", i, "REG_NO");
												if (i != spToInv.getSize("LIST") - 1)
													invLogBuff.append(inv + " / ");
												else
													invLogBuff.append(inv);
											}
											MkkLogger.log(MkkLevel.INFO, logPrefix + invLogBuff.toString());
											// -------- Sicil Log Bitiş --------- //

											if (spFromInv.getSize("LIST") == spToInv.getSize("LIST")) {
												String fromInv;
												String toInv;
												HashSet<String> invSet = new HashSet<>();
												boolean hasAllInvEqual = true;
												for (int i = 0; i < spFromInv.getSize("LIST"); i++) {
													fromInv = spFromInv.getAsString("LIST", i, "REG_NO");
													invSet.add(fromInv);
												}

												for (int i = 0; i < spToInv.getSize("LIST"); i++) {
													toInv = spToInv.getAsString("LIST", i, "REG_NO");
													if (invSet.add(toInv)) {
														MkkLogger.log(MkkLevel.INFO, logPrefix + "Gonderen siciller alan sicillere esit degil.");
														hasAllInvEqual = false;
														break;
													}
												}

												if (hasAllInvEqual) {
													MkkLogger.log(MkkLevel.INFO, logPrefix + "Gonderen siciller alan sicillere birebir esit.");
													return null;
												}
											}
											else
												MkkLogger.log(MkkLevel.INFO, logPrefix + "Gonderen sicillerin sayisi alan sicillerin sayisina esit degil.");
										}
										else
											MkkLogger.log(MkkLevel.INFO, logPrefix + "Alan hesap bos oldugundan gönderen-alan siciller otomatik olarak esit degil.");
									}
									else {
										// ---------------------------------------------------------------------------------------
										// Rehin işlemleri için rehin alan althesap kontrolü yapılır. RHNV için bypass edilir.
										// ---------------------------------------------------------------------------------------
										if (KSPConstants.REHIN_VERILEN_KIYMETLER.equals(BSUtil.getSubAccountFromOid(toSubAccOid)))
											return null;

										MkkLogger.log(MkkLevel.INFO, logPrefix + "Rehin alan althesap RHNA.");
									}
									// ------------------------------------------------------------
									// Tüm kontrollerden geçerse yatırımcı bildirim kaydı yoktur
									// ------------------------------------------------------------
									throw new KSPException(ErrorConstants.Y242_errorCode, "Yatırımcı bildirim kaydı bulunamadı.");
								}
							}
						}
					}
				}
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + "ABS kontrolunden bypass edildi...");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static boolean isABSActive() {
		return KSPConstants.EVET.equals(CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_ABS_CONTROL_SOFT, KSPConstants.HAYIR).getKeyValue());
	}

	private static boolean isMKKUser(String userCode) throws KSPException {
		SP spUserCode = new SP();
		spUserCode.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spUserCode.put("USER_CODE", userCode);
		spUserCode = ServiceExecuter.execute(spUserCode);

		return spUserCode.existsKey("USER_TYPE") && spUserCode.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI);
	}

	private static boolean isABSAccountClass(String csdAccIdOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spAcc.put("OID", csdAccIdOid);
		spAcc = ServiceExecuter.execute(spAcc);

		return GeneralParamUtil.hasKeyCodeInGeneralParam(spAcc.getAsString("ACC_CLASS"), BSConstants.GENERAL_PARAM_ABS_ACCOUNT_CLASS);
	}

	private static boolean isABSIsinClass(String isinMicOid) throws KSPException {
		SP spSecClass = new SP();
		spSecClass.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		spSecClass.put("ISIN_MIC_OID", isinMicOid);
		spSecClass = ServiceExecuter.execute(spSecClass);

		return GeneralParamUtil.hasKeyCodeInGeneralParam(spSecClass.getAsString("SEC_CLASS_CODE"), BSConstants.GENERAL_PARAM_ABS_ISIN_CLASS);
	}

	/**
	 * Parametre olarak gelen yatırımcıya dair ECAS-2 bildirim tercihi var mı diye kontrol eder
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	private static boolean isMobileNotifChoiceExist(String regNoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select 1 from InvNotificationChoice where registryNoOid = :registryNoOid and ecasType = :ecasType");
			query.setParameter("registryNoOid", regNoOid);
			query.setParameter("ecasType", BSConstants.IKAZ2);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * Muaflık kontrolünü yapılır<br>
	 * 
	 * <p>
	 * Muaflık kontrolü sırasıyla önce üye, sonra sicil olarak bakılacaktır.
	 * 
	 * @param spin
	 * @return boolean EXEMPT <code>true</code> muaf; <code>false</code> muaf değil;
	 * @throws KSPException
	 */
	private static boolean isHasInvNotifExemption(String mbrOid, String regNoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryStrByMbr = new StringBuilder();
			queryStrByMbr.append("select 1 from NotifExemption");
			queryStrByMbr.append(" where state =:state");
			queryStrByMbr.append("   and opStat in (:opStatList)");
			queryStrByMbr.append("   and ( ");
			queryStrByMbr.append("   	   (mbrIdOid =:mbrIdOid and regNoOid is null)");
			queryStrByMbr.append("   		 or ");
			queryStrByMbr.append("   	   (mbrIdOid is null and regNoOid = :regNoOid)");
			queryStrByMbr.append("        ) ");

			Query<?> queryByMbr = session.createQuery(queryStrByMbr.toString());
			queryByMbr.setParameter("mbrIdOid", mbrOid);
			queryByMbr.setParameter("regNoOid", regNoOid);
			queryByMbr.setParameter("state", BSConstants.REC_STAT_ACTIVE);
			queryByMbr.setParameterList("opStatList", new String[] { BSConstants.OP_STAT_APPROVE, BSConstants.OP_STAT_DELETE_ENTRY });

			return queryByMbr.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * Sicilin işlem tarihi muafiyet kontrolünü yapar. Gönderilen sicile ait ECAS_TRANS_DATE_CTRL tablosundaki işlem tarihi çekilerek Genel parametrede tanımlı ABS_ACC_OP_DAY_COUNT parametresinde
	 * belirtilen gün üzerine eklenir. Hesaplanan tarih güncel tarihten küçükse sicilin işlem tarihi muafiyeti vardır. Güncel tarihe eşit ve güncel tarihten büyükse sicilin işlem muafiyeti yoktur.
	 * Genel parametredeki değer 0 (sıfır) ise işlem muafiyeti yoktur. Sicile ait ECAS_TRANS_DATE_CTRL tablosunda kayıt yoksa işlem muafiyeti vardır.
	 * 
	 * @param Session session
	 * @param regNoOid işlem muafiyeti bulunacak sicil
	 * @return <code>true</code> işlem muafiyeti var, <code>false</code> işlem muafiyeti yok
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private static boolean isHasInvOpDateExemption(String regNoOid) throws KSPException {
		Session session = null;
		Integer opDayCnt = Integer.valueOf(CacheUtil.getGeneralParamByKeyCode(BSConstants.GENERAL_PARAM_ABS_ACC_OP_DAY_COUNT, "0").getKeyValue());
		int opDayCount = opDayCnt.intValue();

		try {
			if (opDayCount != 0) {
				session = HibernateUtil.getSession();

				Query qOpDayCont = session.createQuery("select tdc from Ecas2TransactionDateControl tdc where tdc.regNoOid = :regNoOid ");
				qOpDayCont.setParameter("regNoOid", regNoOid);
				List<Ecas2TransactionDateControl> list = qOpDayCont.list();
				Ecas2TransactionDateControl ecas2TranDateCtrl;

				if (list.size() == 1) {
					ecas2TranDateCtrl = (Ecas2TransactionDateControl) list.get(0);
					MKKDateTime accOpDate = new MKKDateTime(ecas2TranDateCtrl.getOpDate());
					MKKDateTime opDate = new MKKDateTime(true);

					MkkLogger.log(MkkLevel.INFO,
					        regNoOid + " objidli sicil icin islem tarihi: " + accOpDate.toDateString(".") + " / guncel tarih: " + opDate.toDateString(".") +
					                " / hesap islem tarihine eklenecek ek gun sayısı: " + opDayCount);
					// -----------------------------------------------------
					// Hesap işlem tarihi: 12 Mayıs
					// Hesap işlem tarihine eklenecek gün sayısı: 3 ise
					// İşlem muafiyeti olabilen günler: 12 - 13 - 14 Mayıs
					// -----------------------------------------------------
					if (MKKDateTimeUtil.isBeforeDate(opDate, MKKDateTimeUtil.addDays(accOpDate, opDayCount))) {
						MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti var.");
						return true;
					}
					else {
						MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti yok.");
						return false;
					}

				}
				else {
					MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti var");
					return true;
				}
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "Sicil islem muafiyeti yok");
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * Aktarılan parametrede tanımlı uyruk ve kimlik tipini ayrıştırıp uyruk ve kimlik tipi uygunluğunu döndürür
	 * 
	 * @param identityGeneralParam uyruk ve kimlik tipi tanımlı parametre ("DR,DU,RL" şeklinde tanımlı)
	 * @return <code>true</code> uygunluk var,<code>false</code> uygunluk yok.
	 * @throws Exception
	 */
	private static boolean isHasInvIdentityExempt(String invNatType, String invIdType) throws Exception {
		String identityGeneralParam = CacheUtil.getGeneralParamValue(BSConstants.GENERAL_PARAM_ABS_IDENTITY_PARAM, "");
		String[] identityParams = identityGeneralParam.split(",");
		for (int i = 0; i < identityParams.length; i++) {
			String identityParam = identityParams[i];

			if (identityParam.length() != 2)
				throw new KSPException(ErrorConstants.TM841_errorCode, "Sistemde tanımlı olan bir uyruk+kimlik tipi girilmelidir");

			String nationalityType = String.valueOf(identityParam.charAt(0));
			if (!(KSPConstants.UYRUK_YERLI.equals(nationalityType) || KSPConstants.UYRUK_YABANCI.equals(nationalityType)))
				throw new KSPException(ErrorConstants.TM841_errorCode, "Sistemde tanımlı olan bir uyruk+kimlik tipi girilmelidir");

			String identityType = String.valueOf(identityParam.charAt(1));
			if (!(KSPConstants.KIMLIK_GERCEK.equals(identityType) || KSPConstants.KIMLIK_TUZEL.equals(identityType)
			        || KSPConstants.KIMLIK_FON.equals(identityType)
			        || KSPConstants.KIMLIK_YATORTK.equals(identityType) || KSPConstants.KIMLIK_DIGER.equals(identityType)))
				throw new KSPException(ErrorConstants.TM841_errorCode, "Sistemde tanımlı olan bir uyruk+kimlik tipi girilmelidir");

			if (invNatType.equals(nationalityType) && invIdType.equals(identityType))
				return true;
		}
		return false;
	}

	private static boolean checkMemberForABS(String mbrOid) {
		Member member = CacheHelper.getCacheByOid(mbrOid, Member.class);

		String mbrTypeCode = member.getMemberType().getMbrTypeCode();
		String mbrStatusCode = null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusCode() : "";

		return GeneralParamUtil.hasKeyCodeInGeneralParam(mbrTypeCode, BSConstants.GENERAL_PARAM_ABS_MBR_TYPE) && mbrStatusCode.equals(KSPConstants.MEMBER_STATUS_ACTIVE);
	}
}