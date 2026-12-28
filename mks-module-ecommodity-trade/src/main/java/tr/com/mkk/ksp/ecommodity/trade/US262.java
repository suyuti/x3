package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

@Component(name = MksComponent.EcommodityTrade)
public class US262 implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.TURIB_TRANSFER_TVS_EC_ISINS)
	public static void process(SP spIn) throws KSPException {
		try {
			// From incoming SP
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			String addDefCode = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String amount = spIn.getAsString(PARAM_KEY_AMOUNT);
			String senderMember = spIn.getAsStringNotFound(PARAM_KEY_SENDER_MEMBER);
			
			// From message SP
			String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
						
			String mbrCodesFromGp = CacheUtil.getGeneralParamByKeyCode("MBR_CODES_FOR_TRANSFER_TVS_EC_ISINS", "TVS,MTO").getKeyValue();
			List<String> memberList = Arrays.asList(mbrCodesFromGp.trim().split(","));
			if (!memberList.contains(senderMember)) {
				throw new KSPException(ErrorConstants.Y352_errorCode,"Gönderilen üye kodu ile transfer işlemi yapılamamaktadır.");
			}
			
			createInstruction(amount, addDefCode, isin, messageOid);

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static SP createInstruction(String amount, String addDefCode, String isin, String messageOid)
					throws KSPException {
		try {
			String reciverMbrOid = new MemberModel().findByMbrId(TAKASBANK_CODE).getObjid();
			String subAccountNo = CacheUtil.getGeneralParamValue(GENERAL_PARAM_TVS_TTTEH_SUB_ADD_DEF, ELTB);
			String todayStr = new MKKDateTime(true).toDateString();
			String instCode = TETEH;

			String fromPoolAccountNoOid = USUtil.getAccountOid(TAKASBANK_CODE, HESAP_ORG_MARKET_TTTAH);
			String toPoolAccountNoOid = USUtil.getAccountOid(TAKASBANK_CODE, HESAP_TTTEH);
			if (StringUtils.isBlank(fromPoolAccountNoOid) || StringUtils.isBlank(toPoolAccountNoOid)) {
				throw new KSPException(ErrorConstants.Y179_errorCode, "Hesap tanımlı olmalıdır.");
			}

			String isinMicOid = "";
			SP isinMicSp = new SP();
			isinMicSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicSp.put(PARAM_KEY_MIC, MICS_ELUS);
			isinMicSp.put(PARAM_KEY_ISIN, isin);
			isinMicSp = ServiceExecuter.execute(isinMicSp);
			if (!isinMicSp.isEmpty()) {
				isinMicOid = isinMicSp.get(PARAM_KEY_ISIN_MIC_OID).toString();
			} else {
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { MICS_ELUS, isin });
			}

			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			addDefCodeSP.put("ADD_DEF_CODE", addDefCode);
			addDefCodeSP = ServiceExecuter.execute(addDefCodeSP);
			if (addDefCodeSP.isEmpty()) {
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });
			}
			String addDefCodeOid = addDefCodeSP.getAsString("ADD_DEF_OID");

			SP instructionSP = new SP();
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instructionSP.put(PARAM_KEY_MKK_INST_ID,               USUtil.getTalimatID());
			instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO,           String.valueOf(BigDecimal.ONE));
			instructionSP.put(PARAM_KEY_MKK_INST_DATE,             todayStr);
			instructionSP.put(PARAM_KEY_MKK_INST_TIME,             new MKKDateTime(false).toTimeString());
			instructionSP.put(PARAM_KEY_MKK_INST_STATUS,           ANLIK);
			instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT,           new BigDecimal(amount));
			instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER,        new BigDecimal(amount));
			instructionSP.put(PARAM_KEY_MKK_INST_PIECED,           HAYIR);
			instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY,         new BigDecimal(TALIMAT_ONCELIK_DORT));
			instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID,         USUtil.findInstructionCode(instCode).getAsString(PARAM_KEY_MKK_INST_CODE_OID));
			instructionSP.put(PARAM_KEY_MKK_INST_START_DATE,       todayStr);
			instructionSP.put(PARAM_KEY_MKK_INST_END_DATE,         todayStr); 
			instructionSP.put(PARAM_KEY_MKK_INST_START_TIME,       DEFAULT_INST_START_TIME);
			instructionSP.put(PARAM_KEY_MKK_INST_END_TIME,         DEFAULT_INST_END_TIME);
			instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
			instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID,      isinMicOid);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID,  reciverMbrOid);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID,    reciverMbrOid);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID,     fromPoolAccountNoOid);
			instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID,       toPoolAccountNoOid);
			instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID,     USUtil.getSubAccountFromCode(ALT_HESAP_SERBEST));
			instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID,       USUtil.getSubAccountFromCode(subAccountNo));
			instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY,     BigDecimal.ONE);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO,       BigDecimal.ONE);
			instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID,       messageOid);

			return ServiceExecuter.execute(instructionSP);
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}
