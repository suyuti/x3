package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;
import tr.com.mkk.ksp.dibs.orm.DIBSHabrGenlDetail;

@Component(name = MksComponent.Dibs)
public class DB20 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_DEPODEVIR_CONFIRM_TRANS_OUTGOING_DB20_EMKT)
	public SP confirmOrder_GIDEN_DEPODEVIR(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String relatedMessageId = spin.getAsString(DIBSConstants.DB_MESSAGE_RELATED_MESSAGE_ID);
			String relatedSequenceNo = spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_NO);

			/**
			 * Yetki kontrolü yapılır
			 */
			SP privSP = new SP();
			privSP.put("SENDER", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER));
			privSP.put("TYPE", KSPConstants.DIBS);
			privSP.put("PURPOSE", DIBSConstants.DB_CONFIRM_TRANS_OUTGOING);
			privSP.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));

			DIBSUtil.accessControlAskForPrivilageThrowError(privSP);

			// İlgili mesajın referans numarası sistemde tanımlı olmalıdır.
			SP msgSP = new SP();
			msgSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSP.put(DIBSConstants.DB_MESSAGE_MESSAGE_ID, spin.getAsString(DIBSConstants.DB_MESSAGE_RELATED_MESSAGE_ID));
			msgSP = ServiceExecuter.execute(msgSP);
			if (msgSP.isEmpty())
				throw new KSPException(M002_errorCode, "");

			DIBSDepoDevirListesi duzeltmeDepoDevir = DIBSUtil.getDepoDevirInformation(relatedMessageId, new BigDecimal(relatedSequenceNo));

			// İlgili mesaj hata almamış bir mesaj olmalıdır. Hata Kodu = “M006”
			if (StringUtils.isNotBlank(msgSP.getAsString("ERROR_CODE_OID")))
				throw new KSPException(M006_errorCode, "");

			// Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata
			// Kodu=“ M040”
			if (duzeltmeDepoDevir == null)
				throw new KSPException(M036_errorCode, "");

			// Emir sıra numaralarının durumu “Giriş” olmalıdır. Hata kodu =
			// “KT31”
			if (!duzeltmeDepoDevir.getState().equals(DIBSConstants.DB_STATE_GIRIS))
				throw new KSPException(DB003_errorCode, "");

			// Gonderen üye için üye geçerlilik kontrolü yapılır. (bk. OR44 Üye
			// Geçerlilik Kontrolü)
			SP senderMemberSP = new SP();
			SP senderMemberSPout;
			senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberSP.put("MBR_OID", duzeltmeDepoDevir.getSdrMbrIdOid());
			senderMemberSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			senderMemberSP.put("MSG_TYPE", KSPConstants.DIBS);
			senderMemberSP.put("MSG_FUNCTION", spin.getAsString(DIBSConstants.DB_MESSAGE_PURPOSE));
			senderMemberSP.put("SEND_OR_RECEIVE", SENDER);
			senderMemberSPout = ServiceExecuter.execute(senderMemberSP);
			senderMemberSP.putAll(senderMemberSPout);

			// Gönderen hesap no geçerlilik kontrolü yapılır. (Bk. OR46 Hesap
			// Geçerlilik kontrolü)
			SP senderAccountSP = new SP();
			SP senderAccountSPout;
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccountSP.put("OID", duzeltmeDepoDevir.getSdrAccIdOid());
			senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
			senderAccountSP.putAll(senderAccountSPout);
			if (!senderAccountSPout.existsKey("ACC_CLASS")) {
				throw new KSPException(ErrorConstants.Y001_errorCode, "");
			}
			else {
				if (!senderAccountSPout.getAsString("ACC_CLASS").equals(DIBS_DEPO_HESABI)) {
					senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					senderAccountSP.put("ACC_OID", duzeltmeDepoDevir.getSdrAccIdOid());
					senderAccountSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
					senderAccountSP.put("MSG_TYPE", KSPConstants.DIBS);
					senderAccountSP.put("MSG_FUNCTION", spin.getAsString(DIBSConstants.DB_MESSAGE_PURPOSE));
					senderAccountSP.put("SEND_OR_RECEIVE", SENDER);
					senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
					senderAccountSP.putAll(senderAccountSPout);
				}
				else {
					senderAccountSP.putAll(senderAccountSPout);
					if (!senderAccountSP.getAsString("ACC_OP_STAT").equals(NORMAL)) {
						throw new KSPException(ErrorConstants.Y051_errorCode, "");
					}
					if (!senderAccountSP.getAsString("ACC_BANN_STAT").equals(NORMAL_ISLEM_YAPABILIR))
						throw new KSPException(ErrorConstants.Y078_errorCode, "");
				}
			}

			// Kıymet geçerlilik kontrolü yapılır. (bk. OR40 ISIN MIC Geçerlilik
			// kontrolü)
			SP securitySP = new SP();
			SP securitySPout;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN_MIC_OID", duzeltmeDepoDevir.getIsinMicOid());
			securitySP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", KSPConstants.DIBS);
			securitySP.put("MSG_FUNCTION", DIBSConstants.DB_CONFIRM_TRANS_OUTGOING);
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			// Ek Tanım, tanımlı olmalıdır. Hata kodu= “H014”
			SP addDefCodeSP = new SP();
			SP addDefCodeSPout;
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_OID", duzeltmeDepoDevir.getAddDefCode());
			addDefCodeSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", KSPConstants.DIBS);
			addDefCodeSP.put("MSG_FUNCTION", DIBSConstants.DB_CONFIRM_TRANS_OUTGOING);
			addDefCodeSP.put("SENDER_RECEIVER", SENDER);
			addDefCodeSP.put("MBR_ID", senderMemberSP.getAsString("MBR_ID"));
			addDefCodeSPout = ServiceExecuter.execute(addDefCodeSP);
			addDefCodeSP.putAll(addDefCodeSPout);

			// Depo devir işlemi, giden depo devir son işlem saatinden sonra
			// yapılamaz. Hata Kodu = “DB005”
			if (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(CacheUtil.getGeneralParamByKeyCode(DIBS_DEPOT_TRANSFER_LATEST_EXECUTION_TIME).getKeyValue()), new MKKDateTime(false)))
				throw new KSPException(DB005_errorCode, "");

			// Alış tarihi güncel tarihten büyük olamaz. Hata Kodu = “DB027”
			if (duzeltmeDepoDevir.getPurchasingDate() != null)
				if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(duzeltmeDepoDevir.getPurchasingDate()), new MKKDateTime(true)))
					throw new KSPException(DB027_errorCode, "");

			SP rcvBranch;
			try {
				rcvBranch = DIBSUtil.call_ACCOUNT_GET_BANK_BRANCH(duzeltmeDepoDevir.getRcvBankBranchCodeOid());
				if (rcvBranch.existsKey("BANK_CODE")) {
					if (!rcvBranch.getAsString("BANK_CODE").equals(DIBSUtil.call_GET_BANK("", duzeltmeDepoDevir.getRcvBankCodeOid()).getAsString("BANK_CODE")))
						throw new KSPException(DB017_errorCode, "Alan Banka Kodu için Alan şube kodu tanımlı olmalıdır.");
				}
				else
					throw new KSPException(DB017_errorCode, "Alan Banka Kodu için Alan şube kodu tanımlı olmalıdır.");
			}
			catch (Exception e) {
				throw new KSPException(DB017_errorCode, "Alan Banka Kodu için Alan şube kodu tanımlı olmalıdır.");
			}

			duzeltmeDepoDevir.setConfirmMsgIdOid(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
			duzeltmeDepoDevir.setState(DIBSConstants.DB_STATE_ONAY);
			duzeltmeDepoDevir.setConfirmUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER)));
			session.update(duzeltmeDepoDevir);
			session.flush();

			if (!senderAccountSP.getAsString("ACC_CLASS").equals(DIBS_DEPO_HESABI)) {
				SP instruction = new SP();

				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				instruction.put("MKK_INST_MSG_SEQ_NO", relatedSequenceNo);
				instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_CODE_OID", (DIBSUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI))
						.getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_STATUS", ANLIK);
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_OID"));
				instruction.put("MKK_INST_AMOUNT", duzeltmeDepoDevir.getAmount());
				instruction.put("MKK_INST_REMAINDER", duzeltmeDepoDevir.getAmount());
				instruction.put("MKK_INST_FROM_MEMBER_OID", senderMemberSP.getAsString("MBR_OID"));
				instruction.put("MKK_INST_TO_MEMBER_OID", "");
				instruction.put("MKK_INST_FROM_ACC_OID", senderAccountSP.getAsString("ACC_OID"));
				instruction.put("MKK_INST_FROM_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_TO_ACC_OID", "");
				instruction.put("MKK_INST_TO_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_PIECED", HAYIR);
				instruction.put("MKK_INST_PRIORITY", DIBSConstants.MKK_INST_PRIORITY);
				instruction.put("MKK_INST_CSD_PRIORITY", DIBSConstants.MKK_INST_CSD_PRIORITY);
				ServiceExecuter.execute(instruction);
			}

			String instCode = DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI;
			if (null != duzeltmeDepoDevir.getDescription() && duzeltmeDepoDevir.getDescription().equals(DIBSConstants.DB12_DESCRIPTION))
				instCode = DIBS_TRANSFER_GELEN_IADE_TALIMATI;

			if (senderAccountSP.getAsString("ACC_CLASS").equals(DIBS_DEPO_HESABI)) {
				SP instruction = new SP();
				instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				instruction.put("MKK_INST_MSG_SEQ_NO", relatedSequenceNo);
				instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
				instruction.put("MKK_INST_SEQ_NO", "1");
				instruction.put("MKK_INST_CODE_OID",
				        DIBSUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(instCode).getAsString("MKK_INST_CODE_OID"));
				instruction.put("MKK_INST_STATUS", ANLIK);
				instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
				instruction.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_OID"));
				instruction.put("MKK_INST_AMOUNT", duzeltmeDepoDevir.getAmount());
				instruction.put("MKK_INST_REMAINDER", duzeltmeDepoDevir.getAmount());
				instruction.put("MKK_INST_FROM_MEMBER_OID", senderMemberSP.getAsString("MBR_OID"));
				instruction.put("MKK_INST_TO_MEMBER_OID", "");
				instruction.put("MKK_INST_FROM_ACC_OID", DIBSUtil.call_GET_ACCOUNT(senderMemberSP.getAsString("MBR_ID"), DIBS_ACC_DBDEPO));
				instruction.put("MKK_INST_FROM_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_TO_ACC_OID", "");
				instruction.put("MKK_INST_TO_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
				instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
				instruction.put("MKK_INST_PIECED", HAYIR);
				instruction.put("MKK_INST_PRIORITY", DIBSConstants.MKK_INST_PRIORITY);
				instruction.put("MKK_INST_CSD_PRIORITY", DIBSConstants.MKK_INST_CSD_PRIORITY);
				ServiceExecuter.execute(instruction);
			}
			if (!senderAccountSP.getAsString("ACC_CLASS").equals(DIBS_DEPO_HESABI))
				DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			SP emktGidenSpOut;

			String alisTarihi = duzeltmeDepoDevir.getPurchasingDate() == null ? "" : MKKDateTimeUtil.formatAsDateSlash(duzeltmeDepoDevir.getPurchasingDate());
			String alisBedeli = duzeltmeDepoDevir.getPurchasingCost() == null ? "" : duzeltmeDepoDevir.getPurchasingCost().toString();

			SP emktGidenSp = new SP();
			emktGidenSp.setServiceName(MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN);

			emktGidenSp.put("GONDEREN_SUBE_KODU", DIBSUtil.call_ACCOUNT_GET_BANK_BRANCH(duzeltmeDepoDevir.getSdrBankBranchCodeOid()).getAsString("BANK_BRANCH_CODE"));
			emktGidenSp.put("ALAN_KATILIMCI_KODU", DIBSUtil.call_GET_BANK("", duzeltmeDepoDevir.getRcvBankCodeOid()).getAsString("BANK_CODE"));
			emktGidenSp.put("ALAN_SUBE_KODU", DIBSUtil.call_ACCOUNT_GET_BANK_BRANCH(duzeltmeDepoDevir.getRcvBankBranchCodeOid()).getAsString("BANK_BRANCH_CODE"));

			emktGidenSp.put("ONCELIK", "2");
			emktGidenSp.put("MESAJ_KODU", DIBSConstants.MESAJ_KODU_D06);
			emktGidenSp.put("MESAJ_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
			emktGidenSp.put("SV_SOZLESME_NO", "");
			SP servisParametreSp = new SP();
			servisParametreSp.put("ISLEM_TURU", DIBSConstants.MESAJ_KODU_D06);
			servisParametreSp.put("KIYMET_KODU", DIBSUtil.call_GET_ISIN(duzeltmeDepoDevir.getIsinMicOid()));
			servisParametreSp.put("MIKTAR", duzeltmeDepoDevir.getAmount().toString());
			servisParametreSp.put("CIKIS_YAPILACAK_DEPO_KODU", CacheUtil.getGeneralParamByKeyCode(DIBS_MKK_DEPO_KODU).getKeyValue());
			servisParametreSp.put("GIRIS_YAPILACAK_DEPO_KODU", duzeltmeDepoDevir.getEntryDepoCode());
			servisParametreSp.put("ACIKLAMA", duzeltmeDepoDevir.getDescription() != null ? duzeltmeDepoDevir.getDescription() : "");
			servisParametreSp.put("ALIS_TARIHI", alisTarihi);
			servisParametreSp.put("ALICININ_ADI_SOYADI", duzeltmeDepoDevir.getRcvInvName());
			servisParametreSp.put("ALIS_BEDELI", alisBedeli);
			servisParametreSp.put("ALICININ_HESAP_NUMARASI", duzeltmeDepoDevir.getRcvAccNo());
			SP invSP = DIBSUtil.call_GET_INVESTOR_BY_ACC_OID(duzeltmeDepoDevir.getSdrAccIdOid());
			for (int i = 0; i < invSP.getSize("LIST"); i++) {
				servisParametreSp.put("GONDEREN_LIST", i, "GONDEREN_AD",
						StringUtils.substring((StringUtils.isNotBlank(invSP.getAsString("LIST", i, "FIRST_NAME"))
								? (invSP.getAsString("LIST", i, "FIRST_NAME") + invSP.getAsString("LIST", i, "LAST_NAME"))
								: invSP.getAsString("LIST", i, "TITLE")), 0, 49));
				servisParametreSp.put("GONDEREN_LIST", i, "GONDEREN_KIMLIK_NO", (StringUtils.isNotBlank(invSP.getAsString("LIST", i, "MERNIS"))
						? invSP.getAsString("LIST", i, "MERNIS") : invSP.getAsString("LIST", i, "TAX_NO")));
			}
			emktGidenSp.put("SERVIS_PARAMETRE", servisParametreSp);
			emktGidenSpOut = ServiceExecuter.execute(emktGidenSp);
			emktGidenSp.putAll(emktGidenSpOut);

			// DEPO DEVİR listesindeki ilgili kaydın EMKT MASTER referansı
			// alanı,
			// EMKT GIDEN listesinde yeni yaratılan kaydın referansı ile
			// güncellenir.
			duzeltmeDepoDevir.setEmktMasterOid(emktGidenSp.getAsString("EMKT_GIDEN_OID"));
			session.update(duzeltmeDepoDevir);
			session.flush();

			if (senderAccountSP.getAsString("ACC_CLASS").equals(DIBS_DEPO_HESABI)) {
				SP memberSp = DIBSUtil.call_ACCOUNT_GET_MEMBER("", "", duzeltmeDepoDevir.getSdrAccIdOid());
				DIBSHabrGenlDetail hgd = new DIBSHabrGenlDetail();
				hgd.setEmktMasterOid(emktGidenSp.getAsString("EMKT_GIDEN_OID"));
				hgd.setDepoDevirOid(duzeltmeDepoDevir.getObjid());
				hgd.setSdrTcknVkn(memberSp.getAsString("MBR_TAX_NO"));
				hgd.setSdrInvName(memberSp.getAsString("MBR_TITLE"));
				session.save(hgd);
				session.flush();
			}
			else {
				for (int i = 0; i < invSP.getSize("LIST"); i++) {
					DIBSHabrGenlDetail hgd = new DIBSHabrGenlDetail();
					hgd.setEmktMasterOid(emktGidenSp.getAsString("EMKT_GIDEN_OID"));
					hgd.setDepoDevirOid(duzeltmeDepoDevir.getObjid());
					hgd.setSdrTcknVkn((StringUtils.isNotBlank(invSP.getAsString("LIST", i, "MERNIS")) ? invSP.getAsString("LIST", i, "MERNIS")
							: invSP.getAsString("LIST", i, "TAX_NO")));
					hgd.setSdrInvName((StringUtils.isNotBlank(invSP.getAsString("LIST", i, "FIRST_NAME"))
							? (invSP.getAsString("LIST", i, "FIRST_NAME") + invSP.getAsString("LIST", i, "LAST_NAME"))
							: invSP.getAsString("LIST", i, "TITLE")));
					session.save(hgd);
					session.flush();
				}
			}
		}
		catch (KSPException e) {
			DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_DEPODEVIR_CANCEL_TRANS_OUTGOING_DB20_EMKT)
	public SP cancelOrder_GIDEN_DEPODEVIR(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			String relatedMessageId = spin.getAsString(DIBSConstants.DB_MESSAGE_RELATED_MESSAGE_ID);
			String relatedSequenceNo = spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_NO);
			session = HibernateUtil.getSession();

			// Yetki kontrolü yapılır
			SP privSP = new SP();
			privSP.put("SENDER", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER));
			privSP.put("TYPE", KSPConstants.DIBS);
			privSP.put("PURPOSE", DIBSConstants.DB_CANCEL_TRANS_OUTGOING);
			privSP.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));

			DIBSUtil.accessControlAskForPrivilageThrowError(privSP);

			// İlgili mesajın referans numarası sistemde tanımlı olmalıdır.
			SP msgSP = new SP();
			msgSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSP.put(DIBSConstants.DB_MESSAGE_MESSAGE_ID, spin.getAsString(DIBSConstants.DB_MESSAGE_RELATED_MESSAGE_ID));
			msgSP = ServiceExecuter.execute(msgSP);
			if (msgSP.isEmpty())
				throw new KSPException(M002_errorCode, "");

			DIBSDepoDevirListesi relatedDepoDevir = DIBSUtil.getDepoDevirInformation(relatedMessageId, new BigDecimal(relatedSequenceNo));

			// İlgili mesaj hata almamış bir mesaj olmalıdır. Hata Kodu = “M006”
			if (msgSP.existsAndNotBlank("ERROR_CODE_OID"))
				throw new KSPException(M006_errorCode, "");

			// Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata
			// Kodu=“ M040”
			if (relatedDepoDevir == null)
				throw new KSPException(M040_errorCode, "");

			// Emir sıra numaralarının durumu “Giriş” olmalıdır. Hata kodu =
			// “KT31”
			if (!relatedDepoDevir.getState().equals(DIBSConstants.DB_STATE_GIRIS))
				throw new KSPException(DB003_errorCode, "");

			relatedDepoDevir.setEntryUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER)));
			relatedDepoDevir.setCancelMsgIdOid(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
			relatedDepoDevir.setState(DIBSConstants.DB_STATE_IPTAL);
			relatedDepoDevir.setDescription(spin.getAsString("DESCRIPTION"));
			session.update(relatedDepoDevir);
			session.flush();

			DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (KSPException e) {
			DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.DIBS_DEPODEVIR_SEND_TRANS_OUTGOING_TO_UPDATE_DB20_EMKT)
	public SP sendToUpdateOrder_GIDEN_DEPODEVIR(SP spin)
			throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {

			String relatedMessageId = spin.getAsString(DIBSConstants.DB_MESSAGE_RELATED_MESSAGE_ID);
			String relatedSequenceNo = spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_NO);

			session = HibernateUtil.getSession();
			// İlgili mesajın referans numarası sistemde tanımlı olmalıdır.
			SP msgSP = new SP();
			msgSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			msgSP.put(DIBSConstants.DB_MESSAGE_MESSAGE_ID, spin.getAsString(DIBSConstants.DB_MESSAGE_RELATED_MESSAGE_ID));
			msgSP = ServiceExecuter.execute(msgSP);
			if (msgSP.isEmpty())
				throw new KSPException(M002_errorCode, "");

			DIBSDepoDevirListesi relatedDepoDevir = DIBSUtil.getDepoDevirInformation(relatedMessageId, new BigDecimal(relatedSequenceNo));

			// İlgili mesaj hata almamış bir mesaj olmalıdır. Hata Kodu = “M006”
			if (msgSP.existsAndNotBlank("ERROR_CODE_OID"))
				throw new KSPException(M006_errorCode, "");

			// Emir sıra numaraları ilgili mesajda tanımlı olmalıdır. Hata
			// Kodu=“ M040”
			if (relatedDepoDevir == null)
				throw new KSPException(M040_errorCode, "");

			// Emir sıra numaralarının durumu “Giriş” olmalıdır. Hata kodu =
			// “KT31”
			if (!relatedDepoDevir.getState().equals(DIBSConstants.DB_STATE_GIRIS))
				throw new KSPException(DB003_errorCode, "");

			relatedDepoDevir.setEntryUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER)));
			// Düzeltme için msj ID güncellenmiyor.
			// relatedDepoDevir.setMsgIdOid(spin.getAsString(DB_MESSAGE_MESSAGE_OID));
			relatedDepoDevir.setState(DIBSConstants.DB_STATE_DUZELTME);
			relatedDepoDevir.setDescription(spin.getAsString("DESCRIPTION"));

			session.saveOrUpdate(relatedDepoDevir);
			session.flush();

			DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (KSPException e) {
			DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), e.getCode(), e.getMessage());
			ExceptionHandler.throwException(e);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}