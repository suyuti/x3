package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.MbrTavbPreference;

/**
 * @author kgungor
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class AS19AU extends AuroraScreenUI implements KSPConstants {

	/**
	 * SERVICE : MKK_AS19_GET_MBR_TAVB_PREFERENCE VT"deki MBR_TAVB_PREFERENCES tablosundaki ilgili uyenin FLAG degerini dondurur.
	 * 
	 * @param II_MBR_CODE
	 * @return OBJID, FLAG
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS19_GET_MBR_TAVB_PREFERENCE)
 public static CSBag getMbrTavbPreference(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		List lstMbrSettlementConfirm = null;

		try {
			session = HibernateUtil.getSession();
			String iiQueryMbrCode = inBag.get("II_MBR_CODE").toString();
			String iiQueryMbridOid = "";
			SP spQueryTemp = TradeUtil.call_ACCOUNT_GET_MEMBER(iiQueryMbrCode, "");
			if (spQueryTemp.existsKey("MBR_OID"))
				iiQueryMbridOid = spQueryTemp.getAsString("MBR_OID");

			String sSql = " SELECT pref FROM MbrTavbPreference pref " +
					" WHERE pref.iiMbrIdOid = :iiMbrIdOid ";
			Query<?> query = session.createQuery(sSql);
			query.setParameter("iiMbrIdOid", iiQueryMbridOid);
			lstMbrSettlementConfirm = query.list();
			MbrTavbPreference mbrTavbPreference = null;
			if (lstMbrSettlementConfirm.size() > 0) {
				// ilgili kayit döndürülür.
				mbrTavbPreference = (MbrTavbPreference) lstMbrSettlementConfirm.get(0);
				outBag.put("OBJID", mbrTavbPreference.getObjid());
				outBag.put("FLAG", mbrTavbPreference.getFlag());
			}
			else {// Eğer ilgili kayit yoksa yenisi yaratilir.
				SP spMs10 = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.AS19_PURPOSE_TRADE_BLOCKAGE_PREFERENCE);
				SP spCreateNew = new SP();
				spCreateNew.setServiceName(MksServiceEnum.AS19_CREATE_MBR_TAVB_PREFERENCE);
				spCreateNew.put("II_MBR_ID_OID", iiQueryMbridOid);
				spCreateNew.put("FLAG", "1");
				spCreateNew.put("MSG_ID_OID", spMs10.get("MESSAGE_OID").toString());
				spCreateNew = ServiceExecuter.executeInNewTx(spCreateNew);
				CacheUtil.refreshCache(MbrTavbPreference.class, spMs10.get("MESSAGE_OID").toString());
				outBag.put("OBJID", spCreateNew.getAsString("OBJID"));
				outBag.put("FLAG", spCreateNew.getAsString("FLAG"));
			}

		} // end of try
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	/**
	 * SERVICE : MKK_AS19_UPDATE_MBR_TAVB_PREFERENCE VT"deki MBR_TAVB_PREFERENCES tablosundaki ilgili kaydi <b>silip </b>, aynı kaydın (uye bilgisi ayni) ekrandan gelen FLAG bilgisi ile yenisini
	 * <b> yaratir </b>.
	 * 
	 * @param OBJID
	 * @param FLAG
	 * @return OBJID, FLAG
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS19_UPDATE_MBR_TAVB_PREFERENCE)
 public static CSBag updateMbrTavbPreference(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spMs10 = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.AS19_PURPOSE_TRADE_BLOCKAGE_PREFERENCE);
			SP spUpdate = new SP();
			spUpdate.setServiceName(MksServiceEnum.AS19_UPDATE_MBR_TAVB_PREFERENCE);
			spUpdate.put("OBJID", inBag.get("OBJID").toString());
			spUpdate.put("II_MBR_ID_OID", inBag.get("OBJID").toString());
			spUpdate.put("FLAG", inBag.get("FLAG").toString());
			spUpdate.put("MSG_ID_OID", spMs10.get("MESSAGE_OID").toString());
			ServiceExecuter.executeInNewTx(spUpdate);
			
			CacheUtil.refreshCacheWithClear(MbrTavbPreference.class, spMs10.get("MESSAGE_OID").toString());

			createScreenMessage(outBag, "Mesajınız " + spMs10.get("MESSAGE_ID").toString() + " Referans Numarası ile Onaylanmıştır.");
		} // end of try
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}
}
