package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_CONTACT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMMUNICATION_TYPE_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMMUNICATION_TYPE_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_AUTH_CONTACT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_IP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_IP_ADD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_IP_DEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_IP_UPD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUR_NAME_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUR_NAME_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE_NEW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE_OLD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.AddressLog;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.MbrAuthContacts;
import tr.com.mkk.ksp.member.orm.MbrIPAdresses;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


/**
 * Üye tanımlar, günceller veya siler.
 * 
 * @author memek
 * @ex-author fseyhan
 */
@Component(name = MksComponent.Member)
public class TU16 implements KSPConstants, ErrorConstants {

	/**
	 * Üye tanımlar. Üyeye ait iletişim, irtibat, banka ve yetki bilgilerini oluşturur. Hesap ekranından açılamayan, üyeye ait havuz hesaplarını açar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_TU16_APPROVE)
	public SP approve(SP spIn) throws KSPException {

		String tempOid = spIn.getAsString("TEMP_ADRESS_OID");
		String mbrId = spIn.getAsString("MBR_ID");
		String msgIdOid = spIn.getAsString("MSG_ID_OID");
		String seqNo = spIn.getAsString("MESSAGE_ID");
		String mbrUserApprove = spIn.getAsString("USER");
		String process = spIn.getAsString("ISLEM");
		String msgFuncOidApprove = MemberUtil.getMessageFunctionOid(KSPConstants.MSG_PURPOSE_TU16_MEMBER_ONAY);
		BigDecimal msgSeqNo = new BigDecimal(seqNo);
		try {
			Session session = HibernateUtil.getSession();
			TempAddress temp = session.get(TempAddress.class, tempOid);

			if (null == temp || null == temp.getMbrEntry())
				throw new KSPException(U080_errorCode, "Üye giriş tablosunda aynı üye koduna ait durum kodu 'giriş' olan bir kayıt olmalıdır");

			Member mbr = MemberUtil.getMember(mbrId);

			if (null == mbr)
				throw new KSPException(U082_errorCode, "Giriş yapılacak üyenin MEMBERS tablosunda kaydı olmalıdır");

			setTempAddressForApprove(temp.getMbrEntry(), mbr, msgIdOid, msgSeqNo);
			
			temp.getMbrEntry().setOpStat("ON");
			temp.getMbrEntry().setMsgFunctionOid(msgFuncOidApprove);
			temp.getMbrEntry().setMbrUserApprove(mbrUserApprove);
			temp.getMbrEntry().setApprovalDate(new MKKDateTime().getDateTime());
			temp.setRecordStatus(KSPConstants.STATUS_DELETED);
			mbr.setTrdRegDate(temp.getMbrEntry().getTrdRegDate());
			mbr.setTrdRegNo(temp.getMbrEntry().getTrdRegNo());
			mbr.setTrdRegOffice(temp.getMbrEntry().getTrdRegOffice());
			mbr.setTaxNo(temp.getMbrEntry().getTaxNo());
			mbr.setTaxoffice(temp.getMbrEntry().getTaxoffice());
			mbr.setSendMember(temp.getMbrEntry().getSendMember());
			mbr.setGibTitle(temp.getMbrEntry().getGibTitle());
			mbr.setMersisTitle(temp.getMbrEntry().getMersisTitle());
			mbr.setMersisCode(temp.getMbrEntry().getMersisCode());

			spIn.put(PARAM_KEY_MBR_OP_STAT, mbr.getMbrOpStat());
			spIn.put(PARAM_KEY_MBR_TITLE, mbr.getTitle());
			spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);

			MbrAuthContacts oldAuthContact = null;
			MbrAuthContacts authContactInf = null;
		
			SP mbrAuthContactInf = MemberUtil.getAuthContactInf(mbr.getObjid(), KSPConstants.ONAY);
			String currentRefNo;
			boolean isExists = false;

			for (int i = 0; i < mbrAuthContactInf.getSize(PARAM_KEY_LIST); i++) {
				currentRefNo = mbrAuthContactInf.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_REF);
				isExists = false;
				for (int j = 0; j < spIn.getSize(PARAM_KEY_LIST_AUTH); j++) {

					if (currentRefNo.equals(spIn.getAsString(PARAM_KEY_LIST_AUTH, j, PARAM_KEY_REF))) {
						isExists = true;
						break;
					}
				}
				if (!isExists) {
					oldAuthContact = MemberUtil.getAuthContactInfByRef(currentRefNo, KSPConstants.ONAY);
					oldAuthContact.setRecordStatus(KSPConstants.STATUS_DELETED);
					
					EntityUtil.saveOrUpdateEntity(oldAuthContact);
				}
			}

			for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST_AUTH); i++) {
				oldAuthContact = MemberUtil.getAuthContactInfByRef(spIn.getAsString(PARAM_KEY_LIST_AUTH, i, PARAM_KEY_REF), KSPConstants.ONAY);
				if (oldAuthContact != null)
					oldAuthContact.setRecordStatus(KSPConstants.STATUS_DELETED);

				authContactInf = session.get(MbrAuthContacts.class, spIn.getAsString(PARAM_KEY_LIST_AUTH, i, PARAM_KEY_AUTH_CONTACT_OID));
				authContactInf.setOpStat(KSPConstants.OP_STAT_ONAY);
				EntityUtil.saveOrUpdateEntity(authContactInf);

				newOrUpdateNotif(spIn, oldAuthContact, authContactInf);
			}
			
			session.flush();

			MbrIPAdresses ipAddRefSg = null;
			MbrIPAdresses ipAddRefSgOn = null;
			MbrIPAdresses ipAddRefGn = null;
			MbrIPAdresses ipAddRefGnOn = null;
			MbrIPAdresses ipAddRefGr = null;
			SP notifSP = new SP();
			int newIndex = 0;
			int deleteIndex = 0;
			int updateindex = 0;

			for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST_IP); i++) {
				// Delete Ip SG
				if (StringUtils.equals(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_OP_STAT), KSPConstants.OP_STAT_SILME_GIRIS)) {
					ipAddRefSg = MemberUtil.getMbrIpAddByRef(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_REF), KSPConstants.OP_STAT_SILME_GIRIS);
					ipAddRefSgOn = MemberUtil.getMbrIpAddByRef(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_REF), KSPConstants.OP_STAT_ONAY);
					ipAddRefSgOn.setRecordStatus(KSPConstants.STATUS_DELETED);
					ipAddRefSg.setRecordStatus(KSPConstants.STATUS_DELETED);
					ipAddRefSg.setUpdateMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
					EntityUtil.saveOrUpdateEntity(ipAddRefSg);
					EntityUtil.saveOrUpdateEntity(ipAddRefSgOn);

					notifSP.put(PARAM_KEY_LIST_IP_DEL, deleteIndex, "CONNECTION_TYPE", (null != ipAddRefSgOn.getConnectionType()) ? ipAddRefSgOn.getConnectionType() : "");
					notifSP.put(PARAM_KEY_LIST_IP_DEL, deleteIndex, "IP_NUMBER", (null != ipAddRefSgOn.getIpNumber()) ? ipAddRefSgOn.getIpNumber() : "");
					notifSP.put(PARAM_KEY_LIST_IP_DEL, deleteIndex, "STARTING_DATE", getFormattedDateStr(ipAddRefSgOn.getStartingDate()));
					deleteIndex++;
				} // Update Ip GN
				else if (StringUtils.equals(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_OP_STAT), KSPConstants.OP_STAT_GUNCELLEME)) {
					ipAddRefGn = MemberUtil.getMbrIpAddByRef(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_REF), KSPConstants.OP_STAT_GUNCELLEME);
					ipAddRefGnOn = MemberUtil.getMbrIpAddByRef(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_REF), KSPConstants.OP_STAT_ONAY);

					ipAddRefGn.setOpStat(KSPConstants.OP_STAT_ONAY);
					ipAddRefGnOn.setRecordStatus(KSPConstants.STATUS_DELETED);
					ipAddRefGn.setUpdateMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
					EntityUtil.saveOrUpdateEntity(ipAddRefGnOn);
					EntityUtil.saveOrUpdateEntity(ipAddRefGn);

					// notifSP New
					notifSP.put(PARAM_KEY_LIST_IP_UPD, updateindex, "CONNECTION_TYPE_NEW", (null != ipAddRefGn.getConnectionType()) ? ipAddRefGn.getConnectionType() : "");
					notifSP.put(PARAM_KEY_LIST_IP_UPD, updateindex, "IP_NUMBER_NEW", (null != ipAddRefGn.getIpNumber()) ? ipAddRefGn.getIpNumber() : "");
					notifSP.put(PARAM_KEY_LIST_IP_UPD, updateindex, "STARTING_DATE_NEW", getFormattedDateStr(ipAddRefGn.getStartingDate()));

					// notifSP Old
					notifSP.put(PARAM_KEY_LIST_IP_UPD, updateindex, "CONNECTION_TYPE_OLD", (null != ipAddRefGnOn.getConnectionType()) ? ipAddRefGnOn.getConnectionType() : "");
					notifSP.put(PARAM_KEY_LIST_IP_UPD, updateindex, "IP_NUMBER_OLD", (null != ipAddRefGnOn.getIpNumber()) ? ipAddRefGnOn.getIpNumber() : "");
					notifSP.put(PARAM_KEY_LIST_IP_UPD, updateindex, "STARTING_DATE_OLD", getFormattedDateStr(ipAddRefGnOn.getStartingDate()));
					updateindex++;
				} // New Ip GR
				else if (StringUtils.equals(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_OP_STAT), KSPConstants.OP_STAT_GIRIS)) {
					ipAddRefGr = MemberUtil.getMbrIpAddByRef(spIn.getAsString(PARAM_KEY_LIST_IP, i, PARAM_KEY_REF), KSPConstants.OP_STAT_GIRIS);
					ipAddRefGr.setOpStat(KSPConstants.OP_STAT_ONAY);
					ipAddRefGr.setUpdateMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
					EntityUtil.saveOrUpdateEntity(ipAddRefGr);

					// New notifSP
					notifSP.put(PARAM_KEY_LIST_IP_ADD, newIndex, "CONNECTION_TYPE", (null != ipAddRefGr.getConnectionType()) ? ipAddRefGr.getConnectionType() : "");
					notifSP.put(PARAM_KEY_LIST_IP_ADD, newIndex, "IP_NUMBER", (null != ipAddRefGr.getIpNumber()) ? ipAddRefGr.getIpNumber() : "");
					notifSP.put(PARAM_KEY_LIST_IP_ADD, newIndex, "STARTING_DATE", getFormattedDateStr(ipAddRefGr.getStartingDate()));
					newIndex++;
				}
			}
			
			session.flush();

			if (notifSP.getSize("LIST_IP_ADD") > 0 || notifSP.getSize("LIST_IP_UPD") > 0 || notifSP.getSize("LIST_IP_DEL") > 0) {
				notifSP.putAll(spIn);

				if (spIn.getSize(PARAM_KEY_LIST_AUTH) > 0) {
					int j = 0;
					String commType;
					for (int n = 0; n < spIn.getSize(PARAM_KEY_LIST_AUTH); n++) {
						if (!spIn.getAsString(PARAM_KEY_LIST_AUTH, n, PARAM_KEY_AUTH_CONTACT_OID).equals("")) {
							MbrAuthContacts mbrAuthContacts = session.get(MbrAuthContacts.class, spIn.getAsString(PARAM_KEY_LIST_AUTH, n, PARAM_KEY_AUTH_CONTACT_OID));
							notifSP.put(PARAM_KEY_LIST_AUTH_CONTACT, j, "AUTH_CONTACT_FIRSTNAME", mbrAuthContacts.getFirstName());
							notifSP.put(PARAM_KEY_LIST_AUTH_CONTACT, j, "AUTH_CONTACT_SURNAME", mbrAuthContacts.getSurName());
							notifSP.put(PARAM_KEY_LIST_AUTH_CONTACT, j, "AUTH_CONTACT_EMAIL", mbrAuthContacts.getEmail());
							
							commType = "";
							if (StringUtils.equals(mbrAuthContacts.getCommunicationType(), KSPConstants.IY))
								commType = "İdari Yetkili";
							else if (StringUtils.equals(mbrAuthContacts.getCommunicationType(), KSPConstants.TY))
								commType = "Teknik Yetkili";
							else if (StringUtils.equals(mbrAuthContacts.getCommunicationType(), KSPConstants.UY))
								commType = "Üst Yönetim Yetkilisi";
							
							notifSP.put(PARAM_KEY_LIST_AUTH_CONTACT, j, "AUTH_CONTACT_COMMUNICATION_TYPE", commType);
							notifSP.put(PARAM_KEY_LIST_AUTH_CONTACT, j, "AUTH_CONTACT_PHONE_NUMBER", mbrAuthContacts.getTel());
							j++;
						}
					}
				}
				notifSP.put(PARAM_KEY_TYPE, KSPConstants.UYE);
				notifSP.remove(PARAM_KEY_MSG_FUNCTION_OID);
				notifSP.put(PARAM_KEY_MESSAGE_OID, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
				notifSP.put(PARAM_KEY_MBR_CLASS_DESC, mbr.getMemberClass().getMbrClassDesc());
				notifSP.put(PARAM_KEY_MBR_TYPE_DESC, mbr.getMemberType().getMbrTypeDesc());
				notifSP.put(PARAM_KEY_PURPOSE, KSPConstants.MSG_PURPOSE_TU16_UPDATE_IP_ADDRESS_NOTIFICATION);
				notifSP.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
				notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);

				ServiceExecuter.execute(notifSP);
			}

			SP optionalSp = new SP();
			if (StringUtils.equals(KSPConstants.OP_STAT_GIRIS, process) && mbr.getMbrOpStat().equals(GECICI_ISLEM_YAPAMAZ)) {
				mbr.setMbrOpStat(KSPConstants.NORMAL_YASAKSIZ);

				optionalSp.putAll(spIn);
				optionalSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				optionalSp.put(PARAM_KEY_PURPOSE, KSPConstants.MSG_PURPOSE_TU16_MEMBER_NOTIFICATION);
				optionalSp.remove(PARAM_KEY_MSG_FUNCTION_OID);
				optionalSp.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
				ServiceExecuter.execute(optionalSp);

				if (!(mbr.getObjid().equals(mbr.getOpMbrIdOid()))) {
					SP operationMemberSP = new SP();
					operationMemberSP.putAll(optionalSp);
					operationMemberSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					operationMemberSP.put(PARAM_KEY_MBR_PARAM, ((Member) session.get(Member.class, mbr.getOpMbrIdOid())).getMbrId());
					operationMemberSP.put(PARAM_KEY_PURPOSE, KSPConstants.MSG_PURPOSE_TU16_MEMBER_NOTIFICATION_FOR_OPERATIONAL_MEMBER);
					ServiceExecuter.execute(operationMemberSP);
				}
			}

			session.update(mbr);
			session.flush();

			// Uye tanımlama acl portal bildirimi
			MemberUtil.notifPortalParamsForAcl(spIn, mbr, MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_APPROVE_PORTAL, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	/**
	 * Üyeye ait temel bilgilerin yanısıra iletişim, irtibat, banka ve yetki bilgilerini günceller. Üyede açılmış olması gereken havuz hesaplarını kontrol eder, tanımlı olmayanları açar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_TU16_CANCEL)
	public SP cancel(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String tempOid = spIn.getAsString("TEMP_ADRESS_OID");
			String msgIdOid = spIn.getAsString("MSG_ID_OID");
			String mbrUserApprove = spIn.getAsString("USER");
			String msgFuncOidCancel = MemberUtil.getMessageFunctionOid(KSPConstants.MSG_PURPOSE_TU16_MEMBER_CANCEL);

			TempAddress temp = session.get(TempAddress.class, tempOid);

			if (temp != null) {
				temp.setOpStat("IP");
				temp.setApproveMsgIdOid(msgIdOid);
				temp.getMbrEntry().setMsgFunctionOid(msgFuncOidCancel);
				temp.getMbrEntry().setOpStat("IP");
				temp.getMbrEntry().setMbrUserApprove(mbrUserApprove);
				temp.getMbrEntry().setApprovalDate(new MKKDateTime().getDateTime());
				temp.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(temp);
			}
			else
				throw new IllegalStateException("TempAdress kaydı bulunamamıştır.");

			for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST_AUTH); i++) {
				MbrAuthContacts authContactInf = session.get(MbrAuthContacts.class, spIn.getAsString(PARAM_KEY_LIST_AUTH, i, PARAM_KEY_AUTH_CONTACT_OID));
				authContactInf.setOpStat(KSPConstants.OP_STAT_IPTAL);
				EntityUtil.saveOrUpdateEntity(authContactInf);
			}

			for (int i = 0; i < spIn.getSize(PARAM_KEY_LIST_IP); i++) {
				MbrIPAdresses ipAddress = session.get(MbrIPAdresses.class, spIn.getAsString(PARAM_KEY_LIST_IP, i, "OID"));
				ipAddress.setOpStat(KSPConstants.OP_STAT_IPTAL);
				EntityUtil.saveOrUpdateEntity(ipAddress);
			}

			session.flush();
			
			spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, "Cancel operation failed !!", e);
			
			spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			spIn.put(PARAM_KEY_ERROR_CODE, KSPException.getErrorCodeForCause(e));
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.executeInNewTx(spIn);
			
			ExceptionHandler.throwException(e);
		}
		
		return spIn;
	}

	/**
	 * 
	 * @param spIn
	 * @param oldAuthContact
	 * @param authContactInf
	 * @throws KSPException
	 */
	private void newOrUpdateNotif(SP spIn, MbrAuthContacts oldAuthContact, MbrAuthContacts authContactInf) throws KSPException {

		SP newMemberSp = new SP();
		SP updMemberSp = new SP();

		if (null == oldAuthContact && null != authContactInf) {

			if (authContactInf.getCommunicationType() != null)
				newMemberSp.put(PARAM_KEY_COMMUNICATION_TYPE_NEW, authContactInf.getCommunicationType());

			if (authContactInf.getEmail() != null)
				newMemberSp.put(PARAM_KEY_EMAIL_NEW, authContactInf.getEmail());

			if (authContactInf.getFirstName() != null)
				newMemberSp.put(PARAM_KEY_FIRST_NAME_NEW, authContactInf.getFirstName());

			if (authContactInf.getSurName() != null)
				newMemberSp.put(PARAM_KEY_SUR_NAME_NEW, authContactInf.getSurName());

			if (authContactInf.getTel() != null)
				newMemberSp.put(PARAM_KEY_TEL_NEW, authContactInf.getTel());

			if (authContactInf.getTitle() != null)
				newMemberSp.put(PARAM_KEY_TITLE_NEW, authContactInf.getTitle());

			newMemberSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			newMemberSp.putAll(spIn);
			newMemberSp.put(PARAM_KEY_PURPOSE, KSPConstants.MSG_PURPOSE_TU16_NEW_MEMBER_NOTIFICATION);
			newMemberSp.remove(PARAM_KEY_MSG_FUNCTION_OID);
			newMemberSp.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			newMemberSp.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			ServiceExecuter.execute(newMemberSp);

		}
		else if (null != oldAuthContact && null != authContactInf) {

			if (oldAuthContact.getCommunicationType() != null && authContactInf.getCommunicationType() != null
			        && oldAuthContact.getCommunicationType().toUpperCase().compareTo(authContactInf.getCommunicationType().toUpperCase()) != 0) {
				updMemberSp.put(PARAM_KEY_COMMUNICATION_TYPE_OLD, oldAuthContact.getCommunicationType());
				updMemberSp.put(PARAM_KEY_COMMUNICATION_TYPE_NEW, authContactInf.getCommunicationType());
			}

			if (oldAuthContact.getEmail() != null && authContactInf.getEmail() != null
			        && oldAuthContact.getEmail().toUpperCase().compareTo(authContactInf.getEmail().toUpperCase()) != 0) {
				updMemberSp.put(PARAM_KEY_EMAIL_OLD, oldAuthContact.getEmail());
				updMemberSp.put(PARAM_KEY_EMAIL_NEW, authContactInf.getEmail());
			}

			if (oldAuthContact.getFirstName() != null && authContactInf.getFirstName() != null
			        && oldAuthContact.getFirstName().toUpperCase().compareTo(authContactInf.getFirstName().toUpperCase()) != 0) {
				updMemberSp.put(PARAM_KEY_FIRST_NAME_OLD, oldAuthContact.getFirstName());
				updMemberSp.put(PARAM_KEY_FIRST_NAME_NEW, authContactInf.getFirstName());
			}

			if (oldAuthContact.getSurName() != null && authContactInf.getSurName() != null
			        && oldAuthContact.getSurName().toUpperCase().compareTo(authContactInf.getSurName().toUpperCase()) != 0) {
				updMemberSp.put(PARAM_KEY_SUR_NAME_OLD, oldAuthContact.getSurName());
				updMemberSp.put(PARAM_KEY_SUR_NAME_NEW, authContactInf.getSurName());
			}

			if (oldAuthContact.getTel() != null && authContactInf.getTel() != null
			        && oldAuthContact.getTel().toUpperCase().compareTo(authContactInf.getTel().toUpperCase()) != 0) {
				updMemberSp.put(PARAM_KEY_TEL_OLD, oldAuthContact.getTel());
				updMemberSp.put(PARAM_KEY_TEL_NEW, authContactInf.getTel());
			}

			if (oldAuthContact.getTitle() != null && authContactInf.getTitle() != null
			        && oldAuthContact.getTitle().toUpperCase().compareTo(authContactInf.getTitle().toUpperCase()) != 0) {
				updMemberSp.put(PARAM_KEY_TITLE_OLD, oldAuthContact.getTitle());
				updMemberSp.put(PARAM_KEY_TITLE_NEW, authContactInf.getTitle());
			}

			updMemberSp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			updMemberSp.putAll(spIn);
			updMemberSp.put(PARAM_KEY_PURPOSE, KSPConstants.MSG_PURPOSE_TU16_UPDATE_MEMBER_NOTIFICATION);
			updMemberSp.remove(PARAM_KEY_MSG_FUNCTION_OID);
			updMemberSp.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			updMemberSp.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			
			ServiceExecuter.execute(updMemberSp);
		}
	}
	
	/**
	 * 
	 * @param dateTimeStr
	 * @return
	 * @throws KSPException
	 */
	private static String getFormattedDateStr(String dateTimeStr) throws KSPException {
		if (StringUtils.isBlank(dateTimeStr))
			return "";

		return new MKKDateTime(dateTimeStr).toFormatedString(MKKDateTimeFormat.Date_Dot);
	}

	/**
	 * 
	 * @param mbrEntry
	 * @param member
	 * @param approveMsgIdOid
	 * @param approveMsgSeqNo
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setTempAddressForApprove(MemberEntry mbrEntry, Member member, String approveMsgIdOid, BigDecimal approveMsgSeqNo) throws KSPException {
		try {
			Address address;
			TempAddress tempAddress;
			
			Member sendMbr = MemberUtil.getMember("", mbrEntry.getSendMember(), "", "", "", "", "");

			Iterator<TempAddress> it = mbrEntry.getTempAdress().iterator();
			
			while (it.hasNext()) {
				tempAddress = it.next();

				if (tempAddress.getUpdatingAddress() != null)
					address = tempAddress.getUpdatingAddress();
				else
					address = new Address();
				
				address.setMbrIdOid(member.getObjid());
				address.setAddressType(tempAddress.getAddressType());
				address.setTel(tempAddress.getTel());
				address.setMobile(tempAddress.getMobile());
				address.setFax(tempAddress.getFax());

				boolean isMbrAuthContactsIY = isMbrAuthContactsIY(member.getObjid());

				if (isMbrAuthContactsIY) {
					address.setEmail1(tempAddress.getEmail1());
					address.setEmail2(tempAddress.getEmail2());
					address.setEmail3(tempAddress.getEmail3());
				}
				
				address.setWebSite(tempAddress.getWebSite());
				address.setDistrict(tempAddress.getDistrict());
				address.setPostalCode(tempAddress.getPostalCode());
				address.setTownship(tempAddress.getTownship());
				address.setState(tempAddress.getState());
				address.setAddressClass(tempAddress.getAddressClass());
				address.setAddress1(tempAddress.getAddress1());
				address.setAddress2(tempAddress.getAddress2());
				address.setAddress3(tempAddress.getAddress3());
				address.setCityIdOId(tempAddress.getCityIdOId());
				address.setCityName(tempAddress.getCityName());
				address.setCountryCode(tempAddress.getCountryCode());
				address.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				EntityUtil.saveOrUpdateEntity(address);
				
				createAddressesLogs(member.getObjid(), address, tempAddress.getEntryMsgIdOid(), approveMsgIdOid, "", tempAddress.getEntryMsgSeqNo(),
				        approveMsgSeqNo, tempAddress.getEntryDate(), mbrEntry.getTaxoffice(), sendMbr);
			}
			
			HibernateUtil.getSession().flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param updMbrId
	 * @param address
	 * @param entryMsgIdOid
	 * @param approveMsgIdOid
	 * @param csdAccIdOid
	 * @param entryMsgSeqNo
	 * @param approveMsgSeqNo
	 * @param entryDate
	 * @param taxOffice
	 * @param sendMember
	 * @throws KSPException
	 */
	private static void createAddressesLogs(String updMbrId, Address address,
	        String entryMsgIdOid, String approveMsgIdOid, String csdAccIdOid, BigDecimal entryMsgSeqNo, BigDecimal approveMsgSeqNo, Date entryDate,
	        String taxOffice, Member sendMember) throws KSPException {
		try {
			AddressLog addressLog = new AddressLog();
			addressLog.setLogsAddress(address);
			addressLog.setRegistryNoOid(address.getRegistryNoOid());
			addressLog.setMbrIdOid(address.getMbrIdOid());
			addressLog.setAddress1(address.getAddress1());
			addressLog.setAddress2(address.getAddress2());
			addressLog.setAddress3(address.getAddress3());
			addressLog.setAddressType(address.getAddressType());
			addressLog.setCityIdOId(address.getCityIdOId());
			addressLog.setCityName(address.getCityName());
			addressLog.setAddressClass(address.getAddressClass());
			addressLog.setCountryCode(address.getCountryCode());
			addressLog.setDistrict(address.getDistrict());
			addressLog.setEmail1(address.getEmail1());
			addressLog.setEmail2(address.getEmail2());
			addressLog.setEmail3(address.getEmail3());
			addressLog.setFax(address.getFax());
			addressLog.setMobile(address.getMobile());
			addressLog.setPostalCode(address.getPostalCode());
			addressLog.setProvince(address.getProvince());
			addressLog.setState(address.getState());
			addressLog.setTel(address.getTel());
			addressLog.setTownship(address.getTownship());
			addressLog.setWard(address.getWard());
			addressLog.setWebSite(address.getWebSite());
			addressLog.setZip(address.getZip());
			addressLog.setEntryMsgIdOid(entryMsgIdOid);
			addressLog.setEntryMsgSeqNo(entryMsgSeqNo);
			addressLog.setApproveMsgIdOid(approveMsgIdOid);
			addressLog.setApproveMsgSeqNo(approveMsgSeqNo);
			addressLog.setCsdAccIdOid(csdAccIdOid);
			addressLog.setUpdMbrIdOid(updMbrId);
			addressLog.setOpDate(new MKKDateTime().getDateTime());
			addressLog.setEntryDate(entryDate);
			addressLog.setTaxOffice(taxOffice);
			addressLog.setSendMember(sendMember);
			if (StringUtils.isNotBlank(address.getTownship())) {
				County county = new CountyModel().findCountyByCode(address.getTownship());
				if (county != null)
					addressLog.setCountyCodeOId(county.getObjid());
			}
			
			EntityUtil.saveOrUpdateEntity(addressLog);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @return
	 * @throws KSPException
	 */
	private static boolean isMbrAuthContactsIY(String mbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select mbradd from MbrAuthContacts mbradd where  mbradd.mbrIdOid = :mbrOid and mbradd.communicationType = 'IY' ");
			query.setParameter(QUERY_PARAM_MBR_OID, mbrIdOid);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

}