package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

public class RP398 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {
		SP spSql = new SP();
		StringBuilder sSql = new StringBuilder();
		int paramIndex = 0;

		StringBuilder queryStr = new StringBuilder();
		try {
			if (bagIn.get(KSPParameterConstants.PARAM_KEY_SELECTED).toString().equals("UYE"))
				queryStr.append(" DECODE(ELD.SEC_TYPE_CODES, ");
			else
				queryStr.append(" DECODE(ST.SEC_TYPE_CODE, ");

			SP allSecTypeSP = USUtil.getAllSecTypes();
			for (int i = 0; i < allSecTypeSP.getSize("LIST"); i++)
				queryStr.append("'" + allSecTypeSP.getAsString("LIST", i, "0") + "', '" + allSecTypeSP.getAsString("LIST", i, "1") + "',");
			queryStr.deleteCharAt(queryStr.length() - 1);
			queryStr.append(")");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		String uyeKodu1 = bagIn.get("UYE_KODU1").toString();

		String lisansBaslangicTarihi = bagIn.get("TARIH1").toString();
		String lisansBitisTarihi = bagIn.get("TARIH2").toString();

		if (bagIn.get(KSPParameterConstants.PARAM_KEY_SELECTED).toString().equals("UYE")) {
			sSql.append("SELECT ");
			sSql.append("MT.MBR_TYPE_DESC UYE_TIPI, ");
			sSql.append("M.MBR_ID UYE_KODU, ");
			sSql.append("M.TITLE UYE_UNVANI, ");
			sSql.append("to_char(ELD.LICENCE_START_DATE , 'dd/MM/YYYY') LISANS_BASLANGIC_TARIHI, ");
			sSql.append("to_char(ELD.LICENCE_END_DATE , 'dd/MM/YYYY') LISANS_BITIS_TARIHI, ");
			sSql.append("ELD.WAREHOUSE_CAPACITY KAPASITE, ");
			sSql.append("NULL ISLEM_DURUMU, ");
			sSql.append(queryStr.toString());
			sSql.append(" IHRAC_EDEBILECEGI_KIYMET, ");
			sSql.append("NULL SUBE_ADI, ");
			sSql.append("NULL YS_UYE_KODU, ");
			sSql.append("NULL YS_UNVAN, ");
			sSql.append("NULL ISLEM_GORDUGU_TICARET_BORSASI, ");
			sSql.append("NULL YETKILI_KULLANICILAR, ");
			sSql.append("NULL SUBE_KIYMET_TURU, ");
			sSql.append("NULL SUBE_ALT_KAPASITE_KIYMET_TURU, ");
			sSql.append("NULL SUBE_KIYMET_TURU_KAPASITE, ");
			sSql.append("NULL SUBE_KIYMET_TURU_ALT_KAPASITE, ");
			sSql.append("NULL SUBE_LISANS_BELGESI_KAPASITE ");
			sSql.append("FROM ");
			sSql.append("MEMBER_TYPES MT, ");
			sSql.append("MEMBERS M, ");
			sSql.append("EC_LDWH_DETAILS ELD ");
			sSql.append("WHERE ");
			sSql.append("MT.OBJID = M.MBR_TYPE_CODE_OID ");
			sSql.append("AND M.OBJID = ELD.MBR_ID_OID ");
			sSql.append("AND ELD.OP_STAT = 'ON' ");
			sSql.append("AND ELD.RECORD_STATUS = 'A' ");
			sSql.append("AND MT.RECORD_STATUS = 'A' ");
			sSql.append("AND M.RECORD_STATUS = 'A' ");

			if (StringUtils.isNotEmpty(uyeKodu1)) {
				sSql.append("AND M.MBR_ID = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", uyeKodu1);
			}
			if (StringUtils.isNotEmpty(lisansBaslangicTarihi)) {
				sSql.append("AND trunc(ELD.LICENCE_START_DATE) >= TO_DATE(?,'YYYYMMDD') ");
				spSql.put("PARAMS", paramIndex++, "-1", lisansBaslangicTarihi);
			}
			if (StringUtils.isNotEmpty(lisansBitisTarihi)) {
				sSql.append("AND trunc(ELD.LICENCE_END_DATE) <= TO_DATE(?,'YYYYMMDD') ");
				spSql.put("PARAMS", paramIndex++, "-1", lisansBitisTarihi);
			}

		}
		else if (bagIn.get(KSPParameterConstants.PARAM_KEY_SELECTED).toString().equals("SUBE")) {
			sSql.append("SELECT UYE_TIPI, ");
			sSql.append("UYE_KODU, ");
			sSql.append("UYE_UNVANI, ");
			sSql.append("LISANS_BASLANGIC_TARIHI, ");
			sSql.append("LISANS_BITIS_TARIHI, ");
			sSql.append("KAPASITE, ");
			sSql.append("ISLEM_DURUMU, ");
			sSql.append("IHRAC_EDEBILECEGI_KIYMET, ");
			sSql.append("SUBE_ADI, ");
			sSql.append("YS_UYE_KODU, ");
			sSql.append("YS_UNVAN, ");
			sSql.append("ISLEM_GORDUGU_TICARET_BORSASI, ");
			sSql.append("LISTAGG (YETKILI_KULLANICILAR, ', ') ");
			sSql.append("WITHIN GROUP (ORDER BY YETKILI_KULLANICILAR) ");
			sSql.append("YETKILI_KULLANICILAR, ");
			sSql.append("SUBE_KIYMET_TURU, ");
			sSql.append("SUBE_ALT_KAPASITE_KIYMET_TURU, ");
			sSql.append("SUBE_KIYMET_TURU_KAPASITE, ");
			sSql.append("SUBE_KIYMET_TURU_ALT_KAPASITE, ");
			sSql.append("SUBE_LISANS_BELGESI_KAPASITE ");
			sSql.append("FROM ( SELECT ");
			sSql.append("MT.MBR_TYPE_DESC UYE_TIPI, ");
			sSql.append("M.MBR_ID UYE_KODU, ");
			sSql.append("M.TITLE UYE_UNVANI, ");
			sSql.append("NULL LISANS_BASLANGIC_TARIHI, ");
			sSql.append("NULL LISANS_BITIS_TARIHI, ");
			sSql.append("NULL KAPASITE, ");
			sSql.append("DECODE (EB.BRANCH_OP_STAT,  'A', 'AKTİF',  'P', 'PASİF', 'S', 'İHRAÇ YAPAMAZ', 'I', 'iHRAÇ VE İPTAL YAPAMAZ', 'C', 'ASKIYA ALINMA - İHRAÇ YAPAMAZ', 'G', 'ASKIYA ALINMA - İHRAÇ İPTAL YAPAMAZ') ISLEM_DURUMU, ");
			sSql.append("NULL IHRAC_EDEBILECEGI_KIYMET, ");
			sSql.append("EB.BRANCH_NAME SUBE_ADI, ");
			sSql.append("ME.MBR_ID YS_UYE_KODU, ");
			sSql.append("ME.TITLE YS_UNVAN, ");
			sSql.append("ESE.STOCK_NAME ISLEM_GORDUGU_TICARET_BORSASI, ");
			sSql.append("MU.MBR_USERCODE YETKILI_KULLANICILAR, ");
			sSql.append(queryStr.toString());
			sSql.append(" SUBE_KIYMET_TURU, ");
			sSql.append("EBC.CAPACITY SUBE_KIYMET_TURU_KAPASITE, ");
			sSql.append("EB.CAPACITY SUBE_LISANS_BELGESI_KAPASITE, ");
			sSql.append("ECT.COMM_DESC SUBE_ALT_KAPASITE_KIYMET_TURU, ");
			sSql.append("EBSC.CAPACITY SUBE_KIYMET_TURU_ALT_KAPASITE  ");
			sSql.append("FROM ");
			sSql.append("MEMBERS M, ");
			sSql.append("MEMBERS ME, ");
			sSql.append("MEMBER_TYPES MT, ");
			sSql.append("MBR_USERS MU, ");
			sSql.append("EC_BRANCHES EB, ");
			sSql.append("EC_BRANCH_USER_AUTH EBU, ");
			sSql.append("EC_BRANCH_CPCITY EBC, ");
			sSql.append("EC_STOCK_EXCHANGES ESE, ");
			sSql.append("EC_COMMODITY_TYPES ECT, ");
			sSql.append("EC_BRANCH_SUB_CAPACITY EBSC, ");
			sSql.append("SEC_TYPES ST ");
			sSql.append("WHERE ");
			sSql.append("M.MBR_TYPE_CODE_OID = MT.OBJID ");
			sSql.append("AND M.OBJID = EB.MBR_ID_OID ");
			sSql.append("AND EB.AUTH_MBR_ID_OID = ME.OBJID (+)");
			sSql.append("AND EB.EC_STOCK_OID = ESE.OBJID ");
			sSql.append("AND EB.OBJID = EBU.BRANCH_OID ");
			sSql.append("AND EBU.MBR_USER_OID = MU.OBJID ");
			sSql.append("AND EB.OBJID = EBC.BRANCH_OID ");
			sSql.append("AND EBC.SEC_TYPE_OID = ST.OBJID ");
			sSql.append("AND EBSC.BRANCH_CAPACITY_OID (+) = EBC.OBJID ");
			sSql.append("AND EBSC.COMM_TYPE_OID = ECT.OBJID (+) ");
			sSql.append("AND EBC.OP_STAT = 'ON' ");
			sSql.append("AND M.RECORD_STATUS = 'A' ");
			sSql.append("AND ME.RECORD_STATUS (+) = 'A' ");
			sSql.append("AND MT.RECORD_STATUS = 'A' ");
			sSql.append("AND MU.RECORD_STATUS = 'A' ");
			sSql.append("AND EB.RECORD_STATUS = 'A' ");
			sSql.append("AND EBU.RECORD_STATUS = 'A' ");
			sSql.append("AND EBC.RECORD_STATUS = 'A' ");
			sSql.append("AND ESE.RECORD_STATUS = 'A' ");
			sSql.append("AND ST.RECORD_STATUS = 'A' ");
			sSql.append("AND ECT.RECORD_STATUS (+) = 'A' ");
			sSql.append("AND EBSC.RECORD_STATUS (+) = 'A' ");
			sSql.append("AND EBSC.OP_STAT (+) = 'ON' ");

			if (StringUtils.isNotEmpty(uyeKodu1)) {
				sSql.append("AND M.MBR_ID = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", uyeKodu1);
			}
			if (StringUtils.isNotEmpty(lisansBaslangicTarihi)) {
				sSql.append("AND ELD.LICENCE_START_DATE >= TO_DATE(?,'YYYYMMDD') ");
				spSql.put("PARAMS", paramIndex++, "-1", lisansBaslangicTarihi);
			}
			if (StringUtils.isNotEmpty(lisansBitisTarihi)) {
				sSql.append("AND ELD.LICENCE_END_DATE <= TO_DATE(?,'YYYYMMDD') ");
				spSql.put("PARAMS", paramIndex++, "-1", lisansBitisTarihi);
			}
			
			sSql.append("GROUP BY MT.MBR_TYPE_DESC, ");
			sSql.append("M.MBR_ID, ");
			sSql.append("M.TITLE, ");
			sSql.append("EB.BRANCH_OP_STAT, ");
			sSql.append("EB.BRANCH_NAME, ");
			sSql.append("ME.MBR_ID, ");
			sSql.append("ME.TITLE, ");
			sSql.append("ESE.STOCK_NAME, ");
			sSql.append("MU.MBR_USERCODE, ");
			sSql.append("ST.SEC_TYPE_CODE, ");
			sSql.append("EBC.CAPACITY, ");
			sSql.append("EBSC.CAPACITY, ");
			sSql.append("ECT.COMM_DESC, ");
			sSql.append("EB.CAPACITY    ");
			sSql.append(" UNION ALL ");

			sSql.append("SELECT ");
			sSql.append("MT.MBR_TYPE_DESC UYE_TIPI, ");
			sSql.append("M.MBR_ID UYE_KODU, ");
			sSql.append("M.TITLE UYE_UNVANI, ");
			sSql.append("NULL LISANS_BASLANGIC_TARIHI, ");
			sSql.append("NULL LISANS_BITIS_TARIHI, ");
			sSql.append("NULL KAPASITE, ");
			sSql.append("DECODE (EB.BRANCH_OP_STAT,'A', 'AKTİF', 'P', 'PASİF', 'S', 'İHRAÇ YAPAMAZ', 'I', 'iHRAÇ VE İPTAL YAPAMAZ', 'C', 'ASKIYA ALINMA - İHRAÇ YAPAMAZ', 'G', 'ASKIYA ALINMA - İHRAÇ İPTAL YAPAMAZ') ISLEM_DURUMU, ");
			sSql.append("NULL IHRAC_EDEBILECEGI_KIYMET, ");
			sSql.append("EB.BRANCH_NAME SUBE_ADI, ");
			sSql.append("ME.MBR_ID YS_UYE_KODU, ");
			sSql.append("ME.TITLE YS_UNVAN, ");
			sSql.append("ESE.STOCK_NAME ISLEM_GORDUGU_TICARET_BORSASI, ");
			sSql.append("'' YETKILI_KULLANICILAR, ");
			sSql.append(queryStr.toString());
			sSql.append(" SUBE_KIYMET_TURU, ");
			sSql.append("EBC.CAPACITY SUBE_KIYMET_TURU_KAPASITE, ");
			sSql.append("EB.CAPACITY SUBE_LISANS_BELGESI_KAPASITE, ");
			sSql.append("ECT.COMM_DESC SUBE_ALT_KAPASITE_KIYMET_TURU, ");
			sSql.append("EBSC.CAPACITY SUBE_KIYMET_TURU_ALT_KAPASITE  ");
			sSql.append("FROM ");
			sSql.append("MEMBERS M, ");
			sSql.append("MEMBERS ME, ");
			sSql.append("MEMBER_TYPES MT, ");
			sSql.append("EC_BRANCHES EB, ");
			sSql.append("EC_BRANCH_CPCITY EBC, ");
			sSql.append("EC_STOCK_EXCHANGES ESE, ");
			sSql.append("EC_COMMODITY_TYPES ECT, ");
			sSql.append("EC_BRANCH_SUB_CAPACITY EBSC, ");
			sSql.append("SEC_TYPES ST ");
			sSql.append("WHERE ");
			sSql.append("M.MBR_TYPE_CODE_OID = MT.OBJID ");
			sSql.append("AND M.OBJID = EB.MBR_ID_OID ");
			sSql.append("AND EB.AUTH_MBR_ID_OID = ME.OBJID (+) ");
			sSql.append("AND EB.EC_STOCK_OID = ESE.OBJID ");
			sSql.append("AND EB.OBJID = EBC.BRANCH_OID ");
			sSql.append("AND EBC.SEC_TYPE_OID = ST.OBJID ");
			sSql.append("AND EBSC.BRANCH_CAPACITY_OID (+) = EBC.OBJID ");
			sSql.append("AND EBSC.COMM_TYPE_OID = ECT.OBJID (+) ");
			sSql.append("AND EBC.OP_STAT = 'ON' ");
			sSql.append("AND M.RECORD_STATUS   = 'A' ");
			sSql.append("AND ME.RECORD_STATUS (+) = 'A' ");
			sSql.append("AND MT.RECORD_STATUS  = 'A' ");
			sSql.append("AND EB.RECORD_STATUS  = 'A' ");
			sSql.append("AND EBC.RECORD_STATUS = 'A' ");
			sSql.append("AND ESE.RECORD_STATUS = 'A' ");
			sSql.append("AND ST.RECORD_STATUS  = 'A' ");
			sSql.append("AND ECT.RECORD_STATUS (+) = 'A' ");
			sSql.append("AND EBSC.RECORD_STATUS (+) = 'A' ");
			sSql.append("AND EBSC.OP_STAT (+) = 'ON' ");
			sSql.append("AND NOT EXISTS (SELECT 1 FROM EC_BRANCH_USER_AUTH EBU WHERE ebu.BRANCH_OID = EB.OBJID AND ebu.RECORD_STATUS = 'A') ");
			if (StringUtils.isNotEmpty(uyeKodu1)) {
				sSql.append("AND M.MBR_ID = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", uyeKodu1);
			}
			if (StringUtils.isNotEmpty(lisansBaslangicTarihi)) {
				sSql.append("AND ELD.LICENCE_START_DATE >= TO_DATE(?,'YYYYMMDD') ");
				spSql.put("PARAMS", paramIndex++, "-1", lisansBaslangicTarihi);
			}
			if (StringUtils.isNotEmpty(lisansBitisTarihi)) {
				sSql.append("AND ELD.LICENCE_END_DATE <= TO_DATE(?,'YYYYMMDD') ");
				spSql.put("PARAMS", paramIndex++, "-1", lisansBitisTarihi);
			}

			sSql.append("GROUP BY ");
			sSql.append("MT.MBR_TYPE_DESC, ");
			sSql.append("M.MBR_ID, ");
			sSql.append("M.TITLE, ");
			sSql.append("EB.BRANCH_OP_STAT, ");
			sSql.append("EB.BRANCH_NAME, ");
			sSql.append("ME.MBR_ID, ");
			sSql.append("ME.TITLE, ");
			sSql.append("ESE.STOCK_NAME, ");
			sSql.append("ST.SEC_TYPE_CODE, ");
			sSql.append("EBC.CAPACITY, ");
			sSql.append("EBSC.CAPACITY, ");
			sSql.append("ECT.COMM_DESC, ");
			sSql.append("EB.CAPACITY  ");

			sSql.append(" ) ");

			sSql.append("GROUP BY UYE_TIPI, ");
			sSql.append("UYE_KODU, ");
			sSql.append("UYE_UNVANI, ");
			sSql.append("LISANS_BASLANGIC_TARIHI, ");
			sSql.append("LISANS_BITIS_TARIHI, ");
			sSql.append("KAPASITE, ");
			sSql.append("ISLEM_DURUMU, ");
			sSql.append("IHRAC_EDEBILECEGI_KIYMET, ");
			sSql.append("SUBE_ADI, ");
			sSql.append("YS_UYE_KODU, ");
			sSql.append("YS_UNVAN, ");
			sSql.append("ISLEM_GORDUGU_TICARET_BORSASI, ");
			sSql.append("SUBE_KIYMET_TURU, ");
			sSql.append("SUBE_KIYMET_TURU_KAPASITE, ");
			sSql.append("SUBE_LISANS_BELGESI_KAPASITE, ");
			sSql.append("SUBE_ALT_KAPASITE_KIYMET_TURU, ");
			sSql.append("SUBE_KIYMET_TURU_ALT_KAPASITE ");
		}
		spSql.put("SQL_STR", sSql.toString());
		return spSql;
	}

}
