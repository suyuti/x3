package tr.com.mkk.ksp.income;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptAcc;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccEntry;

/**
 * Gelirden Bağışık Hesap Tanımlama Ekranı
 * 
 * @author ergül
 */
public class GE18 {
	public final static String PURPOSE_NEW = "SAVE_INCOME_MBR_ACCOUNT";
	public final static String PURPOSE_DELETE = "DELETE_INCOME_MBR_ACCOUNT";

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP saveMbrIncomeAcc(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		Iterator it = null;

		try {
			session = HibernateUtil.getSession();
			String mbrOid = "";

			SP mbrOidSP = IncomeUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("MBR_ID"), "");
			if (mbrOidSP.existsKey("MBR_OID"))
				mbrOid = mbrOidSP.getAsString("MBR_OID");

			String accNo = spIn.getAsString("ACC_NO");
			String incCodeOid = spIn.getAsString("INCOME_CODE");
			String csdAccIdOid = IncomeUtil.getcsdAccIdOid(mbrOid, accNo);

			if (IncomeUtil.isIncomeCodeExist(incCodeOid) == false)
				throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu tanımlı olmalıdır");

			if (csdAccIdOid == null || csdAccIdOid.equals(""))
				throw new KSPException(ErrorConstants.GE041_errorCode, "Gelirden Bağışık Üye kodu + Hesap No tanımlı olmalıdır.");

			if (IncomeUtil.isAccExemptEntryExist(csdAccIdOid, incCodeOid, IncomeConstants.OP_STAT_GR) == true)
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			String sql = "";
			if (incCodeOid.equals("0")) {
				sql = "select iea " +
						"from IncomeExemptAcc as iea " +
						"where iea.csdAccIdOid=:csdAccIdOid " +
						"and iea.incCodeOid is null ";
			}
			else {
				sql = "select iea " +
						"from IncomeExemptAcc as iea " +
						"where iea.incCodeOid=:incCodeOid " +
						"and iea.csdAccIdOid=:csdAccIdOid ";
			}
			Query<?> query = session.createQuery(sql);

			if (incCodeOid.equals("0")) {
				query.setParameter("csdAccIdOid", csdAccIdOid);
			}
			else {
				query.setParameter("incCodeOid", incCodeOid);
				query.setParameter("csdAccIdOid", csdAccIdOid);
			}

			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.GE042_errorCode, "Üye kodu + Muhasebe masraf merkezi kodu na ait sistemde kayıt olmamalıdır");
			}

			IncomeExemptAccEntry iea = new IncomeExemptAccEntry();
			iea.setCsdAccIdOid(csdAccIdOid);
			iea.setIncomeDef((IncomeDef) session.get(IncomeDef.class, incCodeOid));
			iea.setOpStat(IncomeConstants.OP_STAT_GR);
			iea.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			EntityUtil.saveOrUpdateEntity(iea);
			session.flush();
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static SP deleteMbrIncomeAcc(SP spIn) throws KSPException {

		SP spOut = new SP();
		Iterator it = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select iea from IncomeExemptAcc iea " + "where iea.objid = :objid ");
			query.setParameter("objid", spIn.getAsString("OID"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.GE043_errorCode, "Üye kodu + Muhasebe masraf merkezi kodu na ait sistemde kayıt olmalıdır");
			}
			else {
				IncomeExemptAcc iea = (IncomeExemptAcc) it.next();
				IncomeExemptAccEntry ieae = new IncomeExemptAccEntry();

				if (IncomeUtil.isAccExemptEntryExist(iea.getCsdAccIdOid(), iea.getIncCodeOid(), IncomeConstants.OP_STAT_SG) == true)
					throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

				ieae.setCsdAccIdOid(iea.getCsdAccIdOid());
				if (!iea.getIncCodeOid().equals("0"))
					ieae.setIncomeDef((IncomeDef) session.get(IncomeDef.class, iea.getIncCodeOid()));
				ieae.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				ieae.setOpStat(IncomeConstants.OP_STAT_SG);
				ieae.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				ieae.setIncExemptAccOid(iea.getObjid());
				session.save(ieae);
				session.flush();
				IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}
