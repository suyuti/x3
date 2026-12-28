/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.TM24;
import tr.com.mkk.ksp.securities.orm.SecClasses;

public class TM24AU extends AuroraScreenUI {

	private static final String TM24_PURPOSE = "TM24_KIYMET_SINIFI_TIPI_TANIMLAMA";

	/**
	 * MKK_LOAD_SEC_CLASSES MKK_PROCESS_SEC_CLASSES processSecClasses
	 * 
	 * @param inBag input: - serviceName: MKK_INCOME_PROCESS_MBR_RELATION
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PROCESS_SEC_CLASSES)
 public static CSBag processSecClasses(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		String type = inBag.get("PROCESS_TYPE").toString();
		try {
			if (type.equals("LOAD")) {
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select sc from SecClasses sc ");
				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					SecClasses sc = (SecClasses) list.get(i);
					outBag.put("INPUT_TABLE", i, "OBJID", sc.getObjid());
					outBag.put("INPUT_TABLE", i, "SEC_CLASS_CODE", sc.getSecClassCode());
					outBag.put("INPUT_TABLE", i, "SEC_CLASS_DESC", sc.getSecClassDesc());
				}
			}
			else {
				SP spIn = new SP();
				spIn.impose(inBag.expose());

				spIn.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, TM24_PURPOSE));

				if (type.equals("SAVE")) {
					if (inBag.get("SEC_CLASS_CODE") == null || inBag.get("SEC_CLASS_CODE").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Sınıf Kodu boş bırakılamaz");
					if (inBag.get("SEC_CLASS_DESC") == null || inBag.get("SEC_CLASS_DESC").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Sınıf Açıklaması boş bırakılamaz");

					TM24.process_ADD_SEC_CLASS(spIn);
				}
				else if (type.equals("DELETE")) {
					TM24.process_CANCEL_SEC_CLASS(spIn);
				}
				else if (type.equals("UPDATE")) {
					if (inBag.get("SEC_CLASS_CODE") == null || inBag.get("SEC_CLASS_CODE").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Sınıf Kodu boş bırakılamaz");
					if (inBag.get("SEC_CLASS_DESC") == null || inBag.get("SEC_CLASS_DESC").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Sınıf Açıklaması boş bırakılamaz");

					TM24.process_UPDATE_SEC_CLASS(spIn);
				}

				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PROCESS_SEC_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PROCESS_SEC_TYPES)
 public static CSBag processSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		String type = inBag.get("PROCESS_TYPE").toString();
		try {
			if (type.equals("LOAD")) {
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery(
						"select st.secTypeCode,st.secTypeDesc,sc.secClassCode,st.objid,st.commSecTypeDesc, st.mfundType, st.priceFactor " +
								"from SecClasses sc,SecType st " +
								"where st.secClassCodeOid = sc.objid  " +
								"order by st.secTypeCode");
				List list = query.list();
				int index = 0;
				for (int i = 0; i < list.size(); i++) {
					Object[] stc = (Object[]) list.get(i);
					outBag.put("INPUT_TABLE", index, "SEC_TYPE_CODE", stc[0].toString());
					outBag.put("INPUT_TABLE", index, "SEC_TYPE_DESC", stc[1].toString());
					outBag.put("INPUT_TABLE", index, "SEC_CLASS_CODE", stc[2].toString());
					outBag.put("INPUT_TABLE", index, "OBJID", stc[3].toString());
					outBag.put("INPUT_TABLE", index, "COMM_SEC_TYPE_DESC", StringUtils.defaultString((String) stc[4]));
					if (stc[5] != null) {
						if (stc[5].toString().equals("B")) {
							outBag.put("INPUT_TABLE", index, "MFUND_TYPE", "Diğer");
						}
						else {
							outBag.put("INPUT_TABLE", index, "MFUND_TYPE", StringUtils.defaultString((String) stc[5]));
						}
					}
					if (stc[6] != null)
						outBag.put("INPUT_TABLE", index, "PRICE_FACTOR", stc[6].toString());
					index++;
				}
				query = session.createQuery("select st.secTypeCode,st.secTypeDesc,st.objid,st.commSecTypeDesc, st.mfundType, st.priceFactor " +
						"from SecType st " +
						"where st.secClassCodeOid is null  " +
						"order by st.secTypeCode");
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					Object[] stc = (Object[]) list.get(i);
					outBag.put("INPUT_TABLE", index, "SEC_TYPE_CODE", stc[0].toString());
					outBag.put("INPUT_TABLE", index, "SEC_TYPE_DESC", stc[1].toString());
					outBag.put("INPUT_TABLE", index, "SEC_CLASS_CODE", "");
					outBag.put("INPUT_TABLE", index, "OBJID", stc[2].toString());
					outBag.put("INPUT_TABLE", index, "COMM_SEC_TYPE_DESC", StringUtils.defaultString((String) stc[3]));
					if (stc[4] != null) {
						if (stc[4].toString().equals("B")) {
							outBag.put("INPUT_TABLE", index, "MFUND_TYPE", "Diğer");
						}
						else {
							outBag.put("INPUT_TABLE", index, "MFUND_TYPE", stc[4].toString());
						}
					}
					if (stc[5] != null)
						outBag.put("INPUT_TABLE", index, "PRICE_FACTOR", stc[5].toString());
					index++;
				}
			}
			else {
				SP spIn = new SP();
				spIn.impose(inBag.expose());

				spIn.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, TM24_PURPOSE));

				if (type.equals("SAVE")) {
					if (inBag.get("SEC_TYPE_CODE") == null || inBag.get("SEC_TYPE_CODE").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Tipi boş bırakılamaz");
					if (inBag.get("SEC_TYPE_DESC") == null || inBag.get("SEC_TYPE_DESC").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Tipi Açıklaması boş bırakılamaz");
					if (inBag.get("SEC_CLASS_CODE") == null || inBag.get("SEC_CLASS_CODE").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Sınıf Kodu boş bırakılamaz");
					TM24.process_ADD_SEC_TYPE(spIn);
				}
				else if (type.equals("DELETE")) {
					TM24.process_CANCEL_SEC_TYPE(spIn);
				}
				else if (type.equals("UPDATE")) {
					if (inBag.get("SEC_TYPE_CODE") == null || inBag.get("SEC_TYPE_CODE").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Tipi boş bırakılamaz");
					if (inBag.get("SEC_TYPE_DESC") == null || inBag.get("SEC_TYPE_DESC").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Tipi Açıklaması boş bırakılamaz");
					if (inBag.get("SEC_CLASS_CODE") == null || inBag.get("SEC_CLASS_CODE").toString().trim().equals(""))
						ExceptionHandler.throwCSException("Kıymet Sınıf Kodu boş bırakılamaz");
					TM24.process_UPDATE_SEC_TYPE(spIn);
				}

				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ALL_SEC_CLASSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_ALL_SEC_CLASSES)
 public static CSBag getAllSecClasses(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sc.secClassCode,sc.secClassDesc from SecClasses as sc");

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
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
