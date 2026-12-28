/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Java class to produce the report SQL for RP085 report.
 * 
 * @author bzkaracol, seren
 *
 */
public class RP275 extends AbstractReport {

	public SP generateDWSQLString(CSBag inBag) throws CSException, KSPException {

		String mbrOid = validateAndGetMbrOid(inBag.get("MBR_ID").toString());
		String accOid = validateAndGetAccOid(inBag.get("MBR_ID").toString(), inBag.get("MBR_ACC_NO").toString());
		String invOid = validateAndGetInvOid(inBag.get("REGISTRY_NO").toString());

		boolean isGiris = inBag.get("GIRIS").toString().equals("1");
		boolean isGirisCikis = inBag.get("GIRIS_CIKIS").toString().equals("1");
		boolean isCikis = inBag.get("CIKIS").toString().equals("1");

		int index = 0;
		SP sqlSp = new SP();

		StringBuilder str = new StringBuilder();
		str.append(" select distinct * from (SELECT TO_CHAR(TO_DATE (T.DATE_OID, 'YYYYMMDD'), 'DD/MM/YYYY') HAREKET_TARIHI, ");
		str.append(
				"        SUBSTR(T.TRANSACTION_TIME,1,2)||':'||SUBSTR(T.TRANSACTION_TIME,3,2)||':'||SUBSTR(T.TRANSACTION_TIME,5,2) HAREKET_SAATI, ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A1.ACC_OID,'X', null,A1.MBR_ID) else decode(A2.ACC_OID,'X', null,A2.MBR_ID) end GONDEREN_KURUM_KODU, ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A1.ACC_OID,'X', null,A1.MBR_ACC_NO) else decode(A2.ACC_OID,'X', null,A2.MBR_ACC_NO) end GONDEREN_HESAP_NO, ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A1.ACC_OID,'X', null,T.SUB_ACC_CODE) else decode(A2.ACC_OID,'X', null,T.FROM_TO_SUB_ACC_CODE) end GONDEREN_ALT_HESAP_NO,  ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A1.ACC_OID,'X', null,A1.ACC_TITLE) else decode(A2.ACC_OID,'X', null,A2.ACC_TITLE) end GONDEREN_AD_SOYAD_UNVAN, ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A2.ACC_OID,'X', null,A2.MBR_ID) else decode(A1.ACC_OID,'X', null,A1.MBR_ID) end ALAN_KURUM_KODU, ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A2.ACC_OID,'X', null,A2.MBR_ACC_NO) else decode(A1.ACC_OID,'X', null,A1.MBR_ACC_NO) end ALAN_HESAP_NO, ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A2.ACC_OID,'X', null,T.FROM_TO_SUB_ACC_CODE) else decode(A1.ACC_OID,'X', null,T.SUB_ACC_CODE) end ALAN_ALT_HESAP_NO,  ");
		str.append(
				"        case when trans_direction_01 = -1 then decode(A2.ACC_OID,'X', null,A2.ACC_TITLE) else decode(A1.ACC_OID,'X', null,A1.ACC_TITLE) end ALAN_AD_SOYAD_UNVAN, ");
		str.append("        IM.MIC MIC, IM.ISIN ISIN, SAD.ADD_DEF_CODE EK_TANIM, ");

		str.append("        I.INST_CODE TALIMAT_KODU, I.INST_CODE_DESC TALIMAT_ACIKLAMASI, ");
		str.append("        M.MBR_USER_CODE GONDEREN_KULLANICI_KODU, T.TRNS_AMOUNT HAREKET_ADEDI, ");
		str.append("        T.TRNS_AMOUNT * T.RP_CLOSING_PRICE_S2 HAREKET_DEGERI, ");
		str.append(
				"        A3.MBR_ID MALIK_UYE,A3.MBR_ACC_NO MALIK_HESAP,A3.MBR_ID TESIS_EDEN_UYE,A3.MBR_ACC_NO TESIS_EDEN_HESAP,A4.MBR_ID HAK_SAHIBI_UYE,A4.MBR_ACC_NO HAK_SAHIBI_HESAP ");
		str.append("   FROM VERA.TRANS_EKSTRE T,  ");
		str.append("        VERA.INST_CODES I, ");
		str.append("        VERA.MBR_USERS M, ");
		str.append("        VERA.ACCOUNTS A1, ");
		str.append("        VERA.ACCOUNTS A2, ");
		str.append("        VERA.ISINS_MICS IM, ");
		str.append("        VERA.SEC_ADDITIONAL_DEFS SAD, ");
		str.append("        vera.USUFRUCTS U, ");
		str.append("        VERA.ACCOUNTS A3, ");
		str.append("        VERA.ACCOUNTS A4 ");
		str.append("  WHERE ");
		str.append("    DATE_OID BETWEEN  ?  AND  ?  ");
		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_1").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("TRANSACTION_DATE_2").toString());
		str.append("    AND I.RECORD_STATUS = 'A' ");
		str.append("    AND M.RECORD_STATUS = 'A' ");
		str.append("    AND A1.RECORD_STATUS = 'A' ");
		str.append("    AND A2.RECORD_STATUS = 'A' ");
		str.append("    AND T.RECORD_STATUS='A' ");
		str.append("    AND IM.RECORD_STATUS='A' ");
		str.append("    AND SAD.RECORD_STATUS='A' ");
		str.append("    AND U.RECORD_STATUS='A' ");
		str.append("    AND A3.RECORD_STATUS = 'A' ");
		str.append("    AND A4.RECORD_STATUS = 'A' ");
		str.append("    AND NVL(TRANSACTION_STAT,'X')<>'I' ");
		str.append("    AND T.INST_CODE_OID = I.INST_CODE_OID ");
		str.append("    AND IM.ISIN_MIC_OID=T.ISIN_MIC_OID ");
		str.append("    AND SAD.ADD_DEF_OID=T.ADD_DEF_OID ");
		str.append("    AND T.SDR_USER_OID = M.MBR_USER_OID ");
		str.append("    AND T.ACC_OID = A1.ACC_OID ");
		str.append("    AND T.FROM_TO_ACC_OID = A2.ACC_OID ");
		str.append("    AND T.ADD_DEF_OID=U.ADD_DEF_OID ");
		str.append("    AND U.USUFRUCT_REF_NO=SAD.BAN_REF_NO ");
		str.append("    AND SAD.ADD_DEF_OID=U.ADD_DEF_OID ");
		str.append("    AND IM.ISIN_MIC_OID=U.ISIN_MIC_OID ");
		str.append("    AND U.OWNER_ACC_OID=A3.ACC_OID ");
		str.append("    AND U.USUFRUCTARY_ACC_OID=A4.ACC_OID ");

		if (!inBag.get("MBR_CLASS_CODE").toString().equals("")) {
			str.append("    AND A1.MBR_CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MBR_CLASS_CODE").toString());
		}
		if (StringUtils.isNotEmpty(mbrOid)) {
			str.append("    AND A1.MBR_OID = ? ");
			sqlSp.put("PARAMS", index++, "-1", mbrOid);
		}
		if (StringUtils.isNotEmpty(accOid)) {
			str.append("    AND A1.ACC_OID = ?  ");
			sqlSp.put("PARAMS", index++, "-1", accOid);
		}
		if (StringUtils.isNotEmpty(invOid)) {
			str.append("   AND A1.ACC_OID IN (SELECT ACC_OID FROM VERA.ACCOUNT_IDENTITIES WHERE RECORD_STATUS='A' AND INV_OID = ? ) ");
			sqlSp.put("PARAMS", index++, "-1", invOid);
		}

		if (!inBag.get("DET_CLASS_CODE").toString().equals("")) {
			str.append("    AND IM.SEC_TYPE_CODE= ?  ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("DET_CLASS_CODE").toString());
		}

		if (!inBag.get("MIC").toString().equals("")) {
			str.append("    AND IM.MIC = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("MIC").toString());
		}

		if (!inBag.get("ISIN").toString().equals("")) {
			str.append("    AND IM.ISIN = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ISIN").toString());
		}

		if (!inBag.get("ADD_DEF_CODE").toString().equals("")) {
			str.append("    AND SAD.ADD_DEF_CODE = ? ");
			sqlSp.put("PARAMS", index++, "-1", inBag.get("ADD_DEF_CODE").toString());
		}

		if (!inBag.get("DW_INST_CODES").toString().equals("")) {
			str.append("    AND I.INST_CODE in ( '" + inBag.get("DW_INST_CODES").toString().replaceAll(",", "','") + "' ) ");
		}
		if (inBag.get("HESAPLAR_ARASI").toString().equals("1")) {
			str.append("    AND T.IN_ACC_FLG = 'N' ");
		}
		if (inBag.get("ALT_HESAPLAR_ARASI").toString().equals("1")) {
			str.append("    AND T.IN_ACC_FLG = 'Y' ");
		}

		if (isGirisCikis)
			str.append("    AND ( TRANS_DIRECTION_01=1 OR TRANS_DIRECTION_01=-1) ");
		else if (isGiris)
			str.append("    AND TRANS_DIRECTION_01=1 ");
		else if (isCikis)
			str.append("    AND TRANS_DIRECTION_01=-1 ");

		str.append("    AND T.TRNS_AMOUNT >= ?  ");
		str.append("    AND T.TRNS_AMOUNT <= ?  ");
		sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_1").toString());
		sqlSp.put("PARAMS", index++, "-1", inBag.get("AMOUNT_2").toString());

		str.append("    ) ");
		str.append(" ORDER BY HAREKET_TARIHI, ");
		str.append("          HAREKET_SAATI, ");
		str.append("          GONDEREN_KURUM_KODU, ");
		str.append("          GONDEREN_HESAP_NO, ");
		str.append("          GONDEREN_ALT_HESAP_NO , ");
		str.append("          ALAN_KURUM_KODU, ");
		str.append("          ALAN_HESAP_NO, ");
		str.append("          ALAN_ALT_HESAP_NO , ");
		str.append("          MIC, ");
		str.append("          ISIN, ");
		str.append("          EK_TANIM, ");
		str.append("          TALIMAT_KODU, ");
		str.append("          TALIMAT_ACIKLAMASI , ");
		str.append("          HAREKET_ADEDI   ");

		sqlSp.put("SQL_STR", str.toString());

		return sqlSp;
	}

	private String validateAndGetInvOid(String registryNo) throws KSPException, CSException {

		if (StringUtils.isNotEmpty(registryNo)) {
			SP sp = ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO).put("CRI_REG_NO", registryNo));

			if (sp.existsKey("INV_OID") && StringUtils.isNotEmpty(sp.getAsString("INV_OID")))
				return sp.getAsString("INV_OID");
			else {
				ExceptionHandler.throwCSException("Girilen sicil no sistemde kayitli degildir!");
				return null;
			}

		}
		else
			return null;

	}

	private String validateAndGetAccOid(String mbrId, String accNo) throws CSException, KSPException {

		if (StringUtils.isNotEmpty(accNo)) {

			if (StringUtils.isEmpty(mbrId))
				ExceptionHandler.throwCSException("Hesap numarası girildi ise üye kodu bilgisi de dolu olmalıdır.");

			SP sp = ServiceExecuter
					.executeInNewTx(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT).put("MEMBER_ID", mbrId).put("ACC_NO", accNo));

			if (sp.existsKey("ACC_OID") && StringUtils.isNotEmpty(sp.getAsString("ACC_OID")))
				return sp.getAsString("ACC_OID");
			else {
				ExceptionHandler.throwCSException("Uyenin boyle bir hesabi bulunmamaktadir!");
				return null;
			}

		}
		else
			return null;

	}

	private String validateAndGetMbrOid(String mbrId) throws KSPException, CSException {

		if (StringUtils.isNotEmpty(mbrId)) {

			SP sp = ServiceExecuter.executeInNewTx(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER).put("MEMBER_ID", mbrId));

			if (sp.existsKey("MBR_OID") && StringUtils.isNotEmpty(sp.getAsString("MBR_OID")))
				return sp.getAsString("MBR_OID");
			else {
				ExceptionHandler.throwCSException("Böyle bir üye bulunmamaktadir!");
				return null;
			}

		}
		else
			return null;

	}

}