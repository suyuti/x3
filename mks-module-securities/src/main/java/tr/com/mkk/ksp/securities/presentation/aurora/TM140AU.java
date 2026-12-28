package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPITAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CROWD_FUNDING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPORT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_OF_SALE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_KAP_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MATURITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MATURITY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NUMBER_OF_COUPONS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NUMBER_OF_INSTALLMENTS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALE_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECURITY_ENTRY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CREATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EXPORT_DATE;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.SecurityEntry;

@Component(name = MksComponent.Securities)
public class TM140AU extends AuroraScreenUI implements KSPConstants   {
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM140_GET_SECURITY_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM140_GET_SECURITY_ENTRY_LIST)
	public static CSBag getSecurityEntryList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String isinStr = inBag.get(PARAM_KEY_ISIN).toString();
			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			
			String expDateStr = inBag.get(PARAM_KEY_EXPORT_DATE).toString();
			String creationDateStr = inBag.get(PARAM_KEY_CREATION_DATE).toString();
			if(StringUtils.isNotBlank(creationDateStr)) {
				MKKDateTime creationDate = new MKKDateTime(creationDateStr);
				MKKDateTime today = new MKKDateTime(true);
				if (MKKDateTimeUtil.isAfterDate(creationDate, today)) 
					ExceptionHandler.throwCSException("Tarih bilgisi, güncel tarihten büyük olamaz.");
			}
			
			else if(StringUtils.isBlank(creationDateStr) && StringUtils.isBlank(expDateStr))
				ExceptionHandler.throwCSException("İhraç tarihi veya tarih alanından biri seçilmelidir.");
				

			if(StringUtils.isNotBlank(isinStr)) {
				Isin isin = SecuritiesUtil._getIsin(isinStr, "");
				if (isin == null) 
					ExceptionHandler.throwCSException("ISIN kodu tanımlı olmalıdır.");			
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select se, m                                         ");
			queryBuilder.append("    from SecurityEntry se, Member m                    ");
			queryBuilder.append("   where se.isFromKap = 'Y'                            ");
			queryBuilder.append("     and m.objid = se.mbrIdOid                         ");
			
			if(StringUtils.isNotBlank(creationDateStr))
				queryBuilder.append(" and trunc(se.creationDate) = trunc(:creationDate) ");
			
			if(StringUtils.isNotBlank(expDateStr))
				queryBuilder.append(" and se.exportDate = :exportDate 					");
			
			if(StringUtils.isNotBlank(isinStr))
				queryBuilder.append(" and se.isin =: isin                               ");
			
			if(StringUtils.isNotBlank(mbrId))
				queryBuilder.append(" and m.mbrId =: mbrId                              ");
			
			Session session = HibernateUtil.getSession();
			Query<Object[]> query  = session.createQuery(queryBuilder.toString());
			
			if(StringUtils.isNotBlank(creationDateStr))
				query.setParameter(QUERY_PARAM_CREATION_DATE, MKKDateTimeUtil.parseAsDate(creationDateStr, MKKDateTimeFormat.MKKDate));
			
			if(StringUtils.isNotBlank(expDateStr))
				query.setParameter(QUERY_PARAM_EXPORT_DATE, MKKDateTimeUtil.parseAsDate(expDateStr, MKKDateTimeFormat.MKKDate));
			
			if(StringUtils.isNotBlank(isinStr))
				query.setParameter(QUERY_PARAM_ISIN, isinStr);
			
			if(StringUtils.isNotBlank(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			
			List<Object[]> resultList = query.list();
			if(resultList.isEmpty()) {
				createScreenMessage(outBag, "İlgili bilgilere ait Security Entry kaydı bulunmamaktadır.");
				return outBag;
			}
			
			int index = 0;
			SP secTypeSP = new SP();
			for (Object[] rowData : resultList) {
				
				SecurityEntry securityEntry = (SecurityEntry) rowData[0];
				Member member = (Member) rowData[1];
				
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_OBJID, securityEntry.getObjid());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_CHECK, securityEntry.getIsKapCheck());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_MBR_ID,  member.getMbrId());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_ISIN,  securityEntry.getIsin());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_MEMBER_TITLE,  member.getTitle());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_CREATION_DATE, MKKDateTimeUtil.formatAsMKKDate(securityEntry.getCreationDate()));
				
				if(StringUtils.isNotBlank(securityEntry.getDetClassCode())) {
					secTypeSP.setServiceName(MksServiceEnum.SEC_GET_SEC_TYPE);
					secTypeSP.put(PARAM_KEY_SEC_CODE, securityEntry.getDetClassCode());
					SP secTypeResultSP = ServiceExecuter.execute(secTypeSP);				
					outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_SEC_TYPE_DESC, secTypeResultSP.getAsString(PARAM_KEY_SEC_TYPE_DESC));					
				}
				
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_CFI, securityEntry.getCfi());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_MATURITY, securityEntry.getVadesi());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_MATURITY_START_DATE, securityEntry.getMaturityStartDate());
				
				if(securityEntry.getExportDate()!=null)
					outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_EXPORT_DATE, MKKDateTimeUtil.formatAsMKKDate(securityEntry.getExportDate()));
				
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_SALE_PLACE, securityEntry.getSalePlace());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_FROM_OF_SALE, securityEntry.getSatisSekli());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_CAPITAL, securityEntry.getCapital().toString());
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_CROWD_FUNDING, securityEntry.getKitleFonlama());
				
				if(securityEntry.getKuponSayisi()!=null)
					outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_NUMBER_OF_COUPONS, securityEntry.getKuponSayisi().toString());
				
				outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_PAYMENT_TYPE, securityEntry.getOdemeTuru());
				
				if(securityEntry.getTaksitSayisi()!=null)
					outBag.put(PARAM_KEY_SECURITY_ENTRY_LIST, index, PARAM_KEY_NUMBER_OF_INSTALLMENTS, securityEntry.getTaksitSayisi().toString());

				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
	
		return outBag;
	}
	
	
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM140_UPDATE_SECURITY_ENTRY_FOR_IS_KAP_CHECK)
	public static CSBag updateSecurityEntryForIsKapCheck(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		List<String> securityEntryObjidForIsKapCheckTrueList = new ArrayList<>();
		List<String> securityEntryObjidForIsKapCheckFalseList = new ArrayList<>();
		try {
			SP messageSP  = createMessage(inBag, KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_TM140_IS_KAP_CHECK);
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_SECURITY_ENTRY_LIST); i++) {
				if (inBag.get(PARAM_KEY_SECURITY_ENTRY_LIST, i, PARAM_KEY_CHECK).toBoolean())
					securityEntryObjidForIsKapCheckTrueList.add(inBag.get(PARAM_KEY_SECURITY_ENTRY_LIST, i, PARAM_KEY_OBJID).toString());
				else
					securityEntryObjidForIsKapCheckFalseList.add(inBag.get(PARAM_KEY_SECURITY_ENTRY_LIST, i, PARAM_KEY_OBJID).toString());
			}
			
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM140_UPDATE_SECURITY_ENTRY_FOR_IS_KAP_CHECK);
			
			if(!securityEntryObjidForIsKapCheckTrueList.isEmpty()) {
				serviceSP.putObject(PARAM_KEY_OBJID_LIST, securityEntryObjidForIsKapCheckTrueList);
				serviceSP.put(PARAM_KEY_IS_KAP_CHECK, true);
				ServiceExecuter.execute(serviceSP);				
			}
			
			if(!securityEntryObjidForIsKapCheckFalseList.isEmpty()) {
				serviceSP.putObject(PARAM_KEY_OBJID_LIST, securityEntryObjidForIsKapCheckFalseList);
				serviceSP.put(PARAM_KEY_IS_KAP_CHECK, false);
				ServiceExecuter.execute(serviceSP);				
			}
			
			createSuccessScreenMessage(outBag, messageSP.getAsString(MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
}
