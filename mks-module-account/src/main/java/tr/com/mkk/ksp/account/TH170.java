package tr.com.mkk.ksp.account;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH170 {
	/**
	 * Service Name : PROCESS_QUALIFIED_INVESTORS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PROCESS_QUALIFIED_INVESTORS)
	public SP processOrder(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = "";
		SP tempSP = new SP();
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.getAsString("SENDER"),
					spin.getAsString("SENDER_MEMBER"),
					spin.getAsString("TYPE"),
					AccountConstants.PURPOSE_CONTROL_QUALIFIED_INV);

			while (csv.readRecord()) {
				tempSP.clear();
				try {
					String tckn = csv.get(1);
					String vkn = csv.get(2);
					csvRow = csv.getRawRecord();

					MkkLogger.log(MkkLevel.INFO, "TH170 INDEX : " + String.valueOf(csv.get(0)) + " TCKN : " + tckn + " VKN : " + vkn);

					if ((StringUtils.isBlank(tckn) && StringUtils.isBlank(vkn)) || (StringUtils.isNotBlank(tckn) && StringUtils.isNotBlank(vkn)))
						throw new KSPException(ErrorConstants.TM927_errorCode, "TCKN ve VKN alanlarından en az ve sadece biri dolu olmalıdır");

					if (StringUtils.isNotBlank(tckn)) {
						tempSP.put("MERNIS", tckn);
						tempSP.put("INV_STAT", KSPConstants.HEPSI);
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
						tempSP = ServiceExecuter.execute(tempSP);
						if (!tempSP.existsKey("REG_NO"))
							throw new KSPException(ErrorConstants.TM926_errorCode, "Bu TCKN/YKN veya VKN'ya ait yatırımcı bulunmamaktadır");
						if (!tempSP.getAsString("QUALIFICATION_STAT").equals(AccountConstants.STAT_YES) && !tempSP.getAsString("QUALIFICATION_STAT").equals(AccountConstants.STAT_LIMITED))
							throw new KSPException(ErrorConstants.TM954_errorCode, "Yatırımcı, nitelikli yatırımcı değildir");
						else
							csvRow = csvRow + "-" + tempSP.getAsString("REG_NO") + "," + tempSP.getAsString("FIRST_NAME") + " "
									+ tempSP.getAsString("LAST_NAME") + ","
									+ (StringUtils.isBlank(tempSP.getAsString("TITLE")) ? "" : tempSP.getAsString("TITLE")) + ","
									+ tempSP.getAsString("QUALIFICATION_STAT");
					}
					else {
						tempSP.put("TAX_NO", vkn);
						tempSP.put("INV_STAT", KSPConstants.HEPSI);
						tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_TAX_NO);
						tempSP = ServiceExecuter.execute(tempSP);
						if (!tempSP.existsKey("REG_NO"))
							throw new KSPException(ErrorConstants.TM926_errorCode, "Bu TCKN/YKN veya VKN'ya ait yatırımcı bulunmamaktadır");
						if (!tempSP.getAsString("QUALIFICATION_STAT").equals(AccountConstants.STAT_YES) && !tempSP.getAsString("QUALIFICATION_STAT").equals(AccountConstants.STAT_LIMITED))
							throw new KSPException(ErrorConstants.TM954_errorCode, "Yatırımcı, nitelikli yatırımcı değildir");
						else
							csvRow = csvRow + "-" + tempSP.getAsString("REG_NO") + "," + tempSP.getAsString("FIRST_NAME") + " "
									+ tempSP.getAsString("LAST_NAME") + ","
									+ (StringUtils.isBlank(tempSP.getAsString("TITLE")) ? "" : tempSP.getAsString("TITLE")) + ","
									+ tempSP.getAsString("QUALIFICATION_STAT");
					}

					MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), String.valueOf(csv.get(0)), csvRow, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), String.valueOf(csv.get(0)), csvRow, e);
				}
			}

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					"1",
					spin.getAsString("MESSAGE_OID"),
					spin.getAsString("PURPOSE"),
					spin.getAsString("SENDER_REFERENCE"),
					spin.getAsString("SENDER_MEMBER"),
					spin, true);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			AccountUtil.makeNotification(new KSPException(e).getCode(),
						"1",
						spin.getAsString("MESSAGE_OID"),
						spin.getAsString("PURPOSE"),
						spin.getAsString("SENDER_REFERENCE"),
						spin.getAsString("SENDER_MEMBER"),
						spin, true);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}
}