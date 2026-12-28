/*
 * Created on 21.March.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * @author kgungor
 *
 * 
 */
public class SettlementCalendarAU implements KSPConstants {

	/**
	 * SERVICE : MKK_COMMON_GET_SETTLEMENT_DATE_FIRST_BEFORE getSettlementDateFirstBefore Verilen tarihe alttan en yakın takas tarihini döndürür. Orn : 31.1.2005 için eğer takas tarihleri listesinde
	 * bu tarihten küçük en büyük takas tarihi döndürülür. 30.1.2005 gibi.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_SETTLEMENT_DATE_FIRST_BEFORE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_SETTLEMENT_DATE_FIRST_BEFORE)
 public static CSBag getFirstBefore(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String dateToday;
			if (outBag.existsBagKey("TODAY"))
				dateToday = new MKKDateTime(outBag.get("TODAY").toString()).toString();
			else
				dateToday = new MKKDateTime(true).toDateString();

			String dateFirstBefore = SettlementCalendarUtil.getSettlementDateFirstBefore(dateToday, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

			outBag.put("FIRST_BEFORE_DATE", dateFirstBefore);
		} // end of try
		catch (Exception e) {
			outBag.put("FIRST_BEFORE_DATE", (new MKKDateTime(true)).toString());
		}
		return outBag;

	}// getFirstBefore

	
	
	/**
	 * SERVICE : MKK_COMMON_GET_DATE_FIRST_BEFORE_ELUS_NP getFirstBeforeElusNp Verilen tarihe alttan en yakın takas tarihini döndürür. Orn : 31.1.2005 için eğer takas tarihleri listesinde bu tarihten
	 * küçük en büyük takas tarihi döndürülür. 30.1.2005 gibi.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_DATE_FIRST_BEFORE_ELUS_NP, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_GET_DATE_FIRST_BEFORE_ELUS_NP)
 public static CSBag getFirstBeforeElusNp(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String dateToday;
			if (outBag.existsBagKey("TODAY"))
				dateToday = new MKKDateTime(outBag.get("TODAY").toString()).toString();
			else
				dateToday = new MKKDateTime(true).toDateString();

			String dateFirstBefore = SettlementCalendarUtil.getSettlementDateFirstBefore(dateToday, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);

			outBag.put("FIRST_BEFORE_DATE", dateFirstBefore);
		} // end of try
		catch (Exception e) {
			outBag.put("FIRST_BEFORE_DATE", (new MKKDateTime(true)).toString());
		}
		return outBag;

	}// getFirstBefore
	
	
	
	
	
	/**
	 * 
	 * @param sXMarketCode --KSPConstants.HISSE_SENEDI_PIYASASI
	 * @return sSettlementDate of ExcahengeDate
	 * @throws KSPException
	 * @author kgungor
	 */
	public static String getXMarketOid(String sXmarketCode) throws KSPException {
		SP spHisseSenedi = new SP();
		spHisseSenedi.put("XMARKET_CODE", sXmarketCode);
		spHisseSenedi.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		spHisseSenedi = ServiceExecuter.execute(spHisseSenedi);
		String sXmarketObjid = spHisseSenedi.getAsString("XMARKET_OID");

		return sXmarketObjid;
	}

}// class SettlementCalendarAU
