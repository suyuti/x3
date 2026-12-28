package tr.com.mkk.ksp.distress.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author abesler
 */

public class RP407 extends AbstractReport {
	/**
	 * RP407
	 */
	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder buffer = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;
		if (bagIn.existsBagKey("PAKET_TIPI") && bagIn.get("PAKET_TIPI").toString().equals("HACIZ_ISTEK")) {
			if (bagIn.existsBagKey("KAYNAK") && bagIn.get("KAYNAK").toString().equals("GIB")) {
				buffer.append(" SELECT A.PAKET_ID,                                                                "
						+ "       A.KAYIT_SAYISI,                                                                 "
						+ "       A.PAKET_ICERIK_TARIH,                                                           "
						+ "       A.EKLENME_ZAMANI,                                                               "
						+ "       B.VKN,                                                                          "
						+ "       B.TCKN,                                                                         "
						+ "       B.HBNO,                                                                         "
						+ "       B.BLOKE_TUTAR,                                                                  "
						+ "       B.AD ||' '||B.SOYAD AD_SOYAD_UNVAN,                                             "
						+ "       VDKODU,                                                                         "
						+ "       CASE WHEN B.DURUM_KODU = 0 THEN 'İLK KAYIT YARATILMA'                           "
						+ "            WHEN B.DURUM_KODU = 1 THEN 'YATIRIMCI YOK'                                 "
						+ "            WHEN B.DURUM_KODU = 2 THEN 'HESAP YOK'                                     "
						+ "            WHEN B.DURUM_KODU = 3 THEN 'BAKİYE YOK'                                    "
						+ "            WHEN B.DURUM_KODU = 4 THEN 'BAKİYE VAR'                                    "
						+ "            WHEN B.DURUM_KODU = 5 THEN 'HACİZ İPTAL'                                   "
						+ "            WHEN B.DURUM_KODU = 6 THEN 'MTBKT SONRASI BAKİYE YOK'                      "
						+ "            WHEN B.DURUM_KODU = 7 THEN 'CEVAP ÖNCESİ HACİZ KALD.'                      "
						+ "            WHEN B.DURUM_KODU = 8 THEN 'MTBKT SONRASI BAKİYE YOK'                      "
						+ "            END DURUM                                                                  "
						+ "  FROM EHACIZ_ENT.BANKA_IN A, EHACIZ_ENT.ENT_HACIZ_ISTEK B                             "
						+ " WHERE B.HACIZ_ISTEK_PAKET_ID = A.PAKET_ID                                             "
						+ "   AND A.PAKET_TIPI = '1'                                                              "
						+ "   AND A.RECORD_STATUS = 'A'                                                           "
						+ "   AND B.RECORD_STATUS = 'A'                                                           ");

				if (bagIn.existsBagKey("TCKN") && !bagIn.get("TCKN").toString().equals("")) {
					buffer.append("AND TCKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("TCKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("VKN") && !bagIn.get("VKN").toString().equals("")) {
					buffer.append("AND VKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("VKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ID") && !bagIn.get("PAKET_ID").toString().equals("")) {
					buffer.append("AND PAKET_ID = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ID").toString());
					index++;
				}
				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BASL") && !bagIn.get("PAKET_ICERIK_TAR_BASL").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') >= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BASL").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BITIS") && !bagIn.get("PAKET_ICERIK_TAR_BITIS").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') <= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BITIS").toString());
					index++;
				}
			}
			else if (bagIn.existsBagKey("KAYNAK") && bagIn.get("KAYNAK").toString().equals("SGK")) {
				buffer.append(" SELECT A.PAKET_ID,                                                                "
						+ "       A.KAYIT_SAYISI,                                                                 "
						+ "       A.PAKET_ICERIK_TARIH,                                                           "
						+ "       A.EKLENME_ZAMANI,                                                               "
						+ "       B.VKN,                                                                          "
						+ "       B.TCKN,                                                                         "
						+ "       B.HBNO,                                                                         "
						+ "       B.BLOKE_TUTAR,                                                                  "
						+ "       B.AD ||' '||B.SOYAD AD_SOYAD_UNVAN,                                             "
						+ "       VDKODU,                                                                         "
						+ "       CASE WHEN B.DURUM_KODU = 0 THEN 'İLK KAYIT YARATILMA'                           "
						+ "            WHEN B.DURUM_KODU = 1 THEN 'YATIRIMCI YOK'                                 "
						+ "            WHEN B.DURUM_KODU = 2 THEN 'HESAP YOK'                                     "
						+ "            WHEN B.DURUM_KODU = 3 THEN 'BAKİYE YOK'                                    "
						+ "            WHEN B.DURUM_KODU = 4 THEN 'BAKİYE VAR'                                    "
						+ "            WHEN B.DURUM_KODU = 5 THEN 'HACİZ İPTAL'                                   "
						+ "            WHEN B.DURUM_KODU = 6 THEN 'MTBKT SONRASI BAKİYE YOK'                      "
						+ "            WHEN B.DURUM_KODU = 7 THEN 'CEVAP ÖNCESİ HACİZ KALD.'                      "
						+ "            WHEN B.DURUM_KODU = 8 THEN 'MTBKT SONRASI BAKİYE YOK'                      "
						+ "            END DURUM                                                                  "
						+ "  FROM EHACIZ_ENT_SGK.BANKA_IN A, EHACIZ_ENT_SGK.ENT_HACIZ_ISTEK B                     "
						+ " WHERE B.HACIZ_ISTEK_PAKET_ID = A.PAKET_ID                                             "
						+ "   AND A.PAKET_TIPI = '1'                                                              "
						+ "   AND A.RECORD_STATUS = 'A'                                                           "
						+ "   AND B.RECORD_STATUS = 'A'                                                           ");

				if (bagIn.existsBagKey("TCKN") && !bagIn.get("TCKN").toString().equals("")) {
					buffer.append("AND TCKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("TCKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("VKN") && !bagIn.get("VKN").toString().equals("")) {
					buffer.append("AND VKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("VKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ID") && !bagIn.get("PAKET_ID").toString().equals("")) {
					buffer.append("AND PAKET_ID = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ID").toString());
					index++;
				}
				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BASL") && !bagIn.get("PAKET_ICERIK_TAR_BASL").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') >= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BASL").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BITIS") && !bagIn.get("PAKET_ICERIK_TAR_BITIS").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') <= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BITIS").toString());
					index++;
				}
			}
		}
		else if (bagIn.existsBagKey("PAKET_TIPI") && bagIn.get("PAKET_TIPI").toString().equals("HACIZ_ISLEM")) {
			if (bagIn.existsBagKey("KAYNAK") && bagIn.get("KAYNAK").toString().equals("GIB")) {
				buffer.append(" SELECT A.PAKET_ID,                                                                "
						+ "       A.KAYIT_SAYISI,                                                                 "
						+ "       A.PAKET_ICERIK_TARIH,                                                           "
						+ "       A.EKLENME_ZAMANI,                                                               "
						+ "       B.VKN,                                                                          "
						+ "       B.TCKN,                                                                         "
						+ "       B.HBNO,                                                                         "
						+ "       NULL BLOKE_TUTAR,                                                               "
						+ "       B.AD ||' '||B.SOYAD AD_SOYAD_UNVAN,                                             "
						+ "       VDKODU,                                                                         "
						+ "       CASE WHEN B.DURUM_KODU = '0' THEN 'İŞLENMEDİ'                                   "
						+ "            WHEN B.DURUM_KODU = '1' THEN 'İŞLENDİ'                                     "
						+ "       END DURUM                                                                       "
						+ "  FROM EHACIZ_ENT.BANKA_IN A, EHACIZ_ENT.ENT_HACIZ_ISLEM B                             "
						+ " WHERE B.HACIZ_ISLEM_PAKET_ID = A.PAKET_ID                                             "
						+ "   AND A.PAKET_TIPI = '2'                                                              "
						+ "   AND A.RECORD_STATUS = 'A'                                                           "
						+ "   AND B.RECORD_STATUS = 'A'                                                           ");

				if (bagIn.existsBagKey("TCKN") && !bagIn.get("TCKN").toString().equals("")) {
					buffer.append("AND TCKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("TCKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("VKN") && !bagIn.get("VKN").toString().equals("")) {
					buffer.append("AND VKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("VKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ID") && !bagIn.get("PAKET_ID").toString().equals("")) {
					buffer.append("AND PAKET_ID = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ID").toString());
					index++;
				}
				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BASL") && !bagIn.get("PAKET_ICERIK_TAR_BASL").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') >= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BASL").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BITIS") && !bagIn.get("PAKET_ICERIK_TAR_BITIS").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') <= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BITIS").toString());
					index++;
				}

			}
			if (bagIn.existsBagKey("KAYNAK") && bagIn.get("KAYNAK").toString().equals("SGK")) {
				buffer.append(" SELECT A.PAKET_ID,                                                                "
						+ "       A.KAYIT_SAYISI,                                                                 "
						+ "       A.PAKET_ICERIK_TARIH,                                                           "
						+ "       A.EKLENME_ZAMANI,                                                               "
						+ "       B.VKN,                                                                          "
						+ "       B.TCKN,                                                                         "
						+ "       B.HBNO,                                                                         "
						+ "       B.AD ||' '||B.SOYAD AD_SOYAD_UNVAN,                                             "
						+ "       NULL BLOKE_TUTAR,                                                               "
						+ "       VDKODU,                                                                         "
						+ "       CASE WHEN B.DURUM_KODU = '0' THEN 'İŞLENMEDİ'                                   "
						+ "            WHEN B.DURUM_KODU = '1' THEN 'İŞLENDİ'                                     "
						+ "       END DURUM                                                                       "
						+ "  FROM EHACIZ_ENT_SGK.BANKA_IN A, EHACIZ_ENT_SGK.ENT_HACIZ_ISLEM B                     "
						+ " WHERE B.HACIZ_ISLEM_PAKET_ID = A.PAKET_ID                                             "
						+ "   AND A.PAKET_TIPI = '2'                                                              "
						+ "   AND A.RECORD_STATUS = 'A'                                                           "
						+ "   AND B.RECORD_STATUS = 'A'                                                           ");

				if (bagIn.existsBagKey("TCKN") && !bagIn.get("TCKN").toString().equals("")) {
					buffer.append("AND TCKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("TCKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("VKN") && !bagIn.get("VKN").toString().equals("")) {
					buffer.append("AND VKN = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("VKN").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ID") && !bagIn.get("PAKET_ID").toString().equals("")) {
					buffer.append("AND PAKET_ID = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ID").toString());
					index++;
				}
				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BASL") && !bagIn.get("PAKET_ICERIK_TAR_BASL").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') >= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BASL").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BITIS") && !bagIn.get("PAKET_ICERIK_TAR_BITIS").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') <= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BITIS").toString());
					index++;
				}
			}
		}
		else if (bagIn.existsBagKey("PAKET_TIPI") && bagIn.get("PAKET_TIPI").toString().equals("HACIZ_IPTAL")) {
			if (bagIn.existsBagKey("KAYNAK") && bagIn.get("KAYNAK").toString().equals("GIB")) {
				buffer.append(" SELECT A.PAKET_ID,                                                                "
						+ "       A.KAYIT_SAYISI,                                                                 "
						+ "       A.PAKET_ICERIK_TARIH,                                                           "
						+ "       A.EKLENME_ZAMANI,                                                               "
						+ "       NULL VKN,                                                                          "
						+ "       NULL TCKN,                                                                         "
						+ "       B.HBNO,                                                                         "
						+ "       NULL AD_SOYAD_UNVAN,                                                            "
						+ "       NULL BLOKE_TUTAR,                                                               "
						+ "       B.VDKODU,                                                                       "
						+ "       CASE WHEN B.DURUM = 'GR' THEN 'İŞLENMEDİ'                                       "
						+ "            WHEN B.DURUM = 'OK' THEN 'İŞLENDİ'                                         "
						+ "       END DURUM                                                                       "
						+ "  FROM EHACIZ_ENT.BANKA_IN A, EHACIZ_ENT.ENT_HACIZ_IPTAL B                             "
						+ " WHERE B.HACIZ_IPTAL_PAKET_ID = A.PAKET_ID                                             "
						+ "   AND A.PAKET_TIPI = '4'                                                              "
						+ "   AND A.RECORD_STATUS = 'A'                                                           "
						+ "   AND B.RECORD_STATUS = 'A'                                                           ");

				if (bagIn.existsBagKey("PAKET_ID") && !bagIn.get("PAKET_ID").toString().equals("")) {
					buffer.append("AND PAKET_ID = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ID").toString());
					index++;
				}
				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BASL") && !bagIn.get("PAKET_ICERIK_TAR_BASL").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') >= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BASL").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BITIS") && !bagIn.get("PAKET_ICERIK_TAR_BITIS").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') <= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BITIS").toString());
					index++;
				}

			}
			if (bagIn.existsBagKey("KAYNAK") && bagIn.get("KAYNAK").toString().equals("SGK")) {
				buffer.append(" SELECT A.PAKET_ID,                                                                "
						+ "       A.KAYIT_SAYISI,                                                                 "
						+ "       A.PAKET_ICERIK_TARIH,                                                           "
						+ "       A.EKLENME_ZAMANI,                                                               "
						+ "       NULL VKN,                                                                          "
						+ "       NULL TCKN,                                                                         "
						+ "       B.HBNO,                                                                         "
						+ "       NULL AD_SOYAD_UNVAN,                                                            "
						+ "       NULL BLOKE_TUTAR,                                                               "
						+ "       B.VDKODU,                                                                       "
						+ "       CASE WHEN B.DURUM = 'GR' THEN 'İŞLENMEDİ'                                       "
						+ "            WHEN B.DURUM = 'OK' THEN 'İŞLENDİ'                                         "
						+ "       END DURUM                                                                       "
						+ "  FROM EHACIZ_ENT_SGK.BANKA_IN A, EHACIZ_ENT_SGK.ENT_HACIZ_IPTAL B                     "
						+ " WHERE B.HACIZ_IPTAL_PAKET_ID = A.PAKET_ID                                             "
						+ "   AND A.PAKET_TIPI = '4'                                                              "
						+ "   AND A.RECORD_STATUS = 'A'                                                           "
						+ "   AND B.RECORD_STATUS = 'A'                                                           ");

				if (bagIn.existsBagKey("PAKET_ID") && !bagIn.get("PAKET_ID").toString().equals("")) {
					buffer.append("AND PAKET_ID = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ID").toString());
					index++;
				}
				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BASL") && !bagIn.get("PAKET_ICERIK_TAR_BASL").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') >= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BASL").toString());
					index++;
				}

				if (bagIn.existsBagKey("PAKET_ICERIK_TAR_BITIS") && !bagIn.get("PAKET_ICERIK_TAR_BITIS").toString().equals("")) {
					buffer.append("AND TO_DATE(PAKET_ICERIK_TARIH,'YYYYMMDDHH24MISS') <= TO_DATE( ?, 'YYYYMMDD') ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("PAKET_ICERIK_TAR_BITIS").toString());
					index++;
				}

			}
		}


		sqlSp.put("SQL_STR", buffer.toString());

		return sqlSp;

	}
}