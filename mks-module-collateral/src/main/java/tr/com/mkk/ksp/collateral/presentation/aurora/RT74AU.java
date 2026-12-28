package tr.com.mkk.ksp.collateral.presentation.aurora;

import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.RT74;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Rehin/Teminat Verme Talep Girişi İçin Yazılmış Bir Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT74AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * Ekran Üzerinden Kaydet Tuşunu Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT74_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP msgRelParam = new SP();
		SP orderRelParam = new SP();
		SP spRetMsg;
		String error = "";
		String purpose = CollateralConstants.PURPOSE_RT74_ALT_ART_REHIN_GIRIS;
		try {

			if (inBag.get("MKK_RT_PL_REASON").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Rehin/Teminat Nedenini Girerek Tekrar Deneyiniz.");

			if (inBag.get("MKK_RT_FROM_ACCOUNT").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Gönderen Hesap Girerek Tekrar Deneyiniz.");

			if (inBag.get("MKK_RT_TO_MBR_CODE").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Üye Kodunu Girerek Tekrar Deneyiniz.");

			if (inBag.get("MKK_RT_TO_ACCOUNT").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Hesap Girerek Tekrar Deneyiniz.");

			if (inBag.get("MKK_RT_TO_SUBACCOUNT").toString().equals(""))
				ExceptionHandler.throwCSException("Lütfen Saklamacı Alt Hesap Girerek Tekrar Deneyiniz.");

			int totalSize = inBag.getSize("MKK_RT_TABLE");

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Rehin/Teminata Alıncak Kıymet Bilgilerini Girerek Tekrar Deneyiniz");

			boolean check = false;
			int count = 0;
			for (int i = 0; i < totalSize; i++) {
				if (!(inBag.get("MKK_RT_TABLE", i, "MKK_RT_ADET").toString()
						.equals("0") || inBag.get("MKK_RT_TABLE", i,
								"MKK_RT_ADET").toString().equals("0.000"))) {
					check = true;
					count = count + 1;
				}
			}
			if (count > 0 && count != 1)
				ExceptionHandler.throwCSException("Lütfen Bir Kayıt İçin Kıymet Adeti Girerek Tekrar Deneyiniz");
			if (!check)
				ExceptionHandler.throwCSException("Lütfen Kıymet Adeti Girerek Tekrar Deneyiniz");

			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			spRetMsg = createMessage(inBag, KSPConstants.REHIN_TEMINAT, purpose);

			orderRelParam.putAll(spRetMsg);
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_ALT_ART_PL_ENTRY);
			orderRelParam.put("SENDER_REFERENCE", spRetMsg.getAsString("SENDER_REFERENCE"));
			orderRelParam.put("VALOR_DATE", new MKKDateTime(true).toDateString());
			orderRelParam.put("FROM_MBR_CODE", inBag.get("MKK_RT_FROM_MBR_CODE").toString());
			orderRelParam.put("FROM_ACCOUNT", inBag.get("MKK_RT_FROM_ACCOUNT").toString());
			orderRelParam.put("FROM_SUBACCOUNT", inBag.get("MKK_RT_FROM_SUBACCOUNT").toString());
			orderRelParam.put("TO_MBR_CODE", inBag.get("MKK_RT_TO_MBR_CODE").toString());
			orderRelParam.put("TO_ACCOUNT", inBag.get("MKK_RT_TO_ACCOUNT").toString());
			orderRelParam.put("TO_SUBACCOUNT", inBag.get("MKK_RT_TO_SUBACCOUNT").toString());
			orderRelParam.put("REF", inBag.get("MKK_RT_REF").toString());
			orderRelParam.put("MSG_ID_OID", spRetMsg.getAsString("MESSAGE_OID"));
			orderRelParam.put("MKK_RT_MSG_FUNCTION_OID", spRetMsg.getAsString("MSG_FUNCTION_OID"));
			orderRelParam.put("MSG_ID", spRetMsg.get("MESSAGE_ID").toString());
			orderRelParam.put("SENDER", sender);
			orderRelParam.put("SENDER_MEMBER", senderMember);
			orderRelParam.put("TYPE", KSPConstants.REHIN_TEMINAT);
			orderRelParam.put("PURPOSE", purpose);
			orderRelParam.put("RT_TIPI", inBag.get("RT_TIPI").toString());
			orderRelParam.put("EXP", inBag.get("MKK_RT_EXP").toString());
			orderRelParam.put("PL_REASON", inBag.get("MKK_RT_PL_REASON").toString());
			orderRelParam.put("PL_ALACAKLI_HESAP", inBag.get("PL_ALACAKLI_HESAP").toString());
			orderRelParam.put("PL_GONDEREN_HESAP", inBag.get("PL_GONDEREN_HESAP").toString());
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				// Adet Sıfırsa Almıyoruz
				if (!(inBag.get("MKK_RT_TABLE", i, "MKK_RT_ADET").toString().equals("0")
						|| inBag.get("MKK_RT_TABLE", i, "MKK_RT_ADET").toString().equals("0.000"))) {

					CollateralUtil.checkUserAndAddDefCodeIsKF(spRetMsg.getAsString("SENDER_USER_OID"), inBag.get("MKK_RT_TABLE", i, "MKK_RT_EK").toString());

					orderRelParam.put("ORDER_NO", Integer.toString(i + 1));
					orderRelParam.put("MIC", inBag.get("MKK_RT_TABLE", i, "MKK_RT_MIC").toString());
					orderRelParam.put("ISIN", inBag.get("MKK_RT_TABLE", i, "MKK_RT_ISIN").toString());
					orderRelParam.put("ADD_DEF_CODE", inBag.get("MKK_RT_TABLE", i, "MKK_RT_EK").toString());
					orderRelParam.put("ADET", inBag.get("MKK_RT_TABLE", i, "MKK_RT_ADET").toString());
					orderRelParam.put("PL_LIST_OID", inBag.get("MKK_RT_TABLE", i, "PL_LIST_OID").toString());
					orderRelParam.put("PL_LIST_OID", inBag.get("MKK_RT_TABLE", i, "PL_LIST_OID").toString());
					orderRelParam.put("PL_BALANCE_OID", inBag.get("MKK_RT_TABLE", i, "PL_BALANCE_OID").toString());
					msgRelParam.putAll(orderRelParam);
					SP tempSp = RT74.validate(msgRelParam);

					orderRelParam.put("FROM_MEMBER_OID", tempSp.getAsString("FROM_MEMBER_OID"));
					orderRelParam.put("TO_MEMBER_OID", tempSp.getAsString("TO_MEMBER_OID"));
					orderRelParam.put("FROM_MEMBER_TYPE", tempSp.getAsString("FROM_MEMBER_TYPE"));
					orderRelParam.put("TO_MEMBER_TYPE", tempSp.getAsString("TO_MEMBER_TYPE"));
					orderRelParam.put("TO_ACC_OID", tempSp.getAsString("TO_ACC_OID"));
					orderRelParam.put("PL_RCV_ACC_OID", tempSp.getAsString("PL_RCV_ACC_OID"));
					orderRelParam.put("TO_SUBACCOUNT_OID", tempSp.getAsString("TO_SUBACCOUNT_OID"));
					orderRelParam.put("FROM_SUBACCOUNT_OID", tempSp.getAsString("FROM_SUBACCOUNT_OID"));
					orderRelParam.put("FROM_ACC_OID", tempSp.getAsString("FROM_ACC_OID"));
					orderRelParam.put("ADD_DEF_CODE_OID", tempSp.getAsString("ADD_DEF_CODE_OID"));
					orderRelParam.put("ISIN_MIC_OID", tempSp.getAsString("ISIN_MIC_OID"));
					try {
						ServiceExecuter.execute(orderRelParam);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, e.getMessage());
						error = "\n" + error.trim() + "Emir :" + (i + 1) + "," + "Error Reason : " + e.getMessage() + ",";
					}
				}
			} // end of for
			if (error.equals("")) {
				createScreenMessage(outBag, orderRelParam.getAsString("MSG_ID") + " Referans Numarası ile RT Giriş İşlemleriniz Gerçekleştirilmiştir");
			}
			else {
				createScreenMessage(outBag, "Mesajınız " + orderRelParam.getAsString("MSG_ID") + " Referans Numarası ile Kaydedilmiştir" + "\n" + "Alınan Hatalar: " + "\n" + error);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of method save

	/**
	 * Ekran Tarafından Portföyü Aktarmak İçin Kullanılan Servistir.
	 * 
	 * @author aaytar
	 * @param inBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT74_FIND_PORTFOY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT74_FIND_PORTFOY)
 public static CSBag findPortfoy(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tempSp = new SP();
		try {
			createRemoteCallLog(inBag);
			String mbrId = inBag.get("MKK_RT_MBR_ID").toString();
			if (mbrId.equals("")) {
				ExceptionHandler.throwCSException("Lütfen Üye Kodunu Girerek Tekrar Deneyiniz.");
			}
			String accountNo = inBag.get("MKK_RT_ACCOUNT").toString();
			if (accountNo.equals("")) {
				ExceptionHandler.throwCSException("Lütfen Hesap Numarasını Girerek Tekrar Deneyiniz.");
			}

			String subAccountCode = inBag.get("MKK_RT_SUBACCOUNT").toString();
			if (subAccountCode.equals("")) {
				ExceptionHandler.throwCSException("Lütfen Alt Hesap Girerek Tekrar Deneyiniz.");
			}

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put("MEMBER_ID", mbrId);
			tempSp.put("ACC_NO", accountNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty()) {
				ExceptionHandler.throwCSException("Üyeye Ait Hesap Sistemde Bulunamadı.");
			}

			String accountOid = tempSp.get("ACC_OID").toString();
			String mbrOid = tempSp.get("MEMBER_ID_OID").toString();
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", subAccountCode);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty()) {
				ExceptionHandler.throwCSException("Alt Hesap Sistemde Bulunamadı.");
			}

			String subAccountOid = tempSp.get("subAccOid").toString();

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_ART_ALT_PL_BALANCES);
			tempSp.put("ACCOUNT_OID", accountOid);
			tempSp.put("SUBACCOUNT_OID", subAccountOid);
			tempSp.put("MBR_OID", mbrOid);
			tempSp.put("RT_TIPI", inBag.get("RT_TIPI").toString());
			tempSp = ServiceExecuter.execute(tempSp);
			int i = tempSp.getSize("BALANCE");
			int row = 0;
			for (int j = 0; j < i; j++) {
				if (!tempSp.get("BALANCE", j, "BALANCE").toString().equals("0")) {
					outBag.put("MKK_RT_TABLE", row, "MKK_RT_MIC", tempSp.get("BALANCE", j, "MIC").toString());
					outBag.put("MKK_RT_TABLE", row, "MKK_RT_ISIN", tempSp.get("BALANCE", j, "ISIN").toString());
					outBag.put("MKK_RT_TABLE", row, "MKK_RT_EK", tempSp.get("BALANCE", j, "ADD_DEF_CODE").toString());
					outBag.put("MKK_RT_TABLE", row, "MKK_RT_BAKIYE", tempSp.get("BALANCE", j, "BALANCE").toString());
					outBag.put("MKK_RT_TABLE", row, "REFERANS", tempSp.get("BALANCE", j, "REFERANS").toString());
					outBag.put("MKK_RT_TABLE", row, "RT_NEDENI", tempSp.get("BALANCE", j, "RT_NEDENI").toString());
					outBag.put("MKK_RT_TABLE", row, "PL_LIST_OID", tempSp.get("BALANCE", j, "PL_LIST_OID").toString());
					outBag.put("MKK_RT_TABLE", row, "PL_BALANCE_OID",
							null != tempSp.get("BALANCE", j, "PL_BALANCE_OID") ? tempSp.get("BALANCE", j, "PL_BALANCE_OID").toString() : "");
					row++;
				}
			} // end of for
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of method findPortfoy

	/**
	 * Rehin detay kaydını ekrana listeler.
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT74_GET_RT_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT74_GET_RT_DETAIL)
 public static CSBag getRtDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			String plListOid = inBag.get("PL_LIST_OID").toString();
			Query<?> query = session
					.createQuery("SELECT " +
							"aimRcv.mbrAccNo , " +
							"aimSdr.mbrAccNo ," +
							"aimAlacakli.mbrAccNo ," +
							"mRcv.mbrId,mSdr.mbrId," +
							"sub.subAccCode," +
							"plList.accountByRcvAccIdOid," +
							"plList.accountBySdrAccIdOid," +
							"plList.accountByPlRcvAccIdOid," +
							"plList.memberByRcvMbrIdOid," +
							"plList.memberBySdrMbrIdOid," +
							"plList.rcvSubaccNoOid ," +
							"plList.sdrSubaccNoOid ," +
							"subSdr.subAccCode" +
							" FROM " +
							"PlList plList," +
							"AccsInMbr aimRcv," +
							"AccsInMbr aimSdr," +
							"AccsInMbr aimAlacakli," +
							"Member mRcv," +
							"Member mSdr," +
							"SubAccount subSdr, " +
							"SubAccount sub " +
							" WHERE " +
							"plList.objid =:objid " +
							"and aimRcv.account.objid = plList.accountByRcvAccIdOid " +
							"and aimSdr.account.objid = plList.accountBySdrAccIdOid " +
							"and aimAlacakli.account.objid = plList.accountByPlRcvAccIdOid  " +
							"and mRcv.objid = plList.memberByRcvMbrIdOid " +
							"and mSdr.objid = plList.memberBySdrMbrIdOid " +
							"and sub.objid = plList.rcvSubaccNoOid " +
							"and subSdr.objid = plList.sdrSubaccNoOid ");
			query.setParameter("objid", plListOid);
			it = query.iterate();
			while (it.hasNext()) {
				Object[] row = (Object[]) it.next();
				outBag.put("RT_DETAY", 0, "SAKLAYAN_UYE", row[3].toString());
				outBag.put("RT_DETAY", 0, "SAKLAYAN_HESAP", row[0].toString());
				outBag.put("RT_DETAY", 0, "SAKLAYAN_ALT_HESAP", row[5].toString());
				outBag.put("RT_DETAY", 0, "GONDEREN_UYE", row[4].toString());
				outBag.put("RT_DETAY", 0, "GONDEREN_HESAP", row[1].toString());
				outBag.put("RT_DETAY", 0, "ALACAKLI_HESAP", row[2].toString());
				outBag.put("RT_DETAY", 0, "SAKLAYAN_UYE_OID", row[9].toString());
				outBag.put("RT_DETAY", 0, "SAKLAYAN_HESAP_OID", row[6].toString());
				outBag.put("RT_DETAY", 0, "SAKLAYAN_ALT_HESAP_OID", row[11].toString());
				outBag.put("RT_DETAY", 0, "GONDEREN_UYE_OID", row[10].toString());
				outBag.put("RT_DETAY", 0, "GONDEREN_HESAP_OID", row[7].toString());
				outBag.put("RT_DETAY", 0, "GONDEREN_ALT_HESAP_OID", row[12].toString());
				outBag.put("RT_DETAY", 0, "ALACAKLI_HESAP_OID", row[8].toString());
				outBag.put("RT_DETAY", 0, "GONDEREN_ALT_HESAP", row[13].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}// end of method showRtOrderList

}// end of class decleration
