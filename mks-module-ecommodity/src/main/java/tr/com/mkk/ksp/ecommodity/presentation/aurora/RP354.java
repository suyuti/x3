package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCELDT1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCELDT2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RB_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUESTDT1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUESTDT2;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;

/**
 * RP354 Elüs İptal Raporu
 */

public class RP354 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spSql = new SP();
		StringBuilder sSql = new StringBuilder();
		int paramIndex = 0;

		sSql.append("    SELECT DISTINCT TO_CHAR (OPE.OP_DATE, 'dd/MM/yyyy') IPTAL_TARIHI, OPE.REFERENCE REF_NO, LDMEM.MBR_ID LD_UYE_KODU, ");
		sSql.append("           BRANCH.BRANCH_CODE SUBE_KODU, ISIN.ISIN ISIN, DECODE (OPE.CUSTODY_TYPE, 'A', 'MISLEN AÇIK', 'Z', 'MISLEN KAPALI', 'K', 'AYNEN') ISLEM_TIPI, ");
		sSql.append("           SECCLASS.SEC_CLASS_CODE||'-'||SECCLASS.SEC_CLASS_DESC KIYMET_SINIFI, ");
		sSql.append("           SECTYPE.SEC_TYPE_CODE||'-'||SECTYPE.SEC_TYPE_DESC KIYMET_TIPI, ");
		sSql.append("           AKMEM.MBR_ID AK_UYE_KODU, ");
		sSql.append("           AIM.MBR_ACC_NO HESAP_NO, ");
		sSql.append("           OPE.DEPOSIT_MERNIS_TAXNO TCKN_VKN, ");
		sSql.append("    DECODE (ACCOUNT.JOINT_ACC, ");
		sSql.append("           'J', (SELECT AIM.TITLE ");
		sSql.append("      FROM ACCS_IN_MBRS AIM, MEMBERS MBR ");
		sSql.append("     WHERE AIM.RECORD_STATUS = 'A' ");
		sSql.append("       AND MBR.RECORD_STATUS = 'A' ");
		sSql.append("       AND AIM.MBR_ID_OID = MBR.OBJID ");
		sSql.append("       AND AIM.CSD_ACC_ID_OID = OPE.CSD_ACC_ID_OID), ");
		sSql.append("   (SELECT    NVL (INV.FIRST_NAME, '') ");
		sSql.append("        || ' ' ");
		sSql.append("        || NVL (INV.LAST_NAME, '') ");
		sSql.append("        || ' ' ");
		sSql.append("        || NVL (INV.TITLE, '') ");
		sSql.append("      FROM INVESTORS INV ");
		sSql.append("     WHERE (   INV.MERNIS = OPE.DEPOSIT_MERNIS_TAXNO OR INV.TAX_NO = OPE.DEPOSIT_MERNIS_TAXNO )");
		sSql.append("           AND INV.RECORD_STATUS = 'A' ");
		sSql.append("           AND ROWNUM = 1)) AD_SOYAD_UNVAN, ");
		sSql.append("           STARTERMEM.MBR_ID BASLATAN_KURUM, ");
		sSql.append("           OPE.OP_STAT DURUM_KODU, ");
		sSql.append("           REASON.REASON IPTAL_NEDENI, ");
		sSql.append("           DECODE(OPE.OP_STAT ,'KO',OPE.DELIVERED_COMM_AMOUNT,OPE.AMOUNT) MIKTAR, ");
		sSql.append("           SAD.ADD_DEF_CODE EK_TANIM, ");
		sSql.append("           EOD.AMOUNT MIKTAR_DETAY,  ");
		sSql.append("           EOD.DAY_COUNT DEPO_GUN_SAYISI");
		sSql.append("      FROM EC_OPERATION_ENTRIES OPE, ");
		sSql.append("           ACCS_IN_MBRS AIM, ");
		sSql.append("           MEMBERS AKMEM, ");
		sSql.append("           MEMBERS LDMEM, ");
		sSql.append("           EC_BRANCHES BRANCH, ");
		sSql.append("           ISINS_MICS ISINMIC, ");
		sSql.append("           ISINS ISIN, ");
		sSql.append("           EC_OPERATION_REASONS REASON, ");
		sSql.append("           MEMBERS STARTERMEM, ");
		sSql.append("           SEC_TYPES SECTYPE, ");
		sSql.append("           SEC_CLASSES SECCLASS, ");
		sSql.append("           ACCOUNTS ACCOUNT, ");
		sSql.append("           EC_OP_TRANSACTIONS OT,");
		sSql.append("           SEC_ADDITIONAL_DEFS SAD, ");
		sSql.append("           EC_OP_DEPOSIT_DAY eod ");
		sSql.append("     WHERE OPE.RECORD_STATUS        = 'A' ");
		sSql.append("       AND OT.RECORD_STATUS         = 'A' ");
		sSql.append("       AND BRANCH.RECORD_STATUS     = 'A' ");
		sSql.append("       AND AKMEM.RECORD_STATUS      = 'A' ");
		sSql.append("       AND LDMEM.RECORD_STATUS      = 'A' ");
		sSql.append("       AND SECTYPE.RECORD_STATUS    = 'A' ");
		sSql.append("       AND SECCLASS.RECORD_STATUS   = 'A' ");
		sSql.append("       AND ISIN.RECORD_STATUS       = 'A' ");
		sSql.append("       AND ACCOUNT.RECORD_STATUS    = 'A' ");
		sSql.append("       AND STARTERMEM.RECORD_STATUS = 'A' ");
		sSql.append("       AND REASON.RECORD_STATUS     = 'A' ");
		sSql.append("       AND ISINMIC.RECORD_STATUS    = 'A' ");
		sSql.append("       AND AIM.RECORD_STATUS        = 'A' ");
		sSql.append("       AND EOD.RECORD_STATUS (+)    = 'A' ");
		sSql.append("       AND OPE.BRANCH_OID = BRANCH.OBJID  ");
		sSql.append("       AND OPE.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		sSql.append("       AND AIM.MBR_ID_OID = AKMEM.OBJID ");
		sSql.append("       AND BRANCH.MBR_ID_OID = LDMEM.OBJID ");
		sSql.append("       AND OPE.OP_TYPE = 'C' ");
		sSql.append("       AND OT.ISIN_MIC_OID = OPE.ISIN_MIC_OID ");
		sSql.append("       AND OPE.OBJID = OT.EC_OP_ENTRY_OID ");

		if (StringUtils.equals("D", bagIn.get(PARAM_KEY_RB_OP_STAT).toString()))
			sSql.append("   AND OT.OP_STAT = 'ON' ");
		else
			sSql.append("   AND OT.OP_STAT <> 'ON' ");

		sSql.append("       AND SAD.OBJID = OT.ADD_DEF_CODE_OID ");
		sSql.append("       AND OPE.ISIN_MIC_OID = ISINMIC.OBJID ");
		sSql.append("       AND ISINMIC.ISIN_OID = ISIN.OBJID ");
		sSql.append("       AND OPE.REASON_OID = REASON.OBJID ");
		sSql.append("       AND OPE.OP_START_MBR_ID_OID = STARTERMEM.OBJID ");
		sSql.append("       AND SECTYPE.SEC_CLASS_CODE_OID = SECCLASS.OBJID ");
		sSql.append("       AND ISIN.DET_CLASS_CODE = SECTYPE.SEC_TYPE_CODE ");
		sSql.append("       AND OPE.CSD_ACC_ID_OID = ACCOUNT.OBJID ");
		sSql.append("       AND AIM.CSD_ACC_ID_OID = ACCOUNT.OBJID ");
		sSql.append("       AND EOD.EC_OP_ENTRY_OID(+) = OPE.OBJID ");
		
		if (StringUtils.equals("U", bagIn.get(PARAM_KEY_RB_OP_STAT).toString())) {
			sSql.append("   AND EXISTS (select 1 from EC_OPERATION_STATE_LOGS TALEPLOG ");
			sSql.append(" WHERE TALEPLOG.RECORD_STATUS        		= 'A' ");
			sSql.append("   AND TALEPLOG.EC_OP_ENTRY_OID     		= OPE.OBJID ");
			sSql.append("   AND TALEPLOG.NEW_OP_STAT 				IN ('IG', 'GR') ");

			if (!bagIn.get(PARAM_KEY_REQUESTDT1).toString().equals("")) {
				sSql.append("AND trunc(TALEPLOG.CREATION_DATE) >= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_REQUESTDT1).toString());
			}

			if (!bagIn.get(PARAM_KEY_REQUESTDT2).toString().equals("")) {
				sSql.append("AND trunc(TALEPLOG.CREATION_DATE) <= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_REQUESTDT2).toString());
			}

			if (!bagIn.get(PARAM_KEY_CANCELDT1).toString().equals("")) {
				sSql.append("AND trunc(TALEPLOG.CREATION_DATE) >= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_CANCELDT1).toString());
			}

			if (!bagIn.get(PARAM_KEY_CANCELDT2).toString().equals("")) {
				sSql.append("AND trunc(TALEPLOG.CREATION_DATE) <= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_CANCELDT2).toString());
			}

			sSql.append(" ) ");
		}

		else if (StringUtils.equals("D", bagIn.get(PARAM_KEY_RB_OP_STAT).toString())) {
			sSql.append(  "AND EXISTS (SELECT 1 from EC_OPERATION_STATE_LOGS KABULLOG ");
			sSql.append("               WHERE KABULLOG.RECORD_STATUS   	    	= 'A' ");
			sSql.append("                 AND KABULLOG.EC_OP_ENTRY_OID 	    	= OPE.OBJID ");
			sSql.append("                 AND KABULLOG.NEW_OP_STAT    			= 'KO' ");

			if (!bagIn.get(PARAM_KEY_CANCELDT1).toString().equals("")) {
				sSql.append("AND trunc(KABULLOG.CREATION_DATE) >= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_CANCELDT1).toString());
			}

			if (!bagIn.get(PARAM_KEY_CANCELDT2).toString().equals("")) {
				sSql.append("AND trunc(KABULLOG.CREATION_DATE) <= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_CANCELDT2).toString());
			}

			if (!bagIn.get(PARAM_KEY_REQUESTDT1).toString().equals("")) {
				sSql.append("AND trunc(KABULLOG.CREATION_DATE) >= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_REQUESTDT1).toString());
			}

			if (!bagIn.get(PARAM_KEY_REQUESTDT2).toString().equals("")) {
				sSql.append("AND trunc(KABULLOG.CREATION_DATE) <= to_date(?,'YYYYMMDD') ");
				spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get(PARAM_KEY_REQUESTDT2).toString());
			}

			sSql.append(" ) ");
		}

		if (!bagIn.get("ISIN").toString().equals("")) {
			sSql.append("AND isin.isin = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("ISIN").toString());
		}
		if (!bagIn.get("LD_UYE_KODU").toString().equals("")) {
			sSql.append("AND ldMem.mbr_id = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("LD_UYE_KODU").toString());
		}
		if (!bagIn.get("SUBE_KODU").toString().equals("")) {
			sSql.append("AND branch.branch_code = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("SUBE_KODU").toString());
		}
		if (!bagIn.get("AK_UYE_KODU").toString().equals("")) {
			sSql.append("AND akMem.mbr_id = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("AK_UYE_KODU").toString());
		}
		if (!bagIn.get("HESAP_NO").toString().equals("")) {
			sSql.append("AND aim.mbr_acc_no = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("HESAP_NO").toString());
		}
		if (!bagIn.get("KIYMET_SINIFI").toString().equals("")) {
			sSql.append("AND secclass.sec_class_code = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("KIYMET_SINIFI").toString());
		}
		if (!bagIn.get("KIYMET_TIPI").toString().equals("")) {
			sSql.append("AND sectype.sec_type_code = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("KIYMET_TIPI").toString());
		}
		if (!bagIn.get(PARAM_KEY_ISLEM_TIPI).toString().equals("") && !bagIn.get("ISLEM_TIPI").toString().equals("T")) {
			sSql.append("AND ope.custody_type = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex++, "-1", bagIn.get("ISLEM_TIPI").toString());
		}
		if (!bagIn.get("DURUM_KODU").toString().equals("")) {
			sSql.append("AND ope.op_stat = ? ");
			spSql.put(PARAM_KEY_PARAMS, paramIndex, "-1", bagIn.get("DURUM_KODU").toString());
		}
		else {
			if (StringUtils.equals("D", bagIn.get(PARAM_KEY_RB_OP_STAT).toString()))
				sSql.append("AND ope.op_stat = ? ");
			else
				sSql.append("AND ope.op_stat <> ? ");
			
			spSql.put(PARAM_KEY_PARAMS, paramIndex, "-1", USConstants.KABUL_ONAY);

		}

		sSql.append(" ORDER BY 1,3,4,5 ");

		spSql.put("SQL_STR", sSql.toString());
		return spSql;
	}

}