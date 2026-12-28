/*
 * Created on 09.Eyl.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author okayan
 *
 */
public class MaliyeQuery {

	/**
	 * Service: ACCOUNT_MALIYE_QUERY_TAXNO
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_MALIYE_QUERY_TAXNO, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_MALIYE_QUERY_TAXNO)
 public static CSBag maliyeQuery(CSBag bagIn) throws CSException {
		CSBag oBag = new CSBag();
		try {
			String taxNo = bagIn.get("VERGI_NO").toString();
			TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(taxNo);
			if (StringUtils.isEmpty(maliye.getErrDesc())) {
				oBag.put("MESSAGE", "Sonuçlar alınmıştır.");
				oBag.put("AD", maliye.getFirstName());
				oBag.put("SOYAD", StringUtils.isEmpty(maliye.getFirstName()) ? "" : maliye.getLastName());
				oBag.put("UNVAN", maliye.getTitle());
				oBag.put("BABA_ADI", maliye.getFatherName());
				oBag.put("DOGUM_TARIHI", "");
				oBag.put("RESULT", true);
			}
			else {
				oBag.put("MESSAGE", "Vergi No bulunamadı!");
				oBag.put("RESULT", false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return oBag;
	}

}
