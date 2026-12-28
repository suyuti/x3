
package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;

public class RP359 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String degisiklikTarihi1 = bagIn.get("DEGISIKLIK_TARIHI1").toString();
		String degisiklikTarihi2 = bagIn.get("DEGISIKLIK_TARIHI2").toString();
		String ihracciUye = bagIn.get("IHRACCI_UYE").toString();
		String isin = bagIn.get("ISIN").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append(
				"select a.ihracci_uye, a. isin, TO_CHAR (a.islem_tarihi,'DD/MM/YYYY HH24:MI:SS') islem_tarihi, a.islem_referansi, a.islem_tipi, ");
		strSql.append("a.onay_kullanicisi, a.degisen_alan, replace(a.eski_deger,'.',',') eski_deger, replace(a.yeni_deger,'.',',') yeni_deger from (  ");
		strSql.append("select  /* RP359 ISIN Log Raporu*/ ");
		strSql.append("mem.mbr_id ihracci_uye, ");
		strSql.append("isn.isin isin, ");
		strSql.append("iol.op_date islem_tarihi, ");
		strSql.append("msg.message_id islem_referansi, ");
		strSql.append("msgf.func_desc islem_tipi, ");
		strSql.append("usr.mbr_usercode onay_kullanicisi, ");
		strSql.append("(case when ipm.isin_param_value = 'KIYMET_YONETICISI' then 'Portföy Saklayıcısı' else ipm.isin_param_desc end) degisen_alan, ");
		strSql.append("nvl((select key_value from isin_param_lookups look ");
		strSql.append("where look.record_status = 'A' and LOOK.ISIN_PARAM_MAPPING_OID = ipm.objid ");
		strSql.append("and LOOK.KEY_CODE = iol.old_value),decode(iol.new_value,'SİLİNDİ','',iol.old_value)) eski_deger, ");
		strSql.append("nvl((select key_value from isin_param_lookups look ");
		strSql.append("where look.record_status = 'A' and LOOK.ISIN_PARAM_MAPPING_OID = ipm.objid ");
		strSql.append("and LOOK.KEY_CODE = iol.new_value),iol.new_value) yeni_deger ");
		strSql.append("from isins_imics_op_logs iol, ");
		strSql.append("isin_param_mappings ipm, ");
		strSql.append("members mem, ");
		strSql.append("isins isn, ");
		strSql.append("messages msg, ");
		strSql.append("msg_functions msgf, ");
		strSql.append("mbr_users usr, ");
		strSql.append("isins_mics mics ");
		strSql.append("WHERE iol.isin_mic_oid = mics.objid ");
		strSql.append("and iol.msg_id_oid = msg.objid ");
		strSql.append("and iol.param_mapping_oid = ipm.objid ");
		strSql.append("and msg.msg_function_oid = msgf.objid ");
		strSql.append("and msg.sdr_usercode_oid = usr.objid ");
		strSql.append("and isn.mbr_id_oid = mem.objid ");
		strSql.append("and mics.isin_oid = isn.objid ");
		strSql.append("and iol.record_status='A' ");
		strSql.append("and ipm.record_status='A' ");
		strSql.append("and mem.record_status='A' ");
		strSql.append("and msg.record_status='A' ");
		strSql.append("and msgf.record_status='A' ");
		strSql.append("and usr.record_status='A' ");

		if (!"".equals(ihracciUye)) {
			strSql.append("and mem.mbr_id = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ihracciUye);
		}

		if (!"".equals(isin)) {
			strSql.append("and isn.isin = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
		}

		if (!"".equals(islemTipi)) {
			strSql.append("and msgf.msg_function = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemTipi);
		}

		if (!StringUtils.isEmpty(degisiklikTarihi1) && !StringUtils.isEmpty(degisiklikTarihi2)) {
			strSql.append("and trunc(iol.op_date) between  to_date(?,'YYYYMMDD') and to_date(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", degisiklikTarihi1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", degisiklikTarihi2);
		}

		strSql.append("order by 3 desc, 2 asc ");
		strSql.append(" ) a ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	/**
	 * <b>Servis adi: </b> MKK_GET_MSG_FUNCTION <br>
	 * <b>Amac: </b>ISINS_IMICS_OP_LOGS tablosundaki kayıtların mesaj fonksiyonlarını elde etmek <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: MSG_FUNCTION, FUNC_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_MSG_FUNCTION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_MSG_FUNCTION)
 public static CSBag getMsgFunction(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String[] msgFunctionArray;
		MsgFunction msgFunction;
		try {
			GeneralParam resParam = CacheUtil.getGeneralParamByKeyCode("MSG_FUNCTION_OF_ISIN_OPERATION_LOG");
			if (null != resParam) {
				String resMsgFunc = resParam.getKeyValue();
				String pattern = ",";
				msgFunctionArray = resMsgFunc.split(pattern);

				for (int i = 0; i < msgFunctionArray.length; i++) {
					msgFunction = new MsgFunctionModel().findByMsgFunction(msgFunctionArray[i]);
					outBag.put("LIST", i, 0, msgFunctionArray[i]);
					outBag.put("LIST", i, 1, msgFunction.getFunctionDesc());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}
}
