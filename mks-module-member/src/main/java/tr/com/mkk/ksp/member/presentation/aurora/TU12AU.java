package tr.com.mkk.ksp.member.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.TempAddress;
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
import tr.com.mkk.ksp.core.cache.ServiceCacheOperations;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.CertifiedMember;
import tr.com.mkk.ksp.member.orm.CertifiedMemberEntry;
import tr.com.mkk.ksp.member.orm.FinanceCode;
import tr.com.mkk.ksp.member.orm.MbrBankDetailEntry;
import tr.com.mkk.ksp.member.orm.MbrBankDetails;
import tr.com.mkk.ksp.member.orm.MbrBicCode;
import tr.com.mkk.ksp.member.orm.MbrBicCodeEntry;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.MbrIssueClassEntry;
import tr.com.mkk.ksp.member.orm.MbrMicDef;
import tr.com.mkk.ksp.member.orm.MbrMicDefEntry;
import tr.com.mkk.ksp.member.orm.MbrNote;
import tr.com.mkk.ksp.member.orm.MbrNoteEntry;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberEntry;
import tr.com.mkk.ksp.member.orm.MemberStatusDesc;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;

/**
 * 
 * @author memek
 * @ex-author mdemir ,otortop
 *
 */
public class TU12AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	private static final String PARAM_KEY_YT14_EKRANINAYONLEN = "YT14_EKRANINAYONLEN";
	
	/**
	 * <b>Servis adi: </b>ACCOUNT_TU12_PROCESS_MBR_ENTRY_APPROVE <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_PROCESS_MBR_ENTRY_APPROVE)
	public static CSBag processMbrEntryApprove(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spApprove = new SP();
		String purpose = "";

		try {
			if (MemberConstants.OP_TYPE_ENTRY.equals(inBag.get(PARAM_KEY_PROCESS_TYPE).toString()))
				purpose = MemberConstants.MSG_PURPOSE_NEW_MEMBER_APPROVE;
			else if (MemberConstants.OP_TYPE_UPDATE.equals(inBag.get(PARAM_KEY_PROCESS_TYPE).toString()))
				purpose = MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_APPROVE;
			else if (MemberConstants.OP_TYPE_DELETE.equals(inBag.get(PARAM_KEY_PROCESS_TYPE).toString()))
				purpose = MemberConstants.MSG_PURPOSE_DELETE_MEMBER_APPROVE;

			// Kullanıcının yetkisi var mı kontrolü.
			SP spMessage = createMessage(inBag, KSPConstants.UYE, purpose);

			String userCode = spMessage.getAsString(PARAM_KEY_SENDER);
			String sdrUserOid = MemberUtil.getDefinedUserSP(userCode).getAsString(PARAM_KEY_USER_OID);
			spApprove.putAll(spMessage);
			spApprove.put(PARAM_KEY_SDR_USER_OID, sdrUserOid);

			if (!"".equals(purpose)) {
				if (MemberConstants.MSG_PURPOSE_NEW_MEMBER_APPROVE.equals(purpose))
					spApprove.setServiceName(MksServiceEnum.ACCOUNT_NEW_MEMBER_APPROVE);
				else if (MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_APPROVE.equals(purpose))
					spApprove.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MEMBER_APPROVE);
				else if (MemberConstants.MSG_PURPOSE_DELETE_MEMBER_APPROVE.equals(purpose))
					spApprove.setServiceName(MksServiceEnum.ACCOUNT_DELETE_MEMBER_APPROVE);
			}

			int index = 0;
			boolean isCheckedAny = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_MBR_ENTRY_LIST); i++) {
				if (inBag.get(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CHK).toBoolean()) {
					spApprove.put(PARAM_KEY_MBR_ENTRY_LIST, index, PARAM_KEY_OBJID, inBag.get(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID).toString());
					index++;
					isCheckedAny = true;
				}
			}

			outBag.put(PARAM_KEY_HAS_INFO_MSG, "0");

			if (isCheckedAny) {
				SP resSP = ServiceExecuter.executeInNewTx(spApprove);
				String infoMsg = resSP.existsKey(PARAM_KEY_HAS_INFO_MSG) ? resSP.getAsString(PARAM_KEY_INFO_MSG) : "";
				if ((MemberConstants.MSG_PURPOSE_NEW_MEMBER_APPROVE.equals(purpose) || MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_APPROVE.equals(purpose))
				        && resSP.existsKey(PARAM_KEY_HAS_INFO_MSG))
					outBag.put(PARAM_KEY_HAS_INFO_MSG, resSP.getAsString(PARAM_KEY_HAS_INFO_MSG));

				outBag.put(PARAM_KEY_YT14_EKRANINAYONLEN, resSP.existsKey(PARAM_KEY_YT14_EKRANINAYONLEN) ? resSP.getAsString(PARAM_KEY_YT14_EKRANINAYONLEN) : "0");
				outBag.put(PARAM_KEY_INFO_MSG, infoMsg);
				
				createSuccessScreenMessage(outBag, spMessage.getAsString(PARAM_KEY_MESSAGE_ID));

				// Bildirim sistemi üye değişikliklerini alsın diye cache reset çağrılır
				if (MemberConstants.MSG_PURPOSE_DELETE_MEMBER_APPROVE.equals(purpose))
					CacheUtil.refreshCacheWithClear(Member.class, spMessage.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				else
					CacheUtil.refreshCache(Member.class);
				
				// Refresh ACCOUNT_GET_MEMBER service cache
				ServiceCacheOperations.invalidateServiceCache(MksServiceEnum.ACCOUNT_GET_MEMBER.toString());
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TU12_PROCESS_MBR_ENTRY_CANCEL <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_PROCESS_MBR_ENTRY_CANCEL)
	public static CSBag processMbrEntryCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String purpose = MemberConstants.MSG_PURPOSE_CANCEL_MEMBER_ENTRY;

			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.UYE, purpose);

			// Kullanıcının yetkisi var mı kontrolü.
			String userCode = spIn.getAsString(PARAM_KEY_SENDER);

			boolean isCheckedAny = false;
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_MEMBER_ENTRY);

			String sdrUserOid = MemberUtil.getDefinedUserSP(userCode).getAsString(PARAM_KEY_USER_OID);
			spIn.put(PARAM_KEY_SDR_USER_OID, sdrUserOid);

			int index = 0;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_MBR_ENTRY_LIST); i++) {
				if (inBag.get(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CHK).toBoolean()) {
					isCheckedAny = true;
					spIn.put(PARAM_KEY_MBR_ENTRY_LIST, index, PARAM_KEY_OBJID, inBag.get(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID).toString());
					index++;
				}
			}

			if (isCheckedAny) {
				ServiceExecuter.execute(spIn);
				createSuccessScreenMessage(outBag, spIn.getAsString(PARAM_KEY_MESSAGE_ID));
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MemberEntries tablosundaki üye giriş tanımlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_ENTRIES)
	public static CSBag getMemberEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			
			String msgFuncOid = "";
			if (MemberConstants.OP_TYPE_ENTRY.equals(inBag.get(PARAM_KEY_PROCESS_TYPE).toString()))
				msgFuncOid = MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_NEW_MEMBER_ENTRY);
			else if (MemberConstants.OP_TYPE_UPDATE.equals(inBag.get(PARAM_KEY_PROCESS_TYPE).toString()))
				msgFuncOid = MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_ENTRY);
			else if (MemberConstants.OP_TYPE_DELETE.equals(inBag.get(PARAM_KEY_PROCESS_TYPE).toString()))
				msgFuncOid = MemberUtil.getMessageFunctionOid(MemberConstants.MSG_PURPOSE_DELETE_MEMBER_ENTRY);

			Session session = HibernateUtil.getSession();
			
			List<MemberEntry> list = getMemberEntryList(mbrId, msgFuncOid);
			
			MemberEntry mbrEntry;
			String eMbrId = "";
			String eMbrClassCode = "";
			String eMbrClassDesc = "";
			String eMbrTypeCode = "";
			String eMbrTypeDesc = "";
			String eMbrOpStat = "";
			String eSectorCode = "";
			String eSectorDesc = "";
			String eSubSectorCode = "";
			String eSubSectorDesc = "";
			String eOpMbrId = "";
			String eTitle = "";
			String eAloMkkCode = "";
			String eBankBrachCode = "";
			String eBankBrachName = "";
			String eBankCode = "";
			String eBankName = "";
			String eEmktBankBrachCode = "";
			String eEmktBankBrachName = "";
			String eCountryCodeOid = "";
			String eForeignFlg = "";
			String eCustdClass = "";
			String eBAccOpAuth = "";
			String ePortMngCustCustdAuth = "";
			String eYabSakHiz = "";
			String eDvpCapable = "";
			String eCancelComment = "";
			String eIvrCode = "";
			String eHasCmtmnt = "";
			String eMersisCode = "";
			String eFaxCmtmnt = "";
			String eFaxNo1 = "";
			String eFaxNo2 = "";
			String eFaxNo3 = "";
			String eDibsTransfer = "";
			String eUserEntry = "";
			String eOstVersion;
			String eProcessType;
			String eProcessTypeStr = "";
			String eMbrStatusCode = "";
			String eMbrStatusDesc = "";
			String eMbrStatusCodeDesc = "";
			String mMbrStatusCodeDesc = "";
			String eGkDate = "";
			String eMenDate = "";
			String eMt535 = "";
			String eMkkRegDate = "";
			String eYkkDate = "";
			String eMbrCancelDate = "";
			String eMkkExitDate = "";
			String eYkkNo = "";
			String eGtbDate = "";
			String eGtbNo = "";
			String eOutgoingDate = "";
			String eOutgoingNo = "";
			String eTaxNo = "";
			String eTaxOffice = "";
			String ePortal = "";
			String eMbrShipFee = "";
			String eMbrShipFeeDate = "";
			for (int i = 0; i < list.size(); i++) {
				mbrEntry = list.get(i);

				eMbrId = mbrEntry.getMbrId();
				eProcessType = MemberUtil.getMessageFunctionCode(mbrEntry.getMsgFunctionOid());
				if (MemberConstants.MSG_PURPOSE_NEW_MEMBER_ENTRY.equals(eProcessType))
					eProcessTypeStr = MemberConstants.OP_TYPE_ENTRY;
				else if (MemberConstants.MSG_PURPOSE_UPDATE_MEMBER_ENTRY.equals(eProcessType))
					eProcessTypeStr = MemberConstants.OP_TYPE_UPDATE;
				else if (MemberConstants.MSG_PURPOSE_DELETE_MEMBER_ENTRY.equals(eProcessType))
					eProcessTypeStr = MemberConstants.OP_TYPE_DELETE;

				eMbrClassCode  = mbrEntry.getMemberClass().getMbrClassCode();
				eMbrClassDesc  = mbrEntry.getMemberClass().getMbrClassDesc();
				eMbrTypeCode   = mbrEntry.getMemberType().getMbrTypeCode();
				eMbrTypeDesc   = mbrEntry.getMemberType().getMbrTypeDesc();
				eMbrOpStat     = Tools.defaultEmptyIfNull(mbrEntry.getMbrOpStat());
				eSectorCode    = mbrEntry.getSector().getSectorCode();
				eSectorDesc    = mbrEntry.getSector().getSectorDesc();
				eSubSectorCode = Short.toString(mbrEntry.getSubSector().getSubSectorCode());
				eSubSectorDesc = mbrEntry.getSubSector().getSubSectorDesc();

				eOpMbrId = null != mbrEntry.getOpMbrIdOid() ? session.get(Member.class, mbrEntry.getOpMbrIdOid()).getMbrId() : "";

				eTitle      = mbrEntry.getTitle();
				eAloMkkCode = Tools.defaultEmptyIfNull(mbrEntry.getAloMkkKodu());

				eBankBrachCode        = null != mbrEntry.getMkkBankBrach()  ? mbrEntry.getMkkBankBrach().getBranchCode() : "";
				eBankBrachName        = null != mbrEntry.getMkkBankBrach()  ? mbrEntry.getMkkBankBrach().getBranchName() : "";
				eBankCode             = null != mbrEntry.getEmktBank()      ? mbrEntry.getEmktBank().getBankCode() : "";
				eBankName             = null != mbrEntry.getEmktBank()      ? mbrEntry.getEmktBank().getBankName() : "";
				eEmktBankBrachCode    = null != mbrEntry.getEmktBankBrach() ? mbrEntry.getEmktBankBrach().getBranchCode() : "";
				eEmktBankBrachName    = null != mbrEntry.getEmktBankBrach() ? mbrEntry.getEmktBankBrach().getBranchName() : "";

				eCountryCodeOid       = mbrEntry.getCountryCodeOid();
				eForeignFlg           = mbrEntry.getForeignFlg();
				ePortMngCustCustdAuth = Tools.defaultEmptyIfNull(mbrEntry.getPortMngCustCustdAuth());
				eYabSakHiz            = Tools.defaultEmptyIfNull(mbrEntry.getYabanciSaklamaHizmeti());
				eDvpCapable           = Tools.defaultEmptyIfNull(mbrEntry.getDvpCapable());
				eCancelComment        = Tools.defaultEmptyIfNull(mbrEntry.getCancelComment());
				eIvrCode              = Tools.defaultEmptyIfNull(mbrEntry.getIvrCode());
				eMersisCode           = Tools.defaultEmptyIfNull(mbrEntry.getMersisCode());
				eHasCmtmnt            = mbrEntry.getHasCommitment();
				eFaxCmtmnt            = Tools.defaultEmptyIfNull(mbrEntry.getHasFaxCommitment());
				eFaxNo1               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo1());
				eFaxNo2               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo2());
				eFaxNo3               = Tools.defaultEmptyIfNull(mbrEntry.getFaxNo3());
				eDibsTransfer         = Integer.toString(mbrEntry.getDibsTransfer());
				eUserEntry            = Tools.defaultEmptyIfNull(mbrEntry.getMbrUserEntry());
				eOstVersion           = Integer.toString(mbrEntry.getOstVersion());
				eTaxNo                = Tools.defaultEmptyIfNull(mbrEntry.getTaxNo());	
				eTaxOffice            = Tools.defaultEmptyIfNull(mbrEntry.getTaxoffice());
				eMt535                = mbrEntry.getMt535();
				eMbrStatusCode        = null != mbrEntry.getMemberStatus() ? mbrEntry.getMemberStatus().getMbrStatusCode() : "";
				eMbrStatusCodeDesc    = null != mbrEntry.getMemberStatus() ? mbrEntry.getMemberStatus().getMbrStatusDesc() : "";
				eMbrStatusDesc        = null != mbrEntry.getMemberStatusDesc() ? mbrEntry.getMemberStatusDesc().getObjid() : "";
				eCustdClass           = null != mbrEntry.getCustdClass() ? getCustdClass(mbrEntry.getCustdClass()) : "";
				ePortal               = null != mbrEntry.getPortal()  ? mbrEntry.getPortal() : "";
				eGkDate               = null != mbrEntry.getGkDate()  ? new MKKDateTime(mbrEntry.getGkDate()).toString() : "";
				eMenDate              = null != mbrEntry.getMenDate() ? new MKKDateTime(mbrEntry.getMenDate()).toString() : "";
				eMkkRegDate           = null != mbrEntry.getMkkRegDate() ? new MKKDateTime(mbrEntry.getMkkRegDate()).toString() : "";
				eMbrCancelDate        = null != mbrEntry.getMbrCancelDate() ? new MKKDateTime(mbrEntry.getMbrCancelDate()).toString() : "";
				eMkkExitDate          = null != mbrEntry.getMkkExitDate() ? new MKKDateTime(mbrEntry.getMkkExitDate()).toString() : "";
				eYkkDate              = null != mbrEntry.getYkkDate() ? new MKKDateTime(mbrEntry.getYkkDate()).toString() : "";
				eYkkNo                = null != mbrEntry.getYkkNo() ? mbrEntry.getYkkNo() : "";
				eGtbDate              = null != mbrEntry.getGtbDate() ? new MKKDateTime(mbrEntry.getGtbDate()).toString() : "";
				eGtbNo                = null != mbrEntry.getGtbNo() ? mbrEntry.getGtbNo() : "";
				eOutgoingDate         = null != mbrEntry.getOutgoingDate() ? new MKKDateTime(mbrEntry.getOutgoingDate()).toString() : "";
				eOutgoingNo           = null != mbrEntry.getOutgoingNo() ? mbrEntry.getOutgoingNo() : "";
				eMbrShipFee			  = null != mbrEntry.getMemberShipFee() ? String.valueOf(mbrEntry.getMemberShipFee()) : "";
				eMbrShipFeeDate       = null != mbrEntry.getMemberShipFeeDate() ? MKKDateTimeUtil.formatAsMKKDate(mbrEntry.getMemberShipFeeDate()) : "";
				
				if (!MemberConstants.OP_TYPE_UPDATE.equals(eProcessTypeStr)) {
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID, mbrEntry.getObjid());
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_ID, eMbrId); // Üye Kodu
					String entryDate = (null != mbrEntry.getEntryDate()) ? MKKDateTimeUtil.formatAsDateWithHourMinute(mbrEntry.getEntryDate()) : "";
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ENTRY_DATE, entryDate); // Üye Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_CLASS_CODE, eMbrClassCode); // Üye Türü
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_CLASS_DESC, eMbrClassDesc);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_TYPE_CODE, eMbrTypeCode); // Üye Tipi
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_TYPE_DESC, eMbrTypeDesc);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_OP_STAT, eMbrOpStat); // İşlem Durumu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_LEI, mbrEntry.getLei()); // LEI KODU
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SECTOR_CODE, eSectorCode); // Sektör Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SECTOR_DESC, eSectorDesc);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SUB_SECTOR_CODE, eSubSectorCode); // Alt Sektör Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SUB_SECTOR_DESC, eSubSectorDesc);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OP_MBR_ID, eOpMbrId); // İşlemleri Yapan Üye
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_TITLE, eTitle); // Üye Ünvanı
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ALO_MKK_CODE, eAloMkkCode); // ALO MKK Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BANK_BRANCH_CODE, eBankBrachCode); // Şube Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BANK_BRANCH_NAME, eBankBrachName);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_CODE, eBankCode); // EMKT Banka Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_NAME, eBankName);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_BRANCH_CODE, eEmktBankBrachCode);// EMKT Şube Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_BRANCH_NAME, eEmktBankBrachName);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_COUNTRY_CODE_OID, eCountryCodeOid); // Ülke Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FOREIGN_FLG, MemberUtil.convToZeroOne(eForeignFlg));
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BEARER_ACC_OP_AUTH, MemberUtil.convToZeroOne(eBAccOpAuth)); // Hamiline Hesap Açma Yetkisi
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FOREIGN_CUSTODIAN_SERVICE, eYabSakHiz); // Yabancı Saklama Hizmeti Yetkisi
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_PORT_MNG_CUST_CUSTD_AUTH, ePortMngCustCustdAuth); // Yabancı Saklama Hizmeti Yetkisi
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_DVP_CAPABLE, MemberUtil.convToZeroOne(eDvpCapable)); // Şartlı Virman Yapabilme Durumu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CANCEL_MBR_COMMENT, eCancelComment); // Üye İptal Nedeni
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_IVR_CODE, eIvrCode); // IVR Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MERSIS_CODE, eMersisCode); // Mersis Kodu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_HAS_COMMITMENT, MemberUtil.convToZeroOne(eHasCmtmnt)); // Taahütname
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_COMMITMENT_FLAG, MemberUtil.convToZeroOne(eFaxCmtmnt)); // Fax Taahütname
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MKK_REG_DATE, eMkkRegDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MKK_EXIT_DATE, eMkkExitDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_CANCEL_DATE, eMbrCancelDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_YKK_DATE, eYkkDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_YKK_NO, eYkkNo);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_GTB_DATE, eGtbDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_GTB_NO, eGtbNo);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OUTGOING_DATE, eOutgoingDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OUTGOING_NO, eOutgoingNo);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_GK_DATE, eGkDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MEN_DATE, eMenDate);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MT535, eMt535);
					if (!"0".equals(eOstVersion))
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OST_VERSION, eOstVersion); // OST Versiyon no
					
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_NO_1, eFaxNo1);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_NO_2, eFaxNo2);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_NO_3, eFaxNo3);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_DIBS_TRANSFER, eDibsTransfer); // DIBS Depo Devir Aktarım Durumu
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_USER_ENTRY, MemberUtil.getDefinedUserCode(eUserEntry));
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_PROCESS_TYPE, eProcessTypeStr);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_STATUS_CODE, eMbrStatusCode);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_STATUS_DESC, eMbrStatusCodeDesc);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_STATUS_DESC_SUBDESC, (StringUtils.isBlank(eMbrStatusDesc)) ? "" : session.get(MemberStatusDesc.class, eMbrStatusDesc).getMemberStatusDesc());
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BIC_KODU, !MemberUtil.getMbrBicCodeEntries(mbrEntry.getObjid()).isEmpty() ? "*" : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_AUTH_DET, hasMbrMicDefEntry(mbrEntry.getObjid()) ? "*" : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ADDRESS_DET, hasTempAddress(mbrEntry.getObjid()) ? "*" : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_NOTE_DET, hasMbrNoteEntry(mbrEntry.getObjid()) ? "*" : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BANK_DET, hasMbrBankDetailEntry(mbrEntry.getObjid()) ? "*" : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_DET, hasCertMbrEntry(mbrEntry.getObjid()) ? "*" : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ISSUE_CLASS, hasMbrIssueClassEntry(mbrEntry.getObjid()) ? "*" : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CUSTD_CLASS, eCustdClass);
					FinanceCode fc = MemberUtil.getFinanceCodeByCodeOrOid("", mbrEntry.getFinanceCodeOid());
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FINANCE_CODE, null != fc ? fc.getFinanceCode() : "");
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_TAX_NO, eTaxNo);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_TAX_OFFICE, eTaxOffice);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_SHIP_FEE, eMbrShipFee);
					outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_SHIP_FEE_DATE, eMbrShipFeeDate);

				}
				else {
					String mMbrClassCode = "";
					String mMbrClassDesc = "";
					String mMbrTypeCode = "";
					String mMbrTypeDesc = "";
					String mMbrOpStat = "";
					String mSectorCode = "";
					String mSectorDesc = "";
					String mSubSectorCode = "";
					String mSubSectorDesc = "";
					String mOpMbrId = "";
					String mTitle = "";
					String mBankBrachCode = "";
					String mBankBrachName = "";
					String mBankCode = "";
					String mBankName = "";
					String mEmktBankBrachCode = "";
					String mEmktBankBrachName = "";
					String mCountryCodeOid = "";
					String mCancelComment = "";
					String mIvrCode = "";
					String mMersisCode = "";
					String mFaxNo1 = "";
					String mFaxNo2 = "";
					String mFaxNo3 = "";
					String mHasCmtmnt;
					String mFaxCmtmnt;
					String mDibsTransfer = "";
					String mCustdClass = "";
					String mOstVersion;
					String mMbrStatusCode;
					String mMbrStatusDesc;
					String mGkDate = "";
					String mMenDate = "";
					String mMt535 = "";
					String mMkkRegDate = "";
					String mMkkExitDate = "";
					String mMbrCancelDate = "";
					String mYkkDate = "";
					String mYkkNo = "";
					String mGtbDate = "";
					String mGtbNo = "";
					String mOutgoingDate = "";
					String mOutgoingNo = "";
					String lei = "";
					String mTaxOffice = "";
					String mTaxNo = "";
					String mPortal = "";
					String mMbrShipFee = "";
					String mMbrShipFeeDate = "";

					Member member = MemberUtil.getMember(eMbrId);
					
					if (member != null) {
						Sector sector = member.getSector();
						SubSector subSector = member.getSubSector();
						
						mMbrClassCode  = member.getMemberClass().getMbrClassCode();
						mMbrClassDesc  = member.getMemberClass().getMbrClassDesc();
						mMbrTypeCode   = member.getMemberType().getMbrTypeCode();
						mMbrTypeDesc   = member.getMemberType().getMbrTypeDesc();
						mMbrOpStat     = Tools.defaultEmptyIfNull(member.getMbrOpStat());
						mSectorCode    = sector.getSectorCode();
						mSectorDesc    = sector.getSectorDesc();
						mSubSectorCode = Short.toString(subSector.getSubSectorCode());
						mSubSectorDesc = subSector.getSubSectorDesc();

						mOpMbrId = StringUtils.isNotEmpty(member.getOpMbrIdOid()) ? session.get(Member.class, member.getOpMbrIdOid()).getMbrId() : "";

						mTitle = member.getTitle();
						BankBranch mkkBankBranch = null;
						if (member.getMkkBankBrach() != null)
							mkkBankBranch = member.getMkkBankBrach();

						Bank emktBank = null;
						if (member.getEmktBank() != null)
							emktBank = member.getEmktBank();

						BankBranch emktBankBranch = null;
						if (member.getEmktBankBrach() != null)
							emktBankBranch = member.getEmktBankBrach();

						if (StringUtils.isNotEmpty(mbrEntry.getLei()))
							lei = mbrEntry.getLei();
						
						mBankBrachCode     = null != mkkBankBranch  ? mkkBankBranch.getBranchCode() : "";
						mBankBrachName     = null != mkkBankBranch  ? mkkBankBranch.getBranchName() : "";
						mBankCode          = null != emktBank       ? emktBank.getBankCode() : "";
						mBankName          = null != emktBank       ? emktBank.getBankName() : "";
						mEmktBankBrachCode = null != emktBankBranch ? emktBankBranch.getBranchCode() : "";
						mEmktBankBrachName = null != emktBankBranch ? emktBankBranch.getBranchName() : "";

						mCountryCodeOid    = Tools.defaultEmptyIfNull(member.getCountryCodeOid());
						mCancelComment     = Tools.defaultEmptyIfNull(member.getCancelComment());
						mIvrCode           = Tools.defaultEmptyIfNull(member.getIvrCode());
						mMersisCode        = Tools.defaultEmptyIfNull(member.getMersisCode());
						mFaxNo1            = Tools.defaultEmptyIfNull(member.getFaxNo1());
						mFaxNo2            = Tools.defaultEmptyIfNull(member.getFaxNo2());
						mFaxNo3            = Tools.defaultEmptyIfNull(member.getFaxNo3());
						mHasCmtmnt         = member.getHasCommitment();
						mFaxCmtmnt         = Tools.defaultEmptyIfNull(member.getHasFaxCommitment());
						mDibsTransfer      = Integer.toString(member.getDibsTransfer());
						mOstVersion        = Integer.toString(member.getOstVersion());
						mMbrStatusCode     = null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusCode() : "";
						mMbrStatusCodeDesc = null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusDesc() : "";
						mMbrStatusDesc     = null != member.getMemberStatusDesc() ? member.getMemberStatusDesc().getObjid() : "";
						mCustdClass        = null != member.getCustdClass() ? member.getCustdClass() : "";
						mPortal            = null != member.getPortal() ? member.getPortal() : "";
						mGkDate            = null != member.getGkDate() ? new MKKDateTime(member.getGkDate()).toString() : "";
						mMenDate           = null != member.getMenDate() ? new MKKDateTime(member.getMenDate()).toString() : "";
						mMkkRegDate        = null != member.getMkkRegDate() ? new MKKDateTime(member.getMkkRegDate()).toString() : "";
						mMkkExitDate       = null != member.getMkkExitDate() ? new MKKDateTime(member.getMkkExitDate()).toString() : "";
						mMbrCancelDate     = null != member.getMbrCancelDate() ? new MKKDateTime(member.getMbrCancelDate()).toString() : "";
						mYkkDate           = null != member.getYkkDate() ? new MKKDateTime(member.getYkkDate()).toString() : "";
						mYkkNo             = null != member.getYkkNo() ? member.getYkkNo() : "";
						mGtbDate           = null != member.getGtbDate() ? new MKKDateTime(member.getGtbDate()).toString() : "";
						mGtbNo             = null != member.getGtbNo() ? member.getGtbNo() : "";
						mOutgoingDate      = null != member.getOutgoingDate() ? new MKKDateTime(member.getOutgoingDate()).toString() : "";
						mOutgoingNo        = null != member.getOutgoingNo() ? member.getOutgoingNo() : "";
						mTaxNo             = Tools.defaultEmptyIfNull(member.getTaxNo());
						mTaxOffice         = Tools.defaultEmptyIfNull(member.getTaxoffice());
						mMbrShipFee 	   = null != member.getMemberShipFee() ? String.valueOf(member.getMemberShipFee()) : "";
						mMbrShipFeeDate    = null != member.getMemberShipFeeDate() ? MKKDateTimeUtil.formatAsMKKDate(member.getMemberShipFeeDate()) : "";

						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID, mbrEntry.getObjid());
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_ID, eMbrId);

						String entryDate = null != mbrEntry.getEntryDate() ? MKKDateTimeUtil.formatAsDateWithHourMinute(mbrEntry.getEntryDate()) : "";
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ENTRY_DATE, entryDate); // Üye Kodu
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_LEI, lei); // LEI KODU

						if (isValueChanged(mPortal, ePortal))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_PORTAL, replaceIfEmpty(ePortal));
						if (isValueChanged(mMbrClassCode, eMbrClassCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_CLASS_CODE, replaceIfEmpty(eMbrClassCode));
						if (isValueChanged(mMbrClassDesc, eMbrClassDesc))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_CLASS_DESC, replaceIfEmpty(eMbrClassDesc));
						if (isValueChanged(mMbrTypeCode, eMbrTypeCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_TYPE_CODE, replaceIfEmpty(eMbrTypeCode));
						if (isValueChanged(mMbrTypeDesc, eMbrTypeDesc))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_TYPE_DESC, replaceIfEmpty(eMbrTypeDesc));
						if (isValueChanged(mMbrOpStat, eMbrOpStat))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_OP_STAT, replaceIfEmpty(eMbrOpStat));
						if (isValueChanged(mSectorCode, eSectorCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SECTOR_CODE, replaceIfEmpty(eSectorCode));
						if (isValueChanged(mSectorDesc, eSectorDesc))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SECTOR_DESC, replaceIfEmpty(eSectorDesc));
						if (isValueChanged(mSubSectorCode, eSubSectorCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SUB_SECTOR_CODE, replaceIfEmpty(eSubSectorCode));
						if (isValueChanged(mSubSectorDesc, eSubSectorDesc))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_SUB_SECTOR_DESC, replaceIfEmpty(eSubSectorDesc));
						if (isValueChanged(mOpMbrId, eOpMbrId))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OP_MBR_ID, replaceIfEmpty(eOpMbrId));
						if (isValueChanged(mTitle, eTitle))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_TITLE, replaceIfEmpty(eTitle));
						
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ALO_MKK_CODE, replaceIfEmpty(eAloMkkCode));
						
						if (isValueChanged(mBankBrachCode, eBankBrachCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BANK_BRANCH_CODE, replaceIfEmpty(eBankBrachCode));
						if (isValueChanged(mBankBrachName, eBankBrachName))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BANK_BRANCH_NAME, replaceIfEmpty(eBankBrachName));
						if (isValueChanged(mBankCode, eBankCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_CODE, replaceIfEmpty(eBankCode));
						if (isValueChanged(mBankName, eBankName))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_NAME, replaceIfEmpty(eBankName));
						if (isValueChanged(mBankCode + mEmktBankBrachCode, eBankCode + eEmktBankBrachCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_BRANCH_CODE, replaceIfEmpty(eEmktBankBrachCode));
						if (isValueChanged(mBankName + mEmktBankBrachName, eBankName + eEmktBankBrachName))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_EMKT_BANK_BRANCH_NAME, replaceIfEmpty(eEmktBankBrachName));
						if (isValueChanged(mCountryCodeOid, eCountryCodeOid))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_COUNTRY_CODE_OID, replaceIfEmpty(eCountryCodeOid));
						if (isValueChanged(mMkkRegDate, eMkkRegDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MKK_REG_DATE, replaceIfEmpty(eMkkRegDate));
						if (isValueChanged(mMkkExitDate, eMkkExitDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MKK_EXIT_DATE, replaceIfEmpty(eMkkExitDate));
						if (isValueChanged(mMbrCancelDate, eMbrCancelDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_CANCEL_DATE, replaceIfEmpty(eMbrCancelDate));
						if (isValueChanged(mYkkDate, eYkkDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_YKK_DATE, replaceIfEmpty(eYkkDate));
						if (isValueChanged(mYkkNo, eYkkNo))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_YKK_NO, replaceIfEmpty(eYkkNo));
						if (isValueChanged(mGtbDate, eGtbDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_GTB_DATE, replaceIfEmpty(eGtbDate));
						if (isValueChanged(mGtbNo, eGtbNo))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_GTB_NO, replaceIfEmpty(eGtbNo));
						if (isValueChanged(mOutgoingDate, eOutgoingDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OUTGOING_DATE, replaceIfEmpty(eOutgoingDate));
						if (isValueChanged(mOutgoingNo, eOutgoingNo))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OUTGOING_NO, replaceIfEmpty(eOutgoingNo));
						if (isValueChanged(mGkDate, eGkDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_GK_DATE, replaceIfEmpty(eGkDate));
						if (isValueChanged(mMenDate, eMenDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MEN_DATE, replaceIfEmpty(eMenDate));
						if (isValueChanged(mMt535, eMt535))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MT535, replaceIfEmpty(eMt535));

						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FOREIGN_FLG, MemberUtil.convToZeroOne(eForeignFlg));
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BEARER_ACC_OP_AUTH, MemberUtil.convToZeroOne(eBAccOpAuth));
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FOREIGN_CUSTODIAN_SERVICE, getChangesValueForAuth(eYabSakHiz, member.getYabanciSaklamaHizmeti()));
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_PORT_MNG_CUST_CUSTD_AUTH, getChangesValueForAuth(ePortMngCustCustdAuth, member.getPortMngCustCustdAuth()));
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_DVP_CAPABLE, MemberUtil.convToZeroOne(eDvpCapable));

						if (isValueChanged(mCancelComment, eCancelComment))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CANCEL_MBR_COMMENT, replaceIfEmpty(eCancelComment));
						if (isValueChanged(mIvrCode, eIvrCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_IVR_CODE, replaceIfEmpty(eIvrCode));
						if (isValueChanged(mMersisCode, eMersisCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MERSIS_CODE, replaceIfEmpty(eMersisCode));

						if (isValueChanged(mHasCmtmnt, eHasCmtmnt))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_HAS_COMMITMENT, MemberUtil.convToZeroOne(eHasCmtmnt));
						if (isValueChanged(mFaxCmtmnt, eFaxCmtmnt))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_COMMITMENT_FLAG, MemberUtil.convToZeroOne(eFaxCmtmnt));

						if (isValueChanged(mOstVersion, eOstVersion)) {
							if (!"0".equals(eOstVersion))
								outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OST_VERSION, eOstVersion);
							else
								outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_OST_VERSION, "[Boş]");
						}

						if (isValueChanged(mFaxNo1, eFaxNo1))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_NO_1, replaceIfEmpty(eFaxNo1));
						if (isValueChanged(mFaxNo2, eFaxNo2))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_NO_2, replaceIfEmpty(eFaxNo2));
						if (isValueChanged(mFaxNo3, eFaxNo3))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FAX_NO_3, replaceIfEmpty(eFaxNo3));

						if (isValueChanged(mDibsTransfer, eDibsTransfer))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_DIBS_TRANSFER, replaceIfEmpty(eDibsTransfer));

						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_USER_ENTRY, MemberUtil.getDefinedUserCode(eUserEntry));
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_PROCESS_TYPE, eProcessTypeStr);

						if (isValueChanged(mMbrStatusCode, eMbrStatusCode))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_STATUS_CODE, replaceIfEmpty(eMbrStatusCode));
						if (isValueChanged(mMbrStatusCodeDesc, eMbrStatusCodeDesc))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_STATUS_DESC, replaceIfEmpty(eMbrStatusCodeDesc));
						if (isValueChanged(mMbrStatusDesc, eMbrStatusDesc))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_STATUS_DESC_SUBDESC, StringUtils.isBlank(eMbrStatusDesc) ? "" : session.get(MemberStatusDesc.class, eMbrStatusDesc).getMemberStatusDesc());
						if (isValueChanged(mCustdClass, eCustdClass))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CUSTD_CLASS, replaceIfEmpty(eCustdClass));
						if (isValueChanged(mTaxNo, eTaxNo))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_TAX_NO, replaceIfEmpty(eTaxNo));
						if (isValueChanged(mTaxOffice, eTaxOffice))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_TAX_OFFICE, replaceIfEmpty(eTaxOffice));
						
						if (isValueChanged(mMbrShipFee, eMbrShipFee))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_SHIP_FEE, replaceIfEmpty(eMbrShipFee));
						
						if (isValueChanged(mMbrShipFeeDate, eMbrShipFeeDate))
							outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_MBR_SHIP_FEE_DATE, replaceIfEmpty(eMbrShipFeeDate));

						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BIC_KODU, !MemberUtil.getMbrBicCodeEntries(mbrEntry.getObjid()).isEmpty() ? "*" : "");
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_AUTH_DET, hasMbrMicDefEntry(mbrEntry.getObjid()) ? "*" : "");
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ADDRESS_DET, hasTempAddress(mbrEntry.getObjid()) ? "*" : "");
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_NOTE_DET, hasMbrNoteEntry(mbrEntry.getObjid()) ? "*" : "");
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_BANK_DET, hasMbrBankDetailEntry(mbrEntry.getObjid()) ? "*" : "");
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_DET, hasCertMbrEntry(mbrEntry.getObjid()) ? "*" : "");
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_ISSUE_CLASS, hasMbrIssueClassEntry(mbrEntry.getObjid()) ? "*" : "");
						FinanceCode fc = MemberUtil.getFinanceCodeByCodeOrOid("", mbrEntry.getFinanceCodeOid());
						outBag.put(PARAM_KEY_MBR_ENTRY_LIST, i, PARAM_KEY_FINANCE_CODE, null != fc ? fc.getFinanceCode() : "");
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
	 * mbr_note_entries tablosundaki üye giriş not kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MEMBER
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MEMBER)
	public static CSBag getMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String eMbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			if (StringUtils.isEmpty(eMbrId))
				return outBag;
			
				Member member = MemberUtil.getMember(eMbrId);
				if (member == null)
					return outBag;
			
				Session session = HibernateUtil.getSession();
				
				Sector sector       = member.getSector();
				SubSector subSector = member.getSubSector();
				
				String mbrId         = member.getMbrId();
				String mbrClassCode  = member.getMemberClass().getMbrClassCode();
				String mbrClassDesc  = member.getMemberClass().getMbrClassDesc();
				String mbrTypeCode   = member.getMemberType().getMbrTypeCode();
				String mbrTypeDesc   = member.getMemberType().getMbrTypeDesc();
				String mbrOpStat     = Tools.defaultEmptyIfNull(member.getMbrOpStat());
				String sectorCode    = sector.getSectorCode();
				String sectorDesc    = sector.getSectorDesc();
				String subSectorCode = Short.toString(subSector.getSubSectorCode());
				String subSectorDesc = subSector.getSubSectorDesc();
				String opMbrId       = StringUtils.isNotEmpty(member.getOpMbrIdOid()) ? session.get(Member.class, member.getOpMbrIdOid()).getMbrId() : "";
				String title         = member.getTitle();
				String trdRegOffice  = Tools.defaultEmptyIfNull(member.getTrdRegOffice());
				String trdRegDate    = Tools.defaultEmptyIfNull(member.getTrdRegDate());
				String trdRegNo      = member.getTrdRegNo();
				String taxOffice     = Tools.defaultEmptyIfNull(member.getTaxoffice());
				String taxNo         = member.getTaxNo();
				String aloMkkCode    = Tools.defaultEmptyIfNull(member.getAloMkkKodu());

				BankBranch mkkBankBranch = null;
				if (member.getMkkBankBrach() != null)
					mkkBankBranch = member.getMkkBankBrach();

				Bank emktBank = null;
				if (member.getEmktBank() != null)
					emktBank = member.getEmktBank();

				BankBranch emktBankBranch = null;
				if (member.getEmktBankBrach() != null)
					emktBankBranch = member.getEmktBankBrach();

				String bankBrachCode     = null != mkkBankBranch  ? mkkBankBranch.getBranchCode() : "";
				String bankBrachName     = null != mkkBankBranch  ? mkkBankBranch.getBranchName() : "";
				String bankCode          = null != emktBank       ? emktBank.getBankCode() : "";
				String bankName          = null != emktBank       ? emktBank.getBankName() : "";
				String emktBankBrachCode = null != emktBankBranch ? emktBankBranch.getBranchCode() : "";
				String emktBankBrachName = null != emktBankBranch ? emktBankBranch.getBranchName() : "";

				String countryCodeOid       = Tools.defaultEmptyIfNull(member.getCountryCodeOid());
				String foreignFlg           = member.getForeignFlg();
				String portMngCustCustdAuth = Tools.defaultEmptyIfNull(member.getPortMngCustCustdAuth());
				String yabSakHiz            = Tools.defaultEmptyIfNull(member.getYabanciSaklamaHizmeti());
				String dvpCapable           = Tools.defaultEmptyIfNull(member.getDvpCapable());
				String cancelComment        = Tools.defaultEmptyIfNull(member.getCancelComment());
				String ivrCode              = Tools.defaultEmptyIfNull(member.getIvrCode());
				String mersisCode           = Tools.defaultEmptyIfNull(member.getMersisCode());
				String hasCmtmnt            = member.getHasCommitment();
				String faxCmtmnt            = Tools.defaultEmptyIfNull(member.getHasFaxCommitment());
				String faxNo1               = Tools.defaultEmptyIfNull(member.getFaxNo1());
				String faxNo2               = Tools.defaultEmptyIfNull(member.getFaxNo2());
				String faxNo3               = Tools.defaultEmptyIfNull(member.getFaxNo3());
				String dibsTransfer         = Integer.toString(member.getDibsTransfer());
				String ostVersion           = Integer.toString(member.getOstVersion());
				String mt535                = member.getMt535();
				String lei                  = null != member.getLei() ? member.getLei() : "";
				String mbrStatusCode        = null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusCode() : "";
				String mbrStatusCodeDesc    = null != member.getMemberStatus() ? member.getMemberStatus().getMbrStatusDesc() : "";
				String mbrStatusDesc        = null != member.getMemberStatusDesc() ? member.getMemberStatusDesc().getObjid() : "";
				String custdClass           = null != member.getCustdClass() ? getCustdClass(member.getCustdClass()) : "";
				String portal               = null != member.getPortal() ? member.getPortal() : "";
				String gkDate               = null != member.getGkDate() ? new MKKDateTime(member.getGkDate()).toString() : "";
				String menDate              = null != member.getMenDate() ? new MKKDateTime(member.getMenDate()).toString() : "";
				String mkkRegDate           = null != member.getMkkRegDate() ? new MKKDateTime(member.getMkkRegDate()).toString() : "";
				String mkkExitDate          = null != member.getMkkExitDate() ? new MKKDateTime(member.getMkkExitDate()).toString() : "";
				String mbrCancelDate        = null != member.getMbrCancelDate() ? new MKKDateTime(member.getMbrCancelDate()).toString() : "";
				String ykkDate              = null != member.getYkkDate() ? new MKKDateTime(member.getYkkDate()).toString() : "";
				String ykkNo                = null != member.getYkkNo() ? member.getYkkNo() : "";
				String gtbDate              = null != member.getGtbDate() ? new MKKDateTime(member.getGtbDate()).toString() : "";
				String gtbNo                = null != member.getGtbNo() ? member.getGtbNo() : "";
				String outgoingDate         = null != member.getOutgoingDate() ? new MKKDateTime(member.getOutgoingDate()).toString() : "";
				String outgoingNo           = null != member.getOutgoingNo() ? member.getOutgoingNo() : "";
				String mbrShipFee 	   		= null != member.getMemberShipFee() ? String.valueOf(member.getMemberShipFee()) : "";
				String mbrShipFeeDate    	= null != member.getMemberShipFeeDate() ? MKKDateTimeUtil.formatAsMKKDate(member.getMemberShipFeeDate()) : "";

				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_OBJID, member.getObjid());
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_ID, mbrId); // Üye Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_CLASS_CODE, mbrClassCode); // Üye  Türü
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_CLASS_DESC, mbrClassDesc);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_TYPE_CODE, mbrTypeCode); // Üye Tipi
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_TYPE_DESC, mbrTypeDesc);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_OP_STAT, mbrOpStat); // İşlem Durumu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_SECTOR_CODE, sectorCode); // Sektör Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_SECTOR_DESC, sectorDesc);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_SUB_SECTOR_CODE, subSectorCode); // Alt Sektör Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_SUB_SECTOR_DESC, subSectorDesc);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_OP_MBR_ID, opMbrId); // İşlemleri Yapan Üye
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_LEI, lei); // LEI KODU
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_TITLE, title); // Üye Ünvanı
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_TRD_REG_OFFICE, trdRegOffice); // Ticaret Sicil Memurluğu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_TRD_REG_DATE, trdRegDate); // Ticaret Sicil Kayıt Tarihi
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_TRD_REG_NO, trdRegNo); // Ticaret Sicil No
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_TAX_OFFICE, taxOffice); // Vergi Dairesi
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_TAX_NO, taxNo); // Vergi Kimlik No
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_ALO_MKK_CODE, aloMkkCode); // ALO MKK Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_BANK_BRANCH_CODE, bankBrachCode); // Şube Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_BANK_BRANCH_NAME, bankBrachName);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_EMKT_BANK_CODE, bankCode); // EMKT Banka Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_EMKT_BANK_NAME, bankName);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_EMKT_BANK_BRANCH_CODE, emktBankBrachCode);// EMKT Şube Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_EMKT_BANK_BRANCH_NAME, emktBankBrachName);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_COUNTRY_CODE_OID, countryCodeOid); // Ülke Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_FOREIGN_FLG, MemberUtil.convToZeroOne(foreignFlg));
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_FOREIGN_CUSTODIAN_SERVICE, yabSakHiz); // Yabancı Saklama Hizmeti Yetkisi
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_PORT_MNG_CUST_CUSTD_AUTH, portMngCustCustdAuth); // Yabancı Saklama Hizmeti Yetkisi
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_DVP_CAPABLE, MemberUtil.convToZeroOne(dvpCapable)); // Şartlı Virman Yapabilme Durumu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_CANCEL_MBR_COMMENT, cancelComment); // Üye İptalNedeni
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_IVR_CODE, ivrCode); // IVR Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MERSIS_CODE, mersisCode); // Mersis Kodu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_HAS_COMMITMENT, MemberUtil.convToZeroOne(hasCmtmnt)); // Taahütname
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_FAX_COMMITMENT_FLAG, MemberUtil.convToZeroOne(faxCmtmnt)); // Fax Taahütname
				if (!"0".equals(ostVersion))
					outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_OST_VERSION, ostVersion); // OST Versiyon no
				
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_FAX_NO_1, faxNo1);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_FAX_NO_2, faxNo2);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_FAX_NO_3, faxNo3);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_DIBS_TRANSFER, dibsTransfer); // DIBS  Depo Devir Aktarım Durumu
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_STATUS_CODE, mbrStatusCode);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_STATUS_DESC, mbrStatusCodeDesc);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_STATUS_DESC_SUBDESC, (StringUtils.isBlank(mbrStatusDesc)) ? ""  : session.get(MemberStatusDesc.class, mbrStatusDesc).getMemberStatusDesc());
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_CUSTD_CLASS, custdClass);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_PORTAL, portal);
				
				FinanceCode fc = MemberUtil.getFinanceCodeByCodeOrOid("", member.getFinanceCodeOid());
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_FINANCE_CODE, null != fc ? fc.getObjid() : "");
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MKK_REG_DATE, mkkRegDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MKK_EXIT_DATE, mkkExitDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_CANCEL_DATE, mbrCancelDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_YKK_DATE, ykkDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_YKK_NO, ykkNo);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_GTB_DATE, gtbDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_GTB_NO, gtbNo);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_OUTGOING_DATE, outgoingDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_OUTGOING_NO, outgoingNo);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_GK_DATE, gkDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MEN_DATE, menDate);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MT535, mt535);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_SHIP_FEE, mbrShipFee);
				outBag.put(PARAM_KEY_MBR_LIST, 0, PARAM_KEY_MBR_SHIP_FEE_DATE, mbrShipFeeDate);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * MbrMicDefEntries tablosundaki üye giriş tanımlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_MIC_DEF_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_MIC_DEF_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_MIC_DEF_ENTRIES)
	public static CSBag getMbrMicDefEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {

			String mbrEntryOid = inBag.get(PARAM_KEY_MBR_ENTRY_OID).toString();
			String processTypeStr = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();

			if (StringUtils.isEmpty(mbrEntryOid))
				return outBag;

			Session session = HibernateUtil.getSession();
			
			Query<MbrMicDefEntry> query = session.createQuery("select mmd from MbrMicDefEntry mmd where mmd.memberEntry.objid = :mbrEntryOid ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);
			List<MbrMicDefEntry> list = query.list();

			MbrMicDefEntry mbrMicDefEntry;
			String eMicOid;
			String eTradeBanStatus;
			String eIntTradeAuth;
			String eOutStExcTradeAuth;
			String eIntAuthToPubOffer;
			String eTranWithCredPermCert;
			String ePortManAuth;
			String eRepAndRevRepoAuth;
			String eVadeliIslemlerVobas;
			String eVadeliIslemlerIab;
			String eInvConsAuth;
			String leveragedTradeAuth;
			String eExchMbrCode;
			String eChMbrCode;
			String eOptype;
			String eEcCustAuth;

			for (int i = 0; i < list.size(); i++) {
				mbrMicDefEntry = list.get(i);

				eMicOid               = Tools.defaultEmptyIfNull(mbrMicDefEntry.getMicOid());
				eTradeBanStatus       = Tools.defaultEmptyIfNull(mbrMicDefEntry.getBanStat());
				eIntTradeAuth         = Tools.defaultEmptyIfNull(mbrMicDefEntry.getTradeAuth());
				eOutStExcTradeAuth    = Tools.defaultEmptyIfNull(mbrMicDefEntry.getOtcTradeAuth());
				eIntAuthToPubOffer    = Tools.defaultEmptyIfNull(mbrMicDefEntry.getPublicOfferingAuth());
				eTranWithCredPermCert = Tools.defaultEmptyIfNull(mbrMicDefEntry.getMarginTradingPerm());
				ePortManAuth          = Tools.defaultEmptyIfNull(mbrMicDefEntry.getPortfolioMngAuth());
				eRepAndRevRepoAuth    = Tools.defaultEmptyIfNull(mbrMicDefEntry.getRepoRvrepoAuth());
				eVadeliIslemlerVobas  = Tools.defaultEmptyIfNull(mbrMicDefEntry.getFutureOptVOBASAuth());
				eVadeliIslemlerIab    = Tools.defaultEmptyIfNull(mbrMicDefEntry.getFutureOptIABAuth());
				eInvConsAuth          = Tools.defaultEmptyIfNull(mbrMicDefEntry.getYatirimDanismanligiYetkisi());
				leveragedTradeAuth    = Tools.defaultEmptyIfNull(mbrMicDefEntry.getLeveragedTradeAuth());
				eExchMbrCode          = Tools.defaultEmptyIfNull(mbrMicDefEntry.getExchMbrCode());
				eChMbrCode            = Tools.defaultEmptyIfNull(mbrMicDefEntry.getChMbrCode());
				eOptype               = Tools.defaultEmptyIfNull(mbrMicDefEntry.getOpType());
				eEcCustAuth           = Tools.defaultEmptyIfNull(mbrMicDefEntry.getEcCustAuth());

				if (!MemberConstants.OP_TYPE_UPDATE.equals(processTypeStr)) {
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_OBJID, mbrMicDefEntry.getObjid());
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_MIC, MemberUtil.getMicCode(eMicOid));
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TRADE_BAN_STATUS, eTradeBanStatus);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INT_TRADE_AUTH, eIntTradeAuth);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_OUT_ST_EXC_TRADE_AUTH, eOutStExcTradeAuth);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INT_AUTH_TO_PUB_OFFER, eIntAuthToPubOffer);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TRAN_WITH_CRED_PERM_CERT, eTranWithCredPermCert);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_PORT_MAN_AUTH, ePortManAuth);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_REP_AND_REV_REPO_AUTH, eRepAndRevRepoAuth);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TUREV, eVadeliIslemlerVobas);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TUREV_IAB, eVadeliIslemlerIab);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_EXCH_MEMBER_CODE, eExchMbrCode);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_CH_MEMBER_CODE, eChMbrCode);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INV_CONS_AUTH, eInvConsAuth);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_LEVERAGED_TRADE_AUTH, leveragedTradeAuth);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_EC_CUST_AUTH, eEcCustAuth);
					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_OP_TYPE, eOptype);
				}
				else {
					String mMicOid = "";
					String mTradeBanStatus = "";
					String mExchMbrCode = "";
					String mChMbrCode = "";

					MbrMicDef mbrMicDef = mbrMicDefEntry.getUpdatingMbrMicDef();

					if (null != mbrMicDef) {
						mMicOid = mbrMicDef.getMicOid();
						mTradeBanStatus = Tools.defaultEmptyIfNull(mbrMicDef.getBanStat());
						mExchMbrCode    = Tools.defaultEmptyIfNull(mbrMicDef.getExchMbrCode());
						mChMbrCode      = Tools.defaultEmptyIfNull(mbrMicDef.getChMbrCode());
					}

					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_OBJID, mbrMicDefEntry.getObjid());

					if (isValueChanged(mMicOid, eMicOid)) {
						if (!"".equals(eMicOid))
							outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_MIC, replaceIfEmpty(MemberUtil.getMicCode(eMicOid)));
						else
							outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_MIC, replaceIfEmpty(""));
					}
					
					if (isValueChanged(mTradeBanStatus, eTradeBanStatus))
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TRADE_BAN_STATUS, replaceIfEmpty(eTradeBanStatus));

					if (mbrMicDef != null) {
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INT_TRADE_AUTH          , getChangesValueForAuth(eIntTradeAuth        , mbrMicDef.getTradeAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_OUT_ST_EXC_TRADE_AUTH   , getChangesValueForAuth(eOutStExcTradeAuth   , mbrMicDef.getOtcTradeAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INT_AUTH_TO_PUB_OFFER   , getChangesValueForAuth(eIntAuthToPubOffer   , mbrMicDef.getPublicOfferingAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TRAN_WITH_CRED_PERM_CERT, getChangesValueForAuth(eTranWithCredPermCert, mbrMicDef.getMarginTradingPerm() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_PORT_MAN_AUTH           , getChangesValueForAuth(ePortManAuth         , mbrMicDef.getPortfolioMngAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_REP_AND_REV_REPO_AUTH   , getChangesValueForAuth(eRepAndRevRepoAuth   , mbrMicDef.getRepoRvrepoAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TUREV                   , getChangesValueForAuth(eVadeliIslemlerVobas , mbrMicDef.getFutureOptVOBASAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TUREV_IAB               , getChangesValueForAuth(eVadeliIslemlerIab   , mbrMicDef.getFutureOptIABAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INV_CONS_AUTH           , getChangesValueForAuth(eInvConsAuth         , mbrMicDef.getYatirimDanismanligiYetkisi() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_LEVERAGED_TRADE_AUTH    , getChangesValueForAuth(leveragedTradeAuth   , mbrMicDef.getLeveragedTradeAuth() ));
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_EC_CUST_AUTH            , getChangesValueForAuth(eEcCustAuth          , mbrMicDef.getEcCustAuth() ));
					} 
					else {
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INT_TRADE_AUTH          , eIntTradeAuth);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_OUT_ST_EXC_TRADE_AUTH   , eOutStExcTradeAuth);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INT_AUTH_TO_PUB_OFFER   , eIntAuthToPubOffer);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TRAN_WITH_CRED_PERM_CERT, eTranWithCredPermCert);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_PORT_MAN_AUTH           , ePortManAuth);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_REP_AND_REV_REPO_AUTH   , eRepAndRevRepoAuth);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TUREV                   , eVadeliIslemlerVobas);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_TUREV_IAB               , eVadeliIslemlerIab);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_INV_CONS_AUTH           , eInvConsAuth);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_LEVERAGED_TRADE_AUTH    , leveragedTradeAuth);
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_EC_CUST_AUTH            , eEcCustAuth);
					}
					
					if (isValueChanged(mExchMbrCode, eExchMbrCode))
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_EXCH_MEMBER_CODE, replaceIfEmpty(eExchMbrCode));
					
					if (isValueChanged(mChMbrCode, eChMbrCode))
						outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_CH_MEMBER_CODE, replaceIfEmpty(eChMbrCode));

					outBag.put(PARAM_KEY_MBR_MIC_DEF_ENTRY_LIST, i, PARAM_KEY_OP_TYPE, eOptype);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	private static String getChangesValueForAuth(String newValue, String oldValue) {
		if (oldValue != null && oldValue.equals(newValue))
			return "";
		else
			return newValue;
	}

	/**
	 * MbrMicDef tablosundaki üye yetki kaydını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_MIC_DEF
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_MIC_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_MIC_DEF)
	public static CSBag getMbrMicDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String objid = inBag.get(PARAM_KEY_OBJID).toString();
			if (StringUtils.isEmpty(objid))
				return outBag;

			Session session = HibernateUtil.getSession();

			MbrMicDefEntry mbrMicDefEntry = session.get(MbrMicDefEntry.class, objid);
			if(mbrMicDefEntry == null)
				return outBag;
				
			MbrMicDef mbrMicDef = mbrMicDefEntry.getUpdatingMbrMicDef();

			if (null != mbrMicDef) {
				String micOid = mbrMicDef.getMicOid();
				String tradeBanStatus = Tools.defaultEmptyIfNull(mbrMicDef.getBanStat());
				String intTradeAuth = Tools.defaultEmptyIfNull(mbrMicDef.getTradeAuth());
				String outStExcTradeAuth = Tools.defaultEmptyIfNull(mbrMicDef.getOtcTradeAuth());
				String intAuthToPubOffer = Tools.defaultEmptyIfNull(mbrMicDef.getPublicOfferingAuth());
				String tranWithCredPermCert = Tools.defaultEmptyIfNull(mbrMicDef.getMarginTradingPerm());
				String portManAuth = Tools.defaultEmptyIfNull(mbrMicDef.getPortfolioMngAuth());
				String repAndRevRepoAuth = Tools.defaultEmptyIfNull(mbrMicDef.getRepoRvrepoAuth());
				String vadeliIslemlerVobas = Tools.defaultEmptyIfNull(mbrMicDef.getFutureOptVOBASAuth());
				String vadeliIslemlerIab = Tools.defaultEmptyIfNull(mbrMicDef.getFutureOptIABAuth());
				String invConsAuth = Tools.defaultEmptyIfNull(mbrMicDef.getYatirimDanismanligiYetkisi());
				String leveragedTradeAuth = Tools.defaultEmptyIfNull(mbrMicDef.getLeveragedTradeAuth());
				String eEcCustAuth = Tools.defaultEmptyIfNull(mbrMicDef.getEcCustAuth());
				String exchMbrCode = Tools.defaultEmptyIfNull(mbrMicDef.getExchMbrCode());
				String chMbrCode = Tools.defaultEmptyIfNull(mbrMicDef.getChMbrCode());
				
				if (!"".equals(micOid))
					outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_MIC, MemberUtil.getMicCode(micOid));
				else
					outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_MIC, "");

				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_TRADE_BAN_STATUS, tradeBanStatus);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_INT_TRADE_AUTH, intTradeAuth);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_OUT_ST_EXC_TRADE_AUTH, outStExcTradeAuth);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_INT_AUTH_TO_PUB_OFFER, intAuthToPubOffer);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_TRAN_WITH_CRED_PERM_CERT, tranWithCredPermCert);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_PORT_MAN_AUTH, portManAuth);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_REP_AND_REV_REPO_AUTH, repAndRevRepoAuth);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_TUREV, vadeliIslemlerVobas);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_TUREV_IAB, vadeliIslemlerIab);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_INV_CONS_AUTH, invConsAuth);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_LEVERAGED_TRADE_AUTH, leveragedTradeAuth);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_EXCH_MEMBER_CODE, exchMbrCode);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_EC_CUST_AUTH, eEcCustAuth);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_OP_TYPE, exchMbrCode);
				outBag.put(PARAM_KEY_MBR_MIC_DEF_LIST, 0, PARAM_KEY_CH_MEMBER_CODE, chMbrCode);

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Addresses tablosundaki üye adres kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_ADDRESSES
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_ADDRESSES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_ADDRESSES)
	public static CSBag getAddress(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String objid = inBag.get(PARAM_KEY_OBJID).toString();

			if (StringUtils.isEmpty(objid))
				return outBag;

			Session session = HibernateUtil.getSession();

			TempAddress tempAddress = session.get(TempAddress.class, objid);
			if(tempAddress == null)
				return outBag;
			
			Address address = tempAddress.getUpdatingAddress();

			String addressType  = address.getAddressType();
			String addressClass = Tools.defaultEmptyIfNull(address.getAddressClass());
			String tel          = Tools.defaultEmptyIfNull(address.getTel());
			String mobile       = Tools.defaultEmptyIfNull(address.getMobile());
			String fax          = Tools.defaultEmptyIfNull(address.getFax());
			String email        = Tools.defaultEmptyIfNull(address.getEmail1());
			String webSite      = Tools.defaultEmptyIfNull(address.getWebSite());
			String district     = Tools.defaultEmptyIfNull(address.getDistrict());
			String postalCode   = Tools.defaultEmptyIfNull(address.getPostalCode());
			String cityName     = Tools.defaultEmptyIfNull(address.getCityName());
			String ward         = Tools.defaultEmptyIfNull(address.getWard());
			String address1     = Tools.defaultEmptyIfNull(address.getAddress1());
			String address2     = Tools.defaultEmptyIfNull(address.getAddress2());
			String address3     = Tools.defaultEmptyIfNull(address.getAddress3());
			
			City city           = !StringUtils.isEmpty(address.getCityIdOId()) ? CacheHelper.getCacheByOid(address.getCityIdOId(), City.class) : null;
			
			String cityDesc     = "";
			String countryDesc  = "";
			String township     = "";
			if (null != city)
				cityDesc = city.getCityDesc();
			
			countryDesc = !StringUtils.isEmpty(address.getCountryCode()) ? MemberUtil.getCountry(address.getCountryCode()).getCountryDesc() : "";
			if (null != city && null != address.getTownship())
				township = CacheUtil.getCountyByCityAndCountyCode(city.getCityCode(), address.getTownship()).getCountyDesc();

			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_ADDRESS_CLASS, addressClass);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_ADDRESS_TYPE, addressType);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_COUNTRY_DESC, countryDesc);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_ADDRESS1, address1);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_ADDRESS2, address2);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_ADDRESS3, address3);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_CITY_NAME, cityName);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_WARD, ward);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_DISTRICT, district);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_CITY_DESC, cityDesc);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_TOWNSHIP, township);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_POSTAL_CODE, postalCode);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_TEL, tel);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_FAX, fax);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_MOBILE, mobile);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_EMAIL, email);
			outBag.put(PARAM_KEY_ADDRESS_LIST, 0, PARAM_KEY_WEB_SITE, webSite);
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * mbr_note_entries tablosundaki üye giriş not kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_NOTE_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_NOTE_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_NOTE_ENTRIES)
	public static CSBag getMbrNoteEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrEntryOid = inBag.get(PARAM_KEY_MBR_ENTRY_OID).toString();
			String processTypeStr = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();

			if (!"".equals(mbrEntryOid)) {

				Session session = HibernateUtil.getSession();
				
				Query<MbrNoteEntry> query = session.createQuery("select me from MbrNoteEntry me where me.memberEntry.objid = :mbrEntryOid ");
				query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);
				List<MbrNoteEntry> list = query.list();

				MbrNoteEntry mbrNoteEntry;
				String eNoteDate;
				String eNoteText;
				String eOptype;

				for (int i = 0; i < list.size(); i++) {

					mbrNoteEntry = list.get(i);

					eNoteDate = Tools.defaultEmptyIfNull(mbrNoteEntry.getNoteDate());
					eNoteText = Tools.defaultEmptyIfNull(mbrNoteEntry.getNoteText());
					eOptype   = Tools.defaultEmptyIfNull(mbrNoteEntry.getOpType());

					if (!MemberConstants.OP_TYPE_UPDATE.equals(processTypeStr)) {
						outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_OBJID    , mbrNoteEntry.getObjid());
						outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_NOTE_DATE, eNoteDate);
						outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_NOTE_TEXT, eNoteText);
						outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_OP_TYPE  , eOptype);
					}
					else {
						String mNoteText = "";

						MbrNote mNote = mbrNoteEntry.getUpdatingMbrNote();

						if (null != mNote)
							mNoteText = Tools.defaultEmptyIfNull(mNote.getNoteText());

						outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_OBJID    , mbrNoteEntry.getObjid());
						outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_NOTE_DATE, eNoteDate);
						outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_OP_TYPE  , eOptype);

						if (isValueChanged(mNoteText, eNoteText))
							outBag.put(PARAM_KEY_MBR_NOTE_ENTRY_LIST, i, PARAM_KEY_NOTE_TEXT, replaceIfEmpty(eNoteText));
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
	 * mbr_note_entries tablosundaki üye giriş not kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_NOTE_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_NOTE, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_NOTE)
	public static CSBag getMbrNote(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String objid = inBag.get(PARAM_KEY_OBJID).toString();

			if (!"".equals(objid)) {
				Session session = HibernateUtil.getSession();

				MbrNoteEntry mbrNoteEntry = session.get(MbrNoteEntry.class, objid);
				if (mbrNoteEntry != null) {
					MbrNote mbrNote = mbrNoteEntry.getUpdatingMbrNote();

					String noteDate = "";
					String noteText = "";
					if (null != mbrNote) {
						noteDate = Tools.defaultEmptyIfNull(mbrNote.getNoteDate());
						noteText = Tools.defaultEmptyIfNull(mbrNote.getNoteText());
					}

					outBag.put(PARAM_KEY_MBR_NOTE_LIST, 0, PARAM_KEY_NOTE_DATE, noteDate);
					outBag.put(PARAM_KEY_MBR_NOTE_LIST, 0, PARAM_KEY_NOTE_TEXT, noteText);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * mbr_bic_code_entries tablosundaki bic kodu kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_BIC_CODE_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_BIC_CODE_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_BIC_CODE_ENTRIES)
	public static CSBag getBicCodeEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			if (inBag.existsBagKey(PARAM_KEY_MBR_ENTRY_OID)) {
				List<MbrBicCodeEntry> list = MemberUtil.getMbrBicCodeEntries(inBag.get(PARAM_KEY_MBR_ENTRY_OID).toString());
				
				for (int i = 0; i < list.size(); i++) {
					MbrBicCodeEntry bic = list.get(i);
					outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_BIC_CODE, bic.getBicCode());
					outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_OBJID   , bic.getObjid());
					outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_CB_FLAG , bic.getCbFlag());
				}
			}
			else if (inBag.existsBagKey("MBR_OID")) {
				List<MbrBicCode> list = MemberUtil.getMbrBicCodes(inBag.get("MBR_OID").toString());

				for (int i = 0; i < list.size(); i++) {
					MbrBicCode bic = list.get(i);
					outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_BIC_CODE, bic.getBicCode());
					outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_OBJID   , bic.getObjid());
					outBag.put(PARAM_KEY_BIC_CODE_LIST, i, PARAM_KEY_CB_FLAG , bic.getCbFlag());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * mbr_bank_detail_entries tablosundaki üye banka giriş kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_BANK_DETAIL_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_BANK_DETAIL_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_BANK_DETAIL_ENTRIES)
	public static CSBag getMbrBankDetailEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrEntryOid = inBag.get(PARAM_KEY_MBR_ENTRY_OID).toString();
			String processTypeStr = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();

			if (!"".equals(mbrEntryOid)) {
				Session session = HibernateUtil.getSession();
				
				Query<MbrBankDetailEntry> query = session.createQuery("select me from MbrBankDetailEntry me where me.memberEntry.objid = :mbrEntryOid ");
				query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);
				List<MbrBankDetailEntry> list = query.list();

				MbrBankDetailEntry mbrBankDetEntry;
				String eEftCode;
				String eBankName;
				String eBranchCode;
				String eBranchName;
				String eBankAccNo;
				String eOptype;

				for (int i = 0; i < list.size(); i++) {

					mbrBankDetEntry = list.get(i);

					eEftCode    = null != mbrBankDetEntry.getEftCodeOid()    ? mbrBankDetEntry.getEftCodeOid().getBankCode() : "";
					eBankName   = null != mbrBankDetEntry.getEftCodeOid()    ? mbrBankDetEntry.getEftCodeOid().getBankName() : "";
					eBranchCode = null != mbrBankDetEntry.getBranchCodeOid() ? mbrBankDetEntry.getBranchCodeOid().getBranchCode() : "";
					eBranchName = null != mbrBankDetEntry.getBranchCodeOid() ? mbrBankDetEntry.getBranchCodeOid().getBranchName() : "";
					eBankAccNo  = null != mbrBankDetEntry.getBankAccNo()     ? mbrBankDetEntry.getBankAccNo() : "";
					eOptype     = Tools.defaultEmptyIfNull(mbrBankDetEntry.getOpType());

					if (!MemberConstants.OP_TYPE_UPDATE.equals(processTypeStr)) {
						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_OBJID, mbrBankDetEntry.getObjid());
						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_EFT_CODE, eEftCode);
						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BANK_NAME, eBankName);
						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BRANCH_CODE, eBranchCode);
						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BRANCH_NAME, eBranchName);
						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BANK_ACC_NO, eBankAccNo);
						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_OP_TYPE, eOptype);
					}
					else {
						String mEftCode = "";
						String mBankName = "";
						String mBranchCode = "";
						String mBranchName = "";
						String mBankAccNo = "";

						MbrBankDetails mbrBankDet = mbrBankDetEntry.getUpdatingMbrBankDetail();

						if (null != mbrBankDet) {
							mEftCode = mbrBankDet.getEftBank().getBankCode();
							mBankName = mbrBankDet.getEftBank().getBankName();
							mBranchCode = mbrBankDet.getBranch().getBranchCode();
							mBranchName = mbrBankDet.getBranch().getBranchName();
							mBankAccNo = mbrBankDet.getBankAccNo();
						}

						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_OBJID, mbrBankDetEntry.getObjid());

						if (isValueChanged(mEftCode, eEftCode))
							outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_EFT_CODE, replaceIfEmpty(eEftCode));
						if (isValueChanged(mBankName, eBankName))
							outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BANK_NAME, replaceIfEmpty(eBankName));
						if (isValueChanged(mBranchCode, eBranchCode))
							outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BRANCH_CODE, replaceIfEmpty(eBranchCode));
						if (isValueChanged(mBranchName, eBranchName))
							outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BRANCH_NAME, replaceIfEmpty(eBranchName));
						if (isValueChanged(mBankAccNo, eBankAccNo))
							outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_BANK_ACC_NO, replaceIfEmpty(eBankAccNo));

						outBag.put(PARAM_KEY_MBR_BANK_DET_ENTRY_LIST, i, PARAM_KEY_OP_TYPE, eOptype);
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
	 * mbr_issue_class_entry tablosundaki üye banka kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_ISSUE_CLASS_ENTRY
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_ISSUE_CLASS_ENTRY, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_ISSUE_CLASS_ENTRY)
	public static CSBag getMbrIssueClassEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String objid = inBag.get(PARAM_KEY_MBR_ENTRY_OID).toString();

			if (!"".equals(objid)) {
				Session session = HibernateUtil.getSession();
				
				Query<MbrIssueClassEntry> query = session.createQuery("select mice from MbrIssueClassEntry mice where mice.memberEntry.objid = :mbrEntryObjid");
				query.setParameter("mbrEntryObjid", objid);
				List<MbrIssueClassEntry> list = query.list();

				for (int i = 0; i < list.size(); i++) {
					MbrIssueClassEntry mice = list.get(i);
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_STOCK, MemberUtil.convToTrueFalse(mice.getHisseSenedi()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_MUTUAL_FUND, MemberUtil.convToTrueFalse(mice.getYatirimFonu()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_EXCHANGE_FUND_INVESTMENT, MemberUtil.convToTrueFalse(mice.getBorsaYatirimFonu()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_DIBS, MemberUtil.convToTrueFalse(mice.getDibs()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_VARANT, MemberUtil.convToTrueFalse(mice.getVarant()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_VDMK, MemberUtil.convToTrueFalse(mice.getVdk()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_PRIVATE_SEC_DEBT_TOOL, MemberUtil.convToTrueFalse(mice.getOzelSektorBorclanmaAraci()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_TEST, MemberUtil.convToTrueFalse(mice.getTest()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_OTHER, MemberUtil.convToTrueFalse(mice.getDiger()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_ELUS, MemberUtil.convToTrueFalse(mice.getElus()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_YYF, MemberUtil.convToTrueFalse(mice.getYyf()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_ENTRY_LIST, i, PARAM_KEY_DBA, MemberUtil.convToTrueFalse(mice.getDba()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * mbr_issue_class_entry tablosundaki üye banka kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_ISSUE_CLASS
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_ISSUE_CLASS, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_ISSUE_CLASS)
	public static CSBag getMbrIssueClass(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();

			if (!"".equals(mbrId)) {
				Session session = HibernateUtil.getSession();
				
				Query<MbrIssueClass> query = session.createQuery("select mic from MbrIssueClass mic where mic.member.mbrId = :mbrId");
				query.setParameter("mbrId", mbrId);
				List<MbrIssueClass> list = query.list();

				for (int i = 0; i < list.size(); i++) {
					MbrIssueClass mice = list.get(i);
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_STOCK, MemberUtil.convToTrueFalse(mice.getHisseSenedi()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_MUTUAL_FUND, MemberUtil.convToTrueFalse(mice.getYatirimFonu()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_EXCHANGE_FUND_INVESTMENT, MemberUtil.convToTrueFalse(mice.getBorsaYatirimFonu()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_DIBS, MemberUtil.convToTrueFalse(mice.getDibs()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_VARANT, MemberUtil.convToTrueFalse(mice.getVarant()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_VDMK, MemberUtil.convToTrueFalse(mice.getVdk()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_PRIVATE_SEC_DEBT_TOOL, MemberUtil.convToTrueFalse(mice.getOzelSektorBorclanmaAraci()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_TEST, MemberUtil.convToTrueFalse(mice.getTest()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_OTHER, MemberUtil.convToTrueFalse(mice.getDiger()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_ELUS, MemberUtil.convToTrueFalse(mice.getElus()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_YYF, MemberUtil.convToTrueFalse(mice.getYyf()));
					outBag.put(PARAM_KEY_MBR_ISSUE_CLASS_LIST, i, PARAM_KEY_DBA, MemberUtil.convToTrueFalse(mice.getDba()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * mbr_bank_details tablosundaki üye banka kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_MBR_BANK_DETAIL
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_MBR_BANK_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_MBR_BANK_DETAIL)
	public static CSBag getMbrBankDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String objid = inBag.get(PARAM_KEY_OBJID).toString();

			if (!"".equals(objid)) {
				Session session = HibernateUtil.getSession();

				MbrBankDetailEntry mbrBankDetEntry;
				MbrBankDetails mbrBankDetail;
				String eftCode = "";
				String bankName = "";
				String branchCode = "";
				String branchName = "";
				String bankAccNo = "";

				mbrBankDetEntry = session.get(MbrBankDetailEntry.class, objid);
				if (null != mbrBankDetEntry) {
					
					mbrBankDetail = mbrBankDetEntry.getUpdatingMbrBankDetail();
					
					if (null != mbrBankDetail) {
						eftCode    = mbrBankDetail.getEftBank().getBankCode();
						bankName   = mbrBankDetail.getEftBank().getBankName();
						branchCode = mbrBankDetail.getBranch().getBranchCode();
						branchName = mbrBankDetail.getBranch().getBranchName();
						bankAccNo  = mbrBankDetail.getBankAccNo();
					}
				}

				outBag.put(PARAM_KEY_MBR_BANK_DET_LIST, 0, PARAM_KEY_EFT_CODE, eftCode);
				outBag.put(PARAM_KEY_MBR_BANK_DET_LIST, 0, PARAM_KEY_BANK_NAME, bankName);
				outBag.put(PARAM_KEY_MBR_BANK_DET_LIST, 0, PARAM_KEY_BRANCH_CODE, branchCode);
				outBag.put(PARAM_KEY_MBR_BANK_DET_LIST, 0, PARAM_KEY_BRANCH_NAME, branchName);
				outBag.put(PARAM_KEY_MBR_BANK_DET_LIST, 0, PARAM_KEY_BANK_ACC_NO, bankAccNo);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * certificated_member_entries tablosundaki üye yetki belgesi giriş kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_CERTIFICATED_MBR_ENTRIES
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_CERTIFICATED_MBR_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_CERTIFICATED_MBR_ENTRIES)
	public static CSBag getCertificatedMbrEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrEntryOid    = inBag.get(PARAM_KEY_MBR_ENTRY_OID).toString();
			String processTypeStr = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();

			if (StringUtils.isEmpty(mbrEntryOid))
				return outBag;
			
			Session session = HibernateUtil.getSession();
			
			Query<CertifiedMemberEntry> query = session.createQuery("select me from CertifiedMemberEntry me where me.memberEntry.objid = :mbrEntryOid ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);
			List<CertifiedMemberEntry> list = query.list();

			CertifiedMemberEntry cMbrEntry;
			String eCertMbrId;
			String eCertMbrTitle;
			String eCertMbrClassCode;
			String eOptype;

			for (int i = 0; i < list.size(); i++) {

				cMbrEntry = list.get(i);

				eCertMbrId = null != cMbrEntry.getCertifiedMember() ? cMbrEntry.getCertifiedMember().getMbrId() : "";
				eCertMbrTitle = null != cMbrEntry.getCertifiedMember() ? cMbrEntry.getCertifiedMember().getTitle() : "";
				eCertMbrClassCode = null != cMbrEntry.getCertifiedMember() ? cMbrEntry.getCertifiedMember().getMemberClass().getMbrClassCode() : "";
				eOptype = cMbrEntry.getOpType();

				if (!MemberConstants.OP_TYPE_UPDATE.equals(processTypeStr)) {
					outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID, cMbrEntry.getObjid());
					outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_ID, eCertMbrId);
					outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_TITLE, eCertMbrTitle);
					outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_CLASS_CODE, eCertMbrClassCode);
					outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_OP_TYPE, eOptype);
				}
				else {
					String mCertMbrId = "";
					String mCertMbrTitle = "";
					String mCertMbrClassCode = "";

					CertifiedMember cMbr = cMbrEntry.getUpdatingCertMbr();

					if (null != cMbr) {
						mCertMbrId = cMbr.getCertifiedMember().getMbrId();
						mCertMbrTitle = cMbr.getCertifiedMember().getTitle();
						mCertMbrClassCode = cMbr.getCertifiedMember().getMemberClass().getMbrClassCode();
					}

					outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_OBJID, cMbrEntry.getObjid());

					if (isValueChanged(mCertMbrId, eCertMbrId))
						outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_ID, replaceIfEmpty(eCertMbrId));
					
					if (isValueChanged(mCertMbrTitle, eCertMbrTitle))
						outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_TITLE, replaceIfEmpty(eCertMbrTitle));
					
					if (isValueChanged(mCertMbrClassCode, eCertMbrClassCode))
						outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_CERT_MBR_CLASS_CODE, replaceIfEmpty(eCertMbrClassCode));

					outBag.put(PARAM_KEY_CERT_MBR_ENTRY_LIST, i, PARAM_KEY_OP_TYPE, eOptype);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * certificated_members tablosundaki üye yetki belgesi kayıtlarını döndürür
	 * 
	 * @param inBag serviceName: ACCOUNT_TU12_GET_CERTIFICATED_MBR
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TU12_GET_CERTIFICATED_MBR, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TU12_GET_CERTIFICATED_MBR)
	public static CSBag getCertificatedMbr(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String objid = inBag.get(PARAM_KEY_OBJID).toString();
			if (StringUtils.isEmpty(objid))
				return outBag;
			
			Session session = HibernateUtil.getSession();

			CertifiedMemberEntry cMbrEntry = session.get(CertifiedMemberEntry.class, objid);
			
			if(cMbrEntry != null) {
				CertifiedMember cMbr = cMbrEntry.getUpdatingCertMbr();

				String certMbrId = "";
				String certMbrTitle = "";
				String certMbrClassCode = "";
				if (null != cMbr) {
					certMbrId = null != cMbr.getCertifiedMember() ? cMbr.getCertifiedMember().getMbrId() : "";
					certMbrTitle = null != cMbr.getCertifiedMember() ? cMbr.getCertifiedMember().getTitle() : "";
					certMbrClassCode = null != cMbr.getCertifiedMember() ? cMbr.getCertifiedMember().getMemberClass().getMbrClassCode() : "";
				}

				outBag.put(PARAM_KEY_CERT_MBR_LIST, 0, PARAM_KEY_CERT_MBR_ID, certMbrId);
				outBag.put(PARAM_KEY_CERT_MBR_LIST, 0, PARAM_KEY_CERT_MBR_TITLE, certMbrTitle);
				outBag.put(PARAM_KEY_CERT_MBR_LIST, 0, PARAM_KEY_CERT_MBR_CLASS_CODE, certMbrClassCode);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Girilen eski ve yeni bilgilerin birbirleriyle eşit olup olmadığını kontrol eder.
	 * 
	 * @param oldValue mevcut olan değer
	 * @param newValue yeni girilen değer
	 * @return birbirlerinden farklıysa <code>true</code>, birbirleriyle aynıysa <code>false</code> döner.
	 */
	private static boolean isValueChanged(Object oldValue, Object newValue) {
		return ((null != oldValue && !oldValue.equals(newValue)) || (null != newValue && !newValue.equals(oldValue)));
	}

	/**
	 * 
	 * @param value
	 * @return
	 */
	private static String replaceIfEmpty(String value) {
		if ("".equals(value.trim()))
			return "[Boş]";
		else
			return value;
	}

	/**
	 * 
	 * @param custdClass
	 * @return
	 */
	private static String getCustdClass(String custdClass) {
		String custdClassNames = "";
		if (custdClass.contains(KSPConstants.CUSTD_CLASS_YABANCI_SAKLAMA))
			custdClassNames = custdClassNames + MBR_CUSTD_CLASS_YABANCI_SAKLAMA + " ,";
		if (custdClass.contains(KSPConstants.CUSTD_CLASS_PORTFOY_SAKLAMA))
			custdClassNames = custdClassNames + MBR_CUSTD_CLASS_PORTFOY_SAKLAMA + " ,";
		if (custdClass.contains(KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA))
			custdClassNames = custdClassNames + MBR_CUSTD_CLASS_GENEL_SAKLAMA + " ,";
		if (custdClass.contains(KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA))
			custdClassNames = custdClassNames + MBR_CUSTD_CLASS_SINIRLI_SAKLAMA + " ,";
		if (custdClass.contains(KSPConstants.CUSTD_CLASS_ELUS_SAKLAMA))
			custdClassNames = custdClassNames + MBR_CUSTD_CLASS_ELUS_SAKLAMA + " ,";
		if (custdClass.contains(KSPConstants.CUSTD_CLASS_DIGER_SAKLAMA))
			custdClassNames = custdClassNames + MBR_CUSTD_CLASS_DIGER + " ,";
		if (custdClass.contains(KSPConstants.CUSTD_CLASS_TEST_SAKLAMA))
			custdClassNames = custdClassNames + MBR_CUSTD_CLASS_TEST;
		if (custdClassNames.endsWith(","))
			custdClassNames = custdClassNames.substring(0, custdClassNames.length() - 1);

		return custdClassNames;
	}
	
	/**
	 * MBR_MIC_DEF_ENTRIES kaydı olup olmadığını döndürür
	 * 
	 * @param session
	 * @param mbrEntryOid MBR_ENTRIES objid
	 * @return result
	 * @throws KSPException
	 */
	private static boolean hasMbrMicDefEntry(String mbrEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mmd.objid from MbrMicDefEntry mmd where mmd.memberEntry.objid = :objid  ");
			query.setParameter(QUERY_PARAM_OBJID, mbrEntryOid);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	
	/**
	 * MBR_NOTE_ENTRIES kaydı olup olmadığını döndürür
	 * 
	 * @param session
	 * @param mbrEntryOid MBR_ENTRIES objid
	 * @return result
	 * @throws KSPException
	 */
	private static boolean hasMbrNoteEntry(String mbrEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select me.objid from MbrNoteEntry me where me.memberEntry.objid = :mbrEntryOid  ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	/**
	 * MBR_BANK_DETAIL_ENTRIES kaydı olup olmadığını döndürür
	 * 
	 * @param session
	 * @param mbrEntryOid MBR_ENTRIES objid
	 * @return result
	 * @throws KSPException
	 */
	private static boolean hasMbrBankDetailEntry(String mbrEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select me.objid from MbrBankDetailEntry me where me.memberEntry.objid = :mbrEntryOid ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	/**
	 * TEMP_ADDRESSES kaydı olup olmadığını döndürür
	 * 
	 * @param session
	 * @param mbrEntryOid MBR_ENTRIES objid
	 * @return result
	 * @throws KSPException
	 */
	private static boolean hasTempAddress(String mbrEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select ta.objid from TempAddress ta where ta.mbrEntry.objid = :mbrEntryOid ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * CERTIFICATED_MEMBER_ENTRIES kaydı olup olmadığını döndürür
	 * 
	 * @param session
	 * @param mbrEntryOid MBR_ENTRIES objid
	 * @return result
	 * @throws KSPException
	 */
	private static boolean hasCertMbrEntry(String mbrEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select me.objid from CertifiedMemberEntry me where me.memberEntry.objid = :mbrEntryOid ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * MBR_ISSUE_CLASS_ENTRY kaydı olup olmadığını döndürür
	 * 
	 * @param session
	 * @param mbrEntryOid MBR_ENTRIES objid
	 * @return result
	 * @throws KSPException
	 */
	private static boolean hasMbrIssueClassEntry(String mbrEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select mice.objid from MbrIssueClassEntry mice where mice.memberEntry.objid = :mbrEntryOid ");
			query.setParameter(QUERY_PARAM_MBR_ENTRY_OID, mbrEntryOid);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	private static List<MemberEntry> getMemberEntryList(String mbrId, String msgFuncOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select me from MemberEntry me where me.msgFunctionOid = :msgFuncOid ");

			if(StringUtils.isNotEmpty(mbrId))
				queryBuilder.append(" and me.mbrId = :mbrId ");

			queryBuilder.append(" and me.opStat = :opStat ");
			queryBuilder.append(" order by me.mbrId ");

			Query<MemberEntry> query = session.createQuery(queryBuilder.toString());
			query.setParameter("msgFuncOid", msgFuncOid);
			query.setParameter("opStat", MemberConstants.OP_STAT_ENTRY);
			
			if(StringUtils.isNotEmpty(mbrId))
				query.setParameter("mbrId", mbrId);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
}