/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.common.report;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportUserAuth;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author mdemir
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Common)
public class ReportUserAuthOperation {

	public final static String KEY_CODE_RU_RECORD_STATUS = "RU_RECORD_STATUS";
	private static String KEY_CODE_RU_MBR_USER_TYPE = "RU_MBR_USER_TYPE";

	/**
	 * Report_user_auths tablosundaki rapor kullanıcı tanımlama kaydını
	 * günceller
	 * 
	 * @param spIn input: - serviceName: COMMON_UPDATE_REPORT_USER_AUTH
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_REPORT_USER_AUTH)
	public SP updateReportUserAuth(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;
		StringBuilder sbOldValue = new StringBuilder();
		StringBuilder sbNewValue = new StringBuilder();
		ArrayList oldMbrUserTypes = new ArrayList();
		ArrayList newMbrUserTypes = new ArrayList();

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Mesajın hangi userdan geldiğini bul(mbr_user_code_oid çek)
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spServOut = ServiceExecuter.execute(spService);
			String mbrUserCodeOid = spServOut.getAsString("USER_OID");

			session = HibernateUtil.getSession();

			// Güncellenecek kaydın daha önce report_user_auths tablosunda
			// ilgili kayıtlar varsa eski kayıtlar silinir.
			// daha sonra report_user_auths tablosuna güncellenen değerlerle
			// yeni kayıt atılır
			Query<ReportUserAuth> query = session.createQuery("select ru from ReportUserAuth ru where ru.reportDefinition.objid =:reportDefOid ");
			query.setParameter("reportDefOid", spIn.getAsString("REPORT_DEF_OID"));

			List<ReportUserAuth> list = query.list();

			for (int i = 0; i < list.size(); i++) {

				// Report_user_auth tablosundaki ilgili kaydı sil ve logunu at
				ReportUserAuth ru = list.get(i);

				sbOldValue.append(ru.getRecordStatus());
				ru.setRecordStatus(KSPConstants.STATUS_DELETED);
				sbNewValue.append(ru.getRecordStatus());

				oldMbrUserTypes.add(ru.getMbrUserType().getUserMbrType());
				session.update(ru);

				ReportUtil.insertReportDefLog(ru.getReportDefinition(), KEY_CODE_RU_RECORD_STATUS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid,
						null, null, sbOldValue.toString(), sbNewValue.toString());
			}

			// Report_user_auths tablosuna kayıt atmak için önce atılacak kaydın
			// ilgili report_definition kaydı olup olmadığına bakılır.
			query = session.createQuery("select rd from ReportDefinition rd " +
					"where rd.objid =:reportDefOid ");

			query.setParameter("reportDefOid", spIn.getAsString("REPORT_DEF_OID"));

			it = query.iterate();

			if (!it.hasNext()) {
				// Eklenmek istenen kaydın ilgili report_definitions tablosunda
				// kaydı yoksa bu hatayı ver
				throw new KSPException("Eklenecek kaydın ReportDefinition tablosunda ilgili kaydı olmalıdır.");
			}
			else {

				ReportDefinition rd = (ReportDefinition) it.next();

				for (int i = 0; i < spIn.getSize("REP_AUTH_LIST"); i++) {
					if (true == spIn.get("REP_AUTH_LIST", i, "CHOICE").toBoolean()) {
						newMbrUserTypes.add(spIn.getAsString("REP_AUTH_LIST", i, "USER_MBR_TYPE"));
					}
				}

				// aynı kaydı tekrar insert etmemek için kullanıldı.
				boolean isChanged = false;
				boolean isSizeEqual = newMbrUserTypes.size() == oldMbrUserTypes.size() ? true : false;

				if (isSizeEqual) {
					for (int i = 0; i < newMbrUserTypes.size(); i++) {
						if (!(newMbrUserTypes.get(i).toString().equals(oldMbrUserTypes.get(i).toString()))) {
							isChanged = true;
							break;
						}
					}
				}
				else {
					isChanged = true;
				}

				if (isChanged) {

					// kullanıcı authentication listesinden işaretli olanları
					// çek
					for (int i = 0; i < spIn.getSize("REP_AUTH_LIST"); i++) {

						if (true == spIn.get("REP_AUTH_LIST", i, "CHOICE").toBoolean()) {

							ReportUserAuth ruAdd = new ReportUserAuth();

							// işaretli olan kaydın mbr_user_type değeri
							// Mbr_User_Types tablosunda tanımlı olması
							// gerekiyor
							query = session.createQuery("select rmt from MbrUserType rmt " +
									"where rmt.userMbrType =:userMbrType ");

							query.setParameter("userMbrType", spIn.getAsString("REP_AUTH_LIST", i, "USER_MBR_TYPE"));

							it = query.iterate();
							MbrUserType rmu = null;

							if (!it.hasNext()) {
								// Eğer ilgili kaydın mbr_user_types tablosunda
								// ilgili kaydı yoksa bu hatayı ver
								throw new KSPException("Eklenecek kaydın MbrUserType tablosunda ilgili kaydı olmalıdır.");
							}
							else {
								rmu = (MbrUserType) it.next();

								ruAdd.setMbrUserType(rmu);
								ruAdd.setReportDefinition(rd);

								session.save(ruAdd);
							}
						}
					}

					sbOldValue = new StringBuilder();
					sbNewValue = new StringBuilder();

					for (int i = 0; i < oldMbrUserTypes.size(); i++) {
						if (i == oldMbrUserTypes.size() - 1)
							sbOldValue.append(oldMbrUserTypes.get(i).toString());
						else
							sbOldValue.append(oldMbrUserTypes.get(i).toString()).append(",");
					}

					for (int i = 0; i < newMbrUserTypes.size(); i++) {
						if (i == newMbrUserTypes.size() - 1)
							sbNewValue.append(newMbrUserTypes.get(i).toString());
						else
							sbNewValue.append(newMbrUserTypes.get(i).toString()).append(",");
					}

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RU_MBR_USER_TYPE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							sbOldValue.toString(), sbNewValue.toString());
				}
			}

			session.flush();

			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), "", e.toString(), true);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}