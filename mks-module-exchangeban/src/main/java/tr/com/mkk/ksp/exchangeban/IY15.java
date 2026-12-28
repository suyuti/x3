package tr.com.mkk.ksp.exchangeban;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping;
import tr.com.mkk.ksp.exchangeban.orm.ExchBannedSecadddef;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mdemir
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.ExchangeBan)
public class IY15 implements ExchangeBanConstants, KSPConstants, ErrorConstants {

	/**
	 * İşlem yasağı kaldırma onaylama işlemleri yapılır
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_APPROVE)
	public SP removeExchangeBanApprove(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		SP vobControlSP = new SP();
		String tcKimlikNoInv = "";
		String titleInv = "";
		String firstName = "";
		String lastName = "";
		String orderIndex = "";
		String regNo = "";
		String isin = "";
		SP invSp = null;
		ExchangeBan exchBan = null;
		boolean iy16Batch= spIn.existsKey("IY16_BATCH");
		try {

			session = HibernateUtil.getSession();

			orderIndex = spIn.existsKey("ORDER_INDEX") ? spIn.getAsString("ORDER_INDEX") : "1";
			SP spMessage = new SP();
			spMessage.put("MESSAGE_ID", spIn.getAsString("MESSAGE_ID"));
			spMessage.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
			spMessage.put("SENDER_TYPE", spIn.getAsString("SENDER_TYPE"));
			spMessage.put("MSG_FUNCTION", spIn.getAsString("MSG_FUNCTION"));
			spMessage.put(MESSAGE_PARAM_MSG_FUNCTION_OID, spIn.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			spMessage.put("RECEIVER", spIn.getAsString("RECEIVER"));
			spMessage.put("SENDER", spIn.getAsString("SENDER"));
			spMessage.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
			spMessage.put("PREPARATION_DATE", spIn.getAsString("PREPARATION_DATE"));
			spMessage.put(MESSAGE_TYPE_CODE, spIn.getAsString(MESSAGE_TYPE_CODE));
			spMessage.put(MESSAGE_PURPOSE, spIn.getAsString(MESSAGE_PURPOSE));

			String msgIdOid = spIn.getAsString(MESSAGE_MESSAGE_OID);
			String userCode = spIn.getAsString(MESSAGE_SENDER_USER);

			for (int i = 0; i < spIn.getSize("EXCH_BAN_UPDATE_LIST"); i++) {

				String exchBanUpdateOid = spIn.getAsString("EXCH_BAN_UPDATE_LIST", i, "EXCH_BAN_UPDATE_OID");

				ExchangeBanUpdate exchBanUpdate = ExchangeBanUtil.getExchBanUpdate(exchBanUpdateOid);

				if (null == exchBanUpdate)
					throw new KSPException(IY011_errorCode, "Onayda bekleyen kayıt geçerli olmalıdır.");

				regNo = (null != exchBanUpdate.getRegNoOid())
						? ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchBanUpdate.getRegNoOid()).getAsString("REG_NO") : ""; // sicil
																																			// numarası
				String banBalTransTypeCode = exchBanUpdate.getBanCancelTransType().getBanBalanceTransTypeCode(); // Bakiye
																													// işlem
																													// seçeneği

				if (null != exchBanUpdate.getIsinMicOid()) {

					SP isinMicSP = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchBanUpdate.getIsinMicOid());

					if (isinMicSP.isEmpty())
						throw new KSPException(ErrorConstants.H010_errorCode, "isin + mic sistemde tanımlı olmalıdır.");

					isin = isinMicSP.getAsString(ISIN);
				}

				String title = (null != exchBanUpdate.getTitle()) ? exchBanUpdate.getTitle() : ""; // Ünvan
				String mernis = (null != exchBanUpdate.getMernis()) ? exchBanUpdate.getMernis() : ""; // TC
																										// Kimlik
																										// No

				// --------------------------------------------------------------------------
				// iii.
				// sicil numarası iletilmişse sicil numarası sistemde tanımlı
				// olmalıdır
				// --------------------------------------------------------------------------
				exchBanUpdate.setOpStat(BAN_OP_STAT_KALDIRMA_ONAY);
				exchBanUpdate.setApproveCancelMsgIdOid(msgIdOid);
				session.update(exchBanUpdate);
				exchBan = ExchangeBanUtil.getExchBan(exchBanUpdate.getBanNoOid());
				int fieldSeqNo = 0;
				ExchBanLogFieldMapping exchBanLogFieldMapping;	
				spIn.put("BAN_END_DATE", exchBan.getBanEndDate());

				
				if (!"".equals(regNo)) {
					invSp = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNO(regNo);

					if (invSp.isEmpty())
						throw new KSPException(ErrorConstants.Y017_errorCode, "yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");

					// Bos MERNIS icin 0 geliyor
					tcKimlikNoInv = !invSp.getAsStringNotFound("MERNIS").equals("0") ? invSp.getAsStringNotFound("MERNIS") : "";
					titleInv = null != invSp.get(TITLE).toString() ? invSp.getAsString(TITLE) : "";
					firstName = null != invSp.get(FIRST_NAME).toString() ? invSp.getAsString(FIRST_NAME) : "";
					lastName = null != invSp.get(LAST_NAME).toString() ? invSp.getAsString(LAST_NAME) : "";
					spIn.put(FIRST_NAME, firstName);
					spIn.put(LAST_NAME, lastName);
					spIn.put(TITLE, titleInv);
					 
					// ---------------------------------------------------------------------
					// v.
					// Yatırımcı sicil numarası T.C. Kimlik numarasına ait
					// olmalıdır.
					// ---------------------------------------------------------------------
					if (!mernis.equals(tcKimlikNoInv))
						throw new KSPException(ErrorConstants.Y074_errorCode, "Yatırımcı sicil numarası T.C. Kimlik numarasına ait olmalıdır.");

					// ----------------------------------------------------------
					// vi.
					// Unvan bilgisi yatırımcı sicil numarasına ait olmalıdır.
					// ----------------------------------------------------------
					if (!title.equals(titleInv))
						throw new KSPException(ErrorConstants.Y075_errorCode, "Unvan bilgisi yatırımcı sicil numarasına ait olmalıdır.");
				}

				

				// ------------------------------------------------------------------------------------------
				// Değişen alanlar için loglama yapar ve EXCHANGE_BANS
				// tablosundaki değerlerini günceller
				// ------------------------------------------------------------------------------------------
				
				if (!StringUtils.equals(exchBan.getCmbBanAbolNo(), exchBanUpdate.getCmbBanAbolNo())) {
					exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + CMB_BAN_ABOL_NO);
					ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
							exchBan.getCmbBanAbolNo(), exchBanUpdate.getCmbBanAbolNo());
					exchBan.setCmbBanAbolNo(exchBanUpdate.getCmbBanAbolNo());
					fieldSeqNo++;
				}

				if (!StringUtils.equals(exchBan.getCourtAdjNo(), exchBanUpdate.getCourtAdjNo())) {
					exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + COURT_ADJ_NO);
					ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
							exchBan.getCourtAdjNo(), exchBanUpdate.getCourtAdjNo());
					exchBan.setCourtAdjNo(exchBanUpdate.getCourtAdjNo());
					fieldSeqNo++;
				}

				if (!StringUtils.equals(exchBan.getCourtName(), exchBanUpdate.getCourtName())) {
					exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + COURT_NAME);
					ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
							exchBan.getCourtName(), exchBanUpdate.getCourtName());
					exchBan.setCourtName(exchBanUpdate.getCourtName());
					fieldSeqNo++;
				}

				String exchBanBanCancelDesc = null != exchBan.getBanCancelType() ? exchBan.getBanCancelType().getBanCancelDesc() : "";
				String exchBanUpdateBanCancelDesc = null != exchBanUpdate.getBanCancelType() ? exchBanUpdate.getBanCancelType().getBanCancelDesc()
						: "";

				if (!StringUtils.equals(exchBanBanCancelDesc, exchBanUpdateBanCancelDesc)) {
					exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + BAN_CANCEL_TYPE_DESC);
					ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo), exchBanBanCancelDesc,
							exchBanUpdateBanCancelDesc);
					exchBan.setBanCancelType(exchBanUpdate.getBanCancelType());
					fieldSeqNo++;
				}

				String exchBanBanCancelTransTypeDesc = null != exchBan.getBanCancelTransType()
						? exchBan.getBanCancelTransType().getBanBalanceTransTypeDesc() : "";
				String exchBanUpdateBanCancelTransTypeDesc = null != exchBanUpdate.getBanCancelTransType()
						? exchBanUpdate.getBanCancelTransType().getBanBalanceTransTypeDesc() : "";

				if (!StringUtils.equals(exchBanBanCancelTransTypeDesc, exchBanUpdateBanCancelTransTypeDesc)) {
					exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + BAN_CANCEL_BAL_TRANS_TYPE_DESC);
					ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
							exchBanBanCancelTransTypeDesc, exchBanUpdateBanCancelTransTypeDesc);
					exchBan.setBanCancelTransType(exchBanUpdate.getBanCancelTransType());
					fieldSeqNo++;
				}

				if (!StringUtils.equals(exchBan.getBanCancelDesc(), exchBanUpdate.getBanCancelDescription())) {
					exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + BAN_CANCEL_DESC);
					ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
							exchBan.getBanCancelDesc(), exchBanUpdate.getBanCancelDescription());
					exchBan.setBanCancelDesc(exchBanUpdate.getBanCancelDescription());
					fieldSeqNo++;
				}

				exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + BAN_OP_STAT);
				ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo), exchBan.getBanOpStat(),
						BAN_EXCHANGE_STATUE_YASAKSIZ);
				fieldSeqNo++;
				exchBan.setBanOpStat(BAN_EXCHANGE_STATUE_YASAKSIZ);

				exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + OP_STAT);
				ExchangeBanUtil.insertExchangeBanLog(exchBan, msgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo), exchBan.getOpStat(),
						BAN_OP_STAT_KALDIRMA_ONAY);
				fieldSeqNo++;
				exchBan.setOpStat(BAN_OP_STAT_KALDIRMA_ONAY);
				session.update(exchBan);

				String regNoOid = (null != exchBan.getRegNoOid()) ? exchBan.getRegNoOid() : ""; // sicil
																								// no
																								// oid
				SP spNotif = new SP();
				int notifIdx = 0; // Bildirim için kullanılan index

				// --------------------------------------------------------------------------------------
				// Aktif statüde başka yasak kaydı yoksa INVESTORS daki sicil
				// durumu aktif hale getirilir.
				// --------------------------------------------------------------------------------------
				boolean activeExchBanStat = ExchangeBanUtil.hasActiveExchBan(exchBan.getObjid(), regNoOid, "", "", "", "");

				if (!activeExchBanStat) {
					ExchangeBanUtil.call_ACCOUNT_UPDATE_INVESTOR(regNo, AKTIF);
					// Yasak koyma ve kaldırma işlemlerinde sicile ait
					// hesaplardan VOB = Evet olan hesap var ise, sicil
					// değişikliğinin TVS'ye bildirilmesi için
					vobControlSP.setServiceName(MksServiceEnum.SERVICE_EXCHANGEBAN_IS_REGISTER_VOB_YES);
					vobControlSP.put("REG_NO", regNo);
					vobControlSP.putAll(spIn);
					ServiceExecuter.execute(vobControlSP);
				}

				session.flush();
				if (!"".equals(regNoOid)) {
					// --------------------------------------------------------------------------------------
					// İlgili yasak kaydına ait tüm ektanım referansları alınır
					// (intifalı olanlar da dahil)
					// --------------------------------------------------------------------------------------
					Iterator itSecaddDef = exchBan.getExchBannedSecadddefs().iterator();
					ExchBannedSecadddef exchBannedSecaadddef;
					String banRefNo;

					while (itSecaddDef.hasNext()) {

						exchBannedSecaadddef = (ExchBannedSecadddef) itSecaddDef.next();
						banRefNo = exchBannedSecaadddef.getAddDefRefNo();

						MkkLogger.log(MkkLevel.INFO,
								"Yatırımcının " + banRefNo + " referans nolu ektanıma ait bakiyelerini çekme işlemine başlandı...");
						// -------------------------------------------------------------------------------------------------------------------------------------------
						// Ek tanım referansına ait bakiye çekme işleminde
						// performans kaybı yaşanmaması için işlem yasağı girişi
						// yapılan tarih kriteri eklenmiştir.
						// İşlem yasağı giriş tarihine eşit veya daha ileriki
						// bakiyeler döndürülür.
						// -------------------------------------------------------------------------------------------------------------------------------------------
						SP spBalance = ExchangeBanUtil.call_GET_BALANCE_BY_BAN_REF_NO(banRefNo, exchBannedSecaadddef.getExchangeBan().getOpDate());
						MkkLogger.log(MkkLevel.INFO,
								"Yatırımcının " + banRefNo + " referans nolu ektanıma ait bakiyelerini çekme işlemi tamamlandı... Toplam: "
										+ spBalance.getSize(BALANCE) + " bakiye ");

						String balMic, balIsin, balAddDefCode, balAddDefCodeOid, balSubAccCode, balSubAccCodeOid;
						String balIsinMicOid, balAmount, balMbrId, balMbrOid, balAccNo, balAccOid;
						SP spControlAddDef = new SP(); // çağrılan her alt hesap
														// gruplarında ek tanım
														// dönüşümü öncesi
														// kontroller için
														// kullanıldı.

						for (int j = 0; j < spBalance.getSize(BALANCE); j++) {

							balMic = spBalance.getAsString(BALANCE, j, MIC);
							balIsin = spBalance.getAsString(BALANCE, j, ISIN);
							balAddDefCode = spBalance.getAsString(BALANCE, j, ADD_DEF_CODE);
							balAddDefCodeOid = spBalance.getAsString(BALANCE, j, ADD_DEF_CODE_OBJID);
							balSubAccCode = spBalance.getAsString(BALANCE, j, SUB_ACC_CODE);
							balSubAccCodeOid = spBalance.getAsString(BALANCE, j, SUB_ACC_CODE_OBJID);
							balMbrId = spBalance.getAsString(BALANCE, j, MBR_ID);
							balMbrOid = spBalance.getAsString(BALANCE, j, PARAM_KEY_MBR_OBJID);
							balAccNo = spBalance.getAsString(BALANCE, j, ACC_NO);
							balAccOid = spBalance.getAsString(BALANCE, j, PARAM_KEY_ACC_OBJID);
							balIsinMicOid = spBalance.getAsString(BALANCE, j, ISIN_MIC_OBJID);
							balAmount = spBalance.getAsString(BALANCE, j, BALANCE);
							MkkLogger.log(MkkLevel.INFO,
									j + 1 + ". bakiye için Üye: " + balMbrId + " / Hesap: " + balAccNo + " / Alt Hesap: " + balSubAccCode + " / Mic: "
											+ balMic + " / Isin: " + balIsin + " / Ek tanım: " + balAddDefCode + " / Bakiye: " + balAmount);

							spControlAddDef.put(BAN_BAL_TRANS_TYPE_CODE, banBalTransTypeCode);
							spControlAddDef.put(MSG_ID_OID, msgIdOid);
							spControlAddDef.put(SENDER, userCode);
							spControlAddDef.put(ADD_DEF_CODE, balAddDefCode);
							spControlAddDef.put(ADD_DEF_CODE_OBJID, balAddDefCodeOid);
							spControlAddDef.put(MBR_ID, balMbrId);
							spControlAddDef.put(PARAM_KEY_MBR_OBJID, balMbrOid);
							spControlAddDef.put(ACC_NO, balAccNo);
							spControlAddDef.put(PARAM_KEY_ACC_OBJID, balAccOid);
							spControlAddDef.put(SUB_ACC_CODE, balSubAccCode);
							spControlAddDef.put(SUB_ACC_CODE_OBJID, balSubAccCodeOid);
							spControlAddDef.put(MIC, balMic);
							spControlAddDef.put(ISIN, balIsin);
							spControlAddDef.put(ISIN_MIC_OID, balIsinMicOid);
							spControlAddDef.put(BALANCE, balAmount);
							spControlAddDef.put(PARAM_KEY_BAN_REF_NO, banRefNo);
							spControlAddDef.put(REGISTRY_NO, regNo);
							spControlAddDef.put(TITLE, titleInv);
							spControlAddDef.put(FIRST_NAME, firstName);
							spControlAddDef.put(LAST_NAME, lastName);
							if (iy16Batch) {
								SP control = new SP();
								control.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
								control.put(ISIN_MIC_OID, balIsinMicOid);
								control = ServiceExecuter.execute(control);

								if (StringUtils.equals(banBalTransTypeCode, BAL_TRANS_TYPE_CODE_HALKA_KAPALI_YAP)
										&& (StringUtils.equals(SECURITY_CLASS_CODE_VARANT, control.getAsString("SEC_CLASS_CODE")) || StringUtils
												.equals(SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU, control.getAsString("SEC_CLASS_CODE")))) {
									spControlAddDef.put(BAN_BAL_TRANS_TYPE_CODE, BAL_TRANS_TYPE_CODE_HALKA_ACIK_YAP);
								}
								else if (StringUtils.equals(banBalTransTypeCode, BAL_TRANS_TYPE_CODE_HALKA_ACIK_YAP)
										&& (StringUtils.equals(SECURITY_CLASS_CODE_HS, control.getAsString("SEC_CLASS_CODE"))
												|| StringUtils.equals(SECURITY_CLASS_CODE_HAKLAR, control.getAsString("SEC_CLASS_CODE")))) {
									spControlAddDef.put(BAN_BAL_TRANS_TYPE_CODE, BAL_TRANS_TYPE_CODE_HALKA_KAPALI_YAP);
								}
							}

							SP spTransNotif = controlAndTransformAddDefCode(exchBan, spMessage, spControlAddDef);

							for (int t = 0; t < spTransNotif.getSize(BALANCE); t++) {
								spNotif.put(BALANCE, notifIdx, MBR_ID, spTransNotif.getAsString(BALANCE, t, MBR_ID));
								spNotif.put(BALANCE, notifIdx, ACC_NO, spTransNotif.getAsString(BALANCE, t, ACC_NO));
								spNotif.put(BALANCE, notifIdx, SUB_ACC_CODE, spTransNotif.getAsString(BALANCE, t, SUB_ACC_CODE));
								spNotif.put(BALANCE, notifIdx, MIC, spTransNotif.getAsString(BALANCE, t, MIC));
								spNotif.put(BALANCE, notifIdx, ISIN, spTransNotif.getAsString(BALANCE, t, ISIN));
								spNotif.put(BALANCE, notifIdx, ADD_DEF_CODE, spTransNotif.getAsString(BALANCE, t, ADD_DEF_CODE));
								spNotif.put(BALANCE, notifIdx, BALANCE, spTransNotif.getAsString(BALANCE, t, BALANCE));
								spNotif.put(BALANCE, notifIdx, NEW_ADD_DEF_CODE, spTransNotif.getAsString(BALANCE, t, NEW_ADD_DEF_CODE));

								if (spNotif.existsKey(BALANCE, t, "PL_DETAIL"))
									spNotif.put(BALANCE, notifIdx, "PL_DETAIL", spTransNotif.get(BALANCE, t, "PL_DETAIL").toSP());

								if (spNotif.existsKey(BALANCE, t, "HC_DETAIL"))
									spNotif.put(BALANCE, notifIdx, "HC_DETAIL", spTransNotif.get(BALANCE, t, "HC_DETAIL").toSP());

								notifIdx++;
							}

							spControlAddDef.clear();
						}
						HibernateUtil.evict(exchBannedSecaadddef);
					}
				}

				session.flush();

				// ------------------------------------
				// Bildirim burada yapılıyor
				// ------------------------------------
				if (spNotif.getSize(BALANCE) > 0)  {
					SP spNotifDet = new SP();

					for (int j = 0; j < spNotif.getSize(BALANCE); j++) {

						spNotifDet.putAll(spMessage);
						spNotifDet.put(MBR_ID, spNotif.getAsString(BALANCE, j, MBR_ID));
						spNotifDet.put(ACC_NO, spNotif.getAsString(BALANCE, j, ACC_NO));
						spNotifDet.put(SUB_ACC_CODE, spNotif.getAsString(BALANCE, j, SUB_ACC_CODE));
						spNotifDet.put(MIC, spNotif.getAsString(BALANCE, j, MIC));
						spNotifDet.put(ISIN, spNotif.getAsString(BALANCE, j, ISIN));
						spNotifDet.put(ADD_DEF_CODE, spNotif.getAsString(BALANCE, j, ADD_DEF_CODE));
						spNotifDet.put(BALANCE, spNotif.getAsString(BALANCE, j, BALANCE));
						spNotifDet.put(NEW_ADD_DEF_CODE, spNotif.getAsString(BALANCE, j, NEW_ADD_DEF_CODE));

						if (spNotif.existsKey(BALANCE, j, "PL_DETAIL")) {
							SP spDet = spNotif.get(BALANCE, j, "PL_DETAIL").toSP();
							spNotifDet.put("PL_SENDER_MEMBER", spDet.getAsString("PL_SENDER_MEMBER"));
							spNotifDet.put("PL_SENDER_ACCOUNT", spDet.getAsString("PL_SENDER_ACCOUNT"));
							spNotifDet.put("PL_SENDER_SUBACCOUNT", spDet.getAsString("PL_SENDER_SUBACCOUNT"));
							spNotifDet.put("PL_RECEIVER_MEMBER", spDet.getAsString("PL_RECEIVER_MEMBER"));
							spNotifDet.put("PL_RECEIVER_ACCOUNT", spDet.getAsString("PL_RECEIVER_ACCOUNT"));
							spNotifDet.put("PL_RECEIVER_SUBACCOUNT", spDet.getAsString("PL_RECEIVER_SUBACCOUNT"));
							spNotifDet.put("PL_CONTRACT_NO", spDet.getAsString("PL_CONTRACT_NO"));
							spNotifDet.put("PL_REASON", spDet.getAsString("PL_REASON"));
						}
						else if (spNotif.existsKey(BALANCE, j, "HC_DETAIL")) {
							SP spDet = spNotif.get(BALANCE, j, "HC_DETAIL").toSP();
							spNotifDet.put("HC_SENDER_MEMBER", spDet.getAsString("HC_SENDER_MEMBER"));
							spNotifDet.put("HC_SENDER_ACCOUNT", spDet.getAsString("HC_SENDER_ACCOUNT"));
							spNotifDet.put("HC_SENDER_SUBACCOUNT", spDet.getAsString("HC_SENDER_SUBACCOUNT"));
							spNotifDet.put("HC_INV_REG_NO", spDet.getAsString("HC_INV_REG_NO"));
						}
						ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifDet, Integer.toString(j + 1), ErrorConstants._0000_errorCode,
								NOTIFY_SUCCESS_MESSAGE);
						spNotifDet.clear();
					}
				}

				// Yasak Koyulan sicile ait bilgiler, SPK'ya bildirilmek için
				// aşağıdaki bildirim atırlır.
				if (!BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())
						&& !BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())) {
					Investor investor = null;
					if (!regNoOid.equals("")) {
						Query<?> query = session.createQuery("select i from Investor i where i.objid=:objid");
						query.setParameter("objid", regNoOid);
						investor = (Investor) query.list().get(0);
					}

					SP spNotifSPK = new SP();
					spNotifSPK.putAll(spMessage);

					if (spNotifSPK.existsKey(MESSAGE_PARAM_MSG_FUNCTION_OID))
						spNotifSPK.remove(MESSAGE_PARAM_MSG_FUNCTION_OID);

					String continueBan = ExchangeBanConstants.YOK;
					String sqlText = "select eb from ExchangeBan eb " +
							"where eb.banOpStat = '" + BAN_EXCHANGE_STATUE_YASAKLI + "' " +
							"and eb.opStat = '" + OP_STAT_APPROVE + "' " +
							"and ( eb.banEndDate > TO_DATE('" + new MKKDateTime(true).toDateString() + "','YYYYMMDD') or eb.banEndDate is null ) ";

					if (exchBan.getRegNoOid() != null) {
						sqlText = sqlText + "and eb.regNoOid = '" + exchBan.getRegNoOid() + "' ";
					}
					else if (exchBan.getMernis() != null) {
						sqlText = sqlText + "and eb.mernis = '" + exchBan.getMernis() + "' ";
					}
					else if (exchBan.getTaxNo() != null) {
						sqlText = sqlText + "and eb.taxNo = '" + exchBan.getTaxNo() + "' ";
					}
					else {
						sqlText = "";
					}

					if ((!sqlText.equals("")) && session.createQuery(sqlText).iterate().hasNext()) {
						continueBan = ExchangeBanConstants.VAR;
					}

					if (investor != null) {
						spNotifSPK.put(REGISTRY_NO, investor.getRegistryNo());
						spNotifSPK.put("TCKN", investor.getMernis());
						spNotifSPK.put(FIRST_NAME, investor.getFirstName());
						spNotifSPK.put(LAST_NAME, investor.getLastName());
						spNotifSPK.put(TITLE, investor.getTitle());
						spNotifSPK.put("MOTHER_NAME", investor.getMotherName());
						spNotifSPK.put("FATHER_NAME", investor.getFatherName());
						spNotifSPK.put("BIRTH_DATE", investor.getBirthDate());
						spNotifSPK.put("BIRTH_PLACE", investor.getBirthPlace());
						spNotifSPK.put("TAX_NO", investor.getTaxNo());
						spNotifSPK.put("CMB_BAN_ADJ_NO", exchBan.getCmbBanAdjNo());
						spNotifSPK.put("ISIN", isin);
						spNotifSPK.put("BAN_START_DATE", exchBan.getBanStartDate());
						spNotifSPK.put("BAN_END_DATE", exchBan.getBanEndDate());
						spNotifSPK.put("CONTINUING_BAN", continueBan);
					}
					else {
						spNotifSPK.put(REGISTRY_NO, regNo);
						spNotifSPK.put("TCKN", mernis);
						spNotifSPK.put(FIRST_NAME, exchBan.getFirstName());
						spNotifSPK.put(LAST_NAME, exchBan.getLastName());
						spNotifSPK.put(TITLE, exchBan.getTitle());
						spNotifSPK.put("MOTHER_NAME", exchBan.getMotherName());
						spNotifSPK.put("FATHER_NAME", exchBan.getFatherName());
						spNotifSPK.put("BIRTH_DATE", exchBan.getBirthDate());
						spNotifSPK.put("BIRTH_PLACE", "");
						spNotifSPK.put("TAX_NO", exchBan.getTaxNo());
						spNotifSPK.put("CMB_BAN_ADJ_NO", exchBan.getCmbBanAdjNo());
						spNotifSPK.put("ISIN", isin);
						spNotifSPK.put("BAN_START_DATE", exchBan.getBanStartDate());
						spNotifSPK.put("BAN_END_DATE", exchBan.getBanEndDate());
						spNotifSPK.put("CONTINUING_BAN", continueBan);
					}

					spNotifSPK.put(MESSAGE_PURPOSE, ExchangeBanConstants.PURPOSE_EXCH_BAN_REMOVE_NOTIF_FOR_SPK);
					ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifSPK, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);

					if (iy16Batch) {
						if (spNotifSPK.existsKey(MESSAGE_PARAM_MSG_FUNCTION_OID))
							spNotifSPK.remove(MESSAGE_PARAM_MSG_FUNCTION_OID);
						
						spNotifSPK.put(MESSAGE_TYPE_CODE, BATCH_MSG_TYPE);
						spNotifSPK.put(MESSAGE_PURPOSE, PURPOSE_XB_EXCH_BAN_REMOVE);
						ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifSPK, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
					}
				}
			}
		}
		catch (Exception e) {
			KSPException kex = new KSPException(e);

			if (iy16Batch) {
				SP iy16BatchSP = new SP();
				iy16BatchSP.putAll(spIn);
				if (iy16BatchSP.existsKey(MESSAGE_PARAM_MSG_FUNCTION_OID))
					iy16BatchSP.remove(MESSAGE_PARAM_MSG_FUNCTION_OID);

				iy16BatchSP.put(MESSAGE_TYPE_CODE, BATCH_MSG_TYPE);
				iy16BatchSP.put(MESSAGE_PURPOSE, PURPOSE_XB_EXCH_BAN_REMOVE);
				iy16BatchSP.put(KSP_EXCEPTION_ERROR_DETAILS, kex.getMessage());

				ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(iy16BatchSP, orderIndex, kex.getCode(), kex.getMessage());
			}
			else
				ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, orderIndex, kex.getCode(), kex.getMessage());
			
			ExceptionHandler.throwException(e);
		} 
		return spOut;
	}

	private static SP controlT073(String newAddDef, String oldAddDef, SP spNotifDet) throws KSPException {
		SP oadDefSP = null;
		SP nadDefSP = null;
		SP rightUsing = null;
		SP spResult = new SP();
		try {
			String balIsin = spNotifDet.getAsString("ISIN");
			String balMic = spNotifDet.getAsString("MIC");
			oadDefSP = ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF(oldAddDef, "");
			nadDefSP = ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF(newAddDef, "");
			StringBuilder islemTipi = new StringBuilder();
			HashMap islemTipiMap = new HashMap();

			spNotifDet.put(KSP_EXCEPTION_ERROR_CODE, ErrorConstants.T073_errorCode);
			spNotifDet.put(KSP_EXCEPTION_ERROR_DESC,
					"Dönüşüm yapılan ek tanımın halka açık kapalı kısmı 'kapalı', yeni ek tanım kodu açık ve ilgili ISIN için dönüşüm tarihi, hak kullanım işlem tarihinden büyük olmalıdır");
			spNotifDet.put(MESSAGE_PARAM_MSG_FUNCTION_OID, ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(ExchangeBanConstants.PURPOSE_REMOVE_IY_ERROR_PURPOSE).getAsString("MSG_FUNC_OID"));

			spNotifDet.put("MSG_FUNCTION", ExchangeBanConstants.PURPOSE_REMOVE_IY_ERROR_PURPOSE);
			if (!oadDefSP.isEmpty() && oadDefSP.existsKey("IS_OPEN") && oadDefSP.getAsString("IS_OPEN").equals("N")) {
				if (!nadDefSP.isEmpty() && nadDefSP.existsKey("IS_OPEN") && nadDefSP.getAsString("IS_OPEN").equals("Y")) {
					// (RU_EXIST == 1) ise vardır. (RU_EXIST == 0) ise yoktur.
					rightUsing = ExchangeBanUtil.isRuExistsAtDateForIsin(ExchangeBanUtil._getDefinedIsinMicByIsinAndMic(balIsin, balMic).getObjid(),
							new MKKDateTime(true));
					if (rightUsing.getAsString("RU_EXIST").equals("1")) {
						spResult.put("ERROR_T073", true);
						MkkLogger.log(MkkLevel.INFO, "******T073 HATA KONTROL  ******** ");
						for (int k = 0; k < rightUsing.getSize("RU_INFO_LIST"); k++) {
							String infoOid = rightUsing.getAsString("RU_INFO_LIST", k, "RU_INFOS_OID");
							List keyList = ExchangeBanUtil.getRuByInfoOid(infoOid);
							if (keyList.size() > 0) {
								for (int m = 0; m < keyList.size(); m++) {
									String key = (String) keyList.get(m);
									if (!islemTipiMap.containsKey(key)) {
										if (StringUtils.equals(key, KSPConstants.RU_OPCODE_BEDELLI)) {
											islemTipi.append("Bedelli ");
										}
										else if (StringUtils.equals(key, KSPConstants.RU_OPCODE_BEDELSIZ)) {
											islemTipi.append("Bedelsiz ");
										}
										else if (StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_MAHSUP)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_BRUT)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_NET)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_FARK)) {
											islemTipi.append("Temettü ");
										}
										else if (StringUtils.equals(key, KSPConstants.RU_OPCODE_AZALTIM)) {
											islemTipi.append("Sermaye Azaltım ");
										}
										islemTipiMap.put(key, "");
									}
								}
								spNotifDet.put("KAYIT_TARIHI", rightUsing.getAsString("RU_INFO_LIST", k, "CAP_INC_DATE"));
								spNotifDet.put("ISLEM_TARIHI", rightUsing.getAsString("RU_INFO_LIST", k, "TRANS_DATE"));
							}
						}
						spNotifDet.put("ISLEM_TIPI", islemTipi.toString());
						ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifDet, Integer.toString(1), ErrorConstants._0000_errorCode,
								NOTIFY_SUCCESS_MESSAGE);

						// throw new
						// KSPException(ErrorConstants.T073_errorCode,"Dönüşüm
						// yapılan ek tanımın halka açık kapalı kısmı 'kapalı',
						// yeni ek tanım kodu açık ve ilgili ISIN için dönüşüm
						// tarihi, hak kullanım işlem tarihinden büyük
						// olmalıdır");
					}
				}
			}
			else if (!oadDefSP.isEmpty() && oadDefSP.existsKey("IS_OPEN") && oadDefSP.getAsString("IS_OPEN").equals("Y")) {
				if (!nadDefSP.isEmpty() && nadDefSP.existsKey("IS_OPEN") && nadDefSP.getAsString("IS_OPEN").equals("N")) {
					// (RU_EXIST == 1) ise vardır. (RU_EXIST == 0) ise yoktur.
					rightUsing = ExchangeBanUtil.isRuExistsAtDateForIsin(ExchangeBanUtil._getDefinedIsinMicByIsinAndMic(balIsin, balMic).getObjid(),
							new MKKDateTime(true));
					if (rightUsing.getAsString("RU_EXIST").equals("1")) {
						spResult.put("ERROR_T073", true);
						MkkLogger.log(MkkLevel.INFO, "******  T073 HATASINA TAKILDI  ******** ");
						islemTipi.delete(0, islemTipi.length());

						for (int k = 0; k < rightUsing.getSize("RU_INFO_LIST"); k++) {
							String infoOid = rightUsing.getAsString("RU_INFO_LIST", k, "RU_INFOS_OID");
							List keyList = ExchangeBanUtil.getRuByInfoOid(infoOid);
							if (keyList.size() > 0) {
								for (int m = 0; m < keyList.size(); m++) {
									String key = (String) keyList.get(m);
									if (!islemTipiMap.containsKey(key)) {
										if (StringUtils.equals(key, KSPConstants.RU_OPCODE_BEDELLI)) {
											islemTipi.append("Bedelli ");
										}
										else if (StringUtils.equals(key, KSPConstants.RU_OPCODE_BEDELSIZ)) {
											islemTipi.append("Bedelsiz ");
										}
										else if (StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_MAHSUP)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_BRUT)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_NET)
												|| StringUtils.equals(key, KSPConstants.RU_OPCODE_TEMETTU_FARK)) {
											islemTipi.append("Temettü ");
										}
										else if (StringUtils.equals(key, KSPConstants.RU_OPCODE_AZALTIM)) {
											islemTipi.append("Sermaye Azaltım ");
										}
										islemTipiMap.put(key, "");
									}
								}
								spNotifDet.put("KAYIT_TARIHI", rightUsing.getAsString("RU_INFO_LIST", k, "CAP_INC_DATE"));
								spNotifDet.put("ISLEM_TARIHI", rightUsing.getAsString("RU_INFO_LIST", k, "TRANS_DATE"));
							}
						}
						spNotifDet.put("ISLEM_TIPI", islemTipi.toString());
						ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spNotifDet, Integer.toString(1), ErrorConstants._0000_errorCode,
								NOTIFY_SUCCESS_MESSAGE);
						MkkLogger.log(MkkLevel.INFO, "******  T073 BILDIRIMI YAPILDI  ******** ");
						// throw new
						// KSPException(ErrorConstants.T073_errorCode,"Dönüşüm
						// yapılan ek tanımın halka açık kapalı kısmı 'kapalı',
						// yeni ek tanım kodu açık ve ilgili ISIN için dönüşüm
						// tarihi, hak kullanım işlem tarihinden büyük
						// olmalıdır");
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spResult;
	}

	private static SP controlAndTransformAddDefCode(ExchangeBan exchBan, SP spMessage, SP spControlAddDef) throws KSPException {
		SP spNotif = new SP();
		try {
			SP spOpen, spClosed, spTransformOpen, spTransformClose;
			SP spResult = null;

			String banBalTransTypeCode = spControlAddDef.getAsString(BAN_BAL_TRANS_TYPE_CODE); // yasak
																								// bakiye
																								// işlem
																								// seçeneği
			String balAddDefCode = spControlAddDef.getAsString(ADD_DEF_CODE); // yatırımcının
																				// bakiyesine
																				// ait
																				// ek
																				// tanım
			String balAddDefCodeOid = spControlAddDef.getAsString(ADD_DEF_CODE_OBJID); // yatırımcının
																						// bakiyesine
																						// ait
																						// ek
																						// tanım
																						// objidsi
			String balMbrOid = spControlAddDef.getAsString(PARAM_KEY_MBR_OBJID); // yatırımcının
																		// bakiyesine
																		// ait
																		// üye
																		// objidsi
			String balMbrId = spControlAddDef.getAsString(MBR_ID); // yatırımcının
																	// bakiyesine
																	// ait üye
																	// kodu
			String balAccOid = spControlAddDef.getAsString(PARAM_KEY_ACC_OBJID); // yatırımcının
																		// bakiyesine
																		// ait
																		// hesap
																		// objidsi
			String balAccNo = spControlAddDef.getAsString(ACC_NO); // yatırımcının
																	// bakiyesine
																	// ait hesap
																	// objidsi
			String balSubAccCode = spControlAddDef.getAsString(SUB_ACC_CODE); // yatırımcının
																				// bakiyesine
																				// ait
																				// alt
																				// hesap
																				// kodu
			String balSubAccCodeOid = spControlAddDef.getAsString(SUB_ACC_CODE_OBJID); // yatırımcının
																						// bakiyesine
																						// ait
																						// alt
																						// hesap
																						// objidsi
			String balIsinMicOid = spControlAddDef.getAsString(ISIN_MIC_OID); // yatırımcının
																				// bakiyesine
																				// ait
																				// isinmic
																				// objidsi
			String balAmount = spControlAddDef.getAsString(BALANCE); // yatırımcının
																		// bakiyesine
																		// ait
																		// miktar
			String balMic = spControlAddDef.getAsString(MIC); // yatırımcının
																// bakiyesine
																// ait mic kodu
			String balIsin = spControlAddDef.getAsString(ISIN); // yatırımcının
																// bakiyesine
																// ait mic kodu
			String regNo = spControlAddDef.getAsString(REGISTRY_NO);
			String titleInv = spControlAddDef.getAsString(TITLE);
			String firstName = spControlAddDef.getAsString(FIRST_NAME);
			String lastName = spControlAddDef.getAsString(LAST_NAME);

			String msgIdOid = spControlAddDef.getAsString(MSG_ID_OID);
			String sender = spControlAddDef.getAsString(SENDER);

			String oldAddDefCodeOid = ExchangeBanUtil.call_SECURITIES_GET_ADDITIONAL_DEF(balAddDefCode, "").getAsString("ADD_DEF_OID");
			String newAddDefCodeOid = oldAddDefCodeOid;
			String newAddDefCode = balAddDefCode;

			int notifIdx = 0;

			boolean isTransformed = false;

			// ---------------------------------------------------------------------------------------------
			// "Sadece yasaklı ektanımı halka açık yap" ve "Sadece yasaklı
			// ektanımı halka kapalı yap" seçildiğinde yapılan işlemler
			// ---------------------------------------------------------------------------------------------
			if (!BAL_TRANS_TYPE_CODE_BAKIYE_ISLEMI_YAPMA.equals(banBalTransTypeCode)) {

				// ----------------------------------------------------------------------------------------------
				// "Sadece yasaklı ektanımı halka açık yap" seçeneği
				// seçildiğinde yapılan işlemler
				// ----------------------------------------------------------------------------------------------
				SP spNotifDet = new SP();
				spNotifDet.putAll(spMessage);
				spNotifDet.put(REGISTRY_NO, regNo);
				spNotifDet.put(TITLE, titleInv);
				spNotifDet.put(FIRST_NAME, firstName);
				spNotifDet.put(LAST_NAME, lastName);
				spNotifDet.put("NEW_ADD_DEF_CODE", newAddDefCode);
				spNotifDet.put("ADD_DEF_CODE", balAddDefCode);
				spNotifDet.put("SUB_ACC_CODE", balSubAccCode);
				spNotifDet.put("BALANCE", balAmount);
				spNotifDet.put("MBR_ID", balMbrId);
				spNotifDet.put("ISIN", balIsin);
				spNotifDet.put("MIC", balMic);
				spNotifDet.put("ACC_NO", balAccNo);

				if (BAL_TRANS_TYPE_CODE_HALKA_ACIK_YAP.equals(banBalTransTypeCode)) {
					spTransformOpen = transformAddDefCode(balIsinMicOid, balAddDefCode, true, exchBan);
					String newAddDef = spTransformOpen.getAsString("NEW_ADD_DEF_CODE");
					String oldAddDef = spTransformOpen.getAsString("OLD_ADD_DEF_CODE");
					spResult = controlT073(newAddDef, oldAddDef, spNotifDet);
					if (!spResult.existsKey("ERROR_T073")) {
						spOpen = ExchangeBanUtil.call_SECURITIES_CREATE_NEW_ADDITIONAL_DEF(oldAddDef, newAddDef, "", true);
						oldAddDefCodeOid = spOpen.getAsString("OLD_ADD_DEF_CODE_OID");
						newAddDefCodeOid = spOpen.getAsString("NEW_ADD_DEF_CODE_OID");
						newAddDefCode = spOpen.getAsString("NEW_ADD_DEF_CODE");
						MkkLogger.log(MkkLevel.INFO, "T073 hatasini almadi,halka acik donusum islemi yapiliyor eski ektanim=" + oldAddDefCodeOid
								+ " yeni ektanim=" + newAddDefCodeOid);
						isTransformed = true;
					}
				}
				else if (BAL_TRANS_TYPE_CODE_HALKA_KAPALI_YAP.equals(banBalTransTypeCode)) {
					// ----------------------------------------------------------------------------------------------
					// "Sadece yasaklı ektanımı halka kapalı yap" seçeneği
					// seçildiğinde yapılan işlemler
					// ----------------------------------------------------------------------------------------------
					spTransformClose = transformAddDefCode(balIsinMicOid, balAddDefCode, false, exchBan);
					String newAddDef = spTransformClose.getAsString("NEW_ADD_DEF_CODE");
					String oldAddDef = spTransformClose.getAsString("OLD_ADD_DEF_CODE");
					spResult = controlT073(newAddDef, oldAddDef, spNotifDet);
					if (!spResult.existsKey("ERROR_T073")) {
						spClosed = ExchangeBanUtil.call_SECURITIES_CREATE_NEW_ADDITIONAL_DEF(oldAddDef, newAddDef, "", true);
						oldAddDefCodeOid = spClosed.getAsString("OLD_ADD_DEF_CODE_OID");
						newAddDefCodeOid = spClosed.getAsString("NEW_ADD_DEF_CODE_OID");
						newAddDefCode = spClosed.getAsString("NEW_ADD_DEF_CODE");
						MkkLogger.log(MkkLevel.INFO, "T073 hatasini almadi,halka kapalı donusum islemi yapiliyor eski ektanim=" + oldAddDefCodeOid
								+ " yeni ektanim=" + newAddDefCodeOid);
						isTransformed = true;
					}
				}
				// ----------------------------------------------------------------------------------------
				// Bakiye dönüşümü yapıldıysa kıymet giriş-çıkış talimatlarını
				// oluşturan servisleri çağır
				// ----------------------------------------------------------------------------------------
				if (isTransformed) {
					// Dönüşüm yapılan ek tanımın halka açık kapalı kısmı
					// 'kapalı', yeni ek tanım kodu açık ve ilgili ISIN için
					// dönüşüm tarihi, hak kullanım işlem tarihinden büyük
					// olmalıdır kontrolü
					SP spInst;
					if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode()) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())
							|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())
							|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode()))
						spInst = ExchangeBanUtil.call_SECURITIES_MAKE_INSTRUCTION_SATIS_KISITI(oldAddDefCodeOid, newAddDefCodeOid, balAmount, balMbrOid,
								balAccOid, balIsinMicOid, msgIdOid, balSubAccCodeOid, false, exchBan.getBanType().getBanTypeCode());
					else
						spInst = ExchangeBanUtil.call_SECURITIES_MAKE_INSTRUCTION_TM50(oldAddDefCodeOid, newAddDefCodeOid, balAmount, balMbrOid,
								balAccOid,
								balIsinMicOid, msgIdOid, balSubAccCodeOid, false);

					if (REHIN_ALINAN_KIYMETLER.equals(balSubAccCode) || REHIN_VERILEN_KIYMETLER.equals(balSubAccCode)) {
						SP plBalSP = ExchangeBanUtil.call_COLLATERAL_GET_PLBALANCE_BY_ADD_DEF_CODE_OID(balAddDefCodeOid, balIsinMicOid, balAccOid);
						String plListOid, plBalAmount;

						// ------------------------------------------------------------------------------------
						// Rehin giriş-çıkış kaydı oluşturup bildirim için
						// ilgili verileri al
						// ------------------------------------------------------------------------------------
						for (int i = 0; i < plBalSP.getSize("BALANCE"); i++) {

							plListOid = plBalSP.getAsString("BALANCE", i, PL_LIST_OID);
							plBalAmount = plBalSP.getAsString("BALANCE", i, PL_BALANCE);
							String islemTuru = "";
							if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getObjid()))
								islemTuru = LBL_PAY_DEVIRLI_SATIS_KISITI;
							else if (BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getObjid()))
								islemTuru = LBL_PAY_DEVIRSIZ_SATIS_KISITI;
							else if (BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getObjid()))
								islemTuru = LBL_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI;
							else if (BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getObjid()))
								islemTuru = LBL_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI;
							else
								islemTuru = "Yasak";
							ExchangeBanUtil.call_COLLATERAL_INSERT_NEW_EXIT_ENTRIES_WITH_PLOID(plListOid, msgIdOid, sender, balIsinMicOid,
									oldAddDefCodeOid, plBalAmount, islemTuru);
							ExchangeBanUtil.call_COLLATERAL_INSERT_NEW_ENTRIES(plListOid, msgIdOid, sender, balIsinMicOid, newAddDefCodeOid,
									plBalAmount, islemTuru);

							SP spPlList = ExchangeBanUtil.call_COLLATERAL_GET_PL_LIST_BY_OID(plListOid);

							spNotif.put(BALANCE, notifIdx, MBR_ID, balMbrId);
							spNotif.put(BALANCE, notifIdx, ACC_NO, balAccNo);
							spNotif.put(BALANCE, notifIdx, SUB_ACC_CODE, balSubAccCode);
							spNotif.put(BALANCE, notifIdx, MIC, balMic);
							spNotif.put(BALANCE, notifIdx, ISIN, balIsin);
							spNotif.put(BALANCE, notifIdx, ADD_DEF_CODE, balAddDefCode);
							spNotif.put(BALANCE, notifIdx, BALANCE, plBalAmount);
							spNotif.put(BALANCE, notifIdx, NEW_ADD_DEF_CODE, newAddDefCode);
							SP spNotifPlDet = new SP();
							spNotifPlDet.put("PL_SENDER_MEMBER",
									ExchangeBanUtil.call_ACCOUNT_GET_MEMBER_BY_OID(spPlList.getAsString("SENDER_MEMBER")).getAsString("MBR_ID"));
							spNotifPlDet.put("PL_SENDER_ACCOUNT",
									ExchangeBanUtil.call_ACCOUNT_GET_ACCOUNT_BY_OID(spPlList.getAsString("SENDER_ACCOUNT")).getAsString("ACC_NO"));
							spNotifPlDet.put("PL_SENDER_SUBACCOUNT", ExchangeBanUtil
									.call_ACCOUNT_GET_SUBACCOUNT_BY_OID(spPlList.getAsString("SENDER_SUBACCOUNT")).getAsString("subAccCode"));
							spNotifPlDet.put("PL_RECEIVER_MEMBER",
									ExchangeBanUtil.call_ACCOUNT_GET_MEMBER_BY_OID(spPlList.getAsString("RCV_MEMBER")).getAsString("MBR_ID"));
							spNotifPlDet.put("PL_RECEIVER_ACCOUNT",
									ExchangeBanUtil.call_ACCOUNT_GET_ACCOUNT_BY_OID(spPlList.getAsString("RCV_ACCOUNT")).getAsString("ACC_NO"));
							spNotifPlDet.put("PL_RECEIVER_SUBACCOUNT", ExchangeBanUtil
									.call_ACCOUNT_GET_SUBACCOUNT_BY_OID(spPlList.getAsString("RCV_SUBACCOUNT")).getAsString("subAccCode"));
							spNotifPlDet.put("PL_CONTRACT_NO", spPlList.getAsString("CONTRACT_NO"));
							spNotifPlDet.put("PL_REASON", spPlList.getAsString("REASON"));

							spNotif.put(BALANCE, notifIdx, "PL_DETAIL", spNotifPlDet);
							notifIdx++;
							ExchangeBanUtil.insertExchBanBalanceLog(exchBan, balAccOid, balIsinMicOid, oldAddDefCodeOid, newAddDefCodeOid,
									balSubAccCodeOid, new BigDecimal(plBalAmount), OP_TYPE_REMOVE);
						}
					}
					else if (HACZ.equals(balSubAccCode)) {

						SP distBalSP = ExchangeBanUtil.call_DISTRESS_GET_DISTBALANCE_BY_BAN_REFNO(balAddDefCodeOid, balIsinMicOid, balAccOid);
						String distListOid, distBalAmount;

						// ------------------------------------------------------------------------------------
						// Haciz giriş-çıkış kaydı oluşturup bildirim için
						// ilgili verileri al
						// ------------------------------------------------------------------------------------
						for (int i = 0; i < distBalSP.getSize("BALANCE"); i++) {

							if (distBalSP.get("BALANCE", i, "BALANCE").toBigDecimal().compareTo(new BigDecimal(0)) > 0) {

								distListOid = distBalSP.getAsString("BALANCE", i, DIST_LIST_OID);
								distBalAmount = distBalSP.getAsString("BALANCE", i, BALANCE);

								String exitInstOid = spInst.getAsString("MKK_EXIT_INST_OID");
								String entryInstOid = spInst.getAsString("MKK_ENTRY_INST_OID");
								ExchangeBanUtil.call_DISTRESS_EXIT_HC_TRANSACTION(distListOid, balIsinMicOid, oldAddDefCodeOid, distBalAmount,
										exitInstOid);
								ExchangeBanUtil.call_DISTRESS_INSERT_HC_TRANSACTION(distListOid, balIsinMicOid, oldAddDefCodeOid, newAddDefCodeOid,
										distBalAmount, entryInstOid);

								SP spDistList = ExchangeBanUtil.call_DISTRESS_GET_HC_LIST_BY_OID(distListOid);

								spNotif.put(BALANCE, notifIdx, MBR_ID, balMbrId);
								spNotif.put(BALANCE, notifIdx, ACC_NO, balAccNo);
								spNotif.put(BALANCE, notifIdx, SUB_ACC_CODE, balSubAccCode);
								spNotif.put(BALANCE, notifIdx, MIC, balMic);
								spNotif.put(BALANCE, notifIdx, ISIN, balIsin);
								spNotif.put(BALANCE, notifIdx, ADD_DEF_CODE, balAddDefCode);
								spNotif.put(BALANCE, notifIdx, BALANCE, distBalAmount);
								spNotif.put(BALANCE, notifIdx, NEW_ADD_DEF_CODE, newAddDefCode);
								SP spNotifHcDet = new SP();
								spNotifHcDet.put("HC_SENDER_MEMBER", ExchangeBanUtil
										.call_ACCOUNT_GET_MEMBER_BY_OID(spDistList.getAsString("MKK_HC_FROM_MBR_OID")).getAsString("MBR_ID"));
								spNotifHcDet.put("HC_SENDER_ACCOUNT", ExchangeBanUtil
										.call_ACCOUNT_GET_ACCOUNT_BY_OID(spDistList.getAsString("MKK_HC_ACC_OID")).getAsString("ACC_NO"));
								spNotifHcDet.put("HC_SENDER_SUBACCOUNT", ExchangeBanUtil
										.call_ACCOUNT_GET_SUBACCOUNT_BY_OID(spDistList.getAsString("MKK_HC_SUB_ACC_OID")).getAsString("subAccCode"));
								spNotifHcDet.put("HC_INV_REG_NO",
										ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(spDistList.getAsString("MKK_HC_INV_REG_NO_OID"))
												.getAsString("REG_NO"));

								spNotif.put(BALANCE, notifIdx, "HC_DETAIL", spNotifHcDet);
								notifIdx++;
								ExchangeBanUtil.insertExchBanBalanceLog(exchBan, balAccOid, balIsinMicOid, oldAddDefCodeOid, newAddDefCodeOid,
										balSubAccCodeOid, new BigDecimal(distBalAmount), OP_TYPE_REMOVE);
							}
						}
					}
					else {
						spNotif.put(BALANCE, notifIdx, MBR_ID, balMbrId);
						spNotif.put(BALANCE, notifIdx, ACC_NO, balAccNo);
						spNotif.put(BALANCE, notifIdx, SUB_ACC_CODE, balSubAccCode);
						spNotif.put(BALANCE, notifIdx, MIC, balMic);
						spNotif.put(BALANCE, notifIdx, ISIN, balIsin);
						spNotif.put(BALANCE, notifIdx, ADD_DEF_CODE, balAddDefCode);
						spNotif.put(BALANCE, notifIdx, BALANCE, balAmount);
						spNotif.put(BALANCE, notifIdx, NEW_ADD_DEF_CODE, newAddDefCode);
						notifIdx++;
						ExchangeBanUtil.insertExchBanBalanceLog(exchBan, balAccOid, balIsinMicOid, oldAddDefCodeOid, newAddDefCodeOid,
								balSubAccCodeOid, new BigDecimal(balAmount), OP_TYPE_REMOVE);
					}
				}
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "Bakiyelere işlem yapma seçeneği seçildiği için bakiyeye işlem yapılmıyor.");
				ExchangeBanUtil.insertExchBanBalanceLog(exchBan, balAccOid, balIsinMicOid, oldAddDefCodeOid, newAddDefCodeOid, balSubAccCodeOid,
						new BigDecimal(balAmount), OP_TYPE_REMOVE);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spNotif;
	}

	/**
	 * Ek tanım dönüşümünün yapıldığı metot.
	 * 
	 * @param addDefCode dönüştürülecek ek tanım kodu
	 * @param openStatus <code>true</code> ise halka açığa dönüşüm yapılacak <code>false</code> ise halka kapalıya dönüşüm yapılacak
	 * @return String dönüştürülen ek tanım
	 */
	private static SP transformAddDefCode(String isinMicOid, String oldAddDefCode, boolean openStatus, ExchangeBan exchBan) throws KSPException {
		SP returnSP = new SP();
		try {
			MkkLogger.log(MkkLevel.INFO, "Mevcut ek tanım: " + oldAddDefCode);
			String newAddDefCode = oldAddDefCode;

			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode()) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchBan.getBanType().getBanTypeCode())) {

				if (ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 4) == ADD_DEF_DIGIT_YASAKLI) {
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 2, ADD_DEF_DIGIT_KULLANILMAYAN);
				}

				else if (ADD_DEF_DIGIT_ACIK == ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 1)) {

					MkkLogger.log(MkkLevel.INFO, "Kısıtlı ek tanım halka açık hale getiriliyor");

					if (ADD_DEF_DIGIT_KULLANILMAYAN == ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 3) && ADD_DEF_DIGIT_YASAKLI != ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 4)) {

						for (int i = 2; i <= oldAddDefCode.length(); i++)
							newAddDefCode = ExchangeBanUtil.removeAddDefDigitAt(newAddDefCode, 2);

					}
					else {
						newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 2, ADD_DEF_DIGIT_KULLANILMAYAN);
					}

				}
				else {
					// -------------------------
					// Halka kapalıya dönüşüm
					// -------------------------
					MkkLogger.log(MkkLevel.INFO, "Yasaklı ek tanım halka kapalı hale getiriliyor");
					// -------------------------------------------------------------------------------
					// Ektanımın 3. basamağı 'X' ise ektanım 3. basamağından
					// itibaren silinir
					// -------------------------------------------------------------------------------
					if (ADD_DEF_DIGIT_KULLANILMAYAN == ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 3)) {
						for (int i = 3; i <= oldAddDefCode.length(); i++)
							newAddDefCode = ExchangeBanUtil.removeAddDefDigitAt(newAddDefCode, 3);

					}

					// --------------------------------------------------------------------
					// Ektanımın 2. basamağı için SEC_NOM_BEARER_STATES tablosuna
					// bakılır
					// ---------------------------------------------------------------------
					SP spSecNomBearer = ExchangeBanUtil.call_SECURITIES_GET_SEC_NOM_BEARER_STATE_BY_ISIN_MIC_OID(isinMicOid);

					if (spSecNomBearer.isEmpty())
						throw new KSPException(TM496_errorCode, "Kıymet Nevi bilgileri giriş işlemleri tablosunda kayıt bulunamamıştır");
					else {
						char nomBearerDigit = spSecNomBearer.getAsString("LIST", 0, "NOM_BEARER").charAt(0);

						if (ADD_DEF_DIGIT_NAMA == nomBearerDigit)
							newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 2, ADD_DEF_DIGIT_NAMA);
						else if (ADD_DEF_DIGIT_KAPALI == nomBearerDigit || ADD_DEF_DIGIT_HAMILINE == nomBearerDigit)
							newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 2, ADD_DEF_DIGIT_HAMILINE);
					}
				}
			}
			else {

				if (ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 2) == ADD_DEF_DIGIT_SATIS_KISITI) {
					newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 4, ADD_DEF_DIGIT_KULLANILMAYAN);
				}

				else if (openStatus) {

					// -----------------------
					// Halka açığa dönüşüm
					// -----------------------
					MkkLogger.log(MkkLevel.INFO, "Yasaklı ek tanım halka açık hale getiriliyor");
					// -------------------------------------------------------------------------------
					// Ektanımın 3. basamağı 'X' ise ektanım 2. veya 3. basamağından
					// itibaren silinir
					// -------------------------------------------------------------------------------
					if (ADD_DEF_DIGIT_KULLANILMAYAN == ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 3) && ADD_DEF_DIGIT_SATIS_KISITI != ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 2)) {

						// -------------------------------------------------------------------------------------------------------
						// temettü erken talep işlemleri AK'ya dönmesi gerektiğinden
						// ektanımın 3. basamağından itibaren silinir
						// ektanımın 2. basamığı X ten farklı ise ilk 2 basamağı
						// koruyoruz, bunun dışındakileri 2. bsamaktan itibaren
						// temizliyoruz
						// -------------------------------------------------------------------------------------------------------
						if (ADD_DEF_DIGIT_ACIK == ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 1) &&
								ADD_DEF_DIGIT_KULLANILMAYAN != ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 2)) {
							for (int i = 3; i <= oldAddDefCode.length(); i++)
								newAddDefCode = ExchangeBanUtil.removeAddDefDigitAt(newAddDefCode, 3);
						}
						else {
							// -------------------------------------------------------
							// Diğer ektanımlar 2. basamağından itibaren silinir
							// -------------------------------------------------------
							for (int i = 2; i <= oldAddDefCode.length(); i++)
								newAddDefCode = ExchangeBanUtil.removeAddDefDigitAt(newAddDefCode, 2);
						}

					}
					else {
						// -------------------------------------------------------------------------------
						// Ektanımın 3. basamağı 'X' değilse ektanımın 4. basamağı
						// 'X' ile değiştirilir
						// -------------------------------------------------------------------------------
						newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 4, ADD_DEF_DIGIT_KULLANILMAYAN);
					}
					// -------------------------------------------------------------------------------
					// Ektanımın 1. basamağı 'K' ise 'A' ile değiştirilir
					// -------------------------------------------------------------------------------
					if (ADD_DEF_DIGIT_KAPALI == ExchangeBanUtil.getAddDefDigit(newAddDefCode, 1)) { // *****iptal satış kısıtı için
						newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 1, ADD_DEF_DIGIT_ACIK);
						// -------------------------------------------------------------------------------
						// Ektanımın 3. basamağı 'X' değilse 2. basamağı 'X' ile
						// değiştirilir
						// -------------------------------------------------------------------------------
						char thirdDigit = ExchangeBanUtil.getAddDefDigit(newAddDefCode, 3);

						if (ADD_DEF_DIGIT_KULLANILMAYAN != thirdDigit && ADD_DEF_DIGIT_NULL != thirdDigit) {
							newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 2, ADD_DEF_DIGIT_KULLANILMAYAN);
						}
					}
				}
				else {
					// -------------------------
					// Halka kapalıya dönüşüm
					// -------------------------
					MkkLogger.log(MkkLevel.INFO, "Yasaklı ek tanım halka kapalı hale getiriliyor");
					// -------------------------------------------------------------------------------
					// Ektanımın 3. basamağı 'X' ise ektanım 3. basamağından
					// itibaren silinir
					// -------------------------------------------------------------------------------
					if (ADD_DEF_DIGIT_KULLANILMAYAN == ExchangeBanUtil.getAddDefDigit(oldAddDefCode, 3)) {
						for (int i = 3; i <= oldAddDefCode.length(); i++)
							newAddDefCode = ExchangeBanUtil.removeAddDefDigitAt(newAddDefCode, 3);

					}
					else {
						// -------------------------------------------------------------------------------
						// Ektanımın 3. basamağı 'X' değilse ektanımın 4. basamağı
						// 'X' ile değiştirilir
						// -------------------------------------------------------------------------------
						newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(oldAddDefCode, 4, ADD_DEF_DIGIT_KULLANILMAYAN);
					}

					// ------------------------------------------------------
					// Ektanımın 1. basamağı 'A' ise 1. basamak 'K' yapılır
					// ------------------------------------------------------
					if (ADD_DEF_DIGIT_ACIK == ExchangeBanUtil.getAddDefDigit(newAddDefCode, 1))
						newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 1, ADD_DEF_DIGIT_KAPALI);

					// --------------------------------------------------------------------
					// Ektanımın 2. basamağı için SEC_NOM_BEARER_STATES tablosuna
					// bakılır
					// ---------------------------------------------------------------------
					SP spSecNomBearer = ExchangeBanUtil.call_SECURITIES_GET_SEC_NOM_BEARER_STATE_BY_ISIN_MIC_OID(isinMicOid);

					if (spSecNomBearer.isEmpty())
						throw new KSPException(TM496_errorCode, "Kıymet Nevi bilgileri giriş işlemleri tablosunda kayıt bulunamamıştır");
					else {
						char nomBearerDigit = spSecNomBearer.getAsString("LIST", 0, "NOM_BEARER").charAt(0);

						if (ADD_DEF_DIGIT_NAMA == nomBearerDigit)
							newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 2, ADD_DEF_DIGIT_NAMA);
						else if (ADD_DEF_DIGIT_KAPALI == nomBearerDigit || ADD_DEF_DIGIT_HAMILINE == nomBearerDigit)
							newAddDefCode = ExchangeBanUtil.setAddDefDigitAt(newAddDefCode, 2, ADD_DEF_DIGIT_HAMILINE);
					}
				}

			}

			MkkLogger.log(MkkLevel.INFO, "Dönüştürülmüş ek tanım: " + newAddDefCode);
			returnSP.put("OLD_ADD_DEF_CODE", oldAddDefCode);
			returnSP.put("NEW_ADD_DEF_CODE", newAddDefCode);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return returnSP;
	}

	/**
	 * exchange ban kaldırma kayıtlarını iptale çeken servis. SERVICE_NAME :EXCHANGEBAN_REMOVE_EXCHANGE_BAN_CANCEL
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_REMOVE_EXCHANGE_BAN_CANCEL)
	public SP removeExchangeBanCancel(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();
			String msgIdOid = spIn.getAsString(MESSAGE_MESSAGE_OID);

			for (int i = 0; i < spIn.getSize("EXCH_BAN_UPDATE_LIST"); i++) {
				String exchBanUpdateOid = spIn.getAsString("EXCH_BAN_UPDATE_LIST", i, "EXCH_BAN_UPDATE_OID");
				ExchangeBanUpdate exchBanUpdate = ExchangeBanUtil.getExchBanUpdate(exchBanUpdateOid);
				if (null == exchBanUpdate)
					throw new KSPException(IY011_errorCode, "Onayda bekleyen kayıt geçerli olmalıdır.");
				exchBanUpdate.setOpStat(BAN_OP_STAT_KALDIRMA_IPTAL);
				exchBanUpdate.setApproveCancelMsgIdOid(msgIdOid);
				session.saveOrUpdate(exchBanUpdate);
			}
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