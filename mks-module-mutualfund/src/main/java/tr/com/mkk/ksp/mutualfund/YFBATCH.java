package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLEAR_PACKAGE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREATE_PACKAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MFUND_BS_BATCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_NAME;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsBatch;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsBatchPackage;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsList;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YFBATCH {
	/**
	 * <b>Servis adi: </b>YF_BS_BATCH <br>
	 * <b>Amac: </b>MFUND_BS_BATCH tablosunda Durumu "OK" olmayan kayitlari alip paketleyen proses. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.YFBatch#processBatchPackage
	 */
	@MksService(serviceName = MksServiceEnum.YF_BS_BATCH)
	public SP processBatch(SP inSp) {
		int orderSum = 0;
		try {
			int maxCount = Integer.parseInt(inSp.getAsString(PARAM_KEY_MAX_QUERY_COUNT));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(MutualFundConstants.MFUND_BS_BATCH_PACKAGE_SIZE, "20").getKeyValue());

			orderSum += process(MutualFundConstants.S_FLAG, maxCount, packageSize);
			orderSum += process(MutualFundConstants.B_FLAG, maxCount, packageSize);
			orderSum += process("", maxCount, packageSize); // other
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, null, ex);
		}
		finally {
			inSp.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return new SP();
	}

	/**
	 * YF_BS_UPDATE_BATCH
	 * 
	 * @param inSp
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.YF_BS_UPDATE_BATCH)
	public SP processUpdateBatch(SP inSp) throws KSPException {
		try {
			SP serviceSP = new SP(inSp);
			serviceSP.setServiceName(MksServiceEnum.YF_BS_UPDATE_BATCH_PROCESS);

			int result = 0;
			for (int tryCount = 0; tryCount < 10; tryCount++) {
				result = ServiceExecuter.execute(serviceSP).getIntOrZero(KSPParameterConstants.PARAM_KEY_COUNT);
				
				if (result == 0)
					Thread.sleep(1000);
				else
					break;
			}

			inSp.put(KSPConstants.JOB_QUERY_SIZE, 1);
			return inSp;
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return new SP();
	}
	

	/**
	 * YF_BS_UPDATE_BATCH_PROCESS
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF_BS_UPDATE_BATCH_PROCESS)
	public SP processUpdateBatchProcess(SP inSp) throws KSPException {
		SP spOut = new SP();
		try {
			int recordCountUpdateMessageDetails = updateErrorCode(true, false, false, inSp);
			int recordCountUpdateMfundBsBatch1   = updateErrorCode(false, true, false, inSp);
			int recordCountUpdateMfundBsBatch2   = updateErrorCode(false, false, true, inSp);

			
			spOut.put(KSPParameterConstants.PARAM_KEY_COUNT, (recordCountUpdateMessageDetails + recordCountUpdateMfundBsBatch1 + recordCountUpdateMfundBsBatch2));
		} catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		return spOut;
	}

	private int updateErrorCode(boolean updateTable1, boolean updateTable2, boolean updateTable3, SP inSp) throws KSPException {

		Connection conn = null;
		PreparedStatement prep = null;
		int recordCount = 0;
		try {
			int index = 1;

			String[] errorCodes = new String[] { ErrorConstants.B065_errorCode, ErrorConstants.B067_errorCode };
			String hourParam = "2";

			if (inSp.existsAndNotBlank("HOUR_PARAM"))
				hourParam = inSp.getAsString("HOUR_PARAM");

			if (inSp.existsAndNotBlank("ERROR_CODES"))
				errorCodes = inSp.getAsString("ERROR_CODES").split(",");

			StringBuilder sb = new StringBuilder("");
			if (updateTable1) {
				sb.append(" UPDATE ");
				sb.append("      MESSAGE_DETAILS md2 ");
				sb.append(" SET  md2.ERROR_CODE_OID = ? ");
				sb.append(" WHERE md2.OBJID IN ( ");
				sb.append("     SELECT md.OBJID ");
				sb.append("     FROM MFUND_BS_BATCH mf, ");
				sb.append("          MESSAGES m, ");
				sb.append("          MESSAGE_DETAILS md ");
				sb.append("    WHERE mf.MSG_ID_OID  = m.OBJID ");
				sb.append("      AND m.OBJID = md.MSG_ID_OID ");
				sb.append("      AND md.MSG_ID_OID = mf.MSG_ID_OID ");
				sb.append("      AND md.MSG_SEQ_NO = mf.ORDER_NO ");
				sb.append("      AND m.MSG_FUNCTION_OID IN ( SELECT msgf.OBJID FROM MSG_FUNCTIONS msgf  WHERE msgf.MSG_FUNCTION IN ('BATCH_TRADE_FILE', 'BATCH_TRADE', 'YF_TRADE_TVS', 'YF48WS_PROCESS_MESSAGE') ) ");
				sb.append("      AND mf.STATUS_CODE = 'GR' ");
			} else if(updateTable2){
				sb.append("update mfund_bs_batch mf2 ");
				sb.append("   set mf2.status_code = 'OK', mf2.error_code = 'B101'");
				sb.append(" where mf2.objid in (select mf.objid  ");
				sb.append("                       from mfund_bs_batch mf, messages m ");
				sb.append("                      where mf.msg_id_oid = m.objid and m.received_date = trunc(sysdate) ");
				sb.append( "                       and m.msg_function_oid in ( select objid from msg_functions where msg_function in ('BATCH_TRADE_FILE','BATCH_TRADE','YF_TRADE_TVS','YF48WS_PROCESS_MESSAGE') ) ");
				sb.append("                        and mf.status_code='GR' ");
			}else if(updateTable3) {
				sb.append("update mfund_bs_batch mf2 ");
				sb.append("   set mf2.status_code = 'OK'       ");
				sb.append(" where mf2.objid in (select mf.objid  ");
				sb.append("                       from mfund_bs_batch mf, messages m ");
				sb.append("                      where mf.msg_id_oid = m.objid and m.received_date = trunc(sysdate) and mf.error_code = 'B101' ");
				sb.append( "                       and m.msg_function_oid in ( select objid from msg_functions where msg_function in ('BATCH_TRADE_FILE','BATCH_TRADE','YF_TRADE_TVS','YF48WS_PROCESS_MESSAGE') ) ");
				sb.append("                        and mf.status_code='GR' ");
			}

			if(updateTable1 || updateTable2) {
				sb.append("                            and mf.error_code in (");
				
				StringBuilder ec = new StringBuilder("");
				
				for (int i = 0; i < errorCodes.length; i++)
					ec.append("?,");
				sb.append(StringUtils.removeEnd(ec.toString(), ","));
				sb.append(" ) ");				
			}	
			
			sb.append(" and mf.package_name is null ");				
			sb.append(" and mf.creation_date < (sysdate - ? / 24) ) ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			prep = conn.prepareStatement(sb.toString());

			if (updateTable1) {
				ErrorCode errorCodeB101 = new ErrorCodeModel().findByErrorCode(ErrorConstants.B101_errorCode);
				prep.setString(index++, errorCodeB101.getObjid());
			}
			
			if(updateTable1 || updateTable2) {
				for (int i = 0; i < errorCodes.length; i++)
					prep.setString(index++, errorCodes[i]);
			}
			
			prep.setInt(index++, Integer.parseInt(hourParam));

			recordCount = prep.executeUpdate();

		} catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		} finally {
			JdbcUtil.close(prep);
			JdbcUtil.close(conn);
		}
		return recordCount;
	}

	/**
	 * YF_COMPLETED_ERROR_NOTIF_BATCH
	 * 
	 * @param inSp
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF_COMPLETED_ERROR_NOTIF_BATCH)
	public SP completedErrorNotifBatch(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mf from MfundBsBatch mf, Message m ");
			queryBuilder.append(" where mf.msgIdOid    = m.objid");
			queryBuilder.append("   and m.msgChannel   = :msgChannel");
			queryBuilder.append("   and mf.statusCode  = :statusCode");
			queryBuilder.append("   and mf.notif       = :notif");
			queryBuilder.append("   and m.receivedDate = :today");
			
			Query<MfundBsBatch> query = session.createQuery(queryBuilder.toString());

			query.setParameter("msgChannel"	, KSPConstants.MESSAGE_CHANNEL_TVS);
			query.setParameter("statusCode"	, KSPConstants.YF_OK);
			query.setParameter("notif"		, MutualFundConstants.NOTIF_FALSE);
			query.setParameter("today"		, new MKKDateTime(true).getTime());
			query.setMaxResults(Integer.parseInt(spin.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));
			List<MfundBsBatch> list = query.list();

			for (MfundBsBatch mf : list) {
				mf.setNotif(MutualFundConstants.NOTIF_TRUE);
				EntityUtil.saveOrUpdateEntity(mf);
				
				spin.remove(PARAM_KEY_PURPOSE);
				spin.remove(PARAM_KEY_MSG_FUNCTION_OID);
				spin.put(PARAM_KEY_TYPE, KSPConstants.YATIRIM_FONU);
				spin.put(PARAM_KEY_PURPOSE, MutualFundConstants.PURPOSE_YF_TRADE_TVS_END);
				
				MutualFundUtil.notifTVS(spin, mf.getMsgIdOid(), mf.getErrorCode(), "");
			}
			
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return new SP();
	}

	/**
	 * YF_BS_BATCH_PROCESS_IN_QUEUE
	 * 
	 * @param spPackage SP
	 * @param packageIndex paket indeksi
	 * @param packageType (B: Buy, S: Sell)
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF_BS_BATCH_PROCESS_IN_QUEUE)
	public SP processPackageInQueue(SP spPackage) throws KSPException {
		try {
			spPackage.setServiceName(MksServiceEnum.YF_BS_BATCH_PACKAGE);
			ServiceExecuter.executeInNewTx(spPackage);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);

			if (e.getCode().equals(ErrorConstants.B067_errorCode) || e.mustBeRecovered()) {
				spPackage.put(PARAM_KEY_ERROR_CODE, e.getCode());
				spPackage.put(PARAM_KEY_CLEAR_PACKAGE_NAME, "");
				spPackage.setServiceName(MksServiceEnum.MFUND_BS_BATCH_UPDATE_STATUS_BY_PACKAGE_ID);
				ServiceExecuter.executeInNewTx(spPackage);

				spPackage.put(PARAM_KEY_STATUS_CODE, MutualFundConstants.STATUS_CODE_ERROR);
				if (spPackage.existsKey(PARAM_KEY_CREATE_PACKAGE))
					spPackage.remove(PARAM_KEY_CREATE_PACKAGE);
				
				spPackage.setServiceName(MksServiceEnum.MFUND_BS_BATCH_PACKAGE_UPDATE);
				ServiceExecuter.executeInNewTx(spPackage);
			}
			else {
				spPackage.put(PARAM_KEY_ERROR_CODE, e.getCode());
				spPackage.setServiceName(MksServiceEnum.MFUND_BS_BATCH_UPDATE_STATUS_BY_PACKAGE_ID);
				ServiceExecuter.executeInNewTx(spPackage);

				spPackage.put(PARAM_KEY_STATUS_CODE, MutualFundConstants.STATUS_CODE_ERROR);
				if (spPackage.existsKey(PARAM_KEY_CREATE_PACKAGE))
					spPackage.remove(PARAM_KEY_CREATE_PACKAGE);
				
				spPackage.setServiceName(MksServiceEnum.MFUND_BS_BATCH_PACKAGE_UPDATE);
				ServiceExecuter.executeInNewTx(spPackage);

				throw e;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * @param session Hibernate Session
	 * @param packageName unique packagename
	 * @param packageStatus package status
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static void updatePackageStatus(String packageName, String packageStatus, BigDecimal totalAmount) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			MfundBsBatchPackage mbbPackage = null;
			List<MfundBsBatchPackage> list = session.createQuery("select mbbPackage from MfundBsBatchPackage mbbPackage where mbbPackage.packageName = :packageName")
					.setParameter(QUERY_PARAM_PACKAGE_NAME, packageName)
					.list();
			
			if (!list.isEmpty())
				mbbPackage = list.get(0);
			else
				MkkLogger.log(MkkLevel.WARN, "Beklenmeyen durum..." + packageName + " paketi veritabaninda bulunamadi...!!");
			
			if (mbbPackage != null) {
				mbbPackage.setStatusCode(packageStatus);
				mbbPackage.setTotalAmount(totalAmount);
				session.update(mbbPackage);
				session.flush();
				HibernateUtil.evict(mbbPackage);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * <b>Servis adi: </b>YF_BS_BATCH_PACKAGE <br>
	 * <b>Amac: </b>Olusturulan paketleri butun olarak isleyen proses.<br>
	 * processBatch ile yapilan paketlerin islendigi metod. Paketler toplu olarak hesaplanir kayitlar islenir ve sonra toplu bir sekilde update balance metodu cagrilir. Amac update balance yaparken
	 * lock dan dolayi olusan beklemeleri minimuma indirmektir. Paket limiti 1000 ise 1000 kere lock yapmak yerine, 1000 kaydin alis satis toplamlari alinir ve sonunda update balance cagrildigi icin
	 * sadece 1 kere lock yapilir. Yatirim fonu YFBatchCSV de islemler ayni ISIN uzerinde yapildigi icin ayni havuz hesabi uzerine her bir kayitta lock yapmak gerekiyor. Ancak paket ile bu sorun
	 * cozuluyor.
	 * 
	 * islem sonucunda MFUND_BS_BATCH tablosunda ilgili kayitta STATUS_CODE = 'OK' yapilir. Hata olustugu takdirde tum paket exception alacagindan hepsi birden rollback alacaktir.
	 * 
	 * Ayni paket icinde ayni hesaba ait islemler olabilir. processBatchPackage metodu her hesaba ait islemleri processBatchRow metodunu kullanarak yapar. Ayni hesaba ait kayitlar arraylist icinde bu
	 * metoda gonderilir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.mutualfund.YFBatch#processBatch
	 * @see tr.com.mkk.ksp.mutualfund.YFBatch#processBatchRow
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF_BS_BATCH_PACKAGE)
	public SP processBatchPackage(SP spin) throws KSPException {
		try {
			int size = 0;
			String packageName = spin.getAsString(PARAM_KEY_PACKAGE_NAME);
			String mbrIdAccNoDelimiter = "|";
			String lastMbrIdAccNo = "";
			String logPrefix = "processBatchPackage >> packageName [ " + packageName + " ] : ";
			
			Session session = HibernateUtil.getSession();
			
			int a = 100;
			List<MfundBsBatch> list = null;
			Query<MfundBsBatch> query = session.createQuery("select m from MfundBsBatch m where m.packageName =:packageName order by m.isinMicOid, m.invAccNo, m.mbrId ");
			
			while (size == 0 && a > 0) {
				query.setParameter(QUERY_PARAM_PACKAGE_NAME, packageName);
				list = query.list();
				size = list.size();
				if (size == 0)
					Thread.sleep(100);
				
				a--;
			}

			if (a < 99)
				MkkLogger.log(MkkLevel.INFO, logPrefix + "MfundBsBatch_search_end, Value a: " + a);

			if (size == 0) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "MfundBsBatch kayitlari bulunamadi");
				throw new KSPException(ErrorConstants.MF40_errorCode, "");
			}

			SP updatePackage = new SP();
			updatePackage.put(PARAM_KEY_STATUS_CODE, MutualFundConstants.STATUS_CODE_WORKING);
			updatePackage.put(PARAM_KEY_PACKAGE_SIZE, size);
			updatePackage.put(PARAM_KEY_PACKAGE_NAME, packageName);
			updatePackage.setServiceName(MksServiceEnum.MFUND_BS_BATCH_PACKAGE_UPDATE);
			ServiceExecuter.executeInNewTx(updatePackage);

			if (size > 0) {
				MfundBsBatch mfundBsBatch = list.get(0);
				lastMbrIdAccNo = mfundBsBatch.getMbrId() + mbrIdAccNoDelimiter + mfundBsBatch.getInvAccNo();
			}
			
			List<MfundBsBatch> listBatch = new ArrayList<>();
			
			BigDecimal bsTotalAmount = BigDecimal.ZERO;
			String sdrAccOid 	 = "";
			String subbAccSerb   = "";
			String addDefCodeOid = "";
			String isinMicOid	 = "";
			String processType 	 = "";

			for (MfundBsBatch mfundBsBatch : list) {
				if (mfundBsBatch != null) {
					MkkLogger.log(MkkLevel.INFO, packageName + ") " + mfundBsBatch.getObjid() + ", " + mfundBsBatch.getSenderMember() + "," + mfundBsBatch.getCsvRow());
					sdrAccOid     = mfundBsBatch.getSdrAccOid();
					subbAccSerb   = mfundBsBatch.getInvSubAccNoOid();
					addDefCodeOid = mfundBsBatch.getAddDefCodeOid();
					isinMicOid    = mfundBsBatch.getIsinMicOid();
					processType   = mfundBsBatch.getBsFlag().equals(MutualFundConstants.B_FLAG) ? MutualFundUtil.BALANCE_DECREASE : MutualFundUtil.BALANCE_INCREASE;

					if (lastMbrIdAccNo != null && !lastMbrIdAccNo.equals(mfundBsBatch.getMbrId() + mbrIdAccNoDelimiter + mfundBsBatch.getInvAccNo())) {
						String logMbrIdAccNo = lastMbrIdAccNo;
						lastMbrIdAccNo       = mfundBsBatch.getMbrId() + mbrIdAccNoDelimiter + mfundBsBatch.getInvAccNo();
						BigDecimal amount    = processBatchRow(listBatch, packageName);
						
						MkkLogger.log(MkkLevel.INFO, logPrefix + listBatch.size() + " adet kayit " + logMbrIdAccNo + " nolu hesaba " + amount + " adet guncelleme yapilmistir..");
						
						// Ne kadar hisse isledigi bilgisini dondurur, bu bilgi toplam bakiyeye eklenir.
						bsTotalAmount = bsTotalAmount.add(amount);
						listBatch.clear();
						listBatch.add(mfundBsBatch);
					}
					else {
						listBatch.add(mfundBsBatch);
					}
				}
				
				HibernateUtil.evict(mfundBsBatch);

			}
			// Pakette kalanları işle
			if (!listBatch.isEmpty()) {
				BigDecimal amount = processBatchRow(listBatch, packageName);
				MkkLogger.log(MkkLevel.INFO, logPrefix + listBatch.size() + " adet kayit " + (listBatch.get(0)).getInvAccNo() + " nolu hesaba " + amount + " adet guncelleme yapilmistir..");
				
				// Ne kadar hisse isledigi bilgisini dondurur, bu bilgi toplam bakiyeye eklenir.
				bsTotalAmount = bsTotalAmount.add(amount);
			}
			
			if (size > 0 && bsTotalAmount.signum() > 0) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "sdrAccOid: " + sdrAccOid + " subbAccSerb: " + subbAccSerb + " addDefCodeOid: " + addDefCodeOid
								+ " isinMicOid:" + isinMicOid + " amoun: " + bsTotalAmount + " processType: " + processType);
				
				try {
					String instCodeOid = null;

					if (!listBatch.isEmpty()) {
						MfundBsBatch tempMfundBsBatch = listBatch.get(0);
						if (tempMfundBsBatch.getBsFlag().equals(MutualFundConstants.B_FLAG))
							instCodeOid = tempMfundBsBatch.getBuyInstCodeOid();
						else if (tempMfundBsBatch.getBsFlag().equals(MutualFundConstants.S_FLAG))
							instCodeOid = tempMfundBsBatch.getSellInstCodeOid();
					}
					
					MutualFundUtil.updateBalance(sdrAccOid, subbAccSerb, addDefCodeOid, isinMicOid, bsTotalAmount, processType, instCodeOid);
				}
				catch (KSPException ex) {
					
					if (ex.getCode().equals(ErrorConstants.B065_errorCode))
						throw new KSPException(ErrorConstants.B067_errorCode);
					else
						throw ex;
				}
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + bsTotalAmount + " adet IHRACSAT guncellemesi");
			}
			else {
				MkkLogger.log(MkkLevel.INFO, logPrefix + " bsTotalAmount :" + bsTotalAmount + " size : " + size);
			}
			
			updatePackageStatus(packageName, KSPConstants.YF_OK, bsTotalAmount);
			session.flush();
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "Paket boyutu : " + size + " islendi...");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Paket içindeki her bir kayıdı işleyen metod. Eğer ayni hesaba ait birden fazla kayit varsa liste icinde gelir ve beraber islenirler. hata durumunda STATUS_CODE degismez ancak ERROR_CODE alani
	 * set edilir. Hatasiz calistigi durumda STATUS_CODE='OK' olur.
	 * 
	 * 
	 * Satislar için yatirimci hesabinda bakiye kontrolu yapilir.
	 * 
	 * 
	 * @param listBatch MfundBsBAtch kayitlar iceren liste
	 * @param spin
	 * @return String errCode
	 * @throws KSPException
	 */
	private static BigDecimal processBatchRow(List<MfundBsBatch> listBatch, String packageName) throws KSPException {
		MfundBsBatch mfundBsBatch = null;
		BigDecimal amount = new BigDecimal(0);
		String invAccNoOid = "";
		String processType = "";
		try {
			Session session = HibernateUtil.getSession();

			for (int i = 0; i < listBatch.size(); i++) {

				mfundBsBatch = listBatch.get(i);

				String logPrefix = String.format("processBatchRow >> orderIndex [ %d ], mfundBsBatchOid [ %s ], packageName [ %s ] : ", i, mfundBsBatch.getObjid(), packageName);				
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + "is processing...");

				// CMT den dolayi ayni paket queue'dan tekrar alinip islendigi taktirde status_code = 'OK' olan kayıtlar tekrar islenebilir.
				if (!mfundBsBatch.getStatusCode().equals(KSPConstants.YF_OK)) {

					boolean isBalanceException = false;
					KSPException balanceException = null;

					try {
						invAccNoOid = validateEntry(mfundBsBatch);
					}
					catch (KSPException e) {
						updateMfundBsBatchRecord(mfundBsBatch, e.getCode(), KSPConstants.YF_OK);
						continue;
					}

					processType = mfundBsBatch.getBsFlag().equals(MutualFundConstants.B_FLAG) ? MutualFundUtil.BALANCE_INCREASE : MutualFundUtil.BALANCE_DECREASE;

					MkkLogger.log(MkkLevel.INFO, logPrefix + " invAccNoOid: " + invAccNoOid + " InvSubAccNoOid: " + mfundBsBatch.getInvSubAccNoOid() + " addDefCodeOid: " + mfundBsBatch.getAddDefCodeOid()
									+ " isinMicOid:" + mfundBsBatch.getIsinMicOid() + " amount: " + mfundBsBatch.getAmount() + " processType: " + processType);

					try {
						String instCodeOid = null;

						if (mfundBsBatch.getBsFlag().equals(MutualFundConstants.B_FLAG))
							instCodeOid = mfundBsBatch.getBuyInstCodeOid();
						else if (mfundBsBatch.getBsFlag().equals(MutualFundConstants.S_FLAG))
							instCodeOid = mfundBsBatch.getSellInstCodeOid();

						MutualFundUtil.updateBalance(invAccNoOid, mfundBsBatch.getInvSubAccNoOid(), mfundBsBatch.getAddDefCodeOid(), mfundBsBatch.getIsinMicOid(), mfundBsBatch.getAmount(), processType, instCodeOid);
					}
					catch (KSPException ex) {
						isBalanceException = true;
						balanceException = ex;
					}

					if (!isBalanceException) {
						MkkLogger.log(MkkLevel.INFO, logPrefix + "YF_BS_CREATE_CRITICAL_RECORDS is executing...");
						
						SP recordSp = new SP();
						recordSp.setServiceName(MksServiceEnum.YF_BS_CREATE_CRITICAL_RECORDS);
						recordSp.put(PARAM_KEY_INV_ACC_NO_OID, invAccNoOid);
						recordSp.put(PARAM_KEY_MFUND_BS_BATCH_OID, mfundBsBatch.getObjid());
						ServiceExecuter.execute(recordSp);
						
						MkkLogger.log(MkkLevel.INFO, logPrefix + "YF_BS_CREATE_CRITICAL_RECORDS executed...");
					}
					else {
						if (balanceException.mustBeRecovered() || balanceException.getCode().equals(ErrorConstants.B065_errorCode)) {
							if (balanceException.getCode().equals(ErrorConstants.B065_errorCode)
							        && StringUtils.equals(mfundBsBatch.getErrorCode(), ErrorConstants.B065_errorCode)
							        && mfundBsBatch.getPackageName() != null) {
								mfundBsBatch.setStatusCode(KSPConstants.YF_OK);
								mfundBsBatch.setErrorCode(ErrorConstants.B101_errorCode);								
							}
							else {
								mfundBsBatch.setPackageName(null);
								mfundBsBatch.setErrorCode(balanceException.getCode());
							}
						}
						else {
							mfundBsBatch.setErrorCode(balanceException.getCode());
							mfundBsBatch.setStatusCode(KSPConstants.YF_OK);
						}
						
						EntityUtil.saveOrUpdateEntity(mfundBsBatch);
						
						MessageDetailUtil.updateMessageDetail(mfundBsBatch.getMsgIdOid(), String.valueOf(mfundBsBatch.getOrderNo()) , mfundBsBatch.getCsvRow(), mfundBsBatch.getErrorCode(), false);  

						continue;
					}

					updateMfundBsBatchRecord(mfundBsBatch, ErrorConstants._0000_errorCode, KSPConstants.YF_OK);
					
					amount = amount.add(mfundBsBatch.getAmount());
				}
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return amount;
	}

	/**
	 * <b>Servis adi: </b>YF_BS_CREATE_CRITICAL_RECORDS MfundBsList, Instruction, Transaction tablolarına kayıt atılırken alınacak herhangi bir KSPException durumunda rollback olabilmesi için bu üç
	 * tablonun insert metodları ayrı bir servis olarak çağrılır, böylece başarılı mfundBsBatch kayıtları için üç tabloya da kayıt atılır, herhangi bir hata durumunda üç tabloda da kayıt bulunmaz.
	 * 
	 * @param mfundBsBatch
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF_BS_CREATE_CRITICAL_RECORDS)
	public SP createCriticalRecords(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String invAccNoOid     = spIn.getAsString(PARAM_KEY_INV_ACC_NO_OID);
			String mfundBsBatchOid = spIn.getAsString(PARAM_KEY_MFUND_BS_BATCH_OID);
			
			MfundBsBatch mfundBsBatch = session.get(MfundBsBatch.class, mfundBsBatchOid, LockOptions.NONE);

			HibernateUtil.evict(mfundBsBatch);

			// Instruction olusturur
			createInstruction(mfundBsBatch, invAccNoOid);

			// MfundBsList kaydi olusturur
			insertMfundBsList(mfundBsBatch, invAccNoOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Batch Alim Satim icin GERCEKLESTI durumunda talimat yaratilir.
	 * 
	 * @param mfundBsBatch
	 * @param invAccNoOid
	 * @return
	 * @throws KSPException
	 */
	private static SP createInstruction(MfundBsBatch mfundBsBatch, String invAccNoOid) throws KSPException {

		String instCodeOid	= "";
		String fromMemberOid= "";
		String toMemberOid	= "";
		String fromAccOid	= "";
		String toAccOid		= "";

		if (mfundBsBatch.getBsFlag().equals(MutualFundConstants.B_FLAG)) {
			instCodeOid   = mfundBsBatch.getBuyInstCodeOid();	// fonBuyInstCodeOid
			fromMemberOid = mfundBsBatch.getSenderMemberOid();	// senderMemberOid
			toMemberOid   = mfundBsBatch.getMbrIdOid();			// mbrOid
			fromAccOid    = mfundBsBatch.getSdrAccOid();		// frmAccOid
			toAccOid      = invAccNoOid;
		}
		else {
			instCodeOid   = mfundBsBatch.getSellInstCodeOid();	// fonSellInstCodeOid
			fromMemberOid = mfundBsBatch.getMbrIdOid();			// mbrOid
			toMemberOid   = mfundBsBatch.getSenderMemberOid();	// senderMemberOid
			fromAccOid    = invAccNoOid;
			toAccOid      = mfundBsBatch.getSdrAccOid();		// frmAccOid
		}

		SP createInstructionSP = new SP();
		createInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ID, mfundBsBatch.getInstId());// instIdOid
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_SEQ_NO, mfundBsBatch.getOrderNo());// new BigDecimal(orderNo)
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CODE_OID, instCodeOid);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_DATE, MKKDateTimeUtil.formatAsMKKDate(mfundBsBatch.getMbrProcDate()));
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ADD_DEF_CODE_OID, mfundBsBatch.getAddDefCodeOid());// secAddDefOid
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_STATUS, KSPConstants.GERCEKLESTI);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TIME, new MKKDateTime(false).toTimeString());
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_AMOUNT, mfundBsBatch.getAmount());
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_REMAINDER, mfundBsBatch.getAmount());
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_DATE, new MKKDateTime(true).toDateString());
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_DATE, new MKKDateTime(true).toDateString());
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PIECED, MutualFundConstants.N_FLAG);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_PRIORITY, new BigDecimal(50));
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_MEMBER_OID, fromMemberOid);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_MEMBER_OID, toMemberOid);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_ACC_OID, fromAccOid);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_ACC_OID, toAccOid);
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_ISINMIC_OID, mfundBsBatch.getIsinMicOid());// isinMicOid
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_FROM_SUB_OID, mfundBsBatch.getInvSubAccNoOid());// subAccSERB
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_TO_SUB_OID, mfundBsBatch.getInvSubAccNoOid());// subAccSERB
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_CSD_PRIORITY, new BigDecimal(1));
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_SEQ_NO, mfundBsBatch.getOrderNo());
		createInstructionSP.put(MutualFundConstants.LBL_MKK_INST_MSG_ID_OID, mfundBsBatch.getMsgIdOid());
		
		return ServiceExecuter.execute(createInstructionSP);
	}

	/**
	 * Batch alim satim icindeki emrin Yatirim Fonu Alim satim listesine eklenmesi
	 * 
	 * @param session
	 * @param mfundBsBatch
	 * @param invAccNoOid
	 * @throws KSPException
	 */
	private static void insertMfundBsList(MfundBsBatch mfundBsBatch, String invAccNoOid) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			MfundBsList mfList = new MfundBsList();
			mfList.setAddDefCodeOid(mfundBsBatch.getAddDefCodeOid());	// secAddDefOid
			mfList.setAmount(mfundBsBatch.getAmount());
			mfList.setBsFlag(mfundBsBatch.getBsFlag());
			mfList.setCtransFlag(MutualFundConstants.N_FLAG);
			mfList.setIiMbrIdOid(mfundBsBatch.getMbrIdOid());			// mbrOid
			mfList.setInvAccNoOid(invAccNoOid);
			mfList.setInvSubAccNoOid(mfundBsBatch.getInvSubAccNoOid());	// subAccSERB
			mfList.setIsinMicOid(mfundBsBatch.getIsinMicOid());			// isinMicOid
			mfList.setMsgIdOid(mfundBsBatch.getMsgIdOid());				// messageOid
			mfList.setMsgSeqNo(mfundBsBatch.getOrderNo());				// new  BigDecimal(orderNo)
			mfList.setOpStat(KSPConstants.ORDER_STATUE_COMPLETED);
			mfList.setRecordStatus(MutualFundConstants.A_FLAG);
			mfList.setValorDate(new MKKDateTime(true).toDateString());
			mfList.setOrderType(KSPConstants.ORDER_TYPE_NEW_ENTER);
			mfList.setMbrProcDate(mfundBsBatch.getMbrProcDate());
			
			session.save(mfList);
			session.flush();
			
			HibernateUtil.evict(mfList);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	private static int process(String packageType, int maxCount, int packageSize) {
		int orderSum = 0;
	
		try {
			Session session = HibernateUtil.getSession();
			
			if (packageType.equals(MutualFundConstants.S_FLAG) || packageType.equals(MutualFundConstants.B_FLAG)) {
				
				String hint = CacheUtil.getGeneralParamByKeyCode(MutualFundConstants.MFUND_BS_BATCH_HINT_FOR_BUY_SELL, "").getKeyValue();
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select " + hint + "  mbb.objid, mbb.ISIN_MIC_OID, mbb.ADD_DEF_CODE from MFUND_BS_BATCH mbb ");
				queryBuilder.append(" where mbb.STATUS_CODE = 'GR'   ");
				queryBuilder.append("   and mbb.BS_FLAG     = :flag  ");
				queryBuilder.append("   and mbb.PACKAGE_NAME is null ");
				queryBuilder.append("   and mbb.RECORD_STATUS = 'A'  ");
				queryBuilder.append(" order by mbb.ERROR_CODE desc, mbb.ISIN_MIC_OID, mbb.MBR_ACC_NO, mbb.MBR_ID ");
														
				Query<Object[]> query = session.createSQLQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_FLAG, packageType);
				query.setMaxResults(maxCount);
				
				List<Object[]> resutlList = query.list();
				
				int size = resutlList.size();
				orderSum = size;
				int packedSize = 0;
				int k = 0;
				SP packetSP = new SP();
				List<SP> packageList = new ArrayList<>();
				int i = 0;
				String packageName = "";
				String lastIsinMicOidAddDefCode = "";
				boolean isinMicOidAddDefCodeChanged = false;
				
				String logFormatStr = "MFUND_BS_BATCH tablosundan ADD_DEF_CODE [ %s ] olarak seçilen kayıtlar icin paket oluşturuldu. PACKAGE_NAME [ %s ]";
				
				for (i = 0; i < size; i++) {
					Object[] row = resutlList.get(i);

					String objid = row[0].toString();
					String isinMicOid = row[1] != null ? row[1].toString() : "";
					String addDefCode = row[2] != null ? row[2].toString() : "";
					String isinMicOidAndaddDefCode = isinMicOid + "#" + addDefCode;

					try {
						isinMicOidAddDefCodeChanged = StringUtils.isNotBlank(lastIsinMicOidAddDefCode) && !StringUtils.equals(lastIsinMicOidAddDefCode, isinMicOidAndaddDefCode);

						if (!isinMicOidAddDefCodeChanged)
							packetSP.put(PARAM_KEY_TABLE, k++, PARAM_KEY_MFUND_BS_BATCH_OID, objid);

						if (isinMicOidAddDefCodeChanged || ((i + 1) % packageSize) == 0) {
							packageName = generatePackageName(packageType, i);
							
							packetSP.put(PARAM_KEY_PACKAGE_NAME, packageName);
							packetSP.put(PARAM_KEY_ISIN_MIC_OID, lastIsinMicOidAddDefCode.split("#")[0]);
							packetSP.put(PARAM_KEY_ADD_DEF_CODE, lastIsinMicOidAddDefCode.split("#")[1]);
							packetSP.put(PARAM_KEY_CREATE_PACKAGE, "");
							k = 0;
							packageList.add(new SP(packetSP));
							packedSize += packetSP.getSize(PARAM_KEY_TABLE);
							packetSP.clear();

							if (isinMicOidAddDefCodeChanged)
								packetSP.put(PARAM_KEY_TABLE, k++, PARAM_KEY_MFUND_BS_BATCH_OID, objid);

							MkkLogger.log(MkkLevel.INFO, String.format(logFormatStr, addDefCode, packageName));
						}

						lastIsinMicOidAddDefCode = isinMicOidAndaddDefCode;
					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}
				}

				if (!packetSP.isEmpty() && packetSP.getSize(PARAM_KEY_TABLE) > 0 && packedSize < size) {
					if (!packetSP.existsKey(PARAM_KEY_PACKAGE_NAME)) {
						packageName = generatePackageName(packageType, i);
						
						packetSP.put(PARAM_KEY_PACKAGE_NAME, packageName);
						packetSP.put(PARAM_KEY_ISIN_MIC_OID, lastIsinMicOidAddDefCode.split("#")[0]);
						packetSP.put(PARAM_KEY_ADD_DEF_CODE, lastIsinMicOidAddDefCode.split("#")[1]);
						packetSP.put(PARAM_KEY_CREATE_PACKAGE, "");
						
						MkkLogger.log(MkkLevel.INFO, String.format(logFormatStr, packetSP.getAsString("ADD_DEF_CODE"), packageName));
					}
					
					packageList.add(packetSP);
				}

				for (SP tempPacketSP : packageList)
					executePackage(tempPacketSP);

			}
			else {
				String hint = CacheUtil.getGeneralParamByKeyCode(MutualFundConstants.MFUND_BS_BATCH_HINT_FOR_OTHER, "").getKeyValue();
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select " + hint + " mbb.objid from MFUND_BS_BATCH  mbb ");
				queryBuilder.append(" where mbb.STATUS_CODE = 'GR' ");
				queryBuilder.append("   and nvl(mbb.BS_FLAG,' ') not in ('B','S') ");
				queryBuilder.append("   and record_status = 'A' ");
				
				Query<String> query = session.createSQLQuery(queryBuilder.toString());
				query.setMaxResults(maxCount);
				List<String> list = query.list();
				
				orderSum = list.size();
				for (int i = 0; i < list.size(); i++) {
					MfundBsBatch mfundBsBatch = session.get(MfundBsBatch.class, list.get(i));
			
					updateMfundBsBatchRecord(mfundBsBatch, ErrorConstants.YF27_errorCode, KSPConstants.YF_OK);
				}
				
				session.flush();
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return orderSum;
	}

	/**
	 * 
	 * @param mfundBsBatch
	 * @return
	 * @throws KSPException
	 */
	private static String validateEntry(MfundBsBatch mfundBsBatch) throws KSPException {
		String invAccNoOid = "";
		try {

			SP tempSP = new SP();
			tempSP.put(MutualFundConstants.LBL_USER_TYPE, MutualFundConstants.BLANK);
			tempSP.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
			tempSP.put(MutualFundConstants.LBL_MSG_FUNCTION, KSPConstants.PURPOSE_BATCH_MF);
			tempSP.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, (mfundBsBatch.getBsFlag().equals(MutualFundConstants.B_FLAG)) ? MutualFundConstants.R_FLAG : MutualFundConstants.S_FLAG);
			tempSP.put(MutualFundConstants.LBL_ACC_NO, mfundBsBatch.getInvAccNo());
			tempSP.put(MutualFundConstants.LBL_MEMBER_ID, mfundBsBatch.getMbrId());
			invAccNoOid = MutualFundUtil.validateAccount(tempSP).getAsString(MutualFundConstants.LBL_ACC_OID);

			SP serviceSP = new SP();
			serviceSP.put(PARAM_KEY_ISIN_MIC_OID, mfundBsBatch.getIsinMicOid());
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			SP isinSP = ServiceExecuter.execute(serviceSP);

			SP invAccNoSP = MutualFundUtil.getAccountById(mfundBsBatch.getMbrId(), mfundBsBatch.getInvAccNo());

			if (StringUtils.equals(invAccNoSP.getAsString(PARAM_KEY_ACC_CLASS), KSPConstants.FON_DEPO_HESABI)
					&& !(StringUtils.equals(isinSP.getAsString(PARAM_KEY_DET_CLASS_CODE), MutualFundConstants.LIKIT_FON)
							|| StringUtils.equals(isinSP.getAsString(PARAM_KEY_DET_CLASS_CODE), MutualFundConstants.PARA_PIYASASI_FONU))) {
				throw new KSPException(ErrorConstants.YF48_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return invAccNoOid;
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MFUND_BS_BATCH_UPDATE_STATUS)
	public SP updateMfundBSBatch(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			MfundBsBatch mfundBsBatch = session.get(MfundBsBatch.class, spin.getAsString(PARAM_KEY_MFUND_BS_BATCH_OID));
			if (spin.existsKey(PARAM_KEY_STATUS_CODE))
				mfundBsBatch.setStatusCode(spin.getAsString(PARAM_KEY_STATUS_CODE));
			if (spin.existsKey(PARAM_KEY_PACKAGE_NAME))
				mfundBsBatch.setPackageName(spin.getAsString(PARAM_KEY_PACKAGE_NAME));
			if (spin.existsKey(PARAM_KEY_ERROR_CODE))
				mfundBsBatch.setErrorCode(spin.getAsString(PARAM_KEY_ERROR_CODE));
			
			session.update(mfundBsBatch);
			session.flush();
			
			MessageDetailUtil.updateMessageDetail(mfundBsBatch.getMsgIdOid(), String.valueOf(mfundBsBatch.getOrderNo()) , mfundBsBatch.getCsvRow(), mfundBsBatch.getErrorCode(), false);  

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MFUND_BS_BATCH_UPDATE_STATUS_BY_PACKAGE_ID)
	public SP updateMfundBSBatchByPackageId(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement prep = null;
		try {
			int index = 1;
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			
			StringBuilder sb = new StringBuilder();
			
			sb.append("UPDATE ");
			sb.append(" MESSAGE_DETAILS md2 ");
			sb.append("SET ");
			sb.append(" md2.ERROR_CODE_OID = ? ");
			sb.append("WHERE ");
			sb.append(" md2.OBJID IN ( ");
			sb.append("SELECT ");
			sb.append(" md.OBJID ");
			sb.append("FROM ");
			sb.append(" MESSAGE_DETAILS md, ");
			sb.append(" MFUND_BS_BATCH mfund ");
			sb.append("WHERE ");
			sb.append(" md.MSG_ID_OID = mfund.MSG_ID_OID ");
			sb.append(" AND md.MSG_SEQ_NO = mfund.ORDER_NO ");
			sb.append(" AND md.ERROR_CODE_OID != ? ");
			sb.append(" AND mfund.PACKAGE_NAME = ? ");
			sb.append(") ");
			
			prep = conn.prepareStatement(sb.toString()) ;			
			
			String errorCodeOid = new ErrorCodeModel().findByErrorCode(spin.getAsString(PARAM_KEY_ERROR_CODE)).getObjid();
			
			prep.setString(index++, errorCodeOid);
			prep.setString(index++, errorCodeOid);
			prep.setString(index++, spin.getAsString(PARAM_KEY_PACKAGE_NAME));
			prep.executeUpdate();
			
			JdbcUtil.close(prep);
			index = 1;
			
			prep = conn.prepareStatement("update MFUND_BS_BATCH mfund set  " + (spin.existsKey(PARAM_KEY_STATUS_CODE) ? " mfund.STATUS_CODE = ?," : "") + "  mfund.ERROR_CODE = ? "
			        + (spin.existsKey("CLEAR_PACKAGE_NAME") ? " , mfund.PACKAGE_NAME = null " : "") + " where mfund.PACKAGE_NAME = ? ");
			
			if (spin.existsKey(PARAM_KEY_STATUS_CODE))
				prep.setString(index++, spin.getAsString(PARAM_KEY_STATUS_CODE));
			
			prep.setString(index++, spin.getAsString(PARAM_KEY_ERROR_CODE));
			prep.setString(index++, spin.getAsString(PARAM_KEY_PACKAGE_NAME));
			prep.executeUpdate();
			
			

			MkkLogger.log(MkkLevel.INFO, "updateMfundBSBatchByPackageId: MfundBsBatch ve MessageDetails güncelleniyor, packageName: " + spin.getAsString(PARAM_KEY_PACKAGE_NAME));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(prep);
			JdbcUtil.close(conn);
		}
		
		return spin;
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MFUND_BS_BATCH_PACKAGE_UPDATE)
	public SP updateMfundBSBatchPackage(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			
			if (spin.existsKey(PARAM_KEY_CREATE_PACKAGE)) {
				if (spin.getSize(PARAM_KEY_TABLE) > 0) {
					MfundBsBatchPackage mbbPackage = new MfundBsBatchPackage();
					mbbPackage.setPackageName(spin.getAsString(PARAM_KEY_PACKAGE_NAME));
					mbbPackage.setIsinMicOid(spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
					mbbPackage.setStatusCode(KSPConstants.YF_GIRIS);
					session.save(mbbPackage);
					session.flush();
					HibernateUtil.evict(mbbPackage);

					Query<?> query = session.createQuery("update MfundBsBatch mf set mf.packageName = :packageName where mf.objid in (:objidList) ");

					List<String> objidList = new ArrayList<>();
					for (int i = 0; i < spin.getSize(PARAM_KEY_TABLE); i++)
						objidList.add(spin.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_MFUND_BS_BATCH_OID));

					query.setParameter(QUERY_PARAM_PACKAGE_NAME, spin.getAsString(PARAM_KEY_PACKAGE_NAME));
					query.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);
					query.executeUpdate();

					session.flush();

					spin.setServiceName(MksServiceEnum.YF_BS_BATCH_PROCESS_IN_QUEUE);
					ServiceExecuter.executeBatchInQueue(spin, JMSConstants.WEBLOGIC_JMS_YFBATCH_QUEUE);
				}
			}
			else {
				Query<MfundBsBatchPackage> query = session.createQuery("select mfund from MfundBsBatchPackage mfund  where mfund.packageName = :packageName ");
				query.setParameter(QUERY_PARAM_PACKAGE_NAME, spin.getAsString(PARAM_KEY_PACKAGE_NAME));
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.MF40_errorCode, "");
				
				MfundBsBatchPackage mp = query.list().get(0);
				mp.setStatusCode(spin.getAsString(PARAM_KEY_STATUS_CODE));
				if (spin.existsKey(PARAM_KEY_PACKAGE_SIZE))
					mp.setPackageSize(spin.get(PARAM_KEY_PACKAGE_SIZE).toInteger());
				
				session.update(mp);
				session.flush();
				session.evict(mp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spin;
	}

	/**
	 * 
	 * @param packageType
	 * @param i
	 * @return
	 * @throws KSPException 
	 */
	private static String generatePackageName(String packageType, int i) throws KSPException {
		return packageType + "_" + new MKKDateTime(true).toDateString() + "_" + SequenceGenerator.getNextStringValue(MutualFundConstants.VAL_SQNC_INST) + "_" + (i + 1);
	}
	
	/**
	 * 
	 * @param packetSP
	 * @throws KSPException
	 */
	private static void executePackage(SP packetSP) throws KSPException {
		String logPrefix = "executePackage >> packageName [ " + packetSP.getAsString(PARAM_KEY_PACKAGE_NAME) + " ] : ";
		try {
			packetSP.setServiceName(MksServiceEnum.MFUND_BS_BATCH_PACKAGE_UPDATE);
			ServiceExecuter.executeInNewTx(packetSP);
			MkkLogger.log(MkkLevel.INFO, logPrefix + "is executing...");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " error occured while execution !!", e);
		}
	}
	
	/**
	 * 
	 * @param mfundBsBatch
	 * @param errorCode
	 * @param statusCode
	 * @throws KSPException
	 */
	private static void updateMfundBsBatchRecord(MfundBsBatch mfundBsBatch, String errorCode, String statusCode) throws KSPException {
		mfundBsBatch.setErrorCode(errorCode);
		mfundBsBatch.setStatusCode(statusCode);
		
		EntityUtil.saveOrUpdateEntity(mfundBsBatch);

		MessageDetailUtil.updateMessageDetail(mfundBsBatch.getMsgIdOid(), String.valueOf(mfundBsBatch.getOrderNo()), mfundBsBatch.getCsvRow(), mfundBsBatch.getErrorCode(), false);
	}
	
}