/*
 * Created on 26.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.member.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BANK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_STATUS_DESC;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_AKTIF;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_ASKIYA_ALINASI;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_AYRILMA_TALEBI;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_BIRLESME;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_DIGER;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_GECICI_KAPALI;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_IFLAS;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_ITFA;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_KAPALI;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_KAPALI_UYE_DEV;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_KAYDI_SIS_CIKIS;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_KURUM_TALEBI;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_LISANS_IPTAL;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_PAZARDAN_MEN;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_SART_YITIRME;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_SPK;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_SPK_81;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_SURE_DOLMASI;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_TASFIYE;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_TED_TASFIYE;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_UYELIK_IPTALI;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_UYE_DEGIL;
import static tr.com.mkk.ksp.member.internal.MemberConstants.MEMBER_STATUS_DESC_YETKI_IPTAL;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.CertifiedMember;
import tr.com.mkk.ksp.member.orm.MbrBankDetails;
import tr.com.mkk.ksp.member.orm.MbrBicCode;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.MbrMicDef;
import tr.com.mkk.ksp.member.orm.MbrNote;
import tr.com.mkk.ksp.member.orm.MbrTypesClass;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberStatus;
import tr.com.mkk.ksp.member.orm.MemberStatusDesc;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 *
 */
public class TU10AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	private static final String BANK_VALIDATION_MSG_PREFIX = "Banka Bilgileri Tablosunda ";
	private static final String CODE_VALIDATION_MSG_PREFIX = "Borsa ve Takas Kodları Tablosunda ";
	
	// ---------------------------------------------------------- AURORA SERVICES ----------------------------------------------------------
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM20_SAVE_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM20_SAVE_000)
	public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		// Seperate records that will be inserted,deleted and updated
		try {
			Session session = HibernateUtil.getSession();
			
			String purpose = "";
			if (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("G"))
				purpose = MemberConstants.MSG_PURPOSE_NEW_MEMBER_ENTRY;
			else if (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("D"))
				purpose = MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_ENTRY;
			else if (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("I"))
				purpose = MemberConstants.MSG_PURPOSE_DELETE_MEMBER_ENTRY;

			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.UYE, purpose);

			String msgFuncOid = MemberUtil.getMessageFunctionOid(purpose);
			spIn.put(PARAM_KEY_MSG_FUNC_OID, msgFuncOid);

			String sdrUserOid = MemberUtil.getDefinedUserSP(spIn.getAsString(PARAM_KEY_SENDER)).getAsString(PARAM_KEY_USER_OID);
			spIn.put(PARAM_KEY_SDR_USER_OID, sdrUserOid);

			validate(inBag);
			
			inBag = combineAuthorities(inBag);

			int indexMerkezBic = 0;

			if (inBag.getSize(PARAM_KEY_BIC_CODE_LIST) > 0) {
				for (int i = 0; i < inBag.getSize(PARAM_KEY_BIC_CODE_LIST); i++) {
					if (StringUtils.isBlank(inBag.get(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_BIC_CODE).toString()) || StringUtils.isBlank(inBag.get(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_CB_FLAG).toString()))
						throw new KSPException(KTE71_errorCode, "Girilen BIC kodu geçerli olmalıdır.");

					if (inBag.get(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_CB_FLAG).toString().equals(MemberConstants.BIC_FLAG_MERKEZ))
						indexMerkezBic++;
					
					if (!"".equals(inBag.get(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_BIC_CODE).toString()) && inBag.get(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_BIC_CODE).toString().length() < 8)
							throw new KSPException(U108_errorCode, "BIC Kodu minimum 8 maksimum 11 alfanümerik karakterden oluşmalıdır.");
				}
			}

			if (indexMerkezBic > 1)
				throw new KSPException(ErrorConstants.U111_errorCode);

			SPUtil.copyCSBagIntoSP(inBag, spIn);
			
			MemberType mbrType = session.get(MemberType.class, inBag.get("TYPECODE").toString());
			spIn.put(PARAM_KEY_TYPECODE, mbrType.getMbrTypeCode());
			spIn.put(PARAM_KEY_TYPE_OID, mbrType.getObjid());
			if (!inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("I") && spIn.get("IT_OSBA").toBoolean() && StringUtils.isEmpty(spIn.getAsString(PARAM_KEY_FINANCE_CODE)))
				ExceptionHandler.throwCSException("İhraç türü ÖSBA seçili ise Finansman Konusu alanı dolu olmalıdır.");

			MemberStatusDesc msd = session.get(MemberStatusDesc.class, spIn.getAsString(PARAM_KEY_MBR_STATUS_DESC_SUBDESC));
			if (StringUtils.equals(spIn.getAsString(PARAM_KEY_CLASSCODE), MemberConstants.MBR_CLASS_EKK)
					&& StringUtils.equals(spIn.getAsString(PARAM_KEY_MBR_STATUS_CODE), KSPConstants.MEMBER_STATUS_ACTIVE)
					&& !StringUtils.equals(msd.getMemberStatusDesc(), MEMBER_STATUS_DESC_AKTIF))
				ExceptionHandler.throwCSException("Üye Türü EKK, Üye Statüsü Aktif ise Üye statü açıklaması Aktif olmalıdır. ");
			
			if (StringUtils.equals(spIn.getAsString(PARAM_KEY_CLASSCODE), MemberConstants.MBR_CLASS_EKK)
					&& StringUtils.equals(spIn.getAsString(PARAM_KEY_MBR_STATUS_CODE), KSPConstants.MEMBER_STATUS_END_MEMBERSHIP)
					&& !StringUtils.equals(msd.getMemberStatusDesc(), MEMBER_STATUS_DESC_DIGER))
				ExceptionHandler.throwCSException("Üye Türü EKK, Üye StatüsüÜyeliği Sona Ermiş ise Üye statü açıklaması Diğer olmalıdır. ");
			
			if (StringUtils.equals(spIn.getAsString(PARAM_KEY_CLASSCODE), MemberConstants.MBR_CLASS_EKK)
					&& StringUtils.equals(spIn.getAsString(PARAM_KEY_MBR_STATUS_CODE), KSPConstants.MEMBER_STATUS_CLOSED_OTHER)
					&& (!StringUtils.equals(msd.getMemberStatusDesc(), MEMBER_STATUS_DESC_DIGER)
							|| !StringUtils.equals(msd.getMemberStatusDesc(), "Tasfiye/Borsa Pazarlarından Sürekli İhraç")
							|| !StringUtils.equals(msd.getMemberStatusDesc(), "İflas/Borsa Pazarlarından Sürekli İhraç")))
				ExceptionHandler.throwCSException("Üye Türü EKK, Üye Statüsü Geçici Kapalı-Diğer ise Üye statü açıklaması Diğer, Tasfiye/Borsa Pazarlarından Sürekli İhraç veya İflas/Borsa Pazarlarından Sürekli İhraç olmalıdır. ");

			spIn.put(PARAM_KEY_ORDER_INDEX, 1);

			if (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("G")) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_NEW_MEMBER_ENTRY);
			}
			else if (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("D")) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MEMBER_ENTRY);
			}
			else if (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("I")) {
				spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_MEMBER_ENTRY);
			}

			ServiceExecuter.execute(spIn);

			String screenMessage = "";
			if (purpose.equals(MemberConstants.PURPOSE_NEW_MEMBER))
				screenMessage = "Mesajınız " + spIn.getAsString(PARAM_KEY_MESSAGE_ID) + " Referans Numarası ile Kaydedilmiştir. Veri Tabanı Grubuna Tanımlanan Üyenin Açıklamasının Bildirilmesi Gerekmektedir";
			else
				screenMessage = "Mesajınız " + spIn.getAsString(PARAM_KEY_MESSAGE_ID) + " Referans Numarası ile Kaydedilmiştir.";

			createScreenMessage(outBag, screenMessage);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM20_GETMBRINFO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM20_GETMBRINFO_000)
	public static CSBag getMbrInfo(CSBag inBag) throws CSException {
		String oid = inBag.get(PARAM_KEY_MBR_ID_OID).toString();
		CSBag outBag = new CSBag();
		Iterator<?> setIterator = null;
		try {
			Session session = HibernateUtil.getSession();
			
			Member member = session.get(Member.class, oid);
			String classCode = member.getMemberClass().getMbrClassCode();
			String typeCode = member.getMemberType().getMbrTypeCode();
			outBag.put(PARAM_KEY_MBR_ID, member.getMbrId());
			outBag.put(PARAM_KEY_COUNTRY, member.getCountryCodeOid());
			outBag.put(PARAM_KEY_CLASSCODE, classCode);
			outBag.put(PARAM_KEY_TYPECODE, member.getMemberType().getObjid());
			String mbrStatusCode = null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusCode() : "";
			String mbrStatusDescSubDesc = null != member.getMemberStatusDesc() ? member.getMemberStatusDesc().getObjid() : "";
			outBag.put(PARAM_KEY_MBR_STATUS_CODE, mbrStatusCode);
			outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, mbrStatusDescSubDesc);
			outBag.put(PARAM_KEY_CITIZEN, member.getCountryCodeOid() != null ? CacheHelper.getCacheByOid(member.getCountryCodeOid(), Country.class).getCountryCode() : "");
			outBag.put(PARAM_KEY_SECTORCODE, member.getSector().getSectorCode());
			outBag.put(PARAM_KEY_SUBSECTORCODE, member.getSubSector().getSubSectorCode());

			outBag.put(PARAM_KEY_PROCESS_STATUE, member.getMbrOpStat());
			outBag.put(PARAM_KEY_LEI, member.getLei());

			outBag.put(PARAM_KEY_CUSTD_CLASS, member.getCustdClass());
			outBag.put(PARAM_KEY_CUSTD_CLASS_YABANCI, separateCustdClass(member.getCustdClass(), PARAM_KEY_CUSTD_CLASS_YABANCI));
			outBag.put(PARAM_KEY_CUSTD_CLASS_PORTFOY, separateCustdClass(member.getCustdClass(), PARAM_KEY_CUSTD_CLASS_PORTFOY));
			outBag.put(PARAM_KEY_CUSTD_CLASS_GENEL  , separateCustdClass(member.getCustdClass(), PARAM_KEY_CUSTD_CLASS_GENEL));
			outBag.put(PARAM_KEY_CUSTD_CLASS_DIGER  , separateCustdClass(member.getCustdClass(), PARAM_KEY_CUSTD_CLASS_DIGER));
			outBag.put(PARAM_KEY_CUSTD_CLASS_TEST   , separateCustdClass(member.getCustdClass(), PARAM_KEY_CUSTD_CLASS_TEST));
			outBag.put(PARAM_KEY_CUSTD_CLASS_SINIRLI, separateCustdClass(member.getCustdClass(), PARAM_KEY_CUSTD_CLASS_SINIRLI));
			outBag.put(PARAM_KEY_CUSTD_CLASS_ELUS   , separateCustdClass(member.getCustdClass(), PARAM_KEY_CUSTD_CLASS_ELUS));

			outBag.put(PARAM_KEY_PORTAL, member.getPortal());
			outBag.put(PARAM_KEY_FINANCE_CODE, member.getFinanceCodeOid() == null ? "" : MemberUtil.getFinanceCodeByCodeOrOid("", member.getFinanceCodeOid()).getFinanceCode());
			outBag.put(PARAM_KEY_MT535, member.getMt535());
			outBag.put(PARAM_KEY_DATE_TABLE, 0, PARAM_KEY_MKK_REG_DATE    , (null != member.getMkkRegDate())    ? new MKKDateTime(member.getMkkRegDate()).toString() : "");
			outBag.put(PARAM_KEY_DATE_TABLE, 0, PARAM_KEY_MBR_CANCEL_DATE , (null != member.getMbrCancelDate()) ? new MKKDateTime(member.getMbrCancelDate()).toString() : "");
			outBag.put(PARAM_KEY_DATE_TABLE, 0, PARAM_KEY_MKK_EXIT_DATE   , (null != member.getMkkExitDate())   ? new MKKDateTime(member.getMkkExitDate()).toString() : "");
			outBag.put(PARAM_KEY_DATE_TABLE, 0, PARAM_KEY_YKK_DATE        , (null != member.getYkkDate())       ? new MKKDateTime(member.getYkkDate()).toString() : "");
			outBag.put(PARAM_KEY_DATE_TABLE, 0, PARAM_KEY_YKK_NO          ,  null != member.getYkkNo()          ? member.getYkkNo() : "");
			outBag.put(PARAM_KEY_DATE_TABLE, 0, PARAM_KEY_GK_DATE         , (null != member.getGkDate())        ? new MKKDateTime(member.getGkDate()).toString() : "");
			outBag.put(PARAM_KEY_DATE_TABLE, 0, PARAM_KEY_MEN_DATE        , (null != member.getMenDate())       ? new MKKDateTime(member.getMenDate()).toString() : "");
			outBag.put(PARAM_KEY_HAS_OI_ASYNC_SERVICE, member.isOiAsyncService());
			
			if (0 != member.getOstVersion())
				outBag.put(PARAM_KEY_OST_VERSION, member.getOstVersion());

			if (member.getOpMbrIdOid() != null)
				outBag.put(PARAM_KEY_OP_MBR_ID, session.get(Member.class, member.getOpMbrIdOid()).getMbrId());
			
			outBag.put(PARAM_KEY_ALO_MKK_KODU, member.getAloMkkKodu());
			outBag.put(PARAM_KEY_IVR_CODE, member.getIvrCode());
			outBag.put(PARAM_KEY_MERSIS_CODE, member.getMersisCode());
			if (null != member.getMkkBankBrach())
				outBag.put(PARAM_KEY_MKK_BRANCH_CODE, member.getMkkBankBrach().getBranchCode());

			if (null != member.getEmktBank())
				outBag.put(PARAM_KEY_EMKT_BANK_CODE, member.getEmktBank().getBankCode());

			if (null != member.getEmktBankBrach())
				outBag.put(PARAM_KEY_EMKT_BANK_BRANCH_CODE, member.getEmktBankBrach().getBranchCode());
			

			Set<?> noteSet = member.getMbrNotes();
			if (noteSet != null) {
				setIterator = noteSet.iterator();
				int index = 0;
				while (setIterator.hasNext()) {
					MbrNote mNote = (MbrNote) setIterator.next();
					outBag.put(PARAM_KEY_NOTE_TABLE, index, PARAM_KEY_OBJID, mNote.getObjid());
					outBag.put(PARAM_KEY_NOTE_TABLE, index, PARAM_KEY_NOTE_DATE, mNote.getNoteDate());
					outBag.put(PARAM_KEY_NOTE_TABLE, index, PARAM_KEY_NOTE, mNote.getNoteText());
					index++;
				}
			}

			Set<?> bankDetails = member.getBankDetails();
			if (bankDetails != null) {
				setIterator = bankDetails.iterator();
				int index = 0;
				while (setIterator.hasNext()) {
					MbrBankDetails mbrBankDetails = (MbrBankDetails) setIterator.next();
					outBag.put(PARAM_KEY_TABLE_BANKA, index, PARAM_KEY_OBJID, mbrBankDetails.getObjid());
					outBag.put(PARAM_KEY_TABLE_BANKA, index, PARAM_KEY_EFT_CODE, mbrBankDetails.getEftBank().getBankCode());
					outBag.put(PARAM_KEY_TABLE_BANKA, index, PARAM_KEY_BANKA_ADI, mbrBankDetails.getEftBank().getBankName());
					outBag.put(PARAM_KEY_TABLE_BANKA, index, PARAM_KEY_BRANCH_CODE, mbrBankDetails.getBranch().getBranchCode());
					outBag.put(PARAM_KEY_TABLE_BANKA, index, PARAM_KEY_SUBE_ADI, mbrBankDetails.getBranch().getBranchName());
					outBag.put(PARAM_KEY_TABLE_BANKA, index, PARAM_KEY_BANK_ACC_NO, mbrBankDetails.getBankAccNo());
					index++;
				}
			}

			// Yetkileri bag'e doldur
			outBag.put("FOREIGN_CUSTODIAN_SERVICE", member.getYabanciSaklamaHizmeti());
			outBag.put("PORT_MNG_CUST_CUSTD_AUTH", member.getPortMngCustCustdAuth());

			setIterator = member.getMbrMicDefs().iterator(); // Member authorities
			for (int index = 0; setIterator.hasNext(); index++) {
				MbrMicDef mAuth = (MbrMicDef) setIterator.next();
				String mic = MemberUtil.getMicCode(mAuth.getMicOid());
				outBag.put(PARAM_KEY_MIC_CODE_LIST_TABLE, index, PARAM_KEY_OBJID, mAuth.getObjid());
				outBag.put(PARAM_KEY_MIC_CODE_LIST_TABLE, index, PARAM_KEY_MIC, mic);
				outBag.put(PARAM_KEY_MIC_CODE_LIST_TABLE, index, PARAM_KEY_BORSAMEMBERCODE, mAuth.getChMbrCode());
				outBag.put(PARAM_KEY_MIC_CODE_LIST_TABLE, index, PARAM_KEY_EXCMEMBERCODE, mAuth.getExchMbrCode());

				if (classCode.equals(ARACI_KURULUS) || classCode.equals(DIGER) || (classCode.equals(EKK) && typeCode.equals(UPAK) )) {
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_MIC, mic);
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_TRADE_BAN_STATUS, mAuth.getBanStat());
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_INT_TRADE_AUTH, mAuth.getTradeAuth()); // Alim-satim aracilik yetkisi
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_OUT_ST_EXC_TRAD_AUT, mAuth.getOtcTradeAuth()); // Borsa Disi Alim Satim Yetkisi
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_INT_AUTH_TO_PUB_OFFER, mAuth.getPublicOfferingAuth()); // Halka arz aracilik Yetkisi
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_TRAN_WITH_CRED_PERM_CERT, mAuth.getMarginTradingPerm()); // Kredili islemler izni
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_PORT_MAN_AUTH, mAuth.getPortfolioMngAuth()); // Portfoy yoneticiligi  yetkisi
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_REP_AND_REV_REPO_AUTH, mAuth.getRepoRvrepoAuth()); // Repo-Ters repo yetkisi
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_TUREV, mAuth.getFutureOptVOBASAuth()); // Vadeli islemler VOBAS izni
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_TUREV_IAB, mAuth.getFutureOptIABAuth()); // Vadeli islemler IAB izni
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_INV_CONS_AUTH, mAuth.getYatirimDanismanligiYetkisi());
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_LEVERAGED_TRADE_AUTH, mAuth.getLeveragedTradeAuth());// kaldıraçlı alım satım yetkisi
					outBag.put(PARAM_KEY_AUTH_TABLE, index, PARAM_KEY_EC_CUST_AUTH, mAuth.getEcCustAuth());// elüs saklama yetkisi
				}
			}
			
			setIterator = member.getCertifiedMembers().iterator(); // certificated_members
			for (int index = 0; setIterator.hasNext(); index++) {
				CertifiedMember cMember = (CertifiedMember) setIterator.next();
				Member certMember = cMember.getCertifiedMember();
				outBag.put(PARAM_KEY_CERT_TABLE, index, PARAM_KEY_OBJID, cMember.getObjid());
				outBag.put(PARAM_KEY_CERT_TABLE, index, PARAM_KEY_CERT_MBR_ID, certMember.getMbrId());
				outBag.put(PARAM_KEY_CERT_TABLE, index, PARAM_KEY_CERT_TITLE , certMember.getTitle());
				outBag.put(PARAM_KEY_CERT_TABLE, index, PARAM_KEY_CERT_MBR_CLASS_CODE, certMember.getMemberClass().getMbrClassCode());
			}
			
			// taahhutname
			outBag.put(PARAM_KEY_HAS_COMMITMENT, MemberUtil.convToZeroOne(member.getHasCommitment()));
			
			// faks taahhutnamesi
			outBag.put(PARAM_KEY_HAS_FAX_COMMITMENT, MemberUtil.convToZeroOne(member.getHasFaxCommitment()));
			outBag.put(PARAM_KEY_FAX_NO1, member.getFaxNo1());
			outBag.put(PARAM_KEY_FAX_NO2, member.getFaxNo2());
			outBag.put(PARAM_KEY_FAX_NO3, member.getFaxNo3());

			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			spIn.put(PARAM_KEY_MBR_ID_OID, member.getObjid());
			SP spOut = ServiceExecuter.execute(spIn);

			int count = spOut.getSize(PARAM_KEY_LIST);
			int index = 0;
			while (index < count) {
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_CAPITAL, spOut.existsAndNotBlank(PARAM_KEY_LIST, index, PARAM_KEY_CAPITAL) ? spOut.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_CAPITAL) : "");
				outBag.put(PARAM_KEY_ISIN_LIST, index, PARAM_KEY_CAPITAL_CEILING, spOut.existsAndNotBlank(PARAM_KEY_LIST, index, PARAM_KEY_CAPITAL_CEILING) ? spOut.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_CAPITAL_CEILING) : "");
				outBag.put(PARAM_KEY_ISIN_LIST, index, PARAM_KEY_ISIN_CODE, spOut.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_ISIN_CODE));
				outBag.put(PARAM_KEY_ISIN_LIST, index, PARAM_KEY_CAPITAL_TYPE, spOut.getAsString(PARAM_KEY_LIST, index, PARAM_KEY_CAPITAL_TYPE));
				index++;
			}

			List<MbrBicCode> list = MemberUtil.getMbrBicCodes(oid);
			for (int i = 0; i < list.size(); i++) {
				MbrBicCode bic = list.get(i);
				outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_BIC_CODE, bic.getBicCode());
				outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_OBJID, bic.getObjid());
				outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_CB_FLAG, bic.getCbFlag());
			}
			
			outBag.put(PARAM_KEY_TAX_NO, member.getTaxNo());
			outBag.put(PARAM_KEY_TAX_OFFICE, member.getTaxoffice());
			outBag.put(PARAM_KEY_MBR_SHIP_FEE, String.valueOf(member.getMemberShipFee()));
			outBag.put(PARAM_KEY_MBR_SHIP_FEE_DATE, MKKDateTimeUtil.formatAsMKKDate(member.getMemberShipFeeDate()));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM20_GETMEMBERCLASSESASCOMBO_001, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM20_GETMEMBERCLASSESASCOMBO_001)
	public static CSBag getMemberClasses(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String classes = "";
			if (inBag.existsBagKey(PARAM_KEY_MBR_CLASSES))
				classes = inBag.get(PARAM_KEY_MBR_CLASSES).toString();
			
			String queryStr = "select mc from MemberClass mc ";
			if(StringUtils.isNotBlank(classes))
				queryStr += " where mc.mbrClassCode in (:mbrClassCode) ";
			
			Query<MemberClass> query = session.createQuery(queryStr);
			if(StringUtils.isNotBlank(classes))
				query.setParameterList("mbrClassCode", classes.split(","));
			
			List<MemberClass> lst = query.list();
			for (int i = 0; i < lst.size(); i++) {
				MemberClass memberClass = lst.get(i);
				outBag.put(PARAM_KEY_CLASSES, i, 0, inBag.existsBagKey(PARAM_KEY_BY_OBJID) ? memberClass.getObjid() : memberClass.getMbrClassCode());
				outBag.put(PARAM_KEY_CLASSES, i, 1, memberClass.getMbrClassDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU10AU_GETMBRISSUECLASSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU10AU_GETMBRISSUECLASSES)
	public static CSBag getMbrIssueClass(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String oid = inBag.get("MBR_ID_OID").toString();
			
			Session session = HibernateUtil.getSession();
			
			Query<MbrIssueClass> query = session.createQuery("select micl from MbrIssueClass as micl where micl.member.objid=:mbrIdOid");
			query.setParameter("mbrIdOid", oid);
			List<MbrIssueClass> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				MbrIssueClass mbrIssueClass = list.get(i);
				outBag.put("HISSE_SENEDI", MemberUtil.convToTrueFalse(mbrIssueClass.getHisseSenedi()));
				outBag.put("YATIRIM_FONU", MemberUtil.convToTrueFalse(mbrIssueClass.getYatirimFonu()));
				outBag.put("BYF", MemberUtil.convToTrueFalse(mbrIssueClass.getBorsaYatirimFonu()));
				outBag.put("DIBS", MemberUtil.convToTrueFalse(mbrIssueClass.getDibs()));
				outBag.put("DBA", MemberUtil.convToTrueFalse(mbrIssueClass.getDba()));
				outBag.put("VARANT", MemberUtil.convToTrueFalse(mbrIssueClass.getVarant()));
				outBag.put("VDMK", MemberUtil.convToTrueFalse(mbrIssueClass.getVdk()));
				outBag.put("TEST", MemberUtil.convToTrueFalse(mbrIssueClass.getTest()));
				outBag.put("OSBA", MemberUtil.convToTrueFalse(mbrIssueClass.getOzelSektorBorclanmaAraci()));
				outBag.put("DIGER", MemberUtil.convToTrueFalse(mbrIssueClass.getDiger()));
				outBag.put("ELUS", MemberUtil.convToTrueFalse(mbrIssueClass.getElus()));
				outBag.put("YYF", MemberUtil.convToTrueFalse(mbrIssueClass.getYyf()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM20_GETMEMBERTYPESASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM20_GETMEMBERTYPESASCOMBO_000)
	public static CSBag getMemberTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String classCodeOid = null;
			
			Session session = HibernateUtil.getSession();
			if (inBag.existsBagKey("MBR_CLASS_OID"))
				classCodeOid = inBag.get("MBR_CLASS_OID").toString();
			else
				classCodeOid = MemberUtil.getMemberClassFromCode(inBag.get("CLASS_CODE").toString()).getObjid();
			
			Query<MbrTypesClass> query = session.createQuery("select mtc from MbrTypesClass as mtc where mtc.mbrClassCodeOid=:classCodeOid");
			query.setParameter("classCodeOid", classCodeOid);

			HashMap<String,String> typeMap = new HashMap<>();
			List<MbrTypesClass> list = query.list();
			for (int index = 0; index < list.size(); index++) {
				MbrTypesClass mtc = list.get(index);
				
				if(!typeMap.containsKey(mtc.getMbrTypeCodeOid())) {			
					MemberType mbrType = session.get(MemberType.class, mtc.getMbrTypeCodeOid());
					typeMap.put(mtc.getMbrTypeCodeOid(), "");
					outBag.put(PARAM_KEY_TYPES, index, 0, inBag.existsBagKey(PARAM_KEY_BY_OBJID) ? mbrType.getObjid() : mbrType.getMbrTypeCode());
					outBag.put(PARAM_KEY_TYPES, index, 1, mbrType.getMbrTypeDesc());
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
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM20_GET_MBR_TYPE_CODE_BY_OID, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM20_GET_MBR_TYPE_CODE_BY_OID)
	public static CSBag getMemberTypeCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String typeOid = inBag.get("TYPE_OID").toString();
			MemberType mbrType = session.get(MemberType.class, typeOid);
			outBag.put(PARAM_KEY_TYPE_CODE, mbrType.getMbrTypeCode());
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM20_GETSECTORSASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM20_GETSECTORSASCOMBO_000)
	public static CSBag getSectors(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Sector> query = session.createQuery("select sec from Sector as sec");
			List<Sector> list = query.list();
			for (int index = 0; index < list.size(); index++) {
				Sector sector = list.get(index);
				outBag.put(PARAM_KEY_SECTORS, index, 0, sector.getSectorCode());
				outBag.put(PARAM_KEY_SECTORS, index, 1, sector.getSectorDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM20_GETSUBSECTORSASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM20_GETSUBSECTORSASCOMBO_000)
	public static CSBag getSubSectors(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String sectorCode = inBag.get("SECTORCODE").toString();
			
			Session session = HibernateUtil.getSession();
			Query<Sector> query = session.createQuery("select sec from Sector as sec where sec.sectorCode=:sec_code");
			query.setParameter("sec_code", sectorCode);
			List<Sector> list = query.list();
			if (!list.isEmpty()) {
				Sector sector = list.get(0);
				Set<SubSector> subSectors = sector.getSubSectors();

				int index = 0;
				for (Iterator<SubSector> it2 = subSectors.iterator(); it2.hasNext();) {
					SubSector subSector = it2.next();
					outBag.put(PARAM_KEY_SUBSECTORS, index, 0, subSector.getSubSectorCode() + "");
					outBag.put(PARAM_KEY_SUBSECTORS, index, 1, subSector.getSubSectorDesc() + "");
					index++;
				}
				
				if (index == 0)
					outBag.put(PARAM_KEY_SUBSECTORS, 0);
			}
			else
				outBag.put(PARAM_KEY_SUBSECTORS, 0);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * serviceName : MKK_GET_MEMBER_SUB_STATUS_CODE
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_MEMBER_SUB_STATUS_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_MEMBER_SUB_STATUS_CODE)
	public static CSBag getSubStatusCodeDesc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String mbrStatusCode = inBag.get("MBR_STATUS_CODE").toString();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MemberStatusDesc> query = session.createQuery("select msd from MemberStatusDesc as msd, MemberStatus ms where msd.mbrStatusCodeOid=ms.objid and ms.mbrStatusCode=:mbrStatusCode ");
			query.setParameter("mbrStatusCode", mbrStatusCode);
			List<MemberStatusDesc> list = query.list();

			for (int index = 0; index < list.size(); index++) {
				MemberStatusDesc msd = list.get(index);

				outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, index, 0, msd.getObjid() + "");
				outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, index, 1, msd.getMemberStatusDesc() + "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * serviceName : MKK_GET_MEMBER_SUB_STATUS_CODE_BY_CLASS_CODE
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_MEMBER_SUB_STATUS_CODE_BY_CLASS_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_MEMBER_SUB_STATUS_CODE_BY_CLASS_CODE)
	public static CSBag getSubStatusCodeDescByClassCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String mbrStatusCode = inBag.get(PARAM_KEY_MBR_STATUS_CODE).toString();
		String mbrClassCode = inBag.get(PARAM_KEY_CLASS_CODE).toString();
		try {
			if (mbrClassCode.equals(KSPConstants.MBR_CLASS_ARACI_KURUM)) {
				if (mbrStatusCode.equals(MEMBER_STATUS_ACTIVE)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_AKTIF).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_AKTIF);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_DIGER).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_DIGER);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_TEMP_CLOSED)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_KURUM_TALEBI).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_KURUM_TALEBI);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SPK).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_SPK);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_CLOSED)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_KAPALI_UYE_DEV).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_KAPALI_UYE_DEV);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_CANCELED)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_IFLAS).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_IFLAS);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_TASFIYE).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_TASFIYE);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_TED_TASFIYE).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 1, MEMBER_STATUS_DESC_TED_TASFIYE);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 3, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SART_YITIRME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 3, 1, MEMBER_STATUS_DESC_SART_YITIRME);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 4, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SPK_81).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 4, 1, MEMBER_STATUS_DESC_SPK_81);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 5, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_AYRILMA_TALEBI).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 5, 1, MEMBER_STATUS_DESC_AYRILMA_TALEBI);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 6, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_YETKI_IPTAL).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 6, 1, MEMBER_STATUS_DESC_YETKI_IPTAL);
				}

				else if (mbrStatusCode.equals(MEMBER_STATUS_END_MEMBERSHIP)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_BIRLESME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_BIRLESME);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SART_YITIRME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_SART_YITIRME);
				}
			}
			else if (mbrClassCode.equals(KSPConstants.mbrClass_Ihrac)) {
				if (mbrStatusCode.equals(MEMBER_STATUS_ACTIVE)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_AKTIF).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_AKTIF);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_DIGER).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_DIGER);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_PAZARDAN_MEN).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 1, MEMBER_STATUS_DESC_PAZARDAN_MEN);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_CANCELED)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_IFLAS).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_IFLAS);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_TASFIYE).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_TASFIYE);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SART_YITIRME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 1, MEMBER_STATUS_DESC_SART_YITIRME);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 3, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SPK_81).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 3, 1, MEMBER_STATUS_DESC_SPK_81);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 4, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_AYRILMA_TALEBI).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 4, 1, MEMBER_STATUS_DESC_AYRILMA_TALEBI);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 5, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_PAZARDAN_MEN).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 5, 1, MEMBER_STATUS_DESC_PAZARDAN_MEN);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_END_MEMBERSHIP)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_ITFA).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_ITFA);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_BIRLESME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_BIRLESME);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SART_YITIRME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 1, MEMBER_STATUS_DESC_SART_YITIRME);
				}
			}
			else if (mbrClassCode.equals(KSPConstants.MBR_CLASS_EKK)) {
				if (mbrStatusCode.equals(MEMBER_STATUS_TEMP_CLOSED)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SURE_DOLMASI).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_SURE_DOLMASI);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_ASKIYA_ALINASI).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_ASKIYA_ALINASI);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_ACTIVE)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_AKTIF).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_AKTIF);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_DIGER).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_DIGER);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_CANCELED)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_TASFIYE).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_TASFIYE);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_IFLAS).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_IFLAS);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_LISANS_IPTAL).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 2, 1, MEMBER_STATUS_DESC_LISANS_IPTAL);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 3, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_AYRILMA_TALEBI).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 3, 1, MEMBER_STATUS_DESC_AYRILMA_TALEBI);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 4, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SART_YITIRME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 4, 1, MEMBER_STATUS_DESC_SART_YITIRME);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 5, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SPK_81).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 5, 1, MEMBER_STATUS_DESC_SPK_81);
				}
			}
			else if (mbrClassCode.equals(KSPConstants.DIGER)) {
				if (mbrStatusCode.equals(MEMBER_STATUS_ACTIVE)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_AKTIF).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_AKTIF);
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_DIGER).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 1, 1, MEMBER_STATUS_DESC_DIGER);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_NOT_MEMBER)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_UYE_DEGIL).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_UYE_DEGIL);
				}
				else if (mbrStatusCode.equals(MEMBER_STATUS_CANCELED)) {
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 0, getMemberStatusDesc(mbrStatusCode, MEMBER_STATUS_DESC_SART_YITIRME).getObjid());
					outBag.put(PARAM_KEY_MBR_STATUS_DESC_SUBDESC, 0, 1, MEMBER_STATUS_DESC_SART_YITIRME);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b>SET_ALL_MEMBERS_POOL_ACCOUNTS <br>
	 * <b>Amac: </b> Tum uyelerin otomatik havuz hesaplarini yaratir. Aktarimla gelen uyelerin havuz hesaplarini acmak icin kullanilir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.SET_ALL_MEMBERS_POOL_ACCOUNTS, messagePurpose = AuroraPurposeEnum.PURPOSE_SET_ALL_MEMBERS_POOL_ACCOUNTS)
	public static CSBag setAllMembersPoolAccounts(CSBag csBag) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Member> query = session.createQuery("from Member");
			List<Member> list = query.list();
			for (Member member : list)
				MemberUtil.setPoolAccounts(member.getMbrId(), member.getMemberClass().getMbrClassCode(), member.getMemberType().getMbrTypeCode(), member.getCustdClass());
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

	/**
	 * <b>Servis adi: </b>MKK_TU10AU_GETMKKBANKBRANCHESASCOMBO_000
	 * </ul>
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU10AU_GETMKKBANKBRANCHESASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU10AU_GETMKKBANKBRANCHESASCOMBO_000)
	public static CSBag getMkkBankBranches(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String bankCode = MKK_BANK_CODE;
			if (inBag.existsBagKey(PARAM_KEY_BANK_CODE))
				bankCode = inBag.get(PARAM_KEY_BANK_CODE).toString();

			Session session = HibernateUtil.getSession();
			Query<BankBranch> query = session.createQuery("select bb from BankBranch as bb where bb.bank.bankCode = :bankCode order by bb.branchCode");
			query.setParameter(QUERY_PARAM_BANK_CODE, bankCode);

			List<BankBranch> list = query.list();
			for (int index = 0; index < list.size(); index++) {
				BankBranch branch = list.get(index);
				outBag.put(PARAM_KEY_BRANCHES, index, 0, branch.getBranchCode());
				outBag.put(PARAM_KEY_BRANCHES, index, 1, branch.getBranchCode() + " - " + branch.getBranchName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b>MKK_TU10AU_GETBANKSASCOMBO_000
	 * </ul>
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU10AU_GETBANKSASCOMBO_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU10AU_GETBANKSASCOMBO_000)
	public static CSBag getBanks(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();
			
			Query<Bank> query = session.createQuery("select b from Bank as b order by b.bankName");

			List<Bank> list = query.list();
			for (int index = 0; index < list.size(); index++) {
				Bank bank = list.get(index);
				outBag.put(PARAM_KEY_BANKS, index, 0, inBag.existsBagKey(PARAM_KEY_BY_OBJID) ? bank.getObjid() : bank.getBankCode());
				outBag.put(PARAM_KEY_BANKS, index, 1, bank.getBankCode() + " - " + bank.getBankName());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service name: MKK_TU10AU_GET_MEMBER_STATUS Üye statüs kodları ve açıklamasını dönen servis
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU10AU_GET_MEMBER_STATUS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU10AU_GET_MEMBER_STATUS)
	public static CSBag getMemberStatus(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();
			
			Query<MemberStatus> query = session.createQuery("select ms from MemberStatus ms order by ms.mbrStatusDesc asc");
			List<MemberStatus> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				MemberStatus memberStatus = list.get(i);
				outBag.put(PARAM_KEY_MBR_STATUS, i, 0, memberStatus.getMbrStatusCode());
				outBag.put(PARAM_KEY_MBR_STATUS, i, 1, memberStatus.getMbrStatusDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	/**
	 * Service name: MKK_TU10AU_GET_MEMBER_STATUS_BY_CLASS_CODE Üye statüs kodları ve açıklamasını dönen servis
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU10AU_GET_MEMBER_STATUS_BY_CLASS_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU10AU_GET_MEMBER_STATUS_BY_CLASS_CODE)
	public static CSBag getMemberStatusByClassCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String mbrClassCode = inBag.get(PARAM_KEY_CLASS_CODE).toString();
		try {
			if (mbrClassCode.equals(KSPConstants.MBR_CLASS_ARACI_KURUM)) {
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 0, MEMBER_STATUS_ACTIVE);
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 1, MEMBER_STATUS_DESC_AKTIF);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 0, MEMBER_STATUS_TEMP_CLOSED);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 1, MEMBER_STATUS_DESC_GECICI_KAPALI);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 0, MEMBER_STATUS_CLOSED);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 1, MEMBER_STATUS_DESC_KAPALI);
				outBag.put(PARAM_KEY_MBR_STATUS, 3, 0, MEMBER_STATUS_CANCELED);
				outBag.put(PARAM_KEY_MBR_STATUS, 3, 1, MEMBER_STATUS_DESC_UYELIK_IPTALI);
				outBag.put(PARAM_KEY_MBR_STATUS, 4, 0, MEMBER_STATUS_END_MEMBERSHIP);
				outBag.put(PARAM_KEY_MBR_STATUS, 4, 1, MEMBER_STATUS_DESC_KAYDI_SIS_CIKIS);
			}
			else if (mbrClassCode.equals(KSPConstants.mbrClass_Ihrac)) {
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 0, MEMBER_STATUS_ACTIVE);
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 1, MEMBER_STATUS_DESC_AKTIF);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 0, MEMBER_STATUS_CANCELED);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 1, MEMBER_STATUS_DESC_UYELIK_IPTALI);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 0, MEMBER_STATUS_END_MEMBERSHIP);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 1, MEMBER_STATUS_DESC_KAYDI_SIS_CIKIS);
			}
			else if (mbrClassCode.equals(KSPConstants.MBR_CLASS_EKK)) {
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 0, MEMBER_STATUS_ACTIVE);
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 1, MEMBER_STATUS_DESC_AKTIF);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 0, MEMBER_STATUS_TEMP_CLOSED);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 1, MEMBER_STATUS_DESC_GECICI_KAPALI);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 0, MEMBER_STATUS_CANCELED);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 1, MEMBER_STATUS_DESC_UYELIK_IPTALI);
			}
			else if (mbrClassCode.equals(KSPConstants.DIGER)) {
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 0, MEMBER_STATUS_ACTIVE);
				outBag.put(PARAM_KEY_MBR_STATUS, 0, 1, MEMBER_STATUS_DESC_AKTIF);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 0, MEMBER_STATUS_NOT_MEMBER);
				outBag.put(PARAM_KEY_MBR_STATUS, 1, 1, MEMBER_STATUS_DESC_UYE_DEGIL);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 0, MEMBER_STATUS_CANCELED);
				outBag.put(PARAM_KEY_MBR_STATUS, 2, 1, MEMBER_STATUS_DESC_UYELIK_IPTALI);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_MERSIS_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_MERSIS_INFO)
	public static CSBag getMersisInfo(CSBag inBag) throws CSException {
		try {

			SP mersisSP = new SP();
			mersisSP.put(PARAM_KEY_MESSAGE_OID, "0");
			mersisSP.put(PARAM_KEY_SENDER_MEMBER, KSPConstants.MKK_CODE);
			mersisSP.put(PARAM_KEY_MERSIS_NO, inBag.get(PARAM_KEY_MERSIS_NO).toString());
			mersisSP.put(PARAM_KEY_TAX_NO, inBag.get(PARAM_KEY_VERGI_NO).toString());
			mersisSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER_MERSIS_INFO);
			mersisSP = ServiceExecuter.execute(mersisSP);
			return SPUtil.copySPIntoCSBag(mersisSP);

		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}
	
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU10_VALIDATE_TAX_NUMBER)
	public static CSBag validateTaxNumberAndReturnMessage(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			if (inBag.existsBagKey(PARAM_KEY_TAX_TITLE)) {
				String currentTaxTitle = inBag.get(PARAM_KEY_TAX_TITLE).toString();
				
				SP gipSP = new SP();
				gipSP.put(PARAM_KEY_TAX_NO, inBag.get(PARAM_KEY_TAX_NUMBER).toString());
				gipSP.setServiceName(MksServiceEnum.OI_MALIYE_GIB_QUERY);
				SP gipResultSP = ServiceExecuter.execute(gipSP);
				String taxTitle = gipResultSP.getAsString(PARAM_KEY_SOYADI);
				if (!taxTitle.equals(currentTaxTitle)) {
					outBag.put(PARAM_KEY_RETURN_MESSAGE, "Unvan uyumlu değildir, VKN Unvan: " + taxTitle + "\nDevam etmek istiyor musunuz?");
				}
			}
		}
		catch (Exception e) {
			outBag.put(PARAM_KEY_RETURN_MESSAGE, "Maliye’den sorgu alınmamaktadır." + "\nDevam etmek istiyor musunuz?");
		}
		
		return outBag;
	}
	
	// ---------------------------------------------------------- PRIVATE METHODS ----------------------------------------------------------
	/**
	 * 
	 * @param custClass
	 * @param classKey
	 * @return
	 */
	private static boolean separateCustdClass(String custClass, String classKey) {
		String bagKey = "";
		switch (classKey) {
		case PARAM_KEY_CUSTD_CLASS_YABANCI:
			bagKey = KSPConstants.CUSTD_CLASS_YABANCI_SAKLAMA;
			break;
		case PARAM_KEY_CUSTD_CLASS_PORTFOY:
			bagKey = KSPConstants.CUSTD_CLASS_PORTFOY_SAKLAMA;
			break;
		case PARAM_KEY_CUSTD_CLASS_GENEL:
			bagKey = KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA;
			break;
		case PARAM_KEY_CUSTD_CLASS_DIGER:
			bagKey = KSPConstants.CUSTD_CLASS_DIGER_SAKLAMA;
			break;
		case PARAM_KEY_CUSTD_CLASS_TEST:
			bagKey = KSPConstants.CUSTD_CLASS_TEST_SAKLAMA;
			break;
		case PARAM_KEY_CUSTD_CLASS_SINIRLI:
			bagKey = KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA;
			break;
		case PARAM_KEY_CUSTD_CLASS_ELUS:
			bagKey = KSPConstants.CUSTD_CLASS_ELUS_SAKLAMA;
			break;
		default:
			break;
		}

		return custClass.contains(bagKey);
	}
	
	/**
	 * 
	 * @param statusCode
	 * @param mbrStatutesDesc
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private static MemberStatusDesc getMemberStatusDesc(String statusCode, String mbrStatutesDesc) {
		try {
			Session session = HibernateUtil.getSession();

			Query<MemberStatusDesc> query = session.createQuery("select mbr from MemberStatusDesc mbr, MemberStatus ms where ms.objid = mbr.mbrStatusCodeOid and ms.mbrStatusCode = :mbrStatusCode and mbr.memberStatusDesc = :mbrStatusDesc ");
			query.setParameter(QUERY_PARAM_MBR_STATUS_CODE , statusCode);
			query.setParameter(QUERY_PARAM_MBR_STATUS_DESC , mbrStatutesDesc);
			List<MemberStatusDesc> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "getMemberStatusDesc method failed but ignored ! >> " + e.getMessage());
		}

		return new MemberStatusDesc();
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	private static CSBag combineAuthorities(CSBag inBag) throws CSException {
		int count = inBag.getSize(PARAM_KEY_AUTH_TABLE);
		int micCount = inBag.getSize(PARAM_KEY_MIC_CODE_LIST_TABLE);

		for (int i = 0; i < count; i++) {
			for (int j = 0; j < count; j++) {
				if (inBag.get(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC).toString().equals(inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_MIC).toString())) {
					inBag.put(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_OBJID, inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_OBJID));
					inBag.put(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_BORSAMEMBERCODE, inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_BORSAMEMBERCODE));
					inBag.put(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_EXCMEMBERCODE, inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_EXCMEMBERCODE));
				}
			}
		}

		if (count == 0) {
			for (int i = 0; i < micCount; i++) {
				inBag.put(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_OBJID, inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_OBJID));
				inBag.put(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_MIC));
				inBag.put(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_BORSAMEMBERCODE, inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_BORSAMEMBERCODE));
				inBag.put(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_EXCMEMBERCODE, inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_EXCMEMBERCODE));
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "TRADE_BAN_STATUS", "");
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "INT_TRADE_AUTH", "N"); // Alim-satim aracilik yetkisi
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "OUT_ST_EXC_TRAD_AUT", "N"); // Borsa Disi Alim SAtim Yetkisi
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "INT_AUTH_TO_PUB_OFFER", "N"); // Halka arz aracilik Yetkisi
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "TRAN_WITH_CRED_PERM_CERT", "N"); // Kredili islemler izni
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "PORT_MAN_AUTH", "N"); // Portfoy yoneticiligi yetkisi
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "REP_AND_REV_REPO_AUTH", "N"); // Repo-Ters repo yetkisi
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "TUREV", "N"); // Vadeli islemler izni
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "TUREV_IAB", "N"); // Vadeli islemler izni
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "INV_CONS_AUTH", "N");
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "LEVERAGED_TRADE_AUTH", "");
				inBag.put(PARAM_KEY_AUTH_TABLE, i, "EC_CUST_AUTH", "N"); // ELÜS Saklama yetkisi
			}
		}
		// --------------------------------------------------------------------------------------------------------------
		// U089 "Üye türü ARACI KURULUŞ veya DİĞER ise yetkiler tablosuna en az bir MIC kodu bilgisi girilmelidir" hata kodu için
		// AUTH_TABLE ve MIC_CODE_LIST_TABLE'ın sizelarını eklendi. 
		// Bu metodda iki tablo da birleştirildiği için daha sonra hangi tablonun boş hangi tablonun dolu olduğu bilinmiyor.
		// --------------------------------------------------------------------------------------------------------------
		inBag.put("AUTH_TABLE_COUNT", count);
		inBag.put("MIC_CODE_LIST_TABLE_COUNT", micCount);
		return inBag;
	}

	/**
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	private static void validate(CSBag inBag) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			
			String mbrId = inBag.get(PARAM_KEY_MEMBERCODE).toString();
			if (MemberUtil.checkTurkishCharacters(mbrId))
				ExceptionHandler.throwCSException("Üye kodu Türkçe karakter içermemelidir.");

			int countBank = inBag.getSize(PARAM_KEY_TABLE_BANKA);
			for (int i = 0; i < countBank; i++) {
				String eftCode = inBag.get(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_EFT_CODE).toString();
				String branchCode = inBag.get(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_BRANCH_CODE).toString();
				String bankAccNo = inBag.get(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_BANK_ACC_NO).toString();
				if (eftCode.equals(""))
					ExceptionHandler.throwCSException(BANK_VALIDATION_MSG_PREFIX + (i + 1) + ". satırdaki EFT Kodu tanımlı değildir.");

				if (branchCode.equals(""))
					ExceptionHandler.throwCSException(BANK_VALIDATION_MSG_PREFIX + (i + 1) + ". satırdaki Şube Kodu tanımlı değildir.");

				if (bankAccNo.equals(""))
					ExceptionHandler.throwCSException(BANK_VALIDATION_MSG_PREFIX + (i + 1) + ". satırdaki hesap numarası tanımlı değildir.");
			}

			// Mic-Takas Uye Kodu-Borsa Uye Kodu girilip girilmedigini kontrol et. Girilen MIC kodlarının geçerli olup olmadığını kontrol et
			int countMicList = inBag.getSize(PARAM_KEY_MIC_CODE_LIST_TABLE);
			for (int i = 0; i < countMicList; i++) {
				String micCode = inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_MIC).toString();
				
				if (StringUtils.isEmpty(MemberUtil.getMicOid(micCode)))
					ExceptionHandler.throwCSException(CODE_VALIDATION_MSG_PREFIX + (i + 1) + ". satırdaki MIC Kodu tanımlı değildir.");
				
				String borsaCode = inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_BORSAMEMBERCODE).toString();
				String takasUyeKodu = inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_EXCMEMBERCODE).toString();
				if (micCode == null || micCode.equals("")) {
					ExceptionHandler.throwCSException(CODE_VALIDATION_MSG_PREFIX + (i + 1) + ". satırda MIC Kodu boş girilmiş");
				}
				else {
					if (takasUyeKodu == null || takasUyeKodu.equals(""))
						ExceptionHandler.throwCSException(CODE_VALIDATION_MSG_PREFIX + (i + 1) + ". satırda Takas Üye Kodu boş girilmiş");
					if (borsaCode == null || borsaCode.equals(""))
						ExceptionHandler.throwCSException(CODE_VALIDATION_MSG_PREFIX + (i + 1) + ". satırda Borsa Üye Kodu boş girilmiş");
				}
			}
			
			Set<String> setMic = new HashSet<>();
			for (int i = 0; i < countMicList; i++)
				setMic.add(inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_MIC).toString());
			
			if (countMicList != setMic.size())
				throw new KSPException(U035_errorCode, "Sistemde MIC kodu bazında üye koduna ait yalnızca bir kayıt bulunabilir.");

			String mkkRegDate = inBag.get(PARAM_KEY_DATE_LIST, 0, PARAM_KEY_MKK_REG_DATE).toString();
			if (mkkRegDate == null || mkkRegDate.equals(""))
				ExceptionHandler.throwCSException("MKS Tanımlanma Tarihi alanı zorunludur.");

			/**
			 * saklama türü "yabancı saklama" seçilen üyenin yetkiler alanında yer alan "yabancı saklama yetkisi" alanının ve saklama türü "portföy saklama" seçilen üyenin yetkiler alanında yer alan
			 * "portföy yöneticiliği müşteri saklama yetkisi" alanın boş geçilememesi ve sistem tarafından hata mesajı verilmesi.
			 */

			// Mic Kodu-Takas,Borsa Uye Kodu ile Yetkilerin tutarli olup olmadigini kontrol et
			String classCode = inBag.get(PARAM_KEY_CLASSCODE).toString();

			MemberType mbrType = session.get(MemberType.class, inBag.get(PARAM_KEY_TYPECODE).toString());
			String typeCode = mbrType.getMbrTypeCode();

			int countYetki = inBag.getSize(PARAM_KEY_AUTH_TABLE);

			/**
			 * U100 Üye Türü:ARACI KURULUŞ, Üye Tipi: BANKA ise En az bir MIC koduna ait borsa dışı alım satıma aracılık yetkisi olmalıdır.
			 **/
			if (classCode.equals(ARACI_KURULUS) && typeCode.equals(BANKA)) {
				boolean exist = false;
				for (int i = 0; i < countYetki; i++) {
					if (inBag.get(PARAM_KEY_AUTH_TABLE, i, "OUT_ST_EXC_TRAD_AUT").toString().equals("Y")) // Borsa Disi Alim SAtim Yetkisi
						exist = true;
				}

				if (!exist && (!inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("D")
				        || (inBag.get(PARAM_KEY_PROCESS_TYPE).toString().equals("D")
				                && MemberUtil.getMember(mbrId).getMemberStatus().getMbrStatusCode().equals(MEMBER_STATUS_ACTIVE))))
					throw new KSPException(U100_errorCode, "Üye Türü:ARACI KURULUŞ, Üye Tipi: BANKA ise En az bir MIC koduna ait borsa dışı alım satıma aracılık yetkisi olmalıdır. .");

			}
			if ((inBag.get(PARAM_KEY_OP_MBR_ID).toString().equalsIgnoreCase(inBag.get(PARAM_KEY_MEMBERCODE).toString())
					|| inBag.get("OP_MBR_ID").toString().equalsIgnoreCase(KSPConstants.MKK_CODE)
					|| inBag.get("OP_MBR_ID").toString().equalsIgnoreCase(KSPConstants.TAKASBANK_CODE))
					&& StringUtils.isNotEmpty(inBag.get("OST_VERSION").toString()))
				throw new KSPException(U102_errorCode, "Ortak İşlem yapan üye alanuna kendi üye kodu, MKK veya TVS yazılması durumunda OST versiyonu silinmelidir.");

			if (StringUtils.equals(CacheUtil.getGeneralParamByKeyCode("TU10_IHRACCI_ULKE_KODU_BYPASS", "N").getKeyValue(), KSPConstants.HAYIR)) {
				String countryCode = (inBag.existsBagKey("CITIZEN")) ? inBag.get("CITIZEN").toString() : "";
				Country country    = new CountryModel().findByCountryCode(countryCode);
				
				if (classCode.equals(IHRACCI) && !country.getCountryCode().equals(mbrId.substring(0, country.getCountryCode().length())))
					throw new KSPException(U097_errorCode, "Uye turu ihracci ise, uye kodu sahasinin ilk iki karakteri ile o uye icin girilen ulke kodu ayni olmalidir.");
			}

			if (classCode.equals(IHRACCI) && countYetki != 0) {
				throw new KSPException(U022_errorCode, "Üye türü İhraçcı olmamalıdır.");
			}
			
			String taxNo = inBag.get(PARAM_KEY_TAX_NO).toString();
			if (StringUtils.isNotBlank(taxNo) && taxNo.length() != 10) {
				ExceptionHandler.throwCSException("Vergi Kimlik no alanı 10 karakter olmalıdır.");
			}

			if (classCode.equals("AK") || classCode.equals("DI")) {

				if (countYetki != countMicList)
					ExceptionHandler.throwCSException("'Hatalı Giriş Yapıldı, Borsa ve Takas Kodları Tablosu' ile 'Yetkiler' tablosu tutarlı olmalıdır!");

				for (int i = 0; i < countYetki; i++) {
					String micCode = inBag.get(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC).toString();
					String status = inBag.get(PARAM_KEY_AUTH_TABLE, i, "TRADE_BAN_STATUS").toString();
					if (micCode == null || micCode.equals(""))
						ExceptionHandler.throwCSException("Yetkiler tablosunda " + (i + 1) + ". satirda MIC Kodu boş girilmiş");
					else if (status == null || status.equals(""))
						ExceptionHandler.throwCSException("Yetkiler tablosunda " + (i + 1) + ". satirda Yasaklılık Durumu boş girilmiş");

					boolean found = false;
					for (int j = 0; j < countMicList; j++) {
						String micListMic = inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, j, PARAM_KEY_MIC).toString();
						if (micListMic.equals(micCode))
							found = true;
					}
					if (!found)
						ExceptionHandler.throwCSException("'Borsa ve Takas Kodları Tablosu' ile 'Yetkiler' tablosu tutarlı olmalıdır!");
				}
				
				for (int i = 0; i < countMicList; i++) {
					String micListMic = inBag.get(PARAM_KEY_MIC_CODE_LIST_TABLE, i, PARAM_KEY_MIC).toString();
					boolean found = false;
					for (int j = 0; j < countYetki; j++) {
						String micCode = inBag.get(PARAM_KEY_AUTH_TABLE, j, PARAM_KEY_MIC).toString();
						if (micListMic.equals(micCode))
							found = true;
					}
					
					if (!found)
						ExceptionHandler.throwCSException("'Borsa ve Takas Kodları Tablosu' ile 'Yetkiler' tablosu tutarlı olmalıdır!");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}
}