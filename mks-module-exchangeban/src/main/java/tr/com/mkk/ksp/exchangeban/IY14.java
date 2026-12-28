package tr.com.mkk.ksp.exchangeban;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;

@Component(name = MksComponent.ExchangeBan)
public class IY14 implements KSPConstants, ExchangeBanConstants {

	/**
	 * Creates an ExchangeBanUpdate record for a ExchangeBan record which has a
	 * status of <b>KR</b>. SERVICE_NAME : EXCHANGEBAN_REMOVE_EXCHANGE_BAN_ENTRY
	 * 
	 * @author otortop
	 * @param spIn
	 * @throws KSPException
	 **/
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_ENTRY)
	public SP createExchBanRemoveEntry(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();

			SP spSecClassBYF = ExchangeBanUtil.getDefinedSecClassSP("", "BYF"); // BYF
																				// kıymet
																				// sınıfı
																				// çekilir.
																				// Bu
																				// kıymet
																				// sınıfı
																				// genel
																				// parametrelerde
																				// tanımlı
																				// değildir.
			SP spSecClassVarant = ExchangeBanUtil.getDefinedSecClassSP("", KSPConstants.SECURITY_CLASS_CODE_VARANT);
			String userCode = spIn.getAsString(MESSAGE_SENDER_USER);
			String msgType = spIn.getAsString(MESSAGE_TYPE_CODE);
			String msgPurpose = spIn.getAsString(MESSAGE_PURPOSE);
			String mbrId = spIn.getAsString(MESSAGE_SENDER_MEMBER_CODE);
			ExchangeBanUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, msgType, msgPurpose, mbrId);// calling
																										// privilage
																										// service

			String cmbBanAbolNo = spIn.existsKey(CMB_BAN_ABOL_NO) ? spIn.getAsString(CMB_BAN_ABOL_NO) : ""; // Spk
																											// yasak
																											// kaldırma
																											// Karar
																											// No
			String cmbBanRemoveTypeCode = spIn.getAsString(BAN_REMOVE_TYPE_CODE); // Spk
																					// Karar
																					// No
			String courtAdjNo = spIn.getAsString(COURT_ADJ_NO); // Mahkeme karar
																// No
			String courtName = spIn.getAsString(COURT_NAME); // Mahkeme ismi
			String banBalanceTransTypeCode = spIn.getAsString(BAN_BAL_TRANS_OP_TYPE_CODE); // Yasak
																							// kaldırma
																							// bakiye
																							// işlem
																							// tipi
																							// oid
			String banRemoveExp = spIn.getAsString(BAN_REMOVE_EXPLANATION); // Yasak
																			// kaldırma
																			// bakiye
																			// işlem
																			// tipi
																			// oid
			String banNoOid = spIn.existsKey(BAN_NO_OID) ? spIn.getAsString(BAN_NO_OID) : ""; // ExchangeBan
																								// Entry
																								// Oid
			String entryMsgIdOid = spIn.existsKey(MESSAGE_MESSAGE_OID) ? spIn.getAsString(MESSAGE_MESSAGE_OID) : "";// Entry
																													// Msg
																													// Oid

			Query<?> query = session.createQuery("select e from ExchangeBan e where e.objid=:objid");
			query.setParameter("objid", banNoOid);

			ExchangeBan exchBan = (ExchangeBan) query.list().get(0);
			// ------------------------------------------------------------------------------
			// Suça konu kıymet tipi "BYF" iken yasaklı ek tanım halka kapalı
			// yapılamaz.
			// ------------------------------------------------------------------------------
			if (null != exchBan.getIsinMicOid()) {
				if (ExchangeBanUtil.isInDefinedSecClasses(
						ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBan.getIsinMicOid()).getAsString(ISIN), spSecClassBYF)
						&& BAL_TRANS_TYPE_CODE_HALKA_KAPALI_YAP.equals(banBalanceTransTypeCode))
					throw new KSPException(ErrorConstants.IY012_errorCode,
							"Suça konu kıymet tipi 'BYF' iken yasaklı ek tanım halka kapalı yapılamaz.");
			}
			SP secClass = new SP();
			if (StringUtils.equals(BAL_TRANS_TYPE_CODE_HALKA_KAPALI_YAP, banBalanceTransTypeCode)) {
				if (StringUtils.isNotEmpty(exchBan.getRegNoOid())) {
					SP spBalance = ExchangeBanUtil.call_INSTRUCTION_GET_BALANCE_BY_REG_NO(exchBan.getRegNoOid(), secClass);
					for (int j = 0; j < spBalance.getSize(BALANCE); j++) {
						if (ExchangeBanUtil.isInDefinedSecClasses(spBalance.getAsString(BALANCE, j, ISIN), spSecClassBYF)
								|| ExchangeBanUtil.isInDefinedSecClasses(spBalance.getAsString(BALANCE, j, ISIN), spSecClassVarant)) {
							throw new KSPException(ErrorConstants.IY013_errorCode,
									"Yatırımcı hesabında yasaklı Varant veya Borsa Yatırım Fonu bulunmaktadır. Varantlar ve Borsa Yatırım Fonları sadece Açık ek tanıma dönüştürülebilir.");
						}
					}
				}
			}

			ExchangeBanUpdate exchBanUpd = new ExchangeBanUpdate();

			exchBanUpd.setBanNoOid(banNoOid);
			exchBanUpd.setBanEndDate(exchBan.getBanEndDate());
			exchBanUpd.setBanStartDate(exchBan.getBanStartDate());
			exchBanUpd.setBanType(exchBan.getBanType());
			exchBanUpd.setBirthDate(exchBan.getBirthDate());
			exchBanUpd.setCmbBanAdjNo(exchBan.getCmbBanAdjNo());
			exchBanUpd.setCourtAdjNo(exchBan.getCourtAdjNo());
			exchBanUpd.setCourtName(exchBan.getCourtName());
			exchBanUpd.setFatherName(exchBan.getFatherName());
			exchBanUpd.setFirstName(exchBan.getFirstName());
			exchBanUpd.setIsinMicOid(exchBan.getIsinMicOid());
			exchBanUpd.setLastName(exchBan.getLastName());
			exchBanUpd.setMernis(exchBan.getMernis());
			exchBanUpd.setMotherName(exchBan.getMotherName());
			exchBanUpd.setTitle(exchBan.getTitle());
			exchBanUpd.setBanType(exchBan.getBanType());
			exchBanUpd.setBanCancelTransType(ExchangeBanUtil.getExchBanBalanceTransType(banBalanceTransTypeCode));
			exchBanUpd.setBanCancelType(ExchangeBanUtil.getExchBanCancelType(cmbBanRemoveTypeCode));
			exchBanUpd.setCourtAdjNo(courtAdjNo);
			exchBanUpd.setCourtName(courtName);
			exchBanUpd.setCmbBanAbolNo(cmbBanAbolNo);
			exchBanUpd.setBanCancelDescription(banRemoveExp);
			exchBanUpd.setRegNoOid(exchBan.getRegNoOid());
			exchBanUpd.setOpStat(KSPConstants.BAN_OP_STAT_KALDIRMA_GIRIS);
			exchBanUpd.setBanOpStat(BAN_EXCHANGE_STATUE_YASAKSIZ);
			exchBanUpd.setEntryMsgIdOid(entryMsgIdOid);

			session.save(exchBanUpd);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}