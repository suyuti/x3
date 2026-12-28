package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinTransactionFactor;

@Component(name = MksComponent.Securities)
public class TM138 {
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM138_ENTRY_ISIN_TRANSACTION_FACTOR)
	public SP createIsinTransactionFactor(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String isinMicOid = "";
		
		try {
			String isin = spIn.getAsString("ISIN");
			BigDecimal transactionFactor = spIn.get("TRANSACTION_FACTOR").toBigDecimal();
			BigDecimal priceFactor = spIn.get("PRICE_FACTOR").toBigDecimal();

			if(StringUtils.isEmpty(isin)) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
			}
			
			Isin isinObj = SecuritiesUtil._getIsin(isin, "");
			
			if (isinObj == null) {
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");				
			}
			if (isinObj.getIsinsMics() == null) {
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu + ISIN kodu, tanımlı olmalıdır.");
			}
			if(StringUtils.isEmpty(transactionFactor.toString())) {
				throw new KSPException(ErrorConstants.TM49_errorCode, "Hareket katsayısı zorunludur.");	
			}
			
			isinMicOid = isinObj.getIsinsMics().getObjid();
			
			if(SecuritiesUtil.getIsinTransactionFactorByIsinMicOid(isinMicOid) != null) {
				throw new KSPException(ErrorConstants.H065_errorCode, "MIC Kodu + ISIN kodu tanımlı olmamalıdır.");				
			}else {
				session = HibernateUtil.getSession();
				IsinTransactionFactor isinTransactionFactor = new IsinTransactionFactor(isinMicOid, transactionFactor, priceFactor);
				session.save(isinTransactionFactor);
				session.flush();

				SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM138_UPDATE_ISIN_TRANSACTION_FACTOR)
	public static SP updateIsinTransactionFactor(SP spIn) throws Exception {
		Session session = null;
		
		try {

			session = HibernateUtil.getSession();
			String objId = spIn.getAsString("OBJID");
			BigDecimal transactionFactor = spIn.get("TRANSACTION_FACTOR").toBigDecimal();
			BigDecimal priceFactor = spIn.get("PRICE_FACTOR").toBigDecimal();
			
			if(StringUtils.isEmpty(transactionFactor.toString())) {
				throw new KSPException(ErrorConstants.TM49_errorCode, "Hareket katsayısı zorunludur.");	
			}
			
			IsinTransactionFactor isinTransactionFactor = session.get(IsinTransactionFactor.class, objId);
			isinTransactionFactor.setPriceFactor(priceFactor);
			isinTransactionFactor.setTransactionFactor(transactionFactor);
			session.update(isinTransactionFactor);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;

	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM138_DELETE_ISIN_TRANSACTION_FACTOR)
	public SP deleteIsinTransactionFactor(SP spIn) throws KSPException {
		Session session = null;
		
		try {
			session = HibernateUtil.getSession();

			IsinTransactionFactor isinTransactionFactor = session.get(IsinTransactionFactor.class, spIn.getAsString("OBJID"));

			isinTransactionFactor.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(isinTransactionFactor);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
}
