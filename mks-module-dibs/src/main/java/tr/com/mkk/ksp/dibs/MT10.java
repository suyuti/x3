package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DibsTCMBMKKBakiye;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Dibs)
public class MT10 implements ErrorConstants, KSPConstants {

	/**
	 * EMKT_DIBS_MUTABAKAT_STORAGE_ACCOUNT
	 * 
	 * Gelen Mesaj İçin MT10_EMKT giriş işlemlerini gerçekleştirir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_DIBS_MUTABAKAT_STORAGE_ACCOUNT)
	public SP processStorageAccount(SP inSp) throws KSPException {

		SP spOut = new SP();
		boolean recodNotProcessed = true;

		try {
			Map<String, ArrayList<SP>> dataMap = new HashMap<String, ArrayList<SP>>();
			for (int k = 0; k < inSp.getSize("KIYMET_VARLIK_BILGI_LIST"); k++) {
				recodNotProcessed = false;
				String kiymetKodu = inSp.getAsString("KIYMET_VARLIK_BILGI_LIST", k, DIBSConstants.KIYMET_KODU);

				if (!kiymetKodu.trim().equals("")) {
					if (!dataMap.containsKey(kiymetKodu)) {
						dataMap.put(kiymetKodu, new ArrayList<SP>());
					}
					SP entryMap = new SP();
					entryMap.put(DIBSConstants.KIYMET_KODU, kiymetKodu);
					entryMap.put(DIBSConstants.GUNBASI_MIKTARI, inSp.getAsString("KIYMET_VARLIK_BILGI_LIST", k, DIBSConstants.GUNBASI_MIKTARI));
					entryMap.put(DIBSConstants.DEPO_KODU, inSp.getAsString("KIYMET_VARLIK_BILGI_LIST", k, DIBSConstants.DEPO_KODU));
					entryMap.put(DIBSConstants.ALACAKLANDIRILAN_MIKTAR, inSp.getAsString("KIYMET_VARLIK_BILGI_LIST", k, DIBSConstants.ALACAKLANDIRILAN_MIKTAR));
					entryMap.put(DIBSConstants.BORCLANDIRILAN_MIKTAR, inSp.getAsString("KIYMET_VARLIK_BILGI_LIST", k, DIBSConstants.BORCLANDIRILAN_MIKTAR));
					entryMap.put(DIBSConstants.DONDURULMUS_MIKTAR, inSp.getAsString("KIYMET_VARLIK_BILGI_LIST", k, DIBSConstants.DONDURULMUS_MIKTAR));
					entryMap.put(DIBSConstants.KALAN_MIKTAR, inSp.getAsString("KIYMET_VARLIK_BILGI_LIST", k, DIBSConstants.KALAN_MIKTAR));
					entryMap.put("MESSAGE_OID", inSp.getAsString("MESSAGE_OID"));
					dataMap.get(kiymetKodu).add(entryMap);
				}
				else {
					MkkLogger.log(MkkLevel.INFO, inSp.getAsString("MESSAGE_OID") + " icin kiymetKodu bos!");
				}
			}

			if (recodNotProcessed) {
				throw new KSPException(DB009_errorCode, "Hiç kayıt işlenmedi.");
			}

			for (Map.Entry<String, ArrayList<SP>> entry : dataMap.entrySet()) {
				if (entry.getValue().size() > 0)
					PackageUtil.doPackaging(entry.getValue(), entry.getValue().size(), null, inSp.getAsString("MSG_FUNCTION_OID"), JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE,
							MksServiceEnum.EMKT_DIBS_MUTABAKAT_STORAGE_ACCOUNT_PROCESS_LIST, true);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.EMKT_DIBS_MUTABAKAT_STORAGE_ACCOUNT_PROCESS_LIST)
	public SP packageProcess(SP spin) throws KSPException {
		String packageId, logPrefix;
		SP outSP = new SP();
		try {
			String tarih = new MKKDateTime(true).toDateString();

			List<SP> packageListSP = null;
			packageId = spin.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "MT10 >> packageProcess >>  PackageId: " + packageId + " >> ";

			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				ExceptionHandler.throwException(e);
			}

			String isinMicOid = null;
			String kiymetKodu;
			SP balanceSP;
			if (packageListSP != null && !packageListSP.isEmpty()) {

				kiymetKodu = packageListSP.get(0).getAsString(DIBSConstants.KIYMET_KODU);

				DIBSUtil.validateIsin(kiymetKodu);

				SP tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
				tempSp.put("ISIN", kiymetKodu);
				tempSp = ServiceExecuter.execute(tempSp);

				String secClassCode = tempSp.getAsString("SEC_CLASS_CODE");
				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
					throw new KSPException(DB018_errorCode, "ISIN kodu DIBS kiymet sinifina ait olmalidir");

				isinMicOid = DIBSUtil.getDefinedIsinMic(kiymetKodu, DIBSConstants.MIC_XIST).getAsString("ISIN_MIC_OID");

				balanceSP = DIBSUtil.getIsinMicBalance(isinMicOid);

				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.EMKT_DIBS_MUTABAKAT_STORAGE_ACCOUNT_PROCESS_ENTRY);
				serviceSP.put("TARIH", tarih);
				serviceSP.put("ISIN_MIC_OID", isinMicOid);
				serviceSP.put("balanceSP", balanceSP);

				for (SP packageSP : packageListSP) {
					serviceSP.putAll(packageSP);
					ServiceExecuter.executeInNewTx(serviceSP);
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	@MksService(serviceName = MksServiceEnum.EMKT_DIBS_MUTABAKAT_STORAGE_ACCOUNT_PROCESS_ENTRY)
	public SP packageProcessEntry(SP spin) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		try {
			session = HibernateUtil.getSession();
			String tarih = spin.getAsString("TARIH");
			SP balanceSP = spin.get("balanceSP").toSP();
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");
			String kiymetKodu = spin.getAsString(DIBSConstants.KIYMET_KODU);
			String gunBasiMiktari = spin.getAsString(DIBSConstants.GUNBASI_MIKTARI);
			String depoKodu = spin.getAsString(DIBSConstants.DEPO_KODU);
			String alacaklandirilanMiktar = spin.getAsString(DIBSConstants.ALACAKLANDIRILAN_MIKTAR);
			String borclandirilanMiktar = spin.getAsString(DIBSConstants.BORCLANDIRILAN_MIKTAR);
			String dondurulmusMiktar = spin.getAsString(DIBSConstants.DONDURULMUS_MIKTAR);
			String kalanMiktar = spin.getAsString(DIBSConstants.KALAN_MIKTAR);
			String messageOid = spin.getAsString("MESSAGE_OID");

			if (!depoKodu.equals(CacheUtil.getGeneralParamByKeyCode(DIBS_MKK_DEPO_KODU).getKeyValue()))
				throw new KSPException(DB002_errorCode, "");

			if (DIBSUtil.isAmountHasKurush(gunBasiMiktari) || DIBSUtil.isAmountHasKurush(alacaklandirilanMiktar)
			        || DIBSUtil.isAmountHasKurush(borclandirilanMiktar) || DIBSUtil.isAmountHasKurush(dondurulmusMiktar)
			        || DIBSUtil.isAmountHasKurush(kalanMiktar))
				throw new KSPException(DB008_errorCode, "Miktar küsüratlı olmamalıdır");

			if (gunBasiMiktari.length() > 18 || alacaklandirilanMiktar.length() > 18 || borclandirilanMiktar.length() > 18
					|| dondurulmusMiktar.length() > 18 || kalanMiktar.length() > 18)
				throw new KSPException(DB007_errorCode, "Miktar onsekiz basamaktan fazla olamaz");

			try {
				new BigDecimal(gunBasiMiktari);
				new BigDecimal(alacaklandirilanMiktar);
				new BigDecimal(borclandirilanMiktar);
				new BigDecimal(dondurulmusMiktar);
				new BigDecimal(kalanMiktar);
			}
			catch (Exception e) {
				throw new KSPException(DB007_errorCode, "Miktar numerik karakterler içermelidir");
			}

			BigDecimal totalIsinMicBalance = BigDecimal.valueOf(0);

			for (int i = 0; i < balanceSP.getSize("BALANCE"); i++) {
				if (balanceSP.get("BALANCE", i, "BALANCE").toBigDecimal().compareTo(BigDecimal.valueOf(0)) > 0)
					if (!DIBSUtil.call_ACCOUNT_GET_MEMBER(balanceSP.getAsString("BALANCE", i, "MBR_ID_OID"), "", "").getAsString("MBR_ID")
							.equals(TCMB_CODE))
						totalIsinMicBalance = totalIsinMicBalance.add(balanceSP.get("BALANCE", i, "BALANCE").toBigDecimal());
			}

			if (totalIsinMicBalance.compareTo(new BigDecimal(kalanMiktar)) != 0) {
				SP notifSP = new SP();
				notifSP.put("PURPOSE", DIBSConstants.MT10_PURPOSE_RECONCILIATION_ERROR_NOTIF);
				notifSP.put("TYPE", KSPConstants.MUTABAKAT);
				notifSP.put("ISIN", kiymetKodu);
				notifSP.put("ISIN_MIC_OID", isinMicOid);
				notifSP.put("KALAN_MIKTAR", kalanMiktar);
				notifSP.put("ALACAKLANDIRILAN_MIKTAR", alacaklandirilanMiktar);
				notifSP.put("BORCLANDIRILAN_MIKTAR", borclandirilanMiktar);
				notifSP.put("DONDURULMUS_MIKTAR", dondurulmusMiktar);
				notifSP.put("GUNBASI_MIKTAR", gunBasiMiktari);
				notifSP.put("TOTAL_KIYMET_BAKIYESI", totalIsinMicBalance);
				notifSP.put("FARK",
						totalIsinMicBalance.compareTo(new BigDecimal(kalanMiktar)) > 0
								? totalIsinMicBalance.subtract(new BigDecimal(kalanMiktar))
								: new BigDecimal(kalanMiktar).subtract(totalIsinMicBalance));
				DIBSUtil.makeNotification(ErrorConstants._0000_errorCode, "1", messageOid,
				        DIBSConstants.MT10_PURPOSE_RECONCILIATION_ERROR_NOTIF, "", KSPConstants.MKK_CODE, notifSP, true);
			}
			DibsTCMBMKKBakiye old_dibs_TCMB_MKKBakiye = new DibsTCMBMKKBakiye();
			old_dibs_TCMB_MKKBakiye = DIBSUtil.getTcmbRecord(isinMicOid, tarih);
			if (old_dibs_TCMB_MKKBakiye != null) {
				old_dibs_TCMB_MKKBakiye.setDepoKodu(depoKodu);
				old_dibs_TCMB_MKKBakiye.setAlacaklandirilanMiktar(new BigDecimal(alacaklandirilanMiktar));
				old_dibs_TCMB_MKKBakiye.setBorclandirilanMiktar(new BigDecimal(borclandirilanMiktar));
				old_dibs_TCMB_MKKBakiye.setDondurulmusMiktar(new BigDecimal(dondurulmusMiktar));
				old_dibs_TCMB_MKKBakiye.setKalanMiktar(new BigDecimal(kalanMiktar));
				old_dibs_TCMB_MKKBakiye.setGunbasiMiktari(new BigDecimal(gunBasiMiktari));
				old_dibs_TCMB_MKKBakiye.setDolasimBakiye(totalIsinMicBalance);
				session.update(old_dibs_TCMB_MKKBakiye);
			}
			else {
				DibsTCMBMKKBakiye dibs_TCMB_MKKBakiye = new DibsTCMBMKKBakiye();
				dibs_TCMB_MKKBakiye.setBakiyeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(tarih));
				dibs_TCMB_MKKBakiye.setIsinMicOid(isinMicOid);
				dibs_TCMB_MKKBakiye.setDepoKodu(depoKodu);
				dibs_TCMB_MKKBakiye.setAlacaklandirilanMiktar(new BigDecimal(alacaklandirilanMiktar));
				dibs_TCMB_MKKBakiye.setBorclandirilanMiktar(new BigDecimal(borclandirilanMiktar));
				dibs_TCMB_MKKBakiye.setDondurulmusMiktar(new BigDecimal(dondurulmusMiktar));
				dibs_TCMB_MKKBakiye.setKalanMiktar(new BigDecimal(kalanMiktar));
				dibs_TCMB_MKKBakiye.setGunbasiMiktari(new BigDecimal(gunBasiMiktari));
				dibs_TCMB_MKKBakiye.setDolasimBakiye(totalIsinMicBalance);
				session.save(dibs_TCMB_MKKBakiye);
			}
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
}