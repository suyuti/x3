package tr.com.mkk.ksp.accesscontrol;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgTypeModel;

/**
 * 
 * @author yyilmaz
 * @category Bir kullanıcının sahip olduğu yetkileri aynı üyede başka kullanıcıya da verilmesi için kullanılır. Mesaj İşlevi ayrımı yapılmaksızın, üyenin sahip olduğu tüm yetkiler listelenir.
 *           Kullanıcının hem YT62 Toplu Yetki Aktarım Giriş hemde YT15 Yetki Onay ekranına yetkisi olması durumunda bile yapılan giriş işlemlerinin onay ekranından onaylanması gerekmektedir.
 */

@Component(name = MksComponent.AccessControl)
public class YT62 {

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT62_CREATE)
	public SP create(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			MbrUser usr = null;
			SP userSP = new SP();
			userSP.put("USER_CODE", spin.getAsString("KULLANICIADI"));
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty("USER_OID"))
				usr = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			if (usr == null) {
				throw new KSPException(ErrorConstants.MY12_errorCode, "kullanıcı kodu sistemde tanımlı olmalıdır");
			}

			String userCode = spin.getAsString("KULLANICIADI");
			String senderUserCode = spin.getAsString("SENDER");
			String mbrId = spin.getAsString("UYEKODU");
			String msgCode = spin.getAsString("MESAJKODU");
			String msgPurpose = spin.getAsString("MESAJISLEVI");
			String endDateAuth = spin.getAsString("YETKIBITISTARIHI");
			String aktarilan = spin.getAsString("AKTARILAN");
			String userType = spin.getAsString("USER_TYPE");

			SP memberSp = new SP();
			memberSp.put("MEMBER_ID", mbrId);
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);

			if (!memberSp.existsKey("MBR_OID")) {
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrId });
			}

			if (!StringUtils.isEmpty(endDateAuth)) {
				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDateAuth), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.YT019_errorCode, "Yetki Bitiş Tarihi güncel tarihten küçük olmamalıdır.");
			}

			// validate member
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			spIn.put("MEMBER_ID", mbrId);
			spIn.put("USER_TYPE", spin.get("SENDER_TYPE"));
			spIn.put("MSG_TYPE", KSPConstants.YETKI);
			spIn.put("MSG_FUNCTION", AccessControlConstants.PURPOSE_NEW_USER);
			spIn.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			ServiceExecuter.execute(spIn);
			if (new MsgTypeModel().findByMsgType(msgCode) == null) {
				throw new KSPException(ErrorConstants.MF09_errorCode, "yetki verilecek mesaj kodu tanımlı olmalıdır", new String[] { msgCode });
			}

			if (AccessControlUtil.getDefinedMsgFuncType(msgCode, msgPurpose) == null) {
				throw new KSPException(ErrorConstants.MF10_errorCode, "yetki verilecek mesaj işlevi tanımlı olmalıdır");
			}

			if (AccessControlUtil.isUserHasEnoughPriForAuth(aktarilan, memberSp.getAsString("MBR_OID"), msgCode, msgPurpose) == true) {
				throw new KSPException(ErrorConstants.MY24_errorCode, "Kullanıcının bu yetkisi mevcut");
			}

			MbrUser user = null;
			SP usrSP = new SP();
			usrSP.put("USER_CODE", spin.getAsString("AKTARILAN"));
			usrSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			usrSP = ServiceExecuter.execute(usrSP);
			if (usrSP.existsAndNotEmpty("USER_OID"))
				user = session.get(MbrUser.class, usrSP.getAsString("USER_OID"));

			if (user == null) {
				throw new KSPException(ErrorConstants.MY12_errorCode, "Yetki aktarılacak kullanıcı kodu sistemde tanımlı olmalıdır");
			}

			MbrUser senderUser = null;
			SP senderUserSP = new SP();
			senderUserSP.put("USER_CODE", senderUserCode);
			senderUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			senderUserSP = ServiceExecuter.execute(senderUserSP);
			if (senderUserSP.existsAndNotEmpty("USER_OID"))
				senderUser = session.get(MbrUser.class, senderUserSP.getAsString("USER_OID"));
			else
				throw new KSPException(ErrorConstants.U120_errorCode);

			MbrUser accessedUser = null;
			SP accessedUserSP = new SP();
			accessedUserSP.put("USER_CODE", userCode);
			accessedUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			accessedUserSP = ServiceExecuter.execute(accessedUserSP);
			if (accessedUserSP.existsAndNotEmpty("USER_OID"))
				accessedUser = session.get(MbrUser.class, accessedUserSP.getAsString("USER_OID"));

			/* MKK Değilse */
			if (!userType.equals("1")) {
				if (!user.getMbrIdOid().equals(senderUser.getMbrIdOid()) || !accessedUser.getMbrIdOid().equals(senderUser.getMbrIdOid())) {
					throw new KSPException(ErrorConstants.YT30_errorCode, "Kullanıcı kodu, sisteme bağlanan üye koduna bağlı olmalıdır.");
				}
			}

			if (senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
					&& memberSp.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE)
					&& !user.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.YT48_errorCode);

			String userCodeOid = user.getObjid().toString();
			String forMbrIdOid = memberSp.getAsString("MBR_OID");
			MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(
					msgCode, msgPurpose);
			String msgFuncOid = AccessControlUtil.getDefinedMsgFuncType(msgCode, msgPurpose).getObjid().toString();

			// Kullanıcının yetkisi MBR_USER_AUTH listesinde 'GR' statüsünde
			// olmamalıdır.
			Query<?> query = session.createQuery("select auth from MbrUserAuthEntries as auth " +
					"where auth.mbrUserCodeOid =:mbrUsercodeOid and auth.authMbrIdOid=:forMbrIdOid " +
					"and auth.opType=:opType and auth.msgFunctionOid.objid=:msgFunctionOid " +
					"and auth.opStat=:opStat");
			query.setParameter("mbrUsercodeOid", userCodeOid);
			query.setParameter("forMbrIdOid", forMbrIdOid);
			query.setParameter("opType", AccessControlConstants.OP_ENTER);
			query.setParameter("msgFunctionOid", msgFuncOid);
			query.setParameter("opStat", AccessControlConstants.STATUS_ENTER);

			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.MY40_errorCode, "Kullanıcının bu yetkisi mevcut");
			}

			MbrUser sdrUser = null;
			SP sdrUserSP = new SP();
			sdrUserSP.put("USER_CODE", spin.getAsString("SENDER"));
			sdrUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			sdrUserSP = ServiceExecuter.execute(sdrUserSP);
			if (sdrUserSP.existsAndNotEmpty("USER_OID"))
				sdrUser = session.get(MbrUser.class, sdrUserSP.getAsString("USER_OID"));

			MbrUserAuthEntries userAuthEntry = new MbrUserAuthEntries();
			userAuthEntry.setMbrUserCodeOid(userCodeOid);
			userAuthEntry.setAuthMbrIdOid(forMbrIdOid);
			userAuthEntry.setMsgFunctionOid(msgFunc);
			userAuthEntry.setEntMbrUserCode(sdrUser);
			userAuthEntry.setEntranceDate(new MKKDateTime(true).toDateString());
			if (!StringUtils.isEmpty(endDateAuth))
				userAuthEntry.setEndUserAuthDate(endDateAuth);
			userAuthEntry.setOpStat(AccessControlConstants.STATUS_ENTER);
			userAuthEntry.setOpType(AccessControlConstants.OP_ENTER);
			userAuthEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(userAuthEntry);
			session.flush();

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			AccessControlUtil.call_NOTIFICATION(spin, new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}