package tr.com.mkk.ksp.accesscontrol;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author fbahar
 */
@Component(name = MksComponent.AccessControl)
public class YT14CSV {

	/**
	 * ACCESS_CONTROL_PROCESS_PRIVILAGE_CSV
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PROCESS_PRIVILAGE_CSV)
	public SP process(SP orderSP) throws KSPException {
		CsvReader csv = null;
		ArrayList<String> rows = new ArrayList<String>();
		SP toBeSentSP = new SP();
		try {
			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");

			toBeSentSP.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
			toBeSentSP.put("SENDER", orderSP.getAsString("SENDER"));
			toBeSentSP.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));
			toBeSentSP.put("SENDER_MEMBER", orderSP.getAsString("SENDER_MEMBER"));
			toBeSentSP.put("MSG_FUNCTION_OID", orderSP.getAsString("MSG_FUNCTION_OID"));

			while (csv.readRecord()) {

				if (!rows.contains(csv.getRawRecord().replaceFirst(csv.get(0), ""))) {
					toBeSentSP.put("CSV_ROW", csv.getRawRecord());
					toBeSentSP.put("SIRA_NO", csv.get(0));// sira no
					toBeSentSP.put("UYEKODU", csv.get(1));// MKK gibi
					toBeSentSP.put("KULLANICIADI", csv.get(2));// MKKTEST001 gibi
					toBeSentSP.put("MESAJKODU", csv.get(3));// REPORTS gibi
					toBeSentSP.put("ISLEVKODU", csv.get(4));// RP266 gibi
					toBeSentSP.put("ISLEM_TIPI", csv.get(5));// I ya da E
					toBeSentSP.put("YETKIBITISTARIHI", csv.get(6));

					toBeSentSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_PRIVILAGE_CSV_ROW);
					ServiceExecuter.executeInQueue(toBeSentSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);

					rows.add(csv.getRawRecord().replaceFirst(csv.get(0), ""));
				}
				else {
					MessageDetailUtil.createMessageDetail(orderSP.getAsString("MESSAGE_OID"), csv.get(0), csv.getRawRecord(),
							ErrorConstants.MY40_errorCode, true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return new SP();
	}

	/**
	 * ACCESS_CONTROL_PROCESS_PRIVILAGE_CSV_ROW
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PROCESS_PRIVILAGE_CSV_ROW, queueName = "SERVICE_QUEUE")
	public SP processRow(SP orderSP) throws KSPException {

		Session session = null;
		String msgOid = orderSP.getAsString("MESSAGE_OID");
		String siraNo = orderSP.getAsString("SIRA_NO");// sira no

		String islemTipi = orderSP.getAsString("ISLEM_TIPI");// I ya da E
		String mbrId = orderSP.getAsString("UYEKODU");// MKK gibi
		String userCode = orderSP.getAsString("KULLANICIADI");// MKKTEST001 gibi
		String msgType = orderSP.getAsString("MESAJKODU");// REPORTS gibi
		String msgPurpose = orderSP.getAsString("ISLEVKODU");// RP266 gibi

		String tmpStr = null;
		try {
			session = HibernateUtil.getSession();
			tmpStr = "E".equals(islemTipi) ? AccessControlConstants.PURPOSE_GRANT_PRIVILAGE : AccessControlConstants.PURPOSE_REVOKE_PRIVILAGE;

			// giris yetkisi yoksa hata at
			if (YT14CSV.getMbrAuthIdOid(orderSP.getAsString("SENDER_MEMBER"), orderSP.getAsString("SENDER"), KSPConstants.YETKI, tmpStr) == null)
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının mesaj bazında yetkisi olmalıdır.");

			// YT46 error code
			MbrUser mbrUser = null;
			SP userSP = new SP();
			userSP.put("USER_CODE", userCode);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty("USER_OID"))
				mbrUser = session.get(MbrUser.class, userSP.getAsString("USER_OID"));
			if (mbrUser == null || !KSPConstants.AKTIF.equals(mbrUser.getOpStat()))
				throw new KSPException(ErrorConstants.YT87_errorCode, "Yetki tanımlanmak istenen kullanıcı sistemde tanımlı/aktif olmalıdır.");



			if ("I".equals(islemTipi)) {// silme ise
				// silinmek istenen kayit mevcut degilse hata at
				String muaOid = YT14CSV.getMbrAuthIdOid(mbrId, userCode, msgType, msgPurpose);
				if (muaOid == null)
					throw new KSPException(ErrorConstants.YT26_errorCode, "silinmeye calisilan kayit bulunamadi");

				orderSP.put("OBJID", muaOid);// kaydin oidsini ekle
			}

			if (!KSPConstants.MKK_CODE.equals(orderSP.getAsString("SENDER_MEMBER"))) {
				Query<?> query = session.createQuery("select mbr from Member mbr where mbr.mbrId=:mbrId");
				query.setParameter("mbrId", orderSP.get("SENDER_MEMBER").toString());
				List<?> list = query.list();
				Member senderUser = (Member) list.get(0);

				query = session.createQuery("select mbr from Member mbr where mbr.OpMbrIdOid=:OpMbrIdOid and mbr.mbrId=:mbrId");
				query.setParameter("OpMbrIdOid", senderUser.getObjid());
				query.setParameter("mbrId", mbrId);
				list = query.list();
				if (list.size() == 0)
					throw new KSPException(ErrorConstants.YT86_errorCode,
							"Yetki tanımlanmak istenen üye için Ortak Sözleşme Taahhütnamesi olması gerekmektedir");
			}

			MksServiceEnum serviceName = "E".equals(islemTipi) ? MksServiceEnum.ACCESS_CONTROL_GRANT_PRIVILAGE : MksServiceEnum.ACCESS_CONTROL_REVOKE_PRIVILAGE;

			// servis cagrisi
			orderSP.setServiceName(serviceName);
			ServiceExecuter.execute(orderSP);

			tmpStr = "E".equals(islemTipi) ? AccessControlConstants.PURPOSE_APPROVE_GRANT_PRIVILEGE
					: AccessControlConstants.PURPOSE_APPROVE_REVOKE_PRIVILEGE;

			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, siraNo, orderSP.getAsString("CSV_ROW"), null);

		}
		catch (Exception ex) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, siraNo, orderSP.getAsString("CSV_ROW"), new KSPException(ex));
			ExceptionHandler.throwException(ex);
		}

		return orderSP;
	}

	protected static final String getMbrAuthIdOid(String mbrId, String userCode, String msgType, String msgPurpose) throws KSPException {
		SP sp = new SP();
		try {
			sp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			sp.put("USER_CODE", userCode);
			sp.put("MSG_TYPE", msgType);
			sp.put("MSG_PURPOSE", msgPurpose);
			sp.put("MBR_ID", mbrId);
			sp = ServiceExecuter.execute(sp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sp.existsKey("AUTH_ID_OID") ? sp.getAsString("AUTH_ID_OID") : null;
	}

}