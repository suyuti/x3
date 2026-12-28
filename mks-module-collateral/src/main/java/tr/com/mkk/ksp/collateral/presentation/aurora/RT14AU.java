package tr.com.mkk.ksp.collateral.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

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
 * RT Giriş Talebi Kabul İlk Onay/Red İşlemleri İçin Aurora Alt Yapısı İle Yazılmış Bir Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT14AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * Ekran Üzerinden İlkKabul İşleyişini Gerçekleştirmek İçin Yazılmış Bir Servistir.
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT14_FIRST_ACCEPT)
	public static CSBag firstAccept(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		try {
			int totalSize = inBag.getSize(KSPParameterConstants.PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
				        && !inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlem Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz");

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);

			// Service Call Related
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FIRST_ACCEPT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, spOut.get(KSPParameterConstants.PARAM_KEY_MESSAGE_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO,
					        inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO,
					        inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());

					errorBuilder.append(
					        CollateralUtil.executeInNewTxWithNotification(
					                orderRelParam,
					                CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT_TVS,
					                inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
					                inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(),
					                null,
					                null,
					                i
					                )
					        );
				}

			} // end of for

			if (errorBuilder.toString().isEmpty()) {
				createScreenMessage(outBag, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile İlk Kabul İşlemleriniz Gerçekleştirilmiştir");
			}
			else {
				createScreenMessage(outBag, "Mesajınız " + orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Kaydedilmiştir" + "\n"
				        + "Alınan Hatalar: " + "\n" + errorBuilder.toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Ekran Üzerinden İlkRed İşlevini Gerçekleştirmek İçin Yazılmış Bir Servistir.
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT14_FIRST_REFUSE)
	public static CSBag firstRefuse(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderRelParam = new SP();
		try {
			int totalSize = inBag.getSize(KSPParameterConstants.PARAM_KEY_ORDER_TABLE);

			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Bir Kayıt Seçerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")
				        && !inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString().equals("0")) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlem Gerçekleştirmek İçin Lütfen Bir Kayıt Seçiniz");

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT14_PURPOSE_FIRST_REFUSE);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_FIRST_REFUSE);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, spOut.get(KSPParameterConstants.PARAM_KEY_MESSAGE_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, "");
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, spOut.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, CollateralConstants.RT14_PURPOSE_FIRST_REFUSE);

			// Get Order Related Information
			StringBuilder errorBuilder = new StringBuilder();
			for (int i = 0; i < totalSize; i++) {
				if (inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK).toString().equals("1")) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO,
					        inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO,
					        inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EXP, inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EXP).toString());

					errorBuilder.append(
					        CollateralUtil.executeInNewTxWithNotification(
					                orderRelParam,
					                null,
					                inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO).toString(),
					                inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString(),
					                inBag.get(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, i, KSPParameterConstants.PARAM_KEY_MKK_RT_EXP).toString(),
					                null,
					                i));
				}

			} // end of for

			if (errorBuilder.toString().isEmpty()) {
				createScreenMessage(outBag, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile İlk Red İşlemleriniz Gerçekleştirilmiştir");
			}
			else {
				createScreenMessage(outBag, "Mesajınız " + orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile Kaydedilmiştir" + "\n"
				        + "Alınan Hatalar: " + "\n" + errorBuilder.toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}// end of save

	/**
	 * İlk kabul veya İlk red olacak bilgileri verir
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT14_SHOW_FIRST_ORDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT14_SHOW_FIRST_ORDER_LIST)
	public static CSBag showRtFirstOrderList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			String opType = inBag.get(KSPParameterConstants.PARAM_KEY_OP_TYPE).toString();
			int pageNumber = inBag.get(KSPParameterConstants.PARAM_KEY_PAGE_NUMBER).toInteger();
			int pageCount = inBag.get(KSPParameterConstants.PARAM_KEY_PAGE_COUNT).toInteger();
			int pageSize = KSPConstants.pageSize;
			String mbrOid = "";
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				mbrOid = tempSp.getAsString(KSPParameterConstants.PARAM_KEY_MBR_OID);
			else
				ExceptionHandler.throwCSException("İşlem Yapmak İsteyten Üye Sistemde Tanımlı Değil!.");

			String rtSdrMbr = inBag.get(KSPParameterConstants.PARAM_KEY_RT_SDR_MBR).toString();
			String rtSdrAcc = inBag.get(KSPParameterConstants.PARAM_KEY_RT_SDR_ACC).toString();
			String rtRcvMbr = inBag.get(KSPParameterConstants.PARAM_KEY_RT_RCV_MBR).toString();
			String rtRcvAcc = inBag.get(KSPParameterConstants.PARAM_KEY_RT_RCV_ACC).toString();
			String rtIsin = inBag.get(KSPParameterConstants.PARAM_KEY_RT_ISIN).toString();

			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("select ");
			queryBuilder.append("    pl from PlEntry pl ");
			queryBuilder.append("where ");
			queryBuilder.append("    (pl.opStat =:opStat1 or pl.opStat=:opStat2) ");
			queryBuilder.append("    and pl.plType=:plType and pl.altArtFlag is null ");
			queryBuilder.append("    and pl.memberByRcvMbrIdOid = :rcvMbrIdOid ");
			queryBuilder.append("    and pl.valorDate >= to_date(:valorDate, 'YYYYMMDD') ");
			queryBuilder.append("order by pl.opStat, pl.msgSeqNo asc ");

			query = session.createQuery(queryBuilder.toString());

			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1, "ON");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT2, "DG");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_PL_TYPE, "G");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_RCV_MBR_ID_OID, mbrOid);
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
			PlEntry plEntry;

			// Tablo Bilgileri
			String emirDurumu = "";
			String refNo = "";
			String valorTarihi = "";
			String mesajDate = "";
			String mesajNo = "";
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

			BigDecimal amountLessThenZero = new BigDecimal("-1");

			for (int i = 0; i < list.size(); i++) {
				plEntry = (PlEntry) list.get(i);
				refNo = plEntry.getPlContractno();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, plEntry.getMsgIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mesajDate = tempSp.get(KSPParameterConstants.PARAM_KEY_PREPARATION_DATE).toString();
					mesajNo = tempSp.get(KSPParameterConstants.PARAM_KEY_MESSAGE_ID).toString();
				}

				// RTBLK Talimatının Gerçekleşmiş Olması Gerekmektedir
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_OID, plEntry.getMsgIdOid());
				tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO, Long.toString(plEntry.getMsgSeqNo()));
				tempSp = ServiceExecuter.execute(tempSp);

				if (!tempSp.get(KSPParameterConstants.PARAM_KEY_INST_TABLE, 0, KSPParameterConstants.PARAM_KEY_INST_STAT).toString().equals("OK")) {
					continue;
				}

				if (plEntry.getPlReason() != null) {
					plReason = plEntry.getPlReason();
				}

				// Emir Durumu
				if (plEntry.getOpStat() != null) {
					emirDurumu = plEntry.getOpStat();
				}

				// Valor Tarihi
				if (plEntry.getValorDate() != null) {
					valorTarihi = plEntry.getValorDate();
				}

				// Emir Sıra No
				if (plEntry.getMsgSeqNo() != -1) {
					emirSiraNo = String.valueOf(plEntry.getMsgSeqNo());
				}

				// Mic,isin
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, plEntry.getIsinsMicOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mic = tempSp.get(KSPParameterConstants.PARAM_KEY_MIC).toString();
					isin = tempSp.get(KSPParameterConstants.PARAM_KEY_ISIN).toString();
					if (!isin.equals(rtIsin) && !rtIsin.equals(""))
						continue;
				}

				// Ek Tanim
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					ekTanim = tempSp.get(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE).toString();

				// Gönderen Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plEntry.getMemberBySdrMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromMember = tempSp.get(KSPParameterConstants.PARAM_KEY_MBR_ID).toString();

				if (!fromMember.equals(rtSdrMbr) && !rtSdrMbr.equals(""))
					continue;

				// Gönderen Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromAccount = tempSp.get(KSPParameterConstants.PARAM_KEY_ACC_NO).toString();

				if (!fromAccount.equals(rtSdrAcc) && !rtSdrAcc.equals(""))
					continue;

				// Gönderen Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put("subAccOid", plEntry.getSdrSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromSub = tempSp.get("subAccCode").toString();

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(KSPParameterConstants.PARAM_KEY_MEMBER_ID, fromMember);
				tempSp.put(KSPParameterConstants.PARAM_KEY_ACC_NO, fromAccount);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					senderTitle = tempSp.getAsString(KSPParameterConstants.PARAM_KEY_TITLE);

				// Adet Bilgisi
				if (!plEntry.getAmount().equals(amountLessThenZero)) {
					adet = plEntry.getAmount().toString();
				}

				// Alan Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plEntry.getMemberByRcvMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toMember = tempSp.get(KSPParameterConstants.PARAM_KEY_MBR_ID).toString();
					if (!toMember.equals(rtRcvMbr) && !rtRcvMbr.equals(""))
						continue;
				}

				// Alan Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(KSPParameterConstants.PARAM_KEY_OID, plEntry.getAccountByPlRcvAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toAccount = tempSp.get(KSPParameterConstants.PARAM_KEY_ACC_NO).toString();
					if (!toAccount.equals(rtRcvAcc) && !rtRcvAcc.equals(""))
						continue;
				}

				// Alan Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put("subAccOid", plEntry.getRcvSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toSub = tempSp.get("subAccCode").toString();
				}

				// Açıklama
				if (plEntry.getPlComment() != null) {
					expl = plEntry.getPlComment();
				}

				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_REF_NO, refNo);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_CHECK, 0);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_DURUMU, emirDurumu);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_MSJ_DATE, mesajDate);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE, valorTarihi);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO, mesajNo);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO, emirSiraNo);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_MIC, mic);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN, isin);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM, ekTanim);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, fromMember);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_ACCOUNT, fromAccount);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT, fromSub);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_TITLE, senderTitle);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_AMOUNT, adet);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_RECEIVER, toMember);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO, toAccount);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, toSub);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_ACIKLAMA, expl);
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_OID, plEntry.getObjid());
				outBag.put(KSPParameterConstants.PARAM_KEY_ORDER_TABLE, (pageNumber - 1) * pageSize + i, KSPParameterConstants.PARAM_KEY_MKK_RT_REASON, plReason);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}