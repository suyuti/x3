/*
 * Created on 12.May.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage.tvs;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
public class YB22WS {
	/**
	 * YB22 OTOMATİK BLOKAJ TALİMATININ ALINMASI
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
		tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage = invBlockageBody
				.getAutoBlockage();

		try {
			SP spinOrder = new SP();
			spinOrder.putAll(spIn);
			spinOrder.setServiceName(MksServiceEnum.YB_OTO_BLOCKAGE_INSTRUCTION);
			String blockageClass = getBlockageClass(autoBlockage);
			String blkStartDate = "", blkEndDate = "";

			if (StringUtils.isNotEmpty(autoBlockage.getBlockageStartDate()))
				blkStartDate = autoBlockage.getBlockageStartDate().toString();
			else
				throw new KSPException(ErrorConstants.YB08_errorCode, "Blokaj Başlangıç Tarihi tanımlanmalıdır.");

			if (StringUtils.isNotEmpty(autoBlockage.getBlockageEndDate()))
				blkEndDate = autoBlockage.getBlockageEndDate().toString();
			else
				throw new KSPException(ErrorConstants.YB08_errorCode, "Blokaj Bitiş Tarihi tanımlanmalıdır.");

			if (!MKKDateTimeUtil.isAfterDate(new MKKDateTime(blkEndDate), new MKKDateTime(blkStartDate)))
				throw new KSPException(ErrorConstants.T070_errorCode, "Blokaj Bitiş Tarihi Başlangıç Tarihinden Büyük olmalıdır.");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(blkStartDate), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T069_errorCode, "Blokaj Başlangıç Tarihi Bugüne Eşit yada Bugünden Büyük olmalıdır.");

			if (blockageClass.equals("1")) {
				spinOrder.put("DET_CLASS_CODE", getSecurityType(autoBlockage));
			}
			else if (blockageClass.equals("2")) {
				spinOrder.put("MIC", getMIC(autoBlockage));
				spinOrder.put("ISIN", getISIN(autoBlockage));
				spinOrder.put("ADD_DEF_CODE", getAddDefCode(autoBlockage));
			}
			else if (blockageClass.equals("3")) {
				spinOrder.put("MBR_ID", getMbrId(autoBlockage));
				spinOrder.put("DET_CLASS_CODE", getSecurityType(autoBlockage));
			}
			else if (blockageClass.equals("4")) {
				spinOrder.put("MBR_ID", getMbrId(autoBlockage));
				spinOrder.put("MIC", getMIC(autoBlockage));
				spinOrder.put("ISIN", getISIN(autoBlockage));
				spinOrder.put("ADD_DEF_CODE", getAddDefCode(autoBlockage));
			}
			else if (blockageClass.equals("5")) {
				spinOrder.put("MBR_ID", getMbrId(autoBlockage));
				spinOrder.put("ACC_NO", getAccountNo(autoBlockage));
				spinOrder.put("MIC", getMIC(autoBlockage));
				spinOrder.put("ISIN", getISIN(autoBlockage));
				spinOrder.put("ADD_DEF_CODE", getAddDefCode(autoBlockage));
				spinOrder.put("AMOUNT", getAmount(autoBlockage));
			}
			else
				throw new KSPException("Bilinmeyen Mesaj Türü Kodu");

			spinOrder.put("REG_NO", autoBlockage.getInvsRegNo().toString());
			spinOrder.put("BLK_START_DATE", blkStartDate);
			spinOrder.put("BLK_END_DATE", blkEndDate);
			spinOrder.put("BLOCKAGE_CLASS", blockageClass);
			spinOrder.put("BLOCKAGE_TYPE", autoBlockage.getBlockageType().toString());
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
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}

		return new SP();
	}

	/**
	 * MIC kodu kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getMIC(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (autoBlockage.isSetMIC())
			return autoBlockage.getMIC().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda MIC kodu tanımlanmalıdır.");
	}

	/**
	 * ISIN kodu kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getISIN(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (autoBlockage.isSetISIN())
			return autoBlockage.getISIN().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda ISIN kodu tanımlanmalıdır.");
	}

	/**
	 * Ek Tanım kodu kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getAddDefCode(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (autoBlockage.isSetSecAddDef())
			return autoBlockage.getSecAddDef().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Ek Tanım tanımlanmalıdır.");
	}

	/**
	 * Üye kodu kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getMbrId(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (autoBlockage.isSetInstCode())
			return autoBlockage.getInstCode().toString();
		else
			throw new KSPException(ErrorConstants.YB05_errorCode, "Mesajda Üye tanımlanmalıdır.");
	}

	/**
	 * Hesap No kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getAccountNo(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (autoBlockage.isSetInvsAccNo())
			return autoBlockage.getInvsAccNo().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Yatırımcı Hesap No tanımlanmalıdır.");
	}

	/**
	 * Kıymet Türü kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getSecurityType(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (autoBlockage.isSetSecurityType())
			return autoBlockage.getSecurityType().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Kıymet Türü tanımlanmalıdır.");
	}

	/**
	 * Adet kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getAmount(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (autoBlockage.isSetAmount())
			return autoBlockage.getAmount().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Adet tanımlanmalıdır.");
	}

	/**
	 * Blokaj Tür kodu kontrolü
	 * 
	 * @param autoBlockage
	 * @return
	 * @throws KSPException
	 */
	private static final String getBlockageClass(
			tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage)
					throws KSPException {
		if (StringUtils.isNotEmpty(autoBlockage.getBlockageClass()))
			return autoBlockage.getBlockageClass().toString();
		else
			throw new KSPException(ErrorConstants.YB07_errorCode, "Mesajda Blokaj Tür Kodu tanımlanmalıdır.");
	}
}
