package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ROLKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYEKODU;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrRoleDef;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.RoleDef;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgTypeModel;

@Component(name = MksComponent.AccessControl)
public class YT18 {
	public static void newRoleValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_NEW_ROLE <br>
	 * <b>Amac: </b>Yeni rol tanımlar.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_NEW_ROLE, validatorMethod = "newRoleValidator")
	public SP newRole(SP spin) throws KSPException {
		Session session = null;

		try {
			String mbrId = spin.getAsString(PARAM_KEY_UYEKODU);
			String msgCode = spin.getAsString("MESAJKODU");
			String msgPurpose = spin.getAsString("MESAJISLEVI");
			String roleCode = spin.getAsString(PARAM_KEY_ROLKODU);
			String roleName = spin.getAsString("ROLADI");

			String checkType = spin.existsKey("VARLIK_KONTROLU") ? spin.getAsString("VARLIK_KONTROLU") : "";

			session = HibernateUtil.getSession();

			SP rcvSp = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put(PARAM_KEY_MEMBER_ID, mbrId));

			if (!rcvSp.existsKey(PARAM_KEY_MBR_OID)) {
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrId });
			}
			// Üye geçerlilik kontrolü yapılır.
			SP memSP = new SP();
			memSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memSP.put(PARAM_KEY_MEMBER_ID, mbrId);
			memSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			memSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			memSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			memSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			SP memSPout = ServiceExecuter.execute(memSP);
			memSP.putAll(memSPout);

			RoleDef roleDef = null;

			// Rol kodunun kayıtlı olup olmadığı bilgisi bulunuyor.
			Query<?> query = session
					.createQuery("select mbrRoleDef from MbrRoleDef mbrRoleDef, Member mem where mbrRoleDef.roleDef.roleCode =:roleCode " +
							"and mem.mbrId=:mbrCode and mbrRoleDef.memberIdOid = mem.objid");
			query.setParameter("roleCode", roleCode);
			query.setParameter("mbrCode", mbrId);
			List relatedMsgRole = query.list();
			if (!relatedMsgRole.isEmpty()) {
				// role is already defined, no need for redefinition!
				roleDef =  ((MbrRoleDef) relatedMsgRole.get(0)).getRoleDef();
			}

			if (checkType.equals(ErrorConstants.MY34_errorCode) && roleDef != null) {
				throw new KSPException(ErrorConstants.MY34_errorCode, "Rol Kodu daha önceden tanımlı olmamalıdır.");
			}
			else if (checkType.equals(ErrorConstants.MY30_errorCode) && roleDef == null) {
				throw new KSPException(ErrorConstants.MY30_errorCode, "rol kodu tanımlı olmalıdır");
			}

			MbrRoleDef tmpRoleDef = AccessControlUtil.getRoleToMsg(rcvSp.getAsString(PARAM_KEY_MBR_OID), roleCode, msgCode, msgPurpose);

			if (tmpRoleDef != null) {
				// msg_function is already defined, no need for redefinition!
				return new SP();
			}

			if (new MsgTypeModel().findByMsgType(msgCode) == null) {
				throw new KSPException(ErrorConstants.MF09_errorCode, "İlgili Mesajın Tanımlı olması gerekmektedir.", new String[] { msgCode });
			}
			MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(msgCode, msgPurpose);
			if (msgFunc == null) {
				throw new KSPException(ErrorConstants.MF10_errorCode, "İlgili Mesaj işlevinin tanımlı olması gerekmektedir.");
			}

			if (roleDef == null) {
				// yeni bir rol tanımlanıyor...
				roleDef = new RoleDef();
				roleDef.setRoleCode(roleCode);
				roleDef.setRoleDesc(roleName);
				roleDef.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(roleDef);
				session.flush();
			}

			MbrRoleDef mbrRoleDef = new MbrRoleDef();
			mbrRoleDef.setMemberIdOid(rcvSp.getAsString(PARAM_KEY_MBR_OID));
			mbrRoleDef.setRoleDef(roleDef);
			mbrRoleDef.setMsgFunction(msgFunc);
			mbrRoleDef.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			mbrRoleDef.setEntranceDate(new MKKDateTime().getDateTime());
			session.save(mbrRoleDef);
			session.flush();

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new SP();
	}

	public static void deleteRoleValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_DELETE_ROLE <br>
	 * <b>Amac: </b>Belirtilen mesaj işlevini rol tanımından siler.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DELETE_ROLE, validatorMethod = "deleteRoleValidator")
	public SP deleteRole(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String mbrId = spin.getAsString(PARAM_KEY_UYEKODU);
			String msgCode = spin.getAsString("MESAJKODU");
			String msgPurpose = spin.getAsString("MESAJISLEVI");
			String roleCode = spin.getAsString(PARAM_KEY_ROLKODU);

			SP rcvSp = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put(PARAM_KEY_MEMBER_ID, mbrId));

			if (new MsgTypeModel().findByMsgType(msgCode) == null) {
				throw new KSPException(ErrorConstants.MF09_errorCode, "İlgili Mesajın Tanımlı olması gerekmektedir.", new String[] { msgCode });
			}

			MbrRoleDef tmpMbrRoleDef = AccessControlUtil.getRoleToMsg(rcvSp.getAsString(PARAM_KEY_MBR_OID), roleCode, msgCode, msgPurpose);

			List lstAll = AccessControlUtil.getMbrRoleDefByMemberIDAndRoleCode(rcvSp.getAsString(PARAM_KEY_MBR_OID), roleCode);
			if (lstAll.size() == 1) {
				MbrRoleDef lastMbrRole = (MbrRoleDef) lstAll.get(0);
				if (lastMbrRole.equals(tmpMbrRoleDef))
					throw new KSPException(ErrorConstants.YT27_errorCode,
							"Role ait tüm mesaj işlevleri silinemez, en az bir mesaj işlevi tanımlı kalmalıdır.");
			}

			if (tmpMbrRoleDef == null) {
				throw new KSPException(ErrorConstants.MY30_errorCode, "Rol kodu tanımlı olmalıdır");
			}

			tmpMbrRoleDef.setCancelDate(new MKKDateTime().getDateTime());
			tmpMbrRoleDef.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(tmpMbrRoleDef);
			session.flush();

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_DELETE_ROLE_FOREVER <br>
	 * <b>Amac: </b>Rol tanımını tamamen siler.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DELETE_ROLE_FOREVER)
	public SP deleteRoleForever(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String roleCode = spin.getAsString(PARAM_KEY_ROLKODU);
			String mbrCode = spin.getAsString(PARAM_KEY_UYEKODU);

			// Rol kodunun kayıtlı olup olmadığı bilgisi bulunuyor.
			Query<MbrRoleDef> query = session
					.createQuery("select mbrRoleDef from MbrRoleDef mbrRoleDef, Member mem where mbrRoleDef.roleDef.roleCode =:roleCode " +
							"and mem.mbrId=:mbrCode and mbrRoleDef.memberIdOid = mem.objid");
			query.setParameter("roleCode", roleCode);
			query.setParameter("mbrCode", mbrCode);
			List<MbrRoleDef> relatedMsgRole = query.list();

			if (relatedMsgRole.isEmpty()) {
				throw new KSPException(ErrorConstants.MY30_errorCode, "Rol kodu sistemde tanımlı olmalıdır.");
			}

			MbrRoleDef nextMsgRole = new MbrRoleDef();
			for (int i = 0; i < relatedMsgRole.size(); i++) {
				nextMsgRole = relatedMsgRole.get(i);
				nextMsgRole.setCancelDate(new MKKDateTime().getDateTime());
				nextMsgRole.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(nextMsgRole);
			}
			RoleDef tmpRoleDef = nextMsgRole.getRoleDef();
			tmpRoleDef.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.saveOrUpdate(tmpRoleDef);
			session.flush();

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,  KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new SP();
	}

}