package tr.com.mkk.ksp.trade.presentation.aurora;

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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.AS24;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author vdogan
 * @ex-author dcopur
 *
 */

public class AS24AU extends AuroraScreenUI {

	protected void validate(CSBag inbag) throws CSException {

	}

	/**
	 * Ekran Üzerinden Kaydet Tuşunu Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS24_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			int totalPiece = inBag.getSize("MKK_AS_TALIMAT_TABLOSU");

			SP spOut = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.AS24_PURPOSE_APPROVE_INSTRUCTION_LIST);

			// Order Related SP Params
			SP inSp = new SP();
			for (int i = 0; i < totalPiece; i++) {
				if (inBag.get("MKK_AS_TALIMAT_TABLOSU", i, "MKK_AS_ONAY").toBoolean()) {
					if (inBag.get("MKK_AS_TALIMAT_TABLOSU", i, "MKK_AS_TALIMAT_OID").toString().equals(""))
						ExceptionHandler.throwCSException("Lütfen Talimat Seçerek Tekrar Deneyiniz.");
					else {
						inSp.put("MKK_AS_TALIMAT_NO", inBag.get("MKK_AS_TALIMAT_TABLOSU", i, "MKK_AS_TALIMAT_NO").toString());
						inSp.put("MKK_AS_TALIMAT_SEQ", inBag.get("MKK_AS_TALIMAT_TABLOSU", i, "MKK_AS_TALIMAT_SEQ").toString());
						inSp.put("MESSAGE_OID", spOut.getAsString("MESSAGE_OID"));
						AS24.processOrder_APPROVE_INSTRUCTION_LIST(inSp);
					} // end of else
				}
			} // end of for
			createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Onaylanmıştır.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of save

	/**
	 * Statüsü Ön Giriş Olan Talimatları Verir
	 * 
	 * @author gerdogdu
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS24_FIND_INST_FOR_TRADE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_AS24_FIND_INST_FOR_TRADE)
 public static CSBag findInstructionForTrade(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement stat = null;
		ResultSet rs = null;

		try {
			SP tempSp = new SP();
			String fromMember = inBag.get("MKK_AS_SENDER_MBR").toString();
			String mic = inBag.get("MKK_AS_MIC").toString();
			String isin = inBag.get("MKK_AS_ISIN").toString();
			String fromAccNo = inBag.get("MKK_AS_ACC_NO").toString();

			String fromAccNoOid = null;
			String fromMemberOid = null;
			String isinMicOid = null;

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", fromMember);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				fromMemberOid = tempSp.getAsString("MBR_OID");
			else
				ExceptionHandler.throwCSException("Gönderen üye bulunamadı");

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			tempSp.put("ISIN", isin);
			tempSp.put("MIC", mic);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				isinMicOid = tempSp.getAsString("ISIN_MIC_OID");

			SP accSP = new SP();
			accSP.put("ACC_NO", fromAccNo);
			accSP.put("MEMBER_ID", fromMember);
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP = ServiceExecuter.execute(accSP);
			if (accSP.existsKey("ACC_OID"))
				fromAccNoOid = accSP.getAsString("ACC_OID");
			else
				ExceptionHandler.throwCSException("Geçersiz hesap numarası!");

			MKKDateTime today = new MKKDateTime(true);

			String instStat = KSPConstants.ON_GIRIS;
			String skakaCode = TradeUtil.findInstructionCodeOid(KSPConstants.SAKLAMACI_KURUM_ALACAKLI);
			String skabaCode = TradeUtil.findInstructionCodeOid(KSPConstants.BRUT_SAKLAMACI_KURUM_ALACAKLI);
			String skakbCode = TradeUtil.findInstructionCodeOid(KSPConstants.SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU);
			String skabbCode = TradeUtil.findInstructionCodeOid(KSPConstants.BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU);

			String sqlHint = CacheUtil.getGeneralParamByKeyCode("TRADE_AS24_LIST_HINT", "").getKeyValue();
			String sqlHintIsin = CacheUtil.getGeneralParamByKeyCode("TRADE_AS24_LIST_HINT_WITH_ISIN", "").getKeyValue();

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			String sqlStr = "select " + sqlHint
					+ " i.inst_id,i.inst_seq_no,to_char(i.vl_start_Date,'yyyyMMdd'),to_char(i.vl_end_date,'yyyyMMdd'),isin.isin,i.add_Def_Code_oid,i.objid"
					+
					" FROM instructions i, isins_mics im, mics m, isins isin" +
					" WHERE     i.record_status = 'A'" +
					" AND im.record_status = 'A'" +
					" AND isin.record_status = 'A'" +
					" AND m.record_status = 'A'" +
					" AND isin.objid = im.isin_oid" +
					" AND i.isin_mic_oid = im.objid" +
					" AND im.mic_oid = m.objid" +
					" AND i.from_mbr_id_oid = ?" +
					" AND i.from_csd_acc_id_oid = ?" +
					" AND i.inst_stat = ?" +
					" AND i.vl_end_Date = to_date(?,'yyyyMMdd')" +
					" AND i.inst_Code_oid IN (?, ?, ?, ?)" +
					" AND m.mic = ?";

			if (isinMicOid != null) {
				sqlStr = "select " + sqlHintIsin
						+ " i.inst_id,i.inst_seq_no,to_char(i.vl_start_Date,'yyyyMMdd'),to_char(i.vl_end_date,'yyyyMMdd'),isin.isin,i.add_Def_Code_oid,i.objid"
						+
						" FROM instructions i, isins_mics im, isins isin " +
						" WHERE     i.record_status = 'A'" +
						" AND im.record_status = 'A'" +
						" AND i.isin_mic_oid = im.objid" +
						" AND isin.objid = im.isin_oid" +
						" AND isin.record_status = 'A'" +
						" AND i.from_mbr_id_oid = ?" +
						" AND i.from_csd_acc_id_oid = ?" +
						" AND i.inst_stat = ?" +
						" AND i.vl_end_Date = to_date(?,'yyyyMMdd')" +
						" AND i.inst_Code_oid IN (?, ?, ?, ?)" +
						" AND i.isin_mic_oid = ?";
			}

			stat = conn.prepareStatement(sqlStr);

			stat.setString(1, fromMemberOid);
			stat.setString(2, fromAccNoOid);
			stat.setString(3, instStat);
			stat.setString(4, today.toString());
			stat.setString(5, skakaCode);
			stat.setString(6, skakbCode);
			stat.setString(7, skabaCode);
			stat.setString(8, skabbCode);

			if (null != isinMicOid) {
				stat.setString(9, isinMicOid);
			}
			else {
				stat.setString(9, mic);
			}

			rs = stat.executeQuery();

			int i = 0;

			while (rs.next()) {
				outBag.put("TABLO", i, "MKK_AS_TALIMAT_NO", rs.getString(1));
				outBag.put("TABLO", i, "MKK_AS_TALIMAT_SEQ", rs.getString(2));
				outBag.put("TABLO", i, "MKK_AS_VALOR_TARIHI", rs.getString(3));
				outBag.put("TABLO", i, "MKK_AS_VALOR_BITIS", rs.getString(4));
				outBag.put("TABLO", i, "MKK_AS_ISIN", rs.getString(5));
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put("ADD_DEF_OID", rs.getString(6));
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					outBag.put("TABLO", i, "MKK_AS_EK_TANIM", tempSp.getAsString("ADD_DEF_CODE"));
				else
					ExceptionHandler.throwCSException(
							rs.getString(1) + "," + rs.getString(2) + "'lu talimattaki ek tanım kodu sistemde tanımlı değil. Güncelleme başarısız!");
				outBag.put("TABLO", i, "MKK_AS_TALIMAT_OID", rs.getString(7));
				i++;
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(stat);
			JdbcUtil.close(conn);
		}
		return outBag;
	}// end of method

}// end of class
