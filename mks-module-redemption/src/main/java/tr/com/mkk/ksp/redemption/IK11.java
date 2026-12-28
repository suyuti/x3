package tr.com.mkk.ksp.redemption;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMKT_BANK_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_YAPILACAK_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RHNA_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RHNV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet;
import tr.com.mkk.ksp.redemption.orm.RehinDetay;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author merden
 *
 */
@Component(name = MksComponent.Redemption)
public class IK11 implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE_DIBS_ITFA_IK11_BATCH_PROCESS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK11_BATCH_PROCESS)
	public SP batchProcess(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuider = new StringBuilder();
            queryBuider.append("select o.objid from OdemeYapilacakKiymet o, IsinsMic im, SecClasses sc, SecType st ");
			queryBuider.append(" where trunc(o.mesajTarihi) = :today         ");
			queryBuider.append("   and o.opStat             = :opStat        ");
			queryBuider.append("   and o.isinMicOid         = im.objid       ");
			queryBuider.append("   and im.isin.detClassCode = st.secTypeCode ");
			queryBuider.append("   and st.secClassCodeOid   = sc.objid       ");
			queryBuider.append("   and sc.secClassCode      = 'DB'           ");
			
			Query<String> query = session.createQuery(queryBuider.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, RedemptionConstants.ODEME_YAPILACAK_KIYMET_GIRIS);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_TODAY  , new MKKDateTime(true).getTime());
			
			List<String> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (String recordOid : list) {
				spIn.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID, recordOid);
				spIn.setServiceName(MksServiceEnum.DIBS_ITFA_IK11_BATCH_UPDATE_ODEME_BILGILERI);
				ServiceExecuter.executeInNewTx(spIn);
				
				spIn.setServiceName(MksServiceEnum.DIBS_ITFA_IK11_BATCH_PROCESS_DETAIL);
				ServiceExecuter.executeBatchInNewTx(spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * SERVICE_DIBS_ITFA_IK11_BATCH_PROCESS_DETAIL
	 * 
	 * @param session
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK11_BATCH_PROCESS_DETAIL)
	public SP batchProcessDetail(SP spIn) throws KSPException {
		try {
			// Incoming params
			String odemeYapilacakKiymetOid = spIn.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);
			String msgIdOid                = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Session session = HibernateUtil.getSession();
			
			OdemeYapilacakKiymet odemeYapilacakKiymet = RedemptionUtil.getOdemeYapilacakKiymet(odemeYapilacakKiymetOid);
			odemeYapilacakKiymet.setTcmbRaporFlag(RedemptionConstants.TCMB_RAPOR_FLAG_TRUE);
			session.update(odemeYapilacakKiymet);
			session.flush();
			
			String isinMicOid = odemeYapilacakKiymet.getIsinMicOid();

			String logPrefix = String.format("batchProcessDetail : OdemeYapilicakKiymetOid [ %s ] IsinMicOid [ %s ] >> ", odemeYapilacakKiymetOid, isinMicOid);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " işlenmeye başlandı.");

			SP mkkBranchSP         = RedemptionUtil.call_ACCOUNT_GET_BANK_BRANCH(TAKASBANK_EFT_CODE, MKK_BANK_BRANCH_CODE);
			String mkkBranchOid    = mkkBranchSP.getAsString(PARAM_KEY_BANK_BRANCH_OID);
			String tvsEmktBankOid  = RedemptionUtil.call_ACCOUNT_GET_BANK_BY_EFT_CODE(TAKASBANK_EFT_CODE).getAsString(PARAM_KEY_BANK_OID);
			
			String currencyCodeOid = RedemptionUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(isinMicOid).getAsString(PARAM_KEY_CURR_CODE_OID);
			String currencyCode    = RedemptionUtil.getCurrencyCode(isinMicOid, currencyCodeOid);
			
			String rhnaOid         = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
			String rhnvOid         = RedemptionUtil.getSubAccountOidFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);
			
			String odemeYapilacakHesapNo = RedemptionUtil
					.call_MB_GET_CORRBANK_ACCOUNT_BY_ACC_CLASS_AND_EXCHANGE_CODE(KSPConstants.TAKASBANK_TAKAS_HAVUZ_HESABI, currencyCode)
					.getAsString(PARAM_KEY_ACCOUNT_NO);

			RedemptionUtil.call_UPDATE_ISINMIC_SEC_STAT(isinMicOid, KIYMET_MKK_GECICI_ISLM_YAPAMAZ, msgIdOid, false);
			MkkLogger.log(MkkLevel.INFO, logPrefix + "gecici islem yapamaz durumuna getirildi.");

			RedemptionUtil.call_CANCEL_WAITING_ONLY_INSTRUCTIONS(isinMicOid, msgIdOid);
			MkkLogger.log(MkkLevel.INFO, logPrefix + "talimatlar iptal edildi.");

			// Getting balance of isinMicOid except for TCMB
			SP balanceSP = new SP();
			balanceSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			balanceSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK11_GET_ISIN_BALANCE);
			balanceSP = ServiceExecuter.execute(balanceSP);

			int balanceCount = balanceSP.getSize(PARAM_KEY_BALANCE_LIST);
			MkkLogger.log(MkkLevel.INFO, logPrefix + " kıymet için bakiyeler çekildi. Toplam bakiye adedi : " + balanceCount);

			String balanceOid;
			String csdAccIdOid;
			String subAccIdOid;
			String addDefCodeOid;
			BigDecimal balance;
			String messageFormat = "%d. bakiye için OdemeBilgileri olusturuluyor... BalanceOid [ %s ]";
			
			List<SP> packagedSPList = new ArrayList<>();
			
			for (int i = 0; i < balanceCount; i++) {
				balanceOid    = balanceSP.getAsString(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_OBJID);
				csdAccIdOid   = balanceSP.getAsString(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_CSD_ACC_ID_OID);
				subAccIdOid   = balanceSP.getAsString(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_SUB_ACC_ID_OID);
				addDefCodeOid = balanceSP.getAsString(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_ADD_DEF_CODE_OID);
				balance       = balanceSP.get(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_BALANCE).toBigDecimal();
				
				MkkLogger.log(MkkLevel.INFO, logPrefix + String.format(messageFormat, (i+1), balanceOid));
				
				SP odemeSP = new SP();
				odemeSP.put(PARAM_KEY_ISIN_MIC_OID               , isinMicOid);
				odemeSP.put(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID , odemeYapilacakKiymetOid);
				odemeSP.put(PARAM_KEY_CSD_ACC_ID_OID             , csdAccIdOid);
				odemeSP.put(PARAM_KEY_SUB_ACC_ID_OID             , subAccIdOid);
				odemeSP.put(PARAM_KEY_BALANCE                    , balance);
				odemeSP.put(PARAM_KEY_ADD_DEF_CODE_OID           , addDefCodeOid);
				odemeSP.put(PARAM_KEY_EMKT_BANK_CODE_OID         , tvsEmktBankOid);
				odemeSP.put(PARAM_KEY_ODEME_YAPILACAK_HESAP_NO   , odemeYapilacakHesapNo);
				odemeSP.put(PARAM_KEY_MKK_BRANCH_OID             , mkkBranchOid);
				odemeSP.put(PARAM_KEY_RHNA_OID                   , rhnaOid);
				odemeSP.put(PARAM_KEY_RHNV_OID                   , rhnvOid);
				
				packagedSPList.add(odemeSP);
			}
			
			if (!packagedSPList.isEmpty()) {
				String msgFunctionOid  = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				int packageSize        = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("IK11_PACKAGE_SIZE", "100").getKeyValue());
				
				PackageUtil.doPackaging(packagedSPList, packageSize, spIn, msgFunctionOid, JMSConstants.WEBLOGIC_JMS_REDEMPTION_QUEUENAME, MksServiceEnum.DIBS_ITFA_IK11_PACKAGE_PROCESS, true);
				
				MkkLogger.log(MkkLevel.INFO, String.format("%s kayıtlar paketlendi ve işlenme üzere kuyruklara yönlendirildi. Toplam kayıt sayısı [ %d ]", logPrefix, packagedSPList.size()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK11_PACKAGE_PROCESS)
	public SP packageProcess(SP spIn) throws KSPException {
		
		String packageOid = spIn.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);
		String logPrefix = String.format("IK11.packageProcess : MessageOid [ %s ] PackageOid [ %s ] >> ", spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID), packageOid);
		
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
			executeSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK11_BATCH_PROCESS_ODEME_DETAIL);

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
	 * SERVICE_DIBS_ITFA_IK11_BATCH_PROCESS_ODEME_DETAIL
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK11_BATCH_PROCESS_ODEME_DETAIL)
	public SP processOdemeBilgileri(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			// Incoming params
			String tvsBankCodeOid = spIn.getAsString(PARAM_KEY_EMKT_BANK_CODE_OID);
			String oykOid         = spIn.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);
			String isinMicOid     = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String csdAccIdOid    = spIn.getAsString(PARAM_KEY_CSD_ACC_ID_OID);
			String subAccOid      = spIn.getAsString(PARAM_KEY_SUB_ACC_ID_OID);
			String addDefCodeOid  = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			BigDecimal balance    = spIn.get(PARAM_KEY_BALANCE).toBigDecimal();

			OdemeBilgileri odemeBilgileri = new OdemeBilgileri();
			odemeBilgileri.setRefNo               (RedemptionUtil.generateReferenceNo(RedemptionConstants.SEQUENCE_ODEME_BILGILERI));
			odemeBilgileri.setIsinMicOid          (isinMicOid);
			odemeBilgileri.setOdemeYapilacakKiymet(session.get(OdemeYapilacakKiymet.class, oykOid));
			odemeBilgileri.setCsdAccIdOid         (csdAccIdOid);
			odemeBilgileri.setSubAccountOid       (subAccOid);
			odemeBilgileri.setNominal             (balance);
			odemeBilgileri.setSecAddDefCodeOid    (addDefCodeOid);

			SP spAccount = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(csdAccIdOid);
			SP spMember  = RedemptionUtil.call_ACCOUNT_GET_MEMBER("", spAccount.getAsString(PARAM_KEY_MEMBER_ID_OID));

			String mbrTypeCode  = spMember.getAsString(PARAM_KEY_MBR_TYPE_CODE);
			String mbrClassCode = spMember.getAsString(PARAM_KEY_MBR_CLASS_CODE);
			String bankCodeOid  = spMember.getAsString(PARAM_KEY_EMKT_BANK_CODE_OID);

			if (BANKA.equals(mbrTypeCode) || KATILIM_BANKASI.equals(mbrTypeCode) || (DIGER.equals(mbrClassCode) && TAKAS.equals(mbrTypeCode))) {
				odemeBilgileri.setOpStat(RedemptionConstants.ODEME_BILGILERI_ONAY);
				odemeBilgileri.setCommissionDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
			}
			else if (!StringUtils.equals(tvsBankCodeOid, bankCodeOid) && mbrTypeCode.equals(YMSK)) {
				odemeBilgileri.setOpStat(RedemptionConstants.ODEME_BILGILERI_ONAY);
			}
			else
				odemeBilgileri.setOpStat(RedemptionConstants.ODEME_BILGILERI_GIRIS);

			if ((mbrClassCode.equals(DIGER) && (mbrTypeCode.equals(TAKAS)))) {
				odemeBilgileri.setBankOid(bankCodeOid);
				odemeBilgileri.setOdemeYapilacakHesapNo("0");
			}
			else if (mbrClassCode.equals(ARACI_KURULUS) && ((mbrTypeCode.equals(BANKA)) || mbrTypeCode.equals(KATILIM_BANKASI))) {
				if (null != bankCodeOid) {
					odemeBilgileri.setBankOid(bankCodeOid);
					odemeBilgileri.setOdemeYapilacakHesapNo("0");
				}
				else {
					odemeBilgileri.setBankOid(tvsBankCodeOid);
					odemeBilgileri.setOdemeYapilacakHesapNo(spIn.getAsString(PARAM_KEY_ODEME_YAPILACAK_HESAP_NO));
				}
			}
			else if (mbrClassCode.equals(ARACI_KURULUS) && mbrTypeCode.equals(YMSK)) {
				if (StringUtils.equals(tvsBankCodeOid, bankCodeOid)) {
					odemeBilgileri.setBankOid(tvsBankCodeOid);
					odemeBilgileri.setOdemeYapilacakHesapNo(spIn.getAsString(PARAM_KEY_ODEME_YAPILACAK_HESAP_NO));
				}
				else {
					odemeBilgileri.setBankOid(bankCodeOid);
					odemeBilgileri.setOdemeYapilacakHesapNo("0");
				}
			}
			else {
				odemeBilgileri.setBankOid(tvsBankCodeOid);
				odemeBilgileri.setOdemeYapilacakHesapNo(spIn.getAsString(PARAM_KEY_ODEME_YAPILACAK_HESAP_NO));
			}

			odemeBilgileri.setBankBranchOid(spIn.getAsString(PARAM_KEY_MKK_BRANCH_OID));
			session.save(odemeBilgileri);
			session.flush();

			if (spIn.getAsString(PARAM_KEY_RHNA_OID).equals(subAccOid) || spIn.getAsString(PARAM_KEY_RHNV_OID).equals(subAccOid)) {

				SP spRhn = RedemptionUtil.call_RT_FIND_ACCOUNT_RELATED_PL_LIST(csdAccIdOid, isinMicOid, addDefCodeOid);
				int rehinCount = spRhn.getSize(PARAM_KEY_TABLE);
				
				MkkLogger.log(MkkLevel.INFO, 
						String.format("processOdemeBilgileri : OdemeYapilicakKiymetOid [ %s ] IsinMicOid [ %s ] CsdAccIdOid [ %s ] SubAccIdOid [ %s ] AddDefCodeOid [ %s ] >> rehin detay olusturuluyor. Toplam kayıt sayısı : %d"
						, oykOid, isinMicOid, csdAccIdOid , subAccOid, addDefCodeOid, rehinCount));	
				
				SP rehinDetaySP = new SP();
				for (int j = 0; j < rehinCount; j++) {
					rehinDetaySP.put(PARAM_KEY_OBJID         , odemeBilgileri.getObjid());
					rehinDetaySP.put(PARAM_KEY_AMOUNT        , spRhn.get(PARAM_KEY_TABLE, j, PARAM_KEY_AMOUNT).toBigDecimal());
					rehinDetaySP.put(PARAM_KEY_MEMBER_ID_OID , spRhn.getAsString(PARAM_KEY_TABLE, j, PARAM_KEY_SENDER_MEMBER));
					rehinDetaySP.put(PARAM_KEY_CSD_ACC_ID_OID, spRhn.getAsString(PARAM_KEY_TABLE, j, PARAM_KEY_SENDER_ACCOUNT));
					rehinDetaySP.put(PARAM_KEY_PL_LIST_OID   , spRhn.getAsString(PARAM_KEY_TABLE, j, PARAM_KEY_PL_LIST_OID));
					
					rehinDetaySP.setServiceName(MksServiceEnum.DIBS_ITFA_IK11_CREATE_REHIN_DETAY);
					ServiceExecuter.execute(rehinDetaySP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * SERVICE_DIBS_ITFA_IK11_BATCH_UPDATE_ODEME_BILGILERI
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK11_BATCH_UPDATE_ODEME_BILGILERI)
	public SP updateOdemeBilgileri(SP spIn) throws KSPException {
		
		String oykOid = spIn.getAsString(PARAM_KEY_ODEME_YAPILACAK_KIYMET_OID);
		
		StringBuilder deleteRehinDetayStmtBuilder = new StringBuilder();
		deleteRehinDetayStmtBuilder.append("update dibs_itfa_rehin_detaylari     ");
		deleteRehinDetayStmtBuilder.append("   set record_status = 'D'           ");
		deleteRehinDetayStmtBuilder.append(" where record_status = 'A'           ");
		deleteRehinDetayStmtBuilder.append("   and dibs_odeme_bilgileri_oid in ( select objid from dibs_odeme_bilgileri where record_status = 'A' and odeme_yap_kiymet_oid = ? ) ");
		
		// Deleting old dibs_itfa_rehin_detaylari records
		deleteOldRecords(deleteRehinDetayStmtBuilder.toString(), oykOid, "dibs_itfa_rehin_detaylari");
		
		StringBuilder deleteOdemeBilgileriStmtBuilder = new StringBuilder();
		deleteOdemeBilgileriStmtBuilder.append("update dibs_odeme_bilgileri      ");
		deleteOdemeBilgileriStmtBuilder.append("   set record_status = 'D'       ");
		deleteOdemeBilgileriStmtBuilder.append(" where record_status = 'A'       ");
		deleteOdemeBilgileriStmtBuilder.append("   and odeme_yap_kiymet_oid = ?  ");
		
		// Deleting old dibs_odeme_bilgileri records
		deleteOldRecords(deleteOdemeBilgileriStmtBuilder.toString(), oykOid, "dibs_odeme_bilgileri");
		
		return null;
	}
	
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK11_GET_ISIN_BALANCE)
	public SP getIsinBalance(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			String isinMicOid    = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String tcmbMemberOid = new MemberModel().findByMbrId(TCMB_CODE).getObjid();
			
			// Getting balance of isinMicOid except for TCMB
			StringBuilder balanceQueryBuilder = new StringBuilder();
			balanceQueryBuilder.append("select b from Balance b           ");
			balanceQueryBuilder.append(" where b.isLast = 'E'             ");
			balanceQueryBuilder.append("   and b.balance > 0              ");
			balanceQueryBuilder.append("   and b.mbrIdOid  <> :mbrIdOid   ");
			balanceQueryBuilder.append("   and b.isinMicOid = :isinMicOid ");
			
			@SuppressWarnings("unchecked")
			Query<Balance> balanceQuery = session.createQuery(balanceQueryBuilder.toString());
			balanceQuery.setReadOnly(true);
			balanceQuery.setParameter(QUERY_PARAM_MBR_ID_OID  , tcmbMemberOid);
			balanceQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			
			List<Balance> balanceList = balanceQuery.list();
			
			int i = 0;
			for (Balance balance : balanceList) {
				spOut.put(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_OBJID            , balance.getObjid());
				spOut.put(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_CSD_ACC_ID_OID   , balance.getAccountOid());
				spOut.put(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_SUB_ACC_ID_OID   , balance.getSubAccountOid());
				spOut.put(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_ADD_DEF_CODE_OID , balance.getAddDefCodeOid());
				spOut.put(PARAM_KEY_BALANCE_LIST, i, PARAM_KEY_BALANCE          , balance.getBalance());
				
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK11_CREATE_REHIN_DETAY)
	public SP createRehinDetay(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			RehinDetay rehinDetay = new RehinDetay();
			rehinDetay.setOdemeBilgileri(session.get(OdemeBilgileri.class, spIn.getAsString(PARAM_KEY_OBJID)));
			rehinDetay.setRehinTutari   (spIn.get(PARAM_KEY_AMOUNT).toBigDecimal());
			rehinDetay.setCsdAccIdOid   (spIn.getAsString(PARAM_KEY_CSD_ACC_ID_OID));
			rehinDetay.setMbrIdOid      (spIn.getAsString(PARAM_KEY_MEMBER_ID_OID));
			rehinDetay.setPlListOid     (spIn.getAsString(PARAM_KEY_PL_LIST_OID));
			
			session.save(rehinDetay);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	private void deleteOldRecords(String updateStatementStr, String oykOid, String desc) throws KSPException {
		try (Connection connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
		        PreparedStatement preStatement = connection.prepareStatement(updateStatementStr);) {

			preStatement.setString(1, oykOid);
			int updatedRecordCount = preStatement.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, String.format("%s : OdemeYapilicakKiymetOid [ %s ] >> [ %d ] kayıt silinmiştir.", desc, oykOid, updatedRecordCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}