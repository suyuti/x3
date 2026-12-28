package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

public class TH98AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_TH98_GET_INV_ADDRESS_UPDATE input : REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH98_GET_INV_ADDRESS_UPDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH98_GET_INV_ADDRESS_UPDATE)
 public static CSBag getInvAddressUpdate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			int regNo = inBag.get("REG_NO").toInteger();

			Query<TempAddress> query = session.createQuery("select ta from TempAddress as ta " +
					"where ta.investor.registryNo = :regNo " +
					"and ta.opStat = :opStat " +
					"and ta.addressClass='I'");

			query.setParameter("regNo", regNo);
			query.setParameter("opStat", "GR");
			List<TempAddress> list = query.list();
			County county = null;
			for (int i = 0; i < list.size(); i++) {
				TempAddress invAddressUpdate = list.get(i);
				outBag.put("TABLE", i, "ACC_STAT_OBJID", invAddressUpdate.getObjid());
				outBag.put("TABLE", i, "REG_NO", invAddressUpdate.getInvestor().getRegistryNo());
				outBag.put("TABLE", i, "POSTA_KODU", invAddressUpdate.getUpdatingAddress().getPostalCode());
				outBag.put("TABLE", i, "NEW_POSTA_KODU", invAddressUpdate.getPostalCode());
				outBag.put("TABLE", i, "IL", null != invAddressUpdate.getUpdatingAddress().getCityIdOId()
						? CacheHelper.getCacheByOid(invAddressUpdate.getUpdatingAddress().getCityIdOId(), City.class).getCityDesc() : "");
				outBag.put("TABLE", i, "NEW_IL", null != invAddressUpdate.getCityIdOId()
						? CacheHelper.getCacheByOid(invAddressUpdate.getCityIdOId(), City.class).getCityDesc() : "");

				if (null != invAddressUpdate.getUpdatingAddress().getCityIdOId())
					county = AccountUtil.getCountyByCode(
							CacheHelper.getCacheByOid(invAddressUpdate.getUpdatingAddress().getCityIdOId(), City.class).getCityCode(),
							invAddressUpdate.getUpdatingAddress().getTownship());
				if (null != county)
					outBag.put("TABLE", i, "ILCE", county.getCountyDesc());

				if (null != invAddressUpdate.getUpdatingAddress().getCityIdOId() && null != invAddressUpdate.getTownship())
					county = AccountUtil.getCountyByCode(
							CacheHelper.getCacheByOid(invAddressUpdate.getUpdatingAddress().getCityIdOId(), City.class).getCityCode(),
							invAddressUpdate.getTownship());
				if (null != invAddressUpdate.getCityIdOId() && null != invAddressUpdate.getTownship())
					county = AccountUtil.getCountyByCode(CacheHelper.getCacheByOid(invAddressUpdate.getCityIdOId(), City.class).getCityCode(),
							invAddressUpdate.getTownship());

				if (null != county)
					outBag.put("TABLE", i, "NEW_ILCE", county.getCountyDesc());

			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH98_PROCESS_INV_ADDRESS_UPDATE input :
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH98_PROCESS_INV_ADDRESS_UPDATE)
 public static CSBag processInvAddressUpdate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			String purpose = ONAY.equals(processType) ? AccountConstants.PURPOSE_CONFIRM_INV_ADDRESS_MKK_UPDATE
					: AccountConstants.PURPOSE_CANCEL_INV_ADDRESS_MKK_UPDATE;

			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, purpose);

			String userType = spIn.get("SENDER_TYPE").toString();
			if (!userType.equals(MKK_KULLANICISI)) {
				throw new KSPException(YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
			}

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isChecked = false;
			int size = inBag.getSize("TABLE");
			spIn.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_INV_ADDRESS_MKK_UPDATE);
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("REG_NO", inBag.get("TABLE", i, "REG_NO").toString());
					spIn.put("PURPOSE", purpose);
					spIn.put("PROCESS_TYPE", processType);
					ServiceExecuter.execute(spIn);
				}
			}

			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}