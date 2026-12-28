package tr.com.mkk.ksp.account;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MersisUtil;
import tr.com.mkk.ksp.account.orm.Mersis;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH184 implements KSPConstants {

	/**
	 * Mersis tablosunda GR veya GN durumundaki kayıtlara ait mersisFirmaSermayeBilgisiSorguDP mersisFirmaOrtakBilgisiSorguDP mersisTemsilciBilgisiSorguDP servislerinden dönen bilgilerle
	 * MERSIS_TEMSILCI_BILGISI MERSIS_FIRMA_SERMAYE_BILGISI MERSIS_FIRMA_ORTAK_BILGISI tablolarına kayıt atılır.
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH184_COMPLETE_MERSIS_DETAIL)
	public SP completeMersisDetail(SP spIn) throws KSPException {

		Session session = null;
		int maxRowCount = 100;
		Mersis mersis = null;
		String mersisNo = "";
		SP processSP = new SP();
		try {
			session = HibernateUtil.getSession();
			maxRowCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH184_MAX_ROW_COUNT_PARAM", "100").getKeyValue());

			Query qry = session.createQuery("select m from Mersis m where m.mersisNo is not null and m.mersisStat in (:giris,:guncelleme)");

			// qry.setParameter("merkezMiSubeMi", MersisConstants.CENTER);
			qry.setParameter("giris", KSPConstants.MERSIS_SORGU_GIRIS);
			qry.setParameter("guncelleme", KSPConstants.MERSIS_SORGU_GUNCELLEME);
			qry.setMaxResults(maxRowCount);

			List<?> lst = qry.list();
			for (int i = 0; i < lst.size(); i++) {
				try {
					mersis = (Mersis) lst.get(i);
					mersisNo = mersis.getMersisNo();
					MkkLogger.log(MkkLevel.WARN, "Account TH184 checkMersisDetail  >> MERSIS_NO : " + mersisNo + " icin islem yapiliyor.");

					// mersisFirmaOrtakBilgisiSorguDP den donen sonuc
					processSP = MersisUtil.mersisFirmaOrtakBilgisiSorguDP(KSPConstants.MKK_CODE, "0", mersisNo);
					AccountUtil.createMersisFirmaOrtakBilgisi(processSP, mersis.getObjid());

					// mersisFirmaSermayeBilgisiSorguDP den donen sonuc
					processSP = MersisUtil.mersisFirmaSermayeBilgisiSorguDP(KSPConstants.MKK_CODE, "0", mersisNo);
					AccountUtil.createMersisFirmaSermayeBilgisi(processSP, mersis.getObjid());

					// mersisTemsilciBilgisiSorguDP den donen sonuc
					processSP = MersisUtil.mersisTemsilciBilgisiSorguDP(KSPConstants.MKK_CODE, "0", mersisNo);
					AccountUtil.createMersisTemsilciBilgisi(processSP, mersis.getObjid());

					mersis.setMersisStat(KSPConstants.MERSIS_SORGU_OK);
					session.update(mersis);
					session.flush();
				}
				catch (Exception e) {

					mersis.setMersisStat(KSPConstants.MERSIS_SORGU_HATALI);
					session.update(mersis);
					session.flush();

					MkkLogger.log(MkkLevel.WARN, "Account TH184 checkMersisDetail  >> MERSIS_NO : " + mersisNo, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
}