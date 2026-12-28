package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_ACCEPT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_FIRST_ACCEPT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_FIRST_REFUSE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_REFUSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAIL_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECORD_EXISTS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransform;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransformDetail;

public class BP72AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP72_GET_TRADE_TRANSFORM_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP72_GET_TRADE_TRANSFORM_LIST)
	public static CSBag getTransformList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String mbrID          = inBag.get(PARAM_KEY_MBR_ID).toString();
			String mbrAccNo       = inBag.get(PARAM_KEY_MBR_ACC_NO).toString();
			String isin           = inBag.get(PARAM_KEY_ISIN).toString();
			String opStat         = inBag.get(PARAM_KEY_OP_STAT).toString();
			String settlementDate = inBag.get(PARAM_KEY_SETTLEMENT_DATE).toString();
			
			// From BP74 >> Kabul Giriş veya Red Giriş seçildiyse OP_STAT=ON, Kabul Onay seçildiyse OP_STAT=KG, Red Onay Seçildiyse OP_STAT=RG
			if (inBag.existsBagKey(PARAM_KEY_OP_TYPE)) {
				String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
				if (opType.equals(BP_FIRST_ACCEPT) || opType.equals(BP_FIRST_REFUSE))
					opStat = BP_APPROVE;
				else if (opType.equals(BP_ACCEPT))
					opStat = BP_FIRST_ACCEPT;
				else if (opType.equals(BP_REFUSE))
					opStat = BP_FIRST_REFUSE;
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select itt from InvTradeTransform itt              ");
			queryBuilder.append(" where itt.settlementDate = :settlementDate        ");
			queryBuilder.append("   and itt.opStat         = :opStat                ");
			
			if(StringUtils.isNotBlank(mbrID))
				queryBuilder.append(" and itt.member.mbrId   = :mbrId                 ");
			
			if(StringUtils.isNotBlank(mbrAccNo))
				queryBuilder.append(" and itt.account.accsInMbrs.mbrAccNo = :mbrAccNo ");
			
			if(StringUtils.isNotBlank(isin))
				queryBuilder.append(" and itt.isinMic.isin.isin = :isin               ");
			
			Session session = HibernateUtil.getSession();
			
			Query<InvTradeTransform> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE  , settlementDate);
			query.setParameter(QUERY_PARAM_OP_STAT          , opStat);
			
			if(StringUtils.isNotBlank(mbrID))
				query.setParameter(QUERY_PARAM_MBR_ID , mbrID);
			
			if(StringUtils.isNotBlank(mbrAccNo))
				query.setParameter(QUERY_PARAM_MBR_ACC_NO, mbrAccNo);
			
			if(StringUtils.isNotBlank(isin))
				query.setParameter(QUERY_PARAM_ISIN, isin);
			
			List<InvTradeTransform> transformList = query.list();
			
			int index = 0;
			for (InvTradeTransform tradeTransform : transformList) {
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_ID          , tradeTransform.getMember().getMbrId());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_ACC_NO      , tradeTransform.getAccount().getAccsInMbrs().getMbrAccNo());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_ISIN            , tradeTransform.getIsinMic().getIsin().getIsin());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_SETTLEMENT_DATE , tradeTransform.getSettlementDate());
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_TOTAL_AMOUNT    , String.valueOf(tradeTransform.getTotalTransAmount()));
				outBag.put(PARAM_KEY_LIST, index, PARAM_KEY_OBJID           , tradeTransform.getObjid());
				index++;
			}
			
			outBag.put(PARAM_KEY_RECORD_EXISTS, !transformList.isEmpty());
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP72_GET_TRADE_TRANSFORM_DETAIL_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP72_GET_TRADE_TRANSFORM_DETAIL_LIST)
	public static CSBag getTransformDetailList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String transformOid = inBag.get(PARAM_KEY_OBJID).toString();
			
			List<InvTradeTransformDetail> tranformDetailList = UnknownShareUtil.getInvTradeTransformDetailList(transformOid);
			
			int index = 0;
			for (InvTradeTransformDetail tranformDetail : tranformDetailList) {
				outBag.put(PARAM_KEY_DETAIL_LIST, index, PARAM_KEY_SUB_ACC_CODE , tranformDetail.getSubAccount().getSubAccCode().concat(" - ").concat(tranformDetail.getSubAccount().getSubAccDesc()));
				outBag.put(PARAM_KEY_DETAIL_LIST, index, PARAM_KEY_ADD_DEF_CODE , tranformDetail.getAddDefCode().getAddDefCode().concat(" - ").concat(tranformDetail.getAddDefCode().getAddDefDesc()));
				outBag.put(PARAM_KEY_DETAIL_LIST, index, PARAM_KEY_AMOUNT       , String.valueOf(tranformDetail.getTransAmount()));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP72_TRADE_TRANSFORM_FIRST_ACCEPT)
	public static CSBag executeFirstAccept(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_BP72_TRADE_TRANSFORM_APPROVE);
			
			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.BP72_TRADE_TRANSFORM_FIRST_ACCEPT);
			
			boolean isSelected = false;
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_LIST); i++) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_CHECK).toBoolean()) {
					serviceSP.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());
					errorBuilder.append(UnknownShareUtil.exeuteServiceInNewTxWithoutException(serviceSP, i));
					isSelected = true;
				}
			}

			if (!isSelected)
				ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen kayıt seçiniz.");

			if (!errorBuilder.toString().isEmpty())
				ExceptionHandler.throwCSException(errorBuilder.toString());

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP72_TRADE_TRANSFORM_CANCEL)
	public static CSBag executeCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_BP72_TRADE_TRANSFORM_CANCEL);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.BP72_TRADE_TRANSFORM_CANCEL);

			boolean isSelected = false;
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_LIST); i++) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_CHECK).toBoolean()) {
					serviceSP.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());
					errorBuilder.append(UnknownShareUtil.exeuteServiceInNewTxWithoutException(serviceSP, i));
					isSelected = true;
				}
			}

			if (!isSelected)
				ExceptionHandler.throwCSException("İşlem yapabilmek için lütfen kayıt seçiniz.");

			if (!errorBuilder.toString().isEmpty())
				ExceptionHandler.throwCSException(errorBuilder.toString());

			createSuccessScreenMessage(outBag, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}