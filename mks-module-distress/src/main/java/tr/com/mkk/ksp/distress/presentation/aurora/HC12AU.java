package tr.com.mkk.ksp.distress.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_CREDIT_AMOUNT;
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
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FILE_NO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.HC12;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.distress.orm.DistressRemoveInformation;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class HC12AU extends AuroraScreenUI {
	private static final String CSV_DELIMITER = KSPConstants.CSV_DELIMITER_SEMICOLON;
	private static final String CSV_EXTENSION = ".csv";
	private static final String CSV_LINE_SEPARATOR = "\r\n";

	/**
	 * MKK_HC12_FIND_RELATED_DISTRESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC12_FIND_RELATED_DISTRESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC12_FIND_RELATED_DISTRESS)
 public static CSBag findFileNoRelatedDistress(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			createRemoteCallLog(inBag);
			final String INV_STAT_ALL = "ALL";

			session = HibernateUtil.getSession();

			String loginUser = inBag.get("LOGIN_USER").toString();
			String distInfoOid = inBag.existsBagKey("MKK_HC_DIST_INFO_OID") ? inBag.get("MKK_HC_DIST_INFO_OID").toString() : "";
			String regNo = inBag.get("MKK_HC_YATIRIMCI_SICIL_NO").toString();

			String csdAccount = null;
			String csdSubAcc = null;
			String amount = null;
			String rtOid = null;
			String accOid = null;
			String mbrOid = null;
			String secClassCode = null;
			String addDefCode = null;

			// login olan kullanıcı uye kodu oid'si bulunur
			String loginMbrIdOid = DistressUtil.call_ACCOUNT_GET_MEMBER(loginUser, "").getAsString("MBR_OID");

			// sicil objidsi çekilir.
			String regNoOid = DistressUtil.getInvestorByRegNo(regNo, INV_STAT_ALL).getAsString("INV_OID");

			// sicile ait tüm hesaplar çekilir.
			SP spAcc = DistressUtil.getAllAccountsSP(regNo);

			if (!spAcc.isEmpty()) {
				int size = 0;
				for (int i = 0; i < spAcc.getSize("LIST"); i++) {
					accOid = spAcc.get("LIST", i, "ACC_OID").toString();

					if (loginUser.equals(KSPConstants.MKK_CODE))
						mbrOid = spAcc.get("LIST", i, "MBR_OID").toString();
					else // üye ise sadece kendi uye sicil bakiyelerini
							// görebilecek
						mbrOid = loginMbrIdOid;

					Query<?> query = session.createQuery("select disList from   DistressList disList " +
							"where disList.fromMbrIdOid=:fromMbrIdOid " +
							"and disList.fromCsdAccIdOid=:fromCsdAccIdOid " +
							"and disList.invRegNoOid=:invRegNoOid " +
							"and disList.plListOid is null");

					query.setParameter("fromMbrIdOid", mbrOid);
					query.setParameter("fromCsdAccIdOid", accOid);
					query.setParameter("invRegNoOid", regNoOid);

					List list = query.list();
					DistressList disList = null;
					if (!list.isEmpty()) {
						for (int j = 0; j < list.size(); j++) {
							disList = (DistressList) list.get(j);

							// haciz gönderen üye çekilir.
							SP spMbr = DistressUtil.call_ACCOUNT_GET_MEMBER("", disList.getFromMbrIdOid());
							String fromMemberId = spMbr.getAsString("MBR_ID");

							if (loginUser.equals(KSPConstants.MKK_CODE) || fromMemberId.equals(KSPConstants.MKK_CODE)
									|| fromMemberId.equals(loginUser)) {

								// Haciz gönderen hesap çekilir.
								SP spCsdAcc = DistressUtil.getAccountSP(disList.getFromCsdAccIdOid());
								if (!spCsdAcc.isEmpty())
									csdAccount = spCsdAcc.get("ACC_NO").toString();

								// Haciz gönderen alt hesap çekilir.
								SP spSubAcc = DistressUtil.getSubAccountSP(disList.getFromSubAccIdOid());
								if (!spSubAcc.isEmpty())
									csdSubAcc = spSubAcc.get("subAccCode").toString();

								if (disList.getPlListOid() != null)
									rtOid = disList.getPlListOid();

								query = session.createQuery("select disBal from DistressBalance disBal " +
										"where disBal.distListOid = :distListOid");

								query.setParameter("distListOid", disList.getObjid());
								List listNext = query.list();
								if (!listNext.isEmpty()) {
									DistressBalance disBalance = null;
									for (int k = 0; k < listNext.size(); k++) {
										disBalance = (DistressBalance) listNext.get(k);

										if (!disBalance.getAmount().toString().equals("0")) {
											// isinmic kaydı çekilir.
											SP securitySp = DistressUtil.getIsinMicSP(disBalance.getIsinsMicOid());

											amount = disBalance.getAmount().toString();

											if (disList.getReferenceNo() == null || (disList.getReferenceNo() != null && (distInfoOid.equals("")
													? true : DistressUtil.isDistInfoRelatedToReference(distInfoOid, disList.getReferenceNo())))) {
												SP srcDetail = DistressUtil.getDistressListSourceDetail(disList);

												outBag.put("MKK_HC_TABLO", size, "MKK_HC_REFERENCE_NO",
														disList.getReferenceNo() != null ? disList.getReferenceNo().toString() : "");
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", srcDetail.getAsString("MEMBER_ID"));// fromMemberId);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", srcDetail.getAsString("MBR_ACC_NO"));// csdAccount);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", srcDetail.getAsString("SUB_ACC_CODE"));// csdSubAcc);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_ISIN", securitySp.getAsString("ISIN"));
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_MIC", securitySp.getAsString("MIC"));

												// Kıymet sınıfı çekilir.
												secClassCode = DistressUtil.getSecClassSP(securitySp.getAsString("ISIN"))
														.getAsString("SEC_CLASS_CODE");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) // fon
																												// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_FON", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_FON", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) // kiymet
																												// sinifi
																												// DIBS
																												// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_DIBS", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_DIBS", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) // kiymet
																																// sinifi
																																// OST
																																// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_OST", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_OST", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) // kiymet
																													// sinifi
																													// OST
																													// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VR", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VR", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) // kiymet
																												// sinifi
																												// OST
																												// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VDK", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VDK", "0");

												addDefCode = DistressUtil.getAddDefSP(disBalance.getSecAddDefOid()).getAsString("ADD_DEF_CODE");
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", addDefCode);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_HACIZLI_ADET", amount);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_LIST_OID", disList.getObjid());

												SP secPriceAndDateSp = DistressUtil.getIsinPriceAndDate(disBalance.getIsinsMicOid());
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_FIYATI",
														secPriceAndDateSp.getAsString("SECURITY_PRICE"));
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_TARIHI",
														secPriceAndDateSp.getAsString("SECPRICE_ORIGINAL_DATE"));

												size++;
											}
										}
									} // end of for
								} // enf if list.next()
							} // end of if loginUser
						} // end of inner for
					} // end of inner if

					csdAccount = null;
					csdSubAcc = null;
					amount = null;
					rtOid = null;

					// Rehin/Teminattan Haciz Edilen Bİlgiler
					query = session.createQuery("select disList " +
							"from DistressList disList, PlList pList " +
							"where pList.objid = disList.plListOid " +
							"and pList.accountBySdrAccIdOid = :accountBySdrAccIdOid ");
					query.setParameter("accountBySdrAccIdOid", accOid);
					list = query.list();
					if (!list.isEmpty()) {
						for (int j = 0; j < list.size(); j++) {
							disList = (DistressList) list.get(j);

							SP plSp = ServiceExecuter.execute(new SP()
									.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
									.put("PL_LIST_OID", disList.getPlListOid()));

							String rtRcvMember = DistressUtil.call_ACCOUNT_GET_MEMBER("", plSp.getAsString("RCV_MEMBER")).getAsString("MBR_ID");
							String rtSdrMember = DistressUtil.call_ACCOUNT_GET_MEMBER("", plSp.getAsString("SENDER_MEMBER")).getAsString("MBR_ID");

							// Gönderen Hesap
							SP spCsdAcc = DistressUtil.getAccountSP(plSp.getAsString("RCV_ACCOUNT"));
							if (!spCsdAcc.isEmpty())
								csdAccount = spCsdAcc.get("ACC_NO").toString();

							// Gönderen Alt Hesap
							SP spSubAcc = DistressUtil.getSubAccountSP(plSp.getAsString("RCV_SUBACCOUNT"));
							if (!spSubAcc.isEmpty())
								csdSubAcc = spSubAcc.get("subAccCode").toString();

							query = session.createQuery("select bal from DistressBalance bal " +
									"where bal.distListOid=:distListOid");

							query.setParameter("distListOid", disList.getObjid());
							List listNext = query.list();
							DistressBalance disBalance = null;
							if (!listNext.isEmpty()) {
								for (int k = 0; k < listNext.size(); k++) {
									disBalance = (DistressBalance) listNext.get(k);

									if (!disBalance.getAmount().toString().equals("0")) {

										SP securitySp = DistressUtil.getIsinMicSP(disBalance.getIsinsMicOid());

										amount = disBalance.getAmount().toString();

										if (loginUser.equals(KSPConstants.MKK_CODE) || rtSdrMember.equals(loginUser)) {
											if (disList.getReferenceNo() == null || (disList.getReferenceNo() != null && (distInfoOid.equals("")
													? true : DistressUtil.isDistInfoRelatedToReference(distInfoOid, disList.getReferenceNo())))) {
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_REFERENCE_NO",
														disList.getReferenceNo() != null ? disList.getReferenceNo().toString() : "");
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", rtRcvMember);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", csdAccount);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", csdSubAcc);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_ISIN", securitySp.getAsString("ISIN"));
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_MIC", securitySp.getAsString("MIC"));
												secClassCode = DistressUtil.getSecClassSP(securitySp.getAsString("ISIN"))
														.getAsString("SEC_CLASS_CODE");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) // fon
																												// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_FON", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_FON", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) // kiymet
																												// sinifi
																												// DIBS
																												// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_DIBS", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_DIBS", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) // kiymet
																																// sinifi
																																// OST
																																// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_OST", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_OST", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) // kiymet
																													// sinifi
																													// OST
																													// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VR", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VR", "0");

												if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) // kiymet
																												// sinifi
																												// OST
																												// ise
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VDK", "1");
												else
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_IS_VDK", "0");

												addDefCode = DistressUtil.getAddDefSP(disBalance.getSecAddDefOid()).getAsString("ADD_DEF_CODE");
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", addDefCode);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_HACIZLI_ADET", amount);
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_LIST_OID", disList.getObjid());

												rtOid = disList.getPlListOid();
												if (rtOid != null) {
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_LIST_OID", rtOid);
													outBag.put("MKK_HC_TABLO", size, "MKK_HC_RT_TYPE", true);
												}

												SP secPriceAndDateSp = DistressUtil.getIsinPriceAndDate(disBalance.getIsinsMicOid());
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_FIYATI",
														secPriceAndDateSp.getAsString("SECURITY_PRICE"));
												outBag.put("MKK_HC_TABLO", size, "MKK_HC_KIYMET_TARIHI",
														secPriceAndDateSp.getAsString("SECPRICE_ORIGINAL_DATE"));

												size++;
											}
										}
									}
								} // end of for
							} // end of if
						} // end of for
					} // end of if

					csdAccount = null;
					csdSubAcc = null;
					amount = null;
					rtOid = null;

				} // end of for
				if (size == 0)
					outBag.put("HC_MSG", "Bu hesaba ait hacizli kıymet bulunmamaktadır.");
				else
					outBag.put("HC_MSG", "");
			} // end of if
			else
				ExceptionHandler.throwCSException("Böyle Bir Yatırımcı Sistemde Tanımlı Değildir");

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}// end of method

	/**
	 * MKK_HC12_SHOW_REMOVE_INFORMATION
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC12_SHOW_REMOVE_INFORMATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC12_SHOW_REMOVE_INFORMATION)
 public static CSBag showDistressRemoveInformation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP memberSP = new SP();
		CSBag detailBag = new CSBag();
		String mbrCode = null;

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String mbrAccNo = inBag.existsBagKey("MBR_ACC_NO") ? inBag.get("MBR_ACC_NO").toString() : "";

			// login olan kullanıcı uye kodu oid'si bulunur
			memberSP = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("MEMBER_ID", senderMember));
			String mbrIdOid = memberSP.getAsString("MBR_OID");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			int paramIndex = 1;
			
			
			StringBuilder sqlStr = new StringBuilder();
			
			sqlStr.append("   select dis.dist_rmv_ref_no, dis.inv_reg_no_oid, dis.notice_date, dis.file_no, dis.executive_office,        ");
			sqlStr.append("          dis.rmv_reason_flag, dis.dist_rem_comment, dis.objid, dis.user_created, dis.mbr_usercode,           ");
			sqlStr.append("          dis.usercode_mbr_id_oid, aim.mbr_acc_no, m.mbr_id, sub.sub_acc_code, dis.dist_removal_flag,         ");
			sqlStr.append("          dis.dist_info_oid, info.mbr_usercode hcz_mbr_usercode, info.notice_date hcz_notice_date,            ");
			sqlStr.append("          info.file_no hcz_file_no, info.executive_office hcz_executive_office                                ");
			sqlStr.append("     from dist_rmv_infos dis, accs_in_mbrs aim, members m, sub_accounts sub, investors inv, dist_infos info   ");
			sqlStr.append("    where dis.op_stat               = ?                                                                       ");
			sqlStr.append("      and dis.credit_csd_acc_id_oid = aim.csd_acc_id_oid(+)                                                   ");
			sqlStr.append("      and dis.credit_mbr_oid        = m.objid(+)                                                              ");
			sqlStr.append("      and dis.credit_sub_acc_id_oid = sub.objid(+)                                                            ");
			sqlStr.append("      and dis.dist_info_oid         = info.objid                                                              ");
			sqlStr.append("      and dis.usercode_mbr_id_oid   = ?                                                                       ");
			sqlStr.append("      and inv.objid                 = dis.inv_reg_no_oid                                                      ");
			sqlStr.append("      and inv.record_status         = 'A'                                                                     ");
			sqlStr.append("      and exists (                                                                                            ");
			sqlStr.append("      	         select 1                                                                                    ");
			sqlStr.append("      	           from dist_transactions dt, dist_lists dl, accs_in_mbrs aim2                               ");
			sqlStr.append("      	          where dt.related_ref_oid = info.objid                                                      ");
			sqlStr.append("      	            and dt.dist_list_oid = dl.objid                                                          ");
			sqlStr.append("      	            and dl.from_csd_acc_id_oid = aim2.csd_acc_id_oid                                         ");
			
			if(!mbrAccNo.isEmpty())
				sqlStr.append("                 and aim2.mbr_acc_no = ?                                                                  ");
			
			sqlStr.append("                  )                                                                                           ");
			sqlStr.append(" order by inv.first_name, inv.last_name, inv.title, dis.executive_office, dis.file_no, dis.rmv_reason_flag,   ");
			sqlStr.append("          dis.dist_rem_comment, dis.notice_date                                                               ");

			pstmt = conn.prepareStatement(sqlStr.toString());
			pstmt.setString(paramIndex++, "GR");
			pstmt.setString(paramIndex++, mbrIdOid);
			
			if(!mbrAccNo.isEmpty())
				pstmt.setString(paramIndex++, mbrAccNo);
			
			result = pstmt.executeQuery();

			int size = 0;
			BigDecimal toplamHacizTutari;

			while (result.next()) {
				memberSP = new SP();
				memberSP = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
						.put("OID", result.getString("usercode_mbr_id_oid")));
				mbrCode = memberSP.getAsString("MBR_ID");

				if (mbrCode.equals(senderMember)) {
					// Toplam Haciz Tutarını hesaplamak için detay
					// bilgilerindeki(DIST_TRANSACTIONS tablosu içindeki)
					// trlamountlar toplanır
					detailBag.clear();

					detailBag = HC12.getDetailedRemoveInformationInternal(result.getString("OBJID"), true);

					toplamHacizTutari = new BigDecimal(0);
					for (int j = 0; j < detailBag.getSize("MKK_HC_TABLO"); j++) {
						if (detailBag.existsBagKey("MKK_HC_TABLO", j, "MKK_HCZ_TRL_ADET") &&
								!detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_TRL_ADET").toString().equals(""))
							toplamHacizTutari = toplamHacizTutari.add(
									detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_TRL_ADET").toBigDecimal());
					}
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_TRL_TUTARI", toplamHacizTutari.setScale(2, BigDecimal.ROUND_HALF_UP).toString());

					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_REFERANS_NUMARASI", result.getString("DIST_RMV_REF_NO"));

					SP tempSp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
							.put("OID", result.getString("INV_REG_NO_OID"))
							.put("INV_STAT", ""));
					if (!tempSp.isEmpty()) {
						outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_SICIL_NUMARASI", tempSp.get("REG_NO").toString());
						outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_ADI", tempSp.get("FIRST_NAME").toString());
						outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_SOYADI", tempSp.get("LAST_NAME").toString());
						outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_UNVANI", tempSp.get("TITLE").toString());
					}
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_ISLEMINI_YAPAN_KULLANICI", result.getString("HCZ_MBR_USERCODE"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_BILDIRIM_TARIHI", MKKDateTimeUtil.formatAsDateWithHourMinute((java.util.Date) result.getTimestamp("HCZ_NOTICE_DATE")));
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_DOSYA_NO", result.getString("HCZ_FILE_NO"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_BILDIREN_KURUM", result.getString("HCZ_EXECUTIVE_OFFICE"));

					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_BILDIRIM_TARIHI",
							MKKDateTimeUtil.formatAsDateWithHourMinute((java.util.Date) result.getTimestamp("NOTICE_DATE")));
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_DOSYA_NUMARASI", result.getString("FILE_NO"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_ICRA_DAIRESI", result.getString("EXECUTIVE_OFFICE"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_KALDIRMA_NEDENI", result.getString("RMV_REASON_FLAG"));
					if (result.getObject("DIST_REM_COMMENT") != null)
						outBag.put("MKK_HC_TABLO", size, "MKK_HCZ_KLR_ACIKLAMA", result.getString("DIST_REM_COMMENT"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HC_REM_DIST_OID", result.getString("OBJID"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HC_KLR_TRANS_MBR_ID", result.getString("MBR_ID"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HC_KLR_TRANS_ACC_NO", result.getString("MBR_ACC_NO"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HC_KLR_TRANS_SUB_ACC_NO", result.getString("SUB_ACC_CODE"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HC_DIST_REMOVAL_FLAG", result.getString("DIST_REMOVAL_FLAG"));
					outBag.put("MKK_HC_TABLO", size, "MKK_HC_DIST_INFO_OID", result.getString("DIST_INFO_OID"));

					size++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return outBag;
	}// end of method

	/**
	 * MKK_HC12_DETAILED_INFORMATION
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC12_DETAILED_INFORMATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC12_DETAILED_INFORMATION)
 public static CSBag showDetailedRemoveInformation(CSBag inBag) throws CSException {
		try {
			return HC12.getDetailedRemoveInformation(inBag.get("MKK_HC_REM_DIST_OID").toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	private static boolean checkTable(CSBag inBag) throws CSException {
		for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
			if (inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_MIC")) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC") != null &&
						!inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString().equals("")) {
					return true;
				}
			}
		}
		return false;
	}

	private static boolean checkBalance(CSBag inBag, boolean isTableEmpty) throws CSException {
		if (!isTableEmpty) {
			for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
				if (inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET") &&
						inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_MIC")) {
					if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")
							&& inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET") != null &&
							inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal().compareTo(new BigDecimal(0)) > 0 &&
							(inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC") != null
									&& !inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString().equals(""))) {
						return true;
					}
				}

			}
		}
		else {
			for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
				if (inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET")) {
					if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")
							&& inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET") != null &&
							inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {
						ExceptionHandler.throwCSException("Boş Tabloya Bakiye Girilemez!!!");
					}
				}
			}
			return true;
		}
		return false;
	}

	/**
	 * MKK_HC12_FIND_INV_RELATED_DIST_INFOS
	 * 
	 * @param bagin
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC12_FIND_INV_RELATED_DIST_INFOS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC12_FIND_INV_RELATED_DIST_INFOS)
	public static CSBag getInvRelatedDistInfos(CSBag bagin) throws CSException {
		CSBag bagout = new CSBag();
		try {
			String mbrId = bagin.get(PARAM_KEY_MKK_HC_KURUM).toString();
			SP invSp = DistressUtil.getInvestorByRegNo(bagin.get(PARAM_KEY_MKK_HC_YATIRIMCI_SICIL_NO).toString(), "ALL");
			SP distInfoSp;
			if (invSp.existsAndNotBlank(PARAM_KEY_INV_OID)) {
				if (mbrId.equals(KSPConstants.MKK_CODE))
					distInfoSp = DistressUtil.getDistressInformationsByRegNoOid(invSp.getAsString(PARAM_KEY_INV_OID), "", true);
				else
					distInfoSp = DistressUtil.getDistressInformationsByRegNoOid(invSp.getAsString(PARAM_KEY_INV_OID), mbrId, true);
				
				String reason;
				for (int k = 0; k < distInfoSp.getSize(PARAM_KEY_DI_LIST); k++) {
					reason = DistressUtil.getDistReasonDesc(distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_REASON));

					bagout.put(PARAM_KEY_DI_LIST, k, 0, distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_INFO_OID));
					bagout.put(PARAM_KEY_DI_LIST, k, 1, distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_REFNO) + " - " +
							distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_NOTICE_DATE) + " - " +
							distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_OFFICE) + " - " +
							distInfoSp.getAsString(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_FILENO) + " - " +
							reason + " - " +
							distInfoSp.get(PARAM_KEY_DI_LIST, k, PARAM_KEY_DIST_CREDIT_AMOUNT).toBigDecimal().setScale(2).toString());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return bagout;
	}

	/**
	 * MKK_HC12_SAVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC12_SAVE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC12_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		SP tempSp = new SP();
		String error = "";
		boolean approveAccess = false;

		try {
			session = HibernateUtil.getSession();
			String invRegNo = inBag.get("MKK_HC_INV_REG_NO").toString();
			String noticeDate = inBag.get("MKK_HC_BILDIRIM_TARIHI").toString();
			String fileNo = inBag.get("MKK_HC_DOSYA_NUMARASI").toString();
			String executiveOffice = inBag.get("MKK_HC_ICRA_DAIRESI").toString();
			String explanation = inBag.get("MKK_HC_ACIKLAMA").toString();
			String reason = inBag.get("MKK_HC_NEDEN").toString();
			boolean isSecTrans = inBag.get("MKK_HC_KIYMET_GONDERIMI").toBoolean();
			String munfInvRegNo = inBag.get("MKK_HC_MUNF_INV_REG_NO").toString();
			String sendToMember = null;
			String sendToAccount = null;
			String sendToSubAccount = null;
			String loginMember = inBag.get("MKK_LOGIN_MEMBER").toString();

			String distInfoOid = inBag.get("MKK_HC_DIST_INFO_OID").toString();

			if (!inBag.get("MKK_HC_KIYM_GOND_UYE").toString().equals(""))
				sendToMember = inBag.get("MKK_HC_KIYM_GOND_UYE").toString();

			if (!inBag.get("MKK_HC_KIYM_GOND_HESAP").toString().equals(""))
				sendToAccount = inBag.get("MKK_HC_KIYM_GOND_HESAP").toString();

			if (!inBag.get("MKK_HC_KIYM_GOND_ALT_HESAP").toString().equals(""))
				sendToSubAccount = inBag.get("MKK_HC_KIYM_GOND_ALT_HESAP").toString();

			int size = inBag.getSize("MKK_HC_TABLO");

			// decision güncellemesi
			if (reason.equals("0")) {
				reason = "P";
			}
			else if (reason.equals("1")) {
				reason = "C";
			}
			else if (reason.equals("2")) {
				reason = "A";
			}

			boolean needModify = false;
			boolean isTableEmpty = true;
			for (int i = 0; i < size; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
					isTableEmpty = false;
					if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_REFERENCE_NO").toString().equals(""))
						needModify = true;
				}
			}

			if (isTableEmpty)
				ExceptionHandler.throwCSException("En az bir kayıt seçili olmalıdır!!!");

			if (needModify) {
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
					query_M.setParameter("registryNo", Integer.parseInt(invRegNo));
					List list_M = query_M.list();
					if (list_M.size() > 0)
						outBag.put("DAGITIM_PERMISSION", "F");
					else
						outBag.put("DAGITIM_PERMISSION", "T");
				}
				else
					outBag.put("DAGITIM_PERMISSION", "F");
			}
			else {
				isTableEmpty = !checkTable(inBag);
				boolean checkBal = checkBalance(inBag, isTableEmpty);

				if (!checkBal)
					ExceptionHandler.throwCSException("Haciz kaldırılacak adet sıfırdan büyük olmalıdır !!!");

				DistressUtil.checkPrivilege(DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY,
						CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
						CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

				SP message = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY);

				tempSp.put("MSG_ID", message.getAsString("MESSAGE_ID"));
				tempSp.put("MESSAGE_OID", message.getAsString("MESSAGE_OID"));
				tempSp.put("MKK_HC_BILDIRIM_TARIHI", noticeDate);
				tempSp.put("MKK_HC_DOSYA_NUMARASI", fileNo);
				tempSp.put("MKK_HC_ICRA_DAIRESI", executiveOffice);
				tempSp.put("MKK_HC_ACIKLAMA", explanation);
				tempSp.put("MKK_HC_NEDEN", reason);
				tempSp.put("MKK_HC_KARAR", reason);
				tempSp.put("MKK_HC_INV_REG_NO", invRegNo);
				tempSp.put("MKK_HC_MUNF_INV_REG_NO", munfInvRegNo);
				if (sendToMember != null)
					tempSp.put("MKK_HC_KIYM_GOND_UYE", sendToMember);
				if (sendToAccount != null)
					tempSp.put("MKK_HC_KIYM_GOND_HESAP", sendToAccount);
				if (sendToSubAccount != null)
					tempSp.put("MKK_HC_KIYM_GOND_ALT_HESAP", sendToSubAccount);
				tempSp.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				tempSp.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
				tempSp.put("MKK_SENDER_REFERENCE", "");
				tempSp.put("SENDER_REFERENCE", "");
				tempSp.put("PURPOSE", DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY);
				tempSp.put("VERSION", KSPConstants.VERSION);
				tempSp.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
				tempSp.put("MKK_LOGIN_MEMBER", loginMember);

				tempSp.put("DIST_INFO_OID", distInfoOid);

				DistressInformation distInfo = DistressUtil.getDistInfo(distInfoOid);
				tempSp.put("DIST_RMV_TYPE", distInfo.getDistType());

				String distInfoUserCodeMbrId = (session.get(Member.class, distInfo.getUsercodeMbrIdOid())).getMbrId();
				if (distInfo.getReason().equals(DistressConstants.HESABA_TEDBIR) && distInfoUserCodeMbrId.equals(KSPConstants.MKK_CODE)
						&& !loginMember.equals(KSPConstants.MKK_CODE))
					ExceptionHandler
							.throwCSException("MKK tarafindan uygulanan Haciz türü hesaba tedbir ise, üye kullanicilari tarafindan kaldirilamaz..");
				/**
				 * Haciz kaldırma işleminin kısmi yoksa tamamı mı olduğu belirlenir.
				 */
				
				tempSp.put("DIST_RMV_FLAG", getDistRmvFlag(inBag, distInfo.getFileNo(), DistressUtil.getInvestorByRegNo(invRegNo).getObjid(), reason));
				
				SP spRmvOut = HC12.createDistRmvInfo(tempSp);
				tempSp.put("MKK_HC_RMV_OID", spRmvOut.getAsString("MKK_HC_RMV_OID"));
				tempSp.put("MKK_HC_DIST_REF_NO", spRmvOut.get("MKK_HC_DIST_REF_NO").toString());

				SP invSp = DistressUtil.getInvestorByOid(spRmvOut.get("MKK_HC_INV_REG_NO_OID").toString(), "ALL");
				tempSp.put("MKK_HC_INV_FIRST_NAME", invSp.getAsString("FIRST_NAME"));
				tempSp.put("MKK_HC_INV_LAST_NAME", invSp.getAsString("LAST_NAME"));
				tempSp.put("MKK_HC_INV_TITLE", invSp.getAsString("TITLE"));

				List distInfoList = null;
				ArrayList<DistressInfoRelation> infoList = null;
				String senderMbr = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
				if (reason.equals("P")) {
					for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
						if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
							DistressList distList = session.get(DistressList.class,
									inBag.get("MKK_HC_TABLO", i, "MKK_HC_LIST_OID").toString());
							distInfoList = DistressUtil.findRefRelatedDistInfos(distList.getReferenceNo());
							infoList = new ArrayList<DistressInfoRelation>();
							for (int k = 0; k < distInfoList.size(); k++) {
								DistressInfoRelation dir = (DistressInfoRelation) distInfoList.get(k);
								if (!dir.getDistInfo().getObjid().equals(distInfoOid))
									infoList.add(dir);
							}
							if (!senderMbr.equals(KSPConstants.MKK_CODE) && reason.equals("P") && infoList.size() > 0) {
								// ------------------------------------------------------------------------------------------------------------
								// Üyenin yaptığı satış amaçlı kaldırma
								// işlemleri için MKK iştiraklı haciz olduğu
								// zaman HC060 hatası verilir
								// ------------------------------------------------------------------------------------------------------------
								boolean hasMKKrelatedDistress = false;
								for (int m = 0; m < infoList.size(); m++) {
									DistressInfoRelation dir = infoList.get(m);
									SP mbrSP = DistressUtil.call_ACCOUNT_GET_MEMBER("", dir.getDistInfo().getUsercodeMbrIdOid());
									String mbrId = mbrSP.getAsString("MBR_ID");
									if (KSPConstants.MKK_CODE.equals(mbrId)
											&& dir.getDistInfo().getReason().equals(DistressConstants.HESABA_TEDBIR)) {
										hasMKKrelatedDistress = true;
										break;
									}
								}

								if (hasMKKrelatedDistress)
									throw new KSPException(ErrorConstants.HC060_errorCode,
											"MKK iştirakı olduğundan dolayı satış amaçlı haciz kaldirma yapılamaz");
							}
						}
					}
				}

				tempSp.setServiceName(MksServiceEnum.MKK_HC12_CREATE_DISTRESS_REMOVE_ENTRY);
				boolean sel = false;
				int disCount = 0;
				for (int i = 0; i < size; i++) {
					if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
						sel = true;

						DistressList distList = session.get(DistressList.class,
								inBag.get("MKK_HC_TABLO", i, "MKK_HC_LIST_OID").toString());
						tempSp.put("REFERENCE_NO", distList.getReferenceNo());

						distInfoList = DistressUtil.findRefRelatedDistInfos(distList.getReferenceNo());
						infoList = new ArrayList<DistressInfoRelation>();
						for (int k = 0; k < distInfoList.size(); k++) {
							DistressInfoRelation dir = (DistressInfoRelation) distInfoList.get(k);
							if (!dir.getDistInfo().getObjid().equals(distInfoOid))
								infoList.add(dir);
						}
						if (isSecTrans && infoList.size() > 0 && !reason.equals("P")) {
							// ------------------------------------------------------------------------------------------------------------
							// Kıymet gönderimi 'Y' secili ve uyenin yaptığı
							// kaldırma işlemleri iştiraklı haciz olduğu zaman
							// HC044 hatası verilir
							// ------------------------------------------------------------------------------------------------------------
							throw new KSPException(ErrorConstants.HC044_errorCode,
									"İştirakli hacizler için, 'satış amaçlı' olmayan haciz kaldırma işlemi kıymet gönderimi seçilerek yapılamaz.");
						}

						if (!(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toString().equals("0") ||
								inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toString().equals("0.000"))) {
							if ((inBag.get("MKK_HC_TABLO", i, "MKK_HC_IS_DIBS").toString().equals("1")
									|| inBag.get("MKK_HC_TABLO", i, "MKK_HC_IS_OST").toString().equals("1"))
									&& DistressUtil.hasScale(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal()))
								throw new KSPException(ErrorConstants.HC010_errorCode,
										"Kiymet sinifi DIBS veya OST ise, Haciz kaldirilacak adet küsuratli olamaz.");

							if ((inBag.get("MKK_HC_TABLO", i, "MKK_HC_IS_FON").toString().equals("1")
									|| inBag.get("MKK_HC_TABLO", i, "MKK_HC_IS_VR").toString().equals("1")
									|| inBag.get("MKK_HC_TABLO", i, "MKK_HC_IS_VDK").toString().equals("1"))
									&& !DistressUtil.hasScale(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZLI_ADET").toBigDecimal())
									&& DistressUtil.hasScale(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal()))
								throw new KSPException(ErrorConstants.HC011_errorCode,
										"Kiymet sinifi FON ve hacizli adet tamsayı ise, Haciz kaldirilacak adet küsuratli olamaz.");

							if (DistressUtil
									.controlIsinCrossList(DistressUtil.getIsinMicOid(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString(),
											inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString()))
									&& DistressUtil
											.hasScale(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal().setScale(3)))
								throw new KSPException(ErrorConstants.KT143_errorCode,
										"Kiymet sinifi DIBS veya OST ise, Haciz girilecek adet küsuratli olamaz.");

							tempSp.put("ORDER_INDEX", disCount + 1);
							tempSp.put("MKK_HC_ARACI_KURUM", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString());
							tempSp.put("MKK_HC_YATIRIMCI_HESAP", inBag.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString());
							tempSp.put("MKK_HC_YATIRIMCI_ALT_HESAP", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP").toString());
							tempSp.put("MKK_HC_MIC", inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString());
							tempSp.put("MKK_HC_ISIN", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString());
							tempSp.put("MKK_HC_EK_TANIM", inBag.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString());
							tempSp.put("MKK_HC_HACIZ_KALDIRILACAK_ADET", inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toString());
							tempSp.put("MKK_HC_LIST_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_LIST_OID").toString());
							tempSp.put("MKK_HC_IS_FON", inBag.get("MKK_HC_TABLO", i, "MKK_HC_IS_FON").toString());
							tempSp.put("MKK_HC_KIYMET_GONDERIMI", isSecTrans);

							MkkLogger.log(MkkLevel.INFO, "Kıymet gönderimi : " + isSecTrans);

							disCount++;
							try {
								ServiceExecuter.execute(tempSp);
							}
							catch (KSPException e) {
								error = "\n" + error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
								createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), "Alınan Hatalar: " + "\n" + error + "\n");
								throw e;
							}
						} // end of if
					}
				} // end of for

				if (!isTableEmpty && !sel) {
					ExceptionHandler.throwCSException("Haciz Kaldırma İşlevi için en az bir veri seçilmelidir.");
				}

				try {
					// Yetki kontrol ediliyor. Yetkisi yok ise catch bloğuna
					// düşeceğinden approveAccess=false olarak kalıyor.
					DistressUtil.checkPrivilege(DistressConstants.HC12_PURPOSE_APPROVE,
							CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
							CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
					approveAccess = true;
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, e);
				}

				if (approveAccess) {
					SP approveSp = new SP();
					approveSp.setServiceName(MksServiceEnum.MKK_HC12_APPROVE);

					approveSp.put("MKK_HC_SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
					approveSp.put("MKK_HC_SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
					approveSp.put("MESSAGE_OID", message.getAsString("MESSAGE_OID"));
					approveSp.put("MKK_HC_MSG_ID", message.get("MESSAGE_ID").toString());
					approveSp.put("SENDER_REFERENCE", "");
					approveSp.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
					approveSp.put("PURPOSE", DistressConstants.HC12_PURPOSE_APPROVE);
					approveSp.put("VERSION", KSPConstants.VERSION);
					approveSp.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
					approveSp.put("MKK_IS_TRANSACTION_BOUND", "Y");
					approveSp.put("MKK_HC_INV_REG_NO", invRegNo);
					approveSp.put("MKK_LOGIN_MEMBER", loginMember);

					SP appInvSp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
							.put("OID", spRmvOut.get("MKK_HC_INV_REG_NO_OID").toString())
							.put("INV_STAT", "ALL"));
					approveSp.put("MKK_HC_INV_FIRST_NAME", appInvSp.getAsString("FIRST_NAME"));
					approveSp.put("MKK_HC_INV_LAST_NAME", appInvSp.getAsString("LAST_NAME"));
					approveSp.put("MKK_HC_INV_TITLE", appInvSp.getAsString("TITLE"));

					approveSp.put("MKK_HC_BILDIRIM_TARIHI", noticeDate);
					approveSp.put("MKK_HC_DOSYA_NUMARASI", fileNo);
					approveSp.put("MKK_HC_ICRA_DAIRESI", executiveOffice);
					approveSp.put("MKK_HC_NEDEN", reason);
					approveSp.put("MKK_HC_KARAR", reason);
					approveSp.put("MKK_HC_ACIKLAMA", explanation);
					approveSp.put("MKK_HC_INV_REG_NO", invRegNo);
					approveSp.put("MKK_SENDER_REFERENCE", "");
					approveSp.put("MKK_HC_KIYMET_GONDERIMI", inBag.get("MKK_HC_KIYMET_GONDERIMI").toString());
					approveSp.put("DIST_INFO_OID", inBag.get("MKK_HC_DIST_INFO_OID").toString());
					approveSp.put("MKK_HCZ_KLR_REFERANS_NUMARASI", spRmvOut.get("MKK_HCZ_KLR_REFERANS_NUMARASI").toString());

					boolean appSel = false;
					int hcz_table_index = 0;
					for (int i = 0; i < size; i++) {
						if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1")) {
							if (!(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toString().equals("0") ||
									inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toString().equals("0.000"))) {
								appSel = true;
								approveSp.put("ORDER_INDEX", hcz_table_index + 1);

								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_DIST_REF_NO", spRmvOut.get("MKK_HC_DIST_REF_NO").toString());
								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_ARACI_KURUM",
										inBag.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString());
								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_YATIRIMCI_HESAP",
										inBag.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString());
								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_YATIRIMCI_ALT_HESAP",
										inBag.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP").toString());
								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_MIC", inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString());
								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_ISIN", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString());
								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_EK_TANIM",
										inBag.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString());
								approveSp.put("HCZ_TABLE", hcz_table_index, "MKK_HC_HACZE_ADET",
										inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toString());
								hcz_table_index++;
							}
						}
					} // end of for
					try {
						if (!isTableEmpty && sel) { // bakiyesiz haciz degilse
							// Otomatik onay olup olmadığını belirleyen anahtar
							// (Y=YES)
							approveSp.put("IS_AUTOMATIC_APPROVAL", "Y");
							ServiceExecuter.execute(approveSp);
						}
					}
					catch (KSPException e) {
						error = "\n" + error.trim() + "Emir :" + 1 + "," + "Error Reason : " + e.getMessage() + ",";
						createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), "Alınan Hatalar: " + "\n" + error + "\n");
						throw e;
					}
					if (!appSel) { // bakiyesiz haciz ise
						String refNo = spRmvOut.get("MKK_HCZ_KLR_REFERANS_NUMARASI").toString();
						Query<?> query = session.createQuery("select disRem from DistressRemoveInformation disRem " +
								"where disRem.refNo=:refNo");
						query.setParameter("refNo", new BigDecimal(refNo));
						List list = query.list();
						DistressRemoveInformation disRemInf = null;
						if (!list.isEmpty()) {
							disRemInf = (DistressRemoveInformation) list.get(0);
							// Update edilecek kayıt, birbirini ezme durumunu
							// engellemek için kilitlenir.
							try {
								session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disRemInf);
								session.refresh(disRemInf);
							}
							catch (HibernateException e) {
								throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
							}

							if (!disRemInf.getOpStat().equals("GR"))
								throw new KSPException(ErrorConstants.TM143_errorCode);
							disRemInf.setOpStat("ON");
							session.update(disRemInf);
							session.flush();
						}
					}
				}

				if (error.equals("")) {
					boolean hasDividend = checkAndReportBlockedDividend(inBag);
					if (hasDividend)
						createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), "Hesap sahibinin blokeli temettü alacağı vardır.");
					else {
						createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"));
					}
				}
				else {
					createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), "Alınan Hatalar: " + "\n" + error);
				}
				outBag.put("IS_SUCCESSFUL", "TRUE"); // ekrana islemin basariyla
														// tamamlandigini
														// bildirir.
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
	 * MKK_HC12_APPROVE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC12_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			DistressUtil.checkPrivilege(DistressConstants.HC12_PURPOSE_APPROVE,
					CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			SP message = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC12_PURPOSE_APPROVE);

			outBag = HC12.approveDistressRemoval(inBag, message);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_HC12_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC12_CANCEL)
 public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam;
		String error = "";
		String loginMember = inBag.get("MKK_LOGIN_MEMBER").toString();

		try {
			int totalSize = inBag.getSize("MKK_HC_TABLO");
			boolean check = true;
			boolean kayitVar = false;

			for (int i = 0; i < totalSize; i++) {
				if (inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_MIC") && inBag.existsBagKey("MKK_HC_TABLO", i, "MKK_HC_HACZE_ADET")) {
					if ((inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC") == null ||
							inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString().equals("")) &&
							(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET") != null &&
									inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal().compareTo(new BigDecimal(0)) > 0)) {
						check = false;
						break;
					}
				}
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_SECIM").toString().equals("1"))
					kayitVar = true;

			}

			if (!check)
				ExceptionHandler.throwCSException("Boş Tabloya Bakiye girişi yapılamaz!!!");

			if (!kayitVar)
				ExceptionHandler.throwCSException("İptal işlemi için tablodan kayıt seçilmelidir!");

			DistressUtil.checkPrivilege(DistressConstants.HC12_PURPOSE_CANCEL, CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(),
					CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			orderRelParam = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC12_PURPOSE_CANCEL);

			orderRelParam.setServiceName(MksServiceEnum.MKK_HC12_CANCEL);
			orderRelParam.put("MKK_HC_SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			orderRelParam.put("MKK_HC_SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			orderRelParam.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			orderRelParam.put("MKK_HC_MSG_ID", orderRelParam.get("MESSAGE_ID").toString());
			orderRelParam.put("MKK_LOGIN_MEMBER", loginMember);

			// Get Order Related Information
			int can_count = 0;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_SECIM").toString().equals("1")) {
					orderRelParam.put("ORDER_INDEX", can_count + 1);
					orderRelParam.put("MKK_HCZ_KLR_REFERANS_NUMARASI", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_REFERANS_NUMARASI").toString());
					can_count++;
					try {
						ServiceExecuter.executeInNewTx(orderRelParam);
					}
					catch (KSPException e) {
						error = "\n" + error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
						continue;
					}
				}
			}
			if (error.equals("")) {
				String userType = orderRelParam.get("SENDER_TYPE").toString();
				if (!userType.equals(KSPConstants.MKK_KULLANICISI))
					createSuccessScreenMessage(outBag, orderRelParam.getAsString("MESSAGE_ID"));
			}
			else {
				createSuccessScreenMessage(outBag, orderRelParam.getAsString("MESSAGE_ID"), "Mesajınız " + orderRelParam.getAsString("MKK_HC_MSG_ID") + " Referans Numarası ile Kaydedilmiştir" + "\n"
						+ "Alınan Hatalar: " + "\n" + error);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of method cancel

	/**
	 * HC12_HAS_OFFFICIAL_AUCTION_PRINT_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.HC12_HAS_OFFFICIAL_AUCTION_PRINT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_HC12_HAS_OFFFICIAL_AUCTION_PRINT_LIST)
	public static CSBag hasOfficialAuctionPrintList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			outBag.put("HAS_OAP", false);

			String distInfoOid = inBag.get("DIST_INFO_OID").toString();
			String userOid = CSSession.getSession().getSessionParameter("CORE_USEROID").toString();
			String userType = DistressUtil.getUserSP(userOid).getAsString("USER_TYPE");
			if (KSPConstants.MKK_KULLANICISI.equals(userType))
				return outBag.put("HAS_OAP", DistressUtil.getOfficialActuonPrint(distInfoOid) != null);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static String createFileName(String userName, String regNo) {
		String fileName = "";
		fileName = new MKKDateTime(true).toDateString() + "_" + userName + "_" + new MKKDateTime(false).toTimeString() + "_" + regNo + "_" + "TEMETTU" + CSV_EXTENSION;
		return fileName;
	}

	public static boolean checkAndReportBlockedDividend(CSBag inBag) throws KSPException, CSException {
		boolean hasDividend = false;
		StringBuilder strBuf = new StringBuilder();

		try {
			boolean isSecTrans = inBag.get("MKK_HC_KIYMET_GONDERIMI").toBoolean();
			String distInfoOid = inBag.get("MKK_HC_DIST_INFO_OID").toString();
			String invRegNo = inBag.get("MKK_HC_INV_REG_NO").toString();
			String reason = inBag.get("MKK_HC_NEDEN").toString();
			DistressInformation distInfo = DistressUtil.getDistInfo(distInfoOid);
			SP invSp = DistressUtil.getInvestorByRegNo(invRegNo, "ALL");
			String titleOrNameSurname = "";
			String vknOrTckn = "";
			Set isinAddDefCodeSet = new HashSet();

			if (!StringUtils.isBlank(invSp.getAsString("TITLE"))) {
				titleOrNameSurname = invSp.getAsString("TITLE");
				vknOrTckn = invSp.getAsString("TAX_NO");
			}
			else {
				titleOrNameSurname = invSp.getAsString("FIRST_NAME") + " " + invSp.getAsString("LAST_NAME");
				vknOrTckn = invSp.getAsString("MERNIS");
			}

			for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_CHECK").toString().equals("1") &&
						isinAddDefCodeSet.add(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString()
								+ inBag.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString() + inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString()
								+ inBag.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString())) {
					if (isSecTrans) {
						SP hasAccDividendSP = new SP();
						hasAccDividendSP.setServiceName(MksServiceEnum.HK_HAS_ACCOUNT_BLOCKED_DIVIDEND);
						hasAccDividendSP.put("ISIN_MIC_OID", DistressUtil.getIsinMicOid(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString(),
								inBag.get("MKK_HC_TABLO", i, "MKK_HC_MIC").toString()));
						hasAccDividendSP.put("CSD_ACC_ID_OID", DistressUtil.getAccount(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString(),
								inBag.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString()));


						String mkkHcAraciKurum = inBag.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString();

						SP tmpSP = DistressUtil.call_ACCOUNT_GET_MEMBER(mkkHcAraciKurum, "");
						if (tmpSP.existsKey("MBR_OID"))
							hasAccDividendSP.put("MBR_ID_OID", tmpSP.getAsString("MBR_OID"));
						else
							hasAccDividendSP.put("MBR_ID_OID", "");

						hasAccDividendSP.put("ADD_DEF_OID", DistressUtil.getAddDefOid(inBag.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString()));
						hasAccDividendSP.put("HAS_DISTRESS", true);
						SP hasAccDividendRetSP = ServiceExecuter.execute(hasAccDividendSP);
						if (!hasAccDividendRetSP.isEmpty() && hasAccDividendRetSP.get("HAS_DIVIDEND").toBoolean()) {
							hasDividend = true;
							for (int j = 0; j < hasAccDividendRetSP.getSize("TABLE"); j++) {
								strBuf.append(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ARACI_KURUM").toString() + CSV_DELIMITER);
								strBuf.append(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HESAP_NO").toString() + CSV_DELIMITER);
								strBuf.append(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ISIN").toString() + CSV_DELIMITER);
								strBuf.append(invRegNo + CSV_DELIMITER);
								strBuf.append(inBag.get("MKK_HC_TABLO", i, "MKK_HC_EK_TANIM").toString() + CSV_DELIMITER);
								strBuf.append(hasAccDividendRetSP.getAsString("TABLE", j, "RU_REF_NO") + CSV_DELIMITER);
								strBuf.append(hasAccDividendRetSP.getAsString("TABLE", j, "AMOUNT") + CSV_DELIMITER);
								if (StringUtils.equals(reason, "0"))
									strBuf.append(distInfo.getExecutiveOffice() + CSV_DELIMITER);
								else
									strBuf.append(titleOrNameSurname + CSV_DELIMITER);
								String aciklama = titleOrNameSurname + " " + vknOrTckn + " " + "Temettü Ödemesi"
										+ " " + distInfo.getExecutiveOffice() + " " + distInfo.getFileNo() + " " + "no'lu dosya";
								strBuf.append(aciklama + CSV_DELIMITER);
								strBuf.append(CSV_LINE_SEPARATOR);
							}
						}
					}
				}
			}
			if (strBuf.length() > 0) {
				String fileName = createFileName(CSSession.getSession().getSessionParameter("CORE_USERNAME").toString(), invRegNo);

				FileUtil.writeTextToFile(fileName, strBuf.toString(), null);
				FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_GLOIN, fileName);

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return hasDividend;
	}

	@SuppressWarnings("unchecked")
	private static String getDistRmvFlag(CSBag inBag, String fileNo, String invRegNoOid, String reason) throws DaoException, CSException {
		Session session = HibernateUtil.getSession();

		String distRmvFlag = DistressConstants.HACIZ_KALDIRMA_DURUM_TAMAMI;

		for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
			if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZLI_ADET").toBigDecimal().compareTo(inBag.get("MKK_HC_TABLO", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal()) > 0) {
				distRmvFlag = DistressConstants.HACIZ_KALDIRMA_DURUM_KISMI;
				break;
			}
		}
		
		if (!distRmvFlag.equals(DistressConstants.HACIZ_KALDIRMA_DURUM_KISMI)) {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select distinct(dl.fromMbrIdOid)                                     ");
			queryBuilder.append("   from DistressList dl, DistressInfoRelation dir, DistressBalance db ");
			queryBuilder.append("  where dl.referenceNo = dir.referenceNo                              ");
			queryBuilder.append("    and db.distListOid = dl.objid                                     ");
			queryBuilder.append("    and db.amount > 0                                                 ");
			queryBuilder.append("    and dl.invRegNoOid      = :objid                                  ");
			queryBuilder.append("    and dir.distInfo.fileNo = :fileNo                                 ");

			Query<Integer> mbrCountQuery = session.createQuery(queryBuilder.toString());

			mbrCountQuery.setParameter(QUERY_PARAM_OBJID,   invRegNoOid);
			mbrCountQuery.setParameter(QUERY_PARAM_FILE_NO, fileNo);

			int mbrCount = mbrCountQuery.list().size();

			if (mbrCount > 1)
				distRmvFlag = DistressConstants.HACIZ_KALDIRMA_DURUM_KISMI;
		}
		
		return distRmvFlag;
	}
}
