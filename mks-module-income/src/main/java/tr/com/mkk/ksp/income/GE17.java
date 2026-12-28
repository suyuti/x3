package tr.com.mkk.ksp.income;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptSecType;
import tr.com.mkk.ksp.income.orm.IncomeExemptSecTypeEntry;

@Component(name = MksComponent.Income)
public class GE17 {

	/**
	 * Gelir - talimat kodu bağlantısı ekler.
	 * 
	 * @servicename SERVICE_INCOME_ADD_INCOMEDEF_INSTCODE_RELATION
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_ADD_INCOMEDEF_SEC_TYPE)
	public SP insertIncomeDefSecType(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;
		String isinMicOid = "";
		IncomeDef id = null;
		try {
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);
			isinMicOid = inSP.getAsString("ISIN_MIC_OID");
			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			}

			session = HibernateUtil.getSession();
			id = session.get(IncomeDef.class, inSP.getAsString("INCOME_CODE"));
			if (null == id) {
				throw new KSPException(ErrorConstants.GE002_errorCode, "Tanımlanmak istenen Gelir Kodu tanımlı olmalıdır.");
			}

			String micCode = IncomeUtil.getMicFromIsinMicOid(isinMicOid);
			if (IncomeUtil.isMicExist(micCode) == false)
				throw new KSPException(ErrorConstants.H048_errorCode, "Gelirden Bağışık Kıymetin MIC Kodu MICS listesinde tanımlı olmalıdır", new String[] { micCode });

			String isinCode = IncomeUtil.getIsinFromIsinMicOid(isinMicOid);
			if (!IncomeUtil.isIsinExist(isinCode))
				throw new KSPException(ErrorConstants.H049_errorCode, "Gelirden Bağışık Kıymetin ISIN Kodu ISIN listesinde tanımlı olmalıdır", new String[] { isinCode });
			SP control = new SP();
			control.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
			control.put("SEC_CODE", inSP.getAsString("SEC_TYPE"));
			control = ServiceExecuter.execute(control);

			Query q = session.createQuery(
					"select i from IncomeExemptSecTypeEntry i where i.incomeDefOid =:incomeDefOid and i.opStat in(:opStat,:opStat1) "
							+ " and i.isinMicOid = :isinMicOid and i.secTypeOid = :secTypeOid ");
			q.setParameter("incomeDefOid", id.getObjid());
			q.setParameter("secTypeOid", control.getAsString("SEC_TYPE_OID"));
			q.setParameter("isinMicOid", inSP.getAsString("ISIN_MIC_OID"));
			q.setParameter("opStat", KSPConstants.OP_STAT_SILME_GIRIS);
			q.setParameter("opStat1", KSPConstants.OP_STAT_GIRIS);

			it = q.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.GE51_errorCode, "Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır.");
			}
			Query qr = session.createQuery(
					"select i from IncomeExemptSecType i where i.incomeDefOid =:incomeDefOid  and i.isinMicOid = :isinMicOid ");
			qr.setParameter("incomeDefOid", id.getObjid());
			qr.setParameter("isinMicOid", inSP.getAsString("ISIN_MIC_OID"));
			it = qr.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.GE50_errorCode);
			}
			IncomeExemptSecTypeEntry entry = new IncomeExemptSecTypeEntry();
			entry.setIncomeDefOid(id.getObjid());
			entry.setIncExpSecTypeOid("");
			entry.setIsinMicOid(inSP.getAsString("ISIN_MIC_OID"));
			entry.setSecTypeOid(control.getAsString("SEC_TYPE_OID"));
			entry.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
			entry.setOpStat(KSPConstants.OP_STAT_GIRIS);
			session.save(entry);
			session.flush();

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
	 * Gelir - isin kodu bağlantısı siler.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_DELETE_INCOMEDEF_SEC_TYPE)
	public SP deleteIncomeDefSecType(SP spIn) throws KSPException {
		Session session = null;

		Iterator it = null;

		try {
			session = HibernateUtil.getSession();

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			}

			Query<?> query = session.createQuery(
					"select i from IncomeExemptSecTypeEntry i where i.incExpSecTypeOid =:incExpSecTypeOid and i.opStat =:opStat ");
			query.setParameter("incExpSecTypeOid", spIn.getAsString("OBJID"));
			query.setParameter("opStat", KSPConstants.OP_STAT_SILME_GIRIS);

			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.GE51_errorCode, "Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır.");
			}

			IncomeExemptSecType secType = null;
			Query q = session.createQuery("select i from IncomeExemptSecType i where i.objid =:objid ");
			q.setParameter("objid", spIn.getAsString("OBJID"));
			it = null;
			it = q.iterate();

			if (it.hasNext()) {
				secType = (IncomeExemptSecType) it.next();
			}
			else {
				throw new KSPException(ErrorConstants.GE046_errorCode, "Kayıt tanımlı olmalıdır.");
			}

			IncomeExemptSecTypeEntry delEntry = new IncomeExemptSecTypeEntry();
			delEntry.setIncExpSecTypeOid(secType.getObjid());
			delEntry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			delEntry.setOpStat(KSPConstants.OP_STAT_SILME_GIRIS);
			delEntry.setIsinMicOid(secType.getIsinMicOid());
			delEntry.setIncomeDefOid(secType.getIncomeDefOid());
			delEntry.setSecTypeOid(secType.getSecTypeOid());
			session.save(delEntry);
			session.flush();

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
	 * Gelir - talimat kodu bağlantısı ekler.
	 * 
	 * @servicename SERVICE_INCOME_ADD_INCOMEDEF_INSTCODE_RELATION
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_APPROVE_INCOMEDEF_SEC_TYPE)
	public SP approveIncomeDefSecType(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;
		IncomeDef id = null;
		try {
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			}

			session = HibernateUtil.getSession();
			IncomeExemptSecTypeEntry entry = session.get(IncomeExemptSecTypeEntry.class, inSP.getAsString("OBJID"));
			id = session.get(IncomeDef.class, entry.getIncomeDefOid());

			if (null == id)
				throw new KSPException(ErrorConstants.GE002_errorCode, "Tanımlanmak istenen Gelir Kodu tanımlı olmalıdır.");

			String micCode = IncomeUtil.getMicFromIsinMicOid(entry.getIsinMicOid());
			if (IncomeUtil.isMicExist(micCode) == false)
				throw new KSPException(ErrorConstants.H048_errorCode, "Gelirden Bağışık Kıymetin MIC Kodu MICS listesinde tanımlı olmalıdır", new String[] { micCode });

			String isinCode = IncomeUtil.getIsinFromIsinMicOid(entry.getIsinMicOid());
			if (!IncomeUtil.isIsinExist(isinCode))
				throw new KSPException(ErrorConstants.H049_errorCode, "Gelirden Bağışık Kıymetin ISIN Kodu ISIN listesinde tanımlı olmalıdır", new String[] { isinCode });

			Query qr = session.createQuery(
					"select i from IncomeExemptSecType i where i.incomeDefOid =:incomeDefOid  and i.isinMicOid = :isinMicOid ");
			qr.setParameter("incomeDefOid", id.getObjid());
			qr.setParameter("isinMicOid", entry.getIsinMicOid());
			it = qr.iterate();

			if (StringUtils.equals(inSP.getAsString("PROCESS_TYPE"), KSPConstants.OP_STAT_GIRIS)) {
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.GE50_errorCode);
				}
				IncomeExemptSecType ieSecType = new IncomeExemptSecType();
				ieSecType.setIsinMicOid(entry.getIsinMicOid());
				ieSecType.setSecTypeOid(entry.getSecTypeOid());
				ieSecType.setIncomeDefOid(entry.getIncomeDefOid());
				ieSecType.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				session.save(ieSecType);

				entry.setIncExpSecTypeOid(ieSecType.getObjid());
				entry.setOpStat(KSPConstants.OP_STAT_ONAY);
			}
			else {
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.GE50_errorCode);
				}
				IncomeExemptSecType secType = session.get(IncomeExemptSecType.class, entry.getIncExpSecTypeOid());
				secType.setRecordStatus(KSPConstants.STATUS_DELETED);
				secType.setOpDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				session.update(secType);
				entry.setOpStat(KSPConstants.OP_STAT_SILME_ONAY);
			}

			entry.setApproveMsgIdOid(inSP.getAsString("MESSAGE_OID"));
			session.update(entry);
			session.flush();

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
	 * Gelir - isin kodu bağlantısı siler.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_CANCEL_INCOMEDEF_SEC_TYPE)
	public SP cancelIncomeDefSecType(SP spIn) throws KSPException {
		Session session = null;
		IncomeExemptSecTypeEntry entry = null;
		try {
			session = HibernateUtil.getSession();

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin işlemi yapmaya yetkisi yoktur");
			}

			entry = session.get(IncomeExemptSecTypeEntry.class, spIn.getAsString("OBJID"));

			if (null == entry) {
				throw new KSPException(ErrorConstants.GE046_errorCode, "Kayıt tanımlı olmalıdır.");
			}

			entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			if (StringUtils.equals(spIn.getAsString("PROCESS_TYPE"), KSPConstants.OP_STAT_GIRIS))
				entry.setOpStat(KSPConstants.OP_STAT_ILK_GIRIS);
			else
				entry.setOpStat(KSPConstants.OP_STAT_SILME_IPTAL);

			session.update(entry);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

}