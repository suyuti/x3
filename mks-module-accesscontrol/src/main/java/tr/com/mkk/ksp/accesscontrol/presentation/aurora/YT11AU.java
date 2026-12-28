package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants.PURPOSE_NEW_USER_YT11;
import static tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants.YT_MESSAGE_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPConstants.EMPTY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADRES_IRTIBAT_CEP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_ADRESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANICI_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LASTNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TC_KIMLIK_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMSILCI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERIFY;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.member.orm.Member;

public class YT11AU extends AuroraScreenUI {

	/**
	 * Yeni Kullanıcı Ekleme Service: MKK_YT11_CREATE_USER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT11_CREATE_USER)
	public static CSBag createUser(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		try {
			if (inBag.get(PARAM_KEY_KURUM).toString().equals(EMPTY))
				throw new KSPException(ErrorConstants.YT117_errorCode,"Kurum seçimi yapılmalıdır.");

			SP user = new SP();
			user.put(PARAM_KEY_USER_CODE, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			user.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			user = ServiceExecuter.execute(user);

			Member member = HibernateUtil.getSession().get(Member.class, user.getAsString(PARAM_KEY_MBR_ID_OID));

			YT10AU.validateNewUser(inBag);

			if (!inBag.get(PARAM_KEY_KURUM).toString().equals(member.getMbrId()))
				throw new KSPException(ErrorConstants.YT116_errorCode,"Farklı bir üyede kullanıcı tanımlayamazsınız.");

			SP spin      = new SP();
			SP messageSP = createMessage(inBag, KSPConstants.YETKI, PURPOSE_NEW_USER_YT11);

			spin.putAll(messageSP);

			spin.put(PARAM_KEY_MERNIS, inBag.get(PARAM_KEY_TC_KIMLIK_NO).toString());
			spin.put(PARAM_KEY_BIRTH_DATE, inBag.get(PARAM_KEY_BIRTH_DATE).toString());
			spin.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MERNIS_FROM_KPS);
			SP mernisSP = ServiceExecuter.execute(spin);

			if (!(StringUtils.equals(mernisSP.getAsStringNotFound(PARAM_KEY_NAME), inBag.get(PARAM_KEY_AD).toString())
			        && StringUtils.equals(mernisSP.getAsStringNotFound(PARAM_KEY_LASTNAME), inBag.get(PARAM_KEY_SOYAD).toString())))
				throw new CSException(0, "Kimlik bilgileriniz uyuşmamaktadır. Lütfen düzeltip tekrar deneyiniz.");

			AccessControlUtil.checkUserBannedControl(inBag.get(PARAM_KEY_KULLANICI_TIPI).toString(),
			        								 inBag.get(PARAM_KEY_TC_KIMLIK_NO).toString(), false);

			spin.put(PARAM_KEY_RECEIVER, MKK_CODE);
			spin.put(PARAM_KEY_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			spin.put(PARAM_KEY_SENDER_MEMBER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			spin.put(PARAM_KEY_KURUM, inBag.get(PARAM_KEY_KURUM).toString());
			spin.put(PARAM_KEY_KULLANICI_TIPI, inBag.get(PARAM_KEY_KULLANICI_TIPI).toString());
			spin.put(PARAM_KEY_TEMSILCI_TURU, inBag.get(PARAM_KEY_TEMSILCI_TURU).toString());
			spin.put(PARAM_KEY_AD, inBag.get(PARAM_KEY_AD).toString());
			spin.put(PARAM_KEY_SOYAD, inBag.get(PARAM_KEY_SOYAD).toString());
			spin.put(PARAM_KEY_TC_KIMLIK_NO, inBag.get(PARAM_KEY_TC_KIMLIK_NO).toString());
			spin.put(PARAM_KEY_EMAIL_ADRESI, inBag.get(PARAM_KEY_EMAIL_ADRESI).toString());
			spin.put(PARAM_KEY_ADRES_IRTIBAT_CEP_NO, inBag.get(PARAM_KEY_ADRES_IRTIBAT_CEP_NO).toString());
			spin.put(PARAM_KEY_VERIFY, inBag.get(PARAM_KEY_VERIFY).toString());
			spin.put(YT_MESSAGE_ORDER_INDEX, "1");
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_NEW_USER);
			ServiceExecuter.execute(spin);

			String screenMessage;
			if (inBag.get(PARAM_KEY_TEMSILCI_TURU).toString().equals(KSPConstants.SUNUCU_SERTIFIKASI))
				screenMessage = inBag.get(PARAM_KEY_KURUM).toString() + " için SİSTEM kullanıcısı tanımlama giriş işlemi başarıyla tamamlanmıştır.";
			else
				screenMessage = spin.getAsString(PARAM_KEY_AD) + " " + spin.getAsString(PARAM_KEY_SOYAD) + " için kullanıcı tanımlama giriş işlemi başarıyla tamamlanmıştır.";

			createScreenMessage(outBag, screenMessage);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
