package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.Investor;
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

public class TH80AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.SERVICE_ACCOUNT_INVESTOR_PASSWORD_REQUEST)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		MksServiceEnum serviceName = null;
		try {

			SP spin = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_SICIL_SIFRE_TALEP);

			if (inBag.get("OP_STAT").toString().trim().equals("SAVE")) {
				Investor investor = AccountUtil.getInvestorByRegNo(inBag.get("INV_REG_NO").toString());
				if (investor == null)
					throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");

				if ((investor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI) && investor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK))
						|| (investor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI)
								&& (investor.getGercekTuzel().equals(KSPConstants.KIMLIK_TUZEL) || investor.getGercekTuzel().equals(KSPConstants.KIMLIK_FON)
										|| investor.getGercekTuzel().equals(KSPConstants.KIMLIK_DIGER) || investor.getGercekTuzel().equals(KSPConstants.KIMLIK_YATORTK))))
					throw new KSPException(ErrorConstants.TH014_errorCode, "Yerli Gerçek yatırımcı için şifre talebinde bulunulamaz.");

				serviceName = MksServiceEnum.ACCOUNT_INVESTOR_PASSWORD_REQUEST;
			}
			else {
				serviceName = MksServiceEnum.ACCOUNT_INVESTOR_PASSWORD_CANCEL;
			}

			spin.setServiceName(serviceName);
			spin.put("INV_REG_NO", inBag.get("INV_REG_NO").toString());
			spin.put("CON_REC_PERSON", inBag.existsBagKey("CON_REC_PERSON") ? inBag.get("CON_REC_PERSON").toString() : "");

			ServiceExecuter.execute(spin);

			String infoMessage = "";

			if (StringUtils.isNotBlank(inBag.get("INV_REG_NO").toString())) {
				SP addressSP = new SP();
				addressSP.put("REGISTRY_NO", inBag.get("INV_REG_NO").toString());
				addressSP.put("ADDRESS_TYPE", KSPConstants.ADRES_IRTIBAT);
				addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INV_ADDRESS);
				addressSP = ServiceExecuter.execute(addressSP);

				if (addressSP.existsKey("COUNTRY_CODE")) {
					if (!StringUtils.equals("TR", addressSP.getAsString("COUNTRY_CODE")))
						infoMessage = "MKK Sicil-Şifre mektubu sistemde kayıtlı adrese PTT aracılığı ile gönderilecektir. \n" +
								"Mektubun PTT'den farklı bir dağıtıcı ile gönderilmesini istiyorsanız \n" +
								"mkk.yardimmasasi@mkk.com.tr e-posta adresine başvuruda bulunabilirsiniz. \n";
				}
			}

			String msg = " Mesajınız " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n" + infoMessage;
			createScreenMessage(outBag, msg);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_REGISTRY_COUNTRY_DISTRICT_POSTPRICE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_REGISTRY_COUNTRY_DISTRICT_POSTPRICE)
 public static CSBag loadPostPrice(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if (StringUtils.isBlank(inBag.get("REGISTRY_NO_OID").toString()))
				ExceptionHandler.throwCSException("Sicil numarası giriniz!");

			SP addressSP = AddressUtil.getAddressOfInvestor(new SP().put("INV_OID", inBag.get("REGISTRY_NO_OID").toString()));

			Country country = AccountUtil.getCountryByCode(addressSP.getAsString("COUNTRY_CODE"));

			if (country != null)
				if (country.getDistrict() != null)
					if (country.getDistrict().getPostPrice() != null)
						if (StringUtils.isNotBlank(country.getDistrict().getPostPrice().toString()))
							outBag.put("UCRET", country.getDistrict().getPostPrice().toString());

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
