/*
 * Created on 09.Tem.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Kıymet tanımlamaları ile ilgili erişim yetki kontrolleri yapılır
 *
 */
public class TMAU extends AuroraScreenUI {

	/**
	 * KUPUR_EK_TANIM referans datası yerine combo dolduran servis. MKK_SECURITIES_FILL_KUPUR_EKTANIM_COMBO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_FILL_KUPUR_EKTANIM_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_FILL_KUPUR_EKTANIM_COMBO)
 public static CSBag fillKupurEkTanimCombo(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sad.addDefCode from SecAdditionalDef sad " +
					"where length(sad.addDefCode) <= 2 " +
					"order by sad.addDefCode ");
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				outBag.put("LIST", i, 0, list.get(i).toString());
				outBag.put("LIST", i, 1, list.get(i).toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("KupurEkTanım combo doldurmada hata alındı.");
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Kıymet Türü combosunu dolduran servis. MKK_SECURITIES_FILL_SEC_CLASSES_COMBO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_FILL_SEC_CLASSES_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_FILL_SEC_CLASSES_COMBO)
 public static CSBag fillSecClassesCombo(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sc.secClassCode, sc.secClassDesc from SecClasses sc " +
					"order by sc.secClassCode ");
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Kıymet Sınıfı combo doldurmada hata alındı.");
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Kıymet Türü combosunu dolduran servis. MKK_SECURITIES_FILL_SEC_TYPES_COMBO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_FILL_SEC_TYPES_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_FILL_SEC_TYPES_COMBO)
 public static CSBag fillSecTypesCombo(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			String secClassCode = "";
			if (inBag.existsBagKey("SEC_CLASS_CODE") && !inBag.get("SEC_CLASS_CODE").toString().equals(""))
				secClassCode = inBag.get("SEC_CLASS_CODE").toString();
			String sqlStr = "";
			if (secClassCode.equals(""))
				sqlStr = "select st.secTypeCode, st.secTypeDesc from SecType st " +
						"order by st.secTypeCode ";
			else
				sqlStr = "select st.secTypeCode, st.secTypeDesc from SecType st, SecClasses sc " +
						"where sc.objid = st.secClassCodeOid " +
						"and sc.secClassCode = :secClassCode " +
						"order by st.secTypeCode ";
			Query<?> query = session.createQuery(sqlStr);
			if (!secClassCode.equals(""))
				query.setParameter("secClassCode", secClassCode);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Kıymet Türü combo doldurmada hata alındı.");
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Takas Grup Kodu combosunu dolduran servis. MKK_SECURITIES_FILL_ISINMIC_GROUP_CODE_COMBO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_FILL_ISINMIC_GROUP_CODE_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_FILL_ISINMIC_GROUP_CODE_COMBO)
 public static CSBag fillIsinMicGroupCodeCombo(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select imgc.isinMicGroupCode, imgc.isinMicGroupDesc " +
					"from IsinMicGroupCode imgc " +
					"order by imgc.isinMicGroupCode ");
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Takas Grup Kodu combo doldurmada hata alındı.");
		}
		finally {

		}
		return outBag;
	}

}
