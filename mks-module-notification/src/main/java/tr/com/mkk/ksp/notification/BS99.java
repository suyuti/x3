package tr.com.mkk.ksp.notification;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.dvp.orm.DVPChainedContract;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.internal.BSUtil;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

@Component(name = MksComponent.Notification)
public class BS99 {

	/**
	 * serviceName : NOTIFICATION_BS99_CREATE_BISTECH_NOTIF
	 * 
	 * @param spIn
	 * @return sp
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_BS99_CREATE_BISTECH_NOTIF)
	public SP createBistechNotif(SP spIn) throws KSPException {

		SP sendMsgSp = new SP();
		Session session = null;
		String dvpChObjid = null;
		DVPContract dvpCon = null;
		Instruction inst = null;

		try {

			SP spMsg = new SP();
			spMsg.put("SENDER", KSPConstants.MKK_BATCH_USER);
			spMsg.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
			spMsg.put("PURPOSE", KSPConstants.PURPOSE_SVZBL_DEF_NOTIF);
			spMsg.put("TYPE", KSPConstants.SARTLI_VIRMAN);
			spMsg.put("MSG_CHANNEL", BaseConstants.CHANNEL_INTERNAL);

			SP spRetMsg = BSUtil.accessControlProcessMessage(spMsg);
			spIn.putAll(spRetMsg);

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select inst, dvpCh.objid, dvpCon from Instruction inst, DVPChainedContract dvpCh, DVPContract dvpCon where dvpCh.msgIdOid = inst.msgIdOid and dvpCh.dvpContractNoOid = dvpCon.objid and "
							+ " dvpCon.sdrMbrIdOid = inst.memberByFromMbrIdOid and inst.instCodeOid = :instCodeOid and inst.vlEndDate = to_date(:vlEndDate,'YYYYMMDD') and inst.instStat =:instStat and dvpCh.opStat =:opStat ");

			query.setParameter("instCodeOid", new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_ZINCIR_SOZLESME).getObjid());
			query.setParameter("vlEndDate", new MKKDateTime(true).toDateString());
			query.setParameter("instStat", KSPConstants.GERCEKLESTI);
			query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
			query.setMaxResults(Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT")));
			List<?> qryList = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, qryList.size());
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.NOTIFICATION_BS99_UPDATE_DVP_CHAINED_CONTRACT_OPSTAT);
			executeSP.put(KSPParameterConstants.PARAM_KEY_OP_STAT, KSPConstants.DVP_OPSTAT_KABULONAY);
			SP notifSP = new SP();

			for (int k = 0; k < qryList.size(); k++) {

				Object[] row = (Object[]) qryList.get(k);
				inst = (Instruction) row[0];
				dvpChObjid = (String) row[1];
				dvpCon = (DVPContract) row[2];

				notifSP.clear();
				notifSP.putAll(spIn);
				notifSP.put("MKK_INST_ID", inst.getInstId());
				notifSP.put("MKK_INST_SEQ_NO", inst.getInstSeqNo());
				notifSP.put("MKK_INST_CODE_OID", inst.getInstCodeOid());
				notifSP.put("MKK_INST_DATE", inst.getInstDate());
				notifSP.put("MKK_INST_TIME", inst.getInstTime());
				notifSP.put("BLOCKAGE_TX_ID", dvpCon.getBlockageTxId());
				notifSP.put("DVP_AMOUNT", dvpCon.getDvpAmount());
				notifSP.put("MKK_INST_ADD_DEF_CODE", CacheHelper.getCacheByOid(inst.getAddDefCodeOid(), SecAdditionalDef.class).getAddDefCode());
				notifSP.put("MKK_INST_FROM_MBR_CODE", CacheHelper.getCacheByOid(inst.getMemberByFromMbrIdOid(), Member.class).getMbrId());
				notifSP.put("MKK_INST_TO_MBR_CODE", CacheHelper.getCacheByOid(inst.getMemberByToMbrIdOid(), Member.class).getMbrId());
				notifSP.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				notifSP.put("ORDER_INDEX", k);
				
				executeSP.put(KSPParameterConstants.PARAM_KEY_SP_VALUE, notifSP);
				executeSP.put(KSPParameterConstants.PARAM_KEY_OBJID, dvpChObjid);
				ServiceExecuter.execute(executeSP);
				
				session.flush();

				HibernateUtil.evict(dvpCon);
				HibernateUtil.evict(inst);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sendMsgSp;
	}
	
	
	/**
	 * 
	 * Service: NOTIFICATION_BS99_UPDATE_DVP_CHAINED_CONTRACT_OPSTAT
	 * 
	 * @param spIn (OBJID, OP_STAT)
	 * @return outSp
	 * @throws KSPException
	 */	
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_BS99_UPDATE_DVP_CHAINED_CONTRACT_OPSTAT)
	public SP updateDVPChainedContractOpStat(SP spIn) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			DVPChainedContract dvpCh = session.get(DVPChainedContract.class, spIn.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));
			dvpCh.setOpStat(spIn.getAsString(KSPParameterConstants.PARAM_KEY_OP_STAT));
			session.update(dvpCh);
			session.flush();
			
			BSUtil.makeNotification(spIn.get(KSPParameterConstants.PARAM_KEY_SP_VALUE).toSP());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
	
}