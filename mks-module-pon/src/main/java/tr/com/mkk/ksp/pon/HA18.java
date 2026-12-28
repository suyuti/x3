package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.orm.PublicOfferUnknownTransfer;

/**
 * Kaydi Bilinmeyen Ortak Hesabına Aktarım İşlemlerinin gerçekleştirildiği
 * sınıf.
 * 
 * @author vdogan
 * @ex-author cparlak
 * @ex-author toner
 * @ex-author ergül
 * 
 */
@Component(name = MksComponent.Pon)
public class HA18 {
	/**
	 * Bilinmeyen Hesabına Aktarım GİRİŞ işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.NEW_UNKNOWN_PON_TRANSFER)
	public SP processOrder_NEW_UNKNOWN_PON(SP orderSP) throws KSPException {
		Session session = null;

		try {
			String userType = PonUtil.getUserTypeByUserCode(orderSP.getAsString("SENDER"));

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			if (userType.equals(KSPConstants.MKK_KULLANICISI))
				privilage.put("MBR_ID", KSPConstants.MKK_CODE);
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP isinSP = new SP();
			SP isinMicSP = new SP();
			SP isinMicGroupCodeSP = new SP();
			SP isinMicSPout;

			isinMicSP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			isinMicSP.put("MIC", orderSP.getAsString(PonConstants.PON_MIC));
			isinMicSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			isinMicSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			isinMicSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			isinMicSPout = ServiceExecuter.execute(isinMicSP);
			isinMicSP.putAll(isinMicSPout);

			isinMicGroupCodeSP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			isinMicGroupCodeSP.put("MIC", orderSP.getAsString(PonConstants.PON_MIC));
			isinMicGroupCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicGroupCodeSP = ServiceExecuter.execute(isinMicGroupCodeSP);

			String isinMicGroupCode = isinMicGroupCodeSP.getAsString("GROUP_CODE");

			if (KSPConstants.ISLEM_YAPAMAZ.equals(orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE))) {
				throw new KSPException(ErrorConstants.TM707_errorCode, "X ektanımlı bakiye aktarılamaz.");
			}
			SP addDefCodeSP = new SP();
			SP addDefCodeSPout;

			if (isinMicGroupCode.equals(KSPConstants.TAKAS_GRUP_KODU_FON)) {
				addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE));

				addDefCodeSPout = ServiceExecuter.execute(addDefCodeSP);

				if (addDefCodeSPout.isEmpty()) {
					throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE) });
				}
				addDefCodeSP.put("ADD_DEF_CODE_OID", addDefCodeSPout.getAsString("ADD_DEF_OID"));
			}
			else {
				addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
				addDefCodeSP.put("ADD_DEF_CODE", orderSP.getAsString(PonConstants.PON_ADDITIONAL_DEF_CODE));
				addDefCodeSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
				addDefCodeSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
				addDefCodeSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
				addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
				addDefCodeSP.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

				addDefCodeSPout = ServiceExecuter.execute(addDefCodeSP);
				addDefCodeSP.putAll(addDefCodeSPout);
			}

			SP issuerMemberSP = new SP();
			SP issuerMemberSPout;
			issuerMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			issuerMemberSP.put("MEMBER_ID", orderSP.getAsString("SENDER_MEMBER"));
			issuerMemberSP.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			issuerMemberSP.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			issuerMemberSP.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			issuerMemberSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			issuerMemberSPout = ServiceExecuter.execute(issuerMemberSP);
			issuerMemberSP.putAll(issuerMemberSPout);

			isinSP.put("ISIN", orderSP.getAsString(PonConstants.PON_ISIN));
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP = ServiceExecuter.execute(isinSP);

			if (isinSP.isEmpty())
				throw new KSPException(ErrorConstants.H022_errorCode, "Tanımsız ISIN");
			else if (!isinSP.getAsString("MBR_ID_OID").equals(issuerMemberSP.getAsString("MBR_OID")))
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu :" + orderSP.getAsString(PonConstants.PON_ISIN)
						+ " olan kıymetin ihraçcı üyesi belirtilen üyeden farklı olarak MKK sisteminde tanımlı");

			SP temp = new SP();

			temp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			temp.put("MBR_OID", isinSP.getAsString("MBR_ID_OID"));
			temp.put("USER_TYPE", orderSP.getAsString(PonConstants.MESSAGE_SENDER_USER_TYPE));
			temp.put("MSG_TYPE", orderSP.getAsString(PonConstants.MESSAGE_TYPE_CODE));
			temp.put("MSG_FUNCTION", orderSP.getAsString(PonConstants.MESSAGE_PURPOSE));
			temp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			temp.put("MIC_CODE", orderSP.getAsString(PonConstants.PON_MIC));

			ServiceExecuter.execute(temp);

			SP issuerMemberAccountSP = new SP();
			SP issuerMemberAccountSPOut;
			issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberAccountSP.put("MEMBER_ID", issuerMemberSP.getAsString("MEMBER_ID"));
			issuerMemberAccountSP.put("ACC_CLASS", (isinMicGroupCode.equals(KSPConstants.TAKAS_GRUP_KODU_FON) ? KSPConstants.IHRACCI_STLBLR_PYLR_HSB
					: KSPConstants.IHRACCI_HAVUZ_HESABI));

			issuerMemberAccountSPOut = ServiceExecuter.execute(issuerMemberAccountSP);
			if (issuerMemberAccountSPOut.isEmpty()) {
				throw new KSPException(ErrorConstants.Y171_errorCode, " İhraçcı üye havuz hesabı bulunmadı.");
			}

			issuerMemberAccountSP.putAll(issuerMemberAccountSPOut);

			SP issuerMemberBalanceSP = new SP();
			SP issuerMemberBalanceSPOut;
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
			issuerMemberBalanceSP.put("GET_ALL_BALANCES", "");

			issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			}

			issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);

			BigDecimal issuerMemberAccountBalance = new BigDecimal(0);

			for (int j = 0; j < issuerMemberBalanceSP.getSize("BALANCE"); j++) {
				if (issuerMemberBalanceSP.getAsString("BALANCE", j, "ISIN_MIC_OID").equals(isinMicSP.getAsString("ISIN_MIC_OID")) &&
						issuerMemberBalanceSP.getAsString("BALANCE", j, "ADD_DEF_CODE_OID").equals(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"))) {
					issuerMemberAccountBalance = issuerMemberAccountBalance
							.add(new BigDecimal(issuerMemberBalanceSP.getAsString("BALANCE", j, "BALANCE")));
				}
			}

			BigDecimal transferAmount = new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT));

			if (transferAmount.compareTo(issuerMemberAccountBalance) > 0) {
				throw new KSPException(ErrorConstants.B017_errorCode,
						" Virmanlanacak adet, ihraçcı üyenin hesap sınıfı 17 İHRAÇCI HAVUZ HESABI bakiyesinden küçük olmalıdır.");
			}

			PublicOfferUnknownTransfer ponOrder = new PublicOfferUnknownTransfer();
			ponOrder.setIsinMicOid(isinMicSP.getAsString("ISIN_MIC_OID"));
			ponOrder.setAddDefCodeOid(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			ponOrder.setIssuerMbrCodeOid(issuerMemberSP.getAsString("MBR_OID"));
			ponOrder.setMsgSeqNo(new BigDecimal(orderSP.getAsString(PonConstants.PON_ORDER_INDEX)));
			ponOrder.setStateCode(KSPConstants.ORDER_STATUE_ENTER);
			ponOrder.setUnknownTransferAmount(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_AMOUNT)));
			ponOrder.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			ponOrder.setUnknownTransferReferenceNumber(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER));
			ponOrder.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session = HibernateUtil.getSession();
			session.save(ponOrder);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}// new unknown transfer

	/**
	 * Bilinmeyen Hesabına Aktarım ONAY işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CONFIRM_UNKNOWN_PON_TRANSFER)
	public SP processOrder_CONFIRM_UNKNOWN_PON(SP orderSP) throws KSPException {
		Session session = null;

		try {

			PublicOfferUnknownTransfer relatedPon = PonUtil
					.getUnknownPonInfoFromReferenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			if (!relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_ENTER))
				throw new KSPException(ErrorConstants.TM186_errorCode, "Bilinmeyene Gönder referans numarasının durum kodu Giriş-GR olmalıdır.");

			if (KSPConstants.ISLEM_YAPAMAZ.equals(relatedPon.getAddDefCodeOid())) {
				throw new KSPException(ErrorConstants.TM707_errorCode, "X ektanımlı bakiye aktarılamaz.");
			}

			String userType = PonUtil.getUserTypeByUserCode(orderSP.getAsString("SENDER"));

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			if (userType.equals(KSPConstants.MKK_KULLANICISI))
				privilage.put("MBR_ID", KSPConstants.MKK_CODE);
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP isinMicGroupCodeSP = new SP();

			isinMicGroupCodeSP.put("ISIN_MIC_OID", relatedPon.getIsinMicOid());

			isinMicGroupCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicGroupCodeSP = ServiceExecuter.execute(isinMicGroupCodeSP);

			String isinMicGroupCode = isinMicGroupCodeSP.getAsString("GROUP_CODE");

			SP issuerMemberAccountSP = new SP();
			SP issuerMemberAccountSPOut;
			issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberAccountSP.put("MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			issuerMemberAccountSP.put("ACC_CLASS", (isinMicGroupCode.equals(KSPConstants.TAKAS_GRUP_KODU_FON) ? KSPConstants.IHRACCI_STLBLR_PYLR_HSB
					: KSPConstants.IHRACCI_HAVUZ_HESABI));

			issuerMemberAccountSPOut = ServiceExecuter.execute(issuerMemberAccountSP);
			if (issuerMemberAccountSPOut.isEmpty()) {
				throw new KSPException(ErrorConstants.Y171_errorCode, " İhraçcı üye havuz hesabı bulunmadı.");
			}

			issuerMemberAccountSP.putAll(issuerMemberAccountSPOut);

			SP issuerMemberBalanceSP = new SP();
			SP issuerMemberBalanceSPOut;
			issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			issuerMemberBalanceSP.put("ACCOUNT_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
			issuerMemberBalanceSP.put("GET_ALL_BALANCES", "");

			issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
			if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
				throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
			}

			issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);

			BigDecimal issuerMemberAccountBalance = new BigDecimal(0);
			for (int j = 0; j < issuerMemberBalanceSP.getSize("BALANCE"); j++) {
				if (issuerMemberBalanceSP.getAsString("BALANCE", j, "ISIN_MIC_OID").equals(relatedPon.getIsinMicOid()) &&
						issuerMemberBalanceSP.getAsString("BALANCE", j, "ADD_DEF_CODE_OID").equals(relatedPon.getAddDefCodeOid())) {
					issuerMemberAccountBalance = issuerMemberAccountBalance
							.add(new BigDecimal(issuerMemberBalanceSP.getAsString("BALANCE", j, "BALANCE")));
				}
			}

			BigDecimal transferAmount = relatedPon.getUnknownTransferAmount();

			if (transferAmount.compareTo(issuerMemberAccountBalance) > 0) {
				throw new KSPException(ErrorConstants.B017_errorCode,
						" Virmanlanacak adet, ihraçcı üyenin hesap sınıfı 17 İHRAÇCI HAVUZ HESABI bakiyesinden küçük olmalıdır.");
			}

			String serbestAltHesapOid = PonUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");

			SP issuerMemberUnknownAccountSP = new SP();
			issuerMemberUnknownAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
			issuerMemberUnknownAccountSP.put("MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			issuerMemberUnknownAccountSP.put("ACC_CLASS", KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI);

			issuerMemberUnknownAccountSP = ServiceExecuter.execute(issuerMemberUnknownAccountSP);
			if (issuerMemberUnknownAccountSP.isEmpty()) {
				throw new KSPException(ErrorConstants.Y171_errorCode, " İhraçcı üye bilinmeyen ortak hesabı bulunamadı.");
			}

			session = HibernateUtil.getSession();
			String instId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			SP instruction = new SP();

			instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instruction.put("MKK_INST_ID", instId);
			instruction.put("MKK_INST_SEQ_NO", "1");
			instruction.put("MKK_INST_CODE_OID",
					(PonUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.HAVUZ_HESABINDAN_BILINMEYEN_HESABINA_VIRMAN))
							.getAsString("MKK_INST_CODE_OID"));
			instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_ADD_DEF_CODE_OID", relatedPon.getAddDefCodeOid());
			instruction.put("MKK_INST_STATUS", KSPConstants.ILK_GIRIS);
			instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_AMOUNT", relatedPon.getUnknownTransferAmount());
			instruction.put("MKK_INST_REMAINDER", relatedPon.getUnknownTransferAmount());
			instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			instruction.put("MKK_INST_END_TIME", new MKKDateTime(23, 59, 00, 0).toTimeString());
			instruction.put("MKK_INST_PIECED", "N");
			instruction.put("MKK_INST_PRIORITY", 50);
			instruction.put("MKK_INST_FROM_MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			instruction.put("MKK_INST_TO_MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
			instruction.put("MKK_INST_FROM_ACC_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
			instruction.put("MKK_INST_TO_ACC_OID", issuerMemberUnknownAccountSP.getAsString("ACC_OID"));
			instruction.put("MKK_INST_ISINMIC_OID", relatedPon.getIsinMicOid());
			instruction.put("MKK_INST_FROM_SUB_OID", serbestAltHesapOid);
			instruction.put("MKK_INST_TO_SUB_OID", serbestAltHesapOid);
			instruction.put("MKK_INST_CSD_PRIORITY", "1");
			instruction.put("MKK_INST_MSG_SEQ_NO", relatedPon.getMsgSeqNo().toString());
			instruction.put("MKK_INST_MSG_ID_OID", relatedPon.getMsgIdOid().toString());

			ServiceExecuter.execute(instruction);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CONFIRM);

			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Bilinmeyen Hesabına Aktarım İPTAL işlemini gerçekleştiren servis.
	 * 
	 * @param orderSP
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CANCEL_UNKNOWN_PON_TRANSFER)
	public SP processOrder_CANCEL_UNKNOWN_PON(SP orderSP) throws KSPException {
		Session session = null;

		try {
			String userType = PonUtil.getUserTypeByUserCode(orderSP.getAsString("SENDER"));

			SP privilage = new SP();
			privilage.put("USER_CODE", orderSP.getAsString("SENDER"));
			privilage.put("MSG_TYPE", orderSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", orderSP.getAsString("PURPOSE"));
			if (userType.equals(KSPConstants.MKK_KULLANICISI))
				privilage.put("MBR_ID", KSPConstants.MKK_CODE);
			else
				privilage.put("MBR_ID", orderSP.getAsString("SENDER_MEMBER"));

			PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			PublicOfferUnknownTransfer relatedPon = PonUtil
					.getUnknownPonInfoFromReferenceNumber(new BigDecimal(orderSP.getAsString(PonConstants.PON_OFFER_REFERENCE_NUMBER)));

			if (!(relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_ENTER)
					|| relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_CONFIRM)))
				throw new KSPException(ErrorConstants.TM187_errorCode,
						"İptal edilmek istenen bilinmeyene gönder virmanının durum kodu Giriş yada Onay olmalıdır.");

			if (relatedPon.getStateCode().equals(KSPConstants.ORDER_STATUE_CONFIRM)) {
				SP issuerMemberAccountSP = new SP();
				SP issuerMemberAccountSPOut;
				issuerMemberAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
				issuerMemberAccountSP.put("MEMBER_OID", relatedPon.getIssuerMbrCodeOid());
				issuerMemberAccountSP.put("ACC_CLASS", KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI);

				issuerMemberAccountSPOut = ServiceExecuter.execute(issuerMemberAccountSP);
				if (issuerMemberAccountSPOut.isEmpty()) {
					throw new KSPException(ErrorConstants.Y171_errorCode, "İhraçcı üye bilinmeyen ortak hesabı bulunmadı.");
				}

				issuerMemberAccountSP.putAll(issuerMemberAccountSPOut);

				SP issuerMemberBalanceSP = new SP();
				SP issuerMemberBalanceSPOut;
				issuerMemberBalanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				issuerMemberBalanceSP.put("ACCOUNT_OID", issuerMemberAccountSP.getAsString("ACC_OID"));
				issuerMemberBalanceSP.put("GET_ALL_BALANCES", "");

				issuerMemberBalanceSPOut = ServiceExecuter.execute(issuerMemberBalanceSP);
				if (issuerMemberBalanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
					throw new KSPException(ErrorConstants.B017_errorCode, " İhraçcı üye havuz hesabından bakiye bilgisi bulunamadı.");
				}

				issuerMemberBalanceSP.putAll(issuerMemberBalanceSPOut);

				BigDecimal issuerMemberAccountBalance = new BigDecimal(0);

				for (int j = 0; j < issuerMemberBalanceSP.getSize("BALANCE"); j++) {
					if (issuerMemberBalanceSP.getAsString("BALANCE", j, "ISIN_MIC_OID").equals(relatedPon.getIsinMicOid()) &&
							issuerMemberBalanceSP.getAsString("BALANCE", j, "ADD_DEF_CODE_OID").equals(relatedPon.getAddDefCodeOid())) {
						issuerMemberAccountBalance = issuerMemberAccountBalance
								.add(new BigDecimal(issuerMemberBalanceSP.getAsString("BALANCE", j, "BALANCE")));
					}
				}

				SP instructionSP = new SP();
				SP instructionOutSP;
				instructionSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
				instructionSP.put("MKK_INST_MSG_OID", relatedPon.getMsgIdOid());
				instructionSP.put("MKK_INST_SEQ_NO", relatedPon.getMsgSeqNo().toString());
				try {
					instructionOutSP = ServiceExecuter.execute(instructionSP);
				}
				catch (KSPException e) {
					throw e;
				}
				if (instructionOutSP.isEmpty()) {
					throw new KSPException(ErrorConstants.TM258_errorCode, "Talimat bulunamadı.");
				}
				BigDecimal totalExecute = new BigDecimal(0);

				for (int j = 0; j < instructionOutSP.getSize("INST_TABLE"); j++) {
					if (instructionOutSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
							.equals(KSPConstants.HAVUZ_HESABINDAN_BILINMEYEN_HESABINA_VIRMAN)) {
						BigDecimal remainder = new BigDecimal(instructionOutSP.getAsString("INST_TABLE", j, "INST_REMAINDER"));
						BigDecimal totalAmount = new BigDecimal(instructionOutSP.getAsString("INST_TABLE", j, "INST_AMOUNT"));

						totalExecute = totalExecute.add(totalAmount.subtract(remainder));
					}
				}
				if (totalExecute.compareTo(issuerMemberAccountBalance) > 0) {
					throw new KSPException(ErrorConstants.TM188_errorCode, "Kaydi Bilinmeyen ortak hesabındaki bakiye yetersiz");
				}

				for (int j = 0; j < instructionOutSP.getSize("INST_TABLE"); j++) {

					if (instructionOutSP.getAsString("INST_TABLE", j, "INST_CODE_OID")
							.equals(KSPConstants.HAVUZ_HESABINDAN_BILINMEYEN_HESABINA_VIRMAN)) {
						SP cancelInstructionSP = new SP();
						cancelInstructionSP.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
						cancelInstructionSP.put("MKK_INST_CANCEL_OID", instructionOutSP.getAsString("INST_TABLE", j, "INST_OID"));
						cancelInstructionSP.put("MKK_INST_MSG_ID_OID", relatedPon.getMsgIdOid());
						cancelInstructionSP.put("MKK_INST_CANCEL_TYPE", KSPConstants.TUMU_IPTAL);
						ServiceExecuter.execute(cancelInstructionSP);
					}
				}
			}

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(relatedPon);
				session.refresh(relatedPon);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			relatedPon.setStateCode(KSPConstants.ORDER_STATUE_CANCEL);

			session.update(relatedPon);
			session.flush();

			PonUtil.call_NOTIFICATION(orderSP, orderSP.getAsString(PonConstants.PON_ORDER_INDEX), ErrorConstants._0000_errorCode, "", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

}