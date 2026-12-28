package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;

/**
 * @author memek
 *
 */

@Component(name = MksComponent.DVP)
public class SV121 {
	/**
	 * <b>Servis adi: </b>SV121_DVP_UPDATE_BLOCAGE
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SV121_DVP_UPDATE_BLOCAGE)
	public SP updateDVPBlocage(SP spIn) throws KSPException {
		String contractNo = spIn.getAsString("CONTRACT_NO");
		String senderMember = spIn.getAsString("SENDER_MEMBER");
		String isPieceBlockage = spIn.getAsString("IS_PIECE_BLOCKAGE");
		BigDecimal instAmount = spIn.get("SEC_UNIT").toBigDecimal();

		SP spOut = new SP();
		try {
			DVPContract  dvpContract = DVPUtil.getDVPContractByContractNoWithoutSLStat(contractNo);
			if (dvpContract == null)
				throw new KSPException(ErrorConstants.SV37_errorCode, "Girilen sözleşme numarası sistemde tanımlı olmalıdır");

			// Create Instruction
			SP instructionSP = new SP();
			instructionSP.put("STATUS", KSPConstants.ANLIK_BAKIYE_KADAR);
			instructionSP.put("DVP_CONTRACT_OID", dvpContract.getObjid());
			instructionSP.put("MBR_TYPE_CODE", DVPUtil.call_ACCOUNT_GET_MEMBER(senderMember, "", "").getAsString("MBR_TYPE_CODE"));
			instructionSP.put("IS_PIECE_BLOCKAGE", isPieceBlockage);
			instructionSP.put("INST_AMOUNT", instAmount);
			SV18.createInstruction(instructionSP);

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}