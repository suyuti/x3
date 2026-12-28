/*
 * Created on 17.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.tvs;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 *
 */
public class SV22WS implements DVPConstants {

	/**
	 * 
	 * Web Servis : SV22 SV GERÇEKLEŞTİRME-TAKASBANK
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");

		MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage basladi!");

		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage mess = null;

		try {
			mess = ((DVPTransferMessageDocument) Tools.unmarshal(xmlMessage)).getDVPTransferMessage();
			MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage xml unmarshal edildi!");
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			throw new KSPException(ErrorConstants.X001_errorCode, "");
		}

		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP makeDVPMsg = null;
		int orderCount = 0;
		int orderIndex = 0;
		String chainNo = "";
		String cashTransfer;

		try {

			MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage validasyon basladi!");

			makeDVPMsg = mess.getDVPTransferBody().getMakeDVP();
			orderCount = makeDVPMsg.getMakeDVPOrderArray().length;

			Set s = new HashSet();
			for (int i = 0; i < orderCount; i++)
				if (!s.add(mess.getDVPTransferBody().getMakeDVP().getMakeDVPOrderArray(i).getOrderSeqNo().toString()))
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");

			MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage validasyon bitti!");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
			ExceptionHandler.throwException(e);
		}
		boolean mkkFinished = false;

		try {
			String version = "";

			spIn.put("SENDER_REF", mess.getRootMsg().getSenderReference().toString());

			if (mess.getRootMsg().getVersion() != null)
				version = mess.getRootMsg().getVersion().toString();

			spIn.put("VERSION", version);

			spIn.put("MIC", makeDVPMsg.getMIC().toString());
			spIn.put("ISIN", makeDVPMsg.getISIN().toString());
			spIn.put("SEC_ADD_DEF", makeDVPMsg.getSecAddDef().toString());
			spIn.put("VALOR_DATE", makeDVPMsg.getValueDate().toString());
			if (makeDVPMsg.isSetChainNo()) {
				chainNo = makeDVPMsg.getChainNo().toString();
			}

			if (makeDVPMsg.isSetCashTransfer()) {
				cashTransfer = makeDVPMsg.getCashTransfer().toString();
			}
			else {
				cashTransfer = CASH_TRANSFER_YES;
			}

			if (StringUtils.isNotEmpty(makeDVPMsg.getLastExecutionTime()))
				spIn.put("LAST_EXECUTION_TIME", makeDVPMsg.getLastExecutionTime().toString());
			else
				spIn.put("LAST_EXECUTION_TIME", "");

			while (orderIndex < orderCount) {
				tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder orderMsg = makeDVPMsg
						.getMakeDVPOrderArray(orderIndex);

				String sender = orderMsg.getSendInstCode().toString();
				String receiver = orderMsg.getRcvInstCode().toString();

				spIn.put("ORDER_INDEX", orderMsg.getOrderSeqNo().toString());
				if (orderMsg.isSetClrdAmount())
					spIn.put("CLRD_AMOUNT", orderMsg.getClrdAmount());
				else
					spIn.put("CLRD_AMOUNT", BigDecimal.ZERO);
				
				if (orderMsg.isSetClrdInstCode())
					spIn.put("CLRD_MBR_ID", orderMsg.getClrdInstCode().toString());
				else
					spIn.put("CLRD_MBR_ID", "");

				if (!orderMsg.getDVPContractNo().toString().equals("0"))
					spIn.put("CONTRACT_NO", orderMsg.getDVPContractNo().toString());
				else
					spIn.put("CONTRACT_NO", "");

				spIn.put("ORDER_NO", orderMsg.getOrderSeqNo().toString());
				spIn.put("RCV_ACC_NO", orderMsg.getRcvInvsAccNo().toString());
				spIn.put("RCV_SUB_ACC_NO", orderMsg.getRcvInvsSubAccNo().toString());
				spIn.put("RCV_MBR_ID", receiver);
				spIn.put("SEC_UNIT", orderMsg.getAmount());
				spIn.put("SDR_ACC_NO", orderMsg.getSendInvsAccNo().toString());
				spIn.put("SDR_SUB_ACC_NO", orderMsg.getSendInvsSubAccNo().toString());
				spIn.put("SDR_MBR_ID", sender);

				/**
				 * Normal Şartlı virman işlemleri ve zincir işlemlerini ayırmak için aşağıdaki karşılaştırmalar yapılarak CHAIN_NO gönderiyoruz yada remove ediyoruz.
				 */
				if (!chainNo.equals("") && sender.equals(receiver))
					spIn.put("CHAIN_NO", makeDVPMsg.getChainNo().toString());

				if (!chainNo.equals("") && !sender.equals(receiver) && spIn.existsKey("CHAIN_NO"))
					spIn.remove("CHAIN_NO");

				spIn.setServiceName(MksServiceEnum.SV_WS_TAKASBANK_REALIZE);

				MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
						+ " : emir icin SV_WS_TAKASBANK_REALIZE servisi cagrilmaya baslandi!");

				ServiceExecuter.execute(spIn);

				MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
						+ " : emir icin SV_WS_TAKASBANK_REALIZE servisi cagirimi bitti!");

				++orderIndex;
			}

			mkkFinished = true;
			/**
			 * Pr_SrvSozlesmeGerceklestir prosedürü TVS gerçekleştirmesi yapılması parametresi "Y" ise ve zincir numarası gönderildi ise bir kere gönderilmedi ise her order için çağrılıyor.
			 */
			String purpose = spIn.getAsString("PURPOSE");

			if (CASH_TRANSFER_YES.equals(cashTransfer)) {
				if (purpose != null && purpose.equals(KSPConstants.PURPOSE_TAKASBANK_REALIZE_BB)) {
					orderIndex = 0;
					while (orderIndex < orderCount) {
						tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder orderMsg = makeDVPMsg
								.getMakeDVPOrderArray(orderIndex);
						spIn.put("ORDER_SEQ_NO", orderMsg.getOrderSeqNo().toString());
						spIn.setServiceName(MksServiceEnum.SV_CALL_TAKAS_TAHVIL_SVRGRUP_PROC);
						MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
								+ " : emir icin SV_CALL_TAKAS_TAHVIL_SVRGRUP_PROC servisi cagirilmaya basladi!");
						ServiceExecuter.execute(spIn);
						MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
								+ " : emir icin SV_CALL_TAKAS_TAHVIL_SVRGRUP_PROC servisi cagirilma bitti!");
						DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
						++orderIndex;
					}
				}
				else if (makeDVPMsg.isSetChainNo()) {
					spIn.put("CHAIN_NO", makeDVPMsg.getChainNo().toString());
					MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
							+ " : emir icin zincir var SV_CALL_TAKAS_DVP_PROC servisi cagirilmaya basladi!");
					spIn.setServiceName(MksServiceEnum.SV_CALL_TAKAS_DVP_PROC);
					ServiceExecuter.execute(spIn);
					MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
							+ " : emir icin zincir var SV_CALL_TAKAS_DVP_PROC servisi cagirilma bitti!");
					/**
					 * Zincir işlemlerinde Bildirim sistemine ORDER_INDEX olarak zincir numarası gönderilir.
					 */
					spIn.put("ORDER_INDEX", makeDVPMsg.getChainNo().toString());
					DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
				}
				else {
					orderIndex = 0;
					while (orderIndex < orderCount) {
						tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder orderMsg = makeDVPMsg
								.getMakeDVPOrderArray(orderIndex);

						spIn.put("ORDER_INDEX", orderMsg.getOrderSeqNo().toString());
						spIn.put("CONTRACT_NO", orderMsg.getDVPContractNo().toString());
						spIn.remove("CHAIN_NO");
						MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
								+ " : emir icin SV_CALL_TAKAS_DVP_PROC servisi cagirilmaya basladi!");
						spIn.setServiceName(MksServiceEnum.SV_CALL_TAKAS_DVP_PROC);
						ServiceExecuter.execute(spIn);
						MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage " + orderIndex
								+ " : emir icin SV_CALL_TAKAS_DVP_PROC servisi cagirilma bitti!");
						DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

						++orderIndex;
					}
				}
			}
			else {
				DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			if (!chainNo.equals(""))
				spIn.put("ORDER_INDEX", chainNo);
			spIn.put("ERROR_DETAILS_DVP", e.getMessage());
			try {
				DVPUtil.makeNotificationNewTx(new KSPException(e).getCode(), spIn);
				mkkFinished = false;
			}
			catch (Exception e1) {
				if (mkkFinished)
					throw new KSPException(ErrorConstants.SVR0_errorCode, "TakasBank Prosedür hatası");
			}
			if (!mkkFinished)
				ExceptionHandler.throwException(e);
		}
		finally {
			MkkLogger.log(MkkLevel.INFO, "Referans : " + spIn.getAsString("SENDER_REFERENCE") + " SV22WS processMessage bitti!");
		}
		return new SP();
	}
}
