package tr.com.mkk.ksp.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_PORTFOY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_PORTFOY_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BP_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CCP_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_II_POOL_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAVB_PREF;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETT_TYPE;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.orm.NotifOperation;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.IiCiSettlementDc;
import tr.com.mkk.ksp.trade.orm.IiSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class AS116 implements KSPConstants {

	private static final String PARAM_KEY_INT_INST_CODE = "intInstCode";

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.AS_AS116_NETTING_BATCH_PROCESS)
	public SP packageInvSettlementDC(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			String settlementType 	= spIn.getAsString(PARAM_KEY_SETTLEMENT_TYPE);
			String processType 		= spIn.existsAndNotBlank(PARAM_KEY_PROCESS_TYPE) ? spIn.getAsString(PARAM_KEY_PROCESS_TYPE) 	: "N";
			String settlementDate 	= spIn.existsKey(PARAM_KEY_SETTLEMENT_DATE) 	 ? spIn.getAsString(PARAM_KEY_SETTLEMENT_DATE)  : getSettlementDate(processType, settlementType);

			if (StringUtils.isBlank(settlementDate)) {
				throw new KSPException(ErrorConstants.AS031_errorCode, "Takas tarihi bulunmamaktadır.");
			}

			String opDate = new MKKDateTime(true).toDateString();

			MkkLogger.log(MkkLevel.INFO, String.format("AS116 >> BATCH PROCESS %s OP_DATE : %s SETTLEMENT DATE : %s SETTLEMENT TYPE : %s", processType, opDate, settlementDate, settlementType));

			HashMap<String, String> cacheAKHavuz 			= new HashMap<>();
			HashMap<String, String> cacheAKNccpHavuz 		= new HashMap<>();
			HashMap<String, String> cacheHatasizAK 			= TradeUtil.getHatasizAK();
			HashMap<String, String> cacheTavbPreferences 	= TradeUtil.getTAVBPreferences();
			HashMap<String, String> cacheRPNCHavuz 			= new HashMap<>();
			HashMap<String, String> cacheMKTRHavuz 			= new HashMap<>();
			HashMap<String, String> cacheSKPHavuz 			= new HashMap<>();
			HashMap<String, String> cacheSKOHavuz 			= new HashMap<>();


			if (SETTLEMENT_TYPE_NET.equals(settlementType) || SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				cacheAKHavuz 	 = TradeUtil.getAKHavuz(AK_TAKAS_HAVUZ_HESABI);
				cacheAKNccpHavuz = TradeUtil.getAKHavuz(AK_NCCP_TAKAS_HAVUZ_HESABI);
			}
			else if (SETTLEMENT_TYPE_REPO.equals(settlementType)) {
				cacheAKHavuz 	 = TradeUtil.getAKHavuz(REPO_AK_TAKAS_HAVUZ_HESABI);
				cacheRPNCHavuz 	 = TradeUtil.getAKHavuz(RP_NCCP_TAKAS_HAVUZ_HESABI);				
			}else if (SETTLEMENT_TYPE_MKTR.equals(settlementType)) {
				cacheMKTRHavuz 	 = TradeUtil.getAKHavuz(MKTR_NCCP_TAKAS_HAVUZ_HESABI);
				cacheAKHavuz     = TradeUtil.getAKHavuz(MKTR_AK_TAKAS_HAVUZ_HESABI);			
			}else if (SETTLEMENT_TYPE_SKP.equals(settlementType)) {
				cacheSKPHavuz 	 = TradeUtil.getAKHavuz(SKP_NCCP_TAKAS_HAVUZ_HESABI);
				cacheAKHavuz     = TradeUtil.getAKHavuz(SKP_AK_TAKAS_HAVUZ_HESABI);			
			}else if (SETTLEMENT_TYPE_SKO.equals(settlementType)) {
				cacheSKPHavuz 	 = TradeUtil.getAKHavuz(SKO_NCCP_TAKAS_HAVUZ_HESABI);
				cacheAKHavuz     = TradeUtil.getAKHavuz(SKO_AK_TAKAS_HAVUZ_HESABI);			
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select invSettDc.isinMicOid,                                                                                     ");
			queryBuilder.append("          invSettDc.iiMbrIdOid,                                                                                     ");
			queryBuilder.append("          invSettDc.ccpFlag,                                                                                        ");
			queryBuilder.append("          invSettDc.settlementDate,                                                                                 ");
			queryBuilder.append("          invSettDc.bpFlag                                                                                          ");
			queryBuilder.append("     from InvSettlementDc invSettDc                                                                                 ");
			queryBuilder.append("    where invSettDc.opStat = :opStat                                                                                ");
			queryBuilder.append("      and invSettDc.settlementType = :settType                                                                      ");
			queryBuilder.append("      and invSettDc.settlementDate = to_date(:settlementDate,'YYYYMMDD')                                            ");
			queryBuilder.append(" group by invSettDc.isinMicOid, invSettDc.iiMbrIdOid, invSettDc.ccpFlag, invSettDc.settlementDate, invSettDc.bpFlag ");

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, 		KSPConstants.ACTIVE);
			query.setParameter(QUERY_PARAM_SETT_TYPE, 		settlementType);
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, settlementDate);

			List<Object[]> list 	= query.list();
			List<SP> listPackage 	= new ArrayList<>();

			boolean isSettlementDateExist = spIn.existsKey(PARAM_KEY_SETTLEMENT_DATE) && StringUtils.isNotEmpty(settlementDate);

			MkkLogger.log(MkkLevel.INFO, String.format("AS116 >> BATCH PROCESS SETTLEMENT DATE : %s, SETTLEMENT TYPE : %s, NETLESTIRILECEK KAYIT SAYISI : %d", settlementDate, settlementType, list.size()));

			String ccpFlag 	= "";
			String mbrIdOid = "";
			String bpFlag = "";
			SP packageSP 	= new SP();
			for (int index = 0; index < list.size(); ++index) {

				Object[] row 	= list.get(index);
				mbrIdOid 		= String.valueOf(row[1]);
				ccpFlag 		= String.valueOf(row[2]);
				bpFlag			= Tools.defaultEmptyIfNull(row[4]);

				Member member 	= CacheHelper.getCacheByOid(mbrIdOid, Member.class);
				String mbrId 	= member.getMbrId();

				packageSP.put(PARAM_KEY_ISIN_MIC_OID, 			String.valueOf(row[0]));
				packageSP.put(PARAM_KEY_MEMBER_OID, 			mbrIdOid			  );
				packageSP.put(PARAM_KEY_CCP_FLAG, 				ccpFlag				  );
				packageSP.put(PARAM_KEY_SETTLEMENT_TYPE, 		settlementType		  );
				packageSP.put(PARAM_KEY_SETTLEMENT_DATE, 		String.valueOf(row[3]));
				packageSP.put(PARAM_KEY_INT_INST_CODE, 			member.getMbrId()	  );
				packageSP.put(PARAM_KEY_MSG_SEQ_NO, 			index				  );
				packageSP.put(PARAM_KEY_SETTLEMENT_DATE_EXIST, 	isSettlementDateExist );
				packageSP.put(PARAM_KEY_BP_FLAG, 				bpFlag 				  );

				String poolAccount = "";
				
				if (StringUtils.equals(ccpFlag, TradeConstants.CCP) && cacheAKHavuz.containsKey(mbrId))
					poolAccount = String.valueOf(cacheAKHavuz.get(mbrId));
				else if (cacheAKNccpHavuz.containsKey(mbrId))
					poolAccount = String.valueOf(cacheAKNccpHavuz.get(mbrId));
				else if(cacheRPNCHavuz.containsKey(mbrId))
					poolAccount = String.valueOf(cacheRPNCHavuz.get(mbrId));
				else if(cacheMKTRHavuz.containsKey(mbrId))
					poolAccount = String.valueOf(cacheMKTRHavuz.get(mbrId));
				else if(cacheSKPHavuz.containsKey(mbrId))
					poolAccount = String.valueOf(cacheSKPHavuz.get(mbrId));
				else if(cacheSKOHavuz.containsKey(mbrId))
					poolAccount = String.valueOf(cacheSKOHavuz.get(mbrId));

				packageSP.put(PARAM_KEY_II_POOL_ACCOUNT, poolAccount);

				String stockBrokerPortfolio = "";
				boolean stockBrokerOpStat = false;
				if (cacheHatasizAK.containsKey(mbrId)) {
					stockBrokerPortfolio = String.valueOf(cacheHatasizAK.get(mbrId));
					stockBrokerOpStat = true;
				}

				packageSP.put(PARAM_KEY_AK_PORTFOY, 	stockBrokerPortfolio);
				packageSP.put(PARAM_KEY_AK_PORTFOY_STAT, stockBrokerOpStat);

				String tavbPref = TradeConstants.MBR_TAVB_PREFERENCE_1;
				if (cacheTavbPreferences.containsKey(mbrId))
					tavbPref = String.valueOf(cacheTavbPreferences.get(mbrId));

				packageSP.put(PARAM_KEY_TAVB_PREF, tavbPref);

				listPackage.add(index, new SP().putAll(packageSP));

				packageSP.clear();
			}

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(TradeConstants.GENERAL_PARAM_AS116_NETTING_PACKAGE_SIZE, "50").getKeyValue());

			if (!listPackage.isEmpty()) {
				SP parameterSP = getParams(settlementType, spIn);
				PackageUtil.doPackaging(listPackage, packageSize, parameterSP, spIn.getAsString(PARAM_KEY_MSG_FUNCTION_OID), JMSConstants.WEBLOGIC_JMS_TRADE_QUEUE,
				        MksServiceEnum.AS_AS116_PROCESS_INV_SETTLEMENT_DC, true);
			}

			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			spOut.put(PARAM_KEY_RUN_DESC, String.format("AS116 %s başarılı bitmistir. Batch işlem tarihi : %s Paketlenecek kayıt sayısı: %d", processType, opDate, list.size()));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/*
	 * NetleÅŸtirme iÃ§in gerekli parametreleri toplar
	 */
	public static SP getParams(String settlementType, SP spIn) throws KSPException {
		SP parameterSP = new SP();
		try {
			MkkLogger.log(MkkLevel.INFO, "AS116 >> get parameters start:" + new MKKDateTime(false).toTimeString(":"));
			SP spSubACC = new SP();
			spSubACC.put("subAccOidSerbest", new SubAccountModel().findBySubAccCode(SERBEST).getObjid());
			spSubACC.put("subAccOidTav", new SubAccountModel().findBySubAccCode(TAV).getObjid());
			spSubACC.put("subAccOidRpbl", new SubAccountModel().findBySubAccCode(REPO_PAY_BLOKAJ_ALT_HESABI).getObjid());
			spSubACC.put("subAccOidMrbl", new SubAccountModel().findBySubAccCode(REPO_TAKAS_BLOKE_ALT_HESAP).getObjid());
			spSubACC.put("subAccOidTpbl", new SubAccountModel().findBySubAccCode(SKP_TAKAS_BLOKE_ALT_HESAP).getObjid());
			spSubACC.put("subAccOidTkbl", new SubAccountModel().findBySubAccCode(SKO_TAKAS_BLOKE_ALT_HESAP).getObjid());


			if (SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				spSubACC.put("subAccOidBrut", new SubAccountModel().findBySubAccCode(BRUT).getObjid());
			}
			
			parameterSP.put("spSubACC", spSubACC);

			SP spInst = new SP();
			if (SETTLEMENT_TYPE_NET.equals(settlementType)) {
				spInst.put("instTBRCK", new InstructionCodeModel().findByInstCode(ARACI_KURUM_TAKAS_BANKA_BORCLU).getObjid());
				spInst.put("instSKAKB", new InstructionCodeModel().findByInstCode(SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU).getObjid());
				spInst.put("instIHTHB", new InstructionCodeModel().findByInstCode(AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU).getObjid());
				spInst.put("instIHTHA", new InstructionCodeModel().findByInstCode(AK_ISLEMCI_SAKLAMACI_ALACAKLI).getObjid());
				spInst.put("instSKAKA", new InstructionCodeModel().findByInstCode(SAKLAMACI_KURUM_ALACAKLI).getObjid());
			}
			else if (SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				spInst.put("instTBBRK", new InstructionCodeModel().findByInstCode(BRUT_ARACI_KURUM_TAKASBANK_BORCLU).getObjid());
				spInst.put("instSKABB", new InstructionCodeModel().findByInstCode(BRUT_SAKLAMACI_KURUM_ARACI_KURUMA_BORCLU).getObjid());
				spInst.put("instIHTBB", new InstructionCodeModel().findByInstCode(BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU).getObjid());
				spInst.put("instIHTBA", new InstructionCodeModel().findByInstCode(BRUT_AK_ISLEMCI_SAKLAMACI_ALACAKLI).getObjid());
				spInst.put("instSKABA", new InstructionCodeModel().findByInstCode(BRUT_SAKLAMACI_KURUM_ALACAKLI).getObjid());
			}
			else if (SETTLEMENT_TYPE_REPO.equals(settlementType)) {
				spInst.put("instTRBRK", new InstructionCodeModel().findByInstCode(REPO_ARACI_KURUM_TAKASBANK_BORCLU).getObjid());				
			}
			else if (SETTLEMENT_TYPE_MKTR.equals(settlementType)) {
				spInst.put("instMRSAC", new InstructionCodeModel().findByInstCode(MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instMRALC", new InstructionCodeModel().findByInstCode(MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
				spInst.put("instOSBBK", new InstructionCodeModel().findByInstCode(OZEL_SEKTOR_BORC_KAPAMA_TALIMATI).getObjid());
			}
			else if (SETTLEMENT_TYPE_SKP.equals(settlementType)) {
				spInst.put("instTPSAC", new InstructionCodeModel().findByInstCode(SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instTPALC", new InstructionCodeModel().findByInstCode(SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
				spInst.put("instTTPBK", new InstructionCodeModel().findByInstCode(SUKUK_BORC_KAPAMA_TALIMATI).getObjid());
			}
			else if (SETTLEMENT_TYPE_SKO.equals(settlementType)) {
				spInst.put("instTKSAC", new InstructionCodeModel().findByInstCode(SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid());
				spInst.put("instTKALC", new InstructionCodeModel().findByInstCode(SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getObjid());
				spInst.put("instTTOBK", new InstructionCodeModel().findByInstCode(SUKUK_OZEL_SEKTOR_BORC_KAPAMA_TALIMATI ).getObjid());
			}
			
			parameterSP.put("spInst", spInst);
			String takasOid = TradeUtil.getMemberOid(KSPConstants.TAKASBANK_CODE);

			SP srvTakasHvz;
			if (settlementType.equals(SETTLEMENT_TYPE_NET) || settlementType.equals(SETTLEMENT_TYPE_BRUT))
				srvTakasHvz = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(takasOid, TAKASBANK_TAKAS_HAVUZ_HESABI);
			else if (settlementType.equals(SETTLEMENT_TYPE_REPO))
				srvTakasHvz = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(takasOid, TAKASBANK_PAY_REPO_TAKAS_HAVUZ_HESABI);
			else if (settlementType.equals(SETTLEMENT_TYPE_MKTR))
				srvTakasHvz = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(takasOid, TAKASBANK_OZEL_SEKTOR_TAHVILI_TAKAS_HAVUZU);
			else if (settlementType.equals(SETTLEMENT_TYPE_SKP) || settlementType.equals(SETTLEMENT_TYPE_SKO))
				srvTakasHvz = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(takasOid, SK_TVS_TAKAS_HAVUZ_HESABI);
			else
				srvTakasHvz = new SP();

			String takasHvzOid = srvTakasHvz.getAsString("ACC_OID");
			parameterSP.put("takasOid", takasOid); // Takasbank
			parameterSP.put("takasHvzOid", takasHvzOid); // Takasnbank takas havuz hesabÄ±
			parameterSP.put("errorCodeOid", new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());
			parameterSP.put("msgIdOID", spIn.getAsString("MESSAGE_OID"));
			SP spParam = TradeUtil.getTradeTransParam(new SP().put("SETTLEMENT_TYPE", settlementType));
			parameterSP.put("spParam", spParam);
			parameterSP.putAll(spIn);
			MkkLogger.log(MkkLevel.INFO, "AS116 >> get parameters end:" + new MKKDateTime(false).toTimeString(":"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return parameterSP;
	}

	@MksService(serviceName = MksServiceEnum.AS_AS116_PROCESS_INV_SETTLEMENT_DC)
	public SP processPackages(SP spIn) throws KSPException {

		SP outSP = new SP();
		SP countSP;
		SP executeSP = new SP();
		List<SP> returnPackageSP = null;
		int i = 0;
		int totalIiCount = 0;
		int totalCiCount = 0;
		int iiCount = 0;
		int ciCount = 0;
		String isinMicOid = "";
		String iiMbrIdOid = "";
		String packageOid = "";
		try {

			packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");
			String logPrefix = "AS116 >>  Trade_Block_Netting packageOid : " + packageOid;

			try {
				returnPackageSP = (List<SP>) PackageUtil.getPackageContent(packageOid);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				
				PackageUtil.clearTablePackageOid(NotifOperation.class, packageOid);
				
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				
				ExceptionHandler.throwException(e);
			}
			
			try {
				SP returnSP;
				
				for (i = 0; i < returnPackageSP.size(); i++) {
					
					returnSP = (SP) returnPackageSP.get(i);
					
					MkkLogger.log(MkkLevel.INFO, logPrefix + " " + i + " . kayit isleniyor. " + " ISIN_MIC_OID : " + returnSP.getAsString("ISIN_MIC_OID") + " MEMBER_OID : " + returnSP.getAsString("MEMBER_OID") + " SETTLEMENT_TYPE : " + returnSP.getAsString("SETTLEMENT_TYPE"));
					
					isinMicOid = returnSP.getAsString("ISIN_MIC_OID");
					iiMbrIdOid = returnSP.getAsString("MEMBER_OID");
					
					executeSP.put("ISIN_MIC_OID", isinMicOid);
					executeSP.put("MEMBER_OID", iiMbrIdOid);
					executeSP.put("JMS_REDELIVERY_COUNT", spIn.getAsString("JMS_REDELIVERY_COUNT"));
					executeSP.put("CCP_FLAG", returnSP.getAsString("CCP_FLAG"));
					executeSP.put("SETTLEMENT_TYPE", returnSP.getAsString("SETTLEMENT_TYPE"));
					executeSP.put("intInstCode", returnSP.getAsString("intInstCode"));
					executeSP.put("II_POOL_ACCOUNT", returnSP.getAsString("II_POOL_ACCOUNT"));
					executeSP.put("AK_PORTFOY", returnSP.getAsString("AK_PORTFOY"));
					executeSP.put("AK_PORTFOY_STAT", returnSP.getAsString("AK_PORTFOY_STAT"));
					executeSP.put("TAVB_PREF", returnSP.getAsString("TAVB_PREF"));
					executeSP.put("SETTLEMENT_DATE", returnSP.getAsString("SETTLEMENT_DATE"));
					executeSP.put("MSG_SEQ_NO", returnSP.getAsString("MSG_SEQ_NO"));
					executeSP.put("SETTLEMENT_DATE_EXIST", returnSP.get("SETTLEMENT_DATE_EXIST").toBoolean());
					executeSP.put("BP_FLAG", returnSP.getAsStringNotFound("BP_FLAG"));
					
					spIn.putAll(executeSP);
					spIn.setServiceName(MksServiceEnum.AS_AS116_NETTING_PROCESS);
					
					countSP = ServiceExecuter.executeInNewTx(spIn);
					
					iiCount = countSP.existsAndNotEmpty("II_COUNT") ? Integer.parseInt(countSP.getAsString("II_COUNT")) : 0;
					ciCount = countSP.existsAndNotEmpty("II_CI_COUNT") ? Integer.parseInt(countSP.getAsString("II_CI_COUNT")) : 0;
					
					totalIiCount += iiCount;
					totalCiCount += ciCount;
					
					executeSP.clear();
				}

				TradeUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "", "0", spIn.getAsString("msgIdOID"), spIn.getAsString("TYPE"), "", spIn.getAsString("PURPOSE"), "", "", true, null);

				outSP.put("RUN_DETAIL", "paket sayısı: " + returnPackageSP.size() + " toplam ii_settlement_dc sayısı: " + totalIiCount + " toplam ii_ci_settlement_dc sayısı: " + totalCiCount);
			
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				
				if (e.mustBeRecovered())
					throw e;
				
				MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString("msgIdOID"), Integer.toString(i),
						Integer.toString(i) + "," + executeSP.getAsString("ISIN_MIC_OID") + "," + executeSP.getAsString("intInstCode")
								+ "," + executeSP.getAsString("SETTLEMENT_TYPE") + "," + executeSP.getAsString("SETTLEMENT_DATE")
								+ "," + executeSP.getAsString("CCP_FLAG"),
						e);
			}
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "  finished: " + new MKKDateTime(false).toTimeString(":"));
			
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			
			if (returnPackageSP != null) {
				SP returnSP;
				for (int k = 0; k < returnPackageSP.size(); k++) {
					returnSP = (SP) returnPackageSP.get(k);
					MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString("msgIdOID"), Integer.toString(k),
							Integer.toString(k) + "," + returnSP.getAsString("ISIN_MIC_OID") + "," + returnSP.getAsString("intInstCode")
									+ "," + returnSP.getAsString("SETTLEMENT_TYPE") + "," + returnSP.getAsString("SETTLEMENT_DATE")
									+ "," + returnSP.getAsString("CCP_FLAG"),
					        e);
				}
			}
			
			outSP.put("RUN_DETAIL", "Paket : " + packageOid + " için işlem hata aldı. Hata : " + e.getMessage());
			
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}


	@MksService(serviceName = MksServiceEnum.AS_AS116_NETTING_PROCESS)
	public SP nettingSinglePackage(SP spIn) throws KSPException {
		SP outSP = new SP();
		String settlementDate = spIn.getAsString("SETTLEMENT_DATE");
		String intInstCode = spIn.getAsString("intInstCode");
		String isinMicOid = spIn.getAsString("ISIN_MIC_OID");
		String msgIdOID = spIn.getAsString("msgIdOID");
		String settlementType = spIn.getAsString("SETTLEMENT_TYPE");
		String intInstOid = spIn.getAsString("MEMBER_OID");
		String ccpFlag = spIn.getAsString("CCP_FLAG");
		String opDate = new MKKDateTime(true).toDateString();
		String msgSeqNo = spIn.getAsString("MSG_SEQ_NO");
		String bpFlag = spIn.getAsStringNotFound("BP_FLAG");

		String csvRow = msgSeqNo + "," + isinMicOid + "," + intInstCode + "," + settlementType + "," + settlementDate + "," + ccpFlag + "," + opDate + (StringUtils.isNotBlank(bpFlag) ? ("," + bpFlag) : "");
		boolean error = false;
		int updatedRowCount = 0;
		Session session;
		try {
			boolean isSettlementDateExist = spIn.existsKey("SETTLEMENT_DATE_EXIST") && spIn.get("SETTLEMENT_DATE_EXIST").toBoolean();

			String logPrefix = "AS116 >> One netting package started: " + new MKKDateTime(false).toTimeString(":") + " msgIdOID: " + msgIdOID + " msgSeqNo: " + msgSeqNo;
			MkkLogger.log(MkkLevel.INFO, logPrefix + " csvRow : " + csvRow);
			SP spParam = spIn.get("spParam").toSP();
			SP spSubACC = spIn.get("spSubACC").toSP();
			SP spInst = spIn.get("spInst").toSP();
			String takasOid = spIn.getAsString("takasOid");
			String takasHvzOid = spIn.getAsString("takasHvzOid");
			String errorCodeOid = spIn.getAsString("errorCodeOid");


			spParam.put("II_POOL_ACCOUNT", spIn.getAsString("II_POOL_ACCOUNT"));
			spParam.put("AK_PORTFOY", spIn.getAsString("AK_PORTFOY"));
			spParam.put("AK_PORTFOY_STAT", spIn.getAsString("AK_PORTFOY_STAT"));
			spParam.put("TAVB_PREF", spIn.getAsString("TAVB_PREF"));

			try {

				Long time = System.currentTimeMillis();
				session = HibernateUtil.getSession();
				SP spCancelInstruction;
				List<?> iiList;
				IiSettlementDc iiSettlementDC;
				IiCiSettlementDc iiCiSettlementDc;
				
				List<?> listAKBazinda = TradeUtil.getNetlestirmeAKbazinda(settlementDate, intInstOid, isinMicOid, errorCodeOid, settlementType, ccpFlag, bpFlag);
				for (int i = 0; i < listAKBazinda.size(); i++) {
					String secAddDefOID = listAKBazinda.get(i).toString();

					if(isSettlementDateExist) {
						// II_SETTLEMENT_DC (Netleştirme_II) tabloundaki kaydı iptal et
						iiList = TradeUtil.getIISettlementDcByOID(settlementDate, intInstOid, isinMicOid, secAddDefOID, null, settlementType, ccpFlag, bpFlag);
						if (!iiList.isEmpty()) {
							SP instSrvOut;
							spCancelInstruction = new SP();
							for(int k=0;k<iiList.size();k++) {
								iiSettlementDC = (IiSettlementDc) iiList.get(k);
								instSrvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(iiSettlementDC.getInstId(), iiSettlementDC.getInstDate());
								int size = instSrvOut.getSize("INST_TABLE");
								for (int m = 0; m < size; m++) {
									spCancelInstruction.clear();
									spCancelInstruction.put("MKK_INST_CANCEL_OID", instSrvOut.getAsString("INST_TABLE", m, "INST_OID"));
									spCancelInstruction.put("MSG_ID_OID", msgIdOID);
									spCancelInstruction.put("SETTLEMENT_DATE", settlementDate);
									spCancelInstruction.put("SETTLEMENT_TYPE", settlementType);
									spCancelInstruction.setServiceName(MksServiceEnum.AS_AS17_CANCELINSTRUCTION);
									ServiceExecuter.execute(spCancelInstruction);
								}
								iiSettlementDC.setRecordStatus(STATUS_DELETED);
								session.update(iiSettlementDC);
								MkkLogger.log(MkkLevel.INFO, logPrefix + " IiSettlementDc: " + iiSettlementDC.getObjid() + " was deleted. ");
							}
							session.flush();
						}					
					}

					outSP.put("II_COUNT", AS114.nettingByII(intInstOid, isinMicOid, secAddDefOID, settlementDate, msgIdOID, spParam, spSubACC, spInst, takasOid, takasHvzOid,
							settlementType, ccpFlag, bpFlag).getAsString("II_COUNT"));
				}
				MkkLogger.log(MkkLevel.INFO,
						"AS116 >> One netting package nettingByII msgIdOID: " + msgIdOID + " msgSeqNo: " + msgSeqNo + " execution time: " + (System.currentTimeMillis() - time));

				if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
					Long t = System.currentTimeMillis();
					List<?> listAKfarkliSK = TradeUtil.getNetlestirmeAKfarkliSK(settlementDate, intInstOid, isinMicOid, errorCodeOid, settlementType, ccpFlag);
					for (int i = 0; i < listAKfarkliSK.size(); i++) {
						Object[] row = (Object[]) listAKfarkliSK.get(i);

						String csdInstOID = row[0].toString();
						String iICiAccIdOid = row[1].toString();
						String secAddDefOID = row[2].toString();

						if(isSettlementDateExist) {
							// II_CI_SETTLEMENT_DC (Netleştirme_IICI) tabloundaki kaydı
							// iptal et
							iiList = TradeUtil.getIICISettlementDcByOID(settlementDate, intInstOid, csdInstOID, iICiAccIdOid, isinMicOid, secAddDefOID, null,settlementType, ccpFlag);
							if (!iiList.isEmpty()) {
								SP instSrvOut;
								spCancelInstruction = new SP();
								for(int k=0;k<iiList.size();k++) {
									iiCiSettlementDc = (IiCiSettlementDc) iiList.get(k);
									instSrvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(iiCiSettlementDc.getInstId(), iiCiSettlementDc.getInstDate());
									int size = instSrvOut.getSize("INST_TABLE");				
									for (int m = 0; m < size; m++) {
										spCancelInstruction.clear();
										spCancelInstruction.put("MKK_INST_CANCEL_OID", instSrvOut.getAsString("INST_TABLE", m, "INST_OID"));
										spCancelInstruction.put("MSG_ID_OID", msgIdOID);
										spCancelInstruction.put("SETTLEMENT_DATE", settlementDate);
										spCancelInstruction.put("SETTLEMENT_TYPE", settlementType);
										spCancelInstruction.setServiceName(MksServiceEnum.AS_AS17_CANCELINSTRUCTION);
										ServiceExecuter.execute(spCancelInstruction);
									}
									iiCiSettlementDc.setRecordStatus(STATUS_DELETED);
									session.update(iiCiSettlementDc);
									MkkLogger.log(MkkLevel.INFO, logPrefix + " IiCiSettlementDc: " + iiCiSettlementDc.getObjid() + " was deleted. ");
								}
								session.flush();
							}
						}
						
						outSP.put("II_CI_COUNT", AS115.nettingByIIdifferentCI(intInstOid, csdInstOID, iICiAccIdOid, isinMicOid, secAddDefOID, settlementDate, msgIdOID, spParam,
								spSubACC, spInst, settlementType, ccpFlag).getAsString("II_CI_COUNT"));
					}
					MkkLogger.log(MkkLevel.INFO,
							"AS116 >> One netting package nettingBydifferentCI msgIdOID: " + msgIdOID + " msgSeqNo: " + msgSeqNo + " execution time: " + (System.currentTimeMillis() - t));
				}
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				if (e.mustBeRecovered())
					throw e;
				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOID, msgSeqNo, csvRow, e);
				error = true;
			}
			if (!error) {
				updatedRowCount = TradeUtil.updateNettingFlagInvSettlementDC(settlementDate, settlementType, isinMicOid, intInstOid, ccpFlag);
				if (spIn.existsAndNotBlank("JMS_REDELIVERY_COUNT") && spIn.get("JMS_REDELIVERY_COUNT").toInteger() > 1) {
					SP spdeletMsgDetails = new SP();
					spdeletMsgDetails.put("MSG_ID_OID", msgIdOID);
					spdeletMsgDetails.put("MSG_SEQ_NO_LIST", msgSeqNo);
					spdeletMsgDetails.setServiceName(MksServiceEnum.AS_TRADEPACKAGES_DELETE_MSG_DETAILS_WITH_ERRORS);
					ServiceExecuter.execute(spdeletMsgDetails);
				}
				MessageDetailUtil.createMessageDetail(msgIdOID, "0", csvRow, ErrorConstants._0000_errorCode, false);
			}
			MkkLogger.log(MkkLevel.INFO,
					"AS116 >> One netting package end: " + new MKKDateTime(false).toTimeString(":") + " msgIdOID: " + msgIdOID + " msgSeqNo: " + msgSeqNo + " netting row count : " + updatedRowCount
							+ " csvRow : " + csvRow);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}
	
	private static String getSettlementDate(String processType, String settlementType) throws KSPException {
		String settlementDate = "";
		
		try {
			if(StringUtils.equals(processType, TradeConstants.PROCESS_CORRECT)) {
				settlementDate = SettlementCalendarUtil.getSettlementDateFirstAfterNotEqual(new MKKDateTime(true).toDateString(), KSPConstants.MICS_XIST, 
						( (SETTLEMENT_TYPE_REPO.equals(settlementType) || SETTLEMENT_TYPE_MKTR.equals(settlementType) 
								|| SETTLEMENT_TYPE_SKP.equals(settlementType) || SETTLEMENT_TYPE_SKO.equals(settlementType)) ? KSPConstants.TAHVIL_BONO_PIYASASI : KSPConstants.HISSE_SENEDI_PIYASASI));					
			}
			else {
				settlementDate = SettlementCalendarUtil.getSettlementDate(new MKKDateTime(true).toDateString(), KSPConstants.MICS_XIST, 
						( (SETTLEMENT_TYPE_REPO.equals(settlementType) || SETTLEMENT_TYPE_MKTR.equals(settlementType)
								|| SETTLEMENT_TYPE_SKP.equals(settlementType) || SETTLEMENT_TYPE_SKO.equals(settlementType)) ? KSPConstants.TAHVIL_BONO_PIYASASI : KSPConstants.HISSE_SENEDI_PIYASASI));					
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		
		return settlementDate;
	}
}