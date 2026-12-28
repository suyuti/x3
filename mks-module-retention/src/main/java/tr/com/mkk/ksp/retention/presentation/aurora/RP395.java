/**
 * 
 */
package tr.com.mkk.ksp.retention.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.retention.internal.RetentionConstants;
import tr.com.mkk.ksp.retention.internal.RetentionUtil;

/**
 * @author mcopur
 *
 */
public class RP395 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String sqlStr = "";
		sqlStr += " SELECT /* RP395 - Yetkili Sınıflandırıcı Analiz İşlemleri Log Raporu */ " +
				" MYS.MBR_ID YS_UYE_KODU,  " +
				" MLD.MBR_ID LD_UYE_KODU, " +
				" MYS.TITLE YS_UYE_UNVAN," +
				" MLD.TITLE LD_UYE_UNVAN," +
				" EB.BRANCH_CODE SUBE_KODU, " +
				" I.ISIN ISIN, " +
				" ST.SEC_TYPE_DESC KIYMET_TIPI, " +
				" EC.COMM_DESC URUN_TIPI, " +
				" EG.GROUP_DESC GRUP, " +
				" ECL.CLASS_DESC SINIF, " +
				" ESG.SUB_GROUP_DESC ALT_GRUP, " +
				" DECODE (E.OP_TYPE,  'I', 'Artırım',  'D', 'Azaltım', 'E', 'İhraç') " +
				" ISLEM_TURU, " +
				" E.AMOUNT MIKTAR, " +
				" to_char(E.OP_DATE, 'dd/MM/yyyy HH24:MI:ss') TARIH, " +
				" MUG.MBR_USERCODE GIRIS_KULLANICISI, " +
				" MUO.MBR_USERCODE ONAY_KULLANICISI " +
				" FROM EC_ANALYZE_AMOUNT_OPERATIONS E, " +
				" ISINS_MICS IM, " +
				" MEMBERS MYS, " +
		        " EC_BRANCHES MYS_EB, " +
				" ISINS I, " +
				" EC_ISIN_DETAIL EI, " +
				" EC_COMMODITY_TYPES EC, " +
				" EC_COMM_CLASSES ECL, " +
				" EC_COMM_GROUPS EG, " +
				" EC_COMM_SUB_GROUPS ESG, " +
				" EC_BRANCHES EB, " +
				" MEMBERS MLD, " +
				" MESSAGES MGIR, " +
				" MESSAGES MONY, " +
				" MBR_USERS MUG, " +
				" MBR_USERS MUO, " +
				" SEC_TYPES ST " +
		        " WHERE I.OBJID = IM.ISIN_OID " +
				" AND E.ISIN_MIC_OID = IM.OBJID " +
				" AND EI.ISIN_MIC_OID = IM.OBJID " +
				" AND EI.COMM_TYPE_OID = EC.OBJID(+) " +
				" AND EI.COMM_CLASS_OID = ECL.OBJID(+) " +
				" AND EI.COMM_GROUP_OID = EG.OBJID(+) " +
				" AND EI.COMM_SUBGROUP_OID = ESG.OBJID(+) " +
				" AND EB.MBR_ID_OID = MLD.OBJID " +
		        " AND MYS_EB.AUTH_MBR_ID_OID = MYS.OBJID " +
				" AND EB.OBJID = EI.BRANCH_OID " +
		        " AND MYS_EB.OBJID = EI.BRANCH_OID " +
				" AND E.ENTRY_MSG_ID_OID = MGIR.OBJID " +
				" AND E.APPROVE_MSG_ID_OID = MONY.OBJID(+) " +
				" AND MGIR.SDR_USERCODE_OID = MUG.OBJID " +
				" AND MONY.SDR_USERCODE_OID = MUO.OBJID(+) " +
				" AND EC.SEC_TYPE_CODE_OID = ST.OBJID " +
				" AND E.RECORD_STATUS = 'A' " +
				" AND IM.RECORD_STATUS = 'A' " +
				" AND I.RECORD_STATUS = 'A' " +
				" AND EI.RECORD_STATUS = 'A' " +
				" AND EC.RECORD_STATUS = 'A' " +
				" AND ECL.RECORD_STATUS(+) = 'A' " +
				" AND EG.RECORD_STATUS(+) = 'A' " +
				" AND ESG.RECORD_STATUS(+) = 'A' " +
				" AND E.OP_STAT in ('GR','ON') ";

		if (bagIn.existsBagKey("YS_UYE_KODU") && !bagIn.get("YS_UYE_KODU").toString().equals("")) {
			sqlStr += "  AND MYS.MBR_ID = ? ";
			spOut.put("PARAMS", index, "-1", bagIn.get("YS_UYE_KODU").toString());
			index++;
		}

		if (bagIn.existsBagKey("LD_UYE_KODU") && !bagIn.get("LD_UYE_KODU").toString().equals("")) {
			sqlStr += "  AND MLD.MBR_ID = ? ";
			spOut.put("PARAMS", index, "-1", bagIn.get("LD_UYE_KODU").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TARIHI1") && !bagIn.get("ISLEM_TARIHI1").toString().equals("")) {
			sqlStr += "  AND trunc(E.OP_DATE) >= TO_DATE(?, 'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", bagIn.get("ISLEM_TARIHI1").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TARIHI2") && !bagIn.get("ISLEM_TARIHI2").toString().equals("")) {
			sqlStr += "   AND trunc(E.OP_DATE) <= TO_DATE(?, 'YYYYMMDD') ";
			spOut.put("PARAMS", index, "-1", bagIn.get("ISLEM_TARIHI2").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TURU") && (!StringUtils.isEmpty(bagIn.get("ISLEM_TURU").toString()))) {
			sqlStr += " AND E.OP_TYPE = ? ";
			spOut.put("PARAMS", index, "-1", bagIn.get("ISLEM_TURU").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr += "  AND I.ISIN = ? ";
			spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		sqlStr += " ORDER BY E.OP_DATE DESC, YS_UYE_KODU, LD_UYE_KODU, ISIN   ";

		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;

	}

	/**
	 * Service:MKK_GET_MEMBER_TYPE
	 * 
	 * @param
	 * @return
	 * @throws CSException
	 * @throws DaoException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_MEMBER_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_MEMBER_TYPE)
 public static CSBag getMemberType(CSBag inBag) throws CSException, KSPException {
		SP member = null;
		CSBag outBag = new CSBag();
		String mbrId = inBag.get("MBR_ID").toString();
		try {
			member = RetentionUtil.getMemberById(mbrId);
			outBag.put("MBR_TYPE_CODE", member.getAsString("MBR_TYPE_CODE"));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}
}
