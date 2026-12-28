package tr.com.mkk.ksp.pon.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_GIRIS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_ONAY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVE_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_LMT_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_LMT_ISSUE_LIMIT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_LMT_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_LMT_ISSUE_LIMIT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OLD_LMT_ISSUE_LIMIT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hazelcast.internal.util.StringUtil;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.securities.orm.LmtOperationUpdate;

public class HA48AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA48AU_GET_LIMIT_OPERATIONS_UPDATE_LIST)
	public static CSBag getLimitOperationsUpdateList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			Session session     = HibernateUtil.getSession();
			String isin         = inBag.get(KSPParameterConstants.PARAM_KEY_ISIN).toString();
			String issueLimitNo = inBag.get(KSPParameterConstants.PARAM_KEY_ISSUE_LIMIT_NO).toString();
			String mbrId        = inBag.get(KSPParameterConstants.PARAM_KEY_MEMBER_ID).toString();
			
			if (StringUtil.isNullOrEmpty(isin))
				ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır!");

			if (StringUtil.isNullOrEmpty(issueLimitNo))
				ExceptionHandler.throwCSException("İhraç Limit No bilgisi dolu olmalıdır!");

			if (StringUtil.isNullOrEmpty(mbrId))
				ExceptionHandler.throwCSException("İhraççı Üye bilgisi dolu olmalıdır!");
		
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select lmtOperationUpdate                                            ");
			queryBuilder.append("  from LmtOperationUpdate lmtOperationUpdate                         ");
			queryBuilder.append(" where lmtOperationUpdate.oldLmtIssueLimitOid =:oldLmtIssueLimitOid  ");
			queryBuilder.append("   and lmtOperationUpdate.opStat              =:opStat               ");
			queryBuilder.append("   and lmtOperationUpdate.isinMicOid          =:isinMicOid           ");


			Query<LmtOperationUpdate> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OLD_LMT_ISSUE_LIMIT_OID, getIssueLimitNoObjid(issueLimitNo));
			query.setParameter(QUERY_PARAM_OP_STAT,                 OP_STAT_GIRIS);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID,            getISINMicOid(isin));

			List<LmtOperationUpdate> list = query.list();

			for (int i = 0; i < list.size(); ++i) {
				LmtOperationUpdate lmtOperationUpdate = list.get(i);
				
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID,                   lmtOperationUpdate.getObjid());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_APPROVE_MSG_ID_OID,      lmtOperationUpdate.getAppMsgIdOid());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ENTRY_MSG_ID_OID,        lmtOperationUpdate.getEntMsgIdOid());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN,                    isin);
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OLD_LMT_ISSUE_LIMIT_NO,  issueLimitNo);
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_MEMBER_ID,               mbrId);
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID,            lmtOperationUpdate.getIsinMicOid());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_NEW_LMT_ISSUE_LIMIT_OID, lmtOperationUpdate.getNewLmtIssueLimitOid());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_NEW_LMT_ISSUE_LIMIT_NO,  getIssueLimitNo(lmtOperationUpdate.getNewLmtIssueLimitOid()));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OLD_LMT_ISSUE_LIMIT_OID, lmtOperationUpdate.getOldLmtIssueLimitOid());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OLD_AMOUNT,              lmtOperationUpdate.getAmount().toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_NEW_AMOUNT,              lmtOperationUpdate.getAmount().toString());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OP_STAT,                 lmtOperationUpdate.getOpStat());
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA48AU_APPROVE_LIMIT_OPERATIONS_UPDATE)
	public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			StringBuilder errMsg = new StringBuilder();
			SP spMessage         = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, PonConstants.PURPOSE_HA48_LMT_ISSUE_UPDATE_APPROVE);
			boolean processExist = false;
			
			SP spin = new SP();
			spin.putAll(spMessage);

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED).toBoolean()) {
					processExist = true;
					
					spin.setServiceName(MksServiceEnum.MKK_HA48_APPROVE_LMT_OPERATION_UPDATE);
					spin.put(PARAM_KEY_OBJID,                  inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_OLD_LMT_ISSUE_LIMIT_NO, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OLD_LMT_ISSUE_LIMIT_NO).toString());
					spin.put(PARAM_KEY_NEW_LMT_ISSUE_LIMIT_NO, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_NEW_LMT_ISSUE_LIMIT_NO).toString());
					spin.put(PARAM_KEY_OLD_AMOUNT,             inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OLD_AMOUNT).toString());
					spin.put(PARAM_KEY_NEW_AMOUNT,             inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_NEW_AMOUNT).toString());
					spin.put(PARAM_KEY_ISIN_MIC_OID,           inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN_MIC_OID).toString());
					
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
					}
				}
			}
			
			if (!processExist)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");

			if (errMsg.length() > 0)
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));

			if (processExist)
				createScreenMessage(outBag, "Mesajınız " + spMessage.getAsString("MESSAGE_ID") + " referans numarası ile kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA48AU_REJECT_LIMIT_OPERATIONS_UPDATE)
	public static CSBag reject(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			StringBuilder errMsg = new StringBuilder();
			SP spMessage         = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, PonConstants.PURPOSE_HA48_LMT_ISSUE_UPDATE_APPROVE);
			boolean processExist = false;
			
			SP spin = new SP();
			spin.putAll(spMessage);
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED).toBoolean()) {
					processExist = true;
					
					spin.setServiceName(MksServiceEnum.MKK_HA48_REJECT_LMT_OPERATION_UPDATE);
					spin.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
					
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
					}
				}
			}
			
			if (!processExist)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			
			if (errMsg.length() > 0)
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));

			if (processExist)
				createScreenMessage(outBag, "Mesajınız " + spMessage.getAsString("MESSAGE_ID") + " referans numarası ile kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@SuppressWarnings("unchecked")
	private static String getIssueLimitNo(String issueLimObjid) throws KSPException, DaoException, CSException {
		String issueLimitNo = null;
		
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select issueLim.issueLimitNo                ");
			queryBuilder.append("   from LmtIssueLimit issueLim               ");
			queryBuilder.append("  where issueLim.objid       =:objid         ");
			queryBuilder.append("    and issueLim.recordStatus =:recordStatus ");
			queryBuilder.append("    and issueLim.opStat       =:opStat       ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OBJID, issueLimObjid);
			query.setParameter(QUERY_PARAM_RECORD_STATUS, STATUS_ACTIVE);
			query.setParameter(QUERY_PARAM_OP_STAT, OP_STAT_ONAY);

			List<String> list = query.list();
			
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.LM006_errorCode, "Limit numarası sistemde mevcut değildir!");
			
			issueLimitNo = list.get(0);
		}
		catch (Exception e) {
			handleException(e);
		}

		return issueLimitNo;

	}

	@SuppressWarnings("unchecked")
	private static String getIssueLimitNoObjid(String issueLimitNo) throws KSPException, DaoException, CSException {
		String issueLimitObjId = null;
		
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select issueLim.objid                            ");
			queryBuilder.append("    from LmtIssueLimit issueLim                    ");
			queryBuilder.append("   where issueLim.issueLimitNo =:issueLimitNo      ");
			queryBuilder.append("     and issueLim.recordStatus =:recordStatus      ");
			queryBuilder.append("     and issueLim.opStat       =:opStat            ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISSUE_LIMIT_NO, issueLimitNo);
			query.setParameter(QUERY_PARAM_RECORD_STATUS, STATUS_ACTIVE);
			query.setParameter(QUERY_PARAM_OP_STAT, OP_STAT_ONAY);
			

			List<String> list = query.list();
			
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.LM006_errorCode, "Limit numarası sistemde mevcut değildir!");
			
			issueLimitObjId = list.get(0);
		}
		catch (Exception e) {
			handleException(e);
		}

		return issueLimitObjId;

	}

	@SuppressWarnings("unchecked")
	private static String getISINMicOid(String isin) throws KSPException, DaoException, CSException {
		String isinMicObjId = null;
		
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select isinMic.objid                            ");
			queryBuilder.append("    from IsinsMic isinMic                         ");
			queryBuilder.append("   where isinMic.isin.isin         =:isin         ");
			queryBuilder.append("     and isinMic.isin.recordStatus =:recordStatus ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN, isin); 
			query.setParameter(QUERY_PARAM_RECORD_STATUS, STATUS_ACTIVE);

			List<String> list = query.list();
			
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.H009_errorCode, "ISIN kodu, sistemde tanımlı olan ISIN kodları içerisinde olmamalıdır.");

			isinMicObjId = list.get(0);
		}
		catch (Exception e) {
			handleException(e);
		}

		return isinMicObjId;

	}

}
