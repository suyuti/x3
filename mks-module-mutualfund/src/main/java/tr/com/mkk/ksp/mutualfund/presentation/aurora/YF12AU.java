package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.BLANK;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.B_FLAG;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.DURUM_TIPI_TANIMSIZ;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.EMIR_TIPI_TANIMSIZ;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.HERHANGI_BIR_KAYIT_SECMEDINIZ;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.ISLEM_TIPI_TANIMSIZ;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ACC_NO;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ADD_DEF_CODE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ADD_DEF_OID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ALL_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_BUTTON_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_BUYSELL_MEMBER;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_CHOOSE_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_COND_FREE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_DESCRIPTION_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_DUZELT;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ERROR_CODE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ERROR_DETAILS;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_FARK_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ILK;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_INV_ACCNO;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_IPTAL;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_IPTALGIRIS;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ISIN;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ISSUER_MEMBER;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ITABLE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_KABUL;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_LIST;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MBR_ID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MBR_ID_OID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MBR_OID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MBR_PROC_DATE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MESSAGE_ID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MESSAGE_OID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MIC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_MSG_NO;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_NUMBERTRANSFERED_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_OBJ_ID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_OID;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ONAY;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ORDER_INDEX;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ORDER_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ORDER_NO;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ORDER_STATE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_ORDER_TYPE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_OTABLE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_PAGE_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_PURPOSE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_PUR_TRA;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_RED;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_SECADDDEF_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_SENDER;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_SENDER_AK;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_STATUE_TYPE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_TYPE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_USER_CODE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.LBL_VALORDATE_LC;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_ACCEPT;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_APPROVE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_APPROVE_COMP_CANCEL;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_CANCEL;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_CANCELLATION_APPROVE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_CANCELLATION_REFUSE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_CORRECT;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_FIRST_ACCEPT;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_FIRST_REFUSE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_REFUSE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.PURPOSE_SEND_UPDATE;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.VAL_ALIS;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.VAL_SATIS;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.VAL_STR_1;
import static tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants.VAL_STR_5;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.paging.HibernatePage;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundBsList;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Yatırım fonları işlemleri kapsamında yer alan "Yatırım Fonları Onay/İptal" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author buner
 * @version v1.0 30.09.2004, v1.1 27.10.2004
 */
public class YF12AU extends AuroraScreenUI {

	/**
	 * Yatırım Fonu Emirleri kapsamında Onay Bekleyen, Kabul Bekleyen, İlk Kabul/İlk Ret Bekleyen, İptal Emirleri kapsamında Ret Bekleyenler, Onay Bekleyenler statülerindeki kayıtları yapılan seçime
	 * göre ekrana getiren metot.
	 * 
	 * @param inBag Kullanıcı ve ekran fonksiyonu bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Ekrandan gelen fonksiyona göre sistemde kayıtlı olan yatırım fonu onay/iptal bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsListView Yatırım fonu bilgilerini içeren veritabanında yatırım fonu view'a karşılık gelen yatırım fonu tipindeki nesne.
	 * @see tr.com.mkk.ksp.accesscontrol.internal.MessageUtil#getById(SP) Düzeltmeye gönderilmiş olan kaydın mesaj id'si ile sistemdeki mesaj id'si ile kontrolünü sağlayan metot(servis ismi :
	 *      ACCESS_CONTROL_GET_MESSAGE)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) Ekrandan girilen kıymet bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedAddDef(SP) Ekrandan girilen ek tanım bilgisini sistemden çeken metot(servis ismi : SECURITIES_GET_ADDITIONAL_DEF)
	 * @see tr.com.mkk.ksp.account.internal.AccountUtil#getAccount(SP) İlgili üyeye ait ilgili hesaptaki bakiyeleri çeken metot(servis ismi : ACCOUNT_GET_ACCOUNT)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER).
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF12_TRANS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF12_TRANS_LIST)
	public static CSBag getTransferListYF12(CSBag inBag) throws CSException {
		
		CSBag outBag = new CSBag();
		
		try {
			Session session = HibernateUtil.getSession();
			
			int index = 0;
			int pageCount 		 = inBag.get("PAGE_COUNT").toInteger();
			int pageNumber 		 = inBag.get("PAGE_NUMBER").toInteger();
			String alisToplam    = inBag.get("ALIS_TOPLAM").toString();
			String satisToplam   = inBag.get("SATIS_TOPLAM").toString();
			String pageType 	 = inBag.get("OP_TYPE").toString();
			String pageLoad 	 = inBag.get("IS_PAGE_LOAD").toString();
			String orderType     = inBag.get(LBL_ORDER_TYPE).toString();
			String statueType    = inBag.get(LBL_STATUE_TYPE).toString();
			BigDecimal buyTotal  = BigDecimalFormatter.getInstance().deformatTRFormattedValue(alisToplam);
			BigDecimal sellTotal = BigDecimalFormatter.getInstance().deformatTRFormattedValue(satisToplam);

			int pageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MUTUALFUND_PAGE_SIZE", String.valueOf(KSPConstants.pageSize)).getKeyValue());
			
			boolean canExecuteQuery    = true;
			StringBuilder whereBuilder = new StringBuilder();
			StringBuilder fromBuilder  = new StringBuilder(" from MfundBsList as sc, IsinsMic as im ");

			String select  = " select sc ";
			String orderBy = " order by sc.valorDate ";
			
			if (orderType.equals(LBL_ONAY)) {
				if (statueType.equals(LBL_ONAY)) {
					whereBuilder.append(" where sc.iiMbrIdOid=:mbrOid  ");
					whereBuilder.append("   and sc.valorDate>=to_date(:today,'YYYYMMDD')  ");
					whereBuilder.append("   and sc.opStat=:opStat  ");
					whereBuilder.append("   and sc.orderType=:orderType    ");
					whereBuilder.append("   and sc.isinMicOid = im.objid   ");
				}
				else if (statueType.equals(LBL_ILK)) {
					whereBuilder.append(" where (sc.opStat=:opStat  or sc.opStat=:opStat1) ");
					whereBuilder.append("   and sc.orderType=:orderType ");
					whereBuilder.append("   and sc.valorDate>=to_date(:today,'YYYYMMDD')  ");
					whereBuilder.append("   and sc.isinMicOid = im.objid  ");
					whereBuilder.append("   and im.isin.mbrIdOid =:mbrOid ");
				}
				else if (statueType.equals(LBL_KABUL) || statueType.equals(LBL_RED)) {
					whereBuilder.append(" where sc.opStat=:opStat ");
					whereBuilder.append("   and sc.orderType=:orderType ");
					whereBuilder.append("   and sc.valorDate>=to_date(:today,'YYYYMMDD') ");
					whereBuilder.append("   and sc.isinMicOid = im.objid  ");
					whereBuilder.append("   and im.isin.mbrIdOid =:mbrOid ");
				}
				else if (statueType.equals(LBL_IPTALGIRIS)) {
					canExecuteQuery = false;
					buyTotal = new BigDecimal(0);
					sellTotal = new BigDecimal(0);
				}
			}
			else if (orderType.equals(LBL_IPTAL)) {
				
				if (statueType.equals(LBL_ONAY)) {
					whereBuilder.append(" where sc.iiMbrIdOid=:mbrOid ");
					whereBuilder.append("   and sc.opStat=:opStat ");
					whereBuilder.append("   and sc.isinMicOid = im.objid ");
				}
				else if (statueType.equals(LBL_ILK) || statueType.equals(LBL_KABUL) || statueType.equals(LBL_RED)) {
					canExecuteQuery = false;
					buyTotal = new BigDecimal(0);
					sellTotal = new BigDecimal(0);
				}
				else if (statueType.equals(LBL_IPTALGIRIS)) {
					whereBuilder.append(" where sc.iiMbrIdOid=:mbrOid ");
					whereBuilder.append("   and sc.opStat=:opStat ");
					whereBuilder.append("   and sc.valorDate>=to_date(:today,'YYYYMMDD') ");
					whereBuilder.append("   and sc.isinMicOid = im.objid ");
				}
			}
			
			if (canExecuteQuery) {
				String filterIsin = inBag.existsBagKey("FILTER_ISIN") ? inBag.get("FILTER_ISIN").toString() : "";
				if (StringUtils.isNotEmpty(filterIsin))
					whereBuilder.append(" and im.isin.isin like :isin ");

				String filterAccNo = inBag.existsBagKey("FILTER_ACC_NO") ? inBag.get("FILTER_ACC_NO").toString() : "";
				if (StringUtils.isNotEmpty(filterAccNo)) {
					fromBuilder.append(", AccsInMbr as aim ");
					
					whereBuilder.append(" and aim.account.objid = sc.invAccNoOid ");
					whereBuilder.append(" and aim.mbrAccNo like :accNo ");
				}

				String filterValorDate = inBag.existsBagKey("FILTER_VALOR_DATE") ? inBag.get("FILTER_VALOR_DATE").toString() : "";
				if (StringUtils.isNotEmpty(filterValorDate))
					whereBuilder.append(" and sc.valorDate = to_date(:valorDate, 'YYYYMMDD') ");

				String filterMbrId = inBag.existsBagKey("FILTER_MBR_ID") ? inBag.get("FILTER_MBR_ID").toString() : "";
				if (StringUtils.isNotEmpty(filterMbrId)) {
					fromBuilder.append(", Member mbr ");
					
					whereBuilder.append(" and sc.iiMbrIdOid = mbr.objid ");
					whereBuilder.append(" and mbr.mbrId like :mbrId ");
				}

				Query<?> query = session.createQuery(select + fromBuilder.toString() + whereBuilder.toString() + orderBy);
				String investorMember = CSSession.getSession().getSessionParameter(LBL_CORE_ORGANIZATION_ID).toString();

				if (StringUtils.isNotEmpty(filterIsin))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISIN, filterIsin + "%");

				if (StringUtils.isNotEmpty(filterAccNo))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ACC_NO, filterAccNo + "%");

				if (StringUtils.isNotEmpty(filterValorDate))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_VALOR_DATE, filterValorDate);

				if (StringUtils.isNotEmpty(filterMbrId))
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID, filterMbrId + "%");

				if (orderType.equals(LBL_ONAY)) {
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_OID   , MutualFundUtil.getMemberById(investorMember).getAsString(LBL_MBR_OID));
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ORDER_TYPE, KSPConstants.ORDER_TYPE_NEW_ENTER);
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_TODAY     , new MKKDateTime(true).toDateString());
					if (statueType.equals(LBL_ONAY)) {
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, KSPConstants.MF_ENTER);
					}
					else if (statueType.equals(LBL_ILK)) {
						query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.MF_APPROVE);
						query.setParameter(QUERY_PARAM_OP_STAT1, KSPConstants.MF_DUZELT);
					}
					else if (statueType.equals(LBL_KABUL)) {
						query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.MF_FIRST_ACCEPT);
					}
					else if (statueType.equals(LBL_RED)) {
						query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.MF_FIRST_REFUSE);
					}
				}
				else if (orderType.equals(LBL_IPTAL)) {
					query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_OID, MutualFundUtil.getMemberById(investorMember).getAsString(LBL_MBR_OID));
					if (statueType.equals(LBL_ONAY)) {
						query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.MF_APPROVE_COMP_CANCEL);
					}
					else if (statueType.equals(LBL_IPTALGIRIS)) {
						query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_TODAY, new MKKDateTime(true).toDateString());
						query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.MF_APPROVE);
					}
				}

				if ("FIRST".equals(pageType))
					pageNumber = 1;
				else if ("NEXT".equals(pageType) && pageNumber < pageCount)
					pageNumber = pageNumber + 1;
				else if ("PREV".equals(pageType) && 1 != pageNumber)
					pageNumber = pageNumber - 1;
				else if ("LAST".equals(pageType))
					pageNumber = pageCount;

				Page pageListResult = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, pageSize);

				if ("FIRST".equals(pageType)) {
					int totalPages = ((HibernatePage) pageListResult).getPageCount();
					if (totalPages > 0)
						pageCount = totalPages;
				}

				Page pageListResult1 = pageListResult;
				if ("LOAD".equals(pageLoad)) {
					List<?> list;
					int i = 1;
					buyTotal = new BigDecimal(0);
					sellTotal = new BigDecimal(0);

					do {
						if (i != 1)
							pageListResult1 = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, i, pageSize);

						list = pageListResult1.getContent();
						for (int j = 0; j < list.size(); j++) {
							MfundBsList record = (MfundBsList) list.get(j);
							if (record.getBsFlag().equals(B_FLAG)) {
								buyTotal = buyTotal.add(record.getAmount());
							}
							else {
								sellTotal = sellTotal.add(record.getAmount());
							}
						}
						i++;
					}
					while (i < pageCount + 1);

				}

				outBag.put("PAGE_COUNT" , pageCount);
				outBag.put("PAGE_NUMBER", pageNumber);

				List<?> list = pageListResult.getContent();
				for (int i = 0; i < list.size(); i++) {
					MfundBsList record = (MfundBsList) list.get(i);
					
					outBag.put(LBL_OTABLE, index, LBL_OBJ_ID, record.getObjid());
					
					if (record.getMsgIdOid() != null) {
						SP getMessageSP = new SP();
						getMessageSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
						getMessageSP.put(LBL_MESSAGE_OID, record.getMsgIdOid());
						getMessageSP = ServiceExecuter.execute(getMessageSP);
						
						outBag.put(LBL_OTABLE, index, LBL_MSG_NO, getMessageSP.getAsStringNotFound(LBL_MESSAGE_ID));
					}
					else
						outBag.put(LBL_OTABLE, index, LBL_MSG_NO, BLANK);

					outBag.put(LBL_OTABLE, index, LBL_ORDER_LC, record.getMsgSeqNo().toString());
					outBag.put(LBL_OTABLE, index, LBL_VALORDATE_LC, record.getValorDate());
					
					// IsinMics
					SP isinMicSP = MutualFundUtil.getDefinedIsinMicByOid(record.getIsinMicOid());
					outBag.put(LBL_OTABLE, index, LBL_ISIN, isinMicSP.getAsStringNotFound(LBL_ISIN));
					outBag.put(LBL_OTABLE, index, LBL_MIC , isinMicSP.getAsStringNotFound(LBL_MIC));

					// AddDefCode
					SP secAddDefSP = new SP();
					secAddDefSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
					secAddDefSP.put(LBL_ADD_DEF_OID, record.getAddDefCodeOid());
					secAddDefSP = ServiceExecuter.execute(secAddDefSP);
					outBag.put(LBL_OTABLE, index, LBL_SECADDDEF_LC, secAddDefSP.getAsStringNotFound(LBL_ADD_DEF_CODE));
					
					SP senderAccountSP = new SP();
					senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					senderAccountSP.put(LBL_OID, record.getInvAccNoOid());
					senderAccountSP = ServiceExecuter.execute(senderAccountSP);

					outBag.put(LBL_OTABLE, index, LBL_NUMBERTRANSFERED_LC, record.getAmount().toString());
					outBag.put(LBL_OTABLE, index, LBL_ORDER_STATE, record.getOpStat());
					outBag.put(LBL_OTABLE, index, LBL_SENDER_AK, MutualFundUtil.getMemberByOid(record.getIiMbrIdOid()).getAsString(LBL_MBR_ID));
					outBag.put(LBL_OTABLE, index, LBL_INV_ACCNO, senderAccountSP.getAsString(LBL_ACC_NO));
					outBag.put(LBL_OTABLE, index, LBL_COND_FREE, record.getCtransFlag());
					outBag.put(LBL_OTABLE, index, LBL_USER_CODE, MutualFundUtil.getMemberByOid(record.getIiMbrIdOid()).getAsString(LBL_MBR_ID));
					outBag.put(LBL_OTABLE, index, LBL_DESCRIPTION_LC, record.getOpStatComment());
					outBag.put(LBL_OTABLE, index, LBL_MBR_PROC_DATE, MKKDateTimeUtil.formatAsMKKDate(record.getMbrProcDate()));
					
					if (record.getBsFlag().equals(B_FLAG))
						outBag.put(LBL_OTABLE, index, LBL_PUR_TRA, VAL_ALIS);
					else
						outBag.put(LBL_OTABLE, index, LBL_PUR_TRA, VAL_SATIS);

					index++;
				}
			}

			outBag.put("ALIS_TOPLAM"    , BigDecimalFormatter.getInstance().getTRFormattedValue(buyTotal , 3));
			outBag.put("SATIS_TOPLAM"   , BigDecimalFormatter.getInstance().getTRFormattedValue(sellTotal, 3));
			outBag.put("MFUND_PAGE_SIZE", String.valueOf(pageSize));
			
			return outBag;
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return null;
	}

	/**
	 * Yatırım Fonu Emirleri kapsamında Onay Bekleyen, Kabul Bekleyen, İlk Kabul/İlk Ret Bekleyen, İptal Emirleri kapsamında Ret Bekleyenler, Onay Bekleyenler statülerindeki kayıtlarını ilgili sekmede
	 * bulunan fonsiyona göre seçilmiş olan kaydı işleme tabi tutan metot.
	 * 
	 * @param inBag Ekrandan seçilmiş olan fonksiyonun bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Ekran fonksiyonlarının kayıt üzerindeki, kayıdın işlemden sağlıklı geçip geçmediği bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @see tr.com.mkk.ksp.mutualfund.orm.MfundBsList Yatırım fonu bilgilerini içeren yatırım fonu nesnesi.
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getDefinedIsinMic(SP) İlgili kıymetin(ISIN MIC objid'si ile) sistemde tanımlı olan bilgilerini çeken metot(servis ismi :
	 *      SECURITIES_GET_DEFINED_ISIN_MIC)
	 * @see tr.com.mkk.ksp.securities.internal.SecuritiesUtil#getIsin(SP) ISIN bilgisi ile sistemden o ISIN'e ait bilgileri çeken metot(servis ismi : SECURITIES_GET_ISIN)
	 * @see tr.com.mkk.ksp.account.internal.MemberUtil#getMember(SP) Sistemde yer alan objid'si verilmiş üyeye ait bilgileri çağıran servisin çağırdığı class'ın metodu(servis ismi :
	 *      ACCOUNT_GET_MEMBER)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderApprove(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_APPROVE)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderCancel(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_CANCEL)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderCorrect(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_CORRECT)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderFirstAccept(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_FIRST_ACCEPT)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderFirstRefuse(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_FIRST_REFUSE)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderAccept(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_ACCEPT)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderRefuse(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_REFUSE)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderSendUpdate(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_SEND_UPDATE)
	 * @see tr.com.mkk.ksp.mutualfund.YF12#processOrderApproveCompCancel(SP) Yatırım Fonu giriş bilgilerini sisteme kaydeden metot(servis ismi : YF_APPROVE_COMP_CANCEL)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF12_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF12_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			if(!inBag.existsBagKey(LBL_BUTTON_LC))
				ExceptionHandler.throwCSException(ISLEM_TIPI_TANIMSIZ);
			
			if(!inBag.existsBagKey(LBL_ORDER_TYPE))
				ExceptionHandler.throwCSException(EMIR_TIPI_TANIMSIZ);
			
			if(!inBag.existsBagKey(LBL_STATUE_TYPE))
				ExceptionHandler.throwCSException(DURUM_TIPI_TANIMSIZ);

			String button     = inBag.get(LBL_BUTTON_LC).toString();
			String orderType  = inBag.get(LBL_ORDER_TYPE).toString();
			String statueType = inBag.get(LBL_STATUE_TYPE).toString();
			
			String purpose = "";
			MksServiceEnum serviceName = null;
			if (orderType.equals(LBL_ONAY)) {

				if (statueType.equals(LBL_ONAY)) {

					if (button.equals(LBL_ONAY)) {
						purpose = PURPOSE_APPROVE;
						serviceName = MksServiceEnum.YF_APPROVE;
					}
					else if (button.equals(LBL_IPTAL)) {
						purpose = PURPOSE_CANCEL;
						serviceName = MksServiceEnum.YF_CANCEL;
					}
					else if (button.equals(LBL_DUZELT)) {
						purpose = PURPOSE_CORRECT;
						serviceName = MksServiceEnum.YF_CORRECT;
					}
				}
				else if (statueType.equals(LBL_ILK)) {

					if (button.equals(LBL_ONAY)) {
						purpose = PURPOSE_FIRST_ACCEPT;
						serviceName = MksServiceEnum.YF_FIRST_ACCEPT;
					}
					else if (button.equals(LBL_RED)) {
						purpose = PURPOSE_FIRST_REFUSE;
						serviceName = MksServiceEnum.YF_FIRST_REFUSE;
					}
				}
				else if (statueType.equals(LBL_KABUL)) {

					if (button.equals(LBL_ONAY)) {
						purpose = PURPOSE_ACCEPT;
						serviceName = MksServiceEnum.YF_ACCEPT;
					}
					else if (button.equals(LBL_RED)) {
						purpose = PURPOSE_REFUSE;
					}
					else if (button.equals(LBL_DUZELT)) {
						purpose = PURPOSE_SEND_UPDATE;
						serviceName = MksServiceEnum.YF_SEND_UPDATE;
					}
				}
				else if (statueType.equals(LBL_RED)) {

					if (button.equals(LBL_RED)) {
						purpose = PURPOSE_REFUSE;
						serviceName = MksServiceEnum.YF_REFUSE;
					}
					else if (button.equals(LBL_DUZELT)) {
						purpose = PURPOSE_SEND_UPDATE;
						serviceName = MksServiceEnum.YF_SEND_UPDATE;
					}
				}
			}
			else if (orderType.equals(LBL_IPTAL)) {
				if (statueType.equals(LBL_ONAY)) {
					if (button.equals(LBL_ONAY)) {
						purpose = PURPOSE_CANCELLATION_APPROVE;
						serviceName = MksServiceEnum.YF_APPROVE_CANCELLATION;
					}
					else if (button.equals(LBL_RED)) {
						purpose = PURPOSE_CANCELLATION_REFUSE;
						serviceName = MksServiceEnum.YF_REFUSE_CANCELLATION;
					}
				}
				else if (statueType.equals(LBL_IPTALGIRIS) && button.equals(LBL_IPTAL)) {
					purpose = PURPOSE_APPROVE_COMP_CANCEL;
					serviceName = MksServiceEnum.YF_APPROVE_COMP_CANCEL;
				}
			}

			SP messageSP = createMessage(inBag, KSPConstants.YATIRIM_FONU, purpose);
			
			SP serviceSP = new SP();
			serviceSP.putAll(messageSP);
			serviceSP.put(LBL_PAGE_LC, inBag.get(LBL_PAGE_LC).toString());
			serviceSP.put(LBL_ALL_LC , inBag.get(LBL_ALL_LC).toString());
			
			SP orderResultSP = new SP();
			int orderIndex = 1;
			
			if (serviceName == null) {
				MkkLogger.log(MkkLevel.INFO, "serviceName is null !!");
			}
			else {
				for (int i = 0; i < inBag.getSize(LBL_ITABLE); i++) {
					if (inBag.get(LBL_ITABLE, i, LBL_CHOOSE_LC).toString().equals(VAL_STR_1) && !inBag.get(LBL_ITABLE, i, LBL_MSG_NO).toString().equals("")) {
						
						serviceSP.put(LBL_MSG_NO        , inBag.get(LBL_ITABLE, i, LBL_MSG_NO).toString());
						serviceSP.put(LBL_ORDER_NO      , inBag.get(LBL_ITABLE, i, LBL_ORDER_LC).toString());
						serviceSP.put(LBL_DESCRIPTION_LC, inBag.get(LBL_ITABLE, i, LBL_DESCRIPTION_LC).toString());
						serviceSP.put(LBL_SENDER        , messageSP.getAsString(LBL_SENDER));
						serviceSP.put(LBL_TYPE          , messageSP.getAsString(LBL_TYPE));
						serviceSP.put(LBL_PURPOSE       , messageSP.getAsString(LBL_PURPOSE));
						serviceSP.put(LBL_ORDER_INDEX   , orderIndex);
						serviceSP.put(LBL_STATUE_TYPE   , statueType);
						
						serviceSP.setServiceName(serviceName);
						
						try {
							ServiceExecuter.executeInNewTx(serviceSP);
							
							orderResultSP.put(LBL_LIST, orderIndex, LBL_ERROR_CODE, ErrorConstants._0000_errorCode);
							orderResultSP.put(LBL_LIST, orderIndex, LBL_ERROR_DETAILS, "Mesajınız sisteme iletilmiştir.");
							orderResultSP.put(LBL_LIST, orderIndex, LBL_MESSAGE_ID, inBag.get(LBL_ITABLE, i, LBL_MSG_NO).toString());
							orderResultSP.put(LBL_LIST, orderIndex, LBL_ORDER_NO  , inBag.get(LBL_ITABLE, i, LBL_ORDER_LC).toString());
						}
						catch (KSPException e) {
							orderResultSP.put(LBL_LIST, orderIndex, LBL_ERROR_CODE   , e.getCode());
							orderResultSP.put(LBL_LIST, orderIndex, LBL_ERROR_DETAILS, e.getMessage());
							orderResultSP.put(LBL_LIST, orderIndex, LBL_MESSAGE_ID   , inBag.get(LBL_ITABLE, i, LBL_MSG_NO).toString());
							orderResultSP.put(LBL_LIST, orderIndex, LBL_ORDER_NO     , inBag.get(LBL_ITABLE, i, LBL_ORDER_LC).toString());
							
							String relatedMessage = inBag.get(LBL_ITABLE, i, LBL_MSG_NO).toString();
							BigDecimal orderNo    = new BigDecimal(inBag.get(LBL_ITABLE, i, LBL_ORDER_LC).toString());
							MfundBsList mfList    = MutualFundUtil.getMutualFundInformation(relatedMessage, orderNo);
							
							SP isinSP = MutualFundUtil.getIsinSPByIsinMicOid(mfList.getIsinMicOid());
							String issuerMemberOid = MutualFundUtil.getMemberByOid(isinSP.getAsString(LBL_MBR_ID_OID)).getAsString(LBL_MBR_ID);
							
							SP notifSP = new SP(serviceSP);
							notifSP.put(LBL_ISSUER_MEMBER , issuerMemberOid);
							notifSP.put(LBL_BUYSELL_MEMBER, MutualFundUtil.getMemberByOid(mfList.getIiMbrIdOid()).getAsString(LBL_MBR_ID));
							notifSP.put(LBL_ORDER_INDEX   , orderIndex);
							notifSP.put(LBL_ERROR_CODE    , e.getCode());
							notifSP.put(LBL_ERROR_DETAILS , e.getMessage());
							notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
							try {
								ServiceExecuter.executeInNewTx(notifSP);
							}
							catch (KSPException e1) {
								MkkLogger.log(MkkLevel.WARN, "Exception occured while making notification !", e1);
							}
						}
						
						orderIndex++;
					}
				}
			}
			
			if (orderIndex == 1)
				ExceptionHandler.throwCSException(HERHANGI_BIR_KAYIT_SECMEDINIZ);

			StringBuilder messageBuilder = new StringBuilder();
			messageBuilder.append(" Mesajınız " + messageSP.getAsString(LBL_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir.\n");
			
			for (int j = 1; j < orderResultSP.getSize(LBL_LIST); j++) {
				String errorCode   = orderResultSP.getAsString(LBL_LIST, j, LBL_ERROR_CODE);
				String errorDetail = orderResultSP.getAsString(LBL_LIST, j, LBL_ERROR_DETAILS);
				
				String orderResultStr = String.format("%d. emrin sonucu: Mesaj No: %s   Emir No: %s   Sonuç: %s%n", 
						j, 
						orderResultSP.getAsString(LBL_LIST, j, LBL_MESSAGE_ID),
				        orderResultSP.getAsString(LBL_LIST, j, LBL_ORDER_NO),
				        !errorCode.equals(ErrorConstants._0000_errorCode) ? errorDetail : "Mesajınız sisteme iletilmiştir.");

				messageBuilder.append(orderResultStr);
			}

			outBag.put(LBL_PAGE_LC, serviceSP.get(LBL_PAGE_LC).toString());
			outBag.put(LBL_ALL_LC , serviceSP.get(LBL_ALL_LC).toString());
			outBag.put(LBL_FARK_LC, VAL_STR_5);
			
			createScreenMessage(outBag, messageBuilder.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}