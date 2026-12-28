package tr.com.mkk.ksp.account;

import java.util.HashSet;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountLogOperation;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.DormantAccount;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Account)
public class TH104_C implements KSPConstants, ErrorConstants {

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme iptali <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT)
	public SP cancelAccPlBlkDormantAccount(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		SP spOpTypeHNotif = new SP();
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		String purposeNotif = "";
		String source = "";
		String distType = "";
		try {
			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			source = spin.existsKey("SOURCE") ? spin.getAsString("SOURCE") : AccountConstants.SOURCE_TH104_C;
			purpose = spin.getAsString("PURPOSE");
			purposeNotif = AccountConstants.PURPOSE_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT_NOTIF;
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");
			String updatedMbrOid = spOut.getAsString("MBR_ID_OID");
			if (spin.existsAndNotBlank("DIST_TYPE"))
				distType = spin.getAsString("DIST_TYPE");

			String dorAccOid = "";
			String accOid = "";
			String fileNo = "";
			String sender = "";
			String investorOid = "";
			HashSet accOidMap = new HashSet();
			Iterator it = null;
			session = HibernateUtil.getSession();
			Query<?> query;
			String sqlStr;
			boolean fromTH104 = source.equals(AccountConstants.SOURCE_TH104_C);

			for (int i = 0; i < spin.getSize("DOR_ACC_TABLE"); i++) {

				dorAccOid = spin.getAsString("DOR_ACC_TABLE", i, "DOR_ACC_OID");
				accOid = spin.getAsString("DOR_ACC_TABLE", i, "ACC_OID");
				if (spin.existsAndNotBlank("DOR_ACC_TABLE", i, "FILE_NO"))
					fileNo = spin.getAsString("DOR_ACC_TABLE", i, "FILE_NO");

				if (spin.existsAndNotBlank("DOR_ACC_TABLE", i, "SENDER"))
					sender = spin.getAsString("DOR_ACC_TABLE", i, "SENDER");

				// Seçilen Dormant_Accounts kaydının objesini al
				DormantAccount dorAccCurrent = session.get(DormantAccount.class, dorAccOid);
				investorOid = dorAccCurrent.getInvestor().getObjid();

				Account account = null;
				if (accOidMap.add(accOid)) {

					// Eğer hareketsizleştirme flagi işaretliyse
					// hareketsizleştirme iptal işlemlerini yap.
					// (Hareketsizleştirilmemiş fakat rehin bloke işlemi
					// yapılmış hesaplar için hareketsizleştirme iptal işlemini
					// yapmayarak rehin bloke iptai işlemlerine geçer.)
					// önce ilgili hesap çekilir.
					sqlStr = "select acc from Account as acc " +
							"where acc.objid = :accOid ";

					query = session.createQuery(sqlStr);
					query.setParameter("accOid", accOid);

					it = query.iterate();

					if (it.hasNext())
						account = (Account) it.next();
					else
						throw new KSPException("Hesabın accounts tablosunda kaydı olmalıdır.");

					// hesap yasaklılık durumu "M" -geçici işlem yapamaz- olan
					// hesaplar hareketsizleştirilebilir.
					if (GECICI_ISLEM_YAPAMAZ.equals(account.getAccBannedStat())) {

						// ilgili hesap üzerinde hesap hareketsizleştirme log
						// tablosunda (dormant_accounts) yapılan işlemlerden "M"
						// den "M" ye olmayan
						// en son işlem çekilir ve hesap tablosundaki (accounts)
						// hesabın yasaklılık durumu (acc_banned_stat) bu
						// değerle güncellenir.
						sqlStr = "select da from DormantAccount as da " +
								"where da.account.objid = :accOid " +
								"order by da.opDate desc,da.opTime desc ";

						query = session.createQuery(sqlStr);
						query.setParameter("accOid", accOid);

						it = query.iterate();
						DormantAccount dorAcc = null;

						while (it.hasNext()) {
							dorAcc = (DormantAccount) it.next();
							if (!GECICI_ISLEM_YAPAMAZ.equals(dorAcc.getAccBannedStat()))
								break;
						}
						if (null != dorAcc) {
							AccsInMbr aim = dorAcc.getAccount().getAccsInMbrs();

							if (!isInvestorHasDormantAccount(investorOid, sender, fileNo, distType, !fromTH104)) {
								String oldAccBannedStat = account.getAccBannedStat();
								account.setAccBannedStat(dorAcc.getAccBannedStat());
								String newAccBannedStat = account.getAccBannedStat();
								session.update(account);

								// hesap tablosundaki yapılan bu değişiklik hesap log tablosuna (accounts_updates) kaydedilir.
								AccountUpdate accUpdate = new AccountUpdate();
								accUpdate.setAccInMbr(aim);
								accUpdate.setOldAccBannedStat(oldAccBannedStat);
								accUpdate.setNewAccBannedStat(newAccBannedStat);
								accUpdate.setUpdatedMemberByMbrIdOid(AccountUtil.getMemberByOid(updatedMbrOid));
								accUpdate.setMbrUserOid(mbrUserOid);
								accUpdate.setMsgIdOid(msgOID);
								AccountLogOperation logOp = AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH104_IPTAL);
								accUpdate.setOperation(logOp);

								session.save(accUpdate);
								
								// Tum kayitlar iptal ediliyor.
								updateDormandAccounts(accOid, msgOID, false);
							} else {
								// Hesabın hareketsizleştirme tablosundaki
								// (dormant_accounts) tüm aktif kayıtları için işlem
								// durumu (control_flag)
								// hareketsizleşmiş yerine hareketsizleşme iptali
								// yapılmış olarak güncellenir.

								// Control_flag alanı güncellenirken eski değeri
								// örneğin ( 0 (talimat) 1 (rehin) 1 (hesap) ==> 3)
								// ise öncelikle hesap
								// hareketsizleştirme işleminin yapılıp
								// yapılmadığına bakılır (Eğer hesabın flaginin
								// tutulduğu basamak 1 ise hareketsizleştilmiş,
								// 0 ise hareketsizleştirilme iptal edilmiştir).
								// Bunun için hangi işlemin kontrolü yapılmak
								// isteniyorsa control flag değeri, o işlemin
								// değeriyle "and" lenir.Eğer sonuç o işlemin
								// değerine eşitse hareketsizleştirme işlemi
								// yapılmıştır. Örneğin 3 (011) & 1 (001) = 1 (001)
								// ( 1 (001) = hesap ). Eğer sadece rehin için
								// hareketsizleştirme yapılmış ise 010 (2) & 001 (1)
								// != 001 (1) olacağı için hesap için
								// hareketsizleştirme yapılmamıştır.	
							
								// TH104 Iptal ekranindan geliyorsa sadece secilen kayit iptal ediliyor değilse bulunan kayit Bnkz : MKS2-4191
								if (fromTH104) {
									if ((AccountConstants.ACC_DOR_ACC_FLAG & dorAccCurrent.getControlFlag().intValue()) == AccountConstants.ACC_DOR_ACC_FLAG) {
										dorAccCurrent.setControlFlag(dorAccCurrent.getControlFlag().intValue() - AccountConstants.ACC_DOR_ACC_FLAG);
										dorAccCurrent.setCancelMsgIdOid(msgOID);
										session.update(dorAccCurrent);
									}
								}
								else // Diger sureclerden geliyorsa ihtiyati tedbir disinda kalan tum kayitlar
									updateDormandAccounts(accOid, msgOID, true);
							}

							if (!StringUtils.equals(source, KSPConstants.HC34_HC_ONLINE_CONFORM_APPROVE)) {
								SP spNotif = new SP();
								spNotif.put("FIRST_NAME", dorAcc.getInvestor().getFirstName());
								spNotif.put("LAST_NAME", dorAcc.getInvestor().getLastName());
								spNotif.put("TITLE", dorAcc.getInvestor().getTitle());
								spNotif.put("ACCOUNT", aim.getMbrAccNo().toString());
								spNotif.put("HC_MEMBER", aim.getMemberByMbrIdOid().getMbrId());
								spNotif.put("DATE", new MKKDateTime(true).toDateString("/"));
								spNotif.put("TIME", new MKKDateTime(false).toTimeString(":"));
								spNotif.put("SOURCE", source);
								spNotif.put("SUBJECT_PARAM", AccountConstants.SUBJECT_PARAM_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT_NOTIF);
								AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purposeNotif, sendRef, sendMember, spNotif, false);
							}
						}
					}
					else if ((AccountConstants.ACC_DOR_ACC_FLAG & dorAccCurrent.getControlFlag().intValue()) == AccountConstants.ACC_DOR_ACC_FLAG) {
						dorAccCurrent.setControlFlag(dorAccCurrent.getControlFlag().intValue() - AccountConstants.ACC_DOR_ACC_FLAG);
						dorAccCurrent.setCancelMsgIdOid(msgOID);
						session.update(dorAccCurrent);
					}
				}
				// Hesap yasaklılık durumunu ve rehin blokelerini geri al checki
				// seçildiğinde rehin tarafındaki işlemler de yapılır.
				// Seçilen hesabın dor_acc_pl_balance tablosundaki tüm aktif
				// kayıtları iptal edilir.
				if (AccountConstants.PURPOSE_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT.equals(purpose)) {
					if ((AccountConstants.PL_BLK_DOR_ACC_FLAG & dorAccCurrent.getControlFlag().intValue()) == AccountConstants.PL_BLK_DOR_ACC_FLAG) {
						SP spTemp = new SP();
						spTemp.setServiceName(MksServiceEnum.MKK_RT_CANCEL_DOR_ACC_PL_BALANCE_WITH_ACCOUNT);
						spTemp.put("ACC_OID", accOid);
						spTemp.put("CANCEL_MSG_ID_OID", msgOID);
						ServiceExecuter.execute(spTemp);
						spTemp.clear();

						// Dor_acc_pl_balance tablosundaki aktif kayıtların tümü
						// iptal edildiyse Control_flag alanını da güncelle
						SP spResult = null;
						spTemp.setServiceName(MksServiceEnum.MKK_RT_IS_PL_EXIT_FLAG_Y);
						spTemp.put("DOR_ACC_ID_OID", dorAccOid);
						spResult = ServiceExecuter.execute(spTemp);

						if (!spResult.get("MKK_RT_RESULT").toBoolean()) {

							sqlStr = "select da from DormantAccount as da " +
									"where da.account.objid = :accOid " +
									"and da.controlFlag >0 " +
									"order by da.opDate desc,da.opTime desc ";

							query = session.createQuery(sqlStr);
							query.setParameter("accOid", accOid);

							it = query.iterate();
							DormantAccount dorAcc = null;

							while (it.hasNext()) {
								dorAcc = (DormantAccount) it.next();

								if ((AccountConstants.PL_BLK_DOR_ACC_FLAG
										& dorAcc.getControlFlag().intValue()) == AccountConstants.PL_BLK_DOR_ACC_FLAG) {

									// Dor_acc_pl_balance tablosundaki aktif
									// kayıtların tümü iptal edildiyse
									// Control_flag alanını da güncelle
									SP tmpSp = null;
									spTemp.setServiceName(MksServiceEnum.MKK_RT_IS_PL_EXIT_FLAG_Y);
									spTemp.put("DOR_ACC_ID_OID", dorAccOid);
									tmpSp = ServiceExecuter.execute(spTemp);

									if (!tmpSp.get("MKK_RT_RESULT").toBoolean()) {
										dorAcc.setControlFlag(
												Integer.valueOf(dorAcc.getControlFlag().intValue() - AccountConstants.PL_BLK_DOR_ACC_FLAG));
										session.update(dorAcc);
									}
								}
							}
						}
					}
				}
				if (AccountConstants.PURPOSE_CANCEL_ACC_DORMANT_ACCOUNT.equals(purpose) && spin.getAsStringNotFound("DOR_ACC_TABLE", i, "OP_TYPE").equals(AccountConstants.HESABA_TEDBIR)) {
					spOpTypeHNotif = prepareNotificationSP(dorAccCurrent.getInvestor().getFirstName() + " " + dorAccCurrent.getInvestor().getLastName(),
					                                       dorAccCurrent.getInvestor().getMernis()    + "/" + dorAccCurrent.getInvestor().getTaxNo(),
					                                       sender,
					                                       fileNo,
					                                       spin.getAsStringNotFound("DOR_ACC_TABLE", i, "MBR_ACC_NO"),
					                                       spin.getAsStringNotFound("DOR_ACC_TABLE", i, "REG_NO"),
					                                       spin.getAsStringNotFound("DOR_ACC_TABLE", i, "MBR_ID"),
					                                       AccountConstants.SUBJECT_PARAM_DORMANT_ACCOUNT_OPTYPE_H_CANCEL_NOTIF);

					AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, AccountConstants.PURPOSE_NOTIF_DOR_ACC_CANCEL_OP_TYPE_H, sendRef, sendMember, spOpTypeHNotif, false);
				}
			}
			session.flush();
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return sp;

	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_PL_BLK_DORMANT_ACCOUNT <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme iptali <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_PL_BLK_DORMANT_ACCOUNT)
	public SP cancelPlBlkDormantAccount(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		try {

			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			ServiceExecuter.execute(spService);

			String plBalanceOid = null;
			String sdrCsdAccOid = null;
			HashSet plBalOidMap = new HashSet();

			session = HibernateUtil.getSession();
			String sqlStr = null;
			Query<?> query = null;
			Iterator it = null;
			DormantAccount dorAcc = null;

			// Rehin Blokaj İptali işleminde kısmi iptal yapılıyor (İlgili
			// hesaba ait işaretli tüm rehin bakiyeleri (pl_balance kayıtları)
			// iptal edilmiyor).
			// Tüm pl_balance kayıtları iptal edildiği zaman rehin blokesi
			// yapıldı anlamında dormant_accounts tablosundaki control_flag
			// update ediliyor.
			// Bu yüzden ilgili hesaba ait başka pl_balance kayıtlarının olup
			// olmadığını öğrenmek için dor_acc_oid kullanılarak rehinden servis
			// çağrılır.
			String dorAccOid = spin.getAsString("DOR_ACC_OID");

			for (int i = 0; i < spin.getSize("PL_BAL_TABLE"); i++) {
				plBalanceOid = spin.getAsString("PL_BAL_TABLE", i, "PL_BALANCE_OID");
				sdrCsdAccOid = spin.getAsString("PL_BAL_TABLE", i, "SDR_CSD_ACC_ID_OID");

				if (plBalOidMap.add(plBalanceOid)) {
					SP spTemp = new SP();
					spTemp.setServiceName(MksServiceEnum.MKK_RT_CANCEL_DOR_ACC_PL_BALANCE_WITH_PLBALANCE);
					spTemp.put("PL_BALANCE_OID", plBalanceOid);
					spTemp.put("CANCEL_MSG_ID_OID", msgOID);
					ServiceExecuter.execute(spTemp);
					spTemp.clear();

					// Dor_acc_pl_balance tablosundaki aktif kayıtların tümü
					// iptal edildiyse Control_flag alanını da güncelle
					SP spResult = null;
					spTemp.setServiceName(MksServiceEnum.MKK_RT_IS_PL_EXIT_FLAG_Y);
					spTemp.put("DOR_ACC_ID_OID", dorAccOid);
					spResult = ServiceExecuter.execute(spTemp);

					// Aktif kayıtlar iptal edildiyse Control_flag alanını da
					// güncelle
					if (!spResult.get("MKK_RT_RESULT").toBoolean()) {
						dorAcc = null;
						sqlStr = "select da from DormantAccount as da " +
								"where da.objid = :dorAccOid ";

						query = session.createQuery(sqlStr);
						query.setParameter("dorAccOid", dorAccOid);

						it = query.iterate();

						if (it.hasNext()) {
							dorAcc = (DormantAccount) it.next();

							if ((AccountConstants.PL_BLK_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) != AccountConstants.PL_BLK_DOR_ACC_FLAG)
								throw new KSPException("Rehin Blokesi zaten geri alınmış");
						}

						sqlStr = "select da from DormantAccount as da " +
								"where da.account.objid = :accOid " +
								"and da.controlFlag >0 " +
								"order by da.opDate desc,da.opTime desc ";

						query = session.createQuery(sqlStr);
						query.setParameter("accOid", sdrCsdAccOid);

						it = query.iterate();

						while (it.hasNext()) {
							dorAcc = (DormantAccount) it.next();

							if ((AccountConstants.PL_BLK_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) == AccountConstants.PL_BLK_DOR_ACC_FLAG) {
								// Dor_acc_pl_balance tablosundaki aktif
								// kayıtların tümü iptal edildiyse Control_flag
								// alanını da güncelle
								SP tmpSp = null;
								spTemp.setServiceName(MksServiceEnum.MKK_RT_IS_PL_EXIT_FLAG_Y);
								spTemp.put("DOR_ACC_ID_OID", dorAcc.getObjid());
								tmpSp = ServiceExecuter.execute(spTemp);

								if (!tmpSp.get("MKK_RT_RESULT").toBoolean()) {
									dorAcc.setControlFlag(dorAcc.getControlFlag().intValue() - AccountConstants.PL_BLK_DOR_ACC_FLAG);
									session.update(dorAcc);
								}
							}

						}
					}
				}
			}

			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return sp;

	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_INST_DORMANT_ACCOUNT <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme iptali <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_INST_DORMANT_ACCOUNT)
	public SP cancelInstDormantAccount(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		try {

			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			ServiceExecuter.execute(spService);

			String dorAccInstOid = null;
			String sdrCsdAccOid = null;

			session = HibernateUtil.getSession();
			String sqlStr = null;
			Query<?> query = null;
			Iterator it = null;
			DormantAccount dorAcc = null;

			// Rehin Blokaj İptali işleminde kısmi iptal yapılıyor (İlgili
			// hesaba ait işaretli tüm rehin bakiyeleri (pl_balance kayıtları)
			// iptal edilmiyor).
			// Tüm pl_balance kayıtları iptal edildiği zaman rehin blokesi
			// yapıldı anlamında dormant_accounts tablosundaki control_flag
			// update ediliyor.
			// Bu yüzden ilgili hesaba ait başka pl_balance kayıtlarının olup
			// olmadığını öğrenmek için dor_acc_oid kullanılarak rehinden servis
			// çağrılır.
			String dorAccOid = spin.getAsString("DOR_ACC_OID");

			for (int i = 0; i < spin.getSize("INST_TABLE"); i++) {
				dorAccInstOid = spin.getAsString("INST_TABLE", i, "DOR_ACC_INST_OID");
				sdrCsdAccOid = spin.getAsString("INST_TABLE", i, "SDR_CSD_ACC_ID_OID");

				SP spTemp = new SP();
				SP spInst = null;
				spTemp.setServiceName(MksServiceEnum.INSTRUCTION_LOG_CANCEL_DOR_ACC_INSTRUCTIONS);
				spTemp.put("DOR_ACC_INST_OID", dorAccInstOid);
				spTemp.put("CANCEL_MSG_ID_OID", msgOID);
				spInst = ServiceExecuter.execute(spTemp);

				// Aktif kayıtlar iptal edildiyse Control_flag alanını da
				// güncelle
				if (!spInst.get("HAS_MORE_INST").toBoolean()) {

					dorAcc = null;
					sqlStr = "select da from DormantAccount as da " +
							"where da.objid = :dorAccOid ";

					query = session.createQuery(sqlStr);
					query.setParameter("dorAccOid", dorAccOid);

					it = query.iterate();

					if (it.hasNext()) {
						dorAcc = (DormantAccount) it.next();

						if ((AccountConstants.INST_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) != AccountConstants.INST_DOR_ACC_FLAG)
							throw new KSPException("Talimat Blokesi zaten geri alınmış");
					}

					sqlStr = "select da from DormantAccount as da " +
							"where da.account.objid = :accOid " +
							"and da.controlFlag >0 " +
							"order by da.opDate desc,da.opTime desc ";

					query = session.createQuery(sqlStr);
					query.setParameter("accOid", sdrCsdAccOid);

					it = query.iterate();

					while (it.hasNext()) {
						dorAcc = (DormantAccount) it.next();

						if ((AccountConstants.INST_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) == AccountConstants.INST_DOR_ACC_FLAG) {

							// Dor_acc_instructions tablosundaki aktif
							// kayıtların tümü iptal edildiyse Control_flag
							// alanını da güncelle
							SP tmpSp = null;
							spTemp.setServiceName(MksServiceEnum.INSTRUCTION_HAS_DOR_ACC_INSTRUCTIONS);
							spTemp.put("DOR_ACC_OID", dorAcc.getObjid());
							tmpSp = ServiceExecuter.execute(spTemp);

							if (!tmpSp.get("HAS_MORE_INST").toBoolean()) {
								dorAcc.setControlFlag(dorAcc.getControlFlag().intValue() - AccountConstants.INST_DOR_ACC_FLAG);
								session.update(dorAcc);
							}
						}
					}
				}
			}

			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return sp;
	}

	private static boolean isInvestorHasDormantAccount(String investorOid, String sender, String fileNo, String distType, boolean checkConformity) throws KSPException {
		try {
			SP spin = new SP();
			spin.put("INVESTOR_OID", investorOid);
			spin.put("FILE_NO", fileNo);
			spin.put("SENDER", sender);
			spin.put("CHECK_CONFORMITY", checkConformity);
			spin.put("DIST_TYPE", distType);
			spin.setServiceName(MksServiceEnum.ACCOUNT_IS_INVESTOR_HAS_DORMANT_ACCOUNT);

			return ServiceExecuter.execute(spin).get("RESULT").toBoolean();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	private void updateDormandAccounts(String accOid, String msgOid, boolean excludePrecautions) throws KSPException {
		try {
			StringBuilder updateQueryBuilder = new StringBuilder();
			updateQueryBuilder.append("update DormantAccount");
			updateQueryBuilder.append("   set controlFlag = controlFlag - :dorAccFlag, cancelMsgIdOid = :cancelMsgIdOid");
			updateQueryBuilder.append(" where account.objid = :accOid");
			updateQueryBuilder.append("   and controlFlag > 0");
			updateQueryBuilder.append("   and cancelMsgIdOid is null");
			updateQueryBuilder.append("   and mod(controlFlag, 2) = 1"); // for : 001 (1), 011 (3), 101 (5), 111 (7)
			if (excludePrecautions)
				updateQueryBuilder.append(" and opType <> 'H'");

			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(updateQueryBuilder.toString());
			query.setParameter("accOid", accOid);
			query.setParameter("cancelMsgIdOid", msgOid);
			query.setParameter("dorAccFlag", AccountConstants.ACC_DOR_ACC_FLAG);

			query.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public static SP prepareNotificationSP(String name, String tckn, String sender, String fileNo, String accNo, String regNo, String mbrId, String subject) {
		SP spOpTypeHNotif = new SP();
		spOpTypeHNotif.put("NAME",          name);
		spOpTypeHNotif.put("TCKN_VKN",      tckn);
		spOpTypeHNotif.put("SENDER",        sender);
		spOpTypeHNotif.put("FILE_NO",       fileNo);
		spOpTypeHNotif.put("OP_TYPE",      "Hesaba Tedbir");
		spOpTypeHNotif.put("ACC_NO",        accNo);
		spOpTypeHNotif.put("REG_NO",        regNo);
		spOpTypeHNotif.put("HC_MEMBER",     mbrId);
		spOpTypeHNotif.put("SUBJECT_PARAM", subject);

		return spOpTypeHNotif;
	}
}