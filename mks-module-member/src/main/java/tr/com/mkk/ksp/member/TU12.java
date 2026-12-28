package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALO_MKK_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_FOR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTERANCE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_INFO_MSG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INFO_MSG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_CHANGE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ENTRY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERSIS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_STATUS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_MEMBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_STATUS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPSTAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPSTAT_SUBTYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_MEMBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OST_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_USER_OID_TU10;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_USER_OID_TU12;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_CLASS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CLOSING_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CLOSING_TIME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LEI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import com.hazelcast.cluster.Address;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserFields;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateLogs;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.fop.orm.FopNotifParam;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.CertifiedMember;
import tr.com.mkk.ksp.member.orm.CertifiedMemberEntry;
import tr.com.mkk.ksp.member.orm.MbrBankDetailEntry;
import tr.com.mkk.ksp.member.orm.MbrBankDetails;
import tr.com.mkk.ksp.member.orm.MbrBicCode;
import tr.com.mkk.ksp.member.orm.MbrBicCodeEntry;
import tr.com.mkk.ksp.member.orm.MbrCodeUpdate;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.MbrIssueClassEntry;
import tr.com.mkk.ksp.member.orm.MbrMicDef;
import tr.com.mkk.ksp.member.orm.MbrMicDefEntry;
import tr.com.mkk.ksp.member.orm.MbrNote;
import tr.com.mkk.ksp.member.orm.MbrNoteEntry;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberEntry;
import tr.com.mkk.ksp.member.orm.MemberStatus;
import tr.com.mkk.ksp.member.orm.MemberStatusDesc;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.ksp.member.orm.UpdatedMbrCode;
import tr.com.mkk.ksp.mevitas.orm.MemberFolder;
import tr.com.mkk.ksp.notification.orm.NotifMbrMailAddress;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Üye tanımlar, günceller veya siler.
 * 
 * @author memek
 * @ex-author fseyhan
 */
@Component(name = MksComponent.Member)
public class TU12 implements KSPConstants, ErrorConstants {
	
	private static final String INFO_CHECK_USERS    = "Yetki veren üyenin MKS'de işlem durumu aktif olup yetkileri olan kullanıcısının olup olmadığı kontrol edilmelidir.";

	/**
	 * ACCOUNT_NEW_MEMBER_APPROVE Üye tanımlar. Üyeye ait iletişim, irtibat, banka ve yetki bilgilerini oluşturur. Hesap ekranından açılamayan, üyeye ait havuz hesaplarını açar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_MEMBER_APPROVE)
	public SP newMemberApprove(SP spIn) throws KSPException {

		String mbrId;
		String title;
		String classCode;
		String typeCode;
		String sectorCode;
		String subSectorCode;
		String opMbrId;
		String aloMkkKodu;
		String branchCode;
		String emktBranchCode;
		String emktBankCode;
		String mbrOpStat;
		String mbrEntryOid;
		String ivrCode;
		String mersisCode;
		String countryCodeOid;
		String portMngCustCustdAuth;
		String foreCustService;
		String hasCommitment;
		String hasFaxCommitment;
		String faxNo1;
		String faxNo2;
		String faxNo3;
		String lei;
		MemberEntry mbrEntry;
		int ostVersion;
		String mbrStatusCode;
		String mbrStatusDescObjid;
		String custdClass;
		String portal = null;
		String ykkNo;
		String gtbNo;
		String outgoingNo;
		String opMbrIdOid;

		try {
			Session session = HibernateUtil.getSession();

			String sdrUserOid = spIn.getAsString(PARAM_KEY_SDR_USER_OID);

			for (int i = 0; i < spIn.getSize(PARAM_KEY_MBR_ENTRY_LIST); i++) {

				mbrEntryOid = spIn.getAsString(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID);

				mbrEntry = MemberUtil.getMemberEntry(mbrEntryOid, "", "", "");
				
				if (null == mbrEntry || !MemberConstants.OP_STAT_ENTRY.equals(mbrEntry.getOpStat()))
					throw new KSPException(U080_errorCode, "Girilen üye koduna ait MEMBER_ENTRIES tablosunda giriş işlemi için giriş durumunda kayıt olmalıdır.");
				
				if (sdrUserOid.equals(mbrEntry.getMbrUserEntry()))
					throw new KSPException(U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");
				
				checkLei(null, mbrEntry.getLei());
				mbrId = null != mbrEntry.getMbrId() ? mbrEntry.getMbrId() : "";

				if (null != mbrEntry.getMemberClass())
					classCode = null != mbrEntry.getMemberClass().getMbrClassCode() ? mbrEntry.getMemberClass().getMbrClassCode() : "";
				else
					classCode = "";

				if (mbrEntry.getPortal() != null)
					portal = mbrEntry.getPortal();

				if (null != mbrEntry.getMemberType())
					typeCode = null != mbrEntry.getMemberType().getMbrTypeCode() ? mbrEntry.getMemberType().getMbrTypeCode() : "";
				else
					typeCode = "";

				mbrOpStat = null != mbrEntry.getMbrOpStat() ? mbrEntry.getMbrOpStat() : "";

				if (null != mbrEntry.getSector())
					sectorCode = null != mbrEntry.getSector().getSectorCode() ? mbrEntry.getSector().getSectorCode() : "";
				else
					sectorCode = "";

				if (null != mbrEntry.getSubSector())
					subSectorCode = null != Short.toString(mbrEntry.getSubSector().getSubSectorCode()) ? Short.toString(mbrEntry.getSubSector().getSubSectorCode()) : "";
				else
					subSectorCode = "";

				if (null != mbrEntry.getOpMbrIdOid())
					opMbrId = !StringUtils.isEmpty(mbrEntry.getOpMbrIdOid()) ? session.get(Member.class, mbrEntry.getOpMbrIdOid()).getMbrId() : "";
				else
					opMbrId = "";

				title = null != mbrEntry.getTitle() ? mbrEntry.getTitle() : "";

				aloMkkKodu = null != mbrEntry.getAloMkkKodu() ? mbrEntry.getAloMkkKodu() : "";

				if (null != mbrEntry.getMkkBankBrach())
					branchCode = null != mbrEntry.getMkkBankBrach().getBranchCode() ? mbrEntry.getMkkBankBrach().getBranchCode() : "";
				else
					branchCode = "";

				if (null != mbrEntry.getEmktBank())
					emktBankCode = null != mbrEntry.getEmktBank().getBankCode() ? mbrEntry.getEmktBank().getBankCode() : "";
				else
					emktBankCode = "";

				if (null != mbrEntry.getEmktBankBrach())
					emktBranchCode = null != mbrEntry.getEmktBankBrach().getBranchCode() ? mbrEntry.getEmktBankBrach().getBranchCode() : "";
				else
					emktBranchCode = "";

				countryCodeOid       = Tools.defaultEmptyIfNull(mbrEntry.getCountryCodeOid());
				portMngCustCustdAuth = Tools.defaultEmptyIfNull(mbrEntry.getPortMngCustCustdAuth());
				foreCustService      = Tools.defaultEmptyIfNull(mbrEntry.getYabanciSaklamaHizmeti());
				ivrCode              = Tools.defaultEmptyIfNull(mbrEntry.getIvrCode());
				mersisCode           = Tools.defaultEmptyIfNull(mbrEntry.getMersisCode());
				hasCommitment        = Tools.defaultEmptyIfNull(mbrEntry.getHasCommitment());
				hasFaxCommitment     = Tools.defaultEmptyIfNull(mbrEntry.getHasFaxCommitment());
				faxNo1               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo1());
				faxNo2               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo2());
				faxNo3               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo3());
				lei                  = Tools.defaultEmptyIfNull(mbrEntry.getLei());
				custdClass           = Tools.defaultEmptyIfNull(mbrEntry.getCustdClass());
				ykkNo                = Tools.defaultEmptyIfNull(mbrEntry.getYkkNo());
				gtbNo                = Tools.defaultEmptyIfNull(mbrEntry.getGtbNo());
				outgoingNo           = Tools.defaultEmptyIfNull(mbrEntry.getOutgoingNo());
				ostVersion           = mbrEntry.getOstVersion();
				mbrStatusCode        = null != mbrEntry.getMemberStatus()     ? mbrEntry.getMemberStatus().getMbrStatusCode() : "";
				mbrStatusDescObjid   = null != mbrEntry.getMemberStatusDesc() ? mbrEntry.getMemberStatusDesc().getObjid() : "";

				MemberClass mClass   = MemberUtil.getMemberClassFromCode(classCode);
				MemberType mType     = mbrEntry.getMemberType();
				Sector mSector       = MemberUtil.getSector(sectorCode);
				SubSector mSubSector = MemberUtil.getSubSector(sectorCode, subSectorCode);
				Bank emktBank        = MemberUtil.getBankByCode(emktBankCode);
				BankBranch emktBranch= MemberUtil.getBankBranchByCode(emktBankCode, emktBranchCode);
				BankBranch mkkBranch = MemberUtil.getBankBranchByCode(MKK_BANK_CODE, branchCode);
				
				MemberStatus memberStatus = MemberUtil.getMbrStatusByStatusCode(mbrStatusCode);
				MemberStatusDesc memberStatusDesc = (StringUtils.isBlank(mbrStatusDescObjid)) ? null : session.get(MemberStatusDesc.class, mbrStatusDescObjid);

				//////////////////////////////////////////////////////////////////////////
				// Sistemde aynı üye koduna sahip başka bir üye tanımlı olmamalıdır
				//////////////////////////////////////////////////////////////////////////
				if (MemberUtil.getMember(mbrId) != null)
					throw new KSPException(U013_errorCode, "Sistemde aynı üye koduna sahip başka bir üye tanımlı olmamalıdır.");

				SP spControl = new SP();
				spControl.put(PARAM_KEY_MBR_ID, mbrId);
				spControl.put(PARAM_KEY_MBR_TYPE_CODE, typeCode);
				spControl.put(PARAM_KEY_OP_MBR_ID, opMbrId);
				spControl.put(PARAM_KEY_ALO_MKK_KODU, aloMkkKodu);
				spControl.put(PARAM_KEY_IVR_CODE, ivrCode);
				spControl.put(PARAM_KEY_MERSIS_CODE, mersisCode);
				spControl.put(PARAM_KEY_OST_VERSION, ostVersion);

				MemberUtil.controlNewMember(spControl, mClass, mType, mSector.getObjid(), mSubSector.getObjid(), emktBranch, mkkBranch);

				if (ostVersion != 0)
					spIn.put("YT14_EKRANINAYONLEN", "1");
				else
					spIn.put("YT14_EKRANINAYONLEN", "0");

				if (!mbrEntry.getMbrId().equals(opMbrId)) {
					spIn.put(PARAM_KEY_HAS_INFO_MSG, "1");
					if (spIn.existsKey(PARAM_KEY_INFO_MSG))
						spIn.put(PARAM_KEY_INFO_MSG, spIn.getAsString(PARAM_KEY_INFO_MSG) + "\n" + mbrId + " kurumunda " + opMbrId + " kurum kullanıcılarına yetki verilmelidir.");
					else
						spIn.put(PARAM_KEY_INFO_MSG, mbrId + " kurumunda " + opMbrId + " kurum kullanıcılarına yetki verilmelidir.");
				}

				Member member = new Member();
				member.setMbrId(mbrId);
				member.setTitle(title);
				member.setCountryCodeOid(countryCodeOid);
				member.setForeignFlg("N");
				member.setMbrOpStat(mbrOpStat);
				member.setHasCommitment(hasCommitment);
				member.setHasFaxCommitment(hasFaxCommitment);
				member.setFaxNo1(faxNo1);
				member.setFaxNo2(faxNo2);
				member.setFaxNo3(faxNo3);
				member.setLei(lei);
				member.setYabanciSaklamaHizmeti(foreCustService);
				if (mkkBranch != null)
					member.setMkkBankBrach(mkkBranch);
				if (emktBank != null)
					member.setEmktBank(emktBank);
				if (emktBranch != null)
					member.setEmktBankBrach(emktBranch);
				
				member.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				if (!opMbrId.equals("")) {
					opMbrIdOid = MemberUtil.getMember(opMbrId).getObjid();
					member.setOpMbrIdOid(opMbrIdOid);
					mbrEntry.setOpMbrIdOid(opMbrIdOid);
				}

				member.setMemberClass(mClass);
				member.setMemberType(mType);
				member.setSector(mSector);
				member.setSubSector(mSubSector);
				member.setAloMkkKodu(aloMkkKodu);
				member.setIvrCode(ivrCode);
				member.setMersisCode(mersisCode);
				member.setOstVersion(ostVersion);
				member.setPortMngCustCustdAuth(portMngCustCustdAuth);
				member.setMemberStatus(memberStatus);
				member.setMemberStatusDesc(memberStatusDesc);
				// Member tablosuna MKK da geçici işlem yapamaz kaydı atılır,bu kayıt TU16 ekranında adress kayıtlarının onaylanması ile işlem yapabilir olarak düzeltilir.
				member.setMbrOpStat(GECICI_ISLEM_YAPAMAZ);
				member.setCustdClass(custdClass);
				member.setPortal(portal);
				member.setFinanceCodeOid(mbrEntry.getFinanceCodeOid());
				member.setGkDate(mbrEntry.getGkDate());
				member.setMenDate(mbrEntry.getMenDate());
				member.setMt535(mbrEntry.getMt535());
				member.setMkkRegDate(mbrEntry.getMkkRegDate());
				member.setGtbDate(mbrEntry.getGtbDate());
				member.setGtbNo(gtbNo);
				member.setOutgoingDate(mbrEntry.getOutgoingDate());
				member.setOutgoingNo(outgoingNo);
				member.setYkkDate(mbrEntry.getYkkDate());
				member.setYkkNo(ykkNo);
				member.setHasOiAsyncService(mbrEntry.getHasOiAsyncService());
				member.setTaxNo(Tools.defaultEmptyIfNull(mbrEntry.getTaxNo()));
				member.setTaxoffice(Tools.defaultEmptyIfNull(mbrEntry.getTaxoffice()));
				member.setMersisTitle(Tools.defaultEmptyIfNull(mbrEntry.getMersisTitle()));
				member.setGibTitle(Tools.defaultEmptyIfNull(mbrEntry.getGibTitle()));
				member.setMemberShipFee(mbrEntry.getMemberShipFee());
				member.setMemberShipFeeDate(mbrEntry.getMemberShipFeeDate());
				EntityUtil.saveOrUpdateEntity(member);

				member = MemberUtil.getMember(mbrId);
				if (member.getOpMbrIdOid() == null) {
					mbrEntry.setOpMbrIdOid(member.getObjid());
					member.setOpMbrIdOid(member.getObjid());
				}

				FopNotifParam fopNotifParam = new FopNotifParam();
				fopNotifParam.setMbrIdOid(member.getObjid());
				fopNotifParam.setMt548("0");
				fopNotifParam.setMt578("0");
				fopNotifParam.setMt544mt546("0");
				fopNotifParam.setUserAuthFlag("0");
				EntityUtil.saveOrUpdateEntity(fopNotifParam);

				List<MbrBicCodeEntry> bicEntryList = MemberUtil.getMbrBicCodeEntries(mbrEntryOid);
				for (int m = 0; m < bicEntryList.size(); m++) {
					MbrBicCodeEntry bice = bicEntryList.get(m);
					
					MbrBicCode bic = new MbrBicCode();
					bic.setBicCode(bice.getBicCode());
					bic.setCbFlag(bice.getCbFlag());
					bic.setMbrIdOid(member.getObjid());
					EntityUtil.saveOrUpdateEntity(bic);
					
					bice.setMbrBicCodeOid(bic.getObjid());
					bice.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					bice.setOpStat(MemberConstants.OP_STAT_APPROVE);
					bice.setMbrIdOid(member.getObjid());
					EntityUtil.saveOrUpdateEntity(bice);

					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, m, MemberConstants.BIC_PARAM_BIC_CODE, bice.getBicCode());
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, m, MemberConstants.BIC_PARAM_CB_FLAG , bice.getCbFlag());
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, m, MemberConstants.BIC_PARAM_OBJID   , bice.getObjid());
				}

				// Member Folders tablosuna üyeye ait dizin bilgisi yazılır
				BigDecimal folderId = SequenceGenerator.getNextValue("SEQ_MEMBERFOLDER_FOLDER_ID");
				MemberFolder mf = new MemberFolder();
				mf.setFolderId(folderId);
				mf.setFolderName("DIZIN1");
				mf.setMbrTypeOid(mType.getObjid());
				mf.setMbrClassOid(mClass.getObjid());
				mf.setMbrIdOid(member.getObjid());
				EntityUtil.saveOrUpdateEntity(mf);

				// Adres tablosuna kayıtlar TU16 ekranından atılıyor
				setMbrNoteForApprove(mbrEntry, member);
				setMbrMicDefForApprove(mbrEntry, member);
				setMbrBankDetailForApprove(mbrEntry, member);
				setCertMbrForApprove(mbrEntry, member, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), false);
				setMbrIssueClassForApprove(mbrEntry, member);

				MemberUtil.setPoolAccounts(mbrId, classCode, typeCode, custdClass);

				mbrEntry.setOpStat(MemberConstants.OP_STAT_APPROVE);
				mbrEntry.setMbrUserApprove(sdrUserOid);
				mbrEntry.setApprovalDate(Calendar.getInstance().getTime());

				EntityUtil.saveOrUpdateEntity(mbrEntry);
				
				session.flush();

				giveMixedTransAuth(member.getMbrId());

				spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
				spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
				spIn.put(PARAM_KEY_ORDER_INDEX, "1");
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spIn);
				
				// Uye tanımlama acl bildirimi
				MemberUtil.notifPortalParamsForAcl(spIn, member, MemberConstants.MSG_PURPOSE_NEW_MEMBER_APPROVE_PORTAL, "");
			}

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
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MEMBER_APPROVE)
	public SP updateMemberApprove(SP spIn) throws KSPException {

		String mbrId = "";
		String title = "";
		String classCode;
		String typeCode;
		String sectorCodeOid;
		String subSectorCodeOid;
		String opMbrIdForEntry;
		String aloMkkKodu;
		String branchCode;
		String emktBranchCode;
		String emktBankCode;
		String mbrOpStat;
		String mbrEntryOid;
		String ivrCode;
		String mersisCode;
		String countryCodeOid;
		String portMngCustCustdAuth;
		String foreCustService;
		String hasCommitment;
		String hasFaxCommitment;
		String faxNo1;
		String faxNo2;
		String faxNo3;
		String custdClass;
		String portal;
		String gkDate;
		String menDate;
		String mt535;
		String mkkRegDate;
		String mkkExitDate;
		String mbrCancelDate;
		String ykkDate;
		String ykkNo;
		String gtbDate;
		String gtbNo;
		String outgoingDate;
		String outgoingNo;
		String opMbrOidForEntry;
		String lei;
		String typeOid;
		String financeCodeOid;
		Member opMember;
		Member opMemberForEntry;
		MemberEntry mbrEntry;
		int ostVersion;
		String eMbrStatusCode;
		String eMbrStatusDescObjid;
		String senderMember = spIn.getAsString(PARAM_KEY_SENDER);
		boolean emktBankCodeChange = false;
		boolean emktBranchCodeChange = false;
		boolean branchCodeChange = false;

		try {
			Session session = HibernateUtil.getSession();

			String sdrUserOid = spIn.getAsString(PARAM_KEY_SDR_USER_OID);
			spIn.put(PARAM_KEY_INFO_MSG, "");

			MbrUser batchUser = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER);
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_MBR_ENTRY_LIST); i++) {

				mbrEntryOid = spIn.getAsString(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID);

				mbrEntry = MemberUtil.getMemberEntry(mbrEntryOid, "", "", "");
				if (null == mbrEntry || !MemberConstants.OP_STAT_ENTRY.equals(mbrEntry.getOpStat()))
					throw new KSPException(U081_errorCode, "Değişiklik yapılacak üyenin MEMBER_ENTRIES tablosunda güncelleme işlemi için giriş kaydı olmalıdır.");
				
				if (sdrUserOid.equals(mbrEntry.getMbrUserEntry()))
					throw new KSPException(U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");
				
				Member member = MemberUtil.getMember(mbrEntry.getMbrId());
				if (null == member)
					throw new KSPException(U082_errorCode, "Değişiklik yapılacak üyenin MEMBERS tablosunda kaydı olmalıdır.");

				mbrId = Tools.defaultEmptyIfNull(mbrEntry.getMbrId());
				
				checkLei(mbrId, mbrEntry.getLei());

				classCode            = mbrEntry.getMemberClass().getMbrClassCode();
				typeCode             = mbrEntry.getMemberType().getMbrTypeCode();
				typeOid              = mbrEntry.getMemberType().getObjid();
				sectorCodeOid        = mbrEntry.getSector().getObjid();
				subSectorCodeOid     = mbrEntry.getSubSector().getObjid();
				portal               = mbrEntry.getPortal();
				ostVersion           = mbrEntry.getOstVersion();
				mt535                = mbrEntry.getMt535();
				financeCodeOid       = mbrEntry.getFinanceCodeOid();

				opMemberForEntry     = null != mbrEntry.getOpMbrIdOid() ? session.get(Member.class, mbrEntry.getOpMbrIdOid()) : null;
				opMbrIdForEntry      = null != opMemberForEntry               ? opMemberForEntry.getMbrId() : "";
				branchCode           = null != mbrEntry.getMkkBankBrach()     ? mbrEntry.getMkkBankBrach().getBranchCode() : "";
				emktBankCode         = null != mbrEntry.getEmktBank()         ? mbrEntry.getEmktBank().getBankCode() : "";
				emktBranchCode       = null != mbrEntry.getEmktBankBrach()    ? mbrEntry.getEmktBankBrach().getBranchCode() : "";
				eMbrStatusCode       = null != mbrEntry.getMemberStatus()     ? mbrEntry.getMemberStatus().getMbrStatusCode() : "";
				eMbrStatusDescObjid  = null != mbrEntry.getMemberStatusDesc() ? mbrEntry.getMemberStatusDesc().getObjid() : "";
				
				mbrOpStat            = Tools.defaultEmptyIfNull(mbrEntry.getMbrOpStat());
				opMbrOidForEntry     = Tools.defaultEmptyIfNull(mbrEntry.getOpMbrIdOid());
				title                = Tools.defaultEmptyIfNull(mbrEntry.getTitle());
				aloMkkKodu           = Tools.defaultEmptyIfNull(mbrEntry.getAloMkkKodu());
				countryCodeOid       = Tools.defaultEmptyIfNull(mbrEntry.getCountryCodeOid());
				portMngCustCustdAuth = Tools.defaultEmptyIfNull(mbrEntry.getPortMngCustCustdAuth());
				foreCustService      = Tools.defaultEmptyIfNull(mbrEntry.getYabanciSaklamaHizmeti());
				ivrCode              = Tools.defaultEmptyIfNull(mbrEntry.getIvrCode());
				mersisCode           = Tools.defaultEmptyIfNull(mbrEntry.getMersisCode());
				hasCommitment        = Tools.defaultEmptyIfNull(mbrEntry.getHasCommitment());
				hasFaxCommitment     = Tools.defaultEmptyIfNull(mbrEntry.getHasFaxCommitment());
				faxNo1               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo1());
				faxNo2               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo2());
				faxNo3               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo3());
				custdClass           = Tools.defaultEmptyIfNull(mbrEntry.getCustdClass());				
				gkDate               = Tools.defaultEmptyIfNull(mbrEntry.getGkDate());
				menDate              = Tools.defaultEmptyIfNull(mbrEntry.getMenDate());
				mkkRegDate           = Tools.defaultEmptyIfNull(mbrEntry.getMkkRegDate());
				mkkExitDate          = Tools.defaultEmptyIfNull(mbrEntry.getMkkExitDate());
				mbrCancelDate        = Tools.defaultEmptyIfNull(mbrEntry.getMbrCancelDate());
				ykkDate              = Tools.defaultEmptyIfNull(mbrEntry.getYkkDate());
				ykkNo                = Tools.defaultEmptyIfNull(mbrEntry.getYkkNo());
				gtbDate              = Tools.defaultEmptyIfNull(mbrEntry.getGtbDate());
				lei                  = Tools.defaultEmptyIfNull(mbrEntry.getLei());
				gtbNo                = Tools.defaultEmptyIfNull(mbrEntry.getGtbNo());
				outgoingDate         = Tools.defaultEmptyIfNull(mbrEntry.getOutgoingDate());
				outgoingNo           = Tools.defaultEmptyIfNull(mbrEntry.getOutgoingNo());
				
				MemberClass mClass    = MemberUtil.getMemberClassFromCode(classCode);
				MemberType mType      = mbrEntry.getMemberType();
				Sector sector         = session.get(Sector.class, sectorCodeOid);
				SubSector subSector   = session.get(SubSector.class, subSectorCodeOid);
				Bank emktBank         = MemberUtil.getBankByCode(emktBankCode);
				BankBranch emktBranch = MemberUtil.getBankBranchByCode(emktBankCode, emktBranchCode);
				BankBranch mkkBranch  = MemberUtil.getBankBranchByCode(MKK_BANK_CODE, branchCode);
				MemberStatus eMemberStatus         = MemberUtil.getMbrStatusByStatusCode(eMbrStatusCode);
				MemberStatusDesc eMemberStatusDesc = (StringUtils.isBlank(eMbrStatusDescObjid)) ? null : session.get(MemberStatusDesc.class, eMbrStatusDescObjid);
				
				if (eMbrStatusCode.equals(MEMBER_STATUS_CLOSED) || eMbrStatusCode.equals(MEMBER_STATUS_END_MEMBERSHIP))
					setMbrUserOpStat(member.getObjid(), senderMember, ISLEM_YAPAMAZ, ORDER_STATUE_COUNTER_PARTY_ACC_ENTERY_COMPLETED);
				
				if (!StringUtils.isEmpty(opMbrOidForEntry) && !opMbrOidForEntry.equals(member.getOpMbrIdOid())) {
					SP notif = new SP();
					notif.putAll(spIn);

					String mbrEntryOpMbr = session.get(Member.class, mbrEntry.getOpMbrIdOid()).getMbrId();
					
					if (!mbrEntry.getMbrId().equals(mbrEntryOpMbr)) {
						if (ostVersion == 3) {
							spIn.put(PARAM_KEY_HAS_INFO_MSG, "1");
							spIn.put(PARAM_KEY_INFO_MSG, "Yetki veren üyeye bağlı, sertifikası dolmamış ve aktif statüde en az bir kullanıcı olmalıdır.");
						}

						if (!member.getOpMbrIdOid().equals(member.getObjid()) && !member.getMbrId().equals(KSPConstants.MKK_CODE)
						        && !member.getMbrId().equals(KSPConstants.TAKASBANK_CODE)
						        && !member.getMbrId().equals(KSPConstants.YKF_CODE)) {
							
							deleteMemberAuthorities(member.getObjid(), member.getOpMbrIdOid(), batchUser.getObjid());

							if (spIn.existsKey(PARAM_KEY_HAS_INFO_MSG))
								spIn.put(PARAM_KEY_INFO_MSG, spIn.getAsString(PARAM_KEY_INFO_MSG) + "\n" + INFO_CHECK_USERS);
							else {
								spIn.put(PARAM_KEY_HAS_INFO_MSG, "1");
								spIn.put(PARAM_KEY_INFO_MSG, INFO_CHECK_USERS);
							}
						}
					}
					else {
						if (!member.getOpMbrIdOid().equals(member.getObjid()) && !member.getMbrId().equals(KSPConstants.MKK_CODE)
						        && !member.getMbrId().equals(KSPConstants.TAKASBANK_CODE)
						        && !member.getMbrId().equals(KSPConstants.YKF_CODE)) {
							
							deleteMemberAuthorities(member.getObjid(), member.getOpMbrIdOid(), batchUser.getObjid());
							
							if (!mbrEntry.getMbrId().equals(mbrEntryOpMbr))
								updateMbrUsersToDG(member.getObjid());
							
							if (spIn.existsKey(PARAM_KEY_HAS_INFO_MSG))
								spIn.put(PARAM_KEY_INFO_MSG, spIn.getAsString(PARAM_KEY_INFO_MSG) + "\n" + INFO_CHECK_USERS);
							else {
								spIn.put(PARAM_KEY_HAS_INFO_MSG, "1");
								spIn.put(PARAM_KEY_INFO_MSG, INFO_CHECK_USERS);
							}
						}
					}

					opMember = session.get(Member.class, member.getOpMbrIdOid());
					
					notif.put(PARAM_KEY_MEMBER, member.getMbrId());
					notif.put(PARAM_KEY_MEMBER_CODE, member.getMbrId());
					notif.put(PARAM_KEY_MEMBER_TITLE, member.getTitle());
					notif.put(PARAM_KEY_OLD_OP_MBR_ID, opMember.getMbrId());
					notif.put(PARAM_KEY_OLD_OP_MEMBR_TITLE, opMember.getTitle());
					notif.put(PARAM_KEY_OP_MBR_ID, opMemberForEntry.getMbrId());
					notif.put(PARAM_KEY_OP_MEMBR_TITLE, opMemberForEntry.getTitle());
					notif.remove(PARAM_KEY_PURPOSE);
					notif.remove(PARAM_KEY_MSG_FUNCTION_OID);
					notif.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_UPDATE_OST_MEMBER_APPROVE));
					notif.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_UPDATE_OST_MEMBER_APPROVE);
					notif.put(PARAM_KEY_TYPE, KSPConstants.UYE);
					notif.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
					notif.put(PARAM_KEY_ORDER_INDEX, "1");
					notif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					
					SP notifSP = new SP();
					notifSP.putAll(notif);

					if (StringUtils.equals(mbrEntryOpMbr, member.getMbrId()))
						notif.put(PARAM_KEY_OST1, MemberConstants.SAME);
					else {
						notif.put(PARAM_KEY_OST2, MemberConstants.DIFFERENT);
						notifSP.put(PARAM_KEY_OST2, MemberConstants.DIFFERENT);
						notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
						notifSP.put(PARAM_KEY_MEMBER, mbrEntryOpMbr);
						ServiceExecuter.execute(notifSP);
					}

					ServiceExecuter.execute(notif);

					notif.remove(PARAM_KEY_PURPOSE);
					notif.remove(PARAM_KEY_MSG_FUNCTION_OID);
					notif.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_UPDATE_OST_MEMBER_APPROVE_MKK));
					notif.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_UPDATE_OST_MEMBER_APPROVE_MKK);
					notif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(notif);
				}

				SP spControl = new SP();
				spControl.put(PARAM_KEY_MBR_ID, mbrId);
				spControl.put(PARAM_KEY_MBR_TYPE_CODE, typeCode);
				spControl.put(PARAM_KEY_OP_MBR_ID, opMbrIdForEntry);
				spControl.put(PARAM_KEY_ALO_MKK_KODU, aloMkkKodu);
				spControl.put(PARAM_KEY_IVR_CODE, ivrCode);
				spControl.put(PARAM_KEY_MERSIS_CODE, mersisCode);
				spControl.put(PARAM_KEY_OST_VERSION, ostVersion);

				MemberUtil.controlUpdateMember(spControl, member, mClass, mType, sector.getObjid(), subSector.getObjid(), emktBranch, mkkBranch);

				String mbrTitle            = Tools.defaultEmptyIfNull(member.getTitle());
				String mbrCountryCodeOid   = Tools.defaultEmptyIfNull(member.getCountryCodeOid());
				String mbrForeignFlg       = Tools.defaultEmptyIfNull(member.getForeignFlg());
				String mbrMbrOpStat        = Tools.defaultEmptyIfNull(member.getMbrOpStat());
				String mbrHasCommitment    = Tools.defaultEmptyIfNull(member.getHasCommitment());
				String mbrHasFaxCommitment = Tools.defaultEmptyIfNull(member.getHasFaxCommitment());
				String mbrFaxNo1           = Tools.defaultEmptyIfNull(member.getFaxNo1());
				String mbrFaxNo2           = Tools.defaultEmptyIfNull(member.getFaxNo2());
				String mbrFaxNo3           = Tools.defaultEmptyIfNull(member.getFaxNo3());
				String mbrgkDate           = Tools.defaultEmptyIfNull(member.getGkDate());
				String mbrmenDate          = Tools.defaultEmptyIfNull(member.getMenDate());
				String mbrmt535            = Tools.defaultEmptyIfNull(member.getMt535());
				String mbrmkkRegDate       = Tools.defaultEmptyIfNull(member.getMkkRegDate());
				String mbrmkkExitDate      = Tools.defaultEmptyIfNull(member.getMkkExitDate());
				String mbrmbrCancelDate    = Tools.defaultEmptyIfNull(member.getMbrCancelDate());
				String mbrykkDate          = Tools.defaultEmptyIfNull(member.getYkkDate());
				String mbrykkNo            = Tools.defaultEmptyIfNull(member.getYkkNo());
				String mbrgtbDate          = Tools.defaultEmptyIfNull(member.getGtbDate());
				String mbrgtbNo            = Tools.defaultEmptyIfNull(member.getGtbNo());
				String mbroutgoingDate     = Tools.defaultEmptyIfNull(member.getOutgoingDate());
				String mbroutgoingNo       = Tools.defaultEmptyIfNull(member.getOutgoingNo());
				String mbrLei              = Tools.defaultEmptyIfNull(member.getLei());
				String mbrMngCustCustdAuth = Tools.defaultEmptyIfNull(member.getPortMngCustCustdAuth());
				String mbrYabSakHiz        = Tools.defaultEmptyIfNull(member.getYabanciSaklamaHizmeti());
				String mbrAloMkkKodu       = Tools.defaultEmptyIfNull(member.getAloMkkKodu());
				String mbrIvrCode          = Tools.defaultEmptyIfNull(member.getIvrCode());
				String mbrMersisCode       = Tools.defaultEmptyIfNull(member.getMersisCode());
				String mbrCustdClass       = Tools.defaultEmptyIfNull(member.getCustdClass());
				
				String mbrMkkBankBrachCode  = null != member.getMkkBankBrach()  ? member.getMkkBankBrach().getBranchCode() : "";
				String mbrEmktBankCode      = null != member.getEmktBank()      ? member.getEmktBank().getBankCode() : "";
				String mbrEmktBankBrachCode = null != member.getEmktBankBrach() ? member.getEmktBankBrach().getBranchCode() : "";
				String mbrStatusCode        = null != member.getMemberStatus()  ? member.getMemberStatus().getMbrStatusCode() : "";
				String mbrStatusCodeDesc    = null != member.getMemberStatus()  ? member.getMemberStatus().getMbrStatusDesc() : "";
				
				String mbrOpMbrId           = StringUtils.isNotEmpty(member.getOpMbrIdOid()) ? session.get(Member.class, member.getOpMbrIdOid()).getMbrId() : "";
				String mbrMemberClassCode   = member.getMemberClass().getMbrClassCode();
				String mbrMemberTypeOid     = member.getMemberType().getObjid();
				int mbrOstVersion           = member.getOstVersion();
				String mbrPortal            = member.getPortal();
				
				MemberStatusDesc mbrStatusDesc = member.getMemberStatusDesc();
				
				boolean bildirim = false;
				boolean bildirimMbrStatus = false;
				if (!title.equals(mbrTitle)) {
					member.setTitle(title);
					bildirim = true;

					String newMemberId = getNewMemberId(member.getMbrId());

					UpdatedMbrCode newUmc = new UpdatedMbrCode();
					newUmc.setNewMbrId(StringUtils.isNotEmpty(newMemberId) ? newMemberId : member.getMbrId());
					newUmc.setNewMbrTitle(title);
					newUmc.setOldMbrId(member.getMbrId());
					newUmc.setOldMbrTitle(mbrTitle);
					newUmc.setUpdatedDate(new MKKDateTime().getDateTime());
					
					EntityUtil.saveOrUpdateEntity(newUmc);
				}

				if (!countryCodeOid.equals(mbrCountryCodeOid))
					member.setCountryCodeOid(countryCodeOid);
				if (!"N".equals(mbrForeignFlg))
					member.setForeignFlg("N");
				if (!mbrOpStat.equals(mbrMbrOpStat))
					member.setMbrOpStat(mbrOpStat);
				if (!hasCommitment.equals(mbrHasCommitment))
					member.setHasCommitment(hasCommitment);
				if (!hasFaxCommitment.equals(mbrHasFaxCommitment))
					member.setHasFaxCommitment(hasFaxCommitment);
				if (!faxNo1.equals(mbrFaxNo1))
					member.setFaxNo1(faxNo1);
				if (!faxNo2.equals(mbrFaxNo2))
					member.setFaxNo2(faxNo2);
				if (!lei.equals(mbrLei))
					member.setLei(lei);
				if (!faxNo3.equals(mbrFaxNo3))
					member.setFaxNo3(faxNo3);
				if (!portMngCustCustdAuth.equals(mbrMngCustCustdAuth))
					member.setPortMngCustCustdAuth(portMngCustCustdAuth);
				if (!foreCustService.equals(mbrYabSakHiz))
					member.setYabanciSaklamaHizmeti(foreCustService);
				if (!branchCode.equals(mbrMkkBankBrachCode)) {
					if (mkkBranch != null)
						member.setMkkBankBrach(mkkBranch);
					emktBankCodeChange = true;
				}
				
				if (!emktBankCode.equals(mbrEmktBankCode)) {
					if (emktBank != null)
						member.setEmktBank(emktBank);
					emktBranchCodeChange = true;
				}
				
				// emkt banka kodu + emkt şube kodu değişmiş mi kontrolü yapmakgerekiyor
				if (!(emktBankCode + emktBranchCode).equals(mbrEmktBankCode + mbrEmktBankBrachCode)) {
					if (emktBranch != null)
						member.setEmktBankBrach(emktBranch);
					branchCodeChange = true;
				}
				
				if (!mbrCustdClass.equals(custdClass))
					member.setCustdClass(custdClass);
				if (!mbrgkDate.equals(gkDate))
					member.setGkDate(mbrEntry.getGkDate());
				if (!mbrmenDate.equals(menDate))
					member.setMenDate(mbrEntry.getMenDate());
				if (!mbrmt535.equals(mt535))
					member.setMt535(mbrEntry.getMt535());
				if (!mbrmkkRegDate.equals(mkkRegDate))
					member.setMkkRegDate(mbrEntry.getMkkRegDate());
				if (!mbrmkkExitDate.equals(mkkExitDate))
					member.setMkkExitDate(mbrEntry.getMkkExitDate());
				if (!mbrmbrCancelDate.equals(mbrCancelDate))
					member.setMbrCancelDate(mbrEntry.getMbrCancelDate());
				if (!mbrykkDate.equals(ykkDate))
					member.setYkkDate(mbrEntry.getYkkDate());
				if (!mbrykkNo.equals(ykkNo))
					member.setYkkNo(ykkNo);
				if (!mbrgtbDate.equals(gtbDate))
					member.setGtbDate(mbrEntry.getGtbDate());
				if (!mbrgtbNo.equals(gtbNo))
					member.setGtbNo(gtbNo);
				if (!mbroutgoingDate.equals(outgoingDate))
					member.setOutgoingDate(mbrEntry.getOutgoingDate());
				if (!mbroutgoingNo.equals(outgoingNo))
					member.setOutgoingNo(outgoingNo);
				
				Member opMbr = MemberUtil.getMember(opMbrIdForEntry);
				
				if (!opMbrIdForEntry.equals(mbrOpMbrId)) {
					member.setOpMbrIdOid(opMbr.getObjid());
					mbrEntry.setOpMbrIdOid(opMbr.getObjid());
					member.setSendMember(member.getObjid());
				}
				
				if (!classCode.equals(mbrMemberClassCode))
					member.setMemberClass(mClass);
				
				if (!typeOid.equals(mbrMemberTypeOid)) {
					member.setMemberType(mType);

					updateMbrTypeOid(member.getObjid(), mType.getObjid());

					SP notifSP = new SP();
					notifSP.putAll(spIn);
					notifSP.put(PARAM_KEY_MEMBER_CODE, member.getMbrId());
					notifSP.put(PARAM_KEY_MEMBER_TITLE, member.getTitle());
					notifSP.put(PARAM_KEY_MEMBER_TYPE, mType.getMbrTypeDesc());
					notifSP.remove(PARAM_KEY_PURPOSE);
					notifSP.remove(PARAM_KEY_MSG_FUNCTION_OID);
					notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_TU12_MBR_TYPE_UPDATE));
					notifSP.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_TU12_MBR_TYPE_UPDATE);
					notifSP.put(PARAM_KEY_TYPE, KSPConstants.UYE);
					notifSP.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
					notifSP.put(PARAM_KEY_ORDER_INDEX, "1");
					notifSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(notifSP);
				}

				if (!sectorCodeOid.equals(member.getSector().getObjid()))
					member.setSector(sector);
				if (!subSectorCodeOid.equals(member.getSubSector().getObjid()))
					member.setSubSector(subSector);
				if (!aloMkkKodu.equals(mbrAloMkkKodu))
					member.setAloMkkKodu(aloMkkKodu);
				if (!ivrCode.equals(mbrIvrCode))
					member.setIvrCode(ivrCode);
				if (!mersisCode.equals(mbrMersisCode))
					member.setMersisCode(mersisCode);
				if (ostVersion != mbrOstVersion)
					member.setOstVersion(ostVersion);
				if (!eMbrStatusCode.equals(mbrStatusCode)) {
					member.setMemberStatus(eMemberStatus);
					bildirimMbrStatus = true;
				}
				
				if (!(mbrStatusDesc != null && eMemberStatusDesc.equals(mbrStatusDesc))) {
					member.setMemberStatusDesc(eMemberStatusDesc);
					bildirimMbrStatus = true;
				}
				
				if (!StringUtils.equals(member.getFinanceCodeOid(), financeCodeOid))
					member.setFinanceCodeOid(financeCodeOid);
				
				if (!StringUtils.equals(mbrPortal, portal)) {
					member.setPortal(portal);
				}
				
				member.setTaxNo(Tools.defaultEmptyIfNull(mbrEntry.getTaxNo()));
				member.setTaxoffice(Tools.defaultEmptyIfNull(mbrEntry.getTaxoffice()));
				member.setMersisTitle(Tools.defaultEmptyIfNull(mbrEntry.getMersisTitle()));
				member.setGibTitle(Tools.defaultEmptyIfNull(mbrEntry.getGibTitle()));
				member.setMemberShipFee(mbrEntry.getMemberShipFee());
				member.setMemberShipFeeDate(mbrEntry.getMemberShipFeeDate());

				List<MbrBicCodeEntry> bicEntryList = MemberUtil.getMbrBicCodeEntries(mbrEntryOid);
				List<MbrBicCode> bicList = null;
				boolean bicExist = true;
				MbrBicCode bic = null;
				for (int m = 0; m < bicEntryList.size(); m++) {
					MbrBicCodeEntry bice = bicEntryList.get(m);
					if (bicExist) {
						bicList = MemberUtil.getMbrBicCodes(bice.getMbrIdOid());
						for (int a = 0; a < bicList.size(); a++) {
							MbrBicCode oldBic = bicList.get(a);
							oldBic.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(oldBic);
						}
						
						bicExist = false;
					}
					
					bic = new MbrBicCode();
					bic.setBicCode(bice.getBicCode());
					bic.setCbFlag(bice.getCbFlag());
					bic.setMbrIdOid(bice.getMbrIdOid());
					EntityUtil.saveOrUpdateEntity(bic);
					
					bice.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					bice.setOpStat(MemberConstants.OP_STAT_APPROVE);
					if (bice.getMbrBicCodeOid() == null)
						bice.setMbrBicCodeOid(bic.getObjid());
					
					EntityUtil.saveOrUpdateEntity(bice);
					
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, m, MemberConstants.BIC_PARAM_BIC_CODE, bic.getBicCode());
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, m, MemberConstants.BIC_PARAM_CB_FLAG , bic.getCbFlag());
					spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, m, MemberConstants.BIC_PARAM_OBJID   , bic.getObjid());
				}
				
				member.setHasOiAsyncService(mbrEntry.getHasOiAsyncService());
				EntityUtil.saveOrUpdateEntity(member);

				if (bildirim) {
					SP notifSP = new SP();
					notifSP.putAll(spIn);
					notifSP.put(PARAM_KEY_MBR_ID, member.getMbrId());
					notifSP.put(PARAM_KEY_NEW_TITLE, title);
					notifSP.put(PARAM_KEY_NEW_IVR_CODE, ivrCode);
					notifSP.put(PARAM_KEY_LAST_CHANGE_DATE, new MKKDateTime(true).toDateString("/"));
					notifSP.put(PARAM_KEY_OLD_TITLE, mbrTitle);
					notifSP.put(PARAM_KEY_OLD_IVR_CODE, mbrIvrCode);
					notifSP.remove(PARAM_KEY_PURPOSE);
					notifSP.remove(PARAM_KEY_MSG_FUNCTION_OID);
					notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_TU12_MBR_TITLE_IVR_UPDATE));
					notifSP.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_TU12_MBR_TITLE_IVR_UPDATE);
					notifSP.put(PARAM_KEY_TYPE, KSPConstants.UYE);
					notifSP.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
					notifSP.put(PARAM_KEY_ORDER_INDEX, "1");
					notifSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(notifSP);
				}
				
				if (bildirimMbrStatus) {
					SP notifSP = new SP();
					notifSP.putAll(spIn);
					notifSP.put(PARAM_KEY_MEMBER_CODE, member.getMbrId());
					notifSP.put(PARAM_KEY_MEMBER_TITLE, member.getTitle());
					notifSP.put(PARAM_KEY_NEW_STATUS, eMemberStatus.getMbrStatusDesc());
					notifSP.put(PARAM_KEY_OLD_STATUS, mbrStatusCodeDesc);
					notifSP.put(PARAM_KEY_NEW_STATUS_DESC, eMemberStatusDesc.getMemberStatusDesc());
					notifSP.put(PARAM_KEY_OLD_STATUS_DESC, mbrStatusDesc != null ? mbrStatusDesc.getMemberStatusDesc() : "");
					notifSP.remove(PARAM_KEY_PURPOSE);
					notifSP.remove(PARAM_KEY_MSG_FUNCTION_OID);
					notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_TU12_MBR_STATUS_UPDATE));
					notifSP.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_TU12_MBR_STATUS_UPDATE);
					notifSP.put(PARAM_KEY_TYPE, KSPConstants.UYE);
					notifSP.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
					notifSP.put(PARAM_KEY_ORDER_INDEX, "1");
					notifSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(notifSP);
				}

				if (member.getMemberClass().getMbrClassCode().equals("IH")) {
					SP notifSP = new SP();
					StringBuilder ihracTuruBuilder = new StringBuilder();

					if (member.getMbrId().equals(mbrEntry.getMbrId())) {
						notifSP.put(PARAM_KEY_MBR_ID_OID, mbrEntry.getObjid());

						Iterator<MbrIssueClassEntry> it = mbrEntry.getMbrIssueClassEntry().iterator();
						MbrIssueClassEntry mbrIssueClassEntry;

						while (it.hasNext()) {
							mbrIssueClassEntry = it.next();

							MbrIssueClass mbrIssueClass;

							if (null != mbrIssueClassEntry.getUpdatingMbrIssueClass()) {
								mbrIssueClass = mbrIssueClassEntry.getUpdatingMbrIssueClass();
								if (!mbrIssueClass.getBorsaYatirimFonu().equals(mbrIssueClassEntry.getBorsaYatirimFonu())
										&& mbrIssueClassEntry.getBorsaYatirimFonu().equals("Y"))
									ihracTuruBuilder.append("Borsa Yatırım Fonu, ");
								if (!mbrIssueClass.getDibs().equals(mbrIssueClassEntry.getDibs()) && mbrIssueClassEntry.getDibs().equals("Y"))
									ihracTuruBuilder.append("DIBS, ");
								if (!mbrIssueClass.getTest().equals(mbrIssueClassEntry.getTest()) && mbrIssueClassEntry.getTest().equals("Y"))
									ihracTuruBuilder.append("Test, ");
								if (!mbrIssueClass.getDiger().equals(mbrIssueClassEntry.getDiger()) && mbrIssueClassEntry.getDiger().equals("Y"))
									ihracTuruBuilder.append("Diğer, ");
								if (!mbrIssueClass.getVdk().equals(mbrIssueClassEntry.getVdk()) && mbrIssueClassEntry.getVdk().equals("Y"))
									ihracTuruBuilder.append("Diğer Menkul Kıymet, ");
								if (!mbrIssueClass.getVarant().equals(mbrIssueClassEntry.getVarant()) && mbrIssueClassEntry.getVarant().equals("Y"))
									ihracTuruBuilder.append("Yapılandırılmış Ürünler, ");
								if (!mbrIssueClass.getOzelSektorBorclanmaAraci().equals(mbrIssueClassEntry.getOzelSektorBorclanmaAraci())
										&& mbrIssueClassEntry.getOzelSektorBorclanmaAraci().equals("Y"))
									ihracTuruBuilder.append("OSBA, ");
								if (!mbrIssueClass.getYatirimFonu().equals(mbrIssueClassEntry.getYatirimFonu())
										&& mbrIssueClassEntry.getYatirimFonu().equals("Y"))
									ihracTuruBuilder.append("Yatırım Fonu, ");
								if (!mbrIssueClass.getHisseSenedi().equals(mbrIssueClassEntry.getHisseSenedi())
										&& mbrIssueClassEntry.getHisseSenedi().equals("Y"))
									ihracTuruBuilder.append("Pay Senedi, ");
								if (!mbrIssueClass.getElus().equals(mbrIssueClassEntry.getElus()) && mbrIssueClassEntry.getElus().equals("Y"))
									ihracTuruBuilder.append("Elüs, ");
								if (!mbrIssueClass.getYyf().equals(mbrIssueClassEntry.getYyf()) && mbrIssueClassEntry.getYyf().equals("Y"))
									ihracTuruBuilder.append("Yyf, ");
							}
						}
						
						String ihracTuru = ihracTuruBuilder.toString();
						if (ihracTuru.length() > 4)
							ihracTuru = ihracTuru.substring(0, ihracTuru.length() - 2);
						
						notifSP.put(PARAM_KEY_MBR_ID, mbrId);
						notifSP.put(PARAM_KEY_TITLE, title);
						notifSP.put(PARAM_KEY_IHRAC_TURU, ihracTuru);
						notifSP.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_MKK_NOTIF));
						notifSP.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_MKK_NOTIF);
						notifSP.put(PARAM_KEY_TYPE, KSPConstants.UYE);
						notifSP.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
						notifSP.put(PARAM_KEY_ORDER_INDEX, "1");
						notifSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
						notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
						ServiceExecuter.execute(notifSP);
					}
				}

				setMbrNoteForApprove(mbrEntry, member);
				setMbrMicDefForApprove(mbrEntry, member);
				setMbrBankDetailForApprove(mbrEntry, member);
				setCertMbrForApprove(mbrEntry, member, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), true);
				setMbrIssueClassForApprove(mbrEntry, member);

				MemberUtil.setPoolAccounts(mbrId, classCode, typeCode, custdClass);

				mbrEntry.setOpStat(MemberConstants.OP_STAT_APPROVE);
				mbrEntry.setMbrUserApprove(sdrUserOid);
				mbrEntry.setApprovalDate(Calendar.getInstance().getTime());

				EntityUtil.saveOrUpdateEntity(mbrEntry);
				
				session.flush();

				spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
				spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
				spIn.put(PARAM_KEY_ORDER_INDEX, "1");
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spIn);

				// Uye tanımlama acl bildirimi
				MemberUtil.notifPortalParamsForAcl(spIn, member, MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_APPROVE_PORTAL, "");

				if (eMbrStatusCode.equals(MEMBER_STATUS_CANCELED))
					processMevitasReportsForClosedMember(member, spIn);
			}

			if (emktBankCodeChange || emktBranchCodeChange || branchCodeChange) {
				spIn.remove(PARAM_KEY_PURPOSE);
				spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
				spIn.put(PARAM_KEY_MBR_ID, mbrId);
				spIn.put(PARAM_KEY_MBR_TITLE, title);
				spIn.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_TU12_NOTIF_EMKTCODES_UPDATE);
				spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
				spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
				spIn.put(PARAM_KEY_ORDER_INDEX, "1");
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spIn);
			}
		
			return spIn;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	/**
	 * Üye bilgilerini siler. Üyeye ait iletişim, irtibat, banka ve yetki bilgilerinin yanısıra üyede açılmış olan havuz hesaplarını siler. Silinmek istenen üyeye ait normal hesap, talimat veya kıymet
	 * olmamlıdır.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_MEMBER_APPROVE)
	public SP deleteMemberApprove(SP spIn) throws KSPException {

		try {
			String sdrUserOid = spIn.getAsString(PARAM_KEY_SDR_USER_OID);

			String objid;
			String mbrEntryOid;
			MemberEntry mbrEntry;
			String cancelComment;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_MBR_ENTRY_LIST); i++) {

				mbrEntryOid = spIn.getAsString(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID);

				mbrEntry = MemberUtil.getMemberEntry(mbrEntryOid, "", "", "");
				if (null == mbrEntry || !MemberConstants.OP_STAT_ENTRY.equals(mbrEntry.getOpStat()))
					throw new KSPException(U083_errorCode, "Silinen üye koduna ait MEMBER_ENTRIES tablosunda silme işlemi için giriş durumunda kayıt olmalıdır.");
				
				if (sdrUserOid.equals(mbrEntry.getMbrUserEntry()))
					throw new KSPException(U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");

				cancelComment = null != mbrEntry.getCancelComment() ? mbrEntry.getCancelComment() : "";
				Member member = MemberUtil.getMember(mbrEntry.getMbrId());
				if (null == member)
					throw new KSPException(U084_errorCode, "Silinecek üyenin MEMBERS tablosunda kaydı olmalıdır.");

				MemberUtil.controlDeleteMember(member);

				member.setCancelComment(cancelComment);
				member.setRecordStatus(STATUS_DELETED);
				
				// delete MEMBER_FOLDERS
				MemberUtil.deleteMemberObject(MemberFolder.class, member.getObjid(), QUERY_PARAM_MBR_ID_OID);

				objid = member.getObjid();
				EntityUtil.saveOrUpdateEntity(member);

				deleteMemberRelations(member);

				mbrEntry.setOpStat(MemberConstants.OP_STAT_APPROVE);
				mbrEntry.setMbrUserApprove(sdrUserOid);
				mbrEntry.setApprovalDate(Calendar.getInstance().getTime());

				List<MbrBicCodeEntry> bicEntryList = MemberUtil.getMbrBicCodeEntries(mbrEntryOid);
				List<MbrBicCode> bicList = new ArrayList<>();
				boolean bicExist = true;
				int index = 0;
				for (int m = 0; m < bicEntryList.size(); m++) {
					MbrBicCodeEntry bice = bicEntryList.get(m);
					MbrBicCode bic = null;
					if (bicExist) {
						bicList = MemberUtil.getMbrBicCodes(bice.getMbrIdOid());
						bicExist = false;
					}
					
					if (!bicList.isEmpty()) {
						bic = bicList.get(m);
						bic.setRecordStatus(STATUS_DELETED);
						spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, index, MemberConstants.BIC_PARAM_BIC_CODE, bic.getBicCode());
						spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, index, MemberConstants.BIC_PARAM_CB_FLAG , bic.getCbFlag());
						spIn.put(MemberConstants.ACL_PARAM_MBR_NOTES, index, MemberConstants.BIC_PARAM_OBJID   , bic.getObjid());
						index++;
						
						EntityUtil.saveOrUpdateEntity(bic);
						if (bice.getMbrBicCodeOid() == null)
							bice.setMbrBicCodeOid(bic.getObjid());
					}
					
					bice.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					bice.setOpStat(MemberConstants.OP_STAT_APPROVE);
					EntityUtil.saveOrUpdateEntity(bice);
				}

				EntityUtil.saveOrUpdateEntity(mbrEntry);
				
				HibernateUtil.getSession().flush();

				spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
				spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
				spIn.put(PARAM_KEY_ORDER_INDEX, "1");
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spIn);

				spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
				spIn.remove(PARAM_KEY_PURPOSE);
				spIn.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_DELETE_MEMBER_APPROVE_PORTAL);
				spIn.put("mksMemberOid", objid);
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spIn;
	}

	/**
	 * Üye bilgilerini siler. Üyeye ait iletişim, irtibat, banka ve yetki bilgilerinin yanısıra üyede açılmış olan havuz hesaplarını siler. Silinmek istenen üyeye ait normal hesap, talimat veya kıymet
	 * olmamlıdır.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_MEMBER_ENTRY)
	public SP cancelMemberEntry(SP spIn) throws KSPException {
		try {
			String sdrUserOid = spIn.getAsString(PARAM_KEY_SDR_USER_OID);

			Session session = HibernateUtil.getSession();
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_MBR_ENTRY_LIST); i++) {

				String mbrEntryOid = spIn.getAsString(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID);

				MemberEntry mbrEntry = MemberUtil.getMemberEntry(mbrEntryOid, "", "", "");
				if (null == mbrEntry || !MemberConstants.OP_STAT_ENTRY.equals(mbrEntry.getOpStat()))
					throw new KSPException(U085_errorCode, "İptal edilecek kayda ait MEMBER_ENTRIES tablosunda giriş durumunda kayıt olmalıdır.");
				
				if (sdrUserOid.equals(mbrEntry.getMbrUserEntry()))
					throw new KSPException(U091_errorCode, "İşlem girişi yapan kullanıcı ile ilgili işlemin onayını yapan kullanıcı aynı olmamalıdır.");

				mbrEntry.setOpStat(MemberConstants.OP_STAT_CANCEL);
				mbrEntry.setMbrUserApprove(sdrUserOid);
				mbrEntry.setApprovalDate(Calendar.getInstance().getTime());

				List<MbrBicCodeEntry> bicEntryList = MemberUtil.getMbrBicCodeEntries(mbrEntryOid);
				for (int m = 0; m < bicEntryList.size(); m++) {
					MbrBicCodeEntry bice = bicEntryList.get(m);
					bice.setAppCancMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					bice.setOpStat(MemberConstants.OP_STAT_CANCEL);
					EntityUtil.saveOrUpdateEntity(bice);
				}

				EntityUtil.saveOrUpdateEntity(mbrEntry);
				session.flush();
				
				spIn.put(PARAM_KEY_TYPE, KSPConstants.UYE);
				spIn.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
				spIn.put(PARAM_KEY_ORDER_INDEX, "1");
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(spIn);
			}
			
			return spIn;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spIn;
	}
	
	// ------------------------------------------------------------------------------ DELETE METHODS -----------------------------------------------------------------------------------
	/**
	 * Üyeye ait; yetki,banka,iletişim,not ve havuz hesapları gibi detay bilgileri siler.
	 * 
	 * @param member üye bilgilerini tutan nesne
	 * @throws KSPException
	 */
	public static void deleteMemberRelations(Member member) throws KSPException {

		try {
			String memberOid = member.getObjid();
			
			// delete NOTIF_MBR_MAIL_ADDRESSES
			MemberUtil.deleteMemberObject(NotifMbrMailAddress.class, memberOid, QUERY_PARAM_MBR_ID_OID);
			
			// Delete MBR_MIC_DEFS
			deleteMemberObject(MbrMicDef.class, memberOid);
		
			// Delete ADDRESSES
			MemberUtil.deleteMemberObject(Address.class, memberOid, QUERY_PARAM_MBR_ID_OID);
			
			// Delete MBR_NOTES
			deleteMemberObject(MbrNote.class, memberOid);

			// Delete MBR_BANK_DETAILS
			deleteMemberObject(MbrBankDetails.class, memberOid);

			// Delete CERTIFICATED_MEMBERS
			deleteMemberObject(CertifiedMember.class, memberOid);

			// Delete MBR_ISSUE_CLASS
			deleteMemberObject(MbrIssueClass.class, memberOid);
			
			// Delete pool accounts if exist
			deleteMemberPoolAccounts(member);

			// Delete FopNotifParam
			MemberUtil.deleteMemberObject(FopNotifParam.class, memberOid, QUERY_PARAM_MBR_ID_OID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Üye ile ilişkili tablolardaki kayıtları toplu siler
	 * 
	 * Default kriter : member.objid
	 * 
	 * @param objectName
	 * @param mbrIdOid
	 * @throws KSPException
	 */
	private static void deleteMemberObject(Class<?> entityClass, String mbrIdOid) throws KSPException {
		MemberUtil.deleteMemberObject(entityClass, mbrIdOid, "member.objid");
	}
	
	/**
	 * Üyeye ait havuz hesaplarını toplu siler.
	 * 
	 * @param member
	 * @throws KSPException
	 */
	private static void deleteMemberPoolAccounts(Member member) throws KSPException {
		String mbrID         = member.getMbrId();
		String mbrClassCode  = member.getMemberClass().getMbrClassCode();
		String mbrTypeCode   = member.getMemberType().getMbrTypeCode();
		String mbrCusterCode = member.getCustdClass();
		
		try {
			List<String> poolAccountList = getPoolAccountList(mbrClassCode, mbrTypeCode, mbrCusterCode);
			
			// Delete AccsInMbrs
			deleteAccounts(mbrID, poolAccountList, false);
			
			// Delete Accounts
			deleteAccounts(mbrID, poolAccountList, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Üye altında tanımlı kullanıcıların yetkilerini siler
	 * 
	 * @param mbrIdOid
	 * @param opMbrIdOid
	 * @param userOid
	 * @throws KSPException
	 */
	private static void deleteMemberAuthorities(String mbrIdOid, String opMbrIdOid, String userOid) throws KSPException {
		try {
			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_MBR_ID_OID           , mbrIdOid);
			tempSp.put(PARAM_KEY_AUTH_FOR_MBR_ID_OID  , opMbrIdOid);
			tempSp.put(PARAM_KEY_SENDER_USER_OID_TU10 , userOid);
			tempSp.put(PARAM_KEY_SENDER_USER_OID_TU12 , userOid);
			tempSp.put(PARAM_KEY_ENTERANCE_DATE       , new MKKDateTime(true).toDateString());
			tempSp.put(PARAM_KEY_APP_DATE             , new MKKDateTime(true).toDateString());
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_DELETE_MEMBER_AUTHORITIES);
			ServiceExecuter.execute(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	// ------------------------------------------------------------------------------ UTILITY METHODS -----------------------------------------------------------------------------------
	/**
	 * PeriodicalReport ve MemberFolder entity lerinin mbrTypeOid alanını toplu günceller
	 * 
	 * @param mbrIdOid
	 * @param mbrTypeOid
	 * @throws KSPException
	 */
	private static void updateMbrTypeOid(String mbrIdOid, String mbrTypeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> updatePeriodicalReportStmt = session.createQuery("update PeriodicalReport set mbrTypeOid = :mbrTypeOid where mbrCodeOid = :mbrIdOid ");
			updatePeriodicalReportStmt.setParameter(QUERY_PARAM_MBR_TYPE_OID , mbrTypeOid);
			updatePeriodicalReportStmt.setParameter(QUERY_PARAM_MBR_ID_OID   , mbrIdOid);
			int updatedObjCount = updatePeriodicalReportStmt.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("updateMbrTypeOid >> %d [ PeriodicalReport ] records updated", updatedObjCount));
			
			Query<?> updateMemberFolderStmt = session.createQuery("update MemberFolder set mbrTypeOid = :mbrTypeOid where mbrIdOid = :mbrIdOid ");
			updateMemberFolderStmt.setParameter(QUERY_PARAM_MBR_TYPE_OID , mbrTypeOid);
			updateMemberFolderStmt.setParameter(QUERY_PARAM_MBR_ID_OID   , mbrIdOid);
			updatedObjCount = updateMemberFolderStmt.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("updateMbrTypeOid >> %d [ MemberFolder ] records updated", updatedObjCount));
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Havuz hesap kodlarının listesini döner
	 * 
	 * @param mbrClassCode
	 * @param mbrTypeCode
	 * @return
	 */
	private static List<String> getPoolAccountList(String mbrClassCode, String mbrTypeCode, String mbrCusterCode ) {
		List<String> poolAccountList = new ArrayList<>();
		
		if (mbrClassCode.equals(ARACI_KURULUS)) {
			poolAccountList.add("32");
			poolAccountList.add("66");
			poolAccountList.add("67");

			if (mbrTypeCode.equals(ARACI_KURUM)) {
				poolAccountList.add("12");
				poolAccountList.add("56");
				poolAccountList.add("13");
				poolAccountList.add("19");
				poolAccountList.add("20");
				poolAccountList.add("22");
				poolAccountList.add("27");
				poolAccountList.add("29");
				poolAccountList.add("31");
				poolAccountList.add("35");
				poolAccountList.add("40");
				poolAccountList.add("65");
				
				if (mbrCusterCode.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {
					poolAccountList.add("59");
					poolAccountList.add("60");
					poolAccountList.add("61");
				}
			
			}
			else if (mbrTypeCode.equals(BANKA)) {
				poolAccountList.add("12");
				poolAccountList.add("56");
				poolAccountList.add("19");
				poolAccountList.add("20");
				poolAccountList.add("22");
				poolAccountList.add("27");
				poolAccountList.add("29");
				poolAccountList.add("31");
				poolAccountList.add("35");
				poolAccountList.add("40");
				poolAccountList.add("65");
				
				if (mbrCusterCode.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {
					poolAccountList.add("59");
					poolAccountList.add("60");
					poolAccountList.add("61");
				}
			}

			else if (mbrTypeCode.equals(PORTFOY_YONETIM_SIRKETI)) {
				poolAccountList.add("20");
				poolAccountList.add("27");
				poolAccountList.add("29");
			}

			else if (mbrTypeCode.equals(KATILIM_BANKASI)) {
				poolAccountList.add("27");
				poolAccountList.add("29");
				poolAccountList.add("31");

				if (mbrCusterCode.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {
					poolAccountList.add("59");
					poolAccountList.add("60");
					poolAccountList.add("61");
				}

			}
		}
		else if (mbrClassCode.equals(DIGER)) {
			
			if (mbrTypeCode.equals(TAKAS)) {
				poolAccountList.add("14");
				poolAccountList.add("15");
				poolAccountList.add("20");
				poolAccountList.add("21");
				poolAccountList.add("28");
				poolAccountList.add("29");
			}
			else if (mbrTypeCode.equals(TCMB)) {
				poolAccountList.add("29");
			}
		}
		else if (mbrClassCode.equals(IHRACCI)) {
			poolAccountList.add("17");
			poolAccountList.add("18");
			poolAccountList.add("23");
			poolAccountList.add("24");
		}
		else if (mbrClassCode.equals(MBR_CLASS_EKK) && mbrTypeCode.equals(LISANSLI_DEPO_ISLETMESI)) {
			poolAccountList.add("43");
		}	
		else if (mbrClassCode.equals(MBR_CLASS_EKK) && mbrTypeCode.equals(UPAK) && mbrCusterCode.contains(CUSTD_CLASS_ELUS_SAKLAMA)) {
			poolAccountList.add("59");
			poolAccountList.add("60");
			poolAccountList.add("61");
		}

		return poolAccountList;
	}
	
	/**
	 * İşlem Yapamaz durumundaki kullanıcıların alt durumlarını günceller 
	 * 
	 * @param mbrIdOid
	 * @throws KSPException
	 */
	private static void updateMbrUsersToDG(String mbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> deleteAccountQuery = session.createQuery("update MbrUser set opStatSubType = :opStat where mbrIdOid = :mbrIdOid and opStat = 'X'");
			deleteAccountQuery.setParameter(QUERY_PARAM_OP_STAT   , ISLEM_YAPAMAZ_DG);
			deleteAccountQuery.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			int updatedObjCount = deleteAccountQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("updateMbrUsersToDG >> %d [ MbrUser ] records updated", updatedObjCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * opStat için MbrUserFields in objid bilgisini döner
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static String getOpStatUserFieldObjid() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<MbrUserFields> query = session.createQuery("select usrFields from MbrUserFields usrFields where usrFields.keyCode = 'opStat' ");

			List<MbrUserFields> list = query.list();
			if(!list.isEmpty())
				return list.get(0).getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
	/**
	 * Karma transfer için üyeye izin verir
	 * 
	 * @param mbrId
	 * @throws KSPException
	 */
	private static void giveMixedTransAuth(String mbrId) throws KSPException {
		try {
			SP mixedTransSP = new SP();
			mixedTransSP.setServiceName(MksServiceEnum.KT80_GIVE_MIXED_TRANS_AUTH);
			mixedTransSP.put(PARAM_KEY_MBR_ID, mbrId);
			ServiceExecuter.execute(mixedTransSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "giveMixedTransAuth failed !!", e);
		}
	}
	
	/**
	 * Kullanıcı durumunu günceller
	 * 
	 * @param mbrIdOid
	 * @param senderUser
	 * @param opStat
	 * @param subOpStat
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrUserOpStat(String mbrIdOid, String senderUser, String opStat, String subOpStat) throws KSPException {
		try {
			MbrUser entUser = MemberUtil.getDefinedUser(senderUser);
			Session session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery("select mbrUser from MbrUser mbrUser where mbrUser.mbrIdOid=:mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			List<MbrUser> list = query.list();

			String oldValue;
			String newValue;
			for (MbrUser mbrUser : list) {
				oldValue = mbrUser.getOpStat();
				newValue = opStat;

				mbrUser.setOpStat(opStat);
				mbrUser.setOpStatSubType(subOpStat);
				EntityUtil.saveOrUpdateEntity(mbrUser);

				MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
				userUpEntry.setOpType(MemberConstants.OP_TYPE_UPDATE);
				userUpEntry.setOpStat(MemberConstants.OP_STAT_ON);
				userUpEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				userUpEntry.setMbrUserCodeOid(mbrUser.getObjid());
				userUpEntry.setEntMbrUserCode(entUser);
				userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
				userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				userUpEntry.setAppMbrUserCodeOid(entUser.getObjid());
				userUpEntry.setApprovalDate(new MKKDateTime(true).toDateString());
				userUpEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				userUpEntry.setMbrIdOid(mbrIdOid);
				EntityUtil.saveOrUpdateEntity(userUpEntry);

				String mbrUFOid = getOpStatUserFieldObjid();
				String objId = userUpEntry.getObjid();

				if (null == oldValue)
					oldValue = "";

				MbrUserUpdateLogs mbrUserUpdateLogs = new MbrUserUpdateLogs();
				mbrUserUpdateLogs.setMbrUserFieldsOid(mbrUFOid);// hangi fieldin oldugunu yaziyoruz. Field numaraları 1 den başlıyor.
				mbrUserUpdateLogs.setMbrUserUpdateEntriesOid(objId);
				mbrUserUpdateLogs.setNewValue(newValue);
				mbrUserUpdateLogs.setOldValue(oldValue);
				EntityUtil.saveOrUpdateEntity(mbrUserUpdateLogs);

				SP portalSp = new SP().setServiceName(MksServiceEnum.ACCESSCONTROL_MAKE_MBR_USER_NOTIF)
						.put(PARAM_KEY_MBR_USERCODE, mbrUser.getMbrUsercode()).put(PARAM_KEY_OPSTAT, mbrUser.getOpStat())
						.put(PARAM_KEY_OPSTAT_SUBTYPE, mbrUser.getOpStatSubType());
				ServiceExecuter.execute(portalSp);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Üyenin LEI bilgisini kontrol eder
	 * 
	 * @param mbrId
	 * @param lei
	 * @throws KSPException
	 */
	private static void checkLei(String mbrId, String lei) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String queryStr = "select mbr from Member as mbr  where mbr.lei = :lei  ";
			if (StringUtils.isNotBlank(mbrId))
				queryStr += "  and mbr.mbrId != :mbrId ";
			
			Query<?> queryLei = session.createQuery(queryStr);
			queryLei.setParameter(QUERY_PARAM_LEI, lei);
			if (StringUtils.isNotBlank(mbrId))
				queryLei.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			
			if (!queryLei.list().isEmpty())
				throw new KSPException(ErrorConstants.TM14_errorCode, "Girilen LEI kodu başka bir kayıtta bulunmaktadır.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Mevitas raporları ile ilgili işlemleri yapar
	 * 
	 * @param memberInfo
	 * @param spIn
	 * @throws KSPException
	 */
	private static void processMevitasReportsForClosedMember(Member memberInfo, SP spIn) throws KSPException {
		try {
			int deletedRecordCount;
			Session session = HibernateUtil.getSession();

			// İlgili üyeye periyodik gönderimi yapılan Mevitas raporlarının sonlandırılması yapılacaktır.
			StringBuilder deleteReportRequestQueryBuilder = new StringBuilder();
			deleteReportRequestQueryBuilder.append("UPDATE MEVITAS_REPORT_REQUESTS");
			deleteReportRequestQueryBuilder.append("   SET RECORD_STATUS = 'D'");
			deleteReportRequestQueryBuilder.append(" WHERE RECORD_STATUS = 'A' ");
			deleteReportRequestQueryBuilder.append("   AND REQUEST_TYPE  = 'P' ");
			deleteReportRequestQueryBuilder.append("   AND MBR_ID_OID = :memberIdOid");

			NativeQuery<?> deleteReportRequestQuery = session.createSQLQuery(deleteReportRequestQueryBuilder.toString());
			deleteReportRequestQuery.setParameter("memberIdOid", memberInfo.getObjid());
			deletedRecordCount = deleteReportRequestQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "[ " + memberInfo.getMbrId() + " ] icin silinen MEVITAS_REPORT_REQUESTS kayıt sayısı : " + deletedRecordCount);

			// MV24 Periyodik Rapor ekranından üye kaydının silinmesini
			StringBuilder deletePeriodicalReportsQueryBuilder = new StringBuilder();
			deletePeriodicalReportsQueryBuilder.append("UPDATE PERIODICAL_REPORTS");
			deletePeriodicalReportsQueryBuilder.append("   SET RECORD_STATUS = 'D'");
			deletePeriodicalReportsQueryBuilder.append(" WHERE RECORD_STATUS = 'A' ");
			deletePeriodicalReportsQueryBuilder.append("   AND MBR_CODE_OID = :memberIdOid");

			NativeQuery<?> deletePeriodicalReportRequestQuery = session.createSQLQuery(deletePeriodicalReportsQueryBuilder.toString());
			deletePeriodicalReportRequestQuery.setParameter("memberIdOid", memberInfo.getObjid());
			deletedRecordCount = deletePeriodicalReportRequestQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "[ " + memberInfo.getMbrId() + " ] icin silinen PERIODICAL_REPORTS kayıt sayısı : " + deletedRecordCount);

			// Bu işlemlere ilişkin raporlama@mkk.com.tr mail grubuna MKK-Bildirim ile bilgi gönderilmesini
			SP notifSP = new SP(spIn);
			notifSP.put(PARAM_KEY_MBR_ID, memberInfo.getMbrId());
			notifSP.put(PARAM_KEY_MBR_ID_OID, memberInfo.getObjid());
			notifSP.put(PARAM_KEY_MBR_DESC, memberInfo.getTitle());
			notifSP.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			notifSP.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_TU12_CANCEL_MBR_PERIODICAL_NOTIF);
			notifSP.put(PARAM_KEY_ORDER_INDEX, "1");
			notifSP.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			notifSP.remove(PARAM_KEY_MSG_FUNCTION_OID);
			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(notifSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	// ------------------------------------------------------------------------------ SETTER METHODS -----------------------------------------------------------------------------------
	/**
	 * MbrMicDef ile ilgili işlemleri onaylar
	 * 
	 * @param mbrEntry
	 * @param member
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrMicDefForApprove(MemberEntry mbrEntry, Member member) throws KSPException {

		try {
			Session session  = HibernateUtil.getSession();
			
			String classCode = mbrEntry.getMemberClass().getMbrClassCode(); // üye türü
			String typeCode  = mbrEntry.getMemberType().getMbrTypeCode();   // üye tipi
			
			MbrMicDefEntry mMicDefEntry;
			HashMap<String, MbrMicDefEntry> mapMic = new HashMap<>();
			
			Iterator<MbrMicDefEntry> entryIterator = mbrEntry.getMbrMicDefEntry().iterator();
			while (entryIterator.hasNext()) {
				mMicDefEntry = entryIterator.next();
				
				if (!MemberConstants.OPTYPE_SILME.equals(mMicDefEntry.getOpType())) {
					if (mapMic.containsKey(mMicDefEntry.getMicOid()))
						throw new KSPException(U035_errorCode, "Sistemde MIC kodu bazında üye koduna ait yalnızca bir kayıt bulunabilir.");
					else
						mapMic.put(mMicDefEntry.getMicOid(), mMicDefEntry);

					if (typeCode.equals(TAKAS))
						MemberUtil.validateMbrMicDef(mbrEntry.getMbrId(), mMicDefEntry.getMicOid(), "", "");

					Mic mic = session.get(Mic.class, mMicDefEntry.getMicOid());
					if (classCode.equals(ARACI_KURULUS) && typeCode.equals(ARACI_KURUM) 
							&& !mMicDefEntry.getTradeAuth().equals("Y") && mbrEntry.getMemberStatus().getMbrStatusCode().equals(MEMBER_STATUS_ACTIVE)
						        && mic.getMic().equals(KSPConstants.MICS_XIST))
							throw new KSPException(U047_errorCode, "Aracı kurumların en az bir MIC'de 'Alım Satım Aracılık' yetkisi olmalıdır.");
				}
				else
					mapMic.put(mMicDefEntry.getObjid(), mMicDefEntry);
			}
			
			MbrMicDef mbrMicDef;
			Collection<MbrMicDefEntry> mapMicList = mapMic.values();
			Iterator<MbrMicDefEntry> itMml = mapMicList.iterator();
			while (itMml.hasNext()) {
				mMicDefEntry = itMml.next();
				
				String micOid = mMicDefEntry.getMicOid();
				String borsaMemberCode = mMicDefEntry.getChMbrCode();
				String takasMemberCode = mMicDefEntry.getExchMbrCode();
				if (!MemberConstants.OPTYPE_SILME.equals(mMicDefEntry.getOpType())) {
					if ("".equals(takasMemberCode) || "".equals(borsaMemberCode))
						throw new KSPException(U033_errorCode, "Takas ve borsa kodu alanları boş olmamalıdır.");
					
					MemberUtil.validateMbrMicDef(mbrEntry.getMbrId(), micOid, borsaMemberCode, takasMemberCode);
				}
				
				if (null == mMicDefEntry.getUpdatingMbrMicDef())
					mbrMicDef = new MbrMicDef();
				else
					mbrMicDef = mMicDefEntry.getUpdatingMbrMicDef();
				
				if (MemberConstants.OPTYPE_SILME.equals(mMicDefEntry.getOpType())) {
					mbrMicDef.setRecordStatus(STATUS_DELETED);
				}
				else {
					mbrMicDef.setMember(member);
					mbrMicDef.setMicOid(micOid);
					mbrMicDef.setBanStat(mMicDefEntry.getBanStat());
					mbrMicDef.setTradeAuth(mMicDefEntry.getTradeAuth());
					mbrMicDef.setOtcTradeAuth(mMicDefEntry.getOtcTradeAuth());
					mbrMicDef.setPublicOfferingAuth(mMicDefEntry.getPublicOfferingAuth());
					mbrMicDef.setMarginTradingPerm(mMicDefEntry.getMarginTradingPerm());
					mbrMicDef.setPortfolioMngAuth(mMicDefEntry.getPortfolioMngAuth());
					mbrMicDef.setRepoRvrepoAuth(mMicDefEntry.getRepoRvrepoAuth());
					mbrMicDef.setFutureOptVOBASAuth(mMicDefEntry.getFutureOptVOBASAuth());
					mbrMicDef.setFutureOptIABAuth(mMicDefEntry.getFutureOptIABAuth());
					mbrMicDef.setYatirimDanismanligiYetkisi(mMicDefEntry.getYatirimDanismanligiYetkisi());
					mbrMicDef.setLeveragedTradeAuth(mMicDefEntry.getLeveragedTradeAuth());
					mbrMicDef.setChMbrCode(borsaMemberCode);
					mbrMicDef.setExchMbrCode(takasMemberCode);
					mbrMicDef.setEcCustAuth(mMicDefEntry.getEcCustAuth());
					mbrMicDef.setRecordStatus(STATUS_ACTIVE);
				}
				
				EntityUtil.saveOrUpdateEntity(mbrMicDef);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * MbrNote ile ilgili işlemleri onaylar
	 * 
	 * @param mbrEntry
	 * @param member
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrNoteForApprove(MemberEntry mbrEntry, Member member) throws KSPException {
		try {
			MbrNote mNote;
			MbrNoteEntry mNoteEntry;
			
			Iterator<MbrNoteEntry> noteIterator = mbrEntry.getMbrNoteEntry().iterator();
			
			while (noteIterator.hasNext()) {
				mNoteEntry = noteIterator.next();
				if (null == mNoteEntry.getUpdatingMbrNote())
					mNote = new MbrNote();
				else
					mNote = mNoteEntry.getUpdatingMbrNote();

				if (MemberConstants.OPTYPE_SILME.equals(mNoteEntry.getOpType())) {
					mNote.setRecordStatus(KSPConstants.STATUS_DELETED);
				}
				else {
					mNote.setMember(member);
					mNote.setNoteDate(mNoteEntry.getNoteDate());
					mNote.setNoteText(mNoteEntry.getNoteText());
					mNote.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				}
				
				EntityUtil.saveOrUpdateEntity(mNote);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * MbrBankDetails ile ilgili işlemleri onaylar
	 * 
	 * @param mbrEntry
	 * @param member
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrBankDetailForApprove(MemberEntry mbrEntry, Member member) throws KSPException {
		try {
			Bank bank;
			String account;
			String eftCode;
			String branchCode;
			BankBranch branch;
			MbrBankDetails mbrBankDetail;
			MbrBankDetailEntry mBankDetEntry;
			
			Iterator<MbrBankDetailEntry> entryIterator = mbrEntry.getMbrBankDetailEntry().iterator();
			
			while (entryIterator.hasNext()) {
				mBankDetEntry = entryIterator.next();
				
				if (null == mBankDetEntry.getUpdatingMbrBankDetail())
					mbrBankDetail = new MbrBankDetails();
				else
					mbrBankDetail = mBankDetEntry.getUpdatingMbrBankDetail();
				
				if (MemberConstants.OPTYPE_SILME.equals(mBankDetEntry.getOpType())) {
					mbrBankDetail.setRecordStatus(KSPConstants.STATUS_DELETED);
				}
				else {
					eftCode    = null != mBankDetEntry.getEftCodeOid()    ? mBankDetEntry.getEftCodeOid().getBankCode() : "";
					branchCode = null != mBankDetEntry.getBranchCodeOid() ? mBankDetEntry.getBranchCodeOid().getBranchCode() : "";
					bank       = MemberUtil.getBankByCode(eftCode);
					branch     = MemberUtil.getBankBranchByCode(eftCode, branchCode);
					account    = mBankDetEntry.getBankAccNo();
					
					if (!MemberConstants.OPTYPE_SILME.equals(mBankDetEntry.getOpType())) {
						if (bank == null)
							throw new KSPException(TM353_errorCode, "Banka EFT Kodu tanımlı olmalıdır.", new String[] { eftCode });

						if (branch == null)
							throw new KSPException(TM354_errorCode, "Banka Şube kodu, Banka EFT Koduna ait olmalıdır.");

						if (account == null || account.equals(""))
							throw new KSPException(TM355_errorCode, "Banka Hesap Numarası sıfırdan büyük olmalıdır.");
					}
					
					mbrBankDetail.setMember(member);
					mbrBankDetail.setEftBank(bank);
					mbrBankDetail.setBranch(branch);
					mbrBankDetail.setBankAccNo(account);
					mbrBankDetail.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				}
				
				EntityUtil.saveOrUpdateEntity(mbrBankDetail);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * CertifiedMember ile ilgili işlemleri onaylar
	 * 
	 * @param mbrEntry
	 * @param member
	 * @param messageOid
	 * @param fromUpdate
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setCertMbrForApprove(MemberEntry mbrEntry, Member member, String messageOid, boolean fromUpdate) throws KSPException {

		try {
			int i = 0;
			String certMbrId;
			SP notifSP = new SP();
			Member certifiedMember;
			CertifiedMember cMember;
			CertifiedMemberEntry cMbrEntry;
			
			Iterator<CertifiedMemberEntry> entryIterator = mbrEntry.getCertifiedMemberEntry().iterator();
			
			SP notif = new SP();
			notif.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_UPDATE_FTYB_MEMBER_APPROVE));
			notif.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_UPDATE_FTYB_MEMBER_APPROVE);
			notif.put(PARAM_KEY_TYPE, KSPConstants.UYE);
			notif.put(PARAM_KEY_ERROR_CODE, _0000_errorCode);
			notif.put(PARAM_KEY_ORDER_INDEX, "1");
			notif.put(PARAM_KEY_MESSAGE_OID, messageOid);
			notifSP.putAll(notif);
			notif.put(PARAM_KEY_MEMBER_CODE, member.getMbrId());
			
			boolean bildirim = false;
			while (entryIterator.hasNext()) {
				cMbrEntry = entryIterator.next();
				notif.put(PARAM_KEY_LIST, i, PARAM_KEY_MEMBER_CODE, member.getMbrId());
				notifSP.put("MEMBER_CODE_IHRC", member.getMbrId());
				notifSP.put("MEMBER_TITLE_IHRC", member.getTitle());
				
				certMbrId = null != cMbrEntry.getCertifiedMember() ? cMbrEntry.getCertifiedMember().getMbrId() : cMbrEntry.getUpdatingCertMbr().getCertifiedMember().getMbrId();
				
				certifiedMember = MemberUtil.getMember(certMbrId);
				if (!StringUtils.equals(IHRACCI, mbrEntry.getMemberClass().getMbrClassCode()))
					throw new KSPException(U070_errorCode, "Fiziki teslim yetki belgesi veren üye türü ihraççı olmalıdır");
				
				if (null == cMbrEntry.getUpdatingCertMbr())
					cMember = new CertifiedMember();
				else
					cMember = cMbrEntry.getUpdatingCertMbr();
				
				notif.put(PARAM_KEY_LIST, i, "MEMBER_CODE1", null != certifiedMember ? certifiedMember.getMbrId() : "");
				notif.put(PARAM_KEY_LIST, i, PARAM_KEY_MEMBER_TITLE, null != certifiedMember ? certifiedMember.getTitle() : "");
				notifSP.put(PARAM_KEY_MEMBER, null != certifiedMember ? certifiedMember.getMbrId() : "");
				notifSP.put(PARAM_KEY_TITLE, null != certifiedMember ? certifiedMember.getTitle() : "");
				
				if (null == cMbrEntry.getUpdatingCertMbr()) {
					cMember.setMember(member);
					cMember.setCertifiedMember(certifiedMember);
					cMember.setRecordStatus(STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(cMember);
					
					notif.put(PARAM_KEY_LIST, i, "FTYB1", MemberConstants.PROCESS_NEW_ENTRY);
					notifSP.put("FTYB1", MemberConstants.PROCESS_NEW_ENTRY);
					bildirim = true;
				}
				else {
					if (StringUtils.equals(MemberConstants.OPTYPE_SILME, cMbrEntry.getOpType())) {
						cMember.setRecordStatus(STATUS_DELETED);
						notif.put(PARAM_KEY_LIST, i, "FTYB2", MemberConstants.PROCESS_DELETE);
						notifSP.put("FTYB2", MemberConstants.PROCESS_DELETE);
						bildirim = true;
					}
					else {
						cMember.setMember(member);
						cMember.setCertifiedMember(certifiedMember);
						cMember.setRecordStatus(STATUS_ACTIVE);
						notif.put(PARAM_KEY_LIST, i, "FTYB3", MemberConstants.PROCESS_UPDATE);
						notifSP.put("FTYB3", MemberConstants.PROCESS_UPDATE);
					}
					
					EntityUtil.saveOrUpdateEntity(cMember);
				}
				
				if (bildirim && fromUpdate) {
					notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(notifSP);
				}
				
				i++;
			}
			
			if (bildirim && fromUpdate) {
				notif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(notif);

				notif.remove(PARAM_KEY_MSG_FUNCTION_OID);
				notif.remove(PARAM_KEY_PURPOSE);

				notif.put(PARAM_KEY_MSG_FUNCTION_OID, MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_UPDATE_FTYB_MEMBER_APPROVE_MKK));
				notif.put(PARAM_KEY_PURPOSE, MemberConstants.MSG_PURPOSE_UPDATE_FTYB_MEMBER_APPROVE_MKK);
				notif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.execute(notif);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * MbrIssueClass ile ilgili işlemleri onaylar 
	 * 
	 * @param mbrEntry
	 * @param member
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrIssueClassForApprove(MemberEntry mbrEntry, Member member) throws KSPException {
		try {
			MbrIssueClass mbrIssueClass;
			MbrIssueClassEntry mbrIssueClassEntry;
			
			Iterator<MbrIssueClassEntry> entryIterator = mbrEntry.getMbrIssueClassEntry().iterator();

			while (entryIterator.hasNext()) {
				mbrIssueClassEntry = entryIterator.next();
				
				if (null == mbrIssueClassEntry.getUpdatingMbrIssueClass())
					mbrIssueClass = new MbrIssueClass();
				else
					mbrIssueClass = mbrIssueClassEntry.getUpdatingMbrIssueClass();

				mbrIssueClass.setMember(member);
				mbrIssueClass.setBorsaYatirimFonu(mbrIssueClassEntry.getBorsaYatirimFonu());
				mbrIssueClass.setYatirimFonu(mbrIssueClassEntry.getYatirimFonu());
				mbrIssueClass.setHisseSenedi(mbrIssueClassEntry.getHisseSenedi());
				mbrIssueClass.setDibs(mbrIssueClassEntry.getDibs());
				mbrIssueClass.setDba(mbrIssueClassEntry.getDba());
				mbrIssueClass.setVarant(mbrIssueClassEntry.getVarant());
				mbrIssueClass.setVdk(mbrIssueClassEntry.getVdk());
				mbrIssueClass.setOzelSektorBorclanmaAraci(mbrIssueClassEntry.getOzelSektorBorclanmaAraci());
				mbrIssueClass.setTest(mbrIssueClassEntry.getTest());
				mbrIssueClass.setDiger(mbrIssueClassEntry.getDiger());
				mbrIssueClass.setElus(mbrIssueClassEntry.getElus());
				mbrIssueClass.setYyf(mbrIssueClassEntry.getYyf());
				
				if (MemberConstants.OPTYPE_SILME.equals(mbrIssueClassEntry.getOpStat()))
					mbrIssueClass.setRecordStatus(STATUS_DELETED);
				else
					mbrIssueClass.setRecordStatus(STATUS_ACTIVE);
				
				EntityUtil.saveOrUpdateEntity(mbrIssueClass);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static String getNewMemberId(String oldMbrId) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<MbrCodeUpdate> queryCodeUpdate = session.createQuery("select mcu from MbrCodeUpdate mcu where mcu.opStat = 'ON' and mcu.oldMbrId = :oldMbrId order by mcu.updateDate desc");
			queryCodeUpdate.setParameter("oldMbrId", oldMbrId);
			List<MbrCodeUpdate> list = queryCodeUpdate.list();
			if (!list.isEmpty())
				return list.get(0).getNewMbrId();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}
	
	private static void deleteAccounts(String mbrID, List<String> poolAccountList, boolean isDeleteAccount) throws KSPException {
		try {
			Date now = new MKKDateTime().getDateTime();
			String entityName    = "AccsInMbr";
			String selectedObjid = "aim.objid";
			if(isDeleteAccount) {
				entityName    = "Account";
				selectedObjid = "aim.account.objid";
			}
			
			// Delete Account
			StringBuilder deleteAccountQueryBuilder = new StringBuilder();
			deleteAccountQueryBuilder.append("update ");
			deleteAccountQueryBuilder.append(entityName);
			deleteAccountQueryBuilder.append("   set recordStatus = 'D', closingDate = :closingDate, closingTime = :closingTime ");
			deleteAccountQueryBuilder.append(" where objid in (select " + selectedObjid + " from AccsInMbr aim                  ");
			deleteAccountQueryBuilder.append("                  where aim.memberByMbrIdOid.mbrId = :mbrId                       ");
			deleteAccountQueryBuilder.append("                    and aim.account.accountClass.accClass in (:accClassList) )    ");
			
			Session session = HibernateUtil.getSession();
			
			Query<?> deleteAccountQuery = session.createQuery(deleteAccountQueryBuilder.toString());
			deleteAccountQuery.setParameter(QUERY_PARAM_CLOSING_DATE      , MKKDateTimeUtil.formatAsMKKDate(now));
			deleteAccountQuery.setParameter(QUERY_PARAM_CLOSING_TIME      , now);
			deleteAccountQuery.setParameter(QUERY_PARAM_MBR_ID            , mbrID);
			deleteAccountQuery.setParameterList(QUERY_PARAM_ACC_CLASS_LIST, poolAccountList);

			int deletedObjCount = deleteAccountQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("deleteAccounts >> %d [ %s ] records updated", deletedObjCount, entityName));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}