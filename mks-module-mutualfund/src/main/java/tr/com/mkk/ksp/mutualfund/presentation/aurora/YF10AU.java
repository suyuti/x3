package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsList;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class YF10AU extends AuroraScreenUI {

	/**
	 * Düzeltmeye gönderilmiş Yatırım Fonu giriş bilgilerini ekrana getiren metot.
	 * 
	 * @param inBag Mesaj numarası ve sıra numarası bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag İlgili mesaj numarası ve sıra numarasına ait yatırım fonu giriş bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.account.internal.SubAccountUtil#getSubAccountFromOid(SP) Alt Hesabı objid'sine göre alt hesap bilgilerini sistemden çeken metot(servis ismi :
	 *      GET_SUBACCOUNT_FROM_OID)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Ekrandan girilen kıymet bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Ekrandan girilen ek tanım bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF).
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF10_TRANS_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF10_TRANS_DETAIL)
 public static CSBag getTransferDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			// Query<?> query = session.createQuery("from MfundBsList as sc,Message
			// as m where sc.msgIdOid=m.objid and m.messageId=:msgid and
			// sc.msgSeqNo =:msgseq ");
			Query<?> query = session.createQuery(
					"select sc from MfundBsList as sc,Message as m where sc.msgIdOid=m.objid and m.messageId=:msgid and sc.msgSeqNo =:msgseq ");

			query.setParameter("msgid", inBag.get(MutualFundConstants.LBL_CORR_MSG_ID).toString());
			query.setParameter("msgseq", inBag.get(MutualFundConstants.LBL_CORR_SEQ_ID).toString());

			List it = query.list();

			if (it.size() > 0) {
				MfundBsList mfList = (MfundBsList) it.get(0);
				String invSubAccNo = MutualFundUtil.getSubAccountFromOid(mfList.getInvSubAccNoOid()).getAsString(MutualFundConstants.LBL_SUBACCCODE_LC);

				SP tmpAcc = new SP();
				tmpAcc.put(MutualFundConstants.LBL_USER_TYPE, MutualFundConstants.BLANK);
				tmpAcc.put(MutualFundConstants.LBL_MSG_TYPE, KSPConstants.YATIRIM_FONU);
				tmpAcc.put(MutualFundConstants.LBL_MSG_FUNCTION, MutualFundConstants.PURPOSE_UPDATE_MF);
				tmpAcc.put(MutualFundConstants.LBL_SEND_OR_RECEIVE, mfList.getBsFlag().equals(MutualFundConstants.S_FLAG) ? MutualFundConstants.S_FLAG : MutualFundConstants.R_FLAG);
				tmpAcc.put(MutualFundConstants.LBL_ACC_OID, mfList.getInvAccNoOid());
				MutualFundUtil.validateAccount(tmpAcc);

				String accNo = MutualFundUtil.getAccountByOid(mfList.getInvAccNoOid()).getAsString(MutualFundConstants.LBL_ACC_NO);
				outBag.put(MutualFundConstants.LBL_VALORDATE_LC, mfList.getValorDate());

				SP isinMicSP = MutualFundUtil.getSecurityByOid(mfList.getIsinMicOid());

				if (mfList.getIsinMicOid() != null) {
					outBag.put(MutualFundConstants.LBL_ISIN, isinMicSP.getAsString(MutualFundConstants.LBL_ISIN));
					outBag.put(MutualFundConstants.LBL_MIC, isinMicSP.getAsString(MutualFundConstants.LBL_MIC).toString());
				}
				else {
					ExceptionHandler.throwCSException(MutualFundConstants.ILGILI_EMRE_ILISKIN_ISINMIC_BULUNAMADI);
				}

				String secAddDef = mfList.getAddDefCodeOid();
				if (secAddDef != null) {
					outBag.put(MutualFundConstants.LBL_SECADDDEF_LC, MutualFundUtil.getSecAddDefByOid(secAddDef).get(MutualFundConstants.LBL_ADD_DEF_CODE).toString());
				}
				else {
					ExceptionHandler.throwCSException(MutualFundConstants.ILGILI_EMRE_ILISKIN_EKTANIM_BULUNAMADI);
				}
				outBag.put(MutualFundConstants.LBL_COND_FREE, mfList.getCtransFlag());
				outBag.put(MutualFundConstants.LBL_OTABLE, 0, MutualFundConstants.LBL_INV_ACCNO, accNo);
				outBag.put(MutualFundConstants.LBL_OTABLE, 0, MutualFundConstants.LBL_PUR_TRA, mfList.getBsFlag());
				outBag.put(MutualFundConstants.LBL_OTABLE, 0, MutualFundConstants.LBL_NUMBERTRANSFERED_LC, mfList.getAmount().toString());
				outBag.put(MutualFundConstants.LBL_OTABLE, 0, MutualFundConstants.LBL_INV_SUB_ACCNO, invSubAccNo);
				outBag.put(MutualFundConstants.LBL_IOBJID, mfList.getObjid());

			}
			else {
				ExceptionHandler.throwCSException(MutualFundConstants.ILGILI_EMRE_ILISKIN_MESAJ_BULUNAMADI);
			}
			session.flush();
			return outBag;
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return null;

	}

	/**
	 * MKK_YF10_GET_BALANCE Yatırımcının ISIN, MIC, EK TANIM a gore bakiyesini getirir. input : REGISTRY_NO, MIC, ISIN, ADD_DEF_CODE output: BALANCE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF10_GET_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF10_GET_BALANCE)
 public static CSBag getBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			createRemoteCallLog(inBag);
			SP spin = new SP();
			String regNo = inBag.get(MutualFundConstants.LBL_REGISTRY_NO).toString();
			String accOid = "";
			if (regNo.equals("")) {
				SP spAcc = new SP();
				spAcc.put(MutualFundConstants.LBL_MEMBER_ID, inBag.get(MutualFundConstants.LBL_MEMBER_ID).toString());
				spAcc.put(MutualFundConstants.LBL_ACC_NO, inBag.get(MutualFundConstants.LBL_ACC_NO).toString());
				spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				spAcc = ServiceExecuter.execute(spAcc);
				accOid = spAcc.existsKey(MutualFundConstants.LBL_ACC_OID) ? spAcc.getAsString(MutualFundConstants.LBL_ACC_OID) : "";
			}
			spin.put(MutualFundConstants.LBL_REGISTRY_NO, inBag.get(MutualFundConstants.LBL_REGISTRY_NO).toString());
			spin.put(MutualFundConstants.LBL_ACC_NO, inBag.get(MutualFundConstants.LBL_ACC_NO).toString());
			spin.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC).toString());
			spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN).toString());
			spin.put(MutualFundConstants.LBL_ADD_DEF_CODE, inBag.get(MutualFundConstants.LBL_ADD_DEF_CODE).toString());

			/*
			 * Yatirimci Bilgileri (Ad Soyad Unvan)
			 */
			SP spInv = new SP();
			spInv.put(MutualFundConstants.LBL_MEMBER_ID, inBag.get(MutualFundConstants.LBL_MEMBER_ID).toString());
			spInv.put(MutualFundConstants.LBL_ACC_NO, inBag.get(MutualFundConstants.LBL_ACC_NO).toString());
			spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			spInv = ServiceExecuter.execute(spInv);
			if (spInv != null && spInv.existsKey(MutualFundConstants.LBL_TITLE)) {
				String title = spInv.getAsString(MutualFundConstants.LBL_TITLE);
				outBag.put(MutualFundConstants.LBL_AIM_TITLE, title);
			}

			if (!regNo.equals("")) {
				spin.put(MutualFundConstants.LBL_MEMBER_ID, inBag.get(MutualFundConstants.LBL_MEMBER_ID).toString());
				spin.put(MutualFundConstants.LBL_SUBACCOUNT_OID, MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC));
				spin.setServiceName(MksServiceEnum.MKK_INST_BALANCE_BY_REG_NO_ISIN_MIC);
				SP retSP = ServiceExecuter.execute(spin);
				if (retSP != null && retSP.existsKey(MutualFundConstants.LBL_BALANCE))
					outBag.put(MutualFundConstants.LBL_BALANCE, retSP.getAsString(MutualFundConstants.LBL_BALANCE));
			}
			else {
				SP spIsinMic = new SP();
				spIsinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				spIsinMic.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN).toString());
				spIsinMic.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC).toString());
				spIsinMic = ServiceExecuter.execute(spIsinMic);

				SP spAddDef = new SP();
				spAddDef.put(MutualFundConstants.LBL_ADD_DEF_CODE, inBag.get(MutualFundConstants.LBL_ADD_DEF_CODE).toString());
				spAddDef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				spAddDef = ServiceExecuter.execute(spAddDef);

				spin.put(MutualFundConstants.LBL_ISINMIC_OID, spIsinMic.getAsString(MutualFundConstants.LBL_ISIN_MIC_OID));
				spin.put(MutualFundConstants.LBL_ADD_DEF_CODE_OID, spAddDef.getAsString(MutualFundConstants.LBL_ADD_DEF_OID));
				spin.put(MutualFundConstants.LBL_ACCOUNT_OID, accOid);
				spin.put(MutualFundConstants.LBL_SUBACCOUNT_OID, MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC));
				spin.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				spin.put("GET_ALL_BALANCES", "");

				SP retSP = ServiceExecuter.execute(spin);
				if (retSP != null && retSP.existsKey(MutualFundConstants.LBL_BALANCE, 0, MutualFundConstants.LBL_BALANCE))
					outBag.put(MutualFundConstants.LBL_BALANCE, retSP.getAsString(MutualFundConstants.LBL_BALANCE, 0, MutualFundConstants.LBL_BALANCE));
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * MKK_YF10_GET_BALANCE_BY_ACC Yatırımcının ISIN, MIC, EK TANIM a gore bakiyesini getirir. input : MEMBER_ID, ACC_NO, MIC, ISIN, ADD_DEF_CODE output: BALANCE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF10_GET_BALANCE_BY_ACC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF10_GET_BALANCE_BY_ACC)
 public static CSBag getBalanceByAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spInv = new SP();
			spInv.put(MutualFundConstants.LBL_MEMBER_ID, inBag.get(MutualFundConstants.LBL_MEMBER_ID).toString());
			spInv.put(MutualFundConstants.LBL_ACC_NO, inBag.get(MutualFundConstants.LBL_ACC_NO).toString());
			spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
			spInv = ServiceExecuter.execute(spInv);
			String regNo = "";
			if (spInv.existsKey(MutualFundConstants.LBL_LIST, 0, MutualFundConstants.LBL_REG_NO)) {
				regNo = spInv.getAsString(MutualFundConstants.LBL_LIST, 0, MutualFundConstants.LBL_REG_NO);
			}
			spInv.put(MutualFundConstants.LBL_MEMBER_ID, inBag.get(MutualFundConstants.LBL_MEMBER_ID).toString());
			spInv.put(MutualFundConstants.LBL_ACC_NO, inBag.get(MutualFundConstants.LBL_ACC_NO).toString());
			spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			spInv = ServiceExecuter.execute(spInv);
			if (spInv.existsKey(MutualFundConstants.LBL_TITLE)) {
				String title = spInv.getAsString(MutualFundConstants.LBL_TITLE);
				outBag.put(MutualFundConstants.LBL_AIM_TITLE, title);
			}

			SP spin = new SP();
			spin.put(MutualFundConstants.LBL_REGISTRY_NO, regNo);
			spin.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC).toString());
			spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN).toString());
			spin.put(MutualFundConstants.LBL_ADD_DEF_CODE, inBag.get(MutualFundConstants.LBL_ADD_DEF_CODE).toString());
			spin.put(MutualFundConstants.LBL_ACC_NO, inBag.get(MutualFundConstants.LBL_ACC_NO).toString());
			spin.put(MutualFundConstants.LBL_SUBACCOUNT_OID, MutualFundUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString(MutualFundConstants.LBL_SUBACCOID_LC));
			spin.setServiceName(MksServiceEnum.MKK_INST_BALANCE_BY_REG_NO_ISIN_MIC);
			SP retSP = ServiceExecuter.execute(spin);
			if (retSP != null && retSP.existsKey(MutualFundConstants.LBL_BALANCE))
				outBag.put(MutualFundConstants.LBL_BALANCE, retSP.getAsString(MutualFundConstants.LBL_BALANCE));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Yatırım Fonu giriş bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Yatırım Fonu giriş bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Sisteme kaydedilecek olan kaydın kaydedilme bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.mutualfund.YF10#processOrderNewMf(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_SAVE)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF10_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();

		try {

			SP spout = createMessage(inBag, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_NEW_MF);
			int typeCount = 0;
			typeCount = inBag.getSize(MutualFundConstants.LBL_ITABLE);
			int orderIndex = 1;
			if (typeCount == 0) {
				ExceptionHandler.throwCSException(MutualFundConstants.HERHANGI_BIR_KAYIT_GIRMEDINIZ);
			}
			for (int i = 0; i < typeCount; i++) {
				SP spin = new SP();
				spin.putAll(spout);
				try {
					spin.put(MutualFundConstants.LBL_VALORDATE_LC, inBag.get(MutualFundConstants.LBL_VALORDATE_LC).toString());
					// PRT-11601
					spin.put("MBR_PROC_DATE", inBag.get("MBR_PROC_DATE").toString());
					// PRT-11601
					spin.put(MutualFundConstants.LBL_COND_FREE, inBag.get(MutualFundConstants.LBL_COND_FREE).toString());
					spin.put(MutualFundConstants.LBL_EK_TANIM, inBag.get(MutualFundConstants.LBL_EK_TANIM).toString());
					spin.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC).toString());
					spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN).toString());
					spin.put(MutualFundConstants.LBL_ORDER_INDEX, orderIndex);
					spin.put(MutualFundConstants.LBL_ORDERNO_LC, String.valueOf(i + 1));
					spin.put(MutualFundConstants.LBL_INV_ACCNO, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_INV_ACCNO).toString());
					spin.put(MutualFundConstants.LBL_AD, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_AD).toString());
					spin.put(MutualFundConstants.LBL_SOYAD, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_SOYAD).toString());
					spin.put(MutualFundConstants.LBL_UNVAN, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_UNVAN).toString());
					spin.put(MutualFundConstants.LBL_INV_SUB_ACCNO, MutualFundConstants.SERB);
					spin.put(MutualFundConstants.LBL_PUR_TRA, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_PUR_TRA).toString());
					spin.put(MutualFundConstants.LBL_AMOUNT_LC, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_NUMBERTRANSFERED_LC).toString());
					spin.put(MutualFundConstants.LBL_SARTLI_LC, inBag.get(MutualFundConstants.LBL_COND_FREE).toString());

					spin.setServiceName(MksServiceEnum.YF_SAVE);
					ServiceExecuter.execute(spin);
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_MESSAGE_ID, spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_ORDER_NO, orderIndex);
				}
				catch (KSPException e) {
					ExceptionHandler.throwException(e);
				}
				orderIndex++;
			}
			StringBuilder msg = new StringBuilder();
			msg.append(" Mesajınız " + spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			int indxr = 0;
			String ercd = ErrorConstants._0000_errorCode;
			for (int j = 1; j < orderResult.getSize(MutualFundConstants.LBL_LIST); j++) {
				msg.append(j + ". emrin sonucu:  " + orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_MESSAGE_ID) + "   "
						+ orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ORDER_NO) + "   "
						+ ((!orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ERROR_CODE).toString().equals(ErrorConstants._0000_errorCode))
								? spout.getAsString(MutualFundConstants.LBL_ERROR_DETAILS) : "Mesajınız sisteme iletilmiştir.")
						+ "\n");
				if (!orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ERROR_CODE).toString().equals(ErrorConstants._0000_errorCode)) {
					indxr++;
				}
			}
			if (indxr > 0) {
				msg.append("\n Girmiş olduğunuz bilgilerden hatalı olanlar tabloya tekrar yansıtılmıştır. \n ");
				ercd = MutualFundConstants.ERR_9999;
			}
			outBag.put(MutualFundConstants.LBL_ERROR_CODE, ercd);
			createScreenMessage(outBag, msg.toString());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Yatırım Fonu giriş bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Güncellenecek olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Güncellenme durumu bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.mutualfund.YF10#processOrderUpdateMf(SP) Güncellenmeye gönderilmiş olan Yatırım Fonu giriş bilgilerini güncelleyen metot(servis ismi : YF_UPDATE)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF10_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		try {

			SP spout = createMessage(inBag, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_NEW_MF);
			int typeCount = inBag.getSize(MutualFundConstants.LBL_ITABLE);
			int orderIndex = 1;
			int k = 0;
			for (int i = 0; i < typeCount; i++) {
				SP spin = new SP();
				spin.putAll(spout);
				try {
					spin.put(MutualFundConstants.LBL_VALUEDATE_LC, inBag.get(MutualFundConstants.LBL_VALORDATE_LC).toString());
					// PRT-11601
					spin.put("MBR_PROC_DATE", inBag.get("MBR_PROC_DATE").toString());
					// PRT-11601
					spin.put(MutualFundConstants.LBL_ISDVP_LC, inBag.get(MutualFundConstants.LBL_COND_FREE).toString());
					spin.put(MutualFundConstants.LBL_SECADDDEFCODE_LC, inBag.get(MutualFundConstants.LBL_EK_TANIM).toString());
					spin.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC).toString());
					spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN).toString());
					spin.put(MutualFundConstants.LBL_CORR_MSG_ID, inBag.get(MutualFundConstants.LBL_CORR_MSG_ID).toString());
					spin.put(MutualFundConstants.LBL_CORR_SEQ_NO, inBag.get(MutualFundConstants.LBL_CORR_SEQ_NO).toString());
					spin.put(MutualFundConstants.LBL_OBJID, inBag.get(MutualFundConstants.LBL_OBJID).toString());
					spin.put(MutualFundConstants.LBL_ORDER_INDEX, orderIndex);
					spin.put(MutualFundConstants.LBL_ORDERNO_LC, String.valueOf(i + 1));
					spin.put(MutualFundConstants.LBL_INVSACCNO_LC, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_INV_ACCNO).toString());
					spin.put(MutualFundConstants.LBL_AD, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_AD).toString());
					spin.put(MutualFundConstants.LBL_SOYAD, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_SOYAD).toString());
					spin.put(MutualFundConstants.LBL_UNVAN, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_UNVAN).toString());
					spin.put(MutualFundConstants.LBL_INVSSUBACCNO_LC, MutualFundConstants.SERB);
					spin.put(MutualFundConstants.LBL_BUYORSELL_LC, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_PUR_TRA).toString());
					spin.put(MutualFundConstants.LBL_AMOUNT_LC, inBag.get(MutualFundConstants.LBL_ITABLE, i, MutualFundConstants.LBL_NUMBERTRANSFERED_LC).toString());
					spin.setServiceName(MksServiceEnum.YF_UPDATE);
					ServiceExecuter.execute(spin);
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_MESSAGE_ID, spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_ORDER_NO, orderIndex);
				}
				catch (KSPException e) {
					outBag.put(MutualFundConstants.LBL_OTABLE, k, MutualFundConstants.LBL_INV_ACCNO, spin.get(MutualFundConstants.LBL_INVSACCNO_LC).toString());
					outBag.put(MutualFundConstants.LBL_OTABLE, k, MutualFundConstants.LBL_AD, spin.get(MutualFundConstants.LBL_AD).toString());
					outBag.put(MutualFundConstants.LBL_OTABLE, k, MutualFundConstants.LBL_SOYAD, spin.get(MutualFundConstants.LBL_SOYAD).toString());
					outBag.put(MutualFundConstants.LBL_OTABLE, k, MutualFundConstants.LBL_UNVAN, spin.get(MutualFundConstants.LBL_UNVAN).toString());
					outBag.put(MutualFundConstants.LBL_OTABLE, k, MutualFundConstants.LBL_PUR_TRA, spin.get(MutualFundConstants.LBL_BUYORSELL_LC).toString());
					outBag.put(MutualFundConstants.LBL_OTABLE, k, MutualFundConstants.LBL_NUMBERTRANSFERED_LC, spin.get(MutualFundConstants.LBL_AMOUNT_LC).toString());
					outBag.put(MutualFundConstants.LBL_OTABLE, k, MutualFundConstants.LBL_INV_SUB_ACCNO, spin.get(MutualFundConstants.LBL_INVSSUBACCNO_LC).toString());
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_ERROR_CODE, e.getCode());
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_MESSAGE_ID, spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID));
					orderResult.put(MutualFundConstants.LBL_LIST, orderIndex, MutualFundConstants.LBL_ORDER_NO, orderIndex);
					spout.putAll(spin);
					spout.put(MutualFundConstants.LBL_ORDER_INDEX, orderIndex);
					spout.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					spout.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
					spout.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
					k++;

					ServiceExecuter.execute(spout);
				}
				orderIndex++;
			}
			StringBuilder msg = new StringBuilder();
			msg.append(" Mesajınız " + spout.getAsString(MutualFundConstants.LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			int indxr = 0;
			String ercd = ErrorConstants._0000_errorCode;
			for (int j = 1; j < orderResult.getSize(MutualFundConstants.LBL_LIST); j++) {
				msg.append(j + ". emrin sonucu:  " + orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_MESSAGE_ID) + "   "
						+ orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ORDER_NO) + "   "
						+ orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ERROR_CODE) + "\n");
				if (!orderResult.getAsString(MutualFundConstants.LBL_LIST, j, MutualFundConstants.LBL_ERROR_CODE).toString().equals(ErrorConstants._0000_errorCode)) {
					indxr++;
				}
			}
			if (indxr > 0) {
				msg.append("\n Girmiş olduğunuz bilgilerden hatalı olanlar tabloya tekrar yansıtılmıştır. \n ");
				ercd = MutualFundConstants.ERR_9999;
			}
			outBag.put(MutualFundConstants.LBL_ERROR_CODE, ercd);
			createScreenMessage(outBag, msg.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan yatırım fonu giriş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Yatırım Fonu Giriş bilgilerini karşılayan metottan gelen ve yatırım fonu giriş bilgileri için gerekli bilgileri içeren {@link tr.com.mkk.ksp.common.base.SP
	 *            SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_NEW_MF(SP spin) throws KSPException {
		if (spin.get(MutualFundConstants.LBL_VALORDATE_LC) == null
				|| spin.get(MutualFundConstants.LBL_VALORDATE_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.VALOR_TARIHI_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_COND_FREE) == null
				|| spin.get(MutualFundConstants.LBL_COND_FREE).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.SARTLI_SERBEST_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_PUR_TRA) == null
				|| spin.get(MutualFundConstants.LBL_PUR_TRA).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.ALIS_SATIS_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_INV_ACCNO) == null
				|| spin.get(MutualFundConstants.LBL_INV_ACCNO).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.GONDEREN_HESAP_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_EK_TANIM) == null
				|| spin.get(MutualFundConstants.LBL_EK_TANIM).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.EKTANIM_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_MIC) == null
				|| spin.get(MutualFundConstants.LBL_MIC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.MIC_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_ISIN) == null
				|| spin.get(MutualFundConstants.LBL_ISIN).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.ISIN_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_AMOUNT_LC) == null
				|| spin.get(MutualFundConstants.LBL_AMOUNT_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.ADET_DOLU_OLMALI);
		}
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilmiş olan veriyi güncelleyecek olan yatırım fonu giriş bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Yatırım Fonu Giriş güncelleme bilgilerini karşılayan metottan gelen ve yatırım fonu giriş güncelleme bilgileri için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_UPDATE_MF(SP spin) throws KSPException {
		if (spin.get(MutualFundConstants.LBL_VALUEDATE_LC) == null
				|| spin.get(MutualFundConstants.LBL_VALUEDATE_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.VALOR_TARIHI_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_ISDVP_LC) == null
				|| spin.get(MutualFundConstants.LBL_ISDVP_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.SARTLI_SERBEST_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_BUYORSELL_LC) == null
				|| spin.get(MutualFundConstants.LBL_BUYORSELL_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.ALIS_SATIS_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_INVSACCNO_LC) == null
				|| spin.get(MutualFundConstants.LBL_INVSACCNO_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.GONDEREN_HESAP_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_CORR_MSG_ID) == null
				|| spin.get(MutualFundConstants.LBL_CORR_MSG_ID).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.GUNCELLEME_MESAJ_ID_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_CORR_SEQ_NO) == null
				|| spin.get(MutualFundConstants.LBL_CORR_SEQ_NO).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.GUNCELLEME_SIRA_NO_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_SECADDDEFCODE_LC) == null
				|| spin.get(MutualFundConstants.LBL_SECADDDEFCODE_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.EKTANIM_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_MIC) == null
				|| spin.get(MutualFundConstants.LBL_MIC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.MIC_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_ISIN) == null
				|| spin.get(MutualFundConstants.LBL_ISIN).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.ISIN_DOLU_OLMALI);
		}
		if (spin.get(MutualFundConstants.LBL_AMOUNT_LC) == null
				|| spin.get(MutualFundConstants.LBL_AMOUNT_LC).toString().trim().equals(MutualFundConstants.BLANK)) {
			throw new KSPException(MutualFundConstants.ADET_DOLU_OLMALI);
		}
	}
}
