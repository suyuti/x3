package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AKTARILAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJISLEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJMATRIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * 
 * @author yyilmaz
 * @category accesscontrol
 * @see
 *
 */
public class YT62AU extends AuroraScreenUI {

	/**
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT62AU_CREATE)
	public static CSBag createBag(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder errMsg = new StringBuilder();
			StringBuilder errMsgMY24Builder = new StringBuilder();

			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_GRANT_PRIVILAGE);
			SP spin = new SP();
			spin.putAll(spout);

			String memberCode;
			boolean islemVarmi = false;
			boolean ostListCheck = false;
			
			String coreUserName = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			SP userSP = new SP();
			userSP.put("USER_CODE", coreUserName);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			MbrUser senderUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

			MbrUser authUser = null;
			SP usrSP = new SP();
			usrSP.put("USER_CODE", inBag.get(PARAM_KEY_AKTARILAN).toString());
			usrSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			usrSP = ServiceExecuter.execute(usrSP);
			if (usrSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				authUser = session.get(MbrUser.class, usrSP.getAsString(PARAM_KEY_USER_OID));

			int orderIndex = 1;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_OST_LIST); ++i) {
				if (inBag.get(PARAM_KEY_OST_LIST, i, "SECIM").toString().equals("1")) {
					ostListCheck = true;
					memberCode = inBag.get(PARAM_KEY_OST_LIST, i, "UYEKODU").toString();

					if (StringUtils.isNotEmpty(memberCode)) {
						SP memberSp = new SP();
						memberSp.put("MEMBER_ID", memberCode);
						memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						memberSp = ServiceExecuter.execute(memberSp);

						if (senderUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI)
								&& memberSp.getAsString("MBR_ID").equals(KSPConstants.MKK_CODE)
								&& !authUser.getMbrUserType().getUserMbrType().equals(KSPConstants.MKK_KULLANICISI))
							throw new KSPException(ErrorConstants.YT48_errorCode);
					}

					for (int index = 0; index < inBag.getSize(PARAM_KEY_MESAJMATRIX); ++index) {
						if (inBag.get(PARAM_KEY_MESAJMATRIX, index, "SECIM").toBoolean()) {
							islemVarmi = true;

							if (inBag.get(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJISLEVI) == null || inBag.get(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJISLEVI).toString().equals("")) {
								throw new KSPException(ErrorConstants.MF10_errorCode, "mesaj işlevi tanımlı olmalıdır");
							}

							spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT62_CREATE);
							spin.put("MESAJKODU", inBag.get(PARAM_KEY_MESAJMATRIX, index, "MESAJKODU").toString());
							spin.put("MESAJADI", inBag.get(PARAM_KEY_MESAJMATRIX, index, "MESAJADI").toString());
							spin.put(PARAM_KEY_MESAJISLEVI, inBag.get(PARAM_KEY_MESAJMATRIX, index, PARAM_KEY_MESAJISLEVI).toString());
							spin.put("PURPOSE_DESC", inBag.get(PARAM_KEY_MESAJMATRIX, index, "PURPOSE_DESC").toString());
							spin.put("YETKIBITISTARIHI", inBag.get(PARAM_KEY_MESAJMATRIX, index, "YETKIBITISTARIHI").toString());
							spin.put("KULLANICIADI", inBag.get("KULLANICIADI").toString());
							spin.put("UYEKODU", memberCode);
							spin.put(PARAM_KEY_AKTARILAN, inBag.get(PARAM_KEY_AKTARILAN).toString());
							spin.put("SENDER", coreUserName);
							spin.put("USER_TYPE", inBag.get("USER_TYPE").toString());
							spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
							orderIndex++;
							try {
								ServiceExecuter.executeInNewTx(spin);
							}
							catch (KSPException e) {
								if (ErrorConstants.MY24_errorCode.equals(e.getCode()))
									errMsgMY24Builder.append(e.getLocalizedMessage() + "\n");
								else
									errMsg.append(e.getLocalizedMessage() + "\n");
							}
						}
					}
				}

			}
			if (inBag.getSize(PARAM_KEY_OST_LIST) == 0 || !ostListCheck)
				ExceptionHandler.throwCSException("Yetki aktarılacak üye Kodu seçiniz.");

			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj işlevini işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(errMsg.toString());
			}

			if (errMsgMY24Builder.length() > 0)
				outBag.put("MY24_MESSAGE", errMsgMY24Builder.toString());
			else {
				outBag.put("MY24_MESSAGE", "");
				createScreenMessage(outBag, "Yetkiler YT15 Yetki-Onay ekraninda onaya düşmüştür.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}