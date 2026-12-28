/*
 * Created on 06.Mar.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.ivr.proxy;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument;
import tr.com.mkk.ksp.ivr.util.ServiceUtil;

public class PutAutoBlockageWs implements KSPConstants,
		ErrorConstants {

	/**
	 * INPUT: OUTPUT:
	 */
	public static SP process(SP spIn) throws KSPException {

		String msgXml = spIn.getAsString("XML");
		tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage msg = ((InvBlokageDocument) Tools.unmarshal(msgXml))
				.getInvBlokage();

		SP spOut = new SP();
		try {
			tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations ops = msg.getOperations();
			tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutAutoBlockage targetObj = ops
					.getPutAutoBlockage();
			String blockageClass = targetObj.getBlockageClass().toString();
			String blkStartDate = "", blkEndDate = "";

			boolean isElus = false;
			SP secClassSP = ServiceUtil.getSecClassByIsin(targetObj.getISIN());
			if (secClassSP != null && secClassSP.existsKey("SEC_CLASS_CODE")
					&& StringUtils.equals(secClassSP.getAsString("SEC_CLASS_CODE"), KSPConstants.SECURITY_CLASS_CODE_EUS))
				isElus = true;

			if (StringUtils.isNotEmpty(targetObj.getBlockageStartDate()))
				blkStartDate = targetObj.getBlockageStartDate().toString();
			else
				throw new KSPException(ErrorConstants.YB08_errorCode,
						"Blokaj Başlangıç Tarihi tanımlanmalıdır.");

			if (StringUtils.isNotEmpty(targetObj.getBlockageEndDate()))
				blkEndDate = targetObj.getBlockageEndDate().toString();
			else
				throw new KSPException(ErrorConstants.YB08_errorCode,
						"Blokaj Bitiş Tarihi tanımlanmalıdır.");

			if (!MKKDateTimeUtil.isAfterDate(new MKKDateTime(blkEndDate), new MKKDateTime(blkStartDate)))
				throw new KSPException(ErrorConstants.T070_errorCode,
						"Blokaj Bitiş Tarihi Başlangıç Tarihinden Büyük olmalıdır.");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(blkStartDate), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T069_errorCode,
						"Blokaj Başlangıç Tarihi Bugüne Eşit yada Bugünden Büyük olmalıdır.");

			if (blockageClass.equals("1")) {
				spIn.put("DET_CLASS_CODE", targetObj.getSecurityType()
						.toString());
			}
			else if (blockageClass.equals("2")) {
				spIn.put("MIC", isElus ? KSPConstants.MICS_ELUS : targetObj.getMIC().toString());
				spIn.put("ISIN", targetObj.getISIN().toString());
				spIn
						.put("ADD_DEF_CODE", targetObj.getSecAddDef()
								.toString());
			}
			else if (blockageClass.equals("3")) {
				spIn.put("MBR_ID", targetObj.getInstCode().toString());
				spIn.put("DET_CLASS_CODE", targetObj.getSecurityType()
						.toString());
			}
			else if (blockageClass.equals("4")) {
				spIn.put("MBR_ID", targetObj.getInstCode().toString());
				spIn.put("MIC", isElus ? KSPConstants.MICS_ELUS : targetObj.getMIC().toString());
				spIn.put("ISIN", targetObj.getISIN().toString());
				spIn
						.put("ADD_DEF_CODE", targetObj.getSecAddDef()
								.toString());
			}
			else if (blockageClass.equals("5")) {
				spIn.put("MBR_ID", targetObj.getInstCode().toString());
				spIn.put("ACC_NO", targetObj.getInvsAccNo().toString());
				spIn.put("MIC", isElus ? KSPConstants.MICS_ELUS : targetObj.getMIC().toString());
				spIn.put("ISIN", targetObj.getISIN().toString());
				spIn
						.put("ADD_DEF_CODE", targetObj.getSecAddDef()
								.toString());
				spIn.put("AMOUNT", targetObj.getAmount().toString());
			}
			else
				throw new KSPException("Bilinmeyen Mesaj Türü Kodu");

			spIn.put("REG_NO", targetObj.getInvsRegNo().toString());
			spIn.put("BLK_START_DATE", blkStartDate);
			spIn.put("BLK_END_DATE", blkEndDate);
			spIn.put("BLOCKAGE_CLASS", blockageClass);
			spIn
					.put("BLOCKAGE_TYPE", targetObj.getBlockageType()
							.toString());
			spIn.put("ORDER_INDEX", "0");

			spIn.setServiceName(MksServiceEnum.YB_OTO_BLOCKAGE_INSTRUCTION);
			spOut = ServiceExecuter.execute(spIn);
			spOut.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spOut.put("EXPLANATION",
					"Blokaj işlemleri başarılı olarak gerçekleşmiştir");

		}
		catch (KSPException e) {
			spOut.put("ERROR_CODE", e.getCode());
			spOut.put("EXPLANATION", e.getSimpleMessage());
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}

		return spOut;
	}
}