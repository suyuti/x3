package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author skilic
 *
 **/

@Component(name = MksComponent.AccessControl)
public class YT78 implements KSPConstants {

	/**
	 * <b>Servis adi: </b>YT78_AUTO_CANCEL_MBR_USER_AUTH <br>
	 * <b>Amac: </b> kullanıcı işlem durumu='İşlem Yapamaz' ve İşlem Yapamama Nedeni='Kullanıcı İşten Ayrıldı' (mbr_users.op_stat_sub_type='IA') ise bu kullanıcıya ait mbr_user_auth tablosundaki
	 * record_status='A' olan kayıtlar record_status='D' olarak güncellenir. mbr_user_auth tablosundan silinen (record_status=D) her kayıt için mbr_user_auth_entries tablosuna ilgili yetki için yetki
	 * kaldırma kaydı atılacaktır.
	 * 
	 * <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=36570152 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 **/

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YT78_AUTO_CANCEL_MBR_USER_AUTH)
	public SP process(SP spIn) throws KSPException {
		Iterator<String> iter = null;
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery("select muAuth.objid from MbrUser mu, MbrUserAuth muAuth where "
			        + " mu = muAuth.mbrUser and mu.opStatSubType = :opStatSubType ");

			query.setParameter("opStatSubType", KSPConstants.ISLEM_YAPAMAZ_IA);
			iter = query.iterate();
			if (!iter.hasNext())
				MkkLogger.log(MkkLevel.INFO, "Yetkisi silinecek işten ayrılan kullanıcı kaydı bulunamadı.");

			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, KSPConstants.MKK_BATCH_USER);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(AccessControlConstants.PURPOSE_YT78_DELETE_MBR_USER, "50").getKeyValue());

			int index = 0;

			SP paketSP = new SP();
			paketSP.put(PARAM_KEY_PACKAGE_SIZE, packageSize);
			paketSP.put(PARAM_KEY_USER_OID, userSP.getAsString(PARAM_KEY_USER_OID));
			paketSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT78_DELETE_MBR_USER_AUTH_TRACK);

			while (iter.hasNext()) {
				String objid = iter.next();
				paketSP.put(PARAM_KEY_LIST, index, PARAM_KEY_OBJID, objid);
				index++;
				orderSum++;
				if (index == packageSize) {
					ServiceExecuter.executeInQueue(paketSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
					index = 0;
					paketSP.remove(PARAM_KEY_LIST);
				}
			}

			if (paketSP.getSize(PARAM_KEY_LIST) > 0)
				ServiceExecuter.executeInQueue(paketSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
			HibernateUtil.closeIterator(iter);
		}

		return spIn;
	}

	/**
	 * SERVICE NAME : ACCESS_CONTROL_YT78_DELETE_MBR_USER_AUTH_TRACK
	 * 
	 * 
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT78_DELETE_MBR_USER_AUTH_TRACK)
	public SP delete_MBR_USER_AUTH_TRACK(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			MbrUser user = CacheHelper.getCacheByOid(spin.getAsString(PARAM_KEY_USER_OID), MbrUser.class);

			String mbrUserAuthObjid;
			MbrUserAuth muAuth;
			for (int i = 0; i < spin.getSize(PARAM_KEY_LIST); i++) {
				mbrUserAuthObjid = spin.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OBJID);

				// Delete
				muAuth = session.get(MbrUserAuth.class, mbrUserAuthObjid);
				muAuth.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(muAuth);

				// Log
				MbrUserAuthEntries muAuthEntries = new MbrUserAuthEntries();
				muAuthEntries.setMbrUserCodeOid(muAuth.getMbrUser().getObjid());
				muAuthEntries.setAuthMbrIdOid(muAuth.getMemberIdOid());
				muAuthEntries.setOpType(KSPConstants.CIKIS);
				muAuthEntries.setEntMbrUserCode(user);
				muAuthEntries.setAppMbrUserCodeOid(user.getObjid());
				muAuthEntries.setApprovalDate(new MKKDateTime(true).toDateString());
				muAuthEntries.setApprovalTime(new MKKDateTime(false).toTimeString());
				muAuthEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				muAuthEntries.setGrantEntryOid(muAuth.getObjid());
				muAuthEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				muAuthEntries.setEndUserAuthDate(muAuth.getEndUserAuthDate());
				muAuthEntries.setOpStat(KSPConstants.ONAY);
				muAuthEntries.setMsgFunctionOid(muAuth.getMsgFunction());
				EntityUtil.saveOrUpdateEntity(muAuthEntries);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}