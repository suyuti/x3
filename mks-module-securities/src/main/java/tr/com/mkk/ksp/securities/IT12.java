/*
 * Created on 06.May.2004
 *
 */
package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructConstants;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.securities.orm.Usufruct;

/**
 * intifa iptal işlemleri
 */
@Component(name = MksComponent.Securities)
public class IT12 {

	/**
	 * <b>Servis adi: </b>USUFRUCT_NEW_USUFRUCT <br>
	 * <b>Amac: </b>İntifa iptal işlemini gerçekleştirir. <br>
	 * <b>Spect: </b>İntifa İşlemleri->IT12 İntifa İptal <br>
	 * <b>Input: </b>OWNER_ACC_ID, OWNER_MBR_ID, USUFRUCT_CONTENT, MIC, ISIN,
	 * ADD_DEF_CODE, ADET, SENDER_TYPE, TYPE, PURPOSE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.USUFRUCT_CANCEL_USUFRUCT)
	public SP deleteUsufruct(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		String ownerAccId = spin.getAsString("OWNER_ACC_ID");
		String ownerMbrId = spin.getAsString("OWNER_MBR_ID");

		String usufructContent = spin.getAsString("USUFRUCT_CONTENT");
		String mic = spin.getAsString("MIC");
		String isin = spin.getAsString("ISIN");
		String addDefCode = spin.getAsString("ADD_DEF_CODE");
		String subAccount = spin.getAsString("SUB_ACCOUNT");
		BigDecimal amount = spin.get("ADET").toBigDecimal();
		String userType = spin.getAsString("SENDER_TYPE");
		String msgType = spin.getAsString("TYPE");
		String msgFunction = spin.getAsString("PURPOSE");

		try {
			session = HibernateUtil.getSession();

			// Gönderen Üye Geçerlilik kontrolu yapılır. (Bk. OR44 Üye
			// Geçerlilik kontrolu)
			/**
			 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve
			 * (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output
			 * : MBR_OID Üye kontrol işlemleri
			 */
			SP sdrMember = new SP();
			SP sdrMemberSPout = null;
			sdrMember.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			sdrMember.put("MEMBER_ID", ownerMbrId);
			sdrMember.put("USER_TYPE", userType);
			sdrMember.put("MSG_TYPE", msgType);
			sdrMember.put("MSG_FUNCTION", msgFunction);
			sdrMember.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			sdrMember.put("MIC_CODE", mic);

			sdrMemberSPout = ServiceExecuter.execute(sdrMember);
			sdrMember.putAll(sdrMemberSPout);

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Kıymet Transfer Giriş, Üye Kodu :Kıymet Gönderen Üye Kodu, İşlev:Giriş
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", spin.getAsString(UsufructConstants.MESSAGE_SENDER_USER));
			privNewTrans.put("MBR_ID", ownerMbrId);
			privNewTrans.put("MSG_TYPE", msgType);
			privNewTrans.put("MSG_PURPOSE", msgFunction);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			// hesap no geçerlilik kontrolü yapılır
			SP accountSP = new SP();
			SP accountSPout = null;
			accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			accountSP.put("MEMBER_ID", ownerMbrId);
			accountSP.put("ACC_NO", ownerAccId);
			accountSP.put("USER_TYPE", userType);
			accountSP.put("MSG_TYPE", msgType);
			accountSP.put("MSG_FUNCTION", msgFunction);
			accountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			accountSPout = ServiceExecuter.execute(accountSP);
			accountSP.putAll(accountSPout);

			// kıymet kontrolleri yapılır
			SP isinMicSp = new SP();
			isinMicSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			isinMicSp.put("ISIN", isin);
			isinMicSp.put("MIC", mic);
			isinMicSp.put("USER_TYPE", userType);
			isinMicSp.put("MSG_TYPE", msgType);
			isinMicSp.put("MSG_FUNCTION", msgFunction);
			isinMicSp = ServiceExecuter.execute(isinMicSp);

			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secAddDef.put("ADD_DEF_CODE", addDefCode);
			secAddDef.put("USER_TYPE", userType);
			secAddDef.put("MSG_TYPE", msgType);
			secAddDef.put("MSG_FUNCTION", msgFunction);
			secAddDef.put("SENDER_RECEIVER", KSPConstants.SENDER);
			secAddDef.put("MBR_ID", ownerMbrId);
			secAddDef = ServiceExecuter.execute(secAddDef);

			// ek tanım kontrolleri yapılıyor

			// İntifa iptal edilecek kıymetin ek tanımındaki 3. digit O/T/H
			// olmalıdır. Hata Kodu =”H043”
			if (!(addDefCode.length() > 2)) {
				throw new KSPException(ErrorConstants.H043_errorCode, "İntifa iptal edilecek kıymetin ek tanımındaki 3.digit O/T/H olmalıdır");
			}

			if ((addDefCode.charAt(2) != UsufructConstants.OY_HAKKI_CHAR) && (addDefCode.charAt(2) != UsufructConstants.HEPSI_CHAR)
					&& (addDefCode.charAt(2) != UsufructConstants.TEMETTU_HAKKI_CHAR)) {
				throw new KSPException(ErrorConstants.H043_errorCode, "İntifa iptal edilecek kıymetin ek tanımındaki 3.digit O/T/H olmalıdır");
			}

			// İntifa iptal edilecek kapsam H ise Ek tanımın 3. digiti H
			// olmalıdır. Hata Kodu =”H044”
			if (usufructContent.charAt(0) == UsufructConstants.HEPSI_CHAR) {
				if (addDefCode.charAt(2) != UsufructConstants.HEPSI_CHAR) {
					throw new KSPException(ErrorConstants.H044_errorCode, "Ektanımın 3. digiti H olmalıdır");
				}
			}

			// İntifa iptal edilecek kapsam O veya T ise Ek tanımın 3. digiti,
			// H veya iptal edilecek kapsam(O veya T) ile aynı, olmalıdır. Hata
			// Kodu =”H045”
			else if ((usufructContent.charAt(0) == UsufructConstants.OY_HAKKI_CHAR)
					|| (usufructContent.charAt(0) == UsufructConstants.TEMETTU_HAKKI_CHAR)) {
				if ((addDefCode.charAt(2) != UsufructConstants.HEPSI_CHAR) && (addDefCode.charAt(2) != usufructContent.charAt(0))) {
					throw new KSPException(ErrorConstants.H045_errorCode, "Ek tanımının 3. digiti H ve intifa kapsamının kendisi olmalıdır");
				}
			}

			// İntifa iptal edilecek kapsam O veya T ise İNTİFA İŞLEMLERİ
			// Listesinde
			// (Ek tanım Referansı+İptal edilecek İntifa kapsamı(O /T )) veya
			// (Ek tanım Referansı + H kapsamlı İntifa) kaydı bulunmalıdır. Hata
			// Kodu =”H047”
			Usufruct usufruct = null;

			// Kapsam Oy hakkı ise;
			if (usufructContent.charAt(0) == UsufructConstants.OY_HAKKI_CHAR) {
				// İntifa işlemleri listesindeki Oy hakkı kaydı okunuyor..
				usufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), UsufructConstants.OY_HAKKI);

				// Oy hakkı kaydı yoksa Hepsi var mı diye bakılmalıdır...
				if (usufruct == null) {
					usufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), UsufructConstants.HEPSI);
					if (usufruct == null) {
						throw new KSPException(ErrorConstants.H047_errorCode,
								"intifa işlemleri listesinde Ek tanım referansı intifa kapsamına denk düşen bir kayıt olmalıdır");
					}
				}
			}
			// Kapsam Temettü ise;
			else if (usufructContent.charAt(0) == UsufructConstants.TEMETTU_HAKKI_CHAR) {
				// İntifa işlemleri listesindeki Temettü kaydı okunuyor..
				usufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), UsufructConstants.TEMETTU_HAKKI);

				// Temettü hakkı yoksa Hepsi var mı diye bakılmalıdır...
				if (usufruct == null) {
					usufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), UsufructConstants.HEPSI);
					if (usufruct == null) {
						throw new KSPException(ErrorConstants.H047_errorCode,
								"intifa işlemleri listesinde Ek tanım referansı intifa kapsamına denk düşen bir kayıt olmalıdır");
					}
				}
			}
			// İntifa iptal edilecek kapsam H ise İNTİFA İŞLEMLERİ Listesinde
			// (Ek tanım Referansı+ H kapsamlı intifa) veya
			// (Ek tanım Referansı + O kapsamlı İntifa ve Ek tanım Referansı + T
			// kapsamlı İntifa)
			// kaydı bulunmalıdır. Hata Kodu =”H063”
			else if (usufructContent.charAt(0) == UsufructConstants.HEPSI_CHAR) {
				usufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), UsufructConstants.HEPSI);
				Usufruct usufrcutContentO = null;
				Usufruct usufrcutContentT = null;

				if (usufruct == null) {
					usufrcutContentO = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()),
							UsufructConstants.OY_HAKKI);
					usufrcutContentT = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()),
							UsufructConstants.TEMETTU_HAKKI);

					if ((usufrcutContentO == null) && (usufrcutContentT == null)) {
						throw new KSPException(ErrorConstants.H063_errorCode, "H kapsamlı intifa veya O + T kapsamlı intifa kaydı bulunmalıdır");
					}
				}
			}

			// Malik hesabının bakiyesinin öğrenilmesi
			// String serbestSubAccOid =
			// UsufructUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
			String subAccOid = UsufructUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(subAccount).getAsString("subAccOid");
			/**
			 * # INSTRUCTION_GET_BALANCE # # inputs: ACCOUNT_OID,
			 * SUBACCOUNT_OID, ISIN_MIC_OID # or ACCOUNT_OID, SUBACCOUNT_OID,
			 * ISIN_MIC_OID, ADD_DEF_CODE_OID # or ADD_DEF_CODE_OID # or
			 * ADD_DEF_CODE_OID, ISIN # or SUBACCOUNT_OID # outputs: OID #
			 * ADD_DEF_CODE_OID # ACCOUNT_OID # SUBACCOUNT_OID # ISIN_MIC_OID #
			 * BALANCE # returns the balance information according the provided
			 * criteria
			 */
			SP balanceSP = new SP();
			SP balanceSPOut = null;
			balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSP.put("ACCOUNT_OID", accountSP.getAsString("ACC_OID"));
			balanceSP.put("SUBACCOUNT_OID", subAccOid);
			balanceSP.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
			balanceSP.put("ADD_DEF_CODE_OID", secAddDef.getAsString("ADD_DEF_CODE_OID"));

			balanceSPOut = ServiceExecuter.execute(balanceSP);

			if (balanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
				throw new KSPException(ErrorConstants.B028_errorCode, "Malik hesaptaki bakiye verlen miktardan fazla olmalıdır");
			}
			else if (new BigDecimal(balanceSPOut.getAsString("BALANCE")).compareTo(amount) < 0) {
				throw new KSPException(ErrorConstants.B028_errorCode, "Malik hesaptaki bakiye verlen miktardan fazla olmalıdır");
			}

			// Eğer Ek tanımın 3. digiti H ise ve iptal edilen kapsam O veya T
			// ise;
			// İntifa işlemleri listesinde Ek tanımın son 5 digitinde yer alan
			// referans kullanılarak
			// iptal sonrası kalan (O veya T) intifa kapsamı için kayıt olup
			// olmadığına bakılır,
			// eğer kayıt yok ise kalan intifa kapsamı için İNTİFA İŞLEMLERİ
			// Listesine kayıt atılır.
			if (addDefCode.charAt(2) == UsufructConstants.HEPSI_CHAR) {
				if ((usufructContent.charAt(0) == UsufructConstants.OY_HAKKI_CHAR)
						|| (usufructContent.charAt(0) == UsufructConstants.TEMETTU_HAKKI_CHAR)) {
					String relatedContent = null;
					if (usufructContent.charAt(0) == UsufructConstants.TEMETTU_HAKKI_CHAR) {
						relatedContent = UsufructConstants.TEMETTU_HAKKI;
					}
					else {
						relatedContent = UsufructConstants.OY_HAKKI;
					}

					// İntifa işlemleri listesindeki diğer kayıt okunuyor..
					Usufruct otherUsufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), relatedContent);
					if (otherUsufruct == null) {
						Usufruct myUsufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()),
								UsufructConstants.HEPSI);

						myUsufruct.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						myUsufruct.setUsufructContent(relatedContent);
						myUsufruct.setNominalUnit(amount);
						session.save(myUsufruct);
						session.flush();
					}
				}
			}

			// yeni bir ektanım üretilmektedir
			String newAddDefCode = null;
			String newContent = "";
			if (addDefCode.charAt(2) != usufructContent.charAt(0)) { // intifa
																		// kapsamı
																		// ile
																		// ek
																		// tanımın
																		// 3
																		// üncü
																		// karekteri
																		// aynı
																		// değilse
				if (usufructContent.charAt(0) == UsufructConstants.OY_HAKKI_CHAR) {
					newAddDefCode = addDefCode.substring(0, 2) + "T" + addDefCode.substring(3, addDefCode.length());
					newContent = "T";
				}
				else if (usufructContent.charAt(0) == UsufructConstants.TEMETTU_HAKKI_CHAR) {
					newAddDefCode = addDefCode.substring(0, 2) + "O" + addDefCode.substring(3, addDefCode.length());
					newContent = "O";
				}
			}
			else {
				if (addDefCode.charAt(3) == 'Y') {
					newAddDefCode = addDefCode.substring(0, 2) + "X" + addDefCode.substring(3, addDefCode.length());
				}
				else {
					newAddDefCode = addDefCode.substring(0, 2);
				}
			}

			if (newAddDefCode == null)
				throw new IllegalArgumentException("newAddDefCode is null!");

			if (newAddDefCode.length() == 2) {
				if (newAddDefCode.charAt(1) == 'X') {
					newAddDefCode = addDefCode.substring(0, 1);
				}
			}

			// yeni ek tanım üretilir
			SecAdditionalDef tmpAddDefObj = SecuritiesUtil.getDefinedAddDef("", newAddDefCode);

			SP addDefSp = new SP();

			// eğer daha önce tanımlı değilse yenisi yaratılır
			if (tmpAddDefObj == null) {
				// Açıklama alanının oluşturulması
				SP descSP = new SP();
				descSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ADDDEF_DESCRIPTION);
				descSP.put("EKTANIMKODU", newAddDefCode);
				descSP.put("HALKAACIKLIKDURUMU", secAddDef.existsKey("IS_OPEN") ? secAddDef.getAsString("IS_OPEN") : "");
				descSP.put("BAGLAM", secAddDef.existsKey("BAGLAM") ? secAddDef.getAsString("BAGLAM") : "");
				descSP.put("NAMA_HAMILINE", secAddDef.existsKey("BEAR_NOM") ? secAddDef.getAsString("BEAR_NOM") : "");
				descSP = ServiceExecuter.execute(descSP);

				addDefSp.setServiceName(MksServiceEnum.SECURITIES_NEW_SEC_ADDDEFF);
				addDefSp.put("EKTANIMKODU", newAddDefCode);
				if (secAddDef.existsKey("IS_OPEN"))
					addDefSp.put("HALKAACIKLIKDURUMU", secAddDef.getAsString("IS_OPEN"));
				else
					addDefSp.put("HALKAACIKLIKDURUMU", "");
				if (secAddDef.existsKey("PAYMENT_BAN_STAT"))
					addDefSp.put("ODEMEYASAGI", secAddDef.getAsString("PAYMENT_BAN_STAT"));
				else
					addDefSp.put("ODEMEYASAGI", "");
				if (secAddDef.existsKey("BEAR_NOM"))
					addDefSp.put("NAMA_HAMILINE", secAddDef.getAsString("BEAR_NOM"));
				else
					addDefSp.put("NAMA_HAMILINE", "");
				if (secAddDef.existsKey("INTIFA"))
					addDefSp.put("INTIFA_KAPSAMI", secAddDef.getAsString("INTIFA"));
				else
					addDefSp.put("INTIFA_KAPSAMI", "");
				if (secAddDef.existsKey("BAGLAM"))
					addDefSp.put("BAGLAM", secAddDef.getAsString("BAGLAM"));
				else
					addDefSp.put("BAGLAM", "");
				if (secAddDef.existsKey("BAN_STAT"))
					addDefSp.put("YASAKLILIKDURUMU", secAddDef.getAsString("BAN_STAT"));
				else
					addDefSp.put("YASAKLILIKDURUMU", "");
				if (secAddDef.existsKey("BAN_STAT"))
					addDefSp.put("YASAKLILIKREFERANSDURUMU", secAddDef.getAsString("BAN_STAT"));
				else
					addDefSp.put("YASAKLILIKREFERANSDURUMU", "");

				addDefSp.put("ACIKLAMA", descSP.getAsString("ADDDEF_DESC"));
				addDefSp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				addDefSp.put("MSG_FUNCTION_OID", spin.getAsString("MSG_FUNCTION_OID"));
				addDefSp.put("SENDER_REFERENCE", " ");
				addDefSp.put("ORDER_INDEX", "0");
				addDefSp = ServiceExecuter.execute(addDefSp);

			}
			else {
				addDefSp.put("ADD_DEF_CODE_OID", tmpAddDefObj.getObjid());
			}

			if (newContent.length() == 1) {
				// ilgili değerler intifa listesine kaydedilir
				List list = UsufructUtil.getUsufructsByRefNoContent(usufruct.getBanRefNo(), newContent);

				if (list.size() == 0) {
					Usufruct myUsufruct = (Usufruct) usufruct.clone();
					myUsufruct.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					myUsufruct.setUsufructContent(newContent);
					myUsufruct.setNominalUnit(amount);
					session.save(myUsufruct);
					session.flush();
				}

			}

			/**
			 * # SECURITIES_MAKE_INSTRUCTION_TM50 #
			 * input:OLD_ADD_DEF_CODE_OID,NEW_ADD_DEF_CODE_OID,AMOUNT,MBR_OID,
			 * ACC_OID,ISIN_MIC_OID,MESSAGE_OID
			 */
			SP instructionSP = new SP();
			instructionSP.put("OLD_ADD_DEF_CODE_OID", secAddDef.getAsString("ADD_DEF_CODE_OID"));
			instructionSP.put("NEW_ADD_DEF_CODE_OID", addDefSp.getAsString("ADD_DEF_CODE_OID"));
			instructionSP.put("MKK_TM50_OLD_INST_CODE", SecuritiesConstants.ITIPC_INST_CODE);
			instructionSP.put("MKK_TM50_INST_CODE", SecuritiesConstants.ITIPG_INST_CODE);
			instructionSP.put("AMOUNT", amount);
			instructionSP.put("MBR_OID", sdrMember.getAsString("MBR_OID"));
			instructionSP.put("ACC_OID", accountSP.getAsString("ACC_OID"));
			instructionSP.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
			instructionSP.put("SUB_ACCOUNT_OID", balanceSPOut.getAsString("SUBACCOUNT_OID"));
			instructionSP.put("BALANCE_OID", balanceSPOut.getAsString("OID"));
			instructionSP.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
			instructionSP.put("MSG_TYPE", "IT");
			instructionSP.put("ACIKLAMA", "INTIFA CIKIS EK TANIM DONUSUMU");
			instructionSP.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50);

			instructionSP = ServiceExecuter.execute(instructionSP);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

}