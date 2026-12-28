package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADCR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_ONAY_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEBIT_CONSTR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFT_QUERY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYING_ORGANIZATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_RECEIPT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIPT_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RHNA_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RTABLE_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALES_FORM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECURITY_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_IP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_OK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_PI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.SEQ_UNKNOWN_REF_NO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTransReceipt;
import tr.com.mkk.ksp.unknownshare.presentation.aurora.BP30AU;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Kıymet Dönüşümlerinin Bakımı" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP30 {

	public static final String ADD_DEF_KH = "KH";
	public static final String ADD_DEF_KN = "KN";

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Kıymet Dönüşümlerinin Bakım giriş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakımı giriş bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakımı giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validatorNewBP30(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MBR_ID)))
			throw new KSPException(ErrorConstants.TM410_errorCode, "Üye kodu bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ACC_NO)))
			throw new KSPException(ErrorConstants.TM410_errorCode, "Hesap no bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REG_NO)))
			throw new KSPException(ErrorConstants.H002_errorCode, "Sicil no bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_SUB_ACC_NO)))
			throw new KSPException(ErrorConstants.H002_errorCode, "Alt hesap bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MIC)))
			throw new KSPException(ErrorConstants.H002_errorCode, "MIC bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ISIN)))
			throw new KSPException(ErrorConstants.H076_errorCode, "ISIN bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ADD_DEF)))
			throw new KSPException(ErrorConstants.T010_errorCode, "Ek tanım bilgisi dolu olmalıdır");
		
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_AMOUNT)) ||
				new BigDecimal(spin.getAsString(PARAM_KEY_AMOUNT)).compareTo(new BigDecimal("0")) == 0)
			throw new KSPException(ErrorConstants.BP014_errorCode, "Adet bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan Kıymet Dönüşümlerinin Bakımı giriş bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme
	 * işlemini gerçekleştiren metot.
	 * 
	 * @param spin
	 * @return spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP30_NEW_SEC_TRANSF_REQUEST)
	public SP processOrderNewRequest(SP spin) throws KSPException {
		
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			validatorNewBP30(spin);
			int orderNo = Integer.parseInt(spin.getAsString(PARAM_KEY_ORDER_INDEX));
			String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			AddDefCodeTrans addDefTrans = new AddDefCodeTrans();

			String mbrCode = spin.get(PARAM_KEY_MBR_ID).toString();
			String invAccNo = spin.get(PARAM_KEY_ACC_NO).toString();
			String regNo = spin.get(PARAM_KEY_REG_NO).toString();
			String invSubAccNo = spin.get(PARAM_KEY_SUB_ACC_NO).toString();
			String mic = spin.get(PARAM_KEY_MIC).toString();
			String isin = spin.get(PARAM_KEY_ISIN).toString();
			String addDefCode = spin.get(PARAM_KEY_ADD_DEF).toString();
			String plListOid = spin.existsKey(PARAM_KEY_PL_LIST_OID) ? spin.getAsString(PARAM_KEY_PL_LIST_OID) : "";
			BigDecimal amount = new BigDecimal(0);
			BigDecimal totalAmount;

			if (!spin.getAsString(PARAM_KEY_AMOUNT).trim().equals("")) {
				amount = new BigDecimal(spin.get(PARAM_KEY_AMOUNT).toString());
			}
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi

			SP senderMemberSp = UnknownShareUtil.getMemberById(senderMember, KSPConstants.SENDER);

			if (senderMemberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(KSPConstants.IHRACCI))
				throw new KSPException(ErrorConstants.YT016_errorCode, "Mesajı gönderen üye türü ihraççı olmamalıdır.");

			// Yetki kontrolü yapılır.
			UnknownShareUtil.hasPrivilege(userCode, senderMember, messageType, messagePurpose);

			// Üye geçerlilik kontrolü yapılır.
			UnknownShareUtil.validateMember(mbrCode, mic, userType, messageType, messagePurpose, KSPConstants.SENDER);

			// Hesap Geçerlilik ontrolü yapılır.
			UnknownShareUtil.validateAccount(mbrCode, invAccNo, userType, messageType, messagePurpose, KSPConstants.SENDER, mic);

			// ----------------------------
			// Sicil tanımlı olmalıdır
			// ----------------------------
			SP invSP = UnknownShareUtil.validateInvestor(regNo);

			// -----------------------------------------------------------------
			// Gönderen Yatırımcı hesap numarası sicile ait olmalıdır.
			// -----------------------------------------------------------------
			UnknownShareUtil.validateAccountOfInvestor(mbrCode, invAccNo, regNo);

			// ISIN_MIC geçerlilik kontrolü yapılır
			UnknownShareUtil.validateISIN(isin, mic, userType, messageType, messagePurpose);

			// MIC + ISIN kodu için takas grubu kontrolü yapılır. Takas grubu E
			// (Eski), Y (Yeni) olmalıdır. Hata Kodu = “TM484”
			String groupCode = UnknownShareUtil.getSecurityByIsinMic(isin, mic).getAsString(PARAM_KEY_GROUP_CODE);
			if (!(groupCode.equals(KSPConstants.TAKAS_GRUP_KODU_ESKI) || groupCode.equals(KSPConstants.TAKAS_GRUP_KODU_YENI))) {
				throw new KSPException(ErrorConstants.TM548_errorCode, "Takas grubu E (Eski), Y (Yeni) olmalıdır.");
			}

			// Ek tanım geçerlilik kontrolü yapılır
			UnknownShareUtil.validateAddDef(addDefCode, userType, messageType, messagePurpose, KSPConstants.SENDER, mbrCode);

			// Alt hesap numarası tanımlı olmalıdır
			if (UnknownShareUtil.getSubAccountFromCode(invSubAccNo).isEmpty()) {
				throw new KSPException(ErrorConstants.Y007_errorCode, "Alt Hesap tanımlı değildir", new String[] { invSubAccNo });
			}
			if (spin.existsKey(PARAM_KEY_PL_LIST_OID)) {
				SP tempSp = new SP()
						.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
						.put(PARAM_KEY_PL_LIST_OID, spin.getAsString(PARAM_KEY_PL_LIST_OID));
				tempSp = ServiceExecuter.execute(tempSp);
				String senderMbr = "";
				if (!tempSp.isEmpty()) {
					String sdrMbrOid = tempSp.getAsString(PARAM_KEY_SENDER_MEMBER);
					senderMbr = UnknownShareUtil.getMemberByOid(sdrMbrOid).getAsString(PARAM_KEY_MBR_ID);
				}
				SP memberSP = UnknownShareUtil.getMemberById(senderMbr, KSPConstants.SENDER);
				String mbrClassCode = memberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE);
				if (StringUtils.equals(invSubAccNo, KSPConstants.REHIN_ALINAN_KIYMETLER)
						&& StringUtils.equals(mbrClassCode, KSPConstants.mbrClass_Ihrac)) {
					throw new KSPException(ErrorConstants.Y316_errorCode, " Alt hesap RHNA ise rehne gönderen üye ihraççı olmamalıdır");
				}
			}
			String addDefOid = UnknownShareUtil.getSecAddDef(addDefCode).getAsString(PARAM_KEY_ADD_DEF_OID);
			String invAccOid = UnknownShareUtil.getAccountById(mbrCode, invAccNo).getAsString(PARAM_KEY_ACC_OID);
			String subAccOid = UnknownShareUtil.getSubAccountFromCode(invSubAccNo).getAsString(QUERY_PARAM_SUB_ACC_OID);
			String isinMicOid = UnknownShareUtil.getSecurityByIsinMic(isin, mic).getAsString(PARAM_KEY_ISIN_MIC_OID);

			String sqlStr = "select adt from AddDefCodeTrans adt where adt.opStat not in (:opStatIp,:opStatOk,:opStatPi) " +
					"and adt.invAccIdOid =:accIdOid and adt.isinMicOid =:isinMicOid " +
					"and adt.oldAddDefOid =:addDefCodeOid and adt.invSubAccIdOid =:subAccOid ";
			if (StringUtils.equals(KSPConstants.REHIN_ALINAN_KIYMETLER, invSubAccNo))
				sqlStr += "and adt.plListOid = :plListOid ";
			Query<?> query = session.createQuery(sqlStr);

			query.setParameter(QUERY_PARAM_ACC_ID_OID, invAccOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefOid);
			query.setParameter(QUERY_PARAM_SUB_ACC_OID, subAccOid);
			query.setParameter(QUERY_PARAM_OP_STAT_IP, KSPConstants.BP_CANCEL);
			query.setParameter(QUERY_PARAM_OP_STAT_OK, KSPConstants.BP_LAPPROVE);
			query.setParameter(QUERY_PARAM_OP_STAT_PI, KSPConstants.BP_PERIODIC_CANCEL);
			if (StringUtils.equals(KSPConstants.REHIN_ALINAN_KIYMETLER, invSubAccNo))
				query.setParameter("plListOid", plListOid);
			List list = query.list();
			BigDecimal pendingAmount = new BigDecimal(0);
			for (int i = 0; i < list.size(); i++)
				pendingAmount = pendingAmount.add(((AddDefCodeTrans) list.get(i)).getAmount());

			totalAmount = pendingAmount.add(amount);

			String mbrOid = "";
			if (!mbrCode.equals("")) {
				mbrOid = UnknownShareUtil.getMemberById(mbrCode, KSPConstants.RECEIVER).getAsString(PARAM_KEY_MBR_OID);
			}

			if ((KSPConstants.REHIN_ALINAN_KIYMETLER.equals(invSubAccNo) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(invSubAccNo))
					&& !plListOid.equals("")) {
				SP plBanlanceSP = new SP().setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
						.put(PARAM_KEY_ACCOUNT_OID, invAccOid)
						.put(PARAM_KEY_TYPE, KSPConstants.RECEIVER)
						.put(PARAM_KEY_ADD_DEF_OID, addDefOid)
						.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
				plBanlanceSP = ServiceExecuter.execute(plBanlanceSP);

				if (!plBanlanceSP.isEmpty()) {
					BigDecimal plBalance = new BigDecimal(0);
					for (int i = 0; i < plBanlanceSP.getSize(PARAM_KEY_TABLE); i++) {
						if (plListOid.equals(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_LIST_OID)))
							plBalance = plBalance.add(new BigDecimal(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_BALANCE)));
					}
					if (plBalance.subtract(totalAmount).signum() == -1 && (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(invSubAccNo)))
						throw new KSPException(ErrorConstants.B075_errorCode, "");
					if (amount.subtract(plBalance).signum() > 0) {
						throw new KSPException(ErrorConstants.B020_errorCode, "Rehin teminat bakiyesi yeterli olmalıdır");
					}
				}

			}
			else {
				// Bakiye - (Üye, Hesap, Alt Hesap, ISIN Kod, Ektanım
				// kayıtlarına ait IP veya OK olmayan dönüşüm emri toplamı) >=
				// Dönüşüm adedi olmalıdır. Hata Kodu = “B075”
				BigDecimal balance = new BigDecimal(
						UnknownShareUtil.getBalance(addDefOid, invAccOid, subAccOid, isinMicOid, mbrOid).getAsString(PARAM_KEY_BALANCE));
				if (balance.subtract(totalAmount).signum() == -1)
					throw new KSPException(ErrorConstants.B075_errorCode, "");
			}
			if (!addDefCode.equals("")) {
				UnknownShareUtil.getSecAddDefById(addDefCode).getAsString(PARAM_KEY_ADD_DEF_OID);
			}
			String invSubAccOid = "";
			if (!invSubAccNo.equals("")) {
				invSubAccOid = UnknownShareUtil.getSubAccountFromCode(invSubAccNo).getAsString(QUERY_PARAM_SUB_ACC_OID);
			}

			if (!invAccNo.equals("")) {
				if (!mbrCode.equals(""))
					invAccOid = UnknownShareUtil.getAccountById(mbrCode, invAccNo).getAsString(PARAM_KEY_ACC_OID);
				else
					throw new KSPException(ErrorConstants.TM410_errorCode, " 1.	Üye kodu girilmiş olmalıdır. ");
			}
			else {
				invAccOid = invAccNo;
			}

			Isin isinData = UnknownShareUtil.getIsinByisin(isin);

			String regFeeType = isinData.getRegFeeType();

			if (!(StringUtils.equals(regFeeType, "SIP") || StringUtils.equals(regFeeType, "HAS"))) {
				BigDecimal regFee = calculateRegFee(isinMicOid, spin.getAsString(PARAM_KEY_AMOUNT));

				if (regFee.compareTo(BigDecimal.ZERO) > 0 && spin.existsAndNotBlank(PARAM_KEY_RTABLE_SIZE) && spin.get(PARAM_KEY_RTABLE_SIZE).toInteger() == 0)
						throw new KSPException(ErrorConstants.BP070_errorCode, "Kıymet İçin Dekont Bilgisi Girilmelidir.");
			}

			SP secTransSP = UnknownShareUtil.getExemptSecTransByIsinMicOid(isinMicOid);

			if (secTransSP.existsKey(PARAM_KEY_ISIN_MIC_OID) && secTransSP.existsKey(PARAM_KEY_ERROR_DESC) && secTransSP.existsKey(PARAM_KEY_END_DATE)) {
				String errorDesc = secTransSP.getAsString(PARAM_KEY_ERROR_DESC);
				MKKDateTime endDate = new MKKDateTime(secTransSP.getAsString(PARAM_KEY_END_DATE));
				MKKDateTime dateNow = new MKKDateTime(true);
				if (MKKDateTimeUtil.isAfterDate(endDate, dateNow)) {
					boolean found = false;
					SP exInvSP = UnknownShareUtil.getExemptInv(isinMicOid, new MKKDateTime(true).toDateString(), invSP.getAsString(PARAM_KEY_INV_OID));
					if (!exInvSP.isEmpty()) {
						for (int i = 0; i < exInvSP.getSize(PARAM_KEY_LIST); i++) {
							BigDecimal remainder = exInvSP.get(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER).toBigDecimal();
							if (remainder.compareTo(amount) >= 0) {
								found = true;
								break;
							}
						}
					}
					if (!found)
						throw new KSPException(ErrorConstants.TM626_errorCode, errorDesc);
				}
			}

			String newAddDefOid = UnknownShareUtil.getSecAddDef("A").getAsString(PARAM_KEY_ADD_DEF_OID);
			String salesForm    = spin.getAsString(PARAM_KEY_SALES_FORM);
			String debitConstr  = spin.getAsString(PARAM_KEY_DEBIT_CONSTR);
			
			if (StringUtils.isNotEmpty(debitConstr))
				addDefTrans.setDebitConstraint(debitConstr);

			addDefTrans.setAddDefOid(newAddDefOid);
			addDefTrans.setAmount(amount);
			addDefTrans.setInvSubAccIdOid(invSubAccOid);
			addDefTrans.setIsinMicOid(isinMicOid);
			addDefTrans.setOldIsinMicOid(isinMicOid);
			addDefTrans.setOldAddDefOid(addDefOid);

			addDefTrans.setMbrIdOid(mbrOid);
			addDefTrans.setInvAccIdOid(invAccOid);
			addDefTrans.setMsgIdOid(msgOid);
			addDefTrans.setMsgSeqNo(new BigDecimal(orderNo));

			String refNo = UnknownShareUtil.getRefNo(SEQ_UNKNOWN_REF_NO);

			addDefTrans.setRefNo(new BigDecimal(refNo));
			addDefTrans.setOpStat(KSPConstants.BP_NEW_REQUEST);
			addDefTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			addDefTrans.setRegNoIdOid(invSP.getAsString(PARAM_KEY_INV_OID));
			addDefTrans.setSellingPeriod("");
			addDefTrans.setPlListOid(plListOid);
			
			if (StringUtils.equals(KSPConstants.REHIN_ALINAN_KIYMETLER, invSubAccNo))
				addDefTrans.setRhnaInvOid(spin.getAsStringNotFound(PARAM_KEY_RHNA_INV_OID));
			
			addDefTrans.setSalesForm(salesForm);
			
			session.save(addDefTrans);
			
			for (int i = 0; i < spin.getSize(PARAM_KEY_RTABLE); i++) {

				AddDefCodeTransReceipt addDefTransReceipt = null;

				// Ödeme Dekont Tarihi güncel tarihten büyük yada güncel tarihe eşit olmalıdır.
				MKKDateTime paymentReceiptDate = new MKKDateTime(spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_PAYMENT_RECEIPT_DATE) ? spin.getAsString(PARAM_KEY_RTABLE, i, "PAYMENT_RECEIPT_DATE") : "");
				if (MKKDateTimeUtil.isAfterDate(paymentReceiptDate, new MKKDateTime(true))) {
					throw new KSPException(ErrorConstants.T110_errorCode, "Ödeme Dekont Tarihi güncel tarihten küçük yada güncel tarihe eşit olmalıdır.");
				}

				if (spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_ADCR_OID))
					addDefTransReceipt = session.get(AddDefCodeTransReceipt.class, spin.getAsString(PARAM_KEY_RTABLE, i, PARAM_KEY_ADCR_OID));
				else
					addDefTransReceipt = new AddDefCodeTransReceipt();

				addDefTransReceipt.setAddDefCodeOid(addDefTrans.getObjid());
				addDefTransReceipt.setEftQueryNo(spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_EFT_QUERY_NO) ? spin.getAsString(PARAM_KEY_RTABLE, i, "EFT_QUERY_NO") : "");
				addDefTransReceipt.setPayingOrganization(spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_PAYING_ORGANIZATION) ? spin.getAsString(PARAM_KEY_RTABLE, i, "PAYING_ORGANIZATION") : "");
				addDefTransReceipt.setPaymentReceiptDate(paymentReceiptDate.toString());
				addDefTransReceipt.setReceiptPrice(spin.existsAndNotBlank(PARAM_KEY_RTABLE, i, PARAM_KEY_RECEIPT_PRICE) ? new BigDecimal(spin.getAsString(PARAM_KEY_RTABLE, i, "RECEIPT_PRICE")) : null);
				EntityUtil.saveOrUpdateEntity(addDefTransReceipt);
			
			}

			session.flush();
			session.evict(addDefTrans);

			MkkLogger.log(MkkLevel.INFO, "REF NO - B30 -> " + refNo);


			spOut.put(PARAM_KEY_REF_NO, refNo);

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, "HATASIZ");

			boolean hasApproveAuth = hasPrivilege(userCode, senderMember, messageType, UnknownShareConstants.PURPOSE_BP32_SEC_TRANSF_REQUEST_APPROVE);
			
			if (hasApproveAuth) {
				SP orderReqApprSP = new SP();
				orderReqApprSP.putAll(spin);
				orderReqApprSP.put(PARAM_KEY_REF_NO, refNo);
				orderReqApprSP.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_BP32_SEC_TRANSF_REQUEST_APPROVE);

				orderReqApprSP.setServiceName(MksServiceEnum.BP32_SEC_TRANSF_APPROVE);
				ServiceExecuter.execute(orderReqApprSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static boolean hasPrivilege(String userCode, String issuerMember, String messageType, String messagePurpose)throws KSPException{
		boolean hasPrivilege = false;
		try {
			UnknownShareUtil.hasPrivilege(userCode, issuerMember, messageType, messagePurpose);
			hasPrivilege = true;
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.INFO, e);	
		}
		return hasPrivilege;
	}
	
	/**
	 * BP30_NEW_SEC_TRANSF_REQUEST_CSV Aracı kurum kıymet dönüşüm talep giriş csv işlemlerinin yapıldığı metot.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.BP30_NEW_SEC_TRANSF_REQUEST_CSV)
	public SP newSecTransfRequestCSV(SP spin) throws KSPException {
		SP outSP = new SP();
		HashMap hm = new HashMap();
		HashMap csvMap = new HashMap();
		CsvReader csv = null;
		try {
			// --------------------
			// CSV parse işlemleri
			// --------------------
			String csvStr = spin.getAsString(PARAM_KEY_CSV);
			csv = CsvReader.parse(csvStr);
			spin.remove(PARAM_KEY_CSV);

			SP orderSP = new SP(); // CSV emir satırı

			boolean onlyOnce = true;
			while (csv.readRecord()) {
				// ----------------------------------------------
				// CSV log işlemi için csv satırı oluşturulur
				// --------------------------------------------
				String csvRow = csv.getRawRecord();

				String orderIdx = csv.get(0);
				String mbrId = csv.get(1);
				String mbrAccNo = csv.get(2);
				String subAccNo = csv.get(4);
				String mic = csv.get(5);
				String isin = csv.get(6);
				String addDefCode = csv.get(7);

				String key = mbrId + mbrAccNo + mic + isin + addDefCode + subAccNo;

				if (hm.containsKey(key)) {
					KSPException ke = new KSPException(ErrorConstants.BP021_errorCode,
							"Aynı üye,hesap,alt hesap,mic, ısın, ektanım bilgisine sahip birden fazla satır bulunmamalıdır.");
					MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), orderIdx, csvRow, ke);
					if (onlyOnce) {
						String csvRowExist = (String) hm.get(key);
						String tempCsv[] = StringUtils.split(csvRowExist, ",");
						MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString(PARAM_KEY_MESSAGE_OID), tempCsv[0], csvRowExist, ke);
						csvMap.remove(tempCsv[0]);
						onlyOnce = false;
					}
				}
				else {
					hm.put(key, csvRow);
					csvMap.put(orderIdx, orderIdx);
				}
			}

			csv = CsvReader.parse(csvStr);
			while (csv.readRecord()) {

				// ----------------------------------------------
				// CSV log işlemi için csv satırı oluşturulur
				// --------------------------------------------

				String csvRow = csv.getRawRecord();
				String orderIdx = csv.get(0);

				if (!csvMap.containsKey(orderIdx)) // BP021 olanlari atla
					continue;

				String mbrId = csv.get(1);
				String mbrAccNo = csv.get(2);
				String regNo = csv.get(3);
				String subAccNo = csv.get(4);
				String mic = csv.get(5);
				String isin = csv.get(6);
				String addDefCode = csv.get(7);
				String transAmount = csv.get(8);
				String debitConst = csv.get(9);
				String salesForm = csv.get(10);

				orderSP.put(PARAM_KEY_MBR_ID, mbrId);
				orderSP.put(PARAM_KEY_ACC_NO, mbrAccNo);
				orderSP.put(PARAM_KEY_REG_NO, regNo);
				orderSP.put(PARAM_KEY_SUB_ACC_NO, subAccNo);
				orderSP.put(PARAM_KEY_MIC, mic);
				orderSP.put(PARAM_KEY_ISIN, isin);
				orderSP.put(PARAM_KEY_ADD_DEF, addDefCode);
				orderSP.put(PARAM_KEY_AMOUNT, transAmount);
				orderSP.put(PARAM_KEY_DEBIT_CONSTR, debitConst);
				orderSP.put(PARAM_KEY_SALES_FORM, salesForm);

				orderSP.put(PARAM_KEY_CSV_ROW, csvRow);
				orderSP.put(PARAM_KEY_ORDER_INDEX, orderIdx);
				orderSP.putAll(spin);

				if ((KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccNo) ||
						KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccNo)) &&
						(addDefCode.equals(ADD_DEF_KH) || addDefCode.equals(ADD_DEF_KN))) {
					SP resultSP = new SP()
							.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
							.put(PARAM_KEY_ACCOUNT_OID, UnknownShareUtil.getAccountById(mbrId, mbrAccNo).getAsString(PARAM_KEY_ACC_OID))
							.put(PARAM_KEY_TYPE, "TM50")
							.put(PARAM_KEY_ISIN_MIC_OID, UnknownShareUtil.getSecIsinById(isin).getAsString(PARAM_KEY_ISIN_OID))
							.put(PARAM_KEY_ADD_DEF_OID, UnknownShareUtil.getSecAddDefById(addDefCode).getAsString(PARAM_KEY_ADD_DEF_OID))
							.put(PARAM_KEY_SUB_ACCOUNT_OID, UnknownShareUtil.getSubAccountFromCode(subAccNo).getAsString(QUERY_PARAM_SUB_ACC_OID));
					resultSP = ServiceExecuter.execute(resultSP);
					for (int i = 0; i < resultSP.getSize(PARAM_KEY_TABLE); i++) {
						orderSP.put(PARAM_KEY_PL_LIST_OID, resultSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_LIST_OID));
						orderSP.setServiceName(MksServiceEnum.BP30_NEW_SEC_TRANSF_REQUEST_APPROVE);
						ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE);
					}
				}
				else {
					orderSP.setServiceName(MksServiceEnum.BP30_NEW_SEC_TRANSF_REQUEST_APPROVE);
					ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE);
					orderSP.clear();
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

	/**
	 * BP30_NEW_SEC_TRANSF_REQUEST_APPROVE Aracı kurum kıymet dönüşüm talep giriş ve onay işlemlerinin çağrıldığı metot.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP30_NEW_SEC_TRANSF_REQUEST_APPROVE)
	public SP newSecTransfRequestApprove(SP spin) throws KSPException {

		SP outSP = new SP();
		try {
			String msgIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String orderIdx = spin.getAsString(PARAM_KEY_ORDER_INDEX);
			String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);

			try {
				// --------------------------------
				// Mesaj yetki kontrolü yapılır.
				// --------------------------------
				String senderUserCode = spin.getAsString(PARAM_KEY_SENDER);
				String senderMbr = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
				String messageType = spin.getAsString(PARAM_KEY_TYPE);
				String senderType = spin.getAsString(PARAM_KEY_SENDER_TYPE);

				UnknownShareUtil.hasPrivilege(senderUserCode, senderMbr, messageType, UnknownShareConstants.PURPOSE_BP30_NEW_SEC_TRANSF_REQUEST_CSV);

				String mbrId = spin.getAsString(PARAM_KEY_MBR_ID);
				String mbrAccNo = spin.getAsString(PARAM_KEY_ACC_NO);
				String subAccNo = spin.getAsString(PARAM_KEY_SUB_ACC_NO);
				String mic = spin.getAsString(PARAM_KEY_MIC);
				String isin = spin.getAsString(PARAM_KEY_ISIN);
				String addDefCode = spin.getAsString(PARAM_KEY_ADD_DEF);
				String transAmount = spin.getAsString(PARAM_KEY_AMOUNT);
				String regNo = spin.getAsString(PARAM_KEY_REG_NO);
				String debitConst = spin.getAsString(PARAM_KEY_DEBIT_CONSTR);
				String salesForm = spin.getAsString(PARAM_KEY_SALES_FORM);

				// ----------------------------------------------------------------------
				// Mesajı gönderen üye ile csvde iletilen üyenin aynı olması
				// gerekir.
				// ----------------------------------------------------------------------
				if (!senderMbr.equals(mbrId))
					throw new KSPException(ErrorConstants.Y311_errorCode,
							"CSV Gönderen üye ile Dönüşüm yapılacak kıymetin ait olduğu hesabın üyesi aynı olmalıdır.");

				if (!(KSPConstants.SERBEST.equals(subAccNo) || KSPConstants.YATIRIMCI_BLOKAJ.equals(subAccNo)
						|| KSPConstants.HAPIS_HESABI.equals(subAccNo)))
					throw new KSPException(ErrorConstants.Y310_errorCode, "Alt Hesap No SERB, YBLK veya HAPS olmalıdır.");

				if (!(BP30AU.ADD_DEF_1.equals(addDefCode) || BP30AU.ADD_DEF_2.equals(addDefCode)))
					throw new KSPException(ErrorConstants.TM836_errorCode, "Dönüşümü yapılacak kıymetin ektanımı KN ve KH harici olamaz");

				if (UnknownShareConstants.DEBIT_CONST_CSV_YES.equals(debitConst))
					debitConst = UnknownShareConstants.DEBIT_CONST_YES;
				else if (UnknownShareConstants.DEBIT_CONST_CSV_NO.equals(debitConst))
					debitConst = UnknownShareConstants.DEBIT_CONST_NO;
				
				if (UnknownShareConstants.SALES_FORM_CSV_YES.equals(salesForm))
					salesForm = UnknownShareConstants.SALES_FORM_YES;
				else if (UnknownShareConstants.SALES_FORM_CSV_NO.equals(salesForm))
					salesForm = UnknownShareConstants.SALES_FORM_NO;

				SP orderNewReqSP = new SP();
				orderNewReqSP.put(PARAM_KEY_MBR_ID, mbrId);
				orderNewReqSP.put(PARAM_KEY_ACC_NO, mbrAccNo);
				orderNewReqSP.put(PARAM_KEY_REG_NO, regNo);
				orderNewReqSP.put(PARAM_KEY_SUB_ACC_NO, subAccNo);
				orderNewReqSP.put(PARAM_KEY_MIC, mic);
				orderNewReqSP.put(PARAM_KEY_ISIN, isin);
				orderNewReqSP.put(PARAM_KEY_ADD_DEF, addDefCode);
				orderNewReqSP.put(PARAM_KEY_AMOUNT, transAmount);
				orderNewReqSP.put(PARAM_KEY_DEBIT_CONSTR, debitConst);
				orderNewReqSP.put(PARAM_KEY_SALES_FORM, salesForm);
                               
				orderNewReqSP.put(PARAM_KEY_MESSAGE_OID, msgIdOid);
				orderNewReqSP.put(PARAM_KEY_ORDER_INDEX, orderIdx);
				orderNewReqSP.put(PARAM_KEY_SENDER, senderUserCode);
				orderNewReqSP.put(PARAM_KEY_SENDER_MEMBER, senderMbr);
				orderNewReqSP.put(PARAM_KEY_TYPE, messageType);
				orderNewReqSP.put(PARAM_KEY_SENDER_TYPE, senderType);
				orderNewReqSP.put(PARAM_KEY_PURPOSE, UnknownShareConstants.PURPOSE_BP30_NEW_SEC_TRANSF_REQUEST);

				orderNewReqSP.setServiceName(MksServiceEnum.BP30_NEW_SEC_TRANSF_REQUEST);
				ServiceExecuter.execute(orderNewReqSP);

				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIdx, csvRow, null);
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, new KSPException(ex));
				MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIdx, csvRow, new KSPException(ex));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}
	
	public static BigDecimal calculateRegFee(String isinMicOid, String amount) throws KSPException {
		SP secPriceSP = new SP();
		secPriceSP.setServiceName(MksServiceEnum.SECURITIES_GET_CLOSEST_NONZERO_SECURITY_PRICE)
		        .put(PARAM_KEY_ISIN_MIC_OID, isinMicOid)
		        .put(PARAM_KEY_AK_ONAY_TARIHI, MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).toString());
		secPriceSP = ServiceExecuter.execute(secPriceSP);

		String securityPrice = secPriceSP.existsKey(PARAM_KEY_SECURITY_PRICE) && null != secPriceSP.getAsString(PARAM_KEY_SECURITY_PRICE)
		        ? secPriceSP.getAsString(PARAM_KEY_SECURITY_PRICE)
		        : "";
		BigDecimal secPrice = new BigDecimal(securityPrice);
		BigDecimal donusumAdet = new BigDecimal(amount);

		return secPrice.multiply(donusumAdet).subtract(donusumAdet).multiply(new BigDecimal(2)).divide(new BigDecimal(1000), 2, RoundingMode.HALF_UP);
	}
}