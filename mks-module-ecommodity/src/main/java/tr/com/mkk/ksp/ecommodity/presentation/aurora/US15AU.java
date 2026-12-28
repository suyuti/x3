package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_GRUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRUP_CIRCIRLAMA_BOY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HASAT_DONEMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LDMEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_SUBE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SINIF_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SON_DEPOLAMA_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIP_CESIT_BOLGE_ACIKLAMA;

import org.apache.commons.lang3.StringUtils;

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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

public class US15AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US15_GET_ISIN_DETAIL_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US15_GET_ISIN_DETAIL_ENTRY_LIST)
	public static CSBag getIsinDetailEnteryList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spin = new SP();
			spin.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_OP_TYPE).toString()); // G or T
			spin.setServiceName(MksServiceEnum.ELUS_GET_ISIN_DETAIL_ENTERY_LIST);

			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.executeInNewTx(spin));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US15_APPROVE_ISIN_DETAIL_ENTERY)
	public static CSBag approveIsinDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US15_APPROVE_ISIN_DETAIL);

			SP spin = new SP();
			spin.putAll(spMessage);

			boolean recordSelected = false;
			String serviceResult = "";
			StringBuilder errorMessageBuilder = new StringBuilder();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {

				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toBoolean()) {
					recordSelected = true;
					spin.setServiceName(MksServiceEnum.ELUS_APPROVE_ISIN_DETAIL);
					spin.put(PARAM_KEY_OBJID                        , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OID).toString());
					spin.put(PARAM_KEY_OP_TYPE                      , inBag.get(PARAM_KEY_OP_TYPE).toString());
					// For notification
					spin.put(PARAM_KEY_LD_UYE_KODU                  , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_LDMEMBER).toString());
					spin.put(PARAM_KEY_LD_SUBE_KODU                 , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH).toString());
					spin.put(PARAM_KEY_ISIN                         , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
					spin.put(PARAM_KEY_TIP_CESIT_BOLGE_ACIKLAMA     , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_TYPE).toString());
					spin.put(PARAM_KEY_GRUP_CIRCIRLAMA_BOY_ACIKLAMA , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_GROUP).toString());
					spin.put(PARAM_KEY_SINIF_ACIKLAMA               , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_CLASS).toString());
					spin.put(PARAM_KEY_ALT_GRUP                     , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_COMM_SUBGROUP).toString());
					spin.put(PARAM_KEY_SON_DEPOLAMA_TARIHI          , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_LAST_DEPOSIT_DATE).toString());
					spin.put(PARAM_KEY_HASAT_DONEMI                 , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_HARVERST_DATE).toString());// tanım veya güncelleme işlemi bilgisini saklar
					spin.put(PARAM_KEY_ORIGIN                       , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ORIGIN).toString());

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, i);
					if(StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (!recordSelected)
				ExceptionHandler.throwCSException(USConstants.SELECT_CHECK_MESSAGE);

			if (errorMessageBuilder.length() > 0)
				ExceptionHandler.throwCSException(errorMessageBuilder.toString());

			createScreenMessage(outBag, USConstants.SUCCESS);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US15_REFUSE_ISIN_DETAIL_ENTERY)
	public static CSBag refuseIsinDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		boolean recordSelected = false;

		try {
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US15_CANCEL_ISIN_DETAIL);

			SP spin = new SP();
			spin.putAll(spMessage);
			
			String serviceResult = "";
			StringBuilder errorMessageBuilder = new StringBuilder();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toBoolean()) {
					recordSelected = true;
					spin.setServiceName(MksServiceEnum.ELUS_REFUSE_ISIN_DETAIL);
					spin.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OID).toString());

					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, i);
					if(StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (!recordSelected)
				ExceptionHandler.throwCSException(USConstants.SELECT_CHECK_MESSAGE);

			if (errorMessageBuilder.length() > 0)
				ExceptionHandler.throwCSException(errorMessageBuilder.toString());

			createScreenMessage(outBag, USConstants.SUCCESS);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}