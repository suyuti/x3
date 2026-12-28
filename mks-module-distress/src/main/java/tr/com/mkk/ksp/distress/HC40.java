package tr.com.mkk.ksp.distress;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALACAK_TUTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BILDIREN_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOR_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOSYA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HACIZ_NEDENI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YATIRIMCI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_DATE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressOnlineConformity;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Distress)
public class HC40 {

	/**
	 * Processes Dist Online Conformities Records on 12:00
	 * 
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=6520872
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DISTRESS_HC40_MAKE_ONLINE_CONFORMITY_1200)
	public SP processMakeOnlineConformity1200(SP spIn) throws KSPException {
		SP spOut = new SP();
		int orderSum = 0;
		try {

			orderSum = HC40.processOnlineConformities(spIn.getAsStringNotFound(PARAM_KEY_DATE), spIn.getAsString(PARAM_KEY_MESSAGE_OID), false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return spOut;
	}
	
	/**
	 * Processes Dist Online Conformities Records
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static int processOnlineConformities(String date, String messageOid, boolean isHC42) throws KSPException {
		int orderSum = 0;
		try {
			String today = new MKKDateTime(true).toDateString();
			
			if (!SettlementCalendarUtil.isSettlementDateDefined(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI))
				return orderSum;
				
			String settBefore = StringUtils.isNotEmpty(date) ? date : SettlementCalendarUtil.getSettlementDateFirstBefore(today, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT /*+index(distresson0_ I_DIST_ONLINE_CONF_DOR_ACC_OID)*/ doc.objid ");
			queryBuilder.append("  FROM DIST_ONLINE_CONFORMITIES doc, DORMANT_ACCOUNTS da                 ");
			queryBuilder.append(" WHERE doc.RECORD_STATUS   = 'A'                                     	  ");
			queryBuilder.append("   AND da.RECORD_STATUS    = 'A'                                         ");
			queryBuilder.append("   AND doc.REC_STAT        = 'A'                                         ");
			queryBuilder.append("   AND doc.DOR_ACC_OID     = da.OBJID                                    ");
			queryBuilder.append("   AND TRUNC(da.OP_DATE)  <= TO_DATE(:opDate, 'yyyyMMdd')  			  ");
			if(isHC42)
				queryBuilder.append(" AND doc.OP_STAT NOT IN ('OG', 'HC')		                          ");
			else
				queryBuilder.append(" AND doc.OP_STAT     IN ('MT', 'MG', 'MR')                           ");
			
			NativeQuery<String> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_DATE, settBefore);
			
			List<String> docOidList = query.list();
			
			if (!docOidList.isEmpty()) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.DISTRESS_AUTO_APPROVE_DIST_ONLINE_CONFORMITY);
				serviceSP.put(PARAM_KEY_MESSAGE_OID, messageOid);

				for (String docOid : docOidList) {
					orderSum++;

					serviceSP.put(PARAM_KEY_DOC_OID, docOid);
					ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return orderSum;
	}
	
	@MksService(serviceName = MksServiceEnum.DISTRESS_AUTO_APPROVE_DIST_ONLINE_CONFORMITY)
	public SP processOnlineConformity(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			String docOid     = spIn.getAsString(PARAM_KEY_DOC_OID);
			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String logPrefix  = String.format("processOnlineConformity >> docOid [ %s ] : ", docOid);
					
			DistressOnlineConformity doc = session.get(DistressOnlineConformity.class, docOid);

			EntityUtil.lockObjectWithNoWait(doc);
			
			if (doc.getRecStat().equals(KSPConstants.PASSIVE)) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + " kayıt pasif durumda olduğundan işlem yapılmadı");
				return spOut;
			}
			
			doc.setRecStat(KSPConstants.PASSIVE);
			session.update(doc);

			SP conformityLogSP  = new SP();
			conformityLogSP.setServiceName(MksServiceEnum.HC_GET_ONLINE_CONFORMITY_LOG);
			conformityLogSP.put(PARAM_KEY_DOC_OID, doc.getObjid());
			conformityLogSP = ServiceExecuter.execute(conformityLogSP);
			
			String oldOpStat = "";
			String beforeOldOpStat = "";
			if (conformityLogSP.existsKey(PARAM_KEY_OP_STAT)) {
				oldOpStat = conformityLogSP.getAsString(PARAM_KEY_OP_STAT);
				beforeOldOpStat = conformityLogSP.getAsStringNotFound(PARAM_KEY_OLD_OP_STAT);
			}
			else {
				MkkLogger.log(MkkLevel.INFO, logPrefix + " log kaydı bulunamadı");
				return spOut;
			}
			
			String docAccOid = "";
			if (oldOpStat.equals(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_APPROVE) || beforeOldOpStat.equals(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_APPROVE)) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + " hesap hareketsizlestirme servisi cagrildi!");
				
				docAccOid = callAccountDormantAccountsEntry(docOid, messageOid);
			}

			DistressOnlineConformity docMG = createOGRecord(doc, docAccOid, messageOid);

			createInfoMessage(docMG);
			
			MkkLogger.log(MkkLevel.INFO, logPrefix + "başarıyla işlendi");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	/**
	 * Calls HC_CALL_ACCOUNT_DORMANT_ACCOUNTS_ENTRY service
	 * 
	 * @param docOid
	 * @param messageOid
	 * @return
	 * @throws KSPException
	 */
	private static String callAccountDormantAccountsEntry(String docOid, String messageOid) throws KSPException {
		SP dorAcc = new SP();
		dorAcc.setServiceName(MksServiceEnum.HC_CALL_ACCOUNT_DORMANT_ACCOUNTS_ENTRY);
		dorAcc.put(PARAM_KEY_DOC_OID		 , docOid);
		dorAcc.put(PARAM_KEY_MESSAGE_OID	 , messageOid);
		dorAcc.put(PARAM_KEY_SENDER_MEMBER	 , KSPConstants.MKK_CODE);
		dorAcc.put(PARAM_KEY_SENDER			 , KSPConstants.MKK_BATCH_USER);
		dorAcc.put(PARAM_KEY_SENDER_REFERENCE, "");
		
		return ServiceExecuter.execute(dorAcc).getAsStringNotFound(PARAM_KEY_DOR_ACC_OID);
	}
	
	/**
	 * Creates new DistressOnlineConformity with OG status
	 * 
	 * @param doc
	 * @param dorAccOid
	 * @param messageOid
	 * @return
	 * @throws DaoException
	 */
	private static DistressOnlineConformity createOGRecord(DistressOnlineConformity doc, String dorAccOid, String messageOid) throws DaoException {
		DistressOnlineConformity docOG = new DistressOnlineConformity();
		docOG.setInvRegNoOid(doc.getInvRegNoOid());
		docOG.setMbrIdOid(doc.getMbrIdOid());
		docOG.setCsdAccIdOid(doc.getCsdAccIdOid());
		docOG.setDorAccOid(doc.getDorAccOid());
		docOG.setExecutiveOffice(doc.getExecutiveOffice());
		docOG.setFileNo(doc.getFileNo());
		docOG.setReason(doc.getReason());
		docOG.setCreditAmount(doc.getCreditAmount());
		docOG.setElectronicDistressRequestOid(doc.getElectronicDistressRequestOid());
		docOG.setNewDorAccOid(dorAccOid);
		docOG.setMsgIdOid(messageOid);
		docOG.setRecStat(KSPConstants.ACTIVE);
		docOG.setRecDate(new MKKDateTime().getDateTime());
		docOG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);
		docOG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
		docOG.setDistType(doc.getDistType());

		Session session = HibernateUtil.getSession();
		session.save(docOG);
		session.flush();
		
		return docOG;
	}
	
	/**
	 * Creates User Info Messages 
	 * 
	 * @param doc
	 * @throws KSPException
	 */
	private void createInfoMessage(DistressOnlineConformity doc) throws KSPException {
		String memberID		 = "";
		String investorName  = "";
		String investorRegNo = "";
		String investorAccNo = "";
		
		if (doc.getMbrIdOid() != null)
			memberID = DistressUtil.call_ACCOUNT_GET_MEMBER(null, doc.getMbrIdOid()).getAsStringNotFound(PARAM_KEY_MBR_ID);
		
		if (doc.getCsdAccIdOid() != null)
			investorAccNo = DistressUtil.getAccountSP(doc.getCsdAccIdOid()).getAsStringNotFound(PARAM_KEY_ACC_NO);
		
		if (doc.getInvRegNoOid() != null) {
			SP investorSP = DistressUtil.getInvestorByOid(doc.getInvRegNoOid(), KSPConstants.HEPSI);
			
			if (investorSP.existsAndNotBlank(PARAM_KEY_FIRST_NAME))
				investorName = investorSP.getAsString(PARAM_KEY_FIRST_NAME) + " " + investorSP.getAsString(PARAM_KEY_LAST_NAME);
			else
				investorName = investorSP.getAsString(PARAM_KEY_TITLE);
		
			investorRegNo = investorSP.getAsString(PARAM_KEY_REG_NO);
		}
		
		SP infoMessage = new SP();
		infoMessage.put(PARAM_KEY_UYE_KODU		, memberID);
		infoMessage.put(PARAM_KEY_YATIRIMCI		, investorName);
		infoMessage.put(PARAM_KEY_SICIL_NO 		, investorRegNo);
		infoMessage.put(PARAM_KEY_HESAP_NO		, investorAccNo);
		infoMessage.put(PARAM_KEY_BILDIREN_KURUM, doc.getExecutiveOffice());
		infoMessage.put(PARAM_KEY_DOSYA_NO		, doc.getFileNo());
		infoMessage.put(PARAM_KEY_HACIZ_NEDENI	, doc.getReason());
		infoMessage.put(PARAM_KEY_ALACAK_TUTARI	, doc.getCreditAmount().toString());
		infoMessage.put(PARAM_KEY_SENDER		, KSPConstants.MKK_BATCH_USER);
		infoMessage.put(PARAM_KEY_MSG_SUBJECT	, "İŞLEM DURUM BİLDİRİMİ");
		infoMessage.setServiceName(MksServiceEnum.HC_MAKE_MKK_DISTRESS_CONFORMITY_BY_HC34);
		
		ServiceExecuter.execute(infoMessage);
	}
	
}