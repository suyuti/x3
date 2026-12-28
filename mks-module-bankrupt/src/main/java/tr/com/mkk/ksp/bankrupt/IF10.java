package tr.com.mkk.ksp.bankrupt;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.internal.BankruptUtil;
import tr.com.mkk.ksp.bankrupt.orm.Bankrupt;
import tr.com.mkk.ksp.bankrupt.orm.BankruptTransactions;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * İflas Giriş, Onay ve İptal işlemleri yapılır.
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.Bankrupt)
public class IF10 implements KSPConstants, BankruptConstants {

	/**
	 * <b>Servis adi: </b>SERVICE_IF_BANKRUPT_PROCESS <br>
	 * <b>Amac: </b>İflas İşleminin türünü (Giriş/Onay/İptal) belirleyip ilgili metodlara gönderir. <br>
	 * <b>Spec: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=10715435 <br>
	 * <b>Input: </b> ISLEM_TIP,NEW_TX(ops),ORDER_INDEX,MESSAGE_OID,SENDER_MEMBER, SENDER_REFERENCE,NEW_TX <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_IF_BANKRUPT_PROCESS)
	public static SP bankruptProcess(SP spin) throws KSPException {
		SP spout = new SP();
		String msgType = spin.getAsString("ISLEM_TIP");

		try {
			if (msgType.equals(IF_NEW_BANKRUPT)) {
				spout = newInvestorBankrupt(spin);
			}
			else if (msgType.equals(IF_CANCEL_BANKRUPT)) {
				cancelInvestorBankrupt(spin);
			}
			else if (msgType.equals(IF_GRANT_BANKRUPT)) {
				grantInvestorBankrupt(spin);
			}
		}
		catch (Exception e) {
			if (spin.existsKey("NEW_TX"))
				BankruptUtil.makeNotification(spin, new KSPException(e).getCode(), spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
						spin.getAsString("SENDER_MEMBER"), msgType, IFLAS_TASFIYE, spin.getAsString("SENDER_REFERENCE"), "",
						spin.existsKey("NEW_TX"));
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * İflas onay işlemini yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	private static void grantInvestorBankrupt(SP spin) throws KSPException {
		Session session = null;

		try {

			session = HibernateUtil.getSession();
			String senderReference = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";

			BigDecimal bankruptRefNo = spin.get("REF_NO").toBigDecimal();
			
			String mbrIdFromSP = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankrupt = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptRefNo, mbrIdFromSP, null);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(bankrupt);
				session.refresh(bankrupt);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (bankrupt == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "Yatırımcı iflas referans numarası tanımlı olmalıdır");
			}


			// durum bilgisi onay olarak değiştiriliyor
			bankrupt.setOpStat(IF_STATUS_ONAY);
			session.update(bankrupt);

			// yatırımcı listesi çekiliyor
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);// "ACCOUNT_GET_INVESTOR_BY_OID");
			invSp.put("OID", bankrupt.getInvOid());
			invSp.put("INV_STAT", "");
			invSp = ServiceExecuter.execute(invSp);

			// sicil ve üye numarasından hesap bulunur
			SP invAccSp = new SP();
			invAccSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);// "ACCOUNT_GET_ACC_BY_INV_REGNO");
			invAccSp.put("CRI_REG_NO", invSp.getAsString("REG_NO"));
			invAccSp.put("MBR_OID", bankrupt.getMbrIdOid());
			invAccSp.put("INV_STAT", KSPConstants.HEPSI);
			invAccSp = ServiceExecuter.execute(invAccSp);

			String purpose = IF_GRANT_BANKRUPT;
			String serbOid = BankruptUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String rhnaOid = BankruptUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
			String rhnvOid = BankruptUtil.getSubAccountFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);
			String haczOid = BankruptUtil.getSubAccountFromCode(KSPConstants.HACZ);
			String opozOid = BankruptUtil.getSubAccountFromCode(KSPConstants.OPPOSE_ALT_HESABI);

			String msgOid = spin.getAsString("MESSAGE_OID");

			String invFirstName = invSp.getAsString("FIRST_NAME");
			String invLastName = invSp.getAsString("LAST_NAME");
			String invTitle = invSp.getAsString("TITLE");

			SP mbrNotifSp = new SP();
			mbrNotifSp.put("SUBJECT_PARAM", SUBJECT_NOTIF_BANKRUPT + "-" + invFirstName + " " + invLastName + " " + invTitle);
			mbrNotifSp.put("FIRST_NAME", invFirstName);
			mbrNotifSp.put("LAST_NAME", invLastName);
			mbrNotifSp.put("TITLE", invTitle);
			mbrNotifSp.put("COURT_NAME", bankrupt.getCourtName());
			mbrNotifSp.put("NOTIF_DATE", bankrupt.getNorDate());
			mbrNotifSp.put("SENTENCE_NO", bankrupt.getSentenceNo());
			mbrNotifSp.put("REGISTRY_NO", invSp.getAsString("REG_NO"));
			int size = 0;

			String tempMbrId = "";
			if (invAccSp.getSize("LIST") > 0)
				tempMbrId = invAccSp.getAsString("LIST", 0, "MBR_ID");

			for (int i = 0; i < invAccSp.getSize("LIST"); ++i) {
				String mbrId = invAccSp.getAsString("LIST", i, "MBR_ID");

				SP instSp = new SP();
				instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_ACCOUNT_OID);
				instSp.put("ACC_OID", invAccSp.getAsString("LIST", i, "ACC_OID"));
				instSp = ServiceExecuter.execute(instSp);

				// ve beklemekte olan ilgili talimatlar iptal edilir
				for (int j = 0; j < instSp.getSize("INST_TABLE"); ++j) {
					SP cancelInstSp = new SP();
					cancelInstSp.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
					cancelInstSp.put("MKK_INST_CANCEL_OID", instSp.getAsString("INST_TABLE", j, "INST_OID"));
					cancelInstSp.put("MKK_INST_CANCEL_TYPE", KSPConstants.KALAN_IPTAL);
					cancelInstSp.put("MKK_INST_MSG_ID_OID", msgOid);
					ServiceExecuter.execute(cancelInstSp);

					cancelInstSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
					cancelInstSp.put("PROCESS_MESSAGE_OID", msgOid);
					cancelInstSp.put("MKK_INST_OID", instSp.getAsString("INST_TABLE", j, "INST_OID"));
					cancelInstSp.put("MKK_INST_STAT", KSPConstants.IF_OPSTAT_IFLAS);
					ServiceExecuter.execute(cancelInstSp);

				}

				// haciz bilgileri sorgulaniyor.
				SP distressSp = new SP();
				distressSp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
				distressSp.put("MKK_HC_ACC_OID", invAccSp.getAsString("LIST", i, "ACC_OID"));
				distressSp = ServiceExecuter.execute(distressSp);

				MKKDateTime today = new MKKDateTime(true);
				String orderIndex = spin.getAsString("ORDER_INDEX");

				for (int hcTransCount = 0; hcTransCount < distressSp.getSize("TABLE"); ++hcTransCount) {
					if (distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {
						// Yatirimcinin hacizli kayitlari haciz listesinden
						// cikariliyor
						SP distressCancelSp = new SP();
						distressCancelSp.setServiceName(MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION);
						distressCancelSp.put("MKK_HC_LIST_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_LIST_OID"));
						distressCancelSp.put("MKK_HC_ISIN_MIC_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID"));
						distressCancelSp.put("MKK_HC_ADD_DEF_CODE_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"));
						distressCancelSp.put("MKK_HC_AMOUNT", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_AMOUNT"));
						distressCancelSp.put("MKK_HC_REASON", IFLAS_ACIKLAMA);
						distressCancelSp = ServiceExecuter.execute(distressCancelSp);
						if (distressSp.existsKey("TABLE", hcTransCount, "MKK_HC_PL_LIST_OID")
								&& distressSp.get("TABLE", hcTransCount, "MKK_HC_PL_LIST_OID") != null) {
							SP rtSp = new SP();
							rtSp.put("PL_LIST_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_PL_LIST_OID"));
							rtSp.setServiceName(MksServiceEnum.MKK_RT_FIND_RELATED_PL_LIST);
							rtSp = ServiceExecuter.execute(rtSp);

							// rehin teminat listesine giriş yaratılır
							SP emirSp = new SP();
							emirSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);
							emirSp.put("PL_LIST_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_PL_LIST_OID"));
							emirSp.put("REASON", "IFLAS");
							emirSp.put("MSG_ID_OID", msgOid);
							emirSp.put("SENDER", spin.getAsString("SENDER"));
							emirSp.put("ISIN_MIC_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID"));
							emirSp.put("ADD_DEF_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"));
							emirSp.put("AMOUNT", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_AMOUNT"));
							emirSp = ServiceExecuter.execute(emirSp);

							for (int rtCount = 0; rtCount < rtSp.getSize("TABLE"); ++rtCount)
								if (rtSp.getAsString("TABLE", rtCount, "ISIN_MIC")
										.equals(distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID")) &&
										rtSp.getAsString("TABLE", rtCount, "ADD_DEF_OID")
												.equals(distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"))) {

									String mbrOid = null;
									SP mbrOidSP = BankruptUtil.call_ACCOUNT_GET_MEMBER("", invAccSp.getAsString("LIST", i, "ACC_OID"), "");
									if (mbrOidSP.existsKey("MBR_OID"))
										mbrOid = mbrOidSP.getAsString("MBR_OID");

									BankruptUtil.createInstruction(today.toString(),
									        mbrOid,
											rtSp.getAsString("TABLE", rtCount, "RCV_MEMBER"),
											invAccSp.getAsString("LIST", i, "ACC_OID"),
											rtSp.getAsString("TABLE", rtCount, "RCV_ACCOUNT"),
											BankruptUtil.getSubAccountFromCode(KSPConstants.HACZ), // invAccSp.getAsString("TABLE",
																									// i,
																									// "SUBACCOUNT_OID"),
											rtSp.getAsString("TABLE", rtCount, "RCV_SUBACCOUNT"),
											rtSp.getAsString("TABLE", rtCount, "ISIN_MIC"),
											rtSp.getAsString("TABLE", rtCount, "ADD_DEF_OID"),
											distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal(),
											KSPConstants.IFLAS_NEDENIYLE_REHIN_TEMINATTAN_SERBESTE,
											msgOid,
											orderIndex,
											orderIndex,
											spin.getAsString("SENDER_MEMBER"),
											senderReference,
											"",
											purpose);
								}
						}
						else {
							SP hcSp = new SP();
							hcSp.setServiceName(MksServiceEnum.MKK_HC_FIND_HC_LIST_BY_OID);
							hcSp.put("MKK_HC_LIST_OID", distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_LIST_OID"));
							hcSp.put("SOURCE_NEEDED", true);
							hcSp = ServiceExecuter.execute(hcSp);
							if (distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {

								String mbrOid = null;
								SP mbrOidSP = BankruptUtil.call_ACCOUNT_GET_MEMBER("", invAccSp.getAsString("LIST", i, "ACC_OID"), "");
								if (mbrOidSP.existsKey("MBR_OID"))
									mbrOid = mbrOidSP.getAsString("MBR_OID");

								BankruptUtil.createInstruction(today.toString(),
								        mbrOid,
										hcSp.getAsString("MKK_HC_FROM_MBR_OID"),
										invAccSp.getAsString("LIST", i, "ACC_OID"),
										hcSp.getAsString("MKK_HC_ACC_OID"),
										BankruptUtil.getSubAccountFromCode(KSPConstants.HACZ),
										hcSp.getAsString("MKK_HC_SUB_ACC_OID"),
										distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ISIN_MIC_OID"),
										distressSp.getAsString("TABLE", hcTransCount, "MKK_HC_ADD_DEF_OID"),
										distressSp.get("TABLE", hcTransCount, "MKK_HC_AMOUNT").toBigDecimal(),
										KSPConstants.IFLAS_NEDENIYLE_SERBEST,
										msgOid,
										orderIndex,
										orderIndex,
										spin.getAsString("SENDER_MEMBER"),
										senderReference,
										"",
										purpose);
						}
					}
					}
				}

				SP balanceSp = BankruptUtil.getAccountBalances(invAccSp.getAsString("LIST", i, "ACC_OID"));

				// serbest alt hesabi, opoze alt hesabı ve rehin teminatta
				// bulunan kiymetleri disindaki butun alt hesaplarindaki
				// bakiyeleri serbestte toplanir
				for (int l = 0; l < balanceSp.getSize("BALANCE"); ++l) {
					if (!balanceSp.getAsString("BALANCE", l, "SUBACCOUNT_OID").equals(serbOid) &&
							!balanceSp.getAsString("BALANCE", l, "SUBACCOUNT_OID").equals(rhnaOid) &&
							!balanceSp.getAsString("BALANCE", l, "SUBACCOUNT_OID").equals(rhnvOid) &&
							!balanceSp.getAsString("BALANCE", l, "SUBACCOUNT_OID").equals(haczOid) && // Haciz
																										// alt
																										// hesabındaki
																										// kıymetler
																										// çıkıldı
							!balanceSp.getAsString("BALANCE", l, "SUBACCOUNT_OID").equals(opozOid)) // Oppoze
																									// alt
																									// hesabındaki
																									// kıymetlere
																									// dokunulmayacak
					{
						if (balanceSp.get("BALANCE", l, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {
							BankruptUtil.createInstruction(today.toString(),
									invAccSp.getAsString("LIST", i, "MBR_OID"),
									invAccSp.getAsString("LIST", i, "MBR_OID"),
									invAccSp.getAsString("LIST", i, "ACC_OID"),
									invAccSp.getAsString("LIST", i, "ACC_OID"),
									balanceSp.getAsString("BALANCE", l, "SUBACCOUNT_OID"),
									serbOid,
									balanceSp.getAsString("BALANCE", l, "ISIN_MIC_OID"),
									balanceSp.getAsString("BALANCE", l, "ADD_DEF_CODE_OID"),
									balanceSp.get("BALANCE", l, "BALANCE").toBigDecimal(),
									KSPConstants.IFLAS_NEDENIYLE_SERBEST,
									spin.getAsString("MESSAGE_OID"),
									orderIndex,
									orderIndex,
									spin.getAsString("SENDER_MEMBER"),
									senderReference,
									"",
									purpose);

							BankruptTransactions brTrans = new BankruptTransactions();
							brTrans.setRcvMbrOid(invAccSp.getAsString("LIST", i, "MBR_OID"));
							brTrans.setSdrMbrOid(invAccSp.getAsString("LIST", i, "MBR_OID"));
							brTrans.setRcvAccOid(invAccSp.getAsString("LIST", i, "ACC_OID"));
							brTrans.setSdrAccOid(invAccSp.getAsString("LIST", i, "ACC_OID"));
							brTrans.setSdrSubAccCodeOid(balanceSp.getAsString("BALANCE", l, "SUBACCOUNT_OID"));
							brTrans.setRcvSubAccCodeOid(serbOid);
							brTrans.setIsinMicOid(balanceSp.getAsString("BALANCE", l, "ISIN_MIC_OID"));
							brTrans.setAddDefCodeOid(balanceSp.getAsString("BALANCE", l, "ADD_DEF_CODE_OID"));
							brTrans.setAmount(balanceSp.get("BALANCE", l, "BALANCE").toBigDecimal());
							brTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							brTrans.setBankruptOid(bankrupt.getObjid());
							brTrans.setOpStat(IFLAS_TRANS_GIRIS);
							session.save(brTrans);
						}
					}
				}

				// Hesabin Rehin Teminatta Sahibi oldugu kayitlar bulunuyor.
				// herbir hesap için Rehin Teminat Listesi taranır
				SP accRltList = new SP();
				accRltList.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
				accRltList.put("ACCOUNT_OID", invAccSp.getAsString("LIST", i, "ACC_OID"));
				accRltList = ServiceExecuter.execute(accRltList);

				for (int j = 0; j < accRltList.getSize("TABLE"); ++j) {

					if (accRltList.get("TABLE", j, "AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {
						// iflas açıklamasıyla çıkış yaratılır
						SP emirSp = new SP();
						emirSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);
						emirSp.put("PL_OID", accRltList.getAsString("TABLE", j, "PL_LIST_OID"));
						emirSp.put("REASON", "IFLAS");
						emirSp.put("MSG_ID_OID", msgOid);
						emirSp.put("SENDER", spin.getAsString("SENDER"));
						emirSp.put("ISIN_MIC_OID", accRltList.getAsString("TABLE", j, "ISIN_MIC"));
						emirSp.put("ADD_DEF_OID", accRltList.getAsString("TABLE", j, "ADD_DEF_OID"));

						BigDecimal bakiye = accRltList.get("TABLE", j, "AMOUNT").toBigDecimal();

						emirSp.put("AMOUNT", bakiye);
						ServiceExecuter.execute(emirSp);
						
						MkkLogger.log(MkkLevel.INFO, String.format("PL_Check >> plAccOid= %s, plListOid= %s, plBalanceOid= %s", 
								invAccSp.getAsString("LIST", i, "ACC_OID"), accRltList.getAsString("TABLE", j, "PL_LIST_OID"), accRltList.getAsString("TABLE", j, "PL_BALANCE_OID")));

						BankruptUtil.createInstruction(today.toString(),
								accRltList.getAsString("TABLE", j, "RCV_MEMBER"),
								accRltList.getAsString("TABLE", j, "SENDER_MEMBER"),
								accRltList.getAsString("TABLE", j, "RCV_ACCOUNT"),
								accRltList.getAsString("TABLE", j, "SENDER_ACCOUNT"),
								accRltList.getAsString("TABLE", j, "RCV_SUBACCOUNT"),
								serbOid,
								accRltList.getAsString("TABLE", j, "ISIN_MIC"),
								accRltList.getAsString("TABLE", j, "ADD_DEF_OID"),
								bakiye,
								KSPConstants.IFLAS_NEDENIYLE_REHIN_TEMINATTAN_SERBESTE,
								msgOid,
								orderIndex,
								orderIndex,
								spin.getAsString("SENDER_MEMBER"),
								senderReference,
								accRltList.getAsString("TABLE", j, "PL_LIST_OID"),
								purpose);

						BankruptTransactions brPlTrans = new BankruptTransactions();
						brPlTrans.setSdrMbrOid(accRltList.getAsString("TABLE", j, "RCV_MEMBER"));
						brPlTrans.setRcvMbrOid(accRltList.getAsString("TABLE", j, "SENDER_MEMBER"));
						brPlTrans.setSdrAccOid(accRltList.getAsString("TABLE", j, "RCV_ACCOUNT"));
						brPlTrans.setRcvAccOid(accRltList.getAsString("TABLE", j, "SENDER_ACCOUNT"));
						brPlTrans.setSdrSubAccCodeOid(accRltList.getAsString("TABLE", j, "RCV_SUBACCOUNT"));
						brPlTrans.setRcvSubAccCodeOid(serbOid);
						brPlTrans.setIsinMicOid(accRltList.getAsString("TABLE", j, "ISIN_MIC"));
						brPlTrans.setAddDefCodeOid(accRltList.getAsString("TABLE", j, "ADD_DEF_OID"));
						brPlTrans.setAmount(bakiye);
						brPlTrans.setPlListOid(accRltList.getAsString("TABLE", j, "PL_LIST_OID"));
						brPlTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						brPlTrans.setBankruptOid(bankrupt.getObjid());
						brPlTrans.setOpStat(IFLAS_TRANS_GIRIS);
						session.save(brPlTrans);
					}
				}

				// herbir hesabın hesap yasaklılık durumu iflas olarak
				// güncellenir
				SP upAccSp = new SP();
				upAccSp.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACCOUNT);
				upAccSp.put("ACC_OID", invAccSp.getAsString("LIST", i, "ACC_OID"));
				upAccSp.put("ACC_BANN_STAT", KSPConstants.IFLAS);
				upAccSp.put("OP_TYPE", ACC_LOG_OP_IF10);
				upAccSp.put("MSG_ID_OID", msgOid);
				upAccSp = ServiceExecuter.execute(upAccSp);

				if (!mbrId.equals(tempMbrId)) {
					BankruptUtil.makeNotification(mbrNotifSp, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
							spin.getAsString("SENDER_MEMBER"), NOTIF_BANKRUPT, IFLAS_TASFIYE, senderReference, "", spin.existsKey("NEW_TX"));
					tempMbrId = mbrId;
					size = mbrNotifSp.getSize("ACCOUNT_LIST");
					for (int j = size; j > 0; j--) {
						mbrNotifSp.remove("ACCOUNT_LIST", j - 1, "MBR_ID");
						mbrNotifSp.remove("ACCOUNT_LIST", j - 1, "MBR_ACC_NO");
					}
					size = 0;
				}
				mbrNotifSp.put("MBR_ID", mbrId);
				mbrNotifSp.put("ACCOUNT_LIST", size, "MBR_ID", mbrId);
				mbrNotifSp.put("ACCOUNT_LIST", size, "MBR_ACC_NO", invAccSp.getAsString("LIST", i, "MBR_ACC_NO"));
				size++;

			}

			if (size > 0)
				BankruptUtil.makeNotification(mbrNotifSp, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
						spin.getAsString("SENDER_MEMBER"), NOTIF_BANKRUPT, IFLAS_TASFIYE, senderReference, "", spin.existsKey("NEW_TX"));

			session.flush();

			SP spNotif = new SP();

			spNotif.put("REF_NO", bankruptRefNo);
			spNotif.put("INV_REG_NO_OID", bankrupt.getInvOid());
			BankruptUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
					spin.getAsString("SENDER_MEMBER"), IF_GRANT_BANKRUPT_NOTIF, IFLAS_TASFIYE, senderReference, "",
					spin.existsKey("NEW_TX"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * Girilen bir iflas işlemini iptal eder.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	private static void cancelInvestorBankrupt(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			BigDecimal bankruptRefNo = spin.get("REF_NO").toBigDecimal();
			
			String mbrId = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankrupt = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptRefNo, mbrId, null);

			if (bankrupt == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "Yatırımcı iflas referans numarası tanımlı olmalıdır");
			}

			if (!bankrupt.getOpStat().equals(IF_STATUS_GIRIS)) {
				throw new KSPException(ErrorConstants.F061_errorCode, "Durum kodu GR olmalıdır");
			}

			bankrupt.setOpStat(IF_STATUS_IPTAL);
			session.update(bankrupt);
			session.flush();

			SP spNotif = new SP();

			spNotif.put("REF_NO", bankruptRefNo);
			String senderReference = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";
			BankruptUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
					spin.getAsString("SENDER_MEMBER"), IF_CANCEL_BANKRUPT, IFLAS_TASFIYE, senderReference, "", spin.existsKey("NEW_TX"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * İflas giriş işlemini yapar. SP içerisinde iflas referans numarası döner.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static SP newInvestorBankrupt(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();

			String userType 			= spin.getAsString("SENDER_TYPE");
			String invRegNo 			= spin.getAsString("INV_REG_NO");
			String invName 				= spin.getAsString("INV_NAME");
			String invSurname 			= spin.getAsString("INV_SURNAME");
			String invTitle 			= spin.getAsString("INV_TITLE");
			String notDate 				= spin.getAsString("NOTIFICATION_DATE");
			String courtName 			= spin.getAsString("COURT_NAME");
			String sentenceNo 			= spin.getAsString("BANKRUPT_SENTENCE_NO");
			String bankruptBuro 		= spin.getAsString("BANKRUPT_BEUROU");
			String fileName 			= spin.getAsString("FILE_NAME");
			String bankruptExplanation 	= spin.getAsString("EXPLANATION");
			String senderMember 		= spin.getAsString("SENDER_MEMBER");
			String sender 				= spin.getAsString("SENDER");
			String mbrId 				= spin.getAsString("MEMBER_ID");
			
			MKKDateTime today = new MKKDateTime(true);

			if (today.toString().compareTo(notDate) < 0)
				throw new KSPException(ErrorConstants.TM05_errorCode, "Bildirim tarihi güncel tarihten sonra olamaz");

			// Yatirimci Kontrolu
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			invSp.put("CRI_REG_NO", invRegNo);
			invSp.put("INV_STAT", KSPConstants.HEPSI);
			invSp = ServiceExecuter.execute(invSp);

			if (!invSp.existsKey("INV_OID"))
				throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı tanımlı olmalıdır");
			
			// yatırımcı kimliği kontrol ediliyor
			if (invSp.existsAndNotBlank("FIRST_NAME") || invSp.existsAndNotBlank("LAST_NAME")) {
				if (!invSp.getAsString("FIRST_NAME").equals(invName) || !invSp.getAsString("LAST_NAME").equals(invSurname))
					throw new KSPException(ErrorConstants.Y079_errorCode, "Mesajda iletilen yatırımcı adı ve soyadı doğru olmalıdır");
			}
			else {
				if (!invSp.getAsString("TITLE").equals(invTitle))
					throw new KSPException(ErrorConstants.Y079_errorCode, "Mesajda iletilen yatırımcı ünvanı doğru olmalıdır");
			}

			List<String> mbrIdList = BankruptUtil.getAccDistinctMbrIdByInvOid(invSp.getAsString("INV_OID"), mbrId);

			if (!userType.equals(KSPConstants.MKK_KULLANICISI)) {

				boolean invHasAcc = false;
				for (int i = 0; i < mbrIdList.size(); i++) {
					if (senderMember.equals(mbrIdList.get(i))) {
						invHasAcc = true;
						break;
					}
				}

				if (!invHasAcc)
					throw new KSPException(ErrorConstants.Y140_errorCode, "Bilgileri ileten AK ise yatırımcı sicil numarası yatırım kuruluşuna ait olmalıdır");
			}
			
			Member member = null;
			boolean isMbrIdNotempty = StringUtils.isNotEmpty(mbrId);
			
			if(isMbrIdNotempty) {
				member = BankruptUtil.getMember(mbrId);
				
				if(member==null)
					throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.");				
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append(" select bankrupt                              ");
			queryBuilder.append("   from Bankrupt bankrupt                     ");
			queryBuilder.append("  where bankrupt.invOid=:invOid               ");
			
			if(StringUtils.isNotEmpty(mbrId))
				queryBuilder.append("    and bankrupt.mbrIdOid=:mbrIdOid        ");
			
			queryBuilder.append("    and bankrupt.operationCode=:operationCode ");
			queryBuilder.append("    and bankrupt.opStat in (:opStat,:opStat2) ");
			
			Query<Bankrupt> query = session.createQuery(queryBuilder.toString() );
			
			if(isMbrIdNotempty && member!=null)
				query.setParameter("mbrIdOid", 		member.getObjid()			);
			
			query.setParameter("invOid", 		invSp.getAsString("INV_OID")	);
			query.setParameter("operationCode", IF_OPERATION_CODE_IFLAS			);
			query.setParameter("opStat", 		IF_STATUS_GIRIS					);
			query.setParameter("opStat2", 		IF_STATUS_ONAY					);
			
			List<Bankrupt> bankruptList = query.list();
			
			if (!bankruptList.isEmpty() && !userType.equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.Y200_errorCode, "Yatırımcı için İflas listesinde kayıtlı Giriş durumunda kayıt bulunmamalıdır");
				
			long refNo = Long.parseLong(HibernateUtil.sequenceGenerator("SEQ_BANKRUPT_REF_NO"));
			
			int record = 0;
			if (!userType.equals(KSPConstants.MKK_KULLANICISI)) {
				
				String mbrIdFromMember = "";
				String mbrIdOid = "";
				if(isMbrIdNotempty && member!=null) {
					mbrIdOid = member.getObjid();
					mbrIdFromMember = member.getMbrId();					
				}

				Bankrupt bankrupt = createBankrupt(bankruptBuro, bankruptExplanation, fileName, courtName, invSp.getAsString("INV_OID"), notDate, sentenceNo, sender, mbrIdOid, refNo);

				session.save(bankrupt);
				session.flush();
				
				spin.put("MBR_ID", mbrIdFromMember);
				spin.put("REF_NO", refNo);
				autoApprove(spin);
				
				makeNotif(invRegNo, invName, invSurname, invTitle, notDate, courtName, sentenceNo, bankruptBuro, fileName, bankruptExplanation, refNo, mbrId, spin);
			}else {
				for (int i = 0; i < mbrIdList.size(); i++) {					
					Member memberFromInv = BankruptUtil.getMember(mbrIdList.get(i));
					
					boolean isSameRecord = false;
					if(!bankruptList.isEmpty()) {
						for(Bankrupt bankrupt : bankruptList) {
							if(bankrupt.getMbrIdOid().equals(memberFromInv.getObjid())) {
								isSameRecord = true;	
								break;
							}
						}						
					}
					
					if(!isSameRecord) {
						record++;
						Bankrupt bankrupt = createBankrupt(bankruptBuro, bankruptExplanation, fileName, courtName, invSp.getAsString("INV_OID"), notDate, sentenceNo, sender, memberFromInv.getObjid(), refNo);							
						session.save(bankrupt);
						session.flush();						

						spin.put("MBR_ID", memberFromInv.getMbrId());
						spin.put("REF_NO", refNo);
						autoApprove(spin);
						
						makeNotif(invRegNo, invName, invSurname, invTitle, notDate, courtName, sentenceNo, bankruptBuro, fileName, bankruptExplanation, refNo, memberFromInv.getMbrId(), spin);
					}
					
					if(record == 0)
						throw new KSPException(ErrorConstants.Y200_errorCode, "Yatırımcı için İflas listesinde kayıtlı Giriş durumunda kayıt bulunmamalıdır");
					
				}
			}

			spout.put("IFLAS_REFERANS_NO", new BigDecimal(refNo));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
	/**
	 * 
	 * @param bankruptBuro
	 * @param bankruptExplanation
	 * @param fileName
	 * @param courtName
	 * @param invOid
	 * @param notDate
	 * @param sentenceNo
	 * @param sender
	 * @param mbrIdOid
	 * @param refNo
	 * @return
	 * @throws KSPException
	 */
	private static Bankrupt createBankrupt(String bankruptBuro, 
			String bankruptExplanation, 
			String fileName, 
			String courtName, 
			String invOid, 
			String notDate, 
			String sentenceNo, 
			String sender, 
			String mbrIdOid, 
			long refNo) throws KSPException{
		
		Bankrupt bankrupt = new Bankrupt();
		bankrupt.setBankruptBureau(bankruptBuro);
		bankrupt.setBankruptExp(bankruptExplanation);
		bankrupt.setBankruptFileName(fileName);
		bankrupt.setCourtName(courtName);
		bankrupt.setInvOid(invOid);
		bankrupt.setNorDate(notDate);
		bankrupt.setOperationCode(IF_OPERATION_CODE_IFLAS);
		bankrupt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
		bankrupt.setSentenceNo(sentenceNo);
		bankrupt.setOpStat(IF_STATUS_GIRIS);
		bankrupt.setUserCreated(sender);
		bankrupt.setMbrIdOid(mbrIdOid);
		bankrupt.setBankruptRefNo(new BigDecimal(refNo));
		
		return bankrupt;
	}
	
	/**
	 * 
	 * @param invRegNo
	 * @param invName
	 * @param invSurname
	 * @param invTitle
	 * @param notDate
	 * @param courtName
	 * @param sentenceNo
	 * @param bankruptBuro
	 * @param fileName
	 * @param bankruptExplanation
	 * @param refNo
	 * @param mbrId
	 * @param spin
	 * @throws KSPException
	 */
	private static void makeNotif(String invRegNo, 
			String invName, 
			String invSurname, 
			String invTitle, 
			String notDate, 
			String courtName, 
			String sentenceNo,
			String bankruptBuro, 
			String fileName, 
			String bankruptExplanation, 
			long refNo, 
			String mbrId, 
			SP spin) throws KSPException{
		
		SP spNotif = new SP();

		spNotif.put("INV_REG_NO", invRegNo);
		spNotif.put("INV_NAME", invName);
		spNotif.put("INV_SURNAME", invSurname);
		spNotif.put("INV_TITLE", invTitle);
		spNotif.put("NOTIFICATION_DATE", notDate);
		spNotif.put("COURT_NAME", courtName);
		spNotif.put("SENTENCE_NO", sentenceNo);
		spNotif.put("BANKRUPT_BUREAU", bankruptBuro);
		spNotif.put("FILE_NAME", fileName);
		spNotif.put("EXPLANATION", bankruptExplanation);
		spNotif.put("REF_NO", new BigDecimal(refNo));
		spNotif.put("MBR_ID", mbrId);
		
		String senderReference = spin.getAsStringNotFound("SENDER_REFERENCE");
		
		BankruptUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
				spin.getAsString("SENDER_MEMBER"), IF_NEW_BANKRUPT, IFLAS_TASFIYE, senderReference, "", spin.existsKey("NEW_TX"));
	}

	private static void autoApprove(SP spin) throws KSPException {
		
		SP spPrivilage = new SP();
		spPrivilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spPrivilage.put("USER_CODE", spin.getAsString("SENDER"));

		String mbrIdOid = null;
		SP mbrIdOidSP = BankruptUtil.call_ACCOUNT_GET_MEMBER("", "", spin.getAsString("SENDER_MEMBER"));
		
		if (mbrIdOidSP.existsKey("MBR_OID"))
			mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

		spPrivilage.put("MBR_ID_OID", mbrIdOid);
		spPrivilage.put("MSG_TYPE", IFLAS_TASFIYE);
		spPrivilage.put("MSG_PURPOSE", IF_GRANT_BANKRUPT);
		SP spOut = ServiceExecuter.execute(spPrivilage);

		if (!spOut.existsKey("AUTH_ID_OID"))
			return;

		grantInvestorBankrupt(spin);
	}
}