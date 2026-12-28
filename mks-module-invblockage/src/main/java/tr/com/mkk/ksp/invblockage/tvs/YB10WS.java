/*
 * Created on 11.May.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage.tvs;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author osenkal
 *
 */
public class YB10WS {
	/**
	 * YB10 ANLIK YATIRIMCI BLOKAJI KOYMA-ÇÖZME
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMesssage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");

		tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage mess = ((InvBlockageMessageDocument) Tools
				.unmarshal(xmlMessage)).getInvBlockageMessage();

		tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody invBlockageBody = mess
				.getInvBlockageBody();
		tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage = invBlockageBody
				.getPutBlockage();

		try {
			SP spinOrder = new SP();
			spinOrder.putAll(spIn);
			spinOrder.setServiceName(MksServiceEnum.YB_SIM_INV_BLOCKAGE);
			String blockageClass = getBlockageClass(putBlockage);

			if (blockageClass.equals("1")) {
				spinOrder.put("SECURITY_TYPE", getSecurityType(putBlockage));
			}
			else if (blockageClass.equals("2")) {
				spinOrder.put("MIC", getMIC(putBlockage));
				spinOrder.put("ISIN", getISIN(putBlockage));
				spinOrder.put("ADD_DEF_CODE", getAddDefCode(putBlockage));
			}
			else if (blockageClass.equals("3")) {
				spinOrder.put("MBR_ID", getMbrId(putBlockage));
				spinOrder.put("SECURITY_TYPE", getSecurityType(putBlockage));
			}
			else if (blockageClass.equals("4")) {
				spinOrder.put("MBR_ID", getMbrId(putBlockage));
				spinOrder.put("MIC", getMIC(putBlockage));
				spinOrder.put("ISIN", getISIN(putBlockage));
				spinOrder.put("ADD_DEF_CODE", getAddDefCode(putBlockage));
			}
			else if (blockageClass.equals("5")) {
				spinOrder.put("MBR_ID", getMbrId(putBlockage));
				spinOrder.put("ACC_NO", getAccountNo(putBlockage));
				spinOrder.put("MIC", getMIC(putBlockage));
				spinOrder.put("ISIN", getISIN(putBlockage));
				spinOrder.put("ADD_DEF_CODE", getAddDefCode(putBlockage));
				spinOrder.put("AMOUNT", getAmount(putBlockage));
			}
			else
				throw new KSPException("Bilinmeyen Mesaj Türü Kodu");

			spinOrder.put("INV_REG_NO", putBlockage.getInvsRegNo().toString());
			spinOrder.put("BLOCKAGE_CLASS", blockageClass);
			spinOrder.put("BLOCKAGE_TYPE", putBlockage.getBlockageType().toString());
			spinOrder.put("ORDER_INDEX", "0");

			ServiceExecuter.executeInNewTx(spinOrder);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			spIn.put("ERROR_CODE", e.getCode());
			spIn.put("ERROR_DETAILS", e.getMessage());
			spIn.put("ORDER_INDEX", 0);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spIn);
			}
			catch (KSPException e1) {
				MkkLogger.log(MkkLevel.WARN, null, e1);
			}
		}

		return new SP();
	}

	/**
	 * MIC kodu kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */

	private static final String getMIC(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (putBlockage.isSetMIC())
			return putBlockage.getMIC().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda MIC kodu tanımlanmalıdır.");
	}

	/**
	 * ISIN kodu kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getISIN(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (putBlockage.isSetISIN())
			return putBlockage.getISIN().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda ISIN kodu tanımlanmalıdır.");
	}

	/**
	 * Ek Tanım kodu kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getAddDefCode(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (putBlockage.isSetSecAddDef())
			return putBlockage.getSecAddDef().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Ek Tanım tanımlanmalıdır.");
	}

	/**
	 * Üye kodu kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getMbrId(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (putBlockage.isSetInstCode())
			return putBlockage.getInstCode().toString();
		else
			throw new KSPException(ErrorConstants.YB05_errorCode, "Mesajda Üye tanımlanmalıdır.");
	}

	/**
	 * Hesap No kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getAccountNo(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (putBlockage.isSetInvsAccNo())
			return putBlockage.getInvsAccNo().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Yatırımcı Hesap No tanımlanmalıdır.");
	}

	/**
	 * Kıymet Türü kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getSecurityType(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (putBlockage.isSetSecurityType())
			return putBlockage.getSecurityType().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Kıymet Türü tanımlanmalıdır.");
	}

	/**
	 * Adet kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getAmount(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (putBlockage.isSetAmount())
			return putBlockage.getAmount().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Adet tanımlanmalıdır.");
	}

	/**
	 * Blokaj Tür kodu kontrolü
	 * 
	 * @param putBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getBlockageClass(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage)
					throws KSPException {
		if (StringUtils.isNotEmpty(putBlockage.getBlockageClass()))
			return putBlockage.getBlockageClass().toString();
		else
			throw new KSPException(ErrorConstants.YB03_errorCode, "Mesajda Blokaj Tür Kodu tanımlanmalıdır.");
	}
}
