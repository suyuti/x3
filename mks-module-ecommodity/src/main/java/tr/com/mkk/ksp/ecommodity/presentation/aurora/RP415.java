package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP415 extends AbstractReport {

	public static final String PARAMS = "PARAMS";
	@Override
	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		String ldMbrCode = bagIn.get(USConstants.US_LD_MBR_CODE).toString();
		String branchCode = bagIn.get(USConstants.US_BRANCH_CODE).toString();
		String secTypeCode = bagIn.get(USConstants.US_SEC_TYPE_CODE).toString();
		String lastDepositStartDate = bagIn.get(USConstants.US_LAST_DEPOSIT_START_DATE).toString();
		String lastDepositEndDate = bagIn.get(USConstants.US_LAST_DEPOSIT_END_DATE).toString();
		String harverstDate = bagIn.get(USConstants.US_HARVERST_DATE).toString();
		String opStat = bagIn.get(USConstants.US_OP_STAT).toString();
		String reference = bagIn.get(USConstants.US_REFERENCE).toString();
		String origin = bagIn.get(USConstants.US_ORIGIN).toString();
		String entryDate = bagIn.get(USConstants.US_ENTRY_DATE).toString();
		String approveDate = bagIn.get(USConstants.US_APPROVE_DATE).toString();



		if (StringUtils.isNotEmpty(harverstDate))
			harverstDate = harverstDate.substring(0, 4);
		int index = 0;

		StringBuilder strSql = new StringBuilder();
		
		strSql.append(" SELECT");
		strSql.append(" e.REFERENCE REFERENCE,");
		strSql.append(" NVL(e.ISIN, '') ISIN,");
		strSql.append(" NVL(e.ISIN_DESC, '') ISIN_DESC,");
		strSql.append(" DECODE(e.OP_STAT,'MG','MKK Giriş','MO','MKK Onay','IP','İptal','IG','İlk Giriş','IO','İlk Onay','ON','Onay','') OP_STAT,");
		strSql.append(" (");
		strSql.append(" SELECT NVL(to_char(m1.RECEIVED_DATE,'DD/MM/YYYY'), '')");
		strSql.append(" FROM  FAZ1ADM2.MESSAGES m1");
		strSql.append(" WHERE  m1.RECORD_STATUS = 'A'");
		strSql.append(" AND e.ENTRY_MSG_ID_OID IS NOT NULL");
		strSql.append(" AND m1.OBJID = e.ENTRY_MSG_ID_OID ) ENTRY_DATE,");
		strSql.append(" (");
		strSql.append(" SELECT NVL(to_char(m2.RECEIVED_DATE,'DD/MM/YYYY'), '')");
		strSql.append(" FROM  FAZ1ADM2.MESSAGES m2");
		strSql.append(" WHERE  m2.RECORD_STATUS = 'A'");
		strSql.append(" AND e.APPROVE_MSG_ID_OID IS NOT NULL");
		strSql.append(" AND m2.OBJID = e.APPROVE_MSG_ID_OID ) APPROVE_DATE,");
		strSql.append(" (");
		strSql.append(" SELECT mbr_id");
		strSql.append(" FROM  FAZ1ADM2.MEMBERS");
		strSql.append(" WHERE  RECORD_STATUS = 'A' AND objid = e.MBR_ID_OID) LD_MBR_CODE,");
		strSql.append(" b.BRANCH_CODE BRANCH_CODE,");
		strSql.append(" (");
		strSql.append(" SELECT sc.SEC_CLASS_CODE ||' - ' || sc.SEC_CLASS_DESC");
		strSql.append(" FROM FAZ1ADM2.SEC_TYPES st,");
		strSql.append(" FAZ1ADM2.SEC_CLASSES sc");
		strSql.append(" WHERE st.RECORD_STATUS = 'A'");
		strSql.append(" AND sc.RECORD_STATUS = 'A'");
		strSql.append(" AND st.SEC_TYPE_CODE = e.DET_CLASS_CODE");
		strSql.append(" AND st.SEC_CLASS_CODE_OID = sc.OBJID) SEC_CLASS_CODE,");
		
		strSql.append(" (SELECT st.SEC_TYPE_CODE ||' - ' || st.SEC_TYPE_DESC");
		strSql.append(" FROM FAZ1ADM2.SEC_TYPES st");
		strSql.append(" WHERE st.RECORD_STATUS = 'A'");
		strSql.append(" AND st.SEC_TYPE_CODE = e.DET_CLASS_CODE) SEC_TYPE_CODE,");		
		strSql.append(" (");
		strSql.append(" SELECT COMM_CODE || '-' || COMM_DESC");
		strSql.append(" FROM FAZ1ADM2.EC_COMMODITY_TYPES  WHERE RECORD_STATUS = 'A'");
		strSql.append(" AND objid = e.COMM_TYPE_OID ) COMM_TYPE_CODE,");
		strSql.append(" (");
		strSql.append(" SELECT GROUP_CODE || '-' || GROUP_DESC");
		strSql.append(" FROM FAZ1ADM2.EC_COMM_GROUPS");
		strSql.append(" WHERE RECORD_STATUS = 'A' AND objid = e.COMM_GROUP_OID ) COMM_GROUP_CODE,");
		strSql.append(" (");
		strSql.append(" SELECT CLASS_CODE || '-' || CLASS_DESC");
		strSql.append(" FROM FAZ1ADM2.EC_COMM_CLASSES");
		strSql.append(" WHERE RECORD_STATUS = 'A'");
		strSql.append(" AND objid = e.COMM_CLASS_OID ) COMM_CLASS_CODE,");
		strSql.append(" (");
		strSql.append(" SELECT SUB_GROUP_CODE || '-' || SUB_GROUP_DESC");
		strSql.append(" FROM  FAZ1ADM2.EC_COMM_SUB_GROUPS");
		strSql.append(" WHERE RECORD_STATUS = 'A'");
		strSql.append(" AND objid = e.COMM_SUBGROUP_OID ) COMM_SUBGROUP_CODE,");
		strSql.append(" e.HARVEST_DATE HARVERST_DATE,");
		strSql.append(" decode(e.ORIGIN,'I','İthal','Y','Yerli') ORIGIN,");
		strSql.append(" to_char(e.LAST_DEPOSIT_DATE,'DD/MM/YYYY') LAST_DEPOSIT_DATE,");
		strSql.append(" e.REFUSE_REASON REFUSE_REASON,");
		strSql.append(" (");
		strSql.append(" SELECT NVL(mu1.MBR_USERCODE, '')");
		strSql.append(" FROM  FAZ1ADM2.MESSAGES m1,");
		strSql.append(" FAZ1ADM2.MBR_USERS mu1");
		strSql.append(" WHERE  m1.RECORD_STATUS = 'A'");
		strSql.append(" AND e.ENTRY_MSG_ID_OID IS NOT NULL");
		strSql.append(" AND m1.OBJID = e.ENTRY_MSG_ID_OID");
		strSql.append(" AND m1.SDR_USERCODE_OID = mu1.OBJID ) ENTRY_USER,");
		strSql.append(" (");
		strSql.append(" SELECT NVL(mu2.MBR_USERCODE, '')");
		strSql.append(" FROM  FAZ1ADM2.MESSAGES m2,");
		strSql.append(" FAZ1ADM2.MBR_USERS mu2");
		strSql.append(" WHERE m2.RECORD_STATUS = 'A'");
		strSql.append(" AND e.APPROVE_MSG_ID_OID IS NOT NULL");
		strSql.append(" AND m2.OBJID = e.APPROVE_MSG_ID_OID");
		strSql.append(" AND m2.SDR_USERCODE_OID = mu2.OBJID ) APPROVE_USER, ");
		strSql.append(" DECODE(NVL(e.ERROR_DESC, ''),'','',e.ERROR_CODE ||' '|| e.ERROR_DESC) ERROR_DESC, " );
		strSql.append(" NVL(e.TVS_CODE, '') TVS_CODE " );
		strSql.append(" FROM  FAZ1ADM2.ELUS_ISIN_ENTRY e,  FAZ1ADM2.EC_BRANCHES b ");
		strSql.append(" WHERE e.RECORD_STATUS = 'A'");
		strSql.append(" and b.RECORD_STATUS = 'A'");
		strSql.append(" and b.objid = e.BRANCH_OID ");

		
		if (StringUtils.isNotEmpty(ldMbrCode)) {
			strSql.append("AND  e.MBR_ID_OID =? ");
			spOut.put(PARAMS, index++, "-1", new MemberModel().findByMbrId(ldMbrCode).getObjid());
		}
		
		if (StringUtils.isNotEmpty(branchCode)) {
			strSql.append("AND  b.MBR_ID_OID = e.mbr_id_oid ");
			strSql.append("AND  b.BRANCH_CODE = ? ");
			spOut.put(PARAMS, index++, "-1", branchCode);
		}
		
		if (StringUtils.isNotEmpty(secTypeCode)) {
			strSql.append("AND  e.det_class_code =? ");
			spOut.put(PARAMS, index++, "-1", secTypeCode);
		}
		
		if (StringUtils.isNotEmpty(lastDepositStartDate)) {
			strSql.append("AND  e.LAST_DEPOSIT_DATE >= to_date(?, 'YYYYMMDD') ");
			spOut.put(PARAMS, index++, "-1", lastDepositStartDate);
		}	
		
		if (StringUtils.isNotEmpty(lastDepositEndDate)) {
			strSql.append("AND  e.LAST_DEPOSIT_DATE <= to_date(?, 'YYYYMMDD') ");
			spOut.put(PARAMS, index++, "-1", lastDepositEndDate);
		}				

		
		if (StringUtils.isNotEmpty(harverstDate)) {
			strSql.append("AND  e.HARVEST_DATE = ? ");
			spOut.put(PARAMS, index++, "-1", harverstDate);
		}
		
		if (StringUtils.isNotEmpty(opStat)) {
			strSql.append("AND  e.OP_STAT = ? ");
			spOut.put(PARAMS, index++, "-1", opStat);
		}		
		
		
		if (StringUtils.isNotEmpty(reference)) {
			strSql.append("AND  e.REFERENCE = ? ");
			spOut.put(PARAMS, index++, "-1", reference);
		}		
				
		if (StringUtils.isNotEmpty(origin)) {
			strSql.append("AND  e.ORIGIN = ? ");
			spOut.put(PARAMS, index++, "-1", origin);
		}			
		
		if (StringUtils.isNotEmpty(entryDate)) {
			
			strSql.append(" and exists (SELECT 1  FROM");
			strSql.append(" FAZ1ADM2.MESSAGES m1");
			strSql.append(" WHERE");
			strSql.append(" m1.RECORD_STATUS = 'A'");
			strSql.append(" AND m1.OBJID = e.ENTRY_MSG_ID_OID  "); 
			strSql.append(" AND  m1.received_date = to_date(?, 'YYYYMMDD') )");
			spOut.put(PARAMS, index++, "-1", entryDate);
		}	
		
		if (StringUtils.isNotEmpty(approveDate)) {
			strSql.append(" and exists (SELECT 1  FROM");
			strSql.append(" FAZ1ADM2.MESSAGES m2");
			strSql.append(" WHERE");
			strSql.append(" m2.RECORD_STATUS = 'A'");
			strSql.append(" AND m2.OBJID = e.APPROVE_MSG_ID_OID  "); 
			strSql.append(" AND  m2.received_date = to_date(?, 'YYYYMMDD') )");			
			spOut.put(PARAMS, index++, "-1", approveDate);
		}		
		
		
		strSql.append(" order by e.reference ");


		spOut.put("SQL_STR", strSql.toString());

		return spOut;

	}

}
