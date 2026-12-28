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
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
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
import tr.com.mkk.ksp.ecommodity.orm.ECAnalysisResult;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * ELUS ihraç giriş US20 ekranını karşılayan sınıf.
 * 
 * @author merden
 */
public class US20AU extends AuroraScreenUI {
	/**
	 * Ekran tarafından Elus giriş işlevini karşılayan servis AURORA Servis : MKK_US20AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US20AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		try {
			SP spout;
			purpose = USConstants.PURPOSE_ELUS_NEW_EXPORT;
			spout = createMessage(inBag, KSPConstants.ELUS, purpose);
			SP elusSPOut;
			SP elusSP = new SP();

			try {
				SPUtil.copyCSBagIntoSP(inBag, spout);
				elusSP.putAll(spout);
				elusSP.put("ORDER_INDEX", orderIndex);
				elusSP.setServiceName(MksServiceEnum.ELUS_NEW_EXPORT);
				elusSPOut = ServiceExecuter.execute(elusSP);
				if (inBag.get("IS_AUTO_CONFIRM").toBoolean()) {
					try {
						elusSP.put("OID", elusSPOut.getAsString("ELUS_NEW_OID"));
						elusSP.setServiceName(MksServiceEnum.ELUS_CONFIRM_NEW_EXPORT);
						SP returnSP;
						returnSP = ServiceExecuter.executeInNewTx(elusSP);

						outBag = CSCaller.call("RPT_ELUS_CREATE_EXPORT_FORM", SPUtil.copySPIntoCSBag(returnSP));

					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "ELUS_CONFIRM_NEW_EXPORT: Otomatik onay isleminde hata olustu.");
					}
				}

				orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir. Referans No: " + elusSPOut.getAsString("REFERENCE_NO"));
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.INFO, e);
				orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
			}

			StringBuilder message = new StringBuilder(
					" Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			String errorCode = KSPConstants.HAYIR;
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				message.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") // + "
																			// "
																			// +
																			// orderResult.getAsString("LIST",
																			// j,
																			// "ERROR_CODE")
						+ "   " + orderResult.getAsString("LIST", j, "ERROR_DETAILS")
						+ "\n");
				if (errorCode.equals(KSPConstants.HAYIR) && !orderResult.getAsString("LIST", j, "ERROR_CODE").equals(ErrorConstants._0000_errorCode)) {
					errorCode = KSPConstants.EVET;
				}
			}
			if (message.length() > 0 && errorCode.equals("Y")) {
				ExceptionHandler.throwCSException(new CSException(0, message.toString()));
			}
			else {
				createScreenMessage(outBag, message.toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Elus Mudi bilgilerini bulan servis AURORA Servis : MKK_ELUS_GET_INVESTOR_INFO
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_GET_INVESTOR_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_GET_INVESTOR_INFO)
 public static CSBag getElusInvestorInfo(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		try {
			SP inSP = new SP();
			SPUtil.copyCSBagIntoSP(inBag, inSP);

			outBag = SPUtil.copySPIntoCSBag(USUtil.getElusInvestorInfo(inSP));
			if (!(outBag.existsBagKey("HAS_INVESTOR") && outBag.get("HAS_INVESTOR").toBoolean()))
				ExceptionHandler.throwCSException("Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");

			outBag.put("AD_SOYAD_UNVAN", outBag.existsBagKey("HESAP_AD_SOYAD_UNVAN") ? outBag.get("HESAP_AD_SOYAD_UNVAN").toString()
					: outBag.get("ILK_AD_SOYAD_UNVAN").toString());

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Elus ISIN detay bilgilerini bulan servis AURORA Servis : MKK_ELUS_GET_ISIN_DETAIL
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_GET_ISIN_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_GET_ISIN_DETAIL)
 public static CSBag getElusIsinDetail(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		try {
			outBag = SPUtil.copySPIntoCSBag(USUtil.getElusIsinDetail(inBag.get("ISIN").toString(), KSPConstants.MICS_ELUS));		
			if (outBag.existsBagKey("LAST_DEPOSIT_DATE")) {
				outBag.put("LAST_DEPOSIT_DATE_US20", new MKKDateTime(outBag.get("LAST_DEPOSIT_DATE").toString()).toDateString("/"));
				outBag.put("LAST_DEPOSIT_DATE_NORMAL", outBag.get("LAST_DEPOSIT_DATE").toString());
				outBag.put("LAST_DEPOSIT_DATE", new MKKDateTime(outBag.get("LAST_DEPOSIT_DATE").toString()).toDateString("/").substring(3));

			}
			else {
				outBag.put("LAST_DEPOSIT_DATE", "");
			}

			outBag.put("AMOUNT_IHRAC", USUtil.getElusIhracAmount(inBag.get("ISIN").toString()).toString());
			
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Elus ürün tipine göre analiz adlarını bulan servis AURORA Servis : MKK_ELUS_ANALYSIS_NAMES
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_ANALYSIS_NAMES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_ANALYSIS_NAMES)
 public static CSBag getElusAnalysisNames(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		try {
			outBag = SPUtil.copySPIntoCSBag(USUtil.getElusAnalysisNames(inBag.get("COMM_TYPE_OID").toString()));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Elus ihraç kaydına ait detay bilgisini verir AURORA Servis : MKK_ELUS_EXPORT_DETAILS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_EXPORT_DETAILS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_EXPORT_DETAILS)
 public static CSBag getElusExportDetails(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();

			ECOperationEntry opEntry = session.get(ECOperationEntry.class, inBag.get("OID").toString());

			it = opEntry.getEcAnalysisResult().iterator();
			int i = 0;
			while (it.hasNext()) {
				ECAnalysisResult ec = (ECAnalysisResult) it.next();
				outBag.put("LIST", i, "A_OID", ec.getEcAnalysisName().getObjid());
				outBag.put("LIST", i, "A_NAME", ec.getEcAnalysisName().getAnalysisName());
				outBag.put("LIST", i, "A_RESULT", ec.getAnalysisResult());
				i++;
				HibernateUtil.evict(ec);
			}

			String akMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", "", opEntry.getCsdAccIdOid()).getAsString("MBR_ID");
			String ldMbrId = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getOpStartMbrIdOid(), "").getAsString("MBR_ID");
			String accNo = USUtil.getAccount(opEntry.getCsdAccIdOid()).getAsString("ACC_NO");
			String isin = opEntry.getIsinMic().getIsin().getIsin();

			// -------------------------------------------------------------------------
			// Investor bilgi kontrolü
			// -------------------------------------------------------------------------
			SP invSP = USUtil.getElusInvestorInfo(new SP()
					.put("MERNIS_TAXNO", opEntry.getDepositMernisTaxNo())
					.put("MEMBER_ID", akMbrId)
					.put("ACC_NO", accNo));
			if (!(invSP.existsKey("HAS_INVESTOR") && invSP.get("HAS_INVESTOR").toBoolean()))
				throw new KSPException("Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");

			SP isinDetailSP = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS);

			inBag.copyTo(outBag);

			outBag.put("LD_MBR_ID", ldMbrId);
			outBag.put("AK_MBR_ID", akMbrId);
			outBag.put("ACC_NO", accNo);
			outBag.put("ISIN", isin);
			outBag.put("ISIN_DEF", isinDetailSP.getAsString("ISIN_DEF"));
			outBag.put("AMOUNT", opEntry.getAmount().toString());
			outBag.put("CUSTODY_TYPE", opEntry.getCustodyType());
			outBag.put("COMM_UNIT", isinDetailSP.getAsString("COMM_UNIT"));
			outBag.put("COMM_TYPE", isinDetailSP.getAsString("COMM_TYPE"));
			outBag.put("COMM_CLASS", isinDetailSP.getAsString("COMM_CLASS"));
			outBag.put("COMM_GROUP", isinDetailSP.getAsString("COMM_GROUP"));
			outBag.put("COMM_SUBGROUP", isinDetailSP.getAsString("COMM_SUBGROUP"));
			outBag.put("LAST_DEPOSIT_DATE", new MKKDateTime(isinDetailSP.getAsString("LAST_DEPOSIT_DATE")).toDateString("/"));
			outBag.put("EMAIL", invSP.getAsString("EMAIL"));
			outBag.put("TEL", invSP.getAsString("TEL"));
			outBag.put("REASON_LIST", 0, 0, opEntry.getReason().getObjid());
			outBag.put("REASON_LIST", 0, 1, opEntry.getReason().getReason());
			outBag.put("BRANCH_CODE", isinDetailSP.getAsString("BRANCH_CODE"));
			outBag.put("NAME_TITLE", invSP.existsAndNotBlank("HESAP_AD_SOYAD_UNVAN") ? invSP.getAsString("HESAP_AD_SOYAD_UNVAN") : invSP.getAsString("ILK_AD_SOYAD_UNVAN"));
			outBag.put("DEPOSIT_DATE", MKKDateTimeUtil.formatAsMKKDate(opEntry.getDepositDate()));
			outBag.put("MERNIS_VKN", opEntry.getDepositMernisTaxNo());
			outBag.put("TANZIM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(opEntry.getOpDate()));
			outBag.put("AUTH_MBR_TITLE", isinDetailSP.getAsString("AUTH_MBR_TITLE"));
			outBag.put("AUTH_MBR_ID", isinDetailSP.getAsString("AUTH_MBR_ID"));
			outBag.put("EXPORT_DATE", MKKDateTimeUtil.formatAsMKKDate(opEntry.getOpDate()));
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return outBag;
	}

	/**
	 * Kıymet Türü combosunu dolduran servis. MKK_ELUS_FILL_SEC_CLASSES_COMBO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_FILL_SEC_CLASSES_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_FILL_SEC_CLASSES_COMBO)
 public static CSBag fillSecClassesCombo(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select distinct sc.secClassCode, sc.secClassDesc from SecClasses sc, SecType st, ECIsinDetail eid " +
					"where eid.isinMic.isin.detClassCode = st.secTypeCode " +
					"and st.secClassCodeOid = sc.objid " +
					"order by sc.secClassCode ");
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Kıymet Sınıfı combo doldurmada hata alındı.");
		}

		return outBag;
	}

	/**
	 * Kıymet Türü combosunu dolduran servis. MKK_ELUS_FILL_SEC_TYPES_COMBO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_FILL_SEC_TYPES_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_FILL_SEC_TYPES_COMBO)
 public static CSBag fillSecTypesCombo(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			String secClassCode = "";
			if (inBag.existsBagKey("SEC_CLASS_CODE") && !inBag.get("SEC_CLASS_CODE").toString().equals(""))
				secClassCode = inBag.get("SEC_CLASS_CODE").toString();
			String sqlStr = "";
			if (secClassCode.equals(""))
				sqlStr = "select distinct st.secTypeCode, st.secTypeDesc from SecType st, ECIsinDetail eid " +
						" where eid.isinMic.isin.detClassCode = st.secTypeCode " +
						"order by st.secTypeCode ";
			else
				sqlStr = "select distinct st.secTypeCode, st.secTypeDesc from SecType st, SecClasses sc, ECIsinDetail eid " +
						"where sc.objid = st.secClassCodeOid " +
						"and sc.secClassCode = :secClassCode " +
						"and eid.isinMic.isin.detClassCode = st.secTypeCode " +
						"order by st.secTypeCode ";

			Query<?> query = session.createQuery(sqlStr);
			if (!secClassCode.equals(""))
				query.setParameter("secClassCode", secClassCode);

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Kıymet Türü combo doldurmada hata alındı.");
		}

		return outBag;
	}

	/**
	 * Aurora servis adı : MKK_ELUS_IS_MBR_ELUS Gönderilen üyenin ELÜS yetkisinin olup olmadığını döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_IS_MBR_ELUS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_IS_MBR_ELUS)
 public static CSBag isMbrElus(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mic from MbrIssueClass mic " +
					"where mic.member.mbrId =:mbrId " +
					"and mic.elus = 'Y' " +
					"and mic.member.memberClass.mbrClassCode in (:ihracci,:EKK) " +
					"and mic.member.memberType.mbrTypeCode in (:typeD,:typeLD,:typeYS) ");
			query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			query.setParameter("ihracci", KSPConstants.IHRACCI);
			query.setParameter("EKK", KSPConstants.MBR_CLASS_EKK);
			query.setParameter("typeD", USConstants.LD_MBR_TYPE_OTHER);
			query.setParameter("typeLD", USConstants.FROM_LD);
			query.setParameter("typeYS", USConstants.FROM_YS);
			if (query.list().size() > 0)
				outBag.put("ELUS", "Y");
			else
				outBag.put("ELUS", "N");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Aurora servis adı : GET_BRANCHES_AUTH_MBR_ID_OID Gönderilen şube kodu bilgisine ait auth_mbr_id_oid bilgisini döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.GET_BRANCHES_AUTH_MBR_ID_OID, messagePurpose = AuroraPurposeEnum.PURPOSE_GET_BRANCHES_AUTH_MBR_ID_OID)
 public static CSBag getAuthMbrIdOid(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			if (!StringUtils.isEmpty(inBag.get("BRANCH_CODE").toString())) {
				Query<?> query = session.createQuery("select m from Member m,ECBranch eb where eb.authMbrIdOid = m.objid and eb.branchCode = :branchCode");
				query.setParameter("branchCode", inBag.get("BRANCH_CODE").toString());
				it = query.iterate();
				if (it.hasNext()) {
					Member m = (Member) it.next();
					outBag.put("AUTH_MBR_CODE", m.getMbrId());
					outBag.put("AUTH_MBR_TITLE", m.getTitle());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}

		return outBag;
	}
}