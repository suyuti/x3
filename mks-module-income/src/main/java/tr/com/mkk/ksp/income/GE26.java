package tr.com.mkk.ksp.income;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeDefInstCodeRelation;
import tr.com.mkk.ksp.income.orm.IncomeDefInstCodeRelationEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Income)
public class GE26 {

	/**
	 * Gelir - talimat kodu bağlantısı ekler.
	 * 
	 * @servicename SERVICE_INCOME_ADD_INCOMEDEF_INSTCODE_RELATION
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_INCOME_ADD_INCOMEDEF_INSTCODE_RELATION)
	public SP process_ADD_INCOMEDEF_INSTCODE_RELATION(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;
		Iterator cit = null;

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
			Query<?> query = session.createQuery("select id from IncomeDef as id where id.incomeCode=:incomeCode");
			query.setParameter("incomeCode", inSP.getAsString("INCOME_CODE"));
			it = query.iterate();

			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.GE002_errorCode, "Tanımlanmak istenen Gelir Kodu tanımlı olmalıdır.");
			}

			IncomeDef id = (IncomeDef) it.next();
			SP icSp = new SP();
			SP retSp = null;
			icSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			icSp.put("MKK_INST_CODE", inSP.getAsString("INST_CODE"));

			try {
				retSp = ServiceExecuter.execute(icSp);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				throw new KSPException(ErrorConstants.GE044_errorCode, "Tanımlanmak istenen Talimat Kodu tanımlı olmalıdır.", new String[] { inSP.getAsString("INST_CODE") });
			}

			query = session.createQuery("select ie from IncomeDefInstCodeRelationEntry ie " +
					"where ie.incomeDefOid =:incDefOid " +
					"and ie.instCodeOid =:instCodeOid " +
					"and ie.sendRcv =:sendRcv " +
					"and ie.mbrInOutSep =:mbrInOutSep " +
					"and ie.custSubAccSep =:custSubAccSep " +
					"and ie.opStat =:opStat ");
			query.setParameter("incDefOid", id.getObjid());
			query.setParameter("instCodeOid", retSp.getAsString("MKK_INST_CODE_OID"));
			query.setParameter("sendRcv", inSP.getAsString("SEND_RCV"));
			query.setParameter("mbrInOutSep", inSP.getAsString("MBR_INOUT_SEP"));
			query.setParameter("custSubAccSep", inSP.getAsString("CUST_SUBACC_SEP"));
			query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
			cit = query.iterate();
			if (cit.hasNext()) {
				throw new KSPException(ErrorConstants.GE064_errorCode, "Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır.");
			}

			query = session.createQuery("select iir from IncomeDefInstCodeRelation iir " +
					"where iir.incomeDefOid = :incDefOid " +
					"and iir.instCodeOid = :instCodeOid " +
					"and iir.sendRcv = :sendRcv " +
					"and iir.mbrInOutSep = :mbrInOutSep " +
					"and iir.custSubAccSep = :custSubAccSep ");
			query.setParameter("incDefOid", id.getObjid());
			query.setParameter("instCodeOid", retSp.getAsString("MKK_INST_CODE_OID"));
			query.setParameter("sendRcv", inSP.getAsString("SEND_RCV"));
			query.setParameter("mbrInOutSep", inSP.getAsString("MBR_INOUT_SEP"));
			query.setParameter("custSubAccSep", inSP.getAsString("CUST_SUBACC_SEP"));
			cit = query.iterate();
			if (cit.hasNext()) {
				throw new KSPException(ErrorConstants.GE045_errorCode, "Gelir - Talimat Kodu Bağlantı listesinde aynı kayıt olmamalıdır.");
			}

			IncomeDefInstCodeRelationEntry newIdicEntry = new IncomeDefInstCodeRelationEntry();
			newIdicEntry.setIncomeDefOid(id.getObjid());
			newIdicEntry.setInstCodeOid(retSp.getAsString("MKK_INST_CODE_OID"));
			newIdicEntry.setSendRcv(inSP.getAsString("SEND_RCV"));
			newIdicEntry.setMbrInOutSep(inSP.getAsString("MBR_INOUT_SEP"));
			newIdicEntry.setCustSubAccSep(inSP.getAsString("CUST_SUBACC_SEP"));
			newIdicEntry.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
			newIdicEntry.setOpStat(KSPConstants.OP_STAT_GIRIS);
			session.save(newIdicEntry);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
			HibernateUtil.closeIterator(cit);

		}
		return new SP();
	}

	/**
	 * Gelir - talimat kodu bağlantısı siler.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_INCOME_DELETE_INCOMEDEF_INSTCODE_RELATION)
	public SP process_DELETE_INCOMEDEF_INSTCODE_RELATION(SP spIn) throws KSPException {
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
					"select i from IncomeDefInstCodeRelationEntry i where i.incInstcodeRelationOid =:incInstcodeRelationOid and i.opStat =:opStat ");
			query.setParameter("incInstcodeRelationOid", spIn.getAsString("OBJID"));
			query.setParameter("opStat", KSPConstants.OP_STAT_SILME_GIRIS);

			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException(ErrorConstants.GE064_errorCode, "Aynı kayda ait giriş durumunda bekleyen kayıt bulunmamalıdır.");
			}

			IncomeDefInstCodeRelation idic = null;
			query = session.createQuery("select i from IncomeDefInstCodeRelation i where i.objid =:objid ");
			query.setParameter("objid", spIn.getAsString("OBJID"));

			Iterator itIdic = query.iterate();

			if (itIdic.hasNext()) {
				idic = (IncomeDefInstCodeRelation) itIdic.next();
			}
			else {
				throw new KSPException(ErrorConstants.GE046_errorCode, "Kayıt tanımlı olmalıdır.");
			}

			IncomeDefInstCodeRelationEntry delIdicEntry = new IncomeDefInstCodeRelationEntry();
			delIdicEntry.setIncInstcodeRelationOid(idic.getObjid());
			delIdicEntry.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			delIdicEntry.setOpStat(KSPConstants.OP_STAT_SILME_GIRIS);
			session.save(delIdicEntry);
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

}