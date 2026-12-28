package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_AGENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_AUTH_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_COUNTY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_STOCK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_TELNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BREAK_OFF_YS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_YS_DEFINITION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_ONAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST_SUB_CAPACITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONAY_DURUMUNDA_KAYIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SHORT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_CAPACITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUSPENDED_DATE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TVS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YS_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_IS_ELUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_CLASS_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_TYPE_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_CLASS_CODE;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranch;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSubCapacity;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchSuspendedDate;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchUserAuth;
import tr.com.mkk.ksp.ecommodity.orm.ECLdwhDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class US10AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_CREATE_NEW_BRANCH)
	public static CSBag createNewBranchAddress(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		int maxTelLength = 15;
		int emailLength  = 50;
		try {
			String senderUserCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String userType = USUtil.getDefinedUser(senderUserCode).getAsString(PARAM_KEY_USER_TYPE);			
			String senderMember =KSPConstants.MKK_KULLANICISI.equals(userType) ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_ADDRESS,senderMember);

			SP spin = new SP();
			spin.putAll(spMessage);
			spin.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			spin.put(PARAM_KEY_MBR_ID          , inBag.get(PARAM_KEY_MBR_ID).toString());
			spin.put(PARAM_KEY_BRANCH_CODE     , inBag.get(PARAM_KEY_BRANCH_CODE).toString());
			spin.put(PARAM_KEY_BRANCH_NAME     , inBag.get(PARAM_KEY_BRANCH_NAME).toString());
			spin.put(PARAM_KEY_BRANCH_ADDRESS  , inBag.get(PARAM_KEY_BRANCH_ADDRESS).toString());
			spin.put(PARAM_KEY_BRANCH_CITY     , inBag.get(PARAM_KEY_BRANCH_CITY).toString());
			spin.put(PARAM_KEY_BRANCH_COUNTY   , inBag.get(PARAM_KEY_BRANCH_COUNTY).toString());
			spin.put(PARAM_KEY_BRANCH_TELNO    , inBag.get(PARAM_KEY_BRANCH_TELNO).toString());
			spin.put(PARAM_KEY_BRANCH_EMAIL    , inBag.get(PARAM_KEY_BRANCH_EMAIL).toString());
			spin.put(PARAM_KEY_BRANCH_AGENT    , inBag.get(PARAM_KEY_BRANCH_AGENT).toString());
			spin.put(PARAM_KEY_BRANCH_OP_STAT  , inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString());
			spin.put(PARAM_KEY_BRANCH_AUTH_MBR , inBag.get(PARAM_KEY_BRANCH_AUTH_MBR).toString());
			spin.put(PARAM_KEY_BRANCH_STOCK    , inBag.get(PARAM_KEY_BRANCH_STOCK).toString());
			spin.put(PARAM_KEY_BRANCH_CAPACITY , inBag.get(PARAM_KEY_BRANCH_CAPACITY).toBigDecimal());
			
			int index = 0;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_AUTH_LIST); i++) {
				if (inBag.get(PARAM_KEY_AUTH_LIST, i, PARAM_KEY_SELECTED).toBoolean()) {
					spin.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_OBJID, inBag.get(PARAM_KEY_AUTH_LIST, i, PARAM_KEY_OBJID).toString());
					index++;
				}
			}

			if (!inBag.get(PARAM_KEY_BRANCH_TELNO).toString().equals("") && inBag.get(PARAM_KEY_BRANCH_TELNO).toString().length() > maxTelLength)
				ExceptionHandler.throwCSException("Telefon no alanının uzunluğu 15 karakteri geçmemelidir.");
			if (!inBag.get(PARAM_KEY_BRANCH_EMAIL).toString().equals("")) {
				if (inBag.get(PARAM_KEY_BRANCH_EMAIL).toString().length() > emailLength)
					ExceptionHandler.throwCSException("Email sahası uzunluğu max.50 karakter olabilir.");

				Pattern p = Pattern.compile(USConstants.EMAIL_REG_EX);
				Matcher m = p.matcher(inBag.get(PARAM_KEY_BRANCH_EMAIL).toString());
				if (!m.matches())
					ExceptionHandler.throwCSException("E-mail adresi normlara uygun olmalıdır");
			}
			
			spin.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_NEW_BRANCH_ADDRESS);
			ServiceExecuter.execute(spin);

			createSuccessScreenMessage(outBag, spMessage.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_UPDATE_BRANCH_ADDRESS)
	public static CSBag updateBranchAddress(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		final int maxTelLength = 15;
		final int emailLength = 50;

		try {
			String senderUserCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String userType = USUtil.getDefinedUser(senderUserCode).getAsString(PARAM_KEY_USER_TYPE);			
			String senderMember = KSPConstants.MKK_KULLANICISI.equals(userType) ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.UPDATE_BRANCH_ADDRESS, senderMember);

			SP spin = new SP();
			spin.putAll(spMessage);
			spin.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			spin.put(PARAM_KEY_MBR_ID, inBag.get(PARAM_KEY_MBR_ID).toString());
			spin.put(PARAM_KEY_BRANCH_CODE     , inBag.get(PARAM_KEY_BRANCH_CODE).toString());
			spin.put(PARAM_KEY_BRANCH_NAME     , inBag.get(PARAM_KEY_BRANCH_NAME).toString());
			spin.put(PARAM_KEY_BRANCH_ADDRESS  , inBag.get(PARAM_KEY_BRANCH_ADDRESS).toString());
			spin.put(PARAM_KEY_BRANCH_CITY     , inBag.get(PARAM_KEY_BRANCH_CITY).toString());
			spin.put(PARAM_KEY_BRANCH_COUNTY   , inBag.get(PARAM_KEY_BRANCH_COUNTY).toString());
			spin.put(PARAM_KEY_BRANCH_TELNO    , inBag.get(PARAM_KEY_BRANCH_TELNO).toString());
			spin.put(PARAM_KEY_BRANCH_EMAIL    , inBag.get(PARAM_KEY_BRANCH_EMAIL).toString());
			spin.put(PARAM_KEY_BRANCH_AGENT    , inBag.get(PARAM_KEY_BRANCH_AGENT).toString());
			spin.put(PARAM_KEY_BRANCH_OP_STAT  , inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString());
			spin.put(PARAM_KEY_BRANCH_OID      , inBag.get(PARAM_KEY_BRANCH_OID).toString());
			spin.put(PARAM_KEY_BRANCH_AUTH_MBR , inBag.get(PARAM_KEY_BRANCH_AUTH_MBR).toString());
			spin.put(PARAM_KEY_BRANCH_STOCK    , inBag.get(PARAM_KEY_BRANCH_STOCK).toString());
			spin.put(PARAM_KEY_BRANCH_CAPACITY , inBag.get(PARAM_KEY_BRANCH_CAPACITY).toBigDecimal());
			spin.put(PARAM_KEY_BREAK_OFF_YS    , inBag.get(PARAM_KEY_BREAK_OFF_YS).toString());
			spin.put(PARAM_KEY_TVS_CODE        , inBag.get(PARAM_KEY_TVS_CODE).toString());
			if (!StringUtils.equals(senderMember, KSPConstants.MKK_CODE)
			        && (StringUtils.isEmpty(inBag.get(PARAM_KEY_BRANCH_ADDRESS).toString()) 
			        		|| StringUtils.isEmpty(inBag.get(PARAM_KEY_BRANCH_CITY).toString())
			                || StringUtils.isEmpty(inBag.get(PARAM_KEY_BRANCH_COUNTY).toString())))
				ExceptionHandler.throwCSException("Lisanslı Depo Kullanıcısı işlemleri için şube adresi, il, ilçe bilgileri zorunludur.");

			int index = 0;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_AUTH_LIST); i++) {
				if (inBag.get(PARAM_KEY_AUTH_LIST, i, PARAM_KEY_SELECTED).toBoolean()) {
					spin.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_OBJID, inBag.get(PARAM_KEY_AUTH_LIST, i, PARAM_KEY_OBJID).toString());
					index++;
				}
			}

			if (!inBag.get(PARAM_KEY_BRANCH_TELNO).toString().equals("") && inBag.get(PARAM_KEY_BRANCH_TELNO).toString().length() > maxTelLength)
				ExceptionHandler.throwCSException("Telefon no alanının uzunluğu 15 karakteri geçmemelidir.");

			if (!inBag.get(PARAM_KEY_BRANCH_EMAIL).toString().equals("")) {
				if (inBag.get(PARAM_KEY_BRANCH_EMAIL).toString().length() > emailLength)
					ExceptionHandler.throwCSException("Email sahası uzunluğu max.50 karakter olabilir.");

				Pattern p = Pattern.compile(USConstants.EMAIL_REG_EX);
				Matcher m = p.matcher(inBag.get(PARAM_KEY_BRANCH_EMAIL).toString());
				if (!m.matches())
					ExceptionHandler.throwCSException("E-mail adresi normlara uygun olmalıdır");
			}
			
			if((inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString().equals(USConstants.SUBE_ISLEM_DURUMU_ASKI_IHRAC_YAPAMAZ) || inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString().equals(USConstants.SUBE_ISLEM_DURUMU_ASKI_IHRAC_IPTAL_YAPAMAZ)) 
					&& inBag.getSize(PARAM_KEY_SUSPENDED_DATE_LIST) < 1) {
				ExceptionHandler.throwCSException("Askıya alınma başlangıç tarihi zorunludur.");
			}
			
			for (int i = 0; i < inBag.getSize(PARAM_KEY_SUSPENDED_DATE_LIST); i++) {

				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID).toString())) {
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OP_STAT, KSPConstants.GIRIS);
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_BRANCH_OID, inBag.get(PARAM_KEY_BRANCH_OID).toString());
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE, inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString());
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE, inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString());

					if (StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString()))
						ExceptionHandler.throwCSException("Askıya alınma başlangıç tarihi zorunludur.");
					
					if ((inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString().equals(USConstants.SUBE_ISLEM_DURUMU_AKTIF)) && StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString()))
						ExceptionHandler.throwCSException("Şube işlem durumu Aktif ise 'Askıya Alınma Bitiş Tarihi' zorunludur.");
					
					if (!StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString())
					        && !StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString())
					        && MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString()).
					        after(MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString())))
						ExceptionHandler.throwCSException("Askıya alınma bitiş tarihi, başlangıç tarihinden büyük olmalıdır.");
					
					if (i > 0 && StringUtils.isNotEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i - 1, PARAM_KEY_START_DATE).toString())
					        && StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i - 1, PARAM_KEY_END_DATE).toString()))
						ExceptionHandler.throwCSException("Daha önce eklenen askıya alınma kaydı için bitiş tarihi boş ise yeni kayıtta askıya alınma bitiş tarihi boş olarak eklenemez.");
					
				}
				else {
					Session session = HibernateUtil.getSession();

					String suspendDateOid = inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID).toString();
					ECBranchSuspendedDate ecBranchSuspendedDate = session.get(ECBranchSuspendedDate.class, suspendDateOid);
					
					
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID, inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_OBJID).toString());
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_BRANCH_OID, inBag.get(PARAM_KEY_BRANCH_OID).toString());
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE, inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString());
					spin.put(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE, inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString());

					if (StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString())
					        && !StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString()))
						ExceptionHandler.throwCSException("Askıya alınma başlangıç tarihi zorunludur.");
					
					if ((inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString().equals(USConstants.SUBE_ISLEM_DURUMU_AKTIF)) && StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString()))
						ExceptionHandler.throwCSException("Şube işlem durumu Aktif ise 'Askıya Alınma Bitiş Tarihi' zorunludur.");
					
					if (!StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString()) 
							&& !StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString())
					        && MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_START_DATE).toString()).
					        after(MKKDateTimeUtil.parseMKKDateFormattedString(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString())))
						ExceptionHandler.throwCSException("Askıya alınma bitiş tarihi, başlangıç tarihinden büyük olmalıdır.");
					
					if (i > 0 && StringUtils.isNotEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i - 1, PARAM_KEY_START_DATE).toString())
					        && StringUtils.isEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i - 1, PARAM_KEY_END_DATE).toString()))
						ExceptionHandler.throwCSException("Daha önce eklenen askıya alınma kaydı için bitiş tarihi boş ise yeni kayıtta askıya alınma bitiş tarihi boş olarak eklenemez.");
					
					boolean result = inBag.existsBagKey(PARAM_KEY_SUSPENDED_DATE_LIST, i+1, PARAM_KEY_OBJID);
					
					if(!result 
							&& (inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString().equals(USConstants.SUBE_ISLEM_DURUMU_ASKI_IHRAC_YAPAMAZ) || inBag.get(PARAM_KEY_BRANCH_OP_STAT).toString().equals(USConstants.SUBE_ISLEM_DURUMU_ASKI_IHRAC_IPTAL_YAPAMAZ))
							&& StringUtils.isNotEmpty(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString())
							&& MKKDateTimeUtil.isBeforeDate(new MKKDateTime(inBag.get(PARAM_KEY_SUSPENDED_DATE_LIST, i, PARAM_KEY_END_DATE).toString()), MKKDateTimeUtil.addDays(-1))) {
						ExceptionHandler.throwCSException("Askıya alınma bitiş tarihi güncel tarihten küçük olması durumunda bir sonraki kayıtta askıya alınma başlangıç tarihi girilmelidir.");
					}
				}

			}

			spin.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_UPDATE_BRANCH_ADDRESS);
			ServiceExecuter.execute(spin);

			createSuccessScreenMessage(outBag, spMessage.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_CREATE_NEW_CAPACITY)
	public static CSBag createNewBranchCapacity(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String senderUserCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String userType = USUtil.getDefinedUser(senderUserCode).getAsString(PARAM_KEY_USER_TYPE);			
			String senderMember =KSPConstants.MKK_KULLANICISI.equals(userType) ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.CREATE_NEW_BRANCH_CAPACITY,senderMember);

			SP spin = new SP();
			spin.putAll(spMessage);
			spin.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			spin.put(PARAM_KEY_MBR_ID        , inBag.get(PARAM_KEY_MBR_ID).toString());
			spin.put(PARAM_KEY_BRANCH_CODE   , inBag.get(PARAM_KEY_BRANCH_CODE).toString());
			spin.put(PARAM_KEY_BRANCH_NAME   , inBag.get(PARAM_KEY_BRANCH_NAME).toString());
			spin.put(PARAM_KEY_SEC_TYPE_CODE , inBag.get(PARAM_KEY_SEC_TYPE_CODE).toString());
			spin.put(PARAM_KEY_CAPACITY      , inBag.get(PARAM_KEY_CAPACITY).toString());
			spin.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_NEW_BRANCH_CAPACITY);
			ServiceExecuter.execute(spin);

			createSuccessScreenMessage(outBag, spMessage.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_PROCESS_LD_YS_DETAIL)
	public static CSBag processLdYsDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP serviceSP = new SP();
			String purpose = "";
			String process = inBag.get(PARAM_KEY_PROCESS).toString();
			if (StringUtils.equals(process, USConstants.OP_TYPE_EXPORT)) {
				serviceSP.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_NEW_LD_YS_DETAIL);
				purpose = USConstants.CREATE_NEW_LD_YS_DETAIL;
			}
			if (StringUtils.equals(process, USConstants.OP_TYPE_UPDATE)) {
				purpose = USConstants.CREATE_UPDATE_LD_YS_DETAIL;
				serviceSP.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_UPDATE_LD_YS_DETAIL);
			}
			String senderUserCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String userType = USUtil.getDefinedUser(senderUserCode).getAsString(PARAM_KEY_USER_TYPE);			
			String senderMember = KSPConstants.MKK_KULLANICISI.equals(userType) ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, purpose,senderMember);

			serviceSP.putAll(spMessage);
			serviceSP.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,senderMember);
			if (StringUtils.isEmpty(inBag.get(PARAM_KEY_START_DATE).toString()) || StringUtils.isEmpty(inBag.get(PARAM_KEY_END_DATE).toString()))
				ExceptionHandler.throwCSException("Lisans Başlangıç ve Lisans Bitiş Tarihleri dolu olmalıdır. ");

			if (StringUtils.equals(USConstants.FROM_LD, inBag.get(PARAM_KEY_MEMBER_TYPE).toString())) {
				if (StringUtils.isEmpty(inBag.get(PARAM_KEY_SHORT_NAME).toString()))
					ExceptionHandler.throwCSException("Kısa Ad bilgisi dolu olmalıdır.");
				
				serviceSP.put(PARAM_KEY_LD_MEMBER   , inBag.get(PARAM_KEY_LD_MEMBER_CODE).toString());
				serviceSP.put(PARAM_KEY_LD_CAPACITY , inBag.get(PARAM_KEY_LD_CAPACITY).toString());
				serviceSP.put(PARAM_KEY_SHORT_NAME  , inBag.get(PARAM_KEY_SHORT_NAME).toString());
				serviceSP.put(PARAM_KEY_START_DATE  , inBag.get(PARAM_KEY_START_DATE).toString());
				serviceSP.put(PARAM_KEY_END_DATE    , inBag.get(PARAM_KEY_END_DATE).toString());

				StringBuilder secTypeCodes = new StringBuilder();
				for (int i = 0; i < inBag.getSize(PARAM_KEY_SEC_TYPE_LIST); i++) {
					if (inBag.get(PARAM_KEY_SEC_TYPE_LIST, i, PARAM_KEY_SELECTED).toBoolean())
						secTypeCodes.append(inBag.get(PARAM_KEY_SEC_TYPE_LIST, i, PARAM_KEY_SEC_TYPE_CODE).toString()).append(",");
				}
				
				serviceSP.put(PARAM_KEY_SEC_TYPE_CODES, secTypeCodes.toString().length() > 0 ? secTypeCodes.toString().substring(0, secTypeCodes.toString().length() - 1) : "");
			}
			else {
				serviceSP.put(PARAM_KEY_LD_MEMBER  , inBag.get(PARAM_KEY_YS_MEMBER_CODE).toString());
				serviceSP.put(PARAM_KEY_START_DATE , inBag.get(PARAM_KEY_START_DATE).toString());
				serviceSP.put(PARAM_KEY_END_DATE   , inBag.get(PARAM_KEY_END_DATE).toString());
			}

			serviceSP.put(PARAM_KEY_LD_YS_DEFINITION , inBag.get(PARAM_KEY_LD_YS_DEFINITION).toString());
			serviceSP.put(PARAM_KEY_MEMBER_TYPE      , inBag.get(PARAM_KEY_MEMBER_TYPE).toString());

			ServiceExecuter.execute(serviceSP);

			createSuccessScreenMessage(outBag, spMessage.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_UPDATE_BRANCH_CAPACITY)
	public static CSBag updateBranchCapacity(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {		
			String senderUserCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String userType = USUtil.getDefinedUser(senderUserCode).getAsString(PARAM_KEY_USER_TYPE);			
			String senderMember = KSPConstants.MKK_KULLANICISI.equals(userType) ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.UPDATE_BRANCH_CAPACITY, senderMember);

			SP spin = new SP();
			spin.putAll(spMessage);
			spin.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);
			spin.put(PARAM_KEY_MBR_ID        , inBag.get(PARAM_KEY_MBR_ID).toString());
			spin.put(PARAM_KEY_BRANCH_CODE   , inBag.get(PARAM_KEY_BRANCH_CODE).toString());
			spin.put(PARAM_KEY_BRANCH_NAME   , inBag.get(PARAM_KEY_BRANCH_NAME).toString());
			spin.put(PARAM_KEY_SEC_TYPE_CODE , inBag.get(PARAM_KEY_SEC_TYPE_CODE).toString());
			spin.put(PARAM_KEY_CAPACITY      , inBag.get(PARAM_KEY_CAPACITY).toString());
			spin.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_UPDATE_BRANCH_CAPACITY);
			ServiceExecuter.execute(spin);

			createSuccessScreenMessage(outBag, spMessage.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_GET_VALUES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US10_GET_VALUES)
	public static CSBag getValues(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String countyCode = "";
		String cityCode = "";
		try {
			ECBranch branch = USUtil.findBranchObj(inBag.get(PARAM_KEY_LD_MBR_ID).toString(), inBag.get(PARAM_KEY_BRANCH_CODE).toString());
			if (StringUtils.isNotEmpty(branch.getBranchCountyCodeOid())) {
				County county = USUtil.getCountyByOid(branch.getBranchCountyCodeOid());

				if (county != null) {
					countyCode = county.getCountyCode();
					cityCode = county.getCity().getCityCode();
				}
			}

			outBag.put(PARAM_KEY_MBR_ID          , inBag.get(PARAM_KEY_LD_MBR_ID).toString());
			outBag.put(PARAM_KEY_BRANCH_NAME     , branch.getBranchName());
			outBag.put(PARAM_KEY_BRANCH_AGENT    , branch.getBranchAgent());
			outBag.put(PARAM_KEY_BRANCH_EMAIL    , branch.getBranchEmail());
			outBag.put(PARAM_KEY_BRANCH_ADDRESS  , branch.getBranchAddress());
			outBag.put(PARAM_KEY_BRANCH_CITY     , cityCode);
			outBag.put(PARAM_KEY_BRANCH_COUNTY   , countyCode);
			outBag.put(PARAM_KEY_BRANCH_TELNO    , branch.getBranchTelNo());
			outBag.put(PARAM_KEY_BRANCH_OP_STAT  , branch.getBranchOpStat());
			outBag.put(PARAM_KEY_BRANCH_OID      , branch.getObjid());
			outBag.put(PARAM_KEY_BRANCH_CAPACITY , null != branch.getBranchCapacity() ? branch.getBranchCapacity().toString() : "");
			outBag.put(PARAM_KEY_TVS_CODE        , Tools.defaultEmptyIfNull(branch.getTvsCode()));
			if (StringUtils.isNotEmpty(branch.getAuthMbrIdOid())) {
				SP memberSp = USUtil.call_ACCOUNT_GET_MEMBER("", branch.getAuthMbrIdOid(), "");
				outBag.put(PARAM_KEY_BRANCH_AUTH_MBR, memberSp.getAsString(PARAM_KEY_MBR_ID));
			}

			if (StringUtils.isNotEmpty(branch.getEcStockOid())) {
				ECStockExchange stock = USUtil.getEcBranchStockByOid(branch.getEcStockOid());
				outBag.put(PARAM_KEY_BRANCH_STOCK, stock.getStockCode());
			}
			
			List<ECBranchSuspendedDate> ecBranchSuspendedDateList = USUtil.getEcBranchSuspendedDateList(branch.getObjid(), USConstants.ONAY, "", "");
			
			if(!ecBranchSuspendedDateList.isEmpty()) {
				int index = 0;
				for (ECBranchSuspendedDate ecBranchSuspendedDate : ecBranchSuspendedDateList) {
					
					outBag.put(PARAM_KEY_SUSPENDED_DATE_LIST, index, PARAM_KEY_OBJID, 		ecBranchSuspendedDate.getObjid());
					outBag.put(PARAM_KEY_SUSPENDED_DATE_LIST, index, PARAM_KEY_START_DATE, 	MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getStarDate()));
					outBag.put(PARAM_KEY_SUSPENDED_DATE_LIST, index, PARAM_KEY_END_DATE, 	MKKDateTimeUtil.formatAsMKKDate(ecBranchSuspendedDate.getEndDate()));

					index++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_GET_VALUES_CAPACITY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US10_GET_VALUES_CAPACITY)
	public static CSBag getValuesCapacity(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			List<Object[]> list = USUtil.getCapacityList(inBag.get(PARAM_KEY_LD_MBR_ID).toString(), inBag.get(PARAM_KEY_BRANCH_CODE).toString(), USConstants.ONAY, true);
			if (!list.isEmpty()) {
				Object[] rowData;
				for (int i = 0; i < list.size(); ++i) {
					rowData = list.get(i);
					
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_MBR_ID        , Tools.defaultEmptyIfNull(rowData[0]));
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_BRANCH_CODE   , Tools.defaultEmptyIfNull(rowData[2]));
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_SEC_TYPE_OID  , Tools.defaultEmptyIfNull(rowData[3]));
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_SEC_TYPE_CODE , Tools.defaultEmptyIfNull(rowData[4]));
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_SEC_TYPE_DESC , Tools.defaultEmptyIfNull(rowData[4]) + " - " + Tools.defaultEmptyIfNull(rowData[5]));
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_CAPACITY_OID  , Tools.defaultEmptyIfNull(rowData[6]));
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_CAPACITY      , Tools.defaultEmptyIfNull(rowData[7]));
					outBag.put(PARAM_KEY_LIST_ONAY, i, PARAM_KEY_COMM_UNIT     , Tools.defaultEmptyIfNull(rowData[8]));
					outBag.put(PARAM_KEY_ONAY_DURUMUNDA_KAYIT , KSPConstants.VAR);
				}
			}
			else 
				outBag.put(PARAM_KEY_ONAY_DURUMUNDA_KAYIT, KSPConstants.YOK);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_GET_STOCKCODE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US10_GET_STOCKCODE)
	public static CSBag getStockCode(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			Query<Object[]> query = session.createQuery("select ec.stockCode, ec.stockName from ECStockExchange ec order by ec.stockCode ");
			List<Object[]> list = query.list();
			Object[] row = null;
			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				outBag.put(PARAM_KEY_LIST, i, 0, row[0].toString());
				outBag.put(PARAM_KEY_LIST, i, 1, row[0].toString() + " - " + row[1].toString());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException("Elüs borsa combo doldurmada hata alındı.");
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_GET_ALL_SEC_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US10_GET_ALL_SEC_TYPE)
	public static CSBag getAllSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			outBag = SPUtil.copySPIntoCSBag(USUtil.getAllSecTypes());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.US10_GET_MEMBER_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_US10_GET_MEMBER_TYPE)
	public static CSBag getMemberType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			outBag = SPUtil.copySPIntoCSBag(USUtil.call_ACCOUNT_GET_MEMBER(inBag.get(PARAM_KEY_MBR_ID).toString(), "", ""));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.US10_GET_LD_YS_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_US10_GET_LD_YS_DETAIL)
	public static CSBag getAllLdYsDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			outBag = SPUtil.copySPIntoCSBag(USUtil.getAllSecTypes());
			if (StringUtils.isNotBlank(inBag.get(PARAM_KEY_MBR_ID).toString())) {
				Query<ECLdwhDetail> detailQuery = session.createQuery("select ecd from ECLdwhDetail ecd where ecd.opStat in(:opStat) and ecd.mbrIdOid= :mbrIdOid");
				detailQuery.setParameter(QUERY_PARAM_OP_STAT, USConstants.ONAY);
				detailQuery.setParameter(QUERY_PARAM_MBR_ID_OID, USUtil.call_ACCOUNT_GET_MEMBER(inBag.get(PARAM_KEY_MBR_ID).toString(), "", "").getAsString(PARAM_KEY_MBR_OID));
				List<ECLdwhDetail> detailList = detailQuery.list();
				
				ECLdwhDetail ecd;
				String secType = "";
				if (!detailList.isEmpty()) {

					ecd = detailList.get(0);

					outBag.put(PARAM_KEY_CAPACITY   , null != ecd.getCapacity() ? ecd.getCapacity().toString() : "");
					outBag.put(PARAM_KEY_SHORT_NAME , ecd.getShortName());
					outBag.put(PARAM_KEY_END_DATE   , MKKDateTimeUtil.formatAsMKKDate((ecd.getEndDate())));
					outBag.put(PARAM_KEY_START_DATE , MKKDateTimeUtil.formatAsMKKDate((ecd.getStartDate())));
					outBag.put(PARAM_KEY_MBR_TITLE  , USUtil.call_ACCOUNT_GET_MEMBER(inBag.get(PARAM_KEY_MBR_ID).toString(), "", "").getAsString(PARAM_KEY_MBR_TITLE));
					outBag.put(PARAM_KEY_LD_YS_DEFINITION, ecd.getEcDefinition());

					secType = ecd.getSecTypeCodes();
				}
				
				String[] secTypes = null;
				if (StringUtils.isNotBlank(secType))
					secTypes = secType.split(",");
				
				StringBuilder querySecTypeBuilder = new StringBuilder();
				querySecTypeBuilder.append("select st.secTypeCode, st.secTypeDesc ");
				querySecTypeBuilder.append("  from SecType as st, SecClasses as sc");
				querySecTypeBuilder.append(" where st.secClassCodeOid = sc.objid");
				querySecTypeBuilder.append("   and sc.secClassCode    = :secClassCode ");
				querySecTypeBuilder.append(" order by st.secTypeCode ");
				
				Query<Object[]> querySecType = session.createQuery(querySecTypeBuilder.toString());
				querySecType.setParameter(QUERY_PARAM_SEC_CLASS_CODE, KSPConstants.SECURITY_CLASS_CODE_EUS);
				List<Object[]> list = querySecType.list();

				Object[] row = null;
				String stc = "";
				for (int i = 0; i < list.size(); i++) {
					row = list.get(i);
					stc = row[0].toString();
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE_CODE , stc);
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE_DESC , row[1].toString());
					outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SELECTED      , false);
					if (StringUtils.isNotBlank(secType))
						for (String st : secTypes) {
							if (StringUtils.equals(st, stc)) {
								outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SELECTED, true);
								break;
							}
						}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.US10_GET_ALL_LD_YS_SEC_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_US10_GET_ALL_LD_YS_SEC_TYPE)
	public static CSBag getAllLdYsSecType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ecd from ECLdwhDetail ecd ");
			queryBuilder.append(" where ecd.opStat in(:opStat)    ");
			
			if (StringUtils.isNotEmpty(mbrId))
				queryBuilder.append(" and ecd.mbrIdOid= :mbrIdOid ");
			
			Query<ECLdwhDetail> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, USConstants.ONAY);
			if (StringUtils.isNotEmpty(mbrId))
				query.setParameter(QUERY_PARAM_MBR_ID_OID, USUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "").getAsString(PARAM_KEY_MBR_OID));
			
			List<ECLdwhDetail> detailList = query.list();
			ECLdwhDetail ecd;
			int i = 0;
			if (!detailList.isEmpty()) {
				ecd = detailList.get(0);
				String secType = ecd.getSecTypeCodes();
				if (StringUtils.isNotBlank(secType)) {
					String[] secTypes = secType.split(",");
					for (String secTypeCode : secTypes) {
						outBag.put(PARAM_KEY_LIST, i, 0, secTypeCode);
						outBag.put(PARAM_KEY_LIST, i, 1, USUtil.getSecTypeByCode(secTypeCode).getAsString(PARAM_KEY_SEC_TYPE_DESC));
						i++;
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.US10_GET_AUTH_USER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_US10_GET_AUTH_USER_LIST)
	public static CSBag getAutUserList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			SP memberSp = USUtil.call_ACCOUNT_GET_MEMBER(inBag.get(PARAM_KEY_MBR_ID).toString(), "", "");
			
			StringBuilder authQueryBuilder = new StringBuilder();
			authQueryBuilder.append("select ecmu from ECBranchUserAuth ecmu        ");
			authQueryBuilder.append(" where ecmu.ecBranch.mbrIdOid = :mbrIdOid     ");
			authQueryBuilder.append("   and ecmu.opStat = :opStat                  ");
			authQueryBuilder.append("   and ecmu.ecBranch.branchCode = :branchCode ");
			authQueryBuilder.append(" order by ecmu.mbrUser.mbrUsercode desc       ");
			
			Query<ECBranchUserAuth> query = session.createQuery(authQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, memberSp.getAsString(PARAM_KEY_MBR_OID));
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_ONAY);
			query.setParameter(QUERY_PARAM_BRANCH_CODE, inBag.get(PARAM_KEY_BRANCH_CODE).toString());
			List<ECBranchUserAuth> mbrUserAuthList = query.list();
			
			Query<MbrUser> mbrUserQuery = session.createQuery("select mu from MbrUser mu where mu.mbrIdOid = :mbrIdOid or mu.mbrIdOid = :opMbrIdOid order by mu.mbrUsercode desc ");
			mbrUserQuery.setParameter(QUERY_PARAM_MBR_ID_OID, memberSp.getAsString(PARAM_KEY_MBR_OID));
			mbrUserQuery.setParameter(QUERY_PARAM_OP_MBR_ID_OID, memberSp.getAsString(PARAM_KEY_OP_MBR_ID_OID));
			List<MbrUser> mbrUserList = mbrUserQuery.list();
			
			MbrUser mu = null;
			ECBranchUserAuth muAuth = null;
			for (int i = 0; i < mbrUserList.size(); i++) {
				mu = mbrUserList.get(i);
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SELECTED, false);
				for (int index = 0; index < mbrUserAuthList.size(); index++) {
					muAuth = mbrUserAuthList.get(index);
					if (StringUtils.equals(mu.getMbrUsercode(), muAuth.getMbrUser().getMbrUsercode())) {
						outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_SELECTED, true);
						break;
					}
				}

				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_USER_CODE  , mu.getMbrUsercode());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME , mu.getFirstName());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_LAST_NAME  , mu.getLastName());
				outBag.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID      , mu.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10AU_CHECK_LD_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US10AU_CHECK_LD_MEMBER)
	public static CSBag checkLDMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String mbrId = inBag.get(PARAM_KEY_MBR_ID).toString();
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mic  ");
			queryBuilder.append("  from MbrIssueClass mic ");
			queryBuilder.append(" where mic.member.memberClass.mbrClassCode in (:mbrClassCodeList) ");
			queryBuilder.append("   and mic.member.memberType.mbrTypeCode   in (:mbrTypeCodeList)  ");
			queryBuilder.append("   and mic.elus         = :isElus ");
			queryBuilder.append("   and mic.member.mbrId = :mbrId");
	        
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameterList(QUERY_PARAM_MBR_CLASS_CODE_LIST, new String[] { KSPConstants.IHRACCI, KSPConstants.MBR_CLASS_EKK } );
			query.setParameterList(QUERY_PARAM_MBR_TYPE_CODE_LIST , new String[] { USConstants.LD_MBR_TYPE_OTHER,  USConstants.FROM_LD,  USConstants.FROM_YS });
			query.setParameter(QUERY_PARAM_IS_ELUS, KSPConstants.EVET);
			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			if (!query.list().isEmpty())
				outBag.put(PARAM_KEY_LD_MEMBER, 1);
			else
				outBag.put(PARAM_KEY_LD_MEMBER, 0);
			
			outBag.put(PARAM_KEY_DATE, MKKDateTimeUtil.addDays(-1).toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_GET_VALUES_SUB_CAPACITY)
	public static CSBag getSubCapacityList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String capacityOid = inBag.get(PARAM_KEY_CAPACITY_OID).toString();
			List<ECBranchSubCapacity> subCapacityList = USUtil.getSubCapacityList(capacityOid, "", KSPConstants.OP_STAT_ONAY);
			
			int i = 0;
			for (ECBranchSubCapacity subCapacity : subCapacityList) {
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, i, PARAM_KEY_SUB_CAPACITY_OID , subCapacity.getObjid());
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, i, PARAM_KEY_CAPACITY         , String.valueOf(subCapacity.getCapacity()));
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, i, PARAM_KEY_COMM_TYPE_OID    , subCapacity.getCommodityType().getObjid());
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, i, PARAM_KEY_COMM_TYPE        , subCapacity.getCommodityType().getCommDesc());
				outBag.put(PARAM_KEY_LIST_SUB_CAPACITY, i, PARAM_KEY_COMM_UNIT        , subCapacity.getCommodityType().getCommUnit());
				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_CREATE_NEW_SUB_CAPACITY)
	public static CSBag createNewBranchSubCapacity(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String senderUserCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String userType = USUtil.getDefinedUser(senderUserCode).getAsString(PARAM_KEY_USER_TYPE);			
			String senderMember = KSPConstants.MKK_KULLANICISI.equals(userType) ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_CREATE_NEW_BRANCH_SUB_CAPACITY,senderMember);

			SP spin = new SP();
			spin.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spMessage.get(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spin.put(PARAM_KEY_CAPACITY_OID  , inBag.get(PARAM_KEY_CAPACITY_OID).toString());
			spin.put(PARAM_KEY_COMM_TYPE_OID , inBag.get(PARAM_KEY_COMM_TYPE_OID).toString());
			spin.put(PARAM_KEY_CAPACITY      , inBag.get(PARAM_KEY_CAPACITY).toString());
			spin.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_NEW_BRANCH_SUB_CAPACITY);
			ServiceExecuter.execute(spin);

			createSuccessScreenMessage(outBag, spMessage.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US10_UPDATE_BRANCH_SUB_CAPACITY)
	public static CSBag updateBranchSubCapacity(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String senderUserCode = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
			String userType = USUtil.getDefinedUser(senderUserCode).getAsString(PARAM_KEY_USER_TYPE);			
			String senderMember =KSPConstants.MKK_KULLANICISI.equals(userType) ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			
			SP spMessage = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_UPDATE_BRANCH_SUB_CAPACITY,senderMember);

			SP spin = new SP();
			spin.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spMessage.get(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spin.put(PARAM_KEY_SUB_CAPACITY_OID , inBag.get(PARAM_KEY_SUB_CAPACITY_OID).toString());
			spin.put(PARAM_KEY_CAPACITY         , inBag.get(PARAM_KEY_CAPACITY).toString());
			spin.setServiceName(MksServiceEnum.SERVICE_US10_ELUS_UPDATE_BRANCH_SUB_CAPACITY);
			ServiceExecuter.execute(spin);

			createSuccessScreenMessage(outBag, spMessage.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	

	
}