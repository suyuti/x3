package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.DATE_OF_CONVERSION;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SENDER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.IHRACCI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_NEW_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_PERIODIC_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_LAPPROVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_CANCEL_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_ALINAN_KIYMETLER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_VERILEN_KIYMETLER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_ENTER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NAKIT_PIYASASI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NDAY_AFTER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_IP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_PI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_OK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_IG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Kıymet Dönüşümlerinin Bakımı" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP32 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakım bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakımı onay bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakımı onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_APPROVE_BP32(SP spin) throws KSPException {

		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_REF_NO)))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_MSG_NO)))
			throw new KSPException(ErrorConstants.M039_errorCode, "Mesaj numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ORDER_NO)))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakımı onay bilgilerinin doğruluğunu kontrol ederek
	 * veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakım onay bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakım onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP32_SEC_TRANSF_APPROVE)
	public SP processOrder_APPROVE(SP spin) throws KSPException {
		Session session = null;
		try {

			session = HibernateUtil.getSession();
			int orderNo = Integer.parseInt(spin.getAsString(PARAM_KEY_ORDER_INDEX));
			BigDecimal totalAmount;
			AddDefCodeTrans addDefTrans;

			String refNo = spin.get(PARAM_KEY_REF_NO).toString();
			String mbrCode = spin.get(PARAM_KEY_MBR_ID).toString();
			String invAccNo = spin.get(PARAM_KEY_ACC_NO).toString();
			String regNo = spin.get(PARAM_KEY_REG_NO).toString();
			String mic = spin.get(PARAM_KEY_MIC).toString();
			String isin = spin.get(PARAM_KEY_ISIN).toString();
			BigDecimal amount = new BigDecimal(spin.get(PARAM_KEY_AMOUNT).toString());
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);// Kullanıcı tipi
			String plListOid = spin.existsKey(PARAM_KEY_PL_LIST_OID) ? spin.getAsString(PARAM_KEY_PL_LIST_OID) : "";
			SP senderMemberSp = UnknownShareUtil.getMemberById(senderMember, SENDER);

			if (senderMemberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE).equals(IHRACCI))
				throw new KSPException(ErrorConstants.YT016_errorCode, "Mesajı gönderen üye türü ihraççı olmamalıdır.");

			// Yetki kontrolü yapılır.
			UnknownShareUtil.hasPrivilege(userCode, senderMember, messageType, messagePurpose);

			// Dönüşüm referans numarası tanımlı olmalıdır
			MkkLogger.log(MkkLevel.INFO, "REF NO - B32 -> " + refNo);
			addDefTrans = UnknownShareUtil.getAddDefTransInformationByRefno(refNo);
			if (addDefTrans == null) {
				throw new KSPException(ErrorConstants.TM155_errorCode, "Ref no tanımlı olmalıdır.");
			}
			if (!addDefTrans.getOpStat().equals(BP_NEW_REQUEST)) {
				throw new KSPException(ErrorConstants.TM486_errorCode, "Durum kodu IG olmalıdır");
			}
			// Üye geçerlilik kontrolü yapılır.
			UnknownShareUtil.validateMember(mbrCode, mic, userType, messageType, messagePurpose, SENDER);

			// Hesap Geçerlilik ontrolü yapılır.
			UnknownShareUtil.validateAccount(mbrCode, invAccNo, userType, messageType, messagePurpose, SENDER, mic);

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

			String invAccOid = addDefTrans.getInvAccIdOid();
			String addDefOid = addDefTrans.getOldAddDefOid();
			String subAccOid = addDefTrans.getInvSubAccIdOid();
			String isinMicOid = addDefTrans.getIsinMicOid();
			String mbrIdOid = addDefTrans.getMbrIdOid();
			int nDay = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(DATE_OF_CONVERSION).getKeyValue());
			String subAccCode = subAccOid != null ? UnknownShareUtil.getSubAccountFromOid(subAccOid).getAsString(QUERY_PARAM_SUB_ACC_CODE) : "";

			String sqlStr = "select adt from AddDefCodeTrans adt where adt.opStat not in (:opStatIp,:opStatOk,:opStatIg,:opStatPi) " +
					"and adt.invAccIdOid =:accIdOid and adt.isinMicOid =:isinMicOid " +
					"and adt.oldAddDefOid =:addDefCodeOid and adt.invSubAccIdOid =:subAccOid ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter(QUERY_PARAM_ACC_ID_OID, invAccOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefOid);
			query.setParameter(QUERY_PARAM_SUB_ACC_OID, subAccOid);
			query.setParameter(QUERY_PARAM_OP_STAT_IP, BP_CANCEL);
			query.setParameter(QUERY_PARAM_OP_STAT_PI, BP_PERIODIC_CANCEL);
			query.setParameter(QUERY_PARAM_OP_STAT_OK, BP_LAPPROVE);
			query.setParameter(QUERY_PARAM_OP_STAT_IG, BP_CANCEL_REQUEST);

			List list = query.list();
			BigDecimal pendingAmount = new BigDecimal(0);
			for (int i = 0; i < list.size(); i++)
				pendingAmount = pendingAmount.add(((AddDefCodeTrans) list.get(i)).getAmount());

			totalAmount = pendingAmount.add(amount);

			// Bakiye - (Üye, Hesap, Alt Hesap, ISIN Kod, Ektanım kayıtlarına
			// ait IP veya OK olmayan dönüşüm emri toplamı) >= Dönüşüm adedi
			// olmalıdır. Hata Kodu = “B075”
			BigDecimal balance = new BigDecimal(
					UnknownShareUtil.getBalance(addDefOid, invAccOid, subAccOid, isinMicOid, mbrIdOid).getAsString(PARAM_KEY_BALANCE));
			if (balance.subtract(totalAmount).signum() == -1)
				throw new KSPException(ErrorConstants.BP011_errorCode, "");

			if (amount != null && !amount.toString().equals("") && !addDefOid.equals("") && !invAccOid.equals("")) {
				if ((REHIN_ALINAN_KIYMETLER.equals(subAccCode) || REHIN_VERILEN_KIYMETLER.equals(subAccCode))
						&& !plListOid.equals("")) {
					SP plBanlanceSP = new SP()
							.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
							.put(PARAM_KEY_ACCOUNT_OID, invAccOid)
							.put(PARAM_KEY_TYPE, RECEIVER)
							.put(PARAM_KEY_ADD_DEF_OID, addDefOid)
							.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
					plBanlanceSP = ServiceExecuter.execute(plBanlanceSP);

					/** plbalance kontrolu */
					if (!plBanlanceSP.isEmpty()) {
						BigDecimal plBalance = new BigDecimal(0);
						for (int i = 0; i < plBanlanceSP.getSize(PARAM_KEY_TABLE); i++) {
							if (plListOid.equals(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_LIST_OID)))
								plBalance = plBalance.add(new BigDecimal(plBanlanceSP.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_PL_BALANCE)));
						}
						if (amount.subtract(plBalance).signum() > 0) {
							throw new KSPException(ErrorConstants.B020_errorCode, "Rehin teminat bakiyesi yeterli olmalıdır");
						}
					}
				}
				else {
					if (UnknownShareUtil.getBalance(addDefOid, invAccOid, subAccOid, isinMicOid, mbrIdOid).isEmpty()) {
						throw new KSPException(ErrorConstants.B032_errorCode, " Yeterli Bakiye olmalıdır");
					}
					else if (amount
							.subtract(new BigDecimal(
									UnknownShareUtil.getBalance(addDefOid, invAccOid, subAccOid, isinMicOid, mbrIdOid).getAsString(PARAM_KEY_BALANCE)))
							.signum() > 0) {
						throw new KSPException(ErrorConstants.B032_errorCode, " Yeterli bakiye olmalıdır");
					}
				}
			}

			SP secTransSP = UnknownShareUtil.getExemptSecTransByIsinMicOid(UnknownShareUtil.getIsinMicOidFromIsin(isin, mic));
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

			String exchangeDateNDayAfter = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(new MKKDateTime(true).toDateString(), mic, NAKIT_PIYASASI, NDAY_AFTER,
					nDay);
			
			if (StringUtils.isEmpty(exchangeDateNDayAfter)) {
				throw new KSPException(ErrorConstants.TM488_errorCode, "Dönüşüm Tarihi takas takviminde tanımlı olmalıdır.");
			}

			addDefTrans.setTransformDate(exchangeDateNDayAfter);
			addDefTrans.setOpStat(BP_ENTER);
			addDefTrans.setAkTransfAppDate(new MKKDateTime(true).toDateString());
			addDefTrans.setAkTransfAppTime(new MKKDateTime(false).toTimeString());

			session.saveOrUpdate(addDefTrans);
			session.flush();

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, "HATASIZ");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile kaydedilecek olan Kıymet Dönüşümlerinin Bakımı iptal bilgilerinin doğruluğunu kontrol ederek
	 * veritabanına kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Kıymet Dönüşümlerinin Bakım iptal bilgilerini karşılayan metottan gelen ve Kıymet Dönüşümlerinin Bakım iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP32_SEC_TRANSF_CANCEL)
	public SP processOrder_CANCEL(SP spin) throws KSPException {

		Session session = null;
		try {

			session = HibernateUtil.getSession();
			int orderNo = Integer.parseInt(spin.getAsString(PARAM_KEY_ORDER_INDEX));
			AddDefCodeTrans addDefTrans;

			String refNo = spin.get(PARAM_KEY_REF_NO).toString();
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String messagePurpose = spin.getAsString(PARAM_KEY_PURPOSE);
			String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);

			UnknownShareUtil.hasPrivilege(userCode, senderMember, messageType, messagePurpose);

			addDefTrans = UnknownShareUtil.getAddDefTransInformationByRefno(refNo);
			if (addDefTrans == null)
				throw new KSPException(ErrorConstants.TM155_errorCode, "Ref no tanımlı olmalıdır.");

			if (!addDefTrans.getOpStat().equals(BP_NEW_REQUEST))
				throw new KSPException(ErrorConstants.TM486_errorCode, "Durum kodu IG olmalıdır");

			addDefTrans.setOpStat(BP_CANCEL);

			session.saveOrUpdate(addDefTrans);
			session.flush();

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderNo), ErrorConstants._0000_errorCode, "HATASIZ");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return spin;

	}

}