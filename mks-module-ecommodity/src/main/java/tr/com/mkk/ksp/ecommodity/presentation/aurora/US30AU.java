package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AD_SOYAD_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_INVESTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILK_AD_SOYAD_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE_NORMAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LDH_HESABI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_AK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_LD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN_OR_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_AK_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_LD;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_REASON;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REFERENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.util.Strings;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationReason;

public class US30AU extends AuroraScreenUI implements USConstants {

	/**
	 * Ekrandan girilen mudi bilgileri ile yatırımcı ve adres tablolarından bilgiler döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US30_GET_INVESTOR_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_US30_GET_INVESTOR_INFO)
	public static CSBag getInvestorInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP inSP = new SP();
			SPUtil.copyCSBagIntoSP(inBag, inSP);

			outBag = SPUtil.copySPIntoCSBag(USUtil.getElusInvestorInfo(inSP));
			if (outBag.get(PARAM_KEY_HAS_INVESTOR).toBoolean())
				outBag.put(PARAM_KEY_AD_SOYAD_UNVAN, outBag.existsBagKey(PARAM_KEY_AD_SOYAD_UNVAN) ? outBag.get(PARAM_KEY_AD_SOYAD_UNVAN).toString()
				        : outBag.get(PARAM_KEY_ILK_AD_SOYAD_UNVAN).toString());
			else
				ExceptionHandler.throwCSException("Lütfen geçerli bir hesap numarası giriniz.");

			if (!(outBag.existsBagKey(PARAM_KEY_HAS_INVESTOR) && outBag.get(PARAM_KEY_HAS_INVESTOR).toBoolean()))
				ExceptionHandler.throwCSException("Lütfen Mudi bilgilerinin doğruluğu kontrol edip, tekrar deneyiniz.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US30_NEW_CANCEL_LD)
	public static CSBag newCancelFromLD(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, PURPOSE_ELUS_NEW_CANCEL_FROM_LD);
			String custodyType = inBag.get(PARAM_KEY_CUSTODY_TYPE).toString();
			
			if (StringUtils.isEmpty(custodyType))
				ExceptionHandler.throwCSException("Mislen/Aynen bilgileri girilmelidir.");

			if (custodyType.equals(USConstants.AYNEN) && StringUtils.isEmpty(inBag.get(PARAM_KEY_ADD_DEF_CODE).toString()))
				ExceptionHandler.throwCSException("Referans bilgisi girilmelidir.");
			
			SP spin = new SP();
			spin.putAll(spMessage);
			spin.put(PARAM_KEY_FROM         , USConstants.FROM_LD);
			spin.put(PARAM_KEY_LD_MBR_ID    , inBag.get(PARAM_KEY_LD_MBR_ID).toString());
			spin.put(PARAM_KEY_BRANCH_CODE  , inBag.get(PARAM_KEY_BRANCH_CODE).toString());
			spin.put(PARAM_KEY_AK_MBR_ID    , inBag.get(PARAM_KEY_AK_MBR_ID).toString());
			spin.put(PARAM_KEY_ACC_NO       , inBag.get(PARAM_KEY_ACC_NO).toString());
			spin.put(PARAM_KEY_TCKN_OR_VKN  , inBag.get(PARAM_KEY_TCKN_OR_VKN).toString());
			spin.put(PARAM_KEY_REASON       , inBag.get(PARAM_KEY_REASON).toString());
			spin.put(PARAM_KEY_ISIN         , inBag.get(PARAM_KEY_ISIN).toString());
			spin.put(PARAM_KEY_AMOUNT       , inBag.get(PARAM_KEY_AMOUNT).toString());
			spin.put(PARAM_KEY_LDH_HESABI   , inBag.get(PARAM_KEY_LDH_HESABI).toString());
			spin.put(PARAM_KEY_LAST_DEPOSIT_DATE_NORMAL, inBag.get(PARAM_KEY_LAST_DEPOSIT_DATE_NORMAL).toString());
			spin.put(PARAM_KEY_CUSTODY_TYPE , custodyType);
			spin.put(PARAM_KEY_ADD_DEF_CODE , custodyType.equals(USConstants.MISLEN_ACIK) ? KSPConstants.EK_TANIM_ACIK : inBag.get(PARAM_KEY_ADD_DEF_CODE).toString());

			spin.setServiceName(MksServiceEnum.ELUS_US30_NEW_CANCEL);
			SP spOut = ServiceExecuter.execute(spin);

			createScreenMessage(outBag, spOut.getAsString(PARAM_KEY_CANCEL_REF_NO) + " ref nolu iptal giriş işlemi yapılmıştır.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Isin, Mic, Aynen/Mislen ve althesap bilgisi verilen hesabın toplam bakiyesini getirir.
	 * 
	 * @param accOid
	 * @param isinMicOid
	 * @param custodyType
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US30_PORTFOY_AKTAR, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_US30_PORTFOY_AKTAR)
	public static CSBag portfoyAktar(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrId       = inBag.get(PARAM_KEY_AK_MBR_ID).toString();
			String isin        = inBag.get(PARAM_KEY_ISIN).toString();
			String accNo       = inBag.get(PARAM_KEY_ACC_NO).toString();
			String ldMbrId     = inBag.get(PARAM_KEY_LD_MBR_ID).toString();
			String branchCode  = inBag.get(PARAM_KEY_BRANCH_CODE).toString();
			String custodyType = inBag.get(PARAM_KEY_CUSTODY_TYPE).toString();

			if (StringUtils.isBlank(mbrId) || StringUtils.isBlank(accNo))
				ExceptionHandler.throwCSException("Lütfen Üye ve Hesap bilgilerini giriniz!");

			boolean isMislenKapali = custodyType.equals(USConstants.MISLEN_KAPALI);

			String commTypeOid = "";
			if (StringUtils.isNotBlank(isin))
				commTypeOid = USUtil.getElusIsinDetail(isin, KSPConstants.MICS_ELUS).getAsString(PARAM_KEY_COMM_TYPE_OID);

			String accOid = USUtil.getAccountOid(mbrId, accNo);

			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select id.isinMic.isin.isin, sad.addDefCode, sum(bal.balance) ");
			strBuffer.append("  from Balance bal, ECIsinDetail id, SecAdditionalDef sad ");
			strBuffer.append(" where bal.isinMicOid = id.isinMic.objid ");
			strBuffer.append("   and bal.addDefCodeOid = sad.objid ");
			strBuffer.append("   and bal.isLast = 'E' ");
			strBuffer.append("   and bal.balance>0 ");
			strBuffer.append("   and bal.accountOid=:accountOid ");
			strBuffer.append("   and bal.subAccountOid =:subAccOid ");
			if (StringUtils.isNotBlank(isin)) {
				strBuffer.append("and id.isinMic.mic.mic =:mic ");
				strBuffer.append("and id.isinMic.isin.isin =:isin ");
			}
			
			if (StringUtils.isNotBlank(custodyType)) {
				if (isMislenKapali)
					strBuffer.append("and sad.addDefCode = :custodyType ");
				else {
					strBuffer.append("and substr(sad.addDefCode,0,1) = :custodyType ");
					strBuffer.append("and sad.addDefCode <> '" + KSPConstants.EK_TANIM_KAPALI_HAMILINE + "'");
				}
			}

			List<String> addDefList = new ArrayList<>();
			if (StringUtils.isNotBlank(ldMbrId) && StringUtils.isBlank(branchCode) && StringUtils.isNotBlank(isin)) {
				List<?> branchList = USUtil.getBranchesOfMember(ldMbrId);
				for (int j = 0; j < branchList.size(); j++)
					addDefList.addAll(USUtil.getAddDefList(branchList.get(j).toString(), commTypeOid));

				if (!addDefList.isEmpty())
					strBuffer.append("and sad.addDefCode in (:addDefList) ");
				else
					strBuffer.append("and sad.addDefCode = '' ");
			}

			if (StringUtils.isNotBlank(branchCode) && StringUtils.isNotBlank(isin)) {
				strBuffer.append("and id.branch.branchCode =:branchCode ");
			}

			strBuffer.append("group by id.isinMic.isin.isin, sad.addDefCode");
			
			Session session = HibernateUtil.getSession();
			
			Query<Object[]> query = session.createQuery(strBuffer.toString());
			query.setParameter(QUERY_PARAM_ACCOUNT_OID, accOid);
			query.setParameter(QUERY_PARAM_SUB_ACC_OID, USUtil.getSubAccountFromCode(KSPConstants.SERBEST));
			if (StringUtils.isNotBlank(isin)) {
				query.setParameter(QUERY_PARAM_MIC, KSPConstants.MICS_ELUS);
				query.setParameter(QUERY_PARAM_ISIN, isin);
			}
			
			if (StringUtils.isNotBlank(ldMbrId) && StringUtils.isBlank(branchCode) && !addDefList.isEmpty())
				query.setParameterList(QUERY_PARAM_ADD_DEF_LIST, addDefList);

			if (StringUtils.isNotBlank(branchCode) && StringUtils.isNotBlank(isin)) {
				query.setParameter(QUERY_PARAM_BRANCH_CODE, branchCode);
				if (!addDefList.isEmpty())
					query.setParameterList(QUERY_PARAM_ADD_DEF_LIST, addDefList);
			}
			
			if (StringUtils.isNotBlank(custodyType))
				query.setParameter(QUERY_PARAM_CUSTODY_TYPE, isMislenKapali ? KSPConstants.EK_TANIM_KAPALI_HAMILINE : custodyType);

			int index = 0;
			SP isinSP;
			String isinCode;
			String addDefCode;
			List<Object[]> portfolioList = query.list();
			for (Object[] portfolioRow : portfolioList) {
				isinCode   = String.valueOf(portfolioRow[0]);
				addDefCode = String.valueOf(portfolioRow[1]);
				isinSP     = USUtil.getElusIsinDetail(isinCode, KSPConstants.MICS_ELUS);
				
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_ISIN              , isinCode);
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_CUSTODY_TYPE      , KSPConstants.EK_TANIM_KAPALI_HAMILINE.equals(addDefCode) ? USConstants.MISLEN_KAPALI : addDefCode.substring(0, 1));
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADD_DEF_CODE      , addDefCode);
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_TOTAL_AMOUNT      , portfolioRow[2].toString());
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_BRANCH_CODE       , isinSP.getAsString(PARAM_KEY_BRANCH_CODE));
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_LD_MBR_ID         , isinSP.getAsString(PARAM_KEY_LD_MBR_ID));
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_BRANCH_NAME       , isinSP.getAsString(PARAM_KEY_BRANCH_NAME));
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_LAST_DEPOSIT_DATE , isinSP.getAsString(PARAM_KEY_LAST_DEPOSIT_DATE));
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_LD_MBR_TITLE      , USUtil.call_ACCOUNT_GET_MEMBER(isinSP.getAsString(PARAM_KEY_LD_MBR_ID), "", "").getAsString(PARAM_KEY_MBR_TITLE));
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_EK_TANIM          , portfolioRow[1].toString());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US30_NEW_CANCEL_AK)
	public static CSBag newCancelFromAK(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, PURPOSE_ELUS_NEW_CANCEL_FROM_AK);
			
			SP serviceSP = new SP();
			serviceSP.putAll(spMessage);
			
			String isin;
			String serviceResult;
			String akMbrId      = inBag.get(PARAM_KEY_AK_MBR_ID).toString();
			String accNo        = inBag.get(PARAM_KEY_ACC_NO).toString();
			String reasonObjid  = getReasonOid();
			int counter  		= 0;
			int index 			= 0;
			
			StringBuilder errorMessageBuilder = new StringBuilder();
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED).toBoolean()) {
					isin = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString();
					if (counter >= 1)
						ExceptionHandler.throwCSException("İşlem için sadece bir kayıt seçilmelidir.");
					
					if (!StringUtils.isEmpty(isin)) {					
						index = i;
						serviceSP.setServiceName(MksServiceEnum.ELUS_US30_NEW_CANCEL);
						serviceSP.put(PARAM_KEY_FROM, USConstants.FROM_AK);
						serviceSP.put(PARAM_KEY_AK_MBR_ID    , akMbrId);
						serviceSP.put(PARAM_KEY_ACC_NO       , accNo);
						serviceSP.put(PARAM_KEY_REASON       , reasonObjid);
						serviceSP.put(PARAM_KEY_TCKN_OR_VKN  , inBag.get(PARAM_KEY_TCKN_OR_VKN).toString());
						serviceSP.put(PARAM_KEY_LD_MBR_ID    , inBag.get(PARAM_KEY_TABLE , i, PARAM_KEY_LD_MBR_ID).toString());
						serviceSP.put(PARAM_KEY_BRANCH_CODE  , inBag.get(PARAM_KEY_TABLE , i, PARAM_KEY_BRANCH_CODE).toString());
						serviceSP.put(PARAM_KEY_CUSTODY_TYPE , inBag.get(PARAM_KEY_TABLE , i, PARAM_KEY_CUSTODY_TYPE).toString());
						serviceSP.put(PARAM_KEY_ADD_DEF_CODE , inBag.get(PARAM_KEY_TABLE , i, PARAM_KEY_ADD_DEF_CODE).toString());
						serviceSP.put(PARAM_KEY_ISIN         , inBag.get(PARAM_KEY_TABLE , i, PARAM_KEY_ISIN).toString());
						serviceSP.put(PARAM_KEY_AMOUNT       , inBag.get(PARAM_KEY_TABLE , i, PARAM_KEY_AMOUNT).toString());
						
					}
					counter++;
		
				}
			}
			
			if (counter == 0 )
				ExceptionHandler.throwCSException("İşlem için en az bir kayıt seçilmelidir.");
			
			serviceResult = USUtil.exeuteServiceInNewTxWithoutException(serviceSP, index);
			
			if(StringUtils.isNotEmpty(serviceResult))
				errorMessageBuilder.append(serviceResult);
			
			if (errorMessageBuilder.length() > 0)
				ExceptionHandler.throwCSException("Alınan Hatalar: " + "\n" + errorMessageBuilder.toString());
			
			createScreenMessage(outBag, USConstants.SUCCESS);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * ELÜS referanslarını veren aurora servisi
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ELUS_REFERENCES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_ELUS_REFERENCES)
	public static CSBag getElusReferences(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String isin = inBag.get(PARAM_KEY_ISIN).toString();
			String branchCode = inBag.get(PARAM_KEY_BRANCH_CODE).toString();
			String mbrIdLd = inBag.get(PARAM_KEY_MBR_ID_LD).toString();
			String mbrIdAk = inBag.get(PARAM_KEY_MBR_ID_AK).toString();
			String accNo =inBag.get(PARAM_KEY_ACCOUNT_NO).toString();	 
			
			if (StringUtils.isBlank(mbrIdAk))
				ExceptionHandler.throwCSException("Lütfen Aracı Kurum Kodu giriniz!");
			if (StringUtils.isBlank(accNo))
				ExceptionHandler.throwCSException("Lütfen geçerli bir hesap numarası giriniz.");
			if (StringUtils.isEmpty(isin))
				ExceptionHandler.throwCSException("Lütfen ISIN kodunu giriniz!");
			if (StringUtils.isEmpty(mbrIdLd))
				ExceptionHandler.throwCSException("Lütfen LD Üye Kodu giriniz!");
			else if (StringUtils.isEmpty(branchCode))
				ExceptionHandler.throwCSException("Lütfen LD Şube Kodu giriniz!");
			
			String csdAccIdOid = USUtil.getAccountOid(mbrIdAk, accNo);
			String mbrIdAkOid =  new MemberModel().findByMbrId(mbrIdAk).getObjid();
			
			Session session = HibernateUtil.getSession();

			StringBuilder sqlQueryBuilder = new StringBuilder();
			sqlQueryBuilder.append("SELECT DISTINCT SAD.ADD_DEF_CODE, ");
			sqlQueryBuilder.append("       SAD.ADD_DEF_DESC ");
			sqlQueryBuilder.append("  FROM EC_OPERATION_ENTRIES EOE, ");
			sqlQueryBuilder.append("       ISINS I, ");
			sqlQueryBuilder.append("       ISINS_MICS IM, ");
			sqlQueryBuilder.append("       MEMBERS M_LD, ");
			sqlQueryBuilder.append("       EC_BRANCHES EB, ");
			sqlQueryBuilder.append("       EC_ISIN_DETAIL EID, ");
			sqlQueryBuilder.append("       EC_OP_TRANSACTIONS EOT, ");
			sqlQueryBuilder.append("       SEC_ADDITIONAL_DEFS SAD ");
			sqlQueryBuilder.append(" WHERE IM.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("   AND EOE.ISIN_MIC_OID = IM.OBJID ");
			sqlQueryBuilder.append("   AND I.MBR_ID_OID = M_LD.OBJID ");
			sqlQueryBuilder.append("   AND EOT.EC_OP_ENTRY_OID = EOE.OBJID ");
			sqlQueryBuilder.append("   AND EOT.ADD_DEF_CODE_OID = SAD .OBJID ");
			sqlQueryBuilder.append("   AND EID.BRANCH_OID = EB .OBJID ");
			sqlQueryBuilder.append("   AND EOE.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND IM.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND M_LD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND EB.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND EID.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND EOT.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND SAD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("   AND EOE.OP_STAT = 'ON' ");
			sqlQueryBuilder.append("   AND EOE.OP_TYPE = 'E' ");
			sqlQueryBuilder.append("   AND EOT.OP_STAT = 'ON' ");
			sqlQueryBuilder.append("   AND EOT.OP_TYPE = 'E' ");
			sqlQueryBuilder.append("   AND SAD.ADD_DEF_CODE <> 'A' ");
			sqlQueryBuilder.append("   AND EXISTS (   SELECT 1 FROM BALANCES B ");
			sqlQueryBuilder.append("                   WHERE B.MBR_ID_OID = :mbrIdAkOid ");
			sqlQueryBuilder.append("                     AND B.CSD_ACC_ID_OID = :csdAccIdOid ");
			sqlQueryBuilder.append("                     AND B.ISIN_MIC_OID = IM.OBJID ");
			sqlQueryBuilder.append("                     AND B.SUB_ACC_CODE_OID = '1' ");
			sqlQueryBuilder.append("                     AND B.ADD_DEF_CODE_OID = SAD.OBJID ");
			sqlQueryBuilder.append("                     AND B.IS_LAST = 'E' ");
			sqlQueryBuilder.append("                     AND B.BALANCE>0) ");
			 
			if (Strings.isNotBlank(isin))
				sqlQueryBuilder.append(" AND I.ISIN = :isin ");
			if (Strings.isNotBlank(mbrIdLd))
				sqlQueryBuilder.append(" AND M_LD.MBR_ID = :mbrIdLd ");
			if (Strings.isNotBlank(branchCode))
				sqlQueryBuilder.append(" AND EB.BRANCH_CODE = :branchCode ");
			
			NativeQuery<Object> query = session.createNativeQuery(sqlQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_AK_OID, mbrIdAkOid);
			query.setParameter(QUERY_PARAM_CSD_ACC_ID_OID, csdAccIdOid);
			if (Strings.isNotBlank(isin))
				query.setParameter(QUERY_PARAM_ISIN, isin);
			if (Strings.isNotBlank(mbrIdLd))
				query.setParameter(QUERY_PARAM_MBR_ID_LD, mbrIdLd);
			if (Strings.isNotBlank(branchCode))
				query.setParameter(QUERY_PARAM_BRANCH_CODE, branchCode);
			
			
			
			List<Object> list = query.list();
			Object[] rows = null;
			for (int i = 0; i < list.size(); i++) {
				rows = (Object[]) list.get(i);
				outBag.put(PARAM_KEY_TABLE, i, 0, null != rows[0] ? rows[0].toString() : "");
				outBag.put(PARAM_KEY_TABLE, i, 1, null != rows[1] ? rows[1].toString() : "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	
	 
	/**
	 * MKK_US30_GET_BALANCE
	 * 
	 * Hesap ve Isin için SERB Bakiye bilgisini döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US30_GET_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US30_GET_BALANCE)
	public static CSBag getBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			createRemoteCallLog(inBag);

			SP balanceIn = new SP();
			balanceIn.put(PARAM_KEY_ISIN , inBag.get(PARAM_KEY_ISIN).toString());
			balanceIn.put(PARAM_KEY_ACCOUNT_ID , inBag.get(PARAM_KEY_ACCOUNT_ID).toString());
			balanceIn.put(PARAM_KEY_MEMBER_CODE , inBag.get(PARAM_KEY_MEMBER_ID).toString());
			balanceIn.put(PARAM_KEY_SUBACCOUNT_ID , KSPConstants.SERBEST);
			if (USConstants.MISLEN_KAPALI.equals(inBag.get(PARAM_KEY_CUSTODY_TYPE).toString()))
				balanceIn.put(PARAM_KEY_ADD_DEF_CODE , KSPConstants.EK_TANIM_KAPALI_HAMILINE);
			else
				balanceIn.put(PARAM_KEY_ADD_DEF_CODE , KSPConstants.EK_TANIM_ACIK);

			balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE);

			SP balanceOut = ServiceExecuter.execute(balanceIn);

			if (balanceOut.getSize(PARAM_KEY_BALANCE) > 1)
				ExceptionHandler.throwCSException("Birden fazla bakiye bilgisi!");

			if (balanceOut.getSize(PARAM_KEY_BALANCE) == 0)
				outBag.put(PARAM_KEY_BALANCE , "0,00");
			else
				outBag.put(PARAM_KEY_BALANCE , balanceOut.getAsString(PARAM_KEY_BALANCE, 0, PARAM_KEY_BALANCE));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	private static String getReasonOid() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<ECOperationReason> result = session.createQuery("select eCOperationReason from ECOperationReason eCOperationReason where eCOperationReason.reason=:opReason");
			result.setParameter(QUERY_PARAM_OP_REASON, OP_REASON_IPTAL);
			ECOperationReason reason = result.uniqueResult();
			if(reason != null)
				return reason.getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}
	
 
	/**
	 *  Hesap, Üye, Referans ve Isin için SERB Bakiye bilgisini döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	 
	@SuppressWarnings({ "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US30_GET_BALANCE_BY_REFERENCE_NUMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US30_GET_BALANCE_BY_REFERENCE_NUMBER)
	public static CSBag getBalanceByReferenceNumber(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		BigDecimal balance = null;
		try {
			String referenceNumber = inBag.existsBagKey(PARAM_KEY_REFERENCE_VALUE) ? inBag.get(PARAM_KEY_REFERENCE_VALUE).toString() : "";
			String accountNo = inBag.existsBagKey(PARAM_KEY_HESAP_NO) ? inBag.get(PARAM_KEY_HESAP_NO).toString() : "";
			String mbrId = inBag.existsBagKey(PARAM_KEY_AK_MBR_ID) ? inBag.get(PARAM_KEY_AK_MBR_ID).toString() : "";
			String isin = inBag.existsBagKey(PARAM_KEY_ISIN) ? inBag.get(PARAM_KEY_ISIN).toString() : "";

			if (StringUtils.isBlank(referenceNumber))
				ExceptionHandler.throwCSException("Lütfen geçerli bir referans numarası giriniz.");
			else if (StringUtils.isBlank(accountNo))
				ExceptionHandler.throwCSException("Lütfen geçerli bir aracı kurum numarası giriniz.");
			else if (StringUtils.isBlank(mbrId))
				ExceptionHandler.throwCSException("Lütfen geçerli bir hesap numarası giriniz.");
			else if (StringUtils.isBlank(isin))
				ExceptionHandler.throwCSException("Lütfen ISIN giriniz.");
			else {
				Session session = HibernateUtil.getSession();

				StringBuilder sqlQueryBuilder = new StringBuilder();	
				sqlQueryBuilder.append("SELECT B.BALANCE ");
				sqlQueryBuilder.append("  FROM BALANCES B, ");
				sqlQueryBuilder.append("       SUB_ACCOUNTS SA, ");
				sqlQueryBuilder.append("       ACCS_IN_MBRS AIM, ");
				sqlQueryBuilder.append("       ISINS_MICS IM, ");
				sqlQueryBuilder.append("       ISINS I, ");
				sqlQueryBuilder.append("       MEMBERS M, ");
				sqlQueryBuilder.append("       SEC_ADDITIONAL_DEFS SAD ");
				sqlQueryBuilder.append("WHERE  B.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
				sqlQueryBuilder.append("   AND B.ISIN_MIC_OID = IM.OBJID ");
				sqlQueryBuilder.append("   AND B.ADD_DEF_CODE_OID = SAD.OBJID ");
				sqlQueryBuilder.append("   AND IM.ISIN_OID = I.OBJID ");
				sqlQueryBuilder.append("   AND AIM.MBR_ID_OID = M.OBJID ");
				sqlQueryBuilder.append("   AND SA.OBJID = B.SUB_ACC_CODE_OID  ");
				sqlQueryBuilder.append("   AND SA.SUB_ACC_CODE = 'SERB' ");
				sqlQueryBuilder.append("   AND B.IS_LAST = 'E' ");
				sqlQueryBuilder.append("   AND B.RECORD_STATUS = 'A' ");
				sqlQueryBuilder.append("   AND AIM.RECORD_STATUS = 'A' ");
				sqlQueryBuilder.append("   AND IM.RECORD_STATUS = 'A' ");
				sqlQueryBuilder.append("   AND I.RECORD_STATUS = 'A' ");
				sqlQueryBuilder.append("   AND M.RECORD_STATUS = 'A' ");
				sqlQueryBuilder.append("   AND SAD.RECORD_STATUS = 'A' ");
				sqlQueryBuilder.append("   AND SA.RECORD_STATUS ='A' ");
				sqlQueryBuilder.append("   AND SAD.ADD_DEF_DESC = :referenceNumber ");
				sqlQueryBuilder.append("   AND AIM.MBR_ACC_NO = :accountNo");
				sqlQueryBuilder.append("   AND M.MBR_ID = :mbrId ");
				sqlQueryBuilder.append("   AND I.ISIN = :isin ");

				NativeQuery<BigDecimal> query = session.createNativeQuery(sqlQueryBuilder.toString());

				query.setParameter(QUERY_PARAM_REFERENCE_NUMBER, referenceNumber);
				query.setParameter(QUERY_PARAM_ACCOUNT_NO, accountNo);
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
				query.setParameter(QUERY_PARAM_ISIN, isin);

				List<BigDecimal> list = query.list();
				if (!list.isEmpty())
					balance = list.get(0);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		if (balance != null)
			outBag.put(PARAM_KEY_BALANCE, String.valueOf(balance));
		else
			outBag.put(PARAM_KEY_BALANCE, "0");
		
		return outBag;
	}
	
	
}