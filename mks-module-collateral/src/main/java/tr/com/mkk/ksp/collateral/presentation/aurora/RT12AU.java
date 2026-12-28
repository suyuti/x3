package tr.com.mkk.ksp.collateral.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_INSUFFICIENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSJ_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_RCV_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_RCV_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_SDR_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_SDR_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_BY_SDR_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT3;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VALOR_DATE;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.paging.HibernatePage;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * RT Verme Talep Onay/İptal İşlemleri İçin Aurora Alt Yapısı İle İlgili İşlemler İçin Yazılmış Bir Servistir.
 * 
 * @author gerdogdu
 */
public class RT12AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * Ekran Üzerinden Kaydet Tuşunu Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT12_APPROVE)
 public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();

		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
				        && !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT12_PURPOSE_APPROVE);

			String sndUserOid = spOut.getAsString("SENDER_USER_OID");

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_APPROVE);
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.get(PARAM_KEY_MESSAGE_ID).toString());
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT12_PURPOSE_APPROVE);

			StringBuilder errorMessageBuilder = new StringBuilder();

			String senderUser   = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String senderMember = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());

					String serviceResult = processAprove(orderRelParam, sndUserOid, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EK_TANIM).toString(), inBag, i, senderUser, senderMember);
					if (StringUtils.isNotEmpty(serviceResult)) {
						errorMessageBuilder.append(serviceResult);
					}

				}
			} // end of for

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Onay İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of save

	/**
	 * Ekran Üzerinden Cancel Tuşunu Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT12_CANCEL)
 public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();

		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
						&& !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT12_PURPOSE_CANCEL);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_CANCEL);
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.get(PARAM_KEY_MESSAGE_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT12_PURPOSE_CANCEL);

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString()
						.equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString());
					
					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam,
					        orderRelParam.getAsString(PARAM_KEY_MKK_RT_PURPOSE),
					        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
					        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(),
					        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString(), "", i);

					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}

			} // end of for

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile İptal İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekran Üzerinden Güncelle Tuşunu Karşılayan Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT12_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();

		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
				        && !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT12_PURPOSE_CORRECTION);

			String sndUserOid = spOut.getAsString("SENDER_USER_OID");

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FIRST_CORRECTION);
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.get(PARAM_KEY_MESSAGE_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT12_PURPOSE_CORRECTION);

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString());

					CollateralUtil.checkUserAndAddDefCodeIsKF(sndUserOid, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EK_TANIM).toString());

					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam,
					        orderRelParam.getAsString(PARAM_KEY_MKK_RT_PURPOSE),
					        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
					        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(),
					        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString(),
							  "", 
							  i);

					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			} // end of for

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Düzeltme İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of cancel

	/**
	 * Ekrandan onay verilmeden önce, yatırımcı hesapta yeterli bakiye olup olmadığını kontrol eden metod.
	 * 
	 * @author aguner
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("deprecation")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT12_BALANCE_CHECK, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT12_BALANCE_CHECK)
 public static CSBag balanceCheck(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP tempSp = new SP();
		String isInSufficient = "N";

		Session session = null;
		Iterator<?> iterator = null;

		try {

			session = HibernateUtil.getSession();
			Query<?> query = null;
			query = session.createQuery("select pl from PlEntry pl where pl.objid =:plEntryOid");

			for (int i = 0; i < inBag.getSize(PARAM_KEY_BALANCE_TABLE); i++) {
				if (inBag.get(PARAM_KEY_BALANCE_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {

					String plEntryOid = inBag.get(PARAM_KEY_BALANCE_TABLE, i, PARAM_KEY_MKK_RT_OID).toString();
					String amount = inBag.get(PARAM_KEY_BALANCE_TABLE, i, PARAM_KEY_MKK_RT_AMOUNT).toString();

					query.setParameter("plEntryOid", plEntryOid);

					iterator = query.iterate();

					PlEntry plEntry = (PlEntry) iterator.next();

					String fromAccOid = plEntry.getAccountBySdrAccIdOid();
					String fromSubAccOid = plEntry.getSdrSubaccNoOid();
					String isinMicOid = plEntry.getIsinsMicOid();
					String addDefCodeOid = plEntry.getSecAdditionalDefOid();

					tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
					tempSp.put(PARAM_KEY_ACCOUNT_OID, fromAccOid);
					tempSp.put(PARAM_KEY_SUBACCOUNT_OID, fromSubAccOid);
					tempSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
					tempSp.put(PARAM_KEY_ADD_DEF_CODE_OID, addDefCodeOid);

					tempSp = ServiceExecuter.execute(tempSp);

					boolean result = false;
					if (tempSp.get(PARAM_KEY_BALANCE_COUNT).toInteger() != 0) {
						if (isInSufficient(amount, tempSp.get(PARAM_KEY_BALANCE).toBigDecimal())) {
							isInSufficient = "Y";
							result = true;
						}
					}
					else {
						isInSufficient = "Y";
						result = true;
					}

					if (result) {
						break;
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);

		}

		outBag.put(PARAM_KEY_IS_INSUFFICIENT, isInSufficient);
		return outBag;
	}

	private static boolean isInSufficient(String amount, BigDecimal balance) {
		boolean result = false;
		if (new BigDecimal(amount).compareTo(balance) > 0) {
			result = true;
		}
		return result;
	}

	/**
	 * Onaylanacak veya İptal Edilecek Olan Emir Listesindeki Kayıtları Ekrana Getirir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT12_SHOW_RT_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT12_SHOW_RT_ORDER_LIST)
 public static CSBag showRtOrderList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
			int pageNumber = inBag.get(PARAM_KEY_PAGE_NUMBER).toInteger();
			int pageCount = inBag.get(PARAM_KEY_PAGE_COUNT).toInteger();
			int pageSize = KSPConstants.pageSize;
			String mbrOid = "";
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(PARAM_KEY_MEMBER_ID, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				mbrOid = tempSp.getAsString(PARAM_KEY_MBR_OID);
			else
				ExceptionHandler.throwCSException("İşlem Yapmak İsteyten Üye Sistemde Tanımlı Değil!.");

			String rtSdrMbr = inBag.get(PARAM_KEY_RT_SDR_MBR).toString();
			String rtSdrAcc = inBag.get(PARAM_KEY_RT_SDR_ACC).toString();
			String rtRcvMbr = inBag.get(PARAM_KEY_RT_RCV_MBR).toString();
			String rtRcvAcc = inBag.get(PARAM_KEY_RT_RCV_ACC).toString();
			String rtIsin = inBag.get(PARAM_KEY_RT_ISIN).toString();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pl from PlEntry pl ");
			queryBuilder.append(" where (  pl.opStat =:opStat1 ");
			queryBuilder.append("       or pl.opStat =:opStat2 ");
			queryBuilder.append("       or pl.opStat =:opStat3) ");
			queryBuilder.append("   and pl.plType =:plType ");
			queryBuilder.append("   and pl.memberBySdrMbrIdOid=:memberBySdrMbrIdOid ");
			queryBuilder.append("   and pl.valorDate >= to_date(:valorDate,'YYYYMMDD') ");
			queryBuilder.append("   and pl.altArtFlag is null ");
			queryBuilder.append(" order by pl.opStat, pl.msgSeqNo asc ");

			query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT1, CollateralConstants.GIRIS);
			query.setParameter(QUERY_PARAM_OP_STAT2, CollateralConstants.ONAY_DUZELTME);
			query.setParameter(QUERY_PARAM_OP_STAT3, CollateralConstants.ONAY_IPTAL);
			query.setParameter(QUERY_PARAM_PL_TYPE, CollateralConstants.RT_GIRIS);
			query.setParameter(QUERY_PARAM_MEMBER_BY_SDR_MBR_ID_OID, mbrOid);
			query.setParameter(QUERY_PARAM_VALOR_DATE, new MKKDateTime(true).toString());

			if (CollateralConstants.FIRST_PAGE.equals(opType))
				pageNumber = 1;
			else if (CollateralConstants.NEXT_PAGE.equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (CollateralConstants.PREV_PAGE.equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (CollateralConstants.LAST_PAGE.equals(opType))
				pageNumber = pageCount;
			outBag.put(PARAM_KEY_PAGE_NUMBER, pageNumber);
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, pageSize);
			if (CollateralConstants.FIRST_PAGE.equals(opType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}
			outBag.put(PARAM_KEY_PAGE_COUNT, pageCount);
			List<?> list = page.getContent();
			PlEntry plEntry;
			// Tablo Bilgileri
			String mesajDate = "";
			String mesajNo = "";
			String mic = "";
			String isin = "";
			String ekTanim = "";
			String fromMember = "";
			String fromAccount = "";
			String fromSub = "";
			String toMember = "";
			String toAccount = "";
			String toSub = "";
			String senderTitle = "";
			BigDecimal plEntryAmount = new BigDecimal("-1");
			for (int i = 0; i < list.size(); i++) {
				plEntry = (PlEntry) list.get(i);
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				tempSp.put(PARAM_KEY_MESSAGE_OID, plEntry.getMsgIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mesajDate = tempSp.get(PARAM_KEY_PREPARATION_DATE).toString();
					mesajNo = tempSp.get(PARAM_KEY_MESSAGE_ID).toString();
				}
				// Mic,isin
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, plEntry.getIsinsMicOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mic = tempSp.get(PARAM_KEY_MIC).toString();
					isin = tempSp.get(PARAM_KEY_ISIN).toString();
					if (!isin.equals(rtIsin) && !rtIsin.equals(""))
						continue;
				}
				// Ek Tanim
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put(PARAM_KEY_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					ekTanim = tempSp.get(PARAM_KEY_ADD_DEF_CODE).toString();
				}
				// Gönderen Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(PARAM_KEY_OID, plEntry.getMemberBySdrMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromMember = tempSp.get(PARAM_KEY_MBR_ID).toString();
					if (!fromMember.equals(rtSdrMbr) && !rtSdrMbr.equals(""))
						continue;
				}
				// Gönderen Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromAccount = tempSp.get(PARAM_KEY_ACC_NO).toString();
					if (!fromAccount.equals(rtSdrAcc) && !rtSdrAcc.equals(""))
						continue;
				}
				// Gönderen Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getSdrSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromSub = tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString();
				}
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_MEMBER_ID, fromMember);
				tempSp.put(PARAM_KEY_ACC_NO, fromAccount);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					senderTitle = tempSp.getAsString(PARAM_KEY_TITLE);

				// Alan Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(PARAM_KEY_OID, plEntry.getMemberByRcvMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toMember = tempSp.get(PARAM_KEY_MBR_ID).toString();
					if (!toMember.equals(rtRcvMbr) && !rtRcvMbr.equals(""))
						continue;
				}
				// Alan Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plEntry.getAccountByPlRcvAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toAccount = tempSp.get(PARAM_KEY_ACC_NO).toString();
					if (!toAccount.equals(rtRcvAcc) && !rtRcvAcc.equals(""))
						continue;
				}
				// Alan Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getRcvSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toSub = tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString();
				}
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_EMIR_DURUMU,
						plEntry.getOpStat() != null ? plEntry.getOpStat() : "");
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_MSJ_DATE, mesajDate);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_VALOR_DATE,
						plEntry.getValorDate() != null ? plEntry.getValorDate() : "");
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_MKK_MSJ_NO, mesajNo);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO,
						plEntry.getMsgSeqNo() != -1 ? String.valueOf(plEntry.getMsgSeqNo()) : "");
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_MIC, mic);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_ISIN, isin);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_EK_TANIM, ekTanim);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER, fromMember);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER_ACCOUNT, fromAccount);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT, fromSub);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER_TITLE, senderTitle);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_AMOUNT,
				        !plEntry.getAmount().equals(plEntryAmount) ? plEntry.getAmount().toString() : "");
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_RECEIVER, toMember);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO, toAccount);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, toSub);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_ACIKLAMA,
						plEntry.getPlComment() != null ? plEntry.getPlComment() : "");
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_REF_NO, plEntry.getPlContractno());
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_OID, plEntry.getObjid());
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_REASON,
						null != plEntry.getPlReason() ? plEntry.getPlReason() : "");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Tablo kolonlarının hepsini seçer
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT_CHECK_ALL_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT_CHECK_ALL_TABLE)
	public static CSBag checkAllTable(CSBag inBag) throws CSException {
		try {
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ORDER_TABLE); i++) {
				inBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK, 1);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return inBag;
	}// end of method

	/**
	 * Tablo kolonlarının seçili olanları kaldırır
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT_UNCHECK_ALL_TABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT_UNCHECK_ALL_TABLE)
	public static CSBag unCheckAllTable(CSBag inBag) throws CSException {
		try {
			for (int i = 0; i < inBag.getSize(PARAM_KEY_ORDER_TABLE); i++) {
				inBag.put(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK, 0);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return inBag;
	}// end of method

	public static String processAprove(SP spIn, String senderUserOid, String addDefCode, CSBag inBag, int i, String senderUser, String senderMember) throws CSException {
		String serviceResult = "";
		try {
			CollateralUtil.checkUserAndAddDefCodeIsKF(senderUserOid, addDefCode);
			SP spOut = ServiceExecuter.executeInNewTx(spIn);
			if (!spOut.isEmpty()) {
				spOut.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FIRST_ACCEPT);
				spOut.put(PARAM_KEY_MKK_RT_SENDER, senderUser);
				spOut.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, senderMember);
				spOut.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spIn.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
				spOut.put(PARAM_KEY_MKK_RT_MSG_ID, spIn.get(PARAM_KEY_MKK_RT_MSG_ID).toString());
				spOut.put(PARAM_KEY_ORDER_INDEX, 1);
				spOut.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, spOut.get(PARAM_KEY_ORDER_TABLE, 0, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
				spOut.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, spOut.get(PARAM_KEY_ORDER_TABLE, 0, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
				spOut.put(PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
				spOut.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT12_PURPOSE_APPROVE);

				ServiceExecuter.executeInNewTx(spOut);
			}

		}
		catch (KSPException e) {
			serviceResult = CollateralUtil.makeNotificationForException(spIn, CollateralConstants.RT12_PURPOSE_APPROVE_TVS,
			        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
			        inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), "", "", i, e);
		}
		return serviceResult;
	}
}// end of class
