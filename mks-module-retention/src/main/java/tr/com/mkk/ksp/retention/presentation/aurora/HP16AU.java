package tr.com.mkk.ksp.retention.presentation.aurora;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.retention.internal.RetentionConstants;
import tr.com.mkk.ksp.retention.internal.RetentionUtil;

/**
 * Hapis işlemleri kapsamında yer alan "Hapis Kaldırma Onay/İptal" ekranı için ekran fonksiyonlarının karşılandığı class.
 */
public class HP16AU extends AuroraScreenUI {

	/**
	 * Hapis Kaldırma İşlemleri kapsamında Onay veya İptal Bekleyen statülerindeki kayıtları yapılan seçime göre ekrana getiren metot.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HP16_GET_RETENTIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HP16_GET_RETENTIONS)
 public static CSBag getRetentions(CSBag inBag) throws CSException {
		String addDefCode = "";
		String accNo = "";
		String ismid = RetentionConstants.BLANK;
		String senderMember = RetentionConstants.BLANK;
		String accOid = "";
		String senderMemberOid = RetentionConstants.BLANK;
		String addDefCodeOid = "";
		BigDecimal canRetRefNo = BigDecimal.valueOf(0);
		int retens = 0;
		CSBag outBag = new CSBag();
		SP retentionOutSP;
		SP tempSP = new SP();
		SP temperSP;
		try {
			senderMember = CSSession.getSession().getSessionParameter(RetentionConstants.LBL_CORE_ORGANIZATION_ID).toString();
			senderMemberOid = RetentionUtil.getMemberById(senderMember).getAsString(RetentionConstants.LBL_MBR_OID);
			addDefCode = inBag.existsBagKey(RetentionConstants.LBL_ADD_DEF_CODE)
					&& !inBag.get(RetentionConstants.LBL_ADD_DEF_CODE).toString().trim().equals(RetentionConstants.BLANK)
							? inBag.get(RetentionConstants.LBL_ADD_DEF_CODE).toString() : RetentionConstants.BLANK;
			accNo = inBag.existsBagKey(RetentionConstants.LBL_ACC_NO)
					&& !inBag.get(RetentionConstants.LBL_ACC_NO).toString().trim().equals(RetentionConstants.BLANK)
							? inBag.get(RetentionConstants.LBL_ACC_NO).toString() : RetentionConstants.BLANK;
			if (inBag.existsBagKey(RetentionConstants.LBL_CANRETREFNO)
					&& !inBag.get(RetentionConstants.LBL_CANRETREFNO).toString().trim().equals(RetentionConstants.BLANK)
					&& !inBag.get(RetentionConstants.LBL_CANRETREFNO).toString().trim().equals("0")) {
				try {
					canRetRefNo = new BigDecimal(inBag.get(RetentionConstants.LBL_CANRETREFNO).toString());
				}
				catch (Exception e1) {
					ExceptionHandler.throwCSException("Referans numarası sayısal olmalıdır.");
				}
				try {
					RetentionUtil.getCancelRetentionInformation(canRetRefNo);
				}
				catch (Exception e) {
					handleException(e);
				}
			}
			else {
				canRetRefNo = new BigDecimal("0");
			}
			if ((inBag.existsBagKey(RetentionConstants.LBL_MIC_ID)
					&& !inBag.get(RetentionConstants.LBL_MIC_ID).toString().trim().equals(RetentionConstants.BLANK))) {
				tempSP.put(RetentionConstants.LBL_MIC, inBag.get(RetentionConstants.LBL_MIC_ID).toString());
			}
			if (inBag.existsBagKey(RetentionConstants.LBL_ISIN_ID)
					&& !inBag.get(RetentionConstants.LBL_ISIN_ID).toString().trim().equals(RetentionConstants.BLANK)) {
				tempSP.put(RetentionConstants.LBL_ISIN, inBag.get(RetentionConstants.LBL_ISIN_ID).toString());
			}
			if ((tempSP.existsKey(RetentionConstants.LBL_ISIN) && !tempSP.existsKey(RetentionConstants.LBL_MIC))
					|| (!tempSP.existsKey(RetentionConstants.LBL_ISIN) && tempSP.existsKey(RetentionConstants.LBL_MIC))) {
				ExceptionHandler.throwCSException("Sorgulamak istenen MIC ISIN bulunamadı.");
			}
			if (tempSP.existsKey(RetentionConstants.LBL_ISIN)) {
				ismid = RetentionConstants.BLANK;
				temperSP = RetentionUtil.getDefinedIsinMic(tempSP);
				if (temperSP.existsKey(RetentionConstants.LBL_ISIN_MIC_OID)) {
					ismid = temperSP.getAsString(RetentionConstants.LBL_ISIN_MIC_OID);
				}
				else {
					ExceptionHandler.throwCSException("Sorgulamak istenen MIC ISIN bulunamadı.");
				}
				tempSP.clear();
				temperSP.clear();
				tempSP.put(RetentionConstants.LBL_ISIN_MIC_OID, ismid);
			}
			if (!accNo.equals(RetentionConstants.BLANK)) {
				tempSP.put(RetentionConstants.LBL_ACC_NO, accNo);
				tempSP.put(RetentionConstants.LBL_MEMBER_ID, senderMember);
				try {
					accOid = RetentionUtil.getAccount(tempSP).getAsString(RetentionConstants.LBL_ACC_OID);
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException("Yatırımcı hesap numarası bulunamadı.");
				}
				tempSP.clear();
			}
			else {
				accOid = RetentionConstants.BLANK;
			}
			if (!addDefCode.equals(RetentionConstants.BLANK)) {
				tempSP.put(RetentionConstants.LBL_ADD_DEF_CODE, addDefCode);
				try {
					addDefCodeOid = RetentionUtil.getDefinedAddDef(tempSP).getAsString(RetentionConstants.LBL_ADD_DEF_OID);
				}
				catch (Exception e) {
					ExceptionHandler.throwCSException("Ek tanım sistemde tanım değil.");
				}
				tempSP.clear();
			}
			else {
				addDefCodeOid = RetentionConstants.BLANK;
			}
			tempSP.put(RetentionConstants.LBL_ISIN_MIC_OID, ismid);
			tempSP.put(RetentionConstants.LBL_ACCOUNT_OID, accOid);
			tempSP.put(RetentionConstants.LBL_ADD_DEF_CODE_OID, addDefCodeOid);
			tempSP.put(RetentionConstants.LBL_RETREFNO, canRetRefNo);
			tempSP.put(RetentionConstants.LBL_SENDER_MEMBER, senderMemberOid);
			tempSP.put(RetentionConstants.LBL_RECORD_STATUS, KSPConstants.ACTIVE);
			tempSP.put(RetentionConstants.LBL_OPSTAT, KSPConstants.HPR_ENTER);
			tempSP.put(RetentionConstants.LBL_RETTYPE, RetentionConstants.VAL_TRUE);
			retentionOutSP = RetentionUtil.getAllRetentions(tempSP);
			tempSP.clear();
			retens = retentionOutSP.getSize(RetentionConstants.LBL_OTABLE);
			if (retens > 0) {
				for (int j = 0; j < retens; j++) {
					tempSP = RetentionUtil
							.getAccountByOid(retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_UYE_HESAP));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_UYE_HESAP, tempSP.getAsString(RetentionConstants.LBL_ACC_NO));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ACC_TYPE,
							(tempSP.existsKey(RetentionConstants.LBL_ACC_JOINT) && tempSP.getAsString(RetentionConstants.LBL_ACC_JOINT).equals("I")
									? "Tekil"
									: (tempSP.existsKey(RetentionConstants.LBL_ACC_JOINT)
											&& tempSP.getAsString(RetentionConstants.LBL_ACC_JOINT).equals("J") ? "Müşterek"
													: RetentionConstants.BLANK)));
					tempSP = RetentionUtil.getInvestorFromMemAccOid(tempSP.getAsString(RetentionConstants.LBL_ACC_NO), senderMember);
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_NAME,
							tempSP.getAsString(RetentionConstants.LBL_LIST, 0, RetentionConstants.LBL_FIRST_NAME));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_SURNAME,
							tempSP.getAsString(RetentionConstants.LBL_LIST, 0, RetentionConstants.LBL_LAST_NAME));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_TITLE,
							tempSP.getAsString(RetentionConstants.LBL_LIST, 0, RetentionConstants.LBL_TITLE));
					tempSP.clear();
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_CANRETREFNO,
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RETREFNO));
					tempSP = RetentionUtil.getSecurityByIsinMicByOid(
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ISINMIC_OID));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_MIC, tempSP.getAsString(RetentionConstants.LBL_MIC));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ISIN, tempSP.getAsString(RetentionConstants.LBL_ISIN));
					tempSP.clear();
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ADD_DEF,
							RetentionUtil
									.getSecAddDefByOid(retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ADD_DEF))
									.getAsString(RetentionConstants.LBL_ADD_DEF_CODE));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RET_AMOUNT,
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RET_AMOUNT));
					tempSP.put(RetentionConstants.LBL_ACCOUNT_OID,
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_UYE_HESAP));
					tempSP.put(RetentionConstants.LBL_SUBACCOUNT_OID,
							RetentionUtil.getSubAccountFromCode(KSPConstants.HAPIS_HESABI).getAsString(RetentionConstants.LBL_SUB_ACC_OID));
					tempSP.put(RetentionConstants.LBL_ISINMIC_OID,
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ISINMIC_OID));
					tempSP.put(RetentionConstants.LBL_ADD_DEF_CODE_OID,
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_ADD_DEF));
					BigDecimal retbalance = ((Integer
							.parseInt(RetentionUtil.getAccountBalances(tempSP).getAsString(RetentionConstants.LBL_BALANCE_COUNT)) > 0)
									? RetentionUtil.getAccountBalances(tempSP).get(RetentionConstants.LBL_BALANCE, 0, RetentionConstants.LBL_BALANCE)
											.toBigDecimal()
									: new BigDecimal("0"));
					tempSP.clear();
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_BALANCE_AMOUNT, retbalance.toString());
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RET_RMV_AMOUNT,
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_RET_AMOUNT));
					tempSP.put(RetentionConstants.LBL_REASON_OID,
							retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_CANCEL_RET_OID));
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_REM_CAUSE,
							((tempSP.getAsString(RetentionConstants.LBL_REASON_OID).equals(RetentionConstants.BLANK)) ? RetentionConstants.BLANK
									: RetentionUtil.getCancelRetentionCauseByOid(tempSP).getAsString(RetentionConstants.LBL_REASON_CODE)));
					tempSP.clear();
					outBag.put(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_DESC,
							(retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_DESC)
									.equals(RetentionConstants.BLANK)) ? RetentionConstants.BLANK
											: retentionOutSP.getAsString(RetentionConstants.LBL_OTABLE, j, RetentionConstants.LBL_DESC));
				}
			}
			else {
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_UYE_HESAP, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_ACC_TYPE, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_NAME, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_SURNAME, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_TITLE, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_RETREFNO, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_MIC, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_ISIN, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_ADD_DEF, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_RET_AMOUNT, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_BALANCE_AMOUNT, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_RET_REM_AMOUNT, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_RET_RMV_AMOUNT, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_REM_CAUSE, RetentionConstants.BLANK);
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_DESC, RetentionConstants.BLANK);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Hapis Kaldırma işlemleri kapsamında Onay Bekleyen, İptal Bekleyen statülerindeki kayıtları seçilen ilgili işleme tabi tutan metot.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HP16_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		try {

			SP spout;
			String button = ((inBag.existsBagKey(RetentionConstants.LBL_PROCESS)) ? inBag.get(RetentionConstants.LBL_PROCESS).toString() : RetentionConstants.BLANK);
			String purpose = "";

			if (button.equals(RetentionConstants.LBL_ONAY)) {
				purpose = RetentionConstants.PURPOSE_APPROVE_RETENTION_RELEASE;
			}
			else if (button.equals(RetentionConstants.LBL_IPTAL)) {
				purpose = RetentionConstants.PURPOSE_CANCEL_RETENTION_RELEASE;
			}

			spout = createMessage(inBag, RetentionConstants.VAL_TYPE, purpose);

			SP spin = new SP();
			SP orderResult = new SP();
			spin.putAll(spout);
			int typeCount = inBag.getSize(RetentionConstants.LBL_OTABLE);
			int indx = 1;
			int indxCth = 0;
			int indxEls = 0;

			if (button.equals(RetentionConstants.LBL_ONAY)) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().equals(RetentionConstants.VAL_CHECK_TRUE)) {
						spin.put(RetentionConstants.LBL_UYE_HESAP, inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
						spin.put(RetentionConstants.LBL_CANRETREFNO, inBag.get(RetentionConstants.LBL_OTABLE, i, 6).toString());
						spin.put(RetentionConstants.LBL_MIC, inBag.get(RetentionConstants.LBL_OTABLE, i, 7).toString());
						spin.put(RetentionConstants.LBL_ISIN, inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
						spin.put(RetentionConstants.LBL_ADD_DEF, inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
						spin.put(RetentionConstants.LBL_RET_RMV_AMOUNT, inBag.get(RetentionConstants.LBL_OTABLE, i, 11).toString());
						spin.put(RetentionConstants.LBL_REM_CAUSE, inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toString());
						spin.put(RetentionConstants.LBL_DESC, inBag.get(RetentionConstants.LBL_OTABLE, i, 13).toString());
						try {
							spin.put(RetentionConstants.LBL_ORDER_INDEX, indx);
							spin.setServiceName(MksServiceEnum.HPR_ACCEPT);
							ServiceExecuter.executeInNewTx(spin);

							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, indx + RetentionConstants.BLANK);
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);

						}
						catch (KSPException e) {
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CHECK,
									((!inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().trim().equals(RetentionConstants.BLANK))
											? inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString() : RetentionConstants.VAL_CHECK_FALSE));
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_UYE_HESAP,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_NAME,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 2).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_SURNAME,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 3).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_TITLE,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 4).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ACC_TYPE,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 5).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CANRETREFNO,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 6).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_MIC,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 7).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ISIN,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ADD_DEF,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_BALANCE_AMOUNT,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 10).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_RET_RMV_AMOUNT,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 11).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_REM_CAUSE,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_DESC,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 13).toString());
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, indx + RetentionConstants.BLANK);
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE, e.getCode());
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_DETAILS, e.getMessage());

							RetentionUtil.call_NOTIFICATIONInNewTx(spin, String.valueOf(indx), e.getCode(), e.getMessage());
							indxCth++;
						}
					}
					else {
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CHECK,
								((!inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().trim().equals(RetentionConstants.BLANK))
										? inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString() : RetentionConstants.VAL_CHECK_FALSE));
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_UYE_HESAP,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_NAME,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 2).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_SURNAME,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 3).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_TITLE,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 4).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ACC_TYPE,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 5).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CANRETREFNO,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 6).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_MIC,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 7).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ISIN,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ADD_DEF,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_BALANCE_AMOUNT,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 10).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_RET_RMV_AMOUNT,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 11).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_REM_CAUSE,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_DESC,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 13).toString());
						orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, indx + RetentionConstants.BLANK);
						orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE,
								RetentionConstants.VAL_ERROR_CODE_EMPTY);
						indxEls++;
					}
					indx++;
				}
				if (indx == 1 || indxEls + 1 == indx) {
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçmediniz.");
				}
			}
			else if (button.equals(RetentionConstants.LBL_IPTAL)) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().equals(RetentionConstants.VAL_CHECK_TRUE)) {
						spin.put(RetentionConstants.LBL_UYE_HESAP, inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
						spin.put(RetentionConstants.LBL_CANRETREFNO, inBag.get(RetentionConstants.LBL_OTABLE, i, 6).toString());
						spin.put(RetentionConstants.LBL_MIC, inBag.get(RetentionConstants.LBL_OTABLE, i, 7).toString());
						spin.put(RetentionConstants.LBL_ISIN, inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
						spin.put(RetentionConstants.LBL_ADD_DEF, inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
						spin.put(RetentionConstants.LBL_RET_RMV_AMOUNT, inBag.get(RetentionConstants.LBL_OTABLE, i, 11).toString());
						spin.put(RetentionConstants.LBL_REM_CAUSE, inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toString());
						spin.put(RetentionConstants.LBL_DESC, inBag.get(RetentionConstants.LBL_OTABLE, i, 13).toString());
						try {
							spin.put(RetentionConstants.LBL_ORDER_INDEX, indx);
							spin.setServiceName(MksServiceEnum.HPR_CANCEL);
							ServiceExecuter.executeInNewTx(spin);

							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, indx + RetentionConstants.BLANK);
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);

						}
						catch (KSPException e) {
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CHECK,
									((!inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().trim().equals(RetentionConstants.BLANK))
											? inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString() : RetentionConstants.VAL_CHECK_FALSE));
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_UYE_HESAP,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_NAME,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 2).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_SURNAME,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 3).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_TITLE,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 4).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ACC_TYPE,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 5).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CANRETREFNO,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 6).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_MIC,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 7).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ISIN,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ADD_DEF,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_BALANCE_AMOUNT,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 10).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_RET_RMV_AMOUNT,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 11).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_REM_CAUSE,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toString());
							outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_DESC,
									inBag.get(RetentionConstants.LBL_OTABLE, i, 13).toString());
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE, e.getCode());
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_DETAILS, e.getMessage());
							orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, i + RetentionConstants.BLANK);

							RetentionUtil.call_NOTIFICATIONInNewTx(spin, String.valueOf(indx), e.getCode(), e.getMessage());
							indxCth++;
						}
					}
					else {
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CHECK,
								((!inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().trim().equals(RetentionConstants.BLANK))
										? inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString() : RetentionConstants.VAL_CHECK_FALSE));
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_UYE_HESAP,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_NAME,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 2).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_SURNAME,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 3).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_TITLE,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 4).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ACC_TYPE,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 5).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_CANRETREFNO,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 6).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_MIC,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 7).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ISIN,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_ADD_DEF,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_BALANCE_AMOUNT,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 10).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_RET_RMV_AMOUNT,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 11).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_REM_CAUSE,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 12).toString());
						outBag.put(RetentionConstants.LBL_OTABLE, indxCth + indxEls, RetentionConstants.LBL_DESC,
								inBag.get(RetentionConstants.LBL_OTABLE, i, 13).toString());
						orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ORDER_NO, indx + RetentionConstants.BLANK);
						orderResult.put(RetentionConstants.LBL_LIST, indx, RetentionConstants.LBL_ERROR_CODE,
								RetentionConstants.VAL_ERROR_CODE_EMPTY);
						indxEls++;
					}
					indx++;
				}
				if (indx == 1 || indxEls + 1 == indx) {
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçmediniz.");
				}
			}
			StringBuilder msg = new StringBuilder(
					" Mesajınız " + spout.getAsString(RetentionConstants.LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			int scs = 0;
			for (int j = 1; j < orderResult.getSize(RetentionConstants.LBL_LIST); j++) {
				if (!orderResult.getAsString(RetentionConstants.LBL_LIST, j, RetentionConstants.LBL_ERROR_CODE)
						.equals(RetentionConstants.VAL_ERROR_CODE_EMPTY)) {
					msg.append(j + ". emrin sonucu:  " + orderResult.getAsString(RetentionConstants.LBL_LIST, j, RetentionConstants.LBL_ERROR_CODE)
							+ " -- "
							+ ((orderResult.getAsString(RetentionConstants.LBL_LIST, j, RetentionConstants.LBL_ERROR_CODE)
									.equals(ErrorConstants._0000_errorCode)) ? "Sisteme başarı ile kaydedilmiştir."
											: orderResult.getAsString(RetentionConstants.LBL_LIST, j, RetentionConstants.LBL_ERROR_DETAILS))
							+ "\n");
					if (orderResult.getAsString(RetentionConstants.LBL_LIST, j, RetentionConstants.LBL_ERROR_CODE)
							.equals(ErrorConstants._0000_errorCode)) {
						scs++;
					}
				}
			}
			if (scs > 0) {
				outBag.put(RetentionConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
			}
			else {
				outBag.put(RetentionConstants.LBL_ERROR_CODE, RetentionConstants.VAL_ERROR_CODE_EMPTY);
			}
			createScreenMessage(outBag, msg.toString());

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}