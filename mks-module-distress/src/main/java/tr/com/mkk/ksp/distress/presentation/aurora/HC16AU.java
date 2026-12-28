
package tr.com.mkk.ksp.distress.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.orm.EndeksPriorityParams;
import tr.com.mkk.ksp.distress.orm.SecurityPriorityParams;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
/**
 * Haciz genel parametreleri için yazılmış bir sınıftır
 * 
 * @author gerdogdu
 */
public class HC16AU extends AuroraScreenUI {

	/**
	 * Genel Parametrelerin Güncellenmesi İçin Yazılmış Bir Servistir.
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC16_UPDATE_PARAMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC16_UPDATE_PARAMS)
 public static CSBag updateDistressParams(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		String error = "";

		try {
			String distressEvalMarj = inBag.get("MKK_HC_MARJ").toString();
			String distressEvalDay = inBag.get("MKK_HC_GUN_SAYISI").toString();
			String distressEvalSecPriceType = inBag.get("MKK_HC_KIYMET_FIYAT_TIPI").toString();
			String distressDropDay = inBag.get("MKK_HC_DUSME_GUN_SAYISI").toString();
			SP spOut = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC16_PURPOSE_UPDATE_PARAMS);
			orderRelParam.setServiceName(MksServiceEnum.MKK_HC16_UPDATE_DISTRESS_PARAMS);
			orderRelParam.putAll(spOut);
			orderRelParam.put("ORDER_INDEX", 1);
			orderRelParam.put("MKK_HC_MARJ", distressEvalMarj);
			orderRelParam.put("MKK_HC_GUN_SAYISI", distressEvalDay);
			orderRelParam.put("MKK_HC_KIYMET_FIYAT_TIPI", distressEvalSecPriceType);
			orderRelParam.put("MKK_HC_DUSME_GUN_SAYISI", distressDropDay);
			orderRelParam.put("SENDER", spOut.getAsString("SENDER"));
			orderRelParam.put("SENDER_MEMBER", spOut.getAsString("SENDER_MEMBER"));
			orderRelParam.put("MSG_ID", spOut.getAsString("MESSAGE_ID"));
			orderRelParam.put("MESSAGE_OID", spOut.getAsString("MESSAGE_OID"));
			ServiceExecuter.execute(orderRelParam);
			createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"), "Mesajınız " + orderRelParam.getAsString("MSG_ID") + " Referans Numarası ile Kaydedilmiştir.Alınan Hatalar: " + error);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of method

	/**
	 * Endeks Önceliklerini Ekrana Döner
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC16_FIND_ENDEKS_PRIORITY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC16_FIND_ENDEKS_PRIORITY)
 public static CSBag findEndeksPriority(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mic = inBag.get("MKK_HC_MIC_KODU").toString();
			if (mic.equals(""))
				ExceptionHandler.throwCSException("Lütfen Mic Kodunu Giriniz");

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
			tempSp.put("MIC", mic);
			tempSp = ServiceExecuter.execute(tempSp);
			String micOid = null;
			if (!tempSp.isEmpty())
				micOid = tempSp.getAsString("MIC_OID");
			else
				ExceptionHandler.throwCSException("Mic Kodu Sistemde Tanımlı Değildir");

			Query<?> query = session.createQuery("select endPar.endeksCode," +
					"endPar.endeksName," +
					"endPar.distressPriority," +
					"endPar.objid " +
					"from EndeksPriorityParams as endPar " +
					"where " +
					"endPar.micOid=:micOid");

			query.setParameter("micOid", micOid);
			List list = query.list();
			Object[] obj = null;
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					obj = (Object[]) list.get(i);

					outBag.put("TABLO", i, "MKK_HC_ENDEKS_KODU", obj[0].toString());
					outBag.put("TABLO", i, "MKK_HC_ENDEKS_ADI", obj[1].toString());
					outBag.put("TABLO", i, "MKK_HC_ENDEKS_ONCELIK", obj[2].toString());
					outBag.put("TABLO", i, "MKK_HC_ENDEKS_OID", obj[3].toString());
				}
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
	 * Endeks Önceliklerini Günceller
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC16_UPDATE_ENDEKS_PRIORITY)
 public static CSBag updateEndeksPriority(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			SP message = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC16_PURPOSE_UPDATE_PARAMS);
			session = HibernateUtil.getSession();

			int size = inBag.getSize("MKK_HC_TABLO");

			String mic = inBag.get("MKK_HC_MIC_KODU").toString();
			if (mic.equals(""))
				ExceptionHandler.throwCSException("Lütfen Mic Kodunu Giriniz");
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
			tempSp.put("MIC", mic);
			tempSp = ServiceExecuter.execute(tempSp);
			String micOid = null;
			if (!tempSp.isEmpty())
				micOid = tempSp.getAsString("MIC_OID");
			else
				ExceptionHandler.throwCSException("Mic Kodu Sistemde Tanımlı Değildir");

			EndeksPriorityParams endPar = null;
			for (int i = 0; i < size; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_ENDEKS_OID").toString().equals("")) {
					endPar = new EndeksPriorityParams();
					endPar.setDistressPriority(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ENDEKS_ONCELIK").toInteger());
					endPar.setEndeksCode(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ENDEKS_KODU").toString());
					endPar.setEndeksName(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ENDEKS_ADI").toString());
					endPar.setMicOid(micOid);
					session.save(endPar);
					session.flush();
				}
				else {
					endPar = session.get(EndeksPriorityParams.class,
							inBag.get("MKK_HC_TABLO", i, "MKK_HC_ENDEKS_OID").toString());
					endPar.setDistressPriority(inBag.get("MKK_HC_TABLO", i, "MKK_HC_ENDEKS_ONCELIK").toInteger());
					session.update(endPar);
					session.flush();
				}
			}
			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), "Endeks Öncelikleri Başarı ile Güncellendi");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Alt Hesap Önceliklerini Ekrana Döner
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC16_FIND_SUB_ACC_PRIORITY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC16_FIND_SUB_ACC_PRIORITY)
 public static CSBag findSubAccPriority(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.MKK_HC16_FIND_SUB_ACC_PRIORITY);
			sp = ServiceExecuter.execute(sp);
			if (!sp.isEmpty()) {
				for (int i = 0; i < sp.getSize("TABLO"); i++) {
					outBag.put("TABLO", i, "MKK_HC_ALT_HESAP_KODU", sp.getAsString("TABLO", i, "MKK_HC_ALT_HESAP_KODU"));
					outBag.put("TABLO", i, "MKK_HC_ALT_HESAP_ACIKLAMA", sp.getAsString("TABLO", i, "MKK_HC_ALT_HESAP_ACIKLAMA"));
					outBag.put("TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK", sp.getAsString("TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK"));
					outBag.put("TABLO", i, "MKK_HC_ALT_HESAP_OID", sp.getAsString("TABLO", i, "MKK_HC_ALT_HESAP_OID"));
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Endeks Önceliklerini Günceller
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC16_UPDATE_SUB_ACC_PRIORITY)
 public static CSBag updateSubAccPriority(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP message = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC16_PURPOSE_UPDATE_PARAMS);
			SP sp = new SP();
			for (int i = 0; i < inBag.getSize("MKK_HC_TABLO"); i++) {
				sp.put("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_OID", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_OID").toString());
				sp.put("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK", inBag.get("MKK_HC_TABLO", i, "MKK_HC_ALT_HESAP_ONCELIK").toString());
			}

			sp.setServiceName(MksServiceEnum.MKK_HC16_UPDATE_DISTRESS_PRIORITY);
			ServiceExecuter.execute(sp);

			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), "Alt Hesap Öncelikleri Başarı ile Güncellendi");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Kıymet tipi Önceliklerini Ekrana Döner
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC16_FIND_SEC_TYPE_PRIORITY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC16_FIND_SEC_TYPE_PRIORITY)
 public static CSBag findSecTypePriority(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			SP tempSp = new SP();
			session = HibernateUtil.getSession();

			String mic = inBag.get("MKK_HC_MIC").toString();
			if (mic.equals(""))
				ExceptionHandler.throwCSException("Lütfen Mic Kodunu Giriniz");

			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
			tempSp.put("MIC", mic);
			tempSp = ServiceExecuter.execute(tempSp);
			String micOid = null;
			if (!tempSp.isEmpty())
				micOid = tempSp.getAsString("MIC_OID");

			Query<?> query = session.createQuery("select secPar.securityTypeOid," +
					"secPar.distressPriority," +
					"secPar.objid " +
					"from SecurityPriorityParams as secPar " +
					"where " +
					"secPar.micOid=:micOid order by secPar.distressPriority asc");

			query.setParameter("micOid", micOid);
			List list = query.list();
			Object[] obj = null;
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					obj = (Object[]) list.get(i);
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
					tempSp.put("SEC_OID", obj[0].toString());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty())
						outBag.put("TABLO", i, "MKK_HC_SEC_TIPI", tempSp.getAsString("SEC_TYPE_CODE"));
					outBag.put("TABLO", i, "MKK_HC_SEC_TIP_ONCELIK", obj[1].toString());
					outBag.put("TABLO", i, "MKK_HC_SEC_TIP_OID", obj[2].toString());
				}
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
	 * Kıymet Tipi Önceliklerini Günceller
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC16_UPDATE_SEC_TYPE_PRIORITY)
 public static CSBag updateSecTypePriority(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			SP message = createMessage(inBag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC16_PURPOSE_UPDATE_PARAMS);
			session = HibernateUtil.getSession();

			int size = inBag.getSize("MKK_HC_TABLO");
			
			boolean isDelete = inBag.existsBagKey("MKK_HC_SEC_TYPE_DELETE") && inBag.get("MKK_HC_SEC_TYPE_DELETE").toBoolean();

			SP tempSp = new SP();
			String mic = inBag.get("MKK_HC_MIC").toString();
			if (mic.equals(""))
				ExceptionHandler.throwCSException("Lütfen Mic Kodunu Giriniz");

			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
			tempSp.put("MIC", mic);
			tempSp = ServiceExecuter.execute(tempSp);
			String micOid = null;
			if (!tempSp.isEmpty())
				micOid = tempSp.getAsString("MIC_OID");
			else
				ExceptionHandler.throwCSException("Sistemde Mic Kodu Tanımlı Değil");
			
			boolean isSelectedRecord = false;

			for (int i = 0; i < size; i++) {
				if (inBag.get("MKK_HC_TABLO", i, "SELECTED").toBoolean())
					isSelectedRecord = true;
			}

			if (!isSelectedRecord)
				ExceptionHandler.throwCSException("Güncelleme veya Silme işlemi için kayıt seçiniz.");
			
			SecurityPriorityParams secPar = null;
			for (int i = 0; i < size; i++) {
				
				if (!inBag.get("MKK_HC_TABLO", i, "SELECTED").toBoolean())
					continue;
				
				if (inBag.get("MKK_HC_TABLO", i, "MKK_HC_SEC_TIP_OID").toString().equals("")) {
					secPar = new SecurityPriorityParams();

					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
					tempSp.put("SEC_CODE", inBag.get("MKK_HC_TABLO", i, "MKK_HC_SEC_TIPI").toString());
					tempSp = ServiceExecuter.execute(tempSp);
					String secTypeOid = null;
					if (!tempSp.isEmpty())
						secTypeOid = tempSp.getAsString("SEC_TYPE_OID");

					Query q = session.createQuery("select spp from SecurityPriorityParams spp where spp.securityTypeOid =:securityTypeOid and spp.micOid =:micOid ");
					q.setParameter("securityTypeOid", secTypeOid);
					q.setParameter("micOid", micOid);
					
					if (!q.list().isEmpty())
						ExceptionHandler.throwCSException(inBag.get("MKK_HC_TABLO", i, "MKK_HC_SEC_TIPI").toString() + " Tipine Ait Öncelik Sistemde Vardır");

					if (isDelete)
						secPar.setRecordStatus(KSPConstants.STATUS_DELETED);
					else {
						secPar.setSecurityTypeOid(secTypeOid);
						secPar.setDistressPriority(inBag.get("MKK_HC_TABLO", i, "MKK_HC_SEC_TIP_ONCELIK").toInteger());
						secPar.setMicOid(micOid);
					}
					
					session.save(secPar);
					session.flush();
				}
				else {
					secPar = session.get(SecurityPriorityParams.class, inBag.get("MKK_HC_TABLO", i, "MKK_HC_SEC_TIP_OID").toString());
					
					if (isDelete)
						secPar.setRecordStatus(KSPConstants.STATUS_DELETED);
					else 
					{
						String secType = inBag.get("MKK_HC_TABLO", i, "MKK_HC_SEC_TIPI").toString();
						
						if(!secType.isEmpty())
							secPar.setSecurityTypeOid(getSecTypeOid(secType));
						
						secPar.setDistressPriority(inBag.get("MKK_HC_TABLO", i, "MKK_HC_SEC_TIP_ONCELIK").toInteger());
					}
					session.update(secPar);
					session.flush();
				}
			}
			createSuccessScreenMessage(outBag, message.getAsString("MESSAGE_ID"), "Alt Hesap Öncelikleri Başarı ile " + (isDelete ? "Silindi" : "Güncellendi"));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Sayfa Açılırken Haciz Parametrelerini Ekrana Döner.
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC_FIND_RELATED_DIST_PARAMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC_FIND_RELATED_DIST_PARAMS)
 public static CSBag findRelatedDistressParams(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select " +
					"disParam.distressEvaulationMarj," +
					"disParam.distressEvaulationDay," +
					"disParam.secPriceType," +
					"disParam.distressDropDay " +
					"from DistressParams disParam");

			List list = query.list();
			if (!list.isEmpty()) {
				Object[] obj = (Object[]) list.get(0);
				outBag.put("MKK_HC_EVAL_MARJ", obj[0].toString());
				outBag.put("MKK_HC_EVAL_DAY", obj[1].toString());
				outBag.put("MKK_HC_SEC_PRICE_TYPE", obj[2].toString());
				outBag.put("MKK_HC_DROP_DAY", obj[3].toString());
			}
			else
				outBag.put("MKK_HC_SEC_PRICE_TYPE", "SK");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
	
	public static String getSecTypeOid(String secTypeCode) throws KSPException {
		SP secTypeSP = new SP();
		secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
		secTypeSP.put(PARAM_KEY_SEC_CODE, secTypeCode);
		secTypeSP = ServiceExecuter.execute(secTypeSP);
		
		return secTypeSP.getAsString(PARAM_KEY_SEC_TYPE_OID);
	}
}// end of class