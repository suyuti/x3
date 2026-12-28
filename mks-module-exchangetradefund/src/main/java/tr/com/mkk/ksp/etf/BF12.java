/*
 * Created on 14.Nis.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */

package tr.com.mkk.ksp.etf;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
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
import tr.com.mkk.ksp.etf.internal.ETFUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aguner
 *
 *         Borsa Yatırım Fonu Creation / Redemption işlemleri için yazılmış b,r
 *         sınıftır .
 */
@Component(name = MksComponent.ExchangeTradeFund)
public class BF12 implements ErrorConstants, ETFConstants {

	public static SP callTakasETFProc(int talimatNo, String sSenderRef) throws KSPException {
		Connection connection = null;
		try {
			try {
				connection = JdbcUtil.getConnection(KSPConstants.TakasbankDS);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.M074_errorCode, "TakasBank SyBase veri tabanına bağlantı hatası");
			}
			int retval = 1; // Remote call"dan dönecek başarılı ya da başarısız
							// cevabi.
			// Yani remote call başarılı çalısti ya da çalışmadi bilgisini
			// döndürür.
			CallableStatement proc = null;
			try {
				proc = connection.prepareCall("{ ?=call Pr_BYFTalimatGercekleHareket(?,?)}");

				proc.setInt(2, talimatNo);

				proc.setBigDecimal(3, new BigDecimal(sSenderRef));

				proc.registerOutParameter(1, Types.INTEGER);

				proc.execute();

				retval = proc.getInt(1); // prosesten donen deger
			}
			catch (SQLException e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				throw new KSPException(ErrorConstants.BF001_errorCode, "remote call da hata");
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				throw new KSPException(ErrorConstants.B069_errorCode, "remote call da hata");
			}
			finally {
				if (proc != null)
					proc.close();
			}
			if (retval != 0) {
				MkkLogger.log(MkkLevel.WARN, ErrorConstants.BF001_errorCode);
				throw new KSPException(ErrorConstants.BF001_errorCode, "remote call da hata");
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.BF001_errorCode, "remote call da hata");
		}
		finally {
			JdbcUtil.close(connection);
		}

		return new SP();
	}

	/**
	 * Validator için yazılmış fonksiyonlar...
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static void execute_BF12_validate(SP inSp) throws KSPException {
	}

	/**
	 * SERVICE_BF_CREATION_REDEMTION
	 * 
	 * BF12 gerçekleştirme işlemi için yazılımış bir metod. Business Kontrolleri
	 * ve creation / redemption ayrımı bu metodun içinde yapılmaktadır.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_BF_CREATION_REDEMTION, validatorMethod = "execute_BF12_validate")
	public SP execute_BF12(SP inSp) throws KSPException {

		SP outSp = new SP();
		SP tempSp = new SP();
		SP hsOidSp = new SP();

		try {

			String operationRef = inSp.getAsString("OPERATION_REF"); // İşlem
																		// Reference
																		// i
			String mbrCode = inSp.getAsString("MEMBER_CODE"); // AK member
			String operationType = inSp.getAsString("OPERATION_TYPE"); // Operation
																		// Type
			String bef_Mic = inSp.getAsString("BEF_MIC"); // BEF MIC
			String bef_Isin = inSp.getAsString("BEF_ISIN"); // BEF ISIN
			String bef_AddDefCode = inSp.getAsString("BEF_ADD_DEF_CODE"); // BEF
																			// EK
																			// TANIM
			String bef_Amount = inSp.getAsString("BEF_AMOUNT"); // BEF AMOUNT
			String acc_AkMbr = inSp.getAsString("ACCOUNT_AK_MBR"); // AK MEMBER
																	// HESABI
			String acc_FundKeeping = inSp.getAsString("ACCOUNT_FUND_KEEPING"); // FON
																				// SAKLAMA
																				// HESABI
			String acc_Toph = inSp.getAsString("ACCOUNT_TOPH"); // TEDAVULDE
																// OLMAYAN
																// PAYLAR HESABI
			String sender = inSp.getAsString("SENDER"); // Sender
			String senderMember = inSp.getAsString("SENDER_MEMBER"); // Sender
																		// Member
			String msgIdOid = inSp.getAsString("MESSAGE_OID"); // Message Oid
			String msgSeqNo = inSp.getAsString("MESSAGE_SEQ_NO"); // Message
																	// Sequence
																	// No
			String acc_AkMbr_Oid = "";
			String acc_Toph_Oid = "";
			String acc_FundKeeping_Oid = "";
			String serbSubAccOid = "";
			String fblkSubAccOid = "";
			String bef_isinMicOid = "";
			String bef_AddDefCodeOid = "";
			String mbrOid = "";
			String tvsMbrOid = "";

			// Bilgileri ileten TAKASBANK olmalidir ...

			if (!senderMember.equalsIgnoreCase(KSPConstants.TAKASBANK_CODE)) {
				throw new KSPException(TM154_errorCode, "");
			}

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

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır;
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_PURPOSE", ETFConstants.BF10_PURPOSE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");
			}

			// Üye Geçerlilik Kontrolü
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", mbrCode);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				mbrOid = tempSp.get("MBR_OID").toString();
			}

			// TVS üyesinin oid sini alalim
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put("USER_TYPE", KSPConstants.DIGER);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", KSPConstants.TAKASBANK_CODE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tvsMbrOid = tempSp.get("MBR_OID").toString();
			}

			// ACCOUNT CONTROLS

			// AK HESAP KONTROLÜ
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", mbrCode);
			tempSp.put("ACC_NO", acc_AkMbr);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				acc_AkMbr_Oid = tempSp.get("ACC_OID").toString();
			}

			// FON TEDAVÜLDE OLMAYAN PAYLAR HESABI KONTROLÜ
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", KSPConstants.DIGER);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", KSPConstants.TAKASBANK_CODE);
			tempSp.put("ACC_NO", acc_Toph);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				acc_Toph_Oid = tempSp.get("ACC_OID").toString();
			}

			// FON SAKLAMA HESABI KONTROLÜ
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", KSPConstants.DIGER);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", KSPConstants.TAKASBANK_CODE);
			tempSp.put("ACC_NO", acc_FundKeeping);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				acc_FundKeeping_Oid = tempSp.get("ACC_OID").toString();
			}

			// BEF VE HS LER ICIN KIYMET KONTROLU

			// BEF ICIN KIYMET KONTROLU
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN", bef_Isin);
			tempSp.put("MIC", bef_Mic);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI/* ??? */);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
			tempSp = ServiceExecuter.execute(tempSp);
			bef_isinMicOid = tempSp.get("ISIN_MIC_OID").toString();

			// BUTUN HS LER ICIN KIYMET KONTROLU
			int totalSize = inSp.getSize("HS_TABLE");

			for (int i = 0; i < totalSize; i++) {

				String currentIsin = inSp.get("HS_TABLE", i, "HS_ISIN").toString();
				String currentMic = inSp.get("HS_TABLE", i, "HS_MIC").toString();

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
				tempSp.put("ISIN", currentIsin);
				tempSp.put("MIC", currentMic);
				tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI/* ??? */);
				tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
				tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
				tempSp = ServiceExecuter.execute(tempSp);
				hsOidSp.put("HS_OID_TABLE", i, "ISIN_MIC_OID", tempSp.getAsString("ISIN_MIC_OID"));
			}

			// BUTUN EK TANIMLAR ICIN EK TANIM GECERLILIK KONTROLU

			// BEF ICIN EK TANIM KONTROLU
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_CODE", bef_AddDefCode);
			tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
			tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
			tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_ID", mbrCode);
			tempSp = ServiceExecuter.execute(tempSp);
			bef_AddDefCodeOid = tempSp.getAsString("ADD_DEF_CODE_OID");

			// BUTUN HS LER ICIN EK TANIM KONTROLU
			for (int i = 0; i < totalSize; i++) {

				String currentAddDefCode = inSp.get("HS_TABLE", i, "HS_ADD_DEF_CODE").toString();

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
				tempSp.put("ADD_DEF_CODE", currentAddDefCode);
				tempSp.put("USER_TYPE", KSPConstants.ARACI_KURULUS_KULLANICISI);
				tempSp.put("MSG_TYPE", KSPConstants.BORSA_YATIRIM_FONU);
				tempSp.put("MSG_FUNCTION", ETFConstants.BF12_PURPOSE);
				tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
				tempSp.put("MBR_ID", mbrCode);
				tempSp = ServiceExecuter.execute(tempSp);
				hsOidSp.put("HS_OID_TABLE", i, "ADD_DEF_CODE_OID", tempSp.getAsString("ADD_DEF_CODE_OID"));
			}

			// BAKIYE KONTROLU

			try {
				if (operationType.equalsIgnoreCase(ETFConstants.CREATION_OPERATION)) {

					// YATRIMCININ FBLK ALT HESABINDAKİ HS LER ICIN BAKIYE
					// KONTROLU
					for (int i = 0; i < totalSize; i++) {

						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
						tempSp.put("ACCOUNT_OID", acc_AkMbr_Oid);
						tempSp.put("SUBACCOUNT_OID", fblkSubAccOid);
						tempSp.put("ISIN_MIC_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ISIN_MIC_OID"));
						tempSp.put("ADD_DEF_CODE_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ADD_DEF_CODE_OID"));
						tempSp = ServiceExecuter.execute(tempSp);

						String currentAmount = inSp.getAsString("HS_TABLE", i, "HS_AMOUNT");

						if (tempSp.get("BALANCE_COUNT").toInteger() != 0) {
							String balance = tempSp.getAsString("BALANCE");

							if (new BigDecimal(currentAmount).compareTo(new BigDecimal(balance)) > 0) {
								throw new KSPException(B060_errorCode, "");
							}
						}
						else {
							throw new KSPException(B060_errorCode, "");
						}
					}

					// TEDAVULDE OLMAYAN PAYLAR HESABINDAKI BEF ICIN BAKIYE
					// KONTROLU
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
					tempSp.put("ACCOUNT_OID", acc_Toph_Oid);
					tempSp.put("SUBACCOUNT_OID", serbSubAccOid);
					tempSp.put("ISIN_MIC_OID", bef_isinMicOid);
					tempSp.put("ADD_DEF_CODE_OID", bef_AddDefCodeOid);
					tempSp = ServiceExecuter.execute(tempSp);

					if (!tempSp.isEmpty()) {
						String balance = tempSp.getAsString("BALANCE");
						if (new BigDecimal(bef_Amount).compareTo(new BigDecimal(balance)) > 0) {
							throw new KSPException(B061_errorCode, "");
						}
					}
					else {
						throw new KSPException(B061_errorCode, "");
					}

					// Hatasız creation işlemi , talimat oluşturma işlemine
					// başlayabiliriz ...

					try {
						// Bütün HS ler için talimat oluşturalım
						for (int i = 0; i < totalSize; i++) {

							String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

							// Talimat Oid sini alalim
							tempSp = new SP();
							tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
							tempSp.put("MKK_INST_CODE", ETFConstants.BORSA_YATIRIM_FONLARI_CREATION_TALIMATI_HS);
							tempSp = ServiceExecuter.execute(tempSp);
							String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

							tempSp = new SP();
							tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							tempSp.put("MKK_INST_ID", talimatId);
							tempSp.put("MKK_INST_SEQ_NO", Integer.toString(1));
							tempSp.put("MKK_INST_CODE_OID", instCodeOid);
							tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							tempSp.put("MKK_INST_ADD_DEF_CODE_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ADD_DEF_CODE_OID"));
							tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
							tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							tempSp.put("MKK_INST_AMOUNT", inSp.getAsString("HS_TABLE", i, "HS_AMOUNT"));
							tempSp.put("MKK_INST_REMAINDER", inSp.getAsString("HS_TABLE", i, "HS_AMOUNT"));
							tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
							tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
							tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
							tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
							tempSp.put("MKK_INST_PIECED", "N");
							tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
							tempSp.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
							tempSp.put("MKK_INST_TO_MEMBER_OID", tvsMbrOid);
							tempSp.put("MKK_INST_FROM_ACC_OID", acc_AkMbr_Oid);
							tempSp.put("MKK_INST_TO_ACC_OID", acc_FundKeeping_Oid);
							tempSp.put("MKK_INST_ISINMIC_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ISIN_MIC_OID"));
							tempSp.put("MKK_INST_FROM_SUB_OID", fblkSubAccOid);
							tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
							tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
							tempSp.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
							tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

							// Yeni Talimat Oluştur.
							tempSp = ServiceExecuter.execute(tempSp);
						}

						// BEF için talimat oluşturalım

						String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

						// Talimat Oid sini alalim
						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
						tempSp.put("MKK_INST_CODE", ETFConstants.BORSA_YATIRIM_FONLARI_CREATION_TALIMATI_EF);
						tempSp = ServiceExecuter.execute(tempSp);
						String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
						tempSp.put("MKK_INST_ID", talimatId);
						tempSp.put("MKK_INST_SEQ_NO", Integer.toString(1));
						tempSp.put("MKK_INST_CODE_OID", instCodeOid);
						tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
						tempSp.put("MKK_INST_ADD_DEF_CODE_OID", bef_AddDefCodeOid);
						tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
						tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
						tempSp.put("MKK_INST_AMOUNT", bef_Amount);
						tempSp.put("MKK_INST_REMAINDER", bef_Amount);
						tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
						tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
						tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
						tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
						tempSp.put("MKK_INST_PIECED", "N");
						tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
						tempSp.put("MKK_INST_FROM_MEMBER_OID", tvsMbrOid);
						tempSp.put("MKK_INST_TO_MEMBER_OID", mbrOid);
						tempSp.put("MKK_INST_FROM_ACC_OID", acc_Toph_Oid);
						tempSp.put("MKK_INST_TO_ACC_OID", acc_AkMbr_Oid);
						tempSp.put("MKK_INST_ISINMIC_OID", bef_isinMicOid);
						tempSp.put("MKK_INST_FROM_SUB_OID", serbSubAccOid);
						tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
						tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
						tempSp.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
						tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

						// Yeni Talimat Oluştur.
						tempSp = ServiceExecuter.execute(tempSp);

					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}

				}
				else if (operationType.equalsIgnoreCase(ETFConstants.REDEMPTION_OPERATION)) {

					// YATRIMCININ FBLK ALT HESABINDAKİ BEF ICIN BAKIYE KONTROLU
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
					tempSp.put("ACCOUNT_OID", acc_AkMbr_Oid);
					tempSp.put("SUBACCOUNT_OID", fblkSubAccOid);
					tempSp.put("ISIN_MIC_OID", bef_isinMicOid);
					tempSp.put("ADD_DEF_CODE_OID", bef_AddDefCodeOid);
					tempSp = ServiceExecuter.execute(tempSp);

					if (!tempSp.isEmpty()) {
						String balance = tempSp.getAsString("BALANCE");
						if (new BigDecimal(bef_Amount).compareTo(new BigDecimal(balance)) > 0) {
							throw new KSPException(B062_errorCode, "");
						}
					}
					else {
						throw new KSPException(B062_errorCode, "");
					}

					// Hatasız redemption işlemi , talimat oluşturma işlemine
					// başlayabiliriz ...

					try {

						// BEF için talimat oluşturalım

						String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

						// Talimat Oid sini alalim
						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
						tempSp.put("MKK_INST_CODE", ETFConstants.BORSA_YATIRIM_FONLARI_REDEMTION_TALIMATI_EF);
						tempSp = ServiceExecuter.execute(tempSp);
						String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
						tempSp.put("MKK_INST_ID", talimatId);
						tempSp.put("MKK_INST_SEQ_NO", Integer.toString(1));
						tempSp.put("MKK_INST_CODE_OID", instCodeOid);
						tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
						tempSp.put("MKK_INST_ADD_DEF_CODE_OID", bef_AddDefCodeOid);
						tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
						tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
						tempSp.put("MKK_INST_AMOUNT", bef_Amount);
						tempSp.put("MKK_INST_REMAINDER", bef_Amount);
						tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
						tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
						tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
						tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
						tempSp.put("MKK_INST_PIECED", "N");
						tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
						tempSp.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
						tempSp.put("MKK_INST_TO_MEMBER_OID", tvsMbrOid);
						tempSp.put("MKK_INST_FROM_ACC_OID", acc_AkMbr_Oid);
						tempSp.put("MKK_INST_TO_ACC_OID", acc_Toph_Oid);
						tempSp.put("MKK_INST_ISINMIC_OID", bef_isinMicOid);
						tempSp.put("MKK_INST_FROM_SUB_OID", fblkSubAccOid);
						tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
						tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
						tempSp.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
						tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

						// Yeni Talimat Oluştur.
						tempSp = ServiceExecuter.execute(tempSp);

						// Bütün HS ler için talimat oluşturalım
						for (int i = 0; i < totalSize; i++) {

							talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

							// Talimat Oid sini alalim
							tempSp = new SP();
							tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
							tempSp.put("MKK_INST_CODE", ETFConstants.BORSA_YATIRIM_FONLARI_REDEMTION_TALIMATI_HS);
							tempSp = ServiceExecuter.execute(tempSp);
							instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

							tempSp = new SP();
							tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
							tempSp.put("MKK_INST_ID", talimatId);
							tempSp.put("MKK_INST_SEQ_NO", Integer.toString(1));
							tempSp.put("MKK_INST_CODE_OID", instCodeOid);
							tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
							tempSp.put("MKK_INST_ADD_DEF_CODE_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ADD_DEF_CODE_OID"));
							tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
							tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
							tempSp.put("MKK_INST_AMOUNT", inSp.getAsString("HS_TABLE", i, "HS_AMOUNT"));
							tempSp.put("MKK_INST_REMAINDER", inSp.getAsString("HS_TABLE", i, "HS_AMOUNT"));
							tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
							tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
							tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
							tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
							tempSp.put("MKK_INST_PIECED", "N");
							tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
							tempSp.put("MKK_INST_FROM_MEMBER_OID", tvsMbrOid);
							tempSp.put("MKK_INST_TO_MEMBER_OID", mbrOid);
							tempSp.put("MKK_INST_FROM_ACC_OID", acc_FundKeeping_Oid);
							tempSp.put("MKK_INST_TO_ACC_OID", acc_AkMbr_Oid);
							tempSp.put("MKK_INST_ISINMIC_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ISIN_MIC_OID"));
							tempSp.put("MKK_INST_FROM_SUB_OID", serbSubAccOid);
							tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
							tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
							tempSp.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
							tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

							// Yeni Talimat Oluştur.
							tempSp = ServiceExecuter.execute(tempSp);
						}

					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}

				}

				else {
					throw new KSPException(TM393_errorCode,
							"Dosya içerisinde girmiş olduğunuz işlem tipi C/R olmalıdır.");
				}

				// En son olarak takas remote call u cagiralim ..
				callTakasETFProc(Integer.parseInt(operationRef), inSp.getAsString("SENDER_REFERENCE"));
			}

			// B061, B062 veya B063 hatası alınmıssa ...
			catch (KSPException e) {
				if (e.getCode().equals(B060_errorCode) || e.getCode().equals(B061_errorCode) || e.getCode().equals(B062_errorCode)) {

					// CREATION ISLEMI
					if (operationType.equalsIgnoreCase(ETFConstants.CREATION_OPERATION)) {

						for (int i = 0; i < totalSize; i++) {

							// YATRIMCININ FBLK ALT HESABINDAKİ HS LER ICIN
							// BAKIYE KONTROLU
							tempSp = new SP();
							tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
							tempSp.put("ACCOUNT_OID", acc_AkMbr_Oid);
							tempSp.put("SUBACCOUNT_OID", fblkSubAccOid);
							tempSp.put("ISIN_MIC_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ISIN_MIC_OID"));
							tempSp.put("ADD_DEF_CODE_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ADD_DEF_CODE_OID"));
							tempSp = ServiceExecuter.execute(tempSp);

							String amountForInst = inSp.getAsString("HS_TABLE", i, "HS_AMOUNT");
							if (!tempSp.isEmpty()) {
								String balance = tempSp.getAsString("BALANCE");

								if (new BigDecimal(bef_Amount).compareTo(new BigDecimal(balance)) > 0) {
									amountForInst = balance;
								}
								if (new BigDecimal(balance).equals(new BigDecimal(0))) {
									amountForInst = "";
								}
							}
							else {
								amountForInst = "";
							}

							if (!amountForInst.equals("")) {
								try {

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
									tempSp.put("MKK_INST_ADD_DEF_CODE_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ADD_DEF_CODE_OID"));
									tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
									tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
									tempSp.put("MKK_INST_AMOUNT", amountForInst);
									tempSp.put("MKK_INST_REMAINDER", amountForInst);
									tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
									tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
									tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
									tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
									tempSp.put("MKK_INST_PIECED", "N");
									tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
									tempSp.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
									tempSp.put("MKK_INST_TO_MEMBER_OID", mbrOid);
									tempSp.put("MKK_INST_FROM_ACC_OID", acc_AkMbr_Oid);
									tempSp.put("MKK_INST_TO_ACC_OID", acc_AkMbr_Oid);
									tempSp.put("MKK_INST_ISINMIC_OID", hsOidSp.getAsString("HS_OID_TABLE", i, "ISIN_MIC_OID"));
									tempSp.put("MKK_INST_FROM_SUB_OID", fblkSubAccOid);
									tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
									tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
									tempSp.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
									tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

									// Yeni Talimat Oluştur.
									tempSp = ServiceExecuter.executeInNewTx(tempSp);

								}
								catch (Exception e1) {
									MkkLogger.log(MkkLevel.WARN, null, e1);
								}

							}
						}
					}

					// REDEMTION ISLEMI
					else if (operationType.equalsIgnoreCase(ETFConstants.REDEMPTION_OPERATION)) {

						// YATRIMCININ FBLK ALT HESABINDAKİ BEF ICIN BAKIYE
						// KONTROLU
						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
						tempSp.put("ACCOUNT_OID", acc_AkMbr_Oid);
						tempSp.put("SUBACCOUNT_OID", fblkSubAccOid);
						tempSp.put("ISIN_MIC_OID", bef_isinMicOid);
						tempSp.put("ADD_DEF_CODE_OID", bef_AddDefCodeOid);
						tempSp = ServiceExecuter.execute(tempSp);

						String amountForInst = bef_Amount;

						if (!tempSp.isEmpty()) {
							String balance = tempSp.getAsString("BALANCE");

							if (new BigDecimal(bef_Amount).compareTo(new BigDecimal(balance)) > 0) {
								amountForInst = balance;
							}
							if (new BigDecimal(balance).equals(new BigDecimal(0))) {
								amountForInst = "";
							}
						}
						else {
							amountForInst = "";
						}
						// Talimat Oluşturma İşlemi (balance 0 dan farklıysa)
						if (!amountForInst.equals("")) {

							try {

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
								tempSp.put("MKK_INST_ADD_DEF_CODE_OID", bef_AddDefCodeOid);
								tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
								tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
								tempSp.put("MKK_INST_AMOUNT", amountForInst);
								tempSp.put("MKK_INST_REMAINDER", amountForInst);
								tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
								tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
								tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
								tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
								tempSp.put("MKK_INST_PIECED", "N");
								tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
								tempSp.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
								tempSp.put("MKK_INST_TO_MEMBER_OID", mbrOid);
								tempSp.put("MKK_INST_FROM_ACC_OID", acc_AkMbr_Oid);
								tempSp.put("MKK_INST_TO_ACC_OID", acc_AkMbr_Oid);
								tempSp.put("MKK_INST_ISINMIC_OID", bef_isinMicOid);
								tempSp.put("MKK_INST_FROM_SUB_OID", fblkSubAccOid);
								tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
								tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
								tempSp.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
								tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

								// Yeni Talimat Oluştur.
								tempSp = ServiceExecuter.executeInNewTx(tempSp);

							}
							catch (Exception e1) {
								MkkLogger.log(MkkLevel.WARN, null, e1);
							}
						}

					}
				}
				throw e;
			}

			// Bildirim Sistemine İletelim

			tempSp = new SP();

			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("MESSAGE_OID", msgIdOid);
			tempSp.put("MSG_FUNCTION_OID", inSp.getAsString("MSG_FUNCTION_OID"));
			tempSp.put("ORDER_INDEX", operationRef);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("SENDER_MEMBER", senderMember);

			tempSp.put("TYPE", inSp.getAsString("TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("PURPOSE"));
			tempSp.put("MESSAGE_ID", inSp.get("MESSAGE_ID").toString());

			ETFUtil.call_NOTIFICATION_MAKE_NOTIFICATION(tempSp, operationRef, ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;

	}

}