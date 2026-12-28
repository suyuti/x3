package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.orm.Tasfiye;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class TS14AU extends AuroraScreenUI {

	/**
	 * MKK_TS14_GET_ENTRY_LIST
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TS14_GET_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TS14_GET_ENTRIES)
 public static CSBag getEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		int rowCount = 0;
		try {
			String tasfiyeType = inBag.get("TASFIYE_TURU").toString();
			session = HibernateUtil.getSession();
			Tasfiye tasfiye = null;

			Query<?> query = session.createQuery("select tasfiye from Tasfiye tasfiye where tasfiye.tasfiyeTipi =:tasfiyeTipi and "
					+ "tasfiye.islemTipi =:islemTipi and tasfiye.kayitDurumu =:kayitDurumu ");
			query.setParameter("tasfiyeTipi", tasfiyeType);
			query.setParameter("islemTipi", "GR");
			query.setParameter("kayitDurumu", "A");
			List<?> tasfiyeList = query.list();
			Investor investor = null;

			for (int i = 0; i < tasfiyeList.size(); i++) {
				tasfiye = (Tasfiye) tasfiyeList.get(i);

				if (null != tasfiye.getRegNoOid()) {
					investor = session.get(Investor.class, tasfiye.getRegNoOid());
					if (investor == null)
						continue;

					outBag.put("TABLE", i, "REG_NO", investor.getRegistryNo());
					outBag.put("TABLE", i, "REG_NO_OID", investor.getObjid());
					outBag.put("TABLE", i, "AD_SOYAD_UNVAN", (StringUtils.defaultString(investor.getFirstName()) + " "
							+ StringUtils.defaultString(investor.getLastName()) + " " + StringUtils.defaultString(investor.getTitle())).trim());
					outBag.put("TABLE", i, "KARAR_TARIHI", MKKDateTimeUtil.formatAsMKKDate(tasfiye.getKararTarihi()));
					outBag.put("TABLE", i, "KARAR_NO", tasfiye.getKararNumarasi());
					outBag.put("TABLE", i, "BILDIREN_KURUM", tasfiye.getBildirenKurum());
					outBag.put("TABLE", i, "ACIKLAMA", tasfiye.getAciklama());
					outBag.put("TABLE", i, "TASFIYE_OID", tasfiye.getObjid());
					rowCount++;
				}

			}
			outBag.put("ROW_COUNT", rowCount);

			// Pagination parameters
			String pageSize = CacheUtil.getGeneralParamByKeyCode("TS14_PAGE_SIZE", "").getKeyValue();
			if (StringUtils.isNotEmpty(pageSize))
				setPaginationPageSizeParam(outBag, Integer.parseInt(pageSize));

			String maxRowCount = CacheUtil.getGeneralParamByKeyCode("TS14_MAX_ROW_COUNT", "").getKeyValue();
			if (StringUtils.isNotEmpty(maxRowCount))
				setPaginationMaxRowCountParam(outBag, Integer.parseInt(maxRowCount));

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MKK_TS14_APPROVE_TASFIYE_GIRIS
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TS14_APPROVE_TASFIYE_GIRIS)
 public static CSBag approveTasfiyeGiris(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();

		try {

			sp = sp.putAll(createMessage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS14_APPROVE_TASFIYE_GIRIS));

			for (i = 0; i < inBag.getSize("TABLE"); ++i) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")
						&& Integer.parseInt(inBag.get("ROW_COUNT").toString()) > i) {
					acceptableRecord = true;
					try {
						sp.setServiceName(MksServiceEnum.TS14_TASFIYE_PROCESS);
						sp.put("TASFIYE_OID", inBag.get("TABLE", i, "TASFIYE_OID").toString());
						sp.put("AD_SOYAD_UNVAN", inBag.get("TABLE", i, "AD_SOYAD_UNVAN").toString());
						sp.put("PROCESS_TYPE", "ON");
						sp.put("TASFIYE_TYPE", "TS");
						sp.put("REG_NO", inBag.get("TABLE", i, "REG_NO").toString());
						sp.put("ORDER_INDEX", 0);
						sp.put("INV_REG_NO_OID", inBag.get("TABLE", i, "REG_NO_OID").toString());
						ServiceExecuter.executeInNewTx(sp);

						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception cse) {

						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + cse.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}

			if (acceptableRecord) {
				screenMessage = new StringBuilder("İşleminiz " + sp.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir."
						+ "\n"
						+ screenMessage);
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage) {
				createScreenMessage(outBag, screenMessage.toString());
			}
			else {
				ExceptionHandler.throwCSException(screenMessage.toString());
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}

		return outBag;
	}

	/**
	 * MKK_TS14_CANCEL_TASFIYE_GIRIS
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TS14_CANCEL_TASFIYE_GIRIS)
 public static CSBag cancelTasfiyeGiris(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();
		try {

			SP message = createMessage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS14_CANCEL_TASFIYE_GIRIS);

			sp = sp.putAll(message);

			for (i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")
						&& Integer.parseInt(inBag.get("ROW_COUNT").toString()) > i) {
					acceptableRecord = true;
					try {
						sp.setServiceName(MksServiceEnum.TS14_TASFIYE_PROCESS);
						sp.put("TASFIYE_OID", inBag.get("TABLE", i, "TASFIYE_OID").toString());
						sp.put("PROCESS_TYPE", "IP");
						sp.put("TASFIYE_TYPE", "TS");
						sp.put("ORDER_INDEX", 0);
						sp.put("INV_REG_NO_OID", inBag.get("TABLE", i, "REG_NO_OID").toString());
						ServiceExecuter.executeInNewTx(sp);
						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception cse) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + cse.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}
			if (acceptableRecord) {
				screenMessage = new StringBuilder("İşleminiz " + sp.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage.toString());
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage) {
				createScreenMessage(outBag, screenMessage.toString());
			}
			else {
				ExceptionHandler.throwCSException(screenMessage.toString());
			}

		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}

		return outBag;
	}

	/**
	 * MKK_TS14_APPROVE_TASFIYE_KALDIRMA_GIRIS
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TS14_APPROVE_TASFIYE_KALDIRMA_GIRIS)
 public static CSBag approveTasfiyeKaldirmaGiris(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();

		try {

			sp = sp.putAll(createMessage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS14_APPROVE_TASFIYE_KALDIRMA_GIRIS));

			for (i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")
						&& Integer.parseInt(inBag.get("ROW_COUNT").toString()) > i) {
					acceptableRecord = true;
					try {
						sp.setServiceName(MksServiceEnum.TS14_TASFIYE_PROCESS);
						sp.put("TASFIYE_OID", inBag.get("TABLE", i, "TASFIYE_OID").toString());
						sp.put("AD_SOYAD_UNVAN", inBag.get("TABLE", i, "AD_SOYAD_UNVAN").toString());
						sp.put("PROCESS_TYPE", "ON");
						sp.put("TASFIYE_TYPE", "TK");
						sp.put("REG_NO", inBag.get("TABLE", i, "REG_NO").toString());
						sp.put("ORDER_INDEX", 0);
						sp.put("INV_REG_NO_OID", inBag.get("TABLE", i, "REG_NO_OID").toString());
						ServiceExecuter.executeInNewTx(sp);
						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception cse) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + cse.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}
			if (acceptableRecord) {
				screenMessage = new StringBuilder("İşleminiz " + sp.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir." + "\n" + screenMessage.toString());
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
			if (!errorMessage) {
				createScreenMessage(outBag, screenMessage.toString());
			}
			else {
				ExceptionHandler.throwCSException(screenMessage.toString());
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}
		return outBag;
	}

	/**
	 * MKK_TS14_CANCEL_TASFIYE_KALDIRMA_GIRIS
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TS14_CANCEL_TASFIYE_KALDIRMA_GIRIS)
 public static CSBag cancelTasfiyeKaldirmaGiris(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();
		boolean acceptableRecord = false;
		boolean errorMessage = false;
		int i = 0;
		StringBuilder screenMessage = new StringBuilder();

		try {

			sp = sp.putAll(createMessage(inBag, BankruptConstants.TS_MESSAGE_TYPE, BankruptConstants.PURPOSE_TS14_CANCEL_TASFIYE_KALDIRMA_GIRIS));

			for (i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1")
						&& Integer.parseInt(inBag.get("ROW_COUNT").toString()) > i) {
					acceptableRecord = true;
					try {
						sp.setServiceName(MksServiceEnum.TS14_TASFIYE_PROCESS);
						sp.put("TASFIYE_OID", inBag.get("TABLE", i, "TASFIYE_OID").toString());
						sp.put("PROCESS_TYPE", "IP");
						sp.put("TASFIYE_TYPE", "TK");
						sp.put("ORDER_INDEX", 0);
						sp.put("INV_REG_NO_OID", inBag.get("TABLE", i, "REG_NO_OID").toString());
						ServiceExecuter.executeInNewTx(sp);
						screenMessage.append(String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n");
					}
					catch (Exception cse) {
						screenMessage.append(String.valueOf(i + 1) + ". satırda hata :" + cse.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}

			if (acceptableRecord) {
				screenMessage = new StringBuilder("İşleminiz " + sp.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir."
						+ "\n"
						+ screenMessage);
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

			if (!errorMessage) {
				createScreenMessage(outBag, screenMessage.toString());
			}
			else {
				ExceptionHandler.throwCSException(screenMessage.toString());
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}
		return outBag;
	}

}
