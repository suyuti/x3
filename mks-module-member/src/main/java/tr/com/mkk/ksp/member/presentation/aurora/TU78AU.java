package tr.com.mkk.ksp.member.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberConstants;

public class TU78AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * MBR_ID ile gelen uyenin Dibs Aktarim Parametresini dondurur. ACCOUNT_GET_MEMBER_DIBS_TRANSFER_STAT input : MBR_ID output : DIBS_TRANSFER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_GET_MEMBER_DIBS_TRANSFER_STAT, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_GET_MEMBER_DIBS_TRANSFER_STAT)
 public static CSBag getDibsTransferStat(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			if (!inBag.existsBagKey("MBR_ID"))
				ExceptionHandler.throwCSException("Üye Seçilmedi");
			String mbrId = inBag.get("MBR_ID").toString();
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mbr.dibsTransfer " +
					"from Member as mbr " +
					"where mbr.mbrId = :mbrId");
			query.setMaxResults(1);
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			if (list.size() > 0)
				outBag.put("DIBS_TRANSFER", list.get(0).toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * Parametre ile gelen uyenin TRANSFER alanini gunceller. ACCOUNT_UPDATE_DIBS_TRANSFER_STAT input : MBR_ID, TRANSFER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_UPDATE_DIBS_TRANSFER_STAT)
 public static CSBag updateDibsTransferStat(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.DIBS, MemberConstants.PURPOSE_UPDATE_DIBS_TRANSFER_FLAG);

			// MESAJIN İŞLENMESİ
			spIn.put("MBR_ID", inBag.get("MBR_ID").toString());
			spIn.put("DIBS_TRANSFER", inBag.get("DIBS_TRANSFER").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_DIBS_TRANSFER_FLAG);

			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirildi");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
