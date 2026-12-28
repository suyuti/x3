package tr.com.mkk.ksp.distress.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_CREDIT_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_EXPLANATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_FILENO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_INFO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_NOTICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_MKK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO_OID;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.DormantAccount;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.IsinTransactionFactorModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.distress.orm.DistInfoUpdateLog;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.distress.orm.DistressOnlineConformity;
import tr.com.mkk.ksp.distress.orm.DistressRemoveInformation;
import tr.com.mkk.ksp.distress.orm.DistressTransactions;
import tr.com.mkk.ksp.distress.orm.EndeksPriorityParams;
import tr.com.mkk.ksp.distress.orm.OfficialActuonPrintList;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.securities.orm.IsinTransactionFactor;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Haciz işlemleri için yazılmış yardımcı bir sınıftır
 */
@Component(name = MksComponent.Distress)
public class DistressUtil {

	/**
	 * IsinMic geçerlilik kontrolü yapmak için yazılmış bir servistir
	 * 
	 * @param inSp
	 * @return SP throws KSPException
	 */
	public static SP validateIsinMic(SP inSp) throws KSPException {
		SP outSp = null;

		try {
			inSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			outSp = ServiceExecuter.execute(inSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method

	/**
	 * Ek tanım geçerlik kontrolü yapmak için yazılmış servstir
	 * 
	 * @author gerdogdu
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP validateAddDefCode(SP inSp) throws KSPException {
		SP outSp = null;

		try {
			inSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			outSp = ServiceExecuter.execute(inSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method

	/**
	 * İlgili hesabı vermek için yazılmış bir servstir
	 * 
	 * @author gerdogdu
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getAccount(SP inSp) throws KSPException {
		SP outSp = null;

		try {
			inSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			outSp = ServiceExecuter.execute(inSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method


	/**
	 * İlgili alt hesabı verek için yazılmış bir servstir
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getSubAccount(SP inSp) throws KSPException {
		SP outSp = null;

		try {
			inSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			outSp = ServiceExecuter.execute(inSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method

	/**
	 * İlgili alt hesabı vermek için yazılmış diğer bir servstir
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getSubAccountFromOid(SP inSp) throws KSPException {
		SP outSp = null;

		try {
			inSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
			outSp = ServiceExecuter.execute(inSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method

	/**
	 * Haciz işlem referans numarası vermek için yazılmış bir fonksiyondur, Taliamat id üretir
	 * 
	 * @param
	 * @return java.lang.String
	 * @throws KSPException
	 */
	public static String getRefNo(String seqName) throws KSPException {
		String refNo = null;
		try {
			// Take Talimat Id'si
			refNo = (HibernateUtil.sequenceGenerator(seqName));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return refNo;
	}// end of method

	/**
	 * Haciz işlemleri için talimat yaratmak için yazılmış bir fonksiyondur
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static SP createInstruction(SP inSp) throws KSPException {
		try {
			// Yeni Talimat Oluştur.
			inSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			inSp = ServiceExecuter.execute(inSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return inSp;
	}// end of method

	/**
	 * <b>Servis adi: </b>MKK_FIND_DISTLIST_BY_MBR_ISIN <br>
	 * <b>Amac: </b>İlgili üye ve kıymete ait haciz listesini dönen bir servistir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_HC_MBR_OID, MKK_HC_ISIN_MIC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: HC_LIST_OID, BALANCE, ACC_OID, ADD_DEF_CODE_OID
	 * </ul>
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_FIND_DISTLIST_BY_MBR_ISIN)
	public SP findHcListbyMbrIsin(SP inSp) throws KSPException {
		SP spout = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String mbrOid = inSp.getAsString("MKK_HC_MBR_OID");
			String isinsMicOid = inSp.getAsString("MKK_HC_ISIN_MIC_OID");
			Query<?> query = null;

			List list = null;
			query = session.createQuery("select disList.objid, "
					+ "disBalance.amount, disList.fromCsdAccIdOid, "
					+ "disBalance.secAddDefOid from DistressList disList, "
					+ "DistressBalance disBalance where "
					+ "disList.fromMbrIdOid=:fromMbrIdOid and "
					+ "disBalance.isinsMicOid=:isinsMicOid and "
					+ "disList.objid=disBalance.distListOid and "
					+ "disBalance.amount > 0");
			query.setParameter("fromMbrIdOid", mbrOid);
			query.setParameter("isinsMicOid", isinsMicOid);

			list = query.list();
			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);

				spout.put("LIST", i, "HC_LIST_OID", row[0].toString());
				spout.put("LIST", i, "BALANCE", row[1].toString());
				spout.put("LIST", i, "ACC_OID", row[2].toString());
				spout.put("LIST", i, "ADD_DEF_CODE_OID", row[3].toString());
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
	 * İlgili haciz özelliklerinde verilmiş olam isin mic ve ek tanıma bağlı haciz bakiyesini vermek için yazılmış bir fonksiyondur
	 * 
	 * @author gerdogdu
	 * @param SP
	 * @return SP
	 * @throws KSPException
	 */
	public static DistressBalance findDistBalanceExist(SP inSp) throws KSPException {
		Session session = null;
		DistressBalance balance = null;

		try {
			session = HibernateUtil.getSession();
			String distListOid = inSp.getAsString("MKK_HC_LIST_OID");
			String isinMicOid = inSp.getAsString("MKK_HC_ISIN_MIC_OID");
			String secAddDefOid = inSp.getAsString("MKK_HC_SEC_ADD_DEF_OID");

			Query<?> query = session.createQuery("select disList from DistressBalance disList "
					+ "where disList.distListOid=:distListOid and "
					+ "disList.isinsMicOid=:isinsMicOid and "
					+ "disList.secAddDefOid=:secAddDefOid");
			query.setParameter("distListOid", distListOid);
			query.setParameter("isinsMicOid", isinMicOid);
			query.setParameter("secAddDefOid", secAddDefOid);

			List list = query.list();
			if (!list.isEmpty())
				balance = (DistressBalance) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return balance;
	}

	/**
	 * Otomatik hacize konu olacak yatırımcı kıymetlerini vermek için yazılmış bir fonksiyondur
	 * 
	 * @author gerdogdu
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP findAutoSecurity(SP inSp) throws KSPException {
		SP outSp = new SP();

		try {
			SP tempSp = new SP();
			int size = 0;
			String decision = inSp.getAsString("MKK_HC_KARAR").toString();
			for (int a = 0; a < inSp.getSize("MKK_HC_INV_REG_NO_TABLE"); a++) {
				String invRegNo = inSp.getAsString("MKK_HC_INV_REG_NO_TABLE", a, "REG_NO");
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
				tempSp.put("CRI_REG_NO", invRegNo);
				tempSp.put("INV_STAT", "ALL");
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {

					String accOid = null;
					String mbrOid = null;
					String partnerPct = null;
					String jointAcc = null;
					String mbrId = null;
					String accNo = null;
					SP dummySp = new SP();
					SP subTemp = new SP();
					SP rtTemp = new SP();
					String subAccCode = null;

					for (int i = 0; i < tempSp.getSize("LIST"); i++) {
						accOid = tempSp.get("LIST", i, "ACC_OID").toString();
						mbrOid = tempSp.get("LIST", i, "MBR_OID").toString();
						partnerPct = tempSp.get("LIST", i, "PARTNER_PCT")
								.toString();
						jointAcc = tempSp.get("LIST", i, "JOINT_ACC").toString();
						mbrId = null;
						accNo = null;
						/*
						 * HESABIN MUTABAKAT TABLOSUNDA YER ALIP ALMADIĞINI KONTROLU GERÇEKLEŞİYOR ŞAYET HACİZ KARARI HESABA TEDBİR DIŞINDA BİR KARAR İSE BU KONTROL ÇALIŞIR EĞER HACİZ KARARI H'YE EŞİT
						 * İSE KONTROLÜN BİR ÖNEMİ KALMAZ
						 */

						SP docSP = new SP().put("CSD_ACC_ID", accOid);
						docSP.put("MKK_HC_DOSYA_NUMARASI", inSp.getAsString("MKK_HC_DOSYA_NUMARASI"));
						docSP.put("MKK_HC_ICRA_DAIRESI", inSp.getAsString("MKK_HC_ICRA_DAIRESI"));
						if (inSp.existsKey("MKK_HC_EDISTRESS_REQ_OID"))
							docSP.put("MKK_HC_EDISTRESS_REQ_OID", inSp.getAsString("MKK_HC_EDISTRESS_REQ_OID"));

						if (!inSp.existsAndNotBlank("FROM_HC70") && accountExistsInDistOnlineConformities(docSP).getAsString("EXISTS_IN_CONFORMITIES").equals("0")
								&& !decision.equals(DistressConstants.HESABA_TEDBIR))
							continue;

						dummySp = new SP();
						dummySp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						dummySp.put("OID", mbrOid);
						dummySp = ServiceExecuter.execute(dummySp);
						if (!dummySp.isEmpty())
							mbrId = dummySp.get("MBR_ID").toString();

						// Hesap Numarası
						dummySp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						dummySp.put("OID", accOid);
						dummySp = ServiceExecuter.execute(dummySp);
						if (!dummySp.isEmpty())
							accNo = dummySp.get("ACC_NO").toString();

						dummySp = new SP();
						dummySp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
						dummySp.put("GET_ALL_BALANCES", "");
						dummySp.put("ACCOUNT_OID", accOid);
						dummySp = ServiceExecuter.execute(dummySp);
						if (!dummySp.getAsString("BALANCE_COUNT").equals("0")) {
							for (int j = 0; j < dummySp.getSize("BALANCE"); j++) {
								// Hesabın Alt Hesabı
								subTemp = new SP();
								subTemp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
								subTemp.put("subAccOid", dummySp.get("BALANCE", j,
										"SUBACCOUNT_OID").toString());
								subTemp = ServiceExecuter.execute(subTemp);
								subAccCode = null;
								if (!subTemp.isEmpty()) {
									subAccCode = subTemp.get("subAccCode")
											.toString();
									// Alt Hesap
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_ALT_HESAP", subAccCode);
								}

								if (!subTemp.get("subAccCode").toString().equals(
										KSPConstants.REHIN_VERILEN_KIYMETLER)
										&& !subTemp
												.get("subAccCode")
												.toString()
												.equals(
														KSPConstants.REHIN_ALINAN_KIYMETLER)
										&& !subTemp.get("subAccCode").toString()
												.equals(KSPConstants.HACZ)) {

									// Saklamacı Alt Hesap
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_ALT_HESAP", subAccCode);
									// Saklamcı Üye
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_ARACI_KURUM", mbrId);
									// Saklamacı Hesap
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_HESAP_NO", accNo);
									// Alt Hesap Öncelik
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_ALT_HESAP_ONCELIK", subTemp
													.getAsString("subAccPriority"));
									// Ortaklık Yüzdesi
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_PARTNER_PCT", partnerPct);

									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_JOINT_ACC", jointAcc);

									subTemp = new SP();
									subTemp
											.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
									subTemp.put("ADD_DEF_OID", dummySp.get(
											"BALANCE", j, "ADD_DEF_CODE_OID")
											.toString());
									subTemp = ServiceExecuter.execute(subTemp);
									if (!subTemp.isEmpty())
										// Ek Tanım;
										outSp.put("MKK_HC_TABLO", size,
												"MKK_HC_EK_TANIM", subTemp.get(
														"ADD_DEF_CODE").toString());

									subTemp = new SP();
									subTemp
											.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									subTemp.put("ISIN_MIC_OID", dummySp.get(
											"BALANCE", j, "ISIN_MIC_OID")
											.toString());
									subTemp = ServiceExecuter.execute(subTemp);
									if (!subTemp.isEmpty()) {
										// MIC
										outSp.put("MKK_HC_TABLO", size,
												"MKK_HC_MIC", subTemp.get("MIC")
														.toString());
										// ISIN
										outSp.put("MKK_HC_TABLO", size,
												"MKK_HC_ISIN", subTemp.get("ISIN")
														.toString());
										// KIYMET TURU Önceliği
										outSp.put("MKK_HC_TABLO", size,
												"MKK_HC_DET_CLASS_CODE_PRIORITY",
												findSecTypePriority(
														subTemp.get("MIC_OID")
																.toString(),
														subTemp.get(
																"DET_CLASS_CODE")
																.toString()));
									}

									subTemp = new SP();
									subTemp
											.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
									subTemp.put("ISIN_MIC_OID", dummySp.get(
											"BALANCE", j, "ISIN_MIC_OID")
											.toString());
									subTemp = ServiceExecuter.execute(subTemp);
									if (!subTemp.isEmpty()) {
										// TL DEGERI
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_SEC_PRICE", subTemp.getAsString("SECURITY_PRICE"));
										if (findDistressPriceType()
												.equals("SK"))
											outSp
													.put(
															"MKK_HC_TABLO",
															size,
															"MKK_HC_TL",
															new BigDecimal(
																	subTemp
																			.getAsString("SECURITY_PRICE"))
																					.multiply(dummySp
																							.get(
																									"BALANCE",
																									j,
																									"BALANCE")
																							.toBigDecimal()));
										else
											outSp
													.put(
															"MKK_HC_TABLO",
															size,
															"MKK_HC_TL",
															new BigDecimal(
																	subTemp
																			.getAsString("WEIGTED_PRICE"))
																					.multiply(dummySp
																							.get(
																									"BALANCE",
																									j,
																									"BALANCE")
																							.toBigDecimal()));
									}
									else {
										MkkLogger.log(MkkLevel.INFO, "Haciz için " + dummySp.get("BALANCE", j, "ISIN_MIC_OID").toString()
												+ " kıymetinin fiyatı sorgulanmakta.");
										throw new KSPException(ErrorConstants.GE053_errorCode,
												"Bazı kıymetler için kıymet fiyatı tanımlı olmadığından işlem çalıştırılamıyor.");
									}

									// ADET
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_BAKIYE", dummySp.get("BALANCE",
													j, "BALANCE").toString());
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_REG_NO", invRegNo);
									size++;
								} // end of if Normal Kıymet
							} // end of for
						} // end of if dummySp

						// Rehin Teminattaki Kıymetleri
						subTemp = new SP();
						subTemp
								.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
						subTemp.put("ACCOUNT_OID", accOid);
						subTemp = ServiceExecuter.execute(subTemp);
						if (!subTemp.isEmpty()) {
							for (int k = 0; k < subTemp.getSize("TABLE"); k++) {
								rtTemp = new SP();
								rtTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
								rtTemp.put("OID", subTemp.get("TABLE", k, "RCV_ACCOUNT").toString());
								rtTemp = ServiceExecuter.execute(rtTemp);
								if (!rtTemp.isEmpty()) {
									if (DistressUtil.isMKTAccount(rtTemp.getAsString("MEMBER_ID"), rtTemp.getAsString("ACC_NO").toString())) {
										MkkLogger.log(MkkLevel.INFO, "findAutoSecurity >> [ " + rtTemp.getAsString("ACC_NO").toString() + " ] MKT hesabı oldugundan donus listesine eklenmedi.");
										continue;
									}
									
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", rtTemp.getAsString("MEMBER_ID"));
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", rtTemp.getAsString("ACC_NO"));
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_PARTNER_PCT", partnerPct);
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", jointAcc);
								}

								rtTemp = new SP();
								rtTemp
										.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
								rtTemp.put("ADD_DEF_OID", subTemp.get("TABLE", k,
										"ADD_DEF_OID").toString());
								rtTemp = ServiceExecuter.execute(rtTemp);
								if (!rtTemp.isEmpty())
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_EK_TANIM", rtTemp.get(
													"ADD_DEF_CODE").toString());
								else
									throw new KSPException(
											"Sistem Hatası. Ek Tanım Bulunamadı");

								rtTemp = new SP();
								rtTemp
										.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
								rtTemp.put("ISIN_MIC_OID", subTemp.get("TABLE", k,
										"ISIN_MIC").toString());
								rtTemp = ServiceExecuter.execute(rtTemp);
								if (!rtTemp.isEmpty()) {
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_MIC",
											rtTemp.get("MIC").toString());
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_ISIN",
											rtTemp.get("ISIN").toString());
									// KIYMET TURU Önceliği
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_DET_CLASS_CODE_PRIORITY",
											findSecTypePriority(rtTemp
													.get("MIC_OID").toString(),
													rtTemp.get("DET_CLASS_CODE")
															.toString()));

								}

								rtTemp = new SP();
								rtTemp.put("subAccOid", subTemp.get("TABLE", k,
										"RCV_SUBACCOUNT").toString());
								rtTemp = getSubAccountFromOid(rtTemp);
								if (!rtTemp.isEmpty()) {
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_ALT_HESAP", rtTemp
													.getAsString("subAccCode"));
									outSp.put("MKK_HC_TABLO", size,
											"MKK_HC_ALT_HESAP_ONCELIK", rtTemp
													.getAsString("subAccPriority"));
								}

								rtTemp = new SP();
								rtTemp
										.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
								rtTemp.put("ISIN_MIC_OID", subTemp.get("TABLE", k,
										"ISIN_MIC").toString());
								rtTemp = ServiceExecuter.execute(rtTemp);
								if (!rtTemp.isEmpty()) {
									// TL DEGERI
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_SEC_PRICE", rtTemp.getAsString("SECURITY_PRICE"));
									if (findDistressPriceType()
											.equals("SK"))
										outSp
												.put(
														"MKK_HC_TABLO",
														size,
														"MKK_HC_TL",
														new BigDecimal(
																rtTemp
																		.getAsString("SECURITY_PRICE"))
																				.multiply(subTemp
																						.get(
																								"TABLE",
																								k,
																								"AMOUNT")
																						.toBigDecimal()));
									else
										outSp
												.put(
														"MKK_HC_TABLO",
														size,
														"MKK_HC_TL",
														new BigDecimal(
																rtTemp
																		.getAsString("WEIGTED_PRICE"))
																				.multiply(subTemp
																						.get(
																								"TABLE",
																								k,
																								"AMOUNT")
																						.toBigDecimal()));

								}
								else {
									MkkLogger.log(MkkLevel.INFO,
											"Haciz için " + subTemp.get("TABLE", k, "ISIN_MIC").toString() + " kıymetinin fiyatı sorgulanmakta.");
									throw new KSPException(ErrorConstants.GE053_errorCode,
											"Bazı kıymetler için kıymet fiyatı tanımlı olmadığından işlem çalıştırılamıyor.");
								}

								outSp.put("MKK_HC_TABLO", size, "MKK_HC_BAKIYE",
										subTemp.get("TABLE", k, "AMOUNT")
												.toString());
								outSp.put("MKK_HC_TABLO", size,
										"MKK_HC_RT_LIST_OID", subTemp.get("TABLE",
												k, "PL_LIST_OID").toString());
								outSp.put("MKK_HC_TABLO", size,
										"MKK_HC_REG_NO", invRegNo);
								size++;
							} // end of for
						} // end of if

						// Hacizdeki Kıymetleri
						subTemp = new SP();
						subTemp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
						subTemp.put("MKK_HC_ACC_OID", accOid);
						subTemp = ServiceExecuter.execute(subTemp);
						if (!subTemp.isEmpty()) {
							for (int k = 0; k < subTemp.getSize("TABLE"); k++) {
								if (!subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toString().equals("0")
										&& !((inSp.getAsString("DIST_TYPE").equals(DistressConstants.E_HACIZ_KARARI_DHA_KOD)
												|| inSp.getAsString("DIST_TYPE").equals(DistressConstants.E_SGK_HACIZ_KARARI_DHA_KOD))
												&& inSp.getAsString("MKK_HC_REPEATED").equals("1") &&
												isDistressListBelongsToDistress(
														new SP().put("MKK_HC_DIST_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID"))
																.put("MKK_HC_DIST_INF_OID", inSp.getAsString("MKK_HC_DIST_INF_OID")))
																		.getAsString("BELONGS_TO_DISTRESS").equals("1"))) {
									// Hesabın Alt Hesabı
									SP subAcc = new SP();
									subAcc
											.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
									subAcc.put("subAccCode", "HACZ");
									subAcc = ServiceExecuter.execute(subAcc);
									subAccCode = null;
									if (!subAcc.isEmpty()) {
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP", "HACZ");
									}

									// Saklamcı Üye
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_ARACI_KURUM", mbrId);
									// Saklamacı Hesap
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_HESAP_NO", accNo);
									// Alt Hesap Öncelik
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_ALT_HESAP_ONCELIK", subAcc.getAsString("subAccPriority"));
									// Ortaklık Yüzdesi
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_PARTNER_PCT", partnerPct);

									outSp.put("MKK_HC_TABLO", size, "MKK_HC_JOINT_ACC", jointAcc);

									SP addDef = new SP();
									addDef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
									addDef.put("ADD_DEF_OID", subTemp.get("TABLE", k, "MKK_HC_ADD_DEF_OID").toString());
									addDef = ServiceExecuter.execute(addDef);
									// Ek Tanım;
									if (!addDef.isEmpty())
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_EK_TANIM", addDef.get("ADD_DEF_CODE").toString());

									SP isinMic = new SP();
									isinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									isinMic.put("ISIN_MIC_OID", subTemp.get("TABLE", k, "MKK_HC_ISIN_MIC_OID").toString());
									isinMic = ServiceExecuter.execute(isinMic);
									if (!isinMic.isEmpty()) {
										// MIC
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_MIC", isinMic.get("MIC").toString());
										// ISIN
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_ISIN", isinMic.get("ISIN").toString());
										// KIYMET TURU Önceliği
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_DET_CLASS_CODE_PRIORITY",
												findSecTypePriority(isinMic.get("MIC_OID").toString(), isinMic.get("DET_CLASS_CODE").toString()));
									}

									SP price = new SP();
									price.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
									price.put("ISIN_MIC_OID", subTemp.get("TABLE", k, "MKK_HC_ISIN_MIC_OID").toString());
									price = ServiceExecuter.execute(price);
									if (!price.isEmpty()) {
										// TL DEGERI
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_SEC_PRICE", price.getAsString("SECURITY_PRICE"));
										if (findDistressPriceType().equals("SK"))
											outSp.put("MKK_HC_TABLO", size, "MKK_HC_TL", new BigDecimal(price.getAsString("SECURITY_PRICE"))
													.multiply(subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toBigDecimal()));
										else
											outSp.put("MKK_HC_TABLO", size, "MKK_HC_TL", new BigDecimal(price.getAsString("WEIGTED_PRICE"))
													.multiply(subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toBigDecimal()));
									}
									else {
										MkkLogger.log(MkkLevel.INFO, "Haciz için " + subTemp.get("TABLE", k, "MKK_HC_ISIN_MIC_OID").toString()
												+ " kıymetinin fiyatı sorgulanmakta.");
										throw new KSPException(ErrorConstants.GE053_errorCode,
												"Bazı kıymetler için kıymet fiyatı tanımlı olmadığından işlem çalıştırılamıyor.");
									}

									// ADET
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_BAKIYE", subTemp.get("TABLE", k, "MKK_HC_AMOUNT").toString());
									if (subTemp.existsKey("TABLE", k, "MKK_HC_PL_LIST_OID"))
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_RT_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_PL_LIST_OID"));

									outSp.put("MKK_HC_TABLO", size, "MKK_HC_DIST_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID"));
									SP dlSp = findHcListByOid(new SP().put("MKK_HC_LIST_OID", subTemp.getAsString("TABLE", k, "MKK_HC_LIST_OID")));
									if (!dlSp.getAsString("MKK_HC_REFERENCE_NO").equals("")) {
										outSp.put("MKK_HC_TABLO", size, "MKK_HC_DIST_INFO_COUNT", String.valueOf(
												DistressUtil.findRefRelatedDistInfos(dlSp.get("MKK_HC_REFERENCE_NO").toBigDecimal()).size()));
									}
									outSp.put("MKK_HC_TABLO", size, "MKK_HC_REG_NO", invRegNo);
									size++;
								}
							} // end of for
						} // end of if HC

					} // end of for
				}
			} // end of for using index a

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_HC_FIND_ACC_RELATED_DISTRESS <br>
	 * <b>Amac: </b>Verilmiş hesap ile ilgili haciz kayıtlarını vermek için yazılmış bir servistir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_HC_ACC_OID, ADD_DEF_CODE_OID(seçimlik), ISIN_MIC_OID(seçimlik) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>TABLE</b>: MKK_HC_PL_LIST_OID, MKK_HC_LIST_OID, MKK_HC_ISIN_MIC_OID, MKK_HC_ADD_DEF_OID, MKK_HC_AMOUNT, MKK_HC_INV_OID
	 * </ul>
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS)
	public SP findAccountRelatedDistress(SP inSp) throws KSPException {
		SP outSp = new SP();
		Query<?> query = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String accOid = inSp.getAsString("MKK_HC_ACC_OID");
			String addDefCodeOid = inSp.existsKey("ADD_DEF_CODE_OID") ? inSp
					.get("ADD_DEF_CODE_OID").toString() : "";
			String isinMicOid = inSp.existsKey("ISIN_MIC_OID") ? inSp.get(
					"ISIN_MIC_OID").toString() : "";

			query = session.createQuery("select disList from DistressList disList where "
					+ "disList.fromCsdAccIdOid=:fromCsdAccIdOid and  disList.plListOid is null");
			query.setParameter("fromCsdAccIdOid", accOid);
			List list = query.list();

			int size = 0;
			DistressList disList = null;
			for (int i = 0; i < list.size(); i++) {
				disList = (DistressList) list.get(i);
				query = session.createQuery("select bal from DistressBalance bal "
						+ "where bal.distListOid=:distListOid "
						+ "and bal.isinsMicOid like :isinsMicoid "
						+ "and bal.secAddDefOid like :secAddDefOid");

				query.setParameter("distListOid", disList.getObjid());
				query.setParameter("isinsMicoid", isinMicOid + "%");
				query.setParameter("secAddDefOid", addDefCodeOid + "%");
				List listNext = query.list();
				DistressBalance disBal = null;
				for (int j = 0; j < listNext.size(); j++) {
					disBal = (DistressBalance) listNext.get(j);
					if (disList.getPlListOid() != null)
						outSp.put("TABLE", size, "MKK_HC_PL_LIST_OID", disList
								.getPlListOid());
					outSp.put("TABLE", size, "MKK_HC_LIST_OID", disBal
							.getDistListOid());
					outSp.put("TABLE", size, "MKK_HC_ISIN_MIC_OID", disBal
							.getIsinsMicOid());
					outSp.put("TABLE", size, "MKK_HC_ADD_DEF_OID", disBal
							.getSecAddDefOid());
					outSp.put("TABLE", size, "MKK_HC_AMOUNT", disBal
							.getAmount().toString());
					outSp.put("TABLE", size, "MKK_HC_INV_OID", disList
							.getInvRegNoOid());
					size++;
					HibernateUtil.evict(disBal);
				}
				HibernateUtil.evict(disList);
			}

			// Rehin/Teminattan Haciz Edilen Bilgiler

			query = session.createQuery("select disList from DistressList disList, PlList plList "
					+ "where disList.plListOid = plList.objid and "
					+ "plList.accountBySdrAccIdOid = :accOid ");
			query.setParameter("accOid", accOid);
			list = query.list();

			for (int i = 0; i < list.size(); i++) {
				MkkLogger.log(MkkLevel.INFO, "list(" + i + " started");
				disList = (DistressList) list.get(i);
				query = session.createQuery("select bal from DistressBalance bal "
						+ "where bal.distListOid=:distListOid "
						+ "and bal.isinsMicOid like :isinsMicoid "
						+ "and bal.secAddDefOid like :secAddDefOid");
				query.setParameter("distListOid", disList.getObjid());
				query.setParameter("isinsMicoid", isinMicOid + "%");
				query.setParameter("secAddDefOid", addDefCodeOid + "%");
				List listNext = query.list();
				DistressBalance disBal = null;
				for (int j = 0; j < listNext.size(); j++) {
					disBal = (DistressBalance) listNext.get(j);

					outSp.put("TABLE", size, "MKK_HC_PL_LIST_OID", disList
							.getPlListOid());
					outSp.put("TABLE", size, "MKK_HC_LIST_OID", disBal
							.getDistListOid());
					outSp.put("TABLE", size, "MKK_HC_ISIN_MIC_OID", disBal
							.getIsinsMicOid());
					outSp.put("TABLE", size, "MKK_HC_ADD_DEF_OID", disBal
							.getSecAddDefOid());
					outSp.put("TABLE", size, "MKK_HC_AMOUNT", disBal
							.getAmount().toString());
					outSp.put("TABLE", size, "MKK_HC_INV_OID", disList
							.getInvRegNoOid());
					size++;
					HibernateUtil.evict(disBal);
				}
				HibernateUtil.evict(disList);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			MkkLogger.log(MkkLevel.INFO, "findAccountRelatedDistress finished");

		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_HC_INSERT_HC_TRANSACTION <br>
	 * <b>Amac: </b>Haciz hareket tablosuna giriş kaydı yaratır. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_HC_LIST_OID, MKK_HC_ISIN_MIC_OID, MKK_HC_OLD_ISIN_MIC_OID(seçimlik), MKK_HC_OLD_HC_LIST_OID(seçimlik),<br>
	 * MKK_HC_ADD_DEF_CODE_OID, MKK_HC_AMOUNT, MKK_HC_REASON <br>
	 * <b>Output:</b>-
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_INSERT_HC_TRANSACTION)
	public SP insertHcTransaction(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			SP tempSp = new SP();
			String oldIsinMicOid = "";
			String oldHcListOid = "";
			String oldAddDefCodeOid = "";

			String hcListOid = inSp.getAsString("MKK_HC_LIST_OID");
			String isinMicOid = inSp.getAsString("MKK_HC_ISIN_MIC_OID");
			oldIsinMicOid = inSp.existsKey("MKK_HC_OLD_ISIN_MIC_OID") ? inSp.get("MKK_HC_OLD_ISIN_MIC_OID").toString() : "";
			oldHcListOid = inSp.existsKey("MKK_HC_OLD_HC_LIST_OID") ? inSp.get("MKK_HC_OLD_HC_LIST_OID").toString() : "";
			oldAddDefCodeOid = inSp.existsKey("MKK_HC_OLD_ADD_DEF_CODE_OID") ? inSp.get("MKK_HC_OLD_ADD_DEF_CODE_OID").toString() : "";
			String addDefCodeOid = inSp.getAsString("MKK_HC_ADD_DEF_CODE_OID");
			String amount = inSp.getAsString("MKK_HC_AMOUNT");
			String transReason = inSp.getAsString("MKK_HC_REASON");
			String instOid = inSp.existsKey("MKK_INST_OID") ? inSp.getAsString("MKK_INST_OID") : "";

			MkkLogger.log(MkkLevel.INFO, "DIST_LIST_OID : " + hcListOid + " ISIN_MIC_OID : " + isinMicOid + " ADD_DEF_CODE_OID : " + addDefCodeOid
					+ " AMOUNT : " + amount + " INSTRUCTION : " + instOid + " parametreleri ile MKK_HC_INSERT_HC_TRANSACTION servisi cagrilmistir.");

			String type = null;

			if (inSp.existsKey("TYPE"))
				type = inSp.getAsString("TYPE");

			if (type != null) {
				DistressBalance disBal = null;
				tempSp.put("MKK_HC_LIST_OID", hcListOid);
				tempSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
				tempSp.put("MKK_HC_SEC_ADD_DEF_OID", addDefCodeOid);

				disBal = DistressUtil.findDistBalanceExist(tempSp);

				if (disBal != null) {
					// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
					int retryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("DIST_BALANCE_LOCK_RETRY_COUNT", "10"));
					EntityUtil.lockObjectWithRetry(disBal, retryCount);

					disBal.setAmount(disBal.getAmount().add(new BigDecimal(amount)));
					session.update(disBal);
					session.flush();

					MkkLogger.log(MkkLevel.INFO,
							"DIST_LIST_OID : " + hcListOid + " ISIN_MIC_OID : " + isinMicOid + " ADD_DEF_CODE_OID : " + addDefCodeOid + " AMOUNT : "
									+ amount + " INSTRUCTION : " + instOid + " parametreleri ile MKK_HC_INSERT_HC_TRANSACTION servisi cagrilmis."
									+ " DIST_BALANCE_OID : " + disBal.getObjid() + " guncellenmistir.");

				}
				else {
					disBal = new DistressBalance();
					disBal.setAmount(new BigDecimal(amount));
					disBal.setDistListOid(hcListOid);
					disBal.setIsinsMicOid(isinMicOid);
					disBal.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					disBal.setSecAddDefOid(addDefCodeOid);

					session.save(disBal);
					session.flush();
				}

				HibernateUtil.evict(disBal);
			}

			Query<?> query = null;

			query = session
					.createQuery("select distinct trans.relatedRefOid, trans.transDate from DistressTransactions trans "
							+ "where trans.distListOid=:hcListOid "
							+ "and trans.isinMicOid=:isinMicOid "
							+ "and trans.secAddDefOid=:secAddDefOid "
							+ "and trans.opStat='ON' "
							+ "and trans.relatedRefOid is not null "
							+ "order by trans.transDate desc ");
			if (StringUtils.isNotBlank(oldHcListOid))
				query.setParameter("hcListOid", oldHcListOid);
			else
				query.setParameter("hcListOid", hcListOid);

			if (StringUtils.isNotBlank(oldIsinMicOid))
				query.setParameter("isinMicOid", oldIsinMicOid);
			else
				query.setParameter("isinMicOid", isinMicOid);
			if (StringUtils.isNotBlank(oldAddDefCodeOid))
				query.setParameter("secAddDefOid", oldAddDefCodeOid);
			else
				query.setParameter("secAddDefOid", addDefCodeOid);

			List list = query.list();
			String relatedRefOid = null;
			DistressInformation firstRec = new DistressInformation();
			DistressInformation distInfo = new DistressInformation();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);
					firstRec = getDistInfoByOid(row[0].toString());
					if (firstRec != null)
						break;
				}

				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);
					distInfo = getDistInfoByOid(row[0].toString());
					if (distInfo != null)
						if (!(distInfo.getDistRemovalFlag() != null
								&& !distInfo.getDistRemovalFlag().equals("") && distInfo
										.getDistRemovalFlag().equals("T"))) {
							relatedRefOid = distInfo.getObjid();
							break;
						}
					HibernateUtil.evict(distInfo);
				}
				if (relatedRefOid == null)
					if (firstRec != null)
						relatedRefOid = firstRec.getObjid();
					else
						relatedRefOid = "";
			}
			else // HK durumu olabilir.
			{
				query = session.createQuery("select distinct trans.relatedRefOid, trans.transDate "
						+ "from DistressTransactions trans, "
						+ "DistressList list "
						+ "where trans.distListOid=list.objid "
						+ "and trans.isinMicOid=:isinMicOid "
						+ "and trans.secAddDefOid=:secAddDefOid "
						+ "and trans.opStat='ON' "
						+ "and trans.relatedRefOid is not null "
						+ "order by trans.transDate desc ");

				if (StringUtils.isNotBlank(oldIsinMicOid)) // hak
					query.setParameter("isinMicOid", oldIsinMicOid);
				else
					query.setParameter("isinMicOid", isinMicOid);
				if (StringUtils.isNotBlank(oldAddDefCodeOid)) // hak
					query.setParameter("secAddDefOid", oldAddDefCodeOid);
				else
					query.setParameter("secAddDefOid", addDefCodeOid);

				list = query.list();
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						Object[] row = (Object[]) list.get(i);
						firstRec = getDistInfoByOid(row[0].toString());
						if (firstRec != null)
							break;
					}

					for (int i = 0; i < list.size(); i++) {
						Object[] row = (Object[]) list.get(i);
						distInfo = getDistInfoByOid(row[0].toString());
						if (distInfo != null)
							if (!(distInfo.getDistRemovalFlag() != null
									&& !distInfo.getDistRemovalFlag()
											.equals("")
									&& distInfo
											.getDistRemovalFlag().equals("T"))) {
								relatedRefOid = distInfo.getObjid();
								break;
							}
						HibernateUtil.evict(distInfo);
					}

					if (relatedRefOid == null)
						if (firstRec != null)
							relatedRefOid = firstRec.getObjid();
						else
							relatedRefOid = "";
				}
			}

			HibernateUtil.evict(firstRec);
			HibernateUtil.evict(distInfo);

			DistressTransactions disTrans = new DistressTransactions();
			disTrans.setAmount(new BigDecimal(amount));
			disTrans.setDistListOid(hcListOid);
			disTrans.setExecAmount(new BigDecimal(amount));
			disTrans.setIsinMicOid(isinMicOid);
			disTrans.setOpStat("ON");
			disTrans.setOpType("G");
			disTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			disTrans.setSecAddDefOid(addDefCodeOid);
			disTrans.setTransReason(transReason);
			disTrans.setRelatedRefOid(relatedRefOid);
			disTrans.setInstOid(instOid);
			disTrans.setTransDate(new MKKDateTime().getDateTime());

			session.save(disTrans);
			session.flush();

			HibernateUtil.evict(disTrans);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method

	/**
	 * <b>Servis adi: </b>MKK_HC_EXIT_HC_TRANSACTION <br>
	 * <b>Amac: </b>Haciz hareket tablosuna çıkış kaydı yaratır. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_HC_LIST_OID, MKK_HC_ISIN_MIC_OID, MKK_HC_ADD_DEF_CODE_OID, MKK_HC_AMOUNT, MKK_HC_REASON <br>
	 * <b>Output:</b>-
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION)
	public SP exitHcTransaction(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			SP tempSp = new SP();

			session = HibernateUtil.getSession();
			String hcListOid = inSp.getAsString("MKK_HC_LIST_OID");
			String isinMicOid = inSp.getAsString("MKK_HC_ISIN_MIC_OID");
			String addDefCodeOid = inSp.getAsString("MKK_HC_ADD_DEF_CODE_OID");
			String amount = inSp.existsKey("MKK_HC_AMOUNT") ? inSp.get("MKK_HC_AMOUNT").toString() : null;
			String totalAmount = inSp.existsKey("TOTAL_AMOUNT") ? inSp.get("TOTAL_AMOUNT").toString() : null;

			String transReason = inSp.getAsString("MKK_HC_REASON");
			String instOid = inSp.existsKey("MKK_INST_OID") ? inSp.getAsString("MKK_INST_OID") : "";

			MkkLogger.log(MkkLevel.INFO, "DIST_LIST_OID : " + hcListOid + " ISIN_MIC_OID : " + isinMicOid + " ADD_DEF_CODE_OID : " + addDefCodeOid
					+ " AMOUNT : " + amount + " INSTRUCTION : " + instOid + " parametreleri ile MKK_HC_EXIT_HC_TRANSACTION servisi cagrilmistir.");

			DistressBalance disBal = null;
			tempSp.put("MKK_HC_LIST_OID", hcListOid);
			tempSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
			tempSp.put("MKK_HC_SEC_ADD_DEF_OID", addDefCodeOid);

			disBal = findDistBalanceExist(tempSp);

			Query<?> query = null;

			query = session.createQuery("select distinct trans from DistressTransactions trans "
					+ "where trans.distListOid=:hcListOid "
					+ "and trans.isinMicOid=:isinMicOid "
					+ "and trans.secAddDefOid=:secAddDefOid "
					+ "and trans.opStat='ON' "
					+ "order by trans.transDate desc ");

			query.setParameter("hcListOid", hcListOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("secAddDefOid", addDefCodeOid);

			List list = query.list();
			DistressTransactions distTrans = null;
			String relatedRefOid = null;
			DistressInformation firstRec = new DistressInformation();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					distTrans = (DistressTransactions) list.get(i);
					firstRec = getDistInfoByOid(distTrans.getRelatedRefOid());
					if (firstRec != null)
						break;
				}
				DistressInformation distInfo = new DistressInformation();
				for (int i = 0; i < list.size(); i++) {
					distTrans = (DistressTransactions) list.get(i);
					distInfo = getDistInfoByOid(distTrans.getRelatedRefOid());
					if (distInfo != null)
						if (!(distInfo.getDistRemovalFlag() != null
								&& !distInfo.getDistRemovalFlag().equals("") && distInfo
										.getDistRemovalFlag().equals("T"))) {
							relatedRefOid = distInfo.getObjid();
							break;
						}
				}
				if (relatedRefOid == null)
					if (firstRec != null)
						relatedRefOid = firstRec.getObjid();
					else
						relatedRefOid = "";
			}
			else // HK durumu olabilir.
			{
				query = session.createQuery("select distinct trans "
						+ "from DistressTransactions trans, "
						+ "DistressList list where trans.distListOid=list.objid "
						+ "and trans.isinMicOid=:isinMicOid "
						+ "and trans.secAddDefOid=:secAddDefOid "
						+ "and trans.opStat='ON'"
						+ "order by trans.transDate desc ");

				query.setParameter("isinMicOid", isinMicOid);
				query.setParameter("secAddDefOid", addDefCodeOid);

				list = query.list();
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						firstRec = getDistInfoByOid(((DistressTransactions) list
								.get(i)).getRelatedRefOid());
						if (firstRec != null)
							break;
					}
					DistressInformation distInfo = new DistressInformation();
					for (int i = 0; i < list.size(); i++) {
						distInfo = getDistInfoByOid(((DistressTransactions) list
								.get(i)).getRelatedRefOid());
						if (distInfo != null)
							if (!(distInfo.getDistRemovalFlag() != null
									&& !distInfo.getDistRemovalFlag()
											.equals("")
									&& distInfo
											.getDistRemovalFlag().equals("T"))) {
								relatedRefOid = distInfo.getObjid();
								break;
							}
					}
					if (relatedRefOid == null)
						if (firstRec != null)
							relatedRefOid = firstRec.getObjid();
						else
							relatedRefOid = "";
				}
				else {
					query = session
							.createQuery("select distinct trans from DistressTransactions trans "
									+ "where trans.distListOid=:hcListOid "
									+ "order by trans.transDate desc ");
					query.setParameter("hcListOid", hcListOid);
					list = query.list();

					if (!list.isEmpty()) {
						for (int i = 0; i < list.size(); i++) {
							distTrans = (DistressTransactions) list.get(i);
							firstRec = getDistInfoByOid(distTrans
									.getRelatedRefOid());
							if (firstRec != null)
								break;
						}
						DistressInformation distInfo = new DistressInformation();
						for (int i = 0; i < list.size(); i++) {
							distTrans = (DistressTransactions) list.get(i);
							distInfo = getDistInfoByOid(distTrans
									.getRelatedRefOid());
							if (distInfo != null)
								if (!(distInfo.getDistRemovalFlag() != null
										&& !distInfo.getDistRemovalFlag()
												.equals("")
										&& distInfo
												.getDistRemovalFlag().equals("T"))) {
									relatedRefOid = distInfo.getObjid();
									break;
								}
						}
						if (relatedRefOid == null)
							if (firstRec != null)
								relatedRefOid = firstRec.getObjid();
							else
								relatedRefOid = "";
					}
				}
			}

			DistressTransactions disTrans = new DistressTransactions();
			if (totalAmount != null && disBal != null)
				disTrans.setAmount(disBal.getAmount());
			else if (totalAmount != null && disBal == null)
				disTrans.setAmount(new BigDecimal(totalAmount));
			else
				disTrans.setAmount(new BigDecimal(amount));
			disTrans.setDistListOid(hcListOid);
			if (totalAmount != null && disBal != null)
				disTrans.setExecAmount(disBal.getAmount());
			else if (totalAmount != null && disBal == null)
				disTrans.setExecAmount(new BigDecimal(totalAmount));
			else
				disTrans.setExecAmount(new BigDecimal(amount));
			disTrans.setIsinMicOid(isinMicOid);
			disTrans.setOpStat("ON");
			disTrans.setOpType("C");
			disTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			disTrans.setSecAddDefOid(addDefCodeOid);
			disTrans.setTransReason(transReason);
			disTrans.setRelatedRefOid(relatedRefOid);
			disTrans.setInstOid(instOid);
			disTrans.setTransDate(new MKKDateTime().getDateTime());

			session.save(disTrans);
			session.flush();
			HibernateUtil.evict(disTrans);

			if (disBal != null) {
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					HibernateUtil.evict(disBal);
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disBal);
					session.refresh(disBal);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (totalAmount != null)
					disBal.setAmount(new BigDecimal(0));
				else
					disBal.setAmount(disBal.getAmount().subtract(new BigDecimal(amount)));
				session.update(disBal);
				session.flush();
				HibernateUtil.evict(disBal);

				MkkLogger.log(MkkLevel.INFO,
						"DIST_LIST_OID : " + hcListOid + " ISIN_MIC_OID : " + isinMicOid + " ADD_DEF_CODE_OID : " + addDefCodeOid + " AMOUNT : "
								+ amount + " INSTRUCTION : " + instOid + " parametreleri ile MKK_HC_EXIT_HC_TRANSACTION servisi cagrilmis."
								+ " DIST_BALANCE_OID : " + disBal.getObjid() + " guncellenmistir.");

			}
			else {
				MkkLogger.log(MkkLevel.INFO,
						"DIST_LIST_OID : " + hcListOid + " ISIN_MIC_OID : " + isinMicOid + " ADD_DEF_CODE_OID : " + addDefCodeOid + " AMOUNT : "
								+ amount + " INSTRUCTION : " + instOid + " parametreleri ile MKK_HC_EXIT_HC_TRANSACTION servisi cagrilmis."
								+ " DIST_BALANCE guncellenmemistir.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method

	/**
	 * <b>Servis adi: </b>MKK_HC_FIND_HC_LIST_BY_OID <br>
	 * <b>Amac: </b>Haciz listesi detay bilgilerini vermek için yazılmış bir servistir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MKK_HC_LIST_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MKK_HC_FROM_MBR_OID, MKK_HC_ACC_OID, MKK_HC_SUB_ACC_OID, MKK_HC_PL_LIST_OID
	 * </ul>
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_FIND_HC_LIST_BY_OID)
	public static SP findHcListByOid(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			boolean isSourceNeeded = inSp.existsKey("SOURCE_NEEDED") ? inSp
					.get("SOURCE_NEEDED").toBoolean() : false;
			session = HibernateUtil.getSession();
			String hcListOid = isSourceNeeded ? DistressUtil
					.findSourceDistressList(inSp.getAsString("MKK_HC_LIST_OID"))
					.getObjid()
					: inSp.getAsString("MKK_HC_LIST_OID");

			Query<?> query = session.createQuery("select disList from DistressList disList "
					+ "where " + "disList.objid=:objid");

			query.setParameter("objid", hcListOid);
			List list = query.list();
			DistressList disList = null;
			if (!list.isEmpty()) {
				disList = (DistressList) list.get(0);

				outSp.put("MKK_HC_FROM_MBR_OID", disList.getFromMbrIdOid());
				outSp.put("MKK_HC_ACC_OID", disList.getFromCsdAccIdOid());
				outSp.put("MKK_HC_SUB_ACC_OID", disList.getFromSubAccIdOid());
				outSp.put("MKK_HC_PL_LIST_OID", disList.getPlListOid());
				outSp.put("MKK_HC_INV_REG_NO_OID", disList.getInvRegNoOid());
				outSp.put("MKK_HC_REFERENCE_NO",
						disList.getReferenceNo() != null ? disList
								.getReferenceNo().toString() : "");
				HibernateUtil.evict(disList);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method

	/**
	 * Kıymet türü önceliği dönmek için yazılmıştır bir fonksiyondur
	 * 
	 * @author gerdogdu
	 * @param java.lang.String
	 * @return java.lang.String
	 * @throws KSPException
	 */
	private static String findSecTypePriority(String micOid, String detClassCode)
			throws KSPException {
		String distPrio = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			MkkLogger.log(MkkLevel.INFO,
					"Method findSecTypePriority : " + " securityType : " + detClassCode + " micoid : " + micOid);

			Query<?> query = session.createQuery("select secPar.distressPriority "
					+ "from SecurityPriorityParams secPar, SecType st "
					+ "where secPar.securityTypeOid = st.objid "
					+ "and st.secTypeCode = :securityType "
					+ "and secPar.micOid = :micOid");

			query.setParameter("securityType", detClassCode);
			query.setParameter("micOid", micOid);
			if (!query.list().isEmpty())
				distPrio = query.list().get(0).toString();
			else
				throw new KSPException(ErrorConstants.M089_errorCode, "SEC_PRIORITY_PARAMS tablosunda kayıt bulunamadı.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return distPrio;
	}

	/**
	 * Haciz parametre bilgilerinden TL fiyat tipini döner.
	 * 
	 * @author gerdogdu
	 * @param
	 * @return java.lang.String
	 * @throws KSPException
	 */
	private static String findDistressPriceType() throws KSPException {
		String distPrio = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select distPar.secPriceType "
					+ "from DistressParams as distPar");

			distPrio = query.list().get(0).toString();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return distPrio;

	}

	/**
	 * <b>Servis adi: </b>MKK_HC_IS_ENDEKS_PRI_PARAM_EXIST <br>
	 * <b>Amac: </b>Endeks önceliğini kontrol etmek için yazılmış bir servstir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MIC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>RESULT
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_IS_ENDEKS_PRI_PARAM_EXIST)
	public SP isEndeksPriorityParamsExist(SP sp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		Iterator it = null;

		try {

			session = HibernateUtil.getSession();
			String mic = sp.getAsString("MIC");
			Query<?> query = session
					.createQuery("select endeksPrio.objid from EndeksPriorityParams as endeksPrio, Mic as mic "
							+ "where endeksPrio.micOid=mic.objid and mic.mic=:micCode ");

			query.setParameter("micCode", mic);

			it = query.iterate();

			if (it.hasNext())
				outSp.put("RESULT", true);

			else
				outSp.put("RESULT", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			HibernateUtil.closeIterator(it);

		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_HC_IS_SEC_PRI_PARAM_EXIST <br>
	 * <b>Amac: </b>Kıymet önceliğini kontrol etmek için yazılmış bir servistir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MIC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>RESULT
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_HC_IS_SEC_PRI_PARAM_EXIST)
	public SP isSecPriorityParamsExist(SP sp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		Iterator it = null;

		try {

			session = HibernateUtil.getSession();
			String mic = sp.getAsString("MIC");
			Query<?> query = session
					.createQuery("select secPriority.objid from SecurityPriorityParams as secPriority, Mic as mic "
							+ "where secPriority.micOid=mic.objid and mic.mic=:micCode ");

			query.setParameter("micCode", mic);

			it = query.iterate();

			if (it.hasNext())
				outSp.put("RESULT", true);

			else
				outSp.put("RESULT", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_INST_DISTBALANCE_BY_REG_NO <br>
	 * <b>Amac: </b>Yatırımcı sicil numarasına göre haciz bakiye bilgilerini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>BALANCE</b>: MIC, MIC_OBJID, ISIN, ISIN_OBJID, ADD_DEF_CODE, ADD_DEF_CODE_OBJID, SUB_ACC_CODE, MBR_ID, MBR_OBJID, ACC_NO, ACC_OBJID, DIST_LIST_OID, DIST_BALANCE_OID, ISIN_MIC_OBJID,
	 * BALANCE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_DISTBALANCE_BY_REG_NO)
	public SP getDistBalanceByRegNo(SP spin) throws KSPException {
		// Inputs REGISTRY_NO
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select sec.mic.mic,"
							+ " sec.mic.objid,"
							+ " sec.isin.isin, "
							+ " sec.isin.objid, "
							+ " add.addDefCode,"
							+ " add.objid,"
							+ " sub.subAccCode,"
							+ " sub.objid,"
							+ " aim.memberByMbrIdOid.mbrId,"
							+ " aim.memberByMbrIdOid.objid,"
							+ " aim.mbrAccNo,"
							+ " dl.fromCsdAccIdOid,"
							+ " db.distListOid,"
							+ " db.objid,"
							+ " sec.objid, "
							+ " sum(db.amount) "
							+ " from AccsInMbr aim, "
							+ " DistressList dl,"
							+ " DistressBalance db,"
							+ " SubAccount sub,"
							+ " SecAdditionalDef add,"
							+ " IsinsMic sec, "
							+ " AccountIdentity acId "
							+ " where aim.account.objid=dl.fromCsdAccIdOid "
							+ " and dl.fromSubAccIdOid=sub.objid "
							+ " and db.secAddDefOid=add.objid "
							+ " and db.isinsMicOid=sec.objid "
							+ " and acId.account.objid=dl.fromCsdAccIdOid "
							+ " and dl.objid=db.distListOid "
							+ " and dl.plListOid is null "
							+ " and acId.investor.registryNo=:registryNo "
							+ " group by sec.mic.mic,sec.mic.objid,"
							+ " sec.isin.isin,sec.isin.objid,"
							+ " add.addDefCode,add.objid,sub.subAccCode,sub.objid,aim.memberByMbrIdOid.mbrId,"
							+ " aim.memberByMbrIdOid.objid,aim.mbrAccNo,dl.fromCsdAccIdOid,db.distListOid, db.objid, sec.objid ");

			query.setParameter("registryNo", spin.get("REGISTRY_NO").toInteger());

			List list = query.list();

			Query<?> query2 = session
					.createQuery("select sec.mic.mic,"
							+ " sec.mic.objid,"
							+ " sec.isin.isin, "
							+ " sec.isin.objid, "
							+ " add.addDefCode,"
							+ " add.objid,"
							+ " sub.subAccCode,"
							+ " sub.objid,"
							+ " aim.memberByMbrIdOid.mbrId,"
							+ " aim.memberByMbrIdOid.objid,"
							+ " aim.mbrAccNo,"
							+ " aim.account.objid,"
							+ " db.distListOid,"
							+ " db.objid,"
							+ " sec.objid, "
							+ " sum(db.amount) "
							+ " from AccsInMbr aim, "
							+ " DistressList dl,"
							+ " DistressBalance db,"
							+ " PlList pl,"
							+ " SubAccount sub,"
							+ " SecAdditionalDef add,"
							+ " IsinsMic sec, "
							+ " AccountIdentity acId "
							+ " where aim.account.objid=acId.account.objid "
							+ " and dl.fromSubAccIdOid=sub.objid "
							+ " and db.secAddDefOid=add.objid "
							+ " and db.isinsMicOid=sec.objid "
							+ " and acId.account.objid=pl.accountBySdrAccIdOid "
							+ " and dl.objid=db.distListOid "
							+ " and dl.plListOid = pl.objid "
							+ " and acId.investor.registryNo=:registryNo "
							+ " group by sec.mic.mic,sec.mic.objid,"
							+ " sec.isin.isin,sec.isin.objid,"
							+ " add.addDefCode,add.objid,sub.subAccCode,sub.objid,aim.memberByMbrIdOid.mbrId,"
							+ " aim.memberByMbrIdOid.objid,aim.mbrAccNo,aim.account.objid,db.distListOid, db.objid, sec.objid ");

			query2.setParameter("registryNo", spin.get("REGISTRY_NO").toInteger());

			List list2 = query2.list();

			for (int j = 0; j < list2.size(); j++) {
				list.add(list2.get(j));
			}

			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);

				spout.put("BALANCE", i, "MIC", row[0].toString());
				spout.put("BALANCE", i, "MIC_OBJID", row[1].toString());
				spout.put("BALANCE", i, "ISIN", row[2].toString());
				spout.put("BALANCE", i, "ISIN_OBJID", row[3].toString());
				spout.put("BALANCE", i, "ADD_DEF_CODE", row[4].toString());
				spout
						.put("BALANCE", i, "ADD_DEF_CODE_OBJID", row[5]
								.toString());
				spout.put("BALANCE", i, "SUB_ACC_CODE", row[6].toString());
				spout
						.put("BALANCE", i, "SUB_ACC_CODE_OBJID", row[7]
								.toString());
				spout.put("BALANCE", i, "MBR_ID", row[8].toString());
				spout.put("BALANCE", i, "MBR_OBJID", row[9].toString());
				spout.put("BALANCE", i, "ACC_NO", row[10].toString());
				spout.put("BALANCE", i, "ACC_OBJID", row[11].toString());
				spout.put("BALANCE", i, "DIST_LIST_OID", row[12].toString());
				spout.put("BALANCE", i, "DIST_BALANCE_OID", row[13].toString());
				spout.put("BALANCE", i, "ISIN_MIC_OBJID", row[14].toString());
				spout.put("BALANCE", i, "BALANCE", row[15].toString());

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
	 * <b>Servis adi: </b>MKK_INST_DISTBALANCE_BY_BAN_REFNO <br>
	 * <b>Amac: </b>Yasak Referans Numarasına göre haciz bakiye bilgilerini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>BAN_REF_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>BALANCE</b>: ADD_DEF_CODE, ADD_DEF_CODE_OBJID, DIST_LIST_OID, ISIN_MIC_OBJID, BALANCE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_DISTBALANCE_BY_BAN_REFNO)
	public SP getBalanceByBanRefNo(SP spin) throws KSPException {
		// Inputs BAN_REF_NO
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select add.addDefCode, add.objid, bal.distListOid, bal.isinsMicOid, bal.amount "
							+ " from DistressBalance bal, DistressList lst, SecAdditionalDef add "
							+ " where bal.secAddDefOid=add.objid "
							+ " and bal.secAddDefOid =:addDefCodeOid "
							+ " and bal.isinsMicOid=:isinMicOid "
							+ " and bal.distListOid = lst.objid "
							+ " and lst.fromCsdAccIdOid =:fromCsdAccIdOid "
							+ " and bal.amount > 0 ");

			query.setParameter("addDefCodeOid", spin.getAsString("ADD_DEF_CODE_OID"));
			query.setParameter("isinMicOid", spin.getAsString("ISIN_MIC_OID"));
			query.setParameter("fromCsdAccIdOid", spin.getAsString("FROM_CSD_ACC_ID_OID"));

			List list = query.list();
			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);
				spout.put("BALANCE", i, "ADD_DEF_CODE", row[0].toString());
				spout
						.put("BALANCE", i, "ADD_DEF_CODE_OBJID", row[1]
								.toString());
				spout.put("BALANCE", i, "DIST_LIST_OID", row[2].toString());
				spout.put("BALANCE", i, "ISIN_MIC_OBJID", row[3].toString());
				spout.put("BALANCE", i, "BALANCE", row[4].toString());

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
	 * @param orderSP
	 * @throws KSPException
	 */
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP orderSP)
			throws KSPException {
		SP message = new SP();
		SP spout = null;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", orderSP.getAsString("USER_CODE"));
			message.put("MSG_TYPE", orderSP.getAsString("MSG_TYPE"));
			message.put("MSG_PURPOSE", orderSP.getAsString("MSG_PURPOSE"));
			// check the SmartCard ....
			if (orderSP.existsKey("MBR_ID_OID")) {
				message.put("MBR_ID_OID", orderSP.getAsString("MBR_ID_OID"));
			}
			else if (orderSP.existsKey("MBR_ID")) {
				message.put("MBR_ID", orderSP.getAsString("MBR_ID"));
			}
			spout = ServiceExecuter.execute(message);
			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode,
						"Mesajı gönderenin ilgili işlem için yetkisi yok");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@MksService(serviceName = MksServiceEnum.MKK_DISTRESS_GET_ENDEKS_PRIORITY_PARAMS_OID)
	public SP getEndeksPriorityParamsOid(SP spIn) throws Exception {
		SP spOut = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select epp "
					+ "from EndeksPriorityParams as epp "
					+ "where epp.endeksCode=:endeksCode");
			query.setParameter("endeksCode", spIn.getAsString("ENDEKS_CODE"));
			Iterator it = query.iterate();

			if (it.hasNext()) {
				EndeksPriorityParams enPP = (EndeksPriorityParams) it.next();
				spOut.put("ENDEKS_PRI_PARAM_OID", enPP.getObjid());
			}
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>MKK_HC_UPDATE_REGISTRY_NO_OID <br>
	 * <b>Amac: </b>DIST_INFOS, DIST_LISTS ve DIST_RMV_INFOS tablolarinda eski sicil için kayitlar varsa; bulunan kayitlarin REGISTRY_NO_OID sahalari Yeni sicilin OID bilgisi ile güncellenir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>OLD_REGISTRY_NO_OID, NEW_REGISTRY_NO_OID <br>
	 * <b>Output:</b>DIST_INFOS içinde OBJID--> update edilen kayitlar, DIST_LISTS içinde OBJID--> update edilen kayitlar, DIST_RMV_INFOS içinde OBJID--> update edilen kayitlar
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_UPDATE_REGISTRY_NO_OID)
	public SP updateRegistryNoOid(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		boolean registryNoExists = false;

		try {
			session = HibernateUtil.getSession();
			String oldRegNoOid = spIn.getAsString("OLD_REGISTRY_NO_OID");
			String newRegNoOid = spIn.getAsString("NEW_REGISTRY_NO_OID");
			boolean update = spIn.get("UPDATE").toBoolean();
			int updateIndex = 0;

			Query<?> query = null;
			DistressInformation distInfo = null;
			DistressRemoveInformation distRmvInfo = null;
			DistressList distList = null;
			DistressOnlineConformity disOnlineConf = null;

			// DIST_INFOS tablosunda belirtilen yeni veya eski RegnoOid altinda
			// durumu IP olmayan kayitlar var mi
			query = session
					.createQuery("select di from DistressInformation di "
							+ "where "
							+ "di.opStat != 'IP' "
							+ "and (di.distressInvOid=:oldRegNoOid or di.distressInvOid=:newRegNoOid) ");
			query.setParameter("oldRegNoOid", oldRegNoOid);
			query.setParameter("newRegNoOid", newRegNoOid);
			if (!query.list().isEmpty())
				registryNoExists = true;

			// DIST_RMV_INFOS tablosunda belirtilen yeni veya eski RegnoOid
			// altinda durumu IP olmayan kayitlar var mi
			query = session
					.createQuery("select dri from DistressRemoveInformation dri "
							+ "where "
							+ "dri.opStat != 'IP' "
							+ "and (dri.invRegNoOid=:oldRegNoOid or dri.invRegNoOid=:newRegNoOid) ");
			query.setParameter("oldRegNoOid", oldRegNoOid);
			query.setParameter("newRegNoOid", newRegNoOid);
			if (!query.list().isEmpty())
				registryNoExists = true;

			if (update && registryNoExists) {
				// Degistirilecek kayitlar listelere atanir
				query = session.createQuery("select di from DistressInformation di "
						+ "where " + "di.distressInvOid=:regNoOid");
				query.setParameter("regNoOid", oldRegNoOid);
				List listDistInfos = query.list();
				query = session
						.createQuery("select dri from DistressRemoveInformation dri "
								+ "where " + "dri.invRegNoOid=:regNoOid");
				query.setParameter("regNoOid", oldRegNoOid);
				List listDistRmvInfos = query.list();
				query = session.createQuery("select dl from DistressList dl " + "where "
						+ "dl.invRegNoOid=:regNoOid");
				query.setParameter("regNoOid", oldRegNoOid);
				List listDistLists = query.list();
				query = session
						.createQuery("select doc from DistressOnlineConformity doc "
								+ "where doc.recStat='A' and "
								+ "doc.invRegNoOid=:regNoOid");
				query.setParameter("regNoOid", oldRegNoOid);
				List listOnlineConf = query.list();

				// DIST_INFOS'taki kayitlar degistirilir
				for (int i = 0; i < listDistInfos.size(); i++) {
					distInfo = (DistressInformation) listDistInfos.get(i);
					spOut.put("DIST_INFOS", updateIndex++, "OBJID", distInfo
							.getObjid());

					// Update edilecek kayıt, birbirini ezme durumunu engellemek
					// için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(distInfo);
						session.refresh(distInfo);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode,
								"Kaydin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					distInfo.setDistressInvOid(newRegNoOid);
					session.update(distInfo);
					session.flush();
				}

				// DIST_RMV_INFOS'taki kayitlar degistirilir
				updateIndex = 0;
				for (int i = 0; i < listDistRmvInfos.size(); i++) {
					distRmvInfo = (DistressRemoveInformation) listDistRmvInfos
							.get(i);
					spOut.put("DIST_RMV_INFOS", updateIndex++, "OBJID",
							distRmvInfo.getObjid());

					// Update edilecek kayıt, birbirini ezme durumunu engellemek
					// için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(distRmvInfo);
						session.refresh(distRmvInfo);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode,
								"Kaydin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					distRmvInfo.setInvRegNoOid(newRegNoOid);
					session.update(distRmvInfo);
					session.flush();
				}

				// DIST_LIST'teki kayitlar degistirilir
				updateIndex = 0;
				for (int i = 0; i < listDistLists.size(); i++) {
					distList = (DistressList) listDistLists.get(i);
					spOut.put("DIST_LISTS", updateIndex++, "OBJID", distList
							.getObjid());

					// Update edilecek kayıt, birbirini ezme durumunu engellemek
					// için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(distList);
						session.refresh(distList);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode,
								"Kaydin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					distList.setInvRegNoOid(newRegNoOid);
					session.update(distList);
					session.flush();
				}

				// DIST_ONLINE_CONFORMITIES 'teki kayitlar degistirilir
				updateIndex = 0;
				for (int i = 0; i < listOnlineConf.size(); i++) {
					disOnlineConf = (DistressOnlineConformity) listOnlineConf
							.get(i);
					spOut.put("DIST_ONLINE_CONF", updateIndex++, "OBJID",
							disOnlineConf.getObjid());

					// Update edilecek kayıt, birbirini ezme durumunu engellemek
					// için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disOnlineConf);
						session.refresh(disOnlineConf);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Kaydin durumu başka bir kullanıcı tarafından değiştirildi.");
					}

					disOnlineConf.setInvRegNoOid(newRegNoOid);
					session.update(disOnlineConf);
					session.flush();
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut.put("EXIST", registryNoExists);
	}

	/**
	 * <b>Servis adi: </b>MKK_HC_GET_DIST_BALANCES_BY_ISIN_MIC <br>
	 * <b>Amac: </b>Girilen Isin ile ilgili haciz bakiyeleri ve konulan hacizlerden herhangi birinin MKK tarafindan konulup konulmadigi bilgisi donulur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN_MIC_OID <br>
	 * <b>Output:</b>TABLE --> DIST_LIST_OID, ISIN,EKTANIM,BAKIYE, FROM_CSD_ACC_ID_OID, FROM_MBR_ID_OID,MKK_HACIZ_FLAG
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_GET_DIST_BALANCES_BY_ISIN_MIC)
	public SP getDistBalancesByIsinMic(SP spIn) throws Exception {
		SP spOut = new SP();
		Session session = null;
		String reference_no;
		try {
			session = HibernateUtil.getSession();
			Query<?> query1 = session
					.createQuery("select "
							+ "dl.objid, "
							+ "db.secAddDefOid, "
							+ "dl.fromMbrIdOid, "
							+ "dl.fromCsdAccIdOid, "
							+ "dl.fromSubAccIdOid, "
							+ "db.amount,dl.referenceNo "
							+ "from DistressList dl, DistressBalance db "
							+ "where db.isinsMicOid=:isinsMicOid "
							+ "and db.distListOid=dl.objid "
							+ "and db.amount<>0 "
							+ "and dl.plListOid is null ");
			query1.setParameter("isinsMicOid", spIn.getAsString("ISIN_MIC_OID"));
			List list1 = query1.list();
			Query<?> query2 = session
					.createQuery("select "
							+ "dl.objid, "
							+ "db.secAddDefOid, "
							+ "pl.memberBySdrMbrIdOid, "
							+ "pl.accountBySdrAccIdOid, "
							+ "pl.sdrSubaccNoOid, "
							+ "db.amount,dl.referenceNo,pl.objid "
							+ "from DistressList dl, DistressBalance db,PlList pl "
							+ "where db.isinsMicOid=:isinsMicOid "
							+ "and db.distListOid=dl.objid "
							+ "and db.amount<>0 "
							+ "and dl.plListOid =pl.objid ");
			query2.setParameter("isinsMicOid", spIn.getAsString("ISIN_MIC_OID"));
			List list2 = query2.list();
			Object obj[] = null;
			int j = 0;

			for (int i = 0; i < list1.size(); i++) {
				obj = (Object[]) list1.get(i);
				spOut.put("TABLE", j, "DIST_LIST_OID", obj[0].toString());
				spOut.put("TABLE", j, "ADD_DEF_CODE_OID", obj[1].toString());
				spOut.put("TABLE", j, "MBR_ID_OID", obj[2].toString());
				spOut.put("TABLE", j, "CSD_ACC_ID_OID", obj[3].toString());
				spOut.put("TABLE", j, "SUB_ACC_OID", obj[4].toString());
				spOut.put("TABLE", j, "BALANCE", obj[5].toString());
				reference_no = obj[6] == null ? "" : obj[6].toString();

				if ("".equals(reference_no) ? getDistInfoRelatedDistressByDisyListOid(obj[0].toString())
						: getDistInfoRelatedDistressByRefNo(reference_no))
					spOut.put("TABLE", j, "MKK_HACIZ_FLAG", true);
				else
					spOut.put("TABLE", j, "MKK_HACIZ_FLAG", false);
				spOut.put("TABLE", j, "PL_LIST_OID", "");
				j++;
			}
			for (int i = 0; i < list2.size(); i++) {
				obj = (Object[]) list2.get(i);
				spOut.put("TABLE", j, "DIST_LIST_OID", obj[0].toString());
				spOut.put("TABLE", j, "ADD_DEF_CODE_OID", obj[1].toString());
				spOut.put("TABLE", j, "MBR_ID_OID", obj[2].toString());
				spOut.put("TABLE", j, "CSD_ACC_ID_OID", obj[3].toString());
				spOut.put("TABLE", j, "SUB_ACC_OID", obj[4].toString());
				spOut.put("TABLE", j, "BALANCE", obj[5].toString());
				reference_no = obj[6] == null ? "" : obj[6].toString();

				if ("".equals(reference_no) ? getDistInfoRelatedDistressByDisyListOid(obj[0].toString())
						: getDistInfoRelatedDistressByRefNo(reference_no))
					spOut.put("TABLE", j, "MKK_HACIZ_FLAG", true);
				else
					spOut.put("TABLE", j, "MKK_HACIZ_FLAG", false);
				spOut.put("TABLE", j, "PL_LIST_OID", obj[7].toString());
				j++;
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
	 * <b>Servis adi: </b>MKK_HC_HAS_DISTRESS_BY_MKK <br>
	 * <b>Amac: </b>Yatirimciya,ilgili dist_list_oid bilgisiyle ilişkili MKK haczi konulup konulmadigini donen servis <br>
	 * servis <br>
	 * <b>Spect: </b>issue:PRT-18341 <br>
	 * <b>Input: </b>DIST_LIST_OID <br>
	 * <b>Output:</b>MKK_DIST_FLAG
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC_HAS_DISTRESS_BY_MKK)
	public SP hasDistressByMkk(SP spIn) throws Exception {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select dir.distInfo.objid " +
							" from DistressList dl, " +
							" DistressInfoRelation dir, " +
							" MbrUser mu, " +
							" Member m " +
							" where dl.referenceNo = dir.referenceNo " +
							" and dl.objid = :distListOid " +
							" and mu.mbrIdOid = m.objid " +
							" and mu.mbrUsercode = dir.distInfo.usercode " +
							" and dir.distInfo.opStat = 'ON' " +
							" and m.mbrId = '" + KSPConstants.MKK_CODE + "' ");

			query.setParameter("distListOid", spIn.getAsString("DIST_LIST_OID"));
			Iterator it = query.iterate();
			if (it.hasNext())
				spOut.put("MKK_DIST_FLAG", "T");
			else
				spOut.put("MKK_DIST_FLAG", "F");
		}
		catch (KSPException ex) {
			ExceptionHandler.throwException(ex);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return spOut;
	}

	public static DistressInformation getDistInfoByOid(String distInfoOid)
			throws Exception {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select di from DistressInformation di "
							+ "where di.objid = :distInfoOid ");
			query.setParameter("distInfoOid", distInfoOid);

			List list = query.list();
			if (!list.isEmpty())
				return (DistressInformation) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * HC_MAKE_DISTRESS_CONFORMITY_BY_TH104
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HC_MAKE_DISTRESS_CONFORMITY_BY_TH104)
	public SP makeDistressConformityByTH104(SP spin)
			throws Exception {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			SP temp = new SP();

			NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode("HC_ONLINE");

			List<String> msgFunctionList = new ArrayList<>();
			msgFunctionList.add(DistressConstants.PURPOSE_HC_ONLINE_CONFORM_YES_ENTER);
			msgFunctionList.add(DistressConstants.PURPOSE_HC_ONLINE_CONFORM_NO_ENTER);
			msgFunctionList.add(DistressConstants.PURPOSE_HC_ONLINE_CONFORM_APPROVE);
			msgFunctionList.add(DistressConstants.PURPOSE_HC_ONLINE_CONFORM_CANCEL);

			temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_AUTHORIZED_USERLIST);
			temp.put("MBR_ID", spin.getAsString("MBR_ID"));
			temp.putObject("MSG_FUNCTION_LIST", msgFunctionList);
			temp = ServiceExecuter.execute(temp);

			if (temp.getSize("LIST") <= 0) {
				MkkLogger.log(MkkLevel.INFO, spin.getAsString("MBR_ID") + " için mutabakat yetkisine sahip kullanıcı bulunamadı, ana kullanıcı aranıyor !!");
				
				temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MAIN_USERLIST);
				temp.put("MBR_CODE", spin.getAsString("MBR_ID"));
				temp = ServiceExecuter.execute(temp);
			}

			SP message = null;
			SP info = null;
			SP data = new SP();
			data.put("MBR_ID", spin.getAsString("MBR_ID"));
			data.put("MBR_TITLE", spin.getAsString("MBR_TITLE"));
			data.put("ADDRESS", spin.existsKey("ADDRESS") ? spin
					.getAsString("ADDRESS") : "");
			data.put("COUNTY", spin.existsKey("COUNTY") ? spin
					.getAsString("COUNTY") : "");
			data.put("CITY", spin.existsKey("CITY") ? spin.getAsString("CITY")
					: "");
			data.put("COUNTRY", spin.existsKey("COUNTRY") ? spin
					.getAsString("COUNTRY") : "");
			data.put("POSTAL_CODE", spin.existsKey("POSTAL_CODE") ? spin
					.getAsString("POSTAL_CODE") : "");

			data.put("GONDEREN", spin.getAsString("GONDEREN"));
			data.put("FILE_NO", spin.getAsString("FILE_NO"));
			data.put("OP_TYPE", spin.getAsString("OP_TYPE"));
			data.put("AMOUNT", spin.existsKey("AMOUNT") ? spin
					.getAsString("AMOUNT") : "0");

			data.put("REGISTRY_NO", spin.getAsString("REGISTRY_NO"));
			data.put("FIRST_NAME", spin.getAsString("FIRST_NAME"));
			data.put("LAST_NAME", spin.getAsString("LAST_NAME"));
			data.put("TITLE", spin.getAsString("TITLE"));
			data.put("YATIRIMCI", spin.getAsString("FIRST_NAME") + " "
					+ spin.getAsString("LAST_NAME") + " "
					+ spin.getAsString("TITLE"));

			SP hesapControl = new SP();
			boolean isExist = false;
			for (int k = 0; k < spin.getSize("ACCOUNTS"); k++) {
				String mbrIdOid = "", csdAccIdOid = "", registryNoOid = "";
				SP tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tmp.put("MEMBER_ID", spin.getAsString("MBR_ID"));
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("MBR_OID"))
					mbrIdOid = tmp.getAsString("MBR_OID");

				tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tmp.put("MEMBER_ID", spin.getAsString("MBR_ID"));
				tmp
						.put("ACC_NO", spin.getAsString("ACCOUNTS", k,
								"MBR_ACC_NO"));
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("ACC_OID"))
					csdAccIdOid = tmp.getAsString("ACC_OID");

				tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				tmp.put("CRI_REG_NO", spin.getAsString("REGISTRY_NO"));
				tmp.put("INV_STAT", "ALL");
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("INV_OID"))
					registryNoOid = tmp.getAsString("INV_OID");

				isExist = false;
				for (int m = 0; m < hesapControl.getSize("HESAP_LIST"); m++) {
					if (csdAccIdOid.equals(hesapControl.getAsString(
							"HESAP_LIST", m, "HESAP"))) {
						isExist = true;
						break;
					}
				}

				if (!isExist) {
					hesapControl.put("HESAP_LIST", hesapControl
							.getSize("HESAP_LIST"), "HESAP", csdAccIdOid);

					info = new SP();
					info.putAll(data);
					info.put("IS_PL", "0");
					info.put("MBR_ACC_NO", spin.getAsString("ACCOUNTS", k,
							"MBR_ACC_NO"));
					info.put("JOINT_ACC", spin.getAsString("ACCOUNTS", k,
							"JOINT_ACC"));
					info.put("PARTNER_PCT", spin.getAsString("ACCOUNTS", k,
							"PARTNER_PCT"));
					info.put("ADD_DEF_CODE", spin.getAsString("ACCOUNTS", k,
							"ADD_DEF_CODE"));
					info.put("SUB_ACCOUNT", spin.getAsString("ACCOUNTS", k,
							"SUB_ACCOUNT"));
					info.put("ISIN", spin.getAsString("ACCOUNTS", k, "ISIN"));
					info.put("MIC", spin.getAsString("ACCOUNTS", k, "MIC"));
					info.put("BALANCE", spin.getAsString("ACCOUNTS", k,
							"BALANCE"));
					String infoMessage = info.fillTemplate(template);

					for (int i = 0; i < temp.getSize("LIST"); i++) {
						message = new SP();
						message
								.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
						message.put("MBR_USERCODE", temp.getAsString("LIST", i,
								"USER_CODE"));
						message.put("SENDER", spin.getAsString("SENDER"));
						message.put("MSG_SUBJECT", spin
								.getAsString("MSG_SUBJECT"));
						message.put("MSG_PRIORITY", "1");
						message.put("MESSAGE", infoMessage);
						ServiceExecuter.execute(message);
					}

					Query<?> query = session
							.createQuery("select da from DormantAccount da "
									+ "where da.msgIdOid = :msgIdOid "
									+ "and da.account.objid = :csdAccIdOid ");
					query
							.setParameter("msgIdOid", spin
									.getAsString("MESSAGE_OID"));
					query.setParameter("csdAccIdOid", csdAccIdOid);
					List list = query.list();

					DistressOnlineConformity doc = new DistressOnlineConformity();
					doc.setExecutiveOffice(data.getAsString("GONDEREN"));
					doc.setFileNo(data.getAsString("FILE_NO"));
					doc.setReason(data.getAsString("OP_TYPE"));
					doc.setCreditAmount(new BigDecimal(data
							.getAsString("AMOUNT")));
					doc.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
					doc.setInvRegNoOid(registryNoOid);
					doc.setMbrIdOid(mbrIdOid);
					doc.setCsdAccIdOid(csdAccIdOid);
					if (list.size() > 0)
						doc.setDorAccOid(((DormantAccount) list.get(0)).getObjid());
					else {
						MkkLogger.log(MkkLevel.INFO, "Duz Hesaplar oid si" + csdAccIdOid + " mesaj id si: " + spin
								.getAsString("MESSAGE_OID") + " olan kayit icin DormantAccounts kayidina rastlanmadi!");
					}
					if (spin.existsKey("EHACIZ_ISTEK_OID"))
						doc.setElectronicDistressRequestOid(spin.getAsString("EHACIZ_ISTEK_OID"));
					if (spin.existsKey("DIST_TYPE"))
						doc.setDistType(spin.getAsString("DIST_TYPE"));
					else
						doc.setDistType(DistressConstants.E_HACIZ_KARARI_DHA_KOD);
					doc.setRecDate(new MKKDateTime().getDateTime());
					doc.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM);
					doc.setRecStat("A");
					doc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(doc);
					session.flush();
				}
			}
			for (int k = 0; k < spin.getSize("PL_ACCOUNTS"); k++) {
				String mbrIdOid = "", csdAccIdOid = "", registryNoOid = "";
				SP tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tmp.put("MEMBER_ID", spin.getAsString("MBR_ID"));
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("MBR_OID"))
					mbrIdOid = tmp.getAsString("MBR_OID");

				tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tmp.put("MEMBER_ID", spin.getAsString("MBR_ID"));
				tmp.put("ACC_NO", spin.getAsString("PL_ACCOUNTS", k,
						"PL_SENDER_MBR_ACC_NO"));
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("ACC_OID"))
					csdAccIdOid = tmp.getAsString("ACC_OID");

				tmp = new SP();
				tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				tmp.put("CRI_REG_NO", spin.getAsString("REGISTRY_NO"));
				tmp.put("INV_STAT", "ALL");
				tmp = ServiceExecuter.execute(tmp);
				if (tmp.existsKey("INV_OID"))
					registryNoOid = tmp.getAsString("INV_OID");

				isExist = false;
				for (int m = 0; m < hesapControl.getSize("HESAP_LIST"); m++) {
					if (csdAccIdOid.equals(hesapControl.getAsString(
							"HESAP_LIST", m, "HESAP"))) {
						isExist = true;
						break;
					}
				}

				if (!isExist) {
					hesapControl.put("HESAP_LIST", hesapControl
							.getSize("HESAP_LIST"), "HESAP", csdAccIdOid);

					info = new SP();
					info.putAll(data);
					info.put("IS_PL", "1");
					info.put("PL_SENDER_MBR_ID", spin.getAsString(
							"PL_ACCOUNTS", k, "PL_SENDER_MBR_ID"));
					info.put("PL_RCV_MBR_ID", spin.getAsString("PL_ACCOUNTS",
							k, "PL_RCV_MBR_ID"));
					info.put("MBR_ACC_NO", spin.getAsString("PL_ACCOUNTS", k,
							"PL_SENDER_MBR_ACC_NO"));
					info.put("PL_RCV_MBR_ACC_NO", spin.getAsString(
							"PL_ACCOUNTS", k, "PL_RCV_MBR_ACC_NO"));
					info.put("PL_SENDER_SUB_ACC_CODE", spin.getAsString(
							"PL_ACCOUNTS", k, "PL_SENDER_SUB_ACC_CODE"));
					info.put("PL_RCV_SUB_ACC_CODE", spin.getAsString(
							"PL_ACCOUNTS", k, "PL_RCV_SUB_ACC_CODE"));
					info.put("PL_SDR_ACC_JOINT_TYPE", spin.getAsString(
							"PL_ACCOUNTS", k, "PL_SDR_ACC_JOINT_TYPE"));
					info.put("PL_SDR_ACC_PRTNR_PCT", spin.getAsString(
							"PL_ACCOUNTS", k, "PL_SDR_ACC_PRTNR_PCT"));
					info.put("PL_ISIN", spin.getAsString("PL_ACCOUNTS", k,
							"PL_ISIN"));
					info.put("PL_MIC", spin.getAsString("PL_ACCOUNTS", k,
							"PL_MIC"));
					info.put("PL_ADD_DEF_CODE", spin.getAsString("PL_ACCOUNTS",
							k, "PL_ADD_DEF_CODE"));
					info.put("PL_BALANCE", spin.getAsString("PL_ACCOUNTS", k,
							"PL_BALANCE"));
					String infoMessage = info.fillTemplate(template);

					for (int i = 0; i < temp.getSize("LIST"); i++) {
						message = new SP();
						message
								.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
						message.put("MBR_USERCODE", temp.getAsString("LIST", i,
								"USER_CODE"));
						message.put("SENDER", spin.getAsString("SENDER"));
						message.put("MSG_SUBJECT", spin
								.getAsString("MSG_SUBJECT"));
						message.put("MSG_PRIORITY", "1");
						message.put("MESSAGE", infoMessage);
						ServiceExecuter.execute(message);
					}

					Query<?> query = session
							.createQuery("select da from DormantAccount da "
									+ "where da.msgIdOid = :msgIdOid "
									+ "and da.account.objid = :csdAccIdOid ");
					query
							.setParameter("msgIdOid", spin
									.getAsString("MESSAGE_OID"));
					query.setParameter("csdAccIdOid", csdAccIdOid);
					List list = query.list();

					DistressOnlineConformity doc = new DistressOnlineConformity();
					doc.setExecutiveOffice(data.getAsString("GONDEREN"));
					doc.setFileNo(data.getAsString("FILE_NO"));
					doc.setReason(data.getAsString("OP_TYPE"));
					doc.setCreditAmount(new BigDecimal(data
							.getAsString("AMOUNT")));
					doc.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
					doc.setInvRegNoOid(registryNoOid);
					doc.setMbrIdOid(mbrIdOid);
					doc.setCsdAccIdOid(csdAccIdOid);
					if (list.size() > 0)
						doc.setDorAccOid(((DormantAccount) list.get(0)).getObjid());
					else {
						MkkLogger.log(MkkLevel.INFO, "Rehin Hesap oid si" + csdAccIdOid + " mesaj id si: " + spin
								.getAsString("MESSAGE_OID") + " olan kayit icin DormantAccounts kayidina rastlanmadi!");
					}
					if (spin.existsKey("EHACIZ_ISTEK_OID"))
						doc.setElectronicDistressRequestOid(spin.getAsString("EHACIZ_ISTEK_OID"));
					doc.setRecDate(new MKKDateTime().getDateTime());
					doc.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM);
					if (spin.existsKey("DIST_TYPE"))
						doc.setDistType(spin.getAsString("DIST_TYPE"));
					else
						doc.setDistType(DistressConstants.E_HACIZ_KARARI_DHA_KOD);
					doc.setRecStat("A");
					doc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(doc);
					session.flush();
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * HC_GET_ONLINE_CONFORMITY_LOG
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HC_GET_ONLINE_CONFORMITY_LOG)
	public SP getOnlineConformityLog(SP spin) throws Exception {
		SP spout = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select doc from DistressOnlineConformity doc "
							+ "where doc.objid = :objid");
			query.setParameter("objid", spin.getAsString("DOC_OID"));
			List list = query.list();
			if (!list.isEmpty()) {
				DistressOnlineConformity doc = (DistressOnlineConformity) list
						.get(0);
				String sqlStr = "";
				sqlStr += "select doc from DistressOnlineConformity doc "
						+ "where doc.dorAccOid = :dorAccOid "
						+ "order by doc.recDate desc";
				query = session.createQuery(sqlStr);
				query.setParameter("dorAccOid", doc.getDorAccOid());
				list = query.list();
				if (list.size() > 0) {
					DistressOnlineConformity docX = (DistressOnlineConformity) list
							.get(0);
					spout.put("INV_REGNO_OID", docX.getInvRegNoOid());
					spout.put("OP_STAT", docX.getOpStat());
					if (list.size() > 1) {
						docX = (DistressOnlineConformity) list.get(1);
						spout.put("OLD_INV_REGNO_OID", docX.getInvRegNoOid());
						spout.put("OLD_OP_STAT", docX.getOpStat());
					}
				}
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
	 * HC_MAKE_MKK_DISTRESS_CONFORMITY_BY_HC34
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HC_MAKE_MKK_DISTRESS_CONFORMITY_BY_HC34)
	public SP makeMKKDistressConformityByHC34(SP spin)
			throws Exception {
		SP spout = new SP();
		try {
			String mkkUserList = CacheUtil.getGeneralParamByKeyCode(
					"HC_ONLINE_CONFORMITY_MKK_USERS", "").getKeyValue();

			NotificationSimpleTemplate template = new NotificationTemplateModel().findNotificationTemplateByTemplateCode("HC_ONLINE_MKK");

			String[] mkkUsers = mkkUserList.split(";");
			SP message = null;
			for (int i = 0; i < mkkUsers.length; i++) {
				message = new SP();
				message.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
				message.put("MBR_USERCODE", mkkUsers[i]);
				message.put("SENDER", spin.getAsString("SENDER"));
				message.put("MSG_SUBJECT", spin.getAsString("MSG_SUBJECT"));
				message.put("MSG_PRIORITY", "1");
				message.put("MESSAGE", spin.fillTemplate(template));
				ServiceExecuter.execute(message);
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
	 * HC_CALL_CANCEL_ACCPLBLK_DORMANT_ACCOUNT
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HC_CALL_CANCEL_ACCPLBLK_DORMANT_ACCOUNT)
	public SP callCancelAccPlBlkDormantAccount(SP spin)
			throws Exception {
		SP spout = new SP();
		Session session = null;
		int i = 0;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select da from DormantAccount da where da.objid = :dorAccOid ");
			query.setParameter("dorAccOid", spin.getAsString("DOR_ACC_OID"));
			List list = query.list();
			if (list.size() > 0) {
				DormantAccount da = (DormantAccount) list.get(0);
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);
				temp.put("DOR_ACC_TABLE", i, "DOR_ACC_OID", da.getObjid());
				temp.put("DOR_ACC_TABLE", i, "ACC_OID", da.getAccount().getObjid());
				temp.put("DOR_ACC_TABLE", i, "SENDER", da.getSender());
				temp.put("DOR_ACC_TABLE", i, "FILE_NO", da.getFileNo());
				temp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				temp.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
				temp.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
				temp.put("SENDER", spin.getAsString("SENDER"));
				temp.put("PURPOSE", "CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT");
				temp.put("SOURCE", spin.existsKey("SOURCE") ? spin.getAsString("SOURCE") : "");
				temp.put("DIST_TYPE", spin.getAsStringNotFound("DIST_TYPE"));
				ServiceExecuter.execute(temp);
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
	 * HC_CALL_ACCOUNT_DORMANT_ACCOUNTS_ENTRY
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HC_CALL_ACCOUNT_DORMANT_ACCOUNTS_ENTRY)
	public SP callAccountDormantAccountsEntry(SP spin)
			throws Exception {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select doc from DistressOnlineConformity doc "
							+ "where doc.objid = :objid ");
			query.setParameter("objid", spin.getAsString("DOC_OID"));
			List list = query.list();
			if (list.size() > 0) {
				DistressOnlineConformity doc = (DistressOnlineConformity) list
						.get(0);
				SP temp = new SP();

				temp.setServiceName(MksServiceEnum.ACCOUNT_DORMANT_ACCOUNTS_ENTRY);
				String regNo = "";
				if (doc.getInvRegNoOid() != null) {
					SP tmp = new SP();
					tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					tmp.put("OID", doc.getInvRegNoOid());
					tmp.put("INV_STAT", "ALL");
					tmp = ServiceExecuter.execute(tmp);
					regNo = tmp.getAsString("REG_NO");
				}
				String opType = "";
				if (doc.getReason().equals("HACİZ"))
					opType = "A";
				else if (doc.getReason().equals("İHTİYATİ HACİZ"))
					opType = "C";
				else if (doc.getReason().equals("İHTİYATİ TEDBİR(Kıymete Tedbir)"))
					opType = "P";
				else if (doc.getReason().equals("İHTİYATİ TEDBİR(Hesaba Tedbir)"))
					opType = "H";
				temp.put("REG_NO", regNo);
				temp.put("GONDEREN", doc.getExecutiveOffice());
				temp.put("FILE_NO", doc.getFileNo());
				temp.put("OP_TYPE", opType);
				temp.put("AMOUNT", doc.getCreditAmount());
				temp.put("EMAIL_NOTIF", "false");

				SP accs = new SP();
				accs.setServiceName(MksServiceEnum.ACCOUNT_GET_TH104ACCOUNTS_BY_CSD);
				accs.put("CSD_ACC_ID_OID", doc.getCsdAccIdOid());
				accs = ServiceExecuter.execute(accs);
				for (int k = 0; k < accs.getSize("ACCOUNTS"); k++) {
					if ((accs.getAsString("ACCOUNTS", k, "CSD_ACC_ID_OID")
							.equals(doc.getCsdAccIdOid())) && (accs.getAsString("ACCOUNTS", k, "REGISTRY_OID")
									.equals(doc.getInvRegNoOid()))) {
						temp.put("TABLE", 0, "MBR_ID", accs.get("ACCOUNTS", k,
								"MBR_ID").toString());
						temp.put("TABLE", 0, "MBR_ACC_NO", accs.get("ACCOUNTS",
								k, "MBR_ACC_NO").toString());
						temp.put("TABLE", 0, "ACC_BAN_STAT", accs.get(
								"ACCOUNTS", k, "ACC_BAN_STAT").toString());
						String jointAcc = "Tekil".equals(accs.get("ACCOUNTS",
								k, "JOINT_ACC").toString()) ? KSPConstants.TEKIL_HESAP
										: KSPConstants.MUSTEREK_HESAP;
						temp.put("TABLE", 0, "JOINT_ACC", jointAcc);
						temp.put("TABLE", 0, "PARTNER_PCT", accs.get(
								"ACCOUNTS", k, "PARTNER_PCT").toString());
						temp.put("TABLE", 0, "H_CHK", Boolean.TRUE.booleanValue());
						temp.put("TABLE", 0, "R_CHK", accs.get("ACCOUNTS", k, "R_CHK"));
					}
				}

				temp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				temp.put("SENDER_REFERENCE", spin
						.getAsString("SENDER_REFERENCE"));
				temp.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
				temp.put("SENDER", spin.getAsString("SENDER"));
				temp.put("PURPOSE", "DORMANT_ACCOUNTS_ENTRY");
				ServiceExecuter.execute(temp);

				Query<?> query_D = session
						.createQuery("select da from DormantAccount da "
								+ "where da.msgIdOid = :msgIdOid "
								+ "and da.account.objid = :csdAccIdOid ");
				query_D.setParameter("msgIdOid", spin.getAsString("MESSAGE_OID"));
				query_D.setParameter("csdAccIdOid", doc.getCsdAccIdOid());
				List list_D = query_D.list();

				spout.put("DOR_ACC_OID", ((DormantAccount) list_D.get(0))
						.getObjid());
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
	 * HC_CALL_ONLINE_CONFORMITY_BY_HC10
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HC_CALL_ONLINE_CONFORMITY_BY_HC10)
	public SP callOnlineConformityByHC10(SP spin) throws Exception {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select doc from DistressOnlineConformity doc "
							+ "where doc.csdAccIdOid = :csdAccIdOid "
							+ "and doc.recStat = 'A' "
							+ "and doc.opStat = 'OG'"
							+ "and doc.fileNo  =:fileNo and doc.electronicDistressRequestOid is null ");
			query.setParameter("csdAccIdOid", spin.getAsString("CSD_ACC_ID_OID"));
			query.setParameter("fileNo", spin.getAsString("MKK_HC_DOSYA_NUMARASI"));
			List list = query.list();
			if (list.size() > 0) {
				DistressOnlineConformity doc = (DistressOnlineConformity) list.get(0);

				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);
				temp.put("DOR_ACC_TABLE", 0, "DOR_ACC_OID", doc.getNewDorAccOid() != null ? doc.getNewDorAccOid() : doc.getDorAccOid());
				temp.put("DOR_ACC_TABLE", 0, "ACC_OID", doc.getCsdAccIdOid());
				temp.put("DOR_ACC_TABLE", 0, "SENDER", doc.getExecutiveOffice());
				temp.put("DOR_ACC_TABLE", 0, "FILE_NO", doc.getFileNo());
				temp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				temp.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
				temp.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
				temp.put("SENDER", spin.getAsString("SENDER"));
				temp.put("PURPOSE", "CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT");
				temp.put("SOURCE", spin.existsKey("SOURCE") ? spin.getAsString("SOURCE") : "");
				ServiceExecuter.execute(temp);

				SP accs = new SP();
				accs.setServiceName(MksServiceEnum.ACCOUNT_GET_TH104INSTRUCTIONS_BY_DORACCOID);
				accs.put("DOR_ACC_OID", doc.getNewDorAccOid() != null ? doc.getNewDorAccOid() : doc.getDorAccOid());
				accs = ServiceExecuter.execute(accs);

				accs.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INST_DORMANT_ACCOUNT);
				accs.put("DOR_ACC_OID", doc.getNewDorAccOid() != null ? doc.getNewDorAccOid() : doc.getDorAccOid());
				accs.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				accs.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
				accs.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
				accs.put("SENDER", spin.getAsString("SENDER"));
				accs.put("PURPOSE", "CANCEL_INST_DORMANT_ACCOUNT");
				ServiceExecuter.execute(accs);

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(doc);
					session.refresh(doc);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				doc.setRecStat("P");
				session.update(doc);

				DistressOnlineConformity docMG = new DistressOnlineConformity();
				docMG.setInvRegNoOid(doc.getInvRegNoOid());
				docMG.setMbrIdOid(doc.getMbrIdOid());
				docMG.setCsdAccIdOid(doc.getCsdAccIdOid());
				docMG.setDorAccOid(doc.getDorAccOid());
				docMG.setExecutiveOffice(doc.getExecutiveOffice());
				docMG.setFileNo(doc.getFileNo());
				docMG.setReason(doc.getReason());
				docMG.setCreditAmount(doc.getCreditAmount());
				docMG.setNewDorAccOid(doc.getNewDorAccOid());
				docMG.setElectronicDistressRequestOid(doc.getElectronicDistressRequestOid());
				docMG.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				docMG.setRecStat("A");
				docMG.setRecDate(new MKKDateTime().getDateTime());
				docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_HC10);
				docMG.setDistType(doc.getDistType());
				docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(docMG);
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
	 * DISTRESS_IS_INVESTOR_HAS_POLICY
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DISTRESS_IS_INVESTOR_HAS_POLICY)
	public SP isInvestorHasPolicy(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select di from DistressInformation di "
							+ "where di.distressInvOid = :regNoOid "
							+ "and (di.distRemovalFlag = 'K' or di.distRemovalFlag is null) "
							+ "and di.reason = 'H' ");
			query.setParameter("regNoOid", spin.getAsString("REGISTRY_NO_OID"));
			List list = query.list();
			if (list.size() > 0)
				spout.put("HAS_POLICY", true);
			else
				spout.put("HAS_POLICY", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static String getAddDefOid(String addDefCode)
			throws KSPException {

		SP spIn = new SP();

		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);

		spIn.put("ADD_DEF_CODE", addDefCode);

		SP spOut = ServiceExecuter.execute(spIn);

		if (spOut.existsKey("ADD_DEF_OID"))

			return spOut.getAsString("ADD_DEF_OID");

		return null;

	}

	public static String getIsinMicOid(String isinCode, String micCode) throws KSPException {

		SP tmpSP = new SP();
		String isinMicOid = "";
		try {

			tmpSP.put("ISIN", isinCode);
			tmpSP.put("MIC", micCode);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			SP spOut = ServiceExecuter.execute(tmpSP);
			if (spOut.existsKey("ISIN_MIC_OID"))
				isinMicOid = spOut.getAsString("ISIN_MIC_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return isinMicOid;
	}

	public static String getAccount(String mbrId, String accNo) throws KSPException {

		SP spIn = new SP();
		SP spout = null;
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		spout = ServiceExecuter.execute(spIn);
		if (spout.existsKey("ACC_OID"))
			return spout.getAsString("ACC_OID");
		else
			return null;
	}


	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP outSp = null;

		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrId))
			temp.put("MEMBER_ID", mbrId);
			else if (StringUtils.isNotEmpty(mbrOid))
				temp.put("OID", mbrOid);
			outSp = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	public static String getSubAccFromCode(String subAccCode) throws KSPException {
		SP tmpSP = new SP();
		String subAccOid = null;

		try {
			tmpSP.put("subAccCode", subAccCode);
			tmpSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			SP spOut = ServiceExecuter.execute(tmpSP);
			if (spOut.existsKey("subAccOid"))
				subAccOid = spOut.getAsString("subAccOid");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return subAccOid;
	}

	/**
	 * CSD_ACC_ID_OID(ACCOUNT TABLOSUNDAKİ OBJID)si verilen hesabın DIST_ONLINE_CONFORMITIES tablosunda OP_STAT'I OG REC_STAT'I A olan kaydı bulunup bulunmadığını kontrol eder. Bir hesaba haciz
	 * koyulabilmesi için burdan true değer dönmesi gereklidir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	private static SP accountExistsInDistOnlineConformities(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String eDistReqOid = spin.existsKey("MKK_HC_EDISTRESS_REQ_OID") ? spin.getAsString("MKK_HC_EDISTRESS_REQ_OID") : "";
			String distFileNo = spin.existsKey("MKK_HC_DOSYA_NUMARASI") ? spin.getAsString("MKK_HC_DOSYA_NUMARASI") : "";
			String executiveOffice = spin.existsKey("MKK_HC_ICRA_DAIRESI") ? spin.getAsString("MKK_HC_ICRA_DAIRESI") : "";
			String qString = "select doc from DistressOnlineConformity doc "
					+ " where doc.csdAccIdOid = :csdAccIdOid "
					+ "and doc.recStat =:recStat "
					+ "and doc.opStat  =:opStat "
					+ "and doc.fileNo  =:fileNo ";
			if ("".equals(eDistReqOid))
				qString += "and doc.executiveOffice =:executiveOffice ";
			if (!"".equals(eDistReqOid))
				qString += "and doc.electronicDistressRequestOid  =:eDistReqOid  ";
			Query<?> query = session.createQuery(qString);
			query.setParameter("csdAccIdOid", spin.getAsString("CSD_ACC_ID"));
			query.setParameter("recStat", KSPConstants.ACTIVE);
			query.setParameter("opStat", DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			query.setParameter("fileNo", distFileNo);
			if ("".equals(eDistReqOid))
				query.setParameter("executiveOffice", executiveOffice);
			if (!"".equals(eDistReqOid))
				query.setParameter("eDistReqOid", eDistReqOid);
			List list = query.list();
			if (list.size() > 0)
				spout.put("EXISTS_IN_CONFORMITIES", true);
			else
				spout.put("EXISTS_IN_CONFORMITIES", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * İlgili DistressList objidsinin daha önceden koyulmuş ve tekrar etmekte olan DistressInfo suna bağlı olup olmadığını kontrol eden metod.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP isDistressListBelongsToDistress(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			spout.put("BELONGS_TO_DISTRESS", "0");
			session = HibernateUtil.getSession();

			List distInfoList = findRelatedDistInfos(spin.getAsString("MKK_HC_DIST_INF_OID"));

			Query dListQ = session.createQuery("select dList from DistressList dList where dList.objid=:objid ");
			dListQ.setParameter("objid", spin.getAsString("MKK_HC_DIST_LIST_OID"));
			DistressList dList = (DistressList) dListQ.uniqueResult();

			Query dInfoQ = session.createQuery("select dlistRel.distInfo from DistressInfoRelation dlistRel "
					+ " where dlistRel.referenceNo = :refNo");

			dInfoQ.setBigDecimal("refNo", dList.getReferenceNo());
			List list = dInfoQ.list();
			outer: for (int i = 0; i < list.size(); i++) {
				DistressInformation disInfo = (DistressInformation) list.get(i);
				for (int j = 0; j < distInfoList.size(); j++) {
					if (disInfo.getObjid().equals((String) distInfoList.get(j))) {
						spout.put("BELONGS_TO_DISTRESS", "1");
						break outer;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;

	}

	private static List findRelatedDistInfos(String disOid) throws KSPException {
		Session session = null;
		Query<?> query = null;
		try {
			session = HibernateUtil.getSession();

			query = session.createQuery("select dInfo from DistressInformation dInfo where dInfo.objid=:objid");
			query.setParameter("objid", disOid);
			DistressInformation disInfo = (DistressInformation) query.uniqueResult();

			query = session
					.createQuery("select dInfo.objid from DistressInformation dInfo where dInfo.fileNo=:fileNo and dInfo.taxOffice=:taxOffice");
			query.setParameter("fileNo", disInfo.getFileNo());
			query.setParameter("taxOffice", disInfo.getTaxOffice());
			return query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;

	}

	/**
	 * Service Name: HC_CALL_ONLINE_CONFORMITY_BY_REGNO_OID SICIL NOSU VERİLEN YATIRIMCININ HAREKETSİZLEŞTİRMİŞ HESAPLARINI HAREKETLİ HALE GETİREN SERVİS
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.HC_CALL_ONLINE_CONFORMITY_BY_REGNO_OID)
	public SP callOnlineConformityByInvestorRegNo(SP spin) throws Exception {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String eDistReqOid = spin.existsKey("MKK_HC_EDISTRESS_REQ_OID") ? spin.getAsString("MKK_HC_EDISTRESS_REQ_OID") : "";
			String distFileNo = spin.existsKey("MKK_HC_DOSYA_NUMARASI") ? spin.getAsString("MKK_HC_DOSYA_NUMARASI") : "";
			String executiveOffice = spin.existsKey("MKK_HC_ICRA_DAIRESI") ? spin.getAsString("MKK_HC_ICRA_DAIRESI") : "";
			String qString = "select doc from DistressOnlineConformity doc "
					+ "where doc.invRegNoOid = :invRegNoOid "
					+ "and doc.recStat =:recStat "
					+ "and doc.opStat  =:opStat "
					+ "and doc.fileNo  =:fileNo ";
			if (StringUtils.isEmpty(eDistReqOid))
				qString += "and doc.executiveOffice =:executiveOffice ";
			if (StringUtils.isNotEmpty(eDistReqOid))
				qString += "and doc.electronicDistressRequestOid  =:eDistReqOid  ";
			else
				qString += "and doc.electronicDistressRequestOid is null ";
			Query<?> query = session.createQuery(qString);
			query.setParameter("invRegNoOid", spin.getAsString("INV_REG_NO_OID"));
			query.setParameter("recStat", KSPConstants.ACTIVE);
			query.setParameter("opStat", DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			query.setParameter("fileNo", distFileNo);
			if (StringUtils.isEmpty(eDistReqOid))
				query.setParameter("executiveOffice", executiveOffice);
			if (StringUtils.isNotEmpty(eDistReqOid))
				query.setParameter("eDistReqOid", eDistReqOid);
			List list = query.list();
			if (list.size() > 0) {
				for (int i = 0; i < list.size(); i++) {
					DistressOnlineConformity doc = (DistressOnlineConformity) list
							.get(i);

					Query<?> queryByCsdAcc = session
							.createQuery("select doc from DistressOnlineConformity doc "
									+ "where doc.csdAccIdOid = :csdAccIdOid "
									+ "and doc.recStat = 'A' "
									+ "and doc.opStat != 'HC' ");
					queryByCsdAcc.setParameter("csdAccIdOid", doc.getCsdAccIdOid());

					List accList = queryByCsdAcc.list();

					if (accList.size() == 1) {
						DistressOnlineConformity docIn = (DistressOnlineConformity) accList.get(0);
						if (doc.getObjid().equals(docIn.getObjid())) {
							SP temp = new SP();
							temp.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);
							temp.put("DOR_ACC_TABLE", 0, "DOR_ACC_OID", docIn.getNewDorAccOid() != null ? docIn.getNewDorAccOid() : docIn.getDorAccOid());
							temp.put("DOR_ACC_TABLE", 0, "ACC_OID", docIn.getCsdAccIdOid());
							temp.put("DOR_ACC_TABLE", 0, "SENDER", docIn.getExecutiveOffice());
							temp.put("DOR_ACC_TABLE", 0, "FILE_NO", docIn.getFileNo());
							temp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
							temp.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
							temp.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
							temp.put("SENDER", spin.getAsString("SENDER"));
							temp.put("PURPOSE", "CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT");
							temp.put("SOURCE", spin.existsKey("SOURCE") ? spin.getAsString("SOURCE") : "");
							ServiceExecuter.execute(temp);

							SP accs = new SP();
							accs.setServiceName(MksServiceEnum.ACCOUNT_GET_TH104INSTRUCTIONS_BY_DORACCOID);
							accs.put("DOR_ACC_OID", docIn
									.getNewDorAccOid() != null ? docIn.getNewDorAccOid()
											: docIn.getDorAccOid());
							accs = ServiceExecuter.execute(accs);

							accs.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INST_DORMANT_ACCOUNT);
							accs.put("DOR_ACC_OID", docIn
									.getNewDorAccOid() != null ? docIn.getNewDorAccOid()
											: docIn.getDorAccOid());
							accs.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
							accs.put("SENDER_REFERENCE", spin
									.getAsString("SENDER_REFERENCE"));
							accs.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
							accs.put("SENDER", spin.getAsString("SENDER"));
							accs.put("PURPOSE", "CANCEL_INST_DORMANT_ACCOUNT");
							ServiceExecuter.execute(accs);

							MkkLogger.log(MkkLevel.INFO, docIn.getObjid() + " distonlineconformity kaydı pasif yapılmakta.");
							try {
								session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(docIn);
								session.refresh(docIn);
							}
							catch (HibernateException e) {
								throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
							}
							docIn.setRecStat("P");
							session.update(docIn);

							DistressOnlineConformity docMG = new DistressOnlineConformity();
							docMG.setInvRegNoOid(docIn.getInvRegNoOid());
							docMG.setMbrIdOid(docIn.getMbrIdOid());
							docMG.setCsdAccIdOid(docIn.getCsdAccIdOid());
							docMG.setDorAccOid(docIn.getDorAccOid());
							docMG.setExecutiveOffice(docIn.getExecutiveOffice());
							docMG.setFileNo(docIn.getFileNo());
							docMG.setReason(docIn.getReason());
							docMG.setCreditAmount(docIn.getCreditAmount());
							docMG.setNewDorAccOid(docIn.getNewDorAccOid());
							docMG.setElectronicDistressRequestOid(docIn.getElectronicDistressRequestOid());
							docMG.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
							docMG.setRecStat("A");
							docMG.setRecDate(new MKKDateTime().getDateTime());
							docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_HC10);
							docMG.setDistType(docIn.getDistType());
							docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(docMG);
							session.flush();
						}
					}
					else if (accList.size() > 1) {
						for (int k = 0; k < accList.size(); k++) {
							DistressOnlineConformity docIn = (DistressOnlineConformity) accList.get(k);
							if (doc.getObjid().equals(docIn.getObjid())) {

								MkkLogger.log(MkkLevel.INFO, docIn.getObjid() + " distonlineconformity kaydı pasif yapılmakta.");
								try {
									session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(docIn);
									session.refresh(docIn);
								}
								catch (HibernateException e) {
									throw new KSPException(ErrorConstants.M080_errorCode,
											"Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
								}
								docIn.setRecStat("P");
								session.update(docIn);

								DistressOnlineConformity docMG = new DistressOnlineConformity();
								docMG.setInvRegNoOid(docIn.getInvRegNoOid());
								docMG.setMbrIdOid(docIn.getMbrIdOid());
								docMG.setCsdAccIdOid(docIn.getCsdAccIdOid());
								docMG.setDorAccOid(docIn.getDorAccOid());
								docMG.setExecutiveOffice(docIn.getExecutiveOffice());
								docMG.setFileNo(docIn.getFileNo());
								docMG.setReason(docIn.getReason());
								docMG.setCreditAmount(docIn.getCreditAmount());
								docMG.setNewDorAccOid(docIn.getNewDorAccOid());
								docMG.setElectronicDistressRequestOid(docIn.getElectronicDistressRequestOid());
								docMG.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
								docMG.setRecStat("A");
								docMG.setRecDate(new MKKDateTime().getDateTime());
								docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_HC10);
								docMG.setDistType(docIn.getDistType());
								docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								session.save(docMG);
								session.flush();
							}
						}
					}

				}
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
	 * ServiceName: CANCEL_DORMANT_ACCOUNT_BY_REQ_OID electronicDistressRequestOid si verilen HAREKETSİZLEŞTİRMİŞ HESAPLARINI HAREKETLİ HALE GETİREN SERVİS
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.CANCEL_DORMANT_ACCOUNT_BY_REQ_OID)
	public SP callDocByEDistressRequestOid(SP spin) throws Exception {
		SP spout = new SP();
		Session session = null;
		String objid = spin.getAsString("DIST_REQUEST_OID");
		try {
			session = HibernateUtil.getSession();
			Query invRegNoQuery = session.createQuery("select doc from DistressOnlineConformity doc "
					+ "where doc.electronicDistressRequestOid = :electronicDistressRequestOid "
					+ "and doc.recStat =:recStat ");
			invRegNoQuery.setParameter("electronicDistressRequestOid", objid);
			invRegNoQuery.setParameter("recStat", KSPConstants.ACTIVE);
			List accLst = invRegNoQuery.list();

			for (int i = 0; i < accLst.size(); i++) {
				DistressOnlineConformity doc = (DistressOnlineConformity) accLst.get(i);

				Query<?> queryByCsdAcc = session.createQuery("select doc from DistressOnlineConformity doc "
						+ "where doc.csdAccIdOid = :csdAccIdOid "
						+ "and doc.recStat = 'A' "
						+ "and doc.opStat != 'HC' ");
				queryByCsdAcc.setParameter("csdAccIdOid", doc.getCsdAccIdOid());

				List accList = queryByCsdAcc.list();

				if (accList.size() == 1) {
					DistressOnlineConformity docIn = (DistressOnlineConformity) accList.get(0);

					if (doc.getObjid().equals(docIn.getObjid())) {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);
						temp.put("DOR_ACC_TABLE", 0, "DOR_ACC_OID", docIn.getNewDorAccOid() != null ? docIn.getNewDorAccOid() : docIn.getDorAccOid());
						temp.put("DOR_ACC_TABLE", 0, "ACC_OID", docIn.getCsdAccIdOid());
						temp.put("DOR_ACC_TABLE", 0, "SENDER", docIn.getExecutiveOffice());
						temp.put("DOR_ACC_TABLE", 0, "FILE_NO", docIn.getFileNo());
						temp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
						temp.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
						temp.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
						temp.put("SENDER", spin.getAsString("SENDER"));
						temp.put("PURPOSE", "CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT");
						temp.put("SOURCE", spin.existsKey("SOURCE") ? spin.getAsString("SOURCE") : "");
						ServiceExecuter.execute(temp);

						SP accs = new SP();
						accs.setServiceName(MksServiceEnum.ACCOUNT_GET_TH104INSTRUCTIONS_BY_DORACCOID);
						accs.put("DOR_ACC_OID", docIn.getNewDorAccOid() != null ? docIn.getNewDorAccOid() : docIn.getDorAccOid());
						accs = ServiceExecuter.execute(accs);

						accs.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INST_DORMANT_ACCOUNT);
						accs.put("DOR_ACC_OID", docIn.getNewDorAccOid() != null ? docIn.getNewDorAccOid() : docIn.getDorAccOid());
						accs.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
						accs.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
						accs.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
						accs.put("SENDER", spin.getAsString("SENDER"));
						accs.put("PURPOSE", "CANCEL_INST_DORMANT_ACCOUNT");
						ServiceExecuter.execute(accs);

						MkkLogger.log(MkkLevel.INFO, docIn.getObjid() + " distonlineconformity kaydı pasif yapılmakta.");

						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(docIn);
							session.refresh(docIn);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}
						docIn.setRecStat("P");
						session.update(docIn);

						DistressOnlineConformity docMG = new DistressOnlineConformity();
						docMG.setInvRegNoOid(docIn.getInvRegNoOid());
						docMG.setMbrIdOid(docIn.getMbrIdOid());
						docMG.setCsdAccIdOid(docIn.getCsdAccIdOid());
						docMG.setDorAccOid(docIn.getDorAccOid());
						docMG.setExecutiveOffice(docIn.getExecutiveOffice());
						docMG.setFileNo(docIn.getFileNo());
						docMG.setReason(docIn.getReason());
						docMG.setCreditAmount(docIn.getCreditAmount());
						docMG.setNewDorAccOid(docIn.getNewDorAccOid());
						docMG.setElectronicDistressRequestOid(docIn.getElectronicDistressRequestOid());
						docMG.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
						docMG.setRecStat("A");
						docMG.setRecDate(new MKKDateTime().getDateTime());
						docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_HC10);
						docMG.setDistType(docIn.getDistType());
						docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(docMG);
						session.flush();
					}
				}
				else if (accList.size() > 1) {
					for (int k = 0; k < accList.size(); k++) {
						DistressOnlineConformity docIn = (DistressOnlineConformity) accList.get(k);
						if (doc.getObjid().equals(docIn.getObjid())) {

							MkkLogger.log(MkkLevel.INFO, docIn.getObjid() + " distonlineconformity kaydı pasif yapılmakta.");
							try {
								session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(docIn);
								session.refresh(docIn);
							}
							catch (HibernateException e) {
								throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
							}
							docIn.setRecStat("P");
							session.update(docIn);

							DistressOnlineConformity docMG = new DistressOnlineConformity();
							docMG.setInvRegNoOid(docIn.getInvRegNoOid());
							docMG.setMbrIdOid(docIn.getMbrIdOid());
							docMG.setCsdAccIdOid(docIn.getCsdAccIdOid());
							docMG.setDorAccOid(docIn.getDorAccOid());
							docMG.setExecutiveOffice(docIn.getExecutiveOffice());
							docMG.setFileNo(docIn.getFileNo());
							docMG.setReason(docIn.getReason());
							docMG.setCreditAmount(docIn.getCreditAmount());
							docMG.setNewDorAccOid(docIn.getNewDorAccOid());
							docMG.setElectronicDistressRequestOid(docIn.getElectronicDistressRequestOid());
							docMG.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
							docMG.setRecStat("A");
							docMG.setRecDate(new MKKDateTime().getDateTime());
							docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_HC10);
							docMG.setDistType(docIn.getDistType());
							docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(docMG);
							session.flush();
						}
					}
				}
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
	 * Kullanıcının işlem üzerindeki yetkisini kontrol eder
	 * 
	 * @param msgPurpose
	 * @throws CSException
	 * @throws KSPException
	 */
	public static void checkPrivilege(String msgPurpose, String user_code, String mbr_id) throws KSPException {
		SP privilege = new SP();
		privilege.put("USER_CODE", user_code);
		privilege.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
		privilege.put("MSG_PURPOSE", msgPurpose);
		privilege.put("MBR_ID", mbr_id);
		call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilege);
	}

	public static void validateAccountOfInvestor(String mbrId, String mbrAccNo, String regNo) throws KSPException {
		SP invAccSP = new SP();
		invAccSP.setServiceName(MksServiceEnum.VALIDATE_ACCOUNT_BY_REG_NO);
		invAccSP.put("MBR_ID", mbrId);
		invAccSP.put("ACC_NO", mbrAccNo);
		invAccSP.put("REG_NO", regNo);
		SP invAccSPresult = ServiceExecuter.execute(invAccSP);
		MkkLogger.log(MkkLevel.INFO,
				"DistressUtil validateAccountOfInvestor sorgulanan uye : " + mbrId + " hesap : " + mbrAccNo + " sicil : " + regNo);
		if ("FALSE".equals(invAccSPresult.getAsString("RESULT")))
			throw new KSPException(ErrorConstants.B081_errorCode, "Bakiye ilgili sicile ait olmalıdır.");
	}

	/**
	 * ACCESS_CONTROL_PROCESS_MESSAGE servisini çağırır. Çağrılan servis, MKK Sistemine giren mesajları birtakım kontroller yaparak işler ve MESSAGES tablosuna kaydeder.
	 * 
	 * @param inBag
	 * @param msgPurpose
	 * @param executeInNewTx
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSP, String msgPurpose) throws CSException, KSPException {
		SP message = new SP();
		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", inSP.getAsString("SENDER"));
		message.put("SENDER_MEMBER", inSP.getAsString("SENDER_MEMBER"));

		// check the SmartCard ....
		if (inSP.existsKey("CORE_RC")) {
			// SmartCard present
			message.put("XML", inSP.get("CORE_RC").toString());
			message.put("SIGN", inSP.get("CORE_SIGN").toString());
		}
		else {
			// No Smartcard
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
		}

		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", "");
		message.put("PURPOSE", msgPurpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", inSP.existsKey("TYPE") ? inSP.getAsString("TYPE") : KSPConstants.BATCH_MSG_TYPE);
		message = ServiceExecuter.executeInNewTx(message);
		return message;
	}

	/**
	 * Girilen ObjId'ye karşılık gelen yatırımcıyı döndürür
	 * 
	 * @param oid
	 * @param invStat
	 * @return
	 * @throws KSPException
	 */
	public static SP getInvestorByOid(String oid, String invStat) throws KSPException {
		SP sp = new SP();
		sp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
		sp.put("OID", oid);
		sp.put("INV_STAT", invStat);
		return ServiceExecuter.execute(sp);
	}

	/**
	 * E Haciz için members tablosunda E_HACIZ_FLAG 'Y' olanlar için istisnai olduğu bilgisini döner
	 * 
	 * @param memberOid
	 */
	public static boolean isExceptionalMemberForEDistress(String memberOid) throws Exception {
		Session session = null;
		boolean exceptional = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			query = session.createQuery(
					"select uye from Member uye where uye.objid = :memberoid and uye.hacizFlag = 'Y'");
			query.setParameter("memberoid", memberOid);
			List list = query.list();
			if (list.size() > 0)
				exceptional = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return exceptional;
	}

	/**
	 * Hacizin daha önce sisteme gelmiş olup olmadığını kontrol eder
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */

	public static SP isDistressAlreadyExist(SP inSp) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select disInfo from DistressInformation disInfo " +
					"where disInfo.fileNo = :fileNo " +
					"and disInfo.taxOffice = :office and disInfo.opStat in ('GR','ON') and disInfo.distType =:distType");

			query.setParameter("fileNo", inSp.getAsString("DOSYA_NUMARASI"));
			query.setParameter("office", inSp.getAsString("VERGI_DAIRESI"));
			query.setParameter("distType", inSp.getAsString("DIST_TYPE"));
			List list = query.list();
			if (!list.isEmpty())
				outSP.put("TEKRAR", "1");
			else
				outSP.put("TEKRAR", "0");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_GET_OWNERSHIP_BALANCE)
	public static SP getOwnershipBalance(SP spIn) throws KSPException {
		String accOid = spIn.getAsString("ACC_OID");
		boolean checkControl = spIn.get("CHECK_CONTROL").toBoolean();
		return getOwnershipBalance(accOid, checkControl);
	}

	/**
	 * Mülkiyet bazında bakiye kontrolünü yapan metod
	 * 
	 * @param ACC_OID
	 * @return
	 * @throws KSPException
	 */
	public static SP getOwnershipBalance(String ACC_OID, boolean checkControl) throws KSPException {
		SP tempSP = new SP();
		SP outSP = new SP();
		try {
			String logPrefix = "getOwnershipBalance [ " + ACC_OID + " ] >> ";

			// Normal bakiyelerini çektiğimiz servis, GKRL ve RHNA alt hesaplarını dikkate almıyoruz
			tempSP.put("ACCOUNT_OID", ACC_OID);
			tempSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSP.put("GET_ALL_BALANCES", "");
			tempSP = ServiceExecuter.execute(tempSP);
			if (new BigDecimal(tempSP.getAsString("BALANCE_COUNT")).compareTo(BigDecimal.ZERO) == 1) {
				balance: for (int j = 0; j < tempSP.getSize("BALANCE"); j++) {
					if (!tempSP.get("BALANCE", j, "BALANCE").toString().equals("0")) {
						SP subTemp = new SP();
						subTemp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
						subTemp.put("subAccOid", tempSP.get("BALANCE", j, "SUBACCOUNT_OID").toString());
						subTemp = ServiceExecuter.execute(subTemp);
						if (!subTemp.get("subAccCode").toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {
							// MKS2-6477
							if (checkControl
							        && getDistressAmount(tempSP.getAsString("BALANCE", j, "ISIN_MIC_OID"), tempSP.get("BALANCE", j, "BALANCE").toBigDecimal()).compareTo(BigDecimal.ZERO) == 0) {
								MkkLogger.log(MkkLevel.INFO, logPrefix + tempSP.getAsString("BALANCE", j, "ISIN_MIC_OID") + " icin altın bakiye 0. (Rehin olmayan)");
								continue;
							}

							outSP.put("BAKIYE_VAR", "1");
							MkkLogger.log(MkkLevel.INFO, logPrefix + "RHNA olmayan bakiye var");
							break balance;
						}
					}
				}
			}

			tempSP.clear();
			tempSP.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
			tempSP.put("ACCOUNT_OID", ACC_OID);
			SP spPlBalances = ServiceExecuter.execute(tempSP);

			if (spPlBalances.getSize("TABLE") > 0) {
				SP receiverAccountSP;
				for (int i = 0; i < spPlBalances.getSize("TABLE"); i++) {
					if (!spPlBalances.get("TABLE", i, "PL_BALANCE").toString().equals("0")
					        && getSubAccountFromOid(new SP().put("subAccOid", spPlBalances.get("TABLE", i, "RCV_SUBACCOUNT")))
					                .getAsString("subAccCode").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {

						if (checkControl) {
							// MKS2-6422
							receiverAccountSP = getAccountSP(spPlBalances.getAsString("TABLE", i, "RCV_ACCOUNT"));
							if (DistressUtil.isMKTAccount(receiverAccountSP.getAsString("MEMBER_ID"), receiverAccountSP.getAsString("ACC_NO").toString())) {
								MkkLogger.log(MkkLevel.INFO, logPrefix + "[ " + receiverAccountSP.getAsString("ACC_NO").toString() + " ] MKT hesabı oldugundan donus listesine eklenmedi.");
								continue;
							}

							// MKS2-6477
							if (getDistressAmount(spPlBalances.getAsString("TABLE", i, "ISIN_MIC"), spPlBalances.get("TABLE", i, "PL_BALANCE").toBigDecimal()).compareTo(BigDecimal.ZERO) == 0) {
								MkkLogger.log(MkkLevel.INFO, logPrefix + spPlBalances.getAsString("TABLE", i, "ISIN_MIC") + " icin altın bakiye 0. (Rehin)");
								continue;
							}
						}

						outSP.put("BAKIYE_VAR", "1");
						outSP.put("RT_CHECK", "1");
						MkkLogger.log(MkkLevel.INFO, logPrefix + "RHNA bakiye var");
						break;
					}
				}
			}
		}
		catch (KSPException ex) {
			ExceptionHandler.throwException(ex);
		}

		return outSP;
	}

	/**
	 * Girilen regNo'ya karşılık gelen yatırımcıyı döndürür
	 * 
	 * @param oid
	 * @param invStat
	 * @return
	 * @throws KSPException
	 */
	public static SP getInvestorByRegNo(String regNo, String invStat) throws KSPException {
		SP sp = new SP();
		sp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		sp.put("CRI_REG_NO", regNo);
		sp.put("INV_STAT", invStat);
		return ServiceExecuter.execute(sp);
	}

	public static SP sortNotifSP(SP spin) throws Exception {

		SP spout = new SP();
		try {
			Map notifListMap = new HashMap();

			HashMap[] arrMap = new HashMap[spin.getSize("TRANS_TABLE")];
			for (int i = 0; i < spin.getSize("TRANS_TABLE"); i++) {
				arrMap[i] = new HashMap();
				arrMap[i].put("MKK_HC_DIST_REF_NO", spin.getAsString("TRANS_TABLE", i, "MKK_HC_DIST_REF_NO"));
				arrMap[i].put("MKK_HC_ARACI_KURUM", spin.getAsString("TRANS_TABLE", i, "MKK_HC_ARACI_KURUM"));
				arrMap[i].put("MKK_HC_YATIRIMCI_HESAP", spin.getAsString("TRANS_TABLE", i, "MKK_HC_YATIRIMCI_HESAP"));
				arrMap[i].put("MKK_HC_YATIRIMCI_ALT_HESAP", spin.getAsString("TRANS_TABLE", i, "MKK_HC_YATIRIMCI_ALT_HESAP"));
				arrMap[i].put("MKK_HC_MIC", spin.getAsString("TRANS_TABLE", i, "MKK_HC_MIC"));
				arrMap[i].put("MKK_HC_ISIN", spin.getAsString("TRANS_TABLE", i, "MKK_HC_ISIN"));
				arrMap[i].put("MKK_HC_EK_TANIM", spin.getAsString("TRANS_TABLE", i, "MKK_HC_EK_TANIM"));
				arrMap[i].put("MKK_HC_HACZE_ADET", spin.getAsString("TRANS_TABLE", i, "MKK_HC_HACZE_ADET"));
				arrMap[i].put("MKK_HC_ISLENEN_BAKIYE", spin.getAsString("TRANS_TABLE", i, "MKK_HC_ISLENEN_BAKIYE"));

				if (spin.existsKey("TRANS_TABLE", i, "PL_SENDER_MEMBER"))
					arrMap[i].put("PL_SENDER_MEMBER", spin.getAsString("TRANS_TABLE", i, "PL_SENDER_MEMBER"));
				if (spin.existsKey("TRANS_TABLE", i, "PL_SENDER_ACCOUNT"))
					arrMap[i].put("PL_SENDER_ACCOUNT", spin.getAsString("TRANS_TABLE", i, "PL_SENDER_ACCOUNT"));
				if (spin.existsKey("TRANS_TABLE", i, "PL_SENDER_SUBACCOUNT"))
					arrMap[i].put("PL_SENDER_SUBACCOUNT", spin.getAsString("TRANS_TABLE", i, "PL_SENDER_SUBACCOUNT"));
				if (spin.existsKey("TRANS_TABLE", i, "PL_RECEIVER_MEMBER"))
					arrMap[i].put("PL_RECEIVER_MEMBER", spin.getAsString("TRANS_TABLE", i, "PL_RECEIVER_MEMBER"));
				if (spin.existsKey("TRANS_TABLE", i, "PL_RECEIVER_ACCOUNT"))
					arrMap[i].put("PL_RECEIVER_ACCOUNT", spin.getAsString("TRANS_TABLE", i, "PL_RECEIVER_ACCOUNT"));
				if (spin.existsKey("TRANS_TABLE", i, "PL_RECEIVER_SUBACCOUNT"))
					arrMap[i].put("PL_RECEIVER_SUBACCOUNT", spin.getAsString("TRANS_TABLE", i, "PL_RECEIVER_SUBACCOUNT"));
				if (spin.existsKey("TRANS_TABLE", i, "PL_CONTRACT_NO"))
					arrMap[i].put("PL_CONTRACT_NO", spin.getAsString("TRANS_TABLE", i, "PL_CONTRACT_NO"));
				if (spin.existsKey("TRANS_TABLE", i, "PL_REASON"))
					arrMap[i].put("PL_REASON", spin.getAsString("TRANS_TABLE", i, "PL_REASON"));
			}

			for (int i = 0; i < spin.getSize("TRANS_TABLE"); i++) {
				notifListMap.put(arrMap[i].get("MKK_HC_YATIRIMCI_HESAP") + "_" +
						arrMap[i].get("MKK_HC_YATIRIMCI_ALT_HESAP") + "_" +
						arrMap[i].get("MKK_HC_MIC") + "_" +
						arrMap[i].get("MKK_HC_ISIN") + "_" +
						arrMap[i].get("MKK_HC_EK_TANIM") + "-" + i, arrMap[i]);
			}

			int index = spin.getSize("TRANS_TABLE") - 1;
			Map sortedMap = new TreeMap(notifListMap);
			for (Iterator iter = sortedMap.keySet().iterator(); iter.hasNext();) {
				HashMap element = (HashMap) sortedMap.get((String) iter.next());
				spout.put("TRANS_TABLE", index, "MKK_HC_DIST_REF_NO", element.get("MKK_HC_DIST_REF_NO").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_ARACI_KURUM", element.get("MKK_HC_ARACI_KURUM").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_YATIRIMCI_HESAP", element.get("MKK_HC_YATIRIMCI_HESAP").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_YATIRIMCI_ALT_HESAP", element.get("MKK_HC_YATIRIMCI_ALT_HESAP").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_MIC", element.get("MKK_HC_MIC").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_ISIN", element.get("MKK_HC_ISIN").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_EK_TANIM", element.get("MKK_HC_EK_TANIM").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_HACZE_ADET", element.get("MKK_HC_HACZE_ADET").toString());
				spout.put("TRANS_TABLE", index, "MKK_HC_ISLENEN_BAKIYE", element.get("MKK_HC_ISLENEN_BAKIYE").toString());

				if (element.containsKey("PL_SENDER_MEMBER"))
					spout.put("TRANS_TABLE", index, "PL_SENDER_MEMBER", element.get("PL_SENDER_MEMBER").toString());
				if (element.containsKey("PL_SENDER_ACCOUNT"))
					spout.put("TRANS_TABLE", index, "PL_SENDER_ACCOUNT", element.get("PL_SENDER_ACCOUNT").toString());
				if (element.containsKey("PL_SENDER_SUBACCOUNT"))
					spout.put("TRANS_TABLE", index, "PL_SENDER_SUBACCOUNT", element.get("PL_SENDER_SUBACCOUNT").toString());
				if (element.containsKey("PL_RECEIVER_MEMBER"))
					spout.put("TRANS_TABLE", index, "PL_RECEIVER_MEMBER", element.get("PL_RECEIVER_MEMBER").toString());
				if (element.containsKey("PL_RECEIVER_ACCOUNT"))
					spout.put("TRANS_TABLE", index, "PL_RECEIVER_ACCOUNT", element.get("PL_RECEIVER_ACCOUNT").toString());
				if (element.containsKey("PL_RECEIVER_SUBACCOUNT"))
					spout.put("TRANS_TABLE", index, "PL_RECEIVER_SUBACCOUNT", element.get("PL_RECEIVER_SUBACCOUNT").toString());
				if (element.containsKey("PL_CONTRACT_NO"))
					spout.put("TRANS_TABLE", index, "PL_CONTRACT_NO", element.get("PL_CONTRACT_NO").toString());
				if (element.containsKey("PL_REASON"))
					spout.put("TRANS_TABLE", index, "PL_REASON", element.get("PL_REASON").toString());
				index--;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static void call_TOTAL_NOTIFICATION(SP spin, String errorCode, String errorDescription, boolean newTrans) throws KSPException {
		try {
			Set<String> memberSet = new HashSet<>();
			for (int i = 0; i < spin.getSize("HCZ_TABLE"); i++)
				memberSet.add(spin.getAsString("HCZ_TABLE", i, "MKK_HC_ARACI_KURUM"));

			SP notifSp = new SP(spin);
			notifSp.put("MKK_PARAM", KSPConstants.MKK_CODE);
			notifSp.put("SUBJECT_PARAM", "HACİZ İŞLEM BİLDİRİMİ");
			notifSp.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.HACIZ_ISLEMLERI);
			notifSp.put(KSPConstants.MESSAGE_PARAM_PURPOSE, "APPROVE_ATTACHMENT_TOTAL_NOTIF");

			int orderIndex = 1;
			for (String mbrId : memberSet) {
				notifSp.put("MKK_HC_ARACI_KURUM",mbrId);

				call_NOTIFICATION(notifSp, Integer.toString(orderIndex), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, newTrans);
				orderIndex++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void call_NOTIFICATION(SP spin, String orderIndex,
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
	 * Kiymet fiyatini ve tarihini döndürüyor.
	 * 
	 * <br>
	 * Input: ISIN_MIC_OID <br>
	 * Output: SECURITY_PRICE, SECPRICE_DATE
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	public static SP getIsinPriceAndDate(String isinMicOid) throws KSPException {
		SP sp = new SP();
		SP outSp = new SP();
		MkkLogger.log(MkkLevel.INFO, "Haciz için " + isinMicOid + " kıymetinin fiyatı sorgulanmakta.");
		sp.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE);
		sp.put("ISIN_MIC_OID", isinMicOid);
		sp = ServiceExecuter.execute(sp);
		if (!sp.isEmpty())
			outSp.put("SECURITY_PRICE", sp.getAsString("SECURITY_PRICE"));
		else // değer gelmezse sp'de key hataya düşmesin diye boş dönüyor
			throw new KSPException(ErrorConstants.GE053_errorCode, "Bazı kıymetler için kıymet fiyatı tanımlı olmadığından işlem çalıştırılamıyor.");
		if (sp.existsKey("SECPRICE_ORIGINAL_DATE"))
			outSp.put("SECPRICE_ORIGINAL_DATE", sp.getAsString("SECPRICE_ORIGINAL_DATE"));
		else // değer gelmezse sp'de key hataya düşmesin diye boş dönüyor
			throw new KSPException(ErrorConstants.GE053_errorCode, "Bazı kıymetler için kıymet fiyatı tanımlı olmadığından işlem çalıştırılamıyor.");
		return outSp;
	}

	/**
	 * BigDecimal'in kusuratinin olup olmadigini kontrol eder
	 * 
	 * @param number
	 * @return
	 */
	public static boolean hasScale(BigDecimal number) {
		return !number.add(DistressConstants.ZERO.setScale(3))
				.subtract(number.setScale(0, BigDecimal.ROUND_DOWN))
				.equals(DistressConstants.ZERO.setScale(number.scale() > 3 ? number.scale() : 3));

	}

	/**
	 * Kiymetin fon kiymet sinifinda olup olmadigi bilgisini dondurur
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static boolean isFon(String isinMicOid) throws KSPException {
		SP spIsin = new SP();
		spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIsin.put("ISIN_MIC_OID", isinMicOid);
		spIsin = ServiceExecuter.execute(spIsin);
		if (!spIsin.isEmpty()) {
			String secClassCode = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS)
					.put("ISIN", spIsin.get("ISIN").toString()))
					.getAsString("SEC_CLASS_CODE");

			if (secClassCode.equals("Fon")) // fon ise
				return true;
			else
				return false;
		}
		else
			return false;
	}

	@SuppressWarnings("unchecked")
	public static SP getDistressInformationsByRegNoOid(String regNoOid, String mbrId, boolean isTIncluded) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();

			if (StringUtils.isEmpty(mbrId)) {
				queryBuilder.append("select di from DistressInformation di     ");
				queryBuilder.append(" where di.distressInvOid = :registryNoOid ");
				queryBuilder.append("   and di.opStat = 'ON'                   ");
			}
			else {
				queryBuilder.append("select distinct di  ");
				queryBuilder.append("  from DistressInfoRelation dir, DistressList dl, DistressBalance db, Member m, Member m2 ");
				queryBuilder.append("       inner join dir.distInfo di                ");
				queryBuilder.append(" where di.distressInvOid   = :registryNoOid      ");
				queryBuilder.append("   and di.opStat           = 'ON'                ");
				queryBuilder.append("   and dir.referenceNo     = dl.referenceNo      ");
				queryBuilder.append("   and db.distListOid      = dl.objid            ");
				queryBuilder.append("   and db.amount           > 0                   ");
				queryBuilder.append("   and m2.objid            = dl.fromMbrIdOid     ");
				queryBuilder.append("   and m2.mbrId            = :mbrId              "); // Account member
				queryBuilder.append("   and m.objid             = di.usercodeMbrIdOid ");
				queryBuilder.append("   and (m.mbrId = :mbrId or m.mbrId = :mbrIdMkk) "); // Executer member
			}

			if (isTIncluded)
				queryBuilder.append("   and (di.distRemovalFlag <> 'T' or di.distRemovalFlag is null) ");
			
			queryBuilder.append(" order by di.refNo desc ");
			
			Query<DistressInformation> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REGISTRY_NO_OID, regNoOid);
			if (StringUtils.isNotBlank(mbrId)) {
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
				query.setParameter(QUERY_PARAM_MBR_ID_MKK, KSPConstants.MKK_CODE);
			}
			
			List<DistressInformation> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DistressInformation di = list.get(i);
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_INFO_OID      , di.getObjid());
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_REFNO         , di.getRefNo().toString());
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_OFFICE        , di.getExecutiveOffice());
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_FILENO        , di.getFileNo());
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_REASON        , di.getReason());
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_NOTICE_DATE   , MKKDateTimeUtil.formatAsDateSlash(di.getNoticeDate()));
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_CREDIT_AMOUNT , di.getCreditAmount().toString());
				spout.put(PARAM_KEY_DI_LIST, i, PARAM_KEY_DIST_EXPLANATION   , di.getExplanation());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	public static void updateDistressInformationDistRmvFlag(String distInfoOid, String distRmvFlag) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select di from DistressInformation di " +
					"where di.objid = :distInfoOid ");
			query.setParameter("distInfoOid", distInfoOid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException("İlgili Haciz Koyma Kaydı bulunamadı.");
			else {
				DistressInformation di = (DistressInformation) it.next();
				di.setDistRemovalFlag(distRmvFlag);
				session.update(di);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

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

	public static List findRefRelatedDistInfos(BigDecimal referenceNo) throws KSPException {
		Session session = null;
		List infoList = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dir from DistressInfoRelation dir " +
					"where dir.referenceNo = :referenceNo ");
			query.setParameter("referenceNo", referenceNo);
			infoList = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return infoList;
	}

	public static List findRefRelatedDistInfoObjids(BigDecimal referenceNo) throws KSPException {
		Session session = null;
		List infoList = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dir.distInfo.objid from DistressInfoRelation dir " +
					"where dir.referenceNo = :referenceNo ");
			query.setParameter("referenceNo", referenceNo);
			infoList = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return infoList;
	}

	public static BigDecimal findRelatedRefNoByDistInfoList(List infoList) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select distinct dir.referenceNo from DistressInfoRelation dir " +
					"where dir.distInfo.objid = :distInfoOid " +
					"and dir.relatedRefNo = :refCount ");
			query.setParameter("distInfoOid", ((DistressInfoRelation) infoList.get(0)).getDistInfo().getObjid());
			query.setParameter("refCount", new BigDecimal(infoList.size()));
			it = query.iterate();
			while (it.hasNext()) {
				String refNo = it.next().toString();
				Query<?> query_ref = session.createQuery("select dir from DistressInfoRelation dir where dir.referenceNo = :refNo ");
				query_ref.setParameter("refNo", new BigDecimal(refNo));
				List list_ref = query_ref.list();
				boolean isIncluded = false;

				for (int k = 0; k < list_ref.size(); k++) {
					isIncluded = false;
					DistressInfoRelation dir = (DistressInfoRelation) list_ref.get(k);
					int m = 0;
					for (m = 0; m < infoList.size(); m++) {
						DistressInfoRelation dirt = (DistressInfoRelation) infoList.get(m);
						if (dir.getDistInfo().getObjid().equals(dirt.getDistInfo().getObjid()))
							isIncluded = true;
					}
					if (!isIncluded)
						break;
				}
				if (isIncluded)
					return new BigDecimal(refNo);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static BigDecimal findRelatedRefNoByDistInfoObjidList(List infoList) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select distinct dir.referenceNo from DistressInfoRelation dir " +
					"where dir.distInfo.objid = :distInfoOid " +
					"and dir.relatedRefNo = :refCount ");
			query.setParameter("distInfoOid", infoList.get(0).toString());
			query.setParameter("refCount", new BigDecimal(infoList.size()));
			it = query.iterate();
			while (it.hasNext()) {
				String refNo = it.next().toString();
				Query<?> query_ref = session.createQuery("select dir from DistressInfoRelation dir " +
						"where dir.referenceNo = :refNo ");
				query_ref.setParameter("refNo", new BigDecimal(refNo));
				List list_ref = query_ref.list();
				boolean isIncluded = false;

				for (int k = 0; k < list_ref.size(); k++) {
					isIncluded = false;
					DistressInfoRelation dir = (DistressInfoRelation) list_ref.get(k);
					int m = 0;
					for (m = 0; m < infoList.size(); m++) {
						if (dir.getDistInfo().getObjid().equals(infoList.get(m).toString()))
							isIncluded = true;
					}
					if (!isIncluded)
						break;
				}
				if (isIncluded)
					return new BigDecimal(refNo);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static boolean isDistInfoRelatedToReference(String distInfoOid, BigDecimal reference) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dir from DistressInfoRelation dir " +
					"where dir.referenceNo = :referenceNo ");
			query.setParameter("referenceNo", reference);
			it = query.iterate();
			while (it.hasNext()) {
				DistressInfoRelation dir = (DistressInfoRelation) it.next();
				if (dir.getDistInfo().getObjid().equals(distInfoOid))
					return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return false;
	}

	public static DistressList _getDefinedDistressList(String distListOid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dl from DistressList dl " +
					"where dl.objid = :objid ");
			query.setParameter("objid", distListOid);
			it = query.iterate();
			while (it.hasNext()) {
				return ((DistressList) it.next());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static DistressInformation _getDefinedDistressInformation(String distInfoOid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select di from DistressInformation di " +
					"where di.objid = :objid ");
			query.setParameter("objid", distInfoOid);
			it = query.iterate();
			while (it.hasNext()) {
				return ((DistressInformation) it.next());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static DistressList findSourceDistressList(String distListOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			DistressList disList = session.get(DistressList.class, distListOid);

			ArrayList<String> distListOidList = new ArrayList<>();

			StringBuilder logBuilder = new StringBuilder();
			while (StringUtils.isNotEmpty(disList.getRelatedDlOid())) {
				distListOidList.add(disList.getObjid());
				String dlOid = disList.getRelatedDlOid();
				if (distListOidList.contains(dlOid)) {
					logBuilder.append("Haciz kayıtlarında döngü oluşmaktadır, kayıtları kontrol ediniz!");
					logBuilder.append("\n\n Gelen distListOid : " + distListOid);
					logBuilder.append("\n\n Soruna neden olan distListOid : " + disList.getObjid());
					logBuilder.append("\n\n distListOidList : ");
					logBuilder.append("\n ------------------- ");
					for (String tempDistListOid : distListOidList)
						logBuilder.append("\n " + tempDistListOid);

					MkkLogger.log(MkkLevel.FATAL, logBuilder.toString());

					throw new KSPException(ErrorConstants.HC067_errorCode, "Haciz kayitlarinda dongu olusmaktadir, kayitlari kontrol ediniz!");
				}

				disList = session.get(DistressList.class, dlOid);
			}

			return disList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static DistressList findRelatedDistList(BigDecimal referenceNo, DistressList distList) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			DistressList srcDisList = distList.getObjid() == null
					? (distList.getRelatedDlOid() == null ? distList : findSourceDistressList(distList.getRelatedDlOid()))
					: findSourceDistressList(distList.getObjid());
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select dl from DistressList dl " +
					"where dl.referenceNo = :referenceNo ");
			query.setParameter("referenceNo", referenceNo);
			it = query.iterate();
			while (it.hasNext()) {
				DistressList dl = (DistressList) it.next();
				DistressList srcdl = findSourceDistressList(dl.getObjid());

				if (srcDisList.getInvRegNoOid().equals(srcdl.getInvRegNoOid()) &&
						srcDisList.getFromMbrIdOid().equals(srcdl.getFromMbrIdOid()) &&
						srcDisList.getFromCsdAccIdOid().equals(srcdl.getFromCsdAccIdOid()) &&
						srcDisList.getFromSubAccIdOid().equals(srcdl.getFromSubAccIdOid()) &&
						((srcDisList.getPlListOid() == null && srcdl.getPlListOid() == null) ||
								(srcDisList.getPlListOid() != null && srcdl.getPlListOid() != null
										&& srcDisList.getPlListOid().equals(srcdl.getPlListOid()))))
					return dl;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static SP getDistressListSourceDetail(DistressList distList) throws KSPException {
		SP spout = new SP();
		String memberId = "", memberTitle = "", mbrAccNo = "", subAccCode = "";
		try {
			DistressList srcdl = findSourceDistressList(distList.getObjid());
			SP mbrSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
					.put("OID", srcdl.getFromMbrIdOid()));
			memberId = mbrSp.getAsString("MBR_ID");
			memberTitle = mbrSp.getAsString("MBR_TITLE");

			SP accSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
					.put("OID", srcdl.getFromCsdAccIdOid()));
			mbrAccNo = accSp.getAsString("ACC_NO");

			SP subAccSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
					.put("subAccOid", srcdl.getFromSubAccIdOid()));
			subAccCode = subAccSp.getAsString("subAccCode");

			spout.put("MEMBER_ID", memberId);
			spout.put("MEMBER_TITLE", memberTitle);
			spout.put("MBR_ACC_NO", mbrAccNo);
			spout.put("SUB_ACC_CODE", subAccCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP findDistBalanceByDistInfo(String distInfoOid) throws KSPException {
		Session session = null;
		Iterator it = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select db from DistressBalance db, DistressList dl " +
					"where db.distListOid = dl.objid " +
					"and dl.referenceNo in (select dir.referenceNo from DistressInfoRelation dir " +
					"where dir.distInfo.objid = :distInfoOid ) " +
					"and db.amount > 0 " +
					"order by db.isinsMicOid ");
			query.setParameter("distInfoOid", distInfoOid);
			it = query.iterate();
			int size = 0;
			String mbrList = "";
			String hkList = "";
			while (it.hasNext()) {
				DistressBalance db = (DistressBalance) it.next();
				DistressList dl = _getDefinedDistressList(db.getDistListOid());
				DistressList srcdl = findSourceDistressList(db.getDistListOid());

				String plSdrMbr = "", plSdrMbrTitle = "";
				if (dl.getPlListOid() != null) {
					SP plSp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
							.put("PL_LIST_OID", dl.getPlListOid()));
					String sdrMbrOid = plSp.getAsString("SENDER_MEMBER");

					SP mbrSp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
							.put("OID", sdrMbrOid));
					plSdrMbr = mbrSp.getAsString("MBR_ID");
					plSdrMbrTitle = mbrSp.getAsString("MBR_TITLE");

					if (mbrList.indexOf(plSdrMbr + "-") == -1)
						mbrList += plSdrMbr + "-" + plSdrMbrTitle + ",";

					spout.put("MKK_HC_TABLO", size, "UYE_KODU", plSdrMbr);
				}
				else {
					SP mbrSp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
							.put("OID", dl.getFromMbrIdOid()));

					if (mbrList.indexOf(mbrSp.getAsString("MBR_ID") + "-") == -1)
						mbrList += mbrSp.getAsString("MBR_ID") + "-" + mbrSp.getAsString("MBR_TITLE") + ",";

					spout.put("MKK_HC_TABLO", size, "UYE_KODU", mbrSp.getAsString("MBR_ID"));
				}

				SP subaccSp = new SP();
				subaccSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				subaccSp.put("subAccOid", srcdl.getFromSubAccIdOid());
				subaccSp = ServiceExecuter.execute(subaccSp);
				if (!subaccSp.isEmpty()) {
					if (subaccSp.getAsString("subAccCode").equals(KSPConstants.OPPOSE_ALT_HESABI))
						spout.put("IS_ODEME_YASAKLI", true);
				}

				SP isinmicSp = new SP();
				isinmicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				String isinMicOid = db.getIsinsMicOid();
				isinmicSp.put("ISIN_MIC_OID", isinMicOid);
				isinmicSp = ServiceExecuter.execute(isinmicSp);
				if (!isinmicSp.isEmpty()) {
					spout.put("MKK_HC_TABLO", size, "MIC", isinmicSp.get("MIC").toString());
					spout.put("MKK_HC_TABLO", size, "ISIN", isinmicSp.get("ISIN").toString());
					spout.put("MKK_HC_TABLO", size, "ISIN_DESC", isinmicSp.get("ISIN_DESC").toString());
					spout.put("MKK_HC_TABLO", size, "ISIN_MIC_OID", isinMicOid);
					spout.put("MKK_HC_TABLO", size, "ISSUER_MBR_OID", isinmicSp.get("ISSUER_MBR_OID").toString());
					spout.put("MKK_HC_TABLO", size, "EXCH_CODE", isinmicSp.get("EXCH_CODE").toString());
				}


				SP secclassSp = new SP();
				secclassSp.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
				secclassSp.put("ISIN_MIC_OID", db.getIsinsMicOid());
				secclassSp = ServiceExecuter.execute(secclassSp);
				if (!secclassSp.isEmpty()) {
					spout.put("MKK_HC_TABLO", size, "SEC_CLASS_CODE", secclassSp.get("SEC_CLASS_CODE").toString());
				}

				SP adddefSp = new SP();
				adddefSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				adddefSp.put("ADD_DEF_OID", db.getSecAddDefOid());
				adddefSp = ServiceExecuter.execute(adddefSp);
				if (!adddefSp.isEmpty()) {
					spout.put("MKK_HC_TABLO", size, "EK_TANIM", adddefSp.get("ADD_DEF_CODE").toString());
					spout.put("MKK_HC_TABLO", size, "ADD_DEF_OID", db.getSecAddDefOid());
				}

				spout.put("MKK_HC_TABLO", size, "ADET", db.getAmount().toString());

				if (hkList.indexOf(isinmicSp.get("ISIN").toString() + " ") == -1) {
					if (isIsinMicActive("", "", isinMicOid)) {
						BigDecimal wpRatio = new BigDecimal(0), wopRatio = new BigDecimal(0);
						String tarih = "";
						Query<?> query_sri = session.createQuery("select ruInfo.objid, ruInfo.transDate from RightUsingInfo ruInfo " +
								"where ruInfo.isinMicOid = :isinMicOid " +
								"and ruInfo.transDate > to_date(:today, 'yyyymmdd') " +
								"and ruInfo.opStat in ('ON', 'OL') " +
								"order by ruInfo.transDate ");
						query_sri.setParameter("isinMicOid", db.getIsinsMicOid());
						query_sri.setParameter("today", new MKKDateTime(true).toDateString());
						List list_sri = query_sri.list();
						for (int g = 0; g < list_sri.size(); g++) {
							Object[] obj = (Object[]) list_sri.get(g);
							String ruInfoOid = obj[0].toString();
							tarih = new MKKDateTime(obj[1].toString()).toDateString("/");
							Query<?> query_wp = session.createQuery("select ruwp.ruRatio from RuInfoWithPrice ruwp " +
									"where ruwp.ruRefOid = :ruInfoOid ");
							query_wp.setParameter("ruInfoOid", ruInfoOid);
							List list_wp = query_wp.list();
							if (list_wp.size() > 0) {
								wpRatio = new BigDecimal(list_wp.get(0).toString());
							}
							Query<?> query_wop = session.createQuery("select ruwop.ruRatio from RuInfoWOPrice ruwop " +
									"where ruwop.ruRefOid = :ruInfoOid ");
							query_wop.setParameter("ruInfoOid", ruInfoOid);
							List list_wop = query_wop.list();
							if (list_wop.size() > 0) {
								wopRatio = new BigDecimal(list_wop.get(0).toString());
							}
							if (wpRatio.compareTo(new BigDecimal(0)) == 1 || wopRatio.compareTo(new BigDecimal(0)) == 1)
								hkList += isinmicSp.get("ISIN").toString() + "       " + tarih + "                                      " +
										wpRatio.setScale(5).toString() + "              " + wopRatio.setScale(5).toString() + "\r\n";
						}
					}
					else
						MkkLogger.log(MkkLevel.INFO, "isinMicOid: " + isinMicOid + " aktif kiymet degil");
				}
				size++;
				HibernateUtil.evict(db);
			}
			if (!mbrList.equals("")) {
				mbrList = mbrList.substring(0, mbrList.length() - 1);
				spout.put("MBR_LIST", mbrList);
			}
			if (!hkList.equals(""))
				spout.put("HK_LIST", hkList);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	public final static boolean isIsinMicActive(String mic, String isin, String isinMicOid) throws KSPException {
		if ("".equals(isinMicOid)) {
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("MIC", mic);
			spIsinMic.put("ISIN", isin);
			SP resSP = ServiceExecuter.execute(spIsinMic);
			isinMicOid = resSP.existsKey("ISIN_MIC_OID") ? resSP.getAsString("ISIN_MIC_OID") : "";
			if ("".equals(isinMicOid))
				MkkLogger.log(MkkLevel.INFO, "isinMicOid: null");
		}

		if (!"".equals(isinMicOid)) {
			SP spSec = new SP();
			spSec.setServiceName(MksServiceEnum.SECURITIES_IS_ISIN_MIC_ACTIVE);
			spSec.put("ISIN_MIC_OID", isinMicOid);
			SP resSP = ServiceExecuter.execute(spSec);
			return resSP.get("IS_ACTIVE").toBoolean();
		}

		return false;
	}

	/**
	 * return related distress infos of reference
	 * 
	 * @param refNo
	 * @return
	 * @throws KSPException
	 */

	private static boolean getDistInfoRelatedDistressByRefNo(String refNo) throws KSPException {
		Session session = null;
		Iterator it_ref = null;
		boolean isMKK = false;
		try {
			session = HibernateUtil.getSession();
			Query<?> query_ref = session.createQuery("select dir from DistressInfoRelation dir " +
					"where dir.referenceNo = :refNo ");
			query_ref.setParameter("refNo", new BigDecimal(refNo));
			it_ref = query_ref.iterate();

			while (it_ref.hasNext()) {
				DistressInfoRelation dir = (DistressInfoRelation) it_ref.next();
				if (ServiceExecuter
						.execute(
								new SP().setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER).put("USER_CODE", dir.getDistInfo().getUsercode()))
						.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
					isMKK = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it_ref);

		}
		return isMKK;
	}

	/**
	 * return related distress info by distressListOid
	 * 
	 * @param distListOid
	 * @return
	 * @throws KSPException
	 */

	private static boolean getDistInfoRelatedDistressByDisyListOid(String distListOid) throws KSPException {
		Session session = null;
		boolean isMKK = false;
		Object obj[] = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query_ref = session.createQuery("select dt.relatedRefOid,di.usercode from DistressTransactions dt,DistressInformation di  " +
					"where dt.distListOid = :distListOid and dt.relatedRefOid = di.objid");
			query_ref.setParameter("distListOid", distListOid);
			List list_ref = query_ref.list();

			for (int i = 0; i < list_ref.size(); i++) {
				obj = (Object[]) list_ref.get(i);
				if (ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER).put("USER_CODE", obj[1].toString()))
						.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {
					isMKK = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return isMKK;
	}

	/**
	 * Güncel haciz bakiyelerini dönen metod
	 * 
	 * @param fileNo
	 * @param sender
	 * @param distType
	 * @return
	 * @throws KSPException
	 */
	public static SP getCurrentDistressBalance(SP inSp) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		String fileNo = inSp.getAsString("FILENO");
		String sender = inSp.getAsString("SENDER");
		String distType = inSp.getAsString("DISTTYPE");
		BigDecimal totalTLAmount = new BigDecimal("0");
		BigDecimal totalAmount = new BigDecimal("0");
		BigDecimal secPrice = null;
		int index = 0;
		Query<?> query = null;
		try {
			session = HibernateUtil.getSession();
			if (distType.equals(DistressConstants.E_HACIZ_KARARI_DHA_KOD) || distType.equals(DistressConstants.E_SGK_HACIZ_KARARI_DHA_KOD)) {
				query = session.createQuery(
						"select distinct disInfoRel.referenceNo from DistressInfoRelation disInfoRel where disInfoRel.distInfo.taxOffice =:sender and disInfoRel.distInfo.fileNo =:fileno and disInfoRel.distInfo.distType =:disType");
				query.setParameter("fileno", fileNo);
				query.setParameter("sender", sender);
				query.setParameter("disType", distType);
			}
			else {
				query = session.createQuery(
						"select distinct disInfoRel.referenceNo from DistressInfoRelation disInfoRel where disInfoRel.distInfo.executiveOffice =:sender and disInfoRel.distInfo.fileNo =:fileno");
				query.setParameter("fileno", fileNo);
				query.setParameter("sender", sender);
			}
			List referenceList = query.list();
			for (int i = 0; i < referenceList.size(); i++) {
				BigDecimal reference = (BigDecimal) referenceList.get(i);
				/**
				 * Hacizdeki bakiyeyi bulmak için
				 */
				query = session.createQuery(
						"select disBalance from DistressList disList,DistressBalance disBalance where disList.referenceNo =:reference and disBalance.distListOid = disList.objid and disBalance.amount > 0");
				query.setParameter("reference", reference);
				Iterator itBalance = query.iterate();
				while (itBalance.hasNext()) {
					DistressBalance disBalance = (DistressBalance) itBalance.next();
					outSP.put("BAL_TABLE", index, "ISIN_MIC_OID", disBalance.getIsinsMicOid());
					outSP.put("BAL_TABLE", index, "ADD_DEF_CODE_OID", disBalance.getSecAddDefOid());
					Query qList = session.createQuery("select distList from DistressList distList where distList.objid =:objid ");
					qList.setParameter("objid", disBalance.getDistListOid());
					List distList = qList.list();
					/**
					 * Rehin kısmı için rehinden hesap numarasını almak için PlList tablosuna gidilmekte
					 */
					if (!StringUtils.isEmpty(((DistressList) distList.get(0)).getPlListOid())) {
						Query qPlList = session.createQuery("select plList from PlList plList where plList.objid =:objid ");
						qPlList.setParameter("objid", ((DistressList) distList.get(0)).getPlListOid());
						List plList = qPlList.list();
						outSP.put("BAL_TABLE", index, "CSD_ACC_ID_OID", ((PlList) plList.get(0)).getAccountBySdrAccIdOid());
					}
					else
						outSP.put("BAL_TABLE", index, "CSD_ACC_ID_OID", ((DistressList) distList.get(0)).getFromCsdAccIdOid());
					outSP.put("BAL_TABLE", index, "MBR_ID_OID", ((DistressList) distList.get(0)).getFromMbrIdOid());
					outSP.put("BAL_TABLE", index, "SUB_ACC_ID_OID", getSubAccFromCode(KSPConstants.HACZ));
					outSP.put("BAL_TABLE", index, "AMOUNT", disBalance.getAmount());
					outSP.put("BAL_TABLE", index, "BALANCE_OID", disBalance.getObjid());
					outSP.put("BAL_TABLE", index, "GK", "0");
					secPrice = disBalance.getAmount()
							.multiply(new BigDecimal((getIsinPriceAndDate(disBalance.getIsinsMicOid()).getAsString("SECURITY_PRICE"))));
					outSP.put("BAL_TABLE", index, "AMOUNT_TRL", secPrice);
					totalTLAmount = totalTLAmount.add(secPrice);
					totalAmount = totalAmount.add(disBalance.getAmount());
					index++;
					HibernateUtil.evict(disBalance);
				}

			}

			outSP.put("TOTAL_TRL_AMOUNT", totalTLAmount);
			outSP.put("TOTAL_AMOUNT", totalAmount);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return outSP;
	}

	/**
	 * Yatırımcının hacizli bakiyesi ile sistemdeki bakiyesi arasındaki farkı bulan metod
	 * 
	 * @param currentDistressBalance
	 * @param dormantSP
	 * @return
	 */
	public static SP takeBalanceDiff(SP currentDistressBalance, SP dormantSP, String hbno, String vdkod) throws KSPException {
		SP tempSP = new SP();
		SP outSP = new SP();
		int index = 0;
		boolean mulkiBakiyeVar = false;
		BigDecimal constZero = new BigDecimal("0");
		BigDecimal hacizAmount = new BigDecimal("0");
		BigDecimal digerAmount = new BigDecimal("0");
		BigDecimal amount = new BigDecimal("0");
		for (int i = 0; i < dormantSP.getSize("TABLE"); i++) {
			mulkiBakiyeVar = false;
			String csd_acc_id_oid = dormantSP.getAsString("TABLE", i, "ACC_OID");
			tempSP.clear();
			tempSP.put("ACCOUNT_OID", csd_acc_id_oid);
			tempSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSP.put("GET_ALL_BALANCES", "");
			tempSP = ServiceExecuter.execute(tempSP);
			if (new BigDecimal(tempSP.getAsString("BALANCE_COUNT")).compareTo(constZero) == 1) {
				for (int j = 0; j < tempSP.getSize("BALANCE"); j++) {
					if (!tempSP.get("BALANCE", j, "BALANCE").toString().equals("0")) {
						SP subTemp = new SP().put("subAccOid", tempSP.getAsString("BALANCE", j, "SUBACCOUNT_OID"));
						subTemp = getSubAccountFromOid(subTemp);
						if (subTemp.getAsString("subAccCode").equals(KSPConstants.HACZ)) {
							hacizAmount = hacizAmount.add(tempSP.get("BALANCE", j, "BALANCE").toBigDecimal());
						}
						else {
							if (!subTemp.getAsString("subAccCode").equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
								digerAmount = digerAmount.add(tempSP.get("BALANCE", j, "BALANCE").toBigDecimal());
						}
					}
				}
			}

			for (int k = 0; k < currentDistressBalance.getSize("BAL_TABLE"); k++) {
				if (dormantSP.getAsString("TABLE", i, "ACC_OID").equals(currentDistressBalance.get("BAL_TABLE", k, "CSD_ACC_ID_OID").toString()))
					amount = amount.add(currentDistressBalance.get("BAL_TABLE", k, "AMOUNT").toBigDecimal());
			}

			tempSP.clear();
			tempSP.setServiceName(MksServiceEnum.MKK_RT_IS_ACCOUNT_IN_PL);
			tempSP.put("ACCOUNT_OID", csd_acc_id_oid);
			SP spPlBalances = ServiceExecuter.execute(tempSP);
			if (spPlBalances.get("MKK_RT_RESULT").toBoolean()) {
				mulkiBakiyeVar = true;
			}

			if ((digerAmount.compareTo(constZero) > 0) || mulkiBakiyeVar || (hacizAmount.compareTo(amount) > 0)) {
				outSP.put("TABLE", index, "MBR_ID", dormantSP.getAsString("TABLE", i, "MBR_ID"));
				outSP.put("TABLE", index, "MBR_ACC_NO", dormantSP.getAsString("TABLE", i, "MBR_ACC_NO"));
				outSP.put("TABLE", index, "ACC_OID", dormantSP.get("TABLE", i, "ACC_OID").toString());
				outSP.put("TABLE", index, "ACC_BAN_STAT", dormantSP.getAsString("TABLE", i, "ACC_BAN_STAT"));
				outSP.put("TABLE", index, "JOINT_ACC", dormantSP.getAsString("TABLE", i, "JOINT_ACC"));
				outSP.put("TABLE", index, "PARTNER_PCT", dormantSP.getAsString("TABLE", i, "PARTNER_PCT"));
				outSP.put("TABLE", index, "H_CHK", dormantSP.getAsString("TABLE", i, "H_CHK"));
				outSP.put("TABLE", index, "R_CHK", dormantSP.getAsString("TABLE", i, "R_CHK"));
				outSP.put("TABLE", index, "REGNO", dormantSP.getAsString("TABLE", i, "REGNO"));
				index++;
			}
		}
		return outSP;
	}



	/**
	 * hesap objidsinden hesap kaydı dönen servisi çağırır
	 * 
	 * @param accOid hesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getAccountSP(String accOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spAcc.put("OID", accOid);
		return ServiceExecuter.execute(spAcc);

	}

	/**
	 * hesap objidsinden hesap kaydı dönen servisi çağırır
	 * 
	 * @param accOid hesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getAccountSP(String accNo, String mbrId) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spAcc.put("ACC_NO", accNo);
		spAcc.put("MEMBER_ID", mbrId);
		return ServiceExecuter.execute(spAcc);

	}

	/**
	 * althesap objidsinden althesap kaydı dönen servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getSubAccountSP(String subAccOid) throws KSPException {
		SP spSubAcc = new SP();
		spSubAcc.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		spSubAcc.put("subAccOid", subAccOid);
		return ServiceExecuter.execute(spSubAcc);
	}

	public static SP getAccountUpdateSP(String accNo, String mbrId) throws Exception {

		SP spOut = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select au from AccountUpdate as au where au.updatedMemberByMbrIdOid.mbrId = :mbrId and au.oldAccNo = :oldAccNo ");
			query.setParameter("mbrId", mbrId);
			query.setParameter("oldAccNo", accNo);
			List<?> lstAccUpdt = query.list();

			if (lstAccUpdt.size() > 0) {
				AccountUpdate accUpt = (AccountUpdate) lstAccUpdt.get(0);
				accNo = accUpt.getNewAccNo();
			}

			spOut = getAccountSP(accNo, mbrId);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * isinmic objidsinden isinmic kaydı dönen servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getIsinMicSP(String isinMicOid) throws KSPException {
		return getIsinMicSP(isinMicOid, "", "");
	}

	/**
	 * isinmic objidsinden isinmic kaydı dönen servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getIsinMicSP(String isinMicOid, String isin) throws KSPException {
		return getIsinMicSP("", "", isin);
	}

	/**
	 * isinmic objidsinden isinmic kaydı dönen servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getIsinMicSP(String isinMicOid, String mic, String isin) throws KSPException {
		SP spIsinMic = new SP();
		spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		if (!"".equals(isinMicOid))
			spIsinMic.put("ISIN_MIC_OID", isinMicOid);
		if (!"".equals(isin))
			spIsinMic.put("ISIN", isin);
		if (!"".equals(mic))
			spIsinMic.put("MIC", mic);
		return ServiceExecuter.execute(spIsinMic);
	}

	/**
	 * isinmic objidsinden isinmic kaydı dönen servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getMicSP(String mic) throws KSPException {
		SP micSp = new SP();
		micSp.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		micSp.put("MIC", mic);
		return ServiceExecuter.execute(micSp);
	}

	/**
	 * isindan kıymet sınıfını döndüren servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getSecClassSP(String isin) throws KSPException {
		SP spSecClass = new SP();
		spSecClass.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		spSecClass.put("ISIN", isin);
		return ServiceExecuter.execute(spSecClass);
	}

	/**
	 * ek tanım objidsinden ek tanım kaydını döndüren servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getAddDefSP(String addDefOid) throws KSPException {
		return getAddDefSP(addDefOid, "");
	}

	/**
	 * ek tanım objidsinden ek tanım kaydını döndüren servisi çağırır
	 * 
	 * @param subAccOid althesap objidsi
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getAddDefSP(String addDefOid, String addDefCode) throws KSPException {
		SP spAddDef = new SP();
		spAddDef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);

		if (!"".equals(addDefOid))
			spAddDef.put("ADD_DEF_OID", addDefOid);
		if (!"".equals(addDefCode))
			spAddDef.put("ADD_DEF_CODE", addDefCode);
		return ServiceExecuter.execute(spAddDef);
	}

	/**
	 * sicil no'sundan sicil kaydını çeken servisi çağırır
	 * 
	 * @param regNo
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getAllAccountsSP(String regNo) throws KSPException {
		SP spInv = new SP();
		spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
		spInv.put("CRI_REG_NO", regNo);
		spInv.put("INV_STAT", "ALL");
		return ServiceExecuter.execute(spInv);
	}

	/**
	 * Dist_info objidsinden dist_info kaydını döner
	 * 
	 * @param distInfoOid
	 * @return
	 * @throws KSPException
	 */

	public static DistressInformation getDistInfo(String distInfoOid) throws KSPException {
		Session session = null;
		DistressInformation di = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select di from DistressInformation di where di.objid = :distInfoOid ");
			query.setParameter("distInfoOid", distInfoOid);
			List list = query.list();
			if (list.size() == 1) {
				di = (DistressInformation) list.get(0);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return di;
	}

	/**
	 * Dist_list objidsinden dist_list kaydını döner
	 * 
	 * @param distListOid
	 * @return
	 * @throws KSPException
	 */
	public static DistressList getDistList(String distListOid) throws KSPException {
		DistressList distList = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dl from DistressList dl " +
					"where dl.objid = :objid ");
			query.setParameter("objid", distListOid);
			List list = query.list();

			if (list.size() == 1) {
				distList = (DistressList) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return distList;
	}

	/**
	 * Hacize ait DISTRESS ONLINE CONFORMITIES tablosunda hareketsiz halde hesap olup olmadıgını kontrol eden metod.
	 * 
	 * @param distFileNo
	 * @param executiveOffice
	 * @return
	 * @throws KSPException
	 */
	public static boolean isDistressExistInDıstOnlineConformities(String distFileNo, String executiveOffice, String registryNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean firstCondition;
			boolean secondCondition;
			int regNo = Integer.parseInt(registryNo);
			Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc,Investor inv "
					+ "where doc.recStat =:recStat "
					+ "and doc.opStat  =:opStat "
					+ "and doc.fileNo  =:fileNo "
					+ "and doc.invRegNoOid =inv.objid "
					+ "and inv.registryNo=:registryNo  "
					+ "and doc.executiveOffice =:executiveOffice ");
			query.setParameter("recStat", KSPConstants.ACTIVE);
			query.setParameter("opStat", DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			query.setParameter("fileNo", distFileNo);
			query.setParameter("registryNo", regNo);
			query.setParameter("executiveOffice", executiveOffice);
			if (query.list().size() > 0)
				firstCondition = true;
			else
				firstCondition = false;
			Query<?> query2 = session.createQuery("select doc from DistressOnlineConformity doc,Investor inv "
					+ "where doc.recStat =:recStat "
					+ "and (doc.opStat  !=:opStat and doc.opStat  !=:opStat2) "
					+ "and doc.fileNo  =:fileNo "
					+ "and doc.invRegNoOid =inv.objid "
					+ "and inv.registryNo=:registryNo  "
					+ "and doc.executiveOffice =:executiveOffice ");
			query2.setParameter("recStat", KSPConstants.ACTIVE);
			query2.setParameter("opStat", DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			query2.setParameter("opStat2", DistressConstants.STAT_HC_ONLINE_CONFORM_HC10);
			query2.setParameter("fileNo", distFileNo);
			query2.setParameter("registryNo", regNo);
			query2.setParameter("executiveOffice", executiveOffice);
			if (query2.list().size() > 0)
				secondCondition = false;
			else
				secondCondition = true;
			return (firstCondition && secondCondition);

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return false;
	}

	/**
	 * Hacize ait DISTRESS ONLINE CONFORMITIES tablosunda hareketsiz halde hesap olup olmadıgını kontrol eden metod.
	 * 
	 * @param distFileNo
	 * @param executiveOffice
	 * @return
	 * @throws KSPException
	 */
	public static boolean isDistressExistInDıstOnlineConformities(String distFileNo, String executiveOffice) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean firstCondtion;
			boolean secondCondtion;
			Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc "
					+ "where doc.recStat =:recStat "
					+ "and doc.opStat  =:opStat "
					+ "and doc.fileNo  =:fileNo "
					+ "and doc.executiveOffice =:executiveOffice ");
			query.setParameter("recStat", KSPConstants.ACTIVE);
			query.setParameter("opStat", DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			query.setParameter("fileNo", distFileNo);
			query.setParameter("executiveOffice", executiveOffice);
			if (query.list().size() > 0)
				firstCondtion = true;
			else
				firstCondtion = false;
			Query<?> query2 = session.createQuery("select doc from DistressOnlineConformity doc "
					+ "where doc.recStat =:recStat "
					+ "and (doc.opStat  !=:opStat and doc.opStat  !=:opStat2) "
					+ "and doc.fileNo  =:fileNo "
					+ "and doc.executiveOffice =:executiveOffice ");
			query2.setParameter("recStat", KSPConstants.ACTIVE);
			query2.setParameter("opStat", DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);
			query2.setParameter("opStat2", DistressConstants.STAT_HC_ONLINE_CONFORM_HC10);
			query2.setParameter("fileNo", distFileNo);
			query2.setParameter("executiveOffice", executiveOffice);
			if (query2.list().size() > 0)
				secondCondtion = false;
			else
				secondCondtion = true;
			return (firstCondtion && secondCondtion);

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return false;
	}

	public static List findRelatedDistInfoByFileNoAndExecutiveOfficeKod(String fileNo, String executiveOffice, String vdKod) throws KSPException {
		Session session = null;
		List infoList = null;
		try {
			session = HibernateUtil.getSession();
			String q = "select di from DistressInformation di where di.opStat=:Onay  and di.fileNo =:fileNo ";

			if (!"".equals(executiveOffice))
				q += "and di.executiveOffice = :executiveOffice ";
			if (!"".equals(vdKod))
				q += "and di.taxOffice=:vdKod ";

			Query<?> query = session.createQuery(q);

			if (!"".equals(executiveOffice))
				query.setParameter("executiveOffice", executiveOffice);
			if (!"".equals(vdKod))
				query.setParameter("vdKod", vdKod);

			query.setParameter("fileNo", fileNo);
			query.setParameter("Onay", "ON");
			infoList = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return infoList;
	}

	// SERVICE_GET_DISTRESS_REMOVE_LIST
	@MksService(serviceName = MksServiceEnum.SERVICE_GET_DISTRESS_REMOVE_LIST)
	public SP getDistressRemoveList(SP spIn) throws KSPException {
		Session session = null;
		List listAll = new ArrayList<>();
		SP returnBalanceSp = new SP();
		// HC12 CSV işleminde sicilNo bilgisi kullanılarak veri çekilecektir.
		String regNoOid = spIn.existsKey("INV_OID") ? spIn.getAsString("INV_OID") : "";
		String hesapNoOid = spIn.existsKey("ACC_OID") ? spIn.getAsString("ACC_OID") : "";
		String isinsMicOid = spIn.existsKey("ISIN_MIC_OID") ? spIn.getAsString("ISIN_MIC_OID") : "";
		String secAddDefOid = spIn.existsKey("ADD_DEF_CODE_OID") ? spIn.getAsString("ADD_DEF_CODE_OID") : "";
		String memberOid = spIn.existsKey("MBR_OID") ? spIn.getAsString("MBR_OID") : "";
		BigDecimal hcztutar = spIn.existsKey("PRICE") ? new BigDecimal(spIn.getAsString("PRICE")) : new BigDecimal(0);
		BigDecimal amount = spIn.existsKey("AMOUNT") ? new BigDecimal(spIn.getAsString("AMOUNT")) : new BigDecimal(0);

		String fileNo = spIn.getAsString("FILE_NO");
		String executiveOffice = spIn.existsKey("EXECUTIVE_OFFICE") ? spIn.getAsString("EXECUTIVE_OFFICE") : "";
		String vdKod = spIn.existsKey("VD_KOD") ? spIn.getAsString("VD_KOD") : "";
		String distRemoveType = spIn.existsKey("DIST_RMV_TYPE") ? spIn.getAsString("DIST_RMV_TYPE") : "";

		try {

			// Kiymet fiyatini ve tarihini döndürüyor.
			SP kiymetSP = getIsinPriceAndDate(isinsMicOid);
			BigDecimal fiyat = new BigDecimal(kiymetSP.getAsString("SECURITY_PRICE")).setScale(3, BigDecimal.ROUND_DOWN);
			if (fiyat.compareTo(new BigDecimal(0).setScale(3)) == 0)
				MkkLogger.log(MkkLevel.INFO, "ISIN_MIC_OID: " + isinsMicOid + " kıymet fiyatı 0 !!!!");
			// CSV den geliyor ise adet değeri dikkate alınacak
			session = HibernateUtil.getSession();
			BigDecimal totalBalAmount = new BigDecimal(0);

			SP securitySp = getIsinMicSP(isinsMicOid);
			String secClassCode = getSecClassSP(securitySp.getAsString("ISIN")).getAsString("SEC_CLASS_CODE");

			MkkLogger.log(MkkLevel.INFO, "ISIN_MIC_OID: " + isinsMicOid + " kıymet sınıfı: " + secClassCode + " kiymet fiyati: " + fiyat);

			// ----------------------------------------------------------------------------------------------------
			// Haciz konmuş bakiye aşağıdaki gibi 2 farklı yerde bulunabilir;
			// (Genel Kurul kısmı çıkarılmıştır !)
			//
			// 1) Rehin yoksa; (DistList.plListOid => null)
			// Bakiye Dist_List'teki gönderen hesapta (DistList.fromCsdAccIdOid)
			// olabilir.
			//
			// 2) Rehin varsa; (DistList.plListOid => not null)
			// Bakiye Pl_list'teki gönderen hesapta
			// (PlList.accountBySdrAccIdOid) olabilir.
			// -----------------------------------------------------------------------------------------------------

			List<Object[]> balanceList = new ArrayList<Object[]>();

			// ------------- Rehin ve Genel Kurul yok -------------//
			String qNoPlNoGkStr = "select dl.referenceNo, db " +
					"from DistressBalance db, DistressList dl ";

			if (!"".equals(regNoOid))
				qNoPlNoGkStr += ",Investor inv ";

			qNoPlNoGkStr += "where db.distListOid=dl.objid " +
					"and db.amount > 0 " +
					"and dl.fromMbrIdOid=:memberOid " +
					"and dl.fromCsdAccIdOid=:hesapNoOid " +
					"and db.isinsMicOid=:isinsMicOid " +
					"and db.secAddDefOid =:secAddDefOid " +
					"and dl.plListOid is null ";

			if (!"".equals(regNoOid))
				qNoPlNoGkStr += "and dl.invRegNoOid =inv.objid and inv.objid=:regNoOid ";

			Query qNoPlNoGk = session.createQuery(qNoPlNoGkStr);

			qNoPlNoGk.setParameter("hesapNoOid", hesapNoOid);
			qNoPlNoGk.setParameter("isinsMicOid", isinsMicOid);
			qNoPlNoGk.setParameter("secAddDefOid", secAddDefOid);
			qNoPlNoGk.setParameter("memberOid", memberOid);
			if (!"".equals(regNoOid))
				qNoPlNoGk.setParameter("regNoOid", regNoOid);

			balanceList.addAll(qNoPlNoGk.list());

			// ------------- Rehin var -------------//
			String qPlNoGkStr = "select dl.referenceNo, db " +
					"from DistressBalance db, DistressList dl, PlList pl " +
					"where db.distListOid=dl.objid " +
					"and db.amount > 0 " +
					"and dl.plListOid = pl.objid " +
					"and pl.memberBySdrMbrIdOid=:memberOid " +
					"and pl.accountBySdrAccIdOid=:hesapNoOid " +
					"and db.isinsMicOid=:isinsMicOid " +
					"and db.secAddDefOid =:secAddDefOid ";

			Query qPlNoGk = session.createQuery(qPlNoGkStr);

			qPlNoGk.setParameter("hesapNoOid", hesapNoOid);
			qPlNoGk.setParameter("isinsMicOid", isinsMicOid);
			qPlNoGk.setParameter("secAddDefOid", secAddDefOid);
			qPlNoGk.setParameter("memberOid", memberOid);

			balanceList.addAll(qPlNoGk.list());

			List<DistressInformation> distInfoList = getDistInfo(fileNo, vdKod, executiveOffice, distRemoveType);

			String distInfoOid;
			int count = 0;
			if (distInfoList.size() == 1 || (distInfoList.size() > 1 && spIn.existsKey("VD_KOD"))) {
				boolean returnFlag = true;
				DistressBalance distBalance;

				for (int index = 0; index < distInfoList.size(); index++) {
					DistressInformation distInfo = distInfoList.get(index);
					distInfoOid = distInfo.getObjid();

					for (Object[] results : balanceList) {
						BigDecimal refNo = (BigDecimal) results[0];
						distBalance = (DistressBalance) results[1];

						if (isDistInfoRelatedToReference(distInfoOid, refNo)) {
							DistRmv distRmv = new DistRmv();
							distRmv.setRefNo(refNo.toString());
							DistressList distList = getDistList(distBalance.getDistListOid());
							distRmv.setDistList(distList);
							distRmv.setDistBalance(distBalance);
							SP subAccSP = getSubAccountSP(distList.getFromSubAccIdOid());
							distRmv.setSubAccPriority(Integer.valueOf(subAccSP.getAsString("subAccPriority")));
							distRmv.setDistInfoOid(distInfoOid);
							listAll.add(distRmv);

							totalBalAmount = totalBalAmount.add(distBalance.getAmount());
						}
					}
				}

				// -----------------------------------------------------------------------------------------------------------------
				// Metodu çağıran usecaseler;
				// HC12CSV => sicil_no: Gönderiliyor / Sıralama: Yok /
				// Tutulan-kaldırılan birim: Adet / Tip: 2
				// HC58 => sicil_no: Gönderilmiyor / Sıralama: Var /
				// Tutulan-kaldırılan birim: Tutar / Tip: 1-2-3
				// -----------------------------------------------------------------------------------------------------------------
				if (!listAll.isEmpty()) {
					if ("".equals(regNoOid))
						Collections.sort(listAll, new DistRmvSubAccPriComp());

					DistRmv distRmv;

					BigDecimal remainingAmount = amount; // Haciz
															// kaldırmadan
															// sonra
															// bakiyedeki
															// kalan miktar

					MkkLogger.log(MkkLevel.INFO, "toplam haciz tutari: " + totalBalAmount);

					BigDecimal remainingPrice;
					if (fiyat.compareTo(new BigDecimal(0).setScale(3)) > 0) {
						remainingPrice = totalBalAmount.multiply(fiyat).setScale(3, BigDecimal.ROUND_DOWN).subtract(hcztutar); // Haciz
																																// kaldırmadan
																																// sonra
																																// bakiyedeki
																																// kalan
																																// tutar
						if (remainingPrice.compareTo(new BigDecimal(0)) <= 0) {
							MkkLogger.log(MkkLevel.INFO, "Kalan haciz tutari: " + remainingPrice
									+ " , sifirdan kucuk oldugu icin kaldirma yapilmiyor. Haciz tutari: " + hcztutar + "Fiyat: " + fiyat);
							// return new SP();
							returnFlag = false;
						}
					}
					else {
						if (hcztutar.compareTo(new BigDecimal(0).setScale(3)) > 0)
							remainingPrice = new BigDecimal(0).setScale(3);
						else
							remainingPrice = totalBalAmount.setScale(3, BigDecimal.ROUND_DOWN);
						MkkLogger.log(MkkLevel.INFO, "Kalan haciz tutari: " + remainingPrice + " , islemlere devam ediliyor...");
					}

					if (returnFlag) {
						for (int k = 0; k < listAll.size(); k++) {
							distRmv = (DistRmv) listAll.get(k);

							DistressBalance dbal = distRmv.getDistBalance();
							String dbalObjID = null;
							BigDecimal balAmount = null != dbal ? dbal.getAmount() : BigDecimal.ZERO;
							if (dbal != null)
								dbalObjID = dbal.getObjid();

							BigDecimal balPrice;
							if (fiyat.compareTo(new BigDecimal(0).setScale(3)) > 0)
								balPrice = balAmount.multiply(fiyat).setScale(3, BigDecimal.ROUND_DOWN);
							else
								balPrice = balAmount.setScale(3, BigDecimal.ROUND_DOWN);

							BigDecimal distAmount;

							if (amount.compareTo(new BigDecimal(0)) > 0) {
								if (remainingAmount.compareTo(new BigDecimal(0)) > 0)
									MkkLogger.log(MkkLevel.INFO, (null != dbalObjID ? "dist_balance_oid: " + dbalObjID : "")
											+ " icin bakiyedeki miktar: " + balAmount + " haciz kaldirilacak toplam miktar: " + remainingAmount);
							}
							else {
								if (remainingPrice.compareTo(new BigDecimal(0)) > 0)
									MkkLogger.log(MkkLevel.INFO, (null != dbalObjID ? "dist_balance_oid: " + dbalObjID : "")
											+ " icin bakiyedeki tutar: " + balPrice + " haciz kaldirilacak toplam tutar: " + remainingPrice);
							}

							if (remainingAmount.compareTo(new BigDecimal(0)) > 0) {
								if (remainingAmount.compareTo(balAmount) >= 0) {
									distAmount = calcDistRmvAmount(secClassCode, balAmount, totalBalAmount);
									if (distAmount.compareTo(new BigDecimal(0).setScale(3)) > 0) {
										putReturnBalanceSP(returnBalanceSp, count, distRmv, dbalObjID, distAmount);

										if (remainingAmount.compareTo(balAmount) > 0) {
											remainingAmount = remainingAmount.subtract(balAmount);
											count++;
										}
										else {
											break;
										}
									}
								}
								else {
									distAmount = calcDistRmvAmount(secClassCode, remainingAmount, totalBalAmount);
									if (distAmount.compareTo(new BigDecimal(0).setScale(3)) > 0) {
										putReturnBalanceSP(returnBalanceSp, count, distRmv, dbalObjID, distAmount);
									}
									break;
								}
							}
							else if (remainingPrice.compareTo(new BigDecimal(0)) > 0) {
								if (remainingPrice.compareTo(balPrice) >= 0) {
									distAmount = calcDistRmvAmount(secClassCode, balAmount, totalBalAmount);
									if (distAmount.compareTo(new BigDecimal(0).setScale(3)) > 0) {
										putReturnBalanceSP(returnBalanceSp, count, distRmv, dbalObjID, distAmount);

										if (remainingPrice.compareTo(balPrice) > 0) {
											remainingPrice = remainingPrice.subtract(balPrice).setScale(3);
											count++;
										}
										else {
											break;
										}
									}
								}
								else {
									if (fiyat.compareTo(new BigDecimal(0).setScale(3)) > 0)
										distAmount = calcDistRmvAmount(secClassCode, remainingPrice.divide(fiyat, 3, BigDecimal.ROUND_DOWN),
												totalBalAmount);
									else
										distAmount = calcDistRmvAmount(secClassCode, remainingPrice, totalBalAmount);

									if (distAmount.compareTo(new BigDecimal(0).setScale(3)) > 0) {
										putReturnBalanceSP(returnBalanceSp, count, distRmv, dbalObjID, distAmount);
									}
									break;
								}
							}
						}
					}
				}
				else {
					MkkLogger.log(MkkLevel.INFO, "MBR_ID_OID:  " + memberOid + " / CSD_ACC_ID_OID:  " + hesapNoOid +
							" / ISIN_MIC_OID : " + isinsMicOid + " / ADD_DEF_CODE_OID : " + secAddDefOid + " DIST_BALANCE kaydı bulunamadı...");
				}
			}
			else
				MkkLogger.log(MkkLevel.INFO, "distInfo bulunamadi. Haciz kaldirma islemi yapilmayacak...  fileNo: " + fileNo + " vdKod: " + vdKod
						+ " executiveOffice: " + executiveOffice);
			
			return returnBalanceSp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	private static void putReturnBalanceSP(SP returnBalanceSp, int count, DistRmv distRmv, String dbalObjID, BigDecimal distAmount) throws KSPException {
		returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_INFO_OID", distRmv.getDistInfoOid());
		returnBalanceSp.put("DIST_BALANCE_LIST", count, "REF_NO", distRmv.getRefNo());
		returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT", distAmount);
		if (StringUtils.isNotEmpty(dbalObjID))
			returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID", dbalObjID);
	}

	/**
	 * Dosya numarası(fileNo) ve bildiren kurum(vdKod) ya da Dosya numarası(fileNo) ve vergi dairesi (executiveOffice) parametreleri gönderildiğinde dist_info kaydını döndürür. İletilen parametreler
	 * bazında tek kayıt dönmesi gerekmektedir.
	 * 
	 * @param Session session
	 * @param fileNo dosya numarası
	 * @param vdKod bildiren kurum
	 * @param executiveOffice vergi dairesi
	 * @return DistressInformation dist_info kaydı
	 * @throws KSPException
	 */
	public static List<DistressInformation> getDistInfo(String fileNo, String vdKod, String executiveOffice, String distRemoveType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select di from DistressInformation di ");
			queryBuilder.append(" where di.opStat = :opStatOnay");
			queryBuilder.append("   and di.fileNo = :fileNo ");
			queryBuilder.append("   and (di.distRemovalFlag is null or di.distRemovalFlag <> 'T')");
			
			if (StringUtils.isNotBlank(executiveOffice))
				queryBuilder.append(" and di.executiveOffice = :executiveOffice ");

			if (StringUtils.isNotBlank(vdKod))
				queryBuilder.append(" and di.taxOffice=:vdKod ");

			if (StringUtils.isNotBlank(distRemoveType))
				queryBuilder.append(" and di.distType=:distRemoveType ");

			Query<DistressInformation> qDistInfo = session.createQuery(queryBuilder.toString());

			qDistInfo.setParameter("fileNo", fileNo);
			qDistInfo.setParameter("opStatOnay", KSPConstants.OP_STAT_ONAY);

			if (StringUtils.isNotBlank(executiveOffice))
				qDistInfo.setParameter("executiveOffice", executiveOffice);

			if (StringUtils.isNotBlank(vdKod))
				qDistInfo.setParameter("vdKod", vdKod);

			if (StringUtils.isNotBlank(distRemoveType))
				qDistInfo.setParameter("distRemoveType", distRemoveType);

			return qDistInfo.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	private static BigDecimal calcDistRmvAmount(String secClassCode, BigDecimal amount, BigDecimal totalBalAmount) throws KSPException {
		BigDecimal rturn = null;
		try {
			boolean isFon = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON) ? true : false;
			boolean isDibs = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) ? true : false;
			boolean isDba = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DBA) ? true : false;
			boolean isOst = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) ? true : false;
			boolean isVr = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT) ? true : false;
			boolean isVdk = secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) ? true : false;

			// --------------------------------------------------------------------------------------------------------
			// Kıymet sınıfı dibs veya ost veya fon ise (fonlar için hacizli
			// adet tamsayı ise) haciz kaldırılacak adetin
			// küsüratlı olmasına izin verilmiyor. Bulunan küsüratlı kısım bir
			// üstteki tamsayıya yuvarlanması gerekiyor.
			// Diğer kıymet sınıfları için yuvarlama yapmaya gerek yoktur.
			// --------------------------------------------------------------------------------------------------------
			if ((isDibs || isOst || isDba) || (isFon && !hasScale(totalBalAmount)) || isVdk || isVr)
				rturn = amount.setScale(0, BigDecimal.ROUND_DOWN).setScale(3);
			else
				rturn = amount.setScale(3, BigDecimal.ROUND_DOWN);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return rturn;
	}

	/**
	 * Tekrar istek geldiğinde en son gelen isteğin mebleğın çeken metod
	 * 
	 * @param objid
	 * @param vdkod
	 * @param hbno
	 * @return
	 * @throws KSPException
	 */
	public static BigDecimal getLastDistressBlockageAmount(String vdkod, String hbno, String distressType) throws KSPException {
		Session session = null;
		BigDecimal lastAmount = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select disInfo from DistressInformation disInfo where disInfo.taxOffice =:vdkod and disInfo.fileNo =:hbno and disInfo.distType =:distType order by disInfo.creationDate desc");
			query.setParameter("vdkod", vdkod);
			query.setParameter("hbno", hbno);
			query.setParameter("distType", distressType);
			lastAmount = ((DistressInformation) query.list().get(0)).getCreditAmount();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return lastAmount;
	}

	/**
	 * DistList i bilinen bir kayıdın haciz bakiyesini döner
	 * 
	 * @param distListOid
	 * @return
	 * @throws KSPException
	 */
	public static BigDecimal getDistressBalance(String distListOid, String isinMic, String addDef) throws KSPException {
		Session session = null;
		BigDecimal amount = null;
		try {
			session = HibernateUtil.getSession();
			DistressList distList = session.get(DistressList.class, distListOid);
			Query<?> query = session.createQuery(
					"select sum(disBalance.amount) from DistressBalance disBalance where disBalance.distListOid =:disListOid and disBalance.isinsMicOid=:isinMic and disBalance.secAddDefOid=:addDef");
			if (!StringUtils.isEmpty(distList.getRelatedDlOid()))
				query.setParameter("disListOid", distList.getRelatedDlOid());
			else
				query.setParameter("disListOid", distListOid);
			query.setParameter("isinMic", isinMic);
			query.setParameter("addDef", addDef);
			amount = (BigDecimal) query.list().get(0);
			if (amount == null)
				return DistressConstants.ZERO;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return amount;
	}

	public static SP findRelatedDistInfoByFileNoAndExecutiveOfficeKod(String fileNo, String executiveOffice) throws KSPException {
		SP spReturn = new SP();
		Session session = null;
		List infoList = null;
		String ex = "";
		try {
			session = HibernateUtil.getSession();
			String q = "select di from DistressInformation di " +
					"where di.opStat=:Onay  and di.fileNo =:fileNo ";
			if (!"".equals(executiveOffice)) {
				q = q + "and di.executiveOffice = :executiveOffice ";
			}

			Query<?> query = session.createQuery(q);
			if (!"".equals(executiveOffice))
				query.setParameter("executiveOffice", executiveOffice);

			query.setParameter("fileNo", fileNo);
			query.setParameter("Onay", "ON");
			infoList = query.list();
			if (infoList.size() > 1) {
				ex = ErrorConstants.HC048_errorCode;// "Sistemde Aynı Kaldırılan
													// Dosya Bilgilerine
													// (Kaldırılan Dosya No,
													// Kaldırılan Dosya Bildiren
													// Kurum) sahip birden fazla
													// haciz dosyası kaydı var,
													// csv dosyası ile haciz
													// kaldırma yapılamaz.");
				spReturn.put("EXCEPTION", ex);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spReturn;
	}

	public static void updateCurrentDistressInfo(String fileNo, String sender, String distType, BigDecimal blokeTutar) throws KSPException {
		Session session = null;
		String senderOid = "";
		try {

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", KSPConstants.MKK_E_DISTRESS_USER);
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("USER_OID"))
				senderOid = temp.getAsString("USER_OID");

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select disInfo from DistressInformation disInfo where disInfo.taxOffice =:vdkod and disInfo.fileNo =:hbno and disInfo.distType =:distType order by disInfo.creationDate desc");
			query.setParameter("vdkod", sender);
			query.setParameter("hbno", fileNo);
			query.setParameter("distType", distType);
			DistressInformation distInfo = (DistressInformation) query.list().get(0);
			distInfo.setCreditAmount(blokeTutar);
			session.update(distInfo);
			session.flush();

			DistInfoUpdateLog diul = new DistInfoUpdateLog();
			diul.setExecutiveOffice(distInfo.getExecutiveOffice());
			diul.setFileNo(distInfo.getFileNo());
			diul.setReason(distInfo.getReason());
			diul.setCreditAmount(distInfo.getCreditAmount());
			diul.setDistRemovalFlag(distInfo.getDistRemovalFlag());
			diul.setExplanation(distInfo.getExplanation());
			diul.setRelatedRefOid(distInfo.getObjid());

			diul.setOpType(DistressConstants.OP_TYPE_G);
			diul.setMsgIdOid(distInfo.getMsgIdOid());
			diul.setSdrMbrUserOid(senderOid);
			diul.setRecDate(new MKKDateTime().getDateTime());
			diul.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(diul);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * Dist_list objidsinden dist_list kaydını döner
	 * 
	 * @param distListOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getDistressRemoveListHC60HC48(SP spIn) throws KSPException {
		SP returnBalanceSp = new SP();
		try {

			Session session = HibernateUtil.getSession();

			String fileNo = spIn.getAsString("FILE_NO");
			String vdKod = spIn.getAsString("VD_KOD");
			BigDecimal remainingPrice = spIn.existsKey("PRICE") ? spIn.get("PRICE").toBigDecimal() : new BigDecimal(0).setScale(3);
			boolean fromHC60 = spIn.existsKey("FROM_HC60") ? true : false;

			BigDecimal totalBalAmount = new BigDecimal(0);

			// İlgili haciz dosyasına karşılık gelen bakiyeler referans numarası
			// üzerinden DIST_INFO_RELS, DIST_LISTS ve DIST_BALANCES üzerinden
			// çekilir ve
			// "amount" bazında büyükten küçüğe sıralanır.

			String sqlStrRefNo = "select dir " +
					"from DistressInfoRelation dir " +
					"where dir.distInfo.opStat=:Onay " +
					"and dir.distInfo.fileNo =:fileNo " +
					"and dir.distInfo.taxOffice=:vdKod ";

			Query qSqlStrRefNo = session.createQuery(sqlStrRefNo);

			qSqlStrRefNo.setParameter("Onay", "ON");
			qSqlStrRefNo.setParameter("fileNo", fileNo);
			qSqlStrRefNo.setParameter("vdKod", vdKod);

			List lSqlStrRefNo = qSqlStrRefNo.list();
			DistressInfoRelation distInfoRel;
			ArrayList listAll = new ArrayList();
			String distInfoOid = ""; // Dosya no ve vdkod bazında dist_info
										// kaydı unique

			for (int i = 0; i < lSqlStrRefNo.size(); i++) {

				distInfoRel = (DistressInfoRelation) lSqlStrRefNo.get(i);
				String refNo = distInfoRel.getReferenceNo().toString();
				distInfoOid = distInfoRel.getDistInfo().getObjid();

				String sqlStrNoGK = "select dl.referenceNo,db " +
						"from DistressBalance db, DistressList dl " +
						"where db.distListOid = dl.objid " +
						"and dl.referenceNo = :refNo " +
						"and db.amount > 0 ";

				Query qSqlStrNoGK = session.createQuery(sqlStrNoGK);

				qSqlStrNoGK.setParameter("refNo", new BigDecimal(refNo));

				List lNoGK = qSqlStrNoGK.list();

				DistressBalance distBalance;

				Object[] results;
				for (int j = 0; j < lNoGK.size(); j++) {

					results = (Object[]) lNoGK.get(j);
					BigDecimal referenceNo = (BigDecimal) results[0];
					distBalance = (DistressBalance) results[1];

					DistRmv distRmv = new DistRmv();
					distRmv.setRefNo(referenceNo.toString());
					distRmv.setDistList(getDistList(distBalance.getDistListOid()));
					distRmv.setDistBalance(distBalance);
					distRmv.setAmount(distBalance.getAmount());
					distRmv.setDistInfoOid(distInfoOid);
					listAll.add(distRmv);

					totalBalAmount = totalBalAmount.add(distBalance.getAmount());
				}

			}

			if (lSqlStrRefNo.size() > 0) {
				Collections.sort(listAll, new DistRmvAmountComp());

				DistRmv distRmv;
				int count = 0;

				MkkLogger.log(MkkLevel.INFO, "toplam haciz tutari: " + totalBalAmount);

				for (int j = 0; j < listAll.size(); j++) {

					distRmv = (DistRmv) listAll.get(j);

					DistressBalance dbal = distRmv.getDistBalance();

					String isinMicOid = null != dbal ? dbal.getIsinsMicOid() : null;
					String referenceNo = distRmv.getRefNo();
					distInfoOid = distRmv.getDistInfoOid();

					SP kiymetSP = getIsinPriceAndDate(isinMicOid);
					BigDecimal fiyat = new BigDecimal(kiymetSP.getAsString("SECURITY_PRICE")).setScale(3, BigDecimal.ROUND_DOWN);

					if (fiyat.compareTo(new BigDecimal(0).setScale(3)) == 0)
						MkkLogger.log(MkkLevel.INFO, "ISIN_MIC_OID: " + isinMicOid + " kıymet fiyatı 0 !!!!");

					SP securitySp = getIsinMicSP(isinMicOid);
					String secClassCode = getSecClassSP(securitySp.getAsString("ISIN")).getAsString("SEC_CLASS_CODE");

					MkkLogger.log(MkkLevel.INFO, "ISIN_MIC_OID: " + isinMicOid + " kıymet sınıfı: " + secClassCode + " kiymet fiyati: " + fiyat);

					BigDecimal balAmount = null != dbal ? dbal.getAmount() : BigDecimal.ZERO;
					BigDecimal balPrice = balAmount.multiply(fiyat).setScale(3, BigDecimal.ROUND_DOWN);
					BigDecimal distAmount;

					if (remainingPrice.compareTo(new BigDecimal(0)) > 0)
						MkkLogger.log(MkkLevel.INFO, (null != dbal ? "dist_balance_oid: " + dbal.getObjid() : "") + " icin bakiyedeki tutar: "
								+ balPrice + " haciz kaldirilacak toplam miktar: " + remainingPrice);
					else
						MkkLogger.log(MkkLevel.INFO,
								(null != dbal ? "dist_balance_oid: " + dbal.getObjid() : "")
										+ " icin haciz kaldirma yapilmayacak. Kaldirma sonrasi bakiyede kalacak tutar: " + remainingPrice
										+ " sıfır veya negatif.");

					if (!fromHC60) {
						if (remainingPrice.compareTo(new BigDecimal(0)) > 0) {
							if (remainingPrice.compareTo(balPrice) >= 0) {
								distAmount = calcDistRmvAmount(secClassCode, balAmount, totalBalAmount);
								if (distAmount.compareTo(new BigDecimal(0).setScale(3)) > 0) {
									returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_INFO_OID", distInfoOid);
									returnBalanceSp.put("DIST_BALANCE_LIST", count, "REF_NO", referenceNo);
									returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT", distAmount);
									if (null != dbal)
										returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID", dbal.getObjid());

									if (remainingPrice.compareTo(balPrice) > 0) {
										remainingPrice = remainingPrice.subtract(balPrice).setScale(3);
										count++;
									}
									else {
										break;
									}
								}
							}
							else {
								distAmount = calcDistRmvAmount(secClassCode, remainingPrice.divide(fiyat, 3, BigDecimal.ROUND_DOWN), totalBalAmount);
								if (distAmount.compareTo(new BigDecimal(0).setScale(3)) > 0) {
									returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_INFO_OID", distInfoOid);
									returnBalanceSp.put("DIST_BALANCE_LIST", count, "REF_NO", referenceNo);
									returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT", distAmount);
									if (null != dbal)
										returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID", dbal.getObjid());

								}
								break;
							}
						}
					}
					else {
						distAmount = calcDistRmvAmount(secClassCode, balAmount, totalBalAmount);
						if (distAmount.compareTo(new BigDecimal(0).setScale(3)) > 0) {
							returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_INFO_OID", distInfoOid);
							returnBalanceSp.put("DIST_BALANCE_LIST", count, "REF_NO", referenceNo);
							returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT", distAmount);
							if (null != dbal)
								returnBalanceSp.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID", dbal.getObjid());

							count++;
						}
					}
				}
			}
			else
				MkkLogger.log(MkkLevel.INFO, "FILE_NO: " + fileNo + " VDKOD: " + vdKod + " icin DIST_INFO_RELS kaydi yok. Haciz kaldirilmayacak.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return returnBalanceSp;
	}

	/**
	 * Ektanımın istenilen basamağını döner (ek tanımın ilk basamağı için digit=1 olacak)
	 * 
	 * @param addDefCode ek tanım kodu
	 * @param digit ek tanımın istenilen basamağı
	 * @return char
	 */
	public static char getAddDefDigit(String addDefCode, int digit) {
		if (digit <= addDefCode.length() && digit >= 1)
			return addDefCode.charAt(digit - 1);
		else
			return DistressConstants.ADD_DEF_DIGIT_NULL;
	}

	public static SP createInstruction(String instId, int instSeqNo, String instCodeOid, MKKDateTime instDate, MKKDateTime instTime, MKKDateTime instStartDate,
			MKKDateTime instStartTime,
			MKKDateTime instEndDate, MKKDateTime instEndTime, String instStat, String fromMbrIdOid, String fromCsdAccIdOid, String fromSubAccOid,
			String toMbrIdOid, String toCsdAccIdOid, String toSubAccOid,
			String isinMicOid, String addDefCodeOid, BigDecimal amount, BigDecimal remainder, String isPieced, String priority, String csdPriority,
			String msgIdOid, String msgSeqNo) throws KSPException {

		SP instSP = new SP();
		instSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		instSP.put("MKK_INST_ID", instId);
		instSP.put("MKK_INST_SEQ_NO", Integer.toString(instSeqNo));
		instSP.put("MKK_INST_CODE_OID", instCodeOid);
		instSP.put("MKK_INST_DATE", instDate.toString());
		instSP.put("MKK_INST_TIME", instTime.toString());
		instSP.put("MKK_INST_START_DATE", instStartDate.toString());
		instSP.put("MKK_INST_START_TIME", instStartTime.toString());
		instSP.put("MKK_INST_END_DATE", instEndDate.toString());
		instSP.put("MKK_INST_END_TIME", instEndTime.toString());
		instSP.put("MKK_INST_STATUS", instStat);
		instSP.put("MKK_INST_FROM_MEMBER_OID", fromMbrIdOid);
		instSP.put("MKK_INST_FROM_ACC_OID", fromCsdAccIdOid);
		instSP.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
		instSP.put("MKK_INST_TO_MEMBER_OID", toMbrIdOid);
		instSP.put("MKK_INST_TO_ACC_OID", toCsdAccIdOid);
		instSP.put("MKK_INST_TO_SUB_OID", toSubAccOid);
		instSP.put("MKK_INST_ISINMIC_OID", isinMicOid);
		instSP.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
		instSP.put("MKK_INST_AMOUNT", amount);
		instSP.put("MKK_INST_REMAINDER", remainder);
		instSP.put("MKK_INST_PIECED", isPieced);
		instSP.put("MKK_INST_PRIORITY", priority);
		instSP.put("MKK_INST_CSD_PRIORITY", csdPriority);
		instSP.put("MKK_INST_MSG_ID_OID", msgIdOid);
		instSP.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
		return ServiceExecuter.execute(instSP);
	}

	/**
	 * İlgili alt hesabı verek için yazılmış bir servstir
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getSubAccount(String subAccCode) throws KSPException {
		SP subAccSP = new SP();
		subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccSP.put("subAccCode", subAccCode);
		return ServiceExecuter.execute(subAccSP);
	}// end of method

	/**
	 * İlgili alt hesabı verek için yazılmış bir servstir
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getUserSP(String userCodeOid) throws KSPException {
		SP userSP = new SP();
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		userSP.put("USER_OID", userCodeOid);
		return ServiceExecuter.execute(userSP);
	}// end of method

	public static boolean getDistInjunctByRegNoOid(String invOid, String opStat, String bilkur, String dsyNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select di from DistressInjunctionInformation di " +
					"where di.opStat =:opStat " +
					"and di.executiveOffice =:bilkur " +
					"and di.fileNo =:dsyNo " +
					"and di.regNoOid =:regNoOid ");
			query.setParameter("regNoOid", invOid);
			query.setParameter("opStat", opStat);
			query.setParameter("dsyNo", dsyNo);
			query.setParameter("bilkur", bilkur);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			else
				return false;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static boolean controlIsinCrossList(String isinMicOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put("ISIN_MIC_OID", isinMicOid);
		tempSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
		tempSP = ServiceExecuter.execute(tempSP);
		if (tempSP.existsAndNotBlank("DIGIT")) {
			if ("0".equals(tempSP.getAsString("DIGIT")))
				return true;
			else
				return false;
		}
		else {
			return false;
		}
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
	public static Investor getInvestorByMernisOrTaxNo(String mernis, String taxNo) throws KSPException {
		Iterator<Investor> iterator = null;
		try {
			String query = "select inv from Investor inv where 1=1";
			if (StringUtils.isNotBlank(mernis))
				query = query + " and inv.mernis =:mernis";

			if (StringUtils.isNotBlank(taxNo))
				query = query + " and inv.taxNo =:taxNo";

			Query<Investor> q = HibernateUtil.getSession().createQuery(query);

			if (StringUtils.isNotBlank(mernis))
				q.setParameter("mernis", new BigDecimal(mernis));

			if (StringUtils.isNotBlank(taxNo))
				q.setParameter("taxNo", taxNo);

			iterator = q.iterate();
			if (iterator.hasNext())
				return iterator.next();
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
			Query<Investor> query = session.createQuery("select inv from Investor as inv where inv.registryNo = :criRegisterNumber ");
			query.setParameter("criRegisterNumber", Integer.parseInt(criRegisterNumber));
			List<Investor> list = query.list();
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
		SP spBalances = new SP();
		spBalances.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spBalances.put("GET_ALL_BALANCES", "");
		spBalances.put("ACCOUNT_OID", accountOid);
		spBalances = ServiceExecuter.execute(spBalances);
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

	private static boolean isMKTAccount(String mbrId, String accNo) throws KSPException {
		if (!KSPConstants.TAKASBANK_CODE.equals(mbrId))
			return false;

		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.ACCOUNT_IS_MKT_ACCOUNT);
		serviceSP.put("ACC_NO", accNo);

		return ServiceExecuter.execute(serviceSP).get("RESULT").toBoolean();
	}

	public static BigDecimal getDistressAmount(String isinMicOid, BigDecimal amount) throws KSPException {
		StringBuilder logBuilder = new StringBuilder();
		try {
			// For log
			logBuilder.append("getDistressAmount ... ");
			logBuilder.append("isinMicOid:" + isinMicOid + ", ");
			logBuilder.append("amount:" + amount);
			
			BigDecimal isinTransactionFactor = getIsinTransactionFactor(isinMicOid);
			if (isinTransactionFactor.compareTo(BigDecimal.ZERO) > 0) {
				SP isinMicSP = getIsinMicSP(isinMicOid);
				String isin = isinMicSP.getAsString("ISIN");
				String secTypeCode = isinMicSP.getAsString("DET_CLASS_CODE");

				logBuilder.append("isin:" + isin + ", ");
				logBuilder.append("secType:" + secTypeCode);

				if (secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_TAHVIL) || secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_KIRA_SERTIFIKASI)) {
					amount = amount.setScale(0, RoundingMode.DOWN);
					BigDecimal quotientResult = amount.divide(isinTransactionFactor, RoundingMode.DOWN);
					amount = isinTransactionFactor.multiply(quotientResult);

					logBuilder.append(" >> returnAmount:" + amount);
				}
				else
					logBuilder.append(" >> ADT veya ADK olmadigindan islem yapilmadi.");
			}
			else
				logBuilder.append(" >> IsinTransactionFactor'de olmadigindan islem yapilmadi.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, logBuilder.toString());
		return amount;
	}

	public static boolean isGoldenSecurities(String isin) throws KSPException {
		SP isinMicSP = getIsinMicSP("", isin);
		if (isinMicSP.getSize("ISIN_MIC") > 0) {
			String isinMicOid = isinMicSP.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");
			String secTypeCode = isinMicSP.getAsString("ISIN_MIC", 0, "DET_CLASS_CODE");

			// If IsinTransactionFactor is exists and secTypeCode is ADT or ADK
			return (isIsinTransactionFactorExists(isinMicOid)
			        && (secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_TAHVIL) || secTypeCode.equals(KSPConstants.SEC_TYPE_ALTINA_DAYALI_KIRA_SERTIFIKASI)));
		}
		else
			MkkLogger.log(MkkLevel.WARN, "isGoldenSecurities >> " + isin + " için tanımlı isinsMic bulunamadı!");
	
		return false;
	}

	public static boolean isIsinTransactionFactorExists(String isinMicOid) throws KSPException {
		return getIsinTransactionFactor(isinMicOid).compareTo(BigDecimal.ZERO) > 0;
	}

	public static BigDecimal getIsinTransactionFactor(String isinMicOid) throws KSPException {
		IsinTransactionFactor isinTransactionFactor = new IsinTransactionFactorModel().findIsinTransactionFactorByIsinMicOid(isinMicOid);
		if (isinTransactionFactor != null && isinTransactionFactor.getTransactionFactor() != null)
			return isinTransactionFactor.getTransactionFactor();
		else
			return BigDecimal.ZERO;
	}

	public static String getDistReasonDesc(String distReason) {
		if(StringUtils.isBlank(distReason))
			return "";
		
		switch (distReason) {
		case "A":
			return "Haciz";
		case "P":
			return "İhtiyati Tedbir(Kıymete Tedbir)";
		case "H":
			return "İhtiyati Tedbir(Hesaba Tedbir)";
		case "C":
			return "İhtiyati Haciz";
		default:
			return "";
		}
	}
	
	public static SP createInstructionWithoutAddElusBalanceLog(String instId, int instSeqNo, String instCodeOid, String fromMbrIdOid, String fromCsdAccIdOid, String fromSubAccOid,
			String toMbrIdOid, String toCsdAccIdOid, String toSubAccOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, BigDecimal remainder,
			String msgIdOid, String msgSeqNo) throws KSPException {

		// Talimat genel parametreleri
		MKKDateTime instDate = new MKKDateTime(true);
		MKKDateTime instTime = new MKKDateTime(false);
		MKKDateTime instStartDate = instDate;
		MKKDateTime instStartTime = instTime;
		MKKDateTime instEndDate = instStartDate;
		
		SP instSP = new SP();
		instSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		instSP.put(PARAM_KEY_MKK_INST_ID			  , instId);
		instSP.put(PARAM_KEY_MKK_INST_SEQ_NO 		  , Integer.toString(instSeqNo));
		instSP.put(PARAM_KEY_MKK_INST_CODE_OID   	  , instCodeOid);
		instSP.put(PARAM_KEY_MKK_INST_DATE			  , instDate.toDateString());
		instSP.put(PARAM_KEY_MKK_INST_TIME			  , instTime.toTimeString());
		instSP.put(PARAM_KEY_MKK_INST_START_DATE	  , instStartDate.toDateString());
		instSP.put(PARAM_KEY_MKK_INST_START_TIME	  , instStartTime.toTimeString());
		instSP.put(PARAM_KEY_MKK_INST_END_DATE		  , instEndDate.toDateString());
		instSP.put(PARAM_KEY_MKK_INST_END_TIME		  , KSPConstants.DEFAULT_INST_END_TIME);
		instSP.put(PARAM_KEY_MKK_INST_STATUS		  , KSPConstants.ANLIK);
		instSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID , fromMbrIdOid);
		instSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID    , fromCsdAccIdOid);
		instSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID    , fromSubAccOid);
		instSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID   , toMbrIdOid);
		instSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID	  , toCsdAccIdOid);
		instSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID	  , toSubAccOid);
		instSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID	  , isinMicOid);
		instSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
		instSP.put(PARAM_KEY_MKK_INST_AMOUNT          , amount);
		instSP.put(PARAM_KEY_MKK_INST_REMAINDER		  , remainder);
		instSP.put(PARAM_KEY_MKK_INST_PIECED		  , KSPConstants.INST_NOT_PIECED);
		instSP.put(PARAM_KEY_MKK_INST_PRIORITY		  , "50");
		instSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY    , "1");
		instSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID      , msgIdOid);
		instSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO      , msgSeqNo);
		instSP.put(PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG, true);
		
		SP instResult = ServiceExecuter.execute(instSP);
		instSP.put(PARAM_KEY_MKK_INST_OID, instResult.getAsString(PARAM_KEY_MKK_INST_OID));
		
		return instSP;
	}
	
	@SuppressWarnings("unchecked")
	public static OfficialActuonPrintList getOfficialActuonPrint(String distInfoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<OfficialActuonPrintList> query = session.createQuery("select oap from OfficialActuonPrintList oap where oap.distInfo.objid = :objid");
			query.setParameter(QUERY_PARAM_OBJID, distInfoOid);
			
			List<OfficialActuonPrintList> printList = query.list();
			if(!printList.isEmpty())
				return printList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static boolean isInvestorHasInjunction(DistressOnlineConformity doc) throws KSPException {
		SP docSP = new SP();
		docSP.setServiceName(MksServiceEnum.ACCOUNT_IS_INVESTOR_HAS_INJUNCTION);
		docSP.put(PARAM_KEY_INV_OID   , doc.getInvRegNoOid());
		docSP.put(PARAM_KEY_SENDER	  , doc.getExecutiveOffice());
		docSP.put(PARAM_KEY_FILE_NO   , doc.getFileNo());
		
		return ServiceExecuter.execute(docSP).get(PARAM_KEY_RESULT).toBoolean();
	}
}