package tr.com.mkk.ksp.rightusing;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_FAILED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_CANDIDATE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_INFO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_INFO_WITH_PRICE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TODAY;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RU_REF_OID;

import java.math.BigDecimal;
import java.util.ArrayList;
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
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUserCandidate;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hak Kullanım (Bedelli)
 * 
 * @author ggunay
 */
@Component(name = MksComponent.RightUsing)
public class HK120 implements ErrorConstants {

	/**
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_120_PROCESS)
	public SP process(SP spIn) throws KSPException {
		
		SP spOut 		= new SP();
		int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(RightUsingConstants.GENERAL_PARAM_HK120_PACKAGE_SIZE, "100"));

		try {
			Session session 	= HibernateUtil.getSession();
			
			String messageOid 	= spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			
			if (!RightUsingUtil.isSuccessDBScript())
				throw new KSPException(ErrorConstants.Y308_errorCode, "DB script için başarılı kayıt bulunamadı!");

			List<Object[]> ruCandidateList = RightUsingUtil.getRightUserCandidateList(true, false);

			String ruInfoOid		= "";
			String ruCandidateOid	= "";
			
			// Group records with ruInfoOid for packaging
			Map<String, List<String>> ruInfoRecordMap = new HashMap<>();
			for (Object[] row : ruCandidateList) {
				
				ruInfoOid 		= String.valueOf(row[0]);
				ruCandidateOid 	= String.valueOf(row[1]);

				if (!ruInfoRecordMap.containsKey(ruInfoOid))
					ruInfoRecordMap.put(ruInfoOid, new ArrayList<>());

				ruInfoRecordMap.get(ruInfoOid).add(ruCandidateOid);
			}

			RightUsingInfo rightUsingInfo;	
			RuInfoWithPrice ruInfoWithPrice;
			
			int totalRecordCount  = 0;
			MKKDateTime today 	  = new MKKDateTime(true);
			String serbOid		  = RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST);
			
			if (spIn.existsKey(PARAM_KEY_DATE))
				today 			  = new MKKDateTime(spIn.getAsString(PARAM_KEY_DATE));			
			
			for (Entry<String, List<String>> ruInfoRecords : ruInfoRecordMap.entrySet()) {
				
				ruInfoOid 		= ruInfoRecords.getKey();
				rightUsingInfo 	= session.get(RightUsingInfo.class, ruInfoOid);
				ruInfoWithPrice = getRuInfoWithPriceByRuRefOid(ruInfoOid);
				
				if (StringUtils.equals(rightUsingInfo.getCapIncDate(), today.toString())) {

					// İhracci üyenin(hesap sinifi 17) havuz hesabi, bedelli hak kullanim sonucunda verilecek ISIN + ADD_DEF bakiyesi bedelli artis miktari kadar artirilir.
					String accOid = RightUsingUtil.getAccountOidByClass(RightUsingUtil.getMbrId(rightUsingInfo.getMbrIdOid()), KSPConstants.IHRACCI_HAVUZ_HESABI);
					
					if (accOid == null)
						throw new KSPException(TM184_errorCode, "Ihraçcı havuz hesabı bulunamadı"); 
					
					// accOid'si verilen hesabın bakiyesini arttırır ya da azaltır. Bu işlemi talimatlar ile yapar.
					RightUsingUtil.incBalance(today.toString(), rightUsingInfo.getMbrIdOid(), accOid, serbOid, ruInfoWithPrice.getRuIsinMicOid(), rightUsingInfo.getAddDefOid(), ruInfoWithPrice.getIncAmount(), messageOid);
					
					String isinOid = RightUsingUtil.getIsinMicFromOid(ruInfoWithPrice.getRuIsinMicOid()).getAsString(PARAM_KEY_ISIN_OID);
					
					// Hak kullandirimin ISIN koduna ait sermayesi, bedelli  artis miktari kadar artirilir.
					RightUsingUtil.incCapital(isinOid, ruInfoWithPrice.getIncAmount(), messageOid);				
				}

				// Common parameters
				spIn.put(PARAM_KEY_RU_INFO_OID, 			ruInfoOid);
				spIn.put(PARAM_KEY_RU_INFO_WITH_PRICE_OID, 	ruInfoWithPrice.getObjid());
				spIn.put(PARAM_KEY_TODAY,					today.toString());

				PackageUtil.doObjidPackaging(ruInfoRecords.getValue(), 
											 packageSize, 
											 spIn, 
											 RightUsingConstants.PURPOSE_HK120_BATCH, 
											 JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE, 
											 MksServiceEnum.MKK_HK_120_PROCESS_PACKAGES, 
											 RightUserCandidate.class, true);

				// Update SEC_RU_INFOS record to OK,OL
				if (rightUsingInfo.hasInfoDivident() || rightUsingInfo.hasCapDecrease() || rightUsingInfo.hasInfoWop() || rightUsingInfo.hasInfoWopII() || rightUsingInfo.hasSqueezeOut()) {
					MkkLogger.log(MkkLevel.INFO, rightUsingInfo.getObjid() + " oid li RightUsingInfo kaydında farklı türde hak kullanım türü olduğundan güncelleme yapılmadı");
				}else
					RightUsingUtil.updateRightUsingInfo(rightUsingInfo, false);

				totalRecordCount += ruInfoRecords.getValue().size();
				MkkLogger.log(MkkLevel.INFO, ruInfoRecords.getValue().size() + " adet mesaj çalıştırılmak üzere kuyruğa yollandı. ruInfoOid: " + ruInfoOid);
			}

			if (totalRecordCount > 0)
				spOut.put(PARAM_KEY_RUN_DESC, "Görev başarılı olarak çalıştırıldı. Toplam  " + totalRecordCount + " adet kayıt paketlenerek kuyruğa yollandı.");

			spIn.put(KSPConstants.JOB_QUERY_SIZE, totalRecordCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK_120_PROCESS_PACKAGES)
	public SP processPackages(SP spIn) throws KSPException {
		
		SP spOut 			= new SP();
		String packageOid	= spIn.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);
		String logPrefix	= String.format("processPackages : packageOid [ %s ] >> ", packageOid);
		
		List<String> ruCandidateOidList = null;
		try {
			ruCandidateOidList = (List<String>) PackageUtil.getPackageContent(packageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "paket verisi alinamadi !!", e);
			
			PackageUtil.clearTablePackageOid(RightUserCandidate.class, packageOid);

			spOut.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_ERROR);
			spOut.put(PARAM_KEY_ERROR_CODE, 	ErrorConstants.PKG01_errorCode);
		
			return spOut;
		}

		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.MKK_HK_120_PROCESS_CANDIDATES);
		serviceSP.putAll(spIn, new String[] { PARAM_KEY_TODAY, PARAM_KEY_RU_INFO_OID, PARAM_KEY_RU_INFO_WITH_PRICE_OID });

		SP serviceResult;
		String ruCandidateOid 	= "";
		String innerLogPrefix 	= "";
		boolean isFailed 		= false;

		for (int i = 0; i < ruCandidateOidList.size(); i++) {
			try {
				ruCandidateOid = ruCandidateOidList.get(i);
				innerLogPrefix = logPrefix + " ruCandidateOid [ " + ruCandidateOid + " ] >> ";

				serviceSP.put(PARAM_KEY_RU_CANDIDATE_OID, ruCandidateOid);
				serviceResult = ServiceExecuter.executeInNewTx(serviceSP);

				if (serviceResult.existsAndNotBlank(PARAM_KEY_IS_FAILED))
					isFailed = true;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, innerLogPrefix + " Hata alındı !", e);
				isFailed = true;
			}
		}

		try {
			String ruInfoOid 				= serviceSP.getAsString(PARAM_KEY_RU_INFO_OID);
			RightUsingInfo rightUsingInfo 	= HibernateUtil.getSession().get(RightUsingInfo.class, ruInfoOid);

			if (isFailed) {
				spOut.put(PARAM_KEY_RUN_DETAIL, "Hatalı İşlem !! PackageOid : " + packageOid);

				// Update SEC_RU_INFOS record to EC/ET
				if (rightUsingInfo.hasInfoDivident() || rightUsingInfo.hasCapDecrease() || rightUsingInfo.hasInfoWop() || rightUsingInfo.hasInfoWopII() || rightUsingInfo.hasSqueezeOut()) {
					MkkLogger.log(MkkLevel.INFO, rightUsingInfo.getObjid() + " oid li RightUsingInfo kaydında farklı türde hak kullanım türü olduğundan güncelleme yapılmadı");
				}else
					RightUsingUtil.updateRightUsingInfo(rightUsingInfo, true);

				MkkLogger.log(MkkLevel.WARN, ruInfoOid + " kaydı hatalı olarak güncellenmiştir. ");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_120_PROCESS_CANDIDATES)
	public SP processCandidates(SP spIn) throws KSPException {
		
		SP spOut 								= new SP();
		RightUserCandidate rightUserCandidate 	= null;
		RightUsingInfo rightUsingInfo			= null;
		RuInfoWithPrice ruInfoWithPrice			= null;
		String ruCandidateOid 					= spIn.getAsString(PARAM_KEY_RU_CANDIDATE_OID);
		
		try {
			String today 		 		= spIn.getAsString(PARAM_KEY_TODAY);
			String ruInfoWithPriceOid	= spIn.getAsString(PARAM_KEY_RU_INFO_WITH_PRICE_OID);
			String ruInfoOid			= spIn.getAsString(PARAM_KEY_RU_INFO_OID);
			String logPrefix 			= "processCandidates : rightUsingInfoOid[ " + ruInfoOid + " ] ";

			Session session 			= HibernateUtil.getSession();
			rightUsingInfo		 		= session.get(RightUsingInfo.class, ruInfoOid);
			ruInfoWithPrice		 		= session.get(RuInfoWithPrice.class, ruInfoWithPriceOid);
			rightUserCandidate 			= session.get(RightUserCandidate.class, ruCandidateOid);
			SP accountSP 				= RightUsingUtil.getAccount(rightUserCandidate.getCsdAccIdOid());
			BigDecimal balance			= rightUserCandidate.getBalance();
			String openCloseFlag 		= RightUsingUtil.getSecAddDefOpenFlagFromOid(rightUserCandidate.getAddDefCodeOid());
			
			if (accountSP.getAsString(PARAM_KEY_ACC_NO).equals(KSPConstants.ACC_NO_IHRACH))
				MkkLogger.log(MkkLevel.INFO, "Hesap no IHRACH oldugu icin islenmedi. ruCandidateOid: " + ruCandidateOid);
			else {
				boolean isBalanceAndProcessTime = balance.compareTo(new BigDecimal(0)) > 0 
						&& RightUsingUtil.isProcessTime(rightUsingInfo.getCapIncDate(), rightUsingInfo.getTransDate(), today, openCloseFlag);
				
				//Hak kullanim ISIN + EK tanim koduna ait bilgiler bulunarak hak kullanım sahibi listesi olusturulur
				if (isBalanceAndProcessTime) {
					RightUsers rightUsers = mapToSecRightUser(rightUserCandidate, ruInfoWithPrice, rightUsingInfo.getNewNomineeBearer(), 
																accountSP.getAsString(PARAM_KEY_ACC_CLASS), accountSP.getAsString(PARAM_KEY_MEMBER_ID), logPrefix );
					session.save(rightUsers);
					session.flush();						
				}
			}
			
			// Update to ON
			RightUsingUtil.updateRightUserCandidate(rightUserCandidate, null);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "RightUserCandidate kaydı islenirken hata alindi !! ruCandidateOid: " + ruCandidateOid);
			
			spOut.put(PARAM_KEY_IS_FAILED, true);
			
			if (rightUserCandidate != null)
				// Update to HT
				RightUsingUtil.updateRightUserCandidate(rightUserCandidate, e);
			else
				MkkLogger.log(MkkLevel.WARN, "RightUserCandidate kaydı bulunamadı !! ruCandidateOid: " + ruCandidateOid);
		}

		return spOut;
	}

	/**
	 * @param accOid
	 * @param accClass
	 * @param accMemberID
	 * @return
	 * @throws KSPException
	 */
	private static String getKaydiAccountOid(String accOid, String accClass, String accMemberID) throws KSPException {
		if (accClass.equals(KSPConstants.FIZIKI_BILINMEYEN_ORTAK_HESABI))
			return RightUsingUtil.getAccountOidByClass(accMemberID, KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI);

		return accOid;
	}

	/**
	 * @param rightUserCandidate
	 * @param ruInfoWithPrice
	 * @param secAddDefOid
	 * @param newNomineeBearer
	 * @param accClass
	 * @param accMemberId
	 * @param logPrefix
	 * @return
	 * @throws KSPException
	 */
	private static RightUsers mapToSecRightUser(RightUserCandidate rightUserCandidate, RuInfoWithPrice ruInfoWithPrice, String newNomineeBearer,String accClass, String accMemberId, String logPrefix) throws KSPException {
		String today = new MKKDateTime(true).toDateString();

		RightUsers secRightUser = new RightUsers();
		
		secRightUser.setComissionDate(today);
		secRightUser.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
		secRightUser.setIsinMicOid(ruInfoWithPrice.getRuRuchanIsinMicOid());
		secRightUser.setAddDefOid(getNewSecAddDefOid(rightUserCandidate.getAddDefCodeOid(), newNomineeBearer, logPrefix));
		secRightUser.setMbrIdOid(rightUserCandidate.getMbrIdOid());
		secRightUser.setAccIdOid(getKaydiAccountOid(rightUserCandidate.getCsdAccIdOid(), accClass, accMemberId));
		secRightUser.setSubAccIdOid(rightUserCandidate.getSubAccIdOid());
		secRightUser.setOpStat(RightUsingConstants.GIRIS);
		secRightUser.setOpType(rightUserCandidate.getRuType());
		
		if(rightUserCandidate.getPlListOid()!=null)
			secRightUser.setPlListOid(rightUserCandidate.getPlListOid());
		else if(rightUserCandidate.getDistListOid()!=null)
			secRightUser.setPlListOid(rightUserCandidate.getDistListOid());
		else
			secRightUser.setPlListOid(null);
		
		secRightUser.setRecordStatus(KSPConstants.STATUS_ACTIVE);
		secRightUser.setRuCreatingDate(today);
		secRightUser.setRuBalance(rightUserCandidate.getBalance().setScale(3, BigDecimal.ROUND_DOWN));
		secRightUser.setBalSubjectToRu(rightUserCandidate.getBalance());
		secRightUser.setRuRefOid(rightUserCandidate.getRuInfoOid());		
		secRightUser.setBalanceOid(rightUserCandidate.getBalanceOid());

		return secRightUser;
	}
	
	/**
	 * @param secAddDefCode
	 * @return
	 * @throws KSPException
	 */
	private static String getNewSecAddDefOid(String secAddDefOid, String newNomineeBearer, String logPrefix) throws KSPException{
		String newSecAddDefOid = secAddDefOid;
		
		try {
			String secAddDefCode = RightUsingUtil.getSecAddDefCode(secAddDefOid);

			// Ek tanim intifali ise intifa haricindeki ek tanim dikkate alinacaktir.
			if (hasUsufruct(secAddDefCode)) {
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Ektanım intifalı. Ektanım: " + secAddDefCode);
				
				String newSecAddDefCode = "";
				
				if (secAddDefCode.substring(3, 4).equals(RightUsingConstants.YASAK))
					newSecAddDefCode = secAddDefCode.substring(0, 2).concat(RightUsingConstants.X.concat(secAddDefCode.substring(3)));
				else {
					newSecAddDefCode = secAddDefCode.substring(0, 2);
					if (newSecAddDefCode.substring(1, 2).equals(RightUsingConstants.X))
						newSecAddDefCode = newSecAddDefCode.substring(0, 1);
				}
				
				newSecAddDefOid = RightUsingUtil.getAddDefOid(newSecAddDefCode);
				
				if (newSecAddDefOid == null) {
					SP newAddDefSp = new SP();
					
					newAddDefSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
					newAddDefSp.put(PARAM_KEY_OLD_ADD_DEF_CODE, secAddDefCode);
					newAddDefSp.put(PARAM_KEY_NEW_ADD_DEF_CODE, newSecAddDefCode);
					newAddDefSp = ServiceExecuter.execute(newAddDefSp);
					
					newSecAddDefOid = newAddDefSp.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID);
				}
				
				newSecAddDefOid = RightUsingUtil.getSecAddDefCodeOidForBearer(newNomineeBearer, newSecAddDefCode, newSecAddDefOid);

			}
			else
				newSecAddDefOid = RightUsingUtil.getSecAddDefCodeOidForBearer(newNomineeBearer, secAddDefCode, newSecAddDefOid);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return newSecAddDefOid;
	}
	
	/**
	 * @param ruRefOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static RuInfoWithPrice getRuInfoWithPriceByRuRefOid(String ruRefOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select riwp                     ");
			queryBuilder.append("   from RuInfoWithPrice riwp     ");
			queryBuilder.append("  where riwp.ruRefOid =:ruRefOid ");
			
			Query<RuInfoWithPrice> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_RU_REF_OID, 	ruRefOid);
			
			List<RuInfoWithPrice> list = query.list();
			if(!list.isEmpty())
				return list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * @param secAddDefCode
	 * @return
	 * @throws KSPException
	 */
	private static boolean hasUsufruct(String secAddDefCode) throws KSPException {
		try {
			if ((secAddDefCode.length() >= RightUsingConstants.ADD_DEF_REF_START)
			        && (secAddDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("T")
			                || secAddDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("H")
			                || secAddDefCode.substring(RightUsingConstants.ADD_DEF_REF_START - 1, RightUsingConstants.ADD_DEF_REF_START).equals("O")))
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
}