package tr.com.mkk.ksp.collateral.presentation.aurora;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CONTRACT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PORT_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PORT_SUB_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_USER_OID;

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
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.collateral.orm.PlSalesEntry;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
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
 * RT Satış Onay/İptal İşlemleri için Aurora ALt Yapısı İle Yazılmış Bir Sınıftır.
 * 
 * @author memek
 * @ex-author vdogan
 * @ex-author akilli
 */
public class RT42AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * Ekran üzerinden onay işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT42_APPROVE)
	public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toBoolean() && !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlem Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz");

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT42_PURPOSE_APPROVE);

			String sndUserOid = spOut.getAsString(PARAM_KEY_SENDER_USER_OID);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_APPROVE);
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER          , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , spOut.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID          , spOut.getAsString(PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE       , "");
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE            , KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT42_PURPOSE_APPROVE);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			String messageNo;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					messageNo = inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString();
					
					orderRelParam.put(PARAM_KEY_ORDER_INDEX           , i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO     , messageNo);
					orderRelParam.put(PARAM_KEY_MKK_PL_SALES_ENTRY_OID, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_PL_SALES_ENTRY_OID).toString());

					CollateralUtil.checkUserAndAddDefCodeIsKF(sndUserOid, inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EK_TANIM).toString());

					errorBuilder.append(CollateralUtil.executeInNewTxWithNotification(orderRelParam, null, messageNo, "1", null, null, i));					
				}
			}

			createScreenMessage(outBag, generateScreenMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), "Referans Numarası ile Onay İşlemleriniz Gerçekleştirilmiştir", errorBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Ekran Üzerinden iptal işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT42_CANCEL)
	public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize = inBag.getSize(PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toBoolean() && !inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlem Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz");

			SP messageSP = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT42_PURPOSE_CANCEL);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_CANCEL);
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID          , messageSP.getAsString(PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER          , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, messageSP.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE       , "");
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , messageSP.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE            , KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE         , CollateralConstants.RT42_PURPOSE_CANCEL);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			String rtExp;
			String messageNo;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_CHECK).toBoolean()) {
					
					messageNo = inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString();
					rtExp     = inBag.get(PARAM_KEY_ORDER_TABLE, i, PARAM_KEY_MKK_RT_EXP).toString();
					
					orderRelParam.put(PARAM_KEY_ORDER_INDEX      , i + 1);
					orderRelParam.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, messageNo);
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP       , rtExp);
				
					errorBuilder.append(CollateralUtil.executeInNewTxWithNotification(orderRelParam, null, messageNo, "1", rtExp, null, i ));
				}
			}

			createScreenMessage(outBag, generateScreenMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), "Referans Numarası ile İptal İşlemleriniz Gerçekleştirilmiştir", errorBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Onaylanacak veya İptal Edilecek Olan Emir Listesindeki Kayıtları Ekrana Getirir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT42_SHOW_SELL_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT42_SHOW_SELL_ORDER_LIST)
	public static CSBag showRtSellOrderList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String opType  = inBag.get(PARAM_KEY_OP_TYPE).toString();
			int pageNumber = inBag.get(PARAM_KEY_PAGE_NUMBER).toInteger();
			int pageCount  = inBag.get(PARAM_KEY_PAGE_COUNT).toInteger();
			int pageSize   = KSPConstants.pageSize;
			
			String mbrOid = CollateralUtil.getMemberOid(CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			if (StringUtils.isEmpty(mbrOid))
				ExceptionHandler.throwCSException("İşlem Yapmak İsteyen Üye Sistemde Tanımlı Değil!.");
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select plSalesEntry.msgIdOid                                    ");
			queryBuilder.append("  from PlSalesEntry plSalesEntry                                ");
			queryBuilder.append(" where plSalesEntry.opStat = :opStat                            ");
			queryBuilder.append("   and plSalesEntry.member = :mbrIdOid                          ");
			queryBuilder.append("   and plSalesEntry.valorDate >= to_date(:valorDate,'YYYYMMDD') ");
			queryBuilder.append("group by plSalesEntry.msgIdOid                                  ");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT   , CollateralConstants.GIRIS);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID, mbrOid);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_VALOR_DATE, new MKKDateTime(true).toDateString());
			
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
		
			// Tablo Bilgileri
			String valorTarihi = "";
			String mesajNo = "";
			String mic = "";
			String isin = "";
			String ekTanim = "";
			String plMemberId = "";
			String custdMemberId = "";
			String custAccountNo = "";
			String senderAccountNo = "";
			String custSubAccNo = "";
			String portAccNo = "";
			String portSubAccNo = "";
			String contract = "";
			int index = 0;
			PlSalesEntry plSalesEntry;
			Iterator<?> iteratorList = null;
			SP tempSp = new SP();
			
			for (int i = 0; i < list.size(); i++) {
				String msgIdOid = list.get(i).toString();
				
				iteratorList = CollateralUtil.findPlSalesEntryByMsgId(msgIdOid).iterator();
				
				while (iteratorList.hasNext()) {
					plSalesEntry = (PlSalesEntry) iteratorList.next();
					if (!plSalesEntry.getOpStat().equals(CollateralConstants.GIRIS))
						continue;

					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
					tempSp.put(PARAM_KEY_MESSAGE_OID, plSalesEntry.getMsgIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty())
						mesajNo = tempSp.get(PARAM_KEY_MESSAGE_ID).toString();
					
					// Valor Tarihi
					if (plSalesEntry.getValorDate() != null)
						valorTarihi = plSalesEntry.getValorDate();

					// Mic,isin
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					tempSp.put(PARAM_KEY_ISIN_MIC_OID, plSalesEntry.getIsinMicOid());
					tempSp = ServiceExecuter.execute(tempSp);

					if (!tempSp.isEmpty()) {
						mic = tempSp.get(PARAM_KEY_MIC).toString();
						isin = tempSp.get(PARAM_KEY_ISIN).toString();
					}

					// Ek Tanim
					ekTanim = CollateralUtil.getAddDefCodeFromOid(plSalesEntry.getAddDefCodeOid());

					// Alan Üye
					custdMemberId = CollateralUtil.getMbrCodeFromOid(plSalesEntry.getMember());

					// Alan Hesap
					custAccountNo = CollateralUtil.getMemberAccountNo(plSalesEntry.getPlRcvAccIdOid());

					// Alan Alt Hesap
					custSubAccNo = CollateralUtil.getSubAccCodeFromOid(plSalesEntry.getSdrSubaccNoOid());
					
					// Port Hesap
					portAccNo = CollateralUtil.getMemberAccountNo(plSalesEntry.getAccountByRcvAccIdOid());

					// Port Alt Hesap
					portSubAccNo = CollateralUtil.getSubAccCodeFromOid(plSalesEntry.getRcvSubaccNoOid());
					
					// PL_Contract
					if (plSalesEntry.getPlContractno() != null)
						contract = plSalesEntry.getPlContractno();

					PlList plList = null;
					if (plSalesEntry.getPlListOid() != null)
						plList = session.get(PlList.class, plSalesEntry.getPlListOid());

					if (plList != null) {
						// Gonderen Üye
						plMemberId = CollateralUtil.getMbrCodeFromOid(plList.getMemberBySdrMbrIdOid());

						// Gonderen Hesap
						senderAccountNo = CollateralUtil.getMemberAccountNo(plList.getAccountBySdrAccIdOid());
					}
					else
						plMemberId = CollateralUtil.getMbrCodeFromOid(plSalesEntry.getPlSdrMbrIdOid());

					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_VALOR_DATE, valorTarihi);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_MKK_MSJ_NO, mesajNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_RECEIVER, custdMemberId);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO, custAccountNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, custSubAccNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_SENDER, plMemberId);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO, senderAccountNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_CONTRACT, contract);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_MIC, mic);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_ISIN, isin);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_EK_TANIM, ekTanim);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_EK_ADET, plSalesEntry.getAmount().toString());
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_PORT_ACC, portAccNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_RT_PORT_SUB_ACC, portSubAccNo);
					outBag.put(PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, PARAM_KEY_MKK_PL_SALES_ENTRY_OID, plSalesEntry.getObjid());
					index++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	private static String generateScreenMessage(String messageId, String successMessage, StringBuilder errorBuilder) {
		if (errorBuilder.toString().isEmpty())
			return String.format("Mesajınız: %s %s", messageId, successMessage);
		else
			return String.format("Mesajınız: %s Referans Numarası ile Kaydedilmiştir %n Alınan Hatalar: %n%s", messageId, errorBuilder.toString());
	}
}