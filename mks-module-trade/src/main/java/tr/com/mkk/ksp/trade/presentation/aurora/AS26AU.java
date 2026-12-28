/*
 * Created on 25.Şub.2004
 * 
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.HashMap;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.orm.IiCiPolicy;

/**
 * @author kgungor
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class AS26AU extends AuroraScreenUI {
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS26AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP spOut = new SP();
		try {
			SP spAccessControl = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.PURPOSE_UPDATE_CSD_ACCOUNT);

			try {
				// Mesajı gönderen üye tarafından verilen referans bilgisi

				checkIfDuplicateExistsInTables(inBag);
				checkIfEmptyColumnsExistInTables(inBag);

				spOut.putAll(spAccessControl);
				spOut.put("MBR_BY", inBag.get("UYGULAYAN_UYE").toString());
				spOut.put("MBR_FOR", inBag.get("UYGULANAN_UYE").toString());

				for (int i = 0; i < inBag.getSize("TBLSAKLAMACI"); i++) {
					spOut.put("ACC_NO", inBag.get("TBLSAKLAMACI", i, "ACC_NO").toString());
					spOut.put("AUTO_TRANSFER", inBag.get("TBLSAKLAMACI", i, "OTOMATIK_TRANSFER").toString());
					spOut.setServiceName(MksServiceEnum.AS_AS26_UPDATE_AK_SK_STRATEGY);
					ServiceExecuter.execute(spOut);
				}
				// if we are here, everything is ok!
				createScreenMessage(outBag, " İşleminiz başarıyla sisteme kaydedilmiştir.Lütfen bilgilerinizi kontrol ediniz.");
			}
			catch (KSPException e) {
				spin.putAll(spAccessControl);
				spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				spin.put("ERROR_CODE", ErrorConstants._0000_errorCode);

				ServiceExecuter.executeInNewTx(spin);
				handleException(e);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	private static void checkIfEmptyColumnsExistInTables(CSBag inBag) throws KSPException, CSException {
		int numberRowsSaklamaciTable = inBag.getSize("TBLSAKLAMACI");

		for (int i = 0; i < numberRowsSaklamaciTable; i++) {
			
			if (inBag.get("TBLSAKLAMACI", i, "OTOMATIK_TRANSFER").toString().equals("1") && inBag.get("TBLSAKLAMACI", i, "ACC_NO").toString().equals(""))
				throw new KSPException(ErrorConstants.AS041_errorCode, "Otomatik Transfer Tablosunda eksik kayıt var");
			
		}

	}

	private static void checkIfDuplicateExistsInTables(CSBag inBag) throws Exception {

		int numberRowsSaklamaciTable = inBag.getSize("TBLSAKLAMACI");

		HashMap saklamaciMap = new HashMap();
		String autoTrans = "";

		for (int i = 0; i < numberRowsSaklamaciTable; i++) {
			if (inBag.get("TBLSAKLAMACI", i, "OTOMATIK_TRANSFER").toString().equals("1")) {
				autoTrans = "Y";
			}
			else {
				autoTrans = "N";
			}

			if (!saklamaciMap.containsKey(inBag.get("TBLSAKLAMACI", i, "ACC_NO").toString())) {
				saklamaciMap.put(inBag.get("TBLSAKLAMACI", i, "ACC_NO").toString(), autoTrans);
			}
			else {
				throw new KSPException(ErrorConstants.KT33_errorCode,
						":A/S KABUL POLITIKALARI(II-CI POLICY) listesinde kabul politikası uygulayacak üye kodu + kabul politikası uygulanacak üye kodu + Saklamacı kurumun AK'daki hesap numarası bazında kayıt olmamalıdır");
			}
		}
	}

	/**
	 * Page Load için service: MKK_AS26AU_LOAD_TABLE
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS26AU_LOAD_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_AS26AU_LOAD_TABLE)
 public static CSBag loadTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tmpSP = new SP();
		Query<?> query = null;

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			// Üst Panel dolduruluyor

			tmpSP.put("MEMBER_ID", inBag.get("UYGULANAN_UYE").toString());
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			String uygulananOid = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

			tmpSP.clear();
			tmpSP.put("MEMBER_ID", inBag.get("UYGULAYAN_UYE").toString());
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			String uygulayanOid = ServiceExecuter.execute(tmpSP).getAsString("MBR_OID");

			query = session.createQuery("select ICPolicy from IiCiPolicy AS ICPolicy "
					+ " where ICPolicy.memberByForMbrIdOid = :memberByForMbrIdOid "
					+ "   and ICPolicy.memberByMbrIdOid = :memberByMbrIdOid");

			query.setParameter("memberByForMbrIdOid", uygulananOid);
			query.setParameter("memberByMbrIdOid", uygulayanOid);

			int index = 0;
			for (Iterator iterator = query.iterate(); iterator.hasNext();) {
				IiCiPolicy policy = (IiCiPolicy) iterator.next();

				tmpSP.clear();
				tmpSP.put("OID", policy.getCsdAccIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				SP spAcc = ServiceExecuter.execute(tmpSP);

				if (spAcc.existsKey("ACC_NO"))
					outBag.put("TBLSAKLAMACI", index, "ACC_NO", spAcc.getAsString("ACC_NO"));
				else
					throw new CSException(0, "Hesap bulunamadı");
				outBag.put("TBLSAKLAMACI", index, "OTOMATIK_TRANSFER", "1");
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}
}