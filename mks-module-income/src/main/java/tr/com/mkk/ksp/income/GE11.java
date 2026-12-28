/*
 * Created on Jul 22, 2004
 *
 */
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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeDefEntry;

/**
 * @author scelik
 */
public class GE11 {

	/**
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP approveIncomeDef(SP spIn) throws KSPException {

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

		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String incDefEntryOid = spIn.getAsString("INCOME_DEF_ENTRY_OID");
			String incDefOid = spIn.getAsString("INCOME_DEF_OID");
			IncomeDefEntry incDefEntry = session.get(IncomeDefEntry.class, incDefEntryOid);
			String opStat = spIn.getAsString("OP_STAT");

			Query<?> queryIde = session.createQuery("select ide from IncomeDefEntry ide where ide.opStat in (:opStat1, :opStat2, :opStat3) "
					+ "and ide.entryMsgIdOid is not null "
					+ "and ide.incomeCode =:incomeCode ");
			queryIde.setParameter("opStat1", KSPConstants.OP_STAT_GIRIS);
			queryIde.setParameter("opStat2", KSPConstants.OP_STAT_GUNCELLEME);
			queryIde.setParameter("opStat3", KSPConstants.OP_STAT_SILME);
			queryIde.setParameter("incomeCode", spIn.getAsString("INCOME_CODE"));
			Iterator it = queryIde.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.GE065_errorCode, "Onaylanacak/iptal edilecek kayıt giriş durumunda olmalıdır.");
			HibernateUtil.closeIterator(it);

			if (opStat.equals(KSPConstants.OP_STAT_GIRIS)) {
				Query<?> query = session.createQuery("select id from IncomeDef as id where id.incomeCode=:incomeCode");
				query.setParameter("incomeCode", spIn.getAsString("INCOME_CODE"));
				it = query.iterate();
				if (it.hasNext())
					throw new KSPException(ErrorConstants.GE066_errorCode, "Aynı kriterlerde onay durumunda kayıt bulunmamalıdır.");
				HibernateUtil.closeIterator(it);
			}

			IncomeDef incomeDef = null;
			if (opStat.equals(KSPConstants.OP_STAT_GIRIS)) {
				incomeDef = new IncomeDef();
			}
			else {
				incomeDef = session.get(IncomeDef.class, incDefOid);
			}
			incomeDef.setIncomeCode(spIn.getAsString("INCOME_CODE"));
			incomeDef.setIncomeDesc(spIn.getAsString("INCOME_EXP"));
			incomeDef.setIncomeTypeOid(spIn.getAsString("INCOME_TYPE"));
			incomeDef.setMbrClassOid(incDefEntry.getMbrClassOid());
			incomeDef.setMbrTypeOid(incDefEntry.getMbrTypeOid());
			incomeDef.setSecClassCode(incDefEntry.getSecClassCode());
			incomeDef.setGercekTuzel(incDefEntry.getGercekTuzel());
			incomeDef.setCalcPeriod(incDefEntry.getCalcPeriod());
			incomeDef.setCalcDate(incDefEntry.getCalcDate());
			incomeDef.setIncomeSegOid(incDefEntry.getIncomeSegOid());
			incomeDef.setBsmv(incDefEntry.getBsmv());
			incomeDef.setStopaj(incDefEntry.getStopaj());
			incomeDef.setDamgaVergisi(incDefEntry.getDamgaVergisi());
			incomeDef.setIsCalculated(incDefEntry.getIsCalculated());
			incomeDef.setTaliAccNo(incDefEntry.getTaliAccNo());
			incomeDef.setDetailAccNo(incDefEntry.getDetailAccNo());
			incomeDef.setPersAccNo(incDefEntry.getPersAccNo());
			incomeDef.setIncAccDesc(incDefEntry.getIncAccDesc());
			incomeDef.setIncSubType(incDefEntry.getIncSubType());
			incomeDef.setOpenCloseFlag(incDefEntry.getOpenCloseFlag());
			incomeDef.setSecKind(incDefEntry.getSecKind());
			incomeDef.setStockServiceObjid(incDefEntry.getStockService());
			if (opStat.equals(KSPConstants.OP_STAT_GIRIS) || opStat.equals(KSPConstants.OP_STAT_GUNCELLEME)) {
				incomeDef.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			}
			else {
				incomeDef.setRecordStatus(KSPConstants.STATUS_DELETED);
			}
			
			EntityUtil.saveOrUpdateEntity(incomeDef);
			session.flush();

			incDefEntry.setAppCanMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			incDefEntry.setIncomeDefOid(incomeDef.getObjid());
			
			if (opStat.equals(KSPConstants.OP_STAT_GIRIS) || opStat.equals(KSPConstants.OP_STAT_GUNCELLEME))
				incDefEntry.setOpStat(KSPConstants.OP_STAT_ONAY);
			else
				incDefEntry.setOpStat(KSPConstants.OP_STAT_SILME_ONAY);
			
			EntityUtil.saveOrUpdateEntity(incDefEntry);
			session.flush();

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP cancelIncomeDef(SP spIn) throws KSPException {

		SP spOut = new SP();

		String incomeDefEntryOid = spIn.get("INCOME_DEF_ENTRY_OID").toString();
		String incomeCode = spIn.get("INCOME_CODE").toString();

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> queryIde = session.createQuery("select ide from IncomeDefEntry ide "
					+ "where ide.opStat in (:opStat1, :opStat2, :opStat3) "
					+ "and ide.incomeCode =:incomeCode "
					+ "and ide.entryMsgIdOid is not null ");
			queryIde.setParameter("opStat1", KSPConstants.OP_STAT_GIRIS);
			queryIde.setParameter("opStat2", KSPConstants.OP_STAT_GUNCELLEME);
			queryIde.setParameter("opStat3", KSPConstants.OP_STAT_SILME);
			queryIde.setParameter("incomeCode", incomeCode);
			Iterator itIde = queryIde.iterate();
			if (!itIde.hasNext())
				throw new KSPException(ErrorConstants.GE065_errorCode, "Onaylanacak/iptal edilecek kayıt giriş durumunda olmalıdır.");

			IncomeDefEntry incDefEntry = session.get(IncomeDefEntry.class, incomeDefEntryOid);
			incDefEntry.setAppCanMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			if (incDefEntry.getOpStat().equals(KSPConstants.OP_STAT_GIRIS))
				incDefEntry.setOpStat(KSPConstants.OP_STAT_GIRIS_IPTAL);
			else if (incDefEntry.getOpStat().equals(KSPConstants.OP_STAT_GUNCELLEME))
				incDefEntry.setOpStat(KSPConstants.OP_STAT_GUNCELLEME_IPTAL);
			else
				incDefEntry.setOpStat(KSPConstants.OP_STAT_SILME_IPTAL);
			EntityUtil.saveOrUpdateEntity(incDefEntry);
			session.flush();
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
}
