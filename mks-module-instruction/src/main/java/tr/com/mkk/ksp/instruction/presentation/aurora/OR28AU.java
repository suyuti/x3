/*
 * Created on 19.Ara.2005
 *
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INSTRUCTION_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;

/**
 * @author abaser Creation Date: 19.Ara.2005 / 13:52:37
 */
public class OR28AU extends AuroraScreenUI {

	private static final String MSG_CHOOSE_RECORD = "İşlem yapabilmek için lütfen kayıt seçiniz.";
	
	/**
	 * Ekran Üzerinden Güncelle İşlevini Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INST_OR28_SAVE)
	public static CSBag save(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			SP message = createMessage(inBag, KSPConstants.ORTAK_ISLEMLER, InstructionConstants.INST_CHANGE_INSTRUCTION_PRIORITY);

			int size = inBag.getSize(PARAM_KEY_INSTRUCTION_TABLE);
			boolean isRowSelected = false;

			SP inSp = new SP(message);
			for (int i = 0; i < size; i++) {
				if (inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 0).toString().equals("1")) {
					isRowSelected = true;
					inSp.setServiceName(MksServiceEnum.INSTRUCTION_CHANGE_PRIORITY);
					inSp.put(PARAM_KEY_MKK_INST_ID      , inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 18).toString());
					inSp.put(PARAM_KEY_MKK_INST_SEQ_NO  , inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 19).toString());
					inSp.put(PARAM_KEY_MKK_INST_PRIORITY, inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 13).toString());
					ServiceExecuter.execute(inSp);
				}
			}

			if (!isRowSelected)
				ExceptionHandler.throwCSException(MSG_CHOOSE_RECORD);
			else
				createSuccessScreenMessage(outBag, message.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}// end of method save

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INST_OR28_SAVESTATE)
	public static CSBag saveState(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		try {
			SP message = createMessage(inBag, KSPConstants.ORTAK_ISLEMLER, InstructionConstants.OR28_CHANGE_INSTRUCTION_STATE);

			int size = inBag.getSize(PARAM_KEY_INSTRUCTION_TABLE);
			boolean isRowSelected = false;
			
			SP inSp = new SP(message);
			for (int i = 0; i < size; i++) {
				if (inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 0).toString().equals("1")) {
					isRowSelected = true;
					inSp.setServiceName(MksServiceEnum.INSTRUCTION_CHANGE_STATE);
					inSp.put(PARAM_KEY_MKK_INST_SEQ_NO, inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 19).toString());
					inSp.put(PARAM_KEY_MKK_INST_ID    , inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 18).toString());
					inSp.put(PARAM_KEY_MKK_INST_STATUE, inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 4).toString());
					ServiceExecuter.execute(inSp);
				}
			}

			if (!isRowSelected)
				ExceptionHandler.throwCSException(MSG_CHOOSE_RECORD);
			else
				createSuccessScreenMessage(outBag, message.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}// end of method saveState

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INST_OR28_UPDATE_PIECED_STATE)
	public static CSBag updatePiecedState(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP message = createMessage(inBag, KSPConstants.ORTAK_ISLEMLER, InstructionConstants.OR28_CHANGE_INSTRUCTION_PIECED_STATE);

			int size = inBag.getSize(PARAM_KEY_INSTRUCTION_TABLE);
			boolean isRowSelected = false;

			SP inSp = new SP(message);
			for (int i = 0; i < size; i++) {
				if (inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 0).toString().equals("1")) {
					isRowSelected = true;
					inSp.setServiceName(MksServiceEnum.INSTRUCTION_CHANGE_PIECED_STATE);
					inSp.put(PARAM_KEY_MKK_INST_OID         , inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 20).toString());
					inSp.put(PARAM_KEY_MKK_INST_PIECED_STATE, inBag.get(PARAM_KEY_INSTRUCTION_TABLE, i, 21).toString());
					ServiceExecuter.executeInNewTx(inSp);
				}
			}

			if (!isRowSelected)
				ExceptionHandler.throwCSException(MSG_CHOOSE_RECORD);
			else
				createSuccessScreenMessage(outBag, message.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INST_OR28_GET_INSTRUCTIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INST_OR28_GET_INSTRUCTIONS)
	public static CSBag getInstructions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		/* Zorunlu alanlar */
		String sdrMember   = inBag.get("SDR_MEMBER").toString();
		String sdrAccNo    = inBag.get("SDR_ACCOUNT").toString();
		String sdrSubAccNo = inBag.get("SDR_SUB_ACCOUNT").toString();

		String rcvMember   = inBag.get("RCV_MEMBER").toString();
		String rcvAccNo    = inBag.get("RCV_ACCOUNT").toString();
		String rcvSubAccNo = inBag.get("RCV_SUB_ACCOUNT").toString();

		/* Zorunlu alanlar */
		String isin        = inBag.get("ISIN").toString();
		String mic         = inBag.get("MIC").toString();
		String ekTanim     = inBag.get("ADD_DEF_CODE").toString();
		String instCode    = inBag.get("INST_CODE").toString();
		String priority    = inBag.get("PRIORITY").toString();
		String tarih       = inBag.get("TARIH").toString();
		
		if((StringUtils.isBlank(sdrMember) || StringUtils.isBlank(sdrAccNo) || StringUtils.isBlank(instCode))
				&& (StringUtils.isBlank(sdrMember) || StringUtils.isBlank(isin)))
			ExceptionHandler.throwCSException("\"Gönderen Üye ve ISIN\" ya da \"Gönderen Üye, Hesap ve Talimat Kodu\" alanları girilmesi zorunludur.");  

		try {
			SP sqlSp = new SP();
			int index = 0;
			StringBuilder str = new StringBuilder("");

			str.append(" SELECT * FROM (                                                  ");
			str.append("  SELECT                                                          ");
			str.append("         msg.message_id,                                          ");
			str.append("         ins.msg_seq_no,                                          ");
			str.append("         ins_cds.inst_code,                                       ");
			str.append("         ins.INST_STAT,                                           ");
			str.append("         mics.mic,                                                ");
			str.append("         isins.isin,                                              ");
			str.append("         sad.add_def_code,                                        ");
			str.append("         mbr2.mbr_id,                                             ");
			str.append("         aim2.mbr_acc_no,                                         ");
			str.append("         sub_acc2.sub_acc_code,                                   ");
			str.append("         ins.AMOUNT,                                              ");
			str.append("         ins.REMAINDER,                                           ");
			str.append("         ins.PRIORITY,                                            ");
			str.append("         TO_CHAR (ins.VL_START_DATE, 'YYYYMMDD') VL_START_DATE,   ");
			str.append("         ins.VL_START_TIME,                                       ");
			str.append("         TO_CHAR (ins.VL_END_DATE, 'YYYYMMDD') VL_END_DATE,       ");
			str.append("         ins.VL_END_TIME,                                         ");
			str.append("         ins.inst_id,                                             ");
			str.append("         ins.inst_seq_no,                                         ");
			str.append("         ins.objid,                                               ");
			str.append("         nvl(pieced, 'N')                                         ");
			str.append("    FROM instructions       ins,                                  ");
			str.append("         inst_codes         ins_cds,                              ");
			str.append("         accs_in_mbrs       aim1,                                 ");
			str.append("         members            mbr1,                                 ");
			str.append("         sub_accounts       sub_acc1,                             ");
			str.append("         messages           msg,                                  ");
			str.append("         isins_mics,                                              ");
			str.append("         isins,                                                   ");
			str.append("         mics,                                                    ");
			str.append("         accs_in_mbrs       aim2,                                 ");
			str.append("         members            mbr2,                                 ");
			str.append("         sub_accounts       sub_acc2,                             ");
			str.append("         sec_additional_defs sad                                  ");
			str.append("   WHERE     (ins.record_status = 'A')                            ");
			str.append("         AND (ins.msg_id_oid = msg.objid)                         ");
			str.append("         AND (ins.inst_code_oid = ins_cds.objid)                  ");
			str.append("         AND (isins_mics.objid = ins.isin_mic_oid)                ");
			str.append("         AND (isins.objid = isins_mics.isin_oid)                  ");
			str.append("         AND (mics.objid = isins_mics.mic_oid)                    ");
			str.append("         AND (sad.objid = ins.add_def_code_oid)                   ");
			str.append("         AND (ins.from_sub_acc_code_oid = sub_acc1.objid(+))      ");
			str.append("         AND (ins.from_csd_acc_id_oid = aim1.csd_acc_id_oid(+))   ");
			str.append("         AND (ins.from_mbr_id_oid = aim1.mbr_id_oid(+))           ");
			str.append("         AND (aim1.mbr_id_oid = mbr1.objid(+))                    ");
			str.append("         AND (aim2.mbr_id_oid = mbr2.objid(+))                    ");
			str.append("         AND (ins.to_sub_acc_code_oid = sub_acc2.objid(+))        ");
			str.append("         AND (ins.to_csd_acc_id_oid = aim2.csd_acc_id_oid(+))     ");
			str.append("         AND (ins.to_mbr_id_oid = aim2.mbr_id_oid(+))             ");
			str.append("         AND ins_cds.INST_CODE = 'FOPTR'                          ");
			str.append("         AND ins.INST_STAT IN ('BB', 'BK', 'GO', 'BH', 'TB','AN' )");

			if (!StringUtils.isEmpty(sdrMember)) {
				str.append("AND mbr1.MBR_ID = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", sdrMember);
			}

			if (!StringUtils.isEmpty(sdrAccNo)) {
				str.append("AND aim1.MBR_ACC_NO = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", sdrAccNo);
			}
			if (!StringUtils.isEmpty(sdrSubAccNo)) {
				str.append("AND sub_acc1.SUB_ACC_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", sdrSubAccNo);
			}

			if (!StringUtils.isEmpty(rcvMember)) {
				str.append("AND mbr2.MBR_ID = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", rcvMember);
			}
			if (!StringUtils.isEmpty(rcvAccNo)) {
				str.append("AND aim2.MBR_ACC_NO = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", rcvAccNo);
			}
			if (!StringUtils.isEmpty(rcvSubAccNo)) {
				str.append("AND sub_acc2.SUB_ACC_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", rcvSubAccNo);
			}
			if (!StringUtils.isEmpty(mic)) {
				str.append("AND mics.MIC = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", mic);
			}
			if (!StringUtils.isEmpty(isin)) {
				str.append("AND isins.ISIN = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", isin);
			}

			if (!StringUtils.isEmpty(ekTanim)) {
				str.append("AND sad.ADD_DEF_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", ekTanim);
			}
			if (!StringUtils.isEmpty(instCode)) {
				str.append("AND ins_cds.INST_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", instCode);
			}
			if (!StringUtils.isEmpty(priority)) {
				str.append("AND ins.PRIORITY = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", priority);
			}
			str.append("         UNION ALL                                              ");
			str.append("           SELECT                                               ");
			str.append("         msg.message_id,                                        ");
			str.append("         ins.msg_seq_no,                                        ");
			str.append("         ins_cds.inst_code,                                     ");
			str.append("         ins.INST_STAT,                                         ");
			str.append("         mics.mic,                                              ");
			str.append("         isins.isin,                                            ");
			str.append("         sad.add_def_code,                                      ");
			str.append("         mbr2.mbr_id,                                           ");
			str.append("         aim2.mbr_acc_no,                                       ");
			str.append("         sub_acc2.sub_acc_code,                                 ");
			str.append("         ins.AMOUNT,                                            ");
			str.append("         ins.REMAINDER,                                         ");
			str.append("         ins.PRIORITY,                                          ");
			str.append("         TO_CHAR (ins.VL_START_DATE, 'YYYYMMDD'),               ");
			str.append("         ins.VL_START_TIME,                                     ");
			str.append("         TO_CHAR (ins.VL_END_DATE, 'YYYYMMDD'),                 ");
			str.append("         ins.VL_END_TIME,                                       ");
			str.append("         ins.inst_id,                                           ");
			str.append("         ins.inst_seq_no,                                       ");
			str.append("         ins.objid,                                             ");
			str.append("         nvl(pieced, 'N')                                       ");
			str.append("    FROM instructions       ins,                                ");
			str.append("         inst_codes         ins_cds,                            ");
			str.append("         accs_in_mbrs       aim1,                               ");
			str.append("         members            mbr1,                               ");
			str.append("         sub_accounts       sub_acc1,                           ");
			str.append("         messages           msg,                                ");
			str.append("         isins_mics,                                            ");
			str.append("         isins,                                                 ");
			str.append("         mics,                                                  ");
			str.append("         accs_in_mbrs       aim2,                               ");
			str.append("         members            mbr2,                               ");
			str.append("         sub_accounts       sub_acc2,                           ");
			str.append("         sec_additional_defs sad                                ");
			str.append("   WHERE     (ins.record_status = 'A')                          ");
			str.append("         AND (ins.msg_id_oid = msg.objid)                       ");
			str.append("         AND (ins.inst_code_oid = ins_cds.objid)                ");
			str.append("         AND (isins_mics.objid = ins.isin_mic_oid)              ");
			str.append("         AND (isins.objid = isins_mics.isin_oid)                ");
			str.append("         AND (mics.objid = isins_mics.mic_oid)                  ");
			str.append("         AND (sad.objid = ins.add_def_code_oid)                 ");
			str.append("         AND (ins.from_sub_acc_code_oid = sub_acc1.objid(+))    ");
			str.append("         AND (ins.from_csd_acc_id_oid = aim1.csd_acc_id_oid(+)) ");
			str.append("         AND (ins.from_mbr_id_oid = aim1.mbr_id_oid(+))         ");
			str.append("         AND (aim1.mbr_id_oid = mbr1.objid(+))                  ");
			str.append("         AND (aim2.mbr_id_oid = mbr2.objid(+))                  ");
			str.append("         AND (ins.to_sub_acc_code_oid = sub_acc2.objid(+))      ");
			str.append("         AND (ins.to_csd_acc_id_oid = aim2.csd_acc_id_oid(+))   ");
			str.append("         AND (ins.to_mbr_id_oid = aim2.mbr_id_oid(+))           ");
			str.append("         AND ins_cds.INST_CODE != 'FOPTR'                       ");
			if (!StringUtils.isEmpty(tarih)) {
				str.append("     AND ins.VL_END_DATE = TO_DATE(?,'yyyymmdd')");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", tarih);
			}
			str.append("AND ins.INST_STAT IN ('BB', 'BK', 'GO', 'BH', 'TB', 'AN' ) ");

			if (!StringUtils.isEmpty(sdrMember)) {
				str.append("AND mbr1.MBR_ID = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", sdrMember);
			}

			if (!StringUtils.isEmpty(sdrAccNo)) {
				str.append("AND aim1.MBR_ACC_NO = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", sdrAccNo);
			}
			if (!StringUtils.isEmpty(sdrSubAccNo)) {
				str.append("AND sub_acc1.SUB_ACC_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", sdrSubAccNo);
			}

			if (!StringUtils.isEmpty(rcvMember)) {
				str.append("AND mbr2.MBR_ID = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", rcvMember);
			}
			if (!StringUtils.isEmpty(rcvAccNo)) {
				str.append("AND aim2.MBR_ACC_NO = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", rcvAccNo);
			}
			if (!StringUtils.isEmpty(rcvSubAccNo)) {
				str.append("AND sub_acc2.SUB_ACC_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", rcvSubAccNo);
			}
			if (!StringUtils.isEmpty(mic)) {
				str.append("AND mics.MIC = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", mic);
			}
			if (!StringUtils.isEmpty(isin)) {
				str.append("AND isins.ISIN = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", isin);
			}
			if (!StringUtils.isEmpty(ekTanim)) {
				str.append("AND sad.ADD_DEF_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", ekTanim);
			}
			if (!StringUtils.isEmpty(instCode)) {
				str.append("AND ins_cds.INST_CODE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", instCode);
			}
			if (!StringUtils.isEmpty(priority)) {
				str.append("AND ins.PRIORITY = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", priority);
			}
			str.append(" )                      ");
			str.append("ORDER BY mic,           ");
			str.append("         isin,          ");
			str.append("         add_def_code,  ");
			str.append("         PRIORITY,      ");
			str.append("         inst_code,     ");
			str.append("         INST_STAT,     ");
			str.append("         VL_START_DATE, ");
			str.append("         VL_START_TIME, ");
			str.append("         AMOUNT,        ");
			str.append("         inst_id,       ");
			str.append("         inst_seq_no    ");
			sqlSp.put("SQL_STR", str.toString());
			
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSp);
			String generalParam = CacheUtil.getGeneralParamValue(InstructionConstants.OR28_QUERY_MAX_LIMIT, InstructionConstants.OR28_QUERY_MAX_RESULT_NUMBER);
			pstmt.setMaxRows(Integer.parseInt(generalParam)); 		
			
			result = pstmt.executeQuery();
						
			int j = 0;
			while (result.next()) {
				outBag.put(PARAM_KEY_TABLE, j, KSPConstants.MESSAGE_PARAM_MESSAGE_ID, result.getString(1));
				outBag.put(PARAM_KEY_TABLE, j, "MESSAGE_SEQ_NO", result.getString(2));
				outBag.put(PARAM_KEY_TABLE, j, "INST_CODE", result.getString(3));
				outBag.put(PARAM_KEY_TABLE, j, "INST_STAT", result.getString(4));
				outBag.put(PARAM_KEY_TABLE, j, "MIC", result.getString(5));
				outBag.put(PARAM_KEY_TABLE, j, "ISIN", result.getString(6));
				outBag.put(PARAM_KEY_TABLE, j, "ADD_DEF_CODE", result.getString(7));
				outBag.put(PARAM_KEY_TABLE, j, "RCV_MEMBER", result.getString(8));
				outBag.put(PARAM_KEY_TABLE, j, "RCV_ACCOUNT", result.getString(9));
				outBag.put(PARAM_KEY_TABLE, j, "RCV_SUB_ACCOUNT", result.getString(10));
				outBag.put(PARAM_KEY_TABLE, j, "INST_AMOUNT", result.getString(11));
				outBag.put(PARAM_KEY_TABLE, j, "REMAINDER", result.getString(12));
				outBag.put(PARAM_KEY_TABLE, j, "PRIORITY", result.getString(13));
				outBag.put(PARAM_KEY_TABLE, j, "START_DATE", result.getString(14));
				outBag.put(PARAM_KEY_TABLE, j, "START_TIME", result.getString(15));
				outBag.put(PARAM_KEY_TABLE, j, "END_DATE", result.getString(16));
				outBag.put(PARAM_KEY_TABLE, j, "END_TIME", result.getString(17));
				outBag.put(PARAM_KEY_TABLE, j, "INST_ID", result.getString(18));
				outBag.put(PARAM_KEY_TABLE, j, "INST_SEQ_NO", result.getString(19));
				outBag.put(PARAM_KEY_TABLE, j, "INST_OID", result.getString(20));
				outBag.put(PARAM_KEY_TABLE, j, "IS_PIECED", result.getString(21));
				j++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return outBag;
	}
}