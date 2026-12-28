package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;

/**
 * Mahsup Arttırım işlemlerini yapar
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class HK30 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b>MKK_HK_30_PROCESS <br>
	 * <b>Amac: </b> Hak Kullanım sahipleri listesinde işlenme zamanı gelmiş
	 * olan (kayıt tarihinde kapalı paylar, işlem tarihinde açık paylar)
	 * kayıtları bulup refNo bazında paralel işlenecek şekilde dağıtır. Bu
	 * periyodik işlemin temel görevi Hak Kullanım RefNo bazında paralelleşme
	 * işlemini yapmaktır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK30 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_30_PROCESS)
	public SP processHK30(SP spIn) throws KSPException {

		SP spOut = new SP();

		Session session = null;
		Iterator iter = null;
		MKKDateTime today = new MKKDateTime(true);
		try {
			if (!spIn.existsKey("MESSAGE_OID"))
				RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK22_BATCH, "", KSPConstants.MKK_BATCH_USER,
						KSPConstants.MKK_CODE, KSPConstants.BATCH_MSG_TYPE, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			session = HibernateUtil.getSession();

			String addDefOidOfX = RightUsingUtil.getAddDefOid(RightUsingConstants.RIGHT_USING_ADD_DEF);

			// Eger guncel tarih kayit tarihine esitse, ihracci uyeler ve
			// yatirimcilari icin islem yapilir
			if (spIn.existsKey("DATE"))
				today = new MKKDateTime(spIn.getAsString("DATE"));

			Query balanceControlQuery = session.createQuery(
					"select ruinfo.objid, sum(rUsers.ruBalance) from RightUsers rUsers, RightUsingInfo ruinfo where rUsers.ruRefOid=ruinfo.objid and (ruinfo.capIncDate=to_date(:today, 'yyyymmdd') or ruinfo.transDate=to_date(:today, 'yyyymmdd')) and rUsers.opType=:opType and rUsers.opStat=:opStat group by ruinfo.objid");
			balanceControlQuery.setParameter("today", today.toString());
			balanceControlQuery.setParameter("opType", KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
			balanceControlQuery.setParameter("opStat", RightUsingConstants.GIRIS);

			List list = balanceControlQuery.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); ++i) {
				Object[] row = (Object[]) list.get(i);
				String ruInfoObjId = (String) row[0];
				BigDecimal requiredBalance = (BigDecimal) row[1];

				SP ruInfoSp = new SP();
				ruInfoSp.put("RU_INFOS_OID", ruInfoObjId);
				ruInfoSp.put("REQUIRED_BALANCE", requiredBalance);
				ruInfoSp.put("X_OID", addDefOidOfX);
				ruInfoSp.put("TODAY", today.toString());
				ruInfoSp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				ruInfoSp.setServiceName(MksServiceEnum.SERVICE_HK_HK30_PROCESS_ONE_RU_INFO);
				ServiceExecuter.executeBatchInQueue(ruInfoSp, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return spOut;
	}

	/*
	 * Hak Kullanım RefNo bazında paralelleşen işlemlerin kendi içerisinde
	 * paralelleşmesini sağlar burada paralelleşme için herhangi bir kriter
	 * mevcut değildir. Bu yüzden herhangi bir kriter olmadan, geliş sırasına
	 * göre paketlere bölüp, bu paketlerin paralel işlenmesini sağlar. Paketlere
	 * bölme işleminde, paket büyüklüğü belirlenirken yapılan işlemler: eğer
	 * default değerlerle paketleme işlemi yapıldığında ortaya çıkacak olan
	 * paket büyüklüğü maxPackageSize değerinden küçükse bulunan paket büyüklüğü
	 * kullanılır ve minPackage count kadar (eğer paket büyüklükleri 1 ise daha
	 * az sayıda da olabilir.) paket üretilip işlenmesi sağlanır. eğer bulunan
	 * paket büyüklüğü maxPackageSize değerinden büyükse bu durumda
	 * maxPackageSize değeri büyüklüğünde paketler halinde paketleme yapılır ve
	 * paket sayısı artırılır. Paketlerde aynı hesap-alt hesap-ek tanım üçlüsüne
	 * ait kayıtlar varsa bu kayıtların aynı pakette olması sağlanarak lock
	 * hatası alınması önlenir.
	 * 
	 * @param spIn
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	/**
	 * <b>Servis adi: </b>SERVICE_HK_HK30_PROCESS_ONE_RU_INFO <br>
	 * <b>Amac: </b> Hak Kullanım RefNo bazında paralelleşen işlemlerin kendi
	 * içerisinde paralelleşmesini sağlar burada paralelleşme için herhangi bir
	 * kriter mevcut değildir. Bu yüzden herhangi bir kriter olmadan, geliş
	 * sırasına göre paketlere bölüp, bu paketlerin paralel işlenmesini sağlar.
	 * Paketlere bölme işleminde, paket büyüklüğü belirlenirken yapılan
	 * işlemler: eğer default değerlerle paketleme işlemi yapıldığında ortaya
	 * çıkacak olan paket büyüklüğü maxPackageSize değerinden küçükse bulunan
	 * paket büyüklüğü kullanılır ve minPackage count kadar (eğer paket
	 * büyüklükleri 1 ise daha az sayıda da olabilir.) paket üretilip işlenmesi
	 * sağlanır. eğer bulunan paket büyüklüğü maxPackageSize değerinden büyükse
	 * bu durumda maxPackageSize değeri büyüklüğünde paketler halinde paketleme
	 * yapılır ve paket sayısı artırılır. Paketlerde aynı hesap-alt hesap-ek
	 * tanım üçlüsüne ait kayıtlar varsa bu kayıtların aynı pakette olması
	 * sağlanarak lock hatası alınması önlenir. <br>
	 * <b>Spect: </b>Hak Kullanımları HK30 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK30_PROCESS_ONE_RU_INFO)
	public SP processOneRuInfoForDeduction(SP spIn) throws KSPException {
		Session session = null;
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		try {
			String addDefOidOfX = spIn.getAsString("X_OID");
			String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);// spIn.getAsString("SERB_OID");
			String ruInfoObjId = spIn.getAsString("RU_INFOS_OID");
			String messageOid = spIn.getAsString("MESSAGE_OID");

			session = HibernateUtil.getSession();

			Query balanceQuery = session.createQuery(
					"select sum(rUsers.ruBalance) from RightUsers rUsers where rUsers.ruRefOid = :ruRefOid and rUsers.opType=:opType and rUsers.opStat=:opStat");
			balanceQuery.setParameter("ruRefOid", ruInfoObjId);
			balanceQuery.setParameter("opType", KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
			balanceQuery.setParameter("opStat", RightUsingConstants.GIRIS);
			List balanceList = balanceQuery.list();
			BigDecimal requiredBalance = new BigDecimal("0");
			if (balanceList.size() > 0)
				if (balanceList.get(0) != null)
					requiredBalance = (BigDecimal) balanceList.get(0);

			SP openCloseSp = new SP();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruInfoObjId);
			Query<?> query = session.createQuery("select ruwp from RuInfoWithPrice ruwp where ruwp.ruRefOid = :ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			List wpList = query.list();
			RuInfoWithPrice ruwp = (RuInfoWithPrice) wpList.get(0);

			String accOid = RightUsingUtil.getAccountOidByClassAndMbrOid(ruInfo.getMbrIdOid(), KSPConstants.IHRACCI_HAVUZ_HESABI);

			SP accSp = RightUsingUtil.getAccountBalance(accOid, serbOid, ruInfo.getAddDefOid(), ruwp.getRuIsinMicOid());
			BigDecimal mevcutBakiye = accSp.existsKey("BALANCE") ? accSp.get("BALANCE").toBigDecimal() : new BigDecimal("0");
			if (mevcutBakiye.compareTo(requiredBalance) < 0)
				throw new KSPException(ErrorConstants.B017_errorCode, ruInfo.getRefNo().toString()
						+ " Referans numaralı Hak Kullandırımı gerçekleştiren üyenin havuz bakiyesinde arttırım için gerekli miktarda bakiye bulunmamaktadır");

			Query balanceControlQuery = session.createQuery("select rUsers.addDefOid " +
					"from RightUsers rUsers, RightUsingInfo ruinfo " +
					"where ruinfo.objid = rUsers.ruRefOid " +
					"and (ruinfo.capIncDate=to_date(:today, 'yyyymmdd') or ruinfo.transDate=to_date(:today, 'yyyymmdd')) " +
					"and (rUsers.opType=:opType) " +
					"and rUsers.opStat=:opStat and ruinfo.objid=:ruRefOid ");

			balanceControlQuery.setParameter("today", today.toString());
			balanceControlQuery.setParameter("opType", KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
			balanceControlQuery.setParameter("opStat", RightUsingConstants.GIRIS);
			balanceControlQuery.setParameter("ruRefOid", ruInfoObjId);

			List trackList = balanceControlQuery.list();
			for (int l = 0; l < trackList.size(); l++) {
				openCloseSp.put(trackList.get(l).toString(), RightUsingUtil.getAddDefOpenFlagFromOid(trackList.get(l).toString()));
			}

			query = session.createQuery("select rUsers from RightUsers rUsers, RightUsingInfo ruinfo " +
					"where ruinfo.objid = rUsers.ruRefOid " +
					"and (ruinfo.transDate=to_date(:today, 'yyyymmdd') or ruinfo.capIncDate=to_date(:today, 'yyyymmdd')) " +
					"and (rUsers.opType=:opType1) " +
					"and rUsers.opStat=:opStat " +
					"and ruinfo.objid =:ruRefOid " +
					"order by rUsers.accIdOid");

			query.setParameter("today", today.toString());
			query.setParameter("opType1", KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			query.setParameter("ruRefOid", ruInfoObjId);

			List rUserList = query.list();
			String instId = RightUsingUtil.getTalimatID();

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageSize", "1000").getKeyValue());

			if (!(rUserList.size() / Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageCount", "30").getKeyValue()) > packageSize)) {
				packageSize = rUserList.size() / Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageCount", "30").getKeyValue());
			}

			SP spSendPackage = new SP();
			BigDecimal totalAmount = new BigDecimal("0");
			int packageIndex = 0;
			int packageNumber = 0;

			for (int index = 0; index < rUserList.size(); index++) {
				RightUsers rUsers = (RightUsers) rUserList.get(index);// (RightUsers)row[0];

				// Periyodik işlemlerin elle çalıştırılması gerekli olur ve iki
				// kişi aynı anda çalıştırır ise
				// aynı kaydı iki defa işlenmesi engellenecek.
				if (!rUsers.getOpStat().equals(RightUsingConstants.GIRIS))
					continue;

				spSendPackage.put("PACKAGE", packageIndex, "R_USERS_OID", rUsers.getObjid());
				spSendPackage.put("PACKAGE", packageIndex, "INST_SEQ_NO", index);
				totalAmount = totalAmount.add(rUsers.getRuBalance());

				packageIndex++;
				if (packageIndex == packageSize) {
					{
						// Eğer paket boyutu 1 olacak ise
						// aşağıdaki kontrolün yapılmaması gerekiyor. bu sayede
						// hatalı bir kayıt sözkonusu olursa sadece hatalı kayıt
						// kalıncaya kadar işleme devam edilebilir.
						if (packageSize > 1 && index < rUserList.size() - 1) {
							RightUsers rUsers1 = (RightUsers) rUserList.get(index + 1);
							// İşlenen kayıt son kayıt değil ise ve
							// Mevcut kaydın ve bir sonraki kaydın accOid'leri,
							// subAccOid'leri ve addDefOid'leri aynı ise
							// bakiye tablosuna lock koyma esnasında hata
							// almamak için
							// aynı hesap ile ilgili kayıtların aynı pakette
							// olmasına özen gösterilmeli
							if (rUsers1.getAccIdOid().equals(rUsers.getAccIdOid()) &&
									rUsers1.getSubAccIdOid().equals(rUsers.getSubAccIdOid()) &&
									rUsers1.getAddDefOid().equals(rUsers.getAddDefOid()))
								continue;
						}
					}
					spSendPackage.put("PACKAGE_NUMBER", ++packageNumber);
					spSendPackage.put("INST_ID", instId);
					spSendPackage.put("RU_INFOS_OID", ruInfo.getObjid());
					spSendPackage.put("PACKAGE_TOTAL_AMOUNT", totalAmount);
					spSendPackage.put("TODAY", today.toString());
					spSendPackage.put("OPEN_CLOSE_SP", openCloseSp);
					spSendPackage.put("ACC_OID", accOid);
					spSendPackage.put("MESSAGE_OID", messageOid);
					spSendPackage.put("RU_WP_OID", ruwp.getObjid());
					spSendPackage.put("X_OID", addDefOidOfX);
					spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK30_PROCESS_PACKAGE);
					ServiceExecuter.executeBatchInQueue(spSendPackage, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
					spSendPackage.clear();
					packageIndex = 0;
				}
			}

			if (!spSendPackage.isEmpty()) {
				spSendPackage.put("PACKAGE_NUMBER", ++packageNumber);
				spSendPackage.put("INST_ID", instId);
				spSendPackage.put("RU_INFOS_OID", ruInfo.getObjid());
				spSendPackage.put("PACKAGE_TOTAL_AMOUNT", totalAmount);
				spSendPackage.put("TODAY", today.toString());
				spSendPackage.put("OPEN_CLOSE_SP", openCloseSp);
				spSendPackage.put("ACC_OID", accOid);
				spSendPackage.put("MESSAGE_OID", messageOid);
				spSendPackage.put("RU_WP_OID", ruwp.getObjid());
				spSendPackage.put("X_OID", addDefOidOfX);
				spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK30_PROCESS_PACKAGE);
				ServiceExecuter.executeBatchInQueue(spSendPackage, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
				spSendPackage.clear();
				packageIndex = 0;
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
	 * <b>Servis adi: </b>SERVICE_HK_HK30_PROCESS_PACKAGE <br>
	 * <b>Amac: </b>Paketlere bölünmüş olan Hak Kullanım kayıtlarının
	 * işlenmesini sağlar. <br>
	 * <b>Spect: </b>Hak Kullanımları HK30 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK30_PROCESS_PACKAGE)
	public SP processOneRuInfoPackageForDeduction(SP spIn) throws KSPException {
		Session session = null;
		String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);// spIn.getAsString("SERB_OID");
		String rhnaOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);// spIn.getAsString("RHNA_OID");
		String rhnvOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);// spIn.getAsString("RHNV_OID");
		String haczOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.HACZ);// spIn.getAsString("HACZ_OID");
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));

		try {
			session = HibernateUtil.getSession();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, spIn.getAsString("RU_INFOS_OID"));
			SP openCloseSp = spIn.get("OPEN_CLOSE_SP").toSP();
			String accOid = spIn.getAsString("ACC_OID");
			String messageOid = spIn.getAsString("MESSAGE_OID");
			String XOid = spIn.getAsString("X_OID");

			for (int index = 0; index < spIn.getSize("PACKAGE"); index++) {
				RightUsers rUsers = session.get(RightUsers.class, spIn.getAsString("PACKAGE", index, "R_USERS_OID"));// (RightUsers)rUserList.get(index);//(RightUsers)row[0];

				// Periyodik işlemlerin elle çalıştırılması gerekli olur ve iki
				// kişi aynı anda çalıştırır ise
				// aynı kaydı iki defa işlenmesi engellenecek.
				if (!rUsers.getOpStat().equals(RightUsingConstants.GIRIS))
					continue;

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(rUsers);
					session.refresh(rUsers);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0) {
					if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(),
							openCloseSp.getAsString(rUsers.getAddDefOid()))) {

						SP instObjID = null;
						if (rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0) {
							RightUsingUtil.createTrackInstructions(today.toString(), ruInfo.getMbrIdOid(), accOid, serbOid, rUsers.getIsinMicOid(),
									rUsers.getAddDefOid(), XOid, rUsers.getRuBalance(), messageOid, "1", KSPConstants.BAKIYE_HAZIR);
							instObjID = RightUsingUtil.createAndExecuteInstruction(today.toString(),
									ruInfo.getMbrIdOid(),
									rUsers.getMbrIdOid(),
									accOid,
									rUsers.getAccIdOid(),
									serbOid,
									rUsers.getSubAccIdOid(),
									rUsers.getIsinMicOid(),
									rUsers.getAddDefOid(),
									rUsers.getRuBalance(),
									KSPConstants.TEMETTU_MAHSUP_TALIMATI,
									messageOid,
									"1");
							// PRT-12666
							rUsers.setRelatedInstId(instObjID.get("MKK_INST_ID").toBigDecimal());

						}

						// Ilgili Talimat ID'si (RT_LIST_OID'si) bos veya 0
						// degil ve alan yatirimci alt hesabi Rehin Alinan veya
						// Rehin Verilen ise
						// Rehin Teminat Giris Bildirim dis servisi cagrilarak
						// kiymetlerin Rehin/Teminat'a girisi yapilir.
						if (rUsers.getPlListOid() != null && !rUsers.getPlListOid().equals("")
								&& rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0) {
							if (rUsers.getSubAccIdOid().equals(rhnaOid) || rUsers.getSubAccIdOid().equals(rhnvOid)) {
								// Rehin Teminattaki kaydin Alt Hesabi
								// gerekiyor.
								SP spSendParams = new SP();
								spSendParams.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
								spSendParams.put("PL_LIST_OID", rUsers.getPlListOid());
								SP spGetParams = ServiceExecuter.execute(spSendParams);
								if (spGetParams.existsKey("RCV_SUBACCOUNT")) {
									if (spGetParams.getAsString("RCV_SUBACCOUNT").equals(rhnaOid)
											|| spGetParams.getAsString("RCV_SUBACCOUNT").equals(rhnvOid)) {
										RightUsingUtil.insertNewPlEntry(rUsers.getPlListOid(), "TEMETTU MAHSUP", messageOid, new BigDecimal("1"),
												KSPConstants.MKK_BATCH_USER, rUsers.getIsinMicOid(), rUsers.getAddDefOid(), rUsers.getRuBalance());
										// Rehin Teminat Giris Bildirim Dis
										// Servisi cagirildi
									}
								}
							}
							// Haciz girişi yapılıyor
							else if (rUsers.getSubAccIdOid().equals(haczOid) && rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0)
								RightUsingUtil.insertNewHcTransaction(rUsers.getPlListOid(), rUsers.getIsinMicOid(), rUsers.getAddDefOid(),
										"MAHSUP KULLANIM", rUsers.getRuBalance(), ruInfo.getIsinMicOid(), instObjID.getAsString("MKK_INST_OID"));
						}

						rUsers.setRuProcessDate(new MKKDateTime(true).toDateString());
						rUsers.setOpStat(RightUsingConstants.R_USER_IS_OK);
						session.update(rUsers);
						session.flush();
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static void default_validator(SP inSp) throws KSPException {
	}
}