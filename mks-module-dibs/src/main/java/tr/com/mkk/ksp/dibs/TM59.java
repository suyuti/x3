/*
 * Created on 08.Mar.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSSecTypeDibsTuruRels;
import tr.com.mkk.ksp.dibs.orm.DIBSTuru;

public class TM59 {

	public static SP process_ADD_DIBS_TURU(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Dibs Turu Kodu tanımlı olmamalıdır.
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dt from DIBSTuru dt " +
					"where dt.dibsTuruCode = :dibsTuruCode ");
			query.setParameter("dibsTuruCode", inSP.getAsString("DT_CODE"));
			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.TM533_errorCode, "Tanımlanmak istenen DibsTürü Kodu tanımlı olmamalıdır.");
			}
			else {
				query = session.createQuery("select dt from DIBSTuru dt " +
						"where dt.dibsTuruDesc = :dibsTuruDesc ");
				query.setParameter("dibsTuruDesc", inSP.getAsString("DT_DESC"));
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.TM537_errorCode, "Tanımlanmak istenen DibsTürü Açıklaması tanımlı olmamalıdır.");
				}
				else {
					DIBSTuru newDT = new DIBSTuru();
					newDT.setDibsTuruCode(inSP.getAsString("DT_CODE"));
					newDT.setDibsTuruDesc(inSP.getAsString("DT_DESC"));
					newDT.setDovizeEndeksli(inSP.getAsString("DT_DOVIZ_END"));
					newDT.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(newDT);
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

	public static SP process_DELETE_DIBS_TURU(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dt from DIBSTuru dt " +
					"where dt.objid = :objid");
			query.setParameter("objid", inSP.getAsString("DT_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM538_errorCode, "Dibs Türü Kaydı tanımlı olmalıdır.");
			}
			else {
				DIBSTuru delDT = (DIBSTuru) it.next();
				query = session.createQuery("select dd from DIBSDesc dd " +
						"where dd.dibsTuru = :dtOid ");
				query.setParameter("dtOid", delDT.getObjid());
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.TM539_errorCode, "DIBS Menkul Kıymet tablolarında dibs türü kullanılmış olmamalıdır.");
				}
				else {
					query = session.createQuery("select dg from DIBSGuncelleme dg " +
							"where dg.dibsTuru = :dtOid ");
					query.setParameter("dtOid", delDT.getObjid());
					it = query.iterate();
					if (it.hasNext()) {
						throw new KSPException(ErrorConstants.TM539_errorCode, "DIBS Menkul Kıymet tablolarında dibs türü kullanılmış olmamalıdır.");
					}
					else {
						delDT.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(delDT);
						session.flush();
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
		return new SP();
	}

	public static SP process_UPDATE_DIBS_TURU(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dt from DIBSTuru dt " +
					"where dt.objid = :objid");
			query.setParameter("objid", inSP.getAsString("DT_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM538_errorCode, "Kayıt tanımlı olmalıdır.");
			}
			else {
				DIBSTuru updateDT = (DIBSTuru) it.next();

				if (!updateDT.getDibsTuruCode().equals(inSP.getAsString("DT_CODE"))) {
					// Dibs Turu Kodu tanımlı olmamalıdır.
					query = session.createQuery("select dt from DIBSTuru dt " +
							"where dt.dibsTuruCode = :dibsTuruCode ");
					query.setParameter("dibsTuruCode", inSP.getAsString("DT_CODE"));
					it = query.iterate();
					if (it.hasNext()) {
						throw new KSPException(ErrorConstants.TM533_errorCode, "Tanımlanmak istenen DibsTürü Kodu tanımlı olmamalıdır.");
					}
				}
				if (!updateDT.getDibsTuruDesc().equals(inSP.getAsString("DT_DESC"))) {
					query = session.createQuery("select dt from DIBSTuru dt " +
							"where dt.dibsTuruDesc = :dibsTuruDesc ");
					query.setParameter("dibsTuruDesc", inSP.getAsString("DT_DESC"));
					it = query.iterate();
					if (it.hasNext()) {
						throw new KSPException(ErrorConstants.TM537_errorCode, "Tanımlanmak istenen DibsTürü Açıklaması tanımlı olmamalıdır.");
					}
				}

				updateDT.setDibsTuruCode(inSP.getAsString("DT_CODE"));
				updateDT.setDibsTuruDesc(inSP.getAsString("DT_DESC"));
				updateDT.setDovizeEndeksli(inSP.getAsString("DT_DOVIZ_END"));
				updateDT.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(updateDT);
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

	public static SP process_ADD_DIBS_TURU_KIYMET_TURU_RELS(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// DibsTürü KıymetTürü İlişkisi tanımlı olmamalıdır.
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dstdtr from DIBSSecTypeDibsTuruRels dstdtr " +
					"where dstdtr.dibsTuruOid = :dibsTuruOid " +
					"and dstdtr.secTypeOid = :secTypeOid ");
			query.setParameter("dibsTuruOid", inSP.getAsString("DT_OBJID"));
			query.setParameter("secTypeOid", inSP.getAsString("ST_OBJID"));
			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.TM540_errorCode, "Tanımlanmak istenen DibsTürüKıymetTürüİlişkisi tanımlı olmamalıdır.");
			}
			else {
				query = session.createQuery("select dt from DIBSTuru dt " +
						"where dt.objid = :dibsTuruOid ");
				query.setParameter("dibsTuruOid", inSP.getAsString("DT_OBJID"));
				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.TM538_errorCode, "DibsTürü tanımlı olmalıdır.");
				}
				else {
					query = session.createQuery("select st from SecType st " +
							"where st.objid = :secTypeOid ");
					query.setParameter("secTypeOid", inSP.getAsString("ST_OBJID"));
					it = query.iterate();
					if (!it.hasNext()) {
						throw new KSPException("Kıymet Türü tanımlı olmalıdır.");
					}
					else {
						DIBSSecTypeDibsTuruRels newDSTDTR = new DIBSSecTypeDibsTuruRels();
						newDSTDTR.setDibsTuruOid(inSP.getAsString("DT_OBJID"));
						newDSTDTR.setSecTypeOid(inSP.getAsString("ST_OBJID"));
						newDSTDTR.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(newDSTDTR);
						session.flush();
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
		return new SP();
	}

	public static SP process_DELETE_DIBS_TURU_KIYMET_TURU_RELS(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// DibsTürü KıymetTürü İlişkisi tanımlı olmamalıdır.
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select dstdtr from DIBSSecTypeDibsTuruRels dstdtr " +
					"where dstdtr.objid = :objid ");
			query.setParameter("objid", inSP.getAsString("DSTDTR_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM541_errorCode, "Tanımlanmak istenen DibsTürüKıymetTürüİlişkisi tanımlı olmalıdır.");
			}
			else {
				DIBSSecTypeDibsTuruRels deleteDSTDTR = (DIBSSecTypeDibsTuruRels) it.next();

				query = session.createQuery("select dd from DIBSDesc dd, Isin isn, SecType st " +
						"where isn.objid = dd.isinOid " +
						"and st.secTypeCode = isn.detClassCode " +
						"and dd.dibsTuru = :dibsTuruOid " +
						"and st.objid = :secTypeOid ");
				query.setParameter("dibsTuruOid", deleteDSTDTR.getDibsTuruOid());
				query.setParameter("secTypeOid", deleteDSTDTR.getSecTypeOid());
				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.TM542_errorCode, "Dibs Türü - Kiymet Türü baglantisina ait tanimli kiymet olmamalidir. ");
				}
				else {
					query = session.createQuery("select dg from DIBSGuncelleme dg, Isin isn, SecType st " +
							"where isn.objid = dg.isinOid " +
							"and st.secTypeCode = isn.detClassCode " +
							"and dg.durumKodu not in ( 'IP', 'DZ' ) " +
							"and dg.dibsTuru = :dibsTuruOid " +
							"and st.objid = :secTypeOid ");
					query.setParameter("dibsTuruOid", deleteDSTDTR.getDibsTuruOid());
					query.setParameter("secTypeOid", deleteDSTDTR.getSecTypeOid());
					it = query.iterate();
					if (it.hasNext()) {
						throw new KSPException(ErrorConstants.TM542_errorCode,
								"Dibs Türü - Kiymet Türü baglantisina ait tanimli kiymet olmamalidir. ");
					}
				}

				deleteDSTDTR.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(deleteDSTDTR);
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

	public static SP process_UPDATE_DIBS_TURU_KIYMET_TURU_RELS(SP inSP) throws KSPException {
		Session session = null;

		Iterator it = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select dstdtr from DIBSSecTypeDibsTuruRels dstdtr " +
					"where dstdtr.objid = :objid ");
			query.setParameter("objid", inSP.getAsString("DSTDTR_OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM541_errorCode, "Tanımlanmak istenen DibsTürüKıymetTürüİlişkisi tanımlı olmalıdır.");
			}
			else {
				DIBSSecTypeDibsTuruRels updateDSTDTR = (DIBSSecTypeDibsTuruRels) it.next();

				if (!updateDSTDTR.getDibsTuruOid().equals(inSP.getAsString("DT_OBJID")) ||
						!updateDSTDTR.getSecTypeOid().equals(inSP.getAsString("ST_OBJID"))) {
					query = session.createQuery("select dstdtr from DIBSSecTypeDibsTuruRels dstdtr " +
							"where dstdtr.dibsTuruOid = :dibsTuruOid " +
							"and dstdtr.secTypeOid = :secTypeOid ");
					query.setParameter("dibsTuruOid", inSP.getAsString("DT_OBJID"));
					query.setParameter("secTypeOid", inSP.getAsString("ST_OBJID"));
					it = query.iterate();
					if (it.hasNext()) {
						throw new KSPException(ErrorConstants.TM540_errorCode, "Tanımlanmak istenen DibsTürüKıymetTürüİlişkisi tanımlı olmamalıdır.");
					}
					else {
						query = session.createQuery("select dt from DIBSTuru dt " +
								"where dt.objid = :dibsTuruOid ");
						query.setParameter("dibsTuruOid", inSP.getAsString("DT_OBJID"));
						it = query.iterate();
						if (!it.hasNext()) {
							throw new KSPException(ErrorConstants.TM538_errorCode, "DibsTürü tanımlı olmalıdır.");
						}
						else {
							query = session.createQuery("select st from SecType st " +
									"where st.objid = :secTypeOid ");
							query.setParameter("secTypeOid", inSP.getAsString("ST_OBJID"));
							it = query.iterate();
							if (!it.hasNext()) {
								throw new KSPException("Kıymet Türü tanımlı olmalıdır.");
							}
							else {
								query = session.createQuery("select dd from DIBSDesc dd, Isin isn, SecType st " +
										"where isn.objid = dd.isinOid " +
										"and st.secTypeCode = isn.detClassCode " +
										"and dd.dibsTuru = :dibsTuruOid " +
										"and st.objid = :secTypeOid ");
								query.setParameter("dibsTuruOid", updateDSTDTR.getDibsTuruOid());
								query.setParameter("secTypeOid", updateDSTDTR.getSecTypeOid());
								it = query.iterate();
								if (it.hasNext()) {
									throw new KSPException(ErrorConstants.TM542_errorCode,
											"Dibs Türü - Kiymet Türü baglantisina ait tanimli kiymet olmamalidir. ");
								}
								else {
									query = session.createQuery("select dg from DIBSGuncelleme dg, Isin isn, SecType st " +
											"where isn.objid = dg.isinOid " +
											"and st.secTypeCode = isn.detClassCode " +
											"and dg.durumKodu not in ( 'IP', 'DZ' ) " +
											"and dg.dibsTuru = :dibsTuruOid " +
											"and st.objid = :secTypeOid ");
									query.setParameter("dibsTuruOid", updateDSTDTR.getDibsTuruOid());
									query.setParameter("secTypeOid", updateDSTDTR.getSecTypeOid());
									it = query.iterate();
									if (it.hasNext()) {
										throw new KSPException(ErrorConstants.TM542_errorCode,
												"Dibs Türü - Kiymet Türü baglantisina ait tanimli kiymet olmamalidir. ");
									}
								}

								updateDSTDTR.setDibsTuruOid(inSP.getAsString("DT_OBJID"));
								updateDSTDTR.setSecTypeOid(inSP.getAsString("ST_OBJID"));
								updateDSTDTR.setRecordStatus(KSPConstants.STATUS_ACTIVE);
								session.save(updateDSTDTR);
								session.flush();
							}
						}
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
		return new SP();
	}
}
