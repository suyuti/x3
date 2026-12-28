package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISINDETAILOID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECAnalyseAmountOp;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author merden
 *
 */
@Component(name = MksComponent.Ecommodity)
public class US16 {

	@MksService(serviceName = MksServiceEnum.ELUS_AMOUNT_PROCESS)
	public SP process(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String purpose  = spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
			String opType   = spin.getAsString(PARAM_KEY_OP_TYPE);
			String msgIdOid = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString(PARAM_KEY_MBR_ID), "", "");

			if (mbrSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.MBR_CLASS_EKK)
					&& !mbrSp.getAsString(PARAM_KEY_MBR_STATUS_CODE).equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			// -----------------------------------------------------------------------
			// OR40 ISIN geçerlilik kontrolleri
			// -----------------------------------------------------------------------
			USUtil.validateISIN(spin.getAsString(PARAM_KEY_ISIN),
					KSPConstants.MICS_ELUS,
					spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE),
					spin.getAsString(KSPConstants.MESSAGE_PARAM_TYPE),
					spin.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));

			SP isinDetailSP = USUtil.getElusIsinDetail(spin.getAsString(PARAM_KEY_ISIN), KSPConstants.MICS_ELUS);
			
			if (spin.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)
					&& !isinDetailSP.getAsStringNotFound(PARAM_KEY_BRANCH_CODE)
							.equals(spin.getAsStringNotFound(PARAM_KEY_BRANCH_CODE))) {
				throw new KSPException(ErrorConstants.US119_errorCode, "BranchCode uyuşmadı!");
			}
			
			IsinsMic isinMic;
			if (isinDetailSP.existsAndNotEmpty(PARAM_KEY_ISIN_MIC_OID))
				isinMic = session.get(IsinsMic.class, isinDetailSP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			else
				throw new KSPException(ErrorConstants.US75_errorCode, " İlgili kıymetin detay tanımları yapılmış olmalıdır.");

			if (opType.equals(USConstants.OP_TYPE_DEC) && !purpose.equals(USConstants.PURPOSE_ELUS_US18_CANCEL)
			        && USUtil.getIsinNetAmount(isinDetailSP.getAsString(PARAM_KEY_ISIN_MIC_OID)).compareTo(spin.get(PARAM_KEY_AMOUNT).toBigDecimal()) < 0) {
				throw new KSPException(ErrorConstants.US47_errorCode);
			}
			
			if (!isinDetailSP.get(PARAM_KEY_AUTH_MBR_ID).toString().equals(spin.getAsString(PARAM_KEY_SENDER_MEMBER)))
				throw new KSPException(ErrorConstants.US50_errorCode);

			SP spMember = USUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString(PARAM_KEY_MBR_ID), "", "");
			String mbrIdOid = spMember.getAsString(PARAM_KEY_MBR_OID);

			ECLdwhDetail ecLdwhDetail = USUtil.getTotalECLdwhDetail(mbrIdOid);
			if (ecLdwhDetail == null) {
				throw new KSPException(ErrorConstants.US118_errorCode,
						"Gönderilen lisanslı depo bilgilerine uygun veri bulunamamıştır.");
			}
			MKKDateTime today     = new MKKDateTime(true);
			MKKDateTime startDate = new MKKDateTime(ecLdwhDetail.getStartDate());
			MKKDateTime endDate   = new MKKDateTime(ecLdwhDetail.getEndDate());
			if (!(MKKDateTimeUtil.isLessThanOrEqualToDate(startDate, today) && (MKKDateTimeUtil.isGreaterThanOrEqualToDate(endDate, today))))
				throw new KSPException(ErrorConstants.US65_errorCode, "Üyenin lisans geçerlilik tarihi geçerli olmalıdır.");

			if (purpose.equals(USConstants.PURPOSE_ELUS_US16_NEW)) {
				ECAnalyseAmountOp analyseAmountOp = new ECAnalyseAmountOp();
				analyseAmountOp.setEntryMsgIdOid(msgIdOid);
				analyseAmountOp.setAmount(spin.get(PARAM_KEY_AMOUNT).toBigDecimal());
				analyseAmountOp.setIsinMic(isinMic);
				analyseAmountOp.setMbrIdOid(mbrSp.getAsString(PARAM_KEY_MBR_OID));
				analyseAmountOp.setOpDate(new MKKDateTime().getDateTime());
				analyseAmountOp.setOpStat(USConstants.GIRIS);
				analyseAmountOp.setOpType(opType);
				session.save(analyseAmountOp);
				session.flush();
				
				spout.put(PARAM_KEY_OBJID, analyseAmountOp.getObjid());
			}
			else if (purpose.equals(USConstants.PURPOSE_ELUS_US18_CONFIRM)) {
				ECAnalyseAmountOp analyseAmountOp = session.get(ECAnalyseAmountOp.class, spin.getAsString(PARAM_KEY_OBJID));
				if (!analyseAmountOp.getOpStat().equals(USConstants.GIRIS))
					throw new KSPException(ErrorConstants.US48_errorCode);

				analyseAmountOp.setApproveMsgIdOid(msgIdOid);
				analyseAmountOp.setOpStat(USConstants.ONAY);
				session.update(analyseAmountOp);
				
				ECIsinDetail isinDetail = session.get(ECIsinDetail.class, isinDetailSP.getAsString(PARAM_KEY_ISINDETAILOID));

				// ECIsinDetail kaydı kilitlenir
				int lockTryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("US22_ISIN_DETAIL_LOCK_TRY_COUNT", "10"));
				USUtil.lockObject(isinDetail, lockTryCount, 1000);

				if (opType.equals(USConstants.OP_TYPE_DEC))
					isinDetail.setNetStockAmount(isinDetail.getNetStockAmount().subtract(analyseAmountOp.getAmount()));
				else
					isinDetail.setNetStockAmount(isinDetail.getNetStockAmount() == null ? analyseAmountOp.getAmount() : (isinDetail.getNetStockAmount().add(analyseAmountOp.getAmount())));

				session.update(isinDetail);
				session.flush();

				if (isinDetail.getNetStockAmount().compareTo(BigDecimal.ZERO) < 0)
					throw new KSPException(ErrorConstants.US80_errorCode, "Kullanılabilir miktar 0 dan küçük olamaz");
			}
			else if (purpose.equals(USConstants.PURPOSE_ELUS_US18_CANCEL)) {
				ECAnalyseAmountOp analyseAmountOp = session.get(ECAnalyseAmountOp.class, spin.getAsString(PARAM_KEY_OBJID));
				if (!analyseAmountOp.getOpStat().equals(USConstants.GIRIS))
					throw new KSPException(ErrorConstants.US48_errorCode);
				
				analyseAmountOp.setApproveMsgIdOid(msgIdOid);
				analyseAmountOp.setOpStat(USConstants.IPTAL);
				session.update(analyseAmountOp);
				session.flush();
			}
			
			USUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
}