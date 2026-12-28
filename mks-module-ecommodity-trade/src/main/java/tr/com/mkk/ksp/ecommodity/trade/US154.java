package tr.com.mkk.ksp.ecommodity.trade;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.internal.TuribUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBlockageOrder;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;

public class US154 extends TuribServiceParamConstants {
	public static SP makeCancelSpotBlockage(SP spIn) throws KSPException {
		try {
			String orderId = spIn.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_ID);
			String cancelOrderId = spIn.getAsString(KSPParameterConstants.PARAM_KEY_CANCEL_ORDER_ID);
			String mbrId = spIn.getAsString(KSPParameterConstants.PARAM_KEY_MEMBER_CODE);
			BigDecimal amount = spIn.get(KSPParameterConstants.PARAM_KEY_AMOUNT).toBigDecimal();
			String today = new MKKDateTime(true).toDateString();
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			BigDecimal totalBlockageAmount = BigDecimal.ZERO;
			BigDecimal totalCancelAmount = BigDecimal.ZERO;
			ECBlockageOrder eCBlockageOrder = null;
			
			List<ECBlockageOrder> eCBlockageOrderList = TuribUtil.getECBlockageOrderByMember(orderId,mbrId,false,TuribTradeConstants.MARKET_TYPE_SPOT);
			for (ECBlockageOrder eCBlockageOrderItem : eCBlockageOrderList) {
				if (eCBlockageOrderItem.getOpType().equals(USConstants.OP_TYPE_NEW)) {
					totalBlockageAmount = totalBlockageAmount.add(eCBlockageOrderItem.getAmount());
					eCBlockageOrder = eCBlockageOrderItem;
				}
				else {
					totalCancelAmount = totalCancelAmount.add(eCBlockageOrderItem.getAmount());
				} 
			}

			if (eCBlockageOrder == null)
				throw new KSPException(ErrorConstants.US91_errorCode, "İptal edilmek istenen işlem bulunamadı.");

			if (totalBlockageAmount.subtract(totalCancelAmount).compareTo(amount) < 0)
				throw new KSPException(ErrorConstants.US92_errorCode, "İptal edilmek istenen tutar blokaj tutarından büyük olamaz.");

			String addDefCode = USUtil.getAddDefCodeFromOid(eCBlockageOrder.getAddDefCodeOid()).getAddDefCode();
			if(!StringUtils.equals(addDefCode, KSPConstants.EK_TANIM_ACIK))
				throw new KSPException(ErrorConstants.US154_errorCode,"Ek tanım bilgisi 'A' olmalıdır.");
	
			SP instSP = USUtil.createInstruction(
			        USUtil.getTalimatID(),
			        "1",
			        USUtil.findInstructionCode(KSPConstants.ELUS_TURIB_BLOKAJ_SPOT_IPTAL_TALIMATI).getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID),
			        today,
			        eCBlockageOrder.getAddDefCodeOid(),
			        KSPConstants.ANLIK,
			        new MKKDateTime(false).toTimeString(),
			        amount,
			        amount,
			        today,
			        USConstants.INST_START_TIME,
			        today,
			        USConstants.INST_END_TIME,
			        KSPConstants.HAYIR,
			        new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
			        eCBlockageOrder.getMbrIdOid(),
			        eCBlockageOrder.getMbrIdOid(),
			        eCBlockageOrder.getCsdAccIdOid(),
			        eCBlockageOrder.getCsdAccIdOid(),
			        eCBlockageOrder.getIsinMicOid(),
			        USUtil.getSubAccountFromCode(KSPConstants.TURIB_BLOKAJ),
			        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
			        BigDecimal.ONE,
			        BigDecimal.ONE,
			        messageOid);

			ECBlockageOrder eCBlockageOrderNew = new ECBlockageOrder();
			eCBlockageOrderNew.setOrderId(orderId);
			eCBlockageOrderNew.setSettlementDate(today);
			eCBlockageOrderNew.setMbrIdOid(eCBlockageOrder.getMbrIdOid());
			eCBlockageOrderNew.setCsdAccIdOid(eCBlockageOrder.getCsdAccIdOid());
			eCBlockageOrderNew.setIsinMicOid(eCBlockageOrder.getIsinMicOid());
			eCBlockageOrderNew.setAddDefCodeOid(eCBlockageOrder.getAddDefCodeOid());
			eCBlockageOrderNew.setAmount(amount);
			eCBlockageOrderNew.setCancelOrderId(cancelOrderId);
			eCBlockageOrderNew .setMsgIdOid(messageOid);
			eCBlockageOrderNew .setOpDate(new MKKDateTime(true).getTime());
			eCBlockageOrderNew.setOpType(USConstants.OP_TYPE_CANCEL);
			eCBlockageOrderNew.setMarketType(TuribTradeConstants.MARKET_TYPE_SPOT);
			eCBlockageOrderNew.setInstOid(instSP.getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_OID));

			Session session = HibernateUtil.getSession();
			session.save(eCBlockageOrderNew);
			session.flush();

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
			serviceSP.put(KSPParameterConstants.PARAM_KEY_INST_OID, eCBlockageOrder.getInstOid());
			serviceSP.put(KSPParameterConstants.PARAM_KEY_NEW_INST_OID, eCBlockageOrderNew.getInstOid());
			serviceSP.put(KSPParameterConstants.PARAM_KEY_TYPE, KSPConstants.INST_CODE_TYPE_CANCEL);

			ServiceExecuter.execute(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}
}
