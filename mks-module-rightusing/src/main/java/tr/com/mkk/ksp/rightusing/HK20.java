package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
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
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * Bedelsiz arttırım periyodik işlemleri
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class HK20 {

	/**
	 * <b>Servis adi: </b>MKK_HK_20_PROCESS <br>
	 * <b>Amac: </b> Hak Kullanım sahipleri listesinde işlenme zamanı gelmiş
	 * olan (kayıt tarihinde kapalı paylar, işlem tarihinde açık paylar)
	 * kayıtları bulup refNo bazında paralel işlenecek şekilde dağıtır. <br>
	 * Bu periyodik işlemin temel görevi Hak Kullanım RefNo bazında paralelleşme
	 * işlemini yapmaktır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK20 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_20_PROCESS)
	public SP processRuWOPUsers(SP spIn) throws KSPException {
		SP spOut = new SP();

		MKKDateTime today = new MKKDateTime(true);
		Session session = null;
		try {
			if (!spIn.existsKey("MESSAGE_OID"))
				spIn.putAll(RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK20_BATCH, "", KSPConstants.MKK_BATCH_USER,
						KSPConstants.MKK_CODE, KSPConstants.BATCH_MSG_TYPE, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL)));

			session = HibernateUtil.getSession();

			String addDefOidOfX = RightUsingUtil.getAddDefOid(RightUsingConstants.RIGHT_USING_ADD_DEF);

			if (spIn.existsKey("DATE"))
				today = new MKKDateTime(spIn.getAsString("DATE"));

			Query balanceControlQuery = session.createQuery(
					"select distinct ruinfo.objid from RightUsers rUsers, RightUsingInfo ruinfo where ruinfo.objid = rUsers.ruRefOid and (ruinfo.capIncDate=to_date(:today, 'yyyymmdd') or ruinfo.transDate=to_date(:today, 'yyyymmdd')) and (rUsers.opType=:opType or rUsers.opType=:opType2 or rUsers.opType=:opType3) and rUsers.opStat=:opStat");
			balanceControlQuery.setParameter("today", today.toString());
			balanceControlQuery.setParameter("opType", KSPConstants.RU_OPCODE_BEDELSIZ);
			balanceControlQuery.setParameter("opType2", KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_ALACAK);
			balanceControlQuery.setParameter("opType3", KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_BORC);
			balanceControlQuery.setParameter("opStat", RightUsingConstants.GIRIS);

			List list = balanceControlQuery.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {
				String ruInfoObjId = list.get(i).toString();

				SP ruInfoSp = new SP();
				ruInfoSp.put("RU_INFOS_OID", ruInfoObjId);
				ruInfoSp.put("X_OID", addDefOidOfX);
				ruInfoSp.put("TODAY", today.toString());
				ruInfoSp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				ruInfoSp.put("BYPASS_HKIZC_HKIZG", spIn.existsAndNotBlank("BYPASS_HKIZC_HKIZG") ? spIn.getAsString("BYPASS_HKIZC_HKIZG") : "0");
				ruInfoSp.setServiceName(MksServiceEnum.SERVICE_HK_HK20_PROCESS_ONE_RU_INFO);
				ServiceExecuter.executeBatchInQueue(ruInfoSp, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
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
	 * <b>Servis adi: </b>SERVICE_HK_HK20_PROCESS_RU_INFO <br>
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
	 * <b>Spect: </b>Hak Kullanımları HK20 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK20_PROCESS_ONE_RU_INFO, queueName = "RIGHT_USING_QUEUE")
	public SP processOneRuInfoForWop(SP spIn) throws KSPException {
		Session session = null;
		String ruRefNo = "";
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		try {
			String addDefOidOfX = spIn.getAsString("X_OID");
			String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String ruInfoObjId = spIn.getAsString("RU_INFOS_OID");
			String messageOid = spIn.getAsString("MESSAGE_OID");

			session = HibernateUtil.getSession();

			Query balanceQuery = session.createQuery(
					"select sum(rUsers.ruBalance) from RightUsers rUsers where rUsers.ruRefOid = :ruRefOid and rUsers.opType=:opType and rUsers.opStat=:opStat");
			balanceQuery.setParameter("ruRefOid", ruInfoObjId);
			balanceQuery.setParameter("opType", KSPConstants.RU_OPCODE_BEDELSIZ);
			balanceQuery.setParameter("opStat", RightUsingConstants.GIRIS);
			List balanceList = balanceQuery.list();
			BigDecimal requiredBalance = new BigDecimal("0");
			if (balanceList.size() > 0)
				if (balanceList.get(0) != null)
					requiredBalance = (BigDecimal) balanceList.get(0);

			SP openCloseSp = new SP();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruInfoObjId);
			ruRefNo = ruInfo.getRefNo();
			Query<?> query = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid = :ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			List wopList = query.list();
			RuInfoWOPrice ruwop = (RuInfoWOPrice) wopList.get(0);

			String accOid = RightUsingUtil.getAccountOidByClassAndMbrOid(ruInfo.getMbrIdOid(), KSPConstants.IHRACCI_HAVUZ_HESABI);

			if (spIn.existsAndNotBlank("BYPASS_HKIZC_HKIZG") && !spIn.getAsString("BYPASS_HKIZC_HKIZG").equals("1")) {
				SP accSp = RightUsingUtil.getAccountBalance(accOid, serbOid, ruInfo.getAddDefOid(), ruwop.getRuIsinMicOid());
				BigDecimal mevcutBakiye = accSp.existsKey("BALANCE") ? accSp.get("BALANCE").toBigDecimal() : new BigDecimal("0");
				if (mevcutBakiye.compareTo(requiredBalance) < 0)
					throw new KSPException(ErrorConstants.B017_errorCode, ruInfo.getRefNo().toString()
							+ " Referans numaralı Hak Kullandırımı gerçekleştiren üyenin havuz bakiyesinde arttırım için gerekli miktarda bakiye bulunmamaktadır");
			}

			Query balanceControlQuery = session.createQuery("select rUsers.addDefOid, sum(rUsers.ruBalance) " +
					"from RightUsers rUsers, RightUsingInfo ruinfo " +
					"where rUsers.ruRefOid = ruinfo.objid " +
					"and (ruinfo.capIncDate=to_date(:today, 'yyyymmdd') or ruinfo.transDate=to_date(:today, 'yyyymmdd')) " +
					"and (rUsers.opType=:opType) " +
					"and rUsers.opStat=:opStat and rUsers.ruRefOid=:ruRefOid " +
					"group by rUsers.addDefOid");

			balanceControlQuery.setParameter("today", today.toString());
			balanceControlQuery.setParameter("opType", KSPConstants.RU_OPCODE_BEDELSIZ);
			balanceControlQuery.setParameter("opStat", RightUsingConstants.GIRIS);
			balanceControlQuery.setParameter("ruRefOid", ruInfoObjId);

			List trackList = balanceControlQuery.list();
			for (int l = 0; l < trackList.size(); l++) {
				Object[] row = (Object[]) trackList.get(l);

				BigDecimal balance = new BigDecimal(row[1].toString());
				String ocFlag = RightUsingUtil.getAddDefOpenFlagFromOid(row[0].toString());

				if (spIn.existsAndNotBlank("BYPASS_HKIZC_HKIZG") && !spIn.getAsString("BYPASS_HKIZC_HKIZG").equals("1")) {
					if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), ocFlag)) {
						if (balance.compareTo(new BigDecimal("0")) > 0) {
							RightUsingUtil.createTrackInstructions(today.toString(), ruInfo.getMbrIdOid(), accOid, serbOid, ruwop.getRuIsinMicOid(),
									row[0].toString(), addDefOidOfX, balance, messageOid, "1", KSPConstants.BAKIYE_HAZIR);
						}
					}
				}
				openCloseSp.put(row[0].toString(), ocFlag);
			}

			query = session
					.createQuery("select rUsers.opStat, rUsers.objid, rUsers.ruBalance, rUsers.accIdOid, rUsers.subAccIdOid, rUsers.addDefOid " +
							"from RightUsers rUsers, RightUsingInfo ruinfo " +
							"where rUsers.ruRefOid = ruinfo.objid " +
							"and (ruinfo.transDate=to_date(:today, 'yyyymmdd') or ruinfo.capIncDate=to_date(:today, 'yyyymmdd')) " +
							"and (rUsers.opType=:opType1 or rUsers.opType=:opType2 or rUsers.opType=:opType3) " +
							"and rUsers.opStat=:opStat " +
							"and rUsers.ruRefOid =:ruRefOid " +
							"order by rUsers.accIdOid, rUsers.subAccIdOid, rUsers.addDefOid");

			query.setParameter("today", today.toString());
			query.setParameter("opType1", KSPConstants.RU_OPCODE_BEDELSIZ);
			query.setParameter("opType2", KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_ALACAK);
			query.setParameter("opType3", KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_BORC);
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			query.setParameter("ruRefOid", ruInfoObjId);

			List rUserList = query.list();
			String instId = RightUsingUtil.getTalimatID();

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageSize", "1000").getKeyValue());

			if (!(rUserList.size() / Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageCount", "30").getKeyValue()) > Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageSize", "1000").getKeyValue()))) {
				packageSize = rUserList.size() / Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageCount", "30").getKeyValue());
			}

			SP spSendPackage = new SP();
			BigDecimal totalAmount = new BigDecimal("0");
			int packageIndex = 0;
			int packageNumber = 0;

			int recordCount = 0;

			for (int index = 0; index < rUserList.size(); index++) {
				Object[] rUsersRow = (Object[]) rUserList.get(index);// (RightUsers)row[0];

				// Periyodik işlemlerin elle çalıştırılması gerekli olur ve iki
				// kişi aynı anda çalıştırır ise
				// aynı kaydı iki defa işlenmesi engellenecek.
				if (!rUsersRow[0].equals(RightUsingConstants.GIRIS))
					continue;

				spSendPackage.put("PACKAGE", packageIndex, "R_USERS_OID", rUsersRow[1].toString());
				spSendPackage.put("PACKAGE", packageIndex, "INST_SEQ_NO", index);
				totalAmount = totalAmount.add(new BigDecimal(rUsersRow[2].toString()));

				packageIndex++;
				if (packageIndex >= packageSize) {
					{
						// Eğer paket boyutu 1 olacak ise
						// aşağıdaki kontrolün yapılmaması gerekiyor. bu sayede
						// hatalı bir kayıt sözkonusu olursa sadece hatalı kayıt
						// kalıncaya kadar işleme devam edilebilir.
						if (packageSize > 1 && index < rUserList.size() - 1) {
							Object[] rUsers1Row = (Object[]) rUserList.get(index + 1);
							// İşlenen kayıt son kayıt değil ise ve
							// Mevcut kaydın ve bir sonraki kaydın accOid'leri,
							// subAccOid'leri ve addDefOid'leri aynı ise
							// bakiye tablosuna lock koyma esnasında hata
							// almamak için
							// aynı hesap ile ilgili kayıtların aynı pakette
							// olmasına özen gösterilmeli
							if (rUsers1Row[3].equals(rUsersRow[3]) &&
									rUsers1Row[4].equals(rUsersRow[4]) &&
									rUsers1Row[5].equals(rUsersRow[5])) {
								continue;
							}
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
					spSendPackage.put("RU_WOP_OID", ruwop.getObjid());
					spSendPackage.put("X_OID", addDefOidOfX);
					spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK20_PROCESS_PACKAGE);
					ServiceExecuter.executeBatchInQueue(spSendPackage, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
					recordCount += spSendPackage.getSize("PACKAGE");
					MkkLogger.log(MkkLevel.INFO, "ruRefNo = " + ruRefNo + " ruInfosOid = " + ruInfoObjId + " HK20 de islenen kayit sayisi = "
							+ recordCount + " sessionEntitiyCount: " + session.getStatistics().getEntityCount());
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
				spSendPackage.put("RU_WOP_OID", ruwop.getObjid());
				spSendPackage.put("X_OID", addDefOidOfX);
				spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK20_PROCESS_PACKAGE);
				ServiceExecuter.executeBatchInQueue(spSendPackage, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
				recordCount += spSendPackage.getSize("PACKAGE");
				spSendPackage.clear();
				packageIndex = 0;
			}
			MkkLogger.log(MkkLevel.INFO,
					"ruRefNo = " + ruRefNo + " ruInfosOid = " + ruInfoObjId + " HK20de islenecek olan kayit sayisi = " + recordCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_HK20_PROCESS_PACKAGE <br>
	 * <b>Amac: </b> Hak Kullanım Sahiplerinin işlenmesi sırasında oluşturulan
	 * paketleri alır Bu paketlerin işlenmesini sağlar. Bu işlemler sırasında
	 * işlenecek olan kayıtlar için gerekli olan iz kaydını oluşturur IHRACH
	 * hesabından bakiye düşer ve ilgili hesaba bakiye aktarımı yapılır. Bu
	 * işlemlerde performansın artırılması açısından değişiklikler yapıldı
	 * İşlenecek olan Hak Kullanım sahiplerinin toplam bakiyesi için bir defa iz
	 * kaydı oluşturuluyor. İhraçcı Havuz Hesabının bakiyesi bir defa
	 * azaltılıyor. Her işlem için teker teker azaltılmıyor. bu sayede bakiye
	 * update işlemi sırasında lock hatası almaktan kurtluyor. Talimat
	 * işlemleri: OK durum kodu ile talimat oluşturuluyor. Alan hesabın bakiyesi
	 * update ediliyor. Gönderen hesap IHRACH olduğu ve IHRACH hesabının
	 * bakiyesi toplu halde azaltıldığı için tekrar azaltmaya gerek
	 * olmayacaktır. Aynı kaydın iki defa işlenmesini engellemek için, herbir
	 * kayıt işlenmeden önce durum kodu kontrol ediliyor. Eğer durum kodu giriş
	 * ise kayıt lock'lanıyor. Bu sayede aynı kaydın, farklı paketlerde aynı
	 * anda işlenmesi durumu ortadan kaldırılıyor. <br>
	 * <b>Spect: </b>Hak Kullanımları HK20 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK20_PROCESS_PACKAGE, queueName = "RIGHT_USING_QUEUE")
	public SP processOneRuInfoPackageForWop(SP spIn) throws KSPException {
		Session session = null;
		String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);
		String rhnaOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
		String rhnvOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);
		String haczOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.HACZ);
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		try {
			session = HibernateUtil.getSession();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, spIn.getAsString("RU_INFOS_OID"));
			SP openCloseSp = spIn.get("OPEN_CLOSE_SP").toSP();
			String accOid = spIn.getAsString("ACC_OID");
			String messageOid = spIn.getAsString("MESSAGE_OID");
			RuInfoWOPrice ruwop = session.get(RuInfoWOPrice.class, spIn.getAsString("RU_WOP_OID"));
			HibernateUtil.evict(ruwop);

			for (int index = 0; index < spIn.getSize("PACKAGE"); index++) {
				RightUsers rUsers = session.get(RightUsers.class, spIn.getAsString("PACKAGE", index, "R_USERS_OID"));

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(rUsers);
					session.refresh(rUsers);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Kaydın durumu başka bir kullanıcı tarafından güncellendi.");
				}

				// Periyodik işlemlerin elle çalıştırılması gerekli olur ve iki
				// kişi aynı anda çalıştırır ise
				// aynı kaydı iki defa işlenmesi engellenecek.
				if (!rUsers.getOpStat().equals(RightUsingConstants.GIRIS))
					throw new KSPException("Kayıt giriş durumunda olmalıdır.");

				if (rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0) {
					if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(),
							openCloseSp.getAsString(rUsers.getAddDefOid()))) {
						if (rUsers.getOpType().equals(KSPConstants.RU_OPCODE_BEDELSIZ)) {
							SP SpInstOid = null;
							if (rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0) {

								SpInstOid = RightUsingUtil.createInstruction(today.toString(),
										ruInfo.getMbrIdOid(),
										rUsers.getMbrIdOid(),
										accOid,
										rUsers.getAccIdOid(),
										serbOid,
										rUsers.getSubAccIdOid(),
										rUsers.getIsinMicOid(),
										rUsers.getAddDefOid(),
										rUsers.getRuBalance(),
										KSPConstants.BEDELSIZ_HAK_KULLANIM_AKTARIM_TALIMATI,
										messageOid,
										"1",
										KSPConstants.BEKLEYEN,
										RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);

								// PRT-12666
								rUsers.setRelatedInstId(SpInstOid.get("MKK_INST_ID").toBigDecimal());
							}

							// Ilgili Talimat ID'si (RT_LIST_OID'si) bos veya 0
							// degil ve alan yatirimci alt hesabi Rehin Alinan
							// veya Rehin Verilen ise
							// Rehin Teminat Giris Bildirim dis servisi
							// cagrilarak kiymetlerin Rehin/Teminat'a girisi
							// yapilir.
							if (rUsers.getPlListOid() != null && !rUsers.getPlListOid().equals("")
									&& rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0) {
								if (rUsers.getSubAccIdOid().equals(rhnaOid) || rUsers.getSubAccIdOid().equals(rhnvOid)) {
									// Rehin Teminattaki kaydin Alt Hesabi
									// gerekiyor.
									SP spSendParams = new SP();
									spSendParams.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);// "MKK_RT_FIND_LIST_INFORMATION_BY_OID");
									spSendParams.put("PL_LIST_OID", rUsers.getPlListOid());
									SP spGetParams = ServiceExecuter.execute(spSendParams);
									if (spGetParams.existsKey("RCV_SUBACCOUNT")) {
										if (spGetParams.getAsString("RCV_SUBACCOUNT").equals(rhnaOid)
												|| spGetParams.getAsString("RCV_SUBACCOUNT").equals(rhnvOid)) {
											// Rehin Teminat Giris Bildirim Dis
											// Servisi cagirildi
											RightUsingUtil.insertNewPlEntry(rUsers.getPlListOid(),
													"BEDELSIZ",
													messageOid,
													new BigDecimal("1"),
													KSPConstants.MKK_BATCH_USER,
													ruwop.getRuIsinMicOid(),
													rUsers.getAddDefOid(),
													rUsers.getRuBalance());
										}
									}
								}
								// Haciz girişi yapılıyor
								else if (rUsers.getSubAccIdOid().equals(haczOid) && rUsers.getRuBalance().compareTo(new BigDecimal(0)) > 0)
									RightUsingUtil.insertNewHcTransaction(rUsers.getPlListOid(), rUsers.getIsinMicOid(), rUsers.getAddDefOid(),
											"BEDELSIZ HAK KULLANIM", rUsers.getRuBalance(), ruInfo.getIsinMicOid(),
											SpInstOid.getAsString("MKK_INST_OID"));
							}
						}
						else if (rUsers.getOpType().equals(KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_BORC)
								&& rUsers.getBalanceOid() != null && !rUsers.getBalanceOid().equals("") && !rUsers.getBalanceOid().equals("0")) {
							// Durumu, Bedelsiz Temerrut Borc ve ilgili
							// talimat ID<>0 ise farkli talimat olusturulur.

							SP spSendParams = new SP();
							spSendParams.setServiceName(MksServiceEnum.SDD_SET_INV_SEC_DEFAULTS);
							spSendParams.put("ISIN_MIC_OID", rUsers.getIsinMicOid());
							spSendParams.put("OBJID", rUsers.getPlListOid());
							spSendParams.put("BALANCE", rUsers.getRuBalance());
							SP spTemerrut = ServiceExecuter.execute(spSendParams);

							// PRT-12666
							String instOid = spTemerrut.getAsString("INST_OID");
							SP spInst = new SP();
							spInst.put("MKK_INST_OID", instOid);
							// instruction objid ile inst_id getiriliyor
							spInst.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_BY_OID);
							SP instDetails = ServiceExecuter.execute(spInst);
							rUsers.setRelatedInstId(instDetails.get("INST_ID").toBigDecimal());

						}

						rUsers.setRuProcessDate(new MKKDateTime(true).toDateString());
						rUsers.setOpStat(RightUsingConstants.R_USER_IS_OK);
						session.update(rUsers);
						session.flush();
					}
				}
				// PRT-12879 Raporlarda gorunmesi icin bakiyesi 0 olan kayitlar
				// OK olarak isaretleniyor.
				else if ((rUsers.getRuBalance().compareTo(new BigDecimal(0)) == 0) && (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(),
						ruInfo.getTransDate(), today.toString(), openCloseSp.getAsString(rUsers.getAddDefOid())))) {
					rUsers.setRuProcessDate(new MKKDateTime(true).toDateString());
					rUsers.setOpStat(RightUsingConstants.R_USER_IS_OK);
					session.update(rUsers);
					session.flush();
				}
				HibernateUtil.evict(rUsers);
			}

			HibernateUtil.evict(ruwop);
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