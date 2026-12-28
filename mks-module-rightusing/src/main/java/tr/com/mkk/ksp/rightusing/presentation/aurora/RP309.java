package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP309 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String refNo = bagIn.get("REF_NO").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP309 Temettü Olası Ödeme Bilgisi Raporu  */ ");
		strSql.append(
				"SELECT ISIN,ISIN_DESC ISIN_ACIKLAMA,TO_CHAR(TALEP_EDILECEK_TARIH,'DD/MM/YYYY') TALEP_EDILECEK_TARIH,DIVIDENT_BRUT_RATIO BRUT_TEMETTU_ORANI, DIVIDENT_RATIO NET_TEMETTU_ORANI,  ");
		strSql.append(
				"SUM(BRUT_KULLANILAN_BAKIYE) BRUT_KULLANILAN_BAKIYE, SUM(NET_KULLANILAN_BAKIYE) NET_KULLANILAN_BAKIYE, SUM(BRUT_TEMETTU_MIKTARI) BRUT_TEMETTU_MIKTARI, SUM(NET_TEMETTU_MIKTARI) NET_TEMETTU_MIKTARI FROM (  ");
		strSql.append("SELECT I.ISIN,I.ISIN_DESC,  ");
		strSql.append("DECODE(SAD.OPEN_CLOSE_FLAG,'N',SRI.CAP_INC_DATE,SRI.TRANS_DATE) TALEP_EDILECEK_TARIH,  ");
		strSql.append("SRID.DIVIDENT_BRUT_RATIO, SRID.DIVIDENT_RATIO,  ");
		strSql.append("DECODE(SGD.CSD_ACC_ID_OID,NULL,0,B.BALANCE) BRUT_KULLANILAN_BAKIYE,  ");
		strSql.append("DECODE(SGD.CSD_ACC_ID_OID,NULL,B.BALANCE,0) NET_KULLANILAN_BAKIYE,  ");
		strSql.append("B.BALANCE*DECODE(SGD.CSD_ACC_ID_OID,NULL,0,SRID.DIVIDENT_BRUT_RATIO/100) BRUT_TEMETTU_MIKTARI,  ");
		strSql.append("B.BALANCE*DECODE(SGD.CSD_ACC_ID_OID,NULL,SRID.DIVIDENT_RATIO/100,0) NET_TEMETTU_MIKTARI  ");
		strSql.append("FROM ");
		strSql.append("BALANCES B,SEC_GROSS_DIVIDEND SGD,SEC_RU_INFO_DIVIDENT SRID,SEC_RU_INFOS SRI,SEC_ADDITIONAL_DEFS SAD,  ");
		strSql.append("SUB_ACCOUNTS SA, ISINS I,ISINS_MICS IM, ACCS_IN_MBRS AIM ");
		strSql.append("WHERE ");
		strSql.append("SGD.RECORD_STATUS(+)='A'  ");
		strSql.append("AND SRI.RECORD_STATUS='A' ");
		strSql.append("AND SRID.RECORD_STATUS='A' ");
		strSql.append("AND SAD.RECORD_STATUS='A'  ");
		strSql.append("AND SA.RECORD_STATUS='A' ");
		strSql.append("AND I.RECORD_STATUS='A' ");
		strSql.append("AND IM.RECORD_STATUS='A' ");
		strSql.append("AND AIM.RECORD_STATUS='A' ");
		strSql.append("AND B.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");
		strSql.append("AND SRI.MBR_ID_OID<>AIM.MBR_ID_OID ");
		strSql.append("AND IM.OBJID=B.ISIN_MIC_OID ");
		strSql.append("AND I.OBJID=IM.ISIN_OID ");
		strSql.append("AND B.IS_LAST='E' ");
		strSql.append("AND B.SUB_ACC_CODE_OID = SA.OBJID ");
		strSql.append("AND SA.SUB_ACC_CODE <> 'RHNA' ");
		strSql.append("AND B.BALANCE>0 ");
		strSql.append("AND SRI.RU_REFNO=? ");
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", refNo);
		strSql.append(" AND SGD.CSD_ACC_ID_OID(+)=B.CSD_ACC_ID_OID ");
		strSql.append("AND SGD.OP_STAT(+) = 'ON' ");
		strSql.append("AND SRI.OBJID=SRID.RU_INFOS_OID ");
		strSql.append("AND B.ISIN_MIC_OID=SRI.ISIN_MIC_OID ");
		strSql.append("AND SRI.OP_STAT IN ('ON','OL') ");
		strSql.append("AND B.ADD_DEF_CODE_OID=SAD.OBJID ");
		strSql.append("AND DECODE(SRI.OP_STAT,'OL','Y',SAD.OPEN_CLOSE_FLAG)=SAD.OPEN_CLOSE_FLAG ");

		strSql.append("UNION ALL ");
		strSql.append("SELECT ");
		strSql.append("I.ISIN,I.ISIN_DESC, ");
		strSql.append("DECODE(SAD.OPEN_CLOSE_FLAG,'N',SRI.CAP_INC_DATE,SRI.TRANS_DATE) TALEP_EDILECEK_TARIH, ");
		strSql.append("SRID.DIVIDENT_BRUT_RATIO BRUT_TEMETTU_ORANI, SRID.DIVIDENT_RATIO NET_TEMETTU_ORANI, ");
		strSql.append("DECODE(SGD.CSD_ACC_ID_OID,NULL,0,PB.PL_BALANCE) BRUT_KULLANILAN_BAKIYE, ");
		strSql.append("DECODE(SGD.CSD_ACC_ID_OID,NULL,PB.PL_BALANCE,0) NET_KULLANILAN_BAKIYE, ");
		strSql.append("PB.PL_BALANCE*DECODE(SGD.CSD_ACC_ID_OID,NULL,0,SRID.DIVIDENT_BRUT_RATIO/100) BRUT_TEMETTU_MIKTARI, ");
		strSql.append("PB.PL_BALANCE*DECODE(SGD.CSD_ACC_ID_OID,NULL,SRID.DIVIDENT_RATIO/100,0) NET_TEMETTU_MIKTARI ");
		strSql.append("FROM ");
		strSql.append("PL_BALANCE PB,PL_LIST PL,SEC_GROSS_DIVIDEND SGD,SEC_RU_INFO_DIVIDENT SRID,SEC_RU_INFOS SRI,SEC_ADDITIONAL_DEFS SAD, ");
		strSql.append("SUB_ACCOUNTS SA,ISINS I,ISINS_MICS IM, ACCS_IN_MBRS AIM ");
		strSql.append("WHERE ");
		strSql.append("SGD.RECORD_STATUS(+)='A' ");
		strSql.append("AND SRI.RECORD_STATUS='A' ");
		strSql.append("AND SRID.RECORD_STATUS='A' ");
		strSql.append("AND SAD.RECORD_STATUS='A' ");
		strSql.append("AND SA.RECORD_STATUS='A' ");
		strSql.append("AND I.RECORD_STATUS='A' ");
		strSql.append("AND IM.RECORD_STATUS='A' ");
		strSql.append("AND AIM.RECORD_STATUS='A' ");
		strSql.append("AND AIM.CSD_ACC_ID_OID=PL.SDR_ACC_ID_OID ");
		strSql.append("AND AIM.MBR_ID_OID<>SRI.MBR_ID_OID ");
		strSql.append("AND IM.OBJID=PB.ISIN_MIC_OID ");
		strSql.append("AND I.OBJID=IM.ISIN_OID ");
		strSql.append("AND PB.PL_BALANCE>0 ");
		strSql.append("AND PL.RCV_SUBACC_NO_OID= SA.OBJID ");
		strSql.append("AND SA.SUB_ACC_CODE ='RHNA' ");
		strSql.append("AND SRI.RU_REFNO=? ");
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", refNo);
		strSql.append("AND PL.OBJID=PB.PL_OID ");
		strSql.append("AND SGD.CSD_ACC_ID_OID(+)=PL.SDR_ACC_ID_OID ");
		strSql.append("AND SGD.OP_STAT (+)= 'ON' ");
		strSql.append("AND SRI.OBJID=SRID.RU_INFOS_OID ");
		strSql.append("AND PB.ISIN_MIC_OID=SRI.ISIN_MIC_OID ");
		strSql.append("AND SRI.OP_STAT IN ('ON','OL') ");
		strSql.append("AND PB.ADD_DEF_CODE_OID=SAD.OBJID ");
		strSql.append("AND DECODE(SRI.OP_STAT,'OL','Y',SAD.OPEN_CLOSE_FLAG)=SAD.OPEN_CLOSE_FLAG ");

		strSql.append(") ");
		strSql.append("GROUP BY ISIN,ISIN_DESC,TALEP_EDILECEK_TARIH,DIVIDENT_BRUT_RATIO, DIVIDENT_RATIO ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}

}