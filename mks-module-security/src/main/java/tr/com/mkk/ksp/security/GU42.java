/*
 * Created on 28.Kas.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.security.internal.SecurityUtil;

/**
 * @author mdemir
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Security)
public class GU42 implements KSPConstants {

	/**
	 * GU42 Talimat tutarılık kontrol batchi
	 * 
	 * @param spIn
	 * @return spOut Service Name = "XB_GU42_AS_CONTROL_BATCH"
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.XB_GU42_AS_CONTROL_BATCH)
	public SP process_GU42_AS_CONTROL_BATCH(SP spin) throws KSPException {
		String day = CacheUtil.getGeneralParamByKeyCode("GU42_DAY_PARAM", "1").getKeyValue();
		MKKDateTime today = new MKKDateTime(true);
		MKKDateTime yesterday = MKKDateTimeUtil.addDays(-1 * Integer.parseInt(day));
		MKKDateTime now = new MKKDateTime(false);
		MKKDateTime endTime = null;

		SP spResult;
		SP spOut = new SP();

		try {

			SP spControl = new SP();

			spControl.put("SETTLEMENT_DATE", yesterday.toString());

			// Emir - Talimat karşılaştırması yapılan servis çeğrılıyor.
			spControl.setServiceName(MksServiceEnum.AS_INSTRUCTION_CONTROL);
			spResult = ServiceExecuter.executeInNewTx(spControl);

			endTime = new MKKDateTime(false);

			SP spTemp = new SP();

			// Hatalı kayıt olup olmamasına göre INST_COMPARISION tablosuna
			// kayıt atılır
			spin.put(KSPConstants.JOB_QUERY_SIZE, spResult.getSize("RESULT_TABLE"));

			if (spResult.getSize("RESULT_TABLE") > 0) {

				for (int i = 0; i < spResult.getSize("RESULT_TABLE"); i++) {
					spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
					spTemp.put("OP_DATE", today.toString() + now.toString());
					spTemp.put("MODULE_NAME", KSPConstants.ALIM_SATIM);

					if (spResult.get("RESULT_TABLE", i, "FROM_INV_RESULT").toBoolean())
						spTemp.put("OP_DETAIL", "Alım Satım İşlem Bilgileri");
					else
						spTemp.put("OP_DETAIL", "Alım Satım Talimat Bilgileri");

					spTemp.put("SDR_MBR_ID_OID", spResult.getAsString("RESULT_TABLE", i, "FROM_MBR_ID_OID"));
					spTemp.put("SDR_ACC_ID_OID", spResult.getAsString("RESULT_TABLE", i, "FROM_CSD_ACC_ID_OID"));
					spTemp.put("SDR_SUBACC_CODE_OID", spResult.getAsString("RESULT_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
					spTemp.put("RCV_MBR_ID_OID", spResult.getAsString("RESULT_TABLE", i, "TO_MBR_ID_OID"));
					spTemp.put("RCV_ACC_ID_OID", spResult.getAsString("RESULT_TABLE", i, "TO_CSD_ACC_ID_OID"));
					spTemp.put("RCV_SUBACC_CODE_OID", spResult.getAsString("RESULT_TABLE", i, "TO_SUB_ACC_CODE_OID"));
					spTemp.put("ISIN_MIC_OID", spResult.getAsString("RESULT_TABLE", i, "ISIN_MIC_OID"));
					spTemp.put("ADD_DEF_CODE_OID", spResult.getAsString("RESULT_TABLE", i, "ADD_DEF_CODE_OID"));
					spTemp.put("AMOUNT", spResult.getAsString("RESULT_TABLE", i, "AMOUNT"));
					spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
					spOut = ServiceExecuter.executeInNewTx(spTemp);

					spTemp.clear();
				}
			}
			else if (spResult.getSize("RESULT_TABLE") == 0) {
				spTemp.put("BATCH_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				spTemp.put("OP_DATE", today.toString() + now.toString());
				spTemp.put("MODULE_NAME", KSPConstants.ALIM_SATIM);
				spTemp.put("EXPLANATION", "Fark Yoktur. Prosedür başlangıç zamanı:" + now.toTimeString(":") + " - Prosedür bitiş zamanı:" + endTime.toTimeString(":"));
				spTemp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				spOut = ServiceExecuter.executeInNewTx(spTemp);
			}

			SecurityUtil.call_NOTIFICATION(spin, 0, ErrorConstants._0000_errorCode, "", false);

			return spOut;
		}
		catch (Exception e) {
			SecurityUtil.call_NOTIFICATION(spin, 0, new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}