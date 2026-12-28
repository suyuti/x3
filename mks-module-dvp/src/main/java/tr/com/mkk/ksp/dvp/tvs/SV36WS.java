/*
 * Created on 26.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.tvs;

import java.util.HashSet;
import java.util.Set;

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
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class SV36WS {
	/**
	 * Web Servis : SV36 SV SÖZLEŞME İPTAL ET(GİRİŞ)
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageEntry(SP spIn) throws KSPException {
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

		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract cancelDVPContract = mess
				.getDVPTransferBody().getCancelDVPContract();
		int orderCount = cancelDVPContract.getCancelDVPContractEntryArray().length;
		int orderIndex = 0;

		try {
			Set s = new HashSet();
			for (int i = 0; i < orderCount; i++)
				if (!s.add(mess.getDVPTransferBody().getCancelDVPContract().getCancelDVPContractEntryArray(i).getOrderSeqNo().toString()))
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
			ExceptionHandler.throwException(e);
		}
		while (orderIndex < orderCount) {
			try {
				tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry cancelDVPContractEntry = cancelDVPContract
						.getCancelDVPContractEntryArray(orderIndex);
				spIn.put("VALOR_DATE", cancelDVPContractEntry.getValueDate().toString());
				spIn.put("CONTRACT_NO", cancelDVPContractEntry.getDVPContractNo().toString());
				spIn.put("REASON", cancelDVPContractEntry.getExplanation().toString());
				spIn.put("ORDER_INDEX", cancelDVPContractEntry.getOrderSeqNo().toString());
				spIn.setServiceName(MksServiceEnum.SV_SV36_CANCELCONTRACT_NEW);

				ServiceExecuter.execute(spIn);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
				ExceptionHandler.throwException(e);
			}

			++orderIndex;
		}

		return new SP();
	}

	/**
	 * Web Servis : SV36 SV SÖZLEŞME İPTAL ET(ONAY-İPTAL)
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessageRefuseApprove(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage mess = null;

		try {
			mess = ((DVPTransferMessageDocument) Tools.unmarshal(xmlMessage)).getDVPTransferMessage();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract cancelDVPContract = mess
				.getDVPTransferBody().getCancelDVPContract();
		int msgCount = cancelDVPContract.getProcessCancelDVPContractArray().length;
		int msgIndex = 0;
		String purpose = "";

		String version = "";

		if (mess.getRootMsg().getVersion() != null)
			version = mess.getRootMsg().getVersion().toString();

		spIn.put("VERSION", version);

		Set s = new HashSet();
		while (msgIndex < msgCount) {
			try {
				tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract processCancelDVPContract = cancelDVPContract
						.getProcessCancelDVPContractArray(msgIndex);
				purpose = processCancelDVPContract.getPurpose().toString();
				int orderCount = processCancelDVPContract.getProcessCancelDVPContractOrderArray().length;
				for (int i = 0; i < orderCount; i++)
					if (!s.add(processCancelDVPContract.getProcessCancelDVPContractOrderArray(i).getOrderSeqNo().toString()))
						throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
				ExceptionHandler.throwException(e);
			}

			++msgIndex;
		}

		msgIndex = 0;
		while (msgIndex < msgCount) {
			try {
				tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract processCancelDVPContract = cancelDVPContract
						.getProcessCancelDVPContractArray(msgIndex);
				purpose = processCancelDVPContract.getPurpose().toString();
				int orderCount = processCancelDVPContract.getProcessCancelDVPContractOrderArray().length;
				int orderIndex = 0;

				while (orderIndex < orderCount) {
					tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder processCancelDVPContractOrder = processCancelDVPContract
							.getProcessCancelDVPContractOrderArray(orderIndex);
					spIn.put("VALOR_DATE", processCancelDVPContractOrder.getValueDate().toString());
					spIn.put("CONTRACT_NO", processCancelDVPContractOrder.getRelatedContractNo().toString());
					spIn.put("ORDER_INDEX", processCancelDVPContractOrder.getOrderSeqNo().toString());
					if (processCancelDVPContractOrder.isSetExplanation())
						spIn.put("REASON", processCancelDVPContractOrder.getExplanation().toString());

					if (purpose.equals("A"))
						spIn.setServiceName(MksServiceEnum.SV_SV36_CANCELCONTRACT_APPROVE);
					else
						spIn.setServiceName(MksServiceEnum.SV_SV36_CANCELCONTRACT_REFUSE);

					ServiceExecuter.execute(spIn);
					++orderIndex;
				}

			}
			catch (Exception e) {
				DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
				ExceptionHandler.throwException(e);
			}
			++msgIndex;
		}

		return new SP();
	}
}
