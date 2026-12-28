/*
 * Created on 25.Şub.2004
 * 
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;

/**
 * @author kaytekin
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class KT70AU extends AuroraScreenUI {
	public static String STATUS_AKTIF = "A";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT70AU_SAVE)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spAccessControl;
		SP spin = new SP();

		try {
			spin.impose(inBag.expose());
			spAccessControl = createMessage(inBag, KSPConstants.KIYMET_TRANSFER, TransferConstants.PURPOSE_INSERT_ACCEPT_STR_MBR);

			spin.putAll(spAccessControl);

			askForPrivilage(inBag,
			        spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE),
			        spin.getAsString(TransferConstants.MESSAGE_PURPOSE),
			        spin.getAsString(TransferConstants.KT_SECURITY_SENDER_MEMBER),
			        spin.getAsString(TransferConstants.MESSAGE_SENDER_USER), true);

			checkIfNoCheckBoxesChecked(inBag);

			// MEMBER_STRATEGY
			spin.put("ORDER_INDEX", "0");
			spin.put("MemberTypeCode", "XXX");
			spin.put("appliedMemberCode", inBag.get("UYGULANAN_UYE").toString());

			spin.put("applyingMemberCode", inBag.get("UYGULAYAN_UYE").toString());

			spin.put("Sender", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());

			if (inBag.get("CHK_DOGRUDAN_KIYMET_TRANSFER").toBoolean())
				spin.put("DirectSecurityTransferAcceptanceStrategy", "Y");
			else
				spin.put("DirectSecurityTransferAcceptanceStrategy", "N");

			if (inBag.get("RB_HESAP_DOGRUDAN_KABUL").toBoolean())
				spin.put("DirectSecurityTransferAcceptanceMethodCheckStrategy", "1");
			else
				spin.put("DirectSecurityTransferAcceptanceMethodCheckStrategy", "2");

			if (inBag.get("CHK_KU_ONAYLI_KIYMET_TRANSFER").toBoolean())
				spin.put("CounterPartyApprovedSecurityTransferAcceptenceStrategy", "Y");
			else
				spin.put("CounterPartyApprovedSecurityTransferAcceptenceStrategy", "N");

			if (inBag.get("RB_HESAP_KU_ONAYLI").toBoolean())
				spin.put("CounterPartyApprovedSecurityTransferAcceptanceMethodCheckStrategy", "1");
			else
				spin.put("CounterPartyApprovedSecurityTransferAcceptanceMethodCheckStrategy", "2");

			if (inBag.get("CHK_KARMA_TRANSFER").toBoolean())
				spin.put("MixedSecurityTransferAcceptenceStrategy", "Y");
			else
				spin.put("MixedSecurityTransferAcceptenceStrategy", "N");

			if (inBag.get("CHK_MUSTERI_ADSOYAD_GORUNTULENSIN").toBoolean())
				spin.put("DisplayMyCustomersNameInfoStrategy", "Y");
			else
				spin.put("DisplayMyCustomersNameInfoStrategy", "N");

			try {
				new BigDecimal(inBag.get("TXT_ISLEMLIMIT").toString());
				spin.put("TransactionLimit", inBag.get("TXT_ISLEMLIMIT").toString());
			}
			catch (Exception ex) {
				spin.put("TransactionLimit", "0");
			}

			spin.setServiceName(MksServiceEnum.PARAMETER_MEMBER_STRATEGY);

			ServiceExecuter.execute(spin);

			outBag.put("CORE_MESSAGE", " İşleminiz başarıyla sisteme kaydedilmiştir.Lütfen bilgilerinizi kontrol ediniz.");
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	private static void checkIfNoCheckBoxesChecked(CSBag inBag) throws Exception {
		if (!inBag.get("CHK_DOGRUDAN_KIYMET_TRANSFER").toBoolean()
		        && !inBag.get("CHK_KU_ONAYLI_KIYMET_TRANSFER").toBoolean()
				&& !inBag.get("CHK_KARMA_TRANSFER").toBoolean()
				&& !inBag.get("CHK_MUSTERI_ADSOYAD_GORUNTULENSIN").toBoolean()) {
			ExceptionHandler.throwCSException("Transfer Politikalarına ilişkin hiçbir seçenek işaretlenmemiş");
		}
	}

	/**
	 * Page Load için service: MKK_KT70AU_TABLO_DOLDUR
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT70AU_TABLO_DOLDUR, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT70AU_TABLO_DOLDUR)
 public static CSBag tableFill(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tmpSP = new SP();
		Query<?> query = null;

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			// Üst Panel dolduruluyor

			tmpSP.put("MEMBER_ID", inBag.get("UygulananUye").toString());
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			String uygulananOid = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

			tmpSP.clear();
			tmpSP.put("MEMBER_ID", inBag.get("UygulayanUye").toString());
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			String uygulayanOid = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

			query = session.createQuery("select ICPolicy from IiCiPolicy AS ICPolicy "
					+ " where ICPolicy.memberByForMbrIdOid = :memberByForMbrIdOid "
					+ "   and ICPolicy.memberByMbrIdOid = :memberByMbrIdOid");

			query.setParameter("memberByForMbrIdOid", uygulananOid);
			query.setParameter("memberByMbrIdOid", uygulayanOid);

			// Orta Panel Dolduruluyor
			MKKDateTime today = new MKKDateTime(true);
			// bugün değişiklik yapılmış mı
			Query<?> querySec = session
					.createQuery("select sap.policyChangeDate,sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap " +
							"where sap.memberByForMbrIdOid =:uygulananOid and sap.memberByMbrIdOid =:uygulayanOid " +
							"and trunc(sap.policyChangeDate)=to_date(:today, 'YYYYMMDD')");

			querySec.setParameter("uygulananOid", uygulananOid);
			querySec.setParameter("uygulayanOid", uygulayanOid);
			querySec.setParameter("today", today.toString());
			Iterator<?> iterator = querySec.iterate();
			if (iterator.hasNext()) {
				outBag.put("TODAY_CHANGED", "YES");
			}

			query = session.createQuery("select secPol from SecAcceptancePolicy as secPol " +
					"where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in " +
					"(select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap " +
					"where sap.memberByForMbrIdOid =:uygulananOid and sap.memberByMbrIdOid =:uygulayanOid " +
					"and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");

			query.setParameter("uygulananOid", uygulananOid);
			query.setParameter("uygulayanOid", uygulayanOid);
			query.setParameter("today", today.toString());
			Iterator<?> it = query.iterate();
			if (it.hasNext()) {
				SecAcceptancePolicy secAppPol = (SecAcceptancePolicy) it.next();

				// Doğrudan kıymet transferi yapabilir
				if (secAppPol.getDirectSecTrans().equals("Y"))
					outBag.put("DOGRUDAN_KIYMET_TRANSFER", 1);
				else
					outBag.put("DOGRUDAN_KIYMET_TRANSFER", 0);

				// Müşterilerimin ad soyad bilgisi görüntülensin
				if (secAppPol.getInvVisible().equals("Y"))
					outBag.put("MUSTERI_GORUNTULENSIN", 1);
				else
					outBag.put("MUSTERI_GORUNTULENSIN", 0);

				// Karma transfer Yapmak bütün üyeler için zorunlu oldu
				// Karma Transfer Yapabilir
				if (secAppPol.getMixTransAccpt().equals("Y"))
					outBag.put("KARMA_TRANSFER", 1);
				else
					outBag.put("KARMA_TRANSFER", 0);

				// Karşı Üye Onaylı Kıymet Transferi Yapabilir
				if (secAppPol.getCaTransAccpt().equals("Y"))
					outBag.put("KU_ONAYLI", 1);
				else
					outBag.put("KU_ONAYLI", 0);

				// Doğrudan Kabul Yöntemi Kontrol Stratejisi
				if (secAppPol.getDirectApproval().equals("1"))
					outBag.put("DOGRUDAN_KABUL_YONTEM", "rbHesapNumarasiDogrudanKabul");
				else
					outBag.put("DOGRUDAN_KABUL_YONTEM", "rbHesapNoAdSoyadDogrudanKabul");

				// Karşı Üye Onaylı Kabul Yöntemi Kontrol Stratejisi
				if (secAppPol.getKuoBorcKabul().equals("1"))
					outBag.put("KU_KABUL_YONTEM", "rbHesapNumarasiKUOnayli");
				else
					outBag.put("KU_KABUL_YONTEM", "rbHesapNoAdSoyadKUOnayli");

				outBag.put("ISLEM_LIMIT", "0");
			}
		}
		catch (Exception hexc) {
			ExceptionHandler.throwCSException(hexc);
		}

		return outBag;
	}
}