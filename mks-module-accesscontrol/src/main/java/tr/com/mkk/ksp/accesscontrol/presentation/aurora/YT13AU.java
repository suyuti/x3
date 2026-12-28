/*
 * Created on 03.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTUSERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PORTAL_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANICI_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TC_KIMLIK_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMSILCI_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMSILCI_KODU_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USER_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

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
import tr.com.mkk.ksp.accesscontrol.orm.AgentType;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserFields;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateLogs;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;


/**
 * YT10 Kullanıcı/Güncelleme Ekranı
 * 
 * @author bsavurur, msurav, cparlak ,otortop
 * 
 */
public class YT13AU extends AuroraScreenUI {

	/**
	 * Yeni Kullanıcı Ekleme Service: MKK_YT10_CREATE_USER
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT13_APPROVE)
	public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag 		= new CSBag();
		int orderIndex 		= 1;
		int selectedRow 	= 0;
		String temsilciKodu = "";
		
		try {
			String selection = inBag.get(PARAM_KEY_SELECTION).toString();

			SP spin 		= new SP();
			SP spService 	= new SP();
			CSSession csSession =  CSSession.getSession();  
			String purpose 	= "";
			String name 	= "";
			String userCode = "";
			String coreUserName = csSession.getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
			
			if (selection.equals(PARAM_KEY_ENTER))
				purpose = AccessControlConstants.PURPOSE_APPROVE_NEW_USER;
			else if (selection.equals(PARAM_KEY_CANCEL))
				purpose = AccessControlConstants.PURPOSE_APPROVE_DELETE_USER;
			else if (selection.equals(PARAM_KEY_UPDATE))
				purpose = AccessControlConstants.PURPOSE_APPROVE_UPDATE_USER;

			int islemSayisi = 0;

			for (int i = 0; i < inBag.getSize(PARAM_KEY_ITABLE); ++i) {
				if (inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SELECT).toBoolean()) {
					islemSayisi++;
					selectedRow = i;
				}
			}
		
			if (islemSayisi > 1 && selection.equals(PARAM_KEY_ENTER)) 
				ExceptionHandler.throwCSException("Kullanıcı tanımlama onay işleminde birden fazla kayıt onaylanamaz.");
			
			String mbrUserType = AccessControlUtil.getMemberUser(coreUserName).getMbrUserType().getUserMbrType();
			
			if (mbrUserType.equals(KSPConstants.MKK_KULLANICISI) && coreUserName.equals(inBag.get(PARAM_KEY_ITABLE, selectedRow, PARAM_KEY_ENTUSERCODE).toString()))
				throw new KSPException(ErrorConstants.U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");
			
			
			String selectedMbr = "";
			if (islemSayisi == 1 && selection.equals(PARAM_KEY_ENTER)) {
				selectedMbr = inBag.get(PARAM_KEY_ITABLE, selectedRow, PARAM_KEY_MBR_ID).toString();
				temsilciKodu = inBag.get(PARAM_KEY_ITABLE, selectedRow, PARAM_KEY_TEMSILCI_KODU_ID).toString();
				outBag.put("SELECTED_MEMBER", selectedMbr);
			}
			else
				outBag.put("SELECTED_MEMBER", selectedMbr);

			SP spout = createMessage(inBag, KSPConstants.YETKI, purpose);

			// Use the Message Processing
			spin.putAll(spout);

			spin.put("RECEIVER", 		"MKK");
			spin.put(PARAM_KEY_SENDER, 	CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			spin.put("SENDER_MEMBER", 	CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());

			StringBuilder errMsg = new StringBuilder();
			boolean islemVarmi = false;

			for (int i = 0; i < inBag.getSize(PARAM_KEY_ITABLE); ++i) {

				if (inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SELECT).toBoolean() && !inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MBR_ID).toString().equals("")) {
					
					islemVarmi 	= true;
					name 		= inBag.get(PARAM_KEY_ITABLE, i, "NAME").toString() + " " + inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SURNAME).toString();
					userCode 	= inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_USER_CODE).toString();
					
					spin.put(PARAM_KEY_OBJID, 								inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_OP_TYPE, 							selection);
					spin.put(PARAM_KEY_SENDER, 								coreUserName);
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_APPROVE_USER_ENTRIES);

					orderIndex++;
					
					try {
						if (selection.equals(PARAM_KEY_ENTER))
							spService = ServiceExecuter.execute(spin);
						else
							ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						if (selection.equals(PARAM_KEY_ENTER))
							errMsg.append(name + ":" + e.getMessage() + "\n");
						else
							errMsg.append(userCode + ":" + e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) 
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
			
			if (errMsg.length() > 0)
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			
			spout.putAll(spService);
			// populate the outbag
			if (!selection.equals(PARAM_KEY_ENTER))
				createSuccessScreenMessage(outBag, spout.getAsString("MESSAGE_ID"));
			else {
				createScreenMessage(outBag, spService.getAsString(PARAM_KEY_KULLANICI_KODU) + " " + "kullanıcısı başarıyla yaratıldı.");
				outBag.put(PARAM_KEY_KULLANICI_KODU, spService.getAsString(PARAM_KEY_KULLANICI_KODU));
				outBag.put("YT14_EKRANINAYONLEN", "1");
				outBag.put(PARAM_KEY_TEMSILCI_KODU_ID, temsilciKodu);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Oid'si verilen kullanıcıya ilişkin bilgileri döner Service: MKK_YT10_GET_USER_INFO
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT13_GET_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT13_GET_ENTRY_LIST)
	public static CSBag getEntryList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			String selection = inBag.get(PARAM_KEY_SELECTION).toString();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select usr                                 ");
			queryBuilder.append("     from MbrUserUpdateEntries usr            ");
			queryBuilder.append("    where usr.opType =:opType                 ");
			queryBuilder.append("      and usr.opStat=:opStat                  ");
			
			boolean isMbrIdValid = !(inBag.get(PARAM_KEY_MBR_ID) == null || inBag.get(PARAM_KEY_MBR_ID).toString().equals(""));
						
			if(isMbrIdValid)
				queryBuilder.append("  and usr.mbrIdOid =:mbrIdOid             ");
			
			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, inBag.get(PARAM_KEY_USER_CODE).toString());
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			
			MbrUser mbrUser = null;
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				mbrUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
			
			boolean isMbrUserCodeOidValid = !(inBag.get(PARAM_KEY_USER_CODE) == null || inBag.get(PARAM_KEY_USER_CODE).toString().equals("") || mbrUser == null);
			
			if (isMbrUserCodeOidValid)
				queryBuilder.append("  and usr.mbrUserCodeOid =:mbrUserCodeOid ");
			
			Query<MbrUserUpdateEntries> query = session.createQuery(queryBuilder.toString());
			
			String memberObjId = "";
			if(isMbrIdValid) {
				memberObjId = getMemberById(inBag.get(PARAM_KEY_MBR_ID).toString(), KSPConstants.SENDER);
				query.setParameter(QUERY_PARAM_MBR_ID_OID, memberObjId);
			}

			if (isMbrUserCodeOidValid)
				query.setParameter(QUERY_PARAM_MBR_USER_CODE_OID, mbrUser.getObjid());
			
			if (selection.equals(PARAM_KEY_ENTER))
				query.setParameter(QUERY_PARAM_OP_TYPE, AccessControlConstants.OP_ENTER);
			
			if (selection.equals(PARAM_KEY_UPDATE))
				query.setParameter(QUERY_PARAM_OP_TYPE, AccessControlConstants.OP_UPDATE);
			
			if (selection.equals(PARAM_KEY_CANCEL))
				query.setParameter(QUERY_PARAM_OP_TYPE, AccessControlConstants.OP_CANCEL);
			
			query.setParameter(QUERY_PARAM_OP_STAT, AccessControlConstants.STATUS_ENTER);
			
			List<MbrUserUpdateEntries> list = query.list();
			for (int k = 0; k < list.size(); k++) {
				
				MbrUserUpdateEntries userUpEntry = list.get(k);
				SP memberSp = new SP();
				memberSp.put("OID", userUpEntry.getMbrIdOid());
				memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memberSp = ServiceExecuter.execute(memberSp);
				
				outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_MBR_ID, memberSp.getAsString(PARAM_KEY_MBR_ID));
				
				if (null != userUpEntry.getMbrUserCodeOid()) {
					MbrUser mu = session.get(MbrUser.class, userUpEntry.getMbrUserCodeOid());
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_USER_CODE, mu.getMbrUsercode());
				}
				
				if (selection.equals(PARAM_KEY_CANCEL)) {
					MbrUser user = session.get(MbrUser.class, userUpEntry.getMbrUserCodeOid());
					MKKCertificate cert = AccessControlUtil.getMkkCertificateByUserCode(user.getMbrUsercode());
					
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_OBJID, 			userUpEntry.getObjid());
					outBag.put(PARAM_KEY_OTABLE, k, "DEPARTMAN", 				userUpEntry.getDepartmentInfo() != null ? userUpEntry.getDepartmentInfo().getObjid() : "");
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_IS_PORTAL_USER, 	userUpEntry.getPortalUser().equals(KSPConstants.EVET) ? "1" : "0");
					outBag.put(PARAM_KEY_OTABLE, k, "USER_TYPE", 				user.getMbrUserType().getUserMbrType());
					outBag.put(PARAM_KEY_OTABLE, k, "NAME", 					user.getFirstName());
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_SURNAME, 			user.getLastName());
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_TEMSILCI_KODU, 	StringUtils.isNotEmpty(user.getAgentTypeOid()) ? CacheHelper.getCacheByOid(user.getAgentTypeOid(), AgentType.class).getAgentType() : "");
					outBag.put(PARAM_KEY_OTABLE, k, "OP_STAT", 					user.getOpStat() + Tools.defaultEmptyIfNull(user.getOpStatSubType()));
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_TC_KIMLIK_NO, 	Tools.defaultEmptyIfNull(user.getMernis()));
					outBag.put(PARAM_KEY_OTABLE, k, "CEP_NO", 					user.getTel());
					outBag.put(PARAM_KEY_OTABLE, k, "EMAIL", 					user.getEmail());
					outBag.put(PARAM_KEY_OTABLE, k, "ENTUSERCODE", 				userUpEntry.getEntMbrUserCode().getMbrUsercode());
					outBag.put(PARAM_KEY_OTABLE, k, "ENT_DATE", 				userUpEntry.getEntranceDate());
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_CERT_ID, 			cert != null ? cert.getSerialNo() : "");
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_MBR_TITLE, 		cert != null ? cert.getKurumAdi() : "");
					outBag.put(PARAM_KEY_OTABLE, k, "TIP", 						getCertificateType(user.getAgentTypeOid()));
				}
				else if (selection.equals(PARAM_KEY_UPDATE) || selection.equals(PARAM_KEY_ENTER)) {
					AgentType agentType = null;
					boolean isUserUpEntry = StringUtils.isNotEmpty(userUpEntry.getAgentTypeOid());
					if(isUserUpEntry)
						agentType = CacheHelper.getCacheByOid(userUpEntry.getAgentTypeOid(), AgentType.class);

					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_OBJID, 			userUpEntry.getObjid());
					outBag.put(PARAM_KEY_OTABLE, k, "DEPARTMAN", 				userUpEntry.getDepartmentInfo() != null ? userUpEntry.getDepartmentInfo().getObjid() : "");
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_IS_PORTAL_USER, 	userUpEntry.getPortalUser().equals(KSPConstants.EVET) ? "1" : "0");
					outBag.put(PARAM_KEY_OTABLE, k, "USER_TYPE", 				userUpEntry.getMbrUserType().getUserMbrType());
					outBag.put(PARAM_KEY_OTABLE, k, "NAME", 					userUpEntry.getFirstName());
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_SURNAME, 			userUpEntry.getLastName());
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_TEMSILCI_KODU, 	isUserUpEntry ? agentType.getAgentType() 	: "");
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_TEMSILCI_KODU_ID, isUserUpEntry ? agentType.getObjid() 		: "");
					outBag.put(PARAM_KEY_OTABLE, k, "OP_STAT", 					userUpEntry.getMbrUserOpStat());
					outBag.put(PARAM_KEY_OTABLE, k, "ISLEM_YAPAMAMA_NEDENI", 	Tools.defaultEmptyIfNull(userUpEntry.getMbrUserOpStatSubType()));
					outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_TC_KIMLIK_NO, 	Tools.defaultEmptyIfNull(userUpEntry.getMernis()));
					
					if (selection.equals(PARAM_KEY_UPDATE))
						outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_MBR_TITLE, 	userUpEntry.getTitle());
					else
						outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_MBR_TITLE, 	userUpEntry.getMbrTitle());
					
					if (userUpEntry.getCertIdOid() != null) {
						MKKCertificate cert = session.get(MKKCertificate.class, userUpEntry.getCertIdOid());
						outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_CERT_ID, 		cert.getSerialNo());
					}
					else if (selection.equals(PARAM_KEY_UPDATE)) {
						
						MbrUser user = session.get(MbrUser.class, userUpEntry.getMbrUserCodeOid());
						MKKCertificate cert = AccessControlUtil.getMkkCertificateByUserCode(user.getMbrUsercode());
						
						if (cert != null) {
							outBag.put(PARAM_KEY_OTABLE, k, PARAM_KEY_CERT_ID,	cert.getSerialNo());
							outBag.put(PARAM_KEY_OTABLE, k, "TIP", 				cert.getTip());
						}
					}

					outBag.put(PARAM_KEY_OTABLE, k, "CEP_NO", 					userUpEntry.getTel());
					outBag.put(PARAM_KEY_OTABLE, k, "EMAIL", 					userUpEntry.getEmail());
					outBag.put(PARAM_KEY_OTABLE, k, "ENTUSERCODE", 				userUpEntry.getEntMbrUserCode().getMbrUsercode());
					outBag.put(PARAM_KEY_OTABLE, k, "ENT_DATE", 				userUpEntry.getEntranceDate());
					outBag.put(PARAM_KEY_OTABLE, k, "TIP", 						getCertificateType(userUpEntry.getAgentTypeOid()));
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * mbr-user tablosundan ilgili id ye ait bilgileri ebml için hazırlar.
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT13_GET_USER_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT13_GET_USER_INFO)
	public static CSBag getUserInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		 
		try {
			Session session = HibernateUtil.getSession();

			MKKCertificate cert = null;
			String certSerialNo = "";
			String agentType = "";

			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, inBag.get(PARAM_KEY_USER_CODE).toString());
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			MbrUser user = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
			String opStat 			= null != user.getOpStat() 			? user.getOpStat() 			: "";
			String opStatSubType 	= null != user.getOpStatSubType() 	? user.getOpStatSubType() 	: "";
			
			outBag.put("KURUM_OID", 			user.getMbrIdOid());
			outBag.put("KULLANICI_TIPI", 		user.getMbrUserType().getUserMbrType());	
			outBag.put("ISLEM_DURUMU", 			getTransactionStatus(opStat));
			outBag.put("ISLEM_YAPAMAMA_NEDENI", getTransactionReason(opStatSubType));
			outBag.put("AD", 					user.getFirstName());
			outBag.put(PARAM_KEY_SOYAD, 		user.getLastName());
			outBag.put("UNVAN", 				user.getTitle());
			outBag.put("CEP", 					user.getTel());
			outBag.put(PARAM_KEY_TC_KIMLIK_NO, 	Tools.defaultEmptyIfNull(user.getMernis()));
			
			cert = AccessControlUtil.getMkkCertificateByUserCode(user.getMbrUsercode());
			
			/** Sertifika icin manuel kontrol */
			if (null != cert)
				certSerialNo = cert.getSerialNo();
			
			/** Temsilci kodu manuel kontrol temsilci kodu degeri 2 dir */
			if (null != user.getAgentTypeOid())
				agentType = CacheHelper.getCacheByOid(user.getAgentTypeOid(), AgentType.class).getAgentType();

			outBag.put("EMAIL_ADRESI",		 	user.getEmail());
			outBag.put("SERTIFIKA_ID", 			certSerialNo);
			outBag.put("TEMSILCI_TURU", 		agentType);
			outBag.put(PARAM_KEY_IS_PORTAL_USER,user.getPortalUser().equals(KSPConstants.EVET) ? KSPConstants.EVET_TEXT : KSPConstants.HAYIR_TEXT);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MBR user logs tablosundan ilgili update oid e göre güncellenen verileri get()irir.
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT13_GET_USER_UPDATE_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT13_GET_USER_UPDATE_INFO)
	public static CSBag getUserUpdateInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select logs                                            ");
			queryBuilder.append("     from MbrUserUpdateLogs as logs                       ");
			queryBuilder.append("    where logs.mbrUserUpdateEntriesOid =:mbrUserUpdateOid ");
			
			Query<MbrUserUpdateLogs> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrUserUpdateOid", inBag.get(PARAM_KEY_USER_OID).toString());
			List<MbrUserUpdateLogs> list = query.list();
			
			List<MbrUserFields> mbrUserFieldList = CacheHelper.getCacheAllListByCacheName(MbrUserFields.class);	
			
			String field 	= "";
			String fieldOid = "";
			String newValue = "";

			MKKCertificate cert = null;
			for (int i = 0; i < list.size(); i++) {
				MbrUserUpdateLogs logs = list.get(i);
				
				for (MbrUserFields mbrUserFields : mbrUserFieldList) {
					
					field = mbrUserFields.getKeyCode();
					fieldOid = mbrUserFields.getObjid();
					
					if (fieldOid.equals(logs.getMbrUserFieldsOid())) {
						newValue = "";
						if (null == logs.getNewValue() && null == logs.getOldValue())
							continue;
						if (null == logs.getNewValue() && null != logs.getOldValue())
							newValue = "Silinmiştir";
						if (null != logs.getNewValue()) {
							newValue = logs.getNewValue();
							
							if (AccessControlConstants.CERT_CODE_OID.equals(logs.getMbrUserFieldsOid()) && !"".equals(newValue)) {
								cert = session.get(MKKCertificate.class, newValue);
								newValue = cert.getSerialNo();
							}
							
							/** Temsilci kodu manuel kontrol dir */
							if (AccessControlConstants.AGENT_TYPE_OID.equals(logs.getMbrUserFieldsOid()) && !"".equals(newValue)) {
								newValue = CacheHelper.getCacheByOid(newValue, AgentType.class).getAgentType();
							}
							
							/** Kullanıcı durumu kontrol */
							if (AccessControlConstants.OP_STAT.equals(logs.getMbrUserFieldsOid()) && !"".equals(newValue)) {
								newValue = getTransactionStatus(newValue);
							}

							/** İşlem Yapamama Kontrol */
							if (AccessControlConstants.REASON.equals(logs.getMbrUserFieldsOid()) && !"".equals(newValue)) {
								newValue = getTransactionReason(newValue);
							}
							
							if (AccessControlConstants.PORTAL_USER.equals(logs.getMbrUserFieldsOid()) && !"".equals(newValue)) {
								newValue = KSPConstants.EVET.equals(newValue) ? KSPConstants.EVET_TEXT : KSPConstants.HAYIR_TEXT;
							}

						}
						outBag.put(field + "_NEW", newValue);
					}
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
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT13_REFUSE)
	public static CSBag refuse(CSBag inBag) throws CSException {
		CSBag outBag 	= new CSBag();
		int orderIndex 	= 1;
		
		try {
			String selection = inBag.get(PARAM_KEY_SELECTION).toString();
			
			SP spin 		= new SP();
			SP spService 	= new SP();
			String purpose 	= "";
			
			if (selection.equals(PARAM_KEY_ENTER))
				purpose = AccessControlConstants.PURPOSE_REFUSE_REVOKE_PRIVILEGE;
			else if (selection.equals(PARAM_KEY_CANCEL))
				purpose = AccessControlConstants.PURPOSE_REFUSE_DELETE_USER;
			else if (selection.equals(PARAM_KEY_UPDATE))
				purpose = AccessControlConstants.PURPOSE_REFUSE_UPDATE_USER;

			SP spout = createMessage(inBag, KSPConstants.YETKI, purpose);

			spin.putAll(spout);

			spin.put("RECEIVER",		"MKK");
			spin.put(PARAM_KEY_SENDER,	CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			spin.put("SENDER_MEMBER", 	CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());

			StringBuilder errMsg 	= new StringBuilder();
			boolean islemVarmi 		= false;
			String coreUserName 	= CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
			
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ITABLE); ++i) {
				
				if (inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SELECT).toBoolean() && !inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MBR_ID).toString().equals("")) {
					islemVarmi = true;

					String mbrUserType = AccessControlUtil.getMemberUser(coreUserName).getMbrUserType().getUserMbrType();

					if (mbrUserType.equals(KSPConstants.MKK_KULLANICISI) && coreUserName.equals(inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ENTUSERCODE).toString()))
						throw new KSPException(ErrorConstants.U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");

					spin.put(PARAM_KEY_OBJID, 								inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_OP_TYPE, 							selection);
					spin.put(PARAM_KEY_SENDER, 								coreUserName);
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_REFUSE_USER_ENTRIES);
					
					orderIndex++;
					
					errMsg.append(accessControlRefuseUserEntriesWithErrorMessage(spin));
				}
			}
			
			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");

			if (errMsg.length() > 0)
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));

			spout.putAll(spService);
			createScreenMessage(outBag, "İşleminiz başarıyla tamamlandı.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param 	inBag
	 * @throws 	CSException
	 */
	public static void validateNewUser(CSBag inBag) throws CSException {

		if (inBag.get("KULLANICI_TIPI").toString().equals(""))
			ExceptionHandler.throwCSException("Kullanıcı Tipi alanı dolu olmalıdır.");

		if (inBag.get("UYRUK").toString().equals("TR")) {

			if (inBag.get("CERT_TYPE").toString().equals(KSPConstants.MKK_SISTEM_SERTIFIKA)) {
				if (inBag.get("UNVAN").toString().equals(""))
					ExceptionHandler.throwCSException("Sistem kullanıcıları için 'UNVAN' alanı dolu olmalıdır.");
				if (!(inBag.get("AD").toString().equals("") && inBag.get(PARAM_KEY_SOYAD).toString().equals("") && inBag.get(PARAM_KEY_TC_KIMLIK_NO).toString().equals("")))
					ExceptionHandler.throwCSException("Sistem kullanıcıları için 'AD', 'SOYAD', 'TC KİMLİK NO' alanları boş olmalıdır.");
			}
			else {
				if (inBag.get("AD").toString().equals(""))
					ExceptionHandler.throwCSException("Yerli Kullanıcılar için 'AD' alanı dolu olmalıdır.");
				if (inBag.get(PARAM_KEY_SOYAD).toString().equals(""))
					ExceptionHandler.throwCSException("Yerli Kullanıcılar için 'SOYAD' alanı dolu olmalıdır.");
				if (inBag.get(PARAM_KEY_TC_KIMLIK_NO).toString().equals("") || inBag.get(PARAM_KEY_TC_KIMLIK_NO).toString().length() < 11)
					ExceptionHandler.throwCSException("Yerli Kullanıcılar için 'TC_KIMLIK_NO' alanı dolu olmalıdır ve 11 haneden oluşmalıdır.");
			}

		}
		else {
			if (inBag.get("AD").toString().equals(""))
				ExceptionHandler.throwCSException("Yabancı Kullanıcılar için 'AD' alanı dolu olmalıdır.");
			if (inBag.get(PARAM_KEY_SOYAD).toString().equals(""))
				ExceptionHandler.throwCSException("Yabancı Kullanıcılar için 'SOYAD' alanı dolu olmalıdır.");
		}
	}
	
	/**
	 * 
	 * @param 	agentTypeOid
	 * @return
	 */
	private static String getCertificateType(String agentTypeOid) {
		String certificaType = "";
		
		if(StringUtils.isNotBlank(agentTypeOid)) {
			if(agentTypeOid.equals(KSPConstants.SUNUCU_SERTIFIKASI))
				certificaType = KSPConstants.CERTIFICATE_TYPE_SISTEM;
			else
				certificaType = KSPConstants.CERTIFICATE_TYPE_KISISEL;
		}
		
		return certificaType;
	}
	
	/**
	 * 
	 * @param 	opStat
	 * @return
	 */
	private static String getTransactionStatus(String opStat) {
		String transactionStatus = "";
		
		if(KSPConstants.AKTIF.equals(opStat))
			transactionStatus = "Aktif";
		else if(KSPConstants.PASIF.equals(opStat))
			transactionStatus = "Pasif";
		else if(KSPConstants.ISLEM_YAPAMAZ.equals(opStat))
			transactionStatus = "İşlem Yapamaz";
		
		return transactionStatus;
	}
	
	/**
	 * 
	 * @param 	opStat
	 * @return
	 */
	private static String getTransactionReason(String opStat) {
		String transactionReason = "";
		
		if(KSPConstants.ISLEM_YAPAMAZ_IA.equals(opStat))
			transactionReason = "Temsilci İptali";
		else if(KSPConstants.ISLEM_YAPAMAZ_SS.equals(opStat))
			transactionReason = "Süresi Dolan Sertifika";
		else if(KSPConstants.ISLEM_YAPAMAZ_SB.equals(opStat))
			transactionReason = "Sertifikası Boşa Çıkarılmış";
		else if(KSPConstants.SERTIFIKA_ASKIDA.equals(opStat))
			transactionReason = "Sertifikası Askıda";
		else if(KSPConstants.SERTIFIKA_IPTAL_EDILMIS.equals(opStat))
			transactionReason = "Geçerisiz Sertifika";
		
		return transactionReason;
	}
	
	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	private static String accessControlRefuseUserEntriesWithErrorMessage(SP spin) throws KSPException {
		String errorMessage = "";
		
		try {
			ServiceExecuter.executeInNewTx(spin);
		}
		catch (KSPException e) {
			errorMessage = (": " + e.getMessage() + "\n");
		}
		
		return errorMessage;
	}
	
	/**
	 * 
	 * @param 	investorMember
	 * @param 	senderType
	 * @return
	 * @throws 	KSPException
	 */
	private static String getMemberById(String investorMember, String senderType) throws KSPException {
		String objid = AccessControlUtil.getMemberOid(investorMember);

		if (StringUtils.isEmpty(objid)) {
			if (senderType.equals(KSPConstants.SENDER))
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { investorMember });
			else if (senderType.equals(KSPConstants.RECEIVER))
				throw new KSPException(ErrorConstants.U052_errorCode, "Alan Üye kodu tanımlı olmalıdır.", new String[] { investorMember });
		}
		
		return objid;
	}

}
