package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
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

/**
 * @author fyesiltas
 * 
 */
public class HK70AU extends AuroraScreenUI {

	public static final int PageSize = 100;

	/**
	 * MKK_HK70_GET_LIST
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK70_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK70_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageCount = inBag.get("PAGE_COUNT").toInteger();
			String opType = inBag.get("OP_TYPE").toString();
			String refNo = inBag.get("REF_NO").toString();
			String uye = inBag.get("UYE").toString();
			String hesapNo = inBag.get("HESAP_NO").toString();
			String altHesap = inBag.get("ALT_HESAP").toString();

			if (StringUtils.isEmpty(refNo) || StringUtils.isEmpty(uye)) {
				ExceptionHandler.throwCSException("Ref No ve Üye bilgisi girilmelidir.");
			}

			session = HibernateUtil.getSession();

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select sri.refNo, m.mbrId, aim.mbrAccNo, " +
					" sa.subAccCode, sru.opStat, sru.balSubjectToRu, sru.ruBalance,  sru.comissionDate, sru.objid, sad.addDefCode " +
					" from AccsInMbr aim,SubAccount sa, RightUsers sru, RightUsingInfo sri, Member m, SecAdditionalDef sad " +
					" where  sru.mbrIdOid = m.objid " +
					" and aim.memberByMbrIdOid.objid = m.objid " +
					" and sru.accIdOid = aim.account.objid " +
					" and sru.subAccIdOid = sa.objid " +
					" and sru.ruRefOid = sri.objid " +
					" and sru.opStat in ('GR','OK','OM') " +
					" and sru.opType in ('15','16','17','18') " +
					" and sru.addDefOid= sad.objid ");
			if (!StringUtils.isEmpty(refNo)) {
				sqlStr.append(" and sri.refNo = :refNo ");
			}
			if (!StringUtils.isEmpty(uye)) {
				sqlStr.append(" and m.mbrId = :uye ");
			}
			if (!StringUtils.isEmpty(hesapNo)) {
				sqlStr.append(" and aim.mbrAccNo = :hesapNo ");
			}
			if (!StringUtils.isEmpty(altHesap)) {
				sqlStr.append(" and sa.subAccCode = :altHesap ");
			}

			Query<?> query = session.createQuery(sqlStr.toString());

			if (!StringUtils.isEmpty(refNo)) {
				query.setParameter("refNo", refNo);
			}
			if (!StringUtils.isEmpty(uye)) {
				query.setParameter("uye", uye);
			}
			if (!StringUtils.isEmpty(hesapNo)) {
				query.setParameter("hesapNo", hesapNo);
			}
			if (!StringUtils.isEmpty(altHesap)) {
				query.setParameter("altHesap", altHesap);
			}

			if (PagingNavigator.FIRST.toString().equals(opType))
				pageNumber = 1;
			else if (PagingNavigator.NEXT.toString().equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (PagingNavigator.PREV.toString().equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (PagingNavigator.LAST.toString().equals(opType))
				pageNumber = pageCount;

			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, PageSize);
			if (RightUsingConstants.firstPage.equals(opType)) {
				int totalPages = page.getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				if (totalPages > 0)
					pageCount = totalPages;
			}

			outBag.put("PAGE_COUNT", pageCount);
			outBag.put("PAGE_NUMBER", pageNumber);

			List<Object[]> resultList = page.getContent();

			Object[] bagList;
			for (int i = 0; i < resultList.size(); i++) {
				bagList = resultList.get(i);
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "REF_NO", bagList[0].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "UYE", bagList[1].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "HESAP", bagList[2].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "ALT_HESAP", bagList[3].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "DURUM", bagList[4].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "BAKIYE", bagList[5] == null ? "0" : bagList[5].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "TEMETTU_TUTARI", bagList[6] == null ? "0" : bagList[6].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "KOMISYON_TARIHI", bagList[7].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "SRU_OBJID", bagList[8].toString());
				outBag.put("TABLE", (pageNumber - 1) * PageSize + i, "EKTANIM", bagList[9].toString());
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
	 * MKK_HK70_UPDATE_ENTER
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK70_UPDATE_ENTER)
 public static CSBag update(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		boolean exist = false;
		int i = 0;
		String screenMessage = "";
		boolean errorMessage = false;

		try {
			String purpose = RightUsingConstants.PURPOSE_HK70_UPDATE_ENTER;
			String mbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			spin.put("PURPOSE", purpose);
			spin.put("SENDER_MEMBER", mbrID);
			spin.put("ENTER_USER", userCode);

			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			spin.putAll(spOut);
			spin.put("VAR_ORG", inBag.get("VAR_ORG").toString());

			for (i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECTED").toString().equals("1")) {
					exist = true;
					try {
						spin.setServiceName(MksServiceEnum.SERVICE_HK70_UPDATE_ENTER);
						spin.put("REF_NO", inBag.get("TABLE", i, "REF_NO").toString());
						spin.put("UYE", inBag.get("TABLE", i, "UYE").toString());
						spin.put("HESAP", inBag.get("TABLE", i, "HESAP").toString());
						spin.put("ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());
						spin.put("DURUM", inBag.get("TABLE", i, "DURUM").toString());
						spin.put("BAKIYE", inBag.get("TABLE", i, "BAKIYE").toString());
						spin.put("TEMETTU_TUTARI", inBag.get("TABLE", i, "TEMETTU_TUTARI").toString());
						spin.put("KOMISYON_TARIHI", inBag.get("TABLE", i, "KOMISYON_TARIHI").toString());
						spin.put("SRU_OBJID", inBag.get("TABLE", i, "SRU_OBJID").toString());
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
			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"), screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;
	}
}
