package tr.com.mkk.ksp.trade;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrTavbPreferenceModel;
import tr.com.mkk.ksp.trade.orm.MbrTavbPreference;

@Component(name = MksComponent.Trade)
public class AS119 implements KSPConstants {

	/**
	 * AS19_GET_MBR_TAVB_PREFERENCE ilgili üyenin TAVB tercihini dondurur. Yoksa
	 * bos gonderir.
	 * 
	 * @param II_MBR_ID_OID
	 * @retun FLAG
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS19_GET_MBR_TAVB_PREFERENCE)
	public SP getMbrTavbPreference(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String iiQueryMbrIdOid = spin.get("II_MBR_ID_OID").toString();		
			MbrTavbPreference mbrTavbPreference= new MbrTavbPreferenceModel().findByIiMbrIdOid(iiQueryMbrIdOid);

			if (mbrTavbPreference != null ) {
				// ilgili kayit döndürülür.
				spOut.put("OBJID", mbrTavbPreference.getObjid());
				spOut.put("FLAG", mbrTavbPreference.getFlag());
			}
		} // end of try
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		} // finally
		return spOut;
	}// process_newMbrSettlementConfirm

	/**
	 * AS19_UPDATE_MBR_TAVB_PREFERENCE Gelen Kayit eger mevcutsa silinir ve ayni
	 * özellikde yenisi yaratilir Yoksa yenisi yaratilir.
	 * 
	 * @param OBJID
	 * @param FLAG
	 * @param MSG_ID_OID
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS19_UPDATE_MBR_TAVB_PREFERENCE)
	public SP updateMbrTavbPreference(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();
			MbrTavbPreference mbrTavbPreference = null;
			mbrTavbPreference = session.get(MbrTavbPreference.class, spin.getAsString("OBJID"));

			// Yenisi yaratildi.
			spOut.setServiceName(MksServiceEnum.AS19_CREATE_MBR_TAVB_PREFERENCE);
			spOut.put("II_MBR_ID_OID", mbrTavbPreference.getIiMbrIdOid());
			spOut.put("FLAG", spin.getAsString("FLAG"));
			spOut.put("MSG_ID_OID", mbrTavbPreference.getMsgIdOid());
			spOut = ServiceExecuter.execute(spOut);

			// Eskisi silindi.
			mbrTavbPreference.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.saveOrUpdate(mbrTavbPreference);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		} // finally

		return spOut;
	}// process_newMbrSettlementConfirm

	/**
	 * AS19_CREATE_MBR_TAVB_PREFERENCE
	 * 
	 * @param FLAG
	 * @param II_MBR_ID_OID
	 * @param MSG_ID_OID
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS19_CREATE_MBR_TAVB_PREFERENCE)
	public SP createMbrTavbPreference(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();
			MbrTavbPreference mbrNewTavbPreference = new MbrTavbPreference();
			mbrNewTavbPreference.setMsgIdOid(spin.getAsString("MSG_ID_OID"));
			mbrNewTavbPreference.setIiMbrIdOid(spin.getAsString("II_MBR_ID_OID"));
			mbrNewTavbPreference.setFlag(spin.getAsString("FLAG"));
			session.save(mbrNewTavbPreference);
			session.flush();
			spOut.put("OBJID", mbrNewTavbPreference.getObjid());
			spOut.put("II_MBR_ID_OID", mbrNewTavbPreference.getIiMbrIdOid());
			spOut.put("FLAG", mbrNewTavbPreference.getFlag());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		} // finally

		return spOut;
	}// process_newMbrSettlementConfirm

}// class AS30