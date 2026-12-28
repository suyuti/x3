package tr.com.mkk.ksp.retention.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.retention.internal.RetentionConstants;

/**
 * Hapis işlemleri kapsamında yer alan "Hapis kaldırma Giriş" ekranı için ekran fonksiyonlarının karşılandığı class.
 */
public class HP14AU extends AuroraScreenUI {

	/**
	 * Hapis Kaldırma işlemleri kapsamında Onay statülerindeki kayıtları seçilen ilgili işleme tabi tutan metot.
	 * 
	 * @param inBag Ekrandan seçilmiş olan fonksiyonun bilgilerini içeren CSBag tipindeki paket.
	 * @return outBag Ekran fonksiyonlarının kayıt üzerindeki, kayıdın işlemden sağlıklı geçip geçmediği bilgilerini içeren CSBag tipindeki paket.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HP14_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String canRetRefNums = RetentionConstants.BLANK;

		try {

			SP spout = createMessage(inBag, RetentionConstants.VAL_TYPE, RetentionConstants.PURPOSE_NEW_RETENTION_RELEASE);

			SP spin = new SP();
			SP orderResult = new SP();
			spin.putAll(spout);
			int typeCount = inBag.getSize(RetentionConstants.LBL_OTABLE);
			int indx = 1;

			SP spGv;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get(RetentionConstants.LBL_OTABLE, i, "CHECK").toString().equals(RetentionConstants.VAL_CHECK_TRUE)) {
					spin.put("MBR_ID", CSSession.getSession().getSessionParameter(RetentionConstants.LBL_CORE_ORGANIZATION_ID).toString());
					spin.put("INV_ACCNO", inBag.get(RetentionConstants.LBL_OTABLE, i, "UYE_HESAP").toString());
					spin.put(RetentionConstants.LBL_MIC, inBag.get(RetentionConstants.LBL_OTABLE, i, "MIC").toString());
					spin.put(RetentionConstants.LBL_ISIN, inBag.get(RetentionConstants.LBL_OTABLE, i, "ISIN").toString());
					spin.put(RetentionConstants.LBL_ADD_DEF, inBag.get(RetentionConstants.LBL_OTABLE, i, "ADD_DEF").toString());
					spin.put(RetentionConstants.LBL_RET_RMV_AMOUNT, inBag.get(RetentionConstants.LBL_OTABLE, i, "RET_RMV_AMOUNT").toString());
					spin.put(RetentionConstants.LBL_REM_CAUSE, inBag.get(RetentionConstants.LBL_OTABLE, i, "REM_CAUSE").toString());
					spin.put(RetentionConstants.LBL_DESC, inBag.get(RetentionConstants.LBL_OTABLE, i, "DESC").toString());
					spin.put(RetentionConstants.LBL_ORDER_INDEX, i + 1);
					spin.setServiceName(MksServiceEnum.HPR_SAVE);
					spGv = ServiceExecuter.execute(spin);

					canRetRefNums = (canRetRefNums.equals(RetentionConstants.BLANK)
							? (i + 1 + ".seçeneğin referans numarası : " + spGv.getAsString(RetentionConstants.LBL_CANRETREFNO))
							: (canRetRefNums + " , " + i + ".seçeneğin referans numarası : " + spGv.getAsString(RetentionConstants.LBL_CANRETREFNO)));
					orderResult.put(RetentionConstants.LBL_CANRETREFNO, canRetRefNums);
					orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, indx + RetentionConstants.BLANK);
					orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
					indx++;
				}
			}

			if (indx == 1) {
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçmediniz.");
			}

			outBag.put(RetentionConstants.LBL_CANRETREFNO, ((orderResult.existsKey(RetentionConstants.LBL_CANRETREFNO))
					? orderResult.getAsString(RetentionConstants.LBL_CANRETREFNO) : RetentionConstants.BLANK));

			createScreenMessage(outBag, " Mesajınız " + spout.getAsString(RetentionConstants.LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir. \n");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}