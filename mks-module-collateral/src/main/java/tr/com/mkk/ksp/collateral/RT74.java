package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ALT_FLAG;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ART_FLAG;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_GIRIS;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.collateral.orm.PlTransaction;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Alt Art Rehin Giriş
 * 
 * @author aaytar
 */
@Component(name = MksComponent.Collateral)
public final class RT74 implements ErrorConstants {

	public static SP validate(SP inSp) throws KSPException {
		SP tempSp = new SP();
		SP outSp = new SP();
		try {
			String sdrMember = inSp.getAsString("FROM_MBR_CODE");
			String valorDate = inSp.getAsString("VALOR_DATE");
			String rcvMember = inSp.getAsString("TO_MBR_CODE");
			String sdrAccNo = inSp.getAsString("FROM_ACCOUNT");
			String rcvAccNo = inSp.getAsString("TO_ACCOUNT");
			String plRcvSubAcc = inSp.getAsString("TO_SUBACCOUNT");
			String plSdrSubAcc = inSp.getAsString("FROM_SUBACCOUNT");
			String sender = inSp.getAsString("SENDER");
			String senderMember = inSp.getAsString("SENDER_MEMBER");
			String isin = inSp.getAsString("ISIN");
			String mic = inSp.getAsString("MIC");
			String addDef = inSp.getAsString("ADD_DEF_CODE");

			String senderMemberType = "";
			String recieverMemberType = "";

			
			SP isinSecClassSP = new SP();
			isinSecClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			isinSecClassSP.put("ISIN", isin);
			isinSecClassSP = ServiceExecuter.execute(isinSecClassSP);

			if (isinSecClassSP.getAsStringNotFound("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_EUS))
					throw new KSPException(ErrorConstants.RT68_errorCode, "ELUS tipindeki kıymetler için Alt / Art rehin işlemleri yapılamaz");
			
			
			SP tmpSP = new SP();
			tmpSP.put("USER_CODE", sender);
			tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			String userType = ServiceExecuter.execute(tmpSP).getAsString("USER_TYPE");

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("MEMBER_ID", sdrMember);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				outSp.put("FROM_MEMBER_OID", tempSp.get("MBR_OID").toString());

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put("MEMBER_ID", sdrMember);
				tempSp = ServiceExecuter.execute(tempSp);
				senderMemberType = tempSp.get("MBR_CLASS_CODE").toString();
				outSp.put("FROM_MEMBER_TYPE", senderMemberType);
			}

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", rcvMember);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				outSp.put("TO_MEMBER_OID", tempSp.get("MBR_OID").toString());
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put("MEMBER_ID", rcvMember);
				tempSp = ServiceExecuter.execute(tempSp);
				recieverMemberType = tempSp.get("MBR_CLASS_CODE").toString();
				outSp.put("TO_MEMBER_TYPE", recieverMemberType);
			}

			// Valor Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T094_errorCode,
						"Valör Tarihi Güncel Tarihten Büyük Yada Eşit Olmalıdır!.");

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", sdrMember);
			tempSp.put("ACC_NO", sdrAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outSp.put("FROM_ACC_OID", tempSp.get("ACC_OID").toString());

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", rcvMember);
			tempSp.put("ACC_NO", rcvAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outSp.put("TO_ACC_OID", tempSp.get("ACC_OID").toString());

			// Saklama Hesabının MKK Sicil Numarası Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			tempSp.put("MEMBER_ID", rcvMember);
			tempSp.put("ACC_NO", rcvAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				throw new KSPException(Y134_errorCode, "Saklama Hesabının MKK Sicil Numarası Olmalıdır.!");

			// Alan Hesabı Kontrol İşlemleri
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", rcvMember);
			tempSp.put("ACC_NO", rcvAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outSp.put("PL_RCV_ACC_OID", tempSp.get("ACC_OID").toString());

			// Alan Hesabının MKK Sicil Numarası Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			tempSp.put("MEMBER_ID", rcvMember);
			tempSp.put("ACC_NO", rcvAccNo);
			tempSp = ServiceExecuter.execute(tempSp);

			if (tempSp.isEmpty())
				throw new KSPException(RT44_errorCode, "Alan Yatırımcı Hesabının MKK Sicil Numarası Olmalıdır!.");

			// Alan Alt Hesap
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", plRcvSubAcc);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outSp.put("TO_SUBACCOUNT_OID", tempSp.get("subAccOid").toString());
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			// From SubAccount
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", plSdrSubAcc);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				outSp.put("FROM_SUBACCOUNT_OID", tempSp.get("subAccOid").toString());
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Gönderen Alt Hesap Sitemde Bulunamadı!.");

			// MIC+ISIN Kodu Tanımlı Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN", isin);
			tempSp.put("MIC", mic);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp = ServiceExecuter.execute(tempSp);
			outSp.put("ISIN_MIC_OID", tempSp.get("ISIN_MIC_OID").toString());

			// Ek Tanım Tanımlı Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_CODE", addDef);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_ID", rcvMember);
			tempSp = ServiceExecuter.execute(tempSp);
			outSp.put("ADD_DEF_CODE_OID", tempSp.get("ADD_DEF_CODE_OID").toString());
			String isOpen = tempSp.get("IS_OPEN").toString();

			if (recieverMemberType.equals(KSPConstants.IHRACCI)
					|| senderMemberType.equals(KSPConstants.IHRACCI)) {
				if (!isOpen.equals("N")) {
					throw new KSPException(RT10_errorCode, "Ek Tanim Kapali olmalidir.");
				}
			}

			if (!senderMember.equals(KSPConstants.TAKASBANK_CODE) && !senderMember.equals(sdrMember)) {
				throw new KSPException(MY04_errorCode,
						"Mesajı gönderen üye TVS değil ise, Mesajı gönderen üye kodu ile RT gönderen üye kodu aynı olmalıdır.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	/**
	 * MKK_RT_NEW_ALT_ART_PL_ENTRY Alt Art Rehin giriş işlemini gerçekleştirir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_NEW_ALT_ART_PL_ENTRY)
	public SP processOrder_NEW_PL_ENTRY(SP inSp) throws KSPException {
		Session session = null;
		Iterator iterator = null;
		PlEntry pleGiris = null;
		PlEntry pleCikis = null;
		PlTransaction plTrans = null;
		try {
			session = HibernateUtil.getSession();
			SP tempSp = new SP();
			String addDefOid = inSp.getAsString("ADD_DEF_CODE_OID");
			String isinMicOid = inSp.getAsString("ISIN_MIC_OID");
			String fromSubOid = inSp.getAsString("FROM_SUBACCOUNT_OID");
			String fromAccOid = inSp.getAsString("FROM_ACC_OID");
			String valorDate = inSp.getAsString("VALOR_DATE");
			String fromMemberCode = inSp.getAsString("FROM_MBR_CODE");
			String toMemberCode = inSp.getAsString("TO_MBR_CODE");
			String toAccNo = inSp.getAsString("TO_ACCOUNT");
			String toSubAccNo = inSp.getAsString("TO_SUBACCOUNT");
			String plRef = inSp.getAsString("REF");
			String msgIdOid = inSp.getAsString("MSG_ID_OID");
			String orderRowNo = inSp.getAsString("ORDER_NO");
			String plReason = inSp.getAsString("PL_REASON");
			String isinKodu = inSp.getAsString("ISIN");
			String plSendAccNo = inSp.getAsString("FROM_ACCOUNT");
			String amount = inSp.getAsString("ADET");
			String explanation = inSp.getAsString("EXP");
			String fromMemberOid = inSp.getAsString("FROM_MEMBER_OID");
			String toMemberOid = inSp.getAsString("TO_MEMBER_OID");
			String toMemberType = inSp.getAsString("TO_MEMBER_TYPE");
			String toAccOid = inSp.getAsString("TO_ACC_OID");
			String plRcvAccOid = inSp.getAsString("PL_RCV_ACC_OID");
			String toSubOid = inSp.getAsString("TO_SUBACCOUNT_OID");
			String rtTipi = inSp.getAsString("RT_TIPI");
			String plAlacakliHesap = inSp.getAsString("PL_ALACAKLI_HESAP");
			String plGonderenHesap = inSp.getAsString("PL_GONDEREN_HESAP");

			SP gercekDetaySP = new SP();
			gercekDetaySP.setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID);
			gercekDetaySP.put("PL_LIST_OID", inSp.getAsString("PL_LIST_OID"));
			gercekDetaySP = ServiceExecuter.execute(gercekDetaySP);
			// RehinDetay kayıtları
			String saklayanUye = gercekDetaySP.getAsString("RCV_MEMBER").toString();
			String saklayanHesap = gercekDetaySP.getAsString("RCV_ACCOUNT").toString();
			String saklayanAltHesap = gercekDetaySP.getAsString("RCV_SUBACCOUNT").toString();
			String gonderenUye = gercekDetaySP.getAsString("SENDER_MEMBER");
			String gonderenHesap = gercekDetaySP.getAsString("SENDER_ACCOUNT").toString();
			String gonderenAltHesap = gercekDetaySP.getAsString("SENDER_SUBACCOUNT").toString();
			String contractNo = gercekDetaySP.getAsString("CONTRACT_NO").toString();
			String reason = gercekDetaySP.getAsString("REASON").toString();
			String saklamaci = gercekDetaySP.getAsString("PL_RCV_ACCOUNT").toString();

			// Gönderen Hesabın MKK Sicil Numarası Olmalıdır.
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			tempSp.put("MEMBER_ID", fromMemberCode);
			tempSp.put("ACC_NO", plSendAccNo);
			tempSp = ServiceExecuter.execute(tempSp);

			if (tempSp.isEmpty()) {
				throw new KSPException(Y133_errorCode, "Gönderen Hesabın MKK Sicil Numarası Olmalıdır!");
			}

			// 'RT Saklamacı üye türü “İhraçcı” ise; ISIN o ihraçcı üye
			// tarafından ihrac edilmiş olmalıdır' kontrolü.
			if (toMemberType.equals(KSPConstants.IHRACCI)) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				tempSp.put("ISIN", isinKodu);
				tempSp = ServiceExecuter.execute(tempSp);

				if (!toMemberOid.equals(tempSp.get("MBR_ID_OID").toString())) {
					throw new KSPException(RT07_errorCode, "Saklamacı üye türü İhraçcı ise ISIN o ihraçcı üye tarafından ihrac edilmiş olmalıdır!.");
				}
			}

			if (fromMemberCode.equals(toMemberCode) && plSendAccNo.equals(toAccNo))
				throw new KSPException(RT39_errorCode, "Rehin gönderen uye+hesap ile rehin alan uye+hesap aynı olamaz.");

			if (!fromMemberCode.equals(toMemberCode)
					&& !toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				throw new KSPException(Y132_errorCode, "Gönderen Kurum ile Saklama Kurum aynı ise Saklama Alt Hesabı RHNV olmalıdır.");

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			tempSp.put("ISIN", isinKodu);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClasses = CacheUtil.getGeneralParamByKeyCode("KT131_SEC_CLASS_CODE", "").getKeyValue();
			String secClassCodes[] = secClasses.trim().split(",");

			for (int s = 0; s < secClassCodes.length; s++) {
				if (StringUtils.equals(tempSp.getAsString("SEC_CLASS_CODE"), secClassCodes[s]) && CollateralUtil.isAmountHasKurush(amount))
					throw new KSPException(KT131_errorCode, "Rehin Teminat girilecek adet küsuratlı olamaz");
			}
			PlBalance plb = session.get(PlBalance.class, inSp.getAsString("PL_BALANCE_OID"));
			if (StringUtils.equals("", plb.getAltArtFlag()) && StringUtils.equals(rtTipi, CollateralConstants.ALT_FLAG))
				throw new KSPException(RT45_errorCode, "");

			if (StringUtils.equals("", plb.getAltArtFlag()) && StringUtils.equals(rtTipi, CollateralConstants.ART_FLAG))
				throw new KSPException(RT46_errorCode, "");

			if (!StringUtils.equals(fromMemberOid, toMemberOid) && StringUtils.equals(rtTipi, CollateralConstants.ALT_FLAG))
				throw new KSPException(RT47_errorCode, "Alt Rehin ilişkisinde saklayan ve Alt Rehin tesis edilen kurum aynı olmalıdır.");


			PlTransaction plTransExist = CollateralUtil.anyRelatedPlTransaction(RT_GIRIS, StringUtils.equals(rtTipi, ART_FLAG) ? ALT_FLAG : ART_FLAG,
					gonderenUye, gonderenHesap, gonderenAltHesap, saklayanUye, saklamaci, saklayanAltHesap, toMemberOid, toAccOid, toSubOid, plRef,
					plReason, "");
			boolean exist = plTransExist == null ? false : (plTransExist.getMsgIdOid().equals(msgIdOid) ? false : true);
			if (StringUtils.equals(rtTipi, CollateralConstants.ALT_FLAG) && exist)
				throw new KSPException(RT48_errorCode, "");

			if (StringUtils.equals(rtTipi, CollateralConstants.ART_FLAG) && exist)
				throw new KSPException(RT49_errorCode, "");

			plTransExist = CollateralUtil.anyRelatedPlTransaction(RT_GIRIS, rtTipi, gonderenUye, gonderenHesap, gonderenAltHesap, "", "", "",
					toMemberOid, toAccOid, toSubOid, plRef, "", "");
			exist = plTransExist == null ? false : (plTransExist.getMsgIdOid().equals(msgIdOid) ? false : true);
			if (exist && StringUtils.equals(rtTipi, CollateralConstants.ALT_FLAG))
				throw new KSPException(RT51_errorCode, "");

			if (exist && StringUtils.equals(rtTipi, CollateralConstants.ART_FLAG))
				throw new KSPException(RT52_errorCode, "");

			if (!StringUtils.equals(saklayanUye, toMemberOid) && StringUtils.equals(rtTipi, CollateralConstants.ART_FLAG))
				throw new KSPException(RT53_errorCode, "");

			if (!StringUtils.equals(fromSubOid, toSubOid))
				throw new KSPException(RT54_errorCode, "Alt Rehin ilişkisinde saklayan ve Alt Rehin tesis edilen kurum aynı olmalıdır.");

			if (StringUtils.equals(toAccOid, plAlacakliHesap) || StringUtils.equals(toAccOid, plGonderenHesap))
				throw new KSPException(RT63_errorCode, "Alan hesap bilgisi ile Alt/Art rehin tesis edilecek hesap biligisi aynı olamaz.");

			if (StringUtils.equals(rtTipi, CollateralConstants.ALT_FLAG)) {
				pleGiris = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, valorDate, RT_GIRIS, plRef, plReason, fromMemberOid, fromAccOid,
						fromSubOid, toMemberOid, toAccOid, toSubOid, amount, isinMicOid, addDefOid, GIRIS, explanation, plRcvAccOid,
						CollateralConstants.PL_TYPE_ALT_GIRIS);
				pleCikis = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, valorDate, RT_CIKIS, contractNo, reason, gonderenUye, gonderenHesap,
						gonderenAltHesap, saklayanUye, saklayanHesap, saklayanAltHesap, amount, isinMicOid, addDefOid, GIRIS, explanation, saklamaci,
						CollateralConstants.PL_TYPE_ALT_GIRIS);
				plTrans = CollateralUtil.createNewPlTransaction(CollateralConstants.ALT_FLAG, msgIdOid, GIRIS, "", plRef, gonderenHesap, gonderenUye,
						gonderenAltHesap, plReason, RT_GIRIS, toAccOid, toMemberOid, toSubOid, contractNo, reason, "", fromAccOid, fromMemberOid,
						fromSubOid);
			}
			else if (StringUtils.equals(rtTipi, CollateralConstants.ART_FLAG)) {
				pleGiris = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, valorDate, RT_GIRIS, plRef, plReason, fromMemberOid, fromAccOid,
						gonderenAltHesap, toMemberOid, toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) ? toAccOid : fromAccOid, toSubOid,
						amount, isinMicOid, addDefOid, GIRIS, explanation, plRcvAccOid, CollateralConstants.PL_TYPE_ART_GIRIS);
				pleCikis = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, valorDate, RT_CIKIS, contractNo, reason, gonderenUye, gonderenHesap,
						gonderenAltHesap, saklayanUye, saklayanHesap, saklayanAltHesap, amount, isinMicOid, addDefOid, GIRIS, explanation, saklamaci,
						CollateralConstants.PL_TYPE_ART_GIRIS);
				plTrans = CollateralUtil.createNewPlTransaction(CollateralConstants.ART_FLAG, msgIdOid, GIRIS, "", plRef, gonderenHesap, gonderenUye,
						gonderenAltHesap, plReason, RT_GIRIS, toAccOid, toMemberOid, toSubOid, contractNo, reason, "", saklamaci, saklayanUye,
						fromSubOid);
			}
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", inSp.getAsString("SENDER"));
			tempSp.put("MBR_ID", inSp.getAsString("SENDER_MEMBER"));
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.PURPOSE_RT76_ALT_ART_REHIN_ONAY);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.RT76_ALT_ART_REHIN_ONAY);
				tempSp.put("PL_ENTRY_OID", pleGiris.getObjid());
				tempSp.put("PL_ENTRY_CIKIS_OID", pleCikis.getObjid());
				tempSp.put("PL_TRANSACTIONS_OID", plTrans.getObjid());
				tempSp.put("SENDER", inSp.getAsString("SENDER"));
				tempSp.put("SENDER_MEMBER", inSp.getAsString("SENDER_MEMBER"));
				tempSp.put("MSG_SEQ_NO", orderRowNo);
				tempSp.put("MESSAGE_OID", msgIdOid);
				tempSp.put("ALT_ART_FLAG", rtTipi);
				try {
					ServiceExecuter.execute(tempSp);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.INFO, "GR durumundaki kayit onaylanirken hata almistir");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return new SP();
	}
}