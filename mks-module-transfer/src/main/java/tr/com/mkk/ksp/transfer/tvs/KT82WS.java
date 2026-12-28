/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument;

/**
 * @author dcopur
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class KT82WS {
	public static SP processMesssage(SP spIn) throws KSPException {

		tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage mess = null;

		String msgXml = spIn.getAsString("XML");
		mess = ((SecurityTransferMessageDocument) Tools.unmarshal(msgXml)).getSecurityTransferMessage();

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(TransferConstants.PURPOSE_GRANT_TRANSFER_PRIVILAGE)
				|| purpose.equals(TransferConstants.PURPOSE_REVOKE_TRANSFER_PRIVILAGE)) {

			int orderCount = mess.getSecurityTransferBody().getMbrStrategy().getUserInstructionStrategyArray().length;
			int forMbrCount = 0;

			for (int orderIndex = 0; orderIndex < orderCount; orderIndex++) {

				SP orderSP = new SP();
				SP spGv;

				try {
					tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy order = mess
							.getSecurityTransferBody().getMbrStrategy().getUserInstructionStrategyArray(orderIndex);

					forMbrCount = order.getForMemberArray().length;

					for (int j = 0; j < forMbrCount; j++) {
						orderSP.putAll(spIn);

						orderSP.put("ORDER_INDEX", j + 1);
						orderSP.put("KULLANICIADI", order.getUserCode().toString());
						orderSP.put("GONDERENUYE", order.getMember().toString());
						orderSP.put("ALANUYE", order.getForMemberArray(j).toString());

						SP userCodeSP = new SP();
						userCodeSP.put("USER_CODE", order.getUserCode().toString());
						userCodeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						userCodeSP = ServiceExecuter.execute(userCodeSP);

						SP senderUserSP = new SP();
						senderUserSP.put("USER_CODE", order.getUserCode().toString());
						senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						senderUserSP = ServiceExecuter.execute(senderUserSP);

						if (!userCodeSP.existsKey("USER_OID")) {
							throw new KSPException(ErrorConstants.MY12_errorCode, "kullanıcı kodu tanımlı olmalıdır");
						}

						if (!senderUserSP.existsKey("USER_OID")) {
							throw new KSPException(ErrorConstants.MY12_errorCode, "Gönderen kullanıcı kodu tanımlı olmalıdır");
						}
						if (!senderUserSP.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI)) {

							// 2. Yetki tanımlanan kullanıcının gönderen üyede
							// herhangi bir işlemi yapmaya yetkisi olmalıdır.
							// Hata Kodu = “MY28”

							SP privilage = new SP();
							privilage.put("USER_CODE", order.getUserCode().toString());
							privilage.put("MBR_ID", order.getMember().toString());
							privilage.put("MSG_FUNCTION", KSPConstants.KIYMET_TRANSFER);
							privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER);
							privilage = ServiceExecuter.execute(privilage);

							if (!privilage.get("HAS_AUTH").toBoolean()) {
								throw new KSPException(ErrorConstants.MY28_errorCode, "kullanıcı aynı üyede olmalı");
							}

						}
						SP senderSp = new SP();
						senderSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						senderSp.put("MEMBER_ID", order.getMember().toString());
						senderSp = ServiceExecuter.execute(senderSp);
						if (!senderSp.existsKey("MBR_OID")) {
							throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen üye kodu tanımlı olmalıdır");
						}

						SP msgType = new SP();
						// msgType.put("MSG_TYPE",
						// KSPConstants.KIYMET_TRANSFER);
						msgType.put("MSG_TYPE", order.getType());
						msgType.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE);
						msgType = ServiceExecuter.execute(msgType);

						if (!msgType.existsKey("MSG_TYPE_OID")) {
							throw new KSPException(ErrorConstants.MF09_errorCode, "", new String[] { order.getType() });
						}
						orderSP.put("MSG_TYPE_OID", msgType.getAsString("MSG_TYPE_OID"));
						orderSP.put("MBR_OID", senderSp.getAsString("MBR_OID"));
						orderSP.put("USER_OID", userCodeSP.getAsString("USER_OID"));

						if (purpose.equals(TransferConstants.PURPOSE_GRANT_TRANSFER_PRIVILAGE))
							orderSP.setServiceName(MksServiceEnum.TRANSFER_GRANT_TRANSFER_PRIVILAGE);
						if (purpose.equals(TransferConstants.PURPOSE_REVOKE_TRANSFER_PRIVILAGE))
							orderSP.setServiceName(MksServiceEnum.TRANSFER_REVOKE_TRANSFER_PRIVILAGE);

						spGv = ServiceExecuter.execute(orderSP);

						spGv.putAll(orderSP);

					}
				}
				catch (Exception e) {
					ExceptionHandler.throwException(e);
				}

			} // end for loop

		}

		return new SP();
	}

}
