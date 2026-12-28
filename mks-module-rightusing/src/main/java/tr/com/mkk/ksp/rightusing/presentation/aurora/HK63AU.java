/*
 * Created on 03.Eki.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.paging.CachedPagingUtil;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.common.paging.PagingNavigator;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.EarlyDivPayment;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author fyesiltas
 * 
 */

public class HK63AU extends AuroraScreenUI {
	/**
	 * MKK_HK63_GET_HK_LIST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	public static final String AKDeger = "AK";
	public static final int PageSize = 100;

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK63_GET_HK_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK63_GET_HK_LIST)
 public static CSBag getHKList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String opType = inBag.get("OP_TYPE").toString();
		int pageCount = inBag.get("PAGE_COUNT").toInteger();
		int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
		String mbrAccNo1 = inBag.get("ACCOUNT_NO1").toString();
		String mbrSubAccCode = inBag.get("SUB_ACCOUNT").toString();
		String cacheKey = inBag.get("CACHE_KEY").toString();

		if (StringUtils.isEmpty(mbrAccNo1) && StringUtils.isEmpty(mbrSubAccCode)) {
			ExceptionHandler.throwCSException("Hesap No aralığı veya Alt Hesap kriteri girilmelidir.");
		}

		try {
			if (PagingNavigator.FIRST.toString().equals(opType))
				pageNumber = 1;
			else if (PagingNavigator.NEXT.toString().equals(opType))
				pageNumber = pageNumber + 1;
			else if (PagingNavigator.PREV.toString().equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (PagingNavigator.LAST.toString().equals(opType))
				pageNumber = pageCount;
			else if (PagingNavigator.SEARCH.toString().equals(opType))
				pageNumber = 1;

			SP JDBCQuerySP = prepareJDBCQuery(inBag);
			List<Object[]> resultList = CachedPagingUtil.getPageContent(cacheKey, JDBCQuerySP.getAsString("SQL_STR"), Arrays.asList(JdbcUtil.getParameters(JDBCQuerySP)), PageSize, pageNumber, opType);

			outBag.put("PAGE_COUNT", CachedPagingUtil.getPageCount(cacheKey));
			outBag.put("PAGE_NUMBER", pageNumber);

			Object[] obj = null;
			for (int i = 0; i < resultList.size(); i++) {
				obj = resultList.get(i);
				outBag.put("tblList", i, "UYE", obj[0] != null ? obj[0].toString() : "");
				outBag.put("tblList", i, "HESAP", obj[1] != null ? obj[1].toString() : "");
				outBag.put("tblList", i, "ALT_HESAP", obj[2] != null ? obj[2].toString() : "");
				outBag.put("tblList", i, "ISIN", obj[3] != null ? obj[3].toString() : "");
				outBag.put("tblList", i, "EK_TANIM", obj[4] != null ? obj[4].toString() : "");
				outBag.put("tblList", i, "BAKIYE", obj[5] != null ? obj[5].toString() : "");
				outBag.put("tblList", i, "LIST_OID", obj[6] != null ? obj[6].toString() : "");
				outBag.put("tblList", i, "ISIN_MIC_OID", obj[7] != null ? obj[7].toString() : "");
				outBag.put("tblList", i, "REF_NO", inBag.get("REF_NO"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	/**
	 * MKK_HK63_ADD_CANCEL_ENTER
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK63_ADD_CANCEL_ENTER)
 public static CSBag addCancelEnter(CSBag inBag) throws CSException, KSPException {

		CSBag bagout = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		String screenMessage = "";
		boolean errorMessage = false;

		try {
			String purpose = RightUsingConstants.PURPOSE_HK63_ADD_CANCEL_ENTER;
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spin.putAll(spOut);

			for (i = 0; i < inBag.getSize("tblList"); i++) {
				if (inBag.get("tblList", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.SERVICE_HK63_IPTAL_GIRIS);
						spin.put("UYE", inBag.get("tblList", i, "UYE").toString());
						spin.put("HESAP", inBag.get("tblList", i, "HESAP").toString());
						spin.put("ALT_HESAP", inBag.get("tblList", i, "ALT_HESAP").toString());
						spin.put("ISIN", inBag.get("tblList", i, "ISIN").toString());
						spin.put("EK_TANIM", inBag.get("tblList", i, "EK_TANIM").toString());
						spin.put("CANCEL_AMOUNT", inBag.get("tblList", i, "CANCEL_AMOUNT").toString());
						spin.put("LIST_OID", inBag.get("tblList", i, "LIST_OID").toString());
						spin.put("ISIN_MIC_OID", inBag.get("tblList", i, "ISIN_MIC_OID").toString());
						spin.put("REF_NO", inBag.get("tblList", i, "REF_NO").toString());
						spin.put("ORDER_INDEX", i);
						ServiceExecuter.executeInNewTx(spin);
						/**
						 * İşlenmekte olan satır başarıyla tamamlanırsa ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n";
					}
					catch (Exception e) {
						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}
			if (exist) {
				screenMessage = "İşleminiz " + spin.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir."
						+ "\n"
						+ screenMessage;
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
		}
		catch (Exception e) {
			handleException(e);
		}
		/**
		 * İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir.Eğer hiç hatalı mesaj yoksa info popup çıkar. bir hata bile varsa error message popup çıkar.
		 */
		if (!errorMessage) {
			createSuccessScreenMessage(bagout, spin.getAsString("MESSAGE_ID"), screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return bagout;
	}

	/**
	 * MKK_HK63_GET_EDP_LIST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK63_GET_EDP_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK63_GET_EDP_LIST)
 public static CSBag getEDPList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;

		try {
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageCount = inBag.get("PAGE_COUNT").toInteger();
			String opType = inBag.get("OP_TYPE").toString();
			String refNo = inBag.get("REF_NO").toString();
			String mbrId = inBag.get("MBR_ID").toString();
			String mbrAccNo1 = inBag.get("ACCOUNT_NO1").toString();
			String mbrAccNo2 = inBag.get("ACCOUNT_NO2").toString();
			String mbrSubAccCode = inBag.get("SUB_ACCOUNT_NO").toString();

			if (StringUtils.isEmpty(mbrAccNo1) && StringUtils.isEmpty(mbrSubAccCode)) {
				ExceptionHandler.throwCSException("Hesap No aralığı veya Alt Hesap kriteri girilmelidir.");
			}

			session = HibernateUtil.getSession();

			StringBuilder sqlBalance = new StringBuilder();
			sqlBalance.append(
					" select edp, sad.addDefCode from  EarlyDivPayment as edp, AccsInMbr as aim,SecAdditionalDef as sad ,RightUsingInfo as rui" +
							" where  edp.mbrIdOid = aim.memberByMbrIdOid.objid and edp.oldAddDefOid = sad.objid and rui.refNo = :refNo " +
							" and aim.account.objid = edp.accIdOid  and sad.addDefCode like :addDefCode and rui.isinMicOid = edp.isinMicOid " +
							" and aim.memberByMbrIdOid.mbrId =:mbrId and edp.opStat = :enter and edp.opType = :cancel ");

			String SubAccOid = "";
			if (!StringUtils.isEmpty(mbrAccNo1)) {
				sqlBalance.append(" and aim.mbrAccNo between :mbrAccNo1 and :mbrAccNo2 ");
			}
			if (!StringUtils.isEmpty(mbrSubAccCode)) {
				sqlBalance.append(" and edp.subAccIdOid = :SubAccOid ");
			}

			Query<?> query = session.createQuery(sqlBalance.toString());

			query.setParameter("cancel", RightUsingConstants.talep_iptal);
			query.setParameter("enter", RightUsingConstants.GIRIS);
			query.setParameter("mbrId", mbrId);
			query.setParameter("addDefCode", AKDeger + "%");
			query.setParameter("refNo", refNo);
			if (!StringUtils.isEmpty(mbrAccNo1)) {
				query.setParameter("mbrAccNo1", mbrAccNo1);
				query.setParameter("mbrAccNo2", mbrAccNo2);
			}
			if (!StringUtils.isEmpty(mbrSubAccCode)) {
				SubAccOid = RightUsingUtil.getSubAccountFromCode(mbrSubAccCode);
				query.setParameter("SubAccOid", SubAccOid);
			}

			if (PagingNavigator.FIRST.toString().equals(opType))
				pageNumber = 1;
			else if (PagingNavigator.NEXT.toString().equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (PagingNavigator.PREV.toString().equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (PagingNavigator.LAST.toString().equals(opType))
				pageNumber = pageCount;

			outBag.put("PAGE_NUMBER", pageNumber);
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, PageSize);
			if (RightUsingConstants.firstPage.equals(opType)) {
				int totalPages = page.getPageCount();
				if (totalPages > 0)
					pageCount = totalPages;
			}

			outBag.put("PAGE_COUNT", pageCount);

			List<Object[]> resultList = page.getContent();

			String accountNo = "";
			String subAccCode = "";
			String isin = "";
			Object[] tempObj;
			for (int i = 0; i < resultList.size(); i++) {
				tempObj = resultList.get(i);
				EarlyDivPayment edp = (EarlyDivPayment) tempObj[0];
				String ekTanim = tempObj[1].toString();

				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "UYE", mbrId);

				accountNo = RightUsingUtil.getAccountNoFromOid(edp.getAccIdOid());
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "HESAP", accountNo);

				subAccCode = RightUsingUtil.getSubAccountFromOid(edp.getSubAccIdOid());
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "ALT_HESAP", subAccCode);

				IsinsMic isinMic = session.get(IsinsMic.class, edp.getIsinMicOid());
				isin = isinMic.getIsin().getIsin();
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "ISIN", isin);
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "EK_TANIM", ekTanim);
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "EDPOBJID", edp.getObjid());
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "CANCEL_AMOUNT", edp.getAmount().toString());
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "REF_NO", refNo);
				outBag.put("tblList", (pageNumber - 1) * PageSize + i, "ISIN_MIC_OID", edp.getIsinMicOid());
				if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(mbrSubAccCode) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(mbrSubAccCode)) {
					outBag.put("tblList", i, "LIST_OID", edp.getPlListOid());
				}
				else if (KSPConstants.HACZ.equals(mbrSubAccCode)) {
					outBag.put("tblList", i, "LIST_OID", edp.getDistListOid());
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * MKK_HK63_ADD_CANCEL_APPROVE
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK63_ADD_CANCEL_APPROVE)
 public static CSBag AddCancelApprove(CSBag inBag) throws CSException, KSPException {

		CSBag bagout = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		String screenMessage = "";
		boolean errorMessage = false;

		try {
			String purpose = RightUsingConstants.PURPOSE_HK63_ADD_CANCEL_APPROVE;
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spin.putAll(spOut);

			for (i = 0; i < inBag.getSize("tblList"); i++) {
				if (inBag.get("tblList", i, "SELECTED").toString().equals("1")) {
					exist = true;

					try {
						spin.setServiceName(MksServiceEnum.SERVICE_HK63_IPTAL_ONAY);
						spin.put("UYE", inBag.get("tblList", i, "UYE").toString());
						spin.put("HESAP", inBag.get("tblList", i, "HESAP").toString());
						spin.put("ALT_HESAP", inBag.get("tblList", i, "ALT_HESAP").toString());
						spin.put("ISIN", inBag.get("tblList", i, "ISIN").toString());
						spin.put("EK_TANIM", inBag.get("tblList", i, "EK_TANIM").toString());
						spin.put("CANCEL_AMOUNT", inBag.get("tblList", i, "CANCEL_AMOUNT").toString());
						spin.put("EDPOBJID", inBag.get("tblList", i, "EDPOBJID").toString());
						spin.put("REF_NO", inBag.get("tblList", i, "REF_NO").toString());
						spin.put("ISIN_MIC_OID", inBag.get("tblList", i, "ISIN_MIC_OID").toString());
						spin.put("ORDER_INDEX", i);
						ServiceExecuter.executeInNewTx(spin);
						/**
						 * İşlenmekte olan satır başarıyla tamamlanırsa ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n";
					}
					catch (Exception e) {
						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}
			if (exist) {
				screenMessage = "İşleminiz " + spin.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir."
						+ "\n"
						+ screenMessage;
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
		}
		catch (Exception e) {
			handleException(e);
		}
		if (!errorMessage) {
			createSuccessScreenMessage(bagout, spin.getAsString("MESSAGE_ID"), screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return bagout;
	}

	/**
	 * MKK_HK63_ADD_CANCEL_CANCEL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 * @throws KSPExceptiono
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK63_ADD_CANCEL_CANCEL)
 public static CSBag AddCancelCancel(CSBag inBag) throws CSException, KSPException {

		CSBag bagout = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		String screenMessage = "";
		boolean errorMessage = false;

		try {
			String purpose = RightUsingConstants.PURPOSE_HK63_ADD_CANCEL_CANCEL;
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spin.putAll(spOut);

			for (i = 0; i < inBag.getSize("tblList"); i++) {
				if (inBag.get("tblList", i, "SELECTED").toString().equals("1")) {
					exist = true;

					try {
						spin.setServiceName(MksServiceEnum.SERVICE_HK63_IPTAL_IPTAL);
						spin.put("UYE", inBag.get("tblList", i, "UYE").toString());
						spin.put("HESAP", inBag.get("tblList", i, "HESAP").toString());
						spin.put("ALT_HESAP", inBag.get("tblList", i, "ALT_HESAP").toString());
						spin.put("ISIN", inBag.get("tblList", i, "ISIN").toString());
						spin.put("EK_TANIM", inBag.get("tblList", i, "EK_TANIM").toString());
						spin.put("CANCEL_AMOUNT", inBag.get("tblList", i, "CANCEL_AMOUNT").toString());
						spin.put("EDPOBJID", inBag.get("tblList", i, "EDPOBJID").toString());
						spin.put("REF_NO", inBag.get("tblList", i, "REF_NO").toString());
						spin.put("ORDER_INDEX", i);
						ServiceExecuter.executeInNewTx(spin);
						/**
						 * İşlenmekte olan satır başarıyla tamamlanırsa ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satır başarılıyla sisteme eklenmiştir." + "\n";
					}
					catch (Exception e) {
						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1) + ". satırda hata :" + e.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}
			if (exist) {
				screenMessage = "İşleminiz " + spin.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir."
						+ "\n"
						+ screenMessage;
			}
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

		}
		catch (Exception e) {
			handleException(e);
		}
		/** İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir. */
		if (!errorMessage) {
			createSuccessScreenMessage(bagout, spin.getAsString("MESSAGE_ID"), screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return bagout;
	}

	private static SP prepareJDBCQuery(CSBag inBag) throws CSException {
		SP spout = new SP();
		StringBuilder sb = new StringBuilder();
		try {
			String isin = inBag.get("ISIN").toString();
			String mbrId = inBag.get("MBR_ID").toString();
			String accNo1 = inBag.get("ACCOUNT_NO1").toString();
			String accNo2 = inBag.get("ACCOUNT_NO2").toString();
			String subAccCode = inBag.get("SUB_ACCOUNT").toString();
			/**
			 * Hem hesap Aralığı hem de altHesap girilmişse Üç farklı althesap grubu için üç farklı sorgu hazırlanır.
			 */
			int paramIndex = 0;
			if ((!KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode) && !KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)
					&& !KSPConstants.HACZ.equals(subAccCode))
					|| "".equals(subAccCode)) {
				sb.append("select m.MBR_ID, aim.MBR_ACC_NO, sa.SUB_ACC_CODE, isin.ISIN, sad.ADD_DEF_CODE, balance.BALANCE,balance.OBJID,balance.ISIN_MIC_OID ");
				sb.append("  from BALANCES balance, ISINS isin, SEC_ADDITIONAL_DEFS sad, ACCS_IN_MBRS aim, SUB_ACCOUNTS sa, MEMBERS m, ISINS_MICS im ");
				sb.append(" where balance.ADD_DEF_CODE_OID = sad.OBJID ");
				sb.append("   and (sad.ADD_DEF_CODE like 'AK%') ");
				sb.append("   and balance.ISIN_MIC_OID = im.OBJID ");
				sb.append("   and balance.IS_LAST = 'E' ");
				sb.append("   and balance.BALANCE > 0 ");
				sb.append("   and im.ISIN_OID = isin.OBJID ");
				sb.append("   and balance.MBR_ID_OID = m.OBJID ");
				sb.append("   and balance.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
				sb.append("   and balance.SUB_ACC_CODE_OID = sa.OBJID ");
				sb.append("   and im.RECORD_STATUS = 'A' ");
				sb.append("   and isin.RECORD_STATUS = 'A' ");
				sb.append("   and sad.RECORD_STATUS = 'A' ");
				sb.append("   and aim.RECORD_STATUS = 'A' ");
				sb.append("   and sa.RECORD_STATUS = 'A' ");
				sb.append("   and m.RECORD_STATUS = 'A' ");

				if (!StringUtils.isEmpty(isin)) {
					sb.append(" and isin.ISIN = ? ");
					spout.put("PARAMS", paramIndex++, "-1", isin);
				}

				if (!StringUtils.isEmpty(mbrId)) {
					sb.append(" and m.MBR_ID = ? ");
					spout.put("PARAMS", paramIndex++, "-1", mbrId);
				}

				if (!StringUtils.isEmpty(accNo1) && !StringUtils.isEmpty(accNo2)) {
					sb.append("and aim.MBR_ACC_NO between ? and ?");
					spout.put("PARAMS", paramIndex++, "-1", accNo1);
					spout.put("PARAMS", paramIndex++, "-1", accNo2);
				}

				if (StringUtils.isEmpty(subAccCode)) {
					sb.append("and sa.SUB_ACC_CODE not in ('RHNA','RHNV','HACZ') ");
				}
				else {
					sb.append("and sa.SUB_ACC_CODE = ? ");
					spout.put("PARAMS", paramIndex++, "-1", subAccCode);
				}
			}
			if ("".equals(subAccCode))
				sb.append(" UNION ALL ");
			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAccCode) || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAccCode)
					|| "".equals(subAccCode)) {
				sb.append("select m.MBR_ID, aim.MBR_ACC_NO, sa.SUB_ACC_CODE, isin.ISIN, sad.ADD_DEF_CODE, balance.PL_BALANCE,balance.PL_OID, balance.ISIN_MIC_OID ");
				sb.append("  from PL_BALANCE balance, ISINS_MICS im, ISINS isin, SEC_ADDITIONAL_DEFS sad, ACCS_IN_MBRS aim, SUB_ACCOUNTS sa, MEMBERS m, PL_LIST pl ");
				sb.append(" where balance.ADD_DEF_CODE_OID = sad.OBJID ");
				sb.append("   and (sad.ADD_DEF_CODE like 'AK%') ");
				sb.append("   and balance.ISIN_MIC_OID = im.OBJID ");
				sb.append("   and im.ISIN_OID = isin.OBJID ");
				sb.append("   and balance.PL_BALANCE > 0 ");
				sb.append("   and balance.PL_OID = pl.OBJID ");
				sb.append("   and pl.RCV_MBR_ID_OID = m.OBJID ");
				sb.append("   and pl.RCV_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
				sb.append("   and pl.RCV_SUBACC_NO_OID = sa.OBJID ");
				sb.append("   and balance.RECORD_STATUS = 'A' ");
				sb.append("   and im.RECORD_STATUS = 'A' ");
				sb.append("   and isin.RECORD_STATUS = 'A' ");
				sb.append("   and pl.RECORD_STATUS = 'A' ");
				sb.append("   and sad.RECORD_STATUS = 'A' ");
				sb.append("   and aim.RECORD_STATUS = 'A' ");
				sb.append("   and sa.RECORD_STATUS = 'A' ");
				sb.append("   and m.RECORD_STATUS = 'A' ");

				if (!StringUtils.isEmpty(isin)) {
					sb.append(" and isin.ISIN = ? ");
					spout.put("PARAMS", paramIndex++, "-1", isin);
				}

				if (!StringUtils.isEmpty(mbrId)) {
					sb.append(" and m.MBR_ID = ? ");
					spout.put("PARAMS", paramIndex++, "-1", mbrId);
				}

				if (!StringUtils.isEmpty(accNo1) && !StringUtils.isEmpty(accNo2)) {
					sb.append("and aim.MBR_ACC_NO between ? and ?");
					spout.put("PARAMS", paramIndex++, "-1", accNo1);
					spout.put("PARAMS", paramIndex++, "-1", accNo2);
				}

				if (StringUtils.isEmpty(subAccCode)) {
					sb.append("and sa.SUB_ACC_CODE in ( 'RHNA','RHNV') ");
				}
				else {
					sb.append("and sa.SUB_ACC_CODE = ? ");
					spout.put("PARAMS", paramIndex++, "-1", subAccCode);
				}
			}

			if ("".equals(subAccCode))
				sb.append(" UNION ALL ");
			if (KSPConstants.HACZ.equals(subAccCode) || "".equals(subAccCode)) {
				sb.append(" select m.MBR_ID, aim.MBR_ACC_NO,'HACZ', isin.ISIN, sad.ADD_DEF_CODE, balance.AMOUNT,balance.DIST_LIST_OID,balance.ISIN_MIC_OID ");
				sb.append("   from DIST_BALANCES balance, ISINS_MICS im, ISINS isin, DIST_LISTS distList, SEC_ADDITIONAL_DEFS sad, ACCS_IN_MBRS aim, SUB_ACCOUNTS sa, MEMBERS m ");
				sb.append("  where balance.ADD_DEF_CODE_OID = sad.OBJID ");
				sb.append("    and (sad.ADD_DEF_CODE like 'AK%') ");
				sb.append("    and balance.ISIN_MIC_OID = im.OBJID ");
				sb.append("    and im.ISIN_OID = isin.OBJID ");
				sb.append("    and balance.AMOUNT > 0 ");
				sb.append("    and balance.DIST_LIST_OID = distList.OBJID ");
				sb.append("    and distList.FROM_MBR_ID_OID = m.OBJID ");
				sb.append("    and distList.FROM_CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
				sb.append("    and distList.FROM_SUB_ACC_ID_OID = sa.OBJID ");
				sb.append("    and balance.RECORD_STATUS = 'A'  ");
				sb.append("    and im.RECORD_STATUS = 'A'  ");
				sb.append("    and isin.RECORD_STATUS = 'A' ");
				sb.append("    and distList.RECORD_STATUS = 'A' ");
				sb.append("    and sad.RECORD_STATUS = 'A' ");
				sb.append("    and aim.RECORD_STATUS = 'A' ");
				sb.append("    and sa.RECORD_STATUS = 'A' ");
				sb.append("    and m.RECORD_STATUS = 'A' ");

				if (!StringUtils.isEmpty(isin)) {
					sb.append(" and isin.ISIN = ? ");
					spout.put("PARAMS", paramIndex++, "-1", isin);
				}

				if (!StringUtils.isEmpty(mbrId)) {
					sb.append(" and m.MBR_ID = ? ");
					spout.put("PARAMS", paramIndex++, "-1", mbrId);
				}

				if (!StringUtils.isEmpty(accNo1) && !StringUtils.isEmpty(accNo2)) {
					sb.append("and aim.MBR_ACC_NO between ? and ?");
					spout.put("PARAMS", paramIndex++, "-1", accNo1);
					spout.put("PARAMS", paramIndex++, "-1", accNo2);
				}
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}

		spout.put("SQL_STR", sb.toString());

		return spout;
	}

}