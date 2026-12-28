package tr.com.mkk.ksp.erec.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP402 extends AbstractReport {

	public SP generateSQLString(CSBag bagin) throws Exception {

		StringBuilder sSql = new StringBuilder();
		SP spSql = new SP();
		int paramIndex = 0;

		String projeKodu = bagin.get("PROJE_KODU").toString();
		String isinKodu = bagin.get("ISIN_KODU").toString();
		String uyeKodu = bagin.get("UYE_KODU").toString();
		String hesapNo = bagin.get("HESAP_NO").toString();
		String islemTipi = bagin.get("ISLEM_TIPI").toString();
		String islemDurumu = bagin.get("ISLEM_DURUMU").toString();
		String ishracciUye = bagin.get("IHRACCI_UYE").toString();

		sSql.append("SELECT PRJ.PROJE_KODU                  PROJE_KODU, ");
		sSql.append("       ISIN.ISIN                       ISIN, ");
		sSql.append("       IH_MBR.MBR_ID                   IHRACCI_UYE, ");
		sSql.append("       FLAT.BLOK                       BLOK, ");
		sSql.append("       FLAT.KAT_NO                     KAT, ");
		sSql.append("       FLAT.DAIRE_NO                   DAIRE_NO, ");
		sSql.append("       TO_CHAR (OP_DATE, 'DD/MM/YYYY') ISLEM_TARIHI, ");
		sSql.append("       TO_CHAR (OP_DATE, 'HH24:MI:SS') ISLEM_SAATI, ");
		sSql.append("       FLAT.SERTIFIKA_ADEDI            SERTIFIKA_ADEDI, ");
		sSql.append("       AK_MBR.MBR_ID                   UYE_KODU, ");
		sSql.append("       AIM.MBR_ACC_NO                  HESAP_NO, ");
		sSql.append("       DECODE (ISLEM_TIPI, ");
		sSql.append("               'ASLI_EDIM', 'Asli Edim', ");
		sSql.append("               'CAYMA_DONME', 'Cayma Dönme')  ISLEM_TIPI, ");
		sSql.append("       DECODE (PROCESS.OP_STAT, ");
		sSql.append("               'GR', 'AK Giriş', ");
		sSql.append("               'ON', 'AK Onay', ");
		sSql.append("               'RG', 'IHR Red Giriş', ");
		sSql.append("               'KG', 'IHR Kabul Giriş', ");
		sSql.append("               'KO', 'IHR Kabul Onay', ");
		sSql.append("               'RO', 'IHR Red Onay', ");
		sSql.append("               'CO', 'AK Cayma/Dönme Onay', ");
		sSql.append("               'BI', 'Periyodik İşlem İptal', ");
		sSql.append("               'HI', 'Haciz İptal', ");
		sSql.append("               'IG', 'AK İptal Giriş', ");
		sSql.append("               'IP', 'AK İptal', ");
		sSql.append("               'IO', 'AK İptal Onay') ISLEM_DURUMU, ");
		sSql.append("       (SELECT MBR_ID FROM MEMBERS WHERE OBJID = PROCESS.DEVREDEN_MBR_ID_OID) AKTARILAN_UYE_KODU, ");
		sSql.append("       (SELECT MBR_ACC_NO FROM ACCS_IN_MBRS WHERE CSD_ACC_ID_OID = PROCESS.DEVREDEN_ACC_ID_OID) AKTARILAN_HESAP_NO ");

		sSql.append(" 		FROM ( ");

		if (!islemTipi.equals("CAYMA_DONME")) {
			sSql.append(" 		SELECT GPOR.FLAT_DESC_OID, ");
			sSql.append("  				GPOR.MBR_ID_OID, ");
			sSql.append("  				GPOR.CSD_ACC_ID_OID ACC_ID_OID, ");
			sSql.append("  				GPOR.OP_DATE OP_DATE, ");
			sSql.append("  				'ASLI_EDIM' ISLEM_TIPI, ");
			sSql.append("  				GPOR.OP_STAT , ");
			sSql.append("  				NULL DEVREDEN_MBR_ID_OID, ");
			sSql.append("  				NULL DEVREDEN_ACC_ID_OID ");
			sSql.append("		FROM GMS_PRIMARY_OBL_REQS GPOR ");
			sSql.append("			WHERE GPOR.record_status = 'A' ");
		}
		if (islemTipi.equals("")) {
			sSql.append(" UNION ALL ");
		}

		if (!islemTipi.equals("ASLI_EDIM")) {
			sSql.append(" 		SELECT GPOR.FLAT_DESC_OID, ");
			sSql.append("  			GPOR.MBR_ID_OID, ");
			sSql.append("  			GPOR.CSD_ACC_ID_OID ACC_ID_OID, ");
			sSql.append("  			GPOW.OP_DATE OP_DATE, ");
			sSql.append("  			'CAYMA_DONME' ISLEM_TIPI, ");
			sSql.append("  			GPOW.OP_STAT, ");
			sSql.append("  			GPOW.MBR_ID_OID DEVREDEN_MBR_ID_OID, ");
			sSql.append("  			GPOW.CSD_ACC_ID_OID DEVREDEN_ACC_ID_OID ");
			sSql.append("		FROM GMS_PRIMARY_OBL_REQS GPOR, GMS_PRIMARY_OBL_WITHDRAW GPOW ");
			sSql.append("		WHERE GPOW.PRIMARY_OBL_REQ_OID = GPOR.OBJID ");
			sSql.append("		AND gpor.record_status 		= 'A'  ");
			sSql.append("		AND gpow.record_status 		= 'A'  ");
		}
		sSql.append("  ) 	PROCESS,");

		sSql.append("       GMS_DESC          		DETAIL, ");
		sSql.append("       GMS_PROJECT_DESC  		PRJ, ");
		sSql.append("       GMS_FLAT_DESC     		FLAT, ");
		sSql.append("       ISINS             		ISIN, ");
		sSql.append("       MEMBERS           		AK_MBR, ");
		sSql.append("       MEMBERS           		IH_MBR, ");
		sSql.append("       ACCS_IN_MBRS      		AIM ");
		sSql.append(" WHERE PRJ.OBJID 				= DETAIL.PROJE_OID ");
		sSql.append("  		AND PRJ.OBJID 			= FLAT.PROJE_OID ");
		sSql.append("   	AND DETAIL.ISIN_OID 	= FLAT.ISIN_OID ");
		sSql.append("   	AND FLAT.OBJID 			= PROCESS.FLAT_DESC_OID ");
		sSql.append("   	AND DETAIL.ISIN_OID 	= ISIN.OBJID ");
		sSql.append("   	AND AK_MBR.OBJID 		= PROCESS.MBR_ID_OID ");
		sSql.append("   	AND IH_MBR.OBJID 		= ISIN.MBR_ID_OID ");
		sSql.append("   	AND AIM.CSD_ACC_ID_OID 	= PROCESS.ACC_ID_OID ");
		sSql.append("   	AND DETAIL.op_type 			= 'A' ");
		sSql.append("   	AND DETAIL.op_stat 			= 'ON' ");
		sSql.append("   	AND PRJ.record_status     	= 'A' ");
		sSql.append("   	AND DETAIL.record_status  	= 'A' ");
		sSql.append("   	AND FLAT.record_status    	= 'A' ");
		sSql.append("   	AND AK_MBR.record_status  	= 'A' ");
		sSql.append("   	AND IH_MBR.record_status  	= 'A' ");
		sSql.append("   	AND AIM.record_status     	= 'A' ");

		if (!projeKodu.equals("")) {
			sSql.append("AND  PRJ.PROJE_KODU = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", projeKodu);
		}

		if (!isinKodu.equals("")) {
			sSql.append("AND ISIN.ISIN = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", isinKodu);
		}

		if (!uyeKodu.equals("")) {
			sSql.append("AND AK_MBR.MBR_ID  = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", uyeKodu);
		}

		if (!hesapNo.equals("")) {
			sSql.append("AND AIM.MBR_ACC_NO = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", hesapNo);
		}

		if (!islemDurumu.equals("")) {
			sSql.append("AND PROCESS.OP_STAT= ? ");
			spSql.put("PARAMS", paramIndex++, "-1", islemDurumu);
		}

		if (!ishracciUye.equals("")) {
			sSql.append("AND IH_MBR.MBR_ID = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", ishracciUye);
		}

		if (!islemTipi.equals("")) {
			sSql.append("AND ISLEM_TIPI = ? ");
			spSql.put("PARAMS", paramIndex++, "-1", islemTipi);
		}
		sSql.append("ORDER BY TO_DATE(ISLEM_TARIHI,'DD/MM/YYYY') DESC, ISIN, BLOK, KAT, DAIRE_NO,UYE_KODU,HESAP_NO ");
		spSql.put("SQL_STR", sSql.toString());
		return spSql;

	}

}
