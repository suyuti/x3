package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * Yatırımcı kimlik bilgilerinin, hesap ve kıymet bazında ihraçcıya görüntülenmesi kısıtlanır veya kısıtlama iptal edilir.
 * 
 * @author fseyhan
 */
public class TH24AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE : ACCOUNT_CONFIRM_CONSTRAINT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM52_CONFIRM_CONSTRAINT)
 public static CSBag confirmConstraint(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CONFIRM_CONSTRAINT);

			// spIn.setServiceName(ServiceNameEnum.Account.ACCOUNT_CONFIRM_CONSTRAINT);
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					SP spService = new SP();
					spService.putAll(spIn);
					spService.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_CONSTRAINT);
					isChecked = true;
					spService.put("ACC_NO", inBag.get("TABLE", i, "ACC_NO").toString());
					spService.put("ISIN_CODE", inBag.get("TABLE", i, "ISIN_CODE").toString());
					// SERVICE CALL
					ServiceExecuter.execute(spService);
				}
			}
			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Tablodan kayıt seçilmelidir.");
			}
		}
		catch (Exception e) {
			handleException(e);

		}
		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_CANCEL_CONSTRAINT
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM52_CANCEL_CONSTRAINT)
 public static CSBag cancelConstraint(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_CONSTRAINT);

			// spIn.setServiceName(ServiceNameEnum.Account.ACCOUNT_CANCEL_CONSTRAINT);
			spIn.put("MEMBER_ID", inBag.get("MEMBER_ID").toString());
			int size = inBag.getSize("TABLE");
			boolean isChecked = false;
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					SP spService = new SP();
					spService.putAll(spIn);
					spService.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_CONSTRAINT);
					isChecked = true;
					spService.put("ACC_NO", inBag.get("TABLE", i, "ACC_NO").toString());
					spService.put("ISIN_CODE", inBag.get("TABLE", i, "ISIN_CODE").toString());
					// SERVICE CALL
					ServiceExecuter.execute(spService);
				}
			}
			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Tablodan kayıt seçilmelidir.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_TM52_GET_INVESTOR_INVISIBLE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM52_GET_INVESTOR_INVISIBLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM52_GET_INVESTOR_INVISIBLE)
 public static CSBag getInvestorInVisible(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = inBag.get("MEMBER_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();

			Query<?> query = null;
			query = session.createQuery(
					"select aim.mbrAccNo, aim.title, invInVis.isinOid " +
							"from InvestorInVisible invInVis, AccsInMbr aim " +
							"where  aim.mbrAccNo = :accNo " +
							"and  aim.memberByMbrIdOid.mbrId like :mbrId " +
							"and  aim.account.objid = invInVis.accOid " +
							"order by aim.mbrAccNo");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrId", mbrId + '%');

			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Object[] row = (Object[]) list.get(i);

				oBag.put("TABLE", i, "ACC_NO", (String) row[0]);
				oBag.put("TABLE", i, "TITLE", (String) row[1]);
				// Kayidin veritabanindan geldigini gosterir.
				// Bu alan eger 1 degilse ekranda Ekle butonu aktif olacak
				// Bu alan eger 1 ise ekle pasif, iptal butonu aktif olacak.
				oBag.put("TABLE", i, "OLD_ROW", "1");

				if (row[2] != null) {
					SP srvOut = AccountUtil.call_SECURITIES_GET_ISIN("", (String) row[2]);
					if (!srvOut.isEmpty()) {
						oBag.put("TABLE", i, "ISIN_CODE", srvOut.getAsString("ISIN"));
						oBag.put("TABLE", i, "ISIN_DESC", srvOut.getAsString("DESCRIPTION"));
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TM_CHECK_ALL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM_CHECK_ALL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM_CHECK_ALL)
 public static CSBag checkAll(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			int size = inBag.getSize("TABLE");
			inBag.copyTo(oBag);
			for (int i = 0; i < size; ++i) {
				oBag.put("TABLE", i, "ONAY_IPTAL", true);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

	/**
	 * SERVICE : MKK_TM_UNCHECK_ALL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM_UNCHECK_ALL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM_UNCHECK_ALL)
 public static CSBag unCheckAll(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			int size = inBag.getSize("TABLE");
			inBag.copyTo(oBag);
			for (int i = 0; i < size; ++i) {
				oBag.put("TABLE", i, "ONAY_IPTAL", false);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return oBag;
	}

}// end class
