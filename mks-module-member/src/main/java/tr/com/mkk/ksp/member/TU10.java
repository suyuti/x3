package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_TABLE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIC_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSAMEMBERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLASSCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_CUST_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCMEMBERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INT_AUTH_TO_PUB_OFFER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INT_TRADE_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_CONS_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_BYF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_DBA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_DIBS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_DIGER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_ELUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_HISSE_SENEDI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_OSBA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_TEST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_VARANT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_VDMK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_YATIRIM_FONU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IT_YYF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LEVERAGED_TRADE_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERSIS_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTE_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OUT_ST_EXC_TRAD_AUT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PORT_MAN_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REP_AND_REV_REPO_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_BANKA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_OFFICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRADE_BAN_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRAN_WITH_CRED_PERM_CERT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TUREV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TUREV_IAB;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPECODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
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
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberEntry;
import tr.com.mkk.ksp.member.orm.MemberStatus;
import tr.com.mkk.ksp.member.orm.MemberStatusDesc;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Üye tanımlar, günceller veya siler.
 * 
 * @author memek
 * @ex-author fseyhan
 */

@Component(name = MksComponent.Member)
public class TU10 implements KSPConstants, ErrorConstants {
	
	/**
	 * Üye tanımlar. Üyeye ait iletişim, irtibat, banka ve yetki bilgilerini oluşturur. Hesap ekranından açılamayan, üyeye ait havuz hesaplarını açar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 * @throws ParseException 
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_MEMBER_ENTRY)
	public SP newMemberEntry(SP spIn) throws KSPException, ParseException {

		String mbrId = spIn.getAsString("MEMBERCODE");
		String title = spIn.getAsString("MEMBERNAME");
		String processStatue = spIn.getAsString("PROCESS_STATUE");
		String classCode = spIn.getAsString(PARAM_KEY_CLASSCODE);
		String typeCode = spIn.getAsString(PARAM_KEY_TYPECODE);
		String citizen = spIn.getAsString("CITIZEN");
		String sectorCode = spIn.getAsString("SECTORCODE");
		String subSectorCode = spIn.getAsString("SUBSECTORCODE");
		String opMbrId = spIn.getAsString("OP_MBR_ID");
		String mkkBranchCode = spIn.getAsString("MKK_BRANCH_CODE");
		String emktBranchCode = spIn.getAsString("EMKT_BANK_BRANCH_CODE");
		String emktBankCode = spIn.getAsString("EMKT_BANK_CODE");
		String msgFuncOid = spIn.getAsString("MSG_FUNC_OID");
		String sdrUserOid = spIn.getAsString("SDR_USER_OID");
		String mbrStatusCode = spIn.getAsString("MBR_STATUS_CODE");
		String mbrStatusCodeObjid = spIn.getAsString("MBR_STATUS_DESC_SUBDESC");
		String hasOiService = spIn.getAsString("HAS_OI_ASYNC_SERVICE");
		String lei = spIn.getAsString("LEI");
		String taxNo = spIn.getAsStringNotFound(PARAM_KEY_TAX_NO);
		String taxOffice = spIn.getAsStringNotFound(PARAM_KEY_TAX_OFFICE);
		String msgOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		BigDecimal mbrShipFee = spIn.get("MBR_SHIP_FEE").toBigDecimal();
		Date mbrShipFeeDate = MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("MBR_SHIP_FEE_DATE"));

		String custdClass = "";
		if ("1".equals(spIn.get("CUSTD_CLASS_YABANCI").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_YABANCI_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_PORTFOY").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_PORTFOY_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_GENEL").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_DIGER").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_DIGER_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_TEST").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_TEST_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_SINIRLI").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_ELUS").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_ELUS_SAKLAMA + ",";
		if (custdClass.endsWith(","))
			custdClass = custdClass.substring(0, custdClass.length() - 1);

		String foreCustService = spIn.getAsString("FOREIGN_CUSTODIAN_SERVICE");
		String portMngCustCustdAuth = spIn.getAsString("PORT_MNG_CUST_CUSTD_AUTH");
		String ivrCode = spIn.getAsString("IVR_CODE");
		String mersisCode = spIn.getAsString("MERSIS_CODE");
		String hasCommitment = MemberUtil.convToYesNo(spIn.getAsString("HAS_COMMITMENT"));
		String hasFaxCommitment = MemberUtil.convToYesNo(spIn.getAsString("HAS_FAX_COMMITMENT"));
		String portal = spIn.getAsString("PORTAL");
		String financeCodeOid = !StringUtils.isEmpty(spIn.getAsString("FINANCE_CODE")) ? MemberUtil.getFinanceCodeByCodeOrOid(spIn.getAsString("FINANCE_CODE"), "").getObjid() : "";
		String mt535 = spIn.getAsString("MT535");

		int ostVersion = 0;
		if (!"".equals(spIn.getAsString("OST_VERSION")))
			ostVersion = spIn.get("OST_VERSION").toInteger();
		String faxNo1 = null;
		String faxNo2 = null;
		String faxNo3 = null;
		if ("Y".equals(hasFaxCommitment)) {
			faxNo1 = spIn.getAsString("FAX_NO1");
			faxNo2 = spIn.getAsString("FAX_NO2");
			faxNo3 = spIn.getAsString("FAX_NO3");
		}

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			if (spIn.get("CUSTD_CLASS_YABANCI").toString().equals(KSPConstants.EBML_TRUE) && !foreCustService.equals(KSPConstants.AKTIF))
				throw new KSPException(ErrorConstants.TU028_errorCode, "Saklama Türü \"Yabancı Saklama\" seçildiyse; Yetkiler tablosunda \"Yabancı Saklama Hizmeti\" alanı VAR olarak seçilmelidir.	");

			if (spIn.get("CUSTD_CLASS_PORTFOY").toString().equals(KSPConstants.EBML_TRUE) && !portMngCustCustdAuth.equals(KSPConstants.AKTIF))
				throw new KSPException(ErrorConstants.TU031_errorCode,
				        "Saklama Türü \"Portföy Saklama\" seçildiyse; Yetkiler tablosunda \"Portföy Yönetimi Müşterileri Saklama Yetkisi\" VAR olarak seçilmelidir.");

			MemberClass mClass = MemberUtil.getMemberClassFromCode(classCode);
			MemberType mType = session.get(MemberType.class, spIn.getAsString("TYPE_OID"));
			String mSectorCodeOid = MemberUtil.getSector(sectorCode).getObjid();
			String mSubSectorCodeOid = MemberUtil.getSubSector(sectorCode, subSectorCode).getObjid();
			Bank emktBank = MemberUtil.getBankByCode(emktBankCode);
			BankBranch emktBranch = MemberUtil.getBankBranchByCode(emktBankCode, emktBranchCode);
			BankBranch mkkBranch = MemberUtil.getBankBranchByCode(MKK_BANK_CODE, mkkBranchCode);
			MemberStatus memberStatus = MemberUtil.getMbrStatusByStatusCode(mbrStatusCode);
			MemberStatusDesc memberStatusDesc = (StringUtils.isBlank(mbrStatusCodeObjid)) ? null
					: (MemberStatusDesc) session.get(MemberStatusDesc.class, mbrStatusCodeObjid);

			////////////////////////////////////////////////////////////////////////////////////////////////////
			// Üye Giriş tablosunda aynı üye koduna sahip Durum kodu = GR olan
			//////////////////////////////////////////////////////////////////////////////////////////////////// başka
			//////////////////////////////////////////////////////////////////////////////////////////////////// bir
			//////////////////////////////////////////////////////////////////////////////////////////////////// kayıt
			//////////////////////////////////////////////////////////////////////////////////////////////////// olmamalıdır.
			////////////////////////////////////////////////////////////////////////////////////////////////////
			if (null != MemberUtil.getMemberEntry("", mbrId, MemberConstants.OP_STAT_ENTRY, ""))
				throw new KSPException(U075_errorCode,
						"Üye giriş tablosunda aynı üye koduna ait durum kodu 'giriş' olan başka bir kayıt olmamalıdır");

			//////////////////////////////////////////////////////////////////////////
			// Sistemde aynı üye koduna sahip başka bir üye tanımlı olmamalıdır.
			//////////////////////////////////////////////////////////////////////////
			if (MemberUtil.getMember(mbrId) != null) {
				throw new KSPException(U013_errorCode, "Sistemde aynı üye koduna sahip başka bir üye tanımlı olmamalıdır.");
			}

			//////////////////////////////////////////////////////////////////////////
			// Üye ünvan bilgisi bildirim için gerekli özel karakterleri
			////////////////////////////////////////////////////////////////////////// içermemelidir.
			//////////////////////////////////////////////////////////////////////////
			if (!isTitleValid(title))
				throw new KSPException(U086_errorCode, "Üye ünvanında <,>,& karakterleri bulunmamalıdır");

			SP spControl = new SP();
			spControl.put("MBR_ID", mbrId);
			spControl.put("MBR_TYPE_CODE", typeCode);
			spControl.put("OP_MBR_ID", opMbrId);
			spControl.put("IVR_CODE", ivrCode);
			spControl.put("OST_VERSION", ostVersion);
			spControl.put("MERSIS_CODE", mersisCode);

			MemberUtil.controlNewMember(spControl, mClass, mType, mSectorCodeOid, mSubSectorCodeOid, emktBranch, mkkBranch);
			String opMbrIdOid = StringUtils.isNotEmpty(opMbrId) ? MemberUtil.getMember(opMbrId).getObjid() : "";

			String aloMkkKodu = Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_ALO_MKK_CODE_TU10")).toString();
			if (StringUtils.isNotBlank(lei))
				checkLei(lei, null, spIn.getAsString("MESSAGE_OID"));

			MemberEntry mbrEntry = newMemberEntry(mbrId, title, citizen, "", processStatue, hasCommitment, hasFaxCommitment, faxNo1,
					faxNo2, faxNo3,
					foreCustService, mkkBranch,
					emktBank, emktBranch, opMbrIdOid, mClass, mType, mSectorCodeOid, mSubSectorCodeOid, aloMkkKodu, ivrCode, mersisCode, sdrUserOid,
					msgFuncOid, "", ostVersion,
					portMngCustCustdAuth, memberStatus, memberStatusDesc, custdClass, "", portal, spIn, financeCodeOid, "", mt535,
			        hasOiService, lei, taxNo, taxOffice, msgOid, mbrShipFee, mbrShipFeeDate);

			setMbrNoteEntryForEntry(spIn, mbrEntry);
			setMbrMicDefEntryForEntry(spIn, mbrEntry);
			setMbrBankDetailEntryForEntry(spIn, mbrEntry);
			setCertMbrEntryForEntry(spIn, mbrEntry);
			setMbrIssueClassEntryForEntry(spIn, mbrEntry);
			
			session.flush();

			spIn.put("TYPE", KSPConstants.UYE);
			spIn.put("ERROR_CODE", _0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);

			return spIn;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spIn;
	}

	private void checkLei(String lei, String mbrId, String msgOid) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> querySecLei = session.createQuery("select 1 from MemberEntry as mbrE where mbrE.opStat in ( :opStat1, :opStat3 ) and mbrE.lei= :lei ");
			querySecLei.setParameter("opStat1", MemberConstants.OP_STAT_ENTRY);
			querySecLei.setParameter("opStat3", MemberConstants.OP_STAT_GN);
			querySecLei.setParameter("lei", lei);
			// SECURITY_ENTRIES tablosundaki ilgili kayda ISIN_MIC bilgileri de atılır
			if (!querySecLei.list().isEmpty()) {
				throw new KSPException(ErrorConstants.TM16_errorCode,
				        "Giriş yapılan kayıt için LEI kodu farklı bir kayıtta GR veya GN durumunda bulunmamalıdır.");
			}

			String queryStr = "select mbr from Member as mbr  where mbr.lei = :lei  ";
			if (!StringUtils.isBlank(mbrId))
				queryStr += "  and mbr.mbrId != :mbrId ";
			Query<?> queryLei = session.createQuery(queryStr);
			queryLei.setParameter("lei", lei);
			if (!StringUtils.isBlank(mbrId))
				queryLei.setParameter("mbrId", mbrId);
			if (!queryLei.list().isEmpty()) {// AS44 Bu sicil numarasına ait GrossSettlementInvestors tablosunda başka bir kayıt bulunmaktadır
				throw new KSPException(ErrorConstants.TM14_errorCode, "Girilen LEI kodu başka bir kayıtta bulunmaktadır.");
			}

				SP leiSP = new SP();
				leiSP.setServiceName(MksServiceEnum.COMMONS_VALIDATE_LEI_FROM_API);
				leiSP.put("LEI", lei);
				leiSP.put("MBR_ID", mbrId);
				leiSP.put("MESSAGE_OID", msgOid);
				ServiceExecuter.execute(leiSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	/**
	 * Üyeye ait temel bilgilerin yanısıra iletişim, irtibat, banka ve yetki bilgilerini günceller. Üyede açılmış olması gereken havuz hesaplarını kontrol eder, tanımlı olmayanları açar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 * @throws ParseException 
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MEMBER_ENTRY)
	public SP updateMemberEntry(SP spIn) throws KSPException, ParseException {

		String mbrId = spIn.getAsString("MEMBERCODE");
		String title = spIn.getAsString("MEMBERNAME");
		String processStatue = spIn.getAsString("PROCESS_STATUE");
		String classCode = spIn.getAsString(PARAM_KEY_CLASSCODE);
		String typeCode = spIn.getAsString(PARAM_KEY_TYPECODE);
		String citizen = spIn.getAsString("CITIZEN");
		String sectorCode = spIn.getAsString("SECTORCODE");
		String subSectorCode = spIn.getAsString("SUBSECTORCODE");
		String opMbrId = spIn.getAsString("OP_MBR_ID");
		String aloMkkKodu = spIn.getAsString("ALO_MKK_KODU");
		String foreCustService = spIn.getAsString("FOREIGN_CUSTODIAN_SERVICE");
		String portMngCustCustdAuth = spIn.getAsString("PORT_MNG_CUST_CUSTD_AUTH");
		String ivrCode = spIn.getAsString("IVR_CODE");
		String mersisCode = spIn.getAsString("MERSIS_CODE");
		String hasCommitment = MemberUtil.convToYesNo(spIn.getAsString("HAS_COMMITMENT"));
		String hasFaxCommitment = MemberUtil.convToYesNo(spIn.getAsString("HAS_FAX_COMMITMENT"));
		String financeCodeOid = !StringUtils.isEmpty(spIn.getAsString("FINANCE_CODE")) ? MemberUtil.getFinanceCodeByCodeOrOid(spIn.getAsString("FINANCE_CODE"), "").getObjid() : "";
		BigDecimal mbrShipFee = spIn.get("MBR_SHIP_FEE").toBigDecimal();
		Date mbrShipFeeDate = MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString("MBR_SHIP_FEE_DATE"));
		
		int ostVersion = 0;
		if (!"".equals(spIn.getAsString("OST_VERSION")))
			ostVersion = spIn.get("OST_VERSION").toInteger();
		
		String faxNo1 = null;
		String faxNo2 = null;
		String faxNo3 = null;
		String mkkBranchCode = spIn.getAsString("MKK_BRANCH_CODE");
		String emktBranchCode = spIn.getAsString("EMKT_BANK_BRANCH_CODE");
		String emktBankCode = spIn.getAsString("EMKT_BANK_CODE");
		String lei = spIn.getAsString("LEI");
		String taxNo = spIn.getAsStringNotFound(PARAM_KEY_TAX_NO);
		String taxOffice = spIn.getAsStringNotFound(PARAM_KEY_TAX_OFFICE);
		String msgOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);

		if ("Y".equals(hasFaxCommitment)) {
			faxNo1 = spIn.getAsString("FAX_NO1");
			faxNo2 = spIn.getAsString("FAX_NO2");
			faxNo3 = spIn.getAsString("FAX_NO3");
		}

		String custdClass = "";
		if ("1".equals(spIn.get("CUSTD_CLASS_YABANCI").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_YABANCI_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_PORTFOY").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_PORTFOY_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_GENEL").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_GENEL_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_DIGER").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_DIGER_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_TEST").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_TEST_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_SINIRLI").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_SINIRLI_SAKLAMA + ",";
		if ("1".equals(spIn.get("CUSTD_CLASS_ELUS").toString()))
			custdClass = custdClass + KSPConstants.CUSTD_CLASS_ELUS_SAKLAMA + ",";
		if (custdClass.endsWith(","))
			custdClass = custdClass.substring(0, custdClass.length() - 1);

		String msgFuncOid = spIn.getAsString("MSG_FUNC_OID");
		String sdrUserOid = spIn.getAsString("SDR_USER_OID");
		String mbrStatusCode = spIn.getAsString("MBR_STATUS_CODE");
		String mbrStatusCodeObjid = spIn.getAsString("MBR_STATUS_DESC_SUBDESC");
		String portal = spIn.getAsString("PORTAL");
		String mt535 = spIn.getAsString("MT535");
		String hasOiService = spIn.getAsString("HAS_OI_ASYNC_SERVICE");

		try {
			Session session = HibernateUtil.getSession();
			Member member = MemberUtil.getMember(mbrId);

			////////////////////////////////////////////////////////////////////////////////////////////////////
			// Üye Giriş tablosunda aynı üye koduna sahip Durum kodu = GR olan
			//////////////////////////////////////////////////////////////////////////////////////////////////// başka
			//////////////////////////////////////////////////////////////////////////////////////////////////// bir
			//////////////////////////////////////////////////////////////////////////////////////////////////// kayıt
			//////////////////////////////////////////////////////////////////////////////////////////////////// olmamalıdır.
			////////////////////////////////////////////////////////////////////////////////////////////////////
			if (null != MemberUtil.getMemberEntry("", mbrId, MemberConstants.OP_STAT_ENTRY, ""))
				throw new KSPException(U075_errorCode,
						"Üye giriş tablosunda aynı üye koduna ait durum kodu 'giriş' olan başka bir kayıt olmamalıdır");

			if (spIn.get("CUSTD_CLASS_YABANCI").toString().equals(KSPConstants.EBML_TRUE) && !foreCustService.equals(KSPConstants.AKTIF))
				throw new KSPException(ErrorConstants.TU028_errorCode, "Saklama Türü \"Yabancı Saklama\" seçildiyse; Yetkiler tablosunda \"Yabancı Saklama Hizmeti\" alanı VAR olarak seçilmelidir.	");

			if (spIn.get("CUSTD_CLASS_PORTFOY").toString().equals(KSPConstants.EBML_TRUE) && !portMngCustCustdAuth.equals(KSPConstants.AKTIF))
				throw new KSPException(ErrorConstants.TU031_errorCode,
				        "Saklama Türü \"Portföy Saklama\" seçildiyse; Yetkiler tablosunda \"Portföy Yönetimi Müşterileri Saklama Yetkisi\" VAR olarak seçilmelidir.");

			MemberClass mClass = MemberUtil.getMemberClassFromCode(classCode);
			MemberType mType = session.get(MemberType.class, spIn.getAsString("TYPE_OID"));
			String mSectorCodeOid = MemberUtil.getSector(sectorCode).getObjid();
			String mSubSectorCodeOid = MemberUtil.getSubSector(sectorCode, subSectorCode).getObjid();
			Bank emktBank = MemberUtil.getBankByCode(emktBankCode);
			BankBranch emktBranch = MemberUtil.getBankBranchByCode(emktBankCode, emktBranchCode);
			BankBranch mkkBranch = MemberUtil.getBankBranchByCode(MKK_BANK_CODE, mkkBranchCode);
			MemberStatus memberStatus = MemberUtil.getMbrStatusByStatusCode(mbrStatusCode);
			MemberStatusDesc memberStatusDesc = (StringUtils.isBlank(mbrStatusCodeObjid)) ? null : session.get(MemberStatusDesc.class, mbrStatusCodeObjid);

			SP spControl = new SP();
			spControl.put("MBR_ID", mbrId);
			spControl.put("MBR_TYPE_CODE", typeCode);
			spControl.put("OP_MBR_ID", opMbrId);
			spControl.put("ALO_MKK_KODU", aloMkkKodu);
			spControl.put("IVR_CODE", ivrCode);
			spControl.put("MERSIS_CODE", mersisCode);
			spControl.put("OST_VERSION", ostVersion);

			//////////////////////////////////////////////////////////////////////////
			// Üye ünvan bilgisi bildirim için gerekli özel karakterleri
			////////////////////////////////////////////////////////////////////////// içermemelidir.
			//////////////////////////////////////////////////////////////////////////
			if (!isTitleValid(title))
				throw new KSPException(U086_errorCode, "Üye ünvanında <,>,& karakterleri bulunmamalıdır");

			MemberUtil.controlUpdateMember(spControl, member, mClass, mType, mSectorCodeOid, mSubSectorCodeOid, emktBranch, mkkBranch);
			String opMbrIdOid = StringUtils.isNotEmpty(opMbrId) ? MemberUtil.getMember(opMbrId).getObjid() : "";
			if (StringUtils.isNotBlank(lei))
				checkLei(lei, mbrId, spIn.getAsString("MESSAGE_OID"));

			MemberEntry mbrEntry = newMemberEntry(mbrId, title, citizen, "", processStatue, hasCommitment, hasFaxCommitment, faxNo1,
					faxNo2, faxNo3,
					foreCustService, mkkBranch,
					emktBank, emktBranch, opMbrIdOid, mClass, mType, mSectorCodeOid, mSubSectorCodeOid, aloMkkKodu, ivrCode, mersisCode, sdrUserOid,
					msgFuncOid, "", ostVersion,
					portMngCustCustdAuth, memberStatus, memberStatusDesc, custdClass, "", portal, spIn, financeCodeOid, "", mt535,
			        hasOiService, lei, taxNo, taxOffice, msgOid, mbrShipFee, mbrShipFeeDate);

			setMbrNoteEntryForUpdate(member.getObjid(), spIn, mbrEntry);
			setMbrMicDefEntryForUpdate(member.getObjid(), spIn, mbrEntry);
			setMbrBankDetailEntryForUpdate(member.getObjid(), spIn, mbrEntry);
			setCertMbrEntryForUpdate(member.getObjid(), spIn, mbrEntry);
			setMbrIssueClassEntryForUpdate(member.getObjid(), spIn, mbrEntry);
			
			session.flush();

			spIn.put("TYPE", KSPConstants.UYE);
			spIn.put("ERROR_CODE", _0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);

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
	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_MEMBER_ENTRY)
	public SP deleteMemberEntry(SP spIn) throws KSPException {
		String mbrId = spIn.getAsString("MEMBERCODE");
		String title;
		String processStatue;
		String countryCodeOid;
		String opMbrIdOid;
		String aloMkkKodu;
		String foreCustService;
		String portMngCustCustdAuth;
		String ivrCode;
		String mersisCode;
		String hasCommitment;
		String hasFaxCommitment;
		String faxNo1 = null;
		String faxNo2 = null;
		String faxNo3 = null;
		String custdClass = null;
		String portal = null;
		int ostVersion;
		String taxNo;
		String taxOffice;
		BigDecimal mbrShipFee;
		Date mbrShipFeeDate;

		String msgOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
		String msgFuncOid = spIn.getAsString("MSG_FUNC_OID");
		String sdrUserOid = spIn.getAsString("SDR_USER_OID");
		String cancelComment = spIn.getAsString("UYE_IPTAL_NEDENI");
		String financeCodeOid = !StringUtils.isEmpty(spIn.getAsString("FINANCE_CODE")) ? MemberUtil.getFinanceCodeByCodeOrOid(spIn.getAsString("FINANCE_CODE"), "").getObjid() : "";
		try {
			Session session = HibernateUtil.getSession();

			Member member = MemberUtil.getMember(mbrId);
			title = member.getTitle();
			processStatue = member.getMbrOpStat();
			countryCodeOid = member.getCountryCodeOid();
			opMbrIdOid = member.getOpMbrIdOid();
			aloMkkKodu = member.getAloMkkKodu();
			foreCustService = member.getYabanciSaklamaHizmeti();
			portMngCustCustdAuth = member.getPortMngCustCustdAuth();
			ivrCode = member.getIvrCode();
			mersisCode = member.getMersisCode();
			hasCommitment = member.getHasCommitment();
			hasFaxCommitment = member.getHasFaxCommitment();
			faxNo1 = member.getFaxNo1();
			faxNo2 = member.getFaxNo2();
			faxNo3 = member.getFaxNo3();
			custdClass = member.getCustdClass();
			ostVersion = member.getOstVersion();
			portal = member.getPortal();
			taxNo = member.getTaxNo();
			taxOffice = member.getTaxoffice();
			mbrShipFee = member.getMemberShipFee();
			mbrShipFeeDate = member.getMemberShipFeeDate();


			////////////////////////////////////////////////////////////////////////////////////////////////////
			// Üye Giriş tablosunda aynı üye koduna sahip Durum kodu = GR olan
			//////////////////////////////////////////////////////////////////////////////////////////////////// başka
			//////////////////////////////////////////////////////////////////////////////////////////////////// bir
			//////////////////////////////////////////////////////////////////////////////////////////////////// kayıt
			//////////////////////////////////////////////////////////////////////////////////////////////////// olmamalıdır.
			////////////////////////////////////////////////////////////////////////////////////////////////////
			if (null != MemberUtil.getMemberEntry("", mbrId, MemberConstants.OP_STAT_ENTRY, ""))
				throw new KSPException(U075_errorCode,
						"Üye giriş tablosunda aynı üye koduna ait durum kodu 'giriş' olan başka bir kayıt olmamalıdır");

			MemberClass mClass = member.getMemberClass();
			MemberType mType = member.getMemberType();
			Bank emktBank = null;
			BankBranch emktBranch = null;
			BankBranch mkkBranch = null;
			if (member.getEmktBank() != null)
				emktBank = member.getEmktBank();
			if (member.getEmktBankBrach() != null)
				emktBranch = member.getEmktBankBrach();
			if (member.getMkkBankBrach() != null)
				mkkBranch = member.getMkkBankBrach();
			MemberStatus memberStatus = member.getMemberStatus();
			MemberStatusDesc memberStatusDesc = member.getMemberStatusDesc();

			MemberUtil.controlDeleteMember(member);

			newMemberEntry(mbrId, title, "", countryCodeOid, processStatue, hasCommitment, hasFaxCommitment, faxNo1, faxNo2, faxNo3,
					foreCustService, mkkBranch,
					emktBank, emktBranch, opMbrIdOid, mClass, mType, member.getSector().getObjid(), member.getSubSector().getObjid(), aloMkkKodu,
					ivrCode, mersisCode, sdrUserOid, msgFuncOid, cancelComment, ostVersion,
					portMngCustCustdAuth, memberStatus, memberStatusDesc, custdClass, "", portal, spIn, financeCodeOid, "", member.getMt535(),
			        member.getHasOiAsyncService(), member.getLei(), taxNo, taxOffice, msgOid, mbrShipFee, mbrShipFeeDate);

			session.flush();

			spIn.put("TYPE", KSPConstants.UYE);
			spIn.put("ERROR_CODE", _0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(spIn);

			return spIn;
		}
		catch (KSPException e) {
			spIn.put("TYPE", KSPConstants.UYE);
			spIn.put("ERROR_CODE", e.getCode());
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spIn;
	}
	
	// ---------------------------------------------------------------------- SETTER METHODS ------------------------------------------------------------------
	
	/**
	 * 
	 * @param mbrIdOid
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrMicDefEntryForUpdate(String mbrIdOid, SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String classCode = spIn.getAsString(PARAM_KEY_CLASSCODE);
			String typeCode  = spIn.getAsString(PARAM_KEY_TYPECODE);
			int count        = spIn.getSize(PARAM_KEY_AUTH_TABLE);

			// Üye türü "araci kuruluş" ve üye tipi "aracı kurum" ise en az bir  mic'de alim satim yetkisi olmalidir.
			if (classCode.equals(ARACI_KURULUS) && typeCode.equals(ARACI_KURUM)) {
				boolean exists = false;
				for (int i = 0; i < count; i++) {
					if (spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_INT_TRADE_AUTH).equals("Y"))
						exists = true;
				}
				if (!exists && mbrEntry.getMemberStatus().getMbrStatusCode().equals(MEMBER_STATUS_ACTIVE)) {
					throw new KSPException(U047_errorCode, "Aracı kurumların en az bir MIC'de 'Alım Satım Aracılık' yetkisi olmalıdır.");
				}
			}
			
			// U089
			checkAuthTableCount(spIn);
			
			Query<MbrMicDef> query = session.createQuery("select mmd from MbrMicDef mmd where mmd.member.objid = :mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			List<MbrMicDef> list = query.list();
			
			MbrMicDef mbrMicDef;
			for (int i = 0; i < list.size(); i++) {
				mbrMicDef = list.get(i);
				boolean exists = false;
				for (int j = 0; j < count; j++) {
					if (mbrMicDef.getObjid().equals(spIn.getAsString(PARAM_KEY_AUTH_TABLE, j, PARAM_KEY_OBJID))) {
						exists = true;
						break;
					}
				}
				
				if (!exists) {
					MbrMicDefEntry mbrMicDefEntry = new MbrMicDefEntry();
					mbrMicDefEntry.setMemberEntry(mbrEntry);
					mbrMicDefEntry.setMicOid("");
					mbrMicDefEntry.setBanStat("");
					mbrMicDefEntry.setTradeAuth("");
					mbrMicDefEntry.setOtcTradeAuth("");
					mbrMicDefEntry.setPublicOfferingAuth("");
					mbrMicDefEntry.setMarginTradingPerm("");
					mbrMicDefEntry.setPortfolioMngAuth("");
					mbrMicDefEntry.setRepoRvrepoAuth("");
					mbrMicDefEntry.setFutureOptVOBASAuth("");
					mbrMicDefEntry.setFutureOptIABAuth("");
					mbrMicDefEntry.setLeveragedTradeAuth("");
					mbrMicDefEntry.setChMbrCode("");
					mbrMicDefEntry.setExchMbrCode("");
					mbrMicDefEntry.setOpType(MemberConstants.OPTYPE_SILME);
					mbrMicDefEntry.setUpdatingMbrMicDef(mbrMicDef);
					
					EntityUtil.saveOrUpdateEntity(mbrMicDefEntry);
				}
			}
			
			query = session.createQuery("select mbrMicDef from MbrMicDef mbrMicDef where mbrMicDef.objid = :mbrMicDefOid ");
			
			String mic;
			HashSet<String> setMic = new HashSet<>();
			for (int i = 0; i < count; i++) {
				mic = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC);
				setMic.add(mic);
			}
			
			if (count != setMic.size())
				throw new KSPException(U035_errorCode, "Sistemde MIC kodu bazında üye koduna ait yalnızca bir kayıt bulunabilir.");
			
			if (typeCode.equals(TAKAS)) {
				for (int i = 0; i < count; i++) {
					String micCode = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC);
					MemberUtil.validateMbrMicDef(mbrEntry.getMbrId(), MemberUtil.getMicOid(micCode), "", "");
				}
			}
			
			String mbrMicDefOid; 
			String micCode; 
			String intTrdAuth; 
			String outStExcTrdAuth; 
			String intAuthToPub; 
			String tranWithCredPermCert; 
			String portManAuth; 
			String ecCustAuth;
			String repAndRevRepoAuth;
			String vadeliIslemVOBAS;
			String vadeliIslemIAB;
			String invConsAuth;
			String leveragedTradeAuth;
			String borsaMemberCode;
			String takasMemberCode;
			String tradeBanStatus;
			for (int i = 0; i < count; i++) {
				mbrMicDefOid         = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_OBJID);
				micCode              = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC);
				intTrdAuth           = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_INT_TRADE_AUTH);
				outStExcTrdAuth      = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_OUT_ST_EXC_TRAD_AUT);
				intAuthToPub         = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_INT_AUTH_TO_PUB_OFFER);
				tranWithCredPermCert = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_TRAN_WITH_CRED_PERM_CERT);
				portManAuth          = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_PORT_MAN_AUTH);
				repAndRevRepoAuth    = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_REP_AND_REV_REPO_AUTH);
				vadeliIslemVOBAS     = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_TUREV);
				vadeliIslemIAB       = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_TUREV_IAB);
				invConsAuth          = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_INV_CONS_AUTH);
				leveragedTradeAuth   = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_LEVERAGED_TRADE_AUTH);
				borsaMemberCode      = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_BORSAMEMBERCODE);
				takasMemberCode      = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_EXCMEMBERCODE);
				tradeBanStatus       = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_TRADE_BAN_STATUS);
				ecCustAuth           = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_EC_CUST_AUTH);

				if ("".equals(takasMemberCode) || "".equals(borsaMemberCode))
					throw new KSPException(U033_errorCode, "Takas ve borsa kodu alanları boş olmamalıdır.");

				MemberUtil.validateMbrMicDef(mbrEntry.getMbrId(), MemberUtil.getMicOid(micCode), borsaMemberCode, takasMemberCode);

				query.setParameter("mbrMicDefOid", mbrMicDefOid);
				list = query.list();
				
				if (!list.isEmpty()) {
					mbrMicDef = list.get(0);
					if (null != mbrMicDef) {
						String mmdMicOid = null != mbrMicDef.getMicOid() ? mbrMicDef.getMicOid() : "";
						String mmdBanStat = null != mbrMicDef.getBanStat() ? mbrMicDef.getBanStat() : "";
						String mmdTradeAuth = null != mbrMicDef.getTradeAuth() ? mbrMicDef.getTradeAuth() : "";
						String mmdOtcTradeAuth = null != mbrMicDef.getOtcTradeAuth() ? mbrMicDef.getOtcTradeAuth() : "";
						String mmdPOffAuth = null != mbrMicDef.getPublicOfferingAuth() ? mbrMicDef.getPublicOfferingAuth() : "";
						String mmdTradePerm = null != mbrMicDef.getMarginTradingPerm() ? mbrMicDef.getMarginTradingPerm() : "";
						String mmdPMngAuth = null != mbrMicDef.getPortfolioMngAuth() ? mbrMicDef.getPortfolioMngAuth() : "";
						String mmdRRvRAuth = null != mbrMicDef.getRepoRvrepoAuth() ? mbrMicDef.getRepoRvrepoAuth() : "";
						String mmdVobasAuth = null != mbrMicDef.getFutureOptVOBASAuth() ? mbrMicDef.getFutureOptVOBASAuth() : "";
						String mmdIABAuth = null != mbrMicDef.getFutureOptIABAuth() ? mbrMicDef.getFutureOptIABAuth() : "";
						String mmdInvConsAuth = null != mbrMicDef.getYatirimDanismanligiYetkisi() ? mbrMicDef.getYatirimDanismanligiYetkisi() : "";
						String mmdleveragedTradeAuth = null != mbrMicDef.getLeveragedTradeAuth() ? mbrMicDef.getLeveragedTradeAuth() : "";
						String mmdChMbrCode = null != mbrMicDef.getChMbrCode() ? mbrMicDef.getChMbrCode() : "";
						String mmdExchMbrCode = null != mbrMicDef.getExchMbrCode() ? mbrMicDef.getExchMbrCode() : "";
						String mmEcCustAuth = null != mbrMicDef.getEcCustAuth() ? mbrMicDef.getEcCustAuth() : "";

						if (!(StringUtils.equals(MemberUtil.getMicOid(micCode), mmdMicOid) && tradeBanStatus.equals(mmdBanStat)
						        && intTrdAuth.equals(mmdTradeAuth) && outStExcTrdAuth.equals(mmdOtcTradeAuth) && intAuthToPub.equals(mmdPOffAuth)
						        && tranWithCredPermCert.equals(mmdTradePerm) && portManAuth.equals(mmdPMngAuth)
						        && repAndRevRepoAuth.equals(mmdRRvRAuth)
						        && vadeliIslemVOBAS.equals(mmdVobasAuth) && vadeliIslemIAB.equals(mmdIABAuth) && invConsAuth.equals(mmdInvConsAuth)
						        && leveragedTradeAuth.equals(mmdleveragedTradeAuth) && borsaMemberCode.equals(mmdChMbrCode)
						        && ecCustAuth.equals(mmEcCustAuth)
						        && takasMemberCode.equals(mmdExchMbrCode))) {

							MbrMicDefEntry mbrMicDefEntry = new MbrMicDefEntry();
							mbrMicDefEntry.setMemberEntry(mbrEntry);
							mbrMicDefEntry.setMicOid(MemberUtil.getMicOid(micCode));
							mbrMicDefEntry.setBanStat(tradeBanStatus);
							mbrMicDefEntry.setTradeAuth(intTrdAuth);
							mbrMicDefEntry.setOtcTradeAuth(outStExcTrdAuth);
							mbrMicDefEntry.setPublicOfferingAuth(intAuthToPub);
							mbrMicDefEntry.setMarginTradingPerm(tranWithCredPermCert);
							mbrMicDefEntry.setPortfolioMngAuth(portManAuth);
							mbrMicDefEntry.setRepoRvrepoAuth(repAndRevRepoAuth);
							mbrMicDefEntry.setFutureOptVOBASAuth(vadeliIslemVOBAS);
							mbrMicDefEntry.setFutureOptIABAuth(vadeliIslemIAB);
							mbrMicDefEntry.setYatirimDanismanligiYetkisi(invConsAuth);
							mbrMicDefEntry.setLeveragedTradeAuth(leveragedTradeAuth);
							mbrMicDefEntry.setChMbrCode(borsaMemberCode);
							mbrMicDefEntry.setExchMbrCode(takasMemberCode);
							mbrMicDefEntry.setEcCustAuth(ecCustAuth);
							mbrMicDefEntry.setUpdatingMbrMicDef(mbrMicDef);
							mbrMicDefEntry.setOpType(MemberConstants.OPTYPE_GUNCELLEME);
							
							EntityUtil.saveOrUpdateEntity(mbrMicDefEntry);
						}
					}
				}
				else {
					MbrMicDefEntry mbrMicDefEntry = new MbrMicDefEntry();
					mbrMicDefEntry.setMemberEntry(mbrEntry);
					mbrMicDefEntry.setMicOid(MemberUtil.getMicOid(micCode));
					mbrMicDefEntry.setBanStat(tradeBanStatus);
					mbrMicDefEntry.setTradeAuth(intTrdAuth);
					mbrMicDefEntry.setOtcTradeAuth(outStExcTrdAuth);
					mbrMicDefEntry.setPublicOfferingAuth(intAuthToPub);
					mbrMicDefEntry.setMarginTradingPerm(tranWithCredPermCert);
					mbrMicDefEntry.setPortfolioMngAuth(portManAuth);
					mbrMicDefEntry.setRepoRvrepoAuth(repAndRevRepoAuth);
					mbrMicDefEntry.setFutureOptVOBASAuth(vadeliIslemVOBAS);
					mbrMicDefEntry.setFutureOptIABAuth(vadeliIslemIAB);
					mbrMicDefEntry.setYatirimDanismanligiYetkisi(invConsAuth);
					mbrMicDefEntry.setLeveragedTradeAuth(leveragedTradeAuth);
					mbrMicDefEntry.setChMbrCode(borsaMemberCode);
					mbrMicDefEntry.setExchMbrCode(takasMemberCode);
					mbrMicDefEntry.setEcCustAuth(ecCustAuth);
					mbrMicDefEntry.setOpType(MemberConstants.OPTYPE_GIRIS);
					
					EntityUtil.saveOrUpdateEntity(mbrMicDefEntry);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 *
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setCertMbrEntryForUpdate(String mbrIdOid, SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			int count = spIn.getSize(PARAM_KEY_CERT_TABLE);
			Query<CertifiedMember> query = session.createQuery("select cMbr from CertifiedMember cMbr  where cMbr.member.objid = :mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			List<CertifiedMember> list = query.list();
			for (CertifiedMember cMbr : list) {
				boolean exists = false;
				for (int j = 0; j < count; j++) {
					if (cMbr.getObjid().equals(spIn.getAsString(PARAM_KEY_CERT_TABLE, j, PARAM_KEY_OBJID))) {
						exists = true;
						break;
					}
				}
				
				if (!exists)
					createNewCertifiedMemberEntry(mbrEntry, null, cMbr, MemberConstants.OPTYPE_SILME);
			}
			
			query = session.createQuery("select cMbr from CertifiedMember cMbr where cMbr.objid = :mbrIdOid ");

			CertifiedMember cMbr;
			for (int i = 0; i < count; i++) {
				String cMbrOid   = spIn.getAsString(PARAM_KEY_CERT_TABLE, i, PARAM_KEY_OBJID);
				String certMbrId = spIn.getAsString(PARAM_KEY_CERT_TABLE, i, PARAM_KEY_CERT_MBR_ID);
				Member certifiedMember = MemberUtil.getMember(certMbrId);
				if (!IHRACCI.equals(mbrEntry.getMemberClass().getMbrClassCode()))
					throw new KSPException(U070_errorCode, "Fiziki teslim yetki belgesi veren üye türü ihraççı olmalıdır");

				query.setParameter(QUERY_PARAM_MBR_ID_OID, cMbrOid);
				
				list = query.list();
				if (!list.isEmpty()) {
					cMbr = list.get(0);
					String cmMbrId = null != cMbr.getCertifiedMember() ? cMbr.getCertifiedMember().getMbrId() : "";
					if (!certifiedMember.getMbrId().equals(cmMbrId))
						createNewCertifiedMemberEntry(mbrEntry, certifiedMember, cMbr, MemberConstants.OPTYPE_GUNCELLEME);
				}
				else {
					createNewCertifiedMemberEntry(mbrEntry, certifiedMember, null, MemberConstants.OPTYPE_GIRIS);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	private static void setMbrNoteEntryForEntry(SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			for (int i = 0; i < spIn.getSize(PARAM_KEY_NOTE_TABLE); i++)
				createNewMbrNoteEntry(mbrEntry, spIn.getAsString(PARAM_KEY_NOTE_TABLE, i, PARAM_KEY_NOTE_DATE), spIn.getAsString(PARAM_KEY_NOTE_TABLE, i, PARAM_KEY_NOTE), MemberConstants.OPTYPE_GIRIS);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrNoteEntryForUpdate(String mbrIdOid, SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			int noteCount = spIn.getSize(PARAM_KEY_NOTE_TABLE);
			
			Query<MbrNote> query = session.createQuery("select mbrNote from MbrNote mbrNote where mbrNote.member.objid = :mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			List<MbrNote> list = query.list();

			for (MbrNote mNote : list) {
				boolean exists = false;
				for (int j = 0; j < noteCount; j++) {
					if (mNote.getObjid().equals(spIn.getAsString(PARAM_KEY_NOTE_TABLE, j, PARAM_KEY_OBJID))) {
						exists = true;
						break;
					}
				}
				
				if (!exists)
					createNewMbrNoteEntry(mbrEntry, "", "", MemberConstants.OPTYPE_SILME);
			}
			
			String noteDate;
			String noteText;
			String mbrNoteOid;
			MbrNote mNote;
			for (int i = 0; i < noteCount; i++) {
				mbrNoteOid = spIn.getAsString(PARAM_KEY_NOTE_TABLE, i, PARAM_KEY_OBJID);
				noteDate   = spIn.getAsString(PARAM_KEY_NOTE_TABLE, i, PARAM_KEY_NOTE_DATE);
				noteText   = spIn.getAsString(PARAM_KEY_NOTE_TABLE, i, PARAM_KEY_NOTE);

				mNote = session.get(MbrNote.class, mbrNoteOid);
				
				if (mNote != null) {
					String mNoteNoteDate = null != mNote.getNoteDate() ? mNote.getNoteDate() : "";
					String mNoteNoteText = null != mNote.getNoteText() ? mNote.getNoteText() : "";
					
					if (!(noteDate.equals(mNoteNoteDate) && noteText.equals(mNoteNoteText)))
						createNewMbrNoteEntry(mbrEntry, mNoteNoteDate, noteText, MemberConstants.OPTYPE_GUNCELLEME);
				}
				else
					createNewMbrNoteEntry(mbrEntry, noteDate, noteText, MemberConstants.OPTYPE_GIRIS);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	private static void setMbrIssueClassEntryForEntry(SP spIn, MemberEntry mbrEntry) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			MbrIssueClassEntry mIssueClassEntry = new MbrIssueClassEntry();
			mIssueClassEntry.setMemberEntry(mbrEntry);
			mIssueClassEntry.setHisseSenedi(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_HISSE_SENEDI)));
			mIssueClassEntry.setYatirimFonu(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_YATIRIM_FONU)));
			mIssueClassEntry.setBorsaYatirimFonu(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_BYF)));
			mIssueClassEntry.setDibs(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DIBS)));
			mIssueClassEntry.setDba(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DBA)));
			mIssueClassEntry.setVdk(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_VDMK)));
			mIssueClassEntry.setOzelSektorBorclanmaAraci(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_OSBA)));
			mIssueClassEntry.setVarant(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_VARANT)));
			mIssueClassEntry.setTest(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_TEST)));
			mIssueClassEntry.setDiger(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DIGER)));
			mIssueClassEntry.setElus(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_ELUS)));
			mIssueClassEntry.setYyf(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_YYF)));
			mIssueClassEntry.setOpStat(MemberConstants.OPTYPE_GIRIS);
			mIssueClassEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			
			session.save(mIssueClassEntry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	private static void setMbrIssueClassEntryForUpdate(String mbrIdOid, SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			spIn.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);

			MbrIssueClass mbrIssueClass = getMbrIssueClass(mbrIdOid);
			if(mbrIssueClass == null) {
				MkkLogger.log(MkkLevel.INFO, "setMbrIssueClassEntryForUpdate >> MbrIssueClass is null !!");
				return;
			}
			
			if (!MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_HISSE_SENEDI)).equals(mbrIssueClass.getHisseSenedi()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_YATIRIM_FONU)).equals(mbrIssueClass.getYatirimFonu()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DIBS)).equals(mbrIssueClass.getDibs()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_VDMK)).equals(mbrIssueClass.getVdk()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_OSBA)).equals(mbrIssueClass.getOzelSektorBorclanmaAraci()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_VARANT)).equals(mbrIssueClass.getVarant()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_TEST)).equals(mbrIssueClass.getTest()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_BYF)).equals(mbrIssueClass.getBorsaYatirimFonu()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_ELUS)).equals(mbrIssueClass.getElus()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DIGER)).equals(mbrIssueClass.getDiger()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DBA)).equals(mbrIssueClass.getDiger()) ||
			        !MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_YYF)).equals(mbrIssueClass.getYyf())) {

				MbrIssueClassEntry mIssueClassEntry = new MbrIssueClassEntry();
				mIssueClassEntry.setMemberEntry(mbrEntry);
				mIssueClassEntry.setHisseSenedi(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_HISSE_SENEDI)));
				mIssueClassEntry.setYatirimFonu(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_YATIRIM_FONU)));
				mIssueClassEntry.setDibs(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DIBS)));
				mIssueClassEntry.setDba(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DBA)));
				mIssueClassEntry.setVdk(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_VDMK)));
				mIssueClassEntry.setOzelSektorBorclanmaAraci(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_OSBA)));
				mIssueClassEntry.setVarant(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_VARANT)));
				mIssueClassEntry.setTest(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_TEST)));
				mIssueClassEntry.setBorsaYatirimFonu(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_BYF)));
				mIssueClassEntry.setDiger(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_DIGER)));
				mIssueClassEntry.setElus(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_ELUS)));
				mIssueClassEntry.setYyf(MemberUtil.convToYesNo(spIn.getAsString(PARAM_KEY_IT_YYF)));
				mIssueClassEntry.setOpStat(MemberConstants.OPTYPE_GUNCELLEME);
				mIssueClassEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				mIssueClassEntry.setUpdatingMbrIssueClass(mbrIssueClass);

				session.save(mIssueClassEntry);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	private static void setMbrBankDetailEntryForEntry(SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			Bank bank;
			BankBranch branch;
			String eftCode;
			String branchCode;
			int rowCount = spIn.getSize(PARAM_KEY_TABLE_BANKA);
			
			for (int i = 0; i < rowCount; i++) {
				eftCode    = spIn.getAsString(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_EFT_CODE);
				branchCode = spIn.getAsString(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_BRANCH_CODE);
				
				MbrBankDetailEntry mbrBankDetailEntry = new MbrBankDetailEntry();
				mbrBankDetailEntry.setMemberEntry(mbrEntry);

				bank = MemberUtil.getBankByCode(eftCode);
				if (bank == null)
					throw new KSPException(TM353_errorCode, "Banka EFT Kodu tanımlı olmalıdır.", new String[] { eftCode });

				mbrBankDetailEntry.setEftCodeOid(bank);

				branch = MemberUtil.getBankBranchByCode(eftCode, branchCode);
				if (branch == null)
					throw new KSPException(TM354_errorCode, "Banka Şube kodu, Banka EFT Koduna ait olmalıdır.");

				mbrBankDetailEntry.setBranchCodeOid(branch);

				String account = spIn.getAsString(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_BANK_ACC_NO);
				if (account == null || account.equals(""))
					throw new KSPException(TM355_errorCode, "Banka Hesap Numarası sıfırdan büyük olmalıdır.");
				
				mbrBankDetailEntry.setBankAccNo(account);
				mbrBankDetailEntry.setOpType(MemberConstants.OPTYPE_GIRIS);
				mbrBankDetailEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				
				EntityUtil.saveOrUpdateEntity(mbrBankDetailEntry);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void setMbrBankDetailEntryForUpdate(String mbrIdOid, SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			int rowCount = spIn.getSize(PARAM_KEY_TABLE_BANKA);
			
			Session session = HibernateUtil.getSession();
			
			Query<MbrBankDetails> query = session.createQuery("select mbd from MbrBankDetails mbd where mbd.member.objid = :mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			List<MbrBankDetails> list = query.list();
			for (MbrBankDetails mbrBankDet : list) {
				boolean exists = false;

				for (int j = 0; j < rowCount; j++) {
					if (mbrBankDet.getObjid().equals(spIn.getAsString(PARAM_KEY_TABLE_BANKA, j, PARAM_KEY_OBJID))) {
						exists = true;
						break;
					}
				}
				
				if (!exists)
					createNewMbrBankDetailEntry(mbrEntry, null, mbrBankDet, "", null, MemberConstants.OPTYPE_SILME);
			}
			
			query = session.createQuery("select mbrBankDet from MbrBankDetails mbrBankDet  where mbrBankDet.objid = :objid ");
			
			String mbdEftCode = "";
			String mbdBankAccNo = "";
			String mbdBranchCode = "";
			MbrBankDetails mbrBankDet;
			for (int i = 0; i < rowCount; i++) {
				String mbrBankDetOid = spIn.getAsString(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_OBJID);
				String eftCode       = spIn.getAsString(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_EFT_CODE);
				String branchCode    = spIn.getAsString(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_BRANCH_CODE);

				Bank bank = MemberUtil.getBankByCode(eftCode);
				if (bank == null)
					throw new KSPException(TM353_errorCode, "Banka EFT Kodu tanımlı olmalıdır.", new String[] { eftCode });
				
				BankBranch branch = MemberUtil.getBankBranchByCode(eftCode, branchCode);
				if (branch == null)
					throw new KSPException(TM354_errorCode, "Banka Şube kodu, Banka EFT Koduna ait olmalıdır.");
				
				String account = spIn.getAsString(PARAM_KEY_TABLE_BANKA, i, PARAM_KEY_BANK_ACC_NO);
				if (account == null || account.equals(""))
					throw new KSPException(TM355_errorCode, "Banka Hesap Numarası sıfırdan büyük olmalıdır.");
				
				query.setParameter(QUERY_PARAM_OBJID, mbrBankDetOid);
				
				list = query.list();
				
				if (!list.isEmpty()) {
					mbrBankDet = list.get(0);
					if (null != mbrBankDet) {
						mbdEftCode    = Tools.defaultEmptyIfNull(mbrBankDet.getEftBank().getBankCode());
						mbdBankAccNo  = Tools.defaultEmptyIfNull(mbrBankDet.getBankAccNo());
						mbdBranchCode = Tools.defaultEmptyIfNull(mbrBankDet.getBranch().getBranchCode());
					}
					
					if (!(bank.getBankCode().equals(mbdEftCode) && account.equals(mbdBankAccNo) && branch.getBranchCode().equals(mbdBranchCode)))
						createNewMbrBankDetailEntry(mbrEntry, bank, mbrBankDet, account, branch, MemberConstants.OPTYPE_GUNCELLEME);
				}
				else {
					createNewMbrBankDetailEntry(mbrEntry, bank, null, account, branch, MemberConstants.OPTYPE_GIRIS);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	private static void setMbrMicDefEntryForEntry(SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			String classCode = spIn.getAsString(PARAM_KEY_CLASSCODE);
			String typeCode  = spIn.getAsString(PARAM_KEY_TYPECODE);
			int count        = spIn.getSize(PARAM_KEY_AUTH_TABLE);
			
			if (classCode.equals(ARACI_KURULUS) && typeCode.equals(ARACI_KURUM)) {
				boolean exists = false;
				for (int i = 0; i < count; i++) {
					if (spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_INT_TRADE_AUTH).equals("Y"))
						exists = true;
				}
				
				if (!exists && mbrEntry.getMemberStatus().getMbrStatusCode().equals(MEMBER_STATUS_ACTIVE))
					throw new KSPException(U047_errorCode, "Aracı kurumların en az bir MIC'de 'Alım Satım Aracılık' yetkisi olmalıdır.");
			}
			
			// U089
			checkAuthTableCount(spIn);

			HashSet<String> setMic = new HashSet<>();
			for (int i = 0; i < count; i++)
				setMic.add(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC));
			
			if (count != setMic.size())
				throw new KSPException(U035_errorCode, "Sistemde MIC kodu bazında üye koduna ait yalnızca bir kayıt bulunabilir.");
			
			if (typeCode.equals(TAKAS)) {
				for (int i = 0; i < count; i++) {
					String micCode = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC);
					MemberUtil.validateMbrMicDef(mbrEntry.getMbrId(), MemberUtil.getMicOid(micCode), "", "");
				}
			}
			
			String micCode;
			String borsaMemberCode;
			String takasMemberCode;
			for (int i = 0; i < count; i++) {
				micCode = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_MIC);
				borsaMemberCode = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_BORSAMEMBERCODE);
				takasMemberCode = spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, PARAM_KEY_EXCMEMBERCODE);
				
				if ("".equals(takasMemberCode) || "".equals(borsaMemberCode))
					throw new KSPException(U033_errorCode, "Takas ve borsa kodu alanları boş olmamalıdır.");

				MemberUtil.validateMbrMicDef(mbrEntry.getMbrId(), MemberUtil.getMicOid(micCode), borsaMemberCode, takasMemberCode);

				MbrMicDefEntry mbrMicDefEntry = new MbrMicDefEntry();
				mbrMicDefEntry.setMemberEntry(mbrEntry);
				mbrMicDefEntry.setMicOid(MemberUtil.getMicOid(micCode));
				mbrMicDefEntry.setBanStat(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "TRADE_BAN_STATUS"));
				mbrMicDefEntry.setTradeAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "INT_TRADE_AUTH"));
				mbrMicDefEntry.setOtcTradeAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "OUT_ST_EXC_TRAD_AUT"));
				mbrMicDefEntry.setPublicOfferingAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "INT_AUTH_TO_PUB_OFFER"));
				mbrMicDefEntry.setMarginTradingPerm(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "TRAN_WITH_CRED_PERM_CERT"));
				mbrMicDefEntry.setPortfolioMngAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "PORT_MAN_AUTH"));
				mbrMicDefEntry.setRepoRvrepoAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "REP_AND_REV_REPO_AUTH"));
				mbrMicDefEntry.setFutureOptVOBASAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "TUREV"));
				mbrMicDefEntry.setFutureOptIABAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "TUREV_IAB"));
				mbrMicDefEntry.setYatirimDanismanligiYetkisi(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "INV_CONS_AUTH"));
				mbrMicDefEntry.setLeveragedTradeAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "LEVERAGED_TRADE_AUTH"));
				mbrMicDefEntry.setChMbrCode(borsaMemberCode);
				mbrMicDefEntry.setExchMbrCode(takasMemberCode);
				mbrMicDefEntry.setEcCustAuth(spIn.getAsString(PARAM_KEY_AUTH_TABLE, i, "EC_CUST_AUTH"));
				mbrMicDefEntry.setOpType(MemberConstants.OPTYPE_GIRIS);
				mbrMicDefEntry.setRecordStatus(STATUS_ACTIVE);
				
				EntityUtil.saveOrUpdateEntity(mbrMicDefEntry);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param spIn
	 * @param mbrEntry
	 * @throws KSPException
	 */
	private static void setCertMbrEntryForEntry(SP spIn, MemberEntry mbrEntry) throws KSPException {
		try {
			int count = spIn.getSize(PARAM_KEY_CERT_TABLE);

			for (int i = 0; i < count; i++) {
				String certMbrId = spIn.getAsString(PARAM_KEY_CERT_TABLE, i, PARAM_KEY_CERT_MBR_ID);
				Member certifiedMember = MemberUtil.getMember(certMbrId);

				if (!IHRACCI.equals(mbrEntry.getMemberClass().getMbrClassCode()))
					throw new KSPException(U070_errorCode, "Fiziki teslim yetki belgesi veren üye türü ihraççı olmalıdır");

				CertifiedMemberEntry cMemberEntry = new CertifiedMemberEntry();
				cMemberEntry.setMemberEntry(mbrEntry);
				cMemberEntry.setCertifiedMember(certifiedMember);
				cMemberEntry.setOpType(MemberConstants.OPTYPE_GIRIS);
				cMemberEntry.setRecordStatus(STATUS_ACTIVE);
				
				EntityUtil.saveOrUpdateEntity(cMemberEntry);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	// ---------------------------------------------------------------------- UTIL METHODS ------------------------------------------------------------------
	/**
	 * MbrIssueClass bilgisi döner
	 * 
	 * @param mbrIdOid
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	private static MbrIssueClass getMbrIssueClass(String mbrIdOid) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MbrIssueClass> query = session.createQuery("select micl from MbrIssueClass as micl where micl.member.objid=:mbrIdOid");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			List<MbrIssueClass> list = query.list();
			if(!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return null;
	}
	
	/**
	 * 
	 * @param mbrEntry
	 * @param bank
	 * @param mbrBankDet
	 * @param account
	 * @param branch
	 * @param opType
	 * @throws KSPException
	 */
	private static void createNewMbrBankDetailEntry(MemberEntry mbrEntry, Bank bank, MbrBankDetails mbrBankDet, String account, BankBranch branch, String opType) throws KSPException {
		try {
			MbrBankDetailEntry mbrBankDetailEntry = new MbrBankDetailEntry();
			mbrBankDetailEntry.setMemberEntry(mbrEntry);
			mbrBankDetailEntry.setEftCodeOid(bank);
			mbrBankDetailEntry.setBankAccNo(account);
			mbrBankDetailEntry.setBranchCodeOid(branch);
			mbrBankDetailEntry.setOpType(opType);
			mbrBankDetailEntry.setUpdatingMbrBankDetail(mbrBankDet);
			
			EntityUtil.saveOrUpdateEntity(mbrBankDetailEntry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param mbrEntry
	 * @param noteDate
	 * @param noteText
	 * @param opType
	 * @throws KSPException
	 */
	private static void createNewMbrNoteEntry(MemberEntry mbrEntry, String noteDate, String noteText, String opType) throws KSPException {
		try {
			MbrNoteEntry noteEntry = new MbrNoteEntry();
			noteEntry.setMemberEntry(mbrEntry);
			noteEntry.setNoteDate(noteDate);
			noteEntry.setNoteText(noteText);
			noteEntry.setOpType(opType);
			
			EntityUtil.saveOrUpdateEntity(noteEntry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param mbrEntry
	 * @param certifiedMember
	 * @param cMbr
	 * @param opType
	 * @throws KSPException
	 */
	private static void createNewCertifiedMemberEntry(MemberEntry mbrEntry, Member certifiedMember, CertifiedMember cMbr, String opType) throws KSPException {
		try {
			CertifiedMemberEntry cMemberEntry = new CertifiedMemberEntry();
			cMemberEntry.setMemberEntry(mbrEntry);
			cMemberEntry.setCertifiedMember(certifiedMember);
			cMemberEntry.setUpdatingCertMbr(cMbr);
			cMemberEntry.setOpType(opType);
			
			EntityUtil.saveOrUpdateEntity(cMemberEntry);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static MemberEntry newMemberEntry(String mbrId, String title, String citizen, String countryCodeOid, String processStatue,
	        String hasCommitment, String hasFaxCommitment, String faxNo1,
	        String faxNo2, String faxNo3,
	        String foreCustService, BankBranch mkkBranch, Bank emktBank, BankBranch emktBranch,
	        String opMbrIdOid, MemberClass mClass, MemberType mType, String mSectorCodeOid, String mSubSectorCodeOid, String aloMkkKodu,
	        String ivrCode, String mersisCode, String sdrUserOid, String msgFuncOid,
	        String cancelComment, int ostVersion, String portMngCustCustdAuth, MemberStatus memberStatus, MemberStatusDesc memberStatusDesc,
	        String custdClass, String egksBelgesi, String portal, SP bicSP, String financeCodeOid, String egksTabiyet,
	        String mt535, String hasOiService, String lei, String taxNo, String taxOffice, String msgOid, BigDecimal mbrShipFee, Date mbrShipFeeDate) throws KSPException {
		
		MemberEntry mbrEntry = new MemberEntry();
		
		try {
			Session session = HibernateUtil.getSession();
			
			mbrEntry.setMbrId(mbrId);
			mbrEntry.setTitle(title);
			if (!"".equals(citizen))
				mbrEntry.setCountryCodeOid(MemberUtil.getCountry(citizen).getObjid());
			else
				mbrEntry.setCountryCodeOid(countryCodeOid);
			mbrEntry.setForeignFlg("N");
			mbrEntry.setMbrOpStat(processStatue);
			mbrEntry.setHasCommitment(hasCommitment);
			mbrEntry.setHasFaxCommitment(hasFaxCommitment);
			mbrEntry.setFaxNo1(faxNo1);
			mbrEntry.setFaxNo2(faxNo2);
			mbrEntry.setFaxNo3(faxNo3);
			mbrEntry.setYabanciSaklamaHizmeti(foreCustService);
			mbrEntry.setMkkBankBrach(mkkBranch);
			mbrEntry.setEmktBank(emktBank);
			mbrEntry.setEmktBankBrach(emktBranch);
			mbrEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			mbrEntry.setOpMbrIdOid(opMbrIdOid);
			mbrEntry.setMemberClass(mClass);
			mbrEntry.setMemberType(mType);
			mbrEntry.setLei(lei);
			mbrEntry.setSector(session.get(Sector.class, mSectorCodeOid));
			mbrEntry.setSubSector(session.get(SubSector.class, mSubSectorCodeOid));
			mbrEntry.setAloMkkKodu(aloMkkKodu);
			mbrEntry.setIvrCode(ivrCode);
			mbrEntry.setMersisCode(mersisCode);
			mbrEntry.setMbrUserEntry(sdrUserOid);
			mbrEntry.setOpStat(MemberConstants.OP_STAT_ENTRY);
			mbrEntry.setMsgFunctionOid(msgFuncOid);
			if (!"".equals(cancelComment))
				mbrEntry.setCancelComment(cancelComment);
			mbrEntry.setOstVersion(ostVersion);
			mbrEntry.setPortMngCustCustdAuth(portMngCustCustdAuth);
			mbrEntry.setMemberStatus(memberStatus);
			mbrEntry.setMemberStatusDesc(memberStatusDesc);
			mbrEntry.setCustdClass(custdClass);
			mbrEntry.setEntryDate(Calendar.getInstance().getTime());
			mbrEntry.setEgks(egksBelgesi);
			mbrEntry.setPortal(portal);
			mbrEntry.setFinanceCodeOid(financeCodeOid);
			mbrEntry.setEgksStat(egksTabiyet);
			mbrEntry.setMt535(mt535);
			mbrEntry.setHasOiAsyncService(hasOiService);
			mbrEntry.setTaxNo(taxNo);
			mbrEntry.setTaxoffice(taxOffice);
			mbrEntry.setMemberShipFee(mbrShipFee);
			mbrEntry.setMemberShipFeeDate(mbrShipFeeDate);
			
			if(!StringUtils.isEmpty(taxNo)) {
				SP gipSP = new SP();
				gipSP.put(PARAM_KEY_TAX_NO, taxNo);
				gipSP.setServiceName(MksServiceEnum.OI_MALIYE_GIB_QUERY);
				SP gipResultSP = ServiceExecuter.execute(gipSP);
				mbrEntry.setGibTitle((gipResultSP.getAsStringNotFound(PARAM_KEY_ADI) + " " + gipResultSP.getAsStringNotFound(PARAM_KEY_SOYADI)));
				
				if (StringUtils.equals(MemberConstants.TURKIYE, citizen)) {
					SP mersisSP = new SP();
					mersisSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER_MERSIS_INFO);
					mersisSP.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, KSPConstants.MKK_CODE);
					mersisSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgOid);
					mersisSP.put(PARAM_KEY_TAX_NO, taxNo);
					
					SP mersisResultSP = ServiceExecuter.execute(mersisSP);
					if(mersisResultSP.isEmpty())
						throw new KSPException(ErrorConstants.TU030_errorCode, "Girilen vergi numarası için mersis bilgilerine ulaşılamamıştır");
					
					mbrEntry.setMersisCode(mersisResultSP.getAsStringNotFound(PARAM_KEY_MERSIS_NO));				
					mbrEntry.setMersisTitle(mersisResultSP.getAsStringNotFound(PARAM_KEY_UNVANI));
				}					
			}

			if (bicSP.getSize(PARAM_KEY_DATE_LIST) > 0) {
				for (int i = 0; i < bicSP.getSize(PARAM_KEY_DATE_LIST); i++) {
					if (StringUtils.isNotBlank(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MKK_REG_DATE")))
						mbrEntry.setMkkRegDate(MKKDateTimeUtil.parseMKKDateFormattedString(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MKK_REG_DATE")));
					if (StringUtils.isNotBlank(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MBR_CANCEL_DATE")))
						mbrEntry.setMbrCancelDate(MKKDateTimeUtil.parseMKKDateFormattedString(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MBR_CANCEL_DATE")));
					if (StringUtils.isNotBlank(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MKK_EXIT_DATE")))
						mbrEntry.setMkkExitDate(MKKDateTimeUtil.parseMKKDateFormattedString(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MKK_EXIT_DATE")));
					if (StringUtils.isNotBlank(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "YKK_DATE")))
						mbrEntry.setYkkDate(MKKDateTimeUtil.parseMKKDateFormattedString(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "YKK_DATE")));
					if (StringUtils.isNotBlank(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "YKK_NO")))
						mbrEntry.setYkkNo(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "YKK_NO"));
					if (StringUtils.isNotBlank(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "GK_DATE")))
						mbrEntry.setGkDate(MKKDateTimeUtil.parseMKKDateFormattedString(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "GK_DATE")));
					if (StringUtils.isNotBlank(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MEN_DATE")))
						mbrEntry.setMenDate(MKKDateTimeUtil.parseMKKDateFormattedString(bicSP.getAsString(PARAM_KEY_DATE_LIST, i, "MEN_DATE")));
				}
			}
			
			EntityUtil.saveOrUpdateEntity(mbrEntry);

			Member member = null;
			if (StringUtils.isNotBlank(mbrId))
				member = MemberUtil.getMember(mbrId);

			if (bicSP.getSize(PARAM_KEY_BIC_CODE_LIST) > 0) {
				for (int i = 0; i < bicSP.getSize(PARAM_KEY_BIC_CODE_LIST); i++) {
					MbrBicCodeEntry bice = new MbrBicCodeEntry();
					bice.setBicCode(bicSP.getAsString(PARAM_KEY_BIC_CODE_LIST, i, "BIC_CODE"));
					bice.setCbFlag(bicSP.getAsString(PARAM_KEY_BIC_CODE_LIST, i, "CB_FLAG"));
					bice.setMbrEntryOid(mbrEntry.getObjid());
					bice.setMbrIdOid(member != null ? member.getObjid() : "");
					bice.setMsgIdOid(bicSP.getAsString(PARAM_KEY_MESSAGE_OID));
					bice.setOpStat(MemberConstants.OP_STAT_ENTRY);

					EntityUtil.saveOrUpdateEntity(bice);
				}
			}
			else {
				if (member != null) {
					List<MbrBicCode> list = MemberUtil.getMbrBicCodes(member.getObjid());
					for (int i = 0; i < list.size(); i++) {
						MbrBicCodeEntry bice = new MbrBicCodeEntry();
						bice.setMbrEntryOid(mbrEntry.getObjid());
						bice.setMbrIdOid(member.getObjid());
						bice.setMsgIdOid(bicSP.getAsString(PARAM_KEY_MESSAGE_OID));
						bice.setOpStat(MemberConstants.OP_STAT_ENTRY);
						
						EntityUtil.saveOrUpdateEntity(bice);
					}
				}
			}
		}
		catch (Exception e) {
			KSPException kspExc = new KSPException(e);
			if (StringUtils.equals(kspExc.getCode(), ErrorConstants.MS001_errorCode))
				throw new KSPException(ErrorConstants.TU027_errorCode, "Maliye sisteminden hata alındı: Geçerli bir vergi kimlik numarası girilmelidir.");
			else
				ExceptionHandler.throwException(e);
		}
		
		return mbrEntry;
	}

	/**
	 * Üye ünvanının '&','<' ve '>' karakterleri içermemesini kontrol eder
	 * 
	 * @param title Üye ünvan bilgisi
	 * @throws KSPException
	 */
	private static boolean isTitleValid(String title) {
		return !(title.indexOf("&") >= 0 || title.indexOf("<") >= 0 || title.indexOf(">") >= 0);
	}
	
	private static void checkAuthTableCount(SP spIn) throws KSPException {
		String classCode   = spIn.getAsString(PARAM_KEY_CLASSCODE);
		int authTableSize  = spIn.getSize(PARAM_KEY_AUTH_TABLE);
		int authTableCount = spIn.get(PARAM_KEY_AUTH_TABLE_COUNT).toInteger().intValue();

		if (classCode.equals(ARACI_KURULUS) && (authTableSize == 0 || authTableCount == 0))
			throw new KSPException(U089_errorCode, "Üye türü ARACI KURULUŞ ise yetkiler tablosuna en az bir MIC kodu bilgisi girilmelidir");
	}
	
}