package tr.com.mkk.ksp.ecommodity.oi;

import java.util.List;

import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.SecType;

@Component(name = MksComponent.Ecommodity)
public class US01 {

	/**
	 * Service Name : ELUS_EXPORT_VERIFICATION
	 * 
	 * Spec : https://confluence.mkk.com.tr/pages/viewpage.action?pageId=69538656
	 * 
	 * Tarım ve Orman Bakanlığı - Nakliye Ücreti için Elüs ihraç formu sorgusu - TBS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.ELUS_EXPORT_VERIFICATION)
	public SP exportVerification(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String senderReference = spIn.getAsString("SENDER_REFERENCE");
			String identityNumber = spIn.getAsString("IDENTITY_NUMBER");
			String processDate1 = spIn.getAsString("PROCESS_DATE1");
			String processDate2 = spIn.getAsString("PROCESS_DATE2");

			// Get investor info
			SP investorSP = new SP();
			investorSP.put("MERNIS", identityNumber);
			investorSP.put("INV_STAT", KSPConstants.HEPSI);
			investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
			investorSP = ServiceExecuter.execute(investorSP);
			if (!investorSP.existsKey("FIRST_NAME"))
				throw new KSPException(ErrorConstants.TM926_errorCode, "Bu TCKN/YKN veya VKN'ya ait yatırımcı bulunmamaktadır.");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select entry, isinDetail, secType from ECOperationEntry entry, ECIsinDetail isinDetail, SecType secType ");
			queryBuilder.append(" where entry.isinMic = isinDetail.isinMic");
			queryBuilder.append("   and entry.opStat = 'ON'");
			queryBuilder.append("   and entry.opType = 'E'");
			queryBuilder.append("   and secType.secTypeCode = entry.isinMic.isin.detClassCode");
			queryBuilder.append("   and entry.depositMernisTaxNo = :identityNumber");
			queryBuilder.append("   and trunc(entry.opDate) between :processStartDate and :processEndDate");

			Query<Object[]> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("identityNumber", identityNumber);
			query.setParameter("processStartDate", new MKKDateTime(processDate1).getTime());
			query.setParameter("processEndDate", new MKKDateTime(processDate2).getTime());

			List<Object[]> resultList = query.list();

			if (resultList.size() == 0)
				throw new KSPException(ErrorConstants.US70_errorCode, "Sorgu kriterlerine ait kayıt MKS sisteminde bulunamadı.");

			if (resultList.size() > Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GENERAL_PARAM_TBS_NUMBER_OF_RECORDS, "1000")))
				throw new KSPException(ErrorConstants.US81_errorCode, "Sorgu sonucu dönen data seti belirlenen miktardan fazladır.");

			spOut.put("SENDER_REFERENCE", senderReference);

			// Set investor info
			spOut.put("INVESTOR_NAME", investorSP.getAsString("FIRST_NAME"));
			spOut.put("INVESTOR_SURNAME", investorSP.getAsString("LAST_NAME"));
			spOut.put("IDENTITY_NUMBER", investorSP.getAsString("MERNIS"));
			spOut.put("TAX_IDENTITY_NO", investorSP.getAsString("TAX_NO"));

			Member member;
			SecType secType;
			ECOperationEntry entry;
			ECIsinDetail isinDetail;
			for (int i = 0; i < resultList.size(); i++) {
				entry = (ECOperationEntry) resultList.get(i)[0];
				isinDetail = (ECIsinDetail) resultList.get(i)[1];
				secType = (SecType) resultList.get(i)[2];

				spOut.put("EXPORT_LIST", i, "ISIN", entry.getIsinMic().getIsin().getIsin());
				spOut.put("EXPORT_LIST", i, "ISIN_DESC", entry.getIsinMic().getIsin().getIsinDesc());
				spOut.put("EXPORT_LIST", i, "SEC_TYPE_DESC", secType != null ? secType.getSecTypeDesc() : "");
				spOut.put("EXPORT_LIST", i, "TYPE_VARIETY_REGION_DESC", isinDetail.getCommType() != null ? isinDetail.getCommType().getCommDesc() : "");
				spOut.put("EXPORT_LIST", i, "GROUP_GINNING_METHOD_SIZE_DESC", isinDetail.getCommGroup() != null ? isinDetail.getCommGroup().getGroupDesc() : "");
				spOut.put("EXPORT_LIST", i, "CLASS_DESC", isinDetail.getCommClass() != null ? isinDetail.getCommClass().getClassDesc() : "");
				spOut.put("EXPORT_LIST", i, "SUB_GROUP_DESC", isinDetail.getCommSubGroup() != null ? isinDetail.getCommSubGroup().getSubGroupDesc() : "");
				spOut.put("EXPORT_LIST", i, "AMOUNT", entry.getAmount());
				spOut.put("EXPORT_LIST", i, "DEPOSIT_DATE", MKKDateTimeUtil.formatAsMKKDate(entry.getDepositDate()));
				spOut.put("EXPORT_LIST", i, "OP_DATE", MKKDateTimeUtil.formatAsMKKDate(entry.getOpDate()));
				spOut.put("EXPORT_LIST", i, "LW_BRANCH_NAME", entry.getEcBranch().getBranchName());

				// Member
				member = CacheHelper.getCacheByOid(entry.getOpStartMbrIdOid(), Member.class);
				spOut.put("EXPORT_LIST", i, "LW_MEMBER_TITLE", member != null ? member.getTitle() : "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
