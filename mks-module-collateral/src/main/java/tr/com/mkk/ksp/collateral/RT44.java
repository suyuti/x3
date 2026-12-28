package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY_IPTAL;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlSalesEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * RT Gerçekleşen Satış İptalleri İşlevini Gerçekleştirmek İçin Yazılmış Bir
 * Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT44 implements ErrorConstants {

	/**
	 * MKK_RT_SOLD_CANCEL_PL_ENTRY
	 * 
	 * Gerçekleşmiş Bir Satışın İptal Edilmesi İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ENTRY)
	public SP processOrderSoldCancelPlEntry(SP inSp) throws KSPException {
		SP tempSp = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String plSalesEntryOid = inSp.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID);
			String sender = inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER);
			String senderMember = inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER);

			String refMessageOid = "";

			tempSp = new SP();
			tempSp.put(KSPParameterConstants.PARAM_KEY_USER_CODE, sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			String userType = ServiceExecuter.execute(tempSp).getAsString(KSPParameterConstants.PARAM_KEY_USER_TYPE);

			// Gönderen Kullanıcının İşlem Yapma Yetkisi Olmalıdır
			tempSp = CollateralUtil.askForPrivilage(sender, senderMember, CollateralConstants.RT44_PURPOSE_SOLD_CANCEL);
			
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			// Mesaj REferansını Bulalım
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_ID, relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get(KSPParameterConstants.PARAM_KEY_MESSAGE_OID).toString();
			else
				throw new KSPException(MF31_errorCode, "Sistem Hatası.Gerçekleşmiş Satışı İptal Edilmek İstenen Referans Numarası Bulunamadı!.");

			List<PlSalesEntry> plSalesEntryList = null;
			if (StringUtils.isNotBlank(plSalesEntryOid)) {
				plSalesEntryList = new ArrayList<>();
				plSalesEntryList.add(session.get(PlSalesEntry.class, plSalesEntryOid));
			}
			else
				plSalesEntryList = CollateralUtil.findPlSalesEntryByMsgId(refMessageOid);

			// Total Amount in Related Mesaj
			BigDecimal cumAmount = BigDecimal.ZERO;
			for (PlSalesEntry tempPlSalesEntry : plSalesEntryList)
				cumAmount = cumAmount.add(tempPlSalesEntry.getAmount());

			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ENTRY_INNER_PROCESS);
			executeSP.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
			executeSP.put(KSPParameterConstants.PARAM_KEY_AMOUNT, cumAmount);
			for (PlSalesEntry plSalesEntry : plSalesEntryList) {
				executeSP.put(KSPParameterConstants.PARAM_KEY_OBJID, plSalesEntry.getObjid());
				ServiceExecuter.execute(executeSP);
			} // end of while

			tempSp = new SP();
			tempSp.put(KSPParameterConstants.PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, inSp.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_INDEX));
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(KSPParameterConstants.PARAM_KEY_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(KSPParameterConstants.PARAM_KEY_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE));
			CollateralUtil.makeCollateralNotificationInTx(tempSp);
			
			tempSp = CollateralUtil.askForPrivilage(sender, senderMember, CollateralConstants.RT46_PURPOSE_ACCEPT);

			if (!tempSp.isEmpty()) {
				tempSp.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ACCEPT);
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, sender);
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID));
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, inSp.get(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID).toString());
				tempSp.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, inSp.get(KSPParameterConstants.PARAM_KEY_ORDER_INDEX).toString());
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, relatedMsgId);
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
				tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE));
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE));
				if (StringUtils.isNotBlank(plSalesEntryOid))
					tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID, plSalesEntryOid);

				ServiceExecuter.execute(tempSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return tempSp;
	}// end of orderProcess
	
	/**
	 * MKK_RT_SELL_PL_CANCEL_INNER_PROCESS
	 * 
	 * Gerçekleşmiş Bir Satışın İptal Edilmesi İçin Yazılmış İç Çalışma Servisidir.
	 * 
	 * @param spin
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ENTRY_INNER_PROCESS)
	public SP soldCancelPlEntryInnerProcess(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			PlSalesEntry plSalesEntry = session.get(PlSalesEntry.class, spin.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));

			BigDecimal cumAmount = spin.get(KSPParameterConstants.PARAM_KEY_AMOUNT).toBigDecimal();
			String userType = spin.getAsString(KSPParameterConstants.PARAM_KEY_USER_TYPE);
			
			CollateralUtil.lockObjectWithNoWait(plSalesEntry);

			// Emir Sıra Numarasının Durumu Giriş Olmalıdır.
			if (!plSalesEntry.getOpStat().equals(ONAY))
				throw new KSPException(M034_errorCode, "Gönderilen Emirin Durumu Onay Olmalıdır");

			// Saklamacı Üye Kontrol İşlemleri
			CollateralUtil.validateMemberByOid(userType, CollateralConstants.RT44_PURPOSE_SOLD_CANCEL, KSPConstants.SENDER, plSalesEntry.getMember());

			// Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır
			String valorDate = plSalesEntry.getValorDate();
			if (!MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(valorDate), new MKKDateTime(true)))
				throw new KSPException(T028_errorCode, "Valör Tarihi Güncel Tarihten Büyük veya Eşit Olmalıdır");

			if (CollateralUtil.isLastPlSalesRecord(plSalesEntry, 0))
				throw new KSPException(TM112_errorCode, "");

			String portfoyAccountOid = plSalesEntry.getAccountByRcvAccIdOid();
			String portfoySubAccountOid = plSalesEntry.getRcvSubaccNoOid();
			String isinsMicOid = plSalesEntry.getIsinMicOid();
			String additionalDefOid = plSalesEntry.getAddDefCodeOid();
			String custMemberOid = plSalesEntry.getMember();

			// Isin, Mic Validation
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT42_PURPOSE_APPROVE);
			tempSp = ServiceExecuter.execute(tempSp);

			// Ek Tanm Kontrolu
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_OID, additionalDefOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT42_PURPOSE_APPROVE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_RECEIVER, KSPConstants.RECEIVER);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MBR_OID, custMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);

			// Kıymet sınıfı DİBS ise, Rehin Teminat girilecek adet
			// küsuratlı olamaz
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
			tempSp = ServiceExecuter.execute(tempSp);

			String secClasses = CacheUtil.getGeneralParamByKeyCode("KT131_SEC_CLASS_CODE", "").getKeyValue();
			String[] secClassCodes = secClasses.trim().split(",");

			for (int s = 0; s < secClassCodes.length; s++) {
				if (StringUtils.equals(tempSp.getAsString(KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE), secClassCodes[s]) && CollateralUtil.isAmountHasKurush(cumAmount.toString()))
					throw new KSPException(KT131_errorCode, "Rehin Teminat girilecek adet küsuratlı olamaz");
			}

			// Balance Control
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ACCOUNT_OID, portfoyAccountOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID, portfoySubAccountOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID, additionalDefOid);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.get(KSPParameterConstants.PARAM_KEY_BALANCE_COUNT).toInteger() != 0) {
				if (new BigDecimal(tempSp.get(KSPParameterConstants.PARAM_KEY_BALANCE).toString()).compareTo(cumAmount) < 0)
					throw new KSPException(B055_errorCode, "R/T Hesabında Satılan Adetten Büyük Eşit Miktarda Bakiye Olmalıdır");
			}
			else
				throw new KSPException(B055_errorCode, "R/T Hesabında Satılan Adetten Büyük Eşit Miktarda Bakiye Olmalıdır");

			
			CollateralUtil.validateAccount(userType, CollateralConstants.RT44_PURPOSE_SOLD_CANCEL, KSPConstants.RECEIVER, plSalesEntry.getAccountBySdrAccIdOid());			

			plSalesEntry.setOpStat(ONAY_IPTAL);

			session.update(plSalesEntry);
			session.flush();			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
}// end of class