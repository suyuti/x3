package tr.com.mkk.ksp.notification.presentation.aurora;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.internal.BSConstants;

public class BS60AU extends AuroraScreenUI {

	private static Map<String, String> mbrIssueClassMap = new HashMap<>();

	static {
		mbrIssueClassMap.put("STOCK", "STOCK");
		mbrIssueClassMap.put("VDK", "VDK");
		mbrIssueClassMap.put("VR", "VARANT");
		mbrIssueClassMap.put("DIBS", "DIBS");
		mbrIssueClassMap.put("OTHER", "OTHER");
		mbrIssueClassMap.put("ELUS", "ELUS");
		mbrIssueClassMap.put("DBA", "DBA");
		mbrIssueClassMap.put("YYF", "YYF");
		mbrIssueClassMap.put("TEST", "TEST");
		mbrIssueClassMap.put("YF", "MUTUAL_FUND");
		mbrIssueClassMap.put("BYF", "EXCHANGE_FUND_INVESTMENT");
		mbrIssueClassMap.put("OSBA", "PRIVATE_SEC_DEBT_TOOL");
	}

	/**
	 * Service Name : MKK_GET_MEMBER_ADDRESS_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_MEMBER_ADDRESS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_MEMBER_ADDRESS_LIST)
 public static CSBag getMemberEmailAddressList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String memberClass = inBag.get("MEMBER_CLASS").toString();
			String memberType = inBag.get("MEMBER_TYPE").toString();
			String exportType = inBag.get("EXPORT_TYPE").toString();
			boolean isOnlineIntMembers = inBag.get("IS_ONLINE_INT_MEMBERS").toBoolean();
			
			if (!memberClass.equals(KSPConstants.IHRACCI))
				exportType = "";

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT M.MBR_ID, M.TITLE, MAC.EMAIL ");
			queryBuilder.append("  FROM FAZ1ADM2.MEMBERS M, FAZ1ADM2.MBR_AUTH_CONTACTS MAC, FAZ1ADM2.MEMBER_TYPES T, FAZ1ADM2.MEMBER_CLASSES C, FAZ1ADM2.MBR_ISSUE_CLASS IC, ");
			queryBuilder.append("       FAZ1ADM2.MEMBER_STATUSES MS, FAZ1ADM2.MEMBER_STATUSES_DESC MSD");
			queryBuilder.append(" WHERE M.MBR_TYPE_CODE_OID  = T.OBJID  ");
			queryBuilder.append("   AND M.MBR_CLASS_CODE_OID = C.OBJID");
			queryBuilder.append("   AND MAC.MBR_ID_OID 		 = M.OBJID");
			queryBuilder.append("   AND IC.MBR_ID_OID 	     = M.OBJID");
			queryBuilder.append("   AND MS.OBJID	 	     = M.MBR_STATUS_CODE_OID");
			queryBuilder.append("   AND MSD.OBJID	 	     = M.MBR_STATUSES_DESC_CODE_OID");
			queryBuilder.append("   AND M.RECORD_STATUS      = 'A' ");
			queryBuilder.append("   AND T.RECORD_STATUS      = 'A' ");
			queryBuilder.append("   AND C.RECORD_STATUS      = 'A' ");
			queryBuilder.append("   AND MS.RECORD_STATUS     = 'A' ");
			queryBuilder.append("   AND MSD.RECORD_STATUS    = 'A' ");
			queryBuilder.append("   AND MAC.RECORD_STATUS    = 'A' ");
			queryBuilder.append("   AND IC.RECORD_STATUS     = 'A' ");
			queryBuilder.append("   AND MAC.OP_STAT		     = 'ON'");
			queryBuilder.append("   AND M.MBR_OP_STAT 		 = 'N'");
			queryBuilder.append("   AND NVL(MAC.COMMUNICATION_TYPE,'IY') = 'IY'");
			queryBuilder.append("   AND (MS.MBR_STATUS_CODE = '21' OR (MS.MBR_STATUS_CODE  = '23' AND MSD.MEMBER_STATUSES_DESC = 'Kurum Talebi'))");

			if (StringUtils.isNotBlank(memberClass))
				queryBuilder.append(" AND C.MBR_CLASS_CODE = :MBR_CLASS_CODE ");

			if (StringUtils.isNotBlank(memberType))
				queryBuilder.append(" AND T.MBR_TYPE_CODE = :MBR_TYPE_CODE ");

			if (StringUtils.isNotBlank(exportType)) {
				if (mbrIssueClassMap.containsKey(exportType))
					queryBuilder.append(" AND IC." + mbrIssueClassMap.get(exportType) + " = 'Y'");
			}
			
			if (isOnlineIntMembers)
				queryBuilder.append(" AND EXISTS (SELECT 1 FROM MBR_USERS MU WHERE MU.MBR_USERCODE LIKE '%991%' AND MU.MBR_ID_OID = M.OBJID)");

			queryBuilder.append(" ORDER BY 1");

			Query<Object[]> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(memberClass))
				query.setParameter("MBR_CLASS_CODE", memberClass);

			if (StringUtils.isNotBlank(memberType))
				query.setParameter("MBR_TYPE_CODE", memberType);

			@SuppressWarnings("unchecked")
			List<Object[]> list = query.list();

			int index = 0;
			for (Object[] result : list) {
				outBag.put("MEMBER_LIST", index, "MBR_ID", String.valueOf(result[0]));
				outBag.put("MEMBER_LIST", index, "TITLE", String.valueOf(result[1]));
				outBag.put("MEMBER_LIST", index, "EMAIL_ADDRESS", String.valueOf(result[2]));
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_SEND_ANNOUNCEMENT_TO_ULAK
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SEND_ANNOUNCEMENT_TO_ULAK)
 public static CSBag sendAnnouncementToULAK(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			createMessage(inBag, KSPConstants.BILDIRIM, BSConstants.PURPOSE_SEND_ANNOUNCEMENT_TO_ULAK);

			String memberClass = inBag.get("MEMBER_CLASS").toString();
			String memberType = inBag.get("MEMBER_TYPE").toString();
			String exportType = inBag.get("EXPORT_TYPE").toString();
			String emailAddress = inBag.get("EMAIL_ADDRESS").toString();
			boolean isOnlineIntMembers = inBag.get("IS_ONLINE_INT_MEMBERS").toBoolean();

			String receiverMemberType = generateReceiverMemberType(memberClass, memberType, exportType, isOnlineIntMembers, StringUtils.isNotBlank(emailAddress));

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.NOTIFICATION_SEND_ANNOUNCEMENT_TO_ULAK);

			serviceSP.put("ANNOUNCEMENT_NO", inBag.get("ANNOUNCEMENT_NO").toString());
			serviceSP.put("ANNOUNCEMENT_DATE", inBag.get("ANNOUNCEMENT_DATE").toString());
			serviceSP.put("MESSAGE_CONTENT", inBag.get("MESSAGE_CONTENT").toString());
			serviceSP.put("RECEIVER_MEMBER_TYPE", receiverMemberType);
			serviceSP.put("SUBJECT", inBag.get("SUBJECT").toString());
			serviceSP.put("USER_NAME", CSSession.getSession().getSessionParameter("CORE_FULLNAME").toString());

			int index = 0;
			if (StringUtils.isNotBlank(emailAddress)) {
				String[] emailAddresses = emailAddress.split(";");
				for (String email : emailAddresses) {
					serviceSP.put("EMAIL_ADDRESS_LIST", index, "MEMBER_ID", "ÖZEL");
					serviceSP.put("EMAIL_ADDRESS_LIST", index, "EMAIL_ADDRESS", email.trim());
					index++;
				}
			}

			for (int i = 0; i < inBag.getSize("MEMBER_TABLE"); i++) {
				if (inBag.get("MEMBER_TABLE", i, "CHECK").toString().equals("1")) {
					serviceSP.put("EMAIL_ADDRESS_LIST", index, "MEMBER_ID", inBag.get("MEMBER_TABLE", i, "MBR_ID").toString());
					serviceSP.put("EMAIL_ADDRESS_LIST", index, "EMAIL_ADDRESS", inBag.get("MEMBER_TABLE", i, "EMAIL_ADDRESS").toString());
					index++;
				}
			}

			if (serviceSP.getSize("EMAIL_ADDRESS_LIST") == 0)
				ExceptionHandler.throwCSException("Lütfen üye seçimi yapınız.");

			ServiceExecuter.execute(serviceSP);

			createSuccessScreenMessage(outBag);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static String generateReceiverMemberType(String memberClass, String memberType, String exportType, boolean isOnlineIntMembers, boolean isPrivate) {
		String receiverMemberType = "Tüm Üyeler";
		if (StringUtils.isNotBlank(memberClass)) {
			if (isPrivate)
				receiverMemberType = "ÖZEL, " + memberClass;
			else
				receiverMemberType = memberClass;

			if (StringUtils.isNotBlank(memberType))
				receiverMemberType += " / " + memberType;

			if (StringUtils.isNotBlank(exportType))
				receiverMemberType += " / " + exportType + " İhraç Edenler";

			if (isOnlineIntMembers)
				receiverMemberType += " / Online Entegrasyon Kullananlar";
		}
		else if (isOnlineIntMembers)
			receiverMemberType = "Online Entegrasyon Kullanan Üyeler";

		return receiverMemberType;
	}

}