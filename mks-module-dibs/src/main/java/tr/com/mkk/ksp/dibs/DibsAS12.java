package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DibsASTradeOrders;

@Component(name = MksComponent.Dibs)
public class DibsAS12 implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_AS12_APPROVE)
	public SP processApprove(SP inSp) throws KSPException {

		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();
		DibsASTradeOrders dibsTradeOrders = null;

		try {

			session = HibernateUtil.getSession();

			String senderMember = inSp.getAsString("MKK_AS_SENDER_MEMBER");
			String sender = inSp.getAsString("MKK_AS_SENDER");
			String objid = inSp.getAsString("OBJID");
			String mbrId = inSp.getAsString("MBR_ID");
			String mbrAccNo = inSp.getAsString("MBR_ACC_NO");
			String invaccNo = inSp.getAsString("INV_ACC_NO");
			String mic = inSp.getAsString("MIC");
			String isin = inSp.getAsString("ISIN");
			String addDefCode = inSp.getAsString("ADD_DEF_CODE");
			String orderIndex = inSp.getAsString("ORDER_INDEX");
			String msgIdOid = inSp.getAsString("MKK_AS_MSG_ID_OID");

			dibsTradeOrders = DIBSUtil.getDibsTradeOrdersByOid(objid);

			// onaylanacak kaydı locklayalim
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dibsTradeOrders);
				session.refresh(dibsTradeOrders);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.DIBS);
			tempSp.put("MSG_PURPOSE", DIBSConstants.AS12_PURPOSE_APPROVE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode,
						"Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			// Aracı kurum kontrolü
			String userType = DIBSUtil.getUserType(sender);
			DIBSUtil.call_ACCOUNT_VALIDATE_MEMBER(mbrId, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_APPROVE, KSPConstants.SENDER,
					mic);

			// Hesap Geçerlilik kontrolü
			SP spInvAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, invaccNo);
			SP spMbrAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			String reasonCodeInv = spInvAccNo.getAsString("REASON_CODE");

			String dgLastDate = CacheUtil.getGeneralParamByKeyCode("DG_LAST_DATE", new MKKDateTime(true).toDateString()).getKeyValue();

			MKKDateTime mkdDgLastDate = new MKKDateTime(dgLastDate);
			if (!(reasonCodeInv.equals("DG") && MKKDateTimeUtil.isAfterDate(mkdDgLastDate, new MKKDateTime(true)))) {
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_APPROVE, mbrId, invaccNo,
						KSPConstants.SENDER);
			}

			SP spMbrAccNoClass = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			String mbrAccClass = spMbrAccNoClass.getAsString("ACC_CLASS");
			String mbrAccOpStat = spMbrAccNo.getAsString("ACC_OP_STAT");
			String mbrAccBanStat = spMbrAccNo.getAsString("ACC_BANN_STAT");

			if (!(mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI) || mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI))) {
				throw new KSPException(ErrorConstants.Y235_errorCode,
						"Üye A/S Hesab? No hesap s?n?f? 4 olan AK Portföy hesab? veya 29 hesap s?n?f?ndaki DBDEPO hesab? olmal?d?r");
			}
			if (mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI)) {
				// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise Hesap
				// Geçerlilik kontrolü yap?l?r
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_APPROVE, mbrId, mbrAccNo,
						KSPConstants.SENDER);
			}
			if (mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI)) {
				// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise Hesap
				// Geçerlilik kontrolü yap?l?r
				if (!mbrAccOpStat.equals("A"))
					throw new KSPException(ErrorConstants.DB021_errorCode, "DBDEPO hesab?n?n i?lem durumu aktif olmal?d?r");
				if (!mbrAccBanStat.equals(KSPConstants.NORMAL_YASAKSIZ))
					throw new KSPException(ErrorConstants.DB022_errorCode, "DBDEPO Hesab?n?n Yasakl?l?k durumu:A (Normal i?lem yapabilir) olmal?d?r");
			}

			// isinmic kontrolü
			DIBSUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, mic, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_APPROVE);

			// Kıymet sınıfı Dibs olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tempSp.put("ISIN", isin);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClassCode = tempSp.getAsString("SEC_CLASS_CODE");
			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
				throw new KSPException(DB018_errorCode,
						"Kıymet sınıfı Dibs olmalı");

			// Ektanım kontrolü
			DIBSUtil.call_SECURITIES_VALIDATE_SEC_ADDEF(addDefCode, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_APPROVE, mbrId,
					KSPConstants.SENDER);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			String serbSubOid = tempSp.get("subAccOid").toString();

			String instDate = new MKKDateTime(true).toDateString();
			String addDefCodeOid = dibsTradeOrders.getAddDefCodeOid();
			String isinMicOid = dibsTradeOrders.getIsinMicOid();
			String instStatus = KSPConstants.ANLIK;
			BigDecimal amount = dibsTradeOrders.getAMOUNT();
			String startDate = new MKKDateTime(true).toDateString();
			String instTime = new MKKDateTime(false).toTimeString();
			String startTime = KSPConstants.DEFAULT_INST_START_TIME;
			String endDate = new MKKDateTime(true).toDateString();
			String endTime = KSPConstants.DEFAULT_INST_END_TIME;
			String pieced = "N";
			BigDecimal priority = new BigDecimal("50");
			BigDecimal csdType = new BigDecimal("0");
			String fromMemberOid = dibsTradeOrders.getMbrIdOid();
			String invAccountOid = dibsTradeOrders.getInvAccIdOid();
			String mbrAccountOid = dibsTradeOrders.getCsdAccIdOid();

			// İşlem türüne göre uygun talimatlar oluşturulur
			if (dibsTradeOrders.getOpType().equals(DIBSConstants.OP_TYPE_IHALE)) {
				if (dibsTradeOrders.getAsFlag().equals(DIBSConstants.AS_FLAG_B)) {
					SP instCodeSp = new SP();
					instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
					instCodeSp.put("MKK_INST_CODE", KSPConstants.IHALEDEN_ALIS_TALIMATI);
					instCodeSp = ServiceExecuter.execute(instCodeSp);
					String instCode = instCodeSp.getAsString("MKK_INST_CODE_OID");

					String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

					tempSp.put("MKK_INST_ID", instId);
					tempSp.put("MKK_INST_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_CODE_OID", instCode);
					tempSp.put("MKK_INST_DATE", instDate);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					tempSp.put("MKK_INST_STATUS", instStatus);
					tempSp.put("MKK_INST_TIME", instTime);
					tempSp.put("MKK_INST_AMOUNT", amount.toString());
					tempSp.put("MKK_INST_REMAINDER", amount.toString());
					tempSp.put("MKK_INST_START_DATE", startDate);
					tempSp.put("MKK_INST_START_TIME", startTime);
					tempSp.put("MKK_INST_END_DATE", endDate);
					tempSp.put("MKK_INST_END_TIME", endTime);
					tempSp.put("MKK_INST_PIECED", pieced);
					tempSp.put("MKK_INST_PRIORITY", priority.toString());
					tempSp.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_FROM_ACC_OID", mbrAccountOid);
					tempSp.put("MKK_INST_TO_ACC_OID", invAccountOid);
					tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
					tempSp.put("MKK_INST_FROM_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_TO_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
					tempSp.put("MKK_INST_MSG_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_MSG_ID_OID", dibsTradeOrders.getMsgIdOid());

					// Yeni Talimat Oluştur.
					tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					try {
						tempSp = ServiceExecuter.execute(tempSp);
					}
					catch (KSPException e) {
						if (e.getCode().equals(B001_errorCode)) {
							throw new KSPException(B074_errorCode, "Bakiye yetersiz");
						}
						else
							throw e;
					}

				}
				else if (dibsTradeOrders.getAsFlag().equals(DIBSConstants.AS_FLAG_S)) {

					SP instCodeSp = new SP();
					instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
					instCodeSp.put("MKK_INST_CODE", KSPConstants.IHALEDEN_SATIS_TALIMATI);
					instCodeSp = ServiceExecuter.execute(instCodeSp);
					String instCode = instCodeSp.getAsString("MKK_INST_CODE_OID");

					String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

					tempSp.put("MKK_INST_ID", instId);
					tempSp.put("MKK_INST_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_CODE_OID", instCode);
					tempSp.put("MKK_INST_DATE", instDate);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					tempSp.put("MKK_INST_STATUS", instStatus);
					tempSp.put("MKK_INST_TIME", instTime);
					tempSp.put("MKK_INST_AMOUNT", amount.toString());
					tempSp.put("MKK_INST_REMAINDER", amount.toString());
					tempSp.put("MKK_INST_START_DATE", startDate);
					tempSp.put("MKK_INST_START_TIME", startTime);
					tempSp.put("MKK_INST_END_DATE", endDate);
					tempSp.put("MKK_INST_END_TIME", endTime);
					tempSp.put("MKK_INST_PIECED", pieced);
					tempSp.put("MKK_INST_PRIORITY", priority.toString());
					tempSp.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_FROM_ACC_OID", invAccountOid);
					tempSp.put("MKK_INST_TO_ACC_OID", mbrAccountOid);
					tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
					tempSp.put("MKK_INST_FROM_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_TO_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
					tempSp.put("MKK_INST_MSG_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_MSG_ID_OID", dibsTradeOrders.getMsgIdOid());

					// Yeni Talimat Oluştur.
					tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					try {
						tempSp = ServiceExecuter.execute(tempSp);
					}
					catch (KSPException e) {
						throw e;
					}
				}
			}
			else if (dibsTradeOrders.getOpType().equals(DIBSConstants.OP_TYPE_BORSA)) {
				if (dibsTradeOrders.getAsFlag().equals(DIBSConstants.AS_FLAG_B)) {

					SP instCodeSp = new SP();
					instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
					instCodeSp.put("MKK_INST_CODE", KSPConstants.BORSADAN_ALIS_TALIMATI);
					instCodeSp = ServiceExecuter.execute(instCodeSp);
					String instCode = instCodeSp.getAsString("MKK_INST_CODE_OID");

					String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

					tempSp.put("MKK_INST_ID", instId);
					tempSp.put("MKK_INST_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_CODE_OID", instCode);
					tempSp.put("MKK_INST_DATE", instDate);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					tempSp.put("MKK_INST_STATUS", instStatus);
					tempSp.put("MKK_INST_TIME", instTime);
					tempSp.put("MKK_INST_AMOUNT", amount.toString());
					tempSp.put("MKK_INST_REMAINDER", amount.toString());
					tempSp.put("MKK_INST_START_DATE", startDate);
					tempSp.put("MKK_INST_START_TIME", startTime);
					tempSp.put("MKK_INST_END_DATE", endDate);
					tempSp.put("MKK_INST_END_TIME", endTime);
					tempSp.put("MKK_INST_PIECED", pieced);
					tempSp.put("MKK_INST_PRIORITY", priority.toString());
					tempSp.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_FROM_ACC_OID", mbrAccountOid);
					tempSp.put("MKK_INST_TO_ACC_OID", invAccountOid);
					tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
					tempSp.put("MKK_INST_FROM_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_TO_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
					tempSp.put("MKK_INST_MSG_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_MSG_ID_OID", dibsTradeOrders.getMsgIdOid());

					// Yeni Talimat Oluştur.
					tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					try {
						tempSp = ServiceExecuter.execute(tempSp);
					}
					catch (KSPException e) {
						if (e.getCode().equals(B001_errorCode)) {
							throw new KSPException(B074_errorCode, "Bakiye Yetersiz");
						}
						else
							throw e;
					}
				}
				else if (dibsTradeOrders.getAsFlag().equals(DIBSConstants.AS_FLAG_S)) {

					SP instCodeSp = new SP();
					instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
					instCodeSp.put("MKK_INST_CODE", KSPConstants.BORSADAN_SATIS_TALIMATI);
					instCodeSp = ServiceExecuter.execute(instCodeSp);
					String instCode = instCodeSp.getAsString("MKK_INST_CODE_OID");

					String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

					tempSp.put("MKK_INST_ID", instId);
					tempSp.put("MKK_INST_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_CODE_OID", instCode);
					tempSp.put("MKK_INST_DATE", instDate);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					tempSp.put("MKK_INST_STATUS", instStatus);
					tempSp.put("MKK_INST_TIME", instTime);
					tempSp.put("MKK_INST_AMOUNT", amount.toString());
					tempSp.put("MKK_INST_REMAINDER", amount.toString());
					tempSp.put("MKK_INST_START_DATE", startDate);
					tempSp.put("MKK_INST_START_TIME", startTime);
					tempSp.put("MKK_INST_END_DATE", endDate);
					tempSp.put("MKK_INST_END_TIME", endTime);
					tempSp.put("MKK_INST_PIECED", pieced);
					tempSp.put("MKK_INST_PRIORITY", priority.toString());
					tempSp.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_FROM_ACC_OID", invAccountOid);
					tempSp.put("MKK_INST_TO_ACC_OID", mbrAccountOid);
					tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
					tempSp.put("MKK_INST_FROM_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_TO_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
					tempSp.put("MKK_INST_MSG_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_MSG_ID_OID", dibsTradeOrders.getMsgIdOid());

					// Yeni Talimat Oluştur.
					tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					try {
						tempSp = ServiceExecuter.execute(tempSp);
					}
					catch (KSPException e) {
						throw e;
					}
				}

			}
			else if (dibsTradeOrders.getOpType().equals(DIBSConstants.OP_TYPE_PORTFOY)) {
				if (dibsTradeOrders.getAsFlag().equals(DIBSConstants.AS_FLAG_B)) {
					SP instCodeSp = new SP();
					instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
					instCodeSp.put("MKK_INST_CODE", KSPConstants.PORTFOYDEN_ALIS_TALIMATI);
					instCodeSp = ServiceExecuter.execute(instCodeSp);
					String instCode = instCodeSp.getAsString("MKK_INST_CODE_OID");

					String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

					tempSp.put("MKK_INST_ID", instId);
					tempSp.put("MKK_INST_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_CODE_OID", instCode);
					tempSp.put("MKK_INST_DATE", instDate);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					tempSp.put("MKK_INST_STATUS", instStatus);
					tempSp.put("MKK_INST_TIME", instTime);
					tempSp.put("MKK_INST_AMOUNT", amount.toString());
					tempSp.put("MKK_INST_REMAINDER", amount.toString());
					tempSp.put("MKK_INST_START_DATE", startDate);
					tempSp.put("MKK_INST_START_TIME", startTime);
					tempSp.put("MKK_INST_END_DATE", endDate);
					tempSp.put("MKK_INST_END_TIME", endTime);
					tempSp.put("MKK_INST_PIECED", pieced);
					tempSp.put("MKK_INST_PRIORITY", priority.toString());
					tempSp.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_FROM_ACC_OID", mbrAccountOid);
					tempSp.put("MKK_INST_TO_ACC_OID", invAccountOid);
					tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
					tempSp.put("MKK_INST_FROM_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_TO_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
					tempSp.put("MKK_INST_MSG_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_MSG_ID_OID", dibsTradeOrders.getMsgIdOid());

					// Yeni Talimat Oluştur.
					tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					try {
						tempSp = ServiceExecuter.execute(tempSp);
					}
					catch (KSPException e) {
						if (e.getCode().equals(B001_errorCode)) {
							throw new KSPException(B074_errorCode, "Bakiye yetersiz");
						}
						else
							throw e;
					}
				}
				else if (dibsTradeOrders.getAsFlag().equals(DIBSConstants.AS_FLAG_S)) {

					SP instCodeSp = new SP();
					instCodeSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
					instCodeSp.put("MKK_INST_CODE", KSPConstants.PORTFOYDEN_SATIS_TALIMATI);
					instCodeSp = ServiceExecuter.execute(instCodeSp);
					String instCode = instCodeSp.getAsString("MKK_INST_CODE_OID");

					String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

					tempSp.put("MKK_INST_ID", instId);
					tempSp.put("MKK_INST_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_CODE_OID", instCode);
					tempSp.put("MKK_INST_DATE", instDate);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
					tempSp.put("MKK_INST_STATUS", instStatus);
					tempSp.put("MKK_INST_TIME", instTime);
					tempSp.put("MKK_INST_AMOUNT", amount.toString());
					tempSp.put("MKK_INST_REMAINDER", amount.toString());
					tempSp.put("MKK_INST_START_DATE", startDate);
					tempSp.put("MKK_INST_START_TIME", startTime);
					tempSp.put("MKK_INST_END_DATE", endDate);
					tempSp.put("MKK_INST_END_TIME", endTime);
					tempSp.put("MKK_INST_PIECED", pieced);
					tempSp.put("MKK_INST_PRIORITY", priority.toString());
					tempSp.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_TO_MEMBER_OID", fromMemberOid);
					tempSp.put("MKK_INST_FROM_ACC_OID", invAccountOid);
					tempSp.put("MKK_INST_TO_ACC_OID", mbrAccountOid);
					tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
					tempSp.put("MKK_INST_FROM_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_TO_SUB_OID", serbSubOid);
					tempSp.put("MKK_INST_CSD_PRIORITY", csdType.toString());
					tempSp.put("MKK_INST_MSG_SEQ_NO", orderIndex);
					tempSp.put("MKK_INST_MSG_ID_OID", dibsTradeOrders.getMsgIdOid());

					// Yeni Talimat Oluştur.
					tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
					try {
						tempSp = ServiceExecuter.execute(tempSp);
					}
					catch (KSPException e) {
						throw e;
					}
				}
			}

			dibsTradeOrders.setOpStat(DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_ONAY);
			dibsTradeOrders.setErrorCodeOid(ErrorConstants._0000_errorCode);
			dibsTradeOrders.setLastMsgIdOid(msgIdOid);
			dibsTradeOrders.setMsgDate(new MKKDateTime(true).getTime());
			dibsTradeOrders.setMbrUserCodeOid(DIBSUtil.getUserCodeOid(sender));
			session.update(dibsTradeOrders);
			session.flush();
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return null;
	}

	/**
	 * DIBS_ALIMSATIM_CANCEL
	 * 
	 * AS12 iptal işlemi için yazılmış bir metod.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_AS12_CANCEL)
	public SP processCancel(SP inSp) throws KSPException {

		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();
			String senderMember = inSp.getAsString("MKK_AS_SENDER_MEMBER");
			String sender = inSp.getAsString("MKK_AS_SENDER");
			String objid = inSp.getAsString("OBJID");
			String mbrId = inSp.getAsString("MBR_ID");
			String mbrAccNo = inSp.getAsString("MBR_ACC_NO");
			String invaccNo = inSp.getAsString("INV_ACC_NO");
			String mic = inSp.getAsString("MIC");
			String isin = inSp.getAsString("ISIN");
			String addDefCode = inSp.getAsString("ADD_DEF_CODE");
			String msgIdOid = inSp.getAsString("MKK_AS_MSG_ID_OID");

			DibsASTradeOrders dibsTradeOrders = DIBSUtil.getDibsTradeOrdersByOid(objid);
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dibsTradeOrders);
				session.refresh(dibsTradeOrders);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.DIBS);
			tempSp.put("MSG_PURPOSE", DIBSConstants.AS12_PURPOSE_CANCEL);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode,
						"Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			// Aracı kurum kontrolü
			String userType = DIBSUtil.getUserType(sender);
			DIBSUtil.call_ACCOUNT_VALIDATE_MEMBER(mbrId, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_APPROVE, KSPConstants.SENDER,
					mic);

			// Hesap Geçerlilik kontrolü
			SP spInvAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, invaccNo);
			SP spMbrAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			String reasonCodeInv = spInvAccNo.getAsString("REASON_CODE");

			MKKDateTime mkdDgLastDate = new MKKDateTime(true);
			if (!(reasonCodeInv.equals("DG") && MKKDateTimeUtil.isAfterDate(mkdDgLastDate, new MKKDateTime(true)))) {
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_CANCEL, mbrId, invaccNo,
						KSPConstants.SENDER);
			}

			SP spMbrAccNoClass = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			String mbrAccClass = spMbrAccNoClass.getAsString("ACC_CLASS");
			String mbrAccOpStat = spMbrAccNo.getAsString("ACC_OP_STAT");
			String mbrAccBanStat = spMbrAccNo.getAsString("ACC_BANN_STAT");

			if (!(mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI) || mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI))) {
				throw new KSPException(ErrorConstants.Y235_errorCode,
						"Üye A/S Hesab? No hesap s?n?f? 4 olan AK Portföy hesab? veya 29 hesap s?n?f?ndaki DBDEPO hesab? olmal?d?r");
			}
			if (mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI)) {
				// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise Hesap
				// Geçerlilik kontrolü yap?l?r
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_CANCEL, mbrId, mbrAccNo,
						KSPConstants.SENDER);
			}
			if (mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI)) {
				// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise Hesap
				// Geçerlilik kontrolü yap?l?r
				if (!mbrAccOpStat.equals("A"))
					throw new KSPException(ErrorConstants.DB021_errorCode, "DBDEPO hesab?n?n i?lem durumu aktif olmal?d?r");
				if (!mbrAccBanStat.equals(KSPConstants.NORMAL_YASAKSIZ))
					throw new KSPException(ErrorConstants.DB022_errorCode, "DBDEPO Hesab?n?n Yasakl?l?k durumu:A (Normal i?lem yapabilir) olmal?d?r");
			}

			// isinmic kontrolü
			DIBSUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, mic, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_CANCEL);

			// Kıymet sınıfı Dibs olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tempSp.put("ISIN", isin);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClassCode = tempSp.getAsString("SEC_CLASS_CODE");
			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
				throw new KSPException(DB018_errorCode,
						"Kıymet sınıfı Dibs olmalı");

			// Ektanım kontrolü
			DIBSUtil.call_SECURITIES_VALIDATE_SEC_ADDEF(addDefCode, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_CANCEL, mbrId,
					KSPConstants.SENDER);

			dibsTradeOrders.setOpStat(DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_IPTAL);
			dibsTradeOrders.setErrorCodeOid(ErrorConstants._0000_errorCode);
			dibsTradeOrders.setLastMsgIdOid(msgIdOid);
			dibsTradeOrders.setMsgDate(new MKKDateTime(true).getTime());
			dibsTradeOrders.setMbrUserCodeOid(DIBSUtil.getUserCodeOid(sender));
			session.update(dibsTradeOrders);
			session.flush();
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return null;
	}

	/**
	 * DIBS_ALIMSATIM_UPDATE
	 * 
	 * AS12 iptal işlemi için yazılmış bir metod.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_AS12_UPDATE)
	public SP processUpdate(SP inSp) throws KSPException {

		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String senderMember = inSp.getAsString("MKK_AS_SENDER_MEMBER");
			String sender = inSp.getAsString("MKK_AS_SENDER");
			String objid = inSp.getAsString("OBJID");
			String mbrId = inSp.getAsString("MBR_ID");
			String mbrAccNo = inSp.getAsString("MBR_ACC_NO");
			String invaccNo = inSp.getAsString("INV_ACC_NO");
			String mic = inSp.getAsString("MIC");
			String isin = inSp.getAsString("ISIN");
			String addDefCode = inSp.getAsString("ADD_DEF_CODE");
			String msgIdOid = inSp.getAsString("MKK_AS_MSG_ID_OID");

			DibsASTradeOrders dibsTradeOrders = DIBSUtil.getDibsTradeOrdersByOid(objid);
			// düzeltilecek kaydı locklayalim
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dibsTradeOrders);
				session.refresh(dibsTradeOrders);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.DIBS);
			tempSp.put("MSG_PURPOSE", DIBSConstants.AS12_PURPOSE_UPDATE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode,
						"Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			// Aracı kurum kontrolü
			String userType = DIBSUtil.getUserType(sender);
			DIBSUtil.call_ACCOUNT_VALIDATE_MEMBER(mbrId, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_UPDATE, KSPConstants.SENDER,
					mic);

			// Hesap Geçerlilik kontrolü
			SP spInvAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, invaccNo);
			SP spMbrAccNo = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			String reasonCodeInv = spInvAccNo.getAsString("REASON_CODE");

			MKKDateTime mkdDgLastDate = new MKKDateTime(true);
			if (!(reasonCodeInv.equals("DG") && MKKDateTimeUtil.isAfterDate(mkdDgLastDate, new MKKDateTime(true)))) {
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_UPDATE, mbrId, invaccNo,
						KSPConstants.SENDER);
			}

			SP spMbrAccNoClass = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			String mbrAccClass = spMbrAccNoClass.getAsString("ACC_CLASS");
			String mbrAccOpStat = spMbrAccNo.getAsString("ACC_OP_STAT");
			String mbrAccBanStat = spMbrAccNo.getAsString("ACC_BANN_STAT");

			if (!(mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI) || mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI))) {
				throw new KSPException(ErrorConstants.Y235_errorCode,
						"Üye A/S Hesab? No hesap s?n?f? 4 olan AK Portföy hesab? veya 29 hesap s?n?f?ndaki DBDEPO hesab? olmal?d?r");
			}
			if (mbrAccClass.equals(KSPConstants.AK_PORTFOY_HESABI)) {
				// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise Hesap
				// Geçerlilik kontrolü yap?l?r
				DIBSUtil.call_ACCOUNT_VALIDATE_ACCOUNT(userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_UPDATE, mbrId, mbrAccNo,
						KSPConstants.SENDER);
			}
			if (mbrAccClass.equals(KSPConstants.DIBS_DEPO_HESABI)) {
				// Uye A/S hesab?=4 hesap s?n?fl? AK Portföy Hesab? ise Hesap
				// Geçerlilik kontrolü yap?l?r
				if (!mbrAccOpStat.equals("A"))
					throw new KSPException(ErrorConstants.DB021_errorCode, "DBDEPO hesab?n?n i?lem durumu aktif olmal?d?r");
				if (!mbrAccBanStat.equals(KSPConstants.NORMAL_YASAKSIZ))
					throw new KSPException(ErrorConstants.DB022_errorCode, "DBDEPO Hesab?n?n Yasakl?l?k durumu:A (Normal i?lem yapabilir) olmal?d?r");
			}

			// isinmic kontrolü
			DIBSUtil.call_SECURITIES_VALIDATE_ISIN_MIC(isin, mic, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_UPDATE);

			// Kıymet sınıfı Dibs olmalıdır
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tempSp.put("ISIN", isin);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClassCode = tempSp.getAsString("SEC_CLASS_CODE");
			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
				throw new KSPException(DB018_errorCode,
						"Kıymet sınıfı Dibs olmalı");

			// Ektanım kontrolü
			DIBSUtil.call_SECURITIES_VALIDATE_SEC_ADDEF(addDefCode, userType, KSPConstants.DIBS, DIBSConstants.AS12_PURPOSE_UPDATE, mbrId,
					KSPConstants.SENDER);

			dibsTradeOrders.setOpStat(DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_HATA);
			dibsTradeOrders.setErrorCodeOid(ErrorConstants._0000_errorCode);
			dibsTradeOrders.setLastMsgIdOid(msgIdOid);
			dibsTradeOrders.setMsgDate(new MKKDateTime(true).getTime());
			dibsTradeOrders.setMbrUserCodeOid(DIBSUtil.getUserCodeOid(sender));
			session.update(dibsTradeOrders);
			session.flush();

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return null;
	}

}