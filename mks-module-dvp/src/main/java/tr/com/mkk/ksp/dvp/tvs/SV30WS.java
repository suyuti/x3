/*
 * Created on 19.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 *
 */
public class SV30WS {

	/**
	 * 
	 * Web Servis : SV30 SV TAKAS ALACAK DAĞITIMI YAP
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage mess = null;

		try {
			mess = ((DVPTransferMessageDocument) Tools.unmarshal(xmlMessage)).getDVPTransferMessage();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		String version = "";

		if (mess.getRootMsg().getVersion() != null)
			version = mess.getRootMsg().getVersion().toString();

		spIn.put("VERSION", version);

		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation dvpCreditAllocMsg = mess
				.getDVPTransferBody().getDVPCreditAllocation();

		try {
			spIn.put("ORDER_INDEX", dvpCreditAllocMsg.getOrderSeqNo().toString());
			spIn.put("AMOUNT", dvpCreditAllocMsg.getAmount());
			spIn.put("CONTRACT_NO", dvpCreditAllocMsg.getDVPContractNo().toString());
			spIn.put("ACC_NO", dvpCreditAllocMsg.getRcvInvsAccNo().toString());
			spIn.put("SUB_ACC_NO", dvpCreditAllocMsg.getRcvInvsSubAccNo().toString());
			spIn.put("ISIN", dvpCreditAllocMsg.getISIN().toString());
			spIn.put("MIC", dvpCreditAllocMsg.getMIC().toString());
			spIn.put("MBR_ID", dvpCreditAllocMsg.getRcvMbrCode().toString());
			spIn.put("SDR_MBR_ID", dvpCreditAllocMsg.getSendMbrCode().toString());
			spIn.put("SEC_ADD_DEF", dvpCreditAllocMsg.getSecAddDef().toString());
			spIn.put("SETT_DATE", dvpCreditAllocMsg.getSettDate().toString());
			spIn.setServiceName(MksServiceEnum.SV_WS_DVP_CRED_ALLOC);

			ServiceExecuter.execute(spIn);

		}
		catch (Exception e) {
			DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}
