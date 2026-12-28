package tr.com.mkk.ksp.collateral.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.REHIN_TEMINAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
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
 * RT Giriş Talebi Kabul Onay/Red İşlemleri İçin Aurora Alt Yapısı ile Yazılmış Bir Sınıftır.
 * 
 * @author gerdogdu
 */
public class RT16AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * Ekran Üzerinden ilgili Rehin/Teminat kabul işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT16_ACCEPT)
	public static CSBag accept(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);
			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1") && !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, REHIN_TEMINAT, CollateralConstants.RT16_PURPOSE_ACCEPT);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_ACCEPT);
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , spOut.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID          , spOut.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER          , CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE       , "");
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE            , REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE         , CollateralConstants.RT16_PURPOSE_ACCEPT);

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX        , i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO  , inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());

					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam, 
												   CollateralConstants.RT16_PURPOSE_ACCEPT_TVS,
												   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(), 
												   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
												   "", // CANCEL_EXP
												   "", // CORRECT_EXP
												   i);
					
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Kabul Onay İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Ekran Üzerinden ilgili Rehin/Teminat red işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT16_REFUSE)
	public static CSBag refuse(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1") && !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, REHIN_TEMINAT, CollateralConstants.RT16_PURPOSE_REFUSE);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_REFUSE);
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , spOut.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID          , spOut.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER          , CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE       , "");
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE            , REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE         , CollateralConstants.RT16_PURPOSE_REFUSE);

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX        , i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO  , inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP         , inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString());

					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam, 
							   "", // PURPOSE
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(), 
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString(), // CANCEL_EXP
							   "", // CORRECT_EXP
							   i);

					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Red Onay İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Ekran Üzerinden ilgili Rehin/Teminat güncelle işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT16_UPDATE)
	public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_RETRY);

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1") && !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException(CollateralConstants.MSG_CHECK_ITEM);

			SP spOut = createMessage(inBag, REHIN_TEMINAT, CollateralConstants.RT16_PURPOSE_CORRECTION);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FINAL_CORRECTION);
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT16_PURPOSE_CORRECTION);

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString());

					serviceResult = CollateralUtil.executeInNewTxWithNotification(orderRelParam, 
							   "", // PURPOSE
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(), 
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(), 
							   "", // CANCEL_EXP
							   inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString(), // CORRECT_EXP
							   i);
					
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Düzeltme İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Kabul veya Red edilecek Rehin/Teminat bilgilerini verir
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT16_SHOW_FINAL_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT16_SHOW_FINAL_ORDER_LIST)
	public static CSBag showRtFinalOrderList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String opType  = inBag.get(PARAM_KEY_OP_TYPE).toString();
			int pageNumber = inBag.get(PARAM_KEY_PAGE_NUMBER).toInteger();
			int pageCount  = inBag.get(PARAM_KEY_PAGE_COUNT).toInteger();
			int pageSize   = KSPConstants.pageSize;
			BigDecimal negative1 = new BigDecimal("-1");
			
			String mbrOid = "";
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(PARAM_KEY_MEMBER_ID, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				mbrOid = tempSp.getAsString(PARAM_KEY_MBR_OID);
			else
				ExceptionHandler.throwCSException("İşlem Yapmak İsteyten Üye Sistemde Tanımlı Değil!.");

			String rtSdrMbr = inBag.get("RT_SDR_MBR").toString();
			String rtSdrAcc = inBag.get("RT_SDR_ACC").toString();
			String rtRcvMbr = inBag.get("RT_RCV_MBR").toString();
			String rtRcvAcc = inBag.get("RT_RCV_ACC").toString();
			String rtIsin   = inBag.get("RT_ISIN").toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select pl from PlEntry pl ");
			queryBuilder.append(" where (pl.opStat = :opStat1 or pl.opStat =:opStat2) ");
			queryBuilder.append("   and pl.plType = :plType");
			queryBuilder.append("   and pl.memberByRcvMbrIdOid = :memberByRcvMbrIdOid");
			queryBuilder.append("   and pl.valorDate >= to_date(:valorDate,'YYYYMMDD') ");
			queryBuilder.append("   and pl.altArtFlag is null ");
			queryBuilder.append("order by pl.opStat, pl.msgSeqNo asc");
			
			Query<PlEntry> query = session.createQuery(queryBuilder.toString());
			query.setParameter("opStat1", "KG");
			query.setParameter("opStat2", "RG");
			query.setParameter("plType", "G");
			query.setParameter("memberByRcvMbrIdOid", mbrOid);
			query.setParameter("valorDate", new MKKDateTime(true).toDateString());
			
			if (CollateralConstants.FIRST_PAGE.equals(opType))
				pageNumber = 1;
			else if (CollateralConstants.NEXT_PAGE.equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (CollateralConstants.PREV_PAGE.equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (CollateralConstants.LAST_PAGE.equals(opType))
				pageNumber = pageCount;
			
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, pageSize);

			if (CollateralConstants.FIRST_PAGE.equals(opType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}
			
			outBag.put(PARAM_KEY_PAGE_NUMBER, pageNumber);
			outBag.put(PARAM_KEY_PAGE_COUNT , pageCount);
			
			List<?> list = page.getContent();
			
			PlEntry plEntry;
			// Tablo Bilgileri
			String emirDurumu = "";
			String valorTarihi = "";
			String mesajDate = "";
			String mesajNo = "";
			String refNo = "";
			String emirSiraNo = "";
			String mic = "";
			String isin = "";
			String ekTanim = "";
			String fromMember = "";
			String fromAccount = "";
			String fromSub = "";
			String adet = "0";
			String toMember = "";
			String toAccount = "";
			String toSub = "";
			String expl = "";
			String senderTitle = "";
			String plReason = "";
			for (int i = 0; i < list.size(); i++) {
				plEntry = (PlEntry) list.get(i);
				refNo = plEntry.getPlContractno();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				tempSp.put(PARAM_KEY_MESSAGE_OID, plEntry.getMsgIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mesajDate = tempSp.get(MESSAGE_PARAM_PREPARATION_DATE).toString();
					mesajNo = tempSp.get(MESSAGE_PARAM_MESSAGE_ID).toString();
				}

				if (plEntry.getPlReason() != null)
					plReason = plEntry.getPlReason();

				// Emir Durumu
				if (plEntry.getOpStat() != null)
					emirDurumu = plEntry.getOpStat();

				// Valor Tarihi
				if (plEntry.getValorDate() != null)
					valorTarihi = plEntry.getValorDate();

				// Emir Sıra No
				if (plEntry.getMsgSeqNo() != -1)
					emirSiraNo = String.valueOf(plEntry.getMsgSeqNo());

				// Mic,isin
				tempSp.clear();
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
				if (!tempSp.isEmpty())
					ekTanim = tempSp.get(PARAM_KEY_ADD_DEF_CODE).toString();

				// Gönderen Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(PARAM_KEY_OID, plEntry.getMemberBySdrMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromMember = tempSp.get(PARAM_KEY_MBR_ID).toString();

				if (!fromMember.equals(rtSdrMbr) && !rtSdrMbr.equals(""))
					continue;

				// Gönderen Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromAccount = tempSp.get(PARAM_KEY_ACC_NO).toString();

				if (!fromAccount.equals(rtSdrAcc) && !rtSdrAcc.equals(""))
					continue;

				// Gönderen Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getSdrSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromSub = tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString();

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_MEMBER_ID, fromMember);
				tempSp.put(PARAM_KEY_ACC_NO, fromAccount);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					senderTitle = tempSp.getAsString("TITLE");

				// Adet Bilgisi
				if (!plEntry.getAmount().equals(negative1)) {
					adet = plEntry.getAmount().toString();
				}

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

				// Açıklama
				if (plEntry.getPlComment() != null) {
					expl = plEntry.getPlComment();
				}
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_REF_NO, refNo);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_CHECK, 0);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_EMIR_DURUMU, emirDurumu);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_MSJ_DATE, mesajDate);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_VALOR_DATE, valorTarihi);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_MKK_MSJ_NO, mesajNo);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_EMIR_SIRA_NO, emirSiraNo);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_MIC, mic);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_ISIN, isin);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_EK_TANIM, ekTanim);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER, fromMember);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER_ACCOUNT, fromAccount);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT, fromSub);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SENDER_TITLE, senderTitle);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_AMOUNT, adet);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_RECEIVER, toMember);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO, toAccount);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, toSub);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_ACIKLAMA, expl);
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_OID, plEntry.getObjid());
				outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, PARAM_KEY_MKK_RT_REASON, plReason);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}