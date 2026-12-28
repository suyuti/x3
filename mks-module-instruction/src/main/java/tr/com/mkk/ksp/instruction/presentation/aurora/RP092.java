/*
 * Created on 29.Eyl.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP092 report.
 * 
 * @author seren
 *
 */
public class RP092 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String selectStr = "";
		SP sqlSp = new SP();
		int index = 0;

		selectStr = selectStr + "SELECT ";
		selectStr = selectStr + "MESSAGES.MESSAGE_ID MESSAGE_ID, ";
		selectStr = selectStr + "INST.INST_ID TALIMAT_ID,  ";
		selectStr = selectStr + "IC.INST_CODE TALIMAT_KODU,  ";
		selectStr = selectStr + "INST.INST_STAT TALIMAT_DURUMU, ";
		selectStr = selectStr + "FROM_MEMBER.MBR_ID GONDEREN_KURUM, ";
		selectStr = selectStr + "TO_MEMBER.MBR_ID ALAN_KURUM,  ";
		selectStr = selectStr + "TO_AIM.MBR_ACC_NO ALAN_KURUM_HESAP, ";
		selectStr = selectStr + "TO_SUB.SUB_ACC_CODE ALAN_KURUM_ALT_HESAP, ";
		selectStr = selectStr + "ISIN.ISIN ISIN,  ";
		selectStr = selectStr + "MIC.MIC MIC, ";
		selectStr = selectStr + "SAD.ADD_DEF_CODE EK_TANIM, ";
		selectStr = selectStr + "INST.AMOUNT ADET,  ";
		selectStr = selectStr + "INST.REMAINDER KALAN_ADET, ";
		selectStr = selectStr + "TO_CHAR(INST.VL_START_DATE,'DD/MM/YYYY') VALOR_TARIHI, ";
		selectStr = selectStr
				+ "DECODE(INST.VL_START_TIME, NULL, '', SUBSTR(INST.VL_START_TIME,0,2) || ':' ||SUBSTR(INST.VL_START_TIME,3,2) || ':' ||SUBSTR(INST.VL_START_TIME,5,2)) VALOR_SAATI, ";
		selectStr = selectStr + "MESSAGES.SENDER_REF GONDEREN_REFERANSI, ";
		selectStr = selectStr + "MBR_USERS.MBR_USERCODE KULLANICI_KODU ";
		selectStr = selectStr + "FROM ";
		selectStr = selectStr + "ISINS ISIN, ";
		selectStr = selectStr + "ISINS_MICS IM,  ";
		selectStr = selectStr + "MICS MIC,  ";
		selectStr = selectStr + "SUB_ACCOUNTS FROM_SUB,  ";
		selectStr = selectStr + "SUB_ACCOUNTS TO_SUB,  ";
		selectStr = selectStr + "MEMBERS FROM_MEMBER,  ";
		selectStr = selectStr + "MEMBERS TO_MEMBER,  ";
		selectStr = selectStr + "MESSAGES MESSAGES,  ";
		selectStr = selectStr + "INST_CODES IC,  ";
		selectStr = selectStr + "INSTRUCTIONS INST, ";
		selectStr = selectStr + "ACCS_IN_MBRS FROM_AIM, ";
		selectStr = selectStr + "ACCS_IN_MBRS TO_AIM, ";
		selectStr = selectStr + "SEC_ADDITIONAL_DEFS SAD, ";
		selectStr = selectStr + "MBR_USERS ";
		selectStr = selectStr + "WHERE  ";
		selectStr = selectStr + "IM.ISIN_OID=ISIN.OBJID  AND ";
		selectStr = selectStr + "IM.MIC_OID=MIC.OBJID  AND ";
		selectStr = selectStr + "INST.FROM_MBR_ID_OID=FROM_MEMBER.OBJID  AND ";
		selectStr = selectStr + "INST.TO_MBR_ID_OID=TO_MEMBER.OBJID  AND ";
		selectStr = selectStr + "INST.TO_SUB_ACC_CODE_OID=TO_SUB.OBJID  AND  ";
		selectStr = selectStr + "INST.FROM_SUB_ACC_CODE_OID=FROM_SUB.OBJID  AND  ";
		selectStr = selectStr + "INST.ISIN_MIC_OID=IM.OBJID  AND ";
		selectStr = selectStr + "INST.MSG_ID_OID=MESSAGES.OBJID  AND ";
		selectStr = selectStr + "INST.INST_CODE_OID = IC.OBJID  AND ";
		selectStr = selectStr + "FROM_AIM.CSD_ACC_ID_OID = INST.FROM_CSD_ACC_ID_OID AND ";
		selectStr = selectStr + "TO_AIM.CSD_ACC_ID_OID = INST.TO_CSD_ACC_ID_OID AND ";
		selectStr = selectStr + "TO_AIM.MBR_ID_OID = TO_MEMBER.OBJID AND ";
		selectStr = selectStr + "FROM_AIM.MBR_ID_OID = FROM_MEMBER.OBJID AND ";
		selectStr = selectStr + "INST.ADD_DEF_CODE_OID = SAD.OBJID AND ";
		selectStr = selectStr + "(MESSAGES.SDR_USERCODE_OID=MBR_USERS.OBJID) ";

		String VALOR_TARIHI1 = bagIn.get("VALOR_TARIHI1").toString();
		String VALOR_TARIHI2 = bagIn.get("VALOR_TARIHI2").toString();
		if (!(VALOR_TARIHI1.equals("") || VALOR_TARIHI2.equals(""))) {
			selectStr = selectStr + " AND INST.VL_START_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index++, "-1", VALOR_TARIHI1);
			sqlSp.put("PARAMS", index++, "-1", VALOR_TARIHI2);
		}

		String GONDEREN_REFERANSI = bagIn.get("GONDEREN_REFERANSI").toString();
		if (!GONDEREN_REFERANSI.equals("")) {
			selectStr = selectStr + "AND MESSAGES.SENDER_REF=? ";
			sqlSp.put("PARAMS", index, "-1", GONDEREN_REFERANSI);
			index++;
		}

		String GONDEREN_KURUM = bagIn.get("GONDEREN_KURUM").toString();
		if (!GONDEREN_KURUM.equals("")) {
			selectStr = selectStr + " AND FROM_MEMBER.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", GONDEREN_KURUM);
			index++;
		}

		String ALAN_KURUM = bagIn.get("ALAN_KURUM").toString();
		if (!ALAN_KURUM.equals("")) {
			selectStr = selectStr + " AND TO_MEMBER.MBR_ID=? ";
			sqlSp.put("PARAMS", index, "-1", ALAN_KURUM);
			index++;
		}

		String TALIMAT_KODU = bagIn.get("TALIMAT_KODU").toString();
		if (!TALIMAT_KODU.equals("")) {
			selectStr = selectStr + " AND IC.INST_CODE=? ";
			sqlSp.put("PARAMS", index, "-1", TALIMAT_KODU);
			index++;
		}

		String TALIMAT_DURUMU = bagIn.get("TALIMAT_DURUMU").toString();
		if (!TALIMAT_DURUMU.equals("")) {
			selectStr = selectStr + " AND INST.INST_STAT=? ";
			sqlSp.put("PARAMS", index, "-1", TALIMAT_DURUMU);
			index++;
		}

		String KULLANICI_KODU = bagIn.get("KULLANICI_KODU").toString();
		if (!KULLANICI_KODU.equals("")) {
			selectStr = selectStr + " AND MBR_USERS.MBR_USERCODE=? ";
			sqlSp.put("PARAMS", index, "-1", KULLANICI_KODU);
			index++;
		}

		sqlSp.put("SQL_STR", selectStr);
		return sqlSp;

	}
}
