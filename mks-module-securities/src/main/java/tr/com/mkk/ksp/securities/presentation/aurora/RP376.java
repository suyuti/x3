package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP376 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		String islemTarih = inBag.get("ISLEMTARIH").toString();
		String ihracTarih = inBag.get("IHRACTARIH").toString();

		StringBuilder sqlStr = new StringBuilder("");
		if (inBag.get("ISLEM_TIPI").toString().equals("") || inBag.get("ISLEM_TIPI").toString().equals("A") || inBag.get("ISLEM_TIPI").toString().equals("I")) {
			sqlStr.append("	SELECT MEM.MBR_ID IHRACCI_UYE,	 ");
			sqlStr.append("	       LIL.ISSUE_LIMIT_NO IHRAC_LIMIT_NO,	 ");
			sqlStr.append("	       LIL.AMOUNT IHRAC_LIMITI,	 ");
			sqlStr.append("	       TO_CHAR (LIL.START_DATE, 'dd.MM.YYYY') IHRAC_LIMIT_ILK_TARIHI,	 ");
			sqlStr.append("	       TO_CHAR (LIL.END_DATE, 'dd.MM.YYYY') IHRAC_LIMIT_SON_TARIHI,	 ");
			sqlStr.append("	       CUR.CURR_DESC IHRAC_TAVAN_PARA_BIRIMI,	 ");
			sqlStr.append("	       LIL.REMAINDER KUL_IHRAC_TAVAN_LIMITI,	 ");
			sqlStr.append("	       DECODE (	 ");
			sqlStr.append("	          LIL.SALE_TYPE,	 ");
			sqlStr.append("	          'E', 'Tahsisli Satış',	 ");
			sqlStr.append("	          'H', 'Halka arz',	 ");
			sqlStr.append("	          'N', 'Nitelikli Yatırımcılara Satış',	 ");
			sqlStr.append("	          'Y', 'Yurt Dışı',	 ");
			sqlStr.append("	          'N,Y', 'Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,Y', 'Yurt Dışı,Tahsisli Satış',	 ");
			sqlStr.append("	          'H,Y', 'Halka arz,Yurt Dışı',	 ");
			sqlStr.append("	          'E,N,Y', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,H,Y', 'Tahsisli Satış,Halka arz,Yurt Dışı',	 ");
			sqlStr.append("	          'H,N,Y', 'Halka arz,Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,H,N,Y', 'Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,H', 'Tahsisli Satış,Halka arz',	 ");
			sqlStr.append("	          'E,N', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış',	 ");
			sqlStr.append("	          'H,N', 'Halka arz,Nitelikli Yatırımcılara Satış',	 ");
			sqlStr.append("	          'E,H,N', 'Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış')	 ");
			sqlStr.append("	        AS  SATIS_SEKLI,	 ");
			sqlStr.append("	       ST.SEC_TYPE_CODE AS KIYMET_TURU,	 ");
			sqlStr.append("	       SC.SEC_CLASS_CODE KIYMET_SINIFI,	 ");
			sqlStr.append("	       I.ISIN ISIN,	 ");
			sqlStr.append("	       C.CURR_CODE ISIN_DOVIZ_KODU,	 ");
			sqlStr.append("	       I.IHRAC_DOVIZ_KURU IHRAC_DOVIZ_KURU,	 ");
			sqlStr.append("	       TO_CHAR(OEO.ISSUE_DATE, 'dd.MM.YYYY') IHRAC_TARIHI,	 ");
			sqlStr.append("	       TO_CHAR(OEO.OP_DATE, 'dd.MM.YYYY') ISLEM_TARIHI,	 ");
			sqlStr.append("	       to_date(I.VADESI,'DD.MM.YYYY' )-to_date(I.EXP_DATE,'DD.MM.YYYY') VADE_GUN_SAYISI,	 ");
			sqlStr.append("	       I.CAPITAl ISIN_NOMINAL,	 ");
			sqlStr.append("	       I.ODEME_TURU ODEME_TURU,	 ");
			sqlStr.append("	       VD.IHRAC_GERCEKLESEN_ULKE IHRACIN_GERCEKLESTIGI_ULKE,	 ");
			sqlStr.append("	       VD.MERKEZI_SAKLAMACI SAKLANDIGI_MERKEZI_SAKLAMACI,	 ");
			sqlStr.append("	       VD.FAIZ_DAGITIM_ORANI FAIZ_ORANI,	 ");
			sqlStr.append("	       DECODE (OEO.OP_TYPE,  'A', 'İhraç',  'I', 'İptal') ISLEM_TIPI,	 ");
			sqlStr.append("	       OEO.EXPLANATION ACIKLAMA, ");
			sqlStr.append("	       OEO.ISSUE_AMOUNT TAVANDAN_KULLANILACAK_MIKTAR,	");
			sqlStr.append("	       OEO.NOMINAL IHRAC_NOMINAL,	");
			sqlStr.append("	       TO_CHAR(OEO.CURR_DATE,'DD.MM.YYYY') KUR_TARIH, ");
			sqlStr.append("	       TO_CHAR(OEO.REDEMPTION_DATE,'DD.MM.YYYY') KISMI_ITFA_TARIH,	 ");
			sqlStr.append("	       OEO.ITFA_NOMINAL KISMI_ITFA_NOMINAL,	 ");
			sqlStr.append(" DECODE (OEO.OP_STAT, 'GR', 'Giriş', 'ON', 'Onay' ,'KG', 'Kabul Giriş','KO', 'Kabul Onay','IP', 'İptal') DURUM_KODU ");
			sqlStr.append("	  FROM OVERSEAS_EXP_OPERATIONS oeo,	 ");
			sqlStr.append("	       LMT_ISSUE_LIMITS lil,	 ");
			sqlStr.append("	       MEMBERS mem,	 ");
			sqlStr.append("	       CURRENCIES CUR,	 ");
			sqlStr.append("	       ISINS I,	 ");
			sqlStr.append("	       SEC_CLASSES sc,	 ");
			sqlStr.append("	       SEC_TYPES ST,	 ");
			sqlStr.append("	       ISINS_MICS IM,	 ");
			sqlStr.append("	       CURRENCIES C,	 ");
			sqlStr.append("	       VDMK_DESC VD	 ");
			sqlStr.append("	 WHERE     OEO.ISSUE_LIMIT_NO = LIL.ISSUE_LIMIT_NO	 ");
			sqlStr.append("	       AND LIL.MBR_ID_OID = mem.objid	 ");
			sqlStr.append("	       AND LIL.CURR_CODE_OID = CUR.OBJID	 ");
			sqlStr.append("	       AND LIL.SEC_CLASS_OID = SC.OBJID	 ");
			sqlStr.append("	       AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE	 ");
			sqlStr.append("	       AND SC.OBJID = LIL.SEC_CLASS_OID	 ");
			sqlStr.append("	       AND OEO.ISIN_MIC_OID = IM.OBJID	 ");
			sqlStr.append("	       AND I.OBJID = IM.ISIN_OID	 ");
			sqlStr.append("	       AND C.OBJID = IM.CURR_CODE_OID	 ");
			sqlStr.append("	       AND LIL.OP_STAT = 'ON'	 ");
			sqlStr.append("	       AND OEO.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND LIL.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND CUR.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND ST.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND SC.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND I.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND MEM.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND IM.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND C.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND VD.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND SC.SEC_CLASS_CODE ='VDK'	 ");
			sqlStr.append("	       AND VD.ISIN_OID = I.OBJID     ");
			sqlStr.append("	       AND VD.OP_TYPE = 'A'          ");
			if (inBag.get("ISLEM_TIPI").toString().equals("A"))
				sqlStr.append("	       AND OEO.OP_STAT = 'KO'     ");
			else if (inBag.get("ISLEM_TIPI").toString().equals("I"))
				sqlStr.append("	       AND OEO.OP_STAT = 'IO'     ");
			else
				sqlStr.append("	       AND OEO.OP_STAT in ('IO' , 'KO')     ");
			if (inBag.existsBagKey("IHRACCI_UYE") && !inBag.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append("AND MEM.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("IHRACCI_UYE").toString());
				index++;
			}

			if (inBag.existsBagKey("KIYMET_TURU") && !inBag.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append("AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("KIYMET_TURU").toString());
				index++;
			}

			if (inBag.existsBagKey("IHRAC_LIMIT_NO") && !inBag.get("IHRAC_LIMIT_NO").toString().equals("")) {
				sqlStr.append("AND LIL.ISSUE_LIMIT_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("IHRAC_LIMIT_NO").toString());
				index++;
			}

			if (inBag.existsBagKey("ISLEM_TIPI") && !inBag.get("ISLEM_TIPI").toString().equals("")) {
				sqlStr.append("AND OEO.OP_TYPE = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("ISLEM_TIPI").toString());
				index++;
			}

			if (inBag.existsBagKey("GECERLI_LIMIT") && inBag.get("GECERLI_LIMIT").toString().equals("EVET")) {
				sqlStr.append("AND TO_DATE(?,'YYYYMMDD') between LIL.START_DATE and LIL.END_DATE ");
				sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());
			}
			if (inBag.existsBagKey("SATIS_YERI") && !inBag.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append("AND LIL.SALE_PLACE = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("SATIS_YERI").toString());
				index++;
			}
			if (StringUtils.isNotEmpty(islemTarih)) {
				sqlStr.append("AND OEO.OP_DATE = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", islemTarih);
				index++;
			}

			if (StringUtils.isNotEmpty(ihracTarih)) {
				sqlStr.append("AND OEO.ISSUE_DATE = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", ihracTarih);
				index++;
			}

			sqlStr.append("	       UNION ALL       	 ");
			sqlStr.append("	       SELECT MEM.MBR_ID IHRACCI_UYE,	 ");
			sqlStr.append("	       LIL.ISSUE_LIMIT_NO IHRAC_LIMIT_NO,	 ");
			sqlStr.append("	       LIL.AMOUNT IHRAC_LIMITI,	 ");
			sqlStr.append("	       TO_CHAR(LIL.START_DATE, 'dd.MM.YYYY') IHRAC_LIMIT_ILK_TARIHI,	 ");
			sqlStr.append("	       TO_CHAR(LIL.END_DATE, 'dd.MM.YYYY') IHRAC_LIMIT_SON_TARIHI,	 ");
			sqlStr.append("	       CUR.CURR_DESC IHRAC_TAVAN_PARA_BIRIMI,	 ");
			sqlStr.append("	       LIL.REMAINDER KUL_IHRAC_TAVAN_LIMITI,	 ");
			sqlStr.append("	       DECODE (	 ");
			sqlStr.append("	          LIL.SALE_TYPE,	 ");
			sqlStr.append("	          'E', 'Tahsisli Satış',	 ");
			sqlStr.append("	          'H', 'Halka arz',	 ");
			sqlStr.append("	          'N', 'Nitelikli Yatırımcılara Satış',	 ");
			sqlStr.append("	          'Y', 'Yurt Dışı',	 ");
			sqlStr.append("	          'N,Y', 'Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,Y', 'Yurt Dışı,Tahsisli Satış',	 ");
			sqlStr.append("	          'H,Y', 'Halka arz,Yurt Dışı',	 ");
			sqlStr.append("	          'E,N,Y', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,H,Y', 'Tahsisli Satış,Halka arz,Yurt Dışı',	 ");
			sqlStr.append("	          'H,N,Y', 'Halka arz,Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,H,N,Y', 'Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış,Yurt Dışı',	 ");
			sqlStr.append("	          'E,H', 'Tahsisli Satış,Halka arz',	 ");
			sqlStr.append("	          'E,N', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış',	 ");
			sqlStr.append("	          'H,N', 'Halka arz,Nitelikli Yatırımcılara Satış',	 ");
			sqlStr.append("	          'E,H,N', 'Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış')	 ");
			sqlStr.append("	          SATIS_SEKLI,	 ");
			sqlStr.append("	       ST.SEC_TYPE_CODE AS KIYMET_TURU,	 ");
			sqlStr.append("	       SC.SEC_CLASS_CODE KIYMET_SINIFI,	 ");
			sqlStr.append("	       I.ISIN ISIN,	 ");
			sqlStr.append("	       C.CURR_CODE ISIN_DOVIZ_KODU,	 ");
			sqlStr.append("	       I.IHRAC_DOVIZ_KURU IHRAC_DOVIZ_KURU,	 ");
			sqlStr.append("	       TO_CHAR(OEO.ISSUE_DATE, 'dd.MM.YYYY') IHRAC_TARIHI,	 ");
			sqlStr.append("	       TO_CHAR(OEO.OP_DATE, 'dd.MM.YYYY') ISLEM_TARIHI,	 ");
			sqlStr.append("	       to_date(I.VADESI,'DD.MM.YYYY' )-to_date(I.EXP_DATE,'DD.MM.YYYY') VADE_GUN_SAYISI,	 ");
			sqlStr.append("	       I.CAPITAl ISIN_NOMINAL,	 ");
			sqlStr.append("	       I.ODEME_TURU ODEME_TURU,	 ");
			sqlStr.append("	       OST.IHRAC_GERCEKLESEN_ULKE IHRACIN_GERCEKLESTIGI_ULKE,	 ");
			sqlStr.append("	       OST.MERKEZI_SAKLAMACI SAKLANDIGI_MERKEZI_SAKLAMACI,	 ");
			sqlStr.append("	       OST.FAIZ_DAGITIM_ORANI FAIZ_ORANI,	 ");
			sqlStr.append("	       DECODE (OEO.OP_TYPE,  'A', 'İhraç',  'I', 'İptal') ISLEM_TIPI,	 ");
			sqlStr.append("	       OEO.EXPLANATION ACIKLAMA, ");
			sqlStr.append("	       OEO.ISSUE_AMOUNT TAVANDAN_KULLANILACAK_MIKTAR,	");
			sqlStr.append("	       OEO.NOMINAL IHRAC_NOMINAL,	");
			sqlStr.append("	       TO_CHAR(OEO.CURR_DATE,'DD.MM.YYYY') KUR_TARIH, ");
			sqlStr.append("	       TO_CHAR(OEO.REDEMPTION_DATE,'DD.MM.YYYY') KISMI_ITFA_TARIH,	 ");
			sqlStr.append("	       OEO.ITFA_NOMINAL KISMI_ITFA_NOMINAL,	 ");
			sqlStr.append(" DECODE (OEO.OP_STAT, 'GR', 'Giriş', 'ON', 'Onay' ,'KG', 'Kabul Giriş','KO', 'Kabul Onay','IP', 'İptal') DURUM_KODU ");
			sqlStr.append("	  FROM OVERSEAS_EXP_OPERATIONS oeo,	 ");
			sqlStr.append("	       LMT_ISSUE_LIMITS lil,	 ");
			sqlStr.append("	       MEMBERS mem,	 ");
			sqlStr.append("	       CURRENCIES CUR,	 ");
			sqlStr.append("	       ISINS I,	 ");
			sqlStr.append("	       SEC_CLASSES sc,	 ");
			sqlStr.append("	       SEC_TYPES ST,	 ");
			sqlStr.append("	       ISINS_MICS IM,	 ");
			sqlStr.append("	       CURRENCIES C,	 ");
			sqlStr.append("	       OST_DESC OST,	 ");
			sqlStr.append("	       DIBS_DESC DBD	 ");
			sqlStr.append("	 WHERE     OEO.ISSUE_LIMIT_NO = LIL.ISSUE_LIMIT_NO	 ");
			sqlStr.append("	       AND LIL.MBR_ID_OID = mem.objid	 ");
			sqlStr.append("	       AND LIL.CURR_CODE_OID = CUR.OBJID	 ");
			sqlStr.append("	       AND LIL.SEC_CLASS_OID = SC.OBJID	 ");
			sqlStr.append("	       AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE	 ");
			sqlStr.append("	       AND SC.OBJID = LIL.SEC_CLASS_OID	 ");
			sqlStr.append("	       AND OEO.ISIN_MIC_OID = IM.OBJID	 ");
			sqlStr.append("	       AND I.OBJID = IM.ISIN_OID	 ");
			sqlStr.append("	       AND C.OBJID = IM.CURR_CODE_OID	 ");
			sqlStr.append("	       AND DBD.OSTDESC_OID = OST.OBJID	 ");
			sqlStr.append("	       AND LIL.OP_STAT = 'ON'	 ");
			sqlStr.append("	       AND OEO.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND DBD.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND LIL.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND CUR.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND ST.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND SC.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND I.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND MEM.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND IM.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND C.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND OST.RECORD_STATUS = 'A'	 ");
			sqlStr.append("	       AND SC.SEC_CLASS_CODE ='OST'	 ");
			sqlStr.append("	       AND OST.ISIN_OID = I.OBJID	 ");
			if (inBag.get("ISLEM_TIPI").toString().equals("A"))
				sqlStr.append("	       AND OEO.OP_STAT = 'KO'     ");
			else if (inBag.get("ISLEM_TIPI").toString().equals("I"))
				sqlStr.append("	       AND OEO.OP_STAT = 'IO'     ");
			else
				sqlStr.append("	       AND OEO.OP_STAT in ('IO' , 'KO')     ");
			if (inBag.existsBagKey("IHRACCI_UYE") && !inBag.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append("AND MEM.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("IHRACCI_UYE").toString());
				index++;
			}

			if (inBag.existsBagKey("KIYMET_TURU") && !inBag.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append("AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("KIYMET_TURU").toString());
				index++;
			}

			if (inBag.existsBagKey("IHRAC_LIMIT_NO") && !inBag.get("IHRAC_LIMIT_NO").toString().equals("")) {
				sqlStr.append("AND LIL.ISSUE_LIMIT_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("IHRAC_LIMIT_NO").toString());
				index++;
			}

			if (inBag.existsBagKey("ISLEM_TIPI") && !inBag.get("ISLEM_TIPI").toString().equals("")) {
				sqlStr.append("AND OEO.OP_TYPE = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("ISLEM_TIPI").toString());
				index++;
			}

			if (inBag.existsBagKey("GECERLI_LIMIT") && inBag.get("GECERLI_LIMIT").toString().equals("EVET")) {
				sqlStr.append("AND TO_DATE(?,'YYYYMMDD') >= LIL.START_DATE and TO_DATE(?,'YYYYMMDD') < LIL.END_DATE ");
				sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());
				sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());
			}

			if (inBag.existsBagKey("SATIS_YERI") && !inBag.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append("AND LIL.SALE_PLACE = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("SATIS_YERI").toString());
				index++;
			}
			if (StringUtils.isNotEmpty(islemTarih)) {
				sqlStr.append("AND OEO.OP_DATE = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", islemTarih);
				index++;
			}

			if (StringUtils.isNotEmpty(ihracTarih)) {
				sqlStr.append("AND OEO.ISSUE_DATE = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", ihracTarih);
				index++;
			}
		}
		else if (!inBag.get("ISLEM_TIPI").toString().equals("") && inBag.get("ISLEM_TIPI").toString().equals("K")) {
			sqlStr.append("	SELECT MEM.MBR_ID IHRACCI_UYE,	 ");
			sqlStr.append("	        '' AS IHRAC_LIMIT_NO,	 ");
			sqlStr.append("	        '' AS IHRAC_LIMITI,	 ");
			sqlStr.append("	        '' AS IHRAC_LIMIT_ILK_TARIHI,	 ");
			sqlStr.append("	        '' AS IHRAC_LIMIT_SON_TARIHI,	 ");
			sqlStr.append("	        '' AS IHRAC_TAVAN_PARA_BIRIMI,	 ");
			sqlStr.append("	        '' AS KUL_IHRAC_TAVAN_LIMITI,	 ");
			sqlStr.append("	        '' AS SATIS_SEKLI,	 ");
			sqlStr.append("	       ST.SEC_TYPE_CODE KIYMET_TURU,	 ");
			sqlStr.append("	       SC.SEC_CLASS_CODE KIYMET_SINIFI,	 ");
			sqlStr.append("	       I.ISIN ISIN,	 ");
			sqlStr.append("	       C.CURR_CODE ISIN_DOVIZ_KODU,	 ");
			sqlStr.append("	       I.IHRAC_DOVIZ_KURU IHRAC_DOVIZ_KURU,	 ");
			sqlStr.append("	       TO_CHAR(OEO.ISSUE_DATE, 'dd.MM.YYYY') IHRAC_TARIHI,	 ");
			sqlStr.append("	       TO_CHAR(OEO.OP_DATE, 'dd.MM.YYYY') ISLEM_TARIHI,	 ");
			sqlStr.append("	       to_date(I.VADESI,'DD.MM.YYYY' )-to_date(I.EXP_DATE,'DD.MM.YYYY') VADE_GUN_SAYISI,	 ");
			sqlStr.append("	       I.CAPITAl ISIN_NOMINAL,	 ");
			sqlStr.append("	       I.ODEME_TURU ODEME_TURU,	 ");
			sqlStr.append("	        '' AS IHRACIN_GERCEKLESTIGI_ULKE,	 ");
			sqlStr.append("	        '' AS SAKLANDIGI_MERKEZI_SAKLAMACI,	 ");
			sqlStr.append("	        '' AS FAIZ_ORANI,	 ");
			sqlStr.append("	       DECODE (OEO.OP_TYPE, 'K', 'Kısmi İtfa') ISLEM_TIPI,	 ");
			sqlStr.append("	       OEO.EXPLANATION ACIKLAMA,	 ");
			sqlStr.append("	       OEO.ISSUE_AMOUNT TAVANDAN_KULLANILACAK_MIKTAR,	 ");
			sqlStr.append("	       OEO.NOMINAL IHRAC_NOMINAL,	");
			sqlStr.append("	       TO_CHAR(OEO.CURR_DATE,'DD.MM.YYYY') KUR_TARIH,	 ");
			sqlStr.append("	       TO_CHAR(OEO.REDEMPTION_DATE,'DD.MM.YYYY') KISMI_ITFA_TARIH,	 ");
			sqlStr.append("	       OEO.ITFA_NOMINAL KISMI_ITFA_NOMINAL,	 ");
			sqlStr.append(" DECODE (OEO.OP_STAT, 'GR', 'Giriş', 'ON', 'Onay' ,'KG', 'Kabul Giriş','KO', 'Kabul Onay','IP', 'İptal') DURUM_KODU ");
			sqlStr.append("	  FROM OVERSEAS_EXP_OPERATIONS oeo,	 ");
			sqlStr.append("	       MEMBERS MEM,	 ");
			sqlStr.append("	       ISINS I,	 ");
			sqlStr.append("	       SEC_CLASSES sc,	 ");
			sqlStr.append("	       SEC_TYPES ST,	 ");
			sqlStr.append("	       ISINS_MICS IM,	 ");
			sqlStr.append("	       CURRENCIES C	 ");
			sqlStr.append("	 WHERE     OEO.ISIN_MIC_OID = IM.objid	 ");
			sqlStr.append("	       AND I.mbr_id_oid = MEM.objid	 ");
			sqlStr.append("	       AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE	 ");
			sqlStr.append("	       AND SC.OBJID = ST.SEC_CLASS_CODE_OID	 ");
			sqlStr.append("	       AND I.OBJID = IM.ISIN_OID ");
			sqlStr.append("	       AND C.OBJID = IM.CURR_CODE_OID ");
			sqlStr.append("	       AND OEO.RECORD_STATUS    = 'A'	 ");
			sqlStr.append("	       AND ST.RECORD_STATUS     = 'A'	 ");
			sqlStr.append("	       AND SC.RECORD_STATUS     = 'A'	 ");
			sqlStr.append("	       AND I.RECORD_STATUS      = 'A'	 ");
			sqlStr.append("	       AND MEM.RECORD_STATUS    = 'A'	 ");
			sqlStr.append("	       AND IM.RECORD_STATUS     = 'A'	 ");
			sqlStr.append("	       AND C.RECORD_STATUS      = 'A'	 ");
			sqlStr.append("	       AND OEO.OP_TYPE          = 'K'	 ");
			sqlStr.append("	       AND OEO.OP_STAT          = 'KO'      ");

			if (inBag.existsBagKey("IHRACCI_UYE") && !inBag.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append("AND MEM.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("IHRACCI_UYE").toString());
				index++;
			}

			if (inBag.existsBagKey("KIYMET_TURU") && !inBag.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append("AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("KIYMET_TURU").toString());
				index++;
			}
			if (StringUtils.isNotEmpty(islemTarih)) {
				sqlStr.append("AND OEO.OP_DATE = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", islemTarih);
				index++;
			}

			if (StringUtils.isNotEmpty(ihracTarih)) {
				sqlStr.append("AND OEO.ISSUE_DATE = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", ihracTarih);
				index++;
			}
		}
		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;

	}

}
