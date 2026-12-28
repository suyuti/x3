package tr.com.mkk.ksp.ohsp;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class OD30 implements KSPConstants, OhspConstants {

	public static SP processAccRegInfo(SP spIn) throws KSPException {

		SP notifSP = new SP();
		String mbrId = "";
		String accNo = "";
		String errorCode = ErrorConstants._0000_errorCode;
		int index = 0;
		int invSize = 0;

		try {

			SP accIdentitySp = new SP();

			for (int k = 0; k < spIn.getSize("ACC_REG_LIST"); k++) {

				mbrId = spIn.getAsString("ACC_REG_LIST", k, "MEMBER_ID");
				accNo = spIn.getAsString("ACC_REG_LIST", k, "ACC_NO");

				accIdentitySp.clear();

				try {

					accIdentitySp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
					accIdentitySp.put("MEMBER_ID", mbrId);
					accIdentitySp.put("ACC_NO", accNo);
					accIdentitySp = ServiceExecuter.execute(accIdentitySp);

					if (accIdentitySp.getSize("LIST") == 0)
						throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı olmalıdır.");

				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					errorCode = e.getCode();
				}

				invSize = accIdentitySp.getSize("LIST");

				for (int i = 0; i < invSize; i++) {
					notifSP.put("INV_LIST", index, "REG_NO", accIdentitySp.getAsString("LIST", i, "REG_NO"));
					notifSP.put("INV_LIST", index, "TAX_PAYER_TYPE", accIdentitySp.getAsString("LIST", i, "TAX_PAYER_TYPE"));
					notifSP.put("INV_LIST", index, "INV_STAT", accIdentitySp.getAsString("LIST", i, "INV_STAT"));
					notifSP.put("INV_LIST", index, "MERNIS", accIdentitySp.getAsString("LIST", i, "MERNIS"));
					notifSP.put("INV_LIST", index, "TAX_NO", accIdentitySp.getAsString("LIST", i, "TAX_NO"));
					notifSP.put("INV_LIST", index, "PARTNER_PCT", accIdentitySp.getAsString("LIST", i, "PARTNER_PCT"));
					notifSP.put("INV_LIST", index, "ORDER_SEQ_NO", spIn.getAsString("ACC_REG_LIST", k, "ORDER_SEQ_NO"));
					index++;
				}

				notifSP.put("TYPE", KSPConstants.ODUNC);
				notifSP.put("PURPOSE", OhspConstants.PURPOSE_OD_ACC_REG_INFO_NOTIF);
				notifSP.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
				notifSP.put("OPP_REG_LIST", k, "ERROR_CODE", errorCode);
				notifSP.put("OPP_REG_LIST", k, "ORDER_SEQ_NO", spIn.getAsString("ACC_REG_LIST", k, "ORDER_SEQ_NO"));
				notifSP.put("OPP_REG_LIST", k, "INST_CODE", mbrId);
				notifSP.put("OPP_REG_LIST", k, "INVS_ACC_NO", accNo);
				notifSP.put("OPP_REG_LIST", k, "INV_LIST_SIZE", invSize);
				notifSP.put("OPP_REG_LIST", k, "JOINT_ACC",
						(accIdentitySp.getSize("LIST") > 0 && accIdentitySp.existsAndNotBlank("LIST", 0, "JOINT_ACC"))
								? accIdentitySp.getAsString("LIST", 0, "JOINT_ACC") : "");
			}

			notifSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));

			OhspUtil.makeNotification(notifSP, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}