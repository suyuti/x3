package tr.com.mkk.ksp.distress.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_CREDIT_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_EXPLANATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_FILENO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_INFO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_NOTICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_YATIRIMCI_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;

public class HC14AU extends AuroraScreenUI {

	/**
	 * MKK_HC14_FIND_PORTFOY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC14_FIND_PORTFOY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC14_FIND_PORTFOY)
 public static CSBag findPortfoy(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		int size = 0;
		try {
			SP tempSp = new SP();

			String intInsCode = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String invRegNo = inBag.get("MKK_HC_YATIRIMCI_SICIL").toString();

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			tempSp.put("CRI_REG_NO", invRegNo);
			tempSp.put("INV_STAT", "ALL");
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				ExceptionHandler.throwCSException("Sistemde Bu Sicil Numarasına ait Yatırımcı Bulunamadı");

			// MKK Üye Kodunu Girmeyebilir,Sadece Sicil Numarasına Bağlı Tüm
			// Aracı Kurumlardaki Hesapları ve İçeriğini Görür
			if (intInsCode.equals(KSPConstants.MKK_CODE)) {
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
				tempSp.put("CRI_REG_NO", invRegNo);
				tempSp.put("INV_STAT", "ALL");
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					size = 0;
					String accOid = null;
					String parnerPct = null;
					String jointAcc = null;
					SP subTemp = new SP();
					SP rtTemp = new SP();
					for (int i = 0; i < tempSp.getSize("LIST"); i++) {
						accOid = tempSp.get("LIST", i, "ACC_OID").toString();
						parnerPct = tempSp.get("LIST", i, "PARTNER_PCT").toString();
						jointAcc = tempSp.get("LIST", i, "JOINT_ACC").toString();

						// Hacizdeki Kıymetleri
						subTemp = new SP();
						subTemp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
						subTemp.put("MKK_HC_ACC_OID", accOid);
						subTemp = ServiceExecuter.execute(subTemp);
						if (!subTemp.isEmpty()) {
							for (int k = 0; k < subTemp.getSize("TABLE"); k++) {
								SP dlSp = DistressUtil
										.findHcListByOid(new SP().put("MKK_HC_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID")));
								if (dlSp.getAsString("MKK_HC_REFERENCE_NO").equals("")) {

									if (!subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toString().equals("0")) {
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_PARTNER_PCT", parnerPct);
										if (jointAcc.equals("I"))
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "TEKİL");
										else if (jointAcc.equals("J"))
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "MÜŞTEREK");

										rtTemp = new SP();
										rtTemp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
										rtTemp.put("ADD_DEF_OID", subTemp.get("TABLE", k, "MKK_HC_ADD_DEF_OID").toString());
										rtTemp = ServiceExecuter.execute(rtTemp);
										if (!rtTemp.isEmpty())
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", rtTemp.get("ADD_DEF_CODE").toString());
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

										// outBag.put("MKK_HC_TABLO",size,"MKK_HC_ARACI_KURUM",mbrId);
										// outBag.put("MKK_HC_TABLO",size,"MKK_HC_HESAP_NO",accNo);
										// outBag.put("MKK_HC_TABLO",size,"MKK_HC_ALT_HESAP",KSPConstants.HACZ);
										SP hcList = DistressUtil.findHcListByOid(new SP()
												.put("MKK_HC_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID")));
										String hcMbr = "", hcAccNo = "", hcSubAcc = "";
										SP mbrSp = ServiceExecuter.execute(new SP()
												.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
												.put("OID", hcList.getAsString("MKK_HC_FROM_MBR_OID")));
										hcMbr = mbrSp.getAsString("MBR_ID");

										SP accSp = ServiceExecuter.execute(new SP()
												.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
												.put("OID", hcList.getAsString("MKK_HC_ACC_OID")));
										hcAccNo = accSp.getAsString("ACC_NO");

										SP subAccSp = ServiceExecuter.execute(new SP()
												.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
												.put("subAccOid", hcList.getAsString("MKK_HC_SUB_ACC_OID")));
										hcSubAcc = subAccSp.getAsString("subAccCode");
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", hcMbr);
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", hcAccNo);
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", hcSubAcc);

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

										outBag.put("MKK_HC_TABLO", size, "MKK_HC_DIST_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID"));
										outBag.put("MKK_HC_TABLO", size, "MKK_HC_TYPE", true);

										if (!dlSp.getAsString("MKK_HC_REFERENCE_NO").equals(""))
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_REFERENCE_NO", dlSp.getAsString("MKK_HC_REFERENCE_NO"));

										size++;
									}
								}
							} // end of for
						} // end of if
					} // end of for
				}
			} // end of if
			else // ARACI KURUM
			{
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
				tempSp.put("CRI_REG_NO", invRegNo);
				tempSp.put("INV_STAT", "ALL");
				tempSp.put("MBR_ID", intInsCode);
				tempSp = ServiceExecuter.execute(tempSp);

				if (!tempSp.isEmpty()) {
					String accOid = null;
					String parnerPct = null;
					String jointAcc = null;
					SP subTemp = new SP();
					SP rtTemp = new SP();
					for (int i = 0; i < tempSp.getSize("LIST"); i++) {
						accOid = tempSp.get("LIST", i, "ACC_OID").toString();
						parnerPct = tempSp.get("LIST", i, "PARTNER_PCT").toString();
						jointAcc = tempSp.get("LIST", i, "JOINT_ACC").toString();

						// Hacizdeki Kıymetleri
						subTemp = new SP();
						subTemp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
						subTemp.put("MKK_HC_ACC_OID", accOid);
						subTemp = ServiceExecuter.execute(subTemp);
						if (!subTemp.isEmpty()) {
							for (int k = 0; k < subTemp.getSize("TABLE"); k++) {
								String sdrMbrOid = "", rcvMbrOid = "", rcvSubAcc = "";
								if (subTemp.existsKey("TABLE", k, "MKK_HC_PL_LIST_OID")
										&& !subTemp.getAsString("TABLE", k, "MKK_HC_PL_LIST_OID").equals("")) {
									SP plSp = new SP();
									plSp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
									plSp.put("PL_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_PL_LIST_OID"));
									plSp = ServiceExecuter.execute(plSp);
									sdrMbrOid = plSp.getAsString("SENDER_MEMBER");
									rcvMbrOid = plSp.getAsString("RCV_MEMBER");
									String rcvSubAccOid = plSp.getAsString("RCV_SUBACCOUNT");
									SP spTemp = new SP();
									spTemp.put("subAccOid", rcvSubAccOid);
									spTemp = DistressUtil.getSubAccountFromOid(spTemp);
									if (!spTemp.isEmpty()) {
										rcvSubAcc = spTemp.getAsString("subAccCode");
									}
								}
								SP dlSp = DistressUtil
										.findHcListByOid(new SP().put("MKK_HC_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID")));
								if (dlSp.getAsString("MKK_HC_REFERENCE_NO").equals("")) {
									if (!subTemp.existsKey("MKK_HC_PL_LIST_OID") ||
											(subTemp.existsKey("TABLE", k, "MKK_HC_PL_LIST_OID")
													&& (sdrMbrOid.equals(rcvMbrOid) || rcvSubAcc.equals("RHNV"))))
										if (!subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toString().equals("0")) {
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_PARTNER_PCT", parnerPct);
											if (jointAcc.equals("I"))
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "TEKİL");
											else if (jointAcc.equals("J"))
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", "MÜŞTEREK");

											rtTemp = new SP();
											rtTemp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
											rtTemp.put("ADD_DEF_OID", subTemp.get("TABLE", k, "MKK_HC_ADD_DEF_OID").toString());
											rtTemp = ServiceExecuter.execute(rtTemp);
											if (!rtTemp.isEmpty())
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", rtTemp.get("ADD_DEF_CODE").toString());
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

											// rtTemp = new SP();
											// rtTemp.setServiceName(ServiceNameEnum.Account.ACCOUNT_GET_ACCOUNT);
											// rtTemp.put("OID",accOid);
											// rtTemp =
											// ServiceExecuter.execute(rtTemp);
											// if(!rtTemp.isEmpty())
											// {
											// outBag.put("MKK_HC_TABLO",size,"MKK_HC_ARACI_KURUM",rtTemp.getAsString("MEMBER_ID"));
											// outBag.put("MKK_HC_TABLO",size,"MKK_HC_HESAP_NO",rtTemp.getAsString("ACC_NO"));
											// }
											//
											// outBag.put("MKK_HC_TABLO",size,"MKK_HC_ALT_HESAP",KSPConstants.HACZ);
											SP hcList = DistressUtil.findHcListByOid(new SP()
													.put("MKK_HC_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID")));
											String hcMbr = "", hcAccNo = "", hcSubAcc = "";
											SP mbrSp = ServiceExecuter.execute(new SP()
													.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
													.put("OID", hcList.getAsString("MKK_HC_FROM_MBR_OID")));
											hcMbr = mbrSp.getAsString("MBR_ID");

											SP accSp = ServiceExecuter.execute(new SP()
													.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
													.put("OID", hcList.getAsString("MKK_HC_ACC_OID")));
											hcAccNo = accSp.getAsString("ACC_NO");

											SP subAccSp = ServiceExecuter.execute(new SP()
													.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
													.put("subAccOid", hcList.getAsString("MKK_HC_SUB_ACC_OID")));
											hcSubAcc = subAccSp.getAsString("subAccCode");
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", hcMbr);
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", hcAccNo);
											outBag.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", hcSubAcc);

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
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_TARIHI",
														rtTemp.getAsString("SECPRICE_ORIGINAL_DATE"));

											if (subTemp.existsAndNotBlank("TABLE", k, "MKK_HC_LIST_OID")) {
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_DIST_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID"));
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_TYPE", true);

												if (!dlSp.getAsString("MKK_HC_REFERENCE_NO").equals(""))
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_REFERENCE_NO", dlSp.getAsString("MKK_HC_REFERENCE_NO"));
											}
											size++;
										}
								}
							} // end of for
						} // end of if
					}
				}
			} // end of else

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
	 * MKK_HC14_FIND_INV_RELATED_DIST_INFOS
	 * 
	 * @param bagin
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC14_FIND_INV_RELATED_DIST_INFOS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC14_FIND_INV_RELATED_DIST_INFOS)
	public static CSBag getInvRelatedDistInfos(CSBag bagin) throws CSException {
		CSBag bagout = new CSBag();
		try {
			String mbrId = bagin.get(PARAM_KEY_MKK_HC_KURUM).toString();
			SP invSp = DistressUtil.getInvestorByRegNo(bagin.get(PARAM_KEY_MKK_HC_YATIRIMCI_SICIL_NO).toString(), "ALL");
			SP distInfoSp = null;
			if (mbrId.equals(KSPConstants.MKK_CODE))
				distInfoSp = DistressUtil.getDistressInformationsByRegNoOid(invSp.getAsString(PARAM_KEY_INV_OID), "", false);
			else
				distInfoSp = DistressUtil.getDistressInformationsByRegNoOid(invSp.getAsString(PARAM_KEY_INV_OID), mbrId, false);
			
			String reason;
			for (int k = 0; k < distInfoSp.getSize(PARAM_KEY_DI_LIST); k++) {
				reason = DistressUtil.getDistReasonDesc(distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_REASON));

				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_OBJID              , distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_INFO_OID));
				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_REFNO         , distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_REFNO));
				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_OFFICE        , distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_OFFICE));
				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_FILENO        , distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_FILENO));
				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_NOTICE_DATE   , distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_NOTICE_DATE));
				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_REASON        , reason);
				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_CREDIT_AMOUNT , distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_CREDIT_AMOUNT));
				bagout.put(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_EXPLANATION   , distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_EXPLANATION));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return bagout;
	}

	/**
	 * MKK_HC14_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC14_PROCESS)
 public static CSBag processDagitim(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			SP temp = createMessage(inbag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC14_PURPOSE);
			if (temp.existsKey("XML"))
				temp.remove("XML");
			if (temp.existsKey("SIGN"))
				temp.remove("SIGN");
			SP user = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
					.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString()));
			if (!user.getAsString("USER_TYPE").equals("1")) {
				Query<?> query_M = session.createQuery("select di from DistressInformation di, Investor inv " +
						"where (di.distRemovalFlag = 'K' or di.distRemovalFlag is null) " +
						"and di.distressInvOid = inv.objid " +
						"and inv.registryNo = :registryNo " +
						"and di.usercode like 'MKK%' " +
						"and di.opStat in ('GR','ON') ");
				query_M.setParameter("registryNo", inbag.get("MKK_HC_YATIRIMCI_SICIL").toInteger());
				List list_M = query_M.list();
				if (list_M.size() > 0) {
					ExceptionHandler.throwCSException("Kullanıcı MKK kullanıcısı değilse, bu işlem gerçekleştirilemez. Hacizli kıymetlerin " +
							"dağıtımı için MKK'ya başvurulması gerekmektedir.");
				}
			}

			boolean sel = false;
			for (int i = 0; i < inbag.getSize("INPUT_TABLE"); i++) {
				if (inbag.get("INPUT_TABLE", i, "MKK_HC_CHECK").toString().equals("1")) {
					sel = true;
					temp.setServiceName(MksServiceEnum.MKK_HC14_PROCESS_HACIZ_BAKIYE_DAGITIM);
					temp.put("MKK_HC_DIST_LIST_OID", inbag.get("INPUT_TABLE", i, "MKK_HC_DIST_LIST_OID").toString());
					temp.put("MKK_HC_RT_LIST_OID", inbag.get("INPUT_TABLE", i, "MKK_HC_RT_LIST_OID").toString());
					temp.put("MKK_HC_ISIN", inbag.get("INPUT_TABLE", i, "MKK_HC_ISIN").toString());
					temp.put("MKK_HC_MIC", inbag.get("INPUT_TABLE", i, "MKK_HC_MIC").toString());
					temp.put("MKK_HC_EK_TANIM", inbag.get("INPUT_TABLE", i, "MKK_HC_EK_TANIM").toString());
					temp.put("MKK_HC_BAKIYE", inbag.get("INPUT_TABLE", i, "MKK_HC_BAKIYE").toString());

					for (int k = 0; k < inbag.getSize("DAGITIM_TABLE"); k++) {
						temp.put("DAGITIM", k, "OBJID_LIST", inbag.get("DAGITIM_TABLE", k, "OBJIDS").toString());
						temp.put("DAGITIM", k, "AMOUNT", inbag.get("DAGITIM_TABLE", k, "AMOUNT").toString());
					}

					ServiceExecuter.execute(temp);
				}
			}
			if (!sel)
				createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"), "Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir." + "\n" + "UYARI:"
						+ "\n" + "Haciz Bakiye Dağıtım işlevi için en az bir veri seçilmelidir.");
			else {
				createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outbag;
	}

}
