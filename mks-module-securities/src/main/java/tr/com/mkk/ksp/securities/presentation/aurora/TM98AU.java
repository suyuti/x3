package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_REMAINDER_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTERED_SEC_TYPE_LISTCONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUE_LIM_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KALAN_IHRAC_TAVANI_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALE_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_LISTCONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHOW_SUB_LIMITS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OPSTAT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_NEW_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_UPDATE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_FUND_USER;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_GREEN_SUST;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SALE_TYPE_E;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SALE_TYPE_H;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SALE_TYPE_K;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SALE_TYPE_N;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SALE_TYPE_Y;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI1;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI2;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI3;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI4;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI5;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SOURCE_ORG;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_APPROVE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_CANCEL_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_CREATE_NEW_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_REFUSE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_UPDATE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_GIRIS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_GUNCELLEME;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_ONAY;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_SILME_GIRIS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_OBJID;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_PARENT_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_REFERENCE;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_SUB_LIMIT_PCS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_TABLE_LIMIT_SUB_LISTS;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtIssueSubLimit;
import tr.com.mkk.ksp.securities.orm.LmtOperation;
import tr.com.mkk.ksp.securities.orm.LmtSecGroupItem;
import tr.com.mkk.ksp.securities.orm.SecType;

public class TM98AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_CREATE_NEW_LIMIT)
	public static CSBag createNewLimit(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			SP spMessage = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_CREATE_NEW_LIMIT);
			SP spin      = new SP();

			spin.putAll(spMessage);
			spin.put(PARAM_KEY_ISSUER_MBR, inBag.get(PARAM_KEY_ISSUER_MBR).toString());
			spin.put(PARAM_KEY_SEC_CLASS, inBag.get(PARAM_KEY_SEC_CLASS).toString());
			if (!KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(inBag.get(PARAM_KEY_SEC_CLASS).toString()) && !KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(inBag.get(PARAM_KEY_SEC_CLASS).toString()) 
				&& !KSPConstants.SECURITY_CLASS_CODE_VDK.equals(inBag.get(PARAM_KEY_SEC_CLASS).toString())) {
				ExceptionHandler.throwCSException("OST, VDK, VR haricindeki kıymet sınıfları seçilemez!");
			}

			int counter = 0;
			boolean secTypeSelected = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_SEC_TYPE_LISTCONTENT); i++) {
				if (inBag.get(PARAM_KEY_SEC_TYPE_LISTCONTENT, i, PARAM_KEY_CORE_SELECTED).toBoolean()) {
					secTypeSelected = true;
					spin.put(PARAM_KEY_LIST, counter, PARAM_KEY_SEC_TYPE, inBag.get(PARAM_KEY_SEC_TYPE_LISTCONTENT, i, PARAM_KEY_CORE_NAME).toString());
					counter++;
				}
			}
			if (!secTypeSelected)
				ExceptionHandler.throwCSException("Kıymet Türü listesinden seçim yapınız!");

			spin.put(PARAM_KEY_START_DATE, inBag.get(PARAM_KEY_START_DATE).toString());
			spin.put(PARAM_KEY_END_DATE, inBag.get(PARAM_KEY_END_DATE).toString());
			spin.put(PARAM_KEY_AMOUNT, inBag.get(PARAM_KEY_AMOUNT).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI1, inBag.get(PARAM_KEY_SATIS_SEKLI1).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI2, inBag.get(PARAM_KEY_SATIS_SEKLI2).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI3, inBag.get(PARAM_KEY_SATIS_SEKLI3).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI4, inBag.get(PARAM_KEY_SATIS_SEKLI4).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI5, inBag.get(PARAM_KEY_SATIS_SEKLI5).toString());
			spin.put(PARAM_KEY_SALE_PLACE, inBag.get(PARAM_KEY_SALE_PLACE).toString());
			spin.put(PARAM_KEY_CURRENCY_CODE_OID, new CurrencyModel().findByCurrencyCode(inBag.get(PARAM_KEY_CURRENCY_CODE).toString()).getObjid());
			spin.put(PARAM_KEY_SOURCE_ORG, inBag.get(PARAM_KEY_SOURCE_ORG).toString());
			spin.put(PARAM_KEY_FUND_USER, inBag.get(PARAM_KEY_FUND_USER).toString());
			spin.put(PARAM_KEY_GREEN_SUST, inBag.get(PARAM_KEY_GREEN_SUST).toString());
			spin.setServiceName(MksServiceEnum.SECURITIES_CREATE_NEW_LIMIT);
			
			SP spOut = ServiceExecuter.execute(spin);

			createScreenMessage(outBag, spOut.getAsString(PARAM_KEY_ISSUE_LIMIT_NO) + " nolu ihraç limiti tanımlanmıştır.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_CANCEL_LIMIT)
	public static CSBag cancelLimit(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			SP spMessage = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_CANCEL_LIMIT);
			SP spin = new SP();

			spin.putAll(spMessage);
			spin.put(PARAM_KEY_LIMIT_NO, inBag.get(PARAM_KEY_LIMIT_NO).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI1, inBag.get(PARAM_KEY_SATIS_SEKLI1).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI2, inBag.get(PARAM_KEY_SATIS_SEKLI2).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI3, inBag.get(PARAM_KEY_SATIS_SEKLI3).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI4, inBag.get(PARAM_KEY_SATIS_SEKLI4).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI5, inBag.get(PARAM_KEY_SATIS_SEKLI5).toString());

			spin.setServiceName(MksServiceEnum.SECURITIES_CANCEL_LIMIT);
			SP spOut = ServiceExecuter.execute(spin);

			createScreenMessage(outBag, spOut.getAsString(PARAM_KEY_ISSUE_LIMIT_NO) + " nolu ihraç limiti için silme giriş kaydı oluşturulmuştur.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_UPDATE_LIMIT)
	public static CSBag updateLimit(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP spMessage    = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_UPDATE_LIMIT);
			SP spin         = new SP();

			spin.putAll(spMessage);

			int counter             = 0;
			boolean secTypeSelected = false;

			for (int i = 0; i < inBag.getSize(PARAM_KEY_SEC_TYPE_LISTCONTENT); i++) {
				if (inBag.get(PARAM_KEY_SEC_TYPE_LISTCONTENT, i, PARAM_KEY_CORE_SELECTED).toBoolean()) {
					secTypeSelected = true;
					spin.put(PARAM_KEY_LIST, counter, PARAM_KEY_SEC_TYPE, inBag.get(PARAM_KEY_SEC_TYPE_LISTCONTENT, i, PARAM_KEY_CORE_NAME).toString());
					counter++;
				}
			}

			for (int i = 0; i < inBag.getSize(PARAM_KEY_ENTERED_SEC_TYPE_LISTCONTENT); i++) {
				secTypeSelected = true;
				if (!inBag.get(PARAM_KEY_ENTERED_SEC_TYPE_LISTCONTENT, i, PARAM_KEY_CORE_SELECTED).toBoolean()) {
					spin.put(PARAM_KEY_LIST, counter, PARAM_KEY_SEC_TYPE, inBag.get(PARAM_KEY_ENTERED_SEC_TYPE_LISTCONTENT, i, PARAM_KEY_CORE_NAME).toString());
					counter++;
				}
				else
					checkLimitOperationExist(inBag.get(PARAM_KEY_ENTERED_SEC_TYPE_LISTCONTENT, i, PARAM_KEY_CORE_NAME).toString(), inBag.get(PARAM_KEY_LIMIT_NO).toString());
			}
			
			if (!secTypeSelected)
				ExceptionHandler.throwCSException("Kıymet Türü listesinden seçim yapınız!");
			
			spin.put(PARAM_KEY_LIMIT_NO, inBag.get(PARAM_KEY_LIMIT_NO).toString());
			spin.put(PARAM_KEY_START_DATE, inBag.get(PARAM_KEY_START_DATE).toString());
			spin.put(PARAM_KEY_END_DATE, inBag.get(PARAM_KEY_END_DATE).toString());
			spin.put(PARAM_KEY_AMOUNT, inBag.get(PARAM_KEY_AMOUNT).toString());
			spin.put(PARAM_KEY_SEC_CLASS, inBag.get(PARAM_KEY_SEC_CLASS).toString());
			spin.put(PARAM_KEY_SEC_TYPE_SELECTED, secTypeSelected);
			spin.put(PARAM_KEY_SATIS_SEKLI1, inBag.get(PARAM_KEY_SATIS_SEKLI1).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI2, inBag.get(PARAM_KEY_SATIS_SEKLI2).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI3, inBag.get(PARAM_KEY_SATIS_SEKLI3).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI4, inBag.get(PARAM_KEY_SATIS_SEKLI4).toString());
			spin.put(PARAM_KEY_SATIS_SEKLI5, inBag.get(PARAM_KEY_SATIS_SEKLI5).toString());
			spin.put(PARAM_KEY_SALE_PLACE, inBag.get(PARAM_KEY_SALE_PLACE).toString());
			spin.put(PARAM_KEY_KALAN_IHRAC_TAVANI_IPTAL, inBag.get(PARAM_KEY_KALAN_IHRAC_TAVANI_IPTAL).toString());
			spin.put(PARAM_KEY_PARTIAL_AMOUNT, StringUtils.isNotEmpty(inBag.get(PARAM_KEY_PARTIAL_AMOUNT).toString()) ? inBag.get(PARAM_KEY_PARTIAL_AMOUNT).toBigDecimal(): BigDecimal.ZERO);
			spin.put(PARAM_KEY_CURRENCY_CODE_OID, new CurrencyModel().findByCurrencyCode(inBag.get(PARAM_KEY_CURRENCY_CODE).toString()).getObjid());
			spin.put(PARAM_KEY_SOURCE_ORG, inBag.get(PARAM_KEY_SOURCE_ORG).toString());
			spin.put(PARAM_KEY_FUND_USER, inBag.get(PARAM_KEY_FUND_USER).toString());
			spin.put(PARAM_KEY_GREEN_SUST, inBag.get(PARAM_KEY_GREEN_SUST).toString());
			
			int index = 0;

			for (int i = 0; i < inBag.getSize(TM98_TABLE_LIMIT_SUB_LISTS); i++) {
				spin.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_REFERENCE,
				        inBag.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_REFERENCE).toString());
				spin.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_SUB_LIMIT_PCS,
				        SecuritiesUtil.convert2BigDecimal(inBag.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_SUB_LIMIT_PCS).toString()));
				spin.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_PARENT_LIMIT,
				        inBag.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_PARENT_LIMIT).toString());
				spin.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_OBJID,
				        inBag.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_OBJID).toString());
				index++;

			}

			spin.setServiceName(MksServiceEnum.SECURITIES_UPDATE_LIMIT);
			SP spOut = ServiceExecuter.execute(spin);

			createScreenMessage(outBag, spOut.getAsString(PARAM_KEY_ISSUE_LIMIT_NO) + " nolu ihraç limiti için güncelleme giriş kaydı oluşturulmuştur.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_LIST_SEC_TYPES)
	public static CSBag getSecTypesAccToSecClass(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select secType.secTypeCode, secType.secTypeDesc   ");
			queryBuilder.append("  from SecType as secType, SecClasses as secClass ");
			queryBuilder.append(" where secType.secClassCodeOid = secClass.objid   ");
			queryBuilder.append("   and secClass.secClassCode=:secClass            ");

			Query<Object[]> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());

			query.setParameter("secClass", inBag.get(PARAM_KEY_SEC_CLASS).toString());
			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); ++i) {
				Object[] obj = list.get(i);
				outBag.put(PARAM_KEY_LIST, i, 0, obj[0].toString());
				outBag.put(PARAM_KEY_LIST, i, 1, obj[0].toString() + "-" + obj[1].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_GET_ISSUE_LIMIT_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM98_GET_ISSUE_LIMIT_INFO)
	public static CSBag getIssueLimitInfo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session                    = HibernateUtil.getSession();
			String issueLimNo                  = inBag.get(PARAM_KEY_ISSUE_LIM_NO).toString();
			LmtIssueLimit issueLim             = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_ONAY);
			Set<LmtSecGroupItem> secGroupItems = issueLim.getSecGroup().getSecGroupItems();
			Iterator<LmtSecGroupItem> it       = secGroupItems.iterator();
			LmtSecGroupItem item               = null;
			SecType secType                    = null;
			int counter                        = 0;

			while (it.hasNext()) {
				item = it.next();
				secType = session.get(SecType.class, item.getSecTypeOid());
				outBag.put(PARAM_KEY_LIST, counter, 0, secType.getSecTypeCode());
				outBag.put(PARAM_KEY_LIST, counter, 1, secType.getSecTypeCode() + "-" + secType.getSecTypeDesc());
				counter++;
				HibernateUtil.evict(item);
			}

			outBag.put(PARAM_KEY_START_DATE, MKKDateTimeUtil.formatAsMKKDate(issueLim.getStartDate()));
			outBag.put(PARAM_KEY_END_DATE, MKKDateTimeUtil.formatAsMKKDate(issueLim.getEndDate()));
			outBag.put(PARAM_KEY_AMOUNT, issueLim.getAmount().toString());
			outBag.put(PARAM_KEY_REMAINDER, issueLim.getRemainder().toString());
			outBag.put(PARAM_KEY_SALE_TYPE_E, StringUtils.contains(issueLim.getSaleType(), 'E'));
			outBag.put(PARAM_KEY_SALE_TYPE_H, StringUtils.contains(issueLim.getSaleType(), 'H'));
			outBag.put(PARAM_KEY_SALE_TYPE_N, StringUtils.contains(issueLim.getSaleType(), 'N'));
			outBag.put(PARAM_KEY_SALE_TYPE_Y, StringUtils.contains(issueLim.getSaleType(), 'Y'));
			outBag.put(PARAM_KEY_SALE_TYPE_K, StringUtils.contains(issueLim.getSaleType(), 'K'));
			outBag.put(PARAM_KEY_SALE_PLACE, issueLim.getSalePlace());
			outBag.put(PARAM_KEY_CURRENCY_CODE, getCurrencyCode(issueLim));
			outBag.put(PARAM_KEY_SOURCE_ORG, issueLim.getSourceOrganization());
			outBag.put(PARAM_KEY_FUND_USER, issueLim.getFundUser());
			outBag.put(PARAM_KEY_GREEN_SUST, issueLim.getGreenAndSustainable());

			putSubLimits(issueLim, outBag);

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.TM98_ALL_MINUS_ISSUE_LIMIT_INFOS_SEC_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_TM98_ALL_MINUS_ISSUE_LIMIT_INFOS_SEC_TYPES)
	public static CSBag allMinusIssueLimitInfosSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session            = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("select secType                                    ");
			queryBuilder.append("  from SecType as secType, SecClasses as secClass ");
			queryBuilder.append(" where secType.secClassCodeOid = secClass.objid   ");
			queryBuilder.append("   and secClass.secClassCode=:secClass            ");
			Query<SecType> query = session.createQuery(queryBuilder.toString());

			query.setParameter("secClass", inBag.get(PARAM_KEY_SEC_CLASS).toString());
			List<SecType> list = query.list();

			String issueLimNo                  = inBag.get(PARAM_KEY_ISSUE_LIM_NO).toString();
			LmtIssueLimit issueLim             = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_ONAY);
			Set<LmtSecGroupItem> secGroupItems = issueLim.getSecGroup().getSecGroupItems();
			Iterator<LmtSecGroupItem> it       = secGroupItems.iterator();
			LmtSecGroupItem item               = null;
			SecType secType                    = null;

			while (it.hasNext()) {
				item    = it.next();
				secType = session.get(SecType.class, item.getSecTypeOid());
				list.remove(secType);
				HibernateUtil.evict(secType);
				HibernateUtil.evict(item);
			}

			for (int i = 0; i < list.size(); ++i) {
				secType = list.get(i);
				outBag.put(PARAM_KEY_LIST, i, 0, secType.getSecTypeCode());
				outBag.put(PARAM_KEY_LIST, i, 1, secType.getSecTypeCode() + "-" + secType.getSecTypeDesc());
				HibernateUtil.evict(secType);
			}

			outBag.put(PARAM_KEY_START_DATE, MKKDateTimeUtil.formatAsMKKDate(issueLim.getStartDate()));
			outBag.put(PARAM_KEY_END_DATE, MKKDateTimeUtil.formatAsMKKDate(issueLim.getEndDate()));
			outBag.put(PARAM_KEY_AMOUNT, issueLim.getAmount().toString());
			outBag.put(PARAM_KEY_REMAINDER, issueLim.getRemainder().toString());

			putSubLimits(issueLim, outBag);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_LIST_ISSUE_LIMIT_ENTRIES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM98_LIST_ISSUE_LIMIT_ENTRIES)
	public static CSBag listIssueLimitEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			Session session        = HibernateUtil.getSession();
			LmtIssueLimit issueLim = null;

			if (inBag.existsBagKey(PARAM_KEY_SHOW_SUB_LIMITS)) {
				issueLim  = session.get(LmtIssueLimit.class, inBag.get(TM98_OBJID).toString());
				int index = 0;
				if (issueLim.getLmtIssueSubLimits() != null)
					for (LmtIssueSubLimit lmtIssueSubLimit : issueLim.getLmtIssueSubLimits()) {
						outBag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_REFERENCE, lmtIssueSubLimit.getSpanRef());
						outBag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_SUB_LIMIT_PCS,String.valueOf(lmtIssueSubLimit.getSubLimitPcs()));
						outBag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_PARENT_LIMIT, issueLim.getIssueLimitNo());
						outBag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_OBJID, lmtIssueSubLimit.getObjid());
						index++;
					}
			}
			else {
				String opType = inBag.get(PARAM_KEY_OP_TYPE).toString();
				StringBuilder queryBuilder = new StringBuilder("");

				queryBuilder.append("select issueLim, mem.mbrId, sc.secClassCode, mem.title                       ");
				queryBuilder.append("  from LmtIssueLimit issueLim, Member mem , SecClasses sc                    ");
				queryBuilder.append(" where issueLim.issuerMbrOid = mem.objid and issueLim.secClassOid = sc.objid ");
				queryBuilder.append("   and issueLim.opStat=:opStat order by mem.mbrId                            ");

				Query<Object[]> query = session.createQuery(queryBuilder.toString());
				if (OP_TYPE_NEW_LIMIT.equals(opType))
					query.setParameter(OPSTAT, STAT_GIRIS);
				else if (OP_TYPE_UPDATE_LIMIT.equals(opType))
					query.setParameter(OPSTAT, STAT_GUNCELLEME);
				else
					query.setParameter(OPSTAT, STAT_SILME_GIRIS);

				List<Object[]> list = query.list();
				for (int i = 0; i < list.size(); ++i) {
					Object[] obj = list.get(i);
					issueLim = (LmtIssueLimit) obj[0];
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, issueLim.getObjid());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISSUER_MBR, obj[1].toString());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_IHRACCI_UYE_UNVAN, obj[3].toString());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_CLASS, obj[2].toString());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE_DESC, issueLim.getSecGroup().getExplanation());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_LIMIT_NO, issueLim.getIssueLimitNo());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_START_DATE, MKKDateTimeUtil.formatAsMKKDate(issueLim.getStartDate()));
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_END_DATE, MKKDateTimeUtil.formatAsMKKDate(issueLim.getEndDate()));
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT, issueLim.getAmount().toString());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SATIS_SEKLI, getSatisSekliAciklama(issueLim.getSaleType()));
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SALE_PLACE, issueLim.getSalePlace());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_CURRENCY_CODE, getCurrencyCode(issueLim));
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SOURCE_ORG, issueLim.getSourceOrganization());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_FUND_USER, issueLim.getFundUser());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_GREEN_SUST, issueLim.getGreenAndSustainable());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_CANCEL_REMAINDER_DATE, issueLim.getCancelRemainderDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(issueLim.getCancelRemainderDate()));
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER_AMOUNT, ((issueLim.getRemainder().compareTo(BigDecimal.ZERO) == 0) ? "Tamamı" : issueLim.getCanceledRemainder().toString()));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	public static String getSatisSekliAciklama(String satisSekli) throws KSPException {
		String desc = "";
		StringBuilder bld = new StringBuilder();

		try {
			if (StringUtils.isNotBlank(satisSekli)) {
				String[] satisSekliDesc = satisSekli.split(",");
				for (int i = 0; i < satisSekliDesc.length; i++) {
					if (satisSekliDesc[i].equals("E"))
						bld.append("Tahsisli Satış" + ",");
					else if (satisSekliDesc[i].equals("H"))
						bld.append("Halka arz" + ",");
					else if (satisSekliDesc[i].equals("N"))
						bld.append("Nitelikli Yatırımcılara Satış" + ",");
					else if (satisSekliDesc[i].equals("K"))
						bld.append("Kitle Fonlama" + ",");

					desc = StringUtils.stripEnd(bld.toString(), ",");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return desc;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_APPROVE)
	public static CSBag approve(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spMessage         = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_APPROVE_LIMIT);
			SP spin              = new SP();
			boolean processExist = false;
			spin.putAll(spMessage);

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED).toBoolean()) {
					String limitNo = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_LIMIT_NO).toString();
					if (limitNo.equals("")) {
						continue;
					}
					processExist = true;
					spin.setServiceName(MksServiceEnum.SECURITIES_APPROVE_LIMIT);
					spin.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_OP_TYPE).toString());
					spin.put(PARAM_KEY_ISSUE_LIMIT_NO, limitNo);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
					}
				}
			}
			if (!processExist) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (processExist) {
				createScreenMessage(outBag, "İşlem başarılı bir şekilde gerçekleşmiştir.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM98_REFUSE)
	public static CSBag refuse(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			StringBuilder errMsg = new StringBuilder();
			SP spMessage         = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_REFUSE_LIMIT);
			SP spin              = new SP();
			boolean processExist = false;
			spin.putAll(spMessage);
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECTED).toBoolean()) {
					String limitNo = inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_LIMIT_NO).toString();
					if (limitNo.equals("")) {
						continue;
					}
					processExist = true;
					spin.setServiceName(MksServiceEnum.SECURITIES_REFUSE_LIMIT);
					spin.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_OP_TYPE).toString());
					spin.put(PARAM_KEY_ISSUE_LIMIT_NO, limitNo);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append(i + 1 + ". kayıt hata aldı. Hata: " + e.getMessage() + "\n");
					}
				}
			}
			if (!processExist) {
				ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz!");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (processExist) {
				createScreenMessage(outBag, "İşlem başarılı bir şekilde gerçekleşmiştir.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static void putSubLimits(LmtIssueLimit issueLimit, CSBag bag) {

		Iterator<LmtIssueSubLimit> lmtIssueSubLimitIterator = issueLimit.getLmtIssueSubLimits().iterator();

		LmtIssueSubLimit lmtIssueSubLimit;
		int index = 0;
		while (lmtIssueSubLimitIterator.hasNext()) {
			lmtIssueSubLimit = lmtIssueSubLimitIterator.next();
			if (StringUtils.equals(KSPConstants.OP_STAT_ONAY, lmtIssueSubLimit.getOpStat())) {
				bag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_REFERENCE, lmtIssueSubLimit.getSpanRef());
				bag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_SUB_LIMIT_PCS, String.valueOf(lmtIssueSubLimit.getSubLimitPcs()));
				bag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_PARENT_LIMIT, issueLimit.getIssueLimitNo());
				bag.put(TM98_TABLE_LIMIT_SUB_LISTS, index, TM98_OBJID, lmtIssueSubLimit.getObjid());
				index++;
			}
		}

	}

	@SuppressWarnings("unchecked")
	private static void checkLimitOperationExist(String secTypeCode, String issueLimitNo) throws DaoException, KSPException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select  lo                                                                      ");
		queryBuilder.append("  from  LmtIssueLimit lil, LmtOperation lo, IsinsMic mic, Isin isin, SecType st ");
		queryBuilder.append(" where  st.secTypeCode = isin.detClassCode                                      ");
		queryBuilder.append("   and  isin.objid = mic.isin                                                   ");
		queryBuilder.append("   and  mic.objid = lo.isinMicOid                                               ");
		queryBuilder.append("   and  lo.issueLimit.objid = lil.objid                                         ");
		queryBuilder.append("   and  lil.issueLimitNo =:issueLimitNo                                         ");
		queryBuilder.append("   and  st.secTypeCode =:secTypeCode                                            ");

		Query<LmtOperation> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());

		query.setParameter(QUERY_PARAM_SEC_TYPE_CODE, secTypeCode);
		query.setParameter(QUERY_PARAM_ISSUE_LIMIT_NO, issueLimitNo);

		if (!query.list().isEmpty())
			throw new KSPException(ErrorConstants.LM115_errorCode, "İlgili Kıymet türünden ihraç yapıldıysa çıkarılamaz, sadece yenileri eklenebilir.");

	}
	
	private static String getCurrencyCode(LmtIssueLimit issueLim) {
		String currCodeOid = issueLim.getCurrCodeOid();
		String currenyCode = "";
		if (currCodeOid != null) {
			Currency curr = CacheHelper.getCacheByOid(currCodeOid, Currency.class);
			currenyCode   = curr != null ? curr.getCurrencyCode() : "";
		}		
		return currenyCode;		
	}
	
}
