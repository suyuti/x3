package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANKA_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_BRANCH_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELETED_BANK_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELETED_BANK_BRANCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELETED_BANK_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_BANK_DETAILS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_DETAIL_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RWP_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBE_LIST;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.MbrBankDetailEntry;
import tr.com.mkk.ksp.member.orm.MbrBankDetails;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberEntry;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.CommonProcess)
public class SS66 {
	/**
	 * Periyodik işlem tarafından çağrılıyor.
	 * <p>
	 * SERVICE: COMMON_GET_BANK_BRANCH_INFO_ONLINE
	 * 
	 * @param spIn input parametreleri
	 * @return spOut output parametreleri
	 * @throws KSPException
	 */

	private static final String PURPOSE_MEMBER_WITH_INVALID_BANKINFO = "DELETED_MEMBER_BANK_INFO_NOTIF";
	private static final String PURPOSE_RUINFO_WITH_INVALID_BANKINFO = "DELETED_RUINFO_BANK_INFO_NOTIF";
	private static final String PURPOSE_MEMBER_WITH_UPDATED_BANKINFO = "UPDATED_MEMBER_BANK_INFO_NOTIF";
	private static final String PURPOSE_RUINFO_WITH_UPDATED_BANKINFO = "UPDATED_RUINFO_BANK_INFO_NOTIF";
	private static final String PURPOSE_DELETED_MEMBER_BANK_BRANCH_INFO = "DELETED_MEMBER_BANK_BRANCH_INFO_NOTIF";
	private static final String PURPOSE_SS60_BATCH = "XB_SS66_GET_BANK_BRANCH_INFO_ONLINE";
	
	private static final String UYE_KISMI_MEMBER_OBJID = "Uye kismi Member Objid : ";
	private static final String KAYDA_AIT_BANKA = " kayda ait Banka : ";
	private static final String BANKA = " Banka : ";
	private static final String OP_DATE = " Op_date: ";
	private static final String OP_DATE_FARKLI_BILDIRIM =" bildirim atiliyor! OPDATE farkli";
	private static final String SUBE = " Sube: ";
	private static final String UYE_DETAY_KISMI = "Uye detay kismi MbrBankDetail Objid : ";
	private static final String BEDELLI_KISMI_OBJID= "Bedelli kismi RuInfoWithPrice Objid : ";
	private static final String BILDIRIM_ATILIYOR = " bildirim atiliyor!";
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_GET_BANK_BRANCH_INFO_ONLINE)
	public SP insertBankBranchInfoOnline(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		SP notifSP = new SP();
		int orderSum = 0;
		try {

			ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.GET_BANKBRANCHINFO_FROM_URL));
			session = HibernateUtil.getSession();
			
			MKKDateTime sysdate = new MKKDateTime();

			/**
			 * Üyelerde hatalı banka ve şube bilgisi olanların yine üyelere bildirimi yapılır
			 */
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mem from Member mem ");
			queryBuilder.append("where (mem.emktBank.objid is not null and mem.emktBank.recordStatus= 'A' )");
			queryBuilder.append("   or (mem.emktBankBrach.objid is not null and mem.emktBankBrach.recordStatus= 'A') ");
			Query<Member> qMembers = session.createQuery(queryBuilder.toString());
			
			ListIterator <Member> listIter = qMembers.list().listIterator();
			while (listIter.hasNext()) {
				orderSum++;
				Member m = listIter.next();
				Bank emktBank = null;
				BankBranch emktBankBranch = null;
				if (m.getEmktBank() != null)
					emktBank = m.getEmktBank();
				if (m.getEmktBankBrach() != null)
					emktBankBranch = m.getEmktBankBrach();
				if (emktBank != null) {
					if (emktBank.getOpDate() != null) {
						MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + BANKA + emktBank.getObjid() + OP_DATE + emktBank.getOpDate());
						if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), emktBank.getOpDate())) {
							MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + BANKA + emktBank.getObjid() + OP_DATE
									+ emktBank.getOpDate() + OP_DATE_FARKLI_BILDIRIM);
							notifSP.put(PARAM_KEY_MBR_ID, m.getMbrId());
							notifSP.put(PARAM_KEY_MBR_ID_OID, m.getObjid());
							notifSP.put(PARAM_KEY_BANK_CODE, emktBank.getBankCode());
							notifSP.put(PARAM_KEY_BANK_CODE_OID, emktBank.getObjid());
							notifSP.put(PARAM_KEY_BRANCH_CODE, (emktBankBranch == null) ? "" : emktBankBranch.getBranchCode());
							notifSP.put(PARAM_KEY_BRANCH_CODE_OID, (emktBankBranch == null) ? "" : emktBankBranch.getObjid());
							CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
									spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
						}
						else if (emktBankBranch != null) {
							if (emktBankBranch.getOpDate() != null) {
								MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + BANKA + emktBank.getObjid()
										+ OP_DATE + emktBank.getOpDate() + SUBE + emktBankBranch.getObjid());
								if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), emktBankBranch.getOpDate())) {
									MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + BANKA + emktBank.getObjid()
											+ OP_DATE + emktBank.getOpDate() + SUBE + emktBankBranch.getObjid() + " OPDATE farkli");
									notifSP.put(PARAM_KEY_MBR_ID, m.getMbrId());
									notifSP.put(PARAM_KEY_MBR_ID_OID, m.getObjid());
									notifSP.put(PARAM_KEY_BANK_CODE, emktBank.getBankCode());
									notifSP.put(PARAM_KEY_BANK_CODE_OID, emktBank.getObjid());
									notifSP.put(PARAM_KEY_BRANCH_CODE, emktBankBranch.getBranchCode());
									notifSP.put(PARAM_KEY_BRANCH_CODE_OID, emktBankBranch.getObjid());
									CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
											KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "",
											KSPConstants.MKK_CODE);
								}
							}
							else {
								MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + BANKA + emktBank.getObjid()
										+ OP_DATE + emktBank.getOpDate() + SUBE + emktBankBranch.getObjid());
								notifSP.put(PARAM_KEY_MBR_ID, m.getMbrId());
								notifSP.put(PARAM_KEY_MBR_ID_OID, m.getObjid());
								notifSP.put(PARAM_KEY_BANK_CODE, emktBank.getBankCode());
								notifSP.put(PARAM_KEY_BANK_CODE_OID, emktBank.getObjid());
								notifSP.put(PARAM_KEY_BRANCH_CODE, emktBankBranch.getBranchCode());
								notifSP.put(PARAM_KEY_BRANCH_CODE_OID, emktBankBranch.getObjid());
								CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
										KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "",
										KSPConstants.MKK_CODE);
							}
						}
					}
					else {
						MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + BANKA + emktBank.getObjid() + OP_DATE
								+ emktBank.getOpDate() + SUBE + (emktBankBranch != null ? emktBankBranch.getObjid() : ""));
						notifSP.put(PARAM_KEY_MBR_ID, m.getMbrId());
						notifSP.put(PARAM_KEY_MBR_ID_OID, m.getObjid());
						notifSP.put(PARAM_KEY_BANK_CODE, emktBank.getBankCode());
						notifSP.put(PARAM_KEY_BANK_CODE_OID, emktBank.getObjid());
						notifSP.put(PARAM_KEY_BRANCH_CODE, (emktBankBranch == null) ? "" : emktBankBranch.getBranchCode());
						notifSP.put(PARAM_KEY_BRANCH_CODE_OID, (emktBankBranch == null) ? "" : emktBankBranch.getObjid());
						CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
								spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
					}
				}
				else if (emktBankBranch != null) {
					if (emktBankBranch.getOpDate() != null) {
						MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + OP_DATE + emktBankBranch.getOpDate()
								+ SUBE + emktBankBranch.getObjid());
						if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), emktBankBranch.getOpDate())) {
							MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + OP_DATE + emktBankBranch.getOpDate()
									+ SUBE + emktBankBranch.getObjid() + " OPDATE farkli");
							notifSP.put(PARAM_KEY_MBR_ID, m.getMbrId());
							notifSP.put(PARAM_KEY_MBR_ID_OID, m.getObjid());
							notifSP.put(PARAM_KEY_BANK_CODE, emktBankBranch.getBank().getBankCode());
							notifSP.put(PARAM_KEY_BANK_CODE_OID, emktBankBranch.getBank().getObjid());
							notifSP.put(PARAM_KEY_BRANCH_CODE, emktBankBranch.getBranchCode());
							notifSP.put(PARAM_KEY_BRANCH_CODE_OID, emktBankBranch.getObjid());
							CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
									spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
						}
					}
					else {
						MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + m.getObjid() + BANKA + emktBankBranch.getBank().getObjid()
								+ OP_DATE + emktBankBranch.getOpDate() + SUBE + emktBankBranch.getObjid());
						notifSP.put(PARAM_KEY_MBR_ID, m.getMbrId());
						notifSP.put(PARAM_KEY_MBR_ID_OID, m.getObjid());
						notifSP.put(PARAM_KEY_BANK_CODE, emktBankBranch.getBank().getBankCode());
						notifSP.put(PARAM_KEY_BANK_CODE_OID, emktBankBranch.getBank().getObjid());
						notifSP.put(PARAM_KEY_BRANCH_CODE, emktBankBranch.getBranchCode());
						notifSP.put(PARAM_KEY_BRANCH_CODE_OID, emktBankBranch.getObjid());
						CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
								spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
					}
				}
			}

			/**
			 * Üye banka detay bilgileri kontrol ediliyor
			 */
			notifSP.clear();
			Query<MbrBankDetails> qMemberDetails = session.createQuery("select mbd from MbrBankDetails mbd where mbd.branch is not null or mbd.eftBank is not null");
			ListIterator<MbrBankDetails> itMemberDetails = qMemberDetails.list().listIterator(); 
		 
			while (itMemberDetails.hasNext()) {
				orderSum++;
				MbrBankDetails m = itMemberDetails.next();
				if (m.getEftBank() != null) {
					if (m.getEftBank().getOpDate() != null) {
						MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + OP_DATE + m.getEftBank().getOpDate());
						if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), m.getEftBank().getOpDate())) {
							MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + OP_DATE + m.getEftBank().getOpDate() + " OPDATE FARKLI");
							
							notifSP.put(PARAM_KEY_MBR_ID, m.getMember().getMbrId());
							notifSP.put(PARAM_KEY_MBR_ID_OID, m.getMember().getObjid());
							notifSP.put(PARAM_KEY_BANK_CODE, m.getEftBank().getBankCode());
							notifSP.put(PARAM_KEY_BANK_CODE_OID, m.getEftBank().getObjid());
							notifSP.put(PARAM_KEY_BRANCH_CODE, (m.getBranch() == null) ? "" : m.getBranch().getBranchCode());
							notifSP.put(PARAM_KEY_BRANCH_CODE_OID, (m.getBranch() == null) ? "" : m.getBranch().getObjid());
							notifSP.put(PARAM_KEY_MBR_DETAIL_OID, m.getObjid());
							
							CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION, 
									                                            spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
						}
						else if (m.getBranch() != null) {
							if (m.getBranch().getOpDate() != null) {
								MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + OP_DATE
										+ m.getEftBank().getOpDate() + SUBE + m.getBranch().getObjid());
								if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), m.getBranch().getOpDate())) {
									MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + OP_DATE
											+ m.getEftBank().getOpDate() + SUBE + m.getBranch().getObjid() + " OPDATE2 FARKLI");
									notifSP.put(PARAM_KEY_MBR_ID, m.getMember().getMbrId());
									notifSP.put(PARAM_KEY_MBR_ID_OID, m.getMember().getObjid());
									notifSP.put(PARAM_KEY_MBR_DETAIL_OID, m.getObjid());
									notifSP.put(PARAM_KEY_BANK_CODE, m.getEftBank().getBankCode());
									notifSP.put(PARAM_KEY_BANK_CODE_OID, m.getEftBank().getObjid());
									notifSP.put(PARAM_KEY_BRANCH_CODE, m.getBranch().getBranchCode());
									notifSP.put(PARAM_KEY_BRANCH_CODE_OID, m.getBranch().getObjid());
									CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
											KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "",
											KSPConstants.MKK_CODE);
								}
							}
							else {
								MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + BANKA
										+ m.getEftBank().getObjid() + SUBE + m.getBranch().getObjid());
								notifSP.put(PARAM_KEY_MBR_ID, m.getMember().getMbrId());
								notifSP.put(PARAM_KEY_MBR_ID_OID, m.getMember().getObjid());
								notifSP.put(PARAM_KEY_MBR_DETAIL_OID, m.getObjid());
								notifSP.put(PARAM_KEY_BANK_CODE, m.getEftBank().getBankCode());
								notifSP.put(PARAM_KEY_BANK_CODE_OID, m.getEftBank().getObjid());
								notifSP.put(PARAM_KEY_BRANCH_CODE, m.getBranch().getBranchCode());
								notifSP.put(PARAM_KEY_BRANCH_CODE_OID, m.getBranch().getObjid());
								CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
										KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "",
										KSPConstants.MKK_CODE);
							}
						}
					}
					else {
						MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + BANKA + m.getEftBank().getObjid()
								+ SUBE + m.getBranch().getObjid());
						notifSP.put(PARAM_KEY_MBR_ID, m.getMember().getMbrId());
						notifSP.put(PARAM_KEY_MBR_ID_OID, m.getMember().getObjid());
						notifSP.put(PARAM_KEY_MBR_DETAIL_OID, m.getObjid());
						notifSP.put(PARAM_KEY_BANK_CODE, m.getEftBank().getBankCode());
						notifSP.put(PARAM_KEY_BANK_CODE_OID, m.getEftBank().getObjid());
						notifSP.put(PARAM_KEY_BRANCH_CODE, (m.getBranch() == null) ? "" : m.getBranch().getBranchCode());
						notifSP.put(PARAM_KEY_BRANCH_CODE_OID, (m.getBranch() == null) ? "" : m.getBranch().getObjid());
						CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
								spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
					}
				}
				else if (m.getBranch() != null) {
					if (m.getBranch().getOpDate() != null) {
						if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), m.getBranch().getOpDate())) {
							MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + BANKA
									+ m.getBranch().getBank().getObjid() + SUBE + m.getBranch().getObjid() + " OPDATE FARKLI");
							notifSP.put(PARAM_KEY_MBR_ID, m.getMember().getMbrId());
							notifSP.put(PARAM_KEY_MBR_ID_OID, m.getMember().getObjid());
							notifSP.put(PARAM_KEY_MBR_DETAIL_OID, m.getObjid());
							notifSP.put(PARAM_KEY_BANK_CODE, m.getBranch().getBank().getBankCode());
							notifSP.put(PARAM_KEY_BANK_CODE_OID, m.getBranch().getBank().getObjid());
							notifSP.put(PARAM_KEY_BRANCH_CODE, m.getBranch().getBranchCode());
							notifSP.put(PARAM_KEY_BRANCH_CODE_OID, m.getBranch().getObjid());
							CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
									spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
						}
					}
					else {
						MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + m.getObjid() + BANKA
								+ m.getBranch().getBank().getObjid() + SUBE + m.getBranch().getObjid());
						notifSP.put(PARAM_KEY_MBR_ID, m.getMember().getMbrId());
						notifSP.put(PARAM_KEY_MBR_ID_OID, m.getMember().getObjid());
						notifSP.put(PARAM_KEY_MBR_DETAIL_OID, m.getObjid());
						notifSP.put(PARAM_KEY_BANK_CODE, m.getBranch().getBank().getBankCode());
						notifSP.put(PARAM_KEY_BANK_CODE_OID, m.getBranch().getBank().getObjid());
						notifSP.put(PARAM_KEY_BRANCH_CODE, m.getBranch().getBranchCode());
						notifSP.put(PARAM_KEY_BRANCH_CODE_OID, m.getBranch().getObjid());
						CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
								spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
					}
				}
			}

			/**
			 * Bedelli hak kullanım tablolarında banka ve şube bilgisi olanların hak kullanım referansı bazında bildirimi yapılır
			 */
			notifSP.clear();
			Query<RuInfoWithPrice> qSecRuInfos = session.createQuery(
					"select rwp from RuInfoWithPrice rwp where (rwp.bankCodeOid is not null or rwp.bankBranchOid is not null) and rwp.recordStatus ='A' ");
			ListIterator<RuInfoWithPrice> itSecRuInfos = qSecRuInfos.list().listIterator();
			while (itSecRuInfos.hasNext()) {
				orderSum++;
				RuInfoWithPrice rwp = itSecRuInfos.next();
				RightUsingInfo rui = session.get(RightUsingInfo.class, rwp.getRuRefOid());
				if (rui != null) {
					if (StringUtils.isNotBlank(rwp.getBankCodeOid())) {
						Bank banka = session.get(Bank.class, rwp.getBankCodeOid());
						if (banka != null && banka.getOpDate() != null) {
							MkkLogger.log(MkkLevel.INFO, BEDELLI_KISMI_OBJID + rwp.getObjid() + BANKA + banka.getObjid()
									+ OP_DATE + banka.getOpDate());
							if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), banka.getOpDate())) {
								MkkLogger.log(MkkLevel.INFO, BEDELLI_KISMI_OBJID + rwp.getObjid() + BANKA
										+ banka.getObjid() + OP_DATE + banka.getOpDate() + OP_DATE_FARKLI_BILDIRIM);
								notifSP.put(PARAM_KEY_REF_NO, rui.getRefNo());
								notifSP.put(PARAM_KEY_RWP_OID, rwp.getObjid());
								notifSP.put(PARAM_KEY_BANK_CODE, banka.getBankCode());
								notifSP.put(PARAM_KEY_BANK_CODE_OID, banka.getObjid());
								if (StringUtils.isNotBlank(rwp.getBankBranchOid())) {
									BankBranch bankBranch = session.get(BankBranch.class, rwp.getBankBranchOid());
									if (bankBranch != null) {
										notifSP.put(PARAM_KEY_BRANCH_CODE, bankBranch.getBranchCode());
										notifSP.put(PARAM_KEY_BRANCH_CODE_OID, bankBranch.getObjid());
									}
								}
								else {
									notifSP.put(PARAM_KEY_BRANCH_CODE, "");
									notifSP.put(PARAM_KEY_BRANCH_CODE_OID, "");
								}
								CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
										KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_RUINFO_WITH_INVALID_BANKINFO, "",
										KSPConstants.MKK_CODE);
							}
							else if (StringUtils.isNotBlank(rwp.getBankBranchOid())) {
								BankBranch sube = session.get(BankBranch.class, rwp.getBankBranchOid());
								MkkLogger.log(MkkLevel.INFO,
										BEDELLI_KISMI_OBJID + rwp.getObjid() + BANKA + banka.getObjid() + OP_DATE
												+ banka.getOpDate() + SUBE + (sube != null ? sube.getObjid() : "null"));
								if (sube != null && sube.getOpDate() != null) {
									if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), sube.getOpDate())) {
										MkkLogger.log(MkkLevel.INFO,
												BEDELLI_KISMI_OBJID + rwp.getObjid() + BANKA + banka.getObjid()
														+ OP_DATE + banka.getOpDate() + SUBE + sube.getObjid()
														+ " bildirim atiliyor! OPDATE2 farkli");
										notifSP.put(PARAM_KEY_REF_NO, rui.getRefNo());
										notifSP.put(PARAM_KEY_RWP_OID, rwp.getObjid());
										notifSP.put(PARAM_KEY_BANK_CODE, sube.getBank().getBankCode());
										notifSP.put(PARAM_KEY_BANK_CODE_OID, sube.getBank().getObjid());
										notifSP.put(PARAM_KEY_BRANCH_CODE, sube.getBranchCode());
										notifSP.put(PARAM_KEY_BRANCH_CODE_OID, sube.getObjid());
										CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
												KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_RUINFO_WITH_INVALID_BANKINFO,
												"", KSPConstants.MKK_CODE);
									}
								}
								else if (sube != null) {
									MkkLogger.log(MkkLevel.INFO,
											BEDELLI_KISMI_OBJID + rwp.getObjid() + BANKA + banka.getObjid() + OP_DATE
													+ banka.getOpDate() + SUBE + sube.getObjid() + BILDIRIM_ATILIYOR);
									notifSP.put(PARAM_KEY_REF_NO, rui.getRefNo());
									notifSP.put(PARAM_KEY_RWP_OID, rwp.getObjid());
									notifSP.put(PARAM_KEY_BANK_CODE, sube.getBank().getBankCode());
									notifSP.put(PARAM_KEY_BANK_CODE_OID, sube.getBank().getObjid());
									notifSP.put(PARAM_KEY_BRANCH_CODE, sube.getBranchCode());
									notifSP.put(PARAM_KEY_BRANCH_CODE_OID, sube.getObjid());
									CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
											KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_RUINFO_WITH_INVALID_BANKINFO, "",
											KSPConstants.MKK_CODE);
								}
							}
						}
						else if (banka != null) {
							MkkLogger.log(MkkLevel.INFO, BEDELLI_KISMI_OBJID + rwp.getObjid() + BANKA + banka.getObjid()
									+ OP_DATE + banka.getOpDate() + BILDIRIM_ATILIYOR);
							notifSP.put(PARAM_KEY_REF_NO, rui.getRefNo());
							notifSP.put(PARAM_KEY_RWP_OID, rwp.getObjid());
							notifSP.put(PARAM_KEY_BANK_CODE, banka.getBankCode());
							notifSP.put(PARAM_KEY_BANK_CODE_OID, banka.getObjid());
							if (StringUtils.isNotBlank(rwp.getBankBranchOid())) {
								notifSP.put(PARAM_KEY_BRANCH_CODE, ((BankBranch) session.get(BankBranch.class, rwp.getBankBranchOid())).getBranchCode());
								notifSP.put(PARAM_KEY_BRANCH_CODE_OID, ((BankBranch) session.get(BankBranch.class, rwp.getBankBranchOid())).getObjid());
							}
							else {
								notifSP.put(PARAM_KEY_BRANCH_CODE, "");
								notifSP.put(PARAM_KEY_BRANCH_CODE_OID, "");
							}
							CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
									spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_RUINFO_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
						}
					}
					else if (StringUtils.isNotBlank(rwp.getBankBranchOid())) {
						BankBranch sube = session.get(BankBranch.class, rwp.getBankBranchOid());
						MkkLogger.log(MkkLevel.INFO, BEDELLI_KISMI_OBJID + rwp.getObjid() + SUBE
								+ (sube != null ? sube.getObjid() : "") + OP_DATE + (sube != null ? sube.getOpDate() : ""));
						if (sube != null && sube.getOpDate() != null) {
							if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(sysdate.getDateTime(), sube.getOpDate())) {
								MkkLogger.log(MkkLevel.INFO, BEDELLI_KISMI_OBJID + rwp.getObjid() + SUBE + sube.getObjid()
										+ OP_DATE + sube.getOpDate() + OP_DATE_FARKLI_BILDIRIM);
								notifSP.put(PARAM_KEY_REF_NO, rui.getRefNo());
								notifSP.put(PARAM_KEY_RWP_OID, rwp.getObjid());
								notifSP.put(PARAM_KEY_BANK_CODE, sube.getBank().getBankCode());
								notifSP.put(PARAM_KEY_BANK_CODE_OID, sube.getBank().getObjid());
								notifSP.put(PARAM_KEY_BRANCH_CODE, sube.getBranchCode());
								notifSP.put(PARAM_KEY_BRANCH_CODE_OID, sube.getObjid());
								CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
										KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_RUINFO_WITH_INVALID_BANKINFO, "",
										KSPConstants.MKK_CODE);
							}
						}
						else if (sube != null) {
							MkkLogger.log(MkkLevel.INFO, BEDELLI_KISMI_OBJID + rwp.getObjid() + SUBE + sube.getObjid()
									+ OP_DATE + sube.getOpDate() + BILDIRIM_ATILIYOR);
							notifSP.put(PARAM_KEY_REF_NO, rui.getRefNo());
							notifSP.put(PARAM_KEY_RWP_OID, rwp.getObjid());
							notifSP.put(PARAM_KEY_BANK_CODE, sube.getBank().getBankCode());
							notifSP.put(PARAM_KEY_BANK_CODE_OID, sube.getBank().getObjid());
							notifSP.put(PARAM_KEY_BRANCH_CODE, sube.getBranchCode());
							notifSP.put(PARAM_KEY_BRANCH_CODE_OID, sube.getObjid());
							CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
									spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_RUINFO_WITH_INVALID_BANKINFO, "", KSPConstants.MKK_CODE);
						}
					}
				}
			}

			/* ******* Silinen banka ve subeler için bildirim gönderme *********** */

			/**
			 * Üyelerde hatalı banka ve şube bilgisi olanların yine üyelere bildirimi yapılır
			 */
			
			StringBuilder qMembers2Builder = new StringBuilder();
			qMembers2Builder.append("select mem from Member mem ");
			qMembers2Builder.append(" where (mem.emktBank.objid is not null and mem.emktBank.objid not in (select objid from Bank b) )");
			qMembers2Builder.append("    or (mem.emktBankBrach.objid is not null and mem.emktBankBrach.objid not in (select objid from BankBranch ))");

			Query<Member> qMembers2 = session.createQuery(qMembers2Builder.toString());
			ListIterator<Member> itMbr = qMembers2.list().listIterator();
			
			SP memberAndMbrEntryUpdateSp = new SP();
			while (itMbr.hasNext()) {
				orderSum++;
				Member member = itMbr.next();

				memberAndMbrEntryUpdateSp.clear();
				memberAndMbrEntryUpdateSp.put(PARAM_KEY_MBR_ID_OID, member.getObjid());
				memberAndMbrEntryUpdateSp.put(PARAM_KEY_MSG_FUNCTION_OID, spIn.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
				memberAndMbrEntryUpdateSp.setServiceName(MksServiceEnum.COMMON_PROCESS_MEMBER_UPDATE_AND_MBR_ENTRY_ADD);
				ServiceExecuter.execute(memberAndMbrEntryUpdateSp);
			}

			/**
			 * Üye banka detay bilgileri kontrol ediliyor. Silinenler için bildirim atılır
			 */
		 
			StringBuilder qMemberDetails2Builder = new StringBuilder();
			qMemberDetails2Builder.append("select mbd from MbrBankDetails mbd ");
			qMemberDetails2Builder.append("where (mbd.branch.objid is not null and mbd.branch.objid not in (select objid from BankBranch)) ");
			qMemberDetails2Builder.append("   or (mbd.eftBank.objid is not null  and mbd.eftBank.objid not in (select objid from Bank b) ) ");
			
			Query<MbrBankDetails> qMemberDetails2 = session.createQuery(qMemberDetails2Builder.toString());
			ListIterator<MbrBankDetails> itMemberDtl = qMemberDetails2.list().listIterator();
			
			SP deleteMbrBankDetailsAddMbrBankDetailEntryANDMbrEntrySP = new SP();
			while (itMemberDtl.hasNext()) {
				orderSum++;
				MbrBankDetails mbrBankDetails = itMemberDtl.next();

				deleteMbrBankDetailsAddMbrBankDetailEntryANDMbrEntrySP.clear();
				deleteMbrBankDetailsAddMbrBankDetailEntryANDMbrEntrySP.put(PARAM_KEY_MBR_BANK_DETAILS_OID, mbrBankDetails.getObjid());
				deleteMbrBankDetailsAddMbrBankDetailEntryANDMbrEntrySP.put(PARAM_KEY_MSG_FUNCTION_OID, spIn.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
				deleteMbrBankDetailsAddMbrBankDetailEntryANDMbrEntrySP.setServiceName(MksServiceEnum.COMMON_PROCESS_UPDATE_MBR_BANK_DETAILS_ADD_MEMBER_ENTRIES_AND_MBR_BANK_DETAIL_ENTRIES);
				ServiceExecuter.execute(deleteMbrBankDetailsAddMbrBankDetailEntryANDMbrEntrySP);

			}

			/**
			 * Bedelli hak kullanım tablolarında banka ve şube bilgisi silinenlerin hak kullanım referansı bazında bildirimi yapılır
			 */

			StringBuilder qSecRuInfos2Builder = new StringBuilder();
			qSecRuInfos2Builder.append("select rwp from RuInfoWithPrice rwp ");
			qSecRuInfos2Builder.append("where ((rwp.bankCodeOid is not null and rwp.bankCodeOid not in (select objid from Bank b)) ");
			qSecRuInfos2Builder.append("   or (rwp.bankBranchOid is not null and rwp.bankBranchOid not in (select objid from BankBranch ))) ");
			qSecRuInfos2Builder.append("   and rwp.recordStatus ='A' and trunc(rwp.ruLastDate) >= trunc(SYSDATE) ");
			Query<RuInfoWithPrice> qSecRuInfos2 = session.createQuery(qSecRuInfos2Builder.toString());
			
			ListIterator<RuInfoWithPrice> itSecRuInf = qSecRuInfos2.list().listIterator();
			while (itSecRuInf.hasNext()){
				orderSum++;
				RuInfoWithPrice rwp = itSecRuInf.next();
				RightUsingInfo rui = session.get(RightUsingInfo.class, rwp.getRuRefOid());
				if (rui != null) {
					MkkLogger.log(MkkLevel.INFO, BEDELLI_KISMI_OBJID + rwp.getObjid() + KAYDA_AIT_BANKA + rwp.getBankCodeOid() + SUBE + rwp.getBankBranchOid() + " banka sube bilgisi silinmistir.");

					notifSP.put(PARAM_KEY_REF_NO, rui.getRefNo());
					notifSP.put(PARAM_KEY_RWP_OID, rwp.getObjid());
					notifSP.put(PARAM_KEY_BANK_CODE, "");
					notifSP.put(PARAM_KEY_BANK_CODE_OID, rwp.getBankCodeOid());
					notifSP.put(PARAM_KEY_BRANCH_CODE, "");
					notifSP.put(PARAM_KEY_BRANCH_CODE_OID, rwp.getBankBranchOid());
					CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode,
							KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_RUINFO_WITH_UPDATED_BANKINFO, "",
							KSPConstants.MKK_CODE);
				}
			}

			CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION,
					spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_SS60_BATCH, "", KSPConstants.MKK_CODE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_UPDATE_MBR_BANK_DETAILS_ADD_MEMBER_ENTRIES_AND_MBR_BANK_DETAIL_ENTRIES)
	public SP deleteCpProcessParameter(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String mbrBankDetailsOid = spIn.getAsStringNotFound(PARAM_KEY_MBR_BANK_DETAILS_OID);
			String msgFuncOid = spIn.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_OID);
			
			MbrBankDetails mbrBankDetails = session.get(MbrBankDetails.class,mbrBankDetailsOid);
			Bank eftBank = mbrBankDetails.getEftBank();
			BankBranch eftBranch = mbrBankDetails.getBranch();
			
			MkkLogger.log(MkkLevel.INFO, UYE_DETAY_KISMI + mbrBankDetails.getObjid() + KAYDA_AIT_BANKA + (eftBank == null ? "" : eftBank.getObjid()) + SUBE + (eftBranch == null ? "" : eftBranch.getObjid())
					+ " objid li kayıtlar silinmistir.");
			
			mbrBankDetails.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(mbrBankDetails);
			
			
			MemberEntry mbrEntry = new MemberEntry();
			mbrEntry.setMbrId(mbrBankDetails.getMember().getMbrId());
			mbrEntry.setOpStat(KSPConstants.OP_STAT_ONAY);
			mbrEntry.setMsgFunctionOid(msgFuncOid);
			session.save(mbrEntry);

			MbrBankDetailEntry bankDetail = new MbrBankDetailEntry();
			bankDetail.setMemberEntry(mbrEntry);
			bankDetail.setBranchCodeOid(eftBranch);
			bankDetail.setOpType(KSPConstants.OP_STAT_IPTAL);
			bankDetail.setEftCodeOid(eftBank);
			bankDetail.setUpdatingMbrBankDetail(mbrBankDetails);
			session.save(bankDetail);
		
			SP notifSP = new SP();
			notifSP.put(PARAM_KEY_MBR_ID, mbrBankDetails.getMember().getMbrId());
			notifSP.put(PARAM_KEY_MBR_ID_OID, mbrBankDetails.getMember().getObjid());
			notifSP.put(PARAM_KEY_BANK_CODE, eftBank == null ? "" : eftBank.getBankCode());
			notifSP.put(PARAM_KEY_BANK_CODE_OID, eftBank == null ? "" : eftBank.getObjid());
			notifSP.put(PARAM_KEY_BRANCH_CODE, (eftBranch == null) ? "" : eftBranch.getBranchCode());
			notifSP.put(PARAM_KEY_BRANCH_CODE_OID, (eftBranch == null) ? "" : eftBranch.getObjid());
			notifSP.put(PARAM_KEY_MBR_DETAIL_OID, mbrBankDetails.getObjid());
			CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_UPDATED_BANKINFO, "", KSPConstants.MKK_CODE);
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_MEMBER_UPDATE_AND_MBR_ENTRY_ADD)
	public SP memberUpdateAndMbrEntryAdd(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String mbrIdOid   = spIn.getAsStringNotFound(PARAM_KEY_MBR_ID_OID);
			String msgFuncOid = spIn.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_OID);
			
			Member member = session.get(Member.class,mbrIdOid);
			Bank emktBank = member.getEmktBank();
			BankBranch emktBankBranch = member.getEmktBankBrach();
			MkkLogger.log(MkkLevel.INFO, UYE_KISMI_MEMBER_OBJID + member.getObjid() + KAYDA_AIT_BANKA + (emktBank == null ? "" : emktBank.getObjid()) + SUBE + (emktBankBranch == null ? "" : emktBankBranch.getObjid()) + " objid li kayıt silinmistir.");
			member.setEmktBank(null);
			member.setEmktBankBrach(null);
			session.update(member);
			
			MemberEntry mbrEntry = new MemberEntry();
			mbrEntry.setMbrId(member.getMbrId());
			mbrEntry.setEmktBank(emktBank);
			mbrEntry.setEmktBankBrach(emktBankBranch);
			mbrEntry.setOpStat(KSPConstants.OP_STAT_ONAY);
			mbrEntry.setMsgFunctionOid(msgFuncOid);
			session.save(mbrEntry);
			
			SP notifSP = new SP();
			notifSP.put(PARAM_KEY_MBR_ID, member.getMbrId());
			notifSP.put(PARAM_KEY_MBR_ID_OID, member.getObjid());
			notifSP.put(PARAM_KEY_BANK_CODE, emktBank == null ? "" : emktBank.getBankCode());
			notifSP.put(PARAM_KEY_BANK_CODE_OID, emktBank == null ? "" : emktBank.getObjid());
			notifSP.put(PARAM_KEY_BRANCH_CODE, (emktBankBranch == null) ? "" : emktBankBranch.getBranchCode());
			notifSP.put(PARAM_KEY_BRANCH_CODE_OID, (emktBankBranch == null) ? "" : emktBankBranch.getObjid());
			CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID), PURPOSE_MEMBER_WITH_UPDATED_BANKINFO, "", KSPConstants.MKK_CODE);
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.GET_BANKBRANCHINFO_FROM_URL)
	public SP getBankBranchFromUrl(SP spIn) throws KSPException {
		SP spOut = new SP();
		SP bankSp = new SP();
		SP branchSp = new SP();
		String bankCode = "";
		String branchCode = "";
		String bankName = "";
		String cityCode = "";
		SP tempBank = new SP();
		SP tempBranch = new SP();
		
		String islemTuru = "";
		String bankObjid = "";
		String bBranchObjid = "";
		String branchName = "";

		try {

			bankSp.setServiceName(MksServiceEnum.KAS_GET_EMKT_BRANCH_ENTERY);
			bankSp.put("BILGI_TURU", "SGB");
			bankSp = ServiceExecuter.execute(bankSp);

			SP banksSP = new SP();
			for (int k = 0; k < bankSp.getSize(PARAM_KEY_BANKA_LIST); k++) {
				bankObjid = "";
				islemTuru = bankSp.getAsString(PARAM_KEY_BANKA_LIST, k, PARAM_KEY_ISLEM_TURU);
				bankCode = bankSp.getAsString(PARAM_KEY_BANKA_LIST, k, "BANKA_KODU");
				bankName = bankSp.getAsString(PARAM_KEY_BANKA_LIST, k, "BANKA_ADI");

				tempBank.clear();
				tempBank.put(PARAM_KEY_EFT_CODE, bankCode);
				tempBank.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK);
				tempBank = ServiceExecuter.execute(tempBank);
				if (tempBank.existsAndNotBlank(PARAM_KEY_BANK_OID))
					bankObjid = tempBank.getAsString(PARAM_KEY_BANK_OID);

				banksSP.clear();
				banksSP.setServiceName(MksServiceEnum.COMMON_PROCESS_BANKS_UPDATE_OR_DELETE);
				banksSP.put(PARAM_KEY_BANK_OBJID,     bankObjid);
				banksSP.put(PARAM_KEY_ISLEM_TURU,     islemTuru);
				banksSP.put(PARAM_KEY_BANK_CODE,     bankCode);
				banksSP.put("BANK_NAME",     bankName);
			}

			branchSp.setServiceName(MksServiceEnum.KAS_GET_EMKT_BRANCH_ENTERY);
			branchSp.put("BILGI_TURU", "SGS");
			branchSp = ServiceExecuter.execute(branchSp);

			SP bankBranchSP = new SP();
			for (int k = 0; k < branchSp.getSize(PARAM_KEY_SUBE_LIST); k++) {
				bankObjid = "";
				bBranchObjid = "";
				islemTuru = branchSp.getAsString(PARAM_KEY_SUBE_LIST, k, PARAM_KEY_ISLEM_TURU);
				bankCode = branchSp.getAsString(PARAM_KEY_SUBE_LIST, k, "BANKA_KODU");
				branchCode = branchSp.getAsString(PARAM_KEY_SUBE_LIST, k, "SUBE_KODU");
				branchName = branchSp.getAsString(PARAM_KEY_SUBE_LIST, k, "SUBE_ADI");
				cityCode = branchSp.getAsString(PARAM_KEY_SUBE_LIST, k, "SUBE_IL_KODU");

				tempBank.clear();
				tempBank.put(PARAM_KEY_EFT_CODE, bankCode);
				tempBank.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK);
				tempBank = ServiceExecuter.execute(tempBank);
				if (tempBank.existsAndNotBlank(PARAM_KEY_BANK_OID))
					bankObjid = tempBank.getAsString(PARAM_KEY_BANK_OID);
				else if (islemTuru.equals("E") || islemTuru.equals("D")) {
					MkkLogger.log(MkkLevel.WARN, "SS66 - Şube eklenemedi, Banka tanımlı değil. Banka Kodu / Şube Kodu : " + bankCode + " /" + branchCode);
					continue;
				}

				tempBranch.clear();
				tempBranch.put(PARAM_KEY_BRANCH_CODE, branchCode);
				tempBranch.put(PARAM_KEY_EFT_CODE, bankCode);
				tempBranch.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);
				tempBranch = ServiceExecuter.execute(tempBranch);

				if (tempBranch.existsAndNotBlank("BANK_BRANCH_OID"))
					bBranchObjid = tempBranch.getAsString("BANK_BRANCH_OID");

				if (bBranchObjid.equals("") && (islemTuru.equals("E")|| islemTuru.equals("D") || islemTuru.equals("S"))) {
					bankBranchSP.clear();
					bankBranchSP.setServiceName(MksServiceEnum.COMMON_PROCESS_BANK_BRANCHES_UPDATE_OR_DELETE);
					bankBranchSP.put(PARAM_KEY_BANK_OBJID,bankObjid);
					bankBranchSP.put(PARAM_KEY_BANK_BRANCH_OBJID,bBranchObjid);
					bankBranchSP.put(PARAM_KEY_BRANCH_CODE,branchCode);
					bankBranchSP.put(PARAM_KEY_BRANCH_NAME,branchName);
					bankBranchSP.put(PARAM_KEY_CITY_CODE,cityCode);
					bankBranchSP.put(PARAM_KEY_ISLEM_TURU,islemTuru);
					ServiceExecuter.execute(bankBranchSP);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SS66 Banka-Şube bilgileri alınırken hata oluştu. Banka kodu: " + bankCode + " Şube kodu: " + branchCode, e);
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_BANKS_UPDATE_OR_DELETE)
	public SP bankUpdate(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Bank bank = null;
			MKKDateTime sysdate = new MKKDateTime();
			
			String bankObjid = spIn.getAsStringNotFound(PARAM_KEY_BANK_OBJID);
			String islemTuru = spIn.getAsStringNotFound(PARAM_KEY_ISLEM_TURU);
			String bankCode = spIn.getAsStringNotFound(PARAM_KEY_BANK_CODE);
			String bankName = spIn.getAsStringNotFound("BANK_NAME");
			
			if (bankObjid.equals("") && (islemTuru.equals("E"))) {
				bank = new Bank();
				bank.setBankCode(bankCode);
				bank.setBankName(bankName);
				bank.setOpDate(sysdate.getDateTime());
			}
			else if (!bankObjid.equals("") && islemTuru.equals("D")) {
				bank = session.get(Bank.class, bankObjid);
				bank.setBankName(bankName);
				bank.setOpDate(sysdate.getDateTime());
			}
			else if (!bankObjid.equals("") && islemTuru.equals("S")) {
				bank = session.get(Bank.class, bankObjid);
				bank.setRecordStatus(KSPConstants.STATUS_DELETED);
				bank.setOpDate(sysdate.getDateTime());
			}
			session.update(bank);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_BANK_BRANCHES_UPDATE_OR_DELETE)
	public SP bankBranchUpdate(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Member> memberQuery = null;
			SP membersSP = new SP();
			MKKDateTime sysdate = new MKKDateTime();
			
			String bankObjid = spIn.getAsStringNotFound(PARAM_KEY_BANK_OBJID);
			String bBranchObjid = spIn.getAsStringNotFound(PARAM_KEY_BANK_BRANCH_OBJID);
			String branchCode = spIn.getAsStringNotFound(PARAM_KEY_BRANCH_CODE);
			String branchName = spIn.getAsStringNotFound(PARAM_KEY_BRANCH_NAME);
			String cityCode = spIn.getAsStringNotFound(PARAM_KEY_CITY_CODE);
			String islemTuru = spIn.getAsStringNotFound(PARAM_KEY_ISLEM_TURU);
			
			if (bBranchObjid.equals("") && islemTuru.equals("E")) {
				BankBranch bBranch = new BankBranch();
				bBranch.setBank(session.get(Bank.class, bankObjid));
				bBranch.setBranchCode(branchCode);
				bBranch.setBranchName(branchName);
				bBranch.setEmktCityCode(cityCode);
				bBranch.setOpDate(sysdate.getDateTime());
				session.save(bBranch);
				session.flush();
			}
			else if (!bBranchObjid.equals("") && islemTuru.equals("D")) {
				BankBranch bBranch = session.get(BankBranch.class, bBranchObjid);
				bBranch.setBank(session.get(Bank.class, bankObjid));
				bBranch.setBranchCode(branchCode);
				bBranch.setBranchName(branchName);
				bBranch.setEmktCityCode(cityCode);
				bBranch.setOpDate(sysdate.getDateTime());
				session.update(bBranch);
				session.flush();
			} 
			else if (islemTuru.equals("S") && !bBranchObjid.equals("")) {
				BankBranch bBranch = session.get(BankBranch.class, bBranchObjid);
				bBranch.setRecordStatus(KSPConstants.STATUS_DELETED);
				bBranch.setOpDate(sysdate.getDateTime());
				session.update(bBranch);
				
				memberQuery = session.createQuery("select mbr from Member mbr where mkkBasnkBrach.objid = :deletedBranchOid OR emktBankBrach.objid = :deletedBranchOid");
				memberQuery.setParameter("deletedBranchOid", bBranchObjid);
				
				List<String> updatedMemberList = new ArrayList<>();
				List<Member> memberList = memberQuery.list();
				for (Member member : memberList) {
					
					membersSP.clear();
					membersSP.setServiceName(MksServiceEnum.COMMON_PROCESS_MEMBERS_UPDATE);
					membersSP.put(PARAM_KEY_BRANCH_OBJID, bBranchObjid);
					membersSP.put(PARAM_KEY_MEMBER_OBJID, member.getObjid());
					ServiceExecuter.execute(membersSP);
					updatedMemberList.add(member.getMbrId());
				}
				
				session.flush();
				
				if (!updatedMemberList.isEmpty()) {
					SP notifSP = new SP(spIn);
					notifSP.put(PARAM_KEY_DELETED_BANK_BRANCH_OID, bBranchObjid);
					notifSP.put(PARAM_KEY_DELETED_BANK_BRANCH_CODE, bBranch.getBranchCode());
					notifSP.put(PARAM_KEY_DELETED_BANK_BRANCH_NAME, bBranch.getBranchName());
					int i = 0;
					for (String updatedMemberID : updatedMemberList)
						notifSP.put(PARAM_KEY_MEMBER_LIST, i++, PARAM_KEY_MBR_OD, updatedMemberID);
					
					CommonProcessUtil.callNotificationMakeNotification(notifSP, ErrorConstants._0000_errorCode, KSPConstants.SYSTEM_DEFINITION, spIn.getAsString(PARAM_KEY_MESSAGE_OID),
					        PURPOSE_DELETED_MEMBER_BANK_BRANCH_INFO, "", KSPConstants.MKK_CODE);
				}
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_MEMBERS_UPDATE)
	public SP membersUpdate(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String bBranchObjid = spIn.getAsStringNotFound(PARAM_KEY_BRANCH_OBJID);
	 
			Member member = session.get(Member.class, spIn.getAsStringNotFound(PARAM_KEY_MEMBER_OBJID));
			if(StringUtils.equals( member.getMkkBankBrach().getObjid(), bBranchObjid))
				member.setMkkBankBrach(null);
			
			if(StringUtils.equals(member.getEmktBankBrach().getObjid(), bBranchObjid))
				member.setEmktBankBrach(null);
			
			session.update(member);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	
	
	
	
}