/*
 * Created on 02.Mar.2004
 *
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;

/**
 * @author mdemir Borsa İşlem Yasağı Giriş Onay/İptal EBML kontrollerinin yapıldığı sınıf
 */
public class IY11AU extends AuroraScreenUI implements ExchangeBanConstants {
	private static String PROCESS_TYPE_APPROVE = "APPRV";
	private static String PROCESS_TYPE_CANCEL = "CANCEL";

	/**
	 * İşlem yasağı giriş kayıtlarını döndüren AURORA servisi SERVICE_NAME: MKK_IY11AU_GET_EXCHANGE_BANS
	 * 
	 * @param inBag input bilgileri
	 * @return CSBag output bilgileri
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY11AU_GET_EXCHANGE_BANS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY11AU_GET_EXCHANGE_BANS)
 public static CSBag getExchangeBans(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eb from ExchangeBan eb where eb.opStat = :opStat " +
					"order by eb.opDate desc");

			query.setParameter("opStat", KSPConstants.BAN_OP_STAT_YASAK_GIRIS);
			List list = query.list();
			ExchangeBan exchBan;

			for (int i = 0; i < list.size(); i++) {
				exchBan = (ExchangeBan) list.get(i);

				outBag.put("EXCH_BAN_LIST", i, OBJID, exchBan.getObjid());
				if (null != exchBan.getRegNoOid()) {
					outBag.put("EXCH_BAN_LIST", i, REGISTRY_NO_OID, exchBan.getRegNoOid());
					outBag.put("EXCH_BAN_LIST", i, REGISTRY_NO,
							ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchBan.getRegNoOid()).getAsString("REG_NO"));
				}
				outBag.put("EXCH_BAN_LIST", i, PARAM_KEY_CMB_BAN_ADJ_NO, exchBan.getCmbBanAdjNo());
				outBag.put("EXCH_BAN_LIST", i, PARAM_KEY_BAN_TYPE_CODE, exchBan.getBanType().getBanTypeCode());
				if (null != exchBan.getIsinMicOid()) {
					SP isinMicSP = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBan.getIsinMicOid());
					outBag.put("EXCH_BAN_LIST", i, ISIN_MIC_OID, exchBan.getIsinMicOid());
					outBag.put("EXCH_BAN_LIST", i, MIC, isinMicSP.getAsString("MIC"));
					outBag.put("EXCH_BAN_LIST", i, ISIN, isinMicSP.getAsString("ISIN"));
				}

				outBag.put("EXCH_BAN_LIST", i, PARAM_KEY_BAN_START_DATE, exchBan.getBanStartDate());
				if (null != exchBan.getBanEndDate())
					outBag.put("EXCH_BAN_LIST", i, PARAM_KEY_BAN_END_DATE, exchBan.getBanEndDate());
				if (null != exchBan.getFirstName())
					outBag.put("EXCH_BAN_LIST", i, FIRST_NAME, exchBan.getFirstName());
				if (null != exchBan.getLastName())
					outBag.put("EXCH_BAN_LIST", i, LAST_NAME, exchBan.getLastName());
				if (null != exchBan.getTitle())
					outBag.put("EXCH_BAN_LIST", i, TITLE, exchBan.getTitle());
				if (null != exchBan.getMotherName())
					outBag.put("EXCH_BAN_LIST", i, MOTHER_NAME, exchBan.getMotherName());
				if (null != exchBan.getFatherName())
					outBag.put("EXCH_BAN_LIST", i, FATHER_NAME, exchBan.getFatherName());
				if (null != exchBan.getMernis())
					outBag.put("EXCH_BAN_LIST", i, MERNIS, exchBan.getMernis());
				if (null != exchBan.getBirthDate())
					outBag.put("EXCH_BAN_LIST", i, BIRTH_DATE, exchBan.getBirthDate());
				if (null != exchBan.getBanDesc())
					outBag.put("EXCH_BAN_LIST", i, BAN_DESC, exchBan.getBanDesc());
				if (null != exchBan.getTaxNo())
					outBag.put("EXCH_BAN_LIST", i, TAX_NO, exchBan.getTaxNo());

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
	 * İşlem yasağı onay ve iptal işlemleri bu metot üzerinden yapılır SERVICE_NAME: MKK_IY11AU_PROCESS_EXCHANGE_BAN
	 * 
	 * @param inBag input bilgileri
	 * @return CSBag output bilgileri
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY11AU_PROCESS_EXCHANGE_BAN, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY11AU_PROCESS_EXCHANGE_BAN)
	public static CSBag processExchangeBan(CSBag inBag) throws CSException {
		CSBag outbag = new CSBag();
		SP spMessage = null;
		SP spOut = new SP();
		boolean isChecked = false;
		boolean isEmpty = false;

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String purpose = null;
			MksServiceEnum serviceName = null;
			String banCode = "";
			int index = 0;
			StringBuffer buf = new StringBuffer();
			for (int i = 0; i < inBag.getSize("EXCH_BAN_LIST"); i++) {
				if (inBag.get("EXCH_BAN_LIST", i, "CHK").toBoolean()) {
					buf.append(inBag.get("EXCH_BAN_LIST", i, "BAN_TYPE_CODE").toString());
					isChecked = true;
					if ("".equals(inBag.get("EXCH_BAN_LIST", i, OBJID).toString())) {
						isEmpty = true;
						break;
					}
					spOut.put("EXCH_BAN_LIST", index, OBJID, inBag.get("EXCH_BAN_LIST", i, OBJID).toString());
					index++;
				}

			}
			banCode = buf.toString();
			if (banCode.contains(BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP) || banCode.contains(BAN_TYPE_CODE_YASAGA_KONU_BAKIYEYE_ISLEM_YAP) || banCode.contains(BAN_TYPE_CODE_BAKIYE_ISLEMI_YAPMA) || banCode.contains(BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP)) {
				if (banCode.contains(BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI) || banCode.contains(BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI)
						|| banCode.contains(BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI)
						|| banCode.contains(BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI))
					throw new KSPException(ErrorConstants.IY014_errorCode, "");
				else {
					if (PROCESS_TYPE_APPROVE.equals(processType)) {
						purpose = PURPOSE_IY_NEW_BAN_APPROVE;
						serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_APPROVE;
					}
					else if (PROCESS_TYPE_CANCEL.equals(processType)) {
						purpose = PURPOSE_IY_NEW_BAN_CANCEL;
						serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_CANCEL;
					}
					else {
						ExceptionHandler.throwCSException("Geçersiz işlem tipi.İşlem tipi Onay/İptal olmalıdır.");
					}
				}

			}
			else if (banCode.contains(BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI) || banCode.contains(BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI)
					|| banCode.contains(BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI)
					|| banCode.contains(BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI)) {
				if (banCode.contains(BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP) || banCode.contains(BAN_TYPE_CODE_YASAGA_KONU_BAKIYEYE_ISLEM_YAP) || banCode.contains(BAN_TYPE_CODE_BAKIYE_ISLEMI_YAPMA) || banCode.contains(BAN_TYPE_CODE_TUM_BAKIYELERE_ISLEM_YAP))
					throw new KSPException(ErrorConstants.IY014_errorCode, "");
				else {
					if (PROCESS_TYPE_APPROVE.equals(processType)) {
						purpose = PURPOSE_NEW_SALE_BAN_ENTRY_APPROVE;
						serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_APPROVE;
					}
					else if (PROCESS_TYPE_CANCEL.equals(processType)) {
						purpose = PURPOSE_NEW_SALE_BAN_CANCEL;
						serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_CANCEL;
					}
					else {
						ExceptionHandler.throwCSException("Geçersiz işlem tipi.İşlem tipi Onay/İptal olmalıdır.");
					}
				}
			}

			// -----------------------
			// Mesaj kayıt işlemleri
			// -----------------------
			spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, purpose);
			spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));

			String msgPurpose = spMessage.getAsString(MESSAGE_PURPOSE);

			// ---------------------------------
			// Mesaj yetki kontrolü işlemleri
			// ---------------------------------
			askForPrivilage(inBag, KSPConstants.YASAK_ISLEMLERI, msgPurpose, true);

			if (PROCESS_TYPE_APPROVE.equals(processType)) {
				// onay işlemi için sadece bir kayıt seçilmeli
				if (index > 1)
					ExceptionHandler.throwCSException("Onay işlemi için sadece 1 kayıt seçilmelidir.");
			}

			spOut.putAll(spMessage);
			spOut.setServiceName(serviceName);

			if (isChecked) {
				if (!isEmpty) {
					SP spResult = ServiceExecuter.execute(spOut);
					String resultStr = "Mesajınız " + spMessage.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.";
					if (!PROCESS_TYPE_CANCEL.equals(processType)) {
						if (banCode.contains(BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI) || banCode.contains(BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI)
								|| banCode.contains(BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI)
								|| banCode.contains(BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI))
							resultStr += "\n Üretilen Satış Kısıtı Referans Numarası: " + spResult.getAsString("TRANS_BAN_REF_NO");
						else
							resultStr += "\n Üretilen Yasak Referans Numarası: " + spResult.getAsString("TRANS_BAN_REF_NO");

					}
					createScreenMessage(outbag, resultStr);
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
