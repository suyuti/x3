package tr.com.mkk.ksp.distress;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressInjunctionInformation;

/**
 * @author aaytar
 */
@Component(name = MksComponent.Distress)
public class HC66 {

	@MksService(serviceName = MksServiceEnum.DISTRESS_HC66_NEW_ENTRY)
	public SP newEntry(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		String registryNo = inSP.existsKey("SICIL_NO") ? inSP.getAsString("SICIL_NO") : "";
		String bildirenKurum = inSP.existsKey("BILDIREN_KURUM") ? inSP.getAsString("BILDIREN_KURUM") : "";
		String dsyNo = inSP.existsKey("DOSYA_NO") ? inSP.getAsString("DOSYA_NO") : "";
		String islemTuru = inSP.existsKey("HUKUKI_ISLEM_TURU") ? inSP.getAsString("HUKUKI_ISLEM_TURU") : "";
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			invSp.put("CRI_REG_NO", registryNo);
			invSp.put("INV_STAT", KSPConstants.HEPSI);
			invSp = ServiceExecuter.execute(invSp);

			if (invSp.isEmpty()) {
				throw new KSPException(ErrorConstants.Y123_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");
			}

			Query<?> query = session.createQuery("select di from DistressInjunctionInformation di " +
					"where di.opStat = 'A' " +
					"and di.executiveOffice =:bilkur " +
					"and di.fileNo =:dsyNo " +
					"and di.distReason =:islemTuru  and di.regNoOid =:regNoOid ");
			query.setParameter("bilkur", bildirenKurum);
			query.setParameter("dsyNo", dsyNo);
			query.setParameter("islemTuru", islemTuru);
			query.setParameter("regNoOid", invSp.getAsString("INV_OID"));

			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.TM821_errorCode,
						"Yatırımcıya ait aynı kurum tarafından bildirilmiş aynı dosya numaralı ve aynı hukuki işlem türlü aktif bir kayıt olmamalıdır. ");

			DistressInjunctionInformation distInjunction = new DistressInjunctionInformation();

			distInjunction.setEntryMsgIdOid(inSP.getAsString("MESSAGE_OID"));
			distInjunction.setOpStat(KSPConstants.ACTIVE);
			distInjunction.setRegNoOid(invSp.getAsString("INV_OID"));
			distInjunction.setDistReason(islemTuru);
			distInjunction.setFileNo(dsyNo);
			distInjunction.setExecutiveOffice(bildirenKurum);
			session.save(distInjunction);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.DISTRESS_HC66_CANCEL)
	public SP processCancel(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		String objid = inSP.existsKey("OBJID") ? inSP.getAsString("OBJID") : "";
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj
			 * gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			 * parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu
			 * :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			DistressInjunctionInformation distInjunction = null;
			Query<?> query = session.createQuery("select di from DistressInjunctionInformation di " +
					"where di.opStat = 'A' " +
					"and di.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.TM822_errorCode, "İptal edilecek tedbir bildirim kaydı tanımlı olmalıdır. ");
			else {
				distInjunction = (DistressInjunctionInformation) it.next();
				distInjunction.setOpStat(KSPConstants.PASSIVE);
				distInjunction.setCancelMsgIdOid(inSP.getAsString("MESSAGE_OID"));
				session.update(distInjunction);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}