package tr.com.mkk.ksp.erec.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP401 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder buffer = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		buffer.append("/* RP401 GMS Kıymet/proje raporu */ ");
		buffer.append("select prj.proje_kodu                 PROJE_KODU , "
				+ "       isin.isin                          ISIN, "
				+ "       isin.isin_desc                     KIYMET_ADI, "
				+ "       sc.sec_class_code                  KIYMET_SINIFI,"
				+ "       isin.det_class_code                KIYMET_TURU,"
				+ "       isin.odeme_turu                    ODEME_TURU,"
				+ "       to_char(trunc(isin.exp_date),'DD/MM/YYYY')  IHRAC_TARIHI,"
				+ "       curr.curr_code                     DOVIZ_KODU,"
				+ "       DECODE(detail.borsa_islem_sirasi, 'A','Borsa İşlem Sırası Açık','K','Borsa İşlem Sırası Kapalı') BORSA_ISLEM_SIRASI,"
				+ "       DECODE(detail.kiymet_nevi, 'ANP', 'ANAPARA', 'TUM','TÜM KIYMET', 'KPN','KUPON/GETİRİ',detail.kiymet_nevi) KIYMET_NEVI,"
				+ "       mbr.mbr_id                         IHRACCI_UYE,"
				+ "       to_char(trunc(detail.kurul_karar_toplanti_tarihi),'DD/MM/YYYY') KURUL_KARAR_TOPLANTI_TARIHI,"
				+ "       isin.capital                       TOPLAM_IHRAC_NOMINALI,"
				+ "       detail.ifa_kuru                    IFA_KURU,"
				+ "       decode(isin.PRIV_PLACEMENT_FLAG, 'E', 'Tahsisli Satış', 'H', 'Halka Arz', 'N', 'Nitelikli Yatırımcılara Satış',"
				+ "                                        'E,H', 'Tahsisli Satış,Halka Arz',"
				+ "                                        'H,E', 'Tahsisli Satış,Halka Arz',"
				+ "                                        'E,N', 'Tahsisli Satiş,Nitelikli Yatırımcılara Satış',"
				+ "                                        'N,E', 'Tahsisli Satiş,Nitelikli Yatırımcılara Satış',"
				+ "                                        'H,N', 'Halka Arz,Nitelikli Yatırımcılara Satış',"
				+ "                                        'N,H', 'Halka Arz,Nitelikli Yatırımcılara Satış',"
				+ "                                        'E,H,N','Tahsisli Satış,Halka Arz,Nitelikli Yatırımcılara Satış',"
				+ "                                        'E,N,H','Tahsisli Satış,Halka Arz,Nitelikli Yatırımcılara Satış',"
				+ "                                        'N,E,H','Tahsisli Satış,Halka Arz,Nitelikli Yatırımcılara Satış',"
				+ "                                        'N,H,E','Tahsisli Satış,Halka Arz,Nitelikli Yatırımcılara Satış',"
				+ "                                        'H,N,E','Tahsisli Satış,Halka Arz,Nitelikli Yatırımcılara Satış',"
				+ "                                        'H,E,N','Tahsisli Satış,Halka Arz,Nitelikli Yatırımcılara Satış') SATIS_SEKLI,"
				+ "       to_char(trunc(isin.vade_baslangic_tarihi),'DD/MM/YYYY')            VADE_BASLANGIC_TARIHI,"
				+ "       to_char(trunc(detail.tali_edim_odeme_tarihi),'DD/MM/YYYY')         TALI_EDIM_ODEME_TARIHI,"
				+ "       to_char(trunc(detail.asli_edim_baslangic_tarihi),'DD/MM/YYYY')     ASLI_EDIM_BASLANGIC_TARIHI,"
				+ "       to_char(trunc(detail.asli_edim_bitis_tarihi),'DD/MM/YYYY')         ASLI_EDIM_BITIS_TARIHI,"
				+ "       to_char(trunc(detail.asli_edim_vazgecme_Tarihi),'DD/MM/YYYY')      ASLI_EDIM_VAZGECME_SON_TARIHI,"
				+ "       to_char(trunc(detail.tali_edim_ifa_baslangic_tarihi),'DD/MM/YYYY') TALI_EDIM_IFA_BASLANGIC_TARIHI,"
				+ "       to_char(trunc(detail.tali_edim_ifa_bitis_tarihi),'DD/MM/YYYY')     TALI_EDIM_IFA_BITIS_TARIHI,"
				+ "       detail.satis_vaadi_suresi             SATIS_VAADI_BASVURU_SURESI,"
				+ "       detail.aciklama                       ACIKLAMA"
				+ "  from gms_desc detail, gms_project_desc prj, isins isin, sec_types st, sec_classes sc, isins_mics ic, currencies curr, members mbr "
				+ " where detail.proje_oid = prj.objid "
				+ "   and detail.isin_oid = isin.objid "
				+ "   and isin.det_class_code = st.sec_type_code "
				+ "   and st.sec_class_code_oıd = sc.objid "
				+ "   and isin.objid = ic.isin_oid "
				+ "   and ic.curr_code_oid = curr.objid "
				+ "   and isin.mbr_id_oid = mbr.objid "
				+ "   and detail.RECORD_STATUS='A' "
				+ "   and detail.OP_STAT='ON' "
				+ "   and detail.OP_TYPE='A' ");

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			buffer.append("AND isin.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
			buffer.append("AND mbr.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
			index++;
		}

		if (bagIn.existsBagKey("PROJE_KODU") && !bagIn.get("PROJE_KODU").toString().equals("")) {
			buffer.append("AND prj.proje_kodu = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("PROJE_KODU").toString());
			index++;
		}

		sqlSp.put("SQL_STR", buffer.toString());

		return sqlSp;

	}

}
