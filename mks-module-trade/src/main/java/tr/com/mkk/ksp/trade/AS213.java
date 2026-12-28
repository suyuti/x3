package tr.com.mkk.ksp.trade;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author merden
 *
 */

@Component(name = MksComponent.Trade)
public class AS213 implements KSPConstants {
	/**
	 * Service Name = "AS213_AS_BATCH_CVS_REPORT" Nasdaq mesajları için AS13 ve AS43 sürecinin benzeri csv dosyası oluşturup FTPye aktaran süreçtir.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS213_AS_BATCH_CVS_REPORT)
	public SP process_TRADE_BATCH(SP spin) throws KSPException {
		SP spOut = new SP();
		String settlement_type = spin.getAsString("SETTLEMENT_TYPE");
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		Date date = new MKKDateTime(true).getTime();
		String fileNameBefore = "";
		String objidList = "";
		String msgIdOid = "";
		String fileName = "";
		int orderSum = 0;
		try {

			String rcvDate = spin.getAsStringNotFound("DATE");
			if (!rcvDate.equals("")) {
				date = new MKKDateTime(rcvDate).getTime();
			}
			String distinctAS13 = CacheUtil.getGeneralParamByKeyCode(TradeConstants.AS13_DISTINCT_QUERY, "").getKeyValue();
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append(" select msgIdOid,fileName from ( ");
			sqlStr.append(" Select " + distinctAS13);
			sqlStr.append(" 	DISTINCT asMessages.objid msgIdOid,	 ");
			sqlStr.append(" 	               nvl(nm.file_name , asMessages.message_id || '_' || mf.msg_Function || '.CSV') fileName	 ");
			sqlStr.append(" 	  FROM Messages asMessages,	 msg_functions mf, ");
			sqlStr.append(" 	       message_details msgDetail,	 ");
			sqlStr.append(" 	       Bistech_Messages nm	 ");
			sqlStr.append(" 	 WHERE     asMessages.record_status = 'A'	 ");
			sqlStr.append(" 	       AND msgDetail.record_status(+) = 'A'	 ");
			sqlStr.append(" 	       AND nm.record_status = 'A'	 ");
			sqlStr.append(" 	       AND mf.record_status = 'A'	 ");
			sqlStr.append(" 	       AND (    asMessages.objid = msgDetail.msg_id_oid(+)	 ");
			sqlStr.append(" 	            AND asMessages.received_Date = to_date (?,'yyyyMMdd') )	 ");
			sqlStr.append(" 	       AND mf.objid = asMessages.msg_Function_Oid	 ");
			sqlStr.append(" 	       AND  asMessages.sender_ref = nm.sender_ref 	 ");
			sqlStr.append(" AND (mf.msg_function = ? OR mf.msg_function = ?) ) GROUP BY msgIdOid, fileName  ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr.toString());

			int index = 1;
			pstmt.setString(index++, new MKKDateTime(date).toDateString());

			if (StringUtils.equals(settlement_type, KSPConstants.SETTLEMENT_TYPE_NET)) {
				pstmt.setString(index++, TradeConstants.PURPOSE_SEND_SETTL_INFO_CSV);
				pstmt.setString(index++, TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV);
			}
			else if (StringUtils.equals(settlement_type, KSPConstants.SETTLEMENT_TYPE_BRUT)) {
				pstmt.setString(index++, TradeConstants.PURPOSE_SEND_SETTL_INFO_CSV_BRUT);
				pstmt.setString(index++, TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT);
			}
			else if (StringUtils.equals(settlement_type, KSPConstants.SETTLEMENT_TYPE_REPO)) {
				pstmt.setString(index++, TradeConstants.HTR110_PURPOSE_CREATE_CSV_REPO);
				pstmt.setString(index++, TradeConstants.HTR110_PURPOSE_CORRECT_CSV_REPO);
			}
			result = pstmt.executeQuery();
			if (result.next()) {
				String zipFileName = TradeConstants.AS213_ZIP_FILENAME + new MKKDateTime(date).toString() + TradeConstants.AS213_ZIP_EXTENSION;
				boolean hasError = false;
				String errorCode = "";
				do {
					orderSum++;
					msgIdOid = result.getString("msgIdOid");
					fileName = result.getString("fileName");
					if (StringUtils.equals(fileNameBefore, fileName)) {
						objidList += ",'" + msgIdOid + "'";
						continue;
					}
					else {
						if (StringUtils.isNotEmpty(fileNameBefore)) {
							createZipFile(objidList, settlement_type, fileNameBefore, conn, zipFileName, date);
							objidList = "'" + msgIdOid + "'";
							fileNameBefore = fileName;
						}
						else {
							fileNameBefore = fileName;
							objidList = "'" + msgIdOid + "'";
						}
					}
				}
				while (result.next()); // Her bir AS mesajı için bildirim CSV"si hazırlandı
				createZipFile(objidList, settlement_type, fileName, conn, zipFileName, date);
				if (hasError) {
					spOut.put("RUN_DESC", errorCode + ":" + new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc());
					TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(errorCode, spin);
				}
				else
					TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spin);
			}
			else {
				spOut.put("RUN_DESC", "Kayıt bulunamadı.");
				TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spin);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			spOut.put("RUN_DESC", new KSPException(e).getCode() + " - " + new KSPException(e).getMessage());
			TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(new KSPException(e).getCode(), spin);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

	public static void createZipFile(String objidList, String settlement_type, String fileName, Connection conn, String zipFileName, Date date) throws KSPException {

		PreparedStatement pstmnt = null;
		String sSettlementDate = "";
		;
		ResultSet rs = null;
		String csvFileName = "";
		try {

			StringBuilder sql = new StringBuilder();
			sql.append("  select ");
			sql.append(" 	    msgDetail.msg_Seq_No msgSeqNo, errorCodes.ERROR_CODE errorCode, msgFunctions.msg_Function msgFunction	 ");
			sql.append(" 	  FROM message_details msgDetail, messages msg,	  msg_functions msgFunctions,");
			sql.append(" 	       Error_Codes errorCodes	 ");
			sql.append(" 	 WHERE     msgDetail.record_status = 'A'	 ");
			sql.append(" 	       AND msgFunctions.record_status = 'A'	 ");
			sql.append(" 	       AND errorCodes.record_status = 'A'	 ");
			sql.append(" 	       AND msg.record_status = 'A'	 ");
			sql.append(" 	       AND msgDetail.error_Code_Oid = errorCodes.objid	 ");
			sql.append(" 	       AND msgDetail.msg_detail LIKE ?	 ");
			sql.append(" 	       AND msg.objid  in (" + objidList + ")");
			sql.append(" 	       AND msgDetail.msg_Id_Oid = msg.objid	 ");
			sql.append(" 	       AND msg.msg_function_oid = msgFunctions.objid	 ");
			sql.append(" 	       AND errorCodes.ERROR_CODE != ?	 ");
			sql.append(" 	       AND msgDetail.msg_Seq_No <> '0'	 ");
			sql.append(" 	       order by msgDetail.msg_Seq_No asc	 ");

			pstmnt = conn.prepareStatement(sql.toString());
			if (StringUtils.equals(settlement_type, KSPConstants.SETTLEMENT_TYPE_NET)) {
				pstmnt.setString(1, "%;" + KSPConstants.SETTLEMENT_TYPE_NET);
			}
			else if (StringUtils.equals(settlement_type, KSPConstants.SETTLEMENT_TYPE_BRUT)) {
				pstmnt.setString(1, "%;" + KSPConstants.SETTLEMENT_TYPE_BRUT);

			}
			else if (StringUtils.equals(settlement_type, KSPConstants.SETTLEMENT_TYPE_REPO)) {
				pstmnt.setString(1, "%;" + KSPConstants.SETTLEMENT_TYPE_REPO);

			}
			pstmnt.setString(2, ErrorConstants.XS002_errorCode);
			rs = pstmnt.executeQuery();

			StringBuilder strBuf = new StringBuilder();
			csvFileName = TradeConstants.AS213_ZIP_FILENAME_RESPONSE + fileName;

			while (rs.next()) {
				String msgFunction2 = rs.getString("msgFunction");
				sSettlementDate = new MKKDateTime(date).toDateString();
				if (msgFunction2.equals(TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV) || msgFunction2.equals(TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT)) {
					sSettlementDate = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(new MKKDateTime(date).toDateString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI,
							KSPConstants.NDAY_BEFORE,
							1);
					sSettlementDate = SettlementCalendarUtil.getSettlementDate(sSettlementDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
				}
				else
					sSettlementDate = SettlementCalendarUtil.getSettlementDate(sSettlementDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

				strBuf.append(sSettlementDate + "," + rs.getString("msgSeqNo") + "," + rs.getString("errorCode") + "\r\n");
			}

			FileUtil.zipFile(csvFileName, zipFileName, false, null, strBuf);

			FtpUtil.copyTempFileToFTP(FtpParams.AS13TAKASFTP, zipFileName);
			
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			JdbcUtil.close(pstmnt);
			JdbcUtil.close(rs);
		}
	}
}