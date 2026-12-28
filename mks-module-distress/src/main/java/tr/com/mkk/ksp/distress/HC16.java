
package tr.com.mkk.ksp.distress;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressParams;

/**
 * Haciz parametreleri için yazılmış bir sınıftır
 * 
 * @author gerdogdu
 * @author Özlem Ataş
 */
@Component(name = MksComponent.Distress)
public class HC16 {

	/**
	 * Validator methodu
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_UPDATE_PARAMS_validate(SP inSp) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>MKK_HC16_UPDATE_DISTRESS_PARAMS <br>
	 * <b>Amac: </b>Haciz Bilgilerinin Güncellenmesi İçin Yazilmış Bir İş
	 * Servisidir <br>
	 * <b>Spect: </b>Haciz İşlemleri->HC16 Genel Parametreler <br>
	 * <b>Input: </b>MKK_HC_MARJ, MKK_HC_GUN_SAYISI, MKK_HC_KIYMET_FIYAT_TIPI,
	 * MKK_HC_DUSME_GUN_SAYISI, SENDER <br>
	 * <b>Output:</b>-
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC16_UPDATE_DISTRESS_PARAMS, validatorMethod = "processOrder_UPDATE_PARAMS_validate")
	public SP processOrder_UPDATE_PARAMS(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			String distressEvalMarj = inSp.get("MKK_HC_MARJ").toString();
			String distressEvalDay = inSp.get("MKK_HC_GUN_SAYISI").toString();
			String distressEvalSecPriceType = inSp.get("MKK_HC_KIYMET_FIYAT_TIPI").toString();
			String distressDropDay = inSp.get("MKK_HC_DUSME_GUN_SAYISI").toString();

			query = session.createQuery("select dp from DistressParams dp");
			List list = query.list();
			DistressParams distressParams = new DistressParams();
			if (!list.isEmpty()) {
				distressParams = (DistressParams) list.get(0);

				// Update edilecek kayıt, birbirini ezme durumunu engellemek
				// için kilitlenir.
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(distressParams);
					session.refresh(distressParams);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				distressParams.setDistressDropDay(Integer.valueOf(distressDropDay));
				distressParams.setDistressEvaulationDay(Integer.valueOf(distressEvalDay));
				distressParams.setDistressEvaulationMarj(distressEvalMarj);
				distressParams.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				distressParams.setSecPriceType(distressEvalSecPriceType);

				session.update(distressParams);
				session.flush();
			}
			else {
				distressParams.setDistressDropDay(Integer.valueOf(distressDropDay));
				distressParams.setDistressEvaulationDay(Integer.valueOf(distressEvalDay));
				distressParams.setDistressEvaulationMarj(distressEvalMarj);
				distressParams.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				distressParams.setSecPriceType(distressEvalSecPriceType);

				session.save(distressParams);
				session.flush();
			}

			DistressUtil.call_NOTIFICATION(inSp, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}// end of method
}// end of class