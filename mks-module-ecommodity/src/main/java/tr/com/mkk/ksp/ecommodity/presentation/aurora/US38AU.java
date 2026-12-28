package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSCaller;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationForm;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationStateLog;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

public class US38AU extends AuroraScreenUI implements USConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US38_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spMessage;
		try {
			SP spin = new SP();
			StringBuilder errMsg = new StringBuilder("");
			String processType = inBag.get(PROCESS_TYPE).toString();
			String opStat = inBag.get(OP_STAT).toString();
			String purpose = "";
			MksServiceEnum serviceName = null;

			switch (processType) {
			case PROCESS_FIRST_ACCEPT:
				purpose = PURPOSE_ELUS_US38_FIRST_ACCEPT_LD;
				serviceName = MksServiceEnum.ELUS_US38_FIRST_ACCEPT;
				break;
			case PROCESS_FIRST_REFUSE:
				purpose = PURPOSE_ELUS_US38_FIRST_REFUSE_LD;
				serviceName = MksServiceEnum.ELUS_US38_FIRST_REFUSE;
				break;

			case PROCESS_ACCEPT:
				if (StringUtils.equals(USConstants.KABUL_GIRIS, opStat)) {
					purpose = PURPOSE_ELUS_US40_ACCEPT_LD;
					serviceName = MksServiceEnum.ELUS_US40_ACCEPT;
				}
				else if (StringUtils.equals(USConstants.ILK_RED, opStat)) {
					purpose = PURPOSE_ELUS_US40_REFUSE_LD;
					serviceName = MksServiceEnum.ELUS_US40_ACCEPT;
				}
				break;
			case PROCESS_CANCEL:
				purpose = PURPOSE_ELUS_US40_CANCEL_LD;
				serviceName = MksServiceEnum.ELUS_US40_CANCEL;
				break;
			default:
				break;
			}

			spMessage = createMessage(inBag, KSPConstants.ELUS, purpose);
			spin.setServiceName(serviceName);
			spin.putAll(spMessage);
			boolean islemVarmi = false;
			SP returnSP = new SP();
			int selectedRecordCount = 0;
			SPUtil.copyCSBagIntoSP(inBag, spin);
			String refNo;
			if (StringUtils.equals(USConstants.KABUL_GIRIS, inBag.get(OP_STAT).toString()) && StringUtils.equals(PROCESS_ACCEPT, processType)) {
				// First check multiselection
				for (int i = 0; i < inBag.getSize(TABLE); ++i) {
					refNo = inBag.get(TABLE, i, REF_NO).toString();
					if (inBag.get(TABLE, i, SELECTED).toBoolean() && StringUtils.isNotBlank(refNo) && ++selectedRecordCount > 1)
						ExceptionHandler.throwCSException("Onay işlemi için lütfen 1 kayıt işaretleyiniz!");
				}

				for (int i = 0; i < inBag.getSize(TABLE); ++i) {
					if (inBag.get(TABLE, i, SELECTED).toBoolean()) {
						refNo = inBag.get(TABLE, i, REF_NO).toString();
						if (!StringUtils.isEmpty(refNo)) {
							spin.put(REF_NO, refNo);
							spin.put(LD_MBR_ID, inBag.get(TABLE, i, LD_MBR_ID).toString());
							spin.put(AK_MBR_ID, inBag.get(TABLE, i, AK_MBR_ID).toString());
							spin.put(ACC_NO, inBag.get(TABLE, i, ACC_NO).toString());
							spin.put(ISIN, inBag.get(TABLE, i, ISIN).toString());
							spin.put(BRANCH_CODE, inBag.get(TABLE, i, BRANCH_CODE).toString());
							spin.put(OP_STAT, inBag.get(TABLE, i, OP_STAT).toString());
							spin.put(AMOUNT, inBag.get(TABLE, i, AMOUNT).toString());
							spin.put(DELIVERED_AMOUNT, inBag.get(TABLE, i, DELIVERED_AMOUNT).toString());
							spin.put(OP_START_MBR_ID, inBag.get(TABLE, i, STARTER_MBR).toString());

							returnSP = ServiceExecuter.execute(spin);
							returnSP.put(ELUS_REF_NO, inBag.get(TABLE, i, REF_NO).toString());
							islemVarmi = true;
						}
					}
				}

				if (islemVarmi)
					outBag = CSCaller.call(AuroraServiceEnum.RPT_ELUS_CREATE_CANCEL_FORM.name(), SPUtil.copySPIntoCSBag(returnSP));
			}
			else {
				for (int i = 0; i < inBag.getSize(TABLE); ++i) {
					if (inBag.get(TABLE, i, SELECTED).toBoolean()) {
						refNo = inBag.get(TABLE, i, REF_NO).toString();
						if (!StringUtils.isEmpty(refNo)) {
							islemVarmi = true;
							spin.put(REF_NO, refNo);
							spin.put(LD_MBR_ID, inBag.get(TABLE, i, LD_MBR_ID).toString());
							spin.put(AK_MBR_ID, inBag.get(TABLE, i, AK_MBR_ID).toString());
							spin.put(ACC_NO, inBag.get(TABLE, i, ACC_NO).toString());
							spin.put(ISIN, inBag.get(TABLE, i, ISIN).toString());
							spin.put(BRANCH_CODE, inBag.get(TABLE, i, BRANCH_CODE).toString());
							spin.put(OP_STAT, inBag.get(TABLE, i, OP_STAT).toString());
							spin.put(AMOUNT, inBag.get(TABLE, i, AMOUNT).toString());
							spin.put(DELIVERED_AMOUNT, inBag.get(TABLE, i, DELIVERED_AMOUNT).toString());
							spin.put(OP_START_MBR_ID, inBag.get(TABLE, i, STARTER_MBR).toString());

							errMsg.append(USUtil.exeuteServiceInNewTxWithoutException(spin, i));
						}
					}
				}
			}

			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			
			if (!StringUtils.isEmpty(errMsg.toString()))
				ExceptionHandler.throwCSException(errMsg.toString());

			createScreenMessage(outBag, "İşlem başarılı bir şekilde gerçekleşmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US38_GET_DEPO_ISIN_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_US38_GET_DEPO_ISIN_DETAIL)
	public static CSBag getDepoIsinDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String refNo = inBag.get(REF_NO).toString();

			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();

			strBuffer.append("select opt from ECOpTransaction opt ");
			strBuffer.append("where opt.ecOperationEntry.reference =:refNo and opt.ecOperationEntry.opType = 'C' ");

			@SuppressWarnings("unchecked")
			Query<ECOpTransaction> query = session.createQuery(strBuffer.toString());
			query.setParameter("refNo", refNo);

			List<?> list = query.list();
			ECOpTransaction opt = null;
			SP addDefCodeSP = new SP();
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			for (int i = 0; i < list.size(); i++) {
				opt = (ECOpTransaction) list.get(i);
				outBag.put(TABLE, i, ISIN, USUtil.getIsinFromIsinMicOid(opt.getIsinMicOid()).getAsString(ISIN));
				outBag.put(TABLE, i, AMOUNT, opt.getAmount().toString());
				if (opt.getEcOperationEntry().getCustodyType().equals(USConstants.AYNEN)) {
					addDefCodeSP.put(ADD_DEF_OID, opt.getAddDefCodeOid());
					outBag.put(TABLE, i, AYNEN_ELUS_REF,
					        ServiceExecuter.execute(addDefCodeSP).getAsString(ADD_DEF_DESC));
				}
				else
					outBag.put(TABLE, i, AYNEN_ELUS_REF, "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * create form AURORA Servis : RPT_ELUS_CREATE_CANCEL_FORM
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.RPT_ELUS_CREATE_CANCEL_FORM)
	public static CSBag createElusCancelForm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			boolean fromOI = inBag.existsBagKey(FROM_ONLINE_INTEGRATION);

			SP dataSP = new SP();
			dataSP.put(CORE_DATA, 0, FORM_TITLE, ELUS_IPTAL_FORM_TITLE);
			dataSP.put(CORE_DATA, 0, LD_MBR_ID_TITLE, inBag.get(LD_MBR_ID_TITLE).toString());
			dataSP.put(CORE_DATA, 0, BRANCH_CODE_NAME, inBag.get(BRANCH_CODE_NAME).toString());
			dataSP.put(CORE_DATA, 0, BRANCH_ADDRESS, inBag.get(BRANCH_ADDRESS).toString());
			dataSP.put(CORE_DATA, 0, AK_MBR_ID_TITLE, inBag.get(AK_MBR_ID_TITLE).toString());
			dataSP.put(CORE_DATA, 0, ACC_NO, inBag.get(ACC_NO).toString());
			dataSP.put(CORE_DATA, 0, MERNIS_TAXNO, inBag.get(MERNIS_TAXNO).toString());
			dataSP.put(CORE_DATA, 0, NAME_TITLE, inBag.get(NAME_TITLE).toString());
			dataSP.put(CORE_DATA, 0, ADDRESS, inBag.get(ADDRESS).toString());
			dataSP.put(CORE_DATA, 0, TEL, inBag.get(TEL).toString());
			dataSP.put(CORE_DATA, 0, EMAIL, inBag.get(EMAIL).toString());
			dataSP.put(CORE_DATA, 0, ISIN_DEF, inBag.get(ISIN_DEF).toString());
			dataSP.put(CORE_DATA, 0, COMM_TYPE_GROUP, inBag.get(COMM_TYPE_GROUP).toString());
			dataSP.put(CORE_DATA, 0, COMM_SUBGROUP_CLASS, inBag.get(COMM_SUBGROUP_CLASS).toString());
			dataSP.put(CORE_DATA, 0, LAST_DEPOSIT_DATE, inBag.get(LAST_DEPOSIT_DATE).toString());
			dataSP.put(CORE_DATA, 0, ELUS_REF_NO, inBag.get(ELUS_REF_NO).toString());
			dataSP.put(CORE_DATA, 0, CUSTODY_TYPE, inBag.get(CUSTODY_TYPE).toString());
			dataSP.put(CORE_DATA, 0, AMOUNT, inBag.get(AMOUNT).toString());
			dataSP.put(CORE_DATA, 0, OP_DATE, fromOI ? inBag.get(OP_DATE).toString() : MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get(OP_DATE).toString())));
			dataSP.put(CORE_DATA, 0, ACCEPT_DATE, fromOI ? SPUtil.getCSBagValueAsStringNotFound(inBag, ACCEPT_DATE)
					: MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil
							.parseMKKDateFormattedString(SPUtil.getCSBagValueAsStringNotFound(inBag, ACCEPT_DATE))));
			dataSP.put(CORE_DATA, 0, ENTRY_USERCODE, inBag.get(ENTRY_USERCODE).toString());
			dataSP.put(CORE_DATA, 0, APP_USERCODE, inBag.get(APP_USERCODE).toString());
			dataSP.put(CORE_DATA, 0, COMM_UNIT, inBag.get(COMM_UNIT).toString());
			dataSP.put(CORE_DATA, 0, MIKTAR, inBag.get(MIKTAR).toString());
			dataSP.put(CORE_DATA, 0, GUN, inBag.get(GUN).toString());

			ECOperationForm eForm = new ECOperationForm();
			eForm.setFormParameters(HibernateUtil.stringToClob(dataSP.convertSPToXml()));
			eForm.setEcOpEntryOid(inBag.get(OID).toString());
			session.save(eForm);
			session.flush();

			outBag.put(OID, eForm.getObjid());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekran üzerinde elus formu oluşturan servis AURORA Servis : MKK_ELUS_CREATE_SCREEN_CANCEL_FORM
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_CREATE_SCREEN_CANCEL_FORM)
	public static CSBag createScreenCancelForm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator<?> itLog = null;

		try {
			session = HibernateUtil.getSession();

			CSBag csMsgBag = new CSBag();
			inBag.copyTo(csMsgBag);
			csMsgBag.put(KSPConstants.MESSAGE_PARAM_SENDER_USER, KSPConstants.MKK_BATCH_USER);
			csMsgBag.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			createMessage(csMsgBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_FORM_MESSAGE, KSPConstants.MKK_CODE);

			ECOperationEntry opEntry = session.get(ECOperationEntry.class, inBag.get(OID).toString());
			itLog = opEntry.getEcOperationStateLog().iterator();
			String entryUser = "";
			String entryDate = "";
			String appUser = "";
			String acceptDate = null;
			while (itLog.hasNext()) {
				ECOperationStateLog eLog = (ECOperationStateLog) itLog.next();
				if (eLog.getNewOpStat().equals(USConstants.KABUL_GIRIS)) {
					entryUser = USUtil.getElusUserCodeInfo(eLog.getMessage().getObjid());
					entryDate = eLog.getMessage().getReceivedDate();
				}
				else if (eLog.getNewOpStat().equals(USConstants.KABUL_ONAY)) {
					appUser = USUtil.getElusUserCodeInfo(eLog.getMessage().getObjid());
					acceptDate = eLog.getMessage().getReceivedDate();
				}
			}
			String akMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", "", opEntry.getCsdAccIdOid()).getAsString(MBR_ID);
			SP ldMbrSP = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getOpStartMbrIdOid(), "");
			SP akMbrSP = USUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
			String akMbrIdTitle = akMbrSP.getAsString(MBR_TITLE);
			String ldMbrId = ldMbrSP.getAsString(MBR_ID);
			String ldMbrIdTitle = ldMbrSP.getAsString(MBR_TITLE);
			String accNo = USUtil.getAccount(opEntry.getCsdAccIdOid())
			        .getAsString(ACC_NO);
			String isin = opEntry.getIsinMic().getIsin().getIsin();

			SP invSP = USUtil.getElusInvestorInfo(new SP()
			        .put(MERNIS_TAXNO, opEntry.getDepositMernisTaxNo())
			        .put(MEMBER_ID, akMbrId)
			        .put(ACC_NO, accNo));

			ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
			        USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL).getAsString(LIST, 0, OBJID));
			SP isinDetailSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);
			SecAdditionalDef secAddDef = session.get(SecAdditionalDef.class, opTransaction.getAddDefCodeOid());

			outBag.put(CORE_DATA, 0, FORM_TITLE, ELUS_IPTAL_FORM_TITLE);
			outBag.put(CORE_DATA, 0, LD_MBR_ID_TITLE, ldMbrId + " - " + ldMbrIdTitle);
			outBag.put(CORE_DATA, 0, BRANCH_CODE_NAME, opEntry.getEcBranch().getBranchCode() + " - " + opEntry.getEcBranch().getBranchName());
			outBag.put(CORE_DATA, 0, BRANCH_ADDRESS, opEntry.getEcBranch().getBranchAddress());
			outBag.put(CORE_DATA, 0, AK_MBR_ID_TITLE, akMbrId + " - " + akMbrIdTitle);
			outBag.put(CORE_DATA, 0, ACC_NO, accNo);
			outBag.put(CORE_DATA, 0, MERNIS_TAXNO, opEntry.getDepositMernisTaxNo());
			outBag.put(CORE_DATA, 0, NAME_TITLE, invSP.existsKey(AD_SOYAD_UNVAN) ? invSP.getAsString(AD_SOYAD_UNVAN) : "");
			outBag.put(CORE_DATA, 0, ADDRESS, invSP.existsKey(ADDRESS) ? invSP.getAsString(ADDRESS) : "");
			outBag.put(CORE_DATA, 0, TEL, invSP.existsKey(TEL) ? invSP.getAsString(TEL) : "");
			outBag.put(CORE_DATA, 0, EMAIL, invSP.existsKey(EMAIL) ? invSP.getAsString(EMAIL) : "");
			outBag.put(CORE_DATA, 0, ISIN_DEF, isin + " - " + opEntry.getIsinMic().getIsin().getIsinDesc());
			outBag.put(CORE_DATA, 0, COMM_TYPE_GROUP, isinDetailSP.getAsString(COMM_TYPE) + " - " + isinDetailSP.getAsString(COMM_GROUP));
			outBag.put(CORE_DATA, 0, COMM_SUBGROUP_CLASS, isinDetailSP.getAsString(COMM_SUBGROUP) + " - " + isinDetailSP.getAsString(COMM_CLASS));
			outBag.put(CORE_DATA, 0, LAST_DEPOSIT_DATE, new MKKDateTime(isinDetailSP.getAsString(LAST_DEPOSIT_DATE)).toDateString("/").substring(3));
			outBag.put(CORE_DATA, 0, CUSTODY_TYPE, opEntry.getCustodyType());
			outBag.put(CORE_DATA, 0, AMOUNT, inBag.existsBagKey(AMOUNT) ? inBag.get(AMOUNT).toString() : opEntry.getDeliveredAmount().toString());
			outBag.put(CORE_DATA, 0, OP_DATE, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(entryDate)));
			outBag.put(CORE_DATA, 0, ACCEPT_DATE, MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(acceptDate)));
			outBag.put(CORE_DATA, 0, REF_NO, null != opEntry.getReference() ? opEntry.getReference() : "");
			outBag.put(CORE_DATA, 0, ENTRY_USERCODE, entryUser);
			outBag.put(CORE_DATA, 0, APP_USERCODE, appUser);
			outBag.put(CORE_DATA, 0, COMM_UNIT, isinDetailSP.getAsString(COMM_UNIT));
			outBag.put(CORE_DATA, 0, ELUS_REF_NO, opEntry.getCustodyType().equals(USConstants.AYNEN) ? secAddDef.getAddDefDesc() : "");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_GET_ELUS_FORM
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ELUS_FORM)
	public static CSBag getElusForm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			CSBag csMsgBag = new CSBag();
			inBag.copyTo(csMsgBag);
			csMsgBag.put(KSPConstants.MESSAGE_PARAM_SENDER_USER, KSPConstants.MKK_BATCH_USER);
			csMsgBag.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			createMessage(csMsgBag, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_FORM_MESSAGE, KSPConstants.MKK_CODE);

			ECOperationForm eForm = session.get(ECOperationForm.class, inBag.get(OID).toString());
			String formContent = "";
			if (eForm.getFormParameters() != null) {
				SP formParameterSP = new SP().convertXmlToSP(HibernateUtil.clobToString(eForm.getFormParameters()));
				// Fit to page MIKTAR and GUN params for Cancel Form
				USUtil.fit2PageCancelFormParameters(formParameterSP);

				formContent = USUtil.getElusFormContent(USConstants.ELUS_CANCEL_FORM_REPORT_FILE_NAME, formParameterSP);
			}
			else if (eForm.getFormData() != null) {
				formContent = Base64Util.getBase64Encoder(eForm.getFormData().getBytes(1, ((Long) eForm.getFormData().length()).intValue()));
			}

			outBag.put(CONTENT, formContent);
			outBag.put(FILE_NAME, "FORM.pdf");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}