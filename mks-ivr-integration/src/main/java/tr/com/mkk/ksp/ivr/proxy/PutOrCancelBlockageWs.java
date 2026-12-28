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
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument;
import tr.com.mkk.ksp.ivr.constant.IVRConstants;
import tr.com.mkk.ksp.ivr.util.ServiceUtil;

public class PutOrCancelBlockageWs implements KSPConstants,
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
			tr.com.mkk.ksp.invblokage.message.webservice.v0001.InvBlokageDocument.InvBlokage.Operations.PutOrCancelBlockage targetObj = ops
					.getPutOrCancelBlockage();
			String blockageClass = targetObj.getBlockageClass().toString();

			boolean isElus = false;
			SP secClassSP = ServiceUtil.getSecClassByIsin(targetObj.getISIN());
			if (secClassSP != null && secClassSP.existsKey("SEC_CLASS_CODE")
					&& StringUtils.equals(secClassSP.getAsString("SEC_CLASS_CODE"), KSPConstants.SECURITY_CLASS_CODE_EUS))
				isElus = true;

			if (blockageClass.equals("1")) {
				spIn.put("SECURITY_TYPE", targetObj.getSecurityType().toString());
			}
			else if (blockageClass.equals("2")) {
				spIn.put("MIC", isElus ? KSPConstants.MICS_ELUS : targetObj.getMIC().toString());
				spIn.put("ISIN", targetObj.getISIN().toString());
				String addDefCode = targetObj.getSecAddDef();
				if ("1".equals(addDefCode))
					addDefCode = "A";
				else if ("2".equals(addDefCode))
					addDefCode = "KH";
				spIn.put("ADD_DEF_CODE", addDefCode);
			}
			else if (blockageClass.equals("3")) {
				spIn.put("MBR_ID", targetObj.getInstCode().toString());
				spIn.put("SECURITY_TYPE", targetObj.getSecurityType().toString());
			}
			else if (blockageClass.equals("4")) {
				spIn.put("MBR_ID", targetObj.getInstCode().toString());
				spIn.put("MIC", isElus ? KSPConstants.MICS_ELUS : targetObj.getMIC().toString());
				spIn.put("ISIN", targetObj.getISIN().toString());
				String addDefCode = targetObj.getSecAddDef();
				if ("1".equals(addDefCode))
					addDefCode = "A";
				else if ("2".equals(addDefCode))
					addDefCode = "KH";
				spIn.put("ADD_DEF_CODE", addDefCode);
			}
			else if (blockageClass.equals("5")) {
				spIn.put("MBR_ID", targetObj.getInstCode().toString());
				spIn.put("ACC_NO", targetObj.getInvsAccNo().toString());
				spIn.put("MIC", isElus ? KSPConstants.MICS_ELUS : targetObj.getMIC().toString());
				spIn.put("ISIN", targetObj.getISIN().toString());
				String addDefCode = targetObj.getSecAddDef();
				if ("1".equals(addDefCode))
					addDefCode = "A";
				else if ("2".equals(addDefCode))
					addDefCode = "KH";
				spIn.put("ADD_DEF_CODE", addDefCode);
				spIn.put("AMOUNT", targetObj.getAmount().toString());
			}
			else
				throw new KSPException("Bilinmeyen Mesaj Türü Kodu");

			spIn.put("INV_REG_NO", targetObj.getInvsRegNo().toString());
			spIn.put("BLOCKAGE_CLASS", targetObj.getBlockageClass().toString());
			spIn.put("BLOCKAGE_TYPE", targetObj.getBlockageType().toString());
			spIn.put("ORDER_INDEX", "0");

			spIn.setServiceName(MksServiceEnum.YB_SIM_INV_BLOCKAGE);
			spOut = ServiceExecuter.execute(spIn);

			if (spOut.existsKey("AUTO_BLOCKAGE") && spOut.get("AUTO_BLOCKAGE").toBoolean()) {
				spOut.put("ERROR_CODE", ErrorConstants.IVR19_errorCode);
				spOut.put("EXPLANATION", "Blokaj koyma talimatınız gün sonu gerçekleşmesi için sisteme kayıt edilmiştir.");
			}
			else if (targetObj.getBlockageType().toString().equals(IVRConstants.INVESTOR_BLOCKAGE_CREATE)
					|| targetObj.getBlockageType().toString().equals(IVRConstants.INVESTOR_BLOCKAGE_AUTO_CREATE)) {
				spOut.put("ERROR_CODE", ErrorConstants.IVR17_errorCode);
				spOut.put("EXPLANATION", "Blokaj koyma işleminiz başarıyla gerçekleştirilmiştir");
			}
			else if (targetObj.getBlockageType().toString().equals(IVRConstants.INVESTOR_BLOCKAGE_CANCEL)
					|| targetObj.getBlockageType().toString().equals(IVRConstants.INVESTOR_BLOCKAGE_AUTO_CANCEL)) {
				spOut.put("ERROR_CODE", ErrorConstants.IVR18_errorCode);
				spOut.put("EXPLANATION", "Blokaj çözme işleminiz başarıyla gerçekleştirilmiştir");
			}
			else {
				spOut.put("ERROR_CODE", ErrorConstants._0000_errorCode);
				spOut.put("EXPLANATION", "Blokaj işlemleri başarılı olarak gerçekleşmiştir");
			}

		}
		catch (KSPException e) {
			spOut.put("ERROR_CODE", e.getCode());
			spOut.put("EXPLANATION", e.getSimpleMessage());
		}
		catch (NullPointerException e) {
			throw new KSPException(ErrorConstants.MH_F_errorCode, "Incorrect message body received.");
		}

		return spOut;
	}
}