/*
 * Created on 15.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrRoleDef;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrix;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * YT18 Rol Tanımlama ve Güncelleme Ekranı
 * 
 * @author cparlak
 * 
 * 
 */
public class YT18AU extends AuroraScreenUI {

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT18_GET_DEFINED_MSG, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT18_GET_DEFINED_MSG)
 public static CSBag getMsgPurposes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String msgType = inBag.get("MSG_TYPE").toString();
		String userCode = inBag.get("USERCODE").toString();

		try {
			session = HibernateUtil.getSession();
			SP userSP = new SP();
			userSP.put("USER_CODE", userCode);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			MbrUser mbrUser = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			String userType = mbrUser.getMbrUserType().getUserMbrType();

			if (userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI)) {
				userType = KSPConstants.ARACI_KURULUS_KULLANICISI;
			}
			else if (userType.equals(KSPConstants.IHRACCI_ANA_YETKILISI)) {
				userType = KSPConstants.IHRACCI_KULLANICISI;
			}

			List<?> purposes = AccessControlUtil.getMsgMbrMatrixByMsgAnduserType(msgType, userType);
			for (int i = 0; i < purposes.size(); ++i) {
				MsgMbrMatrix matrix = (MsgMbrMatrix) purposes.get(i);

				outBag.put("MSG_FUNCTIONS", i, "MESAJKODU", matrix.getMsgFunction().getMsgType().getMsgType());
				outBag.put("MSG_FUNCTIONS", i, "MESAJKODU_DESC", matrix.getMsgFunction().getMsgType().getMsgTypeDesc());
				outBag.put("MSG_FUNCTIONS", i, "MESAJISLEVI", matrix.getMsgFunction().getMsgFunction());
				outBag.put("MSG_FUNCTIONS", i, "MESAJISLEVI_DESC", matrix.getMsgFunction().getFunctionDesc());
				HibernateUtil.evict(matrix);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return outBag;
	}

	/**
	 * YT18 Ekranından gelen bilgileri Rol Tanımlama ve Tanımlı Role Yetki Ekleme yada Tanımlı Rolden Yetki alma servislerine gönderir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT18_CREATE_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT18_CREATE_000)
 public static CSBag create(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		try {
			validate(inBag);
			boolean isSelected = false;
			if (inBag.get("ISLEM").toString().equals("NEW_ROLE")) {// yeni rol tanimlama
				isSelected = addNewRole(inBag);
			}
			else if (inBag.get("ISLEM").toString().equals("DELETE_ROLE_FOREVER")) { // rol silme
				isSelected = deleteRoleForever(inBag);
			}
			else if (inBag.get("ISLEM").toString().equals("UPDATE_ROLE")) {// rol guncelleme
				isSelected = updateRole(inBag);
			}
			if (!isSelected) {
				ExceptionHandler.throwCSException("En az bir mesajı ekranın sol tarafından işaretleyiniz...");
			}

			createScreenMessage(outBag, "İşleminiz başarılı bir şekilde gerçekleştirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static boolean updateRole(CSBag inBag) throws CSException, KSPException {

		SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_UPDATE_ROLE);

		SP spin = new SP().putAll(spout);
		spin.put("VARLIK_KONTROLU", ErrorConstants.MY30_errorCode);// rol kodu tanimli olmalidir kontrolu/

		int orderIndex = 1;
		boolean isSelected = false;

		/** uye icin tanimli rolleri al */
		CSBag roleMsgBag = new CSBag();
		roleMsgBag.put("APPEND_FROM", "ROLE");
		roleMsgBag.put("ROLKODU", inBag.get("ROLKODU"));
		roleMsgBag.put("UYEKODU", inBag.get("UYEKODU"));
		roleMsgBag = appendToTable(roleMsgBag);

		/** hashSet al */
		HashSet roleMsgs = new HashSet();
		for (int i = 0; i < roleMsgBag.getSize("TABLE"); i++)
			roleMsgs.add(format(roleMsgBag.get("TABLE", i, "MESAJKODU").toString(), roleMsgBag.get("TABLE", i, "MESAJISLEVI").toString()));

		for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

			if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {

				isSelected = true;

				String formattedStr = format(inBag.get("TABLE", i, "MESAJKODU").toString(), inBag.get("TABLE", i, "MESAJISLEVI").toString());

				// eger ilgili satir roles'de varsa roles'den bu satiri cikar
				if (roleMsgs.contains(formattedStr)) {
					roleMsgs.remove(formattedStr);
				}
				else {// yoksa bu rolu ekle

					spin.put("UYEKODU", inBag.get("UYEKODU").toString());
					spin.put("ROLKODU", inBag.get("ROLKODU").toString());
					spin.put("ROLADI", inBag.get("ROLADI").toString());
					spin.put("MESAJKODU", inBag.get("TABLE", i, "MESAJKODU").toString());
					spin.put("MESAJISLEVI", inBag.get("TABLE", i, "MESAJISLEVI").toString());
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);

					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_NEW_ROLE);
					ServiceExecuter.execute(spin);
					orderIndex++;
				}
			}
		}

		if (isSelected) {
			// roles'de kalanlar silinmeli
			for (Iterator iterator = roleMsgs.iterator(); iterator.hasNext();) {

				String[] vals = parse((String) iterator.next());
				spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DELETE_ROLE);
				spin.put("UYEKODU", inBag.get("UYEKODU").toString());
				spin.put("ROLKODU", inBag.get("ROLKODU").toString());
				spin.put("MESAJKODU", vals[0]);
				spin.put("MESAJISLEVI", vals[1]);

				spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
				ServiceExecuter.execute(spin);
				orderIndex++;
			}
		}

		return isSelected;
	}

	/**
	 * belirtilen rolu siler
	 * 
	 * @param inBag{ROLEKODU,UYEKODU}
	 * @return true
	 * @throws CSException
	 * @throws KSPException
	 */
	private static boolean deleteRoleForever(CSBag inBag) throws CSException, KSPException {
		SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_DELETE_ROLE_FOREVER);
		SP spin = new SP();
		spin.putAll(spout);

		spin.put("ROLKODU", inBag.get("ROLKODU").toString());
		spin.put("UYEKODU", inBag.get("UYEKODU").toString());
		spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);
		spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DELETE_ROLE_FOREVER);
		ServiceExecuter.execute(spin);

		return true;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	private static boolean addNewRole(CSBag inBag) throws CSException, KSPException {
		SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_NEW_ROLE);
		SP spin = new SP();
		spin.putAll(spout);

		int orderIndex = 1;
		boolean isSelected = false;

		for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

			if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {

				isSelected = true;

				if (orderIndex == 1) // ilk ekleme ise
					spin.put("VARLIK_KONTROLU", ErrorConstants.MY34_errorCode);// rol kodu tanimli olmamalidir kontrolu/
				else if (spin.existsKey("VARLIK_KONTROLU")) // yoksa
					spin.put("VARLIK_KONTROLU", ErrorConstants.MY30_errorCode);// rol kodu tanimli olmalidir kontrolu/

				spin.put("UYEKODU", inBag.get("UYEKODU").toString());
				spin.put("ROLKODU", inBag.get("ROLKODU").toString());
				spin.put("ROLADI", inBag.get("ROLADI").toString());
				spin.put("MESAJKODU", inBag.get("TABLE", i, "MESAJKODU").toString());
				spin.put("MESAJISLEVI", inBag.get("TABLE", i, "MESAJISLEVI").toString());
				spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);

				spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_NEW_ROLE);
				ServiceExecuter.execute(spin);
				orderIndex++;
			}
		}

		return isSelected;
	}

	/**
	 * 
	 * @param inbag
	 * @throws CSException
	 */
	protected static final void validate(CSBag inbag) throws CSException {
		if (inbag.get("UYEKODU").toString().equals("")) {
			ExceptionHandler.throwCSException("Üye Kodu boş geçilemez! Lütfen üye kodu giriniz.");
		}
		if (inbag.get("ROLKODU").toString().equals("")) {
			ExceptionHandler.throwCSException("Rol Kodu boş geçilemez! Lütfen rol kodu giriniz.");
		}
		if (inbag.get("ISLEM").toString().equals("NEW_ROLE") && inbag.get("ROLADI").toString().equals("")) {
			ExceptionHandler.throwCSException("Rol Adı boş geçilemez! Lütfen rol adı giriniz.");
		}
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT18_APPEND_TO_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT18_APPEND_TO_TABLE)
 public static CSBag appendToTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			HashSet currentTable = new HashSet();

			// gelen tablolardaki satirlari giden tabloya ekle
			int rowCount = 0;
			for (int i = 0; i < inBag.getSize("TABLE"); i++, rowCount++) {
				currentTable.add(format(inBag.get("TABLE", i, "MESAJKODU").toString(), inBag.get("TABLE", i, "MESAJISLEVI").toString()));

				outBag.put("TABLE", i, "MESAJKODU", inBag.get("TABLE", i, "MESAJKODU"));
				outBag.put("TABLE", i, "MESAJKODU_DESC", inBag.get("TABLE", i, "MESAJKODU_DESC"));
				outBag.put("TABLE", i, "MESAJISLEVI", inBag.get("TABLE", i, "MESAJISLEVI"));
				outBag.put("TABLE", i, "MESAJISLEVI_DESC", inBag.get("TABLE", i, "MESAJISLEVI_DESC"));
				outBag.put("TABLE", i, "SELECTED", inBag.get("TABLE", i, "SELECTED"));
			}

			// roleden eklenecekse
			if (inBag.get("APPEND_FROM").toString().equals("ROLE")) {

				String rolKodu = inBag.get("ROLKODU").toString();
				String uyeKodu = inBag.get("UYEKODU").toString();

				SP rcvSp = new SP();
				rcvSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				rcvSp.put("MEMBER_ID", uyeKodu);
				rcvSp = ServiceExecuter.execute(rcvSp);

				// rolun mesaj fonksiyonlarını al
				ArrayList roles = (ArrayList) AccessControlUtil.getMbrRoleDefByMemberIDAndRoleCode(rcvSp.getAsString("MBR_OID"), rolKodu);
				if (roles != null) {

					for (int i = 0; i < roles.size(); ++i) {

						MbrRoleDef mbrRoleDef = (MbrRoleDef) roles.get(i);

						// gelen tabloda yoksa giden tabloya ekle
						if (!currentTable.contains(format(mbrRoleDef.getMsgFunction().getMsgType().getMsgType(), mbrRoleDef.getMsgFunction().getMsgFunction()))) {
							outBag.put("TABLE", rowCount + i, "MESAJKODU", mbrRoleDef.getMsgFunction().getMsgType().getMsgType());
							outBag.put("TABLE", rowCount + i, "MESAJKODU_DESC", mbrRoleDef.getMsgFunction().getMsgType().getMsgTypeDesc());
							outBag.put("TABLE", rowCount + i, "MESAJISLEVI", mbrRoleDef.getMsgFunction().getMsgFunction());
							outBag.put("TABLE", rowCount + i, "MESAJISLEVI_DESC", mbrRoleDef.getMsgFunction().getFunctionDesc());
						}
					}
				}
			}
			else if (inBag.get("APPEND_FROM").toString().equals("MESSAGES")) {// mesajlardan
																				// eklenecekse

				for (int i = 0; i < inBag.getSize("MSG_FUNCTIONS"); i++) {
					if (inBag.get("MSG_FUNCTIONS", i, "SELECTED").toString().equals("1") &&
							!currentTable.contains(format(inBag.get("MSG_FUNCTIONS", i, "MESAJKODU").toString(),
									inBag.get("MSG_FUNCTIONS", i, "MESAJISLEVI").toString()))) {

						outBag.put("TABLE", rowCount + i, "MESAJKODU", inBag.get("MSG_FUNCTIONS", i, "MESAJKODU"));
						outBag.put("TABLE", rowCount + i, "MESAJKODU_DESC", inBag.get("MSG_FUNCTIONS", i, "MESAJKODU_DESC"));
						outBag.put("TABLE", rowCount + i, "MESAJISLEVI", inBag.get("MSG_FUNCTIONS", i, "MESAJISLEVI"));
						outBag.put("TABLE", rowCount + i, "MESAJISLEVI_DESC", inBag.get("MSG_FUNCTIONS", i, "MESAJISLEVI_DESC"));
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	private static String format(String mesajKodu, String mesajIslevi) {
		return mesajKodu + "~~" + mesajIslevi;
	}

	private static String[] parse(String formatted) {
		return formatted.split("~~");
	}
}