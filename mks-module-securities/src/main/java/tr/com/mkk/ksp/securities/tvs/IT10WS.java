package tr.com.mkk.ksp.securities.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.UsufructConstants;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;
import tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * İntifa ekleme web servis sınıfı
 * 
 * @author Özlem Ataş
 */
public class IT10WS {
	/**
	 * xml mesajı parse edilerek ilgili servis çağrılır
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 */
	public static SP processMesssage(SP spIn) throws KSPException {

		// Get Message
		tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct mess = null;
		try {
			String msgXml = spIn.getAsString("XML");
			mess = ((UsusfructDocument) Tools.unmarshal(msgXml)).getUsusfruct();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			UsufructUtil.call_NOTIFICATIONInNewTx(spIn, "0", ErrorConstants.X001_errorCode, "Xml Format Hatası!!!");
			throw e;

		}

		String purpose = spIn.getAsString(UsufructConstants.MESSAGE_PURPOSE);

		if (purpose.equals(ITWS.PURPOSE_NEW_USUFRUCT)) {

			// Mesaja ilişkin bilgiler
			SP ususfructSP = new SP();
			String orderNo = "";

			try {
				tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct ususfruct = mess
						.getUsusfructBody().getNewUsusfruct();

				ususfructSP.putAll(spIn);

				ususfructSP.put(UsufructConstants.ORDER_INDEX, "1");
				ususfructSP.put(UsufructConstants.OWNER_ACC_MBR, ususfruct.getInstCode().toString());
				ususfructSP.put(UsufructConstants.OWNER_ACC_ID, ususfruct.getInvsAccNo().toString());
				ususfructSP.put(UsufructConstants.USUFRUCT_CONTENT, ususfruct.getExtent().toString());
				ususfructSP.put(UsufructConstants.VADESI, ususfruct.getMaturity().toString());
				ususfructSP.put(UsufructConstants.MIC, ususfruct.getMIC().toString());
				ususfructSP.put(UsufructConstants.ISIN, ususfruct.getISIN().toString());
				ususfructSP.put(UsufructConstants.ADD_DEF_CODE, ususfruct.getSecAddDef().toString());
				ususfructSP.put(UsufructConstants.ADET, ususfruct.getAmount().toString());
				ususfructSP.put(UsufructConstants.USUFRUCT_MBR_ID, ususfruct.getUsusfructInstCode().toString());
				ususfructSP.put(UsufructConstants.USUFRUCT_ACC_ID, ususfruct.getUsusfructInvsAccNo().toString());

				// sorulacak
				int ownerCount = ususfruct.getOwnerArray().length;
				SP investorsSp = new SP();
				tr.com.mkk.ksp.securities.message.usufruct.v0005.UsusfructDocument.Ususfruct.UsusfructBody.NewUsusfruct.Owner ownerInfo[] = ususfruct
						.getOwnerArray();

				for (int k = 0; k < ownerCount; k++) {
					investorsSp.put(UsufructConstants.SICIL_TABLOSU, k, UsufructConstants.REG_NO, (ownerInfo[k].getInvsRegNo()).toString());
				}

				ususfructSP.putAll(investorsSp);
				ususfructSP.setServiceName(MksServiceEnum.USUFRUCT_NEW_USUFRUCT);

				ServiceExecuter.execute(ususfructSP);

				// Notification'a bildirim yapılacak...
				UsufructUtil.call_NOTIFICATION(ususfructSP, orderNo, ErrorConstants._0000_errorCode,
				        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
			catch (Exception e) {
				// Notification'a bildirim yapılacak...
				UsufructUtil.call_NOTIFICATIONInNewTx(ususfructSP, orderNo, new KSPException(e).getCode(), new KSPException(e).getLocalizedMessage());
				ExceptionHandler.throwException(e);
			}
		}
		return new SP();
	}

}
