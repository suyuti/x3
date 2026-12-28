package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DibsTCMBMKKBakiye;

@Component(name = MksComponent.Dibs)
public class MT30 implements ErrorConstants, KSPConstants {

	/**
	 * Mutabakat, batch olarak çalıştırılacak
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_MT30_TCMB_DIBS_BALANCE)
	public SP processMT30Batch(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String depoKodu = CacheUtil.getGeneralParamByKeyCode("MKK_DEPOT_CODE").getKeyValue();
			String accDateStr = new MKKDateTime(true).toDateString();
			String isinMicOid;
			BigDecimal dolasimBakiye;
			BigDecimal omnibusBakiye;
			BigDecimal fzkbohBakiye;
			BigDecimal capital;

			List<SP> mkkBalances = DIBSUtil.getMKKBalances();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, mkkBalances.size());

			for (SP mkkBalance : mkkBalances) {
				isinMicOid = mkkBalance.getAsString("ISIN_MIC_OID");
				dolasimBakiye = mkkBalance.get("DOLASIM_BAKIYE").toBigDecimal();
				omnibusBakiye = mkkBalance.get("OMNIBUS_BAKIYE").toBigDecimal();
				fzkbohBakiye = mkkBalance.get("FZKBOH_BAKIYE").toBigDecimal();
				capital = mkkBalance.get("CAPITAL").toBigDecimal();

				DibsTCMBMKKBakiye tcmbMkkBakiye = DIBSUtil.getTcmbRecord(isinMicOid, accDateStr);

				if (tcmbMkkBakiye != null)
					updateTcmbMkkBakiye(tcmbMkkBakiye, dolasimBakiye, omnibusBakiye, fzkbohBakiye, depoKodu, capital);
				else if (!dolasimBakiye.equals(new BigDecimal(0)) || !omnibusBakiye.equals(new BigDecimal(0))
						|| fzkbohBakiye.equals(new BigDecimal(0)))
					tcmbMkkBakiye = insertTcmbMkkBakiye(isinMicOid, accDateStr, dolasimBakiye, omnibusBakiye, fzkbohBakiye, depoKodu, capital);

				if (null != tcmbMkkBakiye && dolasimBakiye.compareTo(tcmbMkkBakiye.getKalanMiktar()) != 0) {
					SP notifSP = new SP();
					notifSP.put("PURPOSE", DIBSConstants.MT10_PURPOSE_RECONCILIATION_ERROR_NOTIF);
					notifSP.put("TYPE", KSPConstants.MUTABAKAT);
					notifSP.put("ISIN", DIBSUtil.getIsinByIsinMicOid(isinMicOid).getIsin());
					notifSP.put("ISIN_MIC_OID", isinMicOid);
					notifSP.put("KALAN_MIKTAR", tcmbMkkBakiye.getKalanMiktar());
					notifSP.put("ALACAKLANDIRILAN_MIKTAR", tcmbMkkBakiye.getAlacaklandirilanMiktar());
					notifSP.put("BORCLANDIRILAN_MIKTAR", tcmbMkkBakiye.getBorclandirilanMiktar());
					notifSP.put("DONDURULMUS_MIKTAR", tcmbMkkBakiye.getDondurulmusMiktar());
					notifSP.put("GUNBASI_MIKTAR", tcmbMkkBakiye.getGunbasiMiktari());
					notifSP.put("TOTAL_KIYMET_BAKIYESI", dolasimBakiye);
					notifSP.put("FARK", dolasimBakiye.compareTo(tcmbMkkBakiye.getKalanMiktar()) > 0
							? dolasimBakiye.subtract(tcmbMkkBakiye.getKalanMiktar()) : tcmbMkkBakiye.getKalanMiktar().subtract(dolasimBakiye));
					DIBSUtil.makeNotification(ErrorConstants._0000_errorCode, "1", spIn.getAsString("MESSAGE_OID"),
					        DIBSConstants.MT10_PURPOSE_RECONCILIATION_ERROR_NOTIF, "", KSPConstants.MKK_CODE, notifSP, true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static void updateTcmbMkkBakiye(DibsTCMBMKKBakiye tcmbMkkBakiye, BigDecimal dolasimBakiye, BigDecimal omnibusBakiye,
			BigDecimal fzkbohBakiye, String depoKodu, BigDecimal capital)
					throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			tcmbMkkBakiye.setDolasimBakiye(dolasimBakiye);
			tcmbMkkBakiye.setOmnibusBakiye(omnibusBakiye);
			tcmbMkkBakiye.setFzkbohBakiye(fzkbohBakiye);
			tcmbMkkBakiye.setDepoKodu(depoKodu);
			tcmbMkkBakiye.setCapital(capital);

			session.update(tcmbMkkBakiye);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static DibsTCMBMKKBakiye insertTcmbMkkBakiye(String isinMicOid, String dateStr, BigDecimal dolasimBakiye, BigDecimal omnibusBakiye,
			BigDecimal fzkbohBakiye, String depoKodu, BigDecimal capital)
					throws Exception {
		Session session = null;
		DibsTCMBMKKBakiye tcmbMkkBakiye = new DibsTCMBMKKBakiye();
		try {
			session = HibernateUtil.getSession();
			tcmbMkkBakiye.setIsinMicOid(isinMicOid);
			tcmbMkkBakiye.setBakiyeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(dateStr));
			tcmbMkkBakiye.setAlacaklandirilanMiktar(new BigDecimal(0));
			tcmbMkkBakiye.setBorclandirilanMiktar(new BigDecimal(0));
			tcmbMkkBakiye.setDondurulmusMiktar(new BigDecimal(0));
			tcmbMkkBakiye.setGunbasiMiktari(new BigDecimal(0));
			tcmbMkkBakiye.setKalanMiktar(new BigDecimal(0));
			tcmbMkkBakiye.setDepoKodu(depoKodu);
			tcmbMkkBakiye.setDolasimBakiye(dolasimBakiye);
			tcmbMkkBakiye.setOmnibusBakiye(omnibusBakiye);
			tcmbMkkBakiye.setFzkbohBakiye(fzkbohBakiye);
			tcmbMkkBakiye.setCapital(capital);

			session.save(tcmbMkkBakiye);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return tcmbMkkBakiye;
	}
}