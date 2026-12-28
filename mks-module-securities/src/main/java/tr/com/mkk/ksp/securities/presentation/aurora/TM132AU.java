package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

public class TM132AU extends AuroraScreenUI {

	/**
	 * @servicename MKK_SECURITIES_TM132AU_GET_ISIN_ENTRY_LIST
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM132AU_GET_ISIN_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM132AU_GET_ISIN_ENTRY_LIST)
 public static CSBag getIsinEntryList(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder query1 = new StringBuilder();
			query1.append(" SELECT I.ISIN, EIM.PACKAGE_SIZE, EIM.SEC_STAT, EIM.PRIORITY, EIM.OBJID ");
			query1.append(" FROM ENGINE_ISINS_MICS EIM, ISINS_MICS IM, ISINS I ");
			query1.append(" WHERE     (EIM.RECORD_STATUS = 'A') ");
			query1.append("AND IM.ISIN_OID = I.OBJID ");
			query1.append(" AND EIM.ISIN_MIC_OID = IM.OBJID ");
			if (!("".equals(inBag.get("ISIN").toString()))) {
				query1.append("  AND I.ISIN = :isin");
			}
			Query<?> querylist = session.createSQLQuery(query1.toString());

			if (!("".equals(inBag.get("ISIN").toString()))) {
				querylist.setParameter("isin", inBag.get("ISIN").toString());
			}

			List list = querylist.list();
			Object[] rows = null;
			for (int i = 0; i < list.size(); i++) {
				rows = (Object[]) list.get(i);
				outBag.put("LIST", i, "ISIN", null != (String) rows[0] ? (String) rows[0] : "");
				outBag.put("LIST", i, "PACKAGE_SIZE", null != String.valueOf(rows[1]) ? String.valueOf(rows[1]) : "");
				outBag.put("LIST", i, "SEC_STAT", null != (String) rows[2] ? (String) rows[2] : "");
				outBag.put("LIST", i, "PRIORITY", null != String.valueOf(rows[3]) ? String.valueOf(rows[3]) : "");
				outBag.put("LIST", i, "OBJID", null != (String) rows[4] ? (String) rows[4] : "");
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
	 * @servicename MKK_SECURITIES_TM132AU_PROCESS
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM132AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {

			String purpose = "", messageText = "";
			String islem = inBag.get("ISLEM").toString();

			if (StringUtils.equals(islem, SecuritiesConstants.PROCESS_EIM_DELETE)) {
				purpose = SecuritiesConstants.PURPOSE_DELETE_TM132;
			}
			else if (StringUtils.equals(islem, SecuritiesConstants.PROCESS_EIM_UPDATE))
				purpose = SecuritiesConstants.PURPOSE_UPDATE_TM132;

			SP message = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);


			boolean check = false;
			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {
					check = true;
					break;
				}
			}
			if (!check) {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
				return outBag;
			}

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toBoolean()) {
					try {

						SP temp = new SP();
						temp.putAll(message);
						temp.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
						temp.put("ISLEM", islem);
						temp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						if (StringUtils.equals(islem, SecuritiesConstants.PROCESS_EIM_UPDATE)) {
							if (StringUtils.isBlank(inBag.get("TABLE", i, "PACKAGE_SIZE").toString()))
								ExceptionHandler.throwCSException("Paket size alanı boş olamaz");
							temp.put("PACKAGE_SIZE", inBag.get("TABLE", i, "PACKAGE_SIZE").toString());
							temp.put("SEC_STAT", inBag.get("TABLE", i, "SEC_STAT").toString());
							if (StringUtils.isBlank(inBag.get("TABLE", i, "PRIORITY").toString()))
								ExceptionHandler.throwCSException("Öncelik alanı boş olamaz");
							temp.put("PRIORITY", inBag.get("TABLE", i, "PRIORITY").toString());
						}

						if (inBag.get("TABLE", i, "OBJID").toString().equals("")) {
							ExceptionHandler.throwCSException("Seçmiş olduğunuz kaydın objid bilgisi yoktur.");
						}

							temp.setServiceName(MksServiceEnum.SERVICE_SECURITIES_ENGINE_ISIN_MIC);

						ServiceExecuter.execute(temp);
						if (StringUtils.equals(islem, SecuritiesConstants.PROCESS_EIM_UPDATE))
							messageText = "kayıt başarılı bir şekilde güncellenmiştir.\n";
						else
							messageText = "kayıt başarılı bir şekilde silinmiştir.\n";
					}
					catch (KSPException e) {

						handleException(e);
					}
				}
			}
			createScreenMessage(outBag, "Mesajınız " + messageText + message.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

}
