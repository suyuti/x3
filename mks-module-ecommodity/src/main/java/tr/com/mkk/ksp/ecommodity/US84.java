package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_ELTB_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_TBBL_OID;

import java.math.BigDecimal;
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
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.instruction.orm.Balance;

@Component(name = MksComponent.Ecommodity)
public class US84 implements USConstants, KSPConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US84_CANCEL_OLD_TRANSFERS)
	public SP cancelOldTransfers(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			String opDate = spin.getAsStringNotFound(OP_DATE);
			String sysDate = new MKKDateTime(true).toDateString();
			String earliestTime = new MKKDateTime(false).toTimeString();
			String latestTime = DEFAULT_INST_END_TIME;

			SP isinSP = new SP();
			SP fonSP = new SP();
			SP accSP = new SP();
			String isinMicOid = "";
			String accOid = "";
			String addDefCodeOid = "";
			BigDecimal instAmount;
			SP cancelInstructionSP = new SP();

			// TBBL, ELTBT ve SERB alt hesaplarının oid'leri bulunur.
			String tbblOid = USUtil.getSubAccountFromCode(TICARET_BORSASI_BLOKAJ_ALT_HESABI);
			String eltbOid = USUtil.getSubAccountFromCode(TURIB_BLOKAJ);
			String elusserbOid = USUtil.getSubAccountFromCode(SERBEST);
			String tbbliInstCodeOid = USUtil.findInstructionCode(ELUS_KIYMET_TBBL_SERB).getAsString(MKK_INST_CODE_OID);
			String ubbliInstCodeOid = USUtil.findInstructionCode(ELUS_TURIB_BLOKAJ_IPTAL_TALIMATI).getAsString(MKK_INST_CODE_OID);

			// TBBL alt hesabında bulunan tüm bakiyeler bulunur
			session = HibernateUtil.getSession();
			Query<Balance> blockageBalanceQuery = session.createQuery("select bal from Balance bal where bal.isLast = 'E' and bal.subAccountOid in (:tbblOid,:eltbtOid) and bal.balance > 0");
			blockageBalanceQuery.setParameter(QUERY_TBBL_OID, tbblOid);
			blockageBalanceQuery.setParameter(QUERY_ELTB_OID, eltbOid);

			List<Balance> blockageBalanceList = blockageBalanceQuery.list();
			spin.put(JOB_QUERY_SIZE, blockageBalanceList.size());

			String localDateStr = new MKKDateTime(true).toDateString();
			String localTimeStr = new MKKDateTime(false).toTimeString();

			for (Balance balanceInfo : blockageBalanceList) {
				// bakiye ile ilgli bilgiler
				isinMicOid = balanceInfo.getIsinMicOid();
				accOid = balanceInfo.getAccountOid();
				addDefCodeOid = balanceInfo.getAddDefCodeOid();

				// Hesabın ait olduğu üye bulunur
				accSP.put(OID, accOid);
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				accSP = ServiceExecuter.execute(accSP);

				// bakiyenin yatırım fonu olup olmadığı bulunur
				isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinSP.put(ISIN_MIC_OID, isinMicOid);
				isinSP = ServiceExecuter.execute(isinSP);

				fonSP.setServiceName(MksServiceEnum.SECURITIES_IS_ISIN_FON_DEFINED);
				fonSP.put(ISIN, isinSP.getAsString(ISIN));
				fonSP = ServiceExecuter.execute(fonSP);

				instAmount = balanceInfo.getBalance();

				cancelInstructionSP.put(MKK_INST_ID, USUtil.getTalimatID());
				cancelInstructionSP.put(MKK_INST_SEQ_NO, "1");
				cancelInstructionSP.put(MKK_INST_CODE_OID, balanceInfo.getSubAccountOid().equals(tbblOid) ? tbbliInstCodeOid : ubbliInstCodeOid);
				cancelInstructionSP.put(MKK_INST_DATE, localDateStr);
				cancelInstructionSP.put(MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
				cancelInstructionSP.put(MKK_INST_STATUS, KSPConstants.ILK_GIRIS);
				cancelInstructionSP.put(MKK_INST_TIME, localTimeStr);
				cancelInstructionSP.put(MKK_INST_AMOUNT, instAmount);
				cancelInstructionSP.put(MKK_INST_REMAINDER, instAmount);
				cancelInstructionSP.put(MKK_INST_START_DATE, sysDate);
				cancelInstructionSP.put(MKK_INST_START_TIME, earliestTime);
				cancelInstructionSP.put(MKK_INST_END_DATE, sysDate);
				cancelInstructionSP.put(MKK_INST_END_TIME, latestTime);
				cancelInstructionSP.put(MKK_INST_PIECED, PASIF);
				cancelInstructionSP.put(MKK_INST_PRIORITY, US_DEFAULT_PRIORITY);
				cancelInstructionSP.put(MKK_INST_FROM_MEMBER_OID, accSP.getAsString(MEMBER_ID_OID));
				cancelInstructionSP.put(MKK_INST_TO_MEMBER_OID, accSP.getAsString(MEMBER_ID_OID));
				cancelInstructionSP.put(MKK_INST_FROM_ACC_OID, accOid);
				cancelInstructionSP.put(MKK_INST_TO_ACC_OID, accOid);
				cancelInstructionSP.put(MKK_INST_ISINMIC_OID, isinMicOid);
				cancelInstructionSP.put(MKK_INST_FROM_SUB_OID, balanceInfo.getSubAccountOid());
				cancelInstructionSP.put(MKK_INST_TO_SUB_OID, elusserbOid);
				cancelInstructionSP.put(MKK_INST_CSD_PRIORITY, US_DEFAULT_CSD_PRIORITY);
				cancelInstructionSP.put(MKK_INST_MSG_SEQ_NO, "1");
				cancelInstructionSP.put(MKK_INST_MSG_ID_OID, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				cancelInstructionSP.put(OP_DATE, opDate);

				// Onceden US84_CANCEL_OLD_TRANSFER_INSTRUCTION servisi cagrilarak entry kayitlari da guncelleniyordu. Artik sadece talimat olusturuyoruz.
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
