package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DibsASTradeOrders;

@Component(name = MksComponent.Dibs)
public class DibsAS10 {

	/**
	 * ServiceName DIBS_AS10_PROCESS_ONEITEM
	 * 
	 * @param ORDER_INDEX
	 * @param OPER_DATE
	 * @param MBR_ID
	 * @param MBR_ACC_NO
	 * @param INV_ACC_NO
	 * @param MIC_CODE
	 * @param ISIN_CODE
	 * @param ADD_DEF_CODE
	 * @param AS_FLAG
	 * @param OPER_TYPE
	 * @param AMOUNT
	 * @param DESC
	 * 
	 * @param UserType
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_AS10_PROCESS_ONEITEM)
	public SP processOneItem(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			String orderIndex = spIn.getAsString("ORDER_INDEX");
			String mbrId = spIn.getAsString("MBR_ID");
			String mbrAccNo = spIn.getAsString("MBR_ACC_NO");
			String invaccNo = spIn.getAsString("INV_ACC_NO");
			String micCode = spIn.getAsString("MIC_CODE");
			String isinCode = spIn.getAsString("ISIN_CODE");
			String addDefCode = spIn.getAsString("ADD_DEF_CODE");
			String asFlag = spIn.getAsString("AS_FLAG");
			String operType = spIn.getAsString("OPER_TYPE");
			String amount = spIn.getAsString("AMOUNT");
			String desc = spIn.getAsString("DESC");
			String sender = spIn.getAsString("SENDER");
			String userType = DIBSUtil.getUserType(sender);
			SP spMbrId = DIBSUtil.call_ACCOUNT_VALIDATE_MEMBER(mbrId, userType, KSPConstants.DIBS, DIBSConstants.MSG_FUNCTION_AS10,
					KSPConstants.SENDER, micCode);
			String mbrOid = spMbrId.getAsString("MBR_OID");
			SP spIsin = DIBSUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isinCode, micCode, userType, KSPConstants.DIBS,
			        DIBSConstants.MSG_FUNCTION_AS10);
			String isinMicOid = spIsin.getAsString("ISIN_MIC_OID");
			String secClass = DIBSUtil.call_SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID(isinMicOid);
			SP spAddDefCode = DIBSUtil.call_SECURITIES_VALIDATE_SEC_ADDEF(addDefCode, userType, KSPConstants.DIBS,
			        DIBSConstants.MSG_FUNCTION_AS10, mbrId, KSPConstants.SENDER);
			String addDefCodeOid = spAddDefCode.getAsString("ADD_DEF_CODE_OID");

			if (!secClass.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				throw new KSPException(ErrorConstants.DB018_errorCode, "ii.	ISIN kodu DIBS kıymet sınıfına ait olmalıdır");
			}

			String sndrRcvFlag = null;
			if (operType.equals(DIBSConstants.AS_FLAG_S))
				sndrRcvFlag = KSPConstants.SENDER;
			else
				sndrRcvFlag = KSPConstants.RECEIVER;

			SP spInvAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, invaccNo);
			SP spMbrAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);

			if (!spInvAccNo.existsKey("ACC_OID"))
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.MSG_FUNCTION_AS10, mbrId, invaccNo, sndrRcvFlag);

			if (!spMbrAccNo.existsKey("ACC_OID"))
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.MSG_FUNCTION_AS10, mbrId, mbrAccNo, sndrRcvFlag);

			if (StringUtils.equals(spInvAccNo.getAsString("ACC_OID"), spMbrAccNo.getAsString("ACC_OID")))
				throw new KSPException(ErrorConstants.DB056_errorCode);

			String sInvAccOid = spInvAccNo.getAsString("ACC_OID");
			String reasonCodeInv = spInvAccNo.getAsString("REASON_CODE");
			String mbrAccOpStat = spMbrAccNo.getAsString("ACC_OP_STAT");
			String mbrAccBanStat = spMbrAccNo.getAsString("ACC_BANN_STAT");
			String sMbrAccOid = spMbrAccNo.getAsString("ACC_OID");

			MKKDateTime mkdDgLastDate = new MKKDateTime(CacheUtil.getGeneralParamByKeyCode("DG_LAST_DATE", new MKKDateTime(true).toDateString()).getKeyValue());
			if (!(reasonCodeInv.equals("DG") && MKKDateTimeUtil.isAfterDate(mkdDgLastDate, new MKKDateTime(true)))) {
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.MSG_FUNCTION_AS10, mbrId, invaccNo,
						KSPConstants.SENDER);
			}

			SP spMbrAccNoClass = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			String mbrAccClass = spMbrAccNoClass.getAsString("ACC_CLASS");

			if (!(mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI) || mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI))) {
				throw new KSPException(ErrorConstants.Y235_errorCode,
						"Üye A/S Hesabı No hesap sınıfı 4 olan AK Portföy hesabı veya 29 hesap sınıfındaki DBDEPO hesabı olmalıdır");
			}
			if (mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI)) {
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.MSG_FUNCTION_AS10, mbrId, mbrAccNo,
						KSPConstants.SENDER);
			}
			if (mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI)) {
				if (!mbrAccOpStat.equals("A"))
					throw new KSPException(ErrorConstants.DB021_errorCode, "DBDEPO hesabının işlem durumu aktif olmalıdır");
				if (!mbrAccBanStat.equals(KSPConstants.NORMAL_YASAKSIZ))
					throw new KSPException(ErrorConstants.DB022_errorCode, "DBDEPO Hesabının Yasaklılık durumu:A (Normal işlem yapabilir) olmalıdır");
			}

			String subAccCode = KSPConstants.SERBEST;
			String subAccCodeOid = DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(subAccCode);
			BigDecimal balanceInv = DIBSUtil.call_INSTRUCTION_GET_BALANCE(sInvAccOid, subAccCodeOid, isinMicOid, addDefCodeOid);
			BigDecimal balanceMbr = DIBSUtil.call_INSTRUCTION_GET_BALANCE(sMbrAccOid, subAccCodeOid, isinMicOid, addDefCodeOid);

			if (spIn.existsKey("MSG_CHANNEL") && BaseConstants.CHANNEL_ONLINE_INTEGRATION == spIn.get("MSG_CHANNEL").toInteger()) {
				if (!(spIn.getAsString("SENDER_MEMBER").equals(mbrId) || spIn.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE))) {
					throw new KSPException(ErrorConstants.YF19_errorCode,
							"Mesaj? Gönderen Üye Kodu ile ilgili mesajdaki Üye Kodu aynı olmalıdır. Hata Kodu.");
				}

			}
			else {
				if (!(CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString().equals(mbrId) ||
						CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString().equals(KSPConstants.MKK_CODE))) {
					throw new KSPException(ErrorConstants.YF19_errorCode,
							"Mesaj? Gönderen Üye Kodu ile ilgili mesajdaki Üye Kodu aynı olmalıdır. Hata Kodu.");
				}
			}

			if (balanceInv.compareTo(new BigDecimal(amount)) < 0 && asFlag.equals("S")) {
				throw new KSPException(ErrorConstants.B001_errorCode,
						"İlgili MIC kodu + ISIN kodu + Ek tanıma ait Yatırımcı hesabında bakiye olmalidir.");
			}
			if (balanceMbr.compareTo(new BigDecimal(amount)) < 0 && asFlag.equals("B")) {
				throw new KSPException(ErrorConstants.B001_errorCode,
						"İlgili MIC kodu + ISIN kodu + Ek tanıma ait Üye Alım Satım hesabında bakiye olmalidir.");
			}

			if (!addDefCode.equals("A")) {
				throw new KSPException(ErrorConstants.H090_errorCode, "Ek tanım ‘A’ olmalıdır");
			}

			DibsASTradeOrders order = new DibsASTradeOrders();
			order.setAMOUNT(new BigDecimal(amount));
			order.setAsFlag(asFlag);
			order.setCsdAccIdOid(sMbrAccOid);
			order.setDesc(desc);
			order.setErrorCodeOid(ErrorConstants._0000_errorCode);
			order.setInvAccIdOid(sInvAccOid);
			order.setIsinMicOid(isinMicOid);
			order.setMbrIdOid(mbrOid);
			order.setMsgDate(new MKKDateTime(true).getTime());
			order.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			order.setOpStat(DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_GIRIS);
			order.setOpType(operType);
			order.setAddDefCodeOid(addDefCodeOid);
			session = HibernateUtil.getSession();
			session.save(order);
			session.flush();

			SP spAS12 = new SP();
			spAS12.putAll(spIn);
			spAS12.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			spAS12.put("USER_CODE", spIn.getAsString("SENDER"));
			spAS12.put("MSG_TYPE", KSPConstants.DIBS);
			spAS12.put("MSG_PURPOSE", DIBSConstants.AS12_PURPOSE_APPROVE);
			spAS12 = ServiceExecuter.execute(spAS12);

			/**
			 * onaylama yetkisi varsa onaylanır.
			 */
			if (!spAS12.isEmpty()) {
				SP spMsgFunc = new SP();
				spMsgFunc.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				spMsgFunc.put("MSG_FUNC_CODE", DIBSConstants.AS12_PURPOSE_APPROVE);
				spMsgFunc.put("MSG_TYPE_CODE", KSPConstants.DIBS);
				spMsgFunc = ServiceExecuter.execute(spMsgFunc);
				String msgFuncOid = spMsgFunc.getAsString("MSG_FUNC_OID");

				SP tempSp = new SP();
				tempSp.putAll(spIn);

				tempSp.setServiceName(MksServiceEnum.DIBS_ALIMSATIM_AS12_APPROVE);
				tempSp.put("MKK_AS_SENDER", spIn.getAsString("SENDER"));
				tempSp.put("MKK_AS_SENDER_MEMBER", spIn.getAsString("MBR_ID"));
				tempSp.put("ORDER_INDEX", orderIndex);
				tempSp.put("MKK_AS_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				tempSp.put("MKK_AS_MSG_FUNCTION_OID", msgFuncOid);
				tempSp.put("MKK_AS_TYPE", KSPConstants.DIBS);
				tempSp.put("MKK_AS_PURPOSE", DIBSConstants.AS12_PURPOSE_APPROVE);
				tempSp.put("OBJID", order.getObjid());
				tempSp.put("MBR_ID", mbrId);
				tempSp.put("MBR_ACC_NO", mbrAccNo);
				tempSp.put("INV_ACC_NO", invaccNo);
				tempSp.put("MIC", micCode);
				tempSp.put("ISIN", isinCode);
				tempSp.put("ADD_DEF_CODE", addDefCode);
				ServiceExecuter.execute(tempSp);
			}
			else if (spIn.existsKey("MSG_CHANNEL") && BaseConstants.CHANNEL_ONLINE_INTEGRATION == spIn.get("MSG_CHANNEL").toInteger()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Yetki hatası");
			}
			DIBSUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, "", "", "", "", "", "", "", "", false, null);
		}
		catch (Exception e) {
			DIBSUtil.makeNotification(spIn, new KSPException(e).getCode(), "", "", "", "", "", "", "", "", true, e);
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}