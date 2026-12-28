/*
 * Created on 03.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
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
import tr.com.mkk.ksp.member.orm.Member;

/**
 * YT58 Toplu yetki Silme Ekran Servisleri
 * 
 * @author cparlak
 *
 */
public class YT58AU extends AuroraScreenUI {
	public static final String SELECTED_BUTTON_UYE = "UYE";
	public static final String SELECTED_BUTTON_KULLANICI = "KULLANICI";

	/**
	 * Gönderilen Üye kodundaki yetkili kullanıcı bilgilerini döner.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT58AU_GET_AUTHORIZED_USERS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT58AU_GET_AUTHORIZED_USERS)
	public static CSBag getAuthorizedUsers(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery("select distinct mua.mbrUser from MbrUserAuth mua, Member mem1 where mua.memberIdOid = mem1.objid and mem1.mbrId =:mbrId ");

			query.setParameter("mbrId", mbrId);
			List<MbrUser> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MbrUser mu = list.get(i);

				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_USER_CODE, mu.getMbrUsercode());
				outBag.put(PARAM_KEY_TABLE, i, "NAME", mu.getFirstName());
				outBag.put(PARAM_KEY_TABLE, i, "SURNAME", mu.getLastName());
				Member mbr = session.get(Member.class, mu.getMbrIdOid());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID, mbr.getMbrId());
				HibernateUtil.evict(mu);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Gönderilen kullanıcının yetkili olduğu üye bilgilerini döner.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT58AU_GET_AUTHORIZED_MEMBERS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT58AU_GET_AUTHORIZED_MEMBERS)
	public static CSBag getAuthorizedMembers(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String userCode = inBag.get(PARAM_KEY_USER_CODE).toString();
			
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select distinct mem                      ");
			queryBuilder.append("     from MbrUserAuth mua, Member mem  ");
			queryBuilder.append("    where mua.memberIdOid = mem.objid       ");
			queryBuilder.append("      and mua.mbrUser.mbrUsercode=:userCode ");
			queryBuilder.append(" order by mem.mbrId                         ");
			
			Query<Member> query = session.createQuery(queryBuilder.toString());
			query.setParameter("userCode", userCode);
			List<Member> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Member mem = list.get(i);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID, mem.getMbrId());
				outBag.put(PARAM_KEY_TABLE, i, "MBR_TITLE", mem.getTitle());
				HibernateUtil.evict(mem);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * YT58 Ekranından gelen bilgileri ekrandan gelen kriterlere göre yetki alma servisine gönderir.
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT58AU_REVOKE_PRIVILEGE)
	public static CSBag processRevokePrivilege(CSBag inBag) throws CSException {
		int orderIndex = 1;
		CSBag outBag = new CSBag();
		StringBuilder errMsg = new StringBuilder();
		StringBuilder errMsgMY29Builder = new StringBuilder();
		try {
			SP spin = new SP();
			boolean islemVarmi = false;
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_REVOKE_GROSS_PRIVILEGE);
			spin.putAll(spout);
			String selectedButton = inBag.get("SELECTED_BUTTON").toString();
			if (SELECTED_BUTTON_UYE.equals(selectedButton)) {
				
				String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
				String coreUserName = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
				
				for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
					
					if (inBag.get(PARAM_KEY_TABLE, i, "CHECK").toString().equals("1")) {
						
						if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_USER_CODE) == null || inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_USER_CODE).toString().equals(""))
							ExceptionHandler.throwCSException("Lütfen geçerli kayıtları seçiniz!");
						
						islemVarmi = true;
						String userCode = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_USER_CODE).toString();
						
						List<MbrUserAuth> auths = AccessControlUtil.getMbrUserAuth(userCode, mbrId);
						
						for (int j = 0; j < auths.size(); j++) {
							MbrUserAuth auth = auths.get(j);
							String purposeDesc = auth.getMsgFunction().getFunctionDesc();
							
							spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_REVOKE_PRIVILAGE);
							spin.put("UYEKODU", mbrId);
							spin.put("MESAJKODU", auth.getMsgFunction().getMsgType().getMsgType());
							spin.put("ISLEVKODU", auth.getMsgFunction().getMsgFunction());
							spin.put("YETKIBITISTARIHI", "");
							spin.put("KULLANICIADI", userCode);
							spin.put("OBJID", auth.getObjid());
							spin.put("SENDER", coreUserName);
							spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
							
							orderIndex++;

							try {
								ServiceExecuter.executeInNewTx(spin);
							}
							catch (KSPException e) {
								if (ErrorConstants.MY29_errorCode.equals(e.getCode()))
									errMsgMY29Builder.append(userCode + "-" + purposeDesc + ": " + e.getLocalizedMessage() + "\n");
								else
									errMsg.append(userCode + "-" + purposeDesc + ": " + e.getLocalizedMessage() + "\n");
							}
						}
					}
				}
			}
			else if (SELECTED_BUTTON_KULLANICI.equals(selectedButton)) {
				
				String userCode = inBag.get(PARAM_KEY_USER_CODE).toString();
				
				for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
					
					if (inBag.get(PARAM_KEY_TABLE, i, "CHECK").toString().equals("1")) {
						
						if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID) == null || inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID).toString().equals(""))
							ExceptionHandler.throwCSException("Lütfen geçerli kayıtları seçiniz!");
						
						islemVarmi = true;
						String mbrId = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID).toString();
						List<MbrUserAuth> auths = AccessControlUtil.getMbrUserAuth(userCode, mbrId);
						
						for (int j = 0; j < auths.size(); j++) {
							MbrUserAuth auth = auths.get(j);
							String purposeDesc = auth.getMsgFunction().getFunctionDesc();
							
							spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_REVOKE_PRIVILAGE);
							spin.put("UYEKODU", mbrId);
							spin.put("MESAJKODU", auth.getMsgFunction().getMsgType().getMsgType());
							spin.put("ISLEVKODU", auth.getMsgFunction().getMsgFunction());
							spin.put("YETKIBITISTARIHI", "");
							spin.put("KULLANICIADI", userCode);
							spin.put("OBJID", auth.getObjid());
							spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
							
							orderIndex++;
							
							try {
								ServiceExecuter.executeInNewTx(spin);
							}
							catch (KSPException e) {
								if (ErrorConstants.MY29_errorCode.equals(e.getCode()))
									errMsgMY29Builder.append(mbrId + "-" + purposeDesc + ": " + e.getLocalizedMessage() + "\n");
								else
									errMsg.append(mbrId + "-" + purposeDesc + ": " + e.getLocalizedMessage() + "\n");
							}
						}
					}
				}
			}
			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir kaydı işaretleyiniz.");
			
			if (errMsg.length() > 0)
				ExceptionHandler.throwCSException(errMsg.toString());
		
			if (errMsgMY29Builder.length() > 0)
				outBag.put("MY29_MESSAGE", errMsgMY29Builder.toString());
			else {
				outBag.put("MY29_MESSAGE", "");
				createScreenMessage(outBag, "Yetkiler YT15 Yetki-Onay ekraninda onaya düşmüştür.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}