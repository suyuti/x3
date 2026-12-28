/*
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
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
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DibsASTradeOrders;

/**
 * @author oatas
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Component(name = MksComponent.Dibs)
public class DibsAS14 implements ErrorConstants {

	/**
	 * DIBS_ALIMSATIM_UPDATE
	 * 
	 * AS14 düzeltme işlemi için yazılmış bir metod.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ALIMSATIM_AS14_UPDATE)
	public SP processUpdate(SP inSp) throws KSPException {

		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String senderMember = inSp.getAsString("MKK_AS_SENDER_MEMBER");
			String sender = inSp.getAsString("MKK_AS_SENDER");
			String senderReferance = inSp.getAsString("SENDER_REFERENCE");
			String objid = inSp.getAsString("OBJID");
			String mbrId = inSp.getAsString("MBR_ID");
			String mbrAccNo = inSp.getAsString("MBR_ACC_NO");
			String invaccNo = inSp.getAsString("INV_ACC_NO");
			String mic = inSp.getAsString("MIC");
			String isin = inSp.getAsString("ISIN");
			String addDefCode = inSp.getAsString("ADD_DEF_CODE");
			String processType = inSp.getAsString("PROCESS_TYPE");
			String processCode = inSp.getAsString("PROCESS_CODE");
			String amount = inSp.getAsString("AMOUNT");
			String desc = inSp.getAsString("DESC");
			String orderIndex = inSp.getAsString("ORDER_INDEX");
			String msgIdOid = inSp.getAsString("MKK_AS_MSG_ID_OID");

			DibsASTradeOrders dibsTradeOrders = DIBSUtil.getDibsTradeOrdersByOid(objid);
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(dibsTradeOrders);
				session.refresh(dibsTradeOrders);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.DIBS);
			tempSp.put("MSG_PURPOSE", DIBSConstants.AS14_PURPOSE_UPDATE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode,
						"Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			String mbrIdOid = DIBSUtil.call_ACCOUNT_GET_MEMBER("", mbrId, "").isEmpty() ? "" : DIBSUtil.call_ACCOUNT_GET_MEMBER("", mbrId, "").getAsString("MBR_OID");
			SP mbrAccNoSp = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, mbrAccNo);
			SP invAccNoSp = DIBSUtil.call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(mbrId, invaccNo);
			String isinMicOid = DIBSUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(isin, mic);
			String addDefCodeOid = DIBSUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(addDefCode);

			dibsTradeOrders.setMbrIdOid(mbrIdOid);
			dibsTradeOrders.setCsdAccIdOid(mbrAccNoSp.getAsString("ACC_OID"));
			dibsTradeOrders.setInvAccIdOid(invAccNoSp.getAsString("ACC_OID"));
			dibsTradeOrders.setIsinMicOid(isinMicOid);
			dibsTradeOrders.setAddDefCodeOid(addDefCodeOid);
			dibsTradeOrders.setAMOUNT(new BigDecimal(amount));
			dibsTradeOrders.setAsFlag(processCode);
			dibsTradeOrders.setOpType(processType);
			dibsTradeOrders.setDesc(desc);
			dibsTradeOrders.setOpStat(DIBSConstants.DIBS_TRADE_ORDERS_OP_STAT_GIRIS);
			session.update(dibsTradeOrders);
			session.flush();

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.DIBS);
			tempSp.put("MSG_PURPOSE", DIBSConstants.AS12_PURPOSE_APPROVE);
			tempSp = ServiceExecuter.execute(tempSp);

			if (!tempSp.isEmpty()) { // onaylama yetkisi varsa onaylanır.
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put("MSG_FUNC_CODE", DIBSConstants.AS12_PURPOSE_APPROVE);
				tempSp.put("MSG_TYPE_CODE", KSPConstants.DIBS);
				String msgFuncOid = ServiceExecuter.execute(tempSp)
						.getAsString("MSG_FUNC_OID");

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.DIBS_ALIMSATIM_AS12_APPROVE);
				tempSp.put("MKK_AS_SENDER", sender);
				tempSp.put("MKK_AS_SENDER_MEMBER", senderMember);
				tempSp.put("ORDER_INDEX", orderIndex);
				tempSp.put("MKK_AS_MSG_ID_OID", msgIdOid);
				tempSp.put("MKK_AS_MSG_FUNCTION_OID", msgFuncOid);
				tempSp.put("MKK_AS_TYPE", KSPConstants.DIBS);
				tempSp.put("MKK_AS_PURPOSE", DIBSConstants.AS12_PURPOSE_APPROVE);
				tempSp.put("SENDER_REFERENCE", senderReferance);
				tempSp.put("OBJID", objid);
				tempSp.put("MBR_ID", mbrId);
				tempSp.put("MBR_ACC_NO", mbrAccNo);
				tempSp.put("INV_ACC_NO", invaccNo);
				tempSp.put("MIC", mic);
				tempSp.put("ISIN", isin);
				tempSp.put("ADD_DEF_CODE", addDefCode);

				try {
					ServiceExecuter.execute(tempSp);
				}
				catch (Exception e) {
					ExceptionHandler.throwException(e);

				}
			}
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