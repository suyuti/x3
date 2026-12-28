package tr.com.mkk.ksp.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.ksp.management.orm.QueryGroupContent;
import tr.com.mkk.ksp.management.orm.QueryGroupDef;

@Component(name = MksComponent.Management)
public class QueryDefEntryUpdate {

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_QUERY_DEF_ENTRY)
	public SP queryDefEntry(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String sqlRef = spin.existsKey("SQL_REF") ? spin.getAsString("SQL_REF") : "";
		String sqlName = spin.existsKey("SQL_NAME") ? spin.getAsString("SQL_NAME") : "";
		String sqlExpRes = spin.existsKey("SQL_EXPECTED_RESULT") ? spin.getAsString("SQL_EXPECTED_RESULT") : "";
		String sqlMsgType = spin.existsKey("SQL_MSG_TYPE") ? spin.getAsString("SQL_MSG_TYPE") : "";
		String sqlMsgFunc = spin.existsKey("SQL_MSG_FUNC") ? spin.getAsString("SQL_MSG_FUNC") : "";
		String sqlQuery = spin.existsKey("SQL_QUERY") ? spin.getAsString("SQL_QUERY") : "";

		/**
		 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata kodu
		 * = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
		 **/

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
			        "where qd.sqlRef = :sqlRef ");
			query.setParameter("sqlRef", sqlRef);
			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.MN06_errorCode, "Sorgu Referansı, Sorgu Tanımlama listesinde tanımlı olmamalıdır.");
			else {
				SP user = ManagementUtil.getDefinedUserOid(spin.getAsString("SENDER"));
				if (!user.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
					throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
				int columnCount = getColumnCount(sqlQuery);
				if (columnCount == -1 || columnCount > 20)
					throw new KSPException(ErrorConstants.MN07_errorCode, "Sorgu sonuç listesi max.20 kolon içerebilir. ");
				QueryDef qd = new QueryDef();
				qd.setSqlRef(sqlRef);
				qd.setSqlName(sqlName);
				qd.setExpectedResult(sqlExpRes);
				qd.setMsgTypeOid(ManagementUtil.getDefinedMsgTypeOid(sqlMsgType));
				qd.setMsgFunctionOid(ManagementUtil.getDefinedMsgFuncOid(sqlMsgFunc));
				qd.setSqlQuery(HibernateUtil.stringToClob(sqlQuery));
				qd.setDefDate(new MKKDateTime().getDateTime());
				qd.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				qd.setEntryMbrUsercodeOid(user.getAsString("USER_OID"));
				qd.setOpStat("GR");
				qd.setSqlStat("A");
				qd.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(qd);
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

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_QUERY_DEF_UPDATE)
	public SP queryDefUpdate(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String objid = spin.existsKey("QUERY_DEF_OID") ? spin.getAsString("QUERY_DEF_OID") : "";
		String sqlRef = spin.existsKey("SQL_REF") ? spin.getAsString("SQL_REF") : "";
		String sqlName = spin.existsKey("SQL_NAME") ? spin.getAsString("SQL_NAME") : "";
		String sqlExpRes = spin.existsKey("SQL_EXPECTED_RESULT") ? spin.getAsString("SQL_EXPECTED_RESULT") : "";
		String sqlMsgType = spin.existsKey("SQL_MSG_TYPE") ? spin.getAsString("SQL_MSG_TYPE") : "";
		String sqlMsgFunc = spin.existsKey("SQL_MSG_FUNC") ? spin.getAsString("SQL_MSG_FUNC") : "";
		String sqlQuery = spin.existsKey("SQL_QUERY") ? spin.getAsString("SQL_QUERY") : "";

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
				throw new KSPException(ErrorConstants.MN08_errorCode, "Sorgu Referansı, Sorgu Tanımlama listesinde tanımlı olmamalıdır.");
			else {
				QueryDef qd = (QueryDef) it.next();

				SP user = ManagementUtil.getDefinedUserOid(spin.getAsString("SENDER"));
				if (!user.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
					throw new KSPException(ErrorConstants.YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
				if (!qd.getOpStat().equals("GR") && !qd.getOpStat().equals("ON"))
					throw new KSPException(ErrorConstants.MN09_errorCode, "Kaydın Durum Kodu(Op_Stat)= “GR” veya “ON”  olmalıdır.");
				if (!qd.getSqlStat().equals("A"))
					throw new KSPException(ErrorConstants.MN10_errorCode, "Kaydın Sorgu Durumu(SQL_Stat)= “A” olmalıdır.");
				if (getColumnCount(sqlQuery) == -1 || getColumnCount(sqlQuery) > 20)
					throw new KSPException(ErrorConstants.MN07_errorCode, "Sorgu sonuç listesi max.20 kolon içerebilir. ");

				qd.setSqlStat("P");
				session.update(qd);

				QueryDef newDef = new QueryDef();
				newDef.setSqlRef(sqlRef);
				newDef.setSqlName(sqlName);
				newDef.setExpectedResult(sqlExpRes);
				newDef.setMsgTypeOid(ManagementUtil.getDefinedMsgTypeOid(sqlMsgType));
				newDef.setMsgFunctionOid(ManagementUtil.getDefinedMsgFuncOid(sqlMsgFunc));
				newDef.setSqlQuery(HibernateUtil.stringToClob(sqlQuery));
				newDef.setDefDate(new MKKDateTime().getDateTime());
				newDef.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				newDef.setEntryMbrUsercodeOid(user.getAsString("USER_OID"));
				newDef.setOpStat("GN");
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

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_CREATE_QUERY_GROUP_DEF)
	public SP createQueryGroupDef(SP spin) throws KSPException {
		try {
			String groupName = spin.getAsString("GROUP_NAME");
			Query<?> groupQuery = HibernateUtil.getSession().createQuery("select 1 from QueryGroupDef qgd where groupName = :groupName");
			groupQuery.setParameter("groupName", groupName);
			if(groupQuery.iterate().hasNext())
				throw new KSPException(ErrorConstants.MN21_errorCode, "Sistemde belirtilen grup ismi ile kayıt olmamalıdır.");
			
			QueryGroupDef newGroup = new QueryGroupDef();
			newGroup.setGroupName(groupName);
			newGroup.setGroupDesc(spin.getAsString("GROUP_DESC"));

			Session session = HibernateUtil.getSession();
			session.save(newGroup);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_ADD_QUERY_GROUP_CONTENT)
	public SP addQueryGroupContent(SP spin) throws KSPException {
		try {
			String sqlRef = spin.getAsString("SQL_REF");
			String queryGroupDefOid = spin.getAsString("GROUP_DEF_OID");
			
			Query<?> groupQuery = HibernateUtil.getSession().createQuery("select 1 from QueryGroupContent qgd where queryGroupDefOid = :queryGroupDefOid and sqlRef = :sqlRef");
			groupQuery.setParameter("queryGroupDefOid", queryGroupDefOid);
			groupQuery.setParameter("sqlRef", sqlRef);
			if(groupQuery.iterate().hasNext())
				throw new KSPException(ErrorConstants.MN22_errorCode, "Bu sorgu daha önce eklenmiştir.");
			
			Session session = HibernateUtil.getSession();
			
			QueryGroupContent newGroupContent = new QueryGroupContent();
			newGroupContent.setSqlRef(sqlRef);
			newGroupContent.setQueryGroupDefOid(queryGroupDefOid);
			newGroupContent.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			
			session.save(newGroupContent);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_DELETE_QUERY_GROUP_CONTENT)
	public SP deleteQueryGroupContent(SP spin) throws KSPException {
		try {
			if(spin.existsAndNotBlank("GROUP_CONTENT_OID")) {
				Session session = HibernateUtil.getSession();
				
				QueryGroupContent deletedContent = session.get(QueryGroupContent.class, spin.getAsString("GROUP_CONTENT_OID"));
				deletedContent.setRecordStatus(KSPConstants.STATUS_DELETED);

				session.update(deletedContent);
				session.flush();	
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static final int getColumnCount(String sql) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sql);
			result = pstmt.executeQuery();
			return result.getMetaData().getColumnCount();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return -1;
	}
}