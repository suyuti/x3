/*
 * Created on 25.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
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

/**
 * @author tyildirim
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH64AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : MKK_TH64_UPDATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH64_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = null;
		boolean tableChanged = false;

		try {
			// mesajın ms10 a gönderilmesi
			SP spMessage = createMessage(inBag, KSPConstants.HESAP,
					AccountConstants.PURPOSE_UPDATE_INVESTOR_MERNIS_VKN);

			// MESAJIN İŞLENMESİ
			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....

			String mbrID = inBag.get("MBR_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();
			String investorOid = inBag.get("OID").toString();
			String tcknNo = inBag.get("TC_KIMLIK_NO").toString();// Ekrandaki T.C Kimlik No Alanına Girilen T.C Değeri

			// Ekrandaki TC Kimlik No Alanının 11 hane olması kontrolü
			if (!tcknNo.equals("") && tcknNo.length() != 11) {
				ExceptionHandler.throwCSException("T.C No alanına girilen değer 11 hane olmalıdır.");
			}

			int rowCount = inBag.getSize("TABLE");
			for (int i = 0; i < rowCount; i++) {
				if (investorOid.equals(inBag.get("TABLE", i, "OID").toString())) {
					String criRegisterNumber = (inBag.existsBagKey("TABLE", i, "MKK_SICIL_NO")) ? inBag.get("TABLE", i, "MKK_SICIL_NO").toString()
							: "";

					Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber, null);

					String taxNo = inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi
																						// No
					String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();// Vergi
																							// No
					String tckNo = inBag.get("TABLE", i, "TC_KIMLIK_NO").toString();// Vergi
																					// No
					String domReal = inBag.get("TABLE", i, "UYRUK").toString();// Uyruk
																				// :
																				// Yerli/yabancı
					String real = inBag.get("TABLE", i, "KIMLIK_TIPI").toString();// Kimlik
																					// tipi
																					// :
																					// Gerçek,Tüzel,Fon,YatOrtk,Diğer
					String mernis = investor.getMernis() == null ? "" : investor.getMernis().toString();

					if (isRowChanged(investor, taxNo, tckNo, taxPayerType)) {
						tableChanged = true;
						inBag.put("TABLE", i, "DEGISTI", true);

						Account acc = AccountUtil.getAccount(mbrID, accNo, true);

						if (!(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && (!tckNo.equals("") && !tckNo.equals(mernis)))) {
							if (!(investor.getInvStat().equalsIgnoreCase(PASIF) || acc.getAccBannedStat().equalsIgnoreCase(GECICI_ISLEM_YAPAMAZ)))
								throw new KSPException(TM702_errorCode, "Hesap hareketsiz olmalıdır");
						}

						InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate("", criRegisterNumber, DEGISIKLIK_GIRIS);

						if (investorUpdate != null)
							throw new KSPException(Y175_errorCode,
									"MKK SİCİL BİLGİ DEĞİŞİKLİK Listesinde sicil numarası için durumu “GR” olan bir kayıt olmamalıdır.");

						if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
							if ((!tckNo.equals("") && StringUtils.isEmpty(mernis)) && (!StringUtils.isBlank(taxNo) && AccountUtil.isValueChanged(taxNo, investor.getTaxNo())))
								ExceptionHandler.throwCSException(new KSPException(TH508_errorCode, "Yabancı Kimlik no/Vergi No bilgilerinden yalnızca biri girilmelidir"));
							
							if (StringUtils.startsWith(tckNo, "9") && StringUtils.isNotEmpty(investor.getTaxNo()))
								ExceptionHandler.throwCSException(new KSPException(TH100_errorCode, "VKN'si olan olan sicile YKN eklenemez."));
						}

						validateInvestor(inBag);

						// PRT-11614 ile vergi no girilmişse uzunluğu 10 olmalıdır hatası her durumda verilecek
						if (!((domReal.equalsIgnoreCase(UYRUK_YERLI) && (real.equalsIgnoreCase(KIMLIK_GERCEK))) ||
								(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && !tckNo.equals("") && !tckNo.equals(mernis)))) {
							if (!taxNo.equals("") && taxNo.length() != 10) {
								ExceptionHandler.throwCSException("'Vergi No' alanın uzunluğu 10 olmalıdır.");
							}

							if (taxNo.equals("")) {
								ExceptionHandler.throwCSException(new KSPException(TM296_errorCode, "Vergi no bilgisi zorunludur."));

							}
						}

						if (domReal.equalsIgnoreCase(UYRUK_YERLI) && real.equalsIgnoreCase(KIMLIK_GERCEK) && !tckNo.equals("") && tckNo.startsWith("9")) {
							ExceptionHandler.throwCSException("Yerli gerçek kişiler için TC Kimlik No alanına YKN girişi yapılamaz.");
						}
					}
				}
			}

			if (!tableChanged)
				ExceptionHandler.throwCSException(new KSPException(Y305_errorCode, "Herhangi bir değişiklik yapılmadı."));

			for (int i = 0; i < rowCount; i++) {
				if (investorOid.equals(inBag.get("TABLE", i, "OID").toString())) {
					spIn = new SP();
					spIn.put("MEMBER_ID", mbrID);
					spIn.put("MESSAGE_OID", spMessage.getAsString("MESSAGE_OID"));
					spIn.putAll(spMessage);
					boolean degisiklikVar = (inBag.existsBagKey("TABLE", i, "DEGISTI")) ? inBag.get("TABLE", i, "DEGISTI").toBoolean() : false;

					if (degisiklikVar) {
						String criRegisterNumber = (inBag.existsBagKey("TABLE", i, "MKK_SICIL_NO")) ? inBag.get("TABLE", i, "MKK_SICIL_NO").toString()
								: "";

						Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber, null);

						spIn.put("ORDER_INDEX", i);
						String domReal = inBag.get("TABLE", i, "UYRUK").toString();// Uyruk
																					// :
																					// Yerli/yabancı
						String real = inBag.get("TABLE", i, "KIMLIK_TIPI").toString();// Kimlik
																						// tipi
																						// :
																						// Gerçek,Tüzel,Fon,YatOrtk,Diğer
						String partnerPct = inBag.get("TABLE", i, "ORTAKLIK_ORANI").toString();
						String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();
						String kimlikNo = inBag.get("TABLE", i, "TC_KIMLIK_NO").toString();

						spIn.put("UYRUK", domReal);
						spIn.put("KIMLIK_TIPI", real);
						spIn.put("ORTAKLIK_ORANI", partnerPct);
						spIn.put("MUKELLEF_TURU", taxPayerType);
						spIn.put("MKK_SICIL_NO", inBag.get("TABLE", i, "MKK_SICIL_NO").toString());
						spIn.put("MK_FLAG", inBag.get("TABLE", i, "MK_FLAG").toBoolean() ? "1" : "0");

						if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK) ||
								(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && investor.getMernis() == null
										&& StringUtils.isNotBlank(kimlikNo))) {
							if (kimlikNo.equals("")) {
								ExceptionHandler.throwCSException(
										"Kimlik tipi yerli gerçek ise; 'Mernis Bilgileri Değişiklik' için TC Kimlik No bildirilmiş olmalıdır.");
							}
							spIn.put("TC_KIMLIK_NO", inBag.get("TABLE", i, "TC_KIMLIK_NO").toString());
						}
						else {
							spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
						}

						spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MERNIS_TAXNO_INVESTOR);
						ServiceExecuter.execute(spIn);

						String screenMessage = "İşleminiz " + spMessage.getAsString("MESSAGE_ID")
								+ " Referans Numarası ile kaydedilmiştir."
								+ "\n";

						createScreenMessage(outBag, screenMessage);
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH64_VALIDATE_INVESTOR
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	public static CSBag validateInvestor(CSBag inBag) throws CSException {
		try {
			int rowCount = inBag.getSize("TABLE");

			for (int i = 0; i < rowCount; i++) {
				String degisiklik = (inBag.existsBagKey("TABLE", i, "DEGISTI")) ? inBag.get("TABLE", i, "DEGISTI").toString() : "";
				boolean degisiklikVar = (degisiklik.equals("1") ? true : false);
				if (degisiklikVar) {
					if ((inBag.existsBagKey("TABLE", i, "UNVANI") && inBag.get("TABLE", i, "UNVANI").toString().indexOf("&") > -1)
							|| (inBag.existsBagKey("TABLE", i, "ADI") && inBag.get("TABLE", i, "ADI").toString().indexOf("&") > -1) ||
							(inBag.existsBagKey("TABLE", i, "SOYADI") && inBag.get("TABLE", i, "SOYADI").toString().indexOf("&") > -1)) {
						ExceptionHandler.throwCSException(new KSPException(TM559_errorCode, "Ad, soyad, unvan bilgisi & karekteri içermemelidir"));
					}

					String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();// Vergi
																							// No

					if (taxPayerType.equals("")) {
						ExceptionHandler.throwCSException(new KSPException(TM713_errorCode, "Mükellef türü bilgisi zorunludur"));
					}

				}
			} // for
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

	public static boolean isRowChanged(Investor investor, String taxNo, String tckNo, String taxPayerType) {

		String mernis = investor.getMernis() != null ? investor.getMernis().toString() : "";

		if ((!tckNo.equals("") && !tckNo.equals(mernis)) ||
				(!taxPayerType.equals(investor.getTaxpayerType())) ||
				(!taxNo.equals("") && !taxNo.equals(investor.getTaxNo())))
			return true;

		return false;
	}

	/**
	 * SERVICE : MKK_TH64_TAX_MERNIS_NO_EXISTS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH64_TAX_MERNIS_NO_EXISTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH64_TAX_MERNIS_NO_EXISTS)
 public static CSBag isTaxMernisNoExists(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String criRegisterNumber = (inBag.existsBagKey("MKK_SICIL_NO")) ? inBag.get("MKK_SICIL_NO").toString() : "";
			Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber, null);
			String taxNo = inBag.get("VERGI_KIMLIK_NO").toString();// Vergi No
			String tckNo = inBag.get("TC_KIMLIK_NO").toString();// Vergi No
			if (StringUtils.isNotEmpty(tckNo))
				taxNo = tckNo;
			outBag.put("EXISTING_TAX_MERNIS_NO", "0");
			if (isRowChanged(investor, taxNo, tckNo, investor.getTaxpayerType())) {
				String qString = "select inv from Investor inv ";
				Query<?> query = null;
				if (!StringUtils.isEmpty(tckNo)) {
					qString += "where inv.mernis=:mernis";
					query = session.createQuery(qString);
					query.setParameter("mernis", new BigDecimal(tckNo));
				}
				else if (!StringUtils.isEmpty(taxNo)) {
					qString += "where inv.taxNo=:taxNo";
					query = session.createQuery(qString);
					query.setParameter("taxNo", taxNo);
				}
				if (null != query) {
					List list = query.list();
					if (list.size() > 0)
						outBag.put("EXISTING_TAX_MERNIS_NO", "1");
					return outBag;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}// end class
