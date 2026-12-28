package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;

public class US34AU extends AuroraScreenUI implements USConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US34_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spMessage;
		try {
			SP spin = new SP();
			StringBuilder errMsg = new StringBuilder("");
			String processType = inBag.get(PROCESS_TYPE).toString();
			String purpose = "";
			MksServiceEnum serviceName = null;

			switch (processType) {
			case PROCESS_FIRST_ACCEPT:
				purpose = PURPOSE_ELUS_US34_FIRST_ACCEPT_AK;
				serviceName = MksServiceEnum.ELUS_US34_FIRST_ACCEPT;
				break;
			case PROCESS_FIRST_REFUSE:
				purpose = PURPOSE_ELUS_US34_FIRST_REFUSE_AK;
				serviceName = MksServiceEnum.ELUS_US34_FIRST_REFUSE;
				break;
			case PROCESS_ACCEPT:
				purpose = PURPOSE_ELUS_US36_ACCEPT_AK;
				serviceName = MksServiceEnum.ELUS_US36_ACCEPT;
				break;
			case PROCESS_CANCEL:
				purpose = PURPOSE_ELUS_US36_CANCEL_AK;
				serviceName = MksServiceEnum.ELUS_US36_CANCEL;
				break;
			case PROCESS_REFUSE:
				purpose = PURPOSE_ELUS_US36_REFUSE_AK;
				serviceName = MksServiceEnum.ELUS_US36_REFUSE;
				break;
			case PROCESS_FIRST_REFUSE_FROM_ON:
				purpose = PURPOSE_ELUS_US36_FIRST_REFUSE_AK;
				serviceName = MksServiceEnum.ELUS_US36_FIRST_REFUSE;
				break;
			default:
				break;
			}

			spMessage = createMessage(inBag, KSPConstants.ELUS, purpose);

			spin.putAll(spMessage);
			spin.setServiceName(serviceName);
			int counter = 0;
			int index 	= 0;
			
			for (int i = 0; i < inBag.getSize(TABLE); ++i) {
				if (inBag.get(TABLE, i, SELECTED).toBoolean()) {
					
					if (counter >= 1)
						ExceptionHandler.throwCSException("İşlem için sadece bir kayıt seçilmelidir.");
					
					String refNo = inBag.get(TABLE, i, REF_NO).toString();
					if (!StringUtils.isEmpty(refNo)) {
						spin.put(REF_NO, refNo);
						spin.put(LD_MBR_ID, inBag.get(TABLE, i, LD_MBR_ID).toString());
						spin.put(AK_MBR_ID, inBag.get(TABLE, i, AK_MBR_ID).toString());
						spin.put(ACC_NO, inBag.get(TABLE, i, ACC_NO).toString());
						spin.put(ISIN, inBag.get(TABLE, i, ISIN).toString());
						spin.put(BRANCH_CODE, inBag.get(TABLE, i, BRANCH_CODE).toString());
						spin.put(OP_STAT, inBag.get(TABLE, i, OP_STAT).toString());
						spin.put(AMOUNT, inBag.get(TABLE, i, AMOUNT).toString());
						spin.put(OP_START_MBR_ID, inBag.get(TABLE, i, STARTER_MBR).toString());

					}
					counter++;
					
				}
			}

			errMsg.append(USUtil.exeuteServiceInNewTxWithoutException(spin, index));
			 
			if (counter == 0)
				ExceptionHandler.throwCSException("İşlem için sadece bir kayıt seçilmelidir.");
			
			if(!StringUtils.isEmpty(errMsg.toString()))
				ExceptionHandler.throwCSException(errMsg.toString());
			
			createScreenMessage(outBag, "İşlem başarılı bir şekilde gerçekleşmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Elus iptal kaydına ait detay bilgisini verir AURORA Servis : MKK_ELUS_CANCEL_DETAIL
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_CANCEL_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_CANCEL_DETAIL)
	public static CSBag getElusCancelDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String refNo = inBag.get(REF_NO).toString();
			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, USConstants.OP_TYPE_CANCEL);

			String akMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", "", opEntry.getCsdAccIdOid()).getAsString(MBR_ID);
			String ldMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getEcBranch().getMbrIdOid(), "").getAsString(MBR_ID);
			String accNo = USUtil.getAccount(opEntry.getCsdAccIdOid())
			        .getAsString(ACC_NO);
			String isin = opEntry.getIsinMic().getIsin().getIsin();

			SP invSP = USUtil.getElusInvestorInfo(new SP()
			        .put(MERNIS_TAXNO, opEntry.getDepositMernisTaxNo())
			        .put(MEMBER_ID, akMbrId)
			        .put(ACC_NO, accNo));
			invSP.put(AD_SOYAD_UNVAN,
			        invSP.existsKey(HESAP_AD_SOYAD_UNVAN) ? invSP.getAsString(HESAP_AD_SOYAD_UNVAN) : invSP.getAsString(ILK_AD_SOYAD_UNVAN));
			SP isinDetailSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);
			inBag.copyTo(outBag);
			outBag.put(LD_MBR_ID, ldMbrId);
			outBag.put(BRANCH_CODE, opEntry.getEcBranch().getBranchCode());
			outBag.put(AK_MBR_ID, akMbrId);
			outBag.put(ACC_NO, accNo);
			outBag.put(TCKN_OR_VKN, opEntry.getDepositMernisTaxNo());
			outBag.put(NAME_SURNAME_TITLE, invSP.existsKey(AD_SOYAD_UNVAN) ? invSP.getAsString(AD_SOYAD_UNVAN) : "");
			outBag.put(EMAIL, invSP.existsKey(EMAIL) ? invSP.getAsString(EMAIL) : "");
			outBag.put(TEL, invSP.existsKey(TEL) ? invSP.getAsString(TEL) : "");
			outBag.put(ISIN, isin);
			outBag.put(ISIN_DEF, isinDetailSP.getAsString(ISIN_DEF));
			outBag.put(AMOUNT, null != opEntry.getDeliveredAmount() ? opEntry.getDeliveredAmount().toString() : "");
			outBag.put(CUSTODY_TYPE, opEntry.getCustodyType());
			outBag.put(ADD_DEF_CODE, USUtil.getEcTransaction(opEntry.getObjid()));
			outBag.put(COMM_UNIT, isinDetailSP.getAsString(COMM_UNIT));
			outBag.put(COMM_TYPE, isinDetailSP.getAsString(COMM_TYPE));
			outBag.put(COMM_CLASS, isinDetailSP.getAsString(COMM_CLASS));
			outBag.put(COMM_GROUP, isinDetailSP.getAsString(COMM_GROUP));
			outBag.put(COMM_SUBGROUP, isinDetailSP.getAsString(COMM_SUBGROUP));
			outBag.put(LAST_DEPOSIT_DATE, new MKKDateTime(isinDetailSP.getAsString(LAST_DEPOSIT_DATE)).toDateString("/"));
			outBag.put(REASON, 0, 0, opEntry.getReason().getObjid());
			outBag.put(REASON, 0, 1, opEntry.getReason().getReason());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
