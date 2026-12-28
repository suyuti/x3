
package tr.com.mkk.ksp.pon.presentation.aurora;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.pon.internal.PonConstants;

/**
 * @author merden
 */
public class RP318 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		boolean transFlagIade = bagIn.existsBagKey("ISLEM_TIPI") && bagIn.get("ISLEM_TIPI").toString().equals(PonConstants.PON_TRANSFER_CANCEL) ? true
				: false;
		boolean transFlagDagitim = bagIn.existsBagKey("ISLEM_TIPI") && bagIn.get("ISLEM_TIPI").toString().equals(PonConstants.PON_TRANSFER_NEW) ? true
				: false;

		StringBuilder sqlStr = new StringBuilder("");

		StringBuilder sqlStrIade = new StringBuilder("");

		StringBuilder sqlStrAll = new StringBuilder("");

		// Begin ortak sql
		sqlStrAll.append("DECODE" +
				"(pt.transfer_flag, " +
				"'" + PonConstants.PON_TRANSFER_NEW + "','Dağıtım'," +
				"'" + PonConstants.PON_TRANSFER_CANCEL + "','İade'," +
				"''" +
				") AS ISLEM_TIPI, " +
				"DECODE" +
				"(pt.op_code, " +
				"'ON','Onay'," +
				"'OK','Onay Kabul'," +
				"'IG','İlk Giriş'," +
				"'RG','Red Giriş'," +
				"'RD','Red'," +
				"'GI','Giriş İptal'," +
				"'OI','Onay İptal'," +
				"'IP','İptal'," +
				"''" +
				") AS ISLEM_DURUMU, " +
				"pt.amount AS ISLEM_ADET ");

		sqlStrAll.append(", PT.REFUSE_REASON AS RED_NEDENI ");

		sqlStrAll.append("FROM PUBOFF_TRANSFERS pt, members mbr1," +
				" members mbr2, isins isin, isins_mics isinmic," +
				" sec_additional_defs adddef, ACCS_IN_MBRS acc1, ACCS_IN_MBRS acc2 ");

		sqlStrAll.append("WHERE pt.isin_mic_oid = isinmic.objid " +
				"AND pt.add_def_code_oid = adddef.objid ");

		sqlStrAll.append("AND isinmic.isin_oid = isin.objid " +
				"AND pt.op_code <> 'EK' " +
				"AND pt.record_status = 'A' " +
				"AND mbr1.record_status = 'A' " +
				"AND mbr2.record_status = 'A' " +
				"AND isin.record_status = 'A' " +
				"AND isinmic.record_status = 'A' " +
				"AND adddef.record_status = 'A' " +
				"AND acc1.record_status = 'A' " +
				"AND acc2.record_status = 'A' ");

		// End ortak sql

		/* RP318 rapor sql sorgusu */
		sqlStr.append("SELECT sl.islem_tarihi," +
				"sl.gonderen_uye_kodu," +
				"sl.gonderen_uye_unvan," +
				"sl.gonderen_hesap_no," +
				"sl.isin," +
				"sl.isin_aciklama," +
				"sl.ek_tanim," +
				"sl.alan_uye_kodu," +
				"sl.alan_uye_unvan," +
				"sl.alan_hesap_no," +
				"sl.islem_durumu," +
				"sl.islem_tipi," +
				"sl.islem_adet," +
				"sl.red_nedeni " +
				"FROM ( ");

		if (transFlagIade || (!transFlagIade && !transFlagDagitim)) {

			sqlStrIade.append("select /* RP318 -- iade */  TO_CHAR(pt.process_date, 'DD/MM/YYYY') AS ISLEM_TARIHI, " +
					"mbr2.mbr_id AS GONDEREN_UYE_KODU, MBR2.TITLE AS GONDEREN_UYE_UNVAN, ACC2.MBR_ACC_NO GONDEREN_HESAP_NO, " +
					"isin.isin AS ISIN, ISIN.ISIN_DESC AS ISIN_ACIKLAMA, adddef.add_def_code AS EK_TANIM, " +
					"mbr1.mbr_id AS ALAN_UYE_KODU, MBR1.TITLE AS ALAN_UYE_UNVAN, ACC1.MBR_ACC_NO ALAN_HESAP_NO, ");

			sqlStrIade.append(sqlStrAll);

			if (bagIn.existsBagKey("GND_UYE_KODU") && !bagIn.get("GND_UYE_KODU").toString().equals("")) {
				sqlStrIade.append("AND mbr1.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("GND_UYE_KODU").toString());
				index++;
			}
			if (bagIn.existsBagKey("GND_HESAP_NO") && !bagIn.get("GND_HESAP_NO").toString().equals("")) {
				sqlStrIade.append("AND acc1.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("GND_HESAP_NO").toString());
				index++;
			}

			if (bagIn.existsBagKey("ALAN_UYE_KODU") && !bagIn.get("ALAN_UYE_KODU").toString().equals("")) {
				sqlStrIade.append("AND mbr2.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ALAN_UYE_KODU").toString());
				index++;
			}
			if (bagIn.existsBagKey("ALAN_HESAP_NO") && !bagIn.get("ALAN_HESAP_NO").toString().equals("")) {
				sqlStrIade.append("AND acc2.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ALAN_HESAP_NO").toString());
				index++;
			}

			if (bagIn.existsBagKey("TARIH1") && bagIn.get("TARIH1").toString().length() > 0) {
				sqlStrIade.append("AND pt.process_date >= TO_DATE ( ?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
				index++;
			}
			if (bagIn.existsBagKey("TARIH2") && bagIn.get("TARIH2").toString().length() > 0) {
				sqlStrIade.append("AND pt.process_date <= TO_DATE ( ?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStrIade.append("AND isin.isin = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
				index++;
			}
			if (bagIn.existsBagKey("EK_TANIM") && !bagIn.get("EK_TANIM").toString().equals("")) {
				sqlStrIade.append("AND adddef.add_def_code = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("EK_TANIM").toString());
				index++;
			}
			if (bagIn.existsBagKey("ISLEM_DURUMU") && !bagIn.get("ISLEM_DURUMU").toString().equals("")) {
				sqlStrIade.append("AND pt.op_code = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_DURUMU").toString());
				index++;
			}
			if (bagIn.existsBagKey("ISLEM_ADET") && (new BigDecimal(bagIn.get("ISLEM_ADET").toString()).compareTo(new BigDecimal(0)) > 0)) {
				sqlStrIade.append("AND pt.amount = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_ADET").toString());
				index++;
			}

			sqlStrIade.append("AND pt.issuer_mbr_id_oid = mbr2.objid " +
					"AND PT.MBR_CODE_OID = MBR1.OBJID ");

			sqlStrIade.append("AND PT.ISSUER_ACC_ID_OID = ACC2.CSD_ACC_ID_OID " +
					"AND PT.INV_ACC_ID_OID = ACC1.CSD_ACC_ID_OID ");

			sqlStrIade.append("AND pt.transfer_flag = " + "'" + PonConstants.PON_TRANSFER_CANCEL + "' ");

			if (transFlagIade)
				sqlStr.append(sqlStrIade);

		}

		if (transFlagDagitim || (!transFlagIade && !transFlagDagitim)) {
			sqlStr.append("select /* RP318 -- dagitim */ TO_CHAR(pt.process_date, 'DD/MM/YYYY') AS ISLEM_TARIHI, " +
					"mbr1.mbr_id AS GONDEREN_UYE_KODU, MBR1.TITLE AS GONDEREN_UYE_UNVAN, ACC1.MBR_ACC_NO GONDEREN_HESAP_NO, " +
					"isin.isin AS ISIN, ISIN.ISIN_DESC AS ISIN_ACIKLAMA, adddef.add_def_code AS EK_TANIM, " +
					"mbr2.mbr_id AS ALAN_UYE_KODU, MBR2.TITLE AS ALAN_UYE_UNVAN, ACC2.MBR_ACC_NO ALAN_HESAP_NO, ");

			sqlStr.append(sqlStrAll);

			if (bagIn.existsBagKey("GND_UYE_KODU") && !bagIn.get("GND_UYE_KODU").toString().equals("")) {
				sqlStr.append("AND mbr1.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("GND_UYE_KODU").toString());
				index++;
			}
			if (bagIn.existsBagKey("GND_HESAP_NO") && !bagIn.get("GND_HESAP_NO").toString().equals("")) {
				sqlStr.append("AND acc1.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("GND_HESAP_NO").toString());
				index++;
			}

			if (bagIn.existsBagKey("ALAN_UYE_KODU") && !bagIn.get("ALAN_UYE_KODU").toString().equals("")) {
				sqlStr.append("AND mbr2.mbr_id = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ALAN_UYE_KODU").toString());
				index++;
			}
			if (bagIn.existsBagKey("ALAN_HESAP_NO") && !bagIn.get("ALAN_HESAP_NO").toString().equals("")) {
				sqlStr.append("AND acc2.MBR_ACC_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ALAN_HESAP_NO").toString());
				index++;
			}

			if (bagIn.existsBagKey("TARIH1") && bagIn.get("TARIH1").toString().length() > 0) {
				sqlStr.append("AND pt.process_date >= TO_DATE ( ?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
				index++;
			}
			if (bagIn.existsBagKey("TARIH2") && bagIn.get("TARIH2").toString().length() > 0) {
				sqlStr.append("AND pt.process_date <= TO_DATE ( ?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStr.append("AND isin.isin = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
				index++;
			}
			if (bagIn.existsBagKey("EK_TANIM") && !bagIn.get("EK_TANIM").toString().equals("")) {
				sqlStr.append("AND adddef.add_def_code = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("EK_TANIM").toString());
				index++;
			}
			if (bagIn.existsBagKey("ISLEM_DURUMU") && !bagIn.get("ISLEM_DURUMU").toString().equals("")) {
				sqlStr.append("AND pt.op_code = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_DURUMU").toString());
				index++;
			}
			if (bagIn.existsBagKey("ISLEM_ADET") && (new BigDecimal(bagIn.get("ISLEM_ADET").toString()).compareTo(new BigDecimal(0)) > 0)) {
				sqlStr.append("AND pt.amount = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_ADET").toString());
				index++;
			}

			sqlStr.append("AND pt.issuer_mbr_id_oid = mbr1.objid " +
					"AND PT.MBR_CODE_OID = MBR2.OBJID ");

			sqlStr.append("AND PT.ISSUER_ACC_ID_OID = ACC1.CSD_ACC_ID_OID " +
					"AND PT.INV_ACC_ID_OID = ACC2.CSD_ACC_ID_OID ");

			sqlStr.append("AND pt.transfer_flag = " + "'" + PonConstants.PON_TRANSFER_NEW + "' ");

			if ((!transFlagIade && !transFlagDagitim)) {
				sqlStr.append("UNION ALL ");
				sqlStr.append(sqlStrIade);
			}

		}

		sqlStr.append(") sl ");

		sqlStr.append("ORDER BY sl.islem_tarihi, " +
				"sl.gonderen_uye_kodu, " +
				"sl.gonderen_hesap_no, " +
				"sl.alan_uye_kodu, " +
				"sl.alan_hesap_no, " +
				"sl.isin, " +
				"sl.ek_tanim, " +
				"sl.islem_durumu");

		/* END SQL */

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}

}
