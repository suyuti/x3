package tr.com.mkk.ksp.unknownshare.presentation.aurora;


import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADCR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVAL_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVAL_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAKIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFT_QUERY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFT_SORGU_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MARKET_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORD_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYING_ORGANIZATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_RECEIPT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PL_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIPT_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_FEE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_FEE_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALES_FORM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECURITY_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHARE_TRANS_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHARE_VAR_KAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE_DEKONT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_CHOOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.type.StringType;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.common.paging.HibernatePage;
import tr.com.mkk.ksp.common.paging.Page;
import tr.com.mkk.ksp.common.paging.PageFactory;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTransReceipt;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Kıymet Dönüşümlerinin Bakımı" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP14YAU extends AuroraScreenUI {

	private static final String EXCEPTION_NOTIF_KEY_NO_ISIN_MIC_ABOUT_RELATED_ORDER = "İlgili emire ilişkin ISIN MIC bulunamadı";
	private static final String EXCEPTION_NOTIF_KEY_ANY_RECORD_MUST_BE_SELECTED = "Herhangi bir kayıt seçilmiş olmalıdır.";
	private static final String PARAM_KEY_ORDER = "Order";
	private static final String EXCEPTION_NOTIF_KEY_CANT_TRANSFORM_WITH_USBL = " Alt hesap bilgisi USBL ise dönüşüm yapılamaz. ";
	private static final String EXCEPTION_NOTIF_KEY_ORDER_RECORDED_SUCCESFULLY = "Emir sisteme başarı ile kaydedilmiştir.";

	private static String[] suitSubAccs = { KSPConstants.SERBEST, KSPConstants.HAPIS_HESABI, KSPConstants.TAV,
	        KSPConstants.TRANSFER_EDILECEK_KIYMETLER,
	        KSPConstants.YATIRIMCI_BLOKAJ, KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ALT_HESABI,
	        KSPConstants.ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI,
	        KSPConstants.SARTLI_VIRMAN_BLOKAJ, KSPConstants.ITFA_BLOKAJ, KSPConstants.SERBEST_TEMERRUT_ALT_HESABI, KSPConstants.OPPOSE_ALT_HESABI };

	/**
	 * Onay/İptal için gönderilmiş Kıymet Dönüşümlerinin Bakımı bilgilerini ekrana getiren metot.
	 * 
	 * @param inBag Kullanıcı bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/İptal bekleyen Kıymet Dönüşümlerinin Bakımı bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */

	@SuppressWarnings({ "unchecked" })
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP14_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP14_DETAIL)
	public static CSBag getBP14Detail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			String opType = inBag.get("OP_TYPE").toString();
			int pageNumber = inBag.get("PAGE_NUMBER").toInteger();
			int pageCount = inBag.get("PAGE_COUNT").toInteger();
			int pageSize = KSPConstants.pageSize;
			String selectedMbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
			String isinMicOid = "";
			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select adt from AddDefCodeTrans adt ");
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_EFT_SORGU_NO).toString()))
				sqlStr.append(", AddDefCodeTransReceipt adtr  ");

			if (!(inBag.get(PARAM_KEY_MARKET_TYPE).toString().equals("") || inBag.get(PARAM_KEY_MARKET_TYPE) == null))
				sqlStr.append(", Isin i, IsinsMic im ");

			sqlStr.append(" where  ");
			if (!(inBag.get(PARAM_KEY_MARKET_TYPE).toString().equals("") || inBag.get(PARAM_KEY_MARKET_TYPE) == null)) {
				sqlStr.append( " im.objid = adt.isinMicOid and im.isin.objid = i.objid and i.regFeeType =:marketType and adt.opStat =:opStat and adt.recordStatus=:recordStatus");
			}
			else {
				sqlStr.append( " adt.opStat =:opStat and adt.recordStatus=:recordStatus ");
			}
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_EFT_SORGU_NO).toString()))
				sqlStr.append(" and adtr.addDefCodeOid = adt.objid  and  adtr.eftQueryNo = :eftQueryNo ");

			if (!(inBag.get(PARAM_KEY_MBR_ID).toString().equals("") || inBag.get(PARAM_KEY_MBR_ID) == null)) 
				sqlStr.append(" and adt.mbrIdOid=:mbrIdOid");
			
			if (!(inBag.get(PARAM_KEY_ACC_NO).toString().equals("") || inBag.get(PARAM_KEY_ACC_NO) == null)) 
				sqlStr.append(" and adt.invAccIdOid =:accIdOid");
			
			if (!(inBag.get(PARAM_KEY_APP_DATE).toString().equals("") || inBag.get(PARAM_KEY_APP_DATE) == null)) 
				sqlStr.append( " and adt.akTransfAppDate =TO_DATE( :appDate , 'YYYYMMDD')");
			
			if (!(inBag.get(PARAM_KEY_ISIN).toString().equals("") || inBag.get(PARAM_KEY_ISIN) == null)) {
				sqlStr.append(" and adt.isinMicOid =:isinMicOid");
				SP tempSP = new SP();
				tempSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSP.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
				tempSP.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC).toString());
				isinMicOid = ServiceExecuter.execute(tempSP).getAsString(PARAM_KEY_ISIN_MIC_OID);
		}
			
			Query< AddDefCodeTrans> query = session.createQuery(sqlStr.toString());
			if (!(inBag.get(PARAM_KEY_MBR_ID).toString().equals("") || inBag.get(PARAM_KEY_MBR_ID) == null)) 
				query.setParameter("mbrIdOid", UnknownShareUtil.getMemberById(selectedMbrId, KSPConstants.SENDER).getAsString("MBR_OID"));
			
			if (!(inBag.get(PARAM_KEY_ACC_NO).toString().equals("") || inBag.get(PARAM_KEY_ACC_NO) == null)) 
				query.setParameter("accIdOid", UnknownShareUtil.getAccountById(selectedMbrId, inBag.get(PARAM_KEY_ACC_NO).toString()).getAsString("ACC_OID"));
			
			if (!(inBag.get(PARAM_KEY_ISIN).toString().equals("") || inBag.get(PARAM_KEY_ISIN) == null
			        || inBag.get(PARAM_KEY_MIC).toString().equals("") || inBag.get(PARAM_KEY_MIC) == null)) 
				query.setParameter("isinMicOid", isinMicOid);
			
			if (!(inBag.get(PARAM_KEY_APP_DATE).toString().equals("") || inBag.get(PARAM_KEY_APP_DATE) == null)) 
				query.setParameter("appDate", inBag.get(PARAM_KEY_APP_DATE).toString());
			
			if (!(inBag.get(PARAM_KEY_MARKET_TYPE).toString().equals("") || inBag.get(PARAM_KEY_MARKET_TYPE) == null)) 
				query.setParameter("marketType", inBag.get(PARAM_KEY_MARKET_TYPE).toString());
			
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_EFT_SORGU_NO).toString()))
				query.setParameter("eftQueryNo", inBag.get(PARAM_KEY_EFT_SORGU_NO).toString());

			query.setParameter("opStat", inBag.get(PARAM_KEY_OP_STAT).toString());
			query.setParameter("recordStatus", KSPConstants.STATUS_ACTIVE);

			if (UnknownShareConstants.firstPage.equals(opType))
				pageNumber = 1;
			else if (UnknownShareConstants.nextPage.equals(opType) && pageNumber < pageCount)
				pageNumber = pageNumber + 1;
			else if (UnknownShareConstants.prevPage.equals(opType) && 1 != pageNumber)
				pageNumber = pageNumber - 1;
			else if (UnknownShareConstants.lastPage.equals(opType))
				pageNumber = pageCount;
			outBag.put("PAGE_NUMBER", pageNumber);
		
			Page page = PageFactory.getFactory(PageFactory.FACTORY_TYPE_HIBERNATE).createPage(query, pageNumber, pageSize);
			if (UnknownShareConstants.firstPage.equals(opType)) {
				int totalPages = ((HibernatePage) page).getPageCount();
				if (totalPages == 0)
					pageCount = 1;
				
				if (totalPages > 0)
					pageCount = totalPages;
			}
			outBag.put("PAGE_COUNT", pageCount);
			List<?> list = page.getContent();
			SP regSP = new SP();
			int index = 0;
			for (int i = 0; i < list.size(); i++) {
				try {
					AddDefCodeTrans addDefTrans = (AddDefCodeTrans) list.get(i);
					Message message = session.get(Message.class, addDefTrans.getMsgIdOid());
					SP spIsisnMic = UnknownShareUtil.getSecurityByOid(addDefTrans.getIsinMicOid());
					MsgFunction msgFunction = CacheHelper.getCacheByOid(message.getMsgFunctionOid(), MsgFunction.class);
					if (!UnknownShareConstants.PURPOSE_BP30_NEW_SEC_TRANSF_REQUEST_CSV.equals(msgFunction.getMsgFunction()))
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_INST_CODE, addDefTrans.getTalimatKodu() == null ? "" : addDefTrans.getTalimatKodu());
					else
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_INST_CODE, "");

					String accIdOid = ((addDefTrans.getInvAccIdOid() != null) ? addDefTrans.getInvAccIdOid() : "");
					String subAccIdOid = ((addDefTrans.getInvSubAccIdOid() != null) ? addDefTrans.getInvSubAccIdOid() : "");
					String accNo = "";
					if (!accIdOid.equals("") && addDefTrans.getMbrIdOid() != null && !addDefTrans.getMbrIdOid().equals("")) {
						accNo = UnknownShareUtil.getAccountByOid(accIdOid).getAsString(PARAM_KEY_ACC_NO);
					}
					else {
						accNo = accIdOid;
					}
					String subAccNo = "";
					if (!subAccIdOid.equals("")) {
						subAccNo = UnknownShareUtil.getSubAccountFromOid(subAccIdOid).getAsString(QUERY_PARAM_SUB_ACC_CODE);
					}
					if (addDefTrans.getIsinMicOid() != null) {
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_ISIN, UnknownShareUtil.getSecurityByOid(addDefTrans.getIsinMicOid()).getAsString(PARAM_KEY_ISIN));
					}
					else {
						ExceptionHandler.throwCSException(EXCEPTION_NOTIF_KEY_NO_ISIN_MIC_ABOUT_RELATED_ORDER);
					}
					if (addDefTrans.getOldIsinMicOid() != null) {
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_OLD_ISIN, UnknownShareUtil.getSecurityByOid(addDefTrans.getOldIsinMicOid()).getAsString(PARAM_KEY_ISIN));
					}
					else {
						ExceptionHandler.throwCSException(EXCEPTION_NOTIF_KEY_NO_ISIN_MIC_ABOUT_RELATED_ORDER);
					}
					String secAddDef = ((addDefTrans.getAddDefOid() != null) ? addDefTrans.getAddDefOid() : "");
					String oldAddDef = ((addDefTrans.getOldAddDefOid() != null) ? addDefTrans.getOldAddDefOid() : "");
					String addDefCode = "";
					if (!secAddDef.equals("")) {
						addDefCode = UnknownShareUtil.getSecAddDefByOid(secAddDef).get(PARAM_KEY_ADD_DEF_CODE).toString();
					}
					String regOid = ((addDefTrans.getRegNoIdOid() != null) ? addDefTrans.getRegNoIdOid() : "");
					if (!regOid.equals("")) {

						regSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
						regSP.put("OID", regOid);
						regSP.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
						regSP = ServiceExecuter.execute(regSP);
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_REG_NO, regSP.getAsString(PARAM_KEY_REG_NO));
						String nameTitle = "";
						if (regSP.existsAndNotBlank(PARAM_KEY_FIRST_NAME) && regSP.existsAndNotBlank(PARAM_KEY_LAST_NAME))
							nameTitle = regSP.getAsString(PARAM_KEY_FIRST_NAME) + " " + regSP.getAsString(PARAM_KEY_LAST_NAME);
						else if (regSP.existsAndNotBlank(PARAM_KEY_TITLE))
							nameTitle = regSP.getAsString(PARAM_KEY_TITLE);

						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_NAME_TITLE, nameTitle);
					}
					else {
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_NAME_TITLE, "");
					}
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_ADD_DEF, addDefCode);
					String oldAddDefCode = "";
					if (!oldAddDef.equals("")) {
						oldAddDefCode = UnknownShareUtil.getSecAddDefByOid(oldAddDef).get(PARAM_KEY_ADD_DEF_CODE).toString();
					}
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_OLD_ADD_DEF, oldAddDefCode);
					String mbrOid = ((addDefTrans.getMbrIdOid() != null) ? addDefTrans.getMbrIdOid() : "");
					String mbrId = "";
					if (!mbrOid.equals("")) {
						mbrId = UnknownShareUtil.getMemberByOid(mbrOid).getAsString(PARAM_KEY_MBR_ID);
					}
					String msgOid = ((addDefTrans.getMsgIdOid() != null) ? addDefTrans.getMsgIdOid() : "");
					BigDecimal msgSeqNo = ((addDefTrans.getMsgSeqNo() != null) ? addDefTrans.getMsgSeqNo() : BigDecimal.valueOf(1));
					String msgId = "";
					if (!msgOid.equals("")) {
						msgId = UnknownShareUtil.getMessageByOid(msgOid).getAsString(PARAM_KEY_MESSAGE_ID);
					}
					String mic = spIsisnMic.getAsString(PARAM_KEY_MIC);
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_TRANS_DATE, addDefTrans.getTransformDate());
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_PL_LIST_OID, addDefTrans.getPlListOid());
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_ISR_MBR_ID, mbrId);
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_INV_ACC_NO, accNo);
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_INV_SUB_ACC_NO, subAccNo);
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_MSG_NO, msgId);
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_ORDER, msgSeqNo.toString());
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_SHARE_TRANS_REF, addDefTrans.getRefNo().toString());
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_AMOUNT, ((addDefTrans.getAmount() != null) ? addDefTrans.getAmount().toString() : ""));
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_MIC, mic);
					regSP.clear();
					String rhnaInvOid = ((addDefTrans.getRhnaInvOid() != null) ? addDefTrans.getRhnaInvOid() : "");
					if (!"".equals(rhnaInvOid)) {
						String nameTitle = "";
						regSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
						regSP.put("OID", rhnaInvOid);
						regSP.put(PARAM_KEY_INV_STAT, "");
						regSP = ServiceExecuter.execute(regSP);
						outBag.put(PARAM_KEY_OTABLE, index, "RHNA_REG_NO", regSP.existsKey(PARAM_KEY_REG_NO) ? regSP.getAsString(PARAM_KEY_REG_NO) : "");
						if (null != regSP.getAsString(PARAM_KEY_FIRST_NAME) && null != regSP.getAsString(PARAM_KEY_LAST_NAME))
							nameTitle = regSP.getAsString(PARAM_KEY_FIRST_NAME) + " " + regSP.getAsString(PARAM_KEY_LAST_NAME);
						if (null != regSP.getAsString(PARAM_KEY_TITLE))
							nameTitle = regSP.getAsString(PARAM_KEY_TITLE);
						outBag.put(PARAM_KEY_OTABLE, index, "RHNA_NAME_TITLE", nameTitle);
					}
					regSP.clear();
					if (addDefTrans.getAkTransfAppDate() != null)
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_APPROVAL_DATE, addDefTrans.getAkTransfAppDate());
					else
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_APPROVAL_DATE, "");

					if (addDefTrans.getAkTransfAppDate() != null)
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_APPROVAL_TIME, addDefTrans.getAkTransfAppTime());
					else
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_APPROVAL_TIME, "");
					
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_SALES_FORM, Tools.defaultIfEmpty(addDefTrans.getSalesForm(), "").equals("Y") ? "EVET" : "");
					
					SP secPriceSP = new SP();
					secPriceSP.setServiceName(MksServiceEnum.SECURITIES_GET_CLOSEST_NONZERO_SECURITY_PRICE)
					        .put(PARAM_KEY_ISIN_MIC_OID, addDefTrans.getIsinMicOid())
					        .put("AK_ONAY_TARIHI",
					                StringUtils.isNotBlank(addDefTrans.getAkTransfAppDate()) ? MKKDateTimeUtil.addDays(new MKKDateTime(addDefTrans.getAkTransfAppDate()), -1).toString() : "");
					secPriceSP = ServiceExecuter.execute(secPriceSP);
					
					String securityPrice = secPriceSP.existsKey(PARAM_KEY_SECURITY_PRICE) && null != secPriceSP.getAsString(PARAM_KEY_SECURITY_PRICE)
					        ? secPriceSP.getAsString(PARAM_KEY_SECURITY_PRICE)
					        : "";

					BigDecimal regFee = StringUtils.equals(inBag.get(PARAM_KEY_OP_STAT).toString(), "GR") ? new BigDecimal(0) : addDefTrans.getRegPrice();

					if (StringUtils.equals(inBag.get(PARAM_KEY_OP_STAT).toString(), "GR")) {
						if (!"".equals(securityPrice)) {
							if (StringUtils.equals(spIsisnMic.getAsString(PARAM_KEY_REG_FEE_TYPE), "SIP") || StringUtils.equals(spIsisnMic.getAsString(PARAM_KEY_REG_FEE_TYPE), "HAS")) {
								outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_REG_FEE, "0.00");
							}
							else {
								BigDecimal secPrice = new BigDecimal(securityPrice);
								regFee = secPrice.multiply(addDefTrans.getAmount())
								        .subtract(addDefTrans.getAmount())
								        .multiply(new BigDecimal(2))
								        .divide(new BigDecimal(1000), 2, RoundingMode.HALF_UP);

								if (regFee.compareTo(BigDecimal.ZERO) < 0)
									outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_REG_FEE, "0.00");
								else
									outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_REG_FEE, regFee.toString());
							}

						}
						else {
							outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_REG_FEE, "0.00");

						}
					}
					else {
						outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_REG_FEE, String.valueOf(regFee));
					}

					outBag.put(PARAM_KEY_OTABLE, index, "CONTROL", (regFee.subtract(getReceiptPrice(addDefTrans.getRefNo()))).toString());

					// -------------------------------------------------------------------------------------------------------
					// Toptan Satışlar Pazarı işlemi Satış Kısıtı(DEBIT_CONSTR)
					// alanından elde edilir. Bu alan Y veya N ise
					// toptan satışlar pazarı işlemidir. Alan boşsa toptan satışlar
					// pazarı işlemi değildir.
					// -------------------------------------------------------------------------------------------------------
					String isTSP = StringUtils.isEmpty(addDefTrans.getDebitConstraint()) ? "0" : "1";
					outBag.put(PARAM_KEY_OTABLE, index, "IS_TSP", isTSP);
					String dbtConstr = StringUtils.isEmpty(addDefTrans.getDebitConstraint()) ? null : addDefTrans.getDebitConstraint();
					outBag.put(PARAM_KEY_OTABLE, index, "DBT_CONSTR", dbtConstr);
					
					outBag.put(PARAM_KEY_OTABLE, index, PARAM_KEY_DESCRIPTION, addDefTrans.getDescription());
					
					index++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Güncelleme için gönderilmiş Kıymet Dönüşümlerinin Bakımı bilgilerini ekrana getiren metot.
	 * 
	 * @param inBag Güncellenecek olan Kıymet Dönüşümlerinin Bakımı referans bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Güncellenmek üzere değiştirilmiş olan Kıymet Dönüşümlerinin Bakımı bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP14_SEC_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP14_SEC_DETAIL)
	public static CSBag getBP14SecurityDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			Session session = HibernateUtil.getSession();
	
			Query<AddDefCodeTrans> query = session.createQuery("select sc from AddDefCodeTrans as sc where sc.refNo=:ref_no");
			String refNo = inBag.get(PARAM_KEY_REF_NO).toString();
			query.setParameter("ref_no", refNo, StringType.INSTANCE);
			List<AddDefCodeTrans> adtrList = query.list();
		
			if (!adtrList.isEmpty()) {
				for (AddDefCodeTrans adtrItem : adtrList) {
					String accIdOid = adtrItem.getInvAccIdOid();
					String subAccIdOid = adtrItem.getInvSubAccIdOid();
					String accNo = "";
					if (accIdOid != null && !accIdOid.equals("") && adtrItem.getMbrIdOid() != null && !adtrItem.getMbrIdOid().equals("")) 
						accNo = UnknownShareUtil.getAccountByOid(accIdOid).getAsString(PARAM_KEY_ACC_NO);					
					else 
						accNo = accIdOid;
					
					String subAccNo = "";
					if (subAccIdOid != null && !subAccIdOid.equals("")) 
						subAccNo = UnknownShareUtil.getSubAccountFromOid(subAccIdOid).getAsString(QUERY_PARAM_SUB_ACC_CODE);
					
					if (adtrItem.getIsinMicOid() != null) {
						outBag.put(PARAM_KEY_ISIN, UnknownShareUtil.getSecurityByOid(adtrItem.getIsinMicOid()).getAsString(PARAM_KEY_ISIN));
						outBag.put(PARAM_KEY_MIC, UnknownShareUtil.getSecurityByOid(adtrItem.getIsinMicOid()).getAsString(PARAM_KEY_MIC));
					}
					else 
						ExceptionHandler.throwCSException(EXCEPTION_NOTIF_KEY_NO_ISIN_MIC_ABOUT_RELATED_ORDER);
										
					if (adtrItem.getOldIsinMicOid() != null) 
						outBag.put(PARAM_KEY_OLD_ISIN, UnknownShareUtil.getSecurityByOid(adtrItem.getOldIsinMicOid()).getAsString(PARAM_KEY_ISIN));					
					else 
						ExceptionHandler.throwCSException(EXCEPTION_NOTIF_KEY_NO_ISIN_MIC_ABOUT_RELATED_ORDER);
					
					
					String secAddDef = adtrItem.getAddDefOid();
					String oldAddDef = adtrItem.getOldAddDefOid();
					if (secAddDef != null && !secAddDef.equals("")) 
						outBag.put(PARAM_KEY_ADD_DEF, UnknownShareUtil.getSecAddDefByOid(secAddDef).get(PARAM_KEY_ADD_DEF_CODE).toString());
					
					if (oldAddDef != null && !oldAddDef.equals("")) 
						outBag.put(PARAM_KEY_OLD_ADD_DEF, UnknownShareUtil.getSecAddDefByOid(oldAddDef).get(PARAM_KEY_ADD_DEF_CODE).toString());
					
					String mbrOid = adtrItem.getMbrIdOid();
					String mbrId = "";
					if (mbrOid != null && !mbrOid.equals("")) 
						mbrId = UnknownShareUtil.getMemberByOid(mbrOid).getAsString(PARAM_KEY_MBR_ID);
					
					UnknownShareUtil.getMessageByOid(adtrItem.getMsgIdOid()).getAsString(PARAM_KEY_MESSAGE_ID);
					outBag.put(PARAM_KEY_ISR_MBR_ID, mbrId);
					outBag.put(PARAM_KEY_INV_ACC_NO, accNo);
					outBag.put(PARAM_KEY_INV_SUB_ACC_NO, subAccNo);
					outBag.put(PARAM_KEY_AMOUNT, ((adtrItem.getAmount() != null) ? adtrItem.getAmount().toString() : ""));
					outBag.put(PARAM_KEY_TRANS_DATE, adtrItem.getTransformDate());
					outBag.put(PARAM_KEY_MESSAGE_OID, adtrItem.getMsgIdOid());
					outBag.put(PARAM_KEY_ORD_NO, adtrItem.getMsgSeqNo().toString());
					outBag.put(PARAM_KEY_INST_CODE, adtrItem.getTalimatKodu());
				}
				return outBag;

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	/**
	 * Kıymet Dönüşümlerinin Bakımı bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan girilmiş olan Kıymet Dönüşümlerinin Bakımı bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Sisteme kaydedilecek olan kaydın kaydedilme durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 * @throws CSException
	 */
	public static void validate(CSBag inBag) throws CSException {
		if (inBag.get(PARAM_KEY_MIC).toString().equals(""))
			ExceptionHandler.throwCSException("MIC alnını girmelisiniz.");
		else if (inBag.get(PARAM_KEY_OLD_ISIN).toString().equals(""))
			ExceptionHandler.throwCSException("Eski ISIN'ı alnını girmelisiniz.");
		else if (inBag.get(PARAM_KEY_ISIN).toString().equals(""))
			ExceptionHandler.throwCSException("Yeni ISIN'ı alnını girmelisiniz.");

		if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString()) && inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString().equals(KSPConstants.ELUS_BLOKE_ALT_HESABI)) {
			ExceptionHandler.throwCSException(ErrorConstants.US96_errorCode + EXCEPTION_NOTIF_KEY_CANT_TRANSFORM_WITH_USBL);
		}
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP14_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spin = new SP();
		int orderIndex = 1;

		try {
			validate(inBag);

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP14, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			spin.put("MSG_SDR_REF", inBag.get("MSG_SDR_REF").toString());
			spin.put(PARAM_KEY_TRANS_DATE, inBag.get(PARAM_KEY_TRANS_DATE).toString());
			spin.put(PARAM_KEY_OLD_ISIN, inBag.get(PARAM_KEY_OLD_ISIN).toString());
			spin.put(PARAM_KEY_OLD_ADD_DEF, inBag.get(PARAM_KEY_OLD_ADD_DEF).toString());
			spin.put(PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_MBR_ID).toString());
			spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
			spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC).toString());
			spin.put(PARAM_KEY_ADD_DEF, inBag.get(PARAM_KEY_ADD_DEF).toString());
			spin.put(PARAM_KEY_INV_ACC_NO, inBag.get(PARAM_KEY_INV_ACC_NO).toString());
			spin.put(PARAM_KEY_INV_SUB_ACC_NO, inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString());
			spin.put(PARAM_KEY_INST_CODE, inBag.get(PARAM_KEY_INST_CODE).toString());
			spin.put(PARAM_KEY_ORDER_NO, orderIndex);
			spin.setServiceName(MksServiceEnum.BP14_NEW);

			if (KSPConstants.REHIN_ALINAN_KIYMETLER.equals(inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString())
			        || KSPConstants.REHIN_VERILEN_KIYMETLER.equals(inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString())) {
				for (int i = 0; i < inBag.getSize(PARAM_KEY_PL_TABLE); i++) {
					if (inBag.get(PARAM_KEY_PL_TABLE, i, PARAM_KEY_SELECT).toString().equals("1")) {
						spin.put(PARAM_KEY_ORDER_NO, orderIndex);
						spin.put(PARAM_KEY_AMOUNT, inBag.get(PARAM_KEY_PL_TABLE, i, "TRANS_AMOUNT").toString());
						spin.put(PARAM_KEY_PL_LIST_OID, inBag.get(PARAM_KEY_PL_TABLE, i, PARAM_KEY_PL_LIST_OID).toString());
						ServiceExecuter.execute(spin);
						orderIndex++;
					}
				}
			}
			else {
				spin.put(PARAM_KEY_AMOUNT, inBag.get(PARAM_KEY_AMOUNT).toString());
				ServiceExecuter.execute(spin);
			}

			outBag.put("ERROR_ID", ErrorConstants._0000_errorCode);

			createSuccessScreenMessage(outBag, spin.getAsString(PARAM_KEY_MESSAGE_ID));

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Kıymet Dönüşümlerinin Bakımı bilgileri onay/iptal ve güncelleme emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden onay/iptal veya güncelleme işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/iptal veya güncelleme durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP14Y_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP14Y_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		String purpose = "";
		SP orderResult = new SP();
		int orderIndex = 1;

		try {
			String button = inBag.get("button").toString();
			if (StringUtils.isEmpty(button))
				ExceptionHandler.throwCSException("ORDER Tipi tanımsız");

			if (button.equals("GUNCELLE")) {
				purpose = UnknownShareConstants.PURPOSE_UPDATE_BP14;
			}
			else if (button.equals("IPTAL")) {
				purpose = UnknownShareConstants.PURPOSE_CANCEL_BP14;
			}
			else if (button.equals("ONAY")) {
				purpose = UnknownShareConstants.PURPOSE_APPROVE_BP14;
			}
			else if (button.equals("GUNCELLE_ONAY")) {
				purpose = UnknownShareConstants.PURPOSE_UPDATE_APPROVE_BP14;
				if (inBag.existsBagKey(PARAM_KEY_SHARE_VAR_KAP) && KSPConstants.BP_KAP.equals(inBag.get(PARAM_KEY_SHARE_VAR_KAP).toString())) {
					purpose = UnknownShareConstants.PURPOSE_KAP_ENTER_BP14;
				}
			}

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, purpose, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			if (button.equals("GUNCELLE")) {

				if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString()) && inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString().equals(KSPConstants.ELUS_BLOKE_ALT_HESABI)) {
					ExceptionHandler.throwCSException(ErrorConstants.US96_errorCode + EXCEPTION_NOTIF_KEY_CANT_TRANSFORM_WITH_USBL);
				}
				spin.put(PARAM_KEY_ISR_MBR_ID, inBag.get(PARAM_KEY_ISR_MBR_ID).toString());
				spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_SHARE_TRANS_REF).toString());
				spin.put(PARAM_KEY_MIC, inBag.get(PARAM_KEY_MIC).toString());
				spin.put(PARAM_KEY_OLD_ISIN, inBag.get(PARAM_KEY_OLD_ISIN).toString());
				spin.put(PARAM_KEY_OLD_ADD_DEF, inBag.get(PARAM_KEY_OLD_ADD_DEF).toString());
				spin.put(PARAM_KEY_INV_ACC_NO, inBag.get(PARAM_KEY_INV_ACC_NO).toString());
				spin.put(PARAM_KEY_INV_SUB_ACC_NO, inBag.get(PARAM_KEY_INV_SUB_ACC_NO).toString());
				spin.put(PARAM_KEY_AMOUNT, inBag.get(PARAM_KEY_AMOUNT).toString());
				spin.put(PARAM_KEY_ISIN, inBag.get(PARAM_KEY_ISIN).toString());
				spin.put(PARAM_KEY_ADD_DEF, inBag.get(PARAM_KEY_ADD_DEF).toString());
				spin.put(PARAM_KEY_TRANS_DATE, inBag.get(PARAM_KEY_TRANS_DATE).toString());
				spin.put(PARAM_KEY_ORDER_INDEX, new BigDecimal(1));
				spin.put(PARAM_KEY_MESSAGE_OID, inBag.get(PARAM_KEY_MESSAGE_OID).toString());
				spin.put(PARAM_KEY_ORDER_NO, inBag.get(PARAM_KEY_ORD_NO).toString());
				spin.put(PARAM_KEY_INST_CODE, inBag.get(PARAM_KEY_INST_CODE).toString());
				spin.put(PARAM_KEY_DESCRIPTION, inBag.get(PARAM_KEY_DESCRIPTION).toString());
				orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);

				serviceExecuterBP14YAU(spin, orderIndex, MksServiceEnum.BP14_UPDATE, orderResult);
			}
			else if (button.equals("GUNCELLE_ONAY")) {

				int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
				boolean selected = false;
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						selected = true;
						break;
					}
				}
				if (!selected)
					ExceptionHandler.throwCSException(EXCEPTION_NOTIF_KEY_ANY_RECORD_MUST_BE_SELECTED);

				spin.put("Page", inBag.get("Page").toString());
				spin.put("All", inBag.get("All").toString());
				spin.put(PARAM_KEY_SHARE_VAR_KAP, inBag.get(PARAM_KEY_SHARE_VAR_KAP).toString());
				for (int i = 0; i < typeCount; i++)
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {

						if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_INV_SUB_ACC_NO).toString())
						        && inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_INV_SUB_ACC_NO).toString().equals(KSPConstants.ELUS_BLOKE_ALT_HESABI)) {
							ExceptionHandler.throwCSException(ErrorConstants.US96_errorCode + EXCEPTION_NOTIF_KEY_CANT_TRANSFORM_WITH_USBL);
						}

						spin.put(PARAM_KEY_MSG_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_NO).toString());
						spin.put(PARAM_KEY_ORDER_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ORDER).toString());
						spin.put(PARAM_KEY_REG_FEE, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REG_FEE).toString());
						spin.put(PARAM_KEY_TRANS_DATE, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_TRANS_DATE).toString());
						spin.put(PARAM_KEY_DESCRIPTION, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_DESCRIPTION).toString());

						for (int j = 0; j < inBag.getSize(PARAM_KEY_RTABLE); j++) {
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_RECEIPT_PRICE, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_RECEIPT_PRICE).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYMENT_RECEIPT_DATE, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYMENT_RECEIPT_DATE).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYING_ORGANIZATION, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYING_ORGANIZATION).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_EFT_QUERY_NO, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_EFT_QUERY_NO).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_SELECT, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_SELECT).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_ADCR_OID, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_ADCR_OID).toString());
						}
						serviceExecuterBP14YAU(spin, orderIndex, MksServiceEnum.BP14YONAY_UPDATE, orderResult);
						orderIndex++;
					}

			}
			else if (button.equals("IPTAL")) {
				int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
				boolean selected = false;
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						selected = true;
						break;
					}
				}
				if (!selected)
					ExceptionHandler.throwCSException(EXCEPTION_NOTIF_KEY_ANY_RECORD_MUST_BE_SELECTED);

				spin.put("Page", inBag.get("Page").toString());
				spin.put("All", inBag.get("All").toString());
				spin.put(PARAM_KEY_SHARE_VAR_KAP, inBag.get(PARAM_KEY_SHARE_VAR_KAP).toString());
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_ISR_MBR_ID, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ISR_MBR_ID).toString());
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SHARE_TRANS_REF).toString());
						spin.put(PARAM_KEY_MSG_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_NO).toString());
						spin.put(PARAM_KEY_ORDER_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ORDER).toString());
						spin.put(PARAM_KEY_TRANS_DATE, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_TRANS_DATE).toString());
						spin.put(PARAM_KEY_ORDER_INDEX, new BigDecimal(1));
						spin.put(PARAM_KEY_DESCRIPTION, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_DESCRIPTION).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);

						for (int j = 0; j < inBag.getSize(PARAM_KEY_RTABLE); j++) {
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_RECEIPT_PRICE, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_RECEIPT_PRICE).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYMENT_RECEIPT_DATE, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYMENT_RECEIPT_DATE).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYING_ORGANIZATION, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYING_ORGANIZATION).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_EFT_QUERY_NO, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_EFT_QUERY_NO).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_SELECT, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_SELECT).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_ADCR_OID, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_ADCR_OID).toString());
						}
						serviceExecuterBP14YAU(spin, orderIndex, MksServiceEnum.BP14Y_CANCEL, orderResult);
						orderIndex++;
					}
				}
			}
			else if (button.equals("ONAY")) {
				int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
				boolean selected = false;
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						selected = true;
						break;
					}
				}
				if (!selected)
					ExceptionHandler.throwCSException(EXCEPTION_NOTIF_KEY_ANY_RECORD_MUST_BE_SELECTED);

				spin.put("Page", inBag.get("Page").toString());
				spin.put("All", inBag.get("All").toString());
				spin.put(PARAM_KEY_SHARE_VAR_KAP, inBag.get(PARAM_KEY_SHARE_VAR_KAP).toString());

				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_ISR_MBR_ID,    inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ISR_MBR_ID).toString());
						spin.put(PARAM_KEY_APPROVAL_DATE, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_APPROVAL_DATE).toString());
						spin.put(PARAM_KEY_REF_NO,        inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_SHARE_TRANS_REF).toString());
						spin.put(PARAM_KEY_MSG_NO,        inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_NO).toString());
						spin.put(PARAM_KEY_ORDER_NO,      inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_ORDER).toString());
						spin.put(PARAM_KEY_ORDER_INDEX,   BigDecimal.ONE);
						spin.put("REALISE",               inBag.get(PARAM_KEY_ITABLE, i, "REALISE").toString());
						spin.put(PARAM_KEY_REG_FEE,       inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REG_FEE).toString());
						spin.put(PARAM_KEY_TRANS_DATE,    inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_TRANS_DATE).toString());
						spin.put(PARAM_KEY_PL_LIST_OID,   inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_PL_LIST_OID).toString());
						spin.put("TALIMAT_KODU",          inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_INST_CODE).toString());
						spin.put(PARAM_KEY_DESCRIPTION,   inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_DESCRIPTION).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);

						if (StringUtils.isEmpty(inBag.get(PARAM_KEY_SHARE_VAR_KAP).toString())
						        && !StringUtils.equals(getMemberId(inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_MSG_NO).toString()), KSPConstants.MKK_CODE)) {
							ExceptionHandler.throwCSException("Secilen kayıt için KAP Giriş işlemi Yapılmalıdır. ");
						}

						for (int j = 0; j < inBag.getSize(PARAM_KEY_RTABLE); j++) {
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_RECEIPT_PRICE, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_RECEIPT_PRICE).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYMENT_RECEIPT_DATE, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYMENT_RECEIPT_DATE).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYING_ORGANIZATION, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_PAYING_ORGANIZATION).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_EFT_QUERY_NO, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_EFT_QUERY_NO).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_SELECT, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_SELECT).toString());
							spin.put(PARAM_KEY_RTABLE, j, PARAM_KEY_ADCR_OID, inBag.get(PARAM_KEY_RTABLE, j, PARAM_KEY_ADCR_OID).toString());
						}
						serviceExecuterBP14YAU(spin, orderIndex, MksServiceEnum.BP14Y_APPROVE, orderResult);
						orderIndex++;
					}
				}
			}
			else {
				ExceptionHandler.throwCSException("Basılmış olan button algılanamadı");
			}
			int errInd = 0;
			String isErr = ErrorConstants._0000_errorCode;
			StringBuilder msg = new StringBuilder(
			        " Mesajınız " + spin.getAsString(PARAM_KEY_MESSAGE_ID) + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			for (int j = 1; j < orderResult.getSize(PARAM_KEY_LIST); j++) {
				msg.append(j + ". emrin sonucu:  " + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_MESSAGE_ID) + "   "
				        + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ORDER_NO) + "   " + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ERROR_CODE) + "   "
				        + orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ERROR_DESC) + "\n");
				if (!orderResult.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_ERROR_CODE).equals(ErrorConstants._0000_errorCode)) {
					errInd++;
				}
			}
			if (errInd > 0) {
				isErr = "9999";
			}
			if (spin.existsKey("Page")) {
				outBag.put("Page", spin.get("Page").toString());
				outBag.put("All", spin.get("All").toString());
			}
			outBag.put("ERROR_ID", isErr);

			createSuccessScreenMessage(outBag, spin.getAsString(PARAM_KEY_MESSAGE_ID), msg.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@SuppressWarnings({ "unchecked" })
	private static String getMemberId(String msgNo) throws CSException {

		String mbrId = "";
		try {
			Session session = HibernateUtil.getSession();
			String sqlStr = "select  mbr from Message msg, Member mbr where msg.sdrMbrIdOid = mbr.objid and msg.messageId = :msgId";
			Query<Member> query = session.createQuery(sqlStr);
			query.setParameter("msgId", msgNo);
			List<Member> queryMemberList = query.list();
			Member mbrData = new Member();
			if (!queryMemberList.isEmpty())
				mbrData = queryMemberList.get(0);
				
			mbrId = mbrData.getMbrId();
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return mbrId;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP14_RT_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP14_RT_DETAIL)
	public static CSBag getBP14RTDetail(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		String addDefCodeOid = "";
		String isin = "";
		String mic = "";
		String isinMicOid = "";
		String rcvSubAccOid = "";

		try {

			if (inBag.get(PARAM_KEY_MBR_ID).toString().equals("") ||
			        inBag.get(PARAM_KEY_ACC_NO).toString().equals("") ||
			        inBag.get(PARAM_KEY_ISIN).toString().equals("") ||
			        inBag.get(PARAM_KEY_MIC).toString().equals("") ||
			        inBag.get(PARAM_KEY_ADD_DEF).toString().equals("") ||
			        inBag.get(PARAM_KEY_SUB_ACC).toString().equals("")) {
				return outBag;
			}

			isin = inBag.get(PARAM_KEY_ISIN).toString();
			mic = inBag.get(PARAM_KEY_MIC).toString();
			isinMicOid = UnknownShareUtil.getIsinMicOidFromIsin(isin, mic);

			SP tempSp = new SP()
			        .setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF)
			        .put(PARAM_KEY_ADD_DEF_CODE, inBag.get(PARAM_KEY_ADD_DEF).toString());
			tempSp = ServiceExecuter.execute(tempSp);
			addDefCodeOid = tempSp.getAsString("ADD_DEF_OID");

			SP resultSP = new SP()
			        .setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
			        .put("ACCOUNT_OID", UnknownShareUtil.getAccountById(inBag.get(PARAM_KEY_MBR_ID).toString(), inBag.get(PARAM_KEY_ACC_NO).toString()).getAsString("ACC_OID"))
			        .put("TYPE", "TM50")
			        .put("ISIN_MIC_OID", isinMicOid)
			        .put("SUB_ACCOUNT_OID", UnknownShareUtil.getSubAccountFromCode(inBag.get(PARAM_KEY_SUB_ACC).toString()).getAsString("subAccOid"))
			        .put("ADD_DEF_OID", addDefCodeOid);
			resultSP = ServiceExecuter.execute(resultSP);
			
			int index = 0;
			for (int k = 0; k < resultSP.getSize(PARAM_KEY_TABLE); k++) {
				if (new BigDecimal(resultSP.getAsString(PARAM_KEY_TABLE, k, "PL_BALANCE")).compareTo(BigDecimal.ZERO) > 0) {
					rcvSubAccOid = resultSP.getAsString(PARAM_KEY_TABLE, k, "RCV_SUBACCOUNT");
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_MBR_ID).toString());
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_ACC_NO, inBag.get(PARAM_KEY_ACC_NO).toString());
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_SUB_ACC, UnknownShareUtil.getSubAccountFromOid(rcvSubAccOid).getAsString(QUERY_PARAM_SUB_ACC_CODE));// SAKLAMACI ALT HESAP
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_MIC, UnknownShareUtil.getMicFromIsinMicOid(resultSP.getAsString(PARAM_KEY_TABLE, k, PARAM_KEY_ISIN_MIC)));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_ISIN, UnknownShareUtil.getIsinFromIsinMicOid(resultSP.getAsString(PARAM_KEY_TABLE, k, PARAM_KEY_ISIN_MIC)));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_EK_TANIM, inBag.get(PARAM_KEY_ADD_DEF).toString());
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_BAKIYE, resultSP.getAsString(PARAM_KEY_TABLE, k, "PL_BALANCE"));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_PL_LIST_OID, resultSP.getAsString(PARAM_KEY_TABLE, k, PARAM_KEY_PL_LIST_OID));

					index++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Gönderilen althesabın parçalı işlem için izin verilen tanımlı althesaplar içinde olup olmadığını kontrol eder.
	 * 
	 * @param inBag "SUB_ACC_CODE" althesap kodu
	 * @return SP "SUITABLE" <code> true </code> izin var, <code> false </code> izin yok.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.BP14_IS_SUBACC_SUIT_FOR_PIECED_AMOUNT, messagePurpose = AuroraPurposeEnum.PURPOSE_BP14_IS_SUBACC_SUIT_FOR_PIECED_AMOUNT)
	public static CSBag isSubAccSuitableForPiecedAmount(CSBag inBag) throws CSException {
		String subAccCode = inBag.get("SUB_ACC_CODE").toString();
		CSBag result = new CSBag();
		boolean exists = false;
		for (int i = 0; i < suitSubAccs.length; i++) {
			if (subAccCode.equals(suitSubAccs[i])) {
				exists = true;
				break;
			}
		}
		return exists ? result.put("SUITABLE", KSPConstants.EBML_TRUE) : result.put("SUITABLE", KSPConstants.EBML_FALSE);
	}

	/*
	 * ADD_DEF_CODE_TRANS tablosundan seçilen kayıt için ilgili ADD_DEFF_CODE_TRANS_RECEIPT_DETAILS tablosundaki kayıtları döner.
	 * 
	 * 
	 * Service Name = MKK_BP34_GET_LIST_RECEIPT_DETAILS
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP34_GET_LIST_RECEIPT_DETAILS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP34_GET_LIST_RECEIPT_DETAILS)
	public static CSBag getListReceiptDetails(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			int index = 0;

			BigDecimal refNo = inBag.get(PARAM_KEY_REF_NO).toBigDecimal();
			String sqlStr = "select adtr from AddDefCodeTransReceipt adtr, AddDefCodeTrans adr where adtr.addDefCodeOid = adr.objid and adr.refNo = :refNo ";

			Query<AddDefCodeTransReceipt> query = session.createQuery(sqlStr);
			query.setParameter("refNo", refNo);

			List<AddDefCodeTransReceipt> objectList = query.list();
			for (AddDefCodeTransReceipt obj : objectList) {
				outBag.put(PARAM_KEY_RTABLE, index, PARAM_KEY_RECEIPT_PRICE, (obj.getReceiptPrice() != null) ? obj.getReceiptPrice().toString() : "");
				outBag.put(PARAM_KEY_RTABLE, index, PARAM_KEY_PAYMENT_RECEIPT_DATE, (obj.getPaymentReceiptDate() != null) ? new MKKDateTime(obj.getPaymentReceiptDate()).toString() : "");
				outBag.put(PARAM_KEY_RTABLE, index, PARAM_KEY_PAYING_ORGANIZATION, (obj.getPayingOrganization() != null) ? obj.getPayingOrganization() : "");
				outBag.put(PARAM_KEY_RTABLE, index, PARAM_KEY_EFT_QUERY_NO, (obj.getEftQueryNo() != null) ? obj.getEftQueryNo() : "");
				outBag.put(PARAM_KEY_RTABLE, index, PARAM_KEY_ADCR_OID, obj.getObjid());
				outBag.put(PARAM_KEY_RTABLE, index, PARAM_KEY_SELECT, "1");
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@SuppressWarnings("unchecked")
	private static BigDecimal getReceiptPrice(BigDecimal refNo) throws CSException {
		BigDecimal totalReceiptPrice = null;
		try {
			Session session = HibernateUtil.getSession();

			String sqlStr = "select sum(adtr.receiptPrice) from AddDefCodeTransReceipt adtr, AddDefCodeTrans adr where adtr.addDefCodeOid = adr.objid and adr.refNo = :refNo ";
			Query<BigDecimal> query = session.createQuery(sqlStr);
			query.setParameter("refNo", refNo);
			List<BigDecimal> adtrList = query.list();
			if (!adtrList.isEmpty())
				totalReceiptPrice = adtrList.get(0);
		}
		catch (Exception e) {
			handleException(e);
		}

		return totalReceiptPrice == null ? BigDecimal.ZERO : totalReceiptPrice;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP14Y_KAYIT_KURUL_HARCI_TOPLAM, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP14Y_KAYIT_KURUL_HARCI_TOPLAM)
	public static CSBag getSumList(CSBag inBag) throws CSException {
		int tblSize = inBag.getSize(PARAM_KEY_TABLE);
		CSBag outBag = new CSBag();
		BigDecimal regFeeTotal = new BigDecimal(0);
		BigDecimal dekontTutorToplam = new BigDecimal(0);
		for (int i = 0; i < tblSize; i++) {
			if (inBag.get(PARAM_KEY_TABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
				regFeeTotal = regFeeTotal.add(UnknownShareUtil.convert2BigDecimal(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REG_FEE).toString()));
			}
		}

		int tblDekontSize = inBag.getSize(PARAM_KEY_TABLE_DEKONT);

		for (int m = 0; m < tblDekontSize; m++) {
			if (inBag.get(PARAM_KEY_TABLE_DEKONT, m, PARAM_KEY_SELECT).toString().equals("1")) {
				dekontTutorToplam = dekontTutorToplam.add(UnknownShareUtil.convert2BigDecimal(inBag.get(PARAM_KEY_TABLE_DEKONT, m, PARAM_KEY_RECEIPT_PRICE).toString()));
			}
		}

		outBag.put("REG_FEE_TOTAL", regFeeTotal.toString());
		outBag.put("DEKONT_TUTARI", dekontTutorToplam.subtract(regFeeTotal).toString());

		return outBag;
	}

	private static final void serviceExecuterBP14YAU(SP spin, int orderIndex, MksServiceEnum serviceNameEnum, SP orderResult) throws KSPException, CSException {

		try {
			spin.put(PARAM_KEY_ORDER_INDEX, orderIndex);
			spin.setServiceName(serviceNameEnum);
			ServiceExecuter.executeInNewTx(spin);

			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, EXCEPTION_NOTIF_KEY_ORDER_RECORDED_SUCCESFULLY);
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_MESSAGE_ID, spin.getAsString(PARAM_KEY_MESSAGE_ID));
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ORDER_NO, String.valueOf(orderIndex));

		}
		catch (KSPException e) {
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, e.getCode());
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, e.getMessage());
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_MESSAGE_ID, spin.getAsString(PARAM_KEY_MESSAGE_ID));
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ORDER_NO, String.valueOf(orderIndex));

			UnknownShareUtil.callNotificationInNewTx(spin, String.valueOf(orderIndex), e.getCode(), e.getMessage());

			if (serviceNameEnum.equals(MksServiceEnum.BP14Y_APPROVE)) {
				handleException(e);
			}

		}
	}
}
