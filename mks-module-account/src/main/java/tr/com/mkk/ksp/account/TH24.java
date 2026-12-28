package tr.com.mkk.ksp.account;

import java.util.HashSet;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.InvestorInVisible;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * Yatırımcı kimlik bilgilerinin, hesap ve kıymet bazında ihraçcıya
 * görüntülenmesi kısıtlanır veya kısıtlama iptal edilir.
 */
@Component(name = MksComponent.Account)
public class TH24 implements KSPConstants, ErrorConstants {

	/**
	 * Kısıtlama geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void confirmConstraintValidator(SP spin) throws KSPException {
	}

	/**
	 * Kısıtlama iptal geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void cancelConstraintValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CONFIRM_CONSTRAINT <br>
	 * <b>Amac: </b>Yatırımcı kimlik bilgilerini, hesap ve kıymet bazında
	 * ihraçcıya kısıtlar. <br>
	 * <b>Spec: </b>TH24
	 * (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128110) <br>
	 * <b>Input: </b>MEMBER_ID,ACC_NO,ISIN_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONFIRM_CONSTRAINT, validatorMethod = "confirmConstraintValidator")
	public SP processOrder_CONFIRM_CONSTRAINT(SP spBag) throws Exception {
		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		String userCode = spBag.get("SENDER").toString();
		try {
			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();
			String isinCode = spBag.get("ISIN_CODE").toString();
			String isinOid = null;
			msgOID = spBag.getAsString("MESSAGE_OID");
			sendRef = spBag.getAsString("SENDER_REFERENCE");
			sendMember = spBag.getAsString("SENDER_MEMBER");
			purpose = spBag.getAsString("PURPOSE");
			seqNo = (spBag.existsKey("ORDER_INDEX")) ? spBag.getAsString("ORDER_INDEX") : "1";

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının üye üzerinde kısıtlama yetkisi olmalıdır..");
			}

			session = HibernateUtil.getSession();

			Member member = AccountUtil.getMember(mbrId);
			if (member == null) {
				throw new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrId });
			}
			Account acc = AccountUtil.getAccount(mbrId, accNo, true);
			if (acc == null) {
				throw new KSPException(Y001_errorCode, "Yatırımcı hesap numarası üyeye bağlı hesaplar arasında tanımlı olmalıdır");
			}
			if (!isinCode.equals("")) {
				SP srvOut = AccountUtil.call_SECURITIES_GET_ISIN(isinCode, "");
				if (srvOut.isEmpty()) {
					throw new KSPException(H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });
				}
				else {
					isinOid = srvOut.getAsString("ISIN_OID");
				}
			}

			List listInvVis = AccountUtil.getInvestorInVisibleByIsin(acc.getObjid(), isinOid);
			if (listInvVis.size() != 0) {// kayıt bulundu
				throw new KSPException(Y088_errorCode,
						"İhraçcı Kimlik Durum listesinde, “Üye kodu + Yatırımcı Hesap numarası + ISIN kodu ”  bazında kayıt olmamalıdır.");
			}
			else {
				InvestorInVisible invVis = new InvestorInVisible();
				invVis.setAccOid(acc.getObjid());
				invVis.setIsinOid(isinOid);
				invVis.setRecordStatus(STATUS_ACTIVE);
				session.save(invVis);
			}

			if (spBag.existsKey("FROM_CSV")) {
				String csvRow = spBag.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spBag, false);
			session.flush();

			return new SP();
		}
		catch (Exception e) {
			if (spBag.existsKey("FROM_CSV")) {
				String csvRow = spBag.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spBag, true);
			}
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return new SP();
	}

	/**
	 * Tanımlı kısıtlamayı iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_CONSTRAINT, validatorMethod = "cancelConstraintValidator")
	public SP processOrder_CANCEL_CONSTRAINT(SP spBag) throws Exception {
		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		String userCode = spBag.get("SENDER").toString();
		try {
			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();
			String isinCode = spBag.get("ISIN_CODE").toString();
			String isinOid = null;
			msgOID = spBag.getAsString("MESSAGE_OID");
			sendRef = spBag.getAsString("SENDER_REFERENCE");
			sendMember = spBag.getAsString("SENDER_MEMBER");
			purpose = spBag.getAsString("PURPOSE");
			seqNo = (spBag.existsKey("ORDER_INDEX")) ? spBag.getAsString("ORDER_INDEX") : "1";

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrId, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının üye üzerinde kısıtlama yetkisi olmalıdır..");
			}

			session = HibernateUtil.getSession();

			Member member = AccountUtil.getMember(mbrId);
			if (member == null) {
				throw new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrId });
			}
			Account acc = AccountUtil.getAccount(mbrId, accNo, true);
			if (acc == null) {
				throw new KSPException(Y001_errorCode, "Yatırımcı hesap numarası üyeye bağlı hesaplar arasında tanımlı olmalıdır");
			}

			if (!isinCode.equals("")) {
				SP srvOut = AccountUtil.call_SECURITIES_GET_ISIN(isinCode, "");
				if (srvOut.isEmpty()) {
					throw new KSPException(H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });
				}
				else {
					isinOid = srvOut.getAsString("ISIN_OID");
				}
			}

			List listInvVis = AccountUtil.getInvestorInVisibleByIsin(acc.getObjid(), isinOid);
			if (listInvVis.size() == 0) {// kayıt bulunamadı
				throw new KSPException(Y083_errorCode,
						"İhraçcı Kimlik Durum listesinde, “Üye kodu + Yatırımcı Hesap numarası + ISIN kodu ”  bazında kayıt olmalıdır.");
			}
			else {
				InvestorInVisible invInVis = (InvestorInVisible) listInvVis.get(0);
				String invInVisIsinOid = (invInVis.getIsinOid() != null) ? invInVis.getIsinOid() : "";
				isinOid = (isinOid != null) ? isinOid : "";
				if (!isinOid.equals(invInVisIsinOid)) {
					throw new KSPException(Y083_errorCode,
							"İhraçcı Kimlik Durum listesinde, “Üye kodu + Yatırımcı Hesap numarası + ISIN kodu ”  bazında kayıt olmalıdır.");
				}
				invInVis.setRecordStatus(STATUS_DELETED);
				session.update(invInVis);
			}

			if (spBag.existsKey("FROM_CSV")) {
				String csvRow = spBag.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}

			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spBag, false);
			session.flush();

			return new SP();
		}
		catch (Exception e) {
			if (spBag.existsKey("FROM_CSV")) {
				String csvRow = spBag.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spBag, true);
			}
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return new SP();
	}

	/**
	 * Service: ACCOUNT_CONSTRAINT_CSV
	 * 
	 * @param spin CSV key'i altında ORDER_NO, MBR_ID, ACCOUNT_NO, ISIN,
	 *            CONFIRM/CANCEL formatında CSV alır.
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONSTRAINT_CSV)
	public SP constraintCSV(SP spin) throws KSPException {
		SP spout = new SP();
		String csvRow = null;
		CsvReader csv = null;
		try {
			String msgOID = spin.getAsString("MESSAGE_OID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String csvString = spin.getAsString("CSV");
			String messageId = spin.getAsString("MESSAGE_ID");
			String sender = spin.getAsString("SENDER");
			String type = spin.getAsString("TYPE");
			String receiver = spin.getAsString("RECEIVER");
			String senderType = spin.getAsString("SENDER_TYPE");

			csv = CsvReader.parse(csvString);

			SP spService = new SP();
			spService.put("MESSAGE_OID", msgOID);
			spService.put("MESSAGE_ID", messageId);
			spService.put("SENDER", sender);
			spService.put("RECEIVER", receiver);
			spService.put("PURPOSE", purpose);
			spService.put("TYPE", type);
			spService.put("SENDER_TYPE", senderType);
			spService.put("SENDER_REFERENCE", sendRef);
			spService.put("SENDER_MEMBER", sendMember);
			HashSet entrySet = new HashSet();
			while (csv.readRecord()) {
				String seqNo = csv.get(0); // Order Index
				String mbrId = csv.get(1); // Hesap açan üye kodu
				String accNo = csv.get(2).toUpperCase();// Hesap Numarası
				String isin = csv.get(3); // ISIN
				String opType = csv.get(4); // Tip: CONFIRM/CANCEL

				spService.put("ORDER_INDEX", seqNo);
				spService.put("MEMBER_ID", mbrId);
				spService.put("ACC_NO", accNo);
				spService.put("ISIN_CODE", isin);
				spService.put("FROM_CSV", "true");

				if (opType.equals(KIMLIK_KISITLA_CONFIRM)) {
					spService.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_CONSTRAINT);
				}
				else {
					spService.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_CONSTRAINT);
				}

				csvRow = csv.getRawRecord();
				spService.put("CSV_ROW", csvRow);

				String entryKey = mbrId + accNo + isin + opType;
				if (!entrySet.contains(entryKey)) {
					entrySet.add(entryKey);
					ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				}
				else {
					csvRow = spService.getAsString("CSV_ROW");
					String errorCode = opType.equals("E") ? Y088_errorCode : Y083_errorCode;
					AccountUtil.createCSVLog(msgOID, seqNo, csvRow, errorCode, true);
				}
			}
			AccountUtil.makeNotification(ErrorConstants._0000_errorCode, "1", msgOID, purpose, sendRef, sendMember, spin, true);
			csv = null;

		}
		catch (Exception e) {
			if (csvRow != null) {
				MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), "1", csvRow, new KSPException(e));
			}
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		return spout;
	}

}