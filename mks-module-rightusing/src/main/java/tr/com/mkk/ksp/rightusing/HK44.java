package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuJointInfo;

/**
 * Sermaye azaltımı periyodik işlemlerini yapar
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class HK44 {

	/**
	 * <b>Servis adi: </b>MKK_HK_44_PROCESS <br>
	 * <b>Amac: </b> Hak Kullanım sahipleri listesinde işlenme zamanı gelmiş
	 * olan (kayıt tarihinde kapalı paylar, işlem tarihinde açık paylar)
	 * kayıtları bulup refNo bazında paralel işlenecek şekilde dağıtır. Bu
	 * periyodik işlemin temel görevi Hak Kullanım RefNo bazında paralelleşme
	 * işlemini yapmaktır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK44 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_44_PROCESS)
	public SP processRuCapDecreaseUsers(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		Iterator<?> iter = null;
		List<?> list = null;

		try {
			session = HibernateUtil.getSession();

			String addDefOidOfX = RightUsingUtil.getAddDefOid(RightUsingConstants.RIGHT_USING_ADD_DEF);
			MKKDateTime today;

			// Eger guncel tarih kayit tarihine esitse, ihracci uyeler ve
			// yatirimcilari icin islem yapilir
			if (spIn.existsKey("DATE"))
				today = new MKKDateTime(spIn.getAsString("DATE"));
			else
				today = new MKKDateTime(true);

			Query balanceControlQuery = session.createQuery(
					"select distinct ruinfo.objid from RightUsers rUsers, RightUsingInfo ruinfo where ruinfo.objid = rUsers.ruRefOid  and (ruinfo.capIncDate=to_date(:today, 'yyyymmdd') or ruinfo.transDate=to_date(:today, 'yyyymmdd')) and (rUsers.opType=:opType or rUsers.opType=:opType2 or rUsers.opType=:opType3 or rUsers.opType=:opType4) and rUsers.opStat=:opStat");
			balanceControlQuery.setParameter("today", today.toString());
			balanceControlQuery.setParameter("opType", KSPConstants.RU_OPCODE_AZALTIM);
			balanceControlQuery.setParameter("opType2", KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_BORC);
			balanceControlQuery.setParameter("opType3", KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_ALACAK);
			balanceControlQuery.setParameter("opType4", KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM);
			balanceControlQuery.setParameter("opStat", RightUsingConstants.GIRIS);

			list = balanceControlQuery.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); ++i) {
				RightUsingInfo ruInfo = session.get(RightUsingInfo.class, list.get(i).toString());

				Query<?> queryRu = session.createQuery("select rUsers from RightUsers rUsers where rUsers.ruRefOid=:ruInfoObjid ");
				queryRu.setParameter("ruInfoObjid", ruInfo.getObjid());
				RightUsers rUsers = (RightUsers) queryRu.list().get(0);

				boolean isOrtakliktanCikarma = rUsers.getOpType().equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM);

				String opType = "";

				if (isOrtakliktanCikarma) {
					opType = KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM;
				}
				else {
					opType = KSPConstants.RU_OPCODE_AZALTIM;
				}

				SP ruInfoSp = new SP();
				ruInfoSp.put("RU_INFOS_OID", ruInfo.getObjid());
				ruInfoSp.put("X_OID", addDefOidOfX);
				ruInfoSp.put("TODAY", today.toString());
				ruInfoSp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				ruInfoSp.put("OP_TYPE", opType);
				ruInfoSp.setServiceName(MksServiceEnum.SERVICE_HK_HK44_PROCESS_ONE_RU_INFO);
				ServiceExecuter.executeBatchInQueue(ruInfoSp, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);

				if (!isOrtakliktanCikarma) {
					String groupCodes = CacheUtil.getGeneralParamByKeyCode("HK44_GRUP_KONTROL", "").getKeyValue();
					String[] groupCodesList = groupCodes.split(";");
					String messageOid = spIn.getAsString("MESSAGE_OID");
					SP isinMicSP = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
					String accOid = RightUsingUtil.getAccountOidByClassAndMbrOid(ruInfo.getMbrIdOid(), KSPConstants.IHRACCI_HAVUZ_HESABI);
					String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);

					boolean groupCodeExists = false;
					for (int j = 0; j < groupCodesList.length; j++) {
						if (StringUtils.equals(groupCodesList[j], isinMicSP.getAsString("GROUP_CODE"))) {
							groupCodeExists = true;
							break;
						}
					}

					if (((StringUtils.equals(new MKKDateTime(true).toDateString(), ruInfo.getCapIncDate()) && groupCodeExists)
							|| (StringUtils.equals(new MKKDateTime(true).toDateString(), ruInfo.getTransDate()) && !groupCodeExists))) {

						Query<?> query = session.createQuery("select jointInfo from RuJointInfo jointInfo, Account acc " +
								"where jointInfo.accIdOid = acc.objid and jointInfo.ruInfo.refNo =:refNo and jointInfo.opStat=:opStat");
						query.setParameter("refNo", ruInfo.getRefNo());
						query.setParameter("opStat", RightUsingConstants.ONAY);

						if (query.list().size() > 0) {

							RuJointInfo jointInfo = (RuJointInfo) query.list().get(0);

							Query capDecQuery = session.createQuery("select capDec from RuInfoCapDecrease capDec where capDec.ruRefOid=:ruInfoObjid");
							capDecQuery.setParameter("ruInfoObjid", ruInfo.getObjid());
							RuInfoCapDecrease capDec = (RuInfoCapDecrease) capDecQuery.list().get(0);

							Query ruQuery = session
									.createQuery("select sum(ru.ruBalance) from RightUsers ru where ru.ruRefOid =:ruInfoObjid and ru.opType=:opType");
							ruQuery.setParameter("ruInfoObjid", ruInfo.getObjid());
							ruQuery.setParameter("opType", KSPConstants.RU_OPCODE_AZALTIM);
							BigDecimal diff = capDec.getCapDecAmount().subtract(new BigDecimal(ruQuery.list().get(0).toString()));

							if (diff.compareTo(new BigDecimal(0)) > 0) {

								SP instSP = RightUsingUtil.createInstruction(
										today.toString(),
										jointInfo.getMbrIdOid(), ruInfo.getMbrIdOid(),
										jointInfo.getAccIdOid(), accOid,
										serbOid, serbOid,
										ruInfo.getIsinMicOid(),
										jointInfo.getAddDefCodeOid(),
										diff,
										KSPConstants.SERMAYE_AZALTIM_NEDENIYLE_PAY_IPTAL_TALIMATI_HKIPH,
										messageOid, "1",
										KSPConstants.BEKLEYEN,
										RightUsingConstants.FARK_HKIPH_PRIORITY);

								RightUsingUtil.createInstruction(
										today.toString(),
										ruInfo.getMbrIdOid(), "",
										accOid, "",
										serbOid, serbOid,
										ruInfo.getIsinMicOid(),
										jointInfo.getAddDefCodeOid(),
										diff,
										KSPConstants.SERMAYE_AZALTIM_NEDENIYLE_PAY_IPTAL_TALIMATI_HKIPT,
										messageOid, "1",
										KSPConstants.BEKLEYEN,
										RightUsingConstants.FARK_HKIPT_PRIORITY);

								// aynı referans numarası ile bedelli de varsa
								// HKRKC talimatı yaratılır.

								Query ruWpQuery = session.createQuery("select ruiwp from RuInfoWithPrice ruiwp where ruiwp.ruRefOid=:ruRefOid");
								ruWpQuery.setParameter("ruRefOid", ruInfo.getObjid());
								List<?> wpList = ruWpQuery.list();
								if (wpList.size() > 0) {
									RuInfoWithPrice ruwp = (RuInfoWithPrice) wpList.get(0);
									RightUsingUtil.createInstruction(
											today.toString(),
											jointInfo.getMbrIdOid(), "",
											jointInfo.getAccIdOid(), "",
											serbOid, serbOid,
											ruwp.getRuRuchanIsinMicOid(),
											jointInfo.getAddDefCodeOid(),
											diff,
											KSPConstants.SERMAYE_AZALTIM_RUCHAN_PAY_IPTALI,
											messageOid,
											"1",
											KSPConstants.BEKLEYEN,
											RightUsingConstants.FARK_HKIPT_PRIORITY);
								}

								RightUsers ru = new RightUsers();
								ru.setAccIdOid(jointInfo.getAccIdOid());
								ru.setAddDefOid(jointInfo.getAddDefCodeOid());
								ru.setBalSubjectToRu(new BigDecimal(0));
								ru.setIsinMicOid(ruInfo.getIsinMicOid());
								ru.setMbrIdOid(jointInfo.getMbrIdOid());
								ru.setRuProcessDate(today.toString());
								ru.setOpStat(RightUsingConstants.R_USER_IS_OK);
								ru.setRelatedInstId(instSP.get("MKK_INST_ID").toBigDecimal());
								ru.setComissionDate(new MKKDateTime(true).toDateString());
								ru.setOpType(KSPConstants.RU_OPCODE_AZALTIM);
								ru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
								ru.setRuRefOid(ruInfo.getObjid());
								ru.setRuBalance(diff);
								ru.setRuCreatingDate(new MKKDateTime(true).toDateString());
								ru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								ru.setSubAccIdOid(serbOid);
								session.save(ru);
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
			HibernateUtil.closeIterator(iter);

		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_HK44_PROCESS_ONE_RU_INFO <br>
	 * <b>Amac: </b>Hak Kullanım RefNo bazında paralelleşen işlemlerin kendi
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
	 * yapılır ve paket sayısı artırılır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK44 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK44_PROCESS_ONE_RU_INFO)
	public SP processOneRuInfoForCapDec(SP spIn) throws KSPException {
		Session session = null;
		try {
			String addDefOidOfX = spIn.getAsString("X_OID");
			MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
			String ruInfoObjId = spIn.getAsString("RU_INFOS_OID");
			String messageOid = spIn.getAsString("MESSAGE_OID");
			String opType = spIn.getAsString("OP_TYPE");

			session = HibernateUtil.getSession();

			SP openCloseSp = new SP();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruInfoObjId);

			String accOid = RightUsingUtil.getAccountOidByClassAndMbrOid(ruInfo.getMbrIdOid(), KSPConstants.IHRACCI_HAVUZ_HESABI);

			Query balanceControlQuery = session.createQuery("select rUsers.addDefOid " +
					"from RightUsers rUsers, RightUsingInfo ruinfo " +
					"where ruinfo.objid = rUsers.ruRefOid " +
					"and (ruinfo.capIncDate=to_date(:today, 'yyyymmdd') or ruinfo.transDate=to_date(:today, 'yyyymmdd')) " + /// ?????
					"and (rUsers.opType=:opType) " +
					"and rUsers.opStat=:opStat and ruinfo.objid=:ruRefOid");

			balanceControlQuery.setParameter("today", today.toString());
			balanceControlQuery.setParameter("opType", opType);
			balanceControlQuery.setParameter("opStat", RightUsingConstants.GIRIS);
			balanceControlQuery.setParameter("ruRefOid", ruInfoObjId);

			List<?> trackList = balanceControlQuery.list();
			for (int l = 0; l < trackList.size(); l++) {
				openCloseSp.put(trackList.get(l).toString(), RightUsingUtil.getAddDefOpenFlagFromOid(trackList.get(l).toString()));
			}

			Query<?> query = session.createQuery("select rUsers from RightUsers rUsers, RightUsingInfo ruinfo " +
					"where ruinfo.objid = rUsers.ruRefOid " +
					"and (ruinfo.transDate=to_date(:today, 'yyyymmdd') or ruinfo.capIncDate=to_date(:today, 'yyyymmdd')) " +
					"and (rUsers.opType=:opType1 or rUsers.opType=:opType2 or rUsers.opType=:opType3 or rUsers.opType=:opType4) " +
					"and rUsers.opStat=:opStat " +
					"and ruinfo.objid =:ruRefOid " +
					"order by rUsers.accIdOid");

			query.setParameter("today", today.toString());
			query.setParameter("opType1", KSPConstants.RU_OPCODE_AZALTIM);
			query.setParameter("opType2", KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_BORC);
			query.setParameter("opType3", KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_ALACAK);
			query.setParameter("opType4", KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM);
			query.setParameter("opStat", RightUsingConstants.GIRIS);
			query.setParameter("ruRefOid", ruInfoObjId);

			List<?> rUserList = query.list();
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
				if (packageIndex >= packageSize) {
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
					spSendPackage.put("X_OID", addDefOidOfX);
					spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK44_PROCESS_PACKAGE);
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
				spSendPackage.put("X_OID", addDefOidOfX);
				spSendPackage.setServiceName(MksServiceEnum.SERVICE_HK_HK44_PROCESS_PACKAGE);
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
	 * <b>Servis adi: </b>SERVICE_HK_HK44_PROCESS_PACKAGE <br>
	 * <b>Amac: </b>Sermaye Azaltımından etkilenen yatırımcılarla ilgili
	 * işlemleri yapar. <br>
	 * <b>Spect: </b>Hak Kullanımları HK44 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK44_PROCESS_PACKAGE)
	public SP processOneRuInfoPackageForCapDec(SP spIn) throws KSPException {

		SP spOut = new SP();

		Session session = null;
		Iterator<?> it = null;

		try {
			session = HibernateUtil.getSession();
			String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			String rhnaOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
			String rhnvOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);
			String haczOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.HACZ);
			String tavbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.TAV);
			SP addDefBalanceSp = new SP();

			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, spIn.getAsString("RU_INFOS_OID"));
			MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
			SP openCloseSp = spIn.get("OPEN_CLOSE_SP").toSP();
			String accOid = spIn.getAsString("ACC_OID");
			String messageOid = spIn.getAsString("MESSAGE_OID");

			for (int index = 0; index < spIn.getSize("PACKAGE"); index++) {
				RightUsers rUsers = session.get(RightUsers.class, spIn.getAsString("PACKAGE", index, "R_USERS_OID"));

				// Periyodik işlemlerin elle çalıştırılması gerekli olur ve iki
				// kişi aynı anda çalıştırır ise aynı kaydı iki defa işlenmesi
				// engellenecek.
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
					if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(),
							rUsers.getAddDefOid())) {
						boolean isOrtakliktanCikarma = rUsers.getOpType().equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM);

						if (rUsers.getOpType().equals(KSPConstants.RU_OPCODE_AZALTIM) || isOrtakliktanCikarma) {

							String instCode1 = "";
							String instCode2 = "";
							String expl = "";

							if (isOrtakliktanCikarma) {

								instCode1 = KSPConstants.ORTAKLIKTAN_CIKARMA_NEDENIYLE_PAY_IPTAL_TALIMATI_ORCHT;
								instCode2 = KSPConstants.ORTAKLIKTAN_CIKARMA_NEDENIYLE_PAY_IPTAL_TALIMATI_ORIPT;
								expl = "ORTAKLIKTAN_CIKARMA_AZALTIM";

							}
							else {

								instCode1 = KSPConstants.SERMAYE_AZALTIM_NEDENIYLE_PAY_IPTAL_TALIMATI_HKIPH;
								instCode2 = KSPConstants.SERMAYE_AZALTIM_NEDENIYLE_PAY_IPTAL_TALIMATI_HKIPT;
								expl = "SERMAYE_AZALTIM";
							}

							SP instOid = null;
							if (addDefBalanceSp.existsKey(rUsers.getAddDefOid())) {
								addDefBalanceSp.put(rUsers.getAddDefOid(),
										addDefBalanceSp.get(rUsers.getAddDefOid()).toBigDecimal().add(rUsers.getRuBalance()));
							}
							else {
								addDefBalanceSp.put(rUsers.getAddDefOid(), rUsers.getRuBalance());
							}

							SP hkipInstID = RightUsingUtil.createInstruction(today.toString(),
									rUsers.getMbrIdOid(), ruInfo.getMbrIdOid(),
									rUsers.getAccIdOid(), accOid,
									rUsers.getSubAccIdOid(), serbOid,
									rUsers.getIsinMicOid(),
									rUsers.getAddDefOid(),
									rUsers.getRuBalance(),
									instCode1,
									messageOid,
									"1",
									KSPConstants.BAKIYE_HAZIR,
									RightUsingConstants.HKIPH_PRIORITY);

							instOid = RightUsingUtil.createInstruction(today.toString(),
									ruInfo.getMbrIdOid(), "",
									accOid, "",
									serbOid, serbOid,
									ruInfo.getIsinMicOid(),
									rUsers.getAddDefOid(),
									rUsers.getRuBalance(),
									instCode2,
									messageOid,
									"1",
									KSPConstants.BEKLEYEN,
									RightUsingConstants.HKIPT_PRIORITY);

							// PRT-12666
							rUsers.setRelatedInstId(hkipInstID.get("MKK_INST_ID").toBigDecimal());

							// Ilgili talimat ID (PL_LIST_OID) sifirdan farkli
							// ve Yatirimci Alt Hesabi Rehin Alinan veya Rehin
							// Verilen ise
							// Rehin-Teminat Cikis Bildirim dis servisi
							// kullanilarak kiymetlerin Rehin-Teminat'a girisi
							// yapilir.
							if (rUsers.getPlListOid() != null) {
								if (rUsers.getSubAccIdOid().equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
										|| rUsers.getSubAccIdOid().equals(KSPConstants.REHIN_VERILEN_KIYMETLER)) {
									if (rUsers.getSubAccIdOid().equals(rhnaOid) || rUsers.getSubAccIdOid().equals(rhnvOid)) {
										RightUsingUtil.insertPlExitEntryWithPlOid(rUsers.getPlListOid(), expl, messageOid, new BigDecimal("1"),
												KSPConstants.MKK_BATCH_USER, rUsers.getIsinMicOid(), rUsers.getAddDefOid(), rUsers.getRuBalance());
									}
								}
								else if (rUsers.getSubAccIdOid().equals(haczOid)) // Haciz
																					// çıkış
																					// işlemi
																					// yapılıyor.
								{
									RightUsingUtil.exitHcTransaction(rUsers.getPlListOid(),
											rUsers.getIsinMicOid(),
											rUsers.getAddDefOid(),
											rUsers.getRuBalance(),
											expl, instOid.getAsString("MKK_INST_OID"));
								}
							}

							// PRT-18291 ## HKIPH talimatı sonrası TAVB hesaptan
							// azaltılan adet kadar, SERB'den TAVB'ye HKTVB
							// talimatı yaratılır.
							// ### Alan Yatırımcı Alt Hesabı : TAVB ### Adet :
							// HKIPH sonrası yatırımcının TAVB hesabından
							// azaltılan kıymet adedi
							if (!isOrtakliktanCikarma && tavbOid.equals(rUsers.getSubAccIdOid())) {

								RightUsingUtil.createInstruction(
										today.toString(),
										rUsers.getMbrIdOid(), rUsers.getMbrIdOid(),
										rUsers.getAccIdOid(), rUsers.getAccIdOid(),
										serbOid, tavbOid,
										rUsers.getIsinMicOid(),
										rUsers.getAddDefOid(),
										rUsers.getRuBalance(),
										KSPConstants.SERMAYE_AZALTIM_SONRASI_SERB_TAVB_TALIMATI,
										messageOid, "1",
										KSPConstants.BAKIYE_HAZIR,
										RightUsingConstants.HKTVB_PRIORITY,
										new MKKDateTime(CacheUtil.getGeneralParamByKeyCode("HKTVB_START_TIME", "063000").getKeyValue()).toTimeString(),
										new MKKDateTime("204500").toTimeString());
							}

						}

						// Durumu, Sermaye Azaltim Temerrut Borc ve ilgili
						// talimat ID<>0 ise farkli talimat olusturulur.
						if (rUsers.getOpType().equals(KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_BORC)
								&& rUsers.getBalanceOid() != null) {
							SP spSendParams = new SP();
							spSendParams.setServiceName(MksServiceEnum.SDD_SET_INV_SEC_DEFAULTS);
							spSendParams.put("ISIN_MIC_OID", rUsers.getIsinMicOid());
							spSendParams.put("OBJID", rUsers.getPlListOid());
							spSendParams.put("BALANCE", rUsers.getRuBalance().negate());
							SP insSP = ServiceExecuter.execute(spSendParams);

							String instOid = insSP.getAsString("INST_OID");
							rUsers.setRelatedInstId(new BigDecimal(((Instruction) session.get(Instruction.class, instOid)).getInstId()));
						}
						rUsers.setRuProcessDate(today.toString());
						rUsers.setOpStat(RightUsingConstants.R_USER_IS_OK);
						session.update(rUsers);
						session.flush();
					}

				}
				else if ((rUsers.getRuBalance().compareTo(new BigDecimal(0)) == 0) && (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(),
						ruInfo.getTransDate(), today.toString(), openCloseSp.getAsString(rUsers.getAddDefOid())))) {
					rUsers.setRuProcessDate(new MKKDateTime(true).toDateString());
					rUsers.setOpStat(RightUsingConstants.R_USER_IS_OK);
					session.update(rUsers);
					session.flush();
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return spOut;
	}

	public static void default_validator(SP inSp) throws KSPException {
	}
}