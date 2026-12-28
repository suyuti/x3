/*
 * Created on 25.Şub.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IMKB_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETRELER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMETRELER1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

/**
 * ISIN-ENDEKS bilgilerinin iletilmesi
 * 
 * @author dcopur
 * @author Özlem Ataş
 *
 */
public class TM18AU extends AuroraScreenUI {

	/**
	 * Kontrol metodu
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validate(CSBag inBag) throws CSException {
		if (inBag.get(PARAM_KEY_MIC) == null || inBag.get(PARAM_KEY_MIC).toString().equals(""))
			ExceptionHandler.throwCSException("MIC kodu boş olamaz.");

		if (inBag.get(PARAM_KEY_ISIN) == null || inBag.get(PARAM_KEY_ISIN).toString().equals(""))
			ExceptionHandler.throwCSException("MIC kodu boş olamaz.");

		boolean isRecordExist = false;
		if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_SAVE_ISIN_ENDEKS)) {
			if (!inBag.existsBagKey(PARAM_KEY_PARAMETRELER))
				ExceptionHandler.throwCSException("ENDEKSLER TABLOSU boş olamaz.");

			for (int i = 0; !isRecordExist && i < inBag.getSize(PARAM_KEY_PARAMETRELER); i++) {
				if (inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_SEC_COLUMN).toString().equals("1")
						&& !(inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_CODE_COLUMN).toString().equals("")
								&& inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_DESC_COLUMN).toString().equals(""))) {
					isRecordExist = true;
				}
			}
		}
		else {
			if (!inBag.existsBagKey(PARAM_KEY_PARAMETRELER1))
				ExceptionHandler.throwCSException("ISIN ENDEKSLER TABLOSU boş olamaz.");

			for (int i = 0; !isRecordExist && i < inBag.getSize(PARAM_KEY_PARAMETRELER1); i++) {
				if (inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_SEC_COLUMN).toString().equals("1")
						&& !(inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_CODE_COLUMN).toString().equals("")
								&& inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_DESC_COLUMN).toString().equals(""))) {
					isRecordExist = true;
				}
			}

		}

		if (!isRecordExist) {
			if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_SAVE_ISIN_ENDEKS)) 
				ExceptionHandler.throwCSException("ENDEKSLER TABLOSU'nda seçilmiş değer yok.");
			else 
				ExceptionHandler.throwCSException("ISIN ENDEKSLER TABLOSU'nda seçilmiş değer yok.");
		}

	}

	/**
	 * SERVICE : MKK_TM18_PROCESS
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM18AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP spMessageRegister = null;
		String messagePurpose = null;
		String messageId = "";

		validate(inBag);

		if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_SAVE_ISIN_ENDEKS))
			messagePurpose = SecuritiesConstants.PURPOSE_NEW_ISIN_ENDEKS;
		else if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_UPDATE_ISIN_ENDEKS))
			messagePurpose = SecuritiesConstants.PURPOSE_UPDATE_ISIN_ENDEKS;
		else if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_DELETE_ISIN_ENDEKS))
			messagePurpose = SecuritiesConstants.PURPOSE_DELETE_ISIN_ENDEKS;
		else
			ExceptionHandler.throwCSException("Basılan tuş algılanamdı.");
		
		try {
			// Mesaj kayıt işlemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, messagePurpose);
			messageId = spMessageRegister.getAsString(PARAM_KEY_MESSAGE_ID);
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(e1);
		}

		spin.putAll(spMessageRegister);

		if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_SAVE_ISIN_ENDEKS))
			spin.setServiceName(MksServiceEnum.SECURITIES_SAVE_ISIN_ENDEKS);
		else if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_UPDATE_ISIN_ENDEKS))
			spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ISIN_ENDEKS);
		else if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_DELETE_ISIN_ENDEKS))
			spin.setServiceName(MksServiceEnum.SECURITIES_DELETE_ISIN_ENDEKS);

		try {
			/**
			 * // İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir.
			 * Hata kodu = "MY04” Mesaj Kodu : Kıymet Transfer Giriş, Üye Kodu :Kıymet Gönderen Üye Kodu, İşlev:Giriş
			 **/

			askForPrivilage(inBag, spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE), spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE), KSPConstants.MKK_CODE,
					spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER), true);
		}
		catch (Exception e3) {

			ExceptionHandler.throwCSException(e3);

		}

		if (inBag.get(PARAM_KEY_PURPOSE).toString().equals(SecuritiesConstants.TM18_SAVE_ISIN_ENDEKS)) {
			for (int i = 0; i < inBag.getSize(PARAM_KEY_PARAMETRELER); i++) {

				if (inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_SEC_COLUMN).toString().equals("1")
						&& !(inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_CODE_COLUMN).toString().equals("")
								&& inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_DESC_COLUMN).toString().equals(""))) {
					try {
						spin.put(PARAM_KEY_TARIH, inBag.get(PARAM_KEY_IMKB_DATE).toString());
						spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
						spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC).toString());
						spin.put(PARAM_KEY_ENDEKS_CODE, inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_CODE_COLUMN).toString());
						spin.put(PARAM_KEY_ENDEKS_DESC, inBag.get(PARAM_KEY_PARAMETRELER, i, SecuritiesConstants.ENDEKS_DESC_COLUMN).toString());
						spin.put(PARAM_KEY_ORDER_INDEX, i);

						/**
						 * MIC + ISIN kontrolü yapılır. #input:ISIN,MIC,USER_TYPE,MSG_TYPE,MSG_FUNCTION output:ISIN_MIC_OID
						 */

						SP securitySP = new SP();
						SP securitySPout;
						securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
						securitySP.put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN));
						securitySP.put(PARAM_KEY_MIC, spin.getAsString(PARAM_KEY_MIC));
						securitySP.put(PARAM_KEY_USER_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
						securitySP.put(PARAM_KEY_MSG_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
						securitySP.put(PARAM_KEY_MSG_FUNCTION, spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));

						securitySPout = ServiceExecuter.execute(securitySP);
						securitySP.putAll(securitySPout);

						spin.put(PARAM_KEY_ISIN_MIC_OID, securitySP.getAsString(PARAM_KEY_ISIN_MIC_OID));

						ServiceExecuter.execute(spin);

						makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString(PARAM_KEY_ORDER_INDEX), false);

						createScreenMessage(outBag, "işleminiz başarılı bir şekilde " + messageId + " mesaj numarasıyla kaydedilmiştir.");
					}
					catch (KSPException e) {

						createScreenMessage(outBag, "işleminiz " + messageId + " mesaj numarasıyla kaydedilmiştir. İşlem sonucu hata kodu: "
								+ e.getCode() + "  " + e.getMessage());

						handleException(e);
					}
					catch (Exception e) {
						handleException(e);
					}
				}
			}
		}
		else {

			for (int i = 0; i < inBag.getSize(PARAM_KEY_PARAMETRELER1); i++) {

				if (inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_SEC_COLUMN).toString().equals("1")
						&& !(inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_CODE_COLUMN).toString().equals("")
								&& inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_DESC_COLUMN).toString().equals(""))) {
					try {

						spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
						spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC).toString());
						spin.put(PARAM_KEY_ENDEKS_CODE, inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_CODE_COLUMN).toString());
						spin.put(PARAM_KEY_ENDEKS_DESC, inBag.get(PARAM_KEY_PARAMETRELER1, i, SecuritiesConstants.ENDEKS_DESC_COLUMN).toString());
						spin.put(PARAM_KEY_ORDER_INDEX, i);

						/**
						 * MIC + ISIN kontrolü yapılır. #input:ISIN,MIC,USER_TYPE,MSG_TYPE,MSG_FUNCTION output:ISIN_MIC_OID
						 */

						SP securitySP = new SP();
						SP securitySPout;
						securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
						securitySP.put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN));
						securitySP.put(PARAM_KEY_MIC, spin.getAsString(PARAM_KEY_MIC));
						securitySP.put(PARAM_KEY_USER_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
						securitySP.put(PARAM_KEY_MSG_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
						securitySP.put(PARAM_KEY_MSG_FUNCTION, spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));

						securitySPout = ServiceExecuter.execute(securitySP);
						securitySP.putAll(securitySPout);

						spin.put(PARAM_KEY_ISIN_MIC_OID, securitySP.getAsString(PARAM_KEY_ISIN_MIC_OID));

						ServiceExecuter.execute(spin);

						makeNotification(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, spin.getAsString(PARAM_KEY_ORDER_INDEX), false);

						createScreenMessage(outBag, "işleminiz başarılı bir şekilde " + messageId + " mesaj numarasıyla kaydedilmiştir.");

					}
					catch (KSPException e) {
						createScreenMessage(outBag, "işleminiz " + messageId + " mesaj numarasıyla kaydedilmiştir. İşlem sonucu hata kodu: " + e.getCode() + "  " + e.getMessage());

						handleException(e);
					}
					catch (Exception e) {
						handleException(e);
					}
				}
			}
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TM18AU_LIST_ISIN_ENDEKS_FOR_TABLE
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM18AU_LIST_ISIN_ENDEKS_FOR_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM18AU_LIST_ISIN_ENDEKS_FOR_TABLE)
 public static CSBag listIsinMicEndeksForTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {

			if (inBag.get(PARAM_KEY_ISIN) == null || inBag.get(PARAM_KEY_ISIN).toString().equals(""))
				ExceptionHandler.throwCSException("Sorgulamak için ISIN kodu girilmelidir.");

			if (inBag.get(PARAM_KEY_MIC) == null || inBag.get(PARAM_KEY_MIC).toString().equals(""))
				ExceptionHandler.throwCSException("Sorgulamak için MIC kodu girilmelidir.");

			session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("     select                                            ");
			queryBuilder.append("                micEn.endeksCode,                      ");
			queryBuilder.append("                micEn.endeksDesc,                      ");
			queryBuilder.append("                isinEn.imkbDate                        ");
			queryBuilder.append("       from                                            ");
			queryBuilder.append("                IsinEndeks as isinEn,                  ");
			queryBuilder.append("                MicEndeks as micEn,                    ");
			queryBuilder.append("                IsinsMic as isMic                      ");
			queryBuilder.append("      where                                            ");
			queryBuilder.append("                isinEn.endeksOid=micEn.objid           ");
			queryBuilder.append("        and     isinEn.isinMicOid=isMic.objid          ");
			queryBuilder.append("        and     isMic.isin.isin=:isin                  ");
			queryBuilder.append("        and     isMic.mic.mic=:mic                     ");
			queryBuilder.append("        and     isinEn.opStat = 'GR'                   ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_MIC, inBag.get(PARAM_KEY_MIC).toString());
			query.setParameter(QUERY_PARAM_ISIN, inBag.get(PARAM_KEY_ISIN).toString());

			List<Object[]> it = query.list();
			for (int i = 0; i < it.size(); ++i) {
				Object[] row = it.get(i);

				outBag.put(PARAM_KEY_PARAMETRELER, i, PARAM_KEY_ENDEKS_CODE, row[0].toString());
				outBag.put(PARAM_KEY_PARAMETRELER, i, PARAM_KEY_ENDEKS_DESC, row[1].toString());
				outBag.put(PARAM_KEY_PARAMETRELER, i, PARAM_KEY_IMKB_DATE, MKKDateTimeUtil.formatAsDateSlash((Date) row[2]));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

}
