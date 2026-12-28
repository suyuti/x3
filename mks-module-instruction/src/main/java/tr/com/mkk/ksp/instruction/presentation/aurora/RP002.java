/*
 * Created on 29.Tem.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP002 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		String selectStr = "";
		SP sqlSp = new SP();
		int index = 0;

		selectStr = selectStr + "SELECT ";
		selectStr = selectStr + "MESSAGES.MESSAGE_ID MESAJ_ID, ";
		selectStr = selectStr + "MSG.MSG_TYPE MESAJ_KODU, ";
		selectStr = selectStr + "TO_CHAR(MESSAGES.PREPARATION_DATE, 'DD/MM/YYYY') MESAJ_HAZIRLANMA_TARIHI, ";
		selectStr = selectStr + "MESSAGES.SENDER_REF GONDEREN_REFERANSI, ";
		selectStr = selectStr + "MSGF.FUNC_DESC MESAJ_ISLEVI, ";
		selectStr = selectStr + "TO_CHAR(MESSAGES.RECEIVED_DATE, 'DD/MM/YYYY') ALIS_ZAMANI, ";
		selectStr = selectStr + "MESSAGES.MSG_CHANNEL MESAJ_KANALI, ";
		selectStr = selectStr + "MBR.MBR_USERCODE GONDEREN_KULLANICI_KODU, ";
		selectStr = selectStr + "MEMBERS.MBR_ID GONDEREN_UYE, ";
		selectStr = selectStr + "MESSAGES.VERSION MESAJIN_VERSIYONU ";
		selectStr = selectStr + "FROM ";
		selectStr = selectStr + "MESSAGES MESSAGES, ";
		selectStr = selectStr + "MBR_USERS MBR, ";
		selectStr = selectStr + "MEMBERS MEMBERS, ";
		selectStr = selectStr + "MSG_TYPES MSG, ";
		selectStr = selectStr + "MSG_FUNCTIONS MSGF ";
		selectStr = selectStr + "WHERE ";

		selectStr = selectStr + "MESSAGES.SDR_USERCODE_OID=MBR.OBJID ";
		selectStr = selectStr + "AND MESSAGES.MSG_TYPE_OID=MSG.OBJID ";
		selectStr = selectStr + "AND MESSAGES.SDR_MBR_ID_OID=MEMBERS.OBJID ";
		selectStr = selectStr + "AND MSGF.OBJID=MESSAGES.MSG_FUNCTION_OID ";
		selectStr = selectStr + "AND MESSAGES.RECORD_STATUS ='A' ";

		String msgId = bagIn.get("MESSAGE_ID").toString();
		if (!msgId.equals("")) {
			selectStr = selectStr + "AND MESSAGES.MESSAGE_ID= ? ";
			sqlSp.put("PARAMS", index++, "-1", msgId);
		}

		String senderRef = bagIn.get("SENDER_REF").toString();
		if (!senderRef.equals("")) {
			selectStr = selectStr + "AND MESSAGES.SENDER_REF = ? ";
			sqlSp.put("PARAMS", index++, "-1", senderRef);
		}

		String prepDate = bagIn.get("PREPARATION_DATE").toString();
		if (!prepDate.equals("")) {
			selectStr = selectStr + "AND MESSAGES.RECEIVED_DATE=TO_DATE(?,'YYYYMMDD')";
			sqlSp.put("PARAMS", index++, "-1", prepDate);
		}

		String msgType = bagIn.get("MSG_TYPE_CODE").toString();
		if (!msgType.equals("")) {
			selectStr = selectStr + "AND MSG.MSG_TYPE=? ";
			sqlSp.put("PARAMS", index++, "-1", msgType);
		}
		String msgFunction = bagIn.get("MSG_FUNC_CODE").toString();
		if (!msgFunction.equals("")) {
			selectStr = selectStr + "AND MSGF.MSG_FUNCTION=? ";
			sqlSp.put("PARAMS", index++, "-1", msgFunction);
		}

		String msgChannel = bagIn.get("MSG_CHANNEL").toString();
		if (!msgChannel.equals("")) {
			selectStr = selectStr + "AND MESSAGES.MSG_CHANNEL=? ";
			sqlSp.put("PARAMS", index++, "-1", msgChannel);
		}

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!mbrId.equals("")) {
			selectStr = selectStr + "AND MEMBERS.MBR_ID=? ";
			sqlSp.put("PARAMS", index++, "-1", mbrId);
		}

		selectStr = selectStr + "ORDER BY ";
		selectStr = selectStr + "MESSAGES.MESSAGE_ID,MSG.MSG_TYPE ";

		sqlSp.put("SQL_STR", selectStr);
		return sqlSp;

	}

}
