/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INSUFFICIENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_ACC_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER_ID;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.paging.HibernatePage;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.MsgOrderTaxInfos;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;
import tr.com.mkk.ksp.transfer.orm.SecTransEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 *
 */

public class KT10AU extends AuroraScreenUI {
	/**
	 * Ekran tarafından gönderen yatırımcı hesap numarası focus kaybettikten sonra çağrılan service Member transfer policy hakkında bilgileri döndürüyor... MKK_KT10AU_GET_MEMBER_TRANSFER_POLICY_000
	 * 
	 *
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_GET_MEMBER_TRANSFER_POLICY_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_GET_MEMBER_TRANSFER_POLICY_000)
 public static CSBag getMemberTransferPolicy(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		String defineMember = inBag.get("DEFINEMEMBER").toString();
		String definedMember = inBag.get("DEFINEDMEMBER").toString();
		Iterator<?> it = null;
		if (inBag.get("DEFINEMEMBER") == null) {
			ExceptionHandler.throwCSException("Kıymet gönderilecek üye tanımlı değil..");
		}
		// Eğer iki üye birbirinden farklı ise...
		if (!(defineMember.equals(definedMember) || defineMember.equalsIgnoreCase(definedMember))) {
			outBag.put("SAME_MEMBER", "N");
			Session session = null;
			try {
				MKKDateTime today = new MKKDateTime(true);
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select secPol from SecAcceptancePolicy as secPol " +
						"where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in " +
						"(select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap," +
						"Member as mbr1, Member as mbr2 " +
						"where sap.memberByForMbrIdOid = mbr2.objid and sap.memberByMbrIdOid = mbr1.objid " +
						"and mbr1.mbrId=:senderMember and mbr2.mbrId =:receiverMember " +
						"and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");
				query.setParameter("receiverMember", definedMember);
				query.setParameter("senderMember", defineMember);
				query.setParameter("today", today.toString());

				int index = 0;
				it = query.iterate();
				// Sorgulamadan sonuç gelmediyse
				// Kıymet alacak üye gönderen üye için politika tanımı
				// yapmadıysa..
				if (!it.hasNext()) {
					ExceptionHandler.throwCSException("Kıymet gönderilen üye kıymet gönderen üye için transfer politikası tanımı yapmamış..");
				}
				while (it.hasNext()) {
					SecAcceptancePolicy tranPolicy = (SecAcceptancePolicy) it.next();
					if (tranPolicy.getDirectSecTrans().equalsIgnoreCase(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE)) {
						outBag.put("TABLE", index, 0, "1");
						outBag.put("TABLE", index, 1, "DOĞRUDAN");
						index++;
					}
					else {
						if (TransferUtil.isDirectTransferAcceptableAtLeastOneInvestorWhenDirectTransferNotAcceptableByMember(defineMember,
								definedMember)) {
							outBag.put("TABLE", index, 0, "1");
							outBag.put("TABLE", index, 1, "DOĞRUDAN");
							index++;
						}
					}
					if (tranPolicy.getDirectApproval().equalsIgnoreCase(KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH)) {
						outBag.put("DIRECT_TRANSFER_METHOD", KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH);
					}
					else {
						outBag.put("DIRECT_TRANSFER_METHOD", KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ACCOUNT_AND_NAME_REQUIRED);
					}
					if (tranPolicy.getCaTransAccpt().equalsIgnoreCase(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE)) {
						outBag.put("TABLE", index, 0, "2");
						outBag.put("TABLE", index, 1, "KARŞI ÜYE ONAYLI");
						index++;
					}
					if (tranPolicy.getKuoBorcKabul().equalsIgnoreCase(KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ONLY_ACCOUNT_ENOUGH)) {
						outBag.put("CPA_TRANSFER_METHOD", KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ONLY_ACCOUNT_ENOUGH);
					}
					else {
						outBag.put("CPA_TRANSFER_METHOD", KSPConstants.COUNTER_PARTY_APPROVED_TRANSFER_ACCEPTANCE_ACCOUNT_AND_NAME_REQUIRED);
					}
					if (tranPolicy.getMixTransAccpt().equalsIgnoreCase(KSPConstants.mixTransApp)) {
						outBag.put("TABLE", index, 0, "4");
						outBag.put("TABLE", index, 1, "KARMA");
						index++;
					}
					if (tranPolicy.getInvVisible().equalsIgnoreCase(KSPConstants.transferPolicyInvestorVisible)) {
						outBag.put("ISIM_GORUNTULENSIN_MI", "1");
					}
					else {
						outBag.put("ISIM_GORUNTULENSIN_MI", "0");
					}
				}

			}
			catch (HibernateException e) {
				MkkLogger.log(null, e);
				ExceptionHandler.throwCSException("Data yapısında Database ile yapısal farklılık var.." + e.getMessage());
			}

			finally {
				HibernateUtil.closeIterator(it);

			}
		} // üyelerin aynı olup olmadığına bakan if
		else {
			outBag.put("SAME_MEMBER", "Y");
			outBag.put("TABLE", 0, 0, "1");
			outBag.put("TABLE", 0, 1, "DOĞRUDAN");
			outBag.put("DIRECT_TRANSFER_METHOD", KSPConstants.DIRECT_TRANSFER_ACCEPTANCE_METHOD_ONLY_ACCOUNT_NO_ENOUGH);
			outBag.put("ISIM_GORUNTULENSIN_MI", "1");
		}
		return outBag;
	}

	/**
	 * Aurora ekranından gelen bilgilerin kontrol edildiği method
	 * 
	 * @param inBag
	 * @throws CSException
	 */
	public static void validate(CSBag inBag) throws CSException {
		try {
			String senderSubAccNo     = inBag.get("SENDER_INVESTOR_SUB_ACC_NO").toString();
			
			int micColumn       = 0;
			int isinColumn      = 1;
			int secAddDefColumn = 2;
			int transUnitColumn = 4;
			
			boolean tabloda_dolu_olan_deger_var_mi = false;

			for (int i = 0; i < inBag.getSize("INVESTOR_ACC_TABLE"); i++) {

				if (!(inBag.get("INVESTOR_ACC_TABLE", i, transUnitColumn).toBigDecimal().compareTo(new BigDecimal(0)) == 0)) {
					// if (TransferConstants.KT_PARTIAL_TRANSFER_YES.equals(inBag.get("PARTIAL_TRANSFER").toString()) && inBag.get("INVESTOR_ACC_TABLE", i, secAddDefColumn).toString().length() > 1
					// && TransferConstants.EK_TANIM_BAGLAM.equals(inBag.get("INVESTOR_ACC_TABLE", i, secAddDefColumn).toString().substring(1, 2)))
					// throw new KSPException(ErrorConstants.KT150_errorCode, "");
					tabloda_dolu_olan_deger_var_mi = true;
					if (inBag.get("INVESTOR_ACC_TABLE", i, micColumn).toString().equals("")) {
						ExceptionHandler.throwCSException("MIC kodu bilgisi bulunamadı.");
					}
					if (inBag.get("INVESTOR_ACC_TABLE", i, isinColumn).toString().equals("")) {
						ExceptionHandler.throwCSException("ISIN kodu bilgisi bulunamadı.");
					}
					if (inBag.get("INVESTOR_ACC_TABLE", i, secAddDefColumn).toString().equals("")) {
						ExceptionHandler.throwCSException("Ektanım kodu bilgisi bulunamadı.");
					}
				}
			}
			
			if (!tabloda_dolu_olan_deger_var_mi) 
				ExceptionHandler.throwCSException("Tablodan kıymet transferi için kaydedilecek adet tutarına sahip bir emir bilgisi gelmedi.");

			if (!(inBag.get("RCV_INVESTOR_REG_NO").toString().length() == 8 || inBag.get("RCV_INVESTOR_REG_NO").toString().length() == 0)) 
				ExceptionHandler.throwCSException("Sicil bilgisi 8 haneden oluşmalı, yada girilmemelidir.");
			
			if (senderSubAccNo.equals("") || senderSubAccNo == null) 
				ExceptionHandler.throwCSException("Gönderen althesap bilgisi bulunamadı.");
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	/**
	 * Ekran tarafından basılan tuşu karşılayan service
	 * 
	 * MKK_KT10_SAVE_000
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_SAVE_000)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String message = "";
		int orderIndex = 1;
		try {
			// Gerekli bilgilerin olup olmadığını kontrol edecek...
			validate(inBag);
			// Gelen işlem için hangi purpose istenmiş
			// Mesaj kayıt işlemi..
			SP spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER, TransferConstants.PURPOSE_NEW_TRANSFER);

			String processToEndAuthFlag = TransferConstants.PROCESS_TO_END_FLAG_IS_TRUE;

			String msgFunctionOid = spout.getAsString(TransferConstants.MESSAGE_FUNCTION_OID);

			SP spin = new SP();

			int micColumn = 0;
			int isinColumn = 1;
			int secAddDefCodeColumn = 2;
			int transUnitColumn = 4;
			int sdrInvTaxNo = 5;
			int purchasingDateColumn = 6;
			int purchasingUnitCostColumn = 7;
			int taxRate = 8;
			// Emir numarası vermek için

			String error_code = "N";

			// Kaç adet order geldiğine ekrandan gelen tabloya göre karar
			// verilecek
			int transferedSecurityTypeCount = inBag.getSize("INVESTOR_ACC_TABLE");
			for (int i = 0; i < transferedSecurityTypeCount; i++) {
				if (!(inBag.get("INVESTOR_ACC_TABLE", i, transUnitColumn).toBigDecimal().compareTo(new BigDecimal(0)) == 0)) {
					try {

						spout.put(TransferConstants.MESSAGE_FUNCTION_OID, msgFunctionOid);

						// Mesaja ilişkin bilgiler
						spin.putAll(spout);

						spin.put(TransferConstants.MESSAGE_PURPOSE, TransferConstants.PURPOSE_NEW_TRANSFER);

						// Order'dan bağımsız olarak alınan bilgiler..
						spin.put(TransferConstants.KT_TRANSFER_TYPE, inBag.get(TransferConstants.KT_TRANSFER_TYPE).toString());
						spin.put(TransferConstants.KT_TRANSFER_DATE, new MKKDateTime(true).toDateString());
						spin.put(TransferConstants.KT_VALOR_DATE, inBag.get(TransferConstants.KT_VALOR_DATE).toString());
						spin.put(TransferConstants.KT_SECURITY_SENDER_MEMBER, inBag.get(TransferConstants.KT_SECURITY_SENDER_MEMBER).toString());
						spin.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_REFERENCE, inBag.get("SENDER_REFERENCE").toString());
						spin.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER, inBag.get("SENDER_INVESTOR_ACC_NO").toString());
						spin.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_SUB_ACCOUNT_NUMBER,
						        inBag.get("SENDER_INVESTOR_SUB_ACC_NO").toString());
						spin.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_REFERENCE, inBag.get("SENDER_INVESTOR_REF").toString());
						spin.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_KEY, "1");
						spin.put(TransferConstants.KT_SECURITY_SENDER_MEMBER_DESCRIPTION, inBag.get("SENDER_MEMBER_DESC").toString());
						spin.put(TransferConstants.KT_SECURITY_SENDER_INVESTOR_DESCRIPTION, inBag.get("SENDER_INVESTOR_DESC").toString());
						spin.put("SENDER_INVESTOR_REG_NO", inBag.get("SENDER_INVESTOR_REG_NO").toString());
						spin.put(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID,
						        inBag.get(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID).toString());
						// eğer transfer tipi doğrudan,mix veya karşı üye onaylı
						// ise aşağıdaki tagler olmalı..
						if (inBag.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_COUNTER_PARTY_APPROVED)
						        || inBag.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_DIRECT)
						        || inBag.get(TransferConstants.KT_TRANSFER_TYPE).toString().equals(KSPConstants.TRANSFER_TYPE_MIX)) {
							spin.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REFERENCE, inBag.get("RCV_INVESTOR_REF").toString());
							spin.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO, inBag.get("RCV_INVESTOR_ACC_NO").toString());
							spin.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SUB_ACCOUNT_NO, inBag.get("RCV_INVESTOR_SUB_ACC_NO").toString());
							spin.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_NAME, inBag.get("RCV_INVESTOR_NAME").toString());
							spin.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_SURNAME, inBag.get("RCV_INVESTOR_SURNAME").toString());
							spin.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_TITLE, inBag.get("RCV_INVESTOR_TITLE").toString());
							spin.put(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_REGISTRATION_NUMBER,
							        inBag.get("RCV_INVESTOR_REG_NO").toString());
						}
						spin.put(TransferConstants.KT_TRANSFER_REASON, inBag.get(TransferConstants.KT_TRANSFER_REASON).toString());
						spin.put(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE, inBag.get(TransferConstants.KT_TRANSFER_BLOCKAGE_CODE).toString());
						spin.put(TransferConstants.KT_TRANSFER_EXPIRY_DATE, inBag.get(TransferConstants.KT_TRANSFER_EXPIRY_DATE).toString());
						spin.put(TransferConstants.KT_IMMEDIATE_TRANSFER, KSPConstants.TRANSFER_IS_NOT_IMMEDIATE);

						if (!inBag.get(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE).toBoolean()) {
							spin.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, KSPConstants.TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
						}
						else {
							spin.put(TransferConstants.KT_TRANSFER_PARTIAL_BLOCKAGE, KSPConstants.TRANSFER_IS_PARTIAL_BLOCKAGE);
						}
						if (inBag.get(TransferConstants.KT_FIRST_EXECUTION_TIME).toString().equals("")) {
							spin.put(TransferConstants.KT_FIRST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_START_TIME);
						}
						else {
							spin.put(TransferConstants.KT_FIRST_EXECUTION_TIME, inBag.get(TransferConstants.KT_FIRST_EXECUTION_TIME).toString());
						}
						if (inBag.get(TransferConstants.KT_LAST_EXECUTION_TIME).toString().equals("")) {
							spin.put(TransferConstants.KT_LAST_EXECUTION_TIME, KSPConstants.DEFAULT_INST_END_TIME);
						}
						else {
							spin.put(TransferConstants.KT_LAST_EXECUTION_TIME, inBag.get(TransferConstants.KT_LAST_EXECUTION_TIME).toString());
						}
						if (!inBag.get(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER).toBoolean()) {
							spin.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, KSPConstants.TRANSFER_IS_NOT_PARTIAL_TRANSFER);
						}
						else {
							spin.put(TransferConstants.KT_TRANSFER_PARTIAL_TRANSFER, KSPConstants.TRANSFER_IS_PARTIAL_TRANSFER);
						}
						if (!inBag.get(TransferConstants.KT_GUARANTEE_TRANSFER).toBoolean()) {
							spin.put(TransferConstants.KT_GUARANTEE_TRANSFER, KSPConstants.TRANSFER_IS_NOT_GUARANTEED);
						}
						else {
							spin.put(TransferConstants.KT_GUARANTEE_TRANSFER, KSPConstants.TRANSFER_IS_GUARANTEED);
						}
						if (inBag.get(TransferConstants.KT_PRIORITY).toString().equals("")) {
							spin.put(TransferConstants.KT_PRIORITY, "50");
						}
						else {
							spin.put(TransferConstants.KT_PRIORITY, inBag.get(TransferConstants.KT_PRIORITY).toString());
						}

						if (inBag.existsBagKey("MSG_ID")) {
							spin.put(TransferConstants.KT_CORRECTION_MSG_ID, inBag.get("MSG_ID").toString());
						}

						if (inBag.existsBagKey("MSG_ORDER_NO")) {
							spin.put(TransferConstants.KT_CORRECTION_ORDER_NO, inBag.get("MSG_ORDER_NO").toString());
						}

						spin.put(TransferConstants.KT_PROCESS_TO_END_AUTH_FLAG, processToEndAuthFlag);
						spin.put("ORDER_INDEX", orderIndex);
						spin.put(TransferConstants.KT_SECURITY_MIC_CODE, inBag.get("INVESTOR_ACC_TABLE", i, micColumn).toString());
						spin.put(TransferConstants.KT_SECURITY_ISIN_CODE, inBag.get("INVESTOR_ACC_TABLE", i, isinColumn).toString());
						spin.put(TransferConstants.KT_SECURITY_ADD_DEF_CODE, inBag.get("INVESTOR_ACC_TABLE", i, secAddDefCodeColumn).toString());
						if (!inBag.get("INVESTOR_ACC_TABLE", i, purchasingDateColumn).toString().equals(""))
							spin.put(TransferConstants.KT_PURCHASING_DATE, inBag.get("INVESTOR_ACC_TABLE", i, purchasingDateColumn).toString());

						if (!inBag.get("INVESTOR_ACC_TABLE", i, purchasingUnitCostColumn).toString().equals(""))
							spin.put(TransferConstants.KT_PURCHASING_COST, inBag.get("INVESTOR_ACC_TABLE", i, purchasingUnitCostColumn).toString());
						else
							spin.put(TransferConstants.KT_PURCHASING_COST, "0.00");

						if (!inBag.get("INVESTOR_ACC_TABLE", i, sdrInvTaxNo).toString().equals(""))
							spin.put(TransferConstants.KT_SENDER_INV_TAX_NO, inBag.get("INVESTOR_ACC_TABLE", i, sdrInvTaxNo).toString());

						if (!inBag.get("INVESTOR_ACC_TABLE", i, taxRate).toString().equals(""))
							spin.put(TransferConstants.KT_TAX_RATE, inBag.get("INVESTOR_ACC_TABLE", i, taxRate).toString());
						else
							spin.put(TransferConstants.KT_TAX_RATE, "0.00");

						spin.put(TransferConstants.KT_TRANSFER_AMOUNT, inBag.get("INVESTOR_ACC_TABLE", i, transUnitColumn).toString());

						spin.setServiceName(MksServiceEnum.KT_NEW_TRANSFER);

						spin.put(TransferConstants.KT_MSG_CHANNEL, String.valueOf(BaseConstants.CHANNEL_SCREEN));

						ServiceExecuter.execute(spin);

					}
					catch (KSPException e) {
						ExceptionHandler.throwException(e);

					}
					orderIndex++;
				}
			}
			message = " Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";

			outBag.put("CORE_MESSAGE", message);
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
			outBag.put("ERROR", error_code);
			outBag.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız " + orderIndex + ". emirde hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}
		return outBag;
	}

	/**
	 * Ekran tarafından yatırımcının Gerçek / Tüzel olduğu bilgisinin öğrenilmesinde kullanılacak MKK_KT10AU_GET_SENDER_MEMBER_INFORMATION
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_GET_SENDER_MEMBER_INFORMATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_GET_SENDER_MEMBER_INFORMATION)
 public static CSBag getSenderMemberInformation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sdrInvestorIn = new SP();
		SP sdrInvestorOut = new SP();
		try {
			sdrInvestorIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			sdrInvestorIn.put("MEMBER_ID", inBag.get("MEMBER_CODE").toString());
			sdrInvestorIn.put("ACC_NO", inBag.get("ACCOUNT_NO").toString());
			try {
				sdrInvestorOut = ServiceExecuter.execute(sdrInvestorIn);
			}
			catch (KSPException e) {
				handleException(e);
			}

			// Hesaba tanımlı kimlik varsa..
			if (!sdrInvestorOut.isEmpty()) {
				outBag.put("NAME", sdrInvestorOut.getAsString("LIST", 0, "FIRST_NAME"));
				outBag.put("SURNAME", sdrInvestorOut.getAsString("LIST", 0, "LAST_NAME"));
				outBag.put("TITLE", sdrInvestorOut.getAsString("LIST", 0, "TITLE"));
				outBag.put("SICIL", sdrInvestorOut.getAsString("LIST", 0, "REG_NO"));
				if (sdrInvestorOut.getAsString("LIST", 0, "GERCEK_TUZEL").equals("R")) {
					outBag.put("MEMBER_IDENTITY", KSPConstants.KIMLIK_GERCEK);
				}
				else {
					outBag.put("MEMBER_IDENTITY", KSPConstants.KIMLIK_TUZEL);
				}
			}
			else {
				outBag.put("NAME", "");
				outBag.put("SURNAME", "");
				outBag.put("TITLE", "");
				outBag.put("SICIL", "");
				outBag.put("MEMBER_IDENTITY", "0");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekran tarafından yatırımcının Gerçek / Tüzel olduğu bilgisinin öğrenilmesinde kullanılacak MKK_KT10AU_GET_SENDER_MEMBER_INFORMATION
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_GET_SENDER_MEMBER_INFORMATION_UPDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_GET_SENDER_MEMBER_INFORMATION_UPDATE)
	public static CSBag getSenderMemberInformationForUpdate(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		SP sdrInvestorIn = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<SecTransEntry> query = session.createQuery("select sc from SecTransEntry as sc where sc.objid=:objid ");
			query.setParameter("objid", inBag.get("OBJ").toString());
			query.setMaxResults(1);
			List<SecTransEntry> it = query.list();
			if (it.isEmpty())
				throw new KSPException(ErrorConstants.M008_errorCode, "İlgili emrin kaydı bulunamadı..");

			if (it.size() == 1) {
				SecTransEntry secTransfer = it.get(0);
				outBag.put("NAME", secTransfer.getRcvFname());
				outBag.put("SURNAME", secTransfer.getRcvLname());
				outBag.put("TITLE", secTransfer.getRcvTitle());
				outBag.put("SICIL", (secTransfer.getRcvRegNo().compareTo(new BigDecimal(-1)) == 0) ? "" : secTransfer.getRcvRegNo().toString());
			}

			sdrInvestorIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			sdrInvestorIn.put("MEMBER_ID", inBag.get("MEMBER_CODE").toString());
			sdrInvestorIn.put("ACC_NO", inBag.get("ACCOUNT_NO").toString());
			SP sdrInvestorOut = ServiceExecuter.execute(sdrInvestorIn);

			// Hesaba tanımlı kimlik varsa..
			if (!sdrInvestorOut.isEmpty()) {
				if (sdrInvestorOut.getAsString("LIST", 0, "GERCEK_TUZEL").equals("R")) {
					outBag.put("MEMBER_IDENTITY", KSPConstants.KIMLIK_GERCEK);
				}
				else {
					outBag.put("MEMBER_IDENTITY", KSPConstants.KIMLIK_TUZEL);
				}
			}
			else {
				outBag.put("MEMBER_IDENTITY", "0");
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekran tarafından YATIRIMCI PORTFÖY tuşunu karşılayan service: MKK_KT10AU_INVESTOR_BALANCE_000
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_INVESTOR_BALANCE_000, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_INVESTOR_BALANCE_000)
 public static CSBag getInvestorAccountBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP balanceIn = new SP();
		SP balanceOut = new SP();
		try {
			createRemoteCallLog(inBag);
			String altHesapNo = null;
			if (inBag.get("ALT_HESAP_NO").toString().equals("")) {
				altHesapNo = "SERB";
			}
			if (inBag.get("ALT_HESAP_NO").toString().equals("ALL")) {
				altHesapNo = "ALL";
			}
			else {
				altHesapNo = inBag.get("ALT_HESAP_NO").toString();
			}
			balanceIn.put("MEMBER_CODE", inBag.get("MEMBER_CODE").toString());
			balanceIn.put("ACCOUNT_ID", inBag.get("HESAP_NO").toString());
			if (!altHesapNo.equals("ALL"))
				balanceIn.put("SUBACCOUNT_ID", altHesapNo);
			balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_ACCOUNT_IN_MEMBER_BALANCE);
			try {
				balanceOut = ServiceExecuter.execute(balanceIn);
			}
			catch (Exception e) {
				handleException(e);
			}
			String degerVar = "N";
			int index = 0;
			for (int i = 0; i < balanceOut.getSize("BALANCE"); i++) {
				if (new BigDecimal(balanceOut.getAsString("BALANCE", i, "BALANCE")).compareTo(new BigDecimal("0")) > 0) {
					outBag.put("TABLE", index, "MIC", balanceOut.getAsString("BALANCE", i, "MIC"));
					outBag.put("TABLE", index, "ISIN", balanceOut.getAsString("BALANCE", i, "ISIN"));
					outBag.put("TABLE", index, "EK_TANIM", balanceOut.getAsString("BALANCE", i, "ADD_DEF_CODE"));
					outBag.put("TABLE", index, "BAKIYE", balanceOut.getAsString("BALANCE", i, "BALANCE"));
					outBag.put("TABLE", index, "ACC", inBag.get("HESAP_NO").toString());
					outBag.put("TABLE", index, "SUB_ACC", balanceOut.getAsString("BALANCE", i, "SUB_ACC_CODE"));
					index++;
					degerVar = "Y";
				}
			}
			if (degerVar.equals("N")) {
				ExceptionHandler.throwCSException("Seçilen Hesap ve Alt hesap için bakiye bilgisi bulunamadı...");
			}
			outBag.put("BAKIYE_VAR", degerVar);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Henüz Tamamlanmamış transferlerin listesini ekrana gönderir. MKK_KT10AU_GET_TRANS_LIST_FOR_UPDATE_WITHOUT_ERROR
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_GET_TRANS_LIST_FOR_UPDATE_WITHOUT_ERROR, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_GET_TRANS_LIST_FOR_UPDATE_WITHOUT_ERROR)
 public static CSBag getTransferListWithoutError(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		List<?> list = null;
		try {
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageCount = inBag.get("PAGE_COUNT").toInteger();
			String pageType = inBag.get("PAGE_TYPE").toString();
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select sc from SecTransEntry as sc where sc.sdrMbrIdOid=:mbridOid "
					+ "and sc.opStat=:transfer_statu_correct "
					+ "and sc.errorCode=:error "
					+ "and sc.latestDate >=:today");

			String sdrMbrId = inBag.get("INST_CODE").toString();
			String sdrMbrIdOid = TransferUtil.call_ACCOUNT_GET_MEMBER(sdrMbrId, "").getAsString("MBR_OID");
			query.setParameter("mbridOid", sdrMbrIdOid);
			query.setParameter("transfer_statu_correct", KSPConstants.ORDER_STATUE_SEND_TO_UPDATE_WHEN_CONFIRMATION);
			query.setParameter("error", ErrorConstants._0000_errorCode);
			query.setParameter("today", new MKKDateTime().getTime());

			if (TransferConstants.FIRST_PAGE.equals(pageType))
				pageNumber = 1;
			else if (TransferConstants.NEXT_PAGE.equals(pageType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (TransferConstants.PREV_PAGE.equals(pageType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (TransferConstants.LAST_PAGE.equals(pageType))
				pageNumber = pageCount;

			outBag.put("PAGE_NUMBER", pageNumber);
			int PageSize = Integer.parseInt(TransferConstants.KT10_PAGE_SIZE);
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, PageSize);
			if (TransferConstants.FIRST_PAGE.equals(pageType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}

			outBag.put("PAGE_COUNT", pageCount);

			list = page.getContent();

			for (int index = 0; index < list.size(); index++) {
				SecTransEntry secTrans = (SecTransEntry) list.get(index);
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "OBJ_ID", secTrans.getObjid());

				SP messageSP = new SP();
				messageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				messageSP.put("MESSAGE_OID", secTrans.getMsgIdOid());
				messageSP = ServiceExecuter.execute(messageSP);

				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "Message", messageSP.getAsString("MESSAGE_ID"));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "MessageRef", messageSP.getAsString("SENDER_REFERENCE"));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "Order", secTrans.getMsgSeqNo().toString());
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "ValorDate", secTrans.getValorDate());
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "SenderAccount",
				        TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(sdrMbrId, secTrans.getSdrInvAccNoOid()));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "SenderSubAcc",
				        TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(secTrans.getSdrInvSubaccNoOid()).getAsString("subAccCode"));

				String rcvMbrId = TransferUtil.call_ACCOUNT_GET_MEMBER("", secTrans.getRcvMbrIdOid()).getAsString("MBR_ID");

				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "ReceiverIntInst", rcvMbrId);
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "ReceiverAcc",
				        TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(rcvMbrId, secTrans.getRcvInvAccNoOid()));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "ReceiverSubAcc",
				        TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(secTrans.getRcvInvSubaccNoOid()).getAsString("subAccCode"));

				SP isinSp = new SP();
				isinSp.put("ISIN_MIC_OID", secTrans.getIsinMicOid());
				isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinSp = ServiceExecuter.execute(isinSp);

				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "ISIN", isinSp.getAsString("ISIN"));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "MIC", isinSp.getAsString("MIC"));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "SecAddDef", TransferUtil
				        .call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(secTrans.getAddDefCodeOid()).getAsString("ADD_DEF_CODE"));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "NumberTransfered", secTrans.getTransAmount().toString());
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "TransferType",
				        TransferUtil.getTransferTypeDescription(secTrans.getSecTransOpType()));
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "IntInstRef", secTrans.getSdrRef());
				outBag.put("OTABLE", (pageNumber - 1) * PageSize + index, "Description", secTrans.getSdrInvText());
			}
		}

		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Transfer detayının öğrenilmesinde kullanılacak
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_GET_TRANSFER_DETAIL_INFORMATION_FOR_UPDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_GET_TRANSFER_DETAIL_INFORMATION_FOR_UPDATE)
	public static CSBag getDetailTransferInformationForUpdate(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		if (inBag.get("OBJ") == null)
			ExceptionHandler.throwCSException("Emir no seçilemedi.");

		try {
			Session session = HibernateUtil.getSession();
			
			Query<SecTransEntry> query = session.createQuery("select sc from SecTransEntry as sc where sc.objid=:objid ");
			query.setParameter("objid", inBag.get("OBJ").toString());
			query.setMaxResults(1);
			List<SecTransEntry> it = query.list();
			if (it.isEmpty())
				throw new KSPException(ErrorConstants.M008_errorCode, "İlgili emrin kaydı bulunamadı..");
			
			if (it.size() == 1) {
				SecTransEntry secTransfer = it.get(0);
				String msgId = TransferUtil.call_COMMON_GET_MESSAGE(secTransfer.getMsgIdOid());

				outBag.put("MSG_ID", msgId);
				outBag.put("MSG_ORDER_NO", secTransfer.getMsgSeqNo().toString());
				outBag.put("dtvalortarihi", secTransfer.getValorDate());
				outBag.put("dtexpirydate", secTransfer.getLatestDate());
				outBag.put("txtdevirnedeni", secTransfer.getTransReason());
				outBag.put("txttransfertipi", secTransfer.getSecTransOpType());
				outBag.put("txtblokedurumu", secTransfer.getBlockageCode());
				outBag.put("timeilksaat", secTransfer.getEarliestTime());
				outBag.put("timesonsaat", secTransfer.getLatestTime());
				String sdrMbrId = TransferUtil.call_ACCOUNT_GET_MEMBER("", secTransfer.getSdrMbrIdOid()).getAsString("MBR_ID");
				String sdrAccNo = TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(sdrMbrId, secTransfer.getSdrInvAccNoOid());
				outBag.put("txtuye", sdrMbrId);
				outBag.put("txtuyeonceligi", secTransfer.getMbrPriority().toString());
				outBag.put("txtgonderenuyeaciklama", secTransfer.getSdrMbrText());
				outBag.put("txtgonderenyatirimcihesapno", sdrAccNo);
				outBag.put("tvtgonderenyatirimcireferans", secTransfer.getSdrRef());
				outBag.put("txtgonderenyatirimciaciklama", secTransfer.getSdrInvText());
				outBag.put("txtgonderenyatirimcialthesapno", TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(secTransfer.getSdrInvSubaccNoOid()).getAsString("subAccCode"));

				/**
				 * ACCOUNT_GET_MEMBER input : OID input : OID , MBR_TYPE_CODE input : MEMBER_ID input : MEMBER_ID MBR_TYPE_CODE input : MBR_TYPE_CODE output : MBR_OID, MBR_ID, MBR_OP_STAT,
				 * MBR_TYPE_CODE,MBR_CLASS_CODE
				 */
				SP receiverMemberSP = new SP();
				receiverMemberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				receiverMemberSP.put("OID", secTransfer.getRcvMbrIdOid());
				receiverMemberSP = ServiceExecuter.execute(receiverMemberSP);
				if (receiverMemberSP.isEmpty())
					throw new KSPException(ErrorConstants.U001_errorCode, "Alan üye MKK sisteminde tanımlı değil");

				String rcvMbrId = receiverMemberSP.getAsString("MBR_ID");
				outBag.put("txtalanüye", rcvMbrId);
				outBag.put("txtalanuyeunvan", receiverMemberSP.getAsString("MBR_TITLE"));
				outBag.put("txtalanyatirimcihesapno", TransferUtil.call_ACCOUNT_GET_MBR_ACCNO(rcvMbrId, secTransfer.getRcvInvAccNoOid()));
				outBag.put("txtalanyatirimcialthesapno",TransferUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(secTransfer.getRcvInvSubaccNoOid()).getAsString("subAccCode"));
				
				SP isinSp = new SP();
				isinSp.put("ISIN_MIC_OID", secTransfer.getIsinMicOid());
				isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinSp = ServiceExecuter.execute(isinSp);

				outBag.put("TABLE", 0, "MIC", isinSp.getAsString("MIC"));
				outBag.put("TABLE", 0, "ISIN", isinSp.getAsString("ISIN"));
				outBag.put("TABLE", 0, "EK_TANIM", TransferUtil.call_SECURITIES_GET_ADDITIONAL_DEF_SERVICE_FROM_OID(secTransfer.getAddDefCodeOid()).getAsString("ADD_DEF_CODE"));

				MsgOrderTaxInfos msgOrderTaxInfos = TransferUtil.getMsgOrderTaxInfos(msgId, secTransfer.getMsgSeqNo().intValue());

				// GELİR VERGİSİ
				outBag.put("TABLE", 0, TransferConstants.KT_PURCHASING_DATE, msgOrderTaxInfos.getPurchasingDate());
				if (msgOrderTaxInfos.getPurchasingCost() == null)
					outBag.put("TABLE", 0, TransferConstants.KT_PURCHASING_COST, "");
				else
					outBag.put("TABLE", 0, TransferConstants.KT_PURCHASING_COST, msgOrderTaxInfos.getPurchasingCost().toString());
				
				outBag.put("TABLE", 0, TransferConstants.KT_SENDER_INV_TAX_NO, msgOrderTaxInfos.getSenderInvsTaxNo());
				
				if (msgOrderTaxInfos.getTaxRate() == null)
					outBag.put("TABLE", 0, TransferConstants.KT_TAX_RATE, "");
				else
					outBag.put("TABLE", 0, TransferConstants.KT_TAX_RATE, msgOrderTaxInfos.getTaxRate().toString());

				// İlgili hesaptaki bakiye bilgisi
				SP balanceIn = new SP();
				balanceIn.put("MBR_ID_OID", secTransfer.getSdrMbrIdOid());
				balanceIn.put("ACCOUNT_OID", secTransfer.getSdrInvAccNoOid());
				balanceIn.put("SUBACCOUNT_OID", secTransfer.getSdrInvSubaccNoOid());
				balanceIn.put("ISIN_MIC_OID", secTransfer.getIsinMicOid());
				balanceIn.put("ADD_DEF_CODE_OID", secTransfer.getAddDefCodeOid());
				balanceIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				SP balanceOut = ServiceExecuter.execute(balanceIn);
				
				if (balanceOut.get("BALANCE_COUNT").toInteger() == 0) {
					outBag.put("TABLE", 0, "BAKIYE", "0");
				}
				else {
					outBag.put("TABLE", 0, "BAKIYE", balanceOut.getAsString("BALANCE"));
				}

				outBag.put("TABLE", 0, "ADET", secTransfer.getTransAmount().toString());
				if (secTransfer.getParcaliBlokaj().equals("Y")) {
					outBag.put("bgparcaliblokaj", "1");
				}
				else {
					outBag.put("bgparcaliblokaj", "0");
				}
				
				if (secTransfer.getParcaliTrans().equals("Y")) {
					outBag.put("bgparcalitransfer", "1");
				}
				else {
					outBag.put("bgparcalitransfer", "0");
				}
				
				if (secTransfer.getGuaranteed().equals("Y")) {
					outBag.put("bggarantili", "1");
				}
				else {
					outBag.put("bggarantili", "0");
				}
				
				SP sdrInvestorIn = new SP();
				sdrInvestorIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
				sdrInvestorIn.put("MEMBER_ID", sdrMbrId);
				sdrInvestorIn.put("ACC_NO", sdrAccNo);
				SP sdrInvestorOut = ServiceExecuter.execute(sdrInvestorIn);
				
				if (sdrInvestorOut.existsAndNotBlank("LIST", 0, "FIRST_NAME"))
					outBag.put("txtgonderenyatirimciad", sdrInvestorOut.getAsString("LIST", 0, "FIRST_NAME"));
				else
					outBag.put("txtgonderenyatirimciad", "");
				if (sdrInvestorOut.existsAndNotBlank("LIST", 0, "LAST_NAME"))
					outBag.put("txtgonderenyatirimcisoyad", sdrInvestorOut.getAsString("LIST", 0, "LAST_NAME"));
				else
					outBag.put("txtgonderenyatirimcisoyad", "");
				if (sdrInvestorOut.existsAndNotBlank("LIST", 0, "TITLE"))
					outBag.put("txtgonderenyatirimciunvan", sdrInvestorOut.getAsString("LIST", 0, "TITLE"));
				else
					outBag.put("txtgonderenyatirimciunvan", "");
				if (sdrInvestorOut.existsAndNotBlank("LIST", 0, "REG_NO"))
					outBag.put("txtgonderenmkksicilno", sdrInvestorOut.getAsString("LIST", 0, "REG_NO"));
				else
					outBag.put("txtgonderenmkksicilno", "");

				if (secTransfer.getRcvInvAccNoOid() != null) {
					outBag.put("txtalanyatirimciad", secTransfer.getRcvFname());
					outBag.put("txtalanyatirimcisoyad", secTransfer.getRcvLname());
					outBag.put("txtalanyatirimciunvan", secTransfer.getRcvTitle());
					outBag.put("txtalanmkksicilno", (secTransfer.getRcvRegNo().compareTo(new BigDecimal(-1)) == 0) ? "" : secTransfer.getRcvRegNo().toString());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		if (!outBag.getAllKeys().hasMoreElements()) {
			MkkLogger.log(MkkLevel.WARN, "Emir detayı bulunamadı..");
			ExceptionHandler.throwCSException("Emir detayı bulunamadı..");
		}
		
		return outBag;
	}

	/**
	 * Yatırımcının hesabında yeterli bakiye olup olmadığı için kullanılacak servis
	 * 
	 * @param inBag
	 * @return
	 * @throws Exception
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_IS_BALANCE_SUFFICIENT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_IS_BALANCE_SUFFICIENT)
	public static CSBag isBalanceSufficientForThisTransfer(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		int amountColumn = 3;
		int transUnitColumn = 4;

		String senderMbrId = inBag.existsBagKey(PARAM_KEY_SENDER_MEMBER_ID) ? inBag.get(PARAM_KEY_SENDER_MEMBER_ID).toString() : "";
		String rcvMbrId = inBag.existsBagKey(PARAM_KEY_RCV_MEMBER_ID) ? inBag.get(PARAM_KEY_RCV_MEMBER_ID).toString() : "";
		try {
			SP isMbrUpakSP = new SP();
			isMbrUpakSP.put(PARAM_KEY_SENDER_MEMBER, senderMbrId);
			isMbrUpakSP.put(PARAM_KEY_RECEIVER_MEMBER, rcvMbrId);
			isMbrUpakSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_IS_MBR_UPAK);
			isMbrUpakSP = ServiceExecuter.execute(isMbrUpakSP);
			boolean checkMic = isMbrUpakSP.get(PARAM_KEY_RESULT).toBoolean();

			int transferedSecurityTypeCount = inBag.getSize(PARAM_KEY_INVESTOR_ACC_TABLE);
			for (int i = 0; i < transferedSecurityTypeCount; i++) {
				if ((inBag.get(PARAM_KEY_INVESTOR_ACC_TABLE, i, transUnitColumn).toBigDecimal().compareTo(BigDecimal.ZERO) != 0)) {
					if (inBag.get(PARAM_KEY_INVESTOR_ACC_TABLE, i, amountColumn).toBigDecimal()
					        .compareTo(inBag.get(PARAM_KEY_INVESTOR_ACC_TABLE, i, transUnitColumn).toBigDecimal()) < 0) {
						outBag.put(PARAM_KEY_INSUFFICIENT, "Y");
					}

					if (inBag.get(PARAM_KEY_INVESTOR_ACC_TABLE, i, transUnitColumn).toBigDecimal().compareTo(BigDecimal.ZERO) > 0 &&  checkMic && !StringUtils.equals(KSPConstants.MICS_ELUS, inBag.get(PARAM_KEY_INVESTOR_ACC_TABLE, i, "0").toString()))
						throw new KSPException(ErrorConstants.KT018_errorCode, "Üye tipi ÜPAK ise işlem yapılacak kıymet ELÜS olmalıdır.");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KT10_GET_ACCOUNT_CLASS_BY_CLASS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KT10_GET_ACCOUNT_CLASS_BY_CLASS)
 public static CSBag getAccountClassByClass(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		String transferReason = "";
		String sdrAccClass = "";
		String rcvAccClass = "";

		try {
			SP receiverInvestorAccountSPout = new SP();
			receiverInvestorAccountSPout.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			receiverInvestorAccountSPout.put("MEMBER_ID", inBag.get(TransferConstants.KT_SECURITY_RECEIVER_MEMBER_ID).toString());
			receiverInvestorAccountSPout.put("ACC_NO", inBag.get(TransferConstants.KT_SECURITY_RECEIVER_INVESTOR_ACCOUNT_NO).toString());

			receiverInvestorAccountSPout = ServiceExecuter.execute(receiverInvestorAccountSPout);

			SP senderInvestorAccountSPout = new SP();
			senderInvestorAccountSPout.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			senderInvestorAccountSPout.put("MEMBER_ID", inBag.get(TransferConstants.KT_SECURITY_SENDER_MEMBER_ID).toString());
			senderInvestorAccountSPout.put("ACC_NO", inBag.get(TransferConstants.KT_SECURITY_SENDER_INVESTOR_ACCOUNT_NUMBER).toString());

			senderInvestorAccountSPout = ServiceExecuter.execute(senderInvestorAccountSPout);
			transferReason = inBag.get("TRANSFER_REASON").toString();

			rcvAccClass = receiverInvestorAccountSPout.getAsStringNotFound("ACC_CLASS");
			sdrAccClass = senderInvestorAccountSPout.getAsString("ACC_CLASS");

			if (!(sdrAccClass.equals(KSPConstants.YTRMC_SKLM_HSB) || sdrAccClass.equals(KSPConstants.IHRACCI_VARANT_SAKLAMA_HESABI)
					|| sdrAccClass.equals(KSPConstants.YMSK_GLOBAL_HESAP)) && (rcvAccClass.equals(KSPConstants.HALKA_ARZ))//) || rcvAccClass.equals(KSPConstants.URUN_PIYASASI_ARACI_KURUM_TEMERRUT_HAVUZ_HESABI)) 
					&& !KSPConstants.TRANSFER_REASON_HALKA_ARZ.equals(transferReason))
				outBag.put("RESULT", true);
			else
				outBag.put("RESULT", false);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}

		return outBag;

	}
}
