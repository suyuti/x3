package tr.com.mkk.ksp.income;

import org.hibernate.Session;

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
import tr.com.mkk.ksp.income.orm.IncomeExemptAccClassEntry;

/**
 * Gelirden Bağışık Hesap Sınıfları Tanımlama
 * 
 * @author toner
 *
 */
public class GE14 {
	public final static String PURPOSE_NEW = "NEW_INCOME_EXEMPT_ACC_CLASS";
	public final static String PURPOSE_DELETE = "DELETE_INCOME_EXEMPT_ACC_CLASS";

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP saveIncomeExemptAccClass(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			String incomeDefOid = spIn.getAsString("INCOME_DEF_OID");
			String accClassOid = IncomeUtil.getAccClassOid(spIn.getAsString("ACC_CLASS"));

			if (IncomeUtil.isIncomeDefExist(incomeDefOid) == false)
				throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır");

			if (IncomeUtil.isAccClassExist(accClassOid) == false)
				throw new KSPException(ErrorConstants.TM100_errorCode, "Gelirden bağışık hesap sınıfı HESAP SINIFLARI listesinde tanımlı olmalıdır");

			if (IncomeUtil.isAccClassExemptExist(accClassOid, incomeDefOid) == true)
				throw new KSPException(ErrorConstants.GE010_errorCode,
						"Gelir Türü Kodu+Gelirden Bağışık Hesap Sınıfı  sistemde GELİRDEN BAĞIŞIK HESAP SINIFLARI listesinde tanımlı olmamalıdır");

			if (IncomeUtil.isAccClassExemptEntryExist(accClassOid, incomeDefOid, IncomeConstants.OP_STAT_GR) == true)
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			session = HibernateUtil.getSession();
			IncomeExemptAccClassEntry ieac = new IncomeExemptAccClassEntry();
			ieac.setAccClassOid(IncomeUtil.getAccClassOid(spIn.getAsString("ACC_CLASS")));
			ieac.setIncomeDef((IncomeDef) session.get(IncomeDef.class, incomeDefOid));
			ieac.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ieac.setOpStat(IncomeConstants.OP_STAT_GR);
			ieac.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			EntityUtil.saveOrUpdateEntity(ieac);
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

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP deleteIncomeExemptAccClass(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			String incomeDefOid = spIn.getAsString("INCOME_DEF_OID");
			String accClassOid = IncomeUtil.getAccClassOid(spIn.getAsString("ACC_CLASS"));

			if (IncomeUtil.isAccClassExemptExist(accClassOid, incomeDefOid) == false)
				throw new KSPException(ErrorConstants.GE011_errorCode,
						"Gelir Türü Kodu+Gelirden Bağışık Hesap Sınıfı  sistemde GELİRDEN BAĞIŞIK HESAP SINIFLARI listesinde tanımlı olmalıdır");

			if (IncomeUtil.isAccClassExemptEntryExist(accClassOid, incomeDefOid, IncomeConstants.OP_STAT_SG) == true)
				throw new KSPException(ErrorConstants.GE070_errorCode, "GE070");

			session = HibernateUtil.getSession();

			IncomeExemptAccClassEntry ieac = new IncomeExemptAccClassEntry();
			ieac.setAccClassOid(IncomeUtil.getAccClassOid(spIn.getAsString("ACC_CLASS")));
			ieac.setIncomeDef((IncomeDef) session.get(IncomeDef.class, incomeDefOid));
			ieac.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			ieac.setOpStat(IncomeConstants.OP_STAT_SG);
			ieac.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			ieac.setIncExemptAccClassOid(spIn.getAsString("OID"));
			session.save(ieac);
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
}
