/*
 * Created on Dec 30, 2003
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author otortop
 */
@Component(name = MksComponent.ExchangeBan)
public class IY12 implements ExchangeBanConstants {

	/**
	 * Creates an ExchangeBanUpdate record for a ExchangeBan record which has a status of <b>GR</b>. SERVICE_NAME : EXCHANGEBAN_UPDATE_EXCHANGE_BAN_ENTRY
	 * 
	 * @author otortop
	 * @param spIn
	 * @throws KSPException
	 **/
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_UPDATE_EXCHANGE_BAN_ENTRY)
	public SP updateExchangeBanEntry(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String userCode = spIn.getAsString(MESSAGE_SENDER_USER);
			String msgType = spIn.getAsString(MESSAGE_TYPE_CODE);
			String msgPurpose = spIn.getAsString(MESSAGE_PURPOSE);
			String mbrId = spIn.getAsString(MESSAGE_SENDER_MEMBER_CODE);

			ExchangeBanUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, msgType, msgPurpose, mbrId);

			String registryNo = spIn.existsKey(REGISTRY_NO) ? spIn.getAsString(REGISTRY_NO) : ""; // Sicil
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
			String fatherName = spIn.existsKey(FATHER_NAME) ? spIn.getAsString(FATHER_NAME) : ""; // Baba
																									// Adı
			String motherName = spIn.existsKey(MOTHER_NAME) ? spIn.getAsString(MOTHER_NAME) : ""; // Anne
																									// Adı
			String mernis = spIn.existsKey(MERNIS) ? spIn.getAsString(MERNIS) : ""; // TC
																					// Kimlik
																					// No
			String birthDateStr = spIn.existsKey(BIRTH_DATE) ? spIn.getAsString(BIRTH_DATE) : ""; // Doğum
																									// Tarihi
			String banNoOid = spIn.existsKey(BAN_NO_OID) ? spIn.getAsString(BAN_NO_OID) : ""; // ExchangeBan
																								// Entry
																								// Oid
			String entryMsgIdOid = spIn.existsKey(MESSAGE_MESSAGE_OID) ? spIn.getAsString(MESSAGE_MESSAGE_OID) : "";

			SP spControl = ExchangeBanUtil.controlExchangeBan(registryNo, mernis, title, cmbBanAdjNo, mic, isin, banStartDateStr, banEndDateStr, false);

			ExchangeBanUpdate exchBan = new ExchangeBanUpdate();

			if (!"".equals(registryNo))
				exchBan.setRegNoOid(spControl.getAsString("REGISTRY_NO_OID"));
			if (!"".equals(name))
				exchBan.setFirstName(name);
			if (!"".equals(surname))
				exchBan.setLastName(surname);
			if (!"".equals(fatherName))
				exchBan.setFatherName(fatherName);
			if (!"".equals(motherName))
				exchBan.setMotherName(motherName);
			if (!"".equals(title))
				exchBan.setTitle(title);
			if (!"".equals(birthDateStr))
				exchBan.setBirthDate(birthDateStr);
			if (!"".equals(mernis))
				exchBan.setMernis(mernis);
			exchBan.setCmbBanAdjNo(cmbBanAdjNo);
			if (!"".equals(mic) && !"".equals(isin))
				exchBan.setIsinMicOid(spControl.getAsString("ISIN_MIC_OID"));
			exchBan.setBanStartDate(banStartDateStr);
			if (!"".equals(banEndDateStr))
				exchBan.setBanEndDate(banEndDateStr);
			if (null != banNoOid && !"".equals(banNoOid))
				exchBan.setBanNoOid(banNoOid);

			exchBan.setBanType(ExchangeBanUtil.getExchBanType(banTypeCode));

			exchBan.setOpStat(KSPConstants.BAN_OP_STAT_YASAK_GIRIS);
			exchBan.setBanOpStat(BAN_EXCHANGE_STATUE_YASAKLI);

			exchBan.setEntryMsgIdOid(entryMsgIdOid);

			session.save(exchBan);
			session.flush();

			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode)
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(banTypeCode) || BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(banTypeCode)) {

				SP spExecute = new SP();
				IsinsMic isinMic = null;
				if (null != exchBan.getIsinMicOid()) {
					isinMic = session.get(IsinsMic.class, exchBan.getIsinMicOid());
				}
				Query<?> query = session
						.createQuery("select distinct mbr " +
								"from AccountIdentity ai,Balance bal,Member mbr " +
								"where ai.investor.registryNo = :registryNo  and bal.accountOid = ai.account.objid and bal.isLast='E'  and mbr.objid = bal.mbrIdOid and bal.balance>0 ");
				query.setParameter("registryNo", Integer.parseInt(registryNo));
				List list = query.list();
				for (int j = 0; j < list.size(); j++) {
					Member member = (Member) list.get(j);

					spExecute.put("REG_NO", registryNo);
					spExecute.put("BAN_TYPE_CODE", banTypeCode);
					spExecute.put("BAN_REF_NO", registryNo);
					spExecute.put("EXCH_BAN_OID", banNoOid);
					spExecute.put("MESSAGE_OID", entryMsgIdOid);
					spExecute.put("VL_END_DATE", banEndDateStr);
					spExecute.put("ISIN", isin);
					spExecute.put("ISIN_DESC", isinMic != null ? isinMic.getIsin().getIsinDesc() : "");
					spExecute.put("MEMBER_TITLE", member.getTitle());
					spExecute.put("SPK_KARAR_NO", cmbBanAdjNo);
					spExecute.put("MBR_ID", member.getMbrId());

					spExecute.put("MSG_FUNCTION_OID", ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(ExchangeBanConstants.PURPOSE_SALE_BAN_UPDATE).getAsString("MSG_FUNC_OID"));
					ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spExecute, "", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

}