package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IH_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INFO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MFBSFILE_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MF_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELL_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_INVS_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_AK_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IH_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USER_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_DATE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsBatch;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsFile;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @ex-author skilic
 */

@Component(name = MksComponent.MutualFund)
public class YF50 {
	
	private static final String U067_ERROR_DESC = "Üye kodu tanımlı olmalıdır.";
	private static final String YF92_ERROR_DESC = "Kayıt bulunamadı.";
	
	@SuppressWarnings("unchecked")
	public static SP listMfoundBsFile(SP spIn) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			String queryType = spIn.getAsStringNotFound(PARAM_KEY_QUERY_TYPE);
			queryBuilder.append("select");
			queryBuilder.append(" mf.objid,");
			queryBuilder.append(" mf.entMsgIdOid,");
			queryBuilder.append(" mf.fileName,");
			queryBuilder.append(" mf.isinMicOid,");
			queryBuilder.append(" mf.addDefCodeOid,");
			queryBuilder.append(" mf.akMbrIdOid,");
			queryBuilder.append(" mf.ihMbrIdOid,");
			queryBuilder.append(" mf.buyTotalAmount,");
			queryBuilder.append(" mf.sellTotalAmount,");
			queryBuilder.append(" mf.packageSize,");
			queryBuilder.append(" mf.opStat");
			queryBuilder.append(" from MfundBsFile mf ");
			if(StringUtils.isNotBlank(queryType))
				queryBuilder.append(" , Message msg ");
			
			queryBuilder.append(" where 1=1 ");
			
			if(StringUtils.isNotBlank(queryType)) {
				queryBuilder.append("   and mf.entMsgIdOid = msg.objid ");
				queryBuilder.append("   and msg.sdrUsercodeOid = :mbrUserCodeOid ");
			}
			
			queryBuilder.append("   and mf.recordDate = :recordDate ");

			if (spIn.existsAndNotBlank(PARAM_KEY_ISIN)) {
				queryBuilder.append(" and mf.isinMicOid=:isinMicOid ");
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_AK_MBR_ID)) {
				queryBuilder.append(" and mf.akMbrIdOid=:akMbrIdOid ");
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_IH_MBR_ID)) {
				queryBuilder.append(" and mf.ihMbrIdOid=:ihMbrIdOid ");
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_ADD_DEF_CODE)) {
				queryBuilder.append(" and mf.addDefCodeOid = :addDefCodeOid ");
			}
			
			if (spIn.existsKey(PARAM_KEY_OP_STAT) && StringUtils.isBlank(spIn.getAsString(PARAM_KEY_OP_STAT))) {
				queryBuilder.append(" and mf.opStat in ('ON','KO','RO') ");
			}
			
			if (spIn.existsAndNotBlank(PARAM_KEY_OP_STAT)) {
				queryBuilder.append(" and mf.opStat=:opStat ");
			}
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			if(StringUtils.isNotBlank(queryType)) {
				SP userCodeSP = MutualFundUtil.call_ACCESS_CONTROL_GET_DEFINED_USER(spIn.getAsString(PARAM_KEY_SENDER));
				query.setParameter(QUERY_PARAM_MBR_USER_CODE_OID, userCodeSP.getAsString(PARAM_KEY_USER_OID));
			}
			
			if (spIn.existsAndNotBlank(PARAM_KEY_OP_STAT))
				query.setParameter(QUERY_PARAM_OP_STAT, spIn.getAsString(PARAM_KEY_OP_STAT));
			
			if (spIn.existsAndNotBlank(PARAM_KEY_PROCESS_DATE)) {
				query.setParameter(QUERY_PARAM_RECORD_DATE, MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_PROCESS_DATE)));
			}
			else {
				query.setParameter(QUERY_PARAM_RECORD_DATE, MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
			}

			if (spIn.existsAndNotBlank(PARAM_KEY_ISIN)) {
				IsinsMic isinMic =  MutualFundUtil.getDefinedIsinMicByIsinOnly(spIn.getAsString(PARAM_KEY_ISIN));
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMic != null ? isinMic.getObjid() : "");
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_AK_MBR_ID)) {
				Member member = new MemberModel().findByMbrId(spIn.getAsString(PARAM_KEY_AK_MBR_ID));
				query.setParameter(QUERY_PARAM_AK_MBR_ID_OID, member != null  ? member.getObjid() : "");
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_IH_MBR_ID)) {
				Member member = new MemberModel().findByMbrId(spIn.getAsString(PARAM_KEY_IH_MBR_ID));
				query.setParameter(QUERY_PARAM_IH_MBR_ID_OID, member != null ? member.getObjid() : "");
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_ADD_DEF_CODE)) {
				String addDefCodeOid = MutualFundUtil.getSecAddDefById(spIn.getAsString(PARAM_KEY_ADD_DEF_CODE)).getAsString(MutualFundConstants.LBL_ADD_DEF_OID);
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefCodeOid != null ? addDefCodeOid : "");
			}

			List<Object[]> mfFileList = query.list();
			Object[] mfFile = null;
			for (int i = 0; i < mfFileList.size(); i++) {
				mfFile = mfFileList.get(i);
				
				String entMsgId="";
				if(mfFile[1] != null && !StringUtils.isBlank(mfFile[1].toString()))
				{
					Message message=session.get(Message.class, mfFile[1].toString());
					if(message!=null)
						entMsgId=message.getMessageId();
				}
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, Tools.defaultEmptyIfNull(mfFile[0]));
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_ENT_MSG_ID, entMsgId);
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_FILE_NAME, Tools.defaultEmptyIfNull(mfFile[2]));
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, mfFile[3] != null ? MutualFundUtil.getDefinedIsinMicByOid(mfFile[3].toString()).getAsString(PARAM_KEY_ISIN) : "");
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE, mfFile[4] != null ? MutualFundUtil.getSecAddDefByOid(mfFile[4].toString()).getAsString(PARAM_KEY_ADD_DEF_CODE) : "");
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_AK_MBR_ID, mfFile[5] != null ? CacheHelper.getCacheByOid(mfFile[5].toString(), Member.class).getMbrId() : "");
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_IH_MBR_ID, mfFile[6] != null ? CacheHelper.getCacheByOid(mfFile[6].toString(), Member.class).getMbrId() : "");
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_BUY_TOTAL_AMOUNT, Tools.defaultIfEmpty(mfFile[7], "0"));
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_SELL_TOTAL_AMOUNT, Tools.defaultIfEmpty(mfFile[8], "0"));
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_PACKAGE_SIZE, Tools.defaultEmptyIfNull(mfFile[9]));
				outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_OP_STAT, Tools.defaultEmptyIfNull(mfFile[10]));
			} 
		}
		catch (Exception kspe) {
			ExceptionHandler.throwException(kspe);
		}
		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.YF50_APPROVE_MUTUALFUND_BS_FILE)
	public static SP approveMfoundBsFile(SP spIn) throws KSPException {
		SP outSp = null;
		String opStat = "";
		String msgIdOid = "";

		try {
			Session session = HibernateUtil.getSession();
			String msgFunction = spIn.getAsString(PARAM_KEY_MSG_FUNCTION);

			if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_APPROVE))
				opStat = KSPConstants.OP_STAT_ONAY;
			else if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_FIRST_ACCEPT))
				opStat = KSPConstants.OP_STAT_ILK_KABUL;
			else if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_ACCEPT))
				opStat = KSPConstants.OP_STAT_MESAJ_QUEUDA_ISLENIYOR;
			else if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_REFUSE))
				opStat = KSPConstants.OP_STAT_RED_ONAY;

			outSp = MutualFundUtil.accessControlProcessMessage(spIn, msgFunction, "");

			msgIdOid = outSp.getAsString(PARAM_KEY_MESSAGE_OID);
			
			MfundBsFile mfFile = session.get(MfundBsFile.class, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));
			
			if (mfFile !=null)  {
				mfFile.setOpStat(opStat);

				if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_APPROVE))
					mfFile.setAppCanctMsgIdOid(msgIdOid);
				else if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_FIRST_ACCEPT))
					mfFile.setFirstAcptRefsMsgIdOid(msgIdOid);
				else if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_ACCEPT))
					mfFile.setAcptRefsMsgIdOid(msgIdOid);
				else if (msgFunction.equals(MutualFundConstants.PURPOSE_YF50_REFUSE))
					mfFile.setAcptRefsMsgIdOid(msgIdOid);

				session.update(mfFile);
				session.flush();
				session.evict(mfFile);
			}

			if (opStat.equals(KSPConstants.OP_STAT_MESAJ_QUEUDA_ISLENIYOR)) {

				SP spMfund = new SP();
				spMfund.put(PARAM_KEY_MFBSFILE_OBJID, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));
				spMfund.put(PARAM_KEY_SENDER_MEMBER, outSp.getAsString(PARAM_KEY_SENDER_MEMBER));
				
				 
				SP spService = new SP();
				spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				spService.put(PARAM_KEY_MESSAGE_OID, mfFile != null ? mfFile.getEntMsgIdOid() : "");
				spService = ServiceExecuter.execute(spService);

				if (StringUtils.equals(spService.getAsString("MSG_CHANNEL"), KSPConstants.MESSAGE_CHANNEL_TVS) || StringUtils.equals(spService.getAsString("MSG_CHANNEL"), String.valueOf(BaseConstants.CHANNEL_TEST_UNSIGNED)) ) {
					spMfund.setServiceName(MksServiceEnum.YF_CREATE_TVS_MFUND_BS_RECORDS_IN_QUEUE);
				}
				else {
					spMfund.setServiceName(MksServiceEnum.YF_CREATE_MFUND_BS_BATCH_RECORDS_IN_QUEUE);
				}
				ServiceExecuter.executeInQueue(spMfund, JMSConstants.WEBLOGIC_JMS_YFBATCH_QUEUE);
			}
			if (StringUtils.equals(opStat, KSPConstants.OP_STAT_RED_ONAY)) {
				spIn.putAll(outSp);

				MutualFundUtil.notifTVSYF50(spIn,  mfFile != null ? mfFile.getEntMsgIdOid() : "", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				spIn.remove(PARAM_KEY_PURPOSE);
				spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
				spIn.put(PARAM_KEY_TYPE, KSPConstants.YATIRIM_FONU);
				spIn.put(PARAM_KEY_PURPOSE, MutualFundConstants.PURPOSE_YF_TRADE_TVS_END);
				spIn.put(PARAM_KEY_MESSAGE_OID, mfFile != null ? mfFile.getEntMsgIdOid() : "");
				MutualFundUtil.notifTVSYF50(spIn, mfFile != null ? mfFile.getEntMsgIdOid() : "", ErrorConstants.YF82_errorCode, "Yatırım Fonu işlemi İhraçcı üye tarafından reddedilmiştir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.YF_CREATE_MFUND_BS_BATCH_RECORDS_IN_QUEUE)
	public SP createMfundBsBatchRecordsInQueue(SP spIn) throws KSPException {
		CsvReader csv = null;
		try {
			Session session = HibernateUtil.getSession();
			MfundBsFile mfFile = session.get(MfundBsFile.class, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));

			if (mfFile != null) {

				csv = CsvReader.parse(HibernateUtil.clobToString(mfFile.getFileContentLob()));
				csv.readRecord(); // header bilgisi için ilk satır okunuyor.
				String paramDate = csv.get(0);
				String paramIsin = csv.get(1);
				String paramMbrId = csv.get(2);
				String senderMbrId = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
				BigDecimal instId = new BigDecimal(HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
				String paramMbrOid = new MemberModel().findByMbrId(paramMbrId).getObjid();
				String frmAccOid = MutualFundUtil.getAccountByClass(senderMbrId, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString("ACC_OID");
				String secAddDefOid = mfFile.getAddDefCodeOid();
				String subAccSERB = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();
				String fonBuyInstCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.FON_ALIS_TALIMATI).getObjid();
				String fonSellInstCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.FON_SATIS_TALIMATI).getObjid();
				SP isinMicSP = MutualFundUtil.getSecurityByIsin(paramIsin);
				String mic = StringUtils.equals(isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_DET_CLASS_CODE), KSPConstants.DET_CLASS_CODE_GIRISIM_SERMAYESI_YATIRIM_FONU)
						|| StringUtils.equals(isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_DET_CLASS_CODE), KSPConstants.DET_CLASS_CODE_GAYRIMENKUL_YATIRIM_FONU)
								? isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_MIC)
								: KSPConstants.MICS_XXXX;
				String isinMicOid = MutualFundUtil.getSecurityByIsinMic(paramIsin, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
				String senderMemberOid = new MemberModel().findByMbrId(senderMbrId).getObjid();

				while (csv.readRecord()) {
					MfundBsBatch mfundBsBatch = new MfundBsBatch();

					if (new BigDecimal(csv.get(3)).scale() <= 3) {
						mfundBsBatch.setErrorCode(ErrorConstants.MF100_errorCode);
						mfundBsBatch.setStatusCode(KSPConstants.YF_GIRIS);
					}
					else {
						mfundBsBatch.setErrorCode(ErrorConstants.H109_errorCode);
						mfundBsBatch.setStatusCode(KSPConstants.YF_OK);
					}
					mfundBsBatch.setAddDefCode(((SecAdditionalDef) session.get(SecAdditionalDef.class, secAddDefOid)).getAddDefCode());
					mfundBsBatch.setAddDefCodeOid(secAddDefOid);
					mfundBsBatch.setAmount(new BigDecimal(csv.get(3).trim()));
					mfundBsBatch.setBsFlag(csv.get(2).trim());
					mfundBsBatch.setBuyInstCodeOid(fonBuyInstCodeOid);
					mfundBsBatch.setInstId(instId);
					mfundBsBatch.setInvAccNo(csv.get(1).trim());
					mfundBsBatch.setInvSubAccNoOid(subAccSERB);
					mfundBsBatch.setIsinMicOid(isinMicOid);
					mfundBsBatch.setMbrId(paramMbrId);
					mfundBsBatch.setMbrIdOid(paramMbrOid);
					mfundBsBatch.setMsgIdOid(mfFile.getEntMsgIdOid());
					mfundBsBatch.setOrderNo(new BigDecimal(csv.get(0).trim()));
					mfundBsBatch.setSdrAccOid(frmAccOid);
					mfundBsBatch.setSellInstCodeOid(fonSellInstCodeOid);
					mfundBsBatch.setSenderMember(senderMbrId);
					mfundBsBatch.setSenderMemberOid(senderMemberOid);
					mfundBsBatch.setMbrProcDate(MKKDateTimeUtil.parseMKKDateFormattedString(paramDate));
					mfundBsBatch.setCsvRow(csv.getRawRecord());
					mfundBsBatch.setNotif(MutualFundConstants.NOTIF_FALSE);
					mfundBsBatch.setOpDate(new MKKDateTime(true).getTime());
					EntityUtil.saveOrUpdateEntity(mfundBsBatch);
					session.flush();
					HibernateUtil.evict(mfundBsBatch);
							
					MessageDetailUtil.createMessageDetail(mfundBsBatch.getMsgIdOid(), String.valueOf(mfundBsBatch.getOrderNo()) , mfundBsBatch.getCsvRow(), mfundBsBatch.getErrorCode(), false);  
				}
				
				mfFile.setOpStat(KSPConstants.OP_STAT_KABUL_ONAY);
				session.save(mfFile);
				session.flush();
				HibernateUtil.evict(mfFile);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "YF50_ONAY MFBSFILE_OBJID : " + spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID) + "hata aldı.", e);
			SP spMQUpdate = new SP();
			spMQUpdate.put(PARAM_KEY_OBJID, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));
			spMQUpdate.put(PARAM_KEY_INFO, "YF50_ONAY MFBSFILE_OBJID : ");
			spMQUpdate.setServiceName(MksServiceEnum.YF_UPDATE_MFUND_BS_FILE_OPSTAT);
			ServiceExecuter.executeInNewTx(spMQUpdate);
			ExceptionHandler.throwException(e);

		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.YF_UPDATE_MFUND_BS_FILE_OPSTAT)
	public SP updateMfundBsFileOpstat(SP sp) throws KSPException {
		Session session = null;
		MfundBsFile mfFile = null;
		try {
			session = HibernateUtil.getSession();
			mfFile = session.get(MfundBsFile.class, sp.getAsString(PARAM_KEY_OBJID));
			mfFile.setOpStat(KSPConstants.OP_STAT_HATA);
			session.save(mfFile);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, sp.getAsString(PARAM_KEY_INFO) + sp.getAsString(PARAM_KEY_OBJID) + "'li kayıdın op_stat güncellerken hata aldı.", e);
		}
		return sp;
	}

	@MksService(serviceName = MksServiceEnum.YF_CREATE_TVS_MFUND_BS_RECORDS_IN_QUEUE)
	public SP createTvsMfundBsBatchRecordsInQueue(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			MfundBsFile mfFile = session.get(MfundBsFile.class, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));

			if (mfFile != null) {
				SP imposeSP = new SP();
				spIn.putAll(imposeSP.impose(HibernateUtil.clobToString(mfFile.getFileContentLob()).toCharArray()));

				String paramDate = spIn.getAsString(PARAM_KEY_OP_DATE);
				String paramIsin = spIn.getAsString(PARAM_KEY_ISIN);
				String paramMbrId = spIn.getAsString(PARAM_KEY_SEND_INST_CODE);
				String senderMbrId = spIn.getAsString(PARAM_KEY_RCV_INST_CODE);
				String sendAccNo = spIn.getAsString(PARAM_KEY_SEND_INVS_ACC_NO);
				String mfType = spIn.getAsString(PARAM_KEY_MF_TYPE);
				BigDecimal amount = spIn.get(PARAM_KEY_AMOUNT).toBigDecimal();
				BigDecimal orderSeqNo = spIn.get(PARAM_KEY_ORDER_SEQ_NO).toBigDecimal();
				BigDecimal instId = new BigDecimal(HibernateUtil.sequenceGenerator(MutualFundConstants.VAL_SQNC_INST));
				String paramMbrOid = new MemberModel().findByMbrId(paramMbrId).getObjid();
				String frmAccOid = MutualFundUtil.getAccountByClass(senderMbrId, KSPConstants.IHRACCI_STLBLR_PYLR_HSB).getAsString("ACC_OID");
				String secAddDefOid = mfFile.getAddDefCodeOid();
				String subAccSERB = new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid();
				String fonBuyInstCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.FON_ALIS_TALIMATI).getObjid();
				String fonSellInstCodeOid = new InstructionCodeModel().findByInstCode(KSPConstants.FON_SATIS_TALIMATI).getObjid();
				SP isinMicSP = MutualFundUtil.getSecurityByIsin(paramIsin);
				String mic = StringUtils.equals(isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_DET_CLASS_CODE), KSPConstants.DET_CLASS_CODE_GIRISIM_SERMAYESI_YATIRIM_FONU)
						|| StringUtils.equals(isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_DET_CLASS_CODE), KSPConstants.DET_CLASS_CODE_GAYRIMENKUL_YATIRIM_FONU)
								? isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_MIC)
								: KSPConstants.MICS_XXXX;
				String isinMicOid = MutualFundUtil.getSecurityByIsinMic(paramIsin, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);
				String senderMemberOid = new MemberModel().findByMbrId(senderMbrId).getObjid();
				MfundBsBatch mfundBsBatch = new MfundBsBatch();

				if (amount.scale() <= 3) {
					mfundBsBatch.setErrorCode(ErrorConstants.MF100_errorCode);
					mfundBsBatch.setStatusCode(KSPConstants.YF_GIRIS);
				}
				else {
					mfundBsBatch.setErrorCode(ErrorConstants.H109_errorCode);
					mfundBsBatch.setStatusCode(KSPConstants.YF_OK);
				}
				mfundBsBatch.setAddDefCode(((SecAdditionalDef) session.get(SecAdditionalDef.class, secAddDefOid)).getAddDefCode());
				mfundBsBatch.setAddDefCodeOid(secAddDefOid);
				mfundBsBatch.setAmount(amount);
				mfundBsBatch.setBsFlag(mfType);
				mfundBsBatch.setBuyInstCodeOid(fonBuyInstCodeOid);
				mfundBsBatch.setInstId(instId);
				mfundBsBatch.setInvAccNo(spIn.getAsString(PARAM_KEY_SEND_INVS_ACC_NO));
				mfundBsBatch.setInvSubAccNoOid(subAccSERB);
				mfundBsBatch.setIsinMicOid(isinMicOid);
				mfundBsBatch.setMbrId(paramMbrId);
				mfundBsBatch.setMbrIdOid(paramMbrOid);
				mfundBsBatch.setMsgIdOid(mfFile.getEntMsgIdOid());
				mfundBsBatch.setOrderNo(orderSeqNo);
				mfundBsBatch.setSdrAccOid(frmAccOid);
				mfundBsBatch.setSellInstCodeOid(fonSellInstCodeOid);
				mfundBsBatch.setSenderMember(senderMbrId);
				mfundBsBatch.setSenderMemberOid(senderMemberOid);
				mfundBsBatch.setMbrProcDate(MKKDateTimeUtil.parseMKKDateFormattedString(paramDate));
				mfundBsBatch.setCsvRow(orderSeqNo + "," + paramMbrId + "," + sendAccNo + "," + mfType + "," + amount);
				mfundBsBatch.setNotif(MutualFundConstants.NOTIF_FALSE);
				mfundBsBatch.setOpDate(new MKKDateTime(true).getTime());
				session.save(mfundBsBatch);
				session.flush();
				HibernateUtil.evict(mfundBsBatch);

				mfFile.setOpStat(KSPConstants.OP_STAT_KABUL_ONAY);
				session.save(mfFile);
				session.flush();
				HibernateUtil.evict(mfFile);				
				
				MessageDetailUtil.createMessageDetail(mfundBsBatch.getMsgIdOid(), String.valueOf(mfundBsBatch.getOrderNo()) , mfundBsBatch.getCsvRow(), mfundBsBatch.getErrorCode(), false);  
				
			}
			spIn.remove(PARAM_KEY_PURPOSE);
			spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
			spIn.put(PARAM_KEY_TYPE, KSPConstants.YATIRIM_FONU);
			spIn.put(PARAM_KEY_PURPOSE, MutualFundConstants.PURPOSE_YF50_ACCEPT);
			MutualFundUtil.makeNotification(spIn, "0", ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
	 
		catch (Exception e) {
			KSPException ksp = new KSPException(e);
			MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "0", ksp.getCode(), ksp.getMessage());
			MkkLogger.log(MkkLevel.WARN, "YF50_CREATE MFBSFILE_OBJID : " + spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID) + "hata aldı.", e);
			SP spMQUpdate = new SP();
			spMQUpdate.put(PARAM_KEY_OBJID, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));
			spMQUpdate.put(PARAM_KEY_INFO, "YF50_CREATE MFBSFILE_OBJID : ");
			spMQUpdate.setServiceName(MksServiceEnum.YF_UPDATE_MFUND_BS_FILE_OPSTAT);
			ServiceExecuter.executeInNewTx(spMQUpdate);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.YF50_REFUSE_MUTUALFUND_BS_FILE)
	public static SP refuseMfoundBsFile(SP spIn) throws KSPException {
		SP outSp = null;
		try {
			Session session = HibernateUtil.getSession();
			outSp = MutualFundUtil.accessControlProcessMessage(spIn, spIn.getAsString(PARAM_KEY_MSG_FUNCTION), "");

			MfundBsFile mfFile = session.get(MfundBsFile.class, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));
			
			if (mfFile != null) {
				mfFile.setOpStat(KSPConstants.OP_STAT_ILK_RED);
				mfFile.setFirstAcptRefsMsgIdOid(outSp.getAsString(PARAM_KEY_MESSAGE_OID));
				session.update(mfFile);
				session.flush();
				session.evict(mfFile);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.YF50_CANCEL_MUTUALFUND_BS_FILE)
	public static SP cancelMfoundBsFile(SP spIn) throws KSPException {
		SP outSp = null;
		try {
			Session session = HibernateUtil.getSession();
			outSp = MutualFundUtil.accessControlProcessMessage(spIn, spIn.getAsString(PARAM_KEY_MSG_FUNCTION), "");

			MfundBsFile mfFile = session.get(MfundBsFile.class, spIn.getAsString(PARAM_KEY_MFBSFILE_OBJID));
			
			if (mfFile != null) {
				mfFile.setOpStat(KSPConstants.OP_STAT_IPTAL);
				mfFile.setAppCanctMsgIdOid(outSp.getAsString(PARAM_KEY_MESSAGE_OID));
				session.update(mfFile);
				session.flush();
				session.evict(mfFile);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
	
	@MksService(serviceName = MksServiceEnum.YF_MFUND_BS_FILE_DETAILS_LIST)
	public static SP listMfoundBsFileDetails(SP spIn) throws KSPException {
		SP outSp = new SP();
		try {		 
			SP listMfoundBsFileSP = YF50.listMfoundBsFile(spIn);

			if (listMfoundBsFileSP.getSize(PARAM_KEY_LIST) > 0) {
				
				for (int i = 0; i < listMfoundBsFileSP.getSize(PARAM_KEY_LIST); i++) {
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_MESSAGE_ID,        listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_ENT_MSG_ID).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_FILE_NAME,         listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_FILE_NAME).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN,              listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE,      listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_AK_MBR_ID,         listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_AK_MBR_ID).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_BUY_TOTAL_AMOUNT,  listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_BUY_TOTAL_AMOUNT).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_SELL_TOTAL_AMOUNT, listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_SELL_TOTAL_AMOUNT).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_ORDER_COUNT, 	  listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_PACKAGE_SIZE).toString());
					outSp.put(PARAM_KEY_LIST, i, PARAM_KEY_OP_STAT, 	  	  listMfoundBsFileSP.get(PARAM_KEY_LIST, i, PARAM_KEY_OP_STAT).toString());
				}
			}
			else {
				throw new KSPException(ErrorConstants.YF92_errorCode,YF92_ERROR_DESC);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	
	@MksService(serviceName = MksServiceEnum.YF_APPROVE_MFUND_BS_FILE_TRADE)
	public static SP approveMfundBsFileTrade(SP spIn) throws KSPException {
		SP outSp = new SP();
		try {
			String messageId = spIn.getAsString(PARAM_KEY_MESSAGE_ID);
			String issuerMemberCode =  spIn.getAsString(PARAM_KEY_ISSUER_MEMBER_CODE);
			String sender =  spIn.getAsString(PARAM_KEY_SENDER);
			
			Member member = new MemberModel().findByMbrId(spIn.getAsString(PARAM_KEY_ISSUER_MEMBER_CODE));
			if(member == null)
				throw new KSPException(ErrorConstants.U067_errorCode,U067_ERROR_DESC);
		 	
			List<MfundBsFile> lstMfFile = getMfundBsFiles(issuerMemberCode, messageId);
			
			if (!lstMfFile.isEmpty()) {
				MfundBsFile mfundBsFile = lstMfFile.get(0);

				spIn.put(PARAM_KEY_MFBSFILE_OBJID, mfundBsFile.getObjid());
 
				SP authBagYF50FirstAccept = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, issuerMemberCode, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_YF50_FIRST_ACCEPT);		
				SP authBagYF50Accept      = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, issuerMemberCode, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_YF50_ACCEPT);
				
				if (!authBagYF50FirstAccept.isEmpty() && !authBagYF50Accept.isEmpty())
					spIn.put(PARAM_KEY_MSG_FUNCTION, MutualFundConstants.PURPOSE_YF50_ACCEPT);
				else
					throw new KSPException(ErrorConstants.MY04_errorCode,"Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
				
				spIn.setServiceName(MksServiceEnum.YF50_APPROVE_MUTUALFUND_BS_FILE);  
				ServiceExecuter.execute(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.YF90_errorCode, "Onaylanacak kayıt bulunamamıştır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
	
	@MksService(serviceName = MksServiceEnum.YF_REFUSE_MFUND_BS_FILE_TRADE)
	public static SP refuseMfundBsFileTrade(SP spIn) throws KSPException {
		SP outSp = new SP();
		try {
			String messageId = spIn.getAsString(PARAM_KEY_MESSAGE_ID);
			String issuerMemberCode =  spIn.getAsString(PARAM_KEY_ISSUER_MEMBER_CODE);
			String sender =  spIn.getAsString(PARAM_KEY_SENDER);
			
			Member member = new MemberModel().findByMbrId(spIn.getAsString(PARAM_KEY_ISSUER_MEMBER_CODE));
			if(member == null)
				throw new KSPException(ErrorConstants.U067_errorCode, U067_ERROR_DESC);
		 
			List<MfundBsFile> lstMfFile = getMfundBsFiles(issuerMemberCode, messageId);
			
			if (!lstMfFile.isEmpty()) {
				MfundBsFile mfundBsFile = lstMfFile.get(0);

				spIn.put(PARAM_KEY_MFBSFILE_OBJID, mfundBsFile.getObjid());
 
				SP authBagYF50FirstRefuse = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, issuerMemberCode, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_YF50_FIRST_REFUSE);		
				SP authBagYF50Refuse      = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, issuerMemberCode, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_YF50_REFUSE);
				
				if (!authBagYF50FirstRefuse.isEmpty() && !authBagYF50Refuse.isEmpty())
					spIn.put(PARAM_KEY_MSG_FUNCTION, MutualFundConstants.PURPOSE_YF50_REFUSE);
				else
					throw new KSPException(ErrorConstants.MY04_errorCode,"Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
				
				spIn.setServiceName(MksServiceEnum.YF50_APPROVE_MUTUALFUND_BS_FILE);  
				ServiceExecuter.execute(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.YF92_errorCode, YF92_ERROR_DESC);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}
	
	private static List<MfundBsFile> getMfundBsFiles(String issuerMemberCode, String messageId) throws DaoException{
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select mf ");
		queryBuilder.append("  from MfundBsFile mf, ");
		queryBuilder.append("       Message msg,");
		queryBuilder.append("       Member m ");
		queryBuilder.append(" where mf.entMsgIdOid = msg.objid ");
		queryBuilder.append("   and mf.ihMbrIdOid= m.objid ");
		queryBuilder.append("   and mf.opStat=:opStat ");
		queryBuilder.append("   and msg.messageId=:messageId ");
		queryBuilder.append("   and m.mbrId=:ihracciUye ");

		@SuppressWarnings("unchecked")
		Query<MfundBsFile> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_ONAY);
		query.setParameter(QUERY_PARAM_MESSAGE_ID, messageId);
		query.setParameter(QUERY_PARAM_IHRACCI_UYE, issuerMemberCode);
		
		return query.list();
	}
}