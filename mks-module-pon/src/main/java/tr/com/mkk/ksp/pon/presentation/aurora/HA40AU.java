/**
 * 
 */
package tr.com.mkk.ksp.pon.presentation.aurora;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;

/**
 * @author mcopur
 *
 */
public class HA40AU extends AuroraScreenUI {

	/**
	 * Service:MKK_HA40AU_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA40AU_PROCESS)
 public static CSBag process(CSBag inBag) throws KSPException, CSException {
		CSBag spout = new CSBag();
		try {
			if (inBag.get("OP_TYPE").toString().equals("I")) {
				if (inBag.get("ISSUER_MEMBER_CODE").toString().equals(""))
					ExceptionHandler.throwCSException("Üye Kodu Bilgisi Dolu Olmalıdır.");
				if (inBag.get("OP_TYPE").toString().equals(""))
					ExceptionHandler.throwCSException("İşlem Türü Bilgisi Dolu Olmalıdır.");
				if (inBag.get("ISIN").toString().equals(""))
					ExceptionHandler.throwCSException("ISIN Bilgisi Dolu Olmalıdır.");
				if (inBag.get("NOMINAL").toString().equals(""))
					ExceptionHandler.throwCSException("Nominal Bilgisi Dolu Olmalıdır.");
				if (inBag.get("MIC").toString().equals(""))
					ExceptionHandler.throwCSException("MIC Bilgisi Dolu Olmalıdır.");
				if (inBag.get("ADDITIONAL_DEF_CODE").toString().equals(""))
					ExceptionHandler.throwCSException("Ek Tanım Bilgisi Dolu Olmalıdır.");
				if (inBag.get("LIMIT").toString().equals(""))
					ExceptionHandler.throwCSException("Limit No Bilgisi Dolu Olmalıdır.");
				if (inBag.get("PROCESS_DATE").toString().equals(""))
					ExceptionHandler.throwCSException("İşlem Tarihi Bilgisi Dolu Olmalıdır.");
				if (inBag.get("IHRAC_TARIH").toString().equals(""))
					ExceptionHandler.throwCSException("İhraç Tarihi Bilgisi Dolu Olmalıdır.");
				if (inBag.get("PARAMETRE").toString().equals("1")) {
					if (inBag.get("KUR_TARIH").toString().equals(""))
						ExceptionHandler.throwCSException("Kur Tarihi Bilgisi Dolu Olmalıdır.");
				}
			}
			else if (inBag.get("OP_TYPE").toString().equals("KI")) {
				if (inBag.get("ISSUER_MEMBER_CODE").toString().equals(""))
					ExceptionHandler.throwCSException("Üye Kodu Bilgisi Dolu Olmalıdır.");
				if (inBag.get("OP_TYPE").toString().equals(""))
					ExceptionHandler.throwCSException("İşlem Türü Bilgisi Dolu Olmalıdır.");
				if (inBag.get("ISIN").toString().equals(""))
					ExceptionHandler.throwCSException("ISIN Bilgisi Dolu Olmalıdır.");
				if (inBag.get("NOMINAL").toString().equals(""))
					ExceptionHandler.throwCSException("Nominal Bilgisi Dolu Olmalıdır.");
				if (inBag.get("MIC").toString().equals(""))
					ExceptionHandler.throwCSException("MIC Bilgisi Dolu Olmalıdır.");
				if (inBag.get("ADDITIONAL_DEF_CODE").toString().equals(""))
					ExceptionHandler.throwCSException("Ek Tanım Bilgisi Dolu Olmalıdır.");
				if (inBag.get("ITFA_DATE").toString().equals(""))
					ExceptionHandler.throwCSException("İtfa Tarihi Bilgisi Dolu Olmalıdır.");
				if (inBag.get("ITFA_NOMINAL").toString().equals(""))
					ExceptionHandler.throwCSException("İtfa Nominal Bilgisi Dolu Olmalıdır.");

			}

			String islemTipi = inBag.get("OP_TYPE").toString();
			SP temp = new SP();
			SP spMessage;
			spMessage = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, PonConstants.PURPOSE_HA40_OVERSEAS_EXP_LIMITS_IHR_GR);
			temp.putAll(spMessage);
			temp.setServiceName(MksServiceEnum.SERVICE_HA40_NEW);
			if (islemTipi.equals("I")) {
				temp.put("MEMBER_CODE", inBag.get("ISSUER_MEMBER_CODE").toString());
				temp.put("OP_TYPE", inBag.get("OP_TYPE").toString());
				temp.put("ISIN", inBag.get("ISIN").toString());
				temp.put("MIC", inBag.get("MIC").toString());
				temp.put("ADDITIONAL_DEF_CODE", inBag.get("ADDITIONAL_DEF_CODE").toString());
				temp.put("LIMIT_NO", inBag.get("LIMIT").toString());
				temp.put("NOMINAL", inBag.get("NOMINAL").toString());
				temp.put("USED_LIMIT", inBag.get("USED_LIMIT").toString());
				temp.put("PROCESS_DATE", inBag.get("PROCESS_DATE").toString());
				temp.put("IHRAC_TARIH", inBag.get("IHRAC_TARIH").toString());
				temp.put("KUR_TARIH", inBag.get("KUR_TARIH").toString());
			}

			else if (islemTipi.equals("KI")) {
				temp.put("MEMBER_CODE", inBag.get("ISSUER_MEMBER_CODE").toString());
				temp.put("OP_TYPE", inBag.get("OP_TYPE").toString());
				temp.put("ISIN", inBag.get("ISIN").toString());
				temp.put("MIC", inBag.get("MIC").toString());
				temp.put("ADDITIONAL_DEF_CODE", inBag.get("ADDITIONAL_DEF_CODE").toString());
				temp.put("NOMINAL", inBag.get("NOMINAL").toString());
				temp.put("ITFA_DATE", inBag.get("ITFA_DATE").toString());
				temp.put("ITFA_NOMINAL", inBag.get("ITFA_NOMINAL").toString());
			}

			temp = ServiceExecuter.execute(temp);
			createScreenMessage(spout, "Mesajınız başarılı olarak işlenmiştir." +
					temp.getAsString("TALEP_ID") + "numaralı talebiniz HA40 giriş listesinde onay işlemini beklemektedir." +
					"Mesaj No: " + spMessage.get("MESSAGE_ID").toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * Service:MKK_HA40AU_GET_VALUES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws DaoException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA40AU_GET_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA40AU_GET_VALUES)
 public static CSBag getValues(CSBag inBag) throws KSPException, CSException, DaoException {
		CSBag spout = new CSBag();
		Session session = HibernateUtil.getSession();
		boolean currDate = false;
		BigDecimal cikarilmisPay;
		if (inBag.get("PARAM_VALUE").toString().equals("ISIN")) {
			String isin = inBag.get("ISIN").toString();
			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN", isin);
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}

			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN", isin);
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);
			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));

			if (isinMic.getIsin().getCapital() != null) {
				cikarilmisPay = new BigDecimal(isinMic.getIsin().getCapital().toString()).divide(new BigDecimal(isinMic.getIsin().getRegValue().toString()),
						BigDecimal.ROUND_UP);
				if (isinMic.getIsin().getDetClassCode().charAt(0) == 'F')
					spout.put("NOMINAL", cikarilmisPay.toString());
				else
					spout.put("NOMINAL", isinMic.getIsin().getCapital().toString());
			}
		}
		else if (inBag.get("PARAM_VALUE").toString().equals("LIMIT")) {
			String isin = inBag.get("ISIN").toString();
			String limitNo = inBag.get("LIMIT").toString();
			SP spIsin = new SP();
			spIsin.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			spIsin.put("ISIN", isin);
			spIsin = ServiceExecuter.execute(spIsin);
			if (!spIsin.existsKey("ISIN_OID")) {
				throw new KSPException(ErrorConstants.H099_errorCode, "");
			}
			SP spIsinMic = new SP();
			spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIsinMic.put("ISIN", isin);
			spIsinMic.put("MIC", KSPConstants.MICS_XIST);
			spIsinMic = ServiceExecuter.execute(spIsinMic);
			IsinsMic isinMic = session.get(IsinsMic.class, spIsinMic.getAsString("ISIN_MIC_OID"));

			LmtIssueLimit lmtIssueLmt = PonUtil.getDefinedLimit(limitNo, spIsin.getAsString("MBR_ID_OID"), KSPConstants.ONAY);
			if (!StringUtils.equals(lmtIssueLmt.getCurrCodeOid(), isinMic.getCurrCode())) {
				currDate = true;
				spout.put("ISSUE_DATE", currDate);
			}
		}
		return spout;
	}
}
