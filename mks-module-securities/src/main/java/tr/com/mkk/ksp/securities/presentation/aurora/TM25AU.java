/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.SecClassEntries;

public class TM25AU extends AuroraScreenUI {

	private static final String TM25_PURPOSE = "TM25_KIYMET_SINIFI_TIPI_TANIMLAMA_ONAY_IPTAL";

	/**
	 * MKK_LOAD_SEC_CLASSES MKK_PROCESS_SEC_CLASSES processSecClasses
	 * 
	 * @param inBag input: - serviceName: MKK_INCOME_PROCESS_MBR_RELATION
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM25_PROCESS_SEC_CLASSES)
 public static CSBag processSecClasses(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String type = inBag.get("PURPOSE").toString();
		try {
			SP spIn = new SP();
			spIn.impose(inBag.expose());
			spIn.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, TM25_PURPOSE));

			boolean select = false;
			for (int i = 0; i < inBag.getSize("LIST_TYPE"); i++) {
				if (inBag.get("LIST_TYPE", i, "SELECT").toString().equals("1")) {
					select = true;
					if ("".equals(inBag.get("LIST_TYPE", i, "SEC_TYPE_CODE").toString())) {
						ExceptionHandler.throwCSException("Boş kayıt seçtiniz.");
					}
				}
			}

			boolean selection = false;
			for (int i = 0; i < inBag.getSize("LIST_CLASS"); i++) {
				if (inBag.get("LIST_CLASS", i, "SELECT").toString().equals("1")) {
					selection = true;
					if ("".equals(inBag.get("LIST_CLASS", i, "SEC_CLASS_CODE").toString())) {
						ExceptionHandler.throwCSException("Boş kayıt seçtiniz.");
					}

				}
			}

			if ((!(select)) & (!(selection))) {
				ExceptionHandler.throwCSException("Bir kayıt seçiniz.");
			}

			if (selection) {
				for (int i = 0; i < inBag.getSize("LIST_CLASS"); i++) {
					if (inBag.get("LIST_CLASS", i, "SELECT").toString().equals("1")) {
						spIn.put("OBJID", inBag.get("LIST_CLASS", i, "OBJID_CLASS").toString());
						spIn.put("ISLEM", inBag.get("ISLEM").toString());
						if (type.equals("APPROVE")) {
							spIn.setServiceName(MksServiceEnum.SERVICE_APPROVE_SEC_CLASSES);
							ServiceExecuter.execute(spIn);
						}
						else if (type.equals("CANCEL")) {
							spIn.setServiceName(MksServiceEnum.SERVICE_CANCEL_SEC_CLASSES);
							ServiceExecuter.execute(spIn);
						}

						createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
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
	 * MKK_LOAD_SEC_CLASSES MKK_PROCESS_SEC_TYPES processSecTypes
	 * 
	 * @param inBag input: - serviceName: MKK_INCOME_PROCESS_MBR_RELATION
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM25_PROCESS_SEC_TYPES)
	public static CSBag processSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String type = inBag.get("PURPOSE").toString();
		try {
			SP spIn = new SP();
			spIn.impose(inBag.expose());
			spIn.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, TM25_PURPOSE));

			boolean selection = false;
			for (int i = 0; i < inBag.getSize("LIST_TYPE"); i++) {
				if (inBag.get("LIST_TYPE", i, "SELECT").toBoolean()) {
					selection = true;
					if ("".equals(inBag.get("LIST_TYPE", i, "SEC_TYPE_CODE").toString()))
						ExceptionHandler.throwCSException("Boş kayıt seçtiniz.");
				}
			}

			if (selection) {
				if (type.equals("APPROVE"))
					spIn.setServiceName(MksServiceEnum.SERVICE_APPROVE_SEC_TYPES);
				else if (type.equals("CANCEL"))
					spIn.setServiceName(MksServiceEnum.SERVICE_CANCEL_SEC_TYPES);
				else
					ExceptionHandler.throwCSException("Tanımsız işlem !!");

				String errorPattern = "%d. kayıtta alınan hata : %s%n%n";
				StringBuilder errorMsgBuilder = new StringBuilder();
				for (int i = 0; i < inBag.getSize("LIST_TYPE"); i++) {
					if (inBag.get("LIST_TYPE", i, "SELECT").toBoolean()) {
						try {
							spIn.put("OBJID", inBag.get("LIST_TYPE", i, "OBJID_TYPE").toString());
							spIn.put("ISLEM", inBag.get("ISLEM").toString());
							ServiceExecuter.executeInNewTx(spIn);
						}
						catch (Exception e) {
							errorMsgBuilder.append(String.format(errorPattern, (i + 1), e.getLocalizedMessage()));
						}
					}
				}

				// Reload reference data for SS screen
				CacheUtil.reLoadAuroraReferenceDataCache(new SP().put(KSPParameterConstants.PARAM_KEY_CACHE_NAME, BaseConstants.REF_DATA_KEY_EUS_SEC_TYPES_WITH_OBJID));

				if (errorMsgBuilder.length() > 0)
					ExceptionHandler.throwCSException("Hata alınan kayıtlar bulunmaktadır !\n" + errorMsgBuilder.toString());
				else
					createSuccessScreenMessage(outBag, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b> MKK_GET_ALL_SEC_CLASSES <br>
	 * <b>Amac: </b>Tanımlı olan tüm kıymet sınıflarını döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: SEC_CLASS_CODE - SEC_CLASS_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM25AU_GET_SEC_CLASSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM25AU_GET_SEC_CLASSES)
 public static CSBag getAllSecClasses(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sc from SecClassEntries as sc where sc.opStat =:GR and sc.opType =:islem ");
			query.setParameter("GR", SecuritiesConstants.STAT_GIRIS);
			query.setParameter("islem", inBag.get("ISLEM").toString());
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				SecClassEntries sce = (SecClassEntries) list.get(i);
				outBag.put("LIST", i, "SEC_CLASS_CODE", sce.getSecClassCode());
				outBag.put("LIST", i, "SEC_CLASS_DESC", sce.getSecClassDesc());
				outBag.put("LIST", i, "OBJID_CLASS", sce.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM25AU_GET_SEC_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM25AU_GET_SEC_TYPES)
 public static CSBag getAllSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select st.secTypeCode,st.secTypeDesc,sc.secClassCode,st.objid,st.commSecTypeDesc, st.mfundType, st.priceFactor " +
							"from SecClasses sc,SecTypeEntries st " +
							"where st.secClassCodeOid = sc.objid and  st.opStat =:giris and st.opType=:islem");
			query.setParameter("giris", SecuritiesConstants.STAT_GIRIS);
			query.setParameter("islem", inBag.get("ISLEM").toString());
			List list = query.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				Object[] stc = (Object[]) list.get(i);
				outBag.put("LIST", index, "SEC_TYPE_CODE", stc[0].toString());
				outBag.put("LIST", index, "SEC_TYPE_DESC", stc[1].toString());
				outBag.put("LIST", index, "SEC_CLASS_CODE", stc[2].toString());
				outBag.put("LIST", index, "OBJID_TYPE", stc[3].toString());
				outBag.put("LIST", index, "COMM_SEC_TYPE_DESC", StringUtils.defaultString((String) stc[4]));
				if (stc[5] != null) {
					if (stc[5].toString().equals("B")) {
						outBag.put("LIST", index, "MFUND_TYPE", "Diğer");
					}
					else {
						outBag.put("LIST", index, "MFUND_TYPE", stc[5].toString());
					}
				}
				if (stc[6] != null)
					outBag.put("LIST", index, "PRICE_FACTOR", stc[6].toString());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

}
