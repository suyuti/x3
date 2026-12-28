package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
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
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PromotionInvList;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
@Component(name = MksComponent.Pon)
public class HA38CSV {

	/**
	 * HA38 promotion inv list insertion
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HA38CSV_PROCESS_ORDER)
	public SP processOrder(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = null;
		CsvReader csv = null;
		String msgIdOid = "";
		
		try {
			msgIdOid = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			String addDefCodeOid = ServiceExecuter
					.execute(new SP().put("ADD_DEF_CODE", KSPConstants.EK_TANIM_ACIK).setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF))
					.getAsString("ADD_DEF_OID");

			String errorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid();

			csv.readRecord();
			String promotionReference = csv.get(1);
			String promotionType = csv.get(2);
			csvRow = csv.getRawRecord();

			String promoRefType = promotionReference + promotionType;

			while (csv.readRecord()) {
				String referansNo = csv.get(1);
				String promosyonTipi = csv.get(2);
				if (!StringUtils.equals(promoRefType, referansNo + promosyonTipi))
					throw new KSPException(ErrorConstants.HA62_errorCode, "");
			}

			SP promotionSP;
			try {
				promotionSP = PonUtil.getPromotionDefs(promotionReference, promotionType);
				if (!promotionSP.getAsString("OP_STAT").equals(PonConstants.OP_STAT_ACCEPT_CONFIRM))
					throw new KSPException(ErrorConstants.HA63_errorCode, "");
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.HA63_errorCode, "");
			}

			if (promotionSP.existsAndNotBlank("HOLD_END_DATE")
					&& !(MKKDateTimeUtil.isGreaterThanOrEqualToDate(MKKDateTimeUtil.addDays(new MKKDateTime(promotionSP.getAsString("HOLD_END_DATE")), -1), new MKKDateTime(true))))
				throw new KSPException(ErrorConstants.HA39_errorCode, "Elde tutma bitiş tarihinden bir iş günü öncesine kadar CSV okutulabilir.");

			csv = CsvReader.parse(csvStr);
			HashMap<String, String> map = new HashMap<>();
			
			SP messageSP = new SP();
			messageSP.putAll(spin, new String[] { 
					KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
					KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
					KSPConstants.MESSAGE_PARAM_SENDER_USER,
					KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
					KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE,
					KSPConstants.MESSAGE_PARAM_TYPE,
					KSPConstants.MESSAGE_PARAM_PURPOSE,
					KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID});
			
			String orderIdx = "";
			String referansNo = "";
			String promosyonTipi = "";
			String mkkSicilNo = "";
			String tcKimlikNo = "";
			String vergiNo = "";
			String registryNoOid = "";
			BigDecimal adet;
			SP invSp;
			SP orderSP;
			int index = 0;
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HA38_PACKAGE_SIZE", "50").getKeyValue());
			List<SP> packagedList = new ArrayList<>();
			while (csv.readRecord()) {
				csvRow = csv.getRawRecord();
				orderIdx = csv.get(0);
				referansNo = csv.get(1);
				promosyonTipi = csv.get(2);
				mkkSicilNo = csv.get(3);
				tcKimlikNo = csv.get(4);
				vergiNo = csv.get(5);
				adet = new BigDecimal(csv.get(6));

				try {
					invSp = getRegistryNoOid(mkkSicilNo, tcKimlikNo, vergiNo);
					
					registryNoOid = invSp.getAsString("INV_OID");
					String key = promoRefType + registryNoOid;
					if (!map.containsKey(key))
						map.put(key, registryNoOid);
					else
						throw new KSPException(ErrorConstants.HA66_errorCode, "Mükerrer yatırımcı girişi yapılamaz.");
					
					orderSP = new SP();
					orderSP.put("REGISTRY_NO_OID", registryNoOid);
					orderSP.put("FOREIGN_FLAG", invSp.getAsString("FOREIGN_FLAG"));
					orderSP.put("GERCEK_TUZEL", invSp.getAsString("GERCEK_TUZEL"));
					orderSP.put("REGISTRY_NO", invSp.getAsString("REG_NO"));
					orderSP.put("HOLD_START_DATE", MKKDateTimeUtil.addDays(new MKKDateTime(promotionSP.getAsString("HOLD_START_DATE")), -1).toString());
					orderSP.put("ISIN_MIC_OID", promotionSP.getAsString("ISIN_MIC_OID"));
					orderSP.put("PROMOTION_INV_TYPES", promotionSP.getAsString("PROMOTION_INV_TYPES"));
					orderSP.put("ADD_DEF_CODE_OID", addDefCodeOid);
					orderSP.put("ERROR_CODE_OID", errorCodeOid);
					orderSP.put("ORDER_INDEX", orderIdx);
					orderSP.put("REFERANS_NO", referansNo);
					orderSP.put("PROMOTION_TYPE", promosyonTipi);
					orderSP.put("MKK_INVESTOR_NO", mkkSicilNo);
					orderSP.put("MERNIS_NO", tcKimlikNo);
					orderSP.put("TAX_NO", vergiNo);
					orderSP.put("AMOUNT", adet);
					orderSP.put("FROM_CSV", "true");
					orderSP.put("CSV_ROW", csvRow);
					packagedList.add(index++, orderSP);
				}
				catch (Exception e) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIdx, csvRow, e);
				}
			}
			
			if (!packagedList.isEmpty())
				PackageUtil.doPackaging(packagedList, packageSize, messageSP, spin.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID), JMSConstants.WEBLOGIC_JMS_PON_QUEUE, MksServiceEnum.HA38_PACKAGE_PROCESS, true);

			PonUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.", true);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, "1", (StringUtils.isBlank(csvRow) ? "HA38CSV-Genel Hata!" : csvRow), e);
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		
		return outSP;
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.HA38_PACKAGE_PROCESS)
	public SP processPackages(SP spIn) throws KSPException {
		SP outSP = new SP();
		String logPrefix = "";
		try {
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String packageId = spIn.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "HA38CSV : processPackages >> MessageId[ " + msgIdOid + " ], PackageId[ " + packageId + " ] >> ";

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
			String csvRow = "";
			String orderIndex = "";
			for (SP executeSP : packageListSP) {
				executeSP.putAll(spIn);
				executeSP.setServiceName(MksServiceEnum.HA38_INSERT_PROMOTION_INVS);
				csvRow = executeSP.getAsString("CSV_ROW");
				orderIndex = executeSP.getAsString("ORDER_INDEX");
				try {
					ServiceExecuter.executeInNewTx(executeSP);
					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, csvRow, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " hata aldı, order_index: " + orderIndex + " csv_row: " + csvRow + " >>> Hata: " + e.getMessage());
					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, csvRow, e);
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

	@MksService(serviceName = MksServiceEnum.HA38_INSERT_PROMOTION_INVS)
	public SP insertPromotionInv(SP spin) throws KSPException {
		try {
			String promotionReference = spin.getAsString("REFERANS_NO");
			String promotionType = spin.getAsString("PROMOTION_TYPE");
			String registryNoOid = spin.getAsString("REGISTRY_NO_OID");
			
			if(isPromotionInvList(promotionReference, promotionType, registryNoOid))
				throw new KSPException(ErrorConstants.HA66_errorCode, "Mükerrer yatırımcı girişi yapılamaz.");
			
			Session session = HibernateUtil.getSession();

			BigDecimal adet = spin.get("AMOUNT").toBigDecimal();

			SP senderMemberValidSP = new SP();
			senderMemberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberValidSP.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
			senderMemberValidSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			senderMemberValidSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			senderMemberValidSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			senderMemberValidSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			senderMemberValidSP.put("MIC_CODE", KSPConstants.MICS_XIST);
			SP senderMemberValidSPout = ServiceExecuter.execute(senderMemberValidSP);
			senderMemberValidSP.putAll(senderMemberValidSPout);

			SP balanceSP = new SP();
			balanceSP.put("ADD_DEF_CODE_OID", spin.getAsString("ADD_DEF_CODE_OID"));
			balanceSP.put("HOLD_START_DATE", spin.getAsString("HOLD_START_DATE"));
			balanceSP.put("ISIN_MIC_OID", spin.getAsString("ISIN_MIC_OID"));
			balanceSP.put("REGISTRY_NO", spin.getAsString("REGISTRY_NO"));
			balanceSP.setServiceName(MksServiceEnum.HA38_FIND_PROMOTION_BALANCE);

			BigDecimal balanceAmount = ServiceExecuter.executeInNewTx(balanceSP).get("AMOUNT").toBigDecimal();
			String errorCodeOid = spin.getAsString("ERROR_CODE_OID");
			if (adet.compareTo(balanceAmount) < 0)
				errorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants.HA36_errorCode).getObjid();
			
			if (adet.compareTo(balanceAmount) > 0) 
				errorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants.HA37_errorCode).getObjid();
			
			if (!StringUtils.contains(spin.getAsString("PROMOTION_INV_TYPES"), spin.getAsString("FOREIGN_FLAG") + spin.getAsString("GERCEK_TUZEL")))
				errorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants.HA38_errorCode).getObjid();

			PromotionInvList pl = new PromotionInvList();
			pl.setAmount(spin.get("AMOUNT").toBigDecimal());
			if (!errorCodeOid.equals(""))
				pl.setErrorCodeOid(errorCodeOid);
			pl.setMsgSeqNo(spin.get("ORDER_INDEX").toBigDecimal());
			pl.setPromotionReference(promotionReference);
			pl.setPromotionType(promotionType);
			pl.setRegistryNoOid(registryNoOid);
			
			session.save(pl);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	// HA38_FIND_PROMOTION_BALANCE
	@MksService(serviceName = MksServiceEnum.HA38_FIND_PROMOTION_BALANCE)
	public SP getBalance(SP spin) throws KSPException {
		BigDecimal amount = new BigDecimal(0);
		ResultSet result = null;
		Connection conn = null;
		PreparedStatement pre = null;
		SP spout = new SP();
		try {
			String sql = "SELECT A.REGISTRY_NO, SUM(B.BALANCE_ACC_OWNER * A.ACC_PARTNER_PCT / 100) BALANCE " +
					"FROM VERA.ACCOUNT_IDENTITIES A, VERA.BALANCES_ACC B " +
					"WHERE     B.ADD_DEF_OID = ? " +
					"AND A.ACC_OID = B.ACC_OID " +
					"AND A.RECORD_STATUS = 'A' " +
					"AND DATE_OID = ?  " +
					"AND B.ISIN_MIC_OID = ?  " +
					"AND A.REGISTRY_NO = ?   " +
					"GROUP BY A.REGISTRY_NO";

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			pre = conn.prepareStatement(sql);
			pre.setString(1, spin.getAsString("ADD_DEF_CODE_OID"));
			pre.setInt(2, spin.get("HOLD_START_DATE").toInteger());
			pre.setString(3, spin.getAsString("ISIN_MIC_OID"));
			pre.setInt(4, spin.get("REGISTRY_NO").toInteger());
			result = pre.executeQuery();
			try {
				if (result.next())
					amount = result.getBigDecimal("BALANCE");
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				amount = new BigDecimal(0);
			}
			spout.put("AMOUNT", amount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pre);
			JdbcUtil.close(conn);
		}
		return spout;
	}	
	
	private SP getRegistryNoOid(String mkkSicilNo, String tcKimlikNo, String vergiNo) throws KSPException {
		boolean isMkkSicilNo = false;
		boolean isTcKimlikNo = false;
		boolean isVergiNo = false;

		if (StringUtils.isNotBlank(mkkSicilNo))
			isMkkSicilNo = true;

		if (StringUtils.isNotBlank(tcKimlikNo))
			isTcKimlikNo = true;

		if (StringUtils.isNotBlank(vergiNo))
			isVergiNo = true;

		if ((isMkkSicilNo && isTcKimlikNo) || (isMkkSicilNo && isVergiNo) || (isTcKimlikNo && isVergiNo))
			throw new KSPException(ErrorConstants.HA40_errorCode, "MKK Sicil No/TC Kimlik No/Vergi No alanlarından sadece bir tanesi girilmelidir.");

		if (isMkkSicilNo) {
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			invSp.put("CRI_REG_NO", mkkSicilNo);
			invSp.put("INV_STAT", KSPConstants.HEPSI);
			invSp = ServiceExecuter.execute(invSp);

			if (invSp.isEmpty() || invSp.getAsString("INV_STAT").equals(KSPConstants.PASIF))
				throw new KSPException(ErrorConstants.HA33_errorCode, "MKK Sicil No MKS'de tanımlı değil.");

			return invSp;
		}
		else if (isTcKimlikNo) {
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
			invSp.put("MERNIS", tcKimlikNo);
			invSp.put("INV_STAT", KSPConstants.HEPSI);
			invSp = ServiceExecuter.execute(invSp);

			if (invSp.isEmpty() || invSp.getAsString("INV_STAT").equals(KSPConstants.PASIF))
				throw new KSPException(ErrorConstants.HA34_errorCode, "TC Kimlik No, MKS'de tanımlı değil.");

			return invSp;
		}
		else if (isVergiNo) {
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_TAX_NO);
			invSp.put("TAX_NO", vergiNo);
			invSp.put("INV_STAT", KSPConstants.HEPSI);
			invSp = ServiceExecuter.execute(invSp);

			if (invSp.isEmpty() || invSp.getAsString("INV_STAT").equals(KSPConstants.PASIF))
				throw new KSPException(ErrorConstants.HA35_errorCode, "Vergi No, MKS'de tanımlı değil.");

			return invSp;
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	private boolean isPromotionInvList(String promotionReference, String promotionType, String registryNoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PromotionInvList> query = session.createQuery("select pl from PromotionInvList pl where pl.promotionReference=:promotionReference and pl.promotionType = :promotionType and pl.registryNoOid=:registryNoOid");
			query.setParameter("promotionReference", promotionReference);
			query.setParameter("promotionType", promotionType);
			query.setParameter("registryNoOid", registryNoOid);
			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
}