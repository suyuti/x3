package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AD_SOYAD_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_INFO_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIRECTORY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPORT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_INVESTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_AD_SOYAD_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILK_AD_SOYAD_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_JOINT_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPO_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS_TAXNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PATH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTFIX_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTFIX_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREFIX_A;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_AK_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE_2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DEPOSIT_MERNIS_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LD_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECAnalysisResult;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationForm;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationStateLog;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * ELUS ihraç onay / İptal US22 ekranını karşılayan sınıf.
 * 
 * @author merden
 */
public class US22AU extends AuroraScreenUI {

	/**
	 * Ekran tarafından Elus giriş işlevini karşılayan servis AURORA Servis : MKK_US22AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US22AU_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String purpose = "";
			MksServiceEnum serviceName = null;
			String process = inBag.get(PARAM_KEY_PROCESS).toString();
			if (StringUtils.equals(process, USConstants.PROCESS_CONFIRM)) {
				purpose = USConstants.PURPOSE_ELUS_CONFIRM_NEW_EXPORT;
				serviceName = MksServiceEnum.ELUS_CONFIRM_NEW_EXPORT;
			}
			else {
				purpose = USConstants.PURPOSE_ELUS_CANCEL_NEW_EXPORT;
				serviceName = MksServiceEnum.ELUS_CANCEL_NEW_EXPORT;
			}

			SP messageSP = createMessage(inBag, KSPConstants.ELUS, purpose);

			String akMbrId = "";
			String accNo = "";
			String isin = "";
			int j = 0;
			int tableSize = inBag.getSize(PARAM_KEY_TABLE);
			for (int i = 0; i < tableSize; i++) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
					j++;
					if (StringUtils.isEmpty(akMbrId)) {
						akMbrId = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AK_MEMBER_CODE).toString();
						accNo   = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ACCOUNT_NO).toString();
						isin    = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString();
					}

					if (!StringUtils.equals(process, USConstants.PROCESS_CANCEL) && !akMbrId.equals(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AK_MEMBER_CODE).toString())
					        || !accNo.equals(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ACCOUNT_NO).toString()) || !isin.equals(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString()))
						ExceptionHandler.throwCSException("Aynı Üye Kodu + Hesap + Isin grubu için toplu onay verilebilir.");
				}
			}

			if (j == 0)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			// init SP
			SP elusSP = new SP();
			elusSP.putAll(messageSP);
			elusSP.setServiceName(serviceName);
			
			SP returnSP;
			int orderIndex = 1;
			CSBag formBag;
			for (int i = 0; i < tableSize; i++) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
					elusSP.put(PARAM_KEY_OID           , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OID).toString());
					elusSP.put(PARAM_KEY_REFERENCE     , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE).toString());
					elusSP.put(PARAM_KEY_BRANCH_CODE   , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE).toString());
					elusSP.put(PARAM_KEY_DEPOSIT_DATE  , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_DEPOSIT_DATE).toString());
					elusSP.put(PARAM_KEY_MERNIS_TAXNO  , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MERNIS_VKN).toString());
					elusSP.put(PARAM_KEY_CUSTODY_TYPE  , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CUSTODY_TYPE).toString());
					elusSP.put(PARAM_KEY_AMOUNT        , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toString());
					elusSP.put(PARAM_KEY_NAME_TITLE    , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_NAME_TITLE).toString());
					elusSP.put(PARAM_KEY_COMM_TYPE     , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_TYPE).toString());
					elusSP.put(PARAM_KEY_COMM_CLASS    , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_CLASS).toString());
					elusSP.put(PARAM_KEY_COMM_GROUP    , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_GROUP).toString());
					elusSP.put(PARAM_KEY_COMM_SUBGROUP , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_SUBGROUP).toString());
					elusSP.put(PARAM_KEY_ORDER_INDEX   , orderIndex);
					elusSP.put(PARAM_KEY_PROCESS       , process);

					returnSP = ServiceExecuter.execute(elusSP);
					returnSP.put(PARAM_KEY_ELUS_REF_NO, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE).toString());

					if (StringUtils.equals(process, USConstants.PROCESS_CONFIRM)) {
						formBag = USUtil.createElusExportForm(returnSP, elusSP.getAsString(PARAM_KEY_OID), false);
						if (j == 1)
							outBag = formBag;
					}

					orderIndex++;
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * EC_OPERATION_ENTRIES tablosundaki ihraç giriş drumundaki kayıtları liste halinde dönen servis AURORA Servis : MKK_GET_ELUS_EXPORT_LIST
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ELUS_EXPORT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_ELUS_EXPORT_LIST)
	public static CSBag getElusExportList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select eop.objid, eop.reference, eop.depositDate, eop.instDate, eop.depositMernisTaxNo, eop.csdAccIdOid, eop.custodyType, eop.amount,");
			queryBuilder.append("       eop.isinMic.isin.isin, aim.memberByMbrIdOid.mbrId, aim.mbrAccNo");
			queryBuilder.append("  from ECOperationEntry eop, Member mbr, AccsInMbr aim ");
			queryBuilder.append(" where eop.opType = :opType");
			queryBuilder.append("   and eop.opStat = :opStat");
			queryBuilder.append("   and eop.ecBranch.branchCode LIKE :branchCode");
			queryBuilder.append("   and eop.ecBranch.mbrIdOid = mbr.objid");
			queryBuilder.append("   and mbr.mbrId = :mbrId");
			queryBuilder.append("   and aim.account.objid = eop.csdAccIdOid");
			queryBuilder.append("   and exists (from ECBranchUserAuth eua where eua.mbrUser.mbrUsercode = :userCode and eua.ecBranch.objid = eop.ecBranch.objid ) ");
			queryBuilder.append("   and eop.custodyType LIKE :custodyType");
			queryBuilder.append("   and eop.depositMernisTaxNo LIKE :depositMernisTaxNo");
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_DEPOSIT_DATE).toString()))
				queryBuilder.append(" and trunc(eop.depositDate) = to_date(:depositDate,'YYYYMMDD')");
		
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_AK_MEMBER_CODE).toString()))
				queryBuilder.append(" and aim.memberByMbrIdOid.mbrId = :akMemberId");

			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_ACCOUNT_NO).toString()))
				queryBuilder.append(" and aim.mbrAccNo = :accountNo");

			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_ISIN).toString()))
				queryBuilder.append(" and eop.isinMic.isin.isin = :isin");

			queryBuilder.append(" order by eop.reference desc ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_OP_TYPE       ,  USConstants.OP_TYPE_EXPORT);
			query.setParameter(QUERY_PARAM_OP_STAT       ,  USConstants.GIRIS);
			query.setParameter(QUERY_PARAM_BRANCH_CODE   ,  inBag.get(PARAM_KEY_BRANCH_CODE).toString() + "%");
			query.setParameter(QUERY_PARAM_CUSTODY_TYPE  ,  inBag.get(PARAM_KEY_CUSTODY_TYPE).toString() + "%");
			query.setParameter(QUERY_PARAM_DEPOSIT_MERNIS_TAX_NO , inBag.get(PARAM_KEY_MERNIS_TAXNO).toString() + "%");
			query.setParameter(QUERY_PARAM_MBR_ID        ,  inBag.get(PARAM_KEY_MBR_ID).toString());
			query.setParameter(QUERY_PARAM_USER_CODE     ,  inBag.get(PARAM_KEY_MBR_USER_CODE).toString());
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_DEPOSIT_DATE).toString()))
				query.setParameter(QUERY_PARAM_DEPOSIT_DATE ,  inBag.get(PARAM_KEY_DEPOSIT_DATE).toString());
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_AK_MEMBER_CODE).toString()))
				query.setParameter(QUERY_PARAM_AK_MEMBER_ID ,  inBag.get(PARAM_KEY_AK_MEMBER_CODE).toString());

			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_ACCOUNT_NO).toString()))
				query.setParameter(QUERY_PARAM_ACCOUNT_NO ,  inBag.get(PARAM_KEY_ACCOUNT_NO).toString());

			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_ISIN).toString()))
				query.setParameter(QUERY_PARAM_ISIN ,  inBag.get(PARAM_KEY_ISIN).toString());

			List<Object[]> list = query.list();
			
			SP isinSP;
			SP invSP;
			String isin;
			Object[] opEntry;
			String todayStr = new MKKDateTime(true).toDateString();
			for (int i = 0; i < list.size(); i++) {
				opEntry = list.get(i);

				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OID          , opEntry[0].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE    , opEntry[1].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_DEPOSIT_DATE , MKKDateTimeUtil.formatAsMKKDate((Date) opEntry[2]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_EXPORT_DATE  , todayStr);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_MERNIS_VKN   , opEntry[4].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_CUSTODY_TYPE , opEntry[6].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT       , opEntry[7].toString());

				isin = opEntry[8].toString();

				isinSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);
				invSP  = USUtil.getInvestorsFromAccOid(opEntry[5].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE, isinSP.getAsString(PARAM_KEY_BRANCH_CODE));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_SEC_TYPES, isinSP.getAsString(PARAM_KEY_SEC_TYPES));

				for (int j = 0; j < invSP.getSize(PARAM_KEY_LIST); j++) {
					if (StringUtils.equals(opEntry[4].toString(), invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_MERNIS)) ||
					        StringUtils.equals(opEntry[4].toString(), invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TAX_NO))) {
						
						String jointAcc = invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_JOINT_ACC);
						if (jointAcc != null && !jointAcc.equals(KSPConstants.MUSTEREK_HESAP)) {
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_NAME_TITLE,
							        invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_FIRST_NAME) + " " +
							                invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_LAST_NAME) + " " +
							                invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TITLE));
						}
						else
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_NAME_TITLE, USUtil.getAccInMbrTitle(opEntry[5].toString()));
					}
				}

				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_TYPE      , isinSP.getAsString(PARAM_KEY_COMM_TYPE));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_CLASS     , isinSP.getAsString(PARAM_KEY_COMM_CLASS));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_GROUP     , isinSP.getAsString(PARAM_KEY_COMM_GROUP));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_SUBGROUP  , isinSP.getAsString(PARAM_KEY_COMM_SUBGROUP));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_AK_MEMBER_CODE , opEntry[9].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACCOUNT_NO     , opEntry[10].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN           , isin);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_YS_CODE        , isinSP.getAsString(PARAM_KEY_AUTH_MBR_ID));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_LAST_DEPO_DATE , isinSP.getAsString(PARAM_KEY_LAST_DEPOSIT_DATE));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * EC_OPERATION_FORMS tablosundaki ihraç / iptal formlarını listeleyen servis AURORA Servis : MKK_GET_ELUS_FORM_LIST
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ELUS_FORM_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_ELUS_FORM_LIST)
	public static CSBag getElusFormList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			MKKDateTime t1 = "".equals(inBag.get(PARAM_KEY_TARIH1).toString()) ? new MKKDateTime(true) : new MKKDateTime(inBag.get(PARAM_KEY_TARIH1).toString());
			MKKDateTime t2 = "".equals(inBag.get(PARAM_KEY_TARIH2).toString()) ? new MKKDateTime(true) : new MKKDateTime(inBag.get(PARAM_KEY_TARIH2).toString());
			if (MKKDateTimeUtil.isAfterDate(t1, new MKKDateTime(true)) || MKKDateTimeUtil.isAfterDate(t2, new MKKDateTime(true)) || MKKDateTimeUtil.isAfterDate(t1, t2)
			        || MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addMonths(t1, 1), t2))
				ExceptionHandler.throwCSException(
				        "Sorgu tarihleri Güncel tarihten küçük eşit olabilir, ilk tarih ikinci tarihten küçük eşit olabilir. Max. 30 günlük periyod için sorgu yapılabilir. ");

			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select eform.objid, mbr.mbrId, eop.ecBranch.branchCode,eop.instDate,aim.memberByMbrIdOid.mbrId, aim.mbrAccNo,eop.depositMernisTaxNo,eop.isinMic.isin.isin, eop.reference ");
			strBuffer.append("  from ECOperationEntry eop, Member mbr, AccsInMbr aim, ECOperationForm eform  ");
			strBuffer.append(" where eop.ecBranch.mbrIdOid = mbr.objid");
			strBuffer.append("   and mbr.mbrId LIKE :ldMemberId");
			strBuffer.append("   and aim.account.objid = eop.csdAccIdOid");
			strBuffer.append("   and aim.mbrAccNo LIKE :accountNo");
			strBuffer.append("   and aim.memberByMbrIdOid.mbrId LIKE :akMemberId");
			strBuffer.append("   and eop.opType =:opType");
			strBuffer.append("   and eop.opStat =:opStat");
			strBuffer.append("   and eop.ecBranch.branchCode LIKE :branchCode");
			strBuffer.append("   and eform.ecOpEntryOid = eop.objid");
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_TARIH1).toString()))
				strBuffer.append(" and trunc(eop.instDate) >= to_date(:date1,'YYYYMMDD')");
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_TARIH2).toString()))
				strBuffer.append(" and trunc(eop.instDate) <= to_date(:date2,'YYYYMMDD')");
			
			strBuffer.append("   and (eop.depositMernisTaxNo LIKE :depositMernisTaxNo or eop.depositMernisTaxNo is null)");
			strBuffer.append("   and eop.isinMic.isin.isin LIKE :isin");
			strBuffer.append(" order by eop.reference desc ");

			Session session = HibernateUtil.getSession();
			
			Query<Object[]> query = session.createQuery(strBuffer.toString());

			String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
			query.setParameter(QUERY_PARAM_OP_TYPE , opType);
			if (StringUtils.equals(USConstants.OP_TYPE_CANCEL, opType))
				query.setParameter(QUERY_PARAM_OP_STAT , USConstants.KABUL_ONAY);
			
			if (StringUtils.equals(USConstants.OP_TYPE_EXPORT, opType))
				query.setParameter(QUERY_PARAM_OP_STAT , USConstants.ONAY);
			
			query.setParameter(QUERY_PARAM_LD_MEMBER_ID , inBag.get(PARAM_KEY_LD_UYE_KODU).toString() + "%");
			query.setParameter(QUERY_PARAM_AK_MEMBER_ID , inBag.get(PARAM_KEY_AK_UYE_KODU).toString() + "%");
			query.setParameter(QUERY_PARAM_BRANCH_CODE  , inBag.get(PARAM_KEY_SUBE_KODU).toString()   + "%");
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_TARIH1).toString()))
				query.setParameter(QUERY_PARAM_DATE_1 , inBag.get(PARAM_KEY_TARIH1).toString());
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_TARIH2).toString()))
				query.setParameter(QUERY_PARAM_DATE_2 , inBag.get(PARAM_KEY_TARIH2).toString());
			
			query.setParameter(QUERY_PARAM_DEPOSIT_MERNIS_TAX_NO , inBag.get(PARAM_KEY_TCKN_VKN).toString() + "%");
			query.setParameter(QUERY_PARAM_ACCOUNT_NO    , inBag.get(PARAM_KEY_HESAP_NO).toString() + "%");
			query.setParameter(QUERY_PARAM_ISIN          , inBag.get(PARAM_KEY_ISIN).toString() + "%");

			List<Object[]> list = query.list();

			SP invSP;
			Object[] opEntry;
			for (int i = 0; i < list.size(); i++) {
				opEntry = list.get(i);

				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OID         , opEntry[0].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_UYE_KODU , opEntry[1].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE , opEntry[2].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OP_DATE     , MKKDateTimeUtil.formatAsMKKDate((Date) opEntry[3]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_AK_UYE_KODU , opEntry[4].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO      , opEntry[5].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE   , opEntry[8].toString());
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN        , opEntry[7].toString());

				invSP = USUtil.getElusInvestorInfo(opEntry[6].toString(), opEntry[4].toString(), opEntry[5].toString());

				if (opEntry[6] != null)
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_NAME_TITLE, invSP.existsAndNotEmpty(PARAM_KEY_HESAP_AD_SOYAD_UNVAN) ? invSP.getAsString(PARAM_KEY_HESAP_AD_SOYAD_UNVAN)
					        : invSP.getAsString(PARAM_KEY_ILK_AD_SOYAD_UNVAN));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * EC_OPERATION_FORMS tablosundaki ihraç / iptal formlarını indiren servis AURORA Servis : MKK_ELUS_DOWNLOAD_FORM
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_DOWNLOAD_FORM)
	public static CSBag elusDownloadForm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String process = inBag.get(PARAM_KEY_OP_TYPE).toString();
			String reportFileName = "";
			
			String purpose = "";
			if (StringUtils.equals(process, USConstants.OP_TYPE_EXPORT)) {
				purpose = USConstants.PURPOSE_ELUS_RP355_EXPORT;
				reportFileName = USConstants.ELUS_FORM_REPORT_FILE_NAME;
			}

			if (StringUtils.equals(process, USConstants.OP_TYPE_CANCEL)) {
				purpose = USConstants.PURPOSE_ELUS_RP355_CANCEL;
				reportFileName = USConstants.ELUS_CANCEL_FORM_REPORT_FILE_NAME;
			}

			SP messageSP = createMessage(inBag, KSPConstants.REPORTS, purpose);

			USUtil.accessControlAskForPrivilage(messageSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER),
			        KSPConstants.REPORTS,
			        messageSP.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE),
			        messageSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE), "");

			Session session = HibernateUtil.getSession();

			ECOperationForm eForm = session.get(ECOperationForm.class, inBag.get(PARAM_KEY_OID).toString());

			String formContent = "";
			if (eForm.getFormParameters() != null) {
				SP formParameterSP = new SP().convertXmlToSP(HibernateUtil.clobToString(eForm.getFormParameters()));

				if (StringUtils.equals(process, USConstants.OP_TYPE_CANCEL)) {
					// Fit to page MIKTAR and GUN params for Cancel Form
					USUtil.fit2PageCancelFormParameters(formParameterSP);
				}

				formContent = USUtil.getElusFormContent(reportFileName, formParameterSP);
			}
			else
				formContent = Base64Util.getBase64Encoder(eForm.getFormData().getBytes(1, Math.toIntExact(eForm.getFormData().length())));

			outBag.put(PARAM_KEY_CONTENT   , formContent);
			outBag.put(PARAM_KEY_FILE_NAME , "\\" + inBag.get(PARAM_KEY_REFERENCE).toString() + ".pdf");

			createScreenMessage(outBag, "Seçilen dosya indirilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	/**
	 * Ekran üzerinde elus formu oluşturan servis AURORA Servis : MKK_ELUS_CREATE_EXPORT_FORM
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_CREATE_EXPORT_FORM)
	public static CSBag createMkkElusExportForm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			CSBag csMsgBag = new CSBag();
			inBag.copyTo(csMsgBag);
			csMsgBag.put(KSPConstants.MESSAGE_PARAM_SENDER_USER, KSPConstants.MKK_BATCH_USER);
			csMsgBag.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			USUtil.accessControlProcessMessage(csMsgBag, USConstants.PURPOSE_ELUS_FORM_MESSAGE, true, KSPConstants.MKK_CODE, KSPConstants.ELUS);

			ECOperationEntry opEntry = session.get(ECOperationEntry.class, inBag.get(PARAM_KEY_OID).toString());

			Query<ECOperationStateLog> stateLogQuery = session.createQuery("select opStateLog from ECOperationStateLog opStateLog where opStateLog.ecOperationEntry.objid = :objid ");
			stateLogQuery.setParameter(QUERY_PARAM_OBJID,  opEntry.getObjid());

			List<ECOperationStateLog> stateLogList = stateLogQuery.list();
			
			String entryUser = "";
			String appUser = "";
			for (ECOperationStateLog stateLog : stateLogList) {
				if (stateLog.getNewOpStat().equals(USConstants.GIRIS))
					entryUser = USUtil.getElusUserCodeInfo(stateLog.getMessage().getObjid());
				else if (stateLog.getNewOpStat().equals(USConstants.ONAY))
					appUser = USUtil.getElusUserCodeInfo(stateLog.getMessage().getObjid());
				
				HibernateUtil.evict(stateLog);
			}

			inBag.put(PARAM_KEY_ENTRY_USERCODE , entryUser);
			inBag.put(PARAM_KEY_APP_USERCODE   , appUser);

			String akMbrId      = USUtil.call_ACCOUNT_GET_MEMBER("", "", opEntry.getCsdAccIdOid()).getAsString(PARAM_KEY_MBR_ID);
			SP ldMbrSP          = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getOpStartMbrIdOid(), "");
			SP akMbrSP          = USUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
			String ldMbrId      = ldMbrSP.getAsString(PARAM_KEY_MBR_ID);
			String ldMbrIdTitle = ldMbrSP.getAsString(PARAM_KEY_MBR_TITLE);
			String akMbrIdTitle = akMbrSP.getAsString(PARAM_KEY_MBR_TITLE);
			String accNo        = USUtil.getAccount(opEntry.getCsdAccIdOid()).getAsString(PARAM_KEY_ACC_NO);
			String isin         = opEntry.getIsinMic().getIsin().getIsin();

			inBag.put(PARAM_KEY_LD_MBR_ID_TITLE , ldMbrId + " - " + ldMbrIdTitle);
			inBag.put(PARAM_KEY_AK_MBR_ID_TITLE , akMbrId + " - " + akMbrIdTitle);
			inBag.put(PARAM_KEY_ACC_NO , accNo);
			inBag.put(PARAM_KEY_ISIN_DEF , isin + " - " + opEntry.getIsinMic().getIsin().getIsinDesc());

			// -------------------------------------------------------------------------
			// Investor bilgi kontrolü
			// -------------------------------------------------------------------------
			SP invSP = USUtil.getElusInvestorInfo(opEntry.getDepositMernisTaxNo(), akMbrId, accNo);
			
			if (!(invSP.existsKey(PARAM_KEY_HAS_INVESTOR) && invSP.get(PARAM_KEY_HAS_INVESTOR).toBoolean()))
				throw new KSPException("Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");

			inBag.put(PARAM_KEY_MERNIS_TAXNO , opEntry.getDepositMernisTaxNo());
			inBag.put(PARAM_KEY_REFERENCE    , null != opEntry.getReference() ? opEntry.getReference() : "");
			inBag.put(PARAM_KEY_NAME_TITLE   , invSP.getAsString(PARAM_KEY_AD_SOYAD_UNVAN));
			inBag.put(PARAM_KEY_ADDRESS      , invSP.getAsString(PARAM_KEY_ADDRESS));
			inBag.put(PARAM_KEY_TEL          , invSP.getAsString(PARAM_KEY_TEL));
			inBag.put(PARAM_KEY_EMAIL        , invSP.getAsString(PARAM_KEY_EMAIL));

			SP isinDetailSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);

			inBag.put(PARAM_KEY_COMM_TYPE_GROUP     , isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE)     + " - " + isinDetailSP.getAsString(PARAM_KEY_COMM_GROUP));
			inBag.put(PARAM_KEY_COMM_SUBGROUP_CLASS , isinDetailSP.getAsString(PARAM_KEY_COMM_SUBGROUP) + " - " + isinDetailSP.getAsString(PARAM_KEY_COMM_CLASS));
			inBag.put(PARAM_KEY_LAST_DEPOSIT_DATE   , isinDetailSP.getAsString(PARAM_KEY_LAST_DEPOSIT_DATE));
			inBag.put(PARAM_KEY_CUSTODY_TYPE        , opEntry.getCustodyType());
			inBag.put(PARAM_KEY_COMM_UNIT           , isinDetailSP.getAsString(PARAM_KEY_COMM_UNIT));

			ECBranch eCBranch = opEntry.getEcBranch();
			if (StringUtils.isNotEmpty(eCBranch.getAuthMbrIdOid())) {
				Member m = session.get(Member.class, eCBranch.getAuthMbrIdOid());
				inBag.put(PARAM_KEY_AUTH_MBR_ID , m.getMbrId() + " - " + m.getTitle());
			}
			else
				inBag.put(PARAM_KEY_AUTH_MBR_ID , "");

			inBag.put(PARAM_KEY_BRANCH_CODE_NAME , eCBranch.getBranchCode() + " - " + eCBranch.getBranchName());
			inBag.put(PARAM_KEY_BRANCH_ADDRESS   , eCBranch.getBranchAddress());
			inBag.put(PARAM_KEY_ELUS_REF_NO      , opEntry.getReference());
			inBag.put(PARAM_KEY_AMOUNT           , opEntry.getAmount().toString());
			inBag.put(PARAM_KEY_DEPOSIT_DATE     , MKKDateTimeUtil.formatAsMKKDate(opEntry.getDepositDate()));
			inBag.put(PARAM_KEY_EXPORT_DATE      , new MKKDateTime(true).toDateString());
			inBag.put(PARAM_KEY_OP_DATE          , new MKKDateTime(true).toDateString());

			Query<ECAnalysisResult> query = session.createQuery("select eca from ECAnalysisResult eca where eca.ecOperationEntry.objid = :objid order by eca.ecAnalysisName.analysisName asc");
			query.setParameter(QUERY_PARAM_OBJID, opEntry.getObjid());
			List<ECAnalysisResult> listAnalysis = query.list();
			int i = 1;
			for (int a = 0; a < listAnalysis.size(); a++) {
				ECAnalysisResult eAnalysisResult = listAnalysis.get(a);
				inBag.put(PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_NAME, eAnalysisResult.getEcAnalysisName().getAnalysisName());
				inBag.put(PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_RESULT, eAnalysisResult.getAnalysisResult());
				i++;
				if (i == 6)
					break;
			}

			// Prepare Form Data
			SP formSP = USUtil.prepareFormData(SPUtil.copyCSBagToSP(inBag));
			
			// Convert SP to CSBag and return
			outBag = SPUtil.copySPIntoCSBag(formSP);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DOWNLOAD_SELECTED_ELUS_EXPORT_AND_CANCEL_DOCUMENTS)
	public static CSBag downloadSelectedElusExportAndCancelDocuments(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String directory   = inBag.get(PARAM_KEY_DIRECTORY).toString();
		String processType = inBag.get(PARAM_KEY_OP_TYPE).toString();
		
		File tempZipFolder = null;
		try {
			createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_RP355_EXPORT_CANCEL_DOCUMENTS);

			int selectedFormCount = 0;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++)
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean())
					selectedFormCount++;

			if (selectedFormCount == 0)
				ExceptionHandler.throwCSException("Lütfen indirilecek olan kayıtları seçiniz.");

			int maxFileCount = Integer.parseInt(CacheUtil.getGeneralParamValue("RP355_ZIP_MAX_FILE_COUNT", "100"));
			if (selectedFormCount > maxFileCount)
				ExceptionHandler.throwCSException(String.format("Tek seferde %d kayıt indirebilirsiniz.", maxFileCount));
			
			// Used for create reports
			String reportFileName = "";
			// Unique file name for zipFolder ve zipFile
			String zipFolderName  = "";
			if (StringUtils.equals(processType, USConstants.OP_TYPE_EXPORT)) {
				reportFileName = USConstants.ELUS_FORM_REPORT_FILE_NAME;
				zipFolderName  = "Toplu_Ihrac_" + USUtil.generateRefNo(USConstants.OP_TYPE_EXPORT);
			}
			else if (StringUtils.equals(processType, USConstants.OP_TYPE_CANCEL)) {
				reportFileName = USConstants.ELUS_CANCEL_FORM_REPORT_FILE_NAME;
				zipFolderName  = "Toplu_Iptal_" + USUtil.generateRefNo(USConstants.OP_TYPE_CANCEL);
			}
			
			tempZipFolder = FileUtil.createTempFolder(zipFolderName);
			String tempZipFolderPath = tempZipFolder.getAbsoluteFile().toString(); 

			String formOid;
			String referenceNo;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toBoolean()) {
					formOid  = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OID).toString();
					referenceNo = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE).toString();
					
					// Creating reports for each selected for and writing to temporary folder for compressing
					writeToFileFormContent(processType, reportFileName, formOid, referenceNo, tempZipFolderPath);
				}					
			}
			
			// Compressing folder which contains all files of selected forms
			byte[] zipByteContent = FileUtil.addFolderToZip(tempZipFolder);
			
			// Converting zipFile to base64Encoded string for present to screen
			String zipContent = Base64Util.getBase64Encoder(zipByteContent);
			
			String userZipFilePath = directory.substring(0, directory.lastIndexOf("\\") + 1) + zipFolderName.concat(KSPConstants.FILE_EXTENSION_ZIP);
			outBag.put(PARAM_KEY_CONTENT              , zipContent);
			outBag.put(PARAM_KEY_PATH                 , userZipFilePath);
			outBag.put(PARAM_KEY_CORE_MESSAGE         , "Seçilen dosyalar " + userZipFilePath + " dosyasına indirilmiştir.");
			outBag.put(PARAM_KEY_CORE_INFO_MESSAGE_ID , KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			FileUtil.deleteFile(tempZipFolder);
		}
		
		return outBag;
	}
	
	private static void writeToFileFormContent(String processType, String reportFileName, String formOid, String referenceNo, String folderPath) throws KSPException {
		try {
			ECOperationForm eForm = HibernateUtil.getSession().get(ECOperationForm.class, formOid);

			byte[] fileContent;
			if (eForm.getFormParameters() != null) {
				SP formParameterSP = new SP().convertXmlToSP(HibernateUtil.clobToString(eForm.getFormParameters()));

				if (StringUtils.equals(processType, USConstants.OP_TYPE_CANCEL)) {
					// Fit to page MIKTAR and GUN params for Cancel Form
					USUtil.fit2PageCancelFormParameters(formParameterSP);
				}

				fileContent = USUtil.getElusFormByteContent(reportFileName, formParameterSP);
			}
			else
				fileContent = eForm.getFormData().getBytes(1, Math.toIntExact(eForm.getFormData().length()));

			Path filePath = Paths.get(folderPath, referenceNo.concat(KSPConstants.FILE_EXTENSION_PDF));
			FileUtil.writeByteArrayToFile(filePath, fileContent);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}