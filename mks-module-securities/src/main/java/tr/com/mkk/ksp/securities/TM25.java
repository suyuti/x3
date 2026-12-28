/*
 * Created on 29.July.2004
 *
 */

package tr.com.mkk.ksp.securities;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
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
public class TM25 implements ErrorConstants {

	/**
	 * Kıymet sınıfı ekleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 * 
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_APPROVE_SEC_CLASSES)
	public SP processApproveSecClass(SP spin) throws KSPException {
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			String user_code = spin.getAsString("SENDER");
			String mbr_id = spin.getAsString("SENDER_MEMBER");
			String msg_type = spin.getAsString("TYPE");
			String msg_purpose = spin.getAsString("PURPOSE");

			/**
			 * MY04 Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", user_code);
			privNewTrans.put("MBR_ID", mbr_id);
			privNewTrans.put("MSG_TYPE", msg_type);
			privNewTrans.put("MSG_PURPOSE", msg_purpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			if (!(spin.getAsString("OBJID").equals(""))) {
				SP spParam = null;
				if (spin.getAsString("ISLEM").equals("GR")) {
					spParam = approve_ADD_SEC_CLASS(spin);
				}
				else if (spin.getAsString("ISLEM").equals("DZ")) {
					spParam = approve_UPDATE_SEC_CLASS(spin);
				}
				else if (spin.getAsString("ISLEM").equals("IP")) {
					spParam = approve_CANCEL_SEC_CLASS(spin);
				}

				if (spParam != null) {
					spParam.putAll(spin, new String[] { "ISLEM", "MESSAGE_ID", "TYPE", "SENDER", "PURPOSE", "SENDER_MEMBER", "SENDER_REFERENCE", "ERROR_CODE", "RECEIVED_DATE" });
					SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, "1", ErrorConstants._0000_errorCode, "");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_APPROVE_SEC_TYPES)
	public SP processApproveSecTypes(SP spin) throws KSPException {
		Iterator it = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			String user_code = spin.getAsString("SENDER");
			String mbr_id = spin.getAsString("SENDER_MEMBER");
			String msg_type = spin.getAsString("TYPE");
			String msg_purpose = spin.getAsString("PURPOSE");

			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", user_code);
			privNewTrans.put("MBR_ID", mbr_id);
			privNewTrans.put("MSG_TYPE", msg_type);
			privNewTrans.put("MSG_PURPOSE", msg_purpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			if (!(spin.getAsString("OBJID").equals(""))) {
				SP spParam = null;

				if (spin.getAsString("ISLEM").equals("GR")) {
					spParam = approve_ADD_SEC_TYPE(spin);
				}
				else if (spin.getAsString("ISLEM").equals("DZ")) {
					spParam = approve_UPDATE_SEC_TYPE(spin);
				}
				else if (spin.getAsString("ISLEM").equals("IP")) {
					spParam = approve_CANCEL_SEC_TYPE(spin);
				}

				if (spParam != null) {
					spParam.putAll(spin, new String[] { "ISLEM", "MESSAGE_ID", "TYPE", "SENDER", "PURPOSE", "SENDER_MEMBER", "SENDER_REFERENCE", "ERROR_CODE", "RECEIVED_DATE" });
					SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, "1", ErrorConstants._0000_errorCode, "");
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

	public static SP approve_ADD_SEC_CLASS(SP inSP) throws KSPException {
		Session session = null;
		Iterator<?> it = null;
		SP spOut = null;
		try {
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecClassEntries as sce " +
					"where sce.objid=:objid and sce.opStat=:giris ");

			q.setParameter("objid", inSP.getAsString("OBJID"));
			q.setParameter("giris", "GR");
			it = q.iterate();
			if (!(it.hasNext())) {
				throw new KSPException(ErrorConstants.TM696_errorCode, "");
			}
			else if (it.hasNext()) {
				SecClassEntries sce = (SecClassEntries) it.next();
				sce.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
				sce.setAppMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.update(sce);
				session.flush();

				// Kıymet Sınıf Kodu tanımlı olmamalıdır.
				SecClasses newSecClasses = new SecClasses();
				Query<?> query = session.createQuery("select sc " +
						"from SecClasses as sc " +
						"where sc.secClassCode=:secClassCode");

				query.setParameter("secClassCode", sce.getSecClassCode());
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.TM516_errorCode, "Kıymet Sınıf Kodu tanımlı olmamalıdır.");
				}
				else {
					newSecClasses.setSecClassCode(sce.getSecClassCode());
					newSecClasses.setSecClassDesc(sce.getSecClassDesc());
					newSecClasses.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(newSecClasses);
					session.flush();

					spOut = new SP();
					spOut.put("SEC_CLASS_CODE", newSecClasses.getSecClassCode());
					spOut.put("SEC_CLASS_DESC", newSecClasses.getSecClassDesc());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return spOut;
	}

	/**
	 * kıymet sınıfı güncelleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP approve_UPDATE_SEC_CLASS(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_t = null;
		SP spOut = null;
		try {
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecClassEntries as sce " +
					"where sce.objid=:objid and sce.opStat=:giris ");

			q.setParameter("objid", inSP.getAsString("OBJID"));
			q.setParameter("giris", "GR");
			it = q.iterate();
			if (!(it.hasNext())) {
				throw new KSPException(ErrorConstants.TM696_errorCode, "");
			}
			else if (it.hasNext()) {
				SecClassEntries sce = (SecClassEntries) it.next();
				sce.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
				sce.setAppMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.update(sce);
				session.flush();
				// Kıymet sınıf kodu tanımlı olmamalıdır.
				SecClasses updateSecClasses = null;

				Query<?> query = session.createQuery("select sc from SecClasses as sc " +
						"where sc.secClassCode =:secClassCode ");

				query.setParameter("secClassCode", sce.getSecClassCode());

				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.TM515_errorCode, "Kıymet sınıf kodu tanımlı olmalıdır.");
				}
				else {
					Query<?> query_t = session.createQuery("select sc from SecClasses as sc " +
							"where sc.secClassCode=:secClassCode" +
							" and sc.secClassDesc=:secClassDesc" +
							" and sc.recordStatus='A' ");

					query_t.setParameter("secClassCode", sce.getSecClassCode());
					query_t.setParameter("secClassDesc", sce.getSecClassDesc());
					it_t = query_t.iterate();
					if (it_t.hasNext()) {
						throw new KSPException(ErrorConstants.TM516_errorCode, "Kıymet sınıf kodu tanımlı olmamalıdır.");
					}
					else {
						updateSecClasses = (SecClasses) it.next();
						updateSecClasses.setSecClassCode(sce.getSecClassCode());
						updateSecClasses.setSecClassDesc(sce.getSecClassDesc());
						session.update(updateSecClasses);
						session.flush();

						spOut = new SP();
						spOut.put("SEC_CLASS_CODE", updateSecClasses.getSecClassCode());
						spOut.put("SEC_CLASS_DESC", updateSecClasses.getSecClassDesc());
					}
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

		return spOut;
	}

	/**
	 * Kıymet sınıfı iptal işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP approve_CANCEL_SEC_CLASS(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_st = null;
		SP spOut = null;
		try {

			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecClassEntries as sce " +
					"where sce.objid=:objid and sce.opStat=:giris ");

			q.setParameter("objid", inSP.getAsString("OBJID"));
			q.setParameter("giris", "GR");
			it = q.iterate();
			if (!(it.hasNext())) {
				throw new KSPException(ErrorConstants.TM696_errorCode, "");
			}
			else if (it.hasNext()) {
				SecClassEntries sce = (SecClassEntries) it.next();

				// İlgili Kıymet sınıfına ait, MENKUL KIYMET KIYMET SINIFI TANIM
				// listesindeki kayıt olmalıdır.
				SecClasses deleteSecClasses = null;
				Query<?> query = session.createQuery("select sc " +
						"from SecClasses as sc " +
						"where sc.secClassCode =:secClassCode");

				query.setParameter("secClassCode", sce.getSecClassCode());

				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.TM515_errorCode,
							"İlgili Kıymet sınıfına ait, MENKUL KIYMET KIYMET SINIFI TANIM listesindeki kayıt olmalıdır.");
				}
				else {
					deleteSecClasses = (SecClasses) it.next();
					query = session.createQuery("select st.secTypeCode " +
							"from SecClasses as sc,SecType as st " +
							"where st.secClassCodeOid=sc.objid " +
							"and sc.recordStatus='A' " +
							"and st.recordStatus='A' " +
							"and sc.objid=:objid");
					query.setParameter("objid", deleteSecClasses.getObjid());
					it_st = query.iterate();
					if (it_st.hasNext()) {
						throw new KSPException(ErrorConstants.TM514_errorCode,
								"İlgili kıymet sınıfına ait tanımlı kıymet tipi tanımlı bulunmamalıdır");
					}
					else {
						deleteSecClasses.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(deleteSecClasses);
						sce.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
						sce.setAppMsgIdOid(inSP.getAsString("MESSAGE_OID"));
						session.update(sce);
						session.flush();

						spOut = new SP();
						spOut.put("SEC_CLASS_CODE", deleteSecClasses.getSecClassCode());
						spOut.put("SEC_CLASS_DESC", deleteSecClasses.getSecClassDesc());
					}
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

		return spOut;
	}

	/**
	 * Kıymet tipi ekleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP approve_ADD_SEC_TYPE(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		SP spOut = null;
		try {
			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecTypeEntries as sce " +
					"where sce.objid=:objid and sce.opStat=:giris ");

			q.setParameter("objid", inSP.getAsString("OBJID"));
			q.setParameter("giris", "GR");
			it = q.iterate();
			if (!(it.hasNext())) {
				throw new KSPException(ErrorConstants.TM695_errorCode, "");
			}
			else if (it.hasNext()) {
				SecTypeEntries sce = (SecTypeEntries) it.next();
				sce.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
				sce.setAppMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.update(sce);
				session.flush();

				// Kıymet Tipi tanımlı olmamalıdır.
				SecType newSecType = new SecType();
				Query<?> query = session.createQuery("select st " +
						"from SecType as st " +
						"where st.secTypeCode=:secTypeCode" +
						" and st.recordStatus='A' ");

				query.setParameter("secTypeCode", sce.getSecTypeCode());
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.TM514_errorCode, "İlgili kıymet sınıfına ait tanımlı kıymet tipi tanımlı bulunmamalıdır.");
				}
				else {
					// Kıymet sınıf kodu sistemde tanımlı olmalıdır.
					query = session.createQuery("select sc " +
							"from SecClasses as sc " +
							"where sc.objid=:objid");

					query.setParameter("objid", sce.getSecClassCodeOid());
					it = query.iterate();

					if (!it.hasNext()) {
						throw new KSPException(ErrorConstants.TM515_errorCode, "Kıymet sınıf kodu sistemde tanımlı olmalıdır.");
					}
					else {
						SecClasses sc = (SecClasses) it.next();
						String objid = sc.getObjid();
						newSecType.setSecTypeCode(sce.getSecTypeCode());
						newSecType.setSecTypeDesc(sce.getSecTypeDesc());
						newSecType.setCommSecTypeDesc(StringUtils.defaultString(sce.getCommSecTypeDesc()));
						newSecType.setSecClassCodeOid(objid);
						newSecType.setMfundType(sce.getMfundType());
						newSecType.setPriceFactor(sce.getPriceFactor());
						newSecType.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(newSecType);
						session.flush();

						spOut = new SP();
						spOut.put("SEC_TYPE_CODE", newSecType.getSecTypeCode());
						spOut.put("SEC_TYPE_DESC", newSecType.getSecTypeDesc());
						spOut.put("SEC_CLASS_CODE", newSecType.getSecClassCodeOid());
						spOut.put("COMM_SEC_TYPE_DESC", newSecType.getCommSecTypeDesc());
						spOut.put("PRICE_FACTOR", newSecType.getPriceFactor());
						spOut.put("MFUND_TYPE", newSecType.getMfundType());
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return spOut;
	}

	/**
	 * kıymet tipi güncelleme işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP approve_UPDATE_SEC_TYPE(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_sc = null;
		Iterator it_st = null;
		SP spOut = null;
		try {

			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecTypeEntries as sce " +
					"where sce.objid=:objid and sce.opStat=:giris ");

			q.setParameter("objid", inSP.getAsString("OBJID"));
			q.setParameter("giris", "GR");
			it = q.iterate();
			if (!(it.hasNext())) {
				throw new KSPException(ErrorConstants.TM695_errorCode, "");
			}
			else if (it.hasNext()) {
				SecTypeEntries sce = (SecTypeEntries) it.next();
				sce.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
				sce.setAppMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.update(sce);
				session.flush();
				// Değiştirilen bilgiler doğrultusunda, sistemde Kıymet tipi
				// tanımlı olmamalıdır.
				SecType updateSecType = null;

				Query<?> query = session.createQuery("select st from SecType st " +
						"where st.secTypeCode = :secTypeCode");
				query.setParameter("secTypeCode", sce.getSecTypeCode());
				it_st = query.iterate();
				if (!it_st.hasNext()) {
					throw new KSPException(ErrorConstants.TM522_errorCode, "Kıymet türü tanımlı olmalıdır.", new String[] { sce.getSecTypeCode() });
				}
				else {
					updateSecType = (SecType) it_st.next();
					if (!updateSecType.getSecTypeCode().equals(sce.getSecTypeCode())) {
						query = session.createQuery("select isn from Isin isn " +
								"where isn.detClassCode = :secTypeCode ");
						query.setParameter("secTypeCode", updateSecType.getSecTypeCode());
						it = query.iterate();
						if (it.hasNext()) {
							throw new KSPException(ErrorConstants.TM523_errorCode, "Kıymet sınıfına ait tanımlanmış kıymet olmamalıdır.");
						}
					}
					query = session.createQuery("select st " +
							"from SecType as st, SecClasses as sc " +
							"where st.secClassCodeOid=sc.objid " +
							" and st.secTypeCode=:secTypeCode" +
							" and sc.objid=:secClassCode" +
							" and st.secTypeDesc=:secTypeDesc" +
							" and st.priceFactor=:priceFactor" +
							" and st.mfundType=:mfundType" +
							" and st.commSecTypeDesc=:commSecTypeDesc");

					query.setParameter("secTypeCode", sce.getSecTypeCode());
					query.setParameter("secTypeDesc", sce.getSecTypeDesc());
					query.setParameter("secClassCode", sce.getSecClassCodeOid());
					query.setParameter("commSecTypeDesc", StringUtils.defaultIfEmpty(sce.getCommSecTypeDesc(), "%"));
					query.setParameter("priceFactor", sce.getPriceFactor());
					query.setParameter("mfundType", sce.getMfundType());

					it = query.iterate();
					if (it.hasNext()) {
						throw new KSPException(ErrorConstants.TM514_errorCode,
								"İlgili kıymet sınıfına ait tanımlı kıymet tipi tanımlı bulunmamalıdır.");
					}
					else {
						// Kıymet sınıf kodu sistemde tanımlı olmalıdır.
						query = session.createQuery("select sc " +
								"from SecClasses as sc " +
								"where sc.objid=:secClassCode");

						query.setParameter("secClassCode", sce.getSecClassCodeOid());
						it_sc = query.iterate();

						SecClasses sc = (SecClasses) it_sc.next();
						String sec_class_code_oid = sc.getObjid();

						updateSecType.setSecTypeCode(sce.getSecTypeCode());
						updateSecType.setSecTypeDesc(sce.getSecTypeDesc());
						updateSecType.setCommSecTypeDesc(StringUtils.defaultString(sce.getCommSecTypeDesc()));
						updateSecType.setSecClassCodeOid(sec_class_code_oid);
						updateSecType.setMfundType(sce.getMfundType());
						updateSecType.setPriceFactor(sce.getPriceFactor());
						session.update(updateSecType);
						session.flush();

						spOut = new SP();
						spOut.put("SEC_TYPE_CODE", updateSecType.getSecTypeCode());
						spOut.put("SEC_TYPE_DESC", updateSecType.getSecTypeDesc());
						spOut.put("SEC_CLASS_CODE", updateSecType.getSecClassCodeOid());
						spOut.put("COMM_SEC_TYPE_DESC", updateSecType.getCommSecTypeDesc());
						spOut.put("PRICE_FACTOR", updateSecType.getPriceFactor());
						spOut.put("MFUND_TYPE", updateSecType.getMfundType());
					}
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

		return spOut;
	}

	/**
	 * Kıymet tipi iptal işlemi gerçekleştirilir
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP approve_CANCEL_SEC_TYPE(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		Iterator it_isin = null;
		SP spOut = null;
		try {

			session = HibernateUtil.getSession();
			Query q = session.createQuery("select sce " +
					"from SecTypeEntries as sce " +
					"where sce.objid=:objid and sce.opStat=:giris ");

			q.setParameter("objid", inSP.getAsString("OBJID"));
			q.setParameter("giris", "GR");
			it = q.iterate();
			if (!(it.hasNext())) {
				throw new KSPException(ErrorConstants.TM695_errorCode, "");
			}
			else if (it.hasNext()) {
				SecTypeEntries sce = (SecTypeEntries) it.next();

				// İlgili Kıymet Türüne ait, MENKUL KIYMET KIYMET TİPİ TANIM
				// listesindeki kayıt olmalıdır.
				SecType deleteSecType = null;

				Query<?> query = session.createQuery("select st from SecType st " +
						"where st.secTypeCode = :secTypeCode");
				query.setParameter("secTypeCode", sce.getSecTypeCode());
				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.TM522_errorCode, "MENKUL KIYMET KIYMET TİPİ TANIM listesindeki kayıt olmalıdır.", new String[] { sce.getSecTypeCode() });
				}
				else {
					query = session.createQuery("select isin.isin " +
							"from SecClasses as sc,SecType as st,Isin as isin " +
							"where st.secClassCodeOid=sc.objid " +
							"and st.secTypeCode=isin.detClassCode " +
							"and st.secTypeCode=:secTypeCode");
					query.setParameter("secTypeCode", sce.getSecTypeCode());
					it_isin = query.iterate();
					if (it_isin.hasNext()) {
						throw new KSPException(ErrorConstants.TM523_errorCode, "Kıymet sınıfına ait tanımlanmış kıymet olmamalıdır.");
					}
					else {
						deleteSecType = (SecType) it.next();
						deleteSecType.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(deleteSecType);
						sce.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
						sce.setAppMsgIdOid(inSP.getAsString("MESSAGE_OID"));
						session.update(sce);
						session.flush();

						spOut = new SP();
						spOut.put("SEC_TYPE_CODE", deleteSecType.getSecTypeCode());
						spOut.put("SEC_TYPE_DESC", deleteSecType.getSecTypeDesc());
						spOut.put("SEC_CLASS_CODE", deleteSecType.getSecClassCodeOid());
						spOut.put("COMM_SEC_TYPE_DESC", deleteSecType.getCommSecTypeDesc());
						spOut.put("PRICE_FACTOR", deleteSecType.getPriceFactor());
						spOut.put("MFUND_TYPE", deleteSecType.getMfundType());
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(it_isin);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_CANCEL_SEC_CLASSES)
	public SP processSecClassCancel(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			String user_code = spin.getAsString("SENDER");
			String mbr_id = spin.getAsString("SENDER_MEMBER");
			String msg_type = spin.getAsString("TYPE");
			String msg_purpose = spin.getAsString("PURPOSE");

			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", user_code);
			privNewTrans.put("MBR_ID", mbr_id);
			privNewTrans.put("MSG_TYPE", msg_type);
			privNewTrans.put("MSG_PURPOSE", msg_purpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			if (!(spin.getAsString("OBJID").equals(""))) {
				SecClassEntries entry = null;
				session = HibernateUtil.getSession();

				// Güncellenmek istenen ISIN bilgileri okunuyor....

				Query<?> query_e = session.createQuery("select sce " +
						"from SecClassEntries as sce " +
						"where sce.objid=:objid and sce.opStat=:giris ");
				query_e.setParameter("objid", spin.getAsString("OBJID"));
				query_e.setParameter("giris", "GR");
				List list = query_e.list();

				if (list.size() == 1) {
					entry = (SecClassEntries) list.get(0);
					// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(entry);
						session.refresh(entry);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}
				}
				if (entry == null)
					throw new KSPException(ErrorConstants.TM696_errorCode, "");

				if (!(entry.getOpStat().equals("ON"))) {
					entry.setOpStat(SecuritiesConstants.STAT_IPTAL);
					entry.setAppMsgIdOid(spin.getAsString("MESSAGE_OID"));
					session.update(entry);

					SP spParam = new SP();
					spParam.put("SEC_CLASS_CODE", entry.getSecClassCode());
					spParam.put("SEC_CLASS_DESC", entry.getSecClassDesc());
					spParam.putAll(spin, new String[] { "MESSAGE_ID", "SENDER", "TYPE", "PURPOSE", "SENDER_MEMBER", "SENDER_REFERENCE", "ERROR_CODE", "RECEIVED_DATE" });
					SecuritiesUtil.call_NOTIFICATIONInNewTx(spParam, "1", ErrorConstants._0000_errorCode, "");
				}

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

	@MksService(serviceName = MksServiceEnum.SERVICE_CANCEL_SEC_TYPES)
	public SP processSecTypeCancel(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/
	 

			String user_code = spin.getAsString("SENDER");
			String mbr_id = spin.getAsString("SENDER_MEMBER");
			String msg_type = spin.getAsString("TYPE");
			String msg_purpose = spin.getAsString("PURPOSE");
 
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", user_code);
			privNewTrans.put("MBR_ID", mbr_id);
			privNewTrans.put("MSG_TYPE", msg_type);
			privNewTrans.put("MSG_PURPOSE", msg_purpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}
			
			if (!(spin.getAsString("OBJID").equals(""))) {
				SecTypeEntries entry = null;
				session = HibernateUtil.getSession();

				// Güncellenmek istenen ISIN bilgileri okunuyor....

				Query<?> query_e = session.createQuery("select ste from SecTypeEntries ste " +
						"where ste.objid = :objid and ste.opStat=:giris ");
				query_e.setParameter("objid", spin.getAsString("OBJID"));
				query_e.setParameter("giris", "GR");
				List list = query_e.list();

				if (list.size() == 1) {
					entry = (SecTypeEntries) list.get(0);
					// Update edilecek kayıt, birbirini ezme durumunu engellemek
					// için kilitlenir.
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(entry);
						session.refresh(entry);
					}
					catch (HibernateException e) {
						throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
					}
				}
				if (entry == null)
					throw new KSPException(ErrorConstants.TM695_errorCode, "");

				if (!(entry.getOpStat().equals("ON"))) {
					entry.setOpStat(SecuritiesConstants.STAT_IPTAL);
					entry.setAppMsgIdOid(spin.getAsString("MESSAGE_OID"));
					session.update(entry);

					SP spParam = new SP();
					spParam.put("SEC_TYPE_CODE", entry.getSecTypeCode());
					spParam.put("SEC_TYPE_DESC", entry.getSecTypeDesc());
					spParam.put("SEC_CLASS_CODE", entry.getSecClassCodeOid());
					spParam.put("COMM_SEC_TYPE_DESC", entry.getCommSecTypeDesc());
					spParam.put("PRICE_FACTOR", entry.getPriceFactor());
					spParam.put("MFUND_TYPE", entry.getMfundType());
					spParam.putAll(spin, new String[] { "MESSAGE_ID", "SENDER", "TYPE", "PURPOSE", "SENDER_MEMBER", "SENDER_REFERENCE", "ERROR_CODE", "RECEIVED_DATE" });

					SecuritiesUtil.call_NOTIFICATIONInNewTx(spParam, "1", ErrorConstants._0000_errorCode, "");
				}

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
}