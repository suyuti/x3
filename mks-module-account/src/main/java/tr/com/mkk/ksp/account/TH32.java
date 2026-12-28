package tr.com.mkk.ksp.account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Onaylanmış eşleştirme kayıtlarından maliye sorulacak durumunda olanlar, Maliye Bakanlığı'ndan gelen gerçek maliye bilgileri ile karşılaştırılarak geçerlilik kontrolü yapılır.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH32 implements KSPConstants {
	/**
	 * Maliye işlemleri geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void maliyeProcessValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_MALIYE_PROCESS <br>
	 * <b>Amac: </b>Maliye sorulacak durumunda olan kayıtlar ile maliyeden gelen kayıtları karşılaştırarak geçerlilik kontrolü yapar. <br>
	 * <b>Spec: </b>TH32 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128124) <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>RUN_DESC
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_MALIYE_PROCESS, validatorMethod = "maliyeProcessValidator")
	public SP processOrder_MALIYE_PROCESS(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		int orderSum = 0;
		try {

			String sqlStr = "select " +
					CacheUtil.getGeneralParamByKeyCode("TH32_SQL_HINT", " ").getKeyValue() +
					" tempinvest0_.OBJID as OBJID " +
					"from TEMP_INVESTORS tempinvest0_, TEMP_ACCS_IN_MBRS tempaccsin1_ " +
					"where tempinvest0_.RECORD_STATUS='A' " +
					"and tempaccsin1_.RECORD_STATUS='A' " +
					"and ((tempaccsin1_.MBR_ID like nvl( ? , '%') " +
					"and tempinvest0_.TEMP_ACC_ID_OID=tempaccsin1_.OBJID) " +
					"and (tempaccsin1_.MBR_ACC_NO like nvl( ? , '%') " +
					"and tempinvest0_.TEMP_ACC_ID_OID=tempaccsin1_.OBJID) " +
					"and (tempaccsin1_.OP_STAT like ? " +
					"and tempinvest0_.TEMP_ACC_ID_OID=tempaccsin1_.OBJID) " +
					"and (tempinvest0_.MALIYE_STAT like ? ) " +
					"and (tempinvest0_.INV_STAT like ? )) ";

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);

			pstmt.setString(1, "");
			pstmt.setString(2, "");
			pstmt.setString(3, ESLESME_ONAY + "%");
			pstmt.setString(4, MALIYE_SORULACAK + "%");
			pstmt.setString(5, "" + "%");

			result = pstmt.executeQuery();

			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.ACCOUNT_MALIYE_PACKAGE);

			int i = 0; // row counter
			int j = 0; // package counter
			while (result.next()) {
				orderSum++;
				sp.put("LIST", i++, "TEMP_INV_OID", result.getString(1));
				sp.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				sp.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
				if (i == AccountConstants.MALIYE_MAX_QUERY_RESULT) {
					ServiceExecuter.executeInNewTx(sp);
					sp = new SP();
					sp.setServiceName(MksServiceEnum.ACCOUNT_MALIYE_PACKAGE);
					i = 0;
				}
			}
			// kalan kayıtlar oluşturulan son paket işlenir
			if (!sp.isEmpty()) {
				ServiceExecuter.executeInNewTx(sp);
			}
			String runDesc = "Görev başarılı şekilde gerçekleştirildi. (İşlenen kayıt sayısı : "
					+ (j * AccountConstants.MALIYE_MAX_QUERY_RESULT + i) + ")";
			spOut.put("RUN_DESC", runDesc);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

	/**
	 * Maliye sorulacak durumunda olan 200 kayıt ile maliyeden gelen kayıtları karşılaştırarak geçerlilik kontrolü yapar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_MALIYE_PACKAGE)
	public SP processMaliyePackage(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			int spSize = spIn.getSize("LIST");
			for (int i = 0; i < spSize; i++) {
				String tmpInvObjid = spIn.getAsString("LIST", i, "TEMP_INV_OID");
				TempInvestor tempInvestor = AccountUtil.getTempInvestorsByOid(tmpInvObjid);
				try {
					boolean allsMatched = AccountUtil.processEachMaliye(tempInvestor, spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"));
					String mbrId = tempInvestor.getAccMbr().getMbrId();
					String accNo = tempInvestor.getAccMbr().getMbrAccNo();
					Account account = AccountUtil.getAccount(mbrId, accNo, true);
					if (account.getVob() != null && !account.getVob().equals(HAYIR) && allsMatched) {
						SP vobReg = new SP();
						vobReg.put("SEQ_NO", "1");
						vobReg.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
						vobReg.put("SENDER_REFERENCE", "");
						vobReg.put("SENDER_MEMBER", "MKK");
						TH16.vobRegistryNoNotification(mbrId, accNo, account, vobReg);
					}
					HibernateUtil.evict(tempInvestor);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					continue;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

}// end class