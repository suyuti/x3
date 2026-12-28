/*
 * Created on 03.May.2004
 *
 */
package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.RefNoGenerator;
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
 * İntifa ekleme işlemleri
 */
@Component(name = MksComponent.Securities)
public class IT10 {

	/**
	 * <b>Servis adi: </b>USUFRUCT_NEW_USUFRUCT <br>
	 * <b>Amac: </b>İntifa Ekleme işlemi için kullanılan servistir. <br>
	 * <b>Spect: </b>İntifa İşlemleri->IT10 İntifa Giriş <br>
	 * <b>Input: </b>OWNER_ACC_ID, USUFRUCT_MBR_ID, USUFRUCT_CONTENT, MIC, ISIN, ADD_DEF_CODE, ADET, USUFRUCT_ACC_ID, SENDER_TYPE, TYPE, PURPOSE, OWNER_ACC_MBR, SENDER, TYPE, PURPOSE, OWNER_ACC_MBR
	 * <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.USUFRUCT_NEW_USUFRUCT)
	public SP newUsufruct(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		try {
			String ownerAccId = spin.getAsString("OWNER_ACC_ID");
			String usufructMbrId = spin.getAsString("USUFRUCT_MBR_ID");
			String usufructContent = spin.getAsString("USUFRUCT_CONTENT");
			String mic = spin.getAsString("MIC");
			String isin = spin.getAsString("ISIN");
			String addDefCode = spin.getAsString("ADD_DEF_CODE");
			BigDecimal amount = spin.get("ADET").toBigDecimal();
			String usufructAccId = spin.getAsString("USUFRUCT_ACC_ID");
			String userType = spin.getAsString("SENDER_TYPE");
			String msgType = spin.getAsString("TYPE");
			String msgFunction = spin.getAsString("PURPOSE");
			String ownerMbrId = spin.getAsString("OWNER_ACC_MBR");

			session = HibernateUtil.getSession();

			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Kıymet Transfer Giriş, Üye Kodu :Kıymet Gönderen Üye Kodu, İşlev:Giriş
			 */
			SP privNewTrans = new SP();

			privNewTrans.put("USER_CODE", spin.getAsString(UsufructConstants.MESSAGE_SENDER_USER));
			privNewTrans.put("MBR_ID", spin.getAsString("OWNER_ACC_MBR"));
			privNewTrans.put("MSG_TYPE", spin.getAsString(UsufructConstants.MESSAGE_TYPE_CODE));
			privNewTrans.put("MSG_PURPOSE", spin.getAsString(UsufructConstants.MESSAGE_PURPOSE));

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			/**
			 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID Üye kontrol işlemleri
			 */
			SP sdrMember = new SP();

			sdrMember.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			sdrMember.put("MEMBER_ID", ownerMbrId);
			sdrMember.put("USER_TYPE", userType);
			sdrMember.put("MSG_TYPE", msgType);
			sdrMember.put("MSG_FUNCTION", msgFunction);
			sdrMember.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			sdrMember.put("MIC_CODE", mic);

			SP sdrMemberSPout = ServiceExecuter.execute(sdrMember);
			sdrMember.putAll(sdrMemberSPout);

			/**
			 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID Üye kontrol işlemleri
			 */
			SP usufructMbr = new SP();

			usufructMbr.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			usufructMbr.put("MEMBER_ID", usufructMbrId);
			usufructMbr.put("USER_TYPE", userType);
			usufructMbr.put("MSG_TYPE", msgType);
			usufructMbr.put("MSG_FUNCTION", msgFunction);
			usufructMbr.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			usufructMbr.put("MIC_CODE", mic);

			SP usufructMbrout = ServiceExecuter.execute(usufructMbr);
			usufructMbr.putAll(usufructMbrout);

			/**
			 * ACCOUNT_VALIDATE_ACCOUNT (ACC_OID veya MEMBER_ID/ACC_NO) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) ACC_OID
			 */

			SP ownerAcc = new SP();
			ownerAcc.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			ownerAcc.put("MEMBER_ID", ownerMbrId);
			ownerAcc.put("ACC_NO", ownerAccId);
			ownerAcc.put("USER_TYPE", userType);
			ownerAcc.put("MSG_TYPE", msgType);
			ownerAcc.put("MSG_FUNCTION", msgFunction);
			ownerAcc.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

			ownerAcc = ServiceExecuter.execute(ownerAcc);

			/**
			 * ACCOUNT_VALIDATE_ACCOUNT (ACC_OID veya MEMBER_ID/ACC_NO) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) ACC_OID
			 */

			SP usufructAcc = new SP();
			usufructAcc.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			usufructAcc.put("MEMBER_ID", usufructMbrId);
			usufructAcc.put("ACC_NO", usufructAccId);
			usufructAcc.put("USER_TYPE", userType);
			usufructAcc.put("MSG_TYPE", msgType);
			usufructAcc.put("MSG_FUNCTION", msgFunction);
			usufructAcc.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);

			usufructAcc = ServiceExecuter.execute(usufructAcc);

			// sicil numarası kontrolleri yapılır
			/**
			 * # ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO # input : MEMBER_ID, ACC_NO # output : INV_OID,FIRST_NAME,LAST_NAME,REG_NO,TITLE,GERCEK_TUZEL # Hesaba ait yatırımcıları döner
			 */

			SP ownerInv = new SP();
			ownerInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			ownerInv.put("ACC_NO", ownerAccId);
			ownerInv.put("MEMBER_ID", ownerMbrId);

			ownerInv = ServiceExecuter.execute(ownerInv);

			if (ownerInv.isEmpty()) {
				throw new KSPException(ErrorConstants.Y133_errorCode, "Malik hesabın MKK Sicil numarası olmalıdır");
			}

			SP usufructInv = new SP();
			usufructInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			usufructInv.put("ACC_NO", usufructAccId);
			usufructInv.put("MEMBER_ID", usufructMbrId);
			usufructInv = ServiceExecuter.execute(usufructInv);

			if (usufructInv.isEmpty()) {
				throw new KSPException(ErrorConstants.Y134_errorCode, "İntifa hak sahibi hesabının MKK Sicil numarası olmalıdır");
			}

			for (int i = 0; i < spin.getSize("SICIL_TABLOSU"); ++i) {
				String regNo = spin.getAsString("SICIL_TABLOSU", i, "REG_NO"); // 3
				boolean isDefined = false;
				for (int j = 0; j < usufructInv.getSize("LIST"); ++j) {
					String regNo2 = usufructInv.getAsString("LIST", j, "REG_NO");
					if (regNo.equals(regNo2)) {
						isDefined = true;
						break;
					}
				}
				if (!isDefined) {
					throw new KSPException(ErrorConstants.Y139_errorCode, "İntifa hak sahibi sicil numaraları,"
							+ "intifa hak sahibi Hesabı ile eşleşmiş MKK ssicil numaraları ile bire bir eşleşmiş olmalıdır");
				}
			}

			// kıymet kontrolleri yapılır
			// MIC + ISIN kontrolü yapılır.
			// #input:ISIN,MIC,USER_TYPE,MSG_TYPE,MSG_FUNCTION
			// output:ISIN_MIC_OID
			SP isinMicSp = new SP();
			isinMicSp.put("ISIN", isin);
			isinMicSp.put("MIC", mic);
			isinMicSp.put("USER_TYPE", userType);
			isinMicSp.put("MSG_TYPE", msgType);
			isinMicSp.put("MSG_FUNCTION", msgFunction);

			isinMicSp = SecuritiesUtil.validateIsinMic(isinMicSp);

			// Ek Tanım, tanımlı olmalıdır. Hata kodu= “H014”
			// #input:ADD_DEF_CODE,USER_TYPE,MSG_TYPE,MSG_FUNCTION
			// output:ADD_DEF_CODE_OID,IS_OPEN,BAN_STAT,BAGLAM,PAYMENT_BAN_STAT,TESCIL,BAN_REF_NO,ACIKLAMA
			SP secAddDef = new SP();
			secAddDef.put("ADD_DEF_CODE", addDefCode);
			secAddDef.put("USER_TYPE", userType);
			secAddDef.put("MSG_TYPE", msgType);
			secAddDef.put("MSG_FUNCTION", msgFunction);
			secAddDef.put("SENDER_RECEIVER", KSPConstants.SENDER);
			secAddDef.put("MBR_ID", usufructMbrId);

			secAddDef = SecuritiesUtil.validateAddDefCode(secAddDef);

			if (usufructContent.equals(UsufructConstants.HEPSI)) {
				if (addDefCode.length() >= 3) {
					if ((addDefCode.charAt(2) != ' ') && (addDefCode.charAt(2) != 'X')) {
						throw new KSPException(ErrorConstants.H041_errorCode, "Ektanımın 3. digiti boşluk veya X olmalıdır");
					}
				}
			}
			else if (usufructContent.equals(UsufructConstants.OY_HAKKI)) {
				if (addDefCode.length() > 3) {
					if ((addDefCode.charAt(2) == 'H') || (addDefCode.charAt(2) == 'O')) {
						throw new KSPException(ErrorConstants.H042_errorCode, "Ektanımın 3. digiti H veya O  olmamalıdır");
					}
				}
			}
			else if (usufructContent.equals(UsufructConstants.TEMETTU_HAKKI)) {
				if (addDefCode.length() > 3) {
					if ((addDefCode.charAt(2) == 'H') || (addDefCode.charAt(2) == 'T')) {
						throw new KSPException(ErrorConstants.H042_errorCode, "Ektanımın 3. digiti H veya T  olmamalıdır");
					}
				}
			}

			// Malik hesabının bakiyesinin öğrenilmesi
			String subAccOid = UsufructUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(spin.getAsString("ALT_HESAP")).getAsString("subAccOid");

			/**
			 * # INSTRUCTION_GET_BALANCE # # inputs: ACCOUNT_OID, SUBACCOUNT_OID, ISIN_MIC_OID # or ACCOUNT_OID, SUBACCOUNT_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID # or ADD_DEF_CODE_OID # or
			 * ADD_DEF_CODE_OID, ISIN # or SUBACCOUNT_OID # outputs: OID # ADD_DEF_CODE_OID # ACCOUNT_OID # SUBACCOUNT_OID # ISIN_MIC_OID # BALANCE # returns the balance information according the
			 * provided criteria
			 */
			SP balanceSP = new SP();
			balanceSP.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSP.put("ACCOUNT_OID", ownerAcc.getAsString("ACC_OID"));
			balanceSP.put("SUBACCOUNT_OID", subAccOid);
			balanceSP.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
			balanceSP.put("ADD_DEF_CODE_OID", secAddDef.getAsString("ADD_DEF_CODE_OID"));

			SP balanceSPOut = ServiceExecuter.execute(balanceSP);

			if (balanceSPOut.get("BALANCE_COUNT").toInteger() == 0) {
				throw new KSPException(ErrorConstants.B028_errorCode, "Malik hesaptaki bakiye verilen miktardan fazla olmalıdır");
			}
			else if (new BigDecimal(balanceSPOut.getAsString("BALANCE")).compareTo(amount) < 0) {
				throw new KSPException(ErrorConstants.B028_errorCode, "Malik hesaptaki bakiye verilen miktardan fazla olmalıdır");
			}

			String dueDate = null;
			if (spin.existsKey("VADESI")) {
				dueDate = spin.getAsString("VADESI");

				if (dueDate.length() == 8) {
					// vade kontrolü yapılıyor
					MKKDateTime today = new MKKDateTime(true);
					MKKDateTime vadeDate = new MKKDateTime(dueDate);

					if (!(MKKDateTimeUtil.isAfterDate(vadeDate, today))) {
						throw new KSPException(ErrorConstants.T068_errorCode, "İntifa vadesi güncel tarihten büyük olmalıdır");
					}
				}

			}

			// yeni ek tanım kodu ve referansı yaratılır
			String newAddDefCode = null;
			String banRefNo = null;

			if (addDefCode.length() == 0) {
				banRefNo = scanUsufructs(ownerAcc.getAsString("ACC_OID"), sdrMember.getAsString("MBR_OID"), usufructContent, dueDate,
						usufructAcc.getAsString("ACC_OID"), usufructMbr.getAsString("MBR_OID"));
				newAddDefCode = "XX" + usufructContent + "X" + banRefNo;
			}
			else if (addDefCode.length() == 1) {
				banRefNo = scanUsufructs(ownerAcc.getAsString("ACC_OID"), sdrMember.getAsString("MBR_OID"), usufructContent, dueDate,
						usufructAcc.getAsString("ACC_OID"), usufructMbr.getAsString("MBR_OID"));
				newAddDefCode = addDefCode + "X" + usufructContent + "X" + banRefNo;
			}
			else if (addDefCode.length() == 2) {
				banRefNo = scanUsufructs(ownerAcc.getAsString("ACC_OID"), sdrMember.getAsString("MBR_OID"), usufructContent, dueDate,
						usufructAcc.getAsString("ACC_OID"), usufructMbr.getAsString("MBR_OID"));
				newAddDefCode = addDefCode + usufructContent + "X" + banRefNo;
			}
			/*
			 * Yasaklı kıymete ilk kez intifa tesis ediliyorsa yani İntifa verilecek Ektanımın 3. ve 4. digiti “XY” ise , İntifa verilecek Ektanımın 3. digiti verilen intifa kapsamı ile (O/T/H)
			 * değiştirilerek yeni ektanım elde edilir. (Örneğin OY, TY, HY) Yeni referans numarası olarak eski referans numarası kullanılır.
			 */ else if (addDefCode.substring(2, 4).equals("XY")) {
				newAddDefCode = addDefCode.substring(0, 2) + usufructContent + addDefCode.substring(3, addDefCode.length());
				banRefNo = addDefCode.substring(4, addDefCode.length());
			}
			else if (addDefCode.substring(1, 3).equals("ZX")) {
				newAddDefCode = addDefCode.substring(0, 2) + usufructContent + addDefCode.substring(3, addDefCode.length());
				banRefNo = addDefCode.substring(4, addDefCode.length());
			}
			/*
			 * Yasaklı ve intifalı kıymete tekrardan intifa tesis ediliyorsa yani İntifa verilecek Ektanımın 3. ve 4. digiti ‘OY’ veya ’TY’ ise yeni ektanım “HY” olur.
			 */ else if (addDefCode.substring(2, 4).equals("OY") || addDefCode.substring(2, 4).equals("TY")) { // 381-392
																												// arasını
																												// comment
																												// içerisine
																												// al
																												// kullanılmıyor.
																												// Yeni
																												// bir
																												// referans
																												// numarası
																												// üretilir.
				SP newBanRefNoSP = new SP();
				newBanRefNoSP.setServiceName(MksServiceEnum.SECURITIES_GET_NEW_BAN_REF_NO);

				newBanRefNoSP = ServiceExecuter.execute(newBanRefNoSP);
				if (newBanRefNoSP.isEmpty()) {
					throw new KSPException(ErrorConstants.M077_errorCode, "Yasak referans numarası üretilemedi");
				}

				banRefNo = newBanRefNoSP.getAsString("BAN_REF_NO");

				// i.Üretilen yeni referans numarasına, eski ektanıma ait yasak
				// ilişkileri taşınır.
				// ii.Sadece eski ektanımdaki intifa kapsamına ait İNTİFA kaydı
				// yeni referansa taşınır.
				banRefNo = scanUsufructs(ownerAcc.getAsString("ACC_OID"), sdrMember.getAsString("MBR_OID"), usufructContent, dueDate,
						usufructAcc.getAsString("ACC_OID"), usufructMbr.getAsString("MBR_OID"));
				newAddDefCode = addDefCode.substring(0, 2) + "HY" + banRefNo;

				// Eski ek tanım oy hakkı intifası varsa...
				Usufruct oldUsufruct = null;
				if (addDefCode.charAt(2) == UsufructConstants.OY_HAKKI_CHAR) {
					oldUsufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), UsufructConstants.OY_HAKKI);
				}
				else {
					oldUsufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()),
							UsufructConstants.TEMETTU_HAKKI);
				}

				if (oldUsufruct != null && !addDefCode.substring(4, addDefCode.length()).equals(banRefNo)) {
					// burası yeni eklendi
					Usufruct temp = UsufructUtil.getUsufructbyContentAndRefNo(banRefNo, oldUsufruct.getUsufructContent());
					if (temp == null) {
						oldUsufruct.setBanRefNo(banRefNo);
						oldUsufruct.setNominalUnit(amount);
						oldUsufruct.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(oldUsufruct);
						session.flush();
					}
				}
				else if (oldUsufruct == null) {
					throw new KSPException(ErrorConstants.M076_errorCode, "İlgili intifa kaydı bulunamadı.");
				}

			}
			// Yasaksız bir kıymete tekrar intifa tesis edilecekse
			else if (addDefCode.charAt(3) == 'X' && (addDefCode.charAt(2) == 'O' || addDefCode.charAt(2) == 'T')) {
				banRefNo = scanUsufructs(ownerAcc.getAsString("ACC_OID"), sdrMember.getAsString("MBR_OID"), usufructContent, dueDate,
						usufructAcc.getAsString("ACC_OID"), usufructMbr.getAsString("MBR_OID"));
				newAddDefCode = addDefCode.substring(0, 2) + "HX" + banRefNo;

				// Eski ek tanım oy hakkı intifası varsa...
				Usufruct oldUsufruct = null;
				if (addDefCode.charAt(2) == UsufructConstants.OY_HAKKI_CHAR) {
					oldUsufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()), UsufructConstants.OY_HAKKI);
				}
				else {
					oldUsufruct = UsufructUtil.getUsufructbyContentAndRefNo(addDefCode.substring(4, addDefCode.length()),
							UsufructConstants.TEMETTU_HAKKI);
				}

				if (oldUsufruct != null && !addDefCode.substring(4, addDefCode.length()).equals(banRefNo)) {
					Usufruct temp = new Usufruct();
					temp = UsufructUtil.getUsufructbyContentAndRefNo(banRefNo, oldUsufruct.getUsufructContent());
					if (temp == null) {
						oldUsufruct.setBanRefNo(banRefNo);
						oldUsufruct.setNominalUnit(amount);
						oldUsufruct.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(oldUsufruct);
						session.flush();
					}
				}
				else if (oldUsufruct == null) {
					throw new KSPException(ErrorConstants.M076_errorCode, "İlgili intifa kaydı bulunamadı.");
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

				addDefSp.put("INTIFA_KAPSAMI", newAddDefCode.charAt(2));

				if (secAddDef.existsKey("BAGLAM"))
					addDefSp.put("BAGLAM", secAddDef.getAsString("BAGLAM"));
				else
					addDefSp.put("BAGLAM", "");
				if (secAddDef.existsKey("BAN_STAT"))
					addDefSp.put("YASAKLILIKDURUMU", secAddDef.getAsString("BAN_STAT"));
				else
					addDefSp.put("YASAKLILIKDURUMU", "");
				addDefSp.put("YASAKLILIKREFERANSDURUMU", banRefNo);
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

			// İntifa listesinde ilgili kayıt yoksa kayıt atılacak...

			if (UsufructUtil.getUsufruct(sdrMember.getAsString("MBR_OID"), ownerAcc.getAsString("ACC_OID"), usufructMbr.getAsString("MBR_OID"),
					usufructAcc.getAsString("ACC_OID"), dueDate, usufructContent) == null) {

				// ilgili değerler intifa listesine kaydedilir
				Usufruct myUsufruct = new Usufruct();
				myUsufruct.setUsufructMbrIdOid(usufructMbr.getAsString("MBR_OID"));
				myUsufruct.setUsufructContent(usufructContent);
				if (dueDate.length() == 8)
					myUsufruct.setDueDate(dueDate);
				myUsufruct.setIsinMicIdOid(isinMicSp.getAsString("ISIN_MIC_OID"));
				myUsufruct.setAddDefOid(addDefSp.getAsString("ADD_DEF_CODE_OID"));
				myUsufruct.setNominalUnit(amount);
				myUsufruct.setUsufructAccNoOid(usufructAcc.getAsString("ACC_OID"));
				myUsufruct.setBanRefNo(banRefNo);
				myUsufruct.setIsDistressed("N");
				myUsufruct.setOwnerMbrIdOid(sdrMember.getAsString("MBR_OID"));
				myUsufruct.setOwnerAccNoOid(ownerAcc.getAsString("ACC_OID"));

				myUsufruct.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(myUsufruct);
				session.flush();
			}

			SP memberSP = new SP();
			memberSP.put("ACC_OID", ownerAcc.getAsString("ACC_OID"));
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			memberSP = ServiceExecuter.execute(memberSP);
			if (memberSP.isEmpty()) {
				throw new KSPException(ErrorConstants.M078_errorCode, "İlgili üye bilgileri bulunamadı");
			}
			/**
			 * # SECURITIES_MAKE_INSTRUCTION_TM50 # input:OLD_ADD_DEF_CODE_OID,NEW_ADD_DEF_CODE_OID,AMOUNT,MBR_OID, ACC_OID,ISIN_MIC_OID,MESSAGE_OID
			 */
			SP instructionSP = new SP();
			instructionSP.put("OLD_ADD_DEF_CODE_OID", secAddDef.getAsString("ADD_DEF_CODE_OID"));
			instructionSP.put("NEW_ADD_DEF_CODE_OID", addDefSp.getAsString("ADD_DEF_CODE_OID"));
			instructionSP.put("MKK_TM50_OLD_INST_CODE", SecuritiesConstants.ITGRC_INST_CODE);
			instructionSP.put("MKK_TM50_INST_CODE", SecuritiesConstants.ITGRG_INST_CODE);
			instructionSP.put("AMOUNT", amount);
			instructionSP.put("MBR_OID", memberSP.getAsString("MBR_OID"));
			instructionSP.put("ACC_OID", ownerAcc.getAsString("ACC_OID"));
			instructionSP.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
			instructionSP.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
			instructionSP.put("MSG_TYPE", "IT");
			instructionSP.put("ACIKLAMA", "INTIFA GIRIS EK TANIM DONUSUMU");
			instructionSP.put("BALANCE_OID", balanceSPOut.get("OID").toString());
			instructionSP.put("SUB_ACCOUNT_OID", subAccOid);
			instructionSP.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50);

			ServiceExecuter.execute(instructionSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * 
	 * @param ownerAccIdOid
	 * @param ownerMbrIdOid
	 * @param usufructContent
	 * @param dueDate
	 * @param usufructAccIdOid
	 * @param usufructMbrIdOid
	 * @return
	 * @throws KSPException
	 */
	private static String scanUsufructs(String ownerAccIdOid, String ownerMbrIdOid, String usufructContent, String dueDate, String usufructAccIdOid,
			String usufructMbrIdOid) throws KSPException {

		String banRefNo = null;
		try {
			banRefNo = null;

			Usufruct tmpUsufruct = UsufructUtil.getUsufruct(ownerMbrIdOid, ownerAccIdOid, usufructMbrIdOid, usufructAccIdOid, dueDate,
					usufructContent);
			if (tmpUsufruct != null) {
				banRefNo = tmpUsufruct.getBanRefNo();
			}
			else {
				banRefNo = RefNoGenerator.createRefNo(Long.parseLong(HibernateUtil.sequenceGenerator("SEQ_BAN_REF_NO")), "");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return banRefNo;
	}	

}