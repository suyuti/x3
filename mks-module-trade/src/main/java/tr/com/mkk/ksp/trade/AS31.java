package tr.com.mkk.ksp.trade;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class AS31 implements KSPConstants {

	/**
	 * AS_AS31_AS_BATCH ALIM-SATIM ONAY BATCH Service Name = "AS_AS31_AS_BATCH"
	 * 
	 * @param spin
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.AS_AS31_AS_BATCH)
	public SP process_TRADE_BATCH(SP spin) throws KSPException {
		MkkLogger.log(MkkLevel.INFO, "AS31 - Alim Satim Onay Batch başladi");

		SP spOut = new SP();
		
		String today = spin.getAsStringNotFound("DATE");

		Connection connection = null;
		PreparedStatement pStatement = null;
		String ybalcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String ybsacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
		        .getAsString("MKK_INST_CODE_OID");
		String ihthaOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.AK_ISLEMCI_SAKLAMACI_ALACAKLI).getAsString("MKK_INST_CODE_OID");
		String ihthbOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)
		        .getAsString("MKK_INST_CODE_OID");
		String btalcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI)
		        .getAsString("MKK_INST_CODE_OID");
		String btsacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
		        .getAsString("MKK_INST_CODE_OID");
		String ihtbaOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_AK_ISLEMCI_SAKLAMACI_ALACAKLI).getAsString("MKK_INST_CODE_OID");
		String ihtbbOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)
		        .getAsString("MKK_INST_CODE_OID");

		try {

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);

			StringBuilder updateSql = new StringBuilder("");
			
			updateSql.append("UPDATE ");
			updateSql.append("MBR_SETTLEMENT_CONFIRMS ");
			updateSql.append("SET ");
			updateSql.append("OP_STAT =? ");
			updateSql.append("WHERE ");
			updateSql.append("OP_STAT =? ");
			updateSql.append("AND SETTLEMENT_DATE = TO_DATE(?, 'YYYYMMDD') ");
			updateSql.append("AND (EXISTS ( ");
			updateSql.append("SELECT 1 ");
			updateSql.append("FROM ");
			updateSql.append("MEMBERS member1_ ");
			updateSql.append("WHERE ");
			updateSql.append("( member1_.RECORD_STATUS = 'A') ");
			updateSql.append("AND member1_.objid = MBR_SETTLEMENT_CONFIRMS.CI_MBR_ID_OID ");
			updateSql.append("AND member1_.MBR_OP_STAT =?)) ");
			updateSql.append("AND XMARKET_CODE_OID =? ");
			updateSql.append("AND RECORD_STATUS = 'A' ");

			int index = 0;
			
			pStatement = connection.prepareStatement(updateSql.toString());

			pStatement.setString(++index, TradeConstants.OP_STAT_O);
			pStatement.setString(++index, TradeConstants.OP_STAT_G);
			pStatement.setString(++index, StringUtils.isNotBlank(today) ? today : new MKKDateTime(true).toDateString());
			pStatement.setString(++index, KSPConstants.mbrProcessStatus_Normal);
			pStatement.setString(++index, TradeUtil.getXMarketOid(KSPConstants.HISSE_SENEDI_PIYASASI));


			int updateCount = pStatement.executeUpdate();
			
			JdbcUtil.close(pStatement);

			MkkLogger.log(MkkLevel.INFO, "AS31 MbrSettlementConfirm updates, " + updateCount + " entries updated");


			updateSql = new StringBuilder("");

			updateSql.append("UPDATE instructions  instruction SET inst_Stat=? ");
			updateSql.append("WHERE instruction.vl_end_date = TO_DATE(? ,'YYYYMMDD') ");
			updateSql.append("AND ( instruction.inst_code_oid = ? ");
			updateSql.append("OR instruction.inst_code_oid = ?)");
			updateSql.append("AND instruction.inst_stat = ?");

			pStatement = connection.prepareStatement(updateSql.toString());

			index = 0;
			pStatement.setString(++index, KSPConstants.BAKIYE_BEKLEYEN);
			pStatement.setString(++index, StringUtils.isNotBlank(today) ? today : new MKKDateTime(true).toDateString());
			pStatement.setString(++index, ybalcOid);
			pStatement.setString(++index, btalcOid);
			pStatement.setString(++index, KSPConstants.ON_GIRIS);

			updateCount = pStatement.executeUpdate();
			
			JdbcUtil.close(pStatement);

			MkkLogger.log(MkkLevel.INFO, "AS31 instructions updates for YBALC, BTALC, " + updateCount + " entries updated ");

			updateSql = new StringBuilder("");

			updateSql.append("UPDATE instructions  instruction SET inst_Stat=? ");
			updateSql.append("WHERE instruction.vl_end_date = TO_DATE(? ,'YYYYMMDD') ");
			updateSql.append("AND ( instruction.inst_code_oid = ? ");
			updateSql.append("OR instruction.inst_code_oid = ? ");
			updateSql.append("OR instruction.inst_code_oid = ? ");
			updateSql.append("OR instruction.inst_code_oid = ? ");
			updateSql.append("OR instruction.inst_code_oid = ? ");
			updateSql.append("OR instruction.inst_code_oid = ?)");
			updateSql.append("AND instruction.inst_stat = ?");

			pStatement = connection.prepareStatement(updateSql.toString());

			index = 0;
			pStatement.setString(++index, KSPConstants.BEKLEYEN);
			pStatement.setString(++index, StringUtils.isNotBlank(today) ? today : new MKKDateTime(true).toDateString());
			pStatement.setString(++index, ybsacOid);
			pStatement.setString(++index, ihthaOid);
			pStatement.setString(++index, ihthbOid);
			pStatement.setString(++index, btsacOid);
			pStatement.setString(++index, ihtbaOid);
			pStatement.setString(++index, ihtbbOid);
			pStatement.setString(++index, KSPConstants.ON_GIRIS);

			updateCount = pStatement.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, "AS31 instructions updates for other INST CODES, " + updateCount + " entries updated ");
			
			insertMbrSettlementConfirms(spin.getAsString("MESSAGE_OID"));			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		}
		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	private void insertMbrSettlementConfirms(String msgOid) throws KSPException, DaoException {

		Session session = HibernateUtil.getSession();
		StringBuilder queryStringBuilder = new StringBuilder();

		try {

			queryStringBuilder.append("SELECT DISTINCT CI_MBR_ID_OID                                 ");
			queryStringBuilder.append(" FROM INV_SETTLEMENT_DC                                       ");
			queryStringBuilder.append("WHERE SETTLEMENT_DATE= :sysDate                               ");
			queryStringBuilder.append("  AND SETTLEMENT_TYPE IN (:settlementType1,:settlementType2)  ");
			queryStringBuilder.append("  AND RECORD_STATUS= :recordStatus                            ");
			queryStringBuilder.append("  AND DC_FLAG= :dcFlag                                        ");
			queryStringBuilder.append("MINUS                                                         ");
			queryStringBuilder.append("SELECT DISTINCT CI_MBR_ID_OID                                 ");
			queryStringBuilder.append(" FROM MBR_SETTLEMENT_CONFIRMS                                 ");
			queryStringBuilder.append("WHERE SETTLEMENT_DATE= :sysDate                               ");
			queryStringBuilder.append("  AND OP_STAT= :opStat                                        ");
			queryStringBuilder.append("  AND XMARKET_CODE_OID= :xmarketOid                           ");
			queryStringBuilder.append("  AND RECORD_STATUS= :recordStatus                            ");

			String xmarketOid = TradeUtil.getXMarketOid(KSPConstants.HISSE_SENEDI_PIYASASI);
			NativeQuery<String> query = session.createNativeQuery(queryStringBuilder.toString());
			query.setParameter("xmarketOid", xmarketOid);
			query.setParameter("dcFlag", KSPConstants.BORC);
			query.setParameter("settlementType1", KSPConstants.SETTLEMENT_TYPE_NET);
			query.setParameter("settlementType2", KSPConstants.SETTLEMENT_TYPE_BRUT);
			query.setParameter("recordStatus", KSPConstants.STATUS_ACTIVE);
			query.setParameter("opStat", TradeConstants.OP_STAT_O);
			query.setParameter("sysDate", new MKKDateTime(true).getTime());

			List<String> list = query.getResultList();
			String today = new MKKDateTime(true).toDateString();

			SP spNewMbrSettlementConfirm = new SP();
			spNewMbrSettlementConfirm.setServiceName(MksServiceEnum.AS30_NEW_SETTLEMENT_CONFIRM);
			spNewMbrSettlementConfirm.put("SETTLEMENT_DATE", today);
			spNewMbrSettlementConfirm.put("OP_STAT", TradeConstants.OP_STAT_O);
			spNewMbrSettlementConfirm.put("NEW_DATE", today);
			spNewMbrSettlementConfirm.put("XMARKET_CODE_OID", xmarketOid);
			spNewMbrSettlementConfirm.put("MSG_ID_OID", msgOid);

			if (!list.isEmpty()) {

				for (String cIMbrIdOid : list) {
					spNewMbrSettlementConfirm.put("CI_MBR_ID_OID", cIMbrIdOid);
					ServiceExecuter.execute(spNewMbrSettlementConfirm);
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
}