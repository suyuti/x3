/*
 * Created on 14.Nis.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.etf;

import java.math.BigDecimal;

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
import tr.com.mkk.ksp.etf.internal.ETFConstants;

/**
 * @author aguner
 *
 *         Borsa Yatırım Fonu Kıymetlerin Blokaj koyma ve bu blokajları kaldırma
 *         işlemleri için yazılmış sınıf.
 */
@Component(name = MksComponent.ExchangeTradeFund)
public class BF10 implements ErrorConstants, ETFConstants {

	/**
	 * Validator için yazılmış fonksiyonlar...
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static void operationEntry_validate(SP inSp) throws KSPException {
	}

	public static void operationRefuse_validate(SP inSp) throws KSPException {
	}

	// Order Free Check
	/**
	 * Emir sıralamasından bağımsız bir şekild, ortak yapılması gereken
	 * kontroller.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static SP orderFreeCheck(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP tempSp = new SP();

		try {

			String mbrCode = inSp.getAsString("MEMBER_CODE"); // AK member
			String accountNo = inSp.getAsString("ACCOUNT_CODE"); // AK account
			String subAccount = inSp.getAsString("SUB_ACCOUNT_CODE"); // AK subaccount
			String senderMember = inSp.getAsString("SENDER_MEMBER"); // Sender
																		// Member
			if (!senderMember.equalsIgnoreCase(KSPConstants.TAKASBANK_CODE)) {
				throw new KSPException(TM154_errorCode, "");
			}

			// Üye Geçerlilik Kontrolü

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF10_PURPOSE);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", mbrCode);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) 
				outSp.put("MEMBER_OID", tempSp.get("MBR_OID").toString());

			// Hesap Geçerlilik Kontrolü

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF10_PURPOSE);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", mbrCode);
			tempSp.put("ACC_NO", accountNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) 
				outSp.put("ACCOUNT_OID", tempSp.get("ACC_OID").toString());

			// Alt Hesap Geçerlilik Kontrolü

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", subAccount);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outSp.put("SUBACCOUNT_OID", tempSp.get("subAccOid").toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	// Operation Entry
	/**
	 * SERVICE_BF_NEW_BLOKAGE
	 * 
	 * Borsa Yatırım Fonu Kıymetlerine Blokaj konması işlemi için gereken
	 * kontroller ve talimatlar için yazılmış metod.
	 * 
	 * @author aguner
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_BF_NEW_BLOKAGE, validatorMethod = "operationEntry_validate")
	public SP operationEntry(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP tempSp = new SP();

		try {

			String isin = inSp.getAsString("ISIN"); // Isin
			String mic = inSp.getAsString("MIC"); // Mic
			String addDefKodu = inSp.getAsString("ADD_DEF_CODE"); // Ek Tanım
			String mbrCode = inSp.getAsString("MEMBER_CODE"); // AK member
			String amount = inSp.getAsString("AMOUNT"); // Adet
			String accOid = inSp.getAsString("ACCOUNT_OID"); // Account Oid
			String mbrOid = inSp.getAsString("MEMBER_OID"); // Member Oid
			String msgIdOid = inSp.getAsString("MESSAGE_OID"); // Message Oid
			String addDefOid = "";
			String isinMicOid = "";
			String serbSubAccOid = "";
			String fblkSubAccOid = "";

			// Serbest Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				serbSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// FBLK Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.BORSA_YATIRIM_FONLARI_ALT_HESABI);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				fblkSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// Kıymet Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN", isin);
			tempSp.put("MIC", mic);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF10_PURPOSE);
			tempSp = ServiceExecuter.execute(tempSp);
			isinMicOid = tempSp.get("ISIN_MIC_OID").toString();

			// Ek Tanım Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_CODE", addDefKodu);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF10_PURPOSE);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_ID", mbrCode);
			tempSp = ServiceExecuter.execute(tempSp);
			addDefOid = tempSp.get("ADD_DEF_CODE_OID").toString();

			// Bakiye Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put("ACCOUNT_OID", accOid);
			tempSp.put("SUBACCOUNT_OID", serbSubAccOid);
			tempSp.put("ISIN_MIC_OID", isinMicOid);
			tempSp.put("ADD_DEF_CODE_OID", addDefOid);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.get("BALANCE_COUNT").toInteger() != 0) {
				String balance = tempSp.getAsString("BALANCE");
				if (new BigDecimal(amount).compareTo(new BigDecimal(balance)) > 0) {
					throw new KSPException(B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
				}
			}
			else {
				throw new KSPException(B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
			}

			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			// Talimat Oid sini alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put("MKK_INST_CODE", ETFConstants.BORSA_YATIRIM_FONLARI_BLOKAJ_TALIMATI);
			tempSp = ServiceExecuter.execute(tempSp);
			String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", talimatId);
			tempSp.put("MKK_INST_SEQ_NO", Integer.toString(1));
			tempSp.put("MKK_INST_CODE_OID", instCodeOid);
			tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			tempSp.put("MKK_INST_AMOUNT", amount.toString());
			tempSp.put("MKK_INST_REMAINDER", amount.toString());
			tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
			tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			tempSp.put("MKK_INST_PIECED", "N");
			tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
			tempSp.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
			tempSp.put("MKK_INST_TO_MEMBER_OID", mbrOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", accOid);
			tempSp.put("MKK_INST_TO_ACC_OID", accOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", serbSubAccOid);
			tempSp.put("MKK_INST_TO_SUB_OID", fblkSubAccOid);
			tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", inSp.getAsString("ORDER_SEQ_NO"));
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

			// Yeni Talimat Oluştur.
			tempSp = ServiceExecuter.execute(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	// Operation Refuse

	/**
	 * SERVICE_BF_CANCEL_BLOKAGE
	 * 
	 * Borsa Yatırım Fonu Kıymetlerinden Blokaj kaldırma işlemi için gereken
	 * kontroller ve talimatlar için yazılmış metod.
	 * 
	 * @author aguner
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_BF_CANCEL_BLOKAGE, validatorMethod = "operationRefuse_validate")
	public SP operationRefuse(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP tempSp = new SP();

		try {

			String isin = inSp.getAsString("ISIN"); // Isin
			String mic = inSp.getAsString("MIC"); // Mic
			String addDefKodu = inSp.getAsString("ADD_DEF_CODE"); // Ek Tanım
			String mbrCode = inSp.getAsString("MEMBER_CODE"); // AK member
			String amount = inSp.getAsString("AMOUNT"); // Adet
			String accOid = inSp.getAsString("ACCOUNT_OID"); // Account Oid
			String mbrOid = inSp.getAsString("MEMBER_OID"); // Member Oid
			String msgIdOid = inSp.getAsString("MESSAGE_OID"); // Message Oid
			String addDefOid = "";
			String isinMicOid = "";
			String serbSubAccOid = "";
			String fblkSubAccOid = "";

			// Serbest alt Hesabi Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				serbSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// Serbest alt Hesabi Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.BORSA_YATIRIM_FONLARI_ALT_HESABI);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				fblkSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// Kıymet Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN", isin);
			tempSp.put("MIC", mic);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF10_PURPOSE);
			tempSp = ServiceExecuter.execute(tempSp);
			isinMicOid = tempSp.get("ISIN_MIC_OID").toString();

			// Ek Tanım Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_CODE", addDefKodu);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF10_PURPOSE);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_ID", mbrCode);
			tempSp = ServiceExecuter.execute(tempSp);
			addDefOid = tempSp.get("ADD_DEF_CODE_OID").toString();

			// Bakiye Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put("ACCOUNT_OID", accOid);
			tempSp.put("SUBACCOUNT_OID", fblkSubAccOid);
			tempSp.put("ISIN_MIC_OID", isinMicOid);
			tempSp.put("ADD_DEF_CODE_OID", addDefOid);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.get("BALANCE_COUNT").toInteger() != 0) {
				String balance = tempSp.getAsString("BALANCE");
				if (new BigDecimal(amount).compareTo(new BigDecimal(balance)) > 0) {
					throw new KSPException(B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
				}
			}
			else {
				throw new KSPException(B056_errorCode, "Gönderen hesapta yeterli bakiye olmalıdır.");
			}

			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			// Talimat Oid sini alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
			tempSp.put("MKK_INST_CODE", ETFConstants.BORSA_YATIRIM_FONLARI_BLOKAJ_COZME_TALIMATI);
			tempSp = ServiceExecuter.execute(tempSp);
			String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			tempSp.put("MKK_INST_ID", talimatId);
			tempSp.put("MKK_INST_SEQ_NO", Integer.toString(1));
			tempSp.put("MKK_INST_CODE_OID", instCodeOid);
			tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			tempSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
			tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			tempSp.put("MKK_INST_AMOUNT", amount.toString());
			tempSp.put("MKK_INST_REMAINDER", amount.toString());
			tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
			tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			tempSp.put("MKK_INST_PIECED", "N");
			tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
			tempSp.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
			tempSp.put("MKK_INST_TO_MEMBER_OID", mbrOid);
			tempSp.put("MKK_INST_FROM_ACC_OID", accOid);
			tempSp.put("MKK_INST_TO_ACC_OID", accOid);
			tempSp.put("MKK_INST_ISINMIC_OID", isinMicOid);
			tempSp.put("MKK_INST_FROM_SUB_OID", fblkSubAccOid);
			tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
			tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
			tempSp.put("MKK_INST_MSG_SEQ_NO", inSp.getAsString("ORDER_SEQ_NO"));
			tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

			// Yeni Talimat Oluştur.
			tempSp = ServiceExecuter.execute(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

}