package tr.com.mkk.ksp.notification.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * 
 * @author yyilmaz
 * @date 15.05.2009
 * @category Web Raporları- RP304 Yatırımcı Onay Bekleyen İşlemler Raporu Raporu
 *
 */

public class RP304 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String senderMember = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
		String uyeNo = inBag.get("UYE_NO").toString();
		String hesapNo = inBag.get("HESAP_NO").toString();
		String sicilNo = inBag.get("SICIL_NO").toString();
		String yatirimciIslemDurumu = inBag.get("YATIRIMCI_ISLEM_DURUMU").toString();
		String islemDurumu = inBag.get("ISLEM_DURUMU").toString();
		String islemKanali = inBag.get("ISLEM_KANALI").toString();
		String basTarihi = inBag.get("BAS_TARIHI").toString();
		String bitisTarihi = inBag.get("BITIS_TARIHI").toString();

		if (!StringUtils.isEmpty(hesapNo) && StringUtils.isEmpty(uyeNo))
			throw new KSPException(ErrorConstants.TM410_errorCode, "Üye kodu dolu olmalıdır");

		StringBuilder strSql = new StringBuilder();
		strSql.append("SELECT /*RP304 RAPORU*/ ");
		strSql.append("to_char(ia.maturity_date,'DD/MM/YYYY') AS valor_tarihi, ");
		strSql.append("inv.registry_no AS sicil_no, ");
		strSql.append("TRIM(inv.first_name || ' ' ||inv.last_name || ' ' || inv.title) as ad_soyad_unvan, ");
		strSql.append("mem1.mbr_id AS gonderen_uye, aim1.mbr_acc_no AS gonderen_hesap, ");
		strSql.append("sa1.SUB_ACC_CODE as gonderen_alt_hesap, ");
		strSql.append("i.isin AS kiymet, sad.add_def_code AS ek_tanim, ia.amount AS adet, ");
		strSql.append("mem2.mbr_id AS rehin_alan_uye, aim2.mbr_acc_no AS rehin_alan_hesap, ");
		strSql.append("sa2.SUB_ACC_CODE as rehin_alan_alt_hesap, ");

		if (!senderMember.equals("MKK")) {
			strSql.append("'*****' as rehin_alan_hesap_unvani, ");
		}
		else
			strSql.append("aim2.title AS rehin_alan_hesap_unvani, ");

		strSql.append("DECODE (iad.inv_approve_stat,'GR', 'Giriş','ON', 'Onay','RD','Red') AS yatirimci_onay_durumu, ");
		strSql.append("to_char(iad.approve_reject_date,'DD/MM/YYYY') AS yatirimci_onay_tarihi, ");
		strSql.append("iad.approve_reject_time AS yatirimci_onay_saati, ");
		strSql.append("DECODE (ia.op_stat,'GR', 'Giriş','ON', 'Onay', 'OK','Onay','RD','Red','RO','Red','IP','İptal') AS islem_durumu, ");
		strSql.append("DECODE(iad.op_channel,'5','IVR','13','SMS','4','WEB','1','EKRAN','2','XML') AS islem_kanali, ");
		strSql.append("MSG.MESSAGE_ID as mesaj_no, ");
		strSql.append("IA.MSG_TYPE as mesaj_tipi ");
		strSql.append("FROM inv_approvements ia,inv_approvement_details iad, ");
		strSql.append("investors inv, ");
		strSql.append("accs_in_mbrs aim1, ");
		strSql.append("members mem1, ");
		strSql.append("accs_in_mbrs aim2, ");
		strSql.append("members mem2, ");
		strSql.append("isins_mics im, ");
		strSql.append("isins i, ");
		strSql.append("sec_additional_defs sad, ");
		strSql.append("sub_accounts sa1,sub_accounts sa2, ");
		strSql.append("messages msg ");
		strSql.append("WHERE iad.inv_approve_oid =ia.objid ");
		strSql.append("AND IA.MSG_ID_OID=MSG.OBJID ");
		strSql.append("AND IA.FROM_SUB_ACC_OID=sa1.OBJID ");
		strSql.append("AND IA.TO_SUB_ACC_OID=sa2.OBJID ");
		strSql.append("AND iad.registry_no_oid = inv.objid ");
		strSql.append("AND ia.from_csd_acc_id_oid = aim1.csd_acc_id_oid ");
		strSql.append("AND aim1.mbr_id_oid = mem1.objid ");
		strSql.append("AND ia.isin_mic_oid = im.objid ");
		strSql.append("AND im.isin_oid = i.objid ");
		strSql.append("AND ia.add_def_code_oid = sad.objid ");
		strSql.append("AND ia.to_csd_acc_id_oid = aim2.csd_acc_id_oid ");
		strSql.append("AND aim2.mbr_id_oid = mem2.objid ");
		strSql.append("AND ia.record_status = 'A' ");
		strSql.append("AND iad.record_status = 'A' ");
		strSql.append("AND inv.record_status = 'A' ");
		strSql.append("AND aim1.record_status = 'A' ");
		strSql.append("AND mem1.record_status = 'A' ");
		strSql.append("AND aim2.record_status = 'A' ");
		strSql.append("AND im.record_status = 'A' ");
		strSql.append("AND mem2.record_status = 'A' ");
		strSql.append("AND i.record_status = 'A' ");
		strSql.append("AND sad.record_status = 'A' ");

		if (!StringUtils.isEmpty(uyeNo)) {
			strSql.append("AND mem1.mbr_id=? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", uyeNo);
		}

		if (!StringUtils.isEmpty(hesapNo)) {
			strSql.append("AND aim1.mbr_acc_no=? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", hesapNo);
		}

		if (!StringUtils.isEmpty(sicilNo)) {
			strSql.append("AND inv.registry_no=? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", sicilNo);
		}

		if (!StringUtils.isEmpty(yatirimciIslemDurumu)) {
			strSql.append("AND iad.inv_approve_stat=? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", yatirimciIslemDurumu);
		}

		if (!StringUtils.isEmpty(islemDurumu)) {
			if (islemDurumu.equals("ON")) {
				strSql.append("AND (ia.op_stat=? or ia.op_stat='OK') ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", islemDurumu);
			}
			else if (islemDurumu.equals("RD")) {
				strSql.append("AND (ia.op_stat=? or ia.op_stat='RO') ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", islemDurumu);
			}
			else {
				strSql.append("AND ia.op_stat=? ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", islemDurumu);
			}
		}

		if (!StringUtils.isEmpty(islemKanali)) {
			strSql.append("AND iad.op_channel=? ");
			spOut.put(PARAM_KEY_PARAMS, index++, "-1", islemKanali);
		}

		if (!StringUtils.isEmpty(basTarihi) && !StringUtils.isEmpty(bitisTarihi)) {
			MKKDateTime yeniBasTarihi = new MKKDateTime(basTarihi);
			MKKDateTime yeniBitisTarihi = new MKKDateTime(bitisTarihi);
			MKKDateTime kontrolTarihi = MKKDateTimeUtil.addDays(yeniBasTarihi, 31);

			if (MKKDateTimeUtil.isAfterDate(yeniBitisTarihi, yeniBasTarihi)) {
				if (MKKDateTimeUtil.isBetweenDate(yeniBitisTarihi, yeniBasTarihi, kontrolTarihi)) {
					strSql.append("AND ia.maturity_date BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
					spOut.put(PARAM_KEY_PARAMS, index++, "-1", basTarihi);
					spOut.put(PARAM_KEY_PARAMS, index++, "-1", bitisTarihi);
				}
				else {
					throw new KSPException(ErrorConstants.BS119_errorCode, "Tarih aralığı en fazla 30 gün seçilebilmektedir!");
				}
			}
			else if (MKKDateTimeUtil.isEqualsDate(yeniBasTarihi, yeniBitisTarihi)) {
				strSql.append("AND ia.maturity_date=TO_DATE(?,'YYYYMMDD') ");
				spOut.put(PARAM_KEY_PARAMS, index++, "-1", yeniBasTarihi.toString());
			}
			else
				throw new KSPException(ErrorConstants.US62_errorCode, "Bitiş tarihi, başlangıç tarihinden büyük olmalıdır.");
		}

		strSql.append("ORDER BY ia.maturity_date,ia.objid ");

		spOut.put("SQL_STR", strSql.toString());

		return spOut;
	}
}
