package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELIVERED_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME_SURNAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STARTER_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN_OR_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_AK_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DEPOSIT_MERNIS_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENTRY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LD_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;

public class US32AU extends AuroraScreenUI implements USConstants {

	/**
	 * Verilen kriterlere göre EC_OPERATION_ENTRIES tablosundaki kayıtları getirir.
	 * 
	 * @param accOid
	 * @param isinMicOid
	 * @param custodyType
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_GET_OPERATION_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_GET_OPERATION_ENTRIES)
	public static CSBag getOperationEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String starterMbr  = inBag.existsBagKey(PARAM_KEY_STARTER_MBR) ? inBag.get(PARAM_KEY_STARTER_MBR).toString() : "";
			String akMbrId     = inBag.existsBagKey(PARAM_KEY_AK_MBR_ID)   ? inBag.get(PARAM_KEY_AK_MBR_ID).toString()   : "";
			String ldMbrId     = inBag.existsBagKey(PARAM_KEY_LD_MBR_ID)   ? inBag.get(PARAM_KEY_LD_MBR_ID).toString()   : "";
			String tcknOrVkn   = inBag.existsBagKey(PARAM_KEY_TCKN_OR_VKN) ? inBag.get(PARAM_KEY_TCKN_OR_VKN).toString() : "";
			String branchCode  = inBag.get(PARAM_KEY_BRANCH_CODE).toString();
			String isin        = inBag.get(PARAM_KEY_ISIN).toString();
			String custodyType = inBag.get(PARAM_KEY_CUSTODY_TYPE).toString();
			String entryDate   = inBag.get(PARAM_KEY_ENTRY_DATE).toString();
			String opStat      = inBag.get(PARAM_KEY_OP_STAT).toString();
			String user        = inBag.get(PARAM_KEY_USERCODE).toString();
			
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct ope.reference, ope.isinMic.isin.isin, ope.custodyType, ope.amount, ope.reason.objid, ");
			queryBuilder.append("       mem.mbrId, ope.ecBranch.branchCode, ope.opDate, ope.csdAccIdOid, aim.memberByMbrIdOid.mbrId, ope.opStat , ope.objid, ope.deliveredAmount ");
			queryBuilder.append("  from ECOperationEntry ope, Member mem, MbrIssueClass mic, AccsInMbr aim  ");
			if (StringUtils.isNotBlank(ldMbrId))
				queryBuilder.append(", ECBranchUserAuth auth ");

			queryBuilder.append("where ope.ecBranch.mbrIdOid = mem.objid ");
			queryBuilder.append("  and ope.opStartMbrIdOid = mic.member.objid ");
			queryBuilder.append("  and ope.opType = 'C' ");
			queryBuilder.append("  and ope.csdAccIdOid = aim.account.objid ");
			queryBuilder.append("  and ope.opStat=:opStat ");

			if (StringUtils.isNotBlank(isin)) {
				queryBuilder.append("and ope.isinMic.isin.isin = :isin ");
				queryBuilder.append("and ope.isinMic.mic.mic   = :mic ");
			}
			
			if (StringUtils.isNotBlank(custodyType))
				queryBuilder.append("and ope.custodyType =:custodyType ");
			
			if (StringUtils.isNotBlank(branchCode))
				queryBuilder.append("and ope.ecBranch.branchCode = :branchCode ");
			
			if (StringUtils.isNotBlank(entryDate))
				queryBuilder.append("and trunc(ope.opDate) = trunc(to_date(:entryDate, 'YYYYMMDD')) ");
			
			if (StringUtils.isNotBlank(starterMbr)) {
				if (StringUtils.equals(STARTER_MBR_LD, starterMbr))
					queryBuilder.append("and mic.member.memberClass.mbrClassCode='IH' and mic.elus='Y' and mic.member.memberType.mbrTypeCode ='D' ");
				else if (StringUtils.equals(STARTER_MBR_AK, starterMbr))
					queryBuilder.append("and mic.member.memberClass.mbrClassCode='AK' ");
			}
			
			if (StringUtils.isNotBlank(tcknOrVkn))
				queryBuilder.append("and ope.depositMernisTaxNo = :depositMernisTaxNo ");
			
			if (StringUtils.isNotBlank(akMbrId))
				queryBuilder.append("and aim.memberByMbrIdOid.mbrId = :akMemberId ");
			
			if (StringUtils.isNotBlank(ldMbrId)) {
				queryBuilder.append("and mem.mbrId = :ldMemberId ");
				queryBuilder.append("and auth.mbrUser.mbrUsercode = :userCode ");
				queryBuilder.append("and auth.ecBranch.objid = ope.ecBranch.objid ");
			}
			
			queryBuilder.append("order by to_number(ope.reference) ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			if (StringUtils.isNotBlank(isin)) {
				query.setParameter(QUERY_PARAM_ISIN, isin);
				query.setParameter(QUERY_PARAM_MIC, KSPConstants.MICS_ELUS);
			}
			
			if (StringUtils.isNotBlank(branchCode))
				query.setParameter(QUERY_PARAM_BRANCH_CODE, branchCode);
			
			if (StringUtils.isNotBlank(custodyType))
				query.setParameter(QUERY_PARAM_CUSTODY_TYPE, custodyType);
			
			if (StringUtils.isNotBlank(entryDate))
				query.setParameter(QUERY_PARAM_ENTRY_DATE, entryDate);
			
			if (StringUtils.isNotBlank(tcknOrVkn))
				query.setParameter(QUERY_PARAM_DEPOSIT_MERNIS_TAX_NO, tcknOrVkn);
			
			if (StringUtils.isNotBlank(akMbrId))
				query.setParameter(QUERY_PARAM_AK_MEMBER_ID, akMbrId);
			
			if (StringUtils.isNotBlank(ldMbrId)) {
				query.setParameter(QUERY_PARAM_LD_MEMBER_ID, ldMbrId);
				query.setParameter(QUERY_PARAM_USER_CODE, user);
			}
		
			List<Object[]> list = query.list();
			
			SP accSP;
			String nameSurnameTitle;
			Object[] obj = null;
			String accOid = null;
			for (int i = 0; i < list.size(); i++) {
				obj = list.get(i);
				accOid = obj[8].toString();
				accSP = USUtil.getAccount(accOid);
				nameSurnameTitle = USUtil.getInvestorNameSurnameTitle(accOid);
				
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO             , Tools.defaultEmptyIfNull(obj[0]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN               , Tools.defaultEmptyIfNull(obj[1]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_CUSTODY_TYPE       , Tools.defaultEmptyIfNull(obj[2]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT             , Tools.defaultEmptyIfNull(obj[3]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REASON             , Tools.defaultEmptyIfNull(obj[4]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_ID          , Tools.defaultEmptyIfNull(obj[5]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE        , Tools.defaultEmptyIfNull(obj[6]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ENTRY_DATE         , MKKDateTimeUtil.formatAsMKKDate((Date) obj[7]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_OID            , accOid);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO             , accSP.getAsStringNotFound(PARAM_KEY_ACC_NO));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_AK_MBR_ID          , accSP.getAsStringNotFound(PARAM_KEY_MEMBER_ID));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_NAME_SURNAME_TITLE , nameSurnameTitle);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_STARTER_MBR        , Tools.defaultEmptyIfNull(obj[9]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OP_STAT            , Tools.defaultEmptyIfNull(obj[10]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE       , USUtil.getEcTransaction(String.valueOf(obj[11])));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_DELIVERED_AMOUNT   , Tools.defaultEmptyIfNull(obj[12]));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_US32_APPROVE_CANCEL_LD)
	public static CSBag approveCancelLD(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spMessage = new SP();
		try {
			SP spin = new SP();
			String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
			if (StringUtils.equals(OP_TYPE_ONAY, opType)) {
				spMessage = createMessage(inBag, KSPConstants.ELUS, PURPOSE_ELUS_US32_APPROVE);
				spin.setServiceName(MksServiceEnum.ELUS_US32_APPROVE);
			}
			else if (StringUtils.equals(OP_TYPE_IPTAL, opType)) {
				spMessage = createMessage(inBag, KSPConstants.ELUS, PURPOSE_ELUS_US32_CANCEL);
				spin.setServiceName(MksServiceEnum.ELUS_US32_CANCEL);
			}

			spin.putAll(spMessage);
			
			String serviceResult;
			boolean islemVarmi = false;
			MemberModel memberModel = new MemberModel();
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED).toBoolean()) {
					String refNo = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO).toString();
					if (StringUtils.isEmpty(refNo))
						continue;
					
					islemVarmi = true;
					spin.put(PARAM_KEY_REF_NO       , refNo);
					spin.put(PARAM_KEY_LD_MBR_ID    , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_ID).toString());
					spin.put(PARAM_KEY_AK_MBR_ID    , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AK_MBR_ID).toString());
					spin.put(PARAM_KEY_ACC_NO       , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO).toString());
					spin.put(PARAM_KEY_ISIN         , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
					spin.put(PARAM_KEY_BRANCH_CODE  , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_BRANCH_CODE).toString());
					spin.put(PARAM_KEY_AMOUNT       , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toString());
					spin.put(PARAM_KEY_CUSTODY_TYPE , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CUSTODY_TYPE).toString());
					spin.put(PARAM_KEY_REASON       , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REASON).toString());
					spin.put(PARAM_KEY_ADD_DEF_CODE , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE).toString());
					spin.put(PARAM_KEY_LD_MBR_TITLE , memberModel.findByMbrId(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_LD_MBR_ID).toString()).getTitle());
					
					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(spin, i);
					if(StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}
			
			if (!islemVarmi)
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");

			if (errorMessageBuilder.length() > 0)
				ExceptionHandler.throwCSException("Alınan Hatalar: " + "\n" + errorMessageBuilder.toString());

			createScreenMessage(outBag, SUCCESS);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_GET_OP_STATS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_GET_OP_STATS)
	public static CSBag getOpStats(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String mbrType = inBag.get(PARAM_KEY_MBR_TYPE).toString();
			String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();
			if (StringUtils.equals(DONE, opStat)) {
				outBag.put(PARAM_KEY_LIST, 0, 0, USConstants.KABUL_ONAY);
				outBag.put(PARAM_KEY_LIST, 0, 1, USConstants.KABUL_ONAY + "-" + "Kabul Onay");
			}
			else {
				outBag.put(PARAM_KEY_LIST, 0, 0, USConstants.GIRIS);
				outBag.put(PARAM_KEY_LIST, 0, 1, USConstants.GIRIS + "-" + "Giriş");
				outBag.put(PARAM_KEY_LIST, 1, 0, USConstants.ONAY_ILK_RED);
				outBag.put(PARAM_KEY_LIST, 1, 1, USConstants.ONAY_ILK_RED + "-" + "Onay İlk Red");
				outBag.put(PARAM_KEY_LIST, 2, 0, USConstants.RED_GIRIS);
				outBag.put(PARAM_KEY_LIST, 2, 1, USConstants.RED_GIRIS + "-" + "Red Giriş");
				outBag.put(PARAM_KEY_LIST, 3, 0, USConstants.ONAY);
				outBag.put(PARAM_KEY_LIST, 3, 1, USConstants.ONAY + "-" + "Onay");
				outBag.put(PARAM_KEY_LIST, 4, 0, USConstants.RED_ONAY);
				outBag.put(PARAM_KEY_LIST, 4, 1, USConstants.RED_ONAY + "-" + "Red Onay AK");
				outBag.put(PARAM_KEY_LIST, 5, 0, USConstants.ONAY_RED);
				outBag.put(PARAM_KEY_LIST, 5, 1, USConstants.ONAY_RED + "-" + "Onay Red");
				outBag.put(PARAM_KEY_LIST, 6, 0, USConstants.KABUL_GIRIS);
				outBag.put(PARAM_KEY_LIST, 6, 1, USConstants.KABUL_GIRIS + "-" + "Kabul Giriş");
				outBag.put(PARAM_KEY_LIST, 7, 0, USConstants.ILK_RED);
				outBag.put(PARAM_KEY_LIST, 7, 1, USConstants.ILK_RED + "-" + "İlk Red");
				outBag.put(PARAM_KEY_LIST, 8, 0, USConstants.RED_ONAY_LD);
				outBag.put(PARAM_KEY_LIST, 8, 1, USConstants.RED_ONAY_LD + "-" + "Red Onay LD");
				if (StringUtils.equals(KSPConstants.IHRACCI, mbrType) || StringUtils.equals(KSPConstants.DIGER, mbrType)) {
					outBag.put(PARAM_KEY_LIST, 9, 0, USConstants.ILK_GIRIS);
					outBag.put(PARAM_KEY_LIST, 9, 1, USConstants.ILK_GIRIS + "-" + "İlk Giriş");
					outBag.put(PARAM_KEY_LIST, 10, 0, USConstants.ILK_ONAY);
					outBag.put(PARAM_KEY_LIST, 10, 1, USConstants.ILK_ONAY + "-" + "İlk Onay");
					outBag.put(PARAM_KEY_LIST, 11, 0, USConstants.IPTAL);
					outBag.put(PARAM_KEY_LIST, 11, 1, USConstants.IPTAL + "-" + "İptal");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}
