package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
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

/**
 * Bedelli arttırım periyodik işlemleri
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class HK22 {

	/**
	 * <b>Servis adi: </b>MKK_HK_22_PROCESS <br>
	 * <b>Amac: </b> Hak Kullanım sahipleri listesinde işlenme zamanı gelmiş
	 * olan (kayıt tarihinde kapalı paylar, işlem tarihinde açık paylar)
	 * kayıtları bulup refNo bazında paralel işlenecek şekilde dağıtır. <br>
	 * Bu periyodik işlemin temel görevi Hak Kullanım RefNo bazında paralelleşme
	 * işlemini yapmaktır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK22 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_22_PROCESS)
	public SP processRuWPUsers(SP spIn) throws KSPException {

		Session session = null;
		MKKDateTime today = new MKKDateTime(true);

		try {
			if (spIn.existsKey("DATE"))
				today = new MKKDateTime(spIn.getAsString("DATE"));

			SP messageSp = null;
			String messageOid = null;

			if (!spIn.existsKey("MESSAGE_OID")) { // mesaj ID si yoksa mesaj
													// kaydı oluştur
				messageSp = RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK22_BATCH, "", KSPConstants.MKK_BATCH_USER,
						KSPConstants.MKK_CODE, KSPConstants.BATCH_MSG_TYPE, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL));
				messageOid = messageSp.getAsString("MESSAGE_OID");
			}
			else { // mesaj ID si varsa mesaj kaydı oluşturma(periyodik işlem:
					// zaten mesaj kaydı var) ve bunu kullan
				messageOid = spIn.getAsString("MESSAGE_OID");
			}

			session = HibernateUtil.getSession();

			// Hak Kullanım Sahipleri listesinde (SEC_RIGHT_USERS tablosunda)
			// bulunan kayıtlar arasından, kayıt tarihi ya da
			// işlem tarihi güncel tarihe eşit olan kayıtların hangi Hak
			// Kullanım işlemine ait olduğu
			// (rUsers.ruRefOid = SE_RIGHT_USERS.RU_INFOS_OID =
			// SEC_RU_INFOS.OBJID) bulunuyor
			Query balanceControlQuery = session.createQuery(
					"select distinct ruinfo.objid from RightUsers rUsers, RightUsingInfo ruinfo where ruinfo.objid = rUsers.ruRefOid and (ruinfo.capIncDate=to_date(:today, 'yyyymmdd') or ruinfo.transDate=to_date(:today, 'yyyymmdd')) and (rUsers.opType=:opType or rUsers.opType=:opType1 or rUsers.opType=:opType2) and rUsers.opStat=:opStat");
			balanceControlQuery.setParameter("today", today.toString());
			balanceControlQuery.setParameter("opType", KSPConstants.RU_OPCODE_BEDELLI);
			balanceControlQuery.setParameter("opType1", KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_ALACAK);
			balanceControlQuery.setParameter("opType2", KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC);
			balanceControlQuery.setParameter("opStat", RightUsingConstants.GIRIS);

			List list = balanceControlQuery.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); ++i) {
				String ruInfoObjId = (String) list.get(i);
				RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruInfoObjId);

				SP wpInfoSp = new SP();
				wpInfoSp.put("RU_REF_OID", ruInfo.getObjid());
				// normal şartlarda tarih olarak sadece güncel tarih alınacak.
				// ancak gerekli görülmesi halinde güncel tarih haricinde bir
				// tarih için de hak kullanım işlemi çalıştırılabilecek.
				// bu durumda TODAY key'i çalışacak olan işlemlere geçirilip
				// belirtilen tarih için işlemin çalışması sağlanacaktır.
				wpInfoSp.put("TODAY", today.toString());
				wpInfoSp.put("MESSAGE_OID", messageOid);
				wpInfoSp.setServiceName(MksServiceEnum.SERVICE_HK_HK22_PROCESS_ONE_RU_INFO);
				ServiceExecuter.executeBatchInQueue(wpInfoSp, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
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
	 * <b>Servis adi: </b>SERVICE_HK_HK22_PROCESS_ONE_RU_INFO <br>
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
	 * <b>Spect: </b>Hak Kullanımları HK22 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK22_PROCESS_ONE_RU_INFO)
	public SP processOneRuInfoForWP(SP spIn) throws KSPException {
		int index = 0;

		Session session = null;
		Iterator iter = null;

		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		try {
			String ruRefOid = spIn.getAsString("RU_REF_OID");
			String messageOid = spIn.getAsString("MESSAGE_OID");

			session = HibernateUtil.getSession();

			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruRefOid);

			String ihrMbrId = null;
			SP ihrMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (ihrMbrIdSP.existsKey("MBR_ID"))
				ihrMbrId = ihrMbrIdSP.getAsString("MBR_ID");

			String accOid = RightUsingUtil.getAccountOidByClass(ihrMbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);

			Query addDefQuery = session.createQuery(
					"select distinct rUsers.addDefOid from RightUsers rUsers, RightUsingInfo ruinfo where ruinfo.objid = rUsers.ruRefOid and (ruinfo.transDate=to_date(:today, 'yyyymmdd') or ruinfo.capIncDate=to_date(:today, 'yyyymmdd')) and (rUsers.opType=:opType1 or rUsers.opType=:opType2 or rUsers.opType=:opType3) and rUsers.opStat=:opStat and ruinfo.objid=:ruRefOid");
			addDefQuery.setParameter("today", today.toString());
			addDefQuery.setParameter("opType1", KSPConstants.RU_OPCODE_BEDELLI);
			addDefQuery.setParameter("opType2", KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_ALACAK);
			addDefQuery.setParameter("opType3", KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC);
			addDefQuery.setParameter("opStat", RightUsingConstants.GIRIS);
			addDefQuery.setParameter("ruRefOid", ruRefOid);

			iter = addDefQuery.iterate();
			SP addDefOpenCloseSp = new SP();
			while (iter.hasNext()) {
				String addDefOid = iter.next().toString();
				addDefOpenCloseSp.put(addDefOid, RightUsingUtil.getAddDefOpenFlagFromOid(addDefOid));
			}

			Query<?> query = session.createQuery(
					"select rUsers from RightUsers rUsers, RightUsingInfo ruinfo where ruinfo.objid = rUsers.ruRefOid and (ruinfo.transDate=to_date(:today, 'yyyymmdd') or ruinfo.capIncDate=to_date(:today, 'yyyymmdd')) and (rUsers.opType=:opType1 or rUsers.opType=:opType2 or rUsers.opType=:opType3) and rUsers.opStat=:opStat and ruinfo.objid=:ruRefOid order by rUsers.accIdOid");
			query.setParameter("today", today.toString());
			query.setParameter("opType1", KSPConstants.RU_OPCODE_BEDELLI);
			query.setParameter("opType2", KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_ALACAK);
			query.setParameter("opType3", KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC);
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			query.setParameter("ruRefOid", ruRefOid);

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageSize", "1000").getKeyValue());

			List rUserList = query.list();

			if (!(rUserList.size() / Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageCount", "30").getKeyValue()) > Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageSize", "1000").getKeyValue()))) {
				packageSize = rUserList.size() / Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HKBatchPackageCount", "30").getKeyValue());
			}
			SP spSendPackage = new SP();
			int packageIndex = 0;
			int packageNumber = 0;

			String addDefOidOfX = RightUsingUtil.getAddDefOid(RightUsingConstants.RIGHT_USING_ADD_DEF);
			String instId = RightUsingUtil.getTalimatID();
			for (int i = 0; i < rUserList.size(); i++) {
				RightUsers rUsers = (RightUsers) rUserList.get(i);
				if (!rUsers.getOpStat().equals(RightUsingConstants.GIRIS))
					continue;

				spSendPackage.put("PACKAGE", packageIndex, "R_USERS_OID", rUsers.getObjid());
				spSendPackage.put("PACKAGE", packageIndex, "INST_SEQ_NO", i + 1);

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
					spSendPackage.put("TODAY", today.toString());
					spSendPackage.put("OPEN_CLOSE_SP", addDefOpenCloseSp);
					spSendPackage.put("ACC_OID", accOid);
					spSendPackage.put("MESSAGE_OID", messageOid);
					spSendPackage.put("X_OID", addDefOidOfX);
					spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK22_PROCESS_PACKAGE);
					ServiceExecuter.executeBatchInQueue(spSendPackage, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
					spSendPackage.clear();
					packageIndex = 0;
				}
			}

			if (!spSendPackage.isEmpty()) {
				spSendPackage.put("PACKAGE_NUMBER", ++packageNumber);
				spSendPackage.put("INST_ID", instId);
				spSendPackage.put("RU_INFOS_OID", ruInfo.getObjid());
				spSendPackage.put("TODAY", today.toString());
				spSendPackage.put("OPEN_CLOSE_SP", addDefOpenCloseSp);
				spSendPackage.put("ACC_OID", accOid);
				spSendPackage.put("MESSAGE_OID", messageOid);
				spSendPackage.put("X_OID", addDefOidOfX);
				spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK22_PROCESS_PACKAGE);
				ServiceExecuter.executeBatchInQueue(spSendPackage, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_HK22_PROCESS_PACKAGE <br>
	 * <b>Amac: </b> Hak Kullanım Sahiplerinin işlenmesi sırasında oluşturulan
	 * paketleri alır Bu paketlerin işlenmesini sağlar. <br>
	 * <b>Spect: </b>Hak Kullanımları HK22 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK22_PROCESS_PACKAGE)
	public SP processOneRuInfoPackageForWP(SP spIn) throws KSPException {

		Session session = null;
		String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);// spIn.getAsString("SERB_OID");
		String rhnaOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);// spIn.getAsString("RHNA_OID");
		String rhnvOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);// spIn.getAsString("RHNV_OID");
		String haczOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.HACZ);// spIn.getAsString("HACZ_OID");
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		SP addDefOpenCloseSp = spIn.get("OPEN_CLOSE_SP").toSP();
		String messageOid = spIn.getAsString("MESSAGE_OID");

		try {
			session = HibernateUtil.getSession();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, spIn.getAsString("RU_INFOS_OID"));

			for (int index = 0; index < spIn.getSize("PACKAGE"); index++) {

				RightUsers rUsers = session.get(RightUsers.class, spIn.getAsString("PACKAGE", index, "R_USERS_OID"));// (RightUsers)rUserList.get(index);//(RightUsers)row[0];

				// Bakiye, Haciz, Rehin ve Genel Kurul tablolarından bakiye 0
				// geldiyse
				// ya da Mahsup işlemi sırasında bakiye sıfırlandıysa o kaydı
				// işleme alma
				// Periyodik işlemler tekrar çalıştırılır ise bu hesapları
				// tekrar tekrar işlemeye çalışmasın.
				// Hak Kullanım Bakiyesi 0 olanların durum kodunu, hiçbir işlem
				// yapmadan OK olarak değiştir.
				if (rUsers.getRuBalance().compareTo(new BigDecimal("0")) == 0) {
					rUsers.setOpStat(RightUsingConstants.R_USER_IS_OK);
					session.update(rUsers);
					session.flush();
					HibernateUtil.evict(rUsers);
					continue;
				}

				// Periyodik işlemlerin elle çalıştırılması gerekli olur ve iki
				// kişi aynı anda çalıştırır ise
				// aynı kaydın iki defa işlenmesi engellenecek.
				if (!rUsers.getOpStat().equals(RightUsingConstants.GIRIS)) {
					HibernateUtil.evict(rUsers);
					continue;// throw new
								// KSPException(ErrorConstants.M080_errorCode,"Emrin
								// durumu başka bir kullanıcı tarafından
								// değiştirildi.");
				}

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(rUsers);
					session.refresh(rUsers);
				}
				catch (HibernateException e) {
					continue;// throw new
								// KSPException(ErrorConstants.M080_errorCode,"Emrin
								// durumu başka bir kullanıcı tarafından
								// değiştirildi.");
				}

				if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(),
						addDefOpenCloseSp.getAsString(rUsers.getAddDefOid()))) {
					SP SpInstOid = null;
					if (rUsers.getOpType().equals(KSPConstants.RU_OPCODE_BEDELLI)) {
						// Hak kullanim Ruchan Kiymet Giris Talimati yaratilir
						SpInstOid = RightUsingUtil.createAndExecuteInstruction(today.toString(),
								"",
								rUsers.getMbrIdOid(),
								"",
								rUsers.getAccIdOid(),
								serbOid,
								rUsers.getSubAccIdOid(),
								rUsers.getIsinMicOid(),
								rUsers.getAddDefOid(),
								rUsers.getRuBalance(),
								KSPConstants.HAK_KULLANIM_RUCHAN_KIYMET_GIRIS_TALIMATI,
								messageOid,
								"1");

						// PRT-12666
						rUsers.setRelatedInstId(SpInstOid.get("MKK_INST_ID").toBigDecimal());

						// Ilgili Talimat ID'si (RT_LIST_OID'si) bos veya 0
						// degil ve alan yatirimci alt hesabi Rehin Alinan veya
						// Rehin Verilen ise
						// Rehin Teminat Giris Bildirim dis servisi cagrilarak
						// kiymetlerin Rehin/Teminat'a girisi yapilir.
						if (rUsers.getPlListOid() != null && !rUsers.getPlListOid().equals("")) {
							if (rUsers.getSubAccIdOid().equals(rhnaOid) || rUsers.getSubAccIdOid().equals(rhnvOid)) {
								// Rehin Teminattaki kaydin Alt Hesabi
								// gerekiyor.
								SP spSendParams = new SP();
								spSendParams.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);// "MKK_RT_FIND_LIST_INFORMATION_BY_OID");
								spSendParams.put("PL_LIST_OID", rUsers.getPlListOid());
								SP spGetParams = ServiceExecuter.execute(spSendParams);

								if (spGetParams.existsKey("RCV_SUBACCOUNT")) {

									RightUsingUtil.insertNewPlEntry(rUsers.getPlListOid(),
											"BEDELLI",
											messageOid,
											new BigDecimal("1"),
											KSPConstants.MKK_BATCH_USER,
											rUsers.getIsinMicOid(),
											rUsers.getAddDefOid(),
											rUsers.getRuBalance());

									// Rehin Teminat Giris Bildirim Dis Servisi
									// cagirildi
								}
							}
							// Haciz girişi yapılıyor
							else if (rUsers.getSubAccIdOid().equals(haczOid))
								RightUsingUtil.insertNewHcTransaction(rUsers.getPlListOid(), rUsers.getIsinMicOid(), rUsers.getAddDefOid(),
										"BEDELLI HAK KULLANIM", rUsers.getRuBalance(), ruInfo.getIsinMicOid(), SpInstOid.getAsString("MKK_INST_OID"));
						}
					}
					// Durumu, Bedelli Temerrut Borc ve ilgili
					// talimat ID<>0 ise farkli talimat olusturulur.
					if (rUsers.getOpType().equals(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC)
							&& rUsers.getBalanceOid() != null && !rUsers.getBalanceOid().equals("") && !rUsers.getBalanceOid().equals("0")) {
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
					HibernateUtil.evict(rUsers);
				}
			}
			session.flush();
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