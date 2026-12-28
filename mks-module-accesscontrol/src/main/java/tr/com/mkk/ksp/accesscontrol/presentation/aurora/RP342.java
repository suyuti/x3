
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author yyilmaz
 *
 */
public class RP342 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String mbrId = bagIn.get("UYE_KODU").toString();
		String mbrUserCode = bagIn.get("KULLANICI_KODU").toString();
		String userMemberCode = bagIn.get("USER_MEMBER_CODE").toString();
		String firstName = bagIn.get("ADI").toString();
		String lastName = bagIn.get("SOYADI").toString();
		String msgType = bagIn.get("MESAJ_KODU").toString();
		String msgFuncDesc = bagIn.get("ISLEV_ACIKLAMASI").toString();
		String opType = bagIn.get("YETKI_EKLEME_SILME").toString();
		String date1 = bagIn.get("TARIH1").toString();
		String date2 = bagIn.get("TARIH2").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT /*RP342 Kullanıcı Yetki İşlemleri Log Raporu*/ ");
		strSql.append(" MEM.MBR_ID as UYE_KODU,MU1.MBR_USERCODE as KULLANICI_KODU, ");
		strSql.append(" MU1.FIRST_NAME as ADI,MU1.LAST_NAME as SOYADI, ");
		strSql.append(" DECODE(MUAE.OP_STAT,'GR','Giriş','ON','Onay','IP','İptal','PI','İptal') as KAYDIN_DURUMU, ");
		strSql.append(" DECODE(MUAE.OP_TYPE,'E','Yetki Ekleme','C','Yetki Silme') as YETKI_EKLEME_SILME, ");
		strSql.append(" MT.MSG_TYPE as MESAJ_KODU, ");
		strSql.append(" MT.MSG_TYPE_DESC as MESAJ_ADI, ");
		strSql.append(" MF.FUNC_DESC as ISLEV_ACIKLAMASI, ");
		strSql.append(" TO_CHAR(MUAE.ENTRANCE_DATE,'DD/MM/YYYY') as YETKI_GIRIS_TARIHI, ");
		strSql.append(" TO_CHAR(MUAE.APPROVAL_DATE,'DD/MM/YYYY') as YETKI_ONAY_TARIHI, ");
		strSql.append(" MU2.MBR_USERCODE as GIREN_KULLANICI, ");
		strSql.append(" MU3.MBR_USERCODE as ONAYLAYAN_KULLANICI, ");
		strSql.append(" TO_CHAR(MUAE.END_USER_AUTH_DATE,'DD/MM/YYYY')as YETKI_BITIS_TARIHI ");
		strSql.append(" From ");
		strSql.append(" MBR_USER_AUTH_ENTRIES MUAE,MEMBERS mem,  MSG_FUNCTIONS mf,MSG_TYPES mt,mbr_users mu1,MBR_USERS mu2,MBR_USERS mu3 ");
		if (!"MKK".equals(userMemberCode)) {
			strSql.append(" ,MEMBERS mem2,(select m_i.MBR_ID as MBR_ID from MEMBERS m_i ,  ");
			strSql.append(" (select distinct mua_i.AUTH_FOR_MBR_ID_OID as mbroid from MBR_USER_AUTH mua_i, ");
			strSql.append(" MBR_USERS mu_i where  mua_i.MBR_USERCODE_OID = mu_i.OBJID  ");
			strSql.append(" and (mu_i.MBR_USERCODE = ? ) ");
			strSql.append(" and mu_i.RECORD_STATUS='A' ");
			strSql.append(" and mua_i.RECORD_STATUS='A') a_i ");
			strSql.append(" where m_i.OBJID = a_i.mbroid ");
			strSql.append(" and m_i.RECORD_STATUS='A') b_i ");
		}
		strSql.append(" where ");
		strSql.append(" MUAE.RECORD_STATUS='A' AND MEM.RECORD_STATUS='A' and MF.RECORD_STATUS='A'and MT.RECORD_STATUS='A' ");
		strSql.append(" and MU1.RECORD_STATUS='A' and MU2.RECORD_STATUS='A'and MU3.RECORD_STATUS (+) ='A'  ");
		strSql.append(" and nvl(MU1.OP_STAT_SUB_TYPE, ' ') !='KU' ");
		strSql.append(" and MUAE.AUTH_MBR_ID_OID=MEM.OBJID ");
		strSql.append(" and MUAE.MSG_FUNCTION_OID=MF.OBJID ");
		strSql.append(" and MUAE.MBR_USER_CODE_OID=MU1.OBJID ");
		strSql.append(" and MUAE.ENT_MBR_USER_CODE_OID=MU2.OBJID ");
		strSql.append(" and MUAE.APP_MBR_USR_CODE_OID = MU3.OBJID (+) ");
		strSql.append(" and MF.MSG_TYPE_OID=MT.OBJID ");
		if (!"MKK".equals(userMemberCode)) {
			strSql.append(" and MEM.MBR_ID = b_i.MBR_ID AND MEM2.RECORD_STATUS= 'A' ");
			strSql.append(" and MU1.MBR_ID_OID = MEM2.OBJID ");
			strSql.append(" and MEM2.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("REPORT_USER").toString());// sistemdeki
																					// kullanici
			spOut.put("PARAMS", index++, "-1", userMemberCode);// sistemdeki
																// kullanicinin
																// üyesi
			if (!StringUtils.isEmpty(mbrId)) {
				strSql.append(" AND b_i.MBR_ID = ? ");
				spOut.put("PARAMS", index++, "-1", mbrId);
			}
		}
		if (!StringUtils.isEmpty(mbrId)) {
			strSql.append(" AND MEM.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!StringUtils.isEmpty(mbrUserCode)) {
			strSql.append(" AND MU1.MBR_USERCODE = ? ");
			spOut.put("PARAMS", index++, "-1", mbrUserCode);
		}

		if (!StringUtils.isEmpty(firstName)) {
			strSql.append(" AND MU1.FIRST_NAME = ? ");
			spOut.put("PARAMS", index++, "-1", firstName);
		}

		if (!StringUtils.isEmpty(lastName)) {
			strSql.append(" AND MU1.LAST_NAME = ? ");
			spOut.put("PARAMS", index++, "-1", lastName);
		}

		if (!StringUtils.isEmpty(msgType)) {
			strSql.append(" AND MT.MSG_TYPE = ? ");
			spOut.put("PARAMS", index++, "-1", msgType);
		}

		if (!StringUtils.isEmpty(msgFuncDesc)) {
			strSql.append(" AND MF.FUNC_DESC = ? ");
			spOut.put("PARAMS", index++, "-1", msgFuncDesc);
		}

		if (!StringUtils.isEmpty(opType)) {
			strSql.append(" AND MUAE.OP_TYPE = ? ");
			spOut.put("PARAMS", index++, "-1", opType);
		}

		if (!StringUtils.isEmpty(date1) && !StringUtils.isEmpty(date2)) {
			strSql.append(
					" AND (MUAE.ENTRANCE_DATE between TO_DATE(?,'YYYYMMDD') and TO_DATE(?,'YYYYMMDD')  OR MUAE.APPROVAL_DATE between TO_DATE(?,'YYYYMMDD') and TO_DATE(?,'YYYYMMDD') ) ");
			spOut.put("PARAMS", index++, "-1", date1);
			spOut.put("PARAMS", index++, "-1", date2);
			spOut.put("PARAMS", index++, "-1", date1);
			spOut.put("PARAMS", index++, "-1", date2);
		}

		strSql.append(" ORDER BY ");
		strSql.append(" MEM.MBR_ID, ");
		strSql.append(" MT.MSG_TYPE, ");
		strSql.append(" MF.FUNC_DESC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}
}
