/*
 * Created on 25.Şub.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.Iterator;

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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

/**
 * Ek tanım kod tanımlanması ile ilgili sınıf
 * 
 * @author dcopur
 * @author Özlem Ataş
 */
public class TM14AU extends AuroraScreenUI {

	/**
	 * Ek tanım değerleri bulunur
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM14_EK_TANIM_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM14_EK_TANIM_VALUES)
 public static CSBag getAddDefValues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String ektanimKodu = inBag.get("EKTANIMKODU").toString();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session
					.createQuery("select addef from SecAdditionalDef as addef where addef.addDefCode =:addDefCode");

			query.setParameter("addDefCode", ektanimKodu);

			Iterator iter = query.iterate();

			SecAdditionalDef addDef = null;

			if (iter.hasNext()) {

				addDef = (SecAdditionalDef) iter.next();

				outBag.put("EKTANIMKODU", addDef.getAddDefCode());
				outBag.put("ACIKLAMA", addDef.getAddDefDesc());
				outBag.put("HALKAACIKLIKDURUMU", addDef.getOpenCloseFlag());
				outBag.put("BAGLAM", addDef.getContext());
				outBag.put("NAMAHAMILINE", addDef.getBearNominee());
				outBag.put("INTIFA", addDef.getUsufruct());
				outBag.put("YASAKLILIKDURUMU", addDef.getBanStat());
				outBag.put("YASAKLILIKREFERANSDURUMU", addDef.getBanRefNo());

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
	 * Ek tanım kodu tanımlanması ile ilgili kontroller yapılır
	 * 
	 * @param inbag
	 * @throws CSException
	 */
	protected void validate(CSBag inbag) throws CSException {

	}

	/**
	 * mesajın amacına göre Ek tanım eklenmesi, güncelleme, iptal işlemleri yapılır ilgili servis çağrılır
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM14_CREATE_000)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		String desc = null;
		try {
			if (inBag.get("ISLEMTIP").toString().equals("G")) {
				SP spMessageRegister = null;
				try {
					// Mesaj kayıt işlemi..
					spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_NEW_ADDDEF);
				}
				catch (KSPException e1) {
					ExceptionHandler.throwCSException(e1);
				}

				// mesajın kaydından dönen bilgilerin kaydedilmesi
				spin.putAll(spMessageRegister);

				// Açıklama alanının oluşturulması
				SP descSP = new SP();
				descSP
						.setServiceName(MksServiceEnum.SECURITIES_CREATE_ADDDEF_DESCRIPTION);
				SPUtil.copyCSBagIntoSP(inBag, descSP);
				descSP = ServiceExecuter.execute(descSP);
				if (descSP.existsKey("ADDDEF_DESC")) {
					desc = descSP.getAsString("ADDDEF_DESC");
				}

				// mesajın işlenmesi
				spin.setServiceName(MksServiceEnum.SECURITIES_NEW_SEC_ADDDEFF);
				spin.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
				spin.put("ACIKLAMA", desc);
				spin.put("HALKAACIKLIKDURUMU", inBag.get("HALKAACIKLIKDURUMU")
						.toString());
				if (inBag.existsBagKey("BAGLAM"))
					spin.put("BAGLAM", inBag.get("BAGLAM").toString());
				spin
						.put("NAMA_HAMILINE", inBag.get("NAMA_HAMILINE")
								.toString());

				if (inBag.existsBagKey("INTIFA_KAPSAMI")
						&& !(inBag.get("INTIFA_KAPSAMI") == null)
						&& !(inBag.get("INTIFA_KAPSAMI").toString().equals(""))) {
					spin.put("INTIFA_KAPSAMI", inBag.get("INTIFA_KAPSAMI")
							.toString());
				}
				else {
					spin.put("INTIFA_KAPSAMI",
							SecuritiesConstants.ADD_DEF_CODE_INTIFA_YOK);
				}

				spin.put("YASAKLILIKDURUMU", inBag.get("YASAKLILIKDURUMU")
						.toString());
				spin.put("ORDER_INDEX", 0);
				if (inBag.get("YASAKLILIKREFERANSDURUMU").toString().length() > 0)
					spin.put("YASAKLILIKREFERANSDURUMU", inBag.get(
							"YASAKLILIKREFERANSDURUMU").toString());

				ServiceExecuter.execute(spin);

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString("ORDER_INDEX"), false);

				createSuccessScreenMessage(outBag, spMessageRegister.getAsString("MESSAGE_ID"));
			}
			else if (inBag.get("ISLEMTIP").toString().equals("D")) {
				SP spMessageRegister = null;
				try {
					// Mesaj kayıt işlemi..
					spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_UPDATE_ADDDEF);
				}
				catch (KSPException e1) {
					ExceptionHandler.throwCSException(e1);
				}

				// Açıklama alanının oluşturulması
				SP descSP = new SP();
				descSP
						.setServiceName(MksServiceEnum.SECURITIES_CREATE_ADDDEF_DESCRIPTION);
				SPUtil.copyCSBagIntoSP(inBag, descSP);
				descSP = ServiceExecuter.execute(descSP);
				if (descSP.existsKey("ADDDEF_DESC")) {
					desc = descSP.getAsString("ADDDEF_DESC");
				}

				// mesajın kaydından dönen bilgilerin kaydedilmesi
				spin.putAll(spMessageRegister);

				// mesajın işlenmesi

				spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_SEC_ADDDEFF);
				spin.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
				spin.put("ACIKLAMA", desc);
				spin.put("HALKAACIKLIKDURUMU", inBag.get("HALKAACIKLIKDURUMU")
						.toString());
				spin.put("BAGLAM", inBag.get("BAGLAM").toString());
				spin
						.put("NAMA_HAMILINE", inBag.get("NAMA_HAMILINE")
								.toString());

				if (inBag.existsBagKey("INTIFA_KAPSAMI")
						&& !(inBag.get("INTIFA_KAPSAMI") == null)
						&& !(inBag.get("INTIFA_KAPSAMI").toString().equals(""))) {
					spin.put("INTIFA_KAPSAMI", inBag.get("INTIFA_KAPSAMI")
							.toString());
				}
				else {
					spin.put("INTIFA_KAPSAMI",
							SecuritiesConstants.ADD_DEF_CODE_INTIFA_YOK);
				}

				spin.put("YASAKLILIKDURUMU", inBag.get("YASAKLILIKDURUMU")
						.toString());
				spin.put("ORDER_INDEX", 0);
				if (inBag.get("YASAKLILIKREFERANSDURUMU").toString().length() > 0)
					spin.put("YASAKLILIKREFERANSDURUMU", inBag.get(
							"YASAKLILIKREFERANSDURUMU").toString());

				ServiceExecuter.execute(spin);

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString("ORDER_INDEX"), false);

				createSuccessScreenMessage(outBag, spMessageRegister.getAsString("MESSAGE_ID"));
			}
			else if (inBag.get("ISLEMTIP").toString().equals("I")) {
				SP spMessageRegister = null;
				try {
					// Mesaj kayıt işlemi..
					spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_DELETE_ADDDEF);
				}
				catch (KSPException e1) {
					ExceptionHandler.throwCSException(e1);
				}

				// mesajın kaydından dönen bilgilerin kaydedilmesi
				spin.putAll(spMessageRegister);

				// mesajın işlenmesi
				spin.setServiceName(MksServiceEnum.SECURITIES_DELETE_SEC_ADDDEFF);
				spin.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
				spin.put("ORDER_INDEX", 0);

				ServiceExecuter.execute(spin);

				makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString("ORDER_INDEX"), false);

				createSuccessScreenMessage(outBag, spMessageRegister.getAsString("MESSAGE_ID"));
			}
		}
		catch (KSPException e) {
			handleException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(
					e);
		}

		return outBag;

	}

}
