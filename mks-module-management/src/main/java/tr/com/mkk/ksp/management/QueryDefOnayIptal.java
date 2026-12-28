package tr.com.mkk.ksp.management;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.QueryDef;

@Component(name = MksComponent.Management)
public class QueryDefOnayIptal {

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_QUERY_DEF_APPROVE)
	public SP queryDefApprove(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("QUERY_DEF_OID") ? spin.getAsString("QUERY_DEF_OID") : "";

		SP privilage = new SP();
		privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		privilage.put("USER_CODE", spin.getAsString("SENDER"));
		privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
		privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
		privilage = ServiceExecuter.executeInNewTx(privilage);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti giriş yetkisi olmalıdır.");
		}

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select qd from QueryDef qd " +
					"where qd.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MN08_errorCode, "Sorgu Referansı, Sorgu Tanımlama listesinde tanımlı olmalıdır.");
			else {
				QueryDef qd = (QueryDef) it.next();

				SP user = ManagementUtil.getDefinedUserOid(spin.getAsString("SENDER"));
				if (!user.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
					throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
				if (!qd.getOpStat().equals("GR") && !qd.getOpStat().equals("GN"))
					throw new KSPException(ErrorConstants.MN11_errorCode, "Kaydın Durum Kodu(Op_Stat)= “GR” veya “GN”  olmalıdır.");
				if (!qd.getSqlStat().equals("A"))
					throw new KSPException(ErrorConstants.MN10_errorCode, "Kaydın Sorgu Durumu(SQL_Stat)= “A” olmalıdır.");

				qd.setSqlStat("P");
				session.update(qd);

				QueryDef newDef = new QueryDef();
				newDef.setSqlRef(qd.getSqlRef());
				newDef.setSqlName(qd.getSqlName());
				newDef.setExpectedResult(qd.getExpectedResult());
				newDef.setMsgTypeOid(qd.getMsgTypeOid());
				newDef.setMsgFunctionOid(qd.getMsgFunctionOid());
				newDef.setSqlQuery(qd.getSqlQuery());
				newDef.setDefDate(new MKKDateTime().getDateTime());
				newDef.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				newDef.setEntryMbrUsercodeOid(user.getAsString("USER_OID"));
				newDef.setOpStat("ON");
				newDef.setSqlStat("A");
				newDef.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newDef);

				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_QUERY_DEF_CANCEL)
	public SP queryDefCancel(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("QUERY_DEF_OID") ? spin.getAsString("QUERY_DEF_OID") : "";

		SP privilage = new SP();
		privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		privilage.put("USER_CODE", spin.getAsString("SENDER"));
		privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
		privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
		privilage = ServiceExecuter.executeInNewTx(privilage);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti giriş yetkisi olmalıdır.");
		}

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select qd from QueryDef qd " +
					"where qd.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.MN08_errorCode, "Sorgu Referansı, Sorgu Tanımlama listesinde tanımlı olmalıdır.");
			else {
				QueryDef qd = (QueryDef) it.next();

				SP user = ManagementUtil.getDefinedUserOid(spin.getAsString("SENDER"));
				if (!user.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
					throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
				if (!qd.getOpStat().equals("GR") && !qd.getOpStat().equals("GN") && !qd.getOpStat().equals("ON"))
					throw new KSPException(ErrorConstants.MN12_errorCode, "Kaydın Durum Kodu(Op_Stat)= “GR” veya “GN” veya “ON” olmalıdır.");
				if (!qd.getSqlStat().equals("A"))
					throw new KSPException(ErrorConstants.MN10_errorCode, "Kaydın Sorgu Durumu(SQL_Stat)= “A” olmalıdır.");

				qd.setSqlStat("P");
				session.update(qd);

				QueryDef newDef = new QueryDef();
				newDef.setSqlRef(qd.getSqlRef());
				newDef.setSqlName(qd.getSqlName());
				newDef.setExpectedResult(qd.getExpectedResult());
				newDef.setMsgTypeOid(qd.getMsgTypeOid());
				newDef.setMsgFunctionOid(qd.getMsgFunctionOid());
				newDef.setSqlQuery(qd.getSqlQuery());
				newDef.setDefDate(new MKKDateTime().getDateTime());
				newDef.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				newDef.setEntryMbrUsercodeOid(user.getAsString("USER_OID"));
				newDef.setOpStat("IP");
				newDef.setSqlStat("A");
				newDef.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newDef);

				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}
}