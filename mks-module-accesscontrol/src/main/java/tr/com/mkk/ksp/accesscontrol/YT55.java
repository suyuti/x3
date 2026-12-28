package tr.com.mkk.ksp.accesscontrol;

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
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

// Yetki tarihi=güncel tarih olan kayıtların MBR_USER_AUTH_DATE tablosundan
// silinmesi
// ve kaldırılan kayda ait bilgilerin MBR_USER_AUTH_ENTRIES tablosuna onaylanmış
// yetki kaldırma kaydı olarak atanması sağlanmaktadır.

/**
 * @author yyilmaz
 * @DATE 28.11.2008
 *
 */
@Component(name = MksComponent.AccessControl)
public class YT55 {

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_YT55_BATCH <br>
	 * <b>Amac: </b> YT55 YETKİ BİTİŞ TARİHİ KONTROL BATCH <br>
	 * <b>Spect: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=10715397 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT55_BATCH)
	public SP changeMbrUserAuth(SP spin) throws KSPException {

		SP spout = new SP();

		Session session = null;
		Iterator iterator = null;
		Query<?> query = null;
		int orderSum = 0;

		try {
			session = HibernateUtil.getSession();

			// Yetki bitiş tarihi kontrolu yapılır.

			MkkLogger.log(MkkLevel.INFO, "End_User_Auth_Date alanı güncel tarih olan kayıtlar siliniyor.");

			// END_USER_AUTH_DATE alanı dolu olan kayıtlardan güncel tarih
			// durumundaki
			// kaydın 1-record_status_'D' 2-last_change_date=günceltarih
			// olacaktır.
			// END_USER_AUTH_DATE alanı boşsa işlem sona erer.

			String today = new MKKDateTime(true).toDateString();

			query = session.createQuery("select mua from MbrUserAuth mua where mua.endUserAuthDate<=to_date(:date, 'yyyymmdd') ");
			query.setParameter("date", today);
			iterator = query.iterate();
			while (iterator.hasNext()) {
				MbrUserAuth mua = (MbrUserAuth) iterator.next();
				mua.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(mua);

				// MBR_USER_AUTH_ENTRIES tablosuna kayıt atılır.

				SP userSP = new SP();
				userSP.put("USER_CODE", KSPConstants.MKK_BATCH_USER);
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);
				String sdrUserCodeOid = userSP.getAsString("USER_OID");
				MbrUser sdrUser = session.get(MbrUser.class, sdrUserCodeOid);

				MbrUserAuthEntries muae = new MbrUserAuthEntries();
				muae.setMsgFunctionOid(mua.getMsgFunction());
				muae.setMbrUserCodeOid(mua.getMbrUser().getObjid());
				muae.setAuthMbrIdOid(mua.getMemberIdOid());
				muae.setOpType("C");
				muae.setOpStat(AccessControlConstants.STATUS_APPROVE);
				muae.setEntMbrUserCode(sdrUser);// Batch User
				muae.setEntranceDate(new MKKDateTime(true).toDateString());
				muae.setAppMbrUserCodeOid(sdrUser.getObjid());// Batch User
				muae.setApprovalDate(new MKKDateTime(true).toDateString());
				muae.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				muae.setGrantEntryOid(mua.getObjid());
				muae.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				muae.setEndUserAuthDate(mua.getEndUserAuthDate());
				EntityUtil.saveOrUpdateEntity(muae);
				orderSum++;

			}
			session.flush();
			
			MkkLogger.log(MkkLevel.INFO, "End_User_Auth_Date alanı güncel tarih olan kayıtları silen servis bitti.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
			HibernateUtil.closeIterator(iterator);

		}
		return spout;
	}// end of method
}// end of class