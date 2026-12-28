package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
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
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author osari
 *
 */
@Component(name = MksComponent.Dibs)
public class DB18 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.DIBS_DEPODEVIR_PROCESS_DB18)
	public SP processOrder_GIDEN_DEPODEVIR(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String duzeltmeMesajId = "";
		String duzeltmeSiraNo = "";
		String balance = "0";
		boolean depoKoduUyumu = false;
		String depoKodu = "";
		String[] depoKoduList = null;
		String alanBankaKodu = "";
		String girisDepoKodu = "";

		try {
			session = HibernateUtil.getSession();
			alanBankaKodu = spin.getAsString("RECEIVER_BANK_CODE");
			girisDepoKodu = spin.getAsString("ENTRY_DEPO_CODE");
			String senderMemberId = spin.getAsString("SENDER_MEMBER_ID");
			String senderAccountNo = spin.getAsString("SENDER_ACCOUNT_NO");
			if (spin.existsKey("DUZELTME_MESAJ_ID"))
				duzeltmeMesajId = spin.getAsString("DUZELTME_MESAJ_ID");
			if (spin.existsKey("DUZELTME_SIRA_NO"))
				duzeltmeSiraNo = spin.getAsString("DUZELTME_SIRA_NO");

			Pattern pattern = Pattern.compile("[a-zA-Z0-9_\\s]+");
			Matcher matcher = pattern.matcher(spin.getAsString("DESCRIPTION"));
			if (!spin.getAsString("DESCRIPTION").equals("") && !matcher.matches())
				throw new KSPException(ErrorConstants.DB055_errorCode, "Kap Mesaj ekleri bulunamadı.");

			/**
			 * Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("SENDER", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER));
			privNewTrans.put("TYPE", KSPConstants.DIBS);
			privNewTrans.put("PURPOSE", DIBSConstants.DB_NEW_TRANS_OUTGOING);
			privNewTrans.put("SENDER_MEMBER", senderMemberId);

			DIBSUtil.accessControlAskForPrivilageThrowError(privNewTrans);

			/**
			 * Gonderen Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye
			 * Geçerlilik kontrolü)
			 */
			SP senderMemberSP = new SP();
			SP senderMemberSPout;
			senderMemberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			senderMemberSP.put("MEMBER_ID", senderMemberId);
			senderMemberSP.put("MIC_CODE", spin.getAsString("MIC"));
			senderMemberSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			senderMemberSP.put("MSG_TYPE", KSPConstants.DIBS);
			senderMemberSP.put("MSG_FUNCTION", spin.getAsString(DIBSConstants.DB_MESSAGE_PURPOSE));
			senderMemberSP.put("SEND_OR_RECEIVE", SENDER);
			senderMemberSPout = ServiceExecuter.execute(senderMemberSP);
			senderMemberSP.putAll(senderMemberSPout);

			/**
			 * Gönderen hesap no geçerlilik kontrolü yapılır. (Bk. OR46 Hesap
			 * Geçerlilik kontrolü)
			 */
			SP senderAccountSP = new SP();
			SP senderAccountSPout;
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderAccountSP.put("MEMBER_ID", senderMemberId);
			senderAccountSP.put("ACC_NO", senderAccountNo);
			senderAccountSPout = ServiceExecuter.execute(senderAccountSP);
			senderAccountSP.putAll(senderAccountSPout);
			if (!senderAccountSPout.existsKey("ACC_CLASS")) {
				throw new KSPException(Y001_errorCode, "");
			}
			else {
				if (!senderAccountSPout.getAsString("ACC_CLASS").equals(DIBS_DEPO_HESABI)) {
					senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
					senderAccountSP.put("MEMBER_ID", senderMemberId);
					senderAccountSP.put("ACC_NO", senderAccountNo);
					senderAccountSP.put("MIC_CODE", spin.getAsString("MIC"));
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
						throw new KSPException(Y051_errorCode, "");
					}
					if (!senderAccountSP.getAsString("ACC_BANN_STAT").equals(NORMAL_ISLEM_YAPABILIR))
						throw new KSPException(Y078_errorCode, "");
				}
			}

			/**
			 * Kıymet geçerlilik kontrolü yapılır. (bk. OR40 ISIN MIC Geçerlilik
			 * kontrolü)
			 */
			SP securitySP = new SP();
			SP securitySPout;
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", spin.getAsString("ISIN"));
			securitySP.put("MIC", spin.getAsString("MIC"));
			securitySP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			securitySP.put("MSG_TYPE", KSPConstants.DIBS);
			securitySP.put("MSG_FUNCTION", DIBSConstants.DB_NEW_TRANS_OUTGOING);
			securitySPout = ServiceExecuter.execute(securitySP);
			securitySP.putAll(securitySPout);

			/**
			 * Ek Tanım, tanımlı olmalıdır. Hata kodu= “H014”
			 */
			SP addDefCodeSP = new SP();
			SP addDefCodeSPout;
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", spin.getAsString("ADD_DEF_CODE"));
			addDefCodeSP.put("USER_TYPE", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
			addDefCodeSP.put("MSG_TYPE", KSPConstants.DIBS);
			addDefCodeSP.put("MSG_FUNCTION", DIBSConstants.DB_NEW_TRANS_OUTGOING);
			addDefCodeSP.put("SENDER_RECEIVER", SENDER);
			addDefCodeSP.put("MBR_ID", senderMemberId);
			addDefCodeSPout = ServiceExecuter.execute(addDefCodeSP);
			addDefCodeSP.putAll(addDefCodeSPout);

			if (StringUtils.equals(alanBankaKodu, KSPConstants.MKK_BANK_CODE))
				throw new KSPException(DB052_errorCode, "");
			else if (StringUtils.equals(alanBankaKodu, KSPConstants.TAKASBANK_EFT_CODE))
				depoKodu = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_DEPOT_CODE_FOR_TVS, "007").getKeyValue().toString();
			else
				depoKodu = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_DEPOT_CODE_FOR_BANKS, "007,501").getKeyValue().toString();

			if (StringUtils.isNotEmpty(depoKodu)) {
				depoKoduList = depoKodu.split(DIBSConstants.GENERAL_PARAM_SPLIT_CHARACTER);
				for (int i = 0; i < depoKoduList.length; i++) {
					if (StringUtils.equals(girisDepoKodu, depoKoduList[i]))
						depoKoduUyumu = true;
				}
			}
			if (!depoKoduUyumu)
				if (StringUtils.equals(alanBankaKodu, KSPConstants.TAKASBANK_EFT_CODE))
					throw new KSPException(DB053_errorCode, "");
				else
					throw new KSPException(DB054_errorCode, "");

			if (!spin.getAsString("SENDER_SUB_ACCOUNT_NO").equals(SERBEST))
				throw new KSPException(DB032_errorCode, "");

			/**
			 * Kıymet bakiyesi, mesajla iletilen kıymet miktarı için yeterli
			 * olmalıdır. Hata Kodu = “B065”
			 */
			if (!spin.existsKey("BALANCE")) {
				SP balanceSp = new SP();
				balanceSp.put("ACCOUNT_OID", senderAccountSP.getAsString("ACC_OID"));
				balanceSp.put("SUBACCOUNT_OID", DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(spin.getAsString("SENDER_SUB_ACCOUNT_NO")));
				balanceSp.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
				balanceSp.put("ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
				balanceSp.put("MBR_ID_OID", senderMemberSP.getAsString("MBR_OID"));
				balanceSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				balanceSp = ServiceExecuter.execute(balanceSp);

				balance = balanceSp.existsAndNotBlank("BALANCE") ? balanceSp.getAsString("BALANCE") : "0";
			}
			else
				balance = spin.getAsString("BALANCE");

			if (new BigDecimal(balance).subtract(new BigDecimal(spin.getAsString("AMOUNT"))).signum() == -1)
				throw new KSPException(B065_errorCode, "Bakiye Yetersiz");

			/**
			 * Alan banka kodu BANKS listesinde tanımlı olmalıdır.
			 */
			DIBSUtil.call_GET_BANK(alanBankaKodu, "").getAsString("BANK_OID");
			/**
			 * Alan banka kodu BANK_BRANCHES listesinde tanımlı olmalıdır.
			 */
			DIBSUtil.call_GET_BANK_BRANCH(alanBankaKodu, spin.getAsString("RECEIVER_BRANCH_CODE"));

			/**
			 * Kıymet sınıfı kontrolü yapılır.Kıymet sınıfı DB olmalıdır. Hata
			 * Kodu = “DB018”
			 */
			SP secClassSP = new SP();
			secClassSP.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));
			secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secClassSP = ServiceExecuter.execute(secClassSP);
			if (!secClassSP.getAsString("SEC_CLASS_CODE").equals(DIBS))
				throw new KSPException(DB018_errorCode, "");

			/**
			 * Depo devir işlemi, giden depo devir son işlem saatinden sonra
			 * yapılamaz. Hata Kodu = “DB005”
			 */
			if (MKKDateTimeUtil.isBeforeTime(new MKKDateTime(CacheUtil.getGeneralParamByKeyCode(DIBS_DEPOT_TRANSFER_LATEST_EXECUTION_TIME).getKeyValue()), new MKKDateTime(false)))
				throw new KSPException(DB005_errorCode, "");

			if (girisDepoKodu.length() != 3 || !Tools.isStringNumeric(girisDepoKodu))
				throw new KSPException(DB026_errorCode, "Giriş yapılacak depo kodu nümerik olmalı ve 3 karakterden oluşmalıdır.");

			if (alanBankaKodu.equals(MKK_BANK_CODE))
				throw new KSPException(DB028_errorCode, "");

			if (duzeltmeMesajId.equals("") && duzeltmeSiraNo.equals("")) {
				DIBSDepoDevirListesi dbGiden = new DIBSDepoDevirListesi();
				dbGiden.setAddDefCode(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
				dbGiden.setAmount(new BigDecimal(spin.getAsString("AMOUNT")));
				dbGiden.setEntryDepoCode(girisDepoKodu);
				dbGiden.setEntryExitCode(DIBSConstants.DB_DEPO_EXIT);
				dbGiden.setEntryUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER)));
				dbGiden.setErrorCodeOid(ErrorConstants._0000_errorCode);
				dbGiden.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
				dbGiden.setMsgIdOid(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				dbGiden.setMsgSeqNo(new BigDecimal(spin.getAsString("ORDER_INDEX")));
				if (!spin.getAsString("PURCHASING_COST").equals(""))
					dbGiden.setPurchasingCost(new BigDecimal(spin.getAsString("PURCHASING_COST")));
				if (!spin.getAsString("PURCHASING_DATE").equals("")) {
					try {
						MKKDateTime purchDate = new MKKDateTime(spin.getAsString("PURCHASING_DATE"));
						/**
						 * Alış tarihi güncel tarihten büyük olamaz. Hata Kodu =
						 * “DB027”
						 */
						if (MKKDateTimeUtil.isAfterDate(purchDate, new MKKDateTime(true)))
							throw new KSPException(DB027_errorCode, "");

					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}
					if (StringUtils.isNotEmpty(spin.getAsString("PURCHASING_DATE")))
						dbGiden.setPurchasingDate(MKKDateTimeUtil.formatDIBSDate(spin.getAsString("PURCHASING_DATE")));
				}
				dbGiden.setRcvBankBranchCodeOid(DIBSUtil.call_GET_BANK_BRANCH(alanBankaKodu, spin.getAsString("RECEIVER_BRANCH_CODE")));
				dbGiden.setRcvBankCodeOid(DIBSUtil.call_GET_BANK(alanBankaKodu, "").getAsString("BANK_OID"));
				dbGiden.setRcvInvName(spin.getAsString("INVESTOR_NAME"));
				dbGiden.setRcvAccNo(spin.getAsString("RCV_INV_ACCOUNT_NO"));
				dbGiden.setSdrAccIdOid(senderAccountSP.getAsString("ACC_OID"));
				dbGiden.setSdrBankBranchCodeOid(DIBSUtil.call_GET_BANK_BRANCH(MKK_BANK_CODE, spin.getAsString("SENDER_BRANCH_CODE")));
				dbGiden.setSdrBankCodeOid(DIBSUtil.call_GET_BANK(MKK_BANK_CODE, "").getAsString("BANK_OID"));
				dbGiden.setSdrMbrIdOid(senderMemberSP.getAsString("MBR_OID"));
				dbGiden.setSdrSubAccIdOid(DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(spin.getAsString("SENDER_SUB_ACCOUNT_NO")));
				dbGiden.setMsgDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				dbGiden.setState(DIBSConstants.DB_STATE_GIRIS);
				dbGiden.setExitDepoCode(CacheUtil.getGeneralParamByKeyCode(DIBS_MKK_DEPO_KODU).getKeyValue());
				dbGiden.setDescription(spin.getAsString("DESCRIPTION"));

				session.save(dbGiden);
			}
			else {
				DIBSDepoDevirListesi duzeltmeDepoDevir = DIBSUtil.getDepoDevirInformation(duzeltmeMesajId, new BigDecimal(duzeltmeSiraNo));

				/**
				 * DİBS DEPO DEVİR listesinde Düzeltme Mesaj ID ve Düzeltme Emir
				 * Sıra No tanımlı olmalıdır.
				 */
				if (duzeltmeDepoDevir == null)
					throw new KSPException(M036_errorCode, "");

				/**
				 * DİBS DEPO DEVİR listesinde Düzeltme Emir Sıra No’nun durum
				 * kodu “DZ-Düzeltme” olmalıdır.
				 */
				if (!duzeltmeDepoDevir.getState().equals(DIBSConstants.DB_STATE_DUZELTME))
					throw new KSPException(RT13_errorCode, "");

				/**
				 * DİBS DEPO DEVİR listesinde Düzeltme Mesaj ID ve Düzeltme Emir
				 * Sıra No’ya ait kayıt bulunarak içeriği gelen mesajdaki yeni
				 * bilgiler ile güncellenir ve Emir sıra numarasının durum kodu
				 * “GR-Giriş” yapılır.
				 */
				duzeltmeDepoDevir.setAddDefCode(addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
				duzeltmeDepoDevir.setAmount(new BigDecimal(spin.getAsString("AMOUNT")));
				duzeltmeDepoDevir.setEntryDepoCode(girisDepoKodu);
				duzeltmeDepoDevir.setEntryExitCode(DIBSConstants.DB_DEPO_EXIT);
				duzeltmeDepoDevir.setEntryUserCodeOid(DIBSUtil.call_GET_DEFINED_USER(spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER)));
				duzeltmeDepoDevir.setErrorCodeOid(ErrorConstants._0000_errorCode);
				duzeltmeDepoDevir.setIsinMicOid(securitySP.getAsString("ISIN_MIC_OID"));
				duzeltmeDepoDevir.setMsgIdOid(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID));
				duzeltmeDepoDevir.setDescription(spin.getAsString("DESCRIPTION"));
				duzeltmeDepoDevir.setMsgSeqNo(new BigDecimal(spin.getAsString("ORDER_INDEX")));
				if (!spin.getAsString("PURCHASING_COST").equals(""))
					duzeltmeDepoDevir.setPurchasingCost(new BigDecimal(spin.getAsString("PURCHASING_COST")));
				if (StringUtils.isNotEmpty(spin.getAsString("PURCHASING_DATE")))
					duzeltmeDepoDevir.setPurchasingDate(MKKDateTimeUtil.formatDIBSDate(spin.getAsString("PURCHASING_DATE")));

				duzeltmeDepoDevir
				        .setRcvBankBranchCodeOid(DIBSUtil.call_GET_BANK_BRANCH(alanBankaKodu, spin.getAsString("RECEIVER_BRANCH_CODE")));
				duzeltmeDepoDevir.setRcvBankCodeOid(DIBSUtil.call_GET_BANK(alanBankaKodu, "").getAsString("BANK_OID"));
				duzeltmeDepoDevir.setRcvInvName(spin.getAsString("INVESTOR_NAME"));
				duzeltmeDepoDevir.setRcvAccNo(spin.getAsString("RCV_INV_ACCOUNT_NO"));
				duzeltmeDepoDevir.setSdrAccIdOid(senderAccountSP.getAsString("ACC_OID"));
				duzeltmeDepoDevir.setSdrBankBranchCodeOid(DIBSUtil.call_GET_BANK_BRANCH(MKK_BANK_CODE, spin.getAsString("SENDER_BRANCH_CODE")));
				duzeltmeDepoDevir.setSdrBankCodeOid(DIBSUtil.call_GET_BANK(MKK_BANK_CODE, "").getAsString("BANK_OID"));
				duzeltmeDepoDevir.setSdrMbrIdOid(senderMemberSP.getAsString("MBR_OID"));
				duzeltmeDepoDevir.setSdrSubAccIdOid(DIBSUtil.call_GET_SUBACCOUNT_FROM_CODE(spin.getAsString("SENDER_SUB_ACCOUNT_NO")));
				duzeltmeDepoDevir.setExitDepoCode(CacheUtil.getGeneralParamByKeyCode(DIBS_MKK_DEPO_KODU).getKeyValue());
				duzeltmeDepoDevir.setMsgDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));

				duzeltmeDepoDevir.setState(DIBSConstants.DB_STATE_GIRIS);
				session.update(duzeltmeDepoDevir);
			}
			session.flush();

			/**
			 * EMKT MASTER listesindeki ilgili kaydın durum kodu OK olarak
			 * güncellenir. Hata varsa GH olarak guncellenir.
			 */

			DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			/**
			 * Mesaj onaylanmaya çalışılır. (bk. DB20 DİBS Depo Devir
			 * Onay/İptal/Düzeltme)
			 */
			SP privilageConfirm = new SP();

			privilageConfirm.put("SENDER", spin.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER));
			privilageConfirm.put("TYPE", KSPConstants.DIBS);
			privilageConfirm.put("PURPOSE", DIBSConstants.DB_CONFIRM_TRANS_OUTGOING);
			privilageConfirm.put("SENDER_MEMBER", senderMemberId);

			try {
				DIBSUtil.accessControlAskForPrivilageThrowError(privilageConfirm);
				spin.put(DIBSConstants.DB_MESSAGE_PURPOSE, DIBSConstants.DB_CONFIRM_TRANS_OUTGOING);
				SP msgFunction = new SP();
				msgFunction.put("MSG_FUNC_CODE", DIBSConstants.DB_CONFIRM_TRANS_OUTGOING);
				msgFunction.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				SP msgFunctionOut = ServiceExecuter.execute(msgFunction);
				spin.put(DIBSConstants.DB_MESSAGE_FUNCTION_OID, msgFunctionOut.getAsString("MSG_FUNC_OID"));
				SP orderSP = new SP();
				orderSP.putAll(spin);
				orderSP.put("RELATED_MESSAGE_ID", spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_ID));
				orderSP.put("ORDER_NO", spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX));
				orderSP.put("ORDER_INDEX", spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX));
				orderSP.put("DESCRIPTION", "");
				orderSP.setServiceName(MksServiceEnum.DIBS_DEPODEVIR_CONFIRM_TRANS_OUTGOING_DB20_EMKT);
				ServiceExecuter.execute(orderSP);
			}
			catch (KSPException e) {
				// Yetkisi yok demektir işlemin devamına gerek yok...
				// Yetkisi olmadığı için exception throw etmiyoruz.
				if (e.getCode().equals(ErrorConstants.MY04_errorCode)) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
				else {
					throw e;
				}
			}
			if (spin.existsKey("FROM_CSV"))
				if (spin.getAsString("FROM_CSV").equals("TRUE"))
					DIBSUtil.createCSVLog(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID), spin.getAsString("ORDER_INDEX"), spin.getAsString("CSV_ROW"),
							_0000_errorCode, true);
		}
		catch (KSPException e) {
			DIBSUtil.call_NOTIFICATION(spin, spin.getAsString(DIBSConstants.DB_MESSAGE_ORDER_INDEX), e.getCode(), e.getMessage());
			MkkLogger.log(MkkLevel.WARN, null, e);
			if (spin.existsKey("FROM_CSV")) {
				if (spin.getAsString("FROM_CSV").equals("TRUE"))
					DIBSUtil.createCSVLog(spin.getAsString(DIBSConstants.DB_MESSAGE_MESSAGE_OID), spin.getAsString("ORDER_INDEX"), spin.getAsString("CSV_ROW"),
							e.getCode(), true);
			}

			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * DIBS_DEPODEVIR_PROCESS_DB18_CSV
	 * 
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_DEPODEVIR_PROCESS_DB18_CSV)
	public SP process_GIDEN_DEPODEVIR_CSV(SP orderSP) throws KSPException {
		SP orderResult = new SP();
		CsvReader csv = null;
		try {
			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			if (csv == null)
				throw new KSPException(ErrorConstants.KT101_errorCode, "");

			/**
			 * ORDER_COUNT bilgisi messages tablosuna yazılır
			 */
			SP orderCountSP = new SP();
			orderCountSP.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
			orderCountSP.put("ORDER_COUNT", CsvUtil.getCsvRowCount(csvString));
			orderCountSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
			ServiceExecuter.execute(orderCountSP);
			orderCountSP = null;

			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");
			while (csv.readRecord()) {

				try {
					SP order = new SP();
					String csvRow = "";
					csvRow = csv.getRawRecord();

					order.put("FROM_CSV", "TRUE");
					order.put("CSV_ROW", csvRow);
					order.put(DIBSConstants.DB_MESSAGE_MESSAGE_ID, orderSP.getAsString("MESSAGE_ID"));
					order.put(DIBSConstants.DB_MESSAGE_MESSAGE_OID, orderSP.getAsString("MESSAGE_OID"));
					order.put(DIBSConstants.DB_MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString("SENDER_MEMBER"));
					order.put(DIBSConstants.DB_MESSAGE_TYPE_CODE, orderSP.getAsString(DIBSConstants.DB_MESSAGE_TYPE_CODE));
					order.put(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE, orderSP.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER_TYPE));
					order.put(DIBSConstants.DB_MESSAGE_SENDER_USER, orderSP.getAsString(DIBSConstants.DB_MESSAGE_SENDER_USER));
					order.put(DIBSConstants.DB_MESSAGE_PURPOSE, orderSP.getAsString(DIBSConstants.DB_MESSAGE_PURPOSE));
					order.put(DIBSConstants.DB_MESSAGE_FUNCTION_OID, orderSP.getAsString(DIBSConstants.DB_MESSAGE_FUNCTION_OID));
					order.put(DIBSConstants.DB_MESSAGE_SENDER_REFERENCE, orderSP.getAsString(DIBSConstants.DB_MESSAGE_SENDER_REFERENCE));
					order.put("SENDER_MEMBER_ID", csv.get(1));
					SP branchSp = new SP();
					branchSp.put("MEMBER_ID", csv.get(1));

					branchSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					branchSp = ServiceExecuter.execute(branchSp);
					if (branchSp.existsAndNotBlank("BANK_BRANCH_CODE_OID"))
						order.put("SENDER_BRANCH_CODE", DIBSUtil.call_ACCOUNT_GET_BANK_BRANCH(branchSp.getAsString("BANK_BRANCH_CODE_OID")).getAsString("BANK_BRANCH_CODE"));
					else
						order.put("SENDER_BRANCH_CODE", "");
					
					order.put("SENDER_ACCOUNT_NO", csv.get(2));
					order.put("SENDER_SUB_ACCOUNT_NO", csv.get(3));

					if (csv.get(4).equals(TAKASBANK_EFT_CODE)) {
						if (csv.get(5).equals("77777") || csv.get(5).equals("88888") || csv.get(5).equals("99999") || csv.get(5).equals("90008")) {
							KSPException kse = new KSPException(DB031_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), csv.get(0), csvRow, kse);
							continue;
						}
					}

					order.put("RECEIVER_BANK_CODE", csv.get(4));
					order.put("RECEIVER_BRANCH_CODE", csv.get(5));
					order.put("MIC", csv.get(6));
					order.put("ISIN", csv.get(7));
					order.put("ADD_DEF_CODE", csv.get(8));
					order.put("AMOUNT", csv.get(9));
					order.put("ENTRY_DEPO_CODE", csv.get(10));
					order.put("PURCHASING_DATE", csv.get(11));
					order.put("INVESTOR_NAME", csv.get(12));
					order.put("PURCHASING_COST", csv.get(13));
					order.put("RCV_INV_ACCOUNT_NO", csv.get(14));
					order.put("DESCRIPTION", csv.get(15));
					order.put("ORDER_INDEX", csv.get(0));
					order.put("ORDER_NO", csv.get(0));

					order.setServiceName(MksServiceEnum.DIBS_DEPODEVIR_PROCESS_DB18);
					ServiceExecuter.executeInNewTx(order);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally { // for döngüsünün sonu
			if (csv != null) {
				csv.close();
			}
		}
		return orderResult;
	}
}