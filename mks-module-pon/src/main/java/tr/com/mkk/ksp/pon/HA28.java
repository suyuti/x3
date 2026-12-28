package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionBonusDistribution;
import tr.com.mkk.ksp.pon.orm.PromotionDef;
import tr.com.mkk.ksp.pon.orm.PromotionRuOwner;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Pon)
public class HA28 {

	private static final String PARAM_MSG_SEQ_NO 				=  "MSG_SEQ_NO";
	private static final String PARAM_NOTIF_TABLE 				=  "NOTIF_TABLE";
	private static final String PARAM_ACIK_ADD_DEF_OID 			=  "ACIK_ADD_DEF_OID";
	private static final String PARAM_SERBEST_SUB_ACC_OID 		=  "SERBEST_SUB_ACC_OID";
	private static final String PARAM_BONUS_INST_CODE_OID 		=  "BONUS_INST_CODE_OID";
	private static final String PARAM_PROMO_SDR_MBR_ID_OID 		=  "PROMO_SDR_MBR_ID_OID";
	private static final String PARAM_PROMO_SDR_CSD_ACC_ID_OID 	=  "PROMO_SDR_CSD_ACC_ID_OID";
	private static final String PARAM_PROMO_ISIN_MIC_OID 		=  "PROMO_ISIN_MIC_OID";
	private static final String PARAM_PROMO_BONUS_RATIO 		=  "PROMO_BONUS_RATIO";
	private static final String PARAM_PROMO_RU_OWNER_OID 		=  "PROMO_RU_OWNER_OID";
	
	/**
	 * <b>Servis adi: </b>HA28_BATCH_PROCESS <br>
	 * <b>Amac: </b> Bonus Dağıtım Batch İşlemi <br>
	 * <b>Spec: </b>HA28
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=21725561 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spIn ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HA28_BATCH_PROCESS)
	public SP process(SP spIn) throws KSPException {
		int orderSum = 0;
		SP spOut = new SP();
		Iterator<PromotionRuOwner> promotionRuOwnerIterator = null;
		try {
			// Common parameters
			String addDefCodeAcik 	= PonUtil.getAddDefSP(KSPConstants.EK_TANIM_ACIK, "").getAsString("ADD_DEF_OID");
			String serbestSubAccOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
			String bonusInstCodeOid = (PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.HALKA_ARZ_BONUS_TALIMATI)).getAsString("MKK_INST_CODE_OID");
			
			SP commonSP = new SP(spIn);
			commonSP.put(PARAM_ACIK_ADD_DEF_OID, addDefCodeAcik);
			commonSP.put(PARAM_SERBEST_SUB_ACC_OID, serbestSubAccOid);
			commonSP.put(PARAM_BONUS_INST_CODE_OID, bonusInstCodeOid);

			SP orderSP;
			int msgSeqNo = 1;
			PromotionRuOwner promoRuOwner = null;
			List<SP> packagedList = new ArrayList<>();
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HA28_PACKAGE_SIZE", "100").getKeyValue());
			
			// Get Bonus Promotion List
			List<PromotionDef> bonusPromotions = getBonusPromotions();
			for (PromotionDef promoDef : bonusPromotions) {
				// Common parameters
				commonSP.put(PARAM_PROMO_SDR_MBR_ID_OID, promoDef.getBonusSdrMbrIdOid());
				commonSP.put(PARAM_PROMO_SDR_CSD_ACC_ID_OID, promoDef.getBonusSdrCsdAccIdOid());
				commonSP.put(PARAM_PROMO_ISIN_MIC_OID, promoDef.getIsinMicOid());
				commonSP.put(PARAM_PROMO_BONUS_RATIO, promoDef.getBonusRatio());
				
				// Get BonusOwners which have open accounts
				promotionRuOwnerIterator = getBonusOwnersListForOpenAccounts(promoDef.getPromotionReference());
				
				if(promotionRuOwnerIterator != null) {
					while(promotionRuOwnerIterator.hasNext()) {
						promoRuOwner = promotionRuOwnerIterator.next();
						orderSum++;
						if (StringUtils.contains(promoDef.getPromotionInvTypes(), promoRuOwner.getPromotionInvType()) 
								&& (promoDef.getBonusRatio().multiply(promoRuOwner.getAmount()).setScale(3, BigDecimal.ROUND_DOWN).compareTo(BigDecimal.ZERO)) > 0) {
							
							orderSP = new SP();
							orderSP.put(PARAM_MSG_SEQ_NO, msgSeqNo++);
							orderSP.put(PARAM_PROMO_RU_OWNER_OID, promoRuOwner.getObjid());
							packagedList.add(orderSP);
						}
						else
							MkkLogger.log(MkkLevel.INFO, "Kriterler karsilanmadigi icin servis cagrimi yapilmadi ! promoRuOwnerOid: " + promoRuOwner.getObjid());
						
						// Clear object
						HibernateUtil.evict(promoRuOwner);
						promoRuOwner = null;
					}
				}
			}

			if (!packagedList.isEmpty()) {
				PackageUtil.doPackaging(packagedList, packageSize, commonSP, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID), JMSConstants.WEBLOGIC_JMS_PON_QUEUE, MksServiceEnum.HA28_PACKAGE_PROCESS, true);
				spOut.put("RUN_DESC", "Görev başarılı olarak çalıştırıldı. Kayıtlar paketlenerek çalıştırılmak üzere kuyruğa yollandı.");
			}

			PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
			HibernateUtil.closeIterator(promotionRuOwnerIterator);
		}
		
		return spOut;
	}
	
	@MksService(serviceName = MksServiceEnum.HA28_BATCH_PROCESS_FOR_CLOSED_ACCOUNTS)
	public SP processForClosedAccounts(SP spIn) throws KSPException {
		int orderSum = 0;
		try {
			// For notification
			SP notifSP = new SP();
			notifSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			notifSP.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.ILK_HALKA_ARZ);
			notifSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE, PonConstants.PURPOSE_HA28_DISTRIBUTE_BONUS_FOR_CLOSED_ACCOUNTS);
			
			int index = 0;
			int notifIndex = 1;
			List<Object[]> bonusOwnerList;
			
			// Get Bonus Promotion List
			List<PromotionDef> bonusPromotions = getBonusPromotions();
			for (PromotionDef promoDef : bonusPromotions) {
				notifSP.put("PROMOTION_REFERENCE", promoDef.getPromotionReference());
				
				// Get BonusOwners which have close accounts
				bonusOwnerList = getBonusOwnersListForClosedAccounts(promoDef.getPromotionReference());
				for (Object[] rowData : bonusOwnerList) {
					orderSum++;
					
					notifSP.put(PARAM_NOTIF_TABLE, index, "REGISTRY_NO_OID", String.valueOf(rowData[0]));
					notifSP.put(PARAM_NOTIF_TABLE, index, "MBR_ID_OID", String.valueOf(rowData[1]));
					notifSP.put(PARAM_NOTIF_TABLE, index, "CSD_ACC_ID_OID", String.valueOf(rowData[2]));
					notifSP.put(PARAM_NOTIF_TABLE, index, "REGISTRY_NO", String.valueOf(rowData[3]));
					notifSP.put(PARAM_NOTIF_TABLE, index, "ACC_NO", String.valueOf(rowData[4]));
					notifSP.put(PARAM_NOTIF_TABLE, index, "MBR_ID", String.valueOf(rowData[5]));
					
					index++;
				}
			
				if (index > 0)
					PonUtil.call_NOTIFICATION(notifSP, String.valueOf(notifIndex++), ErrorConstants._0000_errorCode, "", true);
				
				index = 0;
				notifSP.removeAll(PARAM_NOTIF_TABLE);
			}
			
			PonUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.HA28_PACKAGE_PROCESS)
	public SP processPackages(SP spIn) throws KSPException {
		SP outSP = new SP();
		String logPrefix = "";
		try {
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String packageId = spIn.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "HA28 : processPackages >> MessageId[ " + msgIdOid + " ], PackageId[ " + packageId + " ] >> ";

			List<SP> packageListSP;
			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return outSP;
			}

			int totalCount = 0;
			String msgSeqNo = "";
			String ruOwnerOid = "";
			for (SP executeSP : packageListSP) {
				try {
					executeSP.putAll(spIn);
					executeSP.setServiceName(MksServiceEnum.HA28_PROCESS_PROMO_RU_OWNER);
					ruOwnerOid = executeSP.getAsString(PARAM_PROMO_RU_OWNER_OID);
					msgSeqNo = executeSP.getAsString(PARAM_MSG_SEQ_NO);
				
					ServiceExecuter.executeInNewTx(executeSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " hata aldı, msgSeqNo: " + msgSeqNo + " ruOwnerOid: " + ruOwnerOid + " >>> Hata: " + e.getMessage());
				}

				totalCount++;
			}

			outSP.put("RUN_DETAIL", logPrefix + "İşlenen paket sayısı: [" + packageListSP.size() + "] toplam kayıt sayısı: [" + totalCount + "]");

			MkkLogger.log(MkkLevel.INFO,
					logPrefix + " başarıyla bitti: " + new MKKDateTime(false).toTimeString(":") + " İşlenen paket sayısı: [" + packageListSP.size() + "] toplam kayıt sayısı: [" + totalCount + "]");

		}
		catch (Exception e) {
			outSP.put("RUN_DETAIL", logPrefix + " için işlem hata aldı. Hata : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}
	
	@MksService(serviceName = MksServiceEnum.HA28_PROCESS_PROMO_RU_OWNER)
	public SP processPromoRuOwner(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String todayStr = new MKKDateTime(true).toDateString();
			
			String msgSeqNo = spIn.getAsString(PARAM_MSG_SEQ_NO);
			String promoRuOwnerOid = spIn.getAsString(PARAM_PROMO_RU_OWNER_OID);
			String promoBonusSdrMbrIdOid = spIn.getAsString(PARAM_PROMO_SDR_MBR_ID_OID);
			String promoBonusSdrCsdAccIdOid = spIn.getAsString(PARAM_PROMO_SDR_CSD_ACC_ID_OID);
			String promoIsinMicOid = spIn.getAsString(PARAM_PROMO_ISIN_MIC_OID);
			BigDecimal promoBonusRatio = spIn.get(PARAM_PROMO_BONUS_RATIO).toBigDecimal();

			String msgOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String serbestSubAccOid = spIn.getAsString(PARAM_SERBEST_SUB_ACC_OID);
			String bonusInstCodeOid = spIn.getAsString(PARAM_BONUS_INST_CODE_OID);
			String acikAddDefCodeOid = spIn.getAsString(PARAM_ACIK_ADD_DEF_OID);
						
			PromotionRuOwner promoRuOwner = session.get(PromotionRuOwner.class, promoRuOwnerOid);
			
			SP instruction = new SP();
			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
			instruction.put("MKK_INST_SEQ_NO", "1");
			instruction.put("MKK_INST_CODE_OID", bonusInstCodeOid);
			instruction.put("MKK_INST_DATE", todayStr);
			instruction.put("MKK_INST_ADD_DEF_CODE_OID", acikAddDefCodeOid);
			instruction.put("MKK_INST_STATUS", KSPConstants.ILK_GIRIS);
			instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_AMOUNT", promoRuOwner.getAmount().multiply(promoBonusRatio).setScale(3, BigDecimal.ROUND_DOWN));
			instruction.put("MKK_INST_REMAINDER", promoRuOwner.getAmount().multiply(promoBonusRatio).setScale(3, BigDecimal.ROUND_DOWN));
			instruction.put("MKK_INST_START_DATE", todayStr);
			instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_END_DATE", todayStr);
			instruction.put("MKK_INST_END_TIME", new MKKDateTime(23, 59, 00, 0).toTimeString());
			instruction.put("MKK_INST_PIECED", KSPConstants.INST_NOT_PIECED);
			instruction.put("MKK_INST_PRIORITY", 50);
			instruction.put("MKK_INST_FROM_MEMBER_OID", promoBonusSdrMbrIdOid);
			instruction.put("MKK_INST_TO_MEMBER_OID", promoRuOwner.getBonusMbrIdOid());
			instruction.put("MKK_INST_FROM_ACC_OID", promoBonusSdrCsdAccIdOid);
			instruction.put("MKK_INST_TO_ACC_OID", promoRuOwner.getBonusCsdAccIdOid());
			instruction.put("MKK_INST_ISINMIC_OID", promoIsinMicOid);
			instruction.put("MKK_INST_FROM_SUB_OID", serbestSubAccOid);
			instruction.put("MKK_INST_TO_SUB_OID", serbestSubAccOid);
			instruction.put("MKK_INST_CSD_PRIORITY", "1");
			instruction.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
			instruction.put("MKK_INST_MSG_ID_OID", msgOid);

			SP instSP = ServiceExecuter.execute(instruction);

			PromotionBonusDistribution promoBonusDist = new PromotionBonusDistribution();
			promoBonusDist.setBonusAmount(promoRuOwner.getAmount().multiply(promoBonusRatio).setScale(4, BigDecimal.ROUND_HALF_EVEN));
			promoBonusDist.setInstOid(instSP.getAsString("MKK_INST_OID"));
			promoBonusDist.setPromoRuOwner(promoRuOwner);
			session.save(promoBonusDist);

			promoRuOwner.setRemainder(promoRuOwner.getAmount().subtract(promoRuOwner.getAmount().multiply(promoBonusRatio)));
			promoRuOwner.setBonusFlag(PonConstants.BONUS_FLAG_HAYIR);
			session.update(promoRuOwner);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	private List<PromotionDef> getBonusPromotions() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PromotionDef> queryBonusDefList = session.createQuery("select promoDef from PromotionDef promoDef where promoDef.promotionType=:promoType and promoDef.bonusDate=to_date(:bonusDate, 'YYYYMMDD')");
			queryBonusDefList.setParameter("promoType", PonConstants.PROMOTION_TYPE_BONUS);
			queryBonusDefList.setParameter("bonusDate", new MKKDateTime(true).toDateString());
			
			return queryBonusDefList.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	private Iterator<PromotionRuOwner> getBonusOwnersListForOpenAccounts(String promotionReference) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder bonusOwnersQueryBuilder = new StringBuilder();
			bonusOwnersQueryBuilder.append("select promoRuOwner from PromotionRuOwner promoRuOwner, AccsInMbr aim ");
			bonusOwnersQueryBuilder.append(" where aim.account.objid = promoRuOwner.bonusCsdAccIdOid");
			bonusOwnersQueryBuilder.append("   and promoRuOwner.promotionReference = :reference ");
			bonusOwnersQueryBuilder.append("   and promoRuOwner.requestFlag = :requestFlag ");
			bonusOwnersQueryBuilder.append("   and promoRuOwner.bonusFlag = :bonusFlag ");
			bonusOwnersQueryBuilder.append("   and aim.account.accOpStat <> :accOpStat"); // NOT CLOSED !
			
			// Query definition for inner execution
			Query<PromotionRuOwner> queryBonusOwners = session.createQuery(bonusOwnersQueryBuilder.toString());
			queryBonusOwners.setParameter("requestFlag", PonConstants.PROMOTION_REQUEST_FLAG_TRUE);
			queryBonusOwners.setParameter("bonusFlag", PonConstants.BONUS_FLAG_EVET);
			queryBonusOwners.setParameter("reference", promotionReference);
			queryBonusOwners.setParameter("accOpStat", KSPConstants.KAPALI);
			
			return queryBonusOwners.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	private List<Object[]> getBonusOwnersListForClosedAccounts(String promotionReference) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder bonusOwnersQueryBuilder = new StringBuilder();
			bonusOwnersQueryBuilder.append("select promoRuOwner.registryOid, promoRuOwner.bonusMbrIdOid, promoRuOwner.bonusCsdAccIdOid, inv.registryNo, aim.mbrAccNo, aim.memberByMbrIdOid.mbrId ");
			bonusOwnersQueryBuilder.append("  from PromotionRuOwner promoRuOwner, AccsInMbr aim, Investor inv ");
			bonusOwnersQueryBuilder.append(" where aim.account.objid = promoRuOwner.bonusCsdAccIdOid");
			bonusOwnersQueryBuilder.append("   and inv.objid = promoRuOwner.registryOid");
			bonusOwnersQueryBuilder.append("   and promoRuOwner.promotionReference = :reference ");
			bonusOwnersQueryBuilder.append("   and promoRuOwner.requestFlag = :requestFlag ");
			bonusOwnersQueryBuilder.append("   and promoRuOwner.bonusFlag = :bonusFlag ");
			bonusOwnersQueryBuilder.append("   and aim.account.accOpStat = :accOpStat");
			
			// Query definition for inner execution
			Query<Object[]> resultSet = session.createQuery(bonusOwnersQueryBuilder.toString());
			resultSet.setParameter("requestFlag", PonConstants.PROMOTION_REQUEST_FLAG_TRUE);
			resultSet.setParameter("bonusFlag", PonConstants.BONUS_FLAG_EVET);
			resultSet.setParameter("reference", promotionReference);
			resultSet.setParameter("accOpStat", KSPConstants.KAPALI);
			
			return resultSet.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
	
}