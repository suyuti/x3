package tr.com.mkk.ksp.retention.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.model.MemberModel;

/**
 * Java class to produce the report SQL for RP184 report.
 *
 */
public class RP393 extends AbstractReport {

	public SP generateDWSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder sqlStr = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		String mbrId = bagIn.get("MBR_ID").toString();
		String accountNo = bagIn.get("HESAPNO").toString();
		String baslangicTarih = bagIn.get("BILDIRIMTARIHI1").toString();
		String bitisTarih = bagIn.get("BILDIRIMTARIHI2").toString();

		sqlStr.append(" SELECT A2.MBR_ID UYE_KODU, A2.MBR_ACC_NO HESAP_NO, A1.COUNT GUN_SAYISI,VERA.GET_INV_NAMES(A2.ACC_OID) AD_SOYAD_UNVAN");
		sqlStr.append(" FROM (  SELECT B.ACC_OID, COUNT (DISTINCT DATE_OID) COUNT ");
		sqlStr.append(" FROM VERA.BALANCES_ACC B ");
		sqlStr.append(" WHERE     B.DATE_OID BETWEEN ? AND ?  ");
		sqlSp.put("PARAMS", index, "-1", baslangicTarih);
		index++;
		sqlSp.put("PARAMS", index, "-1", bitisTarih);
		index++;
		if (StringUtils.isNotBlank(mbrId)) {
			sqlStr.append(" AND B.MBR_OID = ? ");
			sqlSp.put("PARAMS", index, "-1", new MemberModel().findByMbrId(mbrId).getObjid());
			index++;
		}
		sqlStr.append(" AND SUB_ACC_OID = 'HACZ' ");
		sqlStr.append(" GROUP BY B.ACC_OID) A1, ");
		sqlStr.append(" VERA.ACCOUNTS A2 ");

		if (StringUtils.isNotBlank(accountNo)) {
			sqlStr.append(" WHERE A1.ACC_OID = A2.ACC_OID AND MBR_ACC_NO = ? ");
			sqlSp.put("PARAMS", index, "-1", accountNo);
			index++;
		}

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}