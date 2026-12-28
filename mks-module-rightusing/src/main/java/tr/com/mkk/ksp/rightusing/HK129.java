package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * HK20 periyodik işleminin MKS3-3966 kapsamında güncellenmiş halidir.
 * 
 * HK20'den farkları:
 * * * HKIZC-HKIZG talimatları çıkarılmıştır.
 * * * HKBDZ talimatından gönderen üye ve gönderen hesap boş olarak güncellendi.
 * * * HKIZC talimatı HK129 periyodik işleminde gerçekleştirilecektir.
 * 
 * Bedelsiz arttırım periyodik işlemleri
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class HK129 {
	
	/**
	 * <b>Servis adi: </b>MKK_HK129_PROCESS_BATCH <br>
	 * <b>Amac: </b> HKIZC Talimatı <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK129_PROCESS_BATCH)
	public SP processRuWOPUsers(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			if (!spIn.existsKey("MESSAGE_OID"))
				spIn.putAll(RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK129_BATCH, "", KSPConstants.MKK_BATCH_USER,
						KSPConstants.MKK_CODE, KSPConstants.BATCH_MSG_TYPE, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL)));

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" SELECT A.MBR_ID_OID, AIM.CSD_ACC_ID_OID, A.ISIN_MIC_OID,  A.AMOUNT    ");
			queryBuilder.append("   FROM (                                                              ");
			queryBuilder.append("           SELECT SRI.MBR_ID_OID, SRU.ISIN_MIC_OID, SUM(AMOUNT) AMOUNT ");
			queryBuilder.append("             FROM SEC_RU_INFOS SRI, SEC_RIGHT_USERS SRU                ");
			queryBuilder.append("            WHERE SRU.RU_INFOS_OID = SRI.OBJID                         ");
			queryBuilder.append("              AND (SRI.HAS_INFO_WOP = 'Y' OR SRI.HAS_INFO_WOPII = 'Y') ");
			queryBuilder.append("              AND SRI.RECORD_STATUS = 'A'                              ");
			queryBuilder.append("              AND SRI.CAP_INC_DATE = TRUNC (SYSDATE)                   ");
			queryBuilder.append("              AND SRI.OP_STAT = 'OL'                                   ");
			queryBuilder.append("              AND SRU.RU_TYPE = '02'                                   ");
			queryBuilder.append("              AND sru.OP_STAT = 'OK'                                   ");
			queryBuilder.append("              AND SRI.CAP_INC_DATE=SRU.RU_CREATING_DATE                ");
			queryBuilder.append("            GROUP BY SRI.MBR_ID_OID, SRU.ISIN_MIC_OID                  ");
			queryBuilder.append("        ) A, ACCS_IN_MBRS  AIM                                         ");
			queryBuilder.append("   WHERE AIM.MBR_ID_OID = A.MBR_ID_OID AND AIM.MBR_ACC_NO = 'IHRACH'   ");
			queryBuilder.append(" UNION ALL                                                             ");
			queryBuilder.append(" SELECT A.MBR_ID_OID, AIM.CSD_ACC_ID_OID, A.ISIN_MIC_OID,  A.AMOUNT    ");
			queryBuilder.append("   FROM (                                                              ");
			queryBuilder.append("           SELECT SRI.MBR_ID_OID, SRU.ISIN_MIC_OID, SUM(AMOUNT) AMOUNT ");
			queryBuilder.append("             FROM SEC_RU_INFOS SRI, SEC_RIGHT_USERS SRU                ");
			queryBuilder.append("            WHERE SRU.RU_INFOS_OID = SRI.OBJID                         ");
			queryBuilder.append("              AND (SRI.HAS_INFO_WOP = 'Y' OR SRI.HAS_INFO_WOPII = 'Y') ");
			queryBuilder.append("              AND SRI.RECORD_STATUS = 'A'                              ");
			queryBuilder.append("              AND SRI.TRANS_DATE = TRUNC (SYSDATE)                     ");
			queryBuilder.append("              AND SRI.OP_STAT = 'OK'                                   ");
			queryBuilder.append("              AND SRU.RU_TYPE = '02'                                   ");
			queryBuilder.append("              AND sru.OP_STAT = 'OK'                                   ");
			queryBuilder.append("              AND SRI.TRANS_DATE = SRU.RU_CREATING_DATE                ");
			queryBuilder.append("            GROUP BY SRI.MBR_ID_OID, SRU.ISIN_MIC_OID                  ");
			queryBuilder.append("        ) A, ACCS_IN_MBRS  AIM                                         ");
			queryBuilder.append("   WHERE AIM.MBR_ID_OID = A.MBR_ID_OID AND AIM.MBR_ACC_NO = 'IHRACH'   ");
			
			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			
			for (Object[] row : query.list()) {
				RightUsingUtil.createInstruction(new MKKDateTime(true).toString(),
						row[0].toString(),
						"", 
						row[1].toString(),
						"",
						RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
						RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
						row[2].toString(),
						RightUsingUtil.getAddDefOid("X"),
						new BigDecimal(row[3].toString()),
						KSPConstants.HAK_KULLANIM_BEDELSIZ_TALIMAT_CIKIS,
						spIn.getAsString("MESSAGE_OID"), 
						"1",
						KSPConstants.BEKLEYEN,
						RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
			}
		
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}


}