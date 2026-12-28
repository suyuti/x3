package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECInvGrossPreOrder;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;

@Component(name = MksComponent.EcommodityTrade)
public class US245 implements KSPConstants, USConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.US245_ELUS_CANCEL_CONTRACT)
	public SP cancelContract(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String contractNo = spIn.getAsString(PARAM_KEY_CONTRACT_NO);
			String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			
			ECInvGrossPreOrder preOrder = TuribUtil.getInvGrossPreOrder(contractNo,false);
			if(preOrder == null)
				throw new KSPException(US203_errorCode, "İptal edilmek istenen sözleşme bulunamamıştır.");
				
			String instCode;
			String fromSubAccountCode;
			String fromCsdAccIdOid;
			String fromMbrIdOid;
			if (TuribTradeConstants.CONTRACT_TYPE_ORGANIZE.equals(preOrder.getContractType())) {
				instCode = ELUS_TURIB_ORGANIZE_PIYASA_IPTAL_TALIMATI;
				fromSubAccountCode = UPAK_BLOKAJ;
				fromCsdAccIdOid = preOrder.getSellerCsdAccIdOid();
				fromMbrIdOid = preOrder.getSellerMbrIdOid();
			}
			else {
				instCode = ELUS_SARTLI_PIYASA_BLOKAJ_IPTAL_TALIMATI;
				fromSubAccountCode = SARTLI_PIYASA_BLOKAJ;
				fromCsdAccIdOid = preOrder.getSellerCsdAccIdOid();
				fromMbrIdOid = preOrder.getSellerMbrIdOid();
			}
						
			String cancelInstOid = createCancelInstruction(preOrder, instCode, fromSubAccountCode, fromMbrIdOid, fromCsdAccIdOid, messageOid);
			
			preOrder.setCancelInstOid(cancelInstOid);
			preOrder.setOpStat(KSPConstants.OP_STAT_IPTAL);

			Session session = HibernateUtil.getSession();
			session.update(preOrder);
			session.flush();
		}
		catch (Exception e) {
			USUtil.makeNotificationInNewTx(spIn, "1", e);
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	private String createCancelInstruction(ECInvGrossPreOrder preOrder, String instCode, String fromSubAccountCode, String fromMbrIdOid, String fromCsdAccIdOid, String messageOid) throws KSPException {		
		String todayStr = new MKKDateTime(true).toDateString();
		
		SP instructionSP = new SP();
		instructionSP.put(PARAM_KEY_MKK_INST_ID,               USUtil.getTalimatID());
		instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO,           "1");
		instructionSP.put(PARAM_KEY_MKK_INST_DATE,             todayStr);
		instructionSP.put(PARAM_KEY_MKK_INST_TIME,             new MKKDateTime(false).toTimeString());
		instructionSP.put(PARAM_KEY_MKK_INST_STATUS,           ANLIK);
		instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT,           preOrder.getAmount());
		instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER,        preOrder.getAmount());
		instructionSP.put(PARAM_KEY_MKK_INST_PIECED,           HAYIR);
		instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY,         new BigDecimal(TALIMAT_ONCELIK_BES));
		instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID,         USUtil.findInstructionCode(instCode).getAsString(PARAM_KEY_MKK_INST_CODE_OID));
		instructionSP.put(PARAM_KEY_MKK_INST_START_DATE,       todayStr);
		instructionSP.put(PARAM_KEY_MKK_INST_END_DATE,         todayStr);
		instructionSP.put(PARAM_KEY_MKK_INST_START_TIME,       DEFAULT_INST_START_TIME);
		instructionSP.put(PARAM_KEY_MKK_INST_END_TIME,         DEFAULT_INST_END_TIME);
		instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, preOrder.getAddDefCodeOid());
		instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID,      preOrder.getIsinMicOid());
		instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID,  fromMbrIdOid);
		instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID,    preOrder.getSellerMbrIdOid());
		instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID,     fromCsdAccIdOid);
		instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID,       preOrder.getSellerCsdAccIdOid());
		instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID,     USUtil.getSubAccountFromCode(fromSubAccountCode));
		instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID,       USUtil.getSubAccountFromCode(TURIB_BLOKAJ));
		instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY,     BigDecimal.ONE);
		instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO,       BigDecimal.ONE);
		instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID,       messageOid);

		return USUtil.createInstructionWithDGS( instructionSP, KSPConstants.INST_CODE_TYPE_CANCEL, preOrder.getInstOid());
	}
	
}