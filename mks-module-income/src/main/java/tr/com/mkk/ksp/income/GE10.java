/*
 * Created on Jul 22, 2004
 *
 */
package tr.com.mkk.ksp.income;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeDefEntry;
import tr.com.mkk.ksp.income.orm.StockService;

/**
 * Gelirlerin Tanımlanması
 * 
 * @author toner
 */
public class GE10 {

	/**
	 * input: COEFF, TYPE, DAMGA_VERGISI, SEC_TYPE, STOPAJ, ACC_PERIOD,
	 * SENDER_MEMBER, SENDER_REFERENCE input: MBR_TYPE, INCOME_SEGMENT,
	 * INCOME_TYPE, MESSAGE_OID, RECEIVED_DATE, XML, SENDER, ID_TYPE input:
	 * ACC_NO, INCOME_EXP, BSMV, PREPARATION_DATE, PURPOSE, MESSAGE_ID, VERSION,
	 * INCOME_CODE, SIGN input: ORDER_INDEX, ACC_DATE, RECEIVER, MBR_CLASS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP saveIncomeDef(SP spIn) throws KSPException {

		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String incomeCode = spIn.getAsString("INCOME_CODE");

			Query<?> queryIde = session.createQuery("select ide from IncomeDefEntry ide where ide.opStat =:opStat "
					+ "and ide.entryMsgIdOid is not null "
					+ "and ide.incomeCode =:incomeCode ");
			queryIde.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
			queryIde.setParameter("incomeCode", incomeCode);
			Iterator it = queryIde.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.GE064_errorCode, "Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır.");
			HibernateUtil.closeIterator(it);

			Query<?> queryId = session.createQuery("select id from IncomeDef id where id.incomeCode =:incomeCode ");
			queryId.setParameter("incomeCode", incomeCode);
			Iterator itId = queryId.iterate();
			if (itId.hasNext())
				throw new KSPException(ErrorConstants.GE066_errorCode, "Aynı kayda ait onay durumunda kayıt olmamalıdır.");

			String incomeSegmentOid = spIn.getAsString("INCOME_SEGMENT");
			Query<?> query = session.createQuery("select incSgmnt from IncomeSegment as incSgmnt where incSgmnt.objid=:incomeSegmentOid");
			query.setParameter("incomeSegmentOid", incomeSegmentOid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.GE003_errorCode, "Dilim kodu Gelir Dilim Kodları listesinde tanımlı olmalıdır");
			HibernateUtil.closeIterator(it);

			String mbrClassOid = IncomeUtil.getMbrClassOid(spIn.getAsString("MBR_CLASS"));
			if (mbrClassOid.equals(""))
				throw new KSPException(ErrorConstants.U014_errorCode, "Üye tür kodu ve üye tip kodu tanımlı olmalıdır");

			String mbrTypeOid = IncomeUtil.getMbrTypeOid(spIn.getAsString("MBR_TYPE"));
			if (mbrTypeOid.equals(""))
				throw new KSPException(ErrorConstants.U014_errorCode, "Üye tür kodu ve üye tip kodu tanımlı olmalıdır");

			String accPeriod = spIn.getAsString("ACC_PERIOD");
			String accDateStr = spIn.getAsString("ACC_DATE");
			if (accPeriod.equals(KSPConstants.BIR_DEFALIK)) {
				MKKDateTime today = new MKKDateTime(true);
				MKKDateTime accDate = new MKKDateTime(accDateStr);
				if (MKKDateTimeUtil.isBeforeDate(accDate, today))
					throw new KSPException(
							ErrorConstants.GE005_errorCode,
							"Hesaplama Dönemi Bir defalık ise hesaplama tarihi girilmiş ve bugünden küçük olmamalıdır.");
			}
			else
				accDateStr = "";

			IncomeDefEntry incomeDefEntry = new IncomeDefEntry();
			incomeDefEntry.setIncomeCode(incomeCode);
			incomeDefEntry.setIncomeDesc(spIn.getAsString("INCOME_EXP"));
			incomeDefEntry.setIncomeTypeOid(spIn.getAsString("INCOME_TYPE"));
			incomeDefEntry.setMbrClassOid(IncomeUtil.getMbrClassOid(spIn.getAsString("MBR_CLASS")));
			incomeDefEntry.setMbrTypeOid(IncomeUtil.getMbrTypeOid(spIn.getAsString("MBR_TYPE")));
			incomeDefEntry.setSecClassCode(spIn.getAsString("SEC_TYPE"));
			incomeDefEntry.setGercekTuzel(spIn.getAsString("ID_TYPE"));
			incomeDefEntry.setCalcPeriod(accPeriod);
			if (accDateStr.equals(""))
				incomeDefEntry.setCalcDate(null);
			else
				incomeDefEntry.setCalcDate(accDateStr);
			incomeDefEntry.setIncomeSegOid(spIn.getAsString("INCOME_SEGMENT"));
			incomeDefEntry.setBsmv(spIn.getAsString("BSMV"));
			incomeDefEntry.setStopaj(spIn.getAsString("STOPAJ"));
			incomeDefEntry.setDamgaVergisi(spIn.getAsString("DAMGA_VERGISI"));
			incomeDefEntry.setIsCalculated("0");
			incomeDefEntry.setTaliAccNo(spIn.getAsString("TALI_ACC_NO"));
			incomeDefEntry.setDetailAccNo(spIn.getAsString("DETAIL_ACC_NO"));
			incomeDefEntry.setPersAccNo(spIn.getAsString("PERS_ACC_NO"));
			incomeDefEntry.setIncAccDesc(spIn.getAsString("INC_ACC_DESC"));
			incomeDefEntry.setIncSubType(spIn.getAsString("INC_SUB_TYPE"));
			incomeDefEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			incomeDefEntry.setOpenCloseFlag(spIn.getAsString("OPEN_CLOSE_FLAG"));
			incomeDefEntry.setSecKind(spIn.getAsString("SEC_KIND"));
			incomeDefEntry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			incomeDefEntry.setStockService(session.get(StockService.class, spIn.getAsString("STOCK_SERVICE_OID")));
			incomeDefEntry.setOpStat(KSPConstants.OP_STAT_GIRIS);
			session.save(incomeDefEntry);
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
	 * input: COEFF, TYPE, DAMGA_VERGISI, SEC_TYPE, STOPAJ, ACC_PERIOD,
	 * SENDER_MEMBER, SENDER_REFERENCE, MBR_TYPE input: INCOME_TYPE,
	 * INCOME_SEGMENT, MESSAGE_OID, RECEIVED_DATE, XML, SENDER, OPEN_CLOSE_FLAG,
	 * ID_TYPE, ACC_NO input: INCOME_EXP, BSMV, PURPOSE, PREPARATION_DATE,
	 * MESSAGE_ID, VERSION, INCOME_CODE, SIGN, ORDER_INDEX, input: OID,
	 * ACC_DATE, RECEIVER, MBR_CLASS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP updateIncomeDef(SP spIn) throws KSPException {

		SP spOut = new SP();

		String incomeOid = spIn.get("OID").toString();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeDef incomeDef = session.get(IncomeDef.class, incomeOid);

			Query<?> queryIde = session.createQuery("select ide from IncomeDefEntry ide "
					+ "where ide.opStat in (:opStat1, :opStat2) "
					+ "and ide.incomeCode =:incomeCode ");
			queryIde.setParameter("opStat1", KSPConstants.OP_STAT_SILME);
			queryIde.setParameter("opStat2", KSPConstants.OP_STAT_GUNCELLEME);
			queryIde.setParameter("incomeCode", incomeDef.getIncomeCode());
			Iterator itIde = queryIde.iterate();
			if (itIde.hasNext())
				throw new KSPException(ErrorConstants.GE064_errorCode, "Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır.");

			String incomeSegmentOid = spIn.getAsString("INCOME_SEGMENT");
			Query<?> query = session.createQuery("select incSgmnt from IncomeSegment as incSgmnt where incSgmnt.objid=:incomeSegmentOid");
			query.setParameter("incomeSegmentOid", incomeSegmentOid);
			Iterator it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.GE003_errorCode, "Dilim kodu Gelir Dilim Kodları listesinde tanımlı olmalıdır");
			HibernateUtil.closeIterator(it);

			String mbrClassOid = IncomeUtil.getMbrClassOid(spIn.getAsString("MBR_CLASS"));
			if (mbrClassOid.equals(""))
				throw new KSPException(ErrorConstants.U014_errorCode, "Üye tür kodu ve üye tip kodu tanımlı olmalıdır");

			String mbrTypeOid = IncomeUtil.getMbrTypeOid(spIn.getAsString("MBR_TYPE"));
			if (mbrTypeOid.equals(""))
				throw new KSPException(ErrorConstants.U014_errorCode, "Üye tür kodu ve üye tip kodu tanımlı olmalıdır");

			String accPeriod = spIn.getAsString("ACC_PERIOD");
			String accDateStr = spIn.getAsString("ACC_DATE");
			if (accPeriod.equals(KSPConstants.BIR_DEFALIK)) {
				MKKDateTime today = new MKKDateTime(true);
				MKKDateTime accDate = new MKKDateTime(accDateStr);
				if (MKKDateTimeUtil.isBeforeDate(accDate, today))
					throw new KSPException(ErrorConstants.GE005_errorCode,
							"Hesaplama Dönemi Bir defalık ise hesaplama tarihi girilmiş ve bugünden küçük olmamalıdır.");
			}
			else
				accDateStr = "";

			String incomeCode = spIn.getAsString("INCOME_CODE");
			query = session.createQuery("select id from IncomeDef as id where id.incomeCode=:incomeCode and id.objid<>:objid");
			query.setParameter("incomeCode", incomeCode);
			query.setParameter("objid", incomeDef.getObjid());
			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.GE026_errorCode,
						"Gelir kodu daha önceden tanımlanmış olmalı ve yeni gelir kodu baska bir gelir tanimi icin kullanilmamış olmalıdır");
			HibernateUtil.closeIterator(it);

			query = session.createQuery("select id from IncomeDef as id where id.incomeCode=:incomeCode ");
			query.setParameter("incomeCode", incomeCode);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.GE067_errorCode, "Kayıt aktif durumunda olmalıdır.");
			HibernateUtil.closeIterator(it);

			IncomeDefEntry incomeDefEntry = new IncomeDefEntry();
			incomeDefEntry.setIncomeCode(incomeCode);
			incomeDefEntry.setIncomeDesc(spIn.getAsString("INCOME_EXP"));
			incomeDefEntry.setIncomeTypeOid(spIn.getAsString("INCOME_TYPE"));
			incomeDefEntry.setMbrClassOid(IncomeUtil.getMbrClassOid(spIn.getAsString("MBR_CLASS")));
			incomeDefEntry.setMbrTypeOid(IncomeUtil.getMbrTypeOid(spIn.getAsString("MBR_TYPE")));
			incomeDefEntry.setSecClassCode(spIn.getAsString("SEC_TYPE"));
			incomeDefEntry.setGercekTuzel(spIn.getAsString("ID_TYPE"));
			incomeDefEntry.setCalcPeriod(accPeriod);
			incomeDefEntry.setIsCalculated("0");
			if (accDateStr.equals(""))
				incomeDefEntry.setCalcDate(null);
			else
				incomeDefEntry.setCalcDate(accDateStr);
			incomeDefEntry.setIncomeSegOid(spIn.getAsString("INCOME_SEGMENT"));
			incomeDefEntry.setBsmv(spIn.getAsString("BSMV"));
			incomeDefEntry.setStopaj(spIn.getAsString("STOPAJ"));
			incomeDefEntry.setDamgaVergisi(spIn.getAsString("DAMGA_VERGISI"));
			incomeDefEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			incomeDefEntry.setOpenCloseFlag(spIn.getAsString("OPEN_CLOSE_FLAG"));
			incomeDefEntry.setTaliAccNo(spIn.getAsString("TALI_ACC_NO"));
			incomeDefEntry.setDetailAccNo(spIn.getAsString("DETAIL_ACC_NO"));
			incomeDefEntry.setPersAccNo(spIn.getAsString("PERS_ACC_NO"));
			incomeDefEntry.setIncAccDesc(spIn.getAsString("INC_ACC_DESC"));
			incomeDefEntry.setIncSubType(spIn.getAsString("INC_SUB_TYPE"));
			incomeDefEntry.setSecKind(spIn.getAsString("SEC_KIND"));
			incomeDefEntry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			incomeDefEntry.setIncomeDefOid(incomeOid);
			incomeDefEntry.setStockService(session.get(StockService.class, spIn.getAsString("STOCK_SERVICE_OID")));
			incomeDefEntry.setOpStat(KSPConstants.OP_STAT_GUNCELLEME);
			session.save(incomeDefEntry);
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
	 * input: TYPE, PREPARATION_DATE, PURPOSE, MESSAGE_ID, SENDER_MEMBER,
	 * VERSION, SENDER_REFERENCE, SIGN, MESSAGE_OID input: RECEIVED_DATE, XML,
	 * ORDER_INDEX, OID, SENDER, RECEIVER
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP deleteIncomeDef(SP spIn) throws KSPException {
		SP spOut = new SP();

		String incomeOid = spIn.get("OID").toString();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeDef incomeDef = session.get(IncomeDef.class, incomeOid);
			String incomeCode = incomeDef.getIncomeCode();

			Query<?> queryIde = session.createQuery("select ide from IncomeDefEntry ide "
					+ "where ide.opStat in (:opStat1, :opStat2, :opStat3) "
					+ "and ide.entryMsgIdOid is not null "
					+ "and ide.incomeCode =:incomeCode ");
			queryIde.setParameter("opStat1", KSPConstants.OP_STAT_GIRIS);
			queryIde.setParameter("opStat2", KSPConstants.OP_STAT_SILME);
			queryIde.setParameter("opStat3", KSPConstants.OP_STAT_GUNCELLEME);
			queryIde.setParameter("incomeCode", incomeCode);
			Iterator itIde = queryIde.iterate();
			if (itIde.hasNext())
				throw new KSPException(ErrorConstants.GE064_errorCode, "Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır.");

			Query<?> query = session.createQuery("select iac from IncomeAccountCalc as iac where iac.incomeDefOid=:incomeDefOid");
			query.setParameter("incomeDefOid", incomeOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.GE023_errorCode,
						"GELİR KODU kullanılarak tanımlanmış bağışık kurum,hesap,kıymet bulunmamalı; herhangi bir gelir hesabı yapılmamış olmalıdır.");
			HibernateUtil.closeIterator(it);

			query = session.createQuery("select ie from IncomeExemptAccClass as ie where ie.incomeDefOid=:incomeDefOid");
			query.setParameter("incomeDefOid", incomeOid);
			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.GE023_errorCode,
						"GELİR KODU kullanılarak tanımlanmış bağışık kurum,hesap,kıymet bulunmamalı; herhangi bir gelir hesabı yapılmamış olmalıdır.");
			HibernateUtil.closeIterator(it);

			query = session.createQuery("select ie from IncomeExemptIsinMic as ie where ie.incomeDefOid=:incomeDefOid");
			query.setParameter("incomeDefOid", incomeOid);
			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.GE023_errorCode,
						"GELİR KODU kullanılarak tanımlanmış bağışık kurum,hesap,kıymet bulunmamalı; herhangi bir gelir hesabı yapılmamış olmalıdır.");
			HibernateUtil.closeIterator(it);

			query = session.createQuery("select ie from IncomeExemptMember as ie where ie.incomeDefOid=:incomeDefOid");
			query.setParameter("incomeDefOid", incomeOid);
			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.GE023_errorCode,
						"GELİR KODU kullanılarak tanımlanmış bağışık kurum,hesap,kıymet bulunmamalı; herhangi bir gelir hesabı yapılmamış olmalıdır.");
			HibernateUtil.closeIterator(it);

			query = session.createQuery("select id from IncomeDef as id where id.incomeCode=:incomeCode ");
			query.setParameter("incomeCode", incomeCode);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.GE067_errorCode, "Kayıt aktif durumunda olmalıdır.");
			HibernateUtil.closeIterator(it);

			IncomeDefEntry incomeDefEntry = new IncomeDefEntry();
			incomeDefEntry.setIncomeCode(incomeDef.getIncomeCode());
			incomeDefEntry.setIncomeDesc(incomeDef.getIncomeDesc());
			incomeDefEntry.setIncomeTypeOid(incomeDef.getIncomeTypeOid());
			incomeDefEntry.setMbrClassOid(incomeDef.getMbrClassOid());
			incomeDefEntry.setMbrTypeOid(incomeDef.getMbrTypeOid());
			incomeDefEntry.setSecClassCode(incomeDef.getSecClassCode());
			incomeDefEntry.setGercekTuzel(incomeDef.getGercekTuzel());
			incomeDefEntry.setCalcPeriod(incomeDef.getCalcPeriod());
			incomeDefEntry.setCalcDate(incomeDef.getCalcDate());
			incomeDefEntry.setIncomeSegOid(incomeDef.getIncomeSegOid());
			incomeDefEntry.setBsmv(incomeDef.getBsmv());
			incomeDefEntry.setStopaj(incomeDef.getStopaj());
			incomeDefEntry.setDamgaVergisi(incomeDef.getDamgaVergisi());
			incomeDefEntry.setIsCalculated(incomeDef.getIsCalculated());
			incomeDefEntry.setTaliAccNo(incomeDef.getTaliAccNo());
			incomeDefEntry.setDetailAccNo(incomeDef.getDetailAccNo());
			incomeDefEntry.setPersAccNo(incomeDef.getPersAccNo());
			incomeDefEntry.setIncAccDesc(incomeDef.getIncAccDesc());
			incomeDefEntry.setIncSubType(incomeDef.getIncSubType());
			incomeDefEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			incomeDefEntry.setOpenCloseFlag(incomeDef.getOpenCloseFlag());
			incomeDefEntry.setSecKind(incomeDef.getSecKind());
			incomeDefEntry.setIncomeDefOid(incomeOid);
			incomeDefEntry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			incomeDefEntry.setStockService(session.get(StockService.class, spIn.getAsString("STOCK_SERVICE_OID")));
			incomeDefEntry.setOpStat(KSPConstants.OP_STAT_SILME);
			session.save(incomeDefEntry);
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
