package tr.com.mkk.ksp.securities;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.orm.EngineIsinsMic;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;


@Component(name = MksComponent.Securities)
public class TM132 {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_ENGINE_ISIN_MIC)
	public SP processApprove(SP spin) throws KSPException {
		Session session = null;
		try {
			EngineIsinsMic eim = null;
			session = HibernateUtil.getSession();
			String user_code = spin.getAsString("SENDER");
			String mbr_id = spin.getAsString("SENDER_MEMBER");
			String msg_type = spin.getAsString("TYPE");
			String msg_purpose = spin.getAsString("PURPOSE");
			String islem = spin.getAsString("ISLEM");
			String isin = spin.getAsString("ISIN");

			/**
			 * MY04 Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", user_code);
			privNewTrans.put("MBR_ID", mbr_id);
			privNewTrans.put("MSG_TYPE", msg_type);
			privNewTrans.put("MSG_PURPOSE", msg_purpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			Query<?> query = session.createQuery("select eim from EngineIsinsMic eim " +
			        "where eim.objid = :objid ");
			query.setParameter("objid", spin.getAsString("OBJID"));
			List list = query.list();
			if (list.size() == 1) {
				eim = (EngineIsinsMic) list.get(0);
				if (StringUtils.equals(islem, SecuritiesConstants.PROCESS_EIM_DELETE)) {

					StringBuilder query1 = new StringBuilder();
					query1.append("SELECT I.ISIN FROM ISINS I, ISINS_MICS IM ");
					query1.append(" WHERE IM.ISIN_OID = I.OBJID ");
					query1.append(" AND IM.RECORD_STATUS = 'D' ");
					query1.append(" AND IM.SEC_STAT = 'N' ");
					query1.append("  AND I.ISIN = :isin");
					Query<String> queryDelete = session.createSQLQuery(query1.toString());
					queryDelete.setParameter("isin", isin);
					List<String> listDelete = queryDelete.list();

					if (listDelete.size() > 0)
						eim.setRecordStatus(SecuritiesConstants.STATUS_DELETED);
					else
						throw new KSPException(ErrorConstants.TM978_errorCode, "İlgili tanımın silinebilmesi için ISIN_MICS tablosunda Record_Status'u 'D', Sec_Stat'ı 'N' olmalıdır.");

				}
				else if (StringUtils.equals(islem, SecuritiesConstants.PROCESS_EIM_UPDATE)) {

					StringBuilder query2 = new StringBuilder();
					query2.append("SELECT I.ISIN FROM ISINS I, ISINS_MICS IM ");
					query2.append(" WHERE IM.ISIN_OID = I.OBJID ");
					query2.append(" AND IM.SEC_STAT = :secStat ");
					query2.append("  AND I.ISIN = :isin");
					Query<String> queryUpdate = session.createSQLQuery(query2.toString());
					queryUpdate.setParameter("secStat", spin.getAsString("SEC_STAT"));
					queryUpdate.setParameter("isin", isin);
					List<String> listUpdate = queryUpdate.list();

					if (listUpdate.size() != 0) {
						eim.setPackageSize(spin.get("PACKAGE_SIZE").toInteger());

					eim.setSecStat(spin.getAsString("SEC_STAT"));
					eim.setPriority(Integer.valueOf(spin.getAsString("PRIORITY")));
					}
					else
						throw new KSPException(ErrorConstants.TM909_errorCode, "Sec Stat alanı, ilgili ISIN'ın ISIN_MICS tablosundaki Sec_Stat değerinden farklı güncellenemez");
				}
				session.saveOrUpdate(eim);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

}
