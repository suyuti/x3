package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DBScriptRun;
import tr.com.mkk.ksp.rightusing.orm.RightUserCandidate;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HK118 implements ErrorConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK_118_PROCESS)
	public SP process(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			MKKDateTime today = new MKKDateTime(true);
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(RightUsingConstants.GENERAL_PARAM_HK118_PACKAGE_SIZE, "100"));

			Session session = HibernateUtil.getSession();

			// Check DB_SCRIPT_RUNS table for OBD and SRC scripts
			StringBuilder dbScriptQueryBuilder = new StringBuilder();
			dbScriptQueryBuilder.append("select run from DBScriptDef def, DBScriptRun run ");
			dbScriptQueryBuilder.append(" where run.dbScriptDefOid = def.objid ");
			dbScriptQueryBuilder.append("   and def.scriptCode in (:scriptCodes) ");
			dbScriptQueryBuilder.append("   and run.runDate = to_date(:today, 'yyyymmdd') ");
			dbScriptQueryBuilder.append("   and run.runStat = :succeeded");

			Query<DBScriptRun> dbScriptQuery = session.createQuery(dbScriptQueryBuilder.toString());
			dbScriptQuery.setParameterList("scriptCodes", new String[] { RightUsingConstants.OLD_BALANCE_DETAILS_SCRIPT, RightUsingConstants.SEC_RIGHT_CANDIDATES_SCRIPT });
			dbScriptQuery.setParameter("today", today.toDateString());
			dbScriptQuery.setParameter("succeeded", RightUsingConstants.DB_SCRIPT_RUN_SUCCEEDED);
			List<DBScriptRun> list = dbScriptQuery.list();
			if (list.size() < 2)
				throw new KSPException(ErrorConstants.Y308_errorCode, "DB scripti için başarılı kayıt bulunamadı!");

			// Get SEC_RIGHT_CANDIDATES records for today and contains only Divident
			StringBuilder ruCandidateQueryBuilder = new StringBuilder();
			ruCandidateQueryBuilder.append("select ruCandidate.ruInfoOid, ruCandidate.objid from RightUserCandidate ruCandidate, RightUsingInfo ruInfo ");
			ruCandidateQueryBuilder.append(" where ruInfo.objid = ruCandidate.ruInfoOid ");
			ruCandidateQueryBuilder.append("   and ruInfo.hasInfoDivident = 'Y' ");
			ruCandidateQueryBuilder.append("   and ruCandidate.ruDate = :today ");
			ruCandidateQueryBuilder.append("   and ruCandidate.opStat = :opStatGR ");
			ruCandidateQueryBuilder.append("   and (ruCandidate.ruType = '15' or ruCandidate.ruType = '16')");				
			ruCandidateQueryBuilder.append(" order by ruCandidate.ruInfoOid ");

			Query<Object[]> ruCandidateQuery = session.createQuery(ruCandidateQueryBuilder.toString());
			ruCandidateQuery.setParameter("today", today.getTime());
			ruCandidateQuery.setParameter("opStatGR", RightUsingConstants.GIRIS);

			List<Object[]> ruCandidateList = ruCandidateQuery.list();

			String ruRefOid;
			String ruCandidateOid;

			// Group records with ruRefOid for packaging
			Map<String, List<String>> ruInfoRecordMap = new HashMap<>();
			for (Object[] row : ruCandidateList) {
				ruRefOid = String.valueOf(row[0]);
				ruCandidateOid = String.valueOf(row[1]);

				if (!ruInfoRecordMap.containsKey(ruRefOid))
					ruInfoRecordMap.put(ruRefOid, new ArrayList<>());

				// Append ruCandidateOid
				ruInfoRecordMap.get(ruRefOid).add(ruCandidateOid);
			}

			String ruInfoOid = "";
			RuInfoDivident ruInfoDiv;
			RightUsingInfo rightUsingInfo;
			int totalRecordCount = 0;
			for (Entry<String, List<String>> ruInfoRecords : ruInfoRecordMap.entrySet()) {
				ruInfoOid = ruInfoRecords.getKey();
				ruInfoDiv = RightUsingUtil.getRUInfoDividentByRuRefOid(ruInfoOid);
				
				rightUsingInfo = session.get(RightUsingInfo.class, ruInfoOid);

				// Common parameters
				spIn.put(RightUsingConstants.PARAM_KEY_RU_INFO_OID, ruInfoOid);
				spIn.put(RightUsingConstants.PARAM_KEY_RU_DIV_NET_RATIO, ruInfoDiv.getDividentRatio());
				spIn.put(RightUsingConstants.PARAM_KEY_RU_DIV_GROSS_RATIO, ruInfoDiv.getDividentBrutRatio());

				PackageUtil.doObjidPackaging(ruInfoRecords.getValue(),
				        packageSize,
				        spIn,
				        RightUsingConstants.PURPOSE_HK118_BATCH,
				        JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE,
				        MksServiceEnum.MKK_HK_118_PROCESS_PACKAGES,
				        RightUserCandidate.class,
				        true);

				// Update SEC_RU_INFOS record to OK,OL
				updateRightUsingInfo(rightUsingInfo, false);
				
				incrementDividentCouponNo(ruInfoDiv, rightUsingInfo, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

				totalRecordCount += ruInfoRecords.getValue().size();
				MkkLogger.log(MkkLevel.INFO, ruInfoRecords.getValue().size() + " adet mesaj çalıştırılmak üzere kuyruğa yollandı. ruInfoOid: " + ruInfoOid);
			}

			if (totalRecordCount > 0)
				spOut.put("RUN_DESC", "Görev başarılı olarak çalıştırıldı. Toplam  " + totalRecordCount + " adet kayıt paketlenerek kuyruğa yollandı.");

			spIn.put(KSPConstants.JOB_QUERY_SIZE, totalRecordCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.MKK_HK_118_PROCESS_PACKAGES)
	public SP processPackages(SP spIn) throws KSPException {
		String packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");
		String logPrefix = String.format("processPackages : packageOid [ %s ] >> ", packageOid);
		SP spOut = new SP();
		List<?> ruCandidateOidList = null;
		try {
			ruCandidateOidList = (List<?>) PackageUtil.getPackageContent(packageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "paket verisi alinamadi !!", e);
			PackageUtil.clearTablePackageOid(RightUserCandidate.class, packageOid);

			spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
			spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
			return spOut;
		}

		SP serviceResult;
		SP serviceSP = new SP();
		// Only mandatory fields
		serviceSP.putAll(spIn, new String[] { RightUsingConstants.PARAM_KEY_RU_INFO_OID, RightUsingConstants.PARAM_KEY_RU_DIV_NET_RATIO, RightUsingConstants.PARAM_KEY_RU_DIV_GROSS_RATIO });
		serviceSP.setServiceName(MksServiceEnum.MKK_HK_118_PROCESS_CANDIDATES);

		String ruCandidateOid = "";
		String innerLogPrefix = "";
		boolean isFailed = false;

		for (int i = 0; i < ruCandidateOidList.size(); i++) {
			try {
				ruCandidateOid = (String) ruCandidateOidList.get(i);
				innerLogPrefix = logPrefix + " ruCandidateOid [ " + ruCandidateOid + " ] >> ";

				serviceSP.put(RightUsingConstants.PARAM_KEY_RU_CANDIDATE_OID, ruCandidateOid);
				serviceResult = ServiceExecuter.executeInNewTx(serviceSP);

				if (serviceResult.existsAndNotBlank("IS_FAILED"))
					isFailed = true;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, innerLogPrefix + " Hata alındı !", e);
				isFailed = true;
			}
		}

		try {
			String ruInfoOid = serviceSP.getAsString(RightUsingConstants.PARAM_KEY_RU_INFO_OID);

			RightUsingInfo rightUsingInfo = HibernateUtil.getSession().get(RightUsingInfo.class, ruInfoOid);

			if (isFailed) {
				spOut.put("RUN_DETAIL", "Hatalı İşlem !! PackageOid : " + packageOid);

				// Update SEC_RU_INFOS record to EC/ET
				updateRightUsingInfo(rightUsingInfo, true);

				MkkLogger.log(MkkLevel.WARN, ruInfoOid + " kaydı hatalı olarak güncellenmiştir. ");
			}
			else {
				// From HK86
				if (spIn.existsAndNotBlank(RightUsingConstants.PARAM_KEY_UPDATE_SEC_RU_INFO)) {
					if (isRunInfoSuitableForUpdate(ruInfoOid)) {
						Session session = HibernateUtil.getSession();

						String today = new MKKDateTime(true).toDateString();

						// Update SEC_RU_INFOS record to OK/OL
						if (StringUtils.equals(rightUsingInfo.getCapIncDate(), today) && rightUsingInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_HATALI))
							rightUsingInfo.setOpStat(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
						else if (StringUtils.equals(rightUsingInfo.getTransDate(), today) && rightUsingInfo.getOpStat().equals(RightUsingConstants.ISLEM_TARIHI_HATALI))
							rightUsingInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);

						session.update(rightUsingInfo);
						session.flush();

						MkkLogger.log(MkkLevel.INFO, "ruInfoOid[ " + ruInfoOid + " ] kaydı başarılı (OK/OL) olarak güncellenmiştir. ");
					}
					else
						MkkLogger.log(MkkLevel.INFO, "ruInfoOid[ " + ruInfoOid + " ] kaydı için hala işlenmeyi bekleyen kayıt bulunmaktadır.");
				}

				spOut.put("RUN_DETAIL", "İşlem Başarılı. PackageOid : " + packageOid);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.MKK_HK_118_PROCESS_CANDIDATES)
	public SP processCandidates(SP spIn) throws KSPException {
		SP spOut = new SP();
		RightUserCandidate rightUserCandidate = null;
		String ruCandidateOid = spIn.getAsString(RightUsingConstants.PARAM_KEY_RU_CANDIDATE_OID);
		try {
			Session session = HibernateUtil.getSession();

			rightUserCandidate = session.get(RightUserCandidate.class, ruCandidateOid);
			
			SP accountSP = RightUsingUtil.getAccount(rightUserCandidate.getCsdAccIdOid());
			if (accountSP.getAsString("ACC_NO").equals(KSPConstants.ACC_NO_IHRACH))
				MkkLogger.log(MkkLevel.INFO, "Hesap no IHRACH oldugu icin islenmedi. ruCandidateOid: " + ruCandidateOid);
			else {
				BigDecimal ruDivNetRatio = spIn.get(RightUsingConstants.PARAM_KEY_RU_DIV_NET_RATIO).toBigDecimal().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP);
				BigDecimal ruDivGrossRatio = spIn.get(RightUsingConstants.PARAM_KEY_RU_DIV_GROSS_RATIO).toBigDecimal().divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP);

				RightUsers rightUsers = mapToSecRightUser(rightUserCandidate, ruDivNetRatio, ruDivGrossRatio, accountSP.getAsString("ACC_CLASS"), accountSP.getAsString("MEMBER_ID"));
				session.save(rightUsers);
				session.flush();
			}
			
			// Update to ON
			updateRightUserCandidate(rightUserCandidate, null);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "RightUserCandidate kaydı islenirken hata alindi !! ruCandidateOid: " + ruCandidateOid);
			spOut.put("IS_FAILED", true);
			if (rightUserCandidate != null)
				// Update to HT
				updateRightUserCandidate(rightUserCandidate, e);
			else
				MkkLogger.log(MkkLevel.WARN, "RightUserCandidate kaydı bulunamadı !! ruCandidateOid: " + ruCandidateOid);
		}

		return spOut;
	}

	private void updateRightUserCandidate(RightUserCandidate rightUserCandidate, Exception exception) {
		try {
			Session session = HibernateUtil.getSession();

			if (exception != null) {
				KSPException kspExc = new KSPException(exception);
				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(kspExc.getCode());

				rightUserCandidate.setOpStat(RightUsingConstants.HATALI);
				rightUserCandidate.setErrorCodeOid(errorCode != null ? errorCode.getObjid() : "");
			}
			else
				rightUserCandidate.setOpStat(RightUsingConstants.ONAY);

			session.update(rightUserCandidate);
			session.flush();
		}
		catch (Exception e2) {
			MkkLogger.log(MkkLevel.WARN, "RightUserCandidate kaydi guncellenirken hata alindi! ruCandidateOid: " + rightUserCandidate.getObjid(), e2);
		}
	}

	private void updateRightUsingInfo(RightUsingInfo rightUsingInfo, boolean isUpdateForFail) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			if (rightUsingInfo.hasInfoWp() || rightUsingInfo.hasCapDecrease() || rightUsingInfo.hasInfoWop() || rightUsingInfo.hasInfoWopII() || rightUsingInfo.hasSqueezeOut()) {
				MkkLogger.log(MkkLevel.INFO, rightUsingInfo.getObjid() + " oid li RightUsingInfo kaydında farklı türde hak kullanım türü olduğundan güncelleme yapılmadı");
				return;
			}
				
			String today = new MKKDateTime(true).toDateString();
			if (isUpdateForFail) {
				if (StringUtils.equals(rightUsingInfo.getCapIncDate(), today))
					rightUsingInfo.setOpStat(RightUsingConstants.KAYIT_TARIHI_HATALI);
				else
					rightUsingInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_HATALI);
			}
			else {
				if (StringUtils.equals(rightUsingInfo.getCapIncDate(), rightUsingInfo.getTransDate()) && rightUsingInfo.getOpStat().equals(RightUsingConstants.ONAY))
					rightUsingInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
				else if (StringUtils.equals(rightUsingInfo.getCapIncDate(), today) && rightUsingInfo.getOpStat().equals(RightUsingConstants.ONAY))
					rightUsingInfo.setOpStat(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
				else if (StringUtils.equals(rightUsingInfo.getTransDate(), today) && rightUsingInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI))
					rightUsingInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
			}

			session.update(rightUsingInfo);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, rightUsingInfo.getObjid() + " oid li RightUsingInfo kaydi guncellenirken hata alindi! ", e);
			ExceptionHandler.throwException(e);
		}
	}

	private static String getKaydiAccountOid(String accOid, String accClass, String accMemberID) throws KSPException {
		if (accClass.equals(KSPConstants.FIZIKI_BILINMEYEN_ORTAK_HESABI))
			return RightUsingUtil.getAccountOidByClass(accMemberID, KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI);

		return accOid;
	}
	
	private static void incrementDividentCouponNo(RuInfoDivident ruDivident, RightUsingInfo rightUsingInfo, String messageOid) throws KSPException {
		if (ruDivident.getCouponNo() != null) {
			String[] coupons = ruDivident.getCouponNo().split(",");
			Arrays.sort(coupons);
			
			// IsinCode
			SP spTmp = RightUsingUtil.getIsinMicFromOid(rightUsingInfo.getIsinMicOid());
			String isinCode = spTmp.getAsString("ISIN");
			
			SP incrementCouponNoSP = new SP();
			incrementCouponNoSP.put("REF_NO", rightUsingInfo.getRefNo());
			incrementCouponNoSP.put("RU_TYPE", "TEMETTU");
			incrementCouponNoSP.put("ISIN", isinCode);
			incrementCouponNoSP.put("INC_AMOUNT", BigDecimal.ONE);
			incrementCouponNoSP.setServiceName(MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO);
			
			String couponNo;
			String couponType;
			SP spCouponResult;
			for (int i = 0; i < coupons.length; i++) {
				couponType = coupons[i].substring(coupons[i].length() - 1);
				couponNo = coupons[i].substring(0, coupons[i].length() - 1);

				try {
					if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
						incrementCouponNoSP.put("TEMETTU_COUPON_NO", couponNo);
					else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
						incrementCouponNoSP.put("RUCHAN_COUPON_NO", couponNo);
					else
						throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
					
					// Execute Service
					spCouponResult = ServiceExecuter.execute(incrementCouponNoSP);
					
					if (spCouponResult.get("RESULT").toInteger() < 0 || spCouponResult.get("RESULT").toInteger() == 0)
						throw new KSPException(ErrorConstants.H057_errorCode, "Lütfen gecerli kupon numarası girin");
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);

					// Make Notification
					incrementCouponNoSP.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.HAK_KULLANIM);
					incrementCouponNoSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE);
					RightUsingUtil.makeNotification(incrementCouponNoSP, ErrorConstants.H057_errorCode, "0", messageOid,
					        KSPConstants.MKK_CODE, RightUsingConstants.PURPOSE_HK18_COUPON_UPDATE_FAILURE, KSPConstants.HAK_KULLANIM,
					        "Kupon Güncelleme Hatası", true);
				}
			}
		}
	}

	private static RightUsers mapToSecRightUser(RightUserCandidate rightUserCandidate, BigDecimal ruDivNetRatio, BigDecimal ruDivGrossRatio, String accClass, String accMemberID) throws KSPException {
		String today = new MKKDateTime(true).toDateString();

		RightUsers secRightUser = new RightUsers();
		secRightUser.setRuRefOid(rightUserCandidate.getRuInfoOid());
		secRightUser.setRuCreatingDate(today);
		secRightUser.setComissionDate(today);
		secRightUser.setIsinMicOid(rightUserCandidate.getIsinMicOid());
		secRightUser.setAddDefOid(rightUserCandidate.getAddDefCodeOid());
		secRightUser.setSubAccIdOid(rightUserCandidate.getSubAccIdOid());
		secRightUser.setBalSubjectToRu(rightUserCandidate.getBalance());
		
		if(rightUserCandidate.getPlListOid()!=null)
			secRightUser.setPlListOid(rightUserCandidate.getPlListOid());
		else if(rightUserCandidate.getDistListOid()!=null)
			secRightUser.setPlListOid(rightUserCandidate.getDistListOid());
		else
			secRightUser.setPlListOid(null);
		
		secRightUser.setOpType(rightUserCandidate.getRuType());
		secRightUser.setOpStat(RightUsingConstants.GIRIS);
		secRightUser.setDivComState(KSPConstants.STAT_HAYIR);
		secRightUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);

		// MbrIdOid
		if (StringUtils.isNotBlank(rightUserCandidate.getUsufructaryMbrIdOid())) {
			secRightUser.setMbrIdOid(rightUserCandidate.getUsufructaryMbrIdOid());
			secRightUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
		}
		else {
			secRightUser.setMbrIdOid(rightUserCandidate.getMbrIdOid());

			// Alt Hesap OPOZ ise T, değilse F
			
			String subAccCode = RightUsingUtil.getSubAccountFromOid(rightUserCandidate.getSubAccIdOid());
			if (subAccCode.equals(KSPConstants.OPPOSE_ALT_HESABI))
				secRightUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_T);
			else
				secRightUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
		}

		// AccIdOid
		if (StringUtils.isNotBlank(rightUserCandidate.getUsufructaryCsdAccIdOid()))
			secRightUser.setAccIdOid(rightUserCandidate.getUsufructaryCsdAccIdOid());
		else
			secRightUser.setAccIdOid(getKaydiAccountOid(rightUserCandidate.getCsdAccIdOid(), accClass, accMemberID));

		if (rightUserCandidate.getRuType().equals(KSPConstants.RU_OPCODE_TEMETTU_NET))
			secRightUser.setRuBalance(rightUserCandidate.getBalance().multiply(ruDivNetRatio).setScale(2, BigDecimal.ROUND_HALF_UP));
		else
			secRightUser.setRuBalance(rightUserCandidate.getBalance().multiply(ruDivGrossRatio).setScale(2, BigDecimal.ROUND_HALF_UP));
		
		secRightUser.setBalanceOid(rightUserCandidate.getBalanceOid());

		return secRightUser;
	}
	
	private static boolean isRunInfoSuitableForUpdate(String ruInfoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> ruCandidateQuery = session.createQuery("select 1 from RightUserCandidate ruCandidate where ruCandidate.ruInfoOid = :ruInfoOid and ruCandidate.opStat <> :opStatON");
			ruCandidateQuery.setParameter("ruInfoOid", ruInfoOid);
			ruCandidateQuery.setParameter("opStatON", RightUsingConstants.ONAY);

			return !ruCandidateQuery.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return true;
	}

}