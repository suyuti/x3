package tr.com.mkk.ksp.rightusing.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BITIS_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPITAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_ACIKLAMASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RUNDATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RUN_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SCRIPT_CODES;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TODAY;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.GeneralParamUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.instruction.orm.OldBalanceDetails;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.kap.KAPHKUtils;
import tr.com.mkk.ksp.rightusing.orm.DBScriptRun;
import tr.com.mkk.ksp.rightusing.orm.DivDistinctionReqInvs;
import tr.com.mkk.ksp.rightusing.orm.DivPayProgressControl;
import tr.com.mkk.ksp.rightusing.orm.RightUserCandidate;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;
import tr.com.mkk.ksp.rightusing.orm.SecRuInfoLogDetail;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOutExcList;
import tr.com.mkk.ksp.rightusing.orm.UnusedShareDels;
import tr.com.mkk.ksp.securities.orm.CrossListingIsin;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtIssueSubLimit;
import tr.com.mkk.ksp.securities.orm.LmtOperation;
import tr.com.mkk.ksp.securities.orm.LmtSecGroupItem;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/*
 * Hak Kullandırım modülü içerisinde kullanılan ve diğer modüllere servis olarak verilen fonksiyonları içerir.
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.RightUsing)
public class RightUsingUtil implements ErrorConstants, KSPConstants {

	/**
	 * Brüt-net Temettü farkı işlemleri için bildirim bilgilerini hazırlar
	 * 
	 * @param str
	 * @return
	 */
	public static SP prepareDivDistReqNotification(String divDistReqObjid, String msgId) throws KSPException {
		Session session = null;
		SP spNotif = new SP();
		try {
			String sql = " select ruInfo.refNo, mic.mic, isn.isin, sad.addDefCode, mbr.mbrId, aim.mbrAccNo, "
					+ " rUserNet.balSubjectToRu, rUserNet.ruBalance, rUserDist.ruBalance, divDist, isn.isinDesc, ihrMbr.mbrId, ihrMbr.title, mbr.title, "
					+ " ruInfo.capIncDate, ruInfo.transDate "
					+ " from RightUsers rUserDist, RightUsers rUserNet, DivDistinctionReqInvs divDist, RightUsingInfo ruInfo, AccsInMbr aim, "
					+ "Member mbr, Isin isn, IsinsMic mic, SubAccount sacc, SecAdditionalDef sad, Member ihrMbr "
					+ " where"
					+ " rUserDist.objid = divDist.distSecRightUsersOid "
					+ " and rUserNet.ruRefOid = ruInfo.objid "
					+ " and rUserNet.objid = divDist.netSecRightUsersOid "
					+ " and rUserNet.subAccIdOid = sacc.objid"
					+ " and mic.isin = isn.objid "
					+ " and rUserNet.isinMicOid = mic.objid "
					+ " and rUserNet.mbrIdOid = mbr.objid "
					+ " and rUserNet.accIdOid = aim.account "
					+ " and rUserNet.addDefOid = sad.objid "
					+ " and aim.memberByMbrIdOid.objid = mbr.objid "
					+ " and divDist.objid =:divDistObjid "
					+ " and isn.mbrIdOid = ihrMbr.objid ";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sql);

			query.setParameter("divDistObjid", divDistReqObjid);

			List list = query.list();

			Object[] row = (Object[]) list.get(0);
			spNotif.put("REF_NO", row[0].toString());
			spNotif.put("MIC", ((Mic) row[1]).getMic());
			spNotif.put("ISIN", row[2].toString());
			spNotif.put("ADD_DEF_CODE", row[3].toString());
			spNotif.put("MBR_ID", row[4].toString());
			spNotif.put("ACC_NO", row[5].toString());
			spNotif.put("BALANCE", row[6].toString());
			spNotif.put("NET_DIVIDENT_AMOUNT", row[7].toString());
			spNotif.put("DIST_DIV_REQUEST_AMOUNT", row[8].toString());

			DivDistinctionReqInvs divDistReq = (DivDistinctionReqInvs) row[9];

			if (null != divDistReq.getAddress())
				spNotif.put("ADDRESS", divDistReq.getAddress());
			else
				spNotif.put("ADDRESS", "");

			if (null != divDistReq.getCountryCodeOid()) {
				SP countrySP = new SP();
				countrySP.setServiceName(MksServiceEnum.ACCOUNT_GET_COUNTRY_BY_OID);
				countrySP.put("COUNTRY_OID", divDistReq.getCountryCodeOid());
				countrySP = ServiceExecuter.execute(countrySP);
				spNotif.put("COUNTRY", countrySP.getAsString("COUNTRY_DESC"));
			}
			else
				spNotif.put("COUNTRY", "");

			if (null != divDistReq.getPermAgentTitle())
				spNotif.put("PERM_AGENT_TITLE", divDistReq.getPermAgentTitle());
			else
				spNotif.put("PERM_AGENT_TITLE", "");

			if (null != divDistReq.getTaxDept())
				spNotif.put("TAX_DEPT", divDistReq.getTaxDept());
			else
				spNotif.put("TAX_DEPT", "");

			if (null != divDistReq.getTaxNo())
				spNotif.put("TAX_NO", divDistReq.getTaxNo());
			else
				spNotif.put("TAX_NO", "");

			if (null != divDistReq.getTitle())
				spNotif.put("TITLE", divDistReq.getTitle());
			else
				spNotif.put("TITLE", "");

			if (null != divDistReq.getReasonExplanation())
				spNotif.put("REASON_EXPLANATION", divDistReq.getReasonExplanation());
			else
				spNotif.put("REASON_EXPLANATION", "");

			if (null != divDistReq.getStopageRatio())
				spNotif.put("STOPAGE_RATIO", divDistReq.getStopageRatio().toString());
			else
				spNotif.put("STOPAGE_RATIO", "");

			spNotif.put("ISIN_DESC", row[10].toString());
			spNotif.put("ISIN_MBR_ID", row[11].toString());
			spNotif.put("ISIN_MBR_TITLE", row[12].toString());
			spNotif.put("MBR_TITLE", row[13].toString());
			spNotif.put("CAP_INC_DATE", new MKKDateTime(row[14].toString()).toDateString("/"));
			spNotif.put("TRANS_DATE", new MKKDateTime(row[15].toString()).toDateString("/"));
			spNotif.put("MSG_ID", msgId);
			if (RightUsingConstants.BRUT_TEMETTU_TALEBININ_ILETILMEMIS_OLMASI.equals(divDistReq.getRequestReason()))
				spNotif.put("REQUEST_REASON", "BRÜT TEMETTÜ TALEBİNİN İLETİLMEMİŞ OLMASI");
			else if (RightUsingConstants.YATIRIMCIYA_AIT_KIMLIK_TIPININ_TUZEL_OLMAMASI.equals(divDistReq.getRequestReason()))
				spNotif.put("REQUEST_REASON", "YATIRIMCIYA AiT KİMLİK TİPİNİN TÜZEL OLMAMASI");
			else if (RightUsingConstants.HESABIN_MUSTEREK_OLMASI.equals(divDistReq.getRequestReason()))
				spNotif.put("REQUEST_REASON", "HESABIN MÜŞTEREK OLMASI");
			else if (RightUsingConstants.YABANCI_DAR_MUKELLEF_FONA_IKTISAP_EDILMIS_KIYMETLER.equals(divDistReq.getRequestReason()))
				spNotif.put("REQUEST_REASON", "YABANCI DAR MüKELLEF FONA İKTİSAP EDİLMİŞ KIYMETLER");
			else if (RightUsingConstants.CIFTE_VERGIYI_ONLEME_ANLASMASI.equals(divDistReq.getRequestReason()))
				spNotif.put("REQUEST_REASON", "ÇİFTE VERGİYİ ÖNLEME ANLAŞMASI");
			String mkkMailList = CacheUtil.getGeneralParamByKeyCode("MKK_TEMETTU_FARK_MAIL_LIST", "").getKeyValue();
			spNotif.put("MKK_MAIL_LIST", mkkMailList);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spNotif;
	}

	/*
	 * Talimat oluştururken kullanılacak olan TalimatId'yi üretir
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getTalimatID() throws KSPException {
		try {
			// Take Talimat Id'si
			return HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/*
	 * Talimat oluşturur.
	 * 
	 * @param date
	 * 
	 * @param sdrMbrOid
	 * 
	 * @param rcvMbrOid
	 * 
	 * @param sdrAccOid
	 * 
	 * @param rcvAccOid
	 * 
	 * @param sdrSubAccOid
	 * 
	 * @param rcvSubAccOid
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param amount
	 * 
	 * @param instCode
	 * 
	 * @param msgIdOid
	 * 
	 * @param msgSeqNo
	 * 
	 * @return
	 * 
	 * @throws Exception
	 */
	public static SP createInstruction(String date, String sdrMbrOid, String rcvMbrOid, String sdrAccOid, String rcvAccOid, String sdrSubAccOid,
			String rcvSubAccOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String instCode, String msgIdOid, String msgSeqNo,
			BigDecimal priority) throws KSPException {
		return createInstruction(date, sdrMbrOid, rcvMbrOid, sdrAccOid, rcvAccOid, sdrSubAccOid, rcvSubAccOid, isinMicOid, addDefCodeOid, amount,
				instCode, msgIdOid, msgSeqNo, KSPConstants.ANLIK, priority);
	}

	/*
	 * Talimat oluşturur.
	 * 
	 * @param date
	 * 
	 * @param sdrMbrOid
	 * 
	 * @param rcvMbrOid
	 * 
	 * @param sdrAccOid
	 * 
	 * @param rcvAccOid
	 * 
	 * @param sdrSubAccOid
	 * 
	 * @param rcvSubAccOid
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param amount
	 * 
	 * @param instCode
	 * 
	 * @param msgIdOid
	 * 
	 * @param msgSeqNo
	 * 
	 * @return
	 * 
	 * @throws Exception
	 */
	public static SP createInstruction(
			String date,
			String sdrMbrOid, String rcvMbrOid,
			String sdrAccOid, String rcvAccOid,
			String sdrSubAccOid, String rcvSubAccOid,
			String isinMicOid,
			String addDefCodeOid,
			BigDecimal amount,
			String instCode,
			String msgIdOid, String msgSeqNo,
			String instStatus,
			BigDecimal priority) throws KSPException {

		return createInstruction(date, sdrMbrOid, rcvMbrOid, sdrAccOid,
				rcvAccOid, sdrSubAccOid, rcvSubAccOid, isinMicOid,
				addDefCodeOid, amount, instCode, msgIdOid, msgSeqNo,
				instStatus, priority, KSPConstants.DEFAULT_INST_START_TIME, KSPConstants.DEFAULT_INST_END_TIME);

	}

	public static SP createInstruction(
			String date,
			String sdrMbrOid, String rcvMbrOid,
			String sdrAccOid, String rcvAccOid,
			String sdrSubAccOid, String rcvSubAccOid,
			String isinMicOid,
			String addDefCodeOid,
			BigDecimal amount,
			String instCode,
			String msgIdOid, String msgSeqNo,
			String instStatus,
			BigDecimal priority,
			String startTime, String endTime)
					throws KSPException {
		String talimatId = getTalimatID();

		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime valorDate = new MKKDateTime(date);
		if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
			startDate = valorDate;
		String startDateStr = startDate.toDateString();

		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE", instCode);
		instSp = ServiceExecuter.execute(instSp);
		String instCodeOid = instSp.getAsString("MKK_INST_CODE_OID");

		if (priority == null)
			priority = RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY;

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

		spIn.put("MKK_INST_ID", talimatId);
		spIn.put("MKK_INST_SEQ_NO", Integer.toString(1));
		spIn.put("MKK_INST_CODE_OID", instCodeOid);
		spIn.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
		spIn.put("MKK_INST_STATUS", instStatus);// KSPConstants.ANLIK);
		spIn.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
		spIn.put("MKK_INST_AMOUNT", amount);
		spIn.put("MKK_INST_REMAINDER", amount);
		spIn.put("MKK_INST_START_DATE", startDateStr);
		spIn.put("MKK_INST_START_TIME", startTime);
		spIn.put("MKK_INST_END_DATE", startDateStr);
		spIn.put("MKK_INST_END_TIME", endTime);
		spIn.put("MKK_INST_PIECED", KSPConstants.EVET);
		spIn.put("MKK_INST_PRIORITY", priority);
		spIn.put("MKK_INST_FROM_MEMBER_OID", sdrMbrOid);
		spIn.put("MKK_INST_TO_MEMBER_OID", rcvMbrOid);
		spIn.put("MKK_INST_FROM_ACC_OID", sdrAccOid);
		spIn.put("MKK_INST_TO_ACC_OID", rcvAccOid);
		spIn.put("MKK_INST_ISINMIC_OID", isinMicOid);
		spIn.put("MKK_INST_FROM_SUB_OID", sdrSubAccOid);
		spIn.put("MKK_INST_TO_SUB_OID", rcvSubAccOid);
		spIn.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
		if (!msgSeqNo.equals(""))
			spIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
		else
			spIn.put("MKK_INST_MSG_SEQ_NO", "1");
		spIn.put("MKK_INST_MSG_ID_OID", msgIdOid);

		return ServiceExecuter.execute(spIn);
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
	public static String getSubAccountFromCode(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);// "GET_SUBACCOUNT_FROM_CODE");
		spIn.put("subAccCode", subAccCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("subAccOid"))
			return spOut.getAsString("subAccOid");
		return null;
	}

	/*
	 * OID'si bilinen AltHesabın kodunu bulur
	 * 
	 * @param oid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getSubAccountFromOid(String oid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		spIn.put("subAccOid", oid);
		return ServiceExecuter.execute(spIn).getAsString("subAccCode");
	}

	/*
	 * OIDsi verilen ISIN'a ait sermayeyi döner.
	 * 
	 * @param isinOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static BigDecimal getIsinCapital(String isinOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);// "SECURITIES_GET_ISIN");
		spIn.put("ISIN_OID", isinOid);
		return ServiceExecuter.execute(spIn).get("CAPITAL").toBigDecimal();
	}

	/*
	 * refNosu verilen Hak Kullandırım ile ilgili bilgileri döner. sadece SEC_RU_INFOS tablosundaki ilgili kayda ait satırı döner
	 * 
	 * @param refNo
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static RightUsingInfo getRUInfoByRefNo(String refNo) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.refNo=:refNo");
			query.setParameter("refNo", refNo);
			it = query.iterate();
			if (it.hasNext())
				return (RightUsingInfo) it.next();
			return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static Investor getInvestorByRegistryNo(String registryNo) throws KSPException {
		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor inv where inv.registryNo=:registryNo");
			query.setParameter("registryNo", Integer.parseInt(registryNo));
			it = query.iterate();
			if (it.hasNext())
				return (Investor) it.next();
			return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	/*
	 * refNoOid'si verilen Hak Kullandırım ile ilgili temettü bilgileri döner. sadece SEC_RU_INFO_DIVIDENT tablosundaki ilgili kayda ait satırı döner
	 * 
	 * @param refNo
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static RuInfoDivident getRUInfoDividentByRuRefOid(String ruRefOid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ruInfoDiv from RuInfoDivident ruInfoDiv where ruInfoDiv.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruRefOid);
			it = query.iterate();
			if (it.hasNext())
				return (RuInfoDivident) it.next();
			return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	/*
	 * Bir isinMic ve (gönderilirse) ek Tanım'a ait bakiyeleri döner.
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getAccountBalancesForIsin(String isinMicOid, String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("ISINMIC_OID", isinMicOid);
		String addDefCode = getAddDefCode(addDefOid);
		if (!StringUtils.isEmpty(addDefCode)
				&& !RightUsingConstants.RIGHT_USING_ADD_DEF.equals(addDefCode))
			spIn.put("ADD_DEF_CODE_OID", addDefOid);

		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("GET_ALL_BALANCES", "");
		spIn.put("BALANCE_GREATER_THAN_ZERO", "");
		return ServiceExecuter.execute(spIn);
	}

	/*
	 * OID'si verilen bir Hesabın HesapNosunu döner.
	 * 
	 * @param accOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAccountNoFromOid(String accOid) throws KSPException {
		if (accOid == null)
			return null;
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);// "ACCOUNT_GET_ACCOUNT");
		spIn.put("OID", accOid);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_NO"))
			return spOut.getAsString("ACC_NO");
		return null;
	}

	/*
	 * OID'si verilen bir hesaba ait detay bilgileri döner.
	 * 
	 * @param accOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getAccountFromOid(String accOid) throws KSPException {
		if (accOid == null)
			return null;
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);// "ACCOUNT_GET_ACCOUNT");
		spIn.put("OID", accOid);
		return ServiceExecuter.execute(spIn);
	}

	/*
	 * Üye Kodu ve Hesap Nosu bilinen bir hesabın accOid'sini döner.
	 * 
	 * @param mbrId
	 * 
	 * @param accNo
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAccountOid(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);// "ACCOUNT_GET_ACCOUNT");
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");

		return null;
	}

	/*
	 * Üye kodunun verilen hesap sınıfına ait accOid'sini döner.
	 * 
	 * @param mbrId
	 * 
	 * @param accClass
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAccountOidByClass(String mbrId, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);// "ACCOUNT_GET_MBRACC_BY_CLASS");
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_CLASS", accClass);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");

		return null;
	}

	/*
	 * isinMicOid alır ve Isin ve Mic ile ilgili detay bilgilerini içeren SP döner.
	 * 
	 * @param isinMicOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getIsinMicFromOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);// "SECURITIES_GET_DEFINED_ISIN_MIC");
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn); // returns
												// ISIN,MIC,ISIN_OID,MIC_OID
	}

	public static SP getIsinMicsFromIsin(String isin) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);// "SECURITIES_GET_DEFINED_ISIN_MIC");
		spIn.put("ISIN", isin);
		return ServiceExecuter.execute(spIn); // returns
												// ISIN,MIC,ISIN_OID,MIC_OID
	}

	/*
	 * Isin ve Mic alıp IsinMicOid döner.
	 * 
	 * @param isin
	 * 
	 * @param mic
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getIsinMicOid(String isin, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);// "SECURITIES_GET_DEFINED_ISIN_MIC");
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_MIC_OID"))
			return spOut.getAsString("ISIN_MIC_OID");
		return null;
	}

	/*
	 * SEC_RU_INFOS tablosundaki ru_refno alanında kullanılmak üzere refno üretir.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String generateReferenceNo() throws KSPException {
		try {
			// Take Talimat Id'si
			return HibernateUtil.sequenceGenerator("SEQ_SECRUINFOS_RUREFNO");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/*
	 * Oid'si verilen Ek tanımın kodunu döner.
	 * 
	 * @param addDefOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAddDefCode(String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);// "SECURITIES_GET_ADDITIONAL_DEF");
		spIn.put("ADD_DEF_OID", addDefOid);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("ADD_DEF_CODE"))
			return spOut.getAsString("ADD_DEF_CODE");
		return null;
	}

	/*
	 * Oid'si verilen Ek tanımın kodunu döner.
	 * 
	 * @param addDefOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAddDefDesc(String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);// "SECURITIES_GET_ADDITIONAL_DEF");
		spIn.put("ADD_DEF_OID", addDefOid);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("ADD_DEF_DESC"))
			return spOut.getAsString("ADD_DEF_DESC");
		return null;
	}

	/*
	 * Kodu verilen Ek tanımın açıklık/kapalılık durumunu döner.
	 * 
	 * @param addDefCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAddDefOpenFlagFromOid(String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);// "SECURITIES_GET_ADDITIONAL_DEF");
		spIn.put("ADD_DEF_OID", addDefOid);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("IS_OPEN"))
			return spOut.getAsString("IS_OPEN");
		return null;
	}

	/*
	 * Kodu verilen MIC'in OID'sini döner.
	 * 
	 * @param micCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getMicOid(String micCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);// "SECURITIES_GET_MIC");
		spIn.put("MIC", micCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("MIC_OID"))
			return spOut.getAsString("MIC_OID");
		return null;
	}

	/*
	 * Kodu verilen Isin'ın OID'sini döner.
	 * 
	 * @param isinCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getIsinOid(String isinCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);// "SECURITIES_GET_ISIN");
		spIn.put("ISIN", isinCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_OID"))
			return spOut.getAsString("ISIN_OID");
		return null;
	}

	/*
	 * OID'si verilen Isin'ın kodunu döner.
	 * 
	 * @param isinOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getIsinCode(String isinOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);// "SECURITIES_GET_ISIN");
		spIn.put("ISIN_OID", isinOid);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN"))
			return spOut.getAsString("ISIN");
		return null;
	}

	/*
	 * Kodu verilen ek tanımın OID'sini döner.
	 * 
	 * @param addDefCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAddDefOid(String addDefCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);// "SECURITIES_GET_ADDITIONAL_DEF");
		spIn.put("ADD_DEF_CODE", addDefCode);
		SP spOut = ServiceExecuter.execute(spIn);
		// ADDITIONAL DEFINITION tanımlı olmalı
		if (spOut.existsKey("ADD_DEF_OID"))
			return spOut.getAsString("ADD_DEF_OID");
		return null;
	}


	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid, String accOid) throws KSPException {
		SP outSp = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrId))
				temp.put("MEMBER_ID", mbrId);
			else if (StringUtils.isNotEmpty(mbrOid))
				temp.put("OID", mbrOid);
			else if (StringUtils.isNotEmpty(accOid))
				temp.put("ACC_OID", accOid);
			outSp = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}


	/*
	 * Bir hesabın, bir IsinMic, ek tanım ve alt hesap için bakiyesini döner.
	 * 
	 * @param accOid
	 * 
	 * @param subAccOid
	 * 
	 * @param addDefOid
	 * 
	 * @param isinMicOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getAccountBalance(String accOid, String subAccOid, String addDefOid, String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP getAccountBalances(String accOid, String subAccOid, String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISINMIC_OID", isinMicOid);
		spIn.put("GET_ALL_BALANCES", "");
		return ServiceExecuter.execute(spIn);
	}

	/*
	 *
	 * @param isinOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getIsinDescription(String isinOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);// "SECURITIES_GET_ISIN");
		spIn.put("ISIN_OID", isinOid);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("DESCRIPTION"))
			return spOut.getAsString("DESCRIPTION");
		return null;
	}

	/*
	 * Bedelli Karşılıklarını yatıran yatırımcı işlemlerinde kullanılmak üzere refNo üretir. Sadece giriş aşamalarında kullanılır. Değişiklik, Onay ve İptal aşamalarında RefNo üretilmez.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String generateHK24ReferenceNo() throws KSPException {
		try {
			// Take Talimat Id'si
			return HibernateUtil.sequenceGenerator("SEQ_SECRUWPINV_WPINVREFNO");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/*
	 * Kullanılmayan payların iptali işlemlerinde kullanılmak üzere refNo üretir. Sadece giriş aşamalarında kullanılır. Değişiklik, Onay ve İptal aşamalarında RefNo üretilmez.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String generateHK46ReferenceNo() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_UNUSEDDELS_REFNO");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/*
	 * Brüt temettü talebi işlemlerinde kullanılmak üzere refNo üretir. Sadece giriş aşamalarında kullanılır. Değişiklik, Onay ve İptal aşamalarında RefNo üretilmez.
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String generateHK56ReferenceNo() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_SECGROSSDIVIDEND_GDRREFNO");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static void createTrackInstructions(String date, String mbrOid, String accOid, String subAccOid, String isinMicOid,
			String hesabaAktarilacakAddDef, String hesaptanDusulecekAddDef, BigDecimal amount, String msgIdOid, String msgSeqNo, String instStatus)
					throws KSPException {
		// Hak Kullandirim Ek Tanim girilmemisse veya X olarak girilmisse
		// olusturulacak olan talimat X-->Ek Tanim olmak durumunda
		// bu olamayacagi icin once X-->0
		// sonra 0--> ek tanim
		// en son olarak da IHRACH Ek Tanim --> Yatirimci Ek Tanim seklinde ayni
		// Isin-Mic uzerinde islem yapilir.
		createInstruction(date, mbrOid, "", accOid, "", subAccOid, getSubAccountFromCode(KSPConstants.SERBEST), isinMicOid, hesaptanDusulecekAddDef,
				amount, KSPConstants.HAK_KULLANIM_IZ_KAYDI_CIKIS, msgIdOid, msgSeqNo, instStatus, new BigDecimal("60")); // X
																															// OLAN
																															// EK
																															// TANIMA
																															// AIT
																															// BAKIYEYE
																															// CIKIS
																															// TALIMATI
																															// OLUSTURULUYOR
																															// //IHRACCI
																															// HAVUZ
																															// HESABINDAN
																															// X'E
																															// AIT
																															// BAKIYE
																															// DUSULUYOR
		createInstruction(date, "", mbrOid, "", accOid, getSubAccountFromCode(KSPConstants.SERBEST), subAccOid, isinMicOid, hesabaAktarilacakAddDef,
				amount, KSPConstants.HAK_KULLANIM_IZ_KAYDI_GIRIS, msgIdOid, msgSeqNo, instStatus, new BigDecimal("40")); // X
																															// OLAN
																															// EK
																															// TANIMA
																															// AIT
																															// BAKIYEYE
																															// GIRIS
																															// TALIMATI
																															// OLUSTURULUYOR
																															// //HAK
																															// KULLANIMINDAN
																															// FAYDALANACAK
																															// OLAN
																															// HESABA
																															// AKTARIM
																															// TALIMATI
																															// OLUSTURULUYOR
	}

	/*
	 * Hak kullanım periyodik işlemlerinin yapılması esnasında Kapalı paylar --> Kayıt Tarihinde Açık Paylar --> İşlem Tarihinde işleme konur bu işlem için Kapalı Pay + Kayıt Tarihi / Açık Pay + İşlem
	 * Tarihi ikililerinin oluşup oluşmadığını kontrol eder.
	 * 
	 * @param createDate
	 * 
	 * @param processDate
	 * 
	 * @param today
	 * 
	 * @param addDefCodeOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static boolean isProcessTime(String createDate, String processDate, String today, String openCloseFlag) throws KSPException {
		if (today.equals(createDate))
			if (openCloseFlag.equals(KSPConstants.HAYIR))
				return true;

		if (today.equals(processDate))
			if (openCloseFlag.equals(KSPConstants.EVET))
				return true;

		return false;
	}

	/*
	 * Hak kullanım periyodik işlemlerinin yapılması esnasında Kapalı paylar --> Kayıt Tarihinde Açık Paylar --> İşlem Tarihinde işleme konur bu işlem için Kapalı Pay + Kayıt Tarihi / Açık Pay + İşlem
	 * Tarihi ikililerinin oluşup oluşmadığını kontrol eder.
	 * 
	 * @param createDate
	 * 
	 * @param processDate
	 * 
	 * @param today
	 * 
	 * @param addDefCodeOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static boolean isProcessTimeByAddDefOid(String createDate, String processDate, String today, String addDefCodeOid) throws KSPException {
		String openCloseFlag = "";
		String addDefCode = "";

		SecAdditionalDef secAdditionalDef = CacheHelper.getCacheByOid(addDefCodeOid, SecAdditionalDef.class);
		if (secAdditionalDef != null) {
			openCloseFlag = secAdditionalDef.getOpenCloseFlag();
			addDefCode = secAdditionalDef.getAddDefCode();
		}

		return isProcessTimeByAddDefCode(createDate, processDate, today, addDefCode, openCloseFlag);
	}
	
	/*
	 * Hak kullanım periyodik işlemlerinin yapılması esnasında Kapalı paylar --> Kayıt Tarihinde Açık Paylar --> İşlem Tarihinde işleme konur bu işlem için Kapalı Pay + Kayıt Tarihi / Açık Pay + İşlem
	 * Tarihi ikililerinin oluşup oluşmadığını kontrol eder.
	 * 
	 * @param createDate
	 * 
	 * @param processDate
	 * 
	 * @param today
	 * 
	 * @param addDefCodeOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static boolean isProcessTimeByAddDefCode(String createDate, String processDate, String today, String addDefCode, String openCloseFlag) throws KSPException {
		boolean isAddDefCodeStartsAK = addDefCode.startsWith(RightUsingConstants.AK_ADD_DEF_CODE);

		if (today.equals(createDate) && (openCloseFlag.equals(KSPConstants.HAYIR) || isAddDefCodeStartsAK))
			return true;

		return today.equals(processDate) && openCloseFlag.equals(KSPConstants.EVET) && !isAddDefCodeStartsAK;
	}

	/*
	 * Ekrandan giriş yapan kullanıcının detay bilgilerini döner.
	 * 
	 * @param userCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getDefinedUser(String userCode) throws KSPException {
		SP memSp = new SP();
		memSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);// "ACCESS_CONTROL_GET_DEFINED_USER");
		memSp.put("USER_CODE", userCode);
		return ServiceExecuter.execute(memSp);
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_NOT_CANCELLED <br>
	 * <b>Amac: </b> Gönderilen ISIN_MIC_OID için Hak Kullandırım Kayıt Tarihi &lt; today &lt; Hak Kullandırım İşlem Tarihi koşulunu sağlayan bir Hak Kullandırım olup olmadığını kontrol eder. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>HK_ISIN_MIC_OID <br>
	 * <b>Output:</b>RU_EXIST
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_NOT_CANCELLED, validatorMethod = "isRuExist_validate")
	public SP isRuExistByNotCancelled(SP inSp) throws KSPException {
		String isinMicOid = inSp.getAsString("HK_ISIN_MIC_OID");
		Session session = null;
		Iterator it = null;

		MKKDateTime today = new MKKDateTime(true);
		SP outSp = new SP();
		outSp.put("RU_EXIST", "0");

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ruInfo from RightUsingInfo ruInfo where ruInfo.isinMicOid=:isinMicOid and ruInfo.opStat !=:opStat and ruInfo.capIncDate<=to_date(:today, 'yyyymmdd') and ruInfo.transDate>to_date(:today, 'yyyymmdd')");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("today", today.toString());
			query.setParameter("opStat", RightUsingConstants.IPTAL);
			it = query.iterate();

			if (it.hasNext())
				outSp.put("RU_EXIST", "1");

			query = null;
			query = session.createQuery(
					"select ruwp, ruInfo from RuInfoWithPrice ruwp, RightUsingInfo ruInfo where ruwp.ruRefOid=ruInfo.objid and ruInfo.opStat !=:opStat and (ruwp.ruIsinMicOid=:isinMicOid or ruwp.ruRuchanIsinMicOid=:isinMicOid) and ruInfo.capIncDate<=to_date(:today, 'yyyymmdd') and ruInfo.transDate>to_date(:today, 'yyyymmdd')");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("today", today.toString());
			query.setParameter("opStat", RightUsingConstants.IPTAL);
			it = query.iterate();

			if (it.hasNext())
				outSp.put("RU_EXIST", "1");

			query = null;
			query = session.createQuery(
					"select ruwop, ruInfo from RuInfoWOPrice ruwop, RightUsingInfo ruInfo where ruwop.ruRefOid=ruInfo.objid and ruInfo.opStat !=:opStat and ruwop.ruIsinMicOid=:isinMicOid and ruInfo.capIncDate<=to_date(:today, 'yyyymmdd') and ruInfo.transDate>to_date(:today, 'yyyymmdd')");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("today", today.toString());
			query.setParameter("opStat", RightUsingConstants.IPTAL);
			it = query.iterate();

			if (it.hasNext())
				outSp.put("RU_EXIST", "1");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return outSp;
	}
	
	/*
	 * isRuExist fonksiyonunun validator fonksiyonudur.
	 * 
	 * @param inSp
	 * 
	 * @throws KSPException
	 */
	public static void isRuExist_validate(SP inSp) throws KSPException {
		if (!inSp.existsKey("HK_ISIN_MIC_OID"))
			throw new KSPException(YB07_errorCode, "Eksik bilgi");
	}
	
	/*
	 * updateRightUsers fonksiyonunun validator fonksiyonudur.
	 * 
	 * @param inSp
	 * 
	 * @throws KSPException
	 */
	public static void updateRightUsers_validate(SP inSp) throws KSPException {
		if (!inSp.existsKey("HK_ISIN_MIC_OID") ||
				!inSp.existsKey("HK_ADD_DEF_OID") ||
				!inSp.existsKey("HK_MBR_ID_OID") ||
				!inSp.existsKey("HK_ACC_OID") ||
				!inSp.existsKey("HK_SUB_ACC_OID") ||
				!inSp.existsKey("HK_PL_LIST_OID") ||
				!inSp.existsKey("HK_OLD_BALANCE") ||
				!inSp.existsKey("HK_NEW_BALANCE") ||
				!inSp.existsKey("SENDER")) {
			throw new KSPException(YB07_errorCode, "Eksik bilgi");
		}
	}
	

	/**
	 * <b>Servis adi: </b>MKK_HK_UPDATE_RIGHT_USERS <br>
	 * <b>Amac: </b> Gönderilen bilgilere uygun bir Hak Kullanım Sahibi olup olmadığını kontrol eder. <br>
	 * Varsa gönderen kullanıcı ve bakiye bilgilerini update eder. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>HK_ISIN_MIC_OID, HK_ADD_DEF_OID, HK_MBR_ID_OID, HK_ACC_OID, HK_SUB_ACC_OID, HK_PL_LIST_OID, HK_OLD_BALANCE, HK_NEW_BALANCE, HK_NEW_MBR_OID, HK_NEW_ACC_OID, HK_NEW_SUB_ACC_CODE_OID
	 * <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_UPDATE_RIGHT_USERS, validatorMethod = "updateRightUsers_validate")
	public SP updateRightUsers(SP inSp) throws KSPException {
		String isinMicOid = inSp.getAsString("HK_ISIN_MIC_OID");
		String addDefOid = inSp.getAsString("HK_ADD_DEF_OID");
		String mbrIdOid = inSp.getAsString("HK_MBR_ID_OID");
		String accIdOid = inSp.getAsString("HK_ACC_OID");
		String subAccIdOid = inSp.getAsString("HK_SUB_ACC_OID");
		String plListOid = inSp.getAsString("HK_PL_LIST_OID");
		BigDecimal rtAmount = inSp.get("RT_AMOUNT").toBigDecimal();
		String newMbrOid = inSp.getAsString("HK_NEW_MBR_OID");
		String newAccOid = inSp.getAsString("HK_NEW_ACC_OID");
		String newSubAccOid = inSp.getAsString("HK_NEW_SUB_ACC_CODE_OID");

		Session session = null;
		Iterator it = null;

		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ru from RightUsers ru where ru.isinMicOid=:isinMicOid and ru.addDefOid=:addDefOid " +
					"and ru.mbrIdOid=:mbrIdOid and ru.accIdOid=:accIdOid and ru.subAccIdOid=:subAccIdOid and " +
					"(ru.opType=:opType1 or ru.opType=:opType2 or ru.opType=:opType3) and ru.opStat=:opStat " +
					"and ru.plListOid=:plListOid order by ru.balSubjectToRu desc");

			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefOid", addDefOid);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accIdOid", accIdOid);
			query.setParameter("subAccIdOid", subAccIdOid);
			query.setParameter("plListOid", plListOid);
			query.setParameter("opType1", KSPConstants.RU_OPCODE_TEMETTU);
			query.setParameter("opType2", KSPConstants.RU_OPCODE_TEMETTU_BRUT);
			query.setParameter("opType3", KSPConstants.RU_OPCODE_TEMETTU_NET);
			query.setParameter("opStat", RightUsingConstants.GIRIS);

			it = query.iterate();

			while (it.hasNext()) {
				RightUsers ru = (RightUsers) it.next();
				/**
				 * Bu kaydın sec_ru_infos_oid'sine ait "S" durumunda kayıt varsa hata verilir.
				 */
				Query controlQuery = session.createQuery("select divPay from DivPayProgressControl divPay " +
						"where divPay.secRuInfosOid=:secRuInfosOid and divPay.progressFlag=:flag");
				controlQuery.setParameter("secRuInfosOid", ru.getRuRefOid());
				controlQuery.setParameter("flag", RightUsingConstants.STARTED);
				List list = controlQuery.list();
				if (list.size() > 0) {
					throw new KSPException(ErrorConstants.HK93_errorCode,
							"Şu anda temettü dağıtımı yapılmaktadır. İşleminizi lütfen daha sonra deneyiniz!");
				}

				/**
				 * Yeni hak kullanım kaydı her durumda yaratılır
				 */
				RightUsers newRu = new RightUsers();
				newRu.setComissionDate(new MKKDateTime(true).toDateString());
				newRu.setAccIdOid(newAccOid);
				newRu.setAddDefOid(addDefOid);
				newRu.setBalanceOid(ru.getBalanceOid());
				newRu.setIsinMicOid(isinMicOid);
				newRu.setMbrIdOid(newMbrOid);
				newRu.setOpStat(RightUsingConstants.GIRIS);
				newRu.setOpType(ru.getOpType());
				newRu.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				newRu.setRuCreatingDate(ru.getRuCreatingDate());
				newRu.setRuProcessDate(ru.getRuProcessDate());
				newRu.setRuRefOid(ru.getRuRefOid());
				newRu.setSubAccIdOid(newSubAccOid);
				newRu.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);

				/**
				 * RuRefOid ile Temettü oranı bulunur.
				 */
				Query divQuery = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
				divQuery.setParameter("ruRefOid", ru.getRuRefOid());
				RuInfoDivident rudiv = (RuInfoDivident) divQuery.list().get(0);
				BigDecimal ratio = rudiv.getDividentRatio();
				if (KSPConstants.RU_OPCODE_TEMETTU_BRUT == ru.getOpType())
					ratio = rudiv.getDividentBrutRatio();

				/**
				 * Eski kayıtta yeterli bakiye varsa azaltılır ve yeni temettü tutarı hesaplanır Bakiye sıfırlanıyorsa kaydın durumu iptal yapılır ve bakiyeler 0'lanır.
				 */

				BigDecimal balSubjectToRu = ru.getBalSubjectToRu();
				BigDecimal newBalSubjectToRu = balSubjectToRu.subtract(rtAmount);
				if (newBalSubjectToRu.compareTo(new BigDecimal(0)) > 0) {
					BigDecimal ruBalance = ru.getRuBalance();

					BigDecimal ruAmount = newBalSubjectToRu.multiply(ratio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_HALF_UP)).setScale(2,
							BigDecimal.ROUND_HALF_UP);
					ru.setBalSubjectToRu(newBalSubjectToRu);
					ru.setRuBalance(ruAmount);

					// Rehin çıkışı yapılan adet HK'ya konu adetten büyükse yeni
					// kaydın HK'ya konu adedi RT adedi olur. Temettü de buna
					// göre hesaplanır.
					newRu.setBalSubjectToRu(rtAmount);
					// BigDecimal newRuAmount =
					// ((rtAmount.multiply(ru.getRuBalance())).divide(balSubjectToRu,12,BigDecimal.ROUND_HALF_UP)).setScale(2,BigDecimal.ROUND_HALF_UP);
					BigDecimal newRuAmount = ruBalance.subtract(ru.getRuBalance());
					newRu.setRuBalance(newRuAmount);
					session.update(ru);
					session.save(newRu);
					break;
				}
				else {
					/**
					 * RT adedi HK'ya konu adetten büyükse yeni kaydın HK'ya konu adedi daha önceki kaydın HK'ya konu adedi kadar olur.
					 */
					newRu.setBalSubjectToRu(ru.getBalSubjectToRu());
					newRu.setRuBalance(ru.getRuBalance());
					/**
					 * eski kaydın bakiye değerleri sıfırlanır ve durumu iptale çekilir.
					 */
					ru.setBalSubjectToRu(new BigDecimal(0));
					ru.setRuBalance(new BigDecimal(0));
					ru.setOpStat(RightUsingConstants.IPTAL);
					session.update(ru);
					session.save(newRu);
					rtAmount = rtAmount.subtract(balSubjectToRu);
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		return outSp;
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_DATE <br>
	 * <b>Amac: </b> Gönderilen tarihte gönderilen IsinMic için Hak Kullandırım olup olmadığını kontrol eder. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>HK_ISIN_MIC_OID, HK_TODAY,END_TRANS_DATE(işlem tarihi >=today kontrolü için) <br>
	 * <b>Output:</b>RU_EXIST
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_DATE, validatorMethod = "isRuExistsAtDateForIsin_validate")
	public SP isRuExistsAtDateForIsin(SP inSp) throws KSPException {
		String isinMicOid = inSp.getAsString("HK_ISIN_MIC_OID");
		String today = inSp.getAsString("HK_TODAY");
		String endTransDate = inSp.existsKey("END_TRANS_DATE") ? inSp.getAsString("END_TRANS_DATE") : "";
		String opStat = inSp.existsKey("OP_STAT") ? inSp.getAsString("OP_STAT") : "";
		Session session = null;
		Iterator it = null;

		SP outSp = new SP();
		outSp.put("RU_EXIST", "0");

		try {
			session = HibernateUtil.getSession();
			int index = 0;
			if (inSp.existsAndNotBlank("CHECK_BP16_HK_CONTROL_NOTIF") && inSp.getAsString("CHECK_BP16_HK_CONTROL_NOTIF").equals("1")) {
				String q3 = "select ruInfo from RightUsingInfo ruInfo where ruInfo.isinMicOid=:isinMicOid and ruInfo.capIncDate>to_date(:akTransfAppDate, 'yyyymmdd') and ruInfo.capIncDate<to_date(:transferDate, 'yyyymmdd') ";
				q3 += "and ruInfo.opStat = 'OK'";

				Query<?> query = session.createQuery(q3);
				query.setParameter("isinMicOid", isinMicOid);
				query.setParameter("akTransfAppDate", inSp.getAsString("AK_TRANSF_APP_DATE"));
				query.setParameter("transferDate", inSp.getAsString("TRANS_DATE"));

				List list = query.list();

				if (list.size() > 0) {
					outSp.put("RU_EXIST_FOR_AK_TRANSF_APP_DATE", "1");
				}
				else {
					outSp.put("RU_EXIST_FOR_AK_TRANSF_APP_DATE", "0");
				}
				return outSp;
			}

			String q = "select ruInfo from RightUsingInfo ruInfo where ruInfo.isinMicOid=:isinMicOid and ruInfo.capIncDate<=to_date(:today, 'yyyymmdd') and ruInfo.transDate>to_date(:today, 'yyyymmdd') ";
			if (StringUtils.equals(opStat, ""))
				q += "and ruInfo.opStat != 'IP'";
			else
				q += "and ruInfo.opStat in('OK','OL')";

			Query<?> query = session.createQuery(q);
			query.setParameter("isinMicOid", isinMicOid);

			if (StringUtils.equals(endTransDate, ""))
				query.setParameter("today", today);
			else
				query.setParameter("today", endTransDate);

			List list = query.list();

			if (list.size() > 0) {
				outSp.put("RU_EXIST", "1");
			}
			for (int i = 0; i < list.size(); i++) {
				RightUsingInfo ruInfo = (RightUsingInfo) list.get(i);
				outSp.put("RU_INFO_LIST", index, "CAP_INC_DATE", ruInfo.getCapIncDate());
				outSp.put("RU_INFO_LIST", index, "TRANS_DATE", ruInfo.getTransDate());
				outSp.put("RU_INFO_LIST", index, "REF_NO", ruInfo.getRefNo());
				outSp.put("RU_INFO_LIST", index, "RU_INFOS_OID", ruInfo.getObjid());
				outSp.put("RU_INFO_LIST_SIMPLE", i, "CAP_INC_DATE", ruInfo.getCapIncDate());
				outSp.put("RU_INFO_LIST_SIMPLE", i, "TRANS_DATE", ruInfo.getTransDate());
				outSp.put("RU_INFO_LIST_SIMPLE", i, "REF_NO", ruInfo.getRefNo());
				outSp.put("RU_INFO_LIST_SIMPLE", i, "RU_INFOS_OID", ruInfo.getObjid());
				index++;
			}
			list.clear();
			query = null;
			String q1 = "select ruwp, ruInfo from RuInfoWithPrice ruwp, RightUsingInfo ruInfo where ruwp.ruRefOid=ruInfo.objid and (ruwp.ruIsinMicOid=:isinMicOid or ruwp.ruRuchanIsinMicOid=:isinMicOid) and ruInfo.capIncDate<=to_date(:today, 'yyyymmdd') and ruInfo.transDate>to_date(:today, 'yyyymmdd') ";
			if (StringUtils.equals(opStat, ""))
				q1 += "and ruInfo.opStat != 'IP'";
			else
				q1 += "and ruInfo.opStat in('OK','OL')";

			query = session.createQuery(q1);
			query.setParameter("isinMicOid", isinMicOid);
			if (StringUtils.equals(endTransDate, ""))
				query.setParameter("today", today);
			else
				query.setParameter("today", endTransDate);

			list = query.list();

			if (list.size() > 0) {
				outSp.put("RU_EXIST", "1");
			}
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				RightUsingInfo ruInfo = (RightUsingInfo) row[1];
				outSp.put("RU_INFO_LIST", index, "CAP_INC_DATE", ruInfo.getCapIncDate());
				outSp.put("RU_INFO_LIST", index, "TRANS_DATE", ruInfo.getTransDate());
				outSp.put("RU_INFO_LIST", index, "REF_NO", ruInfo.getRefNo());
				outSp.put("RU_INFO_LIST", index, "RU_INFOS_OID", ruInfo.getObjid());
				index++;
			}
			list.clear();
			query = null;
			String q2 = "select ruwop, ruInfo from RuInfoWOPrice ruwop, RightUsingInfo ruInfo where ruwop.ruRefOid=ruInfo.objid and ruwop.ruIsinMicOid=:isinMicOid and ruInfo.capIncDate<=to_date(:today, 'yyyymmdd') and ruInfo.transDate>to_date(:today, 'yyyymmdd') and ruInfo.opStat in('OK','OL')";
			if (StringUtils.equals(opStat, ""))
				q2 += "and ruInfo.opStat != 'IP'";
			else
				q2 += "and ruInfo.opStat in('OK','OL')";

			query = session.createQuery(q2);
			query.setParameter("isinMicOid", isinMicOid);
			if (StringUtils.equals(endTransDate, ""))
				query.setParameter("today", today);
			else
				query.setParameter("today", endTransDate);

			list = query.list();

			if (list.size() > 0) {
				outSp.put("RU_EXIST", "1");
			}
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				RightUsingInfo ruInfo = (RightUsingInfo) row[1];
				outSp.put("RU_INFO_LIST", index, "CAP_INC_DATE", ruInfo.getCapIncDate());
				outSp.put("RU_INFO_LIST", index, "TRANS_DATE", ruInfo.getTransDate());
				outSp.put("RU_INFO_LIST", index, "REF_NO", ruInfo.getRefNo());
				outSp.put("RU_INFO_LIST", index, "RU_INFOS_OID", ruInfo.getObjid());
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return outSp;
	}

	/*
	 * isRuExistAtDateForIsin fonksiyonunun validator fonksiyonudur.
	 * 
	 * @param inSp
	 * 
	 * @throws KSPException
	 */
	public static void isRuExistsAtDateForIsin_validate(SP inSp) throws KSPException {
		if (!inSp.existsKey("HK_ISIN_MIC_OID") || !inSp.existsKey("HK_TODAY"))
			throw new KSPException(YB07_errorCode, "Eksik bilgi");
	}
	
	/**
	 * <b>Servis adi: </b>HK_GET_RU_INFO_DETAILS
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK_GET_RU_INFO_DETAILS)
	public SP getRuInfoDetails(SP spIn) throws KSPException {

		SP spOut = new SP();

		try {

			RuInfoWithPrice ruInfoWithPrice = null;
			RuInfoWOPrice ruInfoWOPrice = null;
			RuInfoWOPrice ruInfoWOPriceII = null;
			RuInfoCapDecrease ruInfoCapDecrease = null;
			RuInfoDivident ruInfoDivident = null;

			for (int k = 0; k <= spIn.getSize("RU_INFO_LIST_SIMPLE"); k++) {
				HashMap ruDetail = RightUsingUtil.getRuInfoDetail(spIn.getAsString("RU_INFOS_OID"));
				ruInfoWithPrice = (RuInfoWithPrice) ruDetail.get("RuInfoWithPrice");
				ruInfoWOPrice = (RuInfoWOPrice) ruDetail.get("RuInfoWOPrice");
				ruInfoWOPriceII = (RuInfoWOPrice) ruDetail.get("RuInfoWOPriceII");
				ruInfoCapDecrease = (RuInfoCapDecrease) ruDetail.get("RuInfoCapDecrease");
				ruInfoDivident = (RuInfoDivident) ruDetail.get("RuInfoDivident");
			}

			boolean bedelli = ruInfoWithPrice != null;
			boolean bedelsiz = ruInfoWOPrice != null || ruInfoWOPriceII != null;
			boolean temettu = ruInfoDivident != null;
			boolean sermayeAzaltim = ruInfoCapDecrease != null;

			spOut.put("IS_BEDELLI", bedelli);
			spOut.put("IS_BEDELSIZ", bedelsiz);
			spOut.put("IS_DIVIDENT", temettu);
			spOut.put("IS_SERMAYE_AZALTIM", sermayeAzaltim);

			if (bedelli) {
				spOut.put("BEDELLI_RU_RUCHAN_ISIN_MIC_OID", ruInfoWithPrice.getRuRuchanIsinMicOid());
				spOut.put("BEDELLI_RU_RATIO", ruInfoWithPrice.getRuRatio());
			}

			if (bedelsiz) {
				spOut.put("BEDELSIZ_RU_ISIN_MIC_OID", ruInfoWOPrice != null ? ruInfoWOPrice.getRuIsinMicOid() : ruInfoWOPriceII.getRuIsinMicOid());
				spOut.put("BEDELSIZ_RU_RATIO",
						ruInfoWOPrice != null
								? ruInfoWOPrice.getRuRatio().add(ruInfoWOPriceII != null ? ruInfoWOPriceII.getRuRatio() : new BigDecimal("0"))
								: ruInfoWOPriceII.getRuRatio());
			}

			if (sermayeAzaltim) {
				spOut.put("CAP_DEC_RATIO", ruInfoCapDecrease.getCapDecRatio());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/*
	 * Haciz girişi yapar.
	 * 
	 * @param hcListOid
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param reason
	 * 
	 * @param amount
	 * 
	 * @throws KSPException
	 */
	public static void insertNewHcTransaction(String hcListOid, String isinMicOid, String addDefCodeOid, String reason, BigDecimal amount,
			String oldIsinMicOid, String instOid) throws KSPException {
		SP hcInsertSp = new SP();
		hcInsertSp.setServiceName(MksServiceEnum.MKK_HC_INSERT_HC_TRANSACTION);// "MKK_HC_INSERT_HC_TRANSACTION");
		hcInsertSp.put("TYPE", "");
		hcInsertSp.put("MKK_HC_OLD_ISIN_MIC_OID", oldIsinMicOid);
		hcInsertSp.put("MKK_HC_LIST_OID", hcListOid);
		hcInsertSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
		hcInsertSp.put("MKK_HC_ADD_DEF_CODE_OID", addDefCodeOid);
		hcInsertSp.put("MKK_HC_REASON", reason);
		hcInsertSp.put("MKK_HC_AMOUNT", amount);
		hcInsertSp.put("MKK_INST_OID", instOid);
		ServiceExecuter.execute(hcInsertSp);
	}


	public static SP call_GET_BANK(String eftCode, String eftOid) throws KSPException {
		SP sdrBankSp = new SP();
		try {
			if (StringUtils.isNotBlank(eftCode))
				sdrBankSp.put("EFT_CODE", eftCode);
			else
				sdrBankSp.put("EFT_OID", eftOid);
			sdrBankSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK);
			sdrBankSp = ServiceExecuter.execute(sdrBankSp);
			if (sdrBankSp.isEmpty())
				throw new KSPException(ErrorConstants.DB016_errorCode, "", new String[] { eftCode });
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sdrBankSp;
	}

	/*
	 * Banka kodu (EFT Kodu) ve şube kodu gönderilen Banka Şubesinin Oid'sini döner.
	 * 
	 * @param branchCode
	 * 
	 * @param eftCode
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getBranchOid(String branchCode, String eftCode) throws KSPException {
		SP bankSp = new SP();
		bankSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);// "ACCOUNT_GET_BANK_BRANCH");
		bankSp.put("BRANCH_CODE", branchCode);
		bankSp.put("EFT_CODE", eftCode);

		SP bankReturnSp = ServiceExecuter.execute(bankSp);
		if (bankReturnSp.existsKey("BANK_BRANCH_OID"))
			return ServiceExecuter.execute(bankSp).getAsString("BANK_BRANCH_OID");
		throw new KSPException(MB004_errorCode, "Muhabir banka hesap referansı tanımlı olmalıdır");// Muhabir
																									// banka
																									// kodu
																									// ya
																									// da
																									// şube
																									// kodu
																									// değişmiş.
	}

	public static SP getBranchOidbyEftCodeOid(String branchCode, String eftCodeOid) throws KSPException {

		Session session = null;
		BankBranch bankBranch = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select branch from BankBranch branch " +
					"where branch.bank.objid = :eftCodeOid " +
					"and branch.branchCode = :branchCode");
			query.setParameter("eftCodeOid", eftCodeOid);
			query.setParameter("branchCode", branchCode);
			Iterator iterator = query.iterate();
			if (iterator.hasNext()) {
				bankBranch = (BankBranch) iterator.next();
				spOut.put("BANK_BRANCH_OID", bankBranch.getObjid());
				spOut.put("BANK_BRANCH_NAME", bankBranch.getBranchName());
			}

			if (bankBranch != null) {
				spOut.put("BANK_BRANCH_OID", bankBranch.getObjid());
				spOut.put("BANK_BRANCH_CODE", bankBranch.getBranchCode());
				spOut.put("BANK_BRANCH_NAME", bankBranch.getBranchName());
				spOut.put("BANK_CODE", bankBranch.getBank().getBankCode());
				spOut.put("BANK_NAME", bankBranch.getBank().getBankName());
				spOut.put("EMKT_CITY_CODE", bankBranch.getEmktCityCode());
			}
			else {

				throw new KSPException(MB004_errorCode, "Muhabir banka hesap referansı tanımlı olmalıdır");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/*
	 * Şube Oid'si gönderilen Banka Şubesinin detay bilgilerini döner.
	 * 
	 * @param branchOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getBranch(String branchOid) throws KSPException {
		SP bankSp = new SP();
		bankSp.setServiceName(MksServiceEnum.ACCOUNT_GET_BANK_BRANCH);// "ACCOUNT_GET_BANK_BRANCH");
		bankSp.put("BANK_BRANCH_OID", branchOid);

		return ServiceExecuter.execute(bankSp);
	}

	/**
	 * <b>Servis adi: </b>MKK_HK_IS_MAHSUP_UW_INVESTOR_EXIST <br>
	 * <b>Amac: </b> Gönderilen MicOid'nin Mahsup istemeyen yatırımcı listesinde olup olmadığını döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MIC <br>
	 * <b>Output:</b>MAHSUP_EXIST
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_IS_MAHSUP_UW_INVESTOR_EXIST, validatorMethod = "isMahsupUwInvestorExist_validate")
	public SP isMahsupUwInvestorExist(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;

		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mahsupUw from MahsupUWInvestor as mahsupUw " +
					"where mahsupUw.micOid=:micOid");

			query.setParameter("micOid", getMicOid(spIn.getAsString("MIC")));
			it = query.iterate();

			if (it.hasNext())
				spOut.put("MAHSUP_EXIST", true);
			else
				spOut.put("MAHSUP_EXIST", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spOut;
	}
	
	/*
	 * isMahsupUwInvestorExist fonksiyonunun validator fonksiyonudur.
	 * 
	 * @param spIn
	 * 
	 * @throws KSPException
	 */
	public static void isMahsupUwInvestorExist_validate(SP spIn) throws KSPException {
		if (!spIn.existsKey("MIC"))
			throw new KSPException(YB07_errorCode, "Eksik bilgi");
	}

	/*
	 * Gönderilen bilgileri bildirim sistemine iletir.
	 * 
	 * @param spIn
	 * 
	 * @param errorCode
	 * 
	 * @param orderIndex
	 * 
	 * @param messageOid
	 * 
	 * @param senderMember
	 * 
	 * @param purpose
	 * 
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String errorCode, String orderIndex, String messageOid, String senderMember, String purpose,
			String messageType, String logNote, boolean executeInNewTx) throws KSPException {
		spIn.put("ERROR_CODE", errorCode);
		if (orderIndex == null || orderIndex.equals("") || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
			orderIndex = "1";
		spIn.put("ORDER_INDEX", orderIndex);
		spIn.put("MESSAGE_OID", messageOid);
		spIn.put("PURPOSE", purpose);
		spIn.put("SENDER_MEMBER", senderMember);
		spIn.put("TYPE", messageType);
		if (!logNote.equals(""))
			spIn.put("NOTES", logNote);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);// "NOTIFICATION_MAKE_NOTIFICATION");
		if (executeInNewTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}

	/*
	 * Gönderilen bilgilerin Rehin Teminat'a girişini yapar.
	 * 
	 * @param plListOid
	 * 
	 * @param reason
	 * 
	 * @param msgIdOid
	 * 
	 * @param sender
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefOid
	 * 
	 * @param amount
	 * 
	 * @throws KSPException
	 */
	public static void insertNewPlEntry(String plListOid, String reason, String msgIdOid, BigDecimal msgSeqNo, String sender, String isinMicOid,
			String addDefOid, BigDecimal amount) throws KSPException {
		SP plSp = new SP();

		plSp.put("PL_LIST_OID", plListOid);
		plSp.put("REASON", reason);
		plSp.put("MSG_ID_OID", msgIdOid);
		plSp.put("MSG_SEQ_NO", msgSeqNo);
		plSp.put("SENDER", sender);
		plSp.put("ISIN_MIC_OID", isinMicOid);
		plSp.put("ADD_DEF_OID", addDefOid);
		plSp.put("AMOUNT", amount);
		plSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);// "MKK_RT_INSERT_NEW_ENTRY");

		ServiceExecuter.execute(plSp);
	}

	public static SP insertPlExitEntryWithPlOid(String plOid,
			String reason,
			String msgIdOid,
			BigDecimal msgSeqNo,
			String sender,
			String isinMicOid,
			String addDefCodeOid,
			BigDecimal amount) throws KSPException {
		SP spSendParams = new SP();
		spSendParams.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);// "MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID");
		spSendParams.put("PL_OID", plOid);
		spSendParams.put("REASON", reason);
		spSendParams.put("MSG_ID_OID", msgIdOid);
		spSendParams.put("MSG_SEQ_NO", msgSeqNo);
		spSendParams.put("SENDER", sender);
		spSendParams.put("ISIN_MIC_OID", isinMicOid);
		spSendParams.put("ADD_DEF_OID", addDefCodeOid);
		spSendParams.put("AMOUNT", amount);
		return ServiceExecuter.execute(spSendParams);
	}

	public static SP getHcListByAccOid(String accOid) throws KSPException {
		SP outSp = new SP();

		outSp.put("MKK_HC_ACC_OID", accOid);
		outSp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);// "MKK_HC_FIND_ACC_RELATED_DISTRESS");
		return ServiceExecuter.execute(outSp);
	}
	
	public static SP getHcListByAccOid(String accOid, String addDefCodeOid) throws KSPException {
		SP outSp = new SP();
		outSp.put("MKK_HC_ACC_OID", accOid);
		outSp.put("ADD_DEF_CODE_OID", addDefCodeOid);
		outSp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
		return ServiceExecuter.execute(outSp);
	}

	public static void exitHcTransaction(String hcListOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String reason, String instOid)
			throws KSPException {
		SP distressCancelSp = new SP();
		distressCancelSp.setServiceName(MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION);// "MKK_HC_EXIT_HC_TRANSACTION");
		distressCancelSp.put("MKK_HC_LIST_OID", hcListOid);
		distressCancelSp.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
		distressCancelSp.put("MKK_HC_ADD_DEF_CODE_OID", addDefCodeOid);
		distressCancelSp.put("MKK_HC_AMOUNT", amount);
		distressCancelSp.put("MKK_HC_REASON", reason);
		distressCancelSp.put("MKK_INST_OID", instOid);
		ServiceExecuter.execute(distressCancelSp);
	}

	public static SP findPlListInformationByOid(String plListOid) throws KSPException {
		SP plSp = new SP();
		plSp.put("PL_LIST_OID", plListOid);
		plSp.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);// "MKK_RT_FIND_LIST_INFORMATION_BY_OID");

		return ServiceExecuter.execute(plSp);
	}

	public static void askForPrivilage(SP orderSP) throws KSPException {
		{
			SP message = new SP();
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);// "ACCESS_CONTROL_ASK_FOR_PRIVILAGE");
			message.put("USER_CODE", orderSP.getAsString("USER_CODE"));
			message.put("MSG_TYPE", orderSP.getAsString("MSG_TYPE"));
			message.put("MSG_PURPOSE", orderSP.getAsString("MSG_PURPOSE"));
			// check the SmartCard ....
			if (orderSP.existsKey("MBR_ID_OID")) {
				message.put("MBR_ID_OID", orderSP.getAsString("MBR_ID_OID"));
			}
			else if (orderSP.existsKey("MBR_ID")) {
				message.put("MBR_ID", orderSP.getAsString("MBR_ID"));
			}
			SP spout = ServiceExecuter.execute(message);
			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderenin ilgili kurumdan kıymet transfer etmeye yetkisi yok");
			}
		}
	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", userCode);
		spIn.put("MBR_ID", mbrId);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	/*
	 * Üye kodunun verilen hesap sınıfına ait accOid'sini döner.
	 * 
	 * @param mbrId
	 * 
	 * @param accClass
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String getAccountOidByClassAndMbrOid(String mbrOid, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);// "ACCOUNT_GET_MBRACC_BY_CLASS");
		spIn.put("MEMBER_OID", mbrOid);
		spIn.put("ACC_CLASS", accClass);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");

		return null;
	}

	/*
	 * Talimat oluşturur.
	 * 
	 * @param date
	 * 
	 * @param sdrMbrOid
	 * 
	 * @param rcvMbrOid
	 * 
	 * @param sdrAccOid
	 * 
	 * @param rcvAccOid
	 * 
	 * @param sdrSubAccOid
	 * 
	 * @param rcvSubAccOid
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param amount
	 * 
	 * @param instCode
	 * 
	 * @param msgIdOid
	 * 
	 * @param msgSeqNo
	 * 
	 * @return
	 * 
	 * @throws Exception
	 */
	public static SP createAndExecuteInstruction(String date,
			String sdrMbrOid,
			String rcvMbrOid,
			String sdrAccOid,
			String rcvAccOid,
			String sdrSubAccOid,
			String rcvSubAccOid,
			String isinMicOid,
			String addDefCodeOid,
			BigDecimal amount,
			String instCode,
			String msgIdOid,
			String msgSeqNo) throws KSPException {
		return createInstruction(date,
				sdrMbrOid,
				rcvMbrOid,
				sdrAccOid,
				rcvAccOid,
				sdrSubAccOid,
				rcvSubAccOid,
				isinMicOid,
				addDefCodeOid,
				amount,
				instCode,
				msgIdOid,
				msgSeqNo,
				KSPConstants.BAKIYE_HAZIR,
				RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
	}

	public static SP accessControlProcessMessage(SP spIn, String purpose, String senderReference, String sender, String senderMember,
			String messageType, boolean newTx, String channelType) throws KSPException {
		SP message = new SP();
		SP spout = null;

		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);// "ACCESS_CONTROL_PROCESS_MESSAGE");
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", sender);
		message.put("SENDER_MEMBER", senderMember);

		// check the SmartCard ....
		if (spIn.existsKey("CORE_RC")) {
			// SmartCard present
			message.put("XML", spIn.get("CORE_RC").toString());
			message.put("SIGN", spIn.get("CORE_SIGN").toString());
		}
		else {
			// No Smartcard
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
		}

		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", senderReference);
		message.put("PURPOSE", purpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", messageType);
		message.put("MSG_CHANNEL", channelType);

		if (newTx)
			spout = ServiceExecuter.executeInNewTx(message);
		else
			spout = ServiceExecuter.execute(message);

		message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
		message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
		message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
		message.put("MSG_FUNCTION_OID", spout.getAsString("MSG_FUNCTION_OID"));
		message.remove("XML");
		message.remove("SIGN");

		return message;
	}

	private static SP getMbrBankInfo(String mbrIdOid) throws KSPException {

		SP mbrBankSp = new SP();
		mbrBankSp.put("MBR_ID_OID", mbrIdOid);
		mbrBankSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER_BANK_INFO);// "ACCOUNT_GET_MEMBER_BANK_INFO");
		return ServiceExecuter.execute(mbrBankSp);

	}

	/*
	 * Gönderilen CurrencyCode'un OID'sini döner.
	 * 
	 * @param currCode
	 * 
	 * @return currencyCodeOid
	 * 
	 * @throws KSPException
	 */
	public static String getCurrencyOid(String currCode) throws KSPException {
		Currency curr = new CurrencyModel().findByCurrencyCode(currCode);
		if (curr == null)
			throw new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil");
		return curr.getObjid();
	}

	/*
	 * Gönderilen CurrencyOid'nin CurrencyCode'unu döner.
	 * 
	 * @param currCode
	 * 
	 * @return currencyCodeOid
	 * 
	 * @throws KSPException
	 */
	public static String getCurrencyCode(String currCodeOid) throws KSPException {
		Currency curr = (Currency) (CacheHelper.getCacheByOid(currCodeOid, Currency.class));
		if (curr == null)
			throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));
		return curr.getCurrencyCode();
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_GET_RU_INFO <br>
	 * <b>Amac: </b>refNosu verilen Hak Kullandırım ile ilgili bilgileri döner. sadece SEC_RU_INFOS tablosundaki ilgili kayda ait satırı döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>RU_REFNO/RU_OID <br>
	 * <b>Output:</b>RU_OID, RU_REFNO, ISIN, MBR_ID_OID
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_GET_RU_INFO)
	public static SP getRUInfo(SP spIn) throws KSPException {
		Session session = null;
		List lst = null;
		try {
			String refNo = spIn.existsKey("RU_REFNO") ? spIn.getAsString("RU_REFNO") : "";
			String ruOid = spIn.existsKey("RU_OID") ? spIn.getAsString("RU_OID") : "";
			session = HibernateUtil.getSession();
			if (!ruOid.equals("")) {
				Query<?> query = session.createQuery(
						"select ruInfo from RightUsingInfo ruInfo, RuInfoDivident ruDiv where ruInfo.objid=:objid and ruDiv.ruRefOid=ruInfo.objid");
				query.setParameter("objid", ruOid);
				lst = query.list();

				if (lst.size() < 1) {
					query = session.createQuery(
							"select ruInfo from RightUsingInfo ruInfo, SecRuSqueezeOut secRuSquOut where ruInfo.objid=:objid and secRuSquOut.ruRefOid=ruInfo.objid");
					query.setParameter("objid", ruOid);
					lst = query.list();
				}
			}
			else if (!refNo.equals("")) {
				Query<?> query = session.createQuery(
						"select ruInfo from RightUsingInfo ruInfo, RuInfoDivident ruDiv where ruInfo.refNo=:refNo and ruDiv.ruRefOid=ruInfo.objid");
				query.setParameter("refNo", refNo);
				lst = query.list();

				if (lst.size() < 1) {
					query = session.createQuery(
							"select ruInfo from RightUsingInfo ruInfo, SecRuSqueezeOut secRuSquOut where ruInfo.refNo=:refNo and secRuSquOut.ruRefOid=ruInfo.objid");
					query.setParameter("refNo", refNo);
					lst = query.list();
				}
			}
			else
				return null;

			if (lst.size() < 1)
				return null;

			RightUsingInfo ruInfo = (RightUsingInfo) lst.get(0);
			SP returnSp = new SP();
			returnSp.put("RU_OID", ruInfo.getObjid());
			returnSp.put("RU_REFNO", ruInfo.getRefNo());
			returnSp.put("ISIN", getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN"));
			returnSp.put("MBR_ID_OID", ruInfo.getMbrIdOid());

			return returnSp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_GET_RU_COUNT_BY_RU_INFOS_OID_AND_ISIN <br>
	 * <b>Amac: </b>OID'si gönderilen hak kullanımından faydalanacak olan yatırımcılar arasından ilgili isin ve durum kodu gönderilen durum koduna eşit olanların ve sayısını döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>RU_OID, OP_STAT , ISIN <br>
	 * <b>Output:</b>RU_COUNT
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_GET_RU_COUNT_BY_RU_INFOS_OID_AND_ISIN)
	public SP getRuCountbyRuInfosOidAndOpStatandIsin(SP spIn) throws KSPException {
		String ruRefOid = spIn.getAsString("RU_OID");
		String opStat = spIn.getAsString("OP_STAT");
		String isin = spIn.getAsString("ISIN");
		SP spOut = new SP();
		spOut.put("ISIN", isin);
		spOut.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		String isinMicOid = ServiceExecuter.execute(spOut).getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select count(ru.objid) from RightUsers ru " +
					"where ru.ruRefOid = :ruRefOid and ru.opType in (:opType1, :opType2, :opType3, :opType4, :opType5) " +
					"and ru.opStat=:opStat " +
					"and ru.isinMicOid=:isinMicOid");
			query.setParameter("opStat", opStat);
			query.setParameter("opType1", KSPConstants.RU_OPCODE_TEMETTU);
			query.setParameter("opType2", KSPConstants.RU_OPCODE_TEMETTU_BRUT);
			query.setParameter("opType3", KSPConstants.RU_OPCODE_TEMETTU_NET);
			query.setParameter("opType4", KSPConstants.RU_OPCODE_TEMETTU_FARK);
			query.setParameter("opType5", KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET);
			query.setParameter("ruRefOid", ruRefOid);
			query.setParameter("isinMicOid", isinMicOid);
			List list = query.list();
			SP returnSp = new SP();
			returnSp.put("RU_COUNT", list.get(0).toString());
			return returnSp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static BigDecimal getBankAccBalance(String mbrIdOid, String currCodeOid) throws KSPException {
		SP spSendParam = new SP();
		spSendParam.put("MBR_ID_OID", mbrIdOid);
		spSendParam.put("BANK_BRANCH_CODE_OID", RightUsingUtil.getCorrBankBranchOid(currCodeOid));
		spSendParam.put("ACCOUNT_NO", RightUsingUtil.getCorrBankWPAccNo(RightUsingUtil.getCorrBankBranchOid(currCodeOid)));
		spSendParam.put("CURR_CODE_OID", currCodeOid);

		spSendParam.setServiceName(MksServiceEnum.CASH_GET_CORRBANK_ACC_BALANCE);
		SP spGetParam = ServiceExecuter.execute(spSendParam);
		if (spGetParam.existsKey("BALANCE"))
			return spGetParam.get("BALANCE").toBigDecimal();

		return new BigDecimal(0);
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	public static void logCsv(String msgOid, String orderIndex, String csvRow, KSPException ex) throws KSPException {
		MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderIndex, csvRow, ex);
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_CREATE_RU_INFO_REPORT_FOR_WEB <br>
	 * <b>Amac: </b>Webde kullanılmak üzere, gönderilen parametrelere uyan hak kullanım kayıtlarını döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>IS_BEDELLI, IS_BEDELSIZ, IS_DIVIDENT, IS_ALL, ISIN, ADD_DEF, CAP_INC_DATE, CAP_INC_END_DATE, TRANS_DATE, TRANS_END_DATE, MEMBER_ID <br>
	 * <b>Output:</b>
	 * <ul>
	 * CORE_DATA, i,
	 * <li>IHRACCI</li>
	 * <li>ISIN</li>
	 * <li>EK_TANIM</li>
	 * <li>MAHSUP</li>
	 * <li>KUL_TAR</li>
	 * <li>ISL_TAR</li>
	 * <li>BEDELLI_ORANI</li>
	 * <li>BEDELLI_MIKTARI</li>
	 * <li>BEDELLI_KUPON_NO</li>
	 * <li>SON_KUL_TAR</li>
	 * <li>KUL_BEDELI</li>
	 * <li>BEDELSIZ_MIKTARI</li>
	 * <li>BEDELSIZ_ORANI</li>
	 * <li>BEDELSIZ_KUPON</li>
	 * <li>VERILEN_ISIN</li>
	 * <li>NET_TEMETTU_ORANI</li>
	 * <li>BRUT_TEMETTU_ORANI</li>
	 * <li>TEMETTU_KUPON</li>
	 * <li>RUCHAN_ISIN</li>
	 * <li>SON_KUL_SAATI</li>
	 * </ul>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_CREATE_RU_INFO_REPORT_FOR_WEB)
	public SP createRUInfoReportForWeb(SP spIn) throws KSPException {

		boolean fromPortal = spIn.existsKey("FROM_PORTAL");

		String[] parameterArray = new String[] { spIn.getAsString("IS_BEDELLI"), spIn.getAsString("IS_BEDELSIZ"), spIn.getAsString("IS_DIVIDENT"), spIn.getAsString("IS_ALL"), spIn.getAsString("ISIN")
				.concat("%"), spIn.getAsString("ADD_DEF").concat("%"), spIn.getAsString("CAP_INC_DATE"), spIn.getAsString("CAP_INC_END_DATE"), spIn.getAsString("TRANS_DATE"), spIn
						.getAsString("TRANS_END_DATE"),
				spIn.existsKey("MEMBER_ID") ? spIn.getAsString("MEMBER_ID").concat("%") : "%", "N"
		};

		String columnTitles[] = new String[] { "IHRACCI", "ISIN", "EK_TANIM", "MAHSUP", "KUL_TAR", "ISL_TAR", "BEDELLI_ORANI", "BEDELLI_MIKTARI", "BEDELLI_KUPON_NO", "SON_KUL_TAR", "KUL_BEDELI",
				"BEDELSIZ_MIKTARI", "BEDELSIZ_ORANI", "BEDELSIZ_KUPON", "VERILEN_ISIN", "NET_TEMETTU_ORANI", "BRUT_TEMETTU_ORANI", "TEMETTU_KUPON", "RUCHAN_ISIN", "SON_KUL_SAATI",
				"BEDELSIZ_DIGER_ORAN",
				"BEDELSIZ_TEMETTU_ORANI", "CAPITAL", "SERMAYE_TURU", "REG_CAPITAL_CEILING", "IVR_CODE", "EXCH_CODE", "GROUP_CODE", "ISIN_DESC", "IHRACCI_UNVAN", "VADESI"
		};

		String columnTitlesforPortal[] = new String[] { "IHRACCI", "ISIN", "ISL_TAR", "KUL_TAR", "BEDELLI_ORANI", "SON_KUL_TAR", "BEDELSIZ_ORANI", "NET_TEMETTU_ORANI", "BRUT_TEMETTU_ORANI",
				"BEDELSIZ_DIGER_ORAN", "BEDELSIZ_TEMETTU_ORANI", "CAPITAL", "SERMAYE_TURU", "ISIN_DESC", "IHRACCI_UNVAN", "EXCH_CODE", "GROUP_CODE", "VADESI"
		};

		String sqlStr = "SELECT " +
				"MEMBERS.MBR_ID AS IHRACCI, " +
				"ISIHR.ISIN AS ISIN, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"DECODE(SEC_RU_INFOS.MAHSUP,'N','HAYIR','EVET') AS MAHSUP, " +
				"TO_CHAR(SEC_RU_INFOS.CAP_INC_DATE,'DD.MM.YYYY') AS KUL_TAR, " +
				(spIn.existsKey("FROM_IVR") ? "TO_CHAR(SEC_RU_INFOS.TRANS_DATE,'YYYY.MM.DD') AS ISL_TAR, " : "TO_CHAR(SEC_RU_INFOS.TRANS_DATE,'DD.MM.YYYY') AS ISL_TAR, ") +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.RU_RATIO), ' ') AS BEDELLI_ORANI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.INC_AMOUNT), ' ') AS BEDELLI_MIKTARI, " +
				"NVL(REPLACE(REPLACE(SEC_RU_INFO_WP.COUPON_NO, 'T' ,''), 'R' ,''), ' ') AS BEDELLI_KUPON_NO, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.RU_END_DATE,'DD.MM.YYYY'), ' ') AS SON_KUL_TAR, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WP.RU_PRICE), ' ') AS KUL_BEDELI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WOP.INC_AMOUNT), ' ') AS BEDELSIZ_MIKTARI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WOP.RU_RATIO), ' ') AS BEDELSIZ_ORANI, " +
				"NVL(REPLACE(REPLACE(SEC_RU_INFO_WOP.COUPON_NO, 'T' ,''), 'R' ,''), ' ') AS BEDELSIZ_KUPON, " +
				"NVL(DECODE(ISWP.ISIN, NULL, ISWOP.ISIN, ISWP.ISIN), ' ') AS VERILEN_ISIN, " +
				"NVL(TO_CHAR(SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO), ' ') AS NET_TEMETTU_ORANI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO), ' ') AS BRUT_TEMETTU_ORANI, " +
				"NVL(REPLACE(REPLACE(SEC_RU_INFO_DIVIDENT.COUPON_NO, 'T' ,''), 'R' ,''), ' ') AS TEMETTU_KUPON, " +
				"NVL(ISRUC.ISIN, ' ') AS RUCHAN_ISIN, " +
				"NVL(TO_CHAR(TO_TIMESTAMP(SEC_RU_INFO_WP.RU_END_TIME,'HH24:MI:SS'), 'HH24:MI:SS'), ' ') AS SON_KUL_SAATI, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WOP.OTHER_RU_RATIO), ' ') AS BEDELSIZ_DIGER_ORAN, " +
				"NVL(TO_CHAR(SEC_RU_INFO_WOP.TEMETTU_RU_RATIO), ' ') AS BEDELSIZ_TEMETTU_ORANI, " +
				"ISIHR.CAPITAL AS CAPITAL, " +
				"ISIHR.SERMAYE_TURU AS SERMAYE_TURU, " +
				"ISIHR.REG_CAPITAL_CEILING AS REG_CAPITAL_CEILING, " +
				"ISIHR.IVR_CODE AS IVR_CODE, " +
				"IMIHR.EXCH_CODE AS EXCH_CODE, " +
				"IMIHR.GROUP_CODE AS GROUP_CODE, " +
				"ISIHR.ISIN_DESC AS ISIN_DESC, " +
				"MEMBERS.TITLE AS IHRACCI_UNVAN, " +
				"TO_CHAR(ISIHR.VADESI,'DD.MM.YYYY') AS VADESI " +
				"FROM " +
				"MEMBERS,  " +
				"MBR_ISSUE_CLASS, " +
				"ISINS_MICS IMIHR, " +
				"ISINS ISIHR, " +
				"ISINS_MICS IMRUC, " +
				"ISINS ISRUC, " +
				"SEC_ADDITIONAL_DEFS, " +
				"SEC_RU_INFOS, " +
				"SEC_RU_INFO_WP, " +
				"SEC_RU_INFO_WOP, " +
				"SEC_RU_INFO_DIVIDENT, " +
				"ISINS ISWP, " +
				"ISINS_MICS IMWP, " +
				"ISINS ISWOP,  " +
				"ISINS_MICS IMWOP, " +
				"SEC_RU_CAP_DECREASE " +
				"WHERE " +
				"((? ='1' AND SEC_RU_INFO_WP.RU_INFOS_OID IS NOT NULL) OR (? ='1' AND SEC_RU_INFO_WOP.RU_INFOS_OID IS NOT NULL) OR (? ='1' AND SEC_RU_INFO_DIVIDENT.RU_INFOS_OID IS NOT NULL) OR (?='1')) "
				+
				"AND MEMBERS.OBJID = SEC_RU_INFOS.MBR_ID_OID " +
				"AND IMIHR.OBJID = SEC_RU_INFOS.ISIN_MIC_OID " +
				"AND ISIHR.OBJID = IMIHR.ISIN_OID " +
				"AND SEC_ADDITIONAL_DEFS.OBJID = SEC_RU_INFOS.ADD_DEF_CODE_OID " +
				"AND SEC_RU_INFO_WP.RU_INFOS_OID(+) = SEC_RU_INFOS.OBJID " +
				"AND SEC_RU_INFO_WOP.RU_INFOS_OID(+) = SEC_RU_INFOS.OBJID " +
				"AND SEC_RU_INFO_DIVIDENT.RU_INFOS_OID(+) = SEC_RU_INFOS.OBJID " +
				"AND SEC_RU_CAP_DECREASE.RU_INFOS_OID(+) = SEC_RU_INFOS.OBJID " +
				"AND IMWOP.OBJID(+) = SEC_RU_INFO_WOP.RU_ISIN_MIC_OID " +
				"AND ISWOP.OBJID(+) = IMWOP.ISIN_OID " +
				"AND IMRUC.OBJID(+) = SEC_RU_INFO_WP.RU_RUCHAN_ISIN_MIC_OID " +
				"AND ISRUC.OBJID(+) = IMRUC.ISIN_OID " +
				"AND IMWP.OBJID(+) = SEC_RU_INFO_WP.RU_ISIN_MIC_OID " +
				"AND ISWP.OBJID(+) = IMWP.ISIN_OID " +
				"AND MEMBERS.RECORD_STATUS='A' " +
				"AND IMIHR.RECORD_STATUS='A' " +
				"AND ISIHR.RECORD_STATUS='A' " +
				"AND MBR_ISSUE_CLASS.RECORD_STATUS='A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS='A' " +
				"AND SEC_RU_INFOS.RECORD_STATUS='A' " +
				"AND (SEC_RU_INFO_WP.RECORD_STATUS='A' OR SEC_RU_INFO_WP.OBJID IS NULL) " +
				"AND (SEC_RU_INFO_WOP.RECORD_STATUS='A' OR SEC_RU_INFO_WOP.OBJID IS NULL) " +
				"AND (SEC_RU_INFO_DIVIDENT.RECORD_STATUS='A' OR SEC_RU_INFO_DIVIDENT.OBJID IS NULL) " +
				"AND (ISWOP.RECORD_STATUS='A' OR ISWOP.OBJID IS NULL) " +
				"AND (IMWOP.RECORD_STATUS='A' OR IMWOP.OBJID IS NULL) " +
				"AND (ISRUC.RECORD_STATUS='A' OR ISRUC.OBJID IS NULL) " +
				"AND (IMRUC.RECORD_STATUS='A' OR IMRUC.OBJID IS NULL) " +
				"AND (ISWP.RECORD_STATUS='A' OR ISWP.OBJID IS NULL) " +
				"AND (IMWP.RECORD_STATUS='A' OR IMWP.OBJID IS NULL) " +
				"AND (SEC_RU_CAP_DECREASE.RECORD_STATUS='A' OR SEC_RU_CAP_DECREASE.OBJID IS NULL) " +
				"AND SEC_RU_INFOS.OP_STAT IN ('ON', 'OL', 'OK') " +
				"AND ISIHR.ISIN LIKE ? " +
				"AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE LIKE ? " +
				"AND TO_CHAR(SEC_RU_INFOS.CAP_INC_DATE,'YYYYMMDD') BETWEEN NVL(?, '00010101') and NVL(?, '29990101') " +
				"AND TO_CHAR(SEC_RU_INFOS.TRANS_DATE,'YYYYMMDD')  BETWEEN NVL(?, '00010101') and NVL(?, '29990101') " +
				"AND MEMBERS.MBR_ID LIKE ? " +
				"AND MBR_ISSUE_CLASS.MBR_ID_OID = MEMBERS.OBJID " +
				"AND MBR_ISSUE_CLASS.TEST = ? " +
				"ORDER BY SEC_RU_INFOS.RU_REFNO ";

		SP outBag = new SP();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);
			pstmt = assignStatementValues(pstmt, parameterArray);
			rs = pstmt.executeQuery();
			
			String tableName = spIn.existsKey("FROM_IVR") && spIn.get("FROM_IVR").toBoolean() ? "DIVIDEND_TABLE" : "CORE_DATA";
			
			int rowIndex = 0;
			while (rs.next()) {
				for (int i = 0; i < columnTitles.length; i++) {
					if (fromPortal) {
						if (ArrayUtils.contains(columnTitlesforPortal, columnTitles[i]))
							outBag.put(tableName, rowIndex, columnTitles[i], rs.getString(i + 1));
					}
					else
						outBag.put(tableName, rowIndex, columnTitles[i], rs.getString(i + 1));
				}

				rowIndex++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;

	}

	private static PreparedStatement assignStatementValues(PreparedStatement pstmt, String[] parameters) throws Exception {
		for (int i = 0; i < parameters.length; i++) {
			pstmt.setString(i + 1, parameters[i]);
		}
		return pstmt;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_GET_RU_INFO_WP <br>
	 * <b>Amac: </b>Webde kullanılmak üzere, gönderilen parametrelere uyan hak kullanım kayıtlarını döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>RU_REFNO,RU_OID <br>
	 * <b>Output:</b>RU_OID, RU_REFNO, ISIN, MBR_ID_OID, INST_EFT_CODE, INST_BRANCH_CODE, BANK_ACC_NO
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_GET_RU_INFO_WP)
	public SP getRUInfoWp(SP spIn) throws KSPException {
		Session session = null;
		List list = null;
		try {
			String refNo = spIn.existsKey("RU_REFNO") ? spIn.getAsString("RU_REFNO") : "";
			String ruOid = spIn.existsKey("RU_OID") ? spIn.getAsString("RU_OID") : "";
			session = HibernateUtil.getSession();
			if (!ruOid.equals("")) {
				Query<?> query = session.createQuery(
						"select ruInfo, ruwp from RightUsingInfo ruInfo, RuInfoWithPrice ruwp where ruInfo.objid=:objid and ruwp.ruRefOid=ruInfo.objid");
				query.setParameter("objid", ruOid);
				list = query.list();
			}
			else if (!refNo.equals("")) {
				Query<?> query = session.createQuery(
						"select ruInfo, ruwp from RightUsingInfo ruInfo, RuInfoWithPrice ruwp where ruInfo.refNo=:refNo and ruwp.ruRefOid=ruInfo.objid");
				query.setParameter("refNo", refNo);
				list = query.list();
			}
			else
				return null;

			if (!(list.size() > 0))
				return null;

			Object[] row = (Object[]) list.get(0);
			RightUsingInfo ruInfo = (RightUsingInfo) row[0];
			RuInfoWithPrice ruwp = (RuInfoWithPrice) row[1];
			SP returnSp = new SP();
			returnSp.put("RU_OID", ruInfo.getObjid());
			returnSp.put("RU_REFNO", ruInfo.getRefNo());
			returnSp.put("ISIN", getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString("ISIN"));
			returnSp.put("MBR_ID_OID", ruInfo.getMbrIdOid());

			if (ruwp.getBankBranchOid() != null) {
				SP branchSp = getBranch(ruwp.getBankBranchOid());
				returnSp.put("INST_EFT_CODE", branchSp.getAsString("BANK_CODE"));
				returnSp.put("INST_BRANCH_CODE", branchSp.getAsString("BANK_BRANCH_CODE"));
				returnSp.put("BANK_ACC_NO", ruwp.getBankAccNo());
			}
			else {
				SP mbrBankSp = getMbrBankInfo(ruInfo.getMbrIdOid());
				if (mbrBankSp.existsKey("BANK", 0, "EFT_CODE")) {
					returnSp.put("INST_EFT_CODE", mbrBankSp.getAsString("BANK", 0, "EFT_CODE"));
					returnSp.put("INST_BRANCH_CODE", mbrBankSp.getAsString("BANK", 0, "BRANCH_CODE"));
					returnSp.put("BANK_ACC_NO", mbrBankSp.getAsString("BANK", 0, "BANK_ACC_NO"));
				}
				else {
					returnSp.put("INST_EFT_CODE", "");
					returnSp.put("INST_BRANCH_CODE", "");
					returnSp.put("BANK_ACC_NO", "");
				}
			}

			return returnSp;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_GET_DIV_REPORT_FOR_WEB <br>
	 * <b>Amac: </b>Webde kullanılmak üzere, gönderilen parametrelere uyan temettü raporunu üretir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MBR_ID, ACC_NO, REGISTRY_NO, START_DATE, END_DATE <br>
	 * <b>Output:</b>
	 * <ul>
	 * CORE_DATA, i,
	 * <li>IHR_UYE_KODU</li>
	 * <li>ISIN</li>
	 * <li>EK_TANIM</li>
	 * <li>ISLEM_TARIHI</li>
	 * <li>NET_ORAN</li>
	 * <li>BRUT_ORAN</li>
	 * <li>AK_UYE_KODU</li>
	 * <li>HESAP_NO</li>
	 * <li>BRUT_TEMETTU</li>
	 * <li>NET_TEMETTU</li>
	 * <li>ALT_HESAP</li>
	 * </ul>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_GET_DIV_REPORT_FOR_WEB)
	public SP getDivReportForWeb(SP spIn) throws KSPException {

		String[] parameterArray = new String[8];
		// Gönderilmesi gereken Parametreler
		parameterArray[0] = spIn.existsKey("MBR_ID") ? spIn.getAsString("MBR_ID") : "";
		parameterArray[1] = spIn.existsKey("MBR_ID") ? spIn.getAsString("MBR_ID") : "";
		parameterArray[2] = spIn.existsKey("ACC_NO") ? spIn.getAsString("ACC_NO") : "";
		parameterArray[3] = spIn.existsKey("ACC_NO") ? spIn.getAsString("ACC_NO") : "";
		parameterArray[4] = spIn.existsKey("REGISTRY_NO") ? spIn.getAsString("REGISTRY_NO") : "";
		parameterArray[5] = spIn.existsKey("REGISTRY_NO") ? spIn.getAsString("REGISTRY_NO") : "";
		parameterArray[6] = spIn.existsKey("START_DATE") ? spIn.getAsString("START_DATE") : "";
		parameterArray[7] = spIn.existsKey("END_DATE") ? spIn.getAsString("END_DATE") : "";
		// End Of Gönderilmesi gereken parametreler

		String columnTitles[] = new String[11];
		columnTitles[0] = "IHR_UYE_KODU";
		columnTitles[1] = "ISIN";
		columnTitles[2] = "EK_TANIM";
		columnTitles[3] = "ISLEM_TARIHI";
		columnTitles[4] = "NET_ORAN";
		columnTitles[5] = "BRUT_ORAN";
		columnTitles[6] = "AK_UYE_KODU";
		columnTitles[7] = "HESAP_NO";
		columnTitles[8] = "BRUT_TEMETTU";
		columnTitles[9] = "NET_TEMETTU";
		columnTitles[10] = "ALT_HESAP";

		String sqlStr = "SELECT " +
				"MIHR.MBR_ID AS IHR_UYE_KODU,  " +
				"ISINS.ISIN AS ISIN,  " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"to_char(SEC_RIGHT_USERS.CREATION_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, " +
				"SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO AS NET_ORAN, " +
				"SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO AS BRUT_ORAN, " +
				"MAK.MBR_ID AK_UYE_KODU, " +
				"ACCS_IN_MBRS.MBR_ACC_NO AS HESAP_NO, " +
				"DECODE(SEC_RIGHT_USERS.RU_TYPE, '15', SEC_RIGHT_USERS.AMOUNT) AS BRUT_TEMETTU, " +
				"DECODE(SEC_RIGHT_USERS.RU_TYPE, '16', SEC_RIGHT_USERS.AMOUNT) AS NET_TEMETTU, " +
				"SUB_ACCOUNTS.SUB_ACC_CODE AS ALT_HESAP " +
				"FROM " +
				"SEC_RU_INFO_DIVIDENT, " +
				"SEC_RU_INFOS, " +
				"SEC_RIGHT_USERS, " +
				"MEMBERS MIHR, " +
				"ISINS, " +
				"ISINS_MICS, " +
				"SEC_ADDITIONAL_DEFS, " +
				"MEMBERS MAK, " +
				"ACCS_IN_MBRS, " +
				"SUB_ACCOUNTS, " +
				"INVESTORS, " +
				"ACCOUNT_IDENTITIES " +
				"WHERE " +
				"SEC_RU_INFO_DIVIDENT.RECORD_STATUS = 'A' " +
				"AND	SEC_RU_INFOS.RECORD_STATUS = 'A' " +
				"AND	SEC_RIGHT_USERS.RECORD_STATUS = 'A' " +
				"AND	MIHR.RECORD_STATUS = 'A' " +
				"AND	ISINS.RECORD_STATUS = 'A' " +
				"AND	ISINS_MICS.RECORD_STATUS = 'A' " +
				"AND	SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' " +
				"AND	MAK.RECORD_STATUS = 'A' " +
				"AND	ACCS_IN_MBRS.RECORD_STATUS = 'A' " +
				"AND	SUB_ACCOUNTS.RECORD_STATUS = 'A' " +
				"AND	ACCOUNT_IDENTITIES.RECORD_STATUS = 'A' " +
				"AND	INVESTORS.RECORD_STATUS = 'A' " +
				"AND	ACCOUNT_IDENTITIES.CSD_ACC_ID_OID = ACCS_IN_MBRS.CSD_ACC_ID_OID " +
				"AND	INVESTORS.OBJID = ACCOUNT_IDENTITIES.REGISTRY_NO_OID " +
				"AND	SEC_RU_INFOS.OBJID = SEC_RU_INFO_DIVIDENT.RU_INFOS_OID " +
				"AND	SUB_ACCOUNTS.OBJID = SEC_RIGHT_USERS.SUB_ACC_CODE_OID " +
				"AND	SEC_RU_INFO_DIVIDENT.RU_INFOS_OID = SEC_RIGHT_USERS.RU_INFOS_OID " +
				"AND	MIHR.OBJID = SEC_RU_INFOS.MBR_ID_OID " +
				"AND	ISINS_MICS.OBJID = SEC_RU_INFOS.ISIN_MIC_OID  " +
				"AND	ISINS.OBJID = ISINS_MICS.ISIN_OID " +
				"AND	SEC_ADDITIONAL_DEFS.OBJID = SEC_RIGHT_USERS.ADD_DEF_CODE_OID " +
				"AND	ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RIGHT_USERS.ACC_ID_OID " +
				"AND	MAK.OBJID = ACCS_IN_MBRS.MBR_ID_OID " +
				"AND	SEC_RIGHT_USERS.RU_TYPE IN ('3','13','14','15','16','17', '03') " +
				"AND	(((MAK.MBR_ID = ? OR ? IS NULL) " +
				"AND	(ACCS_IN_MBRS.MBR_ACC_NO = ? OR ? IS NULL)) " +
				"AND	(INVESTORS.REGISTRY_NO = ? OR ? IS NULL)) " +
				"AND	TO_CHAR(SEC_RIGHT_USERS.CREATION_DATE,'YYYYMMDD') BETWEEN NVL(?,'00010101') AND NVL(?,'99991231') " +
				"ORDER BY SEC_RIGHT_USERS.CREATION_DATE, ACCS_IN_MBRS.MBR_ACC_NO, ISINS.ISIN";

		SP outBag = new SP();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);
			pstmt = assignStatementValues(pstmt, parameterArray);
			rs = pstmt.executeQuery();

			int rowIndex = 0;
			while (rs.next()) {
				for (int i = 0; i < columnTitles.length; i++)
					outBag.put("CORE_DATA", rowIndex, columnTitles[i], rs.getString(i + 1));

				rowIndex++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_GET_WP_REPORT_FOR_WEB <br>
	 * <b>Amac: </b>Webde kullanılmak üzere, gönderilen parametrelere uyan bedelli kullanım raporunu üretir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MBR_ID, ACC_NO, REGISTRY_NO, START_DATE, END_DATE <br>
	 * <b>Output:</b>
	 * <ul>
	 * CORE_DATA, i,
	 * <li>ISIN</li>
	 * <li>EK_TANIM</li>
	 * <li>ISLEM_TARIHI</li>
	 * <li>BEDELLI_ORANI</li>
	 * <li>KULLANIM_BEDELI</li>
	 * <li>UYE_KODU</li>
	 * <li>HESAP_NO</li>
	 * <li>ALT_HESAP_NO</li>
	 * <li>KULLANILAN_BAKIYE</li>
	 * <li>VERILEN_BAKIYE</li>
	 * <li>VERILEN_ISIN</li>
	 * <li>YATIRILAN_TL_TUTARI</li>
	 * </ul>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_GET_WP_REPORT_FOR_WEB)
	public SP getWpReportForWeb(SP spIn) throws KSPException {

		String[] parameterArray = new String[8];
		// Gönderilmesi gereken Parametreler
		parameterArray[0] = spIn.existsKey("MBR_ID") ? spIn.getAsString("MBR_ID") : "";
		parameterArray[1] = spIn.existsKey("MBR_ID") ? spIn.getAsString("MBR_ID") : "";
		parameterArray[2] = spIn.existsKey("ACC_NO") ? spIn.getAsString("ACC_NO") : "";
		parameterArray[3] = spIn.existsKey("ACC_NO") ? spIn.getAsString("ACC_NO") : "";
		parameterArray[4] = spIn.existsKey("REGISTRY_NO") ? spIn.getAsString("REGISTRY_NO") : "";
		parameterArray[5] = spIn.existsKey("REGISTRY_NO") ? spIn.getAsString("REGISTRY_NO") : "";
		parameterArray[6] = spIn.existsKey("START_DATE") ? spIn.getAsString("START_DATE") : "";
		parameterArray[7] = spIn.existsKey("END_DATE") ? spIn.getAsString("END_DATE") : "";
		// End Of Gönderilmesi gereken parametreler

		String columnTitles[] = new String[12];
		columnTitles[0] = "ISIN";
		columnTitles[1] = "EK_TANIM";
		columnTitles[2] = "ISLEM_TARIHI";
		columnTitles[3] = "BEDELLI_ORANI";
		columnTitles[4] = "KULLANIM_BEDELI";
		columnTitles[5] = "UYE_KODU";
		columnTitles[6] = "HESAP_NO";
		columnTitles[7] = "ALT_HESAP_NO";
		columnTitles[8] = "KULLANILAN_BAKIYE";
		columnTitles[9] = "VERILEN_BAKIYE";
		columnTitles[10] = "VERILEN_ISIN";
		columnTitles[11] = "YATIRILAN_TL_TUTARI";

		String sqlStr = "SELECT " +
				"ISIHR.ISIN AS ISIN, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"TO_CHAR(INSTRUCTIONS.INST_DATE, 'DD.MM.YYYY') AS ISLEM_TARIHI, " +
				"SEC_RU_INFO_WP.RU_RATIO AS BEDELLI_ORANI, " +
				"SEC_RU_INFO_WP.RU_PRICE AS KULLANIM_BEDELI, " +
				"MEMBERS.MBR_ID AS UYE_KODU, " +
				"ACCS_IN_MBRS.MBR_ACC_NO AS HESAP_NO, " +
				"SUB_ACCOUNTS.SUB_ACC_CODE AS ALT_HESAP_NO, " +
				"SEC_RU_WP_INVS.AMOUNT AS KULLANILAN_BAKIYE, " +
				"SEC_RU_WP_INVS.AMOUNT * (SEC_RU_INFO_WP.RU_RATIO/100) AS VERILEN_BAKIYE, " +
				"IS_GIVEN.ISIN AS VERILEN_ISIN, " +
				"SEC_RU_INFO_WP.RU_PRICE * SEC_RU_WP_INVS.AMOUNT * (SEC_RU_INFO_WP.RU_RATIO/100) AS YATIRILAN_TL_TUTARI " +
				"FROM " +
				"SEC_RU_INFOS JOIN " +
				"(ISINS ISIHR JOIN ISINS_MICS IMIHR ON ISIHR.OBJID = IMIHR.ISIN_OID) ON SEC_RU_INFOS.ISIN_MIC_OID = IMIHR.OBJID " +
				"JOIN (SEC_RU_INFO_WP " +
				"JOIN (ISINS ISRUCHAN JOIN ISINS_MICS IMRUCHAN ON ISRUCHAN.OBJID = IMRUCHAN.ISIN_OID) " +
				"ON SEC_RU_INFO_WP.RU_RUCHAN_ISIN_MIC_OID = IMRUCHAN.OBJID) ON SEC_RU_INFO_WP.RU_INFOS_OID = SEC_RU_INFOS.OBJID JOIN SEC_RU_WP_INVS ON SEC_RU_WP_INVS.RU_INFOS_OID = SEC_RU_INFOS.OBJID "
				+
				"JOIN ISINS_MICS IM_GIVEN ON IM_GIVEN.OBJID = SEC_RU_INFO_WP.RU_ISIN_MIC_OID JOIN ISINS IS_GIVEN ON IS_GIVEN.OBJID = IM_GIVEN.ISIN_OID, "
				+
				"SEC_ADDITIONAL_DEFS, ACCS_IN_MBRS JOIN MEMBERS ON ACCS_IN_MBRS.MBR_ID_OID = MEMBERS.OBJID, SUB_ACCOUNTS, INSTRUCTIONS, " +
				"INVESTORS, " +
				"ACCOUNT_IDENTITIES " +
				"WHERE " +
				"INSTRUCTIONS.RECORD_STATUS = 'A' " +
				"AND SEC_RU_INFO_WP.RECORD_STATUS = 'A' " +
				"AND (SEC_RU_WP_INVS.RECORD_STATUS = 'A' OR SEC_RU_WP_INVS.RECORD_STATUS IS NULL ) " +
				"AND SEC_RU_INFOS.RECORD_STATUS = 'A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' " +
				"AND IMIHR.RECORD_STATUS = 'A' " +
				"AND ISIHR.RECORD_STATUS = 'A' " +
				"AND IM_GIVEN.RECORD_STATUS = 'A' " +
				"AND IS_GIVEN.RECORD_STATUS = 'A' " +
				"AND MEMBERS.RECORD_STATUS = 'A' " +
				"AND IMRUCHAN.RECORD_STATUS = 'A' " +
				"AND ISRUCHAN.RECORD_STATUS = 'A' " +
				"AND ACCS_IN_MBRS.RECORD_STATUS = 'A'  " +
				"AND SUB_ACCOUNTS.RECORD_STATUS = 'A'  " +
				"AND ACCOUNT_IDENTITIES.RECORD_STATUS = 'A' " +
				"AND INVESTORS.RECORD_STATUS = 'A' " +
				"AND ACCOUNT_IDENTITIES.CSD_ACC_ID_OID = ACCS_IN_MBRS.CSD_ACC_ID_OID " +
				"AND INVESTORS.OBJID = ACCOUNT_IDENTITIES.REGISTRY_NO_OID " +
				"AND INSTRUCTIONS.OBJID = SEC_RU_WP_INVS.INST_OID  " +
				"AND (SEC_ADDITIONAL_DEFS.OBJID = SEC_RU_WP_INVS.ADD_DEF_CODE_OID) " +
				"AND (SUB_ACCOUNTS.OBJID = SEC_RU_WP_INVS.SUB_ACC_CODE_OID) " +
				"AND (ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RU_WP_INVS.ACC_ID_OID) " +
				(CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1")
						? "AND (SEC_RU_WP_INVS.OP_STAT = 'ON' OR SEC_RU_WP_INVS.OP_STAT IS NULL) "
						: "AND (SEC_RU_WP_INVS.OP_STAT in ('ON','KO') OR SEC_RU_WP_INVS.OP_STAT IS NULL) ")
				+
				"AND	(((MEMBERS.MBR_ID = ? OR ? IS NULL) " +
				"AND	(ACCS_IN_MBRS.MBR_ACC_NO = ? OR ? IS NULL)) " +
				"AND	(INVESTORS.REGISTRY_NO = ? OR ? IS NULL)) " +
				"AND TO_CHAR(SEC_RU_WP_INVS.CREATION_DATE,'YYYYMMDD') BETWEEN NVL(?,'00010101') AND NVL(?,'99991231') " +
				"ORDER BY INSTRUCTIONS.INST_DATE, ACCS_IN_MBRS.MBR_ACC_NO, IS_GIVEN.ISIN, INSTRUCTIONS.INST_TIME ";

		SP outBag = new SP();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr);
			pstmt = assignStatementValues(pstmt, parameterArray);
			rs = pstmt.executeQuery();

			int rowIndex = 0;
			while (rs.next()) {
				for (int i = 0; i < columnTitles.length; i++)
					outBag.put("CORE_DATA", rowIndex, columnTitles[i], rs.getString(i + 1));

				rowIndex++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}

		return outBag;
	}

	/*
	 * OID'si verilen hesabın Haciz kayıtlarını bulur.
	 * 
	 * @param distressOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getDistressListByOid(String distressOid) throws KSPException {
		SP spDsitress = new SP();
		spDsitress.setServiceName(MksServiceEnum.MKK_HC_FIND_HC_LIST_BY_OID);// "MKK_HC_FIND_HC_LIST_BY_OID");
		spDsitress.put("MKK_HC_LIST_OID", distressOid);
		return ServiceExecuter.execute(spDsitress);
	}

	public static String getCorrBankBranchOid(String currCodeOid) throws KSPException {
		SP corrBankBranchSp = new SP();
		corrBankBranchSp.put("CURR_CODE_OID", currCodeOid);
		corrBankBranchSp.setServiceName(MksServiceEnum.CASH_GET_CORRBANK_BRANCH);
		corrBankBranchSp = ServiceExecuter.execute(corrBankBranchSp);
		return corrBankBranchSp.getAsString("CORR_BANK_BRANCH_OID");
	}

	public static SP findPlListsFromOldBalanceDetails(String isinMicOid, String addDefCodeOid) throws KSPException {
		Session session = null;
		SP plSp = new SP();
		try {
			session = HibernateUtil.getSession();
			int index = 0;
			String sqlStr = "select obd from OldBalanceDetails as obd " +
					"where obd.isinMicOid=:isinMicOid and obd.balTarih=to_date(:yesterday,'YYYYMMDD') " +
					"and obd.plListOid is not null and obd.balance>0 ";
			if (!StringUtils.isEmpty(addDefCodeOid))
				sqlStr = sqlStr + "and obd.addDefCodeOid=:addDefCodeOid";

			Query<OldBalanceDetails> query = session.createQuery(sqlStr);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("yesterday", MKKDateTimeUtil.addDays(-1).toString());
			if (!StringUtils.isEmpty(addDefCodeOid))
				query.setParameter("addDefCodeOid", addDefCodeOid);

			OldBalanceDetails obd;
			Iterator<OldBalanceDetails> it = query.list().iterator();
			while (it.hasNext()) {
				obd = it.next();
				plSp.put("TABLE", index, "PL_LIST_OID", obd.getPlListOid());
				plSp.put("TABLE", index, "ISIN_MIC_OID", obd.getIsinMicOid());
				plSp.put("TABLE", index, "ADD_DEF_OID", obd.getAddDefCodeOid());
				plSp.put("TABLE", index, "AMOUNT", obd.getBalance());

				PlList plList = session.get(PlList.class, obd.getPlListOid());
				plSp.put("TABLE", index, "RCV_MEMBER", plList.getMemberByRcvMbrIdOid());
				plSp.put("TABLE", index, "RCV_ACCOUNT", plList.getAccountByRcvAccIdOid());
				plSp.put("TABLE", index, "RCV_SUBACCOUNT", plList.getRcvSubaccNoOid());
				plSp.put("TABLE", index, "SDR_MEMBER", plList.getMemberBySdrMbrIdOid());
				plSp.put("TABLE", index, "SDR_ACC", plList.getAccountBySdrAccIdOid());
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return plSp;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_GET_RU_INFO_FOR_IVR <br>
	 * <b>Amac: </b>WGönderilen ISIN için yapılan (eğer varsa) en son hak kullanım bilgisini döner. Gönderilen ISIN için herhangi bir hak kullanım haydı yoksa boş bir SP döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN <br>
	 * <b>Output:</b>RU_MBR_ID, RU_ISIN, RU_MIC, RU_ADD_DEF, RU_DATE, TRANSACTION_DATE, MAHSUP, BEDELLI_INC_AMOUNT, BEDELLI_LAST_DATE, BEDELLI_ISIN, BEDELLI_COUPON_NO, ISLEM_TURU, REF_NO,
	 * BEDELLI_RUCHAN_ISIN, BEDELLI_RATIO, BEDELLI_LAST_TIME, BEDELLI_PRICE, BEDELLI_BANK_CODE, BEDELLI_BANK_NAME, BEDELLI_BANK_BRANCH, BEDELLI_BANK_BRANCH_NAME, BEDELLI_BANK_ACC_NO
	 * BEDELSIZ_COUPON_NO, BEDELSIZ_INC_AMOUNT, BEDELSIZ_ISIN, BEDELSIZ_RATIO, BEDELSIZ_OTHER_RATIO, BEDELSIZ_TEMETTU_RATIO CAP_DEC_AMOUNT, CAP_DEC_RATIO DIVIDENT_RATIO, DIVIDENT_BRUT_RATIO,
	 * TEMETTU_COUPON_NO
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_GET_RU_INFO_FOR_IVR)
	public SP getRuInfoForIVR(SP spIn) throws KSPException {
		Iterator bedelliIter = null;
		Iterator bedelsizIter = null;
		Iterator azaltimIter = null;
		Iterator temettuIter = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String isin = spIn.getAsString("ISIN");

			Query<?> query = session.createQuery("select ruinfo from RightUsingInfo ruinfo, IsinsMic im " +
					"where ruinfo.isinMicOid = im.objid " +
					"and im.isin.isin = :isin order by ruinfo.transDate desc");
			query.setParameter("isin", isin);
			List refNoList = query.list();
			if (refNoList.size() == 0)
				return new SP();

			RightUsingInfo ruInfo = (RightUsingInfo) refNoList.get(0);

			SP returnSp = new SP();

			String memberId = null;
			SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (memberIdSP.existsKey("MBR_ID"))
				memberId = memberIdSP.getAsString("MBR_ID");

			returnSp.put("RU_MBR_ID", memberId);
			SP tmpSp = getIsinMicFromOid(ruInfo.getIsinMicOid());
			returnSp.put("RU_ISIN", tmpSp.getAsString("ISIN"));
			returnSp.put("RU_MIC", tmpSp.getAsString("MIC"));
			returnSp.put("RU_ADD_DEF", getAddDefCode(ruInfo.getAddDefOid()));
			returnSp.put("FROM_SEC_ADD_DESC", getAddDefDesc(ruInfo.getAddDefOid()));
			returnSp.put("RU_DATE", ruInfo.getCapIncDate());
			returnSp.put("TRANSACTION_DATE", ruInfo.getTransDate());

			returnSp.put("MAHSUP", ruInfo.getMahsup());
			returnSp.put("MAHSUP_DESC", StringUtils.equals(ruInfo.getMahsup(), KSPConstants.EVET) ? "Y" : "N");// "EVET"
																												// :
																												// "HAYIR");//EVET
																												// HAYIR
																												// olarak
																												// gönderilmemesi
																												// gerektiği
																												// ile
																												// ilgili
																												// Issue
																												// TTP-756

			String islemTuru = "";

			query = session.createQuery("select ruwp from RuInfoWithPrice ruwp where ruwp.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			bedelliIter = query.iterate();

			query = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			bedelsizIter = query.iterate();

			query = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			azaltimIter = query.iterate();

			query = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			temettuIter = query.iterate();

			if (bedelliIter.hasNext()) {
				RuInfoWithPrice ruwp = (RuInfoWithPrice) bedelliIter.next();
				islemTuru = islemTuru.concat("BEDELLİ").concat(",");
				returnSp.put("BEDELLI_INC_AMOUNT", ruwp.getIncAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				returnSp.put("BEDELLI_LAST_DATE", ruwp.getRuLastDate());
				tmpSp = new SP();
				tmpSp = getIsinMicFromOid(ruwp.getRuIsinMicOid());
				if (tmpSp.existsKey("ISIN"))
					returnSp.put("BEDELLI_ISIN", tmpSp.getAsString("ISIN"));
				returnSp.put("BEDELLI_COUPON_NO", ruwp.getCouponNo());

				tmpSp = new SP();
				tmpSp = getIsinMicFromOid(ruwp.getRuRuchanIsinMicOid());
				if (tmpSp.existsKey("ISIN"))
					returnSp.put("BEDELLI_RUCHAN_ISIN", tmpSp.getAsString("ISIN"));
				returnSp.put("BEDELLI_RATIO", ruwp.getRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				returnSp.put("BEDELLI_LAST_TIME", ruwp.getRuLastTime());
				returnSp.put("BEDELLI_PRICE", ruwp.getRuPrice().setScale(RightUsingConstants.decimalPointsForCash, BigDecimal.ROUND_DOWN));
				if (ruwp.getBankCodeOid() != null) {
					returnSp.put("BEDELLI_BANK_CODE", call_GET_BANK("", ruwp.getBankCodeOid()).getAsString("BANK_CODE"));
					returnSp.put("BEDELLI_BANK_NAME", call_GET_BANK("", ruwp.getBankCodeOid()).getAsString("BANK_NAME"));
				}
				else {
					returnSp.put("BEDELLI_BANK_CODE", "0");
					returnSp.put("BEDELLI_BANK_NAME", "0");
				}

				if (ruwp.getBankBranchOid() != null) {
					returnSp.put("BEDELLI_BANK_BRANCH", getBranch(ruwp.getBankBranchOid()).getAsString("BANK_BRANCH_CODE"));
					returnSp.put("BEDELLI_BANK_BRANCH_NAME", getBranch(ruwp.getBankBranchOid()).getAsString("BANK_BRANCH_NAME"));
				}
				else {
					returnSp.put("BEDELLI_BANK_BRANCH", "0");
					returnSp.put("BEDELLI_BANK_BRANCH_NAME", "0");
				}
				returnSp.put("BEDELLI_BANK_ACC_NO", ruwp.getBankAccNo() == null || ruwp.getBankAccNo().equals("") ? "0" : ruwp.getBankAccNo());
			}

			if (bedelsizIter.hasNext()) {
				RuInfoWOPrice ruwop = (RuInfoWOPrice) bedelsizIter.next();

				tmpSp = new SP();
				tmpSp = getIsinMicFromOid(ruwop.getRuIsinMicOid());

				islemTuru = islemTuru.concat("BEDELSİZ").concat(",");
				returnSp.put("BEDELSIZ_COUPON_NO", ruwop.getCouponNo());
				returnSp.put("BEDELSIZ_INC_AMOUNT", ruwop.getIncAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				returnSp.put("BEDELSIZ_ISIN", tmpSp.getAsString("ISIN"));
				returnSp.put("BEDELSIZ_RATIO", ruwop.getRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				returnSp.put("BEDELSIZ_TEMETTU_RATIO", ruwop.getTemettuRuRatio() != null
						? ruwop.getTemettuRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN) : new BigDecimal(0));
				returnSp.put("BEDELSIZ_OTHER_RATIO", ruwop.getOtherRuRatio() != null
						? ruwop.getOtherRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN) : new BigDecimal(0));
			}

			if (azaltimIter.hasNext()) {
				RuInfoCapDecrease rucd = (RuInfoCapDecrease) azaltimIter.next();
				islemTuru = islemTuru.concat("SERMAYE AZALTIM").concat(",");
				returnSp.put("CAP_DEC_AMOUNT", rucd.getCapDecAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				returnSp.put("CAP_DEC_RATIO", rucd.getCapDecRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
			}

			if (temettuIter.hasNext()) {
				RuInfoDivident rudiv = (RuInfoDivident) temettuIter.next();
				islemTuru = islemTuru.concat("TEMETTÜ").concat(",");
				returnSp.put("DIVIDENT_RATIO", rudiv.getDividentRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				returnSp.put("DIVIDENT_BRUT_RATIO",
						rudiv.getDividentBrutRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				returnSp.put("TEMETTU_COUPON_NO", rudiv.getCouponNo());
			}

			if (islemTuru.length() > 0)
				islemTuru = islemTuru.substring(0, islemTuru.lastIndexOf(","));// islem
																				// turu
																				// degiskenine
																				// yapilan
																				// atamalarda
																				// her
																				// defasinda
																				// sonuna
																				// ','
																				// konuyor.
																				// en
																				// sonda
																				// fazladan
																				// bir
																				// ','
																				// olacak.
																				// onu
																				// silme
																				// islemi
																				// yapildi

			returnSp.put("ISLEM_TURU", islemTuru);
			returnSp.put("REF_NO", ruInfo.getRefNo());

			return returnSp;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(bedelliIter);
			HibernateUtil.closeIterator(bedelsizIter);
			HibernateUtil.closeIterator(azaltimIter);
			HibernateUtil.closeIterator(temettuIter);

		}
		return null;
	}

	public static void default_validator(SP inSp) throws KSPException {
	}

	public static String getCorrBankDivAccNo(String bankBranchOid, String currCodeOid) throws KSPException {
		SP sp = new SP();

		// Şube OID'si null ise default değeri gönder
		if (bankBranchOid == null)
			throw new KSPException(TM441_errorCode);// return HKConstants.corrBankDivAccNo;

		sp.put("CORRBANK_BRANCH_OID", bankBranchOid);
		sp.put("CORRBANK_ACC_TYPE_CODE", KSPConstants.TEMETTU_HESABI);
		sp.put("CURR_CODE_OID", currCodeOid);
		sp.setServiceName(MksServiceEnum.CASH_GET_CORRBANK_ACCOUNT);
		sp = ServiceExecuter.execute(sp);
		if (sp.existsKey("CORR_BANK_ACCOUNT_NO"))
			return sp.getAsString("CORR_BANK_ACCOUNT_NO");
		else
			return null;
	}

	public static String getCorrBankDistAccNo(String bankBranchOid, String currCodeOid) throws KSPException {
		SP sp = new SP();

		if (bankBranchOid == null)
			throw new KSPException(TM441_errorCode);
		String accType = CacheUtil.getGeneralParamByKeyCode("HACIZLI_TEMETTU_HESAP_TIPI", "").getKeyValue();
		if (null == accType) {
			throw new KSPException(HK181_errorCode, "Genel parametrelerde HACIZLI_TEMETTU_HESAP_TIPI bulunamadı!");
		}
		sp.put("CORRBANK_BRANCH_OID", bankBranchOid);
		sp.put("CORRBANK_ACC_TYPE_CODE", accType);
		sp.put("CURR_CODE_OID", currCodeOid);
		sp.setServiceName(MksServiceEnum.CASH_GET_CORRBANK_ACCOUNT);
		sp = ServiceExecuter.execute(sp);
		if (sp.existsKey("CORR_BANK_ACCOUNT_NO"))
			return sp.getAsString("CORR_BANK_ACCOUNT_NO");
		else
			return null;
	}

	public static String getCorrBankWPAccNo(String bankBranchOid) throws KSPException {
		SP sp = new SP();

		// Şube OID'si null ise default değeri gönder
		if (bankBranchOid == null)
			throw new KSPException(TM441_errorCode);// return HKConstants.corrBankWPAccNo;

		sp.put("CORRBANK_BRANCH_OID", bankBranchOid);
		sp.put("CORRBANK_ACC_TYPE_CODE", KSPConstants.BEDELLI_HESABI);
		sp.setServiceName(MksServiceEnum.CASH_GET_CORRBANK_ACCOUNT);
		sp = ServiceExecuter.execute(sp);
		if (sp.existsKey("CORR_BANK_ACCOUNT_NO"))
			return sp.getAsString("CORR_BANK_ACCOUNT_NO");

		// Eğer muhabir banka hesap numarası gelmezse default değerini alsın.
		// işlemlerine devam etsin.
		return "4084-13-1";
	}

	public static void accessControlUpdateMessageOrderCount(String messageOid, int orderCount) throws KSPException {
		SP updateSp = new SP();
		updateSp.put("MESSAGE_OID", messageOid);
		updateSp.put("ORDER_COUNT", orderCount);
		updateSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
		ServiceExecuter.execute(updateSp);

		return;
	}

	public static boolean matchesAmountFormat(String amount) throws KSPException {
		Pattern p = Pattern.compile("[0-9]*\\.*[0-9]*");
		Matcher m = p.matcher(amount);
		if (!m.matches())
			return false;

		int indexOfPoint = amount.indexOf(".");
		if (indexOfPoint <= 0) {
			if (amount.length() > RightUsingConstants.maxAmountLengthBeforePoint)
				throw new KSPException(ErrorConstants.X006_errorCode, "Miktar max uzunluktan fazla");
		}
		else {
			if (indexOfPoint > RightUsingConstants.maxAmountLengthBeforePoint)
				throw new KSPException(ErrorConstants.X006_errorCode, "Miktar max uzunluktan fazla");

			if (amount.substring(indexOfPoint + 1).length() > RightUsingConstants.maxAmountLengthAfterPoint)
				throw new KSPException(ErrorConstants.X006_errorCode, "Miktar max uzunluktan fazla");
		}

		return true;
	}

	/**
	 * mesaj tipi ve fonksiyonu ile msgFunctionOid bilgisine ulaşmak için kullanılıyor.
	 * 
	 * @param msgTypeCode
	 * @param msgFunction
	 * @return MSG_FUNC_OID, MSG_FUNC_CODE, MSG_TYPE_OID, MSG_DESC, MSG_TYPE
	 * @throws KSPException
	 */
	public static String getMsgFunctionOid(String msgTypeCode, String msgFunction) throws KSPException {

		SP messageSp = new SP();
		messageSp.put("MSG_TYPE_CODE", msgTypeCode);
		messageSp.put("MSG_FUNC_CODE", msgFunction);
		messageSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP returnSp = ServiceExecuter.execute(messageSp);
		if (returnSp.existsKey("MSG_FUNC_OID"))
			return returnSp.getAsString("MSG_FUNC_OID");

		return null;
	}

	/*
	 * Gönderilen bilgilerin Rehin Teminat Listesinde olup olmadığını kontrol eder. eğer varsa plListOid yoksa "" döner.
	 * 
	 * @param accOid
	 * 
	 * @param isinMicOid
	 * 
	 * @param rcvSubAccOid
	 * 
	 * @param sdrMbrOid
	 * 
	 * @param sdrAccOid
	 * 
	 * @param contractNo
	 * 
	 * @param addDefCodeOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static String findPlListOidByDetails(String accOid,
			String rcvSubAccOid,
			String sdrMbrOid,
			String sdrAccOid,
			String contractNo,
			String plReason,
			String alacakliAccOid) throws KSPException {
		SP spSendParams = new SP();
		SP spGetParams;

		spSendParams.put("CONTRACT_NO", contractNo);
		spSendParams.put("PL_REASON", plReason);
		spSendParams.put("RCV_SUBACC_OID", rcvSubAccOid);
		spSendParams.put("SDR_MBR_ID_OID", sdrMbrOid);

		String rcvMbrIdOid = null;
		SP rcvMbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", "", accOid);
		if (rcvMbrIdOidSP.existsKey("MBR_OID"))
			rcvMbrIdOid = rcvMbrIdOidSP.getAsString("MBR_OID");
		spSendParams.put("RCV_MBR_ID_OID", rcvMbrIdOid);

		spSendParams.put("SDR_ACC_ID_OID", sdrAccOid);
		spSendParams.put("RCV_ACC_ID_OID", accOid);// Saklama Hesap
		spSendParams.put("PL_RCV_ACC_ID_OID", alacakliAccOid);// Alacaklı Hesap
		spSendParams.setServiceName(MksServiceEnum.MKK_RT_FIND_PL_LIST_OID);// "MKK_RT_FIND_PL_LIST_OID");

		spGetParams = ServiceExecuter.execute(spSendParams);

		if (spGetParams.existsKey("PL_LIST_OID")) {
			return spGetParams.getAsString("PL_LIST_OID");
		}

		return null;
	}

	/*
	 * Isin ve Mic alıp IsinMicOid döner.
	 * 
	 * @param isin
	 * 
	 * @param mic
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	/**
	 * @return ISIN_MIC_OID, ISIN, MIC, SEC_STAT, SEC_BAN_STAT, ISIN_OID, MIC_OID, XMARKET, GROUP_CODE, IVR_CODE
	 */
	public static SP getDefinedIsinMic(String isin, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);// "SECURITIES_GET_DEFINED_ISIN_MIC");
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 *
	 * @param balance
	 * @param ruRatio
	 * @param ruPrice
	 * @return [0]=balance, [1]=kiymetAdedi, [2]=yatirilmasiGerekenTl
	 * @throws KSPException
	 */
	public static BigDecimal[] calculateAmounts(BigDecimal balance, BigDecimal ruRatio, BigDecimal ruPrice) throws KSPException {

		BigDecimal kiymetAdedi = balance.multiply(ruRatio.divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN));
		kiymetAdedi = kiymetAdedi.setScale(3, BigDecimal.ROUND_DOWN);
		BigDecimal yatirilmasiGerekenTl = kiymetAdedi.multiply(ruPrice);
		yatirilmasiGerekenTl = yatirilmasiGerekenTl.setScale(2, BigDecimal.ROUND_UP);
		BigDecimal[] returnArray = { balance, kiymetAdedi, yatirilmasiGerekenTl };
		return returnArray;
	}

	public static BigDecimal generateReferenceNo(String seq) throws KSPException {
		try {
			// Take Talimat Id'si
			return new BigDecimal(HibernateUtil.sequenceGenerator(seq));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	public static String getCapIncAddDefOidForBearer(String addDefCode, String kiymetNevi) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_UPDATE_SEC_ADD_DEF_BY_NH);
		spIn.put("ADD_DEF_CODE", addDefCode);
		spIn.put("KIYMET_NEVI", kiymetNevi);
		return ServiceExecuter.execute(spIn).getAsString("ADD_DEF_CODE_OID");

	}

	public static SP getUniquePlBalance(String plListOid, String ruchanIsinMicOid, String addDefOid) throws KSPException {

		SP spOut = new SP();
		spOut.put("PL_LIST_OID", plListOid);
		spOut.put("ISIN_MIC_OID", ruchanIsinMicOid);
		spOut.put("ADD_DEF_CODE_OID", addDefOid);
		spOut.setServiceName(MksServiceEnum.MKK_GET_UNIQUE_PLBALANCE);
		return ServiceExecuter.execute(spOut);
	}

	/*
	 * SERVICE_HK_IS_GROSSDIVIDEND_EXISTS
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_IS_GROSSDIVIDEND_EXISTS)
	public SP isDividendExists(SP spIn) throws KSPException {

		String accIdOid = spIn.getAsString("CSD_ACC_ID_OID");
		Session session = null;
		SP spOut = new SP();
		Iterator iter = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select dividend from GrossDividend dividend where dividend.opStat=:opStat and dividend.accIdOid=:accIdOid");
			query.setReadOnly(true);
			query.setParameter("opStat", RightUsingConstants.ONAY);
			query.setParameter("accIdOid", accIdOid);
			iter = query.iterate();
			if (iter.hasNext())
				return spOut.put("EXISTS", true);

			return spOut.put("EXISTS", false);

		}

		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return null;
	}

	public static void controlRightUsingEntry(SP spIn, String purpose) throws KSPException {
		MKKDateTime today = new MKKDateTime(true);
		MKKDateTime now = new MKKDateTime(false);
		String kayitTarihi = spIn.getAsString("RU_DATE");
		String islemTarihi = spIn.getAsString("TRANSACTION_DATE");
		String sender = spIn.getAsString("SENDER");
		String senderType = RightUsingUtil.getDefinedUser(sender).getAsString("USER_TYPE");
		boolean bedelli = spIn.get("IS_BEDELLI").toBoolean();
		boolean bedelsiz = spIn.get("IS_BEDELSIZ").toBoolean();
		boolean temettu = spIn.get("IS_TEMETTU").toBoolean();
		boolean sermayeAzaltim = spIn.get("IS_SERMAYE_AZALTIM").toBoolean();
		boolean ortakliktanCikarma = spIn.get("IS_ORTAKLIKTAN_CIKARMA").toBoolean();
		String msgFunction = spIn.getAsString("PURPOSE");
		String ruMic = spIn.getAsString("RU_MIC");
		String ruMbrId = spIn.getAsString("RU_MBR_ID");
		String ruIsin = spIn.getAsString("RU_ISIN");
		String addDefCode = spIn.getAsString("RU_ADD_DEF");
		String bedelliRuchanIsin = spIn.getAsString("BEDELLI_RUCHAN_ISIN");
		String bedelliIsin = spIn.getAsString("BEDELLI_ISIN");
		String bedelsizIsin = spIn.getAsString("BEDELSIZ_ISIN");
		String bedelliCouponNo = bedelli ? spIn.getAsString("BEDELLI_COUPON_NO") : "";
		String bedelsizCouponNo = bedelsiz ? spIn.getAsString("BEDELSIZ_COUPON_NO") : "";
		String temettuCouponNo = temettu ? spIn.getAsString("TEMETTU_COUPON_NO") : "";
		boolean mahsup = spIn.get("MAHSUP_YES").toBoolean();

		/**
		 * Hak Kullandirim Kayıt Tarihi < İşlem Tarihi olmalidir.
		 */
		if (!ortakliktanCikarma && islemTarihi.compareTo(kayitTarihi) < 1)
			throw new KSPException(T056_errorCode, "Hak Kullandırım Kayıt tarihi < İşlem tarihi olmalıdır");

		if (bedelli) {
			String bedelliSonKullanimTarihi = spIn.getAsString("BEDELLI_LAST_DATE");
			String bedelliSonKullanimSaati = spIn.getAsString("BEDELLI_LAST_TIME");
			/**
			 * Bedelli Son Kullanım Tarihi >= Güncel Sistem Tarihi olmalidir.
			 */
			if (bedelliSonKullanimTarihi.compareTo(today.toString()) < 0) {
				throw new KSPException(T058_errorCode, "Bedelli son kullanım tarihi, güncel tarihe eşit ya da güncel tarihten sonra olmalıdır");
			}

			/**
			 * Bedelli hak son kullanim tarihi guncel sistem tarihine esitse, bedelli hak son kullanim saati > guncel sistem tarihi olmalidir.
			 */

			if (bedelliSonKullanimTarihi.compareTo(today.toString()) == 0) {

				if (bedelliSonKullanimSaati.compareTo(now.toString()) < 1)
					throw new KSPException(T064_errorCode,
							"Bedelli son kullanım tarihi, güncel tarihe eşit ise son kullanım saati mevcut saatten sonra olmalıdır");
			}
			/**
			 * Bedelli hak son kullanım tarihi >= Hak Kullanım İşlem tarihi olmalıdır.
			 */

			if (bedelliSonKullanimTarihi.compareTo(islemTarihi) < 0) {
				throw new KSPException(T104_errorCode, "Bedelli son kullanım tarihi, güncel tarihe eşit ya da güncel tarihten sonra olmalıdır");
			}
		}
		/**
		 * İhraçci üye kontrolü yapılır.
		 */
		SP spSendParams = new SP();
		spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
		spSendParams.put("MSG_FUNCTION", msgFunction);
		spSendParams.put("MIC_CODE", ruMic);
		spSendParams.put("MEMBER_ID", ruMbrId);
		spSendParams.put("USER_TYPE", senderType);
		spSendParams.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
		spSendParams.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		ServiceExecuter.execute(spSendParams);

		/**
		 * Hak Kullandirim Kıymet Kontrolu yapılır
		 */
		spSendParams.put("MIC", ruMic);
		spSendParams.put("ISIN", ruIsin);
		spSendParams.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		ServiceExecuter.execute(spSendParams).getAsString("ISIN_MIC_OID");

		/**
		 * Hak Kullandirim Ek Tanim gonderilmisse ek tanim kontrolu yapilir.
		 */

		if (!addDefCode.equals("")) {
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			spSendParams.put("MSG_TYPE", KSPConstants.HAK_KULLANIM);
			spSendParams.put("MSG_FUNCTION", msgFunction);
			spSendParams.put("USER_TYPE", senderType);
			spSendParams.put("SENDER_RECEIVER", KSPConstants.SENDER);
			spSendParams.put("MBR_TYPE", RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", ""));
			spSendParams.put("ADD_DEF_CODE", addDefCode);
			ServiceExecuter.execute(spSendParams);
		}

		/**
		 * Üye Kıymet ilişkisi kontrolü yapılır.
		 */
		spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		{
			SP spIsin = ServiceExecuter.execute(spSendParams);
			String rumbrIdOid = null;
			SP rumbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
			if (rumbrIdOidSP.existsKey("MBR_OID"))
				rumbrIdOid = rumbrIdOidSP.getAsString("MBR_OID");
			
			if (!spIsin.getAsString("MBR_ID_OID").equals(rumbrIdOid)) {
				throw new KSPException(H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			}
		}

		/**
		 * Bedelli hak kullanim kontrolleri yapilir.
		 */
		if (bedelli) {

			/**
			 * Bedelli Hak Kullanim Ruchan ISIN kodu kontrolu yapilir.
			 */
			spSendParams.put("MIC", ruMic);
			spSendParams.put("ISIN", bedelliRuchanIsin);
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			ServiceExecuter.execute(spSendParams);

			/**
			 * Bedelli Hak Kullandirim sonucunda verilecek kiymet kontrolu yapilir.
			 */
			spSendParams.put("MIC", ruMic);
			spSendParams.put("ISIN", bedelliIsin);
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			ServiceExecuter.execute(spSendParams);

			/**
			 * Bedelli hak kullandirim sonucunda verilecek kiymet ile ihracci uye kontrolu yapilir.
			 */
			spSendParams.put("ISIN", bedelliIsin);
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);// "SECURITIES_GET_ISIN");
			{
				SP spIsin = ServiceExecuter.execute(spSendParams);

				String rumbrIdOid = null;
				SP rumbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
				if (rumbrIdOidSP.existsKey("MBR_OID"))
					rumbrIdOid = rumbrIdOidSP.getAsString("MBR_OID");
				if (!spIsin.getAsString("MBR_ID_OID").equals(rumbrIdOid)) {
					throw new KSPException(H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
				}
			}

			/**
			 * Bedelli Hak kullandirim Ruchan kiymeti + ihracci uye ile kiymet iliski kontrolu yapilir.
			 */
			spSendParams.put("ISIN", bedelliRuchanIsin);
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			{
				SP spOut = ServiceExecuter.execute(spSendParams);
				String mbrIdOID =  null;
				SP mbrIdOIDSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
				if (mbrIdOIDSP.existsKey("MBR_OID"))
					mbrIdOID = mbrIdOIDSP.getAsString("MBR_OID");

				if (!spOut.getAsString("MBR_ID_OID").equals(mbrIdOID)) {
					throw new KSPException(H022_errorCode, "Rüçhan ISIN kodu ihraçcı üye koduna ait olmalıdır");
				}
			}

			/**
			 * Bedelli Hak kullanim Ruchan kiymetinin Takas Grup kodu = `R:RUCHAN` olmalidir.
			 */
			spSendParams.put("ISIN", bedelliRuchanIsin);
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			{
				SP spOut = ServiceExecuter.execute(spSendParams);
				if (!spOut.getAsString("GROUP_CODE").equals(RightUsingConstants.RUCHAN_GROUP_CODE)) {
					throw new KSPException(H023_errorCode, "Bedelli Hak Kullanım Rüçhan kıymetinin Takas Grup Kodu R:Rüçhan olmalıdır");
				}
			}

			/**
			 * Banka,Şube ve Hesap bilgileri girilmiş yada Members tablosunda tanımlı olmalıdır.
			 */
			if (null == spIn.get("BEDELLI_BANK_ACC_NO") || null == spIn.get("BEDELLI_BANK_BRANCH") || null == spIn.get("BEDELLI_BANK_CODE")
					|| spIn.getAsString("BEDELLI_BANK_ACC_NO").equals("") || spIn.getAsString("BEDELLI_BANK_BRANCH").equals("")
					|| spIn.getAsString("BEDELLI_BANK_CODE").equals("")) {

				String rumbrIdOid = null;
				SP rumbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(ruMbrId, "", "");
				if (rumbrIdOidSP.existsKey("MBR_OID"))
					rumbrIdOid = rumbrIdOidSP.getAsString("MBR_OID");

				if (RightUsingUtil.getMbrBankInfo(rumbrIdOid).isEmpty())
					throw new KSPException(ErrorConstants.T096_errorCode,
							"Üye bilgilerine veya HK14 Giriş ekranına Banka EFT Kodu, Şube Kodu ve Hesap No girilmelidir");
			}

		}

		/**
		 * Bedelsiz hak kullanim kontrolleri yapilir.
		 */
		if (bedelsiz) {
			/**
			 * Bedelsiz Hak Kullandirim sonucunda verilecek kiymet kontrolu yapilir.
			 */
			spSendParams.put("MIC", ruMic);
			spSendParams.put("ISIN", bedelsizIsin);
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			ServiceExecuter.execute(spSendParams);

			/**
			 * Bedelsiz hak kullandirim sonucunda verilecek kiymet ile ihracci uye kontrolu yapilir.
			 */
			spSendParams.put("ISIN", bedelsizIsin);
			spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			{
				SP spOut = ServiceExecuter.execute(spSendParams);

				String rumbrIdOid = null;
				SP rumbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("RU_MBR_ID"), "", "");
				if (rumbrIdOidSP.existsKey("MBR_OID"))
					rumbrIdOid = rumbrIdOidSP.getAsString("MBR_OID");

				if (!spOut.getAsString("MBR_ID_OID").equals(rumbrIdOid)) {
					throw new KSPException(H022_errorCode, "Bedelsiz ISIN kodu ihraçcı üye koduna ait olmalıdır");
				}
			}
		}

		/**
		 * Kullanilan Kupon Bilgileri Kontrolu Yapilir.
		 */

		String[] bedelliCouponNumbers = checkCouponNumbers(bedelliCouponNo);
		String[] bedelsizCouponNumbers = checkCouponNumbers(bedelsizCouponNo);
		String[] temettuCouponNumbers = checkCouponNumbers(temettuCouponNo);
		boolean couponErrorFound = false;
		/**
		 * İşlem tarihi<Güncel Tarih ise kupon kontrolü yapılır.
		 */
		if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(islemTarihi), today)) {
			for (int kn = 0; kn < bedelliCouponNumbers.length; kn++) {
				if (false == StringUtils.isAlphanumeric(bedelliCouponNumbers[kn])) {
					couponErrorFound = true;
					break;
				}
			}

			for (int kn = 0; kn < bedelsizCouponNumbers.length; kn++) {
				if (false == StringUtils.isAlphanumeric(bedelsizCouponNumbers[kn])) {
					couponErrorFound = true;
					break;
				}
			}

			for (int kn = 0; kn < temettuCouponNumbers.length; kn++) {
				if (false == StringUtils.isAlphanumeric(temettuCouponNumbers[kn])) {
					couponErrorFound = true;
					break;
				}
			}

			if (couponErrorFound) {
				throw new KSPException(HK53_errorCode, "kupon nolar alpha numeric olmali");
			}

			String couponNo = "";
			if (!bedelliCouponNo.equals(""))
				couponNo = couponNo + bedelliCouponNo + ",";

			if (!bedelsizCouponNo.equals(""))
				couponNo = couponNo + bedelsizCouponNo + ",";

			if (!temettuCouponNo.equals(""))
				couponNo = couponNo + temettuCouponNo + ",";

			if (couponNo.length() > 0) {
				couponNo = couponNo.substring(0, couponNo.length() - 1);
				checkCouponNumbers(couponNo);// Hem Temettu hem de Bedelsiz icin
												// ayni kupon numarasi girilmis
												// olabilir. bunun kontrolu
												// yapiliyor.
			}
			if (addDefCode.equals(RightUsingConstants.RIGHT_USING_ADD_DEF)) {
				// Hem bedelli hem de bedelsiz kupon bilgileri dolu ise kupon
				// numaraları bir arraya konularak sort edilir. Kupon no
				// bulunmazsa H057 hatası verilir.
				if (!bedelliCouponNo.equals("") && !bedelsizCouponNo.equals("")) {
					boolean atLeastOneCouponNoFound = false;
					String bedelliBedelsizArray[] = (bedelliCouponNo + "," + bedelsizCouponNo).split(",");
					Arrays.sort(bedelliBedelsizArray);

					for (int i = 0; i < bedelliBedelsizArray.length; i++) {
						spSendParams.put("ISIN", ruIsin);
						String couponType = bedelliBedelsizArray[i].substring(bedelliBedelsizArray[i].length() - 1);
						if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
							spSendParams.put("TEMETTU_COUPON_NO", bedelliBedelsizArray[i].substring(0, bedelliBedelsizArray[i].length() - 1));
						else if (bedelliBedelsizArray[i].substring(bedelliBedelsizArray[i].length() - 1).equals(RightUsingConstants.RUCHAN_KUPON))
							spSendParams.put("RUCHAN_COUPON_NO", bedelliBedelsizArray[i].substring(0, bedelliBedelsizArray[i].length() - 1));
						else
							throw new KSPException(TM409_errorCode, "Kupon türü olarak Temettü için 'T' Rüçhan için 'R' girilmelidir");

						spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
						SP spGetParams = ServiceExecuter.execute(spSendParams);
						if (spGetParams.getSize("LIST") > 0) {
							atLeastOneCouponNoFound = true;
						}
						else {
							break;
						}

					}
					if (!atLeastOneCouponNoFound)
						throw new KSPException(H057_errorCode, "Bedelsiz kupon numarası, ISIN-KUPON listesinde yer almalıdır");

				}

				if (!bedelliCouponNo.equals("") && bedelsizCouponNo.equals("")) {
					for (int i = 0; i < bedelliCouponNumbers.length; i++) {
						spSendParams.put("ISIN", ruIsin);
						String couponType = bedelliCouponNumbers[i].substring(bedelliCouponNumbers[i].length() - 1);
						if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
							spSendParams.put("TEMETTU_COUPON_NO", bedelliCouponNumbers[i].substring(0, bedelliCouponNumbers[i].length() - 1));
						else if (bedelliCouponNumbers[i].substring(bedelliCouponNumbers[i].length() - 1).equals(RightUsingConstants.RUCHAN_KUPON))
							spSendParams.put("RUCHAN_COUPON_NO", bedelliCouponNumbers[i].substring(0, bedelliCouponNumbers[i].length() - 1));
						else
							throw new KSPException(TM409_errorCode, "Kupon türü olarak Temettü için 'T' Rüçhan için 'R' girilmelidir");

						spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
						SP spGetParams = ServiceExecuter.execute(spSendParams);
						if (spGetParams.getSize("LIST") == 0)
							throw new KSPException(H057_errorCode, "Bedelli kupon numarası, ISIN-KUPON listesinde yer almalıdır");
					}
				}

				if (!bedelsizCouponNo.equals("") && bedelliCouponNo.equals("")) {
					for (int i = 0; i < bedelsizCouponNumbers.length; i++) {
						spSendParams.put("ISIN", ruIsin);
						String couponType = bedelsizCouponNumbers[i].substring(bedelsizCouponNumbers[i].length() - 1);
						if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
							spSendParams.put("TEMETTU_COUPON_NO", bedelsizCouponNumbers[i].substring(0, bedelsizCouponNumbers[i].length() - 1));
						else if (bedelsizCouponNumbers[i].substring(bedelsizCouponNumbers[i].length() - 1).equals(RightUsingConstants.RUCHAN_KUPON))
							spSendParams.put("RUCHAN_COUPON_NO", bedelsizCouponNumbers[i].substring(0, bedelsizCouponNumbers[i].length() - 1));
						else
							throw new KSPException(TM409_errorCode, "Kupon türü olarak Temettü için 'T' Rüçhan için 'R' girilmelidir");

						spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
						SP spGetParams = ServiceExecuter.execute(spSendParams);
						if (spGetParams.getSize("LIST") == 0)
							throw new KSPException(H057_errorCode, "Bedelsiz kupon numarası, ISIN-KUPON listesinde yer almalıdır");
					}
				}

				if (!temettuCouponNo.equals("")) {
					String bedelliCoupons[] = (bedelliCouponNo.replaceAll(RightUsingConstants.TEMETTU_KUPON, ""))
							.replaceAll(RightUsingConstants.RUCHAN_KUPON, "").split(",");
					String bedelsizCoupons[] = (bedelsizCouponNo.replaceAll(RightUsingConstants.TEMETTU_KUPON, ""))
							.replaceAll(RightUsingConstants.RUCHAN_KUPON, "").split(",");

					for (int i = 0; i < temettuCouponNumbers.length; i++) {
						boolean findIt = false;
						String couponType = temettuCouponNumbers[i].substring(temettuCouponNumbers[i].length() - 1);

						for (int s = 0; s < bedelliCoupons.length; s++) {
							if (!bedelliCoupons[s].equals("") &&
									(new BigDecimal(bedelliCoupons[s]).add(new BigDecimal("1")).toString().concat(couponType))
											.equals(temettuCouponNumbers[i])) {
								findIt = true;
								break;
							}
						}

						if (findIt)
							continue;

						for (int s = 0; s < bedelsizCoupons.length; s++) {
							if (!bedelsizCoupons[s].equals("") &&
									(new BigDecimal(bedelsizCoupons[s]).add(new BigDecimal("1")).toString().concat(couponType))
											.equals(temettuCouponNumbers[i])) {
								findIt = true;
								break;
							}
						}

						if (findIt)
							continue;

						spSendParams.put("ISIN", ruIsin);

						if (couponType.equals(RightUsingConstants.TEMETTU_KUPON))
							spSendParams.put("TEMETTU_COUPON_NO", temettuCouponNumbers[i].substring(0, temettuCouponNumbers[i].length() - 1));
						else if (couponType.equals(RightUsingConstants.RUCHAN_KUPON))
							spSendParams.put("RUCHAN_COUPON_NO", temettuCouponNumbers[i].substring(0, temettuCouponNumbers[i].length() - 1));
						else
							throw new KSPException(TM409_errorCode, "Kupon türü olarak Temettü için 'T' Rüçhan için 'R' girilmelidir");

						spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
						SP spGetParams = ServiceExecuter.execute(spSendParams);
						if (spGetParams.getSize("LIST") == 0)
							throw new KSPException(H057_errorCode, "Temettü kupon numarası, ISIN-KUPON listesinde yer almalıdır");
					}
				}
			}
			else {
				String isinOid = RightUsingUtil.getIsinOid(ruIsin);
				String addDefOid = RightUsingUtil.getAddDefOid(addDefCode);
				spSendParams = new SP();
				spSendParams.put("ISIN_OID", isinOid);
				spSendParams.put("ADD_DEF_CODE_OID", addDefOid);
				spSendParams.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
				SP spGetParams = ServiceExecuter.execute(spSendParams);

				String bedelliCoupons[] = (bedelliCouponNo.replaceAll(RightUsingConstants.TEMETTU_KUPON, ""))
						.replaceAll(RightUsingConstants.RUCHAN_KUPON, "").split(",");
				String bedelsizCoupons[] = (bedelsizCouponNo.replaceAll(RightUsingConstants.TEMETTU_KUPON, ""))
						.replaceAll(RightUsingConstants.RUCHAN_KUPON, "").split(",");

				String couponType;
				for (int i = 0; i < spGetParams.getSize("LIST"); i++) {
					// bedelli kupon numaralari kontrol edilir.
					// bulunan kayittaki kupon numaralari -1 olarak degistirilir
					// islem sonunda eger -1 olmayan bir kayit varsa bu kayit
					// isin-kupon listesinde yer almiyor demektir.
					for (int l = 0; l < bedelliCouponNumbers.length; l++) {
						if (bedelliCouponNumbers[l].substring(bedelliCouponNumbers[l].length() - 1).equals(RightUsingConstants.TEMETTU_KUPON)
								|| bedelliCouponNumbers[l].equals("-1"))
							couponType = "TEMETTU";
						else if (bedelliCouponNumbers[l].substring(bedelliCouponNumbers[l].length() - 1).equals(RightUsingConstants.RUCHAN_KUPON))
							couponType = "RUCHAN";
						else
							throw new KSPException(TM409_errorCode, "Kupon türü olarak Temettü için 'T' Rüçhan için 'R' girilmelidir");

						if (spGetParams.getAsString("LIST", i, couponType) != null && spGetParams.getAsString("LIST", i, couponType)
								.equals(bedelliCouponNumbers[l].substring(0, bedelliCouponNumbers[l].length() - 1)))
							bedelliCouponNumbers[l] = "-1";
					}
					// bedelsiz kupon numaralari kontrol edilir.
					// bulunan kayittaki kupon numaralari -1 olarak degistirilir
					// islem sonunda eger -1 olmayan bir kayit varsa bu kayit
					// isin-kupon listesinde yer almiyor demektir.
					for (int l = 0; l < bedelsizCouponNumbers.length; l++) {
						boolean findIt = false;
						String couponType1;
						if (bedelsizCouponNumbers[l].substring(bedelsizCouponNumbers[l].length() - 1).equals(RightUsingConstants.TEMETTU_KUPON)
								|| bedelsizCouponNumbers[l].equals("-1")) {
							couponType = "TEMETTU";
							couponType1 = RightUsingConstants.TEMETTU_KUPON;
						}
						else if (bedelsizCouponNumbers[l].substring(bedelsizCouponNumbers[l].length() - 1).equals(RightUsingConstants.RUCHAN_KUPON)) {
							couponType = "RUCHAN";
							couponType1 = RightUsingConstants.RUCHAN_KUPON;
						}
						else
							throw new KSPException(TM409_errorCode, "Kupon türü olarak Temettü için 'T' Rüçhan için 'R' girilmelidir");

						for (int s = 0; s < bedelliCoupons.length; s++) {
							if (!bedelliCoupons[s].equals("") &&
									(new BigDecimal(bedelliCoupons[s]).add(new BigDecimal("1")).toString().concat(couponType1))
											.equals(bedelsizCouponNumbers[l])) {
								findIt = true;
								break;
							}
						}

						if (findIt) {
							bedelsizCouponNumbers[l] = "-1";
							continue;
						}

						if (spGetParams.getAsString("LIST", i, couponType) != null && spGetParams.getAsString("LIST", i, couponType)
								.equals(bedelsizCouponNumbers[l].substring(0, bedelsizCouponNumbers[l].length() - 1)))
							bedelsizCouponNumbers[l] = "-1";
					}

					// temettu kupon numaralari kontrol edilir.
					// bulunan kayittaki kupon numaralari -1 olarak degistirilir
					// islem sonunda eger -1 olmayan bir kayit varsa bu kayit
					// isin-kupon listesinde yer almiyor demektir.
					for (int l = 0; l < temettuCouponNumbers.length; l++) // temettu'de
																			// Ruchan
																			// kupon
																			// kullanimi
																			// soz
																			// konusu
																			// olmadigi
																			// icin
																			// burada
																			// couponType
																			// kontrolu
																			// yapilmiyor.
					{
						boolean findIt = false;
						String couponType1;
						if (temettuCouponNumbers[l].substring(temettuCouponNumbers[l].length() - 1).equals(RightUsingConstants.TEMETTU_KUPON)
								|| temettuCouponNumbers[l].equals("-1")) {
							couponType = "TEMETTU";
							couponType1 = RightUsingConstants.TEMETTU_KUPON;
						}
						else if (temettuCouponNumbers[l].substring(temettuCouponNumbers[l].length() - 1).equals(RightUsingConstants.RUCHAN_KUPON)) {
							couponType = "RUCHAN";
							couponType1 = RightUsingConstants.RUCHAN_KUPON;
						}
						else
							throw new KSPException(TM409_errorCode, "Kupon türü olarak Temettü için 'T' Rüçhan için 'R' girilmelidir");

						for (int s = 0; s < bedelliCoupons.length; s++) {
							if (!bedelliCoupons[s].equals("") &&
									(new BigDecimal(bedelliCoupons[s]).add(new BigDecimal("1")).toString().concat(couponType1))
											.equals(temettuCouponNumbers[l])) {
								findIt = true;
								break;
							}
						}

						if (findIt) {
							temettuCouponNumbers[l] = "-1";
							continue;
						}

						for (int s = 0; s < bedelsizCoupons.length; s++) {
							if (!bedelsizCoupons[s].equals("") &&
									(new BigDecimal(bedelsizCoupons[s]).add(new BigDecimal("1")).toString().concat(couponType1))
											.equals(temettuCouponNumbers[l])) {
								findIt = true;
								break;
							}
						}

						if (findIt) {
							temettuCouponNumbers[l] = "-1";
							continue;
						}

						if (StringUtils.equals(spGetParams.getAsString("LIST", i, "TEMETTU"), temettuCouponNumbers[l].substring(0, temettuCouponNumbers[l].length() - 1)))
							temettuCouponNumbers[l] = "-1";
					}
				}

				for (int l = 0; l < bedelliCouponNumbers.length; l++)
					if (!bedelliCouponNumbers[l].equals("-1") && !bedelliCouponNumbers[l].equals(""))
						throw new KSPException(H057_errorCode, "Kupon numarası ISIN-KUPON listesinde yer almalıdır");

				for (int l = 0; l < bedelsizCouponNumbers.length; l++)
					if (!bedelsizCouponNumbers[l].equals("-1") && !bedelsizCouponNumbers[l].equals(""))
						throw new KSPException(H057_errorCode, "Kupon numarası ISIN-KUPON listesinde yer almalıdır");

				for (int l = 0; l < temettuCouponNumbers.length; l++)
					if (!temettuCouponNumbers[l].equals("-1") && !temettuCouponNumbers[l].equals(""))
						throw new KSPException(H057_errorCode, "Kupon numarası ISIN-KUPON listesinde yer almalıdır");

			}

		}

		// kupon kontrolu bitis

		/* Mahsup=Evet ise bedelli ve temettu bilgileri iletilmis olmalidir. */ // q
		if (mahsup) {
			if (!bedelli || !temettu) {
				throw new KSPException(TM130_errorCode, "Mahsup 'EVET' olarak iletilmişse Bedelli ve Temettü bilgileri iletilmiş olmalıdır!");
			}
		}
		/**
		 * Güncel Tarih<Kayıt Tarihi ise Sermaye tutarlılık kontrolü yapılır. Bedelli / Bedelsiz Artış Miktarı > = Hak kullandırılan kıymete ait Sermaye * Artırım Oranı olmalıdır. Hata kodu = “HK20”
		 */
		if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(kayitTarihi), today)) {
			BigDecimal isinCapital = RightUsingUtil.getIsinCapital(RightUsingUtil.getIsinOid(spIn.getAsString("RU_ISIN")));
			if (bedelli) {
				if (sermayeAzaltim)
					if (spIn.existsKey("CAP_DEC_AMOUNT")) {
						isinCapital = isinCapital.subtract(spIn.get("CAP_DEC_AMOUNT").toBigDecimal());
					}
				if (spIn.get("BEDELLI_INC_AMOUNT").toBigDecimal().compareTo(
						isinCapital.multiply(spIn.get("BEDELLI_RATIO").toBigDecimal()).divide(new BigDecimal(100), 3, BigDecimal.ROUND_DOWN)) < 0)
					throw new KSPException(HK20_errorCode, "Sermaye artırım miktarı>=sermaye * artırım oranı olmalıdır");
			}
			if (bedelsiz) {
				if (sermayeAzaltim)
					if (spIn.existsKey("CAP_DEC_AMOUNT")) {
						isinCapital = isinCapital.subtract(spIn.get("CAP_DEC_AMOUNT").toBigDecimal());
					}

				if (spIn.get("BEDELSIZ_INC_AMOUNT").toBigDecimal().compareTo(isinCapital.multiply(spIn.get("BEDELSIZ_RATIO").toBigDecimal()).divide(new BigDecimal(100), 3, BigDecimal.ROUND_DOWN)) < 0)
					throw new KSPException(HK20_errorCode, "Sermaye artırım miktarı>=sermaye * artırım oranı olmalıdır");
			}
			if (temettu) {
				if (spIn.get("DIVIDENT_RATIO").toBigDecimal().compareTo(spIn.get("DIVIDENT_BRUT_RATIO").toBigDecimal()) > 0)
					throw new KSPException(ErrorConstants.HK21_errorCode, "Temettü Brüt Oranı, Temettü Net Oranından büyük olmalıdır");
			}
		}
	}

	/*
	 * Bedelsiz Hak Kullanım bilgilerini kaydeder.
	 * 
	 * @param ruInfoWOPrice
	 * 
	 * @param spIn
	 * 
	 * @throws KSPException
	 */
	public static void saveBedelsiz(RuInfoWOPrice ruInfoWOPrice, SP spIn) throws KSPException {
		try {
			ruInfoWOPrice.setCouponNo(spIn.getAsString("BEDELSIZ_COUPON_NO"));
			ruInfoWOPrice.setIncAmount(spIn.get("BEDELSIZ_INC_AMOUNT").toBigDecimal());
			ruInfoWOPrice.setOpStat(RightUsingConstants.GIRIS);
			ruInfoWOPrice.setRuIsinMicOid(RightUsingUtil.getIsinMicOid(spIn.getAsString("BEDELSIZ_ISIN"), spIn.getAsString("RU_MIC")));
			ruInfoWOPrice.setRuRatio(spIn.get("BEDELSIZ_RATIO").toBigDecimal());
			ruInfoWOPrice.setTemettuRuRatio(ruInfoWOPrice.getTemettuRuRatio() != null ? spIn.get("BEDELSIZ_TEMETTU_RATIO").toBigDecimal() : null);
			ruInfoWOPrice.setOtherRuRatio(ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_OTHER_RATIO").toBigDecimal() : null);

			// bedelsizdetaylari
			ruInfoWOPrice.setWopdAppreciationProceed(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_DEGER_ARTIS").toBigDecimal() : new BigDecimal("0"));// Deger
																																			// Artis
																																			// Kazanclari
			ruInfoWOPrice.setWopdEmissionPremium(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_EMISYON_PIRIM").toBigDecimal() : new BigDecimal("0"));// emisyon
																																				// primi
			ruInfoWOPrice.setWopdIncreasedCostFund(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_MALIYET_ARTIS").toBigDecimal() : new BigDecimal("0"));// Maliyet
																																				// Artis
			ruInfoWOPrice
					.setWopdOther(ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_DIGER").toBigDecimal() : new BigDecimal("0"));// diger
			ruInfoWOPrice.setWopdProfitOfPsRpSold(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_ISTIRAK_GM").toBigDecimal() : new BigDecimal("0"));// Istirak
																																			// ve
																																			// Gayrimenkul
																																			// Satis
																																			// Kari
			ruInfoWOPrice.setWopdRetainedEarnings(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_YEDEK_AKCE").toBigDecimal() : new BigDecimal("0"));// Yedek
																																			// Akceler
			ruInfoWOPrice.setWopdRevaluationFund(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_YENIDEN_DEGER").toBigDecimal() : new BigDecimal("0"));// Yeniden
																																				// Degerlendirme
																																				// Fonu
			ruInfoWOPrice.setWopdInflationEquityAdjust(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_OZSERMAYE_EMISYON").toBigDecimal() : new BigDecimal("0"));
			ruInfoWOPrice.setWopdGrowthFunds(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_DEGER_ARTIS_FONLARI").toBigDecimal() : new BigDecimal("0"));
			ruInfoWOPrice.setWopdSpecialFunds(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_OZEL_FONLAR").toBigDecimal() : new BigDecimal("0"));
			ruInfoWOPrice.setWopdOtherCapitalReserves(ruInfoWOPrice.getOtherRuRatio() != null
					? spIn.get("BEDELSIZ_DETAY_DIGER_SERMAYE_YEDEKLERI").toBigDecimal() : new BigDecimal("0"));
			ruInfoWOPrice.setWopdOtherProfitReserves(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_DIGER_KAR_YEDEKLERI").toBigDecimal() : new BigDecimal("0"));
			ruInfoWOPrice.setWorpProfitLastYear(
					ruInfoWOPrice.getOtherRuRatio() != null ? spIn.get("BEDELSIZ_DETAY_GECMIS_YIL_KARLARI").toBigDecimal() : new BigDecimal("0"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	/*
	 * Bedelli Hak Kullanım bilgilerini kaydeder.
	 * 
	 * @param ruInfoWithPrice
	 * 
	 * @param spIn
	 * 
	 * @throws KSPException
	 */
	public static void saveBedelli(RuInfoWithPrice ruInfoWithPrice, SP spIn) throws KSPException {

		ruInfoWithPrice.setCouponNo(spIn.getAsString("BEDELLI_COUPON_NO"));
		ruInfoWithPrice.setIncAmount(spIn.get("BEDELLI_INC_AMOUNT").toBigDecimal());
		ruInfoWithPrice.setOpStat(RightUsingConstants.GIRIS);
		ruInfoWithPrice.setRuIsinMicOid(RightUsingUtil.getIsinMicOid(spIn.getAsString("BEDELLI_ISIN"), spIn.getAsString("RU_MIC")));
		ruInfoWithPrice.setRuLastDate(spIn.getAsString("BEDELLI_LAST_DATE"));
		ruInfoWithPrice.setRuPrice(spIn.get("BEDELLI_PRICE").toBigDecimal());
		ruInfoWithPrice.setRuRatio(spIn.get("BEDELLI_RATIO").toBigDecimal());
		ruInfoWithPrice.setRuRuchanIsinMicOid(RightUsingUtil.getIsinMicOid(spIn.getAsString("BEDELLI_RUCHAN_ISIN"), spIn.getAsString("RU_MIC")));
		ruInfoWithPrice.setRuLastTime(spIn.getAsString("BEDELLI_LAST_TIME"));

		ruInfoWithPrice.setBankAccNo(spIn.getAsString("BEDELLI_BANK_ACC_NO"));
		if (!spIn.getAsString("BEDELLI_BANK_CODE").equals(""))
			ruInfoWithPrice.setBankCodeOid(RightUsingUtil.call_GET_BANK(spIn.getAsString("BEDELLI_BANK_CODE"), "").getAsString("BANK_OID"));
		if (!spIn.getAsString("BEDELLI_BANK_BRANCH").equals(""))
			ruInfoWithPrice
					.setBankBranchOid(RightUsingUtil.getBranchOid(spIn.getAsString("BEDELLI_BANK_BRANCH"), spIn.getAsString("BEDELLI_BANK_CODE")));
	}

	/*
	 * Sermaye Azaltım bilgilerini kaydeder.
	 * 
	 * @param ruInfoCapDecrease
	 * 
	 * @param spIn
	 * 
	 * @throws KSPException
	 */
	public static void saveCapDecrease(RuInfoCapDecrease ruInfoCapDecrease, SP spIn) throws KSPException {
		ruInfoCapDecrease.setOpStat(RightUsingConstants.GIRIS);
		ruInfoCapDecrease.setCapDecAmount(spIn.get("CAP_DEC_AMOUNT").toBigDecimal());
		ruInfoCapDecrease.setCapDecRatio(spIn.get("CAP_DEC_RATIO").toBigDecimal());
	}

	/*
	 * Temettü bilgilerini kaydeder.
	 * 
	 * @param ruInfoDivident
	 * 
	 * @param spIn
	 * 
	 * @throws KSPException
	 */
	public static void saveDivident(RuInfoDivident ruInfoDivident, SP spIn, String isinMicOid) throws KSPException {
		ruInfoDivident.setCouponNo(spIn.getAsString("TEMETTU_COUPON_NO"));
		ruInfoDivident.setOpStat(RightUsingConstants.GIRIS);
		ruInfoDivident.setDividentBrutRatio(spIn.get("DIVIDENT_BRUT_RATIO").toBigDecimal());
		ruInfoDivident.setDividentRatio(spIn.get("DIVIDENT_RATIO").toBigDecimal());
		CrossListingIsin cli = RightUsingUtil.getCrossListingIsin(isinMicOid);
		if (null != cli)
			ruInfoDivident.setCurrCodeOid(cli.getCurrCodeOid());
		else {
			ruInfoDivident.setCurrCodeOid(RightUsingUtil.getCurrencyOid(KSPConstants.CURR_CODE_TRY));
		}
	}

	/*
	 * SecRuSqueezeOut bilgilerini kaydeder.
	 * 
	 * @param ruInfoDivident
	 * 
	 * @param spIn
	 * 
	 * @throws KSPException
	 */
	public static void saveSecRuSqueezeOut(SecRuSqueezeOut ruSqueezeOut, SP spIn, String isinMicOid) throws KSPException {
		ruSqueezeOut.setSquOutAmount(spIn.get("SQU_OUT_AMOUNT").toBigDecimal());
		ruSqueezeOut.setSquOutNetRatio(spIn.get("SQU_OUT_NET_RATIO").toBigDecimal());
		ruSqueezeOut.setSquOutDecreaseRatio(spIn.get("SQU_OUT_DECREASE_RATIO").toBigDecimal());
		ruSqueezeOut.setOpStat(RightUsingConstants.GIRIS);
		CrossListingIsin cli = RightUsingUtil.getCrossListingIsin(isinMicOid);
		if (null != cli)
			ruSqueezeOut.setCurrCodeOid(cli.getCurrCodeOid());
		else {
			ruSqueezeOut.setCurrCodeOid(RightUsingUtil.getCurrencyOid(KSPConstants.CURR_CODE_TRY));
		}
	}

	/*
	 * Kupon numaralarının geçerli olup olmadığını kontrol eder.
	 * 
	 * @param couponNo
	 * 
	 * @param isinMicOid
	 * 
	 * @param purpose
	 * 
	 * @param ruInfosOid
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	private static String[] checkCouponNumbers(String couponNo) throws KSPException {
		if (couponNo.equals(""))
			return new String[0];
		String couponArray[] = couponNo.split(",");
		for (int i = 0; i < couponArray.length; i++) {
			for (int l = i + 1; l < couponArray.length; l++) {
				if (couponArray[i].equals(couponArray[l]))
					throw new KSPException(ErrorConstants.M052_errorCode, "Kullanılan kupon numaraları aynı olmamalıdır");
			}
		}

		String opType = "";
		for (int i = 0; i < couponArray.length; i++) {
			if (!couponArray[i].matches("[0-9]{1,18}[T|R]"))
				throw new KSPException(TM409_errorCode, "Lütfen gecerli kupon numarası girin");
			String couponType = couponArray[i].substring(couponArray[i].length() - 1);

			if (opType.equals(KSPConstants.RU_OPCODE_BEDELLI) || opType.equals(KSPConstants.RU_OPCODE_BEDELSIZ))
				if (!(couponType.equals(RightUsingConstants.TEMETTU_KUPON) || couponType.equals(RightUsingConstants.RUCHAN_KUPON)))
					throw new KSPException(TM409_errorCode, "Lütfen gecerli kupon numarası girin");
		}

		return couponArray;
	}

	/*
	 * Bildirim sistemine gönderilecek olan bilgileri Database'ten alıp uygun formata getirdikten sonra RightUsingUtil'deki makeNotification metodunu çağırır.
	 * 
	 * @param ruRefNo
	 * 
	 * @param purpose
	 * 
	 * @param msgOid
	 * 
	 * @param orderIndex
	 * 
	 * @param senderMember
	 * 
	 * @param messageId
	 * 
	 * @param session
	 * 
	 * @throws KSPException
	 */
	public static SP makeNotification(String ruRefNo, String purpose, String msgOid, int orderIndex, String senderMember, String messageId, String logNote, boolean executeInNewTx, String refuseReason,
			SP paramSP) throws KSPException {
		Iterator<?> bedelliIter = null;
		Iterator<?> bedelsizIter = null;
		Iterator<?> azaltimIter = null;
		Iterator<?> temettuIter = null;
		Iterator<?> ortaklikCikarmaIter = null;
		SP notificationSp = null;

		try {
			Session session = HibernateUtil.getSession();
			notificationSp = new SP();
			RightUsingInfo ruInfo = (RightUsingInfo) RightUsingUtil.getRUInfoByRefNo(ruRefNo);

			String ruMbrId = null;
			SP ruMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			if (ruMbrIdSP.existsKey("MBR_ID"))
				ruMbrId = ruMbrIdSP.getAsString("MBR_ID");

			notificationSp.put("RU_MBR_ID", ruMbrId);
			notificationSp.put("RU_MBR_ID_TITLE", RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "").getAsString("MBR_TITLE"));
			SP tmpSp = RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid());
			notificationSp.put("RU_ISIN", tmpSp.getAsString("ISIN"));
			notificationSp.put("RU_ISIN_DESC", tmpSp.getAsString("ISIN_DESC"));
			notificationSp.put("RU_MIC", tmpSp.getAsString("MIC"));
			notificationSp.put("RU_ADD_DEF", RightUsingUtil.getAddDefCode(ruInfo.getAddDefOid()));
			notificationSp.put("RU_DATE", ruInfo.getCapIncDate());
			notificationSp.put("TRANSACTION_DATE", ruInfo.getTransDate());
			notificationSp.put("MAHSUP", StringUtils.equals(ruInfo.getMahsup(), KSPConstants.EVET) ? "Y" : "N");// "EVET"
																												// :
																												// "HAYIR");//EVET
																												// HAYIR
																												// olarak
																												// gönderilmemesi
																												// gerektiği
																												// ile
																												// ilgili
																												// Issue
																												// TTP-756
			if (!"".equals(refuseReason))
				notificationSp.put("REFUSE_REASON", refuseReason);
			String islemTuru = "";

			if (StringUtils.equals(RightUsingConstants.PURPOSE_APPROVE_RU_INFO, purpose)
					|| StringUtils.equals(RightUsingConstants.PURPOSE_UPDATE_RU_INFO, purpose)
					|| StringUtils.equals(RightUsingConstants.PURPOSE_CANCEL_APPROVED_RIGHT_USING_INFO, purpose)) {
				SP isinSP = getIsin(tmpSp.getAsString("ISIN"), "");
				SP isinMicSP = getIsinMicFromOid(ruInfo.getIsinMicOid());
				SP groupCodeSP = getGroupCode(isinMicSP.getAsString("GROUP_CODE"));
				SP mbrSP = call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");

				notificationSp.put("ISIN_IVR_CODE", isinSP.existsKey("IVR_CODE") ? isinSP.getAsString("IVR_CODE") : "");
				notificationSp.put("EXCH_CODE", isinMicSP.getAsString("EXCH_CODE"));
				notificationSp.put("GROUP_CODE", isinMicSP.getAsString("GROUP_CODE"));
				notificationSp.put("GROUP_DESC", groupCodeSP.getAsString("DESC"));
				notificationSp.put("MBR_TITLE", mbrSP.getAsString("MBR_TITLE"));
				notificationSp.put("MBR_IVR_CODE", mbrSP.getAsString("MBR_IVR_CODE"));
			}

			Query<?> query = session.createQuery("select ruwp from RuInfoWithPrice ruwp where ruwp.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			bedelliIter = query.iterate();

			query = session.createQuery("select ruwop from RuInfoWOPrice ruwop where ruwop.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			bedelsizIter = query.iterate();

			query = session.createQuery("select rucd from RuInfoCapDecrease rucd where rucd.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			azaltimIter = query.iterate();

			query = session.createQuery("select rudiv from RuInfoDivident rudiv where rudiv.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			temettuIter = query.iterate();

			query = session.createQuery("select ruSqu from SecRuSqueezeOut ruSqu where ruSqu.ruRefOid=:ruRefOid");
			query.setParameter("ruRefOid", ruInfo.getObjid());
			ortaklikCikarmaIter = query.iterate();

			if (bedelliIter.hasNext()) {
				RuInfoWithPrice ruwp = (RuInfoWithPrice) bedelliIter.next();
				islemTuru = islemTuru.concat("BEDELLI").concat(",");
				notificationSp.put("BEDELLI_INC_AMOUNT",
						ruwp.getIncAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				notificationSp.put("BEDELLI_LAST_DATE", ruwp.getRuLastDate());
				tmpSp = new SP();
				tmpSp = RightUsingUtil.getIsinMicFromOid(ruwp.getRuIsinMicOid());
				if (tmpSp.existsKey("ISIN"))
					notificationSp.put("BEDELLI_ISIN", tmpSp.getAsString("ISIN"));
				notificationSp.put("BEDELLI_COUPON_NO", ruwp.getCouponNo());

				tmpSp = new SP();
				tmpSp = RightUsingUtil.getIsinMicFromOid(ruwp.getRuRuchanIsinMicOid());
				if (tmpSp.existsKey("ISIN"))
					notificationSp.put("BEDELLI_RUCHAN_ISIN", tmpSp.getAsString("ISIN"));
				notificationSp.put("BEDELLI_RATIO", ruwp.getRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("BEDELLI_LAST_TIME", ruwp.getRuLastTime());
				notificationSp.put("BEDELLI_PRICE", ruwp.getRuPrice().setScale(RightUsingConstants.decimalPointsForCash, BigDecimal.ROUND_DOWN));
				if (ruwp.getBankCodeOid() != null) {
					notificationSp.put("BEDELLI_BANK_CODE", RightUsingUtil.call_GET_BANK("", ruwp.getBankCodeOid()).getAsString("BANK_CODE"));
					notificationSp.put("BEDELLI_BANK_NAME", RightUsingUtil.call_GET_BANK("", ruwp.getBankCodeOid()).getAsString("BANK_NAME"));
				}
				else {
					notificationSp.put("BEDELLI_BANK_CODE", "0");
					notificationSp.put("BEDELLI_BANK_NAME", "0");
				}

				if (ruwp.getBankBranchOid() != null) {
					notificationSp.put("BEDELLI_BANK_BRANCH", RightUsingUtil.getBranch(ruwp.getBankBranchOid()).getAsString("BANK_BRANCH_CODE"));
					notificationSp.put("BEDELLI_BANK_BRANCH_NAME", RightUsingUtil.getBranch(ruwp.getBankBranchOid()).getAsString("BANK_BRANCH_NAME"));
				}
				else {
					notificationSp.put("BEDELLI_BANK_BRANCH", "0");
					notificationSp.put("BEDELLI_BANK_BRANCH_NAME", "0");
				}
				notificationSp.put("BEDELLI_BANK_ACC_NO", ruwp.getBankAccNo() == null || ruwp.getBankAccNo().equals("") ? "0" : ruwp.getBankAccNo());
			}
			else {
				notificationSp.put("BEDELLI_INC_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForAmount));
				notificationSp.put("BEDELLI_LAST_DATE", "00000000");
				notificationSp.put("BEDELLI_ISIN", "000000000000");
				notificationSp.put("BEDELLI_COUPON_NO", "0");

				notificationSp.put("BEDELLI_RUCHAN_ISIN", "000000000000");
				notificationSp.put("BEDELLI_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("BEDELLI_LAST_TIME", "000000");
				notificationSp.put("BEDELLI_PRICE", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForCash));
				notificationSp.put("BEDELLI_BANK_CODE", "0");
				notificationSp.put("BEDELLI_BANK_BRANCH", "0");
				notificationSp.put("BEDELLI_BANK_NAME", "0");
				notificationSp.put("BEDELLI_BANK_BRANCH_NAME", "0");
				notificationSp.put("BEDELLI_BANK_ACC_NO", "0");
			}

			boolean hasBedelsiz = false;
			RuInfoWOPrice ruwop = null;
			BigDecimal ruWopRuRatio = new BigDecimal(0);
			BigDecimal temettuRuRatio = new BigDecimal(0);
			BigDecimal otherRuRatio = new BigDecimal(0);

			while (bedelsizIter.hasNext()) {
				ruwop = (RuInfoWOPrice) bedelsizIter.next();

				tmpSp = new SP();
				tmpSp = RightUsingUtil.getIsinMicFromOid(ruwop.getRuIsinMicOid());
				ruWopRuRatio = ruWopRuRatio.add(ruwop.getRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));

				temettuRuRatio = ruwop.getTemettuRuRatio() != null
						? ruwop.getTemettuRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN) : temettuRuRatio;
				otherRuRatio = ruwop.getOtherRuRatio() != null
						? ruwop.getOtherRuRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN) : otherRuRatio;

				hasBedelsiz = true;
			}

			if (hasBedelsiz) {
				islemTuru = islemTuru.concat("BEDELSIZ").concat(",");
				notificationSp.put("BEDELSIZ_COUPON_NO", ruwop.getCouponNo());
				notificationSp.put("BEDELSIZ_INC_AMOUNT",
						ruwop.getIncAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				if (tmpSp.existsKey("ISIN"))
					notificationSp.put("BEDELSIZ_ISIN", tmpSp.getAsString("ISIN"));
				notificationSp.put("BEDELSIZ_RATIO", ruWopRuRatio);
				notificationSp.put("BEDELSIZ_TEMETTU_RATIO", temettuRuRatio);
				notificationSp.put("BEDELSIZ_OTHER_RATIO", otherRuRatio);

			}
			else {
				notificationSp.put("BEDELSIZ_COUPON_NO", "0");
				notificationSp.put("BEDELSIZ_INC_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForAmount));
				notificationSp.put("BEDELSIZ_ISIN", "000000000000");
				notificationSp.put("BEDELSIZ_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("BEDELSIZ_OTHER_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("BEDELSIZ_TEMETTU_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
			}

			if (azaltimIter.hasNext()) {
				RuInfoCapDecrease rucd = (RuInfoCapDecrease) azaltimIter.next();
				islemTuru = islemTuru.concat("SERMAYE AZALTIM").concat(",");
				notificationSp.put("CAP_DEC_AMOUNT",
						rucd.getCapDecAmount().setScale(RightUsingConstants.decimalPointsForAmount, BigDecimal.ROUND_DOWN));
				notificationSp.put("CAP_DEC_RATIO", rucd.getCapDecRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
			}
			else {
				notificationSp.put("CAP_DEC_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForAmount));
				notificationSp.put("CAP_DEC_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
			}

			if (temettuIter.hasNext()) {
				RuInfoDivident rudiv = (RuInfoDivident) temettuIter.next();
				islemTuru = islemTuru.concat("TEMETTU").concat(",");
				notificationSp.put("DIVIDENT_RATIO",
						rudiv.getDividentRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("DIVIDENT_BRUT_RATIO",
						rudiv.getDividentBrutRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("TEMETTU_COUPON_NO", rudiv.getCouponNo());
				notificationSp.put("CURR_CODE", RightUsingUtil.getCurrencyCode(rudiv.getCurrCodeOid()));
			}
			else {
				notificationSp.put("DIVIDENT_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("DIVIDENT_BRUT_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("TEMETTU_COUPON_NO", "0");
				notificationSp.put("CURR_CODE", "");
			}

			if (ortaklikCikarmaIter.hasNext()) {
				SecRuSqueezeOut squOut = (SecRuSqueezeOut) ortaklikCikarmaIter.next();
				islemTuru = islemTuru.concat("ORTAKLIKTAN CIKARMA").concat(",");
				notificationSp.put("SQU_OUT_AMOUNT",
						squOut.getSquOutAmount().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("SQU_OUT_NET_RATIO",
						squOut.getSquOutNetRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("SQU_OUT_DECREASE_RATIO",
						squOut.getSquOutDecreaseRatio().setScale(RightUsingConstants.decimalPointsForRatio, BigDecimal.ROUND_DOWN));
				notificationSp.put("CURR_CODE", RightUsingUtil.getCurrencyCode(squOut.getCurrCodeOid()));
			}
			else {
				notificationSp.put("SQU_OUT_AMOUNT", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("SQU_OUT_NET_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("SQU_OUT_DECREASE_RATIO", new BigDecimal("0").setScale(RightUsingConstants.decimalPointsForRatio));
				notificationSp.put("CURR_CODE", "");
			}

			if (islemTuru.length() > 0)
				islemTuru = islemTuru.substring(0, islemTuru.lastIndexOf(","));// islem
																				// turu
																				// degiskenine
																				// yapilan
																				// atamalarda
																				// her
																				// defasinda
																				// sonuna
																				// ','
																				// konuyor.
																				// en
																				// sonda
																				// fazladan
																				// bir
																				// ','
																				// olacak.
																				// onu
																				// silme
																				// islemi
																				// yapildi

			notificationSp.put("ISLEM_TURU", islemTuru);
			notificationSp.put("MESSAGE_ID", messageId);
			notificationSp.put("RECEIVER", senderMember);
			notificationSp.put("REF_NO", ruRefNo);
			notificationSp.put("SENDER_REFERENCE", "0");
			if (paramSP != null)
				notificationSp.putAll(paramSP);

			RightUsingUtil.makeNotification(notificationSp, ErrorConstants._0000_errorCode, Integer.toString(orderIndex), msgOid, senderMember, purpose,
					KSPConstants.HAK_KULLANIM, logNote, executeInNewTx);

			if (StringUtils.equals(RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY, purpose)
					&& GeneralParamUtil.hasKeyCodeInGeneralParam(notificationSp.getAsString("RU_ISIN"), RightUsingConstants.MISSING_COUPON_COMM)) {
				purpose = RightUsingConstants.PURPOSE_APPROVE_RU_INFO_ENTRY_MAIL;
				RightUsingUtil.makeNotification(notificationSp, ErrorConstants._0000_errorCode, Integer.toString(orderIndex), msgOid, senderMember, purpose,
						KSPConstants.HAK_KULLANIM, logNote, executeInNewTx);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(bedelliIter);
			HibernateUtil.closeIterator(bedelsizIter);
			HibernateUtil.closeIterator(azaltimIter);
			HibernateUtil.closeIterator(temettuIter);
		}
		return notificationSp;
	}

	/*
	 * HK49_PROCESS_DIV_PAYMENT_CONTROL Talimat oluştururken kullanılacak olan TalimatId'yi üretir
	 * 
	 * @param Session
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK49_PROCESS_DIV_PAYMENT_CONTROL)
	public static String processDivPaymentControl(SP spIn) throws KSPException {
		Session session = null;
		Query<?> query = null;
		List list = null;
		DivPayProgressControl divPayControl = null;
		try {
			String secRuInfosOid = spIn.getAsString("REF_NO_OID");
			session = HibernateUtil.getSession();
			if (spIn.getAsString("OP_TYPE").equals(RightUsingConstants.STARTED)) {
				/**
				 * Aynı REF_NO_OID'ye sahip kayıt kontrolü yapılır. "S" ise işlem yapılmaz, "F" ise "işlem zaten yapılmıştı" hatası verilir, "E" ise "S" olarak değiştirilir.
				 */
				query = session.createQuery("select divPay from DivPayProgressControl divPay where divPay.secRuInfosOid=:secRuInfosOid");
				query.setParameter("secRuInfosOid", secRuInfosOid);
				list = query.list();
				if (list.size() > 0) {
					divPayControl = (DivPayProgressControl) list.get(0);
					if (RightUsingConstants.STARTED.equals(divPayControl.getProgressFlag())) {
						throw new KSPException(ErrorConstants.HK90_errorCode, "İlgili temettü Ödemesi şu anda yapılıyor.");
					}
					else if (RightUsingConstants.FINISHED.equals(divPayControl.getProgressFlag())) {
						divPayControl.setProgressFlag(RightUsingConstants.STARTED);
						session.update(divPayControl);
					}
					else if (RightUsingConstants.ERROR.equals(divPayControl.getProgressFlag())) {
						divPayControl.setProgressFlag(RightUsingConstants.STARTED);
						session.update(divPayControl);
					}
				}
				else {
					divPayControl = new DivPayProgressControl();
					divPayControl.setProgressFlag(RightUsingConstants.STARTED);
					divPayControl.setSecRuInfosOid(secRuInfosOid);
					session.save(divPayControl);
				}
			}
			else if (spIn.getAsString("OP_TYPE").equals(RightUsingConstants.FINISHED)) {
				/**
				 * REF_NO_OID'ye ait kaydın statüsü "F" olarak güncellenir.
				 */
				query = session.createQuery("select divPay from DivPayProgressControl divPay where divPay.secRuInfosOid=:secRuInfosOid");
				query.setParameter("secRuInfosOid", secRuInfosOid);
				list = query.list();
				if (list.size() > 0) {
					divPayControl = (DivPayProgressControl) list.get(0);
					divPayControl.setProgressFlag(RightUsingConstants.FINISHED);
					session.update(divPayControl);
				}
				else {
					throw new KSPException(ErrorConstants.HK92_errorCode,
							"ilgili temettü ödemesine ait kayıt DIV_PAYMENT_PROGRESS_CONTROL tablosunda bulunmadı");
				}
			}
			else if (spIn.getAsString("OP_TYPE").equals(RightUsingConstants.ERROR)) {
				/**
				 * REF_NO_OID'ye ait kaydın statüsü "E" olarak güncellenir.
				 */
				query = session.createQuery("select divPay from DivPayProgressControl divPay where divPay.secRuInfosOid=:secRuInfosOid");
				query.setParameter("secRuInfosOid", secRuInfosOid);
				list = query.list();
				if (list.size() > 0) {
					divPayControl = (DivPayProgressControl) list.get(0);
					divPayControl.setProgressFlag(RightUsingConstants.ERROR);
					session.update(divPayControl);
				}
				else {
					throw new KSPException(ErrorConstants.HK92_errorCode,
							"ilgili temettü ödemesine ait kayıt DIV_PAYMENT_PROGRESS_CONTROL tablosunda bulunmadı");
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Service name : RIGHT_USING_GET_CAPITAL_DECREASEMENT WEB tarafi icin Sermaye Azaltim raporu hazirlar.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	@RemoteService
	@MksService(serviceName = MksServiceEnum.RIGHT_USING_GET_CAPITAL_DECREASEMENT)
	public SP getCapitalDecreasementInfo(SP spIn) throws KSPException {

		Session session = null;
		Iterator it = null;
		SP out = new SP();

		try {
			String memberId = spIn.existsKey("ISSUER_MBR_ID") ? spIn.getAsString("ISSUER_MBR_ID") : "";
			String transDate = spIn.existsKey("TRANS_DATE") ? spIn.getAsString("TRANS_DATE") : "";
			String transEndDate = spIn.existsKey("TRANS_END_DATE") ? spIn.getAsString("TRANS_END_DATE") : "";
			session = HibernateUtil.getSession();

			String hqlQuery = "select capDecrease,isinsMic,rightUsingInfo,mbr " +
					" from RuInfoCapDecrease capDecrease,RightUsingInfo rightUsingInfo,IsinsMic isinsMic ,Member mbr,MbrIssueClass micl " +
					" where capDecrease.ruRefOid = rightUsingInfo.objid and rightUsingInfo.isinMicOid = isinsMic.objid " +
					" and isinsMic.isin.mbrIdOid = mbr.objid " +
					" and micl.member.objid = mbr.objid " +
					" and micl.test = 'N' " +
					" and rightUsingInfo.opStat in ('ON','OL','OK')";

			if (StringUtils.isNotEmpty(memberId))
				hqlQuery += " and mbr.mbrId=:memberId ";
			if (StringUtils.isNotEmpty(transDate) && StringUtils.isNotEmpty(transEndDate))
				hqlQuery += " and rightUsingInfo.transDate between :transDate and :transEndDate";

			Query<?> query = session.createQuery(hqlQuery);

			if (StringUtils.isNotEmpty(memberId))
				query.setParameter("memberId", memberId);
			if (StringUtils.isNotEmpty(transDate) && StringUtils.isNotEmpty(transEndDate)) {
				query.setParameter("transDate", MKKDateTimeUtil.parseMKKDateFormattedString(transDate));
				query.setParameter("transEndDate", MKKDateTimeUtil.parseMKKDateFormattedString(transEndDate));
			}

			List list = query.list();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				RuInfoCapDecrease capDecrease = (RuInfoCapDecrease) row[0];
				IsinsMic isinsMic = (IsinsMic) row[1];
				RightUsingInfo rightUsingInfo = (RightUsingInfo) row[2];
				Member member = (Member) row[3];
				out.put("RU_INFO_CAP_DEC", index, "ISIN_DESC", isinsMic.getIsin().getIsinDesc());
				out.put("RU_INFO_CAP_DEC", index, "ISIN", isinsMic.getIsin().getIsin());
				out.put("RU_INFO_CAP_DEC", index, "EXCH_CODE", isinsMic.getExchCode());
				out.put("RU_INFO_CAP_DEC", index, "GROUP_CODE", isinsMic.getGroupCode());
				out.put("RU_INFO_CAP_DEC", index, "TRANS_DATE", new MKKDateTime(rightUsingInfo.getTransDate()).toString());
				out.put("RU_INFO_CAP_DEC", index, "CAP_DEC_RATIO", capDecrease.getCapDecRatio());
				out.put("RU_INFO_CAP_DEC", index, "CAP_DEC_AMOUNT", capDecrease.getCapDecAmount());
				out.put("RU_INFO_CAP_DEC", index, "MBR_ID", member.getMbrId());
				out.put("RU_INFO_CAP_DEC", index, "MBR_TITLE", member.getTitle());
				index++;
			}

			return out;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static void controlBankAccNo(String iban) throws KSPException {
		SP ibanSP = new SP();
		ibanSP.setServiceName(MksServiceEnum.COMMONS_VALIDATE_IBAN);
		ibanSP.put("IBAN", iban);
		ServiceExecuter.execute(ibanSP);
	}

	public static SP findAccountRelatedPlListForRcvAcc(String rcvAccOid, String isinMicOid, String addDefCodeOid) throws KSPException {

		SP spSendParams = new SP();

		spSendParams.setServiceName(MksServiceEnum.MKK_RT_PLBALANCE_BY_ADD_DEF_CODE_OID);

		spSendParams.put("RCV_CSD_ACC_ID_OID", rcvAccOid);
		spSendParams.put("ISIN_MIC_OID", isinMicOid);
		spSendParams.put("SEC_ADD_DEF_OID", addDefCodeOid);

		return ServiceExecuter.execute(spSendParams);

	}

	/**
	 * SERVICE_NAME: HK_HAS_ACCOUNT_BLOCKED_DIVIDEND
	 * 
	 * Hesabın blokeli temettü alacağı olup olmadığını döner. Hacizli hesapları sorgulamak için SP'ye HAS_DISTRESS parametresi eklemek gerekmektedir.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK_HAS_ACCOUNT_BLOCKED_DIVIDEND)
	public SP hasAccountBlockedDividend(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String csdAccIdOid = spIn.getAsString("CSD_ACC_ID_OID");
			String mbrIdOid = spIn.getAsString("MBR_ID_OID");
			String isinMicOid = spIn.getAsString("ISIN_MIC_OID");
			String addDefOid = spIn.getAsString("ADD_DEF_OID");
			boolean hasDistress = spIn.existsKey("HAS_DISTRESS") ? true : false;

			String querySql = "from RightUsers ru " +
					"where ru.accIdOid = :csdAccIdOid " +
					"and ru.mbrIdOid = :mbrIdOid " +
					"and ru.opType in ('15','16','17') " +
					"and ru.opStat not in ('OK','IP') " +
					"and ru.isinMicOid =:isinMicOid ";
			if (hasDistress)
				querySql += "and ru.mkkDistFlag = 'T' ";

			Query<?> query = session.createQuery("select ru " + querySql + "and ru.addDefOid =:addDefOid ");
			query.setParameter("csdAccIdOid", csdAccIdOid);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefOid", addDefOid);
			if (query.list().size() > 0) {
				Query<?> query2 = session.createQuery("select ru.ruRefOid, sum(ru.ruBalance) " + querySql + "group by ru.ruRefOid");
				query2.setParameter("csdAccIdOid", csdAccIdOid);
				query2.setParameter("mbrIdOid", mbrIdOid);
				query2.setParameter("isinMicOid", isinMicOid);
				int index = 0;
				Iterator it = query2.iterate();
				if (it.hasNext()) {
					while (it.hasNext()) {
						Object obj[] = (Object[]) it.next();
						RightUsingInfo ruInfo = session.get(RightUsingInfo.class, obj[0].toString());
						spOut.put("HAS_DIVIDEND", true);
						spOut.put("TABLE", index, "RU_REF_NO", ruInfo.getRefNo());
						spOut.put("TABLE", index, "AMOUNT", obj[1].toString());
						index++;
					}
				}
				else
					spOut.put("HAS_DIVIDEND", false);
			}
			else
				spOut.put("HAS_DIVIDEND", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public final static SP controlAndProcessLimits(String mbrIdOid, BigDecimal amount, String isinMicOid, UnusedShareDels cancelAllotment,
			String islem, String msgIdOid, String lmtIssueSubLimitSpanRefNo) throws KSPException {
		SP outBag = new SP();
		try {
			/**
			 * Kıymet sınıfı bilgisi bulunur.
			 */
			Session session = HibernateUtil.getSession();

			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secClassSP.put("ISIN_MIC_OID", isinMicOid);
			secClassSP = ServiceExecuter.execute(secClassSP);
			String secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put("ISIN_MIC_OID", isinMicOid);
			isinSP = ServiceExecuter.execute(isinSP);
			Isin isin = session.get(Isin.class, isinSP.getAsString("ISIN_OID"));
			BigDecimal capitalDecrease = amount;
			boolean isSaleTypeExist = false;
			if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
					|| KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode) ||
					KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {
				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
					String borsaIslemSirasi = RightUsingUtil.getDefinedOSTDesc(isin.getObjid());
					if (StringUtils.isBlank(borsaIslemSirasi)) {
						throw new KSPException(ErrorConstants.H209_errorCode, "Kıymet bilgileri dolu olmalıdır!");
					}
				}

				if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, secClassCode)) {
					String borsaIslemSirasi = RightUsingUtil.getDefinedOSTDesc(isin.getObjid());
					if (StringUtils.isBlank(borsaIslemSirasi)) {
						throw new KSPException(ErrorConstants.H209_errorCode, "Kıymet bilgileri dolu olmalıdır!");
					}
				}

				/**
				 * İhraççı, Kıymet grubu bazında ON durumunda kıymet türünü içeren kayıtlar aranır.
				 */
				String queryStr = "select issueLim from LmtIssueLimit issueLim " +
						"where issueLim.opStat =:opStat and issueLim.salePlace =:salePlace  " +
						"and issueLim.issuerMbrOid =:mbrIdOid ";

				Query<?> query = session.createQuery(queryStr);

				query.setParameter("opStat", RightUsingConstants.ONAY);
				query.setParameter("mbrIdOid", mbrIdOid);
				query.setParameter("salePlace", isin.getSalePlace());

				List issueLimList = query.list();
				boolean secTypeFound = false;
				for (int i = 0; i < issueLimList.size(); i++) {
					LmtIssueLimit issueLim = (LmtIssueLimit) issueLimList.get(i);
					Set secGroupItems = issueLim.getSecGroup().getSecGroupItems();
					Iterator it = secGroupItems.iterator();
					LmtSecGroupItem item = null;
					SecType secType = null;
					while (it.hasNext()) {
						item = (LmtSecGroupItem) it.next();
						secType = session.get(SecType.class, item.getSecTypeOid());
						if (StringUtils.equals(secType.getSecTypeCode(), isin.getDetClassCode())) {
							secTypeFound = true;
							if (issueLim.getSaleType() != null && StringUtils.contains(issueLim.getSaleType(), isin.getSatisSekli())
									&& StringUtils.contains(issueLim.getSalePlace(), isin.getSalePlace())) {
								isSaleTypeExist = true;
								break;
							}
						}
						HibernateUtil.evict(secType);
						HibernateUtil.evict(item);
					}
					HibernateUtil.evict(issueLim);
				}
				if (!(secTypeFound && isSaleTypeExist))
					throw new KSPException(ErrorConstants.H203_errorCode,
							"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait kayıt olmalıdır!");

				/**
				 * Kriterlere tarih bilgisi de eklenerek kayıtlar tekrar çekilir.
				 */
				String strQry = "select issueLim from LmtIssueLimit issueLim " +
						"where issueLim.opStat =:opStat and issueLim.issuerMbrOid =:mbrIdOid " +
						"and to_date(:processDate,'YYYYMMDD' ) >= issueLim.startDate and to_date(:processDate,'YYYYMMDD' ) <= issueLim.endDate " +
						"and issueLim.amount<>issueLim.remainder and issueLim.salePlace =:salePlace ";

				strQry = strQry + " order by issueLim.endDate desc,issueLim.issueLimitNo desc";

				Query qry = session.createQuery(strQry);
				qry.setParameter("processDate", new MKKDateTime(true).toDateString());
				qry.setParameter("opStat", RightUsingConstants.ONAY);
				qry.setParameter("mbrIdOid", mbrIdOid);
				qry.setParameter("salePlace", isin.getSalePlace());

				List limitIter = qry.list();
				// BigDecimal totalUsedIssueLimit = new BigDecimal(0);

				/**
				 * SATIS_LIMIT tablosunda bulunan kayıtlardan kıymet türü arz edilen kıymet türüne eşit olan kayıtlar tutulur.
				 */
				List issueLmtList = new ArrayList();
				if (limitIter.size() > 0) {
					for (int i = 0; i < limitIter.size(); i++) {
						LmtIssueLimit limit = (LmtIssueLimit) limitIter.get(i);
						Set secGroupItem = limit.getSecGroup().getSecGroupItems();
						Iterator iter = secGroupItem.iterator();
						LmtSecGroupItem groupItem = null;
						boolean hasSecGroup = false;
						isSaleTypeExist = false;
						while (iter.hasNext()) {
							groupItem = (LmtSecGroupItem) iter.next();
							SecType secTypes = session.get(SecType.class, groupItem.getSecTypeOid());
							if (StringUtils.equals(secTypes.getSecTypeCode(), isin.getDetClassCode())) {
								hasSecGroup = true;
								if (limit.getSaleType() != null && StringUtils.contains(limit.getSaleType(), isin.getSatisSekli())
										&& StringUtils.contains(limit.getSalePlace(), isin.getSalePlace())) {
									isSaleTypeExist = true;
									break;
								}
							}
							HibernateUtil.evict(secTypes);
							HibernateUtil.evict(groupItem);
						}

						/**
						 * Kullanılan ihraç limiti hesaplanır.
						 */
						if (hasSecGroup && isSaleTypeExist) {
							/**
							 * Kıymet sınıfı OST ise ve İhraç limitinin satış limit kaydı yoksa listeye eklenmez.
							 */
							// totalUsedIssueLimit =
							// totalUsedIssueLimit.add(limit.getAmount().subtract(limit.getRemainder()).subtract(null
							// == limit.getCanceledRemainder()? new
							// BigDecimal(0) : limit.getCanceledRemainder()));
							if (KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode))
								issueLmtList.add(limit);
							else if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)
									|| KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {
								issueLmtList.add(limit);
							}

							if (limit.getCurrCodeOid().equals(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"))) {
								if (limit.getAmount().subtract(limit.getRemainder()).compareTo(amount) < 0)
									throw new KSPException(ErrorConstants.TM752_errorCode,
											"İhraç limit tablosunda işlem için yeterli limit olmalıdır!");

							}
							else if (!(CacheHelper.getCacheByOid(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), Currency.class))
									.getCurrencyCode().equals(KSPConstants.CURR_CODE_TRY)
									&& (CacheHelper.getCacheByOid(limit.getCurrCodeOid(), Currency.class)).getCurrencyCode()
											.equals(KSPConstants.CURR_CODE_TRY)) {
								if (limit.getAmount().subtract(limit.getRemainder()).compareTo(amount.multiply(isin.getIhracDovizKuru())) < 0)
									throw new KSPException(ErrorConstants.TM752_errorCode,
											"İhraç limit tablosunda işlem için yeterli limit olmalıdır!");

							}
							else if ((CacheHelper.getCacheByOid(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), Currency.class))
									.getCurrencyCode().equals(KSPConstants.CURR_CODE_TRY)
									&& !(CacheHelper.getCacheByOid(limit.getCurrCodeOid(), Currency.class)).getCurrencyCode()
											.equals(KSPConstants.CURR_CODE_TRY)) {

								Query<?> queryDate = session.createQuery(
										"select pf.currDate from PublicOfferNotification pf where pf.isinMicOid = :isinMicOid and pf.stateCode=:stateCode order by pf.processDate desc  ");
								queryDate.setParameter("isinMicOid", isinMicOid);
								queryDate.setParameter("stateCode", "KO");

								MKKDateTime currDate = new MKKDateTime(MKKDateTimeUtil.parseOracleDateTimeFormattedString(queryDate.list().get(0).toString()));

								ExchangeRate exchangeRateForLimit = getExchangeRateList(limit.getCurrCodeOid(), currDate.toString());

								BigDecimal currRateLimit = exchangeRateForLimit.getBanknoteSelling();

								BigDecimal amountEnd = amount.divide(currRateLimit, 2, BigDecimal.ROUND_DOWN);

								if (limit.getAmount().subtract(limit.getRemainder()).subtract(limit.getCanceledRemainder()).compareTo(amountEnd) < 0)
									throw new KSPException(ErrorConstants.TM752_errorCode,
											"İhraç limit tablosunda işlem için yeterli limit olmalıdır!");

							}
							else if (!(CacheHelper.getCacheByOid(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), Currency.class))
									.getCurrencyCode().equals(KSPConstants.CURR_CODE_TRY)
									&& !(CacheHelper.getCacheByOid(limit.getCurrCodeOid(), Currency.class)).getCurrencyCode()
											.equals(KSPConstants.CURR_CODE_TRY)
									&& !limit.getCurrCodeOid().equals(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"))) {

								Query<?> queryDate = session.createQuery(
										"select pf.currDate from PublicOfferNotification pf where pf.isinMicOid = :isinMicOid and pf.stateCode=:stateCode order by pf.processDate desc  ");
								queryDate.setParameter("isinMicOid", isinMicOid);
								queryDate.setParameter("stateCode", "KO");

								MKKDateTime currDate = new MKKDateTime(MKKDateTimeUtil.parseOracleDateTimeFormattedString(queryDate.list().get(0).toString()));

								ExchangeRate exchangeRateForLimit = ((ExchangeRate) getExchangeRateList(limit.getCurrCodeOid(), currDate.toString()));
								ExchangeRate exchangeRateForIsin = ((ExchangeRate) getExchangeRateList(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), currDate.toString()));
								BigDecimal currRateLimit = exchangeRateForLimit.getForexSelling().add(exchangeRateForLimit.getForexBuying());
								BigDecimal currRateIsin = exchangeRateForIsin.getForexSelling().add(exchangeRateForIsin.getForexBuying());

								BigDecimal caprazKur = currRateIsin.divide(currRateLimit, 4, BigDecimal.ROUND_HALF_UP);
								BigDecimal amountEnd = (amount.multiply(caprazKur)).setScale(2, BigDecimal.ROUND_DOWN);

								if (limit.getAmount().subtract(limit.getRemainder()).compareTo(amountEnd) < 0)
									throw new KSPException(ErrorConstants.TM752_errorCode,
											"İhraç limit tablosunda işlem için yeterli limit olmalıdır!");
							}
						}
						HibernateUtil.evict(limit);
					}

					/*
					 * if(totalUsedIssueLimit.compareTo(amount)<0) throw new KSPException(ErrorConstants.TM752_errorCode, "İhraç limit tablosunda iptal işlemi için yeterli limit olmalıdır!" );
					 */

					if (islem.equals(RightUsingConstants.ONAY)) {

						if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
							
								/**
							 * İptal adedi tamamlanıncaya kadar kalan ihraç limiti değeri artırılır.
							 */
							
							LmtIssueSubLimit lmtIssueSubLimitForVarant = getLmtIssueSubLimit(issueLmtList, lmtIssueSubLimitSpanRefNo);
							
							if(lmtIssueSubLimitForVarant!=null) {
								
								BigDecimal diff = new BigDecimal(0);							
								LmtIssueLimit issueLim = lmtIssueSubLimitForVarant.getLmtIssueLimit();
								diff = issueLim.getAmount().subtract(issueLim.getRemainder()).subtract(issueLim.getCanceledRemainder());
								if (diff.compareTo(amount) >= 0)
									diff = amount;
								amount = amount.subtract(diff);
								issueLim.setRemainder(issueLim.getRemainder().add(diff));
								session.update(issueLim);
								
								BigDecimal amountForSubLimit = lmtIssueSubLimitForVarant.getSubLimitRemainder().add(diff);
								lmtIssueSubLimitForVarant.setSubLimitRemainder(amountForSubLimit);
								session.save(lmtIssueSubLimitForVarant);	

								LmtOperation lmtOp = new LmtOperation();
								lmtOp.setAmount(diff);
								lmtOp.setIsinMicOid(isinMicOid);
								lmtOp.setIssueLimit(issueLim);
								lmtOp.setMsgIdOid(msgIdOid);
								lmtOp.setOpDate(new MKKDateTime().getDateTime());
								session.save(lmtOp);
								
								updatePublicOfferNotificationAmount(isinMicOid, diff);

							}
							
						}
						else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
								|| secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

							BigDecimal diff = new BigDecimal(0);
							BigDecimal diffOp = amount;
							for (int i = 0; i < issueLmtList.size(); i++) {
								LmtIssueLimit issueLim = (LmtIssueLimit) issueLmtList.get(i);

								diff = issueLim.getAmount().subtract(issueLim.getRemainder()).subtract(issueLim.getCanceledRemainder());

								if (issueLim.getCurrCodeOid().equals(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"))) {
									if (diff.compareTo(amount) >= 0) {
										diff = amount;
										amount = amount.subtract(diff);
									}
									else {
										amount = amount.subtract(diff);
										diff = amount;
									}
								}
								else if ((!(CacheHelper.getCacheByOid(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), Currency.class))
										.getCurrencyCode().equals(KSPConstants.CURR_CODE_TRY)
										&& (CacheHelper.getCacheByOid(issueLim.getCurrCodeOid(), Currency.class)).getCurrencyCode()
												.equals(KSPConstants.CURR_CODE_TRY))) {
									amount = (amount.multiply(isin.getIhracDovizKuru())).setScale(2, BigDecimal.ROUND_DOWN);
									if (diff.compareTo(amount) >= 0) {
										diff = amount;
										amount = amount.subtract(diff);
									}
									else {
										amount = amount.subtract(diff);
										diff = amount;
									}
								}
								else if ((CacheHelper.getCacheByOid(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), Currency.class))
										.getCurrencyCode().equals(KSPConstants.CURR_CODE_TRY)
										&& !(CacheHelper.getCacheByOid(issueLim.getCurrCodeOid(), Currency.class)).getCurrencyCode()
												.equals(KSPConstants.CURR_CODE_TRY)) {

									Query<?> queryDate = session.createQuery(
											"select pf.currDate from PublicOfferNotification pf where pf.isinMicOid = :isinMicOid and pf.stateCode=:stateCode order by pf.processDate desc  ");
									queryDate.setParameter("isinMicOid", isinMicOid);
									queryDate.setParameter("stateCode", "KO");

									MKKDateTime currDate = new MKKDateTime(MKKDateTimeUtil.parseOracleDateTimeFormattedString(queryDate.list().get(0).toString()));

									ExchangeRate exchangeRateForLimit = ((ExchangeRate) getExchangeRateList(issueLim.getCurrCodeOid(), currDate.toString()));
									BigDecimal currRateLimit = exchangeRateForLimit.getBanknoteSelling();

									BigDecimal amountEnd = amount.divide(currRateLimit, 2, BigDecimal.ROUND_DOWN);

									amount = amountEnd;

									if (diff.compareTo(amount) >= 0) {
										diff = amount;
										amount = amount.subtract(diff);
									}
									else {
										amount = amount.subtract(diff);
										diff = amount;
									}

								}
								else if (!(CacheHelper.getCacheByOid(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), Currency.class))
										.getCurrencyCode().equals(KSPConstants.CURR_CODE_TRY)
										&& !(CacheHelper.getCacheByOid(issueLim.getCurrCodeOid(), Currency.class)).getCurrencyCode()
												.equals(KSPConstants.CURR_CODE_TRY)
										&& !issueLim.getCurrCodeOid().equals(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"))) {

									Query<?> queryDate = session.createQuery(
											"select pf.currDate from PublicOfferNotification pf where pf.isinMicOid = :isinMicOid and pf.stateCode=:stateCode order by pf.processDate desc  ");
									queryDate.setParameter("isinMicOid", isinMicOid);
									queryDate.setParameter("stateCode", "KO");

									MKKDateTime currDate = new MKKDateTime(MKKDateTimeUtil.parseOracleDateTimeFormattedString(queryDate.list().get(0).toString()));

									ExchangeRate exchangeRateForLimit = ((ExchangeRate) getExchangeRateList(issueLim.getCurrCodeOid(), currDate.toString()));
									ExchangeRate exchangeRateForIsin = ((ExchangeRate) getExchangeRateList(getIsinMicFromOid(isinMicOid).getAsString("CURR_CODE_OID"), currDate.toString()));

									BigDecimal currRateLimit = exchangeRateForLimit.getForexSelling().add(exchangeRateForLimit.getForexBuying());
									BigDecimal currRateIsin = exchangeRateForIsin.getForexSelling().add(exchangeRateForIsin.getForexBuying());

									BigDecimal caprazKur = currRateIsin.divide(currRateLimit, 4, BigDecimal.ROUND_HALF_UP);
									BigDecimal amountEnd = (amount.multiply(caprazKur)).setScale(2, BigDecimal.ROUND_DOWN);
									;

									amount = amountEnd;
									if (diff.compareTo(amount) >= 0) {
										diff = amount;
										amount = amount.subtract(diff);
									}
									else {
										amount = amount.subtract(diff);
										diff = amount;
									}

								}

								issueLim.setRemainder(issueLim.getRemainder().add(diff));

								session.update(issueLim);
								session.flush();
								LmtOperation lmtOp = new LmtOperation();
								lmtOp.setAmount(diffOp);
								lmtOp.setIsinMicOid(isinMicOid);
								lmtOp.setIssueLimit(issueLim);
								lmtOp.setMsgIdOid(msgIdOid);
								lmtOp.setOpDate(new MKKDateTime().getDateTime());
								session.save(lmtOp);
								session.flush();

								if (amount.compareTo(new BigDecimal(0)) == 0)
									break;
								else
									continue;
							}
						}

					}
				}
				else
					throw new KSPException(ErrorConstants.TM751_errorCode,
							"İhraç limit tablosunda ilgili ihraçcı ve kıymet grubuna ait uygun limit başlangıç ve bitiş tarihleri arasında kayıt olmalıdır!");
			}
			if (islem.equals(RightUsingConstants.ONAY)) {
				SP isinLogSP = new SP();
				isinLogSP.put("ISIN_MIC_OID", isinMicOid);
				isinLogSP.put("MSG_ID_OID", msgIdOid);
				isinLogSP.put("LOG_FIELD_NAME", "CAPITAL");
				isinLogSP.put("OLD_VALUE", isin.getCapital().toString());
				isinLogSP.put("NEW_VALUE", (isin.getCapital().subtract(capitalDecrease)).toString());
				isinLogSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
				ServiceExecuter.execute(isinLogSP);

				if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)){
					isin.setCapital(isin.getCapital().subtract(capitalDecrease));
					session.update(isin);
				}		
			}
			session.flush();
			HibernateUtil.evict(isin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outBag;
	}

	/**
	 * isinOid si verilen OSTDesc kaydının borsa işlem sırası bilgisini döner.
	 * 
	 * @param isinOid
	 * @return String borsaIslemSirasi
	 * @throws Exception
	 */
	public final static String getDefinedOSTDesc(String isinOid) throws KSPException {
		String borsaIslemSirasi = "";
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ostDesc.borsaIslemSirasi from OSTDesc ostDesc where ostDesc.isinOid =:isinOid and ostDesc.opStat='ON' order by ostDesc.opDate desc");
			query.setParameter("isinOid", isinOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				borsaIslemSirasi = (String) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return borsaIslemSirasi;
	}

	/**
	 * isinOid si verilen VDMKDesc kaydının borsa işlem sırası bilgisini döner.
	 * 
	 * @param isinOid
	 * @return String borsaIslemSirasi
	 * @throws Exception
	 */
	public final static String getDefinedVDMKDesc(String isinOid) throws KSPException {
		String borsaIslemSirasi = "";
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select vdmkDesc.borsaIslemSirasi from VDMKDesc vdmkDesc where vdmkDesc.isinOid =:isinOid and vdmkDesc.opStat='ON' and vdmkDesc.opType = 'A' ");
			query.setParameter("isinOid", isinOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				borsaIslemSirasi = (String) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return borsaIslemSirasi;
	}

	private static final SP getIsin(String isinCode, String isinOid) throws KSPException {
		SP tmpSP = new SP();
		SP tmpSPOut = null;
		try {
			if (!("".equals(isinCode)))
				tmpSP.put("ISIN", isinCode);
			else
				tmpSP.put("ISIN_OID", isinOid);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			tmpSPOut = ServiceExecuter.execute(tmpSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return tmpSPOut;
	}

	public static final SP getGroupCode(String groupCode) throws KSPException {
		SP tmpSP = new SP();
		SP tmpSPOut = null;
		try {
			tmpSP.put("CODE", groupCode);
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISINMIC_GROUP_CODE);
			tmpSPOut = ServiceExecuter.execute(tmpSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return tmpSPOut;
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
	public static String validateAccount(String userType, String msgType, String msgFunction, String MemberID, String AccNo, String SendReceive)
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
	public static String validateMember(String userType, String memberID, String msgType, String msgFunction, String MicCode, String sendReceive)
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
	 * OR42 Ek Tanım Geçerlilik kontrolü yapar.
	 * 
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @param addDefCode
	 * @param senderReceiver
	 * @param mbrOid
	 * @return
	 * @throws KSPException
	 */
	public static String validateAddDefCode(String userType, String msgType, String msgFunction, String addDefCode, String senderReceiver,
			String mbrOid) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.put("ADD_DEF_CODE", addDefCode);
		tmpSP.put("USER_TYPE", userType);
		tmpSP.put("MSG_TYPE", msgType);
		tmpSP.put("MSG_FUNCTION", msgFunction);
		tmpSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		tmpSP.put("SENDER_RECEIVER", senderReceiver);
		tmpSP.put("MBR_OID", mbrOid);

		return ServiceExecuter.execute(tmpSP).getAsString("ADD_DEF_CODE_OID");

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
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Verilen isinMicOid'nin ISIN bilgisini döner.
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static String getIsinFromIsinMicOid(String isinMicOid) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(isinSP).getAsString("ISIN");
	}

	/**
	 * Verilen isin icin MbrIDOid bilgisini döner.
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static String getIsinMbrIdOidFromIsin(String isin) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN", isin);
		return ServiceExecuter.execute(isinSP).getAsString("MBR_ID_OID");
	}

	/**
	 * Verilen isinMicOid'nin ISIN bilgisini döner.
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getIsinInfFromIsinMicOid(String isinMicOid) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		isinSP.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(isinSP);
	}

	/**
	 * isinMicOid si verilen kıymetin varsa CrossListingIsin kaydını döner.
	 * 
	 * @param isinMicOid
	 * @return CrossListingIsin
	 * @throws Exception
	 */
	private final static CrossListingIsin getCrossListingIsin(String isinMicOid) throws KSPException {
		CrossListingIsin cli = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select cli from CrossListingIsin cli where cli.isinMicOid =:isinMicOid");
			query.setParameter("isinMicOid", isinMicOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				cli = (CrossListingIsin) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return cli;
	}

	/**
	 * Cash modulunden aldigi servisi kullanarak: bir uyenin gonderilen subedeki gonderilen banka hesap numarasindaki bakiyesini doner
	 * 
	 * @param String branchOid
	 * @param String bankAccNo
	 * @param String issuerMbrIdOid
	 * @param String mbrIdOid
	 * @return BigDecimal balance (kayitli bir balance yok ise 0(SIFIR) doner)
	 * @throws KSPException
	 */
	public static BigDecimal getCashAmount(String branchOid, String bankAccNo, String mbrIdOid, String currCodeOid) throws KSPException {
		SP cashSp = new SP();
		cashSp.setServiceName(MksServiceEnum.CASH_GET_CORRBANK_ACC_BALANCE);
		cashSp.put("MBR_ID_OID", mbrIdOid);
		cashSp.put("BANK_BRANCH_CODE_OID", branchOid);
		cashSp.put("ACCOUNT_NO", bankAccNo);
		if (StringUtils.isBlank(currCodeOid))
			cashSp.put("CURR_CODE_OID", RightUsingUtil.getCurrencyOid(RightUsingConstants.defaultCurrency4HK24));
		else
			cashSp.put("CURR_CODE_OID", currCodeOid);
		SP cashReturnSp = ServiceExecuter.execute(cashSp);
		if (cashReturnSp.existsKey("BALANCE"))
			return cashReturnSp.get("BALANCE").toBigDecimal();

		return new BigDecimal("0");
	}

	public static String getSettlementDate(String direction, String exchTranDate, String marketCodeOid, int dateCount)
			throws Exception {
		String settlementDate;
		try {
			SP calenderSP = new SP();
			calenderSP.setServiceName(MksServiceEnum.COMMON_GET_EXCHANGE_DATE_NDAY_BEFORE_AFTER);
			calenderSP.put("DIRECTION", direction);
			calenderSP.put("EXCH_TRAN_DATE", exchTranDate);
			calenderSP.put("MARKET_CODE_OID", marketCodeOid);
			calenderSP.put("NDAY", dateCount);
			calenderSP = ServiceExecuter.execute(calenderSP);

			settlementDate = calenderSP.getAsString("EXCH_TRAN_DATE");
			return settlementDate;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP secRuInfoLogger(Object objectOld, Object objectNew, String name, String updatedRowObjid, String msgIdOid, String ruRefNo)
			throws KSPException {

		SP updateSP = new SP();
		String newValue = null;
		String oldValue = null;
		RightUsingInfo rightUsingInfoObjOld = null;
		RightUsingInfo rightUsingInfoObjNew = null;
		RuInfoWithPrice ruInfoWithPriceObjOld = null;
		RuInfoWithPrice ruInfoWithPriceObjNew = null;
		RuInfoWOPrice ruInfoWOPriceObjOld = null;
		RuInfoWOPrice ruInfoWOPriceObjNew = null;
		RuInfoCapDecrease ruInfoCapDecreaseObjOld = null;
		RuInfoCapDecrease ruInfoCapDecreaseObjNew = null;
		RuInfoDivident ruInfoDividentObjOld = null;
		RuInfoDivident ruInfoDividentObjNew = null;
		SecRuSqueezeOut secRuSqueezeOutObjOld = null;
		SecRuSqueezeOut secRuSqueezeOutObjNew = null;

		try {

			Session session = HibernateUtil.getSession();

			String rightUsingInfo = RightUsingInfo.class.getName();
			String ruInfoWithPrice = RuInfoWithPrice.class.getName();
			String ruInfoWOPrice = RuInfoWOPrice.class.getName();
			String ruInfoCapDecrease = RuInfoCapDecrease.class.getName();
			String ruInfoDivident = RuInfoDivident.class.getName();
			String secRuSqueezeOut = SecRuSqueezeOut.class.getName();

			Field[] fields = null;

			if (StringUtils.contains(name, rightUsingInfo)) {
				fields = ((RightUsingInfo) objectOld).getClass().getDeclaredFields();
				rightUsingInfoObjOld = (RightUsingInfo) objectOld;
				rightUsingInfoObjNew = (RightUsingInfo) objectNew;
			}
			else if (StringUtils.contains(name, ruInfoWithPrice)) {
				fields = ((RuInfoWithPrice) objectOld).getClass().getDeclaredFields();
				ruInfoWithPriceObjOld = (RuInfoWithPrice) objectOld;
				ruInfoWithPriceObjNew = (RuInfoWithPrice) objectNew;
			}
			else if (StringUtils.contains(name, ruInfoWOPrice)) {
				fields = ((RuInfoWOPrice) objectOld).getClass().getDeclaredFields();
				ruInfoWOPriceObjOld = (RuInfoWOPrice) objectOld;
				ruInfoWOPriceObjNew = (RuInfoWOPrice) objectNew;
			}
			else if (StringUtils.contains(name, ruInfoCapDecrease)) {
				fields = ((RuInfoCapDecrease) objectOld).getClass().getDeclaredFields();
				ruInfoCapDecreaseObjOld = (RuInfoCapDecrease) objectOld;
				ruInfoCapDecreaseObjNew = (RuInfoCapDecrease) objectNew;
			}
			else if (StringUtils.contains(name, ruInfoDivident)) {
				fields = ((RuInfoDivident) objectOld).getClass().getDeclaredFields();
				ruInfoDividentObjOld = (RuInfoDivident) objectOld;
				ruInfoDividentObjNew = (RuInfoDivident) objectNew;
			}
			else if (StringUtils.contains(name, secRuSqueezeOut)) {
				fields = ((SecRuSqueezeOut) objectOld).getClass().getDeclaredFields();
				secRuSqueezeOutObjOld = (SecRuSqueezeOut) objectOld;
				secRuSqueezeOutObjNew = (SecRuSqueezeOut) objectNew;
			}

			if (fields != null) {
				int index = 0;
				for (int i = 0; i < fields.length; i++) {
					if ((name.equals(rightUsingInfo)
							&& !StringUtils.equals(oldValue = StringUtils.trimToEmpty((rightUsingInfoObjOld.getByColumnName(fields[i].getName()))),
									newValue = StringUtils.trimToEmpty((rightUsingInfoObjNew.getByColumnName(fields[i].getName())))))
							|| (name.equals(ruInfoWithPrice) && !StringUtils.equals(
									oldValue = StringUtils.trimToEmpty((ruInfoWithPriceObjOld.getByColumnName(fields[i].getName()))),
									newValue = StringUtils.trimToEmpty((ruInfoWithPriceObjNew.getByColumnName(fields[i].getName())))))
							|| (name.equals(ruInfoWOPrice) && !StringUtils.equals(
									oldValue = StringUtils.trimToEmpty((ruInfoWOPriceObjOld.getByColumnName(fields[i].getName()))),
									newValue = StringUtils.trimToEmpty((ruInfoWOPriceObjNew.getByColumnName(fields[i].getName())))))
							|| (name.equals(ruInfoCapDecrease) && !StringUtils.equals(
									oldValue = StringUtils.trimToEmpty((ruInfoCapDecreaseObjOld.getByColumnName(fields[i].getName()))),
									newValue = StringUtils.trimToEmpty((ruInfoCapDecreaseObjNew.getByColumnName(fields[i].getName())))))
							|| (name.equals(ruInfoDivident) && !StringUtils.equals(
									oldValue = StringUtils.trimToEmpty((ruInfoDividentObjOld.getByColumnName(fields[i].getName()))),
									newValue = StringUtils.trimToEmpty((ruInfoDividentObjNew.getByColumnName(fields[i].getName())))))
							|| (name.equals(secRuSqueezeOut) && !StringUtils.equals(
									oldValue = StringUtils.trimToEmpty((secRuSqueezeOutObjOld.getByColumnName(fields[i].getName()))),
									newValue = StringUtils.trimToEmpty((secRuSqueezeOutObjNew.getByColumnName(fields[i].getName())))))) {
						SecRuInfoLogDetail scl = new SecRuInfoLogDetail();
						scl.setEntityName(StringUtils.substringAfterLast(name, "."));
						scl.setMsgIdOid(msgIdOid);
						scl.setOldValue(oldValue);
						scl.setNewValue(newValue);
						scl.setRuRefNo(ruRefNo);
						scl.setUpdatedField(fields[i].getName());
						scl.setUpdatedRowOid(updatedRowObjid);
						scl.setLogDate(new MKKDateTime().getDateTime());
						session.save(scl);
						session.flush();

						updateSP.put("DEGISEN_ALAN", index++, scl.getUpdatedField(), scl.getOldValue() + "|" + scl.getNewValue());
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return updateSP;
	}

	public static HashMap getRuInfoDetail(String ruInfoOid) throws KSPException {

		Query<?> query = null;
		List list = null;
		HashMap rUserMap = new HashMap();

		try {

			Session session = HibernateUtil.getSession();
			query = session.createQuery("select ruInfoWithPrice from RuInfoWithPrice ruInfoWithPrice where ruInfoWithPrice.ruRefOid = :objid ");
			query.setParameter("objid", ruInfoOid);
			list = query.list();
			if (list.size() > 0) {
				rUserMap.put("RuInfoWithPrice", (RuInfoWithPrice) (list.get(0)));
			}
			else {
				rUserMap.put("RuInfoWithPrice", null);

			}

			query = session.createQuery("select ruInfoWOPrice  from RuInfoWOPrice ruInfoWOPrice where " +
					" ruInfoWOPrice.ruRefOid = :objid and ruInfoWOPrice.temettuRuRatio is not null and ruInfoWOPrice.otherRuRatio is null ");
			query.setParameter("objid", ruInfoOid);
			list = query.list();
			if (list.size() > 0) {
				rUserMap.put("RuInfoWOPrice", (RuInfoWOPrice) (list.get(0)));
			}
			else {
				rUserMap.put("RuInfoWOPrice", null);

			}

			query = session.createQuery("select ruInfoWOPrice  from RuInfoWOPrice ruInfoWOPrice where " +
					" ruInfoWOPrice.ruRefOid = :objid and ruInfoWOPrice.otherRuRatio is not null and ruInfoWOPrice.temettuRuRatio is null ");
			query.setParameter("objid", ruInfoOid);
			list = query.list();
			if (list.size() > 0) {
				rUserMap.put("RuInfoWOPriceII", (RuInfoWOPrice) (list.get(0)));
			}
			else {
				rUserMap.put("RuInfoWOPriceII", null);
			}

			query = session
					.createQuery("select ruInfoCapDecrease  from  RuInfoCapDecrease ruInfoCapDecrease where ruInfoCapDecrease.ruRefOid = :objid  ");
			query.setParameter("objid", ruInfoOid);
			list = query.list();
			if (list.size() > 0) {
				rUserMap.put("RuInfoCapDecrease", (RuInfoCapDecrease) (list.get(0)));
			}
			else {
				rUserMap.put("RuInfoCapDecrease", null);

			}

			query = session.createQuery("select ruInfoDivident from RuInfoDivident ruInfoDivident where ruInfoDivident.ruRefOid = :objid ");
			query.setParameter("objid", ruInfoOid);
			list = query.list();
			if (list.size() > 0) {
				rUserMap.put("RuInfoDivident", (RuInfoDivident) (list.get(0)));
			}
			else {
				rUserMap.put("RuInfoDivident", null);

			}

			query = session.createQuery("select secRuSqueezeOut from SecRuSqueezeOut secRuSqueezeOut where secRuSqueezeOut.ruRefOid = :objid ");
			query.setParameter("objid", ruInfoOid);
			list = query.list();
			if (list.size() > 0) {
				rUserMap.put("SecRuSqueezeOut", (SecRuSqueezeOut) (list.get(0)));
			}
			else {
				rUserMap.put("SecRuSqueezeOut", null);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return rUserMap;
	}

	public static void calculateWopdProfitForPeriod(String mbrIdOid, BigDecimal wopPrAmount) throws KSPException {

		Session session = null;

		try {

			session = HibernateUtil.getSession();

			Query<?> queryTotal = session.createQuery(
					"select ruWop from RightUsingInfo ruInfo, RuInfoWOPrice ruWop where ruInfo.objid = ruWop.ruRefOid and ruWop.temettuRuRatio is not null and ruInfo.mbrIdOid=:mbrIdOid and ruInfo.opStat not in(:opStat1,:opStat2) ");
			queryTotal.setParameter("mbrIdOid", mbrIdOid);
			queryTotal.setParameter("opStat1", KSPConstants.OP_STAT_TAMAM);
			queryTotal.setParameter("opStat2", KSPConstants.OP_STAT_IPTAL);

			List listTotal = queryTotal.list();

			for (int k = 0; k < listTotal.size(); k++) {
				RuInfoWOPrice ruInfoWOPrice = (RuInfoWOPrice) listTotal.get(k);
				ruInfoWOPrice.setWopdProfitForPeriod(
						wopPrAmount != null ? wopPrAmount : new BigDecimal(RightUsingUtil.getTotalWopdProfitAmoutForMember(mbrIdOid)));
				session.update(ruInfoWOPrice);
			}
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}

	public static String getXMarketObjid(String xMarketCode) throws KSPException {
		String xMarketObjid = "";
		SP spXmarket = new SP();
		spXmarket.put("XMARKET_CODE", xMarketCode);
		spXmarket.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		spXmarket = ServiceExecuter.execute(spXmarket);
		xMarketObjid = spXmarket.getAsString("XMARKET_OID");
		return xMarketObjid;
	}

	public static boolean isAllowedIsin(String isin) {

		String gpDestructionSet = CacheUtil.getGeneralParamByKeyCode("SET_DESTRUCTION_STAT", "").getKeyValue();
		String allowedIsins = CacheUtil.getGeneralParamByKeyCode("BP12_ALLOWED_ISINS", "").getKeyValue();
		String allowIsins[] = allowedIsins.trim().split(",");

		if (gpDestructionSet.equals("Y") && ArrayUtils.contains(allowIsins, isin)) {
			return true;
		}
		else {
			return false;
		}
	}

	public static void checkHKApproveAndAcceptErrors(RightUsingInfo ruInfo, String kayitTarihi, String islemTarihi) throws KSPException {

		HashMap ruDetail = RightUsingUtil.getRuInfoDetail(ruInfo.getObjid());
		RuInfoWithPrice ruInfoWithPrice = (RuInfoWithPrice) ruDetail.get("RuInfoWithPrice");
		RuInfoWOPrice ruInfoWOPrice = (RuInfoWOPrice) ruDetail.get("RuInfoWOPrice");
		RuInfoWOPrice ruInfoWOPriceII = (RuInfoWOPrice) ruDetail.get("RuInfoWOPriceII");
		RuInfoCapDecrease ruInfoCapDecrease = (RuInfoCapDecrease) ruDetail.get("RuInfoCapDecrease");
		RuInfoDivident ruInfoDivident = (RuInfoDivident) ruDetail.get("RuInfoDivident");
		SecRuSqueezeOut secRuSqueezeOut = (SecRuSqueezeOut) ruDetail.get("SecRuSqueezeOut");

		boolean bedelli = ruInfoWithPrice != null;
		boolean bedelsiz = ruInfoWOPrice != null || ruInfoWOPriceII != null;
		boolean temettu = ruInfoDivident != null;
		boolean sermayeAzaltim = ruInfoCapDecrease != null;

		/**
		 * Kayıt tarihine ilişkin İşlem tarihi bulunur. Ekrandan girilen değer farklı ise hata verilir.
		 */
		String expectedTransDate = SettlementCalendarUtil.getSettlementDate(kayitTarihi, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
		if (secRuSqueezeOut == null && (null == expectedTransDate || !expectedTransDate.equals(islemTarihi)))
			throw new KSPException(ErrorConstants.T106_errorCode, "T105");

		if ((ruInfoWOPrice != null && ruInfoWOPrice.getRuIsinMicOid() == null)
				|| (ruInfoWOPriceII != null && ruInfoWOPriceII.getRuIsinMicOid() == null)) {
			throw new KSPException(HK171_errorCode, "{0} Tablosunda {1} bilgisi boştur. ", new String[] { "Bedelsiz", "verilecek isin" });
		}

		if (ruInfoWithPrice != null && ruInfoWithPrice.getRuIsinMicOid() == null) {
			throw new KSPException(HK171_errorCode, "{0} Tablosunda {1} bilgisi boştur. ", new String[] { "Bedelli", "verilecek isin" });
		}

		if (ruInfoWithPrice != null && ruInfoWithPrice.getRuRuchanIsinMicOid() == null) {
			throw new KSPException(HK171_errorCode, "{0} Tablosunda {1} bilgisi boştur. ", new String[] { "Bedelli", "ruçhan isin" });
		}

		if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(kayitTarihi), new MKKDateTime(true))) {
			BigDecimal isinCapital = RightUsingUtil
					.getIsinCapital(RightUsingUtil.getIsinInfFromIsinMicOid(ruInfo.getIsinMicOid()).getAsString("ISIN_OID"));
			if (bedelli) {
				if (sermayeAzaltim)
					if (ruInfoCapDecrease.getCapDecAmount() != null) {
						isinCapital = isinCapital.subtract(ruInfoCapDecrease.getCapDecAmount());
					}
				if (ruInfoWithPrice.getIncAmount()
						.compareTo(isinCapital.multiply(ruInfoWithPrice.getRuRatio()).divide(new BigDecimal(100), 3, BigDecimal.ROUND_DOWN)) < 0)
					throw new KSPException(HK20_errorCode, "Sermaye artırım miktarı>=sermaye * artırım oranı olmalıdır");
			}
			if (bedelsiz) {
				if (sermayeAzaltim)
					if (ruInfoCapDecrease.getCapDecAmount() != null) {
						isinCapital = isinCapital.subtract(ruInfoCapDecrease.getCapDecAmount());
					}

				if (((ruInfoWOPrice != null && ruInfoWOPriceII != null) && (ruInfoWOPrice.getIncAmount().add(ruInfoWOPriceII.getIncAmount()))
						.compareTo(isinCapital.multiply(ruInfoWOPrice.getRuRatio().add(ruInfoWOPriceII.getRuRatio())).divide(new BigDecimal(100), 3,
								BigDecimal.ROUND_DOWN)) < 0)
						|| (ruInfoWOPrice == null && ruInfoWOPriceII != null && ruInfoWOPriceII.getIncAmount().compareTo(
								isinCapital.multiply(ruInfoWOPriceII.getRuRatio()).divide(new BigDecimal(100), 3, BigDecimal.ROUND_DOWN)) < 0)
						|| (ruInfoWOPriceII == null && ruInfoWOPrice != null && ruInfoWOPrice.getIncAmount().compareTo(
								isinCapital.multiply(ruInfoWOPrice.getRuRatio()).divide(new BigDecimal(100), 3, BigDecimal.ROUND_DOWN)) < 0))
					throw new KSPException(HK20_errorCode, "Sermaye artırım miktarı>=sermaye * artırım oranı olmalıdır");
			}
			if (temettu) {
				if (ruInfoDivident.getDividentRatio().compareTo(ruInfoDivident.getDividentBrutRatio()) > 0)
					throw new KSPException(ErrorConstants.HK21_errorCode, "Temettü Brüt Oranı, Temettü Net Oranından büyük olmalıdır");
			}
		}
	}

	public static String getMbrIdByBicCode(String bicCode, String cbFlag) throws KSPException {

		String mbrId = "";
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			String hqlForMbrBicCode = "select bic.mbrIdOid from MbrBicCode bic where bic.bicCode = :bicCode ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";

			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List list = query.list();
			if (!list.isEmpty()) {
				String memberId = null;
				SP memberIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", list.get(0).toString(), "");
				if (memberIdSP.existsKey("MBR_ID"))
					memberId = memberIdSP.getAsString("MBR_ID");

				mbrId = memberId;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return mbrId;
	}

	public static String getMbrBicCode(String mbrIdOid, String cbFlag) throws KSPException {

		String bicCode = "";
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List list = query.list();
			if (!list.isEmpty())
				bicCode = (String) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return bicCode;
	}

	public static SP getRuInfosForWS(String isin, MKKDateTime today, MKKDateTime nowTime) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		String strSql = "";

		try {
			session = HibernateUtil.getSession();

			SP spIsin = getIsinMicsFromIsin(isin);
			if (spIsin.getSize("ISIN_MIC") < 1)
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu + ISIN kodu tanımlı olmalıdır.");

			strSql = "select ruInfo from RightUsingInfo ruInfo, RuInfoWithPrice ruWp where ruInfo.objid = ruWp.ruRefOid and ruInfo.opStat in ( :opStat ) and ruWp.ruRuchanIsinMicOid=:isinMicOid ";
			if (today != null && nowTime != null) {
				strSql += " and (to_char(ruWp.ruLastDate, 'yyyymmdd') >=:today or (to_char(ruWp.ruLastDate, 'yyyymmdd') =:today and ruWp.ruLastTime>=:now )) ";
			}
			strSql += " order by ruWp.ruLastDate desc";

			Query<?> query = session.createQuery(strSql);

			query.setParameterList("opStat",
					new String[] { RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI, RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI });
			query.setParameter("isinMicOid", spIsin.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID"));

			if (today != null && nowTime != null) {
				query.setParameter("today", today.toString());
				query.setParameter("now", nowTime.toString());
			}

			List refNoList = query.list();

			if (refNoList.size() == 0)
				throw new KSPException(ErrorConstants.TM138_errorCode, "Hak Kullandırım Referans numarası sistemde tanımlı olmalıdır");

			RightUsingInfo ruInfo = (RightUsingInfo) refNoList.get(0);
			spOut.put("RU_REF_NO", ruInfo.getRefNo());
			spOut.put("RU_INFOS_OID", ruInfo.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spOut;
	}

	public static boolean isRightUsingExchangeProcess(String processId, String stepId, String dataId144) throws KSPException {

		if ((processId.equals("50") && stepId.equals("5")) || (processId.equals("70") && stepId.equals("10"))
				|| (processId.equals("70") && stepId.equals("13")) || (processId.equals("80") && stepId.equals("15"))
				|| (processId.equals("60") && stepId.equals("5")) || (processId.equals("80") && stepId.equals("12"))
				|| (processId.equals("10") && stepId.equals("5") && dataId144.equals("Peşin"))
				|| (processId.equals("40") && stepId.equals("7")) || (processId.equals("210") && stepId.equals("9"))
				|| (processId.equals("90") && stepId.equals("7")) || (processId.equals("100") && stepId.equals("9"))
				|| (processId.equals("100") && stepId.equals("15")) || (processId.equals("120") && stepId.equals("12"))
				|| (processId.equals("140") && stepId.equals("12")) || (processId.equals("160") && stepId.equals("12"))) {
			return true;
		}
		else {
			return false;
		}
	}

	public static void makeSwiftNotifForMembers(SP spIn, String msgFunction, String notifType) throws KSPException {

		try {

			SP notifSwiftSP = new SP();
			notifSwiftSP.putAll(spIn);
			SP notifParamSP = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_FOP_NOTIF_PARAM_MEMBERS).put("FLAG", notifType).put("FLAG_VALUE", "1"));

			for (int i = 0; i < notifParamSP.getSize("NOTIF_MEMBER_LIST"); i++) {

				String rcvBicCode = getMbrBicCode(notifParamSP.get("NOTIF_MEMBER_LIST", i, "MBR_OID").toString(), KSPConstants.BIC_CODE_CENTER);

				if (StringUtils.isNotBlank(rcvBicCode)) {
					notifSwiftSP.put("CA_NOTIF_DATE", new MKKDateTime(true).toDateStringAs("-"));
					notifSwiftSP.put("MSG_RCV_BIC", rcvBicCode);
					notifSwiftSP.put("EVT_CMPLTNS_STS", "COMP");
					notifSwiftSP.put("MKK_SEND_REF", HibernateUtil.sequenceGenerator("MKK_SWIFT_SEND_REF"));
					notifSwiftSP.put("MKK_SWIFT_SEND_REF", KSPConstants.MKK_CODE + HibernateUtil.sequenceGenerator("MKK_SWIFT_SEND_REF"));
					notifSwiftSP.put("PURPOSE", msgFunction);
					notifSwiftSP.put("MSG_FUNCTION", msgFunction);
					notifSwiftSP.put("PURPOSE_MSG_TYPE", notifType.substring(2, 5));
					notifSwiftSP.put("MSG_SDR_BIC", CacheUtil.getGeneralParamByKeyCode("MKK_BIC_CODE", KSPConstants.MKK_BIC_CODE).getKeyValue());
					notifSwiftSP.put("NOTES", KSPConstants.BILDIRIM + " " + msgFunction + " işlemi başarılı olarak gerçekleştirildi");
					notifSwiftSP.put("ERROR_CODE", spIn.existsKey("ERROR_CODE") ? spIn.getAsString("ERROR_CODE") : ErrorConstants._0000_errorCode);

					notifSwiftSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(notifSwiftSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static BigDecimal getTersDecimalFormat(String string) throws java.text.ParseException {
		if (string == null || string.trim().length() == 0) {
			return null;
		}
		else {
			DecimalFormat decimalFormat = new DecimalFormat();
			synchronized (decimalFormat) {
				DecimalFormatSymbols symbol = new DecimalFormatSymbols();
				symbol.setGroupingSeparator('.');
				symbol.setDecimalSeparator(',');
				decimalFormat.setDecimalFormatSymbols(symbol);
				decimalFormat.setMaximumFractionDigits(8);
				decimalFormat.setMinimumFractionDigits(3);
			}
			return new BigDecimal(decimalFormat.parse(string).toString());
		}
	}

	public static String getTotalWopdProfitAmoutForMember(String mbrIdOid) throws KSPException {

		Session session = null;
		String amount = "0";

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select sum(ruWop.incAmount) from RightUsingInfo ruInfo, RuInfoWOPrice ruWop where ruInfo.objid = ruWop.ruRefOid and ruWop.temettuRuRatio is not null and ruInfo.mbrIdOid=:mbrIdOid and ruInfo.opStat not in(:opStat1,:opStat2) ");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("opStat1", KSPConstants.OP_STAT_TAMAM);
			query.setParameter("opStat2", KSPConstants.OP_STAT_IPTAL);

			List list = query.list();

			if (list.size() > 0) {
				amount = list.get(0) != null ? list.get(0).toString() : "0";
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return amount;
	}

	private static String getKapProcessDesc(String processId) throws KSPException {

		Query<?> query = null;
		String processDesc = "";
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			query = session.createQuery("select kpd.processName from KapProcessDef kpd where kpd.processId=:processId ");
			query.setParameter("processId", new BigDecimal(processId));
			processDesc = query.list().get(0).toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return processDesc;
	}

	public static SP getMembersByClass(String mbrClassCode) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
		spTemp.put("MEMBER_CLASS_CODE", mbrClassCode);
		return ServiceExecuter.execute(spTemp);
	}

	public static BigDecimal controlSquOutForAcccount(String ruRefOid, String csdAccIdOid) throws KSPException {

		Query<?> query = null;
		BigDecimal partnerPct = new BigDecimal("0");
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			query = session.createQuery(
					"select sum(ai.partnerPct) from SecRuSqueezeOutExcList sqExc, AccountIdentity ai where ai.investor.objid = sqExc.regNoOid and sqExc.ruRefOid = :ruRefOid and ai.account.objid = :csdAccIdOid");
			query.setParameter("ruRefOid", ruRefOid);
			query.setParameter("csdAccIdOid", csdAccIdOid);

			List<?> queryList = query.list();
			if (queryList.size() > 0)
				partnerPct = (queryList.get(0) == null) ? new BigDecimal("0") : new BigDecimal(queryList.get(0).toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return partnerPct;
	}

	public static SecRuSqueezeOutExcList getSquOutExceptionList(String ruRefNo, String registryNo) throws KSPException {

		Query<?> query = null;
		SecRuSqueezeOutExcList sqExc = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			query = session
					.createQuery("select sqExc from SecRuSqueezeOutExcList sqExc where sqExc.ruRefOid = :ruRefOid and sqExc.regNoOid=:regNoOid ");
			query.setParameter("ruRefOid", getRUInfoByRefNo(ruRefNo).getObjid());
			query.setParameter("regNoOid", getInvestorByRegistryNo(registryNo).getObjid());

			List<?> queryList = query.list();
			if (queryList.size() > 0) {
				sqExc = (SecRuSqueezeOutExcList) queryList.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return sqExc;
	}

	public static SP getSecRuInfoSwiftInfoFromKap(String isinMic, String eventId, String ruType) throws KSPException {
		SP prcsSPOut = null;
		try {
			SP prcsSPIn = new SP();
			prcsSPIn.put("ISIN", getIsinFromIsinMicOid(isinMic));
			prcsSPIn.put("EVENT_ID", eventId);
			prcsSPIn.put("SUB_EVENT_TYPE", ruType);
			prcsSPIn.setServiceName(MksServiceEnum.KAP4_GET_SWIFT_DETAIL);
			prcsSPOut = ServiceExecuter.execute(prcsSPIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return prcsSPOut;
	}

	public static void createSwiftNotif(RightUsingInfo ruInfo) throws KSPException, Exception, ParseException {

		String swiftProcessRef = "";
		String msgFunction = "";
		Session session = null;
		boolean makeNotif = true;
		SP swiftSP = new SP();
		SP swiftDetailSP = null;

		try {

			session = HibernateUtil.getSession();
			boolean isProcessCancel = ruInfo.getOpStat().equals(RightUsingConstants.IPTAL);

			HashMap<String, Object> ruDetail = KAPHKUtils.getRuInfoDetails(ruInfo.getObjid());
			RuInfoWithPrice ruInfoWithPrice = (RuInfoWithPrice) ruDetail.get("RuInfoWithPrice");
			RuInfoWOPrice ruInfoWOPriceTmt = (RuInfoWOPrice) ruDetail.get("RuInfoWOPrice");
			RuInfoWOPrice ruInfoWOPriceIck = (RuInfoWOPrice) ruDetail.get("RuInfoWOPriceII");
			RuInfoCapDecrease ruInfoCapDecrease = (RuInfoCapDecrease) ruDetail.get("RuInfoCapDecrease");
			RuInfoDivident ruInfoDivident = (RuInfoDivident) ruDetail.get("RuInfoDivident");

			swiftSP.remove("MSG_FUNC_OID");
			swiftSP.remove("MSG_FUNCTION_OID");
			swiftSP.put("TYPE", KSPConstants.BILDIRIM);
			swiftSP.put("MSG_ID_OID", ruInfo.getMsgIdOid());
			swiftSP.put("ISIN", getIsinFromIsinMicOid(ruInfo.getIsinMicOid()));
			swiftSP.put("EVENT_ID", ruInfo.getKapEventId());
			swiftSP.put("TRANS_DATE",
					new MKKDateTime(RightUsingUtil.getSettlementDate(KSPConstants.NDAY_AFTER, ruInfo.getCapIncDate(), getXMarketObjid(KSPConstants.HISSE_SENEDI_PIYASASI), 2)).toDateStringAs("-"));// EFFD-POST
			swiftSP.put("RECORD_DATE",
					new MKKDateTime(RightUsingUtil.getSettlementDate(KSPConstants.NDAY_AFTER, ruInfo.getCapIncDate(), getXMarketObjid(KSPConstants.HISSE_SENEDI_PIYASASI), 1)).toDateStringAs("-")); // RDTE
			swiftSP.put("CAP_INC_DATE", new MKKDateTime(ruInfo.getCapIncDate()).toDateStringAs("-")); // 47 - 263 - 271 - 252 - 341 -228

			if (ruInfoWithPrice != null) {

				swiftProcessRef = StringUtils.isNotEmpty(ruInfoWithPrice.getSwiftProcessRef()) ? ruInfoWithPrice.getSwiftProcessRef()
						: StringUtils.equals("T", CacheUtil.getGeneralParamByKeyCode(RightUsingConstants.KAP4_SWIFT_PROCESS_REF_SORGULAMA, "T").getKeyValue())
								? getSecRuInfoSwiftInfoFromKap(ruInfo.getIsinMicOid(), ruInfo.getKapEventId(), KSPConstants.RU_OPCODE_BEDELLI_FOR_KAP).getAsString("SWIFT_PROCESS_REF_NO") : "";

				if (StringUtils.isNotEmpty(swiftProcessRef)) {
					msgFunction = isProcessCancel ? KSPConstants.PURPOSE_MT564WITH_SW : KSPConstants.PURPOSE_MT564REPL_SW;
					makeNotif = isProcessCancel ? true : isRuInfoRecordChangeForSwiftNotif(ruInfo, ruInfoWithPrice.getObjid(), "RU_INFO_WP_FIELD_CHANGE_CONTROL_FOR_SWIFT");
				}
				else {
					msgFunction = KSPConstants.PURPOSE_MT564NEWM_SW;
					swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString("SWIFT_PROCESS_REF_NO");
					makeNotif = true;
				}

				if (makeNotif) {
					swiftDetailSP = new SP(swiftSP);
					swiftDetailSP.put("MSG_FUNCTION", msgFunction);
					swiftDetailSP.put("SWIFT_PROCESS_REF", swiftProcessRef);
					swiftDetailSP.put("CA_EVENT_TYPE", KSPConstants.RU_OPCODE_BEDELLI_FOR_KAP);
					swiftDetailSP.put("MAND_VOLU_IND", "VOLU");
					swiftDetailSP.put("NEWO", String.valueOf(ruInfoWithPrice.getRuRatio()));
					swiftDetailSP.put("BEDELLI_KULLANIM_BITIS_TARIHI", new MKKDateTime(ruInfoWithPrice.getRuLastDate()).toDateStringAs("-")); // 48
					swiftDetailSP.put("BEDELLI_KULLANIM_BITIS_ZAMANI", new MKKDateTime(ruInfoWithPrice.getRuLastDate()).toDateStringAs("-") + "T17:30:00");
					swiftDetailSP.put("RUCHAN_ISIN",
							StringUtils.isNotBlank(ruInfoWithPrice.getRuRuchanIsinMicOid()) ? ((IsinsMic) session.get(IsinsMic.class, ruInfoWithPrice.getRuRuchanIsinMicOid())).getIsin().getIsin()
									: "");// 274
					swiftDetailSP.put("VERILECEK_ISIN",
							StringUtils.isNotBlank(ruInfoWithPrice.getRuIsinMicOid()) ? ((IsinsMic) session.get(IsinsMic.class, ruInfoWithPrice.getRuIsinMicOid())).getIsin().getIsin() : "");
					swiftDetailSP.put("RUCHAN_KULLANIM_FIYATI", ruInfoWithPrice.getRuPrice()); // 43
					swiftDetailSP.put("RUCHAN_KULLANIM_ORANI", ruInfoWithPrice.getRuRatio().setScale(5, BigDecimal.ROUND_UNNECESSARY)); // 42
					swiftDetailSP.put("TRDP",
							new MKKDateTime(RightUsingUtil.getSettlementDate(KSPConstants.NDAY_BEFORE, ruInfoWithPrice.getRuLastDate(), getXMarketObjid(KSPConstants.HISSE_SENEDI_PIYASASI), 4))
									.toDateStringAs("-"));

					makeSwiftNotifForMembers(swiftDetailSP, msgFunction, KSPConstants.SWIFT_NOTIF_PARAM_MT564);
					swiftDetailSP = null;
				}

				ruInfoWithPrice.setSwiftProcessRef(swiftProcessRef);
				session.update(ruInfoWithPrice);
			}

			if (ruInfoWOPriceTmt != null) {

				swiftProcessRef = StringUtils.isNotEmpty(ruInfoWOPriceTmt.getSwiftProcessRef()) ? ruInfoWOPriceTmt.getSwiftProcessRef()
						: StringUtils.equals("T", CacheUtil.getGeneralParamByKeyCode(RightUsingConstants.KAP4_SWIFT_PROCESS_REF_SORGULAMA, "T").getKeyValue())
								? getSecRuInfoSwiftInfoFromKap(ruInfo.getIsinMicOid(), ruInfo.getKapEventId(), KSPConstants.RU_OPCODE_BEDELSIZ_TEMETTU_FOR_KAP).getAsString("SWIFT_PROCESS_REF_NO")
								: "";

				if (StringUtils.isNotEmpty(swiftProcessRef)) {
					msgFunction = isProcessCancel ? KSPConstants.PURPOSE_MT564WITH_SW : KSPConstants.PURPOSE_MT564REPL_SW;
					makeNotif = isProcessCancel ? true : isRuInfoRecordChangeForSwiftNotif(ruInfo, ruInfoWOPriceTmt.getObjid(), "RU_INFO_WOP_DIVIDENT_FIELD_CHANGE_CONTROL_FOR_SWIFT");
				}
				else {
					msgFunction = KSPConstants.PURPOSE_MT564NEWM_SW;
					swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString("SWIFT_PROCESS_REF_NO");
				}

				if (makeNotif) {
					swiftDetailSP = new SP(swiftSP);
					swiftDetailSP.put("MSG_FUNCTION", msgFunction);
					swiftDetailSP.put("SWIFT_PROCESS_REF", swiftProcessRef);
					swiftDetailSP.put("CA_EVENT_TYPE", KSPConstants.RU_OPCODE_BEDELSIZ_TEMETTU_FOR_KAP);
					swiftDetailSP.put("MAND_VOLU_IND", "MAND");
					swiftDetailSP.put("NEWO", "");
					swiftDetailSP.put("KAR_PAYI_BEDELSIZ_ORANI", ruInfoWOPriceTmt.getRuRatio().setScale(5, BigDecimal.ROUND_UNNECESSARY));// 78
					if (StringUtils.isNotBlank(ruInfoWOPriceTmt.getRuIsinMicOid()))
						swiftDetailSP.put("VERILECEK_ISIN", ((IsinsMic) session.get(IsinsMic.class, ruInfoWOPriceTmt.getRuIsinMicOid())).getIsin().getIsin());
					else
						swiftDetailSP.put("VERILECEK_ISIN", "");

					makeSwiftNotifForMembers(swiftDetailSP, msgFunction, KSPConstants.SWIFT_NOTIF_PARAM_MT564);
					swiftDetailSP = null;
				}

				ruInfoWOPriceTmt.setSwiftProcessRef(swiftProcessRef);
				session.update(ruInfoWOPriceTmt);
			}

			if (ruInfoWOPriceIck != null) {

				swiftProcessRef = StringUtils.isNotEmpty(ruInfoWOPriceIck.getSwiftProcessRef()) ? ruInfoWOPriceIck.getSwiftProcessRef()
						: StringUtils.equals("T", CacheUtil.getGeneralParamByKeyCode(RightUsingConstants.KAP4_SWIFT_PROCESS_REF_SORGULAMA, "T").getKeyValue())
								? getSecRuInfoSwiftInfoFromKap(ruInfo.getIsinMicOid(), ruInfo.getKapEventId(), KSPConstants.RU_OPCODE_BEDELSIZ_ICKAYNAK_FOR_KAP).getAsString("SWIFT_PROCESS_REF_NO")
								: "";

				if (StringUtils.isNotEmpty(swiftProcessRef)) {
					msgFunction = isProcessCancel ? KSPConstants.PURPOSE_MT564WITH_SW : KSPConstants.PURPOSE_MT564REPL_SW;
					makeNotif = isProcessCancel ? true : isRuInfoRecordChangeForSwiftNotif(ruInfo, ruInfoWOPriceIck.getObjid(), "RU_INFO_WOP_OTHER_FIELD_CHANGE_CONTROL_FOR_SWIFT");
				}
				else {
					msgFunction = KSPConstants.PURPOSE_MT564NEWM_SW;
					swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString("SWIFT_PROCESS_REF_NO");
				}

				if (makeNotif) {
					swiftDetailSP = new SP(swiftSP);
					swiftDetailSP.put("MSG_FUNCTION", msgFunction);
					swiftDetailSP.put("SWIFT_PROCESS_REF", swiftProcessRef);
					swiftDetailSP.put("CA_EVENT_TYPE", KSPConstants.RU_OPCODE_BEDELSIZ_ICKAYNAK_FOR_KAP);
					swiftDetailSP.put("MAND_VOLU_IND", "MAND");
					swiftDetailSP.put("NEWO", "");
					swiftDetailSP.put("IC_KAYNAK_BEDELSIZ_ORANI", ruInfoWOPriceIck.getRuRatio().setScale(5, BigDecimal.ROUND_UNNECESSARY));// 99
					if (StringUtils.isNotBlank(ruInfoWOPriceIck.getRuIsinMicOid()))
						swiftDetailSP.put("VERILECEK_ISIN", ((IsinsMic) session.get(IsinsMic.class, ruInfoWOPriceIck.getRuIsinMicOid())).getIsin().getIsin());
					else
						swiftDetailSP.put("VERILECEK_ISIN", "");

					makeSwiftNotifForMembers(swiftDetailSP, msgFunction, KSPConstants.SWIFT_NOTIF_PARAM_MT564);
					swiftDetailSP = null;
				}

				ruInfoWOPriceIck.setSwiftProcessRef(swiftProcessRef);
				session.update(ruInfoWOPriceIck);
			}

			if (ruInfoCapDecrease != null) {

				swiftProcessRef = StringUtils.isNotEmpty(ruInfoCapDecrease.getSwiftProcessRef()) ? ruInfoCapDecrease.getSwiftProcessRef()
						: StringUtils.equals("T", CacheUtil.getGeneralParamByKeyCode(RightUsingConstants.KAP4_SWIFT_PROCESS_REF_SORGULAMA, "T").getKeyValue())
								? getSecRuInfoSwiftInfoFromKap(ruInfo.getIsinMicOid(), ruInfo.getKapEventId(), KSPConstants.RU_OPCODE_AZALTIM_FOR_KAP).getAsString("SWIFT_PROCESS_REF_NO") : "";

				if (StringUtils.isNotEmpty(swiftProcessRef)) {
					msgFunction = isProcessCancel ? KSPConstants.PURPOSE_MT564WITH_SW : KSPConstants.PURPOSE_MT564REPL_SW;
					makeNotif = isProcessCancel ? true : isRuInfoRecordChangeForSwiftNotif(ruInfo, ruInfoCapDecrease.getObjid(), "RU_INFO_CAP_DECREASE_FIELD_CHANGE_CONTROL_FOR_SWIFT");
				}
				else {
					msgFunction = KSPConstants.PURPOSE_MT564NEWM_SW;
					swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString("SWIFT_PROCESS_REF_NO");
				}

				if (makeNotif) {
					swiftDetailSP = new SP(swiftSP);
					swiftDetailSP.put("MSG_FUNCTION", msgFunction);
					swiftDetailSP.put("SWIFT_PROCESS_REF", swiftProcessRef);
					swiftDetailSP.put("CA_EVENT_TYPE", KSPConstants.RU_OPCODE_AZALTIM_FOR_KAP);
					swiftDetailSP.put("MAND_VOLU_IND", "MAND");
					swiftDetailSP.put("SERMAYE_AZALTIM_ORANI", ruInfoCapDecrease.getCapDecRatio().setScale(5, BigDecimal.ROUND_UNNECESSARY)); // 25
					swiftDetailSP.put("NEWO", String.valueOf(new BigDecimal(100).subtract(ruInfoCapDecrease.getCapDecRatio())));
					makeSwiftNotifForMembers(swiftDetailSP, msgFunction, KSPConstants.SWIFT_NOTIF_PARAM_MT564);
					swiftDetailSP = null;
				}

				ruInfoCapDecrease.setSwiftProcessRef(swiftProcessRef);
				session.update(ruInfoCapDecrease);
			}

			if (ruInfoDivident != null) {

				swiftProcessRef = StringUtils.isNotEmpty(ruInfoDivident.getSwiftProcessRef()) ? ruInfoDivident.getSwiftProcessRef()
						: StringUtils.equals("T", CacheUtil.getGeneralParamByKeyCode(RightUsingConstants.KAP4_SWIFT_PROCESS_REF_SORGULAMA, "T").getKeyValue())
								? getSecRuInfoSwiftInfoFromKap(ruInfo.getIsinMicOid(), ruInfo.getKapEventId(), KSPConstants.RU_OPCODE_TEMETTU_FOR_KAP).getAsString("SWIFT_PROCESS_REF_NO") : "";

				if (StringUtils.isNotEmpty(swiftProcessRef)) {
					msgFunction = isProcessCancel ? KSPConstants.PURPOSE_MT564WITH_SW : KSPConstants.PURPOSE_MT564REPL_SW;
					makeNotif = isProcessCancel ? true : isRuInfoRecordChangeForSwiftNotif(ruInfo, ruInfoDivident.getObjid(), "RU_INFO_DIVIDENT_FIELD_CHANGE_CONTROL_FOR_SWIFT");
				}
				else {
					msgFunction = KSPConstants.PURPOSE_MT564NEWM_SW;
					swiftProcessRef = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString("SWIFT_PROCESS_REF_NO");
				}

				if (makeNotif) {
					swiftDetailSP = new SP(swiftSP);
					swiftDetailSP.put("MSG_FUNCTION", msgFunction);
					swiftDetailSP.put("SWIFT_PROCESS_REF", swiftProcessRef);
					swiftDetailSP.put("MAND_VOLU_IND", "MAND");
					swiftDetailSP.put("CA_EVENT_TYPE", KSPConstants.RU_OPCODE_TEMETTU_FOR_KAP);
					swiftDetailSP.put("NEWO", "");
					swiftDetailSP.put("TEMETTU_NET_ORAN", ruInfoDivident.getDividentRatio().divide(new BigDecimal("100"), 7, BigDecimal.ROUND_UNNECESSARY)); // 234 - 210 - 214
					swiftDetailSP.put("TEMETTU_BRUT_ORAN", ruInfoDivident.getDividentBrutRatio().divide(new BigDecimal("100"), 7, BigDecimal.ROUND_UNNECESSARY)); // 232 - 208 - 212
					swiftDetailSP.put("TAXR", String.valueOf((ruInfoDivident.getDividentBrutRatio().subtract(ruInfoDivident.getDividentRatio()))
							.multiply(new BigDecimal("100")).divide(ruInfoDivident.getDividentBrutRatio(), 5, BigDecimal.ROUND_DOWN)));

					makeSwiftNotifForMembers(swiftDetailSP, msgFunction, KSPConstants.SWIFT_NOTIF_PARAM_MT564);
					swiftDetailSP = null;
				}

				ruInfoDivident.setSwiftProcessRef(swiftProcessRef);
				session.update(ruInfoDivident);
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	private static boolean isRuInfoRecordChangeForSwiftNotif(RightUsingInfo ruInfo, String updatedRowOid, String ruInfoDetailMustKeyGP) throws KSPException {

		Session session = null;
		Query<?> query = null;
		boolean lastChangeOpStat = false;

		try {

			session = HibernateUtil.getSession();

			String[] ruInfoDetailFileds = CacheUtil.getGeneralParamByKeyCode(ruInfoDetailMustKeyGP).getKeyValue().split(",");

			MessageChannel channel = new MessageChannelModel().findById(String.valueOf(BaseConstants.CHANNEL_KAP));

			query = session.createQuery("select srLd from SecRuInfoLogDetail srLd where srLd.updatedRowOid = :updatedRowOid1 or srLd.updatedRowOid = :updatedRowOid2 order by srLd.logDate desc ");
			query.setParameter("updatedRowOid1", updatedRowOid);
			query.setParameter("updatedRowOid2", ruInfo.getObjid());
			List<?> queryList = query.list();

			for (int i = 0; i < queryList.size(); i++) {

				SecRuInfoLogDetail secRuDetailLog = (SecRuInfoLogDetail) queryList.get(i);

				Message msg = session.get(Message.class, secRuDetailLog.getMsgIdOid());

				if (channel.getObjid().equals(msg.getMsgChannel())
						|| (StringUtils.equals(secRuDetailLog.getUpdatedField(), "opStat") && StringUtils.equals(secRuDetailLog.getNewValue(), "ON") && lastChangeOpStat)) {
					break;
				}

				if (StringUtils.equals(secRuDetailLog.getUpdatedField(), "opStat") && StringUtils.equals(secRuDetailLog.getNewValue(), "ON")) {
					lastChangeOpStat = true;
					continue;
				}

				for (int k = 0; k < ruInfoDetailFileds.length; k++) {
					if (StringUtils.equals(secRuDetailLog.getUpdatedField(), ruInfoDetailFileds[k])) {
						return true;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static <T> T getRuInfoDetail(String ruRefOid, Class<T> clazz) throws DaoException {
		List<T> list = getRuInfoDetails(ruRefOid, clazz);
		if (list.size() > 0)
			return list.get(0);

		return null;
	}

	@SuppressWarnings("unchecked")
	public static <T> List<T> getRuInfoDetails(String ruRefOid, Class<T> clazz) throws DaoException {
		Query ruInfoDetail = HibernateUtil.getSession().createQuery("select ruInfoDetail from " + clazz.getName() + " ruInfoDetail where ruInfoDetail.ruRefOid=:ruRefOid");
		ruInfoDetail.setParameter("ruRefOid", ruRefOid);

		return (List<T>) ruInfoDetail.list();
	}

	public static void updateKapCaMessageState(String objid, String state) throws KSPException {
		SP updateSP = new SP();
		updateSP.put("KAP_CA_MESSAGE_OID", objid);
		updateSP.put("MESSAGE_STATE", state);
		updateSP.setServiceName(MksServiceEnum.KAP4_KAP_CA_MESSAGE_STAT_UPDATER);
		ServiceExecuter.executeInNewTx(updateSP);
	}

	@SuppressWarnings("unchecked")
	public static List<RightUsingInfo> getRuInfoForKAPByEventID(String kapEventId) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();

		Query<RightUsingInfo> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo where ruInfo.kapEventId = :kapEventId");
		query.setParameter("kapEventId", kapEventId);

		return query.list();
	}

	@SuppressWarnings("unchecked")
	public static ExchangeRate getExchangeRateList(String currOid, String currDate) throws KSPException {
		try {
			String sql = "select er from ExchangeRate er where er.currency.objid = :currOid and er.currencyDate = to_date(:currencyDate, 'YYYYMMDD') ";
			sql += "order by er.currencyDate, er.currency.currencyCode ";

			Query<?> query = HibernateUtil.getSession().createQuery(sql);

			query.setParameter("currOid", currOid);

			query.setParameter("currencyDate", currDate);

			List list = query.list();

			if (!list.isEmpty()) {
				return (ExchangeRate) query.list().get(0);
			}
			else {
				throw new KSPException("ExchangeRate Bulunamadı!.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static boolean isObjectChange(Object objectOld, Object objectNew) throws KSPException {
		try {
			Object oldValue;
			Object newValue;
			boolean isBigdecimal = false;
			BeanInfo info = Introspector.getBeanInfo(objectOld.getClass());
			for (PropertyDescriptor p : info.getPropertyDescriptors()) {
				if (p.getReadMethod() != null) {
					oldValue = p.getReadMethod().invoke(objectOld);// == null ? "" : p.getReadMethod().invoke(objectOld);
					newValue = p.getReadMethod().invoke(objectNew); // == null ? "" : p.getReadMethod().invoke(objectNew);

					isBigdecimal = p.getPropertyType() == BigDecimal.class;
					// for null vs ""
					if (StringUtils.isEmpty(String.valueOf(newValue)))
						newValue = null;
					if (StringUtils.isEmpty(String.valueOf(oldValue)))
						oldValue = null;

					if (((oldValue == null && newValue != null) || (oldValue != null && newValue == null)) ||
							((oldValue != null && newValue != null)
									&& !((isBigdecimal && (((BigDecimal) oldValue).compareTo((BigDecimal) newValue)) == 0) || (!isBigdecimal && oldValue.equals(newValue))))) {

						return true;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	public static void getRuWpInvestorTotalAmount(String opStat, String accIdOid, String subAccOid, String addDefCodeOid, String mbrIdOid, String ruRefOid, String isinMicOid, BigDecimal balance)
			throws KSPException {
		Session session = null;
		Iterator<?> it = null;
		BigDecimal totalAmount = new BigDecimal(0);
		try {
			if (CacheUtil.getGeneralParamByKeyCode("HK2428_ONAY_TIP", "1").getKeyValue().equals("1")) {
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select wpinv from RuWpInvestor as wpinv "
						+ "where wpinv.opStat= :opStat "
						+ "and wpinv.accIdOid = :accIdOid "
						+ "and wpinv.subAccOid = :subAccOid "
						+ "and wpinv.addDefCodeOid = :addDefCodeOid "
						+ "and wpinv.mbrIdOid = :mbrIdOid "
						+ "and wpinv.ruRefOid = :ruRefOid ");
				query.setParameter("opStat", opStat);
				query.setParameter("accIdOid", accIdOid);
				query.setParameter("subAccOid", subAccOid);
				query.setParameter("addDefCodeOid", addDefCodeOid);
				query.setParameter("mbrIdOid", mbrIdOid);
				query.setParameter("ruRefOid", ruRefOid);
				it = query.iterate();
	
				while (it.hasNext()) {
					RuWpInvestor wpInvestor = (RuWpInvestor) it.next();
					totalAmount = totalAmount.add(wpInvestor.getBalance());
				}
			}
			SP balSp = RightUsingUtil.getAccountBalance(accIdOid, subAccOid, addDefCodeOid, isinMicOid);
			BigDecimal currentBalance = balSp.get("BALANCE").toBigDecimal();
			if (totalAmount.add(balance).compareTo(currentBalance) > 0)
				throw new KSPException(ErrorConstants.HK91_errorCode, "");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
	}

	public static void checkRightUseControlHK182(String regNo) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			StringBuilder queryStr = new StringBuilder();
			queryStr.append("select 1 from Investor inv ");
			queryStr.append(" where (inv.taxNo is null OR  inv.taxDept is null)  ");
			queryStr.append("	and inv.foreignFlg=:foreignFlg   ");
			queryStr.append("	and inv.gercekTuzel in ( :gercekTuzel1, :gercekTuzel2, :gercekTuzel3 ) ");
			queryStr.append("	and inv.taxpayerType=:taxpayerType   ");
			queryStr.append(" 	and inv.registryNo=:registryNo ");

			Query<?> queryInv = session.createQuery(queryStr.toString());

			queryInv.setParameter("foreignFlg", KSPConstants.UYRUK_YABANCI);
			queryInv.setParameter("gercekTuzel1", KSPConstants.KIMLIK_TUZEL);
			queryInv.setParameter("gercekTuzel2", KSPConstants.KIMLIK_FON);
			queryInv.setParameter("gercekTuzel3", KSPConstants.KIMLIK_DIGER);
			queryInv.setParameter("taxpayerType", KSPConstants.TAM_MUKELLEF);
			queryInv.setParameter("registryNo", Integer.parseInt(regNo));

			if (queryInv.iterate().hasNext()) {
				throw new KSPException(ErrorConstants.HK182_errorCode,
				        "Hesaba ait sicilin Uyruk bilgisi Yabancı, Kimlik Tipi  Tüzel/Fon/Diğer, Mükellef Türü  Tam ise  Vergi Kimlik No ve Vergi Dairesi dolu olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * <b>Servis adi: </b>SERVICE_ACCOUNT_GET_MEMBER_AND_MBR_ISSUE_CLASS_FOR_WEB <br>
	 * 
     * <b>Input: </b> opsiyonel INPUT -> IHRAC_TURU 
     *  IHRAC_TURU ALANLARI = DİBS = D,  ÖSBA = O
     * <b>Output: </b> TABLE listesi dönüyor
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_ACCOUNT_GET_MEMBER_AND_MBR_ISSUE_CLASS_FOR_WEB)
	public SP getAccounMbrAndMbrIssueClass(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		String ihracTuru = spIn.getAsStringNotFound(PARAM_KEY_IHRAC_TURU);
		int i = 0;
		try {

			StringBuilder sqlQueryBuilder = new StringBuilder();
			sqlQueryBuilder.append("SELECT M.MBR_ID , M.TITLE");
			sqlQueryBuilder.append("  FROM MEMBERS  M,");
			sqlQueryBuilder.append("       MBR_ISSUE_CLASS MI");
			sqlQueryBuilder.append(" WHERE MI.MBR_ID_OID = M.OBJID ");
			sqlQueryBuilder.append("   AND (MI.DIBS = 'Y' OR MI.PRIVATE_SEC_DEBT_TOOL = 'Y')");
			sqlQueryBuilder.append("   AND M.MBR_ID NOT LIKE '%TEST%'");
			sqlQueryBuilder.append("   AND M.TITLE  NOT LIKE '%TEST%'");
			sqlQueryBuilder.append("   AND MI.RECORD_STATUS = 'A'");
			sqlQueryBuilder.append("   AND M.RECORD_STATUS = 'A'");

			if (StringUtils.equals(ihracTuru, IHRAC_TURU_OSBA)) {
				sqlQueryBuilder.append(" AND MI.PRIVATE_SEC_DEBT_TOOL='Y'");	
			}
			else if (StringUtils.equals(ihracTuru, IHRAC_TURU_DIBS)) {
				sqlQueryBuilder.append(" AND MI.DIBS ='Y' ");
			} 
			
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlQueryBuilder.toString());

			result = stmt.executeQuery();
			while (result.next()) {
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID, result.getString(1));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_TITLE, result.getString(2));
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}
	
 
	/**
	 * <b>Servis adi: </b>SERVICE_SUMMARY_OF_REDEMPTION_AND_COUPON_PAYMENTS_INFO_REPORT_FOR_WEB <br>
	  * <b>Input: </b> opsiyonel MBR_ID ve  VADE_TARIHI (YYYYMMDD)
	  * <b>Output: </b> TABLE listesi dönüyor
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_SUMMARY_OF_REDEMPTION_AND_COUPON_PAYMENTS_INFO_REPORT_FOR_WEB)
	public SP createItfaVeKuponOdemeleriOzetBilgiReportForWeb(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		
		List<Integer> memberCounter = new ArrayList<>();
		List<Integer> startDateCounter = new ArrayList<>();
		List<Integer> endDateCounter = new ArrayList<>();
		Integer index = 0; 
	
		int i = 0;
		StringBuilder sqlQueryBuilder = new StringBuilder();
		try {
			sqlQueryBuilder.append("SELECT IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("         KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("         ISIN, ");
			sqlQueryBuilder.append("         KIYMET_SINIFI, ");
			sqlQueryBuilder.append("         KIYMET_TURU, ");
			sqlQueryBuilder.append("         ISLEM_TIPI, ");
			sqlQueryBuilder.append("         ODEME_TARIHI, ");
			sqlQueryBuilder.append("         FAIZ_ORANI ");
			sqlQueryBuilder.append("    FROM (SELECT M.TITLE IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("                 I.ISIN_DESC KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("                 I.ISIN ISIN, ");
			sqlQueryBuilder.append("                 SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                 ST.SEC_TYPE_CODE KIYMET_TURU, ");
			sqlQueryBuilder.append("                 'Itfa' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                 TO_CHAR (I.VADESI, 'DD/MM/YYYY') ODEME_TARIHI, ");
			sqlQueryBuilder.append("                 DD.FAIZ_ORANI ");
			sqlQueryBuilder.append("            FROM ISINS I, ");
			sqlQueryBuilder.append("                 ISINS_MICS MIC, ");
			sqlQueryBuilder.append("                 CURRENCIES CUR, ");
			sqlQueryBuilder.append("                 SEC_TYPES ST, ");
			sqlQueryBuilder.append("                 SEC_CLASSES SC, ");
			sqlQueryBuilder.append("                 DIBS_DESC DD, ");
			sqlQueryBuilder.append("                 MEMBERS M ");
			sqlQueryBuilder.append("           WHERE     ST.SEC_TYPE_CODE = I.DET_CLASS_CODE ");
			sqlQueryBuilder.append("                 AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.CURR_CODE_OID = CUR.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND CUR.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND M.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND (SC.SEC_CLASS_CODE = 'OST') ");
			sqlQueryBuilder.append("                 AND DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.MBR_ID_OID = M.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
				sqlQueryBuilder.append("                 AND M.MBR_ID = ? ");
				memberCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BASLANGIC_TARIHI)) {
				sqlQueryBuilder.append("                 AND I.VADESI >= TO_DATE ( ? , 'YYYYMMDD') ");
				startDateCounter.add(++index);
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BITIS_TARIHI)) {
				sqlQueryBuilder.append("                 AND I.VADESI <= TO_DATE ( ? , 'YYYYMMDD') ");
				endDateCounter.add(++index);
			}
			 
			sqlQueryBuilder.append("          UNION ALL ");
			sqlQueryBuilder.append("          SELECT M.TITLE IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("                 I.ISIN_DESC KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("                 I.ISIN ISIN, ");
			sqlQueryBuilder.append("                 SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                 ST.SEC_TYPE_CODE KIYMET_TURU, ");
			sqlQueryBuilder.append("                 'Itfa' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                 TO_CHAR (I.VADESI , 'DD/MM/YYYY') ODEME_TARIHI, ");
			sqlQueryBuilder.append("                 DD.FAIZ_ORANI ");
			sqlQueryBuilder.append("            FROM ISINS I, ");
			sqlQueryBuilder.append("                 ISINS_MICS MIC, ");
			sqlQueryBuilder.append("                 DIBS_TYPES DT, ");
			sqlQueryBuilder.append("                 CURRENCIES CUR, ");
			sqlQueryBuilder.append("                 SEC_TYPES ST, ");
			sqlQueryBuilder.append("                 SEC_CLASSES SC, ");
			sqlQueryBuilder.append("                 DIBS_DESC DD, ");
			sqlQueryBuilder.append("                 MEMBERS M ");
			sqlQueryBuilder.append("           WHERE     ST.SEC_TYPE_CODE = I.DET_CLASS_CODE ");
			sqlQueryBuilder.append("                 AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                 AND DD.dibs_turu = DT.OBJID ");
			sqlQueryBuilder.append("                 AND DT.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND MIC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.CURR_CODE_OID = CUR.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND CUR.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND M.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND (SC.SEC_CLASS_CODE = 'DB') ");
			sqlQueryBuilder.append("                 AND DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.MBR_ID_OID = M.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
				sqlQueryBuilder.append("             AND M.MBR_ID = ? ");
				memberCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BASLANGIC_TARIHI)) {
				sqlQueryBuilder.append("             AND I.VADESI >= TO_DATE ( ? , 'YYYYMMDD') ");
				startDateCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BITIS_TARIHI)) {
				sqlQueryBuilder.append("             AND I.VADESI <= TO_DATE ( ? , 'YYYYMMDD') ");
				endDateCounter.add(++index); 
			}
			sqlQueryBuilder.append("          UNION ALL ");
			sqlQueryBuilder.append("          SELECT M.TITLE IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("                 I.ISIN_DESC KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("                 I.ISIN ISIN, ");
			sqlQueryBuilder.append("                 SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                 ST.SEC_TYPE_CODE KIYMET_TURU, ");
			sqlQueryBuilder.append("                 'Kupon' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                 TO_CHAR (DC.FAIZ_ODEME_TARIHI, 'DD/MM/YYYY') ODEME_TARIHI, ");
			sqlQueryBuilder.append("                 DC.FAIZ_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("            FROM ISINS I, ");
			sqlQueryBuilder.append("                 ISINS_MICS MIC, ");
			sqlQueryBuilder.append("                 CURRENCIES CUR, ");
			sqlQueryBuilder.append("                 SEC_TYPES ST, ");
			sqlQueryBuilder.append("                 SEC_CLASSES SC, ");
			sqlQueryBuilder.append("                 DIBS_COUPONS DC, ");
			sqlQueryBuilder.append("                 MEMBERS M ");
			sqlQueryBuilder.append("           WHERE     ST.SEC_TYPE_CODE = I.DET_CLASS_CODE ");
			sqlQueryBuilder.append("                 AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.CURR_CODE_OID = CUR.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND CUR.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.SEC_CLASS_CODE = 'OST' ");
			sqlQueryBuilder.append("                 AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND DC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND M.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND DC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND I.MBR_ID_OID = M.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
				sqlQueryBuilder.append("            AND M.MBR_ID = ? ");
				memberCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BASLANGIC_TARIHI)) {
				sqlQueryBuilder.append("            AND DC.FAIZ_ODEME_TARIHI >= TO_DATE ( ? , 'YYYYMMDD') ");
				startDateCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BITIS_TARIHI)) {
				sqlQueryBuilder.append("            AND DC.FAIZ_ODEME_TARIHI <= TO_DATE ( ? , 'YYYYMMDD') ");
				endDateCounter.add(++index); 
			}
			 
			sqlQueryBuilder.append("          UNION ALL ");
			sqlQueryBuilder.append("          SELECT M.TITLE IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("                 I.ISIN_DESC KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("                 I.ISIN ISIN, ");
			sqlQueryBuilder.append("                 SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                 ST.SEC_TYPE_CODE KIYMET_TURU, ");
			sqlQueryBuilder.append("                 'Kupon' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                 TO_CHAR (DC.FAIZ_ODEME_TARIHI, 'DD/MM/YYYY') ODEME_TARIHI, ");
			sqlQueryBuilder.append("                 DC.FAIZ_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("            FROM ISINS I, ");
			sqlQueryBuilder.append("                 ISINS_MICS MIC, ");
			sqlQueryBuilder.append("                 CURRENCIES CUR, ");
			sqlQueryBuilder.append("                 SEC_TYPES ST, ");
			sqlQueryBuilder.append("                 SEC_CLASSES SC, ");
			sqlQueryBuilder.append("                 DIBS_DESC DD, ");
			sqlQueryBuilder.append("                 DIBS_TYPES DT, ");
			sqlQueryBuilder.append("                 DIBS_COUPONS DC, ");
			sqlQueryBuilder.append("                 MEMBERS M ");
			sqlQueryBuilder.append("           WHERE     ST.SEC_TYPE_CODE = I.DET_CLASS_CODE ");
			sqlQueryBuilder.append("                 AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.CURR_CODE_OID = CUR.OBJID ");
			sqlQueryBuilder.append("                 AND DD.dibs_turu = DT.OBJID ");
			sqlQueryBuilder.append("                 AND DC.ISIN_OID = DD.ISIN_OID ");
			sqlQueryBuilder.append("                 AND DT.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND MIC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND CUR.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND (SC.SEC_CLASS_CODE = 'DB') ");
			sqlQueryBuilder.append("                 AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND DC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND M.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND DC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND I.MBR_ID_OID = M.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
				sqlQueryBuilder.append("             AND M.MBR_ID = ? ");
				memberCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BASLANGIC_TARIHI)) {
				sqlQueryBuilder.append("             AND DC.FAIZ_ODEME_TARIHI >= TO_DATE ( ?, 'YYYYMMDD') ");
				startDateCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BITIS_TARIHI)) {
				sqlQueryBuilder.append("             AND DC.FAIZ_ODEME_TARIHI <= TO_DATE ( ?, 'YYYYMMDD') ");
				endDateCounter.add(++index); 
			}
			sqlQueryBuilder.append("          UNION ALL ");
			sqlQueryBuilder.append("          SELECT M.TITLE IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("                 I.ISIN_DESC KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("                 I.ISIN ISIN, ");
			sqlQueryBuilder.append("                 SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                 ST.SEC_TYPE_CODE KIYMET_TURU, ");
			sqlQueryBuilder.append("                 'Taksitli Itfa' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                 TO_CHAR (DD.ODEME_TARIHI, 'DD/MM/YYYY') ODEME_TARIHI, ");
			sqlQueryBuilder.append("                 DD.ODEME_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("            FROM ISINS I, ");
			sqlQueryBuilder.append("                 ISINS_MICS MIC, ");
			sqlQueryBuilder.append("                 CURRENCIES CUR, ");
			sqlQueryBuilder.append("                 SEC_TYPES ST, ");
			sqlQueryBuilder.append("                 SEC_CLASSES SC, ");
			sqlQueryBuilder.append("                 TAKSITLI_ITFA DD, ");
			sqlQueryBuilder.append("                 MEMBERS M ");
			sqlQueryBuilder.append("           WHERE     ST.SEC_TYPE_CODE = I.DET_CLASS_CODE ");
			sqlQueryBuilder.append("                 AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.CURR_CODE_OID = CUR.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND CUR.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND M.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND (SC.SEC_CLASS_CODE = 'DB' OR SC.SEC_CLASS_CODE = 'OST') ");
			sqlQueryBuilder.append("                 AND DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.MBR_ID_OID = M.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
			sqlQueryBuilder.append("                 AND M.MBR_ID = ? ");
			memberCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BASLANGIC_TARIHI)) {
			sqlQueryBuilder.append("                 AND DD.ODEME_TARIHI >= TO_DATE ( ? , 'YYYYMMDD') ");
			startDateCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BITIS_TARIHI)) { 
			sqlQueryBuilder.append("                 AND DD.ODEME_TARIHI <= TO_DATE ( ? , 'YYYYMMDD') ");
			endDateCounter.add(++index); 
			}
			 
			sqlQueryBuilder.append("          UNION ALL ");
			sqlQueryBuilder.append("          SELECT M.TITLE IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("                 I.ISIN_DESC KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("                 I.ISIN ISIN, ");
			sqlQueryBuilder.append("                 SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                 ST.SEC_TYPE_CODE KIYMET_TURU, ");
			sqlQueryBuilder.append("                 'Erken Itfa' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                 TO_CHAR (OD.ERKEN_ITFA_ODEME_TARIHI, 'DD/MM/YYYY')  ODEME_TARIHI, ");
			sqlQueryBuilder.append("                 OD.ERKEN_ITFA_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("            FROM DIBS_DESC DD, ");
			sqlQueryBuilder.append("                 OST_DESC OD, ");
			sqlQueryBuilder.append("                 ISINS I, ");
			sqlQueryBuilder.append("                 ISINS_MICS MIC, ");
			sqlQueryBuilder.append("                 CURRENCIES CUR, ");
			sqlQueryBuilder.append("                 SEC_CLASSES SC, ");
			sqlQueryBuilder.append("                 SEC_TYPES ST, ");
			sqlQueryBuilder.append("                 MEMBERS M ");
			sqlQueryBuilder.append("           WHERE     DD.ostdesc_oid = OD.OBJID ");
			sqlQueryBuilder.append("                 AND DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.CURR_CODE_OID = CUR.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND CUR.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlQueryBuilder.append("                 AND SC.SEC_CLASS_CODE = 'OST' ");
			sqlQueryBuilder.append("                 AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND OD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND M.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND OD.OP_STAT = 'ON' ");
			sqlQueryBuilder.append("                 AND I.MBR_ID_OID = M.OBJID ");
			sqlQueryBuilder.append("                 AND OD.ERKEN_ITFA_ODEME_TARIHI IS NOT NULL ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
				sqlQueryBuilder.append("             AND M.MBR_ID = ? ");
				memberCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BASLANGIC_TARIHI)) {
				sqlQueryBuilder.append("             AND OD.ERKEN_ITFA_ODEME_TARIHI >= TO_DATE ( ? , 'YYYYMMDD') ");
				startDateCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BITIS_TARIHI)) {
				sqlQueryBuilder.append("             AND OD.ERKEN_ITFA_ODEME_TARIHI <= TO_DATE ( ? , 'YYYYMMDD')  ");
				endDateCounter.add(++index); 
			}
			sqlQueryBuilder.append("          UNION ALL ");
			sqlQueryBuilder.append("          SELECT M.TITLE IHRACCI_UYE_UNVANI, ");
			sqlQueryBuilder.append("                 I.ISIN_DESC KIYMET_ACIKLAMA, ");
			sqlQueryBuilder.append("                 I.ISIN ISIN, ");
			sqlQueryBuilder.append("                 SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                 ST.SEC_TYPE_CODE KIYMET_TURU, ");
			sqlQueryBuilder.append("                 'Ek Odeme' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                 TO_CHAR (D.EK_ODEME_TARIHI, 'DD/MM/YYYY') ODEME_TARIHI, ");
			sqlQueryBuilder.append("                 D.EK_ODEME_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("            FROM DIBS_COUPONS D, ");
			sqlQueryBuilder.append("                 ISINS I, ");
			sqlQueryBuilder.append("                 ISINS_MICS MIC, ");
			sqlQueryBuilder.append("                 CURRENCIES CUR, ");
			sqlQueryBuilder.append("                 SEC_TYPES ST, ");
			sqlQueryBuilder.append("                 SEC_CLASSES SC, ");
			sqlQueryBuilder.append("                 MEMBERS  M ");
			sqlQueryBuilder.append("           WHERE     D.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                 AND MIC.CURR_CODE_OID = CUR.OBJID  ");
			sqlQueryBuilder.append("                 AND MIC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND CUR.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlQueryBuilder.append("                 AND SC.SEC_CLASS_CODE = 'OST' ");
			sqlQueryBuilder.append("                 AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND D.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND M.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                 AND D.EK_ODEME_TARIHI IS NOT NULL ");
			sqlQueryBuilder.append("                 AND I.MBR_ID_OID = M.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_MBR_ID)) {
				sqlQueryBuilder.append("             AND M.MBR_ID = ? ");
				memberCounter.add(++index); 
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BASLANGIC_TARIHI)) {
				sqlQueryBuilder.append("             AND I.VADESI >= TO_DATE ( ?, 'YYYYMMDD') ");
				startDateCounter.add(++index); 
			
			}
			if (spIn.existsAndNotBlank(PARAM_KEY_BITIS_TARIHI)) {
				sqlQueryBuilder.append("             AND I.VADESI <= TO_DATE ( ?, 'YYYYMMDD') ");
				endDateCounter.add(++index); 
			}
 			 
			sqlQueryBuilder.append(" ) ");
			sqlQueryBuilder.append("ORDER BY ODEME_TARIHI, ISIN, ISLEM_TIPI ASC ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlQueryBuilder.toString());
			
			
			for (int j = 0; j < memberCounter.size(); j++) {
				stmt.setString(memberCounter.get(j).intValue(), spIn.getAsString(PARAM_KEY_MBR_ID));
			} 
			
			for (int j = 0; j < startDateCounter.size(); j++) {
				stmt.setString(startDateCounter.get(j).intValue(), spIn.getAsString(PARAM_KEY_BASLANGIC_TARIHI));
			} 
			for (int j = 0; j < endDateCounter.size(); j++) {
				stmt.setString(endDateCounter.get(j).intValue(), spIn.getAsString(PARAM_KEY_BITIS_TARIHI));
			} 
			
			 
			result = stmt.executeQuery();

			while (result.next()) {
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_IHRACCI_UYE_UNVANI, Tools.defaultEmptyIfNull(result.getString(1)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_KIYMET_ACIKLAMASI,  Tools.defaultEmptyIfNull(result.getString(2)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN,               Tools.defaultEmptyIfNull(result.getString(3)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_KIYMET_SINIFI,      Tools.defaultEmptyIfNull(result.getString(4)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_KIYMET_TURU,        Tools.defaultEmptyIfNull(result.getString(5)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISLEM_TIPI,         Tools.defaultEmptyIfNull(result.getString(6)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ODEME_TARIHI,       Tools.defaultEmptyIfNull(result.getString(7)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_FAIZ_ORANI,         Tools.defaultEmptyIfNull(result.getString(8)));
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}
	
	
	/**
	 * <b>Servis adi: </b>SERVICE_OF_DEBT_SECURITIES_OSBA_DIBS_RIGHTS_USAGE_REPORTS <br>
	 * 
     * <b>Input: </b> opsiyonel INPUT -> REGISTRY_NO 
     * <b>Output: </b> TABLE listesi dönüyor
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_OF_DEBT_SECURITIES_OSBA_DIBS_RIGHTS_USAGE_REPORTS)
	public SP createOfDebtSecuritiesOsbaDibsRightsUsageReports(SP spIn) throws KSPException {
		SP spOut = new SP();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

	 
		int i = 0;
		 
		
		List<Integer> regesterNoCounter = new ArrayList<>();
		Integer index = 0; 
		
		try {

			StringBuilder sqlQueryBuilder = new StringBuilder();
			sqlQueryBuilder.append(" SELECT ISIN, ");
			sqlQueryBuilder.append("        ISIN_ACIKLAMA, ");
			sqlQueryBuilder.append("        KIYMET_SINIFI, ");
			sqlQueryBuilder.append("        KIYMET_TIPI, ");
			sqlQueryBuilder.append("        ISLEM_TIPI, ");
			sqlQueryBuilder.append("        ODEME_TARIHI, ");
			sqlQueryBuilder.append("        FAIZ_ORANI ");
			sqlQueryBuilder.append("   FROM (SELECT I.ISIN ISIN, ");
			sqlQueryBuilder.append("                I.ISIN_DESC ISIN_ACIKLAMA, ");
			sqlQueryBuilder.append("                SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                ST.SEC_TYPE_CODE KIYMET_TIPI, ");
			sqlQueryBuilder.append("                'ITFA' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                I.VADESI ODEME_TARIHI, ");
			sqlQueryBuilder.append("                DD.FAIZ_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("           FROM DIBS_DESC DD, ");
			sqlQueryBuilder.append("                ISINS I, ");
			sqlQueryBuilder.append("                SEC_TYPES ST, ");
			sqlQueryBuilder.append("                SEC_CLASSES SC ");
			sqlQueryBuilder.append("          WHERE     DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlQueryBuilder.append("                AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.SEC_CLASS_CODE = 'DB' ");
			sqlQueryBuilder.append("                AND DD.ISIN_OID IN ");
			sqlQueryBuilder.append("                       (SELECT ISIN_OID ");
			sqlQueryBuilder.append("                          FROM ISINS_MICS ");
			sqlQueryBuilder.append("                         WHERE OBJID IN ");
			sqlQueryBuilder.append("                                  (SELECT B.ISIN_MIC_OID ");
			sqlQueryBuilder.append("                                     FROM BALANCES B, ");
			sqlQueryBuilder.append("                                          ACCOUNT_IDENTITIES AI, ");
			sqlQueryBuilder.append("                                          INVESTORS I ");
			sqlQueryBuilder.append("                                    WHERE     B.CSD_ACC_ID_OID = ");
			sqlQueryBuilder.append("                                                 AI.CSD_ACC_ID_OID ");
			sqlQueryBuilder.append("                                          AND AI.REGISTRY_NO_OID = I.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
				sqlQueryBuilder.append("                                      AND I.REGISTRY_NO = ? ");
				regesterNoCounter.add(++index); 
			}
			
			sqlQueryBuilder.append("                                          AND B.IS_LAST = 'E' ");
			sqlQueryBuilder.append("                                          AND B.BALANCE > 0)) ");
			sqlQueryBuilder.append("         UNION ALL ");
			sqlQueryBuilder.append("         SELECT I.ISIN ISIN, ");
			sqlQueryBuilder.append("                I.ISIN_DESC ISIN_ACIKLAMA, ");
			sqlQueryBuilder.append("                SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                ST.SEC_TYPE_CODE KIYMET_TIPI, ");
			sqlQueryBuilder.append("                'KUPON' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                DD.FAIZ_ODEME_TARIHI ODEME_TARIHI, ");
			sqlQueryBuilder.append("                DD.FAIZ_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("           FROM DIBS_COUPONS DD, ");
			sqlQueryBuilder.append("                ISINS I, ");
			sqlQueryBuilder.append("                SEC_TYPES ST, ");
			sqlQueryBuilder.append("                SEC_CLASSES SC ");
			sqlQueryBuilder.append("          WHERE     DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlQueryBuilder.append("                AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.SEC_CLASS_CODE = 'DB' ");
			sqlQueryBuilder.append("                AND DD.ISIN_OID IN ");
			sqlQueryBuilder.append("                       (SELECT ISIN_OID ");
			sqlQueryBuilder.append("                          FROM ISINS_MICS ");
			sqlQueryBuilder.append("                         WHERE OBJID IN ");
			sqlQueryBuilder.append("                                  (SELECT B.ISIN_MIC_OID ");
			sqlQueryBuilder.append("                                     FROM BALANCES B, ");
			sqlQueryBuilder.append("                                          ACCOUNT_IDENTITIES AI, ");
			sqlQueryBuilder.append("                                          INVESTORS I ");
			sqlQueryBuilder.append("                                    WHERE     B.CSD_ACC_ID_OID =  AI.CSD_ACC_ID_OID ");
			sqlQueryBuilder.append("                                          AND AI.REGISTRY_NO_OID = I.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
				sqlQueryBuilder.append("                                      AND I.REGISTRY_NO = ? ");
				regesterNoCounter.add(++index); 
			}
		 
			sqlQueryBuilder.append("                                          AND B.IS_LAST = 'E' ");
			sqlQueryBuilder.append("                                          AND B.BALANCE > 0)) ");
			sqlQueryBuilder.append("         UNION ALL ");
			sqlQueryBuilder.append("         SELECT I.ISIN ISIN, ");
			sqlQueryBuilder.append("                I.ISIN_DESC ISIN_ACIKLAMA, ");
			sqlQueryBuilder.append("                SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                ST.SEC_TYPE_CODE KIYMET_TIPI, ");
			sqlQueryBuilder.append("                'ITFA' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                I.VADESI ODEME_TARIHI, ");
			sqlQueryBuilder.append("                DD.FAIZ_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("           FROM DIBS_DESC DD, ");
			sqlQueryBuilder.append("                OST_DESC OD, ");
			sqlQueryBuilder.append("                ISINS I, ");
			sqlQueryBuilder.append("                SEC_TYPES ST, ");
			sqlQueryBuilder.append("                SEC_CLASSES SC ");
			sqlQueryBuilder.append("          WHERE     DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlQueryBuilder.append("                AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                AND OD.OBJID = DD.OSTDESC_OID ");
			sqlQueryBuilder.append("                AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND OD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.SEC_CLASS_CODE = 'OST' ");
			sqlQueryBuilder.append("                AND OD.OP_STAT = 'ON' ");
			sqlQueryBuilder.append("                AND DD.ISIN_OID IN ");
			sqlQueryBuilder.append("                       (SELECT ISIN_OID ");
			sqlQueryBuilder.append("                          FROM ISINS_MICS ");
			sqlQueryBuilder.append("                         WHERE OBJID IN ");
			sqlQueryBuilder.append("                                  (SELECT B.ISIN_MIC_OID ");
			sqlQueryBuilder.append("                                     FROM BALANCES B, ");
			sqlQueryBuilder.append("                                          ACCOUNT_IDENTITIES AI, ");
			sqlQueryBuilder.append("                                          INVESTORS I ");
			sqlQueryBuilder.append("                                    WHERE     B.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID ");
			sqlQueryBuilder.append("                                          AND AI.REGISTRY_NO_OID = I.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
				sqlQueryBuilder.append("                                      AND I.REGISTRY_NO = ? ");
				regesterNoCounter.add(++index); 
			}
			
			sqlQueryBuilder.append("                                          AND B.IS_LAST = 'E' ");
			sqlQueryBuilder.append("                                          AND B.BALANCE > 0)) ");
			sqlQueryBuilder.append("         UNION ALL ");
			sqlQueryBuilder.append("         SELECT I.ISIN ISIN, ");
			sqlQueryBuilder.append("                I.ISIN_DESC ISIN_ACIKLAMA, ");
			sqlQueryBuilder.append("                SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                ST.SEC_TYPE_CODE KIYMET_TIPI, ");
			sqlQueryBuilder.append("                'KUPON' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                od.faiz_odeme_tarihi ODEME_TARIHI, ");
			sqlQueryBuilder.append("                od.FAIZ_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("           FROM DIBS_COUPONS DD, ");
			sqlQueryBuilder.append("                OST_COUPON_DESC OD, ");
			sqlQueryBuilder.append("                ISINS I, ");
			sqlQueryBuilder.append("                SEC_TYPES ST, ");
			sqlQueryBuilder.append("                SEC_CLASSES SC ");
			sqlQueryBuilder.append("          WHERE     DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlQueryBuilder.append("                AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                AND OD.OBJID = DD.OSTCOUPON_OID ");
			sqlQueryBuilder.append("                AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND OD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.SEC_CLASS_CODE = 'OST' ");
			sqlQueryBuilder.append("                AND OD.OP_STAT = 'ON' ");
			sqlQueryBuilder.append("                AND DD.ISIN_OID IN ");
			sqlQueryBuilder.append("                       (SELECT ISIN_OID ");
			sqlQueryBuilder.append("                          FROM ISINS_MICS ");
			sqlQueryBuilder.append("                         WHERE OBJID IN ");
			sqlQueryBuilder.append("                                  (SELECT B.ISIN_MIC_OID ");
			sqlQueryBuilder.append("                                     FROM BALANCES B, ");
			sqlQueryBuilder.append("                                          ACCOUNT_IDENTITIES AI, ");
			sqlQueryBuilder.append("                                          INVESTORS I ");
			sqlQueryBuilder.append("                                    WHERE     B.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID ");
			sqlQueryBuilder.append("                                          AND AI.REGISTRY_NO_OID = I.OBJID ");
			
			if (spIn.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
				sqlQueryBuilder.append("                                          AND I.REGISTRY_NO = ? ");
				regesterNoCounter.add(++index); 
			}
			
			sqlQueryBuilder.append("                                          AND B.IS_LAST = 'E' ");
			sqlQueryBuilder.append("                                          AND B.BALANCE > 0)) ");
			sqlQueryBuilder.append("         UNION ALL ");
			sqlQueryBuilder.append("         SELECT I.ISIN ISIN, ");
			sqlQueryBuilder.append("                I.ISIN_DESC ISIN_ACIKLAMA, ");
			sqlQueryBuilder.append("                SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
			sqlQueryBuilder.append("                ST.SEC_TYPE_CODE KIYMET_TIPI, ");
			sqlQueryBuilder.append("                'TAKSITLI ITFA' ISLEM_TIPI, ");
			sqlQueryBuilder.append("                TI.ODEME_TARIHI ODEME_TARIHI, ");
			sqlQueryBuilder.append("                TI.ODEME_ORANI FAIZ_ORANI ");
			sqlQueryBuilder.append("           FROM DIBS_DESC DD, ");
			sqlQueryBuilder.append("                OST_DESC OD, ");
			sqlQueryBuilder.append("                TAKSITLI_ITFA TI, ");
			sqlQueryBuilder.append("                ISINS I, ");
			sqlQueryBuilder.append("                SEC_TYPES ST, ");
			sqlQueryBuilder.append("                SEC_CLASSES SC ");
			sqlQueryBuilder.append("          WHERE     DD.ISIN_OID = I.OBJID ");
			sqlQueryBuilder.append("                AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlQueryBuilder.append("                AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
			sqlQueryBuilder.append("                AND OD.OBJID = DD.OSTDESC_OID ");
			sqlQueryBuilder.append("                AND TI.ISIN_OID = DD.ISIN_OID ");
			sqlQueryBuilder.append("                AND DD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND I.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND ST.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND SC.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND OD.RECORD_STATUS = 'A' ");
			sqlQueryBuilder.append("                AND TI.record_status = 'A' ");
			sqlQueryBuilder.append("                AND SC.SEC_CLASS_CODE = 'OST' ");
			sqlQueryBuilder.append("                AND OD.OP_STAT = 'ON' ");
			sqlQueryBuilder.append("                AND DD.ISIN_OID IN ");
			sqlQueryBuilder.append("                       (SELECT ISIN_OID ");
			sqlQueryBuilder.append("                          FROM ISINS_MICS ");
			sqlQueryBuilder.append("                         WHERE OBJID IN ");
			sqlQueryBuilder.append("                                  (SELECT B.ISIN_MIC_OID ");
			sqlQueryBuilder.append("                                     FROM BALANCES B, ");
			sqlQueryBuilder.append("                                          ACCOUNT_IDENTITIES AI, ");
			sqlQueryBuilder.append("                                          INVESTORS I ");
			sqlQueryBuilder.append("                                    WHERE     B.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID ");
			sqlQueryBuilder.append("                                          AND AI.REGISTRY_NO_OID = I.OBJID ");
			if (spIn.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
				sqlQueryBuilder.append("                                      AND I.REGISTRY_NO = ? ");
				regesterNoCounter.add(++index); 
			}
			sqlQueryBuilder.append("                                          AND B.IS_LAST = 'E' ");
			sqlQueryBuilder.append("                                          AND B.BALANCE > 0))) ");
			sqlQueryBuilder.append(" WHERE odeme_tarihi between TRUNC (SYSDATE) and TRUNC (SYSDATE + 10) ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlQueryBuilder.toString());

			for (int j = 0; j < regesterNoCounter.size(); j++) {
				stmt.setString(regesterNoCounter.get(j).intValue(), spIn.getAsString(PARAM_KEY_REGISTRY_NO));
			}
		 
			result = stmt.executeQuery();
			while (result.next()) {
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN,          Tools.defaultEmptyIfNull(result.getString(1)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN_ACIKLAMA, Tools.defaultEmptyIfNull(result.getString(2)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_KIYMET_SINIFI, Tools.defaultEmptyIfNull(result.getString(3)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_KIYMET_TIPI,   Tools.defaultEmptyIfNull(result.getString(4)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISLEM_TIPI,    Tools.defaultEmptyIfNull(result.getString(5)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ODEME_TARIHI,  Tools.defaultEmptyIfNull(result.getString(6)));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_FAIZ_ORANI,    Tools.defaultEmptyIfNull(result.getString(7)));
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		return spOut;
	}
	
	/**
	 * 
	 * @param isinMicOid
	 * @param amount
	 * @throws DaoException
	 */
	public static void updatePublicOfferNotificationAmount(String isinMicOid, BigDecimal amount) throws DaoException {
		Session session = HibernateUtil.getSession();
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("UPDATE PUBOFF_NOTIFIES           ");
		queryBuilder.append("   SET AMOUNT = (AMOUNT-:amount) ");
		queryBuilder.append(" WHERE RECORD_STATUS='A'         ");
		queryBuilder.append("   AND ISIN_MIC_OID =:isinMicOid ");

		Query<?> updateQuery = session.createNativeQuery(queryBuilder.toString());

		updateQuery.setParameter(QUERY_PARAM_AMOUNT, amount);
		updateQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updatePublicOfferNotificationAmount [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}
	
	/**
	 * 
	 * @param lmtIssueLimitList
	 * @param lmtIssueSubLimitSpanRefNo
	 * @return
	 * @throws KSPException
	 */
	public static LmtIssueSubLimit getLmtIssueSubLimit(List<LmtIssueLimit> lmtIssueLimitList, String lmtIssueSubLimitSpanRefNo) throws KSPException {
		try {
			List<String> lmtIssueLimitObjidList = new ArrayList<>();
			
			for (int i = 0; i < lmtIssueLimitList.size(); i++)
				lmtIssueLimitObjidList.add(lmtIssueLimitList.get(i).getObjid());
			
			List<LmtIssueSubLimit> lmtIssueSubLimitList = getLmtIssueSubLimitList(lmtIssueLimitObjidList, lmtIssueSubLimitSpanRefNo);
			
			if(!lmtIssueSubLimitList.isEmpty())
				return lmtIssueSubLimitList.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	/**
	 * 
	 * @param lmtIssueLimitObjId
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<LmtIssueSubLimit> getLmtIssueSubLimitList(List<String> objidList, String referenceNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<LmtIssueSubLimit> query = session.createQuery("select lisl from LmtIssueSubLimit lisl where lisl.lmtIssueLimit.objid in (:objidList) and lisl.spanRef=:referenceNo");
			query.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);
			query.setParameter(QUERY_PARAM_REFERENCE_NO, referenceNo).list();
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
		
	}
	
	/**
	 * Bedelli(HK120) ve Bedelsiz(HK122) hak kullanım için ortak yazılmış.
	 * 
	 * Check DB_SCRIPT_RUNS table for OBD and SRC scripts
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static boolean isSuccessDBScript() throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();			

			StringBuilder dbScriptQueryBuilder = new StringBuilder();
			dbScriptQueryBuilder.append("select run                                         ");
			dbScriptQueryBuilder.append("  from DBScriptDef def,                            ");
			dbScriptQueryBuilder.append("       DBScriptRun run                             ");
			dbScriptQueryBuilder.append(" where run.dbScriptDefOid = def.objid              ");
			dbScriptQueryBuilder.append("   and def.scriptCode in (:scriptCodes)            ");
			dbScriptQueryBuilder.append("   and run.runDate = to_date(:runDate, 'yyyymmdd') ");
			dbScriptQueryBuilder.append("   and run.runStat = :runStat                      ");

			Query<DBScriptRun> dbScriptQuery = session.createQuery(dbScriptQueryBuilder.toString());
			dbScriptQuery.setParameterList(QUERY_PARAM_SCRIPT_CODES, 	new String[] { RightUsingConstants.OLD_BALANCE_DETAILS_SCRIPT, RightUsingConstants.SEC_RIGHT_CANDIDATES_SCRIPT });
			dbScriptQuery.setParameter(QUERY_PARAM_RUNDATE, 			new MKKDateTime(true).toDateString());
			dbScriptQuery.setParameter(QUERY_PARAM_RUN_STAT, 			RightUsingConstants.DB_SCRIPT_RUN_SUCCEEDED);
			
			List<DBScriptRun> list = dbScriptQuery.list();
			
			if (list.size() < 2)
				return false;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return true;
	}
	
	/**
	 * Bedelli(HK120) ve Bedelsiz(HK122) hak kullanım için ortak yazılmış.
	 * 
	 * Get SEC_RIGHT_CANDIDATES records for today and contains only divident
	 * 
	 * @param isPaid (bedelli)
	 * @param isFree (bedelsiz)
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<Object[]> getRightUserCandidateList(boolean isPaid, boolean isFree) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select ruCandidate.ruInfoOid,                                 ");
			queryBuilder.append("          ruCandidate.objid                                      ");
			queryBuilder.append("     from RightUserCandidate ruCandidate,                        ");
			queryBuilder.append("          RightUsingInfo ruInfo                                  ");
			queryBuilder.append("    where ruInfo.objid = ruCandidate.ruInfoOid                   ");
			
			if(isPaid) {
				queryBuilder.append("  and ruInfo.hasInfoWp = 'Y'                                 ");
				queryBuilder.append("  and ruCandidate.ruType = '01'                              ");
			}
			
			if(isFree) {
				queryBuilder.append("  and (ruInfo.hasInfoWop = 'Y' or ruInfo.hasInfoWopII = 'Y') ");
				queryBuilder.append("  and ruCandidate.ruType = '02'                              ");				
			}

			queryBuilder.append("      and ruCandidate.ruDate = :today                            ");
			queryBuilder.append("      and ruCandidate.opStat = :opStat                           ");
			queryBuilder.append(" order by ruCandidate.ruInfoOid                                  ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_TODAY, 	new MKKDateTime(true).getTime());
			query.setParameter(QUERY_PARAM_OP_STAT, 	RightUsingConstants.GIRIS);
			
			List<Object[]> list = query.list();
			if(!list.isEmpty())
				return list;
			
		}catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}
	
	/**
	 * Kapalı ise ve SEC_RU_INFO listesindeki yeni kıymet nevi bilgisi dolu ise; Ek tanım kodu ve yeni kıymet nevi bilgileri ile Menkul Kıymet işlemlerinden-Sermaye Artırım Ek Tanım Belirlenmesi servisi çağrılır. 
	 * Servisten dönen ektanım kullanılır.
	 * @param info
	 * @param addDefCode
	 * @param oldAddefCodeOid
	 * @return
	 * @throws KSPException
	 */
	public static String getSecAddDefCodeOidForBearer(String newNomineeBearer, String addDefCode, String oldAddefCodeOid) throws KSPException {
		try {
			if (StringUtils.isNotBlank(newNomineeBearer) && KSPConstants.HAYIR.equals(getAddDefOpenFlagFromOid(oldAddefCodeOid)))
				return RightUsingUtil.getCapIncAddDefOidForBearer(addDefCode, newNomineeBearer);	
		}catch (Exception e) {
			ExceptionHandler.throwException(e);
		}	

		return oldAddefCodeOid;
	}
	
	/**
	 * @param secAddDefOid
	 * @return
	 * @throws KSPException
	 */
	public static String getSecAddDefCode(String secAddDefOid) throws KSPException {
		String secAddDefCode = StringUtils.EMPTY;
		
		try {
			SecAdditionalDef addDef = CacheHelper.getCacheByOid(secAddDefOid, SecAdditionalDef.class);
			if (addDef != null)
				secAddDefCode = addDef.getAddDefCode();
			else
				secAddDefCode = RightUsingUtil.getAddDefCode(secAddDefOid);			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return secAddDefCode;
	}
	
	/**
	 * @param secAddDefOid
	 * @return
	 * @throws KSPException
	 */
	public static String getSecAddDefOpenFlagFromOid(String secAddDefOid) throws KSPException{
		String secAddDefOpenFlag = StringUtils.EMPTY;
		
		try {
			SecAdditionalDef secAddDef = CacheHelper.getCacheByOid(secAddDefOid, SecAdditionalDef.class);
			if (secAddDef != null)
				secAddDefOpenFlag = secAddDef.getOpenCloseFlag();
			else
				secAddDefOpenFlag = getAddDefOpenFlagFromOid(secAddDefOid);			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return secAddDefOpenFlag;
	}
	
	/**
	 * @param mbrIdOid
	 * @return
	 * @throws KSPException
	 */
	public static String getMbrId(String mbrIdOid) throws KSPException {
		String mbrId = StringUtils.EMPTY;
		
		try {
			SP mbrIdSP 	= RightUsingUtil.call_ACCOUNT_GET_MEMBER(StringUtils.EMPTY, mbrIdOid, StringUtils.EMPTY);
			
			if(mbrIdSP!=null && mbrIdSP.existsKey(PARAM_KEY_MBR_ID))
				mbrId = mbrIdSP.getAsString(PARAM_KEY_MBR_ID);			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return mbrId;
	}
	
	/**
	 * @param isinOid
	 * @param incAmount
	 * @param msgIdOid
	 * @throws KSPException
	 */
	public static final void incCapital(String isinOid, BigDecimal incAmount, String msgIdOid) throws KSPException {
		try {
			SP spIn 			= new SP();
			
			BigDecimal capital 	= RightUsingUtil.getIsinCapital(isinOid);
			capital 			= capital.add(incAmount);
			
			spIn.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ISIN_CAPITAL);
			spIn.put(PARAM_KEY_ISIN, RightUsingUtil.getIsinCode(isinOid));
			spIn.put(PARAM_KEY_CAPITAL, capital);
			spIn.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
			ServiceExecuter.execute(spIn);
			
		}catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * @param today
	 * @param mbrIdOid
	 * @param accOid
	 * @param subAccOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @param incAmount
	 * @param msgIdOid
	 * @throws KSPException
	 */
	public static final void incBalance(String today, String mbrIdOid, String accOid, String subAccOid, String isinMicOid, String addDefCodeOid,
										 BigDecimal incAmount, String msgIdOid) throws KSPException {
		try {
			RightUsingUtil.createInstruction(today, StringUtils.EMPTY, mbrIdOid, StringUtils.EMPTY, accOid, subAccOid, subAccOid,
					isinMicOid, addDefCodeOid, incAmount, KSPConstants.HAK_KULLANIM_HAVUZ_BAKIYESI_ARTIRIM, msgIdOid, RightUsingConstants.ZERO,
					RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * @param rightUserCandidate
	 * @param exception
	 */
	public static void updateRightUserCandidate(RightUserCandidate rightUserCandidate, Exception exception) {
		try {
			Session session = HibernateUtil.getSession();

			if (exception != null) {
				KSPException kspExc = new KSPException(exception);
				ErrorCode errorCode = new ErrorCodeModel().findByErrorCode(kspExc.getCode());

				rightUserCandidate.setOpStat(RightUsingConstants.HATALI);
				rightUserCandidate.setErrorCodeOid(errorCode != null ? errorCode.getObjid() : StringUtils.EMPTY);
			}
			else
				rightUserCandidate.setOpStat(RightUsingConstants.ONAY);

			session.update(rightUserCandidate);
			session.flush();
		}
		catch (Exception e2) {
			MkkLogger.log(MkkLevel.WARN, "RightUserCandidate kaydi guncellenirken hata alindi! ruCandidateOid: " + rightUserCandidate.getObjid(), e2);
		}
	}
	
	/**
	 * @param rightUsingInfo
	 * @param isUpdateForFail
	 * @throws KSPException
	 */
	public static void updateRightUsingInfo(RightUsingInfo rightUsingInfo, boolean isUpdateForFail) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
				
			String today = new MKKDateTime(true).toDateString();
			if (isUpdateForFail) {
				if (StringUtils.equals(rightUsingInfo.getCapIncDate(), today))
					rightUsingInfo.setOpStat(RightUsingConstants.KAYIT_TARIHI_HATALI);
				else
					rightUsingInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_HATALI);
			}
			else {
				if (StringUtils.equals(rightUsingInfo.getCapIncDate(), rightUsingInfo.getTransDate()) && rightUsingInfo.getOpStat().equals(RightUsingConstants.ONAY))
					rightUsingInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
				else if (StringUtils.equals(rightUsingInfo.getCapIncDate(), today) && rightUsingInfo.getOpStat().equals(RightUsingConstants.ONAY))
					rightUsingInfo.setOpStat(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI);
				else if (StringUtils.equals(rightUsingInfo.getTransDate(), today) && rightUsingInfo.getOpStat().equals(RightUsingConstants.KAYIT_TARIHI_ISLEMLERI_YAPILDI))
					rightUsingInfo.setOpStat(RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
			}

			session.update(rightUsingInfo);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, rightUsingInfo.getObjid() + " oid li RightUsingInfo kaydi guncellenirken hata alindi! ", e);
			ExceptionHandler.throwException(e);
		}
	}
	
}