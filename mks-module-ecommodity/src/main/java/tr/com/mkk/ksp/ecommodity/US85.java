package tr.com.mkk.ksp.ecommodity;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

@Component(name = MksComponent.Ecommodity)
public class US85 implements USConstants, KSPConstants {
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US85_CANCEL_OLD_TRANSFERS)
	public SP cancelOldTransfers(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			SP cancelInstructionSP = new SP();
			
			String opDate        = spin.getAsStringNotFound(OP_DATE);
			String sysDate       = new MKKDateTime(true).toDateString();
			String earliestTime  = new MKKDateTime(false).toTimeString();
			String latestTime    = DEFAULT_INST_END_TIME;
			String isinMicOid    = "";
			String accOid        = "";
			String mbrOid        = "";
			String addDefCodeOid = "";
			String subAccOid     = "";
			String instCodeOid   = "";	
			String instAmount    = "";

			// ELTBT, UPBL ve SERB alt hesaplarının oid'leri bulunur.
			String eltbOid     = USUtil.getSubAccountFromCode(TURIB_BLOKAJ);
			String upblOid     = USUtil.getSubAccountFromCode(UPAK_BLOKAJ);
			String spblOid     = USUtil.getSubAccountFromCode(SARTLI_PIYASA_BLOKAJ);
			String elusserbOid = USUtil.getSubAccountFromCode(SERBEST);
			
			String upsaiInstCodeOid = USUtil.findInstructionCode(ELUS_TURIB_BLOKAJ_SPOT_IPTAL_TALIMATI).getAsString(MKK_INST_CODE_OID);
			String upbliInstCodeOid = USUtil.findInstructionCode(TURIB_BLOKAJ_IPTAL_TALIMAT).getAsString(MKK_INST_CODE_OID);
			String spbliInstCodeOid = USUtil.findInstructionCode(TURIB_BIREBIR_PIYASA_BLOKAJ_IPTAL_TALIMAT).getAsString(MKK_INST_CODE_OID);

			String queryIndex = CacheUtil.getGeneralParamValue("US85_INDEX", "FULL(B)");
					
			String[] opStats = { eltbOid, upblOid, spblOid };
			
			
			StringBuilder stringBuilder = new StringBuilder();
			stringBuilder.append(" SELECT B.ISIN_MIC_OID, B.CSD_ACC_ID_OID, B.ADD_DEF_CODE_OID, B.SUB_ACC_CODE_OID, B.BALANCE, B.MBR_ID_OID ");
			stringBuilder.append("   FROM BALANCES B                                                                                        ");
			stringBuilder.append("  WHERE B.IS_LAST = 'E' AND B.SUB_ACC_CODE_OID IN (:opStats) AND B.BALANCE > 0                            ");

			Query<Object[]> blockageBalanceQuery = session.createNativeQuery(stringBuilder.toString());
			blockageBalanceQuery.addQueryHint(queryIndex);
			blockageBalanceQuery.setParameterList("opStats", opStats);
		
			List<Object[]> blockageBalanceList = blockageBalanceQuery.list();
			spin.put(JOB_QUERY_SIZE, blockageBalanceList.size());

			String localDateStr = new MKKDateTime(true).toDateString();
			String localTimeStr = new MKKDateTime(false).toTimeString();

			for (Object[] balanceInfo : blockageBalanceList) {
				isinMicOid    = balanceInfo[0].toString();
				accOid        = balanceInfo[1].toString();
				addDefCodeOid = balanceInfo[2].toString();
				subAccOid     = balanceInfo[3].toString();
				instAmount    = balanceInfo[4].toString();
				mbrOid        = balanceInfo[5].toString();
				
				if (subAccOid.equals(upblOid))
					instCodeOid = upbliInstCodeOid;
				else if (subAccOid.equals(spblOid))
					instCodeOid = spbliInstCodeOid;
				else
					instCodeOid = upsaiInstCodeOid;

				cancelInstructionSP.put(MKK_INST_ID,               USUtil.getTalimatID());
				cancelInstructionSP.put(MKK_INST_SEQ_NO,           "1");
				cancelInstructionSP.put(MKK_INST_CODE_OID,         instCodeOid);
				cancelInstructionSP.put(MKK_INST_DATE,             localDateStr);
				cancelInstructionSP.put(MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
				cancelInstructionSP.put(MKK_INST_STATUS,           KSPConstants.ILK_GIRIS);
				cancelInstructionSP.put(MKK_INST_TIME,             localTimeStr);
				cancelInstructionSP.put(MKK_INST_AMOUNT,           instAmount);
				cancelInstructionSP.put(MKK_INST_REMAINDER,        instAmount);
				cancelInstructionSP.put(MKK_INST_START_DATE,       sysDate);
				cancelInstructionSP.put(MKK_INST_START_TIME,       earliestTime);
				cancelInstructionSP.put(MKK_INST_END_DATE,         sysDate);
				cancelInstructionSP.put(MKK_INST_END_TIME,         latestTime);
				cancelInstructionSP.put(MKK_INST_PIECED,           PASIF);
				cancelInstructionSP.put(MKK_INST_PRIORITY,         US_DEFAULT_PRIORITY);
				cancelInstructionSP.put(MKK_INST_FROM_MEMBER_OID,  mbrOid);
				cancelInstructionSP.put(MKK_INST_TO_MEMBER_OID,    mbrOid);
				cancelInstructionSP.put(MKK_INST_FROM_ACC_OID,     accOid);
				cancelInstructionSP.put(MKK_INST_TO_ACC_OID,       accOid);
				cancelInstructionSP.put(MKK_INST_ISINMIC_OID,      isinMicOid);
				cancelInstructionSP.put(MKK_INST_FROM_SUB_OID,     subAccOid);
				cancelInstructionSP.put(MKK_INST_TO_SUB_OID,       elusserbOid);
				cancelInstructionSP.put(MKK_INST_CSD_PRIORITY,     US_DEFAULT_CSD_PRIORITY);
				cancelInstructionSP.put(MKK_INST_MSG_SEQ_NO,       "1");
				cancelInstructionSP.put(MKK_INST_MSG_ID_OID,       spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				cancelInstructionSP.put(OP_DATE,                   opDate);

				cancelInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				cancelInstructionSP = ServiceExecuter.executeInNewTx(cancelInstructionSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
