/*
 * Created on 29.July.2004
 *
 */

package tr.com.mkk.ksp.securities;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.SecClassEntries;
import tr.com.mkk.ksp.securities.orm.SecClasses;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.ksp.securities.orm.SecTypeEntries;

/**
 * Kıymet Sınıfı ve Kıymet Tipi tanımlanması
 * 
 * @author egundogan
 */

@Component(name = MksComponent.Securities)
public class TM24 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b>ADD_SEC_TYPE <br>
	 * <b>Amac: </b>Kıymet sınıfı ekleme işlemi gerçekleştirilir <br>
	 * <b>Spec: </b> TM24(http://confluence.mkk.com.tr/x/qgN0) <br>
	 * <b>Input: </b>SENDER,SENDER_MEMBER,TYPE,PURPOSE,MESSAGE_OID
	 * SEC_CLASS_CODE,SEC_CLASS_DESC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>--
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP process_ADD_SEC_CLASS(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		List lst = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			String user_code = inSP.getAsString("SENDER");
			String mbr_id = inSP.getAsString("SENDER_MEMBER");
			String msg_type = inSP.getAsString("TYPE");
			String msg_purpose = inSP.getAsString("PURPOSE");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msg_type);
			privilage.put("MSG_PURPOSE", msg_purpose);
			privilage.put("MBR_ID", mbr_id);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecClassEntries  sce " +
					"where sce.secClassCode=:secClassCode");

			q.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
			lst = q.list();
			for (int i = 0; i < lst.size(); i++) {
				SecClassEntries entry = (SecClassEntries) lst.get(i);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GIRIS)) {
					throw new KSPException(ErrorConstants.TM694_errorCode,
							"Kıymet Sınıfı koduna ait kıymet sınıfı giriş tablosunda kayıt olmamalıdır. ");
				}
			}

			// Kıymet Sınıf Kodu tanımlı olmamalıdır.
			SecClassEntries newSecClasses = new SecClassEntries();
			Query<?> query = session.createQuery("select sc " +
					"from SecClasses  sc " +
					"where sc.secClassCode =:secClassCode");

			query.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.TM516_errorCode, "Kıymet Sınıf Kodu tanımlı olmamalıdır.");
			}
			else {
				newSecClasses.setSecClassCode(inSP.getAsString("SEC_CLASS_CODE"));
				newSecClasses.setSecClassDesc(inSP.getAsString("SEC_CLASS_DESC"));
				newSecClasses.setOpStat(SecuritiesConstants.STAT_GIRIS);
				newSecClasses.setOpType(SecuritiesConstants.STAT_GIRIS);
				newSecClasses.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.save(newSecClasses);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>UPDATE_SEC_CLASS <br>
	 * <b>Amac: </b>Kıymet sınıfı güncelleme işlemi gerçekleştirilir <br>
	 * <b>Spec: </b> TM24(http://confluence.mkk.com.tr/x/qgN0) <br>
	 * <b>Input: </b>SENDER,SENDER_MEMBER,TYPE,PURPOSE,MESSAGE_OID
	 * OBJID(SecClasses), SEC_CLASS_CODE, SEC_CLASS_DESC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>--
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP process_UPDATE_SEC_CLASS(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_t = null;
		List lst = null;
		try {

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Güncelleme
			 **/

			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının güncelleme yetkisi olmalıdır.");
			}
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce from SecClassEntries sce " +
					"where sce.secClassCode =:secClassCode ");

			q.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
			lst = q.list();
			for (int i = 0; i < lst.size(); i++) {
				SecClassEntries entry = (SecClassEntries) lst.get(i);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GIRIS)) {
					throw new KSPException(ErrorConstants.TM694_errorCode,
							"Kıymet Sınıfı koduna ait kıymet sınıfı giriş tablosunda kayıt olmamalıdır. ");
				}
			}
			// Kıymet sınıf kodu tanımlı olmamalıdır.
			SecClassEntries updateSecClasses = new SecClassEntries();

			Query<?> query = session.createQuery("select sc from SecClasses as sc " +
					"where sc.objid = :objid");

			query.setParameter("objid", inSP.getAsString("OBJID"));

			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM515_errorCode, "Kıymet sınıf kodu tanımlı olmalıdır.");
			}
			else {
				SecClasses sc = (SecClasses) it.next();
				if (sc.getSecClassDesc().equals(inSP.getAsString("SEC_CLASS_DESC")))
					throw new KSPException(ErrorConstants.TM594_errorCode, "Kıymet sınıfı değerlerinde herhangi bir değişiklik yapılmamıştır.");

				if (!(inSP.getAsString("SEC_CLASS_CODE").equals(sc.getSecClassCode()))) {
					Query<?> query_t = session.createQuery("select sc from SecClasses as sc " +
							"where sc.secClassCode=:secClassCode");

					query_t.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
					it_t = query_t.iterate();
				}
				if (null != it_t) {
					if (it_t.hasNext())

						throw new KSPException(ErrorConstants.TM516_errorCode, "Kıymet sınıf kodu tanımlı olmamalıdır.");

				}
				else {

					updateSecClasses.setSecClassCode(inSP.getAsString("SEC_CLASS_CODE"));
					updateSecClasses.setSecClassDesc(inSP.getAsString("SEC_CLASS_DESC"));
					updateSecClasses.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					updateSecClasses.setOpStat(SecuritiesConstants.STAT_GIRIS);
					updateSecClasses.setOpType(SecuritiesConstants.STAT_DUZELTME);
					session.save(updateSecClasses);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_t);

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>CANCEL_SEC_CLASS <br>
	 * <b>Amac: </b>Kıymet sınıfı iptal işlemi gerçekleştirilir <br>
	 * <b>Spec: </b> TM24(http://confluence.mkk.com.tr/x/qgN0) <br>
	 * <b>Input: </b>SENDER,SENDER_MEMBER,TYPE,PURPOSE,MESSAGE_OID
	 * OBJID(SecClasses), SEC_CLASS_CODE, SEC_CLASS_DESC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>--
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP process_CANCEL_SEC_CLASS(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_st = null;
		List lst = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/

			String user_code = inSP.getAsString("SENDER");
			String mbr_id = inSP.getAsString("SENDER_MEMBER");
			String msg_type = inSP.getAsString("TYPE");
			String msg_purpose = inSP.getAsString("PURPOSE");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msg_type);
			privilage.put("MSG_PURPOSE", msg_purpose);
			privilage.put("MBR_ID", mbr_id);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecClassEntries sce " +
					"where sce.secClassCode =:secClassCode");

			q.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
			lst = q.list();
			for (int i = 0; i < lst.size(); i++) {
				SecClassEntries entry = (SecClassEntries) lst.get(i);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GIRIS)) {
					throw new KSPException(ErrorConstants.TM694_errorCode,
							"Kıymet Sınıfı koduna ait kıymet sınıfı giriş tablosunda kayıt olmamalıdır. ");
				}
			}
			// İlgili Kıymet sınıfına ait, MENKUL KIYMET KIYMET SINIFI TANIM
			// listesindeki kayıt olmalıdır.
			SecClassEntries deleteSecClasses = new SecClassEntries();
			Query<?> query = session.createQuery("select sc " +
					"from SecClasses sc " +
					"where sc.objid=:objid");

			query.setParameter("objid", inSP.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM515_errorCode,
						"İlgili Kıymet sınıfına ait, MENKUL KIYMET KIYMET SINIFI TANIM listesindeki kayıt olmalıdır.");
			}
			else {
				query = session.createQuery("select st.secTypeCode " +
						"from SecClasses as sc,SecType as st " +
						"where st.secClassCodeOid=sc.objid " +
						"and sc.recordStatus='A' " +
						"and st.recordStatus='A' " +
						"and sc.objid=:objid");
				query.setParameter("objid", inSP.getAsString("OBJID"));
				it_st = query.iterate();
				if (it_st.hasNext()) {
					throw new KSPException(ErrorConstants.TM514_errorCode, "Kıymet Tipi tanımlı olmamalıdır.");
				}
				else {
					deleteSecClasses.setSecClassCode(inSP.getAsString("SEC_CLASS_CODE"));
					deleteSecClasses.setSecClassDesc(inSP.getAsString("SEC_CLASS_DESC"));
					deleteSecClasses.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					deleteSecClasses.setOpStat(SecuritiesConstants.STAT_GIRIS);
					deleteSecClasses.setOpType(SecuritiesConstants.STAT_IPTAL);
					session.save(deleteSecClasses);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_st);

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ADD_SEC_TYPE <br>
	 * <b>Amac: </b>Kıymet tipi ekleme işlemi gerçekleştirilir <br>
	 * <b>Spec: </b> TM24(http://confluence.mkk.com.tr/x/qgN0) <br>
	 * <b>Input: </b>SENDER,SENDER_MEMBER,TYPE,PURPOSE,MESSAGE_OID
	 * SEC_TYPE_CODE,SEC_CLASS_CODE,COMM_SEC_TYPE_DESC,SEC_TYPE_DESC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>--
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP process_ADD_SEC_TYPE(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		List lst = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			String user_code = inSP.getAsString("SENDER");
			String mbr_id = inSP.getAsString("SENDER_MEMBER");
			String msg_type = inSP.getAsString("TYPE");
			String msg_purpose = inSP.getAsString("PURPOSE");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msg_type);
			privilage.put("MSG_PURPOSE", msg_purpose);
			privilage.put("MBR_ID", mbr_id);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select st " +
					"from SecTypeEntries as st " +
					"where st.secTypeCode=:secTypeCode" +
					" and st.recordStatus='A' ");

			q.setParameter("secTypeCode", inSP.getAsString("SEC_TYPE_CODE"));
			lst = q.list();
			for (int i = 0; i < lst.size(); i++) {
				SecTypeEntries entry = (SecTypeEntries) lst.get(i);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GIRIS)) {
					throw new KSPException(ErrorConstants.TM693_errorCode, "Kıymet Tipi koduna ait kıymet tipi giriş tablosunda kayıt olmamalıdır. ");
				}
			}

			if (inSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON) && inSP.getAsString("MFUND_TYPE").equals("")) {
				throw new KSPException(ErrorConstants.TM002_errorCode, "Kıymet sınıf kodu Fon seçildiğinde Komisyon Fon Tipi boş geçilemez.");
			}

			// Kıymet Tipi tanımlı olmamalıdır.
			SecTypeEntries newSecType = new SecTypeEntries();
			Query<?> query = session.createQuery("select st from SecType as st " +
					" where st.secTypeCode=:secTypeCode and st.recordStatus='A' ");

			query.setParameter("secTypeCode", inSP.getAsString("SEC_TYPE_CODE"));
			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.TM514_errorCode, "Kıymet Tipi tanımlı olmamalıdır.");
			}
			else {
				// Kıymet sınıf kodu sistemde tanımlı olmalıdır.
				query = session.createQuery("select sc " +
						"from SecClasses as sc " +
						"where sc.secClassCode=:secClassCode");

				query.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
				it = query.iterate();

				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.TM515_errorCode, "Kıymet sınıf kodu sistemde tanımlı olmalıdır.");
				}
				else {
					query = session.createQuery("select sc from SecClasses as sc where sc.secClassCode=:secClassCode");

					query.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
					it = query.iterate();

					SecClasses sc = (SecClasses) it.next();

					String objid = sc.getObjid();

					newSecType.setSecTypeCode(inSP.getAsString("SEC_TYPE_CODE"));
					newSecType.setSecTypeDesc(inSP.getAsString("SEC_TYPE_DESC"));
					newSecType.setCommSecTypeDesc(inSP.getAsString("COMM_SEC_TYPE_DESC"));
					newSecType.setSecClassCodeOid(objid);
					newSecType.setMfundType(inSP.getAsString("MFUND_TYPE"));
					newSecType.setPriceFactor(inSP.get("PRICE_FACTOR").toBigDecimal());
					newSecType.setOpStat(SecuritiesConstants.STAT_GIRIS);
					newSecType.setOpType(SecuritiesConstants.STAT_GIRIS);
					newSecType.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					session.save(newSecType);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>UPDATE_SEC_TYPE <br>
	 * <b>Amac: </b>Kıymet tipi güncelleme işlemi gerçekleştirilir <br>
	 * <b>Spec: </b> TM24(http://confluence.mkk.com.tr/x/qgN0) <br>
	 * <b>Input: </b>SENDER,SENDER_MEMBER,TYPE,PURPOSE,MESSAGE_OID OBJID(SecType
	 * oid degeri),
	 * SEC_TYPE_CODE,SEC_CLASS_CODE,COMM_SEC_TYPE_DESC,SEC_TYPE_DESC <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>--
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP process_UPDATE_SEC_TYPE(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_sc = null;
		Iterator it_st = null;
		List lst = null;
		try {

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Güncelleme
			 **/

			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının güncelleme yetkisi olmalıdır.");
			}
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select st " +
					"from SecTypeEntries as st " +
					"where st.secTypeCode=:secTypeCode" +
					" and st.recordStatus='A' ");

			q.setParameter("secTypeCode", inSP.getAsString("SEC_TYPE_CODE"));
			lst = q.list();
			for (int i = 0; i < lst.size(); i++) {
				SecTypeEntries entry = (SecTypeEntries) lst.get(i);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GIRIS)) {
					throw new KSPException(ErrorConstants.TM693_errorCode, "Kıymet Tipi koduna ait kıymet tipi giriş tablosunda kayıt olmamalıdır. ");
				}
			}

			if (inSP.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON) && inSP.getAsString("MFUND_TYPE").equals("")) {
				throw new KSPException(ErrorConstants.TM002_errorCode, "Kıymet sınıf kodu Fon seçildiğinde Komisyon Fon Tipi boş geçilemez.");
			}

			// Değiştirilen bilgiler doğrultusunda, sistemde Kıymet tipi tanımlı
			// olmamalıdır.
			SecType updateSecType = new SecType();

			Query<?> query = session.createQuery("select st from SecType st " +
					"where st.objid = :objid");
			query.setParameter("objid", inSP.getAsString("OBJID"));
			it_st = query.iterate();
			if (!it_st.hasNext()) {
				throw new KSPException(ErrorConstants.TM522_errorCode, "Kıymet türü tanımlı olmalıdır.", new String[] { inSP.getAsString("SEC_TYPE_CODE") });
			}
			else {
				updateSecType = (SecType) it_st.next();

				if (!updateSecType.getSecTypeCode().equals(inSP.getAsString("SEC_TYPE_CODE"))) {
					query = session.createQuery("select isn from Isin isn " +
							"where isn.detClassCode = :secTypeCode ");
					query.setParameter("secTypeCode", updateSecType.getSecTypeCode());
					it = query.iterate();
					if (it.hasNext()) {
						throw new KSPException(ErrorConstants.TM523_errorCode, "Kıymet sınıfına ait tanımlanmış kıymet olmamalıdır.");
					}
				}
				if (!(inSP.getAsString("SEC_TYPE_CODE").equals(updateSecType.getSecTypeCode()))) {
					query = session.createQuery("select st from SecType as st where st.secTypeCode =:secTypeCode");

					query.setParameter("secTypeCode", inSP.getAsString("SEC_TYPE_CODE"));
					it = query.iterate();
				}
				if (null != it) {
					if (it.hasNext())

						throw new KSPException(ErrorConstants.TM514_errorCode, "Kıymet Tipi tanımlı olmamalıdır.");
				}
				else {
					SecTypeEntries updateSecTypeEntry = new SecTypeEntries();
					// Kıymet sınıf kodu sistemde tanımlı olmalıdır.
					query = session.createQuery("select sc " +
							"from SecClasses as sc " +
							"where sc.secClassCode=:secClassCode");

					query.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
					it_sc = query.iterate();

					SecClasses sc = (SecClasses) it_sc.next();
					String sec_class_code_oid = sc.getObjid();
					if ((updateSecType.getSecTypeDesc().equals(inSP.getAsString("SEC_TYPE_DESC")) &&
							(updateSecType.getMfundType() == null ? inSP.getAsString("MFUND_TYPE").equals("")
									: updateSecType.getMfundType().equals(inSP.getAsString("MFUND_TYPE")))
							&&
							inSP.getAsString("COMM_SEC_TYPE_DESC").equals(StringUtils.defaultString(updateSecType.getCommSecTypeDesc()))) &&
							updateSecType.getPriceFactor().compareTo(inSP.get("PRICE_FACTOR").toBigDecimal()) == 0 &&
							(updateSecType.getSecClassCodeOid().equals(sc.getObjid())))
						throw new KSPException(ErrorConstants.TM596_errorCode, "Kıymet tipi değerlerinde herhangi bir değişiklik yapılmamıştır.");
					updateSecTypeEntry.setSecTypeCode(inSP.getAsString("SEC_TYPE_CODE"));
					updateSecTypeEntry.setSecTypeDesc(inSP.getAsString("SEC_TYPE_DESC"));
					updateSecTypeEntry.setSecClassCodeOid(sec_class_code_oid);
					updateSecTypeEntry.setCommSecTypeDesc(inSP.getAsString("COMM_SEC_TYPE_DESC"));
					updateSecTypeEntry.setMfundType(inSP.getAsString("MFUND_TYPE"));
					updateSecTypeEntry.setPriceFactor(inSP.get("PRICE_FACTOR").toBigDecimal());
					updateSecTypeEntry.setOpStat(SecuritiesConstants.STAT_GIRIS);
					updateSecTypeEntry.setOpType(SecuritiesConstants.STAT_DUZELTME);
					updateSecTypeEntry.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					session.save(updateSecTypeEntry);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_sc);
			HibernateUtil.closeIterator(it_st);

		}
		return new SP();
	}

	/**
	 * Kıymet tipi iptal işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CANCEL_SEC_TYPE)
	public static SP process_CANCEL_SEC_TYPE(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_isin = null;
		Iterator it_sc = null;
		List lst = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/

			String user_code = inSP.getAsString("SENDER");
			String mbr_id = inSP.getAsString("SENDER_MEMBER");
			String msg_type = inSP.getAsString("TYPE");
			String msg_purpose = inSP.getAsString("PURPOSE");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msg_type);
			privilage.put("MSG_PURPOSE", msg_purpose);
			privilage.put("MBR_ID", mbr_id);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			session = HibernateUtil.getSession();
			Query q = session.createQuery("select st " +
					"from SecTypeEntries as st " +
					"where st.secTypeCode=:secTypeCode" +
					" and st.recordStatus='A' ");

			q.setParameter("secTypeCode", inSP.getAsString("SEC_TYPE_CODE"));
			lst = q.list();
			for (int i = 0; i < lst.size(); i++) {
				SecTypeEntries entry = (SecTypeEntries) lst.get(i);
				if (entry.getOpStat().equals(SecuritiesConstants.STAT_GIRIS)) {
					throw new KSPException(ErrorConstants.TM693_errorCode, "Kıymet Tipi koduna ait kıymet tipi giriş tablosunda kayıt olmamalıdır. ");
				}
			}
			// İlgili Kıymet Türüne ait, MENKUL KIYMET KIYMET TİPİ TANIM
			// listesindeki kayıt olmalıdır.
			SecTypeEntries deleteSecType = new SecTypeEntries();

			Query<?> query = session.createQuery("select st from SecType st " +
					"where st.objid = :objid");

			query.setParameter("objid", inSP.getAsString("OBJID"));

			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM522_errorCode, "MENKUL KIYMET KIYMET TİPİ TANIM listesindeki kayıt olmalıdır.", new String[] { inSP.getAsString("SEC_TYPE_CODE") });
			}
			else {
				query = session.createQuery("select isin.isin " +
						"from SecClasses as sc,SecType as st,Isin as isin " +
						"where st.secClassCodeOid=sc.objid " +
						"and st.secTypeCode=isin.detClassCode " +
						"and sc.recordStatus='A' " +
						"and st.recordStatus='A' " +
						"and isin.recordStatus='A' " +
						"and st.secTypeCode=:secTypeCode");
				query.setParameter("secTypeCode", inSP.getAsString("SEC_TYPE_CODE"));
				it_isin = query.iterate();
				if (it_isin.hasNext()) {
					throw new KSPException(ErrorConstants.TM523_errorCode, "Kıymet sınıfına ait tanımlanmış kıymet olmamalıdır.");
				}
				else {
					query = session.createQuery("select sc " +
							"from SecClasses as sc " +
							"where sc.secClassCode=:secClassCode");

					query.setParameter("secClassCode", inSP.getAsString("SEC_CLASS_CODE"));
					it_sc = query.iterate();

					SecClasses sc = (SecClasses) it_sc.next();
					String sec_class_code_oid = sc.getObjid();

					deleteSecType.setSecTypeCode(inSP.getAsString("SEC_TYPE_CODE"));
					deleteSecType.setSecTypeDesc(inSP.getAsString("SEC_TYPE_DESC"));
					deleteSecType.setSecClassCodeOid(sec_class_code_oid);
					deleteSecType.setCommSecTypeDesc(inSP.getAsString("COMM_SEC_TYPE_DESC"));
					deleteSecType.setMfundType(inSP.getAsString("MFUND_TYPE"));
					deleteSecType.setOpStat(SecuritiesConstants.STAT_GIRIS);
					deleteSecType.setOpType(SecuritiesConstants.STAT_IPTAL);
					deleteSecType.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					session.save(deleteSecType);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_isin);
			HibernateUtil.closeIterator(it_sc);

		}
		return new SP();
	}
}