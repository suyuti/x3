package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_MSG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_TRANS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_TRANSF_APP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BOID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BP16_ERROR_NOTIF_PARAM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPITAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_SUB_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IN_QUEUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_OPEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_TM50_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_TM50_OLD_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MOID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TALIMAT_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Kıymet Dönüşümlerinin batch şeklinde Onaylanması" fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 * @version v1.0 12.10.2004
 */
@Component(name = MksComponent.UnknownShare)
public class BP16 {

	@MksService(serviceName = MksServiceEnum.BP16_UPDATE)
	public SP processOrderBP16(SP sp) throws KSPException {
		SP temp = new SP();
		Session session = null;
		SP message = new SP();
		SP spout = null;

		AddDefCodeTrans addDefCodeTrans = null;

		if (!sp.existsKey(PARAM_KEY_MESSAGE_OID)) {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put(PARAM_KEY_RECEIVER,             "MKK");
			message.put(PARAM_KEY_SENDER,               KSPConstants.MKK_BATCH_USER);
			message.put(PARAM_KEY_SENDER_MEMBER,        "MKK");
			message.put(PARAM_KEY_XML,                  "No SmartCard is present");
			message.put(PARAM_KEY_SIGN,                 "");
			message.put(PARAM_KEY_PREPARATION_DATE,     new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_RECEIVED_DATE,        new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_SENDER_REFERENCE,     "");
			message.put(PARAM_KEY_PURPOSE,              UnknownShareConstants.PURPOSE_BP16_BATCH_UPDATE);
			message.put(PARAM_KEY_VERSION,              KSPConstants.VERSION);
			message.put(PARAM_KEY_TYPE,                 KSPConstants.BATCH_MSG_TYPE);
			message.put(PARAM_KEY_MSG_CHANNEL,          String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			spout = ServiceExecuter.executeInNewTx(message);
			spout.putAll(message);
		}
		else {
			spout = new SP();
			spout.put(PARAM_KEY_MESSAGE_OID, sp.getAsString(PARAM_KEY_MESSAGE_OID));
			spout.put(PARAM_KEY_MSG_FUNCTION_OID, sp.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			spout.put(PARAM_KEY_SENDER_MEMBER_OID, sp.getAsString(PARAM_KEY_SENDER_MEMBER_OID));
		}

		try {

			String refNo = "";
			if (sp.existsKey(PARAM_KEY_REF_NO)) {
				refNo = sp.getAsString(PARAM_KEY_REF_NO);
				MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 refNo: " + refNo);
			}
			session = HibernateUtil.getSession();
			int refNum = 0;
			SP refSP = UnknownShareUtil.getAddDefTransInformationForApprove(refNo);
			refNum = refSP.getSize(PARAM_KEY_LIST);
			sp.put(KSPConstants.JOB_QUERY_SIZE, refNum);

			if (refNum <= 0) 
				throw new KSPException(ErrorConstants.TM281_errorCode, "Dönüşüm yapılacak kayıt olmalıdır.");
			
			for (int i = 0; i < refNum; i++) {

				try {
					StringBuilder sqlStr = new StringBuilder();
					sqlStr.append("SELECT ");
					sqlStr.append("       MBRS.OBJID MOID, ");
					sqlStr.append("       AIM.CSD_ACC_ID_OID, ");
					sqlStr.append("       BLNCS.SUB_ACC_CODE_OID, ");
					sqlStr.append("       BLNCS.ISIN_MIC_OID, ");
					sqlStr.append("       BLNCS.ADD_DEF_CODE_OID, ");
					sqlStr.append("       BLNCS.BALANCE, ");
					sqlStr.append("       BLNCS.OBJID BOID ");
					sqlStr.append("  FROM ");
					sqlStr.append("       BALANCES BLNCS, ");
					sqlStr.append("       ACCS_IN_MBRS AIM, ");
					sqlStr.append("       MEMBERS MBRS ");
					sqlStr.append(" WHERE  ");
					sqlStr.append("       AIM.RECORD_STATUS='A' ");
					sqlStr.append("       AND MBRS.RECORD_STATUS='A'   ");
					sqlStr.append("       AND BLNCS.IS_LAST='E' ");
					sqlStr.append("       AND AIM.MBR_ID_OID=MBRS.OBJID  ");
					sqlStr.append("       AND BLNCS.CSD_ACC_ID_OID=AIM.CSD_ACC_ID_OID ");

					String msgId = UnknownShareUtil.getMessageByOid(refSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_MESSAGE_OID)).getAsString(PARAM_KEY_MESSAGE_ID);
					String orderNo = refSP.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ORDER_NO);
					MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 MESSAGE_ID: " + msgId + " ORDER_NO: " + orderNo);
					addDefCodeTrans = UnknownShareUtil.getAddDefTransInformation(msgId, new BigDecimal(orderNo));

					MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 ADD_DEF_CODE_TRANS objid: " + addDefCodeTrans.getObjid());

					SP spin = new SP();
					spin.put(PARAM_KEY_MESSAGE_OID, spout.getAsString(PARAM_KEY_MESSAGE_OID));
					spin.put(PARAM_KEY_SENDER_MEMBER_OID, spout.existsAndNotBlank(PARAM_KEY_SENDER_MEMBER_OID) ? spout.getAsString(PARAM_KEY_SENDER_MEMBER_OID) : "");
					spin.put(PARAM_KEY_ORDER_NO, i + 1);

					if (addDefCodeTrans.getMbrIdOid() != null && !addDefCodeTrans.getMbrIdOid().equals("")) {
						sqlStr.append("AND MBRS.OBJID= ? ");
						spin.put(PARAM_KEY_MBR_ID_OID, addDefCodeTrans.getMbrIdOid());
					}
					if (addDefCodeTrans.getInvAccIdOid() != null && !addDefCodeTrans.getInvAccIdOid().equals("")) {
						sqlStr.append("AND AIM.CSD_ACC_ID_OID= ? ");
						spin.put(PARAM_KEY_INV_ACC_ID_OID, addDefCodeTrans.getInvAccIdOid());
					}
					if (addDefCodeTrans.getOldAddDefOid() != null && !addDefCodeTrans.getOldAddDefOid().equals("")) {
						sqlStr.append("AND BLNCS.ADD_DEF_CODE_OID= ? ");
						spin.put(PARAM_KEY_OLD_ADD_DEF_OID, addDefCodeTrans.getOldAddDefOid());
					}
					if (addDefCodeTrans.getInvSubAccIdOid() != null && !addDefCodeTrans.getInvSubAccIdOid().equals("")) {
						sqlStr.append("AND BLNCS.SUB_ACC_CODE_OID= ? ");
						spin.put(PARAM_KEY_INV_SUB_ACC_ID_OID, addDefCodeTrans.getInvSubAccIdOid());
					}
					if (addDefCodeTrans.getOldIsinMicOid() != null && !addDefCodeTrans.getOldIsinMicOid().equals("")) {
						sqlStr.append("AND BLNCS.ISIN_MIC_OID= ? ");
						spin.put(PARAM_KEY_OLD_ISIN_MIC_OID, addDefCodeTrans.getOldIsinMicOid());
					}
					if (addDefCodeTrans.getAmount() != null && addDefCodeTrans.getAmount().signum() > 0) {
						sqlStr.append("AND BLNCS.BALANCE>= ? ");
						spin.put(PARAM_KEY_AMOUNT, addDefCodeTrans.getAmount());
					}
					else {
						sqlStr.append("AND BLNCS.BALANCE > 0");
					}

					spin.put(PARAM_KEY_SQL, sqlStr.toString());
					spin.put(PARAM_KEY_ADD_DEF_CODE_TRANS_OID, addDefCodeTrans.getObjid());
					spin.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID, (addDefCodeTrans.getAddDefOid() == null ? "" : addDefCodeTrans.getAddDefOid()));
					spin.put(PARAM_KEY_NEW_ISIN_MIC_OID, addDefCodeTrans.getIsinMicOid());
					spin.put(PARAM_KEY_ISIN_MIC_OID, addDefCodeTrans.getOldIsinMicOid());
					spin.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeTrans.getOldAddDefOid() == null ? "" : addDefCodeTrans.getOldAddDefOid());

					if (addDefCodeTrans.getAmount() != null && addDefCodeTrans.getAmount().signum() > 0)
						spin.put(PARAM_KEY_AMOUNT, addDefCodeTrans.getAmount());
					
					if (addDefCodeTrans.getMbrIdOid() != null) {
						spin.put(PARAM_KEY_MEMBER, addDefCodeTrans.getMbrIdOid());
						MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 MEMBER MBR_ID_OID: " + addDefCodeTrans.getMbrIdOid());
					}
					if (addDefCodeTrans.getInvAccIdOid() != null) {
						spin.put(PARAM_KEY_ACCOUNT, addDefCodeTrans.getInvAccIdOid());
						MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 ACCOUNT INV_ACC_ID_OID: " + addDefCodeTrans.getInvAccIdOid());
					}
					if (addDefCodeTrans.getInvSubAccIdOid() != null)
						spin.put(PARAM_KEY_SUB_ACCOUNT, addDefCodeTrans.getInvSubAccIdOid());

					/* Hak Kullanım Kontrolü için gerekli */
					spin.put(PARAM_KEY_TRANS_DATE, addDefCodeTrans.getTransformDate());

					String talimatKodu = addDefCodeTrans.getTalimatKodu() != null ? addDefCodeTrans.getTalimatKodu() : "";

					MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 talimatKodu: " + talimatKodu);

					Message msg = session.get(Message.class, addDefCodeTrans.getMsgIdOid());
					MsgFunction msgFunction = CacheHelper.getCacheByOid(msg.getMsgFunctionOid(), MsgFunction.class);

					if (addDefCodeTrans.getAkTransfAppDate() != null) 
						spin.put(PARAM_KEY_AK_TRANSF_APP_DATE, addDefCodeTrans.getAkTransfAppDate());
					
					if (talimatKodu.equals("") && !UnknownShareConstants.PURPOSE_NEW_BP14.equals(msgFunction.getMsgFunction())) {
						if (addDefCodeTrans.getAkTransfAppDate() != null) {
							talimatKodu = "HATDC-HATDG";
							addDefCodeTrans.setTalimatKodu(talimatKodu);
							EntityUtil.saveOrUpdateEntity(addDefCodeTrans);
							
						}
						else if (addDefCodeTrans.getMbrIdOid() == null
								&& addDefCodeTrans.getInvAccIdOid() == null
								&& addDefCodeTrans.getInvSubAccIdOid() == null
								&& addDefCodeTrans.getAddDefOid() == null
								&& addDefCodeTrans.getOldAddDefOid() == null) {
							talimatKodu = "MAKBC-MAKBG";
							addDefCodeTrans.setTalimatKodu(talimatKodu);
							EntityUtil.saveOrUpdateEntity(addDefCodeTrans);
						}
					}
					session.flush();
					
					spin.put(PARAM_KEY_TALIMAT_KODU, talimatKodu);
					if (!StringUtils.isEmpty(addDefCodeTrans.getPlListOid())) {
						spin.put(PARAM_KEY_PL_LIST_OID, addDefCodeTrans.getPlListOid());
						MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 PL_LIST_OID: " + addDefCodeTrans.getPlListOid());
					}
					
					if (sp.existsAndNotBlank(PARAM_KEY_BP16_ERROR_NOTIF_PARAM))
						spin.put(PARAM_KEY_BP16_ERROR_NOTIF_PARAM, sp.getAsString(PARAM_KEY_BP16_ERROR_NOTIF_PARAM));
					else
						spin.put(PARAM_KEY_BP16_ERROR_NOTIF_PARAM, "Y");
					spin.setServiceName(MksServiceEnum.BP16_UPDATE_APPROVE);

					if (null == addDefCodeTrans.getMbrIdOid() && null == addDefCodeTrans.getInvAccIdOid() &&
							null == addDefCodeTrans.getInvSubAccIdOid() && null == addDefCodeTrans.getAddDefOid() &&
							null == addDefCodeTrans.getOldAddDefOid()) {
						spin.put(PARAM_KEY_IN_QUEUE, true);
						MkkLogger.log(MkkLevel.INFO, "BP16 processOrderBP16 run IN_QUEUE ");
					}

					spin.put(PARAM_KEY_ADD_DEF_CODE_MSG_OID, addDefCodeTrans.getMsgIdOid());
					ServiceExecuter.executeInNewTx(spin);

					EntityUtil.lockObjectWithNoWait(addDefCodeTrans);
					
					addDefCodeTrans.setInvAccIdOid(((addDefCodeTrans.getInvAccIdOid() != null) ? addDefCodeTrans.getInvAccIdOid() : ""));
					addDefCodeTrans.setInvSubAccIdOid(((addDefCodeTrans.getInvSubAccIdOid() != null) ? addDefCodeTrans.getInvSubAccIdOid() : ""));
					addDefCodeTrans.setMbrIdOid(((addDefCodeTrans.getMbrIdOid() != null) ? addDefCodeTrans.getMbrIdOid() : ""));
					addDefCodeTrans.setOldAddDefOid(((addDefCodeTrans.getOldAddDefOid() != null) ? addDefCodeTrans.getOldAddDefOid() : ""));

					addDefCodeTrans.setOpStat(KSPConstants.BP_LAPPROVE);
					
					EntityUtil.saveOrUpdateEntity(addDefCodeTrans);
					session.flush();
					
					if (StringUtils.equals(UnknownShareConstants.INST_MAKBC_MAKBG, talimatKodu)) {
						IsinsMic isinMic = session.get(IsinsMic.class, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
						IsinsMic newIsinMic = session.get(IsinsMic.class, spin.getAsString(PARAM_KEY_NEW_ISIN_MIC_OID));
						SP tempSP = new SP();

						tempSP.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ISIN_CAPITAL);
						tempSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
						tempSP.put(PARAM_KEY_CHANNEL, "BP16");

						tempSP.put(PARAM_KEY_ISIN, newIsinMic.getIsin().getIsin());
						tempSP.put(PARAM_KEY_CAPITAL, newIsinMic.getIsin().getCapital().add(isinMic.getIsin().getCapital()));
						ServiceExecuter.execute(tempSP);

						tempSP.put(PARAM_KEY_ISIN, isinMic.getIsin().getIsin());
						tempSP.put(PARAM_KEY_CAPITAL, new BigDecimal(0));
						ServiceExecuter.execute(tempSP);

						tempSP.setServiceName(MksServiceEnum.UPDATE_ISINMIC_SEC_STAT);
						tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
						tempSP.put(PARAM_KEY_SEC_STAT, KSPConstants.PASIF);
						ServiceExecuter.execute(tempSP);
					}

				}
				catch (KSPException e1) {

					if (StringUtils.equals(e1.getCode(),     ErrorConstants.T073_errorCode) ||
							StringUtils.equals(e1.getCode(), ErrorConstants.B032_errorCode) ||
							StringUtils.equals(e1.getCode(), ErrorConstants.B064_errorCode)) {
						
						EntityUtil.refreshEntity(addDefCodeTrans);						
						addDefCodeTrans.setErrorCode(e1.getCode());
						EntityUtil.saveOrUpdateEntity(addDefCodeTrans);
						session.flush();
						
						if ((sp.existsKey(PARAM_KEY_BP16_ERROR_NOTIF_PARAM) && sp.getAsString(PARAM_KEY_BP16_ERROR_NOTIF_PARAM).equals(KSPConstants.EVET))
								|| StringUtils.equals(e1.getCode(), ErrorConstants.B064_errorCode)) {

							String purpose = "BP16_MAIL_PROCESS";

							if (StringUtils.equals(e1.getCode(), ErrorConstants.B064_errorCode)) 
								purpose = UnknownShareConstants.PURPOSE_B064_ERROR_NOTIF;
							
							SP spin = new SP();
							String error = e1.getCode();
							spin.put(PARAM_KEY_ERROR, error);
							spin.put(PARAM_KEY_PURPOSE, purpose);
							spin.put(PARAM_KEY_TYPE, KSPConstants.BILINMEYEN_PAYLAR);
							String errorDesc = UnknownShareUtil.getErrorDesc(error);
							String msgFuncOid = UnknownShareUtil.getDefinedMsgFuncOid(KSPConstants.BILINMEYEN_PAYLAR, purpose);
							spin.put(PARAM_KEY_MSG_FUNCTION_OID, msgFuncOid);
							spin.put(PARAM_KEY_MESSAGE_OID, spout.getAsString(PARAM_KEY_MESSAGE_OID));
							spin.put(PARAM_KEY_SENDER_MEMBER_OID, spout.getAsString(PARAM_KEY_SENDER_MEMBER_OID));
							spin.put(PARAM_KEY_ERROR_DESC, errorDesc);
							spin.put(PARAM_KEY_AMOUNT, addDefCodeTrans.getAmount() == null ? "0" : addDefCodeTrans.getAmount().toString());
							spin.put(PARAM_KEY_MBR_ID, StringUtils.isBlank(addDefCodeTrans.getMbrIdOid()) ? ""
									: UnknownShareUtil.getMemberByOid(addDefCodeTrans.getMbrIdOid()).getAsString(PARAM_KEY_MBR_ID));
							spin.put(PARAM_KEY_ACC_ID, StringUtils.isBlank(addDefCodeTrans.getInvAccIdOid()) ? ""
									: UnknownShareUtil.getAccountByOid(addDefCodeTrans.getInvAccIdOid()).getAsString(PARAM_KEY_ACC_NO));
							spin.put(PARAM_KEY_SUB_ACC_ID, StringUtils.isBlank(addDefCodeTrans.getInvSubAccIdOid()) ? ""
									: UnknownShareUtil.getSubAccountFromOid(addDefCodeTrans.getInvSubAccIdOid()).getAsString("subAccCode"));
							spin.put(PARAM_KEY_ISIN, StringUtils.isBlank(addDefCodeTrans.getIsinMicOid()) ? ""
									: UnknownShareUtil.getIsinFromIsinMicOid(addDefCodeTrans.getIsinMicOid()));
							spin.put(PARAM_KEY_OLD_ADD_DEF, StringUtils.isBlank(addDefCodeTrans.getOldAddDefOid()) ? ""
									: UnknownShareUtil.getAddDefCodeFromAddDefOid(addDefCodeTrans.getOldAddDefOid()));
							spin.put(PARAM_KEY_NEW_ADD_DEF, StringUtils.isBlank(addDefCodeTrans.getAddDefOid()) ? ""
									: UnknownShareUtil.getAddDefCodeFromAddDefOid(addDefCodeTrans.getAddDefOid()));
							spin.put(PARAM_KEY_DATE, addDefCodeTrans.getTransformDate());
							UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf("1"), error, errorDesc);
						}
					}
					else {
						UnknownShareUtil.callNotificationInNewTx(spout, String.valueOf("1"), e1.getCode(), e1.getMessage());
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					UnknownShareUtil.callNotificationInNewTx(spout, String.valueOf("1"), ErrorConstants.SYS0_errorCode, e.getMessage());
				}
			}
		}
		catch (KSPException e) {
			UnknownShareUtil.callNotificationInNewTx(spout, String.valueOf("1"), e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return temp;

	}

	@MksService(serviceName = MksServiceEnum.BP16_UPDATE_APPROVE)
	public SP processOrderApprove(SP sp) throws KSPException {

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		String kiymetStatus = "";
		BigDecimal amount = null;

		String oldSecStat = null;
		String isinMicOidOld = null;

		String talimatKodu = sp.existsKey(PARAM_KEY_TALIMAT_KODU) ? sp.getAsString(PARAM_KEY_TALIMAT_KODU) : "";
		String plListOid = sp.existsKey(PARAM_KEY_PL_LIST_OID) ? sp.getAsString(PARAM_KEY_PL_LIST_OID) : "";
		
		if (sp.existsKey(PARAM_KEY_AMOUNT) && !sp.getAsString(PARAM_KEY_AMOUNT).trim().equals("") ) 			
			amount = new BigDecimal(sp.get(PARAM_KEY_AMOUNT).toString());			
		
		MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove TALIMAT_KODU " + talimatKodu);
		MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove PL_LIST_OID " + plListOid);

		try {

			oldSecStat = UnknownShareUtil.getIsinStatFromIsinMicOid(sp.getAsString(PARAM_KEY_ISIN_MIC_OID));
			isinMicOidOld = sp.getAsString(PARAM_KEY_ISIN_MIC_OID);

			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove ISIN_MIC_OID " + isinMicOidOld);

			kiymetStatus = UnknownShareUtil.getIsinStatFromIsinMicOid(sp.getAsString(PARAM_KEY_ISIN_MIC_OID));

			UnknownShareUtil.updateIsinStatFromIsinMicOid(isinMicOidOld, KSPConstants.SENDER, sp.getAsString(PARAM_KEY_MESSAGE_OID));

			SP nadDefSP = new SP();
			SP oadDefSP = new SP();
			if (sp.existsAndNotBlank(PARAM_KEY_NEW_ADD_DEF_CODE_OID)) 
				nadDefSP = UnknownShareUtil.getSecAddDefByOid(sp.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID));
			
			if (sp.existsAndNotBlank(PARAM_KEY_ADD_DEF_CODE_OID)) 
				oadDefSP = UnknownShareUtil.getSecAddDefByOid(sp.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));
			
			// Specte yer alan 2.a
			// (RU_EXIST == 1) ise vardır. (RU_EXIST == 0) ise yoktur.
			if ((oadDefSP.existsAndNotEmpty(PARAM_KEY_IS_OPEN) && nadDefSP.existsAndNotEmpty(PARAM_KEY_IS_OPEN))
					&& ((oadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N") && nadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("Y"))
							|| (oadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("Y") && nadDefSP.getAsString(PARAM_KEY_IS_OPEN).equals("N")))) {

				if (UnknownShareUtil.isRuExistsAtDateForIsin(sp.getAsString(PARAM_KEY_ISIN_MIC_OID), new MKKDateTime(sp.getAsString(PARAM_KEY_TRANS_DATE)))
						.getAsString(PARAM_KEY_RU_EXIST).equals("1")) {
					if(!UnknownShareUtil.isRightUsingExceptionIsin(sp.getAsString(PARAM_KEY_ISIN_MIC_OID)))
						throw new KSPException(ErrorConstants.T073_errorCode,
							"Dönüşüm yapılan ek tanımın halka açık kapalı kısmı 'kapalı', yeni ek tanım kodu açık ve ilgili ISIN için dönüşüm tarihi, hak kullanım işlem tarihinden büyük olmalıdır");
				}
				else if ((sp.existsKey(PARAM_KEY_BP16_ERROR_NOTIF_PARAM) && sp.getAsString(PARAM_KEY_BP16_ERROR_NOTIF_PARAM).equals(KSPConstants.EVET))
						&& (sp.existsAndNotBlank(PARAM_KEY_AK_TRANSF_APP_DATE) && UnknownShareUtil.isRuExistsAtDate(sp.getAsString(PARAM_KEY_ISIN_MIC_OID),
								new MKKDateTime(sp.getAsString(PARAM_KEY_TRANS_DATE)), new MKKDateTime(sp.getAsString(PARAM_KEY_AK_TRANSF_APP_DATE))))) {
					// burası degisecek
					SP spNotifHKControl = new SP();

					spNotifHKControl.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_BP16_HK_CONTROL_NOTIF);
					spNotifHKControl.put(PARAM_KEY_TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spNotifHKControl.put(PARAM_KEY_MSG_FUNCTION_OID, UnknownShareUtil.getDefinedMsgFuncOid(KSPConstants.BILINMEYEN_PAYLAR,
							UnknownShareConstants.PURPOSE_BP16_HK_CONTROL_NOTIF));
					spNotifHKControl.put(PARAM_KEY_MESSAGE_OID, sp.getAsString(PARAM_KEY_MESSAGE_OID));
					spNotifHKControl.put(PARAM_KEY_SENDER_MEMBER_OID, sp.getAsString(PARAM_KEY_SENDER_MEMBER_OID));
					spNotifHKControl.put(PARAM_KEY_AMOUNT, sp.existsAndNotBlank(PARAM_KEY_MEMBER) ? sp.getAsString(PARAM_KEY_AMOUNT) : "");
					spNotifHKControl.put(PARAM_KEY_MBR_ID,
							sp.existsAndNotBlank(PARAM_KEY_MEMBER) ? UnknownShareUtil.getMemberByOid(sp.getAsString(PARAM_KEY_MEMBER)).getAsString(PARAM_KEY_MBR_ID) : "");
					spNotifHKControl.put(PARAM_KEY_ACC_ID,
							sp.existsAndNotBlank(PARAM_KEY_ACCOUNT) ? UnknownShareUtil.getAccountByOid(sp.getAsString(PARAM_KEY_ACCOUNT)).getAsString(PARAM_KEY_ACC_NO) : "");
					spNotifHKControl.put(PARAM_KEY_SUB_ACC_ID, sp.existsAndNotBlank(PARAM_KEY_SUB_ACCOUNT)
							? UnknownShareUtil.getSubAccountFromOid(sp.getAsString(PARAM_KEY_SUB_ACCOUNT)).getAsString("subAccCode") : "");
					spNotifHKControl.put(PARAM_KEY_ISIN, sp.existsAndNotBlank(PARAM_KEY_NEW_ISIN_MIC_OID)
							? UnknownShareUtil.getIsinFromIsinMicOid(sp.getAsString(PARAM_KEY_NEW_ISIN_MIC_OID)) : "");
					spNotifHKControl.put(PARAM_KEY_OLD_ADD_DEF, sp.existsAndNotBlank(PARAM_KEY_ADD_DEF_CODE_OID)
							? UnknownShareUtil.getAddDefCodeFromAddDefOid(sp.getAsString(PARAM_KEY_ADD_DEF_CODE_OID)) : "");
					spNotifHKControl.put(PARAM_KEY_NEW_ADD_DEF, sp.existsAndNotBlank(PARAM_KEY_NEW_ADD_DEF_CODE_OID)
							? UnknownShareUtil.getAddDefCodeFromAddDefOid(sp.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID)) : "");
					spNotifHKControl.put(PARAM_KEY_DATE, sp.getAsString(PARAM_KEY_TRANS_DATE));
					UnknownShareUtil.callNotificationInNewTx(spNotifHKControl, String.valueOf("1"), ErrorConstants._0000_errorCode,
							"Hatasız Kaydedilmiştir");
				}
			}

			if (amount != null && sp.existsKey(PARAM_KEY_MEMBER) && sp.existsKey(PARAM_KEY_ACCOUNT) && sp.existsKey(PARAM_KEY_SUB_ACCOUNT) && sp.existsKey(PARAM_KEY_ISIN_MIC_OID)
					&& sp.existsKey(PARAM_KEY_ADD_DEF_CODE_OID) && sp.existsKey(PARAM_KEY_MESSAGE_OID) && sp.existsKey(PARAM_KEY_ORDER_NO)) {
				String mbrIdOid = sp.getAsString(PARAM_KEY_MEMBER);
				String account = sp.getAsString(PARAM_KEY_ACCOUNT);
				String subAccount = sp.getAsString(PARAM_KEY_SUB_ACCOUNT);
				String isinMicOid = sp.getAsString(PARAM_KEY_ISIN_MIC_OID);
				String addDefCodeOid = sp.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);

				MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove addDefCodeOid " +
						" account: " + account +
						" subAccount: " + subAccount +
						" isinMicOid: " + isinMicOid +
						" mbrIdOid: " + mbrIdOid);

				if (UnknownShareUtil.getBalance(addDefCodeOid, account, subAccount, isinMicOid, mbrIdOid).isEmpty()) {
					throw new KSPException(ErrorConstants.B032_errorCode, " Bakiye olmalıdır");
				}
				else if (amount
						.subtract(new BigDecimal(
								UnknownShareUtil.getBalance(addDefCodeOid, account, subAccount, isinMicOid, mbrIdOid).getAsString(PARAM_KEY_BALANCE)))
						.signum() > 0) {
					throw new KSPException(ErrorConstants.B032_errorCode, " Yeterli bakiye olmalıdır");
				}
			}		

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sp.getAsString(PARAM_KEY_SQL));
			int index = 0;
			if (sp.existsKey(PARAM_KEY_MBR_ID_OID)) 
				stmt.setString(++index, sp.getAsString(PARAM_KEY_MBR_ID_OID));
			
			if (sp.existsKey(PARAM_KEY_INV_ACC_ID_OID)) 
				stmt.setString(++index, sp.getAsString(PARAM_KEY_INV_ACC_ID_OID));

			if (sp.existsKey(PARAM_KEY_OLD_ADD_DEF_OID)) 
				stmt.setString(++index, sp.getAsString(PARAM_KEY_OLD_ADD_DEF_OID));
			
			if (sp.existsKey(PARAM_KEY_INV_SUB_ACC_ID_OID)) 
				stmt.setString(++index, sp.getAsString(PARAM_KEY_INV_SUB_ACC_ID_OID));
			
			if (sp.existsKey(PARAM_KEY_OLD_ISIN_MIC_OID)) 
				stmt.setString(++index, sp.getAsString(PARAM_KEY_OLD_ISIN_MIC_OID));

			if (sp.existsKey(PARAM_KEY_AMOUNT)) 
				stmt.setBigDecimal(++index, new BigDecimal(sp.getAsString(PARAM_KEY_AMOUNT)));

			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove executing SQL  ");
			result = stmt.executeQuery();
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove starting resultSet loop");

			int count = 0;
			while (result.next()) {

				MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove record [" + count + "]  ");
				String column1 = result.getString(PARAM_KEY_MOID);
				String column2 = result.getString(PARAM_KEY_CSD_ACC_ID_OID);
				String column3 = result.getString(PARAM_KEY_SUB_ACC_CODE_OID);
				String column4 = result.getString(PARAM_KEY_ISIN_MIC_OID);
				String column5 = result.getString(PARAM_KEY_ADD_DEF_CODE_OID);
				String column6 = (sp.existsKey(PARAM_KEY_AMOUNT) ? sp.getAsString(PARAM_KEY_AMOUNT) : result.getString(PARAM_KEY_BALANCE));
				String column7 = result.getString(PARAM_KEY_BOID);

				SP tempSP = new SP();
				tempSP.putAll(sp);
				tempSP.put(PARAM_KEY_MBR_ID_OID, column1);
				tempSP.put(PARAM_KEY_ACC_NO_OID, column2);
				tempSP.put(PARAM_KEY_SUB_ACC_OID, column3);
				tempSP.put(PARAM_KEY_ISIN_MIC_OID, column4);
				tempSP.put(PARAM_KEY_ADD_DEF_CODE_OID, column5);
				tempSP.put(PARAM_KEY_AMOUNT, column6);
				tempSP.put(PARAM_KEY_BALANCE_OID, column7);
				MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove BALANCE_OID " + column7);
				tempSP.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID, sp.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID));
				tempSP.put(PARAM_KEY_NEW_ISIN_MIC_OID, sp.getAsString(PARAM_KEY_NEW_ISIN_MIC_OID));
				tempSP.put(PARAM_KEY_TALIMAT_KODU, talimatKodu);
				if (!plListOid.equals(""))
					tempSP.put(PARAM_KEY_PL_LIST_OID, plListOid);

				if (sp.existsKey(PARAM_KEY_IN_QUEUE)) {
					tempSP.put(PARAM_KEY_IN_QUEUE, true);
					MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove run IN_QUEUE ");
				}

				processOrderApproveRecord(tempSP);
				count++;
			}

			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove all records processed ");
			if (sp.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID).equals("") &&
					sp.getAsString(PARAM_KEY_ADD_DEF_CODE_OID).equals("") &&
					!sp.existsKey(PARAM_KEY_AMOUNT) && !sp.existsKey(PARAM_KEY_MEMBER) && !sp.existsKey(PARAM_KEY_ACCOUNT) &&
					!sp.existsKey(PARAM_KEY_SUB_ACCOUNT)) {

				SP tmpSp = UnknownShareUtil.getTemerrutList(sp.getAsString(PARAM_KEY_ISIN_MIC_OID), sp.getAsString(PARAM_KEY_ADD_DEF_CODE_OID),
						(new MKKDateTime(true)).toString());

				int listSize = tmpSp.getSize(PARAM_KEY_LIST);

				for (int l = 0; l < listSize; l++) {
					SP spSendParams = new SP();
					spSendParams.setServiceName(MksServiceEnum.SDD_SET_INV_SEC_DEFAULTS);
					if (!sp.getAsString(PARAM_KEY_NEW_ISIN_MIC_OID).equals("")) 
						spSendParams.put(PARAM_KEY_ISIN_MIC_OID, sp.getAsString(PARAM_KEY_NEW_ISIN_MIC_OID));
					
					if (!sp.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID).equals("")) 
						spSendParams.put(PARAM_KEY_ADD_DEF_CODE_OID, sp.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID));
					
					spSendParams.put(PARAM_KEY_OBJID, tmpSp.get(PARAM_KEY_LIST, l, PARAM_KEY_OBJID));
					spSendParams.put(PARAM_KEY_BALANCE, tmpSp.get(PARAM_KEY_LIST, l, PARAM_KEY_AMOUNT));
					ServiceExecuter.execute(spSendParams);
				}

				// Eski kıymeti iptal için balance 0 olarak çağırılır.
				for (int l = 0; l < listSize; l++) {
					SP spSendParams = new SP();
					spSendParams.setServiceName(MksServiceEnum.SDD_SET_INV_SEC_DEFAULTS);
					if (!sp.getAsString(PARAM_KEY_ISIN_MIC_OID).equals("")) 
						spSendParams.put(PARAM_KEY_ISIN_MIC_OID, sp.getAsString(PARAM_KEY_ISIN_MIC_OID));
					
					if (!sp.getAsString(PARAM_KEY_ADD_DEF_CODE_OID).equals("")) 
						spSendParams.put(PARAM_KEY_ADD_DEF_CODE_OID, sp.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));
					
					spSendParams.put(PARAM_KEY_OBJID, tmpSp.get(PARAM_KEY_LIST, l, PARAM_KEY_OBJID));
					spSendParams.put(PARAM_KEY_BALANCE, "0");
					ServiceExecuter.execute(spSendParams);
				}
				UnknownShareUtil.updateIsinStatFromIsinMicOid(isinMicOidOld, oldSecStat, sp.getAsString(PARAM_KEY_MESSAGE_OID));

			}
		}
		catch (Exception e) {
			UnknownShareUtil.updateIsinStatFromIsinMicOid(isinMicOidOld, oldSecStat, sp.getAsString(PARAM_KEY_MESSAGE_OID));
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);

			if (!kiymetStatus.equals(""))
				UnknownShareUtil.updateIsinStatFromIsinMicOid(sp.getAsString(PARAM_KEY_ISIN_MIC_OID), kiymetStatus, sp.getAsString(PARAM_KEY_MESSAGE_OID));
		}
		return new SP();
	}

	/**
	 * Sistemde yer alan onay statüsündeki, bazı alanları eksik olan kayıtlara uygun olan kıymetlerin talimatlarının yaratıldığı, kıymetler arası bakiye transferlerinin gerçekleştiği metot.
	 * 
	 * @param spin Dönüşümü gerçekleşecek olan kıymetin bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws Exception
	 */
	public static void processOrderApproveRecord(SP spin) throws KSPException {

		try {

			String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String addDefCodeMsgOid = spin.getAsString(PARAM_KEY_ADD_DEF_CODE_MSG_OID);
			BigDecimal orderNo = new BigDecimal(spin.getAsString(PARAM_KEY_ORDER_NO));

			String talimatKodu = spin.getAsString(PARAM_KEY_TALIMAT_KODU);
			String oldAddDefOid = spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			String newAddDefOid = spin.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE_OID);
			
			if (newAddDefOid.equals("")) 
				newAddDefOid = oldAddDefOid;
			
			String newIsinMicOid = spin.getAsString(PARAM_KEY_NEW_ISIN_MIC_OID);
			String oldIsinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);

			String mbrOid = spin.getAsString(PARAM_KEY_MBR_ID_OID);
			String invAccOid = spin.getAsString(PARAM_KEY_ACC_NO_OID);
			String invSubAccOid = spin.getAsString(PARAM_KEY_SUB_ACC_OID);

			BigDecimal amount = new BigDecimal(spin.get(PARAM_KEY_AMOUNT).toString());
			String balanceOid = spin.getAsString(PARAM_KEY_BALANCE_OID);
			String plListOid = spin.existsKey(PARAM_KEY_PL_LIST_OID) ? spin.getAsString(PARAM_KEY_PL_LIST_OID) : "";

			SP service = new SP();

			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD MESSAGE_OID  " + msgOid);
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD ORDER_NO  " + orderNo);
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD MBR_OID  " + mbrOid);
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD ACC_OID  " + invAccOid);
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD SUB_ACCOUNT_OID  " + invSubAccOid);
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD OLD_ISIN_MIC_OID  " + oldIsinMicOid);
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD NEW_ISIN_MIC_OID  " + newIsinMicOid);
			MkkLogger.log(MkkLevel.INFO, "BP16 processOrderApprove_RECORD AMOUNT  " + amount);

			service.put(PARAM_KEY_MBR_OID, mbrOid);
			service.put(PARAM_KEY_ORDER_NO, orderNo);
			service.put(PARAM_KEY_BALANCE_OID, balanceOid);
			service.put(PARAM_KEY_ACC_OID, invAccOid);
			service.put(PARAM_KEY_OLD_ADD_DEF_CODE_OID, oldAddDefOid);
			service.put(PARAM_KEY_AMOUNT, amount);
			service.put(PARAM_KEY_OLD_ISIN_MIC_OID, oldIsinMicOid);
			service.put(PARAM_KEY_SUB_ACCOUNT_OID, invSubAccOid);
			service.put(PARAM_KEY_MESSAGE_OID, msgOid);
			service.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID, newAddDefOid);
			service.put(PARAM_KEY_NEW_ISIN_MIC_OID, newIsinMicOid);
			service.put(PARAM_KEY_MSG_TYPE, "BP");
			service.put(PARAM_KEY_ACIKLAMA, "Kıymet Bakımı Ek Tanım Dönüşüm İşlemi");
			service.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50);

			if (!talimatKodu.equals("")) {
				service.put(PARAM_KEY_MKK_TM50_OLD_INST_CODE, talimatKodu.substring(0, talimatKodu.indexOf("-")));
				service.put(PARAM_KEY_MKK_TM50_INST_CODE, talimatKodu.substring(talimatKodu.indexOf("-") + 1));
				if (talimatKodu.equals(KSPConstants.ELUS_KIYMET_BAKIYESININ_CIKIS_TALIMATI + "-" + KSPConstants.ELUS_KIYMET_BAKIYESININ_GIRIS_TALIMATI)) {
					service.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50_INSTANT);
					service.put(PARAM_KEY_ISIN_MIC_OID, newIsinMicOid);
					service.put(PARAM_KEY_MESSAGE_OID, addDefCodeMsgOid);
				}
			}
			if (!plListOid.equals(""))
				service.put(PARAM_KEY_PL_LIST_OID, plListOid);

			if (spin.existsKey(PARAM_KEY_IN_QUEUE))
				ServiceExecuter.executeBatchInQueue(service, JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE);
			else
				ServiceExecuter.execute(service);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
		
}