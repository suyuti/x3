package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.ErrorConstants.TM488_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants._0000_errorCode;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BILINMEYEN_PAYLAR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.BP_NEW_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MICS_XIST;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NAKIT_PIYASASI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.NDAY_AFTER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ONE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SENDER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ZERO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUTTON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DBT_CONSTR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_TSP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RHNA_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RHNA_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHARE_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RECORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.DATE_OF_CONVERSION;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.PURPOSE_BP32_SEC_TRANSF_REQUEST_APPROVE;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.PURPOSE_BP32_SEC_TRANSF_REQUEST_CANCEL;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP32AU extends AuroraScreenUI {

	/*
	 * ADD_DEF_CODE_TRANS tablosundan durum kodu IG olan kayıtları ekrana taşır.
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP32_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP32_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();

			String isinMicOid = "";
			String sqlStr = "select adt from AddDefCodeTrans adt where adt.opStat =:opStat " +
					"and adt.recordStatus=:recordStatus " +
					"and adt.mbrIdOid=:mbrIdOid";

			if (!(inBag.get(PARAM_KEY_ACC_NO).toString().equals("") || inBag.get(PARAM_KEY_ACC_NO) == null))
				sqlStr = sqlStr + " and adt.invAccIdOid =:accIdOid";

			if (!(inBag.get(PARAM_KEY_ISIN).toString().equals("") || inBag.get(PARAM_KEY_ISIN) == null
					|| inBag.get(PARAM_KEY_MIC).toString().equals("") || inBag.get(PARAM_KEY_MIC) == null)) {
				sqlStr = sqlStr + " and adt.isinMicOid =:isinMicOid";
				SP tempSP = new SP();
				tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSP.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
				tempSP.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC).toString());
				SP spIsinMic = ServiceExecuter.execute(tempSP);
				if (null != spIsinMic && !spIsinMic.isEmpty())
					isinMicOid = spIsinMic.getAsString(PARAM_KEY_ISIN_MIC_OID);
			}

			Query<AddDefCodeTrans> query = session.createQuery(sqlStr);
			if (!(inBag.get(PARAM_KEY_ACC_NO).toString().equals("") || inBag.get(PARAM_KEY_ACC_NO) == null))
				query.setParameter(QUERY_PARAM_ACC_ID_OID, UnknownShareUtil.getAccountById(mbrId, inBag.get(PARAM_KEY_ACC_NO).toString()).getAsString(PARAM_KEY_ACC_OID));

			if (!"".equals(isinMicOid))
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);

			query.setParameter(QUERY_PARAM_OP_STAT, BP_NEW_REQUEST);
			query.setParameter(QUERY_PARAM_RECORD_STATUS, STATUS_ACTIVE);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, UnknownShareUtil.getMemberById(mbrId, SENDER).getAsString(PARAM_KEY_MBR_OID));

			List<AddDefCodeTrans> addDefList = query.list();
			SP regSP = new SP();
			
			
			for (int i = 0; i < addDefList.size(); i++) {
				AddDefCodeTrans addDefTrans = addDefList.get(i);
				String accIdOid = ((addDefTrans.getInvAccIdOid() != null) ? addDefTrans.getInvAccIdOid() : "");
				String subAccIdOid = ((addDefTrans.getInvSubAccIdOid() != null) ? addDefTrans.getInvSubAccIdOid() : "");
				
				if (!accIdOid.equals("") && addDefTrans.getMbrIdOid() != null && !addDefTrans.getMbrIdOid().equals("")) 
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ACC_NO, UnknownShareUtil.getAccountByOid(accIdOid).getAsString(PARAM_KEY_ACC_NO));

				
				if (!subAccIdOid.equals("")) 
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_SUB_ACC_NO, UnknownShareUtil.getSubAccountFromOid(subAccIdOid).getAsString(QUERY_PARAM_SUB_ACC_CODE));

				
				if (addDefTrans.getIsinMicOid() != null) 
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ISIN, UnknownShareUtil.getSecurityByOid(addDefTrans.getIsinMicOid()).getAsString(PARAM_KEY_ISIN));
				
				String secAddDef = ((addDefTrans.getOldAddDefOid() != null) ? addDefTrans.getOldAddDefOid() : "");
				String addDefCode = "";
				
				if (!secAddDef.equals("")) 
					addDefCode = UnknownShareUtil.getSecAddDefByOid(secAddDef).get(PARAM_KEY_ADD_DEF_CODE).toString();
				

				String mic = UnknownShareUtil.getSecurityByOid(addDefTrans.getIsinMicOid()).getAsString(PARAM_KEY_MIC);
				
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_REF_NO, addDefTrans.getRefNo().toString());
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MBR_ID, mbrId);

				String regOid = ((addDefTrans.getRegNoIdOid() != null) ? addDefTrans.getRegNoIdOid() : "");
				String rhnaInvOid = ((addDefTrans.getRhnaInvOid() != null) ? addDefTrans.getRhnaInvOid() : "");
				
				if (!regOid.equals("")) {
					String nameTitle = "";
					regSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					regSP.put(PARAM_KEY_OID, regOid);
					regSP.put(PARAM_KEY_INV_STAT, "");
					regSP = ServiceExecuter.execute(regSP);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_REG_NO, regSP.getAsString(PARAM_KEY_REG_NO));
					if (null != regSP.getAsString(PARAM_KEY_FIRST_NAME) && null != regSP.getAsString(PARAM_KEY_LAST_NAME))
						nameTitle = regSP.getAsString(PARAM_KEY_FIRST_NAME) + " " + regSP.getAsString(PARAM_KEY_LAST_NAME);
					if (null != regSP.getAsString(PARAM_KEY_TITLE))
						nameTitle = regSP.getAsString(PARAM_KEY_TITLE);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_NAME_TITLE, nameTitle);
				}
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MIC, mic);
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ADD_DEF, addDefCode);
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_AMOUNT, ((addDefTrans.getAmount() != null) ? addDefTrans.getAmount().toString() : ""));
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_PL_LIST_OID, addDefTrans.getPlListOid());
				// -------------------------------------------------------------------------------------------------------
				// Toptan Satışlar Pazarı işlemi Satış Kısıtı(DEBIT_CONSTR)
				// alanından elde edilir. Bu alan Y veya N ise
				// toptan satışlar pazarı işlemidir. Alan boşsa toptan satışlar
				// pazarı işlemi değildir.
				// -------------------------------------------------------------------------------------------------------
				String isTSP = StringUtils.isEmpty(addDefTrans.getDebitConstraint()) ? ZERO : ONE;
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_IS_TSP, isTSP);
				String dbtConstr = StringUtils.isEmpty(addDefTrans.getDebitConstraint()) ? null : addDefTrans.getDebitConstraint();
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_DBT_CONSTR, dbtConstr);
				
				if (!"".equals(rhnaInvOid)) {
					String nameTitle = "";
					regSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					regSP.put(PARAM_KEY_OID, rhnaInvOid);
					regSP.put(PARAM_KEY_INV_STAT, "");
					regSP = ServiceExecuter.execute(regSP);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_RHNA_REG_NO, regSP.existsKey(PARAM_KEY_REG_NO) ? regSP.getAsString(PARAM_KEY_REG_NO) : "");
					if (null != regSP.getAsString(PARAM_KEY_FIRST_NAME) && null != regSP.getAsString(PARAM_KEY_LAST_NAME))
						nameTitle = regSP.getAsString(PARAM_KEY_FIRST_NAME) + " " + regSP.getAsString(PARAM_KEY_LAST_NAME);
					if (null != regSP.getAsString(PARAM_KEY_TITLE))
						nameTitle = regSP.getAsString(PARAM_KEY_TITLE);
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_RHNA_NAME_TITLE, nameTitle);
				}
			}
			
			return outBag;
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		return outBag;
	}

	/**
	 * Dönüşüm bilgileri onay/iptal emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden onay/iptal işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/iptal durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP32_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP32_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		
		boolean selected = false;
		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();
		String button = inBag.get(PARAM_KEY_BUTTON).toString();
		int nDay = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(DATE_OF_CONVERSION).getKeyValue());
		int tblSize = inBag.getSize(PARAM_KEY_ITABLE);
		int orderIndex = 1;

		try {

			for (int i = 0; i < tblSize; i++) {
				if (inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SELECT).toString().equals(ONE)) {
					selected = true;
					break;
				}
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			spin.putAll(createMessage(inBag, BILINMEYEN_PAYLAR, button.equals(PARAM_KEY_APPROVE) ? PURPOSE_BP32_SEC_TRANSF_REQUEST_APPROVE
					: PURPOSE_BP32_SEC_TRANSF_REQUEST_CANCEL, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			for (int i = 0; i < tblSize; i++) {
				if (inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SELECT).toString().equals(ONE)) {
					spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
					spin.put(PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MBR_ID).toString());
					spin.put(PARAM_KEY_ACC_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ACC_NO).toString());
					spin.put(PARAM_KEY_REG_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REG_NO).toString());
					spin.put(PARAM_KEY_SUB_ACC_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SUB_ACC_NO).toString());
					spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MIC).toString());
					spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ISIN).toString());
					spin.put(PARAM_KEY_ADD_DEF, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ADD_DEF).toString());
					spin.put(PARAM_KEY_AMOUNT, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_AMOUNT).toString());
					spin.put(PARAM_KEY_PL_LIST_OID, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_PL_LIST_OID).toString());
					orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, _0000_errorCode);

					String mic = MICS_XIST;
					if (inBag.existsBagKey(inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MIC).toString()) && !inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MIC).toString().equals(""))
						mic = inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MIC).toString();

					String today = new MKKDateTime(true).toDateString();
					String exchangeDateNDayAfter = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(today, mic, NAKIT_PIYASASI, NDAY_AFTER, nDay);

					if (StringUtils.isEmpty(exchangeDateNDayAfter)) {
						throw new KSPException(TM488_errorCode, "Dönüşüm Tarihi takas takviminde tanımlı olmalıdır.");
					}
					spin.put(PARAM_KEY_TRANS_DATE, exchangeDateNDayAfter);

					try {
						spin.put(PARAM_KEY_ORDER_INDEX, orderIndex);
						if (button.equals(PARAM_KEY_APPROVE))
							spin.setServiceName(MksServiceEnum.BP32_SEC_TRANSF_APPROVE);
						if (button.equals(PARAM_KEY_CANCEL))
							spin.setServiceName(MksServiceEnum.BP32_SEC_TRANSF_CANCEL);
						ServiceExecuter.executeInNewTx(spin);
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, _0000_errorCode);
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, "Emir sisteme başarı ile kaydedilmiştir.");
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_MESSAGE_ID, "");
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ORDER_NO, "");

					}
					catch (KSPException e) {
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, e.getCode());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, e.getMessage());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_MESSAGE_ID, "");
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ORDER_NO, "");

						makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
					}
					orderIndex++;
				}
			}
			StringBuilder msg = new StringBuilder(
					" Mesajınız " + spin.getAsString(PARAM_KEY_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n"
							+ "Talebinizin yerine getirilebilmesi için ilgili bakiyenin dönüşüm tarihinde aynı hesap ve alt hesapta bulunması gerekmektedir."
							+ "\n");
			for (int j = 1; j < orderResult.getSize(PARAM_KEY_LIST); j++) {
				msg.append(j + ". emrin sonucu:  " + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_MESSAGE_ID) + "   "
						+ orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ORDER_NO) + "   " + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ERROR_CODE) + "   "
						+ orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ERROR_DESC) + "\n");
			}

			createSuccessScreenMessage(outBag, spin.getAsString(PARAM_KEY_MESSAGE_ID), msg.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static void validate(CSBag inBag) throws CSException {
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_MBR_ID).toString()))
			ExceptionHandler.throwCSException("Validation Error in BP30AU: İhraçcı üye kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_RCV_MBR_ID).toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Alıcı üye Kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_ISIN).toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: ISIN bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_MIC).toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: MIC bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_ADD_DEF).toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Ek tanım bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_INV_ACC_NO).toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Yatırımcı hesap numarası bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get(PARAM_KEY_SHARE_AMOUNT).toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Pay Adeti bilgisi dolu olmalıdır.");
	}
}
