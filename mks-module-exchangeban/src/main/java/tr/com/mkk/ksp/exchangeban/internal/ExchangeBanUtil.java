/*
 * Created on 05.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAN_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.RefNoGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanBalanceLog;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanBalanceTransType;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping;
import tr.com.mkk.ksp.exchangeban.orm.ExchBannedSecadddef;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanCancelType;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanLog;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanType;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Component(name = MksComponent.ExchangeBan)
public class ExchangeBanUtil implements KSPConstants, ExchangeBanConstants {
	/**
	 * <b>Servis adi: </b>EXCHANGEBAN_IS_INVESTOR_BANNED <br>
	 * <b>Amac: </b>Yatırımcının yasaklı olup olmadıgı bilgisini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(FIRST_NAME ve LAST_NAME ve FATHER_NAME ve MOTHER_NAME ve BIRTH_DATE) veya MERNIS veya TITLE veya REGISTRY_NO_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_IS_INVESTOR_BANNED)
	public SP isInvestorBanned(SP spin) throws KSPException {
		Session session = null;
		List list = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			if (spin.existsKey("FIRST_NAME") && spin.existsKey("LAST_NAME") && spin.existsKey("FATHER_NAME") && spin.existsKey("MOTHER_NAME")
					&& spin.existsKey("BIRTH_DATE")) {

				// ExchangeBan exchangeBan = new ExchangeBan();
				Query<?> query = session.createQuery("select exchangeBan from ExchangeBan as exchangeBan where " +
						"exchangeBan.firstName =:firstName and exchangeBan.lastName =:lastName " +
						"and exchangeBan.fatherName =:fatherName and exchangeBan.motherName =:motherName " +
						"and to_char(exchangeBan.birthDate,'YYYYMMDD') =:birthDate " +
						"and exchangeBan.banOpStat='Y'");
				query.setParameter("firstName", spin.getAsString("FIRST_NAME"));
				query.setParameter("lastName", spin.getAsString("LAST_NAME"));
				query.setParameter("fatherName", spin.getAsString("FATHER_NAME"));
				query.setParameter("motherName", spin.getAsString("MOTHER_NAME"));
				query.setParameter("birthDate", spin.getAsString("BIRTH_DATE"));

				list = query.list();

				if (list.size() > 0)
					spout.put("EXIST", "TRUE");
				else
					spout.put("EXIST", "FALSE");
			}
			else if (spin.existsKey("MERNIS")) {
				// ExchangeBan exchangeBan = new ExchangeBan();
				Query<ExchangeBan> query = session.createQuery("select exchangeBan from ExchangeBan as exchangeBan where exchangeBan.mernis =:mernis and exchangeBan.banOpStat='Y'");
				query.setParameter("mernis", spin.getAsString("MERNIS"));

				list = query.list();

				if (list.size() > 0)
					spout.put("EXIST", "TRUE");
				else
					spout.put("EXIST", "FALSE");
			}
			else if (spin.existsKey("VKN")) {
				Query<?> query = session.createQuery("select exchangeBan from ExchangeBan as exchangeBan where exchangeBan.taxNo =:taxNo " +
						"and exchangeBan.banOpStat='Y'");
				query.setParameter("taxNo", spin.getAsString("VKN"));

				list = query.list();

				if (list.size() > 0)
					spout.put("EXIST", "TRUE");
				else
					spout.put("EXIST", "FALSE");

			}
			else if (spin.existsKey("TITLE")) {
				Query<?> query = session.createQuery("select exchangeBan from ExchangeBan as exchangeBan where exchangeBan.title =:title " +
						"and exchangeBan.banOpStat='Y'");
				query.setParameter("title", spin.getAsString("TITLE"));

				list = query.list();

				if (list.size() > 0)
					spout.put("EXIST", "TRUE");
				else
					spout.put("EXIST", "FALSE");

			}
			else if (spin.existsKey("REGISTRY_NO_OID")) {
				Query<?> query = session.createQuery("select exchangeBan from ExchangeBan as exchangeBan where exchangeBan.regNoOid =:regno_oid " +
						"and exchangeBan.banOpStat='Y'");
				query.setParameter("regno_oid", spin.getAsString("REGISTRY_NO_OID"));

				list = query.list();

				if (list.size() > 0)
					spout.put("EXIST", "TRUE");
				else
					spout.put("EXIST", "FALSE");
			}
			else {
				if (list == null)
					throw new IllegalArgumentException("list değeri null olamaz");
			}

			ExchangeBan exchangeBan = null;
			if (spout.getAsString("EXIST").equals("TRUE") && spin.existsKey("REGISTRY_NO_OID") &&
					(spin.existsKey("FIRST_NAME") && spin.existsKey("LAST_NAME") && spin.existsKey("MOTHER_NAME") && spin.existsKey("FATHER_NAME")
							&& spin.existsKey("BIRTH_DATE"))
					|| (spin.existsKey("MERNIS")) || spin.existsKey("TITLE")) {

				for (int i = 0; i < list.size(); i++) {
					exchangeBan = ((ExchangeBan) list.get(i));
					exchangeBan.setRegNoOid(spin.getAsString("REGISTRY_NO_OID"));
					session.update(exchangeBan);

					if (spin.existsKey("FROM") && spin.getAsString("FROM").equals("TH28")) {
						SP notifSP = new SP();
						notifSP.put("TYPE", KSPConstants.HESAP);
						notifSP.put("PURPOSE", ExchangeBanConstants.NOTIFY_BANNED_ID_MATCH);
						notifSP.put("FIRST_NAME", exchangeBan.getFirstName());
						notifSP.put("LAST_NAME", exchangeBan.getLastName());
						notifSP.put("TITLE", exchangeBan.getTitle());
						SP isinMic = getIsinMicSP(exchangeBan.getIsinMicOid(), "", "");
						if (isinMic.existsKey("ISIN"))
							notifSP.put("ISIN", isinMic.getAsString("ISIN"));
						notifSP.put("ISLEM_TIPI", exchangeBan.getBanType().getBanDesc());
						notifSP.put("BAN_START_DATE", MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchangeBan.getBanStartDate())));
						notifSP.put("BAN_END_DATE", MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchangeBan.getBanEndDate())));
						ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
					}
				}
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_NEW_BAN_REF_NO <br>
	 * <b>Amac: </b>Yeni bir yasak referans numarası üretir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>BAN_REF_NO
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_NEW_BAN_REF_NO)
	public SP getNewExchangeBanRefNo(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			// yasak referans numarası üretiliyor...
			long banRefNo = Long.parseLong(HibernateUtil.sequenceGenerator("SEQ_BAN_REF_NO"));

			String transformedBanRefNo = RefNoGenerator.createRefNo(banRefNo, "");

			spout.put("BAN_REF_NO", transformedBanRefNo);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>EXCHANGEBAN_UPDATE_REGISTRY_NO_OID <br>
	 * <b>Amac: </b>EXCHANGE_BANS tablosundaki REGISTRY_NO, FIRST_NAME, LAST_NAME, MERNIS, FATHER_NAME, MOTHER_NAME, BIRTH_DATE, TITLE alanlari guncellennir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>
	 * <ul>
	 * <li>OLD_REGISTRY_NO, NEW_REGISTRY_NO, NEW_FIRST_NAME, NEW_LAST_NAME, NEW_MERNIS, NEW_FATHER_NAME, NEW_MOTHER_NAME, NEW_BIRTH_DATE, NEW_TITLE
	 * </ul>
	 * <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE[OBJID] --> update edilen kayitlarin objidleri
	 * </ul>
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_UPDATE_REGISTRY_NO_OID)
	public SP updateRegistryNoOid(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String newfirstName = "";
		String newlastName = "";
		String newMernis = "";
		String newTitle = "";
		String newVkn = "";
		String oldfirstName = "";
		String oldlastName = "";
		String oldTitle = "";
		String oldVkn = "";
		String oldMernis = "";

		try {
			session = HibernateUtil.getSession();
			int indexExchBan = 0;
			String banOpStat = spIn.getAsString("OP_STAT");
			newfirstName = spIn.getAsString("NEW_FIRST_NAME");
			newlastName = spIn.getAsString("NEW_LAST_NAME");
			newMernis = spIn.getAsString("NEW_MERNIS");
			newTitle = spIn.getAsString("NEW_TITLE");
			newVkn = spIn.getAsString("NEW_TAX_NO");
			oldfirstName = spIn.getAsString("OLD_FIRST_NAME");
			oldlastName = spIn.getAsString("OLD_LAST_NAME");
			oldTitle = spIn.getAsString("OLD_TITLE");
			oldVkn = spIn.getAsString("OLD_TAX_NO");
			oldMernis = spIn.getAsString("OLD_MERNIS");
			boolean notif = false;

			ExchangeBan exchangeBan = null;
			String str = "select eb from ExchangeBan eb where eb.regNoOid= :registryNoOid ";
			if (StringUtils.isNotBlank(banOpStat))
				str += "and eb.banOpStat= :banOpStat ";

			Query<?> query = session.createQuery(str);
			query.setParameter("registryNoOid", spIn.getAsString("OLD_REGISTRY_NO_OID"));
			if (StringUtils.isNotBlank(banOpStat))
				query.setParameter("banOpStat", banOpStat);

			List listExchangeBans = query.list();

			for (int i = 0; i < listExchangeBans.size(); i++) {
				exchangeBan = (ExchangeBan) listExchangeBans.get(i);

				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(exchangeBan);
					session.refresh(exchangeBan);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Kaydin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				exchangeBan.setRegNoOid(spIn.getAsString("NEW_REGISTRY_NO_OID"));
				exchangeBan.setFirstName(newfirstName);
				exchangeBan.setLastName(newlastName);
				exchangeBan.setMernis(spIn.getAsString("NEW_MERNIS"));
				exchangeBan.setFatherName(spIn.getAsString("NEW_FATHER_NAME"));
				exchangeBan.setMotherName(spIn.getAsString("NEW_MOTHER_NAME"));
				exchangeBan.setBirthDate(spIn.getAsString("NEW_BIRTH_DATE"));
				exchangeBan.setTitle(spIn.getAsString("NEW_TITLE"));
				session.update(exchangeBan);
				String banTypeCode = exchangeBan.getBanType().getBanTypeCode();
				banOpStat = exchangeBan.getBanOpStat();
				spOut.put("TABLE_EXCHANGE_BANS", indexExchBan++, "OBJID", exchangeBan.getObjid());
				// TH56 Sicil birleştirme ve TH40 benzeri sicil update işlemleri için bildirim atılır.
				if ((StringUtils.equals(banTypeCode, BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI) || StringUtils.equals(banTypeCode, BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI)
						|| StringUtils.equals(banTypeCode, BAN_TYPE_CODE_BAKIYE_ISLEMI_YAPMA) || StringUtils.equals(banTypeCode, BAN_TYPE_CODE_YASAGA_KONU_BAKIYEYE_ISLEM_YAP)
						|| StringUtils.equals(banTypeCode, BAN_TYPE_CODE_BAKIYELERE_ISLEM_YAP)) && StringUtils.equals(banOpStat, ISLEM_YASAKLI)
						&& StringUtils.equals(exchangeBan.getOpStat(), ExchangeBanConstants.OP_STAT_APPROVE)) {
					spIn.remove("MSG_FUNCTION_OID");
					spIn.remove("PURPOSE");
					spIn.remove("TYPE");
					spIn.put("TYPE", KSPConstants.HESAP);
					if (StringUtils.equals(spIn.getAsString("PROCESS"), PROCESS_MERGE)) {
						spIn.put("PURPOSE", ExchangeBanConstants.PURPOSE_BAN_MERGE_REGISTRY_NOTIF);
						notif = true;
					}
					else {
						int k = 0;

						if (isValueChanged(newfirstName, oldfirstName)) {
							spIn.put("TABLE", k, "NEW_VALUE", newfirstName);
							spIn.put("TABLE", k, "OLD_VALUE", oldfirstName);
							spIn.put("TABLE", k, "UPDATED_FIELD", "Ad");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + FIRST_NAME);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), oldfirstName, newfirstName);
							k++;
						}
						if (isValueChanged(newlastName, oldlastName)) {
							spIn.put("TABLE", k, "NEW_VALUE", newlastName);
							spIn.put("TABLE", k, "OLD_VALUE", oldlastName);
							spIn.put("TABLE", k, "UPDATED_FIELD", "Soyad");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + LAST_NAME);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), oldlastName, newlastName);
							k++;
						}
						if (isValueChanged(newMernis, oldMernis)) {
							spIn.put("TABLE", k, "NEW_VALUE", newMernis);
							spIn.put("TABLE", k, "OLD_VALUE", oldMernis);
							spIn.put("TABLE", k, "UPDATED_FIELD", "TCKN/YKN");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + MERNIS);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), oldMernis, newMernis);
							k++;
						}
						if (isValueChanged(newTitle, oldTitle)) {
							spIn.put("TABLE", k, "NEW_VALUE", newTitle);
							spIn.put("TABLE", k, "OLD_VALUE", oldTitle);
							spIn.put("TABLE", k, "UPDATED_FIELD", "Ünvan");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + TITLE);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), oldTitle, newTitle);
							k++;
						}
						if (isValueChanged(newVkn, oldVkn)) {
							spIn.put("TABLE", k, "NEW_VALUE", newVkn);
							spIn.put("TABLE", k, "OLD_VALUE", oldVkn);
							spIn.put("TABLE", k, "UPDATED_FIELD", "VKN");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + TAX_NO);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), oldVkn, newVkn);
							k++;
						}
						if (isValueChanged(spIn.getAsString("NEW_FATHER_NAME"), spIn.getAsString("OLD_FATHER_NAME"))) {
							spIn.put("TABLE", k, "NEW_VALUE", spIn.getAsString("NEW_FATHER_NAME"));
							spIn.put("TABLE", k, "OLD_VALUE", spIn.getAsString("OLD_FATHER_NAME"));
							spIn.put("TABLE", k, "UPDATED_FIELD", "Baba Adı");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + FATHER_NAME);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), spIn.getAsString("OLD_FATHER_NAME"),
									spIn.getAsString("NEW_FATHER_NAME"));
							k++;
						}
						if (isValueChanged(spIn.getAsString("NEW_MOTHER_NAME"), spIn.getAsString("OLD_MOTHER_NAME"))) {
							spIn.put("TABLE", k, "NEW_VALUE", spIn.getAsString("NEW_MOTHER_NAME"));
							spIn.put("TABLE", k, "OLD_VALUE", spIn.getAsString("OLD_MOTHER_NAME"));
							spIn.put("TABLE", k, "UPDATED_FIELD", "Anne Adı");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + MOTHER_NAME);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), spIn.getAsString("OLD_MOTHER_NAME"),
									spIn.getAsString("NEW_MOTHER_NAME"));
							k++;
						}
						if (isValueChanged(spIn.getAsString("NEW_BIRTH_DATE"), spIn.getAsString("OLD_BIRTH_DATE"))) {
							spIn.put("TABLE", k, "NEW_VALUE", spIn.getAsString("NEW_BIRTH_DATE"));
							spIn.put("TABLE", k, "OLD_VALUE", spIn.getAsString("OLD_BIRTH_DATE"));
							spIn.put("TABLE", k, "UPDATED_FIELD", "Doğum Tarihi");
							ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + BIRTH_DATE);
							ExchangeBanUtil.insertExchangeBanLog(exchangeBan, spIn.getAsString("MESSAGE_OID"), exchBanLogFieldMapping, new BigDecimal(k), spIn.getAsString("OLD_BIRTH_DATE"),
									spIn.getAsString("NEW_BIRTH_DATE"));
							k++;
						}
						if (isValueChanged(newfirstName, oldfirstName) || isValueChanged(newlastName, oldlastName) || isValueChanged(newMernis, oldMernis)
								|| isValueChanged(newTitle, oldTitle) || isValueChanged(newVkn, oldVkn)) {
							spIn.put("PURPOSE", ExchangeBanConstants.PURPOSE_BAN_UPDATE_REGISTRY_NOTIF);
							notif = true;

						}
						else if (isValueChanged(spIn.getAsString("NEW_FATHER_NAME"), spIn.getAsString("OLD_FATHER_NAME"))
								|| isValueChanged(spIn.getAsString("NEW_MOTHER_NAME"), spIn.getAsString("OLD_MOTHER_NAME"))
								|| isValueChanged(spIn.getAsString("NEW_BIRTH_DATE"), spIn.getAsString("OLD_BIRTH_DATE"))) {
							spIn.put("PURPOSE", ExchangeBanConstants.PURPOSE_BAN_UPDATE_REGISTRY_NOTIF_MKK);
							notif = true;
						}
					}

				}
			}
			if (notif)
				ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);

			if (listExchangeBans.size() > 0)
				session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static boolean isValueChanged(Object oldValue, Object newValue) {
		if ((null != oldValue && !oldValue.equals(newValue)) ||
				(null != newValue && !newValue.equals(oldValue))) {
			return true;
		}
		return false;
	}

	/**
	 * <b>Servis adi: </b>EXCHANGEBAN_GET_BANNED_INVESTORS_FOR_TAKAS <br>
	 * <b>Amac: </b> Yasakli_Yatirimcilar(Exchange_Bans) listesinde Yasak_durum_kodu(Ban_Op_stat)= "Y" ve takas takvimine göre Yasak Ilk Tarihi (Ban_Start_Date)+3 = Güncel tarih olan yatirimcilari
	 * döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>TABLE --> REGISTRY_NO
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_GET_BANNED_INVESTORS_FOR_TAKAS)
	public SP getBannedInvestorsForTakas(SP spIn) throws Exception {
		SP spOut = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select distinct eb.regNoOid from ExchangeBan eb where " +
							"    eb.banOpStat = 'Y' " +
							"and eb.banStartDate <= TO_DATE(:date, 'YYYYMMDD')" +
							"and eb.regNoOid is not null ");

			String settlementDate = SettlementCalendarUtil.getSettlementDateDayBefore(KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI, 3);

			if (settlementDate != null) {
				query.setParameter("date", settlementDate);
				List list = query.list();

				for (int i = 0; i < list.size(); i++)
					spOut.put("TABLE", i, "REGISTRY_NO_OID", ((Object) list.get(i)).toString());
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
	 * <b>Servis adi: </b>EXCHANGEBAN_IS_EXCH_BAN_EXISTS <br>
	 * <b>Amac: </b> Girilen sicil no, yasak durum kodu ve işlem durum koduna ait yasak olup olmadığını dönen servis <br>
	 * <b>Spect: </b> - <br>
	 * <b>Input: </b> REGISTRY_NO <br>
	 * <b>Input: </b> OP_STAT <br>
	 * <b>Input: </b> BAN_OP_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXISTS
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_IS_EXCH_BAN_EXISTS)
	public SP isExchangeBanExists(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			String regNo = spin.getAsString("REGISTRY_NO");
			String isinMicOid = spin.getAsStringNotFound("ISIN_MIC_OID");
			String opStat = spin.existsAndNotBlank("OP_STAT") ? spin.getAsString("OP_STAT") : KSPConstants.OP_STAT_ONAY;
			String banOpStat = spin.existsAndNotBlank("BAN_OP_STAT") ? spin.getAsString("BAN_OP_STAT") : KSPConstants.EVET;
			
			SP invSp = call_ACCOUNT_GET_INVESTOR_BY_REGNO(regNo);
			if (!invSp.existsKey("INV_OID"))
				throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");
				
			String regNoOid = invSp.getAsString("INV_OID");
					
			List<String> banTypeList =null;
			if(spin.getSize("BAN_TYPE_LIST") > 0) {
				banTypeList = new ArrayList<>();
				for (int i = 0; i < spin.getSize("BAN_TYPE_LIST"); i++)
					banTypeList.add(spin.getAsString("BAN_TYPE_LIST", i, "BAN_TYPE"));
			}

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from ExchangeBan excBan ");
			queryBuilder.append(" where excBan.opStat = :opStat ");
			queryBuilder.append("   and excBan.banOpStat = :banOpStat ");
			queryBuilder.append("   and excBan.regNoOid = :regNoOid");
			if(StringUtils.isNotBlank(isinMicOid))
				queryBuilder.append(" and excBan.isinMicOid = :isinMicOid");
			
			if(banTypeList != null && banTypeList.size() > 0)
				queryBuilder.append(" and excBan.banType.banTypeCode in (:banTypeList)");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("opStat", opStat);
			query.setParameter("banOpStat", banOpStat);
			query.setParameter("regNoOid", regNoOid);
			if (StringUtils.isNotBlank(isinMicOid))
				query.setParameter("isinMicOid", isinMicOid);
			
			if (banTypeList != null && banTypeList.size() > 0)
				query.setParameterList("banTypeList", banTypeList);

			boolean exists = query.iterate().hasNext();

			spout.put("EXISTS", exists);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * SERVICE_NAME: ACCOUNT_GET_INVESTOR_BANN_DATE
	 * 
	 * Üye ve hesap no üzerinden bulunan sicil numasına ait işlem yasağı kaydının başlangıç ve bitiş tarihlerini döner
	 * 
	 * @param spBag
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BANN_DATE)
	public SP getInvestorBanStartAndEndDate(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();

		try {
			session = HibernateUtil.getSession();
			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();

			Query<?> query = session.createQuery("select excBan.banStartDate, excBan.banEndDate "
					+ "from AccsInMbr aim, AccountIdentity accIdentity, ExchangeBan excBan "
					+ "where aim.mbrAccNo = :accNo "
					+ " and " + "aim.memberByMbrIdOid.mbrId = :mbrId "
					+ " and aim.account = accIdentity.account "
					+ " and accIdentity.investor.objid = excBan.regNoOid"
					+ " and excBan.banOpStat = :pBanOpStat"
					+ " and excBan.opStat = :pOpStat ");

			query.setParameter("mbrId", mbrId);
			query.setParameter("accNo", accNo);
			query.setParameter("pBanOpStat", KSPConstants.EVET);
			query.setParameter("pOpStat", KSPConstants.ONAY);

			List list = query.list();

			if (list.size() > 0) {
				Object[] row = (Object[]) list.get(0);

				if (row[0] == null)
					oBag.put("BAN_START_DATE", "");
				else
					oBag.put("BAN_START_DATE", row[0].toString());

				if (row[1] == null)
					oBag.put("BAN_END_DATE", "");
				else
					oBag.put("BAN_END_DATE", row[1].toString());

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return oBag;
	}

	/**
	 * Servis adi: EXCHANGEBAN_GET_FIRST_BAN_OF_INVESTOR Sicile ait yasak kayıtlarından yasak başlangıç tarihine göre ilk olanını döner
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_GET_FIRST_BAN_OF_INVESTOR)
	public SP getFirstBanOfInvestor(SP spin) throws KSPException {
		Session session = null;
		List list = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			String mbrId = spin.getAsString("MBR_ID");
			String accNo = spin.getAsString("ACC_NO");

			Query<?> query = session.createQuery("select ai,eb from AccsInMbr aim, AccountIdentity ai, ExchangeBan eb " +
					"where aim.mbrAccNo = :accNo " +
					"and aim.memberByMbrIdOid.mbrId = :mbrId " +
					"and aim.account = ai.account " +
					"and ai.investor.objid = eb.regNoOid " +
					"and eb.banOpStat = '" + KSPConstants.EVET + "' " +
					"and eb.opStat = '" + KSPConstants.ONAY + "' " +
					"order by eb.banStartDate ");

			query.setParameter("mbrId", mbrId);
			query.setParameter("accNo", accNo);

			list = query.list();
			AccountIdentity accIdentity;
			ExchangeBan exchBan;
			Object[] obj;

			if (list.size() > 0) {
				obj = (Object[]) list.get(0);
				accIdentity = null != obj[0] ? (AccountIdentity) obj[0] : null;
				exchBan = null != obj[1] ? (ExchangeBan) obj[1] : null;
				if (null != accIdentity && null != exchBan) {
					spout.put("REGISTRY_NO", accIdentity.getInvestor().getRegistryNo());
					spout.put("BAN_START_DATE", exchBan.getBanStartDate());
					spout.put("FNAME_LNAME_TITLE", ExchangeBanUtil.getFNameLNameTitle(accIdentity.getInvestor().getFirstName(),
							accIdentity.getInvestor().getLastName(),
							accIdentity.getInvestor().getTitle()));
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;

	}

	/**
	 * Bildirim işlemlerini çağıran servis.
	 *
	 * @param spin Bildirim yapılacak bilgiler
	 * @param orderIndex Bildirim emir sıra numarası
	 * @param errorCode Hata kodu
	 * @param errorDesc Hata açıklaması
	 * @throws KSPException, CSException
	 **/
	public static void call_NOTIFICATION_MAKE_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDesc) throws KSPException {
		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		if (!"".equals(orderIndex))
			spNotification.put(ORDER_INDEX, orderIndex);
		else
			spNotification.put(ORDER_INDEX, "1");

		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDesc);

		try {
			ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * İlgili mesajı gönderen kullanıcının mesajı göndermeye yetkisi olup olmadığının kontrolünü yapan servisi çağırır. İlgili servis mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ
	 * listesinden yetki kontrolü yapar.
	 *
	 * @param userCode Kullanıcı kodu
	 * @param msgType Mesaj tipi
	 * @param msgPurpose Mesaj işlevi
	 * @param mbrId Mesajı gönderen üye
	 * @throws KSPException
	 *
	 **/
	public static void call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String msgType, String msgPurpose, String mbrId) throws KSPException {
		SP message = new SP();
		SP spout = null;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			message.put("USER_CODE", userCode);
			message.put("MSG_TYPE", msgType);
			message.put("MSG_PURPOSE", msgPurpose);
			message.put("MBR_ID", mbrId);

			spout = ServiceExecuter.executeInNewTx(message);
			if (!spout.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan kıymet transfer etmeye yetkisi yok");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Borsa işlem yasağı konma öncesinde ekrandan gelen verilerin belirlenen standartlara uygunluğunu ve gerekli verilerin dolu olup olmadığının kontrolünü yapar.
	 * 
	 * @param inBag Ekrandan gelen bilgiler
	 * @throws CSException Validation sonucunda uygun olmayan bir veri olması durumunda
	 */
	public static void validateExchangeBan(CSBag inBag) throws CSException, KSPException {
		String cmbBanAdjNo = inBag.get(PARAM_KEY_CMB_BAN_ADJ_NO).toString();
		String banStartDateStr = inBag.get(PARAM_KEY_BAN_START_DATE).toString();
		String banEndDateStr = inBag.get(PARAM_KEY_BAN_END_DATE).toString();
		String banTypeCode = inBag.get(PARAM_KEY_BAN_TYPE_CODE).toString();
		MKKDateTime banStartDate = null;
		MKKDateTime banEndDate = null;

		if ("".equals(cmbBanAdjNo))
			ExceptionHandler.throwCSException("SPK Karar No boş bırakılamaz");

		if ("".equals(banStartDateStr))
			ExceptionHandler.throwCSException("Yasak başlangıç tarihi boş bırakılamaz");

		banStartDate = new MKKDateTime(banStartDateStr);

		if (!"".equals(banEndDateStr))
			banEndDate = new MKKDateTime(banEndDateStr);

		if (null != banEndDate) {
			if (MKKDateTimeUtil.isBeforeDate(banEndDate, banStartDate))
				ExceptionHandler.throwCSException("Yasak bitiş tarihi başlangıç tarihinden önce olamaz");
		}

		String banSicilVarMi = inBag.get(SICIL_VAR_MI).toString();

		// Sicili var mı?
		if (SICIL_VAR.equals(banSicilVarMi)) {
			String regNo = inBag.get(REGISTRY_NO).toString();
			String firstName = inBag.get(FIRST_NAME).toString();
			String title = inBag.get(TITLE).toString();

			if ("".equals(regNo))
				ExceptionHandler.throwCSException("Sicil numarası boş bırakılamaz");

			if ("".equals(firstName) && "".equals(title))
				ExceptionHandler.throwCSException("Sicil bilgilerine ulaşılamadı");

		}
		else if (SICIL_YOK.equals(banSicilVarMi)) {
			String banPersonType = inBag.get(PERSON_TYPE).toString();

			if (GERCEK.equals(banPersonType)) {
				if (YERLI.equals(inBag.get(YERLI_KISI_MI).toString())) {
					String tcKimlikNo = inBag.get(MERNIS).toString();

					if ("".equals(tcKimlikNo))
						ExceptionHandler.throwCSException("Yasaklı kişinin MERNIS numarası alınamadı");
				}
				else if (YABANCI.equals(inBag.get(YERLI_KISI_MI).toString())) {
					String tcknOrYkn = inBag.get(MERNIS).toString();
					String vknGercek = inBag.get("VKN_GERCEK").toString();
					String firstName = inBag.get(FIRST_NAME).toString();
					String lastName = inBag.get(LAST_NAME).toString();
					String motherName = inBag.get(MOTHER_NAME).toString();
					String fatherName = inBag.get(FATHER_NAME).toString();
					String birthDateStr = inBag.get(BIRTH_DATE).toString();

					if ("".equals(tcknOrYkn)) {
						if ("".equals(vknGercek)) {
							if ("".equals(firstName))
								ExceptionHandler.throwCSException("Yasaklı kişinin adı alınamadı");
							else if ("".equals(lastName))
								ExceptionHandler.throwCSException("Yasaklı kişinin soyadı alınamadı");
							else if ("".equals(motherName))
								ExceptionHandler.throwCSException("Yasaklı kişinin anne adı alınamadı");
							else if ("".equals(fatherName))
								ExceptionHandler.throwCSException("Yasaklı kişinin baba adı alınamadı");
							else if ("".equals(birthDateStr))
								ExceptionHandler.throwCSException("Yasaklı kişinin doğum tarihi alınamadı");
						}
					}
				}
			}
			else if (TUZEL.equals(banPersonType)) {
				String title = inBag.get(TITLE).toString();
				String vknTuzel = inBag.get("VKN_TUZEL").toString();
				if ("".equals(vknTuzel)) {
					if ("".equals(title))
						ExceptionHandler.throwCSException("Yasaklı firmanın ünvanı alınamadı");
				}
			}
		}

		if (BAN_TYPE_CODE_YASAGA_KONU_BAKIYEYE_ISLEM_YAP.equals(banTypeCode)) {
			if ("".equals(inBag.get(ISIN).toString()))
				throw new KSPException(ErrorConstants.IY08_errorCode,
						"Yasak tipi 'Suça Konu Bakiyeye İşlem Yap' seçili iken suça konu kıymet bilgisi girilmelidir");
		}

	}

	/**
	 * Borsa işlem yasağı konma öncesinde ekrandan gelen verilerin belirlenen standartlara uygunluğunu ve gerekli verilerin dolu olup olmadığının kontrolünü yapar.
	 * 
	 * @param inBag Ekrandan gelen bilgiler
	 * @throws CSException Validation sonucunda uygun olmayan bir veri olması durumunda
	 */
	public static void validateExchangeBanRemoveEntry(CSBag inBag) throws CSException {
		String cmbBanAbolNo = inBag.get(CMB_BAN_ABOL_NO).toString();
		String banRemoveTypeCode = inBag.get(BAN_REMOVE_TYPE_CODE).toString();
		String courtAdjNo = inBag.get(COURT_ADJ_NO).toString();
		String courtName = inBag.get(COURT_NAME).toString();
		String hasSicilNo = inBag.get(HAS_REGISTRY_NO).toString();
		String banBalTransTypeCode = inBag.get(BAN_BAL_TRANS_OP_TYPE_CODE).toString();

		if (StringUtils.isEmpty(cmbBanAbolNo))
			ExceptionHandler.throwCSException("IY09 SPK Yasak Kaldırma Kararı boş geçilemez.");
		if (hasSicilNo.equals("0") && !banBalTransTypeCode.equals(NO_BALANCE_OP))
			ExceptionHandler
					.throwCSException("IY010 Sicilsiz işlem yasağı kaldırma işlemlerinde Bakiye İşlem Seçeneği Bakiye İşlemi Yapmasın olmalıdır.");
		if (banRemoveTypeCode.equals(BAN_REMOVE_TYPE_CODE_COURT_ORDER)) {
			if (StringUtils.isEmpty(courtAdjNo))
				ExceptionHandler.throwCSException("IY06 Yasak Kaldırma Nedeni MAHKEME KARARI iken Mahkeme Karar No boş geçilemez.");
			if (StringUtils.isEmpty(courtName))
				ExceptionHandler.throwCSException("IY07 Yasak Kaldırma Nedeni MAHKEME KARARI iken Mahkeme Adı boş geçilemez.");
		}

	}

	/**
	 * İşlem yasağı giriş(IY10) ve işlem yasağı onay(IY11) usecaseleri için belirli kontrolleri yapar
	 *
	 * @param regNo sicil numarası
	 * @param tcKimlikNo tc kimlik numarası
	 * @param title ünvan
	 * @param spkKararNo Spk karar numarası
	 * @param mic MIC kodu
	 * @param banBeginDateStr Yasak başlangıç tarih (YYYYMMDD formatında)
	 * @param banEndDateStr Yasak bitiş tarihi (YYYYMMDD formatında)
	 * @throws KSPException
	 **/
	public static SP controlExchangeBan(String regNo, String mernis, String title, String cmbBanAdjNo, String mic, String isin,
	        String banStartDateStr, String banEndDateStr, boolean fromCSV) throws KSPException {
		MKKDateTime banStartDate = new MKKDateTime(banStartDateStr);
		MKKDateTime today = new MKKDateTime(true);
		SP spOut = new SP();
		// -------------------------
		// i.
		// kıymet kontrolü yapılır
		// -------------------------
		if (!"".equals(mic) && !"".equals(isin)) {
			SP isinMicSP = call_SECURITIES_GET_DEFINED_ISIN_MIC(mic, isin, "");

			if (isinMicSP.isEmpty())
				throw new KSPException(ErrorConstants.H010_errorCode, "isin + mic sistemde tanımlı olmalıdır.");
			else
				spOut.put("ISIN_MIC_OID", isinMicSP.getAsString("ISIN_MIC_OID"));
		}

		if (!fromCSV) {
			// ------------------------------------------------------------------------------------------------------------------------------------------------------
			// TC kimlik no'dan sicil numarası çekme işlemi burada yapılıyor çünkü
			// hem sicil girildiği durumda tc kimlik no birden fazla sicile ait
			// olmamalı
			// kontrolü yapılıyor hem de sicil girilmediği durumda tc kimlik no'ya
			// ait sicil olmamalı kontrolü yapılıyor.
			// ------------------------------------------------------------------------------------------------------------------------------------------------------
			SP mernisSp = null;
			if (!"".equals(mernis))
				mernisSp = call_ACCOUNT_GET_INVESTOR_BY_MERNIS(mernis);

			// --------------------------------------------------------------------------
			// iii.
			// sicil numarası iletilmişse sicil numarası sistemde tanımlı olmalıdır
			// --------------------------------------------------------------------------
			if (!"".equals(regNo)) {
				SP invSp = call_ACCOUNT_GET_INVESTOR_BY_REGNO(regNo);

				if (invSp.isEmpty())
					throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");

				String tcKimlikNoInv = invSp.getAsStringNotFound("MERNIS");
				String titleInv = null != invSp.get("TITLE") ? invSp.getAsString("TITLE") : "";
				spOut.put("REGISTRY_NO_OID", invSp.getAsString("INV_OID"));

				// ---------------------------------------------------------------------
				// v.
				// Yatırımcı sicil numarası T.C. Kimlik numarasına ait olmalıdır.
				// ---------------------------------------------------------------------
				// Veritabanında Null olan kayıtlar 0 olarak gelmektedir ! Ekrandan boş olarak geliyor..
				tcKimlikNoInv = tcKimlikNoInv.equals("0") ? "" : tcKimlikNoInv;
				if (!mernis.equals(tcKimlikNoInv))
					throw new KSPException(ErrorConstants.Y074_errorCode, "Yatırımcı sicil numarası T.C. Kimlik numarasına ait olmalıdır.");

				// ----------------------------------------------------------
				// vi.
				// Unvan bilgisi yatırımcı sicil numarasına ait olmalıdır.
				// ----------------------------------------------------------
				if (!title.equals(titleInv))
					throw new KSPException(ErrorConstants.Y075_errorCode, "Unvan bilgisi yatırımcı sicil numarasına ait olmalıdır.");
			}
			else {
				// --------------------------------------------------------------------------------------------------------------------------------
				// viii. 01
				// sicil no iletilmemişse, tckimlik no kullanılarak sicil
				// sorgulaması yapıldığı zaman sicil numarası sistemde var
				// olmamalıdır.
				// --------------------------------------------------------------------------------------------------------------------------------
				if (!"".equals(mernis) && mernisSp != null && !mernisSp.isEmpty())
					throw new KSPException(ErrorConstants.Y304_errorCode,
					        "Girilen TC Kimlik Numarası için sistemde kayıtlı sicil bulunmaktadır. İşlem Yasağı koyma işlemini SİCİL VAR seçeneği ile sicil numarasını girerek gerçekleştiriniz.");
			}
		}

		// --------------------------------------------------------------
		// vii. 01
		// yasak başlangıç tarihi güncel tarihten büyük olmamalı
		// --------------------------------------------------------------
		if (MKKDateTimeUtil.isAfterDate(banStartDate, today))
			throw new KSPException(ErrorConstants.T091_errorCode, "Yasak İlk tarih güncel tarihten büyük olmamalıdır");

		// --------------------------------------------------------------
		// vii. 02
		// Yasak bitiş tarihi başlangıç tarihinden büyük olmalıdır
		// --------------------------------------------------------------
		if (!"".equals(banEndDateStr)) {
			MKKDateTime banEndDate = new MKKDateTime(banEndDateStr);

			if (MKKDateTimeUtil.isBeforeDate(banEndDate, banStartDate))
				throw new KSPException(ErrorConstants.IY04_errorCode, " Yasak Bitiş Tarihi, yasak başlangıç tarihinden büyük yada eşit olmalıdır.");
		}

		return spOut;
	}

	/**
	 * Yasak tipinden Yasak tipi kaydını döndürür
	 * 
	 * @param session
	 * @param banTypeCode yasak tipi (1: Bakiyelere İşlem Yap, 2: Yasağa Konu Bakiyeye İşlem Yap, 3:Bakiye İşlemi Yapma)
	 * @return ExchangeBanType EXCHANGE_BAN_TYPES kaydı
	 * @throws KSPException
	 */
	public static ExchangeBanType getExchBanType(String banTypeCode) throws KSPException {
		ExchangeBanType exchBanType = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ebt from ExchangeBanType ebt where " +
					"ebt.banTypeCode = :banType ");

			query.setParameter("banType", banTypeCode);
			List list = query.list();

			if (list.size() == 1)
				exchBanType = (ExchangeBanType) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exchBanType;
	}

	/**
	 * Yasak iptal kodundan tipinden Yasak İptal Tipi kaydını döndürür
	 * 
	 * @param session , banCancelTypeCode
	 * @return ExchangeBanCancelType
	 * @throws KSPException
	 */
	public static ExchangeBanCancelType getExchBanCancelType(String banCancelTypeCode) throws KSPException {
		ExchangeBanCancelType exchBanCancelType = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ebt from ExchangeBanCancelType ebt where " +
					"ebt.banCancelTypeCode = :banType ");

			query.setParameter("banType", banCancelTypeCode);
			List list = query.list();

			if (list.size() == 1)
				exchBanCancelType = (ExchangeBanCancelType) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exchBanCancelType;
	}

	/**
	 * Yasak iptal kodundan tipinden Yasak İptal Tipi kaydını döndürür
	 * 
	 * @param session , banCancelTypeCode
	 * @return ExchangeBanCancelType
	 * @throws KSPException
	 */
	public static ExchBanBalanceTransType getExchBanBalanceTransType(String banBalanceTransTypeCode) throws KSPException {
		ExchBanBalanceTransType exchBanBalanceTransType = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ebt from ExchBanBalanceTransType ebt where " +
					"ebt.banBalanceTransTypeCode = :banType ");

			query.setParameter("banType", banBalanceTransTypeCode);
			List list = query.list();

			if (list.size() == 1)
				exchBanBalanceTransType = (ExchBanBalanceTransType) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exchBanBalanceTransType;
	}

	/**
	 * Yasak kaydını döndürür
	 * 
	 * @param session
	 * @param exchBanOid EXCHANGE_BANS tablosunun OBJID'si
	 * @return ExchangeBan EXCHANGE_BAN kaydı
	 * @throws KSPException
	 */
	public static ExchangeBan getExchBan(String exchBanOid) throws KSPException {
		ExchangeBan exchBan = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eb from ExchangeBan eb where eb.objid = :exchBanOid ");

			query.setParameter("exchBanOid", exchBanOid);
			List list = query.list();

			if (list.size() == 1)
				exchBan = (ExchangeBan) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exchBan;

	}

	/**
	 * Yasak güncelleme kaydını döndürür
	 * 
	 * @param session
	 * @param exchBanOid EXCHANGE_BAN_UPDATES tablosunun OBJID'si
	 * @return ExchangeBanUpdate EXCHANGE_BAN_UPDATES kaydı
	 * @throws KSPException
	 */
	public static ExchangeBanUpdate getExchBanUpdate(String exchBanUpdateOid) throws KSPException {
		ExchangeBanUpdate exchBanUpdate = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ebu from ExchangeBanUpdate ebu where " +
					"ebu.objid = :exchBanUpdateOid ");

			query.setParameter("exchBanUpdateOid", exchBanUpdateOid);
			List list = query.list();

			if (list.size() == 1)
				exchBanUpdate = (ExchangeBanUpdate) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exchBanUpdate;
	}

	/**
	 * Sicil objidsi verilen yatırımcının kıymet sınıfı genel parametre ile belirlenmiş bakiyeleri döndüren servisi çağırır. İşlem yapılacak bakiyenin kıymet sınıfları aşağıdaki gibidir
	 * 
	 * HISSE_SENEDI (HS): 1 BORSA_YATIRIM_FONU (BYF) : 2 YATIRIM_ORTAKLIGI (YO) : 4 FON (Fon) : 8 OZEL_SEKTOR_TAHVILI (OST) : 16 DIBS (DB) : 32 OPSIYONLAR (OP) : 64 HAKLAR (HK) : 128
	 *
	 * Hangi kıymet sınıflarına ait bakiye çekileceği belirlenirken yukarıdaki kıymet sınıflarının toplamı ele alınır. 3 için HISSE_SENEDI + BORSA_YATIRIM_FONU , 5 için YATIRIM_ORTAKLIGI +
	 * HISSE_SENEDI ... Default değeri 3'tür. (HISSE_SENEDI + BORSA_YATIRIM_FONU)
	 *
	 * @param regNo Sicil numarası
	 * @return SP
	 * @throws KSPException, CSException
	 **/
	public static SP call_INSTRUCTION_GET_BALANCE_BY_REG_NO(String regNoOid, SP spSecClassList) throws KSPException {
		SP balSp = new SP();
		balSp.putAll(spSecClassList);
		balSp.setServiceName(MksServiceEnum.MKK_INST_BALANCE_BY_REG_NO);
		balSp.put("REGISTRY_NO_OID", regNoOid);
		return ServiceExecuter.execute(balSp);
	}

	/**
	 * Sicil numarası verilen yatırımcıyı döndüren servisi çağırır
	 *
	 * @param regNo Sicil numarası
	 * @return SP
	 * @throws KSPException, CSException
	 **/
	public static SP call_ACCOUNT_GET_INVESTOR_BY_REGNO(String regNo) throws KSPException {
		SP invSp = new SP();
		invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		invSp.put("CRI_REG_NO", regNo);
		invSp.put("INV_STAT", KSPConstants.HEPSI);
		return ServiceExecuter.execute(invSp);
	}

	/**
	 * Sicil numarası verilen yatırımcının hesaplarını döndüren servisi çağırır
	 *
	 * @param regNo Sicil numarası
	 * @return SP
	 * @throws KSPException, CSException
	 **/
	public static SP call_ACCOUNT_GET_ACC_BY_INV_OID(String regNoOid) throws KSPException {
		SP invSp = new SP();
		invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_OID);
		invSp.put("INV_OID", regNoOid);
		return ServiceExecuter.execute(invSp);
	}

	/**
	 * Sicil numarası verilen yatırımcıyı döndüren servisi çağırır
	 *
	 * @param regNo Sicil numarası
	 * @return SP
	 * @throws KSPException, CSException
	 **/
	public static SP call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(String regNoOid) throws KSPException {
		SP invSp = new SP();
		invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
		invSp.put("OID", regNoOid);
		invSp.put("INV_STAT", KSPConstants.HEPSI);
		return ServiceExecuter.execute(invSp);
	}

	/**
	 * TC kimlik numarası verilen yatırımcıyı döndüren servisi çağırır
	 *
	 * @param regNo Sicil numarası
	 * @return SP
	 * @throws KSPException, CSException
	 **/
	public static final SP call_ACCOUNT_GET_INVESTOR_BY_MERNIS(String tcKimlikNo) throws KSPException {
		SP mernisSp = new SP();
		mernisSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
		mernisSp.put("MERNIS", tcKimlikNo);
		mernisSp.put("INV_STAT", KSPConstants.HEPSI);
		return ServiceExecuter.execute(mernisSp);
	}

	/**
	 * TC kimlik numarası verilen yatırımcıyı döndüren servisi çağırır
	 *
	 * @param regNo Sicil numarası
	 * @return SP
	 * @throws KSPException, CSException
	 **/
	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC(String mic, String isin, String isinMicOid) throws KSPException {
		SP isinMicSP = new SP();
		if ("".equals(isinMicOid)) {
			isinMicSP.put("MIC", mic);
			isinMicSP.put("ISIN", isin);
		}
		else
			isinMicSP.put("ISIN_MIC_OID", isinMicOid);
		isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		return ServiceExecuter.execute(isinMicSP);
	}

	/**
	 * İşlem yasağı log tablosuna log kaydı atar
	 * 
	 * @param session hibernate session
	 * @param exchangeBan işlem yasağı kaydı
	 * @param msgIdOid gönderilen mesaj referansı
	 * @param updatedField değişen alan adı
	 * @param updatedFieldSeqNo birden fazla alan değiştiği durumlarda sırası
	 * @param oldValue değişen alanın eski değeri
	 * @param newValue değişen alanın yeni değeri
	 * @throws KSPException
	 **/
	public static void insertExchangeBanLog(ExchangeBan exchangeBan, String msgIdOid, ExchBanLogFieldMapping updatedField, BigDecimal updatedFieldSeqNo, String oldValue, String newValue) throws KSPException {
		try {
			ExchangeBanLog exchBanLog = new ExchangeBanLog();
			exchBanLog.setExchangeBan(exchangeBan);
			exchBanLog.setMsgIdOid(msgIdOid);
			exchBanLog.setUpdatedField(updatedField);
			exchBanLog.setUpdatedFieldSeqNo(updatedFieldSeqNo);
			if (!"".equals(oldValue))
				exchBanLog.setOldValue(oldValue);
			if (!"".equals(newValue))
				exchBanLog.setNewValue(newValue);
			
			EntityUtil.saveOrUpdateEntity(exchBanLog);
			HibernateUtil.getSession().flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * İşlem yasağı uygulanan yatırımcının işlem yasağına tabi olan kıymetlerini loglar
	 * 
	 * @param session
	 * @param exchangeBan işlem yasağı kaydı
	 * @param csdAccIdOid yatırımcının hesap objidsi
	 * @param isinMicOid yatırımcının bakiyesindeki kıymet objidsi
	 * @param oldAddDefCodeOid ek tanım dönüşümü yapıldığında eski ek tanımı
	 * @param newAddDefCodeOid ek tanım dönüşümü yapıldığında eski ek tanımı
	 * @param subAccCodeOid yatırımcının bakiyesindeki alt hesap
	 * @param balance yatırımcının bakiye miktarı
	 * @throws KSPException
	 */
	public static void insertExchBanBalanceLog(ExchangeBan exchangeBan, String csdAccIdOid, String isinMicOid, String oldAddDefCodeOid,
			String newAddDefCodeOid, String subAccCodeOid, BigDecimal balance, String opType) throws KSPException {
		try {
			ExchBanBalanceLog exchBanBalLog = new ExchBanBalanceLog();
			exchBanBalLog.setExchangeBan(exchangeBan);
			exchBanBalLog.setAccountOid(csdAccIdOid);
			exchBanBalLog.setIsinMicOid(isinMicOid);
			exchBanBalLog.setOldAddDefCodeOid(oldAddDefCodeOid);
			exchBanBalLog.setNewAddDefCodeOid(newAddDefCodeOid);
			exchBanBalLog.setSubAccountOid(subAccCodeOid);
			exchBanBalLog.setBalance(balance);
			exchBanBalLog.setOpType(opType);
			
			EntityUtil.saveOrUpdateEntity(exchBanBalLog);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * İşlem yasağı referans tabosuna (EXCH_BANNED_SECADDDEFS) kayıt atar
	 * 
	 * @param session hibernate session
	 * @param exchangeBan işlem yasağı kaydı
	 * @param transformedBanRefNo Dönüştürülmüş işlem yasağı referans kaydı
	 * @throws KSPException
	 **/
	public static void insertExchBannedSecadddef(ExchangeBan exchangeBan, String transformedBanRefNo, ExchangeBan relExchangeBan) throws KSPException {
		try {
			ExchBannedSecadddef exchBannedSecaddef = new ExchBannedSecadddef();
			exchBannedSecaddef.setExchangeBan(exchangeBan);
			exchBannedSecaddef.setAddDefRefNo(transformedBanRefNo);
			exchBannedSecaddef.setRelExchangeBan(relExchangeBan);
			
			EntityUtil.saveOrUpdateEntity(exchBannedSecaddef);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void deleteExchBannedSecadddef(ExchangeBan exchangeBan, String transformedBanRefNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<ExchBannedSecadddef> query = session.createQuery("select ebs from ExchBannedSecadddef ebs where ebs.exchangeBan.objid=:exchangeBan and ebs.addDefRefNo=:addDefRefNo ");
			query.setParameter("exchangeBan", exchangeBan.getObjid());
			query.setParameter("addDefRefNo", transformedBanRefNo);
			List<ExchBannedSecadddef> bannedSecadddefsList = query.list();
			ExchBannedSecadddef bannedSecadddef = (ExchBannedSecadddef) bannedSecadddefsList.get(0);
			bannedSecadddef.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(bannedSecadddef);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Değişen alana ait EXCH_BAN_LOG_FIELD_MAPPING kaydını döndürür
	 * 
	 * @param session hibernate session
	 * @param fieldName değişen alan adı
	 * @throws KSPException
	 **/
	public static ExchBanLogFieldMapping getUpdatedField(String fieldName) throws KSPException {
		ExchBanLogFieldMapping logFieldMap = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eblfm from ExchBanLogFieldMapping eblfm " +
					"where eblfm.keyCode = :keyCode ");

			query.setParameter("keyCode", fieldName);

			List list = query.list();

			if (list.size() == 1)
				logFieldMap = (ExchBanLogFieldMapping) list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return logFieldMap;
	}

	/**
	 * TM50 kıymet ek tanım bakiye dönüşümleri servisini çağırır
	 * 
	 * @throws KSPException
	 */
	public static SP call_SECURITIES_MAKE_INSTRUCTION_TM50(String oldAddDefCodeOid, String newAddDefCodeOid, String amount, String mbrOid,
			String accOid, String isinMicOid,
			String msgIdOid, String subAccCodeOid, boolean isEntry) throws KSPException {
		SP instructionSP = new SP();
		instructionSP.put("OLD_ADD_DEF_CODE_OID", oldAddDefCodeOid);
		instructionSP.put("NEW_ADD_DEF_CODE_OID", newAddDefCodeOid);
		instructionSP.put("AMOUNT", amount);
		instructionSP.put("MBR_OID", mbrOid);
		instructionSP.put("ACC_OID", accOid);
		instructionSP.put("ISIN_MIC_OID", isinMicOid);
		instructionSP.put("MESSAGE_OID", msgIdOid);
		instructionSP.put("SUB_ACCOUNT_OID", subAccCodeOid);
		instructionSP.put("MSG_TYPE", YASAK_ISLEMLERI);
		if (isEntry) {
			instructionSP.put("MKK_TM50_OLD_INST_CODE", ISLEM_YASAGI_GIRIS_KIYMET_DONUSUM_CIKIS_TALIMATI);
			instructionSP.put("MKK_TM50_INST_CODE", ISLEM_YASAGI_GIRIS_KIYMET_DONUSUM_GIRIS_TALIMATI);
		}
		else {
			instructionSP.put("MKK_TM50_OLD_INST_CODE", ISLEM_YASAGI_KALDIRMA_KIYMET_DONUSUM_CIKIS_TALIMATI);
			instructionSP.put("MKK_TM50_INST_CODE", ISLEM_YASAGI_KALDIRMA_KIYMET_DONUSUM_GIRIS_TALIMATI);
		}
		instructionSP.put("MKK_TM50_REASON", "İşlem Yasağı");
		instructionSP.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50);
		return ServiceExecuter.execute(instructionSP);
	}

	public static SP call_SECURITIES_MAKE_INSTRUCTION_SATIS_KISITI(String oldAddDefCodeOid, String newAddDefCodeOid, String amount, String mbrOid,
			String accOid, String isinMicOid,
			String msgIdOid, String subAccCodeOid, boolean isEntry, String banTypeCode) throws KSPException {
		SP instructionSP = new SP();
		instructionSP.put("OLD_ADD_DEF_CODE_OID", oldAddDefCodeOid);
		instructionSP.put("NEW_ADD_DEF_CODE_OID", newAddDefCodeOid);
		instructionSP.put("AMOUNT", amount);
		instructionSP.put("MBR_OID", mbrOid);
		instructionSP.put("ACC_OID", accOid);
		instructionSP.put("ISIN_MIC_OID", isinMicOid);
		instructionSP.put("MESSAGE_OID", msgIdOid);
		instructionSP.put("SUB_ACCOUNT_OID", subAccCodeOid);
		instructionSP.put("MSG_TYPE", YASAK_ISLEMLERI);
		if (isEntry) {
			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode)) {
				instructionSP.put("MKK_TM50_OLD_INST_CODE", SATIS_KISITI_GIRIS_KIYMET_DONUSUM_CIKIS_TALIMATI);
				instructionSP.put("MKK_TM50_INST_CODE", SATIS_KISITI_GIRIS_KIYMET_DONUSUM_GIRIS_TALIMATI);
			}
			if (BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode) || BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode)) {
				instructionSP.put("MKK_TM50_OLD_INST_CODE", HALKA_ARZ_DIGER_SATIS_KISITI_GIRIS_KIYMET_DONUSUM_CIKIS_TALIMATI);
				instructionSP.put("MKK_TM50_INST_CODE", HALKA_ARZ_DIGER_SATIS_KISITI_GIRIS_KIYMET_DONUSUM_GIRIS_TALIMATI);
			}
		}
		else {
			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode)) {
				instructionSP.put("MKK_TM50_OLD_INST_CODE", SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_CIKIS_TALIMATI);
				instructionSP.put("MKK_TM50_INST_CODE", SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_GIRIS_TALIMATI);
			}
			if (BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode) || BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode)) {
				instructionSP.put("MKK_TM50_OLD_INST_CODE", HALKA_ARZ_DIGER_SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_CIKIS_TALIMATI);
				instructionSP.put("MKK_TM50_INST_CODE", HALKA_ARZ_DIGER_SATIS_KISITI_KALDIRMA_KIYMET_DONUSUM_GIRIS_TALIMATI);
			}
		}
		instructionSP.put("MKK_TM50_REASON", "İşlem Yasağı");
		instructionSP.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50);
		return ServiceExecuter.execute(instructionSP);
	}

	public static SP call_ACCOUNT_GET_BANNED_INVESTOR_BY_REGNO(String regNo) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		spTemp.put("CRI_REG_NO", regNo);
		spTemp.put("INV_STAT", KSPConstants.INVESTOR_BANNED);
		return ServiceExecuter.execute(spTemp);
	}

	public static SP call_ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS(String mbrClassCode) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
		spTemp.put("MEMBER_CLASS_CODE", mbrClassCode);
		return ServiceExecuter.execute(spTemp);
	}

	public static SP call_ACCOUNT_UPDATE_INVESTOR(String regNo, String invStat) throws KSPException {
		SP spInv = new SP();
		spInv.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_INVESTOR);
		spInv.put("CRI_REG_NO", regNo);
		spInv.put("INV_STAT", invStat);
		return ServiceExecuter.execute(spInv);
	}

	public static SP call_SECURITIES_GET_SEC_NOM_BEARER_STATE_BY_ISIN_MIC_OID(String isinMicOid) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_NOM_BEARER_STATE);
		spTemp.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spTemp);
	}

	public static SP call_COLLATERAL_GET_RTBALANCE_BY_REG_NO(String regNo) throws KSPException {
		SP balRTSp = new SP();
		balRTSp.setServiceName(MksServiceEnum.MKK_INST_RTBALANCE_BY_REG_NO);
		balRTSp.put("REGISTRY_NO", regNo);
		return ServiceExecuter.execute(balRTSp);
	}

	public static SP call_COLLATERAL_GET_PL_LIST_BY_OID(String plListOid) throws KSPException {
		SP spPlList = new SP();
		spPlList.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
		spPlList.put("PL_LIST_OID", plListOid);
		return ServiceExecuter.execute(spPlList);
	}

	public static SP call_ACCOUNT_GET_MEMBER_BY_OID(String mbrOid) throws KSPException {
		SP spMember = new SP();
		spMember.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		spMember.put("OID", mbrOid);
		return ServiceExecuter.execute(spMember);
	}

	public static SP call_ACCOUNT_GET_ACCOUNT_BY_OID(String accOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spAcc.put("OID", accOid);
		return ServiceExecuter.execute(spAcc);
	}

	public static SP call_ACCOUNT_GET_SUBACCOUNT_BY_OID(String subAccOid) throws KSPException {
		SP subAccSp = new SP();
		subAccSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		subAccSp.put("subAccOid", subAccOid);
		return ServiceExecuter.execute(subAccSp);
	}

	/**
	 * Ek tanım kodu, ek tanım objid'si ya da referans numarasından SEC_ADDITIONAL_DEFS tablosundan ek tanım kaydını döner
	 * 
	 * @param addDefCode ek tanım kodu
	 * @param addDefCodeOid ek tanım objid'si
	 * @return
	 * @throws KSPException
	 */
	public static SP call_SECURITIES_GET_ADDITIONAL_DEF(String addDefCode, String addDefCodeOid) throws KSPException {
		SP spAddDef = new SP();
		spAddDef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		if (!"".equals(addDefCode))
			spAddDef.put("ADD_DEF_CODE", addDefCode);
		else
			spAddDef.put("ADD_DEF_OID", addDefCodeOid);

		return ServiceExecuter.execute(spAddDef);
	}

	/**
	 * referans numarası verilen ek tanıma ait DIST_BALANCES kayıtlarını döndürür
	 * 
	 * @param banRefNo ek tanım referansı (AXXY123 ektanımının son 3 karakteri "123")
	 * @return
	 * @throws KSPException
	 */
	public static SP call_DISTRESS_GET_DISTBALANCE_BY_BAN_REFNO(String addDefCodeOid, String isinMicOid, String csdAccIdOid) throws KSPException {
		SP balDistSp = new SP();
		balDistSp.setServiceName(MksServiceEnum.MKK_INST_DISTBALANCE_BY_BAN_REFNO);
		balDistSp.put("ADD_DEF_CODE_OID", addDefCodeOid);
		balDistSp.put("ISIN_MIC_OID", isinMicOid);
		balDistSp.put("FROM_CSD_ACC_ID_OID", csdAccIdOid);
		return ServiceExecuter.execute(balDistSp);
	}

	private static final SP call_SECURITIES_GET_SEC_CLASS_BY_ISIN(String isin) throws KSPException {
		SP spIsin = new SP();
		spIsin.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		spIsin.put("ISIN", isin);
		return ServiceExecuter.execute(spIsin);
	}

	public static SP call_ACCOUNT_GET_SUBACCOUNT_FROM_CODE(String subAccCode) throws KSPException {
		SP spin = new SP();
		spin.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spin.put("subAccCode", subAccCode);
		return ServiceExecuter.execute(spin);
	}

	public static SP call_DISTRESS_GET_DISTBALANCE_BY_REG_NO(String regNo) throws KSPException {
		SP spDistBal = new SP();
		spDistBal.setServiceName(MksServiceEnum.MKK_INST_DISTBALANCE_BY_REG_NO);
		spDistBal.put("REGISTRY_NO", regNo);
		return ServiceExecuter.execute(spDistBal);
	}

	public static SP call_DISTRESS_GET_HC_LIST_BY_OID(String hcListOid) throws KSPException {
		SP hcSp = new SP();
		hcSp.setServiceName(MksServiceEnum.MKK_HC_FIND_HC_LIST_BY_OID);
		hcSp.put("MKK_HC_LIST_OID", hcListOid);
		return ServiceExecuter.execute(hcSp);
	}

	/**
	 * ek tanım objidsi verilen PL_BALANCES kaydını döndürür
	 * 
	 * @param addDefCodeOid ek tanım objidsi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_COLLATERAL_GET_PLBALANCE_BY_ADD_DEF_CODE_OID(String addDefCodeOid, String isinMicOid, String rcvCsdAccIdOid)
			throws KSPException {
		SP plBalSp = new SP();
		plBalSp.setServiceName(MksServiceEnum.MKK_RT_PLBALANCE_BY_ADD_DEF_CODE_OID);
		plBalSp.put("SEC_ADD_DEF_OID", addDefCodeOid);
		plBalSp.put("ISIN_MIC_OID", isinMicOid);
		plBalSp.put("RCV_CSD_ACC_ID_OID", rcvCsdAccIdOid);
		return ServiceExecuter.execute(plBalSp);
	}

	public static SP call_SECURITIES_CREATE_NEW_ADDITIONAL_DEF(String oldAddDefCode, String newAddDefCode, String transformedBanRefNo,
			boolean isBanRelated) throws KSPException {
		SP spOut = new SP();
		SP oldAddDefSp = call_SECURITIES_GET_ADDITIONAL_DEF(newAddDefCode, "");

		if (oldAddDefSp.isEmpty()) {
			SP newAddDefSP = new SP();
			newAddDefSP.put("OLD_ADD_DEF_CODE", oldAddDefCode);
			newAddDefSP.put("NEW_ADD_DEF_CODE", newAddDefCode);
			if (!"".equals(transformedBanRefNo) && (newAddDefCode.charAt(3) == ExchangeBanConstants.ADD_DEF_DIGIT_YASAKLI || newAddDefCode.charAt(1) == ExchangeBanConstants.ADD_DEF_DIGIT_SATIS_KISITI)
					&& isBanRelated)
				newAddDefSP.put("BAN_REF_NO", transformedBanRefNo);

			newAddDefSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF);
			newAddDefSP = ServiceExecuter.execute(newAddDefSP);

			if (newAddDefSP.isEmpty()) {
				throw new KSPException(ErrorConstants.TM411_errorCode, "Yasak koymak için gerekli ek tanım yaratılamadı");
			}

			spOut.put("NEW_ADD_DEF_CODE_OID", newAddDefSP.getAsString("NEW_ADD_DEF_CODE_OID"));
			spOut.put("OLD_ADD_DEF_CODE_OID", newAddDefSP.getAsString("OLD_ADD_DEF_CODE_OID"));
			spOut.put("NEW_ADD_DEF_CODE", newAddDefCode);
		}
		else {
			spOut.put("NEW_ADD_DEF_CODE_OID", oldAddDefSp.getAsString("ADD_DEF_OID"));
			spOut.put("OLD_ADD_DEF_CODE_OID", call_SECURITIES_GET_ADDITIONAL_DEF(oldAddDefCode, "").getAsString("ADD_DEF_OID"));
			spOut.put("NEW_ADD_DEF_CODE", newAddDefCode);
		}

		return spOut;
	}

	public static void call_COLLATERAL_INSERT_NEW_EXIT_ENTRY_WITH_PLOID(String plListOid, String msgIdOid, String sender, String isinMicOid,
			String addDefCodeOid, String amount) throws KSPException {
		// RT Çık Emir Oluşturalım
		call_COLLATERAL_INSERT_NEW_EXIT_ENTRIES_WITH_PLOID(plListOid, msgIdOid, sender, isinMicOid, addDefCodeOid, amount, "Yasak");

	}

	public static void call_COLLATERAL_INSERT_NEW_EXIT_ENTRIES_WITH_PLOID(String plListOid, String msgIdOid, String sender, String isinMicOid,
			String addDefCodeOid, String amount, String reason) throws KSPException {
		// RT Çık Emir Oluşturalım
		SP spExit = new SP();
		spExit.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);
		spExit.put("PL_OID", plListOid);
		spExit.put("MSG_ID_OID", msgIdOid);
		spExit.put("SENDER", sender);
		spExit.put("ISIN_MIC_OID", isinMicOid);
		spExit.put("ADD_DEF_OID", addDefCodeOid);
		spExit.put("AMOUNT", amount);
		spExit.put("REASON", reason);
		ServiceExecuter.execute(spExit);
	}

	public static void call_COLLATERAL_INSERT_NEW_ENTRY(String plListOid, String msgIdOid, String sender, String isinMicOid, String addDefCodeOid,
			String amount) throws KSPException {
		// RT Giriş Emir Oluşturalım
		call_COLLATERAL_INSERT_NEW_ENTRIES(plListOid, msgIdOid, sender, isinMicOid, addDefCodeOid,
				amount, "Yasak");
	}

	public static void call_COLLATERAL_INSERT_NEW_ENTRIES(String plListOid, String msgIdOid, String sender, String isinMicOid, String addDefCodeOid,
			String amount, String reason) throws KSPException {
		// RT Giriş Emir Oluşturalım
		SP spEntry = new SP();
		spEntry.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);
		spEntry.put("PL_LIST_OID", plListOid);
		spEntry.put("MSG_ID_OID", msgIdOid);
		spEntry.put("SENDER", sender);
		spEntry.put("ISIN_MIC_OID", isinMicOid);
		spEntry.put("ADD_DEF_OID", addDefCodeOid);
		spEntry.put("AMOUNT", amount);
		spEntry.put("REASON", reason);
		ServiceExecuter.execute(spEntry);
	}

	public static void call_DISTRESS_EXIT_HC_TRANSACTION(String distListOid, String isinMicOid, String addDefCodeOid, String amount,
			String exitInstOid) throws KSPException {
		// HC Çık Emir Oluşturalım
		SP spDistress = new SP();
		spDistress.setServiceName(MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION);
		spDistress.put("MKK_HC_LIST_OID", distListOid);
		spDistress.put("MKK_HC_AMOUNT", amount);
		spDistress.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
		spDistress.put("MKK_HC_ADD_DEF_CODE_OID", addDefCodeOid);
		spDistress.put("MKK_HC_REASON", "YASAK");
		spDistress.put("MKK_INST_OID", exitInstOid);

		ServiceExecuter.execute(spDistress);
	}

	public static void call_DISTRESS_INSERT_HC_TRANSACTION(String distListOid, String isinMicOid, String oldAddDefCodeOid, String newAddDefCodeOid,
			String amount, String entryInstOid) throws KSPException {
		// HC Giriş Emir Oluşturalım
		SP spDistress = new SP();
		spDistress.setServiceName(MksServiceEnum.MKK_HC_INSERT_HC_TRANSACTION);
		spDistress.put("MKK_HC_LIST_OID", distListOid);
		spDistress.put("MKK_HC_AMOUNT", amount);
		spDistress.put("MKK_HC_ISIN_MIC_OID", isinMicOid);
		spDistress.put("MKK_HC_ADD_DEF_CODE_OID", newAddDefCodeOid);
		spDistress.put("MKK_HC_OLD_ADD_DEF_CODE_OID", oldAddDefCodeOid);
		spDistress.put("MKK_HC_REASON", "YASAK");
		spDistress.put("TYPE", "BALANCE UPDATE ETMEK");
		spDistress.put("MKK_INST_OID", entryInstOid);

		ServiceExecuter.execute(spDistress);
	}

	/**
	 * Gönderilen ek tanım referansına ait bakiye tarihinden sonraki bakiyeleri döndüren servisi çağırır
	 * 
	 * @param banRefNo Ek tanım referansı
	 * @param balTarih bakiye tarihi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_BALANCE_BY_BAN_REF_NO(String banRefNo, String balDate) throws KSPException {
		SP balSp = new SP();
		balSp.setServiceName(MksServiceEnum.MKK_INST_BALANCE_BY_BAN_REF_NO);
		balSp.put("BAN_REF_NO", banRefNo);
		balSp.put("BALANCE_DATE", balDate);
		return ServiceExecuter.execute(balSp);
	}

	public static SP call_ACCOUNT_GET_ACC_BY_INV_REGNO(String regNo, String mbrClassCode) throws KSPException {
		SP spAcc = new SP();
		spAcc.put("CRI_REG_NO", regNo);
		spAcc.put("MBR_CLASS_CODE", mbrClassCode);
		spAcc.put("INV_STAT", INVESTOR_BANNED);
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
		return ServiceExecuter.execute(spAcc);
	}

	public static SP call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(String msgFunc) throws KSPException {
		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		spTemp.put("MSG_FUNC_CODE", msgFunc);
		return ServiceExecuter.execute(spTemp);
	}

	/**
	 * Yatırımcının bakiyelerinin yasaklanabilirliğini döner.
	 * 
	 * <code>false</code> ise ektanımın 4. harfi "Y" <code>true</code> ise ektanımın 4. harfi "Y" değil.
	 * 
	 * @param addDefCode
	 * @return boolean
	 */
	public static boolean isBannable(String addDefCode) {
		return ADD_DEF_DIGIT_YASAKLI != getAddDefDigit(addDefCode, 4);
	}

	/**
	 * Ektanımın istenilen basamağını döner (ek tanımın ilk basamağı için digit=1 olacak)
	 * 
	 * @param addDefCode ek tanım kodu
	 * @param digit ek tanımın istenilen basamağı
	 * @return char
	 */
	public static char getAddDefDigit(String addDefCode, int digit) {
		if (digit <= addDefCode.length() && digit >= 1)
			return addDefCode.charAt(digit - 1);
		else
			return ADD_DEF_DIGIT_NULL;
	}

	/**
	 * Ektanımın istenilen basamağı gönderilen karakterle değiştirilir. Eğer digit -1 gönderilirse yeni karakter ek tanımın sonuna eklenir. Ektanımın basamakları 1 den başlar.
	 * 
	 * @param addDefCode ek tanım kodu
	 * @param digit ek tanımın istenilen basamağı
	 * @param newChar eklenecek yeni karakter
	 * @return String yeni ek tanım kodu
	 */
	public static String setAddDefDigitAt(String addDefCode, int digit, char newChar) {
		String strToAdd = String.valueOf(newChar);
		String strPre = "", strPost = "";
		StringBuilder newAddDefCode = new StringBuilder();

		if (digit == -1) {
			addDefCode += strToAdd;
			newAddDefCode.append(addDefCode);
		}
		else {
			if (digit > 0 && digit <= addDefCode.length()) {
				if (digit >= 2 && digit <= addDefCode.length() - 1) {
					strPre = addDefCode.substring(0, digit - 1);
					strPost = addDefCode.substring(digit, addDefCode.length());
				}
				else if (digit == 1) {
					strPost = addDefCode.substring(digit, addDefCode.length());
					strPre = "";
				}
				else if (digit == addDefCode.length()) {
					strPre = addDefCode.substring(0, digit - 1);
					strPost = "";
				}
				newAddDefCode.append(strPre);
				newAddDefCode.append(strToAdd);
				newAddDefCode.append(strPost);
			}
			else {
				// -----------------------------------------------------------------------------------------------------------------------------
				// Eklenecek digit ektanımın uzunluğundan büyükse (A ektanımın
				// 3. basamağına 'X' ekle gibi) eklenecek digitten önceki
				// digitler
				// 'X' ile doldurulur
				// -----------------------------------------------------------------------------------------------------------------------------
				newAddDefCode.append(addDefCode);
				for (int i = 1; i < digit - addDefCode.length(); i++) {
					newAddDefCode.append(ADD_DEF_DIGIT_KULLANILMAYAN);
				}

				newAddDefCode.append(strToAdd);
			}
		}

		return newAddDefCode.toString();
	}

	/**
	 * Ektanımın istenilen basamağı silinir. Silinen basamaktan sonraki basamaklar bir basamak sola kaydırılır. Ör: AXXY123 4. basamağı silinirse yeni ektanım AXX123 Ektanımın basamakları 1 den
	 * başlar.
	 * 
	 * @param addDefCode ek tanım kodu
	 * @param digit ek tanımın silinecek basamağı
	 * @return String yeni ek tanım kodu
	 */
	public static String removeAddDefDigitAt(String addDefCode, int digit) {
		String strPre = "", strPost = "", newAddDefCode = "";
		if (digit > 0 && digit <= addDefCode.length()) {
			if (digit >= 2 && digit <= addDefCode.length() - 1) {
				strPre = addDefCode.substring(0, digit - 1);
				strPost = addDefCode.substring(digit, addDefCode.length());
			}
			else if (digit == 1) {
				strPost = addDefCode.substring(digit, addDefCode.length());
				strPre = "";
			}
			else if (digit == addDefCode.length()) {
				strPre = addDefCode.substring(0, digit - 1);
				strPost = "";
			}

			newAddDefCode = strPre + strPost;
		}

		return newAddDefCode;
	}

	/**
	 * Ektanımın sonuna gönderilen referans numarasını yerleştirir.
	 * 
	 * @param addDefCode ek tanım kodu
	 * @param refNo eklenecek ek tanım referansı
	 * @return String yeni ek tanım kodu
	 */
	public static String setAddDefRefNo(String addDefCode, String refNo) {
		return addDefCode += refNo;
	}

	/**
	 * Ektanımın 5. karakterinden sonraki referans numarasını döndürür
	 * 
	 * @param addDefCode ek tanım kodu
	 * @return String referans numarası
	 */
	public static String getAddDefRefNo(String addDefCode) {
		StringBuilder refNo = new StringBuilder();

		if (addDefCode.length() >= 5) {
			for (int i = 5; i <= addDefCode.length(); i++) {
				refNo.append(getAddDefDigit(addDefCode, i));
			}
		}

		return refNo.toString();
	}

	/**
	 * gönderilen kıymete ait kıymet sınıfının kıymet sınıfları listesinde olup olmadığını döndürür
	 * 
	 * <code>true</code> gönderilen kıymet sınıfı kıymet sınıfları listesindedir. <code>false</code> gönderilen kıymet sınıfı kıymet sınıfları listesinde değildir.
	 * 
	 * @param secClassCode gönderilen kıymet sınıfı kodu
	 * @param spSecClassList tanımlanmış kıymet sınıfları SP'si
	 * @return boolean gönderilen kıymet sınıfının kıymet sınıfları listesinde olup olmadığı
	 */
	public static boolean isInDefinedSecClasses(String isin, SP spSecClassList) throws KSPException {
		String secClassCode = call_SECURITIES_GET_SEC_CLASS_BY_ISIN(isin).getAsString("SEC_CLASS_CODE");
		boolean exists = false;

		for (int i = 0; i < spSecClassList.getSize("SEC_CLASS_LIST"); i++) {
			if (secClassCode.equals(spSecClassList.getAsString("SEC_CLASS_LIST", i, "SEC_CLASS_CODE"))) {
				exists = true;
				break;
			}
		}

		return exists;
	}

	/**
	 * Genel parametreler (GENERAL_PARAMS) tablosunda tanımlanmış kıymet sınıfı değişkeninin değerine göre ilgili kıymet sınıflarını döner. İlgili parametre "EXCH_BAN_SUM_OF_XXXX_SEC_CLASS_CODES"
	 * şeklinde tanımlanmalıdır. Değişkenin hangi kıymet sınıflarını içermesi isteniyorsa aşağıdaki listeye göre toplamları alınarak çıkan değer atanmalıdır. Kıymet sınıfları;
	 * 
	 * HISSE_SENEDI (HS): 1 BORSA_YATIRIM_FONU (BYF) : 2 YATIRIM_ORTAKLIGI (YO) : 4 FON (Fon) : 8 OZEL_SEKTOR_TAHVILI (OST) : 16 DIBS (DB) : 32 OPSIYONLAR (OP) : 64 HAKLAR (HK) : 128
	 *
	 * şeklindedir. Örneğin değişkenin 3 değeri HISSE_SENEDI + BORSA_YATIRIM_FONU kıymet sınıflarını, 5 için YATIRIM_ORTAKLIGI + HISSE_SENEDI kıymet sınıflarını verir.
	 *
	 * Genel parametre kodu verilmediği durumda (generalParamKey "" gönderilirse) kıymet sınıfları default değere göre belirlenir.
	 *
	 * @param generalParamKey genel parametrelerde tanımlanmış değişken adı
	 * @param defaultValue değişkenin tanımlanmadığı durumlarda default alınacak değer
	 * @return ArrayList kıymet sınıfı listesi
	 * @throws KSPException
	 **/
	public static String[] getDefinedSecClassList(String generalParamKey, String defaultValue) throws KSPException {
		String secClassesParam = CacheUtil.getGeneralParamByKeyCode(generalParamKey, defaultValue).getKeyValue();
		if (StringUtils.isEmpty(secClassesParam))
			return ArrayUtils.EMPTY_STRING_ARRAY;
		return secClassesParam.split(ExchangeBanConstants.IY_SEC_CLASS_CODES_SEPERATOR);
	}

	/**
	 * Returns sec class types in SP
	 * 
	 * @param generalParamKey
	 * @param defaultValue
	 * @return
	 * @throws KSPException
	 */
	public static SP getDefinedSecClassSP(String generalParamKey, String defaultValue) throws KSPException {
		SP spSecClassesSP = new SP();
		String[] bannableList = getDefinedSecClassList(generalParamKey, defaultValue);
		for (int i = 0; i < bannableList.length; i++) {
			spSecClassesSP.put("SEC_CLASS_LIST", i, "SEC_CLASS_CODE", (String) bannableList[i]);
		}
		return spSecClassesSP;
	}

	/**
	 * 
	 * Aktif statüde kendi yasak kaydından başka yasak kaydı olmayan işlem yasakları için maille bildirim yapılacak yasak detaylarını çeker
	 * 
	 * @param session
	 * @param exchBanOid işlem yasağı yapılan mevcut kaydın EXCHANGE_BAN objid'si
	 * @param regNoOid sicil no objidsi
	 * @param tcKimlikNo tckimlik numarası
	 * @param unvan ünvan
	 * @param firstName ad
	 * @param lastName soyad
	 * @return List yasak detay kayıtları
	 * @throws KSPException
	 */
	public static boolean hasActiveExchBan(String exchBanOid, String regNoOid, String tcKimlikNo, String unvan, String firstName, String lastName)
			throws KSPException {
		boolean rturn = true;
		try {
			Session session = HibernateUtil.getSession();
			String sqlStr = "select excBan from ExchangeBan excBan " +
					"where excBan.banOpStat = '" + BAN_EXCHANGE_STATUE_YASAKLI + "' " +
					"and excBan.opStat = '" + OP_STAT_APPROVE + "' " +
					"and excBan.objid  <> :objid ";

			if (!"".equals(regNoOid)) {
				sqlStr += "and excBan.regNoOid = :regNoOid ";
			}
			else if (!"".equals(tcKimlikNo)) {
				sqlStr += "and excBan.mernis = :mernis ";
			}
			else if (!"".equals(unvan)) {
				sqlStr += "and excBan.title = :title ";
			}
			else if (!"".equals(firstName + lastName)) {
				if (!"".equals(firstName))
					sqlStr += "and excBan.firstName = :firstName ";
				if (!"".equals(lastName))
					sqlStr += "and excBan.lastName = :lastName ";
			}

			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("objid", exchBanOid);

			if (!"".equals(regNoOid)) {
				query.setParameter("regNoOid", regNoOid);
			}
			else if (!"".equals(tcKimlikNo)) {
				query.setParameter("mernis", tcKimlikNo);
			}
			else if (!"".equals(unvan)) {
				query.setParameter("title", unvan);
			}
			else if (!"".equals(firstName + lastName)) {
				if (!"".equals(firstName))
					query.setParameter("firstName", firstName);
				if (!"".equals(lastName))
					query.setParameter("lastName", lastName);
			}

			List list = query.list();
			if (list.size() == 0)
				rturn = false;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return rturn;
	}

	/**
	 * 
	 * Aktif statüde kendi yasak kaydından başka yasak kaydı olduğu durumlarda kayıt detaylarını döner
	 * 
	 * @param session
	 * @param exchBanOid işlem yasağı yapılan mevcut kaydın EXCHANGE_BAN objid'si
	 * @param regNoOid sicil no objidsi
	 * @param tcKimlikNo tckimlik numarası
	 * @param unvan ünvan
	 * @param firstName ad
	 * @param lastName soyad
	 * @return List yasak detay kayıtları
	 * @throws KSPException
	 */
	public static SP getActiveExchBan(String exchBanOid, String regNoOid, String tcKimlikNo, String unvan, String firstName, String lastName) throws KSPException {
		SP oBag = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String sqlStr = "select excBan from ExchangeBan excBan " +
					"where excBan.banOpStat = '" + BAN_EXCHANGE_STATUE_YASAKLI + "' " +
					"and excBan.opStat = '" + OP_STAT_APPROVE + "' " +
					"and excBan.objid  <> :objid ";

			if (!"".equals(regNoOid)) {
				sqlStr += "and excBan.regNoOid = :regNoOid ";
			}
			else if (!"".equals(tcKimlikNo)) {
				sqlStr += "and excBan.mernis = :mernis ";
			}
			else if (!"".equals(unvan)) {
				sqlStr += "and excBan.title = :title ";
			}
			else if (!"".equals(firstName + lastName)) {
				if (!"".equals(firstName))
					sqlStr += "and excBan.firstName = :firstName ";
				if (!"".equals(lastName))
					sqlStr += "and excBan.lastName = :lastName ";
			}

			Query<?> query = session.createQuery(sqlStr);
			query.setParameter("objid", exchBanOid);

			if (!"".equals(regNoOid)) {
				query.setParameter("regNoOid", regNoOid);
			}
			else if (!"".equals(tcKimlikNo)) {
				query.setParameter("mernis", tcKimlikNo);
			}
			else if (!"".equals(unvan)) {
				query.setParameter("title", unvan);
			}
			else if (!"".equals(firstName + lastName)) {
				if (!"".equals(firstName))
					query.setParameter("firstName", firstName);
				if (!"".equals(lastName))
					query.setParameter("lastName", lastName);
			}
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				ExchangeBan exchange = (ExchangeBan) list.get(i);
				oBag.put("BAN_TYPES", i, "BAN_TYPE", exchange.getBanType().getBanTypeCode());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return oBag;
	}


	/**
	 * talimat obj idsini bulur
	 * 
	 * @param instCode
	 * @return SP
	 * @throws KSPException
	 */
	public static SP getInstCodeSP(String instCode, String instCodeOid) throws KSPException {
		SP instructionCodeSP = new SP();
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		if (!"".equals(instCode))
			instructionCodeSP.put("MKK_INST_CODE", instCode);
		else
			instructionCodeSP.put("MKK_INST_CODE_OID", instCodeOid);

		return ServiceExecuter.execute(instructionCodeSP);
	}

	public static String getRegNoByExcBan(String banOid) throws KSPException {
		List list = null;
		ExchBannedSecadddef exchBan = null;
		String refNo = "";
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select eb from ExchBannedSecadddef eb " +
					"where eb.exchangeBan.objid= :objid ");

			query.setParameter("objid", banOid);

			list = query.list();
			if (list.size() > 0) {
				exchBan = (ExchBannedSecadddef) list.get(0);
				refNo = exchBan.getAddDefRefNo();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return refNo;

	}

	public static SP getIsinMicSP(String isinMicOid, String mic, String isin) throws KSPException {
		SP spIsinMic = new SP();
		spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		if (StringUtils.isNotEmpty(isinMicOid))
			spIsinMic.put("ISIN_MIC_OID", isinMicOid);
		if (StringUtils.isNotEmpty(isin))
			spIsinMic.put("ISIN", isin);
		if (StringUtils.isNotEmpty(mic))
			spIsinMic.put("MIC", mic);
		return ServiceExecuter.execute(spIsinMic);
	}

	// SERVICE_EXCHANGEBAN_IS_REGISTER_VOB_YES
	@MksService(serviceName = MksServiceEnum.SERVICE_EXCHANGEBAN_IS_REGISTER_VOB_YES)
	public SP isRegisterVobYes(SP spIn) throws KSPException {
		Session session = null;
		try {
			Investor investor = null;
			session = HibernateUtil.getSession();
			String regNo = spIn.getAsString("REG_NO");
			investor = ExchangeBanUtil.getInvestorByRegNo(regNo);
			spIn.put("MSG_FUNCTION_OID",
					ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(ExchangeBanConstants.EXCHANGEBAN_IS_REGISTER_VOB_YES_PURPOSE).getAsString("MSG_FUNC_OID"));

			spIn.put("PURPOSE", ExchangeBanConstants.EXCHANGEBAN_IS_REGISTER_VOB_YES_PURPOSE);
			boolean vob = false;
			Query<?> query = session.createQuery("select ai from AccountIdentity ai  where ai.investor.registryNo = :reg_no and ai.account.vob= :vb  ");
			query.setParameter("reg_no", investor.getRegistryNo());
			query.setParameter("vb", ExchangeBanConstants.VOB_EVET);
			Iterator iterator = query.iterate();
			String partnerPcp = null;
			if (iterator.hasNext()) {
				AccountIdentity accIdentity = (AccountIdentity) iterator.next();
				partnerPcp = accIdentity.getPartnerPct() != null ? accIdentity.getPartnerPct().toString() : null;
				vob = true;
			}

			if (vob) {
				SP notifSP = new SP();
				notifSP.putAll(spIn);
				notifSP.put("VERSION", KSPConstants.VERSION);
				notifSP.put("RN", investor.getRegistryNo());
				notifSP.put("DF", investor.getForeignFlg());
				notifSP.put("PIT", investor.getGercekTuzel());
				notifSP.put("TT", investor.getTaxpayerType());
				notifSP.put("IS", investor.getInvStat());
				notifSP.put("TYPE", KSPConstants.YASAK_ISLEMLERI);
				if (StringUtils.isNotEmpty(partnerPcp))
					notifSP.put("PR", partnerPcp);
				if (StringUtils.isNotEmpty(investor.getFirstName()))
					notifSP.put("N", investor.getFirstName());
				if (StringUtils.isNotEmpty(investor.getLastName()))
					notifSP.put("SN", investor.getLastName());
				if (StringUtils.isNotEmpty(investor.getFirstName()))
					notifSP.put("BD", investor.getBirthDate());
				if (investor.getMernis() != null && investor.getMernis().toString().length() == 11)
					notifSP.put("INo", investor.getMernis());
				if (StringUtils.isNotEmpty(investor.getTaxNo()))
					notifSP.put("TINo", investor.getTaxNo());
				if (StringUtils.isNotEmpty(investor.getBirthPlace()))
					notifSP.put("BP", investor.getBirthPlace());
				if (StringUtils.isNotEmpty(investor.getFatherName()))
					notifSP.put("FNa", investor.getFatherName());
				if (StringUtils.isNotEmpty(investor.getMotherName()))
					notifSP.put("MNa", investor.getMotherName());
				if (StringUtils.isNotEmpty(investor.getVolumeNo()))
					notifSP.put("VNo", investor.getVolumeNo());
				if (StringUtils.isNotEmpty(investor.getFamilyRowNo()))
					notifSP.put("FRNo", investor.getFamilyRowNo());
				if (StringUtils.isNotEmpty(investor.getRowNo()))
					notifSP.put("RNo", investor.getRowNo());
				if (StringUtils.isNotEmpty(investor.getNufKayitMahKoy()))
					notifSP.put("NKMK", investor.getNufKayitMahKoy());
				if (StringUtils.isNotEmpty(investor.getNufKayitIlce()))
					notifSP.put("NKic", investor.getNufKayitIlce());
				if (investor.getNufKayitIl() != 0)
					notifSP.put("NKil", investor.getNufKayitIl() < 10 ? "0" + String.valueOf(investor.getNufKayitIl())
							: String.valueOf(investor.getNufKayitIl()));
				if (StringUtils.isNotEmpty(investor.getGender()))
					notifSP.put("G", investor.getGender());
				if (StringUtils.isNotEmpty(investor.getTitle()))
					notifSP.put("Title", investor.getTitle());
				if (StringUtils.isNotEmpty(investor.getTaxDept()))
					notifSP.put("TD", investor.getTaxDept());
				if (StringUtils.isNotEmpty(investor.getLei()))
					notifSP.put("SBIC", investor.getLei());
				if (investor.getCountry() != null)
					notifSP.put("CCC", investor.getCountry().getCountryCode());
				ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(notifSP, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spIn;
	}

	private static Investor getInvestorByRegNo(String criRegisterNumber) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor as inv where inv.registryNo = :criRegisterNumber and inv.invStat != :invStat");
			query.setParameter("criRegisterNumber", Integer.parseInt(criRegisterNumber));
			query.setParameter("invStat", PASIF);
			List list = query.list();
			if (list.size() > 0) {
				return (Investor) list.get(0);
			}
			else {
				return null;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP isRuExistsAtDateForIsin(String isinMicOid, MKKDateTime transDate) throws KSPException {
		SP ruSP = new SP();
		ruSP.setServiceName(MksServiceEnum.MKK_HK_IS_RU_EXIST_BY_ISIN_MIC_OID_AND_DATE);
		ruSP.put("HK_ISIN_MIC_OID", isinMicOid);
		ruSP.put("HK_TODAY", transDate.toString());
		ruSP.put("OP_STAT", "OK-OL");
		SP ruOutSP = ServiceExecuter.execute(ruSP);
		if (ruOutSP.isEmpty()) {
			throw new KSPException(ErrorConstants.H001_errorCode, "ISIN MIC tanımlı değil.");
		}

		return ruOutSP;
	}

	public static IsinsMic _getDefinedIsinMicByIsinAndMic(String isin, String mic) throws KSPException {
		Session session = null;
		IsinsMic isinMic = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im from IsinsMic im  where im.isin.isin = :isin " +
					"and im.mic.mic = :mic ");
			query.setParameter("isin", isin);
			query.setParameter("mic", mic);
			List list = query.list();
			if (list.size() > 0)
				isinMic = (IsinsMic) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return isinMic;
	}

	@SuppressWarnings("unchecked")
	public static List<String> getRuByInfoOid(String infoOid) throws KSPException {
		try {
			Query<String> query =  HibernateUtil.getSession().createQuery("select distinct ru.opType from RightUsers ru where ru.ruRefOid =:ruRefOid ");
			query.setParameter("ruRefOid", infoOid);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return Collections.emptyList();
	}

	/**
	 * Gönderilen isin ile birlikte aynı ihraççı tarafından ihraç edilmiş, aynı borsa ve takas kodlu ve isin grup kodu "Eski", "Yeni", "Makbuz", "Rüçhan" olan yasaklanabilecek kıymetleri döner.
	 * 
	 * @param spBanSecClasses
	 * @param isinMicOid
	 * @param mic
	 * @param isin
	 * @return
	 * @throws KSPException
	 */
	public static SP getBanRelatedIsins(SP spBanSecClasses, String isinMicOid, String mic, String isin) throws KSPException {
		SP isinSP = new SP();
		List varantList = null;
		isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISINS_IN_SAME_ISIN_GROUP);

		if (StringUtils.isNotEmpty(isinMicOid)) {
			isinSP.put("ISIN_MIC_OID", isinMicOid);
			SP isinMicSP = getIsinMicSP(isinMicOid, "", "");
			mic = isinMicSP.existsKey("MIC") ? isinMicSP.getAsString("MIC") : "";
			isin = isinMicSP.existsKey("ISIN") ? isinMicSP.getAsString("ISIN") : "";
		}

		isinSP.put("MIC", mic);
		isinSP.put("ISIN", isin);

		isinSP.put("ISIN_GROUP_LIST", 0, "ISIN_GROUP_CODE", TAKAS_GRUP_KODU_ESKI);
		isinSP.put("ISIN_GROUP_LIST", 1, "ISIN_GROUP_CODE", TAKAS_GRUP_KODU_YENI);
		isinSP.put("ISIN_GROUP_LIST", 2, "ISIN_GROUP_CODE", TAKAS_GRUP_KODU_MAKBUZ);
		isinSP.put("ISIN_GROUP_LIST", 3, "ISIN_GROUP_CODE", TAKAS_GRUP_KODU_RUCHAN);
		isinSP.putAll(spBanSecClasses);
		SP spBanRelIsins = ServiceExecuter.execute(isinSP);

		if (spBanRelIsins.getSize("ISIN_LIST") > 0)
			spBanRelIsins.put("ISIN_LIST", spBanRelIsins.getSize("ISIN_LIST"), "ISIN", isin);
		else
			spBanRelIsins.put("ISIN_LIST", 0, "ISIN", isin);

		varantList = ExchangeBanUtil.getBanRelatedVarantIsins(isin);
		for (int i = 0; i < varantList.size(); i++) {
			spBanRelIsins.put("ISIN_LIST", spBanRelIsins.getSize("ISIN_LIST"), "ISIN", varantList.get(i).toString());
		}

		return spBanRelIsins;
	}

	private static List getBanRelatedVarantIsins(String isin) throws KSPException {
		Session session = null;
		List isinList = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select distinct i.isin from VarantDesc vd,VarantKiymetItfaDetay vkid,Isin i " +
					"where vd.isin.isin =:isin and vkid.varantDescOid = vd.objid and vkid.redemptionIsinOid = i.objid ");
			query.setParameter("isin", isin);
			isinList = query.list();
			Query qVarant = session.createQuery("select vd.isin.isin from VarantDesc vd,VarantKiymetItfaDetay vkid ,Isin i" +
					" where vkid.redemptionIsinOid = i.objid and i.isin =:isin  and vkid.varantDescOid = vd.objid ");
			qVarant.setParameter("isin", isin);
			if (qVarant.list().size() > 0) {
				String varantIsin = qVarant.list().get(0).toString();
				isinList.add(varantIsin);
			}

			return isinList;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return isinList;
	}

	/**
	 * Suça konu kıymetler için log kaydı döner
	 * 
	 * @param spBanRelIsins
	 * @return
	 * @throws KSPException
	 */
	public static String getBanRelatedIsinsLog(SP spBanRelIsins) throws KSPException {
		StringBuilder banRelIsinsLog = new StringBuilder();
		for (int i = 0; i < spBanRelIsins.getSize("ISIN_LIST"); i++) {
			if (i < spBanRelIsins.getSize("ISIN_LIST") - 1)
				banRelIsinsLog.append(spBanRelIsins.getAsString("ISIN_LIST", i, "ISIN") + "/");
			else
				banRelIsinsLog.append(spBanRelIsins.getAsString("ISIN_LIST", i, "ISIN"));
		}

		return banRelIsinsLog.toString();
	}

	/**
	 * AD, SOYAD ve ÜNVAN bilgilerini birleştirmek için kullanılır
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	private static String getFNameLNameTitle(String fName, String lName, String title) throws KSPException {
		String fNameLnameTitle = StringUtils.isNotEmpty(fName) ? fName : "";
		if (StringUtils.isNotEmpty(lName))
			fNameLnameTitle += " " + lName;

		if (StringUtils.isNotEmpty(title))
			fNameLnameTitle += " " + title;

		return fNameLnameTitle;
	}

	public static List getMemberByRegNo(String regNoOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select distinct aim from AccsInMbr aim ,AccountIdentity ai " +
					"where ai.investor.objid = :regNoOid and aim.account.objid = ai.account.objid  ");
			query.setParameter("regNoOid", regNoOid);
			List listMbr = query.list();
			return listMbr;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static ExchangeBan getExchBanFromSecAddDefByAddDef(String addDefNo) throws KSPException {
		Session session = null;
		ExchangeBan banned;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sed.exchangeBan from ExchBannedSecadddef sed  " +
					"where sed.addDefRefNo=:addDefRefNo  ");
			query.setParameter("addDefRefNo", addDefNo);
			List list = query.list();
			if (list.size() > 0) {
				banned = (ExchangeBan) list.get(0);
				return banned;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static SP getPlBalanceByPlOid(String plOid) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select im.isin.isin,pl.memberBySdrMbrIdOid,pl.memberByRcvMbrIdOid,im.isin.isinDesc from PlBalance plb ,PlList pl,IsinsMic im where plb.plOid = :plOid and plb.isinsMicOid = im.objid and pl.objid = plb.plOid ");
			query.setParameter("plOid", plOid);
			Iterator<?> it = query.iterate();
			String isin = "";
			String senderMember = "";
			String rcvMember = "";
			if (it.hasNext()) {
				Object[] obj = (Object[]) it.next();
				isin = obj[0].toString();
				senderMember = obj[1].toString();
				rcvMember = obj[2].toString();
				spOut.put("ISIN_RHNA", isin);
				spOut.put("ISIN_DESC", obj[3].toString());
				Member m = session.get(Member.class, senderMember);
				spOut.put("SENDER_MEMBER_RHNA", m.getMbrId());
				spOut.put("SENDER_TITLE_RHNA", m.getTitle());
				m = session.get(Member.class, rcvMember);
				spOut.put("MEMBER_TITLE", m.getTitle());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_PROHIBITED_INVESTORS_RP260)
	public static SP prohibitedInvestors(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			Session session = HibernateUtil.getSession();
			StringBuilder stringQuery = new StringBuilder();
			stringQuery.append("  SELECT DISTINCT INV.REGISTRY_NO AS REGISTRY_NUMBER, ");
			stringQuery.append("    CASE WHEN EB.MERNIS IS NULL THEN NULL ");
			stringQuery.append("         WHEN LENGTH(EB.MERNIS) > 10 THEN (SUBSTR(EB.MERNIS, 1, 2) || '*******' || SUBSTR(EB.MERNIS, LENGTH(EB.MERNIS) - 1, LENGTH(EB.MERNIS))) ");
			stringQuery.append("    END AS IDENTITY_NUMBER, ");
			stringQuery.append(" 	CASE ");
			stringQuery.append("       WHEN  INV.GERCEK_TUZEL IN ('R') THEN '' ");
			stringQuery.append("       ELSE EB.TAX_NO  ");
			stringQuery.append("    END  TAX_IDENTITY_NUMBER, ");
			stringQuery.append("    ISIN.ISIN AS BAN_ISIN, ");
			stringQuery.append("    TO_CHAR (EB.BAN_START_DATE , 'DD/MM/YYYY') AS BAN_START_DATE, ");
			stringQuery.append("    TO_CHAR (EB.BAN_END_DATE , 'DD/MM/YYYY') AS BAN_END_DATE, ");
			stringQuery.append("    (EB.FIRST_NAME || ' ' || EB.LAST_NAME ) AS FIRST_LAST_NAME , ");
			stringQuery.append("    EB.TITLE AS TITLE, ");
			stringQuery.append("    EBS.ADD_DEF_REF_NO AS REFERENCE ");
			stringQuery.append("  FROM INVESTORS INV, ");
			stringQuery.append("       EXCHANGE_BANS EB, ");
			stringQuery.append("       EXCH_BANNED_SECADDDEFS EBS, ");
			stringQuery.append("       ISINS ISIN, ");
			stringQuery.append("       ISINS_MICS ISINS_MIC, ");
			stringQuery.append("       MICS MIC, ");
			stringQuery.append("       EXCHANGE_BAN_TYPES EB_TYPE ");
			stringQuery.append("  WHERE EB.ISIN_MIC_OID = ISINS_MIC.OBJID(+) ");
			stringQuery.append("    AND ISINS_MIC.ISIN_OID = ISIN.OBJID(+) ");
			stringQuery.append("    AND ISINS_MIC.MIC_OID = MIC.OBJID(+) ");
			stringQuery.append("    AND EB_TYPE.OBJID = EB.BAN_TYPE_OID ");
			stringQuery.append("    AND EB.OBJID = EBS.RELATED_EXCH_BAN_OID ");
			stringQuery.append("    AND EB.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND EBS.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND EB_TYPE.RECORD_STATUS = 'A' ");
			stringQuery.append("    AND ISIN.RECORD_STATUS(+) = 'A' ");
			stringQuery.append("    AND ISINS_MIC.RECORD_STATUS(+) = 'A' ");
			stringQuery.append("    AND MIC.RECORD_STATUS(+) = 'A' ");
			stringQuery.append("    AND EB.BAN_TYPE_OID NOT IN ('6', '7') ");
			stringQuery.append("    AND EB.OP_STAT = 'ON' ");
			stringQuery.append("    AND EB.BAN_OP_STAT = 'Y' ");
			stringQuery.append("    AND EB.REGISTRY_NO_OID = INV.OBJID(+) ");
			stringQuery.append("    AND INV.RECORD_STATUS(+) = 'A' ");
			stringQuery.append("    AND EB.BAN_TYPE_OID IN('1', '2', '3', '8') ");
			Query<Object[]> query = session.createSQLQuery(stringQuery.toString());		
			List<Object[]> list = query.list();
			if(!list.isEmpty()) {
				for(int i=0; i < list.size();i++) {
					Object[] row = list.get(i);
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_REGISTRY_NUMBER, Tools.defaultEmptyIfNull(row[0]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_IDENTITY_NUMBER, Tools.defaultEmptyIfNull(row[1]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_TAX_IDENTITY_NUMBER, Tools.defaultEmptyIfNull(row[2]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_BAN_ISIN, Tools.defaultEmptyIfNull(row[3]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_BAN_START_DATE, Tools.defaultEmptyIfNull(row[4]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_BAN_END_DATE, Tools.defaultEmptyIfNull(row[5]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_FIRST_LAST_NAME, Tools.defaultEmptyIfNull(row[6]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_TITLE, Tools.defaultEmptyIfNull(row[7]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_REFERENCE, Tools.defaultEmptyIfNull(row[8]));
					}
				} 
				else {
					throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt bulunamadı.");
				} 
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	
	
	
	

}