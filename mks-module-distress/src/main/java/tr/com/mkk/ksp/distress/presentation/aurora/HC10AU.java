package tr.com.mkk.ksp.distress.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.distress.HC10;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class HC10AU extends AuroraScreenUI {

	/**
	 * MKK_HC10_FIND_PORTFOY
	 * 
	 * @param inBag input olarak sicil numarası ve session dan üye kodunu almaktadır input1: MKK_HC_YATIRIMCI_SICIL input2: CORE_ORGANIZATION_ID
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC10_FIND_PORTFOY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC10_FIND_PORTFOY)
 public static CSBag findPortfoy(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		int size = 0;
		final BigDecimal constZero = new BigDecimal("0");
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			createRemoteCallLog(inBag);
			SP tempSp = new SP();
			String intInsCode = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String invRegNo = inBag.get("MKK_HC_YATIRIMCI_SICIL").toString();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			tempSp.put("CRI_REG_NO", invRegNo);
			tempSp.put("INV_STAT", "ALL");
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				ExceptionHandler.throwCSException("Sistemde Bu Sicil Numarasına ait Yatırımcı Bulunamadı");

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
			tempSp.put("CRI_REG_NO", invRegNo);
			tempSp.put("INV_STAT", "ALL");
			if (!intInsCode.equals(KSPConstants.MKK_CODE))
				tempSp.put("MBR_ID", intInsCode);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				size = 0;
				String accOid = null;
				String parnerPct = null;
				String jointAcc = null;
				String mbrId = null;
				String accNo = null;
				SP dummySp = new SP();
				SP subTemp = new SP();
				SP rtTemp;
				String subAccCode = "";
				SecAdditionalDef addDef = null;
				for (int i = 0; i < tempSp.getSize("LIST"); i++) {
					accOid = tempSp.get("LIST", i, "ACC_OID").toString();
					parnerPct = tempSp.get("LIST", i, "PARTNER_PCT").toString();
					jointAcc = tempSp.get("LIST", i, "JOINT_ACC").toString();
					mbrId = tempSp.get("LIST", i, "MBR_ID").toString();
					accNo = tempSp.get("LIST", i, "MBR_ACC_NO").toString();


					// Bakiyeler bulunur...
					dummySp.clear();
					dummySp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
					dummySp.put("ACCOUNT_OID", accOid);
					dummySp.put("GET_ALL_BALANCES", "");
					dummySp = ServiceExecuter.execute(dummySp);
					if (new BigDecimal(dummySp.getAsString("BALANCE_COUNT")).compareTo(constZero) == 1) {
						for (int j = 0; j < dummySp.getSize("BALANCE"); j++) {
							if (!dummySp.get("BALANCE", j, "BALANCE").toString().equals("0")) {
								subAccCode = (null != CacheHelper.getCacheByOid(dummySp.get("BALANCE", j, "SUBACCOUNT_OID").toString(),
										SubAccount.class))
												? (CacheHelper.getCacheByOid(dummySp.get("BALANCE", j, "SUBACCOUNT_OID").toString(),
														SubAccount.class)).getSubAccCode()
												: "";
								if (StringUtils.isNotBlank(subAccCode)) {
									if (subAccCode.equals(KSPConstants.HACZ))
										if (intInsCode.equals(KSPConstants.MKK_CODE))
											outBag.put("HACIZ", subAccCode);
								}

								if (!StringUtils.equals(KSPConstants.REHIN_VERILEN_KIYMETLER, subAccCode) &&
										!StringUtils.equals(KSPConstants.REHIN_ALINAN_KIYMETLER, subAccCode) &&
										!StringUtils.equals(KSPConstants.HACZ, subAccCode) &&
										!StringUtils.equals(KSPConstants.OPPOSE_ALT_HESABI, subAccCode)) {

									outBag.put("MKK_HC_TABLO", size, "MKK_HC_PARTNER_PCT", parnerPct);
									if (jointAcc.equals("I"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "TEKİL");
									else if (jointAcc.equals("J"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "MÜŞTEREK");

									outBag.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", subAccCode);
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", mbrId);
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", accNo);

									addDef = session.get(SecAdditionalDef.class,
											dummySp.get("BALANCE", j, "ADD_DEF_CODE_OID").toString());
									if (null != addDef)
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", addDef.getAddDefCode());

									subTemp = new SP();
									subTemp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									subTemp.put("ISIN_MIC_OID", dummySp.get("BALANCE", j, "ISIN_MIC_OID").toString());
									subTemp = ServiceExecuter.execute(subTemp);
									if (null != subTemp) {
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_MIC", subTemp.get("MIC").toString());
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_ISIN", subTemp.get("ISIN").toString());
										String secClassCode = ServiceExecuter.execute(new SP()
												.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
												.put("ISIN", subTemp.get("ISIN").toString()))
												.getAsStringNotFound("SEC_CLASS_CODE");

										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) // fon
																										// ise
											outBag.put("MKK_HC_TABLO", size, "IS_FON", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_FON", "0");

										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) // kiymet
																										// sinifi
																										// DIBS
																										// ise
											outBag.put("MKK_HC_TABLO", size, "IS_DIBS", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_DIBS", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL))
											outBag.put("MKK_HC_TABLO", size, "IS_OST", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_OST", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) // kiymet
																											// sinifi
																											// DIBS
																											// ise
											outBag.put("MKK_HC_TABLO", size, "IS_VR", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_VR", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) // kiymet
																										// sinifi
																										// DIBS
																										// ise
											outBag.put("MKK_HC_TABLO", size, "IS_VDK", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_VDK", "0");
										
										outBag.put("MKK_HC_TABLO", size, "IS_ELUS", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? "1" : "0");
									}

									outBag.put("MKK_HC_TABLO", size, "MKK_HC_BAKIYE", dummySp.get("BALANCE", j, "BALANCE").toString());

									subTemp = new SP();
									subTemp.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
									subTemp.put("ISIN_MIC_OID", dummySp.get("BALANCE", j, "ISIN_MIC_OID").toString());
									subTemp = ServiceExecuter.execute(subTemp);
									if (!subTemp.isEmpty())
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_FIYATI", subTemp.getAsString("SECURITY_PRICE"));
									if (subTemp.existsKey("SECPRICE_ORIGINAL_DATE"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_TARIHI", subTemp.getAsString("SECPRICE_ORIGINAL_DATE"));

									size++;
								} // end of if Normal Kıymet
							}
						} // end of for
					} // end of if dummySp

					// Rehin Teminattaki Kıymetleri
					subTemp.clear();
					subTemp.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
					subTemp.put("ACCOUNT_OID", accOid);
					subTemp = ServiceExecuter.execute(subTemp);
					if (!subTemp.isEmpty()) {
						for (int k = 0; k < subTemp.getSize("TABLE"); k++) {
							// MKK ise tümünü üye ise kendi alt hesabındakileri
							// görebilsin diye if konmuştur
							if (intInsCode.equals(KSPConstants.MKK_CODE) || (!intInsCode.equals(KSPConstants.MKK_CODE)
									&& (subTemp.getAsString("TABLE", k, "SENDER_MEMBER").equals(subTemp.getAsString("TABLE", k, "RCV_MEMBER"))
											|| subTemp.getAsString("TABLE", k, "RCV_SUBACCOUNT").equals("RHNV")))) {
								if (!subTemp.get("TABLE", k, "AMOUNT").toString().equals("0")) {
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_PARTNER_PCT", parnerPct);
									if (jointAcc.equals("I"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "TEKİL");
									else if (jointAcc.equals("J"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "MÜŞTEREK");

									addDef = session.get(SecAdditionalDef.class,
											subTemp.get("TABLE", k, "ADD_DEF_OID").toString());
									if (null != addDef)
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", addDef.getAddDefCode());
									else
										ExceptionHandler.throwCSException("Sistem Hatası. Ek Tanım Bulunamadı");

									rtTemp = new SP();
									rtTemp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									rtTemp.put("ISIN_MIC_OID", subTemp.get("TABLE", k, "ISIN_MIC").toString());
									rtTemp = ServiceExecuter.execute(rtTemp);
									if (!rtTemp.isEmpty()) {
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_MIC", rtTemp.get("MIC").toString());
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_ISIN", rtTemp.get("ISIN").toString());
										String secClassCode = ServiceExecuter.execute(new SP()
												.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
												.put("ISIN", rtTemp.get("ISIN").toString()))
												.getAsStringNotFound("SEC_CLASS_CODE");

										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) // fon
																										// ise
											outBag.put("MKK_HC_TABLO", size, "IS_FON", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_FON", "0");

										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) // kiymet
																										// sinifi
																										// DIBS
																										// ise
											outBag.put("MKK_HC_TABLO", size, "IS_DIBS", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_DIBS", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL))
											outBag.put("MKK_HC_TABLO", size, "IS_OST", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_OST", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT))
											outBag.put("MKK_HC_TABLO", size, "IS_VR", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_VR", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
											outBag.put("MKK_HC_TABLO", size, "IS_VDK", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_VDK", "0");
										
										outBag.put("MKK_HC_TABLO", size, "IS_ELUS", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? "1" : "0");
									}

									rtTemp = new SP();
									rtTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
									rtTemp.put("OID", subTemp.get("TABLE", k, "RCV_ACCOUNT").toString());
									rtTemp = ServiceExecuter.execute(rtTemp);
									if (!rtTemp.isEmpty()) {
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", rtTemp.getAsString("MEMBER_ID"));
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", rtTemp.getAsString("ACC_NO"));
									}

									subAccCode = (null != CacheHelper.getCacheByOid(subTemp.get("TABLE", k, "RCV_SUBACCOUNT").toString(),
											SubAccount.class))
													? (CacheHelper.getCacheByOid(subTemp.get("TABLE", k, "RCV_SUBACCOUNT").toString(),
															SubAccount.class)).getSubAccCode()
													: "";
									if (StringUtils.isNotBlank(subAccCode))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", subAccCode);

									outBag.put("MKK_HC_TABLO", size, "MKK_HC_BAKIYE", subTemp.get("TABLE", k, "AMOUNT").toString());
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_LIST_OID", subTemp.get("TABLE", k, "PL_LIST_OID").toString());
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_REF_NO", subTemp.get("TABLE", k, "CONTRACT_NO").toString());
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_TYPE", true);

									rtTemp = new SP();
									rtTemp.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
									rtTemp.put("ISIN_MIC_OID", subTemp.get("TABLE", k, "ISIN_MIC").toString());
									rtTemp = ServiceExecuter.execute(rtTemp);
									if (!rtTemp.isEmpty())
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_FIYATI", rtTemp.getAsString("SECURITY_PRICE"));
									if (rtTemp.existsKey("SECPRICE_ORIGINAL_DATE"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_TARIHI", rtTemp.getAsString("SECPRICE_ORIGINAL_DATE"));

									size++;
								}
							}
						} // end of for
					} // end of if

					// Hacizdeki Kıymetleri
					subTemp.clear();
					subTemp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
					subTemp.put("MKK_HC_ACC_OID", accOid);
					subTemp = ServiceExecuter.execute(subTemp);
					if (!subTemp.isEmpty()) {
						for (int k = 0; k < subTemp.getSize("TABLE"); k++) {
							String sdrMbrOid = "", rcvMbrOid = "", rcvSubAcc = "";
							if (!intInsCode.equals(KSPConstants.MKK_CODE)) {
								if (subTemp.existsKey("MKK_HC_PL_LIST_OID") && !subTemp.getAsString("MKK_HC_PL_LIST_OID").equals("")) {
									SP plSp = new SP();
									plSp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
									plSp.put("PL_LIST_OID", subTemp.getAsString("MKK_HC_PL_LIST_OID"));
									plSp = ServiceExecuter.execute(plSp);
									sdrMbrOid = plSp.getAsString("TABLE", k, "SENDER_MEMBER");
									rcvMbrOid = plSp.getAsString("TABLE", k, "RCV_MEMBER");
									String rcvSubAccOid = plSp.getAsString("TABLE", k, "RCV_SUBACCOUNT");
									SP spTemp = new SP();
									spTemp.put("subAccOid", rcvSubAccOid);
									spTemp = DistressUtil.getSubAccountFromOid(spTemp);
									if (!spTemp.isEmpty()) {
										rcvSubAcc = spTemp.getAsString("subAccCode");
									}
								}
							}
							if (intInsCode.equals(KSPConstants.MKK_CODE) || (!subTemp.existsKey("MKK_HC_PL_LIST_OID")
									|| (subTemp.existsKey("MKK_HC_PL_LIST_OID") && (sdrMbrOid.equals(rcvMbrOid) || rcvSubAcc.equals("RHNV"))))) {
								if (!subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toString().equals("0")) {
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_PARTNER_PCT", parnerPct);
									if (jointAcc.equals("I"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "TEKİL");
									else if (jointAcc.equals("J"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "MÜŞTEREK");

									addDef = session.get(SecAdditionalDef.class,
											subTemp.get("TABLE", k, "MKK_HC_ADD_DEF_OID").toString());
									if (null != addDef)
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", addDef.getAddDefCode());
									else
										ExceptionHandler.throwCSException("Sistem Hatası. Ek Tanım Bulunamadı");

									rtTemp = new SP();
									rtTemp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									rtTemp.put("ISIN_MIC_OID", subTemp.get("TABLE", k, "MKK_HC_ISIN_MIC_OID").toString());
									rtTemp = ServiceExecuter.execute(rtTemp);
									if (!rtTemp.isEmpty()) {
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_MIC", rtTemp.get("MIC").toString());
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_ISIN", rtTemp.get("ISIN").toString());
										String secClassCode = ServiceExecuter.execute(new SP()
												.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
												.put("ISIN", rtTemp.get("ISIN").toString()))
												.getAsString("SEC_CLASS_CODE");

										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) // fon
																										// ise
											outBag.put("MKK_HC_TABLO", size, "IS_FON", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_FON", "0");

										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) // kiymet
																										// sinifi
																										// DIBS
																										// ise
											outBag.put("MKK_HC_TABLO", size, "IS_DIBS", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_DIBS", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL))
											outBag.put("MKK_HC_TABLO", size, "IS_OST", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_OST", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT))
											outBag.put("MKK_HC_TABLO", size, "IS_VR", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_VR", "0");
										if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
											outBag.put("MKK_HC_TABLO", size, "IS_VDK", "1");
										else
											outBag.put("MKK_HC_TABLO", size, "IS_VDK", "0");
										
										outBag.put("MKK_HC_TABLO", size, "IS_ELUS", secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS) ? "1" : "0");
									}
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", mbrId);
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", accNo);
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", KSPConstants.HACZ);
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_BAKIYE", subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toString());
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_LIST_OID", subTemp.existsKey("TABLE", k, "MKK_HC_PL_LIST_OID")
											? subTemp.getAsString("TABLE", k, "MKK_HC_PL_LIST_OID") : "");
									outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_TYPE",
											subTemp.existsKey("TABLE", k, "MKK_HC_PL_LIST_OID") ? true : false);

									rtTemp = new SP();
									rtTemp.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
									rtTemp.put("ISIN_MIC_OID", subTemp.get("TABLE", k, "MKK_HC_ISIN_MIC_OID").toString());
									rtTemp = ServiceExecuter.execute(rtTemp);
									if (!rtTemp.isEmpty())
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_FIYATI", rtTemp.getAsString("SECURITY_PRICE"));
									if (rtTemp.existsKey("SECPRICE_ORIGINAL_DATE"))
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_TARIHI", rtTemp.getAsString("SECPRICE_ORIGINAL_DATE"));
									if (intInsCode.equals(KSPConstants.MKK_CODE)
											|| (!intInsCode.equals(KSPConstants.MKK_CODE) && subTemp.get("TABLE", k, "MKK_HC_LIST_OID") != null)) {
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_DIST_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID"));
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_TYPE", true);
										SP dlSp = DistressUtil
												.findHcListByOid(new SP().put("MKK_HC_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID")));
										if (!dlSp.getAsString("MKK_HC_REFERENCE_NO").equals(""))
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_REFERENCE_NO", dlSp.getAsString("MKK_HC_REFERENCE_NO"));
									}
									size++;
								}
							}
						} // end of for
					} // end of if
				} // end of for
			}
			// DB_ROW kolonu kayidin veritabanindan geldigini gosterir.
			for (int i = 0; i < size; i++) {
				outBag.put("MKK_HC_TABLO", i, "DB_ROW", "1");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of method

	/**
	 * MKK_HC_SHOW_DISTRESS_INFORMATION
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_SHOW_DISTRESS_INFORMATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_SHOW_DISTRESS_INFORMATION)
 public static CSBag showDistressInformation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP memberSP = new SP();
		SP invSp;
		CSBag detailBag = new CSBag();
		try {
			createRemoteCallLog(inBag);
			session = HibernateUtil.getSession();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String mbrAccNo = inBag.existsBagKey("MBR_ACC_NO") ? inBag.get("MBR_ACC_NO").toString() : "";

			// login olan kullanıcı uye kodu oid'si bulunur
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSP.put("MEMBER_ID", senderMember);
			memberSP = ServiceExecuter.execute(memberSP);
			String mbrIdOid = memberSP.getAsString("MBR_OID");
			
			StringBuilder sb = new StringBuilder();
			sb.append("   select dis.refNo, dis.distressInvOid, dis.noticeDate, dis.fileNo, dis.executiveOffice, dis.creditAmount, ");
			sb.append("          dis.reason, dis.explanation, dis.ownerFlag, dis.objid, dis.usercode                               "); 
			sb.append("     from DistressInformation dis, Investor inv, DistressList dl, DistressTransactions dt, AccsInMbr aim    "); 
			sb.append("    where inv.objid = dis.distressInvOid                                                                    "); 
			sb.append("      and inv.objid = dl.invRegNoOid                                                                        ");
			sb.append("      and dl.objid  = dt.distListOid                                                                        ");
			sb.append("      and dl.fromCsdAccIdOid = aim.account.objid                                                            ");
			sb.append("      and dt.relatedRefOid   = dis.objid                                                                    ");
			sb.append("      and dis.opStat = :opStat                                                                              "); 
			sb.append("      and dis.usercodeMbrIdOid = :fromMbrIdOid                                                              ");
			sb.append("      and exists (                                                                                          ");
			sb.append("                    select 1 from DistressList dl, DistressTransactions dt, AccsInMbr aim                   ");
			sb.append("                     where inv.objid = dl.invRegNoOid                                                       ");
			sb.append("                       and dl.objid = dt.distListOid                                                        ");
			sb.append("                       and dl.fromCsdAccIdOid = aim.account.objid                                           ");
			sb.append("                       and dt.relatedRefOid   = dis.objid                                                   ");
			
			if(!mbrAccNo.isEmpty())
				sb.append("                   and aim.mbrAccNo = :mbrAccNo                                                         ");
			
			sb.append("                 )                                                                                          ");
			sb.append(" group by inv.firstName, inv.lastName, inv.title, dis.executiveOffice, dis.fileNo, dis.reason,              ");
			sb.append("          dis.explanation, dis.noticeDate, dis.ownerFlag, dis.objid,dis.usercode, dis.creditAmount,         ");
			sb.append("          dis.refNo, dis.distressInvOid                                                                     ");
			sb.append(" order by inv.firstName, inv.lastName, inv.title,dis.executiveOffice, dis.fileNo,                           ");
			sb.append("          dis.reason, dis.explanation, dis.noticeDate                                                       ");
			
			Query<Object[]> query = session.createQuery(sb.toString());
			
			query.setParameter("fromMbrIdOid", mbrIdOid);
			query.setParameter("opStat", "GR");
			
			if(!mbrAccNo.isEmpty())
				query.setParameter("mbrAccNo", mbrAccNo);
			
			List<Object[]> list = query.list();
			int size = 0;
			BigDecimal toplamHacizTutari;

			for (Object[] obj : list) {
				memberSP.clear();

				invSp = new SP();
				invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
				invSp.put("OID", obj[1].toString());
				invSp.put("INV_STAT", "");
				invSp = ServiceExecuter.execute(invSp);

				// Toplam Haciz Tutarını hesaplamak için detay
				// bilgilerindeki(DIST_TRANSACTIONS tablosu içindeki)
				// trlamountlar toplanır
				detailBag.clear();
				detailBag.put("MKK_HC_REFNO_OID", obj[9].toString());
				detailBag = showDetailedEntryInformationInternal(detailBag, true);
				toplamHacizTutari = new BigDecimal(0);
				for (int j = 0; j < detailBag.getSize("MKK_HC_TABLO"); j++) {
					if (detailBag.existsBagKey("MKK_HC_TABLO", j, "MKK_HCZ_TRL_ADET") &&
							!detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_TRL_ADET").toString().equals(""))
						toplamHacizTutari = toplamHacizTutari.add(
								detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_TRL_ADET").toBigDecimal());
				}
				outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_TRL_TUTARI", toplamHacizTutari.setScale(2, BigDecimal.ROUND_HALF_UP).toString());

				outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_REFERANS_NUMARASI", obj[0].toString());

				if (!invSp.isEmpty()) {
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_SICIL_NUMARASI", invSp.get("REG_NO").toString());
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_AD", invSp.get("FIRST_NAME").toString());
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_SOYAD", invSp.get("LAST_NAME").toString());
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_UNVAN", invSp.get("TITLE").toString());
				}
				outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_BILDIRIM_TARIHI", MKKDateTimeUtil.formatAsDateWithHourMinute((java.util.Date) obj[2]));
				outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_DOSYA_NUMARASI", obj[3].toString());
				outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_ICRA_DAIRESI", obj[4].toString());
				outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_ALACAK_TUTARI", obj[5].toString());
				outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KARAR", obj[6].toString());
				if (obj[7] != null)
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_AÇIKLAMA", obj[7].toString());
				if (obj[8].toString().equals("0"))
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_GONDEREN", KSPConstants.MKK_CODE);
				else
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_GONDEREN", "AK");
				outBag.put("MKK_HC_TABLO", size, "MKK_HC_DIST_OID", obj[9].toString());

				size++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}// end of method

	/**
	 * MKK_HC_SHOW_DETAIL_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_SHOW_DETAIL_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_SHOW_DETAIL_ENTRY)
 public static CSBag showDetailedEntryInformation(CSBag inBag) throws CSException {
		return showDetailedEntryInformationInternal(inBag, false);
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_SHOW_DETAIL_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_SHOW_DETAIL_ENTRY)
 public static CSBag showDetailedEntryInformationInternal(CSBag inBag, boolean isInternal) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String refNoOid = inBag.get("MKK_HC_REFNO_OID").toString();

			if (refNoOid.equals(""))
				ExceptionHandler.throwCSException("Lütfen Referans Numarası Seçerek Tekrar Deneyiniz!.");

			Query<?> query = session.createQuery("select " +
					"disTrans.distListOid," +
					"disTrans.amount," +
					"disTrans.isinMicOid," +
					"disTrans.secAddDefOid, " +
					"disTrans.trlAmount, " +
					"disTrans.objid, " +
					"disTrans.isSecTrans " +
					"from DistressTransactions disTrans " +
					"where " +
					"disTrans.opType=:opType and " +
					"disTrans.relatedRefOid=:relatedRefOid and " +
					"disTrans.opStat=:opStat");

			query.setParameter("relatedRefOid", refNoOid);
			query.setParameter("opType", "G");
			query.setParameter("opStat", "GR");
			List list = query.list();
			int row = 0;
			if (!list.isEmpty()) {

				Object[] obj = null;
				String plListOid = null;
				String jointAcc = null;
				for (int i = 0; i < list.size(); i++) {
					obj = (Object[]) list.get(i);

					MkkLogger.log(MkkLevel.INFO, "Method : showDetailedEntryInformationInternal" + " DisTransaction Oid : " + obj[5].toString());

					String distListOid = obj[0].toString();
					String amount = obj[1].toString();
					String trlAmount = obj[4].toString();
					String isSecTrans = obj[6].toString();

					if (isSecTrans.equals("Y"))
						outBag.put("MKK_HC_TABLO", row, "MKK_HC_KLR_IS_SEC_TRANS", true);
					else
						outBag.put("MKK_HC_TABLO", row, "MKK_HC_KLR_IS_SEC_TRANS", false);

					boolean isDistress = false; // partner_pct cekerken sorun
												// olmamasi icin kullaniliyor

					query = session.createQuery("select " +
							"disList.fromCsdAccIdOid," +
							"disList.fromSubAccIdOid," +
							"disList.plListOid," +
							"disList.invRegNoOid, " +
							"disList.objid " +
							"from DistressList disList " +
							"where " +
							"disList.objid=:objid");
					query.setParameter("objid", distListOid);
					List listNext = query.list();
					if (!listNext.isEmpty()) {
						Object[] objNext = (Object[]) listNext.get(0);

						MkkLogger.log(MkkLevel.INFO, "Method : showDetailedEntryInformationInternal" + " DisList Oid : " + objNext[4].toString());

						String fromCsdAccOid = objNext[0].toString();
						String fromSubAccCode = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
								.put("subAccOid", objNext[1].toString()))
								.getAsString("subAccCode");

						plListOid = null;
						if (objNext[2] != null)
							plListOid = objNext[2].toString();

						if (plListOid != null) // rehin teminat
						{
							SP spPl = ServiceExecuter.execute(new SP()
									.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
									.put("PL_LIST_OID", plListOid));
							fromCsdAccOid = spPl.getAsString("RCV_ACCOUNT");

							outBag.put("MKK_HC_TABLO", row, "MKK_HC_RT_CHECK", true);
							outBag.put("MKK_HC_TABLO", row, "MKK_HC_RT_LIST_OID", plListOid);
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_ALT_HESAP",
									ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
											.put("subAccOid", spPl.getAsString("RCV_SUBACCOUNT")))
											.getAsString("subAccCode"));
						}
						else // haciz
						{
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_ALT_HESAP", fromSubAccCode);
							isDistress = true;
						}

						SP accountSp = new SP()
								.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
								.put("OID", fromCsdAccOid);
						accountSp = ServiceExecuter.execute(accountSp);
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_HESAP_NUMARASI", accountSp.get("ACC_NO").toString());
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_ARACI_KURUM", accountSp.get("MEMBER_ID").toString());

						Account account = session.get(Account.class, fromCsdAccOid);
						jointAcc = account.getJointAcc();
						if (jointAcc.equals("I"))
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_JOINT_ACC", "TEKİL");
						else if (jointAcc.equals("J"))
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_JOINT_ACC", "MÜŞTEREK");

						Query q = session.createQuery(
								"select ai.partnerPct from AccountIdentity ai where ai.account.objid = :accOid and ai.investor.objid = :invOid ");
						q.setParameter("accOid", account.getObjid());
						q.setParameter("invOid", objNext[3].toString());
						Iterator it = q.iterate();
						if (isDistress)
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_PARTNER_PCT", it.next().toString());

						BigDecimal hacizBakiye = DistressUtil.getDistressBalance(distListOid, obj[2].toString(), obj[3].toString());
						if (hacizBakiye.compareTo(DistressConstants.ZERO) > 0) {
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_BAKIYE", hacizBakiye.toString());
						}
						else {
							SP balSp = ServiceExecuter.execute(new SP()
									.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE)
									.put("ACCOUNT_OID", fromCsdAccOid)
									.put("SUBACCOUNT_OID", objNext[1].toString())
									.put("ISIN_MIC_OID", obj[2].toString())
									.put("ADD_DEF_CODE_OID", obj[3].toString()));
							if (balSp.existsKey("BALANCE"))
								outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_BAKIYE", balSp.getAsString("BALANCE"));
						}
					}

					// IsinMic
					SP securitySp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
							.put("ISIN_MIC_OID", obj[2].toString()));
					outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_MIC", securitySp.get("MIC").toString());
					outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_ISIN", securitySp.get("ISIN").toString());

					// Kiymet fiyati ve tarihi
					SP securityPriceSp = DistressUtil.getIsinPriceAndDate(obj[2].toString());
					outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KIYMET_FIYATI", securityPriceSp.getAsString("SECURITY_PRICE"));
					outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KIYMET_TARIHI", securityPriceSp.getAsString("SECPRICE_ORIGINAL_DATE"));

					// Ek Tanım
					outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_EK_TANIM", ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF)
							.put("ADD_DEF_OID", obj[3].toString()))
							.getAsString("ADD_DEF_CODE"));

					// Haciz Adeti
					if (amount != null && !amount.equals(""))
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_HACZE_ADET", amount);

					// Toplam Tutar
					if (trlAmount != null && !trlAmount.equals(""))
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_TRL_ADET",
								new BigDecimal(trlAmount).setScale(2, BigDecimal.ROUND_HALF_UP).toString());

					row++;
				} // end of for
			} // end of if
			else {
				if (!isInternal)
					ExceptionHandler.throwCSException("İlgili Haciz Referans Numarasının Hareket Kayıdı Yoktur");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * MKK_HC_FIND_DIST_LIST_DETAIL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_FIND_DIST_LIST_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_FIND_DIST_LIST_DETAIL)
 public static CSBag findDistListDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP tempSp;
			int size = inBag.getSize("MKK_HC_TABLO");
			boolean selected = false;
			for (int i = 0; i < size; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toBoolean()) {
					selected = true;
					String hcListOid = "";
					if (inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID"))
						hcListOid = inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID").toString();
					else if (inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_LIST_OID"))
						hcListOid = inBag.get("MKK_HC_TABLO", i, "MKK_HC_LIST_OID").toString();
					if (hcListOid.equals(""))
						ExceptionHandler.throwCSException("Haciz detayı bulunamadı");

					DistressList disList = DistressUtil._getDefinedDistressList(hcListOid);
					tempSp = DistressUtil.getDistressListSourceDetail(disList);
					if (!tempSp.isEmpty()) {
						outBag.put("MKK_HC_GONDEREN_UYE", tempSp.getAsString("MEMBER_ID"));
						outBag.put("MKK_HC_GONDEREN_UYE_TITLE", tempSp.getAsString("MEMBER_TITLE"));
						outBag.put("MKK_HC_GONDEREN_HESAP", tempSp.getAsString("MBR_ACC_NO"));
						outBag.put("MKK_HC_GONDEREN_ALTHESAP", tempSp.getAsString("SUB_ACC_CODE"));
					}
					else
						ExceptionHandler.throwCSException("Detayı Görülmek İstenen Kayıt Sistemde Bulunamadı.");
				}
			}
			if (!selected)
				ExceptionHandler.throwCSException("Haciz Detayı görüntülemek için bir veri seçilmelidir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_HC_FIND_PL_LIST_DETAIL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_FIND_PL_LIST_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_FIND_PL_LIST_DETAIL)
 public static CSBag findPlListDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP tempSp;

			int size = inBag.getSize("MKK_HC_TABLO");
			String rcvMbrOid = null, rcvSubAccOid = null, plRcvAccOid = null, sdrMbrOid = null,
					sdrAccOid = null, sdrSubAccOid = null, contractNo = null, reason = null;
			// Default Tablo Bilgileri
			String fromMember = null, fromAccount = null, fromSub = null, toMember = null,
					toAccount = null, toSub = null, fromMemberName = null, toMemberName = null;

			boolean selected = false;
			for (int i = 0; i < size; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toBoolean()) {
					selected = true;

					if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID").toString().equals(""))
						ExceptionHandler.throwCSException("Rehin/teminat detayı bulunamadı");

					tempSp = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
							.put("PL_LIST_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID").toString()));
					if (!tempSp.isEmpty()) {
						rcvMbrOid = tempSp.getAsString("RCV_MEMBER");
						rcvSubAccOid = tempSp.getAsString("RCV_SUBACCOUNT");
						plRcvAccOid = tempSp.getAsString("PL_RCV_ACCOUNT");
						sdrMbrOid = tempSp.getAsString("SENDER_MEMBER");
						sdrAccOid = tempSp.getAsString("SENDER_ACCOUNT");
						sdrSubAccOid = tempSp.getAsString("SENDER_SUBACCOUNT");
						contractNo = tempSp.getAsString("CONTRACT_NO");
						reason = tempSp.getAsString("REASON");

						// Gönderen Üye
						tempSp = new SP();
						tempSp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
								.put("OID", sdrMbrOid));
						if (!tempSp.isEmpty()) {
							fromMember = tempSp.get("MBR_ID").toString();
							fromMemberName = tempSp.get("MBR_TITLE").toString();
						}
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Gönderen Üye Sistemde Bulunamadı.");

						// Gönderen Hesap
						tempSp = new SP();
						tempSp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
								.put("OID", sdrAccOid));
						if (!tempSp.isEmpty())
							fromAccount = tempSp.get("ACC_NO").toString();
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Gönderen Hesap Sistemde Bulunamadı.");

						// Gönderen Alt Hesap
						tempSp = new SP();
						tempSp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
								.put("subAccOid", sdrSubAccOid));
						if (!tempSp.isEmpty())
							fromSub = tempSp.get("subAccCode").toString();
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Gönderen Alt Hesap Sistemde Bulunamadı.");

						// Alan Üye
						tempSp = new SP();
						tempSp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
								.put("OID", rcvMbrOid));
						if (!tempSp.isEmpty()) {
							toMember = tempSp.get("MBR_ID").toString();
							toMemberName = tempSp.get("MBR_TITLE").toString();
						}
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Saklamacı Üye Sistemde Bulunamadı.");

						// Alan Hesap
						tempSp = new SP();
						tempSp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
								.put("OID", plRcvAccOid));
						if (!tempSp.isEmpty())
							toAccount = tempSp.get("ACC_NO").toString(); // alacakli
																			// hesap
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Saklama Hesabı Sistemde Bulunamadı.");

						// Alan Alt Hesap
						tempSp = new SP();
						tempSp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
								.put("subAccOid", rcvSubAccOid));
						if (!tempSp.isEmpty())
							toSub = tempSp.get("subAccCode").toString();
						else
							ExceptionHandler.throwCSException("İlgili Kayıttaki Saklama Alt Hesabı Sistemde Bulunamadı.");

						outBag.put("MKK_RT_REFERANS", contractNo);
						outBag.put("MKK_RT_REASON", reason);
						outBag.put("MKK_RT_SENDER", fromMember);
						outBag.put("MKK_RT_SENDER_ACCOUNT", fromAccount);
						outBag.put("MKK_RT_SENDER_SUB_ACCOUNT", fromSub);
						outBag.put("MKK_RT_RECEIVER", toMember);
						outBag.put("MKK_RT_SAKLAMACI_HESAP_NO", toAccount);
						outBag.put("MKK_RT_SAKLAMACI_ALT_HESAP", toSub);
						outBag.put("MKK_RT_TO_MEMBER_NAME", toMemberName);
						outBag.put("MKK_RT_FROM_MEMBER_NAME", fromMemberName);
					}
					else
						ExceptionHandler.throwCSException("Detayı Görülmek İstenen Kayıt Sistemde Bulunamadı.");
				}
			}
			if (!selected)
				ExceptionHandler.throwCSException("Rehin/Teminat Detayı görüntülemek için bir veri seçilmelidir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static String getDecision(String decision, String tedbirDecision) {
		String dec = "A";
		if (decision.equals("0")) {
			dec = DistressConstants.HACIZ_KARARI;
		}
		else if (decision.equals("1")) {
			if (tedbirDecision.equals("K"))
				dec = DistressConstants.KIYMETE_TEDBIR;
			else if (tedbirDecision.equals("H"))
				dec = DistressConstants.HESABA_TEDBIR;
		}
		else if (decision.equals("2")) {
			dec = DistressConstants.IHTIYATI_HACIZ_KARARI;
		}
		return dec;
	}

	public static CSBag validateInBag(CSBag inBag, String automaticDistress) throws CSException {

		CSBag outBag = new CSBag();
		try {
			int size = inBag.getSize("MKK_HC_TABLO");

			if (inBag.get("MKK_HC_BILDIRIM_TARIHI").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Bildirim Tarihini Girerek Tekrar Deneyiniz");
			if (inBag.get("MKK_HC_DOSYA_NUMARASI").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Dosya Numarasını Girerek Tekrar Deneyiniz");
			if (inBag.get("MKK_HC_ICRA_DAIRESI").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Bildiren Kurum Girerek Tekrar Deneyiniz");
			if (inBag.get("MKK_HC_YATIRIMCI_SICIL").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Sicil Numarasını Girerek Tekrar Deneyiniz");

			boolean check = true;
			boolean isTableEmpty = false;

			if (automaticDistress.equals("0")) {
				for (int i = 0; i < size; i++) {
					if (inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_MIC") && inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET")) {
						if ((inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC") == null ||
								inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString().equals(""))) {
							isTableEmpty = true;
							if ((inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET") != null &&
									inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toBigDecimal().compareTo(new BigDecimal(0)) > 0)) {
								check = false;
								break;
							}

						}
					}
				}
				if (size == 0)
					isTableEmpty = true;
			}

			boolean isSelected = false;
			boolean needModify = false;
			if (automaticDistress.equals("0")) {
				for (int i = 0; i < size; i++) {
					if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
						isSelected = true;
						if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET") != null
								&& !(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString().equals("0") ||
										inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString().equals("0.000"))) {
							if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toBigDecimal()
									.compareTo(inBag.get("MKK_HC_TABLO", i, "MKK_HC_BAKIYE").toBigDecimal()) > 0)
								ExceptionHandler
										.throwCSException("Seçili satır için Haczedilecek adet değeri mevcut bakiye değerinden büyük olamaz.");

						}

						if (!inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID").toString().equals("")) {
							SP dlSp = DistressUtil.findHcListByOid(
									new SP().put("MKK_HC_LIST_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID").toString()));
							if (dlSp.getAsString("MKK_HC_REFERENCE_NO").equals(""))
								needModify = true;
						}
					}
				}
			}

			if (needModify) {
				Session session = HibernateUtil.getSession();
				SP user = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
						.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString()));
				outBag.put("IS_USER_MKK", user.getAsString("USER_TYPE").equals("1") ? "T" : "F");
				outBag.put("NEED_MODIFY", "T");
				if (!user.getAsString("USER_TYPE").equals("1")) {
					Query<?> query_M = session.createQuery("select di from DistressInformation di, Investor inv " +
							"where (di.distRemovalFlag = 'K' or di.distRemovalFlag is null) " +
							"and di.distressInvOid = inv.objid " +
							"and inv.registryNo = :registryNo " +
							"and di.usercode like 'MKK%' " +
							"and di.opStat in ('GR','ON') ");
					query_M.setParameter("registryNo", inBag.get("MKK_HC_YATIRIMCI_SICIL").toInteger());
					List list_M = query_M.list();
					if (list_M.size() > 0)
						outBag.put("DAGITIM_PERMISSION", "F");
					else
						outBag.put("DAGITIM_PERMISSION", "T");
				}
				else
					outBag.put("DAGITIM_PERMISSION", "F");
			}

			if (automaticDistress.equals("0")) {
				if (isTableEmpty || (!isTableEmpty && !isSelected))
					HC10.checkDistressBalance(inBag.get("MKK_HC_YATIRIMCI_SICIL").toString(), inBag.get("MKK_HC_IS_MKK").toString(),
							inBag.get("MKK_HC_BAGLANAN_KURUM").toString());

				if (!check) // tablo bos ama bakiye girilmis
					ExceptionHandler.throwCSException("Boş Tabloya Bakiye girişi yapılamaz!!!");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}


	/**
	 * MKK_HC10_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC10_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		Session session = null;
		SP outDistressSP = new SP();
		CSBag outBag = new CSBag();
		BigDecimal creditAmount = null;
		String message = "";
		try {
			MkkLogger.log(MkkLevel.WARN, "HC10AULOG:SAVE başladı...");
			session = HibernateUtil.getSession();
			int size = inBag.getSize("MKK_HC_TABLO");

			String decision = inBag.get("MKK_HC_KARAR").toString();
			String tedbirDecision = inBag.get("MKK_HC_TEDBIR_KARAR").toString();
			String automaticDistress = inBag.get("MKK_HC_OTOMATIK_HACIZ").toString();
			String documentNo = CacheUtil.getGeneralParamByKeyCode("HC10_DOCUMENT_NO_PREFIX", "").getKeyValue()
					+ inBag.get("MKK_HC_EVRAK_NO").toString();

			decision = getDecision(decision, tedbirDecision);

			DistressUtil.checkPrivilege(DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY,
					CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			outBag = validateInBag(inBag, automaticDistress);

			if (decision.equals("P") || decision.equals("H")) {
				if (!(inBag.get("MKK_HC_ALACAK_MIKTARI").toBigDecimal().compareTo(new BigDecimal(0)) == -1) &&
						!(inBag.get("MKK_HC_ALACAK_MIKTARI").toString().equals(""))) {
					creditAmount = inBag.get("MKK_HC_ALACAK_MIKTARI").toBigDecimal();
				}
				else {
					creditAmount = new BigDecimal(0);
				}
			}
			else {
				creditAmount = inBag.get("MKK_HC_ALACAK_MIKTARI").toBigDecimal();
				if (creditAmount.compareTo(new BigDecimal(0)) == 0)
					ExceptionHandler.throwCSException("Lütfen Alacak Tutarını Girerek Tekrar Deneyiniz");
			}

			MkkLogger.log(MkkLevel.INFO, "HC10AULOG:Ekran kontrolleri yapildi: Dosya No:" + inBag.get("MKK_HC_DOSYA_NUMARASI").toString()
					+ " Icra Dairesi: " + inBag.get("MKK_HC_ICRA_DAIRESI").toString());

			SP messageSpOut = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC10_PURPOSE_CREATE_NEW_ENTRY);
			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			SP tmp = new SP();
			tmp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			tmp.put("USER_CODE", sender);
			tmp = ServiceExecuter.execute(tmp);
			outBag.put("USER_TYPE", tmp.getAsString("USER_TYPE"));
			SP inputSP = new SP();

			// --------------------------------------------------------------------------------------------
			// Sadece MKK kullanıcıları için Yatırımcıya ait MKK kullanıcıları
			// tarafından uygulanmış
			// DIST_INFOS tablosunda 'GR' statülü kayıt olmaması lazım
			// --------------------------------------------------------------------------------------------
			String userType = tmp.getAsString("USER_TYPE");
			if (KSPConstants.MKK_KULLANICISI.equals(userType)) {
				String regNo = inBag.get("MKK_HC_YATIRIMCI_SICIL").toString();
				SP invSP = DistressUtil.getInvestorByRegNo(regNo, "ALL");
				if (null != invSP && !invSP.isEmpty()) {
					String invOid = invSP.getAsString("INV_OID");

					Query qDistInfo = session.createQuery("select di from DistressInformation di, Member mbr " +
							"where di.distressInvOid = :invOid " +
							"and di.usercodeMbrIdOid = mbr.objid " +
							"and mbr.mbrId = '" + KSPConstants.MKK_CODE + "' " +
							"and di.opStat = '" + DistressConstants.OP_STAT_DIST_INFO_ENTRY + "' ");
					qDistInfo.setParameter("invOid", invOid);
					List list = qDistInfo.list();

					if (list.size() > 0) {
						MkkLogger.log(MkkLevel.INFO, regNo + " için onaylanmamış haciz giriş kaydı bulunmaktadır.");
						ExceptionHandler.throwCSException("Onaylanmamış haciz giriş kaydı bulunmaktadır.");
					}
				}
				else
					MkkLogger.log(MkkLevel.INFO, regNo + " tanımlı değil. İşleme devam ediliyor. ");
			}
			else
				MkkLogger.log(MkkLevel.INFO, userType + " MKK kullanıcısı değil. İşleme devam ediliyor. ");

			outBag.put("DOCUMENT_NO", documentNo);

			inputSP.put("MKK_HC_SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			inputSP.put("MKK_HC_SENDER", sender);
			inputSP.put("MKK_HC_BILDIRIM_TARIHI", inBag.get("MKK_HC_BILDIRIM_TARIHI").toString());
			inputSP.put("MKK_HC_DOSYA_NUMARASI", inBag.get("MKK_HC_DOSYA_NUMARASI").toString());
			inputSP.put("MKK_HC_ICRA_DAIRESI", inBag.get("MKK_HC_ICRA_DAIRESI").toString());
			inputSP.put("MKK_HC_VERGI_DAIRESI", "XXX");
			inputSP.put("MKK_HC_ALACAK_PARA_BIRIMI", inBag.get("MKK_HC_ALACAK_PARA_BIRIMI").toString());
			inputSP.put("MKK_HC_ALACAK_MIKTARI", creditAmount);
			inputSP.put("MKK_HC_BEKLENEN_ALACAK", inBag.get("MKK_HC_BEKLENEN_ALACAK").toString());
			inputSP.put("MKK_HC_FERILERI_ICER", inBag.get("MKK_HC_FERILERI_ICER").toString());
			inputSP.put("MKK_HC_KARAR", decision);
			inputSP.put("MKK_HC_OTOMATIK_HACIZ", automaticDistress);
			inputSP.put("MKK_HC_ACIKLAMA", inBag.get("MKK_HC_ACIKLAMA").toString());
			inputSP.put("MKK_HC_YATIRIMCI_SICIL", inBag.get("MKK_HC_YATIRIMCI_SICIL").toString());
			inputSP.put("MKK_HC_MSG_OID", messageSpOut.get("MESSAGE_OID").toString());
			inputSP.put("MKK_RT_MSG_ID", messageSpOut.get("MESSAGE_ID").toString());
			inputSP.put("MKK_HC_SOURCE", DistressConstants.MSG_CHANNEL_SCREEN);

			if (!outBag.existsBagKey("DAGITIM_PERMISSION") && automaticDistress.equals("0")) {
				MkkLogger.log(MkkLevel.INFO, "HC10AULOG:Manuel haciz islemine baslaniyor: Dosya No:" + inBag.get("MKK_HC_DOSYA_NUMARASI").toString()
						+ " Icra Dairesi: " + inBag.get("MKK_HC_ICRA_DAIRESI").toString());

				for (int i = 0; i < size; i++) {
					if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
						// Altın türündeki kıymetler için 995 den düşük miktar girişi yapılamaz
						checkIsGoldenSecuritiesAndLessThenTransactionFactor(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString(), inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toBigDecimal());
					}

					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_CHECK", inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET", inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET").toString());
					inputSP.put("MKK_HC_TABLO", i, "IS_DIBS", inBag.get("MKK_HC_TABLO", i, "IS_DIBS").toString());
					inputSP.put("MKK_HC_TABLO", i, "IS_OST", inBag.get("MKK_HC_TABLO", i, "IS_OST").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO", inBag.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_MIC", inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_ISIN", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM", inBag.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString());
					inputSP.put("MKK_HC_TABLO", i, "IS_FON", inBag.get("MKK_HC_TABLO", i, "IS_FON").toString());
					inputSP.put("MKK_HC_TABLO", i, "IS_VR", inBag.get("MKK_HC_TABLO", i, "IS_VR").toString());
					inputSP.put("MKK_HC_TABLO", i, "IS_VDK", inBag.get("MKK_HC_TABLO", i, "IS_VDK").toString());
					inputSP.put("MKK_HC_TABLO", i, "IS_ELUS", inBag.get("MKK_HC_TABLO", i, "IS_ELUS").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_RT_LIST_OID").toString());
					inputSP.put("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_LIST_OID").toString());
				}
				
				HC10.checkDistressInfo(inputSP);

				try {
					inputSP.setServiceName(MksServiceEnum.MKK_HC_CREATE_MANUEL_DISTRESS);
					outDistressSP = ServiceExecuter.execute(inputSP);
					if (outDistressSP.getAsString("ERROR_MESSAGE").equals("")) {
						inputSP.setServiceName(MksServiceEnum.MKK_HC_CREATE_MANUEL_DISTRESS_APPROVE);
						outDistressSP = ServiceExecuter.execute(inputSP);
						if (!(outDistressSP.getAsString("ERROR_MESSAGE").equals("")))
							createSuccessScreenMessage(outBag, messageSpOut.getAsString("MESSAGE_ID"), "Alınan Hatalar: " + "\n" + outDistressSP.getAsString("ERROR_MESSAGE"));
					}
					else {
						createSuccessScreenMessage(outBag, messageSpOut.getAsString("MESSAGE_ID"), "Alınan Hatalar: " + "\n" + outDistressSP.getAsString("ERROR_MESSAGE"));
					}
				}
				catch (Exception ex) {
					ExceptionHandler.throwException(ex);
				}

			}
			else if (automaticDistress.equals("1")) {

				MkkLogger.log(MkkLevel.INFO, "HC10AULOG:Otomatik haciz islemine baslaniyor: Dosya No:" + inBag.get("MKK_HC_DOSYA_NUMARASI").toString()
						+ " Icra Dairesi: " + inBag.get("MKK_HC_ICRA_DAIRESI").toString());

				HC10.checkDistressInfo(inputSP);
				inputSP.put("MKK_HC_INV_REG_NO_TABLE", 0, "REG_NO", inputSP.getAsString("MKK_HC_YATIRIMCI_SICIL"));
				inputSP.setServiceName(MksServiceEnum.MKK_HC_CREATE_AUTO_DISTRESS);
				outDistressSP = ServiceExecuter.execute(inputSP);
				if ((outDistressSP.existsKey("IS_USER_MKK") && !outDistressSP.getAsString("IS_USER_MKK").equals(""))
						&& (outDistressSP.existsKey("IS_USER_MKK") && !outDistressSP.getAsString("NEED_MODIFY").equals(""))
						&& (outDistressSP.existsKey("IS_USER_MKK") && !outDistressSP.getAsString("DAGITIM_PERMISSION").equals("")))
					outBag = SPUtil.copySPIntoCSBag(outDistressSP);
			}

			if (outDistressSP.existsKey("ERROR_MESSAGE")) {
				if (outDistressSP.getAsString("ERROR_MESSAGE").equals("")) {
					if (!userType.equals(KSPConstants.MKK_KULLANICISI)) {
						if (outDistressSP.existsKey("APPROVE"))
							message = "Mesajınız " + inputSP.getAsString("MKK_RT_MSG_ID") + " Referans Numarası ile Kaydedilmiştir.";
						else
							message = "Mesajınız " + inputSP.getAsString("MKK_RT_MSG_ID") + " Referans Numarası ile Kaydedilmiştir. " + "\n" +
									"UYARI: HACZİN GERÇEKLEŞMESİ İÇİN GİRİŞ İŞLEMİNİN EN KISA SÜREDE ONAYLANMASI GEREKİR. " + "\n" +
									"ONAY İŞLEMİNE KADAR GEÇEN SÜREDE MEVCUT BAKİYENİN AZALMASI MÜMKÜNDÜR, " + "\n" +
									"BU DURUMDA GİRİŞ İŞLEMİNDE YER ALAN HACZEDİLECEK TALEP ADEDİ İLE ONAYLANDIĞINDA HACZİ GERÇEKLEŞEN ADET ARASINDA FARKLAR OLUŞABİLECEKTİR!";
					}
				}
				else {

					message = "Alınan Hatalar: " + "\n" + outDistressSP.getAsString("ERROR_MESSAGE");
				}
			}
			createSuccessScreenMessage(outBag, messageSpOut.getAsString("MESSAGE_ID"), message);
			outBag.put("IS_SUCCESSFUL", "TRUE"); // ekrana islemin basariyla
													// tamamlandigini bildirir.
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}// end of method

	/**
	 * MKK_HC10_APPROVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC10_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		String error = "";

		try {
			int totalSize = inBag.getSize("MKK_HC_TABLO");

			DistressUtil.checkPrivilege(DistressConstants.HC10_PURPOSE_APPROVE,
					CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			SP messageOut = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC10_PURPOSE_APPROVE);

			// orderRelParam.putAll(message);
			orderRelParam.setServiceName(MksServiceEnum.MKK_HC10_APPROVE);

			orderRelParam.put("MKK_HC_SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			orderRelParam.put("MKK_HC_SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			orderRelParam.put("MESSAGE_OID", messageOut.getAsString("MESSAGE_OID"));
			orderRelParam.put("MKK_HC_MSG_ID", messageOut.get("MESSAGE_ID").toString());
			orderRelParam.put("SENDER_REFERENCE", "");
			orderRelParam.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			orderRelParam.put("PURPOSE", DistressConstants.HC10_PURPOSE_APPROVE);
			orderRelParam.put("VERSION", KSPConstants.VERSION);
			orderRelParam.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
			orderRelParam.put("MKK_IS_TRANSACTION_BOUND", "N");

			String bildirimTarihi;
			String yil;
			String ay;
			String gun;

			// Get Order Related Information
			boolean kayitVar = false;
			int hcz_count = 0;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_SECIM").toString().equals("1")) {
					orderRelParam.put("ORDER_INDEX", hcz_count + 1);
					orderRelParam.put("MKK_HC_DIST_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_OID").toString());
					kayitVar = true;

					// Tarih DDMMYYYYhhmm formatında geiyor. Burada YYYMMDD
					// formatına dönüştürülüyor.
					if (inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_BILDIRIM_TARIHI") != null) {
						bildirimTarihi = inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_BILDIRIM_TARIHI").toString();
						yil = bildirimTarihi.substring(4, 8);
						ay = bildirimTarihi.substring(2, 4);
						gun = bildirimTarihi.substring(0, 2);
						bildirimTarihi = yil + ay + gun;
					}
					else
						bildirimTarihi = "";

					SP spInvestor = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
							.put("CRI_REG_NO", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_SICIL_NUMARASI").toString())
							.put("INV_STAT", "ALL"));

					SP tempSp = new SP();
					if (ServiceExecuter.execute(
							tempSp.setServiceName(MksServiceEnum.BANKRUPT_EXISTS_BANKRUPT_SUSPEND_INFO).put("REGISTRY_NO",
									inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_SICIL_NUMARASI").toString()))
							.get("EXISTS").toBoolean())
						throw new KSPException(ErrorConstants.HC059_errorCode, "");

					orderRelParam.put("MKK_HC_BILDIRIM_TARIHI", bildirimTarihi);
					orderRelParam.put("MKK_HC_ACIKLAMA", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_AÇIKLAMA").toString());
					orderRelParam.put("MKK_HC_INV_REG_NO", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_SICIL_NUMARASI").toString());
					orderRelParam.put("MKK_HC_INV_REG_NO_TABLE", 0, "REG_NO", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_SICIL_NUMARASI").toString());

					String tempRegNoOid = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
							.put("CRI_REG_NO", orderRelParam.getAsString("MKK_HC_INV_REG_NO_TABLE", 0, "REG_NO"))
							.put("INV_STAT", "ALL")).getAsString("INV_OID");
					orderRelParam.put("MKK_HC_INV_REG_NO_OID_TABLE", 0, "REG_NO_OID", tempRegNoOid);

					orderRelParam.put("MKK_HC_DOSYA_NUMARASI", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_DOSYA_NUMARASI").toString());
					orderRelParam.put("MKK_HC_ICRA_DAIRESI", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_ICRA_DAIRESI").toString());
					orderRelParam.put("MKK_HC_ALACAK_MIKTARI", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_ALACAK_TUTARI").toString());
					orderRelParam.put("MKK_HC_KARAR", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KARAR").toString());

					orderRelParam.put("MKK_HC_INV_FIRST_NAME", spInvestor.getAsString("FIRST_NAME"));
					orderRelParam.put("MKK_HC_INV_LAST_NAME", spInvestor.getAsString("LAST_NAME"));
					orderRelParam.put("MKK_HC_INV_TITLE", spInvestor.getAsString("TITLE"));

					DistressInformation distInfo = DistressUtil.getDistInfo(inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_OID").toString());

					orderRelParam.put("IS_AUTO_DIST", distInfo.getAutoDistress());

					CSBag detailBag = new CSBag();
					detailBag.put("MKK_HC_REFNO_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_OID").toString());
					detailBag = showDetailedEntryInformationInternal(detailBag, true);

					for (int j = 0; j < detailBag.getSize("MKK_HC_TABLO"); j++) {
						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_DIST_REF_NO", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_REFERANS_NUMARASI").toString());

						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_YATIRIMCI_ALT_HESAP",
								detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_ALT_HESAP").toString());
						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_ARACI_KURUM", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_ARACI_KURUM").toString());
						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_YATIRIMCI_HESAP",
								detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_HESAP_NUMARASI").toString());
						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_MIC", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_MIC").toString());
						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_ISIN", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_ISIN").toString());
						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_EK_TANIM", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_EK_TANIM").toString());
						orderRelParam.put("HCZ_TABLE", j, "MKK_HC_HACZE_ADET", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_HACZE_ADET").toString());
					} // end of for

					hcz_count++;
					try {
						orderRelParam.put("IS_AUTOMATIC_APPROVAL", "N");
						ServiceExecuter.execute(orderRelParam);
					}
					catch (KSPException e) {
						error = "\n" + error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
						continue;
					}
				}
			} // end of for

			if (!kayitVar)
				ExceptionHandler.throwCSException("Onay işlemi için tablodan kayıt seçilmelidir!");

			if (error.equals("")) {
				String userType = messageOut.get("SENDER_TYPE").toString();
				if (!userType.equals(KSPConstants.MKK_KULLANICISI))
					createSuccessScreenMessage(outBag, messageOut.getAsString("MESSAGE_ID"));
			}
			else {
				createSuccessScreenMessage(outBag, messageOut.getAsString("MESSAGE_ID"),
						"Mesajınız " + orderRelParam.getAsString("MKK_HC_MSG_ID") + " Referans Numarası ile Kaydedilmiştir" + "\n" + "Alınan Hatalar: " + "\n" + error);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of method approve

	/**
	 * MKK_HC10_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC10_CANCEL)
 public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		String error = "";

		try {
			int totalSize = inBag.getSize("MKK_HC_TABLO");

			DistressUtil.checkPrivilege(DistressConstants.HC10_PURPOSE_CANCEL, CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			SP spMessageOut = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC10_PURPOSE_CANCEL);

			orderRelParam.setServiceName(MksServiceEnum.MKK_HC10_CANCEL);

			orderRelParam.put("MKK_HC_SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			orderRelParam.put("MKK_HC_SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			orderRelParam.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			orderRelParam.put("MESSAGE_OID", spMessageOut.getAsString("MESSAGE_OID"));
			orderRelParam.put("MKK_HC_MSG_ID", spMessageOut.get("MESSAGE_ID").toString());
			orderRelParam.put("SENDER_REFERENCE", "");
			orderRelParam.put("PURPOSE", DistressConstants.HC10_PURPOSE_CANCEL);
			orderRelParam.put("VERSION", KSPConstants.VERSION);
			orderRelParam.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);

			// Get Order Related Information
			boolean kayitVar = false;
			int hcz_count = 0;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_SECIM").toString().equals("1")) {
					orderRelParam.put("ORDER_INDEX", hcz_count + 1);
					orderRelParam.put("MKK_HC_DIST_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_OID").toString());
					kayitVar = true;
					try {
						ServiceExecuter.execute(orderRelParam);
					}
					catch (KSPException e) {
						error = "\n" + error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
						continue;
					}
				}
				hcz_count++;

			} // end of for

			if (!kayitVar)
				ExceptionHandler.throwCSException("İptal işlemi için tablodan kayıt seçilmelidir!");

			if (error.equals("")) {
				String userType = spMessageOut.get("SENDER_TYPE").toString();
				if (!userType.equals(KSPConstants.MKK_KULLANICISI))
					createSuccessScreenMessage(outBag, spMessageOut.getAsString("MESSAGE_ID"));
			}
			else {
				createSuccessScreenMessage(outBag, spMessageOut.getAsString("MESSAGE_ID"),
						"Mesajınız " + orderRelParam.getAsString("MKK_HC_MSG_ID") + " Referans Numarası ile Kaydedilmiştir" + "\n" + "Alınan Hatalar: " + "\n" + error);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of method cancel

	private static boolean checkIsGoldenSecuritiesAndLessThenTransactionFactor(String isin, BigDecimal amount) throws KSPException, CSException {
		SP isinMicSP = DistressUtil.getIsinMicSP("", isin);
		if (isinMicSP.getSize("ISIN_MIC") > 0) {
			String isinMicOid = isinMicSP.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");
			String secTypeCode = isinMicSP.getAsString("ISIN_MIC", 0, "DET_CLASS_CODE");

			// Is IsinTransactionFactor record exists ?
			BigDecimal isinTransactionFactor = DistressUtil.getIsinTransactionFactor(isinMicOid);
			if (isinTransactionFactor.compareTo(BigDecimal.ZERO) > 0
			        && (secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_TAHVIL) || secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_KIRA_SERTIFIKASI))
			        && amount.compareTo(isinTransactionFactor) < 0) {

				ExceptionHandler.throwCSException("Altın türündeki kıymetler için " + isinTransactionFactor + " den düşük adet girişi yapılamaz.");
			}
		}
		else
			MkkLogger.log(MkkLevel.WARN, "checkIsGoldSecurityAndLessThenIsinTransactionFactor >> " + isin + " için tanımlı isinsMic bulunamadı!");

		return false;
	}
}
