package tr.com.mkk.ksp.ecommodity.oi;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AD_SOYAD_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ANALIZ_TBL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_NEW_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPORT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_INVESTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS_TAXNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTFIX_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTFIX_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREFIX_A;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREFIX_A_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREFIX_A_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECAnalysisResult;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationStateLog;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Ecommodity)
public class US20WS {

	/**
	 * <b>Servis adi: </b>OI_ELUS_NEW_EXPORT <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile ihraç girişi için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX, <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_NEW_EXPORT)
	public SP newExport(SP spIn) throws KSPException {
		SP returnSP = new SP();
		try {
			if (USConstants.AYNEN.equals(spIn.getAsString(PARAM_KEY_CUSTODY_TYPE))) {
				SP spIsinDetail = USUtil.getElusIsinDetail(spIn.getAsString(PARAM_KEY_ISIN), spIn.getAsString(PARAM_KEY_MIC));
				SP analyzeNames = USUtil.getElusAnalysisNames(spIsinDetail.getAsStringNotFound(PARAM_KEY_COMM_TYPE_OID));
				String aName = "";
				for (int i = 0; i < spIn.getSize(PARAM_KEY_ANALIZ_TBL); i++) {
					aName = spIn.getAsString(PARAM_KEY_ANALIZ_TBL, i, PARAM_KEY_PREFIX_A_NAME).trim();
					boolean analyzeNotFound = true;
					for (int j = 0; j < analyzeNames.getSize(PARAM_KEY_LIST); j++) {
						if (aName.equals(analyzeNames.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_PREFIX_A_NAME))) {
							analyzeNotFound = false;
							spIn.put(PARAM_KEY_ANALIZ_TBL, i, PARAM_KEY_PREFIX_A_OID, analyzeNames.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_PREFIX_A_OID));
							break;
						}
					}
					if (analyzeNotFound)
						throw new KSPException(ErrorConstants.US44_errorCode, "");
				}
			}

			if (new BigDecimal(spIn.getAsString(PARAM_KEY_AMOUNT)).compareTo(USUtil.getElusIhracAmount(spIn.getAsString(PARAM_KEY_ISIN))) > 0)
				throw new KSPException(ErrorConstants.US002_errorCode, "İhraç edilebilecek miktardan fazla giriş yapılmıştır.");

			spIn.setServiceName(MksServiceEnum.ELUS_NEW_EXPORT);
			SP elusSPOut = ServiceExecuter.execute(spIn);

			// APP_FLAG = Y ise kayıt GR durumunda kalacak ve US22 onay işlemi ekrandan yapılacaktır
			boolean dontApprove = StringUtils.equals(spIn.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_APP_FLAG), KSPConstants.EVET);

			String elusEntryOid = elusSPOut.getAsString(PARAM_KEY_ELUS_NEW_OID);
			if (!dontApprove
			        && USUtil.hasPrivilageForPurpose(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER),
			                spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
			                KSPConstants.ELUS, USConstants.PURPOSE_ELUS_CONFIRM_NEW_EXPORT)) {
				spIn.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				spIn.put(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID, USUtil.call_ACCESS_CONTROL_GET_MSG_FUNCTION(USConstants.PURPOSE_ELUS_CONFIRM_NEW_EXPORT).getAsString("MSG_FUNC_OID"));
				spIn.put(KSPConstants.MESSAGE_PARAM_PURPOSE, USConstants.PURPOSE_ELUS_CONFIRM_NEW_EXPORT);
				spIn.put(PARAM_KEY_OID, elusEntryOid);
				spIn.setServiceName(MksServiceEnum.ELUS_CONFIRM_NEW_EXPORT);
				returnSP = ServiceExecuter.execute(spIn);

				// Create Operation Form
				SP formSP = createMkkElusExportForm(elusEntryOid);

				// Create Form and store it on DB
				USUtil.createElusExportForm(formSP, elusEntryOid, true);
			} else {
				returnSP.put(PARAM_KEY_REFERENCE_NO, elusSPOut.getAsStringNotFound(PARAM_KEY_REFERENCE_NO));
			}

			return returnSP;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return returnSP;
	}

	@SuppressWarnings("unchecked")
	private static SP createMkkElusExportForm(String entryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			CSBag messageBag = new CSBag();
			messageBag.put(KSPConstants.MESSAGE_PARAM_SENDER_USER, KSPConstants.MKK_BATCH_USER);
			messageBag.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			USUtil.accessControlProcessMessage(messageBag, USConstants.PURPOSE_ELUS_FORM_MESSAGE, true, KSPConstants.MKK_CODE, KSPConstants.ELUS);

			ECOperationEntry opEntry = session.get(ECOperationEntry.class, entryOid);

			Query<ECOperationStateLog> stateLogQuery = session.createQuery("select opStateLog from ECOperationStateLog opStateLog where opStateLog.ecOperationEntry.objid = :objid ");
			stateLogQuery.setParameter(QUERY_PARAM_OBJID, opEntry.getObjid());

			List<ECOperationStateLog> stateLogList = stateLogQuery.list();

			String entryUser = "";
			String appUser = "";
			for (ECOperationStateLog stateLog : stateLogList) {
				if (stateLog.getNewOpStat().equals(USConstants.GIRIS))
					entryUser = USUtil.getElusUserCodeInfo(stateLog.getMessage().getObjid());
				else if (stateLog.getNewOpStat().equals(USConstants.ONAY))
					appUser = USUtil.getElusUserCodeInfo(stateLog.getMessage().getObjid());

				HibernateUtil.evict(stateLog);
			}

			SP formDataSP = new SP();
			formDataSP.put(PARAM_KEY_ENTRY_USERCODE, entryUser);
			formDataSP.put(PARAM_KEY_APP_USERCODE, appUser);

			String akMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", "", opEntry.getCsdAccIdOid()).getAsString(PARAM_KEY_MBR_ID);
			SP ldMbrSP = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getOpStartMbrIdOid(), "");
			SP akMbrSP = USUtil.call_ACCOUNT_GET_MEMBER(akMbrId, "", "");
			String ldMbrId = ldMbrSP.getAsString(PARAM_KEY_MBR_ID);
			String ldMbrIdTitle = ldMbrSP.getAsString(PARAM_KEY_MBR_TITLE);
			String akMbrIdTitle = akMbrSP.getAsString(PARAM_KEY_MBR_TITLE);
			String accNo = USUtil.getAccount(opEntry.getCsdAccIdOid()).getAsString(PARAM_KEY_ACC_NO);
			String isin = opEntry.getIsinMic().getIsin().getIsin();

			formDataSP.put(PARAM_KEY_LD_MBR_ID_TITLE, ldMbrId + " - " + ldMbrIdTitle);
			formDataSP.put(PARAM_KEY_AK_MBR_ID_TITLE, akMbrId + " - " + akMbrIdTitle);
			formDataSP.put(PARAM_KEY_ACC_NO, accNo);
			formDataSP.put(PARAM_KEY_ISIN_DEF, isin + " - " + opEntry.getIsinMic().getIsin().getIsinDesc());

			// -------------------------------------------------------------------------
			// Investor bilgi kontrolü
			// -------------------------------------------------------------------------
			SP invSP = USUtil.getElusInvestorInfo(opEntry.getDepositMernisTaxNo(), akMbrId, accNo);

			if (!(invSP.existsKey(PARAM_KEY_HAS_INVESTOR) && invSP.get(PARAM_KEY_HAS_INVESTOR).toBoolean()))
				throw new KSPException("Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");

			formDataSP.put(PARAM_KEY_MERNIS_TAXNO, opEntry.getDepositMernisTaxNo());
			formDataSP.put(PARAM_KEY_REFERENCE, null != opEntry.getReference() ? opEntry.getReference() : "");
			formDataSP.put(PARAM_KEY_NAME_TITLE, invSP.getAsString(PARAM_KEY_AD_SOYAD_UNVAN));
			formDataSP.put(PARAM_KEY_ADDRESS, invSP.getAsString(PARAM_KEY_ADDRESS));
			formDataSP.put(PARAM_KEY_TEL, invSP.getAsString(PARAM_KEY_TEL));
			formDataSP.put(PARAM_KEY_EMAIL, invSP.getAsString(PARAM_KEY_EMAIL));

			SP isinDetailSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);

			formDataSP.put(PARAM_KEY_COMM_TYPE_GROUP, isinDetailSP.getAsString(PARAM_KEY_COMM_TYPE) + " - " + isinDetailSP.getAsString(PARAM_KEY_COMM_GROUP));
			formDataSP.put(PARAM_KEY_COMM_SUBGROUP_CLASS, isinDetailSP.getAsString(PARAM_KEY_COMM_SUBGROUP) + " - " + isinDetailSP.getAsString(PARAM_KEY_COMM_CLASS));
			formDataSP.put(PARAM_KEY_LAST_DEPOSIT_DATE, isinDetailSP.getAsString(PARAM_KEY_LAST_DEPOSIT_DATE));
			formDataSP.put(PARAM_KEY_CUSTODY_TYPE, opEntry.getCustodyType());
			formDataSP.put(PARAM_KEY_COMM_UNIT, isinDetailSP.getAsString(PARAM_KEY_COMM_UNIT));

			ECBranch eCBranch = opEntry.getEcBranch();
			if (StringUtils.isNotEmpty(eCBranch.getAuthMbrIdOid())) {
				Member m = session.get(Member.class, eCBranch.getAuthMbrIdOid());
				formDataSP.put(PARAM_KEY_AUTH_MBR_ID, m.getMbrId() + " - " + m.getTitle());
			}
			else
				formDataSP.put(PARAM_KEY_AUTH_MBR_ID, "");

			formDataSP.put(PARAM_KEY_BRANCH_CODE_NAME, eCBranch.getBranchCode() + " - " + eCBranch.getBranchName());
			formDataSP.put(PARAM_KEY_BRANCH_ADDRESS, eCBranch.getBranchAddress());
			formDataSP.put(PARAM_KEY_ELUS_REF_NO, opEntry.getReference());
			formDataSP.put(PARAM_KEY_AMOUNT, opEntry.getAmount().toString());
			formDataSP.put(PARAM_KEY_DEPOSIT_DATE, MKKDateTimeUtil.formatAsMKKDate(opEntry.getDepositDate()));
			formDataSP.put(PARAM_KEY_EXPORT_DATE, new MKKDateTime(true).toDateString());
			formDataSP.put(PARAM_KEY_OP_DATE, new MKKDateTime(true).toDateString());

			Query<ECAnalysisResult> query = session.createQuery("select eca from ECAnalysisResult eca where eca.ecOperationEntry.objid = :objid order by eca.ecAnalysisName.analysisName asc");
			query.setParameter(QUERY_PARAM_OBJID, opEntry.getObjid());
			List<ECAnalysisResult> listAnalysis = query.list();
			int i = 1;
			for (int a = 0; a < listAnalysis.size(); a++) {
				ECAnalysisResult eAnalysisResult = listAnalysis.get(a);
				formDataSP.put(PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_NAME, eAnalysisResult.getEcAnalysisName().getAnalysisName());
				formDataSP.put(PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_RESULT, eAnalysisResult.getAnalysisResult());
				i++;
				if (i == 6)
					break;
			}

			// Return form data
			return USUtil.prepareFormData(formDataSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}