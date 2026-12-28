package tr.com.mkk.ksp.sdd;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;

import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.management.orm.QueryDef;
import tr.com.mkk.ksp.sdd.internal.SddUtil;

@Component(name = MksComponent.SDD)
public final class TE120 {

	/**
	 * TE100 Temerrüt Kayıtlarının Oluşturulmasi
	 * 
	 * @serviceName SDD_TE100_ADD_MBR_SECURITY_DEFAULT
	 * @param spIn
	 * @return
	 * @throws KSPException
	 * @throws DaoException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TE_INSTRUCTION_QUERY_BATCH)
	public SP uncompletedInstructionCodeAndCount(SP spin) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();

		SP notificationSP = new SP();
		notificationSP.put(KSPConstants.MESSAGE_PARAM_TYPE,    KSPConstants.BATCH_MSG_TYPE);
        notificationSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, "TE_INSTRUCTION_QUERY_RESULT");

		List<QueryDef> queryDefList = session.createQuery("select qf from QueryDef qf where opStat = 'ON' and sqlStat = 'A' and sqlRef = 'TE_TALIMAT_SRG'").list();

		if (!queryDefList.isEmpty()) {
			QueryDef teQueryDef = queryDefList.get(0);
			String teInstructionQueryStr = HibernateUtil.clobToString(teQueryDef.getSqlQuery());

			// Execute TE_TALIMAT_SRG query
			List<Object[]> teIntstructionList = session.createNativeQuery(teInstructionQueryStr).list();
			
			if (teIntstructionList.isEmpty())
				notificationSP.put(PARAM_KEY_LIST, 0, "IS_NO_RECORD", KSPConstants.EVET);
			else {
				int index = 0;
				for (Object[] row : teIntstructionList) {
					String instructionCode  = String.valueOf(row[0]);
					String instructionCount = String.valueOf(row[1]);

					notificationSP.put(PARAM_KEY_LIST, index, "IS_NO_RECORD",      KSPConstants.HAYIR);
					notificationSP.put(PARAM_KEY_LIST, index, "INSTRUCTION_CODE",  instructionCode);
					notificationSP.put(PARAM_KEY_LIST, index, "INSTRUCTION_COUNT", instructionCount);

					index++;
				}
				
				SddUtil.callNotification(notificationSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", false);
			}
		}

		return notificationSP;
	}

}