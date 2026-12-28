package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.emkt.orm.EMKTGelen;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Dibs)
public class DB10 implements KSPConstants, ErrorConstants {

	/**
	 * EMKT_DB10_NEW_TRANS_INCOMING
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_DB10_NEW_TRANS_INCOMING)
	public SP processOrder_GELEN_DEPODEVIR(SP spin) throws KSPException {

		SP spOut = new SP();
		SP notif = new SP();
		String transferParameter = "0";
		Session session = null;
		boolean accError = false;
		boolean aktriste = false;
		String alanKatilimciKodu = "", gonKatilimciKodu = "";
		String error = "";
		String orderIndex = "";
		String alanSubeKodu = null;
		try {
			session = HibernateUtil.getSession();
			alanKatilimciKodu = spin.getAsString(DIBSConstants.DB_ALAN_KATILIMCI_KODU_EMKT);
			gonKatilimciKodu = spin.getAsString(DIBSConstants.DB_GONDEREN_KATILIMCI_KODU_EMKT);
			spin.put(DIBSConstants.DB_MESSAGE_ORDER_INDEX, "1");
			spin.put(DIBSConstants.DB_MESSAGE_PURPOSE, DIBSConstants.DB_NEW_TRANS_INCOMING);
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", spin.getAsString(DIBSConstants.DB_KIYMET_KODU));
			securitySP.put("MIC", DIBSConstants.DB_MIC_VALUE);
			securitySP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", EMKT);
			securitySP.put("MSG_FUNCTION", DIBSConstants.DB_NEW_TRANS_INCOMING);
			SP securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);
			if (StringUtils.isEmpty(spin.getAsString(DIBSConstants.DB_ALAN_SUBE_KODU)) ||
					StringUtils.equals(DB017_errorCode,
			                DIBSUtil.call_GET_BANK_BRANCH_CONTROL(alanKatilimciKodu.trim(), spin.getAsString(DIBSConstants.DB_ALAN_SUBE_KODU).trim()))
					||
					StringUtils.isEmpty(spin.getAsString(DIBSConstants.DB_GONDEREN_SUBE_KODU)) ||
					StringUtils.equals(DB017_errorCode,
			                DIBSUtil.call_GET_BANK_BRANCH_CONTROL(gonKatilimciKodu.trim(), spin.getAsString(DIBSConstants.DB_GONDEREN_SUBE_KODU).trim()))) {
				error = DB017_errorCode;
			}
			else {
				SP rcvMbrSP = new SP();
				rcvMbrSP.put("BANK_CODE", alanKatilimciKodu);
				rcvMbrSP.put("BRANCH_CODE", spin.getAsString(DIBSConstants.DB_ALAN_SUBE_KODU));
				rcvMbrSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER_BY_BANK_BRANCH);
				rcvMbrSP = ServiceExecuter.execute(rcvMbrSP);
				if (!rcvMbrSP.existsKey("MEMBER_ID") || rcvMbrSP.getAsString("MEMBER_ID").equals("")) {
					error = DB001_errorCode;
					alanSubeKodu = spin.getAsString(DIBSConstants.DB_ALAN_SUBE_KODU);
				}
				else
					transferParameter = rcvMbrSP.getAsString("DIBS_TRANSFER_FLAG");
				spOut.put("UYE_KODU", rcvMbrSP.getAsString("MEMBER_ID"));
				if (StringUtils.isEmpty(error)) {
					SP receiverMemberSP = new SP();
					receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
					receiverMemberSP.put("MEMBER_ID", rcvMbrSP.getAsString("MEMBER_ID"));
					receiverMemberSP.put("MIC_CODE", DIBSConstants.DB_MIC_VALUE);
					receiverMemberSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
					receiverMemberSP.put("MSG_TYPE", EMKT);
					receiverMemberSP.put("MSG_FUNCTION", DIBSConstants.DB_NEW_TRANS_INCOMING);
					receiverMemberSP.put("SEND_OR_RECEIVE", RECEIVER);
					SP receiverMemberSPout = ServiceExecuter.execute(receiverMemberSP);
					receiverMemberSP.putAll(receiverMemberSPout);

					if (!spin.getAsString(DIBSConstants.DB_GIRIS_YAPILACAK_DEPO_KODU).equals(
							CacheUtil.getGeneralParamByKeyCode(DIBS_MKK_DEPO_KODU, "222").getKeyValue()))
						throw new KSPException(DB002_errorCode, "");

					if (rcvMbrSP.getAsString("MEMBER_ID").equals(TCMB_CODE) && StringUtils.isEmpty(error)) {
						if (!gonKatilimciKodu.trim().equals("0001")) {
							error = _0000_errorCode;
							aktriste = true;
						}
					}
					notif.put("UYE_KODU", rcvMbrSP.getAsString("MEMBER_ID"));
					DIBSDepoDevirListesi dbGelen = new DIBSDepoDevirListesi();
					dbGelen.setEmktMasterOid(spin.getAsString("EMKT_GELEN_OBJID"));
					dbGelen.setAddDefCode(DIBSUtil.call_GET_ADDITIONAL_DEF(DIBSConstants.DB_ADD_DEF_CODE));
					dbGelen.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
					dbGelen.setAmount(new BigDecimal(spin.getAsString(DIBSConstants.DB_MIKTAR)));
					dbGelen.setEntryDepoCode(spin.getAsString(DIBSConstants.DB_GIRIS_YAPILACAK_DEPO_KODU).trim());
					dbGelen.setExitDepoCode(spin.getAsString(DIBSConstants.DB_CIKIS_YAPILACAK_DEPO_KODU).trim());
					dbGelen.setEntryExitCode(DIBSConstants.DB_DEPO_ENTRY);
					dbGelen.setEntryUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(EMKT_USER));
					dbGelen.setErrorCodeOid(ErrorConstants._0000_errorCode);
					dbGelen.setMsgIdOid(spin.getAsString("MESSAGE_OID").trim());
					dbGelen.setMsgSeqNo(new BigDecimal(spin.getAsString("ORDER_INDEX").trim()));
					dbGelen.setPurchasingCost(spin.getAsString(DIBSConstants.DB_ALIS_BEDELI).trim().equals("") ? new BigDecimal("0")
					        : new BigDecimal(spin.getAsString(DIBSConstants.DB_ALIS_BEDELI).trim()));
					dbGelen.setPurchasingDate(StringUtils.isNotBlank(spin.getAsString(DIBSConstants.DB_ALIS_TARIHI))
					        ? MKKDateTimeUtil.formatDIBSDateEMKT(spin.getAsString(DIBSConstants.DB_ALIS_TARIHI))
					        : null);
					dbGelen.setRcvBankBranchCodeOid(
					        DIBSUtil.call_GET_BANK_BRANCH(alanKatilimciKodu.trim(), spin.getAsString(DIBSConstants.DB_ALAN_SUBE_KODU).trim()));
					dbGelen.setRcvBankCodeOid(DIBSUtil.call_GET_BANK(alanKatilimciKodu.trim(), "").getAsString("BANK_OID"));
					dbGelen.setRcvMbrIdOid(rcvMbrSP.getAsString("MEMBER_OID"));
					dbGelen.setRcvInvName(spin.getAsString(DIBSConstants.DB_ALICININ_ADI_SOYADI).trim());
					dbGelen.setRcvAccNo(spin.getAsString(DIBSConstants.DB_ALICININ_HESAP_NUMARASI).trim());
					dbGelen.setRcvAccIdOid(DIBSUtil.call_GET_ACCOUNT(rcvMbrSP.getAsString("MEMBER_ID").trim(), DIBS_ACC_DBDEPO));
					dbGelen.setRcvSubAccIdOid(DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
					dbGelen.setSdrBankBranchCodeOid(DIBSUtil.call_GET_BANK_BRANCH(spin.getAsString(DIBSConstants.DB_GONDEREN_KATILIMCI_KODU_EMKT).trim(),
					        spin.getAsString(DIBSConstants.DB_GONDEREN_SUBE_KODU).trim()));
					dbGelen.setSdrBankCodeOid(DIBSUtil.call_GET_BANK(spin.getAsString(DIBSConstants.DB_GONDEREN_KATILIMCI_KODU_EMKT).trim(), "").getAsString("BANK_OID"));
					dbGelen.setDescription(spin.getAsString(DIBSConstants.DB_ACIKLAMA).trim());
					dbGelen.setMsgDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
					dbGelen.setState(DIBSConstants.DB_STATE_GIRIS);
					session.save(dbGelen);
					session.flush();
					if (!aktriste && spin.getSize("GONDEREN_LIST") > 0) {
						for (int i = 0; i < spin.getSize("GONDEREN_LIST"); i++) {
							DIBSHabrGenlDetail dbDetail = new DIBSHabrGenlDetail();
							String sdrInvName = spin.getAsString("GONDEREN_LIST", i, "GONDEREN_AD");
							String sdrTcknVkn = spin.getAsString("GONDEREN_LIST", i, "GONDEREN_KIMLIK_NO");
							dbDetail.setDepoDevirOid(dbGelen.getObjid());
							dbDetail.setEmktMasterOid(spin.getAsString("EMKT_GELEN_OBJID"));
							dbDetail.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
							dbDetail.setSdrInvName(sdrInvName);
							dbDetail.setSdrTcknVkn(sdrTcknVkn);
							session.save(dbDetail);
							session.flush();
						}
					}
					SP instruction = new SP();

					if (!(transferParameter.equals(DIBSConstants.DB_TRANSFER_PARAMETER_KENDI_KURUMUM_HARIC)
					        || transferParameter.equals(DIBSConstants.DB_TRANSFER_PARAMETER_TUMU))) {
						instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
						instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
						instruction.put("MKK_INST_MSG_SEQ_NO", spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX));
						instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
						instruction.put("MKK_INST_SEQ_NO", "1");
						instruction
								.put("MKK_INST_CODE_OID",
						                (DIBSUtil
												.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.DIBS_TRANSFER_GELEN_DEPO_DEVIR_TALIMATI_GIRIS))
														.getAsString("MKK_INST_CODE_OID"));
						instruction.put("MKK_INST_STATUS", ANLIK);
						instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
						instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
						instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
						instruction.put("MKK_INST_ADD_DEF_CODE_OID", DIBSUtil.call_GET_ADDITIONAL_DEF(DIBSConstants.DB_ADD_DEF_CODE));
						instruction.put("MKK_INST_AMOUNT", spin.getAsString(DIBSConstants.DB_MIKTAR));
						instruction.put("MKK_INST_REMAINDER", spin.getAsString(DIBSConstants.DB_MIKTAR));
						instruction.put("MKK_INST_FROM_MEMBER_OID", "");
						instruction.put("MKK_INST_TO_MEMBER_OID", rcvMbrSP.getAsString("MEMBER_OID"));
						instruction.put("MKK_INST_FROM_ACC_OID", "");
						instruction.put("MKK_INST_FROM_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
						instruction.put("MKK_INST_TO_ACC_OID", DIBSUtil.call_GET_ACCOUNT(rcvMbrSP.getAsString("MEMBER_ID"), DIBS_ACC_DBDEPO));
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
					if (transferParameter.equals(DIBSConstants.DB_TRANSFER_PARAMETER_HICBIRI)) {
						dbGelen.setState(DIBSConstants.DB_STATE_GIRIS);
					}
					else {
						if (transferParameter.equals(DIBSConstants.DB_TRANSFER_PARAMETER_KENDI_KURUMUM_HARIC)) {
							if (gonKatilimciKodu.equals(TAKASBANK_EFT_CODE)) {
								SP bankSp = new SP();
								bankSp.put("RCV_BANK_BRANCH_OID",
								        DIBSUtil.call_GET_BANK_BRANCH(alanKatilimciKodu, spin.getAsString(DIBSConstants.DB_ALAN_SUBE_KODU)));
								bankSp.put("SDR_BANK_CODE_OID", DIBSUtil.call_GET_BANK(gonKatilimciKodu, "").getAsString("BANK_OID"));
								bankSp.put("SDR_BANK_BRANCH_OID",
								        DIBSUtil.call_GET_BANK_BRANCH(gonKatilimciKodu, spin.getAsString(DIBSConstants.DB_GONDEREN_SUBE_KODU)));
								bankSp.setServiceName(MksServiceEnum.ACCOUNT_COMPARE_EMKT_BANK_BRANCH);
								bankSp = ServiceExecuter.execute(bankSp);
								if (bankSp.get("VALID").toBoolean()) {
									accError = true;
									SP receiverAccountSP = new SP();
									SP receiverAccountSPout = new SP();
									receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
									receiverAccountSP.put("MEMBER_ID", rcvMbrSP.getAsString("MEMBER_ID"));
									receiverAccountSP.put("ACC_NO", spin.getAsString(DIBSConstants.DB_ALICININ_HESAP_NUMARASI).trim());
									receiverAccountSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
									receiverAccountSP.put("MSG_TYPE", EMKT);
									receiverAccountSP.put("MSG_FUNCTION", DIBSConstants.DB_NEW_TRANS_INCOMING);
									receiverAccountSP.put("SEND_OR_RECEIVE", RECEIVER);
									try {
										receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
										receiverAccountSP.putAll(receiverAccountSPout);
									}
									catch (KSPException e) {
										MkkLogger.log(MkkLevel.WARN, null, e);
										dbGelen.setState(DIBSConstants.DB_STATE_GIRIS);
										accError = false;
									}
								}
							}
							else {
								SP bankSp = new SP();
								bankSp.put("RCV_BANK_BRANCH_OID",
								        DIBSUtil.call_GET_BANK_BRANCH(alanKatilimciKodu, spin.getAsString(DIBSConstants.DB_ALAN_SUBE_KODU)));
								bankSp.put("SDR_BANK_CODE", "0" + gonKatilimciKodu);
								bankSp.setServiceName(MksServiceEnum.ACCOUNT_COMPARE_EMKT_BANK_BRANCH);
								bankSp = ServiceExecuter.execute(bankSp);
								if (bankSp.get("VALID").toBoolean()) {
									accError = true;
									SP receiverAccountSP = new SP();
									SP receiverAccountSPout = new SP();
									receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
									receiverAccountSP.put("MEMBER_ID", rcvMbrSP.getAsString("MEMBER_ID"));
									receiverAccountSP.put("ACC_NO", spin.getAsString(DIBSConstants.DB_ALICININ_HESAP_NUMARASI).trim());
									receiverAccountSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
									receiverAccountSP.put("MSG_TYPE", EMKT);
									receiverAccountSP.put("MSG_FUNCTION", DIBSConstants.DB_NEW_TRANS_INCOMING);
									receiverAccountSP.put("SEND_OR_RECEIVE", RECEIVER);
									try {
										receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
										receiverAccountSP.putAll(receiverAccountSPout);
									}
									catch (KSPException e) {
										MkkLogger.log(MkkLevel.WARN, null, e);
										dbGelen.setState(DIBSConstants.DB_STATE_GIRIS);
										accError = false;
									}
								}
							}
						}
						else if (transferParameter.equals(DIBSConstants.DB_TRANSFER_PARAMETER_TUMU)) {
							accError = true;
							SP receiverAccountSP = new SP();
							SP receiverAccountSPout = new SP();
							receiverAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
							receiverAccountSP.put("MEMBER_ID", rcvMbrSP.getAsString("MEMBER_ID"));
							receiverAccountSP.put("ACC_NO", spin.getAsString(DIBSConstants.DB_ALICININ_HESAP_NUMARASI).trim());
							receiverAccountSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
							receiverAccountSP.put("MSG_TYPE", EMKT);
							receiverAccountSP.put("MSG_FUNCTION", DIBSConstants.DB_NEW_TRANS_INCOMING);
							receiverAccountSP.put("SEND_OR_RECEIVE", RECEIVER);
							try {
								receiverAccountSPout = ServiceExecuter.execute(receiverAccountSP);
								receiverAccountSP.putAll(receiverAccountSPout);
							}
							catch (KSPException e) {
								MkkLogger.log(MkkLevel.WARN, null, e);
								dbGelen.setState(DIBSConstants.DB_STATE_GIRIS);
								accError = false;
							}
						}
						if (accError) {// hatasiz
							instruction = new SP();
							instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
							instruction.put("MKK_INST_MSG_SEQ_NO", spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX));
							instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
							instruction.put("MKK_INST_SEQ_NO", "1");
							instruction.put("MKK_INST_CODE_OID",
							        (DIBSUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(DIBS_TRANSFER_GELEN_DEPO_DEVIR_TALIMATI_GIRIS))
											.getAsString("MKK_INST_CODE_OID"));
							instruction.put("MKK_INST_STATUS", ANLIK);
							instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
							instruction.put("MKK_INST_ADD_DEF_CODE_OID", DIBSUtil.call_GET_ADDITIONAL_DEF(DIBSConstants.DB_ADD_DEF_CODE));
							instruction.put("MKK_INST_AMOUNT", spin.getAsString(DIBSConstants.DB_MIKTAR));
							instruction.put("MKK_INST_REMAINDER", spin.getAsString(DIBSConstants.DB_MIKTAR));
							instruction.put("MKK_INST_FROM_MEMBER_OID", "");
							instruction.put("MKK_INST_TO_MEMBER_OID", rcvMbrSP.getAsString("MEMBER_OID"));
							instruction.put("MKK_INST_FROM_ACC_OID", "");
							instruction.put("MKK_INST_FROM_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
							instruction.put("MKK_INST_TO_ACC_OID", DIBSUtil.call_GET_ACCOUNT(rcvMbrSP.getAsString("MEMBER_ID"),
							        spin.getAsString(DIBSConstants.DB_ALICININ_HESAP_NUMARASI).trim()));
							instruction.put("MKK_INST_TO_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
							instruction.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_END_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_PIECED", HAYIR);
							instruction.put("MKK_INST_PRIORITY", DIBSConstants.MKK_INST_PRIORITY);
							instruction.put("MKK_INST_CSD_PRIORITY", DIBSConstants.MKK_INST_CSD_PRIORITY);
							ServiceExecuter.execute(instruction);
							dbGelen.setState(DIBSConstants.DB_STATE_ONAY);
						}
						else {
							instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
							instruction.put("MKK_INST_MSG_SEQ_NO", spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX));
							instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
							instruction.put("MKK_INST_SEQ_NO", "1");
							instruction.put("MKK_INST_CODE_OID",
							        (DIBSUtil
											.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.DIBS_TRANSFER_GELEN_DEPO_DEVIR_TALIMATI_GIRIS))
													.getAsString("MKK_INST_CODE_OID"));
							instruction.put("MKK_INST_STATUS", ANLIK);
							instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
							instruction.put("MKK_INST_ADD_DEF_CODE_OID", DIBSUtil.call_GET_ADDITIONAL_DEF(DIBSConstants.DB_ADD_DEF_CODE));
							instruction.put("MKK_INST_AMOUNT", spin.getAsString(DIBSConstants.DB_MIKTAR));
							instruction.put("MKK_INST_REMAINDER", spin.getAsString(DIBSConstants.DB_MIKTAR));
							instruction.put("MKK_INST_FROM_MEMBER_OID", "");
							instruction.put("MKK_INST_TO_MEMBER_OID", rcvMbrSP.getAsString("MEMBER_OID"));
							instruction.put("MKK_INST_FROM_ACC_OID", "");
							instruction.put("MKK_INST_FROM_SUB_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST));
							instruction.put("MKK_INST_TO_ACC_OID",
							        DIBSUtil.call_GET_ACCOUNT(rcvMbrSP.getAsString("MEMBER_ID"), DIBS_ACC_DBDEPO));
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
					}
					if (aktriste) {
						instruction = new SP();
						instruction.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
						instruction.put("MKK_INST_MSG_ID_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
						instruction.put("MKK_INST_MSG_SEQ_NO", spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX));
						instruction.put("MKK_INST_ID", HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID"));
						instruction.put("MKK_INST_SEQ_NO", "1");
						instruction.put("MKK_INST_CODE_OID",
						        (DIBSUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI))
										.getAsString("MKK_INST_CODE_OID"));
						instruction.put("MKK_INST_STATUS", ANLIK);
						instruction.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
						instruction.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
						instruction.put("MKK_INST_ISINMIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
						instruction.put("MKK_INST_ADD_DEF_CODE_OID", DIBSUtil.call_GET_ADDITIONAL_DEF(DIBSConstants.DB_ADD_DEF_CODE));
						instruction.put("MKK_INST_AMOUNT", new BigDecimal(spin.getAsString(DIBSConstants.DB_MIKTAR)));
						instruction.put("MKK_INST_REMAINDER", new BigDecimal(spin.getAsString(DIBSConstants.DB_MIKTAR)));
						instruction.put("MKK_INST_FROM_MEMBER_OID", rcvMbrSP.getAsString("MEMBER_OID"));
						instruction.put("MKK_INST_TO_MEMBER_OID", "");
						instruction.put("MKK_INST_FROM_ACC_OID", DIBSUtil.call_GET_ACCOUNT(rcvMbrSP.getAsString("MEMBER_ID"), DIBS_ACC_DBDEPO));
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
					session.update(dbGelen);
					session.flush();

					DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				}
			}
			if (!StringUtils.isEmpty(error)) {
				SP emktGidenSp = new SP();
				emktGidenSp.setServiceName(MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN);
				emktGidenSp.put("GONDEREN_SUBE_KODU", spin.getAsString("ALAN_SUBE_KODU"));
				emktGidenSp.put("ALAN_KATILIMCI_KODU", gonKatilimciKodu);
				emktGidenSp.put("ALAN_SUBE_KODU", spin.getAsString("GONDEREN_SUBE_KODU"));
				emktGidenSp.put("ONCELIK", "2");
				emktGidenSp.put("MESAJ_KODU", DIBSConstants.MESAJ_KODU_D06);
				emktGidenSp.put("MESAJ_OID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				emktGidenSp.put("SV_SOZLESME_NO", "");
				SP servisParametreSp = new SP();
				servisParametreSp.put("ISLEM_TURU", "D06");
				servisParametreSp.put("KIYMET_KODU", spin.getAsString("KIYMET_KODU"));
				servisParametreSp.put("MIKTAR", spin.getAsString("MIKTAR"));
				servisParametreSp.put("CIKIS_YAPILACAK_DEPO_KODU", spin.getAsString("GIRIS_YAPILACAK_DEPO_KODU"));
				servisParametreSp.put("GIRIS_YAPILACAK_DEPO_KODU", spin.getAsString("CIKIS_YAPILACAK_DEPO_KODU"));
				servisParametreSp.put("ACIKLAMA", "Açıklama: Şube Kodu Hatası.SN: " + spin.getAsString(DIBSConstants.DB_SORGU_NUMARASI));
				emktGidenSp.put("SERVIS_PARAMETRE", servisParametreSp);
				emktGidenSp.putAll(ServiceExecuter.executeInNewTx(emktGidenSp));

				if (spin.existsKey(DIBSConstants.DB_MESSAGE_ORDER_INDEX))
					orderIndex = spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX);
				else
					orderIndex = "1";

				DIBSUtil.call_NOTIFICATION(spin,
						orderIndex,
						error,
						"Sube kodu hatalı.");

				if (!StringUtils.equals(_0000_errorCode, error)) {
					if (error.equals(ErrorConstants.DB001_errorCode) && alanSubeKodu != null)
						throw new KSPException(error, "", new String[] { alanSubeKodu });
					else
						throw new KSPException(error, "");
				}
			}

			Query<?> query = session.createQuery("select eg from EMKTGelen eg where eg.objid = :objid ");
			query.setParameter("objid", spin.getAsString("EMKT_GELEN_OBJID"));
			EMKTGelen emktGelen = (EMKTGelen) query.list().get(0);
			notif.putAll(spin);
			notif.put("GONDEREN_BANKA_KODU", spin.getAsString(DIBSConstants.DB_GONDEREN_KATILIMCI_KODU_EMKT));
			notif.put("GONDEREN_SUBE_KODU", spin.getAsString(DIBSConstants.DB_GONDEREN_SUBE_KODU));
			notif.put("SORGU_NUMARASI", emktGelen.getSorguNumarasi());
			notif.put("ONCELIK", emktGelen.getOncelik());
			notif.put("GIRIS_ZAMANI", null != emktGelen.getGirisZamani() ? emktGelen.getGirisZamani() : "");
			notif.put("ISLEM_ZAMANI", null != emktGelen.getIslemZamani() ? emktGelen.getIslemZamani() : "");
			notif.put("HESAP_NO", accError ? spin.getAsString(DIBSConstants.DB_ALICININ_HESAP_NUMARASI).trim() : DIBS_ACC_DBDEPO);
			notif.put("ISIN", spin.getAsString(DIBSConstants.DB_KIYMET_KODU));
			notif.put("MIKTAR", spin.getAsString(DIBSConstants.DB_MIKTAR));
			notif.put("CIKAN_DEPO_KODU", spin.getAsString(DIBSConstants.DB_CIKIS_YAPILACAK_DEPO_KODU).trim());
			notif.put("GIREN_DEPO_KODU", spin.getAsString(DIBSConstants.DB_GIRIS_YAPILACAK_DEPO_KODU).trim());
			notif.put("ACIKLAMA", spin.getAsString(DIBSConstants.DB_ACIKLAMA).trim());
			notif.put("ALS_TRH", StringUtils.isNotBlank(spin.getAsString(DIBSConstants.DB_ALIS_TARIHI))
			        ? new MKKDateTime(MKKDateTimeUtil.formatDIBSDateEMKT(spin.getAsString(DIBSConstants.DB_ALIS_TARIHI))).toString()
			        : "");
			notif.put("ALIS_BEDELI", spin.getAsString(DIBSConstants.DB_ALIS_BEDELI));
			notif.put("ALICI_HESAP_NO", spin.getAsString(DIBSConstants.DB_ALICININ_HESAP_NUMARASI).trim());
			notif.remove("MSG_FUNCTION_OID");
			notif.put("PURPOSE", DIBSConstants.PURPOSE_DIBS_INCOMING_DEPOT_TRANSFER);
			DIBSUtil.call_NOTIFICATION(notif, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (KSPException e) {
			if (spin.existsKey(DIBSConstants.DB_MESSAGE_ORDER_INDEX))
				orderIndex = spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX);
			else
				orderIndex = "1";
			DIBSUtil.call_NOTIFICATION(spin,
					orderIndex,
					e.getCode(),
					e.getMessage());
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		spOut.put(DIBSConstants.DB_MESSAGE_MESSAGE_OID, spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
		return spOut;
	}
}