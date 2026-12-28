package tr.com.mkk.ksp.mutualfund;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsBatch;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * @ex-author buner,otortop
 */
@Component(name = MksComponent.MutualFund)
public class YF10BATCHCSV implements ErrorConstants {

	/**
	 * Ortak CSV ekranından gelen ve YF10BatchCSVValidator sınıfındaki kontrollerden geçen başarılı csv dosyasını sırasıyla <b>MFUND_BS_BATCH</b> tablosuna <b><i>GR</i></b>&nbsp olacak şekilde
	 * kaydeden hatalı olan CSV dosyalarını ise <b><i>OK</i></b>&nbsp statusunde kaydeden servis.
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF_BATCH_TRADE_CSV)
	public SP processMessageBatchTradeCsv(SP spIn) throws KSPException {
		SP spOut           = new SP();
		CsvReader csv      = null;
		CsvReader csvError = null;
		
		try {
			// Ortak CSV yapısında oluşturulan mesaj bilgileri spIn den alınır
			String msgOid        = spIn.getAsString(MutualFundConstants.LBL_MESSAGE_OID);
			String senderMbrId   = spIn.getAsString(MutualFundConstants.LBL_SENDER_MEMBER);
			String csvString     = spIn.getAsString("CSV");// CSV dosyası alındı
			csv 				 = CsvReader.parse(csvString);// CSV parse işlemi yapıldı
			String headerString  = spIn.getAsString("CSV_HEADER_ROWS");// CSV başlık dosyası alındı
			String[][] csvHeader = CsvReader.parseAsMatrix(headerString);// CSV başlık parse işlemiyapıldı
			
			int orderSize        = CsvUtil.getCsvRowCount(csvString);
			String mic           = "XXXX";
			String addDefCode    = "A";
			String paramDate     = csvHeader[0][0];
			String paramIsin     = csvHeader[0][1];
			String paramMbrId    = csvHeader[0][2];
			String paramMbrOid   = MutualFundUtil.getMemberById(paramMbrId).getAsString(MutualFundConstants.LBL_MBR_OID);

			SP serviceSP           = new SP();
			serviceSP.put(MutualFundConstants.LBL_MEMBER_ID, senderMbrId);
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			serviceSP              = ServiceExecuter.execute(serviceSP);
			String senderMemberOid = serviceSP.getAsString(MutualFundConstants.LBL_MBR_OID);
			String frmAccOid       = MutualFundUtil.getAccountByClass(senderMbrId, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString(MutualFundConstants.LBL_ACC_OID);

			Session session = HibernateUtil.getSession();

			BigDecimal instId         = new BigDecimal(HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
			String secAddDefOid		  = MutualFundUtil.getSecAddDefById(addDefCode).getAsString(MutualFundConstants.LBL_ADD_DEF_OID);
			String subAccSERB 		  = MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC);
			String fonBuyInstCodeOid  = MutualFundUtil.findInstCodeOidByCode(KSPConstants.FON_ALIS_TALIMATI).getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
			String fonSellInstCodeOid = MutualFundUtil.findInstCodeOidByCode(KSPConstants.FON_SATIS_TALIMATI).getAsString(MutualFundConstants.LBL_MKK_INST_CODE_OID);
			String isinMicOid 		  = MutualFundUtil.getSecurityByIsinMic(paramIsin, mic).getAsString(MutualFundConstants.LBL_ISIN_MIC_OID);
			
			boolean yf76Control = true;
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select mf from MfundMbrParams as mf   ");
			queryBuilder.append("    where mf.mbrIdOid=:mbrIdOid          ");
			queryBuilder.append("      and mf.isinMicOid=:isinMicOid      ");
			queryBuilder.append("      and mf.recordStatus=:recordStatus  ");
			queryBuilder.append("      and mf.opStat =:opStat             "); 
			queryBuilder.append(" order by mf.mbrIdOid                    "); 			
			
			Query<MfundMbrParams> query  = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrIdOid",     paramMbrOid);
			query.setParameter("isinMicOid",   isinMicOid);
			query.setParameter("recordStatus", MutualFundConstants.A_FLAG);
			query.setParameter("opStat",       MutualFundConstants.OP_KABUL_ONAY);
			
			List<MfundMbrParams> list = query.list();
			
			if (!list.isEmpty())
				yf76Control = false;

			while (csv.readRecord()) { 
				MfundBsBatch mfundBsBatch = new MfundBsBatch();

				mfundBsBatch.setStatusCode(KSPConstants.YF_GIRIS);
				mfundBsBatch.setAddDefCode(addDefCode);
				mfundBsBatch.setAddDefCodeOid(secAddDefOid);

				if (yf76Control) {
					mfundBsBatch.setErrorCode(ErrorConstants.YF76_errorCode);
					mfundBsBatch.setStatusCode(KSPConstants.YF_OK);
				}
				else {
					if (!isAmountValid(csv.get(3).trim())) {
						mfundBsBatch.setErrorCode(ErrorConstants.YF28_errorCode);
						mfundBsBatch.setStatusCode(KSPConstants.YF_OK);
					}
					else
						mfundBsBatch.setAmount(new BigDecimal(csv.get(3).trim()));
				}

				mfundBsBatch.setBsFlag(csv.get(2).trim());
				mfundBsBatch.setBuyInstCodeOid(fonBuyInstCodeOid);
				mfundBsBatch.setInstId(instId);
				mfundBsBatch.setInvAccNo(csv.get(1).trim());
				mfundBsBatch.setInvSubAccNoOid(subAccSERB);
				mfundBsBatch.setIsinMicOid(isinMicOid);
				mfundBsBatch.setMbrId(paramMbrId);
				mfundBsBatch.setMbrIdOid(paramMbrOid);
				mfundBsBatch.setMsgIdOid(msgOid);
				mfundBsBatch.setOrderNo(new BigDecimal(csv.get(0).trim()));
				mfundBsBatch.setSdrAccOid(frmAccOid);
				mfundBsBatch.setSellInstCodeOid(fonSellInstCodeOid);
				mfundBsBatch.setSenderMember(senderMbrId);
				mfundBsBatch.setSenderMemberOid(senderMemberOid);
				mfundBsBatch.setMbrProcDate(MKKDateTimeUtil.parseMKKDateFormattedString(paramDate));
				mfundBsBatch.setNotif(MutualFundConstants.NOTIF_FALSE);
				
				try {
					String csvRow = csv.getRawRecord();
					mfundBsBatch.setCsvRow(csvRow);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}

				mfundBsBatch.setOpDate(new MKKDateTime(true).getTime());

				EntityUtil.saveOrUpdateEntity(mfundBsBatch);
				session.flush();
				HibernateUtil.evict(mfundBsBatch);
				
				MessageDetailUtil.createMessageDetail(mfundBsBatch.getMsgIdOid(), String.valueOf(mfundBsBatch.getOrderNo()) , mfundBsBatch.getCsvRow(), mfundBsBatch.getErrorCode(), false);  
			}

			int errorOrderSize = 0;
			if (spIn.existsKey("CSV_ERROR_ROWS")) {
				
				String csvErrorString = spIn.getAsString("CSV_ERROR_ROWS");
				csvError = CsvReader.parse(csvErrorString);
				
				while (csvError.readRecord()) {
					
					MfundBsBatch mfundBsBatch = new MfundBsBatch();
					mfundBsBatch.setErrorCode(csvError.get(4));
					mfundBsBatch.setStatusCode(KSPConstants.YF_OK);
					mfundBsBatch.setAddDefCode(addDefCode);
					mfundBsBatch.setAddDefCodeOid(secAddDefOid);
					mfundBsBatch.setBsFlag(csvError.get(2).trim());
					mfundBsBatch.setBuyInstCodeOid(fonBuyInstCodeOid);
					mfundBsBatch.setInstId(instId);
					mfundBsBatch.setInvAccNo(csvError.get(1).trim());
					mfundBsBatch.setInvSubAccNoOid(subAccSERB);
					mfundBsBatch.setIsinMicOid(isinMicOid);
					mfundBsBatch.setMbrId(paramMbrId);
					mfundBsBatch.setMbrIdOid(paramMbrOid);
					mfundBsBatch.setMsgIdOid(msgOid);
					mfundBsBatch.setOrderNo(new BigDecimal(csvError.get(0).trim()));
					mfundBsBatch.setSdrAccOid(frmAccOid);
					mfundBsBatch.setSellInstCodeOid(fonSellInstCodeOid);
					mfundBsBatch.setSenderMember(senderMbrId);
					mfundBsBatch.setSenderMemberOid(senderMemberOid);
					mfundBsBatch.setMbrProcDate(MKKDateTimeUtil.parseMKKDateFormattedString(paramDate));
					mfundBsBatch.setCsvRow(csvError.getRawRecord());
					EntityUtil.saveOrUpdateEntity(mfundBsBatch);
					session.flush();
					HibernateUtil.evict(mfundBsBatch);
					
					MessageDetailUtil.createMessageDetail(mfundBsBatch.getMsgIdOid(), String.valueOf(mfundBsBatch.getOrderNo()) , mfundBsBatch.getCsvRow(), mfundBsBatch.getErrorCode(), false);  

				}
				
				errorOrderSize = Integer.sum(Math.toIntExact(csvError.getCurrentRecord()), 1);
			}
			else
				errorOrderSize = 0;

			MutualFundUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOid, String.valueOf(orderSize + errorOrderSize));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		
		return spOut;
	}

	/**
	 * Hesaptaki bakiyenin <b>0</b>'dan büyük olup olmadığını döndüren private metod.
	 * 
	 * @param 	amount
	 * @return
	 */
	private static boolean isAmountValid(String amount) {
		try {
			BigDecimal bd = new BigDecimal(amount);
			if (bd.signum() <= 0)
				return false;
			else
				return true;
		}
		catch (Exception e) {
			return false;
		}
	}
}