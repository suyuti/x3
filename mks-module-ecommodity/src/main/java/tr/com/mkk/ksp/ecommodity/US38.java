package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME_SURNAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STARTER_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELIVERED_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_OR_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FALSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_API;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EC_OP_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LD_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REF_NO;

import java.math.BigDecimal;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationForm;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Ecommodity)
public class US38 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.ELUS_US38_FIRST_REFUSE)
	public SP firstRefuse(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String ldMbrId = spIn.getAsString("LD_MBR_ID");
			String refNo = spIn.getAsString("REF_NO");
			String userCode = spIn.getAsString("SENDER");
			String branchCode = spIn.getAsString("BRANCH_CODE");
			String fromApi = spIn.existsAndNotBlank(PARAM_KEY_FROM_API) ? spIn.getAsString(PARAM_KEY_FROM_API) : PARAM_KEY_FALSE;

			if (!StringUtils.equals(fromApi, PARAM_KEY_TRUE))
				USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US38_FIRST_REFUSE_LD, ldMbrId, null);

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");

			if (mbrSp.getAsString("MBR_CLASS_CODE").equals(KSPConstants.MBR_CLASS_EKK)
					&& !mbrSp.getAsString("MBR_STATUS_CODE").equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);
			
			/**
			 * İşlem yapılan kayıt locklanır.
			 */
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Kayıt başka bir kullanıcı tarafından kullanılmakta.");
			}

			/**
			 * Kaydın durumu ON olmalıdır. Hata Kodu : US32
			 */
			if (opEntry != null && !StringUtils.equals(USConstants.ONAY, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US32_errorCode, "Kaydın durumu ON olmalıdır.");

			/**
			 * Kullanıcının şube bazında mesaj fonksiyonunda yetkisi olmalıdır. Hata Kodu : US36
			 */
			USUtil.hasUserBranchAuth(userCode, branchCode);
			if (opEntry != null)
				opEntry.setOpStat(USConstants.ILK_RED);
			session.update(opEntry);
			USUtil.createOpStateLog(opEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ONAY, USConstants.ILK_RED);
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_US38_FIRST_ACCEPT)
	public SP firstAccept(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String ldMbrId = spIn.getAsString("LD_MBR_ID");
			String akMbrId = spIn.getAsString("AK_MBR_ID");
			String accNo = spIn.getAsString("ACC_NO");
			String refNo = spIn.getAsString("REF_NO");
			String isin = spIn.getAsString("ISIN");
			String userCode = spIn.getAsString("SENDER");
			String branchCode = spIn.getAsString("BRANCH_CODE");
			String userType = USUtil.getDefinedUser(userCode).getAsString("USER_TYPE");

			String fromApi=spIn.existsAndNotBlank(PARAM_KEY_FROM_API) ? spIn.getAsString(PARAM_KEY_FROM_API) : PARAM_KEY_FALSE;
			
			if (!StringUtils.equals(fromApi, PARAM_KEY_TRUE))
				USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US38_FIRST_ACCEPT_LD,ldMbrId, null);

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");

			if (mbrSp.getAsString("MBR_CLASS_CODE").equals(KSPConstants.MBR_CLASS_EKK)
					&& !mbrSp.getAsString("MBR_STATUS_CODE").equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			USUtil.hasUserBranchAuth(userCode, branchCode);

			/**
			 * Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır. Hata Kodu : US28
			 */

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);

			/**
			 * İşlem yapılan kayıt locklanır.
			 */
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Kayıt başka bir kullanıcı tarafından kullanılmakta.");
			}

			if (StringUtils.equals(opEntry.getEcBranch().getBranchOpStat(), USConstants.SUBE_ISLEM_DURUMU_IHRAC_IPTAL))
				throw new KSPException(ErrorConstants.US37_errorCode);
			
			/**
			 * Kaydın durumu ON olmalıdır. Hata Kodu : US32
			 */
			
			if (opEntry != null && !StringUtils.equals(USConstants.ONAY, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US32_errorCode, "Kaydın durumu ON olmalıdır.");

			String ldMbrOid = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString("MBR_OID");
			String ldMbrStat = USUtil.call_ACCOUNT_GET_MEMBER("", ldMbrOid, "").getAsString("MBR_STATUS_CODE");
			if (StringUtils.equals(MEMBER_STATUS_CLOSED, ldMbrStat))
				throw new KSPException(ErrorConstants.US28_errorCode, "Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır.");

			// US37 Şube işlem durumu aktif veya ihraç yapamaz olabilir, pasif olamaz !
			USUtil.checkBranchForCancel(ldMbrId, branchCode);
			
			/**
			 * Aracı kurum geçerlilik kontrolü yapılır. (OR44)
			 */
			USUtil.validateMember(userType, akMbrId, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, MICS_ELUS, SENDER);

			/**
			 * Hesap geçerlilik kontrolü yapılır. (OR46)
			 */
			String accOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, akMbrId, accNo, SENDER);

			/**
			 * ISIN Geçerlilik kontrolü yapılır. (OR40)
			 */
			String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK);

			/**
			 * Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır. Hata Kodu : US38
			 */
			SP elusIsinSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);
			if (!elusIsinSP.existsKey("ISIN_MIC_OID"))
				throw new KSPException(ErrorConstants.US38_errorCode, "Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır.");

			ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
					USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL)
							.getAsString("LIST", 0, "OBJID"));
			BigDecimal deliveredAmount = null;
			if (spIn.existsKey("FROM_OI")) {
				deliveredAmount = new BigDecimal(!StringUtils.isEmpty(spIn.getAsString("DELIVERED_AMOUNT")) ? spIn.getAsString("DELIVERED_AMOUNT") : opEntry.getAmount().toString());
			}
			else
				deliveredAmount = new BigDecimal(StringUtils.isEmpty(spIn.getAsString("DELIVERED_AMOUNT")) ? "0" : spIn.getAsString("DELIVERED_AMOUNT"));
			if (deliveredAmount.compareTo(new BigDecimal(0)) <= 0 || deliveredAmount.compareTo(opEntry.getAmount()) > 0) {
				throw new KSPException(ErrorConstants.US73_errorCode);
			}

			/**
			 * İptal adeti, üye+hesap+ISIN+aynen/mislen+Serbest alt hesaptaki bakiyeden küçük eşit olmalıdır. Hata Kodu : B065
			 */
			BigDecimal balance = USUtil.getBalanceByIsinAndCustodyType(accOid, isinMicOid, opEntry.getCustodyType(),
					KSPConstants.ELUS_BLOKE_ALT_HESABI, opEntry.getEcBranch().getBranchCode(), elusIsinSP.getAsString("COMM_TYPE_OID"),
					USUtil.getAddDefCodeFromOid(opTransaction.getAddDefCodeOid()).getAddDefCode());
			if (opEntry.getAmount().compareTo(balance) > 0)
				throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz!");
			opEntry.setDeliveredAmount(deliveredAmount);
			opEntry.setOpStat(USConstants.KABUL_GIRIS);
			session.update(opEntry);
			USUtil.createOpStateLog(opEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ONAY, USConstants.KABUL_GIRIS);

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
	
	
	
	/***
	 * ld-export-cancel apisi için özelleştirilmiş servis
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ELUS_OE_LD_APP_REF_REQUEST)
	public SP proxyService(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {
			String ldMbrId = spIn.getAsString(PARAM_KEY_LD_MBR_ID);
			String refNo = spIn.getAsString(REF_NO);
			String appOrRef = spIn.getAsString(PARAM_KEY_APP_OR_REF);
			String deliveredProductAmount = spIn.existsAndNotBlank(PARAM_KEY_DELIVERED_AMOUNT)
							? spIn.getAsString(PARAM_KEY_DELIVERED_AMOUNT)
							: null;
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			String sender = spIn.getAsString(PARAM_KEY_SENDER);
			String messageId = spIn.getAsString(PARAM_KEY_MESSAGE_ID);

			if (StringUtils.equals(appOrRef, "A") && StringUtils.isBlank(deliveredProductAmount))
				throw new KSPException(ErrorConstants.US298_errorCode,
								"appOrRef alanında ‘A’ (Onay) gönderildiğinde deliveredProductAmount gönderimi zorunludur. ");

			if (!(StringUtils.equals(appOrRef, "A") || StringUtils.equals(appOrRef, "R"))) {

				throw new KSPException(ErrorConstants.US299_errorCode,
								"appOrRef alanında Onay için A, Ret için R gönderilmelidir. ");
			}

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct ");
			queryBuilder.append("       ope.reference,  ");
			queryBuilder.append("       ope.isinMic.isin.isin, ");
			queryBuilder.append("       ope.custodyType,");
			queryBuilder.append("       ope.amount, ");
			queryBuilder.append("       ope.reason.objid, ");
			queryBuilder.append("       mem.mbrId, ");
			queryBuilder.append("       ope.ecBranch.branchCode, ");
			queryBuilder.append("       ope.opDate, ");
			queryBuilder.append("       ope.csdAccIdOid, ");
			queryBuilder.append("       aim.memberByMbrIdOid.mbrId, ");
			queryBuilder.append("       ope.opStat ,");
			queryBuilder.append("       ope.objid, ");
			queryBuilder.append("       ope.deliveredAmount ");
			queryBuilder.append("  from ECOperationEntry ope, ");
			queryBuilder.append("       Member mem, ");
			queryBuilder.append("       MbrIssueClass mic, ");
			queryBuilder.append("       AccsInMbr aim,  ");
			queryBuilder.append("       ECBranchUserAuth auth ");
			queryBuilder.append("where ope.ecBranch.mbrIdOid = mem.objid ");
			queryBuilder.append("  and ope.opStartMbrIdOid = mic.member.objid ");
			queryBuilder.append("  and ope.opType = 'C' ");
			queryBuilder.append("  and ope.csdAccIdOid = aim.account.objid ");
			queryBuilder.append("  and auth.ecBranch.objid = ope.ecBranch.objid ");
			queryBuilder.append("  and ope.opStat=:opStat ");
			queryBuilder.append("  and mem.mbrId = :ldMemberId ");
			queryBuilder.append("  and ope.reference = :refNo ");
			queryBuilder.append("order by to_number(ope.reference) ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, "ON");
			query.setParameter(QUERY_PARAM_LD_MEMBER_ID, ldMbrId);
			query.setParameter(QUERY_PARAM_REF_NO, refNo);
			SP accSP;
			String accOid = null;
			String nameSurnameTitle;
			Object[] row = null;
			List<Object[]> list = query.list();
			if (!list.isEmpty()) {
				row = list.get(0);
				accOid = row[8].toString();
				accSP = USUtil.getAccount(accOid);
				nameSurnameTitle = USUtil.getInvestorNameSurnameTitle(accOid);
				spIn.put(PARAM_KEY_REF_NO, Tools.defaultEmptyIfNull(row[0]));
				spIn.put(PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(row[1]));
				spIn.put(PARAM_KEY_CUSTODY_TYPE, Tools.defaultEmptyIfNull(row[2]));
				spIn.put(PARAM_KEY_AMOUNT, Tools.defaultEmptyIfNull(row[3]));
				spIn.put(PARAM_KEY_REASON, Tools.defaultEmptyIfNull(row[4]));
				spIn.put(PARAM_KEY_LD_MBR_ID, Tools.defaultEmptyIfNull(row[5]));
				spIn.put(PARAM_KEY_BRANCH_CODE, Tools.defaultEmptyIfNull(row[6]));
				spIn.put(PARAM_KEY_ENTRY_DATE, Tools.defaultEmptyIfNull(row[7]));
				spIn.put(PARAM_KEY_ACC_OID, accOid);
				spIn.put(PARAM_KEY_ACC_NO, accSP.getAsStringNotFound(PARAM_KEY_ACC_NO));
				spIn.put(PARAM_KEY_AK_MBR_ID, accSP.getAsStringNotFound(PARAM_KEY_MEMBER_ID));
				spIn.put(PARAM_KEY_NAME_SURNAME_TITLE, nameSurnameTitle);
				spIn.put(PARAM_KEY_STARTER_MBR, Tools.defaultEmptyIfNull(row[9]));
				spIn.put(PARAM_KEY_OP_STAT, Tools.defaultEmptyIfNull(row[10]));
				spIn.put(PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(row[11]));
				spIn.put(PARAM_KEY_DELIVERED_AMOUNT, Tools.defaultEmptyIfNull(row[12]));

				if (StringUtils.equals(appOrRef, "A")) {
					spIn.put(PARAM_KEY_DELIVERED_AMOUNT, deliveredProductAmount);

					SP firstAcceptSpIn = new SP(spIn);
					firstAcceptSpIn.setServiceName(MksServiceEnum.ELUS_US38_FIRST_ACCEPT);
					ServiceExecuter.execute(firstAcceptSpIn);

					firstAcceptSpIn.setServiceName(MksServiceEnum.ELUS_US40_ACCEPT);
					firstAcceptSpIn.put(PARAM_KEY_OP_STAT, "KG");
					SP acceptSpOut = ServiceExecuter.execute(firstAcceptSpIn);

					acceptSpOut.put(MESSAGE_PARAM_SENDER_USER, sender);
					acceptSpOut.put(MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
					acceptSpOut.put(PARAM_KEY_MESSAGE_ID, messageId);
					acceptSpOut.put(ELUS_REF_NO, firstAcceptSpIn.getAsString(PARAM_KEY_REF_NO));

					USUtil.createECOperationForm(acceptSpOut);

				} else {

					SP firstRefuseSpIn = new SP(spIn);
					firstRefuseSpIn.setServiceName(MksServiceEnum.ELUS_US38_FIRST_REFUSE);
					ServiceExecuter.execute(firstRefuseSpIn);

					firstRefuseSpIn.setServiceName(MksServiceEnum.ELUS_US40_ACCEPT);
					firstRefuseSpIn.put(PARAM_KEY_OP_STAT, "IR");
					ServiceExecuter.execute(firstRefuseSpIn);

				}
			} else {
				throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
			}
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	

	@MksService(serviceName = MksServiceEnum.ELUS_US38_LD_CANCEL_FORM)
	public SP getElusForm(SP spIn) throws KSPException {

		String reference = spIn.getAsStringNotFound(PARAM_KEY_ELUS_REFERENCE);
		String mbrId = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);

		Session session ;
		SP spOut = new SP();
		try {

			List<Member> member = USUtil.getByField(
							Member.class,
							Collections.singletonMap(PARAM_KEY_MBR_ID, mbrId));
			
			Map<String, Object> map = new HashMap<>();
			map.put(PARAM_KEY_REFERENCE, reference);
			map.put(KSPParameterConstants.PARAM_KEY_RECORD_STATUS, 'A');

			List<ECOperationEntry> opEntry = USUtil.getByField(ECOperationEntry.class, map);

			if (opEntry.isEmpty())
				throw new KSPException(ErrorConstants.BS040_errorCode, "kayıt bulunamadı");

			if (!StringUtils.equals(opEntry.get(0).getOpStartMbrIdOid(), member.get(0).getObjid()))
				throw new KSPException(ErrorConstants.BS040_errorCode, "kayıt bulunamadı");

			List<ECOperationForm> opForm = USUtil.getByField(
							ECOperationForm.class,
							Collections.singletonMap(PARAM_KEY_EC_OP_ENTRY_OID, opEntry.get(0).getObjid()));

			if (opForm.isEmpty())
				throw new KSPException(ErrorConstants.BS040_errorCode, "kayıt bulunamadı");

			ECOperationForm form = opForm.get(0);
			byte[] formData = null;
			
			if (form.getFormData() == null) {
				if (form.getFormParameters() == null)
					throw new KSPException(ErrorConstants.BS040_errorCode, "kayıt bulunamadı");

				session=HibernateUtil.getSession();
				SP formParameterSP = new SP().convertXmlToSP(HibernateUtil.clobToString(form.getFormParameters()));
				formData = USUtil.getElusFormByteContent(USConstants.ELUS_CANCEL_FORM_REPORT_FILE_NAME, formParameterSP);
				form.setFormData(HibernateUtil.byteToBlob(formData));
				session.update(form);
				session.flush();
			}

			spOut.put(PARAM_KEY_CONTENT, Base64.getEncoder().encodeToString(
							formData == null ? 
						    form.getFormData().getBytes(1, (int) form.getFormData().length()) : 
							formData));
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}