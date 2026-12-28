package tr.com.mkk.ksp.common.captcha;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPTCHA_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IMAGE_DATA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALT;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.patchca.color.SingleColorFactory;
import org.patchca.filter.predefined.DoubleRippleFilterFactory;
import org.patchca.service.ConfigurableCaptchaService;
import org.patchca.utils.encoder.EncoderHelper;
import org.patchca.word.AdaptiveRandomWordFactory;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.utility.crypto.base.CSBase64;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;

public class CaptchaAU extends AuroraScreenUI {
	
	private static final String DEFAULT_CAPTCHA_COLORS     = "24,27,204";
	private static final String DEFAULT_CAPTCHA_CHARACTERS = "123456789";
	private static final String GP_MKS_LOGIN_CAPTCHA_COLOR = "MKS_LOGIN_CAPTCHA_COLOR";
	private static final String GP_MKS_CAPTCHA_CHARACTERS  = "MKS_CAPTCHA_CHARACTERS";
	
	/**
	 * Service Name : MKK_CAPTCHA_GENERATOR
	 * 
	 * @param iBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_CAPTCHA_GENERATOR)
	public static CSBag generateCaptcha(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();

		try(ByteArrayOutputStream jpegOutputStream = new ByteArrayOutputStream()) {
			String salt              = UUID.randomUUID().toString();
			String[] captchaColors   = CacheUtil.getGeneralParamValue(GP_MKS_LOGIN_CAPTCHA_COLOR, DEFAULT_CAPTCHA_COLORS).split(",");
			String captchaCharacters = CacheUtil.getGeneralParamValue(GP_MKS_CAPTCHA_CHARACTERS , DEFAULT_CAPTCHA_CHARACTERS);
			
			AdaptiveRandomWordFactory wordFactory = new AdaptiveRandomWordFactory();
			wordFactory.setCharacters(captchaCharacters);
			
			ConfigurableCaptchaService cs = new ConfigurableCaptchaService();
			cs.setColorFactory(new SingleColorFactory(new Color(Integer.parseInt(captchaColors[0]), Integer.parseInt(captchaColors[1]), Integer.parseInt(captchaColors[2]))));
			cs.setFilterFactory(new DoubleRippleFilterFactory());
			cs.setWordFactory(wordFactory);

			String challenge = EncoderHelper.getChallangeAndWriteImage(cs, "jpeg", jpegOutputStream);
			String imageData = CSBase64.encode(jpegOutputStream.toByteArray());

			oBag.put(PARAM_KEY_IMAGE_DATA, imageData);
			oBag.put(PARAM_KEY_SALT, salt);

			CaptchaCache captchaCache = new CaptchaCache();
			captchaCache.setKey(salt);
			captchaCache.setChallenge(challenge);

			CacheHelper.putObjectForInstance(CacheType.HAZELCAST, CaptchaCache.CAPTCHA_CACHE_NAME, captchaCache, captchaCache.getKey(), 20L);
		}
		catch (Exception e) {
			throw new CSException(e);
		}

		return oBag;
	}

	/**
	 * Service Name : MKK_CAPTCHA_VALIDATOR
	 * 
	 * @param iBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_CAPTCHA_VALIDATOR)
	public static CSBag validateCaptcha(CSBag iBag) throws CSException {
		try {
			String salt = iBag.get(PARAM_KEY_SALT).toString();
			String captchaValue = iBag.get(PARAM_KEY_CAPTCHA_VALUE).toString();
			
			if (StringUtils.isBlank(captchaValue))
				throw new KSPException(BaseErrorConstants.CPC01_errorCode, "Lütfen güvenlik kodu değerini giriniz.");

			if (StringUtils.isBlank(salt))
				throw new KSPException(BaseErrorConstants.CPC03_errorCode, "Salt değeri boş olamaz.");

			CaptchaCache captchaCatche = (CaptchaCache) CacheHelper.getObject(CacheType.HAZELCAST, CaptchaCache.CAPTCHA_CACHE_NAME, salt);

			boolean isValid = captchaCatche != null && StringUtils.equals(captchaCatche.getChallenge(), captchaValue);

			CacheHelper.removeObjectForInstance(CacheType.HAZELCAST, CaptchaCache.CAPTCHA_CACHE_NAME, salt);
			if (!isValid)
				throw new KSPException(BaseErrorConstants.CPC02_errorCode, "Güvenlik kodu değeri doğrulanamadı, lütfen yenileyerek tekrar deneyiniz.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return iBag;
	}
}