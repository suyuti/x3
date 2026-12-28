package tr.com.mkk.ksp.ecommodity.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BH_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERANS_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_OR_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STARTER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPOSIT_DAY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

@Component(name = MksComponent.Ecommodity)
public class US30WS {
	
	private static final String QUERY_MEMBER_TYPE_L = "L";
	private static final String QUERY_MEMBER_TYPE_B = "B";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_US30_CANCEL)
	public SP cancellationApprove(SP spIn) throws KSPException {
		try {
			if (spIn.getAsStringNotFound("CUSTODY_TYPE").equals(USConstants.AYNEN) && !spIn.existsAndNotBlank("ADD_DEF_CODE"))
				throw new KSPException(ErrorConstants.US94_errorCode, "Depolama türü Aynen olduğu durumlarda ektanım bilgisi girilmesi zorunludur.");

			spIn.setServiceName(MksServiceEnum.ELUS_US30_NEW_CANCEL);

			spIn.put("FROM", USConstants.FROM_AK);
			spIn.put("OP_STAT_MBR_ID", spIn.getAsString("AK_MBR_ID"));
			spIn.put("REASON", USUtil.getCancelReasonOid());
			spIn.put("FROM_OI", "");
			SP returnSP = ServiceExecuter.execute(spIn);
			return returnSP;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	/**
	 * 
	 * @param SP spIn
	 * @return SP
	 * @throws KSPException
	 * @author fcephe
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_EXPORT_CANCEL_INFO)
	public SP elusExportCancelInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			if (QUERY_MEMBER_TYPE_B.equals(spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE))
					&& StringUtils.isBlank(spIn.getAsString(PARAM_KEY_BH_MEMBER_CODE)))
				throw new KSPException(ErrorConstants.US292_errorCode,
						"'queryMemberType' 'B' olduğunda 'bhMemberCode' alanı dolu olmalıdır.");

			if (QUERY_MEMBER_TYPE_L.equals(spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE))
					&& StringUtils.isBlank(spIn.getAsString(PARAM_KEY_LD_MEMBER_CODE)))
				throw new KSPException(ErrorConstants.US293_errorCode,
						"'queryMemberType' 'L' olduğunda 'ldMemberCode' alanı dolu olmalıdır.");
			
			accessControl(spIn);
			
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT");
			queryBuilder.append(" DISTINCT TO_CHAR (OPE.OP_DATE, 'dd/MM/yyyy') cancelDate,");
			queryBuilder.append(" LDMEM.MBR_ID ldMemberCode,");
			queryBuilder.append(" BRANCH.BRANCH_CODE branchCode,");
			queryBuilder.append(" ISIN.ISIN isin,");
			queryBuilder.append(" OPE.CUSTODY_TYPE type,");
			queryBuilder.append(" DECODE(REASON.OBJID , 'CIP', 'C', 'CUK','M','') reason,");
			queryBuilder.append(" SAD.ADD_DEF_CODE addDefCode,");
			queryBuilder.append(" SECTYPE.SEC_TYPE_CODE || '-' || SECTYPE.SEC_TYPE_DESC secTypeCodeDesc,");
			queryBuilder.append(" SECCLASS.SEC_CLASS_CODE || '-' || SECCLASS.SEC_CLASS_DESC secClassCodeDesc,");
			queryBuilder.append(" AKMEM.MBR_ID invMemberCode,");
			queryBuilder.append(" AIM.MBR_ACC_NO accountNo,");
			queryBuilder.append(" OPE.DEPOSIT_MERNIS_TAXNO identityOrTaxNo,");
			queryBuilder.append(" DECODE (ACCOUNT.JOINT_ACC,'J',(SELECT AIM.TITLE");
			queryBuilder.append(" FROM ACCS_IN_MBRS AIM,MEMBERS MBR");
			queryBuilder.append(" WHERE AIM.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND MBR.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND AIM.MBR_ID_OID = MBR.OBJID");
			queryBuilder.append(" AND AIM.CSD_ACC_ID_OID = OPE.CSD_ACC_ID_OID),(SELECT");
			queryBuilder.append(" NVL (INV.FIRST_NAME,'') || ' ' || NVL (INV.LAST_NAME,'') || '/-*MKK-*/' || NVL (INV.TITLE,'')");
			queryBuilder.append(" FROM INVESTORS INV WHERE");
			queryBuilder.append(" ( INV.MERNIS = OPE.DEPOSIT_MERNIS_TAXNO OR INV.TAX_NO = OPE.DEPOSIT_MERNIS_TAXNO )");
			queryBuilder.append(" AND INV.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND ROWNUM = 1)) AD_SOYAD_UNVAN,");
			queryBuilder.append(" OPE.OP_STAT DURUM_KODU,");
			queryBuilder.append(" STARTERMEM.MBR_ID starterMemberCode,");
			queryBuilder.append(" DECODE(OPE.OP_STAT , 'KO', OPE.DELIVERED_COMM_AMOUNT, OPE.AMOUNT) amount,");
			queryBuilder.append(" EOD.AMOUNT amountDetail,");
			queryBuilder.append(" EOD.DAY_COUNT depositDayCount");
			queryBuilder.append(" FROM");
			queryBuilder.append(" EC_OPERATION_ENTRIES OPE,");
			queryBuilder.append(" ACCS_IN_MBRS AIM,");
			queryBuilder.append(" MEMBERS AKMEM,");
			queryBuilder.append(" MEMBERS LDMEM,");
			queryBuilder.append(" EC_BRANCHES BRANCH,");
			queryBuilder.append(" ISINS_MICS ISINMIC,");
			queryBuilder.append(" ISINS ISIN,");
			queryBuilder.append(" EC_OPERATION_REASONS REASON,");
			queryBuilder.append(" MEMBERS STARTERMEM,");
			queryBuilder.append(" SEC_TYPES SECTYPE,");
			queryBuilder.append(" SEC_CLASSES SECCLASS,");
			queryBuilder.append(" ACCOUNTS ACCOUNT,");
			queryBuilder.append(" EC_OP_TRANSACTIONS OT,");
			queryBuilder.append(" SEC_ADDITIONAL_DEFS SAD,");
			queryBuilder.append(" EC_OP_DEPOSIT_DAY eod");
			queryBuilder.append(" WHERE");
			queryBuilder.append(" OPE.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND OT.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND BRANCH.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND AKMEM.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND LDMEM.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND SECTYPE.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND SECCLASS.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND ISIN.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND ACCOUNT.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND STARTERMEM.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND REASON.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND ISINMIC.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND AIM.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND EOD.RECORD_STATUS (+) = 'A'");
			queryBuilder.append(" AND OPE.BRANCH_OID = BRANCH.OBJID");
			queryBuilder.append(" AND OPE.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID");
			queryBuilder.append(" AND AIM.MBR_ID_OID = AKMEM.OBJID");
			queryBuilder.append(" AND BRANCH.MBR_ID_OID = LDMEM.OBJID");
			queryBuilder.append(" AND OPE.OP_TYPE = 'C'");
			queryBuilder.append(" AND OT.ISIN_MIC_OID = OPE.ISIN_MIC_OID");
			queryBuilder.append(" AND OPE.OBJID = OT.EC_OP_ENTRY_OID");
			queryBuilder.append(" AND SAD.OBJID = OT.ADD_DEF_CODE_OID");
			queryBuilder.append(" AND OPE.ISIN_MIC_OID = ISINMIC.OBJID");
			queryBuilder.append(" AND ISINMIC.ISIN_OID = ISIN.OBJID");
			queryBuilder.append(" AND OPE.REASON_OID = REASON.OBJID");
			queryBuilder.append(" AND OPE.OP_START_MBR_ID_OID = STARTERMEM.OBJID");
			queryBuilder.append(" AND SECTYPE.SEC_CLASS_CODE_OID = SECCLASS.OBJID");
			queryBuilder.append(" AND ISIN.DET_CLASS_CODE = SECTYPE.SEC_TYPE_CODE");
			queryBuilder.append(" AND OPE.CSD_ACC_ID_OID = ACCOUNT.OBJID");
			queryBuilder.append(" AND AIM.CSD_ACC_ID_OID = ACCOUNT.OBJID");
			queryBuilder.append(" AND EOD.EC_OP_ENTRY_OID(+) = OPE.OBJID");
			queryBuilder.append(" AND EXISTS (SELECT 1 FROM EC_OPERATION_STATE_LOGS KABULLOG");
			queryBuilder.append(" WHERE KABULLOG.RECORD_STATUS = 'A'");
			queryBuilder.append(" AND KABULLOG.EC_OP_ENTRY_OID = OPE.OBJID");
			queryBuilder.append(" AND KABULLOG.NEW_OP_STAT IN ('KO','IG', 'GR') )");
			queryBuilder.append(" AND OPE.REFERENCE =:referansNo");

			if (spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE).equals("L"))
				queryBuilder.append(" AND LDMEM.MBR_ID =:ldMemberCode");
			
			if (spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE).equals("B"))
				queryBuilder.append(" AND AKMEM.MBR_ID =:bhMemberCode");

			queryBuilder.append(" ORDER BY 1,3,4,5");

			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter("referansNo", spIn.getAsStringNotFound(PARAM_KEY_REFERANS_NO));

			if (spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE).equals("L"))
				query.setParameter("ldMemberCode", spIn.getAsStringNotFound(PARAM_KEY_LD_MEMBER_CODE));

			if (spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE).equals("B"))
				query.setParameter("bhMemberCode", spIn.getAsStringNotFound(PARAM_KEY_BH_MEMBER_CODE));

			List<Object[]> list = query.list();
			if (list.isEmpty())
				throw new KSPException(ErrorConstants.US294_errorCode,
						"Gönderilen referenceNo’ya ait kayıt bulunamamıştır.");

			spOut.put(PARAM_KEY_CANCEL_DATE, Tools.defaultEmptyIfNull(list.get(0)[0]));
			spOut.put(PARAM_KEY_LD_MEMBER_CODE, Tools.defaultEmptyIfNull(list.get(0)[1]));
			spOut.put(PARAM_KEY_BRANCH_CODE, Tools.defaultEmptyIfNull(list.get(0)[2]));
			spOut.put(PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(list.get(0)[3]));
			spOut.put(PARAM_KEY_TYPE, Tools.defaultEmptyIfNull(list.get(0)[4]));
			spOut.put(PARAM_KEY_REASON, Tools.defaultEmptyIfNull(list.get(0)[5]));
			spOut.put(PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(list.get(0)[6]));
			spOut.put(PARAM_KEY_SEC_TYPE_CODE_DESC, Tools.defaultEmptyIfNull(list.get(0)[7]));
			spOut.put(PARAM_KEY_SEC_CLASS_CODE_DESC, Tools.defaultEmptyIfNull(list.get(0)[8]));
			spOut.put(PARAM_KEY_INV_MEMBER_CODE, Tools.defaultEmptyIfNull(list.get(0)[9]));
			spOut.put(PARAM_KEY_ACCOUNT_NO, Tools.defaultEmptyIfNull(list.get(0)[10]));
			spOut.put(PARAM_KEY_IDENTITY_OR_TAX_NO, Tools.defaultEmptyIfNull(list.get(0)[11]));

			String[] firstLastTitle = Tools.defaultEmptyIfNull(list.get(0)[12]).split("/-*MKK-*/");

			spOut.put(PARAM_KEY_FIRST_LAST_NAME, firstLastTitle.length == 1 ? firstLastTitle[0].replace("/-*MKK-*/", "") : firstLastTitle[0]);
			spOut.put(PARAM_KEY_TITLE, firstLastTitle.length == 2 ? firstLastTitle[1] : "");
			spOut.put(PARAM_KEY_OP_STAT, Tools.defaultEmptyIfNull(list.get(0)[13]));
			spOut.put(PARAM_KEY_STARTER_MEMBER_CODE, Tools.defaultEmptyIfNull(list.get(0)[14]));
			spOut.put(PARAM_KEY_AMOUNT, Tools.defaultEmptyIfNull(list.get(0)[15]));
			spOut.put(PARAM_KEY_AMOUNT_DETAIL, Tools.defaultEmptyIfNull(list.get(0)[16]));
			spOut.put(PARAM_KEY_DEPOSIT_DAY_COUNT, Tools.defaultEmptyIfNull(list.get(0)[17]));

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	/**
	 * 
	 * @param message
	 * @throws KSPException
	 */
	private void accessControl(SP spIn) throws KSPException {

		if (QUERY_MEMBER_TYPE_B.equals(spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE)))
			USUtil.accessControlAskForPrivilage(spIn.getAsString(PARAM_KEY_SENDER), KSPConstants.ELUS,
					USConstants.ELUS_EXPORT_CANCEL_INFO, spIn.getAsString(PARAM_KEY_BH_MEMBER_CODE), null);
		
		else if (QUERY_MEMBER_TYPE_L.equals(spIn.getAsString(PARAM_KEY_QUERY_MEMBER_TYPE)))
			USUtil.accessControlAskForPrivilage(spIn.getAsString(PARAM_KEY_SENDER), KSPConstants.ELUS,
					USConstants.ELUS_EXPORT_CANCEL_INFO, spIn.getAsString(PARAM_KEY_LD_MEMBER_CODE), null);
		else
			throw new KSPException(ErrorConstants.US295_errorCode,
					"'queryMemberType' parametresi 'L','B' değerlerinden biri olmalıdır.");
	}
}