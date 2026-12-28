package tr.com.mkk.ksp.dibs;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;

@Component(name = MksComponent.Dibs)
public class DB26 implements KSPConstants, ErrorConstants {
	/**
	 * EMKT_DB26_PROCESS DB26 Kıymet İşlemi Bildirimi Mesajlarının İşlenmesi
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.EMKT_DB26_PROCESS)
	public SP processOrder_GELEN_DEPODEVIR(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		EMKTGiden giden = null;
		try {
			session = HibernateUtil.getSession();

			Query q = session.createQuery(
					"Select emktGiden from EMKTGiden emktGiden where emktGiden.sorguNumarasi =:sorguNumarasi and emktGiden.mesajKodu =:mesajKodu ");
			q.setParameter("sorguNumarasi", spin.getAsString("ISLEM_NUMARASI").substring(spin.getAsString("ISLEM_NUMARASI").length() - 7));
			q.setParameter("mesajKodu", DIBSConstants.MESAJ_KODU_D06);
			Iterator it = q.iterate();
			if (!it.hasNext()) {
				spin.put("MSG_FUNCTION", DIBSConstants.DB_PROCESS_APPROVE_D06_MESSAGE);
				throw new KSPException(DB024_errorCode, "");
			}
			else {
				giden = (EMKTGiden) it.next();
				giden.setDurum(DIBSConstants.EMKT_STAT_OK);
				session.update(giden);
				session.flush();
			}
		}
		catch (KSPException e) {
			String orderIndex = "";
			if (spin.existsKey(DIBSConstants.DB_MESSAGE_ORDER_INDEX))
				orderIndex = spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX);
			else
				orderIndex = "1";
			DIBSUtil.call_NOTIFICATION(spin,
					orderIndex,
					e.getCode(),
					e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		spOut.put(DIBSConstants.DB_MESSAGE_MESSAGE_OID, spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
		return spOut;
	}
}