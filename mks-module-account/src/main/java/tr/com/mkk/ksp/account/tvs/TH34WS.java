/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.tvs;

import tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH34WS implements KSPConstants, ErrorConstants {

	public static SP updateAddress(SP spIn) throws KSPException {
		try {

			String msgXml = spIn.getAsString("XML");
			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage mess = ((AccountMessageDocument) Tools
					.unmarshal(msgXml)).getAccountMessage();

			tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress updateAddress[] = mess
					.getAccountBody().getUpdateAddressArray();

			// PROCESS ORDERS.
			for (int orderIndex = 0; orderIndex < updateAddress.length; ++orderIndex) {
				tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress order = updateAddress[orderIndex];

				spIn.put("ORDER_INDEX", orderIndex);
				spIn.put("MEMBER_ID", order.getInstCode().toString());
				spIn.put("ACC_NO", order.getInvsAccNo().toString());
				spIn.put("MKK_SICIL_NO", order.getCRIRegNo().toString());
				for (int i = 0; i < order.getAddressArray().length; i++) {
					tr.com.mkk.ksp.common.message.v0005.AddressType address = (tr.com.mkk.ksp.common.message.v0005.AddressType) order
							.getAddressArray()[i];
					spIn.put("ADRES_IRTIBAT_ADRES_TURU", address.getAddresType().toString());
					spIn.put("ADRES_IRTIBAT_TEL_N0", address.getTelephoneNumber().toString());
					spIn.put("ADRES_IRTIBAT_CEP_N0", address.getCellTelephoneNumber().toString());
					spIn.put("ADRES_IRTIBAT_FAX_N0", address.getFaxNumber().toString());

					spIn.put("ADRES_IRTIBAT_EMAIL1", address.getEmail1().toString());
					spIn.put("ADRES_IRTIBAT_ULKE", address.getCountryCode().toString());
					if (address.getCountryCode().toString().equals(TURKIYE)) {
						spIn.put("ADRES_IRTIBAT_IL", address.getCity().toString());
						spIn.put("ADRES_IRTIBAT_MAHALLE", address.getDistrict().toString());
					}
					else {
						spIn.put("ADRES_IRTIBAT_YABANCI_IL", address.getCity().toString());
						spIn.put("ADRES_IRTIBAT_YABANCI_BOLGE", address.getDistrict().toString());
					}

					spIn.put("ADRES_IRTIBAT_SEMT", address.getWard().toString());
					spIn.put("ADRES_IRTIBAT_POSTA_KODU", address.getPostalCode().toString());
					spIn.put("ADRES_IRTIBAT_ILCE", address.getTownship().toString());

					spIn.put("ADRES_IRTIBAT_ADRES1", address.getAddressPartOne().toString());
					spIn.put("ADRES_IRTIBAT_ADRES2", address.getAddressPartSecond().toString());
					spIn.put("ADRES_IRTIBAT_ADRES3", address.getAddressPartThird().toString());
				}
				try {
					spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ADDRESS);
					ServiceExecuter.execute(spIn);
				}
				catch (KSPException e) {
					spIn.put("ERROR_CODE", e.getCode());
					spIn.put("ERROR_DETAILS", e.getMessage());
					spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(spIn);
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}
