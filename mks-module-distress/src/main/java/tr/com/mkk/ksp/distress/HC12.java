package tr.com.mkk.ksp.distress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_E_DISTRESS_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_INFO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_RMV_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_RMV_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_E_DISTRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HCKAL_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HCZ_KLR_REFERANS_NUMARASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_BILDIRIM_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_DOSYA_NUMARASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_ICRA_DAIRESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_KARAR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_MUNF_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_HC_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_LOGIN_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRINT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DIST_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RELATED_REF_OID;
import static tr.com.mkk.ksp.distress.internal.DistressConstants.HACIZ_KALDIRMA_DURUM_TAMAMI;
import static tr.com.mkk.ksp.distress.internal.DistressConstants.HACIZ_KALDIRMA_NEDEN_DIGER;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistRmv;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistInfoUpdateLog;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.distress.orm.DistressRemoveInformation;
import tr.com.mkk.ksp.distress.orm.DistressTransactions;
import tr.com.mkk.ksp.distress.orm.OfficialActuonPrintList;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Distress)
public class HC12 {

	// ----------------------------------------------------------------------------------------------------------------------
	// 1) Sadece MSG_ID_OID,VDKOD ve HBN gönderiliyorsa;
	// ilgili dosyaya ait tüm bakiyelerin hacizlerinin kaldırılması anlamına
	// geliyor.
	// 2) Sadece MSG_ID_OID,VDKOD,HBN ve PRICE gönderiliyorsa;
	// ilgili dosyaya ait bakiyelerin kısmi olarak DIST_PRICE tutarına varana
	// kadar haciz kaldırılması anlamına geliyor.
	// 3)
	// MSG_ID_OID,VDKOD,HBN,ACCOUNT_NO,ISIN,SECURITY_MEMBER_CODE,TYPE,PRICE,ADD_DEF_CODE
	// gönderiliyorsa;
	// ilgili DistBalance kaydı bulunup kısmi haciz kaldırma işlemi yapılır.
	// 4)
	// MSG_ID_OID,TAX_OFFICE,HBN,ACCOUNT_NO,ISIN,SECURITY_MEMBER_CODE,REG_NO,MIC,AMOUNT,ADD_DEF_CODE
	// gönderiliyorsa;
	// haciz kaldırma işlemi kısmi olarak bu verilere göre yapılır.(HC12CSV)
	// ------------------------------------------------------------------------------------------------------------------------

	// DISTRESS_AUTOMATIC_DISTRESS_REMOVAL_HC12HC58
	@MksService(serviceName = MksServiceEnum.DISTRESS_AUTOMATIC_DISTRESS_REMOVAL_HC12HC58)
	public SP automaticDistressRemovalHC12HC58(SP spIn) throws KSPException {

		Session session = null;
		SP spReturn = new SP();
		String isinMicOid = "";
		String AccNoOid = "";
		String invOid = "";
		String secAddDefOid = "";
		String memberIdOid = "";
		String seqNo = "";
		String fileNo = spIn.getAsString("HBN");
		String vdKod = spIn.existsKey("VDKOD") ? spIn.getAsString("VDKOD") : "";
		String executiveOffice = spIn.existsKey("TAX_OFFICE") ? spIn.getAsString("TAX_OFFICE") : "";
		String msg = spIn.getAsString("MSG_ID_OID");
		HashMap distInfoBalancesMap = new HashMap();
		String distRemoveType = spIn.existsKey("DIST_RMV_TYPE") ? spIn.getAsString("DIST_RMV_TYPE") : "";
		try {

			session = HibernateUtil.getSession();
			int tip = spIn.existsKey("DIST_TYPE") ? Integer.parseInt(spIn.getAsString("DIST_TYPE")) : 0;
			SP spValidate = new SP();

			for (int i = 0; i < spIn.getSize("LIST"); i++) {
				seqNo = spIn.existsKey("LIST", i, "ORDER_NO") ? spIn.getAsString("LIST", i, "ORDER_NO") : "";
				if (spIn.existsKey("LIST", i, "REG_NO"))
					spValidate.put("REG_NO", spIn.getAsString("LIST", i, "REG_NO"));
				if (spIn.existsKey("LIST", i, "SECURITY_MEMBER_CODE"))
					spValidate.put("SECURITY_MEMBER_CODE", spIn.getAsString("LIST", i, "SECURITY_MEMBER_CODE"));
				if (spIn.existsKey("LIST", i, "ACCOUNT_NO"))
					spValidate.put("ACCOUNT_NO", spIn.getAsString("LIST", i, "ACCOUNT_NO"));
				if (spIn.existsKey("LIST", i, "MIC"))
					spValidate.put("MIC", spIn.getAsString("LIST", i, "MIC"));
				if (spIn.existsKey("LIST", i, "ISIN"))
					spValidate.put("ISIN", spIn.getAsString("LIST", i, "ISIN"));
				if (spIn.existsKey("LIST", i, "ADD_DEF_CODE"))
					spValidate.put("ADD_DEF_CODE", spIn.getAsString("LIST", i, "ADD_DEF_CODE"));
				if (spIn.existsKey("LIST", i, "ORDER_NO"))
					spValidate.put("ORDER_NO", seqNo);

				spValidate.put("MSG_ID_OID", spIn.getAsString("MSG_ID_OID"));

				BigDecimal amount = spIn.existsKey("LIST", i, "AMOUNT")
						? new BigDecimal(spIn.getAsString("LIST", i, "AMOUNT")).setScale(3, BigDecimal.ROUND_DOWN)
						: new BigDecimal(0).setScale(3, BigDecimal.ROUND_DOWN);
				BigDecimal price = spIn.existsKey("LIST", i, "PRICE")
						? new BigDecimal(spIn.getAsString("LIST", i, "PRICE")).setScale(3, BigDecimal.ROUND_DOWN)
						: new BigDecimal(0).setScale(3, BigDecimal.ROUND_DOWN);

				if (spIn.existsKey("VDKOD"))
					spValidate.put("EHACIZ", "1");
				else
					spValidate.put("EHACIZ", "0");

				SP resultSP = validate(spValidate);
				invOid = resultSP.getAsString("INV_OID");
				memberIdOid = resultSP.getAsString("MBR_ID_OID");
				AccNoOid = resultSP.getAsString("ACC_NO_OID");
				isinMicOid = resultSP.getAsString("ISIN_MIC_OID");
				secAddDefOid = resultSP.getAsString("SEC_ADD_DEF_OID");

				spValidate.clear();

				// Haciz işlem gerçekleşecek ve veriye göre ilgili haciz kaydı
				// bulunup haciz kaldırma işlemi gerçekleşecektir(HC58).
				// -------------------------------- HC58
				// --------------------------------//
				if (spIn.existsKey("VDKOD")) {
					// String
					// subAccountCode=spIn.existsKey("SECURITY_SUB_ACCOUNT")?spIn.getAsString("SECURITY_SUB_ACCOUNT"):"";

					String logStr = "HC58 DIST_BALANCE KAYITLARI BULMA KRITERLERI\n";
					logStr += "ACC_OID: " + AccNoOid + "\n";
					logStr += "ISIN_MIC_OID: " + isinMicOid + "\n";
					logStr += "ADD_DEF_CODE_OID: " + secAddDefOid + "\n";
					logStr += "MBR_OID: " + memberIdOid + "\n";
					logStr += "TYPE: " + tip + "\n";
					logStr += "PRICE: " + price + "\n";
					MkkLogger.log(MkkLevel.INFO, logStr);
					// Haciz işlem tablosundaki verilere göre haciz kayıtları bulunur.
					// Girilen tutar biligisi 0 dan büyükse balance kayıtları hesaplanır
					if ((price.compareTo(DistressConstants.ZERO) >= 0)) {
						SP distbalance = new SP();
						distbalance.setServiceName(MksServiceEnum.SERVICE_GET_DISTRESS_REMOVE_LIST);
						distbalance.put("DIST_RMV_TYPE", distRemoveType);
						distbalance.put("ACC_OID", AccNoOid);
						distbalance.put("ISIN_MIC_OID", isinMicOid);
						distbalance.put("ADD_DEF_CODE_OID", secAddDefOid);
						distbalance.put("MBR_OID", memberIdOid);
						distbalance.put("PRICE", price);
						distbalance.put("FILE_NO", fileNo);
						distbalance.put("VD_KOD", vdKod);
						SP distbalanceSP = ServiceExecuter.execute(distbalance);

						int count;
						for (int k = 0; k < distbalanceSP.getSize("DIST_BALANCE_LIST"); k++) {
							String key = distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "DIST_INFO_OID");
							String refNo = distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "REF_NO");

							if (distInfoBalancesMap.containsKey(key)) {
								SP distInfoBalancesSP = (SP) distInfoBalancesMap.get(key);
								if (distInfoBalancesSP.getSize("DIST_BALANCE_LIST") > 0) {
									count = distInfoBalancesSP.getSize("DIST_BALANCE_LIST");
									if (distbalanceSP.existsKey("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"))
										distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
												distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"));

									distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
											distbalanceSP.get("DIST_BALANCE_LIST", k, "DIST_AMOUNT").toBigDecimal());
									distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "REF_NO", refNo);

								}
							}
							else {
								SP distInfoBalancesSP = new SP();
								count = 0;
								if (distbalanceSP.existsKey("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"))
									distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
											distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"));

								distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
										distbalanceSP.get("DIST_BALANCE_LIST", k, "DIST_AMOUNT").toBigDecimal());
								distInfoBalancesSP.put("REF_NO", refNo);
								distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "REF_NO", refNo);
								distInfoBalancesSP.put("DIST_RMV_TYPE", distRemoveType);
								distInfoBalancesSP.put("MSG_ID_OID", msg);
								distInfoBalancesMap.put(key, distInfoBalancesSP);
							}
						}
					}
					else
						MkkLogger.log(MkkLevel.INFO, "Gelen tutar: " + price + " negatif!!!");
					// --------------------------------HC12CSV------------------------------------//
				}
				else if (spIn.existsKey("TAX_OFFICE")) {
					String logStr = "HC12CSV DIST_BALANCE KAYITLARI BULMA KRITERLERI\n";
					logStr += "INV_OID: " + invOid + "\n";
					logStr += "ACC_OID: " + AccNoOid + "\n";
					logStr += "ISIN_MIC_OID: " + isinMicOid + "\n";
					logStr += "ADD_DEF_CODE_OID: " + secAddDefOid + "\n";
					logStr += "MBR_OID: " + memberIdOid + "\n";
					logStr += "TYPE: " + DistressConstants.TIP_KALDIR + "\n";
					logStr += "AMOUNT: " + amount + "\n";
					logStr += "MBR_USER_CODE: " + spIn.getAsString("LIST", i, "MBR_USER_CODE") + "\n";
					logStr += "SENDER_MEMBER: " + spIn.getAsString("SENDER_MEMBER") + "\n";

					MkkLogger.log(MkkLevel.INFO, logStr);
					// Haciz kaldırılacak kıymet miktarı 0 ve daha küçük ise
					// işlem yapılmaz 0 dan büyük değerler için haciz kaldırma
					// işlemi yapılır
					if ((amount.compareTo(DistressConstants.ZERO.setScale(3)) > 0)) {
						// Haciz işlem tablosundaki verilere göre haciz
						// kayıtları bulunur.
						SP distbalance = new SP();
						distbalance.setServiceName(MksServiceEnum.SERVICE_GET_DISTRESS_REMOVE_LIST);
						distbalance.put("DIST_RMV_TYPE", distRemoveType);
						distbalance.put("FILE_NO", fileNo);
						distbalance.put("EXECUTIVE_OFFICE", executiveOffice);
						distbalance.put("INV_OID", invOid);
						distbalance.put("ACC_OID", AccNoOid);
						distbalance.put("ISIN_MIC_OID", isinMicOid);
						distbalance.put("ADD_DEF_CODE_OID", secAddDefOid);
						distbalance.put("MBR_OID", memberIdOid);
						distbalance.put("TYPE", DistressConstants.TIP_KALDIR);
						distbalance.put("AMOUNT", amount);
						SP distbalanceSP = ServiceExecuter.execute(distbalance);

						if (distbalanceSP.getSize("DIST_BALANCE_LIST") == 0)
							throw new KSPException(ErrorConstants.HC068_errorCode, "Kaldırılacak haciz bakiyesi bulunamamıştır.");

						int count;
						for (int k = 0; k < distbalanceSP.getSize("DIST_BALANCE_LIST"); k++) {
							String key = distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "DIST_INFO_OID");
							String refNo = distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "REF_NO");

							if (distInfoBalancesMap.containsKey(key)) {
								SP distInfoBalancesSP = (SP) distInfoBalancesMap.get(key);
								if (distInfoBalancesSP.getSize("DIST_BALANCE_LIST") > 0) {
									count = distInfoBalancesSP.getSize("DIST_BALANCE_LIST");
									if (distbalanceSP.existsKey("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"))
										distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
												distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"));

									distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
											distbalanceSP.get("DIST_BALANCE_LIST", k, "DIST_AMOUNT").toBigDecimal());
									distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "REF_NO", refNo);
								}
							}
							else {
								SP distInfoBalancesSP = new SP();
								count = 0;
								if (distbalanceSP.existsKey("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"))
									distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
											distbalanceSP.getAsString("DIST_BALANCE_LIST", k, "DIST_BALANCE_OID"));

								distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
										distbalanceSP.get("DIST_BALANCE_LIST", k, "DIST_AMOUNT").toBigDecimal());
								distInfoBalancesSP.put("REF_NO", refNo);
								distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "REF_NO", refNo);
								distInfoBalancesSP.put("DIST_RMV_TYPE", DistressConstants.TIP_KALDIR);
								distInfoBalancesSP.put("MSG_ID_OID", msg);
								distInfoBalancesSP.put("DIST_RMV_REASON_FLAG", spIn.getAsString("LIST", i, "DIST_RMV_REASON_FLAG"));
								distInfoBalancesMap.put(key, distInfoBalancesSP);
							}
						}
					}
					else {
						String log = "KIYMET ADET=0 HACIZ KALDIRMA ISLEMI YAPILMAZ";
						MkkLogger.log(MkkLevel.INFO, log);
					}
				}
			}
			if (spIn.existsKey("VDKOD")) {
				SP spHcz = new SP();
				spHcz.setServiceName(MksServiceEnum.HC12_CREATE_DISTRESS_REMOVAL);
				Iterator itDistInfoBalances = distInfoBalancesMap.entrySet().iterator();
				Map.Entry entdistInfoBalances;
				while (itDistInfoBalances.hasNext()) {
					entdistInfoBalances = (Map.Entry) itDistInfoBalances.next();
					spHcz.put("DIST_INFO_OID", entdistInfoBalances.getKey().toString());
					spHcz.putAll((SP) entdistInfoBalances.getValue());
					spHcz.put("VDKOD", vdKod);
					spHcz.put("HBN", fileNo);
					spHcz.put("DIST_RMV_TYPE", distRemoveType);
					ServiceExecuter.execute(spHcz);
				}
			}
			else if (spIn.existsKey("TAX_OFFICE")) {
				SP spHcz = new SP();
				spHcz.setServiceName(MksServiceEnum.HC12_CREATE_DISTRESS_REMOVAL);
				Iterator itDistInfoBalances = distInfoBalancesMap.entrySet().iterator();
				Map.Entry entdistInfoBalances;
				while (itDistInfoBalances.hasNext()) {
					entdistInfoBalances = (Map.Entry) itDistInfoBalances.next();
					spHcz.put("DIST_INFO_OID", entdistInfoBalances.getKey().toString());
					DistressInformation distInfo = session.get(DistressInformation.class,
							entdistInfoBalances.getKey().toString());
					String distInfoUserCodeMbrId = (session.get(Member.class, distInfo.getUsercodeMbrIdOid())).getMbrId();
					if (distInfo.getReason().equals(DistressConstants.HESABA_TEDBIR) && distInfoUserCodeMbrId.equals(KSPConstants.MKK_CODE)
							&& !spIn.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE))
						throw new KSPException(ErrorConstants.HC063_errorCode, "");
					SP entdistInfoBalancesSP = (SP) entdistInfoBalances.getValue();
					spHcz.putAll(entdistInfoBalancesSP);
					spHcz.put("EXECUTIVE_OFFICE", executiveOffice);
					spHcz.put("HBN", fileNo);
					spHcz.put("MBR_USER_CODE", spIn.getAsString("MBR_USER_CODE"));
					spHcz.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
					spHcz.put("FROM_CSV", true);
					ServiceExecuter.execute(spHcz);
					HibernateUtil.evict(distInfo);
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spReturn;
	}

	// DISTRESS_AUTOMATIC_DISTRESS_REMOVAL
	@MksService(serviceName = MksServiceEnum.DISTRESS_AUTOMATIC_DISTRESS_REMOVAL)
	public SP automaticDistressRemoval(SP spIn) throws KSPException {

		SP spReturn = new SP();

		String fileNo = spIn.getAsString("HBN");
		String vdKod = spIn.existsKey("VDKOD") ? spIn.getAsString("VDKOD") : "";
		String msg = spIn.getAsString("MSG_ID_OID");
		String distRequestOid = spIn.existsKey("DIST_REQUEST_OID") ? spIn.getAsString("DIST_REQUEST_OID") : "";
		BigDecimal price = spIn.existsKey("PRICE") ? new BigDecimal(spIn.getAsString("PRICE")).setScale(3, BigDecimal.ROUND_DOWN)
				: new BigDecimal(0).setScale(3, BigDecimal.ROUND_DOWN);
		String distRemoveType = spIn.existsKey("DIST_RMV_TYPE") ? spIn.getAsString("DIST_RMV_TYPE") : "";
		HashMap distInfoBalancesMap = new HashMap();
		try {
			// VDKOD ve HBNO ya göre istenilen tutardaki(PRICE)haciz
			// kaldırılacaktır.
			// -------------------------------- HC48 - HC50
			// --------------------------------//
			if (spIn.existsKey("VDKOD") && spIn.existsKey("HBN") && spIn.existsKey("PRICE")) {

				String log = "HC48 - HC50 HACIZ KALDIRMA BILGILERI";
				log += "MSG_ID_OID: " + msg + "\n";
				log += "DIST_PRICE: " + price + "\n";
				log += "DIST_RMV_TYPE: " + distRemoveType + "\n";
				MkkLogger.log(MkkLevel.INFO, log);
				SP distbalance = new SP();
				distbalance.put("FILE_NO", fileNo);
				distbalance.put("VD_KOD", vdKod);
				distbalance.put("PRICE", price);
				SP distbalanceSP = DistressUtil.getDistressRemoveListHC60HC48(distbalance);

				int count;
				for (int i = 0; i < distbalanceSP.getSize("DIST_BALANCE_LIST"); i++) {
					String key = distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "DIST_INFO_OID");
					String refNo = distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "REF_NO");

					if (distInfoBalancesMap.containsKey(key)) {
						SP distInfoBalancesSP = (SP) distInfoBalancesMap.get(key);
						if (distInfoBalancesSP.getSize("DIST_BALANCE_LIST") > 0) {
							count = distInfoBalancesSP.getSize("DIST_BALANCE_LIST");
							if (distbalanceSP.existsKey("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"))
								distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
										distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"));

							distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
									distbalanceSP.get("DIST_BALANCE_LIST", i, "DIST_AMOUNT").toBigDecimal());
						}
					}
					else {
						SP distInfoBalancesSP = new SP();
						count = 0;
						if (distbalanceSP.existsKey("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"))
							distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
									distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"));

						distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
								distbalanceSP.get("DIST_BALANCE_LIST", i, "DIST_AMOUNT").toBigDecimal());
						distInfoBalancesSP.put("REF_NO", refNo);
						distInfoBalancesSP.put("DIST_RMV_TYPE", distRemoveType);
						distInfoBalancesSP.put("MSG_ID_OID", msg);
						distInfoBalancesMap.put(key, distInfoBalancesSP);
					}
				}
				SP spHcz = new SP();
				spHcz.setServiceName(MksServiceEnum.HC12_CREATE_DISTRESS_REMOVAL);
				Iterator itDistInfoBalances = distInfoBalancesMap.entrySet().iterator();
				Map.Entry entdistInfoBalances;
				while (itDistInfoBalances.hasNext()) {
					entdistInfoBalances = (Map.Entry) itDistInfoBalances.next();
					spHcz.put("DIST_INFO_OID", entdistInfoBalances.getKey().toString());
					spHcz.putAll((SP) entdistInfoBalances.getValue());
					ServiceExecuter.execute(spHcz);
				}
			}
			else if (spIn.existsKey("VDKOD") && spIn.existsKey("HBN")) {
				// -------------------------------- HC60
				// --------------------------------//
				// VDKOD ve HBNO verilerine gore haciz iptal gerçekleşecek ve
				// tüm haciz kaldırılacaktır
				String log = "HC60 HACIZ KALDIRMA BILGILERI " + "\n";
				log += "MSG_ID_OID: " + msg + "\n";
				log += "DIST_RMV_TYPE: " + distRemoveType + "\n";
				MkkLogger.log(MkkLevel.INFO, log);

				SP distbalance = new SP();
				distbalance.put("FILE_NO", fileNo);
				distbalance.put("VD_KOD", vdKod);
				distbalance.put("FROM_HC60", true);
				SP distbalanceSP = DistressUtil.getDistressRemoveListHC60HC48(distbalance);

				int count;
				for (int i = 0; i < distbalanceSP.getSize("DIST_BALANCE_LIST"); i++) {
					String key = distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "DIST_INFO_OID");
					String refNo = distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "REF_NO");

					if (distInfoBalancesMap.containsKey(key)) {
						SP distInfoBalancesSP = (SP) distInfoBalancesMap.get(key);
						if (distInfoBalancesSP.getSize("DIST_BALANCE_LIST") > 0) {
							count = distInfoBalancesSP.getSize("DIST_BALANCE_LIST");
							if (distbalanceSP.existsKey("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"))
								distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
										distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"));

							distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
									distbalanceSP.get("DIST_BALANCE_LIST", i, "DIST_AMOUNT").toBigDecimal());
						}
					}
					else {
						SP distInfoBalancesSP = new SP();
						count = 0;
						if (distbalanceSP.existsKey("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"))
							distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_BALANCE_OID",
									distbalanceSP.getAsString("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"));

						distInfoBalancesSP.put("DIST_BALANCE_LIST", count, "DIST_AMOUNT",
								distbalanceSP.get("DIST_BALANCE_LIST", i, "DIST_AMOUNT").toBigDecimal());
						distInfoBalancesSP.put("REF_NO", refNo);
						distInfoBalancesSP.put("DIST_RMV_TYPE", distRemoveType);
						distInfoBalancesSP.put("MSG_ID_OID", msg);
						distInfoBalancesMap.put(key, distInfoBalancesSP);
					}
				}
				
				if(!distInfoBalancesMap.isEmpty()) {
					SP spHcz = new SP();
					spHcz.setServiceName(MksServiceEnum.HC12_CREATE_DISTRESS_REMOVAL);
					Iterator itDistInfoBalances = distInfoBalancesMap.entrySet().iterator();
					Map.Entry entdistInfoBalances;
					while (itDistInfoBalances.hasNext()) {
						entdistInfoBalances = (Map.Entry) itDistInfoBalances.next();
						spHcz.put("DIST_INFO_OID", entdistInfoBalances.getKey().toString());
						spHcz.putAll((SP) entdistInfoBalances.getValue());
						ServiceExecuter.execute(spHcz);
					}
				}
				else {
					// MKS3-398
					updateDistInfoForEmptyBalance(fileNo, vdKod, msg, distRemoveType);
				}
			}
			
			// E -haciz işlemleri için hareketsizleştirme iptal yapılır.
			SP docSp = new SP();
			docSp.setServiceName(MksServiceEnum.CANCEL_DORMANT_ACCOUNT_BY_REQ_OID);
			docSp.put("DIST_REQUEST_OID", distRequestOid);
			docSp.put("MESSAGE_OID", msg);
			docSp.put("SENDER_REFERENCE", "");
			docSp.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			docSp.put("SENDER", spIn.existsKey("SENDER") ? spIn.getAsString("SENDER") : KSPConstants.MKK_E_DISTRESS_USER);
			docSp.put("SOURCE", spIn.existsKey("SOURCE") ? spIn.getAsString("SOURCE") : "HC12");
			ServiceExecuter.execute(docSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spReturn;
	}

	public static SP validate(SP spIn) throws KSPException {

		SP spReturn = new SP();
		String isinMicOid = "";
		String AccNoOid = "";
		String invOid = "";
		String secAddDefOid = "";
		String memberIdOid = "";

		String regNo = spIn.existsKey("REG_NO") ? spIn.getAsString("REG_NO") : "";
		String memberCode = spIn.existsKey("SECURITY_MEMBER_CODE") ? spIn.getAsString("SECURITY_MEMBER_CODE") : "";
		String AccountNo = spIn.existsKey("ACCOUNT_NO") ? spIn.getAsString("ACCOUNT_NO") : "";
		String mic = spIn.existsKey("MIC") ? spIn.getAsString("MIC") : "";
		String isin = spIn.existsKey("ISIN") ? spIn.getAsString("ISIN") : "";
		String secAddDefCode = spIn.existsKey("ADD_DEF_CODE") ? spIn.getAsString("ADD_DEF_CODE") : "";

		try {
			if (!"".equals(memberCode)) {
				// Haciz işlem Hesap Bilgi tablosundan çekilen KıymetUyeKod a
				// göre memberIdOid bulunur.
				SP member = DistressUtil.call_ACCOUNT_GET_MEMBER(memberCode, "");
				if (member.existsKey("MBR_OID")) {
					memberIdOid = member.getAsString("MBR_OID");
				}
				else {
					if (spIn.existsKey("EHACIZ")) {
						if (spIn.getAsString("EHACIZ").equals("1")) {
							SP controlSP = new SP();
							controlSP.put("OLD_MBR_ID", memberCode);
							controlSP.put("DIFFERENCE", true);
							controlSP.setServiceName(MksServiceEnum.GET_UPDATED_MBR_CODE_INFO);
							controlSP = ServiceExecuter.execute(controlSP);
							if (controlSP.getSize("MBR_TABLE") > 0) {
								memberCode = controlSP.getAsString("MBR_TABLE", 0, "NEW_MBR_ID");
								member = DistressUtil.call_ACCOUNT_GET_MEMBER(memberCode, "");
								if (member.existsKey("MBR_OID")) {
									memberIdOid = member.getAsString("MBR_OID");
								}
								else
									throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { memberCode });
							}
							else
								throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { memberCode });
						}
						else
							throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { memberCode });
					}
					else {
						throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { memberCode });
					}
				}

				if (!"".equals(AccountNo)) {
					// Haciz işlem tablosundan çekilen hesapNoya göre oid
					// bulunur.
					SP hesap = DistressUtil.getAccountSP(AccountNo, memberCode);

					if (hesap.existsKey("ACC_OID"))
						AccNoOid = hesap.getAsString("ACC_OID");
					else {
						hesap = DistressUtil.getAccountUpdateSP(AccountNo, memberCode);
						if (hesap.existsKey("ACC_OID"))
							AccNoOid = hesap.getAsString("ACC_OID");
						else
							throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap No Üyede açılmış olmalıdır.");
					}

					if (!"".equals(regNo)) {
						SP regSp = DistressUtil.getInvestorByRegNo(regNo, KSPConstants.HEPSI);
						if (regSp.existsKey("INV_OID"))
							invOid = regSp.getAsString("INV_OID");
						else
							throw new KSPException(ErrorConstants.Y017_errorCode, "Sicil tanımlı olmalıdır.");

						// Y138 : Hesap No ile sicil no eşleşmiş olmalıdır.
						if (!AccNoOid.equals("")) {
							SP temp = new SP();
							temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
							temp.put("CRI_REG_NO", regNo);
							temp.put("MBR_ID", memberCode);
							temp.put("INV_STAT", KSPConstants.HEPSI);
							temp = ServiceExecuter.execute(temp);
							boolean isFound = false;
							for (int n = 0; n < temp.getSize("LIST"); n++) {
								if (AccNoOid.equals(temp.getAsString("LIST", n, "ACC_OID"))) {
									isFound = true;
									break;
								}
							}
							if (!isFound)
								throw new KSPException(ErrorConstants.Y138_errorCode, "Hesap No ile sicil no eşleşmiş olmalıdır.");
						}
					}
				}
			}

			// Haciz işlem tablosundan çekilen ektanım koduna göre oid bulunur.
			if (!"".equals(secAddDefCode)) {
				SP sp = DistressUtil.getAddDefSP("", secAddDefCode);
				if (sp.existsKey("ADD_DEF_OID"))
					secAddDefOid = sp.getAsString("ADD_DEF_OID");
				else
					throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { secAddDefCode });
			}

			if (!"".equals(mic) && !"".equals(isin)) {
				SP micSp = DistressUtil.getMicSP(mic);
				if (!micSp.existsKey("MIC_OID"))
					throw new KSPException(ErrorConstants.TM240_errorCode, "MIC kodu MICS listesinde tanımlı olmalıdır.");

				SP spOut = DistressUtil.getIsinMicSP("", mic, isin);
				if (spOut.existsKey("ISIN_MIC_OID"))
					isinMicOid = spOut.getAsString("ISIN_MIC_OID");
				else
					throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });

			}
			else if (!"".equals(isin)) {
				// isin değerine göre isinMicOid değeri bulunur
				SP spOut = DistressUtil.getIsinMicSP("", isin);
				if (spOut.getSize("ISIN_MIC") > 0)
					isinMicOid = spOut.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");
				else
					throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { "", isin });
			}

			spReturn.put("INV_OID", invOid);
			spReturn.put("MBR_ID_OID", memberIdOid);
			spReturn.put("ACC_NO_OID", AccNoOid);
			spReturn.put("ISIN_MIC_OID", isinMicOid);
			spReturn.put("SEC_ADD_DEF_OID", secAddDefOid);
			return spReturn;

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spReturn;
	}

	public static SP createDistRmvInfo(SP inSp) throws KSPException {
		return createDistRmvInfo(inSp, KSPConstants.OP_STAT_GIRIS);
	}
	
	public static SP createDistRmvInfo(SP inSp, String opStat) throws KSPException {
		Session session = null;
		SP tempSp = new SP();

		final String INV_STAT_ALL = "ALL";
		try {
			session = HibernateUtil.getSession();

			Date noticeDate = new MKKDateTime().getDateTime();
			String fileNo = inSp.getAsString("MKK_HC_DOSYA_NUMARASI");
			String expl = inSp.getAsString("MKK_HC_ACIKLAMA");
			String reason = inSp.getAsString("MKK_HC_NEDEN");
			String execOffice = inSp.getAsString("MKK_HC_ICRA_DAIRESI");
			String sender = inSp.getAsString("SENDER");
			String senderMember = inSp.getAsString("SENDER_MEMBER");
			String invRegNo = inSp.getAsString("MKK_HC_INV_REG_NO");
			String munfInvRegNo = inSp.getAsString("MKK_HC_MUNF_INV_REG_NO");
			String distRmvRefNo = DistressUtil.getRefNo("SEQ_DISTRESS_CONTRACTNO");

			String distRmvFlag = inSp.getAsString("DIST_RMV_FLAG");
			String distInfoOid = inSp.getAsString("DIST_INFO_OID");
			String distRmvType = inSp.getAsString("DIST_RMV_TYPE");

			String sendToMember = null;
			String sendToAcc = null;
			String sendToSubAcc = null;

			String sendToMemberOid = null;
			String munfInvRegNoOid = null;
			String sendToAccountOid = null;
			String sendToSubAccOid = null;

			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", senderMember);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				memberSP.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				memberSP.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			memberSP.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			memberSP.put("MSG_FUNCTION", DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY);
			memberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			memberSP.put("MIC_CODE", "");

			SP memberSPout = ServiceExecuter.execute(memberSP);
			memberSP.putAll(memberSPout);

			if (inSp.existsKey("MKK_HC_KIYM_GOND_UYE"))
				sendToMember = inSp.get("MKK_HC_KIYM_GOND_UYE").toString();
			if (inSp.existsKey("MKK_HC_KIYM_GOND_HESAP"))
				sendToAcc = inSp.get("MKK_HC_KIYM_GOND_HESAP").toString();
			if (inSp.existsKey("MKK_HC_KIYM_GOND_ALT_HESAP"))
				sendToSubAcc = inSp.get("MKK_HC_KIYM_GOND_ALT_HESAP").toString();

			if (sendToMember != null && sendToAcc != null && sendToSubAcc != null) {
				sendToMember = inSp.getAsString("MKK_HC_KIYM_GOND_UYE");
				sendToAcc = inSp.getAsString("MKK_HC_KIYM_GOND_HESAP");
				sendToSubAcc = inSp.getAsString("MKK_HC_KIYM_GOND_ALT_HESAP");

				tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				if (senderMember.equals(KSPConstants.MKK_CODE))
					tempSp.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
				else
					tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
				tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
				tempSp.put("MSG_FUNCTION", DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY);
				tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tempSp.put("MEMBER_ID", sendToMember);
				tempSp = ServiceExecuter.execute(tempSp);
				sendToMemberOid = tempSp.get("MBR_OID").toString();

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				if (senderMember.equals(KSPConstants.MKK_CODE))
					tempSp.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
				else
					tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
				tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
				tempSp.put("MSG_FUNCTION", DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY);
				tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				tempSp.put("MEMBER_ID", sendToMember);
				tempSp.put("ACC_NO", sendToAcc);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					sendToAccountOid = tempSp.get("ACC_OID").toString();

				tempSp = DistressUtil.getSubAccount(new SP().put("subAccCode", sendToSubAcc));
				if (!tempSp.isEmpty())
					sendToSubAccOid = tempSp.getAsString("subAccOid");
			}

			String invRegNoOid = "";
			tempSp = DistressUtil.getInvestorByRegNo(invRegNo, INV_STAT_ALL);
			if (!tempSp.isEmpty())
				invRegNoOid = tempSp.getAsString("INV_OID");

			if (!munfInvRegNo.equals("")) {

				SP munfInvSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
						.put("CRI_REG_NO", munfInvRegNo)
						.put("INV_STAT", "ALL"));
				if (!munfInvSp.isEmpty())
					munfInvRegNoOid = munfInvSp.getAsString("INV_OID");
			}

			DistressRemoveInformation disRem = new DistressRemoveInformation();

			disRem.setCreditCsdAccIdOid(sendToAccountOid);
			disRem.setCreditInvRegNoOid(munfInvRegNoOid);
			disRem.setCreditMbrOid(sendToMemberOid);
			disRem.setCreditSubAccIdOid(sendToSubAccOid);
			disRem.setExecutiveOffice(execOffice);
			disRem.setExplanation(expl);
			disRem.setFileNo(fileNo);
			disRem.setInvRegNoOid(invRegNoOid);
			disRem.setReason(reason);
			disRem.setNoticeDate(noticeDate);
			disRem.setOpStat(opStat);
			disRem.setRefNo(new BigDecimal(distRmvRefNo));
			disRem.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			disRem.setUsercode(sender);
			disRem.setUsercodeMbrIdOid(DistressUtil.call_ACCOUNT_GET_MEMBER(senderMember, "").getAsString("MBR_OID"));
			disRem.setMsgIdOid(inSp.getAsString("MESSAGE_OID"));

			disRem.setDistRemovalFlag(distRmvFlag);
			disRem.setDistInfoOid(distInfoOid);
			disRem.setDistRmvType(distRmvType);

			session.save(disRem);

			String senderOid = "";
			SP temp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
					.put("USER_CODE", sender));
			if (temp.existsKey("USER_OID"))
				senderOid = temp.getAsString("USER_OID");

			DistInfoUpdateLog diul = new DistInfoUpdateLog();
			diul.setExecutiveOffice(disRem.getExecutiveOffice());
			diul.setFileNo(disRem.getFileNo());
			diul.setReason(disRem.getReason());
			diul.setDistRemovalFlag(disRem.getDistRemovalFlag());
			diul.setExplanation(disRem.getExplanation());
			diul.setRelatedRefOid(disRem.getObjid());

			diul.setOpType(DistressConstants.OP_TYPE_C);
			diul.setMsgIdOid(disRem.getMsgIdOid());
			diul.setSdrMbrUserOid(senderOid);
			diul.setRecDate(new MKKDateTime().getDateTime());
			diul.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(diul);

			session.flush();

			inSp.put("MKK_HC_RMV_OID", disRem.getObjid());
			inSp.put("MKK_HCZ_KLR_REFERANS_NUMARASI", disRem.getRefNo());
			inSp.put("MKK_HC_INV_REG_NO_OID", invRegNoOid);
			inSp.put("MKK_HC_DIST_REF_NO", disRem.getRefNo());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return inSp;
	}

	/**
	 * MKK_HC12_CREATE_DISTRESS_REMOVE_ENTRY
	 * 
	 * @param inSp
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC12_CREATE_DISTRESS_REMOVE_ENTRY)
	public SP processOrder_CREATE_NEW_REMOVE_ENTRY(SP inSp) throws KSPException {
		SP outSp = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			/////////////////// Order Free Information From the SP////////////////////
			String invRegNo = inSp.getAsString("MKK_HC_INV_REG_NO");// Yatırımcı Sicil No
			String plListOid = null;
			Query<?> query = null;
			List list = null;
			String senderMember = inSp.getAsString("SENDER_MEMBER");// Gönderen Üye
			String sender = inSp.getAsString("SENDER");// Gönderen Kullanıcı
			String disRemOid = inSp.getAsString("MKK_HC_RMV_OID");
			String loginMember = inSp.getAsString("MKK_LOGIN_MEMBER"); // login olan Uye Kodu
			//////////////////////////////////////////////////////////////////////////

			if (inSp.existsKey("MKK_HC_RT_LIST_OID"))
				plListOid = inSp.getAsString("MKK_HC_RT_LIST_OID");

			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				SP accessControlSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
						.put("USER_CODE", sender)
						.put("MBR_ID", senderMember)
						.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI)
						.put("MSG_PURPOSE", DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY));
				if (accessControlSp.isEmpty())
					throw new KSPException(ErrorConstants.MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
			}

			if (plListOid != null) {
				String plSdrMbr = "", plSdrAcc = "", plSdrSubAcc = "", plRcvMbr = "",
						plRcvAcc = "", plRcvSubAcc = "", plContractNo = "", plReason = "";

				SP plSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
						.put("PL_LIST_OID", plListOid));
				String sdrMbrOid = plSp.getAsString("SENDER_MEMBER");
				String sdrAccOid = plSp.getAsString("SENDER_ACCOUNT");
				String sdrSubAccOid = plSp.getAsString("SENDER_SUBACCOUNT");
				String rcvMbrOid = plSp.getAsString("RCV_MEMBER");
				String rcvAccOid = plSp.getAsString("RCV_ACCOUNT");
				String rcvSubAccOid = plSp.getAsString("RCV_SUBACCOUNT");

				SP mbrSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
						.put("OID", sdrMbrOid));
				plSdrMbr = mbrSp.getAsString("MBR_ID");

				SP accSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
						.put("OID", sdrAccOid));
				plSdrAcc = accSp.getAsString("ACC_NO");

				SP subAccSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
						.put("subAccOid", sdrSubAccOid));
				plSdrSubAcc = subAccSp.getAsString("subAccCode");

				SP rcvMbrSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
						.put("OID", rcvMbrOid));
				plRcvMbr = rcvMbrSp.getAsString("MBR_ID");

				SP rcvAccSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
						.put("OID", rcvAccOid));
				plRcvAcc = rcvAccSp.getAsString("ACC_NO");

				SP rcvSubAccSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
						.put("subAccOid", rcvSubAccOid));
				plRcvSubAcc = rcvSubAccSp.getAsString("subAccCode");

				plContractNo = plSp.getAsString("CONTRACT_NO");
				plReason = plSp.getAsString("REASON");

				inSp.put("PL_SENDER_MEMBER", plSdrMbr);
				inSp.put("PL_SENDER_ACCOUNT", plSdrAcc);
				inSp.put("PL_SENDER_SUBACCOUNT", plSdrSubAcc);
				inSp.put("PL_RECEIVER_MEMBER", plRcvMbr);
				inSp.put("PL_RECEIVER_ACCOUNT", plRcvAcc);
				inSp.put("PL_RECEIVER_SUBACCOUNT", plRcvSubAcc);
				inSp.put("PL_CONTRACT_NO", plContractNo);
				inSp.put("PL_REASON", plReason);
			}
			else {
				inSp.put("PL_RECEIVER_MEMBER", KSPConstants.MKK_CODE);
				inSp.put("PL_SENDER_MEMBER", KSPConstants.MKK_CODE);
			}

			////////////////// Order Related Information///////////////////////////////
			String intInstCode = inSp.getAsString("MKK_HC_ARACI_KURUM");
			String mic = inSp.getAsString("MKK_HC_MIC");
			String isin = inSp.getAsString("MKK_HC_ISIN");
			String addDefCode = inSp.getAsString("MKK_HC_EK_TANIM");
			String removeAmount = inSp.getAsString("MKK_HC_HACIZ_KALDIRILACAK_ADET");
			String hcListOid = inSp.getAsString("MKK_HC_LIST_OID");
			///////////////////////////////////////////////////////////////////////////

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır;
			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				SP privilegeSP = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
						.put("USER_CODE", sender)
						.put("MBR_ID", senderMember)
						.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI)
						.put("MSG_PURPOSE", DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY));
				if (privilegeSP.isEmpty())
					throw new KSPException(ErrorConstants.MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
			}

			// Haciz Kayıt Bilgileri Kontrol
			SP isinMicSP = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
					.put("MIC", mic)
					.put("ISIN", isin));
			String isinMicOid = null;
			if (!isinMicSP.isEmpty())
				isinMicOid = isinMicSP.get("ISIN_MIC_OID").toString();
			else
				throw new KSPException(ErrorConstants.HC001_errorCode, "Sistem Hatası. Haciz Kaldırılacak Kıymet Sistemde Bulunamadı!.");

			SP addDefSP = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF)
					.put("ADD_DEF_CODE", addDefCode));
			String addDefCodeOid = null;
			if (!addDefSP.isEmpty())
				addDefCodeOid = addDefSP.get("ADD_DEF_OID").toString();
			else
				throw new KSPException(ErrorConstants.HC002_errorCode,
						"Sistem Hatası. Haciz Kaldırılacak Olan Kıymetin Ek tanımı Sistemde Bulunamadı!.");

			// RegNoOid bulunur
			SP invSP = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
					.put("CRI_REG_NO", invRegNo)
					.put("INV_STAT", KSPConstants.HEPSI));
			String invRegNoOid = invSP.getAsString("INV_OID");

			// DistInfodan regnoOid ve opstat=ON'a göre ilgili haciz kaydı sorgulanır.
			query = session.createQuery("select disInfo.objid from DistressInformation disInfo " +
					"where disInfo.opStat=:opStat " +
					"and disInfo.distressInvOid=:distressInvOid ");

			query.setParameter("opStat", "ON");
			query.setParameter("distressInvOid", invRegNoOid);
			list = query.list();
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.TM167_errorCode, "");

			query = session.createQuery("select disBalance.amount from DistressBalance disBalance " +
					"where disBalance.distListOid = :distListOid " +
					"and disBalance.isinsMicOid = :isinsMicOid " +
					"and disBalance.secAddDefOid = :secAddDefOid ");
			query.setParameter("isinsMicOid", isinMicOid);
			query.setParameter("secAddDefOid", addDefCodeOid);
			query.setParameter("distListOid", hcListOid);

			list = query.list();
			if (!list.isEmpty()) {
				if (new BigDecimal(removeAmount).compareTo(new BigDecimal(list.get(0).toString())) > 0)
					throw new KSPException(ErrorConstants.B036_errorCode, "");
			}

			if (!loginMember.equals(KSPConstants.MKK_CODE)) {
				if (!loginMember.equals(intInstCode))
					throw new KSPException(ErrorConstants.TM420_errorCode, "");
			}

			SP secPriceSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE)
					.put("ISIN_MIC_OID", isinMicOid));
			BigDecimal secPrice = null;
			BigDecimal trlAmount = DistressConstants.ZERO;

			if (secPriceSp.existsKey("SECURITY_PRICE")) {
				secPrice = secPriceSp.get("SECURITY_PRICE").toBigDecimal();
				if (inSp.get("MKK_HC_IS_FON").toString().equals("0"))
					trlAmount = secPrice.multiply(new BigDecimal(removeAmount));
				else // fon ise
					trlAmount = secPrice.multiply(new BigDecimal(removeAmount)).setScale(0, BigDecimal.ROUND_UP);
			}

			String distInfoOid = inSp.getAsString("DIST_INFO_OID");

			// NEW CODE

			String secTransStr;
			String reason = inSp.getAsString("MKK_HC_NEDEN");
			// ----------------------------------------------------------------------------------------
			// HC12CSV'den gelen satış amaçlı haciz kaldırma işlemleri için
			// kıymet gönderimi Y olacak
			// ----------------------------------------------------------------------------------------
			if (inSp.existsKey("FROM_CSV") || inSp.existsKey("FROM_E_DISTRESS")) {
				if (inSp.existsKey("FROM_CSV") && reason.equals("P")) {
					secTransStr = "Y";
				}
				else if (inSp.existsKey("FROM_E_DISTRESS") || (inSp.existsKey("FROM_CSV") && !reason.equals("P"))) {
					// --------------------------------------------------------------------------------------------------------------------------------
					// Eğer dist_info'ya ait iştirak varsa kıymet gönderimi "hayır" seçilecek, eğer iştirak yoksa kıymet gönderimi "evet" seçilecek
					// --------------------------------------------------------------------------------------------------------------------------------
					BigDecimal refNo = inSp.get("REFERENCE_NO").toBigDecimal(); // Dist_info_rel'de tutulan refNo
					query = session.createQuery(
							"select dr from DistressInfoRelation dr where dr.distInfo.objid = :distInfoOid and dr.referenceNo =:referenceNo ");
					query.setParameter("distInfoOid", distInfoOid);
					query.setParameter("referenceNo", refNo);
					list = query.list();
					DistressInfoRelation distInfoRel;
					secTransStr = "N";
					if (list.size() == 1) {
						distInfoRel = (DistressInfoRelation) list.get(0);
						if (distInfoRel.getRelatedRefNo().compareTo(new BigDecimal(1)) == 0)
							secTransStr = "Y";
					}
				}
				else {
					// --------------------------------------------------------------------------------------------------------------------------------
					// İlgili referansa ait iştirak varsa kıymet gönderimi "hayır" seçilecek, eğer iştirak yoksa kıymet gönderimi "evet" seçilecek
					// --------------------------------------------------------------------------------------------------------------------------------
					BigDecimal refNo = inSp.get("REFERENCE_NO").toBigDecimal(); // Dist_info_rel'de tutulan refNo
					Query qSecTrans = session.createQuery("select dr from DistressInfoRelation dr where dr.referenceNo= :refNo ");
					qSecTrans.setParameter("refNo", refNo);
					List lSecTrans = qSecTrans.list();

					secTransStr = "Y";
					if (lSecTrans.size() > 1)
						secTransStr = "N";
				}
			}
			else {
				secTransStr = inSp.get("MKK_HC_KIYMET_GONDERIMI").toBoolean() ? "Y" : "N";
			}

			MkkLogger.log(MkkLevel.INFO, "Kıymet gönderimi : " + secTransStr);

			DistressTransactions disTrans = new DistressTransactions();
			disTrans.setAmount(new BigDecimal(removeAmount));
			disTrans.setTrlAmount(trlAmount);
			disTrans.setDistListOid(hcListOid);
			disTrans.setExecAmount(DistressConstants.ZERO);
			disTrans.setIsinMicOid(isinMicOid);
			disTrans.setOpStat("GR");
			disTrans.setOpType("C");
			disTrans.setIsSecTrans(secTransStr);
			disTrans.setSecAddDefOid(addDefCodeOid);
			disTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			disTrans.setRelatedRefOid(disRemOid);

			session.save(disTrans);
			session.flush();

			String logStr = "HC12 DIST_TRANSACTION ALANLARI :\n";
			logStr += "AMOUNT: " + removeAmount + "\n";
			logStr += "ISIN_MIC_OID: " + isinMicOid + "\n";
			logStr += "DIS_LIST_OID: " + hcListOid + "\n";
			logStr += "ADD_DEF_CODE_OID: " + addDefCodeOid + "\n";
			logStr += "DIST_RMV_INFO_OID: " + disRemOid + "\n";

			MkkLogger.log(MkkLevel.INFO, logStr);

			inSp.put("MKK_HC_KIYMET_GONDERIMI", secTransStr);
			DistressUtil.call_NOTIFICATION(inSp, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	/**
	 * MKK_HC12_APPROVE
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC12_APPROVE)
	public SP processOrder_MKK_DISTRESS_REMOVE_APPROVE(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP tempSp = null;
		SP notifSp = new SP();
		Session session = null;

		String transactionBound = inSp.get("MKK_IS_TRANSACTION_BOUND").toString();
		try {
			session = HibernateUtil.getSession();

			Query<?> query = null;
			String refNo = inSp.get("MKK_HCZ_KLR_REFERANS_NUMARASI").toString();
			String distInfoOid = inSp.getAsString("DIST_INFO_OID");
			String msgIdOid = inSp.get("MESSAGE_OID").toString();
			String msgSeq = inSp.get("ORDER_INDEX").toString();
			String sender = inSp.get("MKK_HC_SENDER").toString();
			String senderMember = inSp.get("MKK_HC_SENDER_MEMBER").toString();
			String loginMember = inSp.getAsString("SENDER_MEMBER"); // login olan Uye Kodu

			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", senderMember);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				memberSP.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				memberSP.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			memberSP.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			memberSP.put("MSG_FUNCTION", DistressConstants.HC12_PURPOSE_APPROVE);
			memberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			memberSP.put("MIC_CODE", "");

			SP memberSPout = ServiceExecuter.execute(memberSP);
			memberSP.putAll(memberSPout);

			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				tempSp = ServiceExecuter.execute(new SP()
						.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
						.put("USER_CODE", sender)
						.put("MBR_ID", senderMember)
						.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI)
						.put("MSG_PURPOSE", DistressConstants.HC12_PURPOSE_APPROVE));
				if (tempSp.isEmpty())
					throw new KSPException(ErrorConstants.MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
			}

			tempSp = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE)
					.put("MKK_INST_CODE", KSPConstants.HACIZ_KALDIRMA_TALIMATI));
			String instCodeOid = "";
			if (!tempSp.isEmpty())
				instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");
			else
				throw new KSPException(ErrorConstants.HC003_errorCode, "Sistem Hatası. Haciz Kaldırma Talimat Kodu Sistemde Bulunamadı!.");

			tempSp = DistressUtil.getSubAccount(new SP().put("subAccCode", KSPConstants.HACZ));
			String fromSubOid = "";
			if (!tempSp.isEmpty())
				fromSubOid = tempSp.getAsString("subAccOid");
			else
				throw new KSPException(ErrorConstants.HC004_errorCode, "Sistem Hatası.Alt Hesap Sistemde Bulunamadı!.");

			// Kullanılan althesap kodları
			String tekaSubOid = DistressUtil.getSubAccount(KSPConstants.TRANSFER_EDILECEK_KIYMETLER).getAsString("subAccOid");
			String sblkSubOid = DistressUtil.getSubAccount(KSPConstants.SARTLI_VIRMAN_BLOKAJ).getAsString("subAccOid");
			String optdSubOid = DistressUtil.getSubAccount(KSPConstants.ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI).getAsString("subAccOid");
			String tavbSubOid = DistressUtil.getSubAccount(KSPConstants.TAV).getAsString("subAccOid");
			String fblkSubOid = DistressUtil.getSubAccount(KSPConstants.FBLK).getAsString("subAccOid");
			String itbkSubOid = DistressUtil.getSubAccount(KSPConstants.ITFA_BLOKAJ).getAsString("subAccOid");
			String upblSubOid = DistressUtil.getSubAccount(KSPConstants.UPAK_BLOKAJ).getAsString("subAccOid"); 
			String spblSubOid = DistressUtil.getSubAccount(KSPConstants.SARTLI_PIYASA_BLOKAJ).getAsString("subAccOid");

			// Talimat Numarası
			String instId = DistressUtil.getRefNo("SEQ_INSTRUCTION_ID");
			// Talimat genel parametreleri
			MKKDateTime instDate = new MKKDateTime(true);
			MKKDateTime instTime = new MKKDateTime(false);
			MKKDateTime instStartDate = instDate;
			MKKDateTime instStartTime = instTime;
			MKKDateTime instEndDate = instStartDate;
			MKKDateTime instEndTime = new MKKDateTime(KSPConstants.DEFAULT_INST_END_TIME);

			query = session.createQuery("select disRem from DistressRemoveInformation disRem where disRem.refNo=:refNo");
			query.setParameter("refNo", new BigDecimal(refNo));
			List list = query.list();

			DistressRemoveInformation disRemInf = null;
			String distRmvReason; // Haciz kaldırma nedeni;
			String secTransStr = ""; // Haciz kaldırma nedeni;

			if (!list.isEmpty()) {
				disRemInf = (DistressRemoveInformation) list.get(0);
				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disRemInf);
					session.refresh(disRemInf);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				distRmvReason = disRemInf.getReason();

				String sendToMemberOid = null;
				String sendToAccountOid = null;
				String sendToSubAccountOid = null;

				if (!disRemInf.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.TM143_errorCode, "Haciz Kaldırma Referans Numarasının Durum Kodu KG Olmalıdır!.");

				disRemInf.setOpStat("ON");
				disRemInf.setMsgIdOid(msgIdOid);
				session.update(disRemInf);
				session.flush();

				DistressUtil.updateDistressInformationDistRmvFlag(disRemInf.getDistInfoOid(), disRemInf.getDistRemovalFlag());

				query = session.createQuery("select disTrans from DistressTransactions disTrans " +
						"where disTrans.relatedRefOid=:relatedRefOid " +
						"and disTrans.opStat=:opStat " +
						"and disTrans.opType=:opType");
				query.setParameter("relatedRefOid", disRemInf.getObjid());
				query.setParameter("opStat", "GR");
				query.setParameter("opType", "C");

				list = query.list();
				DistressTransactions disTrans = null;
				if (!list.isEmpty()) {
					/**
					 * Satış amaçlı haciz kaldırma işleminde iştirak hacizleri
					 * de güncellenir.
					 */
					List relatedDistInfoList = null;
					if (distRmvReason.equals("P")) {
						/**
						 * Satış amaçlı haciz kaldırma işleminin iştirakleri bulunur.
						 */
						StringBuilder queryBuilder = new StringBuilder();
						queryBuilder.append("SELECT DISTINCT REL2.DIST_INFO_OID ");
						queryBuilder.append("  FROM DIST_INFO_RELS REL2 ");
						queryBuilder.append(" WHERE REL2.RECORD_STATUS = 'A' ");
						queryBuilder.append("   AND REL2.REFERENCE_NO IN (SELECT DISTINCT REL1.REFERENCE_NO ");
						queryBuilder.append("                               FROM DIST_INFO_RELS REL1 ");
						queryBuilder.append("                              WHERE REL1.RECORD_STATUS = 'A' ");
						queryBuilder.append("                                AND REL1.DIST_INFO_OID = :distInfoOid) ");
						queryBuilder.append("   AND REL2.DIST_INFO_OID <> :distInfoOid ");

						Query distInfoQuery = session.createSQLQuery(queryBuilder.toString());
						distInfoQuery.setParameter("distInfoOid", distInfoOid);
						relatedDistInfoList = distInfoQuery.list();

						MkkLogger.log(MkkLevel.INFO, distInfoOid + " icin " + relatedDistInfoList.size() + " adet istirak haczi bulunmustur.");
					}

					for (int i = 0; i < list.size(); i++) {
						SP instructionSp = new SP();
						disTrans = (DistressTransactions) list.get(i);

						secTransStr = disTrans.getIsSecTrans();

						// Update edilecek kayıt, birbirini ezme durumunu
						// engellemek için kilitlenir.
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disTrans);
							session.refresh(disTrans);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}

						// Bu Harekete Ait HC_LIST BUL
						query = session.createQuery("select disList from DistressList disList " +
								"where disList.objid=:objid");
						query.setParameter("objid", disTrans.getDistListOid());
						List listNext = query.list();
						DistressList distressList = null;
						if (!list.isEmpty()) {

							distressList = (DistressList) listNext.get(0);

							if (secTransStr.equals("Y")) {
								sendToMemberOid = disRemInf.getCreditMbrOid();
								sendToAccountOid = disRemInf.getCreditCsdAccIdOid();
								sendToSubAccountOid = disRemInf.getCreditSubAccIdOid();
							}

							MkkLogger.log(MkkLevel.INFO, distressList.getReferenceNo() + " referanslı bakiye için kıymet gönderimi : "
									+ ("Y".equals(secTransStr) ? "EVET" : "HAYIR"));

							DistressBalance disBalanceTmp = DistressUtil.findDistBalanceExist(new SP()
									.put("MKK_HC_LIST_OID", distressList.getObjid())
									.put("MKK_HC_ISIN_MIC_OID", disTrans.getIsinMicOid())
									.put("MKK_HC_SEC_ADD_DEF_OID", disTrans.getSecAddDefOid()));

							if (disBalanceTmp.getAmount().equals(DistressConstants.ZERO))
								throw new KSPException(ErrorConstants.B036_errorCode, "Bakiye yetersiz!");

							if (!loginMember.equals(KSPConstants.MKK_CODE)) {

								SP fromMemberSP = ServiceExecuter.execute(new SP()
										.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
										.put("OID", distressList.getFromMbrIdOid()));

								if (!loginMember.equals(fromMemberSP.getAsString("MBR_ID")))
									throw new KSPException(ErrorConstants.TM420_errorCode, "");

							} // end if loginMember != MKK

							notifSp.clear();
							notifSp.putAll(inSp);
							notifSp.put("MKK_HC_DIST_REF_NO", inSp.getAsString("HCZ_TABLE", i, "MKK_HC_DIST_REF_NO"));
							notifSp.put("MKK_PARAM", KSPConstants.MKK_CODE);
							notifSp.put("SUBJECT_PARAM", "HACİZ KALDIRMA BİLDİRİMİ");
							notifSp.removeAll("HCZ_TABLE");

							SP notSP = new SP();

							notSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
							notSP.put("OID", distressList.getFromMbrIdOid());
							notSP = ServiceExecuter.execute(notSP);
							notifSp.put("MKK_HC_ARACI_KURUM", notSP.getAsString("MBR_ID"));
							notifSp.put("PL_RECEIVER_MEMBER", notSP.getAsString("MBR_ID"));
							notifSp.put("PL_SENDER_MEMBER", KSPConstants.MKK_CODE);

							notSP.clear();
							notSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
							notSP.put("OID", distressList.getFromCsdAccIdOid());
							notSP = ServiceExecuter.execute(notSP);
							notifSp.put("MKK_HC_YATIRIMCI_HESAP", notSP.getAsString("ACC_NO"));

							notSP.clear();
							notSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
							notSP.put("subAccOid", null != disRemInf.getCreditSubAccIdOid() ? disRemInf.getCreditSubAccIdOid() : distressList.getFromSubAccIdOid());
							notSP = ServiceExecuter.execute(notSP);
							notifSp.put("MKK_HC_YATIRIMCI_ALT_HESAP", notSP.getAsString("subAccCode"));

							notSP.clear();
							notSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
							notSP.put("ISIN_MIC_OID", disTrans.getIsinMicOid());
							notSP = ServiceExecuter.execute(notSP);
							notifSp.put("MKK_HC_ISIN", notSP.get("ISIN"));
							notifSp.put("MKK_HC_MIC", notSP.get("MIC"));

							notSP.clear();
							notSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
							notSP.put("ADD_DEF_OID", disTrans.getSecAddDefOid());
							notSP = ServiceExecuter.execute(notSP);
							notifSp.put("MKK_HC_EK_TANIM", notSP.get("ADD_DEF_CODE"));

							notifSp.put("MKK_HC_HACZE_ADET", disTrans.getAmount());

							notifSp.put("MKK_HC_ISLENEN_BAKIYE", disTrans.getAmount());

							notifSp.put("MKK_HC_KIYMET_GONDERIMI", secTransStr);

							if (distressList.getPlListOid() != null) {
								// ---------------------------
								// REHİN-TEMİNAT İŞLEMLERİ !!!!
								// ---------------------------
								String plListOid = distressList.getPlListOid();

								if (plListOid != null) {
									String plSdrMbr = "", plSdrAcc = "", plSdrSubAcc = "", plRcvMbr = "",
											plRcvAcc = "", plRcvSubAcc = "", plContractNo = "", plReason = "";

									SP plSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
											.put("PL_LIST_OID", plListOid));

									String sdrMbrOid = plSp.getAsString("SENDER_MEMBER");
									String sdrAccOid = plSp.getAsString("SENDER_ACCOUNT");
									String sdrSubAccOid = plSp.getAsString("SENDER_SUBACCOUNT");
									String rcvMbrOid = plSp.getAsString("RCV_MEMBER");
									String rcvAccOid = plSp.getAsString("RCV_ACCOUNT");
									String rcvSubAccOid = plSp.getAsString("RCV_SUBACCOUNT");

									SP mbrSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
											.put("OID", sdrMbrOid));
									plSdrMbr = mbrSp.getAsString("MBR_ID");

									SP accSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
											.put("OID", sdrAccOid));
									plSdrAcc = accSp.getAsString("ACC_NO");

									SP subAccSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
											.put("subAccOid", sdrSubAccOid));
									plSdrSubAcc = subAccSp.getAsString("subAccCode");

									SP rcvMbrSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
											.put("OID", rcvMbrOid));
									plRcvMbr = rcvMbrSp.getAsString("MBR_ID");

									SP rcvAccSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT)
											.put("OID", rcvAccOid));
									plRcvAcc = rcvAccSp.getAsString("ACC_NO");

									SP rcvSubAccSp = ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
											.put("subAccOid", rcvSubAccOid));
									plRcvSubAcc = rcvSubAccSp.getAsString("subAccCode");

									plContractNo = plSp.getAsString("CONTRACT_NO");
									plReason = plSp.getAsString("REASON");

									notifSp.put("PL_SENDER_MEMBER", plSdrMbr);
									notifSp.put("PL_SENDER_ACCOUNT", plSdrAcc);
									notifSp.put("PL_SENDER_SUBACCOUNT", plSdrSubAcc);
									notifSp.put("PL_RECEIVER_MEMBER", plRcvMbr);
									notifSp.put("PL_RECEIVER_ACCOUNT", plRcvAcc);
									notifSp.put("PL_RECEIVER_SUBACCOUNT", plRcvSubAcc);
									notifSp.put("PL_CONTRACT_NO", plContractNo);
									notifSp.put("PL_REASON", plReason);
								}

								tempSp = ServiceExecuter.execute(new SP()
										.setServiceName(MksServiceEnum.MKK_RT_FIND_RELATED_PL_LIST)
										.put("PL_LIST_OID", distressList.getPlListOid()));
								String fromMemberOid = null;
								String fromAccOid = null;

								if (!tempSp.isEmpty()) {
									fromMemberOid = tempSp.getAsString("TABLE", 0, "SENDER_MEMBER");
									fromAccOid = tempSp.getAsString("TABLE", 0, "SENDER_ACCOUNT");
								}

								List distInfoList = DistressUtil.findRefRelatedDistInfos(distressList.getReferenceNo());
								List infoList = new ArrayList();
								for (int k = 0; k < distInfoList.size(); k++) {
									DistressInfoRelation dir = (DistressInfoRelation) distInfoList.get(k);
									if (!dir.getDistInfo().getObjid().equals(distInfoOid))
										infoList.add(dir);
								}
								boolean isSatisAmacli = false;
								boolean isKiymetGonderimi = false;
								if (secTransStr.equals("Y"))
									isKiymetGonderimi = true;
								if (secTransStr.equals("Y") && distRmvReason.equals("P"))
									isSatisAmacli = true;
								updateRelatedDistBalance(infoList, disTrans, distressList, sender, isSatisAmacli, isKiymetGonderimi);

								if (secTransStr.equals("Y")) {
									// -------------------------
									// Kıymet gönderimi seçili
									// -------------------------
									if (distRmvReason.equals("P") || (!distRmvReason.equals("P") && infoList.isEmpty())) {
										// ---------------------------------------------------------------------------------------------
										// Satış amaçlı kaldırma seçilmişse veya
										// satış amaçlı kaldırma seçilmeyip
										// iştirak bulunmuyorsa
										// ---------------------------------------------------------------------------------------------
										if (sendToAccountOid != null && sendToMemberOid != null && sendToSubAccountOid != null) {
											// ----------------------------------------------------------------------------------
											// Kıymet gönderimi seçili ve kıymet gönderilecek üye - hesap - alt hesap girilmiş
											// ----------------------------------------------------------------------------------
											// Talimat yaratılır
											
											if (distressList.getFromSubAccIdOid().equals(upblSubOid) || distressList.getFromSubAccIdOid().equals(spblSubOid)) {
												tempSp = DistressUtil.getSubAccount(new SP().put("subAccCode", KSPConstants.SERBEST));
												sendToSubAccountOid = tempSp.getAsString("subAccOid"); // serbest alt hesaba gönderilecek
											}
											
											instructionSp = DistressUtil.createInstructionWithoutAddElusBalanceLog(instId, i + 1, instCodeOid, fromMemberOid, fromAccOid,
													fromSubOid, sendToMemberOid, sendToAccountOid, sendToSubAccountOid,
													disTrans.getIsinMicOid(), disTrans.getSecAddDefOid(), disTrans.getAmount(), disTrans.getAmount(), msgIdOid, msgSeq);

											if (distressList.getFromMbrIdOid().equals(sendToMemberOid) &&
													distressList.getFromCsdAccIdOid().equals(sendToAccountOid) &&
													distressList.getFromSubAccIdOid().equals(sendToSubAccountOid)) {

												// KO PlEntry Yaratılır
												ServiceExecuter.execute(new SP()
														.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY)
														.put(PARAM_KEY_PL_LIST_OID   , distressList.getPlListOid())
														.put(PARAM_KEY_REASON        , DistressConstants.REASON_HACIZ)
														.put(PARAM_KEY_MSG_ID_OID    , msgIdOid)
														.put(PARAM_KEY_SENDER        , sender)
														.put(PARAM_KEY_ISIN_MIC_OID  , disTrans.getIsinMicOid())
														.put(PARAM_KEY_ADD_DEF_OID   , disTrans.getSecAddDefOid())
												        .put(PARAM_KEY_AMOUNT        , disTrans.getAmount())
												        .put(PARAM_KEY_HCKAL_INST_OID, instructionSp.getAsString(PARAM_KEY_MKK_INST_OID)));
											}

											updateElusEntryRecordByDistTransaction(disRemInf.getDistInfoOid(), disTrans.getIsinMicOid(), distressList, instructionSp.getAsString(PARAM_KEY_MKK_INST_OID));
											
											// Manually adding Elus Isin Balance record after setting instOid
											instructionSp.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
											ServiceExecuter.execute(instructionSp);
										}
										else {
											// -------------------------------------------------------------------------------------
											// Kıymet gönderimi seçili fakat kıymet gönderilecek üye - hesap - alt hesap girilmemiş
											// -------------------------------------------------------------------------------------
											String toSubOid = null;
											DistressList srcdl = DistressUtil.findSourceDistressList(distressList.getObjid());

											// -------------------------------------------------------------------------------
											// Haciz TEKA, SBLK, TAV, YBLK, OPTD,UPBL, SPBL veya ITBK althesabına konduysa SERB'e gider
											// Diğer althesaplardan konulan hacizler geldiği yere gider.
											// -------------------------------------------------------------------------------
											if (srcdl.getFromSubAccIdOid().equals(tekaSubOid)
													|| srcdl.getFromSubAccIdOid().equals(sblkSubOid)
													|| srcdl.getFromSubAccIdOid().equals(optdSubOid)
													|| srcdl.getFromSubAccIdOid().equals(tavbSubOid)
													|| srcdl.getFromSubAccIdOid().equals(fblkSubOid)
													|| srcdl.getFromSubAccIdOid().equals(itbkSubOid)
													|| srcdl.getFromSubAccIdOid().equals(upblSubOid)
													|| srcdl.getFromSubAccIdOid().equals(spblSubOid)) {
												tempSp = DistressUtil.getSubAccount(new SP().put("subAccCode", KSPConstants.SERBEST));
												toSubOid = tempSp.getAsString("subAccOid"); // serbest alt hesaba gönderilecek
											}
											else
												toSubOid = srcdl.getFromSubAccIdOid(); // geldiği alt hesaba gönderilecek

											// talimat yaratılır
											instructionSp = DistressUtil.createInstructionWithoutAddElusBalanceLog(instId, i + 1, instCodeOid, fromMemberOid, fromAccOid,
													fromSubOid, srcdl.getFromMbrIdOid(), srcdl.getFromCsdAccIdOid(), toSubOid,
													disTrans.getIsinMicOid(), disTrans.getSecAddDefOid(), disTrans.getAmount(), disTrans.getAmount(), msgIdOid, msgSeq);
											
											// KO PlEntry Yaratılır
											ServiceExecuter.execute(new SP()
													.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY)
													.put(PARAM_KEY_PL_LIST_OID   , distressList.getPlListOid())
													.put(PARAM_KEY_REASON        , DistressConstants.REASON_HACIZ)
													.put(PARAM_KEY_MSG_ID_OID    , msgIdOid)
													.put(PARAM_KEY_SENDER        , sender)
													.put(PARAM_KEY_ISIN_MIC_OID  , disTrans.getIsinMicOid())
													.put(PARAM_KEY_ADD_DEF_OID   , disTrans.getSecAddDefOid())
											        .put(PARAM_KEY_AMOUNT        , disTrans.getAmount())
											        .put(PARAM_KEY_HCKAL_INST_OID, instructionSp.getAsString(PARAM_KEY_MKK_INST_OID)));
											
											updateElusEntryRecordByDistTransaction(disRemInf.getDistInfoOid(), disTrans.getIsinMicOid(), distressList, instructionSp.getAsString(PARAM_KEY_MKK_INST_OID));
											
											// Manually adding Elus Isin Balance record after setting instOid
											instructionSp.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
											ServiceExecuter.execute(instructionSp);
										}
									}
									else
										MkkLogger.log(MkkLevel.INFO, "Rehin teminat islemleri icin ERROR_HC044 - PL_LIST_OID: "
												+ distressList.getPlListOid() + " - HC_LIST_OID: " + distressList.getObjid());
								} // Kıymet Hareketi Var
							}
							else {
								// ----------------------------------------------------
								// REHİN-TEMİNAT VE GENEL KURUL HARİCİ İŞLEMLER !!!!
								// ----------------------------------------------------

								List distInfoList = DistressUtil.findRefRelatedDistInfos(distressList.getReferenceNo());
								List infoList = new ArrayList();
								for (int k = 0; k < distInfoList.size(); k++) {
									DistressInfoRelation dir = (DistressInfoRelation) distInfoList.get(k);
									if (!dir.getDistInfo().getObjid().equals(distInfoOid))
										infoList.add(dir);
								}
								boolean isSatisAmacli = false;
								boolean isKiymetGonderimi = false;
								if (secTransStr.equals("Y"))
									isKiymetGonderimi = true;
								if (secTransStr.equals("Y") && distRmvReason.equals("P"))
									isSatisAmacli = true;
								updateRelatedDistBalance(infoList, disTrans, distressList, sender, isSatisAmacli, isKiymetGonderimi);

								if (secTransStr.equals("Y")) {
									// -------------------------
									// Kıymet gönderimi seçili
									// -------------------------
									if (distRmvReason.equals("P") || (!distRmvReason.equals("P") && infoList.size() == 0)) {
										// ---------------------------------------------------------------------------------------------
										// Satış amaçlı kaldırma seçilmişse veya satış amaçlı kaldırma seçilmeyip iştirak bulunmuyorsa
										// ---------------------------------------------------------------------------------------------
										if (sendToAccountOid != null && sendToMemberOid != null && sendToSubAccountOid != null) {
											// ----------------------------------------------------------------------------------
											// Kıymet gönderimi seçili ve kıymet gönderilecek üye - hesap - alt hesap girilmiş
											// ----------------------------------------------------------------------------------
											// talimat yaratılır
											
											if (distressList.getFromSubAccIdOid().equals(upblSubOid) || distressList.getFromSubAccIdOid().equals(spblSubOid)) {
												tempSp = DistressUtil.getSubAccount(new SP().put("subAccCode", KSPConstants.SERBEST));
												sendToSubAccountOid = tempSp.getAsString("subAccOid"); // serbest alt hesaba gönderilecek
											}
											
											instructionSp = DistressUtil.createInstruction(instId, i + 1, instCodeOid, instDate, instTime,
													instStartDate, instStartTime, instEndDate, instEndTime,
													KSPConstants.ANLIK, distressList.getFromMbrIdOid(), distressList.getFromCsdAccIdOid(), fromSubOid,
													sendToMemberOid, sendToAccountOid, sendToSubAccountOid, disTrans.getIsinMicOid(),
													disTrans.getSecAddDefOid(), disTrans.getAmount(), disTrans.getAmount(),
													KSPConstants.INST_NOT_PIECED, "50", "1", msgIdOid, msgSeq);
										}
										else {
											// -------------------------------------------------------------------------------------
											// Kıymet gönderimi seçili fakat kıymet gönderilecek üye - hesap - alt hesap girilmemiş
											// -------------------------------------------------------------------------------------
											String toSubOid = null;
											DistressList srcdl = DistressUtil.findSourceDistressList(distressList.getObjid());

											// -------------------------------------------------------------------------------
											// Haciz TEKA, SBLK, TAV, YBLK, OPTD veya ITBK althesabına konduysa SERB'e gider
											// Diğer althesaplardan konulan hacizler geldiği yere gider.
											// -------------------------------------------------------------------------------
											if (srcdl.getFromSubAccIdOid().equals(tekaSubOid)
													|| srcdl.getFromSubAccIdOid().equals(sblkSubOid)
													|| srcdl.getFromSubAccIdOid().equals(optdSubOid)
													|| srcdl.getFromSubAccIdOid().equals(tavbSubOid)
													|| srcdl.getFromSubAccIdOid().equals(fblkSubOid)
													|| srcdl.getFromSubAccIdOid().equals(itbkSubOid)
													|| srcdl.getFromSubAccIdOid().equals(upblSubOid)
													|| srcdl.getFromSubAccIdOid().equals(spblSubOid)) {

												tempSp = DistressUtil.getSubAccount(new SP().put("subAccCode", KSPConstants.SERBEST));
												toSubOid = tempSp.getAsString("subAccOid"); // serbest alt hesaba gönderilecek
											}
											else
												toSubOid = srcdl.getFromSubAccIdOid(); // geldiği alt hesaba gönderilecek

											instructionSp = DistressUtil.createInstruction(instId, i + 1, instCodeOid, instDate, instTime,
													instStartDate, instStartTime, instEndDate, instEndTime,
													KSPConstants.ANLIK, distressList.getFromMbrIdOid(), distressList.getFromCsdAccIdOid(), fromSubOid,
													distressList.getFromMbrIdOid(), distressList.getFromCsdAccIdOid(),
													toSubOid, disTrans.getIsinMicOid(), disTrans.getSecAddDefOid(), disTrans.getAmount(),
													disTrans.getAmount(), KSPConstants.INST_NOT_PIECED, "50", "1", msgIdOid, msgSeq);
										}
									}
									else
										MkkLogger.log(MkkLevel.INFO, "Diger islemler icin ERROR_HC044 - HC_LIST_OID: " + distressList.getObjid());

								} // end of if Kıymet Hareketi
							} // end of else

						} // end of if

						disTrans.setOpStat("ON");
						disTrans.setTransDate(new MKKDateTime().getDateTime());
						if (secTransStr.equals("Y")) {
							disTrans.setInstOid(instructionSp.existsKey("MKK_INST_OID") ? instructionSp.getAsString("MKK_INST_OID") : "");
						}
						if (secTransStr.equals("Y")) // kıymet hareketi var ise
							disTrans.setExecAmount(disTrans.getAmount());
						else // kıymet hareketi yoksa
							disTrans.setExecAmount(DistressConstants.ZERO);
						session.update(disTrans);
						session.flush();

						DistressUtil.call_NOTIFICATION(notifSp, Integer.toString(i + 1), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, false);
						
						// Make notif if HC44 record exists
						OfficialActuonPrintList officialActuonPrint = DistressUtil.getOfficialActuonPrint(distInfoOid);
						if (officialActuonPrint != null) {
							SP hc44NotifSP = new SP(notifSp);
							hc44NotifSP.put(PARAM_KEY_TYPE       , KSPConstants.HACIZ_ISLEMLERI);
							hc44NotifSP.put(PARAM_KEY_PURPOSE    , DistressConstants.HC44_CANCEL_NOTIF_PURPOSE);
							hc44NotifSP.put(PARAM_KEY_PRINT_DATE , new MKKDateTime(officialActuonPrint.getPrintDate()).toFormatedString(MKKDateTimeFormat.Date_Slash));
							hc44NotifSP.put(PARAM_KEY_OP_DATE    , MKKDateTimeUtil.formatAsDateSlash());

							DistressUtil.call_NOTIFICATION(hc44NotifSP, Integer.toString(i + 1), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, false);
						}

					} // end of for Transactions

					/**
					 * İştiraklerin tamamı mı kısmi mi olduğu bulunur.
					 */
					if (secTransStr.equals("Y") && distRmvReason.equals("P")) {
						String distRemoveFlagForJoint = DistressConstants.HACIZ_KALDIRMA_DURUM_TAMAMI;
						SP spBalance = null;
						for (int j = 0; j < relatedDistInfoList.size(); j++) { // İştirak
							DistressInformation tempDistInfo = session.get(DistressInformation.class,
									relatedDistInfoList.get(j).toString());
							if (StringUtils.isNotBlank(tempDistInfo.getDistRemovalFlag())
									&& tempDistInfo.getDistRemovalFlag().equals(DistressConstants.HACIZ_KALDIRMA_DURUM_TAMAMI))
								continue;
							spBalance = DistressUtil.findDistBalanceByDistInfo(relatedDistInfoList.get(j).toString());
							if (!spBalance.isEmpty() && spBalance.getSize("MKK_HC_TABLO") > 0) {
								distRemoveFlagForJoint = DistressConstants.HACIZ_KALDIRMA_DURUM_KISMI;
							}
							DistressInformation distInfo = session.get(DistressInformation.class,
									relatedDistInfoList.get(j).toString());
							distInfo.setDistRemovalFlag(distRemoveFlagForJoint);
							session.update(distInfo);
							session.flush();
						} // her bir iştirak
					}
				} // end of if trans
			} // end of if
			else
				throw new KSPException(ErrorConstants.TM126_errorCode, "Haciz Kaldırma Referans Numarası Sistemde Tanımlı Olmalıdır");
		}
		catch (KSPException e) {
			if (transactionBound.equals("N")) // Tek transaction değil ise bildirim sistemine hata mesajı atılır
			{
				notifSp.clear();
				notifSp.putAll(inSp);
				DistressUtil.call_NOTIFICATION(notifSp, "1", e.getCode(), e.getMessage(), true);
			}
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}

	private static void updateRelatedDistBalance(List infoList, DistressTransactions disTrans, DistressList distressList,
			String sender, boolean isSatisAmacli, boolean isKiymetGonderimi) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			if (infoList.size() > 0 && !isSatisAmacli) {
				BigDecimal referenceNo = DistressUtil.findRelatedRefNoByDistInfoList(infoList);
				MkkLogger.log(MkkLevel.INFO, "Satis amacli: HAYIR, info list size:" + infoList.size() + "reference no:" + referenceNo);
				if (referenceNo != null) {
					DistressList relatedDistList = DistressUtil.findRelatedDistList(referenceNo, distressList);
					if (relatedDistList == null) {
						relatedDistList = new DistressList();
						relatedDistList.setFromCsdAccIdOid(distressList.getFromCsdAccIdOid());
						relatedDistList.setFromMbrIdOid(distressList.getFromMbrIdOid());
						relatedDistList.setFromSubAccIdOid(distressList.getFromSubAccIdOid());
						if (distressList.getPlListOid() != null)
							relatedDistList.setPlListOid(distressList.getPlListOid());

						relatedDistList.setInvRegNoOid(distressList.getInvRegNoOid());
						relatedDistList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						relatedDistList.setUserCreated(sender);
						relatedDistList.setReferenceNo(referenceNo);
						relatedDistList.setRelatedDlOid(DistressUtil.findSourceDistressList(distressList.getObjid()).getObjid());
						session.save(relatedDistList);
					}
					DistressBalance relatedDisBalance = DistressUtil.findDistBalanceExist(new SP()
							.put("MKK_HC_LIST_OID", relatedDistList.getObjid())
							.put("MKK_HC_ISIN_MIC_OID", disTrans.getIsinMicOid())
							.put("MKK_HC_SEC_ADD_DEF_OID", disTrans.getSecAddDefOid()));
					if (relatedDisBalance != null) {
						// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedDisBalance);
							session.refresh(relatedDisBalance);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}

						BigDecimal distAmountBefore = relatedDisBalance.getAmount();
						relatedDisBalance.setAmount(relatedDisBalance.getAmount().add(disTrans.getAmount()));
						BigDecimal distAmountAfter = relatedDisBalance.getAmount();
						session.update(relatedDisBalance);

						MkkLogger.log(MkkLevel.INFO, "DIST_BALANCE: " + relatedDisBalance.getObjid() + " update öncesi amount: " + distAmountBefore
								+ " / update sonrası amount: " + distAmountAfter);
					}
					else {
						relatedDisBalance = new DistressBalance();
						relatedDisBalance.setAmount(disTrans.getAmount());
						relatedDisBalance.setDistListOid(relatedDistList.getObjid());
						relatedDisBalance.setIsinsMicOid(disTrans.getIsinMicOid());
						relatedDisBalance.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						relatedDisBalance.setSecAddDefOid(disTrans.getSecAddDefOid());
						relatedDisBalance.setUserCreated(sender);

						session.save(relatedDisBalance);

						MkkLogger.log(MkkLevel.INFO, "DIST_BALANCE: " + relatedDisBalance.getObjid()
								+ " update öncesi amount: 0 / update sonrası amount: " + relatedDisBalance.getAmount());
					}
					session.flush();
				}
				else {
					BigDecimal newRef = new BigDecimal(DistressUtil.getRefNo("SEQ_DIST_INFO_RELS"));
					int refCount = infoList.size();
					for (int m = 0; m < infoList.size(); m++) {
						DistressInfoRelation dir = (DistressInfoRelation) infoList.get(m);
						DistressInfoRelation newDir = (DistressInfoRelation) dir.clone();
						newDir.setRelatedRefNo(new BigDecimal(refCount));
						newDir.setReferenceNo(newRef);
						session.save(newDir);
					}

					DistressList rlDistList = DistressUtil.findSourceDistressList(distressList.getObjid());
					DistressList relatedDistList = new DistressList();

					relatedDistList.setFromMbrIdOid(distressList.getFromMbrIdOid());
					if (distressList.getPlListOid() != null)
						relatedDistList.setPlListOid(distressList.getPlListOid());
					relatedDistList.setInvRegNoOid(distressList.getInvRegNoOid());
					relatedDistList.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					relatedDistList.setUserCreated(sender);
					relatedDistList.setReferenceNo(newRef);
					if (infoList.size() == 1) {
						relatedDistList.setRelatedDlOid("");
						relatedDistList.setFromSubAccIdOid(rlDistList.getFromSubAccIdOid());
						relatedDistList.setFromCsdAccIdOid(rlDistList.getFromCsdAccIdOid());
					}
					else {
						relatedDistList.setRelatedDlOid(rlDistList.getObjid());
						relatedDistList.setFromSubAccIdOid(distressList.getFromSubAccIdOid());
						relatedDistList.setFromCsdAccIdOid(distressList.getFromCsdAccIdOid());
					}
					session.save(relatedDistList);

					DistressBalance relatedDisBalance = new DistressBalance();
					relatedDisBalance.setAmount(disTrans.getAmount());
					relatedDisBalance.setDistListOid(relatedDistList.getObjid());
					relatedDisBalance.setIsinsMicOid(disTrans.getIsinMicOid());
					relatedDisBalance.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					relatedDisBalance.setSecAddDefOid(disTrans.getSecAddDefOid());
					relatedDisBalance.setUserCreated(sender);

					session.save(relatedDisBalance);

					MkkLogger.log(MkkLevel.INFO, "DIST_BALANCE: " + relatedDisBalance.getObjid()
							+ " update öncesi amount: 0 / update sonrası amount: " + relatedDisBalance.getAmount());
					session.flush();

				}
			}
			if (isKiymetGonderimi || infoList.size() > 0) {
				MkkLogger.log(MkkLevel.INFO, "Satis amacli:" + (isSatisAmacli ? "EVET" : "HAYIR") + " info list size:" + infoList.size()
						+ " kiymet gonderimi:" + (isKiymetGonderimi ? "EVET" : "HAYIR"));
				SP tempSp = new SP();
				tempSp.put("MKK_HC_LIST_OID", distressList.getObjid());
				tempSp.put("MKK_HC_ISIN_MIC_OID", disTrans.getIsinMicOid());
				tempSp.put("MKK_HC_SEC_ADD_DEF_OID", disTrans.getSecAddDefOid());

				DistressBalance disBalance = DistressUtil.findDistBalanceExist(tempSp);

				// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disBalance);
					session.refresh(disBalance);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				BigDecimal distAmountBefore = disBalance.getAmount();
				disBalance.setAmount(disBalance.getAmount().subtract(disTrans.getAmount()));
				BigDecimal distAmountAfter = disBalance.getAmount();
				
				MkkLogger.log(MkkLevel.INFO, "DIST_BALANCE: " + disBalance.getObjid() + " update öncesi amount: " + distAmountBefore
						+ " / update sonrası amount: " + distAmountAfter);
				
				session.update(disBalance);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
	}

	/**
	 * MKK_HC12_CANCEL
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC12_CANCEL)
	public SP processOrder_MKK_DISTRESS_REMOVE_CANCEL(SP inSp) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		SP tempSp = new SP();
		try {
			Query<?> query = null;
			String refNo = inSp.get("MKK_HCZ_KLR_REFERANS_NUMARASI").toString();
			String sender = inSp.get("MKK_HC_SENDER").toString();
			String senderMember = inSp.get("MKK_HC_SENDER_MEMBER").toString();
			String loginMember = inSp.getAsString("MKK_LOGIN_MEMBER"); // login olan Uye Kodu
			SP memberSp = new SP();

			memberSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSp.put("MEMBER_ID", senderMember);
			if (senderMember.equals(KSPConstants.MKK_CODE))
				memberSp.put("USER_TYPE", KSPConstants.MKK_KULLANICISI);
			else
				memberSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			memberSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			memberSp.put("MSG_FUNCTION", DistressConstants.HC12_PURPOSE_CANCEL);
			memberSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			memberSp.put("MIC_CODE", "");

			SP memberSpout = ServiceExecuter.execute(memberSp);
			memberSp.putAll(memberSpout);

			session = HibernateUtil.getSession();
			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır;
			if (!senderMember.equals(KSPConstants.MKK_CODE)) {
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
				tempSp.put("USER_CODE", sender);
				tempSp.put("MBR_ID", senderMember);
				tempSp.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
				tempSp.put("MSG_PURPOSE", DistressConstants.HC12_PURPOSE_CANCEL);
				tempSp = ServiceExecuter.execute(tempSp);
				if (tempSp.isEmpty())
					throw new KSPException(ErrorConstants.MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
			} // end of if

			query = session.createQuery("select dis from DistressRemoveInformation dis where dis.refNo=:refNo");
			query.setParameter("refNo", new BigDecimal(refNo));

			List list = query.list();
			DistressRemoveInformation disInf = null;
			if (!list.isEmpty()) {
				disInf = (DistressRemoveInformation) list.get(0);

				// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disInf);
					session.refresh(disInf);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (!disInf.getOpStat().equals("GR"))
					throw new KSPException(ErrorConstants.TM143_errorCode, "Haciz Kaldırma Referans Numarasının Durum Kodu KG Olmalıdır!.");

				if (!loginMember.equals(KSPConstants.MKK_CODE)) {
					// haciz kaldırma işlemini yapan uye kodu oid bulunur
					String memberIdOid = "";
					if (disInf.getUsercodeMbrIdOid() != null)
						memberIdOid = disInf.getUsercodeMbrIdOid();
					else {
						SP userSP = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER)
								.put("USER_CODE", disInf.getUsercode()));
						memberIdOid = userSP.getAsString("MBR_ID_OID");
					}

					// login olan kullanıcı uye kodu oid bulunur
					SP loginMemberSP = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
							.put("MEMBER_ID", loginMember));
					String loginMemberOid = loginMemberSP.getAsString("MBR_OID");

					if (!loginMemberOid.equals(memberIdOid))
						throw new KSPException(ErrorConstants.TM422_errorCode, "Haciz kaldırma işlemini de login olan kullanıcı üyesi yapmalı!.");
				}

				disInf.setOpStat("IP");
				session.update(disInf);
				session.flush();

				query = session.createQuery("select disTrans from DistressTransactions disTrans " +
						"where disTrans.relatedRefOid = :relatedRefOid " +
						"and disTrans.opStat = :opStat " +
						"and disTrans.opType = :opType ");
				query.setParameter("relatedRefOid", disInf.getObjid());
				query.setParameter("opStat", "GR");
				query.setParameter("opType", "C");

				list = query.list();
				DistressTransactions disTrans = null;
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						disTrans = (DistressTransactions) list.get(i);
						// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(disTrans);
							session.refresh(disTrans);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
						}
						disTrans.setOpStat("IP");
						session.update(disTrans);
						session.flush();
					}
				}
			}
			else
				throw new KSPException(ErrorConstants.TM126_errorCode, "Referans Numarası Tanımlı Olmalıdır!.");
			DistressUtil.call_NOTIFICATION(inSp, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, true);
		}
		catch (Exception e) {
			DistressUtil.call_NOTIFICATION(inSp, "1", new KSPException(e).getCode(), e.getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}// end of method

	public static CSBag approveDistressRemoval(CSBag inBag, SP message) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		String error = "";

		SP sp = new SP()
				.setServiceName(MksServiceEnum.MKK_HC12_APPROVE)
				.put("MKK_HC_SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString())
				.put("MKK_HC_SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString())
				.put("MESSAGE_OID", message.getAsString("MESSAGE_OID"))
				.put("MKK_HC_MSG_ID", message.get("MESSAGE_ID").toString())
				.put("SENDER_REFERENCE", "")
				.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString())
				.put("PURPOSE", DistressConstants.HC12_PURPOSE_APPROVE)
				.put("VERSION", KSPConstants.VERSION)
				.put("TYPE", KSPConstants.HACIZ_ISLEMLERI)
				.put("MKK_IS_TRANSACTION_BOUND", "N")
				.put("MKK_LOGIN_MEMBER", inBag.get("MKK_LOGIN_MEMBER").toString());

		String bildirimTarihi;
		String yil;
		String ay;
		String gun;

		boolean kayitVar = false;
		for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
			if (inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_SECIM").toString().equals("1")) {
				sp.put("ORDER_INDEX", i + 1);
				sp.put("MKK_HCZ_KLR_REFERANS_NUMARASI", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_REFERANS_NUMARASI").toString());
				kayitVar = true;

				// Tarih DDMMYYYYhhmm formatında geliyor. Burada YYYMMDD formatına dönüştürülüyor.
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_BILDIRIM_TARIHI") != null) {
					bildirimTarihi = inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_BILDIRIM_TARIHI").toString();
					yil = bildirimTarihi.substring(4, 8);
					ay = bildirimTarihi.substring(2, 4);
					gun = bildirimTarihi.substring(0, 2);
					bildirimTarihi = yil + ay + gun;
				}
				else
					bildirimTarihi = "";

				sp.put("MKK_HC_BILDIRIM_TARIHI", bildirimTarihi);
				sp.put("MKK_HC_ACIKLAMA", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_ACIKLAMA").toString());
				sp.put("MKK_HC_INV_REG_NO", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_SICIL_NUMARASI").toString());
				sp.put("MKK_HC_DOSYA_NUMARASI", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_DOSYA_NUMARASI").toString());
				sp.put("MKK_HC_ICRA_DAIRESI", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_ICRA_DAIRESI").toString());
				sp.put("MKK_HC_KARAR", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_KALDIRMA_NEDENI").toString());

				SP invSp = DistressUtil.getInvestorByRegNo(sp.getAsString("MKK_HC_INV_REG_NO"), "ALL");
				sp.put("MKK_HC_INV_FIRST_NAME", invSp.getAsString("FIRST_NAME"));
				sp.put("MKK_HC_INV_LAST_NAME", invSp.getAsString("LAST_NAME"));
				sp.put("MKK_HC_INV_TITLE", invSp.getAsString("TITLE"));
				sp.put("DIST_INFO_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_DIST_INFO_OID").toString());

				CSBag detailBag = getDetailedRemoveInformationInternal(inBag.get("MKK_HC_TABLO", i, "MKK_HC_REM_DIST_OID").toString(), true);

				for (int j = 0; j < detailBag.getSize("MKK_HC_TABLO"); j++) {
					sp.put("HCZ_TABLE", j, "MKK_HC_DIST_REF_NO", inBag.get("MKK_HC_TABLO", i, "MKK_HCZ_KLR_REFERANS_NUMARASI").toString());
					sp.put("HCZ_TABLE", j, "MKK_HC_YATIRIMCI_ALT_HESAP", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_KLR_ALT_HESAP").toString());
					sp.put("HCZ_TABLE", j, "MKK_HC_ARACI_KURUM", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_KLR_ARACI_KURUM").toString());
					sp.put("HCZ_TABLE", j, "MKK_HC_YATIRIMCI_HESAP", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_KLR_HESAP_NUMARASI").toString());
					sp.put("HCZ_TABLE", j, "MKK_HC_MIC", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_KLR_MIC").toString());
					sp.put("HCZ_TABLE", j, "MKK_HC_ISIN", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_KLR_ISIN").toString());
					sp.put("HCZ_TABLE", j, "MKK_HC_EK_TANIM", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_KLR_EK_TANIM").toString());
					sp.put("HCZ_TABLE", j, "MKK_HC_HACZE_ADET", detailBag.get("MKK_HC_TABLO", j, "MKK_HCZ_KLR_KALDIRILACAK_ADET").toString());
				} // end of for

				try {
					sp.put("IS_AUTOMATIC_APPROVAL", "N");
					ServiceExecuter.executeInNewTx(sp);
				}
				catch (KSPException e) {
					error = "\n" + error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
					continue;
				}
			}
		}

		if (!kayitVar)
			ExceptionHandler.throwCSException("Onay işlemi için tablodan kayıt seçilmelidir!");

		if (error.equals("")) {
			String userType = message.get("SENDER_TYPE").toString();
			if (!userType.equals(KSPConstants.MKK_KULLANICISI)) {
				outBag.put("CORE_MESSAGE", "Mesajınız " + sp.getAsString("MKK_HC_MSG_ID") + " Referans Numarası ile Kaydedilmiştir.");
				outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
			}
		}
		else {
			outBag.put("CORE_MESSAGE", "Mesajınız " + sp.getAsString("MKK_HC_MSG_ID") + " Referans Numarası ile Kaydedilmiştir" + "\n"
					+ "Alınan Hatalar: " + "\n" + error);
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		return outBag;
	}

	public static CSBag getDetailedRemoveInformation(String refNoOid) throws CSException {
		return getDetailedRemoveInformationInternal(refNoOid, false);
	}

	public static CSBag getDetailedRemoveInformationInternal(String refNoOid, boolean isInternal) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tempSp = new SP();

		try {
			session = HibernateUtil.getSession();

			if (refNoOid.equals(""))
				ExceptionHandler.throwCSException("Lütfen Referans Numarası Seçerek Tekrar Deneyiniz!.");

			Query<?> query = session.createQuery("select " +
					"disTrans.distListOid," +
					"disTrans.amount," +
					"disTrans.isinMicOid," +
					"disTrans.secAddDefOid, " +
					"disTrans.trlAmount, " +
					"disTrans.isSecTrans " +
					"from DistressTransactions disTrans " +
					"where disTrans.opType = :opType " +
					"and disTrans.relatedRefOid = :relatedRefOid " +
					"and disTrans.opStat = :opStat");

			query.setParameter("relatedRefOid", refNoOid);
			query.setParameter("opType", "C");
			query.setParameter("opStat", "GR");
			List list = query.list();
			int row = 0;
			if (!list.isEmpty()) {
				Object[] obj = null;
				for (int i = 0; i < list.size(); i++) {
					obj = (Object[]) list.get(i);

					String distListOid = obj[0].toString();
					String amount = obj[1].toString();
					String isinMicOid = obj[2].toString();
					String secAddDefOid = obj[3].toString();
					String isSecTrans = obj[5].toString();
					String trlAmount = "0";
					/*
					 * Eskiden haciz kaldırmada TRL_AMOUNT kolonuna değer atanmıyordu. 
					 * Eski kayıtlarda sorun çıkmaması nedeniyle bu kontrol yapılıyor.
					 */

					if (obj[4] != null)
						trlAmount = obj[4].toString();

					query = session.createQuery("select " +
							"disList.fromCsdAccIdOid," +
							"disList.fromSubAccIdOid," +
							"disList.plListOid " +
							"from DistressList disList " +
							"where disList.objid = :objid");
					query.setParameter("objid", distListOid);
					List listNext = query.list();

					if (!listNext.isEmpty()) {
						Object[] objNext = (Object[]) listNext.get(0);
						String fromCsdAccOid = objNext[0].toString();
						String fromSubAccCode = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
								.put("subAccOid", objNext[1].toString()))
								.getAsString("subAccCode");

						String plListOid = null;
						if (objNext[2] != null)
							plListOid = objNext[2].toString();

						if (plListOid != null) // REHIN TEMINAT
						{
							tempSp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
							tempSp.put("PL_LIST_OID", plListOid);
							tempSp = ServiceExecuter.execute(tempSp);
							if (!tempSp.isEmpty())
								fromCsdAccOid = tempSp.getAsString("RCV_ACCOUNT");

							outBag.put("MKK_HC_TABLO", row, "MKK_HC_RT", true);
							outBag.put("MKK_HC_TABLO", row, "MKK_HC_RT_LIST_OID", plListOid);
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_ALT_HESAP",
									ServiceExecuter.execute(new SP()
											.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID)
											.put("subAccOid", tempSp.getAsString("RCV_SUBACCOUNT")))
											.getAsString("subAccCode"));
						}
						else // HACIZ
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_ALT_HESAP", fromSubAccCode);

						tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						tempSp.put("OID", fromCsdAccOid);
						tempSp = ServiceExecuter.execute(tempSp);
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_HESAP_NUMARASI", tempSp.get("ACC_NO").toString());
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_ARACI_KURUM", tempSp.get("MEMBER_ID").toString());
					}

					// IsinMic
					if (isinMicOid != null && !isinMicOid.equals("")) {
						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
						tempSp.put("ISIN_MIC_OID", isinMicOid);
						tempSp = ServiceExecuter.execute(tempSp);
						if (!tempSp.isEmpty()) {
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_MIC", tempSp.get("MIC").toString());
							outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_ISIN", tempSp.get("ISIN").toString());
						}

						SP secPriceAndDateSp = DistressUtil.getIsinPriceAndDate(isinMicOid);
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_KIYMET_FIYATI", secPriceAndDateSp.getAsString("SECURITY_PRICE"));
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_KIYMET_TARIHI", secPriceAndDateSp.getAsString("SECPRICE_ORIGINAL_DATE"));
					}

					// Ek Tanım
					if (secAddDefOid != null && !secAddDefOid.equals("")) {
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_EK_TANIM", ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF)
								.put("ADD_DEF_OID", secAddDefOid))
								.getAsString("ADD_DEF_CODE"));
					}

					// Haciz Adeti
					if (amount != null && !amount.equals(""))
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_KLR_KALDIRILACAK_ADET", amount);

					// Toplam Tutar
					if (trlAmount != null && !trlAmount.equals(""))
						outBag.put("MKK_HC_TABLO", row, "MKK_HCZ_TRL_ADET",
								new BigDecimal(trlAmount).setScale(2, BigDecimal.ROUND_HALF_UP).toString());

					// Kıymet Gönderimi
					if (StringUtils.isNotBlank(isSecTrans))
						outBag.put("MKK_HC_TABLO", row, "MKK_HC_KLR_IS_SEC_TRANS", isSecTrans.equals("Y") ? true : false);

					row++;
				} // end of for
			} // end of if
			else {
				if (!isInternal)
					ExceptionHandler.throwCSException("İlgili Haciz Referans Numarasının Hareket Kayıdı Yoktur");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return outBag;
	}

	/**
	 * HC12_CREATE_DISTRESS_REMOVAL
	 * 
	 * E-haciz ve HC12CSV kaldırma uygulaması kapsamında haciz giriş ve haciz
	 * onay işlemlerini otomatik olarak çağırır
	 * 
	 * @param inSp
	 * @return outSp
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HC12_CREATE_DISTRESS_REMOVAL)
	public SP createDistressRemoval(SP inSp) throws KSPException {
		SP outSp = new SP();
		Session session = null;
		SP spDistRmvInfo = new SP();
		try {
			// ----------------------------------------------------------------------------------------------------------------------
			//
			// E-haciz kaldırma servis çağrısı 3 şekilde olabiliyor.
			//
			// 1) Sadece DIST_INFO_OID gönderiliyor;
			// ki bu ilgili dosyaya ait tüm bakiyelerin hacizlerinin
			// kaldırılması anlamına geliyor.
			// Bu durumda DIST_INFO_RELS üzerinden DIST_LIST ve DIST_BALANCE
			// bulunup "amount" alanına göre
			// sıralandıktan sonra teker teker haciz kaldırma işleminin
			// yapılması gerekiyor.
			//
			// 2) DIST_INFO_OID ve DIST_PRICE gönderiliyor;
			// ki bu da ilgili dosyaya ait bakiyelerin kısmi olarak kaldırılması
			// anlamına geliyor.
			// Bu durumda da DIST_INFO_RELS üzerinden DIST_LIST ve DIST_BALANCE
			// bulunup "amount" alanına göre
			// sıralandıktan sonra bulunan ilk amount'tan başlayarak DIST_PRICE
			// tutarına varana kadar haciz kaldırma
			// işleminin yapılması gerekiyor.
			//
			//
			// 3) DIST_INFO_OID ve DIST_BALANCE_OID - DIST_PRICE listesi içeren
			// SP gönderiliyor;
			// ki bu da yukarıdaki işlemin daha spesifik hali oluyor. Yukarıdaki
			// işlemler yapıldıktan sonra DIST_LIST-DIST_BALANCE'a
			// göre filtreleme yapılması gerekiyor.
			//
			// ----------------------------------------------------------------------------------------------------------------------

			String msgIdOid = inSp.getAsString("MSG_ID_OID");
			String distInfoOid = inSp.getAsString("DIST_INFO_OID");
			String referenceNo = inSp.getAsString("REF_NO");
			String distRmvType = inSp.getAsString("DIST_RMV_TYPE");

			// Gönderen kullanıcı
			String sender = inSp.existsKey("MBR_USER_CODE") ? inSp.getAsString("MBR_USER_CODE") : KSPConstants.MKK_E_DISTRESS_USER;
			// Gönderen kullanıcı
			String senderMbr = inSp.existsKey("SENDER_MEMBER") ? inSp.getAsString("SENDER_MEMBER") : KSPConstants.MKK_CODE;
			// Açıklama
			String explanation = inSp.existsKey("EXPLANATION") ? inSp.getAsString("EXPLANATION") : "";
			// Dosya numarası
			String distRmvFileNo = inSp.existsKey("DIST_RMV_FILE_NO") ? inSp.getAsString("DIST_RMV_FILE_NO") : "";
			// Bildiren kurum
			String distRmvExecOff = inSp.existsKey("DIST_RMV_EXEC_OFFICE") ? inSp.getAsString("DIST_RMV_EXEC_OFFICE") : "";
			// Haciz kaldırma nedeni
			String distRmvReasonFlag = inSp.existsKey("DIST_RMV_REASON_FLAG") ? inSp.getAsString("DIST_RMV_REASON_FLAG")
					: DistressConstants.HACIZ_KALDIRMA_NEDEN_DIGER;
			// Kaynak HC12CSV den mi geldiği
			boolean fromCSV = inSp.existsKey("FROM_CSV") ? true : false;

			StringBuilder lobBuff = new StringBuilder();
			lobBuff.append("E-Haciz/HC12CSV kaldırma servisi aşağıdaki parametreler kullanilarak çağrıldı...\n");
			lobBuff.append("MSG_ID_OID: " + msgIdOid + "\n");
			lobBuff.append("DIST_INFO_OID: " + distInfoOid + "\n");
			lobBuff.append("REF_NO: " + referenceNo + "\n");
			lobBuff.append("DIST_RMV_TYPE: " + distRmvType + "\n");
			lobBuff.append("DIST_BALANCE_LIST \n");
			lobBuff.append("----------------------------------------\n");
			for (int i = 0; i < inSp.getSize("DIST_BALANCE_LIST"); i++) {
				lobBuff.append("DIST_AMOUNT (haciz kaldirilacak miktar): " + inSp.get("DIST_BALANCE_LIST", i, "DIST_AMOUNT").toBigDecimal() + "\n");

				if (inSp.existsKey("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID"))
					lobBuff.append("DIST_BALANCE_OID : " + inSp.getAsString("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID") + "\n");

				lobBuff.append("---------------------------\n");
			}

			if (!"".equals(distRmvExecOff)) {
				lobBuff.append("BILDIREN_KURUM: " + distRmvExecOff + "\n");
			}
			if (!"".equals(distRmvFileNo)) {
				lobBuff.append("DOSYA_NO: " + distRmvFileNo + "\n");
			}
			if (!"".equals(explanation)) {
				lobBuff.append("AÇIKLAMA: " + explanation + "\n");
			}
			if (!"".equals(sender)) {
				lobBuff.append("SENDER: " + sender + "\n");
			}
			if (!"".equals(senderMbr)) {
				lobBuff.append("SENDER_MEMBER: " + senderMbr + "\n");
			}

			if (!"".equals(distRmvReasonFlag)) {
				lobBuff.append("HACIZ_KALDIRMA_NEDENI: " + distRmvReasonFlag + "\n");
			}

			MkkLogger.log(MkkLevel.INFO, lobBuff.toString());

			session = HibernateUtil.getSession();
			DistressInformation distInfo = DistressUtil.getDistInfo(distInfoOid);

			if ("".equals(distRmvFileNo))
				distRmvFileNo = distInfo.getFileNo();
			if ("".equals(distRmvExecOff))
				distRmvExecOff = distInfo.getExecutiveOffice();

			// Haciz kaldırılacak bakiyeler çekilir.
			MkkLogger.log(MkkLevel.INFO, "Haciz kaldırılacak bakiyelerin çekilmesi işlemine başlandı...");
			SP spProtfolio = getPortfolioForDistressRemoval(distInfoOid, inSp);
			MkkLogger.log(MkkLevel.INFO, "Haciz kaldırılacak bakiyelerin çekilmesi işlemi tamamlandı...");

			String distRmvFlag = spProtfolio.getAsString("DIST_RMV_FLAG");
			MkkLogger.log(MkkLevel.INFO,
					"Haciz kaldırma durumu: " + (distRmvFlag.equals(DistressConstants.HACIZ_KALDIRMA_DURUM_TAMAMI) ? "TAMAMI" : "KISMİ"));

			SP invSp = DistressUtil.getInvestorByOid(distInfo.getDistressInvOid(), "ALL");

			MkkLogger.log(MkkLevel.INFO, "DIST_RMV_INFOS kaydı oluşturulma işlemine başlandı...");
			spDistRmvInfo.put("MESSAGE_OID", msgIdOid);
			spDistRmvInfo.put("MKK_HC_BILDIRIM_TARIHI", new MKKDateTime(true).toDateString()); // Bildirim tarihi güncel tarih olarak alınır
			spDistRmvInfo.put("MKK_HC_DOSYA_NUMARASI", distRmvFileNo);
			spDistRmvInfo.put("MKK_HC_ICRA_DAIRESI", distRmvExecOff);
			spDistRmvInfo.put("MKK_HC_ACIKLAMA", explanation);
			spDistRmvInfo.put("MKK_HC_NEDEN", distRmvReasonFlag);
			spDistRmvInfo.put("MKK_HC_KARAR", distRmvReasonFlag);
			spDistRmvInfo.put("MKK_HC_INV_REG_NO", invSp.getAsString("REG_NO"));
			spDistRmvInfo.put("MKK_HC_MUNF_INV_REG_NO", "");
			// Kıymet gönderimi seçili olacak, bakiyenin geldiği yere dönmesi
			// için üye kodu, hesap numarası ve althesap gönderilmeyecek.
			// MKK_HC_KIYM_GOND_UYE
			// MKK_HC_KIYM_GOND_HESAP
			// MKK_HC_KIYM_GOND_ALT_HESAP gönderilmeyecek
			spDistRmvInfo.put("SENDER", sender);
			spDistRmvInfo.put("SENDER_MEMBER", senderMbr);
			spDistRmvInfo.put("MKK_SENDER_REFERENCE", "");
			spDistRmvInfo.put("SENDER_REFERENCE", "");
			spDistRmvInfo.put("PURPOSE", DistressConstants.HC12_PURPOSE_CREATE_NEW_ENTRY);
			spDistRmvInfo.put("VERSION", KSPConstants.VERSION);
			spDistRmvInfo.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
			spDistRmvInfo.put("MKK_LOGIN_MEMBER", senderMbr);
			spDistRmvInfo.put("DIST_RMV_FLAG", distRmvFlag); // Kısmi = K,
																// Tamamı = T
			spDistRmvInfo.put("DIST_RMV_TYPE", distRmvType);
			spDistRmvInfo.put("DIST_INFO_OID", distInfoOid);
			if (fromCSV)
				spDistRmvInfo.put("FROM_CSV", true);
			spDistRmvInfo.put("FROM_E_DISTRESS", true);
			SP spRmvOut = HC12.createDistRmvInfo(spDistRmvInfo);

			String refNo = spRmvOut.getAsString("MKK_HCZ_KLR_REFERANS_NUMARASI");
			MkkLogger.log(MkkLevel.INFO, "DIST_RMV_INFOS kaydı oluşturulma işlemi tamamlandı... Oluşturulan haciz kaldırma referans no: " + refNo);

			List distInfoList = null;
			ArrayList infoList = null;

			if (fromCSV && distRmvReasonFlag.equals("P")) {
				for (int i = 0; i < spProtfolio.getSize("RMV_PORT_TABLE"); i++) {
					DistressList distList = session.get(DistressList.class,
							spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_LIST_OID"));
					distInfoList = DistressUtil.findRefRelatedDistInfos(distList.getReferenceNo());
					infoList = new ArrayList();
					for (int k = 0; k < distInfoList.size(); k++) {
						DistressInfoRelation dir = (DistressInfoRelation) distInfoList.get(k);
						if (!dir.getDistInfo().getObjid().equals(distInfoOid))
							infoList.add(dir);
					}
					if (!senderMbr.equals(KSPConstants.MKK_CODE) && distRmvReasonFlag.equals("P") && infoList.size() > 0) {
						// ------------------------------------------------------------------------------------------------------------
						// Üyenin yaptığı satış amaçlı kaldırma işlemleri için
						// MKK iştiraklı haciz olduğu zaman HC060 hatası verilir
						// ------------------------------------------------------------------------------------------------------------
						boolean hasMKKrelatedDistress = false;
						for (int m = 0; m < infoList.size(); m++) {
							DistressInfoRelation dir = (DistressInfoRelation) infoList.get(m);
							SP mbrSP = DistressUtil.call_ACCOUNT_GET_MEMBER("", dir.getDistInfo().getUsercodeMbrIdOid());
							String mbrId = mbrSP.getAsString("MBR_ID");
							if (KSPConstants.MKK_CODE.equals(mbrId) && dir.getDistInfo().getReason().equals(DistressConstants.HESABA_TEDBIR)) {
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

			if (spProtfolio.getSize("RMV_PORT_TABLE") > 0) {
				MkkLogger.log(MkkLevel.INFO, "Haciz kaldırma RefNo: " + refNo + " için kaldırılacak haciz bakiyesi var...");
				MkkLogger.log(MkkLevel.INFO, "Haciz kaldırma RefNo: " + refNo + " için haciz kaldırma giriş işlemine başlandı...");
				SP spEntry = new SP();
				spEntry.putAll(spDistRmvInfo);

				spEntry.put("MKK_HC_RMV_OID", spRmvOut.getAsString("MKK_HC_RMV_OID"));
				spEntry.put("MKK_HC_DIST_REF_NO", spRmvOut.get("MKK_HC_DIST_REF_NO").toString());

				spEntry.put("MKK_HC_INV_FIRST_NAME", invSp.getAsString("FIRST_NAME"));
				spEntry.put("MKK_HC_INV_LAST_NAME", invSp.getAsString("LAST_NAME"));
				spEntry.put("MKK_HC_INV_TITLE", invSp.getAsString("TITLE"));

				spEntry.setServiceName(MksServiceEnum.MKK_HC12_CREATE_DISTRESS_REMOVE_ENTRY);

				String isinMicOid;
				for (int i = 0; i < spProtfolio.getSize("RMV_PORT_TABLE"); i++) {
					spEntry.put("ORDER_INDEX", i + 1);
					spEntry.put("MKK_HC_ARACI_KURUM", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_ARACI_KURUM"));
					spEntry.put("MKK_HC_YATIRIMCI_HESAP", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_YATIRIMCI_HESAP"));
					spEntry.put("MKK_HC_YATIRIMCI_ALT_HESAP", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_YATIRIMCI_ALT_HESAP"));
					spEntry.put("MKK_HC_MIC", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_MIC"));
					spEntry.put("MKK_HC_ISIN", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_ISIN"));
					spEntry.put("MKK_HC_EK_TANIM", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_EK_TANIM"));
					spEntry.put("MKK_HC_HACIZ_KALDIRILACAK_ADET", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET"));
					spEntry.put("MKK_HC_LIST_OID", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_LIST_OID"));
					spEntry.put("MKK_HC_IS_FON", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_IS_FON"));
					spEntry.put("REFERENCE_NO", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_LIST_REF_NO"));

					isinMicOid = DistressUtil.getIsinMicOid(spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_ISIN"), spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_MIC"));
					if (DistressUtil.controlIsinCrossList(isinMicOid)
					        && DistressUtil.hasScale(new BigDecimal(spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET")).setScale(3)))
						spEntry.put("MKK_HC_HACIZ_KALDIRILACAK_ADET", new BigDecimal(spEntry.getAsString("MKK_HC_HACIZ_KALDIRILACAK_ADET")).setScale(0, BigDecimal.ROUND_DOWN).toString());

					// MKS2-6477 : Altın tahvili ve altın kira sertifikalarında haciz modülü için 995 in katları şeklinde haciz konulması
					spEntry.put("MKK_HC_HACIZ_KALDIRILACAK_ADET", DistressUtil.getDistressAmount(isinMicOid, spEntry.get("MKK_HC_HACIZ_KALDIRILACAK_ADET").toBigDecimal()));

					ServiceExecuter.execute(spEntry);
				} // end of for
				MkkLogger.log(MkkLevel.INFO, "Haciz kaldırma RefNo: " + refNo + " için haciz kaldırma giriş işlemi tamamlandı...");
				boolean approveAccess = false;
				try {
					// Yetki kontrol ediliyor. Yetkisi yok ise catch bloğuna
					// düşeceğinden approveAccess=false olarak kalıyor.
					DistressUtil.checkPrivilege(DistressConstants.HC12_PURPOSE_APPROVE, sender, senderMbr);
					approveAccess = true;
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, e);
				}
				MkkLogger.log(MkkLevel.INFO, "Haciz kaldırma RefNo: " + refNo + " için haciz kaldırma onay işlemine başlandı...");

				if (approveAccess) {
					SP spApprove = new SP();
					spApprove.setServiceName(MksServiceEnum.MKK_HC12_APPROVE);

					spApprove.put("MKK_HC_SENDER", sender);
					spApprove.put("MKK_HC_SENDER_MEMBER", senderMbr);
					spApprove.put("MESSAGE_OID", msgIdOid);
					spApprove.put("SENDER_REFERENCE", "");
					spApprove.put("SENDER_MEMBER", senderMbr);
					spApprove.put("PURPOSE", DistressConstants.HC12_PURPOSE_APPROVE);
					spApprove.put("VERSION", KSPConstants.VERSION);
					spApprove.put("TYPE", KSPConstants.HACIZ_ISLEMLERI);
					spApprove.put("MKK_IS_TRANSACTION_BOUND", "Y");
					spApprove.put("MKK_HC_INV_REG_NO", invSp.getAsString("REG_NO"));
					spApprove.put("MKK_LOGIN_MEMBER", KSPConstants.MKK_CODE);

					spApprove.put("MKK_HC_INV_FIRST_NAME", invSp.getAsString("FIRST_NAME"));
					spApprove.put("MKK_HC_INV_LAST_NAME", invSp.getAsString("LAST_NAME"));
					spApprove.put("MKK_HC_INV_TITLE", invSp.getAsString("TITLE"));

					spApprove.put("MKK_HC_BILDIRIM_TARIHI", new MKKDateTime(true).toDateString());
					spApprove.put("MKK_HC_DOSYA_NUMARASI", distRmvFileNo);
					spApprove.put("MKK_HC_ICRA_DAIRESI", distRmvExecOff);
					spApprove.put("MKK_HC_NEDEN", distRmvReasonFlag);
					spApprove.put("MKK_HC_KARAR", distRmvReasonFlag);
					spApprove.put("MKK_HC_ACIKLAMA", explanation);
					spApprove.put("MKK_HC_INV_REG_NO", invSp.getAsString("REG_NO"));
					spApprove.put("MKK_SENDER_REFERENCE", "");
					spApprove.put("DIST_INFO_OID", distInfoOid);
					spApprove.put("MKK_HCZ_KLR_REFERANS_NUMARASI", refNo);

					for (int i = 0; i < spProtfolio.getSize("RMV_PORT_TABLE"); i++) {
						spApprove.put("ORDER_INDEX", i + 1);
						spApprove.put("HCZ_TABLE", i, "MKK_HC_DIST_REF_NO", spRmvOut.get("MKK_HC_DIST_REF_NO").toString());
						spApprove.put("HCZ_TABLE", i, "MKK_HC_ARACI_KURUM", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_ARACI_KURUM"));
						spApprove.put("HCZ_TABLE", i, "MKK_HC_YATIRIMCI_HESAP",
								spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_YATIRIMCI_HESAP"));
						spApprove.put("HCZ_TABLE", i, "MKK_HC_YATIRIMCI_ALT_HESAP",
								spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_YATIRIMCI_ALT_HESAP"));
						spApprove.put("HCZ_TABLE", i, "MKK_HC_MIC", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_MIC"));
						spApprove.put("HCZ_TABLE", i, "MKK_HC_ISIN", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_ISIN"));
						spApprove.put("HCZ_TABLE", i, "MKK_HC_EK_TANIM", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_EK_TANIM"));

						isinMicOid = DistressUtil.getIsinMicOid(spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_ISIN"), spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_MIC"));
						if (DistressUtil.controlIsinCrossList(isinMicOid)
						        && DistressUtil.hasScale(new BigDecimal(spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET")).setScale(3)))
							spApprove.put("HCZ_TABLE", i, "MKK_HC_HACZE_ADET",
							        new BigDecimal(spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET")).setScale(0, BigDecimal.ROUND_DOWN).toString());
						else
							spApprove.put("HCZ_TABLE", i, "MKK_HC_HACZE_ADET", spProtfolio.getAsString("RMV_PORT_TABLE", i, "MKK_HC_HACIZ_KALDIRILACAK_ADET"));

						// MKS2-6477 : Altın tahvili ve altın kira sertifikalarında haciz modülü için 995 in katları şeklinde haciz konulması
						spApprove.put("HCZ_TABLE", i, "MKK_HC_HACZE_ADET", DistressUtil.getDistressAmount(isinMicOid, spApprove.get("HCZ_TABLE", i, "MKK_HC_HACZE_ADET").toBigDecimal()));

					} // end of for

					spApprove.put("IS_AUTOMATIC_APPROVAL", "Y");
					ServiceExecuter.execute(spApprove);

					MkkLogger.log(MkkLevel.INFO, "Haciz kaldırma RefNo: " + refNo + " için haciz kaldırma onay işlemi tamamlandı...");
					outSp.putAll(spProtfolio);
				}
			}
			else
				MkkLogger.log(MkkLevel.INFO, "DIST_INFO_OID :" + distInfoOid + " için haciz kaldırılacak bakiye bulunamadı ...");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return outSp;
	}
	
	@MksService(serviceName = MksServiceEnum.HC12_UPDATE_DIST_INFO_FOR_EMPTY_BALANCE)
	public static SP updateDistInfoForEmptyBalance(SP spDistRmvInfo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			DistressInformation distressInformation = session.get(DistressInformation.class, spDistRmvInfo.getAsString(PARAM_KEY_DIST_INFO_OID));
				
			// Create DIST_RMV_INFOS record
			SP spRmvOut = HC12.createDistRmvInfo(spDistRmvInfo, KSPConstants.OP_STAT_ONAY);
			MkkLogger.log(MkkLevel.INFO, "updateDistInfoForEmptyBalance >> Oluşturulan haciz kaldırma referans no: " + spRmvOut.getAsString(PARAM_KEY_MKK_HCZ_KLR_REFERANS_NUMARASI));

			// Update DIST_INFOS record
			distressInformation.setDistRemovalFlag(DistressConstants.HACIZ_KALDIRMA_DURUM_TAMAMI);
			session.update(distressInformation);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * Dist_list objidsinden dist_list kaydını döner
	 * 
	 * @param distListOid
	 * @return
	 * @throws KSPException
	 */
	private static SP getPortfolioForDistressRemoval(String distInfoOid, SP balanceSP) throws KSPException {
		SP spPortfolio = null;
		try {
			Session session = HibernateUtil.getSession();
			String distBalanceOid;
			BigDecimal distAmount;
			spPortfolio = new SP();
			SP spPortfolioTemp;
			int index = 0;
			BigDecimal amountRemoved = DistressConstants.ZERO_SCALABLE;

			for (int i = 0; i < balanceSP.getSize("DIST_BALANCE_LIST"); i++) {
				distAmount = balanceSP.get("DIST_BALANCE_LIST", i, "DIST_AMOUNT").toBigDecimal();
				distBalanceOid = balanceSP.existsKey("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID")
						? balanceSP.getAsString("DIST_BALANCE_LIST", i, "DIST_BALANCE_OID") : "";
				spPortfolioTemp = getPortfolioForDistressRemoval(distBalanceOid, distAmount, distInfoOid);
				if (!spPortfolioTemp.isEmpty()) {
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_ARACI_KURUM", spPortfolioTemp.getAsString("MKK_HC_ARACI_KURUM"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_YATIRIMCI_HESAP", spPortfolioTemp.getAsString("MKK_HC_YATIRIMCI_HESAP"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_YATIRIMCI_ALT_HESAP", spPortfolioTemp.getAsString("MKK_HC_YATIRIMCI_ALT_HESAP"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_ISIN", spPortfolioTemp.getAsString("MKK_HC_ISIN"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_MIC", spPortfolioTemp.getAsString("MKK_HC_MIC"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_EK_TANIM", spPortfolioTemp.getAsString("MKK_HC_EK_TANIM"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_HACIZ_KALDIRILACAK_ADET",
							spPortfolioTemp.getAsString("MKK_HC_HACIZ_KALDIRILACAK_ADET"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_LIST_OID", spPortfolioTemp.getAsString("MKK_HC_LIST_OID"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_IS_FON", spPortfolioTemp.getAsString("MKK_HC_IS_FON"));
					spPortfolio.put("RMV_PORT_TABLE", index, "MKK_HC_LIST_REF_NO", spPortfolioTemp.getAsString("MKK_HC_LIST_REF_NO"));
					index++;
				}
				amountRemoved = amountRemoved.add(distAmount);
			}

			// -----------------------------------------------------------------
			// Haciz kaldırma durumunun "kısmi" ya da "tamamı" olmasını
			// hesaplıyor
			// -----------------------------------------------------------------
			Query qNoGk = session.createQuery("select sum(db.amount) from DistressBalance db, DistressList dl " +
					"where db.distListOid = dl.objid " +
					"and dl.referenceNo in (select dir.referenceNo from DistressInfoRelation dir where dir.distInfo.objid = :distInfoOid ) " +
					"and db.amount > 0 ");

			qNoGk.setParameter("distInfoOid", distInfoOid);
			List lNoGk = qNoGk.list();
			BigDecimal dbAmount = DistressConstants.ZERO;
			if (lNoGk.size() == 1)
				dbAmount = null != lNoGk.get(0) ? (BigDecimal) lNoGk.get(0) : DistressConstants.ZERO;

			if (dbAmount.setScale(3, BigDecimal.ROUND_DOWN).compareTo(amountRemoved.setScale(3, BigDecimal.ROUND_DOWN)) > 0)
				spPortfolio.put("DIST_RMV_FLAG", DistressConstants.HACIZ_KALDIRMA_DURUM_KISMI);
			else
				spPortfolio.put("DIST_RMV_FLAG", DistressConstants.HACIZ_KALDIRMA_DURUM_TAMAMI);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spPortfolio;
	}

	/**
	 * Dist_list objidsinden dist_list kaydını döner
	 * 
	 * @param distListOid
	 * @return
	 * @throws KSPException
	 */
	private static SP getPortfolioForDistressRemoval(String distBalanceOid, BigDecimal distAmount, String distInfoOid) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			// İlgili haciz dosyasına karşılık gelen bakiyeler referans numarası üzerinden DIST_INFO_RELS, DIST_LISTS ve DIST_BALANCES üzerinden çekilir ve "amount" bazında büyükten küçüğe sıralanır.
			String sqlStrNoGK = "select db from DistressBalance db " +
					"where db.objid = :distBalanceOid ";

			Query qNoGK = session.createQuery(sqlStrNoGK);

			qNoGK.setParameter("distBalanceOid", distBalanceOid);

			List lNoGK = qNoGK.list();

			DistressBalance distBalance;
			ArrayList listAll = new ArrayList();

			for (int i = 0; i < lNoGK.size(); i++) {
				distBalance = (DistressBalance) lNoGK.get(i);
				DistRmv distRmv = new DistRmv();
				distRmv.setDistList(DistressUtil.getDistList(distBalance.getDistListOid()));
				distRmv.setDistInfoOid(distInfoOid);
				distRmv.setDistBalance(distBalance);
				distRmv.setAmount(distBalance.getAmount());
				listAll.add(distRmv);
			}

			DistressList distList;
			String secClassCode;
			String iiMbrCode = "", mbrAccNo = "", subAccCode = "";
			String logStr = "";

			DistRmv distRmv;

			if (listAll.size() == 1) {

				distRmv = (DistRmv) listAll.get(0);

				distList = distRmv.getDistList();
				distBalance = distRmv.getDistBalance();

				if (null == distList.getPlListOid()) {
					iiMbrCode = DistressUtil.call_ACCOUNT_GET_MEMBER("", distList.getFromMbrIdOid()).getAsString("MBR_ID");
					mbrAccNo = DistressUtil.getAccountSP(distList.getFromCsdAccIdOid()).getAsString("ACC_NO");
					subAccCode = DistressUtil.getSubAccountSP(distList.getFromSubAccIdOid()).getAsString("subAccCode");
				}
				else {
					SP spPL = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
							.put("PL_LIST_OID", distList.getPlListOid()));

					iiMbrCode = DistressUtil.call_ACCOUNT_GET_MEMBER("", spPL.getAsString("RCV_MEMBER")).getAsString("MBR_ID");

					SP spCsdAcc = DistressUtil.getAccountSP(spPL.getAsString("RCV_ACCOUNT"));
					if (!spCsdAcc.isEmpty())
						mbrAccNo = spCsdAcc.get("ACC_NO").toString();

					// Gönderen Alt Hesap
					SP spSubAcc = DistressUtil.getSubAccountSP(spPL.getAsString("RCV_SUBACCOUNT"));
					if (!spSubAcc.isEmpty())
						subAccCode = spSubAcc.get("subAccCode").toString();
				}

				String isinMicOid = "", addDefCodeOid = "";

				if (null != distBalance) {
					isinMicOid = distBalance.getIsinsMicOid();
					addDefCodeOid = distBalance.getSecAddDefOid();
				}

				SP securitySp = DistressUtil.getIsinMicSP(isinMicOid);
				secClassCode = DistressUtil.getSecClassSP(securitySp.getAsString("ISIN")).getAsString("SEC_CLASS_CODE");

				String addDefCode = DistressUtil.getAddDefSP(addDefCodeOid).getAsString("ADD_DEF_CODE");

				spOut.put("MKK_HC_ARACI_KURUM", iiMbrCode);
				spOut.put("MKK_HC_YATIRIMCI_HESAP", mbrAccNo);
				spOut.put("MKK_HC_YATIRIMCI_ALT_HESAP", subAccCode);
				spOut.put("MKK_HC_ISIN", securitySp.getAsString("ISIN"));
				spOut.put("MKK_HC_MIC", securitySp.getAsString("MIC"));
				spOut.put("MKK_HC_EK_TANIM", addDefCode);
				spOut.put("MKK_HC_HACIZ_KALDIRILACAK_ADET", distAmount);
				spOut.put("MKK_HC_LIST_OID", distList.getObjid());
				spOut.put("MKK_HC_LIST_REF_NO", distList.getReferenceNo());

				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) // fon ise
					spOut.put("MKK_HC_IS_FON", "1");
				else
					spOut.put("MKK_HC_IS_FON", "0");

				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) // fon ise
					spOut.put("MKK_HC_IS_VR", "1");
				else
					spOut.put("MKK_HC_IS_VR", "0");

				if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) // fon ise
					spOut.put("MKK_HC_IS_VDK", "1");
				else
					spOut.put("MKK_HC_IS_VDK", "0");

				logStr = "BULUNAN BAKİYE...";
				logStr += "ARACI_KURUM: " + iiMbrCode + "\n";
				logStr += "YATIRIMCI_HESAP: " + mbrAccNo + "\n";
				logStr += "YATIRIMCI_ALT_HESAP: " + subAccCode + "\n";
				logStr += "MIC: " + securitySp.getAsString("MIC") + "\n";
				logStr += "ISIN: " + securitySp.getAsString("ISIN") + "\n";
				logStr += "EK_TANIM: " + addDefCode + "\n";
				logStr += "HACIZ_KALDIRILACAK_ADET: " + distAmount + "\n";
				logStr += "DIST_LIST_OID: " + distList.getObjid();

				MkkLogger.log(MkkLevel.INFO, logStr);
			}
			else
				MkkLogger.log(MkkLevel.INFO,
						!"".equals(distBalanceOid) ? "DIST_BALANCE_OID: " + distBalanceOid + " bakiye bulunamadı!!!" : "" + " bakiye bulunamadı!!!");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	private static void updateElusEntryRecordByDistTransaction(String distInfoRefNo, String isinMicOid, DistressList distList, String newInstOid) throws KSPException {
		try {
			// Update only ELUS Isin (MIC = ELUS)
			String micCode = DistressUtil.getIsinMicSP(isinMicOid).getAsStringNotFound(PARAM_KEY_MIC);
			if (!micCode.equals(KSPConstants.MICS_ELUS))
				return;

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select disTrans.instOid from DistressTransactions disTrans");
			queryBuilder.append(" where disTrans.distListOid     = :distListOid  ");
			queryBuilder.append("   and disTrans.isinMicOid		 = :isinMicOid   ");
			queryBuilder.append("   and disTrans.relatedRefOid   = :relatedRefOid");
			queryBuilder.append("   and disTrans.opStat 		 = :opStat       ");
			queryBuilder.append("   and disTrans.opType 		 = :opType       ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DIST_LIST_OID  , distList.getObjid());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID   , isinMicOid);
			query.setParameter(QUERY_PARAM_RELATED_REF_OID, distInfoRefNo);
			query.setParameter(QUERY_PARAM_OP_STAT        , KSPConstants.OP_STAT_ONAY);
			query.setParameter(QUERY_PARAM_OP_TYPE        , DistressConstants.OP_TYPE_G);

			List<String> hczkoInstOidList = query.list();
			
			if (!hczkoInstOidList.isEmpty()) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
				serviceSP.put(PARAM_KEY_INST_OID    , hczkoInstOidList.get(0));
				serviceSP.put(PARAM_KEY_NEW_INST_OID, newInstOid);
				serviceSP.put(PARAM_KEY_TYPE        , KSPConstants.INST_CODE_TYPE_CANCEL);

				ServiceExecuter.execute(serviceSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static void updateDistInfoForEmptyBalance(String fileNo, String vdKod, String msgIdOid, String distRmvType) throws KSPException {
		try {
			SP invSp;
			SP spDistRmvInfo = new SP();
			spDistRmvInfo.setServiceName(MksServiceEnum.HC12_UPDATE_DIST_INFO_FOR_EMPTY_BALANCE);
			spDistRmvInfo.put(MESSAGE_PARAM_MESSAGE_OID        , msgIdOid);
			spDistRmvInfo.put(MESSAGE_PARAM_SENDER_USER        , MKK_E_DISTRESS_USER);
			spDistRmvInfo.put(MESSAGE_PARAM_SENDER_MEMBER_CODE , MKK_CODE);
			spDistRmvInfo.put(PARAM_KEY_MKK_HC_BILDIRIM_TARIHI , new MKKDateTime(true).toDateString());
			spDistRmvInfo.put(PARAM_KEY_MKK_HC_DOSYA_NUMARASI  , fileNo);
			spDistRmvInfo.put(PARAM_KEY_MKK_HC_ICRA_DAIRESI    , vdKod);
			spDistRmvInfo.put(PARAM_KEY_MKK_LOGIN_MEMBER       , MKK_CODE);
			spDistRmvInfo.put(PARAM_KEY_DIST_RMV_FLAG          , HACIZ_KALDIRMA_DURUM_TAMAMI); // Tamamı = T
			spDistRmvInfo.put(PARAM_KEY_DIST_RMV_TYPE          , distRmvType);
			spDistRmvInfo.put(PARAM_KEY_MKK_HC_NEDEN           , HACIZ_KALDIRMA_NEDEN_DIGER);
			spDistRmvInfo.put(PARAM_KEY_MKK_HC_KARAR           , HACIZ_KALDIRMA_NEDEN_DIGER);
			spDistRmvInfo.put(PARAM_KEY_FROM_E_DISTRESS        , true);
			spDistRmvInfo.put(PARAM_KEY_MKK_HC_ACIKLAMA        , "");
			spDistRmvInfo.put(PARAM_KEY_MKK_HC_MUNF_INV_REG_NO , "");
			
			// Get DIST_INFOS records (May be multiple)
			List<DistressInformation> distInfoList = DistressUtil.getDistInfo(fileNo, vdKod, "", "");
			
			for (DistressInformation distressInformation : distInfoList) {
				invSp = DistressUtil.getInvestorByOid(distressInformation.getDistressInvOid(), KSPConstants.HEPSI);
				
				spDistRmvInfo.put(PARAM_KEY_MKK_HC_INV_REG_NO , invSp.getAsString(PARAM_KEY_REG_NO));
				spDistRmvInfo.put(PARAM_KEY_DIST_INFO_OID     , distressInformation.getObjid());
				
				ServiceExecuter.execute(spDistRmvInfo);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
}