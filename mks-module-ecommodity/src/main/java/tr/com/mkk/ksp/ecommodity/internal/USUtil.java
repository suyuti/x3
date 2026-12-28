package tr.com.mkk.ksp.ecommodity.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMMODITY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_SUBGROUP_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_DATA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAY_COUNT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPO_DAY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPORT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FORM_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FORM_XML;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAS_INVESTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS_TAXNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTFIX_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTFIX_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREFIX_A;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT3;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TYPE_CODE;

import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Table;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.util.Strings;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.jasper.JasperSPConverter;
import tr.com.mkk.ksp.common.jasper.JasperSPConverterFactory;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.cache.FilterParam;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchCpcity;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchStock;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSubCapacity;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSuspendedDate;
import tr.com.mkk.ksp.ecommodity.orm.ECCommClass;
import tr.com.mkk.ksp.ecommodity.orm.ECCommGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommStorageDate;
import tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommodityType;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContract;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContractsDepository;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationForm;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationReason;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationStateLog;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;
import tr.com.mkk.ksp.ecommodity.orm.ECTuribTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ElusIsinEntry;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class USUtil implements KSPConstants, USConstants {

	/**
	 * Mesajı gönderen kullanıcının bilgilerini yetki kontrolüne gönderir.
	 * 
	 * @param orderSP
	 * @return
	 */
	public static void accessControlAskForPrivilage(String userCode, String msgType, String msgPurpose, String mbrId,
	                String mbrIdOid)
	                throws KSPException {
		try {
			SP message = new SP();
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", userCode);
			message.put("MSG_TYPE", msgType);
			message.put("MSG_PURPOSE", msgPurpose);
			if (StringUtils.isNotEmpty(mbrIdOid))
				message.put("MBR_ID_OID", mbrIdOid);
			else if (StringUtils.isNotEmpty(mbrId))
				message.put("MBR_ID", mbrId);

			SP spout = ServiceExecuter.execute(message);

			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode,
				                "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static boolean hasPrivilageForPurpose(String userCode, String mbrId, String msgType, String msgPurpose)
	                throws KSPException {
		try {
			SP message = new SP();
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", userCode);
			message.put("MSG_TYPE", msgType);
			message.put("MSG_PURPOSE", msgPurpose);
			message.put("MBR_ID", mbrId);

			return ServiceExecuter.execute(message).existsKey("AUTH_ID_OID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * Yetkisi olan kullanıcı için işlem mesajı oluşturur.
	 * 
	 * @param inBag, purpose, isNewTx, senderMember
	 * @throws KSPException
	 */
	public static SP accessControlProcessMessage(CSBag inBag, String purpose, boolean isNewTx, String senderMember,
	                String type) throws CSException {
		SP message = new SP();
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", "MKK");
			if (inBag.existsBagKey("SENDER"))
				message.put("SENDER", inBag.get("SENDER").toString());
			else
				message.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			if (senderMember != null)
				message.put("SENDER_MEMBER", senderMember);
			else
				message.put("SENDER_MEMBER",
				                CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			if (inBag.existsBagKey("CORE_RC")) {
				message.put("XML", inBag.get("CORE_RC").toString());
				message.put("SIGN", inBag.get("CORE_SIGN").toString());
			}
			else {
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}

			if (!message.existsAndNotBlank("ORDER_INDEX"))
				message.put("ORDER_INDEX", "1");

			if (inBag.existsBagKey("MSG_CHANNEL"))
				message.put("MSG_CHANNEL", inBag.get("MSG_CHANNEL").toString());

			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", StringUtils.isNotEmpty(type) ? type : KSPConstants.ELUS);

			SP spout = (isNewTx == true ? ServiceExecuter.executeInNewTx(message) : ServiceExecuter.execute(message));
			message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
			message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
			message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
			message.put("MSG_FUNCTION_OID", spout.getAsString("MSG_FUNCTION_OID"));

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return message;
	}

	/**
	 * İlgili Elus kıymet değeri için detay bilgilerini verir.
	 * 
	 * @param isin
	 * @param mic
	 * @throws KSPException
	 * @return outSP
	 */
	@SuppressWarnings("unchecked")
	public static SP getElusIsinDetail(String isin, String mic) throws KSPException {
		SP outSP = new SP();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select eid ");
			strBuffer.append("  from ECIsinDetail eid ");
			strBuffer.append(" where eid.isinMic.isin.isin = :isin ");
			strBuffer.append("  and eid.isinMic.mic.mic = :mic ");

			Query<ECIsinDetail> query = session.createQuery(strBuffer.toString());
			query.setParameter("isin", isin);
			query.setParameter("mic", mic);

			List<ECIsinDetail> list = query.list();
			if (!list.isEmpty()) {
				ECIsinDetail ecIsinDetail = list.get(0);
				outSP.put("ISINDETAILOID", ecIsinDetail.getObjid());
				outSP.put("ISIN_OID", ecIsinDetail.getIsinMic().getIsin().getObjid());
				outSP.put("ISIN_SEC_TYPE_CODE", ecIsinDetail.getIsinMic().getIsin().getDetClassCode());
				outSP.put("ISIN_MIC_OID", ecIsinDetail.getIsinMic().getObjid());
				outSP.put("NET_AMOUNT", ecIsinDetail.getNetStockAmount());
				outSP.put("LAST_DEPOSIT_DATE", MKKDateTimeUtil.formatAsMKKDate(ecIsinDetail.getLastDepositDate()));
				outSP.put("ISIN_DEF", ecIsinDetail.getIsinMic().getIsin().getIsinDesc());
				outSP.put("COMM_TYPE", ecIsinDetail.getCommType().getCommDesc());
				outSP.put("BRANCH_CODE", ecIsinDetail.getBranch().getBranchCode());
				outSP.put("BRANCH_NAME", ecIsinDetail.getBranch().getBranchName());
				outSP.put("BRANCH_OID", ecIsinDetail.getBranch().getObjid());
				outSP.put("COMM_TYPE_OID", ecIsinDetail.getCommType().getObjid());
				outSP.put("COMM_CLASS",
				                ecIsinDetail.getCommClass() != null ? ecIsinDetail.getCommClass().getClassDesc() : "");
				outSP.put("COMM_GROUP",
				                ecIsinDetail.getCommGroup() != null ? ecIsinDetail.getCommGroup().getGroupDesc() : "");
				outSP.put("COMM_SUBGROUP",
				                ecIsinDetail.getCommSubGroup() != null
				                                ? ecIsinDetail.getCommSubGroup().getSubGroupDesc()
				                                : "");
				outSP.put("COMM_CLASS_OID",
				                ecIsinDetail.getCommClass() != null ? ecIsinDetail.getCommClass().getObjid() : "");
				outSP.put("COMM_GROUP_OID",
				                ecIsinDetail.getCommGroup() != null ? ecIsinDetail.getCommGroup().getObjid() : "");
				outSP.put("COMM_SUBGROUP_OID",
				                ecIsinDetail.getCommSubGroup() != null ? ecIsinDetail.getCommSubGroup().getObjid()
				                                : "");
				outSP.put("COMM_UNIT", ecIsinDetail.getCommType().getCommUnit());
				outSP.put("COMM_MINAMOUNT", ecIsinDetail.getCommType().getMinimumAmount());
				outSP.put("COMM_ACTIONPARAM", ecIsinDetail.getCommType().getCommOpCoefficient());
				outSP.put("HARVERST_DATE", null != ecIsinDetail.getHarvestDate() ? ecIsinDetail.getHarvestDate() : "");
				outSP.put("ORIGIN", Tools.defaultEmptyIfNull(ecIsinDetail.getOrigin()));
				outSP.put("COMM_UNIT", ecIsinDetail.getCommType().getCommUnit());
				outSP.put("LD_MBR_ID", ecIsinDetail.getBranch().getMbrIdOid() != null
				                ? call_ACCOUNT_GET_MEMBER("", ecIsinDetail.getBranch().getMbrIdOid(), "")
				                                .getAsString("MBR_ID")
				                : "");
				outSP.put("AUTH_MBR_ID", ecIsinDetail.getBranch().getAuthMbrIdOid() != null
				                ? call_ACCOUNT_GET_MEMBER("", ecIsinDetail.getBranch().getAuthMbrIdOid(), "")
				                                .getAsString("MBR_ID")
				                : "");
				outSP.put("AUTH_MBR_TITLE", ecIsinDetail.getBranch().getAuthMbrIdOid() != null
				                ? call_ACCOUNT_GET_MEMBER("", ecIsinDetail.getBranch().getAuthMbrIdOid(), "")
				                                .getAsString("MBR_TITLE")
				                : "");
				outSP.put("PRODUCTION_DATE", MKKDateTimeUtil.formatAsMKKDate(ecIsinDetail.getProductionDate()));

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select e from ElusIsinEntry e where ");
				queryBuilder.append(" e.isin = :isin and e.opStat = :opStat  ");

				Query<ElusIsinEntry> queryEntry = session.createQuery(queryBuilder.toString());
				queryEntry.setParameter(QUERY_PARAM_ISIN, isin);
				queryEntry.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_ONAY);
				List<ElusIsinEntry> entryList = queryEntry.list();

				if (!entryList.isEmpty()) {
					ElusIsinEntry entry = entryList.get(0);
					outSP.put(KSPParameterConstants.PARAM_KEY_ENTRY_OID, entry.getObjid());
					outSP.put(KSPParameterConstants.PARAM_KEY_TVS_CODE, entry.getTvsCode());
					outSP.put(KSPParameterConstants.PARAM_KEY_BIST_CODE, entry.getBistCode());
				}
				else {
					outSP.put(KSPParameterConstants.PARAM_KEY_ENTRY_OID, KSPConstants.EMPTY);
					outSP.put(KSPParameterConstants.PARAM_KEY_TVS_CODE, KSPConstants.EMPTY);
					outSP.put(KSPParameterConstants.PARAM_KEY_BIST_CODE, KSPConstants.EMPTY);
				}
			}

			StringBuilder strBuffer2 = new StringBuilder();
			strBuffer2.append("select st from SecType st, Isin isin ");
			strBuffer2.append(" where isin.detClassCode = st.secTypeCode ");
			strBuffer2.append("   and isin.isin = :isin ");

			Query<SecType> query2 = session.createQuery(strBuffer2.toString());
			query2.setParameter("isin", isin);

			List<SecType> list2 = query2.list();
			if (!list2.isEmpty()) {
				SecType st = list2.get(0);
				outSP.put("SEC_TYPES", st.getSecTypeDesc() != null ? st.getSecTypeDesc() : "");
				outSP.put("SEC_TYPE_OID", st.getObjid());
				outSP.put("SEC_TYPE_CODE", st.getSecTypeCode());

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}

	@SuppressWarnings({ "unchecked" })
	public static BigDecimal getElusIhracAmount(String isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder query = new StringBuilder();
			query.append("SELECT CASE WHEN (I_AMOUNT-(F_AMOUNT + D_AMOUNT))<0 THEN 0 ELSE (I_AMOUNT-(F_AMOUNT + D_AMOUNT)) END AS AMOUNT ");
			query.append("  FROM ");
			query.append(" (SELECT NVL((SELECT SUM(E.AMOUNT) I_AMOUNT ");
			query.append("    FROM ISINS I, ISINS_MICS IM, MEMBERS M, EC_ANALYZE_AMOUNT_OPERATIONS E ");
			query.append("   WHERE I.OBJID   = IM.ISIN_OID ");
			query.append("     AND IM.OBJID  = E.ISIN_MIC_OID ");
			query.append("     AND M.OBJID   = E.MBR_ID_OID ");
			query.append("     AND E.OP_STAT = 'ON' ");
			query.append("     AND I.ISIN    = :isin ");
			query.append("     AND E.OP_TYPE = 'I' ");
			query.append(" GROUP BY E.OP_TYPE),0) AS I_AMOUNT FROM DUAL ) I, ");
			query.append(" (SELECT nvl((SELECT SUM(E.AMOUNT) D_AMOUNT ");
			query.append("    FROM ISINS I, ISINS_MICS IM, MEMBERS m, EC_ANALYZE_AMOUNT_OPERATIONS E ");
			query.append("   WHERE I.OBJID   = IM.ISIN_OID ");
			query.append("     AND IM.OBJID  = E.ISIN_MIC_OID ");
			query.append("     AND m.OBJID   = E.MBR_ID_OID ");
			query.append("     AND E.OP_STAT = 'ON' ");
			query.append("     AND I.ISIN    = :isin ");
			query.append("     AND E.OP_TYPE = 'D' ");
			query.append(" GROUP BY E.OP_TYPE),0) AS D_AMOUNT FROM DUAL ) D, ");
			query.append(" (SELECT nvl((SELECT SUM(E.AMOUNT) F_AMOUNT ");
			query.append("    FROM ISINS I, ISINS_MICS IM,MEMBERS m, EC_ANALYZE_AMOUNT_OPERATIONS E ");
			query.append("   WHERE I.OBJID   = IM.ISIN_OID ");
			query.append("     AND IM.OBJID  = E.ISIN_MIC_OID ");
			query.append("     AND m.OBJID   = E.MBR_ID_OID ");
			query.append("     AND E.OP_STAT = 'ON' ");
			query.append("     AND I.ISIN    = :isin ");
			query.append("     AND E.OP_TYPE = 'E' ");
			query.append("GROUP BY E.OP_TYPE),0) AS F_AMOUNT FROM DUAL ) F");

			Query<BigDecimal> querylist = session.createSQLQuery(query.toString());
			querylist.setParameter("isin", isin);

			List<BigDecimal> list = querylist.list();
			return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return BigDecimal.ZERO;
	}

	/**
	 * İlgili Elus kıymetinin ürün tipi bazında analiz isimlerini verir.
	 * 
	 * @param commTypeOid
	 * @throws KSPException
	 * @return outSP
	 */
	public static SP getElusAnalysisNames(String commTypeOid) throws KSPException {
		SP outSP = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();

			strBuffer.append("select distinct ean.objid, ean.analysisName from ECAnalysisName ean ");
			strBuffer.append("where ean.commTypeOid = :commTypeOid order by ean.analysisName asc ");

			Query<?> query = session.createQuery(strBuffer.toString());
			query.setParameter("commTypeOid", commTypeOid);

			List list = query.list();

			Object[] row = null;

			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);
				outSP.put("LIST", i, "A_OID", row[0].toString());
				outSP.put("LIST", i, "A_NAME", row[1].toString());
				outSP.put("LIST", i, "A_RESULT", "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}

	/**
	 * Üyenin elektronik ürün saklama yetkisi varmı kontrolü yapmaktadır.
	 * 
	 * @param mbrId
	 * @param mic
	 * @throws KSPException
	 */
	public static void hasMemberEcommodityCustodyAuth(String mbrId, String mic) throws KSPException {
		SP tempSP = new SP();
		boolean found = false;
		try {
			tempSP.put("MBR_ID", mbrId);
			tempSP.put("MIC", mic);
			tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_MIC_DEFS);
			tempSP = ServiceExecuter.execute(tempSP);
			for (int i = 0; i < tempSP.getSize("MBR_MIC_DEF_LIST"); i++) {
				if (StringUtils.isNotBlank(tempSP.getAsString("MBR_MIC_DEF_LIST", i, "EC_CUST_AUTH"))) {
					if (tempSP.getAsString("MBR_MIC_DEF_LIST", i, "EC_CUST_AUTH").equals(EVET)) {
						found = true;
						break;
					}
				}
			}

			if (!found)
				throw new KSPException(ErrorConstants.US20_errorCode, "Üyenin ELÜS saklama yetkisi yoktur");

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	public static SP getElusInvestorInfo(SP inSP) throws KSPException {
		return getElusInvestorInfo(inSP.getAsString(PARAM_KEY_MERNIS_TAXNO), inSP.getAsString(PARAM_KEY_MEMBER_ID),
		                inSP.getAsString(PARAM_KEY_ACC_NO));
	}

	/**
	 * Elus yatırımcısı için geçerli bir kayıt bulur.
	 * 
	 * @param mbrId
	 * @param mic
	 * @throws KSPException
	 */
	public static SP getElusInvestorInfo(String mernisTaxNo, String memberId, String accountNo) throws KSPException {
		SP outSP = new SP();
		int index = 0;

		try {
			SP accSP = new SP();
			accSP.put(PARAM_KEY_MEMBER_ID, memberId);
			accSP.put(PARAM_KEY_ACC_NO, accountNo);
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP = ServiceExecuter.execute(accSP);

			if (accSP.isEmpty()) {
				outSP.put(PARAM_KEY_HAS_INVESTOR, false);
				return outSP;
			}

			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			SP invSP = ServiceExecuter.execute(accSP);

			outSP.putAll(invSP);
			outSP.put(PARAM_KEY_HAS_INVESTOR, false);

			String firstMemberTitle = "";
			String firstInvestorOid = "";
			StringBuilder memberTitle = new StringBuilder();

			if (invSP.getSize(PARAM_KEY_LIST) > 0) {

				for (int j = 0; j < invSP.getSize(PARAM_KEY_LIST); j++) {
					index++;
					if (StringUtils.equals(mernisTaxNo, invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_MERNIS))
					                || StringUtils.equals(mernisTaxNo,
					                                invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TAX_NO))) {
						firstMemberTitle = invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_FIRST_NAME) + " " +
						                invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_LAST_NAME) + " " +
						                invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TITLE);

						firstInvestorOid = invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_INV_OID);
						outSP.put(PARAM_KEY_HAS_INVESTOR, true);
					}
					else {
						memberTitle.append(invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_FIRST_NAME) + " " +
						                invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_LAST_NAME) + " " +
						                invSP.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_TITLE));
						if (index > 1 && index < invSP.getSize(PARAM_KEY_LIST) - 1)
							memberTitle.append(",");
					}
				}
			}

			outSP.put("ILK_AD_SOYAD_UNVAN", firstMemberTitle);

			if (index > 1)
				firstMemberTitle = firstMemberTitle + "," + memberTitle.toString();

			outSP.put("AD_SOYAD_UNVAN", firstMemberTitle);

			accSP.clear();
			accSP.put("INV_OID", firstInvestorOid);
			accSP.put("ADRESS_CLASS", KSPConstants.ADRES_WEB);
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR);
			accSP = ServiceExecuter.execute(accSP);

			if (accSP.existsAndNotBlank("OID")) {
				outSP.put("ADDRESS", (accSP.existsAndNotBlank("ADDRESS1") ? accSP.getAsString("ADDRESS1") + " " : "") +
				                (accSP.existsAndNotBlank("ADDRESS2") ? accSP.getAsString("ADDRESS2") + " " : "") +
				                (accSP.existsAndNotBlank("ADDRESS3") ? accSP.getAsString("ADDRESS3") + " " : "") +
				                (accSP.existsAndNotBlank("DISTRICT") ? accSP.getAsString("DISTRICT") + " " : "") +
				                (accSP.existsAndNotBlank("WARD") ? accSP.getAsString("WARD") + " " : "") +
				                (accSP.existsAndNotBlank("COUNTY_DESC") ? accSP.getAsString("COUNTY_DESC") + " " : "") +
				                (accSP.existsAndNotBlank("POSTAL_CODE") ? accSP.getAsString("POSTAL_CODE") + " " : "") +
				                (accSP.existsAndNotBlank("CITY_DESC") ? accSP.getAsString("CITY_DESC") + " " : "") +
				                (accSP.existsAndNotBlank("CITY_NAME") ? accSP.getAsString("CITY_NAME") + " " : ""));

				if (accSP.existsAndNotBlank("EMAIL1"))
					outSP.put("EMAIL", accSP.getAsString("EMAIL1"));
				else if (accSP.existsAndNotBlank("EMAIL2"))
					outSP.put("EMAIL", accSP.getAsString("EMAIL2"));
				else if (accSP.existsAndNotBlank("EMAIL3"))
					outSP.put("EMAIL", accSP.getAsString("EMAIL3"));
				else
					outSP.put("EMAIL", "");
				if (accSP.existsAndNotBlank("MOBILE"))
					outSP.put("TEL", accSP.getAsString("MOBILE"));
				else
					outSP.put("TEL", accSP.getAsString("TEL"));
			}
			else {
				outSP.put("ADDRESS", "");
				outSP.put("EMAIL", "");
				outSP.put("TEL", "");
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return outSP;
	}

	/**
	 * Get elus operation reasons. MKK_ELUS_FILL_OP_REASONS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ELUS_FILL_OP_REASONS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ELUS_FILL_OP_REASONS)
	public static CSBag fillElusOpReasons(CSBag inBag) throws CSException {
		Session session = null;
		CSBag outBag = new CSBag();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select eor from ECOperationReason eor where eor.opType =:opType order by eor.reason ");
			query.setParameter("opType", inBag.get("OP_TYPE").toString());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				ECOperationReason ecOpReason = (ECOperationReason) list.get(i);
				outBag.put("LIST", i, 0, ecOpReason.getObjid());
				outBag.put("LIST", i, 1, ecOpReason.getReason());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException("Elüs işlem nedeni combo doldurmada hata alındı.");
		}
		finally {

		}
		return outBag;
	}

	/**
	 * Get elus operation usercode info.
	 * 
	 * @param inBag
	 * @return
	 * @throws KSPException
	 */
	public static String getElusUserCodeInfo(String msgOid) throws KSPException {
		Session session = null;
		String info = "";
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select user.mbrUsercode,user.firstName,user.lastName  from Message msg, MbrUser user  where msg.objid =:msgOid and user.objid=msg.sdrUsercodeOid ");
			query.setParameter("msgOid", msgOid);
			List list = query.list();
			Object[] row = (Object[]) list.get(0);

			info = row[0].toString() + " - " + row[1].toString() + " " + row[2].toString();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return info;
	}

	public static void consistencyControl(String isin, String branchCode) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();

			strBuffer.append("select eid from ECIsinDetail eid ");
			strBuffer.append("where eid.isinMic.isin.isin = :isin ");
			strBuffer.append("and eid.isinMic.mic.mic = :mic ");
			strBuffer.append("and eid.branch.branchCode = :branchCode ");

			Query<?> query = session.createQuery(strBuffer.toString());
			query.setParameter("isin", isin);
			query.setParameter("mic", KSPConstants.MICS_ELUS);
			query.setParameter("branchCode", branchCode);

			if (query.list().isEmpty())
				throw new KSPException(ErrorConstants.US35_errorCode, "ISIN+Şube kodu tutarlı olmalıdır!");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ELUS_GET_ISIN_LAST_DEPOSIT_DATE)
	public static SP getECIsinLastDepositDate(SP spIn) throws KSPException {
		Iterator<ECIsinDetail> iterator = null;
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String isinCode = spIn.getAsString("ISIN");
			String memberIdOid = spIn.getAsString("MBR_ID_OID");

			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append("select eid from ECIsinDetail eid ");
			strBuffer.append(" where eid.isinMic.isin.isin = :isin ");
			strBuffer.append("   and eid.isinMic.mic.mic = :mic ");
			strBuffer.append("   and eid.isinMic.isin.mbrIdOid = :memberIdOid");

			Query<ECIsinDetail> query = session.createQuery(strBuffer.toString());
			query.setParameter("isin", isinCode);
			query.setParameter("mic", KSPConstants.MICS_ELUS);
			query.setParameter("memberIdOid", memberIdOid);

			iterator = query.list().iterator();
			if (iterator.hasNext()) {
				ECIsinDetail isinDetail = iterator.next();
				spOut.put("OBJID", isinDetail.getObjid());
				spOut.put("LAST_DEPOSIT_DATE", MKKDateTimeUtil.formatAsMKKDate(isinDetail.getLastDepositDate()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return spOut;
	}

	/**
	 * Kullanıcının mesaj fonksiyonunda şube bazında yetkisi varmı kontrolü
	 * 
	 * @param msgFunction
	 * @param user
	 * @param branchCode
	 * @throws KSPException
	 */
	public static void hasUserBranchAuth(String user, String branchCode) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select eua from ECBranchUserAuth eua where eua.mbrUser.mbrUsercode = :mbrUser and eua.ecBranch.branchCode = :branchCode and eua.opStat = :opStat");
			query.setParameter("mbrUser", user);
			query.setParameter("branchCode", branchCode);
			query.setParameter("opStat", KSPConstants.OP_STAT_ONAY);
			Iterator<?> itAuth = query.iterate();
			if (!itAuth.hasNext())
				throw new KSPException(ErrorConstants.US36_errorCode, "Kullanıcının şube bazında yetkisi yoktur!");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * Şube işlem durumu kontrolü
	 * 
	 * @param mbrId
	 * @param branchCode
	 * @throws KSPException
	 */
	public static void hasBranchActive(String mbrId, String branchCode) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select eb from ECBranch eb where eb.mbrIdOid = :mbrIdOid and eb.branchCode=:branchCode and eb.branchOpStat=:opStat");
			query.setParameter("mbrIdOid", call_ACCOUNT_GET_MEMBER(mbrId, "", "").getAsString("MBR_OID"));
			query.setParameter("branchCode", branchCode);
			query.setParameter("opStat", USConstants.SUBE_AKTIF);
			Iterator itActive = query.iterate();
			if (!itActive.hasNext())
				throw new KSPException(ErrorConstants.US37_errorCode, "Şube işlem durumu aktif olmalıdır.!");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	/**
	 * İptal işlemi için şube işlem durumu kontrolü
	 * 
	 * Aktif ve İhraç Yapamaz durumları için işlem yapılabilir. Pasif için US37 hatası verilir
	 * 
	 * @param mbrId
	 * @param branchCode
	 * @throws KSPException
	 */
	public static void checkBranchForCancel(String mbrId, String branchCode) throws KSPException {
		ECBranch branch = findBranchObj(mbrId, branchCode);
		if (branch != null && (StringUtils.equals(branch.getBranchOpStat(), USConstants.SUBE_ISLEM_DURUMU_PASIF)
		                || StringUtils.equals(branch.getBranchOpStat(),
		                                USConstants.SUBE_ISLEM_DURUMU_ASKI_IHRAC_IPTAL_YAPAMAZ)))
			throw new KSPException(ErrorConstants.US37_errorCode);
	}

	/**
	 * Şube Oid değerini bulur
	 * 
	 * @param mbrId
	 * @param branchCode
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static ECBranch findBranchObj(String mbrId, String branchCode) throws KSPException {
		Iterator<ECBranch> branchIterator = null;
		try {
			Session session = HibernateUtil.getSession();
			SP memberSP = call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			if (memberSP == null)
				return null;

			Query<ECBranch> query = session.createQuery(
			                "select eb from ECBranch eb where eb.mbrIdOid = :mbrIdOid and eb.branchCode=:branchCode");
			query.setParameter("mbrIdOid", memberSP.getAsString("MBR_OID"));
			query.setParameter("branchCode", branchCode);
			branchIterator = query.iterate();
			if (branchIterator.hasNext())
				return branchIterator.next();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(branchIterator);
		}

		return null;
	}

	/**
	 * Elus isin detay doluluk kontrolü
	 * 
	 * @param mbrId
	 * @param branchCode
	 * @throws KSPException
	 */
	public static void hasElusIsinDetail(String isin, String mic) throws KSPException {
		try {
			if (getElusIsinDetail(isin, mic).isEmpty())
				throw new KSPException(ErrorConstants.US38_errorCode,
				                "Kıymet ELÜS olmalı ve ELÜD ISIN Detay bilgileri girilmiş olmalıdır.!");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public static List<ECBranchStock> getBranchStock(String isinMicOid, String branchCapacityOid, String addDefCodeOid)
	                throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select es from ECBranchStock es where ");

			if (StringUtils.isNotEmpty(isinMicOid))
				sqlStr.append(" es.isinMic.objid=:isinMicOid and ");

			if (StringUtils.isNotEmpty(addDefCodeOid))
				sqlStr.append(" es.addDefCode.objid =:addDefCodeOid and ");

			sqlStr.append(" es.ecBranchCapacity.objid=:branchCapacityOid and ");
			sqlStr.append(" es.amount > 0");

			Query<ECBranchStock> query = session.createQuery(sqlStr.toString());

			if (StringUtils.isNotEmpty(isinMicOid))
				query.setParameter("isinMicOid", isinMicOid);

			query.setParameter("branchCapacityOid", branchCapacityOid);

			if (StringUtils.isNotEmpty(addDefCodeOid))
				query.setParameter("addDefCodeOid", addDefCodeOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	public static ECBranchStock getECBranchStock(String isinMicOid, String addDefCodeOid, BigDecimal amount)
	                throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder stockQueryBuildler = new StringBuilder();
			stockQueryBuildler.append("select es ");
			stockQueryBuildler.append("  from ECBranchStock es ");
			stockQueryBuildler.append(" where es.isinMic.objid = :isinMicOid ");
			stockQueryBuildler.append("  and es.addDefCode.objid = :addDefCodeOid ");
			if (amount != null)
				stockQueryBuildler.append(" and es.amount >= :amount");
			else
				stockQueryBuildler.append(" and es.amount > 0");

			Query<ECBranchStock> query = session.createQuery(stockQueryBuildler.toString());
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			if (amount != null)
				query.setParameter("amount", amount);

			List<ECBranchStock> branchStockList = query.list();
			if (!branchStockList.isEmpty())
				return branchStockList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * Elus branch stock kapasite güncelleme
	 * 
	 * @param eCapacity,isinMic,addDefCodeOid,amount,opType
	 * @throws KSPException
	 */

	public static void updateBranchStock(ECBranchCpcity ecBranchCapacity, IsinsMic isinMic, String addDefCodeOid,
	                BigDecimal amount, String opType)
	                throws KSPException {
		Session session = null;
		ECBranchStock wStock = null;
		try {
			session = HibernateUtil.getSession();

			List<ECBranchStock> listStock = getBranchStock(isinMic.getObjid(), ecBranchCapacity.getObjid(),
			                addDefCodeOid);

			if (!listStock.isEmpty())
				wStock = listStock.get(0);

			if (wStock != null
			                && new MKKDateTime(true).toDateString()
			                                .equals(MKKDateTimeUtil.formatAsMKKDate(wStock.getOpDate()))
			                && wStock.getAmount().compareTo(new BigDecimal(0)) > 0) {

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(wStock);
					session.refresh(wStock);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode,
					                "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				if (opType.equals(USConstants.OP_TYPE_EXPORT))
					wStock.setAmount(amount.add(wStock.getAmount()));
				else
					wStock.setAmount(wStock.getAmount().subtract(amount));

				session.update(wStock);
				session.flush();
			}
			else {
				BigDecimal stockAmount = new BigDecimal(0);
				if (wStock != null) {
					stockAmount = wStock.getAmount();
					wStock.setRecordStatus(STATUS_DELETED);
					session.update(wStock);
					session.flush();
				}

				ECBranchStock newStock = new ECBranchStock();
				SecAdditionalDef secAddDef = session.get(SecAdditionalDef.class, addDefCodeOid);
				if (opType.equals(USConstants.OP_TYPE_EXPORT))
					newStock.setAmount(stockAmount.add(amount));
				else
					newStock.setAmount(stockAmount.subtract(amount));

				if (newStock.getAmount().compareTo(BigDecimal.ZERO) < 0) {
					MkkLogger.log(MkkLevel.INFO, String.format(
					                "updateBranchStock >> newStock Amount is negative !!! current_stockAmount [ %f ], amount [ %f ]",
					                stockAmount, amount));
					throw new KSPException(ErrorConstants.US84_errorCode, "Stok adedi yetersiz");
				}

				newStock.setAddDefCode(secAddDef);
				newStock.setIsinMic(isinMic);
				newStock.setEcBranchCapacity(ecBranchCapacity);
				newStock.setOpDate(new MKKDateTime().getDateTime());
				session.save(newStock);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void updateBranchSubStockAmount(ECBranchSubCapacity subCapacity, BigDecimal amount, String opType)
	                throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(subCapacity);
				session.refresh(subCapacity);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode,
				                "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			MkkLogger.log(MkkLevel.INFO, String.format(
			                "%s oid li alt kapasite bilgisi güncelleniyor. StockAmount: %s, amount: %s, opType: %s",
			                subCapacity.getObjid(), subCapacity.getStockAmount(), String.valueOf(amount), opType));

			if (opType.equals(USConstants.OP_TYPE_EXPORT))
				subCapacity.setStockAmount(amount.add(subCapacity.getStockAmount()));
			else
				subCapacity.setStockAmount(subCapacity.getStockAmount().subtract(amount));

			session.update(subCapacity);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@MksService(serviceName = MksServiceEnum.ELUS_UPDATE_BRANCH_STOCK_FOR_ADD_DEF_CODE_TRANSFORM)
	public static SP updateBranchStockForAddDefCodeTransform(SP spIn) throws KSPException {
		try {
			final int lockRetryCount = 10;
			final int lockWaitTime = 1000;

			Session session = HibernateUtil.getSession();

			String isinMicOid = spIn.getAsString("ISIN_MIC_OID");
			String oldAddDefCodeOid = spIn.getAsString("OLD_ADD_DEF_CODE_OID");
			String newAddDefCodeOid = spIn.getAsString("NEW_ADD_DEF_CODE_OID");
			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();

			ECBranchStock oldBranchStock = getECBranchStock(isinMicOid, oldAddDefCodeOid, amount);
			if (oldBranchStock == null) {
				MkkLogger.log(MkkLevel.WARN, "Yeterli ECBranchStock bulunamadı! >> isinMicOid:" + isinMicOid
				                + ", oldAddDefCodeOid:" + oldAddDefCodeOid + ", amount:" + amount);
				throw new KSPException(ErrorConstants.US95_errorCode,
				                "Dönüşüm esnasında, güncellenecek stok bilgisi hatalıdır.");
			}

			// Lock oldBranchStock
			lockObject(oldBranchStock, lockRetryCount, lockWaitTime);

			// Decrease old stock
			oldBranchStock.setAmount(oldBranchStock.getAmount().subtract(amount));
			session.update(oldBranchStock);

			ECBranchStock newBranchStock = getECBranchStock(isinMicOid, newAddDefCodeOid, null);
			if (newBranchStock != null) {
				// Lock newBranchStock
				lockObject(newBranchStock, lockRetryCount, lockWaitTime);

				// Increase new stock
				newBranchStock.setAmount(newBranchStock.getAmount().add(amount));
				session.update(newBranchStock);
			}
			else {
				SecAdditionalDef addDefCode = CacheHelper.getCacheByOid(newAddDefCodeOid, SecAdditionalDef.class);
				IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);

				ECBranchStock branchStock = new ECBranchStock();
				branchStock.setAddDefCode(addDefCode);
				branchStock.setIsinMic(isinMic);
				branchStock.setAmount(amount);
				branchStock.setOpDate(new MKKDateTime().getDateTime());
				branchStock.setEcBranchCapacity(oldBranchStock.getEcBranchCapacity());
				session.save(branchStock);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static ECBranchCpcity getEcBranchCapacity(String branchOid, String secTypeCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ec from ECBranchCpcity ec, SecType st ");
			queryBuilder.append(" where ec.secTypeOid   = st.objid");
			queryBuilder.append("   and ec.branch.objid = :branchOid");
			queryBuilder.append("   and st.secTypeCode  = :secTypeCode");
			queryBuilder.append("   and ec.opStat       = :opStat ");

			@SuppressWarnings("unchecked")
			Query<ECBranchCpcity> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_BRANCH_OID, branchOid);
			query.setParameter(QUERY_PARAM_SEC_TYPE_CODE, secTypeCode);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.ONAY);
			List<ECBranchCpcity> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static ECStockExchange getEcBranchStock(String stockCode) throws KSPException {
		Session session = null;
		ECStockExchange ecStock = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
			                .createQuery("select stock from ECStockExchange stock where stock.stockCode =:stockCode ");
			query.setParameter("stockCode", stockCode);
			List list = query.list();
			if (!list.isEmpty())
				ecStock = (ECStockExchange) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return ecStock;
	}

	public static ECStockExchange getEcBranchStockByOid(String objid) throws KSPException {
		Session session = null;
		ECStockExchange ecStock = null;
		try {
			session = HibernateUtil.getSession();
			ecStock = session.get(ECStockExchange.class, objid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return ecStock;
	}

	@SuppressWarnings("unchecked")
	public static ECStockExchange getStockExchangeByTvsStockCode(String tvsStockCode) throws KSPException {
		Session session = null;
		Iterator<ECStockExchange> iterator;
		try {
			session = HibernateUtil.getSession();
			Query<ECStockExchange> query = session.createQuery(
			                "select stock from ECStockExchange stock where stock.tvsStockCode =:tvsStockCode");
			query.setParameter("tvsStockCode", tvsStockCode);
			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static List<ECStockExchange> getStockExchangeList() throws KSPException {
		try {
			return HibernateUtil.getSession().createQuery("select stockExchange from ECStockExchange stockExchange")
			                .list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static String findAddDefCode(String exportReference, String reference,
	                String custodyType, String msgFunctionOid, String msgIdOid) throws Exception {
		String addDefCodeOid = null;
		String addDefRef = reference;
		try {
			if (custodyType.equals(USConstants.MISLEN_ACIK))
				addDefCodeOid = getAddDefCodeOid(KSPConstants.EK_TANIM_ACIK);
			else {
				while (null != new SecAdditionalDefModel().findByAddDefCode(custodyType + "XXX" + addDefRef)) {
					addDefRef = USUtil.generateRefNo(USConstants.CCITY_REF);
				}
				addDefCodeOid = newAddDefCode(new SP()
				                .put("ADD_DEF_CODE", custodyType + "XXX" + addDefRef)
				                .put("CUSTODY_TYPE", custodyType)
				                .put("ACIKLAMA", exportReference)
				                .put("MESSAGE_OID", msgIdOid)
				                .put("MSG_FUNCTION_OID", msgFunctionOid));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (!custodyType.equals(USConstants.MISLEN_ACIK))
				CacheUtil.refreshCacheObject(SecAdditionalDef.class, addDefCodeOid);
		}

		return addDefCodeOid;
	}

	/**
	 * Üye Kodu ve Hesap Nosu bilinen bir hesabın accOid'sini döner.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return
	 * @throws KSPException
	 */
	public static String getAccountOid(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");
		return null;
	}

	/**
	 * Üye Kodu ve Hesap Nosu bilinen bir hesabın accOid'sini döner.
	 * 
	 * @param mbrId
	 * @param accNo
	 * @return
	 * @throws KSPException
	 */
	public static String getAccountOidInNewTx(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		SP spOut = ServiceExecuter.executeInNewTx(spIn);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");
		return null;
	}

	/**
	 * AccsInMbrs tablosundaki TITLE alanini döndürür. input : csdAccIdOid output : title
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getAccInMbrTitle(String csdAccIdOid) throws KSPException {
		Session session = null;
		String title = "";
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			query = session.createQuery("select aim from AccsInMbr aim where aim.account.objid = :csdAccIdOid");

			query.setParameter("csdAccIdOid", csdAccIdOid);

			List list = query.list();
			if (list.size() > 0) {
				AccsInMbr aim = (AccsInMbr) list.get(0);
				title = aim.getTitle();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return title;
	}

	public static SP getInvestorsFromAccOid(String accOid) throws KSPException {
		SP spInvestors = new SP();
		spInvestors.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		spInvestors.put("ACC_OID", accOid);
		return ServiceExecuter.execute(spInvestors);
	}

	public static String getInvestorNameSurnameTitle(String accOid) throws KSPException {
		SP invSP = USUtil.getInvestorsFromAccOid(accOid);

		String nameSurnameTitle = "";
		if (invSP.getSize(PARAM_KEY_LIST) > 0) {
			if (!StringUtils.isBlank(invSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_TITLE)))
				nameSurnameTitle = invSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_TITLE);
			else
				nameSurnameTitle = invSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_FIRST_NAME) + " "
				                + invSP.getAsString(PARAM_KEY_LIST, 0, PARAM_KEY_LAST_NAME);
		}

		return nameSurnameTitle;
	}

	/**
	 * OR44 Üye Geçerlilik kontrolü yapar.
	 * 
	 * @param userType
	 * @param memberID
	 * @param msgType
	 * @param msgFunction
	 * @param MicCode
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateMember(String userType, String memberID, String msgType, String msgFunction,
	                String MicCode, String sendReceive)
	                throws KSPException {
		SP mbrSP = new SP();
		mbrSP.put("MEMBER_ID", memberID);
		mbrSP.put("USER_TYPE", userType);
		mbrSP.put("MSG_TYPE", msgType);
		mbrSP.put("MSG_FUNCTION", msgFunction);
		mbrSP.put("SEND_OR_RECEIVE", sendReceive);
		mbrSP.put("MIC_CODE", MicCode);
		mbrSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

		return ServiceExecuter.execute(mbrSP).getAsString("MBR_OID");

	}

	/**
	 * İlgili hesabın ünvanını ya da sahibini döner .
	 * 
	 * @param memberID
	 * @param accNo
	 * @return title
	 * @throws KSPException
	 */
	public static String getAccountTitle(String memberID, String accNo) throws KSPException {

		SP spTitle = new SP();
		spTitle.put("MEMBER_ID", memberID);
		spTitle.put("ACC_NO", accNo);
		spTitle.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spTitle = ServiceExecuter.execute(spTitle);

		return spTitle.getAsString("TITLE");
	}

	/**
	 * OR46 Hesap Geçerlilik kontrolü yapar.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param MemberID
	 * @param AccNo
	 * @param SendReceive
	 * @return
	 * @throws KSPException
	 */
	public static String validateAccount(String userType, String msgType, String msgFunction, String MemberID,
	                String AccNo, String SendReceive)
	                throws KSPException {
		SP accSP = new SP();
		accSP.put("MEMBER_ID", MemberID);
		accSP.put("ACC_NO", AccNo);
		accSP.put("USER_TYPE", userType);
		accSP.put("SEND_OR_RECEIVE", SendReceive);
		accSP.put("MSG_TYPE", msgType);
		accSP.put("MSG_FUNCTION", msgFunction);
		accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		return ServiceExecuter.execute(accSP).getAsString("ACC_OID");

	}

	/**
	 * OR40 ISIN MIC Geçerlilik kontrolü yapar.
	 * 
	 * @param isin
	 * @param mic
	 * @param userType
	 * @param msgType
	 * @param msgFunc
	 * @return
	 * @throws KSPException
	 */
	public static String validateISIN(String isin, String mic, String userType, String msgType, String msgFunc)
	                throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put("ISIN", isin);
		isinSP.put("MIC", mic);
		isinSP.put("USER_TYPE", userType);
		isinSP.put("MSG_TYPE", msgType);
		isinSP.put("MSG_FUNCTION", msgFunc);

		return ServiceExecuter.execute(isinSP).getAsString("ISIN_MIC_OID");
	}

	/**
	 * Verilen kullanıcı kodunun detay bilgilerini döner.
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	public static SP getDefinedUser(String userCode) throws KSPException {
		SP userSP = new SP();
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		userSP.put("USER_CODE", userCode);
		return ServiceExecuter.execute(userSP);
	}

	public static SP getDefinedUserByOid(String userOid) throws KSPException {
		SP userSP = new SP();
		userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		userSP.put("USER_OID", userOid);
		return ServiceExecuter.execute(userSP);
	}

	// US21 hata kodu dinamik olabilir, minumum miktar ve katsayı bilgisi
	public static void amountCoefficientValid(String isin, String mic,
	                BigDecimal amount, String opType) throws KSPException {
		Session session = null;
		try {
			if (amount.compareTo(new BigDecimal(0)) > 0) {
				session = HibernateUtil.getSession();
				Query<?> query = session
				                .createQuery("select eid.commType.commOpCoefficient, eid.commType.minimumAmount from ECIsinDetail eid "
				                                + "where eid.isinMic.isin.isin =:isin "
				                                + "and eid.isinMic.mic.mic =:mic");
				query.setParameter("isin", isin);
				query.setParameter("mic", mic);

				Object[] row = null;

				List list = query.list();

				if (list.size() > 0) {
					row = (Object[]) query.list().get(0);
					BigDecimal coefficient = new BigDecimal(row[0].toString());
					BigDecimal minAmount = new BigDecimal(row[1].toString());

					if (amount.compareTo(minAmount) >= 0
					                || StringUtils.equals(OP_TYPE_CANCEL, opType)) {
						BigDecimal quotient = amount.divide(coefficient, 0,
						                BigDecimal.ROUND_DOWN);
						BigDecimal remainder = amount.subtract(coefficient
						                .multiply(quotient));
						if (remainder.compareTo(new BigDecimal(0)) != 0)
							throw new KSPException(
							                ErrorConstants.US21_errorCode,
							                "Girilen miktar tanımlanmış olan işlem katlarından farklı olmamalıdır!");
					}
					else
						throw new KSPException(ErrorConstants.US21_errorCode,
						                "Girilen miktar tanımlanmış olan minimum değerin altında olmamalıdır!");
				}
			}
			else
				throw new KSPException(ErrorConstants.US21_errorCode,
				                "Girilen miktar tanımlanmış olan minimum değerin altında olmamalıdır!");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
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
	public static BigDecimal getBalanceByIsinAndCustodyType(String accOid, String isinMicOid, String custodyType,
	                String subAccount,
	                String branchCode, String commTypeOid, String addDefCode) throws KSPException {
		Session session = null;
		BigDecimal balance = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sum(bal.balance) " +
			                "from Balance bal, SecAdditionalDef sad " +
			                "where bal.isLast = 'E' " +
			                "and bal.addDefCodeOid = sad.objid " +
			                "and bal.balance>0 " +
			                "and bal.accountOid=:accountOid " +
			                "and bal.isinMicOid=:isinMicOid " +
			                "and sad.addDefCode like :custodyType " +
			                "and bal.subAccountOid =:subAccOid " +
			                "group by bal.accountOid, bal.isinMicOid");

			query.setParameter("accountOid", accOid);
			query.setParameter("isinMicOid", isinMicOid);
			if (StringUtils.isNotBlank(addDefCode))
				query.setParameter("custodyType", addDefCode);
			else
				query.setParameter("custodyType", custodyType + "%");
			query.setParameter("subAccOid", getSubAccountFromCode(subAccount));

			List list = query.list();
			if (list.size() > 0)
				balance = new BigDecimal(list.get(0).toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return balance;
	}

	/**
	 * Isin, Mic, Aynen/Mislen ve althesap bilgisi verilen hesabın toplam bakiyesini getirir.
	 * 
	 * @param accOid
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP getBalanceOrderedByAmount(String accOid, String isinMicOid, String subAccount, String branchCode,
	                String commTypeOid, String addDefCode) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			List<String> addDefList = new ArrayList<>();
			if (StringUtils.isNotBlank(addDefCode))
				addDefList.add(addDefCode);
			else
				addDefList = getAddDefList(branchCode, commTypeOid);

			Query<Object[]> query = session.createQuery("select bal.isinMicOid, bal.addDefCodeOid, bal.balance " +
			                "from Balance bal, SecAdditionalDef sad " +
			                "where bal.isLast = 'E' " +
			                "and bal.addDefCodeOid = sad.objid " +
			                "and bal.balance>0 " +
			                "and bal.accountOid=:accountOid " +
			                "and bal.isinMicOid=:isinMicOid " +
			                "and sad.addDefCode in (:addDefList) " +
			                "and bal.subAccountOid =:subAccOid " +
			                "order by bal.balance desc");

			query.setParameter("accountOid", accOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameterList("addDefList", addDefList);
			query.setParameter("subAccOid", getSubAccountFromCode(subAccount));

			List<Object[]> list = query.list();
			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				spOut.put("BALANCE", i, "ISIN_MIC_OID", row[0].toString());
				spOut.put("BALANCE", i, "ADD_DEF_CODE_OID", row[1].toString());
				spOut.put("BALANCE", i, "AMOUNT", row[2].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * Kodu verilen althesabın oid'sini getirir.
	 * 
	 * @param subAccCode
	 * @return
	 * @throws KSPException
	 */
	public static String getSubAccountFromCode(String subAccCode) throws KSPException {
		SP subAccSP = new SP();
		subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccSP.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(subAccSP);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid, String accOid) throws KSPException {
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrId))
				temp.put("MEMBER_ID", mbrId);
			else if (StringUtils.isNotEmpty(mbrOid))
				temp.put("OID", mbrOid);
			else if (StringUtils.isNotEmpty(accOid))
				temp.put("ACC_OID", accOid);

			return ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Bildirim Sistemini çağıran servistir.
	 * 
	 * @param spin,orderIndex,errorCode,errorDescription
	 * @return void
	 * @throws KSPException
	 */
	public static void makeNotification(SP spin, String orderIndex,
	                String errorCode, String errorDescription, boolean newTx) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		if (newTx)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);

	}

	public static void makeNotification(SP spIn, String purpose, int orderIndex, Exception ex, boolean newTx)
	                throws KSPException {
		SP spNotification = new SP(spIn);
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		spNotification.put(PARAM_KEY_TYPE, KSPConstants.ELUS);
		spNotification.put(PARAM_KEY_PURPOSE, purpose);
		if (ex != null) {
			spNotification.put(PARAM_KEY_ERROR_CODE, KSPException.getErrorCodeForCause(ex));
			spNotification.put(PARAM_KEY_ERROR_DETAILS, ex.getMessage());
		}
		else {
			spNotification.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			spNotification.put(PARAM_KEY_ERROR_DETAILS, SUCCESS);
		}

		if (newTx)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);
	}

	public static void makeNotificationInNewTx(SP spin, String orderIndex, String errorCode, String errorDescription)
	                throws KSPException {
		makeNotification(spin, orderIndex, errorCode, errorDescription, true);
	}

	public static void makeNotificationInNewTx(SP spin, String orderIndex, Exception ex) throws KSPException {
		KSPException kexp = new KSPException(ex);
		makeNotification(spin, orderIndex, kexp.getCode(), kexp.getMessage(), true);
	}

	/**
	 * Ektanıma ait objid değerini bulur.
	 * 
	 * @param addDefCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getAddDefCodeOid(String addDefCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<SecAdditionalDef> query = session.createQuery(
			                "select addef from SecAdditionalDef as addef where addef.addDefCode =:addDefCode");
			query.setParameter("addDefCode", addDefCode);
			query.setMaxResults(1);

			List<SecAdditionalDef> addDefCodeList = query.list();
			if (!addDefCodeList.isEmpty())
				return addDefCodeList.get(0).getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	/**
	 * Elus operation entry kaydına ait transaction kayıtlarını döner.
	 * 
	 * @param opEntryOid
	 * @param opType
	 * @return outSP
	 * @throws KSPException
	 */
	public static SP getOpTransactionOid(String opEntryOid, String opType) throws KSPException {
		Session session = null;
		SP outSP = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
			                .createQuery("select ot.objid from ECOpTransaction ot where ot.ecOperationEntry.objid =:opEntryOid and ot.opType=:opType");
			query.setParameter("opEntryOid", opEntryOid);
			query.setParameter("opType", opType);

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				outSP.put("LIST", i, "OBJID", list.get(i).toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}

	/**
	 * Ektanıma değerini bulur.
	 * 
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static SecAdditionalDef getAddDefCodeFromOid(String addDefCodeOid) throws KSPException {
		List<?> iter = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
			                .createQuery("select addef from SecAdditionalDef as addef where addef.objid =:addDefCodeOid");
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setMaxResults(1);

			iter = query.list();
			if (iter.size() == 1) {
				return (SecAdditionalDef) iter.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_GET_DEPO_GUN_SAYISI)
	public SP getDepoGunSayisi(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		SP spOut = null;

		StringBuilder logBuilder = new StringBuilder();
		logBuilder.append("getDepoGunSayisiFromVera >> ");
		logBuilder.append("amount:" + spin.getAsString("AMOUNT"));
		logBuilder.append(", accOid:" + spin.getAsString("ACC_ID_OID"));
		logBuilder.append(", subAccount:" + spin.getAsString("SUB_ACCOUNT_NO"));
		logBuilder.append(", isinMicOid:" + spin.getAsString("ISIN_MIC_OID"));
		logBuilder.append(", addDefCodeOid:" + spin.getAsString("ADD_DEF_CODE_OID"));
		logBuilder.append("\n");
		logBuilder.append("Results :\n");
		try {
			int index = 0;

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(USUtil.getDepoDayCountFrom(new CSBag()).getAsString("SQL_STR"));
			pstmt.setString(++index, new MKKDateTime(true).toDateString());
			pstmt.setBigDecimal(++index, spin.get("AMOUNT").toBigDecimal());
			pstmt.setBigDecimal(++index, spin.get("AMOUNT").toBigDecimal());
			pstmt.setInt(++index, Integer.parseInt(new MKKDateTime(true).toDateString()));
			pstmt.setString(++index, spin.getAsString("ACC_ID_OID"));
			pstmt.setString(++index, spin.getAsString("ISIN_MIC_OID"));
			pstmt.setString(++index, spin.getAsString("ADD_DEF_CODE_OID"));
			pstmt.setString(++index,
			                spin.existsAndNotEmpty("SUB_ACCOUNT_NO")
			                                ? USUtil.getSubAccountFromCode(spin.getAsString("SUB_ACCOUNT_NO"))
			                                : USUtil.getSubAccountFromCode(KSPConstants.ELUS_BLOKE_ALT_HESABI));
			pstmt.setBigDecimal(++index, spin.get("AMOUNT").toBigDecimal());
			pstmt.setBigDecimal(++index, spin.get("AMOUNT").toBigDecimal());

			result = pstmt.executeQuery();

			int i = 0;
			spOut = new SP();
			while (result.next()) {
				spOut.put("TABLE", i, "GUN", result.getString("GUN"));
				spOut.put("TABLE", i, "AMOUNT", result.getBigDecimal("ADET").toString());
				logBuilder.append(i + ". Row >> ");
				logBuilder.append("GUN [");
				logBuilder.append(result.getString("GUN"));
				logBuilder.append("]  ADET [");
				logBuilder.append(result.getString("ADET"));
				logBuilder.append("]\n");
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		MkkLogger.log(MkkLevel.INFO, logBuilder.toString());

		return spOut;
	}

	/**
	 * Yeni bir ek tanım oluşturur.
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	private static final String newAddDefCode(SP inSP) throws KSPException {
		SP addDefCodeSP = new SP();
		String addDefCodeOid = null;
		try {

			addDefCodeSP.put("EKTANIMKODU", inSP.getAsString("ADD_DEF_CODE"));
			addDefCodeSP.put("HALKAACIKLIKDURUMU",
			                inSP.getAsString("CUSTODY_TYPE").equals(USConstants.AYNEN) ? HALKA_KAPALI : HALKA_ACIK);
			addDefCodeSP.put("NAMA_HAMILINE", inSP.getAsString("CUSTODY_TYPE").equals(USConstants.AYNEN) ? "N" : "");
			addDefCodeSP.put("INTIFA_KAPSAMI", "");
			addDefCodeSP.put("ORDER_INDEX", "1");
			addDefCodeSP.put("MESSAGE_OID", inSP.getAsString("MESSAGE_OID"));
			addDefCodeSP.put("MSG_FUNCTION_OID", inSP.getAsString("MSG_FUNCTION_OID"));
			addDefCodeSP.put("BAGLAM", inSP.getAsString("CUSTODY_TYPE").equals(USConstants.AYNEN) ? "N" : "");
			addDefCodeSP.put("ACIKLAMA", inSP.getAsString("ACIKLAMA"));
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_NEW_SEC_ADDDEFF);
			addDefCodeOid = ServiceExecuter.execute(addDefCodeSP).getAsString("ADD_DEF_CODE_OID");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return addDefCodeOid;
	}

	/**
	 * Şube ve ürün tipine göre şube stock bilgilerindeki ektanımları getirir.
	 * 
	 * @param branchCode
	 * @param commTypeOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<String> getAddDefList(String branchCode, String commTypeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct bs.addDefCode.addDefCode ");
			queryBuilder.append("  from ECBranch bc, ECBranchStock bs, ECIsinDetail id ");
			queryBuilder.append(" where bs.ecBranchCapacity.branch.objid = bc.objid ");
			queryBuilder.append("   and id.branch.objid   = bc.objid ");
			queryBuilder.append("   and bc.branchCode     = :branchCode ");
			queryBuilder.append("   and id.commType.objid = :commTypeOid ");
			queryBuilder.append("   and bs.amount > 0");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("branchCode", branchCode);
			query.setParameter("commTypeOid", commTypeOid);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	/**
	 * İlçe kodu aracılığıyla ilçeyi bulur.
	 * 
	 * @param countyCode şehir kodu
	 * @return ilçe nesnesi
	 * @throws KSPException
	 */
	public static County getCountyByCode(String cityCode, String countyCode) throws KSPException {
		if (null == cityCode || null == countyCode)
			throw new IllegalArgumentException("Parameter cannot be null");

		Object[] arr = CacheHelper.getCacheAllByCacheName(County.class);
		County county = null;
		for (int i = 0; i < arr.length; i++) {
			county = (County) arr[i];
			if (countyCode.equals(county.getCountyCode()))
				if (StringUtils.isEmpty(cityCode) || cityCode.equals(county.getCity().getCityCode()))
					return county;
		}
		return null;
	}

	/**
	 * İlçe'nin objid değeri aracılığıyla ilçeyi bulur.
	 * 
	 * @param countyOid
	 * @return ilçe nesnesi
	 * @throws KSPException
	 */
	public static County getCountyByOid(String countyOid) throws KSPException {
		if (null == countyOid)
			throw new IllegalArgumentException("Parameter cannot be null");
		return CacheHelper.getCacheByOid(countyOid, County.class);
	}

	/**
	 * Isin ve Mic bilgilerine ait ISIN_MIC_OID bilgisini döner.
	 * 
	 * @param isin
	 * @param mic
	 * @return
	 * @throws KSPException
	 */
	public static String getIsinMicOid(String isin, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_MIC_OID"))
			return spOut.getAsString("ISIN_MIC_OID");
		return null;
	}

	/**
	 * Verilen accOid'nin bilgilerini döner.
	 * 
	 * @param accOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getAccount(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("OID", accOid);
		SP spOut = ServiceExecuter.execute(spIn);
		return spOut;
	}

	/**
	 * Elus için instruction oluşturur.
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	public static SP createInstruction(String instId,
	                String instSeqNo,
	                String instCodeOid,
	                String instDate,
	                String secAddDefOid,
	                String instStatus,
	                String instTime,
	                BigDecimal amount,
	                BigDecimal remainder,
	                String startDate,
	                String startTime,
	                String endDate,
	                String endTime,
	                String pieced,
	                BigDecimal priority,
	                String fromMemberOid,
	                String toMemberOid,
	                String fromAccountOid,
	                String toAccountOid,
	                String isinMicOid,
	                String fromSubAccOid,
	                String toSubAccOid,
	                BigDecimal csdPriority,
	                BigDecimal msgSeqNo,
	                String msgIdOid) throws KSPException {
		SP instSP = null;
		SP srvIn = new SP();
		srvIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		srvIn.put("MKK_INST_ID", instId);
		srvIn.put("MKK_INST_SEQ_NO", instSeqNo + "");
		srvIn.put("MKK_INST_DATE", instDate);
		srvIn.put("MKK_INST_TIME", instTime);
		srvIn.put("MKK_INST_STATUS", instStatus);

		srvIn.put("MKK_INST_AMOUNT", amount);
		srvIn.put("MKK_INST_REMAINDER", remainder);

		srvIn.put("MKK_INST_PIECED", pieced);
		srvIn.put("MKK_INST_PRIORITY", priority);
		srvIn.put("MKK_INST_CODE_OID", instCodeOid);
		srvIn.put("MKK_INST_START_DATE", startDate);
		srvIn.put("MKK_INST_END_DATE", endDate);
		srvIn.put("MKK_INST_START_TIME", startTime);
		srvIn.put("MKK_INST_END_TIME", endTime);
		srvIn.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
		srvIn.put("MKK_INST_ISINMIC_OID", isinMicOid);
		srvIn.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
		srvIn.put("MKK_INST_TO_MEMBER_OID", toMemberOid);
		srvIn.put("MKK_INST_FROM_ACC_OID", fromAccountOid);
		srvIn.put("MKK_INST_TO_ACC_OID", toAccountOid);
		srvIn.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
		srvIn.put("MKK_INST_TO_SUB_OID", toSubAccOid);
		srvIn.put("MKK_INST_CSD_PRIORITY", csdPriority);
		srvIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
		srvIn.put("MKK_INST_MSG_ID_OID", msgIdOid);

		instSP = ServiceExecuter.execute(srvIn);

		return instSP;
	}

	public static SP createInstructionInNewTx(String instId,
	                String instSeqNo,
	                String instCodeOid,
	                String instDate,
	                String secAddDefOid,
	                String instStatus,
	                String instTime,
	                BigDecimal amount,
	                BigDecimal remainder,
	                String startDate,
	                String startTime,
	                String endDate,
	                String endTime,
	                String pieced,
	                BigDecimal priority,
	                String fromMemberOid,
	                String toMemberOid,
	                String fromAccountOid,
	                String toAccountOid,
	                String isinMicOid,
	                String fromSubAccOid,
	                String toSubAccOid,
	                BigDecimal csdPriority,
	                BigDecimal msgSeqNo,
	                String msgIdOid) throws KSPException {
		SP instSP = null;
		SP srvIn = new SP();
		srvIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		srvIn.put("MKK_INST_ID", instId);
		srvIn.put("MKK_INST_SEQ_NO", instSeqNo + "");
		srvIn.put("MKK_INST_DATE", instDate);
		srvIn.put("MKK_INST_TIME", instTime);
		srvIn.put("MKK_INST_STATUS", instStatus);

		srvIn.put("MKK_INST_AMOUNT", amount);
		srvIn.put("MKK_INST_REMAINDER", remainder);

		srvIn.put("MKK_INST_PIECED", pieced);
		srvIn.put("MKK_INST_PRIORITY", priority);
		srvIn.put("MKK_INST_CODE_OID", instCodeOid);
		srvIn.put("MKK_INST_START_DATE", startDate);
		srvIn.put("MKK_INST_END_DATE", endDate);
		srvIn.put("MKK_INST_START_TIME", startTime);
		srvIn.put("MKK_INST_END_TIME", endTime);
		srvIn.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
		srvIn.put("MKK_INST_ISINMIC_OID", isinMicOid);
		srvIn.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
		srvIn.put("MKK_INST_TO_MEMBER_OID", toMemberOid);
		srvIn.put("MKK_INST_FROM_ACC_OID", fromAccountOid);
		srvIn.put("MKK_INST_TO_ACC_OID", toAccountOid);
		srvIn.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
		srvIn.put("MKK_INST_TO_SUB_OID", toSubAccOid);
		srvIn.put("MKK_INST_CSD_PRIORITY", csdPriority);
		srvIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
		srvIn.put("MKK_INST_MSG_ID_OID", msgIdOid);

		instSP = ServiceExecuter.executeInNewTx(srvIn);

		return instSP;
	}

	public static String createInstructionWithDGS(SP instructionSP, String type, String relatedInstOid)
	                throws KSPException {

		instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		instructionSP.put(PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG, true);

		SP instResultSP = ServiceExecuter.execute(instructionSP);

		String instOid = instResultSP.getAsString(PARAM_KEY_MKK_INST_OID);
		instructionSP.put(PARAM_KEY_MKK_INST_OID, instOid);

		addElusIsinBalanceByInstruction(instructionSP, relatedInstOid, type);

		return instOid;
	}

	public static SP findInstructionCode(String instCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		spIn.put(PARAM_KEY_MKK_INST_CODE, instCode);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Talimat id üretir.
	 * 
	 * @param
	 * @return talimatId
	 * @throws KSPException
	 */
	public static String getTalimatID() throws KSPException {
		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.CREATE_INSTRUCTION_ID);
			return ServiceExecuter.execute(spIn).getAsString(PARAM_KEY_MKK_INST_ID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP getMbrAccountByClass(String mbrOid, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		spIn.put("MEMBER_OID", mbrOid);
		spIn.put("ACC_CLASS", accClass);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Gönderilen işlem tipi için sequence'den refNo döner.
	 * 
	 * @param opType
	 * @return
	 * @throws KSPException
	 */
	public static String generateRefNo(String opType) throws KSPException {
		try {
			Properties properties = new Properties();
			if (StringUtils.equals(USConstants.OP_TYPE_CANCEL, opType))
				properties.put("sequence", OP_TYPE_CANCEL_SEQUENCE);
			else if (StringUtils.equals(USConstants.OP_TYPE_EXPORT, opType))
				properties.put("sequence", OP_TYPE_EXPORT_SEQUENCE);
			else if (StringUtils.equals(USConstants.CCITY_REF, opType))
				properties.put("sequence", ELUS_CCITY_REF_NO);
			return HibernateUtil.sequenceGenerator(properties.get("sequence").toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Verilen referans numarasına ilişkin EC_OPERATION_ENTRIES kaydını döner.
	 * 
	 * @param refNo
	 * @return
	 * @throws KSPException
	 */
	public static ECOperationEntry getOperationEntryByRefNo(String refNo, String opType) throws KSPException {
		ECOperationEntry opEntry = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ope " +
			                "from ECOperationEntry ope " +
			                "where ope.reference =:refNo " +
			                "and ope.opType =:opType");
			query.setParameter("refNo", refNo);
			query.setParameter("opType", opType);
			List list = query.list();
			if (list.size() > 0)
				opEntry = (ECOperationEntry) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return opEntry;
	}

	public static String getOperationEntryOidByRefNo(String refNo, String opType) throws KSPException {
		String opEntryOid = null;
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ope.objid " +
			                "from ECOperationEntry ope " +
			                "where ope.reference =:refNo " +
			                "and ope.opType =:opType");
			query.setParameter("refNo", refNo);
			query.setParameter("opType", opType);
			List list = query.list();
			if (list.size() > 0)
				opEntryOid = (String) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return opEntryOid;
	}

	public static void createOpStateLog(ECOperationEntry opEntry, String msgIdOid, String oldOpStat, String newOpStat)
	                throws KSPException {
		ECOperationStateLog opStateLog = new ECOperationStateLog();
		try {
			Session session = HibernateUtil.getSession();
			opStateLog.setEcOperationEntry(opEntry);
			opStateLog.setMessage((Message) session.get(Message.class, msgIdOid));
			opStateLog.setOldOpStat(oldOpStat);
			opStateLog.setNewOpStat(newOpStat);
			session.save(opStateLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * instId ve instDate bilgileri verilen talimatların oid'lerini döner.
	 * 
	 * @param instId
	 * @param instDate
	 * @return
	 * @throws KSPException
	 */
	public static SP findInstructionById(long instId, String instDate) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_ID);
		spIn.put("MKK_INST_ID", instId);
		spIn.put("MKK_INST_DATE", instDate);

		spIn = ServiceExecuter.execute(spIn);
		return spIn;

	}

	/**
	 * branchCode ve branchName'e göre branchOid geri döner.
	 * 
	 * @param branchCode, branchName
	 * @throws KSPException
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public static List<String> getBranchesOfMember(String mbrId) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<String> query = session.createQuery(
			                "select branch.branchCode from ECBranch branch, Member mem where branch.mbrIdOid =mem.objid and mem.mbrId =:mbrId");
			query.setParameter("mbrId", mbrId);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	public static ECBranchCpcity getBranchCpacity(String branchOid, String secTypeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder strBuffer = new StringBuilder();

			strBuffer.append("select elc from ECBranchCpcity elc ");
			strBuffer.append(
			                "where elc.branch.objid = :branchOid and elc.secTypeOid = :secTypeOid and elc.opStat= :opStat ");

			Query<ECBranchCpcity> query = session.createQuery(strBuffer.toString());
			query.setParameter("branchOid", branchOid);
			query.setParameter("secTypeOid", secTypeOid);
			query.setParameter("opStat", USConstants.ONAY);

			List<ECBranchCpcity> branchCpctyList = query.list();
			if (!branchCpctyList.isEmpty())
				return branchCpctyList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static ECBranchCpcity getBranchCpacity(String mbrIdOid, String branchOid, String secTypeOid, String opStat,
	                boolean checkCapacity) throws CSException {
		List<String> opStatList = new ArrayList<>();
		opStatList.add(opStat);

		return getBranchCpacity(mbrIdOid, branchOid, secTypeOid, opStatList, checkCapacity);
	}

	@SuppressWarnings("unchecked")
	public static ECBranchCpcity getBranchCpacity(String mbrIdOid, String branchOid, String secTypeOid,
	                List<String> opStatList, boolean checkCapacity) throws CSException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select branchCapacity from ECBranchCpcity branchCapacity, ECBranch branch ");
			queryBuilder.append(" where branchCapacity.branch.objid = branch.objid ");
			queryBuilder.append("   and branch.objid                = :branchOid ");
			queryBuilder.append("   and branch.mbrIdOid             = :mbrIdOid ");
			queryBuilder.append("   and branchCapacity.secTypeOid   = :secTypeOid ");
			queryBuilder.append("   and branchCapacity.opStat      in (:opStatList) ");

			if (checkCapacity)
				queryBuilder.append(" and branchCapacity.capacity  != 0 ");

			Session session = HibernateUtil.getSession();

			Query<ECBranchCpcity> branchCapacityQuery = session.createQuery(queryBuilder.toString());
			branchCapacityQuery.setParameter(QUERY_PARAM_BRANCH_OID, branchOid);
			branchCapacityQuery.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			branchCapacityQuery.setParameter(QUERY_PARAM_SEC_TYPE_OID, secTypeOid);
			branchCapacityQuery.setParameterList(QUERY_PARAM_OP_STAT_LIST, opStatList);
			List<ECBranchCpcity> branchCapacityList = branchCapacityQuery.list();
			if (!branchCapacityList.isEmpty())
				return branchCapacityList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static Boolean getECLdwhDetail(String mbrIdOid, String detClassCode) throws KSPException {
		Boolean active = false;
		try {
			Session session = HibernateUtil.getSession();

			Query<String> query = session.createQuery(
			                "select eld.secTypeCodes from ECLdwhDetail eld where eld.mbrIdOid = :mbrIdOid and eld.opStat = 'ON' ");
			query.setParameter("mbrIdOid", mbrIdOid);

			List<String> secTypeCodeList = query.list();
			if (!secTypeCodeList.isEmpty()) {
				String secClassCode = secTypeCodeList.get(0);
				String[] oiServicesArray = StringUtils.split(secClassCode, ",");
				for (int i = 0; i < oiServicesArray.length; i++) {
					if (oiServicesArray[i].equals(detClassCode)) {
						active = true;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return active;
	}

	public static BigDecimal getTotalBranchCpacity(String mbrIdOid) throws KSPException {
		Session session = null;
		ECBranch ecb = null;
		BigDecimal totalCapacity = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ecb from ECBranch ecb where ecb.mbrIdOid = :mbrIdOid ");
			query.setParameter("mbrIdOid", mbrIdOid);
			List<?> branch = query.list();
			for (int i = 0; i < branch.size(); i++) {
				ecb = (ECBranch) branch.get(i);
				Set<?> cpcitySet = ecb.getEcBranchCpcity();
				Iterator<?> it = cpcitySet.iterator();
				ECBranchCpcity ecbc = null;
				while (it.hasNext()) {
					ecbc = (ECBranchCpcity) it.next();
					totalCapacity = totalCapacity.add(ecbc.getCapacity());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return totalCapacity;
	}

	public static BigDecimal getTotalBranchCpacityForUpdatedBranch(String mbrIdOid, String branchOid, String secTypeOid)
	                throws KSPException {
		Session session = null;
		ECBranchCpcity ecbc = null;
		BigDecimal totalCapacity = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select distinct branchCapacity from ECBranch ecb, ECBranchCpcity branchCapacity where branchCapacity.branch.objid=ecb.objid and branchCapacity.opStat = 'ON' and ecb.mbrIdOid = :mbrIdOid and branchCapacity.branch.objid =:branchOid  and branchCapacity.secTypeOid != :secTypeOid ");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("branchOid", branchOid);
			query.setParameter("secTypeOid", secTypeOid);
			List<?> branchCapacity = query.list();
			for (int i = 0; i < branchCapacity.size(); i++) {
				ecbc = (ECBranchCpcity) branchCapacity.get(i);
				totalCapacity = totalCapacity.add(ecbc.getCapacity());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return totalCapacity;
	}

	public static BigDecimal getTotalBranchCpacityForOtherBranch(String mbrIdOid, String branchOid)
	                throws KSPException {
		Session session = null;
		ECBranchCpcity ecbc = null;
		BigDecimal totalCapacity = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select distinct branchCapacity from ECBranch ecb, ECBranchCpcity branchCapacity where branchCapacity.branch.objid=ecb.objid and branchCapacity.opStat = 'ON' and ecb.mbrIdOid = :mbrIdOid and branchCapacity.branch.objid != :branchOid ");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("branchOid", branchOid);
			List<?> branchCapacity = query.list();
			for (int i = 0; i < branchCapacity.size(); i++) {
				ecbc = (ECBranchCpcity) branchCapacity.get(i);
				totalCapacity = totalCapacity.add(ecbc.getCapacity());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return totalCapacity;
	}

	public static BigDecimal getTotalBalance(String detClassCode, String branchCode) throws KSPException {
		Session session = null;
		Balance balance = null;
		BigDecimal totalBalance = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select bal from ECBranch ecb, ECIsinDetail ecd, IsinsMic mic, Isin isin, Balance bal"
			                                + " where ecb.objid = ecd.branch and ecd.isinMic.objid = mic.objid and mic.isin.objid = isin.objid"
			                                + " and isin.detClassCode = :detClassCode and ecb.branchCode = :branchCode"
			                                + " and mic.objid = bal.isinMicOid and bal.isLast = 'E' ");
			query.setParameter("detClassCode", detClassCode);
			query.setParameter("branchCode", branchCode);
			List<?> balanceList = query.list();
			for (int i = 0; i < balanceList.size(); i++) {
				balance = (Balance) balanceList.get(i);
				totalBalance = totalBalance.add(balance.getBalance());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return totalBalance;
	}

	public static BigDecimal getTotalCpacity(String mbrIdOid) throws KSPException {
		Session session = null;
		BigDecimal totalCapacity = new BigDecimal(0);
		try {
			session = HibernateUtil.getSession();

			Query q = session.createQuery(
			                "select ecd from ECLdwhDetail ecd where ecd.opStat in(:opStat) and ecd.mbrIdOid= :mbrIdOid");
			q.setParameter("opStat", USConstants.ONAY);
			q.setParameter("mbrIdOid", mbrIdOid);
			List<?> detailList = q.list();
			ECLdwhDetail ecd;
			if (detailList.size() > 0) {
				ecd = (ECLdwhDetail) detailList.get(0);
				totalCapacity = ecd.getCapacity();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return totalCapacity;
	}

	public static ECLdwhDetail getTotalECLdwhDetail(String mbrIdOid) throws KSPException {
		Session session = null;
		ECLdwhDetail ecd = null;
		try {
			session = HibernateUtil.getSession();

			Query q = session.createQuery(
			                "select ecd from ECLdwhDetail ecd where ecd.opStat in(:opStat) and ecd.mbrIdOid= :mbrIdOid");
			q.setParameter("opStat", USConstants.ONAY);
			q.setParameter("mbrIdOid", mbrIdOid);
			List<?> detailList = q.list();

			if (detailList.size() > 0) {
				ecd = (ECLdwhDetail) detailList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return ecd;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_ELUS_CREATE_EC_OP_TRANSACTIONS)
	public SP createEcOpTransactions(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		String addDefCodeOid = spIn.getAsString("ADD_DEF_CODE_OID");
		String amount = spIn.getAsString("AMOUNT");

		String isinMicOid = spIn.getAsString("ISIN_MIC_OID");
		String opStat = spIn.getAsString("OP_STAT");
		String refNo = spIn.getAsString("REF_NO");
		ECOpTransaction opTransaction = new ECOpTransaction();
		try {

			session = HibernateUtil.getSession();
			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);

			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);
			opTransaction.setAddDefCodeOid(addDefCodeOid);
			opTransaction.setAmount(new BigDecimal(amount));
			opTransaction.setBranchCapacityOid(
			                getEcBranchCapacity(opEntry.getEcBranch().getObjid(), isinMic.getIsin().getDetClassCode())
			                                .getObjid());

			opTransaction.setEcOperationEntry(opEntry);
			opTransaction.setIsinMicOid(isinMicOid);
			opTransaction.setOpDate(new MKKDateTime().getDateTime());
			opTransaction.setOpStat(opStat);
			opTransaction.setOpType(USConstants.OP_TYPE_CANCEL);
			session.save(opTransaction);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static void createEcTransaction(String addDefCodeOid, BigDecimal instAmount, ECOperationEntry opEntry,
	                String isinMicOid, String opStat)
	                throws KSPException {
		ECOpTransaction opTransaction = new ECOpTransaction();
		try {
			Session session = HibernateUtil.getSession();
			IsinsMic isinMic = session.get(IsinsMic.class, isinMicOid);
			opTransaction.setAddDefCodeOid(addDefCodeOid);
			opTransaction.setAmount(instAmount);
			opTransaction.setBranchCapacityOid(
			                getEcBranchCapacity(opEntry.getEcBranch().getObjid(), isinMic.getIsin().getDetClassCode())
			                                .getObjid());
			opTransaction.setEcOperationEntry(opEntry);
			opTransaction.setIsinMicOid(isinMicOid);
			opTransaction.setOpDate(new MKKDateTime().getDateTime());
			opTransaction.setOpStat(opStat);
			opTransaction.setOpType(USConstants.OP_TYPE_CANCEL);
			session.save(opTransaction);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void updateEcTransactions(String opEntryOid, String opType, String opStat, BigDecimal amount,
	                boolean isUpdateAmount) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder updateQueryBuilder = new StringBuilder();
			updateQueryBuilder.append("update ECOpTransaction eot ");
			updateQueryBuilder.append("   set eot.opStat = :opStat ");
			if (isUpdateAmount)
				updateQueryBuilder.append(" , eot.amount = :amount ");

			updateQueryBuilder.append("where eot.ecOperationEntry.objid = :opEntryOid ");
			updateQueryBuilder.append("  and eot.opType = :opType ");

			Query<?> updateQuery = session.createQuery(updateQueryBuilder.toString());
			updateQuery.setParameter("opEntryOid", opEntryOid);
			updateQuery.setParameter("opType", opType);
			updateQuery.setParameter("opStat", opStat);
			if (isUpdateAmount)
				updateQuery.setParameter("amount", amount);

			int updatedRecordCount = updateQuery.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "updateEcTransactions >> " + updatedRecordCount + " record(s) updated");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP getIsinFromIsinMicOid(String isinMicOid) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(isinSP);
	}

	/**
	 * branchCode ve branchName'e göre branchOid geri döner.
	 * 
	 * @param branchCode, branchName
	 * @throws KSPException
	 * @return
	 */
	public static SP getBranchOid(String branchCode, String memberIDOID) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select branch from ECBranch branch " +
			                "where branch.branchCode =:branchCode and branch.mbrIdOid=:memberIDOID");

			query.setParameter("branchCode", branchCode);
			query.setParameter("memberIDOID", memberIDOID);

			List list = query.list();

			if (list.size() == 1) {
				ECBranch branch = (ECBranch) list.get(0);
				spOut.put("BRANCH_OID", branch.getObjid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * ürün tiplerini döner.
	 * 
	 * @param commudityType
	 * @throws KSPException
	 * @return
	 */
	public static SP getCommodityType(String secType, boolean isOnlyActive) throws KSPException {
		try {
			String secTypeOid = "";
			if (StringUtils.isNotBlank(secType))
				secTypeOid = USUtil.getSecTypeByCode(secType).getAsString(PARAM_KEY_SEC_TYPE_OID);

			return getCommodityTypeList(secTypeOid, isOnlyActive);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	

	public static SP getCommodityTypeList(String secTypeOid, boolean isOnlyActive) throws KSPException {
		SP spOut = new SP();
		try {
			List<ECCommodityType> commTypeList = CacheHelper.getCacheAllListByCacheName(ECCommodityType.class);
			int index = 0;

			// Sorting list
			Comparator<ECCommodityType> typeComparator = (t1, t2) -> t1.getCommCode().compareTo(t2.getCommCode());
			Collections.sort(commTypeList, typeComparator);

			for (ECCommodityType ecCommType : commTypeList) {
				if ((StringUtils.isBlank(secTypeOid) || ecCommType.getSecTypeCode().equals(secTypeOid))
				        && (!isOnlyActive || ecCommType.isActive())) {
					spOut.put(PARAM_KEY_COMMODITY_TYPE, index, 0, ecCommType.getObjid());
					spOut.put(PARAM_KEY_COMMODITY_TYPE, index, 1,
					        ecCommType.getCommCode() + " - " + ecCommType.getCommDesc());
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * ürün sınıflarını geri döner.
	 * 
	 * @param commudityType
	 * @throws KSPException
	 * @return
	 */
	public static SP getCommodityClass(String commTypeOid, boolean isOnlyActive) throws KSPException {
		SP spOut = new SP();
		try {
			Collection<ECCommClass> classList = CacheHelper.getCacheAllListByCacheName(ECCommClass.class);
			int index = 0;
			for (ECCommClass ecCommClass : classList) {
				if ((StringUtils.isBlank(commTypeOid) || ecCommClass.getCommTypeObjid().equals(commTypeOid))
				                && (!isOnlyActive || ecCommClass.isActive())) {
					spOut.put("COMMODITY_CLASS", index, 0, ecCommClass.getObjid());
					spOut.put("COMMODITY_CLASS", index, 1,
					                ecCommClass.getClassCode() + " - " + ecCommClass.getClassDesc());
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * ürün gruplarını döner
	 * 
	 * @param branchCode, branchName
	 * @throws KSPException
	 * @return
	 */
	public static SP getCommodityGroup(String commTypeOid, boolean isOnlyActive) throws KSPException {
		SP spOut = new SP();
		try {
			Collection<ECCommGroup> groupList = CacheHelper.getCacheAllListByCacheName(ECCommGroup.class);
			int index = 0;
			for (ECCommGroup ecGroup : groupList) {
				if ((StringUtils.isBlank(commTypeOid) || ecGroup.getCommTypeObjid().equals(commTypeOid))
				                && (!isOnlyActive || ecGroup.isActive())) {
					spOut.put("COMMODITY_GROUP", index, 0, ecGroup.getObjid());
					spOut.put("COMMODITY_GROUP", index, 1, ecGroup.getGroupCode() + " - " + ecGroup.getGroupDesc());
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * ürün alt guruplarını döner.
	 * 
	 * @param branchCode, branchName
	 * @throws KSPException
	 * @return
	 */
	public static SP getCommoditySubGroup(String groupOid, boolean isOnlyActive) throws KSPException {
		SP spOut = new SP();
		try {
			Collection<ECCommSubGroup> subGroupList = CacheHelper.getCacheAllListByCacheName(ECCommSubGroup.class);
			int index = 0;
			for (ECCommSubGroup ecSubGroup : subGroupList) {
				if ((StringUtils.isBlank(groupOid) || StringUtils.equals(ecSubGroup.getGroupObjid(), groupOid))
				                && (!isOnlyActive || ecSubGroup.isActive())) {
					spOut.put("COMMODITY_SUBGROUP", index, 0, ecSubGroup.getObjid());
					spOut.put("COMMODITY_SUBGROUP", index, 1,
					                ecSubGroup.getSubGroupCode() + " - " + ecSubGroup.getSubGroupDesc());
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * ürün tip detay bilgisini döner
	 * 
	 * @param branchCode, branchName
	 * @throws KSPException
	 * @return
	 */
	public static SP getCommodityTypeDetail(String commOid) throws KSPException {
		SP spOut = new SP();
		try {
			ECCommodityType comTypeDetail = CacheHelper.getCacheByOid(commOid, ECCommodityType.class);
			if (comTypeDetail != null) {
				spOut.put("COMM_UNIT", comTypeDetail.getCommUnit().toString());
				spOut.put("COMM_OP_COEFFICIENT", comTypeDetail.getCommOpCoefficient().toString());
				spOut.put("MINIMUM_AMOUNT", comTypeDetail.getMinimumAmount().toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static java.util.Date getLastStorageDate(String secTypeOid, String period, boolean isOnlyActive)
	                throws KSPException {
		try {
			if (StringUtils.isBlank(secTypeOid))
				return null;

			ECCommStorageDate commStorageDate = getECCommStorageDate(secTypeOid, period, isOnlyActive);
			if (commStorageDate != null)
				return commStorageDate.getLastStorageDate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static java.util.Date getFirstStorageDate(String secTypeOid, String period) throws KSPException {
		try {
			if (StringUtils.isBlank(secTypeOid))
				return null;

			ECCommStorageDate commStorageDate = getECCommStorageDate(secTypeOid, period, true);
			if (commStorageDate != null)
				return commStorageDate.getFirstStorageDate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static ECCommStorageDate getECCommStorageDate(String secTypeOid, String period, boolean isOnlyActive)
	                throws KSPException {
		try {
			if (StringUtils.isBlank(secTypeOid))
				return null;

			List<FilterParam> keyValuePairList = new ArrayList<>();
			keyValuePairList.add(new FilterParam("secTypeCodeOid", secTypeOid));
			keyValuePairList.add(new FilterParam("period", period));
			if (isOnlyActive)
				keyValuePairList.add(new FilterParam("status", KSPConstants.ACTIVE));

			Collection<Object> dateList = CacheHelper.getAll(ECCommStorageDate.class, keyValuePairList);
			if (!dateList.isEmpty())
				return (ECCommStorageDate) dateList.iterator().next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static SP getDepoDayCountFrom(CSBag bagIn) throws CSException {
		SP strSP = new SP();
		StringBuilder sb = new StringBuilder();

		sb.append("	SELECT DATE_OID, ");
		sb.append("	ACC_OID, ");
		sb.append("	IMKB_REG_NO, ");
		sb.append("	SUB_ACC_OID, ");
		sb.append("	ISIN_MIC_OID, ");
		sb.append("	ADD_DEF_OID, ");
		sb.append("	TARIH, ");
		sb.append("	OBJID, ");
		sb.append("	MAX (GREATEST (TO_DATE(?,'YYYYMMDD') - TARIH, 0)) GUN, ");
		sb.append("	SUM ( ");
		sb.append("	CASE ");
		sb.append("	WHEN ?>=TOPLAM_GIRIS THEN GIRIS_ADET ELSE ?-(TOPLAM_GIRIS-GIRIS_ADET)  ");
		sb.append("	END ) ADET ");
		sb.append("	FROM (SELECT DATE_OID, ");
		sb.append("	ACC_OID, ");
		sb.append("	IMKB_REG_NO, ");
		sb.append("	SUB_ACC_OID, ");
		sb.append("	ISIN_MIC_OID, ");
		sb.append("	ADD_DEF_OID, ");
		sb.append("	AMOUNT GIRIS_ADET, ");
		sb.append("	TARIH, ");
		sb.append("	OBJID, ");
		sb.append("	SUM ( ");
		sb.append("	AMOUNT) ");
		sb.append("	OVER (PARTITION BY ACC_OID, ISIN_MIC_OID, ADD_DEF_OID ");
		sb.append("	ORDER BY TARIH ASC) ");
		sb.append("	AS TOPLAM_GIRIS, ");
		sb.append("	SUM (AMOUNT) ");
		sb.append("	OVER (PARTITION BY ACC_OID, ISIN_MIC_OID, ADD_DEF_OID) ");
		sb.append("	AS SON_BAKIYE ");
		sb.append("	FROM ELUS_01 A ");
		sb.append("	WHERE DATE_OID = ? ");
		sb.append("	AND  AMOUNT > 0 ");
		sb.append("	AND  ACC_OID = ? ");
		sb.append("	AND ISIN_MIC_OID = ? ");
		sb.append("	AND ADD_DEF_OID = ? ");
		sb.append("	AND SUB_ACC_OID = ?  ) ");
		sb.append("	GROUP BY DATE_OID, ");
		sb.append("	ACC_OID, ");
		sb.append("	IMKB_REG_NO, ");
		sb.append("	SUB_ACC_OID, ");
		sb.append("	ISIN_MIC_OID, ");
		sb.append("	ADD_DEF_OID, ");
		sb.append("	TARIH, ");
		sb.append("	OBJID ");
		sb.append("	HAVING SUM ( ");
		sb.append("	CASE ");
		sb.append("	WHEN ?>=TOPLAM_GIRIS THEN GIRIS_ADET ELSE ?-(TOPLAM_GIRIS-GIRIS_ADET)  ");
		sb.append("	END ) >0 ");

		strSP.put("SQL_STR", sb.toString());
		return strSP;
	}

	@SuppressWarnings("unchecked")
	public static SP getSecTypeByCode(String secTypeCode) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select secType from SecType as secType, SecClasses as secClass ");
			queryBuilder.append(" where secType.secClassCodeOid = secClass.objid ");
			queryBuilder.append("   and secClass.secClassCode   = :secClassCode  ");
			queryBuilder.append("   and secType.secTypeCode     = :sectypeCode   ");

			Query<SecType> query = session.createQuery(queryBuilder.toString());
			query.setParameter("secClassCode", KSPConstants.SECURITY_CLASS_CODE_EUS);
			query.setParameter("sectypeCode", secTypeCode);
			List<SecType> list = query.list();
			if (!list.isEmpty()) {
				SecType secType = list.get(0);
				spout.put("SEC_TYPE_OID", secType.getObjid());
				spout.put("SEC_CLASS_OID", secType.getSecClassCodeOid());
				spout.put("SEC_TYPE_DESC", secType.getSecTypeDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	public static SP getAllSecTypes() throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> querySecType = session
			                .createQuery("select st.secTypeCode, st.secTypeDesc from SecType as st, SecClasses as sc " +
			                                "where st.secClassCodeOid = sc.objid and sc.secClassCode =:secClassCode  order by st.secTypeCode ");
			querySecType.setParameter("secClassCode", KSPConstants.SECURITY_CLASS_CODE_EUS);
			List list = querySecType.list();

			Object[] row = null;

			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);
				spOut.put("LIST", i, 0, row[0].toString());
				spOut.put("LIST", i, 1, row[1].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_ELUS_ANALYSE_EXPORT_AMOUNT)
	public SP analysisOfExportAmount(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		SP spout = new SP();

		String isinMicOid = spin.getAsString("ISIN_MIC_OID");
		try {
			StringBuilder sqlBuilder = new StringBuilder();
			sqlBuilder.append("SELECT OP_TYPE, SUM(AMOUNT) TOTAL_AMOUNT");
			sqlBuilder.append("  FROM EC_ANALYZE_AMOUNT_OPERATIONS ");
			sqlBuilder.append(" WHERE OP_STAT       = 'ON'");
			sqlBuilder.append("   AND RECORD_STATUS = 'A' ");
			sqlBuilder.append("   AND ISIN_MIC_OID  =  ?");
			sqlBuilder.append(" GROUP BY OP_TYPE");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlBuilder.toString());
			pstmt.setString(1, isinMicOid);
			result = pstmt.executeQuery();

			BigDecimal incAmount = BigDecimal.ZERO;
			BigDecimal decAmount = BigDecimal.ZERO;
			BigDecimal exportAmount = BigDecimal.ZERO;
			while (result.next()) {
				switch (result.getString("OP_TYPE")) {
				case USConstants.OP_TYPE_INC:
					incAmount = result.getBigDecimal("TOTAL_AMOUNT");
					break;
				case USConstants.OP_TYPE_DEC:
					decAmount = result.getBigDecimal("TOTAL_AMOUNT");
					break;
				case USConstants.OP_TYPE_EXPORT:
					exportAmount = result.getBigDecimal("TOTAL_AMOUNT");
					break;
				default:
					break;
				}
			}

			spout.put("INC_AMOUNT", incAmount);
			spout.put("DEC_AMOUNT", decAmount);
			spout.put("EXPORT_AMOUNT", exportAmount);
			spout.put("NET_AMOUNT", incAmount.subtract(decAmount).subtract(exportAmount));

			StringBuilder logBuilder = new StringBuilder();
			logBuilder.append("analysisOfExportAmount >> [ " + isinMicOid + " ] ");
			logBuilder.append("\n");
			logBuilder.append("INC_AMOUNT = " + incAmount);
			logBuilder.append("\n");
			logBuilder.append("DEC_AMOUNT = " + decAmount);
			logBuilder.append("\n");
			logBuilder.append("EXPORT_AMOUNT = " + exportAmount);
			logBuilder.append("\n");
			logBuilder.append("NET_AMOUNT = " + spout.getAsString("NET_AMOUNT"));

			MkkLogger.log(MkkLevel.INFO, logBuilder.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return spout;
	}

	// MKK_REPORT_DEPO_GUN_SAYISI
	@AuroraService(serviceName = AuroraServiceEnum.MKK_REPORT_DEPO_GUN_SAYISI, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_REPORT_DEPO_GUN_SAYISI)
	public static CSBag reportDepoGunSayisi(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String isin = inBag.get("ISIN").toString();
			String accOid = inBag.get("ACC_OID").toString();
			SP isinSP = new SP();
			isinSP.put("ISIN", isin);
			isinSP.put("MIC", KSPConstants.MICS_ELUS);
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinSP = ServiceExecuter.execute(isinSP);
			String subAccount = inBag.existsBagKey("SUB_ACCOUNT") ? inBag.get("SUB_ACCOUNT").toString()
			                : KSPConstants.SERBEST;

			ECOperationEntry opEntry = getOperationEntryByRefNo(inBag.get("REF_NO").toString(),
			                inBag.get("OP_TYPE").toString());
			if (null == opEntry)
				throw new KSPException(ErrorConstants.US101_errorCode,
				                "İşlem gören (ELÜS İhraç İşlemleri tablosunda yer alan) referans numarasına ait kayıt bulunmamaktadır.");

			SP transSP = getOpTransactionOid(opEntry.getObjid(), inBag.get("OP_TYPE").toString());

			if (transSP.isEmpty()) {
				return outBag;
			}

			session = HibernateUtil.getSession();
			ECOpTransaction opTrans = session.get(ECOpTransaction.class, transSP.getAsString("LIST", 0, "OBJID"));

			SP spDepo = getDepositDayCount(inBag.get("AMOUNT").toBigDecimal(), accOid,
			                isinSP.getAsString("ISIN_MIC_OID"),
			                opTrans.getAddDefCodeOid(), subAccount);

			for (int i = 0; i < spDepo.getSize("TABLE"); i++) {
				outBag.put("TABLE", i, "ISIN", isin);
				outBag.put("TABLE", i, "GUN", spDepo.get("TABLE", i, "GUN").toString());
				outBag.put("TABLE", i, "AMOUNT", spDepo.get("TABLE", i, "AMOUNT").toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}

	public static SP getDepositDayCount(BigDecimal amount, String accOid, String isinMicOid, String addDefCodeOid,
	                String subAccount)
	                throws KSPException {
		SP spDepo = null;

		String key = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_US_DEPO_LOOK_VERA_OR_MKS, "0")
		                .getKeyValue();
		if (StringUtils.equals(USConstants.LOOK_VERA, key))
			spDepo = runElusVeraProcedure(amount, accOid, isinMicOid, addDefCodeOid, subAccount);
		else
			spDepo = getElusBalanceLogDepositDayCount(amount, accOid, isinMicOid, addDefCodeOid, subAccount);

		return spDepo;
	}

	public static SP getDepositDayCountByTransactions(BigDecimal amount, String accOid, String isinMicOid,
	                String addDefCodeOid, String subAccount, List<String> instOidList) throws KSPException {
		String key = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_US_DEPO_LOOK_VERA_OR_MKS, "0")
		                .getKeyValue();

		if (StringUtils.equals(USConstants.LOOK_VERA, key))
			return runElusVeraProcedure(amount, accOid, isinMicOid, addDefCodeOid, subAccount);
		else {
			SP serviceSP = new SP();
			serviceSP.put("AMOUNT", amount);
			int index = 0;
			for (String instOid : instOidList)
				serviceSP.put("INST_OID_LIST", index++, "INST_OID", instOid);

			serviceSP.setServiceName(MksServiceEnum.GET_ELUS_LOG_BY_ENTRY_DEPOSIT_DAY_COUNT);
			return ServiceExecuter.execute(serviceSP);
		}
	}

	public static SP getElusBalanceLogDepositDayCount(BigDecimal amount, String accOid, String isinMicOid,
	                String addDefCodeOid, String subAccount)
	                throws KSPException {

		MkkLogger.log(MkkLevel.INFO,
		                "getElusBalanceLogDepositDayCount >> amount : " + amount + ", accOid : " + accOid
		                                + ", isinMicOid : " + isinMicOid + ", addDefCodeOid : " + addDefCodeOid
		                                + ", subAccount : "
		                                + subAccount);

		SP spDepo = new SP();
		spDepo.put("ADD_DEF_CODE_OID", addDefCodeOid);
		spDepo.put("SUB_ACCOUNT_OID", new SubAccountModel().findBySubAccCode(subAccount).getObjid());
		spDepo.put("AMOUNT", amount);
		spDepo.put("ACC_ID_OID", accOid);
		spDepo.put("ISIN_MIC_OID", isinMicOid);
		spDepo.setServiceName(MksServiceEnum.GET_ELUS_LOG_DEPOSIT_DAY_COUNT);
		spDepo = ServiceExecuter.execute(spDepo);
		return spDepo;
	}

	public static SP runElusVeraProcedure(BigDecimal amount, String accOid, String isinMicOid, String addDefCodeOid,
	                String subAccount)
	                throws KSPException {

		MkkLogger.log(MkkLevel.INFO,
		                "runElusVeraProcedure >> amount : " + amount + ", accOid : " + accOid + ", isinMicOid : "
		                                + isinMicOid + ", addDefCodeOid : " + addDefCodeOid + ", subAccount : "
		                                + subAccount);

		SP spDepo = new SP();
		spDepo.put("ADD_DEF_CODE_OID", addDefCodeOid);
		spDepo.put("ACC_ID_OID", accOid);
		spDepo.put("ISIN_MIC_OID", isinMicOid);
		spDepo.setServiceName(MksServiceEnum.ELUS_RUN_STOCK_PROCEDURE);
		ServiceExecuter.executeInNewTx(spDepo);

		spDepo = new SP();
		spDepo.put("ADD_DEF_CODE_OID", addDefCodeOid);
		spDepo.put("SUB_ACCOUNT_NO", subAccount);
		spDepo.put("AMOUNT", amount);
		spDepo.put("ACC_ID_OID", accOid);
		spDepo.put("ISIN_MIC_OID", isinMicOid);
		spDepo.setServiceName(MksServiceEnum.ELUS_GET_DEPO_GUN_SAYISI);
		spDepo = ServiceExecuter.execute(spDepo);
		return spDepo;
	}

	// ELUS_RUN_STOCK_PROCEDURE
	@MksService(serviceName = MksServiceEnum.ELUS_RUN_STOCK_PROCEDURE)
	public SP runElusProcedureByAccount(SP spin) throws KSPException {
		Connection conn = null;
		CallableStatement cstmt = null;
		SP spOut = null;
		try {
			int index = 0;
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			cstmt = conn.prepareCall("{call VERA.PCK_ELUS_DEPO_GUN.SP_ELUS_01_RUN_02(?,?,?)}");
			cstmt.setString(++index, spin.getAsString("ACC_ID_OID")); // hesap
			cstmt.setString(++index, spin.getAsString("ISIN_MIC_OID")); // isin
			cstmt.setString(++index, spin.getAsString("ADD_DEF_CODE_OID")); // ek
			                                                                // tanım

			cstmt.execute();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(cstmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}

	public static SP call_ACCESS_CONTROL_GET_MSG_FUNCTION(String msgFuncCode) throws KSPException {
		SP spMsgFunc = new SP();
		spMsgFunc.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		spMsgFunc.put("MSG_FUNC_CODE", msgFuncCode);
		return ServiceExecuter.execute(spMsgFunc);
	}

	@SuppressWarnings("unchecked")
	public static List<ECTuribTransaction> getTuribNewTransaction(String orderID) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<ECTuribTransaction> query = session
			                .createQuery("select tt from ECTuribTransaction tt where tt.orderID = :orderID");
			query.setParameter("orderID", orderID);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static ECExchangeContract getExchContractInfo(String commercialExchangeName, String orderSeqNo)
	                throws KSPException {
		Session session = null;
		Iterator<ECExchangeContract> iterator = null;
		try {
			session = HibernateUtil.getSession();
			Query<ECExchangeContract> query = session.createQuery("select ec from ECExchangeContract ec "
			                + "where ec.commercialExchangeName = :commercialExchangeName "
			                + "  and ec.orderSeqNo = :orderSeqNo"
			                + "  and ec.settlementDate = :settlementDate");

			query.setParameter("commercialExchangeName", commercialExchangeName);
			query.setParameter("orderSeqNo", orderSeqNo);
			query.setParameter("settlementDate", new MKKDateTime(true).getTime());

			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static ECExchangeContractsDepository getExchangeContractsDepositoryRecords(String commercialExchangeName,
	                String tbOrderSeqNo, boolean exceptFileName) throws KSPException {
		Session session = null;
		Iterator<ECExchangeContractsDepository> iterator = null;
		try {
			session = HibernateUtil.getSession();
			String queryStr = "select contDep from ECExchangeContractsDepository contDep "
			                + " where contDep.commercialExchangeName = :commercialExchangeName "
			                + " and contDep.tbOrderSeqNo = :tbOrderSeqNo "
			                + " and contDep.fileDate = to_date(:fileDate,'yyyyMMdd')";
			if (exceptFileName)
				queryStr += " and contDep.fileName is not null";

			Query<ECExchangeContractsDepository> query = session.createQuery(queryStr);
			query.setParameter("commercialExchangeName", commercialExchangeName);
			query.setParameter("tbOrderSeqNo", tbOrderSeqNo);
			query.setParameter("fileDate", new MKKDateTime(true).toDateString());
			iterator = query.iterate();
			if (iterator.hasNext()) {
				return iterator.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static String getFileNameByTbName(String commercialExchangeName) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ecd.file_name ");
			queryBuilder.append("  FROM ec_exch_contracts_depository ecd ");
			queryBuilder.append(" WHERE ecd.tb_name = :tbName ");
			queryBuilder.append("   AND ecd.file_name IS NOT NULL ");
			queryBuilder.append("   AND ecd.file_date = TO_DATE (:fileDate, 'yyyyMMdd') ");
			queryBuilder.append(" ORDER BY ecd.creation_date DESC ");

			NativeQuery<String> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter("tbName", commercialExchangeName);
			query.setParameter("fileDate", new MKKDateTime(true).toDateString());
			query.setMaxResults(1);
			List<String> list = query.list();
			if (list.size() > 0)
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	public static boolean isDvpContactInfoExists(String orderSeqNo, String isinMicOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			                "select dc from DVPContract dc where dc.tbOrderSeq = :orderSeqNo and dc.valorDate = :valorDate and dc.dvpOpStat <> 'SL' and dc.isinMicOid = :isinMicOid");
			query.setParameter("orderSeqNo", orderSeqNo);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("valorDate", new MKKDateTime(true).getTime());

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static boolean checkRefNo(String reference) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
			                .createQuery("select ece from ECOperationEntry ece where ece.reference = :reference");
			query.setParameter("reference", reference);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static boolean isContractDepositoryInfoExists(String commercialExchangeName, String orderSeqNo,
	                boolean exceptFileName) throws KSPException {
		return getExchangeContractsDepositoryRecords(commercialExchangeName, orderSeqNo, exceptFileName) != null;
	}

	public static String getExchTranDate(String xMarket, String settlementDate) throws KSPException {

		try {
			Session session = null;
			session = HibernateUtil.getSession();
			Query<?> query = session
			                .createQuery("select calendar.exchTranDate from SettlementCalender calendar "
			                                + " where calendar.marketOid = :marketOid "
			                                + "   and calendar.settlementDate = TO_DATE( :settlementDate , 'YYYYMMDD')");

			query.setParameter("marketOid", getDefinedXMarket(xMarket, null).getAsString("XMARKET_OID"));
			query.setParameter("settlementDate", settlementDate);

			Iterator<?> iterator = query.iterate();
			if (iterator.hasNext()) {
				return (String) iterator.next();
			}
			else
				throw new KSPException(ErrorConstants.US51_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return settlementDate;
	}

	public static SP getDefinedXMarket(String xMarketCode, String xMarketOid) throws KSPException {
		SP spIn = new SP();

		if (xMarketCode != null && !xMarketCode.equals(""))
			spIn.put("XMARKET_CODE", xMarketCode);

		if (xMarketOid != null && !xMarketOid.equals(""))
			spIn.put("XMARKET_OID", xMarketOid);

		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		return ServiceExecuter.execute(spIn);
	}

	public static String getDefinedMic(String mic) throws KSPException {
		SP spIn = new SP();

		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		spIn.put("MIC", mic);

		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MIC_OID"))
			return spOut.getAsString("MIC_OID");
		return null;
	}

	@SuppressWarnings("unchecked")
	public static String getEcTransaction(String opEntryOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<String> query = session
			                .createQuery("select sad.addDefCode from ECOpTransaction opt,SecAdditionalDef sad where opt.ecOperationEntry.objid = :opEntryOid and sad.objid = opt.addDefCodeOid  ");
			query.setParameter("opEntryOid", opEntryOid);
			List<String> list = query.list();
			if (list.size() > 0)
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_CREATE_UPDATE_ISIN_MIC_LOG)
	public SP createandUpdateIsinMicLog(SP spIn) throws KSPException {
		try {
			SP tempSP = new SP();

			Session session = HibernateUtil.getSession();
			IsinsMic im = session.get(IsinsMic.class, spIn.getAsString(USConstants.ISIN_MIC_OID));

			if (StringUtils.equals(im.getSecStat(), BORSA_ISLEM_YASAGI)) {
				im.setSecStat(KSPConstants.NORMAL_YASAKSIZ);
				session.update(im);

				tempSP.put("ISIN_MIC_OID", im.getObjid());
				tempSP.put("MSG_ID_OID", spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				tempSP.put("LOG_FIELD_NAME", "SEC_STAT");
				tempSP.put("OLD_VALUE", BORSA_ISLEM_YASAGI);
				tempSP.put("NEW_VALUE", KSPConstants.NORMAL_YASAKSIZ);
				tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
				ServiceExecuter.execute(tempSP);

				session.flush();

				return tempSP;
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_RUN_STOCK_DAY_COUNT_PROCEDURE)
	public SP runElusProcedureByDate(SP spin) throws KSPException {
		Connection conn = null;
		CallableStatement cstmt = null;
		SP spOut = null;

		try {
			MKKDateTime procDate = spin.existsAndNotBlank("DATE") ? new MKKDateTime(spin.getAsString("DATE"))
			                : new MKKDateTime(true);

			MkkLogger.log(MkkLevel.INFO, "runElusProcedureByDate >> Date : " + procDate.toDateString());

			// calling procedure
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			cstmt = conn.prepareCall("{call VERA.PCK_ELUS_DEPO_GUN.SP_ELUS_DEPO_GUN_SAYI (?)}");
			cstmt.setDate(1, new Date(procDate.getTimeInMillies()));
			cstmt.execute();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(cstmt);
			JdbcUtil.close(conn);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_RUN_TBBLK_TBBLI_PROCEDURE)
	public SP runElusTBBLK_TBBLIProcedure(SP spin) throws KSPException {
		Connection conn = null;
		CallableStatement cstmt = null;
		SP spOut = null;

		try {
			MKKDateTime procDate = spin.existsAndNotBlank("DATE") ? new MKKDateTime(spin.getAsString("DATE"))
			                : new MKKDateTime(true);
			String tbblkInstOid = spin.getAsString("TBBLK_INST_OID");
			String tbbliInstOid = spin.getAsString("TBBLI_INST_OID");

			MkkLogger.log(MkkLevel.INFO, "runElusTBBLK_TBBLIProcedure >> Date : " + procDate.toDateString()
			                + ", tbblkInstOid : " + tbblkInstOid + ", tbbliInstOid : " + tbbliInstOid);

			// calling procedure
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			cstmt = conn.prepareCall("{call VERA.PCK_ELUS_DEPO_GUN.SP_ELUS_TBBLK_TBBLI (?,?,?)}");

			cstmt.setDate(1, new Date(procDate.getTimeInMillies()));
			cstmt.setString(2, tbblkInstOid);
			cstmt.setString(3, tbbliInstOid);
			cstmt.execute();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(cstmt);
			JdbcUtil.close(conn);
		}

		return spOut;
	}

	public static String getCancelReasonOid() throws KSPException {
		String reasonOid = "";
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder query = new StringBuilder(
			                "select eCOperationReason from ECOperationReason eCOperationReason where eCOperationReason.reason=:opReason");

			Query result = session.createQuery(query.toString());
			result.setParameter("opReason", USConstants.OP_REASON_IPTAL);
			ECOperationReason reason = (ECOperationReason) result.uniqueResult();
			reasonOid = reason.getObjid();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return reasonOid;
	}

	/**
	 * Üye kodu, hesap numarası aracılığıyla hesabı bulur.
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @param accNo hesap numarası
	 * @return hesap nesnesi
	 * @throws KSPException
	 */
	public static Account getAccount(String mbrId, String accNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Account account = null;
			Member member = new MemberModel().findByMbrId(mbrId);
			if (member == null)
				return null;

			Query<?> query = session.createQuery("select aim.account from AccsInMbr aim " +
			                "where 	 aim.mbrAccNo 				= :accNo and " +
			                "aim.memberByMbrIdOid.objid	= :mbrIdOid ");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrIdOid", member.getObjid());

			List<?> list = query.list();
			if (!list.isEmpty()) {
				account = (Account) list.get(0);
			}
			return account;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static String getRunDescError(Set<String> successTbNameList, Set<String> errorTbNameList) {
		StringBuilder sb = new StringBuilder();
		sb.append("İşlem sonucu... Başarılı Borsalar : ");
		if (successTbNameList.size() > 0)
			sb.append(StringUtils.join(successTbNameList, ", "));
		else
			sb.append("-");

		sb.append(" , Hatalı Borsalar : ");
		sb.append(StringUtils.join(errorTbNameList, ", "));

		return sb.toString();
	}

	public static SP findBalance(String accOid, String subAccOid, String isinMicOid, String addDefCodeOid)
	                throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefCodeOid);
		SP spOut = ServiceExecuter.execute(spIn);

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ELUS_GET_MKS_DEPOSITORY_DAY_COUNT)
	public SP getMksDepositoryDayCount(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String tbName = spIn.getAsString("TB_NAME");
			String opDate = spIn.existsAndNotBlank("OP_DATE") ? spIn.getAsString("OP_DATE")
			                : new MKKDateTime(true).toDateString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select contract.commercialExchangeName, ");
			queryBuilder.append("       contract.orderSeqNo,  ");
			queryBuilder.append("       contract.instOid,  ");
			queryBuilder.append("       aim.memberByMbrIdOid.mbrId,  ");
			queryBuilder.append("       aim.mbrAccNo,");
			queryBuilder.append("       entry.amount,");
			queryBuilder.append("       (:today - log.depoDate)");
			queryBuilder.append(
			                "  from ElusIsinBalanceEntry entry, ElusIsinBalance log, ECExchangeContract contract, AccsInMbr aim");
			queryBuilder.append(" where log.objid = entry.elusLogOid");
			queryBuilder.append("   and contract.sdrCsdAccIdOid = aim.account.objid");
			queryBuilder.append("   and contract.instOid = entry.instOid");
			queryBuilder.append("   and log.amount > 0");
			queryBuilder.append("   and contract.commercialExchangeName = :commercialExchangeName");
			queryBuilder.append("   and entry.opDate = :today");
			queryBuilder.append("   and entry.opType = :opType");
			queryBuilder.append("   and entry.subAccOid = :subAccOid");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("today", new MKKDateTime(opDate).getTime());
			query.setParameter("subAccOid", new SubAccountModel()
			                .findBySubAccCode(KSPConstants.TICARET_BORSASI_BLOKAJ_ALT_HESABI).getObjid());
			query.setParameter("commercialExchangeName", tbName);
			query.setParameter("opType", KSPConstants.INCREASE);

			List<Object[]> list = query.list();
			int index = 0;
			for (Object[] resultInfo : list) {
				spOut.put("DAY_COUNT_LIST", index, "TB_NAME", String.valueOf(resultInfo[0]));
				spOut.put("DAY_COUNT_LIST", index, "TB_ORDER_SEQ_NO", String.valueOf(resultInfo[1]));
				spOut.put("DAY_COUNT_LIST", index, "INST_OID", String.valueOf(resultInfo[2]));
				spOut.put("DAY_COUNT_LIST", index, "MBR_ID", String.valueOf(resultInfo[3]));
				spOut.put("DAY_COUNT_LIST", index, "MBR_ACC_NO", String.valueOf(resultInfo[4]));
				spOut.put("DAY_COUNT_LIST", index, "AMOUNT", String.valueOf(resultInfo[5]));
				spOut.put("DAY_COUNT_LIST", index, "DEPO_DAY_COUNT", String.valueOf(resultInfo[6]));

				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	public static BigDecimal getIsinNetAmount(String isinMicOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.SERVICE_ELUS_ANALYSE_EXPORT_AMOUNT);
		serviceSP.put("ISIN_MIC_OID", isinMicOid);

		return ServiceExecuter.execute(serviceSP).get("NET_AMOUNT").toBigDecimal();
	}

	public static byte[] getElusFormByteContent(String reportFileName, SP parameterSP) throws KSPException {
		try (InputStream formInputStream = USUtil.class.getResourceAsStream("/forms/" + reportFileName)) {
			if (formInputStream == null)
				throw new KSPException(ErrorConstants.X007_errorCode, "Dosya bulunamadi");

			JasperSPConverter jasperSPConv = JasperSPConverterFactory.getInstance().getJasperSPConverter(reportFileName,
			                formInputStream);
			return jasperSPConv.exportToPdf(parameterSP, "CORE_DATA");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, reportFileName + " isimli dosya çekilirken hata alındı !!");
			ExceptionHandler.throwException(e);
		}

		return new byte[0];
	}

	public static String getElusFormContent(String reportFileName, SP parameterSP) throws KSPException {
		byte[] reportContent = getElusFormByteContent(reportFileName, parameterSP);
		return Base64Util.getBase64Encoder(reportContent);
	}

	public static void fit2PageCancelFormParameters(SP formParameterSP) throws KSPException {
		try {
			int maxRowCount = Integer.parseInt(CacheUtil.getGeneralParamValue("CANCEL_FORM_MAX_ROW_COUNT", "24"));
			// Amount
			if (formParameterSP.existsAndNotBlank("CORE_DATA", 0, "MIKTAR")) {
				String amount = formParameterSP.getAsString("CORE_DATA", 0, "MIKTAR");
				String[] amountList = amount.split("\n");

				for (int i = 0; i < 3; i++) {
					if (amountList.length > maxRowCount * i) 
						formParameterSP.put("CORE_DATA", 0, "MIKTAR" + (i == 0 ? "" : "_" + (i + 1)), StringUtils.join(Arrays.copyOfRange(amountList, i * maxRowCount, Math.min(amountList.length, (i + 1) * maxRowCount)), "\n"));
				}
			}

			// Day Count
			if (formParameterSP.existsAndNotBlank("CORE_DATA", 0, "GUN")) {
				String dayCount = formParameterSP.getAsString("CORE_DATA", 0, "GUN");
				String[] dayCountList = dayCount.split("\n");

				for (int i = 0; i < 3; i++) {
					if (dayCountList.length > maxRowCount * i) 
						formParameterSP.put("CORE_DATA", 0, "GUN" + (i == 0 ? "" : "_" + (i + 1)), StringUtils.join(Arrays.copyOfRange(dayCountList, i * maxRowCount, Math.min(dayCountList.length, (i + 1) * maxRowCount)), "\n"));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@MksService(serviceName = MksServiceEnum.US42_ELUS_SAVE_CONTRACT_INFO)
	public SP saveContractInfo(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			ECExchangeContract exchContract = new ECExchangeContract();
			exchContract.setFileName(spIn.getAsString("FILE_NAME"));
			exchContract.setCommercialExchangeName(spIn.getAsString("TB_NAME"));
			exchContract.setOrderSeqNo(spIn.getAsString("ORDER_SEQ_NO"));
			exchContract.setInstOid(spIn.getAsStringNotFound("MKK_INST_OID"));
			exchContract.setReceivedDate(new MKKDateTime(true).toDateString());
			exchContract.setSettlementDate(spIn.getAsStringNotFound("SETTLEMENT_DATE"));
			exchContract.setTradeDate(spIn.getAsStringNotFound("TRADE_DATE"));
			exchContract.setSdrMbrIdOid(spIn.getAsStringNotFound("FROM_MBR_OID"));
			exchContract.setRcvMbrIdOid(spIn.getAsStringNotFound("RCV_MBR_OID"));
			exchContract.setSdrCsdAccIdOid(spIn.getAsStringNotFound("FROM_ACC_OID"));
			exchContract.setRcvCsdAccIdOid(spIn.getAsStringNotFound("RCV_ACC_OID"));
			exchContract.setIsinMicOid(spIn.getAsStringNotFound("ISIN_MIC_OID"));
			exchContract.setAddDefCodeOid(spIn.getAsStringNotFound("ADD_DEF_CODE_OID"));
			exchContract.setAmount(spIn.get("AMOUNT").toBigDecimal());
			exchContract.setErrorCodeOid(spIn.getAsStringNotFound("ERROR_CODE_OID"));
			exchContract.setErrorDesc(spIn.getAsStringNotFound("ERROR_DESC"));

			session.save(exchContract);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static Map<String, Object[]> getTubasContractOrderSeqNoList() throws KSPException {
		Map<String, Object[]> returnMap = new HashMap<>();

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select c.orderSeqNo, c.isinMicOid, c.amount from ECExchangeContract c");
			queryBuilder.append(" where c.commercialExchangeName = :commercialExchangeName");
			queryBuilder.append("   and c.receivedDate = :receivedDate");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("commercialExchangeName", USConstants.TUBAS_TB_NAME);
			query.setParameter("receivedDate", new MKKDateTime(true).getTime());
			List<Object[]> resultList = query.list();
			for (Object[] resultInfo : resultList)
				returnMap.put(String.valueOf(resultInfo[0]), new Object[] { resultInfo[1], resultInfo[2] });

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return returnMap;
	}

	@SuppressWarnings("unchecked")
	public static List<String> getTubasDepositoryOrderSeqNoList() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select d.tbOrderSeqNo from ECExchangeContractsDepository d, ECExchangeContract c");
			queryBuilder.append(" where d.tbOrderSeqNo = c.orderSeqNo");
			queryBuilder.append("   and d.commercialExchangeName = :commercialExchangeName");
			queryBuilder.append("   and d.fileDate = :fileDate");
			queryBuilder.append("   and c.commercialExchangeName = :commercialExchangeName");
			queryBuilder.append("   and c.receivedDate = :fileDate");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("commercialExchangeName", USConstants.TUBAS_TB_NAME);
			query.setParameter("fileDate", new MKKDateTime(true).getTime());

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	public static List<String> getTubasDVPContractRecordList() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(
			                "select concat(dc.tbOrderSeq, '#', dc.isinMicOid) from DVPContract dc, ECExchangeContract c");
			queryBuilder.append(" where dc.tbOrderSeq = c.orderSeqNo");
			queryBuilder.append("   and dc.isinMicOid = c.isinMicOid");
			queryBuilder.append("   and dc.dvpOpStat <> 'SL'");
			queryBuilder.append("   and dc.valorDate = :valorDate");
			queryBuilder.append("   and c.commercialExchangeName = :commercialExchangeName");
			queryBuilder.append("   and c.receivedDate = :fileDate");
			queryBuilder.append("   and c.errorCodeOid = :errorCodeOid");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("commercialExchangeName", USConstants.TUBAS_TB_NAME);
			query.setParameter("fileDate", new MKKDateTime(true).getTime());
			query.setParameter("valorDate", new MKKDateTime(true).getTime());
			query.setParameter("errorCodeOid",
			                new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid());

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	public static SP getIsinMicFromOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	public static void lockObject(Object object, int retryCount, int waitTime) throws KSPException {
		if (object == null)
			return;

		try {
			Session session = HibernateUtil.getSession();
			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE)
			                .setTimeOut(retryCount * waitTime).lock(object);
			session.refresh(object);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.M080_errorCode,
			                "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
		}
	}

	/*
	 * Kodu bilinen AltHesabın OID'sini bulur.
	 * 
	 * @param subAccCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getSubAccountOidFromCode(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}

	/*
	 * SP için LIST ya da TABLE kayıtlarını sıralı şekilde newTx olarak işler ve hatayı döner.
	 * 
	 * @param spin, i
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String exeuteServiceInNewTxWithoutException(SP spIn, int index) {
		String errorPattern = "%d. kayıt hata aldı. Hata: %s%n";
		try {
			ServiceExecuter.executeInNewTx(spIn);
		}
		catch (KSPException e) {
			return String.format(errorPattern, (index + 1), e.getLocalizedMessage());
		}

		return "";
	}

	public static String getCustodyTypeFromAddDefCode(String addDefCode) {
		if (KSPConstants.EK_TANIM_ACIK.equals(addDefCode))
			return MISLEN_ACIK;
		else if (KSPConstants.EK_TANIM_KAPALI_HAMILINE.equals(addDefCode))
			return MISLEN_KAPALI;
		else
			return AYNEN;
	}

	public static CSBag createElusExportForm(SP spIn, String entryOid, boolean dontPrepareFormData)
	                throws KSPException {
		CSBag outBag = new CSBag();
		try {
			// dontPrepareFormData again for WS call !
			SP formDataSP = dontPrepareFormData ? spIn : prepareFormData(spIn);

			// Get form xml data
			String formXML = formDataSP.convertSPToXml();

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ELUS_CREATE_OPERATION_FORM);
			serviceSP.put(PARAM_KEY_FORM_XML, formXML);
			serviceSP.put(PARAM_KEY_OID, entryOid);
			ServiceExecuter.execute(serviceSP);

			outBag.put(PARAM_KEY_OID, entryOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outBag;
	}

	public static SP prepareFormData(SP spIn) throws CSException {
		SP spOut = new SP();
		try {
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_FORM_TITLE, USConstants.FORM_NAME_EXPORT);
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_LD_MBR_ID_TITLE, spIn.getAsString(PARAM_KEY_LD_MBR_ID_TITLE));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_BRANCH_CODE_NAME, spIn.getAsString(PARAM_KEY_BRANCH_CODE_NAME));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_BRANCH_ADDRESS, spIn.getAsString(PARAM_KEY_BRANCH_ADDRESS));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_AK_MBR_ID_TITLE, spIn.getAsString(PARAM_KEY_AK_MBR_ID_TITLE));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_ACC_NO, spIn.getAsString(PARAM_KEY_ACC_NO));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_MERNIS_TAXNO, spIn.getAsString(PARAM_KEY_MERNIS_TAXNO));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_NAME_TITLE, spIn.getAsString(PARAM_KEY_NAME_TITLE));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_ADDRESS, spIn.getAsString(PARAM_KEY_ADDRESS));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_TEL, spIn.getAsString(PARAM_KEY_TEL));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_EMAIL, spIn.getAsString(PARAM_KEY_EMAIL));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_ISIN_DEF, spIn.getAsString(PARAM_KEY_ISIN_DEF));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_COMM_TYPE_GROUP, spIn.getAsString(PARAM_KEY_COMM_TYPE_GROUP));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_COMM_SUBGROUP_CLASS,
			                spIn.getAsString(PARAM_KEY_COMM_SUBGROUP_CLASS));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_LAST_DEPOSIT_DATE,
			                MKKDateTimeUtil.formatAsMonthYearWithSlash(MKKDateTimeUtil.parseMKKDateFormattedString(
			                                spIn.getAsString(PARAM_KEY_LAST_DEPOSIT_DATE))));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CUSTODY_TYPE, spIn.getAsString(PARAM_KEY_CUSTODY_TYPE));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_COMM_UNIT, spIn.getAsString(PARAM_KEY_COMM_UNIT));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_ELUS_REF_NO, spIn.getAsString(PARAM_KEY_ELUS_REF_NO));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_AMOUNT, spIn.getAsString(PARAM_KEY_AMOUNT));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_DEPOSIT_DATE, MKKDateTimeUtil.formatAsDateSlash(
			                MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_DEPOSIT_DATE))));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_OP_DATE, MKKDateTimeUtil.formatAsDateSlash(
			                MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_OP_DATE))));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_EXPORT_DATE, MKKDateTimeUtil.formatAsDateSlash(
			                MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_EXPORT_DATE))));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_ENTRY_USERCODE, spIn.getAsString(PARAM_KEY_ENTRY_USERCODE));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_APP_USERCODE, spIn.getAsString(PARAM_KEY_APP_USERCODE));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_REF_NO, spIn.getAsStringNotFound(PARAM_KEY_REFERENCE));
			spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_AUTH_MBR_ID, spIn.getAsStringNotFound(PARAM_KEY_AUTH_MBR_ID));

			for (int i = 1; i < 6; i++) {
				if (spIn.existsKey(PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_NAME)) {
					spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_NAME,
					                spIn.getAsString(PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_NAME));
					spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_RESULT,
					                spIn.getAsString(PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_RESULT));
				}
				else {
					spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_NAME, "");
					spOut.put(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_PREFIX_A + i + PARAM_KEY_POSTFIX_RESULT, "");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return spOut;
	}

	public static SP getDepositoryDayCount(String instOid, String opDate) throws KSPException {
		try {
			SP depoDayCountSP = new SP();
			depoDayCountSP.setServiceName(MksServiceEnum.US144_ELUS_GET_DEPOSITORY_DAY_COUNT);
			depoDayCountSP.put(PARAM_KEY_MKK_INST_OID, instOid);
			depoDayCountSP.put(PARAM_KEY_OP_DATE, opDate);

			return ServiceExecuter.execute(depoDayCountSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static SP getMKSDepoDayCount(String opDateStr, String instOid, String subAccCode) throws KSPException {
		SP spOut = new SP();
		String logPrefix = "getMKSDepoDayCount instOid[ " + instOid + " ], opDateStr [ " + opDateStr + " ] >> ";
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select entry.amount, (to_date(:today,'YYYYMMDD') - log.depoDate)");
			queryBuilder.append("  from ElusIsinBalanceEntry entry, ElusIsinBalance log");
			queryBuilder.append(" where log.objid     = entry.elusLogOid");
			queryBuilder.append("   and log.amount    > 0");
			queryBuilder.append("   and entry.opDate  = to_date(:today,'YYYYMMDD')");
			queryBuilder.append("   and entry.opType  = :opType");
			queryBuilder.append("   and entry.instOid = :instOid");
			if (StringUtils.isNotEmpty(subAccCode))
				queryBuilder.append("   and entry.subAccOid = :subAccOid");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("today", new MKKDateTime(opDateStr).toDateString());
			if (StringUtils.isNotEmpty(subAccCode))
				query.setParameter("subAccOid", new SubAccountModel()
				                .findBySubAccCode(KSPConstants.TICARET_BORSASI_BLOKAJ_ALT_HESABI).getObjid());

			query.setParameter("opType", KSPConstants.INCREASE);
			query.setParameter("instOid", instOid);

			int index = 0;
			String amount;
			String depositoryCount;
			List<Object[]> list = query.list();
			for (Object[] resultInfo : list) {
				amount = String.valueOf(resultInfo[0]);
				depositoryCount = String.valueOf(((Double) resultInfo[1]).intValue());

				spOut.put(PARAM_KEY_DAY_COUNT_LIST, index, PARAM_KEY_AMOUNT, amount);
				spOut.put(PARAM_KEY_DAY_COUNT_LIST, index, PARAM_KEY_DEPO_DAY_COUNT, depositoryCount);

				MkkLogger.log(MkkLevel.INFO, logPrefix + index + ". kayit icin Amount: " + amount
				                + ", depositoryCount: " + depositoryCount);
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	public static MemberType getMemberTypeFromCode(String typeCode) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<MemberType> query = session
			                .createQuery("select mt from MemberType as mt where mt.mbrTypeCode = :typeCode ");
			query.setParameter(QUERY_PARAM_TYPE_CODE, typeCode);
			ListIterator<MemberType> list = query.list().listIterator();
			if (list.hasNext()) {
				return list.next();
			}
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static boolean isSubCapacityExists(String branchCapacityOid, String commTypeOid, List<String> opStatList,
	                boolean checkCapacity) throws KSPException {
		return !getSubCapacityList(branchCapacityOid, commTypeOid, opStatList, checkCapacity).isEmpty();
	}

	public static BigDecimal getTotalSubCapacity(String branchCapacityOid) throws KSPException {
		return getTotalSubCapacity(branchCapacityOid, "");
	}

	public static BigDecimal getTotalSubCapacity(String branchCapacityOid, String commTypeOid) throws KSPException {
		BigDecimal totalCapacity = BigDecimal.ZERO;
		List<ECBranchSubCapacity> subCapacityList = getSubCapacityList(branchCapacityOid, commTypeOid,
		                KSPConstants.ONAY);
		for (ECBranchSubCapacity subCapacity : subCapacityList)
			totalCapacity = totalCapacity.add(subCapacity.getCapacity());

		return totalCapacity;
	}

	public static BigDecimal getTotalBranchStock(String branchCapacityOid, String isinMicOid, String addDefCodeOid)
	                throws KSPException {
		BigDecimal totalBranchStock = BigDecimal.ZERO;
		List<ECBranchStock> eStockList = USUtil.getBranchStock(isinMicOid, branchCapacityOid, addDefCodeOid);
		for (ECBranchStock branchStock : eStockList)
			totalBranchStock = totalBranchStock.add(branchStock.getAmount());

		return totalBranchStock;
	}

	public static ECBranchSubCapacity getSubCapacity(String branchCapacityOid, String commTypeOid) throws KSPException {
		List<ECBranchSubCapacity> subCapacityList = getSubCapacityList(branchCapacityOid, commTypeOid,
		                KSPConstants.ONAY);
		if (!subCapacityList.isEmpty())
			return subCapacityList.get(0);

		return null;
	}

	public static List<ECBranchSubCapacity> getSubCapacityList(String branchCapacityOid, String commTypeOid,
	                String opStat) throws KSPException {
		List<String> opStatList = new ArrayList<>();
		opStatList.add(opStat);
		return getSubCapacityList(branchCapacityOid, commTypeOid, opStatList, false);
	}

	@SuppressWarnings("unchecked")
	public static List<ECBranchSubCapacity> getSubCapacityList(String branchCapacityOid, String commTypeOid,
	                List<String> opStatList, boolean checkCapacity) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder subCapacityQueryBuilder = new StringBuilder();
			subCapacityQueryBuilder.append("select subCapacity from ECBranchSubCapacity subCapacity ");
			subCapacityQueryBuilder.append(" where subCapacity.branchCapacity.objid = :capacityOid   ");
			subCapacityQueryBuilder.append("   and subCapacity.opStat in (:opStatList) ");

			if (Strings.isNotBlank(commTypeOid))
				subCapacityQueryBuilder.append(" and subCapacity.commodityType.objid = :commTypeOid ");

			if (checkCapacity)
				subCapacityQueryBuilder.append(" and subCapacity.capacity            > 0  ");

			Query<ECBranchSubCapacity> query = session.createQuery(subCapacityQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_CAPACITY_OID, branchCapacityOid);
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST, opStatList);
			if (Strings.isNotBlank(commTypeOid))
				query.setParameter(QUERY_PARAM_COMM_TYPE_OID, commTypeOid);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}

	public static ECBranchCpcity checkAndGetBranchCapacity(String branchOid, String secTypeCode, String commTypeOid,
	                BigDecimal amount, boolean isApproveProcess) throws KSPException {
		try {
			ECBranchCpcity branchCapacity = USUtil.getEcBranchCapacity(branchOid, secTypeCode);
			if (branchCapacity == null)
				throw new KSPException(ErrorConstants.US83_errorCode,
				                "İhraç edilmek istenen ürün için depo kapasitesi mevcut değildir.");

			// Get total branch stock and check new export amount
			BigDecimal totalBranchStockAmount = USUtil.getTotalBranchStock(branchCapacity.getObjid(), null, null);
			if ((totalBranchStockAmount.add(amount)).compareTo(branchCapacity.getCapacity()) > 0)
				throw new KSPException(ErrorConstants.US24_errorCode,
				                "Lisanslı depo+ şube+ kıymet tipi kapasite kontrolü yapılır. Giriş yapılan adet<= (şube noya ait kapasite değeri- şube stok değeri) olmalıdır.!");

			if (mustCheckSubCapacity(commTypeOid)) {

				// Get total branch sub capacity stock and check new export amount
				ECBranchSubCapacity subCapacity = USUtil.getSubCapacity(branchCapacity.getObjid(), commTypeOid);
				if (subCapacity == null || subCapacity.getCapacity() == null
				                || subCapacity.getCapacity().compareTo(BigDecimal.ZERO) == 0)
					throw new KSPException(ErrorConstants.US003_errorCode,
					                "İhraç Edilmek İstenen Ürün İçin Tip/Çeşit/Bölge bazında Depo Alt Kapasitesi Mevcut Değildir.!");

				if (amount.add(subCapacity.getStockAmount()).compareTo(subCapacity.getCapacity()) > 0)
					throw new KSPException(ErrorConstants.US004_errorCode,
					                "Tip/Çeşit/Bölge bazında depo alt kapasitesinden büyük miktarda ihraç yapılamaz!");

				// Update stock amount
				if (isApproveProcess)
					updateBranchSubStockAmount(subCapacity, amount, OP_TYPE_EXPORT);
			}

			return branchCapacity;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static void checkSubCapacityAndUpdateForCancel(ECOperationEntry opEntry, BigDecimal amount)
	                throws KSPException {
		String secTypeCode = opEntry.getIsinMic().getIsin().getDetClassCode();
		String branchOid = opEntry.getEcBranch().getObjid();
		String isinCode = opEntry.getIsinMic().getIsin().getIsin();
		String commTypeOid = USUtil.getElusIsinDetail(isinCode, KSPConstants.MICS_ELUS)
		                .getAsString(PARAM_KEY_COMM_TYPE_OID);
		if (!mustCheckSubCapacity(commTypeOid))
			return;

		ECBranchCpcity branchCapacity = USUtil.getEcBranchCapacity(branchOid, secTypeCode);
		if (branchCapacity == null)
			throw new KSPException(ErrorConstants.US83_errorCode,
			                "İhraç edilmek istenen ürün için depo kapasitesi mevcut değildir.");

		// Get total branch sub capacity stock and check new export amount
		ECBranchSubCapacity subCapacity = USUtil.getSubCapacity(branchCapacity.getObjid(), commTypeOid);
		if (subCapacity == null)
			throw new KSPException(ErrorConstants.US005_errorCode,
			                "İptal edilmek istenen ürün için Tip/Çeşit/Bölge bazında depo alt kapasitesi mevcut değildir");

		// Update stock amount
		updateBranchSubStockAmount(subCapacity, amount, OP_TYPE_CANCEL);
	}

	public static boolean mustCheckSubCapacity(String commTypeOid) {
		if (StringUtils.isNotEmpty(commTypeOid)) {
			String commTypesStr = CacheUtil.getGeneralParamValue(USConstants.GP_EC_EXPORT_BRANCH_SUB_CAPACITY, "");
			String[] commTypes = commTypesStr.split(KSPConstants.GENERAL_PARAM_DELIMITER);
			ECCommodityType commType = CacheHelper.getCacheByOid(commTypeOid, ECCommodityType.class);
			if (commType != null)
				return ArrayUtils.contains(commTypes, commType.getCommCode());
		}

		return false;
	}

	public static byte[] getElusTradeDocFile(String fileDirectory, String fileName, SP spIn) throws KSPException {
		byte[] elusTradeDocContent = null;
		try {
			String filePath = fileDirectory + fileName;
			try (InputStream formInputStream = USUtil.class.getResourceAsStream(filePath)) {
				JasperSPConverter jasperSPConv = JasperSPConverterFactory.getInstance().getJasperSPConverter(fileName,
				                formInputStream);
				elusTradeDocContent = jasperSPConv.exportToPdf(spIn, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return elusTradeDocContent;
	}

	/**
	 * 
	 * Alım Satım Belge No için id üretir
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getPurchaseSaleDocumentNo() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator(SEQ_PURCHASE_SALE_DOCUMENT_NO);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static void addElusIsinBalanceByInstruction(SP instructionSP, String relatedInstOid, String type)
	                throws KSPException {
		String instOid = instructionSP.getAsString(PARAM_KEY_MKK_INST_OID);

		if (!StringUtils.isEmpty(relatedInstOid)) {
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
			serviceSP.put(PARAM_KEY_NEW_INST_OID, instOid);
			serviceSP.put(PARAM_KEY_TYPE, type);
			serviceSP.put(PARAM_KEY_INST_OID, relatedInstOid);

			ServiceExecuter.execute(serviceSP);
		}

		instructionSP.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
		ServiceExecuter.execute(instructionSP);
	}

	public static String getMemberOid(String mbrId) throws KSPException {
		return call_ACCOUNT_GET_MEMBER(mbrId, null, null).getAsStringNotFound(PARAM_KEY_MBR_OID);
	}

	public static void validateLastDepositDate(String isin) throws KSPException {
		String lastDepositDate = getElusIsinDetail(isin, KSPConstants.MICS_ELUS)
		                .getAsStringNotFound(PARAM_KEY_LAST_DEPOSIT_DATE);

		if (lastDepositDate.isEmpty()
		                || MKKDateTimeUtil.isBeforeDate(new MKKDateTime(lastDepositDate), new MKKDateTime()))
			throw new KSPException(ErrorConstants.US42_errorCode,
			                "Son depolama tarihi güncel tarihten büyük olmalıdır.");
	}

	/**
	 * 
	 * @param branchOid
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static List<ECBranchSuspendedDate> getEcBranchSuspendedDateList(String branchOid, String opStat1,
	                String opStat2, String opStat3) throws CSException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ecbsd  ");
			queryBuilder.append("  from ECBranchSuspendedDate ecbsd 	");
			queryBuilder.append(" where ecbsd.ecBranchOid =:branchOid	");
			queryBuilder.append("   and ecbsd.apFlag = 'A'  			");
			queryBuilder.append("   and ( ecbsd.opStat =:opStat1  		");

			if (StringUtils.isNotEmpty(opStat2))
				queryBuilder.append("   or ecbsd.opStat =:opStat2  		");

			if (StringUtils.isNotEmpty(opStat3))
				queryBuilder.append("   or ecbsd.opStat =:opStat3  		");

			queryBuilder.append("       )  		                        ");
			queryBuilder.append("       order by endDate asc  		    ");

			Query<ECBranchSuspendedDate> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_BRANCH_OID, branchOid);
			query.setParameter(QUERY_PARAM_OP_STAT1, opStat1);

			if (StringUtils.isNotEmpty(opStat2))
				query.setParameter(QUERY_PARAM_OP_STAT2, opStat2);

			if (StringUtils.isNotEmpty(opStat2))
				query.setParameter(QUERY_PARAM_OP_STAT3, opStat3);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return Collections.emptyList();
	}

	/**
	 * 
	 * @return MBR_ID, BRANCH_OID, BRANCH_CODE, SEC_TYPE_OID, SEC_TYPE_CODE, SEC_TYPE_DESC, CAPACITY_OID, CAPACITY,
	 *         SEC_TYPE_COMM_UNIT
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static List<Object[]> getCapacityList(String mbrId, String branchCode, String opStat, boolean checkCapacity)
	                throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder capacityQueryBuilder = new StringBuilder();
			capacityQueryBuilder.append(
			                "SELECT MBR.MBR_ID, EB.OBJID BRANCH_OID, EB.BRANCH_CODE, ST.OBJID SEC_TYPE_OID, ST.SEC_TYPE_CODE, ST.SEC_TYPE_DESC, EBC.OBJID, EBC.CAPACITY, ");
			capacityQueryBuilder.append(
			                "      (SELECT ET.COMM_UNIT FROM EC_COMMODITY_TYPES ET WHERE ET.RECORD_STATUS = 'A' AND ET.SEC_TYPE_CODE_OID = ST.OBJID AND ROWNUM = 1) AS SEC_TYPE_COMM_UNIT ");
			capacityQueryBuilder.append("  FROM EC_BRANCH_CPCITY EBC, EC_BRANCHES EB, SEC_TYPES ST, MEMBERS MBR ");
			capacityQueryBuilder.append(" WHERE EBC.RECORD_STATUS    = 'A' ");
			capacityQueryBuilder.append("   AND EB.RECORD_STATUS     = 'A' ");
			capacityQueryBuilder.append("   AND ST.RECORD_STATUS     = 'A' ");
			capacityQueryBuilder.append("   AND MBR.RECORD_STATUS    = 'A' ");
			capacityQueryBuilder.append("   AND EBC.BRANCH_OID       = EB.OBJID  ");
			capacityQueryBuilder.append("   AND EBC.SEC_TYPE_OID     = ST.OBJID  ");
			capacityQueryBuilder.append("   AND EB.MBR_ID_OID        = MBR.OBJID ");
			capacityQueryBuilder.append("   AND EBC.OP_STAT          = :opStat     ");

			if (checkCapacity)
				capacityQueryBuilder.append(" AND EBC.CAPACITY      <> 0  ");

			if (Strings.isNotBlank(mbrId))
				capacityQueryBuilder.append(" AND MBR.MBR_ID         = :mbrId");

			if (Strings.isNotBlank(branchCode))
				capacityQueryBuilder.append(" AND EB.BRANCH_CODE     = :branchCode ");

			NativeQuery<Object[]> query = session.createNativeQuery(capacityQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			if (Strings.isNotBlank(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID, mbrId);

			if (Strings.isNotBlank(branchCode))
				query.setParameter(QUERY_PARAM_BRANCH_CODE, branchCode);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);		}

		return new ArrayList<>();
	}
	
	
	public static String getAddDefCode(String addDefDesc) throws KSPException
	{
		Session session = null;
		String addDefCode="";
		try {
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ADD_DEF_CODE FROM SEC_ADDITIONAL_DEFS  WHERE RECORD_STATUS ='A' AND ADD_DEF_DESC =:addDefDesc ");

			@SuppressWarnings("unchecked")
			NativeQuery<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ADD_DEF_DESC, addDefDesc);

			List<Object[]> list = query.list();
			if (!list.isEmpty())
				addDefCode=Tools.defaultEmptyIfNull(list.get(0));
			
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return addDefCode;
	}
	
	public static String getServiceNamePrefix(String fileName) {
		return fileName.substring(0, fileName.indexOf("_"));

	}
	

	public static <T> List<T> getByField(Class<T> className, Map<String, Object> paramList) throws Exception {

		if (!className.isAnnotationPresent(Entity.class) || !className.isAnnotationPresent(Table.class))
			throw new Exception(className.getSimpleName() + " bir dao clası olmalıdır");

		List<T> list = Collections.emptyList();
		try {
			String tableName = className.getAnnotation(Table.class).name();
			StringBuilder sqlString = new StringBuilder("SELECT * FROM " + tableName + " WHERE 1=1 ");

			for (Map.Entry<String, Object> entry : paramList.entrySet()) 
			{
				sqlString.append(" AND " + entry.getKey() + " =:param" + entry.getKey());
			}
			
			Session session = HibernateUtil.getSession();
			Query<T> query = session.createNativeQuery(sqlString.toString(),className);

			for (Map.Entry<String, Object> entry : paramList.entrySet()) 
			{
				query.setParameter("param" + entry.getKey(), entry.getValue());
			}
			list = query.getResultList();
		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}
       
	public static SP createECOperationForm(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			SP dataSP = new SP();
			Session session = HibernateUtil.getSession();

			boolean fromOI = spIn.existsKey(FROM_ONLINE_INTEGRATION);

			dataSP.put(CORE_DATA, 0, FORM_TITLE, ELUS_IPTAL_FORM_TITLE);
			dataSP.put(CORE_DATA, 0, LD_MBR_ID_TITLE, spIn.getAsString(LD_MBR_ID_TITLE));
			dataSP.put(CORE_DATA, 0, BRANCH_CODE_NAME, spIn.getAsString(BRANCH_CODE_NAME));
			dataSP.put(CORE_DATA, 0, BRANCH_ADDRESS, spIn.getAsString(BRANCH_ADDRESS));
			dataSP.put(CORE_DATA, 0, AK_MBR_ID_TITLE, spIn.getAsString(AK_MBR_ID_TITLE));
			dataSP.put(CORE_DATA, 0, ACC_NO, spIn.getAsString(ACC_NO));
			dataSP.put(CORE_DATA, 0, MERNIS_TAXNO, spIn.getAsString(MERNIS_TAXNO));
			dataSP.put(CORE_DATA, 0, NAME_TITLE, spIn.getAsString(NAME_TITLE));
			dataSP.put(CORE_DATA, 0, ADDRESS, spIn.getAsString(ADDRESS));
			dataSP.put(CORE_DATA, 0, TEL, spIn.getAsString(TEL));
			dataSP.put(CORE_DATA, 0, EMAIL, spIn.getAsString(EMAIL));
			dataSP.put(CORE_DATA, 0, ISIN_DEF, spIn.getAsString(ISIN_DEF));
			dataSP.put(CORE_DATA, 0, COMM_TYPE_GROUP, spIn.getAsString(COMM_TYPE_GROUP));
			dataSP.put(CORE_DATA, 0, COMM_SUBGROUP_CLASS, spIn.getAsString(COMM_SUBGROUP_CLASS));
			dataSP.put(CORE_DATA, 0, LAST_DEPOSIT_DATE, spIn.getAsString(LAST_DEPOSIT_DATE));
			dataSP.put(CORE_DATA, 0, ELUS_REF_NO, spIn.getAsString(ELUS_REF_NO));
			dataSP.put(CORE_DATA, 0, CUSTODY_TYPE, spIn.getAsString(CUSTODY_TYPE));
			dataSP.put(CORE_DATA, 0, AMOUNT, spIn.getAsString(AMOUNT));
			dataSP.put(CORE_DATA, 0, OP_DATE, fromOI ? spIn.getAsString(OP_DATE)
							: MKKDateTimeUtil.formatAsDateSlash(
											MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(OP_DATE))));
			dataSP.put(CORE_DATA, 0, ACCEPT_DATE, fromOI ? spIn.getAsString(ACCEPT_DATE)
							: MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil
											.parseMKKDateFormattedString(spIn.getAsString(ACCEPT_DATE))));
			dataSP.put(CORE_DATA, 0, ENTRY_USERCODE, spIn.getAsString(ENTRY_USERCODE));
			dataSP.put(CORE_DATA, 0, APP_USERCODE, spIn.getAsString(APP_USERCODE));
			dataSP.put(CORE_DATA, 0, COMM_UNIT, spIn.getAsString(COMM_UNIT));
			dataSP.put(CORE_DATA, 0, MIKTAR, spIn.getAsString(MIKTAR));
			dataSP.put(CORE_DATA, 0, GUN, spIn.getAsString(GUN));

			ECOperationForm eForm = new ECOperationForm();
			eForm.setFormParameters(HibernateUtil.stringToClob(dataSP.convertSPToXml()));
			eForm.setEcOpEntryOid(spIn.get(OID).toString());
			session.save(eForm);
			session.flush();

			spOut.put(OID, eForm.getObjid());

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}