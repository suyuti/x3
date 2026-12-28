/*
 * Created on 03.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAGLANAN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANICIADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJISLEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJMATRIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MY24_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_VERSIYON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_MODUL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_MODULS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_MODULS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_MODUL_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ROLADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYEKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYEKODU_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKIBITISTARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FROM_MBR_USER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MENU_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OBJ_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OST_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ROLE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_TYPE;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrRoleDef;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrix;
import tr.com.mkk.ksp.accesscontrol.orm.RoleDef;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YT14 Kullanıcılara Yetkilendirme/Yetki Geri Alma Ekranı
 * 
 * @author bsavurur
 *
 */
public class YT14AU extends AuroraScreenUI {
	
	private static final String AUTHORITY_APPROVAL_MESSAGE 		= "Yetkiler YT15 Yetki-Onay ekraninda onaya düşmüştür.";
	private static final String COMMON_CRITERIA_ORDER_BY_SQL	= " order by mbr.mbrId, auth.msgFunction.msgType.msgType, auth.msgFunction.msgFunction ";
	private static final String MENU_OBJ_DIGER 					= "Diger";

	/**
	 * Üyedeki rolleri getiri.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_GET_DEFINED_ROLES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT14_GET_DEFINED_ROLES)
	public static CSBag getDefinedRoles(CSBag inBag) throws CSException {
		CSBag outBag 	= new CSBag();
		String rolKodu 	= inBag.get("ROLKODU").toString();
		String uyeKodu 	= inBag.get(PARAM_KEY_UYEKODU).toString();
		try {

			List<MbrRoleDef> roles = AccessControlUtil.getMbrRoleDefByMemberIDAndRoleCode(AccessControlUtil.getMemberOid(uyeKodu), rolKodu);
			if (roles != null) {
				for (int i = 0; i < roles.size(); ++i) {
					MbrRoleDef mbrRoleDef = roles.get(i);

					outBag.put("TANIMLIROLLER", i, "MESAJ", mbrRoleDef.getMsgFunction().getMsgType().getMsgType());
					outBag.put("TANIMLIROLLER", i, "ISLEV", getMsgFunctionDesc(mbrRoleDef.getMsgFunction()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_ROL_ATA)
	public static CSBag processAssignRole(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spout 			 = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_ASSIGN_ROLE);

			SP baglananUye = new SP();
			baglananUye.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			baglananUye.put(PARAM_KEY_MEMBER_ID, inBag.get(PARAM_KEY_BAGLANAN_UYE_KODU).toString());
			baglananUye = ServiceExecuter.execute(baglananUye);

			RoleDef roleDef = getRoleDef(inBag.get(PARAM_KEY_ROLADI).toString());
			if (roleDef == null)
				throw new KSPException(ErrorConstants.MY30_errorCode, "rol kodu tanımlı olmalıdır");

			List<MbrRoleDef> roleMessages = AccessControlUtil.getMbrRoleDefByMemberIDAndRoleCode(baglananUye.getAsString(PARAM_KEY_MBR_OID), inBag.get(PARAM_KEY_ROLADI).toString());

			if (!roleMessages.isEmpty()) {
				
				String coreUserName = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
				SP spin 			= new SP();
				
				String connectingMbrCode = inBag.get(PARAM_KEY_BAGLANAN_UYE_KODU).toString();
				String roleAssingMbrCode = inBag.get("ROL_VERILEN_UYE_KODU").toString();
				String roleName 		 = inBag.get(PARAM_KEY_ROLADI).toString();
				String authExpireDate 	 = inBag.get(PARAM_KEY_YETKIBITISTARIHI).toString();
				String userName 		 = inBag.get(PARAM_KEY_KULLANICIADI).toString();
				
				MbrUser mbrUser = AccessControlUtil.getMemberUser(inBag.get(PARAM_KEY_KULLANICIADI).toString());
				if (mbrUser == null) 
					throw new KSPException(ErrorConstants.MY12_errorCode, "kullanıcı kodu sistemde tanımlı olmalıdır");
				
				for (int i = 0; i < roleMessages.size(); ++i) {
					spin.putAll(spout);
					
					MbrRoleDef roleMsg = roleMessages.get(i);

					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASSIGN_ROLE);
					spin.put("MSG_FUNCTION", 								roleMsg.getMsgFunction().getMsgFunction());
					spin.put("MSG_TYPE", 									roleMsg.getMsgFunction().getMsgType().getMsgType());
					spin.put(PARAM_KEY_BAGLANAN_UYE_KODU, 					connectingMbrCode);
					spin.put("ROL_VERILEN_UYE_KODU", 						roleAssingMbrCode);
					spin.put(PARAM_KEY_ROLADI, 								roleName);
					spin.put(PARAM_KEY_YETKIBITISTARIHI, 					authExpireDate);
					spin.put(PARAM_KEY_KULLANICIADI, 						userName);
					spin.put("USER_TYPE", 									mbrUser.getMbrUserType().getUserMbrType());
					spin.put(PARAM_KEY_SENDER, 								coreUserName);	
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, i + 1);
					
					errMsg.append(accessControlAssignRoleWithErrorMessage(spin, roleMsg));
				}
			}

			if (errMsg.length() > 0) 
				ExceptionHandler.throwCSException(errMsg.toString());
			
			createScreenMessage(outBag, AUTHORITY_APPROVAL_MESSAGE);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param 	inBag
	 * @return 
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_GET_MSG_PURPOSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT14_GET_MSG_PURPOSES)
	public static CSBag getMsgPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			
			String userCode = inBag.get("USERCODE").toString();
			MbrUser mbrUser = AccessControlUtil.getMemberUser(userCode);
			String msgType 	= inBag.get("MSG_TYPE").toString();
			
			if (mbrUser!=null) {

				List<String> menuObjList = new ArrayList<>();

				if (inBag.existsBagKey(PARAM_KEY_REPORT_MODULS_LIST)) {
					for (int i = 0; i < inBag.getSize(PARAM_KEY_REPORT_MODULS_LIST); i++) {
						if (inBag.get(PARAM_KEY_REPORT_MODULS_LIST, i, PARAM_KEY_SECIM).toString().equals("1"))
							menuObjList.add(inBag.get(PARAM_KEY_REPORT_MODULS_LIST, i, "REPORT_MODUL_OBJID").toString());	
					}
				}

				List<MsgMbrMatrix> purposes = new ArrayList<>();
				
				if (!menuObjList.isEmpty()) {
					if (menuObjList.contains(MENU_OBJ_DIGER)) {
						menuObjList.remove(MENU_OBJ_DIGER);
						purposes.addAll(getMsgMbrMatrixByMsgAnduserTypeAndMenuNameForOnlyThisMenu(msgType, mbrUser.getMbrUserType().getUserMbrType(), "Raporlar"));
					}
					
					purposes.addAll(getMsgMbrMatrixByMsgAnduserTypeAndMenuObjList(msgType, mbrUser.getMbrUserType().getUserMbrType(), menuObjList));
				}
				else {
					if (inBag.existsBagKey("GOZETIM_YETKILISI")) {
						purposes.addAll(AccessControlUtil.getMsgMbrMatrixByMsgAnduserType(KSPConstants.MEVITAS, mbrUser.getMbrUserType().getUserMbrType()));
						purposes.addAll(AccessControlUtil.getMsgMbrMatrixByMsgAnduserType(KSPConstants.UYE, 	mbrUser.getMbrUserType().getUserMbrType()));
						purposes.addAll(AccessControlUtil.getMsgMbrMatrixByMsgAnduserType(KSPConstants.REPORTS, mbrUser.getMbrUserType().getUserMbrType()));
					}
					else
						purposes = AccessControlUtil.getMsgMbrMatrixByMsgAnduserType(msgType, mbrUser.getMbrUserType().getUserMbrType());
				}

				for (int i = 0; i < purposes.size(); ++i) {
					MsgMbrMatrix matrix = purposes.get(i);
					outBag.put(PARAM_KEY_PURPOSE_LIST, i, "SELECTED", 0);
					outBag.put(PARAM_KEY_PURPOSE_LIST, i, "NAME", matrix.getMsgFunction().getMsgFunction());
					outBag.put(PARAM_KEY_PURPOSE_LIST, i, "VALUE", getMsgFunctionDesc(matrix.getMsgFunction()));
				}
			}

			List<MbrUserAuth> auths = getMbrUserAuthByUserCodeMsgType(userCode, msgType, inBag.get(PARAM_KEY_MBR_ID).toString());

			if(auths!= null && !auths.isEmpty()) {
				for (int index = 0; index < auths.size(); ++index) {
					MbrUserAuth auth = auths.get(index);

					SP memberSp = new SP();
					memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					memberSp.put("OID", auth.getMemberIdOid());
					memberSp = ServiceExecuter.execute(memberSp);

					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_UYEKODU, 		 memberSp.getAsString(PARAM_KEY_MBR_ID));
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJKODU, 		 auth.getMsgFunction().getMsgType().getMsgType());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, "MESAJADI", 				 auth.getMsgFunction().getMsgType().getMsgTypeDesc());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJISLEVI, 	 auth.getMsgFunction().getMsgFunction());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_PURPOSE_DESC,     getMsgFunctionDesc(auth.getMsgFunction()));
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_YETKIBITISTARIHI, StringUtils.trimToEmpty(auth.getEndUserAuthDate()));
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_OBJID, 			 auth.getObjid());
				}				
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_GET_YETKILER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT14_GET_YETKILER)
	public static CSBag getAssignedMsgTypeAndFunctions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String userCode = inBag.get(PARAM_KEY_KULLANICIADI).toString();
			String uyeKodu = "";

			List<MbrUserAuth> auths = null;
			if (inBag.existsBagKey(PARAM_KEY_UYEKODU) && StringUtils.isNotBlank(inBag.get(PARAM_KEY_UYEKODU).toString())) {
				uyeKodu = inBag.get(PARAM_KEY_UYEKODU).toString();
				auths = AccessControlUtil.getMbrUserAuth(userCode, uyeKodu);
			}
			else if (inBag.existsBagKey(PARAM_KEY_OST_LIST) && inBag.getSize(PARAM_KEY_OST_LIST) > 0) {
				ArrayList<String> ostlist = new ArrayList<>();
				
				for (int i = 0; i < inBag.getSize(PARAM_KEY_OST_LIST); i++) {
					
					if (inBag.get(PARAM_KEY_OST_LIST, i, PARAM_KEY_SECIM).toString().equals("1"))
						ostlist.add(inBag.get(PARAM_KEY_OST_LIST, i, PARAM_KEY_UYEKODU).toString().trim());
				}

				if (!ostlist.isEmpty())
					auths = getMbrUserAuthWithOST(userCode, ostlist);
			}
			else
				ExceptionHandler.throwCSException("Üye Kodu veya OST dolu olmalıdır.");
			
			if (auths != null) {
				MbrUserAuth auth;
				for (int index = 0; index < auths.size(); ++index) {
					auth = auths.get(index);

					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_UYEKODU, 	     AccessControlUtil.getMemberByOid(auth.getMemberIdOid()).getMbrId());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJKODU, 	 	 auth.getMsgFunction().getMsgType().getMsgType());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, "MESAJADI", 			 	 auth.getMsgFunction().getMsgType().getMsgTypeDesc());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJISLEVI,  	 auth.getMsgFunction().getMsgFunction());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_PURPOSE_DESC, 	 getMsgFunctionDesc(auth.getMsgFunction()));
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_OBJID, 			 auth.getObjid());
					outBag.put(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_YETKIBITISTARIHI, StringUtils.trimToEmpty(auth.getEndUserAuthDate()));
				}
			}

			outBag.put(PARAM_KEY_USER_CODE, userCode);
			outBag.put(PARAM_KEY_MBR_ID, uyeKodu);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name: MKK_YT14_HAS_PRIVILAGE
	 * 
	 * @param 	inBag: USER_CODE, MBR_ID, MSG_TYPE_0, PURPOSE_0, MSG_TYPE_1, PURPOSE_1, ... MSG_TYPE_9, PURPOSE_9,
	 * @return	outBag: HAS_PRIVILAGE_0, HAS_PRIVILAGE_1, ... HAS_PRIVILAGE_9
	 * @throws 	CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_HAS_PRIVILAGE)
	public static CSBag hasPrivilage(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String userCode = inBag.get(PARAM_KEY_USER_CODE).toString();
		String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();

		try {
			SP mbrSp = new SP();
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp.put(PARAM_KEY_MEMBER_ID, mbrId);
			mbrSp = ServiceExecuter.execute(mbrSp);

			for (int i = 0; i < 10; i++) {

				if (inBag.existsBagKey("MSG_TYPE_" + i) && inBag.existsBagKey("PURPOSE_" + i)) {

					outBag.put("HAS_PRIVILAGE_" + i,
							AccessControlUtil.isUserHasEnoughPriForAuth(
									userCode,
									mbrSp.getAsString(PARAM_KEY_MBR_OID),
									inBag.get("MSG_TYPE_" + i).toString(),
									inBag.get("PURPOSE_" + i).toString()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name: MKK_YT14_GET_USER_MEMBER_CODE
	 * 
	 * @param 	inBag: USER_CODE, MBR_ID, MSG_TYPE_0, PURPOSE_0, MSG_TYPE_1, PURPOSE_1, ... MSG_TYPE_9, PURPOSE_9,
	 * @return 	outBag: HAS_PRIVILAGE_0, HAS_PRIVILAGE_1, ... HAS_PRIVILAGE_9
	 * @throws 	CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_GET_USER_MEMBER_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT14_GET_USER_MEMBER_CODE)
	public static CSBag getUserMemberCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			String userCode = inBag.get(PARAM_KEY_USER_CODE).toString();
			MbrUser mbrUser = AccessControlUtil.getMemberUser(userCode);
			if (mbrUser == null) 
				throw new KSPException(ErrorConstants.MY12_errorCode, "kullanıcı kodu sistemde tanımlı olmalıdır");
			
			SP mbrSp = new SP();
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp.put("OID", mbrUser.getMbrIdOid());
			mbrSp = ServiceExecuter.execute(mbrSp);

			outBag.put("USER_MEMBER_CODE", mbrSp.getAsString(PARAM_KEY_MBR_ID));
			outBag.put("USER_MEMBER_OST_VERSION", mbrSp.getAsString("MBR_OST_VERSION"));// MBR_STATUS_CODE

			SP statSp = new SP();
			statSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			statSp.put("OID", mbrUser.getMbrIdOid());
			statSp = ServiceExecuter.execute(statSp);

			if (statSp.getSize("MBR_STATUS_LIST") > 0)
				outBag.put("USER_MEMBER_STATUS_CODE", statSp.getAsString("MBR_STATUS_CODE"));// MBR_STATUS_CODE
			else 
				outBag.put("USER_MEMBER_STATUS_CODE", "");
			
			outBag.put("USER_MEMBER_AGENT_TYPE", false);
			if (mbrUser.getAgentTypeOid() != null && mbrUser.getAgentTypeOid().equals(AccessControlConstants.YETKILI))
				outBag.put("USER_MEMBER_AGENT_TYPE", true);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * YT14 Ekranından gelen bilgileri Yetki Verme yada Yetki Alma servislerine gönderir.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_CREATE_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT14_CREATE_000)
	public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			
			int sizeOSTList = inBag.getSize(PARAM_KEY_OST_LIST);

			boolean ostSecimi = false;

			for (int k = 0; k < sizeOSTList; k++) {
				if (inBag.get(PARAM_KEY_OST_LIST, k, PARAM_KEY_SECIM).toBoolean()) {
					ostSecimi = true;
					break;
				}
			}

			if (StringUtils.isNotEmpty(inBag.get(PARAM_KEY_UYEKODU).toString())) {

				SP memberSp = new SP();
				memberSp.put(PARAM_KEY_MEMBER_ID, inBag.get(PARAM_KEY_UYEKODU).toString());
				memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memberSp = ServiceExecuter.execute(memberSp);

				MbrUser senderUser = AccessControlUtil.getMemberUser(CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());

				MbrUser authUser = AccessControlUtil.getMemberUser(inBag.get(PARAM_KEY_KULLANICIADI).toString());

				if (senderUser != null 
						&& senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
				        && memberSp.getAsString(PARAM_KEY_MBR_ID).equals(KSPConstants.MKK_CODE)
						&& authUser != null 
						&& !authUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
					throw new KSPException(ErrorConstants.YT48_errorCode);
			}

			if (!inBag.get(PARAM_KEY_UYEKODU).toString().equals("") && ostSecimi)
				throw new KSPException(ErrorConstants.YT51_errorCode, "Üye Kodu pop-up'ı ve OST'si Olan Kurumlar butonundan aynı anda seçim yapılamaz.");

			if (inBag.get(PARAM_KEY_UYEKODU).toString().equals("") && !ostSecimi)
				throw new KSPException(ErrorConstants.YT53_errorCode, "Üye kodu veya OSTsi olan kurumlardan seçiniz.");

			String coreUserName = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
			String coreOrganizationId = getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID);
			inBag.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, coreOrganizationId);
			inBag.put(KSPConstants.MESSAGE_PARAM_SENDER_USER, coreUserName);
			
			if (!inBag.get(PARAM_KEY_UYEKODU).toString().equals(""))
				generateAuthority(inBag, outBag);
			else {
				StringBuilder errMsgOST = new StringBuilder();
				
				for (int k = 0; k < sizeOSTList; k++) {
					if (inBag.get(PARAM_KEY_OST_LIST, k, PARAM_KEY_SECIM).toBoolean()) {
						inBag.put(PARAM_KEY_UYEKODU, inBag.get(PARAM_KEY_OST_LIST, k, PARAM_KEY_UYEKODU));
						errMsgOST.append(generateAuthorityWithErrorMessage(inBag, outBag));
					}
				}
				if (errMsgOST.length() > 0)
					ExceptionHandler.throwCSException(new CSException(0, errMsgOST.toString()));
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * 
	 * @param 	inBag
	 * @param 	outBag
	 * @throws 	CSException
	 * @throws 	KSPException
	 */
	private static void generateAuthority(CSBag inBag, CSBag outBag) throws CSException, KSPException {

		StringBuilder errMsg = new StringBuilder();
		StringBuilder errMsgMY24Builder = new StringBuilder();

		int orderIndex = 1;

		try {
			
			String coreUserName = inBag.get(KSPConstants.MESSAGE_PARAM_SENDER_USER).toString();
			
			if (inBag.get("ISLEMTIP").toString().equals("G")) {
				SP spout = AccessControlUtil.createMessage(SPUtil.copyCSBagToSP(inBag), KSPConstants.YETKI, AccessControlConstants.PURPOSE_GRANT_PRIVILAGE);

				SP spin = new SP();
				spin.putAll(spout);

				boolean islemVarmi = false;
				
				for (int i = 0; i < inBag.getSize(PARAM_KEY_PURPOSE_LIST); ++i) {

					if (inBag.get(PARAM_KEY_PURPOSE_LIST, i, "SELECTED").toBoolean()) {

						String purpose = inBag.get(PARAM_KEY_PURPOSE_LIST, i, "NAME").toString();
						String purposeDesc = inBag.get(PARAM_KEY_PURPOSE_LIST, i, "VALUE").toString();
						
						if (inBag.get(PARAM_KEY_PURPOSE_LIST, i, "NAME") == null || inBag.get(PARAM_KEY_PURPOSE_LIST, i, "NAME").toString().equals(""))
							throw new KSPException(ErrorConstants.MF10_errorCode, "mesaj işlevi tanımlı olmalıdır");

						islemVarmi = true;
						spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_GRANT_PRIVILAGE);
						spin.put(PARAM_KEY_UYEKODU, 							inBag.get(PARAM_KEY_UYEKODU).toString());
						spin.put(PARAM_KEY_MESAJKODU, 							inBag.get(PARAM_KEY_MESAJKODU).toString());
						spin.put("ISLEVKODU", 									purpose);
						spin.put(PARAM_KEY_KULLANICIADI, 						inBag.get(PARAM_KEY_KULLANICIADI).toString());
						spin.put(PARAM_KEY_YETKIBITISTARIHI, 					inBag.get(PARAM_KEY_YETKIBITISTARIHI).toString());
						spin.put(PARAM_KEY_SENDER, 								coreUserName);
						spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
						orderIndex++;
						
						try {
							ServiceExecuter.executeInNewTx(spin);
						}
						catch (KSPException e) {
							if (ErrorConstants.MY24_errorCode.equals(e.getCode()))
								errMsgMY24Builder.append(purposeDesc + ": " + e.getMessage() + "\n");
							else
								errMsg.append(purposeDesc + ": " + e.getMessage() + "\n");
						}
					}
				}
				if (!islemVarmi) 
					ExceptionHandler.throwCSException("En az bir mesaj işlevini işaretleyiniz.");
				
				if (errMsg.length() > 0)
					ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));

				if (errMsgMY24Builder.length() > 0)
					outBag.put(PARAM_KEY_MY24_MESSAGE, errMsgMY24Builder.toString());
				else {
					outBag.put(PARAM_KEY_MY24_MESSAGE, "");
					createScreenMessage(outBag, AUTHORITY_APPROVAL_MESSAGE);
				}
			}
			else {
				int length = inBag.getSize(PARAM_KEY_MESAJMATRIX);

				SP spout = AccessControlUtil.createMessage(SPUtil.copyCSBagToSP(inBag), KSPConstants.YETKI, AccessControlConstants.PURPOSE_REVOKE_PRIVILAGE);
				
				SP spin = new SP();
				spin.putAll(spout);

				boolean islemVarmi = false;

				for (int i = 0; i < length; ++i) {

					// mesajın işlenmesi
					if (inBag.get(PARAM_KEY_MESAJMATRIX, i, "PLUS").toString().equals("1")) {
						String purposeDesc = inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_PURPOSE_DESC).toString();
						
						if (inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_MESAJKODU) == null || inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_MESAJKODU).toString().equals(""))
							throw new KSPException(ErrorConstants.MF10_errorCode, "mesaj işlevi tanımlı olmalıdır");
						
						islemVarmi = true;
						spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_REVOKE_PRIVILAGE);
						spin.put(PARAM_KEY_UYEKODU, 							inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_UYEKODU).toString());
						spin.put(PARAM_KEY_MESAJKODU, 							inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_MESAJKODU).toString());
						spin.put("ISLEVKODU", 									inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_MESAJISLEVI).toString());
						spin.put(PARAM_KEY_YETKIBITISTARIHI, 					inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_YETKIBITISTARIHI).toString());
						spin.put(PARAM_KEY_KULLANICIADI, 						inBag.get(PARAM_KEY_KULLANICIADI).toString());
						spin.put(PARAM_KEY_OBJID, 								inBag.get(PARAM_KEY_MESAJMATRIX, i, PARAM_KEY_OBJID).toString());
						spin.put(PARAM_KEY_SENDER, 								coreUserName);
						spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
						orderIndex++;

						try {
							ServiceExecuter.executeInNewTx(spin);
						}
						catch (KSPException e) {
							if (ErrorConstants.MY24_errorCode.equals(e.getCode()))
								errMsgMY24Builder.append(purposeDesc + ": " + e.getLocalizedMessage() + "\n");
							else
								errMsg.append(purposeDesc + ": " + e.getLocalizedMessage() + "\n");
						}
					}
				}

				if (!islemVarmi) 
					ExceptionHandler.throwCSException("En az bir mesaj işlevini işaretleyiniz.");
				
				if (errMsg.length() > 0) 
					ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
				

				if (errMsgMY24Builder.length() > 0)
					outBag.put(PARAM_KEY_MY24_MESSAGE, errMsgMY24Builder.toString());
				else {
					outBag.put(PARAM_KEY_MY24_MESSAGE, "");
					createScreenMessage(outBag, AUTHORITY_APPROVAL_MESSAGE);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_IS_USER_ACTIVE)
	public static CSBag isUserActive(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			// kullanici islem yapamaz ise false doner
			if (!isUserActive(inBag.get(PARAM_KEY_USER_CODE).toString()))
				ExceptionHandler.throwCSException("Kullanıcı İşlem Yapamaz Durumunda!");
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * MKK_YT14_GET_USER_OST Kullanıcının OST lerini getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_GET_USER_OST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT14_GET_USER_OST)
	public static CSBag getUserOST(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			boolean addfromMbrUser = inBag.existsBagKey("ADD_FROM_MBR_USER") && inBag.get("ADD_FROM_MBR_USER").toString().equals("1");

			String fromMbrUser = addfromMbrUser ? inBag.get("FROM_MBR_USER").toString()	:"";
			
			SP spout = getUserOSTList(inBag.get(PARAM_KEY_USER_CODE).toString(),fromMbrUser);
			outBag = SPUtil.copySPIntoCSBag(spout);
			outBag.put("OST_SIZE", outBag.getSize(PARAM_KEY_OST_LIST));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_YT14_GET_REPORT_MODULS Rapor Modullerini getirir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT14_GET_REPORT_MODULS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT14_GET_REPORT_MODULS)
	public static CSBag getReportModuls(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		try {
			SP spout = getReportModuls();
			outBag = SPUtil.copySPIntoCSBag(spout);
			outBag.put("REPORT_MODULS_SIZE", outBag.getSize("REPORT_MODULS"));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
	
	/**
	 * 
	 * @param 	inBag
	 * @param 	outBag
	 * @return
	 */
	private static String generateAuthorityWithErrorMessage(CSBag inBag, CSBag outBag) {
		String errorMessage = "";
		try {
			generateAuthority(inBag, outBag);
		}
		catch (Exception e) {
			errorMessage = (e.getMessage() + "\n");
		}
		return errorMessage;
	}
	
	/**
	 * 
	 * @param 	spin
	 * @param 	purposeDesc
	 * @return
	 * @throws 	KSPException
	 */
	private static String accessControlAssignRoleWithErrorMessage(SP spin, MbrRoleDef mbrRoleDef) throws KSPException {
		String errorMessage = "";
		
		try {
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (KSPException e) {
			errorMessage = (mbrRoleDef.getMsgFunction().getFunctionDesc() + ": " + e.getMessage() + "\n");
		}
		
		return errorMessage;
	}
	
	/**
	 * @param	userCode
	 * @param 	ostlist
	 * @return	mbrUserAuthList
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<MbrUserAuth> getMbrUserAuthWithOST(String userCode, List<String> ostlist) throws KSPException {
		List<MbrUserAuth> mbrUserAuthList = null;
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select auth                                    ");
			queryBuilder.append("     from MbrUserAuth as auth,                    ");
			queryBuilder.append("          Member as mbr                           ");		
			queryBuilder.append("    where auth.mbrUser.mbrUsercode =:mbrUsercode  ");
			queryBuilder.append("      and mbr.objid = auth.memberIdOid            ");
			queryBuilder.append("      and mbr.mbrId in (:ostList)                 ");
			queryBuilder.append(COMMON_CRITERIA_ORDER_BY_SQL);	
			
			Query<MbrUserAuth> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);
			query.setParameterList(QUERY_PARAM_OST_LIST, ostlist);
			mbrUserAuthList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mbrUserAuthList;
	}
	
	/**
	 * Verilen Mesaj Tipi ve Kullanıcı Koduna göre MBR_USER_AUTH tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	userCode
	 * @param 	msgType
	 * @return 	List
	 */
	@SuppressWarnings("unchecked")
	private static List<MbrUserAuth> getMbrUserAuthByUserCodeMsgType(String userCode, String msgType, String mbrId) {
		List<MbrUserAuth> mbrUserAuthList = null;
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();	
			
			queryBuilder.append(getCommonCriteriaForMbrUserAuthAndMember());
			
			if (!"".equals(mbrId)) {
				queryBuilder.append("      and auth.msgFunction.msgType.msgType =:msgType                                ");	
				queryBuilder.append("      and auth.memberIdOid = mbr.objid                                              ");	
				queryBuilder.append("      and mbr.mbrId=:mbrId                                                          ");
			}
			else {
				queryBuilder.append("      and auth.msgFunction.msgType.msgType =:msgType                                ");	
				queryBuilder.append("      and auth.memberIdOid = mbr.objid                                              ");	
			}
			
			queryBuilder.append(COMMON_CRITERIA_ORDER_BY_SQL);

			Query<MbrUserAuth> query = session.createQuery(queryBuilder.toString());
			
			if (!"".equals(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);

			mbrUserAuthList = query.list();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		
		return mbrUserAuthList;
	}
	
	/**
	 * 
	 * @return
	 */
	private static String getCommonCriteriaForMbrUserAuthAndMember() {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("   select auth                                                                      ");
		queryBuilder.append("     from MbrUserAuth as auth, Member as mbr                                        ");
		queryBuilder.append("    where auth.mbrUser.mbrUsercode =:mbrUsercode                                    ");
		return queryBuilder.toString();
	}
	
	/**
	 * 
	 * @param 	msgType
	 * @param 	userType
	 * @param 	menuObjList
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<MsgMbrMatrix> getMsgMbrMatrixByMsgAnduserTypeAndMenuObjList(String msgType, String userType, List<String> objidList) throws KSPException {
		List<String> msgFunctionObjList = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   SELECT DISTINCT MF.OBJID                                                       ");
			queryBuilder.append("     FROM MKK_MENU a, MKK_MENU_PAGES b1, MKK_MENU_PAGE_FUNCS b2, MSG_FUNCTIONS mf ");
			queryBuilder.append("    WHERE B2.MSG_TYPE = :msgType                                                  ");
			queryBuilder.append("      AND B2.MKK_MENU_PAGE_OID = B1.OBJID                                         ");
			queryBuilder.append("      AND A.RECORD_STATUS = 'A'                                                   ");
			queryBuilder.append("      AND b1.RECORD_STATUS = 'A'                                                  ");
			queryBuilder.append("      AND b2.RECORD_STATUS = 'A'                                                  ");
			queryBuilder.append("      AND mf.RECORD_STATUS = 'A'                                                  ");
			queryBuilder.append("      AND mf.MSG_FUNCTION = B2.MSG_PURPOSE                                        ");
			queryBuilder.append("      AND A.OBJID in ( :objidList)                                                ");
			queryBuilder.append("      AND B1.MKK_MENU_OID = A.OBJID                                               ");
			
			Query<String> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);
			query.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);
			
			msgFunctionObjList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return getMsgMbrMatrixByMsgAnduserTypeAndMsgFunctionObjList(msgType, userType, msgFunctionObjList);
	}
	
	/**
	 * 
	 * @param 	msgType
	 * @param 	userType
	 * @param 	menuName
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<MsgMbrMatrix> getMsgMbrMatrixByMsgAnduserTypeAndMenuNameForOnlyThisMenu(String msgType, String userType, String menuName) throws KSPException {

		List<String> msgFunctionObjList = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   SELECT DISTINCT MF.OBJID   ");
			queryBuilder.append("     FROM MKK_MENU a,                      ");
			queryBuilder.append("          MKK_MENU_PAGES b1,               ");
			queryBuilder.append("          MKK_MENU_PAGE_FUNCS b2,          ");
			queryBuilder.append("          MSG_FUNCTIONS mf                 ");
			queryBuilder.append("    WHERE B2.MSG_TYPE = :msgType           ");
			
			if(StringUtils.isNotBlank(menuName)) 
				queryBuilder.append("  AND A.MENU_NAME = :menuName          ");
			
			queryBuilder.append("      AND B2.MKK_MENU_PAGE_OID = B1.OBJID  ");
			queryBuilder.append("      AND A.RECORD_STATUS = 'A'            ");
			queryBuilder.append("      AND b1.RECORD_STATUS = 'A'           ");
			queryBuilder.append("      AND b2.RECORD_STATUS = 'A'           ");
			queryBuilder.append("      AND mf.RECORD_STATUS = 'A'           ");
			queryBuilder.append("      AND mf.MSG_FUNCTION = B2.MSG_PURPOSE ");
			queryBuilder.append("      AND B1.MKK_MENU_OID = A.OBJID        ");

			Query<String> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);
			
			if (StringUtils.isNotBlank(menuName))
				query.setParameter(QUERY_PARAM_MENU_NAME, menuName);

			msgFunctionObjList = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return getMsgMbrMatrixByMsgAnduserTypeAndMsgFunctionObjList(msgType, userType, msgFunctionObjList);
	}
	
	/**
	 * 
	 * @param 	msgType
	 * @param 	userType
	 * @param 	msgFunctionObjList
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<MsgMbrMatrix> getMsgMbrMatrixByMsgAnduserTypeAndMsgFunctionObjList(String msgType, String userType, Collection<String> msgFunctionObjList) throws KSPException {
		List<MsgMbrMatrix> msgMbrMatrixList = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select matrix                                             ");
			queryBuilder.append("     from MsgMbrMatrix as matrix                             ");
			queryBuilder.append("    where matrix.msgFunction.msgType.msgType =:msgType       ");
			queryBuilder.append("      and matrix.userType =:userType                         ");
			queryBuilder.append("      and matrix.msgFunction.recordStatus = 'A'              ");
			queryBuilder.append("      and matrix.msgFunction.objid in (:msgFunctionObjList)  ");
			queryBuilder.append(" order by matrix.msgFunction.functionDesc                    ");
			
			Query<MsgMbrMatrix> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);
			query.setParameter(QUERY_PARAM_USER_TYPE, userType);
			query.setParameterList(QUERY_PARAM_MSG_FUNCTION_OBJ_LIST, msgFunctionObjList);
			msgMbrMatrixList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return msgMbrMatrixList;
	}
	
	/**
	 * Rapor modullerini getirir.
	 * 
	 * @param
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private static SP getReportModuls() throws KSPException {
		SP outBag = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   SELECT distinct A.MENU_NAME , A.OBJID   ");
			queryBuilder.append("     FROM MKK_MENU a,                      ");
			queryBuilder.append("          MKK_MENU_PAGES b1,               ");
			queryBuilder.append("          MKK_MENU_PAGE_FUNCS b2           ");
			queryBuilder.append("    WHERE B2.MSG_TYPE = 'REPORTS'          ");
			queryBuilder.append("      AND B2.MKK_MENU_PAGE_OID = B1.OBJID  ");
			queryBuilder.append("      and A.RECORD_STATUS = 'A'            ");
			queryBuilder.append("      and b1.RECORD_STATUS = 'A'           ");
			queryBuilder.append("      and b2.RECORD_STATUS = 'A'           ");
			queryBuilder.append("      AND B1.MKK_MENU_OID = A.OBJID        ");
			queryBuilder.append(" ORDER BY A.MENU_NAME, A.OBJID             ");

			Query<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			List<Object[]> list = query.list();

			int i;
			for (i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				outBag.put(PARAM_KEY_REPORT_MODULS, i, PARAM_KEY_REPORT_MODUL, row[0].toString());
				outBag.put(PARAM_KEY_REPORT_MODULS, i, PARAM_KEY_REPORT_MODUL_OBJID, row[1].toString());
			}
			outBag.put(PARAM_KEY_REPORT_MODULS, i, PARAM_KEY_REPORT_MODUL, MENU_OBJ_DIGER);
			outBag.put(PARAM_KEY_REPORT_MODULS, i, PARAM_KEY_REPORT_MODUL_OBJID, MENU_OBJ_DIGER);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outBag;
	}
	
	/**
	 * Verilen Kullanıcı Koduna göre MBR_USERS tablosundan ilgili kaydı getirir.
	 * 
	 * @param 	userCode
	 * @return 	MbrUser
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static final SP getUserOSTList(String userCode, String fromMbrUser) throws KSPException {
		SP outBag = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select distinct m                                              ");
			queryBuilder.append("     from MbrUser as u, Member as m                               ");
			queryBuilder.append("    where (u.mbrIdOid = m.OpMbrIdOid                              ");
			queryBuilder.append("      and u.mbrUsercode LIKE :mbrUsercode)                        ");
			
			if(StringUtils.isNotBlank(fromMbrUser))
				queryBuilder.append("   or (u.mbrUsercode = :fromMbrUser and u.mbrIdOid = m.objid) ");
			
			queryBuilder.append(" order by m.mbrId asc ");
			Query<Member> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);
			if(StringUtils.isNotBlank(fromMbrUser))
				query.setParameter(QUERY_PARAM_FROM_MBR_USER, fromMbrUser);

			List<Member> memberList = query.list();
			for (int i = 0; i < memberList.size(); i++) {
				Member mbr = memberList.get(i);
				outBag.put(PARAM_KEY_OST_LIST, i, PARAM_KEY_UYEKODU,		mbr.getMbrId());
				outBag.put(PARAM_KEY_OST_LIST, i, PARAM_KEY_UYEKODU_OBJID,	mbr.getObjid());
				outBag.put(PARAM_KEY_OST_LIST, i, PARAM_KEY_OST_VERSIYON, 	mbr.getOstVersion());
				HibernateUtil.evict(mbr);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outBag;
	}
	
	/**
	 * Verilen Rol Kodu için ROLE_DEFS listesinden ilgili kaydı getirir.
	 * 
	 * @param 	roleCode
	 * @return
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	private static RoleDef getRoleDef(String roleCode) throws KSPException {
		RoleDef roleDef = null;
		
		try {
			Session session = HibernateUtil.getSession();

			Query<RoleDef> query = session.createQuery("select roleDef from RoleDef as roleDef where roleDef.roleCode =:roleCode");
			query.setParameter(QUERY_PARAM_ROLE_CODE, roleCode);

			List<RoleDef> roleDefList = query.list();

			if (!roleDefList.isEmpty()) {
				roleDef = roleDefList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return roleDef ;
	}
	
	/**
	 * Verilen Kullanıcı koduna göre Kullanıcın aktif olup olmadığı bilgisini döner.
	 * 
	 * @param userCode
	 * @param opStat
	 * @return boolean
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private static boolean isUserActive(String userCode) throws KSPException {
		List<MbrUser> mbrUserList = null;
		
		try {
			Session session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery("select user from MbrUser as user where user.mbrUsercode =:mbrUsercode and user.opStat =:opStat");
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.ISLEM_YAPAMAZ);

			mbrUserList = query.list();
			if (!mbrUserList.isEmpty())
				return false;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return true;
	}
	
	private static String getMsgFunctionDesc(MsgFunction msgFunction) {
		String functionDesc = "";
		
		if(msgFunction != null) {
			functionDesc = msgFunction.getMsgFunction() != null 
						&& msgFunction.getMsgFunction().startsWith(AccessControlConstants.PG_PREFIX) 
						&& msgFunction.getMsgType() !=null 
						&& msgFunction.getMsgType().getMsgType() != null
						&& msgFunction.getMsgType().getMsgType().equals(KSPConstants.PAGE) ? AccessControlConstants.MENU_PAGE + msgFunction.getFunctionDesc() : msgFunction.getFunctionDesc();
		}
		
		return functionDesc;
	}
	
}