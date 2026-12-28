package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ElusIsinEntry;
import tr.com.mkk.ksp.member.orm.Member;

public class US08AU extends AuroraScreenUI {
	
	/**
	 * ELUS_ISIN_ENTRY onay/iptal Service: MKK_US08_ELUS_ISIN_ENTRY_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US08_ELUS_ISIN_ENTRY_PROCESS)
	 public static CSBag entryProcess(CSBag inBag) throws CSException {
			CSBag outBag = new CSBag();
			SP messageSP = null;
			String purpose;
			try {
				String organization = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
				boolean isMkk = organization.equals(KSPConstants.MKK_CODE);

				SP isinDetSP = new SP();
				isinDetSP.setServiceName(MksServiceEnum.ELUS_ISIN_ENTRY_APPROVE);
				if (inBag.get(KSPParameterConstants.PARAM_KEY_PROCESS_TYPE).toString().equals(USConstants.PROCESS_CANCEL)) {
					purpose = isMkk ? USConstants.PURPOSE_MKK_CANCEL_ELUS_ISIN_ENTRY : USConstants.PURPOSE_CANCEL_ELUS_ISIN_ENTRY;
					isinDetSP.setServiceName(MksServiceEnum.ELUS_ISIN_ENTRY_CANCEL);
				}
				else
					purpose = isMkk ? USConstants.PURPOSE_MKK_APPROVE_ELUS_ISIN_ENTRY : USConstants.PURPOSE_APPROVE_ELUS_ISIN_ENTRY;

				messageSP = createMessage(inBag, KSPConstants.ELUS, purpose);

				String organizationOid = new MemberModel().findByMbrId(organization).getObjid();
				boolean privalageForMo = getPrivalage(organizationOid,USConstants.PURPOSE_MKK_APPROVE_ELUS_ISIN_ENTRY_FOR_MO);
				boolean privalageForMg = getPrivalage(organizationOid,USConstants.PURPOSE_MKK_APPROVE_ELUS_ISIN_ENTRY_FOR_MG);
				
				String messageId = messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);

				isinDetSP = isinDetSP.putAll(messageSP);
				int selectIndex = 0;

				String opStat = "";
				StringBuilder errMsg = new StringBuilder();

				for (int i = 0; i < inBag.getSize(KSPParameterConstants.PARAM_KEY_LIST); i++) {
					try {
						if (StringUtils.equals(inBag.get(KSPParameterConstants.PARAM_KEY_LIST, i, KSPParameterConstants.PARAM_KEY_SELECT).toString(), "1")) {

							opStat = inBag.get(KSPParameterConstants.PARAM_KEY_LIST, i, USConstants.US_OP_STAT).toString();
							selectIndex++;
							isinDetSP.put(USConstants.US_ORDER_INDEX, selectIndex);
							isinDetSP.put(USConstants.US_OBJID, inBag.get(KSPParameterConstants.PARAM_KEY_LIST, i, USConstants.US_OBJID).toString());

							if (isMkk && (StringUtils.equals(opStat, USConstants.MKK_ILK_GIRIS) && !privalageForMg))
								throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");

							if (isMkk && (StringUtils.equals(opStat, USConstants.MKK_ILK_ONAY) && !privalageForMo))
								throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");

							isinDetSP.put(USConstants.US_OP_STAT, opStat);

							isinDetSP.put(USConstants.US_REFERENCE, inBag.get(KSPParameterConstants.PARAM_KEY_LIST, i, USConstants.US_REFERENCE).toString());
							if (inBag.get(KSPParameterConstants.PARAM_KEY_PROCESS_TYPE).toString().equals(USConstants.PROCESS_CANCEL)
							        && StringUtils.isBlank(inBag.get(KSPParameterConstants.PARAM_KEY_LIST, i, USConstants.US_REFUSE_REASON).toString()))
								ExceptionHandler.throwCSException("RED/İPTAL işleminde [ İADE İÇİN AÇIKLAMA ] girişi yapılması gerekmektedir.");

							isinDetSP.put(USConstants.US_REFUSE_REASON, inBag.get(KSPParameterConstants.PARAM_KEY_LIST, i, USConstants.US_REFUSE_REASON).toString());

							ServiceExecuter.executeInNewTx(isinDetSP);

						}
					}
					catch (Exception e) {
						errMsg.append("\n" + (i + 1) + ". kayıt hata aldı. Hata: " + e.getLocalizedMessage());
					}
				}

				if (selectIndex == 0)
					ExceptionHandler.throwCSException(USConstants.SELECT_CHECK_MESSAGE);
				SPUtil.copyCSBagIntoSP(inBag, messageSP);
				USUtil.makeNotification(messageSP, "1", ErrorConstants._0000_errorCode, "", false);

				if (!StringUtils.isEmpty(errMsg))
					createScreenMessage(outBag, "Mesajınız " + messageId + " Referans Numarası ile Kaydedilmiştir. \n" + errMsg.toString());
				else
					createSuccessScreenMessage(outBag, messageId);
			}
			catch (Exception e) {
				if(messageSP != null) {
					try {
						SPUtil.copyCSBagIntoSP(inBag, messageSP);
						USUtil.makeNotification(messageSP, "1", new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
					}
					catch (KSPException e1) {
						handleException(e1);
					}
				}
				handleException(e);
			}
	
			return outBag;
	}
	
	
	
	public static boolean getPrivalage(String organizationOid, String purpose) throws CSException {
		SP privalageSP = new SP();
		boolean privalage = false;
		try {
			privalageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privalageSP.put("USER_CODE", getSessionParamValue(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE));
			privalageSP.put("MSG_TYPE", KSPConstants.ELUS);
			privalageSP.put("MSG_PURPOSE", purpose);
			privalageSP.put("MBR_ID_OID", organizationOid);
			privalageSP = ServiceExecuter.executeInNewTx(privalageSP);
			if (privalageSP.existsKey("AUTH_ID_OID"))
				privalage = true;
		}
		catch (Exception e) {
			handleException(e);
		}
		return privalage;
	}



	/**
	 * ELUS_ISIN_ENTRY Listeleme Service: MKK_US08_ELUS_ISIN_ENTRY_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US08_ELUS_ISIN_ENTRY_LIST)
	 public static CSBag entryList(CSBag inBag) throws CSException {
			CSBag outBag = new CSBag();
			String purpose;
			String opType = USConstants.OP_TYPE_DEFINITION;
			try {
				Session session = HibernateUtil.getSession();
				List<String> opStatList = new ArrayList<>();
				String organization = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
				boolean isMkk = organization.equals(KSPConstants.MKK_CODE);
				
				if (isMkk) {
					opStatList.add(USConstants.MKK_ILK_GIRIS);
					opStatList.add(USConstants.MKK_ILK_ONAY);

				}else {
					opStatList.add(USConstants.ILK_GIRIS);
					opStatList.add(USConstants.ILK_ONAY);
					inBag.put(USConstants.US_LD_MBR_CODE,organization);
				}
				
				if(!inBag.get("OP_TYPE").toString().equals(opType))
					opType = USConstants.OP_TYPE_UPDATE;
				
				purpose = isMkk ? USConstants.PURPOSE_MKK_LIST_ELUS_ISIN_ENTRY : USConstants.PURPOSE_LIST_ELUS_ISIN_ENTRY;
				createMessage(inBag, KSPConstants.ELUS, purpose);
			
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select e, m.receivedDate from ElusIsinEntry e, Message m where ");
				queryBuilder.append(" e.opType=:opType and e.opStat in(:opStat) ");
				queryBuilder.append(" and e.entryMsgIdOid = m.objid ");

				
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_LD_MBR_CODE).toString()))
					queryBuilder.append(" and e.mbrIdOid=:mbrIdOid");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_BRANCH_CODE).toString()))
					queryBuilder.append(" and e.branch.branchCode=:branchCode");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_COMM_TYPE_OID).toString()))
					queryBuilder.append(" and e.commType.objid=:commTypeOid");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_COMM_CLASS_OID).toString()))
					queryBuilder.append(" and e.commClass.objid=:commClassOid");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_COMM_GROUP_OID).toString()))
					queryBuilder.append(" and e.commGroup.objid=:commGroupOid");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_HARVERST_DATE).toString()))
					queryBuilder.append(" and e.harvestDate=:harvestDate");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_ORIGIN).toString()))
					queryBuilder.append(" and e.origin=:origin");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_SEC_TYPE_CODE).toString()))
					queryBuilder.append(" and e.detClassCode=:secTypeCode");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_ENTRY_START_DATE).toString()))
					queryBuilder.append(" and m.receivedDate>=:startDate");
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_ENTRY_END_DATE).toString()))
					queryBuilder.append(" and m.receivedDate<=:endDate");
				
				queryBuilder.append(" order by e.reference ");
				
				@SuppressWarnings("unchecked")
				Query<Object[]> query = session.createQuery(queryBuilder.toString());
				
				query.setParameter("opType", opType);
				query.setParameterList("opStat", opStatList);

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_LD_MBR_CODE).toString()))
					query.setParameter("mbrIdOid", new MemberModel().findByMbrId(inBag.get(USConstants.US_LD_MBR_CODE).toString()).getObjid());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_BRANCH_CODE).toString()))
					query.setParameter("branchCode", inBag.get(USConstants.US_BRANCH_CODE).toString());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_COMM_TYPE_OID).toString()))
					query.setParameter("commTypeOid", inBag.get(USConstants.US_COMM_TYPE_OID).toString());
				
				if(StringUtils.isNotBlank(inBag.get(USConstants.US_COMM_CLASS_OID).toString()))
					query.setParameter("commClassOid", inBag.get(USConstants.US_COMM_CLASS_OID).toString());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_COMM_GROUP_OID).toString()))
					query.setParameter("commGroupOid", inBag.get(USConstants.US_COMM_GROUP_OID).toString());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_HARVERST_DATE).toString()))
					query.setParameter("harvestDate", inBag.get(USConstants.US_HARVERST_DATE).toString());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_ORIGIN).toString()))
					query.setParameter("origin", inBag.get(USConstants.US_ORIGIN).toString());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_SEC_TYPE_CODE).toString()))
					query.setParameter("secTypeCode", inBag.get(USConstants.US_SEC_TYPE_CODE).toString());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_ENTRY_START_DATE).toString()))
					query.setParameter("startDate", inBag.get(USConstants.US_ENTRY_START_DATE).toString());

				if(StringUtils.isNotBlank(inBag.get(USConstants.US_ENTRY_END_DATE).toString()))
					query.setParameter("endDate", inBag.get(USConstants.US_ENTRY_END_DATE).toString());


				List<Object[]> list = query.list();
				
				ElusIsinEntry entry;
				String receivedDate;
				for(int i=0;i<list.size();i++) {
					entry = (ElusIsinEntry)list.get(i)[0];
					receivedDate=(String)list.get(i)[1];
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_OBJID, entry.getObjid());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_OP_STAT, entry.getOpStat());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_LDMEMBER, session.get(Member.class,entry.getMbrIdOid()).getMbrId());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_BRANCH, entry.getBranch().getBranchCode());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_ISIN, entry.getIsin());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_CFI, entry.getCfi());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_BIST_CODE, entry.getBistCode());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_TVS_CODE, entry.getTvsCode());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_ISIN_DESC, entry.getIsinDesc());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_SEC_CLASS_CODE, KSPConstants.SECURITY_CLASS_CODE_EUS);
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_SEC_TYPE_CODE, entry.getDetClassCode());
					
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_TYPE_OID, entry.getCommType()!=null?entry.getCommType().getObjid():"");
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_GROUP_OID, entry.getCommGroup()!=null?entry.getCommGroup().getObjid():"");
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_CLASS_OID, entry.getCommClass()!=null?entry.getCommClass().getObjid():"");
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_SUBGROUP_OID, entry.getCommSubGroup()!=null?entry.getCommSubGroup().getObjid():"");

					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_TYPE, entry.getCommType()!=null?entry.getCommType().getCommDesc():"");
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_GROUP, entry.getCommGroup()!=null?entry.getCommGroup().getGroupDesc():"");
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_CLASS, entry.getCommClass()!=null?entry.getCommClass().getClassDesc():"");
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_COMM_SUBGROUP, entry.getCommSubGroup()!=null?entry.getCommSubGroup().getSubGroupDesc():"");
					outBag.put(PARAM_KEY_LIST, i, USConstants.LAST_DEPOSIT_DATE, MKKDateTimeUtil.formatAsMKKDate(entry.getLastDepositDate()));
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_HARVERST_DATE, entry.getHarvestDate());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_ORIGIN, entry.getOrigin());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_REFERENCE, entry.getReference());
					outBag.put(PARAM_KEY_LIST, i,USConstants.US_REFUSE_REASON, entry.getRefuseReason());

					outBag.put(PARAM_KEY_LIST, i,USConstants.US_ENTRY_DATE, receivedDate);

					HibernateUtil.evict(entry);
				}

			}
			catch (Exception e) {
				handleException(e);
			}
	
			return outBag;
	}
	

}
