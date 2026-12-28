package tr.com.mkk.ksp.collateral.presentation.aurora;

import java.util.Iterator;
import java.util.List;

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
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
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
 * İptal edilmiş olan satış kayıtlarının onayı için yazılmış bir sınıftır
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT46AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * Ekran Üzerinden kabul işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT46_ACCEPT)
 public static CSBag accept(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		try {
			int totalSize = inBag.getSize(KSPParameterConstants.PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString()
				        .equals("1")
				        && !inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO)
				                .toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlemleri Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz");

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT46_PURPOSE_ACCEPT);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ACCEPT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT46_PURPOSE_ACCEPT);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID).toString());

					errorBuilder.append(
							CollateralUtil.executeInNewTxWithNotification(
									orderRelParam,
									null,
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
									"1",
									null,
									null,
									i
									)
							);
				} // end of if
			} // end of for

			if (errorBuilder.toString().isEmpty())
				createScreenMessage(outBag, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Kabul Onay İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, "Mesajınız " + orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Kaydedilmiştir" + "\n" + "Alınan Hatalar: " + "\n" + errorBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of save

	/**
	 * Ekran Üzerinden red işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT46_REFUSE)
 public static CSBag refuse(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		try {
			int totalSize = inBag.getSize(KSPParameterConstants.PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString()
				        .equals("1")
				        && !inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO)
				                .toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlemleri Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz");

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT46_PURPOSE_REFUSE);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_REFUSE);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT46_PURPOSE_REFUSE);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSG_ID, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID).toString());
					
					errorBuilder.append(
							CollateralUtil.executeInNewTxWithNotification(
									orderRelParam,
									null,
									inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE,
									i, 
									KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(), 
									"1",
									null,
									null,
									i
									)
							);
				}

			} // end of for

			if (errorBuilder.toString().isEmpty())
				createScreenMessage(outBag, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Red Onay İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, "Mesajınız " + orderRelParam.getAsString("MKK_RT_MKK_MSG_ID") + " Referans Numarası ile Kaydedilmiştir" + "\n" + "Alınan Hatalar: " + "\n" + errorBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}// end of save

	/**
	 * Onaylanacak veya İptal Edilecek Olan Emir Listesindeki Kayıtları Ekrana Getirir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT46_SHOW_SOLD_FINAL_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT46_SHOW_SOLD_FINAL_ORDER_LIST)
 public static CSBag showRtSoldFinalOrderList(CSBag inBag)
	        throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tempSp = new SP();
		Iterator<PlSalesEntry> iteratorList = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			String mbrOid = "";
			String opType = inBag.get(KSPParameterConstants.PARAM_KEY_OP_TYPE).toString();
			int pageNumber = inBag.get(KSPParameterConstants.PARAM_KEY_PAGE_NUMBER).toInteger();
			int pageCount = inBag.get(KSPParameterConstants.PARAM_KEY_PAGE_COUNT).toInteger();
			int pageSize = KSPConstants.pageSize;
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				mbrOid = tempSp.getAsString(KSPParameterConstants.PARAM_KEY_MBR_OID);
			else
				ExceptionHandler.throwCSException("İşlem Yapmak İsteyen Üye Sistemde Tanımlı Değil!.");
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("select ");
			queryBuilder.append("    plSalesEntry.msgIdOid ");
			queryBuilder.append("from ");
			queryBuilder.append("    PlSalesEntry plSalesEntry ");
			queryBuilder.append("where ");
			queryBuilder.append("    plSalesEntry.opStat =:opStat and ");
			queryBuilder.append("    plSalesEntry.member = :mbrIdOid and ");
			queryBuilder.append("    plSalesEntry.valorDate >= to_date(:valorDate,'YYYYMMDD') ");
			queryBuilder.append("group by plSalesEntry.msgIdOid ");

			query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, CollateralConstants.ONAY_IPTAL);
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
			outBag.put(KSPParameterConstants.PARAM_KEY_PAGE_NUMBER, pageNumber);
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, pageSize);
			if (CollateralConstants.FIRST_PAGE.equals(opType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}
			outBag.put(KSPParameterConstants.PARAM_KEY_PAGE_COUNT, pageCount);
			List<?> list = page.getContent();

			CSBag tempBag = new CSBag();

			// Tablo Bilgileri
			String emirDurumu = "";
			String valorTarihi = "";
			String mesajNo = "";
			String mic = "";
			String isin = "";
			String ekTanim = "";
			String plMemberId = "";
			String custdMemberId = "";
			String custAccountNo = "";
			String custSubAccNo = "";
			String senderAccountNo = "";
			String portAccNo = "";
			String portSubAccNo = "";
			String contract = "";
			int index = 0;
			PlSalesEntry plSalesEntry;
			for (int i = 0; i < list.size(); i++) {
				String msgIdOid = list.get(i).toString();
				iteratorList = CollateralUtil.findPlSalesEntryByMsgId(msgIdOid).iterator();
				while (iteratorList.hasNext()) {
					plSalesEntry = iteratorList.next();
					if (!plSalesEntry.getOpStat().equals(CollateralConstants.ONAY_IPTAL))
						continue;

					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
					tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, plSalesEntry.getMsgIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {
						mesajNo = tempSp.get(KSPParameterConstants.PARAM_KEY_MESSAGE_ID).toString();
					}

					// Emir Durumu
					if (plSalesEntry.getOpStat() != null) {
						emirDurumu = plSalesEntry.getOpStat();
					}
					// Valor Tarihi
					if (plSalesEntry.getValorDate() != null) {
						valorTarihi = plSalesEntry.getValorDate();
					}

					// Mic,isin
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
					tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, plSalesEntry.getIsinMicOid());
					tempSp = ServiceExecuter.execute(tempSp);

					if (!tempSp.isEmpty()) {
						mic = tempSp.get(KSPParameterConstants.PARAM_KEY_MIC).toString();
						isin = tempSp.get(KSPParameterConstants.PARAM_KEY_ISIN).toString();
					}

					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
					tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_OID, plSalesEntry.getAddDefCodeOid());
					tempSp = ServiceExecuter.execute(tempSp);
					// Ek Tanim
					if (!tempSp.isEmpty()) {
						ekTanim = tempSp.get(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE).toString();
					}

					// Alan Üye
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plSalesEntry.getMember());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {
						custdMemberId = tempSp.get(KSPParameterConstants.PARAM_KEY_MBR_ID).toString();
					}
					// Alan Hesap
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plSalesEntry.getPlRcvAccIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {
						custAccountNo = tempSp.get(KSPParameterConstants.PARAM_KEY_ACC_NO).toString();
					}

					// Alan Alt Hesap
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
					tempSp.put("subAccOid", plSalesEntry.getSdrSubaccNoOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {
						custSubAccNo = tempSp.get("subAccCode").toString();
					}

					// Port Hesap
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plSalesEntry.getAccountByRcvAccIdOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {

						portAccNo = tempSp.get(KSPParameterConstants.PARAM_KEY_ACC_NO).toString();
					}

					// Port Alt Hesap
					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
					tempSp.put("subAccOid", plSalesEntry.getRcvSubaccNoOid());
					tempSp = ServiceExecuter.execute(tempSp);
					if (!tempSp.isEmpty()) {
						portSubAccNo = tempSp.get("subAccCode").toString();
					}

					// PL_Contract
					if (plSalesEntry.getPlContractno() != null)
						contract = plSalesEntry.getPlContractno();

					PlList plList = null;
					if (plSalesEntry.getPlListOid() != null)
						plList = session.get(PlList.class, plSalesEntry
						        .getPlListOid());

					// Gönderen Üye
					if (plList != null) {
						tempSp.clear();
						tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plList.getMemberBySdrMbrIdOid());
						tempSp = ServiceExecuter.execute(tempSp);
						if (!tempSp.isEmpty())
							plMemberId = tempSp.get(KSPParameterConstants.PARAM_KEY_MBR_ID).toString();

						// Gonderen Hesap
						tempSp.clear();
						tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plList.getAccountBySdrAccIdOid());
						tempSp = ServiceExecuter.execute(tempSp);
						if (!tempSp.isEmpty()) {
							senderAccountNo = tempSp.get(KSPParameterConstants.PARAM_KEY_ACC_NO).toString();
						}
					}
					else {
						tempSp.clear();
						tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plSalesEntry.getPlSdrMbrIdOid());
						tempSp = ServiceExecuter.execute(tempSp);
						if (!tempSp.isEmpty())
							plMemberId = tempSp.get(KSPParameterConstants.PARAM_KEY_MBR_ID).toString();
					}

					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK, 0);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_DURUMU, emirDurumu);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE, valorTarihi);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, mesajNo);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_RECEIVER, custdMemberId);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO, custAccountNo);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, custSubAccNo);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO, senderAccountNo);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, plMemberId);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_CONTRACT, contract);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_MIC, mic);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN, isin);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM, ekTanim);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_EK_ADET, plSalesEntry.getAmount().toString());
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_PORT_ACC, portAccNo);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_RT_PORT_SUB_ACC, portSubAccNo);
					outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + index, KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID, plSalesEntry.getObjid());
					index++;

				} // end of while
			}

			CSSession.getSession().setSessionParameter("TransferBag", tempBag);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(iteratorList);
		}

		return outBag;
	}
}// end of class
