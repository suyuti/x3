package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP297 report.
 * 
 * @author yyilmaz
 * @date 18.03.2009
 */
public class RP297 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP outSp = new SP();

		String isin = inBag.get("ISIN").toString();
		String kiymetSinifi = inBag.get("KIYMET_SINIFI").toString();
		String ihracciUye = inBag.get("IHRACCI_UYE").toString();
		String borsaIslemDurumu = inBag.get("BORSA_ISLEM_DURUMU").toString();
		String borsaDisiIslemDurumu = inBag.get("BORSA_DISI_ISLEM_DURUMU").toString();
		String hukukiDurum = inBag.get("HUKUKI_DURUM").toString();
		String mbrId = inBag.get("VAR_MBR").toString();

		StringBuilder strSql = new StringBuilder();
		strSql.append("select i.ISIN as ISIN,i.ISIN_DESC as ISIN_ACIKLAMA, ");
		strSql.append("ST.SEC_TYPE_DESC as KIYMET_SINIFI, ");
		strSql.append("MEM.MBR_ID as IHRACCI_UYE, ");
		strSql.append("IMICS.EXCH_CODE as BORSA_KODU, ");
		strSql.append("DECODE(SOP.EXCHANGE_STATE,1,'Geçici İşlem Görmekten Men',2,'Borsa Pazarlarından Sürekli İhraç') as BORSA_ISLEM_DURUMU, ");
		strSql.append("DECODE(SOP.OF_EXCHANGE_STATE,'E','Evet') as BORSA_DISI_ISLEM_DURUMU, ");
		strSql.append("DECODE(SOP.LEGAL_STATE,'I','İflas','T','Tasfiye') as HUKUKI_DURUM ");
		strSql.append("FROM ");
		strSql.append("SEC_OP_STATES SOP, ");
		strSql.append("ISINS_MICS imics, ");
		strSql.append("isins i, ");
		strSql.append("mics m, ");
		strSql.append("SEC_TYPES st , ");
		strSql.append("SEC_CLASSES sc, ");
		strSql.append("Members mem ");

		if (!mbrId.equals("")) {
			strSql.append(" ,MEMBERS mbr ");
		}

		strSql.append("where IMICS.OBJID=SOP.ISIN_MIC_OID ");
		strSql.append("and IMICS.ISIN_OID=I.OBJID ");
		strSql.append("and IMICS.MIC_OID=M.OBJID ");
		strSql.append("and ST.SEC_TYPE_CODE=I.DET_CLASS_CODE ");
		strSql.append("and SC.OBJID=ST.SEC_CLASS_CODE_OID ");
		strSql.append("and I.MBR_ID_OID=MEM.OBJID ");
		strSql.append("and SOP.OP_STAT='ON' ");
		strSql.append("and SOP.RECORD_STATUS='A' ");
		strSql.append("and IMICS.RECORD_STATUS='A' ");
		strSql.append("and I.RECORD_STATUS='A' ");
		strSql.append("and M.RECORD_STATUS='A' ");
		strSql.append("and ST.RECORD_STATUS='A' ");
		strSql.append("and MEM.RECORD_STATUS='A' ");
		strSql.append("and SC.RECORD_STATUS='A' ");

		if (!mbrId.equals("")) {
			strSql.append(" AND MBR.RECORD_STATUS='A' ");
			strSql.append(" AND i.MBR_ID_OID=MBR.OBJID ");
			strSql.append(" AND MBR.MBR_ID = ? ");
			outSp.put("PARAMS", outSp.getSize("PARAMS"), "-1", mbrId);
		}

		if (!StringUtils.isEmpty(isin)) {
			strSql.append("and i.isin = ? ");
			outSp.put("PARAMS", outSp.getSize("PARAMS"), "-1", isin);
		}

		if (!StringUtils.isEmpty(kiymetSinifi)) {
			strSql.append("and SC.SEC_CLASS_CODE = ? ");
			outSp.put("PARAMS", outSp.getSize("PARAMS"), "-1", kiymetSinifi);
		}

		if (!StringUtils.isEmpty(ihracciUye)) {
			strSql.append("and MEM.MBR_ID = ? ");
			outSp.put("PARAMS", outSp.getSize("PARAMS"), "-1", ihracciUye);
		}

		if (!StringUtils.isEmpty(borsaIslemDurumu)) {
			strSql.append("and SOP.EXCHANGE_STATE = ? ");
			outSp.put("PARAMS", outSp.getSize("PARAMS"), "-1", borsaIslemDurumu);
		}

		if (!StringUtils.isEmpty(borsaDisiIslemDurumu)) {
			strSql.append("and SOP.OF_EXCHANGE_STATE = ? ");
			outSp.put("PARAMS", outSp.getSize("PARAMS"), "-1", borsaDisiIslemDurumu);
		}

		if (!StringUtils.isEmpty(hukukiDurum)) {
			strSql.append("and SOP.LEGAL_STATE = ? ");
			outSp.put("PARAMS", outSp.getSize("PARAMS"), "-1", hukukiDurum);
		}

		outSp.put("SQL_STR", strSql.toString());
		return outSp;

	}

}
