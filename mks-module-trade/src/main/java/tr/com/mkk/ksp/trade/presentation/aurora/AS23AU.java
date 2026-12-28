
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.trade.AS23;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 * @ex-author kgungor
 *
 */
public class AS23AU extends AuroraScreenUI implements KSPConstants {

	/**
	 * SERVICE : MKK_AS23_GET_RELATED_DATA VT"dan talimat oluşturulacak ilgili bilgiler erkrana döndürlür.
	 * 
	 * @param MBR_ID
	 * @param MIC_CODE
	 * @param ISIN
	 * @param ACC_NO
	 * @param RECEIVER_ACC_NO
	 * @param SETTLEMENT_DATE
	 * @return TABLE_RELATED_DATA
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS23_GET_RELATED_DATA, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_AS23_GET_RELATED_DATA)
 public static CSBag getRelatedData(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Connection connection = null;
		PreparedStatement pStatement = null; // hibernate ilde degil.
		ResultSet rsRelatedData = null;

		try {
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			String sSql = "	SELECT settlement_date, mbr_id, mbr_oid, mbr_acc_no, acc_oid,isin, mic, " +
					"   	   isin_mic_oid, add_def_code, add_def_code_oid, REMAINDER,	" +
					"	       serbbalance, ybsabremainder,	" +
					"	       (CASE	" +
					"	           WHEN   serbbalance >  REMAINDER - ybsabremainder " +
					"	              THEN REMAINDER - ybsabremainder " +
					"	           ELSE serbbalance	" +
					"	        END	" +
					"	       ) AS aktarimmiktari, " + // --SerbestBakiye
					"	       (CASE	" +
					"	           WHEN REMAINDER - ybsabremainder -serbbalance > 0	" +
					"	              THEN REMAINDER - ybsabremainder -serbbalance	" +
					"	           ELSE 0	" +
					"	        END	" +
					"	       ) AS aktarimmiktari2  " + // --Kalan Borc "+
					"	  FROM (SELECT TO_CHAR(instybsac.vl_end_date,'YYYYMMDD') settlement_date, mbr_id, m.objid mbr_oid," +
					"	               aim.mbr_acc_no, aim.csd_acc_id_oid acc_oid, isin isin, mic,im.objid isin_mic_oid, sad.add_def_code,sad.objid add_def_code_oid, REMAINDER,	"
					+
					"	               (SELECT DECODE (SUM (balance),	" +
					"	                               NULL, 0,	" +
					"	                               SUM (balance)	" +
					"	                              )	" +
					"	                  FROM balances balance	" +
					"	                 WHERE balance.is_last = 'E'	" +
					"	                   AND instybsac.from_csd_acc_id_oid = balance.csd_acc_id_oid	" +
					"	                   AND instybsac.isin_mic_oid = balance.isin_mic_oid	" +
					"	                   AND instybsac.add_def_code_oid = balance.add_def_code_oid	" +
					"	                   AND '1' = balance.sub_acc_code_oid) AS serbbalance,	" +
					"	               (SELECT DECODE (SUM (REMAINDER),	" +
					"	                               NULL, 0,	" +
					"	                               SUM (REMAINDER)	" +
					"	                              )	" +
					"	                  FROM instructions instybsab, inst_codes icybsab	" +
					"	                 WHERE instybsab.record_status = 'A'	" +
					"	                   AND icybsab.objid = instybsab.inst_code_oid	" +
					"	                   AND icybsab.inst_code = 'YBSAB'	" +
					"	                   AND instybsab.vl_end_date = instybsac.vl_end_date	" +
					"	                   AND instybsab.from_csd_acc_id_oid =	" +
					"	                                                 instybsac.from_csd_acc_id_oid	" +
					"	                   AND instybsab.isin_mic_oid = instybsac.isin_mic_oid	" +
					"	                   AND instybsab.add_def_code_oid = instybsac.add_def_code_oid	" +
					"	                   AND instybsab.from_mbr_id_oid = instybsac.from_mbr_id_oid	" +
					"	                   AND instybsab.inst_stat IN ('BB', 'BK', 'BH', 'GO'))	" +
					"	                                                            AS ybsabremainder	" +
					"	          FROM instructions instybsac,	" +
					"	               inst_codes icybsac,	" +
					"	               members m,	" +
					"	               isins_mics im,	" +
					"	               isins, mics,	" +
					"	               sec_additional_defs sad,	" +
					"	               accs_in_mbrs aim	" +
					"	         WHERE instybsac.record_status = 'A'	" +
					"	           AND instybsac.inst_stat IN ('BB', 'BK', 'BH', 'GO')	" +
					"	           AND instybsac.inst_code_oid = icybsac.objid	" +
					"	           AND instybsac.isin_mic_oid = im.objid	" +
					"	           AND im.isin_oid = isins.objid	" +
					"	           AND im.mic_oid = mics.objid	" +
					"	           AND instybsac.add_def_code_oid = sad.objid	" +
					"	           AND (    icybsac.inst_code = 'YBSAC'	" +
					"	                AND aim.csd_acc_id_oid = instybsac.from_csd_acc_id_oid	" +
					"	               )	" +
					"	           AND (instybsac.from_mbr_id_oid = m.objid)	" +
					"	           AND aim.mbr_id_oid = m.objid	" +
					"	           AND ROWNUM <= 250	" +
					"	           AND REMAINDER > 0	";
			if (inBag.existsBagKey("SETTLEMENT_DATE") && inBag.get("SETTLEMENT_DATE").toString().length() > 0)
				sSql += "	AND instYBSAC.vl_end_date = TO_DATE(? ,'YYYYMMDD')";
			if (inBag.existsBagKey("MBR_ID") && inBag.get("MBR_ID").toString().length() > 0)
				sSql += "	AND m.mbr_id = ?  ";
			if (inBag.existsBagKey("ISIN") && inBag.get("ISIN").toString().length() > 0)
				sSql += "	AND ISIN = ? ";
			if (inBag.existsBagKey("MIC") && inBag.get("MIC").toString().length() > 0)
				sSql += "	AND MIC = ? ";
			if (inBag.existsBagKey("ACC_NO") && inBag.get("ACC_NO").toString().length() > 0)
				sSql += "	AND mbr_acc_no = ? ";
			sSql += " ) WHERE REMAINDER > ybsabremainder ";

			// BAKIYE DURUMU BELIRLERNIR
			if (inBag.get("BAKIYE_DURUMU").toString().equals("rbBakiyesiYetenler"))
				sSql += " AND REMAINDER <= serbbalance ";
			else if (inBag.get("BAKIYE_DURUMU").toString().equals("rbBakiyesiYetmeyenler"))
				sSql += " AND REMAINDER > serbbalance ";

			pStatement = connection.prepareStatement(sSql);
			int nParamCount = 1;
			if (inBag.existsBagKey("SETTLEMENT_DATE") && inBag.get("SETTLEMENT_DATE").toString().length() > 0) {
				pStatement.setString(nParamCount, inBag.get("SETTLEMENT_DATE").toString());
				nParamCount++;
			}
			if (inBag.existsBagKey("MBR_ID") && inBag.get("MBR_ID").toString().length() > 0) {
				pStatement.setString(nParamCount, inBag.get("MBR_ID").toString());
				nParamCount++;
			}
			if (inBag.existsBagKey("ISIN") && inBag.get("ISIN").toString().length() > 0) {
				pStatement.setString(nParamCount, inBag.get("ISIN").toString());
				nParamCount++;
			}
			if (inBag.existsBagKey("MIC") && inBag.get("MIC").toString().length() > 0) {
				pStatement.setString(nParamCount, inBag.get("MIC").toString());
				nParamCount++;
			}
			if (inBag.existsBagKey("ACC_NO") && inBag.get("ACC_NO").toString().length() > 0) {
				pStatement.setString(nParamCount, inBag.get("ACC_NO").toString());
				nParamCount++;
			}

			rsRelatedData = pStatement.executeQuery();
			int nRowVount = 0;
			while (rsRelatedData.next()) {
				outBag.put("TABLE_RELATED_DATA", nRowVount, "SETTLEMENT_DATE", rsRelatedData.getString("settlement_date"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "MBR_ID", rsRelatedData.getString("mbr_id"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "MBR_OID", rsRelatedData.getString("mbr_oid"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "MBR_ACC_NO", rsRelatedData.getString("mbr_acc_no"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "ACC_OID", rsRelatedData.getString("acc_oid"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "ISIN", rsRelatedData.getString("isin"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "MIC", rsRelatedData.getString("mic"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "ISIN_MIC_OID", rsRelatedData.getString("isin_mic_oid"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "ADD_DEF_CODE", rsRelatedData.getString("add_def_code"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "ADD_DEF_CODE_OID", rsRelatedData.getString("add_def_code_oid"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "REMAINDER", rsRelatedData.getString("REMAINDER"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "SERBBALANCE", rsRelatedData.getString("serbbalance"));
				outBag.put("TABLE_RELATED_DATA", nRowVount, "YBSABREMAINDER", rsRelatedData.getString("ybsabremainder"));

				// ANLIK DURUMU BELIRLERNIR
				if (inBag.get("AKTARIM_DURUMU").toString().equals("rbBakiyeKadarDurumu")) {
					outBag.put("TABLE_RELATED_DATA", nRowVount, "AKTARIMMIKTARI", rsRelatedData.getString("serbbalance"));
					outBag.put("TABLE_RELATED_DATA", nRowVount, "ASILAKTARIMMIKTARI", rsRelatedData.getString("aktarimmiktari"));
				}
				else {
					outBag.put("TABLE_RELATED_DATA", nRowVount, "AKTARIMMIKTARI", rsRelatedData.getString("REMAINDER"));
					outBag.put("TABLE_RELATED_DATA", nRowVount, "ASILAKTARIMMIKTARI", rsRelatedData.getString("aktarimmiktari2"));
				}

				outBag.put("TABLE_RELATED_DATA", nRowVount, "PRIORITY", "50");
				outBag.put("TABLE_RELATED_DATA", nRowVount, "INST_STAT", KSPConstants.ILK_GIRIS);
				nRowVount++;

			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.close(rsRelatedData);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		} // finally
		return outBag;

	}// getMbrSettlementConfirm

	/**
	 * SERVICE : MKK_AS23_CREATE_INSSTRUCTIONS İlgili kayida ilişkin Talimatlar Oluşturulur.
	 * 
	 * @param OBJID
	 * @param FLAG
	 * @return OBJID, FLAG
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS23_CREATE_INSSTRUCTIONS)
 public static CSBag createInstForAS23(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP message = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.AS23_PURPOSE_TRADE_BLOCKAGE_MANAGEMENT);
			SP spParam = TradeUtil.call_PARAMETER_GET_TRADE_TRANS_PARAM(KSPConstants.SETTLEMENT_TYPE_NET);
			String startTime = spParam.getAsString("TAKAS_BORCKPT_START_TIME");// genel
																				// parametrelerden
																				// borç
																				// kapatma
																				// başlangıç
																				// saati
																				// alınır.
			String endTime = spParam.getAsString("TAKAS_BORCKPT_END_TIME");// genel
																			// parametrelerden
																			// borç
																			// kapatma
																			// son
																			// saati
																			// alınır.

			String fromSubAccOid = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
			String toSubAccOid = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(KSPConstants.TAV).getAsString("subAccOid");
			String instCodeOID = TradeUtil.findInstructionCodeOid(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_TALIMATI);

			SP spAS23CreateInstruction = new SP();
			spAS23CreateInstruction.put("MKK_INST_SEQ_NO", "1");
			spAS23CreateInstruction.put("MKK_INST_CODE_OID", instCodeOID);
			spAS23CreateInstruction.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
			spAS23CreateInstruction.put("MKK_INST_TO_SUB_OID", toSubAccOid);
			spAS23CreateInstruction.put("MKK_INST_CSD_PRIORITY", new BigDecimal(1));
			spAS23CreateInstruction.put("MKK_INST_MSG_SEQ_NO", new BigDecimal("0"));
			spAS23CreateInstruction.put("MKK_INST_MSG_ID_OID", message.getAsString("MESSAGE_OID"));
			spAS23CreateInstruction.put("MKK_START_TIME", startTime);
			spAS23CreateInstruction.put("MKK_END_TIME", endTime);

			for (int nRowCount = 0; nRowCount < inBag.getSize("TABLE_RELATED_DATA"); nRowCount++) {
				if (inBag.get("TABLE_RELATED_DATA", nRowCount, "SELECT").toString().equals("1")) {
					spAS23CreateInstruction.put("MKK_INST_ID", TradeUtil.getTalimatID());
					spAS23CreateInstruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
					spAS23CreateInstruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
					spAS23CreateInstruction.put("MKK_INST_AMOUNT", inBag.get("TABLE_RELATED_DATA", nRowCount, "AKTARIMMIKTARI").toString());
					spAS23CreateInstruction.put("MKK_INST_REMAINDER", inBag.get("TABLE_RELATED_DATA", nRowCount, "AKTARIMMIKTARI").toString());
					spAS23CreateInstruction.put("MKK_INST_STATUS", inBag.get("TABLE_RELATED_DATA", nRowCount, "INST_STAT").toString());
					String pieced = HAYIR;
					if (inBag.get("TABLE_RELATED_DATA", nRowCount, "INST_STAT").toString().equals(KSPConstants.ILK_GIRIS))
						pieced = EVET;
					spAS23CreateInstruction.put("MKK_INST_PIECED", pieced);
					spAS23CreateInstruction.put("MKK_INST_PRIORITY",
							new BigDecimal(inBag.get("TABLE_RELATED_DATA", nRowCount, "PRIORITY").toString()));
					spAS23CreateInstruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
					spAS23CreateInstruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
					spAS23CreateInstruction.put("MKK_INST_ADD_DEF_CODE_OID",
							inBag.get("TABLE_RELATED_DATA", nRowCount, "ADD_DEF_CODE_OID").toString());
					spAS23CreateInstruction.put("MKK_INST_ISINMIC_OID", inBag.get("TABLE_RELATED_DATA", nRowCount, "ISIN_MIC_OID").toString());
					spAS23CreateInstruction.put("MKK_INST_FROM_MEMBER_OID", inBag.get("TABLE_RELATED_DATA", nRowCount, "MBR_OID").toString());
					spAS23CreateInstruction.put("MKK_INST_TO_MEMBER_OID", inBag.get("TABLE_RELATED_DATA", nRowCount, "MBR_OID").toString());
					spAS23CreateInstruction.put("MKK_INST_FROM_ACC_OID", inBag.get("TABLE_RELATED_DATA", nRowCount, "ACC_OID").toString());
					spAS23CreateInstruction.put("MKK_INST_TO_ACC_OID", inBag.get("TABLE_RELATED_DATA", nRowCount, "ACC_OID").toString());
					try {
						AS23.createInstForAS23(spAS23CreateInstruction);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
				} // if selected
			} // End of for
			createScreenMessage(outBag, "Mesajınız " + message.getAsString("MESSAGE_ID") + " Referans Numarası ile Onaylanmıştır.");
		} // end of try
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}// approveMbrSettlementConfirm
}// class AS30AU
