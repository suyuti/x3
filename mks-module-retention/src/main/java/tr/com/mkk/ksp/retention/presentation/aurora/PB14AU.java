package tr.com.mkk.ksp.retention.presentation.aurora;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.retention.internal.RetentionConstants;

/**
 * Hapis işlemleri kapsamında yer alan "Hapis kaldırma Giriş" ekranı için ekran fonksiyonlarının karşılandığı class.
 */
public class PB14AU extends AuroraScreenUI {

	/**
	 * Hapis Kaldırma işlemleri kapsamında Onay statülerindeki kayıtları seçilen ilgili işleme tabi tutan metot.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_PB14_SAVE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PB14_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String canRetRefNums = RetentionConstants.BLANK;

		try {

			SP spout = createMessage(inBag, RetentionConstants.VAL_TYPE, RetentionConstants.PURPOSE_NEW_OPPOSE_RELEASE);

			SP spin = new SP();
			SP orderResult = new SP();
			spin.putAll(spout);
			int typeCount = inBag.getSize(RetentionConstants.LBL_OTABLE);
			int indx = 1;
			SP spGv;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().equals(RetentionConstants.VAL_CHECK_TRUE)) {
					spin.put(RetentionConstants.LBL_MBR_ID, inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
					spin.put(RetentionConstants.LBL_UYE_HESAP, inBag.get(RetentionConstants.LBL_OTABLE, i, 2).toString());
					spin.put(RetentionConstants.LBL_MIC, inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
					spin.put(RetentionConstants.LBL_ISIN, inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
					spin.put(RetentionConstants.LBL_ADD_DEF, inBag.get(RetentionConstants.LBL_OTABLE, i, 10).toString());
					if (inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toBigDecimal().compareTo(new BigDecimal(0)) == 0) {
						ExceptionHandler.throwCSException("Lütfen kaldırılacak opoze adedini giriniz!");
					}
					spin.put(RetentionConstants.LBL_RET_RMV_AMOUNT, inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toString());

					spin.put(RetentionConstants.LBL_DESC, inBag.get(RetentionConstants.LBL_OTABLE, i, 13).toString());

					spin.put(RetentionConstants.LBL_ORDER_INDEX, i + 1);
					spin.setServiceName(MksServiceEnum.OPPOSE_REMOVE_SAVE);
					spGv = ServiceExecuter.execute(spin);

					canRetRefNums = (canRetRefNums.equals(RetentionConstants.BLANK)
							? (indx + ".seçeneğin referans numarası : " + spGv.getAsString(RetentionConstants.LBL_CANRETREFNO))
							: (canRetRefNums + " , " + indx + ".seçeneğin referans numarası : "
									+ spGv.getAsString(RetentionConstants.LBL_CANRETREFNO)));
					orderResult.put(RetentionConstants.LBL_CANRETREFNO, canRetRefNums);
					orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, indx + RetentionConstants.BLANK);
					orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
					indx++;
				}
			}

			if (indx == 1) {
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçmediniz.");
			}

			createScreenMessage(outBag, " Mesajınız " + spout.getAsString(RetentionConstants.LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir. \n");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}