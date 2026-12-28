package tr.com.mkk.ksp.account.presentation.aurora;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FATHER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERGI_DAIRESI;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.util.Tools;

public class TH54AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_AU_GET_INVESTOR input : MERNIS , TAX_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_AU_GET_INVESTOR)
 public static CSBag getInvestor(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_ACCOUNT_SEARCH_IDENTITY);

			BigDecimal mernis = inBag.existsBagKey(PARAM_KEY_MERNIS) && !inBag.get(PARAM_KEY_MERNIS).toString().equals("") ? inBag.get(PARAM_KEY_MERNIS).toBigDecimal()
					: null;
			String taxNo = inBag.existsBagKey(PARAM_KEY_TAX_NO) ? inBag.get(PARAM_KEY_TAX_NO).toString() : "";

			String sql = "from Investor inv where 1=1 ";
			if (mernis != null)
				sql += "and inv.mernis = :mernis ";
			if (!"".equals(taxNo))
				sql += "and inv.taxNo = :taxNo";
			Query<?> query = session.createQuery(sql);
			if (mernis != null)
				query.setParameter("mernis", mernis);
			if (!"".equals(taxNo))
				query.setParameter("taxNo", taxNo);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Investor investor = (Investor) list.get(i);

				if (StringUtils.equals(investor.getForeignFlg(), UYRUK_YERLI) && StringUtils.equals(investor.getGercekTuzel(), KIMLIK_GERCEK)) {
					throw new KSPException(TH360_errorCode, "KVKK kapsamında yerli gerçek kişiler sorgulanamamaktadır.");
				}

				String firstName = investor.getFirstName();
				String lastName = investor.getLastName();
				if (StringUtils.equals(investor.getForeignFlg(), UYRUK_YABANCI) && StringUtils.equals(investor.getGercekTuzel(), KIMLIK_GERCEK)) {
					firstName = Tools.expectFirstTwoCharMask(firstName);
					lastName = Tools.expectFirstTwoCharMask(lastName);
				}
				
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_REGISTRY_NO, investor.getRegistryNo());
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_MERNIS, (investor.getMernis() != null) ? investor.getMernis().toString() : "");
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_TAX_NO, investor.getTaxNo());
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_FIRST_NAME, firstName);
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_LAST_NAME, lastName);
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_BIRTH_DATE, investor.getBirthDate());
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_TITLE, investor.getTitle());
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_FATHER_NAME, investor.getFatherName());
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_VERGI_DAIRESI, investor.getTaxDept());
				outBag.put(PARAM_KEY_INVESTOR, i, PARAM_KEY_SICIL_DURUMU, investor.getInvStat());
			}
			
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}