package tr.com.mkk.ksp.retention.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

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
 * Hapis işlemleri kapsamında yer alan "Hapis Giriş" ekranı için ekran fonksiyonlarının karşılandığı class.
 */
public class HP10AU extends AuroraScreenUI {

	/**
	 * İlgili üyeye ve Yatırımcı hesap numarasına ait bakiye bilgilerini ekrana getiren metot.
	 * 
	 * @param inBag Üye, yatırımcı hesap numarası ve kıymet bilgilerini içeren CSBag tipindeki paket.
	 * @return outBag İlgili üye, yatırımcı ve kıymete ait bakiye bilgilerini içeren CSBag tipindeki paket.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HP10_GET_ACCOUNT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HP10_GET_ACCOUNT)
 public static CSBag getAccount(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tempSP = new SP();
		String memOid = RetentionConstants.BLANK;
		String accOid = RetentionConstants.BLANK;
		String subAccOid = RetentionConstants.BLANK;
		String isin = RetentionConstants.BLANK;
		String mic = RetentionConstants.BLANK;
		SP blnc = new SP();
		int blsze = 0;
		boolean ctrlAcc = false;

		try {

			if (inBag.existsBagKey(RetentionConstants.LBL_ACC_NO) && StringUtils.isNotBlank(inBag.get(RetentionConstants.LBL_ACC_NO).toString())) {
				ctrlAcc = true;
			}
			else {
				throw new CSException(0, "Yatırımcı Hesap Numarası dolu olmalıdır.");
			}
			if (ctrlAcc) {

				if ((inBag.existsBagKey(RetentionConstants.LBL_MIC_ID)
						&& !inBag.get(RetentionConstants.LBL_MIC_ID).toString().trim().equals(RetentionConstants.BLANK))) {
					tempSP.put(RetentionConstants.LBL_MIC, inBag.get(RetentionConstants.LBL_MIC_ID).toString());
				}
				if (inBag.existsBagKey(RetentionConstants.LBL_ISIN_ID)
						&& !inBag.get(RetentionConstants.LBL_ISIN_ID).toString().trim().equals(RetentionConstants.BLANK)) {
					tempSP.put(RetentionConstants.LBL_ISIN, inBag.get(RetentionConstants.LBL_ISIN_ID).toString());
				}

				if (!inBag.get(RetentionConstants.LBL_SEC_CODE).toString().trim().equals(RetentionConstants.BLANK)) {
					tempSP.put(RetentionConstants.LBL_MEMBER_ID, inBag.get(RetentionConstants.LBL_SEC_CODE).toString());
					memOid = RetentionUtil.getMember(tempSP).getAsString(RetentionConstants.LBL_MBR_OID);
					tempSP.put(RetentionConstants.LBL_MEMBER_OID, memOid);

					if (!inBag.get(RetentionConstants.LBL_ACC_NO).toString().trim().equals(RetentionConstants.BLANK)) {
						tempSP.put(RetentionConstants.LBL_ACC_NO, inBag.get(RetentionConstants.LBL_ACC_NO).toString());
						try {
							accOid = RetentionUtil.getAccount(tempSP).getAsString(RetentionConstants.LBL_ACC_OID);
						}
						catch (Exception e) {
							throw new KSPException(ErrorConstants.Y001_errorCode, "Uyeye ait yatırımcı hesap numarası bulunamadı.");
						}
						tempSP.put(RetentionConstants.LBL_ACCOUNT_OID, accOid);

						if (!inBag.get(RetentionConstants.LBL_SUB_ACC_NO).toString().trim().equals(RetentionConstants.BLANK)) {
							subAccOid = RetentionUtil.getSubAccountFromCode(inBag.get(RetentionConstants.LBL_SUB_ACC_NO).toString())
									.getAsString(RetentionConstants.LBL_SUB_ACC_OID);
							tempSP.put(RetentionConstants.LBL_SUBACCOUNT_OID, subAccOid);

							tempSP.put(RetentionConstants.LBL_ADD_DEF_CODE, inBag.get(RetentionConstants.LBL_ADD_DEF_CODE).toString());
							boolean isExistAddDef = RetentionUtil.getDefinedAddDef(tempSP).existsKey(RetentionConstants.LBL_ADD_DEF_OID);
							if (!inBag.get(RetentionConstants.LBL_ADD_DEF_CODE).toString().trim().equals("") && !isExistAddDef) {
								throw new KSPException(ErrorConstants.H004_errorCode, "Ek tanım tanımlı değil.");
							}
							else {
								tempSP.put(RetentionConstants.LBL_ADD_DEF_OID, isExistAddDef);
							}

							mic = inBag.existsBagKey(RetentionConstants.LBL_MIC_ID) ? inBag.get(RetentionConstants.LBL_MIC_ID).toString()
									: RetentionConstants.BLANK;
							isin = inBag.existsBagKey(RetentionConstants.LBL_ISIN_ID) ? inBag.get(RetentionConstants.LBL_ISIN_ID).toString()
									: RetentionConstants.BLANK;

							if (!isin.equals(RetentionConstants.BLANK) && !mic.equals(RetentionConstants.BLANK)) {
								SP temp = RetentionUtil.validateIsinMic(isin, mic,
										RetentionUtil.getMemberById(
												CSSession.getSession().getSessionParameter(RetentionConstants.LBL_CORE_ORGANIZATION_ID).toString())
												.getAsString(RetentionConstants.LBL_MBR_OP_STAT),
										KSPConstants.HAPIS,
										RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST);
								if (temp.existsKey(RetentionConstants.LBL_ISIN_MIC_OID)) {
									tempSP.put(RetentionConstants.LBL_ISINMIC_OID, temp.getAsString(RetentionConstants.LBL_ISIN_MIC_OID));
								}
								else {
									tempSP.put(RetentionConstants.LBL_ISINMIC_OID, RetentionConstants.BLANK);
								}
								blnc = RetentionUtil.getAccountBalances(tempSP);
							}
							else if ((!isin.equals(RetentionConstants.BLANK) && mic.equals(RetentionConstants.BLANK))
									|| (isin.equals(RetentionConstants.BLANK) && !mic.equals(RetentionConstants.BLANK))) {

								blnc = RetentionUtil.getAllAccountBalances(tempSP);
							}
							else
								blnc = RetentionUtil.getAccountBalances(tempSP);

							tempSP.clear();

							blsze = blnc.getSize(RetentionConstants.LBL_BALANCE);
							if (blsze > 0) {
								int pnt = 0;
								for (int i = 0; i < blsze; i++) {
									if (!blnc.getAsString(RetentionConstants.LBL_BALANCE, i, RetentionConstants.LBL_BALANCE).equals("0")) {
										tempSP.put(RetentionConstants.LBL_ISIN_MIC_OID,
												blnc.getAsString(RetentionConstants.LBL_BALANCE, i, RetentionConstants.LBL_ISIN_MIC_OID));
										tempSP.put(RetentionConstants.LBL_ADD_DEF_OID,
												blnc.getAsString(RetentionConstants.LBL_BALANCE, i, RetentionConstants.LBL_ADD_DEF_CODE_OID));
										if ((inBag.get(RetentionConstants.LBL_ADD_DEF_CODE).toString().equals(RetentionConstants.BLANK)
												|| RetentionUtil.getDefinedAddDef(tempSP).getAsString(RetentionConstants.LBL_ADD_DEF_CODE)
														.equals(inBag.get(RetentionConstants.LBL_ADD_DEF_CODE).toString()))
												&&
												(inBag.get(RetentionConstants.LBL_MIC_ID).toString().equals(RetentionConstants.BLANK)
														|| RetentionUtil.getDefinedIsinMic(tempSP).getAsString(RetentionConstants.LBL_MIC)
																.equals(inBag.get(RetentionConstants.LBL_MIC_ID).toString()))
												&&
												(inBag.get(RetentionConstants.LBL_ISIN_ID).toString().equals(RetentionConstants.BLANK)
														|| RetentionUtil.getDefinedIsinMic(tempSP).getAsString(RetentionConstants.LBL_ISIN)
																.equals(inBag.get(RetentionConstants.LBL_ISIN_ID).toString()))) {
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_ISIN,
													RetentionUtil.getDefinedIsinMic(tempSP).getAsString(RetentionConstants.LBL_ISIN));
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_MIC,
													RetentionUtil.getDefinedIsinMic(tempSP).getAsString(RetentionConstants.LBL_MIC));
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, "UYE_HESAP",
													inBag.get(RetentionConstants.LBL_ACC_NO).toString());
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_ADD_DEF,
													RetentionUtil.getDefinedAddDef(tempSP).getAsString(RetentionConstants.LBL_ADD_DEF_CODE));
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_ACCOUNT,
													blnc.getAsString(RetentionConstants.LBL_BALANCE, i, RetentionConstants.LBL_BALANCE));

											SP accountSP = RetentionUtil.getAccountByOid(accOid);
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_ACC_TYPE,
													(accountSP.existsKey(RetentionConstants.LBL_ACC_JOINT)
															&& accountSP.getAsString(RetentionConstants.LBL_ACC_JOINT).equals("I")
																	? "Tekil"
																	: (accountSP.existsKey(RetentionConstants.LBL_ACC_JOINT)
																			&& accountSP.getAsString(RetentionConstants.LBL_ACC_JOINT).equals("J")
																					? "Müşterek" : RetentionConstants.BLANK)));
											SP investorSP = RetentionUtil.getInvestorFromMemAccOid(
													accountSP.getAsString(RetentionConstants.LBL_ACC_NO),
													accountSP.getAsString(RetentionConstants.LBL_MEMBER_ID));
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_NAME,
													investorSP.getAsString(RetentionConstants.LBL_LIST, 0, RetentionConstants.LBL_FIRST_NAME));
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_SURNAME,
													investorSP.getAsString(RetentionConstants.LBL_LIST, 0, RetentionConstants.LBL_LAST_NAME));
											outBag.put(RetentionConstants.LBL_OTABLE, pnt, RetentionConstants.LBL_TITLE,
													investorSP.getAsString(RetentionConstants.LBL_LIST, 0, RetentionConstants.LBL_TITLE));
											pnt++;
										}
									}
								}
							}
						}
						else {
							throw new CSException(0, RetentionConstants.ERR_SUB_ACC);
						}
					}
					else {
						throw new CSException(0, RetentionConstants.ERR_ACC);
					}
				}
				else {
					throw new CSException(0, RetentionConstants.ERR_SEC_CODE);
				}
			}
			if (!outBag.existsBagKey(RetentionConstants.LBL_OTABLE)) {
				outBag.put(RetentionConstants.LBL_OTABLE, 0, RetentionConstants.LBL_CHECK, RetentionConstants.BLANK);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Hapis giriş bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Hapis giriş bilgilerini içeren CSBag tipindeki paket.
	 * @return outBag Sisteme kaydedilecek olan kaydın kaydedilme bilgilerini içeren CSBag tipindeki paket.
	 * @see tr.com.mkk.ksp.retention.HP10#processOrder_NEW_HP(SP) Hapis giriş bilgilerini sisteme kaydeden metot(servis ismi : HP_SAVE)
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HP10_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(RetentionConstants.LBL_OTABLE);

		CSBag outBag = new CSBag();
		String retRefNums = RetentionConstants.BLANK;

		try {
			SP spout = createMessage(inBag, RetentionConstants.VAL_TYPE, RetentionConstants.PURPOSE_NEW_RETENTION_REQUEST);

			int orderIndex = 1;
			int p = 0;

			SP orderResult = new SP();
			SP spin;
			SP spGv;

			for (int i = 0; i < typeCount; i++) {
				spin = new SP();
				spin.putAll(spout);

				spin.put(RetentionConstants.LBL_CHECK, inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString());
				spin.put(RetentionConstants.LBL_ORDER_INDEX, orderIndex);
				spin.put(RetentionConstants.LBL_ORDER_NO, String.valueOf(i + 1));
				spin.put(RetentionConstants.LBL_INV_ACCNO, inBag.get(RetentionConstants.LBL_INV_ACCNO).toString());
				spin.put(RetentionConstants.LBL_INV_SUB_ACCNO, inBag.get(RetentionConstants.LBL_INV_SUB_ACCNO).toString());
				spin.put(RetentionConstants.LBL_MIC, inBag.get(RetentionConstants.LBL_OTABLE, i, 1).toString());
				spin.put(RetentionConstants.LBL_ISIN, inBag.get(RetentionConstants.LBL_OTABLE, i, 2).toString());
				spin.put(RetentionConstants.LBL_ADD_DEF, inBag.get(RetentionConstants.LBL_OTABLE, i, 3).toString());
				spin.put(RetentionConstants.LBL_BALANCE, inBag.get(RetentionConstants.LBL_OTABLE, i, 4).toString());
				spin.put(RetentionConstants.LBL_ACC_TYPE, inBag.get(RetentionConstants.LBL_OTABLE, i, 5).toString());
				spin.put(RetentionConstants.LBL_NAME, inBag.get(RetentionConstants.LBL_OTABLE, i, 6).toString());
				spin.put(RetentionConstants.LBL_SURNAME, inBag.get(RetentionConstants.LBL_OTABLE, i, 7).toString());
				spin.put(RetentionConstants.LBL_TITLE, inBag.get(RetentionConstants.LBL_OTABLE, i, 8).toString());
				spin.put(RetentionConstants.LBL_RET_AMOUNT, inBag.get(RetentionConstants.LBL_OTABLE, i, 9).toString());
				spin.put(RetentionConstants.LBL_DESC, inBag.get(RetentionConstants.LBL_OTABLE, i, 10).toString());
				spin.put(RetentionConstants.LBL_SENDER, CSSession.getSession().getSessionParameter(RetentionConstants.LBL_CORE_USERNAME).toString());

				if (inBag.get(RetentionConstants.LBL_OTABLE, i, 0).toString().equals(RetentionConstants.VAL_CHECK_TRUE)) {
					spin.put(RetentionConstants.LBL_ORDER_INDEX, orderIndex);
					spin.setServiceName(MksServiceEnum.HP_SAVE);
					spGv = ServiceExecuter.execute(spin);

					retRefNums = (retRefNums.equals(RetentionConstants.BLANK)
							? (orderIndex + ".seçeneğin referans numarası : " + spGv.getAsString(RetentionConstants.LBL_RETREFNO))
							: (retRefNums + " , " + orderIndex + ".seçeneğin referans numarası : "
									+ spGv.getAsString(RetentionConstants.LBL_RETREFNO)));
					orderResult.put(RetentionConstants.LBL_RETREFNO, retRefNums);
					orderResult.put(RetentionConstants.LBL_LIST, orderIndex, RetentionConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
					orderResult.put(RetentionConstants.LBL_LIST, orderIndex, RetentionConstants.LBL_MESSAGE_ID,
							spout.getAsString(RetentionConstants.LBL_MESSAGE_ID));
					orderResult.put(RetentionConstants.LBL_LIST, orderIndex, RetentionConstants.LBL_ORDER_NO, orderIndex);

					orderIndex++;
				}
			}
			if (orderIndex == 1 || p + 1 == orderIndex) {
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçmediniz.");
			}
			outBag.put(RetentionConstants.LBL_RETREFNO,
					((orderResult.existsKey(RetentionConstants.LBL_RETREFNO)) ? orderResult.getAsString(RetentionConstants.LBL_RETREFNO) : RetentionConstants.BLANK));
			createScreenMessage(outBag, " Mesajınız " + spout.getAsString(RetentionConstants.LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}