package tr.com.mkk.ksp.unknownshare;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;

@Component(name = MksComponent.UnknownShare)
public class BP64 {
	/**
	 * Service Type : MKS service BATCH Service Name: MKK_SERVICE_BP64_BATCH
	 * 
	 * @throws KSPException
	 * @throws CSException Spect : https://confluence.mkk.com.tr/pages/viewpage.action?pageId= 24906628
	 */

	@MksService(serviceName = MksServiceEnum.MKK_SERVICE_BP64_BATCH)
	public SP process(SP spIn) throws KSPException {
		SP notifSP = new SP();
		Session session = null;
		String mbrId = "";
		boolean mkkNotif = false;
		int index = 0;
		int orderSum = 0;
		try {

			notifSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			notifSP.put("MSG_FUNCTION_OID", spIn.getAsString("MSG_FUNCTION_OID"));
			notifSP.put("SENDER_MEMBER_OID", spIn.getAsString("SENDER_MEMBER_OID"));

			SP spAraciKurum = UnknownShareUtil.callAccountGetMemebersByTypeAndClass(KSPConstants.ARACI_KURULUS);

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select adef from AddDefCodeTrans adef " +
					"where adef.opStat =:opStat " +
					"and  adef.talimatKodu =:talimatKodu " +
					"and  adef.transformDate =to_date(:transformDate, 'yyyymmdd') ");

			query.setParameter("opStat", KSPConstants.BP_LAPPROVE);
			query.setParameter("talimatKodu", KSPConstants.INST_MAKBC_MAKBG);
			query.setParameter("transformDate", new MKKDateTime(true).toDateString());

			Iterator<?> it = query.iterate();
			while (it.hasNext()) {
				orderSum++;
				AddDefCodeTrans addDefCodeTrans = (AddDefCodeTrans) it.next();
				String isinMicOid = addDefCodeTrans.getIsinMicOid();
				String oldIsinMicOid = addDefCodeTrans.getOldIsinMicOid();
				notifSP.put("TABLE", index, "ISIN", UnknownShareUtil.getIsinFromIsinMicOid(isinMicOid));
				notifSP.put("TABLE", index, "OLD_ISIN", UnknownShareUtil.getIsinFromIsinMicOid(oldIsinMicOid));
				index++;
				HibernateUtil.evict(addDefCodeTrans);
			}
			if (index > 0) {
				for (int j = 0; j < spAraciKurum.getSize("LIST"); j++) {
					mbrId = spAraciKurum.getAsString("LIST", j, "MBR_ID").toString();
					notifSP.put("MBR_ID", mbrId);
					UnknownShareUtil.callNotificationInNewTx(notifSP, "", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
				}
				index = 0;
				if (mkkNotif == false) {
					notifSP.put("MBR_ID", UnknownShareConstants.MKK_USER);
					UnknownShareUtil.callNotificationInNewTx(notifSP, "", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
					mkkNotif = true;
				}
			}

			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		catch (Exception e) {
			UnknownShareUtil.callNotificationInNewTx(notifSP, "1", new KSPException(e).getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}
}