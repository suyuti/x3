package tr.com.mkk.ksp.ecommodity;

import java.util.Date;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECCommClass;
import tr.com.mkk.ksp.ecommodity.orm.ECCommGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommodityType;
import tr.com.mkk.ksp.ecommodity.orm.ElusIsinEntry;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Ecommodity)
public class US06 {

	@MksService(serviceName = MksServiceEnum.ELUS_ISIN_ENTRY_CREATOR)
	public SP creator(SP orderSP) throws KSPException {

		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			ElusIsinEntry oldElusIsinEntry = null;
			if(orderSP.existsAndNotEmpty(USConstants.US_OBJID)) {
				oldElusIsinEntry = session.get(ElusIsinEntry.class, orderSP.getAsString(USConstants.US_OBJID));
				
				checkConstraint(oldElusIsinEntry, orderSP);
			}
				
			ElusIsinEntry elusIsinEntry = new ElusIsinEntry();
			if (orderSP.existsAndNotBlank(USConstants.US_BIST_CODE))
				elusIsinEntry.setBistCode(orderSP.getAsString(USConstants.US_BIST_CODE));
			
			if (orderSP.existsAndNotBlank(USConstants.US_TVS_CODE))
				elusIsinEntry.setTvsCode(orderSP.getAsString(USConstants.US_TVS_CODE));
			
			SP memberSP = USUtil.call_ACCOUNT_GET_MEMBER(orderSP.getAsString(USConstants.US_LD_MBR_CODE), "", "");
			if(!memberSP.existsAndNotBlank(USConstants.US_MBR_OID))
				throw new KSPException(ErrorConstants.OR44_errorCode, "Üye geçerli olmalıdır");
			
			String mbrStatusCode = memberSP.getAsString(KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE);
			if(StringUtils.equals(mbrStatusCode, KSPConstants.MEMBER_STATUS_CANCELED) || StringUtils.equals(mbrStatusCode, KSPConstants.MEMBER_STATUS_CLOSED))
				throw new KSPException(ErrorConstants.US113_errorCode, "Lisanslı depo işletmesinin üye statüsü iptal/kapalı olmamalıdır.");
			
			ECBranch eCBranch = USUtil.findBranchObj(orderSP.getAsString(USConstants.US_LD_MBR_CODE), orderSP.getAsString(USConstants.US_BRANCH_CODE));
			if (eCBranch == null || StringUtils.equals(USConstants.SUBE_ISLEM_DURUMU_PASIF, eCBranch.getBranchOpStat()))
				throw new KSPException(ErrorConstants.US115_errorCode, "Şube işlem durumu pasif olmamalıdır.");
			
			elusIsinEntry.setBranch(eCBranch);
			elusIsinEntry.setCfi(orderSP.getAsString(USConstants.US_CFI));
			
			String eCCommClassDesc = "";
			if (orderSP.existsAndNotBlank(USConstants.US_COMM_CLASS_OID)){	
				ECCommClass eCCommClass = session.get(ECCommClass.class, orderSP.getAsString(USConstants.US_COMM_CLASS_OID));
				eCCommClassDesc = eCCommClass.getClassDesc();
				elusIsinEntry.setCommClass(eCCommClass);
			}
			
			String eCCommGroupDesc="";
			if (orderSP.existsAndNotBlank(USConstants.US_COMM_GROUP_OID)){	
				ECCommGroup eCCommGroup = session.get(ECCommGroup.class, orderSP.getAsString(USConstants.US_COMM_GROUP_OID));
				eCCommGroupDesc=eCCommGroup.getGroupDesc();
				elusIsinEntry.setCommGroup(eCCommGroup);
			}
			
			String eCCommSubGroupDesc = "";
			if (orderSP.existsAndNotBlank(USConstants.US_COMM_SUBGROUP_OID)){	
				ECCommSubGroup eCCommSubGroup = session.get(ECCommSubGroup.class, orderSP.getAsString(USConstants.US_COMM_SUBGROUP_OID));
				eCCommSubGroupDesc = eCCommSubGroup.getSubGroupDesc();
				elusIsinEntry.setCommSubGroup(eCCommSubGroup);
			}
			
			ECCommodityType eCCommodityType = session.get(ECCommodityType.class, orderSP.getAsString(USConstants.US_COMM_TYPE_OID));
			elusIsinEntry.setCommType(eCCommodityType);
			elusIsinEntry.setDetClassCode(orderSP.getAsString(USConstants.US_SEC_TYPE_CODE));
			elusIsinEntry.setEntryMsgIdOid(orderSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			if (orderSP.existsAndNotBlank(USConstants.US_HARVERST_DATE))
				elusIsinEntry.setHarvestDate(orderSP.getAsString(USConstants.US_HARVERST_DATE));
									
			elusIsinEntry.setLastDepositDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(USConstants.LAST_DEPOSIT_DATE)));
			elusIsinEntry.setMbrIdOid(memberSP.getAsString(USConstants.US_MBR_OID));
			
			String isinDesc = String.format("%s %s %s %s %s %s %s %s %s", 
					StringUtils.trimToEmpty(USUtil.getTotalECLdwhDetail(elusIsinEntry.getMbrIdOid()).getShortName()), 
					StringUtils.trimToEmpty(eCBranch.getBranchName()), 
					StringUtils.trimToEmpty(USUtil.getSecTypeByCode(elusIsinEntry.getDetClassCode()).getAsString("SEC_TYPE_DESC")),
					StringUtils.trimToEmpty(eCCommodityType.getCommDesc()),
					StringUtils.trimToEmpty(eCCommGroupDesc),
					StringUtils.trimToEmpty(eCCommClassDesc),
					StringUtils.trimToEmpty(eCCommSubGroupDesc),
					USConstants.TVS_CODE_PLACE,
					elusIsinEntry.getLastDepositDate()!=null ? MKKDateTimeUtil.formatAsDateDot(elusIsinEntry.getLastDepositDate()):""
					);
			
			if(StringUtils.length(isinDesc) > USConstants.MAX_ISIN_DESC_LENGTH)
				throw new KSPException(ErrorConstants.US206_errorCode, "Ürün Kriter bilgileri 200 karekteri geçemez.");
			
			Date productionDate = MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(USConstants.PRODUCTION_DATE));
			if (isProductionDateValidAccordingToLastDepositDate(elusIsinEntry, productionDate))
				elusIsinEntry.setProductionDate(productionDate);

			elusIsinEntry.setIsinDesc(isinDesc);
			elusIsinEntry.setOpDate(new MKKDateTime().getDateTime());
			elusIsinEntry.setOpStat(USConstants.ILK_GIRIS);
			
			if(orderSP.existsAndNotEmpty(USConstants.US_ISIN)) {
				elusIsinEntry.setIsin(orderSP.getAsString(USConstants.US_ISIN));
				elusIsinEntry.setIsinMicOid(USUtil.getIsinMicOid(orderSP.getAsString(USConstants.US_ISIN), KSPConstants.MICS_ELUS));
			}
			
			elusIsinEntry.setOpType(oldElusIsinEntry == null ? USConstants.OP_TYPE_DEFINITION : USConstants.OP_TYPE_UPDATE);
			if (oldElusIsinEntry != null) {
				oldElusIsinEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
				elusIsinEntry.setElusIsinEntryOid(oldElusIsinEntry.getObjid());
				elusIsinEntry.setReference(oldElusIsinEntry.getReference());
				session.update(oldElusIsinEntry);
			}
			else
				elusIsinEntry.setReference(HibernateUtil.sequenceGenerator(USConstants.SEQ_ELUS_ISIN_ENTRY_REF_NO));

			if (orderSP.existsAndNotBlank(USConstants.US_ORIGIN))
				elusIsinEntry.setOrigin(orderSP.getAsString(USConstants.US_ORIGIN));
			
			session.save(elusIsinEntry);
			session.flush();

			orderSP.put(USConstants.US_REFERENCE, elusIsinEntry.getReference());
			spOut.put(USConstants.US_REFERENCE, elusIsinEntry.getReference());
			USUtil.makeNotification(orderSP, orderSP.getAsString(USConstants.US_ORDER_INDEX), ErrorConstants._0000_errorCode, "", true);
		}
		catch (Exception e) {
			USUtil.makeNotification(orderSP, orderSP.getAsString(USConstants.US_ORDER_INDEX), new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	protected void checkConstraint(ElusIsinEntry oldElusIsinEntry, SP orderSP) throws KSPException {
		try {
			if(StringUtils.isNotBlank(oldElusIsinEntry.getMbrIdOid())&& !StringUtils.equals(HibernateUtil.getSession().get(Member.class,oldElusIsinEntry.getMbrIdOid()).getMbrId(), orderSP.getAsString(USConstants.US_LD_MBR_CODE)))
				throw new KSPException(ErrorConstants.US102_errorCode, "LD Üye Kodu alanı güncellenemez! ", new String[] {orderSP.getAsString(USConstants.US_LD_MBR_CODE)});		
			if(StringUtils.isNotBlank(oldElusIsinEntry.getIsin()) && !StringUtils.equals(oldElusIsinEntry.getIsin(), orderSP.getAsString(USConstants.US_ISIN)))
				throw new KSPException(ErrorConstants.US102_errorCode, "ISIN alanı güncellenemez! ", new String[] {orderSP.getAsString(USConstants.US_ISIN)});
			if(StringUtils.isNotBlank(oldElusIsinEntry.getBistCode()) && !StringUtils.equals(oldElusIsinEntry.getBistCode(), orderSP.getAsString(USConstants.US_BIST_CODE)))
				throw new KSPException(ErrorConstants.US102_errorCode, "BIST_CODE alanı güncellenemez! ", new String[] {orderSP.getAsString(USConstants.US_BIST_CODE)});
			if(StringUtils.isNotBlank(oldElusIsinEntry.getTvsCode()) && !StringUtils.equals(oldElusIsinEntry.getTvsCode(), orderSP.getAsString(USConstants.US_TVS_CODE)))
				throw new KSPException(ErrorConstants.US102_errorCode, "TVS_CODE alanı güncellenemez! ", new String[] {orderSP.getAsString(USConstants.US_TVS_CODE)});
			if(StringUtils.isNotBlank(oldElusIsinEntry.getHarvestDate()) && !StringUtils.equals(oldElusIsinEntry.getHarvestDate(), orderSP.getAsString(USConstants.US_HARVERST_DATE)))
				throw new KSPException(ErrorConstants.US102_errorCode, "HASAT DÖNEMİ alanı güncellenemez! ", new String[] {orderSP.getAsString(USConstants.US_HARVERST_DATE)});
			if(StringUtils.isNotBlank(oldElusIsinEntry.getDetClassCode()) && !StringUtils.equals(oldElusIsinEntry.getDetClassCode(), orderSP.getAsString(USConstants.US_SEC_TYPE_CODE)))
				throw new KSPException(ErrorConstants.US102_errorCode, "Ürün tipi alanı güncellenemez! ", new String[] {orderSP.getAsString(USConstants.US_SEC_TYPE_CODE)});
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
	}

	private boolean isProductionDateValidAccordingToLastDepositDate(ElusIsinEntry elusIsinEntry, Date productionDate) throws KSPException {
		try {

			Map<String, String> secTypeDateMap = CacheUtil.getGeneralParamValueAsList(USConstants.US06_SEC_TYPE_DATE).stream()
			        .map(s -> s.split("/"))
			        .collect(Collectors.toMap(a -> a[0].trim(), a -> a[1].trim()));

			if (secTypeDateMap.containsKey(elusIsinEntry.getDetClassCode())) {
				int monthsCount = Integer.parseInt(secTypeDateMap.get(elusIsinEntry.getDetClassCode()));
				if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(productionDate),new MKKDateTime(elusIsinEntry.getLastDepositDate())) || MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addMonths(new MKKDateTime(productionDate), monthsCount), new MKKDateTime(elusIsinEntry.getLastDepositDate())))
					throw new KSPException(ErrorConstants.US321_errorCode, "Son Depolama Tarihi, Bakanlık tarafından belirlenen süreyi geçemez.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return true;

	}
	
}
