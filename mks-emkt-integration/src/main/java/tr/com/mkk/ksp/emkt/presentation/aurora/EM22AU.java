package tr.com.mkk.ksp.emkt.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class EM22AU extends AuroraScreenUI {

	/**
	 * MKK_EM22_PROCESS_EMKT_BRANCH_ENTRY
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_EM22_PROCESS_EMKT_BRANCH_ENTRY)
 public static CSBag processEmktBranchEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();

		try {
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			String funcType = inBag.get("FUNC_TYPE").toString();

			if ((funcType.equals(EmktConstants.BRANCH_ADD) || funcType.equals(EmktConstants.BRANCH_CHANGE)) && StringUtils.isBlank(inBag.get("BRANCH_DESC").toString())) {
				ExceptionHandler.throwCSException("İşlem yapılacak şubenin adı girilmelidir.");
			}
			else if ((funcType.equals(EmktConstants.BRANCH_ADD) || funcType.equals(EmktConstants.BRANCH_CHANGE)) && StringUtils.isBlank(inBag.get("BRANCH_CITY_CODE").toString())) {
				ExceptionHandler.throwCSException("İşlem yapılacak şubenin bağlı bulunduğu ilin kodu girilmelidir.");
			}

			SP messageSP = createMessage(inBag, KSPConstants.EMKT, EmktConstants.PURPOSE_EM22_NEW_EMKT_BRANCH_PROCESS);

			spIn.putAll(messageSP);
			spIn.setServiceName(MksServiceEnum.EM22_PROCESS_EMKT_BRANCH_ENTRY);

			ServiceExecuter.execute(spIn);

			createSuccessScreenMessage(outBag, messageSP.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException("Mesajınız  hata aldığı için kaydedilemedi.\n Hata Mesajı: " + e.getMessage());
		}

		return outBag;
	}
}