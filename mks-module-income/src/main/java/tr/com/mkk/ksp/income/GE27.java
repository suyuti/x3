/*
 * Created on 08.Mar.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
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
import tr.com.mkk.ksp.income.orm.IncomeDefInstCodeRelation;
import tr.com.mkk.ksp.income.orm.IncomeDefInstCodeRelationEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Income)
public class GE27 {

	/**
	 * Gelir - talimat kodu bağlantısı ekler veya siler.
	 * 
	 * @servicename INCOME_GE27_APPROVE_INSTCODE_RELATION
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_GE27_APPROVE_INSTCODE_RELATION)
	public SP approveInstCodeRelation(SP inSP) throws KSPException {

		Session session = null;
		Iterator it = null;

		try {

			session = HibernateUtil.getSession();

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			IncomeDefInstCodeRelationEntry idicEntry = session.get(IncomeDefInstCodeRelationEntry.class,
					inSP.get("OBJID").toString());

			if (idicEntry.getOpStat().equals(KSPConstants.OP_STAT_GIRIS)) {

				Query<?> query = session.createQuery("select id from IncomeDef as id where id.objid=:objid");
				query.setParameter("objid", idicEntry.getIncomeDefOid());
				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.GE002_errorCode, "Tanımlanmak istenen Gelir Kodu tanımlı olmalıdır.");
				}

				SP icSp = new SP();
				icSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
				icSp.put("MKK_INST_CODE_OID", idicEntry.getInstCodeOid());
				try {
					ServiceExecuter.execute(icSp);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					throw new KSPException(ErrorConstants.GE044_errorCode, "Tanımlanmak istenen Talimat Kodu tanımlı olmalıdır.");
				}

				IncomeDefInstCodeRelation newIdic = new IncomeDefInstCodeRelation();
				newIdic.setIncomeDefOid(idicEntry.getIncomeDefOid());
				newIdic.setInstCodeOid(idicEntry.getInstCodeOid());
				newIdic.setSendRcv(idicEntry.getSendRcv());
				newIdic.setMbrInOutSep(idicEntry.getMbrInOutSep());
				newIdic.setCustSubAccSep(idicEntry.getCustSubAccSep());
				session.save(newIdic);

				idicEntry.setApproveMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				idicEntry.setOpStat(KSPConstants.OP_STAT_ONAY);
				idicEntry.setIncInstcodeRelationOid(newIdic.getObjid());
				session.update(idicEntry);

			}
			else if (idicEntry.getOpStat().equals(KSPConstants.OP_STAT_SILME_GIRIS)) {

				IncomeDefInstCodeRelation newIdic = session.get(IncomeDefInstCodeRelation.class,
						idicEntry.getIncInstcodeRelationOid());
				newIdic.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(newIdic);

				idicEntry.setApproveMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				idicEntry.setOpStat(KSPConstants.OP_STAT_SILME_ONAY);
				session.update(idicEntry);

			}
			else {
				throw new KSPException(ErrorConstants.GE065_errorCode, "Onaylanacak/iptal edilecek kayıt giriş durumunda olmalıdır.");
			}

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
	 * Gelir - talimat kodu bağlantısı onaylanacak kayıt iptal işlemini yapar.
	 * 
	 * @servicename INCOME_GE27_CANCEL_INSTCODE_RELATION
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_GE27_CANCEL_INSTCODE_RELATION)
	public SP cancelInstCodeRelation(SP inSP) throws KSPException {

		Session session = null;

		try {

			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", inSP.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", inSP.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			session = HibernateUtil.getSession();

			IncomeDefInstCodeRelationEntry idicEntry = session.get(IncomeDefInstCodeRelationEntry.class,
					inSP.get("OBJID").toString());

			if (idicEntry.getOpStat().equals(KSPConstants.OP_STAT_GIRIS)) {

				idicEntry.setApproveMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				idicEntry.setOpStat(KSPConstants.OP_STAT_GIRIS_IPTAL);
				session.update(idicEntry);
				session.flush();

			}
			else if (idicEntry.getOpStat().equals(KSPConstants.OP_STAT_SILME_GIRIS)) {

				idicEntry.setApproveMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				idicEntry.setOpStat(KSPConstants.OP_STAT_SILME_IPTAL);
				session.update(idicEntry);
				session.flush();

			}
			else {
				throw new KSPException(ErrorConstants.GE065_errorCode, "Onaylanacak/iptal edilecek kayıt giriş durumunda olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}