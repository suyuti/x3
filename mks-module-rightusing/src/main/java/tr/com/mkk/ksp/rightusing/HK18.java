package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;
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

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.instruction.orm.OldBalanceDetails;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * Hak Kullandırım işlemlerinden faydalanacak olan Hesaplar Hak kullanım sahipleri listesine (SEC_RIGHT_USERS) kaydedilir. periyodik olarak çalışır.
 */
@Component(name = MksComponent.RightUsing)
public class HK18 implements ErrorConstants {

	private static final int mbrOidIndex = 0;
	private static final int accOidIndex = 1;
	private static final int balanceOidIndex = 2;
	private static final int addDefOidIndex = 3;
	private static final int addDefCodeIndex = 4;
	private static final int openCloseFlagIndex = 5;
	private static final int accNoIndex = 6;
	private static final int subAccOidIndex = 7;
	private static final int balanceIndex = 8;
	private static final int subAccCodeIndex = 9;
	private static final int accClassIndex = 10;

	/**
	 * <b>Servis adi: </b>MKK_HK_18_PROCESS <br>
	 * <b>Amac: </b> Kayıt tarihi ya da işlem tarihi güncel tarihe eşit olan Hak Kullanım kayıtlarını bulup, Hak Kullanım Sahiplerini oluşturmak üzere Hak Kullanımı bazında paralelleştirir. Spect: Hak
	 * Kullanımları HK18
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_18_PROCESS)
	public SP processRuInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		Iterator<?> it = null;
		MKKDateTime today = new MKKDateTime(true);
		try {

			int dayShift = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HK18_CAL_DATE", "0").getKeyValue());
			String[] refNoList = trimAllStrings(StringUtils.split(CacheUtil.getGeneralParamByKeyCode("HK18_EXP_REF_NO", "").getKeyValue(), ","));

			if (!spIn.existsKey("MESSAGE_OID"))
				spIn.putAll(RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK18_BATCH, "", KSPConstants.MKK_BATCH_USER,
						KSPConstants.MKK_CODE, KSPConstants.BATCH_MSG_TYPE, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL)));

			session = HibernateUtil.getSession();

			/**
			 * DB_SCRIPT_RUNS tablosunda OBD scriptinin başarılı olarak sonuçlanmış olması kontrolü yapılır.
			 */
			Query dbScriptQuery = session.createQuery("select run from DBScriptDef def, DBScriptRun run " +
					"where run.dbScriptDefOid = def.objid and def.scriptCode=:scriptCode and run.runDate = to_date(:today, 'yyyymmdd') " +
					"and run.runStat=:succeeded");
			dbScriptQuery.setParameter("scriptCode", RightUsingConstants.OLD_BALANCE_DETAILS_SCRIPT);
			dbScriptQuery.setParameter("today", new MKKDateTime(true).toDateString());
			dbScriptQuery.setParameter("succeeded", RightUsingConstants.DB_SCRIPT_RUN_SUCCEEDED);
			List list = dbScriptQuery.list();
			if (list.size() < 1)
				throw new KSPException(ErrorConstants.Y308_errorCode, "Y308-DB scripti için başarılı kayıt bulunamadı!");

			Query<?> query = session.createQuery(
					"select ruInfo.objid from RightUsingInfo ruInfo where ( (ruInfo.capIncDate=to_date(:today, 'yyyymmdd') and ruInfo.opStat=:opStat) or (ruInfo.transDate=to_date(:today, 'yyyymmdd') and ruInfo.opStat=:opStat1) ) "
							+ (refNoList.length > 0 ? " and ruInfo.refNo not in (:refNos)" : ""));

			String serbOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);

			if (spIn.existsKey("DATE"))
				today = new MKKDateTime(spIn.getAsString("DATE"));

			query.setParameter("today", today.toString());
			query.setParameter("opStat", RightUsingConstants.ONAY);
			query.setParameter("opStat1", RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
			if (refNoList.length > 0)
				query.setParameterList("refNos", refNoList);
		
			// kayitlarin tekrar islenmesini engellemek icin
			// durum kodu kayir tarihi islemlerinden sonra "OL(du)" olarak islem
			// tarihi islemlerinden sonra ise "OK" olarak degistiriliyor.
			it = query.iterate();
			int index = 0;
			String addDefOidOfX = RightUsingUtil.getAddDefOid(RightUsingConstants.RIGHT_USING_ADD_DEF);
			if (!spIn.existsKey("MESSAGE_ID"))
				spIn.put("MESSAGE_ID", ((Message) session.get(Message.class, spIn.getAsString("MESSAGE_OID"))).getMessageId());
			
			while (it.hasNext()) {
				String ruInfosOid = it.next().toString();

				SP ruInfoSp = new SP();
				ruInfoSp.put("RU_INFOS_OID", ruInfosOid);
				ruInfoSp.put("X_OID", addDefOidOfX);
				ruInfoSp.put("TODAY", today.toString());
				ruInfoSp.put("SERB_OID", serbOid);
				ruInfoSp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				if (spIn.existsKey("BATCH_RUN_OID")) {
					ruInfoSp.put("BATCH_RUN_OID", spIn.getAsString("BATCH_RUN_OID"));
					ruInfoSp.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
				}
				
				ruInfoSp.put("BALANCE_DATE_SHIFT", dayShift);// bu parametre
																// buradan
																// gonderiliyor
																// cunku batch
																// disinda
																// cagrilan
																// servisi
																// kullanan
																// yerler icin
																// kullanim
																// degismemeli
				ruInfoSp.setServiceName(CacheUtil.getGeneralParamByKeyCode("SEC_RU_ACTIVITY_FLAG", "N").getKeyValue().equals("Y")
						? MksServiceEnum.SERVICE_HK_HK18_PROCESS_ONE_RU_INFO : MksServiceEnum.SERVICE_HK_HK18_PROCESS_ONE_RU_INFO_OLD);
				ServiceExecuter.executeBatchInQueue(ruInfoSp, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
				index++;
			}

			spOut.put("RUN_DESC", "Görev başarılı olarak çalıştırıldı. Toplam  " + String.valueOf(index) + " adet mesaj çalıştırılmak üzere kuyruğa yollandı! ");
			spIn.put(KSPConstants.JOB_QUERY_SIZE, index);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		
		return spOut;
	}

	private static String[] trimAllStrings(String[] strings) {
		String[] buff = new String[strings.length];
		for (int i = 0; i < buff.length; i++)
			buff[i] = strings[i].trim();
		return buff;
	}

	/*
	 * Ek tanımda Temettü hakkı içerikli intifa tanımı olup olmadığını kontrol eder.
	 * 
	 * @param addDefCode
	 * 
	 * @return
	 */
	private static boolean hasDivUsufruct(String addDefCode) {
		if (addDefCode.length() >= RightUsingConstants.ADD_DEF_REF_START)
			if (addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("T")
					|| addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("H"))
				return true;
		return false;
	}

	/*
	 * Ek tanımda Temettü hakkı içerikli intifa tanımı olup olmadığını kontrol eder.
	 * 
	 * @param addDefCode
	 * 
	 * @return
	 */
	private static boolean hasUsufruct(String addDefCode) {
		if (addDefCode.length() >= RightUsingConstants.ADD_DEF_REF_START)
			if (addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("T")
					|| addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("H")
					|| addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("O"))
				return true;
		return false;
	}

	/*
	 * OID'si verilen hesabın HCListOid'sini döner.
	 * 
	 * @param accOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static SP getHCListByAccOid(String accOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		SP distressSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select obd from OldBalanceDetails as obd ");
			queryBuilder.append(" where obd.csdAccIdOid=:accOid and obd.balTarih=to_date(:yesterday,'YYYYMMDD') ");
			queryBuilder.append("   and obd.isinMicOid = :isinMicOid");
			queryBuilder.append("   and obd.balance > 0 ");
			queryBuilder.append("   and obd.distListOid is not null ");
			if(StringUtils.isNotBlank(addDefCodeOid))
				queryBuilder.append(" and obd.addDefCodeOid = :addDefCodeOid ");
			
			Query<OldBalanceDetails> query = session.createQuery(queryBuilder.toString());
			query.setParameter("accOid", accOid);
			query.setParameter("yesterday", MKKDateTimeUtil.addDays(-1).toString());
			query.setParameter("isinMicOid", isinMicOid);
			if(StringUtils.isNotBlank(addDefCodeOid))
				query.setParameter("addDefCodeOid", addDefCodeOid);

			List<OldBalanceDetails> list = query.list();

			int index = 0;
			OldBalanceDetails obd;
			DistressList distList;
			for (int i = 0; i < list.size(); i++) {
				obd = list.get(i);
				distressSp.put("TABLE", index, "MKK_HC_LIST_OID", obd.getDistListOid());
				distressSp.put("TABLE", index, "MKK_HC_ISIN_MIC_OID", obd.getIsinMicOid());
				distressSp.put("TABLE", index, "MKK_HC_ADD_DEF_OID", obd.getAddDefCodeOid());
				distressSp.put("TABLE", index, "MKK_HC_AMOUNT", obd.getBalance());

				distList = session.get(DistressList.class, obd.getDistListOid());
				distressSp.put("TABLE", index, "MKK_HC_INV_OID", distList.getInvRegNoOid());
				if (null != distList.getPlListOid())
					distressSp.put("TABLE", index, "MKK_HC_PL_LIST_OID", distList.getPlListOid());
				
				index++;
				HibernateUtil.evict(distList);
				HibernateUtil.evict(obd);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return distressSp;
	}

	/*
	 * OID'si verilen yatırımcının haciz tablolarında ferileri içerip içermediği bilgisine göre alt hesap döner.
	 * 
	 * @param invOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	private static String getSubAccCodeBySubDivision(String hcListOid) throws KSPException {
		return KSPConstants.HACZ;
	}

	/*
	 * Hak Kullandırım türüne göre hak kullandırım oranını döner (bedelli, bedelsiz ve semaye azaltım için kullanılır).
	 * 
	 * @param ratio
	 * 
	 * @param opType
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	private static BigDecimal getRuRatio(BigDecimal ratio, String opType) throws KSPException {
		if (opType.equals(KSPConstants.RU_OPCODE_BEDELLI) || opType.equals(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_ALACAK)
				|| opType.equals(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC))
			return new BigDecimal(1);
		if (opType.equals(KSPConstants.RU_OPCODE_BEDELSIZ) || opType.equals(KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_ALACAK)
				|| opType.equals(KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_BORC))
			return ratio;
		if (opType.equals(KSPConstants.RU_OPCODE_AZALTIM) || opType.equals(KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_ALACAK)
				|| opType.equals(KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_BORC))
			return ratio;
		if (opType.equals(KSPConstants.RU_OPCODE_TEMETTU) || opType.equals(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP))
			return ratio;
		if (opType.equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET) || opType.equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM))
			return ratio;
		return new BigDecimal(0);
	}

	/**
	 * Hak Kullandırım türüne göre hak kullandırım oranını döner(temettü için kullanılır). HK56 NET/BRUT TEMMETTU KONTROLU
	 */

	private static SP getRuRatioUsingGrossDividend(String accOid, BigDecimal netRatio, BigDecimal brutRatio) throws KSPException {
		SP returnSp = new SP();
		String ruOpType = KSPConstants.RU_OPCODE_TEMETTU_NET;
		BigDecimal temettuRatio = netRatio;

		if (netRatio.compareTo(brutRatio) != 0) {
			SP spOut = new SP();
			spOut.put("ACC_OID", accOid);
			spOut.put("OP_STAT", HK56.BRUT_TEMETTU_ONAY);
			spOut.setServiceName(MksServiceEnum.SERVICE_HK56_GET_GROSS_DIVIDEND_REQUEST);
			SP spIn = ServiceExecuter.execute(spOut);
			if (spIn.getSize("TABLE") > 0) {
				temettuRatio = brutRatio;
				ruOpType = KSPConstants.RU_OPCODE_TEMETTU_BRUT;
			}
		}

		returnSp.put("TEMETTU_RATIO", temettuRatio);
		returnSp.put("OP_TYPE", ruOpType);

		return returnSp;
	}

	/*
	 * Hacizli kullanıcıların hak kullandırım işlemlerini yapar.
	 * 
	 * @throws KSPException
	 */
	private static void processHCUsersByAccOid(String mbrIdOid, String accOid, String isinMicOid, String addDefCodeOid, BigDecimal ratio,
			String ruRefOid, String ruCreatingDate, String ruProcessingDate, String opType, String today, String verilecekIsinMic,
			BigDecimal brutRatio, String balanceOid, String addDefCode, RightUsingInfo ruInfo, boolean capDecExists, BigDecimal capDecRatio)
					throws KSPException {
		if (accOid == null || accOid.equals(""))
			return;

		try {
			Session session = HibernateUtil.getSession();

			String newAddDefOid = addDefCodeOid;
			if (opType.equals(KSPConstants.RU_OPCODE_BEDELLI)) {
				// Ek tanim intifali ise intifa haricindeki ek tanim dikkate
				// alinacaktir.
				if (hasUsufruct(addDefCode)) {
					MkkLogger.log(MkkLevel.INFO, "processHCUsersByAccOid >> Ektanım intifalı. Ektanım: " + addDefCode);
					
					String newAddDefCode = "";
					if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK)) {
						newAddDefCode = addDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(addDefCode.substring(3)));
					}
					else {
						newAddDefCode = addDefCode.substring(0, 2);
						if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
							newAddDefCode = newAddDefCode.substring(0, 1);
					}
					newAddDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
					if (newAddDefOid == null) {
						SP newAddDefSp = new SP();
						newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
						newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
						newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
						newAddDefSp = ServiceExecuter.execute(newAddDefSp);
						newAddDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
					}
					newAddDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, newAddDefOid);
				}
				else {
					newAddDefOid = getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefCodeOid);
				}
			}

			if (opType.equals(KSPConstants.RU_OPCODE_BEDELSIZ)) {
				newAddDefOid = getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefCodeOid);
			}
			
			SP hcListSp = getHCListByAccOid(accOid, isinMicOid, addDefCode.equals(RightUsingConstants.RIGHT_USING_ADD_DEF) ? "" : addDefCodeOid);
			
			for (int l = 0; l < hcListSp.getSize("TABLE"); ++l) {
				if (hcListSp.getAsString("TABLE", l, "MKK_HC_ISIN_MIC_OID").equals(isinMicOid)
						&& (hcListSp.getAsString("TABLE", l, "MKK_HC_ADD_DEF_OID").equals(addDefCodeOid) || addDefCode.equals(RightUsingConstants.RIGHT_USING_ADD_DEF))
						&& hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {
					RightUsers rUsers = new RightUsers();
					rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
					rUsers.setComissionDate(new MKKDateTime(true).toDateString());
					rUsers.setIsinMicOid(verilecekIsinMic);
					rUsers.setAddDefOid(newAddDefOid);
					rUsers.setMbrIdOid(mbrIdOid);
					rUsers.setAccIdOid(accOid);
					rUsers.setPlListOid(hcListSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"));
					if (opType.equals(KSPConstants.RU_OPCODE_AZALTIM)) {
						rUsers.setSubAccIdOid(RightUsingUtil.getSubAccountFromCode(KSPConstants.HACZ));

					}
					else
						rUsers.setSubAccIdOid(RightUsingUtil
								.getSubAccountFromCode(getSubAccCodeBySubDivision(hcListSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"))));

					rUsers.setBalSubjectToRu(hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal());
					if (!opType.equals(KSPConstants.RU_OPCODE_TEMETTU)) {
						if (capDecExists && (opType.equals(KSPConstants.RU_OPCODE_BEDELLI)
								|| opType.equals(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_ALACAK)
								|| opType.equals(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC))) {
							BigDecimal decrease = hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal()
									.multiply(capDecRatio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN)).setScale(3, BigDecimal.ROUND_DOWN);
							rUsers.setRuBalance(hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal().subtract(decrease));
						}
						else {
							if (opType.equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET))
								rUsers.setRuBalance((hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal().multiply(getRuRatio(ratio, opType)))
										.setScale(2, BigDecimal.ROUND_HALF_UP));
							else
								rUsers.setRuBalance((hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal().multiply(getRuRatio(ratio, opType)))
										.setScale(3, BigDecimal.ROUND_DOWN));
						}

						rUsers.setOpType(opType);
					}
					else {
						SP ratioSp = getRuRatioUsingGrossDividend(accOid, ratio, brutRatio);
						rUsers.setRuBalance(
								(hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal().multiply(ratioSp.get("TEMETTU_RATIO").toBigDecimal()))
										.setScale(2, BigDecimal.ROUND_HALF_UP));
						rUsers.setOpType(ratioSp.getAsString("OP_TYPE"));
						rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
					}

					rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
					rUsers.setRuRefOid(ruRefOid);
					rUsers.setOpStat(RightUsingConstants.GIRIS);
					rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					rUsers.setBalanceOid(balanceOid);
					session.save(rUsers);
					session.flush();

					HibernateUtil.evict(rUsers);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/*
	 * Gönderilen hesabın sınıfı Fiziki BOH ise Kaydi BOH sınıfındaki hesabın OID'sini döner.
	 * 
	 * @param mbrId
	 * 
	 * @param accOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	private static String getKaydiAccountOid(String accOid, String accClass) throws KSPException {
		if (accClass.equals(KSPConstants.FIZIKI_BILINMEYEN_ORTAK_HESABI)) {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);

			String memberOid = null;
			SP memberOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", "", accOid);
			if (memberOidSP.existsKey("MBR_OID"))
				memberOid = memberOidSP.getAsString("MBR_OID");

			spIn.put("MEMBER_OID", memberOid);
			spIn.put("ACC_CLASS", KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI);
			SP spOut = ServiceExecuter.execute(spIn);
			if (spOut.existsKey("ACC_OID"))
				return spOut.getAsString("ACC_OID");
		}

		return accOid;
	}

	private static void processWpUser(Object[] row, RightUsingInfo ruInfo, MKKDateTime today, RuInfoWithPrice ruwp, String serbOid, boolean capDecExists,
			BigDecimal capDecRatio) throws Exception {
		Session session = HibernateUtil.getSession();
		BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString());
		if (accBalance.compareTo(new BigDecimal(0)) > 0) {
			if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[openCloseFlagIndex].toString())) {
				String accOid = row[accOidIndex].toString();
				String mbrOid = row[mbrOidIndex].toString();
				String accClass = row[accClassIndex].toString();

				if (!row[accNoIndex].toString().equals("IHRACH")) {
					if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
							!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
							!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {
						RightUsers rUsers = new RightUsers();

						rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

						rUsers.setComissionDate(new MKKDateTime(true).toDateString());
						rUsers.setAccIdOid(getKaydiAccountOid(accOid, accClass));
						String addDefCode;
						String addDefOid = row[addDefOidIndex].toString();
						addDefCode = row[addDefCodeIndex].toString();

						// Ek tanim intifali ise intifa haricindeki ek tanim
						// dikkate alinacaktir.
						if (!hasUsufruct(addDefCode)) {
							addDefOid = getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefOid);
							rUsers.setAddDefOid(addDefOid);
						}
						else {
							MkkLogger.log(MkkLevel.INFO, "processWpUser >> Ektanım intifalı. Ektanım: " + addDefCode);
							
							String newAddDefCode = "";
							if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
								newAddDefCode = addDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(addDefCode.substring(3)));
							else {
								newAddDefCode = addDefCode.substring(0, 2);
								if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
									newAddDefCode = newAddDefCode.substring(0, 1);
							}
							addDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
							if (addDefOid == null) {
								SP newAddDefSp = new SP();
								newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
								newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
								newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
								newAddDefSp = ServiceExecuter.execute(newAddDefSp);
								addDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
							}
							addDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, addDefOid);
							rUsers.setAddDefOid(addDefOid);
						}

						rUsers.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
						rUsers.setMbrIdOid(mbrOid);
						rUsers.setOpStat(RightUsingConstants.GIRIS);
						rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
						if (capDecExists) {
							BigDecimal decrease = accBalance.multiply(capDecRatio).divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN).setScale(3,
									BigDecimal.ROUND_DOWN);
							rUsers.setRuBalance(accBalance.subtract(decrease));
						}
						else
							rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));

						rUsers.setBalSubjectToRu(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
						rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
						rUsers.setRuRefOid(ruInfo.getObjid());
						rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						rUsers.setBalanceOid(row[balanceOidIndex].toString());

						// alt hesap numarasi Yatirimci Blokaj, Oppose veya
						// Hapis hesabi degilse, serbest olarak dikkate alinir
						if (!row[subAccCodeIndex].toString().equals(KSPConstants.YATIRIMCI_BLOKAJ)
								&& !row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI)
								&& !row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
							rUsers.setSubAccIdOid(serbOid);
						}
						else
							rUsers.setSubAccIdOid(row[subAccOidIndex].toString());

						try {
							session.save(rUsers);
							session.flush();
						}
						catch (Exception e) {
							ExceptionHandler.throwException(e);
						}

						HibernateUtil.evict(rUsers);
					}

					// hacizli kiymetler icin asagidaki islemler yapilir
					if (row[subAccCodeIndex].toString().equals(KSPConstants.HACZ))
						processHCUsersByAccOid(mbrOid, accOid, ruInfo.getIsinMicOid(), row[addDefOidIndex].toString(),
								ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), ruwp.getRuRefOid(), ruInfo.getCapIncDate(),
								ruInfo.getTransDate(), KSPConstants.RU_OPCODE_BEDELLI, today.toString(), ruwp.getRuRuchanIsinMicOid(),
								new BigDecimal(0), row[balanceOidIndex].toString(), row[addDefCodeIndex].toString(), ruInfo, capDecExists,
								capDecRatio);

				}
			}
		}
	}

	private static void processWopUserOld(Object[] row, RightUsingInfo ruInfo, MKKDateTime today, RuInfoWOPrice ruwop, String serbOid) throws Exception {
		Session session = HibernateUtil.getSession();

		BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString()).multiply(ruwop.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));

		if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[openCloseFlagIndex].toString())) {
			if (accBalance.compareTo(new BigDecimal(0)) < 1)
				return;

			String accOid = row[accOidIndex].toString();
			String mbrOid = row[mbrOidIndex].toString();
			String accClass = row[accClassIndex].toString();

			if (!row[accNoIndex].toString().equals("IHRACH")) {
				if (!row[subAccCodeIndex].equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.HACZ)) {

					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						RightUsers rUsers = new RightUsers();
						rUsers.setComissionDate(new MKKDateTime(true).toDateString());
						rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
						rUsers.setAccIdOid(getKaydiAccountOid(accOid, accClass));
						String addDefOid = row[addDefOidIndex].toString();
						String addDefCode = row[addDefCodeIndex].toString();
						rUsers.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefOid));

						rUsers.setIsinMicOid(ruwop.getRuIsinMicOid());
						rUsers.setMbrIdOid(mbrOid);
						rUsers.setOpStat(RightUsingConstants.GIRIS);
						rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELSIZ);
						rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
						rUsers.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
						rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
						rUsers.setRuRefOid(ruInfo.getObjid());

						// Eger, alt hesap numarasi Haciz, Yatirimci Blokaj,
						// Oppose
						// veya Hapis hesabi degilse, serbest olarak dikkate
						// alinir
						if (!row[subAccCodeIndex].equals(KSPConstants.YATIRIMCI_BLOKAJ)
								&& !row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI)
								&& !row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
							rUsers.setSubAccIdOid(serbOid);
						}
						else
							rUsers.setSubAccIdOid(row[subAccOidIndex].toString());

						rUsers.setBalanceOid(row[balanceOidIndex].toString());
						rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						try {
							session.save(rUsers);
							session.flush();
						}
						catch (Exception e) {
							ExceptionHandler.throwException(e);
						}

						HibernateUtil.evict(rUsers);
					}
				}

				// hacizli kiymetler icin asagidaki islemler yapilir
				if (row[subAccCodeIndex].equals(KSPConstants.HACZ))
					processHCUsersByAccOid(mbrOid, accOid, ruInfo.getIsinMicOid(), row[addDefOidIndex].toString(),
							ruwop.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), ruwop.getRuRefOid(), ruInfo.getCapIncDate(),
							ruInfo.getTransDate(), KSPConstants.RU_OPCODE_BEDELSIZ, today.toString(), ruwop.getRuIsinMicOid(), new BigDecimal(0),
							row[balanceOidIndex].toString(), row[addDefCodeIndex].toString(), ruInfo, false, new BigDecimal(0));
			}
		}
	}

	private static void processWopUser(Object[] row, RightUsingInfo ruInfo, MKKDateTime today, String ruwopIsinMicOid, BigDecimal ruwopRatio, String serbOid) throws Exception {
		Session session = HibernateUtil.getSession();

		BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString()).multiply(ruwopRatio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));

		if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[openCloseFlagIndex].toString())) {
			if (accBalance.compareTo(new BigDecimal(0)) < 1)
				return;

			String accOid = row[accOidIndex].toString();
			String mbrOid = row[mbrOidIndex].toString();
			String accClass = row[accClassIndex].toString();

			if (!row[accNoIndex].toString().equals("IHRACH")) {
				if (!row[subAccCodeIndex].equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.HACZ)) {

					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						RightUsers rUsers = new RightUsers();
						rUsers.setComissionDate(new MKKDateTime(true).toDateString());
						rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
						rUsers.setAccIdOid(getKaydiAccountOid(accOid, accClass));
						String addDefOid = row[addDefOidIndex].toString();
						String addDefCode = row[addDefCodeIndex].toString();
						rUsers.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefOid));

						rUsers.setIsinMicOid(ruwopIsinMicOid);
						rUsers.setMbrIdOid(mbrOid);
						rUsers.setOpStat(RightUsingConstants.GIRIS);
						rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELSIZ);
						rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
						rUsers.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
						rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
						rUsers.setRuRefOid(ruInfo.getObjid());

						// Eger, alt hesap numarasi Haciz, Yatirimci Blokaj,
						// Oppose
						// veya Hapis hesabi degilse, serbest olarak dikkate
						// alinir
						if (!row[subAccCodeIndex].equals(KSPConstants.YATIRIMCI_BLOKAJ)
								&& !row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI)
								&& !row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
							rUsers.setSubAccIdOid(serbOid);
						}
						else
							rUsers.setSubAccIdOid(row[subAccOidIndex].toString());

						rUsers.setBalanceOid(row[balanceOidIndex].toString());
						rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						try {
							session.save(rUsers);
							session.flush();
						}
						catch (Exception e) {
							ExceptionHandler.throwException(e);
						}

						HibernateUtil.evict(rUsers);
					}
				}

				// hacizli kiymetler icin asagidaki islemler yapilir
				if (row[subAccCodeIndex].equals(KSPConstants.HACZ))
					processHCUsersByAccOid(mbrOid, accOid, ruInfo.getIsinMicOid(), row[addDefOidIndex].toString(),
							ruwopRatio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), ruInfo.getObjid(), ruInfo.getCapIncDate(),
							ruInfo.getTransDate(), KSPConstants.RU_OPCODE_BEDELSIZ, today.toString(), ruwopIsinMicOid, new BigDecimal(0),
							row[balanceOidIndex].toString(), row[addDefCodeIndex].toString(), ruInfo, false, new BigDecimal(0));

			}
		}

	}

	private static void processCDUser(Object[] row, RightUsingInfo ruInfo, MKKDateTime today, RuInfoCapDecrease rucd, String serbOid) throws Exception {

		if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[openCloseFlagIndex].toString())) {
			String accOid = row[accOidIndex].toString();

			Session session = HibernateUtil.getSession();

			if (!row[accNoIndex].toString().equals("IHRACH")) {

				String mbrOid = null;
				SP mbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", "", accOid);
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");

				if (!row[subAccCodeIndex].equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.HACZ)) {

					BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString())
							.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						RightUsers rUsers = new RightUsers();
						rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

						rUsers.setComissionDate(new MKKDateTime(true).toDateString());
						rUsers.setAccIdOid(accOid);
						rUsers.setAddDefOid(row[addDefOidIndex].toString());

						rUsers.setIsinMicOid(ruInfo.getIsinMicOid());
						rUsers.setMbrIdOid(mbrOid);
						rUsers.setOpStat(RightUsingConstants.GIRIS);
						rUsers.setOpType(KSPConstants.RU_OPCODE_AZALTIM);
						rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
						rUsers.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
						rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
						rUsers.setRuRefOid(ruInfo.getObjid());

						rUsers.setSubAccIdOid(row[subAccOidIndex].toString());
						rUsers.setBalanceOid(row[balanceOidIndex].toString());
						rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						try {
							session.save(rUsers);
							session.flush();
						}
						catch (Exception e) {
							ExceptionHandler.throwException(e);
						}

						HibernateUtil.evict(rUsers);
					}
				}

				// hacizli kiymetler icin asagidaki islemler yapilir
				if (row[subAccCodeIndex].toString().equals(KSPConstants.HACZ))
					processHCUsersByAccOid(mbrOid, accOid, ruInfo.getIsinMicOid(), row[addDefOidIndex].toString(),
							rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), rucd.getRuRefOid(), ruInfo.getCapIncDate(),
							ruInfo.getTransDate(), KSPConstants.RU_OPCODE_AZALTIM, today.toString(), ruInfo.getIsinMicOid(), new BigDecimal(0),
							row[balanceOidIndex].toString(), row[addDefCodeIndex].toString(), ruInfo, false, new BigDecimal(0));

			}
		}

	}

	private static void processDivUser(Object[] row, RightUsingInfo ruInfo, MKKDateTime today, RuInfoDivident rudiv, String serbOid, SP incomingRatioSP) throws Exception {
		if (RightUsingUtil.isProcessTimeByAddDefCode(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[addDefCodeIndex].toString(), row[openCloseFlagIndex].toString())) {
			String accOid = row[accOidIndex].toString();
			String accClass = row[accClassIndex].toString();

			Session session = HibernateUtil.getSession();

			if (!row[accNoIndex].toString().equals("IHRACH")) {
				if (new BigDecimal(row[balanceIndex].toString()).compareTo(new BigDecimal(0)) > 0) {
					String addDefOid = row[addDefOidIndex].toString();
					String addDefCode = row[addDefCodeIndex].toString();
					String subAccCode = row[subAccCodeIndex].toString();

					if (hasDivUsufruct(addDefCode)) {
						// temettu hakki icerikli intifa tanimi bilgisi olan
						// kiymetler icin intifa islemleri listesinde yer alan
						// intifa hakki sahibi yatirimcilarin bilgileri ile hak
						// kullanim bakiyesi olusturulur.
						String addDefRef; // temettu hakki icerikli intifa
											// tanimi sorgusunu cagirmak icin
											// gerekli olan RefNo Ek Tanimdan
											// elde edilir
						addDefRef = addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START + 1);

						SP spSendParams = new SP();
						spSendParams.setServiceName(MksServiceEnum.USUFRUCT_GET_USUFRUCTS);
						spSendParams.put("BAN_REF_NO", addDefRef);
						SP spGetParams = ServiceExecuter.execute(spSendParams);
						for (int i = 0; i < spGetParams.getSize("USUFRCUCT"); i++) {
							String mbrIdOid = spGetParams.getAsString("USUFRCUCT", i, "USUFRUCT_MBR_ID_OID");
							String accOid1 = spGetParams.getAsString("USUFRCUCT", i, "USUFRUCT_ACC_ID_OID");
							BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString());
							if (accBalance.compareTo(new BigDecimal(0)) > 0) {
								RightUsers ru = new RightUsers();
								ru.setComissionDate(new MKKDateTime(true).toDateString());
								ru.setIsinMicOid(ruInfo.getIsinMicOid());
								ru.setAddDefOid(addDefOid);
								ru.setMbrIdOid(mbrIdOid);
								ru.setAccIdOid(accOid1);
								ru.setSubAccIdOid(serbOid);

								SP ratioSp = getRuRatioUsingGrossDividend(accOid1,
										rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
										rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
								BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
								String ruOpType = ratioSp.getAsString("OP_TYPE");

								ru.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
								ru.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
								ru.setOpType(ruOpType);
								ru.setOpStat(RightUsingConstants.GIRIS);
								ru.setRuRefOid(ruInfo.getObjid());
								ru.setRuCreatingDate(new MKKDateTime(true).toDateString());
								ru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								ru.setBalanceOid(row[balanceOidIndex].toString());

								// Temettü içerikli intifali ek tanima sahip
								// kiymetlerde(3 digiti T veya H) "temettü"
								// (15-16) tipi hak kullanim için, OPOZ
								// althesabi için dist_flag = true oldu, burda
								// althesap OPOZ olmasina ragmen(Kübra'nin da
								// teyid ettigi üzere) temettü hakli intifali
								// ektanim oldugu için INTIFA_HAK_SAHIBI_SORGU
								// SERVISI çagirilarak dist_flag=false olarak
								// set edilmeliydi.
								ru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

								try {
									session.save(ru);
									session.flush();
								}
								catch (Exception e) {
									ExceptionHandler.throwException(e);
								}
								HibernateUtil.evict(ru);
							}
						} // end of for
					}
					else // intifa tanimi yok
					{
						String mbrOid = row[mbrOidIndex].toString();
						if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
								!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
								!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {

							BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString());
							if (accBalance.compareTo(new BigDecimal(0)) > 0) {
								RightUsers rUsers = new RightUsers();
								rUsers.setComissionDate(new MKKDateTime(true).toDateString());
								rUsers.setAccIdOid(getKaydiAccountOid(accOid, accClass));
								rUsers.setAddDefOid(addDefOid);
								rUsers.setIsinMicOid(ruInfo.getIsinMicOid());
								rUsers.setMbrIdOid(mbrOid);
								rUsers.setOpStat(RightUsingConstants.GIRIS);

								BigDecimal temettuRatio = incomingRatioSP.get("TEMETTU_RATIO").toBigDecimal();
								String ruOpType = incomingRatioSP.getAsString("OP_TYPE");

								rUsers.setOpType(ruOpType);
								rUsers.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
								rUsers.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
								rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
								rUsers.setRuRefOid(ruInfo.getObjid());
								rUsers.setBalanceOid(row[balanceOidIndex].toString());

								// xi. MKK Haciz İştirak Flag=Yatırımcı Alt
								// Hesap numarası
								// 01 Oppose hesabı ise TRUE
								// 02 Değil ise FALSE

								if (subAccCode.equals(KSPConstants.OPPOSE_ALT_HESABI)) {
									rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_T);
								}
								else {
									rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
								}

								// Eger, alt hesap numarasi Haciz, Yatirimci
								// Blokaj, Oppose
								// veya Hapis hesabi degilse, serbest olarak
								// dikkate alinir
								if (!row[subAccCodeIndex].toString().equals(KSPConstants.YATIRIMCI_BLOKAJ) &&
										!row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI) &&
										!row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
									rUsers.setSubAccIdOid(serbOid);
								}
								else {
									rUsers.setSubAccIdOid(row[subAccOidIndex].toString());
								}
								rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								try {
									session.save(rUsers);
									session.flush();
								}
								catch (Exception e) {
									ExceptionHandler.throwException(e);
								}

								HibernateUtil.evict(rUsers);
							}
						}

						// hacizli kiymetler icin asagidaki islemler yapilir
						if (row[subAccCodeIndex].toString().equals(KSPConstants.HACZ))
							processHCUsersByAccOid(mbrOid, accOid, ruInfo.getIsinMicOid(), row[addDefOidIndex].toString(),
									rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP), rudiv.getRuRefOid(),
									ruInfo.getCapIncDate(), ruInfo.getTransDate(), KSPConstants.RU_OPCODE_TEMETTU, today.toString(),
									ruInfo.getIsinMicOid(), rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
									row[balanceOidIndex].toString(), row[addDefCodeIndex].toString(), ruInfo, false, new BigDecimal(0));

					} // intifa tanimi yok
				}
			}
		}
	}

	private static void processSquOutUser(Object[] row, RightUsingInfo ruInfo, MKKDateTime today, BigDecimal ratio, String serbOid, String opType)
			throws Exception {

		if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[openCloseFlagIndex].toString())) {
			String accOid = row[accOidIndex].toString();

			Session session = HibernateUtil.getSession();

			if (!row[accNoIndex].toString().equals("IHRACH")) {
				String mbrOid = null;
				SP mbrOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", "", accOid);
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");

				if (!row[subAccCodeIndex].equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
						!row[subAccCodeIndex].equals(KSPConstants.HACZ)) {

					BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString())
							.multiply(ratio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						RightUsers rUsers = new RightUsers();
						rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

						rUsers.setComissionDate(new MKKDateTime(true).toDateString());
						rUsers.setAccIdOid(accOid);
						rUsers.setAddDefOid(row[addDefOidIndex].toString());

						rUsers.setIsinMicOid(ruInfo.getIsinMicOid());
						rUsers.setMbrIdOid(mbrOid);
						rUsers.setOpStat(RightUsingConstants.GIRIS);
						rUsers.setOpType(opType);

						if (opType.equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM))
							rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
						else
							rUsers.setRuBalance(accBalance.setScale(2, BigDecimal.ROUND_HALF_UP));

						rUsers.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
						rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
						rUsers.setRuRefOid(ruInfo.getObjid());

						rUsers.setSubAccIdOid(row[subAccOidIndex].toString());
						rUsers.setBalanceOid(row[balanceOidIndex].toString());
						rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);

						try {
							session.save(rUsers);
							session.flush();
						}
						catch (Exception e) {
							ExceptionHandler.throwException(e);
						}

						HibernateUtil.evict(rUsers);
					}
				}

				if (row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) // hacizli
																				// kiymetler
																				// icin
																				// asagidaki
																				// islemler
																				// yapilir
					processHCUsersByAccOid(mbrOid, accOid, ruInfo.getIsinMicOid(), row[addDefOidIndex].toString(),
							ratio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), ruInfo.getObjid(), ruInfo.getCapIncDate(),
							ruInfo.getTransDate(), opType, today.toString(), ruInfo.getIsinMicOid(), new BigDecimal(0),
							row[balanceOidIndex].toString(), row[addDefCodeIndex].toString(), ruInfo, false, new BigDecimal(0));
			}
		}
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_HK18_PROCESS_ONE_RU_INFO <br>
	 * <b>Amac: </b> Herbir Hak Kullanımını Ayrı bir Thread olarak çalıştırır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK18 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("resource")
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK18_PROCESS_ONE_RU_INFO, queueName = "RIGHT_USING_QUEUE")
	public SP processOneRuInfo(SP spIn) throws KSPException {
		Session session = null;
		Iterator tmpIt = null;
		Iterator it = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		long startTime = 0;
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		int dayShift = spIn.existsKey("BALANCE_DATE_SHIFT") ? Integer.parseInt(spIn.getAsString("BALANCE_DATE_SHIFT")) : 0;
		try {
			String ruInfosOid = spIn.getAsString("RU_INFOS_OID");
			String addDefOidOfX = spIn.getAsString("X_OID");
			String serbOid = spIn.getAsString("SERB_OID");
			String logPrefix = "processOneRuInfo : ruInfosOid[ " + ruInfosOid + " ] ";
			MkkLogger.log(MkkLevel.INFO, logPrefix + " starting...");
			
			boolean isHK118AActive = CacheUtil.getGeneralParamValue("HK118_FLAG", KSPConstants.HAYIR).equals(KSPConstants.EVET);
			boolean isHK120AActive = CacheUtil.getGeneralParamValue("HK120_FLAG", KSPConstants.HAYIR).equals(KSPConstants.EVET);
			boolean isHK122AActive = CacheUtil.getGeneralParamValue("HK122_FLAG", KSPConstants.HAYIR).equals(KSPConstants.EVET);


			session = HibernateUtil.getSession();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruInfosOid);

			// Güncel tarih kayıt tarihi ve durumu 'OL' (Kayıt Tarihi İşlemleri
			// Yapıldı) ise
			// bir işlem kuyrukta beklerken tekrar periyodik işlemler
			// çalıştırılmış demektir.
			// mükerrer kayıt oluşmaması açısından bu işlem yapılmamalıdır
			if (ruInfo.getCapIncDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI))
				return new SP();

			// Güncel tarih işlem tarihi ve durumu 'OK' (İşlem Tarihi İşlemleri
			// Yapıldı) ise
			// bir işlem kuyrukta beklerken tekrar periyodik işlemler
			// çalıştırılmış demektir.
			// mükerrer kayıt oluşmaması açısından bu işlem yapılmamalıdır
			if (ruInfo.getTransDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI))
				return new SP();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ruInfo);
				session.refresh(ruInfo);
				// session.get(p1,p2,LockOptions) kullanılabilirdi. ancak o
				// yöntemin kullanılması durumunda alınacak olan başka bir hata
				// da
				// LockOptions'dan kaynaklanan bir hata olarak throw edilebilir.
				// bu durumu engellemek için session.get ayrı satırda,
				// session.refresh ayrı bir satırda işlendi.
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String mbrId = null;
			SP mbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (mbrIdSP.existsKey("MBR_ID"))
				mbrId = mbrIdSP.getAsString("MBR_ID");

			// Performansi arttirabilmek icin bu sorgu servis olarak alinmadi.
			// burada query olarak hazirlandi.

			// Bakiye tablosundan RHNA ve RHNV alt hesaplari disindaki kayitlar
			// getiriliyor.

			StringBuilder sqlBuffer = new StringBuilder();

			sqlBuffer.append("SELECT ");
			sqlBuffer.append(CacheUtil.getGeneralParamByKeyCode("HK18_SQL_HINT", "").getKeyValue());
			sqlBuffer.append(" accsinmbr3_.mbr_id_oid AS mbr_id_oid,");
			sqlBuffer.append(" balance0_.csd_acc_id_oid AS csd_acc_id_oid,");
			sqlBuffer.append(" balance0_.objid AS objid,");
			sqlBuffer.append(" balance0_.add_def_code_oid AS add_def_code_oid,");
			sqlBuffer.append(" secadditio2_.add_def_code AS add_def_code,");
			sqlBuffer.append(" secadditio2_.open_close_flag AS open_close_flag,");
			sqlBuffer.append(" accsinmbr3_.mbr_acc_no AS mbr_acc_no,");
			sqlBuffer.append(" balance0_.sub_acc_code_oid AS sub_acc_code_oid,");
			sqlBuffer.append(" balance0_.balance AS balance,");
			sqlBuffer.append(" subaccount1_.sub_acc_code AS sub_acc_code,");

			sqlBuffer.append(" acc_class5_.acc_class AS acc_class");

			sqlBuffer.append(" FROM balances balance0_,");
			sqlBuffer.append(" sub_accounts subaccount1_,");
			sqlBuffer.append(" sec_additional_defs secadditio2_,");
			sqlBuffer.append(" accs_in_mbrs accsinmbr3_,");

			sqlBuffer.append(" accounts accs4_,");
			sqlBuffer.append(" account_classes acc_class5_");

			sqlBuffer.append(" WHERE     subaccount1_.record_status = 'A'");
			sqlBuffer.append(" AND secadditio2_.record_status = 'A'");
			sqlBuffer.append(" AND accsinmbr3_.record_status = 'A'");

			sqlBuffer.append(" AND accs4_.record_status = 'A'");
			sqlBuffer.append(" AND acc_class5_.record_status = 'A'");
			sqlBuffer.append(" AND accsinmbr3_.csd_acc_id_oid = accs4_.objid");
			sqlBuffer.append(" AND accs4_.ACC_CLASS_OID = acc_class5_.objid");

			sqlBuffer.append(" AND (    (balance0_.sub_acc_code_oid = subaccount1_.objid)");
			sqlBuffer.append(" AND (balance0_.add_def_code_oid = secadditio2_.objid)");
			sqlBuffer.append(" AND (balance0_.csd_acc_id_oid = accsinmbr3_.csd_acc_id_oid)");
			sqlBuffer.append(" AND (balance0_.balance > 0)");
			sqlBuffer.append(" AND (balance0_.valid_until > TO_DATE (?, 'YYYYMMDD'))");
			sqlBuffer.append(" AND (balance0_.bal_tarih <= TO_DATE (?, 'YYYYMMDD'))");
			sqlBuffer.append(" AND (balance0_.isin_mic_oid = ?)");
			sqlBuffer.append(" AND (balance0_.is_last IN ('E', 'H')))");
			if (!ruInfo.getAddDefOid().equals(addDefOidOfX))
				sqlBuffer.append(" AND (balance0_.add_def_code_oid = ?)");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlBuffer.toString());

			pstmt.setString(1, MKKDateTimeUtil.addDays(today, dayShift - 1).toString());
			pstmt.setString(2, MKKDateTimeUtil.addDays(today, dayShift - 1).toString());
			pstmt.setString(3, ruInfo.getIsinMicOid());
			if (!ruInfo.getAddDefOid().equals(addDefOidOfX))
				pstmt.setString(4, ruInfo.getAddDefOid());

			MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult starting --- (processWpUser)");
			result = pstmt.executeQuery();
			MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult finished --- (processWpUser)");

			SP plSp = RightUsingUtil.findPlListsFromOldBalanceDetails(ruInfo.getIsinMicOid(), (ruInfo.getAddDefOid().equals(addDefOidOfX)) ? "" : ruInfo.getAddDefOid());
			MkkLogger.log(MkkLevel.INFO, logPrefix + "--- findPlListsFromOldBalanceDetails finished ---");
			
			// Bedelli
			Query<RuInfoWithPrice> ruwpQuery = session.createQuery("select ruiwp from RuInfoWithPrice ruiwp where ruiwp.ruRefOid=:ruRefOid");
			ruwpQuery.setParameter("ruRefOid", ruInfo.getObjid());

			if (!isHK120AActive && StringUtils.equals(ruInfo.getMahsup(), KSPConstants.HAYIR)) {
				tmpIt = ruwpQuery.iterate();

				if (tmpIt.hasNext()) {
					RuInfoWithPrice ruwp = (RuInfoWithPrice) tmpIt.next();

					Query rucdQuery = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
					rucdQuery.setParameter("ruRefOid", ruInfo.getObjid());
					it = rucdQuery.iterate();
					RuInfoCapDecrease rucd = null;
					if (it.hasNext())
						rucd = (RuInfoCapDecrease) it.next();
					BigDecimal capDecRatio = new BigDecimal(0);
					boolean capDecExists = false;
					if (null != rucd) {
						capDecRatio = rucd.getCapDecRatio();
						capDecExists = true;
					}
					if (ruInfo.getCapIncDate().equals(today.toString())) {
						// Ihracci uyenin(hesap sinifi 17) havuz hesabi, bedelli
						// hak
						// kullanim sonucunda verilecek ISIN+ADD_DEF bakiyesi
						// Bedelli Artis
						// Miktari kadar artirilir
						String accOid = RightUsingUtil.getAccountOidByClass(mbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);
						if (accOid == null)
							throw new KSPException(TM184_errorCode, "Ihraçcı havuz hesabı bulunamadı");
						
						String subAccOid = serbOid;
						incBalance(today.toString(), ruInfo.getMbrIdOid(), accOid, subAccOid, ruwp.getRuIsinMicOid(), ruInfo.getAddDefOid(), ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "0");

						// Hak kullandirim ISIN koduna ait sermayesi, bedelli  artis miktari kadar artirilir
						String isinOid = RightUsingUtil.getIsinMicFromOid(ruwp.getRuIsinMicOid()).getAsString("ISIN_OID");
						incCapital(isinOid, ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "HK18");
					}

					// bugun islenmesi gereken hesaplar ((guncel tarih = kayit
					// tarihi && kapali ek tanimlar)|| (guncel tarih=islem
					// tarihi && acik ek tanimlar)) icin asagidaki islemler
					// yapilir.
					MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processWpUser starting ---");
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());

					int index = 1;
					Object[] row;
					while (result.next()) {
						row = new Object[] {
								result.getString("mbr_id_oid"),
								result.getString("csd_acc_id_oid"),
								result.getString("objid"),
								result.getString("add_def_code_oid"),
								result.getString("add_def_code"),
								result.getString("open_close_flag"),
								result.getString("mbr_acc_no"),
								result.getString("sub_acc_code_oid"),
								result.getString("balance"),
								result.getString("sub_acc_code"),
								result.getString("acc_class")
						};
						startTime = System.currentTimeMillis();
						processWpUser(row, ruInfo, today, ruwp, serbOid, capDecExists, capDecRatio);
						MkkLogger.log(MkkLevel.INFO,
						        logPrefix + "processWpUser_method: " + index + ". record has been processed. accIdOid: " + row[accOidIndex].toString() + ", elapsed time: " + (System.currentTimeMillis() - startTime));
						index++;
					}
					MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processWpUser finished --- " + (index-1) + " record");

					// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna
					// ait bilgiler
					// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur
					//
					// Bedelli Islemleri yapiliyor
					int accCount = plSp.getSize("TABLE");

					MkkLogger.log(MkkLevel.INFO, logPrefix + "Bedelli " + accCount + " record.");
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());

					for (int l = 0; l < accCount; l++) {
						BigDecimal balance = plSp.get("TABLE", l, "AMOUNT").toBigDecimal();
						String openCloseFlag = getAddDefOpenFlagFromOid(plSp.getAsString("TABLE", l, "ADD_DEF_OID"));
						if (balance.compareTo(new BigDecimal(0)) > 0) {
							if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
								RightUsers runew = new RightUsers();
								runew.setComissionDate(new MKKDateTime(true).toDateString());

								runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

								runew.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());

								String newAddDefOid = plSp.getAsString("TABLE", l, "ADD_DEF_OID");
								String addDefCode = getAddDefCode(newAddDefOid);

								// Ek tanim intifali ise intifa haricindeki ek
								// tanim dikkate alinacaktir.
								if (hasUsufruct(addDefCode)) {
									MkkLogger.log(MkkLevel.INFO, logPrefix + "Ektanım intifalı. Ektanım: " + addDefCode);
									
									String newAddDefCode = "";
									if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
										newAddDefCode = addDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(addDefCode.substring(3)));
									else {
										newAddDefCode = addDefCode.substring(0, 2);
										if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
											newAddDefCode = newAddDefCode.substring(0, 1);
									}
									newAddDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
									if (newAddDefOid == null) {
										SP newAddDefSp = new SP();
										newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
										newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
										newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
										newAddDefSp = ServiceExecuter.execute(newAddDefSp);
										newAddDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
									}
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, newAddDefOid);

								}
								else {
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, addDefCode, newAddDefOid);
								}

								runew.setAddDefOid(newAddDefOid);
								runew.setMbrIdOid(plSp.getAsString("TABLE", l, "RCV_MEMBER"));
								runew.setAccIdOid(plSp.getAsString("TABLE", l, "RCV_ACCOUNT"));
								runew.setSubAccIdOid(plSp.getAsString("TABLE", l, "RCV_SUBACCOUNT"));
								runew.setOpStat(RightUsingConstants.GIRIS);
								runew.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
								runew.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
								runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
								if (capDecExists) {
									BigDecimal decrease = balance
											.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
											.setScale(3, BigDecimal.ROUND_DOWN);
									runew.setRuBalance(balance.subtract(decrease));
								}
								else
									runew.setRuBalance(balance.setScale(3, BigDecimal.ROUND_DOWN));
								
								runew.setBalSubjectToRu(balance);
								runew.setRuRefOid(ruInfo.getObjid());
								runew.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
								session.save(runew);

								session.flush();
								HibernateUtil.evict(runew);
							}
						} // bakiye var mi kontrolu
					} // Rehin teminat listesi for dongusu

					// TEMERRUT BORC kayitlari icin; asagidaki islemler
					// yapilarak
					// HAK KULLANIM SAHIPLERI listesi olusturulur
					MkkLogger.log(MkkLevel.INFO, logPrefix + "getTemerrutList is called");
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
					SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
					int count = tmpSp.getSize("LIST");
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Temerrut " + count + " record.");
					for (int i = 0; i < count; i++) {
						BigDecimal accBalance = tmpSp.get("LIST", i, "AMOUNT").toBigDecimal();
						String openCloseFlag = getAddDefOpenFlagFromOid(tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"));
						if (accBalance.compareTo(new BigDecimal(0)) > 0) {
							if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
								RightUsers rUsers = new RightUsers();
								rUsers.setComissionDate(new MKKDateTime(true).toDateString());
								rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

								rUsers.setAccIdOid(tmpSp.getAsString("LIST", i, "ACC_OID"));

								String newAddDefOid = tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID");
								String addDefCode = getAddDefCode(newAddDefOid);

								// Ek tanim intifali ise intifa haricindeki ek
								// tanim dikkate alinacaktir.
								if (hasUsufruct(addDefCode)) {
									MkkLogger.log(MkkLevel.INFO, logPrefix + "Ektanım intifalı. Ektanım: " + addDefCode);
									
									String newAddDefCode = "";
									if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
										newAddDefCode = addDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(addDefCode.substring(3)));
									else {
										newAddDefCode = addDefCode.substring(0, 2);
										if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
											newAddDefCode = newAddDefCode.substring(0, 1);
									}
									newAddDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
									if (newAddDefOid == null) {
										SP newAddDefSp = new SP();
										newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
										newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
										newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
										newAddDefSp = ServiceExecuter.execute(newAddDefSp);
										newAddDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
									}
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, newAddDefOid);
								}
								else {
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, addDefCode, newAddDefOid);
								}

								rUsers.setAddDefOid(newAddDefOid);
								rUsers.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
								rUsers.setMbrIdOid(tmpSp.getAsString("LIST", i, "MEMBER_OID"));
								rUsers.setOpStat(RightUsingConstants.GIRIS);

								rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC);

								if (capDecExists) {
									BigDecimal decrease = accBalance
											.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
											.setScale(3, BigDecimal.ROUND_DOWN);
									rUsers.setRuBalance(accBalance.subtract(decrease));
								}
								else
									rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));

								rUsers.setBalSubjectToRu(tmpSp.get("LIST", i, "AMOUNT").toBigDecimal());

								rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
								rUsers.setRuRefOid(ruInfo.getObjid());
								rUsers.setSubAccIdOid(serbOid);
								rUsers.setBalanceOid(tmpSp.getAsString("LIST", i, "OBJID"));
								rUsers.setPlListOid(tmpSp.getAsString("LIST", i, "OBJID"));
								rUsers.setInstIdOid(tmpSp.getAsString("LIST", i, "INST_ID_OID"));
								rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								session.save(rUsers);
								session.flush();

								HibernateUtil.evict(rUsers);
							}
						}
					}
				}
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Temerrut is finished.");
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());

			// Bedelsiz
			
			Query ruwopQuery = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
			ruwopQuery.setParameter("ruRefOid", ruInfo.getObjid());
			List ruwopList = ruwopQuery.list();
			boolean isRuwopList = false;
			String ruwopIsinMicOid = null;
			BigDecimal ruwopIncAmount = new BigDecimal(0);
			BigDecimal ruwopRatio = new BigDecimal(0);
			for (int r = 0; r < ruwopList.size(); r++) {
				isRuwopList = true;
				RuInfoWOPrice ruwop = (RuInfoWOPrice) ruwopList.get(r);
				ruwopIsinMicOid = ruwop.getRuIsinMicOid();
				ruwopIncAmount = ruwopIncAmount.add(ruwop.getIncAmount());
				ruwopRatio = ruwopRatio.add(ruwop.getRuRatio());
			}
			if (!isHK122AActive && isRuwopList) {
				// bugun islenmesi gereken hesaplar ((guncel tarih = kayit
				// tarihi && kapali ek tanimlar)|| (guncel tarih=islem tarihi &&
				// acik ek tanimlar)) icin asagidaki islemler yapilir.

				if (ruInfo.getCapIncDate().equals(today.toString())) {
					// Ihracci uyenin(hesap sinifi 17) havuz hesabi, bedelli hak
					// kullanim sonucunda verilecek ISIN+ADD_DEF bakiyesi
					// Bedelli Artis
					// Miktari kadar artirilir
					String accOid = RightUsingUtil.getAccountOidByClass(mbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);
					if (accOid == null)
						throw new KSPException(TM184_errorCode, "Ihraçcı havuz hesabı bulunamadı");
					String subAccOid = serbOid;
					incBalance(today.toString(), ruInfo.getMbrIdOid(), accOid, subAccOid, ruwopIsinMicOid, ruInfo.getAddDefOid(), ruwopIncAmount,
							spIn.getAsString("MESSAGE_OID"), "1");

					// Hak kullandirim ISIN koduna ait sermayesi, bedelsiz artis
					// miktari
					// kadar artirilir
					String isinOid = RightUsingUtil.getIsinMicFromOid(ruwopIsinMicOid).getAsString("ISIN_OID");
					incCapital(isinOid, ruwopIncAmount, spIn.getAsString("MESSAGE_OID"), "HK18");
				}

				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult starting --- (processWopUser)");
				result = pstmt.executeQuery();
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult finished --- (processWopUser)");
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processWopUser starting ---");
				int index = 1;
				Object[] row;
				while (result.next()) {
					row = new Object[] {
							result.getString("mbr_id_oid"),
							result.getString("csd_acc_id_oid"),
							result.getString("objid"),
							result.getString("add_def_code_oid"),
							result.getString("add_def_code"),
							result.getString("open_close_flag"),
							result.getString("mbr_acc_no"),
							result.getString("sub_acc_code_oid"),
							result.getString("balance"),
							result.getString("sub_acc_code"),
							result.getString("acc_class")
					};
					startTime = System.currentTimeMillis();
					processWopUser(row, ruInfo, today, ruwopIsinMicOid, ruwopRatio, serbOid);
					MkkLogger.log(MkkLevel.INFO,
					        logPrefix + "processWopUser_method: " + index + ". record has been processed. accIdOid: " + row[accOidIndex].toString() + ", elapsed time: " + (System.currentTimeMillis() - startTime));
					
					index++;
				}
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processWopUser finished --- " + (index-1) + " record");

				// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna ait
				// bilgiler
				// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur
				//

				int accCount = plSp.getSize("TABLE");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Processing " + accCount + " record.");
				for (int t = 0; t < accCount; t++) {
					BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal()
							.multiply(ruwopRatio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						String openCloseFlag = getAddDefOpenFlagFromOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
						if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());

							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							runew.setIsinMicOid(ruwopIsinMicOid);

							String addDefCodeOid = plSp.getAsString("TABLE", t, "ADD_DEF_OID");
							String addDefCode = getAddDefCode(addDefCodeOid);
							runew.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefCodeOid));

							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Saklamaci
																							// Uye
																							// Kodu
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));// Saklamaci
																							// Hesap
																							// No
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));// Saklama
																									// Alt
																									// Hesabi
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setOpType(KSPConstants.RU_OPCODE_BEDELSIZ);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuRefOid(ruInfo.getObjid());
							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				} // for accCount

				// TEMERRUT BORC kayitlari icin; asagidaki islemler yapilarak
				// HAK KULLANIM SAHIPLERI listesi olusturulur
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- getTemerrutList is called ---");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
				SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
				int count = tmpSp.getSize("LIST");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Temerrut " + count + " record.");
				for (int i = 0; i < count; i++) {
					BigDecimal accBalance = tmpSp.get("LIST", i, "AMOUNT").toBigDecimal()
							.multiply(ruwopRatio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						String openCloseFlag = getAddDefOpenFlagFromOid(tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"));
						if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
							RightUsers rUsers = new RightUsers();
							rUsers.setComissionDate(new MKKDateTime(true).toDateString());

							rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							rUsers.setAccIdOid(tmpSp.getAsString("LIST", i, "ACC_OID"));

							String addDefCodeOid = tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID");
							String addDefCode = getAddDefCode(addDefCodeOid);
							rUsers.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefCodeOid));

							rUsers.setIsinMicOid(ruwopIsinMicOid);
							rUsers.setMbrIdOid(tmpSp.getAsString("LIST", i, "MEMBER_OID"));
							rUsers.setOpStat(RightUsingConstants.GIRIS);

							rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_BORC);

							rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							rUsers.setBalSubjectToRu(tmpSp.get("LIST", i, "AMOUNT").toBigDecimal());
							rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
							rUsers.setRuRefOid(ruInfo.getObjid());
							rUsers.setSubAccIdOid(serbOid);
							rUsers.setBalanceOid(tmpSp.getAsString("LIST", i, "OBJID"));
							rUsers.setPlListOid(tmpSp.getAsString("LIST", i, "OBJID"));
							rUsers.setInstIdOid(tmpSp.getAsString("LIST", i, "INST_ID_OID"));
							rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(rUsers);

							session.flush();
							HibernateUtil.evict(rUsers);
						}
					}
				} // For Döngüsü

			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Sermaye Azaltimi");
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
			// Sermaye Azaltimi
			Query rucdQuery = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
			rucdQuery.setParameter("ruRefOid", ruInfo.getObjid());
			it = rucdQuery.iterate();
			if (it.hasNext()) {
				RuInfoCapDecrease rucd = (RuInfoCapDecrease) it.next();

				if (ruInfo.getCapIncDate().equals(today.toString())) {
					// Hak kullandirim ISIN koduna ait sermayesi, bedelli artis
					// miktari
					// kadar azaltılır
					String isinOid = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN_OID");
					incCapital(isinOid, rucd.getCapDecAmount().negate(), spIn.getAsString("MESSAGE_OID"), "HK18");
				}

				// bugun islenmesi gereken hesaplar ((guncel tarih = kayit
				// tarihi && kapali ek tanimlar)|| (guncel tarih=islem tarihi &&
				// acik ek tanimlar)) icin asagidaki islemler yapilir.

				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult starting --- (processCDUser)");
				result = pstmt.executeQuery();
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult finished --- (processCDUser)");
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processCDUser starting ---");
				int recordCount = 0;
				Object[] row;
				while (result.next()) {
					row = new Object[] {
							result.getString("mbr_id_oid"),
							result.getString("csd_acc_id_oid"),
							result.getString("objid"),
							result.getString("add_def_code_oid"),
							result.getString("add_def_code"),
							result.getString("open_close_flag"),
							result.getString("mbr_acc_no"),
							result.getString("sub_acc_code_oid"),
							result.getString("balance"),
							result.getString("sub_acc_code"),
							result.getString("acc_class")
					};
					processCDUser(row, ruInfo, today, rucd, serbOid);
					recordCount++;
				}

				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processCDUser finished --- " + recordCount + " record");

				// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna ait
				// bilgiler
				// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur

				int accCount = plSp.getSize("TABLE");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Sermaye Azaltimi " + accCount + " record.");
				for (int t = 0; t < accCount; t++) {
					BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal().multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), plSp.getAsString("TABLE", t, "ADD_DEF_OID"))) {
							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());

							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							runew.setIsinMicOid(ruInfo.getIsinMicOid());
							runew.setAddDefOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Saklamaci
																							// Uye
																							// Kodu
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));// Saklamaci
																							// Hesap
																							// No
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));// Saklama
																									// Alt
																									// Hesabi
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setOpType(KSPConstants.RU_OPCODE_AZALTIM);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuRefOid(ruInfo.getObjid());

							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				} // for accCount

				// TEMERRUT BORC ve ALACAK kayitlari icin; asagidaki islemler
				// yapilarak
				// HAK KULLANIM SAHIPLERI listesi olusturulur
				MkkLogger.log(MkkLevel.INFO, logPrefix + "getTemerrutList is called.");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
				SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
				int count = tmpSp.getSize("LIST");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Temerrut " + count + " record.");
				for (int i = 0; i < count; i++) {
					BigDecimal accBalance = tmpSp.get("LIST", i, "AMOUNT").toBigDecimal()
							.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"))) {
							RightUsers rUsers = new RightUsers();
							rUsers.setComissionDate(new MKKDateTime(true).toDateString());

							rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							rUsers.setAccIdOid(tmpSp.getAsString("LIST", i, "ACC_OID"));
							rUsers.setAddDefOid(tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"));
							rUsers.setIsinMicOid(ruInfo.getIsinMicOid());
							rUsers.setMbrIdOid(tmpSp.getAsString("LIST", i, "MEMBER_OID"));
							rUsers.setOpStat(RightUsingConstants.GIRIS);

							rUsers.setOpType(KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_BORC);

							rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							rUsers.setBalSubjectToRu(tmpSp.get("LIST", i, "AMOUNT").toBigDecimal());
							rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
							rUsers.setRuRefOid(ruInfo.getObjid());
							rUsers.setSubAccIdOid(serbOid);
							rUsers.setInstIdOid(tmpSp.getAsString("LIST", i, "INST_ID_OID"));
							rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							rUsers.setBalanceOid(tmpSp.getAsString("LIST", i, "OBJID"));
							rUsers.setPlListOid(tmpSp.getAsString("LIST", i, "OBJID"));

							session.save(rUsers);
							session.flush();

							HibernateUtil.evict(rUsers);
						}
					}
				} // For Döngüsü

			}

			// Temettu
			Query dividQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
			dividQuery.setParameter("ruRefOid", ruInfo.getObjid());
			
			if (!isHK118AActive && StringUtils.equals(ruInfo.getMahsup(), KSPConstants.HAYIR)) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Temettu");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
				
				it = dividQuery.iterate();

				if (it.hasNext()) {
					RuInfoDivident rudiv = (RuInfoDivident) it.next();

					MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult starting --- (processDivUser)");
					result = pstmt.executeQuery();
					MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult finished --- (processDivUser)");
					
					MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processDivUser starting ---");
					
					SP ratioSP;
					int index = 1;
					String accIdOid;
					Map<String, SP> ratioSPMap = new HashMap<>();
					Object[] row;
					while (result.next()) {
						row = new Object[] {
								result.getString("mbr_id_oid"),
								result.getString("csd_acc_id_oid"),
								result.getString("objid"),
								result.getString("add_def_code_oid"),
								result.getString("add_def_code"),
								result.getString("open_close_flag"),
								result.getString("mbr_acc_no"),
								result.getString("sub_acc_code_oid"),
								result.getString("balance"),
								result.getString("sub_acc_code"),
								result.getString("acc_class")
						};
						
						accIdOid = row[accOidIndex].toString();
						if(!ratioSPMap.containsKey(accIdOid)) {
							ratioSP = getRuRatioUsingGrossDividend(accIdOid,
									rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
									rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
							
							ratioSPMap.put(accIdOid, ratioSP);
						}
						
						startTime = System.currentTimeMillis();
						
						processDivUser(row, ruInfo, today, rudiv, serbOid, ratioSPMap.get(accIdOid));

						MkkLogger.log(MkkLevel.INFO,
						        logPrefix + "processDivUser_method: " + index + ". record has been processed. accIdOid: " + accIdOid + ", elapsed time: " + (System.currentTimeMillis() - startTime));
						
						index++;
					}
					MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processDivUser finished --- " + (index-1) + " record");

					// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna
					// ait bilgiler
					// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur

					int accCount = plSp.getSize("TABLE");
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Temettu " + accCount + " record.");
					for (int t = 0; t < accCount; t++) {
						BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal();
						if (accBalance.compareTo(new BigDecimal(0)) > 0) {
							if (!RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), plSp.getAsString("TABLE", t, "ADD_DEF_OID")))
								continue;

							// İntifalı ek tanımlar processDivUser içinde
							// işleniyor.
							if (hasDivUsufruct(getAddDefCode(plSp.getAsString("TABLE", t, "ADD_DEF_OID"))))
								continue;

							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());
							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
							runew.setIsinMicOid(ruInfo.getIsinMicOid());
							runew.setAddDefOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Ihracci
																							// uye
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));

							SP ratioSp = getRuRatioUsingGrossDividend(plSp.getAsString("TABLE", t, "SDR_ACC"),
									rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
									rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
							BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
							String ruOpType = ratioSp.getAsString("OP_TYPE");

							runew.setOpType(ruOpType);
							runew.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRuRefOid(ruInfo.getObjid());
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);

							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				}
			}
			else
				MkkLogger.log(MkkLevel.INFO, logPrefix + "HK118 süreci aktif olduğundan dolayı Temettü işlemleri çalıştırılmadı !");

			// Mahsup
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Mahsup");
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
			if (StringUtils.equals(ruInfo.getMahsup(), KSPConstants.EVET)) {
				RuInfoDivident rudiv = (RuInfoDivident) dividQuery.iterate().next();
				RuInfoWithPrice ruwp = (RuInfoWithPrice) ruwpQuery.iterate().next();
				SP spTmp = RightUsingUtil.getIsinMicFromOid(ruwp.getRuIsinMicOid());
				String wpIsinOid = spTmp.getAsString("ISIN_OID");

				spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
				String mahsupIsinOid = spTmp.getAsString("ISIN_OID");
				String mahsupMicOid = spTmp.getAsString("MIC_OID");

				if (ruInfo.getCapIncDate().equals(today.toString())) {
					// Ihracci uyenin(hesap sinifi 17) havuz hesabi, bedelli hak
					// kullanim sonucunda verilecek ISIN+ADD_DEF bakiyesi
					// Bedelli Artis
					// Miktari kadar artirilir
					String accOid = RightUsingUtil.getAccountOidByClass(mbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);
					if (accOid == null)
						throw new KSPException(TM184_errorCode, "Ihraçcı havuz hesabı bulunamadı");
					String subAccOid = serbOid;
					incBalance(today.toString(), ruInfo.getMbrIdOid(), accOid, subAccOid, ruwp.getRuIsinMicOid(), ruInfo.getAddDefOid(),
							ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "1");

					// Hak kullandirim ISIN koduna ait sermayesi, bedelli artis
					// miktari
					// kadar artirilir
					incCapital(wpIsinOid, ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "HK18");
				}

				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult starting --- (mahsup)");
				result = pstmt.executeQuery();
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult finished --- (mahsup)");
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- mahsup starting ---");
				Object[] row;
				while (result.next()) {
					row = new Object[] {
							result.getString("mbr_id_oid"),
							result.getString("csd_acc_id_oid"),
							result.getString("objid"),
							result.getString("add_def_code_oid"),
							result.getString("add_def_code"),
							result.getString("open_close_flag"),
							result.getString("mbr_acc_no"),
							result.getString("sub_acc_code_oid"),
							result.getString("balance"),
							result.getString("sub_acc_code"),
							result.getString("acc_class")
					};

					RightUsers wpUser = new RightUsers();
					wpUser.setComissionDate(new MKKDateTime(true).toDateString());

					wpUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

					RightUsers divUser = new RightUsers();
					divUser.setComissionDate(new MKKDateTime(true).toDateString());
					BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString());
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(),
								row[openCloseFlagIndex].toString())) {
							// Bedelli Islemleri (Mahsup Icin)
							String accOid = row[accOidIndex].toString();
							String mbrOid = row[mbrOidIndex].toString();
							String accClass = row[accClassIndex].toString();

							if (!row[accNoIndex].toString().equals("IHRACH")) {
								if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
										!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
										!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {
									wpUser.setAccIdOid(getKaydiAccountOid(accOid, accClass));
									String addDefCode;
									String addDefOid = row[addDefOidIndex].toString();
									addDefCode = row[addDefCodeIndex].toString();

									// Ek tanim intifali ise intifa haricindeki
									// ek tanim dikkate alinacaktir.
									if (!hasUsufruct(addDefCode)) {
										wpUser.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefOid));
									}
									else {
										MkkLogger.log(MkkLevel.INFO, logPrefix + "Ektanım intifalı. Ektanım: " + addDefCode);
										
										String newAddDefCode = "";
										if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
											newAddDefCode = addDefCode.substring(0, 3).concat(RightUsingConstants.X.concat(addDefCode.substring(4)));
										else {
											newAddDefCode = addDefCode.substring(0, 2);
											if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
												newAddDefCode = newAddDefCode.substring(0, 1);
										}
										addDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
										if (addDefOid == null) {
											SP newAddDefSp = new SP();
											newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
											newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
											newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
											newAddDefSp = ServiceExecuter.execute(newAddDefSp);
											addDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
										}
										addDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, addDefOid);
										wpUser.setAddDefOid(addDefOid);
									}

									wpUser.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
									wpUser.setMbrIdOid(mbrOid);
									wpUser.setOpStat(RightUsingConstants.GIRIS);
									wpUser.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
									wpUser.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
									wpUser.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
									wpUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
									wpUser.setRuRefOid(ruInfo.getObjid());
									wpUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
									wpUser.setBalanceOid(row[balanceOidIndex].toString());

									// Eger, alt hesap numarasi Haciz, Yatirimci
									// Blokaj, Oppose
									// veya Hapis hesabi degilse, serbest olarak
									// dikkate alinir
									if (!row[subAccCodeIndex].toString().equals(KSPConstants.YATIRIMCI_BLOKAJ) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
										wpUser.setSubAccIdOid(serbOid);
									}
									else
										wpUser.setSubAccIdOid(row[subAccOidIndex].toString());

									session.save(wpUser);
								}
							}
						}
					}

					if (RightUsingUtil.isProcessTimeByAddDefCode(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[addDefCodeIndex].toString(), row[openCloseFlagIndex].toString())) {
						String accOid = row[accOidIndex].toString();
						String accClass = row[accClassIndex].toString();

						if (!row[accNoIndex].toString().equals("IHRACH")) {
							if (new BigDecimal(row[balanceIndex].toString()).compareTo(new BigDecimal(0)) > 0) {
								String addDefOid = row[addDefOidIndex].toString();
								String addDefCode = row[addDefCodeIndex].toString();

								if (hasDivUsufruct(addDefCode)) {
									if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {

										// temettu hakki icerikli intifa tanimi
										// bilgisi olan kiymetler icin intifa
										// islemleri listesinde yer alan
										// intifa hakki sahibi yatirimcilarin
										// bilgileri ile hak kullanim bakiyesi
										// olusturulur.
										String addDefRef; // temettu hakki
															// icerikli intifa
															// tanimi sorgusunu
															// cagirmak icin
															// gerekli olan
															// RefNo Ek Tanimdan
															// elde edilir
										addDefRef = addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START + 1);

										SP spSendParams = new SP();
										spSendParams.setServiceName(MksServiceEnum.USUFRUCT_GET_USUFRUCTS);
										spSendParams.put("BAN_REF_NO", addDefRef);
										SP spGetParams = ServiceExecuter.execute(spSendParams);
										for (int l = 0; l < spGetParams.getSize("USUFRCUCT"); l++) {
											String mbrIdOid = spGetParams.getAsString("USUFRCUCT", l, "USUFRUCT_MBR_ID_OID");
											String accOid1 = spGetParams.getAsString("USUFRCUCT", l, "USUFRUCT_ACC_ID_OID");
											accBalance = new BigDecimal(row[balanceIndex].toString());
											if (accBalance.compareTo(new BigDecimal(0)) > 0) {
												RightUsers ruIntifa = new RightUsers();
												ruIntifa.setComissionDate(new MKKDateTime(true).toDateString());
												ruIntifa.setIsinMicOid(ruInfo.getIsinMicOid());
												ruIntifa.setAddDefOid(addDefOid);
												ruIntifa.setMbrIdOid(mbrIdOid);
												ruIntifa.setAccIdOid(accOid1);
												ruIntifa.setSubAccIdOid(serbOid);
												ruIntifa.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

												SP ratioSp = getRuRatioUsingGrossDividend(accOid,
														rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
														rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
												BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
												String ruOpType = ratioSp.getAsString("OP_TYPE");

												ruIntifa.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
												ruIntifa.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
												ruIntifa.setOpType(ruOpType);
												ruIntifa.setOpStat(RightUsingConstants.GIRIS);
												ruIntifa.setRuRefOid(ruInfo.getObjid());
												ruIntifa.setRuCreatingDate(new MKKDateTime(true).toDateString());
												ruIntifa.setRecordStatus(KSPConstants.STATUS_ACTIVE);
												ruIntifa.setBalanceOid(row[balanceOidIndex].toString());
												session.save(ruIntifa);
											}
										} // end of for

									}
								}
								else // intifa tanimi yok
								{
									if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {

										accBalance = new BigDecimal(row[balanceIndex].toString());
										if (accBalance.compareTo(new BigDecimal(0)) > 0) {
											divUser.setAccIdOid(getKaydiAccountOid(accOid, accClass));
											divUser.setAddDefOid(addDefOid);
											divUser.setIsinMicOid(ruInfo.getIsinMicOid());
											divUser.setMbrIdOid(row[mbrOidIndex].toString());
											divUser.setOpStat(RightUsingConstants.GIRIS);
											divUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
											divUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

											SP ratioSp = getRuRatioUsingGrossDividend(accOid,
													rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
													rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
											BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
											String ruOpType = ratioSp.getAsString("OP_TYPE");

											divUser.setOpType(ruOpType);
											divUser.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
											divUser.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
											divUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
											divUser.setRuRefOid(ruInfo.getObjid());
											divUser.setBalanceOid(row[balanceOidIndex].toString());

											// Eger, alt hesap numarasi Haciz,
											// Yatirimci Blokaj, Oppose
											// veya Hapis hesabi degilse,
											// serbest olarak dikkate alinir
											if (!row[subAccCodeIndex].toString().equals(KSPConstants.YATIRIMCI_BLOKAJ) &&
													!row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI) &&
													!row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
												divUser.setSubAccIdOid(serbOid);
											}
											else {
												divUser.setSubAccIdOid(row[subAccOidIndex].toString());
											}

											// Mahsup Islemi
											// Intifali Kiymetin mahsup islemi
											// olmayacak.
											// bundan dolayi mahsup islemleri
											// Intifasiz ek tanimlar islenirken
											// yapilacak.

											session.save(divUser);
											session.flush();

											// İhraçcı hesaplarında mahsup
											// işlemi yapılmayacak
											if (divUser.getMbrIdOid().equals(ruInfo.getMbrIdOid()))
												continue;

											Query tmpQuery = session.createQuery("select muwi from MahsupUWInvestor muwi " +
													"where (muwi.isinOid=:isinOid or muwi.isinOid is null) " +
													"and muwi.micOid=:micOid " +
													"and muwi.mbrIdOid=:mbrIdOid " +
													"and (muwi.invAccOid=:invAccOid or muwi.invAccOid is null) " +
													"and (muwi.addDefOid=:addDefOid or muwi.addDefOid is null)");
											tmpQuery.setParameter("isinOid", mahsupIsinOid);
											tmpQuery.setParameter("micOid", mahsupMicOid);
											tmpQuery.setParameter("mbrIdOid", divUser.getMbrIdOid());
											tmpQuery.setParameter("invAccOid", divUser.getAccIdOid());
											tmpQuery.setParameter("addDefOid", divUser.getAddDefOid());
											tmpQuery.setMaxResults(1);

											tmpIt = null;
											tmpIt = tmpQuery.iterate();
											if (tmpIt.hasNext()) {
												continue;// Yatirimci mahsup
															// istemiyorsa bir
															// sonraki kayda
															// gec.
											}
											tmpQuery = null;

											BigDecimal dagitilacakTemettu = divUser.getRuBalance();// Yatirimcinin
																									// temettu
																									// bakiyesi*temettu
																									// orani//temettu
																									// orani
																									// brut
																									// veya
																									// net
																									// olabiliyor.
											BigDecimal toplamBedelliTutari = wpUser.getRuBalance()
													.multiply(ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
													.multiply(ruwp.getRuPrice());
											BigDecimal kullanilacakBedelliKupon;
											RightUsers newru;

											divUser.setRuBalanceBeforeDeduction(divUser.getRuBalance());
											wpUser.setRuBalanceBeforeDeduction(wpUser.getRuBalance());
											if (dagitilacakTemettu.compareTo(toplamBedelliTutari) < 1) {// dağıtılacak
																										// temettü
																										// <
																										// toplam
																										// bedelli
																										// tutarı
												BigDecimal hesabaGecilecekKiymet = dagitilacakTemettu.divide(ruwp.getRuPrice(), 3,
														BigDecimal.ROUND_DOWN);
												kullanilacakBedelliKupon = hesabaGecilecekKiymet.divide(ruwp.getRuRatio(), 5, BigDecimal.ROUND_UP)
														.multiply(new BigDecimal("100")).setScale(3, BigDecimal.ROUND_UP);

												// Dağıtılacak temettü tutarı
												// sahası sıfırlanır.
												divUser.setRuBalance(new BigDecimal("0"));

												// Durum Kodu ME Mahsup Edildi
												// olarak güncellenir.
												divUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

												// “Dağıtılacak bedelli adedi”
												// sahası Kullanılacak Bedelli
												// kupon adedi kadar azaltılır.
												wpUser.setRuBalance(
														wpUser.getRuBalance().subtract(kullanilacakBedelliKupon).setScale(3, BigDecimal.ROUND_DOWN));

												if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
													newru = new RightUsers();
													newru.setComissionDate(new MKKDateTime(true).toDateString());
													newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
													newru.setIsinMicOid(ruwp.getRuIsinMicOid());
													newru.setAddDefOid(wpUser.getAddDefOid());
													newru.setMbrIdOid(wpUser.getMbrIdOid());
													newru.setAccIdOid(wpUser.getAccIdOid());
													newru.setSubAccIdOid(wpUser.getSubAccIdOid());
													newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
													newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
													newru.setBalSubjectToRu(wpUser.getBalSubjectToRu());
													newru.setOpStat(RightUsingConstants.GIRIS);
													newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
													newru.setRuRefOid(wpUser.getRuRefOid());
													newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
													newru.setBalanceOid(wpUser.getBalanceOid());
													session.update(divUser);
													session.update(wpUser);
													session.save(newru);
												}
											}
											else {
												BigDecimal wpRatio = ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN);
												kullanilacakBedelliKupon = wpUser.getRuBalance();

												// “Dağıtılacak temettü tutarı”
												// sahası Toplam bedelli tutarı
												// kadar azaltılır.
												divUser.setRuBalance(
														(divUser.getRuBalance().subtract(toplamBedelliTutari)).setScale(2, BigDecimal.ROUND_DOWN));

												// “Dağıtılacak bedelli adedi”
												// sahası sıfırlanır.
												wpUser.setRuBalance(new BigDecimal("0"));

												// Durum kodu “ME-Mahsup edildi”
												// olarak güncellenir.
												wpUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

												BigDecimal hesabaGecilecekKiymet = kullanilacakBedelliKupon.multiply(wpRatio);
												if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
													newru = new RightUsers();
													newru.setComissionDate(new MKKDateTime(true).toDateString());
													newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
													newru.setIsinMicOid(ruwp.getRuIsinMicOid());
													newru.setAddDefOid(wpUser.getAddDefOid());// mahsup
																								// sonucu
																								// verilecek
																								// olan
																								// kıymetler
																								// intifasız
																								// ek
																								// tanıma
																								// verilir.
													newru.setMbrIdOid(divUser.getMbrIdOid());
													newru.setAccIdOid(divUser.getAccIdOid());
													newru.setSubAccIdOid(divUser.getSubAccIdOid());
													newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
													newru.setOpStat(RightUsingConstants.GIRIS);
													newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
													newru.setRuRefOid(divUser.getRuRefOid());
													newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
													newru.setBalSubjectToRu(divUser.getBalSubjectToRu());
													newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
													newru.setBalanceOid(divUser.getBalanceOid());
													session.update(divUser);
													session.update(wpUser);
													session.save(newru);
												}
											}
										}
									}
								} // intifa tanimi yok
							}
						}
					}

					if (row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {
						if (RightUsingUtil.isProcessTimeByAddDefCode(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[addDefCodeIndex].toString(), row[openCloseFlagIndex].toString()))
							processHCUser(row, ruInfo.getIsinMicOid(), ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN),
									rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), ruInfo.getObjid(),
									ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), ruwp.getRuRuchanIsinMicOid(),
									rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), mahsupIsinOid, mahsupMicOid,
									ruwp, serbOid, ruInfo.getMbrIdOid(), ruInfo);
					}

					session.flush();
					HibernateUtil.evict(divUser);
					HibernateUtil.evict(wpUser);
				}
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- mahsup finished ---");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());

				// TEMERRUT BORC ve ALACAK kayitlari icin; asagidaki islemler
				// yapilarak
				// HAK KULLANIM SAHIPLERI listesi olusturulur
				SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
				int count = tmpSp.getSize("LIST");
				for (int l = 0; l < count; l++) {
					BigDecimal amount = tmpSp.get("LIST", l, "AMOUNT").toBigDecimal();
					if (amount.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), tmpSp.getAsString("LIST", l, "ADD_DEF_CODE_OID"))) {
							RightUsers rUsers = new RightUsers();
							rUsers.setComissionDate(new MKKDateTime(true).toDateString());
							rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
							rUsers.setAccIdOid(tmpSp.getAsString("LIST", l, "ACC_OID"));
							String _adcoid = tmpSp.getAsString("LIST", l, "ADD_DEF_CODE_OID");
							String _adc = getAddDefCode(_adcoid);
							rUsers.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, _adc, _adcoid));

							rUsers.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
							rUsers.setMbrIdOid(tmpSp.getAsString("LIST", l, "MEMBER_OID"));
							rUsers.setOpStat(RightUsingConstants.GIRIS);

							rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC);

							rUsers.setRuBalance(amount.setScale(3, BigDecimal.ROUND_DOWN));
							rUsers.setBalSubjectToRu(tmpSp.get("LIST", l, "AMOUNT").toBigDecimal());
							rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
							rUsers.setRuRefOid(ruInfo.getObjid());
							rUsers.setSubAccIdOid(serbOid);
							rUsers.setBalanceOid(tmpSp.getAsString("LIST", l, "OBJID"));
							rUsers.setPlListOid(tmpSp.getAsString("LIST", l, "OBJID"));
							rUsers.setInstIdOid(tmpSp.getAsString("LIST", l, "INST_ID_OID"));
							rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(rUsers);
							session.flush();

							HibernateUtil.evict(rUsers);
						}
					}
				}

				int accCount = plSp.getSize("TABLE");

				// Rehin İşlemleri
				for (int l = 0; l < accCount; l++) {
					RightUsers wpuser = new RightUsers();
					wpuser.setComissionDate(new MKKDateTime(true).toDateString());
					wpuser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

					BigDecimal balance = plSp.get("TABLE", l, "AMOUNT").toBigDecimal();
					if (balance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(),  plSp.getAsString("TABLE", l, "ADD_DEF_OID"))) {
							// Bedelli Islemleri
							wpuser.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
							String _adcoid = plSp.getAsString("TABLE", l, "ADD_DEF_OID");
							String _adc = getAddDefCode(_adcoid);
							wpuser.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, _adc, _adcoid));

							wpuser.setMbrIdOid(plSp.getAsString("TABLE", l, "RCV_MEMBER"));
							wpuser.setAccIdOid(plSp.getAsString("TABLE", l, "RCV_ACCOUNT"));
							wpuser.setSubAccIdOid(plSp.getAsString("TABLE", l, "RCV_SUBACCOUNT"));
							wpuser.setOpStat(RightUsingConstants.GIRIS);
							wpuser.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
							wpuser.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
							wpuser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							wpuser.setRuCreatingDate(new MKKDateTime(true).toDateString());
							wpuser.setRuBalance(balance.setScale(3, BigDecimal.ROUND_DOWN));
							wpuser.setBalSubjectToRu(plSp.get("TABLE", l, "AMOUNT").toBigDecimal());
							wpuser.setRuBalanceBeforeDeduction(wpuser.getRuBalance());
							wpuser.setRuRefOid(ruInfo.getObjid());
							wpuser.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
							session.save(wpuser);

							// Temettu Islemleri
							String addDefOid = plSp.getAsString("TABLE", l, "ADD_DEF_OID");
							String addDefCode = getAddDefCode(addDefOid);

							// Intifa tanimi olan kiymetler icin mahsup islemi
							// uygulanmiyor.
							// Rehinli kiymetler bakiye tablosundan gelmedigi
							// icin yukarida islenmiyor.
							// Rehin icin Intifa hakki icerigi olup olmadigina
							// bakilacak.

							if (hasDivUsufruct(addDefCode)) {
								// temettu hakki icerikli intifa tanimi bilgisi
								// olan kiymetler icin intifa islemleri
								// listesinde yer alan
								// intifa hakki sahibi yatirimcilarin bilgileri
								// ile hak kullanim bakiyesi olusturulur.
								String addDefRef; // temettu hakki icerikli
													// intifa tanimi sorgusunu
													// cagirmak icin gerekli
													// olan RefNo Ek Tanimdan
													// elde edilir
								addDefRef = addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START + 1);

								SP spSendParams = new SP();
								spSendParams.setServiceName(MksServiceEnum.USUFRUCT_GET_USUFRUCTS);
								spSendParams.put("BAN_REF_NO", addDefRef);
								SP spGetParams = ServiceExecuter.execute(spSendParams);
								for (int t = 0; t < spGetParams.getSize("USUFRCUCT"); t++) {
									String mbrIdOid = spGetParams.getAsString("USUFRCUCT", t, "USUFRUCT_MBR_ID_OID");
									String accOid = spGetParams.getAsString("USUFRCUCT", t, "USUFRUCT_ACC_ID_OID");
									if (balance.compareTo(new BigDecimal(0)) > 0) {
										RightUsers ruIntifa = new RightUsers();
										ruIntifa.setComissionDate(new MKKDateTime(true).toDateString());
										ruIntifa.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
										ruIntifa.setIsinMicOid(ruInfo.getIsinMicOid());
										ruIntifa.setAddDefOid(addDefOid);
										ruIntifa.setMbrIdOid(mbrIdOid);
										ruIntifa.setAccIdOid(accOid);
										ruIntifa.setSubAccIdOid(serbOid);

										SP ratioSp = getRuRatioUsingGrossDividend(accOid,
												rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
												rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
										BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
										String ruOpType = ratioSp.getAsString("OP_TYPE");

										ruIntifa.setRuBalance((balance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
										ruIntifa.setBalSubjectToRu(plSp.get("TABLE", l, "AMOUNT").toBigDecimal());
										ruIntifa.setRuBalanceBeforeDeduction(ruIntifa.getRuBalance());
										ruIntifa.setOpType(ruOpType);
										ruIntifa.setOpStat(RightUsingConstants.GIRIS);
										ruIntifa.setRuRefOid(ruInfo.getObjid());
										ruIntifa.setRuCreatingDate(new MKKDateTime(true).toDateString());
										ruIntifa.setRecordStatus(KSPConstants.STATUS_ACTIVE);
										ruIntifa.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
										ruIntifa.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
										session.save(ruIntifa);

										session.flush();
										HibernateUtil.evict(ruIntifa);
									}
								} // end of for
							}
							else// Intifa tanimi yok
							{
								// Temettu Islemi
								RightUsers divUser = new RightUsers();
								divUser.setComissionDate(new MKKDateTime(true).toDateString());
								divUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

								if (balance.compareTo(new BigDecimal(0)) > 0) {
									String accOid = plSp.getAsString("TABLE", l, "RCV_ACCOUNT");
									divUser.setAccIdOid(
											getKaydiAccountOid(accOid, RightUsingUtil.getAccountFromOid(accOid).getAsString("ACC_CLASS")));
									divUser.setAddDefOid(addDefOid);
									divUser.setIsinMicOid(ruInfo.getIsinMicOid());
									divUser.setMbrIdOid(plSp.getAsString("TABLE", l, "RCV_MEMBER"));
									divUser.setOpStat(RightUsingConstants.GIRIS);
									divUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);

									SP ratioSp = getRuRatioUsingGrossDividend(plSp.getAsString("TABLE", l, "SDR_ACC"),
											rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
											rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
									BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
									String ruOpType = ratioSp.getAsString("OP_TYPE");

									divUser.setOpType(ruOpType);
									divUser.setRuBalance((balance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
									divUser.setBalSubjectToRu(plSp.get("TABLE", l, "AMOUNT").toBigDecimal());
									divUser.setRuBalanceBeforeDeduction(divUser.getRuBalance());
									divUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
									divUser.setRuRefOid(ruInfo.getObjid());
									divUser.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
									divUser.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));

									// Eger, alt hesap numarasi Haciz, Yatirimci
									// Blokaj, Oppose
									// veya Hapis hesabi degilse, serbest olarak
									// dikkate alinir
									divUser.setSubAccIdOid(plSp.getAsString("TABLE", l, "RCV_SUBACCOUNT"));

									// Mahsup Islemi
									// Intifali Kiymetin mahsup islemi
									// olmayacak.
									// bundan dolayi mahsup islemleri Intifasiz
									// ek tanimlar islenirken yapilacak.
									session.save(divUser);
									session.flush();

									// İhraçcı hesaplarında mahsup işlemi
									// yapılmayacak
									if (divUser.getMbrIdOid().equals(ruInfo.getMbrIdOid()))
										continue;

									Query tmpQuery = session.createQuery(
											"select muwi from MahsupUWInvestor muwi where (muwi.isinOid=:isinOid or muwi.isinOid is null)and muwi.micOid=:micOid and muwi.mbrIdOid=:mbrIdOid and (muwi.invAccOid=:invAccOid or muwi.invAccOid is null) and (muwi.addDefOid=:addDefOid or muwi.addDefOid is null)");
									tmpQuery.setParameter("isinOid", mahsupIsinOid);
									tmpQuery.setParameter("micOid", mahsupMicOid);
									tmpQuery.setParameter("mbrIdOid", divUser.getMbrIdOid());
									tmpQuery.setParameter("invAccOid", divUser.getAccIdOid());
									tmpQuery.setParameter("addDefOid", divUser.getAddDefOid());

									tmpIt = tmpQuery.iterate();
									if (tmpIt.hasNext()) {
										session.save(divUser);
										continue;// Yatirimci mahsup istemiyorsa
													// bir sonraki kayda gec.
									}

									BigDecimal wpRatio = ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN);
									BigDecimal dagitilacakTemettu = divUser.getRuBalance();
									BigDecimal toplamBedelliTutari = wpuser.getRuBalance().multiply(wpRatio).multiply(ruwp.getRuPrice());
									BigDecimal kullanilacakBedelliKupon;
									RightUsers newru;

									if (dagitilacakTemettu.compareTo(toplamBedelliTutari) < 1) {
										BigDecimal hesabaGecilecekKiymet = dagitilacakTemettu.divide(ruwp.getRuPrice(), 3, BigDecimal.ROUND_DOWN);
										kullanilacakBedelliKupon = hesabaGecilecekKiymet.divide(ruwp.getRuRatio(), 12, BigDecimal.ROUND_UP)
												.multiply(new BigDecimal("100")).setScale(3, BigDecimal.ROUND_UP);

										// “Dağıtılacak temettü tutarı” sahası
										// sıfırlanır.
										divUser.setRuBalance(new BigDecimal("0"));

										// Durum kodu “ME-Mahsup edildi” olarak
										// güncellenir.
										divUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

										// “Dağıtılacak bedelli adedi” sahası
										// Kullanılacak Bedelli kupon adedi
										// kadar azaltılır
										wpuser.setRuBalance(
												wpuser.getRuBalance().subtract(kullanilacakBedelliKupon).setScale(3, BigDecimal.ROUND_DOWN));

										if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
											newru = new RightUsers();
											newru.setComissionDate(new MKKDateTime(true).toDateString());
											newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
											newru.setIsinMicOid(ruwp.getRuIsinMicOid());
											newru.setAddDefOid(wpuser.getAddDefOid());
											newru.setMbrIdOid(wpuser.getMbrIdOid());
											newru.setAccIdOid(wpuser.getAccIdOid());
											newru.setSubAccIdOid(wpuser.getSubAccIdOid());
											newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
											newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
											newru.setBalSubjectToRu(wpuser.getBalSubjectToRu());
											newru.setOpStat(RightUsingConstants.GIRIS);
											newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
											newru.setRuRefOid(wpuser.getRuRefOid());
											newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
											newru.setBalanceOid(wpuser.getBalanceOid());
											newru.setPlListOid(wpuser.getPlListOid());
											session.save(newru);
											session.update(divUser);
											session.update(wpuser);
										}
									}
									else {
										kullanilacakBedelliKupon = wpuser.getRuBalance();

										// “Dağıtılacak temettü tutarı” sahası
										// Toplam bedelli tutarı kadar
										// azaltılır.
										divUser.setRuBalance(divUser.getRuBalance().subtract(toplamBedelliTutari).setScale(2, BigDecimal.ROUND_UP));

										// “Dağıtılacak bedelli adedi” sahası
										// sıfırlanır.
										wpuser.setRuBalance(new BigDecimal("0"));

										// Durum kodu “ME-Mahsup edildi” olarak
										// güncellenir.
										wpuser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

										BigDecimal hesabaGecilecekKiymet = kullanilacakBedelliKupon.multiply(wpRatio);
										if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
											newru = new RightUsers();
											newru.setComissionDate(new MKKDateTime(true).toDateString());
											newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
											newru.setIsinMicOid(ruwp.getRuIsinMicOid());
											newru.setAddDefOid(wpuser.getAddDefOid());
											newru.setMbrIdOid(divUser.getMbrIdOid());
											newru.setAccIdOid(divUser.getAccIdOid());
											newru.setSubAccIdOid(divUser.getSubAccIdOid());
											newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
											newru.setOpStat(RightUsingConstants.GIRIS);
											newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
											newru.setRuRefOid(divUser.getRuRefOid());
											newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
											newru.setBalSubjectToRu(divUser.getBalSubjectToRu());
											newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
											newru.setBalanceOid(divUser.getBalanceOid());
											newru.setPlListOid(divUser.getPlListOid());
											session.save(newru);
											session.update(divUser);
											session.update(wpuser);
										}
									}
								}
							} // intifa tanimi yok
						}
					} // bakiye var mi kontrolu
					session.flush();
					HibernateUtil.evict(wpuser);
				} // Rehin teminat listesi for dongusu

			} // Mahsup

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Ortakliktan_Cikarma");
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
			// Ortakliktan_Cikarma
			Query squOutQuery = session.createQuery("select squOut from SecRuSqueezeOut squOut where squOut.ruRefOid=:ruRefOid");
			squOutQuery.setParameter("ruRefOid", ruInfo.getObjid());

			it = squOutQuery.iterate();
			if (it.hasNext()) {
				SecRuSqueezeOut squOut = (SecRuSqueezeOut) it.next();

				if (ruInfo.getCapIncDate().equals(today.toString())) {
					// Hak kullandirim ISIN koduna ait sermayesi, bedelli artis
					// miktari kadar azaltılır
					String isinOid = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN_OID");
					incCapital(isinOid, squOut.getSquOutAmount().negate(), spIn.getAsString("MESSAGE_OID"), "HK18");
				}

				// bugun islenmesi gereken hesaplar ((guncel tarih = kayit
				// tarihi && kapali ek tanimlar)|| (guncel tarih=islem tarihi &&
				// acik ek tanimlar)) icin asagidaki islemler yapilir.

				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult starting --- (processSquOutUser)");
				BigDecimal ratePct = null;
				result = pstmt.executeQuery();
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- balanceResult finished --- (processSquOutUser)");
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processSquOutUser starting ---");
				Object[] row;
				while (result.next()) {

					ratePct = (new BigDecimal(100)
							.subtract(RightUsingUtil.controlSquOutForAcccount(ruInfo.getObjid(), result.getString("csd_acc_id_oid"))))
									.divide(new BigDecimal("100"));

					if (ratePct.compareTo(new BigDecimal(0)) > 0) {

						row = new Object[] {
								result.getString("mbr_id_oid"),
								result.getString("csd_acc_id_oid"),
								result.getString("objid"),
								result.getString("add_def_code_oid"),
								result.getString("add_def_code"),
								result.getString("open_close_flag"),
								result.getString("mbr_acc_no"),
								result.getString("sub_acc_code_oid"),
								result.getString("balance"),
								result.getString("sub_acc_code"),
								result.getString("acc_class")
						};
						processSquOutUser(row, ruInfo, today, squOut.getSquOutDecreaseRatio().multiply(ratePct), serbOid,
								KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM);
						processSquOutUser(row, ruInfo, today, squOut.getSquOutNetRatio().multiply(ratePct), serbOid,
								KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET);
					}
				}

				MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processSquOutUser finished ---");

				// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna ait
				// bilgiler bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur
				int accCount = plSp.getSize("TABLE");
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Ortakliktan_Cikarma_RT " + accCount + " record.");
				for (int t = 0; t < accCount; t++) {
					ratePct = (new BigDecimal(100)
							.subtract(RightUsingUtil.controlSquOutForAcccount(ruInfo.getObjid(), plSp.getAsString("TABLE", t, "RCV_ACCOUNT"))))
									.divide(new BigDecimal("100"));

					BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal()
							.multiply(squOut.getSquOutDecreaseRatio().multiply(ratePct).divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), plSp.getAsString("TABLE", t, "ADD_DEF_OID"))) {
							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());
							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
							runew.setIsinMicOid(ruInfo.getIsinMicOid());
							runew.setAddDefOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Saklamaci
																							// Uye
																							// Kodu
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));// Saklamaci
																							// Hesap
																							// No
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));// Saklama
																									// Alt
																									// Hesabi
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setOpType(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuRefOid(ruInfo.getObjid());

							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				} // for accCount

				// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna ait
				// bilgiler bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Ortakliktan_Cikarma_RT " + accCount + " record.");
				for (int t = 0; t < accCount; t++) {
					ratePct = (new BigDecimal(100)
							.subtract(RightUsingUtil.controlSquOutForAcccount(ruInfo.getObjid(), plSp.getAsString("TABLE", t, "RCV_ACCOUNT"))))
									.divide(new BigDecimal("100"));

					BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal()
							.multiply(squOut.getSquOutNetRatio().multiply(ratePct).divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), plSp.getAsString("TABLE", t, "ADD_DEF_OID"))) {
							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());
							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
							runew.setIsinMicOid(ruInfo.getIsinMicOid());
							runew.setAddDefOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Saklamaci
																							// Uye
																							// Kodu
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));// Saklamaci
																							// Hesap
																							// No
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));// Saklama
																									// Alt
																									// Hesabi
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setOpType(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuBalance(accBalance.setScale(2, BigDecimal.ROUND_HALF_UP));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuRefOid(ruInfo.getObjid());

							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				} // for accCount
			}

			// Kupon artırma işlemi "İşlem Tarihi işlemleri"nin en sonunda
			// yapılıyor.
			// Mevcut durumda bedelli, bedelsiz, temettü, mahsup sırasıyla
			// işlemler yapılıyor.
			// Hem mahsup hem de bedelsiz girilmesi durumunda bedelsiz kupon
			// numaraları önce bedelli kupon numaraları sonra artacağı için
			// Bedelsizler artmıyor. (BEDELLI = 4R BEDELSIZ = 5R olduğu durumda
			// önce 5R2yi artırmaya çalışıyor. ancak mahsup işleminden dolayı
			// bedelli kuponlar en son artacağı için
			// henüz 4R'ler 5R olmamış durumda.
			// 5R bulamıyor ve 5Rleri 6R yapamıyor.)

			// hem bedellide hem de bedelsizde kayıt varsa listeleri birleştir,
			// sıraya diz, denominationstan bak.
			if (ruInfo.getTransDate().equals(today.toString())) {
				List bedelliList = ruwpQuery.list();
				List bedelsizList = ruwopQuery.list();

				// Hem bedelsizde hem de bedellide kayıt varsa kupon numaraları
				// birlikte kontrol edilir
				if (bedelliList.size() > 0 && bedelsizList.size() > 0) {
					RuInfoWithPrice ruwp = (RuInfoWithPrice) bedelliList.get(0);
					RuInfoWOPrice ruwop = (RuInfoWOPrice) bedelsizList.get(0);
					if (ruwp.getCouponNo() != null && ruwop.getCouponNo() != null) {
						// Bedelli kupon numaraları bulunur
						String bedelliCoupons = ruwp.getCouponNo();
						// Bedelsiz Kupon Numaraları bulunur
						String bedelsizCoupons = ruwop.getCouponNo();
						String coupons[] = (bedelliCoupons + "," + bedelsizCoupons).split(",");
						Arrays.sort(coupons);
						for (int i = 0; i < coupons.length; i++) {
							SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
							SP spSendParam = new SP();
							spSendParam.put("REF_NO", ruInfo.getRefNo());
							spSendParam.put("RU_TYPE", "BEDELLI + BEDELSIZ");
							spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
							BigDecimal incrementAmount = new BigDecimal(1);
							spSendParam.put("INC_AMOUNT", incrementAmount);
							String couponType = coupons[i].substring(coupons[i].length() - 1);
							String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

							try {
								if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
									spSendParam.put("TEMETTU_COUPON_NO", couponNo);
								else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
									spSendParam.put("RUCHAN_COUPON_NO", couponNo);
								else
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
								SP spCoupon = ServiceExecuter.execute(spSendParam);
								if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								}
							}
							catch (Exception k_ex) {
								MkkLogger.log(MkkLevel.WARN, null, k_ex);
								if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
									spSendParam.remove("MSG_FUNCTION_OID");
								}
								spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
								spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
								RightUsingUtil.makeNotification(spSendParam, new KSPException(k_ex).getCode(), "0", spIn.getAsString("MESSAGE_OID"),
										"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
										"Kupon Güncelleme Hatası", true);
							}

						}
					}

				}

				if (bedelliList.size() > 0 && bedelsizList.size() <= 0) {// Bedelli
																			// Kupon
																			// Numaraları
																			// bir
																			// arttırılır
					RuInfoWithPrice ruwp = (RuInfoWithPrice) bedelliList.get(0);
					if (ruwp.getCouponNo() != null) {
						String coupons[] = ruwp.getCouponNo().split(",");
						Arrays.sort(coupons);
						for (int i = 0; i < coupons.length; i++) {
							SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
							SP spSendParam = new SP();
							spSendParam.put("REF_NO", ruInfo.getRefNo());
							spSendParam.put("RU_TYPE", "BEDELLI");
							spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
							BigDecimal incrementAmount = new BigDecimal(1);
							spSendParam.put("INC_AMOUNT", incrementAmount);
							String couponType = coupons[i].substring(coupons[i].length() - 1);
							String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

							/*
							 * Kupon arttırma işleminde hata alınması durumunda parametrede belirtilen mail adresine bilgi gönderilir ve işleme kupon arttırımı olmadan devdevam edilir.
							 */
							try {
								if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
									spSendParam.put("TEMETTU_COUPON_NO", couponNo);
								else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
									spSendParam.put("RUCHAN_COUPON_NO", couponNo);
								else
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");

								spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
								SP spCoupon = ServiceExecuter.execute(spSendParam);
								if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								}
							}

							catch (Exception e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
								if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
									spSendParam.remove("MSG_FUNCTION_OID");
								}
								spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
								spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
								RightUsingUtil.makeNotification(spSendParam, ErrorConstants.H057_errorCode, "0", spIn.getAsString("MESSAGE_OID"),
										"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
										"Kupon Güncelleme Hatası", true);

							}
						}
					}
				}

				if (bedelsizList.size() > 0 && bedelliList.size() <= 0) {// Bedelsiz
																			// Kupon
																			// Numaraları
																			// bir
																			// arttırılır
					RuInfoWOPrice ruwop = (RuInfoWOPrice) bedelsizList.get(0);
					if (ruwop.getCouponNo() != null) {
						String coupons[] = ruwop.getCouponNo().split(",");
						Arrays.sort(coupons);
						for (int i = 0; i < coupons.length; i++) {
							SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
							SP spSendParam = new SP();
							spSendParam.put("REF_NO", ruInfo.getRefNo());
							spSendParam.put("RU_TYPE", "BEDELSIZ");
							spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
							BigDecimal incrementAmount = new BigDecimal(1);
							spSendParam.put("INC_AMOUNT", incrementAmount);
							String couponType = coupons[i].substring(coupons[i].length() - 1);
							String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

							try {
								if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
									spSendParam.put("TEMETTU_COUPON_NO", couponNo);
								else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
									spSendParam.put("RUCHAN_COUPON_NO", couponNo);
								else
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
								SP spCoupon = ServiceExecuter.execute(spSendParam);
								if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								}
							}
							catch (Exception e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
								if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
									spSendParam.remove("MSG_FUNCTION_OID");
								}
								spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
								spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
								RightUsingUtil.makeNotification(spSendParam, ErrorConstants.H057_errorCode, "0", spIn.getAsString("MESSAGE_OID"),
										"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
										"Kupon Güncelleme Hatası", true);

							}
						}
					}
				}

				if (!isHK118AActive) {
					List temettuList = dividQuery.list();
					if (temettuList.size() > 0) {// Temettü Kupon Numaraları bir
													// arttırılır
						RuInfoDivident rudiv = (RuInfoDivident) temettuList.get(0);
						if (rudiv.getCouponNo() != null) {
							String coupons[] = rudiv.getCouponNo().split(",");
							Arrays.sort(coupons);
							for (int i = 0; i < coupons.length; i++) {
								SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
								SP spSendParam = new SP();
								spSendParam.put("REF_NO", ruInfo.getRefNo());
								spSendParam.put("RU_TYPE", "TEMETTU");
								spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
								BigDecimal incrementAmount = new BigDecimal(1);
								spSendParam.put("INC_AMOUNT", incrementAmount);
								String couponType = coupons[i].substring(coupons[i].length() - 1);
								String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

								try {

									if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
										spSendParam.put("TEMETTU_COUPON_NO", couponNo);
									else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
										spSendParam.put("RUCHAN_COUPON_NO", couponNo);
									else
										throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
									spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
									SP spCoupon = ServiceExecuter.execute(spSendParam);
									if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
										throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
									}
								}
								catch (Exception e) {
									MkkLogger.log(MkkLevel.WARN, null, e);
									if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
										spSendParam.remove("MSG_FUNCTION_OID");
									}
									spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
									spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
									RightUsingUtil.makeNotification(spSendParam, ErrorConstants.H057_errorCode, "0", spIn.getAsString("MESSAGE_OID"),
											"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
											"Kupon Güncelleme Hatası", true);
								}

							}
						}
					}
				}
				else
					MkkLogger.log(MkkLevel.INFO, logPrefix + "HK118 süreci aktif olduğundan dolayı Temettü kupon arttırma işlemleri çalıştırılmadı !");
			}

			// kayitlarin tekrar islenmesini engellemek icin durum kodu kayit tarihi islemlerinden sonra "OL(du)" olarak islem tarihi islemlerinden sonra ise "OK" olarak degistiriliyor.
			if (!(isHK118AActive && ruInfo.hasInfoDivident() 
					&& !(ruInfo.hasInfoWp() || ruInfo.hasCapDecrease() || ruInfo.hasInfoWop() || ruInfo.hasInfoWopII() || ruInfo.hasSqueezeOut()))) {
				if (ruInfo.getCapIncDate().equals(ruInfo.getTransDate()) && ruInfo.getOpStat().equals(RightUsingConstants.ONAY))
					ruInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
				else if (ruInfo.getCapIncDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.ONAY))
					ruInfo.setOpStat(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
				else if (ruInfo.getTransDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI))
					ruInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
			}

			session.update(ruInfo);
			session.flush();
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Entity Count : " + session.getStatistics().getEntityCount());
			MkkLogger.log(MkkLevel.INFO, logPrefix + "--- processOneRuInfo finished ---");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
			HibernateUtil.closeIterator(it);

		}

		return new SP();
	}

	// SERVICE_HK_HK18_PROCESS_ONE_RU_INFO_OLD
	@SuppressWarnings("resource")
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK18_PROCESS_ONE_RU_INFO_OLD)
	public SP processOneRuInfoOld(SP spIn) throws KSPException {
		Session session = null;
		Iterator tmpIt = null;
		Iterator it = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		MKKDateTime today = new MKKDateTime(spIn.getAsString("TODAY"));
		int dayShift = spIn.existsKey("BALANCE_DATE_SHIFT") ? Integer.parseInt(spIn.getAsString("BALANCE_DATE_SHIFT")) : 0;
		try {
			String ruInfosOid = spIn.getAsString("RU_INFOS_OID");
			String addDefOidOfX = spIn.getAsString("X_OID");
			String serbOid = spIn.getAsString("SERB_OID");
			MkkLogger.log(MkkLevel.INFO, "--- processOneRuInfo started --- ruInfosOid : [" + ruInfosOid + "]");

			session = HibernateUtil.getSession();
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, ruInfosOid);

			// Güncel tarih kayıt tarihi ve durumu 'OL' (Kayıt Tarihi İşlemleri
			// Yapıldı) ise
			// bir işlem kuyrukta beklerken tekrar periyodik işlemler
			// çalıştırılmış demektir.
			// mükerrer kayıt oluşmaması açısından bu işlem yapılmamalıdır
			if (ruInfo.getCapIncDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI))
				return new SP();

			// Güncel tarih işlem tarihi ve durumu 'OK' (İşlem Tarihi İşlemleri
			// Yapıldı) ise
			// bir işlem kuyrukta beklerken tekrar periyodik işlemler
			// çalıştırılmış demektir.
			// mükerrer kayıt oluşmaması açısından bu işlem yapılmamalıdır
			if (ruInfo.getTransDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI))
				return new SP();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(ruInfo);
				session.refresh(ruInfo);
				// session.get(p1,p2,LockOptions) kullanılabilirdi. ancak o
				// yöntemin kullanılması durumunda alınacak olan başka bir hata
				// da
				// LockOptions'dan kaynaklanan bir hata olarak throw edilebilir.
				// bu durumu engellemek için session.get ayrı satırda,
				// session.refresh ayrı bir satırda işlendi.
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String mbrId = null;
			SP mbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (mbrIdSP.existsKey("MBR_ID"))
				mbrId = mbrIdSP.getAsString("MBR_ID");

			// Performansi arttirabilmek icin bu sorgu servis olarak alinmadi.
			// burada query olarak hazirlandi.

			// Bakiye tablosundan RHNA ve RHNV alt hesaplari disindaki kayitlar
			// getiriliyor.

			StringBuilder sqlBuffer = new StringBuilder();

			sqlBuffer.append("SELECT ");
			sqlBuffer.append(CacheUtil.getGeneralParamByKeyCode("HK18_SQL_HINT", "").getKeyValue());
			sqlBuffer.append(" accsinmbr3_.mbr_id_oid AS mbr_id_oid,");
			sqlBuffer.append(" balance0_.csd_acc_id_oid AS csd_acc_id_oid,");
			sqlBuffer.append(" balance0_.objid AS objid,");
			sqlBuffer.append(" balance0_.add_def_code_oid AS add_def_code_oid,");
			sqlBuffer.append(" secadditio2_.add_def_code AS add_def_code,");
			sqlBuffer.append(" secadditio2_.open_close_flag AS open_close_flag,");
			sqlBuffer.append(" accsinmbr3_.mbr_acc_no AS mbr_acc_no,");
			sqlBuffer.append(" balance0_.sub_acc_code_oid AS sub_acc_code_oid,");
			sqlBuffer.append(" balance0_.balance AS balance,");
			sqlBuffer.append(" subaccount1_.sub_acc_code AS sub_acc_code");
			sqlBuffer.append(" FROM balances balance0_,");
			sqlBuffer.append(" sub_accounts subaccount1_,");
			sqlBuffer.append(" sec_additional_defs secadditio2_,");
			sqlBuffer.append(" accs_in_mbrs accsinmbr3_");
			sqlBuffer.append(" WHERE     subaccount1_.record_status = 'A'");
			sqlBuffer.append(" AND secadditio2_.record_status = 'A'");
			sqlBuffer.append(" AND accsinmbr3_.record_status = 'A'");
			sqlBuffer.append(" AND (    (balance0_.sub_acc_code_oid = subaccount1_.objid)");
			sqlBuffer.append(" AND (balance0_.add_def_code_oid = secadditio2_.objid)");
			sqlBuffer.append(" AND (balance0_.csd_acc_id_oid = accsinmbr3_.csd_acc_id_oid)");
			sqlBuffer.append(" AND (balance0_.balance > 0)");
			sqlBuffer.append(" AND (balance0_.valid_until > TO_DATE (?, 'YYYYMMDD'))");
			sqlBuffer.append(" AND (balance0_.bal_tarih <= TO_DATE (?, 'YYYYMMDD'))");
			sqlBuffer.append(" AND (balance0_.isin_mic_oid = ?)");
			sqlBuffer.append(" AND (balance0_.is_last IN ('E', 'H')))");
			if (!ruInfo.getAddDefOid().equals(addDefOidOfX))
				sqlBuffer.append(" AND (balance0_.add_def_code_oid = ?)");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlBuffer.toString());

			pstmt.setString(1, MKKDateTimeUtil.addDays(today, dayShift - 1).toString());
			pstmt.setString(2, MKKDateTimeUtil.addDays(today, dayShift - 1).toString());
			pstmt.setString(3, ruInfo.getIsinMicOid());
			if (!ruInfo.getAddDefOid().equals(addDefOidOfX))
				pstmt.setString(4, ruInfo.getAddDefOid());

			MkkLogger.log(MkkLevel.INFO, "--- balanceResult starting ---");
			result = pstmt.executeQuery();
			MkkLogger.log(MkkLevel.INFO, "--- balanceResult finished ---");

			SP plSp = RightUsingUtil.findPlListsFromOldBalanceDetails(ruInfo.getIsinMicOid(),
					(ruInfo.getAddDefOid().equals(addDefOidOfX)) ? "" : ruInfo.getAddDefOid());
			// Bedelli
			Query ruwpQuery = session.createQuery("select ruiwp from RuInfoWithPrice ruiwp where ruiwp.ruRefOid=:ruRefOid");
			ruwpQuery.setParameter("ruRefOid", ruInfo.getObjid());

			if (StringUtils.equals(ruInfo.getMahsup(), KSPConstants.HAYIR)) {
				tmpIt = ruwpQuery.iterate();

				if (tmpIt.hasNext()) {
					RuInfoWithPrice ruwp = (RuInfoWithPrice) tmpIt.next();

					Query rucdQuery = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
					rucdQuery.setParameter("ruRefOid", ruInfo.getObjid());
					it = rucdQuery.iterate();
					RuInfoCapDecrease rucd = null;
					if (it.hasNext())
						rucd = (RuInfoCapDecrease) it.next();
					BigDecimal capDecRatio = new BigDecimal(0);
					boolean capDecExists = false;
					if (null != rucd) {
						capDecRatio = rucd.getCapDecRatio();
						capDecExists = true;
					}
					if (ruInfo.getCapIncDate().equals(today.toString())) {
						// Ihracci uyenin(hesap sinifi 17) havuz hesabi, bedelli
						// hak
						// kullanim sonucunda verilecek ISIN+ADD_DEF bakiyesi
						// Bedelli Artis
						// Miktari kadar artirilir
						String accOid = RightUsingUtil.getAccountOidByClass(mbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);
						if (accOid == null)
							throw new KSPException(TM184_errorCode, "Ihraçcı havuz hesabı bulunamadı");
						String subAccOid = serbOid;
						incBalance(today.toString(), ruInfo.getMbrIdOid(), accOid, subAccOid, ruwp.getRuIsinMicOid(), ruInfo.getAddDefOid(),
								ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "0");

						// Hak kullandirim ISIN koduna ait sermayesi, bedelli
						// artis miktari
						// kadar artirilir
						String isinOid = RightUsingUtil.getIsinMicFromOid(ruwp.getRuIsinMicOid()).getAsString("ISIN_OID");
						incCapital(isinOid, ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "HK18");
					}

					// bugun islenmesi gereken hesaplar ((guncel tarih = kayit
					// tarihi && kapali ek tanimlar)|| (guncel tarih=islem
					// tarihi && acik ek tanimlar)) icin asagidaki islemler
					// yapilir.
					// int count = list.size();
					MkkLogger.log(MkkLevel.INFO, "--- processWpUser starting ---");

					while (result.next()) {
						Object[] row = new Object[] {
								result.getString("mbr_id_oid"),
								result.getString("csd_acc_id_oid"),
								result.getString("objid"),
								result.getString("add_def_code_oid"),
								result.getString("add_def_code"),
								result.getString("open_close_flag"),
								result.getString("mbr_acc_no"),
								result.getString("sub_acc_code_oid"),
								result.getString("balance"),
								result.getString("sub_acc_code"),
								result.getString("acc_class")
						};
						processWpUser(row, ruInfo, today, ruwp, serbOid, capDecExists, capDecRatio);
					}
					MkkLogger.log(MkkLevel.INFO, "--- processWpUser finished ---");

					// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna
					// ait bilgiler
					// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur
					//
					// Bedelli Islemleri yapiliyor
					int accCount = plSp.getSize("TABLE");

					for (int l = 0; l < accCount; l++) {
						BigDecimal balance = plSp.get("TABLE", l, "AMOUNT").toBigDecimal();
						String openCloseFlag = getAddDefOpenFlagFromOid(plSp.getAsString("TABLE", l, "ADD_DEF_OID"));
						if (balance.compareTo(new BigDecimal(0)) > 0) {
							if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
								RightUsers runew = new RightUsers();
								runew.setComissionDate(new MKKDateTime(true).toDateString());

								runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

								runew.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());

								String newAddDefOid = plSp.getAsString("TABLE", l, "ADD_DEF_OID");
								String addDefCode = getAddDefCode(newAddDefOid);

								// Ek tanim intifali ise intifa haricindeki ek
								// tanim dikkate alinacaktir.
								if (hasUsufruct(addDefCode)) {
									String newAddDefCode = "";
									if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
										newAddDefCode = addDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(addDefCode.substring(3)));
									else {
										newAddDefCode = addDefCode.substring(0, 2);
										if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
											newAddDefCode = newAddDefCode.substring(0, 1);
									}
									newAddDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
									if (newAddDefOid == null) {
										SP newAddDefSp = new SP();
										newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
										newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
										newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
										newAddDefSp = ServiceExecuter.execute(newAddDefSp);
										newAddDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
									}
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, newAddDefOid);

								}
								else {
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, addDefCode, newAddDefOid);
								}

								runew.setAddDefOid(newAddDefOid);
								runew.setMbrIdOid(plSp.getAsString("TABLE", l, "RCV_MEMBER"));
								runew.setAccIdOid(plSp.getAsString("TABLE", l, "RCV_ACCOUNT"));
								runew.setSubAccIdOid(plSp.getAsString("TABLE", l, "RCV_SUBACCOUNT"));
								runew.setOpStat(RightUsingConstants.GIRIS);
								runew.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
								runew.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
								runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
								if (capDecExists) {
									BigDecimal decrease = balance
											.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
											.setScale(3, BigDecimal.ROUND_DOWN);
									runew.setRuBalance(balance.subtract(decrease));
								}
								else
									runew.setRuBalance(balance.setScale(3, BigDecimal.ROUND_DOWN));
								runew.setBalSubjectToRu(balance);
								runew.setRuRefOid(ruInfo.getObjid());
								runew.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
								session.save(runew);
								session.flush();

								HibernateUtil.evict(runew);
							}
						} // bakiye var mi kontrolu
					} // Rehin teminat listesi for dongusu

					// TEMERRUT BORC kayitlari icin; asagidaki islemler
					// yapilarak
					// HAK KULLANIM SAHIPLERI listesi olusturulur
					SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
					int count = tmpSp.getSize("LIST");
					for (int i = 0; i < count; i++) {
						BigDecimal accBalance = tmpSp.get("LIST", i, "AMOUNT").toBigDecimal();
						String openCloseFlag = getAddDefOpenFlagFromOid(tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"));
						if (accBalance.compareTo(new BigDecimal(0)) > 0) {
							if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
								RightUsers rUsers = new RightUsers();
								rUsers.setComissionDate(new MKKDateTime(true).toDateString());
								rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

								rUsers.setAccIdOid(tmpSp.getAsString("LIST", i, "ACC_OID"));

								String newAddDefOid = tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID");
								String addDefCode = getAddDefCode(newAddDefOid);

								// Ek tanim intifali ise intifa haricindeki ek
								// tanim dikkate alinacaktir.
								if (hasUsufruct(addDefCode)) {
									String newAddDefCode = "";
									if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
										newAddDefCode = addDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(addDefCode.substring(3)));
									else {
										newAddDefCode = addDefCode.substring(0, 2);
										if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
											newAddDefCode = newAddDefCode.substring(0, 1);
									}
									newAddDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
									if (newAddDefOid == null) {
										SP newAddDefSp = new SP();
										newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
										newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
										newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
										newAddDefSp = ServiceExecuter.execute(newAddDefSp);
										newAddDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
									}
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, newAddDefOid);
								}
								else {
									newAddDefOid = getAddDefCodeOidForBearer(ruInfo, addDefCode, newAddDefOid);
								}

								rUsers.setAddDefOid(newAddDefOid);
								// rUsers.setAddDefOid(tmpSp.getAsString("LIST",i,"ADD_DEF_CODE_OID"));
								rUsers.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
								rUsers.setMbrIdOid(tmpSp.getAsString("LIST", i, "MEMBER_OID"));
								rUsers.setOpStat(RightUsingConstants.GIRIS);

								rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC);

								if (capDecExists) {
									BigDecimal decrease = accBalance
											.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
											.setScale(3, BigDecimal.ROUND_DOWN);
									rUsers.setRuBalance(accBalance.subtract(decrease));
								}
								else
									rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));

								rUsers.setBalSubjectToRu(tmpSp.get("LIST", i, "AMOUNT").toBigDecimal());

								rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
								rUsers.setRuRefOid(ruInfo.getObjid());
								rUsers.setSubAccIdOid(serbOid);
								rUsers.setBalanceOid(tmpSp.getAsString("LIST", i, "OBJID"));
								rUsers.setPlListOid(tmpSp.getAsString("LIST", i, "OBJID"));
								rUsers.setInstIdOid(tmpSp.getAsString("LIST", i, "INST_ID_OID"));
								rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								session.save(rUsers);
								session.flush();

								HibernateUtil.evict(rUsers);
							}
						}
					}
				}
			}

			// Bedelsiz
			Query ruwopQuery = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
			ruwopQuery.setParameter("ruRefOid", ruInfo.getObjid());
			it = ruwopQuery.iterate();
			if (it.hasNext()) {
				RuInfoWOPrice ruwop = (RuInfoWOPrice) it.next();

				// bugun islenmesi gereken hesaplar ((guncel tarih = kayit
				// tarihi && kapali ek tanimlar)|| (guncel tarih=islem tarihi &&
				// acik ek tanimlar)) icin asagidaki islemler yapilir.

				if (ruInfo.getCapIncDate().equals(today.toString())) {
					// Ihracci uyenin(hesap sinifi 17) havuz hesabi, bedelli hak
					// kullanim sonucunda verilecek ISIN+ADD_DEF bakiyesi
					// Bedelli Artis
					// Miktari kadar artirilir
					String accOid = RightUsingUtil.getAccountOidByClass(mbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);
					if (accOid == null)
						throw new KSPException(TM184_errorCode, "Ihraçcı havuz hesabı bulunamadı");
					String subAccOid = serbOid;
					incBalance(today.toString(), ruInfo.getMbrIdOid(), accOid, subAccOid, ruwop.getRuIsinMicOid(), ruInfo.getAddDefOid(),
							ruwop.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "1");

					// Hak kullandirim ISIN koduna ait sermayesi, bedelsiz artis
					// miktari
					// kadar artirilir
					String isinOid = RightUsingUtil.getIsinMicFromOid(ruwop.getRuIsinMicOid()).getAsString("ISIN_OID");
					incCapital(isinOid, ruwop.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "HK18");
				}

				MkkLogger.log(MkkLevel.INFO, "--- balanceResult starting ---");
				result = pstmt.executeQuery();
				MkkLogger.log(MkkLevel.INFO, "--- balanceResult finished ---");
				MkkLogger.log(MkkLevel.INFO, "--- processWopUser starting ---");
				while (result.next()) {
					Object[] row = new Object[] {
							result.getString("mbr_id_oid"),
							result.getString("csd_acc_id_oid"),
							result.getString("objid"),
							result.getString("add_def_code_oid"),
							result.getString("add_def_code"),
							result.getString("open_close_flag"),
							result.getString("mbr_acc_no"),
							result.getString("sub_acc_code_oid"),
							result.getString("balance"),
							result.getString("sub_acc_code"),
							result.getString("acc_class")
					};
					processWopUserOld(row, ruInfo, today, ruwop, serbOid);
				}
				MkkLogger.log(MkkLevel.INFO, "--- processWopUser finished ---");

				// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna ait
				// bilgiler
				// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur
				//

				int accCount = plSp.getSize("TABLE");
				for (int t = 0; t < accCount; t++) {
					BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal()
							.multiply(ruwop.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						String openCloseFlag = getAddDefOpenFlagFromOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
						if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());

							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							runew.setIsinMicOid(ruwop.getRuIsinMicOid());

							String addDefCodeOid = plSp.getAsString("TABLE", t, "ADD_DEF_OID");
							String addDefCode = getAddDefCode(addDefCodeOid);
							runew.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefCodeOid));

							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Saklamaci
																							// Uye
																							// Kodu
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));// Saklamaci
																							// Hesap
																							// No
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));// Saklama
																									// Alt
																									// Hesabi
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setOpType(KSPConstants.RU_OPCODE_BEDELSIZ);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuRefOid(ruInfo.getObjid());
							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				} // for accCount

				// TEMERRUT BORC kayitlari icin; asagidaki islemler yapilarak
				// HAK KULLANIM SAHIPLERI listesi olusturulur
				SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
				int count = tmpSp.getSize("LIST");
				for (int i = 0; i < count; i++) {
					BigDecimal accBalance = tmpSp.get("LIST", i, "AMOUNT").toBigDecimal()
							.multiply(ruwop.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						String openCloseFlag = getAddDefOpenFlagFromOid(tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"));
						if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), openCloseFlag)) {
							RightUsers rUsers = new RightUsers();
							rUsers.setComissionDate(new MKKDateTime(true).toDateString());

							rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							rUsers.setAccIdOid(tmpSp.getAsString("LIST", i, "ACC_OID"));

							String addDefCodeOid = tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID");
							String addDefCode = getAddDefCode(addDefCodeOid);
							rUsers.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefCodeOid));

							rUsers.setIsinMicOid(ruwop.getRuIsinMicOid());
							rUsers.setMbrIdOid(tmpSp.getAsString("LIST", i, "MEMBER_OID"));
							rUsers.setOpStat(RightUsingConstants.GIRIS);

							rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELSIZ_TEMERRUT_BORC);

							rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							rUsers.setBalSubjectToRu(tmpSp.get("LIST", i, "AMOUNT").toBigDecimal());
							rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
							rUsers.setRuRefOid(ruInfo.getObjid());
							rUsers.setSubAccIdOid(serbOid);
							rUsers.setBalanceOid(tmpSp.getAsString("LIST", i, "OBJID"));
							rUsers.setPlListOid(tmpSp.getAsString("LIST", i, "OBJID"));
							rUsers.setInstIdOid(tmpSp.getAsString("LIST", i, "INST_ID_OID"));
							rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(rUsers);
							session.flush();

							HibernateUtil.evict(rUsers);
						}
					}
				} // For Döngüsü

			}

			// Sermaye Azaltimi
			Query rucdQuery = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
			rucdQuery.setParameter("ruRefOid", ruInfo.getObjid());
			it = rucdQuery.iterate();
			if (it.hasNext()) {
				RuInfoCapDecrease rucd = (RuInfoCapDecrease) it.next();

				if (ruInfo.getCapIncDate().equals(today.toString())) {
					// Hak kullandirim ISIN koduna ait sermayesi, bedelli artis
					// miktari
					// kadar azaltılır
					String isinOid = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN_OID");
					incCapital(isinOid, rucd.getCapDecAmount().negate(), spIn.getAsString("MESSAGE_OID"), "HK18");
				}

				// bugun islenmesi gereken hesaplar ((guncel tarih = kayit
				// tarihi && kapali ek tanimlar)|| (guncel tarih=islem tarihi &&
				// acik ek tanimlar)) icin asagidaki islemler yapilir.

				MkkLogger.log(MkkLevel.INFO, "--- balanceResult starting ---");
				result = pstmt.executeQuery();
				MkkLogger.log(MkkLevel.INFO, "--- balanceResult finished ---");
				MkkLogger.log(MkkLevel.INFO, "--- processCDUser starting ---");
				while (result.next()) {
					Object[] row = new Object[] {
							result.getString("mbr_id_oid"),
							result.getString("csd_acc_id_oid"),
							result.getString("objid"),
							result.getString("add_def_code_oid"),
							result.getString("add_def_code"),
							result.getString("open_close_flag"),
							result.getString("mbr_acc_no"),
							result.getString("sub_acc_code_oid"),
							result.getString("balance"),
							result.getString("sub_acc_code"),
							result.getString("acc_class")
					};
					processCDUser(row, ruInfo, today, rucd, serbOid);
				}

				MkkLogger.log(MkkLevel.INFO, "--- processCDUser finished ---");

				// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna ait
				// bilgiler
				// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur

				int accCount = plSp.getSize("TABLE");
				for (int t = 0; t < accCount; t++) {
					BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal()
							.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), plSp.getAsString("TABLE", t, "ADD_DEF_OID"))) {
							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());

							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							runew.setIsinMicOid(ruInfo.getIsinMicOid());
							runew.setAddDefOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Saklamaci
																							// Uye
																							// Kodu
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));// Saklamaci
																							// Hesap
																							// No
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));// Saklama
																									// Alt
																									// Hesabi
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setOpType(KSPConstants.RU_OPCODE_AZALTIM);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRuRefOid(ruInfo.getObjid());

							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				} // for accCount

				// TEMERRUT BORC ve ALACAK kayitlari icin; asagidaki islemler
				// yapilarak
				// HAK KULLANIM SAHIPLERI listesi olusturulur
				SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
				int count = tmpSp.getSize("LIST");
				for (int i = 0; i < count; i++) {
					BigDecimal accBalance = tmpSp.get("LIST", i, "AMOUNT").toBigDecimal()
							.multiply(rucd.getCapDecRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"))) {
							RightUsers rUsers = new RightUsers();
							rUsers.setComissionDate(new MKKDateTime(true).toDateString());

							rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

							rUsers.setAccIdOid(tmpSp.getAsString("LIST", i, "ACC_OID"));
							rUsers.setAddDefOid(tmpSp.getAsString("LIST", i, "ADD_DEF_CODE_OID"));
							rUsers.setIsinMicOid(ruInfo.getIsinMicOid());
							rUsers.setMbrIdOid(tmpSp.getAsString("LIST", i, "MEMBER_OID"));
							rUsers.setOpStat(RightUsingConstants.GIRIS);

							rUsers.setOpType(KSPConstants.RU_OPCODE_SERMAYE_AZALTIM_TEMERRUT_BORC);

							rUsers.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
							rUsers.setBalSubjectToRu(tmpSp.get("LIST", i, "AMOUNT").toBigDecimal());
							rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
							rUsers.setRuRefOid(ruInfo.getObjid());
							rUsers.setSubAccIdOid(serbOid);
							rUsers.setInstIdOid(tmpSp.getAsString("LIST", i, "INST_ID_OID"));
							rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							rUsers.setBalanceOid(tmpSp.getAsString("LIST", i, "OBJID"));
							rUsers.setPlListOid(tmpSp.getAsString("LIST", i, "OBJID"));

							session.save(rUsers);
							session.flush();

							HibernateUtil.evict(rUsers);
						}
					}
				} // For Döngüsü

			}

			// Temettu
			Query dividQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
			dividQuery.setParameter("ruRefOid", ruInfo.getObjid());
			if (StringUtils.equals(ruInfo.getMahsup(), KSPConstants.HAYIR)) {
				it = dividQuery.iterate();

				if (it.hasNext()) {
					RuInfoDivident rudiv = (RuInfoDivident) it.next();

					MkkLogger.log(MkkLevel.INFO, "--- balanceResult starting ---");
					result = pstmt.executeQuery();
					MkkLogger.log(MkkLevel.INFO, "--- balanceResult finished ---");
					MkkLogger.log(MkkLevel.INFO, "--- processDivUser starting ---");
					
					SP ratioSP;
					int index = 1;
					String accIdOid;
					Map<String, SP> ratioSPMap = new HashMap<>();
					while (result.next()) {
						Object[] row = new Object[] {
								result.getString("mbr_id_oid"),
								result.getString("csd_acc_id_oid"),
								result.getString("objid"),
								result.getString("add_def_code_oid"),
								result.getString("add_def_code"),
								result.getString("open_close_flag"),
								result.getString("mbr_acc_no"),
								result.getString("sub_acc_code_oid"),
								result.getString("balance"),
								result.getString("sub_acc_code"),
								result.getString("acc_class")
						};
						
						accIdOid = row[accOidIndex].toString();
						if(!ratioSPMap.containsKey(accIdOid)) {
							ratioSP = getRuRatioUsingGrossDividend(accIdOid,
									rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
									rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
							
							ratioSPMap.put(accIdOid, ratioSP);
						}
						
						MkkLogger.log(MkkLevel.INFO, "processDivUser : processing... " + index + ". record. accIdOid: " + accIdOid);
						
						processDivUser(row, ruInfo, today, rudiv, serbOid, ratioSPMap.get(accIdOid));
						
						index++;
					}
					
					MkkLogger.log(MkkLevel.INFO, "--- processDivUser finished ---");

					// R-T Islem listesinden hak kullanim ISIN+EK tanim koduna
					// ait bilgiler
					// bulunarak HAK KULLANIM SAHIPLERI listesi olusturulur
					//

					int accCount = plSp.getSize("TABLE");
					for (int t = 0; t < accCount; t++) {
						BigDecimal accBalance = plSp.get("TABLE", t, "AMOUNT").toBigDecimal();
						if (accBalance.compareTo(new BigDecimal(0)) > 0) {
							if (!RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), plSp.getAsString("TABLE", t, "ADD_DEF_OID")))
								continue;

							// İntifalı ek tanımlar processDivUser içinde
							// işleniyor.
							if (hasDivUsufruct(getAddDefCode(plSp.getAsString("TABLE", t, "ADD_DEF_OID"))))
								continue;

							RightUsers runew = new RightUsers();
							runew.setComissionDate(new MKKDateTime(true).toDateString());
							runew.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
							runew.setIsinMicOid(ruInfo.getIsinMicOid());
							runew.setAddDefOid(plSp.getAsString("TABLE", t, "ADD_DEF_OID"));
							runew.setMbrIdOid(plSp.getAsString("TABLE", t, "RCV_MEMBER"));// Ihracci
																							// uye
							runew.setAccIdOid(plSp.getAsString("TABLE", t, "RCV_ACCOUNT"));
							runew.setSubAccIdOid(plSp.getAsString("TABLE", t, "RCV_SUBACCOUNT"));
							runew.setOpStat(RightUsingConstants.GIRIS);
							runew.setPlListOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));

							SP ratioSp = getRuRatioUsingGrossDividend(plSp.getAsString("TABLE", t, "SDR_ACC"),
									rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
									rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
							BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
							String ruOpType = ratioSp.getAsString("OP_TYPE");

							runew.setOpType(ruOpType);
							runew.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
							runew.setBalSubjectToRu(plSp.get("TABLE", t, "AMOUNT").toBigDecimal());
							runew.setRuCreatingDate(new MKKDateTime(true).toDateString());
							runew.setRuRefOid(ruInfo.getObjid());
							runew.setBalanceOid(plSp.getAsString("TABLE", t, "PL_LIST_OID"));
							runew.setRecordStatus(KSPConstants.STATUS_ACTIVE);

							session.save(runew);
							session.flush();

							HibernateUtil.evict(runew);
						}
					}
				}
			}

			// Mahsup
			if (StringUtils.equals(ruInfo.getMahsup(), KSPConstants.EVET)) {
				RuInfoDivident rudiv = (RuInfoDivident) dividQuery.iterate().next();
				RuInfoWithPrice ruwp = (RuInfoWithPrice) ruwpQuery.iterate().next();
				SP spTmp = RightUsingUtil.getIsinMicFromOid(ruwp.getRuIsinMicOid());
				String wpIsinOid = spTmp.getAsString("ISIN_OID");

				spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
				String mahsupIsinOid = spTmp.getAsString("ISIN_OID");
				String mahsupMicOid = spTmp.getAsString("MIC_OID");

				if (ruInfo.getCapIncDate().equals(today.toString())) {
					// Ihracci uyenin(hesap sinifi 17) havuz hesabi, bedelli hak
					// kullanim sonucunda verilecek ISIN+ADD_DEF bakiyesi
					// Bedelli Artis
					// Miktari kadar artirilir
					String accOid = RightUsingUtil.getAccountOidByClass(mbrId, KSPConstants.IHRACCI_HAVUZ_HESABI);
					if (accOid == null)
						throw new KSPException(TM184_errorCode, "Ihraçcı havuz hesabı bulunamadı");
					String subAccOid = serbOid;
					incBalance(today.toString(), ruInfo.getMbrIdOid(), accOid, subAccOid, ruwp.getRuIsinMicOid(), ruInfo.getAddDefOid(),
							ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "1");

					// Hak kullandirim ISIN koduna ait sermayesi, bedelli artis
					// miktari
					// kadar artirilir
					incCapital(wpIsinOid, ruwp.getIncAmount(), spIn.getAsString("MESSAGE_OID"), "HK18");
				}

				MkkLogger.log(MkkLevel.INFO, "--- balanceResult starting ---");
				result = pstmt.executeQuery();
				MkkLogger.log(MkkLevel.INFO, "--- balanceResult finished ---");
				MkkLogger.log(MkkLevel.INFO, "--- mahsup starting ---");
				while (result.next()) {
					Object[] row = new Object[] {
							result.getString("mbr_id_oid"),
							result.getString("csd_acc_id_oid"),
							result.getString("objid"),
							result.getString("add_def_code_oid"),
							result.getString("add_def_code"),
							result.getString("open_close_flag"),
							result.getString("mbr_acc_no"),
							result.getString("sub_acc_code_oid"),
							result.getString("balance"),
							result.getString("sub_acc_code"),
							result.getString("acc_class")
					};

					RightUsers wpUser = new RightUsers();
					wpUser.setComissionDate(new MKKDateTime(true).toDateString());

					wpUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

					RightUsers divUser = new RightUsers();
					divUser.setComissionDate(new MKKDateTime(true).toDateString());
					BigDecimal accBalance = new BigDecimal(row[balanceIndex].toString());
					if (accBalance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTime(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(),
								row[openCloseFlagIndex].toString())) {
							// Bedelli Islemleri (Mahsup Icin)
							String accOid = row[accOidIndex].toString();
							String mbrOid = row[mbrOidIndex].toString();
							String accClass = row[accClassIndex].toString();

							if (!row[accNoIndex].toString().equals("IHRACH")) {
								if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
										!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
										!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {
									wpUser.setAccIdOid(getKaydiAccountOid(accOid, accClass));
									String addDefCode;
									String addDefOid = row[addDefOidIndex].toString();
									addDefCode = row[addDefCodeIndex].toString();

									// Ek tanim intifali ise intifa haricindeki
									// ek tanim dikkate alinacaktir.
									if (!hasUsufruct(addDefCode)) {
										wpUser.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefOid));
									}
									else {
										String newAddDefCode = "";
										if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
											newAddDefCode = addDefCode.substring(0, 3).concat(RightUsingConstants.X.concat(addDefCode.substring(4)));
										else {
											newAddDefCode = addDefCode.substring(0, 2);
											if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
												newAddDefCode = newAddDefCode.substring(0, 1);
										}
										addDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
										if (addDefOid == null) {
											SP newAddDefSp = new SP();
											newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
											newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
											newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
											newAddDefSp = ServiceExecuter.execute(newAddDefSp);
											addDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
										}
										addDefOid = getAddDefCodeOidForBearer(ruInfo, newAddDefCode, addDefOid);
										wpUser.setAddDefOid(addDefOid);
									}

									wpUser.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
									wpUser.setMbrIdOid(mbrOid);
									wpUser.setOpStat(RightUsingConstants.GIRIS);
									wpUser.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
									wpUser.setRuBalance(accBalance.setScale(3, BigDecimal.ROUND_DOWN));
									wpUser.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
									wpUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
									wpUser.setRuRefOid(ruInfo.getObjid());
									wpUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
									wpUser.setBalanceOid(row[balanceOidIndex].toString());

									// Eger, alt hesap numarasi Haciz, Yatirimci
									// Blokaj, Oppose
									// veya Hapis hesabi degilse, serbest olarak
									// dikkate alinir
									if (!row[subAccCodeIndex].toString().equals(KSPConstants.YATIRIMCI_BLOKAJ) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
										wpUser.setSubAccIdOid(serbOid);
									}
									else
										wpUser.setSubAccIdOid(row[subAccOidIndex].toString());

									session.save(wpUser);
								}
							}
						}
					}

					if (RightUsingUtil.isProcessTimeByAddDefCode(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[addDefCodeIndex].toString(), row[openCloseFlagIndex].toString())) {
						String accOid = row[accOidIndex].toString();
						String accClass = row[accClassIndex].toString();

						if (!row[accNoIndex].toString().equals("IHRACH")) {
							if (new BigDecimal(row[balanceIndex].toString()).compareTo(new BigDecimal(0)) > 0) {
								String addDefOid = row[addDefOidIndex].toString();
								String addDefCode = row[addDefCodeIndex].toString();

								if (hasDivUsufruct(addDefCode)) {
									if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {

										// temettu hakki icerikli intifa tanimi
										// bilgisi olan kiymetler icin intifa
										// islemleri listesinde yer alan
										// intifa hakki sahibi yatirimcilarin
										// bilgileri ile hak kullanim bakiyesi
										// olusturulur.
										String addDefRef; // temettu hakki
															// icerikli intifa
															// tanimi sorgusunu
															// cagirmak icin
															// gerekli olan
															// RefNo Ek Tanimdan
															// elde edilir
										addDefRef = addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START + 1);

										SP spSendParams = new SP();
										spSendParams.setServiceName(MksServiceEnum.USUFRUCT_GET_USUFRUCTS);
										spSendParams.put("BAN_REF_NO", addDefRef);
										SP spGetParams = ServiceExecuter.execute(spSendParams);
										for (int l = 0; l < spGetParams.getSize("USUFRCUCT"); l++) {
											String mbrIdOid = spGetParams.getAsString("USUFRCUCT", l, "USUFRUCT_MBR_ID_OID");
											String accOid1 = spGetParams.getAsString("USUFRCUCT", l, "USUFRUCT_ACC_ID_OID");
											accBalance = new BigDecimal(row[balanceIndex].toString());
											if (accBalance.compareTo(new BigDecimal(0)) > 0) {
												RightUsers ruIntifa = new RightUsers();
												ruIntifa.setComissionDate(new MKKDateTime(true).toDateString());
												ruIntifa.setIsinMicOid(ruInfo.getIsinMicOid());
												ruIntifa.setAddDefOid(addDefOid);
												ruIntifa.setMbrIdOid(mbrIdOid);
												ruIntifa.setAccIdOid(accOid1);
												ruIntifa.setSubAccIdOid(serbOid);
												ruIntifa.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

												SP ratioSp = getRuRatioUsingGrossDividend(accOid,
														rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
														rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
												BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
												String ruOpType = ratioSp.getAsString("OP_TYPE");

												ruIntifa.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
												ruIntifa.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
												ruIntifa.setOpType(ruOpType);
												ruIntifa.setOpStat(RightUsingConstants.GIRIS);
												ruIntifa.setRuRefOid(ruInfo.getObjid());
												ruIntifa.setRuCreatingDate(new MKKDateTime(true).toDateString());
												ruIntifa.setRecordStatus(KSPConstants.STATUS_ACTIVE);
												ruIntifa.setBalanceOid(row[balanceOidIndex].toString());
												session.save(ruIntifa);
												session.flush();

												HibernateUtil.evict(ruIntifa);
											}
										} // end of for

									}
								}
								else // intifa tanimi yok
								{
									if (!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_VERILEN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.REHIN_ALINAN_KIYMETLER) &&
											!row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {

										accBalance = new BigDecimal(row[balanceIndex].toString());
										if (accBalance.compareTo(new BigDecimal(0)) > 0) {
											divUser.setAccIdOid(getKaydiAccountOid(accOid, accClass));
											divUser.setAddDefOid(addDefOid);
											divUser.setIsinMicOid(ruInfo.getIsinMicOid());
											divUser.setMbrIdOid(row[mbrOidIndex].toString());
											divUser.setOpStat(RightUsingConstants.GIRIS);
											divUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
											divUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

											SP ratioSp = getRuRatioUsingGrossDividend(accOid,
													rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
													rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
											BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
											String ruOpType = ratioSp.getAsString("OP_TYPE");

											divUser.setOpType(ruOpType);
											divUser.setRuBalance((accBalance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
											divUser.setBalSubjectToRu(new BigDecimal(row[balanceIndex].toString()));
											divUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
											divUser.setRuRefOid(ruInfo.getObjid());
											divUser.setBalanceOid(row[balanceOidIndex].toString());

											// Eger, alt hesap numarasi Haciz,
											// Yatirimci Blokaj, Oppose
											// veya Hapis hesabi degilse,
											// serbest olarak dikkate alinir
											if (!row[subAccCodeIndex].toString().equals(KSPConstants.YATIRIMCI_BLOKAJ) &&
													!row[subAccCodeIndex].toString().equals(KSPConstants.HAPIS_HESABI) &&
													!row[subAccCodeIndex].toString().equals(KSPConstants.OPPOSE_ALT_HESABI)) {
												divUser.setSubAccIdOid(serbOid);
											}
											else {
												divUser.setSubAccIdOid(row[subAccOidIndex].toString());
											}

											// Mahsup Islemi
											// Intifali Kiymetin mahsup islemi
											// olmayacak.
											// bundan dolayi mahsup islemleri
											// Intifasiz ek tanimlar islenirken
											// yapilacak.

											session.save(divUser);
											session.flush();

											// İhraçcı hesaplarında mahsup
											// işlemi yapılmayacak
											if (divUser.getMbrIdOid().equals(ruInfo.getMbrIdOid())) {
												session.flush();
												HibernateUtil.evict(wpUser);
												HibernateUtil.evict(divUser);
												continue;
											}

											Query tmpQuery = session.createQuery("select muwi from MahsupUWInvestor muwi " +
													"where (muwi.isinOid=:isinOid or muwi.isinOid is null) " +
													"and muwi.micOid=:micOid " +
													"and muwi.mbrIdOid=:mbrIdOid " +
													"and (muwi.invAccOid=:invAccOid or muwi.invAccOid is null) " +
													"and (muwi.addDefOid=:addDefOid or muwi.addDefOid is null)");
											tmpQuery.setParameter("isinOid", mahsupIsinOid);
											tmpQuery.setParameter("micOid", mahsupMicOid);
											tmpQuery.setParameter("mbrIdOid", divUser.getMbrIdOid());
											tmpQuery.setParameter("invAccOid", divUser.getAccIdOid());
											tmpQuery.setParameter("addDefOid", divUser.getAddDefOid());
											tmpQuery.setMaxResults(1);

											tmpIt = null;
											tmpIt = tmpQuery.iterate();
											if (tmpIt.hasNext()) {
												session.flush();
												HibernateUtil.evict(wpUser);
												HibernateUtil.evict(divUser);
												continue;// Yatirimci mahsup
															// istemiyorsa bir
															// sonraki kayda
															// gec.
											}
											tmpQuery = null;

											BigDecimal dagitilacakTemettu = divUser.getRuBalance();// Yatirimcinin
																									// temettu
																									// bakiyesi*temettu
																									// orani//temettu
																									// orani
																									// brut
																									// veya
																									// net
																									// olabiliyor.
											BigDecimal toplamBedelliTutari = wpUser.getRuBalance()
													.multiply(ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN))
													.multiply(ruwp.getRuPrice());
											BigDecimal kullanilacakBedelliKupon;
											RightUsers newru;

											divUser.setRuBalanceBeforeDeduction(divUser.getRuBalance());
											wpUser.setRuBalanceBeforeDeduction(wpUser.getRuBalance());
											if (dagitilacakTemettu.compareTo(toplamBedelliTutari) < 1) {// dağıtılacak
																										// temettü
																										// <
																										// toplam
																										// bedelli
																										// tutarı
												BigDecimal hesabaGecilecekKiymet = dagitilacakTemettu.divide(ruwp.getRuPrice(), 3,
														BigDecimal.ROUND_DOWN);
												kullanilacakBedelliKupon = hesabaGecilecekKiymet.divide(ruwp.getRuRatio(), 5, BigDecimal.ROUND_UP)
														.multiply(new BigDecimal("100")).setScale(3, BigDecimal.ROUND_UP);

												// Dağıtılacak temettü tutarı
												// sahası sıfırlanır.
												divUser.setRuBalance(new BigDecimal("0"));

												// Durum Kodu ME Mahsup Edildi
												// olarak güncellenir.
												divUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

												// “Dağıtılacak bedelli adedi”
												// sahası Kullanılacak Bedelli
												// kupon adedi kadar azaltılır.
												wpUser.setRuBalance(
														wpUser.getRuBalance().subtract(kullanilacakBedelliKupon).setScale(3, BigDecimal.ROUND_DOWN));

												if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
													newru = new RightUsers();
													newru.setComissionDate(new MKKDateTime(true).toDateString());
													newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
													newru.setIsinMicOid(ruwp.getRuIsinMicOid());
													newru.setAddDefOid(wpUser.getAddDefOid());
													newru.setMbrIdOid(wpUser.getMbrIdOid());
													newru.setAccIdOid(wpUser.getAccIdOid());
													newru.setSubAccIdOid(wpUser.getSubAccIdOid());
													newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
													newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
													newru.setBalSubjectToRu(wpUser.getBalSubjectToRu());
													newru.setOpStat(RightUsingConstants.GIRIS);
													newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
													newru.setRuRefOid(wpUser.getRuRefOid());
													newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
													newru.setBalanceOid(wpUser.getBalanceOid());
													session.update(divUser);
													session.update(wpUser);
													session.save(newru);
												}
											}
											else {
												BigDecimal wpRatio = ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN);
												kullanilacakBedelliKupon = wpUser.getRuBalance();

												// “Dağıtılacak temettü tutarı”
												// sahası Toplam bedelli tutarı
												// kadar azaltılır.
												divUser.setRuBalance(
														(divUser.getRuBalance().subtract(toplamBedelliTutari)).setScale(2, BigDecimal.ROUND_DOWN));

												// “Dağıtılacak bedelli adedi”
												// sahası sıfırlanır.
												wpUser.setRuBalance(new BigDecimal("0"));

												// Durum kodu “ME-Mahsup edildi”
												// olarak güncellenir.
												wpUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

												BigDecimal hesabaGecilecekKiymet = kullanilacakBedelliKupon.multiply(wpRatio);
												if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
													newru = new RightUsers();
													newru.setComissionDate(new MKKDateTime(true).toDateString());
													newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
													newru.setIsinMicOid(ruwp.getRuIsinMicOid());
													newru.setAddDefOid(wpUser.getAddDefOid());// mahsup
																								// sonucu
																								// verilecek
																								// olan
																								// kıymetler
																								// intifasız
																								// ek
																								// tanıma
																								// verilir.
													newru.setMbrIdOid(divUser.getMbrIdOid());
													newru.setAccIdOid(divUser.getAccIdOid());
													newru.setSubAccIdOid(divUser.getSubAccIdOid());
													newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
													newru.setOpStat(RightUsingConstants.GIRIS);
													newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
													newru.setRuRefOid(divUser.getRuRefOid());
													newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
													newru.setBalSubjectToRu(divUser.getBalSubjectToRu());
													newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
													newru.setBalanceOid(divUser.getBalanceOid());
													session.update(divUser);
													session.update(wpUser);
													session.save(newru);
												}
											}
										}
									}
								} // intifa tanimi yok
							}
						}
					}

					if (row[subAccCodeIndex].toString().equals(KSPConstants.HACZ)) {
						if (RightUsingUtil.isProcessTimeByAddDefCode(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), row[addDefCodeIndex].toString(), row[openCloseFlagIndex].toString()))
							processHCUser(row, ruInfo.getIsinMicOid(), ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN),
									rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), ruInfo.getObjid(),
									ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), ruwp.getRuRuchanIsinMicOid(),
									rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN), mahsupIsinOid, mahsupMicOid,
									ruwp, serbOid, ruInfo.getMbrIdOid(), ruInfo);
					}

					session.flush();
					HibernateUtil.evict(wpUser);
					HibernateUtil.evict(divUser);
				}
				MkkLogger.log(MkkLevel.INFO, "--- mahsup finished ---");

				// TEMERRUT BORC ve ALACAK kayitlari icin; asagidaki islemler
				// yapilarak
				// HAK KULLANIM SAHIPLERI listesi olusturulur
				SP tmpSp = getTemerrutList(ruInfo.getIsinMicOid(), ruInfo.getAddDefOid(), today.toString());
				int count = tmpSp.getSize("LIST");
				for (int l = 0; l < count; l++) {
					BigDecimal amount = tmpSp.get("LIST", l, "AMOUNT").toBigDecimal();
					if (amount.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), tmpSp.getAsString("LIST", l, "ADD_DEF_CODE_OID"))) {
							RightUsers rUsers = new RightUsers();
							rUsers.setComissionDate(new MKKDateTime(true).toDateString());
							rUsers.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
							rUsers.setAccIdOid(tmpSp.getAsString("LIST", l, "ACC_OID"));
							String _adcoid = tmpSp.getAsString("LIST", l, "ADD_DEF_CODE_OID");
							String _adc = getAddDefCode(_adcoid);
							rUsers.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, _adc, _adcoid));

							rUsers.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
							rUsers.setMbrIdOid(tmpSp.getAsString("LIST", l, "MEMBER_OID"));
							rUsers.setOpStat(RightUsingConstants.GIRIS);

							rUsers.setOpType(KSPConstants.RU_OPCODE_BEDELLI_TEMERRUT_BORC);

							rUsers.setRuBalance(amount.setScale(3, BigDecimal.ROUND_DOWN));
							rUsers.setBalSubjectToRu(tmpSp.get("LIST", l, "AMOUNT").toBigDecimal());
							rUsers.setRuCreatingDate(new MKKDateTime(true).toDateString());
							rUsers.setRuRefOid(ruInfo.getObjid());
							rUsers.setSubAccIdOid(serbOid);
							rUsers.setBalanceOid(tmpSp.getAsString("LIST", l, "OBJID"));
							rUsers.setPlListOid(tmpSp.getAsString("LIST", l, "OBJID"));
							rUsers.setInstIdOid(tmpSp.getAsString("LIST", l, "INST_ID_OID"));
							rUsers.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(rUsers);
							session.flush();

							HibernateUtil.evict(rUsers);
						}
					}
				}

				int accCount = plSp.getSize("TABLE");

				// Rehin İşlemleri
				for (int l = 0; l < accCount; l++) {
					RightUsers wpuser = new RightUsers();
					wpuser.setComissionDate(new MKKDateTime(true).toDateString());
					wpuser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

					BigDecimal balance = plSp.get("TABLE", l, "AMOUNT").toBigDecimal();
					if (balance.compareTo(new BigDecimal(0)) > 0) {
						if (RightUsingUtil.isProcessTimeByAddDefOid(ruInfo.getCapIncDate(), ruInfo.getTransDate(), today.toString(), plSp.getAsString("TABLE", l, "ADD_DEF_OID"))) {
							// Bedelli Islemleri
							wpuser.setIsinMicOid(ruwp.getRuRuchanIsinMicOid());
							String _adcoid = plSp.getAsString("TABLE", l, "ADD_DEF_OID");
							String _adc = getAddDefCode(_adcoid);
							wpuser.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, _adc, _adcoid));

							wpuser.setMbrIdOid(plSp.getAsString("TABLE", l, "RCV_MEMBER"));
							wpuser.setAccIdOid(plSp.getAsString("TABLE", l, "RCV_ACCOUNT"));
							wpuser.setSubAccIdOid(plSp.getAsString("TABLE", l, "RCV_SUBACCOUNT"));
							wpuser.setOpStat(RightUsingConstants.GIRIS);
							wpuser.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
							wpuser.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
							wpuser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							wpuser.setRuCreatingDate(new MKKDateTime(true).toDateString());
							wpuser.setRuBalance(balance.setScale(3, BigDecimal.ROUND_DOWN));
							wpuser.setBalSubjectToRu(plSp.get("TABLE", l, "AMOUNT").toBigDecimal());
							wpuser.setRuBalanceBeforeDeduction(wpuser.getRuBalance());
							wpuser.setRuRefOid(ruInfo.getObjid());
							wpuser.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
							session.save(wpuser);
							session.flush();

							// Temettu Islemleri
							String addDefOid = plSp.getAsString("TABLE", l, "ADD_DEF_OID");
							String addDefCode = getAddDefCode(addDefOid);

							// Intifa tanimi olan kiymetler icin mahsup islemi
							// uygulanmiyor.
							// Rehinli kiymetler bakiye tablosundan gelmedigi
							// icin yukarida islenmiyor.
							// Rehin icin Intifa hakki icerigi olup olmadigina
							// bakilacak.

							if (hasDivUsufruct(addDefCode)) {
								// temettu hakki icerikli intifa tanimi bilgisi
								// olan kiymetler icin intifa islemleri
								// listesinde yer alan
								// intifa hakki sahibi yatirimcilarin bilgileri
								// ile hak kullanim bakiyesi olusturulur.
								String addDefRef; // temettu hakki icerikli
													// intifa tanimi sorgusunu
													// cagirmak icin gerekli
													// olan RefNo Ek Tanimdan
													// elde edilir
								addDefRef = addDefCode.substring(RightUsingConstants.ADD_DEF_REF_START + 1);

								SP spSendParams = new SP();
								spSendParams.setServiceName(MksServiceEnum.USUFRUCT_GET_USUFRUCTS);
								spSendParams.put("BAN_REF_NO", addDefRef);
								SP spGetParams = ServiceExecuter.execute(spSendParams);
								for (int t = 0; t < spGetParams.getSize("USUFRCUCT"); t++) {
									String mbrIdOid = spGetParams.getAsString("USUFRCUCT", t, "USUFRUCT_MBR_ID_OID");
									String accOid = spGetParams.getAsString("USUFRCUCT", t, "USUFRUCT_ACC_ID_OID");
									if (balance.compareTo(new BigDecimal(0)) > 0) {
										RightUsers ruIntifa = new RightUsers();
										ruIntifa.setComissionDate(new MKKDateTime(true).toDateString());
										ruIntifa.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
										ruIntifa.setIsinMicOid(ruInfo.getIsinMicOid());
										ruIntifa.setAddDefOid(addDefOid);
										ruIntifa.setMbrIdOid(mbrIdOid);
										ruIntifa.setAccIdOid(accOid);
										ruIntifa.setSubAccIdOid(serbOid);

										SP ratioSp = getRuRatioUsingGrossDividend(accOid,
												rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
												rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
										BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
										String ruOpType = ratioSp.getAsString("OP_TYPE");

										ruIntifa.setRuBalance((balance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
										ruIntifa.setBalSubjectToRu(plSp.get("TABLE", l, "AMOUNT").toBigDecimal());
										ruIntifa.setRuBalanceBeforeDeduction(ruIntifa.getRuBalance());
										ruIntifa.setOpType(ruOpType);
										ruIntifa.setOpStat(RightUsingConstants.GIRIS);
										ruIntifa.setRuRefOid(ruInfo.getObjid());
										ruIntifa.setRuCreatingDate(new MKKDateTime(true).toDateString());
										ruIntifa.setRecordStatus(KSPConstants.STATUS_ACTIVE);
										ruIntifa.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
										ruIntifa.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
										session.save(ruIntifa);
										session.flush();

										HibernateUtil.evict(ruIntifa);
									}
								} // end of for
							}
							else// Intifa tanimi yok
							{
								// Temettu Islemi
								RightUsers divUser = new RightUsers();
								divUser.setComissionDate(new MKKDateTime(true).toDateString());
								divUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

								if (balance.compareTo(new BigDecimal(0)) > 0) {
									String accOid = plSp.getAsString("TABLE", l, "RCV_ACCOUNT");
									divUser.setAccIdOid(
											getKaydiAccountOid(accOid, RightUsingUtil.getAccountFromOid(accOid).getAsString("ACC_CLASS")));
									divUser.setAddDefOid(addDefOid);
									divUser.setIsinMicOid(ruInfo.getIsinMicOid());
									divUser.setMbrIdOid(plSp.getAsString("TABLE", l, "RCV_MEMBER"));
									divUser.setOpStat(RightUsingConstants.GIRIS);
									divUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);

									SP ratioSp = getRuRatioUsingGrossDividend(plSp.getAsString("TABLE", l, "SDR_ACC"),
											rudiv.getDividentRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP),
											rudiv.getDividentBrutRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP));
									BigDecimal temettuRatio = ratioSp.get("TEMETTU_RATIO").toBigDecimal();
									String ruOpType = ratioSp.getAsString("OP_TYPE");

									divUser.setOpType(ruOpType);
									divUser.setRuBalance((balance.multiply(temettuRatio)).setScale(2, BigDecimal.ROUND_HALF_UP));
									divUser.setBalSubjectToRu(plSp.get("TABLE", l, "AMOUNT").toBigDecimal());
									divUser.setRuBalanceBeforeDeduction(divUser.getRuBalance());
									divUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
									divUser.setRuRefOid(ruInfo.getObjid());
									divUser.setBalanceOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));
									divUser.setPlListOid(plSp.getAsString("TABLE", l, "PL_LIST_OID"));

									// Eger, alt hesap numarasi Haciz, Yatirimci
									// Blokaj, Oppose
									// veya Hapis hesabi degilse, serbest olarak
									// dikkate alinir
									divUser.setSubAccIdOid(plSp.getAsString("TABLE", l, "RCV_SUBACCOUNT"));

									// Mahsup Islemi
									// Intifali Kiymetin mahsup islemi
									// olmayacak.
									// bundan dolayi mahsup islemleri Intifasiz
									// ek tanimlar islenirken yapilacak.
									session.save(divUser);
									session.flush();

									// İhraçcı hesaplarında mahsup işlemi
									// yapılmayacak
									if (divUser.getMbrIdOid().equals(ruInfo.getMbrIdOid()))
										continue;

									Query tmpQuery = session.createQuery(
											"select muwi from MahsupUWInvestor muwi where (muwi.isinOid=:isinOid or muwi.isinOid is null)and muwi.micOid=:micOid and muwi.mbrIdOid=:mbrIdOid and (muwi.invAccOid=:invAccOid or muwi.invAccOid is null) and (muwi.addDefOid=:addDefOid or muwi.addDefOid is null)");
									tmpQuery.setParameter("isinOid", mahsupIsinOid);
									tmpQuery.setParameter("micOid", mahsupMicOid);
									tmpQuery.setParameter("mbrIdOid", divUser.getMbrIdOid());
									tmpQuery.setParameter("invAccOid", divUser.getAccIdOid());
									tmpQuery.setParameter("addDefOid", divUser.getAddDefOid());

									tmpIt = tmpQuery.iterate();
									if (tmpIt.hasNext()) {
										session.save(divUser);
										continue;// Yatirimci mahsup istemiyorsa
													// bir sonraki kayda gec.
									}

									BigDecimal wpRatio = ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN);
									BigDecimal dagitilacakTemettu = divUser.getRuBalance();
									BigDecimal toplamBedelliTutari = wpuser.getRuBalance().multiply(wpRatio).multiply(ruwp.getRuPrice());
									BigDecimal kullanilacakBedelliKupon;
									RightUsers newru;

									if (dagitilacakTemettu.compareTo(toplamBedelliTutari) < 1) {
										BigDecimal hesabaGecilecekKiymet = dagitilacakTemettu.divide(ruwp.getRuPrice(), 3, BigDecimal.ROUND_DOWN);
										kullanilacakBedelliKupon = hesabaGecilecekKiymet.divide(ruwp.getRuRatio(), 12, BigDecimal.ROUND_UP)
												.multiply(new BigDecimal("100")).setScale(3, BigDecimal.ROUND_UP);

										// “Dağıtılacak temettü tutarı” sahası
										// sıfırlanır.
										divUser.setRuBalance(new BigDecimal("0"));

										// Durum kodu “ME-Mahsup edildi” olarak
										// güncellenir.
										divUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

										// “Dağıtılacak bedelli adedi” sahası
										// Kullanılacak Bedelli kupon adedi
										// kadar azaltılır
										wpuser.setRuBalance(
												wpuser.getRuBalance().subtract(kullanilacakBedelliKupon).setScale(3, BigDecimal.ROUND_DOWN));

										if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
											newru = new RightUsers();
											newru.setComissionDate(new MKKDateTime(true).toDateString());
											newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
											newru.setIsinMicOid(ruwp.getRuIsinMicOid());
											newru.setAddDefOid(wpuser.getAddDefOid());
											newru.setMbrIdOid(wpuser.getMbrIdOid());
											newru.setAccIdOid(wpuser.getAccIdOid());
											newru.setSubAccIdOid(wpuser.getSubAccIdOid());
											newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
											newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
											newru.setBalSubjectToRu(wpuser.getBalSubjectToRu());
											newru.setOpStat(RightUsingConstants.GIRIS);
											newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
											newru.setRuRefOid(wpuser.getRuRefOid());
											newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
											newru.setBalanceOid(wpuser.getBalanceOid());
											newru.setPlListOid(wpuser.getPlListOid());
											session.save(newru);
											session.update(divUser);
											session.update(wpuser);
											session.flush();

											HibernateUtil.evict(newru);
											HibernateUtil.evict(divUser);
											HibernateUtil.evict(wpuser);
										}
									}
									else {
										kullanilacakBedelliKupon = wpuser.getRuBalance();

										// “Dağıtılacak temettü tutarı” sahası
										// Toplam bedelli tutarı kadar
										// azaltılır.
										divUser.setRuBalance(divUser.getRuBalance().subtract(toplamBedelliTutari).setScale(2, BigDecimal.ROUND_UP));

										// “Dağıtılacak bedelli adedi” sahası
										// sıfırlanır.
										wpuser.setRuBalance(new BigDecimal("0"));

										// Durum kodu “ME-Mahsup edildi” olarak
										// güncellenir.
										wpuser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

										BigDecimal hesabaGecilecekKiymet = kullanilacakBedelliKupon.multiply(wpRatio);
										if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
											newru = new RightUsers();
											newru.setComissionDate(new MKKDateTime(true).toDateString());
											newru.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
											newru.setIsinMicOid(ruwp.getRuIsinMicOid());
											newru.setAddDefOid(wpuser.getAddDefOid());
											newru.setMbrIdOid(divUser.getMbrIdOid());
											newru.setAccIdOid(divUser.getAccIdOid());
											newru.setSubAccIdOid(divUser.getSubAccIdOid());
											newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
											newru.setOpStat(RightUsingConstants.GIRIS);
											newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
											newru.setRuRefOid(divUser.getRuRefOid());
											newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
											newru.setBalSubjectToRu(divUser.getBalSubjectToRu());
											newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
											newru.setBalanceOid(divUser.getBalanceOid());
											newru.setPlListOid(divUser.getPlListOid());
											session.save(newru);
											session.update(divUser);
											session.update(wpuser);
											session.flush();

											HibernateUtil.evict(newru);
											HibernateUtil.evict(divUser);
											HibernateUtil.evict(wpuser);
										}
									}
								}
							} // intifa tanimi yok
						}

					} // bakiye var mi kontrolu

				} // Rehin teminat listesi for dongusu

			} // Mahsup

			// Kupon artırma işlemi "İşlem Tarihi işlemleri"nin en sonunda
			// yapılıyor.
			// Mevcut durumda bedelli, bedelsiz, temettü, mahsup sırasıyla
			// işlemler yapılıyor.
			// Hem mahsup hem de bedelsiz girilmesi durumunda bedelsiz kupon
			// numaraları önce bedelli kupon numaraları sonra artacağı için
			// Bedelsizler artmıyor. (BEDELLI = 4R BEDELSIZ = 5R olduğu durumda
			// önce 5R2yi artırmaya çalışıyor. ancak mahsup işleminden dolayı
			// bedelli kuponlar en son artacağı için
			// henüz 4R'ler 5R olmamış durumda.
			// 5R bulamıyor ve 5Rleri 6R yapamıyor.)

			// hem bedellide hem de bedelsizde kayıt varsa listeleri birleştir,
			// sıraya diz, denominationstan bak.
			if (ruInfo.getTransDate().equals(today.toString())) {
				List bedelliList = ruwpQuery.list();
				List bedelsizList = ruwopQuery.list();

				// Hem bedelsizde hem de bedellide kayıt varsa kupon numaraları
				// birlikte kontrol edilir
				if (bedelliList.size() > 0 && bedelsizList.size() > 0) {
					RuInfoWithPrice ruwp = (RuInfoWithPrice) bedelliList.get(0);
					RuInfoWOPrice ruwop = (RuInfoWOPrice) bedelsizList.get(0);
					if (ruwp.getCouponNo() != null && ruwop.getCouponNo() != null) {
						// Bedelli kupon numaraları bulunur
						String bedelliCoupons = ruwp.getCouponNo();
						// Bedelsiz Kupon Numaraları bulunur
						String bedelsizCoupons = ruwop.getCouponNo();
						String coupons[] = (bedelliCoupons + "," + bedelsizCoupons).split(",");
						Arrays.sort(coupons);
						for (int i = 0; i < coupons.length; i++) {
							SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
							SP spSendParam = new SP();
							spSendParam.put("REF_NO", ruInfo.getRefNo());
							spSendParam.put("RU_TYPE", "BEDELLI + BEDELSIZ");
							spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
							BigDecimal incrementAmount = new BigDecimal(1);
							spSendParam.put("INC_AMOUNT", incrementAmount);
							String couponType = coupons[i].substring(coupons[i].length() - 1);
							String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

							try {
								if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
									spSendParam.put("TEMETTU_COUPON_NO", couponNo);
								else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
									spSendParam.put("RUCHAN_COUPON_NO", couponNo);
								else
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
								SP spCoupon = ServiceExecuter.execute(spSendParam);
								if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								}
							}
							catch (Exception ex) {
								MkkLogger.log(MkkLevel.WARN, null, ex);
								if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
									spSendParam.remove("MSG_FUNCTION_OID");
								}
								spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
								spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
								RightUsingUtil.makeNotification(spSendParam, new KSPException(ex).getCode(), "0", spIn.getAsString("MESSAGE_OID"),
										"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
										"Kupon Güncelleme Hatası", true);
							}
						}
					}

				}

				if (bedelliList.size() > 0 && bedelsizList.size() <= 0) {// Bedelli
																			// Kupon
																			// Numaraları
																			// bir
																			// arttırılır
					RuInfoWithPrice ruwp = (RuInfoWithPrice) bedelliList.get(0);
					if (ruwp.getCouponNo() != null) {
						String coupons[] = ruwp.getCouponNo().split(",");
						Arrays.sort(coupons);
						for (int i = 0; i < coupons.length; i++) {
							SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
							SP spSendParam = new SP();
							spSendParam.put("REF_NO", ruInfo.getRefNo());
							spSendParam.put("RU_TYPE", "BEDELLI");
							spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
							BigDecimal incrementAmount = new BigDecimal(1);
							spSendParam.put("INC_AMOUNT", incrementAmount);
							String couponType = coupons[i].substring(coupons[i].length() - 1);
							String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

							/*
							 * Kupon arttırma işleminde hata alınması durumunda parametrede belirtilen mail adresine bilgi gönderilir ve işleme kupon arttırımı olmadan devdevam edilir.
							 */
							try {
								if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
									spSendParam.put("TEMETTU_COUPON_NO", couponNo);
								else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
									spSendParam.put("RUCHAN_COUPON_NO", couponNo);
								else
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");

								spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
								SP spCoupon = ServiceExecuter.execute(spSendParam);
								if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								}
							}

							catch (Exception e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
								if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
									spSendParam.remove("MSG_FUNCTION_OID");
								}
								spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
								spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
								RightUsingUtil.makeNotification(spSendParam, ErrorConstants.H057_errorCode, "0", spIn.getAsString("MESSAGE_OID"),
										"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
										"Kupon Güncelleme Hatası", true);

							}
						}
					}
				}

				if (bedelsizList.size() > 0 && bedelliList.size() <= 0) {// Bedelsiz
																			// Kupon
																			// Numaraları
																			// bir
																			// arttırılır
					RuInfoWOPrice ruwop = (RuInfoWOPrice) bedelsizList.get(0);
					if (ruwop.getCouponNo() != null) {
						String coupons[] = ruwop.getCouponNo().split(",");
						Arrays.sort(coupons);
						for (int i = 0; i < coupons.length; i++) {
							SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
							SP spSendParam = new SP();
							spSendParam.put("REF_NO", ruInfo.getRefNo());
							spSendParam.put("RU_TYPE", "BEDELSIZ");
							spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
							BigDecimal incrementAmount = new BigDecimal(1);
							spSendParam.put("INC_AMOUNT", incrementAmount);
							String couponType = coupons[i].substring(coupons[i].length() - 1);
							String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

							try {
								if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
									spSendParam.put("TEMETTU_COUPON_NO", couponNo);
								else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
									spSendParam.put("RUCHAN_COUPON_NO", couponNo);
								else
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
								SP spCoupon = ServiceExecuter.execute(spSendParam);
								if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								}
							}
							catch (Exception e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
								if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
									spSendParam.remove("MSG_FUNCTION_OID");
								}
								spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
								spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
								RightUsingUtil.makeNotification(spSendParam, ErrorConstants.H057_errorCode, "0", spIn.getAsString("MESSAGE_OID"),
										"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
										"Kupon Güncelleme Hatası", true);

							}
						}
					}
				}

				List temettuList = dividQuery.list();
				if (temettuList.size() > 0) {// Temettü Kupon Numaraları bir
												// arttırılır
					RuInfoDivident rudiv = (RuInfoDivident) temettuList.get(0);
					if (rudiv.getCouponNo() != null) {
						String coupons[] = rudiv.getCouponNo().split(",");
						Arrays.sort(coupons);
						for (int i = 0; i < coupons.length; i++) {
							SP spTmp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
							SP spSendParam = new SP();
							spSendParam.put("REF_NO", ruInfo.getRefNo());
							spSendParam.put("RU_TYPE", "TEMETTU");
							spSendParam.put("ISIN", spTmp.getAsString("ISIN"));
							BigDecimal incrementAmount = new BigDecimal(1);
							spSendParam.put("INC_AMOUNT", incrementAmount);
							String couponType = coupons[i].substring(coupons[i].length() - 1);
							String couponNo = coupons[i].substring(0, coupons[i].length() - 1);

							try {

								if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
									spSendParam.put("TEMETTU_COUPON_NO", couponNo);
								else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
									spSendParam.put("RUCHAN_COUPON_NO", couponNo);
								else
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								spSendParam.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
								SP spCoupon = ServiceExecuter.execute(spSendParam);
								if (spCoupon.get("RESULT").toInteger() < 0 || spCoupon.get("RESULT").toInteger() == 0) {
									throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
								}
							}
							catch (Exception e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
								if (spSendParam.existsKey("MSG_FUNCTION_OID")) {
									spSendParam.remove("MSG_FUNCTION_OID");
								}
								spSendParam.put("PURPOSE", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
								spSendParam.put("TYPE", KSPConstants.HAK_KULLANIM);
								RightUsingUtil.makeNotification(spSendParam, ErrorConstants.H057_errorCode, "0", spIn.getAsString("MESSAGE_OID"),
										"MKK", RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
										"Kupon Güncelleme Hatası", true);
							}

						}
					}
				}

			}

			// kayitlarin tekrar islenmesini engellemek icin
			// durum kodu kayit tarihi islemlerinden sonra "OL(du)" olarak islem
			// tarihi islemlerinden sonra ise "OK" olarak degistiriliyor.
			if (ruInfo.getCapIncDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.ONAY))
				ruInfo.setOpStat(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
			else if (ruInfo.getTransDate().equals(today.toString()) && ruInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI))
				ruInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);

			session.update(ruInfo);
			session.flush();
			MkkLogger.log(MkkLevel.INFO, "--- processOneRuInfo finished --- ruInfosOid : [" + ruInfosOid + "]");
			HibernateUtil.evict(ruInfo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
			HibernateUtil.closeIterator(it);

		}

		return new SP();
	}

	private static void processHCUser(Object[] row, String isinMicOid, BigDecimal wpRatio, BigDecimal ratio, String ruRefOid, String ruCreatingDate,
			String ruProcessingDate, String today, String verilecekIsinMic, BigDecimal brutRatio, String isinOid, String micOid, RuInfoWithPrice ruwp,
			String serbOid, String ihrMbrIdOid, RightUsingInfo ruInfo) throws KSPException {
		Iterator tmpIt = null;
		try {
			Session session = HibernateUtil.getSession();

			SP hcListSp = getHCListByAccOid(row[accOidIndex].toString(), isinMicOid, String.valueOf(row[addDefOidIndex]));

			MkkLogger.log(MkkLevel.INFO, "processHCUser >> hcListSp.size: " + hcListSp.getSize("TABLE"));
			
			for (int l = 0; l < hcListSp.getSize("TABLE"); ++l) {
				if (hcListSp.getAsString("TABLE", l, "MKK_HC_ISIN_MIC_OID").equals(isinMicOid)
						&& hcListSp.getAsString("TABLE", l, "MKK_HC_ADD_DEF_OID").equals(row[addDefOidIndex])
						&& hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {
					// Bedelli Islemleri
					RightUsers wpUser = new RightUsers();
					wpUser.setComissionDate(new MKKDateTime(true).toDateString());
					wpUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
					String addDefCode = row[addDefCodeIndex].toString();

					String addDefOid = row[addDefOidIndex].toString();
					// Ek tanim intifali ise intifa haricindeki ek tanim dikkate
					// alinacaktir.
					if (!hasUsufruct(addDefCode)) {
						wpUser.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, addDefCode, addDefOid));

					}
					else {
						String newAddDefCode = "";
						if (addDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
							newAddDefCode = addDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(addDefCode.substring(3)));
						else {
							newAddDefCode = addDefCode.substring(0, 2);
							if (newAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
								newAddDefCode = newAddDefCode.substring(0, 1);
						}
						addDefOid = RightUsingUtil.getAddDefOid(newAddDefCode);
						if (addDefOid == null) {
							SP newAddDefSp = new SP();
							newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
							newAddDefSp.put("OLD_ADD_DEF_CODE", addDefCode);
							newAddDefSp.put("NEW_ADD_DEF_CODE", newAddDefCode);
							newAddDefSp = ServiceExecuter.execute(newAddDefSp);
							addDefOid = newAddDefSp.getAsString("NEW_ADD_DEF_CODE_OID");
						}
						wpUser.setAddDefOid(getAddDefCodeOidForBearer(ruInfo, newAddDefCode, addDefOid));
					}

					wpUser.setIsinMicOid(verilecekIsinMic);
					wpUser.setMbrIdOid(row[mbrOidIndex].toString());
					wpUser.setAccIdOid(row[accOidIndex].toString());
					wpUser.setPlListOid(hcListSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"));
					wpUser.setSubAccIdOid(row[subAccOidIndex].toString());
					wpUser.setRuBalance((hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal()).setScale(3, BigDecimal.ROUND_DOWN));
					wpUser.setRuBalanceBeforeDeduction(wpUser.getRuBalance());
					wpUser.setBalSubjectToRu(hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal());
					wpUser.setOpType(KSPConstants.RU_OPCODE_BEDELLI);
					wpUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
					wpUser.setRuRefOid(ruRefOid);
					wpUser.setOpStat(RightUsingConstants.GIRIS);
					wpUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					wpUser.setBalanceOid(hcListSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"));

					// Temettu Islemleri
					RightUsers divUser = new RightUsers();

					divUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

					divUser.setComissionDate(new MKKDateTime(true).toDateString());
					divUser.setIsinMicOid(isinMicOid);
					divUser.setAddDefOid(row[addDefOidIndex].toString());
					divUser.setMbrIdOid(row[mbrOidIndex].toString());
					divUser.setAccIdOid(row[accOidIndex].toString());
					divUser.setPlListOid(hcListSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"));
					divUser.setSubAccIdOid(
							RightUsingUtil.getSubAccountFromCode(getSubAccCodeBySubDivision(hcListSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"))));

					SP ratioSp = getRuRatioUsingGrossDividend(row[accOidIndex].toString(), ratio, brutRatio);

					divUser.setRuBalanceBeforeDeduction(
							(hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal().multiply(ratioSp.get("TEMETTU_RATIO").toBigDecimal()))
									.setScale(2, BigDecimal.ROUND_HALF_UP));
					divUser.setRuBalance(divUser.getRuBalanceBeforeDeduction());
					divUser.setBalSubjectToRu(hcListSp.get("TABLE", l, "MKK_HC_AMOUNT").toBigDecimal());
					divUser.setOpType(ratioSp.getAsString("OP_TYPE"));
					divUser.setRuCreatingDate(new MKKDateTime(true).toDateString());
					divUser.setRuRefOid(ruRefOid);
					divUser.setOpStat(RightUsingConstants.GIRIS);
					divUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					divUser.setBalanceOid(hcListSp.getAsString("TABLE", l, "MKK_HC_LIST_OID"));

					if (hasDivUsufruct(row[addDefCodeIndex].toString())) {
						// Temettu icerikli intifa hakki var ise mahsup
						// sozkonusu degildir.
						divUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
						session.save(wpUser);
						session.save(divUser);
						session.flush();

						HibernateUtil.evict(divUser);
						HibernateUtil.evict(wpUser);
						continue;
					}
					// Mahsup Islemi
					// Intifali Kiymetin mahsup islemi olmayacak.
					// bundan dolayi mahsup islemleri Intifasiz ek tanimlar
					// islenirken yapilacak.

					Query tmpQuery = session.createQuery(
							"select muwi from MahsupUWInvestor muwi where (muwi.isinOid=:isinOid or muwi.isinOid is null)and muwi.micOid=:micOid and muwi.mbrIdOid=:mbrIdOid and (muwi.invAccOid=:invAccOid or muwi.invAccOid is null) and (muwi.addDefOid=:addDefOid or muwi.addDefOid is null)");
					tmpQuery.setParameter("isinOid", isinOid);
					tmpQuery.setParameter("micOid", micOid);
					tmpQuery.setParameter("mbrIdOid", divUser.getMbrIdOid());
					tmpQuery.setParameter("invAccOid", divUser.getAccIdOid());
					tmpQuery.setParameter("addDefOid", divUser.getAddDefOid());

					tmpIt = tmpQuery.iterate();
					if (tmpIt.hasNext()) {
						divUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
						session.save(divUser);
						session.save(wpUser);
						HibernateUtil.evict(divUser);
						HibernateUtil.evict(wpUser);
						continue;// Yatirimci mahsup istemiyorsa bir sonraki
									// kayda gec.
					}
					// İhraçcı hesaplarında mahsup işlemi yapılmayacak
					if (divUser.getMbrIdOid().equals(ihrMbrIdOid)) {
						HibernateUtil.evict(divUser);
						HibernateUtil.evict(wpUser);
						continue;
					}

					BigDecimal dagitilacakTemettu = divUser.getRuBalance();
					BigDecimal toplamBedelliTutari = wpUser.getRuBalance().multiply(wpRatio).multiply(ruwp.getRuPrice());
					BigDecimal kullanilacakBedelliKupon;
					RightUsers newru;

					if (dagitilacakTemettu.compareTo(toplamBedelliTutari) < 1) {
						BigDecimal hesabaGecilecekKiymet = dagitilacakTemettu.divide(ruwp.getRuPrice(), 3, BigDecimal.ROUND_DOWN);
						kullanilacakBedelliKupon = hesabaGecilecekKiymet.divide(ruwp.getRuRatio(), 5, BigDecimal.ROUND_UP)
								.multiply(new BigDecimal("100")).setScale(3, BigDecimal.ROUND_UP);

						// “Dağıtılacak temettü tutarı” sahası sıfırlanır.
						divUser.setRuBalance(new BigDecimal("0"));

						// Durum kodu “ME-Mahsup edildi” olarak güncellenir.
						divUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

						// “Dağıtılacak bedelli adedi” sahası Kullanılacak
						// Bedelli kupon adedi kadar azaltılır
						wpUser.setRuBalance(wpUser.getRuBalance().subtract(kullanilacakBedelliKupon));

						if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
							newru = new RightUsers();
							newru.setComissionDate(new MKKDateTime(true).toDateString());
							newru.setIsinMicOid(ruwp.getRuIsinMicOid());
							newru.setAddDefOid(wpUser.getAddDefOid());
							newru.setMbrIdOid(wpUser.getMbrIdOid());
							newru.setAccIdOid(wpUser.getAccIdOid());
							newru.setSubAccIdOid(wpUser.getSubAccIdOid());
							newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
							newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
							newru.setBalSubjectToRu(wpUser.getBalSubjectToRu());
							newru.setOpStat(RightUsingConstants.GIRIS);
							newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
							newru.setRuRefOid(ruRefOid);
							newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							newru.setBalanceOid(wpUser.getBalanceOid());
							newru.setPlListOid(wpUser.getPlListOid());
							newru.setMkkDistFlag(wpUser.getMkkDistFlag());
							session.save(newru);
							session.save(divUser);
							session.save(wpUser);
							session.flush();

							HibernateUtil.evict(divUser);
							HibernateUtil.evict(wpUser);
						}
					}
					else {
						kullanilacakBedelliKupon = wpUser.getRuBalance();

						// “Dağıtılacak temettü tutarı” sahası Toplam bedelli
						// tutarı kadar azaltılır.
						divUser.setRuBalance(divUser.getRuBalance().subtract(toplamBedelliTutari));

						// “Dağıtılacak bedelli adedi” sahası sıfırlanır.
						wpUser.setRuBalance(new BigDecimal("0"));

						// Durum kodu “ME-Mahsup edildi” olarak güncellenir.
						wpUser.setOpStat(RightUsingConstants.MAHSUP_EDILDI);

						BigDecimal hesabaGecilecekKiymet = kullanilacakBedelliKupon
								.multiply(ruwp.getRuRatio().divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));

						if (hesabaGecilecekKiymet.compareTo(new BigDecimal(0)) > 0) {
							newru = new RightUsers();
							newru.setComissionDate(new MKKDateTime(true).toDateString());
							newru.setIsinMicOid(ruwp.getRuIsinMicOid());
							newru.setAddDefOid(wpUser.getAddDefOid());
							newru.setMbrIdOid(divUser.getMbrIdOid());
							newru.setAccIdOid(divUser.getAccIdOid());
							newru.setSubAccIdOid(divUser.getSubAccIdOid());
							newru.setOpType(KSPConstants.RU_OPCODE_TEMETTU_MAHSUP);
							newru.setOpStat(RightUsingConstants.GIRIS);
							newru.setRuCreatingDate(new MKKDateTime(true).toDateString());
							newru.setRuRefOid(ruRefOid);
							newru.setRuBalance(hesabaGecilecekKiymet.setScale(3, BigDecimal.ROUND_DOWN));
							newru.setBalSubjectToRu(divUser.getBalSubjectToRu());
							newru.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							newru.setBalanceOid(divUser.getBalanceOid());
							newru.setPlListOid(divUser.getPlListOid());
							newru.setMkkDistFlag(divUser.getMkkDistFlag());
							session.save(newru);
							session.save(divUser);
							session.save(wpUser);
							session.flush();

							HibernateUtil.evict(divUser);
							HibernateUtil.evict(wpUser);
						}
					}
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(tmpIt);
		}
	}

	/*
	 * Temerrüt Listesini SP olarak döner.
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param date
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	private static final SP getTemerrutList(String isinMicOid, String addDefCodeOid, String date) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SDD_GET_INV_SEC_DEFAULTS);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("SETTLEMENT_DATE", date);
		String addDefCode = getAddDefCode(addDefCodeOid);
		if (addDefCode != null && !addDefCode.equals("") && !addDefCode.equals(RightUsingConstants.RIGHT_USING_ADD_DEF))
			spIn.put("ADD_DEF_CODE_OID", addDefCodeOid);
		return ServiceExecuter.execute(spIn);
	}

	/*
	 * accOid'si verilen hesabın bakiyesini arttırır ya da azaltır. bu işlemi talimatlar ile yapar.
	 * 
	 * @param today
	 * 
	 * @param mbrIdOid
	 * 
	 * @param accOid
	 * 
	 * @param subAccOid
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param incAmount
	 * 
	 * @param msgIdOid
	 * 
	 * @param msgSeqNo
	 * 
	 * @throws KSPException
	 */
	private static final void incBalance(String today, String mbrIdOid, String accOid, String subAccOid, String isinMicOid, String addDefCodeOid,
			BigDecimal incAmount, String msgIdOid, String msgSeqNo) throws KSPException {
		RightUsingUtil.createInstruction(today, "", mbrIdOid, "", accOid, RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST), subAccOid,
				isinMicOid, addDefCodeOid, incAmount, KSPConstants.HAK_KULLANIM_HAVUZ_BAKIYESI_ARTIRIM, msgIdOid, msgSeqNo,
				RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
	}

	/*
	 * ISIN'a ait SERMAYE'yi arttırır.
	 * 
	 * @param isinOid
	 * 
	 * @param incAmount
	 * 
	 * @throws KSPException
	 */
	private static final void incCapital(String isinOid, BigDecimal incAmount, String msgIdOid, String channel) throws KSPException {
		SP spIn = new SP();
		BigDecimal capital = RightUsingUtil.getIsinCapital(isinOid);

		capital = capital.add(incAmount);

		spIn.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ISIN_CAPITAL);
		spIn.put("ISIN", RightUsingUtil.getIsinCode(isinOid));
		spIn.put("CAPITAL", capital);
		spIn.put("MSG_ID_OID", msgIdOid);
		spIn.put("MSG_FUNCTION_OID", RightUsingUtil.getMsgFunctionOid(KSPConstants.BATCH_MSG_TYPE, RightUsingConstants.PURPOSE_HK18_BATCH));
		spIn.put("MSG_PURPOSE", "Sermaye Artırım");
		spIn.put("CHANNEL", channel);
		ServiceExecuter.execute(spIn);
	}

	// B.Kapalı ise ve SEC_RU_INFO listesindeki yeni kıymet nev?i bilgisi dolu
	// ise; Ek tanım kodu ve yeni kıymet nev?i bilgileri ile Menkul Kıymet
	// İşlemlerinden-Sermaye Artırım Ek Tanım Belirlenmesi servisi çağrılır.
	// Servisten dönen ektanım kullanılır.
	private static String getAddDefCodeOidForBearer(RightUsingInfo info, String addDefCode, String oldAddefCodeOid) throws KSPException {
		String nomineeBearer = info.getNewNomineeBearer();
		if (null != nomineeBearer && !nomineeBearer.equals("") && KSPConstants.HAYIR.equals(getAddDefOpenFlagFromOid(oldAddefCodeOid))) {
			return RightUsingUtil.getCapIncAddDefOidForBearer(addDefCode, nomineeBearer);
		}

		return oldAddefCodeOid;

	}
	
	private static String getAddDefCode(String addDefOid) throws KSPException {
		SecAdditionalDef addDef = CacheHelper.getCacheByOid(addDefOid, SecAdditionalDef.class);
		if (addDef != null)
			return addDef.getAddDefCode();
		else
			return RightUsingUtil.getAddDefCode(addDefOid);
	}
	
	public static String getAddDefOpenFlagFromOid(String addDefOid) throws KSPException{
		SecAdditionalDef addDef = CacheHelper.getCacheByOid(addDefOid, SecAdditionalDef.class);
		if (addDef != null)
			return addDef.getOpenCloseFlag();
		else
			return RightUsingUtil.getAddDefOpenFlagFromOid(addDefOid);
	}

	public static void default_validator(SP inSp) throws KSPException {
	}
	
}