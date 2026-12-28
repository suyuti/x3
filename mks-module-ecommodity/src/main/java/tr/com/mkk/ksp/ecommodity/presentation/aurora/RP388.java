package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author ecirpan
 *
 */
public class RP388 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String subeKodu = bagIn.get("SUBE_KODU").toString();
		String isin = bagIn.get("ISIN").toString();
		String kiymetTipi = bagIn.get("KIYMET_TIPI").toString();
		String sonDepolamaTarihiBaslangic = bagIn.get("SON_DEPOLAMA_TARIHI_BASLANGIC").toString();
		String sonDepolamaTarihiBitis = bagIn.get("SON_DEPOLAMA_TARIHI_BITIS").toString();
		String hasatTarihi = bagIn.get("HASAT_DONEMI").toString();
		if (StringUtils.isNotEmpty(hasatTarihi))
			hasatTarihi = hasatTarihi.substring(0, 4);
		int index = 0;

		StringBuilder strSql = new StringBuilder();
		strSql.append(" select TO_CHAR (DET.LAST_DEPOSIT_DATE, 'DD/MM/YYYY') SON_DEPOLAMA_TARIHI, DET.HARVEST_DATE HASAT_TARIHI,CLAS.CLASS_DESC SINIF,TYP.COMM_UNIT OLCU_BIRIMI, ");
		strSql.append(" TYP.COMM_DESC TIP,BRANC.BRANCH_CODE SUBE_KODU,GRUP.GROUP_DESC GRUP_KODU,SEC.SEC_TYPE_DESC KIYMET_TIPI, ");
		strSql.append(" isin.det_class_code KIYMET_SINIFI, ");
		strSql.append(" SUB.SUB_GROUP_DESC ALT_GRUP,isin.isin ISIN,MBR.MBR_ID UYE_KODU,isin.isin_desc ISIN_ACIKLAMA, exc.STOCK_CODE||'-'||exc.STOCK_NAME BORSA_ADI_VE_UNVANI, ");
		strSql.append(" DECODE(det.origin, 'Y', 'Yerli', 'I', 'İthal', '') MENSEI ");
		strSql.append(" from EC_ISIN_DETAIL det,Ec_Comm_Classes clas, SEC_TYPES sec, ");
		strSql.append(" Ec_Commodity_Types typ,Ec_Comm_Groups grup, ");
		strSql.append(" Ec_Comm_Sub_Groups sub,Ec_Branches branc,ISINS isin, ");
		strSql.append(" ISINS_MICS mic ,MEMBERS mbr ,EC_STOCK_EXCHANGES exc ");
		strSql.append(" where DET.COMM_CLASS_OID = CLAS.OBJID (+) and DET.COMM_TYPE_OID = TYP.OBJID (+) ");
		strSql.append(" and DET.COMM_GROUP_OID = GRUP.OBJID (+) and DET.COMM_SUBGROUP_OID = SUB.OBJID (+) ");
		strSql.append(" and DET.BRANCH_OID = BRANC.OBJID and mic.objid = DET.ISIN_MIC_OID ");
		strSql.append(" and isin.OBJID = mic.ISIN_OID and branc.EC_STOCK_OID(+) = exc.OBJID  ");
		strSql.append(" and isin.det_class_code = SEC.SEC_TYPE_CODE and isin.mbr_id_oid=MBR.OBJID ");
		strSql.append(" and DET.RECORD_STATUS='A' and CLAS.RECORD_STATUS (+) = 'A' ");
		strSql.append(" and TYP.RECORD_STATUS (+) = 'A' and GRUP.RECORD_STATUS (+) = 'A' ");
		strSql.append(" and SUB.RECORD_STATUS (+) = 'A' and BRANC.RECORD_STATUS='A' ");
		strSql.append(" and isin.record_status='A' and mic.record_status='A' and exc.record_status (+)= 'A' ");

		if (StringUtils.isNotEmpty(uyeKodu)) {
			strSql.append("AND  MBR.MBR_ID =? ");
			spOut.put("PARAMS", index++, "-1", uyeKodu);
		}
		if (StringUtils.isNotEmpty(subeKodu)) {
			strSql.append("and BRANC.BRANCH_CODE =? ");
			spOut.put("PARAMS", index++, "-1", subeKodu);
		}
		if (StringUtils.isNotEmpty(isin)) {
			strSql.append("AND  ISIN.ISIN =? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}
		if (StringUtils.isNotEmpty(kiymetTipi)) {
			strSql.append("AND  SEC.SEC_TYPE_CODE =? ");
			spOut.put("PARAMS", index++, "-1", kiymetTipi);
		}
		if (StringUtils.isNotEmpty(sonDepolamaTarihiBaslangic)) {
			strSql.append(" and trunc(DET.LAST_DEPOSIT_DATE) >= to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", sonDepolamaTarihiBaslangic);
		}
		if (StringUtils.isNotEmpty(sonDepolamaTarihiBitis)) {
			strSql.append(" and trunc(DET.LAST_DEPOSIT_DATE) <= to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", sonDepolamaTarihiBitis);
		}
		if (StringUtils.isNotEmpty(hasatTarihi)) {
			strSql.append(" and DET.HARVEST_DATE = ? ");
			spOut.put("PARAMS", index++, "-1", hasatTarihi);
		}

		spOut.put("SQL_STR", strSql.toString());

		return spOut;

	}

}
