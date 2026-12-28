/*
 * Created on 23.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_AUTH_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BAN_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTRY_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FOR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FUNCTION_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_JMS_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USER_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MKK_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_POSTAL_BARCODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PRINT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_QUEUE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REG_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ROLE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_TYPE;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvHesapDurum;
import tr.com.mkk.ksp.accesscontrol.orm.LoginLog;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrRoleDef;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuthEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserFields;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateLogs;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFuncRelation;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrix;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrixEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.accesscontrol.orm.MsgTypeEntries;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgTypeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.AccessControl)
public final class AccessControlUtil implements KSPConstants {

	private static final String SHA_512                            = "SHA-512";
	private static final String SHA_1                              = "SHA-1";
	private static final String SENDER_MEMBER_CODE_MUST_BE_DEFINED = "Gönderen Üye kodu tanımlı olmalıdır.";
	private static final String NO_SMARTCARD_IS_PRESENT 		   = "No SmartCard is present";

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_GET_MESSAGE<br>
	 * <b>Amac:       </b>Mesaj ID yada Oid'si gönderilen mesajla ilgili bilgileri döner.<br>
	 * <b>Spect:      </b>-<br>
	 * <b>Input:      </b>(MESSAGE_ID) veya (MESSAGE_OID)<br>
	 * <b>Output:     </b> ERROR_CODE_OID, MESSAGE_ID, MESSAGE_OID, PREPARATION_DATE,RECEIVER_MEMBER_OID, RECEIVED_DATE, SENDER_REFERENCE, VERSION, SENDER_USER_OID, SENDER_MEMBER_OID<br>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return	spout çikti parametrelerini tutan SP nesnesi
	 * @throws	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE)
	public SP getById(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select msg from Message msg            ");
			queryBuilder.append("   where msg.recordStatus = 'A'          ");
			
			if (spin.existsKey(PARAM_KEY_MESSAGE_ID))
				queryBuilder.append(" and msg.messageId =:messageId       ");
			else if (spin.existsKey(PARAM_KEY_MESSAGE_OID))
				queryBuilder.append(" and msg.objid =:objid               ");
			else if (spin.existsKey(PARAM_KEY_JMS_MESSAGE_ID))
				queryBuilder.append(" and msg.jmsMessageId =:jmsMessageId ");
			
			Query<Message> query = session.createQuery(queryBuilder.toString());
			
			if (spin.existsKey(PARAM_KEY_MESSAGE_ID))
				query.setParameter(QUERY_PARAM_MESSAGE_ID, 		spin.getAsString(PARAM_KEY_MESSAGE_ID));
			else if (spin.existsKey(PARAM_KEY_MESSAGE_OID))
				query.setParameter(QUERY_PARAM_OBJID, 			spin.getAsString(PARAM_KEY_MESSAGE_OID));
			else if (spin.existsKey(PARAM_KEY_JMS_MESSAGE_ID))
				query.setParameter(QUERY_PARAM_JMS_MESSAGE_ID, 	spin.getAsString(PARAM_KEY_JMS_MESSAGE_ID));
			else
				throw new IllegalArgumentException("MESSAGE_ID, MESSAGE_OID yada JMS_MESSAGE_ID parametrelerinden en az biri girilmiş olmalıdır.");
			
			List<Message> list = query.list();

			if (!list.isEmpty()) {
				Message message = list.get(0);
				
				spout.put(PARAM_KEY_ERROR_CODE_OID, 		message.getErrorCodeOid());
				spout.put(PARAM_KEY_MESSAGE_ID, 			message.getMessageId());
				spout.put(PARAM_KEY_MESSAGE_OID, 			message.getObjid());
				spout.put(PARAM_KEY_PREPARATION_DATE, 		message.getPreparationDate());
				spout.put(PARAM_KEY_RECEIVER_MEMBER_OID, 	message.getRcvMbrIdOid());
				spout.put(PARAM_KEY_RECEIVED_DATE, 			message.getReceivedDate());
				spout.put(PARAM_KEY_SENDER_REFERENCE, 		message.getSenderReference());
				spout.put(PARAM_KEY_VERSION, 				message.getVersion());
				spout.put(PARAM_KEY_SENDER_USER_OID, 		message.getSdrUsercodeOid());
				
				MbrUser user = HibernateUtil.getSession().get(MbrUser.class, message.getSdrUsercodeOid());
				
				spout.put(PARAM_KEY_SENDER_USER, 			user.getMbrUsercode());
				spout.put(PARAM_KEY_MSG_FUNCTION_OID, 		message.getMsgFunctionOid());
				spout.put(PARAM_KEY_MSG_CHANNEL, 			message.getMsgChannel());
				spout.put(PARAM_KEY_SENDER_MEMBER_OID, 		message.getSdrMbrIdOid());
				
				Member member = CacheHelper.getCacheByOid(message.getSdrMbrIdOid(), Member.class);
				
				spout.put(PARAM_KEY_SENDER_MEMBER, 			member.getMbrId());
				
				if (spin.existsKey(PARAM_KEY_WITH_MESSAGE_XML)) {
					spout.put(PARAM_KEY_SIGN, 				HibernateUtil.clobToString(message.getSignature()));
					spout.put(PARAM_KEY_XML, 				HibernateUtil.clobToString(message.getMsgLob()));
				}
				
				String creationTime = new MKKDateTime(false).toTimeString();
				spout.put(PARAM_KEY_CREATION_TIME, 			creationTime);
				
				HibernateUtil.evict(message);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MKKCertificate getMkkCertificateByUserCode(String userCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select cert                                                      ");
			queryBuilder.append("   from MbrUser user, MKKCertificate cert, MbrUserCertificate muc ");
			queryBuilder.append("  where muc.mbrUser.objid = user.objid                            ");
			queryBuilder.append("    and cert.objid = muc.certificate.objid                        ");
			queryBuilder.append("    and user.mbrUsercode = :userCode                              ");
			queryBuilder.append("    and muc.certificateStatus='Y'                                 ");
			
			Query<MKKCertificate> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_USER_CODE, userCode);
			
			List<MKKCertificate> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * <b>Servis adi:	</b>ACCESS_CONTROL_GET_INV_HESAP_DURUM_REGNO<br>
	 * <b>Amac: 		</b>Yatırımcı HESAP DURUM bilgilerini geri döner.<br>
	 * <b>Spect:		</b>-<br>
	 * <b>Input: 		</b>REG_NO<br>
	 * <b>Output:		</b>
	 * 
	 * @param	spin girdi parametrelerini tutan SP nesnesi
	 * @return	spout çikti parametrelerini tutan SP nesnesi
	 * @throws	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_INV_HESAP_DURUM_REGNO)
	public SP getInvHesapDurumRegNoList(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select distinct invHesapDurum.invOid,   invHesapDurum.regNo,        invHesapDurum.firstName, invHesapDurum.lastName,   ");
			queryBuilder.append("                   invHesapDurum.title,    invHesapDurum.address1,     invHesapDurum.address2,  invHesapDurum.address3,   ");
			queryBuilder.append("                   invHesapDurum.ward,     invHesapDurum.postalCode,   invHesapDurum.cityDesc,  invHesapDurum.countyDesc, ");
			queryBuilder.append("                   invHesapDurum.district, invHesapDurum.postalBarcode                                                    ");
			queryBuilder.append("              from InvHesapDurum as invHesapDurum                                                                         ");
			queryBuilder.append("             where invHesapDurum.printStat='H'                                                                            ");
			queryBuilder.append("          order by invHesapDurum.cityDesc, invHesapDurum.countyDesc,   invHesapDurum.district,  invHesapDurum.regNo      ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setMaxResults(1000);
			
			List<Object[]> list = query.list();

			SP spout = new SP();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_OID,    Tools.defaultEmptyIfNull(row[0]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_NO,     Tools.defaultEmptyIfNull(row[1]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_FIRST_NAME,     Tools.defaultEmptyIfNull(row[2]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_LAST_NAME,      Tools.defaultEmptyIfNull(row[3]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_TITLE,          Tools.defaultEmptyIfNull(row[4]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADDRESS1,       Tools.defaultEmptyIfNull(row[5]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADDRESS2,       Tools.defaultEmptyIfNull(row[6]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADDRESS3,       Tools.defaultEmptyIfNull(row[7]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_WARD,           Tools.defaultEmptyIfNull(row[8]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_POSTAL_CODE,    Tools.defaultEmptyIfNull(row[9]) );
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_CITY_DESC,      Tools.defaultEmptyIfNull(row[10]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COUNTY_DESC,    Tools.defaultEmptyIfNull(row[11]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_DISTRICT,       Tools.defaultEmptyIfNull(row[12]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_POSTAL_BARCODE, Tools.defaultEmptyIfNull(row[13]));
			}
			
			return spout;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * <b>Servis adi:	</b>ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER <br>
	 * <b>Amac: 		</b>Belirtilen üyede kullanıcı yetkisinin olup olmadığı bilgisini döner.<br>
	 * <b>Spect: 		</b>-<br>
	 * <b>Input: 		</b>USER_CODE, MBR_ID <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>HAS_AUTH
	 * </ul>
	 * 
	 * @param	spin girdi parametrelerini tutan SP nesnesi
	 * @return	spout çikti parametrelerini tutan SP nesnesi
	 * @throws	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_ASK_PRIVALAGE_AT_MEMBER)
	public SP isUserHasPrivilageAtMember(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			if (spin.existsKey(PARAM_KEY_USER_CODE) && spin.existsKey(PARAM_KEY_MBR_ID)) {
				Session session = HibernateUtil.getSession();

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("  select auth                                                                      ");
				queryBuilder.append("    from MbrUserAuth as auth, Member as mbr , MsgFunction msg, MsgType type        ");
				queryBuilder.append("   where auth.mbrUser.mbrUsercode =:mbrUsercode                                    ");
				queryBuilder.append("     and mbr.objid = auth.memberIdOid                                              ");
				queryBuilder.append("     and mbr.mbrId like :mbrCode                                                   ");
				queryBuilder.append("     and msg.objid=auth.msgFunction.objid                                          ");
				queryBuilder.append("     and type.objid=auth.msgFunction.msgType.objid                                 ");

				if (spin.existsKey(PARAM_KEY_MSG_TYPE))
					queryBuilder.append(" and type.msgType like :msgType                                                ");

				if (spin.existsKey(PARAM_KEY_MSG_FUNCTION))
					queryBuilder.append(" and msg.msgFunction like :msgFunction                                         ");

				queryBuilder.append("order by mbr.mbrId, auth.msgFunction.msgType.msgType, auth.msgFunction.msgFunction ");

				Query<MbrUserAuth> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_MBR_USERCODE, spin.getAsString(PARAM_KEY_USER_CODE));
				query.setParameter(QUERY_PARAM_MBR_CODE, spin.getAsString(PARAM_KEY_MBR_ID));
				
				if (spin.existsKey(PARAM_KEY_MSG_TYPE))
					query.setParameter(QUERY_PARAM_MSG_TYPE, spin.getAsString(PARAM_KEY_MSG_TYPE));
				
				if (spin.existsKey(PARAM_KEY_MSG_FUNCTION))
					query.setParameter(QUERY_PARAM_MSG_FUNCTION, spin.getAsString(PARAM_KEY_MSG_FUNCTION));
								
				spout.put(PARAM_KEY_HAS_AUTH, !query.list().isEmpty());

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi:	</b>ACCESS_CONTROL_GET_DEFINED_MSG_FUNC <br>
	 * <b>Amac: 		</b>Mesaj İşlev Kodu yada Mesaj İşlev Oid'sine göre MSG_FUNCTIONS listesinden ilgili kaydı getirir. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>MSG_FUNC_CODE yada MSG_FUNC_OID yada MSG_TYPE_OID <br>
	 * <b>Output:		</b>(MSG_FUNC_OID, MSG_FUNC_CODE) yada (MSG_FUNC_OID, MSG_FUNC_CODE, MSG_TYPE_OID, MSG_DESC,MSG_TYPE) yada (MSG_FUNC_LIST) <br>
	 * 
	 * @param	spin girdi parametrelerini tutan SP nesnesi
	 * @return	spout çikti parametrelerini tutan SP nesnesi
	 * @throws	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC)
	public SP getDefinedMsgFunc(SP spin) throws KSPException {
		return new MsgFunctionUtil().getMsgFunction(spin);
	}

	/**
	 * <b>Servis adi:	</b>ACCESS_CONTROL_GET_DEFINED_MSG_FUNC_FROM_DB <br>
	 * <b>Amac: 		</b>Mesaj İşlev Kodu yada Mesaj İşlev Oid'sine göre MSG_FUNCTIONS listesinden ilgili kaydı getirir. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>MSG_FUNC_CODE yada MSG_FUNC_OID yada MSG_TYPE_OID <br>
	 * <b>Output:		</b>(MSG_FUNC_OID, MSG_FUNC_CODE) yada (MSG_FUNC_OID, MSG_FUNC_CODE, MSG_TYPE_OID, MSG_DESC,MSG_TYPE) yada (MSG_FUNC_LIST) <br>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC_FROM_DB)
	public SP getDefinedMsgFuncFromDB(SP spin) throws KSPException {
		
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("       select mf                                     ");
			queryBuilder.append("         from MsgFunction as mf                      ");
			queryBuilder.append("        where 1=1                                    ");

			if(spin.existsAndNotEmpty(PARAM_KEY_MSG_TYPE_OID))
				queryBuilder.append("      and mf.msgType.objid       = :msgTypeOid   ");
			
			if(spin.existsAndNotEmpty(PARAM_KEY_MSG_TYPE_CODE))
				queryBuilder.append("      and mf.msgType.msgType     = :msgType      ");
			
			if(spin.existsAndNotEmpty(PARAM_KEY_MSG_TYPE_DESC))
				queryBuilder.append("      and mf.msgType.msgTypeDesc = :msgTypeDesc  ");
			
			if(spin.existsAndNotEmpty(PARAM_KEY_MSG_FUNC))
				queryBuilder.append("      and mf.msgFunction         = :msgFunction  ");
			
			if(spin.existsAndNotEmpty(PARAM_KEY_PRIORITY))
				queryBuilder.append("      and mf.priority            = :priority     ");	
			
			if(spin.existsAndNotEmpty(PARAM_KEY_MSG_FUNC_DESC))
				queryBuilder.append("      and mf.functionDesc        = :functionDesc ");
			
			if(spin.existsAndNotEmpty(PARAM_KEY_ISLEM_QUEUE))
				queryBuilder.append("      and mf.queueName           = :queueName    ");
			
			if(spin.existsAndNotEmpty(PARAM_KEY_PROCESS_TYPE))
				queryBuilder.append("      and mf.processType         = :processType  ");
			
			if(spin.existsAndNotEmpty(PARAM_KEY_ORDER_BY)) {
				queryBuilder.append(" order by                                        ");
				queryBuilder.append(spin.getAsString(PARAM_KEY_ORDER_BY)               );			
			}			

			Query<MsgFunction> query = session.createQuery(queryBuilder.toString());

			if (spin.existsAndNotEmpty(PARAM_KEY_MSG_TYPE_OID)) 
				query.setParameter(QUERY_PARAM_MSG_TYPE_OID, 	spin.getAsString(PARAM_KEY_MSG_TYPE_OID));
			
			if (spin.existsAndNotEmpty(PARAM_KEY_MSG_TYPE_CODE))
				query.setParameter(QUERY_PARAM_MSG_TYPE, 		spin.getAsString(PARAM_KEY_MSG_TYPE_CODE));
			
			if (spin.existsAndNotEmpty(PARAM_KEY_MSG_TYPE_DESC))
				query.setParameter(QUERY_PARAM_MSG_TYPE_DESC, 	spin.getAsString(PARAM_KEY_MSG_TYPE_DESC));
			
			if (spin.existsAndNotEmpty(PARAM_KEY_MSG_FUNC))
				query.setParameter(QUERY_PARAM_MSG_FUNCTION, 	spin.getAsString(PARAM_KEY_MSG_FUNC));
			
			if (spin.existsAndNotEmpty(PARAM_KEY_MSG_FUNC_DESC))
				query.setParameter(QUERY_PARAM_FUNCTION_DESC, 	spin.getAsString(PARAM_KEY_MSG_FUNC_DESC));
			
			if (spin.existsAndNotEmpty(PARAM_KEY_PRIORITY))
				query.setParameter(QUERY_PARAM_PRIORITY, 		spin.getAsString(PARAM_KEY_PRIORITY));
			
			if (spin.existsAndNotEmpty(PARAM_KEY_ISLEM_QUEUE))
				query.setParameter(QUERY_PARAM_QUEUE_NAME, 		spin.getAsString(PARAM_KEY_ISLEM_QUEUE));
			
			if (spin.existsAndNotEmpty(PARAM_KEY_PROCESS_TYPE))
				query.setParameter(QUERY_PARAM_PROCESS_TYPE, 	spin.getAsString(PARAM_KEY_PROCESS_TYPE));
			
			List<MsgFunction> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				MsgFunction msgFunc = list.get(i);
				
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MSG_FUNC_OID, 	msgFunc.getObjid());
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MSG_FUNC_CODE, 	msgFunc.getMsgFunction());
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MSG_FUNC_DESC, 	msgFunc.getFunctionDesc());
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MSG_TYPE_CODE, 	msgFunc.getMsgType().getMsgType());
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_PRIORITY, 		msgFunc.getPriority());
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_ISLEM_QUEUE, 	msgFunc.getQueueName());
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_PROCESS_TYPE, 	msgFunc.getProcessType());
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MERNIS, 		msgFunc.getMernisQueryAllowed() != null && msgFunc.getMernisQueryAllowed().equals(AccessControlConstants.YES_FLAG) ? "1" : "0");
				spout.put(PARAM_KEY_MSG_FUNC_LIST, i, PARAM_KEY_MALIYE, 		msgFunc.getMaliyeQueryAllowed() != null && msgFunc.getMaliyeQueryAllowed().equals(AccessControlConstants.YES_FLAG) ? "1" : "0");
				
				HibernateUtil.evict(msgFunc);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_MSG_OID_BY_REF <br>
	 * <b>Amac: 		</b>Gönderen Üyesi ve Referansı gönderilen mesajla ilgili bilgiler döner. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>SENDER_MBR_ID, REFERENCE <br>
	 * <b>Output:		</b> MESSAGE_ID_OID, MESSAGE_ID, MSG_FUNCTION_OID, JMS_MESSAGE_ID, SENDER_TYPE, MSG_RECORD_FLAG <br>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_MSG_OID_BY_REF)
	public SP getByReference(SP spin) throws KSPException {

		SP spout = new SP();
		try {
			String senderMemberId  = spin.getAsString(PARAM_KEY_SENDER_MBR_ID);
			String senderReference = spin.getAsString(PARAM_KEY_REFERENCE);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select message                                   ");
			queryBuilder.append("   from Message message, Member mem               ");
			queryBuilder.append("  where message.sdrMbIdOid = mem.objid            ");
			queryBuilder.append("    and message.senderReference =:senderReference ");
			queryBuilder.append("    and mem.mbrId =:mbrId                         ");

			Session session = HibernateUtil.getSession();
			Query<Message> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID, 				senderMemberId);
			query.setParameter(QUERY_PARAM_SENDER_REFERENCE, 	senderReference);

			List<Message> list = query.list();
			if (!list.isEmpty()) {
				Message mes = list.get(0);
				
				spout.put(PARAM_KEY_MESSAGE_ID_OID,			mes.getObjid());
				spout.put(PARAM_KEY_MESSAGE_ID, 			mes.getMessageId());
				spout.put(PARAM_KEY_MSG_FUNCTION_OID, 		mes.getMsgFunctionOid());
				spout.put(PARAM_KEY_JMS_MESSAGE_ID, 		mes.getJmsMessageId());

				MbrUser user = session.get(MbrUser.class, 	mes.getSdrUsercodeOid());
				spout.put(PARAM_KEY_SENDER_TYPE, 			user.getMbrUserType().getUserMbrType());
				spout.put(PARAM_KEY_MSG_RECORD_FLAG, 		mes.getMessageFlag());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GENERATE_BARCODE)
	public SP generateBarcode(SP spin) throws KSPException {
		SP spout = new SP();
		spout.put(PARAM_KEY_BARCODE, generateBarcode(spin.getAsString(PARAM_KEY_SEQUENCE)));
		return spout;
	}

	/**
	 * PTT13 standartalarında barcode üretilir.
	 * 
	 * @return
	 * @throws KSPException
	 * @throws NoSuchAlgorithmException
	 */
	public static String generateBarcode(String sequence) throws KSPException {
		String barcode = "";
		int index = 0;
		
		StringBuilder strBuilder = new StringBuilder();
		strBuilder.append(sequence);
		
		try {
			index = sequence.length();
			
			while (index < 7) {
				strBuilder.append("0" + sequence);
				index++;
			}
			
			strBuilder.append("26053" + sequence);
			barcode = strBuilder.toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return barcode;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_MAIN_USERLIST <br>
	 * <b>Amac: 		</b>Ana kullanıcı listesini geri döner. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>MBR_CODE(ops), <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li				>USER_CODE,OBJID,USER_NAME
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_MAIN_USERLIST)
	public SP getMainUserList(SP spin) throws KSPException {
		SP spout = new SP();

		String uyeKodu = spin.getAsStringNotFound(PARAM_KEY_MBR_CODE);
		try {
			Session session = HibernateUtil.getSession();

			String mbrIdOid = "";
			String mbrClass = "";
			
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			temp.put(PARAM_KEY_MEMBER_ID, uyeKodu);
			temp = ServiceExecuter.execute(temp);
			
			if (!temp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.U001_errorCode, SENDER_MEMBER_CODE_MUST_BE_DEFINED, new String[] { uyeKodu });
			else
				mbrIdOid = temp.getAsString(PARAM_KEY_MBR_OID);

			if (temp.existsKey(PARAM_KEY_MBR_CLASS_CODE))
				mbrClass = temp.getAsString(PARAM_KEY_MBR_CLASS_CODE);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select user                                       ");
			queryBuilder.append("    from MbrUser user                               ");
			queryBuilder.append("   where user.mbrIdOid = :mbrIdOid                  ");

			if (!"".equals(mbrClass))
				queryBuilder.append(" and user.mbrUserType.userMbrType =:mkkUserType ");

			Query<MbrUser> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			if (!"".equals(mbrClass)) {
				if (mbrClass.equals(KSPConstants.ARACI_KURULUS))
					query.setParameter(QUERY_PARAM_MKK_USER_TYPE, KSPConstants.ARACI_KURULUS_ANA_YETKILISI);
				
				if (mbrClass.equals(KSPConstants.IHRACCI))
					query.setParameter(QUERY_PARAM_MKK_USER_TYPE, KSPConstants.IHRACCI_ANA_YETKILISI);
			}

			List<MbrUser> list = query.list();
			if (!list.isEmpty()) {
				String firstName = "";
				String lastName = "";
				MbrUser user;
				
				for (int i = 0; i < list.size(); i++) {
					user = list.get(i);
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_USER_CODE, 	user.getMbrUsercode());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, 		user.getObjid());
					
					if (user.getFirstName() != null)
						firstName = user.getFirstName();
					
					if (user.getLastName() != null)
						lastName = user.getLastName();
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_USER_NAME, 	firstName + " " + lastName);
					HibernateUtil.evict(user);
				}
				return spout;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT <br>
	 * <b>Amac: 		</b>Oid'si verilen mesajın orderCount bilgisini günceller. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>MESSAGE_OID, ORDER_COUNT
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT)
	public SP updateMessageOrderCount(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Message message = session.get(Message.class, spin.getAsString(PARAM_KEY_MESSAGE_OID));
			
			if (message != null) {
				message.setOrderCount(spin.getAsString(PARAM_KEY_ORDER_COUNT));
				session.update(message);
				session.flush();
			}
			else
				MkkLogger.log(MkkLevel.WARN, "updateMessageOrderCount : Message is null for >> " + spin.getAsString(PARAM_KEY_MESSAGE_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_DEFINED_MSG_TYPE <br>
	 * <b>Amac: 		</b>Mesaj Tip Kodu yada Mesaj Tip Oid'sine göre MSG_TYPES tablosundan ilgili kaydı getirir. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>MSG_TYPE yada MSG_TYPE_OID <br>
	 * <b>Output:		</b>MSG_TYPE, MSG_TYPE_OID <br>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_TYPE)
	public SP getDefinedMsgType(SP spIn) throws KSPException {
		SP spout = new SP();
		MsgType msgType = null;
		
		if (spIn.existsKey(PARAM_KEY_MSG_TYPE_OID)) 
			msgType = CacheHelper.getCacheByOid(spIn.getAsString(PARAM_KEY_MSG_TYPE_OID), MsgType.class);
		else if (spIn.existsKey(PARAM_KEY_MSG_TYPE)) 
			msgType = new MsgTypeModel().findByMsgType(spIn.getAsString(PARAM_KEY_MSG_TYPE));
		
		if (msgType != null) {
			spout.put(PARAM_KEY_MSG_TYPE_OID, msgType.getObjid());
			spout.put(PARAM_KEY_MSG_TYPE, msgType.getMsgType());
			spout.put(PARAM_KEY_MSG_TYPE_DESC, msgType.getMsgTypeDesc());
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_UPDATE_INV_ACCOUNT_STAT_AS_UNPRINTED <br>
	 * <b>Amac: 		</b>Yatırımcı hesap durumunu basılmadı olarak günceller. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>REG_NO_ID_OID,POSTAL_BARCODE,PRINT_DATE <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>				-
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_INV_ACCOUNT_STAT_AS_UNPRINTED)
	public SP updateInvHesapDurumAsUnPrinted(SP spin) throws KSPException {
		InvHesapDurum invHesapDurum = null;
		SP spout = new SP();
		
		try {
			String regNoOid = spin.getAsString(PARAM_KEY_REG_NO_ID_OID);
			String postalBarcode = spin.getAsString(PARAM_KEY_POSTAL_BARCODE);
			String printDate = spin.getAsString(PARAM_KEY_PRINT_DATE);

			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select inv                                          "); 
			queryBuilder.append("   from InvHesapDurum as inv                         "); 
			queryBuilder.append("  where inv.invOid=:regNoOid                         "); 
			queryBuilder.append("    and inv.postalBarcode=:postalBarcode             "); 
			queryBuilder.append("    and inv.printDate=to_date(:printDate,'yyyymmdd') "); 
			queryBuilder.append("    and inv.printStat='E'                            "); 
			
			Query<InvHesapDurum> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REG_NO_OID, regNoOid);
			query.setParameter(QUERY_PARAM_POSTAL_BARCODE, postalBarcode);
			query.setParameter(QUERY_PARAM_PRINT_DATE, printDate);

			List<InvHesapDurum> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				invHesapDurum = list.get(i);
				invHesapDurum.setPrintStat("H");
				invHesapDurum.setSendStat("H");
				EntityUtil.saveOrUpdateEntity(invHesapDurum);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_UPDATE_INV_HESAP_DURUM <br>
	 * <b>Amac: 		</b>Yatırımcı hesap durum bilgisini günceller. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>INV_REG_NO,POSTAL_BARCODE(ops) <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_INV_HESAP_DURUM)
	public SP updateInvHesapDurum(SP spin) throws KSPException {
		InvHesapDurum invHesapDurum = null;
		SP spout = new SP();
		
		try {
			String postalBarcode = spin.existsKey(PARAM_KEY_POSTAL_BARCODE) ? spin.getAsString(PARAM_KEY_POSTAL_BARCODE) : "";
			String regNo = spin.getAsString(PARAM_KEY_INV_REG_NO);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select inv                  "); 
			queryBuilder.append("  from InvHesapDurum as inv  "); 
			queryBuilder.append("  where inv.regNo=:regNo     "); 
			queryBuilder.append("    and inv.printStat='H'    "); 

			Session session = HibernateUtil.getSession();
			Query<InvHesapDurum> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REQ_NO, regNo);

			List<InvHesapDurum> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				invHesapDurum = list.get(i);
				invHesapDurum.setPrintStat("E");
				invHesapDurum.setPrintDate(new MKKDateTime(true).toDateString());
				invHesapDurum.setSendStat("E");
				invHesapDurum.setSendDate(new MKKDateTime(true).toDateString());
				invHesapDurum.setPostalBarcode(postalBarcode);
				EntityUtil.saveOrUpdateEntity(invHesapDurum);
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}	

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_ASK_FOR_PRIVILAGE <br>
	 * <b>Amac: 		</b>Kullanıcı yetki bilgisini döner. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>(USER_CODE, MBR_ID_OID, MSG_TYPE, MSG_PURPOSE) veya (USER_CODE, MBR_ID, MSG_TYPE, MSG_PURPOSE) <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>				AUTH_ID_OID
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE)
	public static SP isUserHasEnoughPrivilage(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			String userOID = null;
			String userCode = null;
			String mbrOID = "";

			if (spin.existsKey(PARAM_KEY_USER_CODE_OID))
				userOID = spin.getAsString(PARAM_KEY_USER_CODE_OID);
			else if (spin.existsKey(PARAM_KEY_USER_CODE))
				userCode = spin.getAsString(PARAM_KEY_USER_CODE);
			
			if (spin.existsKey(PARAM_KEY_MBR_ID_OID))
				mbrOID = spin.getAsString(PARAM_KEY_MBR_ID_OID);
			else if (spin.existsKey(PARAM_KEY_MBR_ID)) {
				Member member = new MemberModel().findByMbrId(spin.getAsString(PARAM_KEY_MBR_ID));
				mbrOID = member.getObjid();
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select mb.objid                                   ");
			queryBuilder.append("    from MbrUserAuth as mb                          ");
			queryBuilder.append("   where mb.memberIdOid =:mbrIdOid                  ");
			queryBuilder.append("     and mb.msgFunction.msgType.msgType =:msgType   ");
			queryBuilder.append("     and mb.msgFunction.msgFunction =:msgFunction   ");

			if (StringUtils.isNotEmpty(userOID))
				queryBuilder.append(" and mb.mbrUser.objid =:mbrUserCodeOid          ");
			else if (!StringUtils.isEmpty(userCode))
				queryBuilder.append(" and mb.mbrUser.mbrUsercode =:mbrUsercode       ");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, 		mbrOID);
			query.setParameter(QUERY_PARAM_MSG_TYPE, 		spin.getAsStringNotFound(PARAM_KEY_MSG_TYPE));
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, 	spin.getAsString(PARAM_KEY_MSG_PURPOSE));

			if (StringUtils.isNotEmpty(userOID))
				query.setParameter(QUERY_PARAM_MBR_USER_CODE_OID, userOID);
			else if (StringUtils.isNotEmpty(userCode))
				query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);

			List<String> list = query.list();
			if (!list.isEmpty()) {
				spout.put(PARAM_KEY_AUTH_ID_OID, list.get(0));
				return spout;
			}
			else {
				String senderOid = "";
				if(userCode != null)
					senderOid = userCode;
				else if(userOID != null)
					senderOid = userOID;
				
				String senderMemberOid = "";
				if(spin.existsKey(PARAM_KEY_MBR_ID))
					senderMemberOid = spin.getAsString(PARAM_KEY_MBR_ID);
				else if(spin.existsKey(PARAM_KEY_MBR_ID_OID))
					senderMemberOid = spin.getAsString(PARAM_KEY_MBR_ID_OID);
				
				String warning = String.format("ACCESS_CONTROL_ASK_FOR_PRIVILAGE MY04: SENDER_OID [ %s ] SENDER_MEMBER_OID [ %s ] TYPE [ %s ] PURPOSE [ %s]", 
						senderOid, senderMemberOid, spin.getAsString(PARAM_KEY_MSG_TYPE), spin.getAsString(PARAM_KEY_MSG_PURPOSE));

				MkkLogger.log(MkkLevel.WARN, warning);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_IS_COUNTRY_USED <br>
	 * <b>Amac: 		</b>Gönderilen ülke kodu oid'sinin MBR_USERS tablosunda kullanıp kullanılmadığı bilgisini döner <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>COUNTRY_CODE_OID <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>					COUNTRY_USED
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_IS_COUNTRY_USED)
	public SP isCountryUsed(SP spin) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MbrUser> query = session.createQuery("select mbrUser from MbrUser mbrUser where mbrUser.countryCodeOid =:countryCodeOid ");
			query.setParameter(QUERY_PARAM_COUNTRY_CODE_OID, spin.getAsString(PARAM_KEY_COUNTRY_CODE_OID));
			query.setMaxResults(1);
			
			spOut.put(PARAM_KEY_COUNTRY_USED, !query.list().isEmpty());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_DEFINED_USER<br>
	 * <b>Amac: 		</b>Genel kullanıcı bilgilerini dondurur.<br>
	 * <b>Spect: 		</b>-<br>
	 * <b>Input: 		</b>USER_CODE veya USER_OID<br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>					USER_OID, MBR_ID_OID, USER_TYPE, TEL,MOBILE, EMAIL, USERCODE, OP_STAT
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER, isCacheable = false, cacheParamKey = PARAM_KEY_USER_CODE)
	public SP getDefinedUser(SP spin) throws KSPException {
		List<MbrUser> mbrUserList;
		Query<MbrUser> query;
		try {
			Session session = HibernateUtil.getSession();

			if (spin.existsKey(PARAM_KEY_USER_CODE)) {
				query = session.createQuery("select user from MbrUser as user where user.mbrUsercode =:mbrUsercode");
				query.setParameter(QUERY_PARAM_MBR_USERCODE, spin.getAsString(PARAM_KEY_USER_CODE));
				
				mbrUserList = query.list();
				
				return getSpForMbrUser(mbrUserList);
			}
			else if (spin.existsKey(PARAM_KEY_USER_OID)) {
				query = session.createQuery("select user from MbrUser as user where user.objid =:objid");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_USER_OID));
				
				mbrUserList  = query.list();
				
				return getSpForMbrUser(mbrUserList);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_AUTHORIZED_USERLIST <br>
	 * <b>Amac: 		</b>Yetkili kullanıcı listesini geri döner. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>MBR_ID_OID veya MBR_ID veya MSG_FUNCTION_OID veya MSG_FUNCTION <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>					USER_CODE,OBJID
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_AUTHORIZED_USERLIST)
	public SP getAuthorizedUserList(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String mbrIdOid = ""; 
			String msgFuncOid = "";
			
			if (spin.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
				mbrIdOid = spin.getAsString(PARAM_KEY_MBR_ID_OID);
			else if (spin.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				temp.put(PARAM_KEY_MEMBER_ID, spin.getAsString(PARAM_KEY_MBR_ID));
				temp = ServiceExecuter.execute(temp);
				mbrIdOid = temp.getAsString(PARAM_KEY_MBR_OID);
			}
			
			if (spin.existsAndNotBlank(PARAM_KEY_MSG_FUNCTION_OID))
				msgFuncOid = spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID);
			
			if (spin.existsAndNotBlank(PARAM_KEY_MSG_FUNCTION)) {
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				temp.put(PARAM_KEY_MSG_FUNC_CODE, spin.getAsString(PARAM_KEY_MSG_FUNCTION));
				temp = ServiceExecuter.execute(temp);
				msgFuncOid = temp.getAsString(PARAM_KEY_MSG_FUNC_OID);
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select                                                    ");

			if (spin.existsAndNotBlank(PARAM_KEY_MSG_FUNCTION_LIST))
				queryBuilder.append(" distinct                                              ");
			
			queryBuilder.append(" auth.mbrUser                                              ");
			queryBuilder.append("   from MbrUserAuth auth                                   ");
			queryBuilder.append("  where auth.memberIdOid =:memberIdOid                     ");
			queryBuilder.append("    and auth.mbrUser.recordStatus ='A'                     ");
			
			if (!msgFuncOid.equals(""))
				queryBuilder.append("and auth.msgFunction.objid = :msgFunctionOid           ");
			
			if (spin.existsAndNotBlank(PARAM_KEY_MSG_FUNCTION_LIST))
				queryBuilder.append("and auth.msgFunction.msgFunction in (:msgFunctionList) ");

			Query<MbrUser> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MEMBER_ID_OID, mbrIdOid);
			
			if (spin.existsAndNotBlank(PARAM_KEY_MSG_FUNCTION_LIST)) {
				List<String> msgFunctionList = (List<String>) spin.getAsObject(PARAM_KEY_MSG_FUNCTION_LIST);
				query.setParameterList(QUERY_PARAM_MSG_FUNCTION_LIST, msgFunctionList);				
			}
			
			if (!msgFuncOid.equals(""))
				query.setParameter(QUERY_PARAM_MSG_FUNCTION_OID, msgFuncOid);

			List<MbrUser> mbrUserList = query.list();			
			for (int i = 0; i < mbrUserList.size(); i++) {
				MbrUser mu = mbrUserList.get(i);
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_USER_CODE, mu.getMbrUsercode());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, mu.getObjid());
				HibernateUtil.evict(mu);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_INV_BALANCE_LIST <br>
	 * <b>Amac: 		</b>Yatırımcı HESAP DURUM bilgilerini geri döner. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>REG_NO <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_INV_BALANCE_LIST)
	public SP getInvHesapDurumBalanceList(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("    select distinct invHesapDurum.invOid,   invHesapDurum.regNo,       invHesapDurum.mbrId,      ");
			queryBuilder.append("                    invHesapDurum.accNo,    invHesapDurum.isin,        invHesapDurum.addDefCode, ");
			queryBuilder.append("                    invHesapDurum.exchCode, invHesapDurum.groupCode,   invHesapDurum.subAccCode, ");
			queryBuilder.append("                    invHesapDurum.balance,  invHesapDurum.secTypeCode, st.commSecTypeDesc        ");
			queryBuilder.append("      from InvHesapDurum as invHesapDurum, SecType st                                            ");
			queryBuilder.append("     where invHesapDurum.regNo=:regNo                                                            ");
			queryBuilder.append("       and invHesapDurum.printStat='H'                                                           ");
			queryBuilder.append("       and invHesapDurum.isin is not null                                                        ");
			queryBuilder.append("       and invHesapDurum.isin is not null                                                        ");
			queryBuilder.append("       and invHesapDurum.secTypeCode = st.secTypeCode                                            ");
			queryBuilder.append("  order by st.commSecTypeDesc asc, invHesapDurum.mbrId asc,      invHesapDurum.accNo asc,        ");
			queryBuilder.append("           invHesapDurum.isin asc, invHesapDurum.addDefCode asc, invHesapDurum.subAccCode asc    ");
			
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REQ_NO, new BigDecimal(spin.getAsString(PARAM_KEY_INV_REG_NO)));
			List<Object[]> list = query.list();
			
			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_OID,        Tools.defaultEmptyIfNull(row[0] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_NO,         Tools.defaultEmptyIfNull(row[1] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID,             Tools.defaultEmptyIfNull(row[2] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO,             Tools.defaultEmptyIfNull(row[3] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN,               Tools.defaultEmptyIfNull(row[4] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE,       Tools.defaultEmptyIfNull(row[5] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_EXCH_CODE,          Tools.defaultEmptyIfNull(row[6] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_GROUP_CODE,         Tools.defaultEmptyIfNull(row[7] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_SUB_ACC_CODE,       Tools.defaultEmptyIfNull(row[8] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_BALANCE,            Tools.defaultEmptyIfNull(row[9] ));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_SEC_TYPE_CODE,      Tools.defaultEmptyIfNull(row[10]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_SEC_TYPE_DESC, Tools.defaultEmptyIfNull(row[11]));
			}

			return spout;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_INV_ACCOUNT_LIST <br>
	 * <b>Amac: 		</b>Yatırımcı HESAP DURUM bilgilerini geri döner. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b>REG_NO <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_INV_ACCOUNT_LIST)
	public SP getInvHesapDurumAccountList(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {	
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("    select distinct invHesapDurum.invOid,    invHesapDurum.regNo,      invHesapDurum.mbrId,   invHesapDurum.accNo, ");
			queryBuilder.append("                    invHesapDurum.accOpStat, invHesapDurum.partnerPct, invHesapDurum.jointAcc                      ");
			queryBuilder.append("               from InvHesapDurum as invHesapDurum                                                                 ");
			queryBuilder.append("              where invHesapDurum.regNo=:regNo                                                                     ");
			queryBuilder.append("                and invHesapDurum.printStat='H'                                                                    ");
			queryBuilder.append("           order by invHesapDurum.accOpStat, invHesapDurum.mbrId, invHesapDurum.accNo                              ");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REQ_NO, new BigDecimal(spin.getAsString(PARAM_KEY_INV_REG_NO)));

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] row = list.get(i);
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_OID, Tools.defaultEmptyIfNull(row[0]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_INV_REG_NO,  Tools.defaultEmptyIfNull(row[1]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID,      Tools.defaultEmptyIfNull(row[2]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO,      Tools.defaultEmptyIfNull(row[3]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_STAT,    Tools.defaultEmptyIfNull(row[4]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_PARTNER_PCT, Tools.defaultEmptyIfNull(row[5]));
				spout.put(PARAM_KEY_TABLE, i, PARAM_KEY_JOINT_ACC,   Tools.defaultEmptyIfNull(row[6]));
			}

			return spout;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_USER_CODE_BY_MSG <br>
	 * <b>Amac:			</b>Oid'si gönderilen mesajı gönderen kullanıcı kodunu döner. <br>
	 * <b>Spect: 		</b>-<br>
	 * <b>Input: 		</b>MESSAGE_ID_OID <br>
	 * <b>Output:		</b>USER_CODE <br>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_USER_CODE_BY_MSG)
	public SP getUserCodeByMsgIdOid(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			String messageIdOid = spin.getAsString(PARAM_KEY_MESSAGE_ID_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select user                              ");
			queryBuilder.append("   from Message message,MbrUser user      ");
			queryBuilder.append("  where message.objid=:messageIdOid       ");
			queryBuilder.append("    and message.sdrUsercodeOid=user.objid ");
			
			Query<MbrUser> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MESSAGE_ID_OID, messageIdOid);
			
			List<MbrUser> list = query.list();
			if (!list.isEmpty()) {
				MbrUser mbrUser = list.get(0);
				spout.put(PARAM_KEY_USER_CODE, mbrUser.getMbrUsercode());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_GET_MEMBER_USERLIST <br>
	 * <b>Amac: 		</b>Üye kullanıcı listesini geri döner. <br>
	 * <b>Spect: 		</b>-<br>
	 * <b>Input: 		</b>MBR_CODE(ops),STATUS(ops) <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>				USER_CODE,OBJID,USER_NAME
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_MEMBER_USERLIST)
	public SP getMemberUserList(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			String mbrIdOid = "";
			String uyeKodu = spin.getAsStringNotFound(PARAM_KEY_MBR_CODE);
			
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			temp.put(PARAM_KEY_MEMBER_ID, uyeKodu);
			temp = ServiceExecuter.execute(temp);
			
			if (!temp.existsKey(PARAM_KEY_MBR_OID))
				throw new KSPException(ErrorConstants.U001_errorCode, SENDER_MEMBER_CODE_MUST_BE_DEFINED, new String[] { uyeKodu });
			else
				mbrIdOid = temp.getAsString(PARAM_KEY_MBR_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select user                      ");
			queryBuilder.append("    from MbrUser user              ");
			queryBuilder.append("   where user.mbrIdOid = :mbrIdOid ");

			String status = spin.getAsStringNotFound(PARAM_KEY_STATUS);
			if (StringUtils.isNotEmpty(status))
				queryBuilder.append(" and user.opStat=:opStat       ");
			
			Session session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			if (StringUtils.isNotEmpty(status))
				query.setParameter(QUERY_PARAM_OP_STAT, status);
			
			List<MbrUser> list = query.list();
			if (!list.isEmpty()) {
				
				String firstName = "";
				String lastName = "";
				
				for (int i = 0; i < list.size(); i++) {
					MbrUser user = list.get(i);
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_USER_CODE, user.getMbrUsercode());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, user.getObjid());
					
					if (user.getFirstName() != null)
						firstName = user.getFirstName();
					
					if (user.getLastName() != null)
						lastName = user.getLastName();
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_USER_NAME, firstName + " " + lastName);
					
					HibernateUtil.evict(user);
				}
				return spout;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_DELETE_MEMBER_AUTHORITIES <br>
	 * <b>Amac: 		</b>A uyesi adına islem yapma yetkisine sahip B uyesinin kullanicilarinin A uyesi uzerindeki tum yetkilerini silen servis. <br>
	 * <b>Spect: 		</b>- <br>
	 * <b>Input: 		</b> MBR_ID_OID,AUTH_FOR_MBR_ID_OID,SENDER_USER_OID_TU10,SENDER_USER_OID_TU12, ENTERANCE_DATE,APP_DATE <br>
	 * <b>Output:		</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DELETE_MEMBER_AUTHORITIES)
	public SP deleteMbrAuthList(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			String mbrIdOid 			= spin.getAsString(PARAM_KEY_MBR_ID_OID);
			String authMbrIdOid 		= spin.getAsString(PARAM_KEY_AUTH_FOR_MBR_ID_OID);
			String senderTU10UserOid 	= spin.getAsString(PARAM_KEY_SENDER_USER_OID_TU10);
			String senderTU12UserOid 	= spin.getAsString(PARAM_KEY_SENDER_USER_OID_TU12);
			String enteranceDate 		= spin.getAsString(PARAM_KEY_ENTERANCE_DATE);

			Query<MbrUserAuth> query = session.createQuery("select mua from MbrUserAuth mua where mua.mbrUser.mbrIdOid =:authMbrIdOid and mua.memberIdOid =:mbrIdOid");
			
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_AUTH_MBR_ID_OID, authMbrIdOid);
			
			List<MbrUserAuth> mbrUserAuthList = query.list();
			
			if(!mbrUserAuthList.isEmpty()) {
				for (int i = 0; i < mbrUserAuthList.size(); i++) {
					MbrUserAuth userAuth = mbrUserAuthList.get(i);
					userAuth.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(userAuth);

					MbrUserAuthEntries userAuthEntry = new MbrUserAuthEntries();
					userAuthEntry.setMbrUserCodeOid(userAuth.getMbrUser().getObjid());
					userAuthEntry.setAuthMbrIdOid(mbrIdOid);
					userAuthEntry.setOpType(AccessControlConstants.OP_CANCEL);
			
					MbrUser mu = session.get(MbrUser.class, senderTU10UserOid);
					
					userAuthEntry.setEntMbrUserCode(mu);
					userAuthEntry.setEntranceDate(enteranceDate);
					userAuthEntry.setAppMbrUserCodeOid(senderTU12UserOid);
					userAuthEntry.setApprovalDate(new MKKDateTime(true).toDateString());
					userAuthEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
					userAuthEntry.setGrantEntryOid(userAuth.getObjid());
					userAuthEntry.setEndUserAuthDate(userAuth.getEndUserAuthDate());
					userAuthEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);
					userAuthEntry.setMsgFunctionOid(userAuth.getMsgFunction());
					
					EntityUtil.saveOrUpdateEntity(userAuthEntry);
				}
				
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: 	</b>ACCESS_CONTROL_UPDATE_MESSAGE <br>
	 * <b>Amac: 		</b>Mesaj ID yada Oid'si gönderilen mesajla ilgili hata kodu alanını günceller. <br>
	 * <b>Spect: 		</b>-<br>
	 * <b>Input: 		</b>(MESSAGE_ID) veya (MESSAGE_OID) <br>
	 * <b>Output:		</b>
	 * 
	 * @param 	spin girdi parametrelerini tutan SP nesnesi
	 * @return 	spout çikti parametrelerini tutan SP nesnesi
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE)
	public SP updateMessageById(SP spin) throws KSPException {
		SP spout = new SP();
		try {

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select msg                       ");
			queryBuilder.append("   from Message msg                 ");
			queryBuilder.append("   where msg.recordStatus = 'A'     ");

			if (spin.existsKey(PARAM_KEY_MESSAGE_ID))
				queryBuilder.append(" and msg.messageId =:messageId  ");
			else if (spin.existsKey(PARAM_KEY_MESSAGE_OID))
				queryBuilder.append(" and msg.objid =:objid          ");

			Session session = HibernateUtil.getSession();
			Query<Message> query = session.createQuery(queryBuilder.toString());
			
			if (spin.existsKey(PARAM_KEY_MESSAGE_ID))
				query.setParameter(QUERY_PARAM_MESSAGE_ID, spin.getAsString(PARAM_KEY_MESSAGE_ID));
			else if (spin.existsKey(PARAM_KEY_MESSAGE_OID))
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_MESSAGE_OID));

			query.setMaxResults(1);
			
			List<Message> messageList = query.list();
			
			if(!messageList.isEmpty()) {
				
				Message message = messageList.get(0);
				message.setErrorCodeOid(spin.getAsString(PARAM_KEY_ERROR_CODE_OID));

				if (spin.existsAndNotBlank(PARAM_KEY_RETURN_MESSAGE))
					message.setReturnMessage(spin.getAsString(PARAM_KEY_RETURN_MESSAGE));

				session.update(message);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param 	userType
	 * @param 	merniss
	 * @param 	hasError
	 * @throws 	KSPException
	 */
	public static void checkUserBannedControl(String userType, String mernis, boolean hasError) throws KSPException {

		try {
			boolean isBanned = false;
			String tmpUserType = userType;
			
			if ((tmpUserType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI) || tmpUserType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI)
					|| tmpUserType.equals(KSPConstants.IHRACCI_ANA_YETKILISI) || tmpUserType.equals(KSPConstants.IHRACCI_KULLANICISI)) 
						&& isUserBanned(mernis)) {
					isBanned = true;
			}

			if (isBanned)
				throw new KSPException(ErrorConstants.IY015_errorCode, "Kullanıcı MKK Yasaklı Listesinde Yer Almaktadır.!");
			else {
				if (hasError)
					throw new KSPException(ErrorConstants.IY016_errorCode, "Kullanıcı tanımlama için uygun statüdedir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/** CALL EDİLEN MKS SERVİSLER */

	/**
	 * @param 	spIn
	 * @param 	type
	 * @param 	purpose
	 * @return
	 * @throws 	KSPException
	 */
	public static SP createMessage(SP spIn, String type, String purpose) throws KSPException {
		try {
			SP messageSP = new SP();
			messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			messageSP.putAll(spIn, new String[] { KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, KSPConstants.MESSAGE_PARAM_SENDER_USER });
			messageSP.put(PARAM_KEY_RECEIVER, KSPConstants.MKK_CODE);
			messageSP.put(PARAM_KEY_PREPARATION_DATE, new MKKDateTime(true).toDateString());
			messageSP.put(PARAM_KEY_RECEIVED_DATE, new MKKDateTime(true).toDateString());
			messageSP.put(PARAM_KEY_VERSION, KSPConstants.VERSION);
			messageSP.put(PARAM_KEY_SENDER_REFERENCE, "");
			messageSP.put(PARAM_KEY_PURPOSE, purpose);
			messageSP.put(PARAM_KEY_TYPE, type);

			if (spIn.existsAndNotBlank(PARAM_KEY_CORE_RC)) {
				messageSP.put(PARAM_KEY_XML, spIn.get(PARAM_KEY_CORE_RC).toString());
				messageSP.put(PARAM_KEY_SIGN, spIn.get(PARAM_KEY_CORE_SIGN).toString());
			}
			else {
				messageSP.put(PARAM_KEY_XML, NO_SMARTCARD_IS_PRESENT);
				messageSP.put(PARAM_KEY_SIGN, "");
			}

			return ServiceExecuter.execute(messageSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * Bildirim yapma servisini çağırır.
	 * 
	 * @param 	spin
	 * @param 	errorCode
	 * @param 	errorDescription
	 * @throws 	KSPException
	 */
	public static void call_NOTIFICATION(SP spin, String errorCode, String errorDescription) throws KSPException {
		SP spNotification = new SP();
		spNotification.put(PARAM_KEY_TYPE, KSPConstants.YETKI);
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put(PARAM_KEY_ERROR_CODE, errorCode);
		spNotification.put(PARAM_KEY_ERROR_DETAILS, errorDescription);
		if (spin.existsKey(PARAM_KEY_CALL_WITH_SAME_TX))
			ServiceExecuter.execute(spNotification);
		else
			ServiceExecuter.executeInNewTx(spNotification);
	}

	/**
	 * 
	 * @param 	mbrUserUpdateEntries
	 * @param 	mbrUser
	 * @param 	action
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static void mbrUserUpdateLogger(MbrUserUpdateEntries mbrUserUpdateEntries, MbrUser mbrUser, String action) throws KSPException {
		String mbrUFOid = null;
		String objId = null;
		String newValue = null;
		String oldValue = null;

		try {
			Session session = HibernateUtil.getSession();			
			Query<MbrUserFields> query = session.createQuery("select usrFields from MbrUserFields usrFields");
			List<MbrUserFields> list = query.list();

			if (action.equals(PARAM_KEY_NEWUSER)) {
				for (int x = 0; x < list.size(); x++) {
					mbrUFOid = (list.get(x)).getObjid();
					objId = mbrUserUpdateEntries.getObjid();
					newValue = mbrUserUpdateEntries.getByColumnName((list.get(x)).getKeyCode());
					oldValue = "";
					
					if (null == objId)
						objId = "";
					
					if (null == newValue)
						newValue = "";

					if (!(newValue.equals(""))) {
						saveOrUpdateMbrUserUpdateLogs(mbrUFOid, objId, newValue, oldValue);
					}
				}
				session.flush();
			}
			else if (action.equals(PARAM_KEY_UPDATEUSER)) {
				for (int x = 0; x < list.size(); x++) {
					mbrUFOid = (list.get(x)).getObjid();
					objId = mbrUserUpdateEntries.getObjid();
					newValue = mbrUserUpdateEntries.getByColumnName((list.get(x)).getKeyCode());
					oldValue = mbrUser.getByColumnName((list.get(x)).getKeyCode());

					if (null == objId)
						objId = "";
					
					if (null == newValue)
						newValue = "";
					
					if (null == oldValue)
						oldValue = "";

					if (!newValue.equals(oldValue)) {
						saveOrUpdateMbrUserUpdateLogs(mbrUFOid, objId, newValue, oldValue);
					}
				}
				session.flush();
			}
			else if (action.equals(PARAM_KEY_DELETEUSER)) {
				for (int x = 0; x < list.size(); x++) {
					mbrUFOid = (list.get(x)).getObjid();
					objId = mbrUserUpdateEntries.getObjid();
					newValue = "";
					oldValue = mbrUser.getByColumnName((list.get(x)).getKeyCode());

					if (null == objId)
						objId = "";
					
					if (null == oldValue)
						oldValue = "";

					if (!oldValue.equals("")) {
						saveOrUpdateMbrUserUpdateLogs(mbrUFOid, objId, newValue, oldValue);
					}
				}
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * @param 	user
	 * @return	mbrUserCertificateList
	 * @throws 	KSPException
	 */
	public static List<MbrUserCertificate> getActiveMbrUserCertificatesByMbrUser(MbrUser user) throws KSPException {
		List<MbrUserCertificate> mbrUserCertificateList = null;
		try {
			mbrUserCertificateList = getActiveMbrUserCertificatesByMbrUserOid(user.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mbrUserCertificateList;
	}

	/**
	 * @param 	mbrUserCodeOid
	 * @return 	mbrUserCertificateList
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<MbrUserCertificate> getActiveMbrUserCertificatesByMbrUserOid(String mbrUserCodeOid) throws KSPException {
		List<MbrUserCertificate> mbrUserCertificateList = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<MbrUserCertificate> query = session.createQuery("select cert from MbrUserCertificate cert where cert.certificateStatus= 'Y' AND  cert.mbrUser.objid = :mbrUserOid");
			query.setParameter("mbrUserOid", mbrUserCodeOid);
			mbrUserCertificateList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mbrUserCertificateList;
	}

	/**
	 * Verilen mesaj tipine ve kullanıcı tipine göre MSG_USERTYPE_AUTH tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	msgType
	 * @param 	userType
	 * @return 	msgMbrMatrixList
	 */
	@SuppressWarnings("unchecked")
	public static List<MsgMbrMatrix> getMsgMbrMatrixByMsgAnduserType(String msgType, String userType) throws KSPException {
		List<MsgMbrMatrix> msgMbrMatrixList = null;
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select matrix                                       ");
			queryBuilder.append("     from MsgMbrMatrix as matrix                       ");
			queryBuilder.append("    where matrix.msgFunction.msgType.msgType =:msgType ");
			queryBuilder.append("      and matrix.userType =:userType                   ");
			queryBuilder.append("      and matrix.msgFunction.recordStatus = 'A'        ");
			queryBuilder.append(" order by matrix.msgFunction.functionDesc              ");

			Query<MsgMbrMatrix> query = session.createQuery(queryBuilder.toString());			
			query.setParameter(QUERY_PARAM_MSG_TYPE, 	msgType);
			query.setParameter(QUERY_PARAM_USER_TYPE, 	userType);
			msgMbrMatrixList = query.list();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return msgMbrMatrixList;
	}

	/**
	 * Verilen mesaj tipine ve mesaj işlevine göre MSG_USERTYPE_AUTH tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	msgType
	 * @param 	msgFunction
	 * @return 	msgMbrMatrixList
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<MsgMbrMatrix> getMsgMbrMatrix(String msgType, String msgFunction) throws KSPException {
		List<MsgMbrMatrix> msgMbrMatrixList = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select matrix                                      ");
			queryBuilder.append("  from MsgMbrMatrix as matrix                       ");
			queryBuilder.append(" where matrix.msgFunction.msgFunction =:msgFunction ");
			queryBuilder.append("   and matrix.msgFunction.msgType.msgType =:msgType ");
			
			Query<MsgMbrMatrix> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNCTION,	msgFunction);
			query.setParameter(QUERY_PARAM_MSG_TYPE, 		msgType);
			msgMbrMatrixList = query.list();
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return msgMbrMatrixList;
	}

	/**
	 * @param outBag
	 * @param i
	 * @param list
	 */
	public static void prepareUserTypeAuthList(CSBag outBag, int i, List<?> list) {
		HashMap<String, String> userTypeMap = new HashMap<>();
		userTypeMap.put("1", AccessControlConstants.MKK_KULLANICISI);
		userTypeMap.put("2", AccessControlConstants.TCMB_KULLANICISI);
		userTypeMap.put("3", AccessControlConstants.KAMU_KULLANICISI);
		userTypeMap.put("4", AccessControlConstants.TAKASBANK);
		userTypeMap.put("5", AccessControlConstants.ARACI_KURULUS_ANA_YETKILISI);
		userTypeMap.put("6", AccessControlConstants.ARACI_KURULUS_KULLANICISI);
		userTypeMap.put("7", AccessControlConstants.IHRACCI_ANA_YETKILISI);
		userTypeMap.put("8", AccessControlConstants.IHRACCI_KULLANICISI);
		userTypeMap.put("I", AccessControlConstants.IVR_KULLANICISI);
		userTypeMap.put("W", AccessControlConstants.WEB_KULLANICISI);
		userTypeMap.put("S", AccessControlConstants.SMS_KULLANICISI);
		userTypeMap.put("O", AccessControlConstants.OI_KULLANICISI);
		userTypeMap.put("E", AccessControlConstants.EKK_LD_ANA_KULLANICISI);
		userTypeMap.put("U", AccessControlConstants.EKK_UP_ANA_KULLANICISI);
		userTypeMap.put("F", AccessControlConstants.EKK_YS_ANA_KULLANICISI);
		userTypeMap.put("G", AccessControlConstants.EKK_DIGER_ANA_KULLANICISI);
		userTypeMap.put("P", AccessControlConstants.EKKUP_KULLANICISI);	
		userTypeMap.put("L", AccessControlConstants.EKKLD_KULLANICISI);
		userTypeMap.put("Y", AccessControlConstants.EKKYS_KULLANICISI);
		userTypeMap.put("D", AccessControlConstants.EKK_KULLANICISI_DIGER);
		userTypeMap.put("X", AccessControlConstants.SISTEM_KULLANICISI);

		String userType = "";
		for (int j = 0; j < list.size(); ++j) {
			if (list.get(j) instanceof MsgMbrMatrix)
				userType = ((MsgMbrMatrix) list.get(j)).getUserType();
			else if (list.get(j) instanceof MsgMbrMatrixEntries)
				userType = ((MsgMbrMatrixEntries) list.get(j)).getUserType();

			outBag.put(PARAM_KEY_MSG_FUNCTIONS, i, userTypeMap.get(userType), true);
		}
	}

	/**
	 * Verilen mesaj tipine ve mesaj işlevine göre MSG_USERTYPE_AUTH_ENTRIES tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	msgType
	 * @param 	msgFunction
	 * @return 	List
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<MsgMbrMatrixEntries> getMsgMbrMatrixEntries(String msgTypeOid, String msgFunction) throws KSPException{
		List<MsgMbrMatrixEntries> msgMbrMatrixEntriesList = null;
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select matrix                                      ");
			queryBuilder.append("  from MsgMbrMatrixEntries as matrix                ");
			queryBuilder.append(" where matrix.msgFunction.msgFunction =:msgFunction ");
			queryBuilder.append("   and matrix.msgFunction.msgType =:msgType         ");
			queryBuilder.append("   and matrix.opStat =:opStat                       ");

			Query<MsgMbrMatrixEntries> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNCTION,	msgFunction);
			query.setParameter(QUERY_PARAM_MSG_TYPE, 		msgTypeOid);
			query.setParameter(QUERY_PARAM_OP_STAT, AccessControlConstants.STATUS_ENTER);
			msgMbrMatrixEntriesList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return msgMbrMatrixEntriesList;

	}

	/**
	 * Kullancı Kodu ve Şifresi ile kullanıcının authenticate edilip edilemeyeceğini döner.
	 * 
	 * @param 	username
	 * @param 	password
	 * @return 	boolean
	 * @throws 	Exception
	 */
	public static boolean loginUser(String username, String password) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, username);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			MbrUser user = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
			String paswd = user.getPasswd();

			byte[] s1 = Base64Util.getBase64Decoder(paswd);
			byte[] s2 = null;

			if (user.getPassFlag().equals("0"))
				s2 = Base64Util.getBase64Decoder(hashAndGetBase64(SHA_1, password));
			else
				s2 = Base64Util.getBase64Decoder(generateSaltedSha512HashBase64(username, password));

			return Arrays.equals(s1, s2);
		}
		catch (Exception e){
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		
		return false;
	}

	/**
	 * @param 	username
	 * @param 	password
	 * @return
	 * @throws 	NoSuchAlgorithmException
	 */
	public static String generateSaltedSha512HashBase64(String username, String password) throws NoSuchAlgorithmException{
		String dataToBedigested = username + password + KSPConstants.PWD_SALT;
		return hashAndGetBase64(SHA_512, dataToBedigested);
	}

	protected static String hashAndGetBase64(String digestAlg, String val) throws NoSuchAlgorithmException {
		MessageDigest paswdDigest = MessageDigest.getInstance(digestAlg);
		paswdDigest.update(val.getBytes( StandardCharsets.UTF_8));
		return Base64Util.getBase64Encoder(paswdDigest.digest());
	}

	/**
	 * @param 	objid
	 * @return
	 */
	public static Member getMemberByOid(String objid){
		return CacheHelper.getCacheByOid(objid, Member.class);
	}

	/**
	 * Verilen Kullanıcı Koduna göre MBR_USER_AUTH tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	userCode
	 * @return 	mbrUserAuthList
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	public static List<MbrUserAuth> getMbrUserAuth(String userCode, String mbrCode) throws KSPException {
		List<MbrUserAuth> mbrUserAuthList = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select auth                                                                      ");
			queryBuilder.append("     from MbrUserAuth as auth, Member as mbr                                        ");
			queryBuilder.append("    where auth.mbrUser.mbrUsercode =:mbrUsercode                                    ");
			queryBuilder.append("      and mbr.objid = auth.memberIdOid                                              ");
			queryBuilder.append("      and mbr.mbrId=:mbrCode                                                        ");
			queryBuilder.append(" order by mbr.mbrId, auth.msgFunction.msgType.msgType, auth.msgFunction.msgFunction ");			
			
			Query<MbrUserAuth> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);
			query.setParameter(QUERY_PARAM_MBR_CODE, mbrCode);
			mbrUserAuthList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return mbrUserAuthList;
	}

	/**
	 * Verilen Kullanıcı Kodu, Üye OID'si, Mesaj Tipi ve Mesaj İşlevi için Kullanıcının üyede ilgili mesaj için yetkisi olup olmadığı bilgisini döner.
	 * 
	 * @param 	userCode
	 * @param 	memberIdOid
	 * @param 	msgType
	 * @param 	msgFnc
	 * @return	boolean
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static boolean isUserHasEnoughPriForAuth(String userCode, String memberIdOid, String msgType, String msgFnc) throws KSPException {
		Query<MbrUserAuth> query = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select auth                                       ");
			queryBuilder.append("     from MbrUserAuth as auth                        ");
			queryBuilder.append("    where  auth.mbrUser.mbrUsercode =:mbrUsercode    ");
			queryBuilder.append("      and auth.memberIdOid =:memberIdOid             ");
			queryBuilder.append("      and auth.msgFunction.msgType.msgType =:msgType ");
			queryBuilder.append("      and auth.msgFunction.msgFunction =:msgFunction ");
			queryBuilder.append("      and auth.msgFunction.recordStatus = 'A'        ");	

			query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);
			query.setParameter(QUERY_PARAM_MEMBER_ID_OID, memberIdOid);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, msgFnc);
			
			return !query.list().isEmpty();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;

	}

	/**
	 * Verilen Üye OID'si ve Rol Kodu için MBR_ROLE_DEFS tablosundan ilgili kaydı döner.
	 * 
	 * @param 	memberIdOid
	 * @param 	roleCode
	 * @return 	List
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	public static List<MbrRoleDef> getMbrRoleDefByMemberIDAndRoleCode(String memberIdOid, String roleCode) throws KSPException {
		List<MbrRoleDef> mbrRoleDefList = null;
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select mbrRoleDef                                                                        ");
			queryBuilder.append("     from MbrRoleDef as mbrRoleDef                                                          ");
			queryBuilder.append("    where mbrRoleDef.memberIdOid =:memberIdOid                                              ");
			queryBuilder.append("      and mbrRoleDef.roleDef.roleCode =:roleCode                                            ");
			queryBuilder.append("      order by mbrRoleDef.msgFunction.msgType.msgType , mbrRoleDef.msgFunction.functionDesc ");

			Query<MbrRoleDef> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MEMBER_ID_OID, 	memberIdOid);
			query.setParameter(QUERY_PARAM_ROLE_CODE, 		roleCode);

			mbrRoleDefList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrRoleDefList;
	}

	/**
	 * Verilen Üye OID'si, Rol Kodu, Mesaj Tipi ve İşlevi için MBR_ROLE_DEFS tablosundan ilgili kaydı döner.
	 * 
	 * @param 	memberIdOid
	 * @param 	roleCode
	 * @param 	msgCode
	 * @param 	msgPurpose
	 * @return
	 * @throws 	Exception
	 */
	@SuppressWarnings("unchecked")
	public static MbrRoleDef getRoleToMsg(String memberIdOid, String roleCode, String msgCode, String msgPurpose) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select mbrRoleDef                                       ");
			queryBuilder.append("   from MbrRoleDef as mbrRoleDef                         ");
			queryBuilder.append("  where mbrRoleDef.memberIdOid =:memberIdOid             ");
			queryBuilder.append("    and mbrRoleDef.roleDef.roleCode =:roleCode           ");
			queryBuilder.append("    and mbrRoleDef.msgFunction.msgType.msgType =:msgType ");
			queryBuilder.append("    and mbrRoleDef.msgFunction.msgFunction =:msgFunction ");
			
			Query<MbrRoleDef> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_MEMBER_ID_OID, memberIdOid);
			query.setParameter(QUERY_PARAM_ROLE_CODE, roleCode);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgCode);
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, msgPurpose);

			List<MbrRoleDef> mbrRoleDefList = query.list();
			if (!mbrRoleDefList.isEmpty())
				return mbrRoleDefList.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param 	msgTypeCode
	 * @param 	opStat
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MsgTypeEntries getDefinedMsgTypeEntries(String msgTypeCode, String opStat) throws KSPException {
		MsgTypeEntries msgTypeEntries = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select mte                    ");
			queryBuilder.append("     from MsgTypeEntries mte     ");
			queryBuilder.append("    where mte.msgType = :msgType ");

			if (StringUtils.isNotEmpty(opStat)) {
				queryBuilder.append("  and mte.opStat = :opStat   ");
			}
			
			Query<MsgTypeEntries> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgTypeCode);
			
			if (StringUtils.isNotEmpty(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			
			if (!query.list().isEmpty())
				msgTypeEntries = query.list().get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return msgTypeEntries;
	}

	/**
	 * Verilen Mesaj Tipi ve İşlevi ile ilgili kaydı MSG_FUNCTIONS tablosundangetirir.
	 * 
	 * @param 	msgTypeCode
	 * @param 	msgFuncCode
	 * @return 	MsgFunction
	 */
	public static MsgFunction getDefinedMsgFuncType(String msgTypeCode, String msgFuncCode){
		return MsgFunctionUtil.getMsgFunctionByMsgTypeFuncCode(msgTypeCode, msgFuncCode);
	}

	/**
	 * @param 	msgFunction
	 * @return
	 */
	public static boolean controlMsgFunction(String msgFunction) {
		if (msgFunction.equals(KSPConstants.MSG_PURPOSE_TU14_MEMBER_ENTRY) 
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU14_MEMBER_UPDATE) 
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU16_MEMBER_ONAY) 
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU16_MEMBER_CANCEL) 
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU16_MEMBER_NOTIFICATION)
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU16_MEMBER_NOTIFICATION_FOR_OPERATIONAL_MEMBER) 
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU84_NEW_MBR_EMG_CONTACTS)
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU84_UPDATE_MBR_EMG_CONTACTS) 
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU84_DELETE_MBR_EMG_CONTACTS)
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU86_APPROVE_MBR_EMG_CONTACTS) 
				|| msgFunction.equals(KSPConstants.MSG_PURPOSE_TU86_CANCEL_MBR_EMG_CONTACTS))
			return true;
		else
			return false;
	}

	/**
	 * @param 	mernis
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static final boolean isUserBanned(String mernis) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select eb                        ");
			queryBuilder.append("     from ExchangeBan eb            ");
			queryBuilder.append("    where eb.mernis= :mernis        ");
			queryBuilder.append("      and eb.banOpStat = :banOpStat ");
			queryBuilder.append("      and eb.opStat= :opStat        ");
			
			Query<ExchangeBan> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MERNIS, mernis);
			query.setParameter(QUERY_PARAM_BAN_OP_STAT, KSPConstants.BORSA_ISLEM_YASAGI);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_ONAY);

			return !query.list().isEmpty();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	
	/**
	 * 
	 * @param 	mbrUserList
	 * @return
	 * @throws 	KSPException
	 */
	private static SP getSpForMbrUser(List<MbrUser> mbrUserList) throws KSPException{
		SP spOut = new SP();
		
		try {
			if (!mbrUserList.isEmpty()) {
				MbrUser mbrUser = mbrUserList.get(0);
				spOut.put(PARAM_KEY_USER_OID, mbrUser.getObjid());
				spOut.put(PARAM_KEY_MBR_ID_OID, mbrUser.getMbrIdOid());
				spOut.put(PARAM_KEY_USER_TYPE, mbrUser.getMbrUserType().getUserMbrType());
				spOut.put(PARAM_KEY_TEL, mbrUser.getTel());
				spOut.put(PARAM_KEY_EMAIL, mbrUser.getEmail());
				spOut.put(PARAM_KEY_USERCODE, mbrUser.getMbrUsercode());
				spOut.put(PARAM_KEY_USER_CODE, mbrUser.getMbrUsercode());
				spOut.put(PARAM_KEY_OP_STAT, mbrUser.getOpStat());
				spOut.put(PARAM_KEY_FIRST_NAME, mbrUser.getFirstName());
				spOut.put(PARAM_KEY_LAST_NAME, mbrUser.getLastName());
				HibernateUtil.evict(mbrUser);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	/**
	 * 
	 * @param 	mbrUFOid
	 * @param 	objId
	 * @param 	newValue
	 * @param 	oldValue
	 * @throws 	KSPException
	 */
	private static void saveOrUpdateMbrUserUpdateLogs(String mbrUFOid, String objId, String newValue, String oldValue)  throws KSPException{
		try {
			MbrUserUpdateLogs mbrUserUpdateLogs = new MbrUserUpdateLogs();
			mbrUserUpdateLogs.setMbrUserFieldsOid(mbrUFOid);
			mbrUserUpdateLogs.setMbrUserUpdateEntriesOid(objId);
			mbrUserUpdateLogs.setNewValue(newValue);
			mbrUserUpdateLogs.setOldValue(oldValue);
			EntityUtil.saveOrUpdateEntity(mbrUserUpdateLogs);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param 	id
	 * @return
	 * @throws 	KSPException
	 */
	public static String getMemberOid(String mbrId) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put(PARAM_KEY_MEMBER_ID, mbrId);
		SP memberOutSP = ServiceExecuter.execute(memberSP);
		
		return memberOutSP.getAsStringNotFound(PARAM_KEY_MBR_OID);
	}


	public static MbrUser getMemberUser(String userCode) throws KSPException {
		try {
			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, userCode);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				return HibernateUtil.getSession().get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static boolean isEnterAuthExists(String userCodeOid, String mbrIdOid, String msgFuncOid, String opType) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select auth from MbrUserAuthEntries as auth      ");
			queryBuilder.append(" where auth.mbrUserCodeOid = :mbrUserCodeOid     ");
			queryBuilder.append("   and auth.authMbrIdOid   = :forMbrIdOid        ");
			queryBuilder.append("   and auth.msgFunctionOid.objid=:msgFunctionOid ");
			queryBuilder.append("   and auth.opType = :opType                     ");
			queryBuilder.append("   and auth.opStat = :opStat                     ");

			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_USER_CODE_OID, userCodeOid);
			query.setParameter(QUERY_PARAM_FOR_MBR_ID_OID   , mbrIdOid);
			query.setParameter(QUERY_PARAM_MSG_FUNCTION_OID , msgFuncOid);
			query.setParameter(QUERY_PARAM_OP_TYPE          , opType);
			query.setParameter(QUERY_PARAM_OP_STAT          , AccessControlConstants.STATUS_ENTER);
			
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	public static void checkYT99(String msgFunction, String mbrId, String mbrIdOid, MbrUser user) throws DaoException, KSPException {
		if (mbrId.equals(KSPConstants.MKK_CODE)) {
			String queryStr = "select mfr from MsgFuncRelation mfr where mfr.msgFunctionForEntry.msgFunction = :msgFunction or mfr.msgFunctionForApprove.msgFunction = :msgFunction";

			Query<MsgFuncRelation> msgFuncRelationQuery = HibernateUtil.getSession().createQuery(queryStr);
			msgFuncRelationQuery.setParameter(QUERY_PARAM_MSG_FUNCTION, msgFunction);

			List<MsgFuncRelation> msgFuncRelationList = msgFuncRelationQuery.list();

			if (!msgFuncRelationList.isEmpty()) {
				MsgFunction entryMsgFunction   = msgFuncRelationList.get(0).getMsgFunctionForEntry();
				MsgFunction approveMsgFunction = msgFuncRelationList.get(0).getMsgFunctionForApprove();

				if (msgFunction.equals(entryMsgFunction.getMsgFunction()))
					checkUserAuth(user, mbrIdOid, approveMsgFunction);
				else
					checkUserAuth(user, mbrIdOid, entryMsgFunction);
			}
		}
	}
	 
	private static void checkUserAuth(MbrUser user, String memberIdOid, MsgFunction msgFunction) throws KSPException {
		if (AccessControlUtil.isUserHasEnoughPriForAuth(user.getMbrUsercode(), memberIdOid, msgFunction.getMsgType().getMsgType(), msgFunction.getMsgFunction()) || 
			AccessControlUtil.isEnterAuthExists(user.getObjid(), memberIdOid, msgFunction.getObjid(), KSPConstants.OP_TYPE_GIRIS))
			throw new KSPException(ErrorConstants.YT99_errorCode, "Kullanıcı hem giriş hem onay mesaj fonksiyonuna yetki alamaz.");
	}
	
	@SuppressWarnings("unchecked")
	public static List<Date> getFailedLoginLogList(String mbrUserOid) throws KSPException {
		List<Date> logDatesList = new ArrayList<>();

		try {
			Session session = HibernateUtil.getSession();

			Query<LoginLog> query = session.createQuery("select ll from LoginLog ll where ll.mbrUserCodeOid = :mbrUserCodeOid order by logDate desc ");
			query.setParameter("mbrUserCodeOid", mbrUserOid);

			List<LoginLog> loginLogList = query.setMaxResults(6).list();

			for (int i = 1; i < loginLogList.size(); i++) {
				LoginLog loginLog = loginLogList.get(i);

				if (loginLog.getLoginStatus().equals(AccessControlConstants.LOGIN_SUCCESS))
					break;
				else
					logDatesList.add(loginLog.getLogDate());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return logDatesList;
	}
}