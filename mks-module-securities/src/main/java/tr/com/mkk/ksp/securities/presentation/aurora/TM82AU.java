package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCHANGE_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LEGAL_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OF_EXCHANGE_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

/**
 * TM82-Kıymet İşlem Durumu Tanımlama,Güncelleme ve Silme Onay/İptal Ekranı
 * 
 * @date 20.03.2008
 * @author yyilmaz
 */
public class TM82AU extends AuroraScreenUI {
	
	private static final String ERROR_CODE_SELECT_RECORD_FROM_TABLE = "Tablodan kayıt seçiniz!";
	/**
	 * @service MKK_SECURITIES_TM82_GET_SEC_OP_STATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM82_GET_SEC_OP_STATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM82_GET_SEC_OP_STATE)
	public static CSBag getSecOpStateByOpStateAndIsin(CSBag inBag)	throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		SP outSp = null;
		boolean selected = false;
		int i = 0;
		try {

			inSp.setServiceName(MksServiceEnum.SECURITIES_TM82_GET_SEC_OP_STATE_BY_OP_STATE);
			inSp.put(PARAM_KEY_ISIN,     inBag.get(PARAM_KEY_ISIN).toString());
			inSp.put(PARAM_KEY_MIC,      inBag.get(PARAM_KEY_MIC).toString());
			inSp.put(PARAM_KEY_OP_STAT,  inBag.get(PARAM_KEY_OP_STAT).toString());

			outSp = ServiceExecuter.execute(inSp);
			for ( i = 0; i < outSp.getSize(PARAM_KEY_LIST); i++) {
				selected = true;
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID,               outSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OBJID));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID,        outSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN,                outSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ISIN));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_EXCHANGE_STATE,      outSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_EXCHANGE_STATE));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OF_EXCHANGE_STATE,   outSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OF_EXCHANGE_STATE));
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_LEGAL_STATE,         outSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_LEGAL_STATE));
			}
		}
		catch (Exception e) {
			sendException(i, e, selected);
		}
		return outBag;

	}

	/**
	 * @service MKK_SECURITIES_TM82_APPROVE_CREATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM82_APPROVE_CREATE)
 public static CSBag approveCreate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		boolean selected = false;
		int i = 0;

		try {
			SP messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_APPROVE_NEW_SEC_OP_STATE);
			
			SP inSp = new SP(messageSP);
			for (i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SELECT).toBoolean()) {
					selected = true;
					inSp.setServiceName(MksServiceEnum.SECURITIES_TM82_APPROVE_NEW_SEC_OP_STATE);
					inSp.put(PARAM_KEY_ISIN_MIC_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID).toString());
					inSp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());

					ServiceExecuter.execute(inSp);
				}
			}
			if (selected) {
				createSuccessScreenMessage(outBag, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
			}
			else
				ExceptionHandler.throwCSException(ERROR_CODE_SELECT_RECORD_FROM_TABLE);
		}
		catch (Exception e) {
			sendException(i, e, selected);
		}

		return outBag;

	}

	/**
	 * @service MKK_SECURITIES_TM82_CANCEL_CREATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM82_CANCEL_CREATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM82_CANCEL_CREATE)
 public static CSBag cancelCreate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		boolean selected = false;
		int i = 0;

		try {
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_CANCEL_NEW_SEC_OP_STATE));

			for (i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SELECT).toString().equals("1")) {
					selected = true;
					inSp.setServiceName(MksServiceEnum.SECURITIES_TM82_CANCEL_NEW_SEC_OP_STATE);
					inSp.put(PARAM_KEY_ISIN_MIC_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID).toString());
					inSp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());
					ServiceExecuter.execute(inSp);

				}
			}
			if (selected) {
				createSuccessScreenMessage(outBag, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
			}
			else
				ExceptionHandler.throwCSException(ERROR_CODE_SELECT_RECORD_FROM_TABLE);
		}
		catch (Exception e) {
			sendException(i, e, selected);
		}
		return outBag;

	}

	/**
	 * @service MKK_SECURITIES_TM82_APPROVE_UPDATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM82_APPROVE_UPDATE)
 public static CSBag approveUpdate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		int i = 0;
		boolean selected = false;

		try {
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_APPROVE_UPDATE_SEC_OP_STATE));

			for (i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SELECT).toString().equals("1")) {
					selected = true;
					inSp.setServiceName(MksServiceEnum.SECURITIES_TM82_APPROVE_UPDATE_SEC_OP_STATE);
					inSp.put(PARAM_KEY_ISIN_MIC_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID).toString());
					inSp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());

					ServiceExecuter.execute(inSp);
				}
			}
			if (selected) {
				createSuccessScreenMessage(outBag, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
			}
			else
				ExceptionHandler.throwCSException(ERROR_CODE_SELECT_RECORD_FROM_TABLE);
		}
		catch (Exception e) {
			sendException(i, e, selected);
		}

		return outBag;
	}

	/**
	 * @service MKK_SECURITIES_TM82_CANCEL_UPDATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM82_CANCEL_UPDATE)
 public static CSBag cancelUpdate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		boolean selected = false;
		int i = 0;

		try {
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_CANCEL_UPDATE_SEC_OP_STATE));

			for (i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SELECT).toString().equals("1")) {
					selected = true;
					inSp.setServiceName(MksServiceEnum.SECURITIES_TM82_CANCEL_UPDATE_SEC_OP_STATE);
					inSp.put(PARAM_KEY_ISIN_MIC_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID).toString());
					inSp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());

					ServiceExecuter.execute(inSp);
				}
			}
			if (selected) {
				createSuccessScreenMessage(outBag, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
			}
			else
				ExceptionHandler.throwCSException(ERROR_CODE_SELECT_RECORD_FROM_TABLE);
		}
		catch (Exception e) {
			sendException(i, e, selected);
		}

		return outBag;
	}

	/**
	 * @service MKK_SECURITIES_TM82_APPROVE_DELETE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM82_APPROVE_DELETE)
 public static CSBag approveDelete(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		int i = 0;
		boolean selected = false;

		try {
			
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_APPROVE_DELETE_SEC_OP_STATE));
			for (i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SELECT).toString().equals("1")) {
					selected = true;
					inSp.setServiceName(MksServiceEnum.SECURITIES_TM82_APPROVE_DELETE_SEC_OP_STATE);
					inSp.put(PARAM_KEY_ISIN_MIC_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID).toString());
					inSp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());

					ServiceExecuter.execute(inSp);
				}
			}
			if (selected) {
				createSuccessScreenMessage(outBag, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
			}
			else
				ExceptionHandler.throwCSException(ERROR_CODE_SELECT_RECORD_FROM_TABLE);
		}
		catch (Exception e) {
			sendException(i, e, selected);
		}

		return outBag;
	}

	/**
	 * @service MKK_SECURITIES_TM82_CANCEL_DELETE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM82_CANCEL_DELETE)
	public static CSBag cancelDelete(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();
		boolean selected = false;
		int i = 0;

		try {
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_CANCEL_DELETE_SEC_OP_STATE));

			for (i = 0; i < inBag.getSize(PARAM_KEY_LIST); ++i) {
				if (inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_SELECT).toString().equals("1")) {
					selected = true;
					inSp.setServiceName(MksServiceEnum.SECURITIES_TM82_CANCEL_DELETE_SEC_OP_STATE);
					inSp.put(PARAM_KEY_ISIN_MIC_OID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID).toString());
					inSp.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_LIST, i, PARAM_KEY_OBJID).toString());

					ServiceExecuter.execute(inSp);
				}
			}
			if (selected) {
				createSuccessScreenMessage(outBag, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
			}
			else
				ExceptionHandler.throwCSException(ERROR_CODE_SELECT_RECORD_FROM_TABLE);
		}
		catch (Exception e) {
			sendException(i, e, selected);
		}
		return outBag;
	}
	
	private static void sendException(int i, Exception e, boolean isSelected) throws CSException {
		if(isSelected) 
			ExceptionHandler.throwCSException(String.valueOf(i + 1)	+ ". satırda hata :" + e.getMessage());		
		else 
			ExceptionHandler.throwCSException(e);
				
	}

}
