/*
 * Created on 14.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.tvs;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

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
public class SV20WS {

	/**
	 *
	 * Web Servis: SV20 SV SÖZLEŞMELERİNİ GÖNDER Şartlı virman sözleşme bilgileri girişiyle berabar takasa tanımlama bilgileri de gönderilebilir. Eğer takasa tanımlılık yapılırsa
	 * SV26.processOrder_CLRD_DVP_REQUEST(SP spIn) metodu çağrılır. Takasa tanımlılıkta hata alınırsa sözleşme girişinde yapılan işlemler geri alınmaz.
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

		tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody transferBody = mess
				.getDVPTransferBody();
		int orderCount = transferBody.getDVPTransferTakasbankArray().length;
		int orderIndex = 0;

		try {
			Set s = new HashSet();
			for (int i = 0; i < orderCount; i++)
				if (!s.add(mess.getDVPTransferBody().getDVPTransferTakasbankArray(i).getOrderSeqNo().toString()))
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
			ExceptionHandler.throwException(e);
		}

		String clrdMbrId = "";
		BigDecimal clrdSecUnit = new BigDecimal(0);

		String version = "";

		if (mess.getRootMsg().getVersion() != null)
			version = mess.getRootMsg().getVersion().toString();

		spIn.put("VERSION", version);

		SP spInst = null;

		while (orderIndex < orderCount) {
			try {
				tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank orderMsg = transferBody
						.getDVPTransferTakasbankArray(orderIndex);
				spIn.put("ORDER_INDEX", orderMsg.getOrderSeqNo().toString());
				if (orderMsg.isSetClrdInstCode()) {
					spIn.put("CLRD_MBR_ID", orderMsg.getClrdInstCode().toString());
					clrdMbrId = orderMsg.getClrdInstCode().toString();
				}
				else
					spIn.put("CLRD_MBR_ID", "");

				if (orderMsg.isSetClrdAmount()) {
					spIn.put("CLRD_SEC_UNIT", orderMsg.getClrdAmount());
					clrdSecUnit = new BigDecimal(orderMsg.getClrdAmount().toString());
				}
				else
					spIn.put("CLRD_SEC_UNIT", BigDecimal.ZERO);
				
				spIn.put("CONTRACT_NO", orderMsg.getDVPContractNo().toString());
				spIn.put("ISIN", orderMsg.getISIN().toString());
				spIn.put("MIC", orderMsg.getMIC().toString());
				spIn.put("RCV_ACC_NO", orderMsg.getRcvInvsAccNo().toString());
				spIn.put("RCV_SUB_ACC_NO", orderMsg.getRcvInvsSubAccNo().toString());
				spIn.put("RCV_MBR_ID", orderMsg.getRcvInstCode().toString());
				spIn.put("SEC_ADD_DEF", orderMsg.getSecAddDef().toString());
				spIn.put("SEC_UNIT", orderMsg.getAmount());
				spIn.put("SDR_ACC_NO", orderMsg.getSendInvsAccNo().toString());
				spIn.put("SDR_SUB_ACC_NO", orderMsg.getSendInvsSubAccNo().toString());
				spIn.put("SDR_MBR_ID", orderMsg.getSendInstCode().toString());
				spIn.put("VALOR_DATE", orderMsg.getValueDate().toString());
				spIn.put("IS_PIECE_BLOCKAGE", orderMsg.getIsPieceBlockage().toString());
				if (orderMsg.isSetMarketContractId())
					spIn.put("TB_ORDER_SEQ", null != orderMsg.getMarketContractId() ? orderMsg.getMarketContractId().toString() : "");
				else
					spIn.put("TB_ORDER_SEQ", "");
				spIn.setServiceName(MksServiceEnum.SV_WS_TRANSFER_TAKASBANK_INSERT_ORDER);

				spInst = ServiceExecuter.execute(spIn);

				if (clrdMbrId != null && clrdSecUnit.compareTo(new BigDecimal(0)) == 1) {
					try {
						spIn.setServiceName(MksServiceEnum.SV_WS_CLRD_DVP_REQUEST);
						ServiceExecuter.executeInNewTx(spIn);

						/**
						 * Başarılı bildirim çıkacak
						 */
						makeNotificationForRequestLinkDVP(spIn, null);
					}
					catch (Exception e) {
						/**
						 * Takasa tanımlılık talepte hata alınması durumunda sözleşme için oluşturulan SVBLK talimatıın durumu BK olarak güncellenir. Takasa tanımlılık talep işlemlerinde bildirim
						 * sistemine iki kayıt gönderilir. Bir tanesi işlemin yapıldığına dair. Diğeri üye ve yatırımcı borç/alacak bilgileri için. Hatalı durumlarda borç/alacak bilgileri 0 olarak
						 * dönülür. Bu durun bildirim şablonlarında düzenlendi.
						 */
						DVPUtil.updateInstStat(spIn.getAsString("MESSAGE_OID"), spInst.getAsString("MKK_INST_OID"), KSPConstants.BEKLEYEN, null);

						/**
						 * Hatalı bildirim çıkacak PURPOSE_REQUEST_LINK_DVP ile
						 */
						makeNotificationForRequestLinkDVP(spIn, e);
					}
				}
			}
			catch (Exception e) {
				DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spIn);
				ExceptionHandler.throwException(e);
			}
			++orderIndex;
		}
		return new SP();
	}

	private static void makeNotificationForRequestLinkDVP(SP spIn, Throwable e) throws KSPException {
		spIn.remove("MSG_FUNCTION_OID");
		spIn.put("TYPE", KSPConstants.SARTLI_VIRMAN);
		spIn.put("PURPOSE", DVPConstants.PURPOSE_REQUEST_LINK_DVP);

		if (e != null)
			DVPUtil.makeNotificationNewTx(new KSPException(e).getCode(), spIn);
		else
			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
	}
}
