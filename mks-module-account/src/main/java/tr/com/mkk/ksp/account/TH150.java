package tr.com.mkk.ksp.account;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.MersisUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Onaylanmış eşleştirme kayıtlarından maliye sorulacak durumunda olanlar, Maliye Bakanlığı'ndan gelen gerçek maliye bilgileri ile karşılaştırılarak geçerlilik kontrolü yapılır.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH150 implements KSPConstants {
	/**
	 * Maliye işlemleri geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void maliyeProcessValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>INVESTOR_MALIYE_PROCESS_WITHOUTACCOUNT <br>
	 * <b>Amac: </b>Maliye sorulacak durumunda olan kayıtlar ile maliyeden gelen kayıtları karşılaştırarak geçerlilik kontrolü yapar. <br>
	 * <b>Spec: </b>TH150 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128124)
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INVESTOR_MALIYE_PROCESS_WITHOUTACCOUNT)
	public SP investorMaliyeProcessWithOutAccount(SP spIn) throws KSPException {
		SP spOut = new SP();
		int orderSum = 0;
		try {

			Query<?> query = AccountUtil.getTempInvestorsForMaliyeQueryWithoutAccount("", ESLESME_ONAY, MALIYE_SORULACAK, "");
			Iterator iterator = query.iterate();

			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.WITHOUT_ACCOUNT_MALIYE_PACKAGE); // servis
																			// ismi
																			// değişti.

			int i = 0; // row counter
			int j = 0; // package counter
			while (iterator.hasNext()) {
				TempInvWithoutAccount tempInvestor = (TempInvWithoutAccount) iterator.next();
				sp.put("LIST", i++, "TEMP_INV_OID", tempInvestor.getObjid());
				sp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				orderSum++;

				if (i == AccountConstants.MALIYE_MAX_QUERY_RESULT) {

					ServiceExecuter.executeInNewTx(sp);
					sp = new SP();
					sp.setServiceName(MksServiceEnum.WITHOUT_ACCOUNT_MALIYE_PACKAGE);
					i = 0;
				}
				HibernateUtil.evict(tempInvestor);
			}
			// kalan kayıtlar oluşturulan son paket işlenir
			if (!sp.isEmpty()) {
				ServiceExecuter.executeInNewTx(sp);
			}

			String runDesc = "Görev başarılı şekilde gerçekleştirildi. (İşlenen kayıt sayısı : " + (j * AccountConstants.MALIYE_MAX_QUERY_RESULT + i)
					+ ")";
			spOut.put("RUN_DESC", runDesc);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

	/**
	 * @servicename WITHOUT_ACCOUNT_MALIYE_PACKAGE Maliye sorulacak durumunda olan 200 kayıt ile maliyeden gelen kayıtları karşılaştırarak geçerlilik kontrolü yapar.
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.WITHOUT_ACCOUNT_MALIYE_PACKAGE)
	public SP processMaliyePackageWithOutAccount(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {

			int spSize = spIn.getSize("LIST");

			for (int i = 0; i < spSize; i++) {
				String tmpInvObjid = spIn.getAsString("LIST", i, "TEMP_INV_OID");
				TempInvWithoutAccount tempInvestor = AccountUtil.getTempInvWithoutAccountByOid(tmpInvObjid);
				try {
					processEachMaliyeWithOutAccount(tempInvestor, spIn.getAsString("MESSAGE_OID"), spIn.existsAndNotBlank("SENDER_MEMBER") ? spIn.getAsString("SENDER_MEMBER") : KSPConstants.MKK_CODE);
					HibernateUtil.evict(tempInvestor);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					continue;
				}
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
	 * Tekil maliye işlevi
	 * 
	 * @param tempInvestor geçici kimlik bilgisini tutan nesne
	 * @throws KSPException
	 */
	public static void processEachMaliyeWithOutAccount(TempInvWithoutAccount tempInvestor, String messageOid, String senderMemeber) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean matching = false;
			TaxIdentityInfo maliye = null;
			if ((tempInvestor.getTaxNo() != null) && (!tempInvestor.getTaxNo().equals(""))) {
				maliye = MaliyeUtil.maliyeQueryDP(tempInvestor.getTaxNo());
			}
			if (null != maliye) {
				if (StringUtils.isBlank(maliye.getErrDesc())) {
					String domReal = tempInvestor.getForeignFlg(); // Uyruk : Yerli/yabancı
					String real = tempInvestor.getGercekTuzel();// Kimlik tipi : Gerçek,Tüzel,Fon,YatOrtk,Diğer

					// maliye kayıtları
					String firstName = maliye.getFirstName() != null ? maliye.getFirstName().trim() : "";
					String lastName = maliye.getLastName() != null ? maliye.getLastName().trim() : "";
					String title = maliye.getTitle().trim();

					String sectorCode = "";
					String subSectorCode = "";

					if (maliye.getJobList() != null && maliye.getJobList().size() > 0) {
						sectorCode = maliye.getJobList().get(0).getSektorCode();
						subSectorCode = maliye.getJobList().get(0).getAltSektorCode();
					}

					if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK) &&
							firstName.equals(tempInvestor.getFirstName()) && lastName.equals(tempInvestor.getLastName())) {
						matching = true;
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL) && title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK) && title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) &&
							firstName.equals(tempInvestor.getFirstName()) && lastName.equals(tempInvestor.getLastName())) {
						matching = true;
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL) &&
							tempInvestor.getTaxNo() != null && title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
					else if (title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON) && title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
					else if (title.equals(tempInvestor.getTitle())) {
						matching = true;
					}
					
					if (senderMemeber!= null && KSPConstants.KVMKS_CODE.equals(senderMemeber)) {
					    String compareTitle = title.length() > 100 ? title.substring(0, 100) : title;
					    if (!compareTitle.equals(tempInvestor.getTitle()))
					        matching = false;    
					}

					if ((real.equals(KIMLIK_TUZEL) || real.equals(KIMLIK_YATORTK)) && !(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)))
						AccountUtil.setSectorInfo(tempInvestor, tempInvestor.getTaxNo(), sectorCode, subSectorCode);
				}
				else {
					tempInvestor.setMaliyeStat(MALIYE_SORULACAK);
					tempInvestor.setMernisStatReason(maliye.getErrDesc());
					session.update(tempInvestor);
					session.flush();
				}
			}
			else {
				MkkLogger.log(MkkLevel.WARN, "TESTMALIYEDENEME");
				tempInvestor.setMaliyeStat(MALIYE_SORULACAK);
				session.update(tempInvestor);
				session.flush();
			}

			if (matching) {// elimizdeki bilgiler maliye ile uyuşuyor
				tempInvestor.setMaliyeStat(MALIYE_KABUL);

				// taxNo bilgisi ile mersis sorgusu yapılır
				SP mersisSP = new SP();
				mersisSP.put("TAX_NO", tempInvestor.getTaxNo());
				mersisSP.put("MESSAGE_OID", messageOid);
				mersisSP.put("SENDER_MEMBER", senderMemeber);
				try {
					mersisSP = MersisUtil.getMemberMersisInfo(mersisSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "processEachMaliyeWithOutAccount >> " + e.getMessage());
				}
				tempInvestor.setMersis(mersisSP.existsKey("MERSIS_NO") ? mersisSP.getAsString("MERSIS_NO") : "");
				tempInvestor.setMersisTitle(mersisSP.existsKey("UNVANI") ? mersisSP.getAsString("UNVANI") : "");
				session.update(tempInvestor);
				session.flush();// burada flush etmek zorundayız

				if (tempInvestor.getMaliyeStat().equals(MALIYE_KABUL) && tempInvestor.getInvStat().equals(MERNIS_KABUL)) {
					try {
						TH154.createInvestor(tempInvestor);
						MaliyeUtil.insertMaliye(maliye);
					}
					catch (KSPException e) {
						tempInvestor.setInvStat(MERNIS_RED);
						tempInvestor.setMaliyeStat(MALIYE_RED);
						tempInvestor.setMernisStatReason(MernisUtil.getExceptionAsString(e));
						tempInvestor.setOpStat(AccountConstants.OP_STAT_DZ);
						session.update(tempInvestor);
						AccountUtil.makeStateChangeNotification(tempInvestor);
						session.flush();
					}
				}
			}
			else if (maliye != null && senderMemeber!= null && senderMemeber.equals(KSPConstants.KVMKS_CODE)) {
				tempInvestor.setInvStat(MERNIS_RED);
				tempInvestor.setMaliyeStat(MALIYE_RED);
				tempInvestor.setOpStat(AccountConstants.OP_STAT_DZ);
				session.update(tempInvestor);
				AccountUtil.makeStateChangeNotification(tempInvestor);
				session.flush();		
			}
			else if (maliye != null && StringUtils.isBlank(maliye.getErrDesc())) {// maliye ile uyuşmuyor
				tempInvestor.setMaliyeStat(MALIYE_RED);
				tempInvestor.setOpStat(AccountConstants.OP_STAT_DZ);
				AccountUtil.makeStateChangeNotification(tempInvestor);
				session.update(tempInvestor);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}