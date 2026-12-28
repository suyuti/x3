package tr.com.mkk.ksp.transfer;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELL_TOTAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERB_SUB_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEKA_SUB_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VALID_FROM;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @param spin
 * @throws KSPException KT84_CANCEL_OLD_TRANSFERS
 */
@Component(name = MksComponent.Transfer)
public class KT84 {

	/**
	 * "KT84 Blokajda kalan bakiye iadesi" isimli periyodik işlem tarafından çağrılır.
	 * 
	 * Spec: https://confluence.mkk.com.tr/pages/viewpage.action?pageId=7241862
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KT84_CANCEL_OLD_TRANSFERS)
	public SP cancelOldTransfers(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			SP updateInst = new SP();
			updateInst.setServiceName(MksServiceEnum.YF_UPDATE_OUTDATED_MFUND_BS_FILE);
			ServiceExecuter.execute(updateInst);

			// valör tarihi geçmiş YF emirleri iptal edilir
			updateInst = new SP();
			updateInst.setServiceName(MksServiceEnum.YF_UPDATE_OUTDATED_BS_LIST);
			ServiceExecuter.execute(updateInst);

			// valör tarihi geçmiş KT emirleri iptal edilir
			TransferUtil.updateOutdatedKTOrders();

			// valör tarihi geçmiş RT emirleri iptal edilir
			updateInst.setServiceName(MksServiceEnum.MKK_RT_CHANGE_PL_ENTRY_OPSTAT);
			ServiceExecuter.execute(updateInst);

			updateInst.setServiceName(MksServiceEnum.MKK_RT_CHANGE_PL_SALE_ENTRY_OPSTAT);
			ServiceExecuter.execute(updateInst);

			// TEKA alt hesabında bulunan tüm bakiyeler bulunur ve SERB alt hesabına aktarılır
			String tekaOid = TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.TRANSFER_EDILECEK_KIYMETLER).getAsString(QUERY_PARAM_SUB_ACC_OID);

			StringBuilder balanceQueryBuilder = new StringBuilder();
			balanceQueryBuilder.append("select bal from Balance bal               ");
			balanceQueryBuilder.append(" where bal.isLast = 'E'                   ");
			balanceQueryBuilder.append("   and bal.subAccountOid = :subAccountOid ");
			balanceQueryBuilder.append("   and bal.balance > 0                    ");
			balanceQueryBuilder.append("   and bal.validFrom >= to_date(:validFrom, 'yyyymmdd')");
			
			Query<Balance> query = HibernateUtil.getSession().createQuery(balanceQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_SUB_ACCOUNT_OID, tekaOid);
			query.setParameter(QUERY_PARAM_VALID_FROM     , MKKDateTimeUtil.addDays(-1).toString());
			
			List<Balance> list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());
			
			if(list.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "cancelOldTransfers >> TEKA alt hesabında aktarılacak bakiye bulunamamıştır");
				return spOut;
			}
			
			SP optionalSP = new SP(spin);
			optionalSP.put(PARAM_KEY_TEKA_SUB_ACC_ID_OID , tekaOid);
			optionalSP.put(PARAM_KEY_SERB_SUB_ACC_ID_OID , TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString(QUERY_PARAM_SUB_ACC_OID));
			optionalSP.put(PARAM_KEY_INST_CODE_OID       , TransferUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.BLOKAJ_IPTAL_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID));
			
			List<SP> packagedSPList = new ArrayList<>();
			
			for (Balance balance : list) {
				SP orderSP = new SP();
				orderSP.put(PARAM_KEY_ISIN_MIC_OID     , balance.getIsinMicOid());
				orderSP.put(PARAM_KEY_ACCOUNT_OID      , balance.getAccountOid());
				orderSP.put(PARAM_KEY_ADD_DEF_CODE_OID , balance.getAddDefCodeOid());
				orderSP.put(PARAM_KEY_BALANCE          , balance.getBalance());
				
				packagedSPList.add(orderSP);
			}
			
			if (!packagedSPList.isEmpty()) {
				String msgFunctionOid  = spin.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				int packageSize        = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("KT84_PACKAGE_SIZE", "100").getKeyValue());
				
				PackageUtil.doPackaging(packagedSPList, packageSize, optionalSP, msgFunctionOid, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE, MksServiceEnum.KT84_PROCESS_PACKAGE, true);
				
				String info = String.format("Kayıtlar işlenmek üzere kuyruklara yönlendirildi. Toplam bakiye sayısı [ %d ] Paket büyüklüğü [ %d ]", packagedSPList.size(), packageSize);
				spOut.put(PARAM_KEY_RUN_DESC, info);
				
				MkkLogger.log(MkkLevel.INFO, info);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * Paketlenen kayıtları seri olarak işler
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KT84_PROCESS_PACKAGE)
	public SP processPackage(SP spIn) throws KSPException {
		
		String packageOid = spIn.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);
		String logPrefix = String.format("KT84.packageProcess : MessageOid [ %s ] PackageOid [ %s ] >> ", spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), packageOid);
		
		SP spOut = new SP();
		List<SP> packageListSP;
		try {
			packageListSP = (List<SP>) PackageUtil.getPackageContent(packageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			spOut.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_ERROR);
			spOut.put(PARAM_KEY_ERROR_CODE    , ErrorConstants.PKG01_errorCode);
			return spOut;
		}
		
		int totalCount = 0;
		SP executeSP = new SP();
		for (SP packageSP : packageListSP) {
			executeSP.clear();
			executeSP.putAll(packageSP);
			executeSP.putAll(spIn);
			executeSP.setServiceName(MksServiceEnum.KT84_PROCESS_OLD_TRANSFER_BALANCE);

			try {
				ServiceExecuter.executeInNewTx(executeSP);
				totalCount++;
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.FATAL, String.format("%s %d. kayıt hata aldı !! %n Hata açıklaması: %s %n SP : %s", logPrefix, totalCount, e.getMessage(), packageSP.exposeAsXML()));
			}
		}
		
		String infoStr = String.format("%s >> PackageOid [ %s ] Toplam kayıt sayısı [ %d ] - Başarılı işlenen kayıt sayısı [ %d ]", 
				(totalCount == packageListSP.size() ? "Tamamı Başarılı" : "Hatalı Kayıt Var"), packageOid, packageListSP.size(), totalCount);

		spOut.put(PARAM_KEY_RUN_DETAIL, infoStr);
		MkkLogger.log(MkkLevel.INFO, String.format("%s tamamlandı. %s", logPrefix, infoStr));
		
		return spOut;
	}
	
	/**
	 * TEKA alt hesabında kalan bakiyeyi serbeste taşır
	 *
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KT84_PROCESS_OLD_TRANSFER_BALANCE)
	public SP processBalance(SP spIn) throws KSPException {
		try {
			String messageOid    = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String isinMicOid    = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String accOid        = spIn.getAsString(PARAM_KEY_ACCOUNT_OID);
			String addDefCodeOid = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			BigDecimal balance   = spIn.get(PARAM_KEY_BALANCE).toBigDecimal();
			
			String tekaOid       = spIn.getAsString(PARAM_KEY_TEKA_SUB_ACC_ID_OID);
			String serbOid       = spIn.getAsString(PARAM_KEY_SERB_SUB_ACC_ID_OID);
			String pliptInstCodeOid = spIn.getAsString(PARAM_KEY_INST_CODE_OID);
			
			// Hesabın ait olduğu üye bulunur
			SP accSP = new SP();
			accSP.put(PARAM_KEY_OID, accOid);
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP = ServiceExecuter.execute(accSP);

			// bakiyenin yatırım fonu olup olmadığı bulunur
			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			isinSP = ServiceExecuter.execute(isinSP);

			SP fonSP = new SP();
			fonSP.setServiceName(MksServiceEnum.SECURITIES_IS_ISIN_FON_DEFINED);
			fonSP.put(PARAM_KEY_ISIN, isinSP.getAsString(PARAM_KEY_ISIN));
			fonSP = ServiceExecuter.execute(fonSP);
			// Tüm kıymet türleri için KT ve RT ile blokaja alınan kıymetler hesaplanır toplam KT Blokaj adedi hesaplanır
			BigDecimal totalBlokageAmount = TransferUtil.getKTBLKamount(accOid, isinMicOid, addDefCodeOid);

			// Toplam RT Blokaj Adedi hesaplanır.
			SP collSP = new SP();
			collSP.setServiceName(MksServiceEnum.MKK_RT_CALCULATE_RTBLK_AMOUNT);
			collSP.put(PARAM_KEY_SDR_ACC_OID, accOid);
			collSP.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);
			collSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			collSP = ServiceExecuter.execute(collSP);
			totalBlokageAmount = totalBlokageAmount.add(collSP.get(PARAM_KEY_TOTAL_AMOUNT).toBigDecimal());

			// yatırım fonu demektir
			if (fonSP.getAsString(PARAM_KEY_EXIST).equals("true")) {
				// Toplam Blokaj Adedi hesaplanır.
				SP mutFundSP = new SP();
				mutFundSP.setServiceName(MksServiceEnum.YF_GET_ISIN_SELL_TOTAL);
				mutFundSP.put(PARAM_KEY_ACC_OID, accOid);
				mutFundSP.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);
				mutFundSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				mutFundSP = ServiceExecuter.execute(mutFundSP);
				totalBlokageAmount = totalBlokageAmount.add(mutFundSP.get(PARAM_KEY_SELL_TOTAL).toBigDecimal());
			}

			if (balance.compareTo(totalBlokageAmount) > 0) {
				BigDecimal instAmount = balance.subtract(totalBlokageAmount);
				String instId         = TransferUtil.getTalimatID();
				String sysDate        = new MKKDateTime(true).toDateString();
				String earliestTime   = new MKKDateTime(false).toTimeString();
				
				SP instruction = new SP();
				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put(PARAM_KEY_MKK_INST_ID              , instId);
				instruction.put(PARAM_KEY_MKK_INST_SEQ_NO          , "1");
				instruction.put(PARAM_KEY_MKK_INST_CODE_OID        , pliptInstCodeOid);
				instruction.put(PARAM_KEY_MKK_INST_DATE            , sysDate);
				instruction.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
				instruction.put(PARAM_KEY_MKK_INST_STATUS          , KSPConstants.ILK_GIRIS);
				instruction.put(PARAM_KEY_MKK_INST_TIME            , earliestTime);
				instruction.put(PARAM_KEY_MKK_INST_AMOUNT          , instAmount.toString());
				instruction.put(PARAM_KEY_MKK_INST_REMAINDER       , instAmount.toString());
				instruction.put(PARAM_KEY_MKK_INST_START_DATE      , sysDate);
				instruction.put(PARAM_KEY_MKK_INST_START_TIME      , earliestTime);
				instruction.put(PARAM_KEY_MKK_INST_END_DATE        , sysDate);
				instruction.put(PARAM_KEY_MKK_INST_END_TIME        , KSPConstants.DEFAULT_INST_END_TIME);
				instruction.put(PARAM_KEY_MKK_INST_PIECED          , KSPConstants.INST_NOT_PIECED);
				instruction.put(PARAM_KEY_MKK_INST_PRIORITY        , TransferConstants.KT_DEFAULT_PRIORITY);
				instruction.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID , accSP.getAsString(PARAM_KEY_MEMBER_ID_OID));
				instruction.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID   , accSP.getAsString(PARAM_KEY_MEMBER_ID_OID));
				instruction.put(PARAM_KEY_MKK_INST_FROM_ACC_OID    , accOid);
				instruction.put(PARAM_KEY_MKK_INST_TO_ACC_OID      , accOid);
				instruction.put(PARAM_KEY_MKK_INST_ISINMIC_OID     , isinMicOid);
				instruction.put(PARAM_KEY_MKK_INST_FROM_SUB_OID    , tekaOid);
				instruction.put(PARAM_KEY_MKK_INST_TO_SUB_OID      , serbOid);
				instruction.put(PARAM_KEY_MKK_INST_CSD_PRIORITY    , TransferConstants.KT_DEFAULT_CSD_PRIORITY);
				instruction.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO      , "1");
				instruction.put(PARAM_KEY_MKK_INST_MSG_ID_OID      , messageOid);

				ServiceExecuter.execute(instruction);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}