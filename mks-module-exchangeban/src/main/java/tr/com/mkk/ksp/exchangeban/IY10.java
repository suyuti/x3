/*
 * Created on Dec 30, 2003
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;

/**
 * @author mdemir
 * 
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.ExchangeBan)
public class IY10 implements ExchangeBanConstants {

	/**
	 * İşlem yasağı giriş işlemleri yapılır SERVICE_NAME :
	 * EXCHANGEBAN_NEW_EXCHANGE_BAN_ENTRY
	 * 
	 * @param spIn
	 * @throws KSPException
	 **/
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_ENTRY)
	public SP newExchangeBanEntry(SP spIn) throws KSPException {
		boolean isFromCsv = false;
		String msgIdOid = null;
		try {
			isFromCsv = spIn.existsKey(FROM_CSV);

			Session session = HibernateUtil.getSession();

			String userCode = spIn.getAsString(MESSAGE_SENDER_USER);
			String msgType = spIn.getAsString(MESSAGE_TYPE_CODE);
			String msgPurpose = spIn.getAsString(MESSAGE_PURPOSE);
			String mbrId = spIn.getAsString(MESSAGE_SENDER_MEMBER_CODE);

			ExchangeBanUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, msgType, msgPurpose, mbrId);

			String regNo = spIn.existsKey(REGISTRY_NO) ? spIn.getAsString(REGISTRY_NO) : ""; // Sicil
																								// No
			String cmbBanAdjNo = spIn.getAsString(PARAM_KEY_CMB_BAN_ADJ_NO); // Spk Karar
																	// No
			String banTypeCode = spIn.getAsString(PARAM_KEY_BAN_TYPE_CODE); // Yasak Tipi
			String mic = spIn.existsKey(MIC) ? spIn.getAsString(MIC) : ""; // MIC
			String isin = spIn.existsKey(ISIN) ? spIn.getAsString(ISIN) : ""; // ISIN
			String banStartDateStr = spIn.getAsString(PARAM_KEY_BAN_START_DATE); // Yasak
																		// Başlangıç
																		// Tarihi
			String banEndDateStr = spIn.existsKey(PARAM_KEY_BAN_END_DATE) ? spIn.getAsString(PARAM_KEY_BAN_END_DATE) : ""; // Yasak
																										// Bitiş
																										// Tarihi
			String name = spIn.existsKey(FIRST_NAME) ? spIn.getAsString(FIRST_NAME) : ""; // Ad
			String surname = spIn.existsKey(LAST_NAME) ? spIn.getAsString(LAST_NAME) : ""; // Soyad
			String title = spIn.existsKey(TITLE) ? spIn.getAsString(TITLE) : ""; // Ünvan
			String fName = spIn.existsKey(FATHER_NAME) ? spIn.getAsString(FATHER_NAME) : ""; // Baba
																								// Adı
			String mName = spIn.existsKey(MOTHER_NAME) ? spIn.getAsString(MOTHER_NAME) : ""; // Anne
																								// Adı
			String mernis = spIn.existsKey(MERNIS) ? spIn.getAsString(MERNIS) : ""; // TC
																					// Kimlik
																					// No
			String birthDateStr = spIn.existsKey(BIRTH_DATE) ? spIn.getAsString(BIRTH_DATE) : ""; // Doğum
																									// Tarihi
			String banDesc = spIn.existsKey(BAN_DESC) ? spIn.getAsString(BAN_DESC) : ""; // Yasak
																							// açıklama
			String vknTuzel = spIn.existsKey("VKN_TUZEL") ? spIn.getAsString("VKN_TUZEL") : ""; // Tüzel
																								// VKN
			String vknGercek = spIn.existsKey("VKN_GERCEK") ? spIn.getAsString("VKN_GERCEK") : ""; // Gercek
																									// VKN

			SP spControl = ExchangeBanUtil.controlExchangeBan(regNo, mernis, title, cmbBanAdjNo, mic, isin, banStartDateStr, banEndDateStr, isFromCsv);

			// gelen bilgiler exchangeban tablosuna kaydediliyor
			ExchangeBan exchBan = new ExchangeBan();

			if (StringUtils.isNotBlank(regNo) && isFromCsv) {
				exchBan.setRegNoOid(spIn.getAsString(KSPParameterConstants.PARAM_KEY_INV_OID));
			}else if(!"".equals(regNo)){
				exchBan.setRegNoOid(spControl.getAsString("REGISTRY_NO_OID"));				
			}
			if (!"".equals(name))
				exchBan.setFirstName(name);
			if (!"".equals(surname))
				exchBan.setLastName(surname);
			if (!"".equals(fName))
				exchBan.setFatherName(fName);
			if (!"".equals(mName))
				exchBan.setMotherName(mName);
			if (!"".equals(title))
				exchBan.setTitle(title);
			if (!"".equals(birthDateStr))
				exchBan.setBirthDate(birthDateStr);
			if (StringUtils.isNotBlank(mernis) && isFromCsv) {
				if (StringUtils.equals(mernis, "0")) { // VT den boş olan kayıtlar 0 dönüyor.
					exchBan.setMernis("");
				}
				else {
					exchBan.setMernis(mernis);
				}
			}
			else if (StringUtils.isNotBlank(mernis)) {
				exchBan.setMernis(mernis);
			}
			exchBan.setCmbBanAdjNo(cmbBanAdjNo);
			if (!"".equals(mic) && !"".equals(isin))
				exchBan.setIsinMicOid(spControl.getAsString("ISIN_MIC_OID"));
			exchBan.setBanStartDate(banStartDateStr);
			if (!"".equals(banEndDateStr))
				exchBan.setBanEndDate(banEndDateStr);
			exchBan.setBanType(ExchangeBanUtil.getExchBanType(banTypeCode));
			if (!"".equals(banDesc))
				exchBan.setBanDesc(banDesc);

			if (!"".equals(vknTuzel)) {
				exchBan.setTaxNo(vknTuzel);
			}
			else if (!"".equals(vknGercek)) {
				exchBan.setTaxNo(vknGercek);
			}else if(isFromCsv && spIn.existsKey(KSPParameterConstants.PARAM_KEY_ONLY_SEND_VKN_NO)) {
				exchBan.setTaxNo(spIn.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_TAX_NO));
			}

			exchBan.setOpStat(KSPConstants.BAN_OP_STAT_YASAK_GIRIS);
			exchBan.setBanOpStat(BAN_EXCHANGE_STATUE_YASAKLI);
			exchBan.setOpDate(new MKKDateTime(true).toDateString());

			session.save(exchBan);

			// Loglama işlemleri yapılır
			ExchBanLogFieldMapping updatedField = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + OP_STAT);
			int fSeqNo = 0;

			ExchangeBanUtil.insertExchangeBanLog(exchBan, spIn.getAsStringNotFound(MESSAGE_MESSAGE_OID), updatedField, new BigDecimal(fSeqNo), "", KSPConstants.BAN_OP_STAT_YASAK_GIRIS);

			if (isFromCsv) {
				MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsStringNotFound(MESSAGE_MESSAGE_OID), spIn.getAsString(ORDER_ID), spIn.getAsString(CSV_ROW), null);
			}

			session.flush();
		}
		catch (Exception e) {
			if (isFromCsv) {
				MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsStringNotFound(MESSAGE_MESSAGE_OID), spIn.getAsString(ORDER_ID), spIn.getAsString(CSV_ROW), e);
			}
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}