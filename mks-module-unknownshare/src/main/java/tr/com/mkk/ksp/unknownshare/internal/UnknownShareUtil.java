package tr.com.mkk.ksp.unknownshare.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CA_NOTIF_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXTRA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_SUB_ACC_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_TODAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILKSERINO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_BIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_SEND_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_SWIFT_SEND_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_TRANS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_RCV_BIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SDR_BIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOMINEE_BEARER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NOTES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASING_COST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASING_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_INVS_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQUENCE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQUENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERIES_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SONSERINO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_SUB_ACC_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.notification.orm.ItfaSwiftNotif;
import tr.com.mkk.ksp.securities.orm.ExemptInvestor;
import tr.com.mkk.ksp.securities.orm.ExemptSecTransfer;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.ksp.unknownshare.orm.BpProcessingOfIsin;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransform;
import tr.com.mkk.ksp.unknownshare.orm.InvTradeTransformDetail;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntrance;
import tr.com.mkk.ksp.unknownshare.orm.UnknownShare;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında kullanılan veritabanı obje bağlantıları, bağımlı diğer servislerin çağrıldığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public final class UnknownShareUtil {
	
	private static final String EXCEPTION_KEY_ISIN_MIC_NOT_DEFINE = "ISIN MIC tanımlı değil.";	
	
	public static SP callAccessControlProcessMessage(CSBag inBag, String username, String senderMember, String purpose, boolean isNewTx)
			throws CSException {
		SP message = new SP();
		SP outSP = null;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", KSPConstants.MKK_CODE);
			message.put("SENDER", username);
			message.put("SENDER_MEMBER", senderMember);
			if (!message.existsAndNotBlank(PARAM_KEY_ORDER_INDEX))
				message.put(PARAM_KEY_ORDER_INDEX, "1");

			if (inBag.existsBagKey("CORE_RC")) {
				message.put("XML", inBag.get("CORE_RC").toString());
				message.put("SIGN", inBag.get("CORE_SIGN").toString());
			}
			else {
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}

			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put(PARAM_KEY_PURPOSE, purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", KSPConstants.BILINMEYEN_PAYLAR);

			outSP = (isNewTx ? ServiceExecuter.executeInNewTx(message) : ServiceExecuter.execute(message));
			message.putAll(outSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return message;
	}

	/**
	 * Parametre olarak geçen mesaj id ile mesaj tablosundan bu mesaja ait detay bilgilerini ilgili servisi çağırmak sureti ile çeken metot.
	 * 
	 * @param msgId Mesaj numarası değişkeni.
	 * @return getMessageOutSP Sistemde mevcut ilgili mesaj numarasına ait olan mesaj bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getMessageById(String msgId) throws KSPException {
		SP getMessageSP = new SP();
		getMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		getMessageSP.put("MESSAGE_ID", msgId);
		SP getMessageOutSP = ServiceExecuter.execute(getMessageSP);

		if (getMessageOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.M002_errorCode, msgId + " numaralı mesaja sistemde rastlanmamıştır.");
		}
		return getMessageOutSP;
	}

	/**
	 * Parametre olarak geçen mesaj objid ile mesaj tablosundan bu mesaja ait detay bilgilerini ilgili servisi çağırmak sureti ile çeken metot.
	 * 
	 * @param msgId Mesaj objid değişkeni.
	 * @return getMessageOutSP Sistemde mevcut ilgili mesaj numarasına ait olan mesaj bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getMessageByOid(String msgOid) throws KSPException {
		SP getMessageSP = new SP();
		getMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
		getMessageSP.put(PARAM_KEY_MESSAGE_OID, msgOid);

		SP getMessageOutSP = ServiceExecuter.execute(getMessageSP);
		if (getMessageOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.M002_errorCode, "Mesaj tanımlı değil.");
		}

		return getMessageOutSP;
	}

	/**
	 * Dönüşüm bilgilerini parametre olarak gelen bilgilerle veritabanından, ilgili tablo hibernate nesnesi ile çeken metot.
	 * 
	 * @param messageId Mesaj objid bilgisi.
	 * @param orderNo Mesaj sıra numarası bilgisi.
	 * @return transferDetail İlgili mesaj bilgilerine ait olan dönüşüm bilgilerini içeren {@link tr.com.mkk.ksp.unknownshare.orm.UnknownShare UnknownShare} tipindeki nesne.
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static UnknownShare getUnknownShareInformation(BigDecimal refNo) throws KSPException {
		UnknownShare transferDetail;
		try {
			Session session = HibernateUtil.getSession();
			Query<UnknownShare> query = session.createQuery("select re from UnknownShare as re where re.refNo=:refNo ");

			query.setParameter(QUERY_PARAM_REF_NO, refNo);
			query.setMaxResults(1);
			query.uniqueResult();

			List<UnknownShare> queryList = query.list();
			if (queryList.isEmpty()) {
				throw new KSPException(ErrorConstants.M002_errorCode, "Mesaj referans numarası sistemde tanımlı olmalıdır.");

			}
			else {
				transferDetail =  queryList.get(0);
				return transferDetail;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Fizikselden kaydiye geçiş bilgilerini parametre olarak gelen bilgilerle veritabanından, ilgili tablo hibernate nesnesi ile çeken metot.
	 * 
	 * @param messageId Mesaj objid bilgisi.
	 * @param orderNo Mesaj sıra numarası bilgisi.
	 * @return transferDetail İlgili mesaj bilgilerine ait olan fizikselden kaydiye geçiş bilgilerini içeren {@link tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntrance
	 *         PhysicVirtueEntrance} tipindeki nesne.
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static List<PhysicVirtueEntrance> getPhysicInformation(BigDecimal refNo) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			Query<PhysicVirtueEntrance> query = session.createQuery("select re from PhysicVirtueEntrance as re where re.refNo=:refNo ");

			query.setParameter(QUERY_PARAM_REF_NO, refNo);

			List<PhysicVirtueEntrance> list = query.list();
			if (list.isEmpty()) 
				throw new KSPException(ErrorConstants.M002_errorCode, "Mesaj referans numarası sistemde tanımlı olmalıdır.");
			else 
				return  list;			

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	/**
	 * Parametre olarak geçen bilgilerle daha önce fizikselden kaydiye geçiş bilgisi girilmiş olup olmadığını kontrol eden metot.
	 * 
	 * @param series Kupür bilgisine ait tertip bilgisi.
	 * @param seriesGroup Kupür bilgisine ait tertip grubu bilgisi.
	 * @param kupur Kupür bilgisine ait kupür bilgisi.
	 * @param strSeriNo Kupür bilgisine ait başlangıç seri no bilgisi.
	 * @param endSeriNo Kupür bilgisine ait bitiş seri no bilgisi.
	 * @param nominOrBearer Kupür bilgisine ait hamiline/nama bilgisi.
	 * @param divCouponNo Kupür bilgisine ait temettü kupon no bilgisi.
	 * @param priCouponNo Kupür bilgisine ait yeni pay alma kuponu bilgisi.
	 * @param isinMicOid Kupürün hangi kıymetten olduğunu bildiren kıymet bilgisi.
	 * @param addDefCodeOid Kupürün hangi ek tanımdan olduğunu bildiren ek tanım bilgisi.
	 * @param memOid Üye objid bilgisi.
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static void isPhysicAmountConvenient(String series, String seriesGroup, String kupur, String strSeriNo, String endSeriNo,
			String nominOrBearer, String divCouponNo, String priCouponNo, String isinMicOid, String addDefCodeOid, String memOid)
					throws KSPException {

		try {
			
			Session session = HibernateUtil.getSession();
			StringBuilder queryString = new StringBuilder();
			queryString.append( "select re from PhysicVirtueEntrance as re ");
			queryString.append("  where re.opStat in(:opStat1,:opStat2,:opStat3) ");
			queryString.append("    and re.addDefOid=:addDefOid ");
			queryString.append("    and re.divCouponNo=:divCouponNo ");
			queryString.append("    and re.isinMicOid=:isinMicOid ");
			queryString.append("    and re.mbrIdOid=:mbrIdOid ");
			queryString.append("    and re.priorCouponNo=:priorCouponNo ");
			queryString.append("    and re.recordStatus=:recordStatus ");
			queryString.append("    and re.shareName=:shareName ");
			queryString.append("    and re.toBearerOrToName=:toBearerOrToName " );
			queryString.append("    and ((re.startSrNo<=:startSrNo and re.endSrNo>=:startSrNo ) ");
			queryString.append("	  	or (re.startSrNo>=:startSrNo and re.endSrNo<=:endSrNo) ");
			queryString.append("		or (re.startSrNo<=:endSrNo   and re.endSrNo>=:endSrNo) ");
			queryString.append("		or (re.startSrNo<=:startSrNo and re.endSrNo>=:endSrNo)) ");
			
			if ("".equals(seriesGroup) || null == seriesGroup)
				queryString.append("and re.orderGroup is null ");
			else
				queryString.append("and re.orderGroup=:orderGroup ");
			
			if ("".equals(series) || null == series)
				queryString.append("and re.orderName is null ");
			else
				queryString.append("and re.orderName=:orderName ");
			
			Query<PhysicVirtueEntrance> query = session.createQuery(queryString.toString());
			query.setParameter("opStat1", "KO");
			query.setParameter("opStat2", "GR");
			query.setParameter("opStat3", "ON");
			query.setParameter("addDefOid", addDefCodeOid);
			query.setParameter("divCouponNo", divCouponNo);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter("mbrIdOid", memOid);
			
			if (!"".equals(seriesGroup) && null != seriesGroup)
				query.setParameter("orderGroup", seriesGroup);
			
			if (!"".equals(series) && null != series)
				query.setParameter("orderName", series);
			
			query.setParameter("priorCouponNo", priCouponNo);
			query.setParameter(QUERY_PARAM_RECORD_STATUS, "A");
			query.setParameter("shareName", new BigDecimal(kupur));
			query.setParameter("toBearerOrToName", nominOrBearer);
			query.setParameter("startSrNo", new BigDecimal(strSeriNo));
			query.setParameter("endSrNo", new BigDecimal(endSeriNo));

			List<PhysicVirtueEntrance> queryList = query.list();
			if (!queryList.isEmpty()) {
				throw new KSPException(ErrorConstants.H073_errorCode, "Başlangıç seri no ile bitiş seri no'yu kontrol edip tekrar giriniz.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Kıymet dönüşüm bakımı bilgilerini kabul onay için çeken metot.
	 * 
	 * @param messageId Mesaj objid bilgisi.
	 * @param orderNo Mesaj sıra numarası bilgisi.
	 * @return transferDetail İlgili mesaj bilgilerine ait olan dönüşüm bakım bilgilerini içeren {@link tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans AddDefCodeTrans} tipindeki nesne.
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static AddDefCodeTrans getAddDefTransInformation(String messageId, BigDecimal orderNo) throws KSPException {
		
		try {
			SP getMessageSP = new SP();
			getMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			getMessageSP.put("MESSAGE_ID", messageId);
			getMessageSP = ServiceExecuter.execute(getMessageSP);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select re ");
			queryBuilder.append("  from AddDefCodeTrans as re ");
			queryBuilder.append(" where re.msgIdOid=:msgno ");
			queryBuilder.append("   and re.msgSeqNo=:orderno ");
			queryBuilder.append("   and re.recordStatus=:recordStatus ");
			
			Session session = HibernateUtil.getSession();
			Query<AddDefCodeTrans> query = session.createQuery(queryBuilder.toString() );
			query.setParameter("msgno", getMessageSP.getAsString(PARAM_KEY_MESSAGE_OID));
			query.setParameter("orderno", orderNo);
			query.setParameter(QUERY_PARAM_RECORD_STATUS, "A");
			List<AddDefCodeTrans> queryList = query.list();
			if (queryList.isEmpty()) 
				throw new KSPException(ErrorConstants.M002_errorCode,"Mesaj Id=" + messageId + "ve Emir No=" + orderNo + "olan emrin sistemde kaydı bulunamadı");			
			else
				return  queryList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Verilen referans numarasına ait dönüşüm bilgilerini döner
	 * 
	 * @param refNo
	 * @return
	 * @throws Exception
	 */

	@SuppressWarnings("unchecked")
	public static AddDefCodeTrans getAddDefTransInformationByRefno(String refNo) throws KSPException {
		AddDefCodeTrans adt = null;
		try {
			Session session = HibernateUtil.getSession();
			String sqlStr = "select adt from AddDefCodeTrans as adt where adt.recordStatus=:recordStatus and adt.refNo = :refNo";
			Query<AddDefCodeTrans> query = session.createQuery(sqlStr);
			query.setParameter(QUERY_PARAM_RECORD_STATUS, "A");
			query.setParameter(QUERY_PARAM_REF_NO, new BigDecimal(refNo));

			List<AddDefCodeTrans> list = query.list();
			if (list.isEmpty()) 
				return adt;			
			else 
				adt = list.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return adt;
	}

	/**
	 * Sistemde var olan kabul onay bekleyen dönüşüm bakım bilgilerini çeken metot.
	 * 
	 * @return transferDetail Sistemde mevcut ilgili mesaj bilgilerine ait olan onay statüsündeki dönüşüm bakım bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static SP getAddDefTransInformationForApprove(String refNo) throws KSPException {
		SP transferDetail = new SP();
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder slqBuilder = new StringBuilder();
			slqBuilder.append("select re");
			slqBuilder.append("  from AddDefCodeTrans as re");
			slqBuilder.append(" where re.opStat=:opStat");
			slqBuilder.append("   and re.recordStatus=:recordStatus ");
			slqBuilder.append("   and re.transformDate=to_date(:transformDate, 'yyyymmdd')");
			
			if (!refNo.equals(""))
				slqBuilder.append(" and re.refNo = :refNo ");
			
			Query<AddDefCodeTrans> query = session.createQuery(slqBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.BP_APPROVE);
			query.setParameter(QUERY_PARAM_RECORD_STATUS, "A");
			query.setParameter("transformDate", new MKKDateTime(true).toDateString());
			if (!refNo.equals(""))
				query.setParameter(QUERY_PARAM_REF_NO, new BigDecimal(refNo));

			List<AddDefCodeTrans> it = query.list();
			for (int i = 0; i < it.size(); i++) {
				transferDetail.put(PARAM_KEY_LIST, i, PARAM_KEY_MESSAGE_OID, it.get(i).getMsgIdOid());
				transferDetail.put(PARAM_KEY_LIST, i, "ORDER_NO", it.get(i).getMsgSeqNo());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return transferDetail;
	}

	/**
	 * Sistemde yer alan üye id'si verilmiş üyeye ait bilgileri döndüren metot.
	 * 
	 * @param investorMember Yatırımcı üye kodu.
	 * @return memberOutSP Sistemde yer alan ilgili yatırımcının bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getMemberById(String investorMember, String senderType) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put(PARAM_KEY_MEMBER_ID, investorMember);
		SP memberOutSP;

		memberOutSP = ServiceExecuter.execute(memberSP);
		if (memberOutSP.isEmpty()) {
			if (senderType.equals(KSPConstants.SENDER))
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye tanımlı değildir.");
			else if (senderType.equals(KSPConstants.RECEIVER))
				throw new KSPException(ErrorConstants.U052_errorCode, "Alan Üye tanımlı değildir.");
		}

		if (memberSP.isEmpty()) {
			if (senderType.equals(KSPConstants.SENDER))
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye tanımlı değildir.");
			else if (senderType.equals(KSPConstants.RECEIVER))
				throw new KSPException(ErrorConstants.U052_errorCode, "Alan Üye tanımlı değildir.");
		}
		return memberOutSP;
	}

	/**
	 * İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot.
	 * 
	 * @param isinMicOid Kıymet objidsi
	 * @return securityOutSP Sistemde kayıtlı olan kıymetin bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 */
	public static SP getSecurityByOid(String isinMicOid) throws KSPException {
		SP securitySP = new SP();
		securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		securitySP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		SP securityOutSP = ServiceExecuter.execute(securitySP);

		if (securityOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H001_errorCode, "Isin ya da Mic tanımlı değil.");
		}

		return securityOutSP;
	}

	/**
	 * İlgili ISIN ve MIC'in sistemde tanımlı olan bilgilerini çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @param mic MIC bilgisi.
	 * @return securityOutSP Sistemde kayıtlı olan ilgili ISIN ve MIC bilgilerine karşılık gelen kıymetin bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getSecurityByIsinMic(String isin, String mic) throws KSPException {
		SP securitySP = new SP();
		securitySP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		securitySP.put(PARAM_KEY_ISIN, isin);
		securitySP.put(PARAM_KEY_MIC, mic);
		SP securityOutSP = ServiceExecuter.execute(securitySP);
		if (securityOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H001_errorCode, isin + " no'lu isin ya da " + mic + " no'lu mic tanımlı değil.");
		
		return securityOutSP;
	}

	/**
	 * Parametre olarak gönderilen bilgilere ait olan üyenin istekte bulunduğu fonksiyon üzerinde yetkisinin olup olmadığı bilgisini kontrol eden metot.
	 * 
	 * @param userCode Kullanıcı kodu bilgisi.
	 * @param mbrId Üye kodu bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgPurpose Mesaj işlevi bilgisi.
	 * @return hasPrivilegeOutSP İlgili bilgilere göre o menüyü ya da fonksiyonu kullanan kişinin hakkının bulunup bulunmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 */
	public static SP hasPrivilege(String userCode, String mbrId, String messageType, String messagePurpose) throws KSPException {
		SP hasPrivilegeSP = new SP();

		hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		hasPrivilegeSP.put(PARAM_KEY_USER_CODE, userCode);
		hasPrivilegeSP.put(PARAM_KEY_MBR_ID, mbrId);
		hasPrivilegeSP.put(PARAM_KEY_MSG_TYPE, messageType);
		hasPrivilegeSP.put(PARAM_KEY_MSG_PURPOSE, messagePurpose);

		SP spout = ServiceExecuter.execute(hasPrivilegeSP);

		if (!spout.existsKey(PARAM_KEY_AUTH_ID_OID)) 
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
		
		return spout;
	}

	/**
	 * Hesap objid'si bilgisine göre sistemden ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param accountOid Hesap objid'si.
	 * @return accountOutSP Sistemde kayıtlı olan ilgili hesaba ait hesap bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getAccountByOid(String accountOid) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put("OID", accountOid);
		SP accountOutSP = ServiceExecuter.execute(accountSP);

		if (accountOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.Y001_errorCode, "Hesap tanımlı değil.");
		
		return accountOutSP;
	}

	/**
	 * Üye id'si ve hesap numarası bilgilerine göre sistemden ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param mbrId Üye kodu bilgisi.
	 * @param accNo Hesap numarası bilgisi.
	 * @return accountOutSP Sistemde yer alan ilgili üyeye ve hesap numarasına ait hesap bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getAccountById(String mbrId, String accNo) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put(PARAM_KEY_MEMBER_ID, mbrId);
		accountSP.put(PARAM_KEY_ACC_NO, accNo);
		SP accountOutSP = ServiceExecuter.execute(accountSP);

		if (accountOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.Y001_errorCode, String.format("%s no'lu üye veya  %s hesap no tanımlı değil.", mbrId, accNo ));
		
		return accountOutSP;
	}

	/**
	 * Sistemde yer alan üye objid'si verilmiş üyeye ait bilgileri döndüren metot.
	 * 
	 * @param investorMember Yatırımcı üye koduna ait objid bilgisi.
	 * @return memberOutSP Sistemde yer alan ilgili yatırımcının bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getMemberByOid(String investorMember) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSP.put(PARAM_KEY_OID, investorMember);
		return ServiceExecuter.execute(memberSP);
	}

	/**
	 * Gönderilen ek tanım, hesap objid, alt hesap objid, kıymet objid'sine göre sistemdeki bakiyeyi çeken metot.
	 * 
	 * @param addDefCodeOid Ke tanım objid'si.
	 * @param invAccOid Hesap numarası objid'si.
	 * @param subAccOid Alt hesap objid'si.
	 * @param isinMicOid Kıymet objid'si.
	 * @return balanceOutSP İlgili bilgilere uygun olan bakiye bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getBalance(String addDefCodeOid, String invAccOid, String subAccOid, String isinMicOid, String mbrIdOid) throws KSPException {
		SP balanceSP = new SP();
		balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		balanceSP.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);
		balanceSP.put(PARAM_KEY_ACCOUNT_OID, invAccOid);
		
		if (StringUtils.isNotEmpty(subAccOid))
			balanceSP.put(PARAM_KEY_SUBACCOUNT_OID, subAccOid);
		
		balanceSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		balanceSP.put(PARAM_KEY_MBR_ID_OID, mbrIdOid);
		balanceSP.put(PARAM_KEY_BALANCE, "0");

		SP balanceOutSP = ServiceExecuter.execute(balanceSP);

		if (balanceOutSP.get(PARAM_KEY_BALANCE_COUNT).toInteger() == 0) 
			balanceOutSP.put(PARAM_KEY_BALANCE, "0");		

		return balanceOutSP;
	}

	/**
	 * Objid'si verilmiş ek tanım bilgilerini sistemden çeken metot.
	 * 
	 * @param secAddDefOid Ek tanım objid'si.
	 * @return secAddDefOutSP İlgili ek tanıma ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getSecAddDefByOid(String secAddDefOid) throws KSPException {
		SP secAddDefSP = new SP();
		secAddDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		secAddDefSP.put("ADD_DEF_OID", secAddDefOid);
		SP secAddDefOutSP = ServiceExecuter.execute(secAddDefSP);
		if (secAddDefOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek tanım tanımlı değil.");
		
		return secAddDefOutSP;
	}

	/**
	 * ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @return secIsinByIdOutSP İlgili ISIN'e ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getSecIsinById(String isin) throws KSPException {
		SP secIsinByIdSP = new SP();
		secIsinByIdSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		secIsinByIdSP.put(PARAM_KEY_ISIN, isin);
		SP secIsinByIdOutSP = ServiceExecuter.execute(secIsinByIdSP);
		if (secIsinByIdOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H049_errorCode, isin + " no'lu isin tanımlı değil.");
		
		return secIsinByIdOutSP;
	}

	/**
	 * ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @return secIsinByIdOutSP İlgili ISIN'e ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static String getMbrIdOidByIsinMicOid(String isinMicOid) throws KSPException {
		SP secIsinByIdSP = new SP();
		secIsinByIdSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		secIsinByIdSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		SP secIsinByIdOutSP = ServiceExecuter.execute(secIsinByIdSP);
		if (secIsinByIdOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H049_errorCode, isinMicOid + " no'lu isin tanımlı değil.");
		
		return secIsinByIdOutSP.getAsString(PARAM_KEY_MBR_ID_OID);
	}

	/**
	 * Gönderilen ek tanım ile o ek tanıma ait bütün bilgileri sistemden çeken metot.
	 * 
	 * @param secAddDefId Ek tanım kodu bilgisi.
	 * @return secAddDefByIdOutSP İlgili ek tanıma ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getSecAddDefById(String secAddDefId) throws KSPException {
		SP secAddDefByIdSP = new SP();
		secAddDefByIdSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		secAddDefByIdSP.put(PARAM_KEY_ADD_DEF_CODE, secAddDefId);
		SP secAddDefByIdOutSP = ServiceExecuter.execute(secAddDefByIdSP);
		if (secAddDefByIdOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { secAddDefId });
		
		return secAddDefByIdOutSP;
	}

	/**
	 * Gönderilen talimat koduna göre sistemde yer alan ilgili talimat bilgisini çeken metot.
	 * 
	 * @param instCode Talimat kodu bilgisi.
	 * @return findInstructionOutSP İlgili talimat koduna ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP findInstCodeOidByCode(String instCode) throws KSPException {
		SP findInstructionSP = new SP();
		findInstructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		findInstructionSP.put("MKK_INST_CODE", instCode);
		SP findInstructionOutSP = ServiceExecuter.execute(findInstructionSP);
		if (findInstructionOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.TM260_errorCode, instCode + " tanımlı değil.");
		
		return findInstructionOutSP;
	}

	/**
	 * Alt hesap numarasına göre objid'sini çeken metot.
	 * 
	 * @param subAccCode Alt hesap kodu bilgisi.
	 * @return subAccOutSP İlgili alt hesaba ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getSubAccountFromCode(String subAccCode) throws KSPException {
		SP subAccSP = new SP();
		subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccSP.put("subAccCode", subAccCode);
		SP subAccOutSP = ServiceExecuter.execute(subAccSP);
		if (subAccOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.Y007_errorCode, "Alt Hesap tanımlı değildir", new String[] { subAccCode });
		
		return subAccOutSP;
	}

	/**
	 * Alt hesap objid'si ile sistemde yer alan bu objid'ye karşılık gelen alt hesabın kodunu çeken metot.
	 * 
	 * @param AccOid Alt hesap objid'si.
	 * @return subAccOutSP İlgili alt hesaba ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getSubAccountFromOid(String subAccOid) throws KSPException {
		SP subAccSP = new SP();
		subAccSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		subAccSP.put("subAccOid", subAccOid);
		SP subAccOutSP = ServiceExecuter.execute(subAccSP);
		if (subAccOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.Y007_errorCode, subAccOid + " tanımlı değil.");
		
		return subAccOutSP;
	}

	/**
	 * Üye ve hesap sınıfı ile ilgili hesabın objid'sini çeken metot.
	 * 
	 * @param mbrId Üye kodu bilgisi.
	 * @param accClass Hesap sınıfı bilgisi.
	 * @return accountByClassOutSP İlgili üyeye ve hesap sınıfına ait hesap bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getAccountByClass(String mbrId, String accClass) throws KSPException {
		SP accountByClassSP = new SP();
		accountByClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		accountByClassSP.put(PARAM_KEY_MEMBER_ID, mbrId);
		accountByClassSP.put(PARAM_KEY_ACC_CLASS, accClass);

		SP accountByClassOutSP = ServiceExecuter.execute(accountByClassSP);
		if (accountByClassOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.Y001_errorCode, mbrId + " ait ilgili hesap tanımlı değil.");
		
		return accountByClassOutSP;
	}

	/**
	 * Gönderilen ek tanım ile o ek tanıma ait bütün bilgileri sistemden çeken metot.
	 * 
	 * @param addDefCode Ek tanım kodu bilgisi.
	 * @return secAddDefOutSP İlgili ek tanıma ait bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getSecAddDef(String addDefCode) throws KSPException {
		SP secAddDefSP = new SP();
		secAddDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		secAddDefSP.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
		SP secAddDefOutSP = ServiceExecuter.execute(secAddDefSP);
		if (secAddDefOutSP.isEmpty())
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });
		
		return secAddDefOutSP;
	}

	/**
	 * Gönderilen hesap bilgilerine göre o hesabın geçerliliğini kontrol edip ilgili hesaba ait bilgileri çeken metot.
	 * 
	 * @param mbrid Kontrol edilecek olan üye kodu bilgisi.
	 * @param accNo Kontrol edilecek olan üyeye ait hesap no bilgisi.
	 * @param userType Kontrol edilecek olan kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyonu bilgisi.
	 * @param sendReceive Gönderen/Alan bilgisi.
	 * @param mic MIC bilgisi.
	 * @return accountOutSP İlgili hesabın uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP validateAccount(String mbrid, String accNo, String userType, String msgType, String msgFunc, String sendReceive, String mic)
			throws KSPException {
		
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		accountSP.put(PARAM_KEY_MEMBER_ID, mbrid);
		accountSP.put(PARAM_KEY_ACC_NO, accNo);
		accountSP.put(PARAM_KEY_USER_TYPE, userType);
		accountSP.put(PARAM_KEY_MSG_TYPE, msgType);
		accountSP.put(PARAM_KEY_MSG_FUNCTION, msgFunc);
		accountSP.put(PARAM_KEY_SEND_OR_RECEIVE, sendReceive);
		accountSP.put(PARAM_KEY_MIC_CODE, mic);
		
		return  ServiceExecuter.execute(accountSP);
	}

	/**
	 * Parametre olarak geçen bilgilerle kupür tablosunda uygun kayıdın olup olmadığını kontrol eden metot.
	 * 
	 * @param series Kupür bilgisine ait tertip bilgisi.
	 * @param seriesGroup Kupür bilgisine ait tertip grubu bilgisi.
	 * @param kupur Kupür bilgisine ait kupür bilgisi.
	 * @param nominOrBearer Kupür bilgisine ait hamiline/nama bilgisi.
	 * @param divCouponNo Kupür bilgisine ait temettü kupon no bilgisi.
	 * @param priCouponNo Kupür bilgisine ait yeni pay alma kuponu bilgisi.
	 * @param isin ISIN kodu bilgisi.
	 * @param addDefCode Ek tanım kodu bilgisi.
	 * @return denominationOutSP Gönderilen paket içerisinde yer alan bilgilere uygun kupür tablosunda kayıdın olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getDenomination(String series, String seriesGroup, String kupur, String nominOrBearer, String divCouponNo, String priCouponNo,
			String isin, String addDefCode, String currOid, BigDecimal startSeriNo, BigDecimal endSeriNo) throws KSPException {
		SP denominationSP = new SP();
		denominationSP.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION_US);
		denominationSP.put(PARAM_KEY_ISIN_CODE, isin);
		denominationSP.put(PARAM_KEY_SERIES, series);
		denominationSP.put(PARAM_KEY_SERIES_GROUP, seriesGroup);
		denominationSP.put(PARAM_KEY_KUPUR, kupur);
		denominationSP.put(PARAM_KEY_NOMINEE_BEARER, nominOrBearer);
		denominationSP.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
		denominationSP.put(PARAM_KEY_CURR_CODE_OID, currOid);
		denominationSP.put(PARAM_KEY_ILKSERINO, startSeriNo.toString());
		denominationSP.put(PARAM_KEY_SONSERINO, endSeriNo.toString());
		denominationSP.put("STAT_ALL", "");

		if (divCouponNo != null)
			denominationSP.put("DIVIDENT_COUPON", divCouponNo);

		if (priCouponNo != null)
			denominationSP.put("PREEMPTIVE_COUPON", priCouponNo);

		return ServiceExecuter.execute(denominationSP);
	}

	/**
	 * Parametre olarak geçen bilgilerle kupür tablosunda uygun kayıdın olup olmadığını kontrol eden metot.
	 * 
	 * @param series Kupür bilgisine ait tertip bilgisi.
	 * @param seriesGroup Kupür bilgisine ait tertip grubu bilgisi.
	 * @param kupur Kupür bilgisine ait kupür bilgisi.
	 * @param nominOrBearer Kupür bilgisine ait hamiline/nama bilgisi.
	 * @param divCouponNo Kupür bilgisine ait temettü kupon no bilgisi.
	 * @param priCouponNo Kupür bilgisine ait yeni pay alma kuponu bilgisi.
	 * @param isin ISIN kodu bilgisi.
	 * @param addDefCode Ek tanım kodu bilgisi.
	 * @return denominationOutSP Gönderilen paket içerisinde yer alan bilgilere uygun kupür tablosunda kayıdın olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getDenomination(String series, String seriesGroup, String kupur, String nominOrBearer, String isin, String addDefCode,
			String currOid, BigDecimal startSeriNo, BigDecimal endSeriNo) throws KSPException {
		SP denominationSP = new SP();
		denominationSP.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION_US);
		denominationSP.put(PARAM_KEY_ISIN_CODE, isin);
		denominationSP.put(PARAM_KEY_SERIES, series);
		denominationSP.put(PARAM_KEY_SERIES_GROUP, seriesGroup);
		denominationSP.put(PARAM_KEY_KUPUR, kupur);
		denominationSP.put(PARAM_KEY_NOMINEE_BEARER, nominOrBearer);
		denominationSP.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
		denominationSP.put(PARAM_KEY_CURR_CODE_OID, currOid);
		denominationSP.put(PARAM_KEY_ILKSERINO, startSeriNo.toString());
		denominationSP.put(PARAM_KEY_SONSERINO, endSeriNo.toString());
		denominationSP.put("STAT_ALL", "");

		SP denominationOutSP = ServiceExecuter.execute(denominationSP);
		if (denominationOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H051_errorCode,
					String.format("%s ISIN'li, %s Ek tanimli, %s Hamiline/Nama'li, %s tertip no'lu , %s tertip grup no'lu, %s küpür no'lu girilen aralıkta bir kayit bulunamadi.", isin, addDefCode, nominOrBearer, series, seriesGroup, kupur));
		
		return denominationOutSP;
	}

	/**
	 * Sistemden unique referans numarası bilgisini çeken metot.
	 * 
	 * @param sequence Hangi sequence tipinde bilginin çekileceği bilgisi.
	 * @return refNo Sistemden çekilen {@link java.lang.String String} nesnesi tipindeki referans numarası bilgisi.
	 * @throws Exception
	 */
	public static String getRefNo(String sequence) throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator(sequence);			 
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public static String getErrorDesc(String errorCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<ErrorCode> query = session.createQuery("select err from ErrorCode err where err.errorCode =:errorCode ");
			query.setParameter("errorCode", errorCode);
			ErrorCode error = query.list().get(0);
			return error.getErrorDesc();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			return null;
		}
	}

	/**
	 * Gönderilen kullanıcı bilgilerine göre o üyenin geçerliliğini kontrol eden metot.
	 * 
	 * @param mbrid Kontrol edilecek olan üyenin üye kodu bilgisi.
	 * @param mic MIC bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyonu bilgisi.
	 * @param sendReceive Gönderen/Alan bilgisi.
	 * @return memberOutSP İlgili üyenin kodunu ve objid'sini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP validateMember(String mbrid, String mic, String userType, String msgType, String msgFunc, String sendReceive)
			throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		memberSP.put(PARAM_KEY_MEMBER_ID, mbrid);
		memberSP.put("MIC_CODE", mic);
		memberSP.put(PARAM_KEY_USER_TYPE, userType);
		memberSP.put(PARAM_KEY_MSG_TYPE, msgType);
		memberSP.put(PARAM_KEY_MSG_FUNCTION, msgFunc);
		memberSP.put("SEND_OR_RECEIVE", sendReceive);

		return ServiceExecuter.execute(memberSP);
	}

	/**
	 * Gönderilen kıymet bilgilerine göre o kıymetin geçerliliğini kontrol edip ilgili kıymete ait objid'yi çeken metot.
	 * 
	 * @param isin ISIN bilgisi.
	 * @param mic MIC bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyon bilgisi.
	 * @return isinOutSP İlgili ISIN'in uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP validateISIN(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP isinSP = new SP();
		isinSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinSP.put(PARAM_KEY_ISIN, isin);
		isinSP.put("MIC", mic);
		isinSP.put(PARAM_KEY_USER_TYPE, userType);
		isinSP.put(PARAM_KEY_MSG_TYPE, msgType);
		isinSP.put(PARAM_KEY_MSG_FUNCTION, msgFunc);
		return  ServiceExecuter.execute(isinSP);
	}

	/**
	 * Gönderilen ek tanım bilgilerine göre o ek tanımın geçerliliğini kontrol edip ilgili ek tanıma ait bilgileri çeken metot.
	 * 
	 * @param addDefCode Kontrol edilecek olan ek tanım bilgisi.
	 * @param userType Kullanıcı tipi bilgisi.
	 * @param msgType Mesaj tipi bilgisi.
	 * @param msgFunc Mesaj fonksiyonu bilgisi.
	 * @return senderAccountOutSP İlgili ek tanımın uygunluğunu ve sistemde kaydının olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP validateAddDef(String addDefCode, String userType, String msgType, String msgFunc, String senderReceiver, String mbrId)
			throws KSPException {
		SP addDefSP = new SP();
		addDefSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		addDefSP.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
		addDefSP.put(PARAM_KEY_USER_TYPE, userType);
		addDefSP.put(PARAM_KEY_MSG_TYPE, msgType);
		addDefSP.put(PARAM_KEY_MSG_FUNCTION, msgFunc);
		addDefSP.put(PARAM_KEY_SENDER_RECEIVER, senderReceiver);
		addDefSP.put(PARAM_KEY_MBR_ID, mbrId);

		return ServiceExecuter.execute(addDefSP);
	}

	/**
	 * MKK sicil numarası bilgisi verilmiş olan yatırımcının bilgilerini dönen metot.
	 * 
	 * @param regNo MKK sicil numarası bilgisi.
	 * @return senderAccountOutSP Yatırımcı bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP getInvestorByRegNo(BigDecimal regNo) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		senderAccountSP.put("CRI_REG_NO", regNo);
		senderAccountSP.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
		SP senderAccountOutSP = ServiceExecuter.execute(senderAccountSP);
		if (senderAccountOutSP.isEmpty())
			throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil no'su tanımlı olmalıdır.");

		return senderAccountOutSP;
	}

	public static SP getInvestorByAccOid(String oid) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		senderAccountSP.put(PARAM_KEY_ACC_OID, oid);
		SP senderAccountOutSP = ServiceExecuter.execute(senderAccountSP);
		if (senderAccountOutSP.isEmpty())
			throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil no'su tanımlı olmalıdır.");

		return senderAccountOutSP;
	}

	public static SP getInvByAccOid(String oid) throws KSPException {
		SP senderAccountSP = new SP();
		senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		senderAccountSP.put(PARAM_KEY_ACC_OID, oid);
		
		return ServiceExecuter.execute(senderAccountSP);
	}

	/**
	 * Parametre olarak gönderilmiş paket içerisindeki uygun bilgiyi kupür tablosunda güncelleyen ve kaydileşme durumunu evet'e çeviren metot.
	 * 
	 * @param spin Kupür tablosunda güncellenmesi istenen bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return senderAccountOutSP Kupür tablosundaki uygun kaydın güncellenme bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP updateDenomination(SP spin) throws KSPException {
		SP senderAccountOutSP = new SP();
		SP denoSp;

		String isin = spin.getAsString(PARAM_KEY_ISIN);
		String addDefCode = spin.getAsString(PARAM_KEY_ADD_DEF_CODE);
		String firstSerialNo = spin.getAsString("START_SERIAL_NO");
		String lastSerialNo = spin.getAsString("END_SERIAL_NO");
		String series = spin.getAsString(PARAM_KEY_SERIES);
		String seriesGroup = spin.getAsString(PARAM_KEY_SERIES_GROUP);
		String kupur = spin.getAsString(PARAM_KEY_KUPUR);
		String nomineeBearer = spin.getAsString(PARAM_KEY_NOMINEE_BEARER);
		String dividentCouponNo = spin.getAsString("DIVIDENT_COUPON_NO");
		String preEmptiveCouponNo = spin.getAsString("PREEMPTIVE_COUPON_NO");
		String paraBirimi = spin.getAsString("PARABIRIMI");
		String curCodeOid = spin.getAsString("CUR_CODE_OID");

		denoSp = getDenomination(series, seriesGroup, kupur, nomineeBearer, dividentCouponNo, preEmptiveCouponNo, isin, addDefCode, curCodeOid,
				new BigDecimal(firstSerialNo), new BigDecimal(lastSerialNo));

		for (int trn = 0; trn < denoSp.getSize(PARAM_KEY_LIST); trn++) {
			String demStat = "Y";
			String circulationStat = denoSp.getAsString(PARAM_KEY_LIST, trn, "CANCEL_STAT");
			SP newDenoSp = new SP();
			newDenoSp.setServiceName(MksServiceEnum.SECURITIES_UPDATE_DENOMINATION_US);
			newDenoSp.putAll(spin);
			newDenoSp.put(PARAM_KEY_ISIN, isin);
			newDenoSp.put("EKTANIMKODU", addDefCode);
			newDenoSp.put(PARAM_KEY_ILKSERINO, firstSerialNo);
			newDenoSp.put(PARAM_KEY_SONSERINO, lastSerialNo);
			newDenoSp.put("TERTIBI", series);
			newDenoSp.put("TERTIPGRUBU", seriesGroup);
			newDenoSp.put(PARAM_KEY_KUPUR, kupur);
			newDenoSp.put("ADET", ((new BigDecimal(lastSerialNo)).subtract((new BigDecimal(firstSerialNo)))).add(new BigDecimal(1)));
			newDenoSp.put("HAMILMINAMILMI", nomineeBearer);
			newDenoSp.put("TEMETTUKUPONNO", dividentCouponNo);
			newDenoSp.put("RUCHANKUPONNO", preEmptiveCouponNo);
			newDenoSp.put("DOLASIMDURUMU", circulationStat);
			newDenoSp.put("IMHADURUMU", denoSp.getAsString(PARAM_KEY_LIST, trn, "DESTRUCTION_STAT"));
			newDenoSp.put("KAYDILESMEDURUMU", demStat);
			newDenoSp.put("SPKKAYITDURUMU", denoSp.getAsString(PARAM_KEY_LIST, trn, "CMB_REC_STAT"));
			newDenoSp.put("OPPOSEDURUMU", "N");
			newDenoSp.put(PARAM_KEY_ORDER_INDEX, 0);
			newDenoSp.put("OPPOSE_ID_OID", "");
			newDenoSp.put("PARABIRIMI", paraBirimi);

			newDenoSp = ServiceExecuter.execute(newDenoSp);
		}
		return senderAccountOutSP;
	}

	/**
	 * Gönderilen kıymetin hak kullanım kapsamında rüçhan bilgisinin olup olmadığı bilgisini 'IP' olmayan kayitlar icin dönen metot.
	 * 
	 * @param isinMicOid Kıymet objid bilgisi.
	 * @return ruOutSP Kıymetin hak kullanımla ilgili Rüçhan bilgisinin olup olmadığının bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static SP isRuExistNotCancelled(String isinMicOid) throws KSPException {
		SP ruSP = new SP();
		ruSP.setServiceName(MksServiceEnum.MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_NOT_CANCELLED);
		ruSP.put(PARAM_KEY_HK_ISIN_MIC_OID, isinMicOid);
		SP ruOutSP = ServiceExecuter.execute(ruSP);
		if (ruOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H001_errorCode, EXCEPTION_KEY_ISIN_MIC_NOT_DEFINE);
		
		return ruOutSP;
	}

	/**
	 * Gönderilen kıymetin hak kullanım kapsamında rüçhan bilgisinin ilgili tarihe ait bilgisinin olup olmadığı bilgisini dönen metot.
	 * 
	 * @param isinMicOid Kıymet objid bilgisi.
	 * @param transDate Kıymete ait geçerlilik tarih bilgisi.
	 * @return ruOutSP Gönderilen kıymetin hak kullanım kapsamında rüçhan bilgisinin ilgili tarihe ait bilgisinin olup olmadığı bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 */
	public static SP isRuExistsAtDateForIsin(String isinMicOid, MKKDateTime transDate) throws KSPException {
		SP ruSP = new SP();
		ruSP.setServiceName(MksServiceEnum.MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_DATE);
		ruSP.put(PARAM_KEY_HK_ISIN_MIC_OID, isinMicOid);
		ruSP.put(PARAM_KEY_HK_TODAY, transDate.toString());
		SP ruOutSP = ServiceExecuter.execute(ruSP);
		if (ruOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H001_errorCode, EXCEPTION_KEY_ISIN_MIC_NOT_DEFINE);
		
		return ruOutSP;
	}


	public static boolean isRuExistsAtDate(String isinMicOid, MKKDateTime transDate, MKKDateTime akTransfAppDate) throws KSPException {
		SP ruSP = new SP();
		ruSP.setServiceName(MksServiceEnum.MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_DATE);
		ruSP.put("HK_ISIN_MIC_OID", isinMicOid);
		ruSP.put("HK_TODAY", transDate.toString());
		ruSP.put("TRANS_DATE", transDate.toString());
		ruSP.put("AK_TRANSF_APP_DATE", MKKDateTimeUtil.addDays(akTransfAppDate, 1).toString());
		ruSP.put("CHECK_BP16_HK_CONTROL_NOTIF", "1");
		SP ruOutSP = ServiceExecuter.execute(ruSP);

		if (ruOutSP.isEmpty()) 
			throw new KSPException(ErrorConstants.H001_errorCode, EXCEPTION_KEY_ISIN_MIC_NOT_DEFINE);
				
		return ruOutSP.getAsString("RU_EXIST_FOR_AK_TRANSF_APP_DATE").equals("1");		
	}

	public static String getMicFromIsinMicOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);

		spIn = ServiceExecuter.execute(spIn);
		return spIn.getAsString("MIC");
	}

	/**
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static String getIsinFromIsinMicOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);

		spIn = ServiceExecuter.execute(spIn);
		return spIn.getAsString(PARAM_KEY_ISIN);
	}

	public static String getIsinStatFromIsinMicOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);

		spIn = ServiceExecuter.execute(spIn);
		return spIn.getAsString("SEC_STAT");
	}

	/**
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static String getIsinMicOidFromIsin(String isin, String mic) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_ISIN, isin);
		spIn.put("MIC", mic);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn = ServiceExecuter.execute(spIn);
		return spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
	}

	public static SP getIsinMicsFromIsin(String isin) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put(PARAM_KEY_ISIN, isin);
		return ServiceExecuter.execute(spIn);
	}

	public static void updateIsinStatFromIsinMicOid(String isinMicOid, String secStat, String msgIdOid) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		spIn.put("SEC_STAT", secStat);
		spIn.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		spIn.setServiceName(MksServiceEnum.UPDATE_ISINMIC_SEC_STAT);

		ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static String getAddDefCodeFromAddDefOid(String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("ADD_DEF_OID", addDefOid);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);

		spIn = ServiceExecuter.execute(spIn);
		return spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
	}

	public static String getCurrenciesOidFromCode(String code) throws KSPException {

		Currency curr = new CurrencyModel().findByCurrencyCode(code);

		if (curr == null)
			throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

		return curr.getObjid();
	}

	public static String getCurrenciesCodeFromOid(String oid) throws KSPException {

		Currency curr = CacheHelper.getCacheByOid(oid, Currency.class);

		if (curr == null) 
			throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));
		
		return curr.getCurrencyCode();
	}

	public static void makeNotification(SP spin, String orderIndex, String errorCode, String errorDescription, String purpose, boolean newTx) throws KSPException {
		SP spNotification = new SP();

		if (StringUtils.isEmpty(orderIndex) || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
			orderIndex = "1";

		if (StringUtils.isEmpty(errorCode))
			errorCode = ErrorConstants._0000_errorCode;

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		spNotification.put(PARAM_KEY_ERROR_CODE, errorCode);
		spNotification.put(PARAM_KEY_ERROR_DETAILS, errorDescription);
		if (StringUtils.isNotEmpty(purpose)) {
			spNotification.put(PARAM_KEY_PURPOSE, purpose);
			if (spNotification.existsKey(PARAM_KEY_MSG_FUNCTION_OID))
				spNotification.remove(PARAM_KEY_MSG_FUNCTION_OID);
		}

		if (newTx)
			ServiceExecuter.executeInNewTx(spNotification);
		else
			ServiceExecuter.execute(spNotification);
	}

	public static void makeNotificationInNewTrx(SP spin, String errorCode, String errorDescription, String purpose) throws KSPException {
		makeNotification(spin, null, errorCode, errorDescription, purpose, true);
	}

	public static void callNotification(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTx) throws KSPException {
		makeNotification(spin, orderIndex, errorCode, errorDescription, null, newTx);
	}

	public static void callNotificationInNewTx(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {
		makeNotification(spin, orderIndex, errorCode, errorDescription, null, true);
	}

	public static void controleInvestor(String invOid, String rcvMbrIdOid, String toAccOid) throws KSPException {
		/* BP10 3.a.v Yatırımcı Sicil No Kontrolü */
		SP temp = new SP();
		temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
		temp.put(PARAM_KEY_OID, invOid);
		temp.put(PARAM_KEY_INV_STAT, "");
		temp = ServiceExecuter.execute(temp);

		if (temp.isEmpty()) 
			throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil numarası tanımlı olmalıdır.");
		
		temp.clear();

		boolean isMemberInvestor = false;

		temp.setServiceName(MksServiceEnum.IS_INVESTOR_DEFINED_IN_MBR_BY_OID);
		temp.put(PARAM_KEY_REGISTRY_NO_OID, invOid);
		temp.put(PARAM_KEY_MBR_ID_OID, rcvMbrIdOid);
		temp.put(PARAM_KEY_ACC_OID, toAccOid);

		temp = ServiceExecuter.execute(temp);

		if (temp.getAsString("RESULT").equals("TRUE"))
			isMemberInvestor = true;

		if (!isMemberInvestor) 
			throw new KSPException(ErrorConstants.Y216_errorCode, "Yatırımcı sicil numarası üye koduna ve hesap numarasına ait olmalıdır. ");
		
	}

	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	public static BigDecimal normalize(BigDecimal number) {
		try {
			while (true) {
				number = number.setScale(number.scale() - 1);
			}
		}
		catch (ArithmeticException e) {
			return number;
		}
	}

	/**
	 * @author abaser
	 * @param spIn
	 * @return
	 * @throws Exception
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BP_GET_CURRENCIES_DATA)
	public SP returnIncomeSegmentListByCurrCodeOid(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			StringBuilder sqlBuilder = new StringBuilder();
			sqlBuilder.append("select pve");
			sqlBuilder.append("  from PhysicVirtueEntrance as pve,");
			sqlBuilder.append("       Currency curr");
			sqlBuilder.append( "where pve.currencyOid=curr.objid");
			sqlBuilder.append("       and curr.currencyCode=:currCode");
			
			Session session = HibernateUtil.getSession();

			Query<PhysicVirtueEntrance> query = session.createQuery(sqlBuilder.toString());

			query.setParameter("currCode", spIn.getAsString("CURR_CODE"));

			int row = 0;
			
			List<PhysicVirtueEntrance> physicVirtueEntranceList = query.list();
			
			for (PhysicVirtueEntrance physicVirtueEntrance : physicVirtueEntranceList) {
				spOut.put("CORE_DATA", row, PARAM_KEY_CURR_CODE_OID, physicVirtueEntrance.getCurrencyOid());
				row++;
			}
			
			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			return null;
		}
	}

	/*
	 * Temerrüt Listesini SP olarak döner.
	 * 
	 * @param isinMicOid
	 * 
	 * @param addDefCodeOid
	 * 
	 * @param date
	 * 
	 * @return
	 * 
	 * @throws KSPException
	 */
	public static SP getTemerrutList(String isinMicOid, String addDefCodeOid, String date) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SDD_GET_INV_SEC_DEFAULTS);
		spIn.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		spIn.put("SETTLEMENT_DATE", date);
		spIn.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);

		return ServiceExecuter.execute(spIn);
	}

	/**
	 * <I>Service Name:</I> <b>UNKNOWNSHARE_IS_ACCOUNT_AVAILABLE</b> <br>
	 * input : ACCOUNT_OID <br>
	 * output: EXIST
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.UNKNOWNSHARE_IS_ACCOUNT_AVAILABLE)
	public SP isAccountAvailable(SP spin) throws KSPException {
		SP spout = new SP();
		spout.put(PARAM_KEY_EXIST, false);
		Session session = null;
		try {
			String accOid = spin.getAsString("ACCOUNT_OID");
			session = HibernateUtil.getSession();

			StringBuilder queryRunInfo = new StringBuilder(	"select physicEntrance from PhysicVirtueEntrance physicEntrance where physicEntrance.invAccNoOid=:invAccNoOid");
			Query<PhysicVirtueEntrance> result = session.createQuery(queryRunInfo.toString());
			result.setParameter("invAccNoOid", accOid);

			List<PhysicVirtueEntrance> list = result.list();
			if (!list.isEmpty())
				spout.put(PARAM_KEY_EXIST, true);

			queryRunInfo = new StringBuilder("select unknownShare from UnknownShare unknownShare where unknownShare.invAccIdOid=:invAccIdOid");
			Query<UnknownShare> resultUnknownShare = session.createQuery(queryRunInfo.toString());
			resultUnknownShare.setParameter("invAccIdOid", accOid);

			List<UnknownShare> listUnknownShare = resultUnknownShare.list();
			if (!listUnknownShare.isEmpty())
				spout.put(PARAM_KEY_EXIST, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BP_UPDATE_REGISTRY_NO_OID_GET_OBJID)
	public SP updateRegistryNo(SP spIn) throws KSPException {
		SP spOut = new SP();
		spOut.put(PARAM_KEY_EXIST, false);

		String newRegistryNoOid = spIn.getAsString(PARAM_KEY_NEW_REGISTRY_NO_OID);
		String oldRegistryNoOid = spIn.getAsString(PARAM_KEY_OLD_REGISTRY_NO_OID);

		boolean update = spIn.get("UPDATE").toBoolean();
		try {
			Session session = HibernateUtil.getSession();

			Query<String> query = session.createQuery("select uis.objid from UnknownShare uis where uis.invRegNoOid=:invRegNo and uis.opStat='GR'");
			query.setParameter(QUERY_PARAM_INV_REG_NO, oldRegistryNoOid);
			List<String> list = query.list();

			if (!list.isEmpty()) {
				spOut.put(PARAM_KEY_EXIST, true);
				return spOut;
			}
			else if (update) {				
				Query<?> updateUnknownShare = session.createQuery("update UnknownShare set invRegNoOid = :registryNoOid where invRegNoOid=:invRegNo  and (opStat='IP' or opStat='ON' ) ");
				updateUnknownShare.setParameter(QUERY_PARAM_INV_REG_NO, oldRegistryNoOid);
				updateUnknownShare.setParameter(QUERY_PARAM_REGISTRY_NO_OID, newRegistryNoOid);
				int resultCount = updateUnknownShare.executeUpdate();
				MkkLogger.log(MkkLevel.INFO, "updateRegistryNo >> " + resultCount + " UnknownShare records updated");

			}			
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Service: MKK_UNKNOWNSHARE_GU44_DISTANCE_INST_PROCESS
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_UNKNOWNSHARE_GU44_DISTANCE_INST_PROCESS)
	public SP comparisionInstProcess(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		SP spout = new SP();

		String date = new MKKDateTime(true).toDateString();
		String sqlHintMbrId = CacheUtil.getGeneralParamByKeyCode("UNKNOWNSHARE_GU44_MBR_ID_HINT", "").getKeyValue();

		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("  SELECT i.FROM_MBR_ID_OID, i.FROM_CSD_ACC_ID_OID, i.FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("         i.TO_MBR_ID_OID, i.TO_CSD_ACC_ID_OID, i.TO_SUB_ACC_CODE_OID, ");
			sqlStr.append("         i.ISIN_MIC_OID, i.ADD_DEF_CODE_OID, i.AMOUNT, i.MSG_ID_OID, i.MSG_SEQ_NO ");
			sqlStr.append("    FROM INSTRUCTIONS i, INST_CODES ic ");
			sqlStr.append("   where i.INST_CODE_OID=ic.OBJID ");
			sqlStr.append("     and i.RECORD_STATUS='A'  ");
			sqlStr.append("     and ic.RECORD_STATUS='A' ");
			sqlStr.append("     and ic.INST_CODE IN ('FZDKY') ");
			sqlStr.append("     and i.VL_END_DATE=to_date(?,'yyyymmdd') ");
			sqlStr.append("     and i.INST_STAT='OK' ");
			sqlStr.append("   MINUS ");
			sqlStr.append("  SELECT " + sqlHintMbrId + " i.MBR_ID_OID FROM_MBR_ID_OID, a.OBJID FROM_CSD_ACC_ID_OID, '1' FROM_SUB_ACC_CODE_OID,");
			sqlStr.append("         s.MBR_ID_OID TO_MBR_ID_OID, s.INV_ACC_NO_OID TO_CSD_ACC_ID_OID, '1' TO_SUB_ACC_CODE_OID, ");
			sqlStr.append("         s.ISIN_MIC_OID, s.ADD_DEF_CODE_OID, SUM(s.AMOUNT) AMOUNT , s.MSG_ID_OID, s.MSG_SEQ_NO ");
			sqlStr.append("    FROM SEC_DEMATERIAL_ENTRIES s, ACCOUNT_CLASSES ac, ACCOUNTS a, ACCS_IN_MBRS aim, ISINS i, ISINS_MICS im ");
			sqlStr.append("   where UPDATE_DATE = to_date(?,'yyyymmdd') ");
			sqlStr.append("     and s.RECORD_STATUS='A' ");
			sqlStr.append("     and ac.RECORD_STATUS='A' ");
			sqlStr.append("     and a.RECORD_STATUS='A' ");
			sqlStr.append("     and aim.RECORD_STATUS='A' ");
			sqlStr.append("     and ac.OBJID=a.ACC_CLASS_OID ");
			sqlStr.append("     and aim.CSD_ACC_ID_OID=a.OBJID ");
			sqlStr.append("     and i.RECORD_STATUS='A'");
			sqlStr.append("     and im.RECORD_STATUS='A' ");
			sqlStr.append("     and aim.MBR_ID_OID=i.MBR_ID_OID ");
			sqlStr.append("     and i.OBJID=im.ISIN_OID ");
			sqlStr.append("     and im.OBJID=s.ISIN_MIC_OID ");
			sqlStr.append("     and ac.ACC_CLASS='24' ");
			sqlStr.append("     and s.OP_STAT IN ('KO','RO') ");
			sqlStr.append("         GROUP BY i.MBR_ID_OID, a.OBJID, '1' ,s.MBR_ID_OID, s.INV_ACC_NO_OID, '1', s.ISIN_MIC_OID, s.ADD_DEF_CODE_OID, s.MSG_ID_OID, s.MSG_SEQ_NO ");
			sqlStr.append("   UNION  ");
			sqlStr.append("  SELECT i.TO_MBR_ID_OID FROM_MBR_ID_OID, i.TO_CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID, i.TO_SUB_ACC_CODE_OID FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("         i.FROM_MBR_ID_OID TO_MBR_ID_OID, i.FROM_CSD_ACC_ID_OID TO_CSD_ACC_ID_OID, i.FROM_SUB_ACC_CODE_OID TO_SUB_ACC_CODE_OID, ");
			sqlStr.append("         i.ISIN_MIC_OID, i.ADD_DEF_CODE_OID, i.AMOUNT ,i.MSG_ID_OID, i.MSG_SEQ_NO ");
			sqlStr.append("    FROM INSTRUCTIONS i, INST_CODES ic ");
			sqlStr.append("   where i.INST_CODE_OID=ic.OBJID ");
			sqlStr.append("     and i.RECORD_STATUS='A' ");
			sqlStr.append("     and ic.RECORD_STATUS='A' ");
			sqlStr.append("     and ic.INST_CODE IN ('FZDKI') ");
			sqlStr.append("     and i.VL_END_DATE = to_date(?,'yyyymmdd') ");
			sqlStr.append("     and i.INST_STAT='OK' ");
			sqlStr.append("   MINUS ");
			sqlStr.append("  SELECT " + sqlHintMbrId + " i.MBR_ID_OID FROM_MBR_ID_OID, a.OBJID FROM_CSD_ACC_ID_OID, '1' FROM_SUB_ACC_CODE_OID,");
			sqlStr.append("         s.MBR_ID_OID TO_MBR_ID_OID, s.INV_ACC_NO_OID TO_CSD_ACC_ID_OID, '1' TO_SUB_ACC_CODE_OID, ");
			sqlStr.append("         s.ISIN_MIC_OID, s.ADD_DEF_CODE_OID, SUM(s.AMOUNT) AMOUNT , s.MSG_ID_OID, s.MSG_SEQ_NO ");
			sqlStr.append("    FROM SEC_DEMATERIAL_ENTRIES s, ACCOUNT_CLASSES ac, ACCOUNTS a, ACCS_IN_MBRS aim, ISINS i, ISINS_MICS im ");
			sqlStr.append("   where UPDATE_DATE = to_date(?,'yyyymmdd') ");
			sqlStr.append("         and s.RECORD_STATUS='A' ");
			sqlStr.append("         and ac.RECORD_STATUS='A' ");
			sqlStr.append("         and a.RECORD_STATUS='A' ");
			sqlStr.append("         and aim.RECORD_STATUS='A' ");
			sqlStr.append("         and ac.OBJID=a.ACC_CLASS_OID ");
			sqlStr.append("         and aim.CSD_ACC_ID_OID=a.OBJID ");
			sqlStr.append("         and i.RECORD_STATUS='A' ");
			sqlStr.append("         and im.RECORD_STATUS='A' ");
			sqlStr.append("         and aim.MBR_ID_OID=i.MBR_ID_OID ");
			sqlStr.append("         and i.OBJID=im.ISIN_OID ");
			sqlStr.append("         and im.OBJID=s.ISIN_MIC_OID ");
			sqlStr.append("         and ac.ACC_CLASS='24' ");
			sqlStr.append("         and s.OP_STAT IN ('RO') ");
			sqlStr.append("         GROUP BY i.MBR_ID_OID, a.OBJID, '1' ,s.MBR_ID_OID, s.INV_ACC_NO_OID, '1' , s.ISIN_MIC_OID, s.ADD_DEF_CODE_OID, s.MSG_ID_OID, s.MSG_SEQ_NO ");
                            
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr.toString());

			pstmt.setString(1, date);
			pstmt.setString(2, date);
			pstmt.setString(3, date);
			pstmt.setString(4, date);
			result = pstmt.executeQuery();

			int i = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_MBR_ID_OID, result.getString(1));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_CSD_ACC_ID_OID, result.getString(2));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_SUB_ACC_CODE_OID, result.getString(3));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_MBR_ID_OID, result.getString(4));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_CSD_ACC_ID_OID, result.getString(5));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_SUB_ACC_CODE_OID, result.getString(6));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ISIN_MIC_OID, result.getString(7));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ADD_DEF_CODE_OID, result.getString(8));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_AMOUNT, result.getString(9));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_ID_OID, result.getString(10));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_SEQ_NO, result.getString(11));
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
		return spout;
	}

	/**
	 * Service: MKK_UNKNOWNSHARE_GU44_DISTANCE_PROCESS_INST
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_UNKNOWNSHARE_GU44_DISTANCE_PROCESS_INST)
	public SP comparisionProcessInst(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		SP spout = new SP();

		String date = new MKKDateTime(true).toDateString();
		String sqlHintMbrId = CacheUtil.getGeneralParamByKeyCode("UNKNOWNSHARE_GU44_MBR_ID_HINT", "").getKeyValue();

		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append(" SELECT  " + sqlHintMbrId + " i.MBR_ID_OID FROM_MBR_ID_OID, a.OBJID FROM_CSD_ACC_ID_OID, '1' FROM_SUB_ACC_CODE_OID ,");
			sqlStr.append("        s.MBR_ID_OID TO_MBR_ID_OID, s.INV_ACC_NO_OID TO_CSD_ACC_ID_OID, '1' TO_SUB_ACC_CODE_OID, ");
			sqlStr.append("        s.ISIN_MIC_OID, s.ADD_DEF_CODE_OID, SUM(s.AMOUNT) AMOUNT, s.MSG_ID_OID, s.MSG_SEQ_NO ");
			sqlStr.append("   FROM SEC_DEMATERIAL_ENTRIES s, ACCOUNT_CLASSES ac, ACCOUNTS a, ACCS_IN_MBRS aim, ISINS i, ISINS_MICS im ");
			sqlStr.append("  where trunc(UPDATE_DATE) = TO_DATE (?, 'YYYYMMDD') ");
			sqlStr.append("    and s.RECORD_STATUS='A' ");
			sqlStr.append("    and ac.RECORD_STATUS='A' ");
			sqlStr.append("    and a.RECORD_STATUS='A' ");
			sqlStr.append("    and aim.RECORD_STATUS='A' ");
			sqlStr.append("    and ac.OBJID=a.ACC_CLASS_OID ");
			sqlStr.append("    and aim.CSD_ACC_ID_OID=a.OBJID ");
			sqlStr.append("    and i.RECORD_STATUS='A'  ");
			sqlStr.append("    and im.RECORD_STATUS='A' ");
			sqlStr.append("    and aim.MBR_ID_OID=i.MBR_ID_OID ");
			sqlStr.append("    and i.OBJID=im.ISIN_OID " );
			sqlStr.append("    and im.OBJID=s.ISIN_MIC_OID ");
			sqlStr.append("    and ac.ACC_CLASS='24' ");
			sqlStr.append("    and s.OP_STAT IN('KO','RO') ");
			sqlStr.append("        GROUP BY i.MBR_ID_OID, a.OBJID, '1' ,s.MBR_ID_OID, s.INV_ACC_NO_OID, '1',s.ISIN_MIC_OID, s.ADD_DEF_CODE_OID, s.MSG_ID_OID, s.MSG_SEQ_NO ");
			sqlStr.append("        MINUS ");
			sqlStr.append("(SELECT i.FROM_MBR_ID_OID, i.FROM_CSD_ACC_ID_OID, i.FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        i.TO_MBR_ID_OID, i.TO_CSD_ACC_ID_OID, i.TO_SUB_ACC_CODE_OID, " );
			sqlStr.append("        i.ISIN_MIC_OID, i.ADD_DEF_CODE_OID, i.AMOUNT , i.MSG_ID_OID, i.MSG_SEQ_NO ");
			sqlStr.append("   FROM INSTRUCTIONS i, INST_CODES ic  ");
			sqlStr.append("  where i.INST_CODE_OID=ic.OBJID ");
			sqlStr.append("    and i.RECORD_STATUS='A' ");
			sqlStr.append("    and ic.RECORD_STATUS='A' ");
			sqlStr.append("    and ic.INST_CODE IN ('FZDKY') ");
			sqlStr.append("    and i.VL_END_DATE=to_date(?,'yyyymmdd') ");
			sqlStr.append("    and i.INST_STAT='OK' ");
			sqlStr.append("        UNION ALL ");
			sqlStr.append(" SELECT i.TO_MBR_ID_OID FROM_MBR_ID_OID, i.TO_CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID, i.TO_SUB_ACC_CODE_OID FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        i.FROM_MBR_ID_OID TO_MBR_ID_OID, i.FROM_CSD_ACC_ID_OID TO_CSD_ACC_ID_OID, i.FROM_SUB_ACC_CODE_OID TO_SUB_ACC_CODE_OID, ");
			sqlStr.append("        i.ISIN_MIC_OID, i.ADD_DEF_CODE_OID, i.AMOUNT , i.MSG_ID_OID, i.MSG_SEQ_NO ");
			sqlStr.append("   FROM INSTRUCTIONS i, INST_CODES ic   ");
			sqlStr.append("  where i.INST_CODE_OID=ic.OBJID ");
			sqlStr.append("    and i.RECORD_STATUS='A' ");
			sqlStr.append("    and ic.RECORD_STATUS='A' ");
			sqlStr.append("    and ic.INST_CODE IN ('FZDKI') ");
			sqlStr.append("    and i.VL_END_DATE=to_date(?,'yyyymmdd') ");
			sqlStr.append("    and i.INST_STAT='OK' ) ");

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(sqlStr.toString());
			pstmt.setString(1, date);
			pstmt.setString(2, date);
			pstmt.setString(3, date);
			result = pstmt.executeQuery();

			int i = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_MBR_ID_OID, result.getString(1));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_CSD_ACC_ID_OID, result.getString(2));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_SUB_ACC_CODE_OID, result.getString(3));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_MBR_ID_OID, result.getString(4));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_CSD_ACC_ID_OID, result.getString(5));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_SUB_ACC_CODE_OID, result.getString(6));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ISIN_MIC_OID, result.getString(7));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ADD_DEF_CODE_OID, result.getString(8));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_AMOUNT, result.getString(9));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_ID_OID, result.getString(10));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_SEQ_NO, result.getString(11));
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
		return spout;
	}

	/**
	 * Gönderilen kıymetin hak kullanım kapsamında rüçhan bilgisinin ilgili tarihe ait bilgisinin olup olmadığı bilgisini dönen metot.
	 * 
	 * @param isinMicOid Kıymet objid bilgisi.
	 * @param transDate Kıymete ait geçerlilik tarih bilgisi.
	 * @return ruOutSP Gönderilen kıymetin hak kullanım kapsamında rüçhan bilgisinin ilgili tarihe ait bilgisinin olup olmadığı bilgisini içeren {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 */
	public static SP isSecNomBearer(String isinMicOid) throws KSPException {
		SP ruSP = new SP();
		ruSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_NOM_BEARER_STATE_BY_ISIN_MIC_OID);
		ruSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		SP ruOutSP = ServiceExecuter.execute(ruSP);
		if (ruOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.TM618_errorCode, EXCEPTION_KEY_ISIN_MIC_NOT_DEFINE);
		}

		return ruOutSP;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.BP_ADDDEFCODETRANS_UPDATE_REGISTRY_NO_OID)
	public SP updateAddDefRegistryNo(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		if (spIn.existsKey(PARAM_KEY_NEW_REGISTRY_NO_OID) && spIn.existsKey(PARAM_KEY_OLD_REGISTRY_NO_OID)) {
			String newRegistryNoOid = spIn.getAsString(PARAM_KEY_NEW_REGISTRY_NO_OID);
			String oldRegistryNoOid = spIn.getAsString(PARAM_KEY_OLD_REGISTRY_NO_OID);
			try {
				Session session = HibernateUtil.getSession();
				String sqlStr = "select addDef from AddDefCodeTrans addDef where addDef.regNoIdOid=:invRegNo ";

				Query<AddDefCodeTrans> query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_INV_REG_NO, oldRegistryNoOid);
				List<AddDefCodeTrans> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					AddDefCodeTrans addDefCode = list.get(i);
					addDefCode.setRegNoIdOid(newRegistryNoOid);
					spOut.put("TABLE", i, PARAM_KEY_OBJID, addDefCode.getObjid());
					EntityUtil.saveOrUpdateEntity(addDefCode);
				}
				session.flush();
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
				return null;
			}
		}
		return spOut;
	}

	/**
	 * Parametre olarak verilen isinMicOid ile alakalı kıymetin EXEMPT_SECURITY_TRANSFER tablosunda olup olmadığını kontrol eden servis
	 * 
	 * @param isinMicOid değişkeni.
	 * @return getMessageOutSP Sistemde mevcut ilgili mesaj numarasına ait olan mesaj bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP getExemptSecTransByIsinMicOid(String isinMicOid) throws KSPException {

		SP returnSP = new SP();
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" SELECT exSecTrans");
			queryBuilder.append("   FROM ExemptSecTransfer exSecTrans");
			queryBuilder.append("  WHERE exSecTrans.isinMicOid=:isinMicOid");
			queryBuilder.append("    AND exSecTrans.opStat=:opStat");
			
			Session session = HibernateUtil.getSession();
			Query<ExemptSecTransfer> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.BP_APPROVE);
			
			List<ExemptSecTransfer> exemptSecTransferList = query.list();
			
			if (!exemptSecTransferList.isEmpty()) {
				returnSP.put(PARAM_KEY_ISIN_MIC_OID, exemptSecTransferList.get(0).getIsinMicOid());
				returnSP.put(PARAM_KEY_ERROR_DESC, exemptSecTransferList.get(0).getDescription());
				returnSP.put("END_DATE", MKKDateTimeUtil.formatAsMKKDate(exemptSecTransferList.get(0).getEndDate()));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			return null;
		}
		return returnSP;
	}

	@SuppressWarnings("unchecked")
	public static SP getExemptInv(String isinMicOid, String endDate, String invOid) throws KSPException {
		
		SP returnSP = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select exInv");
			queryBuilder.append("  from ExemptInvestor exInv");
			queryBuilder.append(" where exInv.isinMicOid =:isinMicOid");
			queryBuilder.append("   and exInv.opStat =:opStat");
			queryBuilder.append("   and exInv.endDate >= to_date(:endDate, 'YYYYMMDD')");
			queryBuilder.append("   and exInv.regNoOid =:regNoOid");
			queryBuilder.append(" order by exInv.remainder desc");
			
			Query<ExemptInvestor> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.BP_APPROVE);
			query.setParameter("endDate", endDate);
			query.setParameter("regNoOid", invOid);
			List<ExemptInvestor> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				ExemptInvestor exInv =  list.get(0);
				returnSP.put(PARAM_KEY_LIST, i, "REMAINDER", exInv.getRemainder());
				returnSP.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, exInv.getObjid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			return null;
		}
		return returnSP;
	}

	/**
	 * Service: MKK_UNKNOWNSHARE_GU44_UIS_DISTANCE_INST_PROCESS
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_UNKNOWNSHARE_GU44_UIS_DISTANCE_INST_PROCESS)
	public SP comparisionUisInstProcess(SP spin) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		SP spout = new SP();

		String sqlHintParallel = CacheUtil.getGeneralParamByKeyCode("UNKNOWNSHARE_GU44_PARALLEL_HINT", "").getKeyValue();

		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append( "SELECT i.MSG_ID_OID, i.MSG_SEQ_NO, i.FROM_MBR_ID_OID, i.FROM_CSD_ACC_ID_OID, i.FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        i.TO_MBR_ID_OID, i.TO_CSD_ACC_ID_OID, i.TO_SUB_ACC_CODE_OID, i.ISIN_MIC_OID, i.ADD_DEF_CODE_OID,i.AMOUNT,ic.INST_CODE ");
			sqlStr.append("   FROM INSTRUCTIONS i, INST_CODES ic ");
			sqlStr.append("  WHERE i.INST_CODE_OID=ic.OBJID ");
			sqlStr.append("    AND ic.INST_CODE IN ('DPONY','DPION') ");
			sqlStr.append("    AND i.VL_END_DATE=TO_DATE (?, 'YYYYMMDD') ");
			sqlStr.append("    AND i.RECORD_STATUS='A' ");
			sqlStr.append("    AND ic.RECORD_STATUS='A' ");
			sqlStr.append("  MINUS ");
			sqlStr.append("(SELECT u.MSG_ID_OID, u.MSG_SEQ_NO, u.ISSUER_MBR_ID_OID FROM_MBR_ID_OID, u.MBR_KBOH_ACC_ID_OID FROM_CSD_ACC_ID_OID, '1' FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        u.RCV_MBR_ID_OID TO_MBR_ID_OID, u.INV_ACC_ID_OID TO_CSD_ACC_ID_OID, '1' TO_SUB_ACC_CODE_OID,u.ISIN_MIC_OID, u.ADD_DEF_CODE_OID,u.AMOUNT, 'DPONY' INST_CODE ");
			sqlStr.append("   FROM UNKNOWN_INV_SHARES u ");
			sqlStr.append("  WHERE u.OP_STAT IN ('OK','IG','IO','KG','KO') ");
			sqlStr.append("    AND trunc(u.APPROVAL_DATE)=TO_DATE (?, 'YYYYMMDD')  ");
			sqlStr.append("    AND u.RECORD_STATUS='A' ");
			sqlStr.append("  UNION ALL ");
			sqlStr.append(" SELECT " + sqlHintParallel);
			sqlStr.append("        u.MSG_ID_OID, u.MSG_SEQ_NO, u.RCV_MBR_ID_OID FROM_MBR_ID_OID, u.INV_ACC_ID_OID FROM_CSD_ACC_ID_OID, '1' FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        u.ISSUER_MBR_ID_OID TO_MBR_ID_OID, u.MBR_KBOH_ACC_ID_OID TO_CSD_ACC_ID_OID, '1' TO_SUB_ACC_CODE_OID,u.ISIN_MIC_OID, u.ADD_DEF_CODE_OID,u.AMOUNT , 'DPION' INST_CODE ");
			sqlStr.append("   FROM UNKNOWN_INV_SHARES u  ");
			sqlStr.append("  WHERE u.OP_STAT =('KO') ");
			sqlStr.append("    AND TRUNC(u.LAST_CHANGE_DATE)=TO_DATE (?, 'YYYYMMDD') ");
			sqlStr.append("    AND u.RECORD_STATUS='A' )");

			pstmt = conn.prepareStatement(sqlStr.toString());
			String date = new MKKDateTime(true).toDateString();
			pstmt.setString(1, date);
			pstmt.setString(2, date);
			pstmt.setString(3, date);
			result = pstmt.executeQuery();

			int i = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_ID_OID, result.getString(1));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_SEQ_NO, result.getString(2));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_MBR_ID_OID, result.getString(3));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_CSD_ACC_ID_OID, result.getString(4));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_SUB_ACC_CODE_OID, result.getString(5));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_MBR_ID_OID, result.getString(6));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_CSD_ACC_ID_OID, result.getString(7));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_SUB_ACC_CODE_OID, result.getString(8));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ISIN_MIC_OID, result.getString(9));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ADD_DEF_CODE_OID, result.getString(10));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_AMOUNT, result.getString(11));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_CODE, result.getString(12));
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
		return spout;
	}

	/**
	 * Service: MKK_UNKNOWNSHARE_GU44_UIS_DISTANCE_PROCESS_INST
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_UNKNOWNSHARE_GU44_UIS_DISTANCE_PROCESS_INST)
	public SP comparisionUisProcessInst(SP spin) throws KSPException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		SP spout = new SP();

		String sqlHintParallel = CacheUtil.getGeneralParamByKeyCode("UNKNOWNSHARE_GU44_PARALLEL_HINT", "").getKeyValue();

		try {

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("(SELECT u.MSG_ID_OID, u.MSG_SEQ_NO, u.ISSUER_MBR_ID_OID FROM_MBR_ID_OID, u.MBR_KBOH_ACC_ID_OID FROM_CSD_ACC_ID_OID, '1' FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        u.RCV_MBR_ID_OID TO_MBR_ID_OID, u.INV_ACC_ID_OID TO_CSD_ACC_ID_OID, '1' TO_SUB_ACC_CODE_OID,u.ISIN_MIC_OID, u.ADD_DEF_CODE_OID,u.AMOUNT, 'DPONY' INST_CODE ");
			sqlStr.append(   "FROM UNKNOWN_INV_SHARES u ");
			sqlStr.append(  "WHERE u.OP_STAT IN ('OK','IG','IO','KG','KO') ");
			sqlStr.append("    AND u.APPROVAL_DATE = TO_DATE (?, 'YYYYMMDD') ");
			sqlStr.append("    AND u.RECORD_STATUS='A' ");
			sqlStr.append("  UNION ALL ");
			sqlStr.append(" SELECT " + sqlHintParallel);
			sqlStr.append("        u.MSG_ID_OID, u.MSG_SEQ_NO, u.RCV_MBR_ID_OID FROM_MBR_ID_OID, u.INV_ACC_ID_OID FROM_CSD_ACC_ID_OID, '1' FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        u.ISSUER_MBR_ID_OID TO_MBR_ID_OID, u.MBR_KBOH_ACC_ID_OID TO_CSD_ACC_ID_OID, '1' TO_SUB_ACC_CODE_OID,u.ISIN_MIC_OID, u.ADD_DEF_CODE_OID,u.AMOUNT, 'DPION' INST_CODE ");
			sqlStr.append("   FROM UNKNOWN_INV_SHARES u ");
			sqlStr.append("  WHERE u.OP_STAT =('KO') ");
			sqlStr.append("    AND TRUNC(u.LAST_CHANGE_DATE) = TO_DATE (?, 'YYYYMMDD')  ");
			sqlStr.append("    AND u.RECORD_STATUS='A' )");
			sqlStr.append("  MINUS ");
			sqlStr.append(" SELECT i.MSG_ID_OID, i.MSG_SEQ_NO, i.FROM_MBR_ID_OID, i.FROM_CSD_ACC_ID_OID, i.FROM_SUB_ACC_CODE_OID, ");
			sqlStr.append("        i.TO_MBR_ID_OID, i.TO_CSD_ACC_ID_OID, i.TO_SUB_ACC_CODE_OID, i.ISIN_MIC_OID, i.ADD_DEF_CODE_OID,i.AMOUNT,ic.INST_CODE "); 
			sqlStr.append("   FROM INSTRUCTIONS i, INST_CODES ic ");
			sqlStr.append("  WHERE i.INST_CODE_OID=ic.OBJID ");
			sqlStr.append("    AND ic.INST_CODE IN ('DPONY','DPION') ");
			sqlStr.append("    AND i.VL_END_DATE= TO_DATE (?, 'YYYYMMDD') ");
			sqlStr.append("    AND i.RECORD_STATUS='A' ");
			sqlStr.append("    AND ic.RECORD_STATUS='A' ");

			pstmt = conn.prepareStatement(sqlStr.toString());
			String today = new MKKDateTime(true).toDateString();
			pstmt.setString(1, today);
			pstmt.setString(2, today);
			pstmt.setString(3, today);
			result = pstmt.executeQuery();

			int i = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_ID_OID, result.getString(1));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_MSG_SEQ_NO, result.getString(2));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_MBR_ID_OID, result.getString(3));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_CSD_ACC_ID_OID, result.getString(4));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_FROM_SUB_ACC_CODE_OID, result.getString(5));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_MBR_ID_OID, result.getString(6));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_CSD_ACC_ID_OID, result.getString(7));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_TO_SUB_ACC_CODE_OID, result.getString(8));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ISIN_MIC_OID, result.getString(9));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_ADD_DEF_CODE_OID, result.getString(10));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_AMOUNT, result.getString(11));
				spout.put(PARAM_KEY_INST_TABLE, i, PARAM_KEY_INST_CODE, result.getString(12));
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
		return spout;
	}

	public static String getDefinedMsgFuncOid(String msgTypeCode, String msgFuncCode) throws KSPException {
		SP spIn = new SP();
		spIn.put(PARAM_KEY_MSG_FUNC_CODE, msgFuncCode);
		if (msgTypeCode != null && !msgTypeCode.equals(""))
			spIn.put(PARAM_KEY_MSG_TYPE_CODE, msgTypeCode);
		
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey(PARAM_KEY_MSG_FUNC_OID))
			return spOut.getAsString(PARAM_KEY_MSG_FUNC_OID);
		
		return null;
	}

	/**
	 * Sicil geçerlilik kontrolü, sicil geçerliyse sicil kaydı döndürür.
	 * 
	 * @param regNo sicil no
	 * @return SP sicil kaydı
	 * @throws KSPException
	 */
	public static SP validateInvestor(String regNo) throws KSPException {
		SP invSP = new SP();
		invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		invSP.put(PARAM_KEY_CRI_REG_NO, regNo);
		invSP.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
		SP invSPResult = ServiceExecuter.execute(invSP);

		if (invSPResult.isEmpty())
			throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil numarası tanımlı olmalıdır.");

		return invSPResult;
	}

	/**
	 * Üye, hesap ve sicil kontrolü
	 * 
	 * @param mbrId üye kodu
	 * @param mbrAccNo hesap no
	 * @param regNo sicil no
	 * @return
	 * @throws KSPException
	 */
	public static void validateAccountOfInvestor(String mbrId, String mbrAccNo, String regNo) throws KSPException {
		SP invAccSP = new SP();
		invAccSP.setServiceName(MksServiceEnum.VALIDATE_ACCOUNT_BY_REG_NO);
		invAccSP.put(PARAM_KEY_MBR_ID, mbrId);
		invAccSP.put(PARAM_KEY_ACC_NO, mbrAccNo);
		invAccSP.put(PARAM_KEY_REG_NO, regNo);
		SP invAccSPresult = ServiceExecuter.execute(invAccSP);

		if ("FALSE".equals(invAccSPresult.getAsString("RESULT")))
			throw new KSPException(ErrorConstants.Y216_errorCode, "Yatırımcı sicil numarası üye koduna ve hesap numarasına ait olmalıdır.");
	}

	/**
	 * Mic ve Isin bilgilerini döner
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getIsinMicSP(String isinMicOid) throws KSPException {
		SP spIsinMic = new SP();
		spIsinMic.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		return ServiceExecuter.execute(spIsinMic);
	}

	/**
	 * AD, SOYAD ve ÜNVAN bilgilerini birleştirmek için kullanılır
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static String getFNameLNameTitle(String fName, String lName, String title) {
		String fNameLnameTitle = StringUtils.isNotEmpty(fName) ? fName : "";
		if (StringUtils.isNotEmpty(lName))
			fNameLnameTitle += " " + lName;

		if (StringUtils.isNotEmpty(title))
			fNameLnameTitle += " " + title;

		return fNameLnameTitle;
	}

	/**
	 * Mic ve Isin bilgilerini döner
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getMessageFunctionSP(String msgFuncCode) throws KSPException {
		SP spMsgFunction = new SP();
		spMsgFunction.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		spMsgFunction.put(PARAM_KEY_MSG_FUNC_CODE, msgFuncCode);
		spMsgFunction.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.BILINMEYEN_PAYLAR);
		return ServiceExecuter.execute(spMsgFunction);
	}

	/**
	 * Bakiyeyi gonderilen parametreler sonucunda gunceller.
	 * 
	 * @param accOid Hesap objid
	 * @param subAccOid Althesap objid
	 * @param addDefOid Ek Tanim objid
	 * @param isinMicOid kiymet objid
	 * @param balance Bakiye
	 * @param instDecKey artirma/azaltma (MKK_INST_INCREASE, MKK_INST_DECREASE)
	 * @throws KSPException
	 */
	public static void updateBalance(String accOid, String subAccOid, String addDefOid, String isinMicOid, BigDecimal balance, String instDecKey, String instructionOid)
			throws KSPException {
		SP updateBalanceSp = new SP();
		updateBalanceSp.put("MKK_INST_ACC_OID", accOid);
		updateBalanceSp.put("MKK_INST_SUB_ACC_OID", subAccOid);
		updateBalanceSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
		updateBalanceSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
		updateBalanceSp.put("MKK_INST_BALANCE", balance);
		String mbrIdOid = UnknownShareUtil.getAccountByOid(accOid).getAsString("MEMBER_ID_OID");
		updateBalanceSp.put("MKK_INST_MBR_ID_OID", mbrIdOid);
		updateBalanceSp.put("MKK_INST_OID", instructionOid);

		if (!instDecKey.equals("")) 
			updateBalanceSp.put(instDecKey, true);
		
		updateBalanceSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
		SP spOut = ServiceExecuter.execute(updateBalanceSp);
		
		// Add multiple BalanceLog
		SP multipleBalanceLogSP = new SP();
		multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
		multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, 0, KSPConstants.BALANCE_LOG_SP_KEY, spOut.get(KSPConstants.BALANCE_LOG_SP_KEY));
		ServiceExecuter.execute(multipleBalanceLogSP);
	}

	public static String createTransaction(String instOid, BigDecimal amount) throws KSPException {
		SP transSp = new SP();
		transSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_TRANSACTION);
		transSp.put(PARAM_KEY_AMOUNT, amount);
		transSp.put(PARAM_KEY_INST_OID, instOid);

		return ServiceExecuter.execute(transSp).getAsString(PARAM_KEY_MKK_TRANS_OID);
	}

	public static SP getTaxInfos(String msgId, String msgSeqNo) throws KSPException {
		SP outSp = new SP();
		SP temp = new SP();
		temp.setServiceName(MksServiceEnum.TRANSFER_GET_MSGORDER_TAX_INFOS);
		temp.put("MSG_ID", msgId);
		temp.put(PARAM_KEY_MSG_SEQ_NO, msgSeqNo);
		temp = ServiceExecuter.execute(temp);

		if (!temp.isEmpty()) {
			outSp.put("MKK_INST_SEND_INVS_TAX_NO", (temp.existsKey(PARAM_KEY_SEND_INVS_TAX_NO) ? temp.getAsString(PARAM_KEY_SEND_INVS_TAX_NO) : ""));
			outSp.put("MKK_INST_PURCHASING_COST", (temp.existsKey(PARAM_KEY_PURCHASING_COST) ? temp.getAsString(PARAM_KEY_PURCHASING_COST) : ""));
			outSp.put("MKK_INST_PURCHASING_DATE", (temp.existsKey(PARAM_KEY_PURCHASING_DATE) ? temp.getAsString(PARAM_KEY_PURCHASING_DATE) : ""));
			outSp.put("MKK_INST_TAX_RATE", (temp.existsKey(PARAM_KEY_TAX_RATE) ? temp.getAsString(PARAM_KEY_TAX_RATE) : ""));
		}

		return outSp;
	}

	public static void setTaxInfos(String msgIdOid, String msgSeqNo, String invTaxNo, String secBuyDate, String secBuyPrice, String taxRate)
			throws KSPException {
		SP temp = new SP();
		temp.setServiceName(MksServiceEnum.TRANSFER_SET_MSGORDER_TAX_INFOS);
		temp.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		temp.put(PARAM_KEY_MSG_SEQ_NO, msgSeqNo);
		temp.put(PARAM_KEY_PURCHASING_COST, secBuyPrice);
		temp.put(PARAM_KEY_SEND_INVS_TAX_NO, invTaxNo);
		temp.put(PARAM_KEY_PURCHASING_DATE, secBuyDate);
		temp.put(PARAM_KEY_TAX_RATE, taxRate);

		ServiceExecuter.execute(temp);
	}

	public static SP callAccountGetMemebersByTypeAndClass(String mbrclassCode) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
		spTemp.put("MEMBER_CLASS_CODE", mbrclassCode);
		return ServiceExecuter.execute(spTemp);
	}

	@SuppressWarnings("unchecked")
	public static boolean controlBpProcessingOfIsins(String isinMicOid) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			Query<BpProcessingOfIsin> query = session.createQuery("select bpoi from BpProcessingOfIsin bpoi  where bpoi.isinMicOid = :isinMicOid ");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			
			List<BpProcessingOfIsin> bpProcessingOfIsinList = query.list();
			
			return !bpProcessingOfIsinList.isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	@SuppressWarnings("unchecked")
	public static String getMbrBicCode(String mbrIdOid, String cbFlag) throws KSPException {

		String bicCode = "";
		try {
			Session session = HibernateUtil.getSession();

			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			
			Query<String> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", mbrIdOid);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			
			List<String> list = query.list();
			if (!list.isEmpty())
				bicCode = list.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bicCode;
	}

	public static void makeSwiftNotifForMembers(SP spIn, String msgFunction, String notifType) throws KSPException {

		try {
			SP notifSwiftSP = new SP();
			notifSwiftSP.putAll(spIn);
			SP notifParamSP = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_FOP_NOTIF_PARAM_MEMBERS).put("FLAG", notifType).put("FLAG_VALUE", "1"));

			for (int i = 0; i < notifParamSP.getSize("NOTIF_MEMBER_LIST"); i++) {
				String rcvBicCode = getMbrBicCode(notifParamSP.get("NOTIF_MEMBER_LIST", i, "MBR_OID").toString(), KSPConstants.BIC_CODE_CENTER);
				if (StringUtils.isNotBlank(rcvBicCode)) {
					notifSwiftSP.put(PARAM_KEY_CA_NOTIF_DATE, new MKKDateTime(true).toDateStringAs("-"));
					notifSwiftSP.put(PARAM_KEY_MSG_RCV_BIC, rcvBicCode);
					notifSwiftSP.put(PARAM_KEY_MKK_SEND_REF,getMkkSwiftSenderRefSeq());					
					notifSwiftSP.put(PARAM_KEY_MKK_SWIFT_SEND_REF, KSPConstants.MKK_CODE + getMkkSwiftSenderRefSeq());
					notifSwiftSP.put(PARAM_KEY_PURPOSE_MSG_TYPE, notifType.substring(2, 5));
					notifSwiftSP.put(PARAM_KEY_PURPOSE, msgFunction);
					notifSwiftSP.put(PARAM_KEY_TYPE, KSPConstants.BILDIRIM);
					notifSwiftSP.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
					notifSwiftSP.put(PARAM_KEY_MSG_SDR_BIC, CacheUtil.getGeneralParamByKeyCode(PARAM_KEY_MKK_BIC_CODE, KSPConstants.MKK_BIC_CODE).getKeyValue());
					notifSwiftSP.put(PARAM_KEY_NOTES, KSPConstants.BILDIRIM + " " + msgFunction + " işlemi başarılı olarak gerçekleştirildi");
					notifSwiftSP.put(PARAM_KEY_ERROR_CODE, spIn.existsKey(PARAM_KEY_ERROR_CODE) ? spIn.getAsString(PARAM_KEY_ERROR_CODE) : ErrorConstants._0000_errorCode);

					notifSwiftSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.execute(notifSwiftSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static BigDecimal getMkkSwiftSenderRefSeq() throws KSPException  {
		SP spout = new SP();
		spout.put(PARAM_KEY_SEQUENCE_NAME, PARAM_KEY_MKK_SWIFT_SEND_REF);
		spout.setServiceName(MksServiceEnum.SERVICE_SEQUENCE_GENERATOR);
		return ServiceExecuter.execute(spout).get(PARAM_KEY_SEQUENCE_NO).toBigDecimal();
	}
	
	@SuppressWarnings("unchecked")
	public static void createSwiftNotif(AddDefCodeTrans addDefTrans, String taransDate) throws KSPException{

		String swiftProcessRef = null;
		String eventId = "";
		SP swiftSP = new SP();

		try {

			Session session = HibernateUtil.getSession();

			boolean isProcessApprove = addDefTrans.getOpStat().equals(KSPConstants.BP_APPROVE);

			if (UnknownShareConstants.INST_MAKBC_MAKBG.equals(addDefTrans.getTalimatKodu())) {

				swiftProcessRef = StringUtils.isNotEmpty(addDefTrans.getSwiftProcessRef()) ? addDefTrans.getSwiftProcessRef()
						: getSecRuInfoSwiftInfoFromKap(addDefTrans.getIsinMicOid(), eventId, KSPConstants.BP_PAY_DONUSUM_FOR_KAP).getAsString("SWIFT_PROCESS_REF_NO");

				if (swiftProcessRef == null)
					throw new KSPException(ErrorConstants.BP029_errorCode, "Onaylanan kayda ait kap tarafında swift referansı üretilmemiş. Referans üretildikten sonra tekrar deneyiniz.");

				Query<ItfaSwiftNotif> query = session.createQuery("select isf from ItfaSwiftNotif isf where isf.swiftProcessRef=:swiftProcessRef");
				query.setParameter("swiftProcessRef", swiftProcessRef);

				IsinsMic newIsinMic = session.get(IsinsMic.class, addDefTrans.getIsinMicOid());

				addDefTrans.setSwiftProcessRef(swiftProcessRef);
				EntityUtil.saveOrUpdateEntity(addDefTrans);

				String msgFunctionNotif = KSPConstants.PURPOSE_MT564REPL_SW;
				int size = query.list().size();

				if (size == 0 || !addDefTrans.getIsinMicOid().equals(addDefTrans.getOldIsinMicOid()) || !taransDate.equals(addDefTrans.getTransformDate()) || (size > 0 && !isProcessApprove)) {

					if ((size > 0 && !isProcessApprove))
						msgFunctionNotif = KSPConstants.PURPOSE_MT564WITH_SW;

					if (size == 0)
						msgFunctionNotif = KSPConstants.PURPOSE_MT564NEWM_SW;

					String mkkSwiftRef = HibernateUtil.sequenceGenerator(PARAM_KEY_MKK_SWIFT_SEND_REF);

					ItfaSwiftNotif itfaSwiftNotif = new ItfaSwiftNotif();
					itfaSwiftNotif.setEventType("CONV");
					itfaSwiftNotif.setIsinOid(newIsinMic.getIsin().getObjid());
					itfaSwiftNotif.setMsgRef(mkkSwiftRef);
					itfaSwiftNotif.setMsgType(Integer.parseInt(KSPConstants.MSG_TYPE_564));
					itfaSwiftNotif.setSwiftProcessRef(addDefTrans.getSwiftProcessRef());
					
					EntityUtil.saveOrUpdateEntity(itfaSwiftNotif);

					swiftSP.put(PARAM_KEY_MSG_FUNC_CODE, msgFunctionNotif);

					swiftSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
					String msgFuncOid = ServiceExecuter.execute(swiftSP).getAsString(PARAM_KEY_MSG_FUNC_OID);
					itfaSwiftNotif.setMsgFunctionOid(msgFuncOid);
					EntityUtil.saveOrUpdateEntity(itfaSwiftNotif);

					swiftSP.put("CA_EVENT_TYPE", "CONV");
					swiftSP.put("MAND_VOLU_IND", "MAND");
					swiftSP.put("EVT_CMPLTNS_STS", "COMP");
					swiftSP.put("VERILECEK_ISIN", newIsinMic.getIsin().getIsin());
					swiftSP.put("ISIN", ((IsinsMic) session.get(IsinsMic.class, addDefTrans.getOldIsinMicOid())).getIsin().getIsin());
					swiftSP.put("EFFD", new MKKDateTime(taransDate).toDateStringAs("-"));
					swiftSP.put("PAYD", new MKKDateTime(taransDate).toDateStringAs("-"));
					swiftSP.put("SWIFT_PROCESS_REF", swiftProcessRef);

					makeSwiftNotifForMembers(swiftSP, msgFunctionNotif, KSPConstants.SWIFT_NOTIF_PARAM_MT564);
				}
			}
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP getSecRuInfoSwiftInfoFromKap(String isinMicOid, String eventId, String subEventType) throws KSPException {

		SP prcsSPIn = new SP();
		SP prcsSPOut = null;

		try {

			prcsSPIn.put("ISIN", getIsinFromIsinMicOid(isinMicOid));
			prcsSPIn.put("EVENT_ID", eventId);
			prcsSPIn.put("SUB_EVENT_TYPE", subEventType);
			prcsSPIn.setServiceName(MksServiceEnum.KAP4_GET_SWIFT_DETAIL);
			prcsSPOut = ServiceExecuter.execute(prcsSPIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return prcsSPOut;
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
		isinSP.put(PARAM_KEY_ISIN, isin);
		return ServiceExecuter.execute(isinSP).getAsString(PARAM_KEY_MBR_ID_OID);
	}

	@SuppressWarnings("unchecked")
	public static Isin getIsinByisin(String isin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			Query<Isin> query = session.createQuery("select isn from Isin isn where isn.isin =:isin ");
			query.setParameter("isin", isin);
			return  query.list().get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			return null;
		}
	}
	
	public static boolean isRightUsingExceptionIsin(String isinMicOid) throws KSPException {
		String[] isinList = CacheUtil.getGeneralParamValue(UnknownShareConstants.GP_BP14_RIGHT_USING_EXCEPTION_ISIN_LIST, "").split(",");
		if(isinList!=null && isinList.length>0) {
			String isin = getIsinFromIsinMicOid(isinMicOid);
			for(String value : isinList) {
				if(value.equals(isin))
					return true;
			}
		}
		return false;
	}
	
	@SuppressWarnings("unchecked")
	public static List<InvTradeTransform> getInvTradeTransformList(String settlementDate, String mbrOid, String accountOid, String isinMicOid, String[] opStats) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select itt from InvTradeTransform itt       ");
			queryBuilder.append(" where itt.settlementDate = :settlementDate ");
			queryBuilder.append("   and itt.member.objid   = :mbrOid         ");
			queryBuilder.append("   and itt.account.objid  = :accountOid     ");
			queryBuilder.append("   and itt.isinMic.objid  = :isinMicOid     ");
			queryBuilder.append("   and itt.opStat        in (:opStatList)   ");
			
			Query<InvTradeTransform> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE , settlementDate);
			query.setParameter(QUERY_PARAM_MBR_OID         , mbrOid);
			query.setParameter(QUERY_PARAM_ACCOUNT_OID     , accountOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID    , isinMicOid);
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST, opStats);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
	
	@SuppressWarnings("unchecked")
	public static List<InvTradeTransformDetail> getInvTradeTransformDetailList(String transformOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ittd from InvTradeTransformDetail ittd ");
			queryBuilder.append(" where ittd.invTradeTransform.objid = :objid  ");
			
			Query<InvTradeTransformDetail> query = session.createQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OBJID , transformOid);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
	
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
		
	public static CSBag putSuccessScreenMessageAndRefNo(CSBag outBag, SP orderResult, SP spin  ) throws KSPException{		
	
		String refNo = spin.getAsString(PARAM_KEY_REF_NO);
		
		StringBuilder refNoBuilder = new StringBuilder();
		StringBuilder screenMessageBuilder = new StringBuilder();
		screenMessageBuilder.append(String.format("Mesajınız %s mesaj numarası ile sistemimize kaydedilmiştir %n", spin.getAsString(PARAM_KEY_MESSAGE_ID)));
		
		for (int j = 1; j < orderResult.getSize(PARAM_KEY_LIST); j++) {
			String errorCode = orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ERROR_CODE);
			String errorDesc = !errorCode.equals(ErrorConstants._0000_errorCode) ? "- " + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ERROR_DESC) : "";
			
			screenMessageBuilder.append(String.format("%d. emrin sonucu: %s   %s %s %n", j, refNo, errorCode, errorDesc));

			if (orderResult.existsKey(PARAM_KEY_LIST, j, PARAM_KEY_REF_NO)) {

				if (!refNoBuilder.toString().equals(""))
					refNoBuilder.append(",");

				refNoBuilder.append("'" + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_REF_NO) + "'");
			}
		}

		String refNoStr = "AND SDE.DEMAT_REF_NO IN (" + refNoBuilder.toString() + ")";
		outBag.put(PARAM_KEY_REF_NO, refNoBuilder.toString());
		outBag.put(PARAM_KEY_EXTRA, refNoStr);

		AuroraScreenUI.createSuccessScreenMessage(outBag, spin.getAsString(PARAM_KEY_MESSAGE_ID), screenMessageBuilder.toString());
		return outBag;
	}
	
	public static BigDecimal convert2BigDecimal(String bigDecimalStr) {
		if(StringUtils.isBlank(bigDecimalStr))
			return BigDecimal.ZERO;
		
		return new BigDecimal(bigDecimalStr);
	}
	
}