/*
 * Created on 02.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;

/**
 * @author mdemir Borsa İşlem Yasağı Kaldırma Onay/İptal EBML kontrollerinin yapıldığı sınıf
 */
public class IY15AU extends AuroraScreenUI implements ExchangeBanConstants {
	private static String PROCESS_TYPE_APPROVE = "APPRV";
	private static String PROCESS_TYPE_CANCEL = "CANCEL";

	/**
	 * İşlem yasağı kaldırma giriş kayıtlarını döndüren AURORA servisi SERVICE_NAME: MKK_IY15AU_GET_EXCHANGE_BAN_UPDATES
	 * 
	 * @param inBag input bilgileri
	 * @return CSBag output bilgileri
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY15AU_GET_EXCHANGE_BAN_UPDATES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY15AU_GET_EXCHANGE_BAN_UPDATES)
 public static CSBag getExchangeBanUpdates(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eb from ExchangeBanUpdate eb where eb.opStat = :opStat");

			query.setParameter("opStat", KSPConstants.BAN_OP_STAT_KALDIRMA_GIRIS);
			List list = query.list();
			ExchangeBanUpdate exchBanUpdate;

			for (int i = 0; i < list.size(); i++) {
				exchBanUpdate = (ExchangeBanUpdate) list.get(i);

				outBag.put("EXCH_BAN_UPDATE_LIST", i, OBJID, exchBanUpdate.getObjid());
				if (null != exchBanUpdate.getRegNoOid()) {
					outBag.put("EXCH_BAN_UPDATE_LIST", i, REGISTRY_NO_OID, exchBanUpdate.getRegNoOid());
					outBag.put("EXCH_BAN_UPDATE_LIST", i, REGISTRY_NO,
							ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchBanUpdate.getRegNoOid()).getAsString("REG_NO"));
				}
				outBag.put("EXCH_BAN_UPDATE_LIST", i, PARAM_KEY_CMB_BAN_ADJ_NO, exchBanUpdate.getCmbBanAdjNo());
				outBag.put("EXCH_BAN_UPDATE_LIST", i, PARAM_KEY_BAN_TYPE_CODE, exchBanUpdate.getBanType().getBanTypeCode());
				if (null != exchBanUpdate.getIsinMicOid()) {
					SP isinMicSP = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBanUpdate.getIsinMicOid());
					outBag.put("EXCH_BAN_UPDATE_LIST", i, ISIN_MIC_OID, exchBanUpdate.getIsinMicOid());
					outBag.put("EXCH_BAN_UPDATE_LIST", i, MIC, isinMicSP.getAsString("MIC"));
					outBag.put("EXCH_BAN_UPDATE_LIST", i, ISIN, isinMicSP.getAsString("ISIN"));
				}

				outBag.put("EXCH_BAN_UPDATE_LIST", i, PARAM_KEY_BAN_START_DATE, exchBanUpdate.getBanStartDate());
				if (null != exchBanUpdate.getBanEndDate())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, PARAM_KEY_BAN_END_DATE, exchBanUpdate.getBanEndDate());
				if (null != exchBanUpdate.getFirstName())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, FIRST_NAME, exchBanUpdate.getFirstName());
				if (null != exchBanUpdate.getLastName())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, LAST_NAME, exchBanUpdate.getLastName());
				if (null != exchBanUpdate.getTitle())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, TITLE, exchBanUpdate.getTitle());
				if (null != exchBanUpdate.getMotherName())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, MOTHER_NAME, exchBanUpdate.getMotherName());
				if (null != exchBanUpdate.getFatherName())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, FATHER_NAME, exchBanUpdate.getFatherName());
				if (null != exchBanUpdate.getMernis())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, MERNIS, exchBanUpdate.getMernis());
				if (null != exchBanUpdate.getBirthDate())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, BIRTH_DATE, exchBanUpdate.getBirthDate());
				if (null != exchBanUpdate.getCmbBanAbolNo())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, CMB_BAN_ABOL_NO, exchBanUpdate.getCmbBanAbolNo());

				outBag.put("EXCH_BAN_UPDATE_LIST", i, BAN_REMOVE_TYPE_CODE, exchBanUpdate.getBanCancelType().getBanCancelTypeCode());
				if (null != exchBanUpdate.getBanCancelTransType())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, BAN_BAL_TRANS_OP_TYPE_CODE,
							exchBanUpdate.getBanCancelTransType().getBanBalanceTransTypeCode());

				if (null != exchBanUpdate.getCourtAdjNo())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, COURT_ADJ_NO, exchBanUpdate.getCourtAdjNo());
				if (null != exchBanUpdate.getCourtName())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, COURT_NAME, exchBanUpdate.getCourtName());
				if (null != exchBanUpdate.getBanCancelDescription())
					outBag.put("EXCH_BAN_UPDATE_LIST", i, BAN_REMOVE_EXPLANATION, exchBanUpdate.getBanCancelDescription());

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * İşlem yasağı kaldırma onay ve iptal işlemleri bu metot üzerinden yapılır SERVICE_NAME: MKK_IY15AU_PROCESS_EXCHANGE_BAN_UPDATE
	 * 
	 * @param inBag input bilgileri
	 * @return CSBag output bilgileri
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY15AU_PROCESS_EXCHANGE_BAN_UPDATE)
 public static CSBag processExchangeBanUpdate(CSBag inBag) throws CSException {
		CSBag outbag = new CSBag();
		SP spMessage = null;
		SP spOut = new SP();
		boolean isChecked = false;
		boolean isEmpty = false;

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String purpose = null;
			MksServiceEnum serviceName = null;

			if (PROCESS_TYPE_APPROVE.equals(processType)) {
				purpose = PURPOSE_IY_REMOVE_BAN_APPROVE;
				serviceName = MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_APPROVE;
			}
			else if (PROCESS_TYPE_CANCEL.equals(processType)) {
				purpose = PURPOSE_IY_REMOVE_BAN_CANCEL;
				serviceName = MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_CANCEL;
			}
			else {
				ExceptionHandler.throwCSException("Geçersiz işlem tipi.İşlem tipi Onay/İptal olmalıdır.");
			}

			// ------------------------
			// Mesaj kayıt işlemi
			// ------------------------
			spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, purpose);
			spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));

			// -------------------------------
			// Yetki kontrol işlemi
			// -------------------------------
			askForPrivilage(inBag, KSPConstants.YASAK_ISLEMLERI, purpose, true);

			int index = 0;
			for (int i = 0; i < inBag.getSize("EXCH_BAN_UPDATE_LIST"); i++) {
				if (inBag.get("EXCH_BAN_UPDATE_LIST", i, "CHK").toBoolean()) {
					isChecked = true;
					if ("".equals(inBag.get("EXCH_BAN_UPDATE_LIST", i, OBJID).toString())) {
						isEmpty = true;
						break;
					}
					spOut.put("EXCH_BAN_UPDATE_LIST", index, "EXCH_BAN_UPDATE_OID", inBag.get("EXCH_BAN_UPDATE_LIST", i, OBJID).toString());
					index++;
				}
			}

			if (PROCESS_TYPE_APPROVE.equals(processType)) {
				// onay işlemi için sadece bir kayıt seçilmeli
				if (index > 1)
					ExceptionHandler.throwCSException("Onay işlemi için sadece 1 kayıt seçilmelidir.");
			}

			if (PROCESS_TYPE_CANCEL.equals(processType)) {
				// iptal işlemi için sadece bir kayıt seçilmeli
				if (index > 1)
					ExceptionHandler.throwCSException("İptal işlemi için sadece 1 kayıt seçilmelidir.");
			}

			spOut.putAll(spMessage);
			spOut.setServiceName(serviceName);

			if (isChecked) {
				if (!isEmpty) {
					ServiceExecuter.execute(spOut);
					createScreenMessage(outbag, "Mesajınız " + spMessage.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
				}
				else {
					createScreenMessage(outbag, "Boş kayıt seçildi. Seçiminizi kontrol ediniz.");
				}
			}
			else {
				createScreenMessage(outbag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outbag;

	}
}
