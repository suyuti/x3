/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.InfoMessage;
import tr.com.mkk.ksp.common.orm.InfoMessageEntry;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.management.internal.ManagementUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * @ex_author merden
 *
 *            To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class MessageAlertAU extends AuroraScreenUI {
	private static final String ENTRY_PURPOSE = "ALERT_MESSAGE_ENTRY";
	private static final String APPROVE_PURPOSE = "ALERT_MESSAGE_APPROVE";
	private static final String CANCEL_PURPOSE = "ALERT_MESSAGE_CANCEL";
	private static final String READ_PURPOSE = "ALERT_MESSAGE_READ";
	private static final String UPDATE_PURPOSE = "ALERT_MESSAGE_UPDATE";

	/**
	 * UTL_MESSAGE_ALERT_CONTROL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings({ "deprecation", "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.UTL_MESSAGE_ALERT_CONTROL)
	public static CSBag messageAlertControl(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP temp = new SP();
		SP spTemp = null;

		try {
			session = HibernateUtil.getSession();
			String procType = inBag.get("PROC_TYPE").toString();

			if (procType.equals("APP_CAN_LOAD")) {
				/**
				 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
				 **/
				SP hasPrivilegeSP = askForPrivilage(inBag, KSPConstants.MANAGE, UPDATE_PURPOSE, false);

				if (hasPrivilegeSP.existsKey("AUTH_ID_OID"))
					outBag.put("UPDATE_PRIVILEGE", "Y");
				else
					outBag.put("UPDATE_PRIVILEGE", "N");

				Query<InfoMessageEntry> query = session.createQuery("select ime from InfoMessageEntry ime where ime.opStat = :opStat ");

				query.setParameter("opStat", "GR");
				List<InfoMessageEntry> list = query.list();

				for (int i = 0; i < list.size(); i++) {
					InfoMessageEntry ime = list.get(i);

					outBag.put("IM_LIST", i, "IM_OBJID", ime.getObjid());
					outBag.put("IM_LIST", i, "MSG_DATE", MKKDateTimeUtil.formatAsDateWithHourMinute(ime.getEntryDate()));
					outBag.put("IM_LIST", i, "MSG_SUBJECT", ime.getMsgSubject());
					outBag.put("IM_LIST", i, "MESSAGE", ime.getMessage());
					outBag.put("IM_LIST", i, "MSG_PRIORITY", ime.getMsgPriority());
					outBag.put("IM_LIST", i, "GUNCEL_PARAM", "N");
					String mbrClassDesc = "";
					String mbrTypeDesc = "";
					if (ime.getMbrClassOid() != null) {
						temp.clear();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
						temp.put("OID", ime.getMbrClassOid());
						temp = ServiceExecuter.execute(temp);
						outBag.put("IM_LIST", i, "MBR_CLASS_DESC", temp.getAsString("MBR_CLASS_DESC"));
						mbrClassDesc = temp.getAsString("MBR_CLASS_DESC");
					}
					else
						outBag.put("IM_LIST", i, "MBR_CLASS_DESC", "");
					if (ime.getMbrTypeOid() != null) {
						temp.clear();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
						temp.put("OID", ime.getMbrTypeOid());
						temp = ServiceExecuter.execute(temp);
						outBag.put("IM_LIST", i, "MBR_TYPE_DESC", temp.getAsString("MBR_TYPE_DESC"));
						mbrTypeDesc = temp.getAsString("MEMBER_TYPES", 0, "MBR_TYPE_DESC");
					}
					else
						outBag.put("IM_LIST", i, "MBR_TYPE_DESC", "");
					outBag.put("IM_LIST", i, "MBR_CLASS_TYPE", mbrClassDesc + (mbrClassDesc.equals("") ? "" : "-") + mbrTypeDesc);
					if (ime.getMbrIdOid() != null) {
						temp.clear();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						temp.put("OID", ime.getMbrIdOid());
						temp = ServiceExecuter.execute(temp);
						outBag.put("IM_LIST", i, "MBR_ID", temp.getAsString("MBR_ID"));
					}
					else
						outBag.put("IM_LIST", i, "MBR_ID", "TÜM ÜYELER");
					if (ime.getMbrUsercodeOid() != null) {
						temp.clear();
						temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						temp.put("USER_OID", ime.getMbrUsercodeOid());
						temp = ServiceExecuter.execute(temp);
						outBag.put("IM_LIST", i, "MBR_USERCODE", temp.getAsString("USERCODE"));
					}
					else
						outBag.put("IM_LIST", i, "MBR_USERCODE", "ÜYENİN TÜM KULLANICILARI");
					if (ime.getEntryUsercodeOid() != null) {
						temp.clear();
						temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
						temp.put("USER_OID", ime.getEntryUsercodeOid());
						temp = ServiceExecuter.execute(temp);
						outBag.put("IM_LIST", i, "ENTRY_MBR_USERCODE", temp.getAsString("USERCODE"));
					}
				}

			}
			else {
				String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
				String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
				String sessionID = CSSession.getSession().getSessionID();
				String purpose = "";

				// Pentest: WLUPG-1214
				MkkLogger.log(MkkLevel.INFO, "messageAlertControl >> sender[ " + sender + " ], senderMember[ " + senderMember + " ], sessionID[ " + sessionID + " ]");

				SP spIn = new SP();
				spIn.impose(inBag.expose());

				// Oncelikle mesaj alinma islemi yapilir
				if (procType.equals("LOAD") || procType.equals("MARK") || procType.equals("READ") || procType.equals("MBR_CTRL"))
					purpose = READ_PURPOSE;
				else if (procType.equals("NEW_ENTRY"))
					purpose = ENTRY_PURPOSE;
				else if (procType.equals("APPROVE_ENTRY"))
					purpose = APPROVE_PURPOSE;
				else if (procType.equals("CANCEL_ENTRY"))
					purpose = CANCEL_PURPOSE;

				if (procType.equals("NEW_ENTRY") || procType.equals("APPROVE_ENTRY") || procType.equals("CANCEL_ENTRY")) {
					SP spMessOut = null;
					spMessOut = createMessage(inBag, KSPConstants.MANAGE, purpose);
					spMessOut.put("ORDER_INDEX", 0);

					spIn.putAll(spMessOut);

					/**
					 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
					 **/
					SP hasPrivilegeSP = new SP();

					hasPrivilegeSP = askForPrivilage(inBag, spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"), spIn.getAsString("SENDER_MEMBER"), spIn.getAsString("SENDER"), false);

					if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
						throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
					}

					if (procType.equals("NEW_ENTRY") && !hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
						throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
					}

				}

				if (procType.equals("LOAD")) {
					String listType = inBag.get("LIST_TYPE").toString();

					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("MEMBER_ID", senderMember);
					temp = ServiceExecuter.execute(temp);
					String senderMbrClassCode = temp.getAsString("MBR_CLASS_CODE");

					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
					temp.put("MEMBER_CLASS_CODE", senderMbrClassCode);
					temp = ServiceExecuter.execute(temp);
					String senderMbrClassOid = temp.getAsString("MBR_CLASS_OID");

					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					temp.put("USER_CODE", sender);
					temp = ServiceExecuter.execute(temp);
					String senderOid = temp.getAsString("USER_OID");

					StringBuilder sb = new StringBuilder();
					sb.append("SELECT   infomsga  FROM InfoMessage infomsga ");
					sb.append("WHERE infomsga.opStat = 'ON' AND infomsga.mbrUsercodeOid=:usercodeOid ");

					if (listType.equals("A")) {
						sb.append(" and trunc(infomsga.approveDate) <= to_date(:startDate,'YYYYMMDD')");
						sb.append(" and trunc(infomsga.approveDate) >= to_date(:endDate,'YYYYMMDD') ");
					}

					if (!listType.equals("A")) {
						sb.append("AND infomsga.read = :readFlag ");
					}

					sb.append("ORDER BY infomsga.approveDate ");

					Query<InfoMessage> query = session.createQuery(sb.toString());

					if (!listType.equals("A")) {
						query.setParameter("readFlag", KSPConstants.INFO_MESSAGE_UNREAD);
					}
					else {
						query.setParameter("startDate", inBag.get("DATE2").toString());
						query.setParameter("endDate", inBag.get("DATE").toString());
					}

					query.setParameter("usercodeOid", senderOid);

					int i = 1;

					List<InfoMessage> infoMessages = query.list();
							
					SP serviceSpMbrClass = new SP();
					SP serviceSpMbrType = new SP();
					SP serviceSpAccesControl = new SP();

					for (InfoMessage im : infoMessages) {

						List<Member> memberList = getMemberByMbrUserCodeOidAndByOpStat(KSPConstants.USER_ACTIVE, im.getMbrUsercodeOid());

						if (!memberList.isEmpty()) {
							for(Member mbr : memberList) {
								if (mbr.getMemberClass().getObjid() == null || mbr.getMemberClass().getObjid().equals(senderMbrClassOid)) {

									outBag.put("IM_LIST", i, "IM_OBJID", im.getObjid());
									outBag.put("IM_LIST", i, "MSG_DATE", MKKDateTimeUtil.formatAsDateWithHourMinute(im.getApproveDate()));
									outBag.put("IM_LIST", i, "MSG_SUBJECT", im.getMsgSubject());
									outBag.put("IM_LIST", i, "MESSAGE", im.getMessage());
									outBag.put("IM_LIST", i, "MSG_PRIORITY", im.getMsgPriority());

									String mbrClassDesc = "";
									String mbrTypeDesc = "";

									if (mbr.getMemberClass().getObjid() != null) {
										serviceSpMbrClass.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
										serviceSpMbrClass.put("OID", mbr.getMemberClass().getObjid());
										serviceSpMbrClass = ServiceExecuter.execute(serviceSpMbrClass);
										outBag.put("IM_LIST", i, "MBR_CLASS_DESC", serviceSpMbrClass.getAsString("MBR_CLASS_DESC"));
										mbrClassDesc = serviceSpMbrClass.getAsString("MBR_CLASS_DESC");
									}
									else
										outBag.put("IM_LIST", i, "MEMBER_CLASS_DESC", "");

									if (mbr.getMemberType().getObjid() != null) {
										serviceSpMbrType.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
										serviceSpMbrType.put("OID", mbr.getMemberType().getObjid());
										serviceSpMbrType = ServiceExecuter.execute(serviceSpMbrType);
										outBag.put("IM_LIST", i, "MBR_TYPE_DESC", serviceSpMbrType.getAsString("MBR_TYPE_DESC"));
										mbrTypeDesc = serviceSpMbrType.getAsString("MEMBER_TYPES", 0, "MBR_TYPE_DESC");
									}
									else
										outBag.put("IM_LIST", i, "MEMBER_TYPE_DESC", "");

									outBag.put("IM_LIST", i, "MBR_CLASS_TYPE", mbrClassDesc + (mbrClassDesc.equals("") ? "" : "-") + mbrTypeDesc);

									outBag.put("IM_LIST", i, "MBR_ID", mbr.getMbrId());

									if (im.getMbrUsercodeOid() != null) {
										serviceSpAccesControl.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
										serviceSpAccesControl.put("USER_OID", im.getMbrUsercodeOid());
										serviceSpAccesControl = ServiceExecuter.execute(serviceSpAccesControl);
										outBag.put("IM_LIST", i, "MBR_USERCODE", serviceSpAccesControl.getAsString("USERCODE"));
									}
									else
										outBag.put("IM_LIST", i, "MBR_USERCODE", "ÜYENİN TÜM KULLANICILARI");

									if (im.getRead().equals(KSPConstants.INFO_MESSAGE_READ))
										outBag.put("IM_LIST", i, "READ_FLAG", "R");
									else
										outBag.put("IM_LIST", i, "READ_FLAG", "U");

									i++;
									HibernateUtil.evict(mbr);
								}
							}
						}
						HibernateUtil.evict(im);
					}
				}
				else if (procType.equals("PRINT")) {
					Query<InfoMessage> query = session.createQuery("select im from InfoMessage im " +
					        "where im.objid = :objid ");
					query.setParameter("objid", inBag.get("IM_OBJID").toString());
					List<InfoMessage> list = query.list();
					InfoMessage im = list.get(0);
					outBag.put("CORE_DATA", 0, "MESSAGE", im.getMessage());
					outBag.put("CORE_DATA", 0, "SUBJECT", im.getMsgSubject());
					outBag.put("CORE_DATA", 0, "MSG_DATE", MKKDateTimeUtil.formatAsDateTimeSlash(im.getApproveDate()));
					outBag.put("CORE_DATA", 0, "REPORT_MEMBER", inBag.get("REPORT_MEMBER").toString());
					outBag.put("CORE_DATA", 0, "REPORT_USER", inBag.get("REPORT_USER").toString());
					HibernateUtil.evict(im);
				}
				else if (procType.equals("MARK")) {
					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					temp.put("USER_CODE", sender);
					temp = ServiceExecuter.execute(temp);

					SP procSP = new SP();
					for (int i = 0; i < inBag.getSize("IM_LIST"); i++) {
						if (inBag.get("IM_LIST", i, "SELECTION").toString().equals("1")) {
							procSP.setServiceName(MksServiceEnum.UTL_COMMON_MARK_ALERT_MESSAGE);
							procSP.put("IM_OBJID", inBag.get("IM_LIST", i, "IM_OBJID").toString());
							procSP.put("MBR_USERCODE_OID", temp.getAsString("USER_OID"));
							procSP.putAll(spIn);
							ServiceExecuter.execute(procSP);
						}
					}
				}
				else if (procType.equals("NEW_ENTRY")) {

					boolean isReceiverSelected = false;

					if (!StringUtils.isBlank(inBag.get("MBR_CLASS_TUMU_SELECTED").toString())
					        && inBag.get("MBR_CLASS_TUMU_SELECTED").toString().equals("1")) {
						isReceiverSelected = true;
						SP procSP = new SP();
						procSP.putAll(spIn);
						procSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
						procSP.put("UTL_COMMON_ENTER_ALERT_MESSAGE", "2");
						procSP.put("MSG_SUBJECT", inBag.get("MSG_SUBJECT").toString());
						procSP.put("MSG_PRIORITY", inBag.get("MSG_PRIORITY").toString());
						procSP.put("MESSAGE", inBag.get("MESSAGE").toString());
						ServiceExecuter.execute(procSP);
					}
					else if (!StringUtils.isBlank(inBag.get("MBR_TYPE_TUMU_SELECTED").toString())
					        && inBag.get("MBR_TYPE_TUMU_SELECTED").toString().equals("1")) {
						isReceiverSelected = true;
						SP procSP = new SP();
						procSP.putAll(spIn);
						procSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
						procSP.put("UTL_COMMON_ENTER_ALERT_MESSAGE", "2");
						procSP.put("MBR_CLASS_CODE", inBag.get("MBR_CLASS_CODE").toString());
						procSP.put("MSG_SUBJECT", inBag.get("MSG_SUBJECT").toString());
						procSP.put("MSG_PRIORITY", inBag.get("MSG_PRIORITY").toString());
						procSP.put("MESSAGE", inBag.get("MESSAGE").toString());
						ServiceExecuter.execute(procSP);
					}
					else if (!StringUtils.isBlank(inBag.get("MBR_ALL_TUMU_SELECTED").toString())
					        && inBag.get("MBR_ALL_TUMU_SELECTED").toString().equals("1")) {
						isReceiverSelected = true;
						SP procSP = new SP();
						procSP.putAll(spIn);
						procSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
						procSP.put("UTL_COMMON_ENTER_ALERT_MESSAGE", "2");
						procSP.put("MBR_CLASS_CODE", inBag.get("MBR_CLASS_CODE").toString());
						procSP.put("MBR_TYPE_CODE", inBag.get("MBR_TYPE_CODE").toString());
						procSP.put("MSG_SUBJECT", inBag.get("MSG_SUBJECT").toString());
						procSP.put("MSG_PRIORITY", inBag.get("MSG_PRIORITY").toString());
						procSP.put("MESSAGE", inBag.get("MESSAGE").toString());

						ServiceExecuter.execute(procSP);
					}
					else {
						SP procSP = new SP();

						for (int i = 0; i < inBag.getSize("LIST_USERS"); i++) {
							if (inBag.get("LIST_USERS", i, "SELECTED").toString().equals("1")) {
								isReceiverSelected = true;
								procSP.putAll(spIn);
								procSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
								procSP.put("UTL_COMMON_ENTER_ALERT_MESSAGE", "2");
								procSP.put("USER_CODE_OID", inBag.get("LIST_USERS", i, "USER_CODE_OID").toString());

								String mbrTypeCode = "";
								String mbrClassCode = "";

								for (int j = 0; j < inBag.getSize("LIST"); j++) {
									if (inBag.get("LIST", j, "SELECTED").toString().equals("1")
									        && StringUtils.equals(inBag.get("LIST", j, "MBR_OID").toString(), inBag.get("LIST_USERS", i, "MBR_ID_OID").toString())) {

										mbrTypeCode = inBag.get("LIST", j, "MEMBER_TYPE_CODE").toString();
										mbrClassCode = inBag.get("LIST", j, "MEMBER_CLASS_CODE").toString();
										break;

									}
								}
								procSP.put("MBR_ID_OID", inBag.get("LIST_USERS", i, "MBR_ID_OID").toString());
								procSP.put("MBR_TYPE_CODE", mbrTypeCode);
								procSP.put("MBR_CLASS_CODE", mbrClassCode);
								procSP.put("MSG_SUBJECT", inBag.get("MSG_SUBJECT").toString());
								procSP.put("MSG_PRIORITY", inBag.get("MSG_PRIORITY").toString());
								procSP.put("MESSAGE", inBag.get("MESSAGE").toString());
								ServiceExecuter.execute(procSP);
							}
						}

						if (!isReceiverSelected)
							throw new CSException(0, "En az Bir Kullanıcı Kodu Seciniz.");
					}

					if (isReceiverSelected) {
						createScreenMessage(outBag, "Mesajınız Başarıyla Kaydedilmiştir.");
					}
					else {
						ExceptionHandler.throwCSException("Üye Türü girilmeli ya da Tümü seçeneği işaretlenmelidir.\n" +
						        "Üye Sınıfı girilmeli ya da Tümü seçeneği işaretlenmelidir.\n" +
						        "Üye girilmeli ya da Tümü seçeneği işaretlenmelidir. ");
					}

				}
				else if (procType.equals("READ")) {
					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					temp.put("USER_CODE", sender);
					temp = ServiceExecuter.execute(temp);

					SP procSP = new SP();
					procSP.setServiceName(MksServiceEnum.UTL_COMMON_MARK_ALERT_MESSAGE);
					procSP.put("IM_OBJID", inBag.get("IM_OBJID").toString());
					procSP.put("MBR_USERCODE_OID", temp.getAsString("USER_OID"));
					procSP.putAll(spIn);
					ServiceExecuter.execute(procSP);
				}
				else if (procType.equals("APPROVE_ENTRY")) {
					SP procSP = new SP();
					MbrUser user = new MbrUser();
					List<String> intList = new ArrayList<>();
					SP procSP2 = new SP();

					for (int k = 0; k < inBag.getSize("IM_LIST"); k++) {
						if (inBag.get("IM_LIST", k, "SELECTION").toString().equals("1")) {
							procSP.clear();
							procSP.setServiceName(MksServiceEnum.UTL_COMMON_APPROVE_ALERT_MESSAGE);
							procSP.put("INFO_MSG_OID", inBag.get("IM_LIST", k, "IM_OBJID").toString());
							procSP.put("INFO_MESSAGE", inBag.get("IM_LIST", k, "MESSAGE").toString());
							procSP.put("INFO_SUBJECT", inBag.get("IM_LIST", k, "MSG_SUBJECT").toString());
							procSP.put("GUNCEL_PARAM", inBag.get("IM_LIST", k, "GUNCEL_PARAM").toString());
							procSP.putAll(spIn);
							procSP = ServiceExecuter.execute(procSP);

							String entryDate = procSP.getAsString("ENTRY_DATE");

							/**
							 * ilgili kaydın üye türü ve tipine sahip üyelerin aktif kullanıcıları bazında çoklanarak, herbir kullanıcı için ON durum kodlu ayrı birer kayıt info_messages tablosuna
							 * atılıyor
							 */

							spTemp = ManagementUtil.getMemberTypeAndClass(inBag.get("IM_LIST", k, "IM_OBJID").toString());

							String mbrOid = spTemp.get("MBR_OID").toString();
							String mbrClass = spTemp.get("MBR_CLASS").toString();
							String mbrType = spTemp.get("MBR_TYPE").toString();

							boolean isReceiverSelected = false;

							if (mbrClass.equals("")) {

								spTemp = ManagementUtil.getMembersByTypeAndClass2("", "");

								for (int i = 0; i < spTemp.getSize("LIST"); i++) {
									isReceiverSelected = true;

									List<MbrUser> list = getMbrUserByMbrOidAndOpStat(KSPConstants.USER_ACTIVE, spTemp.getAsString("LIST", i, "MBR_OID"));

									for (int j = 0; j < list.size(); j++) {
										user = list.get(j);

										procSP.clear();
										procSP.putAll(spIn);
										procSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
										procSP.put("UTL_COMMON_ENTER_ALERT_MESSAGE", "1");
										procSP.put("MSG_SUBJECT", inBag.get("IM_LIST", k, "MSG_SUBJECT").toString());
										procSP.put("MSG_PRIORITY", inBag.get("IM_LIST", k, "MSG_PRIORITY").toString());
										procSP.put("MESSAGE", inBag.get("IM_LIST", k, "MESSAGE").toString());
										procSP.put("MBR_USERCODE", user.getMbrUsercode());
										procSP.put("ENTRY_DATE", entryDate);
										ServiceExecuter.execute(procSP);

										HibernateUtil.evict(user);

									}

								}

							}
							else if (mbrType.equals("")) {

								spTemp = ManagementUtil.getMembersByTypeAndClass2("", mbrClass);

								for (int i = 0; i < spTemp.getSize("LIST"); i++) {
									isReceiverSelected = true;

									List<MbrUser> list = getMbrUserByMbrOidAndOpStat(KSPConstants.USER_ACTIVE, spTemp.getAsString("LIST", i, "MBR_OID"));

									for (int j = 0; j < list.size(); j++) {
										user = list.get(j);

										procSP.clear();
										procSP.putAll(spIn);
										procSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
										procSP.put("UTL_COMMON_ENTER_ALERT_MESSAGE", "1");
										procSP.put("MBR_CLASS_CODE", mbrClass);
										procSP.put("MSG_SUBJECT", inBag.get("IM_LIST", k, "MSG_SUBJECT").toString());
										procSP.put("MSG_PRIORITY", inBag.get("IM_LIST", k, "MSG_PRIORITY").toString());
										procSP.put("MESSAGE", inBag.get("IM_LIST", k, "MESSAGE").toString());
										procSP.put("MBR_USERCODE", user.getMbrUsercode());
										procSP.put("ENTRY_DATE", entryDate);
										ServiceExecuter.execute(procSP);

										HibernateUtil.evict(user);
									}

								}
							}
							else {
								isReceiverSelected = true;

								String[] s = KSPConstants.INFO_MESSAGE_MEMBER_STATUS_CODES.split(",");
								intList.clear();
								Collections.addAll(intList, s);

								List<MbrUser> list = getMbrUserByMbrOidAndOpStatAndMbrStatusCodeAndMemberStatus(KSPConstants.USER_ACTIVE, mbrOid, intList,
								        inBag.get("IM_LIST", k, "MBR_USERCODE").toString());

								if (!list.isEmpty()) {
									user = list.get(0);

									procSP.clear();
									procSP.putAll(spIn);
									procSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
									procSP.put("UTL_COMMON_ENTER_ALERT_MESSAGE", "1");
									procSP.put("MBR_CLASS_CODE", mbrClass);
									procSP.put("MBR_TYPE_CODE", mbrType);

									procSP2.clear();
									procSP2.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
									procSP2.put("OID", mbrOid);
									procSP2 = ServiceExecuter.execute(procSP2);

									procSP.put("MBR_ID", procSP2.getAsString("MBR_ID"));
									procSP.put("MBR_USERCODE", user.getMbrUsercode());
									procSP.put("MSG_SUBJECT", inBag.get("IM_LIST", k, "MSG_SUBJECT").toString());
									procSP.put("MSG_PRIORITY", inBag.get("IM_LIST", k, "MSG_PRIORITY").toString());
									procSP.put("MESSAGE", inBag.get("IM_LIST", k, "MESSAGE").toString());
									procSP.put("ENTRY_DATE", entryDate);
									ServiceExecuter.execute(procSP);

									HibernateUtil.evict(user);

								}

							}

							if (isReceiverSelected) {
								createScreenMessage(outBag, "Mesajınız Başarıyla Kaydedilmiştir.");
							}
							else {
								ExceptionHandler.throwCSException("Üye Türü girilmeli ya da Tümü seçeneği işaretlenmelidir.\n" +
								        "Üye Sınıfı girilmeli ya da Tümü seçeneği işaretlenmelidir.\n" +
								        "Üye girilmeli ya da Tümü seçeneği işaretlenmelidir. ");
							}

						}
					}
					createScreenMessage(outBag, "Mesajınız Başarıyla Onaylanmıştır.");
				}
				else if (procType.equals("CANCEL_ENTRY")) {
					SP procSP = new SP();

					for (int i = 0; i < inBag.getSize("IM_LIST"); i++) {
						if (inBag.get("IM_LIST", i, "SELECTION").toString().equals("1")) {
							procSP.clear();
							procSP.setServiceName(MksServiceEnum.UTL_COMMON_CANCEL_ALERT_MESSAGE);
							procSP.put("INFO_MSG_OID", inBag.get("IM_LIST", i, "IM_OBJID").toString());
							procSP.putAll(spIn);
							ServiceExecuter.execute(procSP);
						}
					}
					createScreenMessage(outBag, "Mesajınız Başarıyla İptal edilmiştir.");
				}
				else if (procType.equals("MBR_CTRL")) {
					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("MEMBER_ID", inBag.get("MBR_ID").toString());
					temp = ServiceExecuter.execute(temp);
					String senderMbrClassCode = temp.getAsString("MBR_CLASS_CODE");
					String senderMbrTypeCode = temp.getAsString("MBR_TYPE_CODE");

					if (!inBag.get("MBR_CLASS_CODE").toString().equals("") && !inBag.get("MBR_CLASS_CODE").toString().equals(senderMbrClassCode))
						ExceptionHandler.throwCSException("Girilen üye seçilen üye sınıfı ile uyumlu olmalıdır.");
					if (!inBag.get("MBR_TYPE_CODE").toString().equals("") && !inBag.get("MBR_TYPE_CODE").toString().equals(senderMbrTypeCode))
						ExceptionHandler.throwCSException("Girilen üye seçilen üye tipi ile uyumlu olmalıdır.");
				}
				else if (procType.equals("RECENT_MESSAGES")) {

					Query<Message> query = session
					        .createQuery(
					                "select m from Message m where m.receivedDate=trunc(sysdate) and m.sdrUsercodeOid =:sdrUsercodeOid and m.sdrMbrIdOid=:sdrMbrIdOid order by m.receivedTime desc");
					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("MEMBER_ID", senderMember);
					temp = ServiceExecuter.execute(temp);
					query.setParameter("sdrMbrIdOid", temp.getAsStringNotFound("MBR_OID"));
					temp.clear();
					temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					temp.put("USER_CODE", sender);
					temp = ServiceExecuter.execute(temp);
					query.setParameter("sdrUsercodeOid", temp.getAsStringNotFound("USER_OID"));
					query.setMaxResults(5);
					List<Message> list = query.list();
					int i = 0;
					for (Message message : list) {
						outBag.put("LIST", i, "SENDER_REF", message.getSenderReference());
						Member member = CacheHelper.getCacheByOid(message.getSdrMbrIdOid(), Member.class);
						outBag.put("LIST", i, "MEMBER", member.getMbrId());
						MsgType msgType = CacheHelper.getCacheByOid(message.getMsgTypeOid(), MsgType.class);
						MsgFunction msgFunction = CacheHelper.getCacheByOid(message.getMsgFunctionOid(), MsgFunction.class);
						outBag.put("LIST", i, "MSG_TYPE", msgType.getMsgType());
						outBag.put("LIST", i, "MSG_FUNCTION", msgFunction.getFunctionDesc());
						outBag.put("LIST", i, "RECEIVED_DATE", message.getReceivedDate());
						outBag.put("LIST", i, "RECEIVED_TIME", StringUtils.remove(message.getReceivedTime(), ":"));
						i++;
					}
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return outBag;
	}

	/**
	 * GET_MEMBERS_BY_TYPE_AND_CLASS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@SuppressWarnings({ "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.GET_MEMBERS_BY_TYPE_AND_CLASS, messagePurpose = AuroraPurposeEnum.PURPOSE_GET_MEMBERS_BY_TYPE_AND_CLASS)
	public static CSBag getMembersByTypeAndClass(CSBag inBag) throws CSException {
		Session session = null;
		SP oBag = new SP();
		try {
			String sqlStr = "select distinct mbr from Member as mbr, MemberStatus as mbrs ";
			String sqlWhereStr = "where ";
			String memberClass = null;
			String memberType = null;

			boolean memberTypeExist = false;
			boolean memberClassExist = false;
			if (!StringUtils.isBlank(inBag.get("MEMBER_CLASS_CODE").toString())) {
				memberClassExist = true;
				sqlWhereStr += "mbr.memberClass.mbrClassCode = :mbrClass ";
				memberClass = inBag.get("MEMBER_CLASS_CODE").toString();
			}
			if (!StringUtils.isBlank(inBag.get("MEMBER_TYPE_CODE").toString())) {
				if (memberClassExist)
					sqlWhereStr += "and mbr.memberType.mbrTypeCode = :mbrType ";
				else
					sqlWhereStr += "mbr.memberType.mbrTypeCode = :mbrType ";
				memberType = inBag.get("MEMBER_TYPE_CODE").toString();
				memberTypeExist = true;
			}

			if (memberClassExist || memberTypeExist) {
				sqlStr += sqlWhereStr;
			}

			if (memberClassExist || memberTypeExist) {
				sqlStr += "and ((mbrs.mbrStatusCode in (:mbrStatusCode)  ";
			}
			else
				sqlStr += " where ((mbrs.mbrStatusCode in (:mbrStatusCode)  ";

			sqlStr += "and mbr.memberStatus = mbrs.objid) OR mbr.memberStatus is null ) ";
			sqlStr += "order by mbr.mbrId";

			session = HibernateUtil.getSession();
			Query<Member> query = null;
			query = session.createQuery(sqlStr);

			if (memberClassExist)
				query.setParameter("mbrClass", memberClass);
			if (memberTypeExist)
				query.setParameter("mbrType", memberType);

			String allowedMbrStatus = CacheUtil.getGeneralParamByKeyCode("INFO_MESSAGE_MEMBER_STATUS_CODES", "").getKeyValue();
			String[] s = allowedMbrStatus.split(",");

			List<String> intList = new ArrayList<>();
			Collections.addAll(intList, s);
			query.setParameterList("mbrStatusCode", intList);

			List<Member> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Member member = list.get(i);
				oBag.put("LIST", i, "MBR_OID", member.getObjid());
				oBag.put("LIST", i, "MBR_ID", member.getMbrId());
				oBag.put("LIST", i, "MBR_TITLE", member.getTitle());
				oBag.put("LIST", i, "ALO_MKK_KODU", member.getAloMkkKodu());
				oBag.put("LIST", i, "IVR_CODE", member.getIvrCode());
				oBag.put("LIST", i, "MEMBER_CLASS_CODE", member.getMemberClass().getMbrClassCode());
				oBag.put("LIST", i, "MEMBER_TYPE_CODE", member.getMemberType().getMbrTypeCode());

				HibernateUtil.evict(member);
			}
			return SPUtil.copySPIntoCSBag(oBag);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return null;
	}

	/**
	 * GET_USERS_BY_MEMBER
	 * 
	 * @param String mbType, String mbrClass
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.GET_USERS_BY_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_GET_USERS_BY_MEMBER)
	public static CSBag getUserbyMember(CSBag inBag) throws CSException {

		Session session = null;
		CSBag oBag = new CSBag();
		try {
			boolean selected = false;

			session = HibernateUtil.getSession();
			List<String> mbrIdOidList = new ArrayList<>();
			String sqlStr = "select mbruser.objid, mbruser.mbrUsercode, mbruser.mbrIdOid, mbruser.firstName, mbruser.lastName from MbrUser as mbruser where " +
			        "mbruser.mbrIdOid in (:mbrIdOid) " +
			        "and mbruser.opStat = :opStat";
			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				boolean choose = inBag.get("LIST", i, "SELECTED").toBoolean();
				if (choose) {
					mbrIdOidList.add(inBag.get("LIST", i, "MBR_OID").toString());
					selected = true;
				}

			}
			if (!selected)
				ExceptionHandler.throwCSException("Üye Kodu tablosundan herhangi bir kayıt seçilmiş olmalıdır.");

			Query<String[]> query = session.createQuery(sqlStr);
			query.setParameterList("mbrIdOid", mbrIdOidList);
			query.setParameter("opStat", KSPConstants.USER_ACTIVE);

			List<String[]> userLists = query.list();

			if (!userLists.isEmpty()) {
				for (int i = 0; i < userLists.size(); ++i) {
					Object[] row = userLists.get(i);
					oBag.put("LIST_USERS", i, "USER_CODE_OID", row[0].toString());
					oBag.put("LIST_USERS", i, "USER_ID", row[1].toString());
					oBag.put("LIST_USERS", i, "MBR_ID_OID", row[2].toString());
					oBag.put("LIST_USERS", i, "FIRST_NAME", row[3] == null ? "" : row[3].toString());
					oBag.put("LIST_USERS", i, "LAST_NAME", row[4] == null ? "" : row[4].toString());
				}

			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return oBag;
	}

	@SuppressWarnings("unchecked")
	private static List<Member> getMemberByMbrUserCodeOidAndByOpStat(String opStat, String mbrUserCodeOid) throws KSPException {
		try {
			StringBuilder strQuery = new StringBuilder();
			strQuery.append("select mbr from MbrUser as mbru, Member as mbr where mbru.objid = :mbrUsercodeOid and mbru.mbrIdOid = mbr.objid and mbru.opStat = :opStat ");
			Session session = HibernateUtil.getSession();
			Query<Member> query = session.createQuery(strQuery.toString());
			query.setParameter("mbrUsercodeOid", mbrUserCodeOid);
			query.setParameter("opStat", opStat);
			return query.getResultList();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	private static List<MbrUser> getMbrUserByMbrOidAndOpStat(String opStat, String mbrOid) throws KSPException {
		try {
			StringBuilder strQuery = new StringBuilder();
			strQuery.append("select user from MbrUser as user, Member as mbr where user.mbrIdOid = mbr.objid and mbr.objid = :mbrOid and user.opStat = :opStat");
			Session session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery(strQuery.toString());
			query.setParameter("mbrOid", mbrOid);
			query.setParameter("opStat", opStat);
			return query.getResultList();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	private static List<MbrUser> getMbrUserByMbrOidAndOpStatAndMbrStatusCodeAndMemberStatus(String opStat, String mbrOid, List<String> intList, String mbrUserCode) throws KSPException {
		try {
			StringBuilder strQuery = new StringBuilder();
			strQuery.append("select  user from MbrUser as user, Member as mbr, MemberStatus as mbrs ");
			strQuery.append(" where user.mbrIdOid = mbr.objid and mbr.objid = :mbrOid and user.opStat = :opStat ");
			strQuery.append("   and ((mbrs.mbrStatusCode in (:mbrStatusCode) ");
			strQuery.append("   and user.mbrUsercode = :mbrUsercode ");
			strQuery.append("   and mbr.memberStatus = mbrs.objid) or mbr.memberStatus is null) ");

			Session session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery(strQuery.toString());
			query.setParameter("mbrOid", mbrOid);
			query.setParameter("opStat", opStat);
			query.setParameterList("mbrStatusCode", intList);
			query.setParameter("mbrUsercode", mbrUserCode);
			return query.getResultList();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new ArrayList<>();
	}

}
