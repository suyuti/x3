package tr.com.mkk.ksp.account.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INVESTOR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorLoginLog;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.AccStatNotif;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.AddressLog;
import tr.com.mkk.ksp.account.orm.CHMbrCodeUpdate;
import tr.com.mkk.ksp.account.orm.CiPool;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.DeletedAccounts;
import tr.com.mkk.ksp.account.orm.DormantAccount;
import tr.com.mkk.ksp.account.orm.Insider;
import tr.com.mkk.ksp.account.orm.InsiderEntry;
import tr.com.mkk.ksp.account.orm.InvBulkQueryBalanceLog;
import tr.com.mkk.ksp.account.orm.InvBulkQueryLog;
import tr.com.mkk.ksp.account.orm.InvLogFieldLookups;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.InvMergeRegistry;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorInVisible;
import tr.com.mkk.ksp.account.orm.InvestorLog;
import tr.com.mkk.ksp.account.orm.InvestorMkkUpdate;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.orm.JointReasonCode;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.account.orm.MersisFirmaOrtakBilgisi;
import tr.com.mkk.ksp.account.orm.MersisFirmaSermayeBilgisi;
import tr.com.mkk.ksp.account.orm.MersisTemsilciBilgisi;
import tr.com.mkk.ksp.account.orm.SubAccsAuth;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ReasonCode;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.AccountClassModel;
import tr.com.mkk.ksp.core.model.CityModel;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.ksp.rightusing.orm.GrossDividend;
import tr.com.mkk.ksp.securities.orm.NCMCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hesap bilgileri ile ilgili yardımcı fonksiyonları içerir.
 */
@Component(name = MksComponent.Account)
public class AccountUtil implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi:</b>ACCOUNT_VALIDATE_ACCOUNT <br>
	 * <b>Amac: </b>Hesap Kontrol İşlemleri <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>(ACC_OID veya MEMBER_ID/ACC_NO) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE,DATE) <br>
	 * <b>Output:</b>ACC_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT)
	public static SP validateAccount(SP sp) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			Account account = null;
			String userType = sp.getAsString("USER_TYPE");
			String msgType = sp.getAsString("MSG_TYPE");
			String msgFunc = sp.getAsString("MSG_FUNCTION");
			String sendRcvFlag = sp.getAsString("SEND_OR_RECEIVE");
			String accOid = sp.existsKey("ACC_OID") ? sp.get("ACC_OID").toString() : "";
			String mbrId = "";
			String accNo = "";
			session = HibernateUtil.getSession();
			if (!accOid.equals("")) {
				account = session.get(Account.class, accOid);
				sp.put("MBR_OID", (account.getAccsInMbrs()).getMemberByMbrIdOid().getObjid());
			}
			else {
				mbrId = sp.getAsString("MEMBER_ID");
				accNo = sp.getAsString("ACC_NO");
				account = AccountUtil.getAccount(mbrId, accNo, true);
			}

			String accOpStat = "";
			String accBannStat = "";

			if (account == null) {
				if (sendRcvFlag.equals(SENDER)) {
					throw new KSPException(Y001_errorCode, "Hesap tanımlı olmalıdır.");
				}
				else if (sendRcvFlag.equals(RECEIVER)) {
					throw new KSPException(Y179_errorCode, "Hesap tanımlı olmalıdır.");
				}
			}
			else {
				accOpStat = account.getAccOpStat();// hesap işlem durumu
				accBannStat = account.getAccBannedStat();// hesap yasaklılık
				// durumu
			}

			// OPPOSE ve HESAP GUNCELLEME DEGILSE
			if (!(msgType.equals(OPPOSE)) &&
			        !(msgType.equals(HESAP) &&
			                (msgFunc.equals(AccountConstants.PURPOSE_UPDATE_ACCOUNT) ||
			                        msgFunc.equals(AccountConstants.PURPOSE_ACCOUNT_UPDATE_MBR_ACC_NO_CSV)))) {
				boolean isPool = false;
				if (account.getAccountClass().getIsPool() != null) {
					isPool = account.getAccountClass().getIsPool().equals(HESAP_SINIFI_HAVUZ_HESABIDIR) ? true : false;// havuz
					// hesabı
					// mı
				}

				if (!msgType.equals(ALIM_SATIM) 
						&& !msgType.equals(TEMERRUT) 
						&& !msgType.equals(HAK_KULLANIM)
						&& !msgType.equals(VIP_ALIM_SATIM) 
						&& !msgType.equals(HISSE_TERCIHLI_REPO) 
						&& !msgType.equals(MENKUL_KIYMET_TERCIHLI_REPO) 
						&& !msgType.equals(TAHHUTLU_PAY_REPO) 
						&& !msgType.equals(TAHHUTLU_KIRA_SERTIFIKASI_REPO) 
						&& !((msgType.equals(KIYMET_TRANSFER) || msgType.equals(KIYMET_TRANSFER_ESLESTIRME)) && userType.equals(MKK_KULLANICISI)) 
						&& !((msgType.equals(KIYMET_TRANSFER) || msgType.equals(KIYMET_TRANSFER_ESLESTIRME))
				        && FON_DEPO_HESABI.equals(account.getAccountClass().getAccClass())) // ("KT" ve hesap sınıfı 31)
				        && !(msgType.equals(YATIRIM_FONU) && FON_DEPO_HESABI.equals(account.getAccountClass().getAccClass())) // ("YF" ve hesap sınıfı 31)
				        && !(msgType.equals(YATIRIM_FONU) &&
				                (msgFunc.equals(PURPOSE_TEFASP_PUT_BLOCKAGE) ||
				                        msgFunc.equals(PURPOSE_TEFASP_ISSUER_PUT_BLOCKAGE) ||
				                        msgFunc.equals(PURPOSE_TEFASP_CANCEL_BLOCKAGE) ||
				                        msgFunc.equals(PURPOSE_TEFASP_ISSUER_CANCEL_BLOCKAGE) ||
				                        msgFunc.equals(PURPOSE_TEFASP_REALIZE_MF_TRANSFER) ||
				                        msgFunc.equals(PURPOSE_TEFASP_REALIZE_PGF_TRANSFER)))
				        && !(msgType.equals(BILINMEYEN_PAYLAR) &&
				                (msgFunc.equals(PURPOSE_NEW_BP14) ||
				                        msgFunc.equals(PURPOSE_UPDATE_BP14) ||
				                        msgFunc.equals(PURPOSE_DETAILAPPROVE_BP14) ||
				                        msgFunc.equals(PURPOSE_NEW_REGISTRATION_REQUEST) ||
				                        msgFunc.equals(PURPOSE_NEW_REGISTRATION_CSV) ||
				                        msgFunc.equals(PURPOSE_ACCEPT_REGISTRATION) ||
				                        msgFunc.equals(PURPOSE_APPROVE_REGISTRATION) ||
				                        msgFunc.equals(PURPOSE_NEW_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY) ||
				                        msgFunc.equals(PURPOSE_APPROVE_REGISTRATION_WITHOUT_PHYSICAL_DELIVERY)))) {
					
					if (isPool 
							|| (!userType.equals(MKK_KULLANICISI) 
									&& (msgType.equals(KIYMET_TRANSFER) || msgType.equals(KIYMET_TRANSFER_ESLESTIRME)) 
									&& TAKASBANK_OZEL_SEKTOR_TAHVILI_TAKAS_HAVUZU.equals(account.getAccountClass().getAccClass()))) {
						if (sendRcvFlag.equals(SENDER)) {
							throw new KSPException(Y076_errorCode, "Hesap sınıfı havuz hesabı olmamalıdır.");
						}
						else if (sendRcvFlag.equals(RECEIVER)) {
							throw new KSPException(Y182_errorCode, "Hesap sınıfı havuz hesabı olmamalıdır.");
						}
					}
				}
				if (!userType.equals(ADRES_WEB) && sendRcvFlag.equals(SENDER)
				        && !((msgType.equals(KIYMET_TRANSFER) && userType.equals(MKK_KULLANICISI)) || msgType.equals(HAK_KULLANIM))) {
					if (!accOpStat.equals(NORMAL)) {
						throw new KSPException(Y051_errorCode, "Hesabın işlem durumu = A (NORMAL) olmalıdır");
					}
				}

				if (sendRcvFlag.equals(RECEIVER) && !(msgType.equals(KIYMET_TRANSFER) && userType.equals(MKK_KULLANICISI))) {
					if (!(msgFunc.equals(PURPOSE_HK_NEW_ALLOTMENT_RESPONSE)
					        || msgFunc.equals(PURPOSE_HK_APPROVE_ALLOTMENT_RESPONSE)
					        || msgFunc.equals(PURPOSE_HK_NEW_ALLOTMENT_RESPONSE_CSV)
					        || msgFunc.equals(PURPOSE_HK_UPDATE_ALLOTMENT_RESPONSE)
					        || msgFunc.equals(PURPOSE_HK_CANCEL_ALLOTMENT_RESPONSE))) {
						if (accOpStat.equals(KAPALI)) {
							throw new KSPException(Y077_errorCode, "Hesabın işlem durumu = P (KAPALI) olmamalıdır");
						}
					}
				}
//				SP getAccNoSP=new SP();
//				getAccNoSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
//				getAccNoSP.put("ACC_NO", sp.getAsString("ACC_OID"));
//				
				String fgLastDate = CacheUtil.getGeneralParamValue("ACCOUNT_OR46_FG_LAST_DATE", "20070101");
				boolean fg = (msgType.equals(YATIRIM_FONU) && account.getReasonCode().getReasonCode().equals(KSPConstants.NDN_KODU_FON_GECIS)
				        && (sendRcvFlag.equals(SENDER) || (sendRcvFlag.equals(RECEIVER) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(fgLastDate)))));
				if (!userType.equals(MKK_KULLANICISI)) {
					if (!(msgType.equals(HAK_KULLANIM) || msgType.equals(BILINMEYEN_PAYLAR))) {

						if (!fg) {
							if (accBannStat.equals(KIMLIKSIZ) && !msgType.equals(KIYMET_TRANSFER)) {
								if (sendRcvFlag.equals(SENDER)) {
									throw new KSPException(Y078_errorCode,
									        "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
								}
								else if (sendRcvFlag.equals(RECEIVER)) {
									throw new KSPException(Y180_errorCode,
									        "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
								}
							}
						}
						if (!accBannStat.equals(NORMAL_ISLEM_YAPABILIR)) {
							if (sendRcvFlag.equals(SENDER)) {
								if (msgType.equals(KIYMET_TRANSFER)) {
									if (account.getAccsInMbrs().getMbrAccNo().equals("TTTEH") || (sp.existsKey("KIMLIKSIZ_HESAP_KISITI") && "1".equals(sp.getAsString("KIMLIKSIZ_HESAP_KISITI"))) 
											&& (ISLEM_YASAKLI.equals(accBannStat) || (KIMLIKSIZ.equals(accBannStat) || GECICI_ISLEM_YAPAMAZ.equals(accBannStat))
										        && (KSPConstants.SERBEST.equals(sp.getAsString("SENDER_INVESTOR_SUB_ACC_NO")) && KSPConstants.SERBEST.equals(sp.getAsString("RCV_INVESTOR_SUB_ACC_NO"))))) {
											// Yatirim fonu, fon geçiş , kimliksiz vw gonderen ve alan alt hesap serbest ise
											// problem yok
									}
									else
										throw new KSPException(Y078_errorCode,
										        "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
								}
								else {
									if (ISLEM_YASAKLI.equals(accBannStat) || (accBannStat.equals(KIMLIKSIZ) && fg)) {
										// Yatirim fonu, fon geçiş ve kimliksiz ise
										// problem yok
									}
									else
										throw new KSPException(Y078_errorCode,
										        "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
								}
							}
							else {
								if (ISLEM_YASAKLI.equals(accBannStat) || (KIMLIKSIZ.equals(accBannStat) && fg)) {
									// Yatirim fonu, fon geçiş ve kimliksiz ise
									// problem yok
								}
								else {
									if (sendRcvFlag.equals(RECEIVER))
										throw new KSPException(Y180_errorCode,
										        "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
								}
							}
						}
					}
				}

				if (!userType.equals(MKK_KULLANICISI)) { // 313'de Kullanıcı
					// Tipi <> MKK ise
					// maddesi icin
					// yapilmistir.
					if (msgType.equals(KIYMET_TRANSFER)) {
						if (!(msgType.equals(YATIRIM_FONU)
						        && account.getReasonCode().getReasonCode().equals(KSPConstants.NDN_KODU_FON_GECIS)
						        && (sendRcvFlag.equals(SENDER) || (sendRcvFlag.equals(RECEIVER) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(fgLastDate)))))) {

							if (!(sp.existsKey("KIMLIKSIZ_HESAP_KISITI") && "1".equals(sp.getAsString("KIMLIKSIZ_HESAP_KISITI")))
							        || !(KSPConstants.SERBEST.equals(sp.getAsString("SENDER_INVESTOR_SUB_ACC_NO")) && KSPConstants.SERBEST.equals(sp.getAsString("RCV_INVESTOR_SUB_ACC_NO")))) {
								// OR46.6. Hareketsizleştime kontrolü
								try {
									SP spin = new SP();
									if (sp.existsKey("DATE")) {
										spin.put("DATE", sp.getAsString("DATE"));
									}
									spin.put("ACC_OID", account.getObjid());
									spin.setServiceName(MksServiceEnum.ACCOUNT_IS_DORMANT);
									ServiceExecuter.execute(spin);
								}
								catch (KSPException e) {
									if (sendRcvFlag.equals(SENDER)) {
										throw new KSPException(Y004_errorCode, "Hesap hareketsiz olmamalıdır.");
									}
									else if (sendRcvFlag.equals(RECEIVER)) {
										throw new KSPException(Y183_errorCode, "Hesap hareketsiz olmamalıdır.");
									}
								}
							}
						}
					}
					if (!(msgType.equals(BILINMEYEN_PAYLAR) || msgType.equals(HACIZ_ISLEMLERI) || msgType.equals(HAK_KULLANIM) || msgType.equals(KIYMET_TRANSFER))) {
						if (!(msgType.equals(YATIRIM_FONU)
						        && account.getReasonCode().getReasonCode().equals(KSPConstants.NDN_KODU_FON_GECIS)
						        && (sendRcvFlag.equals(SENDER) || (sendRcvFlag.equals(RECEIVER) && MKKDateTimeUtil.isBeforeDate(new MKKDateTime(true), new MKKDateTime(fgLastDate)))))) {
							// OR46.6. Hareketsizleştime kontrolü
							try {
								SP spin = new SP();
								if (sp.existsKey("DATE")) {
									spin.put("DATE", sp.getAsString("DATE"));
								}
								spin.put("ACC_OID", account.getObjid());
								spin.setServiceName(MksServiceEnum.ACCOUNT_IS_DORMANT);
								ServiceExecuter.execute(spin);
							}
							catch (KSPException e) {
								if (sendRcvFlag.equals(SENDER)) {
									throw new KSPException(Y004_errorCode, "Hesap hareketsiz olmamalıdır.");
								}
								else if (sendRcvFlag.equals(RECEIVER)) {
									throw new KSPException(Y183_errorCode, "Hesap hareketsiz olmamalıdır.");
								}
							}

						}
					}
				}
			}

			if (!userType.equals(MKK_KULLANICISI) && ISLEM_YASAKLI.equals(accBannStat) &&
			        !(msgType.equals(BILINMEYEN_PAYLAR) || msgType.equals(YATIRIM_FONU)
			                || msgType.equals(BORSA_YATIRIM_FONU) || msgType.equals(HAK_KULLANIM))) {
				if (sendRcvFlag.equals(SENDER)) {
					throw new KSPException(Y078_errorCode,
					        "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
				}
				else if (sendRcvFlag.equals(RECEIVER)) {
					throw new KSPException(Y180_errorCode,
					        "Hesabın yasaklılık durumu Kimliksiz veya Yasaklı olmamalıdır.");
				}
			}

			oBag.put("ACC_OID", account.getObjid());
			HibernateUtil.evict(account);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_ACCOUNT <br>
	 * <b>Amac: </b>Genel Hesap Bilgilerini Dondurur <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> ACC_OID,MEMBER_ID,MEMBER_OID,ACC_NO,ACC_STAT,CSD_ACC_ID,CH_MBR_ID <br>
	 * <b>Output:</b>MEMBER_ID, ACC_NO, CH_MBR_CODE, ACC_OP_STAT,ACC_BANN_STAT, ACC_CSD_ID, ACC_CLASS, ACC_CLASS_IS_POOL, ACC_JOINT, ACC_LAST_ACCESS_DATE, ACC_EXPIRE_DATE, ACC_PWD_STATUS,
	 * ACC_FAILURE_COUNT, ALO_MKK_PASSWORD, MEMBER_ID_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ACCOUNT)
	public SP getAccount(SP spBag) throws KSPException {

		SP oBag = new SP();
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = null;
			String accOid = "";
			if (spBag.existsKey("OID")) {
				accOid = spBag.get("OID").toString();
			}
			else if (spBag.existsKey("ACC_OID")) {
				accOid = spBag.get("ACC_OID").toString();
			}
			String mbrId = spBag.existsKey("MEMBER_ID") ? spBag.get("MEMBER_ID").toString() : "";
			String mbrOid = spBag.existsKey("MEMBER_OID") ? spBag.get("MEMBER_OID").toString() : "";
			String accNo = spBag.existsKey("ACC_NO") ? spBag.get("ACC_NO").toString() : "";
			String accStat = spBag.existsKey("ACC_STAT") ? spBag.get("ACC_STAT").toString() : "";
			String csdAccId = spBag.existsKey("CSD_ACC_ID") ? spBag.getAsString("CSD_ACC_ID") : "";
			String chMbrId = spBag.existsKey("CH_MBR_ID") ? spBag.getAsString("CH_MBR_ID") : "";

			if (!StringUtils.equals(accOid, "")) {
				query = session.createQuery("select aim from AccsInMbr aim where aim.account.objid =:accOid");
				query.setReadOnly(true);
				query.setParameter("accOid", accOid);
			}
			else if (!StringUtils.equals(accOid, "") && !StringUtils.equals(mbrId, "")) {
				query = session.createQuery("select aim from AccsInMbr aim where aim.account.objid =:accOid "
				        + " and aim.memberByMbrIdOid.mbrId =:mbrId ");
				query.setReadOnly(true);
				query.setParameter("accOid", accOid);
				query.setParameter("mbrId", mbrId);
			}
			else if (!StringUtils.equals(csdAccId, "") && !StringUtils.equals(mbrId, "")) {
				query = session.createQuery("select aim from AccsInMbr aim where aim.account.csdAccId =:csdAccId "
				        + " and aim.memberByMbrIdOid.mbrId =:mbrId ");
				query.setReadOnly(true);
				query.setParameter("csdAccId", new BigDecimal(csdAccId));
				query.setParameter("mbrId", mbrId);
			}
			else if (!StringUtils.equals(accNo, "") && !StringUtils.equals(mbrId, "")) {
				query = session.createQuery("select aim from AccsInMbr aim where aim.mbrAccNo =:accNo and "
				        + "aim.memberByMbrIdOid.mbrId =:mbrId and aim.mbrAccStat like :myStat");
				query.setReadOnly(true);
				query.setParameter("accNo", accNo);
				query.setParameter("mbrId", mbrId);
				query.setParameter("myStat", accStat + "%");
			}
			else if (!StringUtils.equals(accNo, "") && !StringUtils.equals(mbrOid, "")) {
				query = session.createQuery("select aim from AccsInMbr aim where aim.mbrAccNo =:accNo and "
				        + "aim.memberByMbrIdOid.objid =:mbrOid and aim.mbrAccStat like :myStat");
				query.setReadOnly(true);
				query.setParameter("accNo", accNo);
				query.setParameter("mbrOid", mbrOid);
				query.setParameter("myStat", accStat + "%");
			}
			else if (!StringUtils.equals(chMbrId, "") && !StringUtils.equals(mbrId, "")) {
				query = session.createQuery("select aim from AccsInMbr aim where aim.chMbrCode =:chMbrCode "
				        + " and aim.memberByMbrIdOid.mbrId =:mbrId ");
				query.setReadOnly(true);
				query.setParameter("chMbrCode", chMbrId);
				query.setParameter("mbrId", mbrId);
			}
			if (query != null) {
				List list = query.list();
				if (!chMbrId.equals("") && !mbrId.equals("")) {
					for (int i = 0; i < list.size(); i++) {
						AccsInMbr accsInMbr = (AccsInMbr) list.get(i);
						oBag.put("MBR_TABLE", i, "MBR_ID_OID", accsInMbr.getMemberByMbrIdOid().getObjid());
						oBag.put("MBR_TABLE", i, "CSD_ACC_ID_OID", accsInMbr.getAccount().getObjid());
						oBag.put("MBR_TABLE", i, "MBR_ACC_NO", accsInMbr.getMbrAccNo());
						HibernateUtil.evict(accsInMbr);
					}
				}
				else {
					for (int i = 0; i < list.size(); i++) {
						AccsInMbr accsInMbr = (AccsInMbr) list.get(i);
						oBag.put("ACC_OID", accsInMbr.getAccount().getObjid());
						oBag.put("ACC_NO", accsInMbr.getMbrAccNo());
						oBag.put("ACC_CLASS_OID", accsInMbr.getAccount().getAccountClass().getObjid());
						oBag.put("ACC_OP_STAT", accsInMbr.getAccount().getAccOpStat());
						oBag.put("ACC_BANN_STAT", accsInMbr.getAccount().getAccBannedStat());
						oBag.put("ACC_DORMANT_STAT", accsInMbr.getAccount().getAccDormantStat());
						oBag.put("ACC_CSD_ID", accsInMbr.getAccount().getCsdAccId());
						oBag.put("ACC_CLASS", accsInMbr.getAccount().getAccountClass().getAccClass());
						oBag.put("ACC_CLASS_IS_POOL", accsInMbr.getAccount().getAccountClass().getIsPool());
						oBag.put("ACC_JOINT", accsInMbr.getAccount().getJointAcc());
						oBag.put("ACC_TYPE", accsInMbr.getAccount().getAccType());
						oBag.put("ACC_CLASS_DESC", accsInMbr.getAccount().getAccountClass().getAccClassDesc());
						oBag.put("ACC_LAST_ACCESS_DATE", accsInMbr.getAccount().getLastAccessDate());
						oBag.put("ACC_EXPIRE_DATE", accsInMbr.getAccount().getExpireDate());
						oBag.put("ACC_PWD_STATUS", accsInMbr.getAccount().getPwdStatus());
						oBag.put("ACC_FAILURE_COUNT", accsInMbr.getAccount().getFailureCount());
						oBag.put("MBR_ACC_STAT", accsInMbr.getMbrAccStat());
						oBag.put("MBR_CLASS_CODE", accsInMbr.getMemberByMbrIdOid().getMemberClass().getMbrClassCode());
						oBag.put("MBR_ID_OID", accsInMbr.getMemberByMbrIdOid().getObjid());
						oBag.put("MEMBER_ID", accsInMbr.getMemberByMbrIdOid().getMbrId());
						oBag.put("MEMBER_ID_OID", accsInMbr.getMemberByMbrIdOid().getObjid());
						oBag.put("CUSTD_MBR_ID", accsInMbr.getMemberByCustdMbrIdOid().getMbrId());
						oBag.put("CH_MBR_CODE", accsInMbr.getChMbrCode());
						oBag.put("OPENING_DATE", accsInMbr.getAccount().getOpeningDate());
						oBag.put("CLOSING_DATE", accsInMbr.getAccount().getClosingDate());
						oBag.put("OPENING_REASON_DESC", accsInMbr.getAccount().getReasonCode().getReasonDesc());
						oBag.put("PARTNERSHIP_TYPE", accsInMbr.getAccount().getAccPartnershipType());
						oBag.put("BLOCKAGE_FLAG", accsInMbr.getAccount().getYatirimciBlokaj());
						oBag.put("ALO_MKK_PASSWORD", accsInMbr.getAccount().getAloMKKPassword());
						oBag.put("REASON_CODE", accsInMbr.getAccount().getReasonCode().getReasonCode());
						oBag.put("IBAN", accsInMbr.getIban());
						oBag.put("TITLE", accsInMbr.getTitle());
						oBag.put("AUTO_BLOKAGE_FLAG", accsInMbr.getAccount().getAutoBlokageFlag());
						oBag.put("VOB", accsInMbr.getAccount().getVob());
						HibernateUtil.evict(accsInMbr);
					}
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_ACCOUNT_REASON_CODE <br>
	 * <b>Amac: </b>Genel hesap bilgilerini dönen servis <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>(OID) veya (MEMBER_ID/MEMBER_OID ve ACC_NO) <br>
	 * <b>Output:</b>ACC_OID, ACC_CLASS, ACC_OP_STAT, ACC_BANN_STAT,CH_MBR_CODE,ACC_JOINT
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ACCOUNT_REASON_CODE)
	public SP getAccountReasonCode(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String accOid = spBag.existsKey("OID") ? spBag.get("OID").toString() : "";
			query = session.createQuery(
			        "select acc.reasonCode.reasonCode "
			                + "from Account acc "
			                + "where 	 acc.objid				= :accOid ");
			query.setParameter("accOid", accOid);

			List list = query.list();
			if (list.size() > 0) {
				String objid = (String) list.get(0);

				oBag.put("REASON_CODE", objid);// REASON CODE OID
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_WEB_GET_ACCS_BY_MERNIS <br>
	 * <b>Amac: </b>Belirli bir T.C. kimlik numarasina ait hesaplari dondurur <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MERNIS <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>TABLE</b>: JOINT_ACC, PARTNER_PCT, ACC_NO, OPENING_DATE, MEMBER_ID, MBR_ACC_STAT, CLOSING_DATE, ACC_OID, ACC_CLASS, OPENING_REASON_DESC, ACC_TYPE, PARTNERSHIP_TYPE, BLOCKAGE_FLAG,
	 * OP_STAT, BANNED_STAT, ACC_CLASS_DESC, MBR_CLASS_CODE, REPR_TITLE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_GET_ACCS_BY_MERNIS)
	public SP getAccByMernis(SP spBag) throws KSPException {

		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			BigDecimal mernis = spBag.get("MERNIS").toBigDecimal();
			Query<?> query = session.createQuery("select aim.account.jointAcc, ai.partnerPct " +
			        ", aim.mbrAccNo, aim.account.openingDate, aim.memberByMbrIdOid.mbrId, " +
			        "aim.mbrAccStat, aim.account.closingDate, aim.account.objid, " +
			        "aim.account.accountClass.accClass, aim.account.reasonCode.reasonDesc, " +
			        "aim.account.accType, aim.account.accPartnershipType, " +
			        "aim.account.yatirimciBlokaj, aim.account.accOpStat, " +
			        "aim.account.accBannedStat, aim.account.accountClass.accClassDesc, " +
			        "aim.memberByMbrIdOid.memberClass.mbrClassCode, " +
			        "aim.iban " +
			        "from AccountIdentity ai,AccsInMbr aim " +
			        "where ai.investor.mernis = :mernis and ai.account=aim.account " +
			        "order by aim.memberByMbrIdOid.memberClass.mbrClassCode,aim.memberByMbrIdOid.mbrId,aim.mbrAccNo asc ");
			query.setParameter("mernis", mernis);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				oBag.put("TABLE", i, "JOINT_ACC", (String) row[0]);
				oBag.put("TABLE", i, "PARTNER_PCT", (BigDecimal) row[1]);
				oBag.put("TABLE", i, "ACC_NO", (String) row[2]);
				oBag.put("TABLE", i, "OPENING_DATE", (String) row[3]);
				oBag.put("TABLE", i, "MEMBER_ID", (String) row[4]);
				oBag.put("TABLE", i, "MBR_ACC_STAT", (String) row[5]);
				oBag.put("TABLE", i, "CLOSING_DATE", (String) row[6]);
				oBag.put("TABLE", i, "ACC_OID", (String) row[7]);
				oBag.put("TABLE", i, "ACC_CLASS", (String) row[8]);
				oBag.put("TABLE", i, "OPENING_REASON_DESC", (String) row[9]);
				oBag.put("TABLE", i, "ACC_TYPE", (String) row[10]);
				oBag.put("TABLE", i, "PARTNERSHIP_TYPE", (String) row[11]);
				oBag.put("TABLE", i, "BLOCKAGE_FLAG", (String) row[12]);
				oBag.put("TABLE", i, "OP_STAT", (String) row[13]);
				oBag.put("TABLE", i, "BANNED_STAT", (String) row[14]);
				oBag.put("TABLE", i, "ACC_CLASS_DESC", (String) row[15]);
				oBag.put("TABLE", i, "MBR_CLASS_CODE", (String) row[16]);
				oBag.put("TABLE", i, "IBAN", (String) row[17]);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_WEB_GET_ACCS_BY_MERNIS_AND_MBR_ID <br>
	 * <b>Amac: </b>Mernis ve MbrId ye gore hesaplari dondurur. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MERNIS, MEMBER_ID <br>
	 * <b>Output:</b> JOINT_ACC,PARTNER_PCT,ACC_NO,OPENING_DATE,MEMBER_ID,MBR_ACC_STAT, CLOSING_DATE,OBJID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_GET_ACCS_BY_MERNIS_AND_MBR_ID)
	public SP getAccByMernisAndMbrId(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			BigDecimal mernis = spBag.get("MERNIS").toBigDecimal();
			String mbrId = spBag.get("MEMBER_ID").toString();
			Query<?> query = session.createQuery("select aim.account.jointAcc, ai.partnerPct " +
			        ", aim.mbrAccNo, aim.openingDate, aim.memberByMbrIdOid.mbrId, " +
			        "aim.mbrAccStat, aim.closingDate, aim.account.objid  " +
			        "from AccountIdentity ai,AccsInMbr aim " +
			        "where ai.investor.mernis = :mernis and ai.account=aim.account and aim.memberByMbrIdOid.mbrId = :mbrId");
			query.setParameter("mernis", mernis);
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				oBag.put("TABLE", i, "JOINT_ACC", (String) row[0]);
				oBag.put("TABLE", i, "PARTNER_PCT", (BigDecimal) row[1]);
				oBag.put("TABLE", i, "ACC_NO", (String) row[2]);
				oBag.put("TABLE", i, "OPENING_DATE", (String) row[3]);
				oBag.put("TABLE", i, "MEMBER_ID", (String) row[4]);
				oBag.put("TABLE", i, "MBR_ACC_STAT", (String) row[5]);
				oBag.put("TABLE", i, "CLOSING_DATE", (String) row[6]);
				oBag.put("TABLE", i, "OBJID", (String) row[7]);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE <br>
	 * <b>Amac: </b>Üyenin belirtilen sınıftaki ve takas üye kodundaki hesabını verir <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MEMBER_ID ve ACC_CLASS ve CH_MBR_CODE <br>
	 * <b>Output:</b>ACC_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE)
	public static SP getMbrAccByClassAndCode(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;

		try {
			session = HibernateUtil.getSession();
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String mbrId = "";
			String mbrIdOid = "";
			String custMbrIdOid = "";

			boolean mbrIdExists = false;
			if (spBag.existsKey("MEMBER_ID")) {
				mbrId = spBag.get("MEMBER_ID").toString();
				mbrIdOid = AccountUtil.getMember(mbrId).getObjid();
				mbrIdExists = true;
			}

			boolean custMbrIdExist = false;
			if (spBag.existsKey("CUST_MBR_ID_OID")) {
				custMbrIdOid = spBag.getAsString("CUST_MBR_ID_OID");
				custMbrIdExist = true;
			}

			String accClass = spBag.get("ACC_CLASS").toString();
			String chMbrCode = spBag.get("CH_MBR_CODE").toString();
			String accClassObjId = AccountUtil.getAccClassByCode(accClass).getObjid();

			String sqlHint = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_ACC_CLASS_HINT", "").getKeyValue();

			String sqlStr = "select " + sqlHint + " aim.objid " +
			        " FROM accs_in_mbrs aim, accounts acc" +
			        " WHERE aim.record_status = 'A'" +
			        " AND acc.record_status = 'A'" +
			        " AND aim.csd_acc_id_oid = acc.objid" +
			        " AND aim.ch_mbr_code = ?" +
			        " AND acc.acc_class_oid = ?";

			if (mbrIdExists)
				sqlStr += " and aim.MBR_ID_OID = ? ";
			if (custMbrIdExist)
				sqlStr += " and aim.CUSTD_MBR_ID_OID = ? ";

			stat = conn.prepareStatement(sqlStr);
			stat.setString(1, chMbrCode);
			stat.setString(2, accClassObjId);

			if (mbrIdExists)
				stat.setString(3, mbrIdOid);
			if (custMbrIdExist)
				stat.setString(4, custMbrIdOid);

			rs = stat.executeQuery();

			while (rs.next()) {
				AccsInMbr aim = session.get(AccsInMbr.class, rs.getString(1));
				oBag.put("ACC_OID", aim.getAccount().getObjid());
				oBag.put("ACCOUNT_NO", aim.getMbrAccNo());
				oBag.put("MEMBER_ID", aim.getMemberByMbrIdOid().getMbrId());
				oBag.put("MEMBER_OID", aim.getMemberByMbrIdOid().getObjid());
				if(!spBag.existsKey(PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50))
					HibernateUtil.evict(aim);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_IS_DORMANT <br>
	 * <b>Amac: </b>Hesap hareketli değilse exception throw eder <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>ACC_OID <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_IS_DORMANT)
	public SP isDormant(SP spBag) throws KSPException {

		Session session = null;
		SP oBag = new SP();

		try {
			session = HibernateUtil.getSession();

			Account account = null;
			if (spBag.existsAndNotEmpty("ACC_OID")) {
				account = session.get(Account.class, spBag.get("ACC_OID").toString());
			}
			else if (spBag.existsAndNotEmpty("ACC_NO") && spBag.existsAndNotEmpty(PARAM_KEY_MBR_ID)) {
				account = getAccount(spBag.get(PARAM_KEY_MBR_ID).toString(), spBag.get("ACC_NO").toString(), true);
			}

			if (account != null) {

				String accDormantStat = account.getAccDormantStat();

				// Hareketsizlik kontrolu yapiliyor.DORMANT_STAT alani hareketli
				// ise SP doner.
				if (null != accDormantStat &&
				        (accDormantStat.equalsIgnoreCase(HESAP_HAREKETSIZ_HESAP) ||
				                accDormantStat.equalsIgnoreCase(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP)))
					throw new KSPException(Y004_errorCode, "Hareketsizleştirme kontrolü geçersiz.");
			}

			HibernateUtil.evict(account);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return oBag;

	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_INVESTOR_BANNED_STATUS <br>
	 * <b>Amac: </b>Yatırımcının yasaklılık durumunu döner <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MEMBER_ID, ACC_NO <br>
	 * <b>Output:</b>BANNED_STATUS
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BANNED_STATUS)
	public SP getInvestorBannedStatus(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();

			Query<?> query = session.createQuery("select 1 "
			        + "from AccsInMbr aim, AccountIdentity accIdentity "
			        + "where aim.mbrAccNo				= :accNo "
			        + " and aim.memberByMbrIdOid.mbrId	= :mbrId "
			        + " and aim.account					= accIdentity.account and  upper(accIdentity.investor.invStat) = 'B' ");
			query.setParameter("mbrId", mbrId);
			query.setParameter("accNo", accNo);
			String yasakDurum = "Y";
			query.setReadOnly(true);
			query.setMaxResults(1);
			if (!query.list().isEmpty())
				yasakDurum = "B";

			oBag.put("BANNED_STATUS", yasakDurum);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_MBRACC_BY_CLASS <br>
	 * <b>Amac: </b>Üyenin verilen sınıftaki hesabını döner <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>(MEMBER_ID,MEMBER_OID), ACC_CLASS <br>
	 * <b>Output:</b>ACC_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS)
	public SP getMbrAccByClass(SP spBag) throws KSPException {

		SP oBag = new SP();
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;

		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String mbrOID = spBag.existsKey("MEMBER_OID") ? spBag.get("MEMBER_OID").toString() : "";
			String mbrId = spBag.existsKey("MEMBER_ID") ? spBag.get("MEMBER_ID").toString() : "";
			String accClass = spBag.get("ACC_CLASS").toString();
			String sqlHint = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_ACC_CLASS_HINT", "").getKeyValue();

			AccountClass accClassObj = new AccountClassModel().findAccountClassByCode(accClass);

			if (accClassObj != null) {
				String accClassObjid = accClassObj.getObjid();
				if (!mbrOID.equals("")) {

				}
				else if (!mbrId.equals("")) {
					try {
						mbrOID = AccountUtil.getMember(mbrId).getObjid();
					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}
				}

				String sqlStr = "select " + sqlHint + " acc.objid " +
				        " FROM accs_in_mbrs aim, accounts acc" +
				        " WHERE aim.record_status = 'A'" +
				        " AND acc.record_status = 'A'" +
				        " AND aim.csd_acc_id_oid = acc.objid" +
				        " AND aim.MBR_ID_OID = ?" +
				        " AND acc.acc_class_oid = ? ";
				if (spBag.existsKey("CH_MBR_CODE"))
					sqlStr += "AND aim.ch_mbr_code = ?";
				sqlStr += " and rownum <= " + CacheUtil.getGeneralParamByKeyCode("ACCOUNT_MAX_RETURN_ACCOUNT_BY_ACC_CLASS", "100").getKeyValue();

				stat = conn.prepareStatement(sqlStr);
				stat.setString(1, mbrOID);
				stat.setString(2, accClassObjid);
				if (spBag.existsKey("CH_MBR_CODE"))
					stat.setString(3, spBag.getAsString("CH_MBR_CODE"));
				rs = stat.executeQuery();
				int i = 0;
				while (rs.next()) {
					if (i == 0)
						oBag.put("ACC_OID", rs.getString(1));// HESAP OID
					oBag.put("LIST", i, "ACC_OID", rs.getString(1));// HESAP OID
					i++;
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_CUST_SETT_POOL_ACC <br>
	 * <b>Amac: </b> Saklamacı Kurum takas havuz hesabını döner <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MEMBER_OID, CUST_MEMBER_OID, OPERATOR_ACC_OID <br>
	 * <b>Output:</b>ACC_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_CUST_SETT_POOL_ACC)
	public SP getCustSettPoolAcc(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			String mbrOid = spBag.get("MEMBER_OID").toString();
			String custMbrOid = spBag.get("CUST_MEMBER_OID").toString();
			String operatorAccOid = spBag.existsKey("OPERATOR_ACC_OID") ? spBag.get("OPERATOR_ACC_OID").toString() : "";
			String queryStr = "select pool.ciPoolAccount from CiPool pool "
			        + "where pool.ciMember.objid = :custMbrOid and "
			        + "pool.iiMember.objid = :mbrOid and ";
			if (!"".equals(operatorAccOid)) {
				queryStr += "pool.iiCiAccount.objid = :operatorAccOid and ";
			}
			queryStr += "pool.ciPoolAccount.accountClass.accClass = '16'";

			Query<?> query = session.createQuery(queryStr);
			query.setParameter("custMbrOid", custMbrOid);
			query.setParameter("mbrOid", mbrOid);
			if (!"".equals(operatorAccOid)) {
				query.setParameter("operatorAccOid", operatorAccOid);
			}
			List list = query.list();
			Account account = null;
			if (list.size() > 0) {
				account = (Account) list.get(0);
				HibernateUtil.evict(account);
			}
			if (account != null) {
				oBag.put("ACC_OID", account.getObjid());// HESAP OID
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_CUST_SDD_POOL_ACC <br>
	 * <b>Amac: </b> Temerrüt takas havuz hesabını döner <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MEMBER_OID, CUST_MEMBER_OID, OPERATOR_ACC_OID <br>
	 * <b>Output:</b>ACC_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_CUST_SDD_POOL_ACC)
	public SP getCustSDDPoolAcc(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			String ciPoolAccIdOid = spBag.get("CI_POOL_ACC_ID_OID").toString();
			String queryStr = "select pool2 from CiPool pool,CiPool pool2 "
			        + "where pool.iiCiAccount = pool2.iiCiAccount and "
			        + "pool.ciMember = pool2.ciMember and "
			        + "pool.iiMember = pool2.iiMember and "
			        + "pool.ciPoolAccount.objid = :ciPoolAccIdOid and "
			        + "pool2.ciPoolAccount.accountClass.accClass = :accClass ";

			Query<?> query = session.createQuery(queryStr);
			query.setParameter("ciPoolAccIdOid", ciPoolAccIdOid);
			query.setParameter("accClass", "26");

			List list = query.list();
			CiPool ciPool = null;
			if (list.size() > 0) {
				ciPool = (CiPool) list.get(0);

			}
			if (ciPool != null) {
				oBag.put("CI_POOL_ACC_ID_OID", ciPool.getCiPoolAccount().getObjid());// HESAP
				// OID
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_OPER_ACC_NO <br>
	 * <b>Amac: </b> Aracı kurumda saklamacı kurum adına açılmış saklamacı hesap numarasını verir <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MEMBER_OID, CUST_MEMBER_OID, ACC_CLASS, OPERATOR_ACC_NO <br>
	 * <b>Output:</b>ACC_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_OPER_ACC_NO)
	public static SP getOperAccNo(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;
		try {
			session = HibernateUtil.getSession();
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String mbrId = spBag.get("MEMBER_ID").toString();
			String custMbrId = spBag.get("CUST_MEMBER_ID").toString();
			String mbrIdOid = AccountUtil.getMember(mbrId).getObjid();
			String custMbrIdOid = AccountUtil.getMember(custMbrId).getObjid();
			String accClass = spBag.get("ACC_CLASS").toString();
			String accClassObjId = AccountUtil.getAccClassByCode(accClass).getObjid();
			String sqlHint = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_ACC_CLASS_HINT", "").getKeyValue();

			String sqlStr = "select " + sqlHint + " aim.objid " +
			        " FROM accs_in_mbrs aim, accounts acc" +
			        " WHERE aim.record_status = 'A'" +
			        " AND acc.record_status = 'A'" +
			        " AND aim.csd_acc_id_oid = acc.objid" +
			        " AND aim.MBR_ID_OID = ?" +
			        " AND aim.CUSTD_MBR_ID_OID = ?" +
			        " AND acc.acc_class_oid = ? ";

			stat = conn.prepareStatement(sqlStr);

			stat.setString(1, mbrIdOid);
			stat.setString(2, custMbrIdOid);
			stat.setString(3, accClassObjId);

			rs = stat.executeQuery();

			AccsInMbr accsInMbr = null;
			while (rs.next()) {
				accsInMbr = session.get(AccsInMbr.class, rs.getString(1));
			}

			if (accsInMbr != null) {
				oBag.put("ACC_OID", accsInMbr.getAccount().getObjid());
				oBag.put("ACC_NO", accsInMbr.getMbrAccNo());
			}	
			
			if (!spBag.existsKey(PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50))
				HibernateUtil.evict(accsInMbr);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return oBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_ACC_CLASS <br>
	 * <b>Amac: </b> Oid'si veya kodu verilen hesap sınıfı bilgilerini verir <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>ACC_CLASS OR ACC_CLASS_OID <br>
	 * <b>Output:</b>ACC_CLASS_OID, ACC_CLASS, ACC_CLASS_DESC
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ACC_CLASS)
	public SP getAccClass(SP spBag) throws KSPException {

		Session session = null;
		SP outBag = new SP();
		try {
			session = HibernateUtil.getSession();
			String accClass = spBag.existsKey("ACC_CLASS") ? spBag.getAsString("ACC_CLASS") : "";
			String accClassOid = spBag.existsKey("ACC_CLASS_OID") ? spBag.getAsString("ACC_CLASS_OID") : "";
			Query<?> query = null;
			if (!accClass.equals("")) {
				query = session.createQuery("select ac from AccountClass ac where ac.accClass=:accClass");
				query.setParameter("accClass", accClass);
			}
			else if (!accClassOid.equals("")) {
				query = session.createQuery("select ac from AccountClass ac where ac.objid=:accClassOid");
				query.setParameter("accClassOid", accClassOid);
			}
			if (null != query) {
				List list = query.list();
				if (list.size() > 0) {
					AccountClass accountClass = (AccountClass) list.get(0);
					outBag.put("ACC_CLASS_OID", accountClass.getObjid());
					outBag.put("ACC_CLASS", accountClass.getAccClass());
					outBag.put("ACC_CLASS_DESC", accountClass.getAccClassDesc());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_HAS_REGISTRY <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>ACC_NO_OID <br>
	 * <b>Output:</b>STATUS
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP hasRegistry(String accNoOid) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			spout.put("STATUS", HAYIR);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			        "select ai.objid " +
			                "from AccountIdentity ai " +
			                "where ai.account.objid = :account");
			query.setParameter("account", accNoOid);
			query.setMaxResults(1);
			List list = query.list();
			if (list.size() > 0) {
				spout.put("STATUS", EVET);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi:</b>VALIDATE_ACCOUNT_BY_REG_NO <br>
	 * <b>Amac: </b> Belirli bir yatirimcinin, belirli bir üyede belirtilen bir hesabi olup olmadigini anlamaya yönelik servis. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>REG_NO, MBR_ID, ACC_NO <br>
	 * <b>Output:</b>RESULT (TRUE, FALSE)
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.VALIDATE_ACCOUNT_BY_REG_NO)
	public SP validateAccountByRegNo(SP spBag) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			int regNo = spBag.get("REG_NO").toInteger();
			String mbrId = spBag.getAsString(PARAM_KEY_MBR_ID);
			String accNo = spBag.getAsString("ACC_NO");
			session = HibernateUtil.getSession();
			String querySql = "from AccountIdentity as accIdentity, AccsInMbr as aim " +
			        "where accIdentity.investor.registryNo = :criRegisterNumber and " +
			        "accIdentity.account.objid = aim.account.objid and " +
			        "aim.memberByMbrIdOid.mbrId like :mbrId and " +
			        "aim.mbrAccNo = :mbrAccNo";
			Query<?> query = session.createQuery(querySql);
			query.setParameter("criRegisterNumber", regNo);
			query.setParameter("mbrId", mbrId);
			query.setParameter("mbrAccNo", accNo);
			query.setMaxResults(1);
			List list = query.list();
			if (list.size() > 0) {
				spout.put(PARAM_KEY_RESULT, "TRUE");
			}
			else {
				spout.put(PARAM_KEY_RESULT, "FALSE");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi:</b>SERVICE_HAS_INVESTOR_BALANCE <br>
	 * <b>Amac: </b>Sicile ait hesaplarda bakiye var mi kontrolunu yapar. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>REG_NO <br>
	 * <b>Output:</b>PARTNER_PCT, ACC_BAN_STAT, JOINT_ACC, MBR_ID, MBR_ACC_NO, HAS_ACC_BALANCE, H_CHK, HAS_COLL_BALANCE, R_CHK, CSD_ACC_ID_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HAS_INVESTOR_BALANCE)
	public SP hasInvestorBalance(SP in) throws KSPException {
		SP out = new SP();
		Iterator accIdentities = null;
		try {
			String regNo = in.get("REG_NO").toString();
			Investor inv = AccountUtil.getInvestorByRegNo(regNo);
			if (inv == null || StringUtils.equals(inv.getInvStat(), KSPConstants.PASIF))
				throw new KSPException(ErrorConstants.TM656_errorCode, "");
			accIdentities = inv.getAccountIdentities().iterator();
			int row = 0;
			while (accIdentities.hasNext()) {
				AccountIdentity accIdentity = (AccountIdentity) accIdentities.next();
				out.put("ACCOUNTS", row, "PARTNER_PCT", accIdentity.getPartnerPct().toString());
				out.put("ACCOUNTS", row, "ACC_BAN_STAT", accIdentity.getAccount().getAccBannedStat());

				String jointAccStr = KSPConstants.TEKIL_HESAP.equals(accIdentity.getAccount().getJointAcc()) ? "Tekil" : "Müşterek";
				out.put("ACCOUNTS", row, "JOINT_ACC", jointAccStr);

				AccsInMbr aim = accIdentity.getAccount().getAccsInMbrs();
				out.put("ACCOUNTS", row, PARAM_KEY_MBR_ID, aim.getMemberByMbrIdOid().getMbrId());
				out.put("ACCOUNTS", row, "MBR_ACC_NO", aim.getMbrAccNo());

				// Bakiye var/yok belirlenmesi için Rehin bakiyeleri de dikkate
				// alınır (PRT-13691)
				// Önce rehin alınan/verilen bakiye hariç bakiye bulunur ve
				// hesap bakiyesi var/yok belirlenir.
				boolean hasBalance = AccountUtil.hasAccountBalance(aim.getAccount().getObjid());
				String hasAccBalanceStr = hasBalance ? "Var" : "Yok";
				out.put("ACCOUNTS", row, "HAS_ACC_BALANCE", hasAccBalanceStr);
				out.put("ACCOUNTS", row, "H_CHK", hasBalance);

				// Rehin alınan/verilen bakiye hariç bakiye yoksa rehin
				// gönderilmiş bakiyeye bakılır. (PRT-13691)
				boolean hasPlBalance = AccountUtil.hasAccountPlBalance(aim.getAccount().getObjid());
				String hasPlBalanceStr = hasPlBalance ? "Var" : "Yok";
				out.put("ACCOUNTS", row, "HAS_COLL_BALANCE", hasPlBalanceStr);
				out.put("ACCOUNTS", row, "R_CHK", hasPlBalance);
				out.put("ACCOUNTS", row, "CSD_ACC_ID_OID", aim.getAccount().getObjid());
				row++;

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return out;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_FIND_PORTFOLIO_MNG_AUTH <br>
	 * <b>Amac: </b>Uyelere ait 2 ve 9 sinifli hesaplari ve hareket varsa bilgilerini doner. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>ACC_OID <br>
	 * <b>Output:</b>OP_DATE,MBR_ID_OID,AUTHORIZATION_TYPE,EXPLANATION
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_FIND_PORTFOLIO_MNG_AUTH)
	public SP findPortfolioMngAuth(SP inSp) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		SP mbrSp = new SP();
		SP outSp = new SP();
		try {

			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_AUTH_TYPE);
			mbrSp.put("AUTH_TYPE", "PORTFOLIO_MNG_AUTH");
			mbrSp = ServiceExecuter.execute(mbrSp);
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			AccountClass accClass2 = AccountUtil.getAccClassByCode("2");

			String memberInfos[] = mbrSp.getAsString("MBR_MIC_DEF_LIST_MEMBER_FOR_SQL").split(",");

			StringBuilder sqlBuffer = new StringBuilder("");
			String sql = "";

			sqlBuffer.append("SELECT ");
			sqlBuffer.append(" a.objid as acc_objid, ");
			sqlBuffer.append("aim.mbr_acc_no as mbr_acc_no, mbr_id_oid as mbr_id_oid ");
			sqlBuffer.append("FROM   accounts a, accs_in_mbrs aim ");
			sqlBuffer.append("WHERE       a.objid = aim.csd_acc_id_oid ");
			sqlBuffer.append("AND A.ACC_CLASS_OID = ? ");

			sqlBuffer.append("AND mbr_id_oid in ( ");

			StringBuilder sb = new StringBuilder("");

			for (int i = 0; i < memberInfos.length; i++) {
				sb.append(" ?,");
			}

			String a = StringUtils.removeEnd(sb.toString(), ",");
			sqlBuffer.append(a);
			sqlBuffer.append(" ) ");

			sqlBuffer.append("AND a.record_status = 'A' ");
			sqlBuffer.append("AND aim.record_status = 'A' ");
			sql = sqlBuffer.toString();

			int sqlIndex = 0;
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(++sqlIndex, accClass2.getObjid());

			for (int i = 0; i < memberInfos.length; i++) {
				pstmt.setString(++sqlIndex, memberInfos[i]);
			}

			result = pstmt.executeQuery();

			int index = 0;

			while (result.next()) {
				SP instSp = new SP();
				instSp.put("MKK_INST_ACC_OID", result.getString("acc_objid"));
				instSp.put("MBR_ID_OID", result.getString("mbr_id_oid"));
				instSp.put("VL_END_DATE", MKKDateTimeUtil.addDays(-1).toString());
				instSp.setServiceName(MksServiceEnum.INSTRUCTION_ACCOUNT_HAS_ANY_TRANSACTION);
				instSp = ServiceExecuter.execute(instSp);

				if (instSp.get("MKK_INST_EXIST").toBoolean()) {
					outSp.put("TABLE", index, "OP_DATE", MKKDateTimeUtil.addDays(-1).toString());
					outSp.put("TABLE", index, "MBR_ID_OID", result.getString("mbr_id_oid"));
					outSp.put("TABLE", index, "AUTHORIZATION_TYPE", "PORTFOLIO_MNG_AUTH");
					outSp.put("TABLE", index++, "EXPLANATION", result.getString("mbr_acc_no") + "/" + accClass2.getAccClass());
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return outSp;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_DELETED_MBR_ACCNO <br>
	 * <b>Amac: </b>Bir hesap ve üyeye ait, yatırımcı hesap numarasını verir. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MEMBER_ID ve (CSD_ACC_ID veya ACC_OID) <br>
	 * <b>Output:</b>ACC_NO
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static DeletedAccounts getDeletedMbrAccNo(String mbrIdOid, String mbrAccNo) throws KSPException {
		Session session = null;
		DeletedAccounts delAcc = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = null;

			query = session.createQuery("select acc from DeletedAccounts acc "
			        + "where acc.mbrIdOid = :mbrIdOid "
			        + " and acc.mbrAccNo = :mbrAccNo  "
			        + " order by acc.deleteDate desc ,acc.deleteTime desc ");

			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("mbrAccNo", mbrAccNo);

			List list = query.list();
			if (list.size() > 0) {
				delAcc = (DeletedAccounts) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return delAcc;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_DELETED_ACCOUNTS_INVESTOR <br>
	 * <b>Amac: </b>Bir hesap ve üyeye ait, yatırımcı hesap numarasını verir. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>MEMBER_ID ve (CSD_ACC_ID veya ACC_OID) <br>
	 * <b>Output:</b>ACC_NO
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static List getDeletedAccountInvestorsByDeletedAccount(DeletedAccounts deletedAccount) throws KSPException {
		Session session = null;
		List list = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			query = session.createQuery("select dai from DeletedAccountsInvestors dai where dai.deletedAccounts.objid = :objid ");
			query.setParameter("objid", deletedAccount.getObjid());
			list = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return list;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_TH104ACCOUNTS_BY_CSD <br>
	 * <b>Amac: </b>AccIdOid si verilen TH104 hesaplarını döner <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>CSD_ACC_ID_OID <br>
	 * <b>Output:</b>PARTNER_PCT,ACC_BAN_STAT,JOINT_ACC,MBR_ID MBR_ACC_NO,CSD_ACC_ID_OID,REGISTRY_OID,HAS_ACC_BALANCE,H_CHK, HAS_COLL_BALANCE,R_CHK,CSD_ACC_ID_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_TH104ACCOUNTS_BY_CSD)
	public SP getTH104AccountsByCsdAccIdOid(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator accIdentities = null;
		try {
			session = HibernateUtil.getSession();
			Query qAccountIdentities = session
			        .createQuery("select accIdentity from AccountIdentity accIdentity where accIdentity.account.objid =:csdAccIdOid");
			qAccountIdentities.setParameter("csdAccIdOid", spin.getAsString("CSD_ACC_ID_OID"));
			accIdentities = qAccountIdentities.iterate();
			int row = 0;
			while (accIdentities.hasNext()) {
				AccountIdentity accIdentity = (AccountIdentity) accIdentities.next();
				spout.put("ACCOUNTS", row, "PARTNER_PCT", accIdentity.getPartnerPct().toString());
				spout.put("ACCOUNTS", row, "ACC_BAN_STAT", accIdentity.getAccount().getAccBannedStat());

				String jointAccStr = KSPConstants.TEKIL_HESAP.equals(accIdentity.getAccount().getJointAcc()) ? "Tekil" : "Müşterek";
				spout.put("ACCOUNTS", row, "JOINT_ACC", jointAccStr);

				AccsInMbr aim = accIdentity.getAccount().getAccsInMbrs();
				spout.put("ACCOUNTS", row, PARAM_KEY_MBR_ID, aim.getMemberByMbrIdOid().getMbrId());
				spout.put("ACCOUNTS", row, "MBR_ACC_NO", aim.getMbrAccNo());
				spout.put("ACCOUNTS", row, "CSD_ACC_ID_OID", aim.getAccount().getObjid());
				spout.put("ACCOUNTS", row, "REGISTRY_OID", accIdentity.getInvestor().getObjid());
				// Bakiye var/yok belirlenmesi için Rehin bakiyeleri de dikkate
				// alınır (PRT-13691)
				// Önce rehin alınan/verilen bakiye hariç bakiye bulunur ve
				// hesap bakiyesi var/yok belirlenir.
				boolean hasBalance = AccountUtil.hasAccountBalance(aim.getAccount().getObjid());
				String hasAccBalanceStr = hasBalance ? "Var" : "Yok";
				spout.put("ACCOUNTS", row, "HAS_ACC_BALANCE", hasAccBalanceStr);
				spout.put("ACCOUNTS", row, "H_CHK", hasBalance);

				// Rehin alınan/verilen bakiye hariç bakiye yoksa rehin
				// gönderilmiş bakiyeye bakılır. (PRT-13691)
				boolean hasPlBalance = AccountUtil.hasAccountPlBalance(aim.getAccount().getObjid());
				String hasPlBalanceStr = hasPlBalance ? "Var" : "Yok";
				spout.put("ACCOUNTS", row, "HAS_COLL_BALANCE", hasPlBalanceStr);
				spout.put("ACCOUNTS", row, "R_CHK", hasPlBalance);
				spout.put("ACCOUNTS", row, "CSD_ACC_ID_OID", aim.getAccount().getObjid());
				row++;
				HibernateUtil.evict(aim);
				HibernateUtil.evict(accIdentity);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(accIdentities);

		}
		return spout;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_GET_DORMANT_ACCOUNT <br>
	 * <b>Amac: </b>Oid si verilen Dormant hesabını döner <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>DOR_ACC_OID <br>
	 * <b>Output:</b>OP_DATE
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_DORMANT_ACCOUNT)
	public SP getDormantAccount(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select da from DormantAccount da " +
			        "where da.objid = :objid ");

			query.setParameter("objid", spin.getAsString("DOR_ACC_OID"));
			List list = query.list();
			if (list.size() > 0) {
				DormantAccount da = (DormantAccount) list.get(0);
				spout.put("OP_DATE", MKKDateTimeUtil.formatAsMKKDate(da.getOpDate()));
				HibernateUtil.evict(da);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_TH104INSTRUCTIONS_BY_DORACCOID <br>
	 * <b>Amac: </b>DorAccInstructions listesini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>DOR_ACC_OID veya (RCV_MBR_ID,RCV_MBR_ACC_NO) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>DOR_ACC_INST_OID,INST_ID,INST_CODE,SDR_MBR_ID SDR_MBR_ACC_NO,SDR_CSD_ACC_ID_OID,SDR_SUB_ACC_CODE,RCV_MBR_ID, RCV_MBR_ACC_NO
	 * RCV_SUB_ACC_CODE,INST_STAT,MIC,ISIN,ADD_DEF_CODE,AMOUNT,REMAINDER, VL_START_DATE,VL_START_TIME,VL_END_DATE,VL_END_TIME,PRIORITY
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_TH104INSTRUCTIONS_BY_DORACCOID)
	public SP getDorAccInstructions(SP spin) throws KSPException {
		SP spout = new SP();
		SP spInst = null;
		try {

			String dorAccOid = spin.get("DOR_ACC_OID").toString();
			String fltrRcvMbrId = spin.existsKey("RCV_MBR_ID") ? spin.getAsString("RCV_MBR_ID") : ""; // filtrelenecek
			// üye
			String fltrRcvMbrAccNo = spin.existsKey("RCV_MBR_ACC_NO") ? spin.getAsString("RCV_MBR_ACC_NO") : ""; // filtrelenecek
			// üye
			// hesap
			// no

			SP spTemp = new SP();
			spTemp.setServiceName(MksServiceEnum.INSTRUCTION_GET_DOR_ACC_INSTRUCTION_LIST);
			spTemp.put("DOR_ACC_OID", dorAccOid);
			spInst = ServiceExecuter.executeInNewTx(spTemp);
			spTemp.clear();

			String dorAccInstOid = null;
			String instId = null;
			String instCode = null;
			String sdrMbrId = null;
			String sdrMbrAccNo = null;
			String sdrSubAccCode = null;
			String rcvMbrId = null;
			String rcvMbrAccNo = null;
			String rcvSubAccCode = null;
			String instStat = null;
			String isin = null;
			String mic = null;
			String addDefCode = null;
			String amount = null;
			String remainder = null;
			Date vlStartDate = null;
			String vlStartTime = null;
			Date vlEndDate = null;
			String vlEndTime = null;
			String priority = null;
			int fltrIndex = 0;

			for (int i = 0; i < spInst.getSize("TABLE"); i++) {

				dorAccInstOid = spInst.getAsString("TABLE", i, "DOR_ACC_INST_OID");
				instId = spInst.getAsString("TABLE", i, "INST_ID");
				instCode = spInst.getAsString("TABLE", i, "INST_CODE");
				sdrMbrId = spInst.getAsString("TABLE", i, "SDR_MBR_ID");
				sdrMbrAccNo = spInst.getAsString("TABLE", i, "SDR_MBR_ACC_NO");
				sdrSubAccCode = spInst.getAsString("TABLE", i, "SDR_SUB_ACC_CODE");
				rcvMbrId = spInst.getAsString("TABLE", i, "RCV_MBR_ID");
				rcvMbrAccNo = spInst.getAsString("TABLE", i, "RCV_MBR_ACC_NO");
				rcvSubAccCode = spInst.getAsString("TABLE", i, "RCV_SUB_ACC_CODE");
				instStat = spInst.getAsString("TABLE", i, "INST_STAT");
				mic = spInst.getAsString("TABLE", i, "MIC");
				isin = spInst.getAsString("TABLE", i, "ISIN");
				addDefCode = spInst.getAsString("TABLE", i, "ADD_DEF_CODE");
				amount = spInst.getAsString("TABLE", i, "AMOUNT");
				remainder = spInst.getAsString("TABLE", i, "REMAINDER");
				vlStartDate = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString(spInst.getAsString("TABLE", i, "VL_START_DATE"));
				vlStartTime = spInst.getAsString("TABLE", i, "VL_START_TIME");
				vlEndDate = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString(spInst.getAsString("TABLE", i, "VL_END_DATE"));
				vlEndTime = spInst.getAsString("TABLE", i, "VL_END_TIME");
				priority = spInst.getAsString("TABLE", i, "PRIORITY");

				SP spAcc = null;
				spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				spTemp.put("MEMBER_ID", sdrMbrId);
				spTemp.put("ACC_NO", sdrMbrAccNo);
				spAcc = ServiceExecuter.execute(spTemp);
				String sdrCsdAccIdOid = spAcc.getAsString("ACC_OID");

				if (!"".equals(fltrRcvMbrId) && !"".equals(fltrRcvMbrAccNo)) {
					if (fltrRcvMbrId.equals(rcvMbrId) && fltrRcvMbrAccNo.equals(rcvMbrAccNo)) {
						spout.put("INST_TABLE", fltrIndex, "DOR_ACC_INST_OID", dorAccInstOid);
						spout.put("INST_TABLE", fltrIndex, "INST_ID", instId);
						spout.put("INST_TABLE", fltrIndex, "INST_CODE", instCode);
						spout.put("INST_TABLE", fltrIndex, "SDR_MBR_ID", sdrMbrId);
						spout.put("INST_TABLE", fltrIndex, "SDR_MBR_ACC_NO", sdrMbrAccNo);
						spout.put("INST_TABLE", fltrIndex, "SDR_CSD_ACC_ID_OID", sdrCsdAccIdOid);
						spout.put("INST_TABLE", fltrIndex, "SDR_SUB_ACC_CODE", sdrSubAccCode);
						spout.put("INST_TABLE", fltrIndex, "RCV_MBR_ID", rcvMbrId);
						spout.put("INST_TABLE", fltrIndex, "RCV_MBR_ACC_NO", rcvMbrAccNo);
						spout.put("INST_TABLE", fltrIndex, "RCV_SUB_ACC_CODE", rcvSubAccCode);
						spout.put("INST_TABLE", fltrIndex, "INST_STAT", instStat);
						spout.put("INST_TABLE", fltrIndex, "MIC", mic);
						spout.put("INST_TABLE", fltrIndex, "ISIN", isin);
						spout.put("INST_TABLE", fltrIndex, "ADD_DEF_CODE", addDefCode);
						spout.put("INST_TABLE", fltrIndex, "AMOUNT", amount);
						spout.put("INST_TABLE", fltrIndex, "REMAINDER", remainder);
						spout.put("INST_TABLE", fltrIndex, "VL_START_DATE", MKKDateTimeUtil.formatAsDateDot(vlStartDate));
						spout.put("INST_TABLE", fltrIndex, "VL_START_TIME", new MKKDateTime(vlStartTime).toTimeString(":"));
						spout.put("INST_TABLE", fltrIndex, "VL_END_DATE", MKKDateTimeUtil.formatAsDateDot(vlEndDate));
						spout.put("INST_TABLE", fltrIndex, "VL_END_TIME", new MKKDateTime(vlEndTime).toTimeString(":"));
						spout.put("INST_TABLE", fltrIndex, "PRIORITY", priority);
						fltrIndex++;
					}
				}
				else {
					spout.put("INST_TABLE", i, "DOR_ACC_INST_OID", dorAccInstOid);
					spout.put("INST_TABLE", i, "INST_ID", instId);
					spout.put("INST_TABLE", i, "INST_CODE", instCode);
					spout.put("INST_TABLE", i, "SDR_MBR_ID", sdrMbrId);
					spout.put("INST_TABLE", i, "SDR_MBR_ACC_NO", sdrMbrAccNo);
					spout.put("INST_TABLE", i, "SDR_CSD_ACC_ID_OID", sdrCsdAccIdOid);
					spout.put("INST_TABLE", i, "SDR_SUB_ACC_CODE", sdrSubAccCode);
					spout.put("INST_TABLE", i, "RCV_MBR_ID", rcvMbrId);
					spout.put("INST_TABLE", i, "RCV_MBR_ACC_NO", rcvMbrAccNo);
					spout.put("INST_TABLE", i, "RCV_SUB_ACC_CODE", rcvSubAccCode);
					spout.put("INST_TABLE", i, "INST_STAT", instStat);
					spout.put("INST_TABLE", i, "MIC", mic);
					spout.put("INST_TABLE", i, "ISIN", isin);
					spout.put("INST_TABLE", i, "ADD_DEF_CODE", addDefCode);
					spout.put("INST_TABLE", i, "AMOUNT", amount);
					spout.put("INST_TABLE", i, "REMAINDER", remainder);
					spout.put("INST_TABLE", i, "VL_START_DATE", MKKDateTimeUtil.formatAsDateDot(vlStartDate));
					spout.put("INST_TABLE", i, "VL_START_TIME", new MKKDateTime(vlStartTime).toTimeString(":"));
					spout.put("INST_TABLE", i, "VL_END_DATE", MKKDateTimeUtil.formatAsDateDot(vlEndDate));
					spout.put("INST_TABLE", i, "VL_END_TIME", new MKKDateTime(vlEndTime).toTimeString(":"));
					spout.put("INST_TABLE", i, "PRIORITY", priority);
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_WEB_GET_ACCS_BY_REGNO_AND_MBRID <br>
	 * <b>Amac: </b>RegNo ve MbrId verilen Hesabı DÖner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REG_NO,MBR_ID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>PARTNER_PCT,ACC_NO,OPENING_DATE,MEMBER_ID, MBR_ACC_STAT,CLOSING_DATE,ACC_OID,ACC_CLASS,OPENING_REASON_DESC, ACC_TYPE,PARTNERSHIP_TYPE,BLOCKAGE_FLAG,OP_STAT,BANNED_STAT,
	 * ACC_CLASS_DESC,MBR_CLASS_CODE,IBAN
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_GET_ACCS_BY_REGNO_AND_MBRID)
	public SP getAccByRegNoAndMbrId(SP spBag) throws KSPException {

		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			Integer registryNo = spBag.get("REG_NO").toInteger();
			String mbrId = spBag.getAsString(PARAM_KEY_MBR_ID);

			Query<?> query = session.createQuery("select aim.account.jointAcc, ai.partnerPct " +
			        ", aim.mbrAccNo, aim.account.openingDate, aim.memberByMbrIdOid.mbrId, " +
			        "aim.mbrAccStat, aim.account.closingDate, aim.account.objid, " +
			        "aim.account.accountClass.accClass, aim.account.reasonCode.reasonDesc, " +
			        "aim.account.accType, aim.account.accPartnershipType, " +
			        "aim.account.yatirimciBlokaj, aim.account.accOpStat, " +
			        "aim.account.accBannedStat, aim.account.accountClass.accClassDesc, " +
			        "aim.memberByMbrIdOid.memberClass.mbrClassCode, " +
			        "aim.iban " +
			        "from AccountIdentity ai,AccsInMbr aim " +
			        "where ai.investor.registryNo = :registryNo and ai.account=aim.account " +
			        "and aim.memberByMbrIdOid.mbrId = :mbrId " +
			        "order by aim.memberByMbrIdOid.memberClass.mbrClassCode,aim.memberByMbrIdOid.mbrId,aim.mbrAccNo asc ");
			query.setParameter("registryNo", registryNo);
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				oBag.put("TABLE", i, "JOINT_ACC", (String) row[0]);
				oBag.put("TABLE", i, "PARTNER_PCT", (BigDecimal) row[1]);
				oBag.put("TABLE", i, "ACC_NO", (String) row[2]);
				oBag.put("TABLE", i, "OPENING_DATE", (String) row[3]);
				oBag.put("TABLE", i, "MEMBER_ID", (String) row[4]);
				oBag.put("TABLE", i, "MBR_ACC_STAT", (String) row[5]);
				oBag.put("TABLE", i, "CLOSING_DATE", (String) row[6]);
				oBag.put("TABLE", i, "ACC_OID", (String) row[7]);
				oBag.put("TABLE", i, "ACC_CLASS", (String) row[8]);
				oBag.put("TABLE", i, "OPENING_REASON_DESC", (String) row[9]);
				oBag.put("TABLE", i, "ACC_TYPE", (String) row[10]);
				oBag.put("TABLE", i, "PARTNERSHIP_TYPE", (String) row[11]);
				oBag.put("TABLE", i, "BLOCKAGE_FLAG", (String) row[12]);
				oBag.put("TABLE", i, "OP_STAT", (String) row[13]);
				oBag.put("TABLE", i, "BANNED_STAT", (String) row[14]);
				oBag.put("TABLE", i, "ACC_CLASS_DESC", (String) row[15]);
				oBag.put("TABLE", i, "MBR_CLASS_CODE", (String) row[16]);
				oBag.put("TABLE", i, "IBAN", (String) row[17]);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	public static boolean isInvestorsAccClassExist(String registryNo) throws KSPException {

		Session session = null;
		boolean exist = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ai.account.accountClass.accClass from AccountIdentity ai " +
			        "where ai.investor.registryNo = :registryNo");
			query.setParameter("registryNo", Integer.parseInt(registryNo));
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				String accClass = list.get(i).toString();
				if (StringUtils.equals(accClass, KSPConstants.AK_PORTFOY_HESABI)) {
					exist = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return exist;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_MBR_ISSUE_CLASS <br>
	 * <b>Amac: </b>MbrId ile MbrIssueClass tablosundaki değerleri geri döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MBR_ID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>STOCK, MUTUAL_FUND, EXCHANGE_FUND_INVESTMENT, DIBS, VARANT, VDMK, PRIVATE_SEC_DEBT_TOOL, TEST, OTHER
	 * </ul>
	 * 
	 * @param spBag Girdi parametrelerini tutan SP nesnesi
	 * @return spOut Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_MBR_ISSUE_CLASS)
	public SP getMbrIssueClass(SP spBag) throws KSPException {
		Session session = null;
		List list = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mic from MbrIssueClass mic where mic.member.mbrId = :mbrId");
			query.setParameter("mbrId", spBag.getAsString(PARAM_KEY_MBR_ID));
			query.setMaxResults(1);
			list = query.list();
			if (list.size() == 1) {
				MbrIssueClass mice = (MbrIssueClass) list.get(0);
				spBag.put("STOCK", mice.getHisseSenedi());
				spBag.put("MUTUAL_FUND", mice.getYatirimFonu());
				spBag.put("EXCHANGE_FUND_INVESTMENT", mice.getBorsaYatirimFonu());
				spBag.put("DIBS", mice.getDibs());
				spBag.put("VARANT", mice.getVarant());
				spBag.put("VDMK", mice.getVdk());
				spBag.put("PRIVATE_SEC_DEBT_TOOL", mice.getOzelSektorBorclanmaAraci());
				spBag.put("TEST", mice.getTest());
				spBag.put("OTHER", mice.getDiger());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_SUBACCOUNT_TRANSFER <br>
	 * <b>Amac: </b> SUB_ACCS_AUTH tablosundan transfer yapılabilecek alt hesapları döndürür <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MSG_FUNCTION_OID, SDR_SUBACC_CODE_OID, RCV_SUBACC_CODE_OID, IN_OUT_FLAG <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>TABLE</b>: RCV_SUBACC_CODE_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_SUBACCOUNT_TRANSFER)
	public SP getSubAccountTransfer(SP spBag) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			SubAccsAuth subAccAuth = null;
			String sdrSubAccCodeOid = spBag.existsKey("SDR_SUBACC_CODE_OID") ? spBag.getAsString("SDR_SUBACC_CODE_OID") : "";
			String rcvSubAccCodeOid = spBag.existsKey("RCV_SUBACC_CODE_OID") ? spBag.getAsString("RCV_SUBACC_CODE_OID") : "";
			Query<?> query = session.createQuery("select subAccAuth from SubAccsAuth as subAccAuth " +
			        "where subAccAuth.msgFunctionOid =:msgFunctionOid " +
			        "and subAccAuth.sdrSubAccCodeOid like nvl(:sdrSubAccCodeOid, '%') " +
			        "and subAccAuth.rcvSubAccCodeOid like nvl(:rcvSubAccCodeOid, '%') " +
			        "and subAccAuth.inOutFlag =:inOutFlag");
			query.setParameter("msgFunctionOid", spBag.getAsString("MSG_FUNCTION_OID"));
			query.setParameter("sdrSubAccCodeOid", sdrSubAccCodeOid);
			query.setParameter("rcvSubAccCodeOid", rcvSubAccCodeOid);
			query.setParameter("inOutFlag", spBag.getAsString("IN_OUT_FLAG"));
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				subAccAuth = (SubAccsAuth) list.get(i);
				spOut.put("TABLE", i, "RCV_SUBACC_CODE_OID", subAccAuth.getRcvSubAccCodeOid());
				spOut.put("TABLE", i, "SDR_SUBACC_CODE_OID", subAccAuth.getSdrSubAccCodeOid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>GET_SUBACCOUNT_FROM_OID <br>
	 * <b>Amac: </b> OID aracılığıyla alt hesap kaydını bulur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>subAccOid <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>subAccOid,subAccCode,subAccDesc,subAccPriority
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
	public SP getSubAccountFromOid(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			SubAccount subAcc = null;
			if (spin.existsKey("subAccOid")) {
				subAcc = CacheHelper.getCacheByOid(spin.getAsString("subAccOid"), SubAccount.class);
			}
			else {
				throw new KSPException("SubAccOid anahtarlarından birisi mevcut olmalıdır");
			}

			if (subAcc == null) {
				throw new KSPException(ErrorConstants.Y007_errorCode, "subAcc tanımlı değil");
			}

			spout.put("subAccOid", subAcc.getObjid());
			spout.put("subAccCode", subAcc.getSubAccCode());
			spout.put("subAccDesc", subAcc.getSubAccDesc());
			spout.put("subAccPriority", subAcc.getDistressPriority().toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;

	}

	/**
	 * <b>Servis adi: </b>GET_SUBACCOUNT_FROM_CODE <br>
	 * <b>Amac: </b>Alt hesap kodu aracılığıyla alt hesap kaydını bulur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>subAccCode <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>subAccOid,subAccCode,subAccDesc,subAccPriority
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.GET_SUBACCOUNT_FROM_CODE)
	public SP getSubAccountFromCode(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			SubAccount subAcc = null;
			if (spin.existsKey("subAccCode")) {
				subAcc = new SubAccountModel().findBySubAccCode(spin.getAsString("subAccCode"));
			}
			else {
				throw new KSPException("SubAccKod anahtarlarından birisi mevcut olmalıdır");
			}

			if (subAcc == null) {
				throw new KSPException(ErrorConstants.Y007_errorCode, "subAcc tanımlı değil", new String[] { spin.getAsString("subAccCode") });
			}
			spout.put("subAccOid", subAcc.getObjid());
			spout.put("subAccCode", subAcc.getSubAccCode());
			spout.put("subAccDesc", subAcc.getSubAccDesc());
			if (subAcc.getDistressPriority() == null) {
				spout.put("subAccPriority", "");
			}
			else {
				spout.put("subAccPriority", subAcc.getDistressPriority().toString());
			}
			return spout;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_SUBACCOUNTS <br>
	 * <b>Amac: </b>Tum althesaplari dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>SUB_ACC_CODE, SUB_ACC_OID, SUB_ACC_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP getAllSubAccounts(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			SubAccount subAcc = null;
			Object[] arr = CacheHelper.getCacheAllByCacheName(SubAccount.class);

			for (int i = 0; i < arr.length; i++) {
				subAcc = (SubAccount) arr[i];
				spout.put("SUBACCOUNTS", i, "SUB_ACC_CODE", subAcc.getSubAccCode());
				spout.put("SUBACCOUNTS", i, "SUB_ACC_OID", subAcc.getObjid());
				spout.put("SUBACCOUNTS", i, "SUB_ACC_DESC", subAcc.getSubAccDesc());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_IS_SUB_ACC_AUTH_DEFINED <br>
	 * <b>Amac: </b>Tum althesaplari dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MSG_FUNC_OID,SEND_SUB_ACC_OID,RCV_SUB_ACC_OID,IN_OUT_FLAG <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_IS_SUB_ACC_AUTH_DEFINED)
	public SP isSubAccsAuthDefined(SP spIn) throws KSPException {

		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String msgFuncOid = spIn.getAsString("MSG_FUNC_OID");
			String sendSubAccOid = spIn.getAsString("SEND_SUB_ACC_OID");
			String rcvSubAccOid = spIn.getAsString("RCV_SUB_ACC_OID");
			String inOutFlag = spIn.getAsString("IN_OUT_FLAG");

			Query<?> query = session.createQuery("select 1 from SubAccsAuth as sa where " +
			        "sa.msgFunctionOid 		= :msgFuncOid AND " +
			        "sa.sdrSubAccCodeOid 	= :sendSubAccOid AND " +
			        "sa.rcvSubAccCodeOid 	= :rcvSubAccOid and " +
			        "sa.inOutFlag			= :inOutFlag");
			query.setParameter("msgFuncOid", msgFuncOid);
			query.setParameter("sendSubAccOid", sendSubAccOid);
			query.setParameter("rcvSubAccOid", rcvSubAccOid);
			query.setParameter("inOutFlag", inOutFlag);

			List list = query.list();
			if (list.size() == 0 && !checkMkkBlockageAccTranfer(spIn, session)) {
				throw new KSPException(ErrorConstants.MY07_errorCode, "Alt hesap yetkisi yok");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	private boolean checkMkkBlockageAccTranfer(SP spIn, Session session) throws KSPException {
		MsgFunction msg = session.get(MsgFunction.class, spIn.getAsString("MSG_FUNC_OID"));

		if (!(msg.getMsgFunction().equals(KSPConstants.PURPOSE_NEW_TRANSFER) || msg.getMsgFunction().equals(KSPConstants.PURPOSE_NEW_TRANSFER_CSV))) {
			return false;
		}

		SubAccount subAccSender = session.get(SubAccount.class, spIn.getAsString("SEND_SUB_ACC_OID"));
		SubAccount subAccReceiver = session.get(SubAccount.class, spIn.getAsString("RCV_SUB_ACC_OID"));

		String userId = spIn.existsKey("SENDER") ? spIn.getAsString("SENDER") : "";

		SP spService = new SP();
		spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spService.put("USER_CODE", userId);
		SP spOut = ServiceExecuter.execute(spService);
		String mbrOid = spOut.getAsString("MBR_ID_OID"); // MBR_ID_OID
		Member mbr = session.get(Member.class, mbrOid);

		boolean isSenderAndReceiverSame = spIn.getAsString("SENDER_MEMBER_ID").equals(spIn.getAsString("RCV_MEMBER_ID"));
		boolean isSenderAndReceiverAccSame = spIn.getAsString("SENDER_INVESTOR_ACC_NO").equals(spIn.getAsString("RCV_INVESTOR_ACC_NO"));

		if (!(subAccSender.getSubAccCode().equals(KSPConstants.YATIRIMCI_BLOKAJ)
		        && subAccReceiver.getSubAccCode().equals(KSPConstants.SERBEST)
		        && mbr.getMbrId().equals(KSPConstants.MKK_CODE)))
			return false;

		if (!(isSenderAndReceiverSame && isSenderAndReceiverAccSame))
			throw new KSPException(ErrorConstants.KT214_errorCode, "Gönderen ve alan üye ve hesap bilgileri aynı olmalıdır!");

		return true;

	}

	/**
	 * <b>Servis adi: </b>MKK_HC16_FIND_SUB_ACC_PRIORITY <br>
	 * <b>Amac: </b>Alt hesap ve önceliklerini Verir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_HC_TABLO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MKK_HC_ALT_HESAP_KODU,MKK_HC_ALT_HESAP_ACIKLAMA, MKK_HC_ALT_HESAP_ONCELIK,MKK_HC_ALT_HESAP_OID
	 * </ul>
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC16_FIND_SUB_ACC_PRIORITY)
	public SP findDistressPriority(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			SubAccount subAcc = null;
			Object[] arr = CacheHelper.getCacheAllByCacheName(SubAccount.class);
			for (int i = 0; i < arr.length; i++) {
				subAcc = (SubAccount) arr[i];
				outSp.put("TABLO", i, "MKK_HC_ALT_HESAP_KODU", subAcc.getSubAccCode());
				outSp.put("TABLO", i, "MKK_HC_ALT_HESAP_ACIKLAMA", subAcc.getSubAccDesc());
				outSp.put("TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK", subAcc.getDistressPriority().toString());
				outSp.put("TABLO", i, "MKK_HC_ALT_HESAP_OID", subAcc.getObjid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_UPDATE_ACCOUNT <br>
	 * <b>Amac: </b>İlgili hesabın yasaklılık durumunu değiştirir. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>ACC_OID, ACC_BANN_STAT <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_ACCOUNT)
	public void updateAccount(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String accOid = spIn.getAsString("ACC_OID");
			String accBannStat = spIn.getAsString("ACC_BANN_STAT");// hesap
			// yasaklılık
			// durumu
			String msgIdOid = spIn.getAsString("MSG_ID_OID");//
			String opType = spIn.getAsString("OP_TYPE");//

			Account account = session.get(Account.class, accOid);

			if (account != null) {
				AccsInMbr aim = account.getAccsInMbrs();
				AccountUtil.createAccBanStatUpdateLog(msgIdOid, aim, account.getAccBannedStat(), accBannStat, opType);
				account.setAccBannedStat(accBannStat);
				session.update(account);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_UPDATE_ACCOUNTS_BY_REGISTRY_NO <br>
	 * <b>Amac: </b>İlgili hesabın yasaklılık durumunu değiştirir. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>REGISTRY_NO, MSG_ID_OID, OP_TYPE <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_ACCOUNTS_BY_REGISTRY_NO)
	public void updateAccountsByRegistryNo(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String registryNo = spIn.getAsString("REGISTRY_NO");
			String msgIdOid = spIn.getAsString("MSG_ID_OID");//
			String opType = spIn.getAsString("OP_TYPE");//

			Query<?> query = session.createQuery("select accIdentity.account "
			        + "from AccountIdentity accIdentity "
			        + "where accIdentity.account.accBannedStat   = :accBannedStat "
			        + "and accIdentity.investor.registryNo           = :registryNo ");

			query.setParameter("registryNo", registryNo);
			query.setParameter("accBannedStat", ISLEM_YASAKLI);
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Account account = (Account) list.get(i);
				AccsInMbr aim = account.getAccsInMbrs();

				AccountUtil.createAccBanStatUpdateLog(msgIdOid, aim, account.getAccBannedStat(), NORMAL_ISLEM_YAPABILIR, opType);

				account.setAccBannedStat(NORMAL_ISLEM_YAPABILIR);
				session.update(account);

			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_UPDATE_SETTLEMENT_MEMBER_CODE <br>
	 * <b>Amac: </b>3, 8, 10, 11 sınıfındaki hesapların değişen takas üye kodlarını günceller. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>OLD_MEMBER_ID, NEW_MEMBER_ID <br>
	 * <b>Output:</b>ACC_OID
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_SETTLEMENT_MEMBER_CODE)
	public SP updateSettlementMemberCode(SP spin) throws KSPException {
		String oldMbrId = spin.getAsString("OLD_MBR_ID");
		String newMbrId = spin.getAsString("NEW_MBR_ID");
		Session session = null;
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;
		try {

			session = HibernateUtil.getSession();
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String accClass3ObjId = AccountUtil.getAccClassByCode("3").getObjid();
			String accClass8ObjId = AccountUtil.getAccClassByCode("8").getObjid();
			String accClass10ObjId = AccountUtil.getAccClassByCode("10").getObjid();
			String accClass11ObjId = AccountUtil.getAccClassByCode("11").getObjid();

			String sqlHint = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_ACC_CLASS_HINT").getKeyValue();

			String sqlStr = "select " + sqlHint + " aim.objid " +
			        " FROM accs_in_mbrs aim, accounts acc" +
			        " WHERE aim.record_status = 'A'" +
			        " AND acc.record_status = 'A'" +
			        " AND aim.csd_acc_id_oid = acc.objid" +
			        " AND aim.ch_mbr_code = ?" +
			        " AND acc.acc_class_oid in (?,?,?,?)";

			stat = conn.prepareStatement(sqlStr);

			stat.setString(1, oldMbrId);
			stat.setString(2, accClass3ObjId);
			stat.setString(3, accClass8ObjId);
			stat.setString(4, accClass10ObjId);
			stat.setString(5, accClass11ObjId);

			rs = stat.executeQuery();

			while (rs.next()) {
				AccsInMbr accsInMbr = session.get(AccsInMbr.class, rs.getString(1));
				accsInMbr.setChMbrCode(newMbrId);
				session.update(accsInMbr);
				AccountUpdate au = new AccountUpdate();
				au.setAccInMbr(accsInMbr);
				au.setMbrUserOid(AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER_BY_USER_CODE(spin.getAsString("SENDER")).getAsString("USER_OID"));
				au.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(spin.getAsString("SENDER_MBR")));
				au.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				AccountLogOperation logOp = AccountUtil.getAccLogOperation(spin.getAsString("OP_TYPE"));
				au.setOperation(logOp);
				au.setOldChMbrCode(oldMbrId);
				au.setNewChMbrCode(newMbrId);
				session.save(au);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_WEB_UPDATE_ACCOUNT <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>OID, ACC_FAILURE_COUNT, ACC_PWD_STATUS, ACC_LAST_ACCESS_DATE, ACC_EXPIRE_DATE <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_UPDATE_ACCOUNT)
	public SP updateAccountforWeb(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Account account = null;
			String failureCount = null;
			String pwdStatus = null;
			String lastAccessDate = null;
			String expireDate = null;
			String accOid = spIn.getAsString("OID");
			account = session.get(Account.class, accOid);
			if (account != null) {
				if (spIn.existsKey("ACC_FAILURE_COUNT")) {
					failureCount = spIn.getAsString("ACC_FAILURE_COUNT");
					account.setFailureCount(failureCount);
				}
				if (spIn.existsKey("ACC_PWD_STATUS")) {
					pwdStatus = spIn.getAsString("ACC_PWD_STATUS");
					account.setPwdStatus(pwdStatus);
				}
				if (spIn.existsKey("ACC_LAST_ACCESS_DATE")) {
					lastAccessDate = spIn.getAsString("ACC_LAST_ACCESS_DATE");
					account.setLastAccessDate(lastAccessDate);
				}
				if (spIn.existsKey("ACC_EXPIRE_DATE")) {
					expireDate = spIn.getAsString("ACC_EXPIRE_DATE");
					account.setExpireDate(expireDate);
				}
				session.update(account);
				session.flush();
			}
			else {
				throw new KSPException(Y001_errorCode, "Hesap tanımlı olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi:</b>ACCOUNT_UPDATE_ACC_STAT_NOTIF <br>
	 * <b>Amac: </b> Hesap Durum Ekstresi basımına dair güncelleme yapar. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>REGISTRY_NO_OID,PRINT_STAT,ACCESS_STAT,POSTAL_BARCODE, NOTIF_ADDRESS <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_ACC_STAT_NOTIF)
	public SP updateAccStatNotif(SP spBag) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			String regNoOid = spBag.getAsString("REGISTRY_NO_OID");
			String accStatDate = spBag.getAsString("ACC_STAT_DATE");
			String printStat = spBag.getAsString("PRINT_STAT");
			String postalBarcode = spBag.getAsString("POSTAL_BARCODE");
			String address = spBag.getAsString("NOTIF_ADDRESS");

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select accStat from AccStatNotif as accStat " +
			        "where accStat.investor.objid = :regNoOid and " +
			        "accStat.accStatDate = to_date(:accStatDate,'yyyymmdd')");
			query.setParameter("regNoOid", regNoOid);
			query.setParameter("accStatDate", accStatDate);
			List list = query.list();
			if (list.size() > 0) {
				AccStatNotif accStatNotif = (AccStatNotif) list.get(0);
				accStatNotif.setPrintStat(printStat);
				accStatNotif.setPostalBarcode(postalBarcode);
				accStatNotif.setNotifAddress(address);
				accStatNotif.setPrintDate(new MKKDateTime(true).toDateString());
				session.update(accStatNotif);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>MKK_HC16_UPDATE_DISTRESS_PRIORITY <br>
	 * <b>Amac: </b>Haciz öncelik bilgisini günceller. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_HC_ALT_HESAP_OID,MKK_HC_ALT_HESAP_ONCELIK <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC16_UPDATE_DISTRESS_PRIORITY)
	public SP updateDistressPriority(SP inSp) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		try {
			SubAccount subAcc = null;
			session = HibernateUtil.getSession();
			int size = inSp.getSize("MKK_HC_TABLO");

			for (int i = 0; i < size; i++) {
				subAcc = CacheHelper.getCacheByOid(inSp.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_OID").toString(), SubAccount.class);
				subAcc.setDistressPriority(inSp.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK").toInteger());
				session.update(subAcc);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}

	/**
	 * <b>Servis adi:</b>INSIDER_UPDATE_REGISTRY_OID <br>
	 * <b>Amac: </b>Sicil bilgisine göre insider kaydını günceller <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>registryNoOid <br>
	 * <b>Output:</b>SP
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSIDER_UPDATE_REGISTRY_OID)
	public SP updateInsiderRegistry(SP inSP) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			        "select ie from Insider as ins, InsiderEntry as ie where ins.registryNoOid = :registryNoOid and ie.insider.objid = ins.objid and ie.isActive = :active ");
			query.setParameter("registryNoOid", inSP.getAsString("REGISTRY_OID"));
			query.setParameter("active", KSPConstants.ACTIVE);
			List list = query.list();
			Insider insider = null;
			InsiderEntry insiderEntry = null;

			if (list.size() > 0) {
				insiderEntry = (InsiderEntry) list.get(0);
				insider = insiderEntry.getInsider();
				insider.setRegistryNoOid(inSP.getAsString("NEW_REGISTRY_OID"));
				session.update(insider);
				session.flush();

				InsiderEntry newInsiderEntry = new InsiderEntry();
				newInsiderEntry.setDescription(insiderEntry.getDescription());
				newInsiderEntry.setEndDate(insiderEntry.getEndDate());
				newInsiderEntry.setInsider(insiderEntry.getInsider());
				newInsiderEntry.setIsActive(insiderEntry.getIsActive());
				newInsiderEntry.setMember(insiderEntry.getMember());
				newInsiderEntry.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				newInsiderEntry.setName(insiderEntry.getName());
				newInsiderEntry.setOpStat(insiderEntry.getOpStat());
				newInsiderEntry.setReason(insiderEntry.getReason());
				newInsiderEntry.setRegistryNoOid(inSP.getAsString("NEW_REGISTRY_OID"));
				newInsiderEntry.setStartDate(insiderEntry.getStartDate());
				newInsiderEntry.setSurname(insiderEntry.getSurname());
				newInsiderEntry.setTitle(insiderEntry.getTitle());
				newInsiderEntry.setUpDate(insiderEntry.getUpDate());
				newInsiderEntry.setResponsible(insiderEntry.getResponsible());
				session.save(newInsiderEntry);
				session.flush();

				insiderEntry.setIsActive(KSPConstants.PASSIVE);
				session.update(insiderEntry);
				session.flush();
			}
			else {
				query = session.createQuery(
				        "select ie from InsiderEntry as ie where ie.registryNoOid = :registryNoOid and ie.isActive = :active and ie.opStat = :opStat ");
				query.setParameter("registryNoOid", inSP.getAsString("REGISTRY_OID"));
				query.setParameter("active", KSPConstants.ACTIVE);
				query.setParameter("opStat", AccountConstants.OP_STAT_GR);
				list = query.list();

				if (list.size() > 0) {
					insiderEntry = (InsiderEntry) list.get(0);

					InsiderEntry newInsiderEntry = new InsiderEntry();
					newInsiderEntry.setDescription(insiderEntry.getDescription());
					newInsiderEntry.setEndDate(insiderEntry.getEndDate());
					newInsiderEntry.setInsider(insiderEntry.getInsider());
					newInsiderEntry.setIsActive(insiderEntry.getIsActive());
					newInsiderEntry.setMember(insiderEntry.getMember());
					newInsiderEntry.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					newInsiderEntry.setName(insiderEntry.getName());
					newInsiderEntry.setOpStat(insiderEntry.getOpStat());
					newInsiderEntry.setReason(insiderEntry.getReason());
					newInsiderEntry.setRegistryNoOid(inSP.getAsString("NEW_REGISTRY_OID"));
					newInsiderEntry.setStartDate(insiderEntry.getStartDate());
					newInsiderEntry.setSurname(insiderEntry.getSurname());
					newInsiderEntry.setTitle(insiderEntry.getTitle());
					newInsiderEntry.setUpDate(insiderEntry.getUpDate());
					session.save(newInsiderEntry);
					session.flush();

					insiderEntry.setIsActive(KSPConstants.PASSIVE);
					session.update(insiderEntry);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static boolean isInsiderExist(String registeryNoOid, String mbrIdOid) throws KSPException {
		Session session = null;
		ListIterator<?> iterator = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ins from Insider as ins where ins.registryNoOid = :registryNoOid and ins.member.objid = :mbrIdOid ");
			query.setParameter("registryNoOid", registeryNoOid);
			query.setParameter("mbrIdOid", mbrIdOid);

			iterator = query.list().listIterator();
			if (iterator.hasNext()) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/** CALL EDİLEN MKS SERVİSLER */

	/**
	 * ISIN kodu veya oid aracılığıyla ISIN bilgilerini getirir.
	 * 
	 * @param isinCode ISIN kodu
	 * @param isinOid ISIN OID
	 * @return ISIN bilgilerini içeren HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP call_SECURITIES_GET_ISIN(String isinCode, String isinOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		if (!isinCode.equals("")) {
			spIn.put("ISIN", isinCode);
		}
		else {
			spIn.put("ISIN_OID", isinOid);
		}
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_GET_DEFINED_ADD_DEF(String adddefCodeOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_OID", adddefCodeOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Gönderen aracılığıyla kullanıcı tipini bulur.
	 * 
	 * @param sender gönderen
	 * @return kullanıcı tipi
	 * @throws KSPException
	 */
	public static String call_ACCESS_CONTROL_GET_DEFINED_USER(String sender) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spIn.put("USER_CODE", sender);
		return ServiceExecuter.execute(spIn).getAsString("USER_TYPE");
	}

	/**
	 * Gönderen aracılığıyla kullanıcı tipini bulur.
	 * 
	 * @param sender gönderen
	 * @return kullanıcı tipi
	 * @throws KSPException
	 */
	private static SP call_ACCESS_CONTROL_GET_MESSAGE(String msgOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		spIn.put("MESSAGE_OID", msgOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Üye kodu ve portföy kodu aracılığıyla portföy açıklamasını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param prtfyCode portföy kodu
	 * @return portföy açıklaması
	 * @throws KSPException
	 */
	public static String call_SECURITIES_GET_PORTF_DESC(String mbrId, String prtfyCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_PORTF_CODE_DEFINED);
		spIn.put("MEMBER_CODE", mbrId);
		spIn.put("PORTF_CODE", prtfyCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("PORTF_DESC")) {
			return spOut.getAsString("PORTF_DESC");
		}
		else {
			return "";
		}
	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", userCode);
		spIn.put(PARAM_KEY_MBR_ID, mbrId);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Hesaba ilişkin intifa kaydı olup olmadığını kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ilişkin intifa kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_USUFRUCT_GET_USUFRUCT_BY_USUFRCUT_ACC_NO_OID(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.USUFRUCT_GET_USUFRUCT_BY_USUFRCUT_ACC_NO_OID);
		spIn.put("USUFRUCT_ACC_NO_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	/**
	 * Hesaba ilişkin rehin teminat kaydı olup olmadığını kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ilişkin rehin teminat kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_MKK_RT_IS_ACCOUNT_IN_PL_ENTRY(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_RT_IS_ACCOUNT_IN_PL_ENTRY);
		spIn.put("MKK_RT_ACC_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("MKK_RT_RESULT").toBoolean();
	}

	/**
	 * Hesaba ilişkin rehin teminat kaydı olup olmadığını kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ilişkin rehin teminat kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_MKK_RT_IS_ACCOUNT_IN_PL_ENTRY_TH20(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_RT_IS_ACCOUNT_IN_PL_ENTRY);
		spIn.put("MKK_RT_RCV_ACC_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("MKK_RT_RESULT").toBoolean();
	}

	/**
	 * Hesaba ilişkin rehin teminat kaydı olup olmadığını kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ilişkin rehin teminat kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_SV_IS_ACCOUNT_IN_DVP_CONTRACT(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SV_IS_ACCOUNT_IN_DVP_CONTRACT);
		spIn.put("CSD_ACC_ID_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXISTS").toBoolean();
	}

	/**
	 * Hesaba ilişkin rehin teminat kaydı olup olmadığını kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ilişkin rehin teminat kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_MKK_IS_ACCOUNT_IN_OHSP_CONTRACT_MAP(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_IS_ACCOUNT_IN_OHSP_CONTRACT_MAP);
		spIn.put("CSD_ACC_ID_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get(PARAM_KEY_RESULT).toBoolean();
	}

	/**
	 * Hesabın toplam bakiyesini bulur.
	 * 
	 * @param accOid hesap OID
	 * @return bakiye
	 * @throws KSPException
	 */
	public static BigDecimal call_INSTRUCTION_GET_BALANCE(String accOid) throws KSPException {
		SP spIn = new SP();
		BigDecimal balance = new BigDecimal(-1);
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("GET_ALL_BALANCES", "");
		spIn = ServiceExecuter.execute(spIn);
		if (spIn.existsAndNotBlank("TOTAL_BALANCE"))
			balance = spIn.get("TOTAL_BALANCE").toBigDecimal();
		return balance;
	}

	/**
	 * Hesaba ilişkin alım/satım işlemi olup olmadığını kontrol eder.
	 * 
	 * @param settDate takas tarihi
	 * @param mbrId üye kodu
	 * @param accNo hesap numarası
	 * @return hesaba ilişkin alım/satım işlemi varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_AS_HAS_INV_SETT_DC_RECORD(String settDate, String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.AS_HAS_INV_SETT_DC_RECORD);
		spIn.put("SETT_DATE", settDate);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	/**
	 * Hesaba ilişkin bilinmeyen paylar kaydi olup olmadigini kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ait bilinmeyen paylar kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_UNKNOWNSHARE_IS_ACCOUNT_AVAILABLE(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.UNKNOWNSHARE_IS_ACCOUNT_AVAILABLE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	/**
	 * Hesaba ilişkin kıymet transfer kaydi olup olmadigini kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ait bilinmeyen paylar kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_TRANSFER_IS_ACCOUNT_AVAILABLE(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.TRANSFER_GET_SECTRANSENTRIES_BY_ACCOID);
		spIn.put("ACCOUNT_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	/**
	 * Hesaba ilişkin yatırım fonu işlem kaydi olup olmadigini kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ait bilinmeyen paylar kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_MUTUALFUND_IS_ACCOUNT_AVAILABLE(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SERVICE_YF_ACCOUNT_HAS_MF_INSTRUCTION);
		spIn.put("ACCOUNT_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	/**
	 * Hesaba ilişkin GR durumunda yatırım fonu batch islemi olup olmadigini doner.
	 * 
	 * @param mbrId hesap MBR_ID
	 * @param mbrAccNo hesap MBR_ACC_NO
	 * @param opStat hesap OP_STAT
	 * @return hesaba ait GR durumunda Batch islemi kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_MUTUALFUND_HAS_NONCOMPLETED_BATCH_OPERATION(String mbrId, String mbrAccNo, String opStat) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MUTUALFUND_HAS_NONCOMPLETED_BATCH_OPERATION);
		spIn.put(PARAM_KEY_MBR_ID, mbrId);
		spIn.put("MBR_ACC_NO", mbrAccNo);
		spIn.put("STATUS_CODE", opStat);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	/**
	 * Hesaba ilişkin brüt temettü kaydi olup olmadigini kontrol eder.
	 * 
	 * @param accOid hesap OID
	 * @return hesaba ait bilinmeyen paylar kaydı varsa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_HK_HAS_GROSS_DIVIDEND_REQUEST(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SERVICE_HK56_HAS_GROSS_DIVIDEND_REQUEST);
		spIn.put("ACCOUNT_OID", accOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXISTS").toBoolean();
	}

	/**
	 * Portföy kodunun tanımlı olup olmadığını kontrol eder.
	 * 
	 * @param portfCode
	 * @return portföy kodu tanımlıysa <code>true</code> ; aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean call_SECURITIES_PORTF_CODE_DEFINED(String portfCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_PORTF_CODE_DEFINED);
		spIn.put("PORTF_CODE", portfCode);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	public static boolean call_SECURITIES_PORTFCODE_DEFINED_BYMEMBER(String portfCode, String mbrIdOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_PORTF_CODE_DEFINED);
		spIn.put("PORTF_CODE", portfCode);
		spIn.put("MBR_ID_OID", mbrIdOid);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.get("EXIST").toBoolean();
	}

	/**
	 * Hesaba ilişkin MBR_ISIN_BALANCES'daki eski hesap nosunu yenisi ile günceller
	 * 
	 * @param mbrIdüÜye kodu
	 * @param oldMbrAccNo eski hesap no
	 * @param newMbrAccNo yeni hesap no
	 * @throws KSPException
	 */
	public static SP call_INSTRUCTION_UPDATE_MBR_ISIN_BALANCES_MBR_ACC_NO(String mbrIdOid, String oldMbrAccNo, String newMbrAccNo)
	        throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_MBR_ISIN_BALANCES_MBR_ACC_NO);
		spIn.put("MBR_ID_OID", mbrIdOid);
		spIn.put("OLD_MBR_ACC_NO", oldMbrAccNo);
		spIn.put("NEW_MBR_ACC_NO", newMbrAccNo);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Yatırımcıya ait hesap ekstre basım durumu ve gönderim durumlarını 'Hayır' yapan servis
	 * 
	 * @param regNoOid yatırımcı
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_UPDATE_INV_ACCOUNT_STAT_AS_UNPRINTED(String regNoOid,
	        String barcode, String printDate) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_INV_ACCOUNT_STAT_AS_UNPRINTED);
		spIn.put("REG_NO_ID_OID", regNoOid);
		spIn.put("POSTAL_BARCODE", barcode);
		spIn.put("PRINT_DATE", printDate);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait bilinmeyen paylar kaydını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_BP_UPDATE_REGISTRY_NO_OID_GET_OBJID(String oldRegNoOid, String newRegNoOid, boolean update) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.BP_UPDATE_REGISTRY_NO_OID_GET_OBJID);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		spIn.put("UPDATE", update);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait bilinmeyen paylar kaydını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_BP_ADDDEFCODETRANS_UPDATE_REGISTRY_NO_OID(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.BP_ADDDEFCODETRANS_UPDATE_REGISTRY_NO_OID);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait haciz kayıtlarını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_HC_UPDATE_REGISTRY_NO_OID(String oldRegNoOid, String newRegNoOid, boolean update) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_HC_UPDATE_REGISTRY_NO_OID);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		spIn.put("UPDATE", update);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait Joint_Declarations ve Joint_declaration_entries kaydını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_UPDATE_JOINT_DEC_ENT_REG_NO_OID(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.UPDATE_JOINT_DEC_ENT_REG_NO_OID);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait Joint_Declarations ve Joint_declaration_entries kaydını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_UPDATE_JOINT_DEC_REG_NO_OID(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.UPDATE_JOINT_DEC_ENT_REG_NO_OID);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		spIn.put("JOINT_DECLARATION", "true");
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait INVESTOR_LOGIN_LOGS kayıtlarını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_MERGE_INVESTOR_LOGIN_LOGS(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_MERGE_INVESTOR_LOGIN_LOGS);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait INVESTOR_PASSWORD_INFO_LOGS kayıtlarını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFO_LOGS(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFO_LOGS);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait AUTO_BLOCKAGES kaydını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_YB_AB_UPDATE_REGISTRY_NO_OID_GET_OBJID(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.YB_AB_UPDATE_REGISTRY_NO_OID_GET_OBJID);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait sicil şifresi kaydını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFO(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFOS);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait iflas kayıtlarını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_SERVICE_IF_BANKRUPT_UPDATE_REGNO(String oldRegNoOid, String newRegNoOid, boolean update) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SERVICE_IF_BANKRUPT_UPDATE_REGNO);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		spIn.put("UPDATE", update);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Eski sicile ait INV_NOTIF_CHOICES kayıtlarını yeni sicille günceller
	 * 
	 * @param oldRegNoOid hesap OID
	 * @param newRegNoOid eski hesap no
	 * @throws KSPException
	 */
	public static SP call_SERVICE_NOTIFICATION_UPDATE_INV_NOTIF_CHOICE(String oldRegNoOid, String newRegNoOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_UPDATE_INV_NOTIFICATION_CHOICE_BY_REG_NO_OID);

		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SERVICE_EXCHANGEBAN_UPDATE_REGISTRY_NO_OID(String oldRegNoOid, int oldRegNo, String oldFirstName, String oldLastName, String oldMernis,
	        String oldFatherName, String oldMotherName, String oldBirthDate, String oldTitle, String oldTaxNo,
	        String newRegNoOid, int newRegNo, String newFirstName, String newLastName, String newMernis,
	        String newFatherName, String newMotherName, String newBirthDate, String newTitle, String newTaxNo, String opStat, SP spIn, String process) throws KSPException {

		spIn.setServiceName(MksServiceEnum.EXCHANGEBAN_UPDATE_REGISTRY_NO_OID);
		spIn.put("OP_STAT", opStat);
		spIn.put("PROCESS", process);
		spIn.put("OLD_REGISTRY_NO_OID", oldRegNoOid);
		spIn.put("OLD_REGISTRY_NO", oldRegNo);
		spIn.put("OLD_FIRST_NAME", oldFirstName);
		spIn.put("OLD_LAST_NAME", oldLastName);
		spIn.put("OLD_MERNIS", oldMernis);
		spIn.put("OLD_FATHER_NAME", oldFatherName);
		spIn.put("OLD_MOTHER_NAME", oldMotherName);
		spIn.put("OLD_BIRTH_DATE", oldBirthDate);
		spIn.put("OLD_TITLE", oldTitle);
		spIn.put("OLD_TAX_NO", oldTaxNo);

		spIn.put("NEW_REGISTRY_NO_OID", newRegNoOid);
		spIn.put("NEW_REGISTRY_NO", newRegNo);
		spIn.put("NEW_FIRST_NAME", newFirstName);
		spIn.put("NEW_LAST_NAME", newLastName);
		spIn.put("NEW_MERNIS", newMernis);
		spIn.put("NEW_FATHER_NAME", newFatherName);
		spIn.put("NEW_MOTHER_NAME", newMotherName);
		spIn.put("NEW_BIRTH_DATE", newBirthDate);
		spIn.put("NEW_TITLE", newTitle);
		spIn.put("NEW_TAX_NO", newTaxNo);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(String purpose, String sender, String senderMember, String messageType, String channel)
	        throws KSPException {
		SP message = new SP();

		try {

			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", KSPConstants.MKK_CODE);
			message.put("SENDER", sender);
			message.put("SENDER_MEMBER", senderMember);
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", messageType);
			message.put("MSG_CHANNEL", channel);
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");

			SP spout = ServiceExecuter.execute(message);
			message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
			message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
			message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
			message.put("MSG_FUNCTION_OID", spout.getAsString("MSG_FUNCTION_OID"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

	/**
	 * CSV icindeki emir sayısını MESSAGES tablosuna bildiren metot MESSAGE_OID, ORDER_COUNT
	 * 
	 * @param msgOid
	 * @param orderCount
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(String msgOid, String orderCount) throws KSPException {
		SP message = new SP();
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
			message.put("MESSAGE_OID", msgOid);
			message.put("ORDER_COUNT", orderCount);
			ServiceExecuter.execute(message);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

	/**
	 * Hesabın bakiyelerini getirir Sadece giriş aşamalarında kullanılır.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static SP call_INSTRUCTION_GET_ACCOUNT_BALANCES_BY_ACC_OID(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("GET_ALL_BALANCES", "");
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("BALANCE_GREATER_THAN_ZERO", "");
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Gönderen aracılığıyla kullanıcı tipini bulur.
	 * 
	 * @param sender gönderen
	 * @return kullanıcı tipi
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_GET_DEFINED_USER_BY_USER_CODE(String sender) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		spIn.put("USER_CODE", sender);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Rehin bakiye kayıtlarını döndüren servisi çağırır.
	 * 
	 * @param accIdOid
	 * @return SP
	 * @throws KSPException
	 */
	private static SP call_COLLATERAL_FIND_ACCOUNT_RELATED_PL_LIST(String accIdOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
		spIn.put("ACCOUNT_OID", accIdOid);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Üye kodu, hesap numarası aracılığıyla hesabı bulur.
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @param accNo hesap numarası
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getAccount(String mbrId, String accNo, boolean isReadOnly) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Account account = null;
			Member member = new MemberModel().findByMbrId(mbrId);
			if (member == null)
				return null;

			Query<?> query = session.createQuery("select aim.account from AccsInMbr aim " +
			        "where 	 aim.mbrAccNo 				= :accNo and " +
			        "aim.memberByMbrIdOid.objid	= :mbrIdOid ");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrIdOid", member.getObjid());
			query.setReadOnly(isReadOnly);

			List<?> list = query.list();
			if (list.size() != 0) {
				account = (Account) list.get(0);
				if (isReadOnly)
					HibernateUtil.evict(account);
			}

			return account;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * Üye kodu, hesap no aracılığıyla üye-hesap nesnesini bulur
	 * 
	 * @param session
	 * @param mbrID üye kodu
	 * @param accNo hesap numarası
	 * @return üye hesap nesnesi, kayıt bulunamazsa null
	 * @throws KSPException
	 */
	public static AccsInMbr getAccsInMbr(String mbrID, String accNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select aim from AccsInMbr aim " +
			        "where aim.mbrAccNo=:myAccNo " +
			        "and aim.memberByMbrIdOid.mbrId=:myMbrID ");
			query.setParameter("myAccNo", accNo);
			query.setParameter("myMbrID", mbrID);

			AccsInMbr accsInMbr = null;
			if (query.list().size() != 0) {
				accsInMbr = (AccsInMbr) query.list().get(0);
			}
			return accsInMbr;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * <b>Servis adi:</b> <br>
	 * <b>Amac: </b>Rehin alınan hariç bakiye olup olmadığını döndürür. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>ACC_OID <br>
	 * <b>Output:</b>HAS_BALANCE (TRUE, FALSE)
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static boolean hasAccountBalance(String accountOid) throws KSPException {

		SP spBalances = AccountUtil.call_INSTRUCTION_GET_ACCOUNT_BALANCES_BY_ACC_OID(accountOid);
		boolean hasBalance = false;

		for (int i = 0; i < spBalances.getSize("BALANCE"); i++) {
			String subAccIdOid = spBalances.getAsString("BALANCE", i, "SUBACCOUNT_OID");
			BigDecimal balance = spBalances.get("BALANCE", i, "BALANCE").toBigDecimal();

			SubAccount subAcc = CacheHelper.getCacheByOid(subAccIdOid, SubAccount.class);
			String subAccCode = subAcc.getSubAccCode();

			if (!KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode)) {
				if (new BigDecimal(0).compareTo(balance) < 0) {
					hasBalance = true;
					break;
				}
			}
		}
		return hasBalance;
	}

	/**
	 * <b>Servis adi:</b> <br>
	 * <b>Amac: </b>Rehin gönderilmiş bakiye olup olmadığını döndürür. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b>ACC_OID <br>
	 * <b>Output:</b>HAS_BALANCE (TRUE, FALSE)
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static boolean hasAccountPlBalance(String accountOid) throws KSPException {

		SP spTemp = new SP();
		boolean hasBalance = false;

		spTemp.setServiceName(MksServiceEnum.MKK_RT_IS_ACCOUNT_IN_PL);
		spTemp.put("ACCOUNT_OID", accountOid);
		SP spPlBalances = ServiceExecuter.execute(spTemp);

		if (spPlBalances.get("MKK_RT_RESULT").toBoolean())
			hasBalance = true;

		return hasBalance;
	}

	/**
	 * Üye kodu, hesap no ve belirtilen eşleşme durumlarına uyan geçici üye-hesap kaydını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @param opStat1 eşleşme durumu
	 * @param opStat2 eşleşme durumu
	 * @return geçici üye-hesap nesnesi
	 * @throws KSPException
	 */
	public static TempAccsInMbr getTempAccInMbr(String mbrId, String mbrAccNo, String opStat1, String opStat2) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select taim from TempAccsInMbr taim where taim.mbrId=:mbrId and " +
			        "taim.mbrAccNo = :mbrAccNo and " +
			        "(taim.opStat = :opStat1 or taim.opStat = :opStat2)");
			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat1", opStat1);
			query.setParameter("opStat2", opStat2);
			List list = query.list();
			if (list.size() > 0) {
				return (TempAccsInMbr) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return null;
	}

	/**
	 * 
	 * Üye kodu, hesap no ve belirtilen eşleşme durumuna uyan geçici üye-hesap kaydını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @param opStat eşleşme durumu
	 * @return geçici üye-hesap nesnesi
	 * @throws KSPException
	 */
	public static TempAccsInMbr getTempAccInMbr(String mbrId, String mbrAccNo, String opStat) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select taim from TempAccsInMbr taim where taim.mbrId=:mbrId and " +
			        "taim.mbrAccNo = :mbrAccNo and " +
			        "taim.opStat like :opStat");
			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat", opStat + "%");
			List list = query.list();
			if (list.size() > 0) {
				return (TempAccsInMbr) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return null;
	}

	/**
	 * Hareketsizleştirme kontrolü için (hesabın durumu ON-Onay veya DZ- Düzeltilecek veya DG- Düzeltme Giriş) Üye kodu, hesap no ile geçici üye-hesap kaydını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @return geçici üye-hesap nesnesi
	 * @throws KSPException
	 */
	public static TempAccsInMbr getTempAccInMbr(String mbrId, String mbrAccNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select taim from TempAccsInMbr taim where taim.mbrId=:mbrId and " +
			        "taim.mbrAccNo = :mbrAccNo and " +
			        "taim.opStat in (:opStat1 , :opStat2 , :opStat3 ) ");
			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat1", ESLESME_ONAY);
			query.setParameter("opStat2", ESLESME_DUZELTILECEK);
			query.setParameter("opStat3", ESLESME_GUNCELLE);
			List list = query.list();
			if (list.size() > 0) {
				return (TempAccsInMbr) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Üye kodu ve hesap numarası verilen ve eşleşme durumu onay olmayan geçici üye-hesap kaydını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap no
	 * @return geçici üye-hesap nesnesi
	 * @throws KSPException
	 */
	public static TempAccsInMbr getTempAccInMbrNotON(String mbrId, String mbrAccNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select taim from TempAccsInMbr taim where taim.mbrId=:mbrId and " +
			        "taim.mbrAccNo = :mbrAccNo and taim.opStat != '" + ESLESME_ONAY + "' ");
			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			if (list.size() > 0) {
				return (TempAccsInMbr) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return null;
	}

	/**
	 * Üye kodu, hesap no ve belirtilen eşleşme durumlarına uyan geçici üye-hesap kayıtlarını bulur.
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @param opStat1 eşleşme durumu
	 * @param opStat2 eşleşme durumu
	 * @return liste halinde geçici üye-hesap kayıtları
	 * @throws KSPException
	 */
	public static List getTempAccInMbList(String mbrId, String mbrAccNo, String opStat1, String opStat2, int pageIndex) throws KSPException {
		ArrayList outList = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select taim from TempAccsInMbr taim " +
			        "where taim.mbrId =:mbrId and taim.mbrAccNo like :mbrAccNo " +
			        "and taim.opStat in (:opStat1,:opStat2) ");
			query.setParameter("mbrId", mbrId);
			query.setParameter("mbrAccNo", mbrAccNo + "%");
			query.setParameter("opStat1", opStat1);
			query.setParameter("opStat2", opStat2);
			query.setMaxResults(AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			query.setFirstResult((pageIndex - 1) * AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				outList.add(list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return outList;
	}

	/**
	 * Üye kodu, hesap no ve belirtilen eşleşme durumuna uyan geçici üye-hesap kayıtlarını bulur.
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @param opStat eşleşme durumu
	 * @return liste halinde geçici üye-hesap kayıtları
	 * @throws KSPException
	 */
	public static List getTempAccInMbList(String mbrId, String mbrAccNo, String opStat, int pageIndex) throws KSPException {
		Session session = null;
		ArrayList outList = new ArrayList();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select taim from TempAccsInMbr taim where " +
			        "taim.mbrId ='" + mbrId + "' and " +
			        "taim.mbrAccNo like '" + mbrAccNo + "%' " +
			        "and taim.opStat='" + opStat + "'");
			query.setMaxResults(AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			query.setFirstResult((pageIndex - 1) * AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				outList.add(list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return outList;
	}

	/**
	 * Eşleşme durumu 'Onay' olmayan geçici yatırımcı kayıtlarını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<TempInvestor> getTempInvestorsNotON(String mbrId, String mbrAccNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sql = "from TempInvestor tinv where " +
			        "tinv.accMbr.mbrId = :mbrId AND " +
			        "tinv.accMbr.mbrAccNo = :mbrAccNo ";

			Query<TempInvestor> query = session.createQuery(sql);
			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("mbrId", mbrId);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	/**
	 * Üye kodu, hesap no, eşleşme durumu, maliye durumu ve kimlik durumu aracılığıyla geçici yatırımcı kayıtlarını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @param opStat eşleşme durumu
	 * @param maliyeStat maliye durumu
	 * @param invStat kimlik durumu
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestors(String mbrId, String mbrAccNo, String opStat, String maliyeStat, String invStat) throws KSPException {
		Session session = null;
		ArrayList arrList = new ArrayList();
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select tinv from TempInvestor tinv where " +
			        "tinv.accMbr.mbrId like nvl(:mbrId, '%') and " +
			        "tinv.accMbr.mbrAccNo like nvl(:mbrAccNo, '%') and " +
			        "tinv.accMbr.opStat		like :opStat and " +
			        "tinv.maliyeStat		like :maliyeStat and " +
			        "tinv.invStat			like :invStat");

			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat", opStat + "%");
			query.setParameter("maliyeStat", maliyeStat + "%");
			query.setParameter("invStat", invStat + "%");
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add((TempInvestor) list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return arrList;
	}

	public static Query getTempInvestorsForMaliyeQueryWithoutAccount(String mbrId, String opStat, String maliyeStat, String invStat)
	        throws Exception {

		Session session = HibernateUtil.getSession();
		Query<?> query = session.createQuery("select tinv from TempInvWithoutAccount tinv where " +
		        "tinv.member.mbrId like nvl(:mbrId, '%') and " +
		        "tinv.opStat		like :opStat and " +
		        "tinv.maliyeStat		like :maliyeStat and " +
		        "tinv.invStat			like :invStat");

		query.setParameter("mbrId", mbrId);
		query.setParameter("opStat", opStat + "%");
		query.setParameter("maliyeStat", maliyeStat + "%");
		query.setParameter("invStat", invStat + "%");

		return query;
	}

	/**
	 * Üye kodu, hesap no, eşleşme durumu, maliye durumu ve kimlik durumu aracılığıyla geçici yatırımcı kayıtlarını bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap numarası
	 * @param opStat eşleşme durumu
	 * @param maliyeStat maliye durumu
	 * @param invStat kimlik durumu
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestorsForMaliyeOnayRed(String mbrId, String mbrAccNo, String opStat, String maliyeStat, int pageIndex, int maxPageSize)
	        throws KSPException {
		Session session = null;
		ArrayList arrList = new ArrayList();
		try {
			String sqlStr = "from TempInvestor tinv where " +
			        "tinv.accMbr.mbrId like nvl(:mbrId, '%') and " +
			        "tinv.accMbr.mbrAccNo like nvl(:mbrAccNo, '%') and " +
			        "tinv.accMbr.opStat		like :opStat and " +
			        "tinv.invStat			!= :invStat and " +
			        "tinv.maliyeStat 	= :maliyeStat ";

			// Onay(TH22) için maliye red olanlar ve mernis red dışındakiler
			// getirilecek
			// Red(TH23) maliye sorulacak ve menris red dışındaki kayıtlar
			// getirilecek
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("mbrAccNo", mbrAccNo);
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat", opStat + "%");
			query.setParameter("invStat", MERNIS_RED);
			query.setParameter("maliyeStat", maliyeStat);
			query.setMaxResults(maxPageSize);
			query.setFirstResult((pageIndex - 1) * maxPageSize);

			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add((TempInvestor) list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return arrList;
	}

	/**
	 * Kimlik geçerlilik kontrolleri online olarak yapılmamış geçici yatırımcı kayıtlarını bulur.
	 * 
	 * @param onlineCheck
	 * @param mbrList Deger girilmemisse tum sorulacak kayitlar aksi takdirde "," ile uye listesi sorgular
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestorsForOnlineCheck(String onlineCheck, String[] mbrList, int maxQueryCount) throws KSPException {
		ArrayList arrList = new ArrayList();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {

			Session session = HibernateUtil.getSession();

			StringBuilder sqlBuffer = new StringBuilder();
			sqlBuffer.append("select ");
			sqlBuffer.append(CacheUtil.getGeneralParamByKeyCode("TH52_HINT", "").getKeyValue());
			sqlBuffer.append(" tinv.objid as objid ");
			sqlBuffer.append("from TEMP_INVESTORS tinv, TEMP_ACCS_IN_MBRS tacc  ");
			sqlBuffer.append("where tinv.RECORD_STATUS='A' ");
			sqlBuffer.append("and tacc.RECORD_STATUS='A' ");
			sqlBuffer.append("and tinv.INV_STAT= ");
			sqlBuffer.append("'" + MERNIS_SORULACAK + "'");
			sqlBuffer.append("and tinv.ONLINE_CHECK like ");
			sqlBuffer.append("'" + onlineCheck + "'");
			sqlBuffer.append("and tacc.OP_STAT= ");
			sqlBuffer.append("'" + DEGISIKLIK_ONAY + "'");
			sqlBuffer.append("and tinv.TEMP_ACC_ID_OID=tacc.OBJID ");

			if (mbrList.length > 0) {
				for (int i = 0; i < mbrList.length; i++) {
					sqlBuffer.append(" and tacc.MBR_ID != ? ");
				}
			}

			int index = 1;
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlBuffer.toString());
			pstmt.setMaxRows(maxQueryCount);
			if (mbrList.length > 0) {
				for (int i = 0; i < mbrList.length; i++) {
					pstmt.setString(index++, mbrList[i]);
				}
			}

			result = pstmt.executeQuery();

			while (result.next()) {
				arrList.add((TempInvestor) session.get(TempInvestor.class, result.getString("objid")));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return arrList;
	}

	/**
	 * Kimlik geçerlilik kontrolleri online olarak yapılmamış geçici hesapsız yatırımcı kayıtlarını bulur.
	 * 
	 * @param onlineCheck
	 * @param mbrList Deger girilmemisse tum sorulacak kayitlar aksi takdirde "," ile uye listesi sorgular
	 * @return liste halinde geçici hesapsız yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestorsWithoutAccountForOnlineCheck(String onlineCheck, String mbrList, int maxQueryCount) throws KSPException {
		Session session = null;
		ArrayList arrList = new ArrayList();
		try {
			session = HibernateUtil.getSession();
			String strSql = "from TempInvWithoutAccount tinv where " +
			        "tinv.invStat=:invStat and " +
			        "tinv.onlineCheck like :onlineCheck and " +
			        "tinv.opStat = :opStat ";
			if (!"".equals(mbrList))
				strSql += " and tinv.member.mbrId not in ( " + mbrList + " ) ";
			Query<?> query = session.createQuery(strSql);
			query.setParameter("invStat", MERNIS_SORULACAK);
			query.setParameter("onlineCheck", onlineCheck);// henüz kontrol
			// edilmemiş kayıtlar
			query.setParameter("opStat", DEGISIKLIK_ONAY);
			// 200 er kayitlar halinde alip islemesi saglandi. Aksi takdirde,
			// buyuk kimlik iletim csv gondermeleri durumunda transaction cok
			// buyuyecektir.
			query.setMaxResults(maxQueryCount);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add((TempInvWithoutAccount) list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return arrList;
	}

	/**
	 * Kimlik geçerlilik kontrolleri online olarak yapılmamış geçici yatırımcı kayıtlarını bulur. Uye bazinda kayit getirmesi saglanir.
	 * 
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestorsForOnlineCheckByMember(String onlineCheck, String mbrId, int maxQueryCount) throws KSPException {
		Session session = null;
		ArrayList arrList = new ArrayList();
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select tinv from TempInvestor tinv where " +
			        "tinv.invStat=:invStat and " +
			        "tinv.onlineCheck like :onlineCheck and " +
			        "tinv.accMbr.opStat = :opStat and " +
			        "tinv.accMbr.mbrId = :mbrId ");
			query.setParameter("invStat", MERNIS_SORULACAK);
			query.setParameter("onlineCheck", onlineCheck);// henüz kontrol
			// edilmemiş kayıtlar
			query.setParameter("opStat", DEGISIKLIK_ONAY);
			query.setParameter("mbrId", mbrId);
			// n er kayitlar halinde alip islemesi saglandi. Aksi takdirde buyuk
			// csv gondermeleri durumunda transaction cok buyuyecektir.
			query.setMaxResults(maxQueryCount);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add((TempInvestor) list.get(i));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return arrList;
	}

	/**
	 * Kimlik geçerlilik kontrolleri online olarak yapılmamış geçici yatırımcı kayıtlarını bulur. Uye bazinda kayit getirmesi saglanir.
	 * 
	 * @return liste halinde geçici hesapsiz yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestorsForOnlineCheckByMemberWithoutAccount(String onlineCheck, String mbrId, int maxQueryCount) throws KSPException {
		Session session = null;
		ArrayList arrList = new ArrayList();
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select tinv from TempInvWithoutAccount tinv where " +
			        "tinv.invStat=:invStat and " +
			        "tinv.onlineCheck like :onlineCheck and " +
			        "tinv.opStat = :opStat and " +
			        "tinv.member.mbrId = :mbrId ");
			query.setParameter("invStat", MERNIS_SORULACAK);
			query.setParameter("onlineCheck", onlineCheck);// henüz kontrol
			// edilmemiş kayıtlar
			query.setParameter("opStat", DEGISIKLIK_ONAY);
			query.setParameter("mbrId", mbrId);
			// n er kayitlar halinde alip islemesi saglandi. Aksi takdirde buyuk
			// csv gondermeleri durumunda transaction cok buyuyecektir.
			query.setMaxResults(maxQueryCount);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add((TempInvWithoutAccount) list.get(i));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return arrList;
	}

	/**
	 * Hesaba bağlı geçici kimlik kayıtlarını bulur.
	 * 
	 * @param tempAccsInMbr
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List<TempInvestor> getTempInvestors(TempAccsInMbr tempAccsInMbr) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			@SuppressWarnings("unchecked")
			Query<TempInvestor> query = session.createQuery("select tinv from TempInvestor tinv where tinv.accMbr.objid=:tempAccsInMbrObjid");
			query.setParameter("tempAccsInMbrObjid", tempAccsInMbr.getObjid());
			return  query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	/**
	 * Hesaba bağlı geçici kimlik kayıtlarını bulur.
	 * 
	 * @param tempAccsInMbr
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestors(String mbrId, String mbrAccNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select tinv from TempInvestor tinv " +
			        "where tinv.accMbr.mbrId = :mbrId " +
			        "and   tinv.accMbr.mbrAccNo = :mbrAccNo");
			query.setParameter("mbrId", mbrId);
			query.setParameter("mbrAccNo", mbrAccNo);
			List list = query.list();

			return list;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return null;
	}

	/**
	 * Hesaba bağlı geçici kimlik kayıtlarını bulur.
	 * 
	 * @param tempAccsInMbr
	 * @return liste halinde geçici yatırımcı kayıtları
	 * @throws KSPException
	 */
	public static List getTempInvestorsByRegNo(int registryNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select tinv from TempInvestor tinv " +
			        "where tinv.registryNo = :registryNo ");
			query.setParameter("registryNo", registryNo);
			List list = query.list();

			return list;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return null;
	}

	/**
	 * Oid aracılığıyla geçici yatırımcı kaydını bulur.
	 * 
	 * @param session
	 * @param tempInvOid yatırımcı oid
	 * @return geçici yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static TempInvestor getTempInvestorsByOid(String tempInvOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			return (TempInvestor) session.get(TempInvestor.class, tempInvOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return null;
	}

	/**
	 * Oid aracılığıyla geçici yatırımcı kaydını bulur.
	 * 
	 * @param session
	 * @param tempInvOid yatırımcı oid
	 * @return geçici hesapsiz yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static TempInvWithoutAccount getTempInvWithoutAccountByOid(String tempInvOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			return (TempInvWithoutAccount) session.get(TempInvWithoutAccount.class, tempInvOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return null;
	}

	/**
	 * Üye kodu ve belirtilen eşleşme durumuna uyan geçici yatırımcı kayıtlarını bulur.
	 * 
	 * @param session
	 * @param mbrId
	 * @param opStat
	 * @param pageIndex
	 * @return
	 * @throws KSPException
	 */
	public static List getTempInvWoAccList(String mbrId, String opStat, int pageIndex) throws KSPException {
		Session session = null;
		ArrayList outList = new ArrayList();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select tiwa from TempInvWithoutAccount tiwa where " +
			        "tiwa.member.mbrId=:mbrId and " +
			        "tiwa.opStat=:opStat");
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat", opStat);
			query.setMaxResults(AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			query.setFirstResult((pageIndex - 1) * AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				outList.add(list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return outList;
	}

	public static List getTempInvWoAccList(String mbrId, String opStat1, String opStat2, int pageIndex) throws KSPException {
		Session session = null;
		ArrayList outList = new ArrayList();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select tiwa from TempInvWithoutAccount tiwa where " +
			        "tiwa.member.mbrId=:mbrId and " +
			        "(tiwa.opStat=:opStat1 or tiwa.opStat=:opStat2)");
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat1", opStat1);
			query.setParameter("opStat2", opStat2);
			query.setMaxResults(AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			query.setFirstResult((pageIndex - 1) * AccountConstants.KIMLIK_BILDIRIM_MAX_QUERY_RESULT);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				outList.add(list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return outList;
	}

	public static TempInvWithoutAccount getTempInvWoAccByOid(String tempInvWoAccOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			return (TempInvWithoutAccount) session.get(TempInvWithoutAccount.class, tempInvWoAccOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return null;
	}

	public static List getTempInvWoAccForMaliyeOnayRed(String mbrId, String opStat, String maliyeStat, int pageIndex) throws KSPException {
		Session session = null;
		ArrayList arrList = new ArrayList();
		try {
			String sqlStr = "from TempInvWithoutAccount tinv where " +
			        "tinv.member.mbrId like nvl(:mbrId, '%') and " +
			        "tinv.opStat like :opStat and " +
			        "tinv.invStat != :invStat and " +
			        "tinv.maliyeStat = :maliyeStat ";

			// Onay(TH22) için maliye red olanlar ve mernis red dışındakiler
			// getirilecek
			// Red(TH23) maliye sorulacak ve menris red dışındaki kayıtlar
			// getirilecek
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("mbrId", mbrId);
			query.setParameter("opStat", opStat + "%");
			query.setParameter("invStat", MERNIS_RED);
			query.setParameter("maliyeStat", maliyeStat);
			query.setMaxResults(AccountConstants.MALIYE_MAX_QUERY_RESULT);
			query.setFirstResult((pageIndex - 1) * AccountConstants.MALIYE_MAX_QUERY_RESULT);

			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add((TempInvWithoutAccount) list.get(i));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return arrList;
	}

	public static TempInvWithoutAccount getTempInvWoAcc(String mbrId, String tckn, String vkn, String title, String[] opStatList) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuf = new StringBuilder();
			strBuf.append("select tiwoa from TempInvWithoutAccount tiwoa where tiwoa.member.mbrId=:mbrId and tiwoa.opStat in (:opStatList) ");
			if (StringUtils.isNotBlank(tckn)) {
				strBuf.append("and tiwoa.mernis =:tckn ");
			}
			else {
				if (StringUtils.isNotBlank(vkn)) {
					strBuf.append("and tiwoa.taxNo =:vkn ");
				}
				if (StringUtils.isNotBlank(title)) {
					strBuf.append("and tiwoa.title =:title ");
				}
			}
			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("mbrId", mbrId);
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST , opStatList);
			if (StringUtils.isNotBlank(tckn)) {
				query.setParameter("tckn", new BigDecimal(tckn));
			}
			else {
				if (StringUtils.isNotBlank(vkn)) {
					query.setParameter("vkn", vkn);
				}
				if (StringUtils.isNotBlank(title)) {
					query.setParameter("title", title);
				}
			}
			List list = query.list();
			if (list.size() > 0) {
				return (TempInvWithoutAccount) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static TempInvWithoutAccount getTempInvWoAccYabanciGercek(String mbrId, String ad, String soyad, String kimlikSeriNo, String [] opStatList)
	        throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuf = new StringBuilder();
			strBuf.append("select tiwoa from TempInvWithoutAccount tiwoa where tiwoa.member.mbrId=:mbrId and tiwoa.opStat in (:opStatList) ");
			if (StringUtils.isNotBlank(ad)) {
				strBuf.append("and tiwoa.firstName =:ad ");
			}
			else {
				if (StringUtils.isNotBlank(soyad)) {
					strBuf.append("and tiwoa.lastName =:soyad ");
				}
				if (StringUtils.isNotBlank(kimlikSeriNo)) {
					strBuf.append("and tiwoa.idSerialNo =:kimlikSeriNo ");
				}
			}
			Query<?> query = session.createQuery(strBuf.toString());
			query.setParameter("mbrId", mbrId);
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST , opStatList);
			if (StringUtils.isNotBlank(ad)) {
				query.setParameter("ad", ad);
			}
			else {
				if (StringUtils.isNotBlank(soyad)) {
					query.setParameter("soyad", soyad);
				}
				if (StringUtils.isNotBlank(kimlikSeriNo)) {
					query.setParameter("kimlikSeriNo", kimlikSeriNo);
				}
			}
			List list = query.list();
			if (list.size() > 0) {
				return (TempInvWithoutAccount) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static Investor getInvYabanciGercek(String firstName, String lastName, String birthDate, String birthPlace, String motherName,
	        String fatherName, String country) throws KSPException {
		Session session = null;
		Investor inv = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor as inv " +
			        "where inv.firstName=:firstName and " +
			        "inv.lastName=:lastName and " +
			        "inv.birthDate= TO_DATE(:birthDate,'YYYYMMDD') and " +
			        "inv.birthPlace=:birthPlace and " +
			        "inv.fatherName=:fatherName and " +
			        "inv.motherName=:motherName and " +
			        "inv.country.countryCode=:country ");
			query.setParameter("firstName", firstName);
			query.setParameter("lastName", lastName);
			query.setParameter("birthDate", birthDate);
			query.setParameter("birthPlace", birthPlace);
			query.setParameter("fatherName", fatherName);
			query.setParameter("motherName", motherName);
			query.setParameter("country", country);

			List investorList = query.list();
			if (investorList.size() > 0) {
				inv = (Investor) investorList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return inv;
	}

	/**
	 * OID aracılığıyla alt hesap kaydını bulur.
	 * 
	 * @param subAccOid
	 * @return alt hesap nesnesi
	 * @throws Exception
	 */
	public static SubAccount getSubAccountFromOid(String subAccOid) throws KSPException {
		SubAccount subAccount = null;
		try {
			subAccount = CacheHelper.getCacheByOid(subAccOid, SubAccount.class);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return subAccount;
	}

	/**
	 * Hesap Id üretir
	 * 
	 * @return üretilen biricik hesap id değeri
	 * @throws KSPException
	 */
	public static String getAccId() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_CSD_ACC_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return null;

	}

	/**
	 * Üye kodu ve hesap numarasından bulunan hesabın sınıf bilgisini verir.
	 * 
	 * @param session
	 * @param mbrID üye kodu
	 * @param accNo hesap numarası
	 * @return hesap sınıfı
	 * @throws KSPException
	 */
	public static String getAccClass(String mbrID, String accNo) throws KSPException {
		try {
			Account account = AccountUtil.getAccount(mbrID, accNo, true);
			if (account != null) {
				return account.getAccountClass().getAccClass();
			}
			else {
				return "";
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Hesap sınıfı ve takas üye kodundan bulunan hesabın sınıf bilgisini verir.
	 * 
	 * @param accClass hesap sınıfı
	 * @param chMbrCode takas üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	public static Member getMbrIdByClassAndCode(String accClass, String chMbrCode) throws KSPException {
		return getMbrIdByClassAndCode(accClass, chMbrCode, true);
	}
	
	/**
	 * Hesap sınıfı ve takas üye kodundan bulunan hesabın sınıf bilgisini verir.
	 * 
	 * @param accClass hesap sınıfı
	 * @param chMbrCode takas üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	public static Member getMbrIdByClassAndCode(String accClass, String chMbrCode, boolean evictAccsInMbr) throws KSPException {
		Member member = null;
		try {
			SP service = new SP();
			service.put("ACC_CLASS", accClass);
			service.put("CH_MBR_CODE", chMbrCode);
			if(!evictAccsInMbr)
				service.put(PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50, "");
			SP spOut = AccountUtil.getMbrAccByClassAndCode(service);
			if (spOut.existsKey("MEMBER_OID"))
				member = getMemberByOid(spOut.getAsString("MEMBER_OID"));
			return member;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return null;
	}

	/**
	 * Üye kodu, hesap sınıfı, takas üye koduna ait hesabı bulur.
	 * 
	 * @param session
	 * @param memberID üye kodu
	 * @param accClass hesap sınıfı
	 * @param chMbrCode takas üye kodu
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getMbrAccByClassAndCode(String memberID, String accClass, String chMbrCode) throws KSPException {
		return getMbrAccByClassAndCode(memberID, accClass, chMbrCode, true);
	}
	
	
	/**
	 * TH50 Üye kodu, hesap sınıfı, takas üye koduna ait hesabı bulur.
	 * 
	 * @param session
	 * @param memberID üye kodu
	 * @param accClass hesap sınıfı
	 * @param chMbrCode takas üye kodus
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getMbrAccByClassAndCode(String memberID, String accClass, String chMbrCode, boolean evictAccsInMbr) throws KSPException {
		Account account = null;
		try {
			SP service = new SP();
			service.put("ACC_CLASS", accClass);
			service.put("CH_MBR_CODE", chMbrCode);
			if(!evictAccsInMbr)
				service.put(PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50, "");
			if (null != memberID && !"".equals(memberID))
				service.put("MEMBER_ID", memberID);
			SP spOut = AccountUtil.getMbrAccByClassAndCode(service);
			if (spOut.existsKey("ACC_OID")) {
				account = getAccountByOid(spOut.getAsString("ACC_OID"));
			}
			return account;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Üye kodu, hesap sınıfı, takas üye koduna ait hesabı bulur.
	 * 
	 * @param session
	 * @param memberID üye kodu
	 * @param accClass hesap sınıfı
	 * @param chMbrCode takas üye kodu
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getMbrAccByClassAndCodeAndCustMbrId(String memberID, String accClass, String chMbrCode, String custMbrId) throws KSPException {
		return getMbrAccByClassAndCodeAndCustMbrId(memberID, accClass, chMbrCode, custMbrId, true);
	}
	/**
	 * TH50 Üye kodu, hesap sınıfı, takas üye koduna ait hesabı bulur.
	 * 
	 * @param session
	 * @param memberID üye kodu
	 * @param accClass hesap sınıfı
	 * @param chMbrCode takas üye kodu
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getMbrAccByClassAndCodeAndCustMbrId(String memberID, String accClass, String chMbrCode, String custMbrId, boolean evictAccsInMbr)
	        throws KSPException {
		Account account = null;
		try {
			SP service = new SP();
			service.put("ACC_CLASS", accClass);
			service.put("CH_MBR_CODE", chMbrCode);
			service.put("CUST_MBR_ID_OID", getMember(custMbrId).getObjid());
			if (null != memberID && !"".equals(memberID))
				service.put("MEMBER_ID", memberID);
			if(!evictAccsInMbr)
				service.put(PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50, "");
			SP spOut = AccountUtil.getMbrAccByClassAndCode(service);
			if (spOut.existsKey("ACC_OID")) {
				account = getAccountByOid(spOut.getAsString("ACC_OID"));
			}
			return account;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	

	/**
	 * ISSUE 16411 Account class 9 ise saklamacının accountu iki olmalıdır.
	 * 
	 * @param session
	 * @param memberID üye kodu
	 * @param accClass hesap sınıfı
	 * @param chMbrCode takas üye kodu
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static boolean getAccountFromAccountIdentities(String memberID, String chMbrCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ai from AccountIdentity ai where ai.account " +
			        "in (select acc from AccsInMbr aim ,Account acc , Member mbr , AccountClass acc_cl " +
			        "where aim.account=acc and " +
			        "aim.chMbrCode=:chMbrCode and " +
			        "aim.memberByMbrIdOid = mbr.objid and " +
			        "mbr.mbrId=:memberID and " +
			        "acc.accountClass = acc_cl and " +
			        "acc_cl.accClass='2')");
			query.setParameter("chMbrCode", chMbrCode);
			query.setParameter("memberID", memberID);
			List list = query.list();
			if (list.size() > 0)
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * Aracı kurum, saklamacı kurum ve hesap sınıfına ait hesabı bulur
	 * 
	 * @param session
	 * @param mbrId aracı kurum kodu
	 * @param custMbrId saklamacı kurum kodu
	 * @param accClass hesap sınıfı
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getAccByAKSKClass(String mbrId, String custMbrId, String accClass) throws KSPException {
		return getAccByAKSKClass(mbrId, custMbrId, accClass, true);
	}
	
	
	
	/**
	 * TH50 Aracı kurum, saklamacı kurum ve hesap sınıfına ait hesabı bulur
	 * 
	 * @param session
	 * @param mbrId aracı kurum kodu
	 * @param custMbrId saklamacı kurum kodu
	 * @param accClass hesap sınıfı
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getAccByAKSKClass(String mbrId, String custMbrId, String accClass,boolean evictAccsInMbr) throws KSPException {
		try {
			Account account = null;
			SP service = new SP();
			service.put("MEMBER_ID", mbrId);
			service.put("CUST_MEMBER_ID", custMbrId);
			service.put("ACC_CLASS", accClass);
			if(!evictAccsInMbr)
				service.put(PARAM_KEY_ACCS_IN_MBRS_EVICT_TH50, "");
			SP spOut = AccountUtil.getOperAccNo(service);
			if (spOut.existsKey("ACC_OID")) {
				account = getAccountByOid(spOut.getAsString("ACC_OID"));
			}
			return account;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Saklamacı uye kodu ve hesap nosuna gore hesap döndürür
	 * 
	 * @param custMbrId saklamacı kurum kodu
	 * @param mbrAccNo hesap numarası
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static List getAccByCustAndAccNo(String custMbrId, String mbrAccNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select aim.account from AccsInMbr aim " +
			        "where aim.memberByCustdMbrIdOid.mbrId = :custMbrId and " +
			        "aim.mbrAccNo = :mbrAccNo ");
			query.setParameter("custMbrId", custMbrId);
			query.setParameter("mbrAccNo", mbrAccNo);
			List list = query.list();

			return list;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Kodu verilen hesap sınıfını döner
	 * 
	 * @param accClass hesap sınıfı
	 * @return hesap sınıfı nesnesi
	 * @throws KSPException
	 */
	public static AccountClass getAccClassByCode(String accClass) throws KSPException {
		Session session = null;
		ListIterator list = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ac from AccountClass ac where ac.accClass=:accClass");
			query.setParameter("accClass", accClass);
			list = query.list().listIterator();
			if (list.hasNext()) {
				return (AccountClass) list.next();
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Üye kodu aracılığıyla üyeyi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	public static Member getMember(String mbrId) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			Member member = null;
			Query<?> query = session.createQuery("select mbr from Member as mbr " +
			        "where mbr.mbrId = :mbrId");
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			if (list.size() > 0) {
				member = (Member) list.get(0);
			}
			return member;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Üye OID aracılığıyla üyeyi bulur.
	 * 
	 * @param session
	 * @param mbrOid üye OID
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	public static Member getMemberByOid(String mbrOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			return (Member) session.get(Member.class, mbrOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Accout objid aracılığıyla hesabı bulur.
	 * 
	 * @param session
	 * @param accOid hesap numarası
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getAccountByOid(String accOid) throws KSPException {
		ListIterator iter = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Account account = null;
			Query<?> query = session.createQuery("select acc from Account acc " + "where 	 acc.objid 	= :accOid ");
			query.setParameter("accOid", accOid);
			iter = query.list().listIterator();
			if (iter.hasNext()) {
				account = (Account) iter.next();
			}

			return account;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String generateOrderNo() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator(AccountConstants.PRINT_MERGE_REG_SEQUENCE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return null;
	}

	public static void createAccBanStatUpdateLog(String msgOID, AccsInMbr aim, String oldAccBanStat, String newAccBanStat, String opType)
	        throws Exception {
		Session session = HibernateUtil.getSession();
		SP spService = new SP();
		spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		spService.put("MESSAGE_OID", msgOID);
		SP spOut = ServiceExecuter.execute(spService);
		String mbrUserOid = spOut.getAsString("SENDER_USER_OID");
		String updatedMbrOid = spOut.getAsString("SENDER_MEMBER_OID");

		AccountUpdate au = new AccountUpdate();
		au.setMbrUserOid(mbrUserOid);
		au.setMsgIdOid(msgOID);
		au.setUpdatedMemberByMbrIdOid(AccountUtil.getMemberByOid(updatedMbrOid));
		AccountLogOperation logOp = AccountUtil.getAccLogOperation(opType);
		au.setOperation(logOp);
		au.setAccInMbr(aim);

		au.setOldAccBannedStat(oldAccBanStat);
		au.setNewAccBannedStat(newAccBanStat);

		session.save(au);
	}

	public static void createAccDormantStatUpdateLog(String msgOID, AccsInMbr aim, String oldAccDormantStat, String newAccDormantStat, String opType)
	        throws Exception {
		Session session = HibernateUtil.getSession();
		SP spService = new SP();
		spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		spService.put("MESSAGE_OID", msgOID);
		SP spOut = ServiceExecuter.execute(spService);
		String mbrUserOid = spOut.getAsString("SENDER_USER_OID");
		String updatedMbrOid = spOut.getAsString("SENDER_MEMBER_OID");

		AccountUpdate au = new AccountUpdate();
		au.setMbrUserOid(mbrUserOid);
		au.setMsgIdOid(msgOID);
		au.setUpdatedMemberByMbrIdOid(AccountUtil.getMemberByOid(updatedMbrOid));
		AccountLogOperation logOp = AccountUtil.getAccLogOperation(opType);
		au.setOperation(logOp);
		au.setAccInMbr(aim);

		au.setOldAccDormantStat(oldAccDormantStat);
		au.setNewAccDormantStat(newAccDormantStat);

		session.save(au);
	}

	/**
	 * Kimliğin ilgili hesaptaki ortaklık oranını bulur.
	 * 
	 * @param accOid hesap OID
	 * @param invOid yatırımcı OID
	 * @return ortaklık oranı, 0 ile 100 arasında
	 * @throws KSPException
	 */
	public static String getPartnerPct(String accOid, String invOid) throws KSPException {

		Session session = null;
		String partnerPct = "";
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select ai.partnerPct from AccountIdentity ai " +
			        "where 	 ai.account.objid 	= :accOid and " +
			        "ai.investor.objid	= :invOid");
			query.setParameter("accOid", accOid);
			query.setParameter("invOid", invOid);
			List list = query.list();
			if (list.size() > 0) {
				partnerPct = ((BigDecimal) list.get(0)).toString();
			}
			return partnerPct;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return partnerPct;
	}

	/**
	 * Hesap ile ilişkilendirilmiş yatırımcı olup olmadığını gönderir
	 * 
	 * @param mbrID üye kodu
	 * @param accNo hesap numarası
	 * @return hesap ile eşleşmiş kimlik varsa <code>true</code> , aksi durumda <code>false</code>
	 * @throws KSPException
	 */
	public static boolean hasAccInvestors(String mbrID, String accNo) throws KSPException {
		Session session = null;
		ListIterator iterator = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select aim.account " +
			        "from AccsInMbr aim where aim.mbrAccNo=:accNo and " +
			        "aim.memberByMbrIdOid.mbrId=:mbrID ");

			query.setParameter("accNo", accNo);
			query.setParameter("mbrID", mbrID);
			iterator = query.list().listIterator();
			if (iterator.hasNext()) {
				Account acccount = (Account) iterator.next();
				if (acccount.getAccountIdentities().size() != 0) {
					return true;
				}
				else {
					return false;
				}
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;

	}

	/**
	 * Hesap ile ilişkilendirilmiş yatırımcı olup olmadığını göre sicil bilgisi döner
	 * 
	 * @param mbrID üye kodu
	 * @param accNo hesap numarası
	 * @return regNoList
	 * @throws KSPException
	 */
	public static List getAccInvestors(String mbrID, String accNo) throws KSPException {
		Session session = null;
		List regNoList = new ArrayList();
		ListIterator iterator = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select aim.account " +
			        "from AccsInMbr aim where aim.mbrAccNo=:accNo and " +
			        "aim.memberByMbrIdOid.mbrId=:mbrID ");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrID", mbrID);
			iterator = query.list().listIterator();
			if (iterator.hasNext()) {
				Account acccount = (Account) iterator.next();
				if (acccount.getAccountIdentities().size() != 0) {
					AccountIdentity ai = (AccountIdentity) acccount.getAccountIdentities().iterator().next();
					regNoList.add(String.valueOf(ai.getInvestor().getRegistryNo()));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return regNoList;

	}

	/**
	 * Üye ile hesap sınıfı arasında bir ilişki tanımlanıp tanımlanmadığını bulur. Bu bilgi, hesap açma işlemi sırasında kullanılır. Üye ancak kendisi için tanımlanan hesap sınıflarından hesap
	 * açabilir.
	 * 
	 * @param mbrId üye kodu
	 * @param accClass hesap sınıfı
	 * @return üye ile hesap sınıfı arasında ilişki varsa <code>true</code> , aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean hasAccMbrClassRelation(String mbrId, String accClass) throws KSPException {
		Session session = null;
		ListIterator iterator = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select accMbrClassRel.objid from AccMbrClassRelation accMbrClassRel, Member mbr " +
			        "where accMbrClassRel.memberClass.objid = mbr.memberClass.objid and " +
			        "accMbrClassRel.memberType.objid = mbr.memberType.objid and " +
			        "mbr.mbrId=:mbrId and " +
			        "accMbrClassRel.accountClass.accClass = :accClass");

			query.setParameter("mbrId", mbrId);
			query.setParameter("accClass", accClass);
			iterator = query.list().listIterator();

			if (iterator.hasNext()) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return false;
	}

	/**
	 * IBAN'ın sistemde tanımlı olup olmadığı bilgisini verir
	 * 
	 * @param IBAN uluslararası banka hesap numarası
	 * @return IBAN tanımlıysa <code>true</code> , aksi taktirde <code>false</code>
	 * @throws KSPException
	 */
	public static boolean isIBANExist(String IBAN) throws KSPException {
		Session session = null;
		ListIterator iterator = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select aim from AccsInMbr aim where aim.iban=:IBAN");
			query.setParameter("IBAN", IBAN);

			iterator = query.list().listIterator();
			if (iterator.hasNext()) {
				return true;
			}
			else {
				return false;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * Vergi kimlik no aracılığıyla yatırımcıyı bulur.
	 * 
	 * @param session
	 * @param taxNo vergi kimlik no
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestorByTaxNo(String taxNo, String invStat) throws KSPException {
		ListIterator iter = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = null;
			if (invStat == null) {
				query = session.createQuery("select inv from Investor as inv " +
				        "where inv.taxNo =:taxNo");
			}
			else if (invStat.equals(PASIF)) {
				query = session.createQuery("select inv from Investor as inv " +
				        "where inv.taxNo =:taxNo and " +
				        "inv.invStat = :invStat");
			}
			else {
				query = session.createQuery("select inv from Investor as inv " +
				        "where inv.taxNo =:taxNo and " +
				        "inv.invStat != :invStat");
			}
			query.setParameter("taxNo", taxNo);
			if (invStat != null)
				query.setParameter("invStat", PASIF);
			iter = query.list().listIterator();
			Investor inv = null;
			if (iter.hasNext()) {
				inv = (Investor) iter.next();
			}
			return inv;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * TC kimlik no ve kimlik durumu aracılığıyla yatırımcıyı bulur.
	 * 
	 * @param session
	 * @param mernis TC kimlik no
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static List getInvestorListByMernis(BigDecimal mernis) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor inv " +
			        "where inv.mernis=:mernis and " +
			        "inv.invStat!=:invStat");
			query.setParameter("mernis", mernis);
			query.setParameter("invStat", PASIF);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * TC kimlik no ve kimlik durumu aracılığıyla yatırımcıyı bulur.
	 * 
	 * @param session
	 * @param mernis TC kimlik no
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvByMernis(BigDecimal mernis) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor inv " +
			        "where inv.mernis=:mernis ");
			query.setParameter("mernis", mernis);
			List list = query.list();
			if (list.size() > 0)
				return (Investor) query.list().get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * TC kimlik no ve kimlik durumu aracılığıyla yatırımcıyı bulur.
	 * 
	 * @param session
	 * @param mernis TC kimlik no
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestorByMernis(BigDecimal mernis) throws KSPException {
		try {
			List list = getInvestorListByMernis(mernis);
			if (list.size() > 0)
				return (Investor) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Ünvan ve kimlik durumu aracılığıyla yatırımcıyı bulur.
	 * 
	 * @param session
	 * @param title ünvan
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestorByTitle(String title, String invStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = null;
			if (invStat.equals(PASIF)) {
				query = session.createQuery("select inv from Investor as inv " +
				        "where inv.title =:title and " +
				        "inv.invStat = :invStat");
			}
			else {
				query = session.createQuery("select inv from Investor as inv " +
				        "where inv.title =:title and " +
				        "inv.invStat != :invStat");
			}
			query.setParameter("title", title);
			query.setParameter("invStat", PASIF);

			ListIterator iter = query.list().listIterator();
			Investor inv = null;
			if (iter.hasNext()) {
				inv = (Investor) iter.next();
			}
			return inv;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Yabancı gerçek yatırmcıyı bulur.
	 * 
	 * @param session
	 * @param firstName ad
	 * @param lastName soyad
	 * @param fatherName baba adı
	 * @param motherName anne adı
	 * @param countryCode ülke kodu
	 * @param birthPlace doğum yeri
	 * @param birthDate doğum tarihi
	 * @param gender cinsiyet
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestorForeignReal(
	        String firstName,
	        String lastName,
	        String fatherName,
	        String motherName,
	        String countryCode,
	        String birthPlace,
	        String birthDate,
	        String gender,
	        String invStat) throws KSPException {
		ListIterator iter = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			if (invStat.equals(PASIF)) {
				query = session.createQuery("select inv from Investor as inv " +
				        "where   inv.firstName 				= :firstName and " +
				        "inv.lastName 				= :lastName and " +
				        "inv.fatherName 			= :fatherName and " +
				        "inv.motherName 			= :motherName and " +
				        "inv.country.countryCode 	= :countryCode and " +
				        "inv.birthPlace 			= :birthPlace and " +
				        "inv.birthDate 				= to_date(:birthDate,'YYYYMMDD') and " +
				        "inv.invStat 				= :invStat");
			}
			else {
				query = session.createQuery("select inv from Investor as inv " +
				        "where   inv.firstName 				= :firstName and " +
				        "inv.lastName 				= :lastName and " +
				        "inv.fatherName 			= :fatherName and " +
				        "inv.motherName 			= :motherName and " +
				        "inv.country.countryCode 	= :countryCode and " +
				        "inv.birthPlace 			= :birthPlace and " +
				        "inv.birthDate 				= to_date(:birthDate,'YYYYMMDD') and " +
				        "inv.invStat 				!= :invStat");
			}

			query.setParameter("firstName", firstName);
			query.setParameter("lastName", lastName);
			query.setParameter("fatherName", fatherName);
			query.setParameter("motherName", motherName);
			query.setParameter("countryCode", countryCode);
			query.setParameter("birthPlace", birthPlace);
			query.setParameter("birthDate", birthDate);
			query.setParameter("invStat", PASIF);
			iter = query.list().listIterator();
			Investor inv = null;
			if (iter.hasNext()) {
				inv = (Investor) iter.next();
			}
			return inv;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;

	}

	/**
	 * Yabancı gerçek yatırmcıyı bulur.
	 * 
	 * @param session
	 * @param firstName ad
	 * @param lastName soyad
	 * @param fatherName baba adı
	 * @param motherName anne adı
	 * @param countryCode ülke kodu
	 * @param birthPlace doğum yeri
	 * @param birthDate doğum tarihi
	 * @param gender cinsiyet
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestorForeignReal(
	        String firstName,
	        String lastName,
	        String birthDate,
	        String invStat,
	        String mernis) throws KSPException {
		ListIterator iter = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = null;
			if (invStat.equals(PASIF)) {
				query = session.createQuery("select inv from Investor as inv " +
				        "where   inv.firstName 				= :firstName and " +
				        "inv.lastName 				= :lastName and " +
				        "inv.birthDate 				= to_date(:birthDate,'YYYYMMDD') and " +
				        "inv.invStat 				= :invStat");
			}
			else {
				query = session.createQuery("select inv from Investor as inv " +
				        "where   inv.firstName = :firstName and " +
				        "inv.lastName = :lastName and " +
				        "inv.birthDate = to_date(:birthDate,'YYYYMMDD') and " +
				        "inv.invStat != :invStat and " +
				        "inv.mernis =:mernis");
			}

			query.setParameter("firstName", firstName);
			query.setParameter("lastName", lastName);
			query.setParameter("birthDate", birthDate);
			query.setParameter("invStat", PASIF);
			query.setParameter("mernis", new BigDecimal(mernis));
			iter = query.list().listIterator();
			Investor inv = null;
			if (iter.hasNext()) {
				inv = (Investor) iter.next();
			}
			return inv;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;

	}

	/**
	 * Kimlik arama;
	 * <p>
	 * yabancı tüzel için vergino girilmediyse ünvan,
	 * <p>
	 * vergino girildi temsilci_unvan girilmediyse ünvan, temsilci_unvan girildiyse temsilci ünvan,
	 * <p>
	 * yabancı gerçek için tüm zorunlu alanlar,
	 * <p>
	 * diğer için ünvan,
	 * <p>
	 * aksi durumda vergi no üzerinden arama yapılır
	 * 
	 * @param session
	 * @param tempInvestor geçici kimlik nesnesi
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestor(TempInvestor tempInvestor, String invStat) throws KSPException {
		try {
			String domReal = tempInvestor.getForeignFlg();
			String real = tempInvestor.getGercekTuzel();

			if (tempInvestor.getRegistryNo() > 0) {
				return AccountUtil.getInvestorByRegNo(String.valueOf(tempInvestor.getRegistryNo()));
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && null == tempInvestor.getMernis()) {

				return AccountUtil.getInvestorForeignReal(tempInvestor.getFirstName(),
				        tempInvestor.getLastName(),
				        tempInvestor.getFatherName(),
				        tempInvestor.getMotherName(),
				        tempInvestor.getCountry().getCountryCode(),
				        tempInvestor.getBirthPlace(),
				        tempInvestor.getBirthDate(),
				        tempInvestor.getGender(), invStat);
			}
			else if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) ||
			        (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && tempInvestor.getMernis() != null)) {

				return AccountUtil.getInvestorByMernis(tempInvestor.getMernis());
			}
			else {
				return AccountUtil.getInvestorByTitle(tempInvestor.getTitle(), invStat);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;

	}

	/**
	 * MKK sicil numarası aracılığıyla yatırımcıyı bulur
	 * 
	 * @param session
	 * @param criRegisterNumber yatırımcı MKK sicil numarası
	 * @param invStat kimlik durumu
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static Investor getInvestorByRegNo(String criRegisterNumber) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor as inv " +
			        "where inv.registryNo = :criRegisterNumber and " +
			        "inv.invStat != :invStat");
			query.setParameter("criRegisterNumber", Integer.parseInt(criRegisterNumber));
			query.setParameter("invStat", PASIF);
			List list = query.list();
			if (!list.isEmpty()) {
				return (Investor) list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static Investor getInvestorByRegNo(String criRegisterNumber, String invStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String hql = "select inv from Investor as inv where inv.registryNo = :criRegisterNumber ";
			if (null != invStat)
				hql += " and inv.invStat = :invStat";

			Query<Investor> query = session.createQuery(hql);
			query.setParameter("criRegisterNumber", Integer.parseInt(criRegisterNumber));
			if (null != invStat)
				query.setParameter("invStat", invStat);

			List<Investor> list = query.list();
			if (list.size() > 0) {
				return (Investor) list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Üye kodu ve MKK sicil numarası aracılığıyla güncellenen yatırımcı kaydını bulur
	 * 
	 * @param mbrId üye kodu
	 * @param criRegNo yatırımcı MKK sicil numarası
	 * @param status1
	 * @param status2
	 * @return yatırımcı güncelleme nesnesi
	 * @throws KSPException
	 */
	public static InvestorUpdate getInvestorUpdate(String mbrId, String criRegNo, String status1, String status2) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<InvestorUpdate> query = session.createQuery("select inv from InvestorUpdate as inv where inv.regNoOid.registryNo = :criRegNo and inv.statusCode not in(:status1,:status2 )");
			query.setParameter("criRegNo", Integer.parseInt(criRegNo));
			query.setParameter("status1", status1);
			query.setParameter("status2", status2);
			List<InvestorUpdate> list = query.list();
			if (list.size() > 0) {
				return list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * 
	 * @param mbrId
	 * @param criRegNo
	 * @param status1
	 * @return
	 * @throws KSPException
	 */
	public static InvestorUpdate getInvestorUpdate(String mbrId, String criRegNo, String status1) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String sqlStr = "select inv from InvestorUpdate as inv where inv.regNoOid.registryNo = :criRegNo and inv.statusCode = :status1 ";
			if (!"".equals(mbrId))
				sqlStr += "and inv.mbrIdOid.mbrId = :mbrId ";

			Query<InvestorUpdate> query = session.createQuery(sqlStr);
			query.setParameter("criRegNo", Integer.parseInt(criRegNo));
			query.setParameter("status1", status1);

			if (!"".equals(mbrId))
				query.setParameter("mbrId", mbrId);

			List<InvestorUpdate> list = query.list();
			if (list.size() > 0) {
				return list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * 
	 * @param mbrId
	 * @param criRegNo
	 * @param status1
	 * @return
	 * @throws KSPException
	 */
	public static InvestorUpdate getInvestorUpdate(String mbrId, BigDecimal mernis, String status) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from InvestorUpdate as inv " +
			        "where inv.mernis = :mernis and " +
			        "inv.mbrIdOid.mbrId = :mbrId and " +
			        "inv.statusCode = :status");

			query.setParameter("mernis", mernis);
			query.setParameter("mbrId", mbrId);
			query.setParameter("status", status);
			List list = query.list();
			if (list.size() > 0) {
				return (InvestorUpdate) list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Yatırımcı sicil bilgi değişiklik listesindeki durumu onay olan ve TC kimlik no içeren kayıtları bulur
	 * 
	 * @return liste halinde durumu onay olan ve TC kimlik no içeren kayıtlar
	 * @throws KSPException
	 */
	public static List getInvestorUpdateForMernis() throws KSPException {
		Session session = null;
		ListIterator iter = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv " +
			        "from InvestorUpdate as inv " +
			        "where inv.mernis is not null and " +
			        "inv.statusCode = :statusCode");
			query.setParameter("statusCode", DEGISIKLIK_ONAY);
			int maxResultCount = Integer
			        .parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_TH52_INV_UPDATE_FOR_MERNIS_MAX_COUNT", "100").getKeyValue());

			query.setMaxResults(maxResultCount);
			ArrayList outList = new ArrayList();
			iter = query.list().listIterator();
			while (iter.hasNext()) {
				outList.add((InvestorUpdate) iter.next());
			}
			return outList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Sicil OID aracılığıyla yatırımcıya ait adres bilgilerini bulur
	 * 
	 * @param registryNoOid yatırımcı sicil OID
	 * @return liste halinde adres bilgileri
	 * @throws KSPException
	 */
	public static List getAddressesByRegNoOid(String registryNoOid, String addressClass) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String str = ("select add from Address add where " +
			        "add.registryNoOid=:registryNoOid and " +
			        "add.mbrIdOid is null");
			if (StringUtils.isNotEmpty(addressClass))
				str += " and add.addressClass = :addressClass ";
			Query<?> query = session.createQuery(str);
			query.setParameter("registryNoOid", registryNoOid);
			if (StringUtils.isNotEmpty(addressClass))
				query.setParameter("addressClass", addressClass);
			List list = query.list();
			ArrayList arrList = new ArrayList();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add((Address) list.get(i));
			}
			return arrList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Üyeye ait adres bilgilerini bulur
	 * 
	 * @param mbrOid üye OID
	 * @return liste halinde üye adres bilgileri
	 * @throws KSPException
	 */
	static List getAddressesByMbrOid(String mbrOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select add from Address add where " +
			        "add.mbrIdOid=:mbrOid and " +
			        "add.registryNoOid is null ");
			query.setParameter("mbrOid", mbrOid);
			List list = query.list();
			ArrayList arrList = new ArrayList();
			for (int i = 0; i < list.size(); ++i) {
				Address adr = (Address) list.get(i);
				arrList.add(adr);
				HibernateUtil.evict(adr);
			}
			return arrList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Kodu verilen ülkeyi bulur.
	 * 
	 * @param countryCode ülke kodu
	 * @return ülke nesnesi
	 * @throws KSPException
	 */
	public static Country getCountry(String countryCode) throws KSPException {
		Country country = getCountryByCode(countryCode);
		if (country == null)
			throw new KSPException(TM218_errorCode, "Ülke kodu tanımlı olmalıdır.");
		return country;
	}

	/**
	 * Üyeye ait adres bilgilerini bulur
	 * 
	 * @param mbrOid üye OID
	 * @return liste halinde üye adres bilgileri
	 * @throws KSPException
	 */
	public static List<Country> getCountryByMernisCode(String countryDesc) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<Country> query = session.createQuery("select country from Country country where country.countryDesc like NVL(?,'%') ");
			query.setParameter("countryDesc", countryDesc);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * Şehir kodu aracılığıyla şehri bulur.
	 * 
	 * @param cityCode şehir kodu
	 * @return şehir nesnesi
	 * @throws KSPException
	 */
	public static City getCityByCode(String cityCode) {
		return new CityModel().findByCityCode(cityCode);
	}

	/**
	 * Ülke kodu aracılığı ile ülkeyi bulur.
	 * 
	 * @param countryCode (ülke kodu)
	 * @return Country nesnesi
	 * @throws KSPException
	 */
	public static Country getCountryByCode(String countryCode) throws KSPException {
		return new CountryModel().findByCountryCode(countryCode);
	}

	/**
	 * İlçe kodu aracılığıyla ilçeyi bulur.
	 * 
	 * @param countyCode şehir kodu
	 * @return ilçe nesnesi
	 * @throws KSPException
	 */
	public static County getCountyByCode(String cityCode, String countyCode) throws KSPException {
		return CacheUtil.getCountyByCityAndCountyCode(cityCode, countyCode);
	}
	
	/**
	 * Sektör kodu aracılığıyla sektör bilgilerini bulur.
	 * 
	 * @param sectorCode sektör kodu
	 * @return sektör nesnesi
	 * @throws KSPException
	 */
	public static Sector getSector(String sectorCode) throws KSPException {
		Session session = null;
		ListIterator iterator = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select s from Sector s where s.sectorCode=:mySectorCode");
			query.setParameter("mySectorCode", sectorCode);
			iterator = query.list().listIterator();

			if (iterator.hasNext()) {
				return (Sector) iterator.next();
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Alt sektör kodu aracılığıyla alt sektörü bulur.
	 * 
	 * @param subSectorCode alt sektör kodu
	 * @return alt sektör nesnesi
	 * @throws KSPException
	 */
	public static SubSector getSubSector(String subSectorCode) throws KSPException {
		Session session = null;
		ListIterator iterator = null;
		try {

			Integer.parseInt(subSectorCode); // bu alan integer gelmeli kontrol
			// ediliyor.

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sub from SubSector sub where sub.subSectorCode=:mySubSectorCode");
			query.setParameter("mySubSectorCode", subSectorCode);
			iterator = query.list().listIterator();

			if (iterator.hasNext()) {
				return (SubSector) iterator.next();
			}
			else {
				return null;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Sektör ve alt sektör kodu aracılığıyla alt sektörü bulur.
	 * 
	 * @param subSectorCode alt sektör kodu
	 * @return alt sektör nesnesi
	 * @throws KSPException
	 */
	public static SubSector getSubSector(String sectorCode, String subSectorCode) throws KSPException {
		Session session = null;
		Iterator<SubSector> iterator = null;
		try {
			if (StringUtils.isEmpty(subSectorCode))
				return null;

			Integer.parseInt(subSectorCode); // bu alan integer gelmeli kontrol ediliyor.

			session = HibernateUtil.getSession();
			Query<SubSector> query = session.createQuery("select sub from SubSector sub where sub.sector.sectorCode = :sectorCode and sub.subSectorCode = :subSectorCode");
			query.setParameter("sectorCode", sectorCode);
			query.setParameter("subSectorCode", Short.valueOf(subSectorCode));
			iterator = query.list().listIterator();

			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}

	/**
	 * 
	 * @param spIn
	 * @param t
	 * @param executeInNewTx
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String orderIndex, Throwable t, boolean executeInNewTx) throws KSPException {
		String errorCode = ErrorConstants._0000_errorCode;
		if (t != null) {
			errorCode = new KSPException(t).getCode();
			spIn.put("EXCEPTION_DETAIL", t.getMessage());
		}

		spIn.put("ERROR_CODE", errorCode);
		spIn.put("ORDER_INDEX", orderIndex != null ? orderIndex : "1");
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);

		if (executeInNewTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}
	
	/**
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 * @param newTrans
	 * @throws KSPException
	 */
	public static void callNotification(SP spin, String orderIndex,
			String errorCode, String errorDescription, boolean newTrans) throws KSPException {

		SP spNotification = new SP();

		spNotification
				.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		if (newTrans)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);
	}

	/**
	 * @param errCode
	 * @param orderIndex
	 * @param msgOid
	 * @param purpose
	 * @param sendRef
	 * @param sendMember
	 * @param spin SP, gonderilirse SP ile notification yapar.
	 * @param bNewTx true : executeInNewTx <br>
	 *            false : execute
	 * @throws KSPException
	 */
	public static void makeNotification(String errCode, String orderIndex, String msgOid, String purpose, String sendRef, String sendMember, SP spin,
	        boolean bNewTx) throws KSPException {
		if (spin == null)
			spin = new SP();
		if (orderIndex == null || orderIndex.equals("") || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
			orderIndex = "1";
		spin.put("ERROR_CODE", errCode);
		spin.put("TYPE", KSPConstants.HESAP);
		spin.put("PURPOSE", purpose);
		spin.put("MESSAGE_OID", msgOid);
		spin.put("SENDER_MEMBER", sendMember);
		spin.put("SENDER_REFERENCE", sendRef);
		spin.put("ORDER_INDEX", orderIndex);
		spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		try {
			if (bNewTx)
				ServiceExecuter.executeInNewTx(spin);
			else
				ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	/**
	 * Hesap ve kıymet bazında ihraccıya kısıtlanmış kayıtları bulur
	 * 
	 * @param accOid hesap oid
	 * @param isinOid isin oid
	 * @return liste halinde kısıtlanmış kayıtlar
	 * @throws KSPException
	 */
	public static List getInvestorInVisibleByIsin(String accOid, String isinOid) throws KSPException {
		Session session = null;
		ListIterator iterator = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			if (isinOid == null) {
				query = session.createQuery(
				        "from InvestorInVisible invInVis " +
				                "where invInVis.accOid = :accOid " +
				                "and invInVis.isinOid is null");
				query.setParameter("accOid", accOid);
			}
			else {
				query = session.createQuery(
				        "from InvestorInVisible invInVis " +
				                "where invInVis.accOid = :accOid " +
				                "and nvl(invInVis.isinOid, :isinOid) = :isinOid");

				query.setParameter("accOid", accOid);
				query.setParameter("isinOid", isinOid);
			}
			iterator = query.list().listIterator();
			ArrayList list = new ArrayList();
			while (iterator.hasNext()) {
				list.add((InvestorInVisible) iterator.next());
			}
			return list;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Yatırımcıya ait hesap ve üye bilgilerini bulur.
	 * 
	 * @param invOid yatırımcı sicil oid
	 * @return liste halinde yatırımcıya ait hesaplar ve yatırımcının bağlı olduğu üyeler
	 * @throws KSPException
	 */
	private static List getAccMbrByInvOid(String invOid) throws KSPException {

		Session session = null;
		ListIterator listIter = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select aim.account.objid,aim.memberByMbrIdOid.objid, " +
			        "aim.memberByMbrIdOid.mbrId,aim.mbrAccNo " +
			        "from AccsInMbr aim ,AccountIdentity accIdentity  " +
			        "where aim.account.objid = accIdentity.account.objid and " +
			        "accIdentity.investor.objid = :invOid " +
			        "order by aim.memberByMbrIdOid.mbrId,aim.mbrAccNo ");

			query.setParameter("invOid", invOid);
			ArrayList outList = new ArrayList();
			listIter = query.list().listIterator();
			while (listIter.hasNext()) {
				outList.add(listIter.next());
			}

			return outList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Yatırımcıya ait hesap ve üye bilgilerini bulur.
	 * 
	 * @param invOid yatırımcı sicil oid
	 * @return liste halinde yatırımcıya ait hesaplar ve yatırımcının bağlı olduğu üyeler
	 * @throws KSPException
	 */
	public static boolean isMusterekHesapExist(String oldInvOid, String newInvOid) throws KSPException {

		boolean isExist = false;
		Session session = null;
		ListIterator listIter = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select oldai.account.objid " +
			        "from AccountIdentity oldai ,AccountIdentity newai  " +
			        "where oldai.investor.objid =:oldInvOid " +
			        "and newai.investor.objid =:newInvOid " +
			        "and newai.account.objid=oldai.account.objid ");

			query.setParameter("oldInvOid", oldInvOid);
			query.setParameter("newInvOid", newInvOid);

			listIter = query.list().listIterator();
			if (listIter.hasNext()) {
				isExist = true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return isExist;
	}

	/**
	 * Gelen parametrenin sayisal deger olup olmadigini kontrol eder.
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isNumeric(String str) {
		try {
			Long.parseLong(str);
			if (str.length() > MAX_ORDER_NO_LENGTH)
				return false;
			return true;
		}
		catch (NumberFormatException err) {
			return false;
		}
	}

	
	public static boolean iscontainComma(String str) {
		String regex = "^.*[,].*$";
		return str.matches(regex);
	}
	
	/**
	 * TC kimlik no ve/veya Vergi No ya gore yatırımcıyı bulur.
	 * 
	 * @param session
	 * @param mernis TC kimlik no
	 * @param mernis Vergi No
	 * @return yatırımcı nesnesi
	 * @throws KSPException
	 */
	public static InvMergeRegistry getInvMergeRegistry(String oldRegNo, String newRegNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String sql = "from InvMergeRegistry imr where " +
			        "imr.oldInvestor.registryNo = :oldRegNo and " +
			        "imr.newInvestor.registryNo = :newRegNo and " +
			        "imr.opStat = :opStat ";

			Query<InvMergeRegistry> query = session.createQuery(sql);
			query.setParameter("oldRegNo", Integer.parseInt(oldRegNo));
			query.setParameter("newRegNo", Integer.parseInt(newRegNo));
			query.setParameter("opStat", SICIL_BIRLESTIRME_GIRIS);
			query.setMaxResults(1);
			List<InvMergeRegistry> list = query.list();
			InvMergeRegistry inv = null;
			if (list.size() > 0) {
				inv = list.get(0);
			}
			return inv;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * MKK sicil numarası ile güncellenecek('GR' durumunda) yatırımcı kaydını bulur
	 * 
	 * @param regNo yatırımcı MKK sicil numarası
	 * @param status1
	 * @param status2
	 * @return yatırımcı güncelleme nesnesi
	 * @throws KSPException
	 */
	public static InvestorMkkUpdate getInvestorMkkUpdate(String regNo, String invStat) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<InvestorMkkUpdate> query = session.createQuery("select inv from InvestorMkkUpdate as inv where inv.investor.registryNo = :criRegNo and (inv.opStat = :opStat)");
			query.setParameter("criRegNo", Integer.parseInt(regNo));
			query.setParameter("opStat", invStat);
			List<InvestorMkkUpdate> list = query.list();
			if (list.size() > 0) {
				return list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * @param errCode
	 * @param orderIndex
	 * @param msgOid
	 * @param purpose
	 * @param sendRef
	 * @param sendMember
	 * @param spin SP, gonderilirse SP ile notification yapar.
	 * @param bNewTx true : executeInNewTx <br>
	 *            false : execute
	 * @throws KSPException
	 */
	public static void makeStateChangeNotification(TempInvestor tempInvestor) throws Exception {
		try {
			String purpose = "STATE_CHANGE";

			SP spin = new SP();
			spin.put("ERROR_CODE", _0000_errorCode);
			spin.put("TYPE", KSPConstants.HESAP);
			spin.put("MESSAGE_OID", tempInvestor.getAccMbr().getMsgIdOid());
			spin.put("MSG_SEQ_NO", tempInvestor.getMsgSeqNo().toString());
			SP sp = call_ACCESS_CONTROL_GET_MESSAGE(tempInvestor.getAccMbr().getMsgIdOid());
			spin.put("SENDER_REFERENCE", sp.existsKey("SENDER_REFERENCE") ? sp.getAsString("SENDER_REFERENCE") : "");
			Member mbr = getMemberByOid(sp.getAsString("SENDER_MEMBER_OID"));
			spin.put("SENDER_MEMBER", mbr.getMbrId());
			spin.put("MESSAGE_ID", sp.existsKey("MESSAGE_ID") ? sp.getAsString("MESSAGE_ID") : "");
			spin.put("ORDER_INDEX", tempInvestor.getMsgSeqNo().toString());
			spin.put(PARAM_KEY_MBR_ID, tempInvestor.getAccMbr().getMbrId());
			spin.put("MBR_ACC_NO", tempInvestor.getAccMbr().getMbrAccNo());
			spin.put("PURPOSE", purpose);
			spin.put("MERNIS", tempInvestor.getMernis() != null ? tempInvestor.getMernis().toString() : "");
			spin.put("NAME", tempInvestor.getFirstName());
			spin.put("LAST_NAME", tempInvestor.getLastName());
			spin.put("TITLE", tempInvestor.getTitle());
			spin.put("TAX_NO", tempInvestor.getTaxNo());
			spin.put("MERNIS_STATE", tempInvestor.getInvStat());
			spin.put("MALIYE_STATE", tempInvestor.getMaliyeStat());
			spin.put("MERNIS_REASON", tempInvestor.getMernisStatReason());
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * @param errCode
	 * @param orderIndex
	 * @param msgOid
	 * @param purpose
	 * @param sendRef
	 * @param sendMember
	 * @param spin SP, gonderilirse SP ile notification yapar.
	 * @param bNewTx true : executeInNewTx <br>
	 *            false : execute
	 * @throws KSPException
	 */
	public static void makeStateChangeNotification(TempInvWithoutAccount tempInvestor) throws Exception {
		try {
			String purpose = "CREATE_INVESTOR_STATE_CHANGE";

			SP spin = new SP();
			spin.put("ERROR_CODE", _0000_errorCode);
			spin.put("TYPE", KSPConstants.HESAP);
			spin.put("MESSAGE_OID", tempInvestor.getEntryMsgIdOid());
			spin.put("MSG_SEQ_NO", tempInvestor.getMsgSeqNo().toString());
			SP sp = call_ACCESS_CONTROL_GET_MESSAGE(tempInvestor.getEntryMsgIdOid());
			spin.put("SENDER_REFERENCE", sp.existsKey("SENDER_REFERENCE") ? sp.getAsString("SENDER_REFERENCE") : "");
			Member mbr = getMemberByOid(sp.getAsString("SENDER_MEMBER_OID"));
			spin.put("SENDER_MEMBER", mbr.getMbrId());
			spin.put("MESSAGE_ID", sp.existsKey("MESSAGE_ID") ? sp.getAsString("MESSAGE_ID") : "");
			spin.put("ORDER_INDEX", tempInvestor.getMsgSeqNo().toString());
			spin.put(PARAM_KEY_MBR_ID, tempInvestor.getMember().getMbrId());
			spin.put("PURPOSE", purpose);
			spin.put("MERNIS", tempInvestor.getMernis() != null ? tempInvestor.getMernis().toString() : "");
			spin.put("NAME", tempInvestor.getFirstName());
			spin.put("LAST_NAME", tempInvestor.getLastName());
			spin.put("TITLE", tempInvestor.getTitle());
			spin.put("TAX_NO", tempInvestor.getTaxNo());
			spin.put("MERNIS_STATE", tempInvestor.getInvStat());
			spin.put("MALIYE_STATE", tempInvestor.getMaliyeStat());
			spin.put("MERNIS_REASON", tempInvestor.getMernisStatReason());
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * Sicil üzerindeki değişiklikler için INVESTOR_LOG kaydını yaratır.
	 * 
	 * @throws KSPException
	 */
	public static void createInvLog(String msgOID, String entMbrUserOid, String appMbrUserOid, Investor investor, Account acc,
	        InvLogFieldMapping updatedField, String oldValue, String newValue, InvLogOperation logOp) throws Exception {

		createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, acc, updatedField, oldValue, newValue, logOp, true);
	}

	/**
	 * Sicil üzerindeki değişiklikler için INVESTOR_LOG kaydını yaratır.
	 * 
	 * @throws KSPException
	 */
	public static void createAddressesLogs(String updMbrId, Address address,
	        String entryMsgIdOid, String approveMsgIdOid, String csdAccIdOid, BigDecimal entryMsgSeqNo, BigDecimal approveMsgSeqNo) throws Exception {

		Session session = HibernateUtil.getSession();
		AddressLog addressLog = new AddressLog();
		addressLog.setAddressNo(address.getAddressNo());
		addressLog.setLogsAddress(address);
		addressLog.setRegistryNoOid(address.getRegistryNoOid());
		addressLog.setMbrIdOid(address.getMbrIdOid());
		addressLog.setAddress1(address.getAddress1());
		addressLog.setAddress2(address.getAddress2());
		addressLog.setAddress3(address.getAddress3());
		addressLog.setAddressType(address.getAddressType());
		addressLog.setCityIdOId(address.getCityIdOId());
		addressLog.setCityName(address.getCityName());
		addressLog.setAddressClass(address.getAddressClass());
		addressLog.setCountryCode(address.getCountryCode());
		addressLog.setDistrict(address.getDistrict());
		addressLog.setEmail1(address.getEmail1());
		addressLog.setEmail2(address.getEmail2());
		addressLog.setEmail3(address.getEmail3());
		addressLog.setFax(address.getFax());
		addressLog.setMobile(address.getMobile());
		addressLog.setPostalCode(address.getPostalCode());
		addressLog.setProvince(address.getProvince());
		addressLog.setState(address.getState());
		addressLog.setTel(address.getTel());
		addressLog.setTownship(address.getTownship());
		if (StringUtils.isNotBlank(address.getTownship())) {
			County county = new CountyModel().findCountyByCode(address.getTownship());
			if (county != null)
				addressLog.setCountyCodeOId(county.getObjid());
		}
		addressLog.setWard(address.getWard());
		addressLog.setWardCode(address.getWardCode());
		addressLog.setStreetCode(address.getStreetCode());
		addressLog.setStreetDesc(address.getStreetDesc());
		addressLog.setWebSite(address.getWebSite());
		addressLog.setZip(address.getZip());
		addressLog.setEntryMsgIdOid(entryMsgIdOid);
		addressLog.setEntryMsgSeqNo(entryMsgSeqNo);
		addressLog.setApproveMsgIdOid(approveMsgIdOid);
		addressLog.setApproveMsgSeqNo(approveMsgSeqNo);
		addressLog.setCsdAccIdOid(csdAccIdOid);
		addressLog.setUpdMbrIdOid(updMbrId);
		addressLog.setOpDate(new MKKDateTime().getDateTime());
		session.save(addressLog);
		session.flush();
	}

	/**
	 * Sicil üzerindeki değişiklikler için INVESTOR_LOG kaydını yaratır.
	 * 
	 * @throws KSPException
	 */
	public static void createInvLog(String msgOID, String entMbrUserOid, String appMbrUserOid, Investor investor, Account acc,
	        InvLogFieldMapping updatedField, String oldValue, String newValue, InvLogOperation logOp, boolean flush) throws Exception {
		Session session = HibernateUtil.getSession();
		InvestorLog invLog = new InvestorLog();
		invLog.setMsgIdOid(msgOID);
		invLog.setEntMbrUserOid(entMbrUserOid);
		invLog.setAppMbrUserOid(appMbrUserOid);
		invLog.setInvestor(investor);
		invLog.setAccount(acc);
		invLog.setUpdatedField(updatedField);
		invLog.setOldValue(oldValue);
		invLog.setNewValue(newValue);
		invLog.setOperation(logOp);
		invLog.setUpdateDate(new MKKDateTime(true).getTime());
		session.save(invLog);
		if (flush)
			session.flush();
	}

	/**
	 * Sicil bilgileri güncelleme yapan işlemi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	public static InvLogOperation getInvLogOperation(String opType) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			InvLogOperation invLogOp = null;
			Query<?> query = session.createQuery("select invLogOp from InvLogOperation as invLogOp " +
			        "where invLogOp.opType = :opType");
			query.setParameter("opType", opType);
			List list = query.list();
			if (list.size() > 0) {
				invLogOp = (InvLogOperation) list.get(0);
			}
			return invLogOp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Hesap bilgileri güncelleme yapan işlemi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	public static AccountLogOperation getAccLogOperation(String opType) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			AccountLogOperation accLogOp = null;
			Query<?> query = session.createQuery("select accLogOp from AccountLogOperation as accLogOp " +
			        "where accLogOp.opType = :opType");
			query.setParameter("opType", opType);
			List list = query.list();
			if (list.size() > 0) {
				accLogOp = (AccountLogOperation) list.get(0);
			}
			return accLogOp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static boolean isValueChanged(Object oldValue, Object newValue) {
		if ((null != oldValue && !oldValue.equals(newValue)) ||
		        (null != newValue && !newValue.equals(oldValue))) {
			return true;
		}
		return false;
	}

	/**
	 * 
	 * @param sExchangeDate
	 * @return sSettlementDate of ExcahengeDate
	 * @throws KSPException
	 * @author mdemir
	 */
	public static String updateTitleForAllAccounts(Investor investor, String firstName, String lastName, String title) throws Exception {
		Iterator it = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Set accIdentitySet = investor.getAccountIdentities();
			it = accIdentitySet.iterator();
			boolean jointAdded = false;
			String accInMbrTitleIndvd = null;
			String accInMbrTitleJoint = null;

			if (null != title) {
				accInMbrTitleIndvd = title;
			}
			else {
				accInMbrTitleIndvd = (null != firstName ? firstName : "") + " " + (null != lastName ? lastName : "");
			}

			accInMbrTitleJoint = accInMbrTitleIndvd;

			while (it.hasNext()) {

				AccountIdentity accountIdentity = (AccountIdentity) it.next();
				Account account = accountIdentity.getAccount();

				if (MUSTEREK_HESAP.equals(account.getJointAcc()) && !jointAdded) {
					accInMbrTitleJoint += " (müsterek)";
					jointAdded = true;
				}

				if (account.getAccsInMbrs() != null) {
					AccsInMbr aim = account.getAccsInMbrs();
					if (MUSTEREK_HESAP.equals(account.getJointAcc())) {
						if (accInMbrTitleJoint.length() > 100) {
							accInMbrTitleJoint = accInMbrTitleJoint.substring(0, 100);
						}
						aim.setTitle(accInMbrTitleJoint);
					}
					else {
						if (accInMbrTitleIndvd.length() > 100) {
							accInMbrTitleIndvd = accInMbrTitleIndvd.substring(0, 100);
						}
						aim.setTitle(accInMbrTitleIndvd);
					}

					session.update(aim);
				}
			}

			session.update(investor);
			session.flush();
			return null;
		}
		finally {
			it = null;
		}
	}

	/**
	 * Gönderilen hesaba ait "Rehin ve Genel kurul ilişkisi olmayan bakiye", "rehin ilişkili bakiye ","rehin ve genel kurul ilişkili bakiye" ve "genel kurul ilişkili bakiye" kayıtlarını
	 * INV_BULK_QUERY_BALANCE_LOGS tablosuna ekler.
	 * 
	 * @param Session session
	 * @param InvBulkQueryLog invBulkQueryLog
	 * @param Account account
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSERT_BALANCE_DETAIL_INTO_BALANCE_LOG)
	public SP insertBalanceDetailIntoInvBulkQueryBalanceLog(SP spin) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			InvBulkQueryLog invBulkQueryLog = (InvBulkQueryLog) spin.getAsObject("INV_BULK_QUERY_LOG");
			Account account = (Account) spin.getAsObject("ACCOUNT");
			boolean hasAccBalance = false;

			SP spBalances = AccountUtil.call_INSTRUCTION_GET_ACCOUNT_BALANCES_BY_ACC_OID(account.getObjid());
			for (int i = 0; i < spBalances.getSize("BALANCE"); i++) {
				String addDefCodeOid = spBalances.getAsString("BALANCE", i, "ADD_DEF_CODE_OID");
				String subAccCodeOid = spBalances.getAsString("BALANCE", i, "SUBACCOUNT_OID");
				String isinMicOid = spBalances.getAsString("BALANCE", i, "ISIN_MIC_OID");
				BigDecimal balance = spBalances.get("BALANCE", i, "BALANCE").toBigDecimal();

				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				// Rehin ve Genel Kurul ilişkisi bulunmayan bakiye kayıtları
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// INV_BULK_QUERY_BALANCE_LOGS
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// tablosuna
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// atılır.Bunun
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// için
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// ilgili
				// hesabın alt hesabı RHNA ve GKRL harici, bakiyesi 0 dan büyük
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// olan
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// bakiye
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// kayıtları
				///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// çekilir.
				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if (!(REHIN_ALINAN_KIYMETLER.equals(subAccCodeOid))) {
					if (new BigDecimal(0).compareTo(balance) < 0) {
						InvBulkQueryBalanceLog balanceLog = new InvBulkQueryBalanceLog();
						balanceLog.setInvBulkQueryLog(invBulkQueryLog);
						balanceLog.setAccount(account);
						balanceLog.setAddDefCodeOid(addDefCodeOid);
						balanceLog.setIsinMicOid(isinMicOid);
						balanceLog.setSubAccCodeOid(subAccCodeOid);
						balanceLog.setBalance(balance);
						session.save(balanceLog);
						hasAccBalance = true;
					}
				}
			}

			/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
			// Rehin bakiyesi kayıtları INV_BULK_QUERY_BALANCE_LOGS tablosuna
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// atılır.Bunun
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// için
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// ilgili
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// hesabın
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// rehin
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// gönderen
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// (SDR_ACC_ID_OID)
			// hesap olup rehin saklayan alt hesabın RHNA olduğu rehin bakiyesi
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// 0
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// dan
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// büyük
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// rehin
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// bakiyesi
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// kayıtları
			///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// çekilir.
			/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
			SP spPlBalances = call_COLLATERAL_FIND_ACCOUNT_RELATED_PL_LIST(account.getObjid());
			for (int i = 0; i < spPlBalances.getSize("TABLE"); i++) {
				String rcvSubAccOid = spPlBalances.getAsString("TABLE", i, "RCV_SUBACCOUNT");
				String sdrAccIdOid = spPlBalances.getAsString("TABLE", i, "SENDER_ACCOUNT");
				BigDecimal balance = spPlBalances.get("TABLE", i, "AMOUNT").toBigDecimal();
				String isinMicOid = spPlBalances.getAsString("TABLE", i, "ISIN_MIC");
				String addDefCodeOid = spPlBalances.getAsString("TABLE", i, "ADD_DEF_OID");
				String rcvMbrIdOid = spPlBalances.getAsString("TABLE", i, "RCV_MEMBER");
				String rcvAccIdOid = spPlBalances.getAsString("TABLE", i, "RCV_ACCOUNT");

				String rcvSubAcc = CacheHelper.getCacheByOid(rcvSubAccOid, SubAccount.class).getSubAccCode();
				Account sdrAcc = AccountUtil.getAccountByOid(sdrAccIdOid);
				Member rcvMbr = AccountUtil.getMemberByOid(rcvMbrIdOid);
				Account rcvAcc = AccountUtil.getAccountByOid(rcvAccIdOid);

				if (REHIN_ALINAN_KIYMETLER.equals(rcvSubAcc)) {
					if (new BigDecimal(0).compareTo(balance) < 0) {
						InvBulkQueryBalanceLog balanceLog = new InvBulkQueryBalanceLog();
						balanceLog.setInvBulkQueryLog(invBulkQueryLog);
						balanceLog.setAccount(sdrAcc);
						balanceLog.setAddDefCodeOid(addDefCodeOid);
						balanceLog.setIsinMicOid(isinMicOid);
						balanceLog.setSubAccCodeOid(rcvSubAccOid);
						balanceLog.setBalance(balance);
						balanceLog.setPlRcvMember(rcvMbr);
						balanceLog.setPlRcvAccount(rcvAcc);
						session.save(balanceLog);
						hasAccBalance = true;
					}
				}
			}

			if (!hasAccBalance) {
				InvBulkQueryBalanceLog balanceLog = new InvBulkQueryBalanceLog();
				balanceLog.setInvBulkQueryLog(invBulkQueryLog);
				balanceLog.setAccount(account);
				balanceLog.setBalance(new BigDecimal("0"));
				session.save(balanceLog);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * Sicil değişiklik bilgilerini sp'ye atar
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP putSpListUpdatedFields(SP spNotif, String fieldCode, String oldValue, String newValue) throws KSPException {
		try {
			String fieldOldValue = AccountUtil.getFieldLookupValue(fieldCode, oldValue);
			String fieldNewValue = AccountUtil.getFieldLookupValue(fieldCode, newValue);
			String field = AccountUtil.getFieldValue(fieldCode);
			int index = 0;

			if (spNotif.existsKey("UPDATE_LIST", 0, "UPDATED_FIELD"))
				index = spNotif.getSize("UPDATE_LIST");
			spNotif.put("UPDATE_LIST", index, "UPDATED_FIELD", field);
			spNotif.put("UPDATE_LIST", index, "UPDATED_FIELD_OLD_VALUE", fieldOldValue);
			spNotif.put("UPDATE_LIST", index, "UPDATED_FIELD_NEW_VALUE", fieldNewValue);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spNotif;
	}

	/**
	 * Sicil değişiklik bilgilerini üye bazıda bildirime gönderir
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	public static void sendNotifInvestorUpdatedFields(SP spNotif, Investor investor, String process, String msgID, String msgOID, String sendRef,
	        String sendMember, boolean bildirimYapilmasin) throws KSPException {

		ListIterator iter = null;
		try {

			String purpose = bildirimYapilmasin ? AccountConstants.PURPOSE_NO_NOTIF_INVESTOR_LOG : AccountConstants.PURPOSE_NOTIF_INVESTOR_LOG;
			String firstName = null != investor.getFirstName() ? investor.getFirstName() : "";
			String lastName = null != investor.getLastName() ? investor.getLastName() : "";
			String title = null != investor.getTitle() ? investor.getTitle() : "";

			spNotif.put("SUBJECT_PARAM", "SİCİL BİLGİLERİ DEĞİŞİKLİK - " + firstName + " " + lastName + " " + title);
			spNotif.put("REGISTRY_NO", investor.getRegistryNo());
			spNotif.put("FIRST_NAME", firstName);
			spNotif.put("LAST_NAME", lastName);
			spNotif.put("TITLE", title);
			spNotif.put("MESSAGE_ID", msgID);
			spNotif.put("UPDATE_DATE", new MKKDateTime(true).toDateString("/"));
			spNotif.put("PROCESS", process);
			spNotif.put("MERNIS", investor.getMernis());

			ArrayList mbrList = new ArrayList();
			ArrayList accList = new ArrayList();
			iter = AccountUtil.getAccMbrByInvOid(investor.getObjid()).listIterator();
			int listIndex = 0;
			while (iter.hasNext()) {
				Object[] currentRow = (Object[]) iter.next();
				accList.add(listIndex, currentRow[3].toString());// yatırımcıya
				// ait
				// hesaplar
				// çkiliyor
				mbrList.add(listIndex++, currentRow[2].toString());// yatırımcıya
				// ait
				// üyeler
				// çkiliyor
			}

			String tempMbrId = "";
			int size = 0;
			if (mbrList.size() > 0)
				tempMbrId = mbrList.get(0).toString();

			for (int i = 0; i < accList.size(); ++i) {
				String mbrId = mbrList.get(i).toString();
				if (!mbrId.equals(tempMbrId)) {
					AccountUtil.makeNotification(_0000_errorCode, "1", msgOID, purpose, sendRef, sendMember, spNotif, false);
					tempMbrId = mbrId;
					size = spNotif.getSize("ACCOUNT_LIST");
					for (int j = size; j > 0; j--) {
						spNotif.remove("ACCOUNT_LIST", j - 1, PARAM_KEY_MBR_ID);
						spNotif.remove("ACCOUNT_LIST", j - 1, "MBR_ACC_NO");
					}
					size = 0;
				}
				spNotif.put(PARAM_KEY_MBR_ID, mbrId);
				spNotif.put("ACCOUNT_LIST", size, PARAM_KEY_MBR_ID, mbrList.get(i).toString());
				spNotif.put("ACCOUNT_LIST", size, "MBR_ACC_NO", accList.get(i).toString());
				size++;
			}
			if (size > 0)
				AccountUtil.makeNotification(_0000_errorCode, "1", msgOID, purpose, sendRef, sendMember, spNotif, false);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
	}

	private static String getFieldLookupValue(String field, String value) throws KSPException {
		InvLogFieldLookups fieldLookups = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select fieldLookups from InvLogFieldLookups as fieldLookups " +
			        "where fieldLookups.fieldMapping.keyCode= :field " +
			        "and fieldLookups.keyCode=:value ");
			query.setParameter("field", field);
			query.setParameter("value", value);
			List list = query.list();
			if (list.size() > 0) {
				fieldLookups = (InvLogFieldLookups) list.get(0);
				return fieldLookups.getValue();
			}
			else
				return value;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static String getFieldValue(String fieldCode) throws KSPException {
		InvLogFieldMapping field = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select field from InvLogFieldMapping as field " +
			        "where field.keyCode= :fieldCode ");
			query.setParameter("fieldCode", fieldCode);
			List list = query.list();
			if (list.size() > 0) {
				field = (InvLogFieldMapping) list.get(0);
				return field.getValue();
			}
			else
				return fieldCode;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP getRegNoByAcc(SP spIn) throws KSPException {
		Session session = null;
		String regNo = "";
		String title = "";
		SP spOut = new SP();
		try {
			String accMbrId = spIn.getAsString("MEMBER_ID");
			String accClassCode = spIn.getAsString("ACC_CLASS");
			String accClassCode2 = "";
			String mbrAccNo = spIn.getAsString("ACC_NO");

			if (accClassCode.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB))
				accClassCode2 = YTRMC_FONU_SKLM_HSB;
			else if (accClassCode.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB))
				accClassCode2 = YTRM_ORTK_SKLM_HSB;
			session = HibernateUtil.getSession();
			String querySTR = "select ai.investor.registryNo,ai.investor.title " +
			        "from AccsInMbr aim,AccountIdentity ai " +
			        "where aim.chMbrCode =(select aim2.chMbrCode " +
			        "from AccsInMbr aim2 " +
			        "where aim2.memberByMbrIdOid.mbrId =:accMbrId " +
			        "and aim2.account.accountClass.accClass =:accClassCode " +
			        "and aim2.mbrAccNo =:accNo " +
			        ") " +
			        "and aim.memberByMbrIdOid.mbrId =:tvsMbrCode " +
			        "and ai.account.objid = aim.account.objid " +
			        "and aim.account.accountClass.accClass =:accClassCode2 ";
			Query<?> query = session.createQuery(querySTR);
			query.setParameter("accMbrId", accMbrId);
			query.setParameter("accClassCode", accClassCode);
			query.setParameter("accClassCode2", accClassCode2);
			query.setParameter("accNo", mbrAccNo);
			query.setParameter("tvsMbrCode", TAKASBANK_CODE);
			List list = query.list();
			if (list.size() > 0) {
				Object[] res = (Object[]) list.get(0);
				regNo = res[0].toString();
				title = res[1].toString();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		spOut.put("REG_NO", regNo);
		spOut.put("TITLE", title);
		return spOut;
	}

	public static Investor doUpdateInvestor(InvestorUpdate investorUpdate, SP spIn) throws KSPException {

		boolean isFirstNameChanged = false;
		boolean isLastNameChanged = false;
		Investor investor = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			SP spNotif = new SP();

			Mernis mernis = MernisUtil.getMernis(investorUpdate.getMernis());
			investor = AccountUtil.getInvestorByMernis(investorUpdate.getMernis());
			String msgOID = investorUpdate.getMsgIdOid();
			String oldFirstName = investor == null ? "" : investor.getFirstName();
			String oldLastName = investor == null ? "" : investor.getLastName();
			String oldMotherName = investor == null ? "" : investor.getMotherName();
			String oldFatherName = investor == null ? "" : investor.getFatherName();
			String oldBirthDate = investor == null ? "" : investor.getBirthDate();
			String oldMernis = investor == null ? "" : investor.getMernis() == null ? "" : investor.getMernis().toString();

			SP msgSp = new SP();
			msgSp.put("MESSAGE_OID", msgOID);
			msgSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSp = ServiceExecuter.execute(msgSp);

			String msgID = msgSp.getAsString("MESSAGE_ID");
			String sendRef = msgSp.getAsString("SENDER_REFERENCE");
			String sendMemberOid = msgSp.getAsString("SENDER_MEMBER_OID");

			SP mbrSp = new SP();
			mbrSp.put("OID", sendMemberOid);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.execute(mbrSp);

			String sendMember = mbrSp.getAsString(PARAM_KEY_MBR_ID);

			String entMbrUserOid = investorUpdate.getEntMbrUserOid();
			String appMbrUserOid = investorUpdate.getAppMbrUserOid();

			if ((mernis != null) && (investor != null)) {
				InvLogOperation logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH40);
				if (AccountUtil.isValueChanged(investor.getBirthDate(), mernis.getBirthDate())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_DATE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthDate(),
					        mernis.getBirthDate(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_DATE, investor.getBirthDate(),
					        mernis.getBirthDate());
					investor.setBirthDate(mernis.getBirthDate());
				}

				if (AccountUtil.isValueChanged(investor.getBirthPlace(), mernis.getBirthPlace())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_PLACE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthPlace(),
					        mernis.getBirthPlace(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_PLACE, investor.getBirthPlace(),
					        mernis.getBirthPlace());
					investor.setBirthPlace(mernis.getBirthPlace());
				}

				if (AccountUtil.isValueChanged(investor.getBloodType(), mernis.getBloodType())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BLOOD_TYPE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBloodType(),
					        mernis.getBloodType(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BLOOD_TYPE, investor.getBloodType(),
					        mernis.getBloodType());
					investor.setBloodType(mernis.getBloodType());
				}

				if (AccountUtil.isValueChanged(investor.getFamilyRowNo(), mernis.getFamilyRowNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FAMILY_ROW_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFamilyRowNo(),
					        mernis.getFamilyRowNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FAMILY_ROW_NO, investor.getFamilyRowNo(),
					        mernis.getFamilyRowNo());
					investor.setFamilyRowNo(mernis.getFamilyRowNo());
				}

				if (AccountUtil.isValueChanged(investor.getFatherName(), mernis.getFatherName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFatherName(),
					        mernis.getFatherName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FATHER_NAME, investor.getFatherName(),
					        mernis.getFatherName());
					investor.setFatherName(mernis.getFatherName());
				}

				if (AccountUtil.isValueChanged(investor.getFirstName(), mernis.getFirstName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FIRST_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFirstName(),
					        mernis.getFirstName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FIRST_NAME, investor.getFirstName(),
					        mernis.getFirstName());
					investor.setFirstName(mernis.getFirstName());
					isFirstNameChanged = true;
				}

				if (AccountUtil.isValueChanged(investor.getGender(), mernis.getGender())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GENDER);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGender(),
					        mernis.getGender(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_GENDER, investor.getGender(), mernis.getGender());
					investor.setGender(mernis.getGender());
				}

				if (AccountUtil.isValueChanged(investor.getIdSerial(), mernis.getIdSerial())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIdSerial(),
					        mernis.getIdSerial(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ID_SERIAL, investor.getIdSerial(), mernis.getIdSerial());
					investor.setIdSerial(mernis.getIdSerial());
				}

				if (AccountUtil.isValueChanged(investor.getIdSerialNo(), mernis.getIdSerialNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIdSerialNo(),
					        mernis.getIdSerialNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ID_SERIAL_NO, investor.getIdSerialNo(),
					        mernis.getIdSerialNo());
					investor.setIdSerialNo(mernis.getIdSerialNo());
				}

				if (AccountUtil.isValueChanged(investor.getIssuedAt(), mernis.getIssuedAt())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ISSUED_AT);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIssuedAt(),
					        mernis.getIssuedAt(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ISSUED_AT, investor.getIssuedAt(), mernis.getIssuedAt());
					investor.setIssuedAt(mernis.getIssuedAt());
				}

				if (AccountUtil.isValueChanged(investor.getLastName(), mernis.getLastName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_LAST_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLastName(),
					        mernis.getLastName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_LAST_NAME, investor.getLastName(), mernis.getLastName());
					investor.setLastName(mernis.getLastName());
					isLastNameChanged = true;
				}

				if (AccountUtil.isValueChanged(investor.getMaritalStat(), mernis.getMaritalStat())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MARITAL_STATUS);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMaritalStat(),
					        mernis.getMaritalStat(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MARITAL_STATUS, investor.getMaritalStat(),
					        mernis.getMaritalStat());
					investor.setMaritalStat(mernis.getMaritalStat());
				}

				if (AccountUtil.isValueChanged(investor.getMotherName(), mernis.getMotherName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMotherName(),
					        mernis.getMotherName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MOTHER_NAME, investor.getMotherName(),
					        mernis.getMotherName());
					investor.setMotherName(mernis.getMotherName());
				}

				if (mernis.getNufKayitIl() != investor.getNufKayitIl()) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_IL);
					City oldCity = AccountUtil.getCityByCode(investor.getNufKayitIl() + "");
					City newCity = AccountUtil.getCityByCode(mernis.getNufKayitIl() + "");
					String oldValue = null != oldCity ? oldCity.getCityDesc() : null;
					String newValue = null != newCity ? newCity.getCityDesc() : null;
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue, logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_IL, oldValue, newValue);
					investor.setNufKayitIl(mernis.getNufKayitIl());
				}

				if (AccountUtil.isValueChanged(investor.getNufKayitIlce(), mernis.getNufKayitIlce())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_ILCE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getNufKayitIlce(),
					        mernis.getNufKayitIlce(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_ILCE, investor.getNufKayitIlce(),
					        mernis.getNufKayitIlce());
					investor.setNufKayitIlce(mernis.getNufKayitIlce());
				}

				if (AccountUtil.isValueChanged(investor.getNufKayitMahKoy(), mernis.getNufKayitMahKoy())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getNufKayitMahKoy(),
					        mernis.getNufKayitMahKoy(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY, investor.getNufKayitMahKoy(),
					        mernis.getNufKayitMahKoy());
					investor.setNufKayitMahKoy(mernis.getNufKayitMahKoy());
				}

				if (AccountUtil.isValueChanged(investor.getReasonOfIssue(), mernis.getReasonOfIssue())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_REASON_OF_ISSUE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getReasonOfIssue(),
					        mernis.getReasonOfIssue(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_REASON_OF_ISSUE, investor.getReasonOfIssue(),
					        mernis.getReasonOfIssue());
					investor.setReasonOfIssue(mernis.getReasonOfIssue());
				}

				if (AccountUtil.isValueChanged(investor.getReligion(), mernis.getReligion())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_RELIGION);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getReligion(),
					        mernis.getReligion(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_RELIGION, investor.getReligion(), mernis.getReligion());
					investor.setReligion(mernis.getReligion());
				}

				if (AccountUtil.isValueChanged(investor.getRowNo(), mernis.getRowNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ROW_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getRowNo(),
					        mernis.getRowNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ROW_NO, investor.getRowNo(), mernis.getRowNo());
					investor.setRowNo(mernis.getRowNo());
				}

				if (AccountUtil.isValueChanged(investor.getVerilisTarihi(), mernis.getVerilisTarihi())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VERILIS_TARIHI);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getVerilisTarihi(),
					        mernis.getVerilisTarihi(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_VERILIS_TARIHI, investor.getVerilisTarihi(),
					        mernis.getVerilisTarihi());
					investor.setVerilisTarihi(mernis.getVerilisTarihi());
				}

				if (AccountUtil.isValueChanged(investor.getVolumeNo(), mernis.getVolumeNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VOLUME_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getVolumeNo(),
					        mernis.getVolumeNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_VOLUME_NO, investor.getVolumeNo(), mernis.getVolumeNo());
					investor.setVolumeNo(mernis.getVolumeNo());
				}

				SP exchangeSP = new SP();
				exchangeSP.putAll(spIn);

				AccountUtil.call_SERVICE_EXCHANGEBAN_UPDATE_REGISTRY_NO_OID(investor.getObjid(), investor.getRegistryNo(), oldFirstName, oldLastName,
				        oldMernis, oldFatherName, oldMotherName, oldBirthDate,
				        investor.getTitle(), investor.getTaxNo(), investor.getObjid(), investor.getRegistryNo(), investor.getFirstName(), investor.getLastName(),
				        investor.getMernis() == null ? "" : investor.getMernis().toString(), investor.getFatherName(), investor.getMotherName(), investor.getBirthDate(),
				        investor.getTitle(), investor.getTaxNo(), "", exchangeSP, "");

				if (isFirstNameChanged || isLastNameChanged) {
					AccountUtil.updateTitleForAllAccounts(investor, investor.getFirstName(), investor.getLastName(), investor.getTitle());
				}

				investorUpdate.setStatusCode(DEGISIKLIK_TAMAM);// OK

				session.update(investor);
				session.update(investorUpdate);
				session.flush();

				if (spNotif.getSize("UPDATE_LIST") > 0)
					AccountUtil.sendNotifInvestorUpdatedFields(spNotif, investor, AccountConstants.PROCESS_TH40, msgID, msgOID, sendRef, sendMember,
					        false);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return investor;
	}

	public static void doUpdateInvestorByMernis(String registryNo, InvestorUpdate investorUpdate) throws KSPException {

		Session session = null;
		boolean isFirstNameChanged = false;
		boolean isLastNameChanged = false;

		try {
			session = HibernateUtil.getSession();
			SP spNotif = new SP();

			Mernis mernis = MernisUtil.getMernis(investorUpdate.getMernis());
			Investor investor = AccountUtil.getInvestorByRegNo(registryNo, null);
			String msgOID = investorUpdate.getMsgIdOid();

			SP msgSp = new SP();
			msgSp.put("MESSAGE_OID", msgOID);
			msgSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSp = ServiceExecuter.execute(msgSp);

			String msgID = msgSp.getAsString("MESSAGE_ID");
			String sendRef = msgSp.getAsString("SENDER_REFERENCE");
			String sendMemberOid = msgSp.getAsString("SENDER_MEMBER_OID");

			SP mbrSp = new SP();
			mbrSp.put("OID", sendMemberOid);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.execute(mbrSp);

			String sendMember = mbrSp.getAsString(PARAM_KEY_MBR_ID);

			String entMbrUserOid = investorUpdate.getEntMbrUserOid();
			String appMbrUserOid = investorUpdate.getAppMbrUserOid();

			if ((mernis != null) && (investor != null)) {
				InvLogOperation logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH40);
				if (AccountUtil.isValueChanged(investor.getBirthDate(), mernis.getBirthDate())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_DATE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthDate(),
					        mernis.getBirthDate(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_DATE, investor.getBirthDate(),
					        mernis.getBirthDate());
					investor.setBirthDate(mernis.getBirthDate());
				}

				if (AccountUtil.isValueChanged(investor.getBirthPlace(), mernis.getBirthPlace())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_PLACE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthPlace(),
					        mernis.getBirthPlace(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_PLACE, investor.getBirthPlace(),
					        mernis.getBirthPlace());
					investor.setBirthPlace(mernis.getBirthPlace());
				}

				if (AccountUtil.isValueChanged(investor.getBloodType(), mernis.getBloodType())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BLOOD_TYPE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBloodType(),
					        mernis.getBloodType(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BLOOD_TYPE, investor.getBloodType(),
					        mernis.getBloodType());
					investor.setBloodType(mernis.getBloodType());
				}

				if (AccountUtil.isValueChanged(investor.getFamilyRowNo(), mernis.getFamilyRowNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FAMILY_ROW_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFamilyRowNo(),
					        mernis.getFamilyRowNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FAMILY_ROW_NO, investor.getFamilyRowNo(),
					        mernis.getFamilyRowNo());
					investor.setFamilyRowNo(mernis.getFamilyRowNo());
				}

				if (AccountUtil.isValueChanged(investor.getFatherName(), mernis.getFatherName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFatherName(),
					        mernis.getFatherName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FATHER_NAME, investor.getFatherName(),
					        mernis.getFatherName());
					investor.setFatherName(mernis.getFatherName());
				}

				if (AccountUtil.isValueChanged(investor.getFirstName(), mernis.getFirstName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FIRST_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFirstName(),
					        mernis.getFirstName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FIRST_NAME, investor.getFirstName(),
					        mernis.getFirstName());
					investor.setFirstName(mernis.getFirstName());
					isFirstNameChanged = true;
				}

				if (AccountUtil.isValueChanged(investor.getGender(), mernis.getGender())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GENDER);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGender(),
					        mernis.getGender(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_GENDER, investor.getGender(), mernis.getGender());
					investor.setGender(mernis.getGender());
				}

				if (AccountUtil.isValueChanged(investor.getIdSerial(), mernis.getIdSerial())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIdSerial(),
					        mernis.getIdSerial(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ID_SERIAL, investor.getIdSerial(), mernis.getIdSerial());
					investor.setIdSerial(mernis.getIdSerial());
				}

				if (AccountUtil.isValueChanged(investor.getIdSerialNo(), mernis.getIdSerialNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIdSerialNo(),
					        mernis.getIdSerialNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ID_SERIAL_NO, investor.getIdSerialNo(),
					        mernis.getIdSerialNo());
					investor.setIdSerialNo(mernis.getIdSerialNo());
				}

				if (AccountUtil.isValueChanged(investor.getIssuedAt(), mernis.getIssuedAt())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ISSUED_AT);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIssuedAt(),
					        mernis.getIssuedAt(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ISSUED_AT, investor.getIssuedAt(), mernis.getIssuedAt());
					investor.setIssuedAt(mernis.getIssuedAt());
				}

				if (AccountUtil.isValueChanged(investor.getLastName(), mernis.getLastName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_LAST_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLastName(),
					        mernis.getLastName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_LAST_NAME, investor.getLastName(), mernis.getLastName());
					investor.setLastName(mernis.getLastName());
					isLastNameChanged = true;
				}

				if (AccountUtil.isValueChanged(investor.getMaritalStat(), mernis.getMaritalStat())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MARITAL_STATUS);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMaritalStat(),
					        mernis.getMaritalStat(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MARITAL_STATUS, investor.getMaritalStat(),
					        mernis.getMaritalStat());
					investor.setMaritalStat(mernis.getMaritalStat());
				}

				if (AccountUtil.isValueChanged(investor.getMotherName(), mernis.getMotherName())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMotherName(),
					        mernis.getMotherName(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MOTHER_NAME, investor.getMotherName(),
					        mernis.getMotherName());
					investor.setMotherName(mernis.getMotherName());
				}

				if (mernis.getNufKayitIl() != investor.getNufKayitIl()) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_IL);
					City oldCity = AccountUtil.getCityByCode(investor.getNufKayitIl() + "");
					City newCity = AccountUtil.getCityByCode(mernis.getNufKayitIl() + "");
					String oldValue = null != oldCity ? oldCity.getCityDesc() : null;
					String newValue = null != newCity ? newCity.getCityDesc() : null;
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue, logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_IL, oldValue, newValue);
					investor.setNufKayitIl(mernis.getNufKayitIl());
				}

				if (AccountUtil.isValueChanged(investor.getNufKayitIlce(), mernis.getNufKayitIlce())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_ILCE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getNufKayitIlce(),
					        mernis.getNufKayitIlce(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_ILCE, investor.getNufKayitIlce(),
					        mernis.getNufKayitIlce());
					investor.setNufKayitIlce(mernis.getNufKayitIlce());
				}

				if (AccountUtil.isValueChanged(investor.getNufKayitMahKoy(), mernis.getNufKayitMahKoy())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getNufKayitMahKoy(),
					        mernis.getNufKayitMahKoy(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY, investor.getNufKayitMahKoy(),
					        mernis.getNufKayitMahKoy());
					investor.setNufKayitMahKoy(mernis.getNufKayitMahKoy());
				}

				if (AccountUtil.isValueChanged(investor.getReasonOfIssue(), mernis.getReasonOfIssue())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_REASON_OF_ISSUE);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getReasonOfIssue(),
					        mernis.getReasonOfIssue(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_REASON_OF_ISSUE, investor.getReasonOfIssue(),
					        mernis.getReasonOfIssue());
					investor.setReasonOfIssue(mernis.getReasonOfIssue());
				}

				if (AccountUtil.isValueChanged(investor.getReligion(), mernis.getReligion())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_RELIGION);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getReligion(),
					        mernis.getReligion(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_RELIGION, investor.getReligion(), mernis.getReligion());
					investor.setReligion(mernis.getReligion());
				}

				if (AccountUtil.isValueChanged(investor.getRowNo(), mernis.getRowNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ROW_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getRowNo(),
					        mernis.getRowNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ROW_NO, investor.getRowNo(), mernis.getRowNo());
					investor.setRowNo(mernis.getRowNo());
				}

				if (AccountUtil.isValueChanged(investor.getVerilisTarihi(), mernis.getVerilisTarihi())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VERILIS_TARIHI);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getVerilisTarihi(),
					        mernis.getVerilisTarihi(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_VERILIS_TARIHI, investor.getVerilisTarihi(),
					        mernis.getVerilisTarihi());
					investor.setVerilisTarihi(mernis.getVerilisTarihi());
				}

				if (AccountUtil.isValueChanged(investor.getVolumeNo(), mernis.getVolumeNo())) {
					InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VOLUME_NO);
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getVolumeNo(),
					        mernis.getVolumeNo(), logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_VOLUME_NO, investor.getVolumeNo(), mernis.getVolumeNo());
					investor.setVolumeNo(mernis.getVolumeNo());
				}

				if (isFirstNameChanged || isLastNameChanged) {
					AccountUtil.updateTitleForAllAccounts(investor, investor.getFirstName(), investor.getLastName(), investor.getTitle());
				}

				investorUpdate.setStatusCode(DEGISIKLIK_TAMAM);// OK

				session.update(investor);
				session.saveOrUpdate(investorUpdate);
				session.flush();

				if (spNotif.getSize("UPDATE_LIST") > 0)
					AccountUtil.sendNotifInvestorUpdatedFields(spNotif, investor, AccountConstants.PROCESS_TH40, msgID, msgOID, sendRef, sendMember,
					        false);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Üye kodu aracılığıyla üyeyi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	public static void updateChMbrCodeTVS(String objid, String oldPortfolioCode, String newPortfolioCode, String accClassCode, String senderMember, String msgIdOid, String mbrUserOid, String mbrId)
	        throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String accClassObjId = AccountUtil.getAccClassByCode(accClassCode).getObjid();
			String accClassCustObjid = accClassCode.equals(YTRMC_FONU_SKLM_HSB) ? AccountUtil.getAccClassByCode(YTRMC_FONU_ISLEMCI_SKLM_HSB).getObjid()
			                                                                    : accClassCode.equals(YTRM_ORTK_SKLM_HSB) ? AccountUtil.getAccClassByCode(YTRMC_ORTK_ISLEMCI_SKLM_HSB).getObjid() : "";

			String sqlHint = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_ACC_CLASS_HINT", "").getKeyValue();

			StringBuilder queryString = new StringBuilder();
			queryString.append("  select " + sqlHint + " aim.objid           ");
			queryString.append("    from accs_in_mbrs aim, accounts acc      ");
			queryString.append("   where aim.csd_acc_id_oid = acc.objid      ");
			queryString.append("     and aim.record_status  = 'A'            ");
			queryString.append("     and acc.record_status  = 'A'            ");
			queryString.append("     and aim.ch_mbr_code    = :chMbrCode     ");
			queryString.append("     and acc.acc_class_oid in (:val1, :val2) ");
			
			if(!mbrId.equals(TAKASBANK_CODE))
				queryString.append(" and aim.mbr_id_oid = :mbrIdOid ");
				

			Query<String> accsInMembersObjidsQuery = session.createNativeQuery(queryString.toString());
			accsInMembersObjidsQuery.setParameter("chMbrCode", oldPortfolioCode);
			accsInMembersObjidsQuery.setParameter("val1", accClassObjId);
			accsInMembersObjidsQuery.setParameter("val2", accClassCustObjid);
			
			if(!mbrId.equals(TAKASBANK_CODE))
				accsInMembersObjidsQuery.setParameter("mbrIdOid", AccountUtil.getMember(mbrId).getObjid());

			List<String> accsInMembersObjids = accsInMembersObjidsQuery.list();

			for (String oid : accsInMembersObjids) {

				AccsInMbr aim = session.get(AccsInMbr.class, oid);
				aim.setChMbrCode(newPortfolioCode);

				EntityUtil.saveOrUpdateEntity(aim);

				AccountUpdate au = new AccountUpdate();
				au.setMbrUserOid(mbrUserOid);
				au.setMsgIdOid(msgIdOid);
				au.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(senderMember));
				au.setOperation(AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH128));
				au.setAccInMbr(aim);
				au.setOldChMbrCode(oldPortfolioCode);
				au.setNewChMbrCode(newPortfolioCode);

				EntityUtil.saveOrUpdateEntity(au);

				if (aim.getAccount().getAccountClass().getAccClass().equals(YTRMC_FONU_ISLEMCI_SKLM_HSB) || aim.getAccount().getAccountClass().getAccClass().equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB)) {
					SP spBag = new SP();
					spBag.put("SENDER",           senderMember);
					spBag.put("MESSAGE_OID",      msgIdOid);
					spBag.put("SEND_OR_RECEIVE",  SENDER);
					spBag.put("MEMBER_ID",        aim.getMemberByMbrIdOid() != null ? aim.getMemberByMbrIdOid().getMbrId() : aim.getMemberByCustdMbrIdOid().getMbrId());
					spBag.put("ACC_NO",           aim.getMbrAccNo());
					spBag.put("MSG_TYPE",         KSPConstants.HESAP);
					spBag.put("SEND_OR_RECEIVE",  SENDER);
					spBag.put("ERROR_CODE",       _0000_errorCode);
					spBag.put("TYPE",             KSPConstants.HESAP);
					spBag.put("PURPOSE",          AccountConstants.PURPOSE_UPDATE_CH_MBR_CODE);
					spBag.put("ORDER_INDEX",      "1");
					spBag.put("OLD_CHR_MBR_CODE", oldPortfolioCode);
					spBag.put("NEW_CHR_MBR_CODE", newPortfolioCode);
					spBag.put("ACC_CLASS_CODE",   aim.getAccount().getAccountClass().getAccClassDesc());
					spBag.put("TITLE",            aim.getMemberByMbrIdOid() != null ? aim.getMemberByMbrIdOid().getTitle() : aim.getMemberByCustdMbrIdOid().getTitle());
					spBag.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);

					try {
						ServiceExecuter.execute(spBag);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
				}
			}
		
			for (CHMbrCodeUpdate mcu : getChMbrCodeUpdates(objid, AccountConstants.OP_STAT_GR)) {
				mcu.setOpStat(AccountConstants.OP_STAT_ON);
				mcu.setApprovalDate(new MKKDateTime().getDateTime());
				mcu.setApproveMsgIdOid(msgIdOid);

				EntityUtil.saveOrUpdateEntity(mcu);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<CHMbrCodeUpdate> getChMbrCodeUpdates(String objid, String opStat) throws DaoException{
		Session session = HibernateUtil.getSession();
		
		StringBuilder sqlStr = new StringBuilder();
		sqlStr.append(" select mcu ");
		sqlStr.append("   from CHMbrCodeUpdate mcu, Member mem, AccsInMbr aim, AccountClass ac ");
		sqlStr.append("  where mcu.mbrIdOid    = mem.objid                                     ");
		sqlStr.append("    and mcu.csdAccIdOid = aim.account.objid                             ");
		sqlStr.append("    and mcu.accClassOid = ac.objid                                      ");
		sqlStr.append("    and mcu.objid 		= :objid                                       ");
		sqlStr.append("    and mcu.opStat		= :opStat                                      ");
		
		Query<CHMbrCodeUpdate> query = session.createQuery(sqlStr.toString());
		query.setParameter(QUERY_PARAM_OBJID,  objid);
		query.setParameter(QUERY_PARAM_OP_STAT, opStat);

		return query.list();
	}

	/**
	 * Hesaba bağlı yatırımcı bilgilerini bulur.
	 * 
	 * @param mbrId üye kodu
	 * @param accNo hesap numarası
	 * @return liste halinde yatırımcı sicil bilgileri
	 * @throws KSPException
	 */
	public static List getAccIdentityCancelList(String apFlag, String opStat) throws KSPException {

		Session session = null;
		ArrayList outList = new ArrayList();
		try {
			session = HibernateUtil.getSession();

			String sqlStr = "select ai.investor,ai.partnerPct,ai.matchDate, aim.memberByMbrIdOid.mbrId, aim.mbrAccNo ,ace.objid " +
			        "from AccountIdentity as ai, AccIdentityCancelEntry as ace, AccsInMbr as aim  " +
			        "where ai.account.objid=aim.account.objid " +
			        "and ace.csdAccIdOid = aim.account.objid " +
			        "and ace.opStat =:opStat " +
			        "and ace.apFlag =:apFlag " +
			        "order by aim.memberByMbrIdOid.mbrId, aim.mbrAccNo ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("opStat", opStat);
			query.setParameter("apFlag", apFlag);

			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				outList.add((Object[]) list.get(i));
			}

			return outList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outList;
	}

	/**
	 * Hesap hareket durumunu Hesap eşleşmemiş(account_identitiesde kaydı yok) kontrolu yaparak gunceller.
	 * 
	 * @param account Hesap nesnei
	 * @return Güncellenmis hesap modeli
	 * @throws KSPException
	 */
	public static String updateAccDormantStatWithAccIdentities(Account account) throws Exception {
		long openDate;

		try {
			long accDormantDay = Long.parseLong(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_DORMANT_DAY_COUNT").getKeyValue());
			openDate = MKKDateTimeUtil.parseMKKDateFormattedString(account.getOpeningDate()).getTime();
			long passedDays = new MKKDateTime().getDateTime().getTime() - AccountConstants.DATE_CONVERTER_PARAMETER * accDormantDay;
			if (account.getAccountIdentities().isEmpty() && openDate <= passedDays) {
				return HESAP_HAREKETSIZ_HESAP;
			}
			else if (account.getAccountIdentities().isEmpty() && openDate > passedDays) {
				return HESAP_HAREKETLI_KIMLIKLI_ESLESMEMIS_HESAP;
			}
			else if (!account.getAccountIdentities().isEmpty()) {
				return HESAP_HAREKETLI_SICILLI_HESAP;
			}
		}
		catch (Exception pex) {
			ExceptionHandler.throwException(pex);
		}

		return null;
	}

	/**
	 * Hesap hareket durumunu gunceller.
	 * 
	 * @param account Hesap nesnei
	 * @return Güncellenmis hesap modeli
	 * @throws KSPException
	 */
	public static String updateAccDormantStatWOAccountIdentities(Account account) {

		try {
			long openDate = MKKDateTimeUtil.parseMKKDateFormattedString(account.getOpeningDate()).getTime();
			/*
			 * hesap açım tarihi(accounts.opening_date) <= güncel tarih-genel parametrede tanımlı gün sayısı
			 */
			long accDormantDay = Long.parseLong(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_DORMANT_DAY_COUNT").getKeyValue());
			long passedDays = new MKKDateTime().getDateTime().getTime() - AccountConstants.DATE_CONVERTER_PARAMETER * accDormantDay;

			if (openDate <= passedDays) {
				return HESAP_HAREKETSIZ_HESAP;
			}
			else
				return HESAP_HAREKETLI_KIMLIKLI_ESLESMEMIS_HESAP;

		}
		catch (ParseException pex) {
			MkkLogger.log(MkkLevel.WARN, pex);
		}

		return null;
	}

	public static boolean convToTrueFalse(String trueOrFalse) {
		if (trueOrFalse == null)
			return false;
		if (trueOrFalse.equals("Y"))
			return true;
		else
			return false;
	}

	public static void changeTaxInformationOnSecGrossDivident(Investor inv, SP spIn) throws KSPException {

		Session session = null;
		SP notifSp = new SP();
		String mbrId = "";
		String mbrIdNext = "";
		String accno = "";

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select gd, aim from AccountIdentity ai, GrossDividend gd, AccsInMbr aim " +
			        " where ai.investor.objid = :registryNoOid and ai.account.objid = gd.accIdOid and aim.account.objid = ai.account.objid and aim.account.objid = gd.accIdOid"
			        +
			        " and gd.opStat in ('GR','ON') ");
			query.setParameter("registryNoOid", inv.getObjid());

			List list = query.list();
			int sizeList = list.size();

			for (int i = 0; i < sizeList; i++) {
				Object[] row = (Object[]) list.get(i);
				Object[] rowNext = (Object[]) list.get((i + 1 < sizeList) ? (i + 1) : i);

				GrossDividend grossDv = (GrossDividend) row[0];
				AccsInMbr aim = (AccsInMbr) row[1];
				AccsInMbr aimNext = (AccsInMbr) rowNext[1];

				grossDv.setTaxNo(inv.getTaxNo());
				grossDv.setTaxDept(inv.getTaxDept());
				grossDv.setTitle(inv.getTitle());
				session.update(grossDv);
				session.flush();

				mbrId = aim.getMemberByMbrIdOid().getMbrId();
				mbrIdNext = aimNext.getMemberByMbrIdOid().getMbrId();

				accno = accno + aim.getMbrAccNo() + ",";

				if (!mbrId.equals(mbrIdNext) || (i + 1 == sizeList)) {
					notifSp.put("PURPOSE", AccountConstants.PURPOSE_DIVIDEND_REGISRTY_UPDATE);
					notifSp.put("MEMBER", mbrId);
					notifSp.put("ACCOUNT", accno.substring(0, (accno.length() - 1)));
					notifSp.put("UPDATE_DATE", new MKKDateTime(true).toDateString());
					AccountUtil.makeNotification(_0000_errorCode, "1", spIn.getAsString("MESSAGE_OID"),
					        AccountConstants.PURPOSE_DIVIDEND_REGISRTY_UPDATE, spIn.getAsString("SENDER_REFERENCE"),
					        spIn.getAsString("SENDER_MEMBER"), notifSp, false);
					accno = "";
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * Service: COMMON_GET_REASON_CODE
	 * 
	 * input : REASON_OID, REASON_CODE
	 * 
	 * output: REASON_OID, REASON_CODE, REASON_DESC, MSG_TYPE_OID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_GET_REASON_CODE)
	public SP getReasonCode(SP spin) throws KSPException {
		SP spout = new SP();
		ReasonCode rCode = null;
		try {
			String reasonOid = spin.existsKey("REASON_OID") ? spin.get("REASON_OID").toString() : "";
			String reasonCode = spin.existsKey("REASON_CODE") ? spin.get("REASON_CODE").toString() : "";

			if (!reasonOid.equals(""))
				rCode = (ReasonCode) HibernateUtil.getSession().get(ReasonCode.class, reasonOid);
			else if (!reasonCode.equals("")) {
				rCode = getReasonCode(reasonCode);
			}
			if (rCode != null) {
				spout.put("REASON_OID", rCode.getObjid());
				spout.put("REASON_CODE", rCode.getReasonCode());
				spout.put("REASON_DESC", rCode.getReasonDesc());
				spout.put("MSG_TYPE_OID", rCode.getMsgTypeOid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * Verilen hesap açma neden koduna karşılık gelien hibernate eşlemesini döner.
	 * 
	 * @param accOpenRsnCode
	 * @return
	 * @throws Exception
	 */
	public static ReasonCode getReasonCode(String accOpenRsnCode) throws Exception {
		Iterator<ReasonCode> iterator = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<ReasonCode> query = session.createQuery("select rc from ReasonCode rc where rc.reasonCode=:accOpenRsnCode");
			query.setParameter("accOpenRsnCode", accOpenRsnCode);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				return iterator.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return null;
	}

	public static JointReasonCode getJointReasonCode(String reasonCode) throws Exception {
		Iterator<JointReasonCode> iterator = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<JointReasonCode> query = session.createQuery("select rc from JointReasonCode rc where rc.reasonCode=:reasonCode");
			query.setParameter("reasonCode", reasonCode);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				return iterator.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return null;
	}

	public static boolean processEachMaliye(TempInvestor tempInvestor, String messageOid, String senderMember) throws KSPException {

		boolean allInvsMatched = false;
		Session session = null;
		TaxIdentityInfo taxIdentity = null;
		try {
			session = HibernateUtil.getSession();
			String firstName = "";
			String lastName = "";
			String title = "";
			boolean matching = false;
			boolean hasFinanceRecord = false;
			String taxNo = tempInvestor.getTaxNo();
			String sectorCode = "";
			String subSectorCode = "";
			String sectorErrorReason = "";

			if (StringUtils.isNotBlank(taxNo)) {
				taxIdentity = MaliyeUtil.maliyeQueryDP(taxNo);

				if (StringUtils.isEmpty(taxIdentity.getErrDesc())) {
					hasFinanceRecord = true;
					firstName = taxIdentity.getFirstName();
					lastName = taxIdentity.getLastName();
					title = taxIdentity.getTitle();
					if (taxIdentity.getJobList() != null && taxIdentity.getJobList().size() > 0) {
						sectorCode = taxIdentity.getJobList().get(0).getSektorCode();
						subSectorCode = taxIdentity.getJobList().get(0).getAltSektorCode();
					}
				}
			}

			if (hasFinanceRecord) {
				String domReal = tempInvestor.getForeignFlg(); // Uyruk :
				                                               // Yerli/yabancı
				String real = tempInvestor.getGercekTuzel();// Kimlik tipi :
				                                            // Gerçek,Tüzel,Fon,YatOrtk,Diğer
				// maliye kayıtları

				if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
					if (firstName.equals(tempInvestor.getFirstName()) &&
					        lastName.equals(tempInvestor.getLastName())) {
						matching = true;
					}
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
					if (title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
					if (title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
					if (firstName.equals(tempInvestor.getFirstName()) &&
					        lastName.equals(tempInvestor.getLastName())) {
						matching = true;
					}
				}
				else if (((domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) || (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)))
				        && (title.equals(tempInvestor.getTitle()))) {
					matching = true;
				}
				else {
					if (title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
				}

				if ((real.equals(KIMLIK_TUZEL) || real.equals(KIMLIK_YATORTK)) && !((domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL))))
					setSectorInfo(tempInvestor, taxNo, sectorCode, subSectorCode);
			}
			else {// kayda ait data bulunamıyor ise
				TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
				long duration = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(true), new MKKDateTime(tempAccsInMbr.getMsgDate()));
				int dayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_DORMANT_MATCH_DAY_COUNT").getKeyValue());

				if (duration >= dayCount) {
					tempInvestor.setMaliyeStat(MALIYE_RED);
					tempInvestor.setMernisStatReason("Vergi No Maliyede Bulunamadı");
					session.update(tempInvestor);
					AccountUtil.makeStateChangeNotification(tempInvestor);
					tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
					session.update(tempAccsInMbr);
				}
				else {
					tempInvestor.setMernisStatReason(taxIdentity.getErrDesc());
					tempInvestor.setMaliyeStat(MALIYE_SORULACAK);
					session.update(tempInvestor);
				}

				session.flush();
				return false;
			}

			if (matching) {// elimizdeki bilgiler maliye ile uyuşuyor
				MaliyeUtil.insertMaliye(taxIdentity);

				// taxNo bilgisi ile mersis sorgusu yapılır
				SP mersisSP = new SP();
				mersisSP.put("TAX_NO", taxIdentity.getTaxNo());
				mersisSP.put("MESSAGE_OID", messageOid);
				mersisSP.put("SENDER_MEMBER", senderMember);

				try {
					mersisSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER_MERSIS_INFO);				
					mersisSP = ServiceExecuter.execute(mersisSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "processEachMaliye >> " + e.getMessage());
				}

				tempInvestor.setMersis(mersisSP.existsKey("MERSIS_NO") ? mersisSP.getAsString("MERSIS_NO") : "");
				tempInvestor.setMersisTitle(mersisSP.existsKey("UNVANI") ? mersisSP.getAsString("UNVANI") : "");
				tempInvestor.setMaliyeStat(MALIYE_KABUL);
				session.update(tempInvestor);
				session.flush();// burada flush etmek zorundayız
				TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
				if (tempInvestor.getMaliyeStat().equals(MALIYE_KABUL) && tempInvestor.getInvStat().equals(MERNIS_KABUL)) {
					Investor createdInvestorInfo = null;
					try {
						createdInvestorInfo = createInvestor(tempInvestor);
						allInvsMatched = true;
					}
					catch (KSPException e) {
						tempInvestor.setInvStat(MERNIS_RED);
						tempInvestor.setMaliyeStat(MALIYE_RED);
						// Bilgi amacli Mernis Stat Reason a bilgi yazilir
						tempInvestor.setMernisStatReason(MernisUtil.getExceptionAsString(e));
						session.update(tempInvestor);
						AccountUtil.makeStateChangeNotification(tempInvestor);
						tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
						session.update(tempAccsInMbr);
						session.flush();
					}

					Iterator iterInvControl = AccountUtil.getTempInvestors(tempAccsInMbr).iterator();
					while (iterInvControl.hasNext()) {
						TempInvestor tempInvCtrl = (TempInvestor) iterInvControl.next();
						if (!tempInvCtrl.getInvStat().equals(MERNIS_KABUL) || !tempInvCtrl.getMaliyeStat().equals(MALIYE_KABUL)) {
							allInvsMatched = false;
						}
					}
					if (allInvsMatched) {
						SP paramSP = new SP();
						if (createdInvestorInfo != null) {
							paramSP.put("CREATED_INVESTOR_OID", createdInvestorInfo.getObjid());
						}

						createAccIdentities(tempInvestor, paramSP);
						tempInvestor.setRecordStatus(STATUS_DELETED);
						tempInvestor.getAccMbr().setRecordStatus(STATUS_DELETED);
						session.update(tempInvestor);
						session.flush();
					}
				}
			}
			else {// maliye ile uyuşmuyor
				tempInvestor.setMaliyeStat(MALIYE_RED);
				tempInvestor.setMernisStatReason(StringUtils.isNotEmpty(sectorErrorReason) ? sectorErrorReason : "İletilen vergi no bilgisi maliye kayıtları ile uyumsuzdur.");
				AccountUtil.makeStateChangeNotification(tempInvestor);
				session.update(tempInvestor);
				TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
				tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
				session.update(tempAccsInMbr);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return allInvsMatched;
	}

	/*
	 * Verilen hesap açma neden koduna karşılık gelien hibernate eşlemesini döner.
	 * 
	 * @param accOpenRsnCode
	 * 
	 * @return
	 * 
	 * @throws Exception
	 */
	public static NCMCode getNCMCode(String ncmCode) throws Exception {
		Iterator<NCMCode> iterator = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<NCMCode> query = session.createQuery("select nc from NCMCode nc where nc.ncmCode = :ncmCode ");
			query.setParameter("ncmCode", ncmCode);
			iterator = query.iterate();
			if (iterator.hasNext()) {
				return (NCMCode) iterator.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return null;
	}

	/**
	 * Ilgili yatirimci ve hesap icin kayit olup olmadigini doner
	 * 
	 * @param investor : yatirimci
	 * @param account : hesap
	 * @return boolean
	 * @throws KSPException
	 */
	public static boolean isInvestorAccountExists(Investor investor, Account account) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select accountIdentity from AccountIdentity accountIdentity where accountIdentity.account = :account and accountIdentity.investor = :investor");
			query.setParameter("account", account);
			query.setParameter("investor", investor);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static boolean checkIsAccountExists(String accNo, String mbrId) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select aim from AccsInMbr aim where aim.mbrAccNo =:accNo and "
			        + "aim.memberByMbrIdOid.mbrId =:mbrId and aim.closingDate is null and aim.closingTime is null");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrId", mbrId);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * Ilgili yatirimciya ait durumu = H olan hesap olup olmadigini doner. (TH104 ve HC32 kullaniyor.)
	 * 
	 * @param investor : yatirimci
	 * @param account : hesap
	 * @return boolean
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_IS_INVESTOR_HAS_DORMANT_ACCOUNT)
	public static SP isInvestorHasDormantAccount(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			boolean isCheckConformotiy = spIn.existsAndNotBlank("CHECK_CONFORMITY") && spIn.get("CHECK_CONFORMITY").toBoolean();

			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("SELECT SUM(COUNT) FROM ( ");

			/**
			 * TH104 dışındaki süreçlerden gelindiğinde;
			 * 
			 * Önce DIST_ONLINE_CONFORMITIES tablosunda mutabık kalınmayan kayıt var mı kontrol edilir.
			 * 
			 * Sonra da DORMANT_ACCOUNTS tablosunda İhtiyati Tedbir (OP_TYPE = H) var mı kontrol edilir.
			 */
			if (isCheckConformotiy) {
				queryBuilder.append("SELECT COUNT(*) AS COUNT");
				queryBuilder.append("  FROM DORMANT_ACCOUNTS DA");
				queryBuilder.append(" WHERE DA.RECORD_STATUS = 'A'");
				queryBuilder.append("   AND DA.CANCEL_MSG_ID_OID IS NULL");
				queryBuilder.append("   AND DA.REGISTRY_NO_OID = :investorOid");

				if (spIn.existsAndNotBlank("SENDER") && spIn.existsAndNotBlank("FILE_NO"))
					queryBuilder.append("   AND (DA.SENDER, DA.FILE_NO) NOT IN (SELECT :sender, :fileNo FROM DUAL)");

				queryBuilder.append(" AND EXISTS (SELECT 1 FROM DIST_ONLINE_CONFORMITIES DOC ");
				queryBuilder.append(" 			   WHERE DOC.CSD_ACC_ID_OID = DA.CSD_ACC_ID_OID ");
				queryBuilder.append("			     AND DOC.OP_STAT <> 'HC' ");
				queryBuilder.append("			     AND DOC.REC_STAT = 'A' ");
				queryBuilder.append("			     AND DOC.RECORD_STATUS = 'A'");
				queryBuilder.append("			     AND (DOC.EXECUTIVE_OFFICE, DOC.FILE_NO) NOT IN (SELECT :sender, :fileNo FROM DUAL)");
				if (spIn.existsAndNotBlank("DIST_TYPE"))
					queryBuilder.append("			 AND DOC.DIST_TYPE <> :distType");

				queryBuilder.append("			 )");

				queryBuilder.append(" UNION ALL ");
			}

			queryBuilder.append("SELECT COUNT(*) AS COUNT");
			queryBuilder.append("  FROM DORMANT_ACCOUNTS DA");
			queryBuilder.append(" WHERE DA.RECORD_STATUS = 'A'");
			queryBuilder.append("   AND DA.CANCEL_MSG_ID_OID IS NULL");
			queryBuilder.append("   AND DA.REGISTRY_NO_OID = :investorOid");

			if (isCheckConformotiy)
				queryBuilder.append(" AND DA.OP_TYPE = 'H'");

			if (spIn.existsAndNotBlank("SENDER") && spIn.existsAndNotBlank("FILE_NO"))
				queryBuilder.append(" AND (DA.SENDER, DA.FILE_NO) NOT IN (SELECT :sender, :fileNo FROM DUAL)");

			queryBuilder.append(" )");

			NativeQuery<?> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter("investorOid", spIn.getAsString("INVESTOR_OID"));
			if (spIn.existsAndNotBlank("SENDER") && spIn.existsAndNotBlank("FILE_NO")) {
				query.setParameter("sender", spIn.getAsString("SENDER"));
				query.setParameter("fileNo", spIn.getAsString("FILE_NO"));
			}

			if (spIn.existsAndNotBlank("DIST_TYPE"))
				query.setParameter("distType", spIn.getAsString("DIST_TYPE"));

			spOut.put(PARAM_KEY_RESULT, (((java.math.BigDecimal) query.uniqueResult()).compareTo(BigDecimal.ZERO) > 0));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * DORMANT_ACCOUNTS tablosunda İhtiyati Tedbir (OP_TYPE = H) var mı kontrol edilir
	 * 
	 * @param investor : yatirimci
	 * @param account : hesap
	 * @return boolean
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_IS_INVESTOR_HAS_INJUNCTION)
	public static SP isInvestorHasInjunction(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String invOid   = spIn.getAsString(PARAM_KEY_INV_OID);
			String sender   = spIn.getAsString(PARAM_KEY_SENDER);
			String fileNo   = spIn.getAsString(PARAM_KEY_FILE_NO);
			
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT COUNT(*) AS COUNT					");
			queryBuilder.append("  FROM DORMANT_ACCOUNTS DA					");
			queryBuilder.append(" WHERE DA.RECORD_STATUS = 'A'				");
			queryBuilder.append("   AND DA.CANCEL_MSG_ID_OID IS NULL		");
			queryBuilder.append("   AND DA.REGISTRY_NO_OID = :investorOid	");
			queryBuilder.append("   AND DA.OP_TYPE = 'H'					");
			queryBuilder.append("   AND (DA.SENDER, DA.FILE_NO) NOT IN (SELECT :sender, :fileNo FROM DUAL)");

			NativeQuery<?> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_INVESTOR_OID , invOid);
			query.setParameter(QUERY_PARAM_SENDER		, sender);
			query.setParameter(QUERY_PARAM_FILE_NO		, fileNo);

			spOut.put(PARAM_KEY_RESULT, (((java.math.BigDecimal) query.uniqueResult()).compareTo(BigDecimal.ZERO) > 0));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static final boolean isRegisterBanned(String regNoOid) throws KSPException {
		List list = null;

		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eb from ExchangeBan eb " +
			        "where eb.regNoOid= :regNoOid and eb.opStat= :opStat and eb.banType.banTypeCode in( :banType1, :banType2, :banType3, :banType4 )");
			query.setParameter("regNoOid", regNoOid);
			query.setParameter("opStat", KSPConstants.OP_STAT_ONAY);
			query.setParameter("banType1", AccountConstants.BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI);
			query.setParameter("banType2", AccountConstants.BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI);
			query.setParameter("banType3", AccountConstants.BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI);
			query.setParameter("banType4", AccountConstants.BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI);

			list = query.list();

			if (list.size() > 0) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static String checkUniqueLei(String lei, String taxNo, String title, String regNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			if (StringUtils.isEmpty(regNo) && StringUtils.isEmpty(title) && StringUtils.isEmpty(taxNo)) {
				Query<?> query = session.createQuery("select inv from Investor inv where inv.lei =:lei ");
				query.setParameter("lei", lei);
				List lst = query.list();
				if (lst.size() > 0) {
					throw new KSPException(TH23_errorCode);
				}
			}
			else if (StringUtils.isEmpty(regNo) && StringUtils.isNotEmpty(title)) {
				Query<?> query = session.createQuery("select inv from Investor inv where  inv.title = :title  ");
				query.setParameter("title", title);
				List lst = query.list();
				if (lst.size() > 0) {
					Investor inv = (Investor) lst.get(0);
					if (!StringUtils.equals(lei, inv.getLei()) && inv.getLei() != null) {
						return inv.getLei();
					}
					else {
						Query qry = session.createQuery("select inv from Investor inv where inv.lei =:lei and inv.title <> :title");
						qry.setParameter("lei", lei);
						qry.setParameter("title", title);
						if (qry.iterate().hasNext())
							throw new KSPException(ErrorConstants.TH23_errorCode);
					}
				}
				else {
					Query qry = session.createQuery("select inv from Investor inv where inv.lei =:lei ");
					qry.setParameter("lei", lei);

					if (qry.iterate().hasNext())
						throw new KSPException(TH23_errorCode);
				}
			}
			else {

				Query<?> query = session.createQuery("select inv from Investor inv where inv.lei =:lei ");
				query.setParameter("lei", lei);
				List lst = query.list();
				if (lst.size() >= 1) {
					Investor inv = (Investor) lst.get(0);
					if (!StringUtils.equals(regNo, Integer.toString(inv.getRegistryNo())))
						throw new KSPException(TH23_errorCode);
				}

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return lei;
	}

	public static void validateLei(String lei) throws KSPException {
		SP leiSP = new SP();
		leiSP.setServiceName(MksServiceEnum.COMMONS_VALIDATE_LEI);
		leiSP.put("LEI", lei);
		ServiceExecuter.execute(leiSP);
	}

	public static void setSectorInfo(Object invObj, String taxNo, String sectorCode, String subSectorCode) throws KSPException {
		try {
			if (StringUtils.isNotBlank(sectorCode)) {
				Sector sector = AccountUtil.getSector(sectorCode);
				if (sector == null)
					throw new KSPException(TM211_errorCode, "Sektör kodu tanımlı olmalıdır.");

				if (invObj instanceof TempInvestor)
					((TempInvestor) invObj).setSector(sector);
				else if (invObj instanceof TempInvWithoutAccount)
					((TempInvWithoutAccount) invObj).setSector(sector);
			}

			if (StringUtils.isNotBlank(subSectorCode)) {
				SubSector subSector = AccountUtil.getSubSector(sectorCode, subSectorCode);
				if (subSector == null)
					throw new KSPException(TM215_errorCode, "Alt sektör kodu tanımlı olmalıdır");

				if (invObj instanceof TempInvestor)
					((TempInvestor) invObj).setSubSector(subSector);
				else if (invObj instanceof TempInvWithoutAccount)
					((TempInvWithoutAccount) invObj).setSubSector(subSector);
			}
		}
		catch (KSPException e) {
			SP notifSP = new SP();
			notifSP.put("ERROR_CODE", e.getCode());
			notifSP.put("TYPE", KSPConstants.HESAP);
			notifSP.put("TAX_NO", taxNo);
			notifSP.put("SECTOR_CODE", sectorCode);
			notifSP.put("SUB_SECTOR_CODE", subSectorCode);
			notifSP.put("PURPOSE", AccountConstants.PURPOSE_TH_SECTOR_SUBSECTOR_ERROR);
			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.executeInNewTx(notifSP);
		}
	}

	public static void createMersisFirmaOrtakBilgisi(SP mersisSP, String mersisOid) throws Exception {
		Session session = HibernateUtil.getSession();
		for (int i = 0; i < mersisSP.getSize("LIST"); i++) {
			MersisFirmaOrtakBilgisi firmaOrtakBil = new MersisFirmaOrtakBilgisi();
			firmaOrtakBil.setBaslangicTarihi(mersisSP.getAsString("LIST", i, "BASLANGIC_TARIHI"));
			firmaOrtakBil.setBitisTarihi(mersisSP.getAsString("LIST", i, "BITIS_TARIHI"));
			firmaOrtakBil.setMersisOid(mersisOid);
			firmaOrtakBil.setOrtaklikTipi(mersisSP.getAsString("LIST", i, "ORTAKLIK_TIPI"));
			firmaOrtakBil.setPasaportNo(mersisSP.getAsString("LIST", i, "PASAPORT_NO"));
			firmaOrtakBil.setTcknMersisNo(mersisSP.getAsString("LIST", i, "TCKIMLIK_NO_MERSIS_NO"));
			firmaOrtakBil.setUyrugu(mersisSP.getAsString("LIST", i, "UYRUGU"));
			firmaOrtakBil.setvergiNo(mersisSP.getAsString("LIST", i, "VERGI_NUMARASI"));
			session.save(firmaOrtakBil);
			session.flush();
		}
	}

	public static void createMersisTemsilciBilgisi(SP mersisSP, String mersisOid) throws Exception {
		Session session = HibernateUtil.getSession();
		for (int i = 0; i < mersisSP.getSize("LIST"); i++) {
			MersisTemsilciBilgisi temsilciBil = new MersisTemsilciBilgisi();

			temsilciBil.setMersisOid(mersisOid);
			temsilciBil.setAdinaHareketEdenKisi(mersisSP.getAsString("LIST", i, "ADINA_HARAKET_EDEN_KISI"));
			temsilciBil.setAdinaHareketEdenKisiKimlikNo(mersisSP.getAsString("LIST", i, "ADINA_HARAKET_EDEN_KISI_KIMLIK_NO"));
			temsilciBil.setAdinaHareketEdenKisiPasaportNo(mersisSP.getAsString("LIST", i, "ADINA_HARAKET_EDEN_KISI_PASAPORT_NO"));
			temsilciBil.setAdSoyadUnvan(mersisSP.getAsString("LIST", i, "ADI_SOYAD_UNVAN"));
			temsilciBil.setAktifPasif(mersisSP.getAsString("LIST", i, "AKTIF_PASIF"));
			temsilciBil.setBaslangicTarihi(mersisSP.getAsString("LIST", i, "BASLANGIC_TARIHI"));
			temsilciBil.setBitisTarihi(mersisSP.getAsString("LIST", i, "BITIS_TARIHI"));
			temsilciBil.setKimlikNo(mersisSP.getAsString("LIST", i, "KIMLIK_NO"));
			temsilciBil.setKisiTipi(mersisSP.getAsString("LIST", i, "KISI_TIPI"));
			temsilciBil.setPasaportNo(mersisSP.getAsString("LIST", i, "PASAPORT_NO"));
			temsilciBil.setSinirsizMi(mersisSP.getAsString("LIST", i, "SINIRSIZ_MI"));
			temsilciBil.setTemsilYetkiSekli(mersisSP.getAsString("LIST", i, "TEMSIL_YETKI_SEKLI"));
			temsilciBil.setUyrugu(mersisSP.getAsString("LIST", i, "UYRUGU"));
			temsilciBil.setYetkiSuresiAy(mersisSP.getAsString("LIST", i, "YETKI_SURESI_AY"));
			temsilciBil.setYetkiSuresiGun(mersisSP.getAsString("LIST", i, "YETKI_SURESI_GUN"));
			temsilciBil.setYetkiSuresiYıl(mersisSP.getAsString("LIST", i, "YETKI_SURESI_YIL"));
			session.save(temsilciBil);
			session.flush();
		}
	}

	public static void createMersisFirmaSermayeBilgisi(SP mersisSP, String mersisOid) throws Exception {
		Session session = HibernateUtil.getSession();
		for (int i = 0; i < mersisSP.getSize("LIST"); i++) {
			MersisFirmaSermayeBilgisi sermayeBil = new MersisFirmaSermayeBilgisi();
			sermayeBil.setKimlikNo(mersisSP.getAsString("LIST", i, "KIMLIK_NO"));
			sermayeBil.setNamaYaziliHisseSenedi(mersisSP.getAsString("LIST", i, "NAMA_YAZILI_HISSE_SENEDI"));
			sermayeBil.setOrtaginToplamSermayesi(mersisSP.getAsString("LIST", i, "ORTAGIN_TOPLAM_SERMAYESI"));
			sermayeBil.setMersisOid(mersisOid);
			sermayeBil.setOrtakAdi(mersisSP.getAsString("LIST", i, "ORTAK_ADI"));
			sermayeBil.setOrtakTuru(mersisSP.getAsString("LIST", i, "ORTAKLIK_TURU"));
			sermayeBil.setVergiNo(mersisSP.getAsString("LIST", i, "VERGI_NO"));

			session.save(sermayeBil);
			session.flush();
		}
	}

	public static void clearTempInvWithoutAccounts(TempInvWithoutAccount tempInvWoAcc, String msgIdOid) throws Exception {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.ACCOUNT_TH179_CLEAR_TEMP_INV_RECORDS);
		if (tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK))
			serviceSP.put("MERNIS", tempInvWoAcc.getMernis());
		else
			serviceSP.put("TAX_NO", tempInvWoAcc.getTaxNo());

		serviceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);

		ServiceExecuter.execute(serviceSP);
	}

	@SuppressWarnings("unchecked")
	public static Address getInvContactAddress(Investor investor) throws KSPException {
		Address address;
		Iterator<Address> invAddresses = investor.getAddress().iterator();
		while (invAddresses.hasNext()) {
			address = invAddresses.next();
			if (address.getAddressClass().equals(KSPConstants.ADRES_IRTIBAT))
				return address;
		}

		return null;
	}

	public static SP getAddressOfInvestor(String invOid, String addressType) throws KSPException {
		SP spIn = new SP();
		spIn.put("INV_OID", invOid);
		spIn.put("ADDRESS_TYPE", addressType);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
		return ServiceExecuter.execute(spIn);
	}
	
	public static SP getAddressOfInvestorByRegNo(String regNo, String addressType) throws KSPException {
		SP spIn = new SP();
		spIn.put("REGISTRY_NO", regNo);
		spIn.put("ADDRESS_TYPE", addressType);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
		return ServiceExecuter.execute(spIn);
	}	

	@MksService(serviceName = MksServiceEnum.ACCOUNT_IS_MKT_ACCOUNT)
	public SP isMKTAccount(SP spIn) throws KSPException {
		SP spOut = new SP();
		boolean result = false;
		try {
			String accNo = spIn.getAsString("ACC_NO");

			String[] mktAccounts = CacheUtil.getGeneralParamValue(AccountConstants.GENERAL_PARAM_MKT_ACCOUNT_LIST, "").split(",");
			for (String mktAccount : mktAccounts) {
				if (mktAccount.trim().equals(accNo)) {
					result = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spOut.put(PARAM_KEY_RESULT, result);
		return spOut;
	}

	/**
	 * Yatırımcı sicil numarasını üretir.
	 * 
	 * @return üretilen biricik sicil numarası
	 * @throws KSPException
	 */
	public static String getCRIRegNo() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_REGISTERY_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	
	}

	/**
	 * TH28 Kayit Islemleri 5. adim yasakli yatirimcilar listesindeki sicil numarasi olmayan aktif yasak kayitlari sorgular. ExchangeBan den servis cagirir ve yasakli ise <b>true</b> aksi takdirde
	 * <b>false</b> döndürür.
	 * 
	 * @param tempInvestor
	 * @return
	 * @throws KSPException
	 */
	public static boolean isBannedInvestor(TempInvestor tempInvestor, String registryNoOid) throws KSPException {
		try {
			SP spBanned = new SP();
			spBanned.setServiceName(MksServiceEnum.EXCHANGEBAN_IS_INVESTOR_BANNED);
			String domReal = tempInvestor.getForeignFlg();
			String real = tempInvestor.getGercekTuzel();
			spBanned.put("FROM", "TH28");
			spBanned.put("REGISTRY_NO_OID", registryNoOid);
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				spBanned.put("MERNIS", tempInvestor.getMernis());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)
					&& (tempInvestor.getFirstName() != null && !tempInvestor.getFirstName().equals(""))) {
				if (tempInvestor.getMernis() != null)
					spBanned.put("MERNIS", tempInvestor.getMernis());
				else if (tempInvestor.getTaxNo() != null)
					spBanned.put("VKN", tempInvestor.getTaxNo());
				else {
					spBanned.put("FIRST_NAME", tempInvestor.getFirstName());
					spBanned.put("LAST_NAME", tempInvestor.getLastName());
					spBanned.put("FATHER_NAME", tempInvestor.getFatherName());
					spBanned.put("MOTHER_NAME", tempInvestor.getMotherName());
					spBanned.put("BIRTH_DATE", tempInvestor.getBirthDate());
				}
			}
			else {
				spBanned.put("TITLE", tempInvestor.getTitle());
			}
			spBanned = ServiceExecuter.execute(spBanned);
			if (spBanned.existsKey("EXIST") && spBanned.getAsString("EXIST").equals("TRUE"))
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * TH28
	 * 
	 * Kimlik bilgilerini yaratır.Geçici kimlik bilgilerinden kalıcı kimlik bilgilerini oluşturur. Kimliğin yaratılabilmesi için mernis ve maliye durumlarının 'kabul' olması gerekir.
	 * 
	 * @param tempInvestor geçici kimlik bilgilerini tutan nesne
	 * @throws KSPException
	 */
	public static Investor createInvestor(TempInvestor tempInvestor) throws KSPException {
	
		Session session = null;
		Investor investor = null;
		try {
	
			session = HibernateUtil.getSession();
			String domReal = tempInvestor.getForeignFlg();
			String real = tempInvestor.getGercekTuzel();
			String mernisNo = tempInvestor.getMernis() != null ? tempInvestor.getMernis().toString() : null;
			;
	
			if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) || (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK))) {
				if (getInvestorByMernis(tempInvestor.getMernis()) != null) {
					throw new KSPException(Y166_errorCode, "Sistemde ayni mernis numarasina ait kayit var.");
				}
			}
			else if (!(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK))) {
				if (getInvestorByTitle(tempInvestor.getTitle(), "") != null) {
					throw new KSPException(Y167_errorCode, "Unvan degistirildiyse INVESTORS listesinde ayni unvan olmamalidir..");
				}
			}
	
			if (tempInvestor.getTaxNo() != null && !tempInvestor.getTaxNo().equals("")) {
				// Vergi no girildi ise
				if (getInvestorByTaxNo(tempInvestor.getTaxNo(), AKTIF) != null) {
					throw new KSPException(Y085_errorCode, "Vergi Kimlik Numarasi, sistemde tanimli olmamalidir.");
				}
			}
	
			investor = new Investor();
			// Sicil yaratan mbr_id
			investor.setRegistryCreatorMember(getMember(tempInvestor.getAccMbr().getMbrId()));
			investor.setRegistryNo(Integer.parseInt(AccountUtil.getCRIRegNo()));
			investor.setRegNoDate(new MKKDateTime().getDateTime());
			investor.setForeignFlg(domReal);
			investor.setGercekTuzel(real);
			investor.setTaxpayerType(tempInvestor.getTaxpayerType());
			investor.setQualificationStat(PASIF);
			investor.setInvStat(AKTIF);
			investor.setMkFlag(tempInvestor.getMkFlag());
	
			investor.setRecordStatus(STATUS_ACTIVE);
	
			if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) ||
					(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && mernisNo != null)) {
				investor.setFirstName(tempInvestor.getFirstName());
				investor.setLastName(tempInvestor.getLastName());
				investor.setMernis(tempInvestor.getMernis());
				investor.setBirthDate(tempInvestor.getBirthDate());
				investor.setTaxNo(tempInvestor.getTaxNo());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
				investor.setTitle(tempInvestor.getTitle());
				// investor.setTrdRegDept(tempInvestor.getTrdRegDept());
				// investor.setTrdRegNo(tempInvestor.getTrdRegNo());
				// investor.setTrdRegDate(tempInvestor.getTrdRegDate());
				investor.setSector(tempInvestor.getSector());
				investor.setSubSector(tempInvestor.getSubSector());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
				investor.setMersis(null != tempInvestor.getMersis() ? tempInvestor.getMersis() : "");
				investor.setMersisTitle(null != tempInvestor.getMersisTitle() ? tempInvestor.getMersisTitle() : "");
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
				investor.setTitle(tempInvestor.getTitle());
				// investor.setTrdRegDept(tempInvestor.getTrdRegDept());
				// investor.setTrdRegNo(tempInvestor.getTrdRegNo());
				// investor.setTrdRegDate(tempInvestor.getTrdRegDate());
				investor.setSector(tempInvestor.getSector());
				investor.setSubSector(tempInvestor.getSubSector());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && null == mernisNo) {
				investor.setFirstName(tempInvestor.getFirstName());
				investor.setLastName(tempInvestor.getLastName());
				investor.setIdSerialNo(tempInvestor.getIdSerialNo());
				investor.setFatherName(tempInvestor.getFatherName());
				investor.setMotherName(tempInvestor.getMotherName());
				investor.setCountry(tempInvestor.getCountry());
				investor.setBirthPlace(tempInvestor.getBirthPlace());
				investor.setBirthDate(tempInvestor.getBirthDate());
				investor.setGender(tempInvestor.getGender());
				investor.setTaxNo(tempInvestor.getTaxNo());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setSector(tempInvestor.getSector());
				investor.setSubSector(tempInvestor.getSubSector());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setLei(tempInvestor.getLei());
				investor.setCountry(tempInvestor.getCountry());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setLei(tempInvestor.getLei());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setCountry(tempInvestor.getCountry());
			}
			else if (real.equals(KIMLIK_DIGER)) {
				investor.setTitle(tempInvestor.getTitle());
				investor.setTaxNo(tempInvestor.getTaxNo());
				investor.setTaxDept(tempInvestor.getTaxDept());
				investor.setCountry(tempInvestor.getCountry());
				investor.setLei(tempInvestor.getLei());
			}
	
			/*
			 * Yerli gerçek yatırımcı için Mernis bilgileri alınıyor
			 */
			// isim ve soyad bilgileri küçük harf bulunabileceğinden mernisten
			// alınmamıştır.
			if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) ||
					(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && mernisNo != null)) {
				Mernis mernis = MernisUtil.getMernis(tempInvestor.getMernis());
				if (mernis != null) {
					investor.setBirthDate(mernis.getBirthDate());
					investor.setBirthPlace(mernis.getBirthPlace());
					investor.setBloodType(mernis.getBloodType());
					investor.setFamilyRowNo(mernis.getFamilyRowNo());
					investor.setFatherName(mernis.getFatherName());
					investor.setGender(mernis.getGender());
					investor.setIdSerial(mernis.getIdSerial());
					investor.setIdSerialNo(mernis.getIdSerialNo());
					investor.setIssuedAt(mernis.getIssuedAt());
					investor.setMaritalStat(mernis.getMaritalStat());
					investor.setMotherName(mernis.getMotherName());
					investor.setNufKayitIl(mernis.getNufKayitIl());
					investor.setNufKayitIlce(mernis.getNufKayitIlce());
					investor.setNufKayitMahKoy(mernis.getNufKayitMahKoy());
					investor.setReasonOfIssue(mernis.getReasonOfIssue());
					investor.setReligion(mernis.getReligion());
					investor.setRowNo(mernis.getRowNo());
					investor.setVerilisTarihi(mernis.getVerilisTarihi());
					investor.setVolumeNo(mernis.getVolumeNo());
					if (mernis.getCountryCodeOid() != null)
						investor.setCountry(CacheHelper.getCacheByOid(mernis.getCountryCodeOid(), Country.class));
				}
			}
			session.save(investor);
			session.flush();
			Iterator iterTempAdd = AddressUtil.getAddresses(tempInvestor).iterator();
			while (iterTempAdd.hasNext()) {// MAX 2
				TempAddress tempAddress = (TempAddress) iterTempAdd.next();
				if (!(domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)))
					AddressUtil.createAddress(tempInvestor.getAccMbr().getMbrId(), investor, tempAddress);
				else
					AddressUtil.createAddressForAdnks(investor, tempAddress, tempInvestor.getAccMbr().getMbrId());
			}
	
			session.flush();
	
			if (AccountUtil.isBannedInvestor(tempInvestor, investor.getObjid())) {
				investor.setInvStat(INVESTOR_BANNED);
				session.update(investor);
				session.flush();
			}
	
			return investor;
		}
		catch (Exception e) {
			if (e instanceof ConstraintViolationException
					&& DB_UNIQUE_CONSTRAINT_VIOLATION_ERROR_CODE == ((ConstraintViolationException) e).getErrorCode())
				throw new KSPException(ErrorConstants.TM703_errorCode,
						"Sistemde ayni vergi kimlik numarasi veya TC kimlik noya ait aktif sicil kaydi yer almaktadir.");
			else
				ExceptionHandler.throwException(e);
		}
		finally {
	
		}
		return null;
	}

	/**
	 * Hesap kimlik eşleştirme daimi kayıtlarını (ACCOUNT_IDENTITIES) yaratır. Geçici tablolarda tutulan(TEMP_ACCS_IN_MBRS,TEMP_INVESTORS,TEMP_ADDRESSES) ilgili kayıtları siler.
	 * 
	 * @param mbrId üye kodu
	 * @param accNo hesap numarası
	 * @throws KSPException
	 */
	
	public static void createAccIdentities(TempInvestor tempInv,
			SP spCause) throws KSPException {
	
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = tempInv.getAccMbr().getMbrId();
			String accNo = tempInv.getAccMbr().getMbrAccNo();
	
			Account account = getAccount(mbrId, accNo, false);
			Investor investor = null;
	
			TempAccsInMbr tempAccsInMbr = getTempAccInMbr(
					mbrId, accNo, ESLESME_ONAY);
	
			if (!tempInv.getAccMbr().getOpStat().equals(ESLESME_ONAY))
				throw new KSPException("Eşleştirme onaylanmamış.");
	
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			spService.put("MESSAGE_OID", tempInv.getAccMbr().getMsgIdOid());
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("SENDER_USER_OID");
			String updatedMbrOid = spOut.getAsString("SENDER_MEMBER_OID");
			SP spIflas = null;
	
			SP notifForOI = new SP();
			notifForOI.put("MEMBER_ID", mbrId);
			notifForOI.put("ACCOUNT_NO", accNo);
			List list = getTempInvestors(tempAccsInMbr);
			for (int i = 0; i < list.size(); i++) {
				TempInvestor tempInvestor = (TempInvestor) list.get(i);

				investor = getInvestor(tempInvestor, PASIF);
				if (investor == null) {
					investor = getInvByMernis(tempInvestor.getMernis());
					if (investor != null && investor.getInvStat().equals(PASIF))
						throw new KSPException(ErrorConstants.Y124_errorCode,
								"Sicil Numarasının Statusu P Pasif- olmamalıdır");
					else {
						investor = getInvestor(tempInvestor, "");
					}
	
				}
				else {
					if (investor.getInvStat().equals(PASIF))
						throw new KSPException(ErrorConstants.Y124_errorCode,
								"Sicil Numarasının Statusu P Pasif- olmamalıdır");
				}
	
				// Son 1 sans veriyoruz (MKS2-5924)
				if (null == investor) {
					if (spCause.existsAndNotBlank("CREATED_INVESTOR_OID")) {
						investor = session.get(Investor.class, spCause.getAsString("CREATED_INVESTOR_OID"));
					}
				}
	
				// PRT-17698
				if (null == investor){
					MkkLogger.log(MkkLevel.WARN, tempInvestor.toString() + " icin investor kaydi bulunamamistir !");
					throw new KSPException(ErrorConstants.TM757_errorCode, "İşlem yapılacak yatırımcı bilgisi bulunamamıştır");
				}
	
				// Eşleştirilecek sicilin iflas kaydı varsa eşleştirme yapılmaz
				// (PRT-13142)
				SP spTemp = new SP();
				spTemp.put("INV_OID", investor.getObjid());
				spTemp.setServiceName(MksServiceEnum.SERVICE_IF_BANKRUPT_IS_INVESTOR_HAS_RECORD);
				spIflas = ServiceExecuter.execute(spTemp);
	
				if (spIflas.get("EXIST").toBoolean())
					throw new KSPException(ErrorConstants.TM566_errorCode, "Sicil için iflas kaydı bulunduğundan, eşleştirme işlemi yapılamaz");
	
				spIflas.clear();
	
				if (isInvestorAccountExists(investor, account))
					throw new KSPException(ErrorConstants.TH26_errorCode, "Belirtilen yatırımcı ve hesap için sistemde kayıt bulunmaktadır.");
	
				// create AccountIdentity
				AccountIdentity accountIdentity = new AccountIdentity();
				accountIdentity.setAccount(account);
				accountIdentity.setInvestor(investor);
				accountIdentity.setMember(account.getAccsInMbrs().getMemberByMbrIdOid());
				accountIdentity.setMatchDate(tempInvestor.getMatchDate());
				accountIdentity.setPartnerPct(tempInvestor.getPartnerPct());
				accountIdentity.setRecordStatus(STATUS_ACTIVE);
				accountIdentity.setMsgIdOid(tempInv.getAccMbr().getMsgIdOid());
				session.save(accountIdentity);
				session.flush();
	
				AccountUpdate au = new AccountUpdate();
				au.setMbrUserOid(mbrUserOid);
				au.setMsgIdOid(tempInv.getAccMbr().getMsgIdOid());
				au.setUpdatedMemberByMbrIdOid(getMemberByOid(updatedMbrOid));
				AccountLogOperation logOp = getAccLogOperation(AccountConstants.ACC_LOG_OP_TH26);
				au.setOperation(logOp);
				au.setAccInMbr(account.getAccsInMbrs());
	
				if (KIMLIKSIZ.equals(account.getAccBannedStat())) {
					au.setOldAccBannedStat(account.getAccBannedStat());
					au.setNewAccBannedStat(NORMAL_ISLEM_YAPABILIR);
				}
	
				au.setOldAccDormantStat(account.getAccDormantStat());
				au.setNewAccDormantStat(HESAP_HAREKETLI_SICILLI_HESAP);
	
				au.setOldInvestor(null);
				au.setNewInvestor(investor);
				au.setOldPartnerPct(null);
				au.setNewPartnerPct(accountIdentity.getPartnerPct());
				session.save(au);
	
				SP notifSP = new SP();
				notifSP.put("MEMBER_ID", mbrId);
				notifSP.put("ACCOUNT_NO", accNo);
				notifSP.put("INVESTOR_FIRST_NAME", investor.getFirstName());
				notifSP.put("INVESTOR_LAST_NAME", investor.getLastName());
				notifSP.put("INVESTOR_TITLE", investor.getTitle());
				notifSP.put("REGISTRY_NO", investor.getRegistryNo());
				notifSP.put("TAX_NO", investor.getTaxNo());
				notifSP.put("ERROR_CODE", _0000_errorCode);
				notifSP.put("TYPE", KSPConstants.HESAP);
				notifSP.put("PURPOSE", AccountConstants.PURPOSE_CREATE_ACCOUNT_IDENTITY);
				notifSP.put("MESSAGE_OID", tempInvestor.getAccMbr().getMsgIdOid());
				notifSP.put("MSG_SEQ_NO", tempInvestor.getMsgSeqNo().toString());
				notifSP.put("SENDER_MEMBER", MKK_CODE);
				notifSP.put("SENDER_REFERENCE", "");
				notifSP.put("ORDER_INDEX", tempInvestor.getMsgSeqNo().toString());
				// Default channel Screen
				notifSP.put("MSG_CHANNEL", spCause.existsKey("MSG_CHANNEL") ? spCause.getAsString("MSG_CHANNEL") : "SCR");
				notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
	
				Member sdrMember = session.get(Member.class, updatedMbrOid);
	
				notifForOI.put("LIST", i, "ORDER_SEQ_NO", Integer.toString(i));
				notifForOI.put("LIST", i, "INVESTOR_FIRST_NAME", investor.getFirstName());
				notifForOI.put("LIST", i, "INVESTOR_LAST_NAME", investor.getLastName());
				notifForOI.put("LIST", i, "INVESTOR_TITLE", investor.getTitle());
				notifForOI.put("LIST", i, "REGISTRY_NO", investor.getRegistryNo());
				notifForOI.put("LIST", i, "TAX_NO", investor.getTaxNo());
				notifForOI.put("LIST", i, "QUALIFICATION_STAT", investor.getQualificationStat());
				notifForOI.put("LIST", i, "ORDER_INDEX", tempInvestor.getMsgSeqNo().toString());
				notifForOI.put("ERROR_CODE", _0000_errorCode);
				notifForOI.put("TYPE", KSPConstants.HESAP);
				notifForOI.put("MESSAGE_OID", tempInvestor.getAccMbr().getMsgIdOid());
				notifForOI.put("MSG_SEQ_NO", tempInvestor.getMsgSeqNo().toString());
				notifForOI.put("SENDER_MEMBER", MKK_CODE);
				// Sender Member is notif receiver
				notifForOI.put("RECEIVER_MEMBER", sdrMember.getMbrId());
				notifForOI.put("SENDER_REFERENCE", spOut.getAsString("SENDER_REFERENCE"));
				notifForOI.put("MESSAGE_ID", spOut.getAsString("MESSAGE_ID"));
				notifForOI.put("MSG_ID_OID", tempInvestor.getAccMbr().getMsgIdOid());
	
				notifForOI.put("PURPOSE", AccountConstants.PURPOSE_OI_CREATE_ACCOUNT_IDENTITY);
				notifForOI.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
	
				try {
					ServiceExecuter.execute(notifSP);
				}
				catch (Exception e) {
					throw new KSPException(e);
				}
	
				// VOB : Evet ise kimliklerin sicil no bigileri bildirim sistemi
				// aracılığıyla Takasbank’a iletilir.
				if (accountIdentity.getAccount().getVob() != null
						&& accountIdentity.getAccount().getVob().equals(EVET)) {
					notifSP.put("PURPOSE", AccountConstants.PURPOSE_VOBAS_NOTIFICATION);
					notifSP.remove("MESSAGE_OID");
					try {
						ServiceExecuter.execute(notifSP);
					}
					catch (Exception e) {
						throw new KSPException(e);
					}
				}
	
				if (i == 0) {
					// Demormalized update of AccsInMbrs for Title
					Query<?> query = session.createQuery("select aim "
							+ "from AccsInMbr aim "
							+ "where aim.mbrAccNo = :accountNo "
							+ "and aim.memberByMbrIdOid.mbrId = :memberId");
					query.setParameter("accountNo", accNo);
					query.setParameter("memberId", mbrId);
	
					List list2 = query.list();
					if (list2.size() > 0) {
						AccsInMbr accsInMbr = (AccsInMbr) list2.get(0);
						String title = null;
						if (tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)) {
							title = tempInvestor.getFirstName() + " "
									+ tempInvestor.getLastName();
						}
						else {
							title = tempInvestor.getTitle();
						}
	
						if (list.size() > 1) {
							title += " (Müşterek)";
						}
	
						if (title.length() > 100) {
							title = title.substring(0, 100);
						}
	
						accsInMbr.setTitle(title);
						session.update(accsInMbr);
						session.flush();
					}
				}
	
				Query<?> query = session.createQuery("select tadd from TempAddress tadd where tadd.tempInvestor=:tempInvestor");
				query.setParameter("tempInvestor", tempInvestor);
				Iterator iterAdd = query.iterate();
				if (!(tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK))) {
					while (iterAdd.hasNext()) {
	
						TempAddress tempAddress = (TempAddress) iterAdd.next();
	
						tempAddress.setRecordStatus(STATUS_DELETED);
						session.update(tempAddress);
						session.flush();// ONAY BEKLEYEN ADRES sil
						HibernateUtil.evict(tempAddress);
	
					}
					tempInvestor.setRecordStatus(STATUS_DELETED);
					tempInvestor.getAccMbr().setRecordStatus(STATUS_DELETED);
					session.update(tempInvestor);// ONAY BEKLEYEN KİMLİK sil
				}
			}
	
			try {
				if (notifForOI.getSize("LIST") > 0)
					ServiceExecuter.execute(notifForOI);
			}
			catch (Exception e) {
				throw new KSPException(e);
			}
	
			tempAccsInMbr.setRecordStatus(STATUS_DELETED);
			session.update(tempAccsInMbr);// EŞLEŞME BEKLEYEN HESAP sil
			if (!(tempInv.getForeignFlg().equals(UYRUK_YERLI) && tempInv.getGercekTuzel().equals(KIMLIK_GERCEK))) {
				tempInv.setRecordStatus(STATUS_DELETED);
				tempInv.getAccMbr().setRecordStatus(STATUS_DELETED);
			}
	
			if (KIMLIKSIZ.equals(account.getAccBannedStat())) {
				account.setAccBannedStat(NORMAL_ISLEM_YAPABILIR);
			}
	
			account.setAccDormantStat(HESAP_HAREKETLI_SICILLI_HESAP);
			session.update(account);
			session.flush();
	
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			if (e instanceof ConstraintViolationException
					&& DB_UNIQUE_CONSTRAINT_VIOLATION_ERROR_CODE == ((ConstraintViolationException) e).getErrorCode())
				ExceptionHandler
						.throwException(
								new KSPException(
										TM563_errorCode,
										"Aynı sicil ve hesap no için 1'den fazla hesap eşleşme kaydı yaratılmaya çalışılırken hata oluştu"));
			else
				ExceptionHandler.throwException(e);
	
		}
		finally {
	
		}
	}

	public static boolean isOlderAddressExists(Investor investor) throws KSPException {
		try {
			Integer dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(AccountConstants.GENERAL_PARAM_TH34_ADNKS_CHECK_DAY_COUNT, "10"));

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from AddressLog ");
			queryBuilder.append(" where registryNoOid = :registryNoOid ");
			queryBuilder.append("   and addressType = :addressType");
			queryBuilder.append("   and addressClass = :addressClass");
			queryBuilder.append("   and trunc(opDate) > :dateParam");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("registryNoOid", investor.getObjid());
			query.setParameter("addressType", KSPConstants.ADRES_TURU_ADNKS);
			query.setParameter("addressClass", KSPConstants.ADRES_IRTIBAT);
			query.setParameter("dateParam", MKKDateTimeUtil.addDays(-dayCount).getTime());

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static boolean isAdnksTempAddressExists(Investor investor) throws KSPException {
		try {
			Integer dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(AccountConstants.GENERAL_PARAM_TEMP_ADDRESS_ADNKS_CHECK_DAY_COUNT, "10"));

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from TempAddress ");
			queryBuilder.append(" where investor = :investor ");
			queryBuilder.append("   and adnksCheck in ('Y','E')");
			queryBuilder.append("   and trunc(entryDate) > :dateParam");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("investor", investor);
			query.setParameter("dateParam", MKKDateTimeUtil.addDays(-dayCount).getTime());

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	@SuppressWarnings("unchecked")
	public static InvestorLoginLog getInvestorLastLoginInfo(String registryNo, boolean isOnlySuccessedLogin) throws KSPException {
		Iterator<InvestorLoginLog> iterator = null;
		try {
			if (StringUtils.isEmpty(registryNo))
				return null;

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select loginLog from InvestorLoginLog loginLog, Investor investor");
			queryBuilder.append(" where loginLog.registryNoOid = investor.objid ");
			queryBuilder.append("   and investor.registryNo = :registryNo ");
			if (isOnlySuccessedLogin)
				queryBuilder.append(" and loginLog.loginStatus = 'S' ");

			queryBuilder.append(" order by loginLog.loginDate desc");

			Query<InvestorLoginLog> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("registryNo", Integer.parseInt(registryNo));
			query.setMaxResults(1);
			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}
	
	public static Iterator getAccountIdentitesByAccountOid(String accOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select accIdentity from AccountIdentity accIdentity where accIdentity.account.objid = :accOid ");
			query.setParameter("accOid", accOid);
			return query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	
	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar. Yetki yoksa MY04 hata kodu fırlatır
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @throws KSPException
	 */
	public static void accessControlAskForPrivilage (String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put(PARAM_KEY_USER_CODE, userCode);
		spIn.put(PARAM_KEY_MBR_ID, mbrId);
		spIn.put(PARAM_KEY_MSG_TYPE, msgType);
		spIn.put(PARAM_KEY_MSG_PURPOSE, msgPurpose);
		
		if(ServiceExecuter.execute(spIn).isEmpty())
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
		
	}

	/**
	 * Tekil Hesapların Düzeltilmesi BATCH_FIXING_SINGLE_ACCOUNT
	 * 
	 * @param spin
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BATCH_FIXING_SINGLE_ACCOUNT)
	public SP fixingSingleAccount(SP spin) throws KSPException {
		SP spOut = new SP();
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();
			String sysDateParam = "sysDate";
			String sysDate = new MKKDateTime(true).toDateString();
			if (spin.existsAndNotBlank("RUN_DATE"))
				sysDate = new MKKDateTime(spin.getAsString("RUN_DATE")).toDateString();

			// Common
			StringBuilder queryStrCommon = new StringBuilder();

			queryStrCommon.append(" SELECT T.OBJID ");
			queryStrCommon.append("  FROM TEMP_ACCS_IN_MBRS T, ACCS_IN_MBRS AIM, MEMBERS M, ACCOUNT_IDENTITIES AI  ");
			queryStrCommon.append("  WHERE T.MBR_ACC_NO = AIM.MBR_ACC_NO ");
			queryStrCommon.append("   AND M.OBJID = AIM.MBR_ID_OID ");
			queryStrCommon.append("   AND T.MBR_ID = M.MBR_ID ");
			queryStrCommon.append("   AND T.CREATION_DATE > TRUNC (TO_DATE( :sysDate,'YYYYMMDD'))");
			queryStrCommon.append("   AND AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
			queryStrCommon.append("   AND AI.RECORD_STATUS = 'A' ");
			queryStrCommon.append("   AND T.RECORD_STATUS = 'A' ");
			queryStrCommon.append("   AND AIM.RECORD_STATUS = 'A' ");
			queryStrCommon.append("   AND M.RECORD_STATUS = 'A' ");

			// TempAddresses
			StringBuilder queryStrTempAddresses = new StringBuilder();
			queryStrTempAddresses.append(" UPDATE TEMP_ADDRESSES ");
			queryStrTempAddresses.append(" SET RECORD_STATUS = 'D' ");
			queryStrTempAddresses.append("  WHERE TEMP_INVESTOR_OID IN ( SELECT OBJID FROM TEMP_INVESTORS ");
			queryStrTempAddresses.append("  WHERE TEMP_ACC_ID_OID IN (");
			queryStrTempAddresses.append(queryStrCommon.toString());
			queryStrTempAddresses.append(" )) ");

			Query<?> queryTempAddresses = session.createSQLQuery(queryStrTempAddresses.toString());
			queryTempAddresses.setParameter(sysDateParam, sysDate);
			int tempAddressesRecordCount = queryTempAddresses.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "TEMP_ADDRESSES Tablosunda Güncellenen kayıt sayısı : " + tempAddressesRecordCount);

			// TempInvestors
			StringBuilder queryStrTempInvestors = new StringBuilder();
			queryStrTempInvestors.append(" UPDATE TEMP_INVESTORS ");
			queryStrTempInvestors.append("  SET RECORD_STATUS = 'D' ");
			queryStrTempInvestors.append("  WHERE TEMP_ACC_ID_OID IN ");
			queryStrTempInvestors.append("  (  ");
			queryStrTempInvestors.append(queryStrCommon.toString());
			queryStrTempInvestors.append(" ) ");

			Query<?> queryTempInvestors = session.createSQLQuery(queryStrTempInvestors.toString());
			queryTempInvestors.setParameter(sysDateParam, sysDate);
			int tempInvestorsRecordCount = queryTempInvestors.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "TEMP_INVESTORS Tablosunda Güncellenen kayıt sayısı : " + tempInvestorsRecordCount);

			// TempAccsInMbrs
			StringBuilder queryStrTempAccsInMbrs = new StringBuilder();
			queryStrTempAccsInMbrs.append(" UPDATE TEMP_ACCS_IN_MBRS ");
			queryStrTempAccsInMbrs.append("  SET RECORD_STATUS = 'D' ");
			queryStrTempAccsInMbrs.append("  WHERE OBJID IN ");
			queryStrTempAccsInMbrs.append("  ( ");
			queryStrTempAccsInMbrs.append(queryStrCommon.toString());
			queryStrTempAccsInMbrs.append(" )");

			Query<?> queryTempAccsInMbrs = session.createSQLQuery(queryStrTempAccsInMbrs.toString());
			queryTempAccsInMbrs.setParameter(sysDateParam, sysDate);
			int tempAccsInMbrsRecordCount = queryTempAccsInMbrs.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "TEMP_ACCS_IN_MBRS Tablosunda Güncellenen kayıt sayısı : " + tempAccsInMbrsRecordCount);

			orderSum = tempAddressesRecordCount + tempInvestorsRecordCount + tempAccsInMbrsRecordCount;

		}
		catch (Exception e) {
			makeNotification(new KSPException(e).getCode(), "1", spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE),
			        spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE), new KSPException(e).getMessage(), spin, true);
			spOut.put("RUN_DESC", "Hata olustu : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {
			spOut.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}
	
	public static String maskedWordWithStar(String word) {
		if (StringUtils.isEmpty(word)) 
	        return "******";

        boolean inWord = false;
        
        StringBuilder maskedWord = new StringBuilder();

        for (char c : word.toCharArray()) {
            if (Character.isWhitespace(c)) {
            	maskedWord.append(c);
                inWord = false;
            } else {
            	maskedWord.append(inWord ? '*' : c);
                inWord = true;
            }
        }
        
        return maskedWord.toString();
	}
	
	public static Map<String, List<String>> getVOBListFromGeneralParam() throws KSPException {

		Map<String, List<String>> codeToExchanges = new HashMap<>();
		try {
			String vobList = CacheUtil.getGeneralParamByKeyCode("VOB_INVSBL_LIST", "[HAYIR:N]/[VIOP:Y,T,P,V,H,G,F,A]/[OTC:O,P,M,H,F,A]/[KASI:K,T,L,H,G,A]/[TURIB(TVP):R,V,M,L,G,F,A]").getKeyValue();

			for (String block : vobList.split("/")) {
				block = block.replaceAll("^\\[|\\]$", "");
				String[] parts = block.split(":", 2);
				if (parts.length != 2)
					MkkLogger.log(MkkLevel.WARN, "VOB_INVSBL_LIST hatalı formattadır.");

				String exchange = parts[0];
				String[] codes = parts[1].split(",");

				for (String code : codes)
					codeToExchanges.computeIfAbsent(code, k -> new ArrayList<>()).add(exchange);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return codeToExchanges;
	}
}