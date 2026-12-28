package tr.com.mkk.ksp.collateral;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressBalance;

/**
 * Rehin/Teminat Çıkış İşlemleri için yazılmış sınıf.
 * 
 * @author vdogan
 * @ex-author aguner
 * @param inSp
 * @return outSp
 * @throws KSPException
 * @ex-author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT30 implements ErrorConstants {

	/**
	 * MKK_RT_EXIT_PL_DISTRESS_ENTRY
	 * 
	 * Giriş Yapılmış Rehin Teminat Kayıtlarının Çıkışını Sağlamak İçin Yazılmış
	 * Bri Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_DISTRESS_PL_ENTRY)
	public SP processOrder_EXIT_PL_DISTRESS_ENTRY(SP inSp) throws KSPException {

		Session session = null;
		Iterator iterator = null;
		SP tempSp = new SP();

		try {
			session = HibernateUtil.getSession();
			String distListOid = inSp.getAsString("DIST_LIST_OID");// DIST_LIST_OID
			String altArtFlag = inSp.getAsString("ALT_ART_FLAG");
			String valorDate = inSp.getAsString("MKK_RT_VALOR_DATE");
			String fromMemberCode = inSp.getAsString("MKK_RT_FROM_MBR_CODE");
			String toMemberCode = inSp.getAsString("MKK_RT_TO_MBR_CODE");
			String toAccNo = inSp.getAsString("MKK_RT_TO_ACCOUNT"); // alacakli
																	// hesap
			String plCustodyAccNo = ""; // saklama hesap
			String toSubAccNo = inSp.getAsString("MKK_RT_TO_SUBACCOUNT");
			String plRef = inSp.getAsString("MKK_RT_REF");
			plRef = plRef.trim();
			if (plRef.equals("")) {
				plRef = " ";
			}
			String msgIdOid = inSp.getAsString("MKK_RT_MSG_ID_OID");
			String msgId = inSp.getAsString("MKK_RT_MSG_ID");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");
			String msgFuncOid = inSp.getAsString("MKK_RT_MSG_FUNCTION_OID");

			// Information Contained in the Order
			String orderRowNo = inSp.getAsString("MKK_RT_ORDER_NO");// Emir Sıra
																	// Numarası
			String plReason = inSp.getAsString("MKK_RT_NEDEN");// R/T Verme
																// Nedeni
			String micKodu = inSp.getAsString("MKK_RT_MIC");// Mic
			String isinKodu = inSp.getAsString("MKK_RT_ISIN");// Isın
			String addDefKodu = inSp.getAsString("MKK_RT_EK_TANIM");// Ek Tanım
			String plSendAccNo = inSp.getAsString("MKK_RT_YATIRIMCI_HESAP_NO");// Gönderen
																				// Yatırımcı
																				// Hesap
																				// No
			String plSendSubAccNo = inSp.getAsString("MKK_YATIRIMCI_ALT_HESAP_NO");// Gönderen
																					// Yatırımcı
																					// Alt
																					// Hesap
																					// NO
			String amount = inSp.getAsString("MKK_RT_CEKILECEK_ADET");// Teminata
																		// Gönderilen
																		// Kıymet
																		// Adeti
			String explanation = inSp.getAsString("MKK_RT_EXP");// Açıklama
			String correctionMsgId = null;
			String correctionSeqNo = null;

			// OID RELATED
			String fromMemberOid = "";
			String toMemberOid = "";
			String fromAccOid = "";
			String toAccOid = ""; // saklama hesap oid
			String plRcvAccOid = ""; // alacak hesap oid
			String fromSubOid = "";
			String toSubOid = "";
			String addDefOid = "";
			String isinMicOid = "";

			//////////////////////////////////////////////////
			if (toSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
				plCustodyAccNo = toAccNo;
			else if (toSubAccNo.equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
				plCustodyAccNo = plSendAccNo;

			tempSp.put("USER_CODE", sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			String userType = ServiceExecuter.execute(tempSp).getAsString("USER_TYPE");

			// From Member
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", fromMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			fromMemberOid = tempSp.get("MBR_OID").toString();

			// To Member
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", toMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			toMemberOid = tempSp.get("MBR_OID").toString();

			if (!StringUtils.isEmpty(altArtFlag))
				throw new KSPException(RT55_errorCode, "Rehin kaldırma gerçekleştirilemez, ilgili kayda ait Alt-Art Rehin Kaydı vardır.");

			// From SubAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", plSendSubAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				fromSubOid = tempSp.get("subAccOid").toString();
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Gönderen Alt Hesap Sistemde Bulunamadı!.");

			// To SubACcount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", toSubAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				toSubOid = tempSp.get("subAccOid").toString();
			else
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");

			if (inSp.existsKey("MKK_RT_MSGID"))
				correctionMsgId = inSp.getAsString("MKK_RT_MSGID");// Correction
																	// MsgId

			if (inSp.existsKey("MKK_RT_EMIR_SIRA_NO"))
				correctionSeqNo = inSp.getAsString("MKK_RT_EMIR_SIRA_NO");// Correction
																			// Seq
																			// No

			// FromAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", fromMemberCode);
			tempSp.put("ACC_NO", plSendAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			fromAccOid = tempSp.get("ACC_OID").toString();

			// ToAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put("MEMBER_ID", toMemberCode);
			tempSp.put("ACC_NO", plCustodyAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			toAccOid = tempSp.get("ACC_OID").toString();

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			tempSp.put("ACC_OID", toAccOid);
			ServiceExecuter.execute(tempSp);

			// FromAccount
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", toMemberCode);
			tempSp.put("ACC_NO", toAccNo);
			tempSp = ServiceExecuter.execute(tempSp);
			plRcvAccOid = tempSp.get("ACC_OID").toString();

			// Alt Hesap Kontrolü
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_IS_SUB_ACC_AUTH_DEFINED);
			tempSp.put("MSG_FUNC_OID", msgFuncOid);
			tempSp.put("SEND_SUB_ACC_OID", toSubOid);
			tempSp.put("RCV_SUB_ACC_OID", fromSubOid);
			if (fromMemberCode.equals(toMemberCode))
				tempSp.put("IN_OUT_FLAG", "I");
			else
				tempSp.put("IN_OUT_FLAG", "O");
			ServiceExecuter.execute(tempSp);

			// RT Çeken alt hesap SERB veya TAVB olmalıdır
			if (!(plSendSubAccNo.equals(KSPConstants.SERBEST) || plSendSubAccNo.equals(KSPConstants.TAV)))
				throw new KSPException(ErrorConstants.M086_errorCode, "RT çeken alt hesap SERB veya TAVB olmalıdır!");

			// Isin,Mic
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			tempSp.put("MIC", micKodu);
			tempSp.put("ISIN", isinKodu);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				isinMicOid = tempSp.get("ISIN_MIC_OID").toString();
			else
				throw new KSPException(H086_errorCode, "Sistem Hatası. Kıymet Sistemde Tanımlı Değil!.");

			// KT143 hata kontrolu
			if (CollateralUtil.isAmountHasKurush(amount)) {
				SP crossListingIsinSP = new SP();
				crossListingIsinSP.setServiceName(MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID);
				crossListingIsinSP.put("ISIN_MIC_OID", isinMicOid);
				crossListingIsinSP = ServiceExecuter.execute(crossListingIsinSP);
				if (!crossListingIsinSP.isEmpty() && "0".equals(crossListingIsinSP.getAsString("DIGIT"))) {
					throw new KSPException(ErrorConstants.KT143_errorCode);
				}
			}

			// Isin, Mic Validation
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put("ISIN_MIC_OID", isinMicOid);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp = ServiceExecuter.execute(tempSp);

			// Ek Tanım Tanımlı Olmalıdır
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put("ADD_DEF_CODE", addDefKodu);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_FUNCTION", CollateralConstants.RT30_PURPOSE_EXIT_ENTRY);
			tempSp.put("SENDER_RECEIVER", KSPConstants.RECEIVER);
			tempSp.put("MBR_ID", fromMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			addDefOid = tempSp.get("ADD_DEF_CODE_OID").toString();

			DistressBalance db = CollateralUtil.getDefinedDistressBalance(distListOid, isinMicOid, addDefOid);
			if (new BigDecimal(amount).compareTo(db.getAmount()) > 0)
				throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");

			// Kıymet sınıfı DİBS ise, Rehin Teminat girilecek adet küsuratlı
			// olamaz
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

			PlEntry plEntry = new PlEntry();
			plEntry.setMsgIdOid(msgIdOid);
			plEntry.setMsgSeqNo(Long.parseLong(orderRowNo));
			plEntry.setValorDate(valorDate);
			plEntry.setPlType(RT_CIKIS);
			plEntry.setPlContractno(plRef);
			plEntry.setPlReason(plReason);
			plEntry.setMemberByRcvMbrIdOid(toMemberOid);
			plEntry.setAccountByRcvAccIdOid(toAccOid);
			plEntry.setAccountByPlRcvAccIdOid(plRcvAccOid);
			plEntry.setRcvSubaccNoOid(toSubOid);
			plEntry.setIsinsMicOid(isinMicOid);
			plEntry.setSecAdditionalDefOid(addDefOid);
			plEntry.setMemberBySdrMbrIdOid(fromMemberOid);
			plEntry.setAccountBySdrAccIdOid(fromAccOid);
			plEntry.setSdrSubaccNoOid(KSPConstants.HACZ);
			plEntry.setOpStat(GIRIS);
			plEntry.setPlContractno(plRef);
			plEntry.setAmount(new BigDecimal(amount));
			plEntry.setPlComment(explanation);
			plEntry.setDistListOid(distListOid);
			plEntry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(plEntry);
			session.flush();

			tempSp = new SP();
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("ORDER_INDEX", orderRowNo);
			tempSp.put("MESSAGE_OID", msgIdOid);
			tempSp.put("MESSAGE_ID", msgId);
			tempSp.put("MSG_FUNCTION_OID", msgFuncOid);
			tempSp.put("SENDER_MEMBER", senderMember);
			tempSp.put("GONDEREN_UYE_KODU", fromMemberCode);
			tempSp.put("SAKLAMACI_UYE_KODU", toMemberCode);
			tempSp.put("VALOR_TARIHI", valorDate);
			tempSp.put("SAKLAMA_HESAP", plCustodyAccNo);
			tempSp.put("SAKLAMA_ALT_HESAP", toSubAccNo);
			tempSp.put("ALAN_HESAP", toAccNo);
			tempSp.put("REFERANS", plRef);
			tempSp.put("NEDEN", plReason);
			tempSp.put("MIC", micKodu);
			tempSp.put("ISIN", isinKodu);
			tempSp.put("EK_TANIM", addDefKodu);
			tempSp.put("GONDEREN_HESAP", plSendAccNo);
			tempSp.put("GONDEREN_ALT_HESAP", plSendSubAccNo);
			tempSp.put("ADET", amount);
			tempSp.put("ACIKLAMA", explanation);
			tempSp.put("TYPE", inSp.getAsString("MKK_RT_TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("MKK_RT_PURPOSE"));

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", sender);
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.RT22_PURPOSE_APPROVE);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
				tempSp.put("MSG_FUNC_CODE", CollateralConstants.RT22_PURPOSE_APPROVE);
				tempSp.put("MSG_TYPE_CODE", KSPConstants.REHIN_TEMINAT);
				msgFuncOid = ServiceExecuter.execute(tempSp).getAsString("MSG_FUNC_OID");
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_APPROVE);
				tempSp.put("MKK_RT_SENDER", sender);
				tempSp.put("MKK_RT_SENDER_MEMBER", senderMember);

				tempSp.put("MKK_RT_MKK_MSJ_NO", msgId);
				tempSp.put("MKK_RT_EMIR_SIRA_NO", orderRowNo);

				if (correctionMsgId != null && correctionSeqNo != null) {
					tempSp.remove("MKK_RT_MKK_MSJ_NO");
					tempSp.remove("MKK_RT_EMIR_SIRA_NO");
					tempSp.put("MKK_RT_MKK_MSJ_NO", correctionMsgId);
					tempSp.put("MKK_RT_EMIR_SIRA_NO", correctionSeqNo);
				}

				tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
				tempSp.put("ORDER_INDEX", orderRowNo);
				tempSp.put("MKK_RT_MSG_ID_OID", msgIdOid);
				tempSp.put("MKK_RT_MSG_FUNCTION_OID", msgFuncOid);
				tempSp.put("MKK_RT_TYPE", KSPConstants.REHIN_TEMINAT);
				tempSp.put("MKK_RT_PURPOSE", CollateralConstants.RT22_PURPOSE_APPROVE);

				ServiceExecuter.execute(tempSp);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}
		return new SP();
	}// end of method orderProcess
}// end of class